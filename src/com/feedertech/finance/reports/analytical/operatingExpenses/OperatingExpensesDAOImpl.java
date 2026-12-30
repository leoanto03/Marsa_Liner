package com.feedertech.finance.reports.analytical.operatingExpenses;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ResultSetExtractor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerfomanceExcelBean;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageDtlBean;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageQueryUtil;
import com.feedertech.operations.voyage.planVoyage.VoyageBean;

@Repository
public class OperatingExpensesDAOImpl implements OperatingExpensesDAO {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<SelectivityBean> getVesselList(OperatingExpensesBean expensesBean) {
		List<SelectivityBean> vesselList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
				vesselList = jdbcTemplate.query(OperatingExpensesQueryUtil.GET_VESSEL_LIST_SIN_1, new Object[] {  },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
			else{
				vesselList = jdbcTemplate.query(OperatingExpensesQueryUtil.GET_VESSEL_LIST, new Object[] { expensesBean.getFormCode(), expensesBean.getUserId() },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselList;
	}

	@Override
	public List<SelectivityBean> getVoyageList(OperatingExpensesBean expensesBean) {
		List<SelectivityBean> voyageList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
			voyageList = jdbcTemplate.query(OperatingExpensesQueryUtil.GET_VOYAGE_LIST_SIN_1, new Object[] { },
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
			else{
				voyageList = jdbcTemplate.query(OperatingExpensesQueryUtil.GET_VOYAGE_LIST, new Object[] { expensesBean.getFormCode(), expensesBean.getUserId() },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyageList;
	}	@Override
	public List<SelectivityBean> getThirdVoyageList() {
		List<SelectivityBean> voyageList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
			voyageList = jdbcTemplate.query(OperatingExpensesQueryUtil.GET_THIRD_VOYAGE_LIST_SIN, new Object[] {},
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
			else{
				voyageList = jdbcTemplate.query(OperatingExpensesQueryUtil.GET_THIRD_VOYAGE_LIST, new Object[] {},
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyageList;
	}

	@Override
	public List<SelectivityBean> getServiceList(OperatingExpensesBean expensesBean) {
		List<SelectivityBean> serviceList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){

			serviceList = jdbcTemplate.query(OperatingExpensesQueryUtil.GET_SERVICE_LIST_SIN_1, new Object[] {  },
					new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
			else{
				serviceList = jdbcTemplate.query(OperatingExpensesQueryUtil.GET_SERVICE_LIST, new Object[] { expensesBean.getFormCode(), expensesBean.getUserId() },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return serviceList;
	}

	@Override
	public List<SelectivityBean> getAccoundHeadList(OperatingExpensesBean expensesBean) {
		List<SelectivityBean> accountHeadList = new ArrayList<>();
		try {
			accountHeadList = jdbcTemplate.query(OperatingExpensesQueryUtil.SELECT_ACCOUNT_HEAD_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return accountHeadList;
	}

	@Override
	public synchronized List<OperatingExpensesBean> getMainReport(OperatingExpensesBean expensesBean) {
		List<OperatingExpensesBean> mainReport = new ArrayList<>();
		try {
			mainReport = jdbcTemplate
					.query(OperatingExpensesQueryUtil.GET_MAIN_REPORT(expensesBean), new BeanPropertyRowMapper<>(OperatingExpensesBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3435","","VIEW");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return mainReport;
	}
	
	
	@Override
	public synchronized List<OperatingExpensesBean> getMainReportPendingWpr(OperatingExpensesBean expensesBean) {
		List<OperatingExpensesBean> mainReport = new ArrayList<>();
		try {
			mainReport = jdbcTemplate
					.query(OperatingExpensesQueryUtil.GET_MAIN_REPORT_PENDING_WPR(expensesBean), new BeanPropertyRowMapper<>(OperatingExpensesBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mainReport;
	}
	
	@Override
	public synchronized List<OperatingExpensesBean> getMainReportNew(OperatingExpensesBean expensesBean,String allVoyageId) {
		List<OperatingExpensesBean> mainReport = new ArrayList<>();
		try {
			mainReport = jdbcTemplate
					.query(OperatingExpensesQueryUtil.GET_MAIN_REPORT_EXPORT(expensesBean,allVoyageId), new BeanPropertyRowMapper<>(OperatingExpensesBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return mainReport;
	}
	
	@Override
	public synchronized List<OperatingExpensesBean> getSubReport(OperatingExpensesBean expensesBean) {
		List<OperatingExpensesBean> subReport = new ArrayList<>();
		try {
			subReport = jdbcTemplate.query(OperatingExpensesQueryUtil.GET_SUB_REPORT(expensesBean), new BeanPropertyRowMapper<>(OperatingExpensesBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return subReport;
	}

	@Override
	public List<SelectivityBean> getCompanyList(OperatingExpensesBean expensesBean) {
		List<SelectivityBean> companyList = new ArrayList<>();
		try {
			companyList = jdbcTemplate.query(OperatingExpensesQueryUtil.GET_COMPANY_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return companyList;
	}

	@Override
	public List<SelectivityBean> getGroupHeadList() {
		// TODO Auto-generated method stub
		List<SelectivityBean> groupHeadList = new ArrayList<>();
		String sql = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			// if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){
			sql = OperatingExpensesQueryUtil.SELECT_GRP_LIST_FOR_DUBAI;
			// }else{
			// sql=OperatingExpensesQueryUtil.SELECT_GRP_LIST;
			// }
			groupHeadList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return groupHeadList;
	}

	

	 @Override
	public synchronized HashMap getNonVesselMonthlyPerFormance(OperatingExpensesBean expensesBean) {
		HashMap result=new HashMap();
		try {
			 HashMap<String,String> emptyvoyage =new  HashMap<>();
 			
			List<String> datelist =new ArrayList<>() ;
			if(expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()){
				String from[] =expensesBean.getFromDate().split("/");
				String to[] =expensesBean.getToDate().split("/");
				 if(Integer.parseInt(to[2])>Integer.parseInt(from[2])){
					 for(int i=Integer.parseInt(from[1]);i<=12;i++){
						 if(i<10){
							 datelist.add(from[2]+"-"+"0"+i); 
						 }else{
							 datelist.add(from[2]+"-"+i); 
						 }
						
					 }
					 if(Integer.parseInt(to[2])!=Integer.parseInt(from[2])+1){
 					 
						for(int y=Integer.parseInt(from[2])+1;y<Integer.parseInt(to[2]);y++){						
						 for(int i=1;i<=12;i++){
							 if(i<10){
								 datelist.add(y+"-"+"0"+i); 
							 }else{
								 datelist.add(y+"-"+i); 
							 }
							
						 }
							
						 
						 }
					 }
					 for(int i=1;i<=Integer.parseInt(to[1]);i++){
						 if(i<10){
							 datelist.add(to[2]+"-"+"0"+i); 
						 }else{
							 datelist.add(to[2]+"-"+i); 
						 }
						  
					 }
				 }else if(Integer.parseInt(to[2])==Integer.parseInt(from[2])){
					 for(int i=Integer.parseInt(from[1]);i<=Integer.parseInt(to[1]);i++){
						 if(i<10){
							 datelist.add(from[2]+"-"+"0"+i); 
						 }else{
							 datelist.add(from[2]+"-"+i); 
						 }
						 
					 }
					
				 }
			} 
			if(expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()){
			@SuppressWarnings("unchecked")
			  HashMap<String,String> data =(HashMap<String, String>) jdbcTemplate.query(OperatingExpensesQueryUtil.GET_MONTHLY_REPORT_NON(expensesBean), new ResultSetExtractor<Map>(){
			    @Override
			    public Map extractData(ResultSet rs) throws SQLException,DataAccessException {
			        HashMap<String,String> mapRet= new HashMap<>();
			        while(rs.next()){			        	
			            mapRet.put(rs.getString("monthyeardata") +"-"+rs.getString("accountNo") ,rs.getString("balance"));
			        }
			        return mapRet;
			    }
			});
			result.put("resultdata",data);
			}else{
				@SuppressWarnings("unchecked")
				  HashMap<String,String> data =(HashMap<String, String>) jdbcTemplate.query(OperatingExpensesQueryUtil.GET_MONTHLY_REPORT_NON(expensesBean), new ResultSetExtractor<Map>(){
				    @Override
				    public Map extractData(ResultSet rs) throws SQLException,DataAccessException {
				        HashMap<String,String> mapRet= new HashMap<>();
				        while(rs.next()){			        	
				            mapRet.put(rs.getString("accountNo") ,rs.getString("balance"));
				        }
				        return mapRet;
				    }
				});
				result.put("resultdata",data);
			}
			  
			List<Map<String, Object>> nonacctrows = jdbcTemplate.queryForList(OperatingExpensesQueryUtil.GET_SUBACCOUNTCODE(expensesBean,"NON-OPERATING INVOICE_EXP REPORT"));
 
			 result.put("emptyvoyage",emptyvoyage);
			  result.put("dateList",datelist);
			  result.put("nonvesaccountList",nonacctrows);
			  
		 
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@Override
	public synchronized HashMap getMonthlyPerFormance(OperatingExpensesBean expensesBean) {
		HashMap result = new HashMap();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(OperatingExpensesQueryUtil.GET_VOYAGES(expensesBean));
			@SuppressWarnings("unchecked")
			HashMap<String, HashMap<String, String>> data = (HashMap<String, HashMap<String, String>>) jdbcTemplate.query(
					OperatingExpensesQueryUtil.GET_MONTHLY_REPORT(expensesBean), new ResultSetExtractor<Map>() {
						@Override
						public Map<String, HashMap<String, String>> extractData(ResultSet rs) throws SQLException, DataAccessException {
							HashMap<String, HashMap<String, String>> list = new HashMap<>();
							HashMap<String, String> eachmap = new HashMap<>();
							HashMap<String, String> subaccmap = new HashMap<>();
							HashMap<String, String> totacct = new HashMap<>();
							HashMap<String, String> profitloss = new HashMap<>();
							HashMap<String, String> vesselExpenses = new HashMap<>();
							while (rs.next()) {
								eachmap.put(rs.getString("voyage") + "-" + rs.getString("accountNo"), rs.getString("balance"));
								subaccmap.put(rs.getString("voyage") + "-" + rs.getString("sg"),
										String.valueOf(checkDoubleData(subaccmap.get(rs.getString("voyage") + "-" + rs.getString("sg"))) + rs.getDouble("balance")));
								totacct.put(rs.getString("accountNo"), String.valueOf(checkDoubleData(totacct.get(rs.getString("accountNo"))) + rs.getDouble("balance")));
								if (CommonUtil.returnEmptyForNull(rs.getString("accountNo")).startsWith("4")) {
									profitloss.put(rs.getString("voyage") + "-profitloss",
											String.valueOf(checkDoubleData(profitloss.get(rs.getString("voyage") + "-profitloss")) + rs.getDouble("balance")));
								}
								vesselExpenses.put(rs.getString("voyage") + "-vesselExpenses",
										String.valueOf(checkDoubleData(vesselExpenses.get(rs.getString("voyage") + "-vesselExpenses")) + rs.getDouble("balance")));

							}
							list.put("voyagewiseacc", eachmap);
							list.put("voyagewisesubacc", subaccmap);
							list.put("accounttotal", totacct);
							list.put("voyagewiseprofitloss", profitloss);
							list.put("vesselExpenses", vesselExpenses);
							return list;
						}
					});

			List<Map<String, Object>> acctrows = jdbcTemplate.queryForList(OperatingExpensesQueryUtil.GET_SUBACCOUNTCODE(expensesBean,"VESSEL OPERATING REPORT"));
			if (expensesBean.getFromDate() != null && !expensesBean.getFromDate().isEmpty() && expensesBean.getToDate() != null && !expensesBean.getToDate().isEmpty()) {
				@SuppressWarnings("unchecked")
				HashMap<String, HashMap<String, String>> emptyvoyage = (HashMap<String, HashMap<String, String>>) jdbcTemplate.query(
						OperatingExpensesQueryUtil.GET_EMPTY_VOYAGE(expensesBean), new ResultSetExtractor<Map>() {
							@Override
							public Map<String, HashMap<String, String>> extractData(ResultSet rs) throws SQLException, DataAccessException {
								HashMap<String, HashMap<String, String>> list = new HashMap<>();
								HashMap<String, String> eachmap = new HashMap<>();
								HashMap<String, String> subaccmap = new HashMap<>();
								HashMap<String, String> totacct = new HashMap<>();
								HashMap<String, String> profitloss = new HashMap<>();
								HashMap<String, String> vesselExpenses = new HashMap<>();
								while (rs.next()) {
									eachmap.put(rs.getString("accountNo"), rs.getString("balance"));
									subaccmap.put(rs.getString("sg"),
											String.valueOf(checkDoubleData(subaccmap.get(rs.getString("sg"))) + rs.getDouble("balance")));
									totacct.put(rs.getString("accountNo"), String.valueOf(checkDoubleData(totacct.get(rs.getString("accountNo"))) + rs.getDouble("balance")));
									if (CommonUtil.returnEmptyForNull(rs.getString("accountNo")).startsWith("4")) {
										profitloss.put("empty-profitloss", String.valueOf(checkDoubleData(profitloss.get("empty-profitloss")) + rs.getDouble("balance")));
									}
									vesselExpenses.put("empty-vesselExpenses",
											String.valueOf(checkDoubleData(vesselExpenses.get("empty-vesselExpenses")) + rs.getDouble("balance")));

								}
								list.put("emptyacc", eachmap);
								list.put("emptysubacc", subaccmap);
								list.put("emptyaccounttotal", totacct);
								list.put("emptyprofitloss", profitloss);
								list.put("emptyvesselExpenses", vesselExpenses);
								return list;
							}
						});
				result.put("emptyvoyage", emptyvoyage);
			} else {
				result.put("emptyvoyage", new HashMap<String, Object>());
			}

			result.put("voyageList", rows);
			result.put("accountList", acctrows);
 			result.put("resultdata", data);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	public double checkDoubleData(String value) {
		double val = 0.0;
		try {
			val = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0.0 : Double.parseDouble(value);
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	@Override
	public List<VoyageBean> getVoyageList(String voyage) {
		List<VoyageBean> VoyageList = new ArrayList<>();
		String sql = "";
		try {
			sql = OperatingExpensesQueryUtil.GET_VOYAGE_LIST_LAST_FIVE;
			VoyageList = jdbcTemplate.query(sql, new BeanPropertyRowMapper<>(VoyageBean.class),voyage);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return VoyageList;
	}

	@Override
	public String getRVDays(String voyage) {
		String rvDays="0.0";
		try{
			rvDays = jdbcTemplate.queryForObject(
					"  SELECT  round(COALESCE(total_no_voy_days,0)::numeric,2)::text as total_no_voy_days   from view_statement_vsl_particulars where voyage_id= ?",new Object[] {voyage}, String.class);
			 if(rvDays.equalsIgnoreCase("0.00")){

			        double totalPortTime;
			        double totalSteamingTime;
			        double totVoyageTime;
			        double totPortHour = 0;
			        double totPortMin = 0;
			        double totSteamingHour = 0;
			        double totSteamingMin = 0;
			        List<ActualVoyageDtlBean> actualvoyagePortList = new ArrayList<>();
					List<ActualVoyageDtlBean> actualvoyageDtlList = new ArrayList<>();
					List<ActualVoyageDtlBean> resActualvoyageDtlList = new ArrayList<>();
					if (!voyage.isEmpty() && voyage != null) {
						actualvoyagePortList = jdbcTemplate.query(ActualVoyageQueryUtil.GET_VOYAGE_DTL_PORT, new Object[] { voyage }, new BeanPropertyRowMapper<>(
								ActualVoyageDtlBean.class));
						for (ActualVoyageDtlBean portBean : actualvoyagePortList) {
							Object[] params = new Object[] { voyage, portBean.getPortSequence().toString() };
							actualvoyageDtlList = jdbcTemplate.query(ActualVoyageQueryUtil.GET_VOYAGE_DTL_LIST, params, new BeanPropertyRowMapper<>(
									ActualVoyageDtlBean.class));
							for (ActualVoyageDtlBean voyageDtlBean : actualvoyageDtlList) {
								if (voyageDtlBean.getFromPort().equals(portBean.getFromPort())) {
									voyageDtlBean.setEtd(portBean.getEtd());
									voyageDtlBean.setDistance(portBean.getDistance());
									resActualvoyageDtlList.add(voyageDtlBean);
								}

							}
						}
					}
					
			        for (ActualVoyageDtlBean bean : resActualvoyageDtlList) {
			        	Integer portHour = bean.getPortStayHour();
			        	Integer portContHour = bean.getPortStayContHour();
			        	Integer portMin = bean.getPortStayMin();
			        	Integer steamingHour = bean.getSteamingHour();
			        	Integer steamingContHour = bean.getSteamingContHour();
			        	Integer steamingMin = bean.getSteamingMin();
			            if (portHour != null )
			                totPortHour +=  portHour ;
			            if (portContHour != null  )
			                totPortHour +=  portContHour ;
			            if (portMin != null  )
			                totPortMin +=  portMin ;
			            if (steamingHour != null  )
			                totSteamingHour +=  steamingHour ;
			            if (steamingContHour != null  )
			                totSteamingHour +=  steamingContHour ;
			            if (steamingMin != null  )
			                totSteamingMin +=  steamingMin ;
			        }
			        if (totPortMin > 60) {
			            totPortHour +=  totPortMin  / 60;
			            totPortMin =  totPortMin  % 60;
			        }
			        if (totSteamingMin > 60) {
			            totSteamingHour +=  totSteamingMin  / 60;
			            totSteamingMin =  totSteamingMin % 60;
			        }
			        double totVoyageDays = 0;
			        double totVoyageHours = 0;
			        double totVoyageMins = 0;
			        if (totPortHour > 0 || totSteamingHour > 0) {
			            totVoyageDays = (totPortHour +  totSteamingHour) / 24;
			            if (totVoyageMins > 60) {
			                totVoyageHours += totVoyageMins / 60;
			                totVoyageMins = totVoyageMins % 60;
			            }
			        }
			        rvDays =  totVoyageDays+"";
 			     
			 }
		}catch(Exception e){
			e.printStackTrace();
		}
		return rvDays;
	}

	@Override
	public List<WeeklyPerfomanceExcelBean> getCustomerAndTesus(String allVoyageId) {
		List<WeeklyPerfomanceExcelBean> customerandteus = new ArrayList<>();
		try {
			customerandteus = jdbcTemplate.query(OperatingExpensesQueryUtil.GET_CUSTOMER_TEUS_LIST(allVoyageId), new BeanPropertyRowMapper<>(WeeklyPerfomanceExcelBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return customerandteus;
	}

	@Override
	public List<WeeklyPerfomanceExcelBean> getTotalNoOfTesus(String allVoyageId) {
		List<WeeklyPerfomanceExcelBean> customerandteus = new ArrayList<>();
		try {
			customerandteus = jdbcTemplate.query(OperatingExpensesQueryUtil.GET_NO_OF_TEUS_LIST(allVoyageId), new BeanPropertyRowMapper<>(WeeklyPerfomanceExcelBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return customerandteus;
	}

	@Override
	public List<WeeklyPerfomanceExcelBean> getCustomer(String allVoyageId,String voyageId) {
		List<WeeklyPerfomanceExcelBean> customerandteus = new ArrayList<>();
		try {
			customerandteus = jdbcTemplate.query(OperatingExpensesQueryUtil.GET_CUSTOMER_LIST(allVoyageId,voyageId), new BeanPropertyRowMapper<>(WeeklyPerfomanceExcelBean.class),voyageId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return customerandteus;
	}
}
