package com.feedertech.reports.finance.profitandloss;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;

@Repository
public class ProfitAndLossDAOImpl implements ProfitAndLossDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ProfitAndLossDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<SelectivityBean> getCompanyList() {
		List<SelectivityBean> lCompanyList = new ArrayList<>();
		try {

			lCompanyList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_COMPANY_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (DataAccessException e) {

		}
		return lCompanyList;
	}

	@Override
	public List<ProfitAndLossBean> generatePLReport(ProfitAndLossBean objProfitAndLossBean) {
		List<ProfitAndLossBean> lPLHdrList = new ArrayList<>();
		try {
			String companyList = objProfitAndLossBean.getCompany();
			//if(objProfitAndLossBean.getCompany() == "C0029" || objProfitAndLossBean.getCompany() == "C0033")
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033")))
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033"))
				lPLHdrList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_PL_HDR_C0017, new Object[] { (objProfitAndLossBean.getFromDate()), (objProfitAndLossBean.getToDate()), objProfitAndLossBean.getCompany() }, new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
			else
				lPLHdrList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_PL_HDR, new Object[] { (objProfitAndLossBean.getFromDate()), (objProfitAndLossBean.getToDate()), objProfitAndLossBean.getCompany() }, new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
			
			try {
				ProfitAndLossBean beanLog = new ProfitAndLossBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0020","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {

		}
		return lPLHdrList;
	}

	@Override
	public List<ProfitAndLossBean> generatePLReportDtl(ProfitAndLossBean objProfitAndLossBean) {
		List<ProfitAndLossBean> lPLDtlList = new ArrayList<>();
		try {
			String companyList = objProfitAndLossBean.getCompany(); 
			//if(objProfitAndLossBean.getCompany() == "C0029" || objProfitAndLossBean.getCompany() == "C0033")
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033")))
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033"))
				lPLDtlList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_PL_DTL_C0017, new Object[] { (objProfitAndLossBean.getFromDate()), (objProfitAndLossBean.getToDate()), objProfitAndLossBean.getCompany(), objProfitAndLossBean.getGroupHeadCode() }, new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
			else
				lPLDtlList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_PL_DTL, new Object[] { (objProfitAndLossBean.getFromDate()), (objProfitAndLossBean.getToDate()), objProfitAndLossBean.getCompany(), objProfitAndLossBean.getGroupHeadCode() }, new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
		} catch (DataAccessException e) {

		}
		return lPLDtlList;
	}

	@Override
	public List<ProfitAndLossBean> generatePLReportAHDtl(ProfitAndLossBean objProfitAndLossBean) {
		List<ProfitAndLossBean> lPLAHDtlList = new ArrayList<>();
		try {
			String companyList = objProfitAndLossBean.getCompany();
			//if(objProfitAndLossBean.getCompany() == "C0029" || objProfitAndLossBean.getCompany() == "C0033")
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033")))
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033"))
				lPLAHDtlList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_PLAH_DTL_C0017, new Object[] { (objProfitAndLossBean.getFromDate()), (objProfitAndLossBean.getToDate()), objProfitAndLossBean.getCompany(), objProfitAndLossBean.getGroupHeadCode() }, new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
			else
				lPLAHDtlList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_PLAH_DTL, new Object[] { (objProfitAndLossBean.getFromDate()), (objProfitAndLossBean.getToDate()), objProfitAndLossBean.getCompany(), objProfitAndLossBean.getGroupHeadCode() }, new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
		} catch (DataAccessException e) {

		}
		return lPLAHDtlList;
	}

	@Override
	public Map<String , ProfitAndLossBean> getProfitLossReportList(ProfitAndLossBean objProfitAndLossBean) {
		Map<String , ProfitAndLossBean> hmSgList = new HashMap<>();
		try {
			List<ProfitAndLossBean> lProfitLossSGlist = new ArrayList<>();
			String sDynamicQuery =null;
			
			
			String[] lCompany= objProfitAndLossBean.getCompany().split(",");
			List<String> lCompanyList = Arrays.asList(lCompany);
			String compCode = "";
			for (int i = 0; i < lCompanyList.size();i++) {
				if(compCode==""){
					compCode="'"+lCompanyList.get(i)+"'";
				}					
				else{
					compCode+=","+"'"+lCompanyList.get(i)+"'";
				}
			}
			
			//if(compCode.replaceAll("'", "").equals("C0029") || compCode.replaceAll("'", "").equals("C0033")){
			if(compCode.replaceAll("'", "").equals("C0029") || compCode.replaceAll("'", "").equals("C0033") || compCode.replaceAll("'", "").equals("C0029,C0033") ){
				sDynamicQuery = ProfitAndLossQueryUtil.GET_PROFIT_LOSS_EXCEL_HDR_C0017;
				sDynamicQuery +="and  trim(gl.company_code) in ("+ compCode +")  and particulars not in (select distinct particulars from general_ledger where  upper(narration) like '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' and " 
						+ " trim(company_code) in ("+ compCode +") and ledger_dt::date = TO_DATE ('"+ objProfitAndLossBean.getToDate() +"', 'DD/MM/YYYY'))";
				sDynamicQuery += "group by sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(local_debit,0.0))-sum(coalesce(local_credit,0.0)),0.0)) != 0 order by sub_group_code";
			}
			
//			else{
//				sDynamicQuery +="and  trim(gl.company_code) in ("+ compCode +")";
//				sDynamicQuery += "group by sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(debit,0.0))-sum(coalesce(credit,0.0)),0.0))  != 0 order by sub_group_code";
//			}
			
			else{
				sDynamicQuery = ProfitAndLossQueryUtil.GET_PROFIT_LOSS_EXCEL_HDR;
				sDynamicQuery +="and  trim(gl.company_code) in ("+ compCode +")  and particulars not in (select distinct particulars from general_ledger where  upper(narration) like '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' and " 
						+ " trim(company_code) in ("+ compCode +") and ledger_dt::date = TO_DATE ('"+ objProfitAndLossBean.getToDate() +"', 'DD/MM/YYYY'))";
			 	sDynamicQuery += "group by sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(debit,0.0))-sum(coalesce(credit,0.0)),0.0))  != 0 order by sub_group_code";
			}
			System.out.println("P&L QUERY**"+sDynamicQuery);

			lProfitLossSGlist = jdbcTemplate.query(sDynamicQuery, new Object[] { 
					objProfitAndLossBean.getFromDate(),objProfitAndLossBean.getToDate() }, 
					new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
			
			Set<String> sgSet = new HashSet<>();
			
			for(ProfitAndLossBean objBean :lProfitLossSGlist){
				sgSet.add(objBean.getSubGroupCode());
			}

			Set<String> treeSet = new TreeSet<>(new HashSet());
			treeSet.addAll(sgSet);
			
			/*for(String sgCode : treeSet){
				ProfitAndLossBean objFinalProfitAndLossBean = new ProfitAndLossBean();
				List<ProfitAndLossBean> seperatedList = new ArrayList<>();
				double dGroupAmount=0.0;
				for(ProfitAndLossBean objBean :lProfitLossSGlist){
					if(sgCode.trim().equals(objBean.getSubGroupCode().trim())){
						seperatedList.add(objBean);
						dGroupAmount +=objBean.getAmount();
					}
				}
				objFinalProfitAndLossBean.setlAccountHeadLevelList(seperatedList);
				objFinalProfitAndLossBean.setGroupAmount(dGroupAmount);
				objFinalProfitAndLossBean.setSubGroupCode(sgCode);
				hmSgList.put(sgCode, objFinalProfitAndLossBean);
			}*/
			System.out.println("compCode - " +compCode);
			//if(compCode.replaceAll("'", "").equals("C0029") || compCode.replaceAll("'", "").equals("C0033")){
			if(compCode.replaceAll("'", "").equals("C0029") || compCode.replaceAll("'", "").equals("C0033") || compCode.replaceAll("'", "").equals("C0029,C0033") ){
				for(String sgCode : treeSet){
					ProfitAndLossBean objFinalProfitAndLossBean = new ProfitAndLossBean();
					List<ProfitAndLossBean> seperatedList = new ArrayList<>();
					double dGroupAmount1=0.0, dGroupAmount=0.0;
					for(ProfitAndLossBean objBean :lProfitLossSGlist){
						if(sgCode.trim().equals(objBean.getSubGroupCode().trim())){
							seperatedList.add(objBean);
							dGroupAmount +=objBean.getAmount();
							dGroupAmount1 +=objBean.getAmount1();
						}
					}
					objFinalProfitAndLossBean.setlAccountHeadLevelList(seperatedList);
					objFinalProfitAndLossBean.setGroupAmount(dGroupAmount);
					objFinalProfitAndLossBean.setGroupAmount1(dGroupAmount1);
					objFinalProfitAndLossBean.setSubGroupCode(sgCode);
					hmSgList.put(sgCode, objFinalProfitAndLossBean);
				}
			}
			else {
				for(String sgCode : treeSet){
					ProfitAndLossBean objFinalProfitAndLossBean = new ProfitAndLossBean();
					List<ProfitAndLossBean> seperatedList = new ArrayList<>();
					double dGroupAmount=0.0;
					for(ProfitAndLossBean objBean :lProfitLossSGlist){
						if(sgCode.trim().equals(objBean.getSubGroupCode().trim())){
							seperatedList.add(objBean);
							dGroupAmount +=objBean.getAmount();
						}
					}
					objFinalProfitAndLossBean.setlAccountHeadLevelList(seperatedList);
					objFinalProfitAndLossBean.setGroupAmount(dGroupAmount);
					objFinalProfitAndLossBean.setSubGroupCode(sgCode);
					hmSgList.put(sgCode, objFinalProfitAndLossBean);
				}
			}
			
		} catch (DataAccessException e) {

		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0020","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return hmSgList;
	}

	@Override
	public Map<String , ProfitAndLossBean> getProfitLossReportListAed(ProfitAndLossBean objProfitAndLossBean) {
		Map<String , ProfitAndLossBean> hmSgList = new HashMap<>();
		try {
			List<ProfitAndLossBean> lProfitLossSGlist = new ArrayList<>();

			String[] lCompany= objProfitAndLossBean.getCompany().split(",");
			List<String> lCompanyList = Arrays.asList(lCompany);
			String compCode = "";
			for (int i = 0; i < lCompanyList.size();i++) {
				if(compCode==""){
					compCode="'"+lCompanyList.get(i)+"'";
				}
				else{
					compCode+=","+"'"+lCompanyList.get(i)+"'";
				}
			}

			String sDynamicQuery = ProfitAndLossQueryUtil.GET_PROFIT_LOSS_EXCEL_HDR_AED;
			sDynamicQuery +="and  trim(gl.company_code) in ("+ compCode +")  and particulars not in (select distinct particulars from general_ledger where  upper(narration) like '%ACCOUNTS CLOSED FOR THE PERIOD ENDED%' and "
					+ " trim(company_code) in ("+ compCode +") and ledger_dt::date = TO_DATE ('"+ objProfitAndLossBean.getToDate() +"', 'DD/MM/YYYY'))";
			sDynamicQuery += "group by sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(local_amt_credit_aed,0.0))-sum(coalesce(local_amt_debit_aed,0.0)),0.0))  != 0 order by sub_group_code";

			System.out.println("P&L AED QUERY**"+sDynamicQuery);

			lProfitLossSGlist = jdbcTemplate.query(sDynamicQuery, new Object[] {
					objProfitAndLossBean.getFromDate(),objProfitAndLossBean.getToDate() },
					new BeanPropertyRowMapper<>(ProfitAndLossBean.class));

			Set<String> sgSet = new HashSet<>();

			for(ProfitAndLossBean objBean :lProfitLossSGlist){
				sgSet.add(objBean.getSubGroupCode());
			}

			Set<String> treeSet = new TreeSet<>(new HashSet());
			treeSet.addAll(sgSet);

			for(String sgCode : treeSet){
				ProfitAndLossBean objFinalProfitAndLossBean = new ProfitAndLossBean();
				List<ProfitAndLossBean> seperatedList = new ArrayList<>();
				double dGroupAmount=0.0;
				for(ProfitAndLossBean objBean :lProfitLossSGlist){
					if(sgCode.trim().equals(objBean.getSubGroupCode().trim())){
						seperatedList.add(objBean);
						dGroupAmount +=objBean.getAmount();
					}
				}
				objFinalProfitAndLossBean.setlAccountHeadLevelList(seperatedList);
				objFinalProfitAndLossBean.setGroupAmount(dGroupAmount);
				objFinalProfitAndLossBean.setSubGroupCode(sgCode);
				hmSgList.put(sgCode, objFinalProfitAndLossBean);
			}

		} catch (DataAccessException e) {

		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F0020","","VIEW");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return hmSgList;
	}



	/*public List<ProfitAndLossBean> getProfitLossReportList(ProfitAndLossBean objProfitAndLossBean) {
		List<ProfitAndLossBean> lProfitAndLossList = new ArrayList<ProfitAndLossBean>();
		try {
			List<ProfitAndLossBean> lTempProfitAndLossList = new ArrayList<ProfitAndLossBean>();
			lTempProfitAndLossList = generatePLReport(objProfitAndLossBean);

			for (ProfitAndLossBean objProfitAndLossFirstBean : lTempProfitAndLossList) {
				List<ProfitAndLossBean> lProfitLossSGList = new ArrayList<ProfitAndLossBean>();
				List<ProfitAndLossBean> lProfitLossSGTempList = new ArrayList<ProfitAndLossBean>();
				String sSubGroupCode = "";
				if ("E".equalsIgnoreCase(objProfitAndLossFirstBean.getGroupHeadCode()))
					sSubGroupCode = "600%";
				else
					sSubGroupCode = "400%";

				lProfitLossSGTempList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_PL_DTL, new Object[] { (objProfitAndLossBean.getFromDate()), (objProfitAndLossBean.getToDate()), objProfitAndLossBean.getCompany(), sSubGroupCode }, new BeanPropertyRowMapper<ProfitAndLossBean>(ProfitAndLossBean.class));

				for (ProfitAndLossBean objProfitAndLossSecondBean : lProfitLossSGTempList) {
					List<ProfitAndLossBean> lProfitLossAHList = new ArrayList<ProfitAndLossBean>();
					lProfitLossAHList = jdbcTemplate.query(ProfitAndLossQueryUtil.GET_PLAH_DTL, new Object[] { (objProfitAndLossBean.getFromDate()), (objProfitAndLossBean.getToDate()), objProfitAndLossBean.getCompany(), objProfitAndLossSecondBean.getGroupHeadCode() }, new BeanPropertyRowMapper<ProfitAndLossBean>(ProfitAndLossBean.class));
					objProfitAndLossSecondBean.setlAccountHeadLevelList(lProfitLossAHList);
					lProfitLossSGList.add(objProfitAndLossSecondBean);
				}
				objProfitAndLossFirstBean.setlSubGroupLevelList(lProfitLossSGList);
				lProfitAndLossList.add(objProfitAndLossFirstBean);
			}
		} catch (DataAccessException e) {

		}
		return lProfitAndLossList;
	}*/
	@Override
	public List<ProfitAndLossBean> getReportPL(ProfitAndLossBean objBalanceSheetBean) {
	

		List<ProfitAndLossBean> splPLList = new ArrayList<>();
		String	sDynamicQuery =null;
		
		try {
			String companyList = objBalanceSheetBean.getCompany();
			//if(objBalanceSheetBean.getCompany().equalsIgnoreCase("C0029") || objBalanceSheetBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objBalanceSheetBean.getCompany().equalsIgnoreCase("C0029") || objBalanceSheetBean.getCompany().equalsIgnoreCase("C0033") || objBalanceSheetBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				
				sDynamicQuery = "select * from vw_profit_and_loss_spl_myr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.query(sDynamicQuery, new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
			}
			else {
				sDynamicQuery = "select * from vw_profit_and_loss_spl_fdr('"+objBalanceSheetBean.getCompany()+"','"+objBalanceSheetBean.getFromDate()+"','"+objBalanceSheetBean.getToDate()+"')";
				splPLList = jdbcTemplate.query(sDynamicQuery, new BeanPropertyRowMapper<>(ProfitAndLossBean.class));
			}

		} catch (DataAccessException e) {

		}
		return splPLList;
	}

	@Override
	public List<ProfitAndLossBean> exportExcelVoyage(ProfitAndLossBean bean) {
		
		    List<ProfitAndLossBean> res = new ArrayList<>();
		    try {
		    	
		    	jdbcTemplate.execute("set datestyle to DMY");
		        List<Map<String, Object>> pandlvoyage = jdbcTemplate.queryForList(
		            "select * from vw_get_PandL_Voyage(?,?,?)",
		            new Object[] { bean.getCompany(), bean.getFromDate(), bean.getToDate() });

		        List<Map<String, Object>> voyProfReport = jdbcTemplate.queryForList(
		        		"select * from fn_ledger_income_expense(to_date(?,'dd/mm/yyyy'),to_date(?,'dd/mm/yyyy'),?,?)",
		        		new Object[] { bean.getFromDate(), bean.getToDate(), bean.getVesselCode(), bean.getVoyageCode()});
		        
		        
		        for(Map<String, Object> row : pandlvoyage) {
		        	ProfitAndLossBean voyageBean = new ProfitAndLossBean();
		            
		            voyageBean.setInvoiceNo((String) row.get("invoiceNo"));
		            voyageBean.setVesselCode((String) row.get("vesselCode"));
		            voyageBean.setSectorCode((String) row.get("sectorCode"));
		            voyageBean.setVoyageCode((String) row.get("voyageCode"));
		            voyageBean.setPortCall((String) row.get("portCall"));
		            voyageBean.setStartDt((String) row.get("startDt"));
		            voyageBean.setEndDt((String) row.get("endDt"));
		            
		            // Set revenue values
		            voyageBean.setFreights(getNumericValue(row, "freights"));
		            voyageBean.setIntermediateTrans(getNumericValue(row, "intermediateTrans"));
		            voyageBean.setHireRev(getNumericValue(row, "hireRev"));
		            voyageBean.setBunkerRev(getNumericValue(row, "bunkerRev"));
		            voyageBean.setPortRev(getNumericValue(row, "portRev"));
		            voyageBean.setOtherRev(getNumericValue(row, "otherRev"));
		            
		            voyageBean.setWagesSalaries(getNumericValue(row, "wagesSalaries"));
		            voyageBean.setHireExp(getNumericValue(row, "hireExp"));
		            voyageBean.setBunkerExp(getNumericValue(row, "bunkerExp"));
		            voyageBean.setPortExp(getNumericValue(row, "portExp"));
		            voyageBean.setCanalandTrans(getNumericValue(row, "canalandTrans"));
		            voyageBean.setStevedore(getNumericValue(row, "stevedore"));
		            voyageBean.setSurvey(getNumericValue(row, "survey"));
		            voyageBean.setFreightTs(getNumericValue(row, "freightTs"));
		            voyageBean.setIntermediateTransTwo(getNumericValue(row, "intermediateTransTwo"));
		            voyageBean.setInsurance(getNumericValue(row, "insurance"));
		            voyageBean.setCargoOperationExp(getNumericValue(row, "cargoOperationExp"));
		            voyageBean.setOtherExp(getNumericValue(row, "otherExp"));		            
		            
		            calculateVoyageTotals(voyageBean);
		            
		            res.add(voyageBean);
		        }
//		            Section for calculating Voyage Profitability Report
		        
		        
		        for(Map<String, Object> row : voyProfReport) {
		        	ProfitAndLossBean voyageProfReportBean = new ProfitAndLossBean();
		        	voyageProfReportBean.setParticulars((String)row.get("particulars"));
		        	voyageProfReportBean.setLedgerdate((String)row.get("ledgerdate"));
		        	voyageProfReportBean.setVesselCode(row.get("vesselCode") != null ? row.get("vesselCode").toString() : "");
		        	voyageProfReportBean.setVoyageCode(row.get("voyageCode") != null ? row.get("voyageCode").toString() : "");
		        	voyageProfReportBean.setSupplier(row.get("supplier") != null ? row.get("supplier").toString() : "");
		        	voyageProfReportBean.setCustomer(row.get("customer") != null ? row.get("customer").toString() : "");
		        	voyageProfReportBean.setAccounthead((String) row.get("accounthead"));
		        	voyageProfReportBean.setDebit(row.get("debit") != null ? ((Number) row.get("debit")).doubleValue() : 0.0);
			        voyageProfReportBean.setCredit(row.get("credit") != null ? ((Number) row.get("credit")).doubleValue() : 0.0);
			        voyageProfReportBean.setLcdebit(row.get("lcdebit") != null ? ((Number) row.get("lcdebit")).doubleValue() : 0.0);
			        voyageProfReportBean.setLccredit(row.get("lccredit") != null ? ((Number) row.get("lccredit")).doubleValue() : 0.0);
			        voyageProfReportBean.setAccountType((String) row.get("account_type"));
			        voyageProfReportBean.setIncomeusd(row.get("incomeusd") != null ? ((Number) row.get("incomeusd")).doubleValue() : 0.0);
			        voyageProfReportBean.setIncomeaed(row.get("incomeaed") != null ? ((Number) row.get("incomeaed")).doubleValue() : 0.0);
			        voyageProfReportBean.setExpenseusd(row.get("expenseusd") != null ? ((Number) row.get("expenseusd")).doubleValue() : 0.0);
			        		    voyageProfReportBean.setExpenseaed(row.get("expenseaed") != null ? ((Number) row.get("expenseaed")).doubleValue() : 0.0);
			        		    voyageProfReportBean.setSubGroupName((String) row.get("sub_group_name"));
			        		    res.add(voyageProfReportBean);
		        }
		        
		    } catch (Exception e) {
		    	System.err.println("Exception occurred here");
		    	e.printStackTrace(System.err);
		    }
		    return res;
		}
	
	

	
	private double getNumericValue(Map<String, Object> row, String key) {
	    Object value = row.get(key);
	    if (value instanceof Number) {
	        return ((Number) value).doubleValue();
	    }
	    return 0.0;
	}
	


	private void calculateVoyageTotals(ProfitAndLossBean bean) {
	    double totalRevenue = bean.getFreights() + bean.getIntermediateTrans() + 
	                         bean.getHireRev() + bean.getBunkerRev() + 
	                         bean.getPortRev() + bean.getOtherRev();
	    bean.setTotalRevenue(totalRevenue);
	    
	    double totalExpenses = bean.getWagesSalaries() + bean.getHireExp() + 
	                          bean.getBunkerExp() + bean.getPortExp() + 
	                          bean.getCanalandTrans() + bean.getStevedore() + 
	                          bean.getFreightTs() + bean.getIntermediateTransTwo() + 
	                          bean.getInsurance() + bean.getCargoOperationExp() + 
	                          bean.getOtherExp();
	    bean.setTotalExpenses(totalExpenses);
	    
	    bean.setNetProfitLoss(totalRevenue - totalExpenses);
	}


	@Override
	public Map<String,String> getVoyageDetails(String vesselCode,String voyageCode,String fromDate,String toDate) {
		
		Map<String,String> res = new HashMap<String,String>();
		
		String voyRoute = jdbcTemplate.queryForObject(ProfitAndLossQueryUtil.GET_VOYAGE_ROUTE,String.class,voyageCode);
		String sailingDate = jdbcTemplate.queryForObject(ProfitAndLossQueryUtil.GET_SAILING_DATE,String.class,vesselCode, voyageCode, fromDate, toDate);
		String voyTotDays = jdbcTemplate.queryForObject(ProfitAndLossQueryUtil.GET_VOY_TOT_DAYS,String.class,vesselCode, voyageCode, fromDate, toDate);
		String totTuesLoaded = jdbcTemplate.queryForObject(ProfitAndLossQueryUtil.GET_TOT_TEU_LOADED,String.class,vesselCode, voyageCode, fromDate, toDate);
		String bunkerConsum = jdbcTemplate.queryForObject(ProfitAndLossQueryUtil.GET_BUNKER_CONSUM,String.class,vesselCode, voyageCode, fromDate, toDate);
		String remarks = jdbcTemplate.queryForObject(ProfitAndLossQueryUtil.GET_REMARKS,String.class,vesselCode, voyageCode, fromDate, toDate);
		
		res.put("Voyage Route", voyRoute);
		res.put("Sailing Date", sailingDate);
		res.put("Voyage Total Days", voyTotDays);
		res.put("Total TEUs Loaded", totTuesLoaded);
		res.put("Bunker Consumption", bunkerConsum);
		res.put("Remarks", remarks);
		
		return res;
	}
	
	
	

}
