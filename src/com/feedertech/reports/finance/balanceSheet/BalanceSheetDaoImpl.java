package com.feedertech.reports.finance.balanceSheet;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;


@Repository
public class BalanceSheetDaoImpl implements BalanceSheetDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BalanceSheetDaoImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	@Qualifier("dataSource")
	DataSource dataSource;

	@Override
	public List<SelectivityBean> getCompanyList() {

		List<SelectivityBean> companyList = new ArrayList<>();
		try {

			companyList = jdbcTemplate.query(BalanceSheetQueryUtil.GET_COMPANY_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return companyList;

	}

	@Override
	public List<BalanceSheetBean> getBalanceSheetList(BalanceSheetBean objBalanceSheetBean) {

		List<BalanceSheetBean> lTempBalanceSheetList = new ArrayList<>();
		List<BalanceSheetBean> lBalanceSheetList = new ArrayList<>();
		double dProfitLoss = 0.0;
		try {
			List<Map<String, Object>> locnNameRows;
			if(objBalanceSheetBean.getCompany() == "C0029" || objBalanceSheetBean.getCompany() == "C0033" || objBalanceSheetBean.getCompany().equalsIgnoreCase("C0029,C0033"))
				locnNameRows = jdbcTemplate.queryForList(BalanceSheetQueryUtil.GET_PROFIT_OR_LOSS_C0017, new Object[] { objBalanceSheetBean.getToDate(), objBalanceSheetBean.getCompany() });
			else
				locnNameRows = jdbcTemplate.queryForList(BalanceSheetQueryUtil.GET_PROFIT_OR_LOSS, new Object[] { objBalanceSheetBean.getToDate(), objBalanceSheetBean.getCompany() });
			for (Map<String, Object> row : locnNameRows) {
				dProfitLoss = ((BigDecimal) row.get("balance")).doubleValue();
			}

			if(objBalanceSheetBean.getCompany() == "C0029" || objBalanceSheetBean.getCompany() == "C0033" || objBalanceSheetBean.getCompany().equalsIgnoreCase("C0029,C0033"))
				lTempBalanceSheetList = jdbcTemplate.query(BalanceSheetQueryUtil.GET_BALANCE_SHEET_HDR_C0017, new Object[] { objBalanceSheetBean.getToDate(), objBalanceSheetBean.getCompany() }, new BeanPropertyRowMapper<>(BalanceSheetBean.class));
			else
				lTempBalanceSheetList = jdbcTemplate.query(BalanceSheetQueryUtil.GET_BALANCE_SHEET_HDR, new Object[] { objBalanceSheetBean.getToDate(), objBalanceSheetBean.getCompany() }, new BeanPropertyRowMapper<>(BalanceSheetBean.class));
			
			for (BalanceSheetBean objTempBalanceSheetBean : lTempBalanceSheetList) {
				if (dProfitLoss > 0) {
					if ("A".equalsIgnoreCase(objTempBalanceSheetBean.getGroupHeadType())) {
						objTempBalanceSheetBean.setBalance(dProfitLoss + objTempBalanceSheetBean.getAmount());
					} else {
						objTempBalanceSheetBean.setBalance(objTempBalanceSheetBean.getAmount());
					}
				} else if (dProfitLoss < 0) {
					if ("L".equalsIgnoreCase(objTempBalanceSheetBean.getGroupHeadType())) {
						objTempBalanceSheetBean.setBalance(dProfitLoss + objTempBalanceSheetBean.getAmount());
					} else {
						objTempBalanceSheetBean.setBalance(objTempBalanceSheetBean.getAmount());
					}
				} else if (dProfitLoss == 0) {
					objTempBalanceSheetBean.setBalance(objTempBalanceSheetBean.getAmount());
				}
				lBalanceSheetList.add(objTempBalanceSheetBean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return lBalanceSheetList;

	}

	@Override
	public List<BalanceSheetBean> generateBalanceSheetReportDtl(BalanceSheetBean objBalanceSheetBean) {
		BalanceSheetBean objTempBalanceSheetBean = new BalanceSheetBean();
		List<BalanceSheetBean> lBalanceSheetList = new ArrayList<>();
		try {
			if(objBalanceSheetBean.getCompany() == "C0029" || objBalanceSheetBean.getCompany() == "C0033" || objBalanceSheetBean.getCompany().equalsIgnoreCase("C0029,C0033"))
				lBalanceSheetList = jdbcTemplate.query(BalanceSheetQueryUtil.GET_BALANCE_SHEET_DTL_C0017, new Object[] { objBalanceSheetBean.getGroupHeadCode(), objBalanceSheetBean.getToDate(), objBalanceSheetBean.getCompany() }, new BeanPropertyRowMapper<>(BalanceSheetBean.class));
			else
				lBalanceSheetList = jdbcTemplate.query(BalanceSheetQueryUtil.GET_BALANCE_SHEET_DTL, new Object[] { objBalanceSheetBean.getGroupHeadCode(), objBalanceSheetBean.getToDate(), objBalanceSheetBean.getCompany() }, new BeanPropertyRowMapper<>(BalanceSheetBean.class));
			
			List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(BalanceSheetQueryUtil.GET_PROFIT_OR_LOSS, new Object[] { objBalanceSheetBean.getToDate(), objBalanceSheetBean.getCompany() });
			for (Map<String, Object> row : locnNameRows) {
				objTempBalanceSheetBean.setBalance(((BigDecimal) row.get("balance")).doubleValue());
				if (objTempBalanceSheetBean.getBalance() > 0)
					objTempBalanceSheetBean.setGroupHeadName("Profit");
				else
					objTempBalanceSheetBean.setGroupHeadName("Loss");
			}

			if (objBalanceSheetBean.getGroupHeadCode().contains("100") && objTempBalanceSheetBean.getBalance() > 0)
				lBalanceSheetList.add(objTempBalanceSheetBean);
			else if (objBalanceSheetBean.getGroupHeadCode().contains("200") && objTempBalanceSheetBean.getBalance() < 0)
				lBalanceSheetList.add(objTempBalanceSheetBean);
		} catch (DataAccessException e) {

		}
		return lBalanceSheetList;
	}

	@Override
	public List<BalanceSheetBean> generateBalanceSheetReportAHDtl(BalanceSheetBean objBalanceSheetBean) {
		List<BalanceSheetBean> lBalanceSheetList = new ArrayList<>();
		try {
			if(objBalanceSheetBean.getCompany() == "C0029" || objBalanceSheetBean.getCompany() == "C0033" || objBalanceSheetBean.getCompany().equalsIgnoreCase("C0029,C0033"))
				lBalanceSheetList = jdbcTemplate.query(BalanceSheetQueryUtil.GET_BALANCE_SHEETAH_DTL_C0017, new Object[] { objBalanceSheetBean.getToDate(), objBalanceSheetBean.getCompany(), objBalanceSheetBean.getGroupHeadCode() }, new BeanPropertyRowMapper<>(BalanceSheetBean.class));
			else
				lBalanceSheetList = jdbcTemplate.query(BalanceSheetQueryUtil.GET_BALANCE_SHEETAH_DTL, new Object[] { objBalanceSheetBean.getToDate(), objBalanceSheetBean.getCompany(), objBalanceSheetBean.getGroupHeadCode() }, new BeanPropertyRowMapper<>(BalanceSheetBean.class));
			
		} catch (DataAccessException e) {

		}
		return lBalanceSheetList;
	}

	
	@Override
	public Map<String , BalanceSheetBean> getBalanceSheetReportList(BalanceSheetBean objBalanceSheetBean) {
		Map<String , BalanceSheetBean> hmSgList = new HashMap<>();
		try {
			List<BalanceSheetBean> lBalanceSheetSGlist = new ArrayList<>();
			
			String sDynamicQuery = BalanceSheetQueryUtil.GET_BALANCE_SHEET_EXCEL_HDR;
			
			String[] lCompany= objBalanceSheetBean.getCompany().split(",");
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
			
			if(compCode.replaceAll("'", "").equals("C0029") || compCode.replaceAll("'", "").equals("C0033") || compCode.replaceAll("'", "").equals("C0029,C0033")){
				sDynamicQuery = BalanceSheetQueryUtil.GET_BALANCE_SHEET_EXCEL_HDR_C0017;
				sDynamicQuery += " and gl.company_code in ("+ compCode +")";
				sDynamicQuery += " group by sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(local_debit,0.0))-sum(coalesce(local_credit,0.0)),0.0)) != 0 order by sub_group_code";

			}else{
				sDynamicQuery += " and gl.company_code in ("+ compCode +")";
				sDynamicQuery += " group by sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(debit,0.0))-sum(coalesce(credit,0.0)),0.0))   != 0 order by sub_group_code";
			}
						
			lBalanceSheetSGlist = jdbcTemplate.query(sDynamicQuery, new Object[] { 
					objBalanceSheetBean.getToDate()  }, 
					new BeanPropertyRowMapper<>(BalanceSheetBean.class));
			
			Set<String> sgSet = new HashSet<>();
			
			for(BalanceSheetBean objBean :lBalanceSheetSGlist){
				sgSet.add(objBean.getSubGroupCode());
			}

			Set<String> treeSet = new TreeSet<>(new HashSet());
			treeSet.addAll(sgSet);
			
			for(String sgCode : treeSet){
				BalanceSheetBean objFinalBalanceSheetBean = new BalanceSheetBean();
				List<BalanceSheetBean> seperatedList = new ArrayList<>();
				double dGroupAmount=0.0;
				for(BalanceSheetBean objBean :lBalanceSheetSGlist){
					if(sgCode.trim().equals(objBean.getSubGroupCode().trim())){
						seperatedList.add(objBean);
						dGroupAmount +=objBean.getAmount();
					}
				}
				objFinalBalanceSheetBean.setlAccountHeadLevelList(seperatedList);
				objFinalBalanceSheetBean.setGroupAmount(dGroupAmount);
				objFinalBalanceSheetBean.setSubGroupCode(sgCode);
				hmSgList.put(sgCode, objFinalBalanceSheetBean);
			}
		} catch (DataAccessException e) {

		}
		return hmSgList;
	}

	@Override
	public Map<String , BalanceSheetBean> getBalanceSheetReportListAed(BalanceSheetBean objBalanceSheetBean) {
		Map<String , BalanceSheetBean> hmSgList = new HashMap<>();
		try {
			List<BalanceSheetBean> lBalanceSheetSGlist = new ArrayList<>();

			String[] lCompany= objBalanceSheetBean.getCompany().split(",");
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

			String sDynamicQuery = BalanceSheetQueryUtil.GET_BALANCE_SHEET_EXCEL_HDR_AED;
			sDynamicQuery += " and gl.company_code in ("+ compCode +")";
			sDynamicQuery += " group by sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(local_amt_debit_aed,0.0))-sum(coalesce(local_amt_credit_aed,0.0)),0.0))   != 0 order by sub_group_code";

			lBalanceSheetSGlist = jdbcTemplate.query(sDynamicQuery, new Object[] {
					objBalanceSheetBean.getToDate()  },
					new BeanPropertyRowMapper<>(BalanceSheetBean.class));

			Set<String> sgSet = new HashSet<>();

			for(BalanceSheetBean objBean :lBalanceSheetSGlist){
				sgSet.add(objBean.getSubGroupCode());
			}

			Set<String> treeSet = new TreeSet<>(new HashSet());
			treeSet.addAll(sgSet);

			for(String sgCode : treeSet){
				BalanceSheetBean objFinalBalanceSheetBean = new BalanceSheetBean();
				List<BalanceSheetBean> seperatedList = new ArrayList<>();
				double dGroupAmount=0.0;
				for(BalanceSheetBean objBean :lBalanceSheetSGlist){
					if(sgCode.trim().equals(objBean.getSubGroupCode().trim())){
						seperatedList.add(objBean);
						dGroupAmount +=objBean.getAmount();
					}
				}
				objFinalBalanceSheetBean.setlAccountHeadLevelList(seperatedList);
				objFinalBalanceSheetBean.setGroupAmount(dGroupAmount);
				objFinalBalanceSheetBean.setSubGroupCode(sgCode);
				hmSgList.put(sgCode, objFinalBalanceSheetBean);
			}
		} catch (DataAccessException e) {

		}
		return hmSgList;
	}



	@Override
	public HashMap<String, String> getList() {
		HashMap<String, String> map = new HashMap<>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(BalanceSheetQueryUtil.GET_BALANCE_SHEET_EXCEL_HDR_NEW);

			for (Map row : rows) {

				map.put(String.valueOf(row.get("description")), String.valueOf(row.get("description")));
				map.put(String.valueOf(row.get("total")), String.valueOf(row.get("total")));
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return map;
	}

	@Override
	public List<BalanceSheetBean> getReportBS(BalanceSheetBean objSOACustomerBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		

		List<BalanceSheetBean> lTempBalanceSheetList = new ArrayList<>();
		List<BalanceSheetBean> lBalanceSheetList = new ArrayList<>();
		List<BalanceSheetBean> lBalanceSheetSGlist = new ArrayList<>();

		try {
		
			String	sDynamicQuery = "select * from vw_balance_sheet_spl('"+objSOACustomerBean.getCompany()+"','"+objSOACustomerBean.getToDate()+"')";
			lTempBalanceSheetList = jdbcTemplate.query(sDynamicQuery, new BeanPropertyRowMapper<>(BalanceSheetBean.class));
			
			//System.out.println("BS spl report : - " + sDynamicQuery);

			for (BalanceSheetBean objTempBalanceSheetBean : lTempBalanceSheetList) {
				
				objTempBalanceSheetBean.setTotal(objTempBalanceSheetBean.getTotal());
				objTempBalanceSheetBean.setDescription(objTempBalanceSheetBean.getDescription());
				
				objTempBalanceSheetBean.setGrouptype(objTempBalanceSheetBean.getGrouptype());

				objTempBalanceSheetBean.setRoundedamount(objTempBalanceSheetBean.getRoundedamount());

				
				lBalanceSheetList.add(objTempBalanceSheetBean);
			}

		} catch (DataAccessException e) {

		}
		return lBalanceSheetList;
	}

	@Override
	public List<BalanceSheetBean> getReportBSSPLExcel(BalanceSheetBean objSOACustomerBean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		

		List<BalanceSheetBean> lTempBalanceSheetList = new ArrayList<>();
		List<BalanceSheetBean> lBalanceSheetList = new ArrayList<>();
		List<BalanceSheetBean> lBalanceSheetSGlist = new ArrayList<>();

		try {
		
			String	sDynamicQuery = "select * from vw_balance_sheet_spl('"+objSOACustomerBean.getCompany()+"','"+objSOACustomerBean.getToDate()+"')";
			lBalanceSheetSGlist = jdbcTemplate.query(sDynamicQuery, new BeanPropertyRowMapper<>(BalanceSheetBean.class));
			
			//System.out.println("Normal BS spl report : - " + sDynamicQuery);

			

		} catch (DataAccessException e) {

		}
		return lBalanceSheetSGlist;
	}
	
	/*@Override
	public List<BalanceSheetBean> getBalanceSheetReportList(BalanceSheetBean objBalanceSheetBean) {
		List<BalanceSheetBean> lBalanceSheetList = new ArrayList<BalanceSheetBean>();
		try {
			List<BalanceSheetBean> lTempBalanceSheetList = new ArrayList<BalanceSheetBean>();
			lTempBalanceSheetList = getBalanceSheetList(objBalanceSheetBean);

			for (BalanceSheetBean objBalanceSheetFirstBean : lTempBalanceSheetList) {
				List<BalanceSheetBean> lBalanceSheetSGList = new ArrayList<BalanceSheetBean>();
				List<BalanceSheetBean> lBalanceSheetSGTempList = new ArrayList<BalanceSheetBean>();
				String sSubGroupCode = "";
				if ("A".equalsIgnoreCase(objBalanceSheetFirstBean.getGroupHeadCode()))
					sSubGroupCode = "100%";
				else
					sSubGroupCode = "200%";
				lBalanceSheetSGTempList = jdbcTemplate.query(BalanceSheetQueryUtil.GET_BALANCE_SHEET_DTL, new Object[] { sSubGroupCode, objBalanceSheetBean.getToDate(), objBalanceSheetBean.getCompany() }, new BeanPropertyRowMapper<BalanceSheetBean>(BalanceSheetBean.class));

				for (BalanceSheetBean objBalanceSheetSecondBean : lBalanceSheetSGTempList) {
					List<BalanceSheetBean> lBalanceSheetAHList = new ArrayList<BalanceSheetBean>();
					lBalanceSheetAHList = jdbcTemplate.query(BalanceSheetQueryUtil.GET_BALANCE_SHEETAH_DTL, new Object[] { objBalanceSheetBean.getToDate(), objBalanceSheetBean.getCompany(), objBalanceSheetSecondBean.getGroupHeadCode() }, new BeanPropertyRowMapper<BalanceSheetBean>(BalanceSheetBean.class));
					objBalanceSheetSecondBean.setlAccountHeadLevelList(lBalanceSheetAHList);
					lBalanceSheetSGList.add(objBalanceSheetSecondBean);
				}
				objBalanceSheetFirstBean.setlSubGroupLevelList(lBalanceSheetSGList);
				lBalanceSheetList.add(objBalanceSheetFirstBean);
			}
		} catch (DataAccessException e) {

		}
		return lBalanceSheetList;
	}*/

}
