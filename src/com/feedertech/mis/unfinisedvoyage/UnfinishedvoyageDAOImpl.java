package com.feedertech.mis.unfinisedvoyage;


import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.controlscreen.closingaccounts.ClosingAccountsInExQueryUtil;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherDAO;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.quotation.QuotationQueryUtil;
import com.feedertech.salesmktg.swapmaster.SwapMasterQueryUtil;

@Repository
@Transactional

public class UnfinishedvoyageDAOImpl implements UnfinishedvoyageDAO {
	
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;
	
	@Autowired
	JournalVoucherDAO journalVoucherDAO;
	
	@Override
	public UnfinishedvoyageResultBean getrevandcostDetails(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean beanNew = new UnfinishedvoyageResultBean();
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();

		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			String closedate=bean.getCloseDate()+" 23:59";	
			beanList = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuequery,new Object[] {closedate}, new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			beanList1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecost,new Object[] {closedate}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
			//listbean = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			beanNew.setListBean(beanList);
			beanNew.setCostBean(beanList1);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}
	
	
	@Override
	public UnfinishedvoyageResultBean getviewrevDetails(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean beanNew = new UnfinishedvoyageResultBean();
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		try {
			String sql = "";
			String whereCond = "";
			String identity = "";String identity1 = "";
			String groupBy = "";
			String query = " set datestyle to DMY" ;
			String closedate1="";
			String jvnumber="";
			jdbcTemplate.execute(query);
			String closedate=bean.getCloseDate()+" 23:59";	
			if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				//groupBy= " ,sg ";
				whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
			}
			
			String voyage= jdbcTemplate.queryForObject(UnfinishedvoyageQueryUtil.revenuevoyage,new Object[] {closedate},String.class);
			String[] lCompany= voyage.split(",");
			String voycode = "";
			if (lCompany.length >=1) {
				for (int i = 0; i < lCompany.length; i++) {
					if (voycode == "") {
						voycode = "'" + lCompany[i] + "'";
					} else {
						voycode += "," + "'" + lCompany[i] + "'";
					}
				}
			}
			
			 if (voycode != null && !voycode.isEmpty()) {
				groupBy= " voyage_no,sector_id ";
					whereCond += " and voyage_no IN ("+voycode+") and voucher_dt::date<= to_date('"+closedate+"', 'DD-MM-YYYY HH24:MI') ";
					
				}
			 
			 if(bean.getCompany()!=null && !bean.getCompany().isEmpty()){
				 whereCond +=" and company_id in ('"+ bean.getCompany() +"')";
				 }
			
			sql = "select voyage_no as voyageId, sector_id as sector,COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance," + groupBy
					+ " from ( select voyage_no,sector_id,sum(cr) cr, sum(dr) dr from vw_operation_expenses_unfnished('"+voyage+"') VW ";
			sql += whereCond +  " group by" + groupBy + ") T1 "+ " "+   "";
			/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
				identity = " where ";
				sql += identity + " AH='" + bean.getAccountCode() + "'";
			}*/
			
			sql += " order by voyage_no";
			
			/*mainReport = jdbcTemplate
					.query(UnfinishedvoyageQueryUtil.GET_MAIN_REPORT(bean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			
			beanLmainReportist = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			
			int count=jdbcTemplate.queryForObject("select count(closedate) from ufjvrevamount where closedate='"+bean.getCloseDate()+"' and company in ('"+ bean.getCompany() +"')",Integer.class);
			if(count>0){
	          closedate1=jdbcTemplate.queryForObject("select distinct closedate from ufjvrevamount where null_or_empty(closedate)=false and closedate='"+bean.getCloseDate()+"' and company in ('"+ bean.getCompany() +"')",String.class);
	          jvnumber=jdbcTemplate.queryForObject("select distinct jvnumber from ufjvrevamount where null_or_empty(closedate)=false and closedate='"+bean.getCloseDate()+"' and company in ('"+ bean.getCompany() +"')",String.class);
			}
			
			System.out.println("Revenue"+sql);
			beanNew.setListBean(beanLmainReportist);
			beanNew.setCostBean(beanList1);
			beanNew.setCloseDate(closedate1);
			beanNew.setJvnumber(jvnumber);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}
	
	@Override
	public UnfinishedvoyageResultBean generateviewReportrevenuesummary(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean beanNew = new UnfinishedvoyageResultBean();
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		try {
		
			List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();

			String closedate=bean.getCloseDate()+" 23:59";
			String closedate1="";
			String jvnumber="";
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
			String voyCode = "'";
			//listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheet3,new Object[] {closedate}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					List<String> lVoyage = new ArrayList<>();
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(UnfinishedvoyageQueryUtil.revenuecostsheet4,new Object[] {closedate});
					for (Map row : rows) {
						lVoyage.add((String) row.get("voyage_id"));
					}

					for (int i = 0; i < lVoyage.size(); i++) {
						if (voyCode == "'") {
							voyCode += lVoyage.get(i);
						} else {
							voyCode += "," + lVoyage.get(i);
						}
					}
	
					voyCode += "'";
					
					//String sDynamicQuery=UnfinishedvoyageQueryUtil.revenuecostsheetviewsum;
					String sDynamicQuery=null;
					if(!bean.isRevenueflag()){
					sDynamicQuery="select voyage_id,cmrevenuebilled,cmrevenueaccrual,dfcmrevenuebilled,dfcmrevenueaccrual from vw_get_unfinished_voyages_unfinished_voyage_sum(" + voyCode + ",'"+ closedate +"','"+bean.getCompany() +"')";
					}
				//	sDynamicQuery += " from vw_get_freight_manifest_111_rev_revenue(" + voyCode + ",'"+ closedate +"')  v left join voyage vm on vm.voyage_id=v.voyage where vm.company_wise='"+ bean.getCompany() +"' group by vm.company_wise,v.voyage,vm.sector_id order by v.voyage";
					
					System.out.println(sDynamicQuery);
		
					if(!bean.isRevenueflag()){
					listbean1 = jdbcTemplate.query(sDynamicQuery, 
							new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					}
					else{
						listbean1= jdbcTemplate.query(UnfinishedvoyageQueryUtil.saverevenuesheet,new Object[] {closedate,bean.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					}
					
					
					int count=jdbcTemplate.queryForObject("select count(closedate) from robrevenueamounts where closedate='"+bean.getCloseDate()+"' and company in ('"+ bean.getCompany() +"')",Integer.class);
					if(count>0){
			          closedate1=jdbcTemplate.queryForObject("select distinct closedate from robrevenueamounts where null_or_empty(closedate)=false and closedate='"+bean.getCloseDate()+"' and company in ('"+ bean.getCompany() +"')",String.class);
			          jvnumber=jdbcTemplate.queryForObject("select distinct jvnumber from robrevenueamounts where null_or_empty(closedate)=false and closedate='"+bean.getCloseDate()+"' and company in ('"+ bean.getCompany() +"')",String.class);
					}
					
					beanNew.setCostBean(listbean1);
				beanNew.setCloseDate(closedate1);
				beanNew.setJvnumber(jvnumber);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}
	
	
	@Override
	public UnfinishedvoyageResultBean generateviewReportcostsummary(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean beanNew = new UnfinishedvoyageResultBean();
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		try {
		
			List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();

			String closedate=bean.getCloseDate()+" 23:59";
			String closedate1="";
			String jvnumber="";
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
			String voyCode = "'";
			/*//listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheet3,new Object[] {closedate}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					List<String> lVoyage = new ArrayList<>();
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(UnfinishedvoyageQueryUtil.revenuecostsheet4,new Object[] {closedate});
					for (Map row : rows) {
						lVoyage.add((String) row.get("voyage_id"));
					}

					for (int i = 0; i < lVoyage.size(); i++) {
						if (voyCode == "'") {
							voyCode += lVoyage.get(i);
						} else {
							voyCode += "," + lVoyage.get(i);
						}
					}
	
					voyCode += "'";*/
					
				//	String sDynamicQuery=UnfinishedvoyageQueryUtil.revenuecostsheetviewsum;
			if(!bean.isFlag()){
					listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.viewrevenuecostsheetrob,new Object[] {closedate,bean.getCompany(),bean.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
			}else{
				listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.savedviewrevenuecostsheetrob,new Object[] {closedate,bean.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));

			}
			/*
					sDynamicQuery += " from vw_get_freight_manifest_111_rev_revenue(" + voyCode + ",'"+ closedate +"')  v left join voyage vm on vm.voyage_id=v.voyage where vm.company_wise='"+ bean.getCompany() +"' group by vm.company_wise,v.voyage,vm.sector_id order by v.voyage";
					
					System.out.println(sDynamicQuery);*/
		
					//listbean1 = jdbcTemplate.query(sDynamicQuery,new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					/*int count=jdbcTemplate.queryForObject("select count(closedate) from robrevenueamounts where closedate='"+bean.getCloseDate()+"'",Integer.class);
					if(count>0){
			          closedate1=jdbcTemplate.queryForObject("select distinct closedate from robrevenueamounts where null_or_empty(closedate)=false and closedate='"+bean.getCloseDate()+"'",String.class);
			          jvnumber=jdbcTemplate.queryForObject("select distinct jvnumber from robrevenueamounts where null_or_empty(closedate)=false and closedate='"+bean.getCloseDate()+"'",String.class);
					}*/
					int count=jdbcTemplate.queryForObject("select count(closedate) from robcosamounts where closedate='"+bean.getCloseDate()+"' and company in ('"+ bean.getCompany() +"')",Integer.class);
					if(count>0){
			          closedate1=jdbcTemplate.queryForObject("select distinct closedate from robcosamounts where null_or_empty(closedate)=false and closedate='"+bean.getCloseDate()+"' and company in ('"+ bean.getCompany() +"')",String.class);
			          jvnumber=jdbcTemplate.queryForObject("select distinct jvnumber from robcosamounts where null_or_empty(closedate)=false and closedate='"+bean.getCloseDate()+"' and company in ('"+ bean.getCompany() +"')",String.class);
					}
					
					beanNew.setCost1Bean(listbean1);
					beanNew.setCloseDate(closedate1);
					beanNew.setJvnumber(jvnumber);
			//	beanNew.setCloseDate(closedate1);
			//	beanNew.setJvnumber(jvnumber);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}
	
	
	@Override
	public List<UnfinishedvoyageBean> getviewincreportDetails(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageBean beanNew = new UnfinishedvoyageBean();
	
		List<UnfinishedvoyageBean> beanList12 = new ArrayList<>();
		
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		try {
			String sql = "";
			String whereCond = "";
			String identity = "";String identity1 = "";
			String groupBy = "";
			String query = "set datestyle to DMY" ;
			String groupcode="'40%','70%'";
			bean.setGroupCode(groupcode);
			jdbcTemplate.execute(query);
			String date=bean.getMonth()+"/"+bean.getYear();
			String tilldate=bean.getTillDate();
			if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				//groupBy= " ,sg ";
				whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
			}
			String closedate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"', 'mm/yyyy') + INTERVAL '1 month' - INTERVAL '1 day' + INTERVAL '1 day'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
			
			
		
			
			String voyage= jdbcTemplate.queryForObject("with vye as( select distinct voyage_no   from pl_completed_voyages pcv where year in(select distinct max(year) from pl_completed_voyages where (year in ('"+bean.getYear()+"'))) and month in(select distinct max(month) from pl_completed_voyages where (month in('"+bean.getMonth()+"'))) "
					+ "			union "
					+ "			select  distinct gl.voyage_code AS voyage_no from general_ledger gl inner join profit_loss_vsl_servise_gfs_group_names plvssgn on plvssgn.acct_head_code =gl.account_head WHERE extract(year from gl.ledger_dt)=('"+bean.getYear()+"') and extract(month from gl.ledger_dt)=('"+bean.getMonth()+"') AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ('"+bean.getYear()+"') and TO_CHAR(avt.completion_date::timestamp, 'MM') <  ('"+bean.getMonth()+"') order by voyage_no ) group by gl.voyage_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  voyage_no) "
					+ "			select string_agg(voyage_no,',') as voyage_no from vye order by voyage_no",String.class);			
			String[] lCompany= voyage.split(",");
			String voycode = "";
			if (lCompany.length >=1) {
				for (int i = 0; i < lCompany.length; i++) {
					if (voycode == "") {
						voycode = "'" + lCompany[i] + "'";
					} else {
						voycode += "," + "'" + lCompany[i] + "'";
					}
				}
			}
			
			 if (voycode != null && !voycode.isEmpty()) {
				groupBy= " voyage_no,sector_id ";
					whereCond += " and voyage_no IN ("+voycode+") and voucher_dt between to_date('"+closedate+"','dd/mm/yyyy')  and to_date('"+tilldate+"','dd/mm/yyyy')  and sector_id not in (select sector_id from vw_operation_expenses_unfnished('"+voyage+"') where sector_id in ('CCG SERVICE') and voucher_dt between to_date('"+closedate+"','dd/mm/yyyy')  and to_date('"+tilldate+"','dd/mm/yyyy')) ";
				}
			
			 if(bean.getCompany()!=null && !bean.getCompany().isEmpty() && !bean.getCompany().equalsIgnoreCase("ALL")){
				 whereCond +="and company_id in ('"+ bean.getCompany() +"')";
				 }
			 

if(bean.getCompany().equalsIgnoreCase("ALL")){
				 whereCond +=" and company_id in ('C0001','C0028') ";
			 }
			
			sql = "select voyage_no as voyageId,sector_id as sector,COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance," + groupBy
					+ " from ( select voyage_no,sector_id,sum(cr) cr, sum(dr) dr from vw_operation_expenses_unfnished('"+voyage+"') VW ";
			sql += whereCond +  " group by" + groupBy + ") T1 "+ " "+   "";
			/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
				identity = " where ";
				sql += identity + " AH='" + bean.getAccountCode() + "'";
			}*/
			
			sql += " order by voyage_no";
			
			/*mainReport = jdbcTemplate
					.query(UnfinishedvoyageQueryUtil.GET_MAIN_REPORT(bean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			
			beanLmainReportist = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			System.out.println("Revenue"+sql);
			
			
			for (UnfinishedvoyageBean objTrialBalanceSGBean : beanLmainReportist) {
				List<UnfinishedvoyageBean> beanList11 = new ArrayList<>();
				List<UnfinishedvoyageBean> beanList14 = new ArrayList<>();
				objTrialBalanceSGBean.setCloseDate(closedate);
				objTrialBalanceSGBean.setTillDate(bean.getTillDate());
				objTrialBalanceSGBean.setMonth(bean.getMonth());
				objTrialBalanceSGBean.setYear(bean.getYear());
				objTrialBalanceSGBean.setCompany(bean.getCompany());
				beanList11=getSubReportrevenue1(objTrialBalanceSGBean);
				for(UnfinishedvoyageBean objTrialBalanceAHBean:beanList11){
					List<UnfinishedvoyageBean> beanList13 = new ArrayList<>();
					objTrialBalanceAHBean.setCloseDate(closedate);
					objTrialBalanceAHBean.setTillDate(bean.getTillDate());
					objTrialBalanceAHBean.setMonth(bean.getMonth());
					objTrialBalanceAHBean.setYear(bean.getYear());
					objTrialBalanceAHBean.setCompany(bean.getCompany());
					objTrialBalanceAHBean.setVoyageId(objTrialBalanceSGBean.getVoyageId());
					beanList13=getSubReport(objTrialBalanceAHBean);
					objTrialBalanceAHBean.setSubreportrevin(beanList13);
					beanList14.add(objTrialBalanceAHBean);
				}
				
				objTrialBalanceSGBean.setSubreportrev1(beanList14);
				beanList12.add(objTrialBalanceSGBean);
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanList12;
	}
	
	
	@Override
	public List<UnfinishedvoyageBean> getviewincreportDetailsuf(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageBean beanNew = new UnfinishedvoyageBean();
		
		List<UnfinishedvoyageBean> beanList12 = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		try {
			String sql = "";
			String whereCond = "";
			String identity = "";String identity1 = "";
			String groupBy = "";
			String query = "set datestyle to DMY" ;
			String groupcode="'40%','70%'";
			bean.setGroupCode(groupcode);
			jdbcTemplate.execute(query);
			String closedate=bean.getCloseDate()+" 23:59";	
			if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				//groupBy= " ,sg ";
				whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
			}
			
			String voyage= jdbcTemplate.queryForObject(UnfinishedvoyageQueryUtil.revenuevoyage,new Object[] {closedate},String.class);
			String[] lCompany= voyage.split(",");
			String voycode = "";
			if (lCompany.length >=1) {
				for (int i = 0; i < lCompany.length; i++) {
					if (voycode == "") {
						voycode = "'" + lCompany[i] + "'";
					} else {
						voycode += "," + "'" + lCompany[i] + "'";
					}
				}
			}
			
		/*	 if (voycode != null && !voycode.isEmpty()) {
				groupBy= " voyage_no,sector_id ";
					whereCond += " and voyage_no IN ("+voycode+") and voucher_dt::date<= to_timestamp('"+closedate+"', 'DD-MM-YYYY HH24:MI') ";
					
				}
			 
			 if(bean.getCompany()!=null && !bean.getCompany().isEmpty()){
				 whereCond +=" and company_id in ('"+ bean.getCompany() +"')";
				 }
			
			sql = "select voyage_no as voyageId,sector_id as sector,COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance," + groupBy
					+ " from ( select voyage_no,sector_id,sum(cr) cr, sum(dr) dr from vw_operation_expenses_unfnished('"+voyage+"') VW ";
			sql += whereCond +  " group by" + groupBy + ") T1 "+ " "+   "";
			if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
				identity = " where ";
				sql += identity + " AH='" + bean.getAccountCode() + "'";
			}
			
			sql += " order by voyage_no";*/
			
		//	sql="select * from fn_unfinished_voyage_list('"+voyage+"','"+voycode+"')";
			
			
			sql=	
			""
			+ "with voy as(select voyage_no as voyageId,sector_id as sector,COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance, voyage_no,sector_id,company_id 					from ( select voyage_no,sector_id,sum(cr) cr, sum(dr) dr,company_id from vw_operation_expenses_unfnished('"+voyage+"') VW 					 			 where sg  LIKE ANY(ARRAY['40%','70%']) and voyage_no IN ("+voycode+") and voucher_dt::date<= to_timestamp('"+closedate+"', 'DD-MM-YYYY HH24:MI')  group by  voyage_no,sector_id,company_id ) T1) "
			+ " "
			+ "   ,acc as(select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance,AH accoundHead ,sg,voyage_no,company_id from ( select AH,sum(cr) cr, sum(dr) dr,sg,voyage_no,company_id from vw_operation_expenses_unfnished('"+voyage+"') VW where sg  LIKE ANY(ARRAY['40%','70%']) and voucher_dt::date<= to_timestamp('"+closedate+"', 'DD-MM-YYYY HH24:MI') group by ah,sg,voyage_no,company_id) T1 left outer join  Account_head_master A on AH = ACCT_HEAD_CODE) "
			+ "   ,voydtl as (select AH accountNo,a.acct_head_name as accountName, to_char(voucher_dt,'dd/mm/yyyy') voucherDate,voucher_no voucherNo,desciption description,payername payerName,COALESCE(cr,0) usdCredit,COALESCE(dr,0) usdDebit,vessel_id vesselCode,voyage voyageId,pol as polport,pod as podport,podSeq,polSeq,case when null_or_empty(polSeq)  then pol else  polSeq || '-' || pol end as pol,case  when null_or_empty(podSeq)  then pod else  podSeq || '-' || pod end as pod,acc.company_id from vw_operation_expenses_unfinished_voy('"+voyage+"') IE left outer join  Account_head_master A on AH = ACCT_HEAD_CODE join acc on acc.voyage_no=voyage and acc.accountNo=AH and acc.company_id=IE.company_id  where voucher_dt::date <=to_date('"+closedate+"','dd/mm/yyyy') order by AH, voucher_no) "
			+ " "
			+ " "
			+ "    , Res as (    select voyageid, '' accountNo, '' accountName,'' as voucherdate,'+' as seq,sector,'' as voucherno,'' as description,'' as payername,usdcredit,usddebit,balance    ,'' as vesselcode,voyage_no,sector_id,'' as polport,'' as podport,'' as podseq,'' as pol,'' as pod,company_id from voy    union all    select voyage_no as voyageid,accountNo, accountName,'' as voucherdate,'++' as seq,'' as sector,'' as voucherno,'' as description,'' as payername,usdcredit,usddebit,balance,'' as vesselcode,    voyage_no,'' as sector_id,'' as polport,'' as podport,'' as podseq,'' as pol,'' as pod,company_id from acc    union all    select voyageid,accountNo, accountName,voucherdate, '+++' as seq,'' as sector,voucherno,description,payername,usdcredit,usddebit,0 as balance,vesselcode,voyageid,polport,podport,podseq,polseq,pol,pod,company_id  from voydtl ) select * from res where company_id in ('"+ bean.getCompany() +"') order by voyageid,accountno,voucherdate";
			
			/*mainReport = jdbcTemplate
					.query(UnfinishedvoyageQueryUtil.GET_MAIN_REPORT(bean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			
			beanList12 = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			System.out.println("Revenue"+sql);
			
			
			/*for (UnfinishedvoyageBean objTrialBalanceSGBean : beanLmainReportist) {
				objTrialBalanceSGBean.setCloseDate(bean.getCloseDate());
				beanList11=getSubReportrevenue1uf(objTrialBalanceSGBean);
				objTrialBalanceSGBean.setSubreportrev1uf(beanList11);
				beanList12.add(objTrialBalanceSGBean);
			}*/
			
		/*	for (UnfinishedvoyageBean objTrialBalanceSGBean : beanLmainReportist) {
				List<UnfinishedvoyageBean> beanList11 = new ArrayList<>();
				List<UnfinishedvoyageBean> beanList14 = new ArrayList<>();
				objTrialBalanceSGBean.setCloseDate(bean.getCloseDate());
				objTrialBalanceSGBean.setCompany(bean.getCompany());
				beanList11=getSubReportrevenue1uf(objTrialBalanceSGBean);
				for(UnfinishedvoyageBean objTrialBalanceAHBean:beanList11){
					List<UnfinishedvoyageBean> beanList13 = new ArrayList<>();
					objTrialBalanceAHBean.setCloseDate(bean.getCloseDate());
					objTrialBalanceAHBean.setCompany(bean.getCompany());
					objTrialBalanceAHBean.setVoyageId(objTrialBalanceSGBean.getVoyageId());
					beanList13=getSubReportuf(objTrialBalanceAHBean);
					objTrialBalanceAHBean.setSubreportrevinuf(beanList13);
					beanList14.add(objTrialBalanceAHBean);
				}
				
				objTrialBalanceSGBean.setSubreportrev1uf(beanList14);
				beanList12.add(objTrialBalanceSGBean);
			}*/
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanList12;
	}
	
	
	
	@Override
	public List<UnfinishedvoyageBean> getviewexpreportDetails(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageBean beanNew = new UnfinishedvoyageBean();
		
		List<UnfinishedvoyageBean> beanList12 = new ArrayList<>();
	
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		
		try {
			String sql = "";
			String whereCond = "";
			String identity = "";String identity1 = "";
			String groupBy = "";
			String query = "set datestyle to DMY" ;
			String groupcode="'50%','60%','80%'";
			bean.setGroupCode(groupcode);
			jdbcTemplate.execute(query);
			String date=bean.getMonth()+"/"+bean.getYear();
			String tilldate=bean.getTillDate();	

			if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				//groupBy= " ,sg ";
				whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
			}
			String closedate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"', 'mm/yyyy') + INTERVAL '1 month' - INTERVAL '1 day' + INTERVAL '1 day'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
			
			
		
			String voyage= jdbcTemplate.queryForObject("with vye as( select distinct voyage_no   from pl_completed_voyages pcv where year in(select distinct max(year) from pl_completed_voyages where (year in ('"+bean.getYear()+"'))) and month in(select distinct max(month) from pl_completed_voyages where (month in('"+bean.getMonth()+"'))) "
					+ "			union "
					+ "			select  distinct gl.voyage_code AS voyage_no from general_ledger gl inner join profit_loss_vsl_servise_gfs_group_names plvssgn on plvssgn.acct_head_code =gl.account_head WHERE extract(year from gl.ledger_dt)=('"+bean.getYear()+"') and extract(month from gl.ledger_dt)=('"+bean.getMonth()+"') AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ('"+bean.getYear()+"') and TO_CHAR(avt.completion_date::timestamp, 'MM') <  ('"+bean.getMonth()+"') order by voyage_no ) group by gl.voyage_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  voyage_no) "
					+ "			select string_agg(voyage_no,',') as voyage_no from vye order by voyage_no",String.class);			String[] lCompany= voyage.split(",");
			String voycode = "";
			if (lCompany.length >=1) {
				for (int i = 0; i < lCompany.length; i++) {
					if (voycode == "") {
						voycode = "'" + lCompany[i] + "'";
					} else {
						voycode += "," + "'" + lCompany[i] + "'";
					}
				}
			}
			
			 if (voycode != null && !voycode.isEmpty()) {
				groupBy= " voyage_no,sector_id ";
					whereCond += " and voyage_no IN ("+voycode+") and voucher_dt between to_date('"+closedate+"','dd/mm/yyyy')  and to_date('"+tilldate+"','dd/mm/yyyy') and sector_id not in (select sector_id from vw_operation_expenses_unfnished('"+voyage+"') where sector_id in ('CCG SERVICE') and voucher_dt between to_date('"+closedate+"','dd/mm/yyyy')  and to_date('"+tilldate+"','dd/mm/yyyy')) ";
				}
			 
			 if(bean.getCompany()!=null && !bean.getCompany().isEmpty() && !bean.getCompany().equalsIgnoreCase("ALL")){
				 whereCond +="and company_id in ('"+ bean.getCompany() +"')";
				 }
			 
			 if(bean.getCompany().equalsIgnoreCase("ALL")){
				 whereCond +=" and company_id in ('C0001','C0028') ";
			 }
			
			sql = "select voyage_no as voyageId,sector_id as sector,COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance," + groupBy
					+ " from ( select voyage_no,sector_id,sum(cr) cr, sum(dr) dr from vw_operation_expenses_unfnished('"+voyage+"') VW ";
			sql += whereCond +  " group by" + groupBy + ") T1 "+ " "+   "";
			/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
				identity = " where ";
				sql += identity + " AH='" + bean.getAccountCode() + "'";
			}*/
			
			sql += " order by voyage_no";
			
			/*mainReport = jdbcTemplate
					.query(UnfinishedvoyageQueryUtil.GET_MAIN_REPORT(bean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			
			beanLmainReportist = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			System.out.println("Revenue"+sql);
			
			
		/*	for (UnfinishedvoyageBean objTrialBalanceSGBean : beanLmainReportist) {
				objTrialBalanceSGBean.setCloseDate(closedate);
				objTrialBalanceSGBean.setTillDate(bean.getTillDate());
				objTrialBalanceSGBean.setMonth(bean.getMonth());
				objTrialBalanceSGBean.setYear(bean.getYear());
				objTrialBalanceSGBean.setCompany(bean.getCompany());
				beanList11=getSubReportcost1(objTrialBalanceSGBean);
				
				objTrialBalanceSGBean.setSubreportrev1(beanList11);
				beanList12.add(objTrialBalanceSGBean);
			}*/
			
			
			for (UnfinishedvoyageBean objTrialBalanceSGBean : beanLmainReportist) {
				List<UnfinishedvoyageBean> beanList11 = new ArrayList<>();
				List<UnfinishedvoyageBean> beanList14 = new ArrayList<>();
				objTrialBalanceSGBean.setCloseDate(closedate);
				objTrialBalanceSGBean.setTillDate(bean.getTillDate());
				objTrialBalanceSGBean.setMonth(bean.getMonth());
				objTrialBalanceSGBean.setYear(bean.getYear());
				objTrialBalanceSGBean.setCompany(bean.getCompany());
				beanList11=getSubReportcost1(objTrialBalanceSGBean);
				for(UnfinishedvoyageBean objTrialBalanceAHBean:beanList11){
					List<UnfinishedvoyageBean> beanList13 = new ArrayList<>();
					objTrialBalanceAHBean.setCloseDate(closedate);
					objTrialBalanceAHBean.setTillDate(bean.getTillDate());
					objTrialBalanceAHBean.setMonth(bean.getMonth());
					objTrialBalanceAHBean.setYear(bean.getYear());
					objTrialBalanceAHBean.setCompany(bean.getCompany());
					objTrialBalanceAHBean.setVoyageId(objTrialBalanceSGBean.getVoyageId());
					beanList13=getSubReport(objTrialBalanceAHBean);
					objTrialBalanceAHBean.setSubreportrevex(beanList13);
					beanList14.add(objTrialBalanceAHBean);
				}
				
				objTrialBalanceSGBean.setSubreportrev1(beanList14);
				beanList12.add(objTrialBalanceSGBean);
			}
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanList12;
	}
	
	
	
	@Override
	public List<UnfinishedvoyageBean> getviewexpreportDetailsuf(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageBean beanNew = new UnfinishedvoyageBean();
		//List<UnfinishedvoyageBean> beanList11 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanList12 = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		try {
			String sql = "";
			String whereCond = "";
			String identity = "";String identity1 = "";
			String groupBy = "";
			String query = "set datestyle to DMY" ;
			String groupcode="'50%','60%','80%'";
			bean.setGroupCode(groupcode);
			jdbcTemplate.execute(query);
			String closedate=bean.getCloseDate()+" 23:59";	
			if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				//groupBy= " ,sg ";
				whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
			}
			
			String voyage= jdbcTemplate.queryForObject(UnfinishedvoyageQueryUtil.costvoyage,new Object[] {closedate},String.class);
			String[] lCompany= voyage.split(",");
			String voycode = "";
			if (lCompany.length >=1) {
				for (int i = 0; i < lCompany.length; i++) {
					if (voycode == "") {
						voycode = "'" + lCompany[i] + "'";
					} else {
						voycode += "," + "'" + lCompany[i] + "'";
					}
				}
			}
			
	/*		 if (voycode != null && !voycode.isEmpty()) {
				groupBy= " voyage_no,sector_id ";
					whereCond += " and voyage_no IN ("+voycode+") and voucher_dt::date<= to_timestamp('"+closedate+"', 'DD-MM-YYYY HH24:MI') ";
				}
			 
			 if(bean.getCompany()!=null && !bean.getCompany().isEmpty()){
				 whereCond +=" and company_id in ('"+ bean.getCompany() +"')";
				 }
			
			sql = "select voyage_no as voyageId,sector_id as sector,COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance," + groupBy
					+ " from ( select voyage_no,sector_id,sum(cr) cr, sum(dr) dr from vw_operation_expenses_unfnished('"+voyage+"') VW  ";
			sql += whereCond +  " group by" + groupBy + ") T1 "+ " "+   "";
			if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
				identity = " where ";
				sql += identity + " AH='" + bean.getAccountCode() + "'";
			}
			
			sql += " order by voyage_no";*/
			
			/*mainReport = jdbcTemplate
					.query(UnfinishedvoyageQueryUtil.GET_MAIN_REPORT(bean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			
			
			sql=	
			""
			+ "with voy as(select voyage_no as voyageId,sector_id as sector,COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance, voyage_no,sector_id,company_id 					from ( select voyage_no,sector_id,sum(cr) cr, sum(dr) dr,company_id from vw_operation_expenses_unfnished('"+voyage+"') VW 					 			 where sg  LIKE ANY(ARRAY['50%','60%','80%']) and voyage_no IN ("+voycode+") and voucher_dt::date<= to_timestamp('"+closedate+"', 'DD-MM-YYYY HH24:MI')  group by  voyage_no,sector_id,company_id ) T1) "
			+ " "
			+ "   ,acc as(select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance,AH accoundHead ,sg,voyage_no,company_id from ( select AH,sum(cr) cr, sum(dr) dr,sg,voyage_no,company_id from vw_operation_expenses_unfnished('"+voyage+"') VW where sg  LIKE ANY(ARRAY['50%','60%','80%']) and voucher_dt::date<= to_timestamp('"+closedate+"', 'DD-MM-YYYY HH24:MI') group by ah,sg,voyage_no,company_id) T1 left outer join  Account_head_master A on AH = ACCT_HEAD_CODE) "
			+ "   ,voydtl as (select AH accountNo,a.acct_head_name as accountName, to_char(voucher_dt,'dd/mm/yyyy') voucherDate,voucher_no voucherNo,desciption description,payername payerName,COALESCE(cr,0) usdCredit,COALESCE(dr,0) usdDebit,vessel_id vesselCode,voyage voyageId,pol as polport,pod as podport,podSeq,polSeq,case when null_or_empty(polSeq)  then pol else  polSeq || '-' || pol end as pol,case  when null_or_empty(podSeq)  then pod else  podSeq || '-' || pod end as pod,acc.company_id from vw_operation_expenses_unfinished_voy('"+voyage+"') IE left outer join  Account_head_master A on AH = ACCT_HEAD_CODE join acc on acc.voyage_no=voyage and acc.accountNo=AH and acc.company_id=IE.company_id  where voucher_dt::date <=to_date('"+closedate+"','dd/mm/yyyy') order by AH, voucher_no) "
			+ " "
			+ " "
			+ "    , Res as (    select voyageid, '' accountNo, '' accountName,'' as voucherdate,'+' as seq,sector,'' as voucherno,'' as description,'' as payername,usdcredit,usddebit,balance    ,'' as vesselcode,voyage_no,sector_id,'' as polport,'' as podport,'' as podseq,'' as pol,'' as pod,company_id from voy    union all    select voyage_no as voyageid,accountNo, accountName,'' as voucherdate,'++' as seq,'' as sector,'' as voucherno,'' as description,'' as payername,usdcredit,usddebit,balance,'' as vesselcode,    voyage_no,'' as sector_id,'' as polport,'' as podport,'' as podseq,'' as pol,'' as pod,company_id from acc    union all    select voyageid,accountNo, accountName,voucherdate, '+++' as seq,'' as sector,voucherno,description,payername,usdcredit,usddebit,0 as balance,vesselcode,voyageid,polport,podport,podseq,polseq,pol,pod,company_id  from voydtl ) select * from res where company_id in ('"+ bean.getCompany() +"') order by voyageid,accountno,voucherdate";
			
			beanList12 = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			System.out.println("Revenue"+sql);
			
			
			/*for (UnfinishedvoyageBean objTrialBalanceSGBean : beanLmainReportist) {
				objTrialBalanceSGBean.setCloseDate(bean.getCloseDate());
				beanList11=getSubReportcost1uf(objTrialBalanceSGBean);
				objTrialBalanceSGBean.setSubreportrev1uf(beanList11);
				beanList12.add(objTrialBalanceSGBean);
			}*/
			
			/*for (UnfinishedvoyageBean objTrialBalanceSGBean : beanLmainReportist) {
				List<UnfinishedvoyageBean> beanList11 = new ArrayList<>();
				List<UnfinishedvoyageBean> beanList14 = new ArrayList<>();
				objTrialBalanceSGBean.setCloseDate(bean.getCloseDate());
				objTrialBalanceSGBean.setCompany(bean.getCompany());
				beanList11=getSubReportcost1uf(objTrialBalanceSGBean);
				for(UnfinishedvoyageBean objTrialBalanceAHBean:beanList11){
					List<UnfinishedvoyageBean> beanList13 = new ArrayList<>();
					objTrialBalanceAHBean.setCloseDate(bean.getCloseDate());
					objTrialBalanceAHBean.setCompany(bean.getCompany());
					objTrialBalanceAHBean.setVoyageId(objTrialBalanceSGBean.getVoyageId());
					beanList13=getSubReportuf(objTrialBalanceAHBean);
					objTrialBalanceAHBean.setSubreportreveufx(beanList13);
					beanList14.add(objTrialBalanceAHBean);
				}
				
				objTrialBalanceSGBean.setSubreportrev1uf(beanList14);
				beanList12.add(objTrialBalanceSGBean);
			}*/
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanList12;
	}
	
	
	
	
	
	
	
	@Override
	public UnfinishedvoyageResultBean generateviewincomeDetails(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean beanNew = new UnfinishedvoyageResultBean();
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		try {
			String sql = "";
			String whereCond = "";
			String identity = "";String identity1 = "";
			String groupBy = "";
			String query = "set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			String date=bean.getMonth()+"/"+bean.getYear();
			String closedate1="";
			String jvnumber="";
			String tilldate=bean.getTillDate();	
			if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				//groupBy= " ,sg ";
				whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
			}
			
			
			
			String closedate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"', 'mm/yyyy') + INTERVAL '1 month' - INTERVAL '1 day' + INTERVAL '1 day'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
			
			

			
			
			
			
			String voyage= jdbcTemplate.queryForObject("with vye as( select distinct voyage_no   from pl_completed_voyages pcv where year in(select distinct max(year) from pl_completed_voyages where (year in ('"+bean.getYear()+"'))) and month in(select distinct max(month) from pl_completed_voyages where (month in('"+bean.getMonth()+"'))) "
					+ "			union "
					+ "			select  distinct gl.voyage_code AS voyage_no from general_ledger gl inner join profit_loss_vsl_servise_gfs_group_names plvssgn on plvssgn.acct_head_code =gl.account_head WHERE extract(year from gl.ledger_dt)=('"+bean.getYear()+"') and extract(month from gl.ledger_dt)=('"+bean.getMonth()+"') AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ('"+bean.getYear()+"') and TO_CHAR(avt.completion_date::timestamp, 'MM') <  ('"+bean.getMonth()+"') order by voyage_no ) group by gl.voyage_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  voyage_no) "
					+ "			select string_agg(voyage_no,',') as voyage_no from vye order by voyage_no",String.class);	
			String[] lCompany= voyage.split(",");
			String voycode = "";
			if (lCompany.length >=1) {
				for (int i = 0; i < lCompany.length; i++) {
					if (voycode == "") {
						voycode = "'" + lCompany[i] + "'";
					} else {
						voycode += "," + "'" + lCompany[i] + "'";
					}
				}
			}
		
			 if (voycode != null && !voycode.isEmpty()) {
				groupBy= " voyage_no,sector_id ";
					whereCond += " and voyage_no IN ("+voycode+") and voucher_dt between to_date('"+closedate+"','dd/mm/yyyy')  and to_date('"+tilldate+"','dd/mm/yyyy') and sector_id not in (select sector_id from vw_operation_expenses_unfnished('"+voyage+"') where sector_id in ('CCG SERVICE') and voucher_dt between to_date('"+closedate+"','dd/mm/yyyy')  and to_date('"+tilldate+"','dd/mm/yyyy')) ";
				}
			 
			 if(bean.getCompany()!=null && !bean.getCompany().isEmpty() && !bean.getCompany().equalsIgnoreCase("ALL")){
				 whereCond +="and company_id in ('"+ bean.getCompany() +"')";
				 }
			 
			 
			 if(bean.getCompany().equalsIgnoreCase("ALL")){
				 whereCond +=" and company_id in ('C0001','C0028') ";
			 }
			 
			 
			
			sql = "select voyage_no as voyageId,sector_id as sector, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance," + groupBy
					+ " from ( select voyage_no,sector_id,sum(cr) cr, sum(dr) dr from vw_operation_expenses_unfnished('"+voyage+"') VW ";
			sql += whereCond +  " group by" + groupBy + ") T1 "+ " "+   "";
			/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
				identity = " where ";
				sql += identity + " AH='" + bean.getAccountCode() + "'";
			}*/
			
			sql += " order by voyage_no";
			
			/*mainReport = jdbcTemplate
					.query(UnfinishedvoyageQueryUtil.GET_MAIN_REPORT(bean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			
			beanLmainReportist = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			
			int count=jdbcTemplate.queryForObject("select count(closedate) from comjvrevamount where closedate='"+closedate+"' and company in ('"+ bean.getCompany() +"')",Integer.class);
			if(count>0){
	          closedate1=jdbcTemplate.queryForObject("select distinct closedate from comjvrevamount where null_or_empty(closedate)=false and closedate='"+closedate+"' and company in ('"+ bean.getCompany() +"')",String.class);
	          jvnumber=jdbcTemplate.queryForObject("select distinct jvnumber from comjvrevamount where null_or_empty(closedate)=false and closedate='"+closedate+"' and company in ('"+ bean.getCompany() +"')",String.class);
			}
			
			
			System.out.println("Revenue"+sql);
			beanNew.setListBean(beanLmainReportist);
			beanNew.setCostBean(beanList1);
			beanNew.setCloseDate(closedate1);
			beanNew.setJvnumber(jvnumber);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}
	
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostcomp(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
					listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.compcost,new Object[] {closedate}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));

	


					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	
	@Override
	public UnfinishedvoyageResultBean getviewcostDetails(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean beanNew = new UnfinishedvoyageResultBean();
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		try {
			String sql = "";
			String whereCond = "";
			String identity = "";String identity1 = "";
			String groupBy = "";
			String query = "set datestyle to DMY" ;
			String closedate1="";
			String jvnumber="";
			jdbcTemplate.execute(query);
			String closedate=bean.getCloseDate()+" 23:59";	
			if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				//groupBy= " ,sg ";
				whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
			}
			
			String voyage= jdbcTemplate.queryForObject(UnfinishedvoyageQueryUtil.costvoyage,new Object[] {closedate},String.class);
			String[] lCompany= voyage.split(",");
			String voycode = "";
			if (lCompany.length >=1) {
				for (int i = 0; i < lCompany.length; i++) {
					if (voycode == "") {
						voycode = "'" + lCompany[i] + "'";
					} else {
						voycode += "," + "'" + lCompany[i] + "'";
					}
				}
			}
			
			 if (voycode != null && !voycode.isEmpty()) {
				groupBy= " voyage_no,sector_id ";
					whereCond += " and voyage_no IN ("+voycode+") and voucher_dt::date<= to_date('"+closedate+"', 'DD-MM-YYYY HH24:MI')";
				}
			 
			 if(bean.getCompany()!=null && !bean.getCompany().isEmpty()){
				 whereCond +=" and company_id in ('"+ bean.getCompany() +"')";
				 }
			
			 sql = "select voyage_no as voyageId, sector_id as sector,COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance," + groupBy
						+ " from ( select voyage_no,sector_id,sum(cr) cr, sum(dr) dr from vw_operation_expenses_unfnished('"+voyage+"') VW ";
				sql += whereCond +  " group by" + groupBy + ") T1 "+ " "+   "";
				/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
					identity = " where ";
					sql += identity + " AH='" + bean.getAccountCode() + "'";
				}*/
				
				sql += " order by voyage_no";
			
			/*mainReport = jdbcTemplate
					.query(UnfinishedvoyageQueryUtil.GET_MAIN_REPORT(bean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			
			beanList1 = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
			
			int count=jdbcTemplate.queryForObject("select count(closedate) from ufjvcosamount where closedate='"+bean.getCloseDate()+"' and company in ('"+ bean.getCompany() +"')",Integer.class);
			if(count>0){
	          closedate1=jdbcTemplate.queryForObject("select distinct closedate from ufjvcosamount where null_or_empty(closedate)=false and closedate='"+bean.getCloseDate()+"' and company in ('"+ bean.getCompany() +"')",String.class);
	          jvnumber=jdbcTemplate.queryForObject("select distinct jvnumber from ufjvcosamount where null_or_empty(closedate)=false and closedate='"+bean.getCloseDate()+"' and company in ('"+ bean.getCompany() +"')",String.class);
			}
			System.out.println(sql);
			//beanNew.setListBean();
			beanNew.setCostBean(beanList1);
			beanNew.setCloseDate(closedate1);
			beanNew.setJvnumber(jvnumber);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}
	
	
	@Override
	public UnfinishedvoyageResultBean getviewexpenseDetails(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean beanNew = new UnfinishedvoyageResultBean();
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		try {
			String sql = "";
			String whereCond = "";
			String identity = "";String identity1 = "";
			String groupBy = "";
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			String date=bean.getMonth()+"/"+bean.getYear();
			String tilldate=bean.getTillDate();	
			String closedate1="";
			String jvnumber="";
			if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				//groupBy= " ,sg ";
				whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
			}
			
			String closedate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"', 'mm/yyyy') + INTERVAL '1 month' - INTERVAL '1 day' + INTERVAL '1 day'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
			
			
			
	
			
			
			
			String voyage= jdbcTemplate.queryForObject("with vye as( select distinct voyage_no   from pl_completed_voyages pcv where year in(select distinct max(year) from pl_completed_voyages where (year in ('"+bean.getYear()+"'))) and month in(select distinct max(month) from pl_completed_voyages where (month in('"+bean.getMonth()+"'))) "
					+ "			union "
					+ "			select  distinct gl.voyage_code AS voyage_no from general_ledger gl inner join profit_loss_vsl_servise_gfs_group_names plvssgn on plvssgn.acct_head_code =gl.account_head WHERE extract(year from gl.ledger_dt)=('"+bean.getYear()+"') and extract(month from gl.ledger_dt)=('"+bean.getMonth()+"') AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ('"+bean.getYear()+"') and TO_CHAR(avt.completion_date::timestamp, 'MM') <  ('"+bean.getMonth()+"') order by voyage_no ) group by gl.voyage_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  voyage_no) "
					+ "			select string_agg(voyage_no,',') as voyage_no from vye order by voyage_no",String.class);				String[] lCompany= voyage.split(",");
			String voycode = "";
			if (lCompany.length >=1) {
				for (int i = 0; i < lCompany.length; i++) {
					if (voycode == "") {
						voycode = "'" + lCompany[i] + "'";
					} else {
						voycode += "," + "'" + lCompany[i] + "'";
					}
				}
			}
			
			 if (voycode != null && !voycode.isEmpty()) {
				groupBy= " voyage_no,sector_id ";
					whereCond += " and voyage_no IN ("+voycode+") and voucher_dt between to_date('"+closedate+"','dd/mm/yyyy')  and to_date('"+tilldate+"','dd/mm/yyyy') and sector_id not in (select sector_id from vw_operation_expenses_unfnished('"+voyage+"') where sector_id in ('CCG SERVICE') and voucher_dt between to_date('"+closedate+"','dd/mm/yyyy')  and to_date('"+tilldate+"','dd/mm/yyyy')) ";
				}
			 
			 if(bean.getCompany()!=null && !bean.getCompany().isEmpty() && !bean.getCompany().equalsIgnoreCase("ALL")){
				 whereCond +="and company_id in ('"+ bean.getCompany() +"')";
				 }
			 
			 if(bean.getCompany().equalsIgnoreCase("ALL")){
				 whereCond +=" and company_id in ('C0001','C0028') ";
			 }	
			
			 sql = "select voyage_no as voyageId,sector_id as sector,COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance," + groupBy
						+ " from ( select voyage_no,sector_id,sum(cr) cr, sum(dr) dr from vw_operation_expenses_unfnished('"+voyage+"') VW ";
				sql += whereCond +  " group by" + groupBy + ") T1 "+ " "+   "";
				/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
					identity = " where ";
					sql += identity + " AH='" + bean.getAccountCode() + "'";
				}*/
				
				sql += " order by voyage_no";
			
			/*mainReport = jdbcTemplate
					.query(UnfinishedvoyageQueryUtil.GET_MAIN_REPORT(bean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			
			beanList1 = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
			
			int count=jdbcTemplate.queryForObject("select count(closedate) from comjvcosamount where closedate='"+closedate+"' and company in ('"+ bean.getCompany() +"')",Integer.class);
			if(count>0){
	          closedate1=jdbcTemplate.queryForObject("select distinct closedate from comjvcosamount where null_or_empty(closedate)=false and closedate='"+closedate+"' and company in ('"+ bean.getCompany() +"')",String.class);
	          jvnumber=jdbcTemplate.queryForObject("select distinct jvnumber from comjvcosamount where null_or_empty(closedate)=false and closedate='"+closedate+"' and company in ('"+ bean.getCompany() +"')",String.class);
			}
			
			//beanNew.setListBean();
			beanNew.setCostBean(beanList1);
			beanNew.setJvnumber(jvnumber);
			beanNew.setClosedate1(closedate);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}
	
	
	
	@Override
	public UnfinishedvoyageResultBean getSubReportrevenue(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean beanNew = new UnfinishedvoyageResultBean();
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String sql= "";
			String whereCond = "";
			String identity = "";String identity1 = "";
			String groupBy = "";
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			String closedate=bean.getCloseDate()+" 23:59";	
			if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				groupBy= " ,sg ";
				whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
			}
			
		/*	String voyage= jdbcTemplate.queryForObject(UnfinishedvoyageQueryUtil.revenuevoyage,new Object[] {closedate},String.class);
			String[] lCompany= voyage.split(",");
			String voycode = "";
			if (lCompany.length >=1) {
				for (int i = 0; i < lCompany.length; i++) {
					if (voycode == "") {
						voycode = "'" + lCompany[i] + "'";
					} else {
						voycode += "," + "'" + lCompany[i] + "'";
					}
				}
			}*/
			
			 if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
					//groupBy+= " ,voyage_no ";
					whereCond += " and voyage_no IN ('"+bean.getVoyageId()+"') and voucher_dt::date<= to_date('"+closedate+"', 'DD-MM-YYYY HH24:MI')";
				}
			 
			 if(bean.getCompany()!=null && !bean.getCompany().isEmpty()){
				 whereCond +=" and company_id in ('"+ bean.getCompany() +"')";
				 }
			 
			 String accountCode = "";
				if (bean.getAccountNo().indexOf(",") == -1) {
					accountCode = "'" + bean.getAccountNo() + "'";
				} else {
					accountCode = bean.getAccountNo();
				}
				
				if(!userDetails.getUserId().equals("M001")){
					//	sql += " and COMPANY_ID='" + userDetails.getCompanyCode() + "' ";
						sql += "and COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' )";
					}
					
			
		
			
			
			
			sql = "select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance ," + "AH accoundHead " + groupBy
					+ " from ( select AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses_unfnished('"+bean.getVoyageId()+"') VW ";
			sql += whereCond +  " group by ah " + groupBy + ") T1 "+ " "+   " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE ";
			/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
				identity = " where ";
				sql += identity + " AH='" + bean.getAccountCode() + "'";
			}*/
			sql += " order by sg,accountno";
			
			
			/*mainReport = jdbcTemplate
					.query(UnfinishedvoyageQueryUtil.GET_MAIN_REPORT(bean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			
			beanList = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			System.out.println(sql);
			//beanNew.setListBean();
			beanNew.setSubReportrevenue(beanList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}
	
	
	
	@Override
	public UnfinishedvoyageResultBean getSubReportrevenuecomp(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean beanNew = new UnfinishedvoyageResultBean();
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String sql= "";
			String whereCond = "";
			String identity = "";String identity1 = "";
			String groupBy = "";
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			String date=bean.getMonth()+"/"+bean.getYear();
			String tilldate=bean.getTillDate();	
			if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				groupBy= " ,sg ";
				whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
			}
			String closedate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"', 'mm/yyyy') + INTERVAL '1 month' - INTERVAL '1 day' + INTERVAL '1 day'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
		/*	String voyage= jdbcTemplate.queryForObject(UnfinishedvoyageQueryUtil.revenuevoyage,new Object[] {closedate},String.class);
			String[] lCompany= voyage.split(",");
			String voycode = "";
			if (lCompany.length >=1) {
				for (int i = 0; i < lCompany.length; i++) {
					if (voycode == "") {
						voycode = "'" + lCompany[i] + "'";
					} else {
						voycode += "," + "'" + lCompany[i] + "'";
					}
				}
			}*/
			
			
			 if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
					//groupBy+= " ,voyage_no ";
					whereCond += " and voyage_no IN ('"+bean.getVoyageId()+"') and voucher_dt between to_date('"+closedate+"','dd/mm/yyyy')  and to_date('"+tilldate+"','dd/mm/yyyy')  ";
					
					
				}
			 
			 if(bean.getCompany()!=null && !bean.getCompany().isEmpty()){
			 }
			 
			 if(bean.getCompany().equalsIgnoreCase("ALL")){
				 whereCond +=" and company_id in ('C0001','C0028') ";
			 }
			 
			 String accountCode = "";
				if (bean.getAccountNo().indexOf(",") == -1) {
					accountCode = "'" + bean.getAccountNo() + "'";
				} else {
					accountCode = bean.getAccountNo();
				}
				
				if(!userDetails.getUserId().equals("M001")){
					//	sql += " and COMPANY_ID='" + userDetails.getCompanyCode() + "' ";
						sql += "and COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' )";
					}
					
			
		
			
			
			
			sql = "select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance ," + "AH accoundHead " + groupBy
					+ " from ( select AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses_unfnished('"+bean.getVoyageId()+"') VW ";
			sql += whereCond +  " group by ah " + groupBy + ") T1 "+ " "+   " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE ";
			/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
				identity = " where ";
				sql += identity + " AH='" + bean.getAccountCode() + "'";
			}*/
			sql += " order by sg,accountno";
			
			
			/*mainReport = jdbcTemplate
					.query(UnfinishedvoyageQueryUtil.GET_MAIN_REPORT(bean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			
			beanList = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			System.out.println(sql);
			//beanNew.setListBean();
			beanNew.setSubReportrevenue(beanList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}
	
	
	@Override
	public  List<UnfinishedvoyageBean> getSubReportrevenue1(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean beanNew = new UnfinishedvoyageResultBean();
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String sql= "";
			String whereCond = "";
			String identity = "";String identity1 = "";
			String groupBy = "";
			String query = " set datestyle to DMY" ;
			String groupcode="'40%','70%'";
			bean.setGroupCode(groupcode);
			jdbcTemplate.execute(query);
			String date=bean.getMonth()+"/"+bean.getYear();
			String tilldate=bean.getTillDate();
			if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				groupBy= " ,sg ";
				whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
			}
			
		/*	String voyage= jdbcTemplate.queryForObject(UnfinishedvoyageQueryUtil.revenuevoyage,new Object[] {closedate},String.class);
			String[] lCompany= voyage.split(",");
			String voycode = "";
			if (lCompany.length >=1) {
				for (int i = 0; i < lCompany.length; i++) {
					if (voycode == "") {
						voycode = "'" + lCompany[i] + "'";
					} else {
						voycode += "," + "'" + lCompany[i] + "'";
					}
				}
			}*/
			String closedate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"', 'mm/yyyy') + INTERVAL '1 month' - INTERVAL '1 day' + INTERVAL '1 day'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
			
			
		
			
			 if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
					//groupBy+= " ,voyage_no ";
					whereCond += " and voyage_no IN ('"+bean.getVoyageId()+"') and voucher_dt between to_date('"+closedate+"','dd/mm/yyyy')  and to_date('"+tilldate+"','dd/mm/yyyy') ";
				}
			 
			 if(bean.getCompany()!=null && !bean.getCompany().isEmpty() && !bean.getCompany().equalsIgnoreCase("ALL")){
				 whereCond +="and company_id in ('"+ bean.getCompany() +"')";
				 }
			 
			 if(bean.getCompany().equalsIgnoreCase("ALL")){
				 whereCond +=" and company_id in ('C0001','C0028') ";
			 }	
			 
			 /*String accountCode = "";
				if (bean.getAccountNo().indexOf(",") == -1) {
					accountCode = "'" + bean.getAccountNo() + "'";
				} else {
					accountCode = bean.getAccountNo();
				}*/
				
				if(!userDetails.getUserId().equals("M001")){
					//	sql += " and COMPANY_ID='" + userDetails.getCompanyCode() + "' ";
						sql += "and COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' )";
					}
					
			
		
			
			
			
			sql = "select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance ," + "AH accoundHead " + groupBy
					+ " from ( select AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses_unfnished('"+bean.getVoyageId()+"') VW ";
			sql += whereCond +  " group by ah " + groupBy + ") T1 "+ " "+   " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE ";
			/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
				identity = " where ";
				sql += identity + " AH='" + bean.getAccountCode() + "'";
			}*/
			sql += " order by sg,accountno";
			
			
			/*mainReport = jdbcTemplate
					.query(UnfinishedvoyageQueryUtil.GET_MAIN_REPORT(bean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			
			beanList = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			System.out.println(sql);
			//beanNew.setListBean();
			beanNew.setSubReportrevenue(beanList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanList;
	}
	
	
	
	@Override
	public  List<UnfinishedvoyageBean> getSubReportrevenue1uf(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean beanNew = new UnfinishedvoyageResultBean();
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String sql= "";
			String whereCond = "";
			String identity = "";String identity1 = "";
			String groupBy = "";
			String query = " set datestyle to DMY" ;
			String groupcode="'40%','70%'";
			bean.setGroupCode(groupcode);
			jdbcTemplate.execute(query);
			String closedate=bean.getCloseDate()+" 23:59";	
			if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				groupBy= " ,sg ";
				whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
			}
			
		/*	String voyage= jdbcTemplate.queryForObject(UnfinishedvoyageQueryUtil.revenuevoyage,new Object[] {closedate},String.class);
			String[] lCompany= voyage.split(",");
			String voycode = "";
			if (lCompany.length >=1) {
				for (int i = 0; i < lCompany.length; i++) {
					if (voycode == "") {
						voycode = "'" + lCompany[i] + "'";
					} else {
						voycode += "," + "'" + lCompany[i] + "'";
					}
				}
			}*/
			
			 if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
					//groupBy+= " ,voyage_no ";
					whereCond += " and voyage_no IN ('"+bean.getVoyageId()+"')  and voucher_dt::date<= to_timestamp('"+closedate+"', 'DD-MM-YYYY HH24:MI')";
				}
			 
			 if(bean.getCompany()!=null && !bean.getCompany().isEmpty()){
				 whereCond +=" and company_id in ('"+ bean.getCompany() +"')";
				 }
			 
			 /*String accountCode = "";
				if (bean.getAccountNo().indexOf(",") == -1) {
					accountCode = "'" + bean.getAccountNo() + "'";
				} else {
					accountCode = bean.getAccountNo();
				}*/
				
				if(!userDetails.getUserId().equals("M001")){
					//	sql += " and COMPANY_ID='" + userDetails.getCompanyCode() + "' ";
						sql += "and COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' )";
					}
					
			
		
			
			
			
			sql = "select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance ," + "AH accoundHead " + groupBy
					+ " from ( select AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses_unfnished('"+bean.getVoyageId()+"') VW ";
			sql += whereCond +  " group by ah " + groupBy + ") T1 "+ " "+   " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE ";
			/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
				identity = " where ";
				sql += identity + " AH='" + bean.getAccountCode() + "'";
			}*/
			sql += " order by sg,accountno";
			
			
			/*mainReport = jdbcTemplate
					.query(UnfinishedvoyageQueryUtil.GET_MAIN_REPORT(bean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			System.out.println(sql);
			beanList = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			System.out.println(sql);
			//beanNew.setListBean();
			beanNew.setSubReportrevenue(beanList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanList;
	}
	
	
	
	@Override
	public List<UnfinishedvoyageBean> getSubReportcost1(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean beanNew = new UnfinishedvoyageResultBean();
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String sql= "";
			String whereCond = "";
			String identity = "";String identity1 = "";
			String groupBy = "";
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			String groupcode="'50%','60%','80%'";
			bean.setGroupCode(groupcode);
			String date=bean.getMonth()+"/"+bean.getYear();
			String tilldate=bean.getTillDate();
			if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				groupBy= " ,sg ";
				whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
			}
			
			String closedate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"', 'mm/yyyy') + INTERVAL '1 month' - INTERVAL '1 day' + INTERVAL '1 day'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
			
			
		
		/*	String voyage= jdbcTemplate.queryForObject(UnfinishedvoyageQueryUtil.costvoyage,new Object[] {closedate},String.class);
			String[] lCompany= voyage.split(",");
			String voycode = "";
			if (lCompany.length >=1) {
				for (int i = 0; i < lCompany.length; i++) {
					if (voycode == "") {
						voycode = "'" + lCompany[i] + "'";
					} else {
						voycode += "," + "'" + lCompany[i] + "'";
					}
				}
			}*/
			
			 if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
					//groupBy+= " ,voyage_no ";
					whereCond += " and voyage_no IN ('"+bean.getVoyageId()+"') and voucher_dt between to_date('"+closedate+"','dd/mm/yyyy')  and to_date('"+tilldate+"','dd/mm/yyyy')  ";
					
					
				}
			 
			 if(bean.getCompany()!=null && !bean.getCompany().isEmpty() && !bean.getCompany().equalsIgnoreCase("ALL")){
				 whereCond +="and company_id in ('"+ bean.getCompany() +"')";
				 }
			 
			 if(bean.getCompany().equalsIgnoreCase("ALL")){
				 whereCond +=" and company_id in ('C0001','C0028') ";
			 }	
			 
			/* String accountCode = "";
				if (bean.getAccountNo().indexOf(",") == -1) {
					accountCode = "'" + bean.getAccountNo() + "'";
				} else {
					accountCode = bean.getAccountNo();
				}*/
				
				if(!userDetails.getUserId().equals("M001")){
					//	sql += " and COMPANY_ID='" + userDetails.getCompanyCode() + "' ";
						sql += "and COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' )";
					}
					
			
		
			
				sql = "select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance ," + "AH accoundHead " + groupBy
						+ " from ( select AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses_unfnished('"+bean.getVoyageId()+"') VW ";
				sql += whereCond +  " group by ah " + groupBy + ") T1 "+ " "+   " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE ";
				/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
					identity = " where ";
					sql += identity + " AH='" + bean.getAccountCode() + "'";
				}*/
				sql += " order by sg,accountno";
			/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
				identity = " where ";
				sql += identity + " AH='" + bean.getAccountCode() + "'";
			}*/
			
		//	sql += " order by sg,accountno";
			
			/*mainReport = jdbcTemplate
					.query(UnfinishedvoyageQueryUtil.GET_MAIN_REPORT(bean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			
			beanList = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			
			//beanNew.setListBean();
			//beanNew.setSubReportcost(beanList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanList;
	}
	
	
	
	@Override
	public List<UnfinishedvoyageBean> getSubReportcost1uf(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean beanNew = new UnfinishedvoyageResultBean();
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String sql= "";
			String whereCond = "";
			String identity = "";String identity1 = "";
			String groupBy = "";
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			String groupcode="'50%','60%','80%'";
			bean.setGroupCode(groupcode);
			String closedate=bean.getCloseDate()+" 23:59";	
			if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				groupBy= " ,sg ";
				whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
			}
			
		/*	String voyage= jdbcTemplate.queryForObject(UnfinishedvoyageQueryUtil.costvoyage,new Object[] {closedate},String.class);
			String[] lCompany= voyage.split(",");
			String voycode = "";
			if (lCompany.length >=1) {
				for (int i = 0; i < lCompany.length; i++) {
					if (voycode == "") {
						voycode = "'" + lCompany[i] + "'";
					} else {
						voycode += "," + "'" + lCompany[i] + "'";
					}
				}
			}*/
			
			 if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
					//groupBy+= " ,voyage_no ";
					whereCond += " and voyage_no IN ('"+bean.getVoyageId()+"')  and voucher_dt::date<= to_timestamp('"+closedate+"', 'DD-MM-YYYY HH24:MI')  ";
				}
			 
			 if(bean.getCompany()!=null && !bean.getCompany().isEmpty()){
				 whereCond +=" and company_id in ('"+ bean.getCompany() +"')";
				 }
			 
			/* String accountCode = "";
				if (bean.getAccountNo().indexOf(",") == -1) {
					accountCode = "'" + bean.getAccountNo() + "'";
				} else {
					accountCode = bean.getAccountNo();
				}*/
				
				if(!userDetails.getUserId().equals("M001")){
					//	sql += " and COMPANY_ID='" + userDetails.getCompanyCode() + "' ";
						sql += "and COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' )";
					}
					
			
		
			
				sql = "select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance ," + "AH accoundHead " + groupBy
						+ " from ( select AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses_unfnished('"+bean.getVoyageId()+"') VW ";
				sql += whereCond +  " group by ah " + groupBy + ") T1 "+ " "+   " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE ";
				/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
					identity = " where ";
					sql += identity + " AH='" + bean.getAccountCode() + "'";
				}*/
				sql += " order by sg,accountno";
			/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
				identity = " where ";
				sql += identity + " AH='" + bean.getAccountCode() + "'";
			}*/
			
		//	sql += " order by sg,accountno";
			
			/*mainReport = jdbcTemplate
					.query(UnfinishedvoyageQueryUtil.GET_MAIN_REPORT(bean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			
			beanList = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			
			//beanNew.setListBean();
			//beanNew.setSubReportcost(beanList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanList;
	}
	
	
	@Override
	public synchronized List<UnfinishedvoyageBean>  getSubReport(UnfinishedvoyageBean expensesBean) {
		List<UnfinishedvoyageBean> subReport = new ArrayList<>();
		try {
			
			String date=expensesBean.getMonth()+"/"+expensesBean.getYear();
			String closedate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"', 'mm/yyyy') + INTERVAL '1 month' - INTERVAL '1 day' + INTERVAL '1 day'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
			
			
		
			
			expensesBean.setCloseDate(closedate);
			subReport = jdbcTemplate.query(UnfinishedvoyageQueryUtil.GET_SUB_REPORT(expensesBean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return subReport;
	}
	
	@Override
	public synchronized List<UnfinishedvoyageBean>  getSubReportuf(UnfinishedvoyageBean expensesBean) {
		List<UnfinishedvoyageBean> subReport = new ArrayList<>();
		try {
			
			
			subReport = jdbcTemplate.query(UnfinishedvoyageQueryUtil.GET_SUB_REPORT_UF(expensesBean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return subReport;
	}
	
	
	@Override
	public UnfinishedvoyageResultBean getSubReportcost(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean beanNew = new UnfinishedvoyageResultBean();
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String sql= "";
			String whereCond = "";
			String identity = "";String identity1 = "";
			String groupBy = "";
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			String closedate=bean.getCloseDate()+" 23:59";	
			if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				groupBy= " ,sg ";
				whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
			}
			
		/*	String voyage= jdbcTemplate.queryForObject(UnfinishedvoyageQueryUtil.costvoyage,new Object[] {closedate},String.class);
			String[] lCompany= voyage.split(",");
			String voycode = "";
			if (lCompany.length >=1) {
				for (int i = 0; i < lCompany.length; i++) {
					if (voycode == "") {
						voycode = "'" + lCompany[i] + "'";
					} else {
						voycode += "," + "'" + lCompany[i] + "'";
					}
				}
			}*/
			
			 if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
					//groupBy+= " ,voyage_no ";
					whereCond += " and voyage_no IN ('"+bean.getVoyageId()+"')  and voucher_dt::date<= to_date('"+closedate+"', 'DD-MM-YYYY HH24:MI')  ";
				}
			 
			 if(bean.getCompany()!=null && !bean.getCompany().isEmpty()){
				 whereCond +=" and company_id in ('"+ bean.getCompany() +"')";
				 }
			 
			 String accountCode = "";
				if (bean.getAccountNo().indexOf(",") == -1) {
					accountCode = "'" + bean.getAccountNo() + "'";
				} else {
					accountCode = bean.getAccountNo();
				}
				
				if(!userDetails.getUserId().equals("M001")){
					//	sql += " and COMPANY_ID='" + userDetails.getCompanyCode() + "' ";
						sql += "and COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' )";
					}
					
			
		
			
				sql = "select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance ," + "AH accoundHead " + groupBy
						+ " from ( select AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses_unfnished('"+bean.getVoyageId()+"') VW ";
				sql += whereCond +  " group by ah " + groupBy + ") T1 "+ " "+   " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE ";
				/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
					identity = " where ";
					sql += identity + " AH='" + bean.getAccountCode() + "'";
				}*/
				sql += " order by sg,accountno";
			/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
				identity = " where ";
				sql += identity + " AH='" + bean.getAccountCode() + "'";
			}*/
			
		//	sql += " order by sg,accountno";
			
			/*mainReport = jdbcTemplate
					.query(UnfinishedvoyageQueryUtil.GET_MAIN_REPORT(bean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			
			beanList = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			
			//beanNew.setListBean();
			beanNew.setSubReportcost(beanList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}
	
	
	
	@Override
	public UnfinishedvoyageResultBean getSubReportcostcomp(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean beanNew = new UnfinishedvoyageResultBean();
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanList1 = new ArrayList<>();
		List<UnfinishedvoyageBean> beanLmainReportist = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String sql= "";
			String whereCond = "";
			String identity = "";String identity1 = "";
			String groupBy = "";
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			String date=bean.getMonth()+"/"+bean.getYear();
			String tilldate=bean.getTillDate();	
			if (bean.getGroupCode() != null && !bean.getGroupCode().isEmpty()) {
				identity1=(whereCond.isEmpty() == true) ? " where " : " and ";
				groupBy= " ,sg ";
				whereCond += identity1 + " sg  LIKE ANY(ARRAY[" + bean.getGroupCode() + "])";
			}
			String closedate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"', 'mm/yyyy') + INTERVAL '1 month' - INTERVAL '1 day' + INTERVAL '1 day'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
			
			
	
			
		/*	String voyage= jdbcTemplate.queryForObject(UnfinishedvoyageQueryUtil.costvoyage,new Object[] {closedate},String.class);
			String[] lCompany= voyage.split(",");
			String voycode = "";
			if (lCompany.length >=1) {
				for (int i = 0; i < lCompany.length; i++) {
					if (voycode == "") {
						voycode = "'" + lCompany[i] + "'";
					} else {
						voycode += "," + "'" + lCompany[i] + "'";
					}
				}
			}*/
			
			 if (bean.getVoyageId() != null && !bean.getVoyageId().isEmpty()) {
					//groupBy+= " ,voyage_no ";
					whereCond += " and voyage_no IN ('"+bean.getVoyageId()+"') and voucher_dt between to_date('"+closedate+"','dd/mm/yyyy')  and to_date('"+tilldate+"','dd/mm/yyyy') ";
				}
			 
			 if(bean.getCompany()!=null && !bean.getCompany().isEmpty() && !bean.getCompany().equalsIgnoreCase("ALL")){
				 whereCond +="and company_id in ('"+ bean.getCompany() +"')";
				 }
			 
			 if(bean.getCompany().equalsIgnoreCase("ALL")){
				 whereCond +=" and company_id in ('C0001','C0028') ";
			 }
			 
			 String accountCode = "";
				if (bean.getAccountNo().indexOf(",") == -1) {
					accountCode = "'" + bean.getAccountNo() + "'";
				} else {
					accountCode = bean.getAccountNo();
				}
				
				if(!userDetails.getUserId().equals("M001")){
					//	sql += " and COMPANY_ID='" + userDetails.getCompanyCode() + "' ";
						sql += "and COMPANY_ID in (select company_code from VIEW_USER_RIGHTS_FOR_LIST ur where ur.form_code = 'F3435' and ur.user_id = '"+userDetails.getUserId()+"' )";
					}
					
			
		
			
				sql = "select AH accountNo, A.ACCT_HEAD_NAME accountName, COALESCE(CR,0) usdCredit, COALESCE(DR,0) usdDebit,COALESCE((DR - CR),0) balance ," + "AH accoundHead " + groupBy
						+ " from ( select AH,sum(cr) cr, sum(dr) dr " + groupBy + " from vw_operation_expenses_unfnished('"+bean.getVoyageId()+"') VW ";
				sql += whereCond +  " group by ah " + groupBy + ") T1 "+ " "+   " left outer join  Account_head_master A on AH = ACCT_HEAD_CODE ";
				/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
					identity = " where ";
					sql += identity + " AH='" + bean.getAccountCode() + "'";
				}*/
				sql += " order by sg,accountno";
			/*if (bean.getAccountCode() != null && !bean.getAccountCode().isEmpty()) {
				identity = " where ";
				sql += identity + " AH='" + bean.getAccountCode() + "'";
			}*/
			
		//	sql += " order by sg,accountno";
			
			/*mainReport = jdbcTemplate
					.query(UnfinishedvoyageQueryUtil.GET_MAIN_REPORT(bean), new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			
			beanList = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			
			//beanNew.setListBean();
			beanNew.setSubReportcost(beanList);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return beanNew;
	}
	
	
	@Override
	public boolean saverevenue(UnfinishedvoyageResultBean bean) {
		boolean result = false;
		try {
			 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String compId=bean.getCompany();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			 List<UnfinishedvoyageBean> fileList = new ArrayList<>();
			String[] date = bean.getCloseDate().split("/");
			String year =date[2].substring(2, 4);
			
		 
				/*for (UnfinishedvoyageBean list : bean.getListBean()) {
					jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_ACCOUNT_DETAILS,
							new Object[] { list.getAccCode(), list.getDebit(), list.getCredit(), list.getBalance(), code, '-', bean.getFromDate(),
									bean.getToDate(), userId, bean.getCompanyCode() });
				}*/

				String jvNumber =generateJournalNumber(year, compId);
				//String jvNumber = generateJVNumber(year, compId);
				generateJournalEntryNew(bean, userId, compId,jvNumber);
				
				jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_saveufrev_Enteries, new Object[] {jvNumber,bean.getCloseDate(),compId});

				 fileList=jdbcTemplate.query("select filename from robvoyagefilestore where filename like '%Unfinishedvoyage_Report%' and closedate='"+bean.getCloseDate()+"' and compaany='"+compId+"'", new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
				  FileCopyThread(fileList, jvNumber);
  
			result = true;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}
	
	@Override
	public boolean saverevenuesum(UnfinishedvoyageResultBean bean) {
		boolean result = false;
		try {
			  List<UnfinishedvoyageBean> fileList = new ArrayList<>();

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String compId=bean.getCompany();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String[] date = bean.getCloseDate().split("/");
			String year =date[2].substring(2, 4);
			
		 
				/*for (UnfinishedvoyageBean list : bean.getListBean()) {
					jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_ACCOUNT_DETAILS,
							new Object[] { list.getAccCode(), list.getDebit(), list.getCredit(), list.getBalance(), code, '-', bean.getFromDate(),
									bean.getToDate(), userId, bean.getCompanyCode() });
				}*/

				String jvNumber =generateJournalNumber(year, compId);
				//String jvNumber = generateJVNumber(year, compId);
				generateJournalEntrysumNew(bean, userId, compId,jvNumber);
  System.out.print(jvNumber);
  fileList=jdbcTemplate.query("select filename from robvoyagefilestore where filename like '%ROB_Revenue_Report%' and closedate='"+bean.getCloseDate()+"' and compaany='"+compId+"'", new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
  FileCopyThread(fileList, jvNumber);
			result = true;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}
	
	public String checkflag(String name,String closedate,String company){
		String flagcheck="";		
		try {
			
			Integer flag=jdbcTemplate.queryForObject("select count(*) from robvoyagefilestore where filename like '%"+name+"%' and closedate='"+closedate+"' and compaany='"+company+"'", Integer.class);
			if(flag==0 && name.contains("ROB_Revenue_Report")){
			flagcheck="Please Summary/Export Excel Revenue and try to post the JV";
			}else if(flag==0 && name.contains("ROB_Cost_Report")){
				flagcheck="Please Summary/Export Excel Cost and try to post the JV";	
			}else if(flag==0 && name.contains("ROB_Cost_Report")){
				flagcheck="Please  and try to post the JV";	
			}else if(flag==0 && name.contains("Unfinishedvoyage_Report")){
				flagcheck="Please Export Excel and try to post the JV";	
			}else if(flag==0 && name.contains("Completedvoyage_Report")){
				flagcheck="Please Export Excel and try to post the JV";	
			}
		
	

} catch (Exception e) {
	e.printStackTrace();
}
		return flagcheck;
	}
	
	
	@Override
	public boolean savecossum(UnfinishedvoyageResultBean bean) {
		boolean result = false;
		try {
			System.out.print("Start");
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			  List<UnfinishedvoyageBean> fileList = new ArrayList<>();

			String compId=bean.getCompany();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String[] date = bean.getCloseDate().split("/");
			String year =date[2].substring(2, 4);
			
		 
				/*for (UnfinishedvoyageBean list : bean.getListBean()) {
					jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_ACCOUNT_DETAILS,
							new Object[] { list.getAccCode(), list.getDebit(), list.getCredit(), list.getBalance(), code, '-', bean.getFromDate(),
									bean.getToDate(), userId, bean.getCompanyCode() });
				}*/
			
				String jvNumber =generateJournalNumber(year, compId);
				generateJournalEntrycosNew(bean, userId, compId,jvNumber);
  System.out.print(jvNumber);
  fileList=jdbcTemplate.query("select filename from robvoyagefilestore where filename like '%ROB_Cost_Report%' and closedate='"+bean.getCloseDate()+"' and compaany='"+compId+"'", new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
  FileCopyThread(fileList, jvNumber);
			result = true;
			

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}
	
	@Override
	public void insertFiles(String swapDec, String filename, String filepath,String closedate,String company) {
		// TODO Auto-generated method stub
		try { 
			jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_FILES, new Object[] { swapDec, filename, filepath,closedate,company});			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteFiles(String name,String company) {
		// TODO Auto-generated method stub
		try {
			jdbcTemplate.update("delete from robvoyagefilestore where filename like '%"+name+"%' and compaany='"+company+"'", new Object[] {});	
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	 
	private void FileCopyThread(List<UnfinishedvoyageBean> fileList, String jvNumber) {
		System.out.println("Thread");

		

		String claim_id = "", originalPath = "";
		try {

			for (UnfinishedvoyageBean objFileList : fileList) {
				
				// ADDED BY SUNDAR FOR UNBEDGET CLAIM SIDE FILE INSERTIONS FROM MSA SCREEN

			
					originalPath = ConfigurationProps.exportFilesPath;
				// END
				String DestinationPath = ConfigurationProps.quotationFilesPath + "/" + jvNumber;

				File checkfile1 = new File(DestinationPath);
				if (!checkfile1.exists())
					checkfile1.mkdir();

				int fileCheck = checkFileExists(originalPath, objFileList.getFilename());
				System.out.println("fileCheck :" + fileCheck);

				if (fileCheck == 1) {
					File original = new File(originalPath + "/" + objFileList.getFilename());
					File destination = new File(DestinationPath + "/" + objFileList.getFilename());
					// check if file exists.

					// copy file.
					com.google.common.io.Files.copy(original, destination);
					JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
					jdbcTemplate.update(QuotationQueryUtil.INSERT_FILES, new Object[] { jvNumber,objFileList.getFilename(), DestinationPath });
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	public int checkFileExists(String originalPath,String  argv) throws IOException {
		int flag = 0;
		try {
			// Create an object of the File class
			// Replace the file path with path of the directory
			File directory = new File( originalPath);

			// store all names with same name
			// with/without extension
			String[] flist = directory.list();
			
			if (flist == null) {
				System.out.println("Empty directory.");
			} else {

				// Linear search in the array
				for (int i = 0; i < flist.length; i++) {
					String filename = flist[i];
					if (filename.equalsIgnoreCase(argv)) {
						System.out.println(filename + " found");
						flag = 1;
					}
				}
			}

			if (flag == 0) {
				System.out.println("File Not Found");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}
	
	
	@Override
	public boolean saveincome(UnfinishedvoyageResultBean bean) {
		boolean result = false;
		try {
			 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String compId=bean.getCompany();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			   List<UnfinishedvoyageBean> fileList = new ArrayList<>();
			String date=bean.getMonth()+"/"+bean.getYear();
			String closedate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"', 'mm/yyyy') + INTERVAL '1 month' - INTERVAL '1 day' + INTERVAL '1 day'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
	
			String[] date1 = closedate.split("/");
			String year =date1[2].substring(2, 4);
			
			
	
		 
				/*for (UnfinishedvoyageBean list : bean.getListBean()) {
					jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_ACCOUNT_DETAILS,
							new Object[] { list.getAccCode(), list.getDebit(), list.getCredit(), list.getBalance(), code, '-', bean.getFromDate(),
									bean.getToDate(), userId, bean.getCompanyCode() });
				}*/

				String jvNumber =generateJournalNumber(year, compId);
				//String jvNumber = generateJVNumber(year, compId);
				generateJournalEntryNewincome(bean, userId, compId,jvNumber);
				
				jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_savecomin_Enteries, new Object[] {jvNumber,closedate,compId});
				 fileList=jdbcTemplate.query("select filename from robvoyagefilestore where filename like '%Completedvoyage_Report%' and closedate='"+bean.getTillDate()+"' and compaany='"+compId+"'", new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
				  FileCopyThread(fileList, jvNumber);
  
			result = true;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}
	
	
	@Override
	public boolean saveexpense(UnfinishedvoyageResultBean bean) {
		boolean result = false;
		try {
			 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String compId=bean.getCompany();
			UnfinishedvoyageBean bean1=new UnfinishedvoyageBean();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			   List<UnfinishedvoyageBean> fileList = new ArrayList<>();
			String date=bean.getMonth()+"/"+bean.getYear();
			String closedate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"', 'mm/yyyy') + INTERVAL '1 month' - INTERVAL '1 day' + INTERVAL '1 day'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
	
			String[] date1 = closedate.split("/");
			String year =date1[2].substring(2, 4);
			
			
	

				/*for (UnfinishedvoyageBean list : bean.getListBean()) {
					jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_ACCOUNT_DETAILS,
							new Object[] { list.getAccCode(), list.getDebit(), list.getCredit(), list.getBalance(), code, '-', bean.getFromDate(),
									bean.getToDate(), userId, bean.getCompanyCode() });
				}*/

				String jvNumber =generateJournalNumber(year, compId);
				//String jvNumber = generateJVNumber(year, compId);
				generateJournalEntryNewexpense(bean, userId, compId,jvNumber);
				
				jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_savecomex_Enteries, new Object[] {jvNumber,closedate,compId});
				
				 fileList=jdbcTemplate.query("select filename from robvoyagefilestore where filename like '%Completedvoyage_Report%' and closedate='"+bean.getTillDate()+"' and compaany='"+compId+"'", new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
				  FileCopyThread(fileList, jvNumber);

  
			result = true;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}
	
	
	@Override
	public boolean savecost(UnfinishedvoyageResultBean bean) {
		boolean result = false;
		try {
			   List<UnfinishedvoyageBean> fileList = new ArrayList<>();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String compId=bean.getCompany();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String[] date = bean.getCloseDate().split("/");
			String year =date[2].substring(2, 4);
			
		 
				/*for (UnfinishedvoyageBean list : bean.getListBean()) {
					jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_ACCOUNT_DETAILS,
							new Object[] { list.getAccCode(), list.getDebit(), list.getCredit(), list.getBalance(), code, '-', bean.getFromDate(),
									bean.getToDate(), userId, bean.getCompanyCode() });
				}*/

				String jvNumber =generateJournalNumber(year, compId);
				//String jvNumber = generateJVNumber(year, compId);
				generateJournalEntryNewcost(bean, userId, compId,jvNumber);
				
				jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_saveufcos_Enteries, new Object[] {jvNumber,bean.getCloseDate(),compId});
				
				 fileList=jdbcTemplate.query("select filename from robvoyagefilestore where filename like '%Unfinishedvoyage_Report%' and closedate='"+bean.getCloseDate()+"' and compaany='"+compId+"'", new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
				  FileCopyThread(fileList, jvNumber);

  
			result = true;

		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;
	}
	
	public String generateJournalNumber(String year,String sCompanyCode) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String sLocnName="";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
				new Object[] {sCompanyCode});
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);
		year=year.substring(0, 2);
		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "",sJVLocn="",sJVstartingNo="";
		try {

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName+"MJV" + year + "%";
				sJVLocn = sLocnName+"MJV";
				sJVYear = sLocnName+"MJV" + year;				
				sJVstartingNo = sLocnName+"MJV" + year+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_SIN,
						new Object[] {sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJV" + year + "%";
				sJVYear = "MJV" + year;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + year+"00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW,
						new Object[] {sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}
	
	
	private void generateJournalEntryNew(UnfinishedvoyageResultBean accountDtl, String userId, String companyCode,String jvNumber) {

		int serialNo = 1;
		int serialNotot=1;
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		JournalVoucherDTO bean1=new JournalVoucherDTO();

		try {
			insertJvHeaderNew(accountDtl, jvNumber, companyCode, userId);
			String narration = "unfinished voyage income of " + accountDtl.getCloseDate();
			double credit=0.0;
			double debit=0.0;
			double totaldebit=0;
			
			double retainedEarnings=0.0;
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			String closedate=accountDtl.getCloseDate()+" 23:59";	
			String voyage= jdbcTemplate.queryForObject(UnfinishedvoyageQueryUtil.revenuevoyage,new Object[] {closedate},String.class);
String sql="";
			sql = "select AH accountNo,a.acct_head_name as accountName,sum(COALESCE(cr,0)) usdCredit,sum(COALESCE(dr,0)) usdDebit,COALESCE(-(sum(COALESCE(dr,0)) -sum(COALESCE(cr,0))),0) balance,vessel_id vesselCode,voyage_no voyage_id,sector_id as sector from vw_operation_expenses_unfnished('"+voyage+"') IE "
					+ "left outer join  Account_head_master A on AH = ACCT_HEAD_CODE where (AH like '40%' or AH like '70%') and voucher_dt::date<= to_date('"+closedate+"', 'DD-MM-YYYY HH24:MI') and company_id in ('"+companyCode+"') group by AH,a.acct_head_name,vessel_id,voyage_id,sector";
			
			sql += " order by AH";
			
			beanList = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			accountDtl.setSubReport(beanList);
			
			
			
			for (UnfinishedvoyageBean list : accountDtl.getSubReport()) {
				serialNo = serialNo + 1;
				serialNotot=serialNo + 1;
				UnfinishedvoyageBean bean=new UnfinishedvoyageBean();
				/*list.setCloseDate(accountDtl.getCloseDate());
				getSubReportrevenue(list);*/
				
				
				insertJvDetailsNew(list,list.getBalance(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo,serialNotot);
				
				
				totaldebit=totaldebit+list.getBalance();
				serialNo=serialNotot;

			}
			
		
			
			String narration1 = "unfinished voyage income of "+ accountDtl.getCloseDate();
			

			String nextdate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+accountDtl.getCloseDate()+"'::date + INTERVAL '1 day','DD/MM/YYYY') AS month_name",String.class);
			
			bean1.setJvNumber(jvNumber);
			bean1.setNarration(narration1);
			bean1.setDataOfIssue(nextdate);
			
			journalVoucherDAO.reverseJV(bean1);
			
			
		} catch (Exception sqle) {
			sqle.printStackTrace();

		}
	}
	
	private void generateJournalEntrysumNew(UnfinishedvoyageResultBean accountDtl, String userId, String companyCode,String jvNumber) {

		int serialNo = 1;
		List<UnfinishedvoyageBean> beanList = new ArrayList<>();
		JournalVoucherDTO bean1=new JournalVoucherDTO();
		try {
			insertJvHeadersumNew(accountDtl, jvNumber, companyCode, userId);
			String narration = "unfinished voyage rob revenue of " + accountDtl.getCloseDate();
			double credit=0.0;
			double debit=0.0;
			double totaldebit=0;
			double serialNotot=0;
			double retainedEarnings=0.0;
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			String closedate=accountDtl.getCloseDate()+" 23:59";	
			List<String> lVoyage = new ArrayList<>();

			String voyCode = "'";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(UnfinishedvoyageQueryUtil.revenuecostsheet4,new Object[] {closedate});
			for (Map row : rows) {
				lVoyage.add((String) row.get("voyage_id"));
			}

			for (int i = 0; i < lVoyage.size(); i++) {
				if (voyCode == "'") {
					voyCode += lVoyage.get(i);
				} else {
					voyCode += "," + lVoyage.get(i);
				}
			}

			voyCode += "'";
			
			//String sDynamicQuery=UnfinishedvoyageQueryUtil.revenuecostsheetviewsum1;
			
						
			String sDynamicQuery=null;
			if(!accountDtl.isRevenueflag()){
			sDynamicQuery="select voyage_id,cmrevenuebilled,cmrevenueaccrual,dfcmrevenuebilled,dfcmrevenueaccrual from vw_get_unfinished_voyages_unfinished_voyage_sum(" + voyCode + ",'"+ closedate +"','"+accountDtl.getCompany() +"')";
			}
			
			//sDynamicQuery += " from vw_get_freight_manifest_111_rev_revenue(" + voyCode + ",'"+ closedate +"')  v left join voyage vm on vm.voyage_id=v.voyage where vm.company_wise='"+ accountDtl.getCompany() +"' group by vm.company_wise,vm.vessel_id,v.voyage,vm.sector_id order by v.voyage";
			if(!accountDtl.isRevenueflag()){
			beanList = jdbcTemplate.query(sDynamicQuery, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			
			}else{
				beanList= jdbcTemplate.query(UnfinishedvoyageQueryUtil.saverevenuesheet,new Object[] {closedate,accountDtl.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));

			}
			accountDtl.setSubReport(beanList);
			
			
			for (UnfinishedvoyageBean list : accountDtl.getSubReport()) {
				serialNo = serialNo + 1;
				UnfinishedvoyageBean bean=new UnfinishedvoyageBean();
				/*list.setCloseDate(accountDtl.getCloseDate());
				getSubReportrevenue(list);*/
				
				
				insertJvDetailsNewsum(list,list.getCmrevenuebilled(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewsum1(list,list.getCmrevenuebilled(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewsum2(list,list.getCmrevenueaccrual(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewsum3(list,list.getCmrevenueaccrual(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);

				
			//	totaldebit=totaldebit+list.getBalance();
				serialNo=serialNo + 1;
				
				insertJvDetailsNewsum4(list,list.getDfcmrevenuebilled(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewsum5(list,list.getDfcmrevenuebilled(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewsum6(list,list.getDfcmrevenueaccrual(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewsum7(list,list.getDfcmrevenueaccrual(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);

				
			//	totaldebit=totaldebit+list.getBalance();
				serialNotot=serialNo + 1;
				
				jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_ROB_Enteries, new Object[] {jvNumber,companyCode,list.getCmrevenuebilled(),list.getCmrevenueaccrual(),list.getDfcmrevenuebilled(),list.getDfcmrevenueaccrual(),list.getVesselCode(),list.getVoyage_id(),list.getSector(),accountDtl.getCloseDate()});
				jdbcTemplate.update(UnfinishedvoyageQueryUtil.deletesavedrobrevenue, new Object[] {accountDtl.getCloseDate(),companyCode});

			}
			
			String closedate1=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+accountDtl.getCloseDate()+"'::date, 'Mon') AS month_name",String.class);
			String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+accountDtl.getCloseDate()+"'::date, 'YYYY') AS year",String.class);
			String nextdate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+accountDtl.getCloseDate()+"'::date + INTERVAL '1 day','DD/MM/YYYY') AS month_name",String.class);


String narration1 = "ROB Revenue for Voyages_" + closedate1+"  "+year;
			
			bean1.setJvNumber(jvNumber);
			bean1.setNarration(narration1);
			bean1.setDataOfIssue(nextdate);
			
			journalVoucherDAO.reverseJV(bean1);
			
			
		} catch (Exception sqle) {
			sqle.printStackTrace();

		}
	}
	
	
	private void generateJournalEntrycosNew(UnfinishedvoyageResultBean accountDtl, String userId, String companyCode,String jvNumber) {

		int serialNo = 1;
		List<UnfinishedvoyagecostBean> beanList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanvlsfoList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanlsmgoList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanmgoList = new ArrayList<>();
		List<UnfinishedvoyagecostBean> beanlsfoList = new ArrayList<>();
		JournalVoucherDTO bean1=new JournalVoucherDTO();
		try {
			insertJvHeadercossumNew(accountDtl, jvNumber, companyCode, userId);
			String narration = "unfinished voyage rob revenue of " + accountDtl.getCloseDate();
			double credit=0.0;
			double debit=0.0;
			double totaldebit=0;
			double serialNotot=0;
			double retainedEarnings=0.0;
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			String closedate=accountDtl.getCloseDate()+" 23:59";	
			List<String> lVoyage = new ArrayList<>();

		/*	String voyCode = "'";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(UnfinishedvoyageQueryUtil.revenuecostsheet4,new Object[] {closedate});
			for (Map row : rows) {
				lVoyage.add((String) row.get("voyage_id"));
			}

			for (int i = 0; i < lVoyage.size(); i++) {
				if (voyCode == "'") {
					voyCode += lVoyage.get(i);
				} else {
					voyCode += "," + lVoyage.get(i);
				}
			}

			voyCode += "'";*/
			
			/*String sDynamicQuery=UnfinishedvoyageQueryUtil.revenuecostsheetviewsum1;
			
	
			sDynamicQuery += " from vw_get_freight_manifest_111_rev_revenue(" + voyCode + ",'"+ closedate +"')  v left join voyage vm on vm.voyage_id=v.voyage where vm.company_wise='"+ accountDtl.getCompany() +"' group by vm.company_wise,vm.vessel_id,v.voyage,vm.sector_id order by v.voyage";
			
			beanList = jdbcTemplate.query(sDynamicQuery, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));*/
			if(!accountDtl.isFlag()){
			beanList = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheetviewcos1,new Object[] {closedate,accountDtl.getCompany(),accountDtl.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
			accountDtl.setSubreportcossum(beanList);
			}else{
				beanList = jdbcTemplate.query(UnfinishedvoyageQueryUtil.savedrevenuecostsheetrob,new Object[] {closedate,accountDtl.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
				accountDtl.setSubreportcossum(beanList);
			}
			
			if(!accountDtl.isFlag()){
			beanvlsfoList = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheetviewcosvlsfo,new Object[] {closedate,accountDtl.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
			accountDtl.setSubreportvlsfosum(beanvlsfoList);
			}else{
				beanvlsfoList = jdbcTemplate.query(UnfinishedvoyageQueryUtil.savedrevenuecostsheetvlsfo,new Object[] {closedate,accountDtl.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
				accountDtl.setSubreportvlsfosum(beanvlsfoList);
			}
			
			if(!accountDtl.isFlag()){
			beanlsmgoList = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheetviewcoslsmgo,new Object[] {closedate,accountDtl.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
			accountDtl.setSubreportlsmgosum(beanlsmgoList);
			}else{
				beanvlsfoList = jdbcTemplate.query(UnfinishedvoyageQueryUtil.savedrevenuecostsheetlsmgo,new Object[] {closedate,accountDtl.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
				accountDtl.setSubreportlsmgosum(beanlsmgoList);
			}
			
			if(!accountDtl.isFlag()){
			beanmgoList = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheetviewcosmgo,new Object[] {closedate,accountDtl.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
			accountDtl.setSubreportmgosum(beanmgoList);
			}else{
				beanmgoList = jdbcTemplate.query(UnfinishedvoyageQueryUtil.savedrevenuecostsheetmgo,new Object[] {closedate,accountDtl.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
				accountDtl.setSubreportmgosum(beanmgoList);
			}
			
			if(!accountDtl.isFlag()){
			beanlsfoList = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheetviewcoslsfo,new Object[] {closedate,accountDtl.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
			accountDtl.setSubreportlsfosum(beanlsfoList);
			}else{
				beanlsfoList = jdbcTemplate.query(UnfinishedvoyageQueryUtil.savedrevenuecostsheetlsfo,new Object[] {closedate,accountDtl.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
				accountDtl.setSubreportlsfosum(beanlsfoList);
			}
			
			for (UnfinishedvoyagecostBean list : accountDtl.getSubreportcossum()) {
				serialNo = serialNo + 1;
				UnfinishedvoyagecostBean bean=new UnfinishedvoyagecostBean();
				/*list.setCloseDate(accountDtl.getCloseDate());
				getSubReportrevenue(list);*/
				
				
				insertJvDetailsNewcossumchar(list,list.getCharter_cost(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewcossumchar1(list,list.getCharter_cost(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewcossumport(list,list.getPort_cost(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewcossumport1(list,list.getPort_cost(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewcossumagen(list,list.getAgency_cost(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewcossumagen1(list,list.getAgency_cost(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewcossuminsu(list,list.getInsurance_cost(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewcossuminsu1(list,list.getInsurance_cost(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewcossumshare(list,list.getSharejv(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewcossumshare1(list,list.getSharejv(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewcossumslot(list,list.getSlotcost(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);

			//	totaldebit=totaldebit+list.getBalance();
				serialNo=serialNo + 1;
				insertJvDetailsNewcossumslot1(list,list.getSlotcost(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo=serialNo + 1;
				jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_ROBCOS_Enteries, new Object[] {jvNumber,companyCode,list.getCharter_cost(),list.getPort_cost(),list.getAgency_cost(),list.getInsurance_cost(),list.getSharejv(),list.getSlotcost(),list.getVesselCode(),list.getVoyage_id(),list.getSector(),accountDtl.getCloseDate(),list.getBunker_cy()});
				
			}
			
			for (UnfinishedvoyagecostBean list : accountDtl.getSubreportvlsfosum()) {
				
				insertJvDetailsNewcossumvlsfo(list,list.getRobconsusd(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewcossumvlsfo1(list,list.getRobconsusd(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
			}
			
			for (UnfinishedvoyagecostBean list : accountDtl.getSubreportlsmgosum()) {
				
				insertJvDetailsNewcossumlsmgo(list,list.getRobconsusd(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewcossumlsgmo1(list,list.getRobconsusd(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				
			}
			
			for (UnfinishedvoyagecostBean list : accountDtl.getSubreportmgosum()) {
				
				insertJvDetailsNewcossummgo(list,list.getRobconsusd(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewcossummgo1(list,list.getRobconsusd(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				
			}
			for (UnfinishedvoyagecostBean list : accountDtl.getSubreportlsfosum()) {
				
				insertJvDetailsNewcossumlsfo(list,list.getRobconsusd(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				insertJvDetailsNewcossumlsfo1(list,list.getRobconsusd(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo);
				serialNo = serialNo + 1;
				
			}
			//jvNumber
			jdbcTemplate.update(UnfinishedvoyageQueryUtil.deletesavedrobcost, new Object[] {accountDtl.getCloseDate(),companyCode});
			jdbcTemplate.update(UnfinishedvoyageQueryUtil.deletesavedbunkercost, new Object[] {accountDtl.getCloseDate(),companyCode});


			String closedate1=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+accountDtl.getCloseDate()+"'::date, 'Mon') AS month_name",String.class);
			String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+accountDtl.getCloseDate()+"'::date, 'YYYY') AS year",String.class);
			String nextdate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+accountDtl.getCloseDate()+"'::date + INTERVAL '1 day','DD/MM/YYYY') AS month_name",String.class);


		String narration1 = "ROB Cost for Voyages_" + closedate1+"  "+year;
		
	
		
		
			
			
			bean1.setJvNumber(jvNumber);
			bean1.setNarration(narration1);
			bean1.setDataOfIssue(nextdate);
			
			journalVoucherDAO.reverseJV(bean1);
			
		//	accountDtl.reverseJV(accountDtl,jvNumber);
			
		} catch (Exception sqle) {
			sqle.printStackTrace();

		}
	}
	


	
	
	public void insertJvDetailsNewcossumvlsfo(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "LSFO consumption for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "50110014".substring(0, 4);

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		if(balance1!=0){
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"50110014", "USD", 1, balance1,debit,
				narration.toUpperCase(), subGroup,balance1,debit, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		}
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewcossumvlsfo1(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "LSFO consumption for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "10050006".substring(0, 4);

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		if(balance1!=0){
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"10050006", "USD", 1, credit,balance1,
				narration.toUpperCase(), subGroup,credit,balance1, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		}
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	
	public void insertJvDetailsNewcossumlsmgo(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "LSGO consumption for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "50110014".substring(0, 4);

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		if(balance1!=0){
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"50110014", "USD", 1, balance1,debit,
				narration.toUpperCase(), subGroup,balance1,debit, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		}
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewcossumlsgmo1(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "LSGO consumption for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "10050007".substring(0, 4);

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		if(balance1!=0){
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"10050007", "USD", 1, credit,balance1,
				narration.toUpperCase(), subGroup,credit,balance1, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		
}
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	
	public void insertJvDetailsNewcossummgo(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "GO consumption for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "50110014".substring(0, 4);

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		if(balance1!=0){
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"50110014", "USD", 1, balance1,debit,
				narration.toUpperCase(), subGroup,balance1,debit, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
}
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewcossummgo1(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "GO consumption for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "10050002".substring(0, 4);

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		if(balance1!=0){
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"10050002", "USD", 1, credit,balance1,
				narration.toUpperCase(), subGroup,credit,balance1, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		}
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewcossumlsfo(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "FO consumption for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "50110014".substring(0, 4);

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		if(balance1!=0){
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"50110014", "USD", 1, balance1,debit,
				narration.toUpperCase(), subGroup,balance1,debit, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		}
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewcossumlsfo1(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "FO consumption for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "10050001".substring(0, 4);

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		if(balance1!=0){
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"10050001", "USD", 1, credit,balance1,
				narration.toUpperCase(), subGroup,credit,balance1, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
}
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	
	
	
	public void insertJvDetailsNewcossumchar(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "Charter hire expense for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "50110014".substring(0, 4);
if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"50110014", "USD", 1, balance1,debit,
				narration.toUpperCase(), subGroup,balance1,debit, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
}
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	
	public void insertJvDetailsNewcossumchar1(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "Charter hire expense for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "10070004".substring(0, 4);
		 if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"10070004", "USD", 1, credit,balance1,
				narration.toUpperCase(), subGroup,credit,balance1, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		 }
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	
	public void insertJvDetailsNewcossumport(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "Port cost  for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "50110014".substring(0, 4);
		 if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"50110014", "USD", 1, balance1,debit,
				narration.toUpperCase(), subGroup,balance1,debit, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		 }
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewcossumport1(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "Port cost  for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "20050018".substring(0, 4);
		 if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"20050018", "USD", 1, credit,balance1,
				narration.toUpperCase(), subGroup,credit,balance1, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		 }
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	
	public void insertJvDetailsNewcossumagen(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "Agency fees  for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "50110014".substring(0, 4);
		 if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"50110014", "USD", 1, balance1,debit,
				narration.toUpperCase(), subGroup,balance1,debit, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		 }
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewcossumagen1(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "Agency fees  for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "20050018".substring(0, 4);
		 if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"20050018", "USD", 1, credit,balance1,
				narration.toUpperCase(), subGroup,credit,balance1, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		 }
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewcossuminsu(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "Insurance /EWRI / CL cover /SDR expense for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "50110014".substring(0, 4);
		 if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"50110014", "USD", 1, balance1,debit,
				narration.toUpperCase(), subGroup,balance1,debit, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		 }
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewcossuminsu1(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "Insurance /EWRI / CL cover /SDR expense for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "20050018".substring(0, 4);
		 if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"20050018", "USD", 1, credit,balance1,
				narration.toUpperCase(), subGroup,credit,balance1, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		 }
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewcossumshare(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "Share of JV expense for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "50110014".substring(0, 4);
		 if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"50110014", "USD", 1, balance1,debit,
				narration.toUpperCase(), subGroup,balance1,debit, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		 }
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	
	public void insertJvDetailsNewcossumshare1(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "Share of JV expense for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "20050020".substring(0, 4);
		 if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"20050020", "USD", 1, credit,balance1,
				narration.toUpperCase(), subGroup,credit,balance1, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		 }
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewcossumslot(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "Slot Freight expense for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "50110014".substring(0, 4);
		 if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"50110014", "USD", 1, balance1,debit,
				narration.toUpperCase(), subGroup,balance1,debit, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		 }
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewcossumslot1(UnfinishedvoyagecostBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "Slot Freight expense for the ROB"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "20050018".substring(0, 4);
		 if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"20050018", "USD", 1, credit,balance1,
				narration.toUpperCase(), subGroup,credit,balance1, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		 }
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	private void generateJournalEntryNewincome(UnfinishedvoyageResultBean accountDtl, String userId, String companyCode,String jvNumber) {

		int serialNo = 0;
		int serialNotot=0;
		JournalVoucherDTO bean1=new JournalVoucherDTO();
		try {
			insertJvHeaderNewcomp(accountDtl, jvNumber, companyCode, userId);
			String date=accountDtl.getMonth()+"/"+accountDtl.getYear();
			String closedate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"', 'mm/yyyy') + INTERVAL '1 month' - INTERVAL '1 day' + INTERVAL '1 day'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
	
			String closedate11=jdbcTemplate.queryForObject("SELECT to_char(to_date('"+date+"','mm/yyyy hh24:mi'), 'MON') as currentmon;",String.class);
			String closedate1=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"','mm/yyyy hh24:mi') + interval '1 month'), 'MON') AS next_month_name;",String.class);

			String tilldate=accountDtl.getTillDate();	
			
		String narration = "Finished voyage- Income for "+closedate11+ " accounted in " +closedate1;
			
			
			
			double credit=0.0;
			double debit=0.0;
			double totaldebit=0;
			
			double retainedEarnings=0.0;
			List<UnfinishedvoyageBean> beanList = new ArrayList<>();
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
				
			String voyage= jdbcTemplate.queryForObject("with vye as( select distinct voyage_no   from pl_completed_voyages pcv where year in(select distinct max(year) from pl_completed_voyages where (year in ('"+accountDtl.getYear()+"'))) and month in(select distinct max(month) from pl_completed_voyages where (month in('"+accountDtl.getMonth()+"'))) "
					+ "			union "
					+ "			select  distinct gl.voyage_code AS voyage_no from general_ledger gl inner join profit_loss_vsl_servise_gfs_group_names plvssgn on plvssgn.acct_head_code =gl.account_head WHERE extract(year from gl.ledger_dt)=('"+accountDtl.getYear()+"') and extract(month from gl.ledger_dt)=('"+accountDtl.getMonth()+"') AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ('"+accountDtl.getYear()+"') and TO_CHAR(avt.completion_date::timestamp, 'MM') <  ('"+accountDtl.getMonth()+"') order by voyage_no ) group by gl.voyage_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  voyage_no) "
					+ "			select string_agg(voyage_no,',') as voyage_no from vye order by voyage_no",String.class);	
String sql="";
			sql = "select AH accountNo,a.acct_head_name as accountName,sum(COALESCE(cr,0)) usdCredit,sum(COALESCE(dr,0)) usdDebit,COALESCE(-(sum(COALESCE(dr,0)) -sum(COALESCE(cr,0))),0) balance,vessel_id vesselCode,voyage_no voyage_id,sector_id as sector from vw_operation_expenses_unfnished('"+voyage+"') IE "
					+ "left outer join  Account_head_master A on AH = ACCT_HEAD_CODE where (AH like '40%' or AH like '70%') and voucher_dt between to_date('"+closedate+"','dd/mm/yyyy')  and to_date('"+accountDtl.getTillDate()+"','dd/mm/yyyy')  and company_id in ('"+companyCode+"') and sector_id not in (select sector_id from vw_operation_expenses_unfnished('"+voyage+"') where sector_id in ('CCG SERVICE') and voucher_dt between to_date('"+closedate+"','dd/mm/yyyy')  and to_date('"+tilldate+"','dd/mm/yyyy'))  group by AH,a.acct_head_name,vessel_id,voyage_id,sector";
			
			sql += " order by AH";
			
			beanList = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			accountDtl.setSubReport(beanList);
			for (UnfinishedvoyageBean list : accountDtl.getSubReport()) {
				serialNo = serialNo + 1;
				serialNotot=serialNo + 1;
				insertJvDetailsNewincome(list,list.getBalance(), jvNumber, companyCode, userId, "DTL",closedate, serialNo,closedate11,closedate1,serialNotot);
				totaldebit=totaldebit+list.getBalance();
				serialNo=serialNotot;

			}
			
/*			jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS_TOT_COST, new Object[] {jvNumber,"10090018","USD",1,totaldebit,credit,
					narration.toUpperCase(),"1009",totaldebit,credit,serialNotot,companyCode });*/
			
			String nextdate=jdbcTemplate.queryForObject("SELECT TO_CHAR(DATE_TRUNC('MONTH', TO_DATE('"+date+"', 'mm/yyyy')::date)  + INTERVAL '1 month' - INTERVAL '1 day' + INTERVAL '1 day', 'dd/mm/yyyy') AS last_date_of_previous_month;",String.class);

			
			bean1.setJvNumber(jvNumber);
			bean1.setNarration(narration);
			bean1.setDataOfIssue(nextdate);
			
			journalVoucherDAO.reverseJV(bean1);
			
			
			
			
		} catch (Exception sqle) {
			sqle.printStackTrace();

		}
	}
	
	private void generateJournalEntryNewexpense(UnfinishedvoyageResultBean accountDtl, String userId, String companyCode,String jvNumber) {

		int serialNo = 0;
		JournalVoucherDTO bean1=new JournalVoucherDTO();
		try {
			insertJvHeaderNewcostcomp(accountDtl, jvNumber, companyCode, userId);
			
			String date=accountDtl.getMonth()+"/"+accountDtl.getYear();
			String closedate=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"', 'mm/yyyy') + INTERVAL '1 month' - INTERVAL '1 day' + INTERVAL '1 day'),'dd/mm/yyyy') AS last_date_of_current_month",String.class);
	
			String closedate11=jdbcTemplate.queryForObject("SELECT to_char(to_date('"+date+"','mm/yyyy hh24:mi'), 'MON') as currentmon;",String.class);
			String closedate1=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"','mm/yyyy hh24:mi') + interval '1 month'), 'MON') AS next_month_name;",String.class);

			String tilldate=accountDtl.getTillDate();	
			
		String narration = "Finished voyage- Expense for "+closedate11+ " accounted in " +closedate1;
			
			double credit=0.0;
			double debit=0.0;
			double totaldebit=0;
			int serialNotot=0;
			double retainedEarnings=0.0;
			
			List<UnfinishedvoyageBean> beanList = new ArrayList<>();
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			String voyage= jdbcTemplate.queryForObject("with vye as( select distinct voyage_no   from pl_completed_voyages pcv where year in(select distinct max(year) from pl_completed_voyages where (year in ('"+accountDtl.getYear()+"'))) and month in(select distinct max(month) from pl_completed_voyages where (month in('"+accountDtl.getMonth()+"'))) "
					+ "			union "
					+ "			select  distinct gl.voyage_code AS voyage_no from general_ledger gl inner join profit_loss_vsl_servise_gfs_group_names plvssgn on plvssgn.acct_head_code =gl.account_head WHERE extract(year from gl.ledger_dt)=('"+accountDtl.getYear()+"') and extract(month from gl.ledger_dt)=('"+accountDtl.getMonth()+"') AND  gl.voyage_code  in(select distinct voyage_no  from actual_voyage_time avt WHERE TO_CHAR(avt.completion_date::timestamp, 'YYYY') in ('"+accountDtl.getYear()+"') and TO_CHAR(avt.completion_date::timestamp, 'MM') <  ('"+accountDtl.getMonth()+"') order by voyage_no ) group by gl.voyage_code HAVING (COALESCE(sum(coalesce(debit, 0.0)) - sum(coalesce(credit, 0.0)), 0.0)) != 0 order by  voyage_no) "
					+ "			select string_agg(voyage_no,',') as voyage_no from vye order by voyage_no",String.class);	
String sql="";
			sql = "select AH accountNo,a.acct_head_name as accountName,sum(COALESCE(cr,0)) usdCredit,sum(COALESCE(dr,0)) usdDebit,COALESCE((sum(COALESCE(dr,0)) -sum(COALESCE(cr,0))),0) balance,vessel_id vesselCode,voyage_no voyage_id,sector_id as sector from vw_operation_expenses_unfnished('"+voyage+"') IE "
					+ "left outer join  Account_head_master A on AH = ACCT_HEAD_CODE where (AH like '50%' or AH like '60%' or AH like '80%' ) and voucher_dt between to_date('"+closedate+"','dd/mm/yyyy')  and to_date('"+accountDtl.getTillDate()+"','dd/mm/yyyy')  and company_id in ('"+companyCode+"') and sector_id not in (select sector_id from vw_operation_expenses_unfnished('"+voyage+"') where sector_id in ('CCG SERVICE') and voucher_dt between to_date('"+closedate+"','dd/mm/yyyy')  and to_date('"+tilldate+"','dd/mm/yyyy')) group by AH,a.acct_head_name,vessel_id,voyage_id,sector";
			
			sql += " order by AH";
			
			beanList = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			accountDtl.setSubReport(beanList);
			for (UnfinishedvoyageBean list : accountDtl.getSubReport()) {
				serialNo = serialNo + 1;
				serialNotot=serialNo + 1;
				insertJvDetailsNewexpense(list,list.getBalance(), jvNumber, companyCode, userId, "DTL",closedate, serialNo,closedate11,closedate1,serialNotot);
				totaldebit=totaldebit+list.getBalance();
				serialNo=serialNotot;
				
			}
			
		/*	jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS_TOT, new Object[] {jvNumber,"20050005","USD",1,credit,totaldebit,
					narration.toUpperCase(),"2005",credit,totaldebit,serialNotot,companyCode });*/
			
String nextdate=jdbcTemplate.queryForObject("SELECT TO_CHAR(DATE_TRUNC('MONTH', TO_DATE('"+date+"', 'mm/yyyy')::date)  + INTERVAL '1 month' - INTERVAL '1 day' + INTERVAL '1 day', 'dd/mm/yyyy') AS last_date_of_previous_month;",String.class);

			
			bean1.setJvNumber(jvNumber);
			bean1.setNarration(narration);
			bean1.setDataOfIssue(nextdate);
			
			journalVoucherDAO.reverseJV(bean1);
			
			
			
		} catch (Exception sqle) {
			sqle.printStackTrace();

		}
	}
	
	private void generateJournalEntryNewcost(UnfinishedvoyageResultBean accountDtl, String userId, String companyCode,String jvNumber) {

		int serialNo = 0;
		int serialNotot=0;
		JournalVoucherDTO bean1=new JournalVoucherDTO();
		try {
			insertJvHeaderNewcost(accountDtl, jvNumber, companyCode, userId);
			String narration = "unfinished voyage expense of " + accountDtl.getCloseDate();
			double credit=0.0;
			double debit=0.0;
			double totaldebit=0;
			
			double retainedEarnings=0.0;
			
			

			List<UnfinishedvoyageBean> beanList = new ArrayList<>();
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			String closedate=accountDtl.getCloseDate()+" 23:59";	
			String voyage= jdbcTemplate.queryForObject(UnfinishedvoyageQueryUtil.costvoyage,new Object[] {closedate},String.class);
String sql="";
			sql = "select AH accountNo,a.acct_head_name as accountName,sum(COALESCE(cr,0)) usdCredit,sum(COALESCE(dr,0)) usdDebit,COALESCE((sum(COALESCE(dr,0)) -sum(COALESCE(cr,0))),0) balance,vessel_id vesselCode,voyage_no voyage_id,sector_id as sector from vw_operation_expenses_unfnished('"+voyage+"') IE "
					+ "left outer join  Account_head_master A on AH = ACCT_HEAD_CODE where (AH like '50%' or AH like '60%' or AH like '80%' ) and voucher_dt::date<= to_date('"+closedate+"', 'DD-MM-YYYY HH24:MI') and company_id in ('"+companyCode+"') group by AH,a.acct_head_name,vessel_id,voyage_id,sector";
			
			sql += " order by AH";
			
			beanList = jdbcTemplate.query(sql, 
					new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));
			accountDtl.setSubReport(beanList);
			
			
			for (UnfinishedvoyageBean list :accountDtl.getSubReport()) {
				serialNo = serialNo + 1;
				serialNotot=serialNo + 1;
				insertJvDetailsNewcost(list,list.getBalance(), jvNumber, companyCode, userId, "DTL",accountDtl.getCloseDate(), serialNo,serialNotot);
				totaldebit=totaldebit+list.getBalance();
				serialNo=serialNotot;

			}
			
			/*jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS_TOT_COST, new Object[] {jvNumber,"10090019","USD",1,totaldebit,credit,
					narration.toUpperCase(),"1009",totaldebit,credit,serialNotot,companyCode });*/
			
String narration1 = "unfinished voyage expense of"+ accountDtl.getCloseDate();
			

			String nextdate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+accountDtl.getCloseDate()+"'::date + INTERVAL '1 day','DD/MM/YYYY') AS month_name",String.class);
			
			bean1.setJvNumber(jvNumber);
			bean1.setNarration(narration1);
			bean1.setDataOfIssue(nextdate);
			
			journalVoucherDAO.reverseJV(bean1);
			
			
		} catch (Exception sqle) {
			sqle.printStackTrace();

		}
	}
	
	public void insertJvHeaderNew(UnfinishedvoyageResultBean account, String jvNumber, String compId, String userId) {
		try{
		String narration = "unfinished voyage income of " + account.getCloseDate();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_JV_HEADER,
				new Object[] { jvNumber, account.getCloseDate(),narration.toUpperCase(), compId, userId });
	}catch(Exception e){
		e.printStackTrace();
	}
		
		

	}
	
	public void insertJvHeadersumNew(UnfinishedvoyageResultBean account, String jvNumber, String compId, String userId) {
		try{
			
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+account.getCloseDate()+"'::date, 'Mon') AS month_name",String.class);
			String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+account.getCloseDate()+"'::date, 'YYYY') AS year",String.class);


		String narration = "ROB Revenue for Voyages_" + closedate+"  "+year;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_JV_HEADER,
				new Object[] { jvNumber, account.getCloseDate(),narration.toUpperCase(), compId, userId });
	}catch(Exception e){
		e.printStackTrace();
	}
		
		

	}
	
	public void insertJvHeadercossumNew(UnfinishedvoyageResultBean account, String jvNumber, String compId, String userId) {
		try{
			
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+account.getCloseDate()+"'::date, 'Mon') AS month_name",String.class);
			String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+account.getCloseDate()+"'::date, 'YYYY') AS year",String.class);


		String narration = "ROB Cost for Voyages_" + closedate+"  "+year;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_JV_HEADER,
				new Object[] { jvNumber, account.getCloseDate(),narration.toUpperCase(), compId, userId });
	}catch(Exception e){
		e.printStackTrace();
	}
		
		

	}
	
	public void insertJvHeaderNewcomp(UnfinishedvoyageResultBean account, String jvNumber, String compId, String userId) {
		try{
			
			String date=account.getMonth()+"/"+account.getYear();
			String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR(DATE_TRUNC('MONTH', TO_DATE('"+date+"', 'mm/yyyy')::date)  + INTERVAL '1 month' - INTERVAL '1 day', 'dd/mm/yyyy') AS last_date_of_previous_month;",String.class);
			String closedate11=jdbcTemplate.queryForObject("SELECT to_char(to_date('"+date+"','mm/yyyy hh24:mi'), 'MON') as currentmon;",String.class);
			String closedate1=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"','mm/yyyy hh24:mi') + interval '1 month'), 'MON') AS next_month_name;",String.class);

		
			
		String narration = "Finished voyage- Income for "+closedate11+ " accounted in " +closedate1;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_JV_HEADER,
				new Object[] { jvNumber,closedate,narration.toUpperCase(), compId, userId });
	}catch(Exception e){
		e.printStackTrace();
	}
		
		

	}
	
	public void insertJvHeaderNewcostcomp(UnfinishedvoyageResultBean account, String jvNumber, String compId, String userId) {
		try{
			
			String date=account.getMonth()+"/"+account.getYear();
			String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR(DATE_TRUNC('MONTH', TO_DATE('"+date+"', 'mm/yyyy')::date)  + INTERVAL '1 month' - INTERVAL '1 day', 'dd/mm/yyyy') AS last_date_of_previous_month;",String.class);
	
			String closedate11=jdbcTemplate.queryForObject("SELECT to_char(to_date('"+date+"','mm/yyyy hh24:mi'), 'MON') as currentmon;",String.class);
			String closedate1=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"','mm/yyyy hh24:mi') + interval '1 month'), 'MON') AS next_month_name;",String.class);

		
			
		String narration = "Finished voyage- Expense for "+closedate11+ " accounted in " +closedate1;
			
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_JV_HEADER,
				new Object[] { jvNumber, closedate, narration, compId, userId });
	}catch(Exception e){
		e.printStackTrace();
	}

	}
	
	public void insertJvHeaderNewcost(UnfinishedvoyageResultBean account, String jvNumber, String compId, String userId) {
		try{
			
			
		String narration = "unfinished voyage expense of " + account.getCloseDate();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(ClosingAccountsInExQueryUtil.INSERT_JV_HEADER,
				new Object[] { jvNumber, account.getCloseDate(), narration, compId, userId });
	}catch(Exception e){
		e.printStackTrace();
	}

	}
	
	public void insertJvDetailsNew(UnfinishedvoyageBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo,int serialNotot) {
try{
	double credit=0.0;
	double debit=0.0;
	
		String narration = "unfinished voyage income of "+ todate+" "+account.getVoyage_id();

		System.out.println("narration" + narration);
		

		
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = account.getAccountNo().substring(0, 4);

		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		
		if(balance1!=0){
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber, account.getAccountNo(), "USD", 1, balance1,debit,
				narration.toUpperCase(), subGroup,balance1,debit, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] {jvNumber,"20020008","USD",1,credit,balance1,
				narration.toUpperCase(),"2002",credit,balance1,serialNotot,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector() });
		}
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewsum(UnfinishedvoyageBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "ROB Revenue for Voyages_"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "20020008".substring(0, 4);
if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"20020008", "USD", 1, balance1,debit,
				narration.toUpperCase(), subGroup,balance1,debit, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
}
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewsum4(UnfinishedvoyageBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
	//	String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


	String narration = "ROB Revenue for Voyages_"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	
	System.out.println("narration" + narration);
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "20020008".substring(0, 4);
if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"20020008", "USD", 1, balance1,debit,
				narration.toUpperCase(), subGroup,balance1,debit, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
}
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewsum1(UnfinishedvoyageBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
		//String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


		String narration = "ROB Revenue for Voyages_"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	System.out.println("narration" + narration);

		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "40000040".substring(0, 4);
if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"40000040", "USD", 1, credit,balance1,
				narration.toUpperCase(), subGroup,credit,balance1, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
}	
/*		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS_TOT, new Object[] {jvNumber,"20020008","USD",1,credit,totaldebit,
				narration.toUpperCase(),"2002",credit,totaldebit,serialNotot,companyCode });*/
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewsum5(UnfinishedvoyageBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
		//String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


		String narration = "ROB Revenue for Voyages_"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	System.out.println("narration" + narration);

		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "40000040".substring(0, 4);
if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"40000040", "USD", 1, credit,balance1,
				narration.toUpperCase(), subGroup,credit,balance1, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
}	
/*		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS_TOT, new Object[] {jvNumber,"20020008","USD",1,credit,totaldebit,
				narration.toUpperCase(),"2002",credit,totaldebit,serialNotot,companyCode });*/
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewsum2(UnfinishedvoyageBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
		//String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


		String narration = "ROB Revenue for Voyages_"+" "+account.getVoyage_id() +" "+ closedate+" "+year;

	System.out.println("narration" + narration);
		
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "10090018".substring(0, 4);
if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"10090018", "USD", 1, balance1,debit,
				narration.toUpperCase(), subGroup,balance1,debit, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
}
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewsum6(UnfinishedvoyageBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
		//String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();
	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


		String narration = "ROB Revenue for Voyages_"+" "+account.getVoyage_id() +" "+ closedate+" "+year;

	System.out.println("narration" + narration);
		
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "10090018".substring(0, 4);
if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"10090018", "USD", 1, balance1,debit,
				narration.toUpperCase(), subGroup,balance1,debit, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
}
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewsum3(UnfinishedvoyageBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
		//String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();

	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


		String narration = "ROB Revenue for Voyages_"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	System.out.println("narration" + narration);
		
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "40000040".substring(0, 4);
if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"40000040", "USD", 1, credit,balance1,
				narration.toUpperCase(), subGroup,credit,balance1, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
}		
/*		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS_TOT, new Object[] {jvNumber,"20020008","USD",1,credit,totaldebit,
				narration.toUpperCase(),"2002",credit,totaldebit,serialNotot,companyCode });*/
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewsum7(UnfinishedvoyageBean account,Double balance1,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo) {
try{
	double credit=0.0;
	double debit=0.0;
	
		//String narration = "unfinished voyage rob revenue of "+ todate+" "+account.getVoyage_id();

	String query = " set datestyle to DMY" ;
	jdbcTemplate.execute(query);
		
		String closedate=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'Mon') AS month_name",String.class);
		String year=jdbcTemplate.queryForObject("SELECT TO_CHAR('"+todate+"'::date, 'YYYY') AS year",String.class);


		String narration = "ROB Revenue for Voyages_"+" "+account.getVoyage_id() +" "+ closedate+" "+year;
	System.out.println("narration" + narration);
		
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = "40000040".substring(0, 4);
if(balance1!=0){
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber,"40000040", "USD", 1, credit,balance1,
				narration.toUpperCase(), subGroup,credit,balance1, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
}		
/*		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS_TOT, new Object[] {jvNumber,"20020008","USD",1,credit,totaldebit,
				narration.toUpperCase(),"2002",credit,totaldebit,serialNotot,companyCode });*/
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	
	public void insertJvDetailsNewincome(UnfinishedvoyageBean account,Double balance,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo,String date1,String date2,int serialNotot) {
try{
	double credit=0.0;
	double debit=0.0;
	
	
		 
	String narration = "Finished voyage- Income for "+date1+ " accounted in " +date2;
	
		System.out.println("narration" + narration);
		
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = account.getAccountNo().substring(0, 4);
if(balance!=0){
		 JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS_COST, new Object[] { jvNumber, account.getAccountNo(), "USD", 1,debit,balance,
					narration.toUpperCase(), subGroup,debit,balance, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
			
			jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS_COST, new Object[] {jvNumber,"10090018","USD",1,balance,credit,
					narration.toUpperCase(),"1009",balance,credit,serialNotot,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
}
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	
	public void insertJvDetailsNewcost(UnfinishedvoyageBean account,Double balance,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo,int serialNotot) {
try{
	double credit=0.0;
	double debit=0.0;
		 
		String narration = "unfinished voyage expense of " + todate +" "+account.getVoyage_id();;

		System.out.println("narration" + narration);
		
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();
			credit="0";
		}*/
		
		String subGroup = "";
		 subGroup = account.getAccountNo().substring(0, 4);
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		if(balance!=0){
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS_COST, new Object[] { jvNumber, account.getAccountNo(), "USD", 1,debit,balance,
				narration.toUpperCase(), subGroup,debit,balance, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		
		jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS_COST, new Object[] {jvNumber,"10090019","USD",1,balance,credit,
				narration.toUpperCase(),"1009",balance,credit,serialNotot,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		}
}catch(Exception e){
	e.printStackTrace();
}
	}
	
	public void insertJvDetailsNewexpense(UnfinishedvoyageBean account,Double balance,String jvNumber, String compId, String userId, String flag,
			String todate, int serailNo,String date,String date1,int serialNotot) {
try{
	double credit=0.0;
	double debit=0.0;
	
	int serailNo1=0;
	String narration = "Finished voyage- Expense for "+date+ " accounted in " +date1;

		System.out.println("narration" + narration);
		
		/*if(account.getBalance().startsWith("-")){
			 credit =account.getBalance();
			 debit="0";
		}else{
			debit = account.getBalance();.12
			credit="0";
		}*/
	/*	Integer count=jdbcTemplate.queryForObject("select count(*) from journalnumber_hdr where journal_no='"+jvNumber+"'",Integer.class);*/

		String subGroup = "";
		 subGroup = account.getAccountNo().substring(0, 4);
		
		 /*	 if(serailNo==1 && count==0){
serialNotot=serailNo+1;
		 }else{
			 
			 serailNo=serailNo+2;
			 serialNotot=serailNo+1;
		 }*/
		 JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		 if(balance!=0){
			jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] { jvNumber, account.getAccountNo(), "USD", 1, balance,debit,
					narration.toUpperCase(), subGroup,balance,debit, serailNo,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
			
			jdbcTemplate.update(UnfinishedvoyageQueryUtil.INSERT_JV_DETAILS, new Object[] {jvNumber,"20050005","USD",1,credit,balance,
					narration.toUpperCase(),"2005",credit,balance,serialNotot,compId,account.getVesselCode(),account.getVoyage_id(),account.getSector()});
		 }
			
}catch(Exception e){
	e.printStackTrace();
}
	}

	
	
	
	
	@Override
	public List<UnfinishedvoyageBean> generateExcelReport(UnfinishedvoyageBean invoicelist) throws Exception {
	
		List<UnfinishedvoyageBean> listbean = new ArrayList<>();
		
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
					listbean = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuequery,new Object[] {closedate}, new BeanPropertyRowMapper<>(UnfinishedvoyageBean.class));

	


					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean;
	}
	
	
	
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecost(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
					listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecost,new Object[] {closedate}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));

	


					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	@Override
	public List<UnfinishedvoyagecostBean> getvoyage(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
					listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostvoyageget,new Object[] {closedate}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));

	


					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecost3shet(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
					listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostunoisheet3,new Object[] {closedate}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));

	


					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostpoandagnshet(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
					listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostunoisheet9,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));

	


					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostsheet2(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
					listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheet2,new Object[] {closedate}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));

	


					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	

	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostsheet3(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
					listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheet3,new Object[] {closedate}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));

	


					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostsheetflssum(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
					listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheet3sum,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));

	


					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostchire(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
					listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheetchire,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));

	


					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostswap(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
					listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheetswap,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));

	


					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostdf(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
					listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheetdf,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));

	


					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostslot(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
					listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheetslot,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));

	


					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostvlsfo(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		List<UnfinishedvoyagecostBean> listbean2 = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
					listbean2 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.saverevenuecostsheetvlsfo,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));

					if(invoicelist.isFlag()){
						listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.savedrevenuecostsheetvlsfo,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
										}else{
											listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheetvlsfo,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
										}
					
					 int count=jdbcTemplate.queryForObject("select count(*) from robvoyagecostbunker_store where closedate='"+invoicelist.getCloseDate()+"' and company='"+invoicelist.getCompany()+"'",Integer.class); 
					 if(invoicelist.isFlag()&&count==0){
					 listbean2= jdbcTemplate.query(UnfinishedvoyageQueryUtil.saverevenuecostsheetvlsfo,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					 }

					if(invoicelist.isFlag()&&count==0){
						for (UnfinishedvoyagecostBean objUnfinishedvoyagecostBean : listbean2) {
							
							jdbcTemplate.update(UnfinishedvoyageQueryUtil.ADD_Robcostdatabunker_DTL,
									new Object[] {objUnfinishedvoyagecostBean.getVesselCode(),objUnfinishedvoyagecostBean.getVoyage_id(),objUnfinishedvoyagecostBean.getSector(),objUnfinishedvoyagecostBean.getRobconsusd(),userDetails.getUserId(),invoicelist.isFlag(),closedate,invoicelist.getCompany(),"BT012",objUnfinishedvoyagecostBean.getClosingrobq()
											,objUnfinishedvoyagecostBean.getClosingrobusd(),objUnfinishedvoyagecostBean.getPurchaseqty(),objUnfinishedvoyagecostBean.getPurchaseusd(),objUnfinishedvoyagecostBean.getRobconsquan(),objUnfinishedvoyagecostBean.getClosingbukq(),objUnfinishedvoyagecostBean.getClosingbukusd(),objUnfinishedvoyagecostBean.getQty1(),
											objUnfinishedvoyagecostBean.getQty2(),objUnfinishedvoyagecostBean.getQty3(),objUnfinishedvoyagecostBean.getQty4(),objUnfinishedvoyagecostBean.getUsd1(),objUnfinishedvoyagecostBean.getUsd2(),objUnfinishedvoyagecostBean.getUsd3(),objUnfinishedvoyagecostBean.getUsd4(),objUnfinishedvoyagecostBean.getVesseloptr()});
							
						}
			}
					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostlsmgo(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		List<UnfinishedvoyagecostBean> listbean2 = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
	
					if(invoicelist.isFlag()){
						listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.savedrevenuecostsheetlsmgo,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
										}else{
											listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheetlsmgo,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
										}
					
					 int count=jdbcTemplate.queryForObject("select count(*) from robvoyagecostbunker_store where closedate='"+invoicelist.getCloseDate()+"' and company='"+invoicelist.getCompany()+"'",Integer.class); 
					 if(invoicelist.isFlag()&&count==0){
							listbean2=jdbcTemplate.query(UnfinishedvoyageQueryUtil.saverevenuecostsheetlsmgo,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					 }
					
					if(invoicelist.isFlag()&&count==0){
						for (UnfinishedvoyagecostBean objUnfinishedvoyagecostBean : listbean2) {
							
							jdbcTemplate.update(UnfinishedvoyageQueryUtil.ADD_Robcostdatabunker_DTL,
									new Object[] {objUnfinishedvoyagecostBean.getVesselCode(),objUnfinishedvoyagecostBean.getVoyage_id(),objUnfinishedvoyagecostBean.getSector(),objUnfinishedvoyagecostBean.getRobconsusd(),userDetails.getUserId(),invoicelist.isFlag(),closedate,invoicelist.getCompany(),"BT010",objUnfinishedvoyagecostBean.getClosingrobq()
											,objUnfinishedvoyagecostBean.getClosingrobusd(),objUnfinishedvoyagecostBean.getPurchaseqty(),objUnfinishedvoyagecostBean.getPurchaseusd(),objUnfinishedvoyagecostBean.getRobconsquan(),objUnfinishedvoyagecostBean.getClosingbukq(),objUnfinishedvoyagecostBean.getClosingbukusd(),objUnfinishedvoyagecostBean.getQty1(),
											objUnfinishedvoyagecostBean.getQty2(),objUnfinishedvoyagecostBean.getQty3(),objUnfinishedvoyagecostBean.getQty4(),objUnfinishedvoyagecostBean.getUsd1(),objUnfinishedvoyagecostBean.getUsd2(),objUnfinishedvoyagecostBean.getUsd3(),objUnfinishedvoyagecostBean.getUsd4(),objUnfinishedvoyagecostBean.getVesseloptr()});
							
						}
			}

					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostmgo(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		List<UnfinishedvoyagecostBean> listbean2 = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));


					if(invoicelist.isFlag()){
						listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.savedrevenuecostsheetmgo,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
										}else{
											listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheetmgo,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
										}
					
					 int count=jdbcTemplate.queryForObject("select count(*) from robvoyagecostbunker_store where closedate='"+invoicelist.getCloseDate()+"' and company='"+invoicelist.getCompany()+"'",Integer.class); 
					 if(invoicelist.isFlag()&&count==0){
							listbean2=jdbcTemplate.query(UnfinishedvoyageQueryUtil.saverevenuecostsheetmgo,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					 }

					if(invoicelist.isFlag()&&count==0){
						for (UnfinishedvoyagecostBean objUnfinishedvoyagecostBean : listbean2) {
							
							jdbcTemplate.update(UnfinishedvoyageQueryUtil.ADD_Robcostdatabunker_DTL,
									new Object[] {objUnfinishedvoyagecostBean.getVesselCode(),objUnfinishedvoyagecostBean.getVoyage_id(),objUnfinishedvoyagecostBean.getSector(),objUnfinishedvoyagecostBean.getRobconsusd(),userDetails.getUserId(),invoicelist.isFlag(),closedate,invoicelist.getCompany(),"BT002",objUnfinishedvoyagecostBean.getClosingrobq()
											,objUnfinishedvoyagecostBean.getClosingrobusd(),objUnfinishedvoyagecostBean.getPurchaseqty(),objUnfinishedvoyagecostBean.getPurchaseusd(),objUnfinishedvoyagecostBean.getRobconsquan(),objUnfinishedvoyagecostBean.getClosingbukq(),objUnfinishedvoyagecostBean.getClosingbukusd(),objUnfinishedvoyagecostBean.getQty1(),
											objUnfinishedvoyagecostBean.getQty2(),objUnfinishedvoyagecostBean.getQty3(),objUnfinishedvoyagecostBean.getQty4(),objUnfinishedvoyagecostBean.getUsd1(),objUnfinishedvoyagecostBean.getUsd2(),objUnfinishedvoyagecostBean.getUsd3(),objUnfinishedvoyagecostBean.getUsd4(),objUnfinishedvoyagecostBean.getVesseloptr()});
							
						}
			}
					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostlsfo(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		List<UnfinishedvoyagecostBean> listbean2 = new ArrayList<>();

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));

					
					if(invoicelist.isFlag()){
						listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.savedrevenuecostsheetlsfo,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
										}else{
											listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheetlsfo,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
										}
					 int count=jdbcTemplate.queryForObject("select count(*) from robvoyagecostbunker_store where closedate='"+invoicelist.getCloseDate()+"' and company='"+invoicelist.getCompany()+"'",Integer.class); 
					 if(invoicelist.isFlag()&&count==0){
							listbean2=jdbcTemplate.query(UnfinishedvoyageQueryUtil.saverevenuecostsheetlsfo,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					 }
					 
					if(invoicelist.isFlag()&&count==0){
						for (UnfinishedvoyagecostBean objUnfinishedvoyagecostBean : listbean2) {
							
							jdbcTemplate.update(UnfinishedvoyageQueryUtil.ADD_Robcostdatabunker_DTL,
									new Object[] {objUnfinishedvoyagecostBean.getVesselCode(),objUnfinishedvoyagecostBean.getVoyage_id(),objUnfinishedvoyagecostBean.getSector(),objUnfinishedvoyagecostBean.getRobconsusd(),userDetails.getUserId(),invoicelist.isFlag(),closedate,invoicelist.getCompany(),"BT001",objUnfinishedvoyagecostBean.getClosingrobq()
											,objUnfinishedvoyagecostBean.getClosingrobusd(),objUnfinishedvoyagecostBean.getPurchaseqty(),objUnfinishedvoyagecostBean.getPurchaseusd(),objUnfinishedvoyagecostBean.getRobconsquan(),objUnfinishedvoyagecostBean.getClosingbukq(),objUnfinishedvoyagecostBean.getClosingbukusd(),objUnfinishedvoyagecostBean.getQty1(),
											objUnfinishedvoyagecostBean.getQty2(),objUnfinishedvoyagecostBean.getQty3(),objUnfinishedvoyagecostBean.getQty4(),objUnfinishedvoyagecostBean.getUsd1(),objUnfinishedvoyagecostBean.getUsd2(),objUnfinishedvoyagecostBean.getUsd3(),objUnfinishedvoyagecostBean.getUsd4(),objUnfinishedvoyagecostBean.getVesseloptr()});
							
						}
			}

					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostinsu(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
					listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheetinsu,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));

	


					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostrob(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		List<UnfinishedvoyagecostBean> listbean2 = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
	
if(invoicelist.isFlag()){
	listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.savedrevenuecostsheetrob,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					}else{
						listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheetrob,new Object[] {closedate,invoicelist.getCompany(),invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					}
                    //int count=
               int count=jdbcTemplate.queryForObject("select count(*) from robvoyagecostdata_store where closedate='"+invoicelist.getCloseDate()+"' and company='"+invoicelist.getCompany()+"'",Integer.class); 
if(invoicelist.isFlag()&&count==0){
listbean2= jdbcTemplate.query(UnfinishedvoyageQueryUtil.stroerevenuecostsheetrob,new Object[] {closedate,invoicelist.getCompany(),invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
}

					if(invoicelist.isFlag()&&count==0){
					for (UnfinishedvoyagecostBean objUnfinishedvoyagecostBean : listbean2) {
						
						jdbcTemplate.update(UnfinishedvoyageQueryUtil.ADD_Robcostdata_DTL,
								new Object[] {objUnfinishedvoyagecostBean.getVesselCode(),objUnfinishedvoyagecostBean.getVoyage_id(),objUnfinishedvoyagecostBean.getSector(),objUnfinishedvoyagecostBean.getCharter_cost(),objUnfinishedvoyagecostBean.getInsurance_cost(),objUnfinishedvoyagecostBean.getPort_cost(),objUnfinishedvoyagecostBean.getAgency_cost(),objUnfinishedvoyagecostBean.getSlotcost(),objUnfinishedvoyagecostBean.getSharejv(),objUnfinishedvoyagecostBean.getBunker_cy(),userDetails.getUserId(),invoicelist.isFlag(),closedate,invoicelist.getCompany(),objUnfinishedvoyagecostBean.getActivityname(),objUnfinishedvoyagecostBean.getCommencedate(),objUnfinishedvoyagecostBean.getCompletiondate(),objUnfinishedvoyagecostBean.getTotal_cost(),objUnfinishedvoyagecostBean.getVesseloptr()});
						
					}
		}
					
					
					
			
				
		
		
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostsheet4(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
			String voyCode = "'";
			//listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheet3,new Object[] {closedate}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					List<String> lVoyage = new ArrayList<>();
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(UnfinishedvoyageQueryUtil.revenuecostsheet4,new Object[] {closedate});
					for (Map row : rows) {
						lVoyage.add((String) row.get("voyage_id"));
					}

					for (int i = 0; i < lVoyage.size(); i++) {
						if (voyCode == "'") {
							voyCode += lVoyage.get(i);
						} else {
							voyCode += "," + lVoyage.get(i);
						}
					}
	
					voyCode += "'";
					
					String sDynamicQuery=UnfinishedvoyageQueryUtil.revenuecostsheet5;
					
			
					sDynamicQuery += " from vw_get_freight_manifest_111_rev(" + voyCode + ",'"+ closedate +"')";
					
					System.out.println(sDynamicQuery);
		
					listbean1 = jdbcTemplate.query(sDynamicQuery, 
							new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostsheet5(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		
		
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
			String voyCode = "'";
			//listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheet3,new Object[] {closedate}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					List<String> lVoyage = new ArrayList<>();
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(UnfinishedvoyageQueryUtil.revenuecostsheet4,new Object[] {closedate});
					for (Map row : rows) {
						lVoyage.add((String) row.get("voyage_id"));
					}

					for (int i = 0; i < lVoyage.size(); i++) {
						if (voyCode == "'") {
							voyCode += lVoyage.get(i);
						} else {
							voyCode += "," + lVoyage.get(i);
						}
					}
	
					voyCode += "'";
					
					String sDynamicQuery=UnfinishedvoyageQueryUtil.revenuecostsheet6;
					
			
					sDynamicQuery += " from vw_get_freight_manifest_111_rev_revenue(" + voyCode + ",'"+ closedate +"') v left join voyage vm on vm.voyage_id=v.voyage where vm.company_wise='"+invoicelist.getCompany() +"'";
					
					System.out.println(sDynamicQuery);
		
					listbean1 = jdbcTemplate.query(sDynamicQuery, 
							new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	
	
	@Override
	public List<UnfinishedvoyagecostBean> generatecostsum(UnfinishedvoyagecostBean invoicelist) throws Exception {
		
		List<UnfinishedvoyagecostBean> listbean1 = new ArrayList<>();
		List<UnfinishedvoyagecostBean> listbean2 = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int type=0;
		try{
			String closedate=invoicelist.getCloseDate()+" 23:59";
			/*String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);*/
					//listbean = jdbcTemplate.query(UnfinisedvoyageQueryUtil.revenuequery,new Object[] {invoicelist.getCloseDate(),invoicelist.getCloseDate()}, new BeanPropertyRowMapper<>(UnfinisedvoyageBean.class));
			String voyCode = "'";
			//listbean1 = jdbcTemplate.query(UnfinishedvoyageQueryUtil.revenuecostsheet3,new Object[] {closedate}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					List<String> lVoyage = new ArrayList<>();
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(UnfinishedvoyageQueryUtil.revenuecostsheet4,new Object[] {closedate});
					for (Map row : rows) {
						lVoyage.add((String) row.get("voyage_id"));
					}

					for (int i = 0; i < lVoyage.size(); i++) {
						if (voyCode == "'") {
							voyCode += lVoyage.get(i);
						} else {
							voyCode += "," + lVoyage.get(i);
						}
					}
	
					voyCode += "'";
					
					String sDynamicQuery=null;
					if(!invoicelist.isRevenueflag()){			
					sDynamicQuery="select voyage_id,cmrevenuebilled,cmrevenueaccrual,dfcmrevenuebilled,dfcmrevenueaccrual from vw_get_unfinished_voyages_unfinished_voyage_sum(" + voyCode + ",'"+ closedate +"','"+invoicelist.getCompany() +"')";
		}
					
					 int count=jdbcTemplate.queryForObject("select count(*) from robvoyagerevenuedata_store where closedate='"+invoicelist.getCloseDate()+"' and company='"+invoicelist.getCompany()+"'",Integer.class); 
					 if(invoicelist.isRevenueflag()&&count==0){
					 listbean2= jdbcTemplate.query(UnfinishedvoyageQueryUtil.saverevenuecostsheetvlsfo,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					 }
					 
						if(invoicelist.isRevenueflag()&&count==0){
							for (UnfinishedvoyagecostBean objUnfinishedvoyagecostBean : listbean2) {
								
								jdbcTemplate.update(UnfinishedvoyageQueryUtil.ADD_Robcostdatarevenue_DTL,
										new Object[] {objUnfinishedvoyagecostBean.getVoyage_id(),objUnfinishedvoyagecostBean.getCmrevenuebilled(),objUnfinishedvoyagecostBean.getCmrevenueaccrual(),objUnfinishedvoyagecostBean.getDfcmrevenuebilled(),objUnfinishedvoyagecostBean.getDfcmrevenueaccrual(),closedate,invoicelist.getCompany(),userDetails.getUserId(),invoicelist.isRevenueflag()});
								
							}
				}
					
					
					System.out.println(sDynamicQuery);
					if(!invoicelist.isRevenueflag()){	
					listbean1 = jdbcTemplate.query(sDynamicQuery, 
							new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					}else{
						listbean1= jdbcTemplate.query(UnfinishedvoyageQueryUtil.saverevenuesheet,new Object[] {closedate,invoicelist.getCompany()}, new BeanPropertyRowMapper<>(UnfinishedvoyagecostBean.class));
					}
		}
			   catch(Exception e){
			e.printStackTrace();
		}
		
		return listbean1;
	}
	
	
	@Override
	public UnfinishedvoyageResultBean barValues(UnfinishedvoyageResultBean dashBrdBean) {
		UnfinishedvoyageResultBean resBean = new UnfinishedvoyageResultBean();
		
		List <UnfinishedvoyageResultBean> crewData = new ArrayList<>();
		List <UnfinishedvoyageResultBean> insuranceData = new ArrayList<>();
		List <UnfinishedvoyageResultBean> commIsmLegalData = new ArrayList<>();
		List <UnfinishedvoyageResultBean> lubChemGasData = new ArrayList<>();
		List <UnfinishedvoyageResultBean> storeAndSparesData = new ArrayList<>();
		List <UnfinishedvoyageResultBean> repairesAndUpdate = new ArrayList<>();
		List <UnfinishedvoyageResultBean> otherExpData = new ArrayList<>();
		
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
         try {
			
        	
        	 
        	    
				//start queries 
        	 
        	   String crewDataQuery="select cmrvenuebilled as cmrevbill from vw_get_rob_revenue_deatils()";
        	   String insuranceDataQuery="select cmrvenueaccural as cmrevaccu  from vw_get_rob_revenue_deatils()";
        	   String commIsmLegalDataQuery="select dfcmrvenuebilled as dfcmrvebill from vw_get_rob_revenue_deatils() ";
        	   String lubChemGasDataQuery="select dfcmrvenueaccural as dfcmrveacc from vw_get_rob_revenue_deatils() ";
        	   
        	   
        	   crewData=jdbcTemplate.query(crewDataQuery,new Object[] { }, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
        	   insuranceData=jdbcTemplate.query(insuranceDataQuery,new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
        	   commIsmLegalData=jdbcTemplate.query(commIsmLegalDataQuery,new Object[] { }, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
        	   lubChemGasData=jdbcTemplate.query(lubChemGasDataQuery,new Object[] { }, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
        	  
			
				
				resBean.setCmrevebill(crewData);
				resBean.setCmreveaccu(insuranceData);
				resBean.setDfcmrevebill(commIsmLegalData);
				resBean.setDfcmreveaccu(lubChemGasData);
				
		} catch (Exception e) {
			resBean.setSuccess(false);
			e.printStackTrace();
			
	}
         return resBean;
	}
	
	@Override
	public UnfinishedvoyageResultBean barValuescost(UnfinishedvoyageResultBean dashBrdBean) {
		UnfinishedvoyageResultBean resBean = new UnfinishedvoyageResultBean();
		
		List <UnfinishedvoyageResultBean> crewData = new ArrayList<>();
		List <UnfinishedvoyageResultBean> insuranceData = new ArrayList<>();
		List <UnfinishedvoyageResultBean> commIsmLegalData = new ArrayList<>();
		List <UnfinishedvoyageResultBean> lubChemGasData = new ArrayList<>();
		List <UnfinishedvoyageResultBean> storeAndSparesData = new ArrayList<>();
		List <UnfinishedvoyageResultBean> repairesAndUpdate = new ArrayList<>();
		List <UnfinishedvoyageResultBean> otherExpData = new ArrayList<>();
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
         try {
			
        	
        	 
        	    
				//start queries 
        	 
        	   String crewDataQuery="  select charter_cost from vw_get_rob_cost_deatils()";
        	   String insuranceDataQuery=" select bunker as bunkers from vw_get_rob_cost_deatils()";
        	   String commIsmLegalDataQuery="select insurence from vw_get_rob_cost_deatils()";
        	   String lubChemGasDataQuery="select port_cost from vw_get_rob_cost_deatils()";
        	   String lubChemGasDataQuery1="select agency_cost from vw_get_rob_cost_deatils()";
        	   String lubChemGasDataQuery2="select sharejv as sharejvs from vw_get_rob_cost_deatils()";
        	   String lubChemGasDataQuery3="select slocost as slocosts from vw_get_rob_cost_deatils()";

        	   
        	   crewData=jdbcTemplate.query(crewDataQuery,new Object[] { }, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
        	   insuranceData=jdbcTemplate.query(insuranceDataQuery,new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
        	   commIsmLegalData=jdbcTemplate.query(commIsmLegalDataQuery,new Object[] { }, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
        	   lubChemGasData=jdbcTemplate.query(lubChemGasDataQuery,new Object[] { }, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
        	   storeAndSparesData=jdbcTemplate.query(lubChemGasDataQuery1,new Object[] { }, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
        	   repairesAndUpdate=jdbcTemplate.query(lubChemGasDataQuery2,new Object[] { }, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
        	   otherExpData=jdbcTemplate.query(lubChemGasDataQuery3,new Object[] { }, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));

			
				
				resBean.setChartercost(crewData);
				resBean.setBunker(insuranceData);
				resBean.setInsurance(commIsmLegalData);
				resBean.setPortcost(lubChemGasData);
				resBean.setAgencycost(storeAndSparesData);
				resBean.setSharejv(repairesAndUpdate);
				resBean.setSlocost(otherExpData);

				
		} catch (Exception e) {
			resBean.setSuccess(false);
			e.printStackTrace();
			
	}
         return resBean;
	}
	
	
	
	@Override
	public UnfinishedvoyageResultBean yearandmonth(UnfinishedvoyageResultBean dashBrdBean) {
		UnfinishedvoyageResultBean resBean = new UnfinishedvoyageResultBean();
		List <UnfinishedvoyageResultBean> showyearandmonth = new ArrayList<>();
		
		
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
         try {
			
        	
        	 
        	    
				//start queries 
        	 
        	   String showCashFlowQuery="select * from get_year_and_month()";
        	   
           

         	   
        	   showyearandmonth=jdbcTemplate.query(showCashFlowQuery,new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
				
				resBean.setShowyearandmonth(showyearandmonth);
				
				
		} catch (Exception e) {
			resBean.setSuccess(false);
			e.printStackTrace();
			
	}

			
		return resBean;
	}
	
	
	@Override
	public UnfinishedvoyageResultBean flagcheck(UnfinishedvoyageResultBean dashBrdBean) {
		UnfinishedvoyageResultBean resBean = new UnfinishedvoyageResultBean();
		List <UnfinishedvoyageResultBean> showyearandmonth = new ArrayList<>();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		 Boolean flag=false;
		 Boolean revenueflag=false;
         try {
	String closdate=dashBrdBean.getCloseDate()+" 23:59";
	Integer cosflag=jdbcTemplate.queryForObject("select count(*) from robvoyagecostdata_store where closedate='"+closdate+"' and company='"+dashBrdBean.getCompany()+"' and created_by='"+userDetails.getUserId()+"'",Integer.class);
	Integer revflag=jdbcTemplate.queryForObject("select count(*) from robvoyagerevenuedata_store where closedate='"+closdate+"' and company='"+dashBrdBean.getCompany()+"' and created_by='"+userDetails.getUserId()+"'",Integer.class);

	       if(cosflag>0){
         flag=jdbcTemplate.queryForObject("select distinct flag from robvoyagecostdata_store where closedate='"+closdate+"' and company='"+dashBrdBean.getCompany()+"' and created_by='"+userDetails.getUserId()+"'",Boolean.class);
	       }
	       if(revflag>0){
           revenueflag=jdbcTemplate.queryForObject("select distinct flag as revenueflag from robvoyagerevenuedata_store where closedate='"+closdate+"' and company='"+dashBrdBean.getCompany()+"' and created_by='"+userDetails.getUserId()+"'",Boolean.class);
	       }
				resBean.setFlag(flag);
				resBean.setRevenueflag(revenueflag);
				
		} catch (Exception e) {
			resBean.setSuccess(false);
			e.printStackTrace();
			
	}

			
		return resBean;
	}
	


	
	@Override
	public UnfinishedvoyageResultBean showContainerTable1(UnfinishedvoyageResultBean dashBrdBean) {
		
		UnfinishedvoyageResultBean resBean = new UnfinishedvoyageResultBean();
		List <UnfinishedvoyageResultBean> showContainerTable1 = new ArrayList<>();
		
		
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
         try {
			
        	
        	 
        	    
        	//start queries 
        	 
      	   String vesselDetailsQuery="select * from vw_get_rob_revenue_deatils_cmrevenuebilled()";
      	   
      	  // String exeQuery = jdbcTemplate.queryForObject(vesselDetailsQuery, new Object[] {}, String.class);
      	   
      	 //end queries
				System.out.println(vesselDetailsQuery);
				
				
        	   showContainerTable1=jdbcTemplate.query(vesselDetailsQuery,new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
				
			 
				
				resBean.setShowContainerTable1(showContainerTable1);
				
		} catch (Exception e) {
			resBean.setSuccess(false);
			e.printStackTrace();
			
		}
				
		return resBean;
	}

	
	@Override
	public UnfinishedvoyageResultBean showContainerTable2(UnfinishedvoyageResultBean dashBrdBean) {
		
		UnfinishedvoyageResultBean resBean = new UnfinishedvoyageResultBean();
		List <UnfinishedvoyageResultBean> showContainerTable1 = new ArrayList<>();
		
		
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
         try {
			
        	
        	 
        	    
        	//start queries 
        	 
      	   String vesselDetailsQuery="select * from vw_get_rob_revenue_deatils_cmrvenueaccural()";
      	   
      	  // String exeQuery = jdbcTemplate.queryForObject(vesselDetailsQuery, new Object[] {}, String.class);
      	   
      	 //end queries
				System.out.println(vesselDetailsQuery);
				
				
        	   showContainerTable1=jdbcTemplate.query(vesselDetailsQuery,new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
				
			 
				
				resBean.setShowContainerTable2(showContainerTable1);
				
		} catch (Exception e) {
			resBean.setSuccess(false);
			e.printStackTrace();
			
		}
				
		return resBean;
	}

	
	@Override
	public UnfinishedvoyageResultBean showContainerTable3(UnfinishedvoyageResultBean dashBrdBean) {
		
		UnfinishedvoyageResultBean resBean = new UnfinishedvoyageResultBean();
		List <UnfinishedvoyageResultBean> showContainerTable1 = new ArrayList<>();
		
		
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
         try {
			
        	
        	 
        	    
        	//start queries 
        	 
      	   String vesselDetailsQuery="select * from vw_get_rob_revenue_deatils_dfcmrvenuebilled()";
      	   
      
				System.out.println(vesselDetailsQuery);
				
				
        	   showContainerTable1=jdbcTemplate.query(vesselDetailsQuery,new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
				
			 
				
				resBean.setShowContainerTable3(showContainerTable1);
				
		} catch (Exception e) {
			resBean.setSuccess(false);
			e.printStackTrace();
			
		}
				
		return resBean;
	}

	
	@Override
	public UnfinishedvoyageResultBean showContainerTable4(UnfinishedvoyageResultBean dashBrdBean) {
		
		UnfinishedvoyageResultBean resBean = new UnfinishedvoyageResultBean();
		List <UnfinishedvoyageResultBean> showContainerTable1 = new ArrayList<>();
		
		
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
         try {
			
        	
        	 
        	    
        	//start queries 
        	 
      	   String vesselDetailsQuery="select * from vw_get_rob_revenue_deatils_dfcmrvenueaccural()";
      	   
      
				System.out.println(vesselDetailsQuery);
				
				
        	   showContainerTable1=jdbcTemplate.query(vesselDetailsQuery,new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
				
			 
				
				resBean.setShowContainerTable4(showContainerTable1);
				
		} catch (Exception e) {
			resBean.setSuccess(false);
			e.printStackTrace();
			
		}
				
		return resBean;
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTablecost1(UnfinishedvoyageResultBean dashBrdBean) {
		
		UnfinishedvoyageResultBean resBean = new UnfinishedvoyageResultBean();
		List <UnfinishedvoyageResultBean> showContainerTable1 = new ArrayList<>();
		
		
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
         try {
			
        	
        	 
        	    
        	//start queries 
        	 
      	   String vesselDetailsQuery="select * from vw_get_rob_cost_deatils_charter_cost()";
      	   
      
				System.out.println(vesselDetailsQuery);
				
				
        	   showContainerTable1=jdbcTemplate.query(vesselDetailsQuery,new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
				
			 
				
				resBean.setShowContainerTablecostcharter(showContainerTable1);
				
		} catch (Exception e) {
			resBean.setSuccess(false);
			e.printStackTrace();
			
		}
				
		return resBean;
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTablecost2(UnfinishedvoyageResultBean dashBrdBean) {
		
		UnfinishedvoyageResultBean resBean = new UnfinishedvoyageResultBean();
		List <UnfinishedvoyageResultBean> showContainerTable1 = new ArrayList<>();
		
		
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
         try {
			
        	
        	 
        	    
        	//start queries 
        	 
      	   String vesselDetailsQuery="select * from vw_get_rob_cost_deatils_bunker()";
      	   
      
				System.out.println(vesselDetailsQuery);
				
				
        	   showContainerTable1=jdbcTemplate.query(vesselDetailsQuery,new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
				
			 
				
				resBean.setShowContainerTablebunker(showContainerTable1);
				
		} catch (Exception e) {
			resBean.setSuccess(false);
			e.printStackTrace();
			
		}
				
		return resBean;
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTablecost3(UnfinishedvoyageResultBean dashBrdBean) {
		
		UnfinishedvoyageResultBean resBean = new UnfinishedvoyageResultBean();
		List <UnfinishedvoyageResultBean> showContainerTable1 = new ArrayList<>();
		
		
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
         try {
			
        	
        	 
        	    
        	//start queries 
        	 
      	   String vesselDetailsQuery="select * from vw_get_rob_cost_deatils_insurence()";
      	   
      
				System.out.println(vesselDetailsQuery);
				
				
        	   showContainerTable1=jdbcTemplate.query(vesselDetailsQuery,new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
				
			 
				
				resBean.setShowContainerTableinsurance(showContainerTable1);
				
		} catch (Exception e) {
			resBean.setSuccess(false);
			e.printStackTrace();
			
		}
				
		return resBean;
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTablecost4(UnfinishedvoyageResultBean dashBrdBean) {
		
		UnfinishedvoyageResultBean resBean = new UnfinishedvoyageResultBean();
		List <UnfinishedvoyageResultBean> showContainerTable1 = new ArrayList<>();
		
		
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
         try {
			
        	
        	 
        	    
        	//start queries 
        	 
      	   String vesselDetailsQuery="select * from vw_get_rob_cost_deatils_port_cost()";
      	   
      
				System.out.println(vesselDetailsQuery);
				
				
        	   showContainerTable1=jdbcTemplate.query(vesselDetailsQuery,new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
				
			 
				
				resBean.setShowContainerTableport(showContainerTable1);
				
		} catch (Exception e) {
			resBean.setSuccess(false);
			e.printStackTrace();
			
		}
				
		return resBean;
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTablecost5(UnfinishedvoyageResultBean dashBrdBean) {
		
		UnfinishedvoyageResultBean resBean = new UnfinishedvoyageResultBean();
		List <UnfinishedvoyageResultBean> showContainerTable1 = new ArrayList<>();
		
		
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
         try {
			
        	
        	 
        	    
        	//start queries 
        	 
      	   String vesselDetailsQuery="select * from vw_get_rob_cost_deatils_agency_cost()";
      	   
      
				System.out.println(vesselDetailsQuery);
				
				
        	   showContainerTable1=jdbcTemplate.query(vesselDetailsQuery,new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
				
			 
				
				resBean.setShowContainerTableagency(showContainerTable1);
				
		} catch (Exception e) {
			resBean.setSuccess(false);
			e.printStackTrace();
			
		}
				
		return resBean;
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTablecost6(UnfinishedvoyageResultBean dashBrdBean) {
		
		UnfinishedvoyageResultBean resBean = new UnfinishedvoyageResultBean();
		List <UnfinishedvoyageResultBean> showContainerTable1 = new ArrayList<>();
		
		
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
         try {
			
        	
        	 
        	    
        	//start queries 
        	 
      	   String vesselDetailsQuery="select * from vw_get_rob_cost_deatils_sharejv()";
      	   
      
				System.out.println(vesselDetailsQuery);
				
				
        	   showContainerTable1=jdbcTemplate.query(vesselDetailsQuery,new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
				
			 
				
				resBean.setShowContainerTablesharejv(showContainerTable1);
				
		} catch (Exception e) {
			resBean.setSuccess(false);
			e.printStackTrace();
			
		}
				
		return resBean;
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTablecost7(UnfinishedvoyageResultBean dashBrdBean) {
		
		UnfinishedvoyageResultBean resBean = new UnfinishedvoyageResultBean();
		List <UnfinishedvoyageResultBean> showContainerTable1 = new ArrayList<>();
		
		
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
         try {
			
        	
        	 
        	    
        	//start queries 
        	 
      	   String vesselDetailsQuery="select * from vw_get_rob_cost_deatils_slocost()";
      	   
      
				System.out.println(vesselDetailsQuery);
				
				
        	   showContainerTable1=jdbcTemplate.query(vesselDetailsQuery,new Object[] {}, new BeanPropertyRowMapper<>(UnfinishedvoyageResultBean.class));
				
			 
				
				resBean.setShowContainerTableslot(showContainerTable1);
				
		} catch (Exception e) {
			resBean.setSuccess(false);
			e.printStackTrace();
			
		}
				
		return resBean;
	}
	
	
	
}

