package com.feedertech.danaos.crewsallocation;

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
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class CrewAllocationDAOImpl implements CrewAllocationDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CrewAllocationDAOImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<CrewsAllocationBean> getCrewsAllocation() throws CustomException {
		
		try {
			List<CrewsAllocationBean> lCrewsAllocationBean = jdbcTemplate.query(CrewAllocationQueryUtil.GET_CREW_ALLOT_LIST,
					new BeanPropertyRowMapper<>(CrewsAllocationBean.class));
			return lCrewsAllocationBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0217","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
	}
@Override
	public CrewsAllocationBean getCrewsAllocationView(CrewsAllocationBean objCrewsAllocationBean) throws CustomException {
		
		List<CrewAllocationDetailBean> lCrewAllocationDetailBean = new ArrayList<>();
		List<CrewRemittanceBean> lCrewRemittanceBean = new ArrayList<>();
		System.out.println("Crew Allocations=" + objCrewsAllocationBean.getVessel() + "=" + objCrewsAllocationBean.getPeriod() + "="
				+ objCrewsAllocationBean.getYearCrew() + "=" + objCrewsAllocationBean.getDateCrew());
		try {
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { objCrewsAllocationBean.getVessel(),Integer.parseInt( objCrewsAllocationBean.getPeriod()),
					objCrewsAllocationBean.getYearCrew(), objCrewsAllocationBean.getDateCrew() };
			System.out.println(params);
			double dTotalAmount = 0.0;
			double dTtlAmt = 0.0;
			// double dTotalAmountUSD = 0.0;
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CrewAllocationQueryUtil.sGETCREWVIEW1, params);
			for (Map row : rows) {
				CrewAllocationDetailBean crewAllocDtl = new CrewAllocationDetailBean();
				CrewRemittanceBean objCrewRemittanceBean = new CrewRemittanceBean();
				crewAllocDtl.setCrewName(String.valueOf(row.get("PERSONS_NAME")) +" "+String.valueOf(row.get("PERSONS_SURNAME")));
				crewAllocDtl.setAccountNo(String.valueOf(row.get("BANK_ACCOUNT_NO")));
				crewAllocDtl.setAllocationType("");
				crewAllocDtl.setAllocationDate(String.valueOf(row.get("asOfDate")));
				crewAllocDtl.setCurrency(String.valueOf(row.get("ALLOT_BOOK_CURR")));
				dTotalAmount += Double.parseDouble(row.get("ALLOT_PAID_AMOUNT").toString());
				crewAllocDtl.setAmount(Double.parseDouble(row.get("ALLOT_PAID_AMOUNT").toString()));
				crewAllocDtl.setCountry("");
				objCrewRemittanceBean.setfName(String.valueOf(row.get("PERSONS_NAME")));
				objCrewRemittanceBean.setlName(String.valueOf(row.get("PERSONS_SURNAME")));
				objCrewRemittanceBean.setPersonCode(String.valueOf(row.get("PERSONS_CODE")));
				objCrewRemittanceBean.setDesignation("");
				objCrewRemittanceBean.setCurrency(String.valueOf(row.get("ALLOT_BOOK_CURR")));
				objCrewRemittanceBean.setBank(String.valueOf(row.get("BANK_NAME")));
				objCrewRemittanceBean.setBranch(String.valueOf(row.get("BRANCH_NAME")));
				objCrewRemittanceBean.setBeneficiary(String.valueOf(row.get("BANK_BENEFICIARY")));
				objCrewRemittanceBean.setAccNo(String.valueOf(row.get("BANK_ACCOUNT_NO")));
				objCrewRemittanceBean.setiBan(String.valueOf(row.get("BANK_IBAN")));
				objCrewRemittanceBean.setPayingBank("");
				objCrewRemittanceBean.setAllotType("");
				dTtlAmt += Double.parseDouble(row.get("ALLOT_PAID_AMOUNT").toString());
				objCrewRemittanceBean.setAmount(Double.parseDouble(row.get("ALLOT_PAID_AMOUNT").toString()));
				objCrewRemittanceBean.setCountry("");
				objCrewRemittanceBean.setAllocationDate(row.get("asOfDate").toString());
				lCrewAllocationDetailBean.add(crewAllocDtl);
				lCrewRemittanceBean.add(objCrewRemittanceBean);
			}
			objCrewsAllocationBean = objCrewsAllocationBean;
			objCrewsAllocationBean.setlCrewAllocationDetailBean(lCrewAllocationDetailBean);
			objCrewsAllocationBean.setlCrewRemittanceBean(lCrewRemittanceBean);
			objCrewsAllocationBean.setTotalAmt(dTotalAmount);
			return objCrewsAllocationBean;
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public CrewsAllocationResultBean crewAllotmentApprove(CrewsAllocationBean objCrewsAllocationBean) throws CustomException {
		System.out.println("crew allotment appraove");
		CrewsAllocationResultBean crewsAllocationResultBean=new CrewsAllocationResultBean();
		
			SimpleDateFormat sf = new SimpleDateFormat("dd/MM/yyyy");
			Date date = new Date();
			//String sCurrentDate = sf.format(date);
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String companyCode="";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CrewAllocationQueryUtil.GET_COMPANY_CODE, new Object[]{objCrewsAllocationBean.getVessel().trim()});
			for (Map row : rows) {
				companyCode=(String)row.get("company_code");
			}
			if(companyCode!=null &&  !companyCode.trim().isEmpty()){
				String journalNumber = generateJournalNumber(companyCode,objCrewsAllocationBean.getCrewAllocDate());
				String sRefNo = getRefernceNo(companyCode, journalNumber);
				
				System.out.println("crew allotment jv no."+journalNumber);
				Date currDate=new Date();
				String narration=objCrewsAllocationBean.getVessel()+" "+objCrewsAllocationBean.getPeriod();
				
				 int iJvHdr = jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNumber, objCrewsAllocationBean.getCrewAllocDate(),
						narration, userId, companyCode, sRefNo });
				jdbcTemplate.update(CrewAllocationQueryUtil.SAVE_CREW_ALLOT_HDR, new Object[] { objCrewsAllocationBean.getVessel().trim(),Integer.parseInt(objCrewsAllocationBean.getPeriod()),objCrewsAllocationBean.getYearCrew(),
						objCrewsAllocationBean.getTotalAmt(),userId,journalNumber,objCrewsAllocationBean.getDateCrew(),objCrewsAllocationBean.getCrewAllocDate()});
				
				int iJvDtlCount = 1;
				for (CrewAllocationDetailBean crewAllotDtl : objCrewsAllocationBean.getlCrewAllocationDetailBean()) {
					String remarks="Crew allotment for: "+objCrewsAllocationBean.getVessel()+" "+crewAllotDtl.getCrewName()+" "+crewAllotDtl.getAccountNo();
						jdbcTemplate.update(
								CrewAllocationQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, AccountsConstants.CASH_IN_SHIP_MASTER_CASH_ON_HAND, "USD", 1,
										crewAllotDtl.getAmount(), 0, remarks, null, null,
										objCrewsAllocationBean.getVessel().trim(), null, AccountsConstants.CASH_IN_SHIP_MASTER_CASH_ON_HAND.substring(0, 4),
										crewAllotDtl.getAmount(), 0, iJvDtlCount,  null, null, null, null, null, null, null, null,
										companyCode, null, null, null, 0, sRefNo });
						iJvDtlCount++;
						jdbcTemplate.update(
								CrewAllocationQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNumber, "20080025", "USD", 1, 0,
										crewAllotDtl.getAmount(), remarks, null, null,
										objCrewsAllocationBean.getVessel().trim(), null,  "20080025".substring(0, 4), 0,
										crewAllotDtl.getAmount(), iJvDtlCount, null, null, null, null, null, null, null, null,
										companyCode, null, null, null, 0, sRefNo });
		
						iJvDtlCount++;
						
						jdbcTemplate.update(CrewAllocationQueryUtil.SAVE_CREW_ALLOT_DTL, new Object[] { crewAllotDtl.getCrewName(), crewAllotDtl.getAccountNo(),objCrewsAllocationBean.getDateCrew(),crewAllotDtl.getAmount(),"USD",1 });
				} 
				crewsAllocationResultBean.setSuccess(true);
				crewsAllocationResultBean.setMessage("Crew allotment approved successfully!");
			
			
			}else{
				crewsAllocationResultBean.setSuccess(false);
				crewsAllocationResultBean.setMessage(objCrewsAllocationBean.getVessel()+": vessel is not mapped with company!");
			}
			
			
		return crewsAllocationResultBean;
	}
	
	public String generateJournalNumber(String sCompanyCode,String crewdata) {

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
			
			String [] a=crewdata.split("/");
			if(a!=null && a.length==3){
				
				sCurrentYear =a[2].substring(2,4);
			}

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName+"MJV" + sCurrentYear + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + sCurrentYear;				
				sJVstartingNo = sLocnName+"mJV" + sCurrentYear+"00001";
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
						new Object[] {sJVstartingNo, sJVLocn, sJVYearWithLike });
				//changed query (old - AUTO_GEN_PG_JOURNAL_NO) - 01-11-2016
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
		List<String> lOwnersCompany = new ArrayList<>();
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

	@Override
	public CrewsAllocationResultBean searchlist(CrewsAllocationBean refbean) {
		// TODO Auto-generated method stub
		CrewsAllocationResultBean resultBean = new CrewsAllocationResultBean();
		List<CrewsAllocationBean> searchList1 = new ArrayList<>();
		try {
			String QryCond = CrewAllocationQueryUtil.search;
			if(refbean.getVessel() != null && !refbean.getVessel().isEmpty() && !refbean.getVessel().equalsIgnoreCase("select")){
			 QryCond = QryCond + " where v.VESSEL_name like '"+refbean.getVessel()+"%'";
			}
			if(refbean.getPeriod() != null && !refbean.getPeriod().isEmpty() && !refbean.getPeriod().equalsIgnoreCase("0")){
			 QryCond = QryCond + " AND ad.ALLOT_PERIOD = "+refbean.getPeriod()+" ";
			}
			if(refbean.getYearCrew() != null && !refbean.getYearCrew().isEmpty() && !refbean.getYearCrew().equalsIgnoreCase("0")){
			 QryCond = QryCond + " AND ad.ALLOT_YEAR like '"+refbean.getYearCrew()+"%' ";
			}
			List<CrewsAllocationBean> searchList = jdbcTemplate.query(QryCond,
					new BeanPropertyRowMapper<>(CrewsAllocationBean.class));

			resultBean.setSearchList(searchList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			resultBean.setMessage("failure");
			//LOGGER.error("Error in ", e);
		}
		return resultBean;
	}

//	@Override
//	public CrewsAllocationBean ExcelExport(CrewsAllocationBean ref) throws CustomException {
//		// TODO Auto-generated method stub
//		return null;
//	}

	@Override
	public CrewsAllocationBean ExcelExport(List<CrewsAllocationBean> list) throws CustomException {
		// TODO Auto-generated method stub
		return null;
	}
@Override
	public List<CrewsAllocationBean> generateDynamicExcel(CrewsAllocationBean bean) {
		List<CrewsAllocationBean> list1 = new ArrayList<>();
		String vessel = bean.getVessel();
		String period = bean.getPeriod();
		String year =bean.getYearCrew();
		//Object[] params = new Object[] {period,year,vessel };
		//System.out.println(params);
		try{
			String query =CrewAllocationQueryUtil.get_search_list_harsha;
			System.out.println("query:"+query);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			list1 = jdbcTemplate.query(query,new BeanPropertyRowMapper<>(CrewsAllocationBean.class),Integer.parseInt(period),year,vessel);
//	
		}catch(Exception e){
			e.printStackTrace();
		}
		return list1;
	}
}
