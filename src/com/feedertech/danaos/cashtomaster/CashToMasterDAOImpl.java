package com.feedertech.danaos.cashtomaster;


import java.math.BigDecimal;
import java.sql.Types;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.danaos.crewsallocation.CrewAllocationQueryUtil;
import com.feedertech.danaos.danaostosimamigration.DanaosToSimaMigrationBean;
import com.feedertech.danaos.danaostosimamigration.DanaosToSimaMigrationQueryUtil;
import com.feedertech.danaos.lpo.DanaosLpoBean;
import com.feedertech.danaos.lpo.DanaosLpoDetailBean;
import com.feedertech.danaos.lpo.DanaosLpoQueryUtil;
import com.feedertech.danaos.portagebill.PortageBillDAOImpl;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class CashToMasterDAOImpl implements CashToMasterDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PortageBillDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<CashToMasterBean> getCashToMasterList() throws CustomException {
		List<CashToMasterBean> ctmList = jdbcTemplate.query(CashToMasterQueryUtil.CASH_TO_MASTER_LIST, new BeanPropertyRowMapper(CashToMasterBean.class));
		System.out.println("listt" + ctmList);
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(beanLog,"F0411","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return ctmList;

	}
	@Override
	public List<DanaosToSimaMigrationBean> getLpoList() throws CustomException {
	try {

		List<DanaosToSimaMigrationBean> lDanaosToSimaMigrationLPOBean = jdbcTemplate.query(
				CashToMasterQueryUtil.CASH_TO_MASTER_LIST, new BeanPropertyRowMapper<DanaosToSimaMigrationBean>(
						DanaosToSimaMigrationBean.class));
		return lDanaosToSimaMigrationLPOBean;
	} catch (DataAccessException e) {
		//LOGGER.error("Error in Cash to Master List", e);
		throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
	}
	}
	
	
	@Override
	public CashToMasterBean viewData(CashToMasterBean ctm) throws CustomException {
		CashToMasterBean cashToMasterBean=new CashToMasterBean();
		try {
			//and  mga.vessel_code =? and period=?,and item=?  and counter=? and port=?
		List<CashToMasterBean> ctmList = jdbcTemplate.query(CashToMasterQueryUtil.CASH_TO_MASTER_VIEW,new Object[]{ctm.getVesselCode(),Integer.parseInt(ctm.getPeriod()),ctm.getItem(),ctm.getCounter(),ctm.getPort()}, new BeanPropertyRowMapper(CashToMasterBean.class));
		cashToMasterBean=ctmList.get(0);
		}
		catch (DataAccessException e) {
			//LOGGER.error("Error in Cash to Master List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return cashToMasterBean;
	}

	public List viewDetail(String lpoNo, DanaosLpoBean lpobean) {

		int[] types = new int[] { Types.VARCHAR };
		Object[] params = new Object[] { lpoNo };
		ArrayList aa = new ArrayList();
		double totalcast = 0;
		double netdiscount = 0;
		List<Map<String, Object>> row = jdbcTemplate.queryForList(DanaosLpoQueryUtil.detailTableQuery, params, types);
		for (Map m : row) {
			DanaosLpoDetailBean lbean = new DanaosLpoDetailBean();
			System.out.println("iteeeeee" + (String) m.get("item"));

			lbean.setItem((String) m.get("item"));
			lbean.setPacking((String) m.get("packing"));
			lbean.setProduct((String) m.get("full"));
			lbean.setOrderQty(((BigDecimal) m.get("orderQty")).intValue());
			lbean.setUnitPrice((((BigDecimal) m.get("unitPrice")).doubleValue()));
			lbean.setDiscountPercent(((BigDecimal) m.get("discount")).doubleValue());
			lbean.setDiscountAmount(((BigDecimal) m.get("discountAmount")).doubleValue());
			double total = ((BigDecimal) m.get("orderQty")).intValue() * (((BigDecimal) m.get("unitPrice")).doubleValue());
			double net = (((BigDecimal) m.get("discountAmount")).doubleValue());
			netdiscount += net;

			totalcast += total;
			lbean.setCost(total);
			System.out.println("netDiscount" + net);
			lbean.setTotalcost(totalcast);
			aa.add(lbean);
		}
		System.out.println("tootalcost:" + totalcast);
		double netdiscountToal = totalcast - netdiscount;
		System.out.println("netdiscountttttt" + netdiscount);

		lpobean.setTotalcost(totalcast);
		lpobean.setNetdiscount(netdiscount);
		lpobean.setNetdiscountToal(netdiscountToal);

		return aa;

	}
	
	
	@Override
	public CashToMasterResultBean saveCashToMaster(CashToMasterBean cashToMasterBean) throws CustomException {
		System.out.println("CTM appraove");
		CashToMasterResultBean cashToMasterResultBean=new CashToMasterResultBean();
		
			SimpleDateFormat sf = new SimpleDateFormat("dd/MM/yyyy");
			Date date = new Date();
			String sCurrentDate = sf.format(date);
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String companyCode=null;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CrewAllocationQueryUtil.GET_COMPANY_CODE, new Object[]{cashToMasterBean.getVesselName().trim()});
			for (Map row : rows) {
				companyCode=(String)row.get("company_code");
			}
			
			
			if(companyCode!=null &&  !companyCode.trim().isEmpty()){
				String journalNumber = generateJournalNumber(companyCode,cashToMasterBean.getAsOfDate());
				String sRefNo = getRefernceNo(companyCode, journalNumber);
				
				System.out.println("crew allotment jv no."+journalNumber);
				Date currDate=new Date();
				String narration="Cash To Master : "+cashToMasterBean.getRemarks();
				
				double tcAmount=0,bcAmount=0;
				tcAmount=cashToMasterBean.getUsdAmount() *cashToMasterBean.getExchangeRate();
				 bcAmount = cashToMasterBean.getUsdAmount();
				int iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNumber, cashToMasterBean.getAsOfDate(),
						narration, userId, companyCode, sRefNo });
				//vessel, period, year, item, counter, danaos_jv_ref_no, currency, ex_rate, bc_amount," 
				//		tc_amount, remarks, as_of_date, port, jv_no, status, created_by, created_date
				jdbcTemplate.update(CashToMasterQueryUtil.CASH_TO_MASTER_SAVE, new Object[] { cashToMasterBean.getVesselName().trim(),cashToMasterBean.getAsOfDate(),Integer.parseInt(cashToMasterBean.getPeriod()),cashToMasterBean.getYear(),
						cashToMasterBean.getItem(),cashToMasterBean.getCounter(),cashToMasterBean.getJournalRefNo(),cashToMasterBean.getCurrency(),cashToMasterBean.getExchangeRate(),
						bcAmount,tcAmount,cashToMasterBean.getRemarks(),cashToMasterBean.getPort(),journalNumber,userId});
				
				int iJvDtlCount = 1;
						jdbcTemplate.update(
								CashToMasterQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, AccountsConstants.CASH_IN_SHIP_MASTER_CASH_ON_HAND, cashToMasterBean.getCurrency(),cashToMasterBean.getExchangeRate(),
										tcAmount, 0, narration, null, null,
										cashToMasterBean.getVesselName().trim(), null, AccountsConstants.CASH_IN_SHIP_MASTER_CASH_ON_HAND.substring(0, 4),
										bcAmount, 0, iJvDtlCount,  null, null, null, null, null, null, null, null,
										companyCode, null, null, null, 0, sRefNo });
						iJvDtlCount++;
						jdbcTemplate.update(
								CashToMasterQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber,  "20080025", cashToMasterBean.getCurrency(), cashToMasterBean.getExchangeRate(), 0,
										tcAmount, narration, null, null,
										cashToMasterBean.getVesselName().trim(), null, AccountsConstants.INTER_COMPANY_MANAGING_ACCOUNTS_AH.substring(0, 4), 0,
										bcAmount, iJvDtlCount, null, null, null, null, null, null, null, null,
										companyCode, null, null, null, 0, sRefNo });
		
						iJvDtlCount++;
						
				
						cashToMasterResultBean.setSuccess(true);
						cashToMasterResultBean.setMessage("Crew allotment approved successfully!");
			
			
			}else{
				cashToMasterResultBean.setSuccess(false);
				cashToMasterResultBean.setMessage(cashToMasterBean.getVesselName()+": vessel is not mapped with company!");
			}
			
			
		return cashToMasterResultBean;
	}
	
	public String generateJournalNumber(String sCompanyCode,String asOfDate) {

		String sLocnName="";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
				new Object[] {sCompanyCode});
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);
		
		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "",sJVLocn="",sJVstartingNo="";
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);
			
			String [] a=asOfDate.split("/");
			if(a!=null && a.length==3){
				
				sCurrentYear =a[2].substring(2,4);
			}

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName+"MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + sCurrentYear;				
				sJVstartingNo = sLocnName+"MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] {sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJV" + sCurrentYear + "%";
				sJVYear = "MJV" + sCurrentYear;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + sCurrentYear+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW,
						new Object[] {sJVstartingNo, "JV", sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}
	
	public String getRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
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
	private String getCompanyBasedOnVessel(String sVesselCode) {
		String sCompanyCode = "";
		List<Map<String, Object>> objRow = jdbcTemplate.queryForList(DanaosToSimaMigrationQueryUtil.getVesselCompany, new Object[] { sVesselCode.trim() });

		for (Map row : objRow) {
			sCompanyCode = (String) row.get("COMPANY_CODE");
		}
		return sCompanyCode;
	}
	

	
}
