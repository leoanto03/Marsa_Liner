package com.feedertech.dashboardscreen;

import java.math.BigDecimal;
import java.sql.Types;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.commercial.bunkerReport.BunkerReportBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.master.scheduler.SchedulerQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.mis.salesreport.SalesReportBean;
import com.feedertech.operations.dangerousGoods.DGstatisticsBean;
import com.feedertech.operations.loading.transModify.TransModifyBean;
import com.feedertech.reports.finance.payableAgewise.PayableAgewiseBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequest;
import com.google.common.base.Optional;

@Repository
public class DashBoardDaoImpl implements DashboardDao {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;
	
	public static String scheduleSectorId;
	
	@Value("${scheduler.sector.performance}")
	public void setScheduleId(String val) {
		DashBoardDaoImpl.scheduleSectorId = val;
	}
	
	
	@Override
	public List<CsrDepartmentBean> getNewVoyageWithoutBookings(String userId) {
		Optional<List<CsrDepartmentBean>> voyageList = Optional.fromNullable(jdbcTemplate.query(DashBoardQueryUtil.NEW_VOYAGES_CREATED_NO_BOOKINGS,
				new Object[] { userId }, new BeanPropertyRowMapper<>(CsrDepartmentBean.class)));
		return voyageList.get();
	}

	@Override
	public ChartBean getVesselAllocationList(String vesselId, String year) {
		ChartBean chartBean = new ChartBean();
		List<CsrDepartmentBean> csrDepartmentBeans = new ArrayList<>();
		if (vesselId != "") {
			csrDepartmentBeans = jdbcTemplate.query(DashBoardQueryUtil.VESSEL_ALLOCATION_CAPACITY, new Object[] { vesselId, year },
					new BeanPropertyRowMapper<>(CsrDepartmentBean.class));
		}
		if (!csrDepartmentBeans.isEmpty()) {
			chartBean = getChartValues(csrDepartmentBeans);
		}

		return chartBean;
	}

	@Override
	public List<CsrDepartmentBean> getPendingPorts(CsrDepartmentBean bean) {
		List<CsrDepartmentBean> list = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String query=DashBoardQueryUtil.PENDIND_REQ_ALLOCATION;
		
//		if(userDetails.getUserId().matches("M001|E435") ){
//			query = query + DashBoardQueryUtil.Pending_REQ_allOCATION_YUVARAj;
//		}
		
		query = query +" ) a where (a.pol like 'JEA%' or a.pol in('SARGT','OMSLL','SASCT') ) ";
		if(!convertNullString(bean.getPol()).isEmpty()){
			query= query+ " and a.pol in ('"+bean.getPol()+"')";
		}
		if(!convertNullString(bean.getPod()).isEmpty()){
			query= query+ " and a.pod in ('"+bean.getPod()+"')";
		}
		
		boolean isagent=userDetails.isAgent();
		 String portstr=userDetails.getUserPortStr(); 
		 if(isagent){
			 query= query+ " and a.pol in ("+portstr+")" ;
		 } else if(!portstr.isEmpty() && !portstr.equals("''")){
			 query= query+ " and a.pol in ("+portstr+")";
		 }
			query =query+"  group by pol,pod,fpod,exvoyage,eta,etd,hold_but,colorFlag ";
		 if(convertNullString(bean.getPol()).isEmpty() && convertNullString(bean.getPod()).isEmpty()){
				query =query+"  limit 150";
			}
		 
		/* TBLCostPosting objTBLCostPosting = new TBLCostPosting();
		 objTBLCostPosting.tblPosting();*/
		/* StackUsagePL stackUsagePL=new StackUsagePL();
		 try {
			stackUsagePL.stackUsagePL();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}*/
		 query = "select   * from ("+query+" ) A order by  to_date(eta,'dd/MM/YYYY hh24:mi') asc";
//		 System.out.println(query);
		 list = jdbcTemplate.query(query, new Object[] {}, new BeanPropertyRowMapper<>(
					CsrDepartmentBean.class));
		return list;
	}
	@Override
	public DashBoardResultBean updateTransPendin(CsrDepartmentBean bean) {
		DashBoardResultBean rbean=new DashBoardResultBean();
		try{
			if(bean.getTransdtlid()!=null && bean.getTransdtlid() !=""){
		
			String a[]=bean.getTransdtlid().split("','");
			for(int i=0;i<a.length;i++){
				jdbcTemplate.update(DashBoardQueryUtil.UPDATE_TRANS_HOLD,new Object[]{bean.isHoldbut(),a[i]});
				
				jdbcTemplate.update(DashBoardQueryUtil.UPDATE_TDSL_HOLD,new Object[]{bean.isHoldbut(),a[i]});
			}
			
			}
			rbean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
			rbean.setSuccess(false);
		}
		return rbean;
	}
	//Login count check
	
	@Override
	public Integer getLoginCount(String userId) {
		DashBoardResultBean rbean=new DashBoardResultBean();
		Integer id=0;
		try{
		//	if(bean.getTransdtlid()!=null && bean.getTransdtlid() !=""){
		
			//String a[]=bean.getTransdtlid().split(",");
			//for(int i=0;i<a.length;i++){
			
			id = jdbcTemplate.queryForObject(DashBoardQueryUtil.LOGIN_QUERY_COUNT,new Object[] { userId }, Integer.class);
			 
				
				//jdbcTemplate.update(DashBoardQueryUtil.UPDATE_TDSL_HOLD,new Object[]{bean.isHoldbut(),a[i]});
		//	}
			
		//	}
			rbean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
			rbean.setSuccess(false);
		}
		return id;
	}
	
	@Override
	public List<CsrDepartmentBean> getPendingCyfoPorts(CsrDepartmentBean bean) {
		List<CsrDepartmentBean> list = new ArrayList<>();
		String query=DashBoardQueryUtil.PENDING_CYFO_ALLOCATION;
		if(!convertNullString(bean.getPol()).isEmpty()){
			query= query+ " and a.POT1 in ('"+bean.getPol()+"')";
		}
		if(!convertNullString(bean.getPod()).isEmpty()){
			query= query+ " and a.DISTINATION_PORT in ('"+bean.getPod()+"')";
		}
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isagent=userDetails.isAgent();
		 String portstr=userDetails.getUserPortStr(); 
		 if(isagent){
			 query= query+ " and a.POT1 in ("+portstr+")";
		 } else if(!portstr.isEmpty()  && !portstr.equals("''")){
			 query= query+ " and a.POT1 in ("+portstr+")";
		 }
		 
		//query =query +"  order by AGENT_VOYAGE_NUMBER ,POT1,DISTINATION_PORT ";
		
		 query = query+" group by AGENT_VOYAGE_NUMBER,EXP_ARRIVE_DATE,POT1,pot2,DISTINATION_PORT,hold_but,eta,stay_hrs";
		if(convertNullString(bean.getPol()).isEmpty() && convertNullString(bean.getPod()).isEmpty()){
			query =query+"  limit 50";
		}
		
		 query = "select * from ("+query+") A ";
		
		list = jdbcTemplate.query(query, new Object[] {}, new BeanPropertyRowMapper<>(
				CsrDepartmentBean.class));

		return list;
	}
	
	@Override
	public List<CsrDepartmentBean> getPendingCytkPorts(CsrDepartmentBean bean) {
		List<CsrDepartmentBean> list = new ArrayList<>();
		String query=DashBoardQueryUtil.PENDING_CYTK_ALLOCATION;
		if(!convertNullString(bean.getPol()).isEmpty()){
			query= query+ " and a.POT1 in ('"+bean.getPol()+"')";
		}
		if(!convertNullString(bean.getPod()).isEmpty()){
			query= query+ " and a.DISTINATION_PORT in ('"+bean.getPod()+"')";
		}
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isagent=userDetails.isAgent();
		 String portstr=userDetails.getUserPortStr(); 
		 if(isagent){
			 query= query+ " and a.POT1 in ("+portstr+")";
		 } else if(!portstr.isEmpty()  && !portstr.equals("''")){
			 query= query+ " and a.POT1 in ("+portstr+")";
		 }
		 
		//query =query +"  order by AGENT_VOYAGE_NUMBER ,POT1,DISTINATION_PORT ";
		
		 query = query+" group by AGENT_VOYAGE_NUMBER,EXP_ARRIVE_DATE,POT1,pot2,DISTINATION_PORT,hold_but,eta,stay_hrs";
		if(convertNullString(bean.getPol()).isEmpty() && convertNullString(bean.getPod()).isEmpty()){
			query =query+"  limit 50";
		}
		
		 query = "select * from ("+query+") A ";
		
		list = jdbcTemplate.query(query, new Object[] {}, new BeanPropertyRowMapper<>(
				CsrDepartmentBean.class));

		return list;
	}
	
	@Override
	public List<CsrDepartmentBean> getPendingCycyPorts(CsrDepartmentBean bean) {
		List<CsrDepartmentBean> list = new ArrayList<>();
		String query=DashBoardQueryUtil.PENDING_CYCY_ALLOCATION;
		if(!convertNullString(bean.getPol()).isEmpty()){
			query= query+ " and a.POT1 in ('"+bean.getPol()+"')";
		}
		if(!convertNullString(bean.getPod()).isEmpty()){
			query= query+ " and a.DISTINATION_PORT in ('"+bean.getPod()+"')";
		}
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isagent=userDetails.isAgent();
		 String portstr=userDetails.getUserPortStr(); 
		 if(isagent){
			 query= query+ " and a.POT1 in ("+portstr+")";
		 } else if(!portstr.isEmpty()  && !portstr.equals("''")){
			 query= query+ " and a.POT1 in ("+portstr+")";
		 }
		 
		//query =query +"  order by AGENT_VOYAGE_NUMBER ,POT1,DISTINATION_PORT ";
		
		 query = query+" group by AGENT_VOYAGE_NUMBER,EXP_ARRIVE_DATE,POT1,pot2,DISTINATION_PORT,hold_but,eta,stay_hrs";
		if(convertNullString(bean.getPol()).isEmpty() && convertNullString(bean.getPod()).isEmpty()){
			query =query+"  limit 50";
		}
		
		 query = "select * from ("+query+") A ";
		
		list = jdbcTemplate.query(query, new Object[] {}, new BeanPropertyRowMapper<>(
				CsrDepartmentBean.class));

		return list;
	}

	@Override
	public List<CsrDepartmentBean> getVesselNameForAllocation(String year) {
		List<CsrDepartmentBean> csrDepartmentBeans = jdbcTemplate.query(DashBoardQueryUtil.GET_VESSEL_NAME_ALLOCATION, new Object[] { year },
				new BeanPropertyRowMapper<>(CsrDepartmentBean.class));
		return csrDepartmentBeans;
	}

	public ChartBean getChartValues(List<CsrDepartmentBean> csrDepartmentBeans) {
		ChartBean bean = new ChartBean();
		for (CsrDepartmentBean csrDepartmentBean : csrDepartmentBeans) {
			bean.addChartLabel(csrDepartmentBean.getVoyageId());
			bean.addchartMesures(csrDepartmentBean.getVesselAllocated());
		}
		return bean;
	}

	@Override
	public List<CsrDepartmentBean> getNewSchedulesCreated() {
		List<CsrDepartmentBean> scheuleList = jdbcTemplate.query(DashBoardQueryUtil.GET_NEW_SCHEDULES, new BeanPropertyRowMapper<>(
				CsrDepartmentBean.class));
		return scheuleList;
	}

	@Override
	public ChartBean getBookingBasedLoading(String userId, String year) throws ParseException {
		ChartBean bean = new ChartBean();
		List<CsrDepartmentBean> bookings = jdbcTemplate.query(DashBoardQueryUtil.BOOKINGS_COUNT_NEW, new Object[] { userId, year },
				new BeanPropertyRowMapper<>(CsrDepartmentBean.class));//BOOKINGS_COUNT

		List<CsrDepartmentBean> loading = jdbcTemplate.query(DashBoardQueryUtil.LOADING_COUNT_NEW, new Object[] { year, userId },
				new BeanPropertyRowMapper<>(CsrDepartmentBean.class));//LOADING_COUNT

		for (CsrDepartmentBean csrDepartmentBean : bookings) {
			bean.addChartLabel(csrDepartmentBean.getFormattedmonth());
			if (csrDepartmentBean.getCount() != null)
				bean.addchartMesures(Double.parseDouble(csrDepartmentBean.getCount()));
			else {
				Calendar cal = Calendar.getInstance();
				int serverYear = cal.get(Calendar.YEAR);
				int serverMonth = cal.get(Calendar.MONTH);
				int clientYear = Integer.parseInt(year);
				cal.setTime(new SimpleDateFormat("MMM", Locale.ENGLISH).parse(csrDepartmentBean.getFormattedmonth()));
				int clientMonth = cal.get(Calendar.MONTH);
				if (clientYear == serverYear) {
					if ((clientMonth > serverMonth))
						bean.addchartMesures(null);
					else
						bean.addchartMesures(0.0);
				} else {
					bean.addchartMesures(0.0);
				}
			}
		}
		for (CsrDepartmentBean csrDepartmentBean : loading) {
			bean.addSecChartLabel(csrDepartmentBean.getFormattedmonth());
			if (csrDepartmentBean.getCount() != null)
				bean.addSecChartMeasures(Double.parseDouble(csrDepartmentBean.getCount()));
			else {
				Calendar cal = Calendar.getInstance();
				int serverYear = cal.get(Calendar.YEAR);
				int serverMonth = cal.get(Calendar.MONTH);
				int clientYear = Integer.parseInt(year);
				cal.setTime(new SimpleDateFormat("MMM", Locale.ENGLISH).parse(csrDepartmentBean.getFormattedmonth()));
				int clientMonth = cal.get(Calendar.MONTH);
				if (clientYear == serverYear) {
					if ((clientMonth > serverMonth))
						bean.addSecChartMeasures(null);
					else
						bean.addSecChartMeasures(0.0);
				} else {
					bean.addSecChartMeasures(0.0);
				}
			}
		}

		return bean;
	}

	@Override
	public List<ScheduleMailLog> getScheduleMailLog(String userEmailId) {
		// TODO Auto-generated method stub
		String sSearchKeyWord = "%" + userEmailId + "%";
		List<ScheduleMailLog> scheduleMailLogList = jdbcTemplate.query(DashBoardQueryUtil.GET_SCHEDULE_MAIL_LOG, new Object[] { sSearchKeyWord },
				new BeanPropertyRowMapper<>(ScheduleMailLog.class));
		return scheduleMailLogList;
	}

	@Override
	public boolean saveUserToDo(List<UserToDo> userToDoList, String userId) {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		try {
			for (UserToDo userToDo : userToDoList) {
				if (userToDo.getIsSelect()) {
					jdbcTemplate.update(DashBoardQueryUtil.INSERT_USER_TO_DO, new Object[] { userToDo.getMailScheduleId(), userId });
					isSuccess = true;
				}
			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return isSuccess;
	}

	@Override
	public boolean updateUserToDo(UserToDo userToDo) {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		try {
			jdbcTemplate.update(
					DashBoardQueryUtil.UPDATE_USER_TO_DO,
					new Object[] { userToDo.getMailScheduleId(), userToDo.getEmployeeId(), userToDo.getAction(), userToDo.getActionOn(),
							userToDo.getToDoId() });
			isSuccess = true;
		} catch (Exception e) {
			System.out.println(e);
		}
		return isSuccess;
	}

	@Override
	public boolean deleteUserToDo(int toDoId) {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		try {
			jdbcTemplate.update(DashBoardQueryUtil.DELETE_USER_TO_DO, toDoId);
			isSuccess = true;
		} catch (Exception e) {
			System.out.println(e);
		}
		return isSuccess;
	}

	@Override
	public UserToDo editUserToDo(int toDoId) {
		// TODO Auto-generated method stub
		UserToDo userToDo = jdbcTemplate.queryForObject(DashBoardQueryUtil.EDIT_USERTO_DO, new Object[] { toDoId },
				new BeanPropertyRowMapper<>(UserToDo.class));
		return userToDo;
	}

	@Override
	public List<UserToDo> getUserToDo() {
		// TODO Auto-generated method stub
		List<UserToDo> UserToDoList = jdbcTemplate.query(DashBoardQueryUtil.GET_USER_TO_DO, new BeanPropertyRowMapper<>(UserToDo.class));
		return UserToDoList;
	}

	@Override
	public List<CsrDepartmentBean> getVesselListByYear(String yearVal) {
		// TODO Auto-generated method stub
		List<CsrDepartmentBean> csrDepartmentBeans = jdbcTemplate.query(DashBoardQueryUtil.GET_VESSEL_NAME_ALLOCATION_BY_YEAR,
				new BeanPropertyRowMapper<>(CsrDepartmentBean.class));
		return csrDepartmentBeans;
	}

	@Override
	public List<OperationDepartmentBean> getFlsPendingList(boolean isAgent, String portList) {
		List<OperationDepartmentBean> flsPendingApprovalList = new ArrayList<>();
		if (!isAgent) {
			flsPendingApprovalList = jdbcTemplate.query(DashBoardQueryUtil.FLS_APPROVAL_PENDING(null),
					new BeanPropertyRowMapper<>(OperationDepartmentBean.class));
		} else if (!portList.equalsIgnoreCase(null)) {
			flsPendingApprovalList = jdbcTemplate.query(DashBoardQueryUtil.FLS_APPROVAL_PENDING(portList),
					new BeanPropertyRowMapper<>(OperationDepartmentBean.class));
		}

		return flsPendingApprovalList;
	}

	@Override
	public List<OperationDepartmentBean> getFlsUnlockedList(boolean isAgent, String portList) {
		List<OperationDepartmentBean> flsUnlockedList = new ArrayList<>();
		if (!isAgent) {
			flsUnlockedList = jdbcTemplate.query(DashBoardQueryUtil.UNLOCKED_NOT_APPROVED_FLS(null),
					new BeanPropertyRowMapper<>(OperationDepartmentBean.class));
		} else if (!portList.equalsIgnoreCase(null)) {
			flsUnlockedList = jdbcTemplate.query(DashBoardQueryUtil.UNLOCKED_NOT_APPROVED_FLS(portList),
					new BeanPropertyRowMapper<>(OperationDepartmentBean.class));
		}
		return flsUnlockedList;
	}

	@Override
	public List<FinanceDepartmentBean> getPendingBlList(String userId) {
		List<FinanceDepartmentBean> pendingBlList = jdbcTemplate.query(DashBoardQueryUtil.PENDING_BL, new Object[] {  },
				new BeanPropertyRowMapper<>(FinanceDepartmentBean.class));

		return pendingBlList;
	}
	
	
	@Override
	public List<FinanceDepartmentBean> getQuotationDelay() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean agentId = userDetails.isAgent();
		String companyCode = userDetails.getCompanyCode();
		List<FinanceDepartmentBean> pendingBlList =new ArrayList<>();
		
		if(!agentId){
			if(userId.equalsIgnoreCase("M001")){
				/////LOading irrespective of company
				pendingBlList = jdbcTemplate.query(DashBoardQueryUtil.PENDING_QUOTATION_ADMIN, new Object[] {  },
						new BeanPropertyRowMapper<>(FinanceDepartmentBean.class));
			}else{
				pendingBlList = jdbcTemplate.query(DashBoardQueryUtil.PENDING_QUOTATION, new Object[] { companyCode },
						new BeanPropertyRowMapper<>(FinanceDepartmentBean.class));
			}
		}
		
	 

		return pendingBlList;
	}


	@Override
	public List<FinanceDepartmentBean> getPendingInvoiceList(String userId) {
		List<FinanceDepartmentBean> pendingInvoiceList = jdbcTemplate.query(DashBoardQueryUtil.PENDING_INVOICES, new Object[] { userId, userId },
				new BeanPropertyRowMapper<>(FinanceDepartmentBean.class));
		return pendingInvoiceList;
	}

	@Override
	public FinanceDepartmentBean getCreditDebitNoteCount() {
		FinanceDepartmentBean financeDepartmentBean = jdbcTemplate.queryForObject(DashBoardQueryUtil.GET_CREDIT_DEBIT_NOTE_COUNT,
				new BeanPropertyRowMapper<>(FinanceDepartmentBean.class));
		return financeDepartmentBean;
	}

	@Override
	public ChartBean getNoOfReversals(String userId) {
		ChartBean chartBean = new ChartBean();
		FinanceDepartmentBean financeDepartmentBean = jdbcTemplate.queryForObject(DashBoardQueryUtil.CASH_BANK_PAYMENT_RECIEPT_REVERSAL,
				new Object[] { userId, userId }, new BeanPropertyRowMapper<>(FinanceDepartmentBean.class));

		chartBean.addChartLabel("Receipt");
		chartBean.addChartLabel("Payment");
		chartBean.addchartMesures((double) financeDepartmentBean.getReverseRecpt());
		chartBean.addchartMesures((double) financeDepartmentBean.getReversePay());

		return chartBean;
	}

	@Override
	public boolean updateTodoStatus(List<ScheduleMailLog> mailLog) {
		boolean isSucess = false;
		for (ScheduleMailLog scheduleMailLog : mailLog) {
			int status = jdbcTemplate.update(DashBoardQueryUtil.UPDATE_TODO_STATUS, new Object[] { scheduleMailLog.getMailScheduleId() });
			if (status != 0) {
				isSucess = true;
			}
		}
		return isSucess;

	}

	@Override
	public int getTodoCount(String userEmailId) {
		String sSearchKeyWord = "%" + userEmailId + "%";
		int mailCount = jdbcTemplate.queryForObject(DashBoardQueryUtil.GET_TODO_COUNT, new Object[] { sSearchKeyWord }, Integer.class);
		return mailCount;
	}

	@Override
	public int getbunkerPOpendingAppCount(String userId) {
		int count = jdbcTemplate.queryForObject(DashBoardQueryUtil.GET_BUNKER_PO_PENDNG_COUNT, Integer.class);
		return count;
	}

	@Override
	public List<FinanceDepartmentBean> getBankBalance() {

		List<FinanceDepartmentBean> bankBalanceList = jdbcTemplate.query(DashBoardQueryUtil.BANK_BALANCE, new Object[] { AccountsConstants.BANK_SG },
				new BeanPropertyRowMapper<>(FinanceDepartmentBean.class));
		return bankBalanceList;
	}

	@Override
	public List<FinanceDepartmentBean> getCashBalance() {

		List<FinanceDepartmentBean> cashBalanceList = jdbcTemplate.query(DashBoardQueryUtil.CASH_BALANCE, new Object[] { AccountsConstants.CASH_SG },
				new BeanPropertyRowMapper<>(FinanceDepartmentBean.class));

		return cashBalanceList;
	}

	@Override
	public List<FinanceDepartmentBean> getAccountPayables(String comapnyCode) {

		List<FinanceDepartmentBean> accountPayableList = jdbcTemplate.query(DashBoardQueryUtil.ACCOUNT_PAYABLE, new Object[] { comapnyCode },
				new BeanPropertyRowMapper<>(FinanceDepartmentBean.class));
		return accountPayableList;
	}

	@Override
	public List<FinanceDepartmentBean> getAccountRecievables() {
		List<FinanceDepartmentBean> accountRecievableList = jdbcTemplate.query(DashBoardQueryUtil.ACCOUNT_RECIEVABLE,
				new BeanPropertyRowMapper<>(FinanceDepartmentBean.class));

		return accountRecievableList;
	}

	@Override
	public FinanceDepartmentBean getPendingCount(String userId) {
		FinanceDepartmentBean financeDepartmentBean = new FinanceDepartmentBean();
		int invoiceCount = jdbcTemplate.queryForObject(DashBoardQueryUtil.SELECT_PENDING_INVOICE_COUNT, Integer.class);
		int blCount = jdbcTemplate.queryForObject(DashBoardQueryUtil.SELECT_PENDING_BL_COUNT, Integer.class);
		financeDepartmentBean.setPendingInvoiceCount(invoiceCount);
		financeDepartmentBean.setPendingBlCount(blCount);
		return financeDepartmentBean;
	}

	@Override
	public List<AccountsAgeWiseBean> getAccountPayableAgeWise(PayableAgewiseBean payableAgewiseBean) {

		// Once the JV Trade Creditors allocation table exists, count it as "paid" too. Until the SQL has
		// been run on this database, fall back to the original query so the dashboard keeps loading.
		Boolean jvCreditorTable = jdbcTemplate.queryForObject(
				"select to_regclass('public.jv_creditor_inv_dtl') is not null", Boolean.class);
		String asOn = payableAgewiseBean.getFromDate();
		List<AccountsAgeWiseBean> accountPayableTotal;
		if (Boolean.TRUE.equals(jvCreditorTable)) {
			accountPayableTotal = jdbcTemplate.query(DashBoardQueryUtil.SELECT_PAYABLE_AGEWISE_WITH_JV, new Object[] {
					asOn, asOn, asOn }, new BeanPropertyRowMapper<>(AccountsAgeWiseBean.class));
		} else {
			accountPayableTotal = jdbcTemplate.query(DashBoardQueryUtil.SELECT_PAYABLE_AGEWISE, new Object[] {
					asOn, asOn }, new BeanPropertyRowMapper<>(AccountsAgeWiseBean.class));
		}

		return accountPayableTotal;
	}

	@Override
	public List<AccountsAgeWiseBean> getAccountRecievableAgeWise(PayableAgewiseBean agewiseBean) {
		List<AccountsAgeWiseBean> accountRecievableTotal = jdbcTemplate.query(DashBoardQueryUtil.SELECT_RECEIVABLE_AGEWISE, new Object[] {
				agewiseBean.getFromDate(), agewiseBean.getFromDate() }, new BeanPropertyRowMapper<>(AccountsAgeWiseBean.class));
		return accountRecievableTotal;
	}

	@Override
	public VesselUtilizationReport getvesselUtilizedReport(String voyageId) {
		VesselUtilizationReport vesselUtilizedReport = new VesselUtilizationReport();
		List<PortService> portList = jdbcTemplate.query(DashBoardQueryUtil.SELECT_PORT_SEQUNCE_FOR_VOYAGE, new Object[] { voyageId },
				new BeanPropertyRowMapper<>(PortService.class));
		vesselUtilizedReport.setPortlist(portList);
		for (PortService portService : portList) {
			VesselUtilizedSum utilizedSum = getVesselTotalTues(portService.getVoyageId(), portService.getFromPort(), portService.getProtSequence());
			vesselUtilizedReport.addVesselUtilizedList(utilizedSum);
		}
		return vesselUtilizedReport;
	}

	public VesselUtilizedSum getVesselTotalTues(String voyageId, String port, int portSeq) {
		VesselUtilizedSum utilizedSum  =new VesselUtilizedSum();
		try{
		 utilizedSum = jdbcTemplate.queryForObject(DashBoardQueryUtil.SELECT_POL_POD_SUM_FOR_PORT, new Object[] { voyageId, port,
				portSeq+"", voyageId, port, portSeq+"", voyageId, port, portSeq+"", voyageId, port, portSeq+"" },
				new BeanPropertyRowMapper<>(VesselUtilizedSum.class));
		 utilizedSum.setPort(port);
		}catch(EmptyResultDataAccessException em){}
		return utilizedSum;
	}

	@Override
	public Double getVesselDwt(String voyageId) {
		try {
			return jdbcTemplate.queryForObject(DashBoardQueryUtil.SELECT_VESSEL_DWT, new Object[] { voyageId }, Double.class);
		} catch (Exception e) {
			// no vessel, no deadweight recorded, or a value that cannot be read as tonnes
			return null;
		}
	}

	@Override
	public int getVesselCapacity(String voyageId) {
		int capacity = 0;
		try{
		 capacity = jdbcTemplate.queryForObject(DashBoardQueryUtil.SELECT_VESSEL_CAPACITY, new Object[] { voyageId }, Integer.class);
		}catch(EmptyResultDataAccessException e){
			capacity = 0;
		}
		return capacity;
	}

	@Override
	public List<SelectivityBean> getVoyageList(String vesselCode) {
		List<SelectivityBean> vesselUtilizationReport = jdbcTemplate.query(DashBoardQueryUtil.SELECT_VOYAGE, new Object[] { vesselCode },
				new BeanPropertyRowMapper<>(SelectivityBean.class));
		return vesselUtilizationReport;
	}

	@Override
	public List<BunkerReportBean> getBunkerQuatitySum() {
		List<BunkerReportBean> bunkerQuatityList = jdbcTemplate.query(DashBoardQueryUtil.SELECT_SUPPLIER_QUANTITY,
				new BeanPropertyRowMapper<>(BunkerReportBean.class));
		return bunkerQuatityList;
	}

	@Override
	public List<BunkerReportBean> getBunkerAmountSum() {
		List<BunkerReportBean> bunkerQuatityList = jdbcTemplate.query(DashBoardQueryUtil.SELECT_SUPPLIER_AMOUNT,
				new BeanPropertyRowMapper<>(BunkerReportBean.class));
		return bunkerQuatityList;
	}

	@Override
	public List<SelectivityBean> getVesselList() {
		List<SelectivityBean> vesselList = jdbcTemplate.query(DashBoardQueryUtil.SELECT_VESSEL_MASTER, new BeanPropertyRowMapper<>(
				SelectivityBean.class));
		return vesselList;
	}
	
	@Override
	public List<BunkerReportBean> getPendingBunkerRequest(){
		List<BunkerReportBean> bunkerQuatityList = jdbcTemplate.query(DashBoardQueryUtil.PENDING_BUNKER_REQUEST,
				new BeanPropertyRowMapper<>(BunkerReportBean.class));
		return bunkerQuatityList;
	}
	
	@Override
	public List<FinanceDepartmentBean> getInvoicePendingList(){
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<FinanceDepartmentBean> invoicePendingList = jdbcTemplate.query(DashBoardQueryUtil.INVOICE_DELAY,
				new Object[]{userDetail.getCompanyCode()},
				new BeanPropertyRowMapper<>(FinanceDepartmentBean.class));
		
		return invoicePendingList;
	}
	
	@Override
	public List<SalesReportBean> getCapacityAvail(SalesReportBean ibean) {
		List<SalesReportBean> list = new ArrayList<>();
		try {
			String wherecondith = "";
			if (!convertNullString(ibean.getYear()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where createdyear='" + ibean.getYear() + "'";
				} else {
					wherecondith = wherecondith + " and  createdyear='" + ibean.getYear() + "'";
				}
			}
			if (!convertNullString(ibean.getMonth1()).isEmpty() && !convertNullString(ibean.getMonth2()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where createdmonth in (" + ibean.getMonth1() + "," + ibean.getMonth2() + ")";
				} else {
					wherecondith = wherecondith + " and  createdmonth in (" + ibean.getMonth1() + "," + ibean.getMonth2() + ")";
				}
			} else if (!convertNullString(ibean.getMonth1()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where createdmonth in (" + ibean.getMonth1() + ")";
				} else {
					wherecondith = wherecondith + " and  createdmonth in (" + ibean.getMonth1() + ")";
				}
			} else if (!convertNullString(ibean.getMonth2()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where createdmonth in (" + ibean.getMonth2() + ")";
				} else {
					wherecondith = wherecondith + " and  createdmonth in (" + ibean.getMonth2() + ")";
				}
			}
			if (!convertNullString(ibean.getSector()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where SECTOR_ID ='" + ibean.getSector() + "'";
				} else {
					wherecondith = wherecondith + " and  SECTOR_ID ='" + ibean.getSector() + "'";
				}
			}
			if (!convertNullString(ibean.getVessel()).isEmpty()) {
				if (wherecondith.isEmpty()) {
					wherecondith = " where VESSEL_ID  ='" + ibean.getVessel() + "'";
				} else {
					wherecondith = wherecondith + " and  VESSEL_ID ='" + ibean.getVessel() + "'";
				}
			}
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(DashBoardQueryUtil.GET_CAPACITY_AVAIL + wherecondith
					+ " group by VESSEL_ID,SECTOR_ID,VESSEL_CAPACITY,YEAR,MONTH");
			int i = 0;
			double avg = 0.0;
			for (Map row : rows) {

				avg = avg + Double.parseDouble(String.valueOf(row.get("LOADED"))) * 100
						/ Double.parseDouble(String.valueOf(row.get("VESSEL_CAPACITY")));
				i++;
			}
			for (Map row : rows) {
				SalesReportBean bean = new SalesReportBean();
				bean.setLabel(String.valueOf(row.get("monthname")) + "-" + String.valueOf(row.get("Year")));
				bean.setAvgValue(Math.floor(Double.parseDouble(String.valueOf(row.get("LOADED"))) * 100
						/ Double.parseDouble(String.valueOf(row.get("VESSEL_CAPACITY")))));
				bean.setActualutili(Math.floor(avg));
				list.add(bean);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}
	
	private String convertNullString(String value) {
		try {
			if (!value.trim().equals("null") && value.trim() != null) {
				value = value;
			} else {
				value = "";
			}
		} catch (Exception e) {
			// e.printStackTrace();
			value = "";

		}

		return value;
	}
	
	@Override
	public List<BunkerReportBean> getArrivalDelay(){
		List<BunkerReportBean> arrivalList = jdbcTemplate.query(DashBoardQueryUtil.ARRIVAL_DELAYS_REPORT,
				new BeanPropertyRowMapper<>(BunkerReportBean.class));
		return arrivalList;
	}
	
	@Override
	public ChartBean getUnlockedCount(){
		ChartBean unlockedCount = new ChartBean();
 		List<CsrDepartmentBean> arrivalList = jdbcTemplate.query(DashBoardQueryUtil.UNLOCKED_COUNT,
				new BeanPropertyRowMapper<>(CsrDepartmentBean.class));
 		for(CsrDepartmentBean department : arrivalList){
 			unlockedCount.addChartLabel(department.getMonth());
 			unlockedCount.addchartMesures(department.getCountValue());
 		}
 		
		return unlockedCount;
	}
	
	@Override
	public ChartBean getCorrectionAdviseCount(){
		ChartBean unlockedCount = new ChartBean();
		List<CsrDepartmentBean> arrivalList = jdbcTemplate.query(DashBoardQueryUtil.CORRECTION_ADVISE_COUNT,
				new BeanPropertyRowMapper<>(CsrDepartmentBean.class));
		
		for(CsrDepartmentBean department : arrivalList){
 			unlockedCount.addChartLabel(department.getMonth());
 			unlockedCount.addchartMesures(department.getCountValue());
 		}
		
		return unlockedCount;
	}
	
	@Override
	public ChartBean getFlsApprovalDelays(){
		ChartBean unlockedCount = new ChartBean();
		List<CsrDepartmentBean> arrivalList = jdbcTemplate.query(DashBoardQueryUtil.FLS_APPROVAL_DELAYS,
				new BeanPropertyRowMapper<>(CsrDepartmentBean.class));
		
		for(CsrDepartmentBean department : arrivalList){
 			unlockedCount.addChartLabel(department.getMonth());
 			unlockedCount.addchartMesures(department.getCountValue());
 		}
		
		return unlockedCount;
	}
	
	@Override
	public ChartBean getVesselDelay(String vesselId,String year){
		ChartBean unlockedCount = new ChartBean();
		List<CsrDepartmentBean> arrivalList = jdbcTemplate.query(DashBoardQueryUtil.VESSEL_DELAY,
				new Object[]{vesselId,year},
				new BeanPropertyRowMapper<>(CsrDepartmentBean.class));
		for(CsrDepartmentBean department : arrivalList){
 			unlockedCount.addChartLabel(department.getPort());
 			unlockedCount.addchartMesures(department.getPercentage());
 		}
		return unlockedCount;
	}

	@Override
	public ChartBean getTeusOfTS(String year, String pol) {
		ChartBean bean = new ChartBean();
		List<CsrDepartmentBean> noOfTeus = jdbcTemplate.query(DashBoardQueryUtil.TEUS_OF_TRASHIPMENT, new Object[] { year,pol },
				new BeanPropertyRowMapper<>(CsrDepartmentBean.class));
		for (CsrDepartmentBean csrDepartmentBean : noOfTeus) {
			bean.addChartLabel(csrDepartmentBean.getFormattedmonth());
			if (csrDepartmentBean.getCount() != null){
				bean.addchartMesures(Double.parseDouble(csrDepartmentBean.getCount()));
			}else{

				Calendar cal = Calendar.getInstance();
				int serverYear = cal.get(Calendar.YEAR);
				int serverMonth = cal.get(Calendar.MONTH);
				int clientYear = Integer.parseInt("2016");
				try {
					cal.setTime(new SimpleDateFormat("MMM", Locale.ENGLISH).parse(csrDepartmentBean.getFormattedmonth()));
				} catch (ParseException e) {
					e.printStackTrace();
				}
				int clientMonth = cal.get(Calendar.MONTH);
				if (clientYear == serverYear) {
					if ((clientMonth > serverMonth))
						bean.addchartMesures(null);
					else
						bean.addchartMesures(0.0);
				} else {
					bean.addchartMesures(0.0);
				}
				
			}
		}
		return bean;
	}

	@Override
	public AdministratorBean getSummaryData() {
		AdministratorBean summaryBean=new AdministratorBean();
		try{
			int accountPayableCount=jdbcTemplate.queryForObject(DashBoardQueryUtil.ACCOUNT_PAYABLE_SUM,Integer.class);
			int accountReceivableCount=jdbcTemplate.queryForObject(DashBoardQueryUtil.ACCOUNT_RECEIVABLE_SUM,Integer.class);
			int invWeeklyCount=jdbcTemplate.queryForObject(DashBoardQueryUtil.INVOICE_COUNT_LAST_WEEK,Integer.class);
			int invMonthlyCount=jdbcTemplate.queryForObject(DashBoardQueryUtil.INVOICE_COUNT_CURRENT_MONTH,Integer.class);
			int noOfWeek=jdbcTemplate.queryForObject(DashBoardQueryUtil.NO_OF_WEEK_FOR_LAST_3MONTH,Integer.class);
			int inv3MonthsCount=jdbcTemplate.queryForObject(DashBoardQueryUtil.INVOICE_COUNT_LAST_3MONTHS,Integer.class);
			summaryBean.setAccountPayable(accountPayableCount);
			summaryBean.setAccountReceivable(accountReceivableCount);
			summaryBean.setWeeklyInvoice(invWeeklyCount);
			summaryBean.setMonthlyInvoice(invMonthlyCount);
			summaryBean.setWeeklyInvoiceAvg(inv3MonthsCount/noOfWeek);
			summaryBean.setMonthlyInvoiceAvg(inv3MonthsCount/3);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return summaryBean;
	}

	@Override
	public List<AdministratorBean> getWrpList() {
		List<AdministratorBean> wrpList=new ArrayList<>();
		try{
//			String query = " set datestyle to DMY" ;
//			jdbcTemplate.execute(query);
		wrpList=jdbcTemplate.query(DashBoardQueryUtil.WRP_PERF_LIST,new BeanPropertyRowMapper<>(AdministratorBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return wrpList;
	}

	@Override
	public List<AdministratorBean> getCustomerDtl() {
		List<AdministratorBean> customerList=new ArrayList<>();
		try{
			customerList=jdbcTemplate.query(DashBoardQueryUtil.CUSTOMER_WITH_TUES,new BeanPropertyRowMapper<>(AdministratorBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return customerList;
	}

	@Override
	public List<AdministratorBean> getVoyageCostingList() {
		List<AdministratorBean> voyageCostingList=new ArrayList<>();
		try{
			voyageCostingList=jdbcTemplate.query(DashBoardQueryUtil.VOYAGE_COSTING_LIST,new BeanPropertyRowMapper<>(AdministratorBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return voyageCostingList;
	}
	
	@Override
	public ChartBean getSectorPerformance() {
		ChartBean chartBean =new ChartBean();
		List<Double> chartMeasures =new ArrayList<>();
		List<String> chartLabel = new ArrayList<>();
		try{
			List<SelectivityBean> sectorPerfList=jdbcTemplate.query(DashBoardQueryUtil.SELECT_SECTOR_PERFORMANCE_SCHEDULER,new BeanPropertyRowMapper<>(SelectivityBean.class));
			for(SelectivityBean sectorPerf : sectorPerfList){
				chartLabel.add(sectorPerf.getId());
				chartMeasures.add(Double.valueOf(sectorPerf.getText()));
			}
			chartBean.setChartLabel(chartLabel);
			chartBean.setChartMeasures(chartMeasures);
		}catch(Exception e){
			e.printStackTrace();
		}
		return chartBean;
	}

	@Override
	public void sectorPerformanceScheduler() {
		List<AdministratorBean> sectorList=new ArrayList<>();
		List<AdministratorBean> voyageList=new ArrayList<>();
		List<AdministratorBean> portList=new ArrayList<>();
		DecimalFormat df = new DecimalFormat("#.##");
		String voyageId="";
		//String sectorId="";
		double portUtils=0;
		int totVoyageUtil=0;
		int noOfVoyages=0;
	//	int voyageUtil = 0;
		try{
			String schedularSeqId = null;

			
			String pslSeq = null;
			
			pslSeq =jdbcTemplate.queryForObject(SchedulerQueryUtil.Get_manualSequence,new Object[]{scheduleSectorId},String.class);

			if(CommonUtil.returnEmptyForNull(pslSeq).contains("SC")){
				pslSeq = null;
			}
			
			if(pslSeq == null){
				 pslSeq=jdbcTemplate.queryForObject(SchedulerQueryUtil.Generate_Sch_seq,String.class);

			}
			jdbcTemplate.update(SchedulerQueryUtil.log_update,scheduleSectorId,"Sector Performance scheduler start",pslSeq);
			jdbcTemplate.update(DashBoardQueryUtil.TRUNCATE_SECTOR_PERFORMANCE_SCHEDULER);
			sectorList=jdbcTemplate.query(DashBoardQueryUtil.SERVICE_CODE,new BeanPropertyRowMapper<>(AdministratorBean.class));
			for(AdministratorBean sectorBean:sectorList){
				voyageList=jdbcTemplate.query(DashBoardQueryUtil.SECTOR_VOYAGES,new Object[]{sectorBean.getServiceId()},new BeanPropertyRowMapper<>(AdministratorBean.class));
				for(AdministratorBean voyageBean: voyageList){
					voyageId=voyageBean.getVoyage();
					portList=jdbcTemplate.query(DashBoardQueryUtil.SELECT_PORT_LIST,new Object[]{voyageId},new BeanPropertyRowMapper<>(AdministratorBean.class));
					for(AdministratorBean portBean : portList){
						try{
						int cob=jdbcTemplate.queryForObject(DashBoardQueryUtil.GET_COB,new Object[]{voyageId,voyageId,portBean.getPortSequence(),voyageId,voyageId,portBean.getPortSequence()},Integer.class);
						if(cob >0 && voyageBean.getVesselCapacity() != null && voyageBean.getVesselCapacity() >0)
						portUtils+=calculateUtilization(cob,voyageBean.getVesselCapacity());
						}catch(EmptyResultDataAccessException em){}
					}
					/*if(voyageBean.getVesselCapacity() != null && voyageBean.getVesselCapacity() > 0){
						try{
							voyageUtil=jdbcTemplate.queryForObject(DashBoardQueryUtil.SELECT_SECTOR_PERFORMANCE,Integer.class, voyageBean.getVesselCapacity(), voyageId);
							if(voyageUtil >0){
								totVoyageUtil+=voyageUtil;
								noOfVoyages++;
							}
						}catch (Exception ex){
							ex.printStackTrace();
						}
					}*/
					if(portUtils >0 && portList.size()>0){
						totVoyageUtil+=portUtils/portList.size();
						noOfVoyages++;portUtils=0;
					}
				}
					if(totVoyageUtil>0 && noOfVoyages>0){
						double sectorAvg=(double)totVoyageUtil/noOfVoyages;
						jdbcTemplate.update(DashBoardQueryUtil.INSERT_SECTOR_PERFORMANCE_SCHEDULER, sectorBean.getServiceId(), Double.parseDouble(df.format(sectorAvg)));
						//chartMeasures.add(Double.parseDouble(df.format(sectorAvg)));
						//chartLabel.add(sectorBean.getServiceId());
						noOfVoyages=0;totVoyageUtil=0;
					}
			}
			jdbcTemplate.update(SchedulerQueryUtil.log_update,scheduleSectorId,"Sector Performance scheduler end",pslSeq);
			jdbcTemplate.update(SchedulerQueryUtil.manual_update_test,scheduleSectorId);
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	public double calculateUtilization(int cob,double capacity){
		return (cob/capacity)*100;
	}

	@Override
	public List<SelectivityBean> getCompanyList() {
		 List<SelectivityBean> companyList=new ArrayList<>();
		 try{
			 companyList=jdbcTemplate.query(CommonUtilityQueryUtil.GET_COMPANY_LOCATION_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
		 }catch(Exception e){
			 e.printStackTrace();
		 }
		return companyList;
	}

	@Override
	public ChartBean getVoyagePerformance(String serviceId) {
		ChartBean chartBean=new ChartBean();
		String voyageId="";double portUtils=0;
		List<AdministratorBean> voyageList=new ArrayList<>();
		List<AdministratorBean> portList=new ArrayList<>();
		List<Double> chartMeasures =new ArrayList<>();
		List<String> chartLabel = new ArrayList<>();
		double totVoyageUtil=0;
		int noOfVoyages=0;
		DecimalFormat df = new DecimalFormat("#.##");
		try{
			voyageList=jdbcTemplate.query(DashBoardQueryUtil.LAST_5_VOYAGES,new Object[]{serviceId},new BeanPropertyRowMapper<>(AdministratorBean.class));
			for(AdministratorBean voyageBean: voyageList){
				voyageId=voyageBean.getVoyage();
				portList=jdbcTemplate.query(DashBoardQueryUtil.SELECT_PORT_LIST,new Object[]{voyageId},new BeanPropertyRowMapper<>(AdministratorBean.class));
				for(AdministratorBean portBean : portList){
					try{
					int cob=jdbcTemplate.queryForObject(DashBoardQueryUtil.GET_COB,new Object[]{voyageId,voyageId,portBean.getPortSequence(),voyageId,voyageId,portBean.getPortSequence()},Integer.class);
					if(cob >0 && voyageBean.getVesselCapacity() != null && voyageBean.getVesselCapacity() >0)
					portUtils+=calculateUtilization(cob,voyageBean.getVesselCapacity());
					}catch(EmptyResultDataAccessException em){}
					if(portUtils >0 && portList.size()>0){
						totVoyageUtil+=portUtils/portList.size();
						noOfVoyages++;portUtils=0;
					}
				}
				/*if(portUtils >0){
					chartMeasures.add(Double.parseDouble(portUtils+""));
					chartLabel.add(voyageId);
					portUtils=0;
				}*/
				if(totVoyageUtil>0 && noOfVoyages>0){
					double avg=totVoyageUtil/noOfVoyages;
					chartMeasures.add(Double.parseDouble(df.format(avg)));
					chartLabel.add(voyageId);
					noOfVoyages=0;totVoyageUtil=0;
				}
			}
			chartBean.setChartLabel(chartLabel);
			chartBean.setChartMeasures(chartMeasures);
		}catch(Exception e){
			e.printStackTrace();
		}
		return chartBean;
	}

	@Override
	public List<SelectivityBean> getServiceList() {
		List<SelectivityBean> serviceList=new ArrayList<>();
		try{
			serviceList=jdbcTemplate.query(DashBoardQueryUtil.SECTOR_LIST,new BeanPropertyRowMapper<>(SelectivityBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return serviceList;
	}

	@Override
	public ChartBean getVoyageCostingChart() {
		ChartBean costBean = new ChartBean();
		try{
		List<AdministratorBean> voyageCostingList=jdbcTemplate.query(DashBoardQueryUtil.VOYAGE_COSTING,new BeanPropertyRowMapper<>(AdministratorBean.class));
 		for(AdministratorBean voyageCost : voyageCostingList){
 			costBean.addChartLabel(voyageCost.getVoyage());
 			costBean.addchartMesures(voyageCost.getTotalVoyageCost());
 		}
		}catch(Exception e){
			e.printStackTrace();
		}
 		
		return costBean;
	}
	
	@Override
	public List<SelectivityBean> getLoadingVesselList() {
		List<SelectivityBean> vesselList=new ArrayList<>();
		try{
			vesselList=jdbcTemplate.query(DashBoardQueryUtil.SELECT_LOADING_VESSEL_LIST,new BeanPropertyRowMapper<>(SelectivityBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return vesselList;
	}
	
	@Override
	public ChartBean getVesselPerformance(String vesselId) {
		ChartBean chartBean=new ChartBean();
		String voyageId="";double portUtils=0;
		List<AdministratorBean> voyageList=new ArrayList<>();
		List<AdministratorBean> portList=new ArrayList<>();
		List<Double> chartMeasures =new ArrayList<>();
		List<String> chartLabel = new ArrayList<>();
		double totVoyageUtil=0;
		int noOfVoyages=0;
		DecimalFormat df = new DecimalFormat("#.##");
		try{
			voyageList=jdbcTemplate.query(DashBoardQueryUtil.SELECT_LOADING_VESSEL_VOYAGE_LIST,new Object[]{vesselId},new BeanPropertyRowMapper<>(AdministratorBean.class));
			for(AdministratorBean voyageBean: voyageList){
				voyageId=voyageBean.getVoyage();
				portList=jdbcTemplate.query(DashBoardQueryUtil.SELECT_PORT_LIST,new Object[]{voyageId},new BeanPropertyRowMapper<>(AdministratorBean.class));
				for(AdministratorBean portBean : portList){
					try{
					int cob=jdbcTemplate.queryForObject(DashBoardQueryUtil.GET_COB,new Object[]{voyageId,voyageId,portBean.getPortSequence(),voyageId,voyageId,portBean.getPortSequence()},Integer.class);
					if(cob >0 && voyageBean.getVesselCapacity() != null && voyageBean.getVesselCapacity() >0)
					portUtils+=calculateUtilization(cob,voyageBean.getVesselCapacity());
					}catch(EmptyResultDataAccessException em){}
					if(portUtils >0 && portList.size()>0){
						totVoyageUtil+=portUtils/portList.size();
						noOfVoyages++;portUtils=0;
					}
				}
				if(totVoyageUtil>0 && noOfVoyages>0){
					double avg=totVoyageUtil/noOfVoyages;
					chartMeasures.add(Double.parseDouble(df.format(avg)));
					chartLabel.add(voyageId);
					noOfVoyages=0;totVoyageUtil=0;
				}
			}
			chartBean.setChartLabel(chartLabel);
			chartBean.setChartMeasures(chartMeasures);
		}catch(Exception e){
			e.printStackTrace();
		}
		return chartBean;
	}
	
	@Override
	public ChartBean getVoyagePerformanceList(String vesselId) {
		ChartBean chartBean=new ChartBean();
		List<Double> chartMeasures =new ArrayList<>();
		List<String> chartLabel = new ArrayList<>();
		try{
			try{
				SelectivityBean minVoyage=jdbcTemplate.queryForObject(DashBoardQueryUtil.SELECT_MIN_VESSEL_PROFIT_LOSS,new BeanPropertyRowMapper<>(SelectivityBean.class), vesselId);
				chartLabel.add(minVoyage.getId());
				chartMeasures.add(Double.valueOf(minVoyage.getText()));
			}catch(EmptyResultDataAccessException ex){}
			try{
				SelectivityBean maxVoyage=jdbcTemplate.queryForObject(DashBoardQueryUtil.SELECT_MAX_VESSEL_PROFIT_LOSS,new BeanPropertyRowMapper<>(SelectivityBean.class), vesselId);
				chartLabel.add(maxVoyage.getId());
				chartMeasures.add(Double.valueOf(maxVoyage.getText()));
			}catch(EmptyResultDataAccessException ex){}
			chartBean.setChartLabel(chartLabel);
			chartBean.setChartMeasures(chartMeasures);
		}catch(Exception e){
			e.printStackTrace();
		}
		return chartBean;
	}

	@Override
	public List<SelectivityBean> getCapacityVesselList() {
		List<SelectivityBean> vesselList = jdbcTemplate.query(DashBoardQueryUtil.SELECT_CAPACITY_VESSEL, new BeanPropertyRowMapper<>(
				SelectivityBean.class));
		return vesselList;
	}

	@Override
	public List<SelectivityBean> getApprovedVoyageList(String userId) {
		List<SelectivityBean> voyageList=new ArrayList<>();
		try{
			voyageList=jdbcTemplate.query(DashBoardQueryUtil.SELECT_APPROVED_VOYAGE_LIST,new Object[]{userId},new BeanPropertyRowMapper<>(SelectivityBean.class));	
		}catch(Exception e){
			e.printStackTrace();
		}
		return voyageList;
	}

	@Override
	public List<CsrDepartmentBean> getDescriptionCount(String query) {
		List<CsrDepartmentBean> list = new ArrayList<>();
		try{
			list = jdbcTemplate.query(DashBoardQueryUtil.GET_DESCRIPTION_COUNT+query, new BeanPropertyRowMapper<>(CsrDepartmentBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public Integer getLoginDateDiff(String userId) {
		DashBoardResultBean rbean=new DashBoardResultBean();
		int id =0;
		try{
		//	if(bean.getTransdtlid()!=null && bean.getTransdtlid() !=""){
		
			//String a[]=bean.getTransdtlid().split(",");
			//for(int i=0;i<a.length;i++){
			id = jdbcTemplate.queryForObject(DashBoardQueryUtil.LOGINQUERY_Datediff_COUNT,new Object[] { userId }, Integer.class);
			rbean.setCount(id);	
			 
				
				//jdbcTemplate.update(DashBoardQueryUtil.UPDATE_TDSL_HOLD,new Object[]{bean.isHoldbut(),a[i]});
		//	}
			
		//	}
			rbean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
			rbean.setSuccess(false);
		}
		return id;
	}
	@Override
	public List<PurchaseInvoiceListBean> DashBoardListCh(){
		// TODO Auto-generated method stub
		List<PurchaseInvoiceListBean> purInvLstListBean = new ArrayList<>();
		String str = "";
		List<Map<String, Object>> rows = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetPurchaseInvoiceHdrList_draft_DAshboard, new Object[] { });
			for (Map row : rows) {
				PurchaseInvoiceListBean objPurchaseInvoiceBean = new PurchaseInvoiceListBean();
				objPurchaseInvoiceBean.setPurchaseDraftNo((String) row.get("purchaseDraftNo"));
				objPurchaseInvoiceBean.setDraftMode((String) row.get("draftMode"));
				objPurchaseInvoiceBean.setPuchaseInvoiceDate((String) row.get("puchaseInvoiceDate"));
				objPurchaseInvoiceBean.setPurchaseOrderNo((String) row.get("purchaseNo"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplier"));
				objPurchaseInvoiceBean.setUrIsDelete((String) row.get("urIsDelete"));
				objPurchaseInvoiceBean.setUrIsEdit((String) row.get("urIsEdit"));
				objPurchaseInvoiceBean.setUrIsPrint((String) row.get("urIsPrint"));
				objPurchaseInvoiceBean.setUrIsView((String) row.get("urIsView"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplierName"));
				objPurchaseInvoiceBean.setBcTotal(((BigDecimal) row.get("bcAmount")).doubleValue());
				objPurchaseInvoiceBean.setTcTotal(((BigDecimal) row.get("tcAmount")).doubleValue());
				objPurchaseInvoiceBean.setPartyInvoiceNo((String) row.get("partyInvoiceNo"));
				objPurchaseInvoiceBean.setPartyInvoiceDate((String) row.get("partyInvoiceDate"));
				objPurchaseInvoiceBean.setCompany((String) row.get("company"));
				objPurchaseInvoiceBean.setCurrency((String) row.get("currency"));
				objPurchaseInvoiceBean.setExchangeRate(((BigDecimal) row.get("exgRate")).doubleValue());
				objPurchaseInvoiceBean.setDescription((String) row.get("description"));
				objPurchaseInvoiceBean.setDueDate((String) row.get("dueDate"));
				objPurchaseInvoiceBean.setCharterHire((String) row.get("charterHire"));
				objPurchaseInvoiceBean.setCharterName((String) row.get("charterName"));
				objPurchaseInvoiceBean.setVesselName((String) row.get("vesselName"));
				objPurchaseInvoiceBean.setStatemnetCode((String) row.get("statemnetCode"));
				
				objPurchaseInvoiceBean.setLoginCompany(userDetails.getCompanyCode());
				objPurchaseInvoiceBean.setLoginId(userDetails.getUserId());
				purInvLstListBean.add(objPurchaseInvoiceBean);
			}

		} catch(Exception e){
			e.printStackTrace();
		}
		return purInvLstListBean;
	}

	@Override
	public List<PurchaseInvoiceListBean> DashBoardListsurveyorPOList(){
		// TODO Auto-generated method stub
		List<PurchaseInvoiceListBean> purInvLstListBean = new ArrayList<>();
		String str = "";
		List<Map<String, Object>> rows = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			rows = jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.sGetPurchaseInvoiceHdrList_draft_SOP, new Object[] { });
			for (Map row : rows) {
				PurchaseInvoiceListBean objPurchaseInvoiceBean = new PurchaseInvoiceListBean();
				objPurchaseInvoiceBean.setPurchaseDraftNo((String) row.get("purchaseDraftNo"));
				objPurchaseInvoiceBean.setDraftMode((String) row.get("draftMode"));
				objPurchaseInvoiceBean.setPuchaseInvoiceDate((String) row.get("puchaseInvoiceDate"));
				objPurchaseInvoiceBean.setPurchaseOrderNo((String) row.get("purchaseNo"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplier"));
				objPurchaseInvoiceBean.setUrIsDelete((String) row.get("urIsDelete"));
				objPurchaseInvoiceBean.setUrIsEdit((String) row.get("urIsEdit"));
				objPurchaseInvoiceBean.setUrIsPrint((String) row.get("urIsPrint"));
				objPurchaseInvoiceBean.setUrIsView((String) row.get("urIsView"));
				objPurchaseInvoiceBean.setSupplier((String) row.get("supplierName"));
				objPurchaseInvoiceBean.setBcTotal(((BigDecimal) row.get("bcAmount")).doubleValue());
				objPurchaseInvoiceBean.setTcTotal(((BigDecimal) row.get("tcAmount")).doubleValue());
				objPurchaseInvoiceBean.setPartyInvoiceNo((String) row.get("partyInvoiceNo"));
				objPurchaseInvoiceBean.setPartyInvoiceDate((String) row.get("partyInvoiceDate"));
				objPurchaseInvoiceBean.setCompany((String) row.get("company"));
				objPurchaseInvoiceBean.setCurrency((String) row.get("currency"));
				objPurchaseInvoiceBean.setExchangeRate(((BigDecimal) row.get("exgRate")).doubleValue());
				objPurchaseInvoiceBean.setDescription((String) row.get("description"));
				objPurchaseInvoiceBean.setDueDate((String) row.get("dueDate"));
				objPurchaseInvoiceBean.setPurchaseOrderNo((String) row.get("purchaseOrderNo"));
				objPurchaseInvoiceBean.setVesselName((String) row.get("vesselName"));
				objPurchaseInvoiceBean.setVoyageName((String) row.get("voyage"));
				
				objPurchaseInvoiceBean.setLoginCompany(userDetails.getCompanyCode());
				objPurchaseInvoiceBean.setLoginId(userDetails.getUserId());
				purInvLstListBean.add(objPurchaseInvoiceBean);
			}

		} catch(Exception e){
			e.printStackTrace();
		}
		return purInvLstListBean;
	}
	@Override
	public List<TransModifyBean> getTBLPendingTDR() {
		List<TransModifyBean> list = new ArrayList<>();
		String query=DashBoardQueryUtil.GET_TBL_PENDING_APPROVAL;		 
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isagent=userDetails.isAgent();
		 String portstr=userDetails.getUserPortStr(); 
		  
		 
		 query = "select   * from ("+query+" ) A";
		 //System.out.println(query);
		 list = jdbcTemplate.query(query, new Object[] {}, new BeanPropertyRowMapper<>(
				 TransModifyBean.class));
		return list;
	}


	@Override
	public ChartBean getcountforpieDate(String date) {
		
		ChartBean bean = new ChartBean();
		int count1 =0;
		int count2 =0;
		try{
			//count1 = jdbcTemplate.queryForObject(DashBoardQueryUtil.total_count_for_date  ,new Object[] { date },Integer.class);
			count1 = jdbcTemplate.queryForObject(DashBoardQueryUtil.total_count_for_date_new ,new Object[] { date },Integer.class);
			bean.setCount1(count1);
			
			//count2 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_date  ,new Object[] { date,date },Integer.class);
			count2 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_date_new,new Object[] { date },Integer.class);
			bean.setCount2(count2);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return bean;
	}


	@Override
	public ChartBean getcountforpieYearweek(String year, String week) {
		ChartBean bean = new ChartBean();
		int count1 =0;
		int count2 =0;
		try{
			
			//count1 = jdbcTemplate.queryForObject(DashBoardQueryUtil.total_count_for_week  ,new Object[] { year,week},Integer.class);
			count1 = jdbcTemplate.queryForObject(DashBoardQueryUtil.total_count_for_week_new,new Object[] { year, week, year, week },Integer.class);
			bean.setCount1(count1);
			
			count2 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_year_week ,new Object[] { year,week,year,week },Integer.class);
			bean.setCount2(count2);
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return bean;
	}


	@Override
	public ChartBean getcountforpieYearmonth(String year, String month) {
		ChartBean bean = new ChartBean();
		int count1 =0;
		int count2 =0;
	
		try{
			//count1 = jdbcTemplate.queryForObject(DashBoardQueryUtil.total_count_for_month ,new Object[] { year,month },Integer.class);
			count1 = jdbcTemplate.queryForObject(DashBoardQueryUtil.total_count_for_month_new,new Object[] { year, month, year, month },Integer.class);
			bean.setCount1(count1);
			
			count2 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_year_month,new Object[] { year,month,year,month },Integer.class);
			bean.setCount2(count2);
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return bean;
	}


	@Override
	public ChartBean getcountforpieYear(String year) {
		ChartBean bean = new ChartBean();
		int count1 =0;
		int count2 =0;
		try{
			
			//count1 = jdbcTemplate.queryForObject(DashBoardQueryUtil.total_count_for_year,new Object[] { year},Integer.class);
			count1 = jdbcTemplate.queryForObject(DashBoardQueryUtil.total_count_for_year_new,new Object[] { year, year },Integer.class);
			bean.setCount1(count1);
			
			count2 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_year,new Object[] { year,year } ,Integer.class);
			bean.setCount2(count2);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return bean;
	}


	@Override
	public ChartBean getcountforpieDateam(String date) {
		
		ChartBean bean = new ChartBean();
		int count1 =0;
		int count2 =0;
		int count3 =0;
		try{	
			
			
			bean.setCount1(count1);
			
			//count2 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_date_a  ,new Object[] { date },Integer.class); //auto
			count2 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_date_a_new  ,new Object[] { date },Integer.class); //auto
			bean.setCount2(count2);
			
			//count3 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_date_m  ,new Object[] { date },Integer.class); //manual
			count3 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_date_m_new  ,new Object[] { date },Integer.class); //manual
			bean.setCount3(count3);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return bean;
	}


	@Override
	public ChartBean getcountforpieYearweekam(String year, String week) {
		ChartBean bean = new ChartBean();
		int count1 =0;
		int count2 =0;
		int count3 =0;
		try{
			
			
			bean.setCount1(count1);
			
			//count2 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_year_week_a ,new Object[] { year,week },Integer.class);
			count2 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_year_week_a_new ,new Object[] { year,week },Integer.class);
			bean.setCount2(count2);
			
			//count3 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_year_week_m ,new Object[] { year,week },Integer.class);
			count3 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_year_week_m_new ,new Object[] { year,week },Integer.class);
			bean.setCount3(count3);
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return bean;
	}


	@Override
	public ChartBean getcountforpieYearmontham(String year, String month) {
		ChartBean bean = new ChartBean();
		int count1 =0;
		int count2 =0;
		int count3 =0;
	
		try{
			
			bean.setCount1(count1);
			
			//count2 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_year_month_a,new Object[] { year,month },Integer.class);
			count2 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_year_month_a_new,new Object[] { year,month },Integer.class);
			bean.setCount2(count2);
			
			//count3 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_year_month_m,new Object[] { year,month },Integer.class);
			count3 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_year_month_m_new,new Object[] { year,month },Integer.class);
			bean.setCount3(count3);
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return bean;
	}


	@Override
	public ChartBean getcountforpieYearam(String year) {
		ChartBean bean = new ChartBean();
		int count1 =0;
		int count2 =0;
		int count3 =0;
		try{
			
			bean.setCount1(count1);
			
			//count2 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_year_a,new Object[] { year } ,Integer.class);
			count2 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_year_a_new,new Object[] { year } ,Integer.class);
			bean.setCount2(count2);
			
			//count3 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_year_m,new Object[] { year } ,Integer.class);
			count3 = jdbcTemplate.queryForObject(DashBoardQueryUtil.Based_on_year_m_new,new Object[] { year } ,Integer.class);
			bean.setCount3(count3);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return bean;
	}
	
	
	@Override
	public ChartBean getWeeklyBillingData(String yearId, String fromweek, String toweek) {
		ChartBean bean = new ChartBean(); 
		try {
		List<AdministratorBean> localAmt = jdbcTemplate.query(DashBoardQueryUtil.localAmt, new Object[] { Integer.parseInt(yearId),Integer.parseInt(fromweek),Integer.parseInt(toweek) },
				new BeanPropertyRowMapper<>(AdministratorBean.class));

		List<AdministratorBean> indamt = jdbcTemplate.query(DashBoardQueryUtil.indamt, new Object[] {  Integer.parseInt(yearId),Integer.parseInt(fromweek),Integer.parseInt(toweek) },
				new BeanPropertyRowMapper<>(AdministratorBean.class));
		
		List<AdministratorBean> paamt = jdbcTemplate.query(DashBoardQueryUtil.paamt, new Object[] {   Integer.parseInt(yearId),Integer.parseInt(fromweek),Integer.parseInt(toweek) },
				new BeanPropertyRowMapper<>(AdministratorBean.class));
		
		List<AdministratorBean> singamt = jdbcTemplate.query(DashBoardQueryUtil.singamt, new Object[] {   Integer.parseInt(yearId),Integer.parseInt(fromweek),Integer.parseInt(toweek) },
				new BeanPropertyRowMapper<>(AdministratorBean.class));
		
		List<AdministratorBean> frsamt = jdbcTemplate.query(DashBoardQueryUtil.frsamt, new Object[] {   Integer.parseInt(yearId),Integer.parseInt(fromweek),Integer.parseInt(toweek) },
				new BeanPropertyRowMapper<>(AdministratorBean.class));
		
		List<AdministratorBean> uniamt = jdbcTemplate.query(DashBoardQueryUtil.uniamt, new Object[] {   Integer.parseInt(yearId),Integer.parseInt(fromweek),Integer.parseInt(toweek) },
				new BeanPropertyRowMapper<>(AdministratorBean.class));
		
		List<AdministratorBean> iwssffrsgfsamt = jdbcTemplate.query(DashBoardQueryUtil.iwssffrsgfsamt, new Object[] {  Integer.parseInt(yearId),Integer.parseInt(fromweek),Integer.parseInt(toweek) },
				new BeanPropertyRowMapper<>(AdministratorBean.class));
		

		for (AdministratorBean administratorBean : localAmt) {
			bean.addLocChartLabel(String.valueOf(administratorBean.getWeek()));
			bean.addLocChartMeasures(administratorBean.getAmount());
		}
		
		for (AdministratorBean administratorBean : indamt) {
			bean.addChartLabel(String.valueOf(administratorBean.getWeek()));
			bean.addchartMesures(administratorBean.getAmount());
		}
		
		for (AdministratorBean administratorBean : paamt) {
			bean.addSecChartLabel(String.valueOf(administratorBean.getWeek()));
			bean.addSecChartMeasures(administratorBean.getAmount());
		}
		
		for (AdministratorBean administratorBean : singamt) {
			bean.addSingChartLabel(String.valueOf(administratorBean.getWeek()));
			bean.addSingChartMeasures(administratorBean.getAmount());
		}
		
		for (AdministratorBean administratorBean : frsamt) {
			bean.addFrsChartLabel(String.valueOf(administratorBean.getWeek()));
			bean.addFrsChartMeasures(administratorBean.getAmount());
		}
		
		for (AdministratorBean administratorBean : uniamt) {
			bean.addUniChartLabel(String.valueOf(administratorBean.getWeek()));
			bean.addUniChartMeasures(administratorBean.getAmount());
		}
		for (AdministratorBean administratorBean : iwssffrsgfsamt) {
			bean.addMalChartLabel(String.valueOf(administratorBean.getWeek()));
			bean.addMalChartMeasures(administratorBean.getAmount());
		}
		
		}catch(Exception e){
			e.printStackTrace();
		}
		return bean;
		
	}
	
	@Override
	public DashBoardResultBean getBookingCreatedTdrNotAppr() {
		DashBoardResultBean rbean=new DashBoardResultBean();
		try{
			rbean.setBookingRequestList(jdbcTemplate.query(DashBoardQueryUtil.Booking_created_tdr_not_approved,new Object[]{},new BeanPropertyRowMapper<>(BookingRequest.class)));
			rbean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
			rbean.setSuccess(false);
		}
		return rbean;
	}
	
	@Override
	public DashBoardResultBean saveBkingCreatedtdr(BookingRequest objj) {
		DashBoardResultBean rsBean = new DashBoardResultBean();
		try {
			rsBean.setSuccess(false);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			jdbcTemplate.update(DashBoardQueryUtil.INSERT_EXCEPTION_TO_CLOSE, new Object[] { objj.getVoyage(),objj.getPol(),objj.getPolSequence() , userDetails.getUserId(),objj.getRemarks() });
			rsBean.setSuccess(true);
			if(rsBean.isSuccess()){
				Email email = new Email();
				String from = "support@paragondynamics.in";
				String[] to = {"appsupport@marsaocean.com"};
				String[] bcc = { "support@paragondynamics.in" };
				email.setFromEmailAddress(from);
				email.setToEmailAddress(to);
				email.setBccEmailAddress(bcc);
				email.setSubject("Voyage Allowed To Be Closed Manual");
				StringBuffer sb = new StringBuffer();
				 DateFormat df = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
			       Date dateobj = new Date();
			       
				sb.append("<html><body>");
				sb.append("<div>Dear Team,</div><br><br>");

				sb.append("<div style=\"width:100%\"> The booking with below voyage,pol is made excluded for voyage closing!" + "</b></div><br><br>");
				sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
				//sb.append("<table align='center' border='0' style=\"width: 1398px; max-width: 100%;\">");
				sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px; width:10%;background-color: #800080;\">Voyage</td>" 
						+ "<td style=\"padding: 10px; width:10%;background-color: #800080;\">Sector</td>"
						+ "<td style=\"padding: 10px; width:10%;background-color: #800080;\">POL</td>" 
						+ "<td style=\"padding: 10px; width:10%;background-color: #800080;\">POL Seq.</td>"
						+ "<td style=\"padding: 10px; width:10%;background-color: #800080;\">Reason</td>"
						+ "<td style=\"padding: 10px; width:10%;background-color: #800080;\">Date</td>"
						+ "<td style=\"padding: 10px; width:10%;background-color: #800080;\">User</td>"
						+ "</tr></tbody>");


				sb.append("<tbody style=\"background: #efeded;\">");
				String trTag = "";
				String sTrHtml = "<tr>";
				// sTrHtml +=
				// "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" > "
				// + "<a href=\"";

				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" +objj.getVoyage() + "</td>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objj.getBookSector() + "</td>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objj.getPol() + "</td>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objj.getPolSequence() + "</td>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objj.getRemarks() + "</td>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + df.format(dateobj)  + "</td>");
				sb.append("<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + userDetails.getUserId() +" - "+ userDetails.getUsername() + "</td>");
				//			sb.append("<td style=\"padding: 1px;text-align: center;color: #000;\"></td>");
				sb.append("</tr> ");
				// trTag = trTag + sTrHtml;

				// sb.append(trTag);
				sb.append("</tbody>");
				sb.append("</table>");
				sb.append("</body>");

				sb.append("</table></body></html><br>");

				sb.append("<br>");
				sb.append("<div> </div>");
				sb.append( "<br><br>");

				email.setBodyHtml(sb.toString());
				MailUtility.sendMail(email, "");

			}
		} catch (Exception e) {
			System.out.println(e);
		}
		return rsBean;
	}


	@Override
	public DashBoardResultBean getScheduleversion() {
		DashBoardResultBean rbean=new DashBoardResultBean();
		try{
			rbean.setVersion(jdbcTemplate.queryForObject(DashBoardQueryUtil.GETSCHEDULEVERSION,String.class));
			rbean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
			rbean.setSuccess(false);
		}
		return rbean;
	}

	@Override
	public DashBoardResultBean dashBoardCustomerList(Set<String> visibleWidgets) {
		DashBoardResultBean dashboardResultBean = new DashBoardResultBean();
		try {
			boolean revenueVisible = hasDashboardWidget(visibleWidgets, "TOP_CUSTOMERS_REVENUE");
			boolean volumeVisible = hasDashboardWidget(visibleWidgets, "TOP_CUSTOMERS_VOLUME");
			boolean receivablePayableVisible = hasDashboardWidget(visibleWidgets, "RECEIVABLES_PAYABLES");

			if (volumeVisible) dashboardResultBean.setCustomerVolume(jdbcTemplate.query("select * from fn_dash_top_customers_volume(null, null, 10)", new BeanPropertyRowMapper<ChartBean>(ChartBean.class)));
			if (revenueVisible) dashboardResultBean.setCuslist(jdbcTemplate.query("select * from fn_dash_top_customers_revenue(null, null, 10)", new BeanPropertyRowMapper<ChartBean>(ChartBean.class)));
			// Accounts Receivable and Accounts Payable are aged into slabs; Receivables vs Payables keeps the year view
			if (hasDashboardWidget(visibleWidgets, "ACCOUNTS_RECEIVABLE")) {
				dashboardResultBean.setReceivables(jdbcTemplate.query("select * from fn_dash_receivables_ageing()", new BeanPropertyRowMapper<ChartBean>(ChartBean.class)));
			}
			if (hasDashboardWidget(visibleWidgets, "ACCOUNTS_PAYABLE")) {
				dashboardResultBean.setPayables(jdbcTemplate.query("select * from fn_dash_payables_ageing()", new BeanPropertyRowMapper<ChartBean>(ChartBean.class)));
			}
			if (receivablePayableVisible) {
				dashboardResultBean.setReceivablesList(jdbcTemplate.query("select * from fn_dash_receivables_years(null, null)", new BeanPropertyRowMapper<ChartBean>(ChartBean.class)));
				dashboardResultBean.setPayablesList(jdbcTemplate.query("select * from fn_dash_payables_years(null, null)", new BeanPropertyRowMapper<ChartBean>(ChartBean.class)));
			}
			if (hasDashboardWidget(visibleWidgets, "NEW_CUSTOMERS")) dashboardResultBean.setNewCustomer(jdbcTemplate.query("select * from fn_top_customers_newonboard(null,null,null)", new BeanPropertyRowMapper<ChartBean>(ChartBean.class)));
			if (hasDashboardWidget(visibleWidgets, "BANK_BALANCE")) dashboardResultBean.setBankBalance(jdbcTemplate.query("select * from fn_dash_bank_balance_ason(null, current_date)", new BeanPropertyRowMapper<ChartBean>(ChartBean.class)));
			if (hasDashboardWidget(visibleWidgets, "BILLING_REMITTANCE")) dashboardResultBean.setWeeklyBilling(jdbcTemplate.query("select * from fn_weekly_billing(null,null)", new BeanPropertyRowMapper<ChartBean>(ChartBean.class)));
			if (hasDashboardWidget(visibleWidgets, "REVENUE_EXPENSES")) dashboardResultBean.setTotalRevExp(jdbcTemplate.query("select * from fn_dash_revenue_expenses(null, null)", new BeanPropertyRowMapper<ChartBean>(ChartBean.class)));
			dashboardResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			dashboardResultBean.setSuccess(false);
		}
		return dashboardResultBean;
	}

	private boolean hasDashboardWidget(Set<String> visibleWidgets, String widgetCode) {
		return visibleWidgets != null && visibleWidgets.contains(widgetCode);
	}
	@Override
	public double getbankBalance(String acctHead, String asOn) {
		double amt = 0.0;
		try {
			// closing balance on the As on date (today when blank); ALL means every bank head
			MapSqlParameterSource params = new MapSqlParameterSource()
					.addValue("acctHead", acctHead == null || acctHead.equals("ALL") ? null : acctHead, Types.VARCHAR)
					.addValue("asOn", dashboardDate(asOn), Types.VARCHAR);
			String amt1 = namedParameterJdbcTemplate.queryForObject(
					"select y::text from fn_dash_bank_balance_ason(:acctHead, to_date(:asOn, 'DD/MM/YYYY'))", params, String.class);
			amt = Double.parseDouble(amt1);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return amt;
	}

	/** A dashboard date as dd/mm/yyyy, or null when blank or not a date - null gives the chart's current view. */
	private String dashboardDate(String value) {
		if (value == null) return null;
		String trimmed = value.trim();
		return trimmed.matches("\\d{2}/\\d{2}/\\d{4}") ? trimmed : null;
	}
	
	@Override
	public DashBoardResultBean allList(String date, String toDate, String id, String value, int topLimit, Set<String> visibleWidgets) {
		
		DashBoardResultBean dashboardResultBean =  new DashBoardResultBean();
  		List<ChartBean> cardlist = new ArrayList<>(); 
  		List<ChartBean> cardlist1 = new ArrayList<>(); 

		// From / To arrive as dd/mm/yyyy from the dashboard date pickers; blank means the chart's current view
		MapSqlParameterSource params = new MapSqlParameterSource()
				.addValue("fromDate", dashboardDate(date), Types.VARCHAR)
				.addValue("toDate", dashboardDate(toDate), Types.VARCHAR)
				.addValue("topLimit", topLimit);
		String range = "to_date(:fromDate, 'DD/MM/YYYY'), to_date(:toDate, 'DD/MM/YYYY')";

		try{

			if(id.equals("Revenue")) {
				cardlist = namedParameterJdbcTemplate.query("select * from fn_dash_top_customers_revenue(" + range + ", :topLimit)",
						params, new BeanPropertyRowMapper<>(ChartBean.class));
			}else if(id.equals("volume")){
				cardlist = namedParameterJdbcTemplate.query("select * from fn_dash_top_customers_volume(" + range + ", :topLimit)",
						params, new BeanPropertyRowMapper<>(ChartBean.class));
			}else if(id.equals("newCustomer")){
				cardlist = namedParameterJdbcTemplate.query("select * from fn_top_customers_newonboard(:fromDate, :toDate, '')",
						params, new BeanPropertyRowMapper<>(ChartBean.class));
			}else if(id.equals("Weekly")){
				cardlist = namedParameterJdbcTemplate.query("select * from fn_weekly_billing(" + range + ")",
						params, new BeanPropertyRowMapper<>(ChartBean.class));
 			}else if(id.equals("revenueExp")){
				cardlist = namedParameterJdbcTemplate.query("select * from fn_dash_revenue_expenses(" + range + ")",
						params, new BeanPropertyRowMapper<>(ChartBean.class));
 			}else if(id.equals("receivablesPayables")){
				if (hasDashboardWidget(visibleWidgets, "ACCOUNTS_RECEIVABLE") || hasDashboardWidget(visibleWidgets, "RECEIVABLES_PAYABLES")) {
					cardlist = namedParameterJdbcTemplate.query("select * from fn_dash_receivables_years(" + range + ")",
							params, new BeanPropertyRowMapper<ChartBean>(ChartBean.class));
				}
				if (hasDashboardWidget(visibleWidgets, "RECEIVABLES_PAYABLES")) {
					cardlist1 = namedParameterJdbcTemplate.query("select * from fn_dash_payables_years(" + range + ")",
							params, new BeanPropertyRowMapper<ChartBean>(ChartBean.class));
				}
				dashboardResultBean.setList1(cardlist1);
			}
						dashboardResultBean.setList(cardlist);
			dashboardResultBean.setSuccess(true);
}
		catch(Exception e){
			e.printStackTrace();
			dashboardResultBean.setSuccess(false);
		}

		return dashboardResultBean;
	}


	@Override
	public DashBoardResultBean getSpeedoData(String option, String port, String sector, String fromDate, String toDate, String vesselType) {
		DashBoardResultBean chartBean =  new DashBoardResultBean();
		String where = "";
		String isofirst = "";
		String isoWhere = "";
		String isolast = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	try{
		String agentCondition = " and 1=1";
		vesselType = vesselType.equals("A") ? "" : vesselType;
		if(option.equals("port")){
			if(!port.isEmpty()){
				where = "and pol='"+port+"' group by pol";
			}if(!sector.isEmpty()){
				where = "and sector_id='"+sector+"' group by sector_id";
			}if(!port.isEmpty() && !sector.isEmpty()) {
				where = "and pol='"+port+"' and sector_id='"+sector+"' group by pol,sector_id";
			}
			if (userDetails.isAgent()) {
				if (userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().isEmpty()) {
					agentCondition = "and (pol) in ("+ userDetails.getUserPortStr() +")";
				}
			}
//			String query = "with diff as ( "
//					 + " select ls.voyage_id,v.sector_id ,ls.pol,ls.port_sequence ,ls.sailing_dt,to_char(MAX(ls.approved_dt), 'YYYY-MM-DD HH24:MI:SS') approved_date,COALESCE((date_part('epoch'::text, max(ls.approved_dt)-(ls.sailing_dt) ) / (3600*24)::double precision)::numeric(18,2),0)days from loading_summary ls join voyage v on v.voyage_id =ls.voyage_id where ls.remarks not like '%CA1%' and ls.total_moves >0 and ls.approved_dt is not null "  
//					 + " and ((v.third_party='"+vesselType+"' or null_or_empty('"+vesselType+"'))) group by ls.voyage_id,v.sector_id,ls.pol,ls.port_sequence,ls.sailing_dt),percentage as ( "
//					 + " select voyage_id,sector_id,pol,port_sequence,sailing_dt,days, case when days<=1 then 100 when days>5 then 0 else (5-days)*25 end apprpercentage from diff "
//					 + ")  select (((COUNT(*)  FILTER(where  days<= 1 ))::numeric(18,2)/count(*))*100)::numeric(5,2) as speed from percentage where sailing_dt ::date>=to_date('"+fromDate+"','dd/mm/yyyy') and sailing_dt::date<=to_date('"+toDate+"','dd/mm/yyyy') ";
			
//			Object speed = jdbcTemplate.queryForObject(query + agentCondition + where,new Object[] {},(Double.class));
			Object speed = jdbcTemplate.queryForObject("select * from tdr_ontime_percentage(?,?,?,?,?,?)",new Object[] { fromDate, toDate, sector, vesselType, port,  userDetails.getUserPortStr().replace("'","") }, Double.class);
			chartBean.setSpeed(speed);
//			System.out.println(query + agentCondition + where);
		}else{
			if(!port.isEmpty()){
				isoWhere = " and (ls.pol) in ("+port+") ";
			}if(!sector.isEmpty()){
				isoWhere = " and sector_id='"+sector+"' ";
			}if(!port.isEmpty() && !sector.isEmpty()) {
				isoWhere = " and (ls.pol) in ("+port+") and sector_id='"+sector+"' ";
			}

			if (userDetails.isAgent()) {
				if (userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().isEmpty()) {
					agentCondition = "and (ls.pol) in ("+ userDetails.getUserPortStr() +")";
				}
			}
			
			isofirst = "with diff as (  select ls.voyage_id,v.sector_id ,ls.pol,ls.port_sequence,get_port_iso(ls.pol) portisocode  ,ls.sailing_dt,MAX(ls.approved_dt)  approved_date  "
					+ " from loading_summary ls  join voyage v on v.voyage_id =ls.voyage_id where ls.remarks not like '%CA1%' and ls.total_moves >0"
					+ " and ls.approved_dt is not null and ((v.third_party='"+vesselType+"' or null_or_empty('"+vesselType+"'))) and sailing_dt ::date>=to_date('"+fromDate+"','dd/mm/yyyy') and sailing_dt::date<=to_date('"+toDate+"','dd/mm/yyyy') ";
			
			isolast = "group by ls.voyage_id,v.sector_id ,ls.pol,ls.port_sequence,get_port_iso(ls.pol),ls.sailing_dt "
					+ " ),df2 as ( select *,case   when row_number() over (partition by voyage_id, portisocode order by voyage_id,port_sequence::int) = 1 or  port_sequence::int - lag(port_sequence::int,1,port_sequence::int) over (partition by voyage_id, portisocode order by voyage_id,port_sequence::int) > 1 then 1   else 0 end group_cnt from diff ) "
					+ " ,df3 as ( select sum(group_cnt) over (order by voyage_id, port_sequence::int) as group_nr,* from df2 ) "
					+ " ,df4 as ( select voyage_id as voyage,sector_id as sector,portisocode,group_nr as portseq, max(sailing_dt) OVER (PARTITION BY voyage_id,sector_id,portisocode,group_nr) sailing_dt , "
					+ " max(approved_date) OVER (PARTITION BY voyage_id,sector_id,portisocode,group_nr) approved_date from df3 ) "
					+ " ,df5 as ( "
					+ "select voyage, sector, portisocode, portseq, sailing_dt, approved_date,COALESCE((date_part('epoch'::text, (approved_date)-(sailing_dt ) ) / (3600*24)::double precision)::numeric(18,2),0)days  from df4 group by voyage, sector, portisocode,  portseq, sailing_dt, approved_date "
					+ ")select (((COUNT(*)  FILTER(where  days<= 1 ))::numeric(18,2)/count(*))*100)::numeric(5,2) as speed from df5 ";
			
			Object speed = jdbcTemplate.queryForObject(isofirst + agentCondition + isoWhere + isolast,new Object[] {},(Double.class));
			chartBean.setSpeed(speed);
//			System.out.println(isofirst + agentCondition + isoWhere +isolast);
			
		}
		
	}catch(Exception e){
		e.printStackTrace();
	} 
		return chartBean;
	 
 
	}
	
	@Override
	public List<SelectivityBean> getSectorPort(String service) {
		List<SelectivityBean> lQuotationBean = new ArrayList<>();
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(DashBoardQueryUtil.portBySector +" order by port_id asc",service);

				for (Map row : rows) {
					SelectivityBean bean = new SelectivityBean();
					bean.setId((String) row.get("port_id"));
					bean.setText((String) row.get("port_id"));
					lQuotationBean.add(bean);

				
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in getPort", e);
		}
		return lQuotationBean;
	}

 

	@Override
	public List<DashBoardResultBean> getExceldetail(String option, String port, String sector, String fromDate, String toDate, String vesselType) {
		List<DashBoardResultBean> listbean = new ArrayList<>();
		String where = "";
		String isofirst = "";
		String isoWhere = "";
		String isolast = "";
		String group = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try{
			String agentCondition = " and 1=1";
			vesselType = vesselType.equals("A") ? "" : vesselType;
			if(option.equals("port")){
				if(!port.isEmpty()){
					where = "and pol='"+port+"'";
				} if(!sector.isEmpty()){
					where = "and sector_id='"+sector+"'";
				} if(!port.isEmpty() && !sector.isEmpty()) {
					where = "and pol='"+port+"' and sector_id='"+sector+"'";
				}
				if (userDetails.isAgent()) {
					if (userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().isEmpty()) {
						agentCondition = "and (pol) in ("+ userDetails.getUserPortStr() +")";
					}
				}
				
				String query = "select ls.voyage_id as voyage,v.sector_id sector,ls.pol pol,ls.port_sequence portSeq,to_char(ls.sailing_dt,'dd/mm/yyyy hh24:mi') sailing_dt,to_char(MAX(ls.approved_dt), 'YYYY-MM-DD HH24:MI') approved_date,"
						+ " ls.sailing_dt+interval '1 day' deadLine, COALESCE((date_part('epoch'::text, max(ls.approved_dt)-(ls.sailing_dt+interval '1 day') ) / (3600*24)::double precision)::numeric(18,2),0)days,string_agg(em.emp_name,',') person, "
						+ " case when COALESCE((date_part('epoch'::text, max(ls.approved_dt)-(ls.sailing_dt ) ) / (3600*24)::double precision)::numeric(18,2),0)<=1 then 'Within 24hrs' "
						+ "else 'Exceeded' end as remarks, case when COALESCE((date_part('epoch'::text, max(ls.approved_dt)-(ls.sailing_dt+interval '1 day') ) / (3600*24)::double precision)::numeric(18,2),0)>5 "
						+ "then 0 when COALESCE((date_part('epoch'::text, max(ls.approved_dt)-(ls.sailing_dt ) ) / (3600*24)::double precision)::numeric(18,2),0) <=1 then 100 "
						+ "else (5-(COALESCE((date_part('epoch'::text, max(ls.approved_dt)-(ls.sailing_dt ) ) / (3600*24)::double precision)::numeric(18,2),0)))*25 end as weightagePercentage"
						+ " from loading_summary ls"
						+ " join voyage v on v.voyage_id =ls.voyage_id left join employee_master em on em.emp_id=ls.approved_by  where ls.remarks not like '%CA1%' and ls.total_moves >0 and ls.approved_dt is not null "
						+ " and ((v.third_party='"+vesselType+"' or null_or_empty('"+vesselType+"'))) and sailing_dt ::date>=to_date('"+fromDate+"','dd/mm/yyyy') and sailing_dt::date<=to_date('"+toDate+"','dd/mm/yyyy') ";
				
				group = "group by ls.voyage_id,v.sector_id,ls.pol,ls.port_sequence,ls.sailing_dt";
				listbean = jdbcTemplate.query(query + agentCondition + where + group , new BeanPropertyRowMapper<>(DashBoardResultBean.class)); 
//			 System.out.println(query + agentCondition + where+group);
			}else{
				if(!port.isEmpty()){
					isoWhere = " and (ls.pol) in ("+port+") ";
				} if(!sector.isEmpty()){
					isoWhere = " and sector_id='"+sector+"' ";
				} if(!port.isEmpty() && !sector.isEmpty()) {
					isoWhere = " and (ls.pol) in ("+port+") and sector_id='"+sector+"' ";
				}
				if (userDetails.isAgent()) {
					if (userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().isEmpty()) {
						agentCondition = "and (ls.pol) in ("+ userDetails.getUserPortStr() +")";
					}
				}
				isofirst = " with diff as ( "
						+ "select ls.voyage_id,v.sector_id ,ls.pol,ls.port_sequence,get_port_iso(ls.pol) portisocode,ls.sailing_dt,  MAX(ls.approved_dt)  approved_date,  "
						+ "string_agg(distinct em.emp_name,',') person  from loading_summary ls  join voyage v on v.voyage_id =ls.voyage_id left join employee_master em on "
						+ " em.emp_id=ls.approved_by  where ls.remarks not like '%CA1%' and ls.total_moves >0 "
						+ " and ls.approved_dt is not null and ((v.third_party='"+vesselType+"' or null_or_empty('"+vesselType+"'))) and sailing_dt ::date>=to_date('"+fromDate+"','dd/mm/yyyy') and sailing_dt::date<=to_date('"+toDate+"','dd/mm/yyyy')  ";
				
				isolast = "group by ls.voyage_id,v.sector_id ,ls.pol,ls.port_sequence,get_port_iso(ls.pol),ls.sailing_dt ),df2 as ( "
						+ "select *,case   when row_number() over (partition by voyage_id, portisocode order by voyage_id,port_sequence::int) = 1 or  port_sequence::int - lag(port_sequence::int,1,port_sequence::int) over (partition by voyage_id, portisocode order by voyage_id,port_sequence::int) > 1 then 1   else 0 end group_cnt from diff "
						+ "),df3 as ( "
						+ "select sum(group_cnt) over (order by voyage_id, port_sequence::int) as group_nr,* from df2 "
						+ "),df4 as ( "
						+ " select voyage_id as voyage,sector_id as sector,portisocode,group_nr as portseq, max(sailing_dt) OVER (PARTITION BY voyage_id,sector_id,portisocode,group_nr) sailing_dt ,"
						+ " max(approved_date) OVER (PARTITION BY voyage_id,sector_id,portisocode,group_nr) approved_date,person from df3"
						+ ") ,df5 as ( "
						+ " select voyage, sector, portisocode, portseq, sailing_dt, approved_date,string_agg(distinct person,',') as person from df4 group by voyage, sector, portisocode, "
						+ "portseq, sailing_dt, approved_date "
						+ " ) select voyage, sector, portisocode, portseq, to_char(sailing_dt,'dd/mm/yyyy hh24:mi') sailing_dt, to_char(approved_date,'dd/mm/yyyy hh24:mi') approved_date,person, sailing_dt+interval '1 day' deadLine, COALESCE((date_part('epoch'::text, (approved_date)-(sailing_dt+interval '1 day') ) / (3600*24)::double precision)::numeric(18,2),0)days,"
						+ "case when COALESCE((date_part('epoch'::text, max(approved_date)-(sailing_dt ) ) / (3600*24)::double precision)::numeric(18,2),0)<=1 then 'Within 24hrs' else 'Exceeded' "
						+ "end as remarks, case when COALESCE((date_part('epoch'::text, max(approved_date)-(sailing_dt ) ) / (3600*24)::double precision)::numeric(18,2),0)>5 then 0 when "
						+ "COALESCE((date_part('epoch'::text, max(approved_date)-(sailing_dt ) ) / (3600*24)::double precision)::numeric(18,2),0) <=1 then 100 "
						+ "else (5-(COALESCE((date_part('epoch'::text, max(approved_date)-(sailing_dt) ) / (3600*24)::double precision)::numeric(18,2),0)))*25 end as weightagePercentage from df5 "
						+ " group by voyage,sector,portisocode,portseq,sailing_dt,approved_date,df5.person";
				
				listbean = jdbcTemplate.query(isofirst + agentCondition + isoWhere +isolast, new BeanPropertyRowMapper<>(DashBoardResultBean.class)); 
//				System.out.println(isofirst + agentCondition + isoWhere +isolast);
				 
				
			}
 

		} catch (Exception e) {
			e.printStackTrace();
		}

		return listbean;  
	}


	@Override
	public DashBoardResultBean getRVCSpeedoData(String range, String sector, String fromDate, String toDate, String vslType) {
		DashBoardResultBean chartBean = new DashBoardResultBean();
		try {
			vslType = vslType.equals("A") ? "" : vslType;
			String query = "select * from rvc_completion_percentage('" + fromDate + "','" + toDate + "','" + sector + "'," + range + ",'" + vslType + "')";
//			System.out.println("ADDED RVC SPEEDOMETER QUERY : " + query);

			double speed = jdbcTemplate.queryForObject(query, Double.class);
			chartBean.setSpeed(speed);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return chartBean;

	}


	@Override
	public List<DashBoardResultBean> generateRVCSpeedoExcel(String sector, String fromDate, String toDate, String range,String vslType) {
		List<DashBoardResultBean> listbean = new ArrayList<>();
		int day =0;
 		try { 
 			vslType = vslType.equals("A") ? "" : vslType;
 			if(range.equalsIgnoreCase("1")){
 				day = 0;
 			}else if(range.equalsIgnoreCase("2")){
 				day = 1;
 			}else if(range.equalsIgnoreCase("3")){
 				day = 2;
 			}
				String query = "with voydt as ( "
						+ "select v.voyage_id ,v.sch_start_date ,v.sch_end_date,vw_get_voyage_completion_dt eosp, case when v.sch_start_date ::date>=to_date('01/01/2024','dd/mm/yyyy') and v.vessel_optr ='MARSALINER' then 'S' "
						+ " when v.sch_start_date ::date>=to_date('01/01/2024','dd/mm/yyyy') and v.vessel_optr <>'MARSALINER'then 'T' "
						+ " else v.third_party end as third_partycal from voyage v , vw_get_voyage_completion_dt(v.voyage_id) "
						+ " where vw_get_voyage_completion_dt between to_date('"+fromDate+"','dd/mm/yyyy') and to_date('"+toDate+"','dd/mm/yyyy') "
						+ " and (v.sector_id='"+sector+"' or null_or_empty('"+sector+"')) "
//						+ " and (v.third_party='"+vslType+"' or null_or_empty('"+vslType+"')) "
						+ "),voydtls as ( "
						+ " select  voydt.voyage_id ,sch_start_date ,sch_end_date, nvl_tmpstmp(off_hire_from,eosp) eosp from voydt "
						+ " left join (select voyage_id,off_hire_from from off_hire oh where voyagereturned ='N' and vesselreturned = 'Y') offhire on offhire.voyage_id = voydt.voyage_id "
						+ " where voydt.third_partycal ='"+vslType+"' or null_or_empty('"+vslType+"') "
						+ " ),f1 as ( "
						+"select voyage_id as voyage ,sch_start_date ,sch_end_date,eosp,avt.created_on, "
						+ " 	case WHEN EXTRACT(DOW FROM eosp) = 5 AND EXTRACT(HOUR FROM eosp) >= 12 "
						+ "	THEN eosp::date + INTERVAL '3 days' + INTERVAL '18 hours' "
						+ "WHEN EXTRACT(DOW FROM eosp) = 6 "
						+ "	THEN eosp::date + INTERVAL '2 day' + INTERVAL '18 hours' "
						+ "WHEN EXTRACT(DOW FROM eosp) = 0 AND EXTRACT(HOUR FROM eosp) < 18 "
						+ "	THEN eosp::date + INTERVAL '1 day 18 hours' "
						+ "ELSE eosp+ INTERVAL '24 hours' end as calculatedEosp, "
						+ "em.emp_name person, coalesce(avt.delay_reason, '-') as voyageClosingDelayReason from voydtls join actual_voyage_time avt on avt.voyage_no =voydtls.voyage_id  left join employee_master em on em.emp_id=avt.created_by "
						+ ") "
						+ "select voyage ,sch_start_date ,sch_end_date, eosp,to_char(created_on,'yyyy-mm-dd hh24:mi:ss') created_date,calculatedEosp+INTERVAL '"+day+" day' deadline  ,person , COALESCE((date_part('epoch'::text, created_on-(calculatedEosp+INTERVAL '"+day+" day')) / (3600*24)::double precision)::numeric(18,2),0) as days, voyageClosingDelayReason "
						+ "from f1 order by days desc";
 				
				listbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(DashBoardResultBean.class)); 
//			 System.out.println(query);  
		} catch (Exception e) {
			e.printStackTrace();
		} 
		return listbean;  
	}


	@Override
	public List<DashBoardResultBean> getRVCWorstPerformers(String sector, String fromDate, String toDate, String range, String vslType) {
		List<DashBoardResultBean> listbean = new ArrayList<>();
		int day =0;
 		try { 
 			vslType = vslType.equals("A") ? "" : vslType;
 			if(range.equalsIgnoreCase("1")){
 				day = 0;
 			}else if(range.equalsIgnoreCase("2")){
 				day = 1;
 			}else if(range.equalsIgnoreCase("3")){
 				day = 2;
 			}
				String query = "with voydt as ( "
						+ "select v.voyage_id ,v.sch_start_date ,v.sch_end_date,vw_get_voyage_completion_dt eosp, "
						+ " case when v.sch_start_date ::date>=to_date('01/01/2024','dd/mm/yyyy') and v.vessel_optr ='MARSALINER' then 'S'  "
						+ " when v.sch_start_date ::date>=to_date('01/01/2024','dd/mm/yyyy') and v.vessel_optr <>'MARSALINER'then 'T' "
						+ " else v.third_party end as third_partycal  from voyage v , vw_get_voyage_completion_dt(v.voyage_id) "
						+ " where vw_get_voyage_completion_dt between to_date('"+fromDate+"','dd/mm/yyyy') and to_date('"+toDate+"','dd/mm/yyyy') "
						+ " and (v.sector_id='"+sector+"' or null_or_empty('"+sector+"')) "
//						+ " and (v.third_party='"+vslType+"' or null_or_empty('"+vslType+"')) "
						+ "),voydtls as ( "
						+ "select  voydt.voyage_id ,sch_start_date ,sch_end_date, nvl_tmpstmp(off_hire_from,eosp) eosp from voydt "
						+ " left join (select voyage_id,off_hire_from from off_hire oh where voyagereturned ='N'  and vesselreturned = 'Y') offhire on offhire.voyage_id = voydt.voyage_id "
						+ " where voydt.third_partycal='"+vslType+"' or null_or_empty('"+vslType+"') "
						+ "),f1 as ( "
						+"select voyage_id as voyage ,sch_start_date ,sch_end_date,eosp,avt.created_on, "
						+ " 	case WHEN EXTRACT(DOW FROM eosp) = 5 AND EXTRACT(HOUR FROM eosp) >= 12 "
						+ "	THEN eosp::date + INTERVAL '3 days' + INTERVAL '18 hours' "
						+ "WHEN EXTRACT(DOW FROM eosp) = 6 "
						+ "	THEN eosp::date + INTERVAL '2 day' + INTERVAL '18 hours' "
						+ "WHEN EXTRACT(DOW FROM eosp) = 0 AND EXTRACT(HOUR FROM eosp) < 18 "
						+ "	THEN eosp::date + INTERVAL '1 day 18 hours' "
						+ "ELSE eosp+ INTERVAL '24 hours' end as calculatedEosp, "
						+ "em.emp_name person  from voydtls join actual_voyage_time avt on avt.voyage_no =voydtls.voyage_id  left join employee_master em on em.emp_id=avt.created_by "
						+ ") "
						+ "select voyage ,sch_start_date ,sch_end_date, eosp,to_char(created_on,'yyyy-mm-dd hh24:mi:ss') created_date,calculatedEosp+INTERVAL '"+day+" day' deadline  ,person , COALESCE((date_part('epoch'::text, created_on-(calculatedEosp+INTERVAL '"+day+" day')) / (3600*24)::double precision)::numeric(18,2),0) as days "
						+ "from f1 order by days desc limit 10";
 				
				listbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(DashBoardResultBean.class)); 
//			 System.out.println("ADDED LOG : " + query);  
		} catch (Exception e) {
			e.printStackTrace();
		} 
		return listbean;  
	}
	


	@Override
	public List<DashBoardResultBean> getRVCWorstPerformersUserWise(String sector, String fromDate, String toDate, String range, String vslType) {
		List<DashBoardResultBean> listbean = new ArrayList<>();
		int day =0;
		
		try {
			vslType = vslType.equals("A") ? "" : vslType;
 			if(range.equalsIgnoreCase("1")){
 				day = 0;
 			}else if(range.equalsIgnoreCase("2")){
 				day = 1;
 			}else if(range.equalsIgnoreCase("3")){
 				day = 2;
 			}
 			
 			String query = "with voydtls as (select v.voyage_id, v.sch_start_date, v.sch_end_date, vw_get_voyage_completion_dt eosp, "
 					+ "	  case when v.sch_start_date ::date>=to_date('01/01/2024','dd/mm/yyyy') and v.vessel_optr ='MARSALINER' then 'S'  "
 					+ "  when v.sch_start_date ::date>=to_date('01/01/2024','dd/mm/yyyy') and v.vessel_optr <>'MARSALINER'then 'T' "
 					+ "  else v.third_party end as third_partycal from voyage v, vw_get_voyage_completion_dt(v.voyage_id) where vw_get_voyage_completion_dt between to_date('" + fromDate + "', 'dd/mm/yyyy') and to_date('" + toDate + "', 'dd/mm/yyyy') and (v.sector_id = '" + sector + "' or null_or_empty('" + sector + "')) "
// 							+ " and (v.third_party = '" + vslType + "' or null_or_empty('" + vslType + "'))"
 					+ "), f1 as ("
 					+ " select voyage_id as voyage, sch_start_date, sch_end_date, eosp, avt.created_on, case when extract(DOW from eosp) = 5 and extract(hour from eosp) >= 12 "
 					+ " then eosp::date + interval '3 days' + interval '18 hours' when extract(DOW from eosp) = 6 then eosp::date + interval '2 day' + interval '18 hours' "
 					+ " when extract(DOW from eosp) = 0 and extract(hour from eosp) < 18 then eosp::date + interval '1 day 18 hours' else eosp + interval '24 hours' end as calculatedEosp, "
 					+ " em.emp_name person, em.emp_id from voydtls join actual_voyage_time avt on avt.voyage_no = voydtls.voyage_id left join employee_master em on em.emp_id = avt.created_by"
 					+ " where voydtls.third_partycal = '" + vslType + "' or null_or_empty('" + vslType + "') "
 					+ "),  separa as ("
 					+ "select person as empname, emp_id as empid, voyage, coalesce((date_part('epoch'::text, created_on-(calculatedEosp + interval '" + day + " day')) / (3600 * 24)::double precision)::numeric(18, 2), 0) as days from f1 order by days desc"
 					+ "), combain as ("
 					+ "select empname, empid, COUNT(empid) as approvedCount, 'Y' as status from separa where days <= 1 group by empname, empid union select empname, empid, COUNT(empname) as approvedCount, 'N' as status from separa where days > 1 group by empname, empid"
 					+ "),  temp1 as ("
 					+ "select empid, empname, case when status = 'Y' then approvedCount else 0 end onTimeCount, case when status = 'N' then approvedCount else 0 end exceededCount from combain"
 					+ "), temp2 as ("
 					+ "select empname, empid, sum(onTimeCount) as onTimeCount , sum(exceededCount) as exceededCount, sum(onTimeCount) + sum(exceededCount) as totalCount from temp1 group by empid, empname"
 					+ " )  select empname as person, empid as personId, ((exceededCount / totalCount) * 100)::numeric(18, 2) as percentage from temp2 order by percentage desc limit 10";
 					
 			listbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(DashBoardResultBean.class));
// 			System.out.println("Query : " + query);
 					
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return listbean;
	}


	@Override
	public List<DashBoardResultBean> getTdrWorstPerData(String option, String port, String sector, String fromDate, String toDate, String vesselType) {
		List<DashBoardResultBean> listbean = new ArrayList<>();
		String where = "";
		String isofirst = "";
		String isoWhere = "";
		String last = " group by sector_id,pol,port_sequence,sailing_dt,days order by days desc limit 10";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try{
			String agentCondition = " and 1=1";
			vesselType = vesselType.equals("A") ? "" : vesselType;
			if(option.equals("port")){
				if(!port.isEmpty()){
					where = "and pol='"+port+"'";
				} if(!sector.isEmpty()){
					where = "and sector_id='"+sector+"'";
				} if(!port.isEmpty() && !sector.isEmpty()) {
					where = "and pol='"+port+"' and sector_id='"+sector+"'";
				}
				if (userDetails.isAgent()) {
					if (userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().isEmpty()) {
						agentCondition = "and (pol) in ("+ userDetails.getUserPortStr() +")";
					}
				}
				
				String query = "with diff as ( "
						+ "select ls.voyage_id,v.sector_id ,ls.pol,ls.port_sequence ,ls.sailing_dt,to_char(MAX(ls.approved_dt), 'YYYY-MM-DD HH24:MI:SS') approved_date,COALESCE((date_part('epoch'::text, max(ls.approved_dt)-(ls.sailing_dt+interval '1 day') ) / (3600*24)::double precision)::numeric(18,2),0)days from loading_summary ls "
						+ "join voyage v on v.voyage_id =ls.voyage_id where ls.remarks not like '%CA1%' and ls.total_moves >0 and ls.approved_dt is not null "
						+ "and ((v.third_party='"+vesselType+"' or null_or_empty('"+vesselType+"'))) group by ls.voyage_id,v.sector_id,ls.pol,ls.port_sequence,ls.sailing_dt "
						+ "),percentage as ( "
						+ "select voyage_id,sector_id,pol,port_sequence,sailing_dt,days, case when days<=1 then 100 when days>5 then 0 else (5-days)*25 end apprpercentage from diff "
						+ ")select string_agg(voyage_id||'~'||pol, ',') voyage,sector_id,pol,port_sequence,sailing_dt,days as days from percentage   where sailing_dt ::date>=to_date('"+fromDate+"','dd/mm/yyyy') and sailing_dt::date<=to_date('"+toDate+"','dd/mm/yyyy')";
				
//				group = "group by ls.voyage_id,v.sector_id,ls.pol,ls.port_sequence,ls.sailing_dt";
				listbean = jdbcTemplate.query(query + agentCondition + where +last, new BeanPropertyRowMapper<>(DashBoardResultBean.class)); 
//			 System.out.println(query + agentCondition + where + last);
			}else{
				if(!port.isEmpty()){
					isoWhere = " and (percentage.pol) in ("+port+") ";
				} if(!sector.isEmpty()){
					isoWhere = " and sector_id='"+sector+"' ";
				} if(!port.isEmpty() && !sector.isEmpty()) {
					isoWhere = " and (percentage.pol) in ("+port+") and sector_id='"+sector+"' ";
				}
				if (userDetails.isAgent()) {
					if (userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().isEmpty()) {
						agentCondition = "and (percentage.pol) in ("+ userDetails.getUserPortStr() +")";
					}
				}
				isofirst = "with diff as ( "
						+ "select ls.voyage_id,v.sector_id ,ls.pol,ls.port_sequence ,ls.sailing_dt,to_char(MAX(ls.approved_dt), 'YYYY-MM-DD HH24:MI:SS') approved_date,COALESCE((date_part('epoch'::text, max(ls.approved_dt)-(ls.sailing_dt+interval '1 day') ) / (3600*24)::double precision)::numeric(18,2),0)days from loading_summary ls "
						+ "join voyage v on v.voyage_id =ls.voyage_id where ls.remarks not like '%CA1%' and ls.total_moves >0 and ls.approved_dt is not null "
						+ "and ((v.third_party='"+vesselType+"' or null_or_empty('"+vesselType+"'))) group by ls.voyage_id,v.sector_id,ls.pol,ls.port_sequence,ls.sailing_dt "
						+ "),percentage as ( "
						+ "select voyage_id,sector_id,pol,port_sequence,sailing_dt,days, case when days<=1 then 100 when days>5 then 0 else (5-days)*25 end apprpercentage from diff "
						+ ")select string_agg(voyage_id||'~'||pol, ',') voyage,sector_id,pol,port_sequence,sailing_dt,days as days from percentage   where sailing_dt ::date>=to_date('"+fromDate+"','dd/mm/yyyy') and sailing_dt::date<=to_date('"+toDate+"','dd/mm/yyyy')";
				
				 
				
				listbean = jdbcTemplate.query(isofirst + agentCondition + isoWhere + last, new BeanPropertyRowMapper<>(DashBoardResultBean.class)); 
//				System.out.println(isofirst + agentCondition + isoWhere + last);
				 
				
			}
 

		} catch (Exception e) {
			e.printStackTrace();
		}

		return listbean;  
	}


	@Override
	public List<DashBoardResultBean> getTdrWorstChartPortwise(String option, String port, String sector, String fromDate, String toDate, String vesselType) {
		List<DashBoardResultBean> listbean = new ArrayList<>();
		String where = "";
		String isofirst = "";
		String isoWhere = "";
		String last = " group by pol  order by days desc limit 10";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try{
			String agentCondition = " and 1=1";
			vesselType = vesselType.equals("A") ? "" : vesselType;
			if(option.equals("port")){
				if(!port.isEmpty()){
					where = "and pol='"+port+"'";
				} if(!sector.isEmpty()){
					where = "and sector_id='"+sector+"'";
				} if(!port.isEmpty() && !sector.isEmpty()) {
					where = "and pol='"+port+"' and sector_id='"+sector+"'";
				}
				if (userDetails.isAgent()) {
					if (userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().isEmpty()) {
						agentCondition = "and (pol) in ("+ userDetails.getUserPortStr() +")";
					}
				}
				
				String query = "with diff as ( "
						+ "select ls.voyage_id,v.sector_id ,ls.pol,ls.port_sequence ,ls.sailing_dt,to_char(MAX(ls.approved_dt), 'YYYY-MM-DD HH24:MI:SS') approved_date,"
						+ "COALESCE((date_part('epoch'::text, max(ls.approved_dt)-(ls.sailing_dt+interval '1 day') ) / (3600*24)::double precision)::numeric(18,2),0)days "
						+ "from loading_summary ls join voyage v on v.voyage_id =ls.voyage_id where ls.remarks not like '%CA1%' and ls.total_moves >0 "
						+ "and ls.approved_dt is not null and ((v.third_party='"+vesselType+"' or null_or_empty('"+vesselType+"'))) "
						+ "group by ls.voyage_id,v.sector_id,ls.pol,ls.port_sequence,ls.sailing_dt ), "
						+ "percentage as ( "
						+ "select voyage_id,sector_id,pol,port_sequence,sailing_dt,days, case when days<=1 then 100 when days>5 then 0 else (5-days)*25 end apprpercentage from diff "
						+ ") "
						+ "select pol as voyage,avg(days)::numeric(18,2) as days from percentage   where sailing_dt ::date>=to_date('"+fromDate+"','dd/mm/yyyy') and sailing_dt::date<=to_date('"+toDate+"','dd/mm/yyyy')";				
 				listbean = jdbcTemplate.query(query + agentCondition + where +last, new BeanPropertyRowMapper<>(DashBoardResultBean.class)); 
//			 System.out.println(query + agentCondition + where + last);
			}else{
				if(!port.isEmpty()){
					isoWhere = " and (percentage.pol) in ("+port+") ";
				} if(!sector.isEmpty()){
					isoWhere = " and sector_id='"+sector+"' ";
				} if(!port.isEmpty() && !sector.isEmpty()) {
					isoWhere = " and (percentage.pol) in ("+port+") and sector_id='"+sector+"' ";
				}
				if (userDetails.isAgent()) {
					if (userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().isEmpty()) {
						agentCondition = "and (percentage.pol) in ("+ userDetails.getUserPortStr() +")";
					}
				}
				isofirst = "with diff as ( "
						+ "select ls.voyage_id,v.sector_id ,ls.pol,ls.port_sequence ,ls.sailing_dt,to_char(MAX(ls.approved_dt), 'YYYY-MM-DD HH24:MI:SS') approved_date,"
						+ "COALESCE((date_part('epoch'::text, max(ls.approved_dt)-(ls.sailing_dt+interval '1 day') ) / (3600*24)::double precision)::numeric(18,2),0)days "
						+ "from loading_summary ls join voyage v on v.voyage_id =ls.voyage_id where ls.remarks not like '%CA1%' and ls.total_moves >0 "
						+ "and ls.approved_dt is not null and ((v.third_party='"+vesselType+"' or null_or_empty('"+vesselType+"'))) "
						+ "group by ls.voyage_id,v.sector_id,ls.pol,ls.port_sequence,ls.sailing_dt ), "
						+ "percentage as ( "
						+ "select voyage_id,sector_id,pol,port_sequence,sailing_dt,days, case when days<=1 then 100 when days>5 then 0 else (5-days)*25 end apprpercentage from diff "
						+ ") "
						+ "select pol as voyage,avg(days)::numeric(18,2) as days from percentage   where sailing_dt ::date>=to_date('"+fromDate+"','dd/mm/yyyy') and sailing_dt::date<=to_date('"+toDate+"','dd/mm/yyyy')";
				
				  
				listbean = jdbcTemplate.query(isofirst + agentCondition + isoWhere + last, new BeanPropertyRowMapper<>(DashBoardResultBean.class)); 
//				System.out.println(isofirst + agentCondition + isoWhere + last);
				 
				
			}
 

		} catch (Exception e) {
			e.printStackTrace();
		}

		return listbean;  
	}
	
	@Override
	public List<DashBoardResultBean> getTdrWorstChartUserwise(String option, String port, String sector, String fromDate, String toDate, String vesselType) {
		List<DashBoardResultBean> listbean = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			vesselType = vesselType.equals("A") ? "" : vesselType;
			String agent = "";
			if (userDetails.isAgent() && userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().isEmpty()) {
					agent = userDetails.getUserPortStr();
			}

			if(option.equals("port")) {
				// Getting data for the port
				
				listbean = jdbcTemplate.query(DashBoardQueryUtil.GET_WORST_PERF_USER_WISE_PORT, new Object[] { fromDate, toDate, sector, vesselType, agent, port }, new BeanPropertyRowMapper<>(DashBoardResultBean.class));
				
			} else {
				// Getting data for the portISO
				
				listbean = jdbcTemplate.query(DashBoardQueryUtil.GET_WORST_PERF_USER_WISE_PORTISO, new Object[] { fromDate, toDate, sector, vesselType, agent, port }, new BeanPropertyRowMapper<>(DashBoardResultBean.class));
			}
						
		} catch(Exception e) {
			e.printStackTrace();
//			System.out.println("Error while retrieving data");
		}
		
		return listbean;
	}


	@Override
	public DashBoardResultBean getDgPieForTdrCompletion(String fromDate, String toDate, String sector, String port, String option, String vslType) {
		DashBoardResultBean bean = new DashBoardResultBean();
		List<DGstatisticsBean> tdrCompletionList = new ArrayList<>();
		try {
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String agent = "";
 			if (userDetails.isAgent()) {
				if (userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().isEmpty()) {
					agent = userDetails.getUserPortStr();
				}
			}
 			vslType = vslType.equals("A") ? "" : vslType;
 			
 			if(option.equals("port")) {
			    tdrCompletionList = jdbcTemplate.query(DashBoardQueryUtil.GET_TDR_COMPLETION_STATS_PORT, new Object[] {fromDate, toDate, sector, vslType, agent, port}, new BeanPropertyRowMapper<>(DGstatisticsBean.class));
 			} else {
 				tdrCompletionList = jdbcTemplate.query(DashBoardQueryUtil.GET_TDR_COMPLETION_STATS_PORTISO, new Object[] {fromDate, toDate, sector, vslType, agent, port}, new BeanPropertyRowMapper<>(DGstatisticsBean.class));
 			}
			this.addColors(tdrCompletionList);
			bean.setTdrCompletionStats(tdrCompletionList);

		} catch (Exception e) {
			System.out.println("EXCEPTION RAISED WHILE EXECUTING THE QUERY");
			e.printStackTrace();
		}
		return bean;
	}
	
	public void addColors(List<DGstatisticsBean> list) {
		Set<String> colors = new HashSet<>();
		Random randomGenerator = new Random();

		for (DGstatisticsBean obj : list) {
			
			boolean isColorAdded = false;
			String color;
			
			// Check if the newly generated color already available in the set. If it is available, then don't use this color for object. Generate another color.
			do {
				int red = randomGenerator.nextInt(256);
				int blue = randomGenerator.nextInt(256);
				int green = randomGenerator.nextInt(256);
				color = "rgb(" + red + "," + blue + "," + green + ")";
				isColorAdded = colors.add(color);
			} while (!isColorAdded);
			
			obj.setColor(color);
		}

	}
	
	
	// -- Added Month Wise TDR 
	
	@Override
	public List<DashBoardResultBean> getTdrMonthlyWise(String option, String port, String sector, String fromDate, String toDate, String vesselType) {
		String where = "";
		String isofirst = "";
		String isoWhere = "";
		String isolast = "";
		List<DashBoardResultBean> listbean = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String agentCondition = " and 1=1";
			vesselType = vesselType.equals("A") ? "" : vesselType;
			String agent = "";
			if (userDetails.isAgent() && userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().isEmpty()) {
					agent = userDetails.getUserPortStr();
			}

			if(option.equals("port")) {
				// Getting data for the port
				
				listbean = jdbcTemplate.query(DashBoardQueryUtil.GET_WORST_PERF_MONTH_WISE_PORT, new Object[] { fromDate, toDate, sector, vesselType, agent, port }, new BeanPropertyRowMapper<>(DashBoardResultBean.class));
				
			} else {
				if(!port.isEmpty()){
					isoWhere = " and (ls.pol) in ("+port+") ";
				}if(!sector.isEmpty()){
					isoWhere = " and sector_id='"+sector+"' ";
				}if(!port.isEmpty() && !sector.isEmpty()) {
					isoWhere = " and (ls.pol) in ("+port+") and sector_id='"+sector+"' ";
				}

				if (userDetails.isAgent()) {
					if (userDetails.getUserPortStr() != null && !userDetails.getUserPortStr().isEmpty()) {
						agentCondition = "and (ls.pol) in ("+ userDetails.getUserPortStr() +")";
					}
				}
				
				isofirst = "with diff as (  select ls.voyage_id,v.sector_id ,ls.pol,ls.port_sequence,get_port_iso(ls.pol) portisocode  ,ls.sailing_dt,MAX(ls.approved_dt)  approved_date  "
						+ " from loading_summary ls  join voyage v on v.voyage_id =ls.voyage_id where ls.remarks not like '%CA1%' and ls.total_moves >0"
						+ " and ls.approved_dt is not null and ((v.third_party='"+vesselType+"' or null_or_empty('"+vesselType+"'))) and sailing_dt ::date>=to_date('"+fromDate+"','dd/mm/yyyy') and sailing_dt::date<=to_date('"+toDate+"','dd/mm/yyyy') ";
				
				isolast = "group by ls.voyage_id,v.sector_id ,ls.pol,ls.port_sequence,get_port_iso(ls.pol),ls.sailing_dt "
						+ " ),df2 as ( select *,case   when row_number() over (partition by voyage_id, portisocode order by voyage_id,port_sequence::int) = 1 or  port_sequence::int - lag(port_sequence::int,1,port_sequence::int) over (partition by voyage_id, portisocode order by voyage_id,port_sequence::int) > 1 then 1   else 0 end group_cnt from diff ) "
						+ " ,df3 as ( select sum(group_cnt) over (order by voyage_id, port_sequence::int) as group_nr,* from df2 ) "
						+ " ,df4 as ( select voyage_id as voyage,sector_id as sector,portisocode,group_nr as portseq, max(sailing_dt) OVER (PARTITION BY voyage_id,sector_id,portisocode,group_nr) sailing_dt , "
						+ " max(approved_date) OVER (PARTITION BY voyage_id,sector_id,portisocode,group_nr) approved_date from df3 ) "
						+ " ,df5 as ( "
						+ "select voyage, sector, portisocode, portseq, sailing_dt, approved_date,COALESCE((date_part('epoch'::text, (approved_date)-(sailing_dt ) ) / (3600*24)::double precision)::numeric(18,2),0)days  from df4 group by voyage, sector, portisocode,  portseq, sailing_dt, approved_date "
						+ "),monthyear as (select *, extract(year from sailing_dt) sy, extract(month from sailing_dt) sm from df5 order by voyage), daysless as "
						+ "(select COUNT(*) cnt,sy,sm from monthyear where days <= 1 group by sy,sm) select ((((dy.cnt)::numeric(18,2) /  COUNT(*) )::numeric(18,2))* 100)::numeric(5,2) as percentage, " 
						+ "my.sy as year, my.sm as month from monthyear my join daysless dy on my.sy = dy.sy and my.sm = dy.sm group by my.sy, my.sm,dy.cnt";
				
				listbean = jdbcTemplate.query(isofirst + agentCondition + isoWhere + isolast,new Object[] {},new BeanPropertyRowMapper<>(DashBoardResultBean.class));
//				System.out.println("QUERY MONTH WISE PORT ISO " + isofirst + agentCondition + isoWhere +isolast);
				System.out.printf("fromdate : %s -> todate : %s -> sector : %s -> vesselType : %s -> port : %s -> userport : %s", fromDate, toDate, sector, vesselType, port,  userDetails.getUserPortStr().replace("'",""));
				
			}
						
		} catch(Exception e) {
			e.printStackTrace();
			System.out.println("Error while retrieving data");
		}
		
		return listbean;
	}
	
	@Override
	public List<DashBoardResultBean> getRVCMonthWiseStat(String sector, String fromDate, String toDate, String range, String vslType) {
		List<DashBoardResultBean> listbean = new ArrayList<>();
		
		try {
			vslType = vslType.equals("A") ? "" : vslType;
			String query = "select * from get_rvc_performance_month_wise('" + fromDate + "','" + toDate + "','" + sector + "','" + range + "','" + vslType + "')";
			listbean = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(DashBoardResultBean.class));
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return listbean;
	}
	
	
	
	

	@Override
	public List<TdrPendingSailingBean> getTdrPendingSailings(int days) {
		try {
			MapSqlParameterSource params = new MapSqlParameterSource("days", days);
			return namedParameterJdbcTemplate.query(DashBoardQueryUtil.GET_TDR_PENDING_SAILINGS, params,
					new BeanPropertyRowMapper<TdrPendingSailingBean>(TdrPendingSailingBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
			return new ArrayList<TdrPendingSailingBean>();
		}
	}

}
