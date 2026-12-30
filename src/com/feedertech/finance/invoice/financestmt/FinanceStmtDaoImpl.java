package com.feedertech.finance.invoice.financestmt;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class FinanceStmtDaoImpl implements FinanceStmtDao {

	//private final static Logger LOGGER = LoggerFactory.getLogger(FinanceStmtDaoImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}
	
	@Override
	public Map<String , FinanceStmtBean> getProfitLossReportList(FinanceStmtBean objFinanceStmtBean) {
		Map<String , FinanceStmtBean> hmSgList = new HashMap<String , FinanceStmtBean>();
		try {
			List<FinanceStmtBean> lFinanceStmtBeanlist = new ArrayList<FinanceStmtBean>();
			
			String curryear = FinanceStmtQueryUtil.GET_PROFIT_LOSS_CURRENT;
			String previousyear = FinanceStmtQueryUtil.GET_PROFIT_LOSS_PREVIOUS;
			
			String[] lCompany= objFinanceStmtBean.getCompany().split(",");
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
			
			String financeyear=objFinanceStmtBean.getFinanceyear();
			
			if(checkData(financeyear).isEmpty()){
				financeyear=String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			}
			
			String sDynamicQuery = "select subGroupCode,case when  year::int=? then amount else 0 end currentAmount, case when  year::int=? then amount else 0 end previousAmount,"+
					" accountheadcode,accountheadname from ( ";
		 

		    
			previousyear  +=" and  gl.company_code in ("+ compCode +")";
			previousyear += " group by sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(debit,0.0))-sum(coalesce(credit,0.0)),0.0))  != 0  ";
			 
			curryear +=" and  gl.company_code in ("+ compCode +")";
			curryear += " group by sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(debit,0.0))-sum(coalesce(credit,0.0)),0.0))  != 0  ";
			
			sDynamicQuery   +=previousyear + " UNION "+ curryear;
			sDynamicQuery  +=" ) a order by subGroupCode";
			
			String[] fromdate=objFinanceStmtBean.getFromDate().split("/");
			String[] todate=objFinanceStmtBean.getToDate().split("/");
			
			String previousFromdate=fromdate[0]+"/"+fromdate[1]+"/"+String.valueOf(Integer.parseInt(financeyear)-1);
			String previoustodate=todate[0]+"/"+todate[1]+"/"+String.valueOf(Integer.parseInt(financeyear)-1);
			
		 System.out.println(sDynamicQuery);
			
			lFinanceStmtBeanlist = jdbcTemplate.query(sDynamicQuery, new Object[] {Integer.parseInt(financeyear), Integer.parseInt(financeyear)-1,
					previousFromdate,previoustodate,
					objFinanceStmtBean.getFromDate(),objFinanceStmtBean.getToDate()}, 
					new BeanPropertyRowMapper<FinanceStmtBean>(FinanceStmtBean.class));
			
			Set<String> sgSet = new HashSet<>();
			
			for(FinanceStmtBean objBean :lFinanceStmtBeanlist){
				sgSet.add(objBean.getSubGroupCode());
			}

			Set<String> treeSet = new TreeSet<String>(new HashSet());
			treeSet.addAll(sgSet);
			
			for(String sgCode : treeSet){
				FinanceStmtBean objFinalProfitAndLossBean = new FinanceStmtBean();
				List<FinanceStmtBean> seperatedList = new ArrayList<FinanceStmtBean>();
				double prevGroupAmount=0.0;
				double currGroupAmount=0.0;
				for(FinanceStmtBean objBean :lFinanceStmtBeanlist){
					if(sgCode.trim().equals(objBean.getSubGroupCode().trim())){
						seperatedList.add(objBean);
						prevGroupAmount +=objBean.getPreviousAmount();
						currGroupAmount +=objBean.getCurrentAmount();
					}
				}
				objFinalProfitAndLossBean.setlAccountHeadLevelList(seperatedList);				
				objFinalProfitAndLossBean.setPreviousgroupAmount(prevGroupAmount);
				objFinalProfitAndLossBean.setCurrentgroupAmount(currGroupAmount);
				objFinalProfitAndLossBean.setSubGroupCode(sgCode);
				hmSgList.put(sgCode, objFinalProfitAndLossBean);
			}
		} catch (DataAccessException e) {

		}
		return hmSgList;
	}


	@Override
	public List<FinanceStmtBean> getRelatedParty(FinanceStmtBean objFinanceStmtBean) {
		List<FinanceStmtBean> lFinanceStmtBeanlist = new ArrayList<FinanceStmtBean>();
		try {
			
			
			String sDynamicQuery = FinanceStmtQueryUtil.GET_RELATED_PARTY_COST;
		 
			
			String[] lCompany= objFinanceStmtBean.getCompany().split(",");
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
			
			String financeyear=objFinanceStmtBean.getFinanceyear();
			
			if(checkData(financeyear).isEmpty()){
				financeyear=String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			}
			
			 
		 
			sDynamicQuery +=" and  gl.company_code in ("+ compCode +")";
			sDynamicQuery += " group by gl.company_code,sub_group_code,account_head,ah.acct_head_name HAVING (COALESCE(sum(coalesce(debit,0.0))-sum(coalesce(credit,0.0)),0.0))  != 0  ";
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FinanceStmtQueryUtil.GET_RELATED_CUST);

			for (Map row : rows) { 
				FinanceStmtBean  bean=new FinanceStmtBean();
				bean.setCustname(checkData(String.valueOf(row.get("party_name"))));				
				List<FinanceStmtBean> lbean = new ArrayList<FinanceStmtBean>();
				
				lbean = jdbcTemplate.query(sDynamicQuery, new Object[] {				 
						objFinanceStmtBean.getFromDate(),objFinanceStmtBean.getToDate(),checkData(String.valueOf(row.get("party_id")))}, 
						new BeanPropertyRowMapper<FinanceStmtBean>(FinanceStmtBean.class));
			 
				bean.setlAccountHeadLevelList(lbean);
				lFinanceStmtBeanlist.add(bean);
			}
			 
			 
		 
			
			 
		} catch (Exception e) {
e.printStackTrace();
		}
		return lFinanceStmtBeanlist;
	}
}
