package com.feedertech.finance.transaction.approvals.interestCalculation;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class InterestCalculationDaoImpl implements InterestCalculationDao {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;
	
	
	@Override
	public void interestCalculation() {
		List<InterestCalculationBean> alLoanList = new ArrayList<InterestCalculationBean>();
		try {

			String sFromDate="",sToDate="";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(InterestCalculationQueryUtil.GET_LOAN_INTERVAL);
			for (Map row : rows) {
				sFromDate = (String) row.get("fromDate");
				sToDate = (String) row.get("toDate");
			}
			
			alLoanList = jdbcTemplate.query(InterestCalculationQueryUtil.GET_LOAN_CURRENT_MONTH,
					new Object[] { sFromDate,sToDate },
					new BeanPropertyRowMapper<InterestCalculationBean>(InterestCalculationBean.class));

			if (alLoanList.size() > 0) {
				for (InterestCalculationBean objInterestCalculationBean : alLoanList) {
					
				jdbcTemplate.update(InterestCalculationQueryUtil.ADD_INTEREST_CALCULATION_ENTRY,
						new Object[] {
						objInterestCalculationBean.getLoanCode(),
						"90000001",
						"20050012",
						objInterestCalculationBean.getOutStandingAmount(),
						objInterestCalculationBean.getInterestAmount(),
						objInterestCalculationBean.getFromDate(),
						objInterestCalculationBean.getToDate(),
						objInterestCalculationBean.getNarration(),
						"USD",
						1.0,
						"N",
						objInterestCalculationBean.getCompanyCode(),
						objInterestCalculationBean.getDayCount(),
						objInterestCalculationBean.getInterestPercentage()
				});
					

			}
			} 
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public InterestCalculationResultBean getListValue() {
		// TODO Auto-generated method stub
		InterestCalculationResultBean objInterestCalculationResultBean=new InterestCalculationResultBean();
		List<InterestCalculationBean> lLoanList=new ArrayList<InterestCalculationBean>();
		try{
			lLoanList=jdbcTemplate.query(InterestCalculationQueryUtil.GET_LOAN_LIST,new BeanPropertyRowMapper<InterestCalculationBean>(InterestCalculationBean.class));
			objInterestCalculationResultBean.setlLoanList(lLoanList);		
			objInterestCalculationResultBean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return objInterestCalculationResultBean;
	}

	@Override
	public InterestCalculationResultBean createJvForLoanInterest(InterestCalculationResultBean objInterestCalculationResultBean) {
		InterestCalculationResultBean objInterestCalculationReturnBean = new InterestCalculationResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try{
			
			for(InterestCalculationBean objInterestCalculationBean : objInterestCalculationResultBean.getlLoanList()){
				String journalNumber = generateJournalVoucherNumber(objInterestCalculationBean.getCompanyCode());
				String journalRefNo = getJournalRefernceNo(objInterestCalculationBean.getCompanyCode(), journalNumber);
				int iCounter=0;
				jdbcTemplate.update(InterestCalculationQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
						new Object[] { journalNumber, objInterestCalculationResultBean.getApprovalDate(), AccountsConstants.INTEREST_CALCULATION+"-" +objInterestCalculationBean.getLoanCode(), userId, objInterestCalculationBean.getCompanyCode(),journalRefNo });
				
				
				// debit entry
				jdbcTemplate.update(InterestCalculationQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, objInterestCalculationBean.getDebitCode(),
						objInterestCalculationBean.getCurrencyCode(), objInterestCalculationBean.getExchangeRate(),
						objInterestCalculationBean.getInterestAmount(), 0.0, AccountsConstants.INTEREST_CALCULATION+"-" +objInterestCalculationBean.getLoanCode(), null, null, null, null,
						objInterestCalculationBean.getDebitCode().substring(0, 4), objInterestCalculationBean.getInterestAmount(), 0.0, iCounter, null,
								null, null, null, null, null, null, null, objInterestCalculationBean.getCompanyCode(), null, null, null,
								null,null,null,objInterestCalculationBean.getLoanCode() });

				iCounter++;
				// Credit entry
				jdbcTemplate.update(InterestCalculationQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, objInterestCalculationBean.getCreditCode(),
						objInterestCalculationBean.getCurrencyCode(), objInterestCalculationBean.getExchangeRate(),
						0.0,objInterestCalculationBean.getInterestAmount(),  AccountsConstants.INTEREST_CALCULATION+"-" +objInterestCalculationBean.getLoanCode(), null, null, null, null,
						objInterestCalculationBean.getCreditCode().substring(0, 4), 0.0,objInterestCalculationBean.getInterestAmount(),  iCounter, null,
								null, null, null, null, null, null, null, objInterestCalculationBean.getCompanyCode(), null, null, null,
								null,null,null,objInterestCalculationBean.getLoanCode() });
				
				iCounter++;
				jdbcTemplate.update(InterestCalculationQueryUtil.UPDATE_STATUS_LOAN,
						new Object[] {objInterestCalculationBean.getInterestCalculationId()});
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		
		objInterestCalculationReturnBean.setSuccess(true);
		
		return objInterestCalculationReturnBean;
	}

	public String getJournalRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
		String refno = "";

		List<String> lOwnersCompany = new ArrayList<String>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}

		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}
	
	public String generateJournalVoucherNumber(String sCompanyCode) throws CustomException {

		String sLocnName="";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
				new Object[] {sCompanyCode});
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);
		
		String journalNo = "";
		String sJVYearWithLike = "", sJVLocn="",sJVYear = "",sJVstartingNo="";
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				/*sJVYearWithLike = sLocnName+"JV" + sCurrentYear + "%";
				sJVYear = sLocnName+"JV" + sCurrentYear;*/
				sJVYearWithLike = sLocnName+"MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + sCurrentYear;				
				sJVstartingNo = sLocnName+"MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				/*sJVYearWithLike = "JV" + sCurrentYear + "%";
				sJVYear = "JV" + sCurrentYear;*/
				sJVYearWithLike = "MJV" + sCurrentYear + "%";
				sJVLocn = "MJV";
				sJVYear = "MJV" + sCurrentYear;				
				sJVstartingNo = "MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	@Override
	public List<Map<String, Object>> generateExcelExport() {
		List<Map<String, Object>> rows = new ArrayList<Map<String, Object>>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	    rows = jdbcTemplate.queryForList(InterestCalculationQueryUtil.Excel);
	    return rows;
	}
}
