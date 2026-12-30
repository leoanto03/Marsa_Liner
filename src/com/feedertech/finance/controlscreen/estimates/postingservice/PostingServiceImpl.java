package com.feedertech.finance.controlscreen.estimates.postingservice;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;

@Service
public class PostingServiceImpl implements PostingService {
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public PostingBean addJournalVoucherHeader(PostingBean postingBean) {

		try {

			if (postingBean.getJournalNo() != null || postingBean.getVoyageId() == null) {
				return postingBean;
			}
			
			Map<String, Object> voyageInfo = jdbcTemplate.queryForMap(EstimatesQueryUtil.GET_VOYAGE_DETAILS,
					postingBean.getVoyageId());
			if (voyageInfo.size() == 0) {
				return postingBean;
			}

			postingBean.setVesselCode((String) voyageInfo.getOrDefault("vessel_id", null));
			postingBean.setSectorCode((String) voyageInfo.getOrDefault("sector_id", null));
			postingBean.setCompanyCode((String) voyageInfo.getOrDefault("company_wise", null));
						
			if(postingBean.isUseExistingJournalNo()) {
				postingBean = getExistingJournalNo(postingBean);
				if(postingBean.getJournalNo() != null) {
					return postingBean;
				}
			}
			
			String journalNo;

			journalNo = generateJournalNumber(postingBean);
			postingBean.setJournalNo(journalNo);
			String refNo = getRefernceNo(postingBean.getCompanyCode(), postingBean.getJournalNo());
			postingBean.setRefNo(refNo);

			jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
					new Object[] { postingBean.getJournalNo(), postingBean.getJournalDate(),
							postingBean.getJournalHdrNarration(), "M001", postingBean.getCompanyCode(),
							postingBean.getRefNo(), postingBean.getApprovedBy() });

		} catch (Exception e) {
			e.printStackTrace();
		}

		return postingBean;
	}

	@Override
	public PostingBean addJournalVoucherDetail(PostingBean postingBean) {
		
		try {

			if (postingBean.getAmount() == 0.0 || postingBean.getCrAccountHead() == null || postingBean.getDrAccountHead() == null || postingBean.getJournalNarration() == null) {
				return postingBean;
			}

			if (postingBean.getCurrency() == null) {
				postingBean.setCurrency("USD");
			}

			if (postingBean.getExchangeRate() == 0.0) {
				postingBean.setExchangeRate(1.0);
			}

			int	slNo = jdbcTemplate.queryForObject(
						"select coalesce(max(sl_no),0) from JOURNALVOUCHER_DTL where journal_no = ? ",
						new Object[] { postingBean.getJournalNo() }, Integer.class);
			postingBean.setSlNo(++slNo);
			double tempExRate = 3.6725;
			// -- 1.
			jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
					new Object[] { 
							postingBean.getJournalNo(), 
							postingBean.getDrAccountHead(), 
							postingBean.getCurrency(), 
							postingBean.getExchangeRate(), 
							postingBean.getAmount(), 
							0,
							postingBean.getJournalNarration(), 
							postingBean.getJournalDepartment(), 
							postingBean.getVoyageId(), 
							postingBean.getVesselCode(), 
							postingBean.getSectorCode(),
							postingBean.getDrAccountHead().substring(0, 4), 
							postingBean.getAmount(), 
							0, 
							postingBean.getSlNo(), 
							postingBean.getSubAccountCode(), 
							postingBean.getEmployee(), 
							postingBean.getPortCode(), 
							postingBean.getAgent(), 
							postingBean.getLocation(), 
							postingBean.getCustomer(), 
							postingBean.getSupplier(),
							postingBean.getDesignation(), 
							postingBean.getCompanyCode(), 
							postingBean.getCostCenter(), 
							postingBean.getGoQuantity(), 
							postingBean.getFoQuantity(), 
							postingBean.getPortSeq(), 
							postingBean.getRefNo(), 
							postingBean.getPod(), 
							postingBean.getPodSeq(), 
							postingBean.getVesselOperator(),
							postingBean.getAmount()*tempExRate, 
							0,});
			
			postingBean.setSlNo(++slNo);
			
			// -- 2.
			jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
					new Object[] { 
							postingBean.getJournalNo(), 
							postingBean.getCrAccountHead(),
							postingBean.getCurrency(), 
							postingBean.getExchangeRate(), 
							0, 
							postingBean.getAmount(),
							postingBean.getJournalNarration(), 
							postingBean.getJournalDepartment(), 
							postingBean.getVoyageId(), 
							postingBean.getVesselCode(), 
							postingBean.getSectorCode(),
							postingBean.getCrAccountHead().substring(0, 4), 
							0, 
							postingBean.getAmount(), 
							postingBean.getSlNo(), 
							postingBean.getSubAccountCode(), 
							postingBean.getEmployee(), 
							postingBean.getPortCode(), 
							postingBean.getAgent(), 
							postingBean.getLocation(), 
							postingBean.getCustomer(), 
							postingBean.getSupplier(),
							postingBean.getDesignation(), 
							postingBean.getCompanyCode(), 
							postingBean.getCostCenter(), 
							postingBean.getGoQuantity(), 
							postingBean.getFoQuantity(), 
							postingBean.getPortSeq(), 
							postingBean.getRefNo(), 
							postingBean.getPod(), 
							postingBean.getPodSeq(), 
							postingBean.getVesselOperator(),
							0,   
					        postingBean.getAmount() * tempExRate});
			

		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return postingBean;
		
	}

	private PostingBean getExistingJournalNo(PostingBean postingBean) {
		Integer count = jdbcTemplate.queryForObject(EstimatesQueryUtil.CHECK_EXISTING_ENTRY_AVAILABLE, new Object[] { postingBean.getVoyageId(), postingBean.getPortCode(), String.valueOf(postingBean.getPortSeq()) },
				Integer.class);
		
		if(count == 0) {
			return postingBean;
		}
		
		String journalNumber = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_EXISTING_JOURNAL_NO, new Object[] { postingBean.getVoyageId(), postingBean.getPortCode(), String.valueOf(postingBean.getPortSeq()) },
				String.class);
		String refernceNo = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_EXISTING_REF_NO, new Object[] { postingBean.getVoyageId(), postingBean.getPortCode(), String.valueOf(postingBean.getPortSeq()) },
				String.class);
		
		postingBean.setJournalNo(journalNumber);
		postingBean.setRefNo(refernceNo);
		
		return postingBean;
	}

	public String generateJournalNumber(PostingBean postingBean) {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate
				.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { postingBean.getCompanyCode() });
		for (Map<String, Object> row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "";
		String sCurrentYear = "";
		try {
			
			if(postingBean.getJournalDate() == null) {
				String journalDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
				postingBean.setJournalDate(journalDate);
			}

			sCurrentYear = postingBean.getJournalDate();
			sCurrentYear = sCurrentYear.substring(8);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName + "MJVPR" + sCurrentYear + "%";
				sJVYear = sLocnName + "MJVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO_SIN,
						new Object[] { sJVYear, sJVYear, sJVYearWithLike });
				for (Map<String, Object> row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJVPR" + sCurrentYear + "%";
				sJVYear = "MJVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO,
						new Object[] { sJVYear, sJVYear, sJVYearWithLike });
				for (Map<String, Object> row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}
	
	public String getRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map<String, Object> row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}

		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}
	
}
