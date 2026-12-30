package com.feedertech.operations.vesselreport.weeklyperformance;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceQueryUtil;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.controlscreen.jvreport.JvReportBean;
import com.feedertech.finance.controlscreen.jvreport.JvReportQueryUtil;
import com.feedertech.finance.reports.analytical.operatingExpenses.OperatingExpensesBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageDAO;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageHdrBean;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageQueryUtil;
import com.feedertech.reports.sailings.SailingsReportBean;
import com.feedertech.reports.sailings.SailingsReportQueryUtil;
import com.feedertech.salesmktg.transRevRpt.TransRevenueReportBean;

@Repository
public class WeeklyPerformanceDAOImpl implements WeeklyPerformanceDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(WeeklyPerformanceDAOImpl.class);
	int i = 0;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;
	
	@Autowired
	private ActualVoyageDAO actualVoyageDao;

	// @Autowired
	// JdbcTemplate jdbcTemplate;

	// @Override
	// public List<WeeklyPerformanceBean> getWeeklyPerformanceList() throws
	// CustomException {
	// // TODO Auto-generated method stub
	// try {
	// List<WeeklyPerformanceBean> lWeeklyPerformanceBean =
	// jdbcTemplate.query(WeeklyPerformanceQueryUtil.sGetWeeklyPerformanceValues,
	// new
	// BeanPropertyRowMapper<WeeklyPerformanceBean>(WeeklyPerformanceBean.class));
	// return lWeeklyPerformanceBean;
	// } catch (DataAccessException e) {
	// //LOGGER.error("Error in List", e);
	// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
	// }
	// }

	@Override
	public List<WeeklyPerformanceBean> getCompanyList() throws CustomException {
		List<WeeklyPerformanceBean> companyList = new ArrayList<>();
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			List<WeeklyPerformanceBean> companyList1 = new ArrayList<>();
			List<WeeklyPerformanceBean> companyList2 = new ArrayList<>();
			WeeklyPerformanceBean selObj = new WeeklyPerformanceBean();
			selObj.setId("C0000");
			selObj.setText("ALL");
			companyList1.add(selObj);
			companyList2 = jdbcTemplate.query(WeeklyPerformanceQueryUtil.getCompanys,new Object[] {userId },  new BeanPropertyRowMapper<>(
					WeeklyPerformanceBean.class));
			companyList.addAll(companyList1);
			companyList.addAll(companyList2);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return companyList;
	}
	
	@Override
	public List<SelectivityBean> getYearList() throws CustomException {
		List<SelectivityBean> yearList = new ArrayList<>();
		try {
		
			yearList = jdbcTemplate.query(WeeklyPerformanceQueryUtil.getYears, new BeanPropertyRowMapper<>(
					SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return yearList;
	}
	
	@Override
	public WeeklyPerformanceResultBean getStatus() throws CustomException {
		
		WeeklyPerformanceResultBean objWeeklyPerformanceResultBean = new WeeklyPerformanceResultBean();
		List<SelectivityBean> statusList = new ArrayList<>();
		
		SelectivityBean status = new SelectivityBean();
		SelectivityBean status1 = new SelectivityBean();
		SelectivityBean status2 = new SelectivityBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		
		Boolean approve=false;
		
		try {
		
			      approve = jdbcTemplate.queryForObject(DisbursementInvoiceQueryUtil.GET_APPROVE_RIGHTS,new Object[]
					 {userId,userId},Boolean.class);
			  
			      if(approve){
			    	  
			    	  status.setId("A");
			     	  status.setText("All");
			     	  
			     	 statusList.add(status);
			     	  
			     	status1.setId("P");
			     	status1.setText("Pending");
			     	  
			     	  
			     	 statusList.add(status1);
			     	  
			     	  
			     	status2.setId("D");
			     	status2.setText("Completed");
			     	  
			     	 statusList.add(status2);
			    	  
			    	  
			      }else{
			    	  
			    	  status.setId("D");
			     	  status.setText("Completed");
			     	  
			     	 statusList.add(status);
			    	  
			    	  
			      }
			      
			      objWeeklyPerformanceResultBean.setStatusList(statusList);
			      objWeeklyPerformanceResultBean.setApprove(approve);

			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return objWeeklyPerformanceResultBean;
	}

	@Override
	public WeeklyPerformanceBean getWeek(WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException {
		WeeklyPerformanceBean weeklyPerformanceBean = new WeeklyPerformanceBean();
		try {
			if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()
					&& weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
			/*	String startDate = "01-jan-" + weeklyPerformanceBeanObj.getYear();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(
						WeeklyPerformanceQueryUtil.getWeek,
						new Object[] { startDate, Integer.parseInt(weeklyPerformanceBeanObj.getWeek()), startDate,
								Integer.parseInt(weeklyPerformanceBeanObj.getWeek()) });*/
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(
						WeeklyPerformanceQueryUtil.getWeek,
						new Object[] { weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek() });
				for (Map row : rows) {
					weeklyPerformanceBean.setFromDate(row.get("W_START_DATE").toString());
					weeklyPerformanceBean.setToDate(row.get("W_END_DATE").toString());
					weeklyPerformanceBean.setWeek(weeklyPerformanceBeanObj.getWeek());
				}
			} else {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getWeekUsignDate, new Object[] {
						weeklyPerformanceBeanObj.getFromDate(),  weeklyPerformanceBeanObj.getToDate() });
				String weekNo="";
				for (Map row : rows) {
					weekNo+=" to "+row.get("WEEK_NO").toString();					
				}
				weeklyPerformanceBean.setFromDate(weeklyPerformanceBeanObj.getFromDate());
				weeklyPerformanceBean.setToDate(weeklyPerformanceBeanObj.getToDate());
				if(weekNo.trim().length()>0){
					weekNo=weekNo.substring(3, weekNo.trim().length()+1); 
				}
				weeklyPerformanceBean.setWeek(weekNo);
			}
			// weeklyPerformanceBean.setSelectedDate(selectedDate);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return weeklyPerformanceBean;
	}
	
	
	@Override
	public WeeklyPerformanceBean getPendingWeeklyPerformanceHdr(WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException {
		WeeklyPerformanceBean weeklyPerformanceBean = new WeeklyPerformanceBean();
		List<WeeklyPerformanceBean> slotList = new ArrayList<>();
		try {
			
			String voyage = weeklyPerformanceBeanObj.getVoyage();
			
			
			Estimates expectedDay = jdbcTemplate.queryForObject(EstimatesQueryUtil.SELECT_EXPECTED_DAYS, new BeanPropertyRowMapper<>(Estimates.class), voyage);
			
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			weeklyPerformanceBean.setSectorCode(expectedDay.getSectorCode());
			weeklyPerformanceBean.setSectorName(expectedDay.getSectorName());
			weeklyPerformanceBean.setActivity(expectedDay.getActivity());
			weeklyPerformanceBean.setVesselOperator(expectedDay.getVesselOperator()); 
			weeklyPerformanceBean.setVessel(expectedDay.getVesselCode());
			
			
		   Estimates expectedDay1 = jdbcTemplate.queryForObject(EstimatesQueryUtil.port_rotation, new BeanPropertyRowMapper<>(Estimates.class), voyage);
			
			weeklyPerformanceBean.setPortRotation(expectedDay1.getPortRotation());
			weeklyPerformanceBean.setProvisionAmt(expectedDay1.getProvisionAmt());
			
			
				slotList = jdbcTemplate.query(EstimatesQueryUtil.slot_tues, new BeanPropertyRowMapper<>(WeeklyPerformanceBean.class),voyage);
				
				
				weeklyPerformanceBean.setSlotTueslist(slotList);
		
			
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return weeklyPerformanceBean;
	}
	
	
	@Override
	public WeeklyPerformanceBean editPendingWeeklyPerformance(WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException {
		WeeklyPerformanceBean weeklyPerformanceBean = new WeeklyPerformanceBean();
		List<WeeklyPerformanceBean> slotList = new ArrayList<>();
		List<OperatingExpensesBean> revList = new ArrayList<>();
		List<OperatingExpensesBean> costList = new ArrayList<>();
		List<OperatingExpensesBean> revListJv = new ArrayList<>();
		List<OperatingExpensesBean> costListJv = new ArrayList<>();
		try {
			
			String pendingId = weeklyPerformanceBeanObj.getPendingId();
			
			
			weeklyPerformanceBean = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_PENDING_WPR_HDR, new BeanPropertyRowMapper<>(WeeklyPerformanceBean.class), pendingId);
			
			
				slotList = jdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_PENDING_WPR_SLOT, new BeanPropertyRowMapper<>(WeeklyPerformanceBean.class),pendingId);
				
				revList = jdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_PENDING_WPR_REV, new BeanPropertyRowMapper<>(OperatingExpensesBean.class),pendingId);
				
				costList = jdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_PENDING_WPR_COST, new BeanPropertyRowMapper<>(OperatingExpensesBean.class),pendingId);
				
				revListJv = jdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_PENDING_WPR_REV_JV, new BeanPropertyRowMapper<>(OperatingExpensesBean.class),pendingId);
				
				costListJv = jdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_PENDING_WPR_COST_JV, new BeanPropertyRowMapper<>(OperatingExpensesBean.class),pendingId);
				
				
				weeklyPerformanceBean.setSlotTueslist(slotList);
				weeklyPerformanceBean.setMainaccountRev(revList);
				weeklyPerformanceBean.setMainaccountCost(costList);
				
				weeklyPerformanceBean.setMainaccountRevJv(revListJv);
				weeklyPerformanceBean.setMainaccountCostJv(costListJv);
		
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return weeklyPerformanceBean;
	}
	
	
	
	@Override
	public WeeklyPerformanceBean savePendingWpr(WeeklyPerformanceBean weeklyPerformanceBeanObj) throws CustomException {
		WeeklyPerformanceBean weeklyPerformanceBean = new WeeklyPerformanceBean();
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		
		try {
			
			if(weeklyPerformanceBeanObj.getStatus().equalsIgnoreCase("approve")){
			
                  int hdrId = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.INSERT_PEDING_WPR_HDR, new Object[] { weeklyPerformanceBeanObj.getWeek(),
                		  weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getVoyageId(),weeklyPerformanceBeanObj.getVoyageId(),weeklyPerformanceBeanObj.getVesselOperator()
                		  ,weeklyPerformanceBeanObj.getSectorName() ,weeklyPerformanceBeanObj.getSectorCode()
                		  ,weeklyPerformanceBeanObj.getActivity() ,weeklyPerformanceBeanObj.getPortRotation()
                		  ,userId,userId,weeklyPerformanceBeanObj.getProvisionAmt(),userId}, Integer.class);


                   for (WeeklyPerformanceBean obj : weeklyPerformanceBeanObj.getSlotTueslist()) {

	                 int slot =jdbcTemplate.update(WeeklyPerformanceQueryUtil.INSERT_PEDING_WPR_SLOT,
						new Object[] {hdrId, obj.getSlot(),obj.getSlotTues()});

                    }
                   
                   for (OperatingExpensesBean obj : weeklyPerformanceBeanObj.getMainaccountRev()) {

  	                 int rev =jdbcTemplate.update(WeeklyPerformanceQueryUtil.INSERT_PEDING_WPR_REV_COST,
  						new Object[] { hdrId,obj.getAccountNo(),obj.getUsdDebit(),obj.getUsdCredit(),"REVENUE"

  			     	});

                      }
                   
                    
                   for (OperatingExpensesBean obj : weeklyPerformanceBeanObj.getMainaccountCost()) {

  	                    int cost =jdbcTemplate.update(WeeklyPerformanceQueryUtil.INSERT_PEDING_WPR_REV_COST,
  						new Object[] { hdrId,obj.getAccountNo(),obj.getUsdDebit(),obj.getUsdCredit(),"COST"

  			     	 });
                     }
  	                    
  	                    
  	                  
  	                   for (OperatingExpensesBean obj : weeklyPerformanceBeanObj.getMainaccountRevJv()) {

  	  	                 int rev =jdbcTemplate.update(WeeklyPerformanceQueryUtil.INSERT_PEDING_WPR_REV_COST,
  	  						new Object[] { hdrId,obj.getAccountNo(),obj.getUsdDebit(),obj.getUsdCredit(),"REVENUE_JV"

  	  			     	});

  	                      }
  	                   
  	                     for (OperatingExpensesBean obj : weeklyPerformanceBeanObj.getMainaccountCostJv()) {

  	  	                    int cost =jdbcTemplate.update(WeeklyPerformanceQueryUtil.INSERT_PEDING_WPR_REV_COST,
  	  						new Object[] { hdrId,obj.getAccountNo(),obj.getUsdDebit(),obj.getUsdCredit(),"COST_JV"

  	  			     	 });

                      }
  	                     
			}else{
				
				
				jdbcTemplate.update(WeeklyPerformanceQueryUtil.UPDATE_WEEK_YEAR, new Object[] {weeklyPerformanceBeanObj.getWeek(),
              		  weeklyPerformanceBeanObj.getYear(), weeklyPerformanceBeanObj.getPendingId() });

				
			}
                     
                     weeklyPerformanceBean.setSuccess(true);
		
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return weeklyPerformanceBean;
	}

	@Override
	public List<WprProvisionsBean> getProvisions(WeeklyPerformanceBean weeklyPerformanceBeanObj,String voyageStr) throws CustomException {
		List<WprProvisionsBean> wprProvisionsBeanList = new ArrayList<>();

		try {
			String companyCode = "",voyageCond="";
			if (weeklyPerformanceBeanObj.getCompanyCode() == null || weeklyPerformanceBeanObj.getCompanyCode().equalsIgnoreCase("C0000")) {
				companyCode = "%";
			} else {
				companyCode = weeklyPerformanceBeanObj.getCompanyCode();
			}
			System.out.println("companyCode::" + companyCode + "=" + weeklyPerformanceBeanObj.getCompanyCode());
			String whrCond = "",fromDt=null,toDate=null;
			/*if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()) {
				whrCond = whrCond + " and TO_NUMBER(week)=" + Integer.parseInt(weeklyPerformanceBeanObj.getWeek().trim()) + "";
				if (weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
					whrCond = whrCond + " and year='" + weeklyPerformanceBeanObj.getYear().trim() + "'";
				}
			} else {*/
				if (weeklyPerformanceBeanObj.getFromDate() != null && !weeklyPerformanceBeanObj.getFromDate().trim().isEmpty()) {
					whrCond = whrCond + " and SAILING_DT>=to_date('" + weeklyPerformanceBeanObj.getFromDate().trim() + "','dd/mm/yyyy')";
					fromDt=weeklyPerformanceBeanObj.getFromDate().trim();
				}
				if (weeklyPerformanceBeanObj.getToDate() != null && !weeklyPerformanceBeanObj.getToDate().trim().isEmpty()) {
					whrCond = whrCond + " and SAILING_DT<=to_date('" + weeklyPerformanceBeanObj.getToDate().trim() + "','dd/mm/yyyy')";
					toDate=weeklyPerformanceBeanObj.getToDate().trim();
				}
			//}
				
				if(voyageStr!=null && !voyageStr.trim().isEmpty()){
					voyageCond =  " and VOYAGE_ID in("+voyageStr+") ";
				}
				System.out.println("Provision list: "+whrCond);
				wprProvisionsBeanList = jdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_PROVISIONS_LIST+voyageCond+" order by VOYAGE_ID,pol,pod " , new Object[] {null,null,"%" },
					new BeanPropertyRowMapper<>(WprProvisionsBean.class));
				System.out.println("Provision list Size: "+wprProvisionsBeanList.size());
		} catch (DataAccessException e) {
			System.out.println(e);
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return wprProvisionsBeanList;
	}

	@Override
	public List<WprRevenueBean> getRevenue(WeeklyPerformanceBean weeklyPerformanceBeanObj,String voyageStr) throws CustomException {
		List<WprRevenueBean> wprRevenueBeanList = new ArrayList<>();

		try {
			String companyCode = "";
			if (weeklyPerformanceBeanObj.getCompanyCode() == null || weeklyPerformanceBeanObj.getCompanyCode().equalsIgnoreCase("C0000")) {
				companyCode = "%";
			} else {
				companyCode = weeklyPerformanceBeanObj.getCompanyCode();
			}
			System.out.println("companyCode::" + companyCode + "=" + weeklyPerformanceBeanObj.getCompanyCode());
			String whrCond = "",frmDate=null,toDate=null,voyageCond="";
			/*if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()) {
				whrCond = whrCond + " and TO_NUMBER(week)=" + Integer.parseInt(weeklyPerformanceBeanObj.getWeek().trim()) + "";
				if (weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
					whrCond = whrCond + " and year='" + weeklyPerformanceBeanObj.getYear().trim() + "'";
				}
			} else {*/
				if (weeklyPerformanceBeanObj.getFromDate() != null && !weeklyPerformanceBeanObj.getFromDate().trim().isEmpty()) {
					whrCond = whrCond + " and COMPLETION_DATE>=to_date('" + weeklyPerformanceBeanObj.getFromDate().trim() + "','dd/mm/yyyy')";
					frmDate=weeklyPerformanceBeanObj.getFromDate().trim();
				}
				if (weeklyPerformanceBeanObj.getToDate() != null && !weeklyPerformanceBeanObj.getToDate().trim().isEmpty()) {
					whrCond = whrCond + " and COMPLETION_DATE<=to_date('" + weeklyPerformanceBeanObj.getToDate().trim() + "','dd/mm/yyyy')";
					toDate=weeklyPerformanceBeanObj.getToDate().trim();
				}
			//}
				if(voyageStr!=null && !voyageStr.trim().isEmpty()){
					voyageCond =  " and VOYAGE_ID in("+voyageStr+") ";
				}
					
				System.out.println("Revenue list voyage id condition: "+voyageCond);//new Object[] {frmDate, toDate,companyCode.trim() 
				
			wprRevenueBeanList = jdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_REVENUE_LIST+voyageCond+" order by SECTOR_NAME " , new Object[] {null, null,"%"},
					new BeanPropertyRowMapper<>(WprRevenueBean.class));

		} catch (DataAccessException e) {
			System.out.println(e);
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return wprRevenueBeanList;
	}

	@Override
	public WprRevenueBean getRevenueSlot(WeeklyPerformanceBean weeklyPerformanceBeanObj,String voyageStr) throws CustomException {
		WprRevenueBean wprRevenueBean = new WprRevenueBean();

		try {
			String companyCode = "",voyageCond="";
			if (weeklyPerformanceBeanObj.getCompanyCode() == null || weeklyPerformanceBeanObj.getCompanyCode().equalsIgnoreCase("C0000")) {
				companyCode = "%";
			} else {
				companyCode = weeklyPerformanceBeanObj.getCompanyCode();
			}
			System.out.println("companyCode::" + companyCode + "=" + weeklyPerformanceBeanObj.getCompanyCode());
			String whrCond = "",fromDt=null,toDate=null;
		/*	if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()) {
				whrCond = whrCond + " and TO_NUMBER(week)=" + Integer.parseInt(weeklyPerformanceBeanObj.getWeek().trim()) + "";
				if (weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
					whrCond = whrCond + " and year='" + weeklyPerformanceBeanObj.getYear().trim() + "'";
				}
			} else {*/
				if (weeklyPerformanceBeanObj.getFromDate() != null && !weeklyPerformanceBeanObj.getFromDate().trim().isEmpty()) {
					whrCond = whrCond + " and COMPLETION_DATE>=to_date('" + weeklyPerformanceBeanObj.getFromDate().trim() + "','dd/mm/yyyy')";
					fromDt=weeklyPerformanceBeanObj.getFromDate().trim() ;
				}
				if (weeklyPerformanceBeanObj.getToDate() != null && !weeklyPerformanceBeanObj.getToDate().trim().isEmpty()) {
					whrCond = whrCond + " and COMPLETION_DATE<=to_date('" + weeklyPerformanceBeanObj.getToDate().trim() + "','dd/mm/yyyy')";
					toDate=weeklyPerformanceBeanObj.getToDate().trim();
				}
		//	}
				
				if(voyageStr!=null && !voyageStr.trim().isEmpty()){
					voyageCond =  " and VOYAGE_ID in("+voyageStr+") ";
				}
				System.out.println("Revenue slot: "+whrCond);//Object[] {fromDt,toDate, companyCode.trim() }
				
			wprRevenueBean = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_SLOT_LIST+voyageCond , new Object[] {null,null, "%" },
					new BeanPropertyRowMapper<>(WprRevenueBean.class));

		} catch (DataAccessException e) {
			System.out.println(e);
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return wprRevenueBean;
	}
	
	
	@Override
	public List<WprRevenueBean> getRevenueThirdParty(WeeklyPerformanceBean weeklyPerformanceBeanObj,String voyageStr) throws CustomException {
		List<WprRevenueBean> wprRevenueBeanList = new ArrayList<>();

		try {
			String companyCode = "";
			if (weeklyPerformanceBeanObj.getCompanyCode() == null || weeklyPerformanceBeanObj.getCompanyCode().equalsIgnoreCase("C0000")) {
				companyCode = "%";
			} else {
				companyCode = weeklyPerformanceBeanObj.getCompanyCode();
			}
			System.out.println("companyCode::" + companyCode + "=" + weeklyPerformanceBeanObj.getCompanyCode());
			String whrCond = "",frmDate=null,toDate=null,voyageCond="";
			/*if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()) {
				whrCond = whrCond + " and TO_NUMBER(week)=" + Integer.parseInt(weeklyPerformanceBeanObj.getWeek().trim()) + "";
				if (weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
					whrCond = whrCond + " and year='" + weeklyPerformanceBeanObj.getYear().trim() + "'";
				}
			} else {*/
				if (weeklyPerformanceBeanObj.getFromDate() != null && !weeklyPerformanceBeanObj.getFromDate().trim().isEmpty()) {
					whrCond = whrCond + " and COMPLETION_DATE>=to_date('" + weeklyPerformanceBeanObj.getFromDate().trim() + "','dd/mm/yyyy')";
					frmDate=weeklyPerformanceBeanObj.getFromDate().trim();
				}
				if (weeklyPerformanceBeanObj.getToDate() != null && !weeklyPerformanceBeanObj.getToDate().trim().isEmpty()) {
					whrCond = whrCond + " and COMPLETION_DATE<=to_date('" + weeklyPerformanceBeanObj.getToDate().trim() + "','dd/mm/yyyy')";
					toDate=weeklyPerformanceBeanObj.getToDate().trim();
				}
			//}
				if(voyageStr!=null && !voyageStr.trim().isEmpty()){
					voyageCond =  " and VOYAGE_ID in("+voyageStr+") ";
				}
					
				System.out.println("Revenue list voyage id condition: "+voyageCond);//new Object[] {frmDate, toDate,companyCode.trim() 
				
			wprRevenueBeanList = jdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_REVENUE_THIRD_PARTY_LIST+voyageCond+" order by SECTOR_NAME " , new Object[] {null, null,"%"},
					new BeanPropertyRowMapper<>(WprRevenueBean.class));

		} catch (DataAccessException e) {
			System.out.println(e);
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return wprRevenueBeanList;
	}
	
	@Override
	public WprRevenueBean getRevenueThirdPartySlot(WeeklyPerformanceBean weeklyPerformanceBeanObj,String voyageStr) throws CustomException {
		WprRevenueBean wprRevenueBean = new WprRevenueBean();

		try {
			String companyCode = "",voyageCond="";
			if (weeklyPerformanceBeanObj.getCompanyCode() == null || weeklyPerformanceBeanObj.getCompanyCode().equalsIgnoreCase("C0000")) {
				companyCode = "%";
			} else {
				companyCode = weeklyPerformanceBeanObj.getCompanyCode();
			}
			System.out.println("companyCode::" + companyCode + "=" + weeklyPerformanceBeanObj.getCompanyCode());
			String whrCond = "",fromDt=null,toDate=null;
		/*	if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()) {
				whrCond = whrCond + " and TO_NUMBER(week)=" + Integer.parseInt(weeklyPerformanceBeanObj.getWeek().trim()) + "";
				if (weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
					whrCond = whrCond + " and year='" + weeklyPerformanceBeanObj.getYear().trim() + "'";
				}
			} else {*/
				if (weeklyPerformanceBeanObj.getFromDate() != null && !weeklyPerformanceBeanObj.getFromDate().trim().isEmpty()) {
					whrCond = whrCond + " and COMPLETION_DATE>=to_date('" + weeklyPerformanceBeanObj.getFromDate().trim() + "','dd/mm/yyyy')";
					fromDt=weeklyPerformanceBeanObj.getFromDate().trim() ;
				}
				if (weeklyPerformanceBeanObj.getToDate() != null && !weeklyPerformanceBeanObj.getToDate().trim().isEmpty()) {
					whrCond = whrCond + " and COMPLETION_DATE<=to_date('" + weeklyPerformanceBeanObj.getToDate().trim() + "','dd/mm/yyyy')";
					toDate=weeklyPerformanceBeanObj.getToDate().trim();
				}
		//	}
				
				if(voyageStr!=null && !voyageStr.trim().isEmpty()){
					voyageCond =  " and VOYAGE_ID in("+voyageStr+") ";
				}
				System.out.println("Revenue slot: "+whrCond);//Object[] {fromDt,toDate, companyCode.trim() }
				
			wprRevenueBean = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_SLOT_THIRD_PARTY_LIST+voyageCond , new Object[] {null,null, "%" },
					new BeanPropertyRowMapper<>(WprRevenueBean.class));

		} catch (DataAccessException e) {
			System.out.println(e);
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return wprRevenueBean;
	}

	@Override
	public WeeklyPerformanceResultBean getWeeklyPerformanceList(WeeklyPerformanceBean weeklyPerformanceBeanObj,int exportType) throws CustomException {
		List<WeeklyPerformanceBean> objWeeklyPerformance1 = new ArrayList<>();
		List<WeeklyPerformanceBean> objWeeklyPerformanceTP = new ArrayList<>();
		WeeklyPerformanceResultBean wprResultBean=new WeeklyPerformanceResultBean();
		try {
//			Map  dirUti = getDirectionUtilization_leg_wise();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			System.out.println("company: " + weeklyPerformanceBeanObj.getCompanyCode());
			System.out.println("from date: " + weeklyPerformanceBeanObj.getFromDate());
			System.out.println("to date: " + weeklyPerformanceBeanObj.getToDate());
			System.out.println("week: " + weeklyPerformanceBeanObj.getWeek());
			System.out.println("year: " + weeklyPerformanceBeanObj.getYear());
			String whrCond = "";

			String companyCode = "";
			if (weeklyPerformanceBeanObj.getCompanyCode() == null || weeklyPerformanceBeanObj.getCompanyCode().equalsIgnoreCase("C0000")) {
				String Cmpny = jdbcTemplate.queryForObject(SailingsReportQueryUtil.GET_COMPANY_LIST_Filter, new Object[] { userId }, String.class);
				if(Cmpny.trim().equals("C0001")){
					companyCode =   " select distinct company_wise from voyage ";
				} else if(userDetails.getCompanyCode().equals("C0028")){
					companyCode = "'C0001','C0028'";
				} else{
					companyCode =   "'"+Cmpny.trim()+"'"  ;
				}
			//	companyCode = "%";
			} else {
				if(weeklyPerformanceBeanObj.getCompanyCode().trim().equals("C0001")){
					companyCode =   "'"+weeklyPerformanceBeanObj.getCompanyCode().trim()+"'"  ;
				} else if(userDetails.getCompanyCode().equals("C0028")){
					companyCode = "'C0001','C0028'";
				} else{
					companyCode =   "'"+weeklyPerformanceBeanObj.getCompanyCode().trim()+"'"  ;
				}
				//companyCode = weeklyPerformanceBeanObj.getCompanyCode();
			}
		/*	if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()) {
				whrCond = whrCond + " and TO_NUMBER(week)=" + Integer.parseInt(weeklyPerformanceBeanObj.getWeek().trim()) + "";
				if (weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
					whrCond = whrCond + " and year='" + weeklyPerformanceBeanObj.getYear().trim() + "'";
				}
			} else {*/
				if (weeklyPerformanceBeanObj.getFromDate() != null && !weeklyPerformanceBeanObj.getFromDate().trim().isEmpty()) {
					whrCond = whrCond + " and COMPLETION_DATE::date>=to_date('" + weeklyPerformanceBeanObj.getFromDate().trim() + "','dd/mm/yyyy')";
				}
				if (weeklyPerformanceBeanObj.getToDate() != null && !weeklyPerformanceBeanObj.getToDate().trim().isEmpty()) {
					whrCond = whrCond + " and COMPLETION_DATE::date<=to_date('" + weeklyPerformanceBeanObj.getToDate().trim() + "','dd/mm/yyyy')";
				}
			//}

				String query = "set datestyle to DMY" ;
				jdbcTemplate.execute(query);
				
			DecimalFormat df = new DecimalFormat("##.00");
			System.out.println("companyCode::" + companyCode + "=" + weeklyPerformanceBeanObj.getCompanyCode());
			
			 String sGetWeeklyPerformanceValues = "with wpr as ( select * from vw_wpr_performance_sailing_report_test(?,?) ) select * from (SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, "
			 		+ "wpr.sector_id, company_code, location, wpr.third_party, proforma, performed,(case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wpr.port_rotation "
			 		+ "else wpr.port_rotation end) as port_rotation,(case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wprt.teus else wpr.teus end) as teus, "
			 		+ "(CASE WHEN revenue = 'NaN' THEN '0' "
			 		+ "ELSE revenue END) as revenue,(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost, wpr.vessel_optr as vesselOptr,v.activity_code,case when wprt.third_party='S' "
			 		+ "then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr "
			 		+ "where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 "
			 		+ "then 'C' else 'I' end) else '' end completionFlag  FROM wpr  wpr join (select voyage_id,string_agg(pol::text, '- '::text ORDER BY port_sequence) as port_rotation ,"
			 		+ "sum(teus) as teus,vessel_optr,third_party from vw_wpr_performance_third_party    group by voyage_id,vessel_optr,third_party) wprt on "
			 		+ "wpr.voyage_no=wprt.voyage_id inner join voyage v on v.voyage_id=voyage_no where COMPANY_CODE in ("+companyCode+")  and wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC'  "
			 		+ " and wpr.sector_id not in('GALEX') "
			 		+ " union   " 
			+" select * from (SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party, proforma, performed,  port_rotation, "
			+ "teus,  (CASE WHEN revenue = 'NaN' THEN '0' ELSE revenue END) as revenue,"
			+ "(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost, wpr.vessel_optr as vesselOptr,v.activity_code,case when wpr.third_party='S' then "
			+ "(select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr "
			+ "where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end "
			+ " as completionFlag  FROM wpr   inner join voyage v on v.voyage_id=voyage_no where ( wpr.third_party='S'  or wpr.vessel_optr in ('YML','EMC')) and "
			+ "COMPANY_CODE in ("+companyCode+") and wpr.sector_id not in('IG1','CIX' ) and COMPLETION_DATE::date between  to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy') )intt "
					+ " where (completionFlag='C' or  vesseloptr in ('YML','EMC') ) ) aa "
					+ " where ((sector_id,vesseloptr)not in(select'UAE-UMQ'::text,'TEHEMA'::text) ) and "
					+ "(sector_id in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX','CSC','SGS','IG-1','JBS','MJI','MPG','IMX','ASX','IMS','KWF','STS','FAS','KJK','COSMOS','JRS','JMX','RSF','FAD','FAM','CKX','SMX','FMS','EBS','TES') or third_party='S' or(third_party='T' and activity_code='A0002') or (sector_id='WIS' and (activity_code='A0004' or activity_code='A0014')) or (sector_id='KCS' and activity_code='A0004' ) ) "
					+ " and (sector_id not in('IWCS') ) and ( (activity_code!='A0003' or sector_id in( 'CIX') ) or ( activity_code!='A0003' and sector_id in('GALEX')) )  ";
			
			 if(userDetails.getCompanyCode().equals("C0028")){
				 if (userDetails.getUserId().equalsIgnoreCase("E730") ) {
					 sGetWeeklyPerformanceValues = sGetWeeklyPerformanceValues+" and ( (voyage_no in(select voyage_id  From voyage where  mktg_flag like '%SIN%') ) or (sector_id in( 'CIX','GALEX','CSC','SGS')) ) and (voyage_no not ILIKE '%NWIN%')  ";
				 } else {
					 sGetWeeklyPerformanceValues = sGetWeeklyPerformanceValues+" and ( (voyage_no in(select voyage_id  From voyage where  mktg_flag like '%SIN%') ) or (sector_id in( 'CIX','GALEX','CSC')) ) and (voyage_no not ILIKE '%NWIN%')  ";					 
				 }
			 }
			 System.out.println("weekly Query: " + sGetWeeklyPerformanceValues );

				String sGetWeeklyPerformanceValuesThirdParty = "";
				if(weeklyPerformanceBeanObj.getTpFlag()!=null && weeklyPerformanceBeanObj.getTpFlag().equals("P")){
				sGetWeeklyPerformanceValuesThirdParty = "with wpr as ( select * from vw_wpr_performance_sailing_report_test_pol_wise ) select * from (SELECT distinct voyage_no, sailing_dt::date as completion_date, year, week, vessel_name, "
				 		+ "wpr.sector_id, company_code, location, wpr.third_party, proforma, performed,(case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wprt.port_rotation "
				 		+ "else wpr.port_rotation end) as port_rotation,(case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wprt.teus else wpr.teus end) as teus, (CASE WHEN revenue = 'NaN' THEN '0' "
				 		+ "ELSE revenue END) as revenue,(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost, wpr.vessel_optr as vesselOptr,v.activity_code,case when wprt.third_party='S' then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end completionFlag,wpr.port_sequence  FROM wpr  wpr "
				 		+ " join (select voyage_id,pol::text as port_rotation,  port_sequence  ,sum(teus) as teus,vessel_optr,third_party, sailing_dt from vw_wpr_performance_third_party   group by voyage_id,pol,port_sequence,vessel_optr,third_party,sailing_dt  order by voyage_id) wprt on "
				 		+ "wpr.voyage_no=wprt.voyage_id and wprt.port_rotation=wpr.port_rotation and wprt.port_sequence=wpr.port_sequence inner join voyage v on v.voyage_id=voyage_no  where COMPANY_CODE in ("+companyCode+")  and wprt.third_party='T'   "
				 		+ "	and sailing_dt::date between to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy')  and wpr.sector_id not in('CIX','IG1','GALEX')"
				 		+ " union   " 
				+" SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party, proforma, performed,  port_rotation, teus,  (CASE WHEN revenue = 'NaN' THEN '0' ELSE revenue END) as revenue,"
				+ "(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost, wpr.vessel_optr as vesselOptr,v.activity_code,case when wpr.third_party='S' then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end  as completionFlag,wpr.port_sequence  FROM wpr   inner join voyage v on v.voyage_id=voyage_no where ( wpr.third_party='S'  and wpr.vessel_optr not in ('YML','EMC')) and "
				+ "COMPANY_CODE in ("+companyCode+") and wpr.sector_id not in('IG1','CIX','GALEX') and COMPLETION_DATE::date between  to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy')   ) aa "
						+ " where ((third_party='T' and activity_code!='A0002') or (activity_code='A0003' and third_party='S') ) and (sector_id not in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX','SGS','IG-1','JBS','MJI','MPG','IMX','ASX','IMS','KWF','STS','FAS','KJK','COSMOS','JRS','JMX','RSF','FAD','FAM','CKX','SMX','FMS','EBS','TES') or "
						+ " ((sector_id,vesseloptr) in(select'UAE-UMQ'::text,'TEHEMA'::text)) or((sector_id,vesseloptr) in(select'UAE-UMQ'::text,'EMC'::text)) or((sector_id,vesseloptr) in(select'UAE-UMQ'::text,'YML'::text)) or activity_code='A0003' ) and  (sector_id not in('IWCS','CSC')) and ((sector_id,activity_code) not in (select 'WIS'::text,'A0004'::text union select 'WIS'::text,'A0014'::text union select 'KCS'::text,'A0004'::text ) ) ";
					System.out.println("POL wise weekly Query: " + sGetWeeklyPerformanceValuesThirdParty );
				} else if(weeklyPerformanceBeanObj.getTpFlag()!=null && weeklyPerformanceBeanObj.getTpFlag().equals("N")){
					sGetWeeklyPerformanceValuesThirdParty = " with wpr as (  select * from vw_wpr_performance_voy_pol( (select to_char((now()-interval '100 days'),'dd/mm/yyyy')),(select to_char((now()+interval '100 days'),'dd/mm/yyyy')) ) ),  "
							+" temp1 as (select * from wpr where  completion_date::date between to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy')  ),  "
							+" temp2 as (select * from wpr),   "
							+" result as (  select voyage_no,vessel_optr,completion_date::date,year,week,vessel_name,sector_id,company_code,location,third_party, "
							+" coalesce(nullif(( (select sum(coalesce(nullif(proforma,null),0.0)) from temp2 where voyage_no=temp1.voyage_no)),null),0.0)  as proforma, "
							+" coalesce(nullif(performed,null),0) as performed,(select string_agg(port_rotation,'-'  order by port_sequence) from temp2 where voyage_no=temp1.voyage_no ) as port_rotation, "
							+" ( coalesce(nullif((select sum(teus) from temp2 where voyage_no=temp1.voyage_no ),null),0)) as teus, "
							+" coalesce(nullif( coalesce(nullif((select sum(revenue) from temp2 where voyage_no=temp1.voyage_no ),null),0,null),0),0) as revenue,   "
							+" coalesce(nullif(   coalesce(nullif((select sum(cost) from temp2 where voyage_no=temp1.voyage_no ),null),0),null),0) as cost,port_sequence from temp1   ) "
							+ " SELECT * FROM   ( "
							+ " SELECT result.*,   ROW_NUMBER() OVER ( PARTITION BY (voyage_no) ORDER BY voyage_no desc,port_rotation DESC) rn,activity_code   FROM result inner join voyage v on v.voyage_id=voyage_no " 
							+ " ) tmp  where  completion_date::date between to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy') and ((third_party='T' and activity_code!='A0002') or (activity_code='A0003' and "
							+ "third_party='S') )  and COMPANY_CODE in ("+companyCode+") and sector_id not in( 'CIX')  and case when sector_id in('GALEX','IG1') then activity_code='A0003' else 1= 1 end  "
									+ "and rn = 1 and ((third_party='T' and activity_code!='A0002') or (activity_code='A0003' and third_party='S') ) and "
									+ "(sector_id not in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX','SGS','IG-1','JBS','MJI','MPG','IMX','ASX','IMS','KWF','STS','FAS','KJK','COSMOS','JRS','JMX','RSF','FAD','FAM','CKX','SMX','FMS','EBS','TES') or   ((sector_id,vessel_optr) in(select'UAE-UMQ'::text,'TEHEMA'::text)) or"
									+ "((sector_id,vessel_optr) in(select'UAE-UMQ'::text,'EMC'::text)) or((sector_id,vessel_optr) in(select'UAE-UMQ'::text,'YML'::text)) or activity_code='A0003' ) and "
									+ " (sector_id not in('IWCS','CSC')) and ((sector_id,activity_code) not in (select 'WIS'::text,'A0004'::text union select 'WIS'::text,'A0014'::text union select 'KCS'::text,'A0004'::text) ) and ( (voyage_no in (select distinct voyage  From bill_of_lading_hdr)) or (revenue>0) or (cost>0))";
					System.out.println("Voyage POL wise weekly Query: " + sGetWeeklyPerformanceValuesThirdParty );
				} else{
					sGetWeeklyPerformanceValuesThirdParty = "with wpr as ( select * from vw_wpr_performance_sailing_report_test(?,?) ) "
							+ " select * from (SELECT distinct voyage_no, completion_date::date as completion_date, year, week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party, proforma, "
							+ "performed,(case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wpr.port_rotation else wpr.port_rotation end) as port_rotation,"
							+ "(case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wpr.teus else wpr.teus end) as teus, "
							+ "(CASE WHEN revenue = 'NaN' THEN '0' ELSE revenue END) as revenue,(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost,"
							+ " wpr.vessel_optr as vesselOptr,v.activity_code,case when wprt.third_party='S' then (select case when (select count(*) from actual_voyage_time avt "
							+ "where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE "
							+ "where voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end completionFlag  FROM wpr  wpr "
							+ "join (select voyage_id,string_agg(pol::text, '- '::text ORDER BY port_sequence) as port_rotation ,sum(teus) as teus,vessel_optr,third_party,max(sailing_dt) sailing_dt "
							+ "from vw_wpr_performance_third_party  "
							+ " group by voyage_id,vessel_optr,third_party) wprt on wpr.voyage_no=wprt.voyage_id inner join voyage v on v.voyage_id=voyage_no where COMPANY_CODE in ("+companyCode.trim()+") "
									+ " and wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC'  	 "
									+ " and wpr.sector_id not in('CIX','IG1','GALEX') "
							+ " union SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party, proforma, performed,  port_rotation, teus, "
							+ " (CASE WHEN revenue = 'NaN' THEN '0' ELSE revenue END) as revenue,(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost, wpr.vessel_optr as vesselOptr,v.activity_code,"
							+ "case when wpr.third_party='S' then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when "
							+ " (select count(*) from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and "
							+ "next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end  as completionFlag "
							+ " FROM wpr   inner join voyage v on v.voyage_id=voyage_no where ( wpr.third_party='S'  or wpr.vessel_optr in ('YML','EMC')) and COMPANY_CODE in ("+companyCode.trim()+")  and"
									+ " COMPLETION_DATE::date between  to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy') ) aa " 
							+ " where ((third_party='T' and activity_code!='A0002') or (activity_code='A0003' and third_party='S') ) and "
							+ "(sector_id not in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX','SGS','IG-1','JBS','MJI','MPG','IMX','ASX','IMS','KWF','STS','FAS','KJK','COSMOS','JRS','JMX','RSF','FAD','FAM','CKX','SMX','FMS','EBS','TES') or  ((sector_id,vesseloptr) in(select'UAE-UMQ'::text,'TEHEMA'::text)) or((sector_id,vesseloptr) "
							+ "in(select'UAE-UMQ'::text,'EMC'::text)) or((sector_id,vesseloptr) in(select'UAE-UMQ'::text,'YML'::text)) or activity_code='A0003' ) and "
							+ " (sector_id not in('IWCS','CIX','IG1','GALEX','CSC')) and ((sector_id,activity_code) not in (select 'WIS'::text,'A0004'::text union select 'WIS'::text,'A0014'::text union select 'KCS'::text,'A0004'::text ) ) ";
 
						System.out.println("Voyage wise weekly Query: " + sGetWeeklyPerformanceValuesThirdParty );
				}
				 if(userDetails.getCompanyCode().equals("C0028")){
					 if (userDetails.getUserId().equalsIgnoreCase("E730") ) {
						 sGetWeeklyPerformanceValuesThirdParty = sGetWeeklyPerformanceValuesThirdParty+" and ( (voyage_no in(select voyage_id  From voyage where  mktg_flag like '%SIN%') ) or (sector_id in( 'CIX','GALEX','CSC','SGS')) ) and (voyage_no not ILIKE '%NWIN%') "; 
						 System.out.println("3rdParty WPR Query non dubai user: " + sGetWeeklyPerformanceValuesThirdParty );
					 } else {
						 sGetWeeklyPerformanceValuesThirdParty = sGetWeeklyPerformanceValuesThirdParty+" and ( (voyage_no in(select voyage_id  From voyage where  mktg_flag like '%SIN%') ) or (sector_id in( 'CIX','GALEX','CSC' )) ) and (voyage_no not ILIKE '%NWIN%') "; 
						 System.out.println("3rdParty WPR Query non dubai user: " + sGetWeeklyPerformanceValuesThirdParty );
					 }
				 }
					List<Map<String, Object>> rows = new ArrayList<>();
					List<Map<String, Object>> rowsTP = new ArrayList<>();
				
					if(weeklyPerformanceBeanObj.getType()==null || weeklyPerformanceBeanObj.getType().equals("A") || weeklyPerformanceBeanObj.getType().equals("S")){
						if(exportType==0) {
							rows = jdbcTemplate.queryForList(sGetWeeklyPerformanceValues 
									+ " order by COMPANY_CODE,THIRD_PARTY,sector_id", new Object[] {weeklyPerformanceBeanObj.getFromDate().trim(),weeklyPerformanceBeanObj.getToDate().trim(),  
									  weeklyPerformanceBeanObj.getFromDate().trim(),weeklyPerformanceBeanObj.getToDate().trim()});
						}else {
							rows = jdbcTemplate.queryForList(sGetWeeklyPerformanceValues 
									+ " order by sector_id,voyage_no", new Object[] {weeklyPerformanceBeanObj.getFromDate().trim(),weeklyPerformanceBeanObj.getToDate().trim(),  
									  weeklyPerformanceBeanObj.getFromDate().trim(),weeklyPerformanceBeanObj.getToDate().trim()});	
						}
						
						System.out.println(rows);
					}
			
					if(weeklyPerformanceBeanObj.getType()==null || weeklyPerformanceBeanObj.getType().equals("A") || weeklyPerformanceBeanObj.getType().equals("T")){
						if(exportType==0) {
							rowsTP = jdbcTemplate.queryForList(sGetWeeklyPerformanceValuesThirdParty 
									+ " order by COMPANY_CODE,THIRD_PARTY,sector_id", new Object[] {weeklyPerformanceBeanObj.getFromDate().trim(),weeklyPerformanceBeanObj.getToDate().trim(),  
									  weeklyPerformanceBeanObj.getFromDate().trim(),weeklyPerformanceBeanObj.getToDate().trim()});	
						}else {
							rowsTP = jdbcTemplate.queryForList(sGetWeeklyPerformanceValuesThirdParty 
									+ " order by sector_id,voyage_no", new Object[] {weeklyPerformanceBeanObj.getFromDate().trim(),weeklyPerformanceBeanObj.getToDate().trim(),  
									  weeklyPerformanceBeanObj.getFromDate().trim(),weeklyPerformanceBeanObj.getToDate().trim()});
						}
						
						System.out.println(rowsTP);
					}
			
			int i = 1;
			String voyageStr = "";
			for (Map row : rows) {
				WeeklyPerformanceBean objWeeklyPerformance = new WeeklyPerformanceBean();
				objWeeklyPerformance.setSECTOR_ID((String) row.get("SECTOR_ID"));
				objWeeklyPerformance.setVOYAGE_ID((String) row.get("VOYAGE_NO"));
				voyageStr+="'" + objWeeklyPerformance.getVOYAGE_ID()+"',";
				objWeeklyPerformance.setVesselName((String) row.get("VESSEL_NAME"));
				objWeeklyPerformance.setPORT_ROTATION((String) row.get("PORT_ROTATION"));				
				objWeeklyPerformance.setVesselOptr((String) row.get("vesselOptr"));
				objWeeklyPerformance.setCompletionFlag((String) row.get("completionFlag"));
				objWeeklyPerformance.setCOMPLETION_DATE( row.get("completion_date")+"");
//				objWeeklyPerformance.setUtilization((String) dirUti.get(objWeeklyPerformance.getVOYAGE_ID()) );
			/*	if (row.get("PROFORMA") != null && !row.get("PROFORMA").toString().trim().isEmpty()) {
					objWeeklyPerformance.setPROFORMA(df.format(row.get("PROFORMA")));
				} else {
					objWeeklyPerformance.setPROFORMA("0.00");
				}*/
				
				String min1=row.get("PROFORMA").toString().trim();
				String tHrs = min1.substring(0, min1.indexOf("."));
				String tMin = min1.substring((min1.indexOf(".")) + 1);
				int day = 0;
				int hr = 0;
				day = Integer.parseInt(tHrs) / 24;
				hr = Integer.parseInt(tHrs) % 24;
				if (Integer.parseInt(tMin) > 60) {
					int temp = Integer.parseInt(tMin) - 60;
					hr = hr + 1;
					tMin = Integer.toString(temp);
				}
				

				DecimalFormat d = new DecimalFormat("#.00");
				Double totalproformaVoyDays = Double.parseDouble(d.format(day + (hr * 0.0416667) + (Double.parseDouble(tMin) * 0.000694444)));
//				System.out.println(Math.round(totalproformaVoyDays) + " = "+totalproformaVoyDays+"    totalproformaVoyDays");
				objWeeklyPerformance.setPROFORMA((totalproformaVoyDays)+"");
				if (row.get("PERFORMED") != null && !row.get("PERFORMED").toString().trim().isEmpty()) {
					objWeeklyPerformance.setPERFORMED(df.format(row.get("PERFORMED")));
				} else {
					objWeeklyPerformance.setPERFORMED("0.00");
				}
				if (row.get("TEUS") != null && !row.get("TEUS").toString().trim().isEmpty()) {
					objWeeklyPerformance.setTEUS(row.get("TEUS").toString());
				} else {
					objWeeklyPerformance.setTEUS("0");
				}
				String revenue = "0", cost = "0";
				if (row.get("Revenue") != null && !row.get("Revenue").toString().trim().isEmpty() && !row.get("Revenue").toString().trim().equalsIgnoreCase("NaN")) {
					revenue = row.get("Revenue").toString();
					objWeeklyPerformance.setRevenue(roundOff(revenue));
				} else {
					objWeeklyPerformance.setRevenue("0");
				}
				if (row.get("cost") != null && !row.get("cost").toString().trim().isEmpty()) {
					cost = row.get("cost").toString();
					objWeeklyPerformance.setCost(roundOff(cost));
				} else {
					objWeeklyPerformance.setCost("0");
				}
				objWeeklyPerformance.setCompanyCode(row.get("COMPANY_CODE").toString());
				objWeeklyPerformance.setTHIRD_PARTY(row.get("THIRD_PARTY").toString());
				objWeeklyPerformance.setCompanyName("Marsa Ocean - " + row.get("LOCATION").toString());
				double profitLoss = Double.parseDouble(revenue) - Double.parseDouble(cost);
				objWeeklyPerformance.setProfitLoss(roundOff(String.valueOf(profitLoss)));
//				Double provisionalCost=0.0;
//				try{
//					provisionalCost = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_PROVISIONAL_COST,new Object[]{(String) row.get("VOYAGE_NO"), (String) row.get("VOYAGE_NO")}, Double.class);
//				}catch(Exception e){
//
//				}
//				objWeeklyPerformance.setProvisionalCost(provisionalCost);
				objWeeklyPerformance.setCost(Double.parseDouble(objWeeklyPerformance.getCost())+"");
				
				objWeeklyPerformance.setTotalCost(Double.parseDouble(objWeeklyPerformance.getCost()));//+provisionalCost
				objWeeklyPerformance1.add(objWeeklyPerformance);
				i++;
			}
			
			for (Map row : rowsTP) {
				WeeklyPerformanceBean objWeeklyPerformance = new WeeklyPerformanceBean();
				objWeeklyPerformance.setSECTOR_ID((String) row.get("SECTOR_ID"));
				objWeeklyPerformance.setVOYAGE_ID((String) row.get("VOYAGE_NO"));
				voyageStr+="'" + objWeeklyPerformance.getVOYAGE_ID()+"',";
				objWeeklyPerformance.setVesselName((String) row.get("VESSEL_NAME"));
				objWeeklyPerformance.setPORT_ROTATION((String) row.get("PORT_ROTATION"));
				objWeeklyPerformance.setPortSequence((String) row.get("PORT_sequence"));
				objWeeklyPerformance.setVesselOptr((String) row.get("vesselOptr"));
				objWeeklyPerformance.setCompletionFlag((String) row.get("completionFlag"));
				objWeeklyPerformance.setCOMPLETION_DATE( row.get("completion_date")+"");
//				objWeeklyPerformance.setUtilization((String) dirUti.get(objWeeklyPerformance.getVOYAGE_ID()) );
			/*	if (row.get("PROFORMA") != null && !row.get("PROFORMA").toString().trim().isEmpty()) {
					objWeeklyPerformance.setPROFORMA(df.format(row.get("PROFORMA")));
				} else {
					objWeeklyPerformance.setPROFORMA("0.00");
				}*/
				
				String min1=row.get("PROFORMA").toString().trim();
				String tHrs = min1.substring(0, min1.indexOf("."));
				String tMin = min1.substring((min1.indexOf(".")) + 1);
				int day = 0;
				int hr = 0;
				day = Integer.parseInt(tHrs) / 24;
				hr = Integer.parseInt(tHrs) % 24;
				if (Integer.parseInt(tMin) > 60) {
					int temp = Integer.parseInt(tMin) - 60;
					hr = hr + 1;
					tMin = Integer.toString(temp);
				}
				

				DecimalFormat d = new DecimalFormat("#.00");
				Double totalproformaVoyDays = Double.parseDouble(d.format(day + (hr * 0.0416667) + (Double.parseDouble(tMin) * 0.000694444)));
//				System.out.println(Math.round(totalproformaVoyDays) + " = "+totalproformaVoyDays+"    totalproformaVoyDays");
				objWeeklyPerformance.setPROFORMA((totalproformaVoyDays)+"");
				if (row.get("PERFORMED") != null && !row.get("PERFORMED").toString().trim().isEmpty()) {
					objWeeklyPerformance.setPERFORMED(df.format(row.get("PERFORMED")));
				} else {
					objWeeklyPerformance.setPERFORMED("0.00");
				}
				if (row.get("TEUS") != null && !row.get("TEUS").toString().trim().isEmpty()) {
					objWeeklyPerformance.setTEUS(row.get("TEUS").toString());
				} else {
					objWeeklyPerformance.setTEUS("0");
				}
				String revenue = "0", cost = "0";
				if (row.get("Revenue") != null && !row.get("Revenue").toString().trim().isEmpty() && !row.get("Revenue").toString().trim().equalsIgnoreCase("NaN")) {
					revenue = row.get("Revenue").toString();
					objWeeklyPerformance.setRevenue(roundOff(revenue));
				} else {
					objWeeklyPerformance.setRevenue("0");
				}
				if (row.get("cost") != null && !row.get("cost").toString().trim().isEmpty()) {
					cost = row.get("cost").toString();
					objWeeklyPerformance.setCost(roundOff(cost));
				} else {
					objWeeklyPerformance.setCost("0");
				}
				objWeeklyPerformance.setCompanyCode(row.get("COMPANY_CODE").toString());
				objWeeklyPerformance.setTHIRD_PARTY(row.get("THIRD_PARTY").toString());
				objWeeklyPerformance.setCompanyName("Marsa Ocean - " + row.get("LOCATION").toString());
				double profitLoss = Double.parseDouble(revenue) - Double.parseDouble(cost);
				objWeeklyPerformance.setProfitLoss(roundOff(String.valueOf(profitLoss)));
//				Double provisionalCost=0.0;
//				try{
//					provisionalCost = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_PROVISIONAL_COST,new Object[]{(String) row.get("VOYAGE_NO"),(String) row.get("VOYAGE_NO")}, Double.class);
//				}catch(Exception e){
//					
//				}
//				objWeeklyPerformance.setProvisionalCost(provisionalCost);
				objWeeklyPerformance.setCost((Double.parseDouble(objWeeklyPerformance.getCost()))+"");
				objWeeklyPerformance.setTotalCost(Double.parseDouble(objWeeklyPerformance.getCost()));//+provisionalCost

				objWeeklyPerformanceTP.add(objWeeklyPerformance);
				i++;
			}
			String voageStr1="";
			if(voyageStr.length()>1){
				voageStr1=voyageStr.substring(0,voyageStr.length()-1);
			}
			System.out.println("Voyage String : "+voageStr1);
			
			if (weeklyPerformanceBeanObj.getTpFlag().equals("P")) {
				for (WeeklyPerformanceBean obj : objWeeklyPerformanceTP) {
					List<Map<String, Object>> details = jdbcTemplate.queryForList(
							WeeklyPerformanceQueryUtil.get_cost_for_nil_port_loading,
							new Object[] { obj.getVOYAGE_ID(), obj.getVOYAGE_ID(), obj.getPortSequence(), obj.getVOYAGE_ID(), obj.getPortSequence(), obj.getVOYAGE_ID(),
									obj.getPortSequence() });
					for (Map det : details) {
						String min1 = det.get("proforma").toString().trim();
						String tHrs = min1.substring(0, min1.indexOf("."));
						String tMin = min1.substring((min1.indexOf(".")) + 1);
						int day = 0;
						int hr = 0;
						day = Integer.parseInt(tHrs) / 24;
						hr = Integer.parseInt(tHrs) % 24;
						if (Integer.parseInt(tMin) > 60) {
							int temp = Integer.parseInt(tMin) - 60;
							hr = hr + 1;
							tMin = Integer.toString(temp);
						}

						DecimalFormat d = new DecimalFormat("#.00");
						Double totalproformaVoyDays = Double.parseDouble(d.format(day + (hr * 0.0416667) + (Double.parseDouble(tMin) * 0.000694444)));
//						System.out.println(Math.round(totalproformaVoyDays) + " = " + totalproformaVoyDays + "    totalproformaVoyDays");
						obj.setPROFORMA((totalproformaVoyDays + Double.parseDouble(obj.getPROFORMA())) + "");
						if (det.get("performed") != null && !det.get("performed").toString().trim().isEmpty()) {
							obj.setPERFORMED(df.format(Double.parseDouble(det.get("performed").toString()) + Double.parseDouble(obj.getPERFORMED())));
						} else {
						}
						obj.setCost((Double.parseDouble(obj.getCost()) + Double.parseDouble(det.get("cost").toString())) + "");
						obj.setTotalCost((Double.parseDouble(obj.getCost())));
						obj.setProfitLoss((Double.parseDouble(obj.getProfitLoss()) - Double.parseDouble(det.get("cost").toString())) + "");
					}
				}
			}
			
			wprResultBean.setVoyageList(voageStr1);
			wprResultBean.setlWeeklyPerformanceBean(objWeeklyPerformance1);
			wprResultBean.setTpWeeklyPerformanceBean(objWeeklyPerformanceTP);
		} catch (Exception e) {
			System.out.println(e);
			e.printStackTrace();
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return wprResultBean;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	@Override
	public WeeklyPerformanceResultBean getWeeklyPerformanceList1(WeeklyPerformanceBean weeklyPerformanceBeanObj,int exportType) throws CustomException {
		List<WeeklyPerformanceBean> objWeeklyPerformance1 = new ArrayList<>();
		List<WeeklyPerformanceBean> objWeeklyPerformanceTP = new ArrayList<>();
		WeeklyPerformanceResultBean wprResultBean=new WeeklyPerformanceResultBean();
		try {
//			Map  dirUti = getDirectionUtilization_leg_wise();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			System.out.println("company: " + weeklyPerformanceBeanObj.getCompanyCode());
			System.out.println("from date: " + weeklyPerformanceBeanObj.getFromDate());
			System.out.println("to date: " + weeklyPerformanceBeanObj.getToDate());
			System.out.println("week: " + weeklyPerformanceBeanObj.getWeek());
			System.out.println("year: " + weeklyPerformanceBeanObj.getYear());
			String whrCond = "";

			String companyCode = "";
			if (weeklyPerformanceBeanObj.getCompanyCode() == null || weeklyPerformanceBeanObj.getCompanyCode().equalsIgnoreCase("C0000")) {
				String Cmpny = jdbcTemplate.queryForObject(SailingsReportQueryUtil.GET_COMPANY_LIST_Filter, new Object[] { userId }, String.class);
				if(Cmpny.trim().equals("C0001")){
					companyCode =   " select distinct company_wise from voyage ";
				} else if(userDetails.getCompanyCode().equals("C0028")){
					companyCode = "'C0001','C0028'";
				} else{
					companyCode =   "'"+Cmpny.trim()+"'"  ;
				}
			//	companyCode = "%";
			} else {
				if(weeklyPerformanceBeanObj.getCompanyCode().trim().equals("C0001")){
					companyCode =   "'"+weeklyPerformanceBeanObj.getCompanyCode().trim()+"'"  ;
				} else if(userDetails.getCompanyCode().equals("C0028")){
					companyCode = "'C0001','C0028'";
				} else{
					companyCode =   "'"+weeklyPerformanceBeanObj.getCompanyCode().trim()+"'"  ;
				}
				//companyCode = weeklyPerformanceBeanObj.getCompanyCode();
			}
		/*	if (weeklyPerformanceBeanObj.getWeek() != null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty()) {
				whrCond = whrCond + " and TO_NUMBER(week)=" + Integer.parseInt(weeklyPerformanceBeanObj.getWeek().trim()) + "";
				if (weeklyPerformanceBeanObj.getYear() != null && !weeklyPerformanceBeanObj.getYear().trim().isEmpty()) {
					whrCond = whrCond + " and year='" + weeklyPerformanceBeanObj.getYear().trim() + "'";
				}
			} else {*/
				if (weeklyPerformanceBeanObj.getFromDate() != null && !weeklyPerformanceBeanObj.getFromDate().trim().isEmpty()) {
					whrCond = whrCond + " and COMPLETION_DATE::date>=to_date('" + weeklyPerformanceBeanObj.getFromDate().trim() + "','dd/mm/yyyy')";
				}
				if (weeklyPerformanceBeanObj.getToDate() != null && !weeklyPerformanceBeanObj.getToDate().trim().isEmpty()) {
					whrCond = whrCond + " and COMPLETION_DATE::date<=to_date('" + weeklyPerformanceBeanObj.getToDate().trim() + "','dd/mm/yyyy')";
				}
			//}

				String query = "set datestyle to DMY" ;
				jdbcTemplate.execute(query);
				
			DecimalFormat df = new DecimalFormat("##.00");
			System.out.println("companyCode::" + companyCode + "=" + weeklyPerformanceBeanObj.getCompanyCode());
			
			 String sGetWeeklyPerformanceValues = "with wpr as ( select * from vw_wpr_performance_sailing_report_test_rvc(?,?) ) select * from (SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, "
			 		+ "wpr.sector_id, company_code, location, wpr.third_party, proforma, performed,(case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wpr.port_rotation "
			 		+ "else wpr.port_rotation end) as port_rotation,(case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wprt.teus else wpr.teus end) as teus, "
			 		+ "(CASE WHEN revenue = 'NaN' THEN '0' "
			 		+ "ELSE revenue END) as revenue,(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost, wpr.vessel_optr as vesselOptr,v.activity_code,case when wprt.third_party='S' "
			 		+ "then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr "
			 		+ "where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 "
			 		+ "then 'C' else 'I' end) else '' end completionFlag  FROM wpr  wpr join (select voyage_id,string_agg(pol::text, '- '::text ORDER BY port_sequence) as port_rotation ,"
			 		+ "sum(teus) as teus,vessel_optr,third_party from vw_wpr_performance_third_party    group by voyage_id,vessel_optr,third_party) wprt on "
			 		+ "wpr.voyage_no=wprt.voyage_id inner join voyage v on v.voyage_id=voyage_no where COMPANY_CODE in ("+companyCode+")  and wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC'  "
			 		+ " and wpr.sector_id not in('GALEX') "
			 		+ " union   " 
			+" select * from (SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party, proforma, performed,  port_rotation, "
			+ "teus,  (CASE WHEN revenue = 'NaN' THEN '0' ELSE revenue END) as revenue,"
			+ "(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost, wpr.vessel_optr as vesselOptr,v.activity_code,case when wpr.third_party='S' then "
			+ "(select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr "
			+ "where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end "
			+ " as completionFlag  FROM wpr   inner join voyage v on v.voyage_id=voyage_no where ( wpr.third_party='S'  or wpr.vessel_optr in ('YML','EMC')) and "
			+ "COMPANY_CODE in ("+companyCode+") and wpr.sector_id not in('IG1','CIX' ) and COMPLETION_DATE::date between  to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy') )intt "
					+ " where (completionFlag='C' or  vesseloptr in ('YML','EMC') ) ) aa "
					+ " where ((sector_id,vesseloptr)not in(select'UAE-UMQ'::text,'TEHEMA'::text) ) and "
					+ "(sector_id in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX','CSC','SGS','IG-1','JBS','MJI','MPG','IMX','ASX','IMS','KWF','STS','FAS','KJK','COSMOS','JRS','JMX','RSF','FAD','FAM','CKX','SMX','FMS','EBS','TES') or third_party='S' or(third_party='T' and activity_code='A0002') or (sector_id='WIS' and (activity_code='A0004' or activity_code='A0014') ) or (sector_id='KCS' and activity_code='A0004' ) ) "
					+ " and (sector_id not in('IWCS') ) and ( (activity_code!='A0003' or sector_id in( 'CIX') ) or ( activity_code!='A0003' and sector_id in('GALEX')) )  ";
			
			 if(userDetails.getCompanyCode().equals("C0028")){
				 if (userDetails.getUserId().equalsIgnoreCase("E730") ) {
					 sGetWeeklyPerformanceValues = sGetWeeklyPerformanceValues+" and ( (voyage_no in(select voyage_id  From voyage where  mktg_flag like '%SIN%') ) or (sector_id in( 'CIX','GALEX','CSC','SGS')) ) and (voyage_no not ILIKE '%NWIN%')  ";
				 } else {
					 sGetWeeklyPerformanceValues = sGetWeeklyPerformanceValues+" and ( (voyage_no in(select voyage_id  From voyage where  mktg_flag like '%SIN%') ) or (sector_id in( 'CIX','GALEX','CSC')) ) and (voyage_no not ILIKE '%NWIN%')  ";					 
				 }
			 }
			 System.out.println("weekly Query: " + sGetWeeklyPerformanceValues );

				String sGetWeeklyPerformanceValuesThirdParty = "";
				if(weeklyPerformanceBeanObj.getTpFlag()!=null && weeklyPerformanceBeanObj.getTpFlag().equals("P")){
				sGetWeeklyPerformanceValuesThirdParty = "with wpr as ( select * from vw_wpr_performance_sailing_report_test_pol_wise ) select * from (SELECT distinct voyage_no, sailing_dt::date as completion_date, year, week, vessel_name, "
				 		+ "wpr.sector_id, company_code, location, wpr.third_party, proforma, performed,(case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wprt.port_rotation "
				 		+ "else wpr.port_rotation end) as port_rotation,(case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wprt.teus else wpr.teus end) as teus, (CASE WHEN revenue = 'NaN' THEN '0' "
				 		+ "ELSE revenue END) as revenue,(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost, wpr.vessel_optr as vesselOptr,v.activity_code,case when wprt.third_party='S' then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end completionFlag,wpr.port_sequence  FROM wpr  wpr "
				 		+ " join (select voyage_id,pol::text as port_rotation,  port_sequence  ,sum(teus) as teus,vessel_optr,third_party, sailing_dt from vw_wpr_performance_third_party   group by voyage_id,pol,port_sequence,vessel_optr,third_party,sailing_dt  order by voyage_id) wprt on "
				 		+ "wpr.voyage_no=wprt.voyage_id and wprt.port_rotation=wpr.port_rotation and wprt.port_sequence=wpr.port_sequence inner join voyage v on v.voyage_id=voyage_no  where COMPANY_CODE in ("+companyCode+")  and wprt.third_party='T'   "
				 		+ "	and sailing_dt::date between to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy')  and wpr.sector_id not in('CIX','IG1','GALEX')"
				 		+ " union   " 
				+" SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party, proforma, performed,  port_rotation, teus,  (CASE WHEN revenue = 'NaN' THEN '0' ELSE revenue END) as revenue,"
				+ "(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost, wpr.vessel_optr as vesselOptr,v.activity_code,case when wpr.third_party='S' then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end  as completionFlag,wpr.port_sequence  FROM wpr   inner join voyage v on v.voyage_id=voyage_no where ( wpr.third_party='S'  and wpr.vessel_optr not in ('YML','EMC')) and "
				+ "COMPANY_CODE in ("+companyCode+") and wpr.sector_id not in('IG1','CIX','GALEX') and COMPLETION_DATE::date between  to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy')   ) aa "
						+ " where ((third_party='T' and activity_code!='A0002') or (activity_code='A0003' and third_party='S') ) and (sector_id not in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX','SGS','IG-1','JBS','MJI','MPG','IMX','ASX','IMS','KWF','STS','FAS','KJK','COSMOS','JRS','JMX','RSF','FAD','FAM','CKX','SMX','FMS','EBS','TES') or "
						+ " ((sector_id,vesseloptr) in(select'UAE-UMQ'::text,'TEHEMA'::text)) or((sector_id,vesseloptr) in(select'UAE-UMQ'::text,'EMC'::text)) or((sector_id,vesseloptr) in(select'UAE-UMQ'::text,'YML'::text)) or activity_code='A0003' ) and  (sector_id not in('IWCS','CSC')) and ((sector_id,activity_code) not in (select 'WIS'::text,'A0004'::text union select 'WIS'::text,'A0014'::text union select 'KCS'::text,'A0004'::text ) ) ";
					System.out.println("POL wise weekly Query: " + sGetWeeklyPerformanceValuesThirdParty );
				} else if(weeklyPerformanceBeanObj.getTpFlag()!=null && weeklyPerformanceBeanObj.getTpFlag().equals("N")){
					sGetWeeklyPerformanceValuesThirdParty = " with wpr as (  select * from vw_wpr_performance_voy_pol( (select to_char((now()-interval '100 days'),'dd/mm/yyyy')),(select to_char((now()+interval '100 days'),'dd/mm/yyyy')) ) ),  "
							+" temp1 as (select * from wpr where  completion_date::date between to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy')  ),  "
							+" temp2 as (select * from wpr),   "
							+" result as (  select voyage_no,vessel_optr,completion_date::date,year,week,vessel_name,sector_id,company_code,location,third_party, "
							+" coalesce(nullif(( (select sum(coalesce(nullif(proforma,null),0.0)) from temp2 where voyage_no=temp1.voyage_no)),null),0.0)  as proforma, "
							+" coalesce(nullif(performed,null),0) as performed,(select string_agg(port_rotation,'-'  order by port_sequence) from temp2 where voyage_no=temp1.voyage_no ) as port_rotation, "
							+" ( coalesce(nullif((select sum(teus) from temp2 where voyage_no=temp1.voyage_no ),null),0)) as teus, "
							+" coalesce(nullif( coalesce(nullif((select sum(revenue) from temp2 where voyage_no=temp1.voyage_no ),null),0,null),0),0) as revenue,   "
							+" coalesce(nullif(   coalesce(nullif((select sum(cost) from temp2 where voyage_no=temp1.voyage_no ),null),0),null),0) as cost,port_sequence from temp1   ) "
							+ " SELECT * FROM   ( "
							+ " SELECT result.*,   ROW_NUMBER() OVER ( PARTITION BY (voyage_no) ORDER BY voyage_no desc,port_rotation DESC) rn,activity_code   FROM result inner join voyage v on v.voyage_id=voyage_no " 
							+ " ) tmp  where  completion_date::date between to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy') and ((third_party='T' and activity_code!='A0002') or (activity_code='A0003' and "
							+ "third_party='S') )  and COMPANY_CODE in ("+companyCode+") and sector_id not in( 'CIX')  and case when sector_id in('GALEX','IG1') then activity_code='A0003' else 1= 1 end  "
									+ "and rn = 1 and ((third_party='T' and activity_code!='A0002') or (activity_code='A0003' and third_party='S') ) and "
									+ "(sector_id not in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX','SGS','IG-1','JBS','MJI','MPG','IMX','ASX','IMS','KWF','STS','FAS','KJK','COSMOS','JRS','JMX','RSF','FAD','FAM','CKX','SMX','FMS','EBS','TES') or   ((sector_id,vessel_optr) in(select'UAE-UMQ'::text,'TEHEMA'::text)) or"
									+ "((sector_id,vessel_optr) in(select'UAE-UMQ'::text,'EMC'::text)) or((sector_id,vessel_optr) in(select'UAE-UMQ'::text,'YML'::text)) or activity_code='A0003' ) and "
									+ " (sector_id not in('IWCS','CSC')) and ((sector_id,activity_code) not in (select 'WIS'::text,'A0004'::text union select 'WIS'::text,'A0014'::text union select 'KCS'::text,'A0004'::text) ) and ( (voyage_no in (select distinct voyage  From bill_of_lading_hdr)) or (revenue>0) or (cost>0))";
					System.out.println("Voyage POL wise weekly Query: " + sGetWeeklyPerformanceValuesThirdParty );
				} else{
					sGetWeeklyPerformanceValuesThirdParty = "with wpr as ( select * from vw_wpr_performance_sailing_report_test_rvc(?,?) ) "
							+ " select * from (SELECT distinct voyage_no, completion_date::date as completion_date, year, week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party, proforma, "
							+ "performed,(case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wpr.port_rotation else wpr.port_rotation end) as port_rotation,"
							+ "(case when (wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC') then wpr.teus else wpr.teus end) as teus, "
							+ "(CASE WHEN revenue = 'NaN' THEN '0' ELSE revenue END) as revenue,(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost,"
							+ " wpr.vessel_optr as vesselOptr,v.activity_code,case when wprt.third_party='S' then (select case when (select count(*) from actual_voyage_time avt "
							+ "where avt.voyage_no =v.voyage_id)>0 then 'C' when (select count(*) from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE "
							+ "where voyage_id=v.VOYAGE_ID and next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end completionFlag  FROM wpr  wpr "
							+ "join (select voyage_id,string_agg(pol::text, '- '::text ORDER BY port_sequence) as port_rotation ,sum(teus) as teus,vessel_optr,third_party,max(sailing_dt) sailing_dt "
							+ "from vw_wpr_performance_third_party  "
							+ " group by voyage_id,vessel_optr,third_party) wprt on wpr.voyage_no=wprt.voyage_id inner join voyage v on v.voyage_id=voyage_no where COMPANY_CODE in ("+companyCode.trim()+") "
									+ " and wprt.third_party='T' and wprt.vessel_optr!='YML' and wprt.vessel_optr!='EMC'  	 "
									+ " and wpr.sector_id not in('CIX','IG1','GALEX') "
							+ " union SELECT distinct voyage_no, completion_date::date, year, week, vessel_name, wpr.sector_id, company_code, location, wpr.third_party, proforma, performed,  port_rotation, teus, "
							+ " (CASE WHEN revenue = 'NaN' THEN '0' ELSE revenue END) as revenue,(CASE WHEN cost = 'NaN' THEN '0' ELSE cost END)  as  cost, wpr.vessel_optr as vesselOptr,v.activity_code,"
							+ "case when wpr.third_party='S' then (select case when (select count(*) from actual_voyage_time avt where avt.voyage_no =v.voyage_id)>0 then 'C' when "
							+ " (select count(*) from vessel_arrival_hdr where port_sequence ='1' and voyage_id in (select next_voyage from VIEW_PREV_NEXT_VOYAGE where voyage_id=v.VOYAGE_ID and "
							+ "next_voyage is not null limit 1))=1 then 'C' else 'I' end) else '' end  as completionFlag "
							+ " FROM wpr   inner join voyage v on v.voyage_id=voyage_no where ( wpr.third_party='S'  or wpr.vessel_optr in ('YML','EMC')) and COMPANY_CODE in ("+companyCode.trim()+")  and"
									+ " COMPLETION_DATE::date between  to_date(?,'dd/mm/yyyy')  and to_date(?,'dd/mm/yyyy') ) aa " 
							+ " where ((third_party='T' and activity_code!='A0002') or (activity_code='A0003' and third_party='S') ) and "
							+ "(sector_id not in('JKS','CCG SERVICE','UAE-UMQ','KDS','PGS','IQX','NDX','SGS','IG-1','JBS','MJI','MPG','IMX','ASX','IMS','KWF','STS','FAS','KJK','COSMOS','JRS','JMX','RSF','FAD','FAM','CKX','SMX','FMS','EBS','TES') or  ((sector_id,vesseloptr) in(select'UAE-UMQ'::text,'TEHEMA'::text)) or((sector_id,vesseloptr) "
							+ "in(select'UAE-UMQ'::text,'EMC'::text)) or((sector_id,vesseloptr) in(select'UAE-UMQ'::text,'YML'::text)) or activity_code='A0003' ) and "
							+ " (sector_id not in('IWCS','CIX','IG1','GALEX','CSC')) and ((sector_id,activity_code) not in (select 'WIS'::text,'A0004'::text union select 'WIS'::text,'A0014'::text union select 'KCS'::text,'A0004'::text) ) ";
 
						System.out.println("Voyage wise weekly Query: " + sGetWeeklyPerformanceValuesThirdParty );
				}
				 if(userDetails.getCompanyCode().equals("C0028")){
					 if (userDetails.getUserId().equalsIgnoreCase("E730") ) {
						 sGetWeeklyPerformanceValuesThirdParty = sGetWeeklyPerformanceValuesThirdParty+" and ( (voyage_no in(select voyage_id  From voyage where  mktg_flag like '%SIN%') ) or (sector_id in( 'CIX','GALEX','CSC','SGS','ADHOC-SPICT')) ) and (voyage_no not ILIKE '%NWIN%') "; 
						 System.out.println("3rdParty WPR Query non dubai user: " + sGetWeeklyPerformanceValuesThirdParty );
					 } else {
						 sGetWeeklyPerformanceValuesThirdParty = sGetWeeklyPerformanceValuesThirdParty+" and ( (voyage_no in(select voyage_id  From voyage where  mktg_flag like '%SIN%') ) or (sector_id in( 'CIX','GALEX','CSC' )) ) and (voyage_no not ILIKE '%NWIN%') "; 
						 System.out.println("3rdParty WPR Query non dubai user: " + sGetWeeklyPerformanceValuesThirdParty );
					 }
				 }
					List<Map<String, Object>> rows = new ArrayList<>();
					List<Map<String, Object>> rowsTP = new ArrayList<>();
				
					if(weeklyPerformanceBeanObj.getType()==null || weeklyPerformanceBeanObj.getType().equals("A") || weeklyPerformanceBeanObj.getType().equals("S")){
						if(exportType==0) {
							rows = jdbcTemplate.queryForList(sGetWeeklyPerformanceValues 
									+ " order by COMPANY_CODE,THIRD_PARTY,sector_id", new Object[] {weeklyPerformanceBeanObj.getFromDate().trim(),weeklyPerformanceBeanObj.getToDate().trim(),  
									  weeklyPerformanceBeanObj.getFromDate().trim(),weeklyPerformanceBeanObj.getToDate().trim()});
						}else {
							rows = jdbcTemplate.queryForList(sGetWeeklyPerformanceValues 
									+ " order by sector_id,voyage_no", new Object[] {weeklyPerformanceBeanObj.getFromDate().trim(),weeklyPerformanceBeanObj.getToDate().trim(),  
									  weeklyPerformanceBeanObj.getFromDate().trim(),weeklyPerformanceBeanObj.getToDate().trim()});	
						}
						
						System.out.println(rows);
					}
			
					if(weeklyPerformanceBeanObj.getType()==null || weeklyPerformanceBeanObj.getType().equals("A") || weeklyPerformanceBeanObj.getType().equals("T")){
						if(exportType==0) {
							rowsTP = jdbcTemplate.queryForList(sGetWeeklyPerformanceValuesThirdParty 
									+ " order by COMPANY_CODE,THIRD_PARTY,sector_id", new Object[] {weeklyPerformanceBeanObj.getFromDate().trim(),weeklyPerformanceBeanObj.getToDate().trim(),  
									  weeklyPerformanceBeanObj.getFromDate().trim(),weeklyPerformanceBeanObj.getToDate().trim()});	
						}else {
							rowsTP = jdbcTemplate.queryForList(sGetWeeklyPerformanceValuesThirdParty 
									+ " order by sector_id,voyage_no", new Object[] {weeklyPerformanceBeanObj.getFromDate().trim(),weeklyPerformanceBeanObj.getToDate().trim(),  
									  weeklyPerformanceBeanObj.getFromDate().trim(),weeklyPerformanceBeanObj.getToDate().trim()});
						}
						
						System.out.println(rowsTP);
					}
			
			int i = 1;
			String voyageStr = "";
			for (Map row : rows) {
				WeeklyPerformanceBean objWeeklyPerformance = new WeeklyPerformanceBean();
				objWeeklyPerformance.setSECTOR_ID((String) row.get("SECTOR_ID"));
				objWeeklyPerformance.setVOYAGE_ID((String) row.get("VOYAGE_NO"));
				voyageStr+="'" + objWeeklyPerformance.getVOYAGE_ID()+"',";
				objWeeklyPerformance.setVesselName((String) row.get("VESSEL_NAME"));
				objWeeklyPerformance.setPORT_ROTATION((String) row.get("PORT_ROTATION"));				
				objWeeklyPerformance.setVesselOptr((String) row.get("vesselOptr"));
				objWeeklyPerformance.setCompletionFlag((String) row.get("completionFlag"));
				objWeeklyPerformance.setCOMPLETION_DATE( row.get("completion_date")+"");
//				objWeeklyPerformance.setUtilization((String) dirUti.get(objWeeklyPerformance.getVOYAGE_ID()) );
			/*	if (row.get("PROFORMA") != null && !row.get("PROFORMA").toString().trim().isEmpty()) {
					objWeeklyPerformance.setPROFORMA(df.format(row.get("PROFORMA")));
				} else {
					objWeeklyPerformance.setPROFORMA("0.00");
				}*/
				
				String min1=row.get("PROFORMA").toString().trim();
				String tHrs = min1.substring(0, min1.indexOf("."));
				String tMin = min1.substring((min1.indexOf(".")) + 1);
				int day = 0;
				int hr = 0;
				day = Integer.parseInt(tHrs) / 24;
				hr = Integer.parseInt(tHrs) % 24;
				if (Integer.parseInt(tMin) > 60) {
					int temp = Integer.parseInt(tMin) - 60;
					hr = hr + 1;
					tMin = Integer.toString(temp);
				}
				

				DecimalFormat d = new DecimalFormat("#.00");
				Double totalproformaVoyDays = Double.parseDouble(d.format(day + (hr * 0.0416667) + (Double.parseDouble(tMin) * 0.000694444)));
//				System.out.println(Math.round(totalproformaVoyDays) + " = "+totalproformaVoyDays+"    totalproformaVoyDays");
				objWeeklyPerformance.setPROFORMA((totalproformaVoyDays)+"");
				if (row.get("PERFORMED") != null && !row.get("PERFORMED").toString().trim().isEmpty()) {
					objWeeklyPerformance.setPERFORMED(df.format(row.get("PERFORMED")));
				} else {
					objWeeklyPerformance.setPERFORMED("0.00");
				}
				if (row.get("TEUS") != null && !row.get("TEUS").toString().trim().isEmpty()) {
					objWeeklyPerformance.setTEUS(row.get("TEUS").toString());
				} else {
					objWeeklyPerformance.setTEUS("0");
				}
				String revenue = "0", cost = "0";
				if (row.get("Revenue") != null && !row.get("Revenue").toString().trim().isEmpty() && !row.get("Revenue").toString().trim().equalsIgnoreCase("NaN")) {
					revenue = row.get("Revenue").toString();
					objWeeklyPerformance.setRevenue(roundOff(revenue));
				} else {
					objWeeklyPerformance.setRevenue("0");
				}
				if (row.get("cost") != null && !row.get("cost").toString().trim().isEmpty()) {
					cost = row.get("cost").toString();
					objWeeklyPerformance.setCost(roundOff(cost));
				} else {
					objWeeklyPerformance.setCost("0");
				}
				objWeeklyPerformance.setCompanyCode(row.get("COMPANY_CODE").toString());
				objWeeklyPerformance.setTHIRD_PARTY(row.get("THIRD_PARTY").toString());
				objWeeklyPerformance.setCompanyName("Marsa Ocean - " + row.get("LOCATION").toString());
				double profitLoss = Double.parseDouble(revenue) - Double.parseDouble(cost);
				objWeeklyPerformance.setProfitLoss(roundOff(String.valueOf(profitLoss)));
//				Double provisionalCost=0.0;
//				try{
//					provisionalCost = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_PROVISIONAL_COST,new Object[]{(String) row.get("VOYAGE_NO"), (String) row.get("VOYAGE_NO")}, Double.class);
//				}catch(Exception e){
//
//				}
//				objWeeklyPerformance.setProvisionalCost(provisionalCost);
				objWeeklyPerformance.setCost(Double.parseDouble(objWeeklyPerformance.getCost())+"");
				
				objWeeklyPerformance.setTotalCost(Double.parseDouble(objWeeklyPerformance.getCost()));//+provisionalCost
				objWeeklyPerformance1.add(objWeeklyPerformance);
				i++;
			}
			
			for (Map row : rowsTP) {
				WeeklyPerformanceBean objWeeklyPerformance = new WeeklyPerformanceBean();
				objWeeklyPerformance.setSECTOR_ID((String) row.get("SECTOR_ID"));
				objWeeklyPerformance.setVOYAGE_ID((String) row.get("VOYAGE_NO"));
				voyageStr+="'" + objWeeklyPerformance.getVOYAGE_ID()+"',";
				objWeeklyPerformance.setVesselName((String) row.get("VESSEL_NAME"));
				objWeeklyPerformance.setPORT_ROTATION((String) row.get("PORT_ROTATION"));
				objWeeklyPerformance.setPortSequence((String) row.get("PORT_sequence"));
				objWeeklyPerformance.setVesselOptr((String) row.get("vesselOptr"));
				objWeeklyPerformance.setCompletionFlag((String) row.get("completionFlag"));
				objWeeklyPerformance.setCOMPLETION_DATE( row.get("completion_date")+"");
//				objWeeklyPerformance.setUtilization((String) dirUti.get(objWeeklyPerformance.getVOYAGE_ID()) );
			/*	if (row.get("PROFORMA") != null && !row.get("PROFORMA").toString().trim().isEmpty()) {
					objWeeklyPerformance.setPROFORMA(df.format(row.get("PROFORMA")));
				} else {
					objWeeklyPerformance.setPROFORMA("0.00");
				}*/
				
				String min1=row.get("PROFORMA").toString().trim();
				String tHrs = min1.substring(0, min1.indexOf("."));
				String tMin = min1.substring((min1.indexOf(".")) + 1);
				int day = 0;
				int hr = 0;
				day = Integer.parseInt(tHrs) / 24;
				hr = Integer.parseInt(tHrs) % 24;
				if (Integer.parseInt(tMin) > 60) {
					int temp = Integer.parseInt(tMin) - 60;
					hr = hr + 1;
					tMin = Integer.toString(temp);
				}
				

				DecimalFormat d = new DecimalFormat("#.00");
				Double totalproformaVoyDays = Double.parseDouble(d.format(day + (hr * 0.0416667) + (Double.parseDouble(tMin) * 0.000694444)));
//				System.out.println(Math.round(totalproformaVoyDays) + " = "+totalproformaVoyDays+"    totalproformaVoyDays");
				objWeeklyPerformance.setPROFORMA((totalproformaVoyDays)+"");
				if (row.get("PERFORMED") != null && !row.get("PERFORMED").toString().trim().isEmpty()) {
					objWeeklyPerformance.setPERFORMED(df.format(row.get("PERFORMED")));
				} else {
					objWeeklyPerformance.setPERFORMED("0.00");
				}
				if (row.get("TEUS") != null && !row.get("TEUS").toString().trim().isEmpty()) {
					objWeeklyPerformance.setTEUS(row.get("TEUS").toString());
				} else {
					objWeeklyPerformance.setTEUS("0");
				}
				String revenue = "0", cost = "0";
				if (row.get("Revenue") != null && !row.get("Revenue").toString().trim().isEmpty() && !row.get("Revenue").toString().trim().equalsIgnoreCase("NaN")) {
					revenue = row.get("Revenue").toString();
					objWeeklyPerformance.setRevenue(roundOff(revenue));
				} else {
					objWeeklyPerformance.setRevenue("0");
				}
				if (row.get("cost") != null && !row.get("cost").toString().trim().isEmpty()) {
					cost = row.get("cost").toString();
					objWeeklyPerformance.setCost(roundOff(cost));
				} else {
					objWeeklyPerformance.setCost("0");
				}
				objWeeklyPerformance.setCompanyCode(row.get("COMPANY_CODE").toString());
				objWeeklyPerformance.setTHIRD_PARTY(row.get("THIRD_PARTY").toString());
				objWeeklyPerformance.setCompanyName("Marsa Ocean - " + row.get("LOCATION").toString());
				double profitLoss = Double.parseDouble(revenue) - Double.parseDouble(cost);
				objWeeklyPerformance.setProfitLoss(roundOff(String.valueOf(profitLoss)));
//				Double provisionalCost=0.0;
//				try{
//					provisionalCost = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_PROVISIONAL_COST,new Object[]{(String) row.get("VOYAGE_NO"),(String) row.get("VOYAGE_NO")}, Double.class);
//				}catch(Exception e){
//					
//				}
//				objWeeklyPerformance.setProvisionalCost(provisionalCost);
				objWeeklyPerformance.setCost((Double.parseDouble(objWeeklyPerformance.getCost()))+"");
				objWeeklyPerformance.setTotalCost(Double.parseDouble(objWeeklyPerformance.getCost()));//+provisionalCost

				objWeeklyPerformanceTP.add(objWeeklyPerformance);
				i++;
			}
			String voageStr1="";
			if(voyageStr.length()>1){
				voageStr1=voyageStr.substring(0,voyageStr.length()-1);
			}
			System.out.println("Voyage String : "+voageStr1);
			
			/*if (weeklyPerformanceBeanObj.getTpFlag().equals("P")) {
				for (WeeklyPerformanceBean obj : objWeeklyPerformanceTP) {
					List<Map<String, Object>> details = jdbcTemplate.queryForList(
							WeeklyPerformanceQueryUtil.get_cost_for_nil_port_loading,
							new Object[] { obj.getVOYAGE_ID(), obj.getVOYAGE_ID(), obj.getPortSequence(), obj.getVOYAGE_ID(), obj.getPortSequence(), obj.getVOYAGE_ID(),
									obj.getPortSequence() });
					for (Map det : details) {
						String min1 = det.get("proforma").toString().trim();
						String tHrs = min1.substring(0, min1.indexOf("."));
						String tMin = min1.substring((min1.indexOf(".")) + 1);
						int day = 0;
						int hr = 0;
						day = Integer.parseInt(tHrs) / 24;
						hr = Integer.parseInt(tHrs) % 24;
						if (Integer.parseInt(tMin) > 60) {
							int temp = Integer.parseInt(tMin) - 60;
							hr = hr + 1;
							tMin = Integer.toString(temp);
						}

						DecimalFormat d = new DecimalFormat("#.00");
						Double totalproformaVoyDays = Double.parseDouble(d.format(day + (hr * 0.0416667) + (Double.parseDouble(tMin) * 0.000694444)));
						System.out.println(Math.round(totalproformaVoyDays) + " = " + totalproformaVoyDays + "    totalproformaVoyDays");
						obj.setPROFORMA(Math.round(totalproformaVoyDays + Double.parseDouble(obj.getPROFORMA())) + "");
						if (det.get("performed") != null && !det.get("performed").toString().trim().isEmpty()) {
							obj.setPERFORMED(df.format(Double.parseDouble(det.get("performed").toString()) + Double.parseDouble(obj.getPERFORMED())));
						} else {
						}
						obj.setCost((Double.parseDouble(obj.getCost()) + Double.parseDouble(det.get("cost").toString())) + "");
						obj.setTotalCost((Double.parseDouble(obj.getCost())));
						obj.setProfitLoss((Double.parseDouble(obj.getProfitLoss()) - Double.parseDouble(det.get("cost").toString())) + "");
					}
				}
			}*/
			
			wprResultBean.setVoyageList(voageStr1);
			wprResultBean.setlWeeklyPerformanceBean(objWeeklyPerformance1);
			wprResultBean.setTpWeeklyPerformanceBean(objWeeklyPerformanceTP);
		} catch (Exception e) {
			System.out.println(e);
			e.printStackTrace();
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return wprResultBean;
	}
	
	
	@Override
	public WeeklyPerformanceResultBean getWeeklyPerformancePendingWprList(WeeklyPerformanceBean weeklyPerformanceBeanObj,int exportType) throws CustomException {
		WeeklyPerformanceResultBean wprResultBean=new WeeklyPerformanceResultBean();
		
		String ownvygQry=WeeklyPerformanceQueryUtil.GET_PENDING_WPR_OWN;
		String tpvygQry=WeeklyPerformanceQueryUtil.GET_PENDING_WPR_TP ;
		try {
			String companyCode = "",whrCond=" where true ";;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if (weeklyPerformanceBeanObj.getCompanyCode() == null || weeklyPerformanceBeanObj.getCompanyCode().isEmpty() || weeklyPerformanceBeanObj.getCompanyCode().equalsIgnoreCase("C0000")) {
				String Cmpny = jdbcTemplate.queryForObject(SailingsReportQueryUtil.GET_COMPANY_LIST_Filter, new Object[] { userId }, String.class);
				if(Cmpny.trim().equals("C0001")){
//					companyCode =   " select distinct company_wise from voyage ";
					companyCode = jdbcTemplate.queryForObject(SailingsReportQueryUtil.GET_COMPANY_LIST_Filter_all, new Object[] {  }, String.class);
				} else if(userDetails.getCompanyCode().equals("C0028")){
					companyCode = "'C0001','C0028'";
				} else{
					companyCode =   "'"+Cmpny.trim()+"'"  ;
				}
			//	companyCode = "%";
			} else {
				if(weeklyPerformanceBeanObj.getCompanyCode().trim().equals("C0001")){
					companyCode =   "'"+weeklyPerformanceBeanObj.getCompanyCode().trim()+"'"  ;
				} else if(userDetails.getCompanyCode().equals("C0028")){
					companyCode = "'C0001','C0028'";
				} else{
					companyCode =   "'"+weeklyPerformanceBeanObj.getCompanyCode().trim()+"'"  ;
				}
				//companyCode = weeklyPerformanceBeanObj.getCompanyCode();
			}

			if(weeklyPerformanceBeanObj.getWeek() !=null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty() ) {
				weeklyPerformanceBeanObj.setFromDate(null);
				weeklyPerformanceBeanObj.setToDate(null);
			}else if ( (weeklyPerformanceBeanObj.getFromDate() != null && !weeklyPerformanceBeanObj.getFromDate().trim().isEmpty() ) || (weeklyPerformanceBeanObj.getToDate() != null && !weeklyPerformanceBeanObj.getToDate().trim().isEmpty()) ) {
				weeklyPerformanceBeanObj.setYear(null);
				weeklyPerformanceBeanObj.setWeek(null);
			}
			
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			ownvygQry = ownvygQry+whrCond;
			tpvygQry = tpvygQry+whrCond;
			//own voyage List
			if(exportType==0) {
				ownvygQry = ownvygQry+" order by voyage ";
				tpvygQry = tpvygQry + " order by voyage ";
			}else {
				ownvygQry = ownvygQry+" order by sector_id,voyage ";
				tpvygQry = tpvygQry + " order by sector_id,voyage ";
			}
			
			// Third Party
			
			List<WeeklyPerformanceBean> ownvoyage = new ArrayList<>();
			List<WeeklyPerformanceBean> tpVoyage = new ArrayList<>();
			
			if(weeklyPerformanceBeanObj.getType()!=null && (weeklyPerformanceBeanObj.getType().equals("A") || weeklyPerformanceBeanObj.getType().equals("S") ) ){
				ownvoyage = jdbcTemplate.query(ownvygQry,
						new Object[] { weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek(),weeklyPerformanceBeanObj.getFromDate(), weeklyPerformanceBeanObj.getToDate(), companyCode.replace("'", "") },
						new BeanPropertyRowMapper<>(WeeklyPerformanceBean.class));
			}
			
			 if(weeklyPerformanceBeanObj.getType()!=null && ( weeklyPerformanceBeanObj.getType().equals("A") || weeklyPerformanceBeanObj.getType().equals("T") ) ){
				tpVoyage = jdbcTemplate.query(tpvygQry,
						new Object[] { weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek(), weeklyPerformanceBeanObj.getFromDate(), weeklyPerformanceBeanObj.getToDate(), companyCode.replace("'", "") },
						new BeanPropertyRowMapper<>(WeeklyPerformanceBean.class));
			}
			if (weeklyPerformanceBeanObj.getType()==null || weeklyPerformanceBeanObj.getType().matches("D")  ) {
				ownvoyage = jdbcTemplate.query(ownvygQry,
						new Object[] { weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek(),weeklyPerformanceBeanObj.getFromDate(), weeklyPerformanceBeanObj.getToDate(), companyCode.replace("'", "") },
						new BeanPropertyRowMapper<>(WeeklyPerformanceBean.class));
				tpVoyage = jdbcTemplate.query(tpvygQry,
						new Object[] { weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek(), weeklyPerformanceBeanObj.getFromDate(), weeklyPerformanceBeanObj.getToDate(), companyCode.replace("'", "") },
						new BeanPropertyRowMapper<>(WeeklyPerformanceBean.class));
			}
			
			String obVoyList = "";
		    for(WeeklyPerformanceBean own:ownvoyage){
		    	
		    	obVoyList =  obVoyList+","+own.getVoyage();
		    	
		    	own.setVOYAGE_ID(own.getVoyage());
		    	own.setPORT_ROTATION(own.getPortRotation());
		    	
			}
			
			for(WeeklyPerformanceBean tpown:tpVoyage){
				
				obVoyList =  obVoyList+","+tpown.getVoyage();
				
				tpown.setVOYAGE_ID(tpown.getVoyage());
				tpown.setPORT_ROTATION(tpown.getPortRotation());
			}
		
			
			wprResultBean.setVoyageList(obVoyList);
			wprResultBean.setlWeeklyPerformanceBean(ownvoyage);
			wprResultBean.setTpWeeklyPerformanceBean(tpVoyage);
		} catch (Exception e) {
			System.out.println(e);
			e.printStackTrace();
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return wprResultBean;
	}
	
	@Override
	public WeeklyPerformanceResultBean getWeeklyPerformancePendingWprList1(WeeklyPerformanceBean weeklyPerformanceBeanObj, int exportType) throws CustomException {
		List<WeeklyPerformanceBean> objWeeklyPerformance1 = new ArrayList<>();
		List<WeeklyPerformanceBean> objWeeklyPerformanceTP = new ArrayList<>();
		WeeklyPerformanceResultBean wprResultBean=new WeeklyPerformanceResultBean();
		
		String ownvygQry=WeeklyPerformanceQueryUtil.GET_PENDING_WPR_OWN1;
		String tpvygQry=WeeklyPerformanceQueryUtil.GET_PENDING_WPR_TP1 ;
		try {
			String companyCode = "",whrCond=" where true ";;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if (weeklyPerformanceBeanObj.getCompanyCode() == null || weeklyPerformanceBeanObj.getCompanyCode().isEmpty() || weeklyPerformanceBeanObj.getCompanyCode().equalsIgnoreCase("C0000")) {
				String Cmpny = jdbcTemplate.queryForObject(SailingsReportQueryUtil.GET_COMPANY_LIST_Filter, new Object[] { userDetails.getUserId() }, String.class);
				if(Cmpny.trim().equals("C0001")){
//					companyCode =   " select distinct company_wise from voyage ";
					companyCode = jdbcTemplate.queryForObject(SailingsReportQueryUtil.GET_COMPANY_LIST_Filter_all, new Object[] {  }, String.class);
				} else if(userDetails.getCompanyCode().equals("C0028")){
					companyCode = "'C0001','C0028'";
				} else{
					companyCode =   "'"+Cmpny.trim()+"'"  ;
				}
			//	companyCode = "%";
			} else {
				if(weeklyPerformanceBeanObj.getCompanyCode().trim().equals("C0001")){
					companyCode =   "'"+weeklyPerformanceBeanObj.getCompanyCode().trim()+"'"  ;
				} else if(userDetails.getCompanyCode().equals("C0028")){
					companyCode = "'C0001','C0028'";
				} else{
					companyCode =   "'"+weeklyPerformanceBeanObj.getCompanyCode().trim()+"'"  ;
				}
				//companyCode = weeklyPerformanceBeanObj.getCompanyCode();
			}
			
			if(weeklyPerformanceBeanObj.getWeek() !=null && !weeklyPerformanceBeanObj.getWeek().trim().isEmpty() ) {
				weeklyPerformanceBeanObj.setFromDate(null);
				weeklyPerformanceBeanObj.setToDate(null);
			}else if ( (weeklyPerformanceBeanObj.getFromDate() != null && !weeklyPerformanceBeanObj.getFromDate().trim().isEmpty() ) || (weeklyPerformanceBeanObj.getToDate() != null && !weeklyPerformanceBeanObj.getToDate().trim().isEmpty()) ) {
				weeklyPerformanceBeanObj.setYear(null);
				weeklyPerformanceBeanObj.setWeek(null);
			}
			
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			if(exportType==0) {
				ownvygQry = ownvygQry+" order by voyage ";
				tpvygQry = tpvygQry + " order by voyage ";
			}else {
				ownvygQry = ownvygQry+" order by sector_id,voyage ";
				tpvygQry = tpvygQry + " order by sector_id,voyage ";
			}
			
			List<WeeklyPerformanceBean> ownvoyage = new ArrayList<>();
			List<WeeklyPerformanceBean> tpVoyage = new ArrayList<>();
			
			if(weeklyPerformanceBeanObj.getType()!=null || weeklyPerformanceBeanObj.getType().equals("A") || weeklyPerformanceBeanObj.getType().equals("S")){
				ownvoyage = jdbcTemplate.query(ownvygQry,
						new Object[] { weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek(),weeklyPerformanceBeanObj.getFromDate(), weeklyPerformanceBeanObj.getToDate(), companyCode.replace("'", "") },
						new BeanPropertyRowMapper<>(WeeklyPerformanceBean.class));
			}
			
			 if(weeklyPerformanceBeanObj.getType()!=null || weeklyPerformanceBeanObj.getType().equals("A") || weeklyPerformanceBeanObj.getType().equals("T")){
				tpVoyage = jdbcTemplate.query(tpvygQry,
						new Object[] { weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek(), weeklyPerformanceBeanObj.getFromDate(), weeklyPerformanceBeanObj.getToDate(), companyCode.replace("'", "") },
						new BeanPropertyRowMapper<>(WeeklyPerformanceBean.class));
			}
			if (weeklyPerformanceBeanObj.getType()==null && !weeklyPerformanceBeanObj.getType().matches("D")  ) {
				ownvoyage = jdbcTemplate.query(ownvygQry,
						new Object[] { weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek(),weeklyPerformanceBeanObj.getFromDate(), weeklyPerformanceBeanObj.getToDate(), companyCode.replace("'", "") },
						new BeanPropertyRowMapper<>(WeeklyPerformanceBean.class));
				tpVoyage = jdbcTemplate.query(tpvygQry,
						new Object[] { weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getWeek(), weeklyPerformanceBeanObj.getFromDate(), weeklyPerformanceBeanObj.getToDate(), companyCode.replace("'", "") },
						new BeanPropertyRowMapper<>(WeeklyPerformanceBean.class));
			}
			
			String obVoyList = "";
		    for(WeeklyPerformanceBean own:ownvoyage){
		    	
		    	obVoyList =  obVoyList+","+own.getVoyage();
		    	
		    	own.setVOYAGE_ID(own.getVoyage());
		    	own.setPORT_ROTATION(own.getPortRotation());
		    	
			}
			
			for(WeeklyPerformanceBean tpown:tpVoyage){
				
				obVoyList =  obVoyList+","+tpown.getVoyage();
				
				tpown.setVOYAGE_ID(tpown.getVoyage());
				tpown.setPORT_ROTATION(tpown.getPortRotation());
			}
		
			
			wprResultBean.setVoyageList(obVoyList);
			wprResultBean.setlWeeklyPerformanceBean(ownvoyage);
			wprResultBean.setTpWeeklyPerformanceBean(tpVoyage);
		} catch (Exception e) {
			System.out.println(e);
			e.printStackTrace();
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return wprResultBean;
	}



	@Override
	public List<WeeklyPerformanceBean> getWeekPerfomanceExcel(WeeklyPerformanceBean objWeeklyPerformances) throws CustomException {
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			List<WeeklyPerformanceBean> lWeeklyPerformanceBean = jdbcTemplate.query(
					WeeklyPerformanceQueryUtil.sGetWeeklyPerformanceValues,
					new Object[] { objWeeklyPerformances.getSECTOR_ID(), objWeeklyPerformances.getVOYAGE_ID(),
							objWeeklyPerformances.getPORT_ROTATION(), objWeeklyPerformances.getPROFORMA(), objWeeklyPerformances.getPERFORMED(),
							objWeeklyPerformances.getTEUS(), objWeeklyPerformances.getRevenue(), objWeeklyPerformances.getCost() },
					new BeanPropertyRowMapper<>(WeeklyPerformanceBean.class));
			return lWeeklyPerformanceBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	public String roundOff(String strVal) {
		if (strVal != null && !strVal.trim().isEmpty()) {
			return String.valueOf(Math.round(Double.parseDouble(strVal)));
		} else {
			return "0";
		}

	}

	@Override
	public List<Map<String, Object>> getTsRevenueList(TransRevenueReportBean bean,String voyageStr) {

		List<Map<String, Object>> data = new ArrayList<>();

		try {
		
			String quotationNo = bean.getQuotation();
			String fromdate = bean.getFromdate();
			String todate = bean.getTodate();
			String pod = bean.getPod();
			String pol = bean.getPol();
			String vessel = bean.getVessel();
			String voyage = bean.getVoyage();

			String query = WeeklyPerformanceQueryUtil.GET_REPORT_DATA_EXCEL;
			
			String exvessel = bean.getExvessel();
			String exvoyage = bean.getExvoyage();


			if (!"".equals(vessel) && vessel != null) {
				query = query + " AND (upper(VOYAGE_ID) like '" + vessel + "%'   ) ";
			}

			if (!"".equals(voyage) && voyage != null) {
				query = query + " AND (upper(VOYAGE_ID) like '" + voyage + "') ";
			}
			
			if (!"".equals(exvessel) && exvessel != null) {
				query = query + " AND   upper(EX_VOYAGE) like '" + exvessel + "%'  ";
			}

			if (!"".equals(exvoyage) && exvoyage != null) {
				query = query + " AND   upper(EX_VOYAGE) like '" + exvoyage + "'  ";
			}

		 

			if (!"".equals(quotationNo) && quotationNo != null) {
				query = query + " AND upper(quotation_NO) like '%" + quotationNo + "%'";
			}

			if (!"".equals(pol) && pol != null) {
				query = query + " AND POL='" + pol + "' ";
			}

			if (!"".equals(pod) && pod != null) {
				query = query + " AND POD='" + pod + "' ";
			}

			if (!"".equals(fromdate) && fromdate != null) {
				query = query + " and sailing_date >= " + "to_date('" + fromdate + "','dd-mm-yyyy')";
			}

			if (!"".equals(todate) && todate != null) {
				query = query + " and sailing_date <= " + "to_date('" + todate + "','dd-mm-yyyy')";
			}
			String voyageCond="";
			if (!"".equals(voyageStr) && voyageStr != null) {
				voyageCond = " AND upper(VOYAGE_ID) in (" + voyageStr + ") ";
			}
			
		String 	query1 = WeeklyPerformanceQueryUtil.GET_REPORT_DATA_EXCEL+voyageCond + " group by total, amttotal,  voyage_id,  sailing_date, pol, pod, ex_voyage ,rotation ORDER BY VOYAGE_ID,POL,POD ";

			data = jdbcTemplate.queryForList(query1);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in searchTransQuot", e);
		}
		return data;
	}
	
	@Override
	public List<WeeklyPerformanceBean> jvRevenueListNew(JvReportBean ibean,String voyageStr) {
		List<WeeklyPerformanceBean> lWeeklyPerformanceBean = new ArrayList<>();
		try {
			  
			String voyageCond="";
			if (!"".equals(voyageStr) && voyageStr != null) {
				voyageCond = " AND jvr.voyage_id in (" + voyageStr + ") ";
			}
		
			lWeeklyPerformanceBean = jdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_JV_REVENUE+voyageCond+" order by v.sector_id ",
									new BeanPropertyRowMapper<>(WeeklyPerformanceBean.class));
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			e.printStackTrace();
		}
		return lWeeklyPerformanceBean;
	}
	
	@Override
	public List<Map<String, Object>> jvRevenueList(JvReportBean ibean,String voyageStr) {
		List<Map<String, Object>> rows = new ArrayList<>();
		try {
			String validFrom = checkNullValue(ibean.getValidFrom());
			String validTo = checkNullValue(ibean.getValidTo());
			String customer = checkNullValue(ibean.getCustomer());
			String slot = checkNullValue(ibean.getSlot());
			String pol = checkNullValue(ibean.getPol());
			String pod = checkNullValue(ibean.getPod());
			String voyage = checkNullValue(ibean.getVoyage());
			String jvtype = checkNullValue(ibean.getJvtype());
			String query = "";

			if (!checkNullValue(validFrom).equals("")) {
				query += " and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy') >=to_date('" + validFrom + "','dd/mm/yyyy')";
			}
			if (!checkNullValue(validTo).equals("")) {
				query += "  and to_date(to_char(sailing_dt,'dd/mm/yyyy'),'dd/mm/yyyy')  " + " <=to_date('" + validTo + "','dd/mm/yyyy')";
			}
			if (!checkNullValue(customer).equals("")) {
				query += "  and Mlo='" + customer + "'";
			}
			if (!checkNullValue(slot).equals("")) {
				query += "  and SLOT_CODE='" + slot + "'";
			}
			if (!checkNullValue(pol).equals("")) {
				query += "  and pol='" + pol + "'";
			}
			if (!checkNullValue(pod).equals("")) {
				query += "  and pod='" + pod + "'";
			}
			if (!checkNullValue(voyage).equals("")) {
				query += "  and voyage_id in (" + voyage + ")";
			}
			String cont=" and voyage_id in (" + voyage + ")";
			  List<Map<String, Object>> jvTypesrows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_JV_TYPE+cont);
			  
			  for(Map jvRow:jvTypesrows){
				  jvtype=(String)jvRow.get("jv_type_id");
			  }
			
			rows = jdbcTemplate.queryForList(JvReportQueryUtil.GET_EXCEL_QUERY + query + " order by voyage_id,pol,pod ", new Object[] { jvtype });
			System.out.println("----" + JvReportQueryUtil.GET_EXCEL_QUERY + query + " order by voyage_id,pol,pod ");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rows;

	}
	
	private String checkNullValue(String value) {
		String data = "";
		try {
			if (value != null && !value.trim().equals("null")) {
				data = value;
			}
		} catch (Exception e) {
			return data;
		}
		return data;
	}
	@Override
	public List<SailingsReportBean> getSailingsReport(SailingsReportBean sailingsReportBean,String voyageStr) {
		List<SailingsReportBean> sailingsReportBeanList = new ArrayList<>();
		try {
			System.out.println("company :" + sailingsReportBean.getCompanyCode());
			System.out.println("from dt :" + sailingsReportBean.getFromDate());
			System.out.println("to dt :" + sailingsReportBean.getToDate());
			System.out.println("week :" + sailingsReportBean.getWeek());
			String sailingCont = "";
			if (sailingsReportBean.getCompanyCode() != null && !sailingsReportBean.getCompanyCode().isEmpty()
					&& !sailingsReportBean.getCompanyCode().equals("C0000")) {
				sailingCont = sailingCont + " LOADING.COMPANY_CODE='" + sailingsReportBean.getCompanyCode() + "' and ";
			}
			if (sailingsReportBean.getWeek() != null && !sailingsReportBean.getWeek().isEmpty()) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(SailingsReportQueryUtil.weeks, new Object[] {sailingsReportBean.getWeek(),sailingsReportBean.getYear()});
				for (Map row : rows) {
					sailingsReportBean.setFromDate(row.get("fromDate").toString());
					sailingsReportBean.setToDate(row.get("toDate").toString());
				}
				String fromDate = sailingsReportBean.getFromDate();
				String toDate = sailingsReportBean.getToDate();
				System.out.println("date :" +fromDate  + toDate);
				/*sailingCont = sailingCont + " to_char( LOADING.SAILING_DT+1, 'IW' )=to_char( to_date('" + sailingsReportBean.getWeek().trim()
						+ "','DD/MM/YYYY')+1, 'IW' ) ";
				sailingCont = sailingCont + " and to_char(LOADING.SAILING_DT, 'YYYY')=to_char(to_date('" + sailingsReportBean.getWeek().trim()
						+ "','DD/MM/YYYY'), 'YYYY')";*/
				sailingCont = sailingCont + " LOADING.SAILING_DT::date>=to_Date('" + fromDate + "','dd/mm/yyyy') ";
				sailingCont = sailingCont + " and LOADING.SAILING_DT::date<=to_Date('" + toDate + "','dd/mm/yyyy') ";

			} else {
				if (sailingsReportBean.getFromDate() != null && !sailingsReportBean.getFromDate().isEmpty()) {
					sailingCont = sailingCont + " LOADING.SAILING_DT::date>=to_Date('" + sailingsReportBean.getFromDate().trim() + "','dd/mm/yyyy') ";
					if (sailingsReportBean.getToDate() != null && !sailingsReportBean.getToDate().isEmpty()) {
						sailingCont = sailingCont + " and LOADING.SAILING_DT::date<=to_Date('" + sailingsReportBean.getToDate().trim() + "','dd/mm/yyyy') ";
					}
				}

			}
			sailingCont=" LOADING.VOYAGE_ID  in("+voyageStr+") ";
			sailingCont = sailingCont + " ORDER BY VOYAGE, POL,SAILINGDATE";
			sailingsReportBeanList = jdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_SAILING_REPORT_LIST + sailingCont,
					new BeanPropertyRowMapper<>(SailingsReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return sailingsReportBeanList;
	}

	@Override
	public List<SailingsReportBean> getVoyageCompletionList(SailingsReportBean sailingsReportBean,String voyageStr) {
		List<SailingsReportBean> sailingsReportBeanList = new ArrayList<>();
		try {
			System.out.println("company :" + sailingsReportBean.getCompanyCode());
			System.out.println("from dt :" + sailingsReportBean.getFromDate());
			System.out.println("to dt :" + sailingsReportBean.getToDate());
			System.out.println("week :" + sailingsReportBean.getWeek());
			String sailingCont = "";
			if (sailingsReportBean.getCompanyCode() != null && !sailingsReportBean.getCompanyCode().isEmpty()
					&& !sailingsReportBean.getCompanyCode().equals("C0000")) {
				sailingCont = sailingCont + " v.company_wise='" + sailingsReportBean.getCompanyCode() + "' and ";
			}
			if (sailingsReportBean.getWeek() != null && !sailingsReportBean.getWeek().isEmpty()) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(SailingsReportQueryUtil.weeks, new Object[] {sailingsReportBean.getWeek(),sailingsReportBean.getYear()});
				for (Map row : rows) {
					sailingsReportBean.setFromDate(row.get("fromDate").toString());
					sailingsReportBean.setToDate(row.get("toDate").toString());
				}
				String fromDate = sailingsReportBean.getFromDate();
				String toDate = sailingsReportBean.getToDate();
				System.out.println("date :" +fromDate  + toDate);
				sailingCont = sailingCont + " vah1.commence_date>=to_Date('" + fromDate	+ "','dd/mm/yyyy') ";
				sailingCont = sailingCont + " and vah1.completion_date<=to_Date('" + toDate + "','dd/mm/yyyy') ";
				/*sailingCont = sailingCont + " to_char( vah2.VESSEL_ARRIVED_HARBOUR+1, 'IW' )=to_char( to_date('"
						+ sailingsReportBean.getWeek().trim() + "','DD/MM/YYYY')+1, 'IW' ) ";
				sailingCont = sailingCont + " and to_char(vah2.VESSEL_ARRIVED_HARBOUR, 'YYYY')=to_char(to_date('"
						+ sailingsReportBean.getWeek().trim() + "','DD/MM/YYYY'), 'YYYY')";*/

			} else {
				if (sailingsReportBean.getFromDate() != null && !sailingsReportBean.getFromDate().isEmpty()) {
					sailingCont = sailingCont + " vah1.commence_date>=to_Date('" + sailingsReportBean.getFromDate().trim()
							+ "','dd/mm/yyyy') ";
					if (sailingsReportBean.getToDate() != null && !sailingsReportBean.getToDate().isEmpty()) {
						sailingCont = sailingCont + " and vah1.completion_date<=to_Date('" + sailingsReportBean.getToDate().trim()
								+ "','dd/mm/yyyy') ";
					}
				}

			}
			sailingCont=" v.VOYAGE_ID in("+voyageStr+") ";
			sailingCont = sailingCont + " ORDER BY  vah1.commence_date,vah1.completion_date";
			sailingsReportBeanList = jdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_VOYAGE_COMPLETION_LIST + sailingCont,
					new BeanPropertyRowMapper<>(SailingsReportBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return sailingsReportBeanList;
	}

	@Override
	public List<SelectivityBean> getSubslotList(String voyage) throws CustomException {
		List<SelectivityBean> companyList = new ArrayList<>();
		try {
			
//			companyList = jdbcTemplate.query(WeeklyPerformanceQueryUtil.get_subslot_list,new Object[] {voyage },  new BeanPropertyRowMapper<SelectivityBean>(
//					SelectivityBean.class));
			companyList = jdbcTemplate.query(WeeklyPerformanceQueryUtil.get_slot_list,new Object[] {voyage },  new BeanPropertyRowMapper<>(
					SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException();
		}
		return companyList;
	}
	
	@Override
	public List<SelectivityBean> getReviewedSubslotList(String week,String year) throws CustomException {
		List<SelectivityBean> companyList = new ArrayList<>();
		try {
			
//			companyList = jdbcTemplate.query(WeeklyPerformanceQueryUtil.get_subslot_list,new Object[] {voyage },  new BeanPropertyRowMapper<SelectivityBean>(
//					SelectivityBean.class));
			companyList = jdbcTemplate.query(WeeklyPerformanceQueryUtil.get_revwd_slot_list,new Object[] {week,year },  new BeanPropertyRowMapper<>(
					SelectivityBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException();
		}
		return companyList;
	}
	
	@Override
	public Integer getSubslotTeus(String voyage,String subslot) throws CustomException {
		Integer teusCount = 0;
		try {
			teusCount = Integer.parseInt(jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.get_subslot_Teus, new Object[] {voyage,subslot}, String.class));

		} catch (Exception e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException();
		}
		return teusCount;
	}

	@Override
	public Integer getSubslotTeusByPol(String voyage,String subslot,String pol,String port_seq) throws CustomException {
		Integer teusCount = 0;
		try {
			teusCount = Integer.parseInt(jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.get_subslot_Teus_By_POL, new Object[] {voyage,subslot,pol,port_seq}, String.class));

		} catch (Exception e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException();
		}
		return teusCount;
	}
	
	@Override
	public Map getProvFrtInvAmt() throws CustomException {
		Map tmpProvAmt = new HashMap<String, String>();
		try{
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_PROV_AMT_FRT_INV, new Object[] {  });
			for (Map row : rows) {
				tmpProvAmt.put(row.get("voyage"), row.get("inv_amount"));
			}
//			tmpProvAmt = jdbcTemplate.queryForMap(WeeklyPerformanceQueryUtil.GET_PROV_AMT_FRT_INV, new Object[] {});
		}catch(Exception e){
			e.printStackTrace();
		}
		return tmpProvAmt;
	}
	
//	@Override
//	public Map getDirectionUtilization() throws CustomException {
//		Map tmpProvAmt = new HashMap<String, String>();
//		try{
//			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getDirectionUtilization, new Object[] {  });
//			for (Map row : rows) {
//				tmpProvAmt.put(row.get("voyage_id"), row.get("utilization"));
//			}
////			tmpProvAmt = jdbcTemplate.queryForMap(WeeklyPerformanceQueryUtil.GET_PROV_AMT_FRT_INV, new Object[] {});
//		}catch(Exception e){
//			e.printStackTrace();
//		}
//		return tmpProvAmt;
//	}
	
	@Override
	public Map getDirectionUtilization_leg_wise() throws CustomException {
		Map tmpProvAmt = new HashMap<String, String>();
		try{
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getDirectionUtilization, new Object[] {  });
			for (Map row : rows) {
				tmpProvAmt.put(row.get("voyage_id"), row.get("eb_utilization_per").toString() +"-"+ row.get("wb_utilization_per").toString()+"-"+row.get("nb_utilization_per").toString()+"-"+row.get("sb_utilization_per").toString() );
			}
//			tmpProvAmt = jdbcTemplate.queryForMap(WeeklyPerformanceQueryUtil.GET_PROV_AMT_FRT_INV, new Object[] {});
		}catch(Exception e){
			e.printStackTrace();
		}
		return tmpProvAmt;
	}
	
	@Override
	public Map getWgtDirectionUtilization_leg_wise() throws CustomException {
		Map tmpProvAmt = new HashMap<String, String>();
		try{
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.getWgtDirectionUtilization, new Object[] {  });
			for (Map row : rows) {
				tmpProvAmt.put(row.get("voyage_id"), row.get("eb_wgt_utilization_per").toString() +"-"+ row.get("wb_wgt_utilization_per").toString()+"-"+row.get("nb_wgt_utilization_per").toString()+"-"+row.get("sb_wgt_utilization_per").toString() );
			}
//			tmpProvAmt = jdbcTemplate.queryForMap(WeeklyPerformanceQueryUtil.GET_PROV_AMT_FRT_INV, new Object[] {});
		}catch(Exception e){
			e.printStackTrace();
		}
		return tmpProvAmt;
	}
	
	@Override
	public Map getProvFrtInvAmtPOLWise() throws CustomException {
		Map tmpProvAmt = new HashMap<String, String>();
		try{
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_PROV_AMT_FRT_INV_POL, new Object[] {  });
			for (Map row : rows) {
				tmpProvAmt.put(row.get("voyage"), row.get("inv_amount"));
			}
//			tmpProvAmt = jdbcTemplate.queryForMap(WeeklyPerformanceQueryUtil.GET_PROV_AMT_FRT_INV, new Object[] {});
		}catch(Exception e){
			e.printStackTrace();
		}
		return tmpProvAmt;
	}
	
	@Override
	public Map getProvFrtInvAmtLoadingNoWise() throws CustomException {
		Map tmpProvAmt = new HashMap<String, String>();
		try{
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_PROV_AMT_FRT_INV_LOADING_NO, new Object[] {  });
			for (Map row : rows) {
				tmpProvAmt.put(row.get("loading_no"), row.get("inv_amount"));
			}
//			tmpProvAmt = jdbcTemplate.queryForMap(WeeklyPerformanceQueryUtil.GET_PROV_AMT_FRT_INV, new Object[] {});
		}catch(Exception e){
			e.printStackTrace();
		}
		return tmpProvAmt;
	}
	
	@Override
	public HashMap<String, String> getFinalAmount(String blNo,List<Map<String, Object>> qty,String wrcondition)  {
		List<Map<String, Object>> list = new ArrayList<>();
		HashMap<String, String> tmpProvAmt = new HashMap<>();
		try{
			String tmp="0",provDescription="";
			System.out.println("wklprf 1 final amt start time =>"+CommonExcelUtils.getCurrentTimeStamp()+blNo);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_active_oneoff+ wrcondition, new Object[] {  blNo});
			tmpProvAmt = provamtTotal(qty,rows);
			for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
				if(!entry.getKey().equalsIgnoreCase("quotationNo")){
					tmp=entry.getKey();
				}
	        }
			if(  Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_active_oneoff+ wrcondition , new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
//			System.out.println("wklprf 2 final amt end time =>"+CommonExcelUtils.getCurrentTimeStamp()+blNo);
			if(  Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_active_ongoing+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(  Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_active_oneoff_wo_voyage+ wrcondition , new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
//			System.out.println("wklprf 4 final amt end time =>"+CommonExcelUtils.getCurrentTimeStamp()+blNo);
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_inactive_oneoff+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_active_ongoing_ISO+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
//			System.out.println("wklprf 7 final amt end time =>"+CommonExcelUtils.getCurrentTimeStamp()+blNo);
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_inactive_ongoing+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_inactive_ongoing_ISO+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
//			System.out.println("wklprf 8 final amt end time =>"+CommonExcelUtils.getCurrentTimeStamp()+blNo);
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_JV_1+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_JV_2 + wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_JV_3+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(  Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_JV_4+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(  Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_active_1+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if( Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_active_2+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(  Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_active_3+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(  Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_active_4+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(  Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_active_5+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(  Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_active_5+whereconditionqty(qty,1), new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(  Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_active_6+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(  Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_active_6+whereconditionqty(qty,1), new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(  Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_inactive_1+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(  Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_inactive_2+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(
					Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_inactive_3+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(  Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_inactive_4+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_inactive_5+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_inactive_5+whereconditionqty(qty,1), new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_inactive_6+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_inactive_6+whereconditionqty(qty,1), new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_POL_Country_active_6+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for ( String key : tmpProvAmt.keySet()) {
					if(!key.equalsIgnoreCase("quotationNo")){
						tmp =key;
//						provDescription=provDescription+"\n"+tmpProvAmt.get(key);					
					}
				}
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_POL_Country_inactive_7+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_WITOUT_Country_active_8+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_WITOUT_Country_active_9+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_WITOUT_Country_active_10+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_WITOUT_Country_active_11+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_WITOUT_Country_active_12+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_WITOUT_Country_active_13+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_WITOUT_Country_active_14+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_WITOUT_Country_active_15+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_WITOUT_POL_active_16+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_WITOUT_POL_active_16+whereconditionqty(qty,1), new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_WITOUT_POL_inactive_17+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_WITOUT_POL_inactive_17+whereconditionqty(qty,1), new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_WITOUT_POD_active_18+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_WITOUT_POD_active_18+whereconditionqty(qty,1), new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_WITOUT_POD_inactive_19+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_WITOUT_POD_inactive_19+whereconditionqty(qty,1), new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_pol_pod_Country_active_20+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_pol_pod_Country_inactive_21+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_pol_pod_Country_cust_category_active_22+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_pol_pod_Country_cust_category_inactive_23+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_pol_pod_Country_cust_category_active_24+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_pol_pod_Country_cust_category_inactive_24+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_pol_pod_Country_cust_category_active_25+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_pol_pod_Country_cust_category_inactive_25+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_pol_pod_Country_cust_category_active_26+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
			if(   Double.parseDouble(tmp)<=0 ){
				rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.bal_AMT_BY_approx_pol_pod_Country_cust_category_inactive_26+wrcondition, new Object[] {  blNo});
				tmpProvAmt = provamtTotal(qty,rows);
				for (Entry<String, String> entry : tmpProvAmt.entrySet()) {
					if(!entry.getKey().equalsIgnoreCase("quotationNo")){
						tmp=entry.getKey();
					}
		        }
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return tmpProvAmt;
	}
	
	@Override
	public List<Map<String,Object>> getProvDetailsBreakUp(String voyage)  {
		List<Map<String,Object>> tmpProvAmt = new ArrayList<>();
		try{
			 tmpProvAmt = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_PROV_DETAIL_DESCP, new Object[] { voyage });
		}catch(Exception e){
			e.printStackTrace();
		}
		return tmpProvAmt;
	}

//	@Override
//	public List<Map<String,Object>> getUtilizeDetailsBreakUp(String voyage)  {
//		List<Map<String,Object>> tmpProvAmt = new ArrayList<>();
//		try{
//			 tmpProvAmt = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_UTILIZE_DETAIL_DESCP, new Object[] { voyage });
//		}catch(Exception e){
//			e.printStackTrace();
//		}
//		return tmpProvAmt;
//	}
	
//	@Override
//	public List<Map<String,Object>> getWgtUtilizeDetailsBreakUp(String voyage)  {
//		List<Map<String,Object>> tmpProvAmt = new ArrayList<>();
//		try{
//			 tmpProvAmt = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_WGT_UTILIZE_DETAIL_DESCP, new Object[] { voyage });
//		}catch(Exception e){
//			e.printStackTrace();
//		}
//		return tmpProvAmt;
//	}
	
	@Override
	public List<Map<String,Object>> getutilizationBreakup(String voyage)  {
		List<Map<String,Object>> tmpProvAmt = new ArrayList<>();
		try{
//			List<Map<String, Object>> resultForVoyagerob = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.get_all_utilizationBreakup_rob_based, new Object[] {  });
			List<Map<String, Object>> resultForVoyagerob = new ArrayList<>();
			String[] voyageId = voyage.split(",");
			for (String passVoyage : voyageId) {
				List<Map<String, Object>> robvygdtls = resultForVoyagerob.stream().filter(fList -> {
	                 return ((String) fList.get("voyage_id")).equalsIgnoreCase(passVoyage);
	            }).collect(Collectors.toList());
				if(robvygdtls==null || robvygdtls.size()==0 ) {
					List<Map<String, Object>> resultForVoyage = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.get_all_utilizationBreakup, new Object[] { passVoyage,passVoyage,passVoyage });	
					tmpProvAmt.addAll(resultForVoyage);
				}else {
					tmpProvAmt.addAll(robvygdtls);
				}
			}
			
			}catch(Exception e){
			e.printStackTrace();
		}
		return tmpProvAmt;
	}
	
	@Override
	public Integer saveHeader(WeeklyPerformanceBean weeklyPerformanceBeanObj,UserDetail userDetails) {
		Integer hdrId = null;
		try{
			if(userDetails.getUserId().matches("E180|E402|E1134")){
				hdrId = jdbcTemplate.queryForInt(WeeklyPerformanceQueryUtil.WPR_REVIEW_INSERT_OPS, new Object[] { weeklyPerformanceBeanObj.getWeek(), weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getFromDate(),weeklyPerformanceBeanObj.getToDate(),userDetails.getUserId(),weeklyPerformanceBeanObj.getTpFlag() });
			}else if(userDetails.getUserId().matches("E046")){
				hdrId = jdbcTemplate.queryForInt(WeeklyPerformanceQueryUtil.WPR_REVIEW_INSERT_Final, new Object[] { weeklyPerformanceBeanObj.getWeek(), weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getFromDate(),weeklyPerformanceBeanObj.getToDate(),userDetails.getUserId(),weeklyPerformanceBeanObj.getTpFlag() });
			}else{
				hdrId = jdbcTemplate.queryForInt(WeeklyPerformanceQueryUtil.WPR_REVIEW_INSERT, new Object[] { weeklyPerformanceBeanObj.getWeek(), weeklyPerformanceBeanObj.getYear(),weeklyPerformanceBeanObj.getFromDate(),weeklyPerformanceBeanObj.getToDate(),userDetails.getUserId() ,weeklyPerformanceBeanObj.getTpFlag()});
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return hdrId;
	}

	@Override
	public Boolean saveDetail(List<WeeklyPerformanceBean> lWeeklyPerformanceBean, List<WeeklyPerformanceBean> tpWeeklyPerformanceBean, Integer hdrId,UserDetail userDetails) {
		Boolean scs = false;
		try{
			if(userDetails.getUserId().matches("E180|E402|E1134")){
				for(WeeklyPerformanceBean objWeeklyPerformances : lWeeklyPerformanceBean){
					objWeeklyPerformances.setReviewRemarksOps(getOpsRemarksFromLog(objWeeklyPerformances));
					jdbcTemplate.update(WeeklyPerformanceQueryUtil.WPR_REVIEW_INSERT_DETAIL_OPS, new Object[] { hdrId,objWeeklyPerformances.getSECTOR_ID(),objWeeklyPerformances.getVesselName(),objWeeklyPerformances.getVOYAGE_ID(),objWeeklyPerformances.getPORT_ROTATION(),objWeeklyPerformances.getPROFORMA(),objWeeklyPerformances.getPERFORMED(),objWeeklyPerformances.getTEUS(),objWeeklyPerformances.getRevenue(),objWeeklyPerformances.getCost(),objWeeklyPerformances.getProvisionalRevenue(),objWeeklyPerformances.getProvisionalCost(),objWeeklyPerformances.getTotalRevenue(),objWeeklyPerformances.getTotalCost(),objWeeklyPerformances.getProfitLoss(),"S",objWeeklyPerformances.getReviewRemarksOps(),objWeeklyPerformances.getPortSequence(),objWeeklyPerformances.getVesselOptr(),objWeeklyPerformances.getCompletionFlag(),objWeeklyPerformances.getCOMPLETION_DATE() });
				}
				for(WeeklyPerformanceBean objWeeklyPerformances : tpWeeklyPerformanceBean){
					objWeeklyPerformances.setReviewRemarksOps(getOpsRemarksFromLog(objWeeklyPerformances));
					jdbcTemplate.update(WeeklyPerformanceQueryUtil.WPR_REVIEW_INSERT_DETAIL_OPS, new Object[] { hdrId,objWeeklyPerformances.getSECTOR_ID(),objWeeklyPerformances.getVesselName(),objWeeklyPerformances.getVOYAGE_ID(),objWeeklyPerformances.getPORT_ROTATION(),objWeeklyPerformances.getPROFORMA(),objWeeklyPerformances.getPERFORMED(),objWeeklyPerformances.getTEUS(),objWeeklyPerformances.getRevenue(),objWeeklyPerformances.getCost(),objWeeklyPerformances.getProvisionalRevenue(),objWeeklyPerformances.getProvisionalCost(),objWeeklyPerformances.getTotalRevenue(),objWeeklyPerformances.getTotalCost(),objWeeklyPerformances.getProfitLoss(),"T",objWeeklyPerformances.getReviewRemarksOps(),objWeeklyPerformances.getPortSequence(),objWeeklyPerformances.getVesselOptr(),objWeeklyPerformances.getCompletionFlag(),objWeeklyPerformances.getCOMPLETION_DATE() });
				}
			}else if(userDetails.getUserId().matches("E046")){
				for(WeeklyPerformanceBean objWeeklyPerformances : lWeeklyPerformanceBean){
					objWeeklyPerformances.setReviewRemarksFinal(getFinalRemarksFromLog(objWeeklyPerformances));
					jdbcTemplate.update(WeeklyPerformanceQueryUtil.WPR_REVIEW_INSERT_DETAIL_FINAL, new Object[] { hdrId,objWeeklyPerformances.getSECTOR_ID(),objWeeklyPerformances.getVesselName(),objWeeklyPerformances.getVOYAGE_ID(),objWeeklyPerformances.getPORT_ROTATION(),objWeeklyPerformances.getPROFORMA(),objWeeklyPerformances.getPERFORMED(),objWeeklyPerformances.getTEUS(),objWeeklyPerformances.getRevenue(),objWeeklyPerformances.getCost(),objWeeklyPerformances.getProvisionalRevenue(),objWeeklyPerformances.getProvisionalCost(),objWeeklyPerformances.getTotalRevenue(),objWeeklyPerformances.getTotalCost(),objWeeklyPerformances.getProfitLoss(),"S",objWeeklyPerformances.getReviewRemarksFinal(),objWeeklyPerformances.getPortSequence(),objWeeklyPerformances.getVesselOptr(),objWeeklyPerformances.getCompletionFlag(),objWeeklyPerformances.getCOMPLETION_DATE() });
				}
				for(WeeklyPerformanceBean objWeeklyPerformances : tpWeeklyPerformanceBean){
					objWeeklyPerformances.setReviewRemarksFinal(getFinalRemarksFromLog(objWeeklyPerformances));
					jdbcTemplate.update(WeeklyPerformanceQueryUtil.WPR_REVIEW_INSERT_DETAIL_FINAL, new Object[] { hdrId,objWeeklyPerformances.getSECTOR_ID(),objWeeklyPerformances.getVesselName(),objWeeklyPerformances.getVOYAGE_ID(),objWeeklyPerformances.getPORT_ROTATION(),objWeeklyPerformances.getPROFORMA(),objWeeklyPerformances.getPERFORMED(),objWeeklyPerformances.getTEUS(),objWeeklyPerformances.getRevenue(),objWeeklyPerformances.getCost(),objWeeklyPerformances.getProvisionalRevenue(),objWeeklyPerformances.getProvisionalCost(),objWeeklyPerformances.getTotalRevenue(),objWeeklyPerformances.getTotalCost(),objWeeklyPerformances.getProfitLoss(),"T",objWeeklyPerformances.getReviewRemarksFinal(),objWeeklyPerformances.getPortSequence(),objWeeklyPerformances.getVesselOptr(),objWeeklyPerformances.getCompletionFlag(),objWeeklyPerformances.getCOMPLETION_DATE() });
				}
			}else{
				for(WeeklyPerformanceBean objWeeklyPerformances : lWeeklyPerformanceBean){
					objWeeklyPerformances.setReviewRemarks(getFinanceRemarksFromLog(objWeeklyPerformances));
					jdbcTemplate.update(WeeklyPerformanceQueryUtil.WPR_REVIEW_INSERT_DETAIL, new Object[] { hdrId,objWeeklyPerformances.getSECTOR_ID(),objWeeklyPerformances.getVesselName(),objWeeklyPerformances.getVOYAGE_ID(),objWeeklyPerformances.getPORT_ROTATION(),objWeeklyPerformances.getPROFORMA(),objWeeklyPerformances.getPERFORMED(),objWeeklyPerformances.getTEUS(),objWeeklyPerformances.getRevenue(),objWeeklyPerformances.getCost(),objWeeklyPerformances.getProvisionalRevenue(),objWeeklyPerformances.getProvisionalCost(),objWeeklyPerformances.getTotalRevenue(),objWeeklyPerformances.getTotalCost(),objWeeklyPerformances.getProfitLoss(),"S",objWeeklyPerformances.getReviewRemarks(),objWeeklyPerformances.getPortSequence(),objWeeklyPerformances.getVesselOptr(),objWeeklyPerformances.getCompletionFlag(),objWeeklyPerformances.getCOMPLETION_DATE() });
				}
				for(WeeklyPerformanceBean objWeeklyPerformances : tpWeeklyPerformanceBean){
					objWeeklyPerformances.setReviewRemarks(getFinanceRemarksFromLog(objWeeklyPerformances));
					jdbcTemplate.update(WeeklyPerformanceQueryUtil.WPR_REVIEW_INSERT_DETAIL, new Object[] { hdrId,objWeeklyPerformances.getSECTOR_ID(),objWeeklyPerformances.getVesselName(),objWeeklyPerformances.getVOYAGE_ID(),objWeeklyPerformances.getPORT_ROTATION(),objWeeklyPerformances.getPROFORMA(),objWeeklyPerformances.getPERFORMED(),objWeeklyPerformances.getTEUS(),objWeeklyPerformances.getRevenue(),objWeeklyPerformances.getCost(),objWeeklyPerformances.getProvisionalRevenue(),objWeeklyPerformances.getProvisionalCost(),objWeeklyPerformances.getTotalRevenue(),objWeeklyPerformances.getTotalCost(),objWeeklyPerformances.getProfitLoss(),"T",objWeeklyPerformances.getReviewRemarks(),objWeeklyPerformances.getPortSequence(),objWeeklyPerformances.getVesselOptr(),objWeeklyPerformances.getCompletionFlag(),objWeeklyPerformances.getCOMPLETION_DATE() });
				}
			}
			
			scs = true;
		}catch(Exception e){
			e.printStackTrace();
		}
		return scs;
	}

	@Override
	public Boolean saveTeusSubslot(List<SelectivityBean> obSubSlotList,List<WeeklyPerformanceBean> lWeeklyPerformanceBean, List<WeeklyPerformanceBean> tpWeeklyPerformanceBean, Integer hdrId, String obVoyList, Integer hdrId2,UserDetail userDetails,String tpFlag) {
		Boolean scs = false;
		try {
			// /////////for subslot saving///////////
			for (SelectivityBean sbslt : obSubSlotList) {
				jdbcTemplate.update(WeeklyPerformanceQueryUtil.WPR_REVIEW_INSERT_SUBSLOT, new Object[] { hdrId, sbslt.getId() });
			}

			// ///////////for teus saving//////////
			String[] voyageList = obVoyList.split(",");
			for (WeeklyPerformanceBean objWeeklyPerformances : lWeeklyPerformanceBean) {
				for (SelectivityBean sbslt : obSubSlotList) {
					int teusCount = Integer.parseInt(jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.get_subslot_Teus, new Object[] { objWeeklyPerformances.getVOYAGE_ID(),
							sbslt.getId() }, String.class));
					jdbcTemplate.update(WeeklyPerformanceQueryUtil.WPR_REVIEW_INSERT_TEUS, new Object[] { hdrId, hdrId, sbslt.getId(), objWeeklyPerformances.getVOYAGE_ID(),
							teusCount });
				}
			}

			if (tpFlag.equalsIgnoreCase("P")) {
				for (WeeklyPerformanceBean objWeeklyPerformances : tpWeeklyPerformanceBean) {
					for (SelectivityBean sbslt : obSubSlotList) {
						int teusCount = Integer.parseInt(jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.get_subslot_Teus_By_POL, new Object[] { objWeeklyPerformances.getVOYAGE_ID(), sbslt.getId(), objWeeklyPerformances.getPORT_ROTATION(),objWeeklyPerformances.getPortSequence() }, String.class));
						jdbcTemplate.update(WeeklyPerformanceQueryUtil.WPR_REVIEW_INSERT_TEUS, new Object[] { hdrId, hdrId, sbslt.getId(),objWeeklyPerformances.getVOYAGE_ID() + "-" + objWeeklyPerformances.getPORT_ROTATION() + "-" + objWeeklyPerformances.getPortSequence(), teusCount });
					}
				}
			}
			else   {
				for (WeeklyPerformanceBean objWeeklyPerformances : tpWeeklyPerformanceBean) {
					for (SelectivityBean sbslt : obSubSlotList) {
						int teusCount = Integer.parseInt(jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.get_subslot_Teus,new Object[] { objWeeklyPerformances.getVOYAGE_ID(), sbslt.getId() }, String.class));
						jdbcTemplate.update(WeeklyPerformanceQueryUtil.WPR_REVIEW_INSERT_TEUS, new Object[] { hdrId, hdrId, sbslt.getId(), objWeeklyPerformances.getVOYAGE_ID(), teusCount });
					}
				}
			}
			
			scs = true;
		}catch(Exception e){
			e.printStackTrace();
		}
		return scs;
	}

	@Override
	public WeeklyPerformanceResultBean getCheckReviewed(String year, String week) {
		WeeklyPerformanceResultBean rsBean = new WeeklyPerformanceResultBean();
		String message = "";
		try{
			int count = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.checkReviewed, new Object[] { year,week }, Integer.class);
			if(count>0){
				String tpFlag = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.getReviewedFlag, new Object[] { year,week }, String.class);
				rsBean.setTpFlag(tpFlag);
				rsBean.setIsReviewed(true);
				count = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_FINANCE_CHECK, new Object[] { year,week }, Integer.class);
				if(count>0){
					message = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_FINANCE_MSG, new Object[] { year,week }, String.class);
					rsBean.setFinReviewSaved(true);
				}else{
					rsBean.setFinReviewSaved(false);
				}
				count = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_OPS_CHECK, new Object[] { year,week }, Integer.class);
				if(count>0){
					message =message+"\n"+ jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_OPS_MSG, new Object[] { year,week }, String.class);
					rsBean.setOpsReviewSaved(true);
				}else{
					rsBean.setOpsReviewSaved(false);
				}
				count = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_FINAL_CHECK, new Object[] { year,week }, Integer.class);
				if(count>0){
					message =message+"\n"+ jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_FINAL_MSG, new Object[] { year,week }, String.class);
					rsBean.setFinalReviewSaved(true);
				}else{
					rsBean.setFinalReviewSaved(false);
				}
				rsBean.setMessage(message);
			}else{
				rsBean.setIsReviewed(false);
				rsBean.setFinReviewSaved(false);
				rsBean.setOpsReviewSaved(false);
				rsBean.setFinalReviewSaved(false);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsBean;
	}
	
	@Override
	public WeeklyPerformanceResultBean getWeeklyPerformanceReviewedList(WeeklyPerformanceBean weeklyPerformanceBeanObj) {
		List<WeeklyPerformanceBean> objWeeklyPerformance1 = new ArrayList<>();
		List<WeeklyPerformanceBean> objWeeklyPerformanceTP = new ArrayList<>();
		WeeklyPerformanceResultBean wprResultBean=new WeeklyPerformanceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		StringBuffer wrCondition = new StringBuffer();
		if(userDetails.getCompanyCode().equals("C0028")){
			if (userDetails.getUserId().equalsIgnoreCase("E730")) {
				wrCondition.append(" and ( (voyage in(select voyage_id  From voyage where  mktg_flag like '%SIN%') ) or (sector in( 'CIX','GALEX','CSC','SGS','ADHOC-SPICT')) ) "); 
			} else {
				wrCondition.append(" and ( (voyage in(select voyage_id  From voyage where  mktg_flag like '%SIN%') ) or (sector in( 'CIX','GALEX','CSC')) ) "); 
			}
		}
		try {
			if(weeklyPerformanceBeanObj.getType()==null || weeklyPerformanceBeanObj.getType().equals("A") || weeklyPerformanceBeanObj.getType().equals("S")){
				objWeeklyPerformance1 = jdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_OWN_VOYAGE_RVW_LIST+wrCondition.toString()+" order by wpr_review_hdr_id",new Object[] {weeklyPerformanceBeanObj.getWeek(),weeklyPerformanceBeanObj.getYear() },  new BeanPropertyRowMapper<>(
						WeeklyPerformanceBean.class));
			}
			if(weeklyPerformanceBeanObj.getType()==null || weeklyPerformanceBeanObj.getType().equals("A") || weeklyPerformanceBeanObj.getType().equals("T")){
				objWeeklyPerformanceTP = jdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_THIRD_VOYAGE_RVW_LIST+wrCondition.toString()+" order by wpr_review_hdr_id",new Object[] {weeklyPerformanceBeanObj.getWeek(),weeklyPerformanceBeanObj.getYear() },  new BeanPropertyRowMapper<>(
						WeeklyPerformanceBean.class));
			}
			
			wprResultBean.setlWeeklyPerformanceBean(objWeeklyPerformance1);
			wprResultBean.setTpWeeklyPerformanceBean(objWeeklyPerformanceTP);
		}catch(Exception e){
			e.printStackTrace();
		}
		return wprResultBean;
	}

	@Override
	public Integer getReviewedSubslotTeus(String voyage_ID, String id, String week, String year) {
		Integer teus = 0;
		try{
			teus = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.get_reviewed_subslot_Teus, new Object[] {voyage_ID,id, week,year }, Integer.class);
		}catch(Exception e){
			e.printStackTrace();
			teus=0;
		}
		return teus;
	}
	
	
	@Override
	public Integer getReviewedSubslotTeusPendingWpr(String voyage_ID, String id, String week, String year) {
		Integer teus = 0;
		try{
			teus = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.GET_PENDING_WPR_SUBSLOT_TEUS, new Object[] {year,year,week,week,voyage_ID,id}, Integer.class);
		}catch(Exception e){
			e.printStackTrace();
			teus=0;
		}
		return teus;
	}

	@Override
	public Integer updateHeader(WeeklyPerformanceBean weeklyPerformanceBeanObj, UserDetail userDetails) {
		Integer hdrId = null;
		try{
			if(userDetails.getUserId().matches("E180|E402|E1134")){
				hdrId = jdbcTemplate.queryForInt("update wpr_review_hdr set ops_approved_by  ='"+userDetails.getUserId()+"', ops_approved_on  =now() where week_no='"+weeklyPerformanceBeanObj.getWeek()+"' and year='"+weeklyPerformanceBeanObj.getYear()+"' returning wpr_review_hdr_id", new Object[] {  });
			}else if(userDetails.getUserId().matches("E046")){
				hdrId = jdbcTemplate.queryForInt("update wpr_review_hdr set final_approved_by  ='"+userDetails.getUserId()+"', final_approved_on  =now() where week_no='"+weeklyPerformanceBeanObj.getWeek()+"' and year='"+weeklyPerformanceBeanObj.getYear()+"' returning wpr_review_hdr_id", new Object[] {  });
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return hdrId;
	}

	@Override
	public Boolean updateDetail(List<WeeklyPerformanceBean> lWeeklyPerformanceBean, List<WeeklyPerformanceBean> tpWeeklyPerformanceBean, Integer hdrId, UserDetail userDetails) {
		Boolean scs = false;
		try{
			if(userDetails.getUserId().matches("E180|E402|E1134")){
				for(WeeklyPerformanceBean objWeeklyPerformances : lWeeklyPerformanceBean){
					jdbcTemplate.update(WeeklyPerformanceQueryUtil.WPR_REVIEW_UPDATE_DETAIL_OPS, new Object[] { objWeeklyPerformances.getProvisionalRevenue(),objWeeklyPerformances.getProvisionalCost(),objWeeklyPerformances.getTotalRevenue(),objWeeklyPerformances.getTotalCost(),objWeeklyPerformances.getProfitLoss(),objWeeklyPerformances.getReviewRemarksOps(),objWeeklyPerformances.getWprDtlId() });
				}
				for(WeeklyPerformanceBean objWeeklyPerformances : tpWeeklyPerformanceBean){
					jdbcTemplate.update(WeeklyPerformanceQueryUtil.WPR_REVIEW_UPDATE_DETAIL_OPS, new Object[] { objWeeklyPerformances.getProvisionalRevenue(),objWeeklyPerformances.getProvisionalCost(),objWeeklyPerformances.getTotalRevenue(),objWeeklyPerformances.getTotalCost(),objWeeklyPerformances.getProfitLoss(),objWeeklyPerformances.getReviewRemarksOps(),objWeeklyPerformances.getWprDtlId() });
				}
			}else if(userDetails.getUserId().matches("E046")){
				for(WeeklyPerformanceBean objWeeklyPerformances : lWeeklyPerformanceBean){
					jdbcTemplate.update(WeeklyPerformanceQueryUtil.WPR_REVIEW_UPDATE_DETAIL_FINAL, new Object[] { objWeeklyPerformances.getProvisionalRevenue(),objWeeklyPerformances.getProvisionalCost(),objWeeklyPerformances.getTotalRevenue(),objWeeklyPerformances.getTotalCost(),objWeeklyPerformances.getProfitLoss(),objWeeklyPerformances.getReviewRemarksFinal(),objWeeklyPerformances.getWprDtlId() });
				}
				for(WeeklyPerformanceBean objWeeklyPerformances : tpWeeklyPerformanceBean){
					jdbcTemplate.update(WeeklyPerformanceQueryUtil.WPR_REVIEW_UPDATE_DETAIL_FINAL, new Object[] { objWeeklyPerformances.getProvisionalRevenue(),objWeeklyPerformances.getProvisionalCost(),objWeeklyPerformances.getTotalRevenue(),objWeeklyPerformances.getTotalCost(),objWeeklyPerformances.getProfitLoss(),objWeeklyPerformances.getReviewRemarksFinal(),objWeeklyPerformances.getWprDtlId() });
				}
			}else{
				for(WeeklyPerformanceBean objWeeklyPerformances : lWeeklyPerformanceBean){
					jdbcTemplate.update(WeeklyPerformanceQueryUtil.WPR_REVIEW_UPDATE_DETAIL, new Object[] { objWeeklyPerformances.getProvisionalRevenue(),objWeeklyPerformances.getProvisionalCost(),objWeeklyPerformances.getTotalRevenue(),objWeeklyPerformances.getTotalCost(),objWeeklyPerformances.getProfitLoss(),objWeeklyPerformances.getReviewRemarks(),objWeeklyPerformances.getWprDtlId() });
				}
				for(WeeklyPerformanceBean objWeeklyPerformances : tpWeeklyPerformanceBean){
					jdbcTemplate.update(WeeklyPerformanceQueryUtil.WPR_REVIEW_UPDATE_DETAIL, new Object[] { objWeeklyPerformances.getProvisionalRevenue(),objWeeklyPerformances.getProvisionalCost(),objWeeklyPerformances.getTotalRevenue(),objWeeklyPerformances.getTotalCost(),objWeeklyPerformances.getProfitLoss(),objWeeklyPerformances.getReviewRemarks(),objWeeklyPerformances.getWprDtlId() });
				}
			}
			scs = true;
		}catch(Exception e){
			e.printStackTrace();
		}
		return scs;
	}
	
	public HashMap<String, String> provamtTotal(List<Map<String, Object>> qty,List<Map<String, Object>> rate){
		String amt ="0",provDescription="",quotationNo="";
		int M20=0,M40=0, M45=0, D20=0,D40=0,D45=0,R20=0,R40=0,RI20=0,RI40=0,DI20=0,DI40=0,MI20=0,MI40=0,OOG20=0,OOG40=0,FLEXI_20=0,FLEXI_40=0,IMCO_20=0,IMCO_40=0,OOG_SLOT_LOSS=0;
		try{
		for (Map<String, Object> row : qty) {
			M20 = Integer.parseInt(row.get("M20").toString());
			M40 = Integer.parseInt(row.get("M40").toString());
			M45 = Integer.parseInt(row.get("M45").toString());

			D20 = Integer.parseInt(row.get("D20").toString());
			D40 = Integer.parseInt(row.get("D40").toString());
			D45 = Integer.parseInt(row.get("D45").toString());
			
			R20 = Integer.parseInt(row.get("R20").toString());
			R40 = Integer.parseInt(row.get("R40").toString());
			
			RI20 = Integer.parseInt(row.get("RI20").toString());
			RI40 = Integer.parseInt(row.get("RI40").toString());
			
			MI20 = Integer.parseInt(row.get("MI20").toString());
			MI40 = Integer.parseInt(row.get("MI40").toString());
			
			DI20 = Integer.parseInt(row.get("DI20").toString());
			DI40 = Integer.parseInt(row.get("DI40").toString());
			
			OOG20 = Integer.parseInt(row.get("OOG20").toString());
			OOG40 = Integer.parseInt(row.get("OOG40").toString());
			
			FLEXI_20 = Integer.parseInt(row.get("FLEXI_20").toString());
			FLEXI_40 = Integer.parseInt(row.get("FLEXI_40").toString());
			
			IMCO_20 = Integer.parseInt(row.get("IMCO_20").toString());
			IMCO_40 = Integer.parseInt(row.get("IMCO_40").toString());
	}
		Double qm20=0.0,qm40=0.0,qm45=0.0,qd20=0.0,qd40=0.0,qd45=0.0,qr20=0.0,qr40=0.0,qimcom20=0.0,qimcom40=0.0,qimcod20=0.0,qimcod40=0.0,
				qflexig20=0.0,qflexig40=0.0,qewrim20=0.0,qewrim40=0.0,qewrim45=0.0,qewrid20=0.0,qewrid40=0.0,qewrid45=0.0,
				qbafm20=0.0,qbafm40=0.0,qbafm45=0.0,qbafd20=0.0,qbafd40=0.0,qbafd45=0.0;

		for (Map<String, Object> row : rate) {
			qm20 = Double.parseDouble(row.get("qm20").toString())>0?Double.parseDouble(row.get("qm20").toString()) :0;
			qm40 = Double.parseDouble(row.get("qm40").toString())>0?Double.parseDouble(row.get("qm40").toString()) :0;
			qm45 =  Double.parseDouble(row.get("qm45").toString())>0?Double.parseDouble(row.get("qm45").toString()) :0;

			qd20 =  Double.parseDouble(row.get("qd20").toString())>0?Double.parseDouble(row.get("qd20").toString()) :0;
			qd40 =  Double.parseDouble(row.get("qd40").toString())>0?Double.parseDouble(row.get("qd40").toString()) :0;
			qd45 =  Double.parseDouble(row.get("qd45").toString())>0?Double.parseDouble(row.get("qd45").toString()) :0;
			
			qr20 = Double.parseDouble(row.get("qr20").toString())>0?Double.parseDouble(row.get("qr20").toString()) :0;
			qr40 = Double.parseDouble(row.get("qr40").toString())>0?Double.parseDouble(row.get("qr40").toString()) :0;
			
			qimcom20 = Double.parseDouble(row.get("qimcom20").toString())>0?Double.parseDouble(row.get("qimcom20").toString()) :0;
			qimcom40 = Double.parseDouble(row.get("qimcom40").toString())>0?Double.parseDouble(row.get("qimcom40").toString()) :0;
			
			qimcod20 = Double.parseDouble(row.get("qimcod20").toString())>0?Double.parseDouble(row.get("qimcod20").toString()) :0;
			qimcod40 = Double.parseDouble(row.get("qimcod40").toString())>0?Double.parseDouble(row.get("qimcod40").toString()) :0;
		
			qflexig20 = Double.parseDouble(row.get("qflexig20").toString())>0?Double.parseDouble(row.get("qflexig20").toString()) :0;
			qflexig40 = Double.parseDouble(row.get("qflexig40").toString())>0?Double.parseDouble(row.get("qflexig40").toString()) :0;
			
			qewrim20 = Double.parseDouble(row.get("qewrim20").toString())>0?Double.parseDouble(row.get("qewrim20").toString()) :0;
			qewrim40 = Double.parseDouble(row.get("qewrim40").toString())>0?Double.parseDouble(row.get("qewrim40").toString()) :0;
			qewrim45 =  Double.parseDouble(row.get("qewrim45").toString())>0?Double.parseDouble(row.get("qewrim45").toString()) :0;

			qewrid20 =  Double.parseDouble(row.get("qewrid20").toString())>0?Double.parseDouble(row.get("qewrid20").toString()) :0;
			qewrid40 =  Double.parseDouble(row.get("qewrid40").toString())>0?Double.parseDouble(row.get("qewrid40").toString()) :0;
			qewrid45 =  Double.parseDouble(row.get("qewrid45").toString())>0?Double.parseDouble(row.get("qewrid45").toString()) :0;
			
			qbafm20 = Double.parseDouble(row.get("qbafm20").toString())>0?Double.parseDouble(row.get("qbafm20").toString()) :0;
			qbafm40 = Double.parseDouble(row.get("qbafm40").toString())>0?Double.parseDouble(row.get("qbafm40").toString()) :0;
			qbafm45 =  Double.parseDouble(row.get("qbafm45").toString())>0?Double.parseDouble(row.get("qbafm45").toString()) :0;

			qbafd20 =  Double.parseDouble(row.get("qbafd20").toString())>0?Double.parseDouble(row.get("qbafd20").toString()) :0;
			qbafd40 =  Double.parseDouble(row.get("qbafd40").toString())>0?Double.parseDouble(row.get("qbafd40").toString()) :0;
			qbafd45 =  Double.parseDouble(row.get("qbafd45").toString())>0?Double.parseDouble(row.get("qbafd45").toString()) :0;
			quotationNo =  row.get("quotationNo").toString();
	}
		provDescription = "\n Generic";
		Double total = (M20*qm20)+(M40*qm40)+(M45*qm45)+(D20*qd20)+(D40*qd40)+(D45*qd45)+(FLEXI_20*qd20)+(FLEXI_40*qd40)+((R20+RI20+OOG20)*qd20)+((R40+RI40+OOG40)*qd40)+
				////Reefer
				((R20+RI20)*qr20)+((R40+RI40)*qr40)+
				///// imco/////
				(MI20*qimcom20)+(MI40*qimcom40)+((DI20+IMCO_20)*qimcod20)+((DI40+IMCO_40)*qimcod40)+
			////Flexi general
				(FLEXI_40*qflexig40)+(FLEXI_20*qflexig20)+
			///EWRI
				(M20*qewrim20)+(M40*qewrim40)+(M45*qewrim45)+((D20+FLEXI_20+OOG20+R20+RI20)*qewrid20)+((D40+FLEXI_40+OOG40+R40+RI40)*qewrid40)+(D45*qewrid45)+
			////BAF
				 (M20*qbafm20)+(M40*qbafm40)+(M45*qbafm45)+((D20+FLEXI_20+OOG20+R20+RI20)*qbafd20)+((D40+FLEXI_40+OOG40+R40+RI40)*qbafd40)+(D45*qbafd45);
		provDescription = provDescription+ "\n"+M20+"X"+qm20+"="+(M20*qm20);
		provDescription = provDescription+ "\n"+M40+"X"+qm40+"="+(M40*qm40);
		provDescription = provDescription+ "\n"+M45+"X"+qm45+"="+(M45*qm45);
		provDescription = provDescription+ "\n"+D20+"X"+qd20+"="+(D20*qd20);
		provDescription = provDescription+ "\n"+D40+"X"+qd40+"="+(D40*qd40);
		provDescription = provDescription+ "\n"+D45+"X"+qd45+"="+(D45*qd45);
		provDescription = provDescription+ "\n"+OOG20+"X"+qd20+"="+(OOG20*qd20);
		provDescription = provDescription+ "\n"+OOG40+"X"+qd40+"="+(OOG40*qd40);
		provDescription = provDescription+ "\n"+FLEXI_20+"X"+qd20+"="+(FLEXI_20*qd20);
		provDescription = provDescription+ "\n"+FLEXI_40+"X"+qd40+"="+(FLEXI_40*qd40);
		provDescription = provDescription+ "\n"+(R20+RI20)+"X"+qd20+"="+((R20+RI20)*qd20);
		provDescription = provDescription+ "\n"+(R40+RI40)+"X"+qd40+"="+((R40+RI40)*qd40);
		provDescription = provDescription+ "\n"+(R20+RI20)+"X"+qr20+"="+((R20+RI20)*qr20);
		provDescription = provDescription+ "\n"+(R40+RI40)+"X"+qr40+"="+((R40+RI40)*qr40);
		provDescription = provDescription+ "\n"+FLEXI_20+"X"+qflexig20+"="+(FLEXI_20*qflexig20);
		provDescription = provDescription+ "\n"+FLEXI_40+"X"+qflexig40+"="+(FLEXI_40*qflexig40);
		provDescription = provDescription+ "\n"+FLEXI_40+"X"+qflexig40+"="+(FLEXI_40*qflexig40);
		provDescription = provDescription+ "\n  charges ="+(MI20*qimcom20)+(MI40*qimcom40)+((DI20+IMCO_20)*qimcod20)+((DI40+IMCO_40)*qimcod40);
		provDescription = provDescription+ "\n Total = "+total;
		amt = total+"";
		
		String missDet="";
		if(MI20>0 && qimcom20<=0 && qimcom20!=-1 && qimcom20!=-999 ) {
			missDet = missDet+ "EMPTY IMCO 20 Charges missing!\n";
		}
		if(MI40>0 && qimcom40<=0 && qimcom40!=-1 && qimcom40!=-999 ) {
			missDet = missDet+ "EMPTY IMCO 40 Charges missing!\n";
		}
		if((DI20>0||IMCO_20>0) && qimcod20<=0 && qimcod20!=-1 && qimcod20!=-999 ) {
			missDet = missDet+ "LADEN IMCO 20 Charges missing!\n";
		}
		if((DI40>0||IMCO_40>0) && qimcod20<=0 && qimcod20!=-1 && qimcod20!=-999 ) {
			missDet = missDet+ "LADEN IMCO 40 Charges missing!\n";
		}
		if(FLEXI_20>0 && qflexig20<=0 && qflexig20!=-1 && qflexig20!=-999 ) {
			missDet = missDet+ "FLEXI 20 Charges missing!\n";
		}
		if(FLEXI_40>0 && qflexig40<=0 && qflexig40!=-1 && qflexig40!=-999 ) {
			missDet = missDet+ "FLEXI 40 Charges missing!\n";
		}
		if(!missDet.isEmpty()) {
			provDescription = provDescription+ " \n MISSING= "+missDet;
		}
		
		}catch(Exception e){
			e.printStackTrace();
		}
		HashMap mapObjfinal = new HashMap();
		mapObjfinal.put(amt+"", provDescription);
		mapObjfinal.put("quotationNo", quotationNo);
		return mapObjfinal;
	}
	
	public String getOpsRemarksFromLog(WeeklyPerformanceBean obj){
		String remarks = "";
		try{
			if( (obj.getChangeRevComment()!=null && !obj.getChangeRevComment().isEmpty()) || (obj.getChangeCostComment()!=null && !obj.getChangeCostComment().isEmpty()) ){
				remarks = obj.getReviewRemarksOps()+"\n"+obj.getChangeRevComment()+" changed as "+obj.getProvisionalRevenue()+"\n"+obj.getChangeCostComment()+" changed as "+obj.getProvisionalCost();
			}else{
				remarks = obj.getReviewRemarksOps();
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return remarks;
	}
	
	public String getFinalRemarksFromLog(WeeklyPerformanceBean obj){
		String remarks = "";
		try{
			if( (obj.getChangeRevComment()!=null && !obj.getChangeRevComment().isEmpty()) || (obj.getChangeCostComment()!=null && !obj.getChangeCostComment().isEmpty()) ){
			remarks = obj.getReviewRemarksFinal()+"\n"+obj.getChangeRevComment()+" changed as "+obj.getProvisionalRevenue()+"\n"+obj.getChangeCostComment()+" changed as "+obj.getProvisionalCost();
			}else{
				remarks = obj.getReviewRemarksFinal();
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return remarks;
	}
	
	public String getFinanceRemarksFromLog(WeeklyPerformanceBean obj){
		String remarks = "";
		try{
			if( (obj.getChangeRevComment()!=null && !obj.getChangeRevComment().isEmpty()) || (obj.getChangeCostComment()!=null && !obj.getChangeCostComment().isEmpty()) ){
				remarks = obj.getReviewRemarks()+"\n"+obj.getChangeRevComment()+" changed as "+obj.getProvisionalRevenue()+"\n"+obj.getChangeCostComment()+" changed as "+obj.getProvisionalCost();
			}else{
				remarks = obj.getReviewRemarksFinal();
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return remarks;
	}

	@Override
	public List<WeeklyPerformanceBean> getIWSWPRData(String week, String year) {
		List<WeeklyPerformanceBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_PAP_WPR_DATA , new Object[] {year,week },
					new BeanPropertyRowMapper<>(WeeklyPerformanceBean.class));
		}catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	public String whereconditionqty(List<Map<String, Object>> qty, int type ){
		String wrcondition =" order by quot_valid_till desc  ";
		if(type==1) {
			wrcondition =" order by true ";
		}
		int M20=0,M40=0, M45=0, D20=0,D40=0,D45=0,R20=0,R40=0,DI20=0,DI40=0,MI20=0,MI40=0,OOG20=0,OOG40=0,FLEXI_20=0,FLEXI_40=0,IMCO_20=0,IMCO_40=0,OOG_SLOT_LOSS=0;
		try{
		for (Map<String, Object> row : qty) {
			M20 = Integer.parseInt(row.get("M20").toString());
			M40 = Integer.parseInt(row.get("M40").toString());
			M45 = Integer.parseInt(row.get("M45").toString());

			D20 = Integer.parseInt(row.get("D20").toString());
			D40 = Integer.parseInt(row.get("D40").toString());
			D45 = Integer.parseInt(row.get("D45").toString());
			
			R20 = Integer.parseInt(row.get("R20").toString());
			R40 = Integer.parseInt(row.get("R40").toString());
			
			MI20 = Integer.parseInt(row.get("MI20").toString());
			MI40 = Integer.parseInt(row.get("MI40").toString());
			
			DI20 = Integer.parseInt(row.get("DI20").toString());
			DI40 = Integer.parseInt(row.get("DI40").toString());
			
			OOG20 = Integer.parseInt(row.get("OOG20").toString());
			OOG40 = Integer.parseInt(row.get("OOG40").toString());
			
			FLEXI_20 = Integer.parseInt(row.get("FLEXI_20").toString());
			FLEXI_40 = Integer.parseInt(row.get("FLEXI_40").toString());
			
			IMCO_20 = Integer.parseInt(row.get("IMCO_20").toString());
			IMCO_40 = Integer.parseInt(row.get("IMCO_40").toString());
	}
		if( (D20+D40+D45)>0 && (R20+R40)>0 ) {
			if(D20>D40 && D20>R20) {
				wrcondition = wrcondition+" ,qd20 desc,qd40 desc ,qr20 desc ";
			}else if(D40>D20 && D40>R40) {
				wrcondition = wrcondition+" ,qd40 desc,qd20 desc ,qr20 desc ";
			}else  {
				if(R40 >0){
					wrcondition = wrcondition+" ,qr40 desc  ";
				}
				if(R20 >0){
					wrcondition = wrcondition+" ,qr20 desc ";
				}if(D40+D45 >0){
					wrcondition = wrcondition+" ,qd40 desc,qd45 desc  ";
				}
				if(D20 >0){
					wrcondition = wrcondition+" ,qd20 desc  ";
				}
				if(M40+M45 >0){
					wrcondition = wrcondition+" ,qm40 desc,qm45 desc ";
				}if(M20 >0){
					wrcondition = wrcondition+" ,qm20 desc ";
				}
			}
		}else {
			if(R40 >0){
				wrcondition = wrcondition+" ,qr40 desc  ";
			}
			if(R20 >0){
				wrcondition = wrcondition+" ,qr20 desc ";
			}if(D40+D45 >0){
				wrcondition = wrcondition+" ,qd40 desc,qd45 desc  ";
			}
			if(D20 >0){
				wrcondition = wrcondition+" ,qd20 desc  ";
			}
			if(M40+M45 >0){
				wrcondition = wrcondition+" ,qm40 desc,qm45 desc ";
			}if(M20 >0){
				wrcondition = wrcondition+" ,qm20 desc ";
			}
		}
		
		}catch(Exception e){
			e.printStackTrace();
		}
		return wrcondition+" limit 1 ";
	}
	
	@Override
	public boolean closeWprIfUnlocked(String voyageId) {

		boolean isUnlocked = false;
		
		try {

			boolean isVoyageUnlocked = checkWPRUnlocked(voyageId);
			if (isVoyageUnlocked) {
	
				Integer pendingWprId = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.getpendingid,
						new Object[] { voyageId }, Integer.class);
				ActualVoyageHdrBean objBean = new ActualVoyageHdrBean();
				objBean.setWprid(pendingWprId);
				objBean.setMethod("Lock");
	
				actualVoyageDao.saveUnlockRemPendingWPR(objBean);
				isUnlocked = true;
			}
		
		} catch(Exception e) {
			e.printStackTrace();
		}

		return isUnlocked;
	}
	
	@Override
	public boolean checkWPRClosed(String voyageId) {
		boolean isPendingWPRClosed = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.CHECK_WPR_VOYAGE_CLOSED, new Object[] { voyageId }, Boolean.class);
		return isPendingWPRClosed;
	}
	
	@Override
	public boolean checkWPRUnlocked(String voyageId) {
		boolean isPendingWPRUnlocked = jdbcTemplate.queryForObject(WeeklyPerformanceQueryUtil.CHECK_WPR_VOYAGE_UNLOCKED, new Object[] { voyageId }, Boolean.class);
		return isPendingWPRUnlocked;
	}

	@Override
	public List<Map<String, Object>> getVoyageCostingSummary(String voyage) {
		List<Map<String, Object>> rows = new ArrayList<Map<String, Object>>();
		try {
			rows = jdbcTemplate.queryForList(WeeklyPerformanceQueryUtil.GET_VOYAGE_COSTING_SUMMARY, new Object[] { voyage });
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return rows;
	}

	@Override
	public List<WprCostSplitBean> getWprCostSplit(List<String> voyages) throws CustomException {
		try {
			if (voyages == null || voyages.isEmpty()) {
				return new ArrayList<WprCostSplitBean>();
			}
			MapSqlParameterSource params = new MapSqlParameterSource("voyageIds", voyages);
			return namedParameterJdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_WPR_COST_SPLIT, params,
					new BeanPropertyRowMapper<WprCostSplitBean>(WprCostSplitBean.class));
		} catch (DataAccessException e) {
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}


	@Override
	public List<CharterHireSplitBean> getCharterHireSplit(String voyage) throws CustomException {
		try {
			return namedParameterJdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_CHARTER_HIRE_SPLIT,
					new MapSqlParameterSource("voyage", voyage),
					new BeanPropertyRowMapper<CharterHireSplitBean>(CharterHireSplitBean.class));
		} catch (DataAccessException e) {
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}


	@Override
	public List<BunkerCostSplitBean> getBunkerCostSplit(String voyage) throws CustomException {
		try {
			return namedParameterJdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_BUNKER_COST_SPLIT,
					new MapSqlParameterSource("voyage", voyage),
					new BeanPropertyRowMapper<BunkerCostSplitBean>(BunkerCostSplitBean.class));
		} catch (DataAccessException e) {
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}


	@Override
	public List<BunkerCostSplitBean> getBunkerVoyageCosting(String voyage) throws CustomException {
		try {
			return namedParameterJdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_BUNKER_VOYAGE_COSTING,
					new MapSqlParameterSource("voyage", voyage),
					new BeanPropertyRowMapper<BunkerCostSplitBean>(BunkerCostSplitBean.class));
		} catch (DataAccessException e) {
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}


	@Override
	public List<VoyageUtilizationBean> getVoyageUtilization(String voyages) throws CustomException {
		try {
			if (voyages == null || voyages.trim().isEmpty()) {
				return new ArrayList<VoyageUtilizationBean>();
			}
			return namedParameterJdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_VOYAGE_UTILIZATION,
					new MapSqlParameterSource("voyages", voyages),
					new BeanPropertyRowMapper<VoyageUtilizationBean>(VoyageUtilizationBean.class));
		} catch (DataAccessException e) {
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}


	@Override
	public List<WprPortCostBean> getPortCostSplit(String voyage) throws CustomException {
		try {
			return namedParameterJdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_WPR_PORT_COST_SPLIT,
					new MapSqlParameterSource("voyage", voyage),
					new BeanPropertyRowMapper<WprPortCostBean>(WprPortCostBean.class));
		} catch (DataAccessException e) {
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}


	@Override
	public List<VoyageCycleBean> getVoyageCycle(List<String> voyages) throws CustomException {
		try {
			if (voyages == null || voyages.isEmpty()) {
				return new ArrayList<VoyageCycleBean>();
			}
			return namedParameterJdbcTemplate.query(WeeklyPerformanceQueryUtil.GET_WPR_VOYAGE_CYCLE,
					new MapSqlParameterSource("voyageIds", voyages),
					new BeanPropertyRowMapper<VoyageCycleBean>(VoyageCycleBean.class));
		} catch (DataAccessException e) {
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

}
