package com.feedertech.reports.finance.generalLedger;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.util.StringUtils;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.user.UserMasterBean;

@Repository
public class GeneralLedgerDaoImpl implements GeneralLedgerDao {

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
    AuditLogDAO auditLogDao;
	
	@Override
	public List<SelectivityBean> getGroupHeadList() {
		List<SelectivityBean> lSubGroupList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if("E365".equalsIgnoreCase(userDetails.getUserId()) || "E1226".equalsIgnoreCase(userDetails.getUserId()) || "E1255".equalsIgnoreCase(userDetails.getUserId())) {
			lSubGroupList = jdbcTemplate.query(GeneralLedgerQueryUtil.GET_GRP_LIST_MYRA,
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
			else {
				lSubGroupList = jdbcTemplate.query(GeneralLedgerQueryUtil.GET_GRP_LIST,
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			}

		} catch (DataAccessException e) {
		}
		return lSubGroupList;
	}
	
	@Override
	public List<SelectivityBean> getActivitytype() {
		List<SelectivityBean> lActivitygroup = new ArrayList<>();
		try {
			lActivitygroup = jdbcTemplate.query(GeneralLedgerQueryUtil.GET_ACTIVITY_LIST,
					new BeanPropertyRowMapper<>(SelectivityBean.class));

		} catch (DataAccessException e) {
		}
		return lActivitygroup;
	}
	
	
	@Override
	public String getactivityname(String activitycode){
		String activityname="";
		try{
			activityname=jdbcTemplate.queryForObject(GeneralLedgerQueryUtil.GET_ACTIVITY_NAME,new Object[]{activitycode},String.class);
			//objbean.setActivityname(activityname);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return activityname;
	}
	
	
	@Override
	public List<SelectivityBean> getVoyageList(String activityCode) {
		List<SelectivityBean> voyageList = new ArrayList<>();
		try {
			voyageList = jdbcTemplate.query(GeneralLedgerQueryUtil.GET_VOYAGE_LIST,new Object[]{activityCode},
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			return voyageList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return voyageList;
	}
	
	@Override
	public List<SelectivityBean> getVesselList(String activityCode) {
		List<SelectivityBean> vesselList = new ArrayList<>();
		try {
			vesselList = jdbcTemplate.query(GeneralLedgerQueryUtil.GET_VESSEL_LIST,new Object[]{activityCode},
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			return vesselList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return vesselList;
	}
	
	@Override
	public List<SelectivityBean> getSectorList(String activityCode) {
		List<SelectivityBean> sectorList = new ArrayList<>();
		try {
			sectorList = jdbcTemplate.query(GeneralLedgerQueryUtil.GET_SERVICE_LIST,new Object[]{activityCode},
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			return sectorList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Voyage List", e);
		}
		return sectorList;
	}
	
	@Override
	public List<GeneralLedgerBean> getGeneralLedgerReport(GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
		GeneralLedgerBean objGeneralLedgerOPBean = new GeneralLedgerBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();


		try {
			
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="",subGroupCode = "",mainAcctCode = "",subAcctCode = "",vessel="",voyage="",sector="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode=companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}
			}
		//	System.out.println("compCode::::"+compCode);
			String groupCode="";
			if(objGeneralLedgerBean.getGroupCode() !=""){
				String groupCodes[] = objGeneralLedgerBean.getGroupCode().split(",");
				for(int i=0;i<groupCodes.length;i++){
					if(groupCode==""){
						groupCode=groupCodes[i];
					}					
					else{
						groupCode+=","+groupCodes[i];
					}
				}
				
				/*for(int i=0;i<groupCodes.length;i++){
					if(groupCodes.length >0){
						if(groupCode==""){
							if(groupCodes.length == 1)
								groupCode=" AND ( GL.SUB_GROUP_CODE LIKE '"+groupCodes[i]+"%' )";
							else
								groupCode=" AND ( GL.SUB_GROUP_CODE LIKE '"+groupCodes[i]+"%'";
						}					
						else{
							if(groupCodes.length -1 == i)
								groupCode+=" OR GL.SUB_GROUP_CODE LIKE '"+groupCodes[i]+"%' )";
							else
								groupCode+=" OR GL.SUB_GROUP_CODE LIKE '"+groupCodes[i]+"%'";
						}
					}
				}*/
			}
			
			
			
			/*String sDynamicQuery = GeneralLedgerQueryUtil.GET_GENERAL_LEDGER_LIST_SG_LEVEL;
			
			if (groupCode != "") {
				sDynamicQuery += groupCode;
			}*/
			if (objGeneralLedgerBean.getSubGroupCode() != "") 
				subGroupCode = objGeneralLedgerBean.getSubGroupCode();
			else
				subGroupCode = null;
			if (objGeneralLedgerBean.getMainAccountCode() != "") 
				mainAcctCode = objGeneralLedgerBean.getMainAccountCode();
			else
				mainAcctCode = null;
			if (objGeneralLedgerBean.getSubAccountCode() != "") 
				subAcctCode = objGeneralLedgerBean.getSubAccountCode();
			else
				subAcctCode = null;
			if (objGeneralLedgerBean.getVesselCode() != "") 
				vessel = objGeneralLedgerBean.getVesselCode();
			else
				vessel = null;
			if (objGeneralLedgerBean.getVoyageCode() != "") 
				voyage = objGeneralLedgerBean.getVoyageCode();
			else
				voyage = null;
			if (objGeneralLedgerBean.getSectorCode() != "") 
				sector = objGeneralLedgerBean.getSectorCode();
			else
				sector = null;
				/*if(objGeneralLedgerBean.getMainAccountCode().equals("10070004") || objGeneralLedgerBean.getMainAccountCode().equals("10050001") || objGeneralLedgerBean.getMainAccountCode().equals("10050002") || objGeneralLedgerBean.getMainAccountCode().equals("50060004"))
					sDynamicQuery += " AND trim(GL.vessel_code) = '" + objGeneralLedgerBean.getSubAccountCode() + "'";
				else	
					sDynamicQuery += " AND trim(GL.SUB_ACCOUNT_CODE) = '" + objGeneralLedgerBean.getSubAccountCode() + "'";*/
			
			
/*				sDynamicQuery += " AND trim(COMPANY_CODE) in ("+compCode+")";
			
			sDynamicQuery = "select * from fn_gl_view1('C0003', TO_DATE('01/01/2016','DD/MM/YYYY'), TO_DATE('31/12/2016','DD/MM/YYYY'), '10,20', '1008', '10080001', 'PYAN0011')";
			
			System.out.println("+++++++++++++++++++Dynamic Query++++++++++++++++++++++");
			System.out.println(sDynamicQuery);*/ 
			if(("E365".equalsIgnoreCase(userDetails.getUserId()) || "E1226".equalsIgnoreCase(userDetails.getUserId()) || "E1255".equalsIgnoreCase(userDetails.getUserId())) && (mainAcctCode==null || mainAcctCode=="") ) {
				lGeneralLedgerList= jdbcTemplate.query(GeneralLedgerQueryUtil.GET_VIEW_REPORT1_MYRA,
						new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),groupCode,subGroupCode,mainAcctCode,subAcctCode },
						new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
			}
			else {
				lGeneralLedgerList= jdbcTemplate.query(GeneralLedgerQueryUtil.GET_VIEW_REPORT1,
						new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),groupCode,subGroupCode,mainAcctCode,subAcctCode,vessel,voyage,sector },
						new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
			}

//			if(objGeneralLedgerBean.getMainAccountCode() !=null && objGeneralLedgerBean.getMainAccountCode() !=""){
//				objGeneralLedgerBean=getOpeningBalance(objGeneralLedgerBean);
//				objGeneralLedgerBean.setOpeningBalance(objGeneralLedgerOPBean.getOpeningBalance());
//				objGeneralLedgerBean.setOpeningBalanceTC(objGeneralLedgerOPBean.getOpeningBalanceTC());
//
//				lGeneralLedgerList.add(objGeneralLedgerBean);
//				//second
//			}else{
//				objGeneralLedgerBean=getOpeningBalance(objGeneralLedgerBean);
//				objGeneralLedgerBean.setOpeningBalance(objGeneralLedgerOPBean.getOpeningBalance());
//				objGeneralLedgerBean.setOpeningBalanceTC(objGeneralLedgerOPBean.getOpeningBalanceTC());
//				lGeneralLedgerList.add(objGeneralLedgerBean);
//			} 
//			

		
			try {
				GeneralLedgerBean beanLog = new GeneralLedgerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0298","general_ledger","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
		}catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lGeneralLedgerList;
	}
	
	@Override
	public List<GeneralLedgerBean> getGeneralLedgerReportCurrBased(GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
		GeneralLedgerBean objGeneralLedgerOPBean = new GeneralLedgerBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();


		try {
			
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="",subGroupCode = "",mainAcctCode = "",subAcctCode = "",vessel="",voyage="",sector="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode=companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}
			}
		//	System.out.println("compCode::::"+compCode);
			String groupCode="";
			if(objGeneralLedgerBean.getGroupCode() !=""){
				String groupCodes[] = objGeneralLedgerBean.getGroupCode().split(",");
				for(int i=0;i<groupCodes.length;i++){
					if(groupCode==""){
						groupCode=groupCodes[i];
					}					
					else{
						groupCode+=","+groupCodes[i];
					}
				}
				
				/*for(int i=0;i<groupCodes.length;i++){
					if(groupCodes.length >0){
						if(groupCode==""){
							if(groupCodes.length == 1)
								groupCode=" AND ( GL.SUB_GROUP_CODE LIKE '"+groupCodes[i]+"%' )";
							else
								groupCode=" AND ( GL.SUB_GROUP_CODE LIKE '"+groupCodes[i]+"%'";
						}					
						else{
							if(groupCodes.length -1 == i)
								groupCode+=" OR GL.SUB_GROUP_CODE LIKE '"+groupCodes[i]+"%' )";
							else
								groupCode+=" OR GL.SUB_GROUP_CODE LIKE '"+groupCodes[i]+"%'";
						}
					}
				}*/
			}
			
			
			
			/*String sDynamicQuery = GeneralLedgerQueryUtil.GET_GENERAL_LEDGER_LIST_SG_LEVEL;
			
			if (groupCode != "") {
				sDynamicQuery += groupCode;
			}*/
			if (objGeneralLedgerBean.getSubGroupCode() != "") 
				subGroupCode = objGeneralLedgerBean.getSubGroupCode();
			else
				subGroupCode = null;
			if (objGeneralLedgerBean.getMainAccountCode() != "") 
				mainAcctCode = objGeneralLedgerBean.getMainAccountCode();
			else
				mainAcctCode = null;
			if (objGeneralLedgerBean.getSubAccountCode() != "") 
				subAcctCode = objGeneralLedgerBean.getSubAccountCode();
			else
				subAcctCode = null;
			if (objGeneralLedgerBean.getVesselCode() != "") 
				vessel = objGeneralLedgerBean.getVesselCode();
			else
				vessel = null;
			if (objGeneralLedgerBean.getVoyageCode() != "") 
				voyage = objGeneralLedgerBean.getVoyageCode();
			else
				voyage = null;
			if (objGeneralLedgerBean.getSectorCode() != "") 
				sector = objGeneralLedgerBean.getSectorCode();
			
			
				lGeneralLedgerList= jdbcTemplate.query(GeneralLedgerQueryUtil.GET_VIEW_REPORT1_CURRENCY_BASED,
						new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),groupCode,subGroupCode,mainAcctCode,subAcctCode,vessel,voyage,sector },
						new BeanPropertyRowMapper<>(GeneralLedgerBean.class));


		
			try {
				GeneralLedgerBean beanLog = new GeneralLedgerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0298","general_ledger_new","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
		}catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lGeneralLedgerList;
	}

	@Override
	public List<GeneralLedgerBean> getGeneralLedgerAHLevel(GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerAHList = new ArrayList<>();
		try {
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="",subGroupCode = "",mainAcctCode = "",subAcctCode = "",vessel="",voyage="",sector="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode=companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}
			}
			
			String groupCode="";
			if(objGeneralLedgerBean.getGroupCode() !=""){
				String groupCodes[] = objGeneralLedgerBean.getGroupCode().split(",");
				for(int i=0;i<groupCodes.length;i++){
					if(groupCode==""){
						groupCode=groupCodes[i];
					}					
					else{
						groupCode+=","+groupCodes[i];
					}
				}
			}
			if (objGeneralLedgerBean.getSubGroupCode() != "") 
				subGroupCode = objGeneralLedgerBean.getSubGroupCode();
			else
				subGroupCode = null;
			if (objGeneralLedgerBean.getMainAccountCode() != "") 
				mainAcctCode = objGeneralLedgerBean.getMainAccountCode();
			else
				mainAcctCode = null;
			if (objGeneralLedgerBean.getSubAccountCode() != "") 
				subAcctCode = objGeneralLedgerBean.getSubAccountCode();
			else
				subAcctCode = null;
			if (objGeneralLedgerBean.getVesselCode() != "") 
				vessel = objGeneralLedgerBean.getVesselCode();
			else
				vessel = null;
			if (objGeneralLedgerBean.getVoyageCode() != "") 
				voyage = objGeneralLedgerBean.getVoyageCode();
			else
				voyage = null;
			if (objGeneralLedgerBean.getSectorCode() != "") 
				sector = objGeneralLedgerBean.getSectorCode();
			/*String sDynamicQuery = GeneralLedgerQueryUtil.GET_GENERAL_LEDGER_LIST_AH_LEVEL;

			if (groupCode != "") {
				sDynamicQuery += groupCode;
			}
			
			if (objGeneralLedgerBean.getMainAccountCode() != "") {
				sDynamicQuery += " AND trim(GL.ACCOUNT_HEAD) = '" + objGeneralLedgerBean.getMainAccountCode() + "'";
			}

			if (objGeneralLedgerBean.getSubAccountCode() != "") {
				if(objGeneralLedgerBean.getMainAccountCode().equals("10070004") || objGeneralLedgerBean.getMainAccountCode().equals("10050001") || objGeneralLedgerBean.getMainAccountCode().equals("10050002") || objGeneralLedgerBean.getMainAccountCode().equals("50060004"))
					sDynamicQuery += " AND trim(GL.vessel_code) = '" + objGeneralLedgerBean.getSubAccountCode() + "'";
				else
					sDynamicQuery += " AND trim(GL.SUB_ACCOUNT_CODE) = '" + objGeneralLedgerBean.getSubAccountCode() + "'";
			}
			sDynamicQuery += " AND trim(COMPANY_CODE) in ("+compCode+")";
			sDynamicQuery += " GROUP BY GL.ACCOUNT_HEAD,AH.ACCT_HEAD_NAME ";*/
			
			lGeneralLedgerAHList= jdbcTemplate.query(GeneralLedgerQueryUtil.GET_VIEW_REPORT2,
					new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mainAcctCode,subAcctCode,vessel,voyage,sector },
					new BeanPropertyRowMapper<>(GeneralLedgerBean.class));

		} catch (DataAccessException e) {

		}
		return lGeneralLedgerAHList;
	}
	
	@Override
	public List<GeneralLedgerBean> getGeneralLedgerAHLevelCurrBased(GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerAHList = new ArrayList<>();
		try {
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="",subGroupCode = "",mainAcctCode = "",subAcctCode = "",vessel="",voyage="",sector="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode=companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}
			}
			
			String groupCode="";
			if(objGeneralLedgerBean.getGroupCode() !=""){
				String groupCodes[] = objGeneralLedgerBean.getGroupCode().split(",");
				for(int i=0;i<groupCodes.length;i++){
					if(groupCode==""){
						groupCode=groupCodes[i];
					}					
					else{
						groupCode+=","+groupCodes[i];
					}
				}
			}
			if (objGeneralLedgerBean.getSubGroupCode() != "") 
				subGroupCode = objGeneralLedgerBean.getSubGroupCode();
			else
				subGroupCode = null;
			if (objGeneralLedgerBean.getMainAccountCode() != "") 
				mainAcctCode = objGeneralLedgerBean.getMainAccountCode();
			else
				mainAcctCode = null;
			if (objGeneralLedgerBean.getSubAccountCode() != "") 
				subAcctCode = objGeneralLedgerBean.getSubAccountCode();
			else
				subAcctCode = null;
			if (objGeneralLedgerBean.getVesselCode() != "") 
				vessel = objGeneralLedgerBean.getVesselCode();
			else
				vessel = null;
			if (objGeneralLedgerBean.getVoyageCode() != "") 
				voyage = objGeneralLedgerBean.getVoyageCode();
			else
				voyage = null;
			if (objGeneralLedgerBean.getSectorCode() != "") 
				sector = objGeneralLedgerBean.getSectorCode();
			/*String sDynamicQuery = GeneralLedgerQueryUtil.GET_GENERAL_LEDGER_LIST_AH_LEVEL;

			if (groupCode != "") {
				sDynamicQuery += groupCode;
			}
			
			if (objGeneralLedgerBean.getMainAccountCode() != "") {
				sDynamicQuery += " AND trim(GL.ACCOUNT_HEAD) = '" + objGeneralLedgerBean.getMainAccountCode() + "'";
			}

			if (objGeneralLedgerBean.getSubAccountCode() != "") {
				if(objGeneralLedgerBean.getMainAccountCode().equals("10070004") || objGeneralLedgerBean.getMainAccountCode().equals("10050001") || objGeneralLedgerBean.getMainAccountCode().equals("10050002") || objGeneralLedgerBean.getMainAccountCode().equals("50060004"))
					sDynamicQuery += " AND trim(GL.vessel_code) = '" + objGeneralLedgerBean.getSubAccountCode() + "'";
				else
					sDynamicQuery += " AND trim(GL.SUB_ACCOUNT_CODE) = '" + objGeneralLedgerBean.getSubAccountCode() + "'";
			}
			sDynamicQuery += " AND trim(COMPANY_CODE) in ("+compCode+")";
			sDynamicQuery += " GROUP BY GL.ACCOUNT_HEAD,AH.ACCT_HEAD_NAME ";*/
			
			lGeneralLedgerAHList= jdbcTemplate.query(GeneralLedgerQueryUtil.GET_VIEW_REPORT2_CURRENCY_BASED,
					new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mainAcctCode,subAcctCode,vessel,voyage,sector },
					new BeanPropertyRowMapper<>(GeneralLedgerBean.class));

		} catch (DataAccessException e) {
             e.printStackTrace();
		}
		return lGeneralLedgerAHList;
	}

	@Override
	public List<GeneralLedgerBean> getGLTransactionLevel(GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerTransactionList = new ArrayList<>();
		try {
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="",subGroupCode = "",mainAcctCode = "",subAcctCode = "",vessel="",voyage="",sector="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode=companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}
			}
			
			String groupCode="";
			if(objGeneralLedgerBean.getGroupCode() !=""){
				String groupCodes[] = objGeneralLedgerBean.getGroupCode().split(",");
				for(int i=0;i<groupCodes.length;i++){
					if(groupCode==""){
						groupCode=groupCodes[i];
					}					
					else{
						groupCode+=","+groupCodes[i];
					}
				}
			}
			if (objGeneralLedgerBean.getSubGroupCode() != "") 
				subGroupCode = objGeneralLedgerBean.getSubGroupCode();
			else
				subGroupCode = null;
			if (objGeneralLedgerBean.getAccountHeadCode() != "") 
				mainAcctCode = objGeneralLedgerBean.getAccountHeadCode();
			else
				mainAcctCode = null;
			if (objGeneralLedgerBean.getSubAccountCode() != "") 
				subAcctCode = objGeneralLedgerBean.getSubAccountCode();
			else
				subAcctCode = null;
			if (objGeneralLedgerBean.getVesselCode() != "") 
				vessel = objGeneralLedgerBean.getVesselCode();
			else
				vessel = null;
			if (objGeneralLedgerBean.getVoyageCode() != "") 
				voyage = objGeneralLedgerBean.getVoyageCode();
			else
				voyage = null;
			if (objGeneralLedgerBean.getSectorCode() != "") 
				sector = objGeneralLedgerBean.getSectorCode();
			/*String sDynamicQuery = GeneralLedgerQueryUtil.GET_GENERAL_LEDGER_LIST_TRANSACTION_LEVEL;
			
			if (objGeneralLedgerBean.getSubAccountCode() != "") {
				if(objGeneralLedgerBean.getMainAccountCode().equals("10070004") || objGeneralLedgerBean.getMainAccountCode().equals("10050001") || objGeneralLedgerBean.getMainAccountCode().equals("10050002") || objGeneralLedgerBean.getMainAccountCode().equals("50060004"))
					sDynamicQuery += " AND trim(GENERAL_LEDGER.vessel_code) = '" + objGeneralLedgerBean.getSubAccountCode() + "'";
				else
					sDynamicQuery += " AND trim(GENERAL_LEDGER.SUB_ACCOUNT_CODE) = '" + objGeneralLedgerBean.getSubAccountCode() + "'";
			}
			sDynamicQuery += " AND trim(GENERAL_LEDGER.COMPANY_CODE) in ("+compCode+")";
			System.out.println("sDynamicQuery" + sDynamicQuery);
			sDynamicQuery += " Group by LEDGER_DT,ledgerNo,PARTICULARS,CURRENCY_CODE,NARRATION,CONVERSION_RATE,SUB_ACCOUNT_CODE,MLO.MLO_NAME,VM.VENDOR_NAME,PM.PAYER_NAME,SM.NAME,PARTY_INV_NO,ALLOCATION_STATUS,ALLOCATED_TO,lpo.description ,TO_CHAR(LEDGER_DT,'DD-MM-YYYY'),voucher_no ";
			*/
			lGeneralLedgerTransactionList= jdbcTemplate.query(GeneralLedgerQueryUtil.GET_VIEW_REPORT3,
					new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),mainAcctCode,subAcctCode,vessel,voyage,sector },
					new BeanPropertyRowMapper<>(GeneralLedgerBean.class));


		} catch (DataAccessException e) {

		}
		return lGeneralLedgerTransactionList;
	}
	
	@Override
	public List<GeneralLedgerBean> getGLTransactionLevelCurrBased(GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerTransactionList = new ArrayList<>();
		try {
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="",subGroupCode = "",mainAcctCode = "",subAcctCode = "",vessel="",voyage="",sector="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode=companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}
			}
			
			String groupCode="";
			if(objGeneralLedgerBean.getGroupCode() !=""){
				String groupCodes[] = objGeneralLedgerBean.getGroupCode().split(",");
				for(int i=0;i<groupCodes.length;i++){
					if(groupCode==""){
						groupCode=groupCodes[i];
					}					
					else{
						groupCode+=","+groupCodes[i];
					}
				}
			}
			if (objGeneralLedgerBean.getSubGroupCode() != "") 
				subGroupCode = objGeneralLedgerBean.getSubGroupCode();
			else
				subGroupCode = null;
			if (objGeneralLedgerBean.getAccountHeadCode() != "") 
				mainAcctCode = objGeneralLedgerBean.getAccountHeadCode();
			else
				mainAcctCode = null;
			if (objGeneralLedgerBean.getSubAccountCode() != "") 
				subAcctCode = objGeneralLedgerBean.getSubAccountCode();
			else
				subAcctCode = null;
			if (objGeneralLedgerBean.getVesselCode() != "") 
				vessel = objGeneralLedgerBean.getVesselCode();
			else
				vessel = null;
			if (objGeneralLedgerBean.getVoyageCode() != "") 
				voyage = objGeneralLedgerBean.getVoyageCode();
			else
				voyage = null;
			if (objGeneralLedgerBean.getSectorCode() != "") 
				sector = objGeneralLedgerBean.getSectorCode();
			/*String sDynamicQuery = GeneralLedgerQueryUtil.GET_GENERAL_LEDGER_LIST_TRANSACTION_LEVEL;
			
			if (objGeneralLedgerBean.getSubAccountCode() != "") {
				if(objGeneralLedgerBean.getMainAccountCode().equals("10070004") || objGeneralLedgerBean.getMainAccountCode().equals("10050001") || objGeneralLedgerBean.getMainAccountCode().equals("10050002") || objGeneralLedgerBean.getMainAccountCode().equals("50060004"))
					sDynamicQuery += " AND trim(GENERAL_LEDGER.vessel_code) = '" + objGeneralLedgerBean.getSubAccountCode() + "'";
				else
					sDynamicQuery += " AND trim(GENERAL_LEDGER.SUB_ACCOUNT_CODE) = '" + objGeneralLedgerBean.getSubAccountCode() + "'";
			}
			sDynamicQuery += " AND trim(GENERAL_LEDGER.COMPANY_CODE) in ("+compCode+")";
			System.out.println("sDynamicQuery" + sDynamicQuery);
			sDynamicQuery += " Group by LEDGER_DT,ledgerNo,PARTICULARS,CURRENCY_CODE,NARRATION,CONVERSION_RATE,SUB_ACCOUNT_CODE,MLO.MLO_NAME,VM.VENDOR_NAME,PM.PAYER_NAME,SM.NAME,PARTY_INV_NO,ALLOCATION_STATUS,ALLOCATED_TO,lpo.description ,TO_CHAR(LEDGER_DT,'DD-MM-YYYY'),voucher_no ";
			*/
			lGeneralLedgerTransactionList= jdbcTemplate.query(GeneralLedgerQueryUtil.GET_VIEW_REPORT3_CURRENCY_BASED,
					new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),mainAcctCode,subAcctCode,vessel,voyage,sector },
					new BeanPropertyRowMapper<>(GeneralLedgerBean.class));


		} catch (DataAccessException e) {

		}
		return lGeneralLedgerTransactionList;
	}

	@Override
	public List<GeneralLedgerBean> getGeneralLedgerList(GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
		try {
			List<GeneralLedgerBean> lGeneralLedgerSGList = new ArrayList<>();
			lGeneralLedgerSGList = getGeneralLedgerReport(objGeneralLedgerBean);

			for (GeneralLedgerBean objGeneralLedgerSGBean : lGeneralLedgerSGList) {
				List<GeneralLedgerBean> lGeneralLedgerAHList = new ArrayList<>();
				List<GeneralLedgerBean> lGeneralLedgerAHtempList = new ArrayList<>();
				objGeneralLedgerSGBean.setFromDate(objGeneralLedgerBean.getFromDate());
				objGeneralLedgerSGBean.setToDate(objGeneralLedgerBean.getToDate());
				objGeneralLedgerSGBean.setCompanyCode(objGeneralLedgerBean.getCompanyCode());

				if (objGeneralLedgerBean.getSubAccountCode() != "" && objGeneralLedgerBean.getSubAccountCode() != null)
					objGeneralLedgerSGBean.setSubAccountCode(objGeneralLedgerBean.getSubAccountCode());

				lGeneralLedgerAHtempList = getGeneralLedgerAHLevel(objGeneralLedgerSGBean);

				for (GeneralLedgerBean objGeneralLedgerAHBean : lGeneralLedgerAHtempList) {
					List<GeneralLedgerBean> lTransactionList = new ArrayList<>();
					objGeneralLedgerAHBean.setFromDate(objGeneralLedgerBean.getFromDate());
					objGeneralLedgerAHBean.setToDate(objGeneralLedgerBean.getToDate());
					objGeneralLedgerAHBean.setCompanyCode(objGeneralLedgerBean.getCompanyCode());

					if (objGeneralLedgerBean.getSubAccountCode() != "" && objGeneralLedgerBean.getSubAccountCode() != null)
						objGeneralLedgerAHBean.setSubAccountCode(objGeneralLedgerBean.getSubAccountCode());

					lTransactionList = getGLTransactionLevel(objGeneralLedgerAHBean);
					objGeneralLedgerAHBean.setlTransactionList(lTransactionList);
					lGeneralLedgerAHList.add(objGeneralLedgerAHBean);
				}
				objGeneralLedgerSGBean.setlGeneralLedgerAHLevelList(lGeneralLedgerAHList);
				lGeneralLedgerList.add(objGeneralLedgerSGBean);
			}
		} catch (DataAccessException e) {
		}
		return lGeneralLedgerList;
	}
//normsl
	@Override
	public List<GeneralLedgerBean> getSubLedgerReport(GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String subGroupCode = null,mailAcctCode = null,subAcctCode = null;
		try {
//normal
			String sDynamicQuery = null;
			//String sDynamicQuery = GeneralLedgerQueryUtil.GET_SUB_LEDGER_REPORT;
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode=companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}
			}
			
			sDynamicQuery += " AND trim(GENERAL_LEDGER.COMPANY_CODE) in ("+compCode+")";
			
			if(objGeneralLedgerBean.getMainAccountCode() !=null && objGeneralLedgerBean.getMainAccountCode() !=""){
				sDynamicQuery += " AND trim(AH.ACCT_HEAD_CODE) ='"+objGeneralLedgerBean.getMainAccountCode()+"'";
			}
			
			sDynamicQuery +=  " ORDER BY LEDGER_DT DESC ";
			//System.out.println("sDynamicQuery---normal query" +sDynamicQuery );
			/*lGeneralLedgerList = jdbcTemplate.query(sDynamicQuery,new Object[] {objGeneralLedgerBean.getSubAccountCode(),
							objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate() },
					new BeanPropertyRowMapper<GeneralLedgerBean>(GeneralLedgerBean.class));*/
			
			/*if(objGeneralLedgerBean.getSubGroupCode() != null && objGeneralLedgerBean.getSubGroupCode() != "")
				subGroupCode = objGeneralLedgerBean.getSubGroupCode();*/
			if(objGeneralLedgerBean.getMainAccountCode() != null && objGeneralLedgerBean.getMainAccountCode() != "")
				mailAcctCode = objGeneralLedgerBean.getMainAccountCode();
			if(objGeneralLedgerBean.getSubAccountCode() != null && objGeneralLedgerBean.getSubAccountCode() != "")
				subAcctCode = objGeneralLedgerBean.getSubAccountCode();
			if(objGeneralLedgerBean.getSubGroupCode() != null && objGeneralLedgerBean.getSubGroupCode() != "")
				subGroupCode = objGeneralLedgerBean.getSubGroupCode();
			
			if(("E365".equalsIgnoreCase(userDetails.getUserId()) || "E1226".equalsIgnoreCase(userDetails.getUserId()) || "E1255".equalsIgnoreCase(userDetails.getUserId())) && (mailAcctCode==null || mailAcctCode=="") ) {
			lGeneralLedgerList = jdbcTemplate.query(GeneralLedgerQueryUtil.excelByAcctHead_Myra,
					new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mailAcctCode,subAcctCode },
					new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
			}
			else {
				lGeneralLedgerList = jdbcTemplate.query(GeneralLedgerQueryUtil.excelByAcctHead,
						new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mailAcctCode,subAcctCode },
						new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lGeneralLedgerList;
	}
	
	@Override
	public List<GeneralLedgerBean> getSubLedgerReportRP(GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String subGroupCode = null,mailAcctCode = null,subAcctCode = null;
		try {
//normal
			String sDynamicQuery = null;
			//String sDynamicQuery = GeneralLedgerQueryUtil.GET_SUB_LEDGER_REPORT;
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode=companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}
			}
			
			sDynamicQuery += " AND trim(GENERAL_LEDGER.COMPANY_CODE) in ("+compCode+")";
			
			if(objGeneralLedgerBean.getMainAccountCode() !=null && objGeneralLedgerBean.getMainAccountCode() !=""){
				sDynamicQuery += " AND trim(AH.ACCT_HEAD_CODE) ='"+objGeneralLedgerBean.getMainAccountCode()+"'";
			}
			
			sDynamicQuery +=  " ORDER BY LEDGER_DT DESC ";
			//System.out.println("sDynamicQuery---normal query" +sDynamicQuery );
			/*lGeneralLedgerList = jdbcTemplate.query(sDynamicQuery,new Object[] {objGeneralLedgerBean.getSubAccountCode(),
							objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate() },
					new BeanPropertyRowMapper<GeneralLedgerBean>(GeneralLedgerBean.class));*/
			
			/*if(objGeneralLedgerBean.getSubGroupCode() != null && objGeneralLedgerBean.getSubGroupCode() != "")
				subGroupCode = objGeneralLedgerBean.getSubGroupCode();*/
			if(objGeneralLedgerBean.getMainAccountCode() != null && objGeneralLedgerBean.getMainAccountCode() != "")
				mailAcctCode = objGeneralLedgerBean.getMainAccountCode();
			if(objGeneralLedgerBean.getSubAccountCode() != null && objGeneralLedgerBean.getSubAccountCode() != "")
				subAcctCode = objGeneralLedgerBean.getSubAccountCode();
			if(objGeneralLedgerBean.getSubGroupCode() != null && objGeneralLedgerBean.getSubGroupCode() != "")
				subGroupCode = objGeneralLedgerBean.getSubGroupCode();
			
			if(("E365".equalsIgnoreCase(userDetails.getUserId()) || "E1226".equalsIgnoreCase(userDetails.getUserId()) || "E1255".equalsIgnoreCase(userDetails.getUserId())) && (mailAcctCode==null || mailAcctCode=="") ) {
			lGeneralLedgerList = jdbcTemplate.query(GeneralLedgerQueryUtil.excelByAcctHead_Myra_rp,
					new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mailAcctCode,subAcctCode },
					new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
			}
			else {
				lGeneralLedgerList = jdbcTemplate.query(GeneralLedgerQueryUtil.excelByAcctHead_rp,
						new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mailAcctCode,subAcctCode },
						new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lGeneralLedgerList;
	}
	
	@Override
	public List<GeneralLedgerBean> getSubLedgerReport1(GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
		String subGroupCode = null,mailAcctCode = null,subAcctCode = null;
		try {
//normal
			String sDynamicQuery = null;
			//String sDynamicQuery = GeneralLedgerQueryUtil.GET_SUB_LEDGER_REPORT;
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode=companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}
			}
			if(objGeneralLedgerBean.getMainAccountCode() != null && objGeneralLedgerBean.getMainAccountCode() != "")
				mailAcctCode = objGeneralLedgerBean.getMainAccountCode();
			
		   if(objGeneralLedgerBean.getAllotedStaus()!= null && objGeneralLedgerBean.getAllotedStaus().equals("1")){
					lGeneralLedgerList = jdbcTemplate.query(GeneralLedgerQueryUtil.subLedger_Allocated,
  
							
							
							  
							
							
							
							
							
							
							new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mailAcctCode,objGeneralLedgerBean.getSubAccountCode(),objGeneralLedgerBean.getToDate() },
							new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
				
		   }else if(objGeneralLedgerBean.getAllotedStaus()!= null && objGeneralLedgerBean.getAllotedStaus().equals("2")){
					lGeneralLedgerList = jdbcTemplate.query(GeneralLedgerQueryUtil.subLedger_UnAllocated,
							new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mailAcctCode,objGeneralLedgerBean.getSubAccountCode(),objGeneralLedgerBean.getToDate() },
							new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
				}
		   else{
			   lGeneralLedgerList = jdbcTemplate.query(GeneralLedgerQueryUtil.excelByAcctHead_sub,
						new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mailAcctCode,objGeneralLedgerBean.getSubAccountCode() },
						new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
				 String status =objGeneralLedgerBean.getAllotedStaus();
		   }
		}
//			if(objGeneralLedgerBean.getMainAccountCode() != null && objGeneralLedgerBean.getMainAccountCode() != "")
//				mailAcctCode = objGeneralLedgerBean.getMainAccountCode();
//			lGeneralLedgerList = jdbcTemplate.query(GeneralLedgerQueryUtil.excelByAcctHead_sub,
//						new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mailAcctCode,objGeneralLedgerBean.getSubAccountCode() },
//						new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
//
//		} 
	catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lGeneralLedgerList;
	}
	
	
	//new
	@Override
	public List<GeneralLedgerBean> getSubLedgerReport_only(GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
		String subGroupCode = null,mailAcctCode = null,subAcctCode = null;
		try {
			String sDynamicQuery = null;
			String compCode="";
			String pol = "";
			if (objGeneralLedgerBean.getLpayer().size() > 0) {
				String polcommaValues = StringUtils.collectionToCommaDelimitedString(objGeneralLedgerBean.getLpayer());
				
				String[] polseqComma = polcommaValues.split(",");
				for (int i = 0; i < polseqComma.length; i++) {
					pol += "'" + polseqComma[i] + "',";
				}
				StringBuilder str = new StringBuilder(pol);
				pol = str.replace(pol.lastIndexOf(","), pol.lastIndexOf(",") + 1, "").toString();
				
			}			
			
			String subAccount[] = objGeneralLedgerBean.getSubAccountCode().split(",");
			/*String subAcct="";
			for(int i=0;i<subAccount.length;i++){
				if(subAcct==""){
					subAcct=subAccount[i];
				}					
				else{
					subAcct+=","+subAccount[i];
				}
			}*/
			if(objGeneralLedgerBean.getMainAccountCode() != null && objGeneralLedgerBean.getMainAccountCode() != "")
				mailAcctCode = objGeneralLedgerBean.getMainAccountCode();
			
		   if(objGeneralLedgerBean.getAllotedStaus()!= null && objGeneralLedgerBean.getAllotedStaus().equals("1")){
					lGeneralLedgerList = jdbcTemplate.query(GeneralLedgerQueryUtil.subLedger_Allocated,
							new Object[] { objGeneralLedgerBean.getCompanyCode(),objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mailAcctCode,objGeneralLedgerBean.getSubAccountCode(),objGeneralLedgerBean.getToDate() },
							new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
				
		   }else if(objGeneralLedgerBean.getAllotedStaus()!= null && objGeneralLedgerBean.getAllotedStaus().equals("2")){
					lGeneralLedgerList = jdbcTemplate.query(GeneralLedgerQueryUtil.subLedger_UnAllocated,
							new Object[] { objGeneralLedgerBean.getCompanyCode(),objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mailAcctCode,objGeneralLedgerBean.getSubAccountCode(),objGeneralLedgerBean.getToDate() },
							new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
				}
		   
		   else{
			   lGeneralLedgerList = jdbcTemplate.query(GeneralLedgerQueryUtil.excelByAcctHead_sub,
						new Object[] { objGeneralLedgerBean.getCompanyCode(),objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mailAcctCode,objGeneralLedgerBean.getSubAccountCode() },
						new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
				 String status =objGeneralLedgerBean.getAllotedStaus();
		   }
			try {
				GeneralLedgerBean beanLog = new GeneralLedgerBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0366","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		catch (DataAccessException e) {
			e.printStackTrace();
		}
	
		return lGeneralLedgerList;
	}
//account head
	@Override
	public List<GeneralLedgerBean> getConsolidatedGeneralLedgerList(GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
		String subGroupCode = null,mailAcctCode = null,subAcctCode = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCodes="";
			String query ="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCodes==""){
					compCodes=companyCodes[i];
				}					
				else{
					compCodes+=","+companyCodes[i];
				}
			}
			
			String groupCode="";
			if(objGeneralLedgerBean.getGroupCode() !=""){
				String groupCodes[] = objGeneralLedgerBean.getGroupCode().split(",");
				for(int i=0;i<groupCodes.length;i++){
					if(groupCodes.length >0){
						if(groupCode==""){
							if(groupCodes.length == 1)
								groupCode=" AND ( GL.SUB_GROUP_CODE LIKE '"+groupCodes[i]+"%' )";
							else
								groupCode=" AND ( GL.SUB_GROUP_CODE LIKE '"+groupCodes[i]+"%'";
						}					
						else{
							if(groupCodes.length -1 == i)
								groupCode+=" OR GL.SUB_GROUP_CODE LIKE '"+groupCodes[i]+"%' )";
							else
								groupCode+=" OR GL.SUB_GROUP_CODE LIKE '"+groupCodes[i]+"%'";
						}
					}
				}
			}
		//account head	
			String sDynamicQuery = null;
			//String sDynamicQuery = GeneralLedgerQueryUtil.GET_CONSOLIDATED_LEDGER_LIST;

			if (groupCode != "") {
				sDynamicQuery += groupCode;
			}
			
			if (objGeneralLedgerBean.getSubGroupCode() != "") {
				sDynamicQuery += " AND trim(GL.SUB_GROUP_CODE) = '" + objGeneralLedgerBean.getSubGroupCode() + "'";
			}
			if (objGeneralLedgerBean.getMainAccountCode() != "") {
				sDynamicQuery += " AND trim(GL.ACCOUNT_HEAD) = '" + objGeneralLedgerBean.getMainAccountCode() + "'";
			}

			if (objGeneralLedgerBean.getSubAccountCode() != "") {
				sDynamicQuery += " AND trim(GL.SUB_ACCOUNT_CODE) = '" + objGeneralLedgerBean.getSubAccountCode() + "'";
			}
			//AND GL.COMPANY_CODE=?
			sDynamicQuery += " AND trim(GL.COMPANY_CODE) in ("+compCodes+")";
			sDynamicQuery += " ORDER BY GL.ACCOUNT_HEAD,GL.ledger_dt,GL.Particulars ";
			System.out.println(sDynamicQuery);
			String groupCodes = objGeneralLedgerBean.getGroupCode();
			
			if(("E365".equalsIgnoreCase(userDetails.getUserId()) || "E1226".equalsIgnoreCase(userDetails.getUserId()) || "E1255".equalsIgnoreCase(userDetails.getUserId())) && (mailAcctCode==null || mailAcctCode=="") ) {
				query=GeneralLedgerQueryUtil.excelByAcctHead_Myra;
			}
			else {
				query=GeneralLedgerQueryUtil.excelByAcctHead;
			}
			
			/*query = "with t as ("
    +" select  * from vw_gl_report('C0021,C0011','01/01/2016','31/12/2016',null,null,null) "
    +" where not null_or_empty(accountheadcode)"
		+" )"
		+" select * from t where SUBSTRING (accountheadcode ,0 , 3)::int in (50,60,70,80,90)"	;
			*/
			if(groupCodes!= null && groupCodes != "" && objGeneralLedgerBean.getVoyageCode() == "" && objGeneralLedgerBean.getVesselCode() == "" && objGeneralLedgerBean.getSectorCode() == ""){
				//query=query+" where SUBSTRING (accountheadcode ,0 , 2 )::int in ("+groupCodes+")";
				query=query+" where SUBSTRING (accountheadcode ,0 , 3 ) in (select trim(c)  from regexp_split_to_table('"+groupCodes+"',',') c)  ";
			}
			
			if(groupCodes!= null && groupCodes != "" && objGeneralLedgerBean.getVoyageCode() != ""){
				//query=query+" where SUBSTRING (accountheadcode ,0 , 2)::int in ("+groupCodes+") and trim(voyageCode) = '" + objGeneralLedgerBean.getVoyageCode() + "'";
				query=query+" where SUBSTRING (accountheadcode ,0 , 3 ) in (select trim(c)  from regexp_split_to_table('"+groupCodes+"',',') c)  and trim(voyageCode) = '" + objGeneralLedgerBean.getVoyageCode() + "'";

			}
			if(groupCodes!= null && groupCodes != "" && objGeneralLedgerBean.getVesselCode() != ""){
				//query=query+" where SUBSTRING (accountheadcode ,0 , 2 )::int in ("+groupCodes+") and trim(vesselCode) = '" + objGeneralLedgerBean.getVesselCode() + "'";
				query=query+" where SUBSTRING (accountheadcode ,0 , 3 ) in (select trim(c)  from regexp_split_to_table('"+groupCodes+"',',') c)  and trim(vesselCode) = '" + objGeneralLedgerBean.getVesselCode() + "'";

			}
			if(groupCodes!= null && groupCodes != "" && objGeneralLedgerBean.getSectorCode() != ""){
				//query=query+" where SUBSTRING (accountheadcode ,0 , 2 )::int in ("+groupCodes+") and trim(sectorCode) = '" + objGeneralLedgerBean.getSectorCode() + "'";
				query=query+" where SUBSTRING (accountheadcode ,0 , 3 ) in (select trim(c)  from regexp_split_to_table('"+groupCodes+"',',') c)  and trim(sectorCode) = '" + objGeneralLedgerBean.getSectorCode() + "'";

			}
			 if( groupCodes == "" && objGeneralLedgerBean.getVoyageCode()!= null && objGeneralLedgerBean.getVoyageCode() != ""){
					query=query+" where trim(voyageCode) = '" + objGeneralLedgerBean.getVoyageCode() + "'";
				}
				 if(groupCodes == "" && objGeneralLedgerBean.getVesselCode()!= null && objGeneralLedgerBean.getVesselCode() != ""){
					query=query+" where  trim(vesselCode) = '" + objGeneralLedgerBean.getVesselCode() + "'";
				}
				 if(groupCodes == "" && objGeneralLedgerBean.getSectorCode()!= null && objGeneralLedgerBean.getSectorCode() != ""){
					query=query+" where trim(sectorCode) = '" + objGeneralLedgerBean.getSectorCode() + "'";
				}
//				else{
//					query=query+" where "+sDynamicQuery;
//
//				}
			//System.out.println(query);
			if(objGeneralLedgerBean.getSubGroupCode() != null && objGeneralLedgerBean.getSubGroupCode() != "")
				subGroupCode = objGeneralLedgerBean.getSubGroupCode();
			if(objGeneralLedgerBean.getMainAccountCode() != null && objGeneralLedgerBean.getMainAccountCode() != "")
				mailAcctCode = objGeneralLedgerBean.getMainAccountCode();
			if(objGeneralLedgerBean.getSubAccountCode() != null && objGeneralLedgerBean.getSubAccountCode() != "")
				subAcctCode = objGeneralLedgerBean.getSubAccountCode();
			lGeneralLedgerList = jdbcTemplate.query(query,
					new Object[] { compCodes,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mailAcctCode,subAcctCode },
					new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
			
			
		} catch (Exception e) {
e.printStackTrace();
		}
		return lGeneralLedgerList;
	}
	
	
//normal
	@Override
	public List<GeneralLedgerBean> getGeneralLedgerListOP(GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
		String subGroupCode = null,mailAcctCode = null,subAcctCode = null;
		try {
			
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="'";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode=="'"){
					compCode += companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}
			}
			compCode +="'";
			
			String compCodes="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCodes==""){
					compCodes=companyCodes[i];
				}					
				else{
					compCodes+=","+companyCodes[i];
				}
			}
			
			List<GeneralLedgerBean> lGeneralLedgerAHList = new ArrayList<>();
			//nor,al
			String sDynamicQueryOp=GeneralLedgerQueryUtil.GET_GENERAL_LEDGER_OP;
			
			
			
			/*if(objGeneralLedgerBean.getActivityCode()!=null&&"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVesselCode()))
					&& "".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVoyageCode()))
					&& "".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getSectorCode()))){
				String voyage=jdbcTemplate.queryForObject(GeneralLedgerQueryUtil.getvoyagelist, new Object[]{objGeneralLedgerBean.getActivityCode()},String.class);
				
				String voyagecodes[] = voyage.split(",");
				String voyCode="'";
				for(int i=0;i<voyagecodes.length;i++){
					if(voyCode=="'"){
						voyCode += voyagecodes[i];
					}					
					else{
						voyCode+=","+voyagecodes[i];
					}
				}
				voyCode +="'";
				
				String voyCodes="";
				for(int i=0;i<voyagecodes.length;i++){
					if(voyCodes==""){
						voyCodes=voyagecodes[i];
					}					
					else{
						voyCodes+=","+voyagecodes[i];
					}
				}
				
				sDynamicQueryOp += " from fn_general_ledger_vsl_voy_ser(" + compCode + ", TO_DATE('" + objGeneralLedgerBean.getFromDate() + "','DD/MM/YYYY'), TO_DATE('"
						+ objGeneralLedgerBean.getToDate() + "','DD/MM/YYYY'),'" + objGeneralLedgerBean.getSubGroupCode() + "','" + objGeneralLedgerBean.getMainAccountCode()
						+ "'," + voyCode + ") where acct_head_code is not null ";
				
			}*/
			
			String vslservoy="";
			if ("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVesselCode()))
					&& "".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVoyageCode()))
					&& "".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getSectorCode()))) {
				
				 sDynamicQueryOp += " from fn_general_ledger("+compCode+", TO_DATE('"+objGeneralLedgerBean.getFromDate()+"','DD/MM/YYYY'), TO_DATE('"+objGeneralLedgerBean.getToDate()+"','DD/MM/YYYY')) where acct_head_code is not null ";
				 if (objGeneralLedgerBean.getSubGroupCode() != "") {
						sDynamicQueryOp += " and substr(acct_head_code,1,4) = '" + objGeneralLedgerBean.getSubGroupCode() + "'";
					}
					if (objGeneralLedgerBean.getMainAccountCode() != "") {
						sDynamicQueryOp += " and trim(acct_head_code) = '" + objGeneralLedgerBean.getMainAccountCode() + "'";
					}
					
					
			}
			else {
				
				vslservoy = (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVesselCode()))) ? objGeneralLedgerBean.getVesselCode() : 
					(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVoyageCode()))) ? objGeneralLedgerBean.getVoyageCode() :
						(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getSectorCode()))) ? objGeneralLedgerBean.getSectorCode() : "" ;
						
						
			 objGeneralLedgerBean.setSubAccountCode(vslservoy);	
						
				sDynamicQueryOp += " from fn_general_ledger_vsl_voy_ser(" + compCode + ", TO_DATE('" + objGeneralLedgerBean.getFromDate() + "','DD/MM/YYYY'), TO_DATE('"
						+ objGeneralLedgerBean.getToDate() + "','DD/MM/YYYY'),'" + objGeneralLedgerBean.getSubGroupCode() + "','" + objGeneralLedgerBean.getMainAccountCode()
						+ "','" + objGeneralLedgerBean.getSubAccountCode() + "') where acct_head_code is not null ";
			
			}
			
			
			lGeneralLedgerAHList = jdbcTemplate.query(sDynamicQueryOp +"",
					new BeanPropertyRowMapper<>(GeneralLedgerBean.class));

			for (GeneralLedgerBean objGeneralLedgerTransBean : lGeneralLedgerAHList) {
				List<GeneralLedgerBean> lGeneralLedgerTransList = new ArrayList<>();
				objGeneralLedgerTransBean.setFromDate(objGeneralLedgerBean.getFromDate());
				objGeneralLedgerTransBean.setToDate(objGeneralLedgerBean.getToDate());
				objGeneralLedgerTransBean.setCompanyCode(objGeneralLedgerBean.getCompanyCode());
 

				if(objGeneralLedgerTransBean.getAccountHeadCode() != null && objGeneralLedgerTransBean.getAccountHeadCode() != "")
					mailAcctCode = objGeneralLedgerTransBean.getAccountHeadCode();
				if(objGeneralLedgerBean.getSubAccountCode() != null && objGeneralLedgerBean.getSubAccountCode() != "")
					subAcctCode = objGeneralLedgerBean.getSubAccountCode();
				lGeneralLedgerTransList = jdbcTemplate.query(GeneralLedgerQueryUtil.excelByAcctHead +" order by ledgerdate ,ledger_no",
						new Object[] { compCodes,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mailAcctCode,subAcctCode },
						new BeanPropertyRowMapper<>(GeneralLedgerBean.class));

				
				objGeneralLedgerTransBean.setlTransactionList(lGeneralLedgerTransList);
				lGeneralLedgerList.add(objGeneralLedgerTransBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lGeneralLedgerList;
	}
	
	@Override
	public List<GeneralLedgerBean> getGeneralLedgerListOPCurrBased(GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
		String subGroupCode = null,mailAcctCode = null,subAcctCode = null;
		try {
			
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="'";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode=="'"){
					compCode += companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}
			}
			compCode +="'";
			
			String compCodes="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCodes==""){
					compCodes=companyCodes[i];
				}					
				else{
					compCodes+=","+companyCodes[i];
				}
			}
			
			List<GeneralLedgerBean> lGeneralLedgerAHList = new ArrayList<>();
			//nor,al
			String sDynamicQueryOp=GeneralLedgerQueryUtil.GET_GENERAL_LEDGER_OP_CURRBASED;
			
			
			
			/*if(objGeneralLedgerBean.getActivityCode()!=null&&"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVesselCode()))
					&& "".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVoyageCode()))
					&& "".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getSectorCode()))){
				String voyage=jdbcTemplate.queryForObject(GeneralLedgerQueryUtil.getvoyagelist, new Object[]{objGeneralLedgerBean.getActivityCode()},String.class);
				
				String voyagecodes[] = voyage.split(",");
				String voyCode="'";
				for(int i=0;i<voyagecodes.length;i++){
					if(voyCode=="'"){
						voyCode += voyagecodes[i];
					}					
					else{
						voyCode+=","+voyagecodes[i];
					}
				}
				voyCode +="'";
				
				String voyCodes="";
				for(int i=0;i<voyagecodes.length;i++){
					if(voyCodes==""){
						voyCodes=voyagecodes[i];
					}					
					else{
						voyCodes+=","+voyagecodes[i];
					}
				}
				
				sDynamicQueryOp += " from fn_general_ledger_vsl_voy_ser(" + compCode + ", TO_DATE('" + objGeneralLedgerBean.getFromDate() + "','DD/MM/YYYY'), TO_DATE('"
						+ objGeneralLedgerBean.getToDate() + "','DD/MM/YYYY'),'" + objGeneralLedgerBean.getSubGroupCode() + "','" + objGeneralLedgerBean.getMainAccountCode()
						+ "'," + voyCode + ") where acct_head_code is not null ";
				
			}*/
			
			String vslservoy="";
			if ("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVesselCode()))
					&& "".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVoyageCode()))
					&& "".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getSectorCode()))) {
				
				 sDynamicQueryOp += " from fn_general_ledger("+compCode+", TO_DATE('"+objGeneralLedgerBean.getFromDate()+"','DD/MM/YYYY'), TO_DATE('"+objGeneralLedgerBean.getToDate()+"','DD/MM/YYYY')) where acct_head_code is not null ";
				 if (objGeneralLedgerBean.getSubGroupCode() != "") {
						sDynamicQueryOp += " and substr(acct_head_code,1,4) = '" + objGeneralLedgerBean.getSubGroupCode() + "'";
					}
					if (objGeneralLedgerBean.getMainAccountCode() != "") {
						sDynamicQueryOp += " and trim(acct_head_code) = '" + objGeneralLedgerBean.getMainAccountCode() + "'";
					}
					
					
			}
			else {
				
				vslservoy = (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVesselCode()))) ? objGeneralLedgerBean.getVesselCode() : 
					(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVoyageCode()))) ? objGeneralLedgerBean.getVoyageCode() :
						(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getSectorCode()))) ? objGeneralLedgerBean.getSectorCode() : "" ;
						
						
			 objGeneralLedgerBean.setSubAccountCode(vslservoy);	
						
				sDynamicQueryOp += " from fn_general_ledger_vsl_voy_ser(" + compCode + ", TO_DATE('" + objGeneralLedgerBean.getFromDate() + "','DD/MM/YYYY'), TO_DATE('"
						+ objGeneralLedgerBean.getToDate() + "','DD/MM/YYYY'),'" + objGeneralLedgerBean.getSubGroupCode() + "','" + objGeneralLedgerBean.getMainAccountCode()
						+ "','" + objGeneralLedgerBean.getSubAccountCode() + "') where acct_head_code is not null ";
			
			}
			
			
			lGeneralLedgerAHList = jdbcTemplate.query(sDynamicQueryOp +"",
					new BeanPropertyRowMapper<>(GeneralLedgerBean.class));

			for (GeneralLedgerBean objGeneralLedgerTransBean : lGeneralLedgerAHList) {
				List<GeneralLedgerBean> lGeneralLedgerTransList = new ArrayList<>();
				objGeneralLedgerTransBean.setFromDate(objGeneralLedgerBean.getFromDate());
				objGeneralLedgerTransBean.setToDate(objGeneralLedgerBean.getToDate());
				objGeneralLedgerTransBean.setCompanyCode(objGeneralLedgerBean.getCompanyCode());
 

				if(objGeneralLedgerTransBean.getAccountHeadCode() != null && objGeneralLedgerTransBean.getAccountHeadCode() != "")
					mailAcctCode = objGeneralLedgerTransBean.getAccountHeadCode();
				if(objGeneralLedgerBean.getSubAccountCode() != null && objGeneralLedgerBean.getSubAccountCode() != "")
					subAcctCode = objGeneralLedgerBean.getSubAccountCode();
				lGeneralLedgerTransList = jdbcTemplate.query(GeneralLedgerQueryUtil.excelByAcctHead +" order by ledgerdate ,ledger_no",
						new Object[] { compCodes,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mailAcctCode,subAcctCode },
						new BeanPropertyRowMapper<>(GeneralLedgerBean.class));

				
				objGeneralLedgerTransBean.setlTransactionList(lGeneralLedgerTransList);
				lGeneralLedgerList.add(objGeneralLedgerTransBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lGeneralLedgerList;
	}
	
	@Override
	public List<GeneralLedgerBean> getGeneralLedgerListOPRP(GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
		String subGroupCode = null,mailAcctCode = null,subAcctCode = null;
		try {
			
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="'";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode=="'"){
					compCode += companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}
			}
			compCode +="'";
			
			String compCodes="";
			for(int i=0;i<companyCodes.length;i++){
				if(compCodes==""){
					compCodes=companyCodes[i];
				}					
				else{
					compCodes+=","+companyCodes[i];
				}
			}
			
			List<GeneralLedgerBean> lGeneralLedgerAHList = new ArrayList<>();
			//nor,al
			String sDynamicQueryOp=GeneralLedgerQueryUtil.GET_GENERAL_LEDGER_OP;
			
			
			
			/*if(objGeneralLedgerBean.getActivityCode()!=null&&"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVesselCode()))
					&& "".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVoyageCode()))
					&& "".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getSectorCode()))){
				String voyage=jdbcTemplate.queryForObject(GeneralLedgerQueryUtil.getvoyagelist, new Object[]{objGeneralLedgerBean.getActivityCode()},String.class);
				
				String voyagecodes[] = voyage.split(",");
				String voyCode="'";
				for(int i=0;i<voyagecodes.length;i++){
					if(voyCode=="'"){
						voyCode += voyagecodes[i];
					}					
					else{
						voyCode+=","+voyagecodes[i];
					}
				}
				voyCode +="'";
				
				String voyCodes="";
				for(int i=0;i<voyagecodes.length;i++){
					if(voyCodes==""){
						voyCodes=voyagecodes[i];
					}					
					else{
						voyCodes+=","+voyagecodes[i];
					}
				}
				
				sDynamicQueryOp += " from fn_general_ledger_vsl_voy_ser(" + compCode + ", TO_DATE('" + objGeneralLedgerBean.getFromDate() + "','DD/MM/YYYY'), TO_DATE('"
						+ objGeneralLedgerBean.getToDate() + "','DD/MM/YYYY'),'" + objGeneralLedgerBean.getSubGroupCode() + "','" + objGeneralLedgerBean.getMainAccountCode()
						+ "'," + voyCode + ") where acct_head_code is not null ";
				
			}*/
			
			String vslservoy="";
			if ("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVesselCode()))
					&& "".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVoyageCode()))
					&& "".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getSectorCode()))) {
				
				 sDynamicQueryOp += " from fn_general_ledger_rp("+compCode+", TO_DATE('"+objGeneralLedgerBean.getFromDate()+"','DD/MM/YYYY'), TO_DATE('"+objGeneralLedgerBean.getToDate()+"','DD/MM/YYYY')) where acct_head_code is not null ";
				 if (objGeneralLedgerBean.getSubGroupCode() != "") {
						sDynamicQueryOp += " and substr(acct_head_code,1,4) = '" + objGeneralLedgerBean.getSubGroupCode() + "'";
					}
					if (objGeneralLedgerBean.getMainAccountCode() != "") {
						sDynamicQueryOp += " and trim(acct_head_code) = '" + objGeneralLedgerBean.getMainAccountCode() + "'";
					}
					
					
			}
			else {
				
				vslservoy = (!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVesselCode()))) ? objGeneralLedgerBean.getVesselCode() : 
					(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getVoyageCode()))) ? objGeneralLedgerBean.getVoyageCode() :
						(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objGeneralLedgerBean.getSectorCode()))) ? objGeneralLedgerBean.getSectorCode() : "" ;
						
						
			 objGeneralLedgerBean.setSubAccountCode(vslservoy);	
						
				sDynamicQueryOp += " from fn_general_ledger_vsl_voy_ser_rp(" + compCode + ", TO_DATE('" + objGeneralLedgerBean.getFromDate() + "','DD/MM/YYYY'), TO_DATE('"
						+ objGeneralLedgerBean.getToDate() + "','DD/MM/YYYY'),'" + objGeneralLedgerBean.getSubGroupCode() + "','" + objGeneralLedgerBean.getMainAccountCode()
						+ "','" + objGeneralLedgerBean.getSubAccountCode() + "') where acct_head_code is not null ";
			
			}
			
			
			lGeneralLedgerAHList = jdbcTemplate.query(sDynamicQueryOp +"",
					new BeanPropertyRowMapper<>(GeneralLedgerBean.class));

			for (GeneralLedgerBean objGeneralLedgerTransBean : lGeneralLedgerAHList) {
				List<GeneralLedgerBean> lGeneralLedgerTransList = new ArrayList<>();
				objGeneralLedgerTransBean.setFromDate(objGeneralLedgerBean.getFromDate());
				objGeneralLedgerTransBean.setToDate(objGeneralLedgerBean.getToDate());
				objGeneralLedgerTransBean.setCompanyCode(objGeneralLedgerBean.getCompanyCode());
 

				if(objGeneralLedgerTransBean.getAccountHeadCode() != null && objGeneralLedgerTransBean.getAccountHeadCode() != "")
					mailAcctCode = objGeneralLedgerTransBean.getAccountHeadCode();
				if(objGeneralLedgerBean.getSubAccountCode() != null && objGeneralLedgerBean.getSubAccountCode() != "")
					subAcctCode = objGeneralLedgerBean.getSubAccountCode();
				lGeneralLedgerTransList = jdbcTemplate.query(GeneralLedgerQueryUtil.excelByAcctHead_rp +" order by ledgerdate ,ledger_no",
						new Object[] { compCodes,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mailAcctCode,subAcctCode },
						new BeanPropertyRowMapper<>(GeneralLedgerBean.class));

				
				objGeneralLedgerTransBean.setlTransactionList(lGeneralLedgerTransList);
				lGeneralLedgerList.add(objGeneralLedgerTransBean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return lGeneralLedgerList;
	}

	@Override
	public GeneralLedgerBean getOpeningBalanceValue(GeneralLedgerBean objGeneralLedgerBean) {
		
		GeneralLedgerBean objGeneralLedgerBeanOP = new GeneralLedgerBean();
		
		try {
			
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="'";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode=="'"){
					compCode += companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}
			}
			compCode +="'";
			String sDynamicQuery =GeneralLedgerQueryUtil.GET_OPENING_BALANCE;
			
			if(objGeneralLedgerBean.getMainAccountCode() !=null && objGeneralLedgerBean.getMainAccountCode() !=""){
				sDynamicQuery += " from fn_sub_ledger_with_ah("+compCode+", TO_DATE('"+objGeneralLedgerBean.getFromDate()+"','DD-MM-YYYY'), TO_DATE('"+objGeneralLedgerBean.getToDate()+"','DD-MM-YYYY'),'"+objGeneralLedgerBean.getSubAccountCode()+"','"+objGeneralLedgerBean.getMainAccountCode()+"') ";
			}else{
				sDynamicQuery += " from fn_sub_ledger("+compCode+", TO_DATE('"+objGeneralLedgerBean.getFromDate()+"','DD-MM-YYYY'), TO_DATE('"+objGeneralLedgerBean.getToDate()+"','DD-MM-YYYY'),'"+objGeneralLedgerBean.getSubAccountCode()+"',null) ";
			}
			
				
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(sDynamicQuery);
			
		for (Map row : rows) {
			
			objGeneralLedgerBeanOP.setOpeningBalance(((BigDecimal) row.get("openingBalance")).doubleValue());
			objGeneralLedgerBeanOP.setClosingBalance(((BigDecimal) row.get("closingBalance")).doubleValue());
			
			objGeneralLedgerBeanOP.setSubAccountCode(((String) row.get("subCode")));
			objGeneralLedgerBeanOP.setSubAccountName(((String) row.get("subName")));
			
		}
		}catch(Exception e){
			e.printStackTrace();
		}
		return objGeneralLedgerBeanOP;
	}



	@Override
	public GeneralLedgerBean getOpeningBalance(GeneralLedgerBean objGeneralLedgerBean) {
		
		GeneralLedgerBean objGeneralLedgerBeanOP = new GeneralLedgerBean();
		
		try {
			
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="'";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode=="'"){
					compCode += companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}
			}
			compCode +="'";
			String sDynamicQuery =GeneralLedgerQueryUtil.GET_OPENING_BALANCE;
			
			if(objGeneralLedgerBean.getMainAccountCode() !=null && objGeneralLedgerBean.getMainAccountCode() !=""){
				sDynamicQuery += " from fn_sub_ledger_with_ah("+compCode+", TO_DATE('"+objGeneralLedgerBean.getFromDate()+"','DD-MM-YYYY'), TO_DATE('"+objGeneralLedgerBean.getToDate()+"','DD-MM-YYYY'),'"+objGeneralLedgerBean.getSubAccountCode()+"','"+objGeneralLedgerBean.getMainAccountCode()+"') ";
			}else{
				sDynamicQuery += " from fn_sub_ledger_test_new("+compCode+", TO_DATE('"+objGeneralLedgerBean.getFromDate()+"','DD-MM-YYYY'), TO_DATE('"+objGeneralLedgerBean.getToDate()+"','DD-MM-YYYY'),'"+objGeneralLedgerBean.getSubAccountCode()+"','"+objGeneralLedgerBean.getSubGroupCode()+"',null) ";
			}
			
				
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(sDynamicQuery);
			
			for (Map row : rows) {
				
				objGeneralLedgerBeanOP.setOpeningBalance(((BigDecimal) row.get("openingBalance")).doubleValue());
				objGeneralLedgerBeanOP.setTotalBCDebit(((BigDecimal) row.get("totalBCDebit")).doubleValue());
				objGeneralLedgerBeanOP.setTotalBCCredit(((BigDecimal) row.get("totalBCCredit")).doubleValue());
				objGeneralLedgerBeanOP.setClosingBalance(((BigDecimal) row.get("closingBalance")).doubleValue());
				
				objGeneralLedgerBeanOP.setOpeningBalanceTC(((BigDecimal) row.get("openingBalanceTC")).doubleValue());
				objGeneralLedgerBeanOP.setTcDebit(((BigDecimal) row.get("tcDebit")).doubleValue());
				objGeneralLedgerBeanOP.setTcCredit(((BigDecimal) row.get("tcCredit")).doubleValue());
				objGeneralLedgerBeanOP.setClosingBalanceTC(((BigDecimal) row.get("closingBalanceTC")).doubleValue());
				
				objGeneralLedgerBeanOP.setAedopeningbalance(((BigDecimal) row.get("localopeningbalance")).doubleValue());
				objGeneralLedgerBeanOP.setLocalDebit(((BigDecimal) row.get("localtotaldebit")).doubleValue());
				objGeneralLedgerBeanOP.setLocalCredit(((BigDecimal) row.get("localtotalcredit")).doubleValue());
				objGeneralLedgerBeanOP.setAedclosingbalance(((BigDecimal) row.get("localclosingbalance")).doubleValue());
				
				// USD Opening/Closing Balance Splits
				objGeneralLedgerBeanOP.setUsdOpeningBalDebit(((BigDecimal) row.get("usdOpeningBalDebit")).doubleValue());
				objGeneralLedgerBeanOP.setUsdOpeningBalCredit(((BigDecimal) row.get("usdOpeningBalCredit")).doubleValue());
				objGeneralLedgerBeanOP.setUsdClosingBalDebit(((BigDecimal) row.get("usdClosingBalDebit")).doubleValue());
				objGeneralLedgerBeanOP.setUsdClosingBalCredit(((BigDecimal) row.get("usdClosingBalCredit")).doubleValue());
				
				// TC Opening/Closing Balance Splits
				objGeneralLedgerBeanOP.setTcOpeningBalDebit(((BigDecimal) row.get("tcOpeningBalDebit")).doubleValue());
				objGeneralLedgerBeanOP.setTcOpeningBalCredit(((BigDecimal) row.get("tcOpeningBalCredit")).doubleValue());
				objGeneralLedgerBeanOP.setTcClosingBalDebit(((BigDecimal) row.get("tcClosingBalDebit")).doubleValue());
				objGeneralLedgerBeanOP.setTcClosingBalCredit(((BigDecimal) row.get("tcClosingBalCredit")).doubleValue());
				
				// AED Opening/Closing Balance Splits
				objGeneralLedgerBeanOP.setAedOpeningBalDebit(((BigDecimal) row.get("aedOpeningBalDebit")).doubleValue());
				objGeneralLedgerBeanOP.setAedOpeningBalCredit(((BigDecimal) row.get("aedOpeningBalCredit")).doubleValue());
				objGeneralLedgerBeanOP.setAedClosingBalDebit(((BigDecimal) row.get("aedClosingBalDebit")).doubleValue());
				objGeneralLedgerBeanOP.setAedClosingBalCredit(((BigDecimal) row.get("aedClosingBalCredit")).doubleValue());
				
				objGeneralLedgerBeanOP.setSubAccountCode(((String) row.get("subCode")));
				objGeneralLedgerBeanOP.setSubAccountName(((String) row.get("subName")));
				
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return objGeneralLedgerBeanOP;
	}
	
	@Override
	public GeneralLedgerBean getOpeningBalanceRP(GeneralLedgerBean objGeneralLedgerBean) {
		
		GeneralLedgerBean objGeneralLedgerBeanOP = new GeneralLedgerBean();
		
		try {
			
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="'";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode=="'"){
					compCode += companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}
			}
			compCode +="'";
			String sDynamicQuery =GeneralLedgerQueryUtil.GET_OPENING_BALANCE;
			
			if(objGeneralLedgerBean.getMainAccountCode() !=null && objGeneralLedgerBean.getMainAccountCode() !=""){
				sDynamicQuery += " from fn_sub_ledger_with_ah_rp("+compCode+", TO_DATE('"+objGeneralLedgerBean.getFromDate()+"','DD-MM-YYYY'), TO_DATE('"+objGeneralLedgerBean.getToDate()+"','DD-MM-YYYY'),'"+objGeneralLedgerBean.getSubAccountCode()+"','"+objGeneralLedgerBean.getMainAccountCode()+"') ";
			}else{
				sDynamicQuery += " from fn_sub_ledger_test_new_rp("+compCode+", TO_DATE('"+objGeneralLedgerBean.getFromDate()+"','DD-MM-YYYY'), TO_DATE('"+objGeneralLedgerBean.getToDate()+"','DD-MM-YYYY'),'"+objGeneralLedgerBean.getSubAccountCode()+"','"+objGeneralLedgerBean.getSubGroupCode()+"',null) ";
			}
			
				
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(sDynamicQuery);
			
		for (Map row : rows) {
			
			objGeneralLedgerBeanOP.setOpeningBalance(((BigDecimal) row.get("openingBalance")).doubleValue());
			objGeneralLedgerBeanOP.setClosingBalance(((BigDecimal) row.get("closingBalance")).doubleValue());
			
			objGeneralLedgerBeanOP.setOpeningBalanceTC(((BigDecimal) row.get("openingBalanceTC")).doubleValue());
			objGeneralLedgerBeanOP.setClosingBalanceTC(((BigDecimal) row.get("closingBalanceTC")).doubleValue());
			
			objGeneralLedgerBeanOP.setSubAccountCode(((String) row.get("subCode")));
			objGeneralLedgerBeanOP.setSubAccountName(((String) row.get("subName")));
			
		}
		}catch(Exception e){
			e.printStackTrace();
		}
		return objGeneralLedgerBeanOP;
	}
	
	
	@Override
	public List<GeneralLedgerBean> getOpeningBalanceSub(GeneralLedgerBean objGeneralLedgerBean) {
		String mailAcctCode = null;
		
		List<GeneralLedgerBean> GeneralLedgerBean = new ArrayList<>();
		try {
			
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="'";
			for(int i=0;i<companyCodes.length;i++){
				compCode = companyCodes[i];
				/*if(compCode=="'"){
					compCode += companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}*/
			}
			
			/*String subAcctList[] = objGeneralLedgerBean.getSubAccountCode().split(",");
			String subAcct="";
			for(int i=0;i<subAcctList.length;i++){
				if(subAcct==""){
					subAcct=subAcctList[i];
				}					
				else{
					subAcct+=","+subAcctList[i];
				}
			}*/
			if(objGeneralLedgerBean.getMainAccountCode() != null && objGeneralLedgerBean.getMainAccountCode() != "")
				mailAcctCode = objGeneralLedgerBean.getMainAccountCode();
			
			//String sDynamicQuery =GeneralLedgerQueryUtil.GET_OPENING_BALANCE_SUB;
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralLedgerQueryUtil.GET_OPENING_BALANCE_SUB,
					new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),objGeneralLedgerBean.getSubAccountCode(),mailAcctCode });

			//sDynamicQuery += " from fn_sub_ledger_with_ah("+compCode+", TO_DATE('"+objGeneralLedgerBean.getFromDate()+"','DD-MM-YYYY'), TO_DATE('"+objGeneralLedgerBean.getToDate()+"','DD-MM-YYYY'),'"+objGeneralLedgerBean.getSubAccountCode()+"','"+mailAcctCode+"') ";
			
			//List<Map<String, Object>> rows = jdbcTemplate.queryForList(sDynamicQuery);
			
		for (Map row : rows) {
			GeneralLedgerBean objGeneralLedgerBeanOP = new GeneralLedgerBean();
			objGeneralLedgerBeanOP.setOpeningBalance(((BigDecimal) row.get("openingBalance")).doubleValue());
			objGeneralLedgerBeanOP.setClosingBalance(((BigDecimal) row.get("closingBalance")).doubleValue());
			
			objGeneralLedgerBeanOP.setSubAccountCode(((String) row.get("subCode")));
			objGeneralLedgerBeanOP.setSubAccountName(((String) row.get("subName")));
			GeneralLedgerBean.add(objGeneralLedgerBeanOP);
		}
		}catch(Exception e){
			e.printStackTrace();
		}
		return GeneralLedgerBean;
	}
	@Override
	public GeneralLedgerResultBean getLedgerReportPrint(GeneralLedgerBean objGeneralLedgerBean) {
		GeneralLedgerResultBean objResultBean = new GeneralLedgerResultBean();
		
		List<GeneralLedgerBean> lGeneralLedgerTransactionList = new ArrayList<>();
		List<GeneralLedgerBean> GeneralLedgerList = new ArrayList<>();
		List<GeneralLedgerBean> GeneralLedgerDtlList = new ArrayList<>();

		List<GeneralLedgerBean> lGeneralLedgerAHtempList = new ArrayList<>();
		String compCode="",subGroupCode = "",mainAcctCode = "",subAcctCode = "",groupCode="";
		
                  try{
                    lGeneralLedgerAHtempList = getGeneralLedgerAHLevel(objGeneralLedgerBean);
					List<GeneralLedgerBean> lGeneralLedgerAHList = new ArrayList<>();


					for (GeneralLedgerBean objGeneralLedgerAHBean : lGeneralLedgerAHtempList) {
						List<GeneralLedgerBean> lTransactionList = new ArrayList<>();
						objGeneralLedgerAHBean.setFromDate(objGeneralLedgerBean.getFromDate());
						objGeneralLedgerAHBean.setToDate(objGeneralLedgerBean.getToDate());
						objGeneralLedgerAHBean.setCompanyCode(objGeneralLedgerBean.getCompanyCode());
						if (objGeneralLedgerAHBean.getSubGroupCode()== null) 
							subGroupCode = "";
						else
							subGroupCode = objGeneralLedgerAHBean.getSubGroupCode();
						
						if(objGeneralLedgerAHBean.getGroupCode()== null){
							groupCode = "";
						}
						
						if (objGeneralLedgerAHBean.getAccountHeadCode()== null) {
							mainAcctCode = "";
						objGeneralLedgerAHBean.setAccountHeadCode(mainAcctCode);
						}
						else{
							mainAcctCode = objGeneralLedgerAHBean.getAccountHeadCode();
						}
						if (objGeneralLedgerAHBean.getSubAccountCode()== null) {
							subAcctCode = "";
							objGeneralLedgerAHBean.setSubAccountCode(objGeneralLedgerBean.getSubAccountCode());
							subAcctCode = objGeneralLedgerBean.getSubAccountCode();


						}
						else{
							subAcctCode = objGeneralLedgerBean.getSubAccountCode();
						}
						objGeneralLedgerAHBean.setSubGroupCode(subGroupCode);
						objGeneralLedgerAHBean.setSubAccountCode(subAcctCode);
						objGeneralLedgerAHBean.setAccountHeadCode(mainAcctCode);
					
						lTransactionList = getGLTransactionLevel1(objGeneralLedgerAHBean);
						objGeneralLedgerAHBean.setlTransactionList(lTransactionList);
					}
					
					objGeneralLedgerBean.setlGlList(lGeneralLedgerAHtempList);
					objResultBean.setObjLedger(objGeneralLedgerBean);
				
					objResultBean.setSuccess(true);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}


	public GeneralLedgerResultBean getLedgerReportPrint1(GeneralLedgerBean objGeneralLedgerBean) {
		GeneralLedgerResultBean objResultBean = new GeneralLedgerResultBean();
		GeneralLedgerBean objGeneralLedgerOPBean = new GeneralLedgerBean();
		List<GeneralLedgerBean> GeneralLedgerList = new ArrayList<>();

//		try {
//	    //.first
//	if(objGeneralLedgerBean.getMainAccountCode() !=null && objGeneralLedgerBean.getMainAccountCode() !=""){
//		objGeneralLedgerOPBean=objGeneralLedgerDao.getOpeningBalance(objGeneralLedgerBean);
//		GeneralLedgerList = objGeneralLedgerDao.getSubLedgerReport(objGeneralLedgerBean);
//		//second
//	}else{
//		objGeneralLedgerOPBean=objGeneralLedgerDao.getOpeningBalance(objGeneralLedgerBean);
//		GeneralLedgerList = objGeneralLedgerDao.getSubLedgerReport(objGeneralLedgerBean);
//	}
//		
//	}
//		 catch (DataAccessException e) {
//
//			}
		return objResultBean;
	}

	public List<GeneralLedgerBean> getGLTransactionLevel1(GeneralLedgerBean objGeneralLedgerBean) {
		List<GeneralLedgerBean> lGeneralLedgerTransactionList = new ArrayList<>();
		try {
			String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
			String compCode="",subGroupCode = "",mainAcctCode = "",subAcctCode = "";
			for(int i=0;i<companyCodes.length;i++){
				if(compCode==""){
					compCode=companyCodes[i];
				}					
				else{
					compCode+=","+companyCodes[i];
				}
			}
			
			String groupCode="";
//			if(objGeneralLedgerBean.getGroupCode() !=""){
//				String groupCodes[] = objGeneralLedgerBean.getGroupCode().split(",");
//				for(int i=0;i<groupCodes.length;i++){
//					if(groupCode==""){
//						groupCode=groupCodes[i];
//					}					
//					else{
//						groupCode+=","+groupCodes[i];
//					}
//				}
//			}
//			if (objGeneralLedgerBean.getSubGroupCode() != "") 
//				subGroupCode = objGeneralLedgerBean.getSubGroupCode();
//			else
//				subGroupCode = null;
//			if (objGeneralLedgerBean.getAccountHeadCode() != "") 
//				mainAcctCode = objGeneralLedgerBean.getAccountHeadCode();
//			else
//				mainAcctCode = null;
//			if (objGeneralLedgerBean.getSubAccountCode() != "") 
//				subAcctCode = objGeneralLedgerBean.getSubAccountCode();
//			else
//				subAcctCode = null;
			/*String sDynamicQuery = GeneralLedgerQueryUtil.GET_GENERAL_LEDGER_LIST_TRANSACTION_LEVEL;
			
			if (objGeneralLedgerBean.getSubAccountCode() != "") {
				if(objGeneralLedgerBean.getMainAccountCode().equals("10070004") || objGeneralLedgerBean.getMainAccountCode().equals("10050001") || objGeneralLedgerBean.getMainAccountCode().equals("10050002") || objGeneralLedgerBean.getMainAccountCode().equals("50060004"))
					sDynamicQuery += " AND trim(GENERAL_LEDGER.vessel_code) = '" + objGeneralLedgerBean.getSubAccountCode() + "'";
				else
					sDynamicQuery += " AND trim(GENERAL_LEDGER.SUB_ACCOUNT_CODE) = '" + objGeneralLedgerBean.getSubAccountCode() + "'";
			}
			sDynamicQuery += " AND trim(GENERAL_LEDGER.COMPANY_CODE) in ("+compCode+")";
			System.out.println("sDynamicQuery" + sDynamicQuery);
			sDynamicQuery += " Group by LEDGER_DT,ledgerNo,PARTICULARS,CURRENCY_CODE,NARRATION,CONVERSION_RATE,SUB_ACCOUNT_CODE,MLO.MLO_NAME,VM.VENDOR_NAME,PM.PAYER_NAME,SM.NAME,PARTY_INV_NO,ALLOCATION_STATUS,ALLOCATED_TO,lpo.description ,TO_CHAR(LEDGER_DT,'DD-MM-YYYY'),voucher_no ";
			*/
			lGeneralLedgerTransactionList= jdbcTemplate.query(GeneralLedgerQueryUtil.GET_VIEW_REPORTTL,
					new Object[] { compCode,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),objGeneralLedgerBean.getAccountHeadCode(),objGeneralLedgerBean.getSubAccountCode() },
					new BeanPropertyRowMapper<>(GeneralLedgerBean.class));


		} catch (DataAccessException e) {

		}
		return lGeneralLedgerTransactionList;
	}
	
	
	
	//Audit Report
		@Override
		public List<GeneralLedgerBean> auditReportList(GeneralLedgerBean objGeneralLedgerBean) {
			List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
			String fromdate = null,toDate = null,cmpyCode = null;
			try {
				
				if(objGeneralLedgerBean.getFromDate() != null && objGeneralLedgerBean.getFromDate() != "")
					fromdate = objGeneralLedgerBean.getFromDate();
				if(objGeneralLedgerBean.getToDate() != null && objGeneralLedgerBean.getToDate() != "")
					toDate = objGeneralLedgerBean.getToDate();
				if(objGeneralLedgerBean.getCompanyCode() != null && objGeneralLedgerBean.getCompanyCode() != "")
					cmpyCode = objGeneralLedgerBean.getCompanyCode();
				
				String sDynamicQuery = null;
				
				sDynamicQuery = "select "
						+ "account_number as accountHeadCode, account_name as accountHeadName, journal_entry_number as journal_entry_number, description_of_entry as description_of_entry, journal_entry_type as journal_entry_type, "
						+ "bc_debit as bcDebit, bc_credit as bcCredit, tc_debit as tcDebit, tc_credit as tcCredit, posted_by as posted_by, posted_date as posted_date, effective_date as effective_date, "
						+ "manual_entry_identification as manual_entry_identification, companycode as companyCode, companyname as companyName "
						+ "from vw_get_audit_report_yearly('"+cmpyCode+"','"+fromdate+"','"+toDate+"') ";
				
				
				lGeneralLedgerList = jdbcTemplate.query(sDynamicQuery,
						new Object[] {},
						new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
				
				
			} catch (Exception e) {
				e.printStackTrace();
			}
			return lGeneralLedgerList;
		}	
		
		
		@Override
		public List<UserMasterBean> getCompanyList() {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			List<UserMasterBean> lCompanyList = new ArrayList<>();
			try {
				
				String GETCOMPANYUSERLIST = " select distinct company_code as id, company_code || ' - ' || cm.SHORT_NAME as text from company_master cm where cm.active='Y'";
//						
				
				lCompanyList = jdbcTemplate.query(GETCOMPANYUSERLIST, new Object[] { },
						new BeanPropertyRowMapper<>(UserMasterBean.class));//GETCOMPANYUSERLISTSTAFFMAST

			} catch (DataAccessException e) {
				e.printStackTrace();
			}
			return lCompanyList;
		}		
		
		
		
		// GL ledger seq based excel start //
		@Override
		public List<GeneralLedgerBean> getGLSequenceList(GeneralLedgerBean objGeneralLedgerBean) {
			List<GeneralLedgerBean> lGeneralLedgerList = new ArrayList<>();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			/*try {
				String query=GeneralLedgerQueryUtil.GET_LEDGER_SEQ_REPORT;
				
				lGeneralLedgerList = jdbcTemplate.query(query,
						new Object[] { objGeneralLedgerBean.getLedgerNo() },
						new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
				
				
			} */
			
			String subGroupCode = null,mailAcctCode = null,subAcctCode = null;
			String query="";
			try {
				String companyCodes[] = objGeneralLedgerBean.getCompanyCode().split(",");
				String compCodes="";
				for(int i=0;i<companyCodes.length;i++){
					if(compCodes==""){
						compCodes=companyCodes[i];
					}					
					else{
						compCodes+=","+companyCodes[i];
					}
				}
				
				String groupCode="";
				if(objGeneralLedgerBean.getGroupCode() !=""){
					String groupCodes[] = objGeneralLedgerBean.getGroupCode().split(",");
					for(int i=0;i<groupCodes.length;i++){
						if(groupCodes.length >0){
							if(groupCode==""){
								if(groupCodes.length == 1)
									groupCode=" AND ( GL.SUB_GROUP_CODE LIKE '"+groupCodes[i]+"%' )";
								else
									groupCode=" AND ( GL.SUB_GROUP_CODE LIKE '"+groupCodes[i]+"%'";
							}					
							else{
								if(groupCodes.length -1 == i)
									groupCode+=" OR GL.SUB_GROUP_CODE LIKE '"+groupCodes[i]+"%' )";
								else
									groupCode+=" OR GL.SUB_GROUP_CODE LIKE '"+groupCodes[i]+"%'";
							}
						}
					}
				}
			//account head	
				String sDynamicQuery = null;
				//String sDynamicQuery = GeneralLedgerQueryUtil.GET_CONSOLIDATED_LEDGER_LIST;

				if (groupCode != "") {
					sDynamicQuery += groupCode;
				}
				
				if (objGeneralLedgerBean.getSubGroupCode() != "") {
					sDynamicQuery += " AND trim(GL.SUB_GROUP_CODE) = '" + objGeneralLedgerBean.getSubGroupCode() + "'";
				}
				if (objGeneralLedgerBean.getMainAccountCode() != "") {
					sDynamicQuery += " AND trim(GL.ACCOUNT_HEAD) = '" + objGeneralLedgerBean.getMainAccountCode() + "'";
				}

				if (objGeneralLedgerBean.getSubAccountCode() != "") {
					sDynamicQuery += " AND trim(GL.SUB_ACCOUNT_CODE) = '" + objGeneralLedgerBean.getSubAccountCode() + "'";
				}
				
				/*if (objGeneralLedgerBean.getLedgerNo() !=null) {
					sDynamicQuery += " AND trim(GL.ledgerseq) = '" + objGeneralLedgerBean.getLedgerNo() + "'";
				}*/

				//AND GL.COMPANY_CODE=?
				sDynamicQuery += " AND trim(GL.COMPANY_CODE) in ("+compCodes+")";
				sDynamicQuery += " ORDER BY GL.ledgerseq,GL.ACCOUNT_HEAD,GL.ledger_dt,GL.Particulars ";
				System.out.println(sDynamicQuery);
				String groupCodes = objGeneralLedgerBean.getGroupCode();
				if(("E365".equalsIgnoreCase(userDetails.getUserId()) || "E1226".equalsIgnoreCase(userDetails.getUserId()) || "E1255".equalsIgnoreCase(userDetails.getUserId())) && (objGeneralLedgerBean.getMainAccountCode()==null || objGeneralLedgerBean.getMainAccountCode()=="") ) {
					query=GeneralLedgerQueryUtil.GET_LEDGER_SEQ_REPORT_MYRA;
				}
				else {
					query=GeneralLedgerQueryUtil.GET_LEDGER_SEQ_REPORT;
				}
				/*query = "with t as ("
	    +" select  * from vw_gl_report('C0021,C0011','01/01/2016','31/12/2016',null,null,null) "
	    +" where not null_or_empty(accountheadcode)"
			+" )"
			+" select * from t where SUBSTRING (accountheadcode ,0 , 3)::int in (50,60,70,80,90)"	;
				*/
				if(groupCodes!= null && groupCodes != "" && objGeneralLedgerBean.getVoyageCode() == "" && objGeneralLedgerBean.getVesselCode() == "" && objGeneralLedgerBean.getSectorCode() == ""){
					//query=query+" where SUBSTRING (accountheadcode ,0 , 2 )::int in ("+groupCodes+")";
					query=query+" where SUBSTRING (accountheadcode ,0 , 3 ) in (select trim(c)  from regexp_split_to_table('"+groupCodes+"',',') c)  ";
				}
				
				if(groupCodes!= null && groupCodes != "" && objGeneralLedgerBean.getVoyageCode() != ""){
					//query=query+" where SUBSTRING (accountheadcode ,0 , 2)::int in ("+groupCodes+") and trim(voyageCode) = '" + objGeneralLedgerBean.getVoyageCode() + "'";
					query=query+" where SUBSTRING (accountheadcode ,0 , 3 ) in (select trim(c)  from regexp_split_to_table('"+groupCodes+"',',') c)  and trim(voyageCode) = '" + objGeneralLedgerBean.getVoyageCode() + "'";

				}
				if(groupCodes!= null && groupCodes != "" && objGeneralLedgerBean.getVesselCode() != ""){
					//query=query+" where SUBSTRING (accountheadcode ,0 , 2 )::int in ("+groupCodes+") and trim(vesselCode) = '" + objGeneralLedgerBean.getVesselCode() + "'";
					query=query+" where SUBSTRING (accountheadcode ,0 , 3 ) in (select trim(c)  from regexp_split_to_table('"+groupCodes+"',',') c)  and trim(vesselCode) = '" + objGeneralLedgerBean.getVesselCode() + "'";

				}
				if(groupCodes!= null && groupCodes != "" && objGeneralLedgerBean.getSectorCode() != ""){
					//query=query+" where SUBSTRING (accountheadcode ,0 , 2 )::int in ("+groupCodes+") and trim(sectorCode) = '" + objGeneralLedgerBean.getSectorCode() + "'";
					query=query+" where SUBSTRING (accountheadcode ,0 , 3 ) in (select trim(c)  from regexp_split_to_table('"+groupCodes+"',',') c)  and trim(sectorCode) = '" + objGeneralLedgerBean.getSectorCode() + "'";

				}
				 if( groupCodes == "" && objGeneralLedgerBean.getVoyageCode()!= null && objGeneralLedgerBean.getVoyageCode() != ""){
						query=query+" where trim(voyageCode) = '" + objGeneralLedgerBean.getVoyageCode() + "'";
					}
					 if(groupCodes == "" && objGeneralLedgerBean.getVesselCode()!= null && objGeneralLedgerBean.getVesselCode() != ""){
						query=query+" where  trim(vesselCode) = '" + objGeneralLedgerBean.getVesselCode() + "'";
					}
					 if(groupCodes == "" && objGeneralLedgerBean.getSectorCode()!= null && objGeneralLedgerBean.getSectorCode() != ""){
						query=query+" where trim(sectorCode) = '" + objGeneralLedgerBean.getSectorCode() + "'";
					}
//					else{
//						query=query+" where "+sDynamicQuery;
	//
//					}
				//System.out.println(query);
				if(objGeneralLedgerBean.getSubGroupCode() != null && objGeneralLedgerBean.getSubGroupCode() != "")
					subGroupCode = objGeneralLedgerBean.getSubGroupCode();
				if(objGeneralLedgerBean.getMainAccountCode() != null && objGeneralLedgerBean.getMainAccountCode() != "")
					mailAcctCode = objGeneralLedgerBean.getMainAccountCode();
				if(objGeneralLedgerBean.getSubAccountCode() != null && objGeneralLedgerBean.getSubAccountCode() != "")
					subAcctCode = objGeneralLedgerBean.getSubAccountCode();
				lGeneralLedgerList = jdbcTemplate.query(query,
						new Object[] { compCodes,objGeneralLedgerBean.getFromDate(), objGeneralLedgerBean.getToDate(),subGroupCode,mailAcctCode,subAcctCode,objGeneralLedgerBean.getLedgerNo() },
						new BeanPropertyRowMapper<>(GeneralLedgerBean.class));
				
				
			} catch (DataAccessException e) {

			}
			return lGeneralLedgerList;
		}		
		// GL ledger seq based excel end //		
		
}
