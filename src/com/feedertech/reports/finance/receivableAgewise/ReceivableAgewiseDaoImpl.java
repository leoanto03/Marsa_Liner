package com.feedertech.reports.finance.receivableAgewise;

import java.sql.Connection;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.master.user.UserDetail;

@Repository
public class ReceivableAgewiseDaoImpl implements ReceivableAgewiseDao {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	//private final static Logger LOGGER = LoggerFactory.getLogger(ReceivableAgewiseDaoImpl.class);

	@Override
	public List<ReceivableAgewiseBean> getReceivableAgewiseHdr(ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList1 = new ArrayList<>();

		
		try {
			// code added
			String agentVendorCountry = "";

			if (objReceivableAgewiseBean.isAgent()) {

				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(ReceivableAgewiseQueryUtil.GET_AGENT_VENDOR_COUNTRY, objReceivableAgewiseBean.getUserId());

				for (Map<String, Object> row3 : rows5) {

					if (row3.get("vendor_country_id") != null) {
						agentVendorCountry = row3.get("vendor_country_id").toString();
					}

				}

			}
			// code enden

			if (objReceivableAgewiseBean.getFromDate() != null) {
				if (objReceivableAgewiseBean.isAgent()) {

					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					String[] userPort = userDetails.getUserPortList();
					String portList = "";
					for (int i = 0; i < userPort.length; i++) {
						portList += "'" + userPort[i] + "',";
					}
					if (portList != "") {
						portList += "''";
					}
					System.out.println("Port List==>" + portList);

					String portCompany = jdbcTemplate.queryForObject("select distinct country_id from port_master where port_code in (" + portList + ")", String.class);

					System.out.println("Port Company==>" + portCompany);
					String isComapany = "COMPANYWISE";
					lReceivableAgewiseHdrList = jdbcTemplate.query(ReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_HDR + "  where location in (select COUNTRY_name from COUNTRY_MASTER where COUNTRY_ID= ? )",
							
							new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getFromDate(),portCompany },
							
							/*new Object[] { objReceivableAgewiseBean.getToDate(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(),
									objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getCompanyCode(), portCompany },*/
							new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
				} else {

				
					if (objReceivableAgewiseBean.getPaymentCenter() != null && !objReceivableAgewiseBean.getPaymentCenter().isEmpty()) {
						System.out.println("paymentcenter" + objReceivableAgewiseBean.getPaymentCenter());
						String isComapany = "PAYMENTCENTERWISE";
						lReceivableAgewiseHdrList = jdbcTemplate.query(
								ReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_HDR + " where location in (select COUNTRY_name from COUNTRY_MASTER where COUNTRY_ID= ? )",
								new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getFromDate(),
										objReceivableAgewiseBean.getPaymentCenter() }, new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
						System.out.println(lReceivableAgewiseHdrList);

					} else {
						String isComapany = "COMPANYWISE";
						System.out.println("paymentcenter else" + objReceivableAgewiseBean.getPaymentCenter());
						lReceivableAgewiseHdrList = jdbcTemplate.query(ReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_HDR,
								new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getFromDate() },
								new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));

					}
				}

			}
			
			try {
				ReceivableAgewiseBean beanLog = new ReceivableAgewiseBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0319","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Receivable Agewise hdr List", e);
		}
		return lReceivableAgewiseHdrList;
	}
	
	@Override
	public List<ReceivableAgewiseBean> getConsolidatedCustomerAgewiseList(ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		try {
			String sDynamicQuery = "", isComapany = "";
			if (objReceivableAgewiseBean.getCompanyCode() != null && objReceivableAgewiseBean.getCompanyCode().trim() != "") {
				isComapany = "COMPANYWISE";
				 
					sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_Customer;
				 
				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
						new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCustomerCode(), objReceivableAgewiseBean.getPayerCode(),
								objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate() }, new BeanPropertyRowMapper<>(
								ReceivableAgewiseBean.class));
			} else {
				isComapany = "PAYMENTCENTERWISE";
				 
					sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_Customer;
				 
				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
						new Object[] { isComapany, objReceivableAgewiseBean.getPaymentCenter(), objReceivableAgewiseBean.getCustomerCode(),
								objReceivableAgewiseBean.getPayerCode(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate() },
						new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
			}

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userDetails.getUserPortList();
			 
		} catch  (Exception e) {
			e.printStackTrace();
		}
		return lReceivableAgewiseHdrList;
	}
	
	@Override
	public List<ReceivableAgewiseBean> getConsolidatedPayerGroupAgewiseList(ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		try {
			String sDynamicQuery = "", isComapany = "";
			if (objReceivableAgewiseBean.getCompanyCode() != null && objReceivableAgewiseBean.getCompanyCode().trim() != "") {
				isComapany = "COMPANYWISE";
				 
					sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_PayerGroup_AGEWISE_Customer;
				 
				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
						new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), "", "",
								objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate() }, new BeanPropertyRowMapper<>(
								ReceivableAgewiseBean.class));
			} else {
				isComapany = "PAYMENTCENTERWISE";
				 
					sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_PayerGroup_AGEWISE_Customer;
				 
				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
						new Object[] { isComapany, objReceivableAgewiseBean.getPaymentCenter(), "","", objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate() },
						new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
			}

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userDetails.getUserPortList();
			 
		} catch  (Exception e) {
			e.printStackTrace();
		}
		return lReceivableAgewiseHdrList;
	}
	

	@Override
	public List<ReceivableAgewiseBean> getPayerGroupList( ) {
		List<ReceivableAgewiseBean> payerGroupList = new ArrayList<>();
		try {
					String sDynamicQuery = " select * from ( " + 
							"            select a.payer_group_id payergroupcode,payer_group_name payergroupname,acct_head_code payerCode,payer_name payerName " + 
							"            from payer_group_master a join payer_group_detail_master using(payer_group_id) " + 
							"            left join payer_master using(payer_code)  order by a.payer_group_id " + 
							"            )t where not null_or_empty(payerCode) order by 1"; //and payergroupcode::int="+ payergroupcode +" 
				 
				payerGroupList = jdbcTemplate.query(sDynamicQuery,new Object[] {}, new BeanPropertyRowMapper<>(
								ReceivableAgewiseBean.class));
		  
		} catch  (Exception e) {
			e.printStackTrace();
		}
		return payerGroupList;
	}
	
	@Override
	public boolean getCheckAgentCountry() {
		boolean formatCheck= false;
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			if(userDetails.isAgent() == true && !"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(userDetails.getUserPortStr()))) {
				
				String query = "   select count(*) from port_master where port_code in ("+userDetails.getUserPortStr()+") and country_id='C0017' ";
				int  Count = jdbcTemplate.queryForObject(query, new Object[] { }, Integer.class);
				if(Count >0) {
					formatCheck= true;
				}
			}
		  
		} catch  (Exception e) {
			e.printStackTrace();
		}
		return formatCheck;
	}
	
	public void insertlastweekremittance(String companyCode) {
		try {
		 
			String w_start_date="",w_end_date="", company="",country="";
			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(ReceivableAgewiseQueryUtil.getWeekData, new Object[] {});
			for (Map row : rows) {
				w_start_date =  String.valueOf(row.get("w_start_date")) ;
				w_end_date =  String.valueOf(row.get("w_end_date")) ;
			}
			
			//w_start_date= "27/12/2020";w_end_date="02/01/2021";
			if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(companyCode))) {
				company="C0001";
			}else {
				company=companyCode;
			}
			
			if("C0000".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(companyCode))) {
				country="";
			}else {
				country=companyCode;
			}
			 
			String deletetempData = " delete from payer_collection_amt_temp ";
			jdbcTemplate.update(deletetempData);
			
			
			String inserttempData = " insert into  payer_collection_amt_temp   " + 
					" with  PM  as ( "
					+ "       "
					+ "       select acct_head_code,payer_name from payer_master "
					+ "   ) "
					+ "   ,VESSELINFO as ( "
					+ "           select a.invoice_no,c.vessel_name, b.voyage from singleinvoice_hdr a, singleinvoice_bl_dtl b, vessel_master c where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no "
					+ "           UNION "
					+ "           select invoice_no,vessel as vessel_name,VOYAGE_CODE as voyage  from GENERALINVOICE_HDR "
					+ "           UNION "
					+ "           select transaction_no, '' as vessel,Voyage from transactions_in_old "
					+ "           Union "
					+ "           select invoice_no, vessel AS vessel_name, VOYAGE AS voyage  from phc_invoice_bl_dtl "
					+ "       ) "
					+ "       , X as ( "
					+ "           select INVOICE_NO, INVOICE_DT, BC_AMOUNT INVAMT,TC_AMOUNT as tcAmount,MLO,VESSEL,VOYAGE_CODE,POL,POD,GI_COMPANY_CODE COMPANY, '' as sailingDate,SECTOR as service from GENERALINVOICE_HDR "
					+ "           union "
					+ "           select SIH.INVOICE_NO, SIH.INVOICE_DT, SIH.TOTAL,SIH.AMTTOTAL,SIH.AGENT as MLO,SBL.VESSEL as VESSEL,SBL.VOYAGE as VOYAGE , BLH.POL as POL,BLH.POD as POD,SI_COMPANY_CODE, "
					+ "           TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service from SINGLEINVOICE_HDR SIH LEFT JOIN SINGLEINVOICE_BL_DTL SBL ON SBL.INVOICE_NO =SIH.INVOICE_NO "
					+ "           LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =SBL.BL_NO LEFT JOIN VOYAGE ON SBL.VOYAGE = VOYAGE_ID LEFT JOIN LOADING_SUMMARY LS "
					+ "           ON (BLH.POL = LS.POL AND BLH.POD =LS.POD AND SBL.VOYAGE=LS.VOYAGE_ID AND BLH.LOADING_NO =LS.LOADING_ID ) "
					+ "           union "
					+ "           select INVOICE_NO, INVOICE_DT, TOTAL,AMTTOTAL,PAYER as MLO ,'' as VESSEL,'' as VOYAGE ,'' as POL,'' as POD,'' as COMPANY, '' as sailingDate,'' as service from PHC_INVOICE_HDR "
					+ "           union "
					+ "           select CREDITNOTE_NO as INVOICE_NO, CREDITNOTE_DATE as INVOICE_DT, - BC_AMOUNT,-TC_AMOUNT,CREDITNOTE_ACCOUNT_HEAD as MLO, vessel_name  AS VESSEL,voyage AS VOYAGE ,'' as POL,'' as POD, "
					+ "           COMPANY_CODE as COMPANY,'' as sailingDate,'' as service from CREDITNOTE_HDR LEFT JOIN VESSELINFO ON VESSELINFO.INVOICE_NO=CREDITNOTE_INVOICE_NO "
					+ "           union "
					+ "           select DEBITNOTE_NO as INVOICE_NO, DEBITNOTE_DATE as INVOICE_DT,  BC_AMOUNT,TC_AMOUNT,DEBITNOTE_ACCOUNT_HEAD as MLO, vessel_name  AS VESSEL,voyage AS VOYAGE ,'' as POL,'' as POD, "
					+ "           COMPANY_CODE as COMPANY,'' as sailingDate,'' as service from DEBITNOTE_HDR LEFT JOIN VESSELINFO ON VESSELINFO.INVOICE_NO=DEBITNOTE_INVOICE_NO "
					+ "           union "
					+ "           select TRANSACTION_NO,TRANSACTION_DT,BC_AMOUNT,TC_AMOUNT,NEW_PAYER_CODE,'' as VESSEL,VOYAGE ,POL, POD , COMPANY_CODE as COMPANY,TO_CHAR(SAILING_DATE,'DD-MM-YYYY') as sailingDate, "
					+ "           SECTOR as service  from TRANSACTIONS_IN_OLD "
					+ "           UNION "
					+ "           select CBD.Voucher_NO,CBH.VOUCHER_DT,-CBD.BC_AMOUNT,-CBD.TC_AMOUNT,CBD.SUB_ACCOUNT_CODE,'' as VESSEL,'' as VOYAGE,'' as POL, '' as POD,COMPANY,'' as sailingdate,sector_id "
					+ "           from CASHBANK_RECEIPT_DTL CBD LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.Voucher_NO = CBD.Voucher_NO where CBD.SUB_ACCOUNT_CODE is not null and CBD.ACCT_HEAD='20020002' "
					+ "           UNION "
					+ "           select PH.INVOICE_NO, PH.INVOICE_DT, PH.TOTAL,PH.AMTTOTAL,PH.PAYER as MLO,PHCBL.VESSEL as VESSEL,PHCBL.VOYAGE as VOYAGE , BLH.POL as POL,BLH.POD as POD,PHC_COMPANY_CODE, "
					+ "           TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service from PHC_INVOICE_HDR PH LEFT JOIN PHC_INVOICE_BL_DTL PHCBL ON PHCBL.INVOICE_NO =PH.INVOICE_NO "
					+ "           LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =PHCBL.BL_NO LEFT JOIN VOYAGE ON PHCBL.VOYAGE = VOYAGE_ID LEFT JOIN LOADING_SUMMARY LS ON "
					+ "           (BLH.POL = LS.POL AND BLH.POD =LS.POD AND PHCBL.VOYAGE=LS.VOYAGE_ID AND BLH.LOADING_NO =LS.LOADING_ID ) "
					+ "           UNION "
					+ "           SELECT INVOICE_NO,INVOICE_DT,0.0 as BC_TOTAL,0.0 as TC_TOTAL,'' as MLO,'' as VESSEL,'' as VOYAGE , '' as POL,'' as POD,COMPANY_CODE,'' as sailingDate,'' as service "
					+ "           FROM OLD_SIN_INV_ALLOCATED_IN_NEW "
					+ "       ) "
					+ "       select  ''::text ,ACCT_HEAD as payerCode,PM.PAYER_NAME as payerName,sum(CB_RECEIPT_INVOICE_DTL.RCD_AMT_USD) as usdAmt "
					+ "       from CB_RECEIPT_INVOICE_DTL LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = ACCT_HEAD LEFT JOIN CASHBANK_RECEIPT_HDR CBR ON CBR.VOUCHER_NO =CB_RECEIPT_INVOICE_DTL.RECEIPT_VOUCHER_NO "
					+ "       LEFT JOIN EMPLOYEE_MASTER EM ON CBR.CREATED_BY = EM.EMP_ID LEFT JOIN X ON X.INVOICE_NO = CB_RECEIPT_INVOICE_DTL.INVOICE "
					+ "       left join PM pgd on pgd.acct_head_code= ACCT_HEAD "
					+ "       WHERE X.COMPANY  in ( select trim(cc) cc from unnest(string_to_array('"+company+"' , ',')) cc) "
					+ "	AND  CBR.VOUCHER_DT  >= to_date('"+w_start_date+"','DD/MM/YYYY')  AND CBR.VOUCHER_DT  <= to_date('"+w_end_date+"','DD/MM/YYYY') "
					+ "       group by payerCode,payerName    order by payerCode";
			
			jdbcTemplate.update(inserttempData);
			 
		} catch  (Exception e) {
			e.printStackTrace();
		}
	}
	

	@Override
	public List<ReceivableAgewiseBean> getReceivableAgewiseHdrPayer(ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		try {
			String sDynamicQuery = "", isComapany = "";
			
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objReceivableAgewiseBean.getPayergroupcode()))) {
				objReceivableAgewiseBean.setPayerCode(objReceivableAgewiseBean.getPayergroupcode());
			}
			if (objReceivableAgewiseBean.getCompanyCode() != null && objReceivableAgewiseBean.getCompanyCode().trim() != "") {
				isComapany = "COMPANYWISE";
				
				insertlastweekremittance(objReceivableAgewiseBean.getCompanyCode());
				if("F".equalsIgnoreCase(objReceivableAgewiseBean.getExpFlag())){
					sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_FDR;
				}else{
					
					if(objReceivableAgewiseBean.isFormatCheck()){
						sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_NEW;
					}else {
					sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE;
					}
				}
				
				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
						new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCustomerCode(), objReceivableAgewiseBean.getPayerCode(),
								objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate() }, new BeanPropertyRowMapper<>(
								ReceivableAgewiseBean.class));
			} else {
				isComapany = "PAYMENTCENTERWISE";
				//sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE;
				
				if("F".equalsIgnoreCase(objReceivableAgewiseBean.getExpFlag())){
					sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_FDR;
				}else{
					if(objReceivableAgewiseBean.isFormatCheck()){
						sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_NEW;
					}else {
					sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE;
					}
				}
				
				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
						new Object[] { isComapany, objReceivableAgewiseBean.getPaymentCenter(), objReceivableAgewiseBean.getCustomerCode(),
								objReceivableAgewiseBean.getPayerCode(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate() },
						new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
			}

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userDetails.getUserPortList();
			/*
			 * if (userDetails.isAgent()) { sDynamicQuery +=
			 * " AND PM.PAYER_COUNTRY_ID = ( select vendor_country_id as country from vendor_master v,vendor_agent_mapping va WHERE  vendor_type like '%A%' and v.ACCT_HEAD_CODE=va.ACCT_HEAD_CODE "
			 * + " and va.EMP_ID='"+userDetails.getUserId()+ "')"; }
			 */

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Receivable Agewise hdr List", e);
		}
		return lReceivableAgewiseHdrList;
	}

	@Override
	public List<ReceivableAgewiseBean> getReceivableAgewiseUMQOtherServiceHdrPayer(ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		try {
			String sDynamicQuery = "", isComapany = "";
			
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objReceivableAgewiseBean.getPayergroupcode()))) {
				objReceivableAgewiseBean.setPayerCode(objReceivableAgewiseBean.getPayergroupcode());
			}
			if (objReceivableAgewiseBean.getCompanyCode() != null && objReceivableAgewiseBean.getCompanyCode().trim() != "") {
				isComapany = "COMPANYWISE";
				
				insertlastweekremittance(objReceivableAgewiseBean.getCompanyCode());
				if("F".equalsIgnoreCase(objReceivableAgewiseBean.getExpFlag())){
					sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_FDR;
					lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
							new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCustomerCode(),
									objReceivableAgewiseBean.getPayerCode(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate() },
							new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
				}else{
					
					if(objReceivableAgewiseBean.isFormatCheck()){
						sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_NEW;
						lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
								new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCustomerCode(),
										objReceivableAgewiseBean.getPayerCode(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate() },
								new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
					}else {
					sDynamicQuery = " with t as(select 'UMQ & REA SEA' as serviceName,'EBRAHIM & TEAM' as team,* from  vw_soa_consolidated_UMQ_Service(?,?,?,?,?,?) "
							+ "union all "
							+ "select 'GULF' as serviceName,'SREEKUMAR & TEAM' as team,* from  vw_soa_consolidated_NON_UMQ_Service(?,?,?,?,?,?)"
							+ "union all select 'OTHERS' as serviceName,'' as team,* from  vw_soa_consolidated_non_umq_and_non_gulf_service(?,?,?,?,?,?)) "
							+ "select *  from t order by payercode,serviceName desc ";
					lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
							new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCustomerCode(),
									objReceivableAgewiseBean.getPayerCode(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate(),
									isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCustomerCode(),
									objReceivableAgewiseBean.getPayerCode(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate(),
									isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCustomerCode(),
									objReceivableAgewiseBean.getPayerCode(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate()},
							new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
					}
				}
				
			} else {
				isComapany = "PAYMENTCENTERWISE";
				//sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE;
				
				if("F".equalsIgnoreCase(objReceivableAgewiseBean.getExpFlag())){
					sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_FDR;
					lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
							new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCustomerCode(),
									objReceivableAgewiseBean.getPayerCode(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate() },
							new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
				}else{
					if(objReceivableAgewiseBean.isFormatCheck()){
						sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_NEW;
						lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
								new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCustomerCode(),
										objReceivableAgewiseBean.getPayerCode(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate() },
								new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
					}else {
						sDynamicQuery = " with t as(select 'UMQ & REA SEA' as serviceName,* from  vw_soa_consolidated_UMQ_Service(?,?,?,?,?,?) "
								+ "union all "
								+ "select 'GULF' as serviceName,* from  vw_soa_consolidated_NON_UMQ_Service(?,?,?,?,?,?)"
								+ "union all select 'OTHERS' as serviceName,* from  vw_soa_consolidated_non_umq_and_non_gulf_service(?,?,?,?,?,?)) "
							
								+ "select *  from t order by payercode,serviceName desc ";
						lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
								new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCustomerCode(),
										objReceivableAgewiseBean.getPayerCode(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate(),
										isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCustomerCode(),
										objReceivableAgewiseBean.getPayerCode(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate(),
										isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCustomerCode(),
										objReceivableAgewiseBean.getPayerCode(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate()},
								new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
					}
				}
			}

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userDetails.getUserPortList();
			/*
			 * if (userDetails.isAgent()) { sDynamicQuery +=
			 * " AND PM.PAYER_COUNTRY_ID = ( select vendor_country_id as country from vendor_master v,vendor_agent_mapping va WHERE  vendor_type like '%A%' and v.ACCT_HEAD_CODE=va.ACCT_HEAD_CODE "
			 * + " and va.EMP_ID='"+userDetails.getUserId()+ "')"; }
			 */

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Receivable Agewise hdr List", e);
		}
		return lReceivableAgewiseHdrList;
	}

	// @Override
	/*
	 * public List<ReceivableAgewiseBean>
	 * getReceivableAgewiseHdrPayerSOA(ReceivableAgewiseBean
	 * objReceivableAgewiseBean) { List<ReceivableAgewiseBean>
	 * lReceivableAgewiseHdrList = new ArrayList<ReceivableAgewiseBean>();
	 * 
	 * 
	 * try { String
	 * sDynamicQuery=ReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_HDR_SOA;
	 * 
	 * 
	 * if(objReceivableAgewiseBean.getCustomerCode() != null &&
	 * objReceivableAgewiseBean.getCustomerCode() !=""){
	 * sDynamicQuery=sDynamicQuery+
	 * " AND PM.ACCT_HEAD_CODE='"+objReceivableAgewiseBean
	 * .getCustomerCode()+"'"; }
	 * 
	 * 
	 * if((objReceivableAgewiseBean.getFromDate() != null &&
	 * !objReceivableAgewiseBean.getFromDate().isEmpty())&&
	 * (objReceivableAgewiseBean.getToDate() != null &&
	 * !objReceivableAgewiseBean.getToDate().isEmpty())){ sDynamicQuery
	 * =sDynamicQuery+ " and (INVOICE_DT::date >= to_date('" +
	 * objReceivableAgewiseBean.getFromDate() + "','dd/mm/yyyy')"; sDynamicQuery
	 * =sDynamicQuery+ " and INVOICE_DT::date <= to_date('" +
	 * objReceivableAgewiseBean.getToDate() + "','dd/mm/yyyy'))";
	 * 
	 * }else if (objReceivableAgewiseBean.getFromDate() != null &&
	 * !objReceivableAgewiseBean.getFromDate().isEmpty()) { sDynamicQuery
	 * =sDynamicQuery+ " and (INVOICE_DT::date >= to_date('" +
	 * objReceivableAgewiseBean.getFromDate() + "','dd/mm/yyyy'))";
	 * 
	 * }else if (objReceivableAgewiseBean.getToDate() != null &&
	 * !objReceivableAgewiseBean.getToDate().isEmpty()) { sDynamicQuery
	 * =sDynamicQuery+ " and (INVOICE_DT::date <= to_date('" +
	 * objReceivableAgewiseBean.getToDate() + "','dd/mm/yyyy'))"; } else {
	 * 
	 * objReceivableAgewiseBean.setFromDate(new
	 * SimpleDateFormat("dd-MM-yyyy").format(new Date()));
	 * 
	 * }
	 * 
	 * 
	 * 
	 * UserDetail userDetails = (UserDetail)
	 * SecurityContextHolder.getContext().getAuthentication().getPrincipal(); if
	 * (userDetails.isAgent()) { sDynamicQuery +=
	 * " AND PM.PAYER_COUNTRY_ID = ( select vendor_country_id as country from vendor_master v,vendor_agent_mapping va WHERE  vendor_type like '%A%' and v.ACCT_HEAD_CODE=va.ACCT_HEAD_CODE "
	 * + " and va.EMP_ID='"+userDetails.getUserId()+ "')"; }
	 * 
	 * 
	 * sDynamicQuery = sDynamicQuery + " order by  PM.PAYER_NAME ";
	 * System.out.println(
	 * "*****************************************Receivable Ageiwse Quer*******************************"
	 * ); System.out.println(sDynamicQuery); System.out.println("FromDtae"
	 * +objReceivableAgewiseBean.getFromDate()); if
	 * (objReceivableAgewiseBean.getFromDate() != null){
	 * lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery, new
	 * Object[] { objReceivableAgewiseBean.getFromDate(),
	 * objReceivableAgewiseBean.getFromDate(),
	 * objReceivableAgewiseBean.getFromDate(),
	 * objReceivableAgewiseBean.getCompanyCode() }, new
	 * BeanPropertyRowMapper<ReceivableAgewiseBean
	 * >(ReceivableAgewiseBean.class)); }
	 * 
	 * 
	 * } catch (DataAccessException e) {
	 * //LOGGER.error("Error in Get Receivable Agewise hdr List", e); } return
	 * lReceivableAgewiseHdrList; }
	 */

	// Agent column: who raised each invoice, looked up once for the whole list. A failure leaves the
	// column blank instead of failing the report.
	private void fillAgentNames(List<ReceivableAgewiseBean> rows) {
		if (rows == null || rows.isEmpty()) {
			return;
		}
		try {
			java.util.LinkedHashSet<String> docs = new java.util.LinkedHashSet<String>();
			for (ReceivableAgewiseBean row : rows) {
				if (row.getInvoiceNo() != null) {
					docs.add(row.getInvoiceNo());
				}
			}
			if (docs.isEmpty()) {
				return;
			}
			StringBuilder joined = new StringBuilder();
			for (String doc : docs) {
				joined.append(joined.length() == 0 ? "" : "\u001f").append(doc);
			}
			Map<String, String> names = new java.util.HashMap<String, String>();
			for (Map<String, Object> r : jdbcTemplate.queryForList(com.feedertech.finance.reports.receivable.SoaCustomerQueryUtil.SOA_DOC_CREATORS, joined.toString())) {
				if (r.get("creator_name") != null) {
					names.put(String.valueOf(r.get("doc")), String.valueOf(r.get("creator_name")));
				}
			}
			for (ReceivableAgewiseBean row : rows) {
				row.setAgentName(names.get(row.getInvoiceNo()));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<ReceivableAgewiseBean> getArAgewiseDtl(ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseDtlList = new ArrayList<>();
		System.out.println("HELLO");
		try {
			if (objReceivableAgewiseBean.getFromDate() != null)
				System.out.println(ReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_DTL);
				// Function-based breakup: vw_receivable_agewise_dtl('', payer, '', todt) filtered by company.
				//   param 1 -> payer  = customerCode (the MLO)
				//   param 2 -> todt   = fromDate (report as-of date)
				//   param 3 -> company_code filter
				// User Type scope (SoaAgentScope): when one is active in this transaction, keep only the
				// documents in it. Unscoped callers run the original query untouched.
				String dtlQuery = ReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_DTL;
				String activeScope = jdbcTemplate.queryForObject(ReceivableAgewiseQueryUtil.ACTIVE_SOA_SCOPE, String.class);
				if (activeScope != null && !activeScope.isEmpty()) {
					dtlQuery += ReceivableAgewiseQueryUtil.DTL_SCOPE_CONDITION;
				}
				lReceivableAgewiseDtlList = jdbcTemplate.query(dtlQuery,
						new Object[] { objReceivableAgewiseBean.getCustomerCode(), objReceivableAgewiseBean.getFromDate(),
								objReceivableAgewiseBean.getCompanyCode() }, new BeanPropertyRowMapper<>(
								ReceivableAgewiseBean.class));
				fillAgentNames(lReceivableAgewiseDtlList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Receivable Agewise Dtl List", e);
		}
		return lReceivableAgewiseDtlList;
	}

	@Override
	public List<ReceivableAgewiseBean> getAccountReceivableList(ReceivableAgewiseBean objReceivableAgewiseBean) {

		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();

		lReceivableAgewiseHdrList = getReceivableAgewiseHdr(objReceivableAgewiseBean);

		/*
		 * for (ReceivableAgewiseBean objReceivableAgewiseTempBean :
		 * lReceivableAgewiseHdrList) {
		 * objReceivableAgewiseTempBean.setFromDate(
		 * objReceivableAgewiseBean.getFromDate()); List<ReceivableAgewiseBean>
		 * lReceivableAgewiseDtlList =
		 * getArAgewiseDtl(objReceivableAgewiseTempBean);
		 * objReceivableAgewiseTempBean
		 * .setAlReceivableAgewiseDtl(lReceivableAgewiseDtlList);
		 * lReceivableAgewiseList.add(objReceivableAgewiseTempBean);
		 * 
		 * }
		 */
		return lReceivableAgewiseHdrList;
	}

	@Override
	public ReceivableAgewiseResultBean saveReceivableForeCasting(ReceivableAgewiseResultBean agewiseResultBean) {
		ReceivableAgewiseResultBean resultBean = new ReceivableAgewiseResultBean();
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String createdBy = userDetails.getUserId();
			String actualDate = agewiseResultBean.getFromDate();

			SimpleDateFormat formDate = new SimpleDateFormat("dd/mm/yyyy");
			SimpleDateFormat sdfDestination = new SimpleDateFormat("yyyy-mm-dd");
			// parse the date into another format
			Date date = formDate.parse(actualDate);
			// String todayDate = formDate.format(new Date());
			String todayDate = sdfDestination.format(date); // option 2

			List<ReceivableAgewiseBean> newList = new ArrayList<>();
			Map<String, Object> dbmap = this.getAgeewiseReceivableMonthWise(actualDate);
			for (ReceivableAgewiseBean agewiseBean : agewiseResultBean.getlReceivableAgewiseHdrList()) {
				String x = agewiseBean.getCustomerCode() + '~' + agewiseBean.getCompany();
				if (dbmap.containsKey(x)) {
					if ((double) dbmap.get(x) != agewiseBean.getForeCastingAmt()) {

						newList.add(agewiseBean);
						// true
					}
				} else {
					if (agewiseBean.getForeCastingAmt() != 0.0) {
						newList.add(agewiseBean);
					}
				}
			}

			try {
				for (ReceivableAgewiseBean agewiseBean2 : newList) {
					System.out.println("From date and companyCode");
					System.out.println(agewiseBean2.getCompany());
					int payerCount = jdbcTemplate.queryForObject(ReceivableAgewiseQueryUtil.CHECK_PAYER_COMPANY,
							new Object[] { agewiseBean2.getCustomerCode(), agewiseBean2.getCompany() }, Integer.class);
					// int payerCount =
					// jdbcTemplate.queryForObject(ReceivableAgewiseQueryUtil.CHECK_PAYER_COMPANY,
					// new Object[]{ agewiseBean.getCustomerCode(),
					// agewiseBean.getCompany()},Integer.class);

					// if (agewiseBean.getForeCastingAmt() > 0) {
					if (payerCount == 0) {
						if (agewiseBean2.getForeCastingAmt() > 0)
							jdbcTemplate.update(ReceivableAgewiseQueryUtil.INSERT_RECEIVABLE_FORE_CASTING, agewiseBean2.getCustomerCode(), agewiseBean2.getCompany(),
									agewiseBean2.getForeCastingAmt(), createdBy, todayDate, null, null);
					} else {
						jdbcTemplate.update(ReceivableAgewiseQueryUtil.UPDATE_RECEIVABLE_FORE_CASTING, agewiseBean2.getForeCastingAmt(), createdBy, todayDate,
								agewiseBean2.getCustomerCode(), agewiseBean2.getCompany());

					}
				}
				// }
				/*
				 * for (ReceivableAgewiseBean agewiseBean :
				 * agewiseResultBean.getlReceivableAgewiseHdrList()) { int
				 * payerCount =
				 * jdbcTemplate.queryForObject(ReceivableAgewiseQueryUtil
				 * .CHECK_PAYER_COMPANY, new Object[]{
				 * agewiseBean.getCustomerCode(),
				 * agewiseBean.getCompany()},Integer.class); if
				 * (agewiseBean.getForeCastingAmt() > 0) { if (payerCount == 0)
				 * { jdbcTemplate.update(ReceivableAgewiseQueryUtil.
				 * INSERT_RECEIVABLE_FORE_CASTING,
				 * agewiseBean.getCustomerCode(), agewiseBean.getCompany(),
				 * agewiseBean.getForeCastingAmt()); } else {
				 * jdbcTemplate.update
				 * (ReceivableAgewiseQueryUtil.UPDATE_RECEIVABLE_FORE_CASTING,
				 * agewiseBean.getForeCastingAmt(),
				 * agewiseBean.getCustomerCode(), agewiseBean.getCompany()); } }
				 * }
				 */
				resultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	private Map<String, Object> getAgeewiseReceivableMonthWise(String todayDate) {

		Map<String, Object> objFinal = new HashMap<>();

		List<Map<String, Object>> dbList = jdbcTemplate.queryForList(ReceivableAgewiseQueryUtil.GET_RECEIVABLE_FORE_CASTING, new Object[] { todayDate });

		for (Map row : dbList) {
			{
				String company = (String) row.get("company_code");
				String payer = (String) row.get("payer_id");
				Double foreCastamt = (Double) row.get("forecast_amt");

				objFinal.put(payer + "~" + company, foreCastamt);

			}
		}

		return objFinal;

	}

	@Override
	public void upload(ArrayList<ReceivableAgewiseBean> agewiseResultBean) {
		ReceivableAgewiseResultBean resultBean = new ReceivableAgewiseResultBean();
		String todayDate = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String createdBy = userDetails.getUserId();
		String actualDate = null;
		// String todayDate = formDate.format(new Date()); // option 2
		if (agewiseResultBean.size() > 0) {
			actualDate = agewiseResultBean.get(0).getFromDate();
			SimpleDateFormat formDate = new SimpleDateFormat("dd/mm/yyyy");
			SimpleDateFormat sdfDestination = new SimpleDateFormat("yyyy-mm-dd");
			// parse the date into another format
			Date date = null;
			try {
				date = formDate.parse(actualDate);
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			// String todayDate = formDate.format(new Date());
			todayDate = sdfDestination.format(date); // option 2
		}
		List<ReceivableAgewiseBean> newList = new ArrayList<>();
		Map<String, Object> dbmap = this.getAgeewiseReceivableMonthWise(actualDate);
		for (ReceivableAgewiseBean agewiseBean : agewiseResultBean) {

			String x = agewiseBean.getCustomerCode() + '~' + agewiseBean.getCompanyCode();
			if (dbmap.containsKey(x)) {
				if ((double) dbmap.get(x) != agewiseBean.getForeCastingAmt()) {

					newList.add(agewiseBean);
					// true
				}
			} else {
				if (agewiseBean.getForeCastingAmt() != 0.0) {
					newList.add(agewiseBean);
				}
			}
		}

		try {
			for (ReceivableAgewiseBean agewiseBean2 : newList) {
				System.out.println("Company Codes upload");
				System.out.println(agewiseBean2.getCompanyCode());
				int payerCount = jdbcTemplate.queryForObject(ReceivableAgewiseQueryUtil.CHECK_PAYER_COMPANY,
						new Object[] { agewiseBean2.getCustomerCode(), agewiseBean2.getCompanyCode() }, Integer.class);
				// int payerCount =
				// jdbcTemplate.queryForObject(ReceivableAgewiseQueryUtil.CHECK_PAYER_COMPANY,
				// new Object[]{ agewiseBean.getCustomerCode(),
				// agewiseBean.getCompanyCode()},Integer.class);

				// if (agewiseBean.getForeCastingAmt() > 0) {
				if (payerCount == 0) {
					if (agewiseBean2.getForeCastingAmt() > 0)
						jdbcTemplate.update(ReceivableAgewiseQueryUtil.INSERT_RECEIVABLE_FORE_CASTING, agewiseBean2.getCustomerCode(), agewiseBean2.getCompanyCode(),
								agewiseBean2.getForeCastingAmt(), createdBy, todayDate, null, null);
				} else {
					jdbcTemplate.update(ReceivableAgewiseQueryUtil.UPDATE_RECEIVABLE_FORE_CASTING, agewiseBean2.getForeCastingAmt(), createdBy, todayDate,
							agewiseBean2.getCustomerCode(), agewiseBean2.getCompanyCode());

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<ReceivableAgewiseBean> getArAgewiseHdrForEntry(ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();

		lReceivableAgewiseHdrList = getReceivableAgewiseHdrFormat3(objReceivableAgewiseBean);
//
//		try {
//			String agentVendorCountry = "";
//
//			if (objReceivableAgewiseBean.isAgent()) {
//
//				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(ReceivableAgewiseQueryUtil.GET_AGENT_VENDOR_COUNTRY, objReceivableAgewiseBean.getUserId());
//
//				for (Map<String, Object> row3 : rows5) {
//
//					if (row3.get("vendor_country_id") != null) {
//						agentVendorCountry = row3.get("vendor_country_id").toString();
//					}
//
//				}
//
//			}
//
//			if (objReceivableAgewiseBean.getFromDate() != null) {
//
//				if (objReceivableAgewiseBean.isAgent()) {
//					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//					String[] userPort = userDetails.getUserPortList();
//					String portList = "";
//					for (int i = 0; i < userPort.length; i++) {
//						portList += "'" + userPort[i] + "',";
//					}
//					if (portList != "") {
//						portList += "''";
//					}
//					System.out.println("Port List==>" + portList);
//
//					String portCompany = jdbcTemplate.queryForObject("select distinct country_id from port_master where port_code in (" + portList + ")", String.class);
//
//					System.out.println("Port Company==>" + portCompany);
//
//					lReceivableAgewiseHdrList = jdbcTemplate.query(ReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_FOR_ENTRY + " and PM.PAYER_COUNTRY_ID = ? ",
//							new Object[] { objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(),
//									objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getCompanyCode(),
//									objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCompanyCode(), portCompany },
//							new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
//
//				} else {
//
//					if (objReceivableAgewiseBean.getPaymentCenter() != null && !objReceivableAgewiseBean.getPaymentCenter().isEmpty()) {
//						System.out.println("paymentcenter" + objReceivableAgewiseBean.getPaymentCenter());
//						lReceivableAgewiseHdrList = jdbcTemplate.query(ReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_FOR_ENTRY + " and PM.payment_center_country = ? ",
//								new Object[] { objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(),
//										objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getCompanyCode(),
//										objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCompanyCode(),
//										objReceivableAgewiseBean.getPaymentCenter() }, new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
//					} else {
//
//						System.out.println("paymentcenter else" + objReceivableAgewiseBean.getPaymentCenter());
//						lReceivableAgewiseHdrList = jdbcTemplate.query(ReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_FOR_ENTRY,
//								new Object[] { objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(),
//										objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getCompanyCode(),
//										objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCompanyCode() },
//								new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
//
//					}
//				}
//			}
//		} catch (DataAccessException e) {
//			//LOGGER.error("Error in Get Receivable Agewise hdr List", e);
//		}
		return lReceivableAgewiseHdrList;
	}
	
	@Override
	public List<ReceivableAgewiseBean> getArAgewiseHdrForEntryProject(ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		
		lReceivableAgewiseHdrList = getReceivableAgewiseHdrFormat3(objReceivableAgewiseBean);

//		try {
//			String agentVendorCountry = "";
//
//			if (objReceivableAgewiseBean.isAgent()) {
//
//				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(ReceivableAgewiseQueryUtil.GET_AGENT_VENDOR_COUNTRY, objReceivableAgewiseBean.getUserId());
//
//				for (Map<String, Object> row3 : rows5) {
//
//					if (row3.get("vendor_country_id") != null) {
//						agentVendorCountry = row3.get("vendor_country_id").toString();
//					}
//
//				}
//
//			}
//
//			if (objReceivableAgewiseBean.getFromDate() != null) {
//
//				if (objReceivableAgewiseBean.isAgent()) {
//					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
//					String[] userPort = userDetails.getUserPortList();
//					String portList = "";
//					for (int i = 0; i < userPort.length; i++) {
//						portList += "'" + userPort[i] + "',";
//					}
//					if (portList != "") {
//						portList += "''";
//					}
//					System.out.println("Port List==>" + portList);
//
//					String portCompany = jdbcTemplate.queryForObject("select distinct country_id from port_master where port_code in (" + portList + ")", String.class);
//
//					System.out.println("Port Company==>" + portCompany);
//
//					lReceivableAgewiseHdrList = jdbcTemplate.query(ReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_FOR_ENTRY + " and PM.PAYER_COUNTRY_ID = ? ",
//							new Object[] { objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(),
//									objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getCompanyCode(),
//									objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCompanyCode(), portCompany },
//							new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
//
//				} else {
//
//					if (objReceivableAgewiseBean.getPaymentCenter() != null && !objReceivableAgewiseBean.getPaymentCenter().isEmpty()) {
//						System.out.println("paymentcenter" + objReceivableAgewiseBean.getPaymentCenter());
//						lReceivableAgewiseHdrList = jdbcTemplate.query(ReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_FOR_ENTRY + " and PM.payment_center_country = ? ",
//								new Object[] { objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(),
//										objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getCompanyCode(),
//										objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCompanyCode(),
//										objReceivableAgewiseBean.getPaymentCenter() }, new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
//					} else {
//
//						System.out.println("paymentcenter else" + objReceivableAgewiseBean.getPaymentCenter());
//						lReceivableAgewiseHdrList = jdbcTemplate.query(ReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_FOR_ENTRY,
//								new Object[] { objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(),
//										objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getCompanyCode(),
//										objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCompanyCode() },
//								new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
//
//					}
//				}
//			}
//		} catch (DataAccessException e) {
//			//LOGGER.error("Error in Get Receivable Agewise hdr List", e);
//		}
		return lReceivableAgewiseHdrList;
	}
	
	
	
	
	@Override
	public List<ReceivableAgewiseBean> getReceivableAgewiseHdrFormat3(ReceivableAgewiseBean objReceivableAgewiseBean) {
		
	List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
	List<ReceivableAgewiseBean> lReceivableAgewiseHdrList1 = new ArrayList<>();

	try {
		// code added
		String agentVendorCountry = "";

		if (objReceivableAgewiseBean.isAgent()) {

			List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(ReceivableAgewiseQueryUtil.GET_AGENT_VENDOR_COUNTRY, objReceivableAgewiseBean.getUserId());

			for (Map<String, Object> row3 : rows5) {

				if (row3.get("vendor_country_id") != null) {
					agentVendorCountry = row3.get("vendor_country_id").toString();
				}

			}

		}
		// code enden

		if (objReceivableAgewiseBean.getFromDate() != null) {
			if (objReceivableAgewiseBean.isAgent()) {

				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String[] userPort = userDetails.getUserPortList();
				String portList = "";
				for (int i = 0; i < userPort.length; i++) {
					portList += "'" + userPort[i] + "',";
				}
				if (portList != "") {
					portList += "''";
				}
				System.out.println("Port List==>" + portList);

				String portCompany = jdbcTemplate.queryForObject("select distinct country_id from port_master where port_code in (" + portList + ")", String.class);

				System.out.println("Port Company==>" + portCompany);
				String isComapany = "COMPANYWISE";
				lReceivableAgewiseHdrList = jdbcTemplate.query(ReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_EXPORT_FORMAT3 + "  where location in (select COUNTRY_name from COUNTRY_MASTER where COUNTRY_ID= ? )",
						
						new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getFromDate(),portCompany },
						
						/*new Object[] { objReceivableAgewiseBean.getToDate(), objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getFromDate(),
								objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getCompanyCode(), portCompany },*/
						new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
			} else {

			
				if (objReceivableAgewiseBean.getPaymentCenter() != null && !objReceivableAgewiseBean.getPaymentCenter().isEmpty()) {
					System.out.println("paymentcenter" + objReceivableAgewiseBean.getPaymentCenter());
					String isComapany = "PAYMENTCENTERWISE";
					lReceivableAgewiseHdrList = jdbcTemplate.query(
							ReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_EXPORT_FORMAT3 + " where location in (select COUNTRY_name from COUNTRY_MASTER where COUNTRY_ID= ? )",
							new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getFromDate(),
									objReceivableAgewiseBean.getPaymentCenter() }, new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
					System.out.println(lReceivableAgewiseHdrList);

				} else {
					String isComapany = "COMPANYWISE";
					System.out.println("paymentcenter else" + objReceivableAgewiseBean.getPaymentCenter());
					lReceivableAgewiseHdrList = jdbcTemplate.query(ReceivableAgewiseQueryUtil.GET_RECEIVABLE_AGEWISE_EXPORT_FORMAT3,
							new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getFromDate() },
							new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));

				}
			}

		}
	} catch (DataAccessException e) {
		//LOGGER.error("Error in Get Receivable Agewise hdr List", e);
	}
	return lReceivableAgewiseHdrList;
}
	@Override
	public List<ReceivableAgewiseBean> getReceivableAgewiseHdrPayerAdrian(ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		try {
			String sDynamicQuery = "", isComapany = "";
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			if (objReceivableAgewiseBean.getCompanyCode() != null && objReceivableAgewiseBean.getCompanyCode().trim() != "") {
				isComapany = "COMPANYWISE";
				sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_ADRIAN;
//				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
//						new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCustomerCode(), objReceivableAgewiseBean.getPayerCode(),
//								objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate() }, new BeanPropertyRowMapper<>(
//								ReceivableAgewiseBean.class));
				
				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
						new Object[] { objReceivableAgewiseBean.getToDate() }, new BeanPropertyRowMapper<>(
								ReceivableAgewiseBean.class));
			} else {
				isComapany = "PAYMENTCENTERWISE";
				sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_ADRIAN;
				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
						new Object[] {objReceivableAgewiseBean.getToDate() },
						new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
			}

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userDetails.getUserPortList();
		

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Receivable Agewise hdr List", e);
		}
		return lReceivableAgewiseHdrList;
	}
	
	@Override
	public List<ReceivableAgewiseBean> getReceivableAgewiseHdrPayertrade(ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		try {
			String sDynamicQuery = "", isComapany = "";
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			if (objReceivableAgewiseBean.getCompanyCode() != null && objReceivableAgewiseBean.getCompanyCode().trim() != "") {
				isComapany = "COMPANYWISE";
				sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_ADRIAN_TARDE;
//				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
//						new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), objReceivableAgewiseBean.getCustomerCode(), objReceivableAgewiseBean.getPayerCode(),
//								objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate() }, new BeanPropertyRowMapper<>(
//								ReceivableAgewiseBean.class));
				
				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
						new Object[] { "10080001",objReceivableAgewiseBean.getCompanyCode(),objReceivableAgewiseBean.getFromDate(),objReceivableAgewiseBean.getToDate() }, new BeanPropertyRowMapper<>(
								ReceivableAgewiseBean.class));
			} else {
				isComapany = "PAYMENTCENTERWISE";
				sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_AGEWISE_ADRIAN_TARDE;
				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
						new Object[] { "10080001",objReceivableAgewiseBean.getCompanyCode(),objReceivableAgewiseBean.getFromDate(),objReceivableAgewiseBean.getToDate() }, new BeanPropertyRowMapper<>(
								ReceivableAgewiseBean.class));
			}

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userDetails.getUserPortList();
		

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Receivable Agewise hdr List", e);
		}
		return lReceivableAgewiseHdrList;
	}
	

	@Override
	public List<ReceivableAgewiseBean> getConsolidatedCustomerOutstandAgewiseList(ReceivableAgewiseBean objReceivableAgewiseBean) {
		List<ReceivableAgewiseBean> lReceivableAgewiseHdrList = new ArrayList<>();
		Connection connection=null;
		try {
		
			String deletepaphostempData = " delete from payer_group_invoice_paphos ";
			jdbcTemplate.update(deletepaphostempData);
			
			String w_start_date="",w_end_date="", company="",country="";
			List<Map<String, Object>>  rows = jdbcTemplate.queryForList(ReceivableAgewiseQueryUtil.getWeekData, new Object[] {});
			for (Map row : rows) {
				w_start_date =  String.valueOf(row.get("w_start_date")) ;
				w_end_date =  String.valueOf(row.get("w_end_date")) ;
			}
			if("".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objReceivableAgewiseBean.getCompanyCode()))) {
				company="C0001";
			}else {
				company=objReceivableAgewiseBean.getCompanyCode();
			}
			
			if("C0000".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(objReceivableAgewiseBean.getCountryCode()))) {
				country="";
			}else {
				country=objReceivableAgewiseBean.getCountryCode();
			}
			
			// paphos Data
		/*	try {
				
				try {
			Class.forName("org.postgresql.Driver");
			connection = DriverManager.getConnection("jdbc:postgresql://91.75.72.212:5432/NASIR_TEST", "postgres","IWS@Paragon$321");
				}catch (Exception e) {
					e.printStackTrace();
				}

			String sql = "delete from payer_collection_amt_temp ";
	    	PreparedStatement psss=connection.prepareStatement(sql);
	    	psss.executeUpdate();
	    	psss.close();
	    	
			String insertpaphostempData = " insert into  payer_collection_amt_temp   " + 
					"      with  PM as ( " + 
					"        select * from payer_master where payer_code not in (select payer_code from payer_group_detail_master) " + 
					"        ) " + 
					"        ,payer_group_data as ( " + 
					"            select * from ( " + 
					"            select  a.payer_group_id::text  payer_group_id, payer_group_name  payer_group_name ,acct_head_code ,payer_name  " + 
					"            from payer_master c   join payer_group_detail_master b using(payer_code)   join  payer_group_master a using(payer_group_id)  order by a.payer_group_id " + 
					"            )t where not null_or_empty(acct_head_code)   " + 
					"            union " + 
					"            select acct_head_code,payer_name,acct_head_code,payer_name from PM " + 
					"        ) " + 
					"        ,VESSELINFO as ( " + 
					"                select a.invoice_no,c.vessel_name, b.voyage from singleinvoice_hdr a, singleinvoice_bl_dtl b, vessel_master c where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no  " + 
					"                UNION  " + 
					"                select invoice_no,vessel as vessel_name,VOYAGE_CODE as voyage  from GENERALINVOICE_HDR  " + 
					"                UNION  " + 
					"                select transaction_no, '' as vessel,Voyage from transactions_in_old  " + 
					"                Union  " + 
					"                select invoice_no, vessel AS vessel_name, VOYAGE AS voyage  from phc_invoice_bl_dtl  " + 
					"            ) " + 
					"            , X as ( " + 
					"                select INVOICE_NO, INVOICE_DT, BC_AMOUNT INVAMT,TC_AMOUNT as tcAmount,MLO,VESSEL,VOYAGE_CODE,POL,POD,GI_COMPANY_CODE COMPANY, '' as sailingDate,SECTOR as service from GENERALINVOICE_HDR  " + 
					"                union  " + 
					"                select SIH.INVOICE_NO, SIH.INVOICE_DT, SIH.TOTAL,SIH.AMTTOTAL,SIH.AGENT as MLO,SBL.VESSEL as VESSEL,SBL.VOYAGE as VOYAGE , BLH.POL as POL,BLH.POD as POD,SI_COMPANY_CODE, " + 
					"                TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service from SINGLEINVOICE_HDR SIH LEFT JOIN SINGLEINVOICE_BL_DTL SBL ON SBL.INVOICE_NO =SIH.INVOICE_NO  " + 
					"                LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =SBL.BL_NO LEFT JOIN VOYAGE ON SBL.VOYAGE = VOYAGE_ID LEFT JOIN LOADING_SUMMARY LS  " + 
					"                ON (BLH.POL = LS.POL AND BLH.POD =LS.POD AND SBL.VOYAGE=LS.VOYAGE_ID AND BLH.LOADING_NO =LS.LOADING_ID )  " + 
					"                union  " + 
					"                select INVOICE_NO, INVOICE_DT, TOTAL,AMTTOTAL,PAYER as MLO ,'' as VESSEL,'' as VOYAGE ,'' as POL,'' as POD,'' as COMPANY, '' as sailingDate,'' as service from PHC_INVOICE_HDR  " + 
					"                union  " + 
					"                select CREDITNOTE_NO as INVOICE_NO, CREDITNOTE_DATE as INVOICE_DT, - BC_AMOUNT,-TC_AMOUNT,CREDITNOTE_ACCOUNT_HEAD as MLO, vessel_name  AS VESSEL,voyage AS VOYAGE ,'' as POL,'' as POD, " + 
					"                COMPANY_CODE as COMPANY,'' as sailingDate,'' as service from CREDITNOTE_HDR LEFT JOIN VESSELINFO ON VESSELINFO.INVOICE_NO=CREDITNOTE_INVOICE_NO  " + 
					"                union  " + 
					"                select DEBITNOTE_NO as INVOICE_NO, DEBITNOTE_DATE as INVOICE_DT,  BC_AMOUNT,TC_AMOUNT,DEBITNOTE_ACCOUNT_HEAD as MLO, vessel_name  AS VESSEL,voyage AS VOYAGE ,'' as POL,'' as POD, " + 
					"                COMPANY_CODE as COMPANY,'' as sailingDate,'' as service from DEBITNOTE_HDR LEFT JOIN VESSELINFO ON VESSELINFO.INVOICE_NO=DEBITNOTE_INVOICE_NO  " + 
					"                union  " + 
					"                select TRANSACTION_NO,TRANSACTION_DT,BC_AMOUNT,TC_AMOUNT,NEW_PAYER_CODE,'' as VESSEL,VOYAGE ,POL, POD , COMPANY_CODE as COMPANY,TO_CHAR(SAILING_DATE,'DD-MM-YYYY') as sailingDate, " + 
					"                SECTOR as service  from TRANSACTIONS_IN_OLD  " + 
					"                UNION  " + 
					"                select CBD.Voucher_NO,CBH.VOUCHER_DT,-CBD.BC_AMOUNT,-CBD.TC_AMOUNT,CBD.SUB_ACCOUNT_CODE,'' as VESSEL,'' as VOYAGE,'' as POL, '' as POD,COMPANY,'' as sailingdate,sector_id  " + 
					"                from CASHBANK_RECEIPT_DTL CBD LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.Voucher_NO = CBD.Voucher_NO where CBD.SUB_ACCOUNT_CODE is not null and CBD.ACCT_HEAD='20020002' " + 
					"                UNION  " + 
					"                select PH.INVOICE_NO, PH.INVOICE_DT, PH.TOTAL,PH.AMTTOTAL,PH.PAYER as MLO,PHCBL.VESSEL as VESSEL,PHCBL.VOYAGE as VOYAGE , BLH.POL as POL,BLH.POD as POD,PHC_COMPANY_CODE, " + 
					"                TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service from PHC_INVOICE_HDR PH LEFT JOIN PHC_INVOICE_BL_DTL PHCBL ON PHCBL.INVOICE_NO =PH.INVOICE_NO " + 
					"                LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =PHCBL.BL_NO LEFT JOIN VOYAGE ON PHCBL.VOYAGE = VOYAGE_ID LEFT JOIN LOADING_SUMMARY LS ON  " + 
					"                (BLH.POL = LS.POL AND BLH.POD =LS.POD AND PHCBL.VOYAGE=LS.VOYAGE_ID AND BLH.LOADING_NO =LS.LOADING_ID )  " + 
					"                UNION  " + 
					"                SELECT INVOICE_NO,INVOICE_DT,0.0 as BC_TOTAL,0.0 as TC_TOTAL,'' as MLO,'' as VESSEL,'' as VOYAGE , '' as POL,'' as POD,COMPANY_CODE,'' as sailingDate,'' as service   " + 
					"                FROM OLD_SIN_INV_ALLOCATED_IN_NEW " + 
					"            )  " + 
					"            select payer_group_id,ACCT_HEAD as payerCode,PM.PAYER_NAME as payerName,sum(CB_RECEIPT_INVOICE_DTL.RCD_AMT_USD) as usdAmt  " + 
					"            from CB_RECEIPT_INVOICE_DTL LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = ACCT_HEAD LEFT JOIN CASHBANK_RECEIPT_HDR CBR ON CBR.VOUCHER_NO =CB_RECEIPT_INVOICE_DTL.RECEIPT_VOUCHER_NO  " + 
					"            LEFT JOIN EMPLOYEE_MASTER EM ON CBR.CREATED_BY = EM.EMP_ID LEFT JOIN X ON X.INVOICE_NO = CB_RECEIPT_INVOICE_DTL.INVOICE  " + 
					"            left join payer_group_data pgd on pgd.acct_head_code= ACCT_HEAD " + 
					"            WHERE X.COMPANY ='C0001' AND  CBR.VOUCHER_DT  >= to_date('"+w_start_date+"','DD/MM/YYYY')  "
							+ "AND CBR.VOUCHER_DT  <= to_date('"+w_end_date+"','DD/MM/YYYY')    " + 
					"            group by payerCode,payerName,payer_group_id   order by payerCode  ";
			PreparedStatement psl1=connection.prepareStatement(insertpaphostempData);
			psl1.execute();
			psl1.close();
				
String	sDynamicQuery1 =" select payergroupcode,payergroupname, balanceamount balanceAmount,netamount,grossamount,friamount,days0to30,days30to45,"
+ " days45to60,days60andabove,days90andabove,days100andabove,  countryname,coalesce(collectedamount,0) collectedamount from  "
+ " vw_soa_consolidated_payer_group_outstanding('"+"COMPANYWISE"+"','"+"C0001"+"','"+country+"','','', '"+objReceivableAgewiseBean.getFromDate()+"','"+objReceivableAgewiseBean.getToDate()+"' ) order by balanceAmount desc " ;
 System.out.println("sDynamicQuery1 :"+sDynamicQuery1);
PreparedStatement psiws=connection.prepareStatement(sDynamicQuery1);
ResultSet rsiws = psiws.executeQuery();
int i=0;
String insertquery=" insert into payer_group_invoice_paphos (payergroupcode, payergroupname, countryname, balanceamount, netamount, grossamount, friamount, days0to30, days30to45, days45to60, days60andabove, days90andabove, days100andabove, collectedamount)  values(?,?,?,?,?,?,?,?,?,?,?,?,?,?)" ;
while (rsiws.next()) {
	
	  i = jdbcTemplate.update(insertquery, new Object[] {rsiws.getString("payergroupcode"),
			rsiws.getString("payergroupname"), rsiws.getString("countryname"),rsiws.getDouble("balanceamount"),
			rsiws.getDouble("netamount"), rsiws.getDouble("grossamount"), rsiws.getDouble("friamount"),
			rsiws.getDouble("days0to30"),rsiws.getDouble("days30to45"), rsiws.getDouble("days45to60"),
			rsiws.getDouble("days60andabove"), rsiws.getDouble("days90andabove"), rsiws.getDouble("days100andabove"), rsiws.getDouble("collectedamount") });
 
	System.out.println(i+" records inserted");  
	   
}
rsiws.close();
psiws.close();
			}catch (Exception e) {
				e.printStackTrace();
			}finally {
				connection.close();
			}
			
		 // paphos Data End
		 */	
			// MARSALINER Data Start
			
			String deletetempData = " delete from payer_collection_amt_temp ";
			jdbcTemplate.update(deletetempData);
			
			
			String inserttempData = " insert into  payer_collection_amt_temp   " + 
					"      with  PM as ( " + 
					"        select * from payer_master where payer_code not in (select payer_code from payer_group_detail_master) " + 
					"        ) " + 
					"        ,payer_group_data as ( " + 
					"            select * from ( " + 
					"            select  a.payer_group_id::text  payer_group_id, payer_group_name  payer_group_name ,acct_head_code ,payer_name  " + 
					"            from payer_master c   join payer_group_detail_master b using(payer_code)   join  payer_group_master a using(payer_group_id)  order by a.payer_group_id " + 
					"            )t where not null_or_empty(acct_head_code)   " + 
					"            union " + 
					"            select acct_head_code,payer_name,acct_head_code,payer_name from PM " + 
					"        ) " + 
					"        ,VESSELINFO as ( " + 
					"                select a.invoice_no,c.vessel_name, b.voyage from singleinvoice_hdr a, singleinvoice_bl_dtl b, vessel_master c where b.vessel = c.vessel_code and a.invoice_no = b.invoice_no  " + 
					"                UNION  " + 
					"                select invoice_no,vessel as vessel_name,VOYAGE_CODE as voyage  from GENERALINVOICE_HDR  " + 
					"                UNION  " + 
					"                select transaction_no, '' as vessel,Voyage from transactions_in_old  " + 
					"                Union  " + 
					"                select invoice_no, vessel AS vessel_name, VOYAGE AS voyage  from phc_invoice_bl_dtl  " + 
					"            ) " + 
					"            , X as ( " + 
					"                select INVOICE_NO, INVOICE_DT, BC_AMOUNT INVAMT,TC_AMOUNT as tcAmount,MLO,VESSEL,VOYAGE_CODE,POL,POD,GI_COMPANY_CODE COMPANY, '' as sailingDate,SECTOR as service from GENERALINVOICE_HDR  " + 
					"                union  " + 
					"                select SIH.INVOICE_NO, SIH.INVOICE_DT, SIH.TOTAL,SIH.AMTTOTAL,SIH.AGENT as MLO,SBL.VESSEL as VESSEL,SBL.VOYAGE as VOYAGE , BLH.POL as POL,BLH.POD as POD,SI_COMPANY_CODE, " + 
					"                TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service from SINGLEINVOICE_HDR SIH LEFT JOIN SINGLEINVOICE_BL_DTL SBL ON SBL.INVOICE_NO =SIH.INVOICE_NO  " + 
					"                LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =SBL.BL_NO LEFT JOIN VOYAGE ON SBL.VOYAGE = VOYAGE_ID LEFT JOIN LOADING_SUMMARY LS  " + 
					"                ON (BLH.POL = LS.POL AND BLH.POD =LS.POD AND SBL.VOYAGE=LS.VOYAGE_ID AND BLH.LOADING_NO =LS.LOADING_ID )  " + 
					"                union  " + 
					"                select INVOICE_NO, INVOICE_DT, TOTAL,AMTTOTAL,PAYER as MLO ,'' as VESSEL,'' as VOYAGE ,'' as POL,'' as POD,'' as COMPANY, '' as sailingDate,'' as service from PHC_INVOICE_HDR  " + 
					"                union  " + 
					"                select CREDITNOTE_NO as INVOICE_NO, CREDITNOTE_DATE as INVOICE_DT, - BC_AMOUNT,-TC_AMOUNT,CREDITNOTE_ACCOUNT_HEAD as MLO, vessel_name  AS VESSEL,voyage AS VOYAGE ,'' as POL,'' as POD, " + 
					"                COMPANY_CODE as COMPANY,'' as sailingDate,'' as service from CREDITNOTE_HDR LEFT JOIN VESSELINFO ON VESSELINFO.INVOICE_NO=CREDITNOTE_INVOICE_NO  " + 
					"                union  " + 
					"                select DEBITNOTE_NO as INVOICE_NO, DEBITNOTE_DATE as INVOICE_DT,  BC_AMOUNT,TC_AMOUNT,DEBITNOTE_ACCOUNT_HEAD as MLO, vessel_name  AS VESSEL,voyage AS VOYAGE ,'' as POL,'' as POD, " + 
					"                COMPANY_CODE as COMPANY,'' as sailingDate,'' as service from DEBITNOTE_HDR LEFT JOIN VESSELINFO ON VESSELINFO.INVOICE_NO=DEBITNOTE_INVOICE_NO  " + 
					"                union  " + 
					"                select TRANSACTION_NO,TRANSACTION_DT,BC_AMOUNT,TC_AMOUNT,NEW_PAYER_CODE,'' as VESSEL,VOYAGE ,POL, POD , COMPANY_CODE as COMPANY,TO_CHAR(SAILING_DATE,'DD-MM-YYYY') as sailingDate, " + 
					"                SECTOR as service  from TRANSACTIONS_IN_OLD  " + 
					"                UNION  " + 
					"                select CBD.Voucher_NO,CBH.VOUCHER_DT,-CBD.BC_AMOUNT,-CBD.TC_AMOUNT,CBD.SUB_ACCOUNT_CODE,'' as VESSEL,'' as VOYAGE,'' as POL, '' as POD,COMPANY,'' as sailingdate,sector_id  " + 
					"                from CASHBANK_RECEIPT_DTL CBD LEFT JOIN CASHBANK_RECEIPT_HDR CBH ON CBH.Voucher_NO = CBD.Voucher_NO where CBD.SUB_ACCOUNT_CODE is not null and CBD.ACCT_HEAD='20020002' " + 
					"                UNION  " + 
					"                select PH.INVOICE_NO, PH.INVOICE_DT, PH.TOTAL,PH.AMTTOTAL,PH.PAYER as MLO,PHCBL.VESSEL as VESSEL,PHCBL.VOYAGE as VOYAGE , BLH.POL as POL,BLH.POD as POD,PHC_COMPANY_CODE, " + 
					"                TO_CHAR(LS.SAILING_DT,'DD-MM-YYYY') as sailingDate,SECTOR_ID as service from PHC_INVOICE_HDR PH LEFT JOIN PHC_INVOICE_BL_DTL PHCBL ON PHCBL.INVOICE_NO =PH.INVOICE_NO " + 
					"                LEFT JOIN BILL_OF_LADING_HDR BLH ON  BLH.BL_NO =PHCBL.BL_NO LEFT JOIN VOYAGE ON PHCBL.VOYAGE = VOYAGE_ID LEFT JOIN LOADING_SUMMARY LS ON  " + 
					"                (BLH.POL = LS.POL AND BLH.POD =LS.POD AND PHCBL.VOYAGE=LS.VOYAGE_ID AND BLH.LOADING_NO =LS.LOADING_ID )  " + 
					"                UNION  " + 
					"                SELECT INVOICE_NO,INVOICE_DT,0.0 as BC_TOTAL,0.0 as TC_TOTAL,'' as MLO,'' as VESSEL,'' as VOYAGE , '' as POL,'' as POD,COMPANY_CODE,'' as sailingDate,'' as service   " + 
					"                FROM OLD_SIN_INV_ALLOCATED_IN_NEW " + 
					"            )  " + 
					"            select payer_group_id,ACCT_HEAD as payerCode,PM.PAYER_NAME as payerName,sum(CB_RECEIPT_INVOICE_DTL.RCD_AMT_USD) as usdAmt  " + 
					"            from CB_RECEIPT_INVOICE_DTL LEFT JOIN PAYER_MASTER PM ON PM.ACCT_HEAD_CODE = ACCT_HEAD LEFT JOIN CASHBANK_RECEIPT_HDR CBR ON CBR.VOUCHER_NO =CB_RECEIPT_INVOICE_DTL.RECEIPT_VOUCHER_NO  " + 
					"            LEFT JOIN EMPLOYEE_MASTER EM ON CBR.CREATED_BY = EM.EMP_ID LEFT JOIN X ON X.INVOICE_NO = CB_RECEIPT_INVOICE_DTL.INVOICE  " + 
					"            left join payer_group_data pgd on pgd.acct_head_code= ACCT_HEAD " + 
					"            WHERE X.COMPANY in  ( select trim(cc) cc from unnest(string_to_array('"+company+"', ',')) cc)  AND  CBR.VOUCHER_DT  >= to_date('"+w_start_date+"','DD/MM/YYYY')  "
							+ "AND CBR.VOUCHER_DT  <= to_date('"+w_end_date+"','DD/MM/YYYY')    " + 
					"            group by payerCode,payerName,payer_group_id   order by payerCode  ";
			
			jdbcTemplate.update(inserttempData);
			
		
			String sDynamicQuery = "", isComapany = "";
			int limit=20;
			
			if(objReceivableAgewiseBean.getLimit() == null) {
				limit = 20;
			}else {
				limit =  objReceivableAgewiseBean.getLimit()  ;
			}
			if (objReceivableAgewiseBean.getCompanyCode() != null && objReceivableAgewiseBean.getCompanyCode().trim() != "") {
				isComapany = "COMPANYWISE";
				 
					sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_PayerGroup_AGEWISE_Customer1 ;
				 
				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
						new Object[] { isComapany, objReceivableAgewiseBean.getCompanyCode(), country, "", "",
								objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate(),limit }, new BeanPropertyRowMapper<>(
								ReceivableAgewiseBean.class));
			} else {
				isComapany = "PAYMENTCENTERWISE";
				 
					sDynamicQuery = ReceivableAgewiseQueryUtil.CONSOLIDATED_PayerGroup_AGEWISE_Customer1 ;
				 
				lReceivableAgewiseHdrList = jdbcTemplate.query(sDynamicQuery,
						new Object[] { isComapany, objReceivableAgewiseBean.getPaymentCenter(),country, "","", objReceivableAgewiseBean.getFromDate(), objReceivableAgewiseBean.getToDate(),limit },
						new BeanPropertyRowMapper<>(ReceivableAgewiseBean.class));
			}

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userDetails.getUserPortList();
			 
		} catch  (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				ReceivableAgewiseBean beanLog = new ReceivableAgewiseBean();
				auditLogDao.auditLogForInsertList(beanLog,"F3645","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return lReceivableAgewiseHdrList;
	}

	@Override
	public ReceivableAgewiseResultBean getPayerSoaBreakup(ReceivableAgewiseBean bean) {
		ReceivableAgewiseResultBean result = new ReceivableAgewiseResultBean();
		try {
			// Transaction line items: invoices (LEFT) and receipts (RIGHT)
			List<Map<String, Object>> soaRows = jdbcTemplate.queryForList(
				"SELECT * FROM fn_payer_soa_breakup(?, to_date(?,'DD/MM/YYYY'), ?)",
				new Object[] { bean.getPayerCode(), bean.getFromDate(), bean.getCompanyCode() }
			);
			List<ReceivableAgewiseBean> soaList = new ArrayList<>();
			for (Map<String, Object> row : soaRows) {
				ReceivableAgewiseBean b = new ReceivableAgewiseBean();
				b.setInvoiceNo        (row.get("invoice_no")         != null ? row.get("invoice_no").toString()         : "");
				b.setInvoiceDate      (row.get("invoice_date")       != null ? row.get("invoice_date").toString()       : "");
				b.setInvoiceAmt       (toDouble(row.get("amount")));
				b.setVessel           (row.get("vessel")             != null ? row.get("vessel").toString()             : "");
				b.setVoyage           (row.get("voyage")             != null ? row.get("voyage").toString()             : "");
				b.setPol              (row.get("pol")                != null ? row.get("pol").toString()                : "");
				b.setPod              (row.get("pod")                != null ? row.get("pod").toString()                : "");
				b.setSailingDate      (row.get("sailing_date")       != null ? row.get("sailing_date").toString()       : "");
				b.setBalance          (toDouble(row.get("balance")));
				b.setReceiptVoucherNo (row.get("receipt_voucher_no") != null ? row.get("receipt_voucher_no").toString() : "");
				b.setReceiptDate      (row.get("receipt_date")       != null ? row.get("receipt_date").toString()       : "");
				b.setDescription      (row.get("description")        != null ? row.get("description").toString()        : "");
				b.setChequeNo         (row.get("cheque_no")          != null ? row.get("cheque_no").toString()          : "");
				b.setReceiptAmt       (toDouble(row.get("receipt_amt")));
				soaList.add(b);
			}
			result.setPayerSoaList(soaList);

			// Ageing summary bucket row
			List<Map<String, Object>> ageRows = jdbcTemplate.queryForList(
				"SELECT * FROM fn_payer_ageing_summary(?, to_date(?,'DD/MM/YYYY'), ?)",
				new Object[] { bean.getPayerCode(), bean.getFromDate(), bean.getCompanyCode() }
			);
			List<ReceivableAgewiseBean> ageList = new ArrayList<>();
			for (Map<String, Object> row : ageRows) {
				ReceivableAgewiseBean b = new ReceivableAgewiseBean();
				b.setDays0to15  (toDouble(row.get("days0to15")));
				b.setDays16to30 (toDouble(row.get("days16to30")));
				b.setDays31to45 (toDouble(row.get("days31to45")));
				b.setDays46to60 (toDouble(row.get("days46to60")));
				b.setAbove60     (toDouble(row.get("above60")));
				b.setAbove90     (toDouble(row.get("above90")));
				b.setAbove100    (toDouble(row.get("above100")));
				b.setAbove120    (toDouble(row.get("above120")));
				b.setAbove180    (toDouble(row.get("above180")));
				b.setUnAdjusted  (toDouble(row.get("unadjusted")));
				b.setTotalAmount (toDouble(row.get("total_amount")));
				ageList.add(b);
			}
			result.setAgeingList(ageList);
			result.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			result.setSuccess(false);
		}
		return result;
	}

	private double toDouble(Object val) {
		if (val == null) return 0d;
		try { return Double.parseDouble(val.toString()); }
		catch (NumberFormatException e) { return 0d; }
	}

}
