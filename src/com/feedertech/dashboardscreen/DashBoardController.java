package com.feedertech.dashboardscreen;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.jvreport.JvReportBean;
import com.feedertech.finance.controlscreen.jvreport.JvReportResultBean;
import com.feedertech.finance.controlscreen.jvreport.JvReportService;
import com.feedertech.finance.transaction.approvals.agentCorrection.AgentCorrectionResultBean;
import com.feedertech.finance.transaction.approvals.agentCorrection.AgentCorrectionService;
import com.feedertech.master.user.UserDetail;
import com.feedertech.dashboardscreen.access.DashboardAccessService;
import com.feedertech.master.utilizationReport.UtilizationReportBean;
import com.feedertech.reports.finance.payableAgewise.PayableAgewiseBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequest;

import jxl.write.WritableSheet;
import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@RestController
@RequestMapping("app/dashboard")
@Component("dashboard")
public class DashBoardController {

	@Autowired
	DashBoardService dashBoardService;

	@Autowired
	private DashboardAccessService dashboardAccessService;

	/** Headings inside the Customer Service row; its controller loads the row's shared lists for any of them. */
	private static final String[] CUSTOMER_SERVICE_WIDGETS = { "CSR_WORK_QUEUE", "TS_PENDING_ALLOCATION",
			"CSR_PORT_PENDING_ALLOCATION", "CSR_BOOKING_TDR_NOT_APPROVED", "CSR_BOOKING_ASSIGN_TDR",
			"CSR_TOP_10_NVO_MLO", "CSR_BILLING_PENDING", "CSR_PRICING_QUOTE_NOT_READY",
			"CSR_ACTIVITY_REPORT", "CSR_COMPLETED_VOYAGE" };
	
	@Autowired
	private AgentCorrectionService agentCorrectionService;
	
	@Autowired
	JvReportService objJvReportService;
	
	@Autowired
	ExportLogDAO exportdao;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getVoyageList")
	public DashBoardResultBean getVoyageWithoutBooking() {
        if (!canAccessDashboardWidget(CUSTOMER_SERVICE_WIDGETS)) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		dashBoardResultBean.setCsrDepartmentBeans(dashBoardService.getVoyageWithoutBooking(userId));
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}

	@RequestMapping("/getPendingPorts")
	public DashBoardResultBean getPendingPorts(@RequestParam("pol") String pol,@RequestParam("pod") String pod) {
        if (!canAccessDashboardWidget(CUSTOMER_SERVICE_WIDGETS)) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		CsrDepartmentBean bean=new CsrDepartmentBean();
		bean.setPol(pol);
		bean.setPod(pod);
		dashBoardResultBean.setCsrDepartmentBeans(dashBoardService.getPendingPorts(bean));
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}
	
	@RequestMapping("/getPendingCyfoPorts")
	public DashBoardResultBean getPendingCyfoPorts(@RequestParam("pol") String pol,@RequestParam("pod") String pod) {
        if (!canAccessDashboardWidget(CUSTOMER_SERVICE_WIDGETS)) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		CsrDepartmentBean bean=new CsrDepartmentBean();
		bean.setPol(pol);
		bean.setPod(pod);
		dashBoardResultBean.setCsrDepartmentBeans(dashBoardService.getPendingCyfoPorts(bean));
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}
	
	@RequestMapping("/getlist")
	public AgentCorrectionResultBean getSoaCustomerList() throws Exception {
        if (!canAccessDashboardWidget("CLAIMS_UNBUDGETED_COST")) {
            AgentCorrectionResultBean denied = new AgentCorrectionResultBean();
            denied.setSuccess(false);
            denied.setMessage("You do not have access to this dashboard heading.");
            return denied;
        }
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		String isAgent="False";
		if(userDetails.isAgent()){
			
			isAgent="True";
		}else if ("C0028".equalsIgnoreCase(userDetails.getCompanyCode()) || "C0029".equalsIgnoreCase(userDetails.getCompanyCode())){
			
			isAgent="True";
		}
		
		AgentCorrectionResultBean objSoaCustomerResultBean = new AgentCorrectionResultBean();
		//test
		objSoaCustomerResultBean.setSoaCustomerList(agentCorrectionService.getList());
		objSoaCustomerResultBean.setUserId(userDetails.getEmail());
		objSoaCustomerResultBean.setEmpId(userDetails.getUserId());
		objSoaCustomerResultBean.setUserAgent(isAgent);
		objSoaCustomerResultBean.setSuccess(true);
		return objSoaCustomerResultBean;
	}
	
	@RequestMapping("/showdata")
	public @ResponseBody JvReportResultBean ShowJournerVouchar(@RequestBody JvReportBean bean) throws Exception {
		JvReportResultBean rbean = new JvReportResultBean();
		try {

			rbean = objJvReportService.showJournerVouchar(bean);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rbean;
	}
	
	@RequestMapping("/getPendingCytkPorts")
	public DashBoardResultBean getPendingCytkPorts(@RequestParam("pol") String pol,@RequestParam("pod") String pod) {
        if (!canAccessDashboardWidget(CUSTOMER_SERVICE_WIDGETS)) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		CsrDepartmentBean bean=new CsrDepartmentBean();
		bean.setPol(pol);
		bean.setPod(pod);
		dashBoardResultBean.setCsrDepartmentBeans(dashBoardService.getPendingCytkPorts(bean));
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}
	
	@RequestMapping("/getPendingCycyPorts")
	public DashBoardResultBean getPendingCycyPorts(@RequestParam("pol") String pol,@RequestParam("pod") String pod) {
        if (!canAccessDashboardWidget(CUSTOMER_SERVICE_WIDGETS)) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		CsrDepartmentBean bean=new CsrDepartmentBean();
		bean.setPol(pol);
		bean.setPod(pod);
		dashBoardResultBean.setCsrDepartmentBeans(dashBoardService.getPendingCycyPorts(bean));
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}

	@RequestMapping("/dropdownList")
	public DashBoardResultBean getDropDownList() {
        if (!canAccessDashboardWidget(CUSTOMER_SERVICE_WIDGETS)) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean boardResultBean = new DashBoardResultBean();
		boardResultBean.setVesselNameList(dashBoardService.getVesselNameForAllocation("2015"));
		boardResultBean.setCsrDepartmentBeans(dashBoardService.getNewSchedulesCreated());
		boardResultBean.setSuccess(true);
		return boardResultBean;
	}

	@RequestMapping("/getVesselAllocation")
	public DashBoardResultBean getVesselAllocation(@RequestParam("vesselId") String vesselId, @RequestParam("year") String voyageId) {
        if (!canAccessDashboardWidget(CUSTOMER_SERVICE_WIDGETS)) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setChartBean(dashBoardService.getVesselAllocationLIst(vesselId, voyageId));
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}

	@RequestMapping("/getNewSchedules")
	public DashBoardResultBean getNewSchedules() {
        if (!canAccessDashboardWidget(CUSTOMER_SERVICE_WIDGETS)) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setCsrDepartmentBeans(dashBoardService.getNewSchedulesCreated());
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;

	}

	@RequestMapping("/getBooking")
	public DashBoardResultBean getBooking(@RequestParam("year") String year) {
        if (!canAccessDashboardWidget(CUSTOMER_SERVICE_WIDGETS)) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		userDetails.getEmail();
		dashBoardResultBean.setChartBean(dashBoardService.getBookingBasedLoading(userId, year));
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}

	@RequestMapping("/getScheduleMailLog")
	public DashBoardResultBean getScheduleMailLog() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userEmailId = userDetails.getEmail();
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setMailCount(dashBoardService.getTodoCount(userEmailId));
		dashBoardResultBean.setScheduleMailLogList(dashBoardService.getScheduleMailLog(userEmailId));
		dashBoardResultBean.setSuccess(dashBoardService.updateTodoStatus(dashBoardResultBean.getScheduleMailLogList()));
		return dashBoardResultBean;
	}

	@RequestMapping("/getBunkerPOpendingApproval")
	public DashBoardResultBean getBunkerPOpendingApproval() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userEmailId = userDetails.getEmail();
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		if (userDetails.getUserId().equalsIgnoreCase("M001") || userDetails.getUserId().equalsIgnoreCase("E006")) {
			dashBoardResultBean.setMessage("Hi "+userDetails.getUsername()+"!");
			dashBoardResultBean.setMailCount(dashBoardService.getbunkerPOpendingAppCount(userDetails.getUserId()));
			dashBoardResultBean.setSuccess(true);
		} else {
			dashBoardResultBean.setSuccess(false);			
		}
		return dashBoardResultBean;
	}

	@RequestMapping("/saveUserToDo")
	public boolean saveUserToDo(@RequestBody List<UserToDo> userToDo) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		boolean isSuccess = false;
		isSuccess = dashBoardService.saveUserToDo(userToDo, userId);
		return isSuccess;
	}

	@RequestMapping("/updateUserToDo")
	public boolean updateUserToDo(@RequestBody UserToDo userToDo) {
		boolean isSuccess = false;
		isSuccess = dashBoardService.updateUserToDo(userToDo);
		return isSuccess;
	}

	@RequestMapping("/deleteUserToDo")
	public boolean deleteUserToDo(@RequestBody int toDoId) {
		boolean isSuccess = false;
		isSuccess = dashBoardService.deleteUserToDo(toDoId);
		return isSuccess;
	}

	@RequestMapping("/editUserToDo")
	public UserToDo editUserToDo(@RequestBody int toDoId) {
		UserToDo userToDo = new UserToDo();
		try {
			userToDo = dashBoardService.editUserToDo(toDoId);
		} catch (Exception e) {
			System.out.println(e);
		}
		return userToDo;
	}

	@RequestMapping("/getUserToDo")
	public DashBoardResultBean getUserToDo() {
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setUserToDoList(dashBoardService.getUserToDo());
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}

	@RequestMapping("/getOperationList")
	public DashBoardResultBean getOperationList() {
        if (!canAccessDashboardWidget("OPERATIONS_OVERVIEW")) {
            return dashboardAccessDenied();
        }
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setFlsPendingList(dashBoardService.getFlsPendingList());
		dashBoardResultBean.setUnlockedPendingList(dashBoardService.getFlsUnlockedList());
		dashBoardResultBean.setApprovedVoyageList(dashBoardService.getApprovedVoyageList(userDetails.getUserId()));
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}
	@RequestMapping("/approvedLoadingWithVarianceList")
	public DashBoardResultBean approvedVoyageList(@RequestBody String voyageId) {
        if (!canAccessDashboardWidget("OPERATIONS_OVERVIEW")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setApprovedLoadingWithVarianceList(dashBoardService.getApprovedLoadingWithVarianceList(voyageId));
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		dashBoardResultBean.setCount(dashBoardService.getLoginCount(userId));
		dashBoardResultBean.setLogCount(dashBoardService.getLoginDateDiff(userId));
		
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}
	

	@RequestMapping("/getFinanceList")
	public DashBoardResultBean getFinanceList() {
        if (!canAccessDashboardWidget("FINANCE_OVERVIEW", "CSR_BILLING_PENDING")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		dashBoardResultBean.setPendingBlList(dashBoardService.getPendingBlList(userId));
		dashBoardResultBean.setPendingInvoiceList(dashBoardService.getPendingInvoiceList(userId));
		dashBoardResultBean.setCreditNote(dashBoardService.getCreditDebitNoteCount());
		dashBoardResultBean.setChartBean(dashBoardService.getNoOfReversals(userId));
		dashBoardResultBean.setCount(dashBoardService.getLoginCount(userId));
		dashBoardResultBean.setLogCount(dashBoardService.getLoginDateDiff(userId));
		
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}
	@RequestMapping("/getQuotationDelay")
	public DashBoardResultBean getQuotationDelay() {
        if (!canAccessDashboardWidget("PRICING_QUOTE_NOT_READY", "CSR_PRICING_QUOTE_NOT_READY")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
	 
		dashBoardResultBean.setPendingBlList(dashBoardService.getQuotationDelay());
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		dashBoardResultBean.setCount(dashBoardService.getLoginCount(userId));
		dashBoardResultBean.setLogCount(dashBoardService.getLoginDateDiff(userId));
	 
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}
	 
	@RequestMapping("/getVesselBooking")
	public DashBoardResultBean getVesselBooking(@RequestParam("year") String year) {
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setVesselNameList(dashBoardService.getVesselNameForAllocation(year));
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}

	@RequestMapping("/getUserObj")
	public UserDetail getUserObj() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return userDetails;
	}

	@RequestMapping("/getFinancialController")
	public DashBoardResultBean getFinancialControllerDesignation() {
        if (!canAccessDashboardWidget("FINANCE_PAYABLES_AGEWISE")) {
            return dashboardAccessDenied();
        }
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		PayableAgewiseBean agewiseBean = new PayableAgewiseBean();
		agewiseBean.setFromDate(((DateFormat) new SimpleDateFormat("dd/MM/yyyy")).format(new Date()));

		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setBankBalanceList(dashBoardService.getBankBalance());
		dashBoardResultBean.setCashBalanceList(dashBoardService.getCashBalance());
		dashBoardResultBean.setAccPayableList(dashBoardService.getAccountPayables(userDetails.getCompanyCode()));
		dashBoardResultBean.setAccRecievableList(dashBoardService.getAccountRecievables());
		dashBoardResultBean.setAccPayables(dashBoardService.getAccountPayableAgeWise(agewiseBean));
		dashBoardResultBean.setAccRecievables(dashBoardService.getAccountRecievableAgeWise(agewiseBean));
		dashBoardResultBean.setCreditNote(dashBoardService.getPendingCount(userDetails.getUserId()));
		
		//UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		dashBoardResultBean.setCount(dashBoardService.getLoginCount(userId));
		dashBoardResultBean.setLogCount(dashBoardService.getLoginDateDiff(userId));

		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}

	@RequestMapping("/getAccAgeWise")
	public DashBoardResultBean getAccountAgeWise(@RequestBody PayableAgewiseBean payableAgewiseBean) {
        if (!canAccessDashboardWidget("FINANCE_OVERVIEW", "FINANCE_PAYABLES_AGEWISE", "FINANCE_ACCOUNTANT_SUMMARY")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setAccPayables(dashBoardService.getAccountPayableAgeWise(payableAgewiseBean));
		dashBoardResultBean.setAccRecievables(dashBoardService.getAccountRecievableAgeWise(payableAgewiseBean));
		return dashBoardResultBean;
	}

	@RequestMapping("/getAccountantDesignation")
	public DashBoardResultBean getAccountantDesignation() {
        if (!canAccessDashboardWidget("FINANCE_ACCOUNTANT_SUMMARY")) {
            return dashboardAccessDenied();
        }
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setBankBalanceList(dashBoardService.getBankBalance());
		dashBoardResultBean.setCashBalanceList(dashBoardService.getCashBalance());
		dashBoardResultBean.setAccPayableList(dashBoardService.getAccountPayables(userDetails.getCompanyCode()));
		dashBoardResultBean.setAccRecievableList(dashBoardService.getAccountRecievables());
		dashBoardResultBean.setCreditNote(dashBoardService.getPendingCount(userDetails.getUserId()));
		
		String userId = userDetails.getUserId();

		dashBoardResultBean.setCount(dashBoardService.getLoginCount(userId));
		dashBoardResultBean.setLogCount(dashBoardService.getLoginDateDiff(userId));
		
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}

	@RequestMapping("/getVesselUtilReport")
	public DashBoardResultBean getVesselUtilReport(@RequestParam("voyageId") String voyageId) {
        if (!canAccessDashboardWidget("COMMERCIAL_OVERVIEW", "OPERATIONS_MANAGER_OVERVIEW")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean = dashBoardService.getVesselCapacityChart(voyageId);
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}

	@RequestMapping("/getVoyageforCommericial")
	public DashBoardResultBean getVoyageList(@RequestParam("vesselId") String vesselId) {
        if (!canAccessDashboardWidget("COMMERCIAL_OVERVIEW")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setVoyageList(dashBoardService.getVoyageList(vesselId));
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}

	@RequestMapping("/getCommercialList")
	public DashBoardResultBean getCommercialList() {
        if (!canAccessDashboardWidget("COMMERCIAL_OVERVIEW")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setSupplierQuatityList(dashBoardService.getBunkerQuatitySum());
		dashBoardResultBean.setSupplierAmountList(dashBoardService.getBunkerAmountSum());
		dashBoardResultBean.setVesselList(dashBoardService.getCapacityVesselList());
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		dashBoardResultBean.setCount(dashBoardService.getLoginCount(userId));
		dashBoardResultBean.setLogCount(dashBoardService.getLoginDateDiff(userId));
		
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}
	
	@RequestMapping("/getOperationManagerList")
	public DashBoardResultBean getOperationManagerList(){
        if (!canAccessDashboardWidget("OPERATIONS_MANAGER_OVERVIEW")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setArrrivalList(dashBoardService.getArrivalDelay());
		dashBoardResultBean.setInvoiceDelays(dashBoardService.getInvoicePendingList());
		dashBoardResultBean.setBunkerPendingList(dashBoardService.getPendingBunkerRequest());
		dashBoardResultBean.setVesselList(dashBoardService.getVesselList());
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		dashBoardResultBean.setCount(dashBoardService.getLoginCount(userId));
		dashBoardResultBean.setLogCount(dashBoardService.getLoginDateDiff(userId));	
		
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}
	@RequestMapping("/getOperationExecutiveList")
	public DashBoardResultBean getOperationExecutiveList(){
        if (!canAccessDashboardWidget("OPERATIONS_EXECUTIVE_OVERVIEW")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		
		dashBoardResultBean.setUnLockedCount(dashBoardService.getUnlockedCount());
		dashBoardResultBean.setCorrectionAdviseCount(dashBoardService.getCorrectionAdviseCount());
		dashBoardResultBean.setFlsApprovalDelays(dashBoardService.getFlsApprovalDelays());
		dashBoardResultBean.setVesselList(dashBoardService.getVesselList());
		
		dashBoardResultBean.setCount(dashBoardService.getLoginCount(userId));
		dashBoardResultBean.setLogCount(dashBoardService.getLoginDateDiff(userId));
		
			
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}
	@RequestMapping("/getVesselDelay")
	public DashBoardResultBean getVesselDelay(@RequestParam("vesselId") String vesselId, @RequestParam("year") String year){
        if (!canAccessDashboardWidget("OPERATIONS_MANAGER_OVERVIEW")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setUnLockedCount(dashBoardService.getVesselDelay(vesselId, year));
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}
	@RequestMapping("/getTeusOfTS")
	public DashBoardResultBean getTeusOfTS(@RequestParam("year") String year,@RequestParam("pol") String pol) {
        if (!canAccessDashboardWidget("ADMINISTRATION_OVERVIEW")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		userDetails.getEmail();
		dashBoardResultBean.setChartBean(dashBoardService.getTeusOfTS(year,pol));
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}
	@RequestMapping("/getDataForGeorge")
	public DashBoardResultBean getDataForGeorge(){
        if (!canAccessDashboardWidget("ADMINISTRATION_OVERVIEW")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		dashBoardResultBean.setVoyageCosting(dashBoardService.getVoyageCostingList());
		dashBoardResultBean.setChartBean(dashBoardService.getVoyageCostingChart());
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		dashBoardResultBean.setCount(dashBoardService.getLoginCount(userId));
		dashBoardResultBean.setLogCount(dashBoardService.getLoginDateDiff(userId));		
		
		return dashBoardResultBean;
	}
	@RequestMapping("/sectorPerfChartData")
	public DashBoardResultBean sectorPerfChartData(){
        if (!canAccessDashboardWidget("ADMINISTRATION_OVERVIEW")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		dashBoardResultBean.setChartBean(dashBoardService.getSectorPerformance());
		return dashBoardResultBean;
	}
	
	@RequestMapping("/runSectorPerfScheduler")
	public void runSectorPerfScheduler(){
        if (!canAccessDashboardWidget("ADMINISTRATION_OVERVIEW")) {
            return;
        }
		dashBoardService.sectorPerformanceScheduler();
	}
	
	@RequestMapping("/getDataForChairman")
	public DashBoardResultBean getDataForChairman(){
        if (!canAccessDashboardWidget("CHAIRMAN_WPR_SUMMARY")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setWrpList(dashBoardService.getWrpList());
		dashBoardResultBean.setSummaryData(dashBoardService.getSummaryData());
		dashBoardResultBean.setCustomerDtl(dashBoardService.getCustomerDtl());
	
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		dashBoardResultBean.setCount(dashBoardService.getLoginCount(userId));
		dashBoardResultBean.setLogCount(dashBoardService.getLoginDateDiff(userId));
		
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}
	@RequestMapping("/voyagePerfChartData")
	public DashBoardResultBean voyagePerfChartData(@RequestParam(value="serviceId") String serviceId){
        if (!canAccessDashboardWidget("ADMINISTRATION_OVERVIEW", "CHAIRMAN_WPR_SUMMARY")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		dashBoardResultBean.setChartBean(dashBoardService.getVoyagePerformance(serviceId));
		return dashBoardResultBean;
	}
	
	@RequestMapping("/getServiceList")
	public DashBoardResultBean getServiceList(){
        if (!canAccessDashboardWidget("ADMINISTRATION_OVERVIEW", "CHAIRMAN_WPR_SUMMARY")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		dashBoardResultBean.setServiceList(dashBoardService.getServiceList());
		return dashBoardResultBean;
	}

	
	
	@RequestMapping("/getCompanyList")
	public DashBoardResultBean getCompanyList() {
        if (!canAccessDashboardWidget("ADMINISTRATION_OVERVIEW", "CHAIRMAN_WPR_SUMMARY")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setCompanyList(dashBoardService.getCompanyList());
		return dashBoardResultBean;
	}
	
	@RequestMapping("/getVesselList")
	public DashBoardResultBean getVesselList(){
		// Not gated: the Voyage Performance report (voyagePerformanceCtrl) loads its vessel list here too.
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		dashBoardResultBean.setVesselList(dashBoardService.getLoadingVesselList());
		return dashBoardResultBean;
	}

	@RequestMapping("/vesselPerfChartData")
	public DashBoardResultBean vesselPerfChartData(@RequestParam(value="vesselId") String vesselId){
        if (!canAccessDashboardWidget("ADMINISTRATION_OVERVIEW", "CHAIRMAN_WPR_SUMMARY")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		dashBoardResultBean.setChartBean(dashBoardService.getVesselPerformance(vesselId));
		return dashBoardResultBean;
	}
	
	@RequestMapping("/voyMinMaxPerfChart")
	public DashBoardResultBean voyMinMaxPerfChart(@RequestParam(value="vesselId") String vesselId){
		// Not gated: also the chart behind the Voyage Performance report.
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		dashBoardResultBean.setChartBean(dashBoardService.getVoyagePerformanceList(vesselId));
		return dashBoardResultBean;
	}
	
	@RequestMapping("/getDescriptionCount")
	public DashBoardResultBean getDescriptionCount(@RequestBody String period){
        if (!canAccessDashboardWidget(CUSTOMER_SERVICE_WIDGETS)) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		dashBoardResultBean.setCsrDepartmentBeans(dashBoardService.getDescriptionCount(period));
		return dashBoardResultBean;
	}
	
 
	
	@RequestMapping(value = "/updateTransPendin")
	public @ResponseBody DashBoardResultBean updateTransPendin(@RequestBody CsrDepartmentBean bean)  {
        if (!canAccessDashboardWidget(CUSTOMER_SERVICE_WIDGETS)) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		try {
			//CsrDepartmentBean bean=new CsrDepartmentBean();
			dashBoardResultBean=dashBoardService.updateTransPendin(bean) ;
		 
		} catch (Exception e) {  
			e.printStackTrace();
			dashBoardResultBean.setSuccess(false);
			dashBoardResultBean.setMessage("Unable to save quotation. " + e.getMessage());

		}
		return dashBoardResultBean;
	}
	
	@RequestMapping("/getLoginCount")
	public DashBoardResultBean getLoginCount(){
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try
		{
		dashBoardResultBean.setCount(dashBoardService.getLoginCount(userId));
		dashBoardResultBean.setSuccess(true);
		}
		catch (Exception e)
		{
			e.printStackTrace();
		
		}
		return dashBoardResultBean;
	}
	
	@RequestMapping("/getLoginDateDiff")
	public DashBoardResultBean getLoginDateDiff(){
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try
		{
		dashBoardResultBean.setLogCount(dashBoardService.getLoginDateDiff(userId));
		dashBoardResultBean.setSuccess(true);
		}
		catch (Exception e)
		{
			e.printStackTrace();
		
		}
		return dashBoardResultBean;
	}
	
	@RequestMapping("/getCHApprovalList")
	public DashBoardResultBean getCHApprovalList() {
        if (!canAccessDashboardWidget("CHARTER_HIRE_APPROVAL")) {
            return dashboardAccessDenied();
        }
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setFlsPendingList(dashBoardService.getFlsPendingList());
		dashBoardResultBean.setUnlockedPendingList(dashBoardService.getFlsUnlockedList());
		dashBoardResultBean.setApprovedVoyageList(dashBoardService.getApprovedVoyageList(userDetails.getUserId()));
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}
	
	@RequestMapping("/DashBoardListCh")
	public  DashBoardResultBean DashBoardListCh() throws CustomException {
        if (!canAccessDashboardWidget("CHARTER_HIRE_APPROVAL")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean objPurInvLstHdrResultBean = new DashBoardResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	
			String userId = userDetails.getUserId();
			objPurInvLstHdrResultBean.setObjPuInvHdrLstBean(dashBoardService.DashBoardListCh());
			objPurInvLstHdrResultBean.setSuccess(true);
		
		return objPurInvLstHdrResultBean;
	}
	
	@RequestMapping("/DashBoardListsurveyorPOList")
	public  DashBoardResultBean DashBoardListsurveyorPOList() throws CustomException {
        if (!canAccessDashboardWidget("SURVEYOR_PO_APPROVAL")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean objPurInvLstHdrResultBean = new DashBoardResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	
			String userId = userDetails.getUserId();
			objPurInvLstHdrResultBean.setObjPuInvHdrLstBean(dashBoardService.DashBoardListsurveyorPOList());
			objPurInvLstHdrResultBean.setSuccess(true);
		
		return objPurInvLstHdrResultBean;
	}
	
	@RequestMapping("/getTBLPendingTDR")
	public DashBoardResultBean getTBLPendingTDR() {
        if (!canAccessDashboardWidget(CUSTOMER_SERVICE_WIDGETS)) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean(); 
		dashBoardResultBean.setTransModifyBean(dashBoardService.getTBLPendingTDR());
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}
	
	@RequestMapping("/pieDate")
	public DashBoardResultBean getcountforpieDate(@RequestParam(value="date") String date){
        if (!canAccessDashboardWidget("ADHOC_PIE_CHARTS")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		dashBoardResultBean.setChartBean(dashBoardService.getcountforpieDate(date));
		return dashBoardResultBean;
	}
	
	@RequestMapping("/pieWeek")
	public DashBoardResultBean getcountforpieYearweek(@RequestParam(value="year") String year,@RequestParam(value="week") String week){
        if (!canAccessDashboardWidget("ADHOC_PIE_CHARTS")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		dashBoardResultBean.setChartBean(dashBoardService.getcountforpieYearweek(year, week));
		return dashBoardResultBean;
	}
	
	@RequestMapping("/pieMonth")
	public DashBoardResultBean getcountforpieYearmonth(@RequestParam(value="year") String year,@RequestParam(value="month") String month){
        if (!canAccessDashboardWidget("ADHOC_PIE_CHARTS")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		dashBoardResultBean.setChartBean(dashBoardService.getcountforpieYearmonth(year, month));
		return dashBoardResultBean;
	}
	
	@RequestMapping("/pieYear")
	public DashBoardResultBean getcountforpieYear(@RequestParam(value="year") String year){
        if (!canAccessDashboardWidget("ADHOC_PIE_CHARTS")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		dashBoardResultBean.setChartBean(dashBoardService.getcountforpieYear(year));
		return dashBoardResultBean;
	}
	
	
	@RequestMapping("/pieamDate")
	public DashBoardResultBean getcountforpieDateam(@RequestParam(value="date") String date){
        if (!canAccessDashboardWidget("ADHOC_PIE_CHARTS")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		dashBoardResultBean.setChartBean(dashBoardService.getcountforpieDateam(date));
		return dashBoardResultBean;
	}
	
	@RequestMapping("/pieamWeek")
	public DashBoardResultBean getcountforpieYearweekam(@RequestParam(value="year") String year,@RequestParam(value="week") String week){
        if (!canAccessDashboardWidget("ADHOC_PIE_CHARTS")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		dashBoardResultBean.setChartBean(dashBoardService.getcountforpieYearweekam(year, week));
		return dashBoardResultBean;
	}
	
	@RequestMapping("/pieamMonth")
	public DashBoardResultBean getcountforpieYearmontham(@RequestParam(value="year") String year,@RequestParam(value="month") String month){
        if (!canAccessDashboardWidget("ADHOC_PIE_CHARTS")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		dashBoardResultBean.setChartBean(dashBoardService.getcountforpieYearmontham(year, month));
		return dashBoardResultBean;
	}
	
	@RequestMapping("/pieamYear")
	public DashBoardResultBean getcountforpieYearam(@RequestParam(value="year") String year){
        if (!canAccessDashboardWidget("ADHOC_PIE_CHARTS")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean =new DashBoardResultBean();
		dashBoardResultBean.setChartBean(dashBoardService.getcountforpieYearam(year));
		return dashBoardResultBean;
	}
	
	@RequestMapping("/getWeeklyBillingData")
	public DashBoardResultBean getWeeklyBillingData(@RequestParam("yearId") String yearId, @RequestParam("fromweek") String fromweek, @RequestParam("toweek") String toweek) {
        if (!canAccessDashboardWidget("WEEKLY_BILLING", "WEEKLY_BILLING_STANDALONE")) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		try {
		dashBoardResultBean.setChartBean(dashBoardService.getWeeklyBillingData(yearId, fromweek,toweek));
		dashBoardResultBean.setSuccess(true);
		}catch (Exception e) {
			e.printStackTrace();
		}
		return dashBoardResultBean;
	}
	
	@RequestMapping("/getBookingCreatedTdrNotAppr")
	public  DashBoardResultBean getBookingCreatedTdrNotAppr() throws CustomException {
        if (!canAccessDashboardWidget(CUSTOMER_SERVICE_WIDGETS)) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean objPurInvLstHdrResultBean = new DashBoardResultBean();
		try {
			objPurInvLstHdrResultBean = (dashBoardService.getBookingCreatedTdrNotAppr());
			objPurInvLstHdrResultBean.setSuccess(true);
		}catch (Exception e) {
			e.printStackTrace();
		}
		return objPurInvLstHdrResultBean;
	}
	
	@RequestMapping("/saveBookingCreatedTdrNotAppr")
	public  DashBoardResultBean saveBkingCreatedtdr(@RequestBody BookingRequest objj) {
        if (!canAccessDashboardWidget(CUSTOMER_SERVICE_WIDGETS)) {
            return dashboardAccessDenied();
        }
		DashBoardResultBean objPurInvLstHdrResultBean = new DashBoardResultBean();
		try {
			objPurInvLstHdrResultBean = (dashBoardService.saveBkingCreatedtdr(objj));
		}catch (Exception e) {
			e.printStackTrace();
		}
		return objPurInvLstHdrResultBean;
	};

	@RequestMapping(value = "/pendingListExcel", method = RequestMethod.POST)
	public DashBoardResultBean ExportExcel(@RequestParam("pol") String pol,@RequestParam("pod") String pod) throws Exception {
		// TODO Auto-generated method stub
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		try {
			CsrDepartmentBean bean=new CsrDepartmentBean();
			bean.setPol(pol);
			bean.setPod(pod);
			dashBoardResultBean.setCsrDepartmentBeans(dashBoardService.getPendingPorts(bean));
			
				String fileName = ConfigurationProps.exportFilesPath + "/Ts_pending.xls";
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				// workbook.createSheet("Report", 0);
				WritableSheet excelSheet = workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Ex. Voyage", "ETA", "ETD", "POT", "FPOD" );
//					Context context = new Context();
//					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, dashBoardResultBean.getCsrDepartmentBeans(), "exvoyage,eta,etd,pol,pod", os);
					dashBoardResultBean.setSuccess(true);
				} catch (Exception e) {
				}
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		return dashBoardResultBean;

	}
	
	
	
	@RequestMapping("/Scheduleversioncheck")
	public  DashBoardResultBean getScheduleversion() throws CustomException {
		DashBoardResultBean objPurInvLstHdrResultBean = new DashBoardResultBean();
		
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String depname = userDetails.getDepartmentName();
			
			if(depname.equals("OPERATION")||depname.equals("Customer Service")) {
				objPurInvLstHdrResultBean = (dashBoardService.getScheduleversion());
				objPurInvLstHdrResultBean.setSuccess(true);
			}else{
				objPurInvLstHdrResultBean.setSuccess(false);
			}
				
			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return objPurInvLstHdrResultBean;
	}
	
	@RequestMapping(value = "/dashBoardCustomerList")
	public DashBoardResultBean dashBoardCustomerList() {
		DashBoardResultBean dashboardResultBean = new DashBoardResultBean();
		Set<String> visibleWidgets = dashboardAccessService.getVisibleWidgetCodes(currentUser());
		try {
			dashboardResultBean = dashBoardService.dashBoardCustomerList(visibleWidgets);
			filterInitialDashboardData(dashboardResultBean, visibleWidgets);
		} catch (Exception e) {
			e.printStackTrace();
			dashboardResultBean.setSuccess(false);
		}
		return dashboardResultBean;
	}

	@RequestMapping(value = "/allList")
	public DashBoardResultBean allList(@RequestParam(value = "date", required = false, defaultValue = "")String date,
			@RequestParam(value = "toDate", required = false, defaultValue = "")String toDate,@RequestParam("type")String type,
			@RequestParam(value = "id", required = false, defaultValue = "")String id,
			@RequestParam(value = "topLimit", required = false) Integer topLimit) {
		DashBoardResultBean resultBean = new DashBoardResultBean();
		Set<String> visibleWidgets = dashboardAccessService.getVisibleWidgetCodes(currentUser());
		if (!isAllListRequestAllowed(type, visibleWidgets)) {
			return dashboardAccessDenied();
		}
 		try {
 			resultBean = dashBoardService.allList(date, toDate, type, id, normaliseDashboardTopLimit(topLimit), visibleWidgets);
			filterAllListData(resultBean, type, visibleWidgets);
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setSuccess(false);
		}
		return resultBean;
	}

    private boolean canAccessDashboardWidget(String... widgetCodes) {
        return dashboardAccessService.canViewAnyWidget(currentUser(), widgetCodes);
    }
	private void filterInitialDashboardData(DashBoardResultBean resultBean, Set<String> visibleWidgets) {
		if (!hasWidget(visibleWidgets, "TOP_CUSTOMERS_REVENUE")) resultBean.setCuslist(emptyChartList());
		if (!hasWidget(visibleWidgets, "TOP_CUSTOMERS_VOLUME")) resultBean.setCustomerVolume(emptyChartList());
		boolean receivablesVisible = hasWidget(visibleWidgets, "ACCOUNTS_RECEIVABLE") || hasWidget(visibleWidgets, "RECEIVABLES_PAYABLES");
		boolean payablesVisible = hasWidget(visibleWidgets, "ACCOUNTS_PAYABLE") || hasWidget(visibleWidgets, "RECEIVABLES_PAYABLES");
		if (!receivablesVisible) {
			resultBean.setReceivables(emptyChartList()); resultBean.setReceivables1D(emptyChartList());
			resultBean.setReceivables5D(emptyChartList()); resultBean.setReceivablesMon(emptyChartList());
			resultBean.setReceivables1yr(emptyChartList()); resultBean.setReceivables1fyr(emptyChartList());
			resultBean.setReceivablesList(emptyChartList());
		}
		if (!payablesVisible) {
			resultBean.setPayables(emptyChartList()); resultBean.setPayables1D(emptyChartList());
			resultBean.setPayables5D(emptyChartList()); resultBean.setPayablesMon(emptyChartList());
			resultBean.setPayables1yr(emptyChartList()); resultBean.setPayables1fyr(emptyChartList());
			resultBean.setPayablesList(emptyChartList());
		}
		if (!hasWidget(visibleWidgets, "BILLING_REMITTANCE")) resultBean.setWeeklyBilling(emptyChartList());
		if (!hasWidget(visibleWidgets, "REVENUE_EXPENSES")) resultBean.setTotalRevExp(emptyChartList());
		if (!hasWidget(visibleWidgets, "NEW_CUSTOMERS")) resultBean.setNewCustomer(emptyChartList());
		if (!hasWidget(visibleWidgets, "BANK_BALANCE")) resultBean.setBankBalance(emptyChartList());
	}

	private boolean isAllListRequestAllowed(String type, Set<String> visibleWidgets) {
		if ("Revenue".equals(type)) return hasWidget(visibleWidgets, "TOP_CUSTOMERS_REVENUE");
		if ("volume".equals(type)) return hasWidget(visibleWidgets, "TOP_CUSTOMERS_VOLUME");
		if ("newCustomer".equals(type)) return hasWidget(visibleWidgets, "NEW_CUSTOMERS");
		if ("Weekly".equals(type)) return hasWidget(visibleWidgets, "BILLING_REMITTANCE");
		if ("revenueExp".equals(type)) return hasWidget(visibleWidgets, "REVENUE_EXPENSES");
		if ("receivablesPayables".equals(type)) return hasWidget(visibleWidgets, "ACCOUNTS_RECEIVABLE")
				|| hasWidget(visibleWidgets, "ACCOUNTS_PAYABLE") || hasWidget(visibleWidgets, "RECEIVABLES_PAYABLES");
		return false;
	}

	private void filterAllListData(DashBoardResultBean resultBean, String type, Set<String> visibleWidgets) {
		if (!"receivablesPayables".equals(type)) return;
		boolean receivablesVisible = hasWidget(visibleWidgets, "ACCOUNTS_RECEIVABLE") || hasWidget(visibleWidgets, "RECEIVABLES_PAYABLES");
		boolean payablesVisible = hasWidget(visibleWidgets, "ACCOUNTS_PAYABLE") || hasWidget(visibleWidgets, "RECEIVABLES_PAYABLES");
		if (!receivablesVisible) resultBean.setList(emptyChartList());
		if (!payablesVisible) resultBean.setList1(emptyChartList());
	}

	private DashBoardResultBean dashboardAccessDenied() {
		DashBoardResultBean resultBean = new DashBoardResultBean();
		resultBean.setList(emptyChartList());
		resultBean.setList1(emptyChartList());
		resultBean.setSuccess(false);
		resultBean.setMessage("You do not have access to this dashboard heading.");
		return resultBean;
	}

	private boolean hasWidget(Set<String> visibleWidgets, String widgetCode) {
		return visibleWidgets != null && visibleWidgets.contains(widgetCode);
	}

	private List<ChartBean> emptyChartList() {
		return Collections.<ChartBean>emptyList();
	}

	private UserDetail currentUser() {
		return (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	}
	private int normaliseDashboardTopLimit(Integer requestedTopLimit) {
		if (requestedTopLimit != null && (requestedTopLimit == 5 || requestedTopLimit == 10
				|| requestedTopLimit == 15 || requestedTopLimit == 20 || requestedTopLimit == 25)) {
			return requestedTopLimit;
		}
		return 10;
	}

	@RequestMapping("/getbankBalance")
	public @ResponseBody double getbankBalance(@RequestParam("acctHead")String acctHead,
			@RequestParam(value = "asOn", required = false, defaultValue = "") String asOn){
		if (!dashboardAccessService.canViewWidget("BANK_BALANCE", currentUser())) {
			return 0.0;
		}
 		double amt=dashBoardService.getbankBalance(acctHead,asOn);
		return amt;
	}
	@RequestMapping("/getSpeedoData")
	public @ResponseBody DashBoardResultBean getSpeedoData(@RequestParam("option")String option,@RequestParam("port")String port,@RequestParam("sector")String sector
			,@RequestParam("fromDate")String fromDate,@RequestParam("toDate")String toDate,@RequestParam("vslType")String vslType) throws Exception {
		DashBoardResultBean rbean = new DashBoardResultBean();
		try {

			rbean = dashBoardService.getSpeedoData(option,port,sector,fromDate,toDate,vslType);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3745", "", "viewChart");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return rbean;
	}
	
	//tdr worst performers voyage wise
	@RequestMapping("/getTdrWorstPerData")
	public @ResponseBody List<DashBoardResultBean> getTdrWorstPerData(@RequestParam("option")String option,@RequestParam("port")String port,@RequestParam("sector")String sector
			,@RequestParam("fromDate")String fromDate,@RequestParam("toDate")String toDate,@RequestParam("vslType")String vslType) throws Exception {
		List<DashBoardResultBean> rbean = new ArrayList<>();
		try {

			rbean = dashBoardService.getTdrWorstPerData(option,port,sector,fromDate,toDate,vslType);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rbean;
	}
	
	//tdr worst performers port wise
		@RequestMapping("/getTdrWorstChartPortwise")
		public @ResponseBody List<DashBoardResultBean> getTdrWorstChartPortwise(@RequestParam("option")String option,@RequestParam("port")String port,@RequestParam("sector")String sector
				,@RequestParam("fromDate")String fromDate,@RequestParam("toDate")String toDate,@RequestParam("vslType")String vslType) throws Exception {
			List<DashBoardResultBean> rbean = new ArrayList<>();
			try {

				rbean = dashBoardService.getTdrWorstChartPortwise(option,port,sector,fromDate,toDate,vslType);

			} catch (Exception e) {
				e.printStackTrace();
			}

			return rbean;
		}

		// tdr worst performers user wise
		@RequestMapping("/getTdrWorstChartUserwise")
		public @ResponseBody List<DashBoardResultBean> getTdrWorstChartUserwise(@RequestParam("option") String option, @RequestParam("port") String port,
				@RequestParam("sector") String sector, @RequestParam("fromDate") String fromDate, @RequestParam("toDate") String toDate, @RequestParam("vslType") String vslType)
				throws Exception {
			List<DashBoardResultBean> rbean = new ArrayList<>();
			try {

				rbean = dashBoardService.getTdrWorstChartUserwise(option, port, sector, fromDate, toDate, vslType);

			} catch (Exception e) {
				e.printStackTrace();
			}

			return rbean;
		}
	
	@RequestMapping("/getRVCSpeedoData")
	public @ResponseBody DashBoardResultBean getRVCSpeedoData(@RequestParam("range")String range,@RequestParam("sector")String sector
			,@RequestParam("fromDate")String fromDate,@RequestParam("toDate")String toDate,@RequestParam("vslType")String vslType) throws Exception {
		DashBoardResultBean rbean = new DashBoardResultBean();
		try {

			rbean = dashBoardService.getRVCSpeedoData(range,sector,fromDate,toDate,vslType);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3753", "", "RVC Chart");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return rbean;
	}
	
	@RequestMapping("/getRVCWorstPerformers")
	public @ResponseBody List<DashBoardResultBean> getRVCWorstPerformers(@RequestParam("sector")String sector
			,@RequestParam("fromDate")String fromDate,@RequestParam("toDate")String toDate,@RequestParam("range")String range,@RequestParam("vslType")String vslType) throws Exception {
		List<DashBoardResultBean> rbean = new ArrayList<>();
		try {

			rbean = dashBoardService.getRVCWorstPerformers(sector,fromDate,toDate,range,vslType);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rbean;
	}
	
	@RequestMapping("/getRVCWorstPerformersUserWise")
	public @ResponseBody List<DashBoardResultBean> getRVCWorstPerformersUserWise(@RequestParam("sector")String sector
			,@RequestParam("fromDate")String fromDate,@RequestParam("toDate")String toDate,@RequestParam("range")String range,@RequestParam("vslType")String vslType) throws Exception {
		List<DashBoardResultBean> rbean = new ArrayList<>();
		try {

			rbean = dashBoardService.getRVCWorstPerformersUserWise(sector,fromDate,toDate,range,vslType);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rbean;
	}
	
	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody DashBoardResultBean ExportExcel(@RequestParam("option")String option,@RequestParam("port")String port,@RequestParam("sector")String sector
			,@RequestParam("fromDate")String fromDate,@RequestParam("toDate")String toDate,@RequestParam("vslType")String vslType) throws Exception {
		DashBoardResultBean bean1 = new DashBoardResultBean();
		
		
		String Formcode = "F3745";
		String Exporttype=".xls";
		String ExportName="TDRonCompletionByPortISO";
		
		try {

			List<DashBoardResultBean> list = dashBoardService.getExceldetail(option,port,sector,fromDate,toDate, vslType);
			if (list.size() == 0) {
				DashBoardResultBean prelbean = new DashBoardResultBean();
				list.add(prelbean);
			}
			if (list.size() > 0) {
				
				if(option.equals("portISO")){
					String fileName = ConfigurationProps.exportFilesPath + "/TDRonCompletionByPortISO.xls";
					System.out.println(fileName);
//					WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));

//					WritableSheet excelSheet = workbook.createSheet("Report", 0);
//					workbook.write();
//					workbook.close();
					try (OutputStream os = new FileOutputStream(fileName)) {
						List<String> headers = Arrays.asList("Voyage", "Sector", "PortISO Code","Port Sequence","Sailing Date","Approved Date","Deadline","Person","Days","Remarks","Weightage Percent");
						Context context = new Context();
						context.putVar("VesselCharter", list);
						SimpleExporter exporter = new SimpleExporter();

						exporter.gridExport(headers, list, "voyage,sector,portisocode,portSeq,sailing_dt,approved_date,deadline,person,days,remarks, weightagePercentage", os);

					} catch (Exception e) {
					}
				}else{
					String fileName = ConfigurationProps.exportFilesPath + "/TDRonCompletionByPort.xls";
					System.out.println(fileName);
//					WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));

//					WritableSheet excelSheet = workbook.createSheet("Report", 0);
//					workbook.write();
//					workbook.close();
					try (OutputStream os = new FileOutputStream(fileName)) {
						List<String> headers = Arrays.asList("Voyage", "Sector", "Pol", "Port Sequence","Sailing Date","Approved Date","Deadline","Person","Days","Remarks","Weightage Percent");
						Context context = new Context();
						context.putVar("VesselCharter", list);
						SimpleExporter exporter = new SimpleExporter();

						exporter.gridExport(headers, list, "voyage,sector,pol,portSeq,sailing_dt,approved_date,deadline,person,days,remarks, weightagePercentage", os);

					} catch (Exception e) {
					}
				}
			}
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch ( Exception e) {
			e.printStackTrace();
		}
		return bean1;

	}
	
	@RequestMapping(value = "/generateRVCSpeedoExcel", method = RequestMethod.POST)
	public @ResponseBody DashBoardResultBean generateRVCSpeedoExcel(@RequestParam("sector")String sector
			,@RequestParam("fromDate")String fromDate,@RequestParam("toDate")String toDate,@RequestParam("range")String range,@RequestParam("vslType")String vslType) throws Exception {
		DashBoardResultBean bean1 = new DashBoardResultBean();
		
		
		String Formcode = "F3753";
		String Exporttype=".xls";
		String ExportName="RVC_Speedometer_Excel";
		try {

			List<DashBoardResultBean> list = dashBoardService.generateRVCSpeedoExcel(sector,fromDate,toDate,range,vslType);
			if (list.size() == 0) {
				DashBoardResultBean prelbean = new DashBoardResultBean();
				list.add(prelbean);
			}
			if (list.size() > 0) { 
 					String fileName = ConfigurationProps.exportFilesPath + "/RVC_Speedometer_Excel.xls";
					System.out.println(fileName);
					WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));

					WritableSheet excelSheet = workbook.createSheet("Report", 0);
					workbook.write();
					workbook.close();
					try (OutputStream os = new FileOutputStream(fileName)) {
						List<String> headers = Arrays.asList("Voyage", "Completion Date","Voyage Costing Completion","Deadline","Person","Days Exceeded", "Delay Reason");
						Context context = new Context();
						context.putVar("VesselCharter", list);
						SimpleExporter exporter = new SimpleExporter();

						exporter.gridExport(headers, list, "voyage,eosp,created_date,deadline,person,days,voyageClosingDelayReason", os);

					} catch (Exception e) {
					} 
			}
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}
		return bean1;

	}
	
	@RequestMapping("/getPortbySector")
	public @ResponseBody List<SelectivityBean> getSectorPort(@RequestParam("sector") String service) throws CustomException {
		List<SelectivityBean> sectorPort = new ArrayList<>();

		try {
			sectorPort = dashBoardService.getSectorPort(service);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return sectorPort;
	}
	
	@RequestMapping(value = "/generateSpeedExcel", method = RequestMethod.POST)
	public @ResponseBody DashBoardResultBean ExportExcelSpeed(@RequestParam("sector")String sector,@RequestParam("vessel")String vessel,@RequestParam("voyage")String voyage
			,@RequestParam("fromDate")String fromDate,@RequestParam("toDate")String toDate,@RequestParam("portPair")String portPair) throws Exception {
		DashBoardResultBean bean1 = new DashBoardResultBean();
		try {
			
			String Formcode = "F3760";
			String Exporttype=".xls";
			String ExportName="SpeedProfvsActual";

			List<UtilizationReportBean> list = dashBoardService.generateSpeedExcel(sector,vessel,voyage,fromDate,toDate, portPair);
			if (list.size() > 0) {
				String fileName = ConfigurationProps.exportFilesPath + "/SpeedProfvsActual.xls";
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Voyage", "From Port", "To Port", "Proforma Speed", "Actual Speed");
					Context context = new Context();
					context.putVar("SpeedExcel", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "voyage, pol, pod, proformaspeed, actualspeed ", os);
					bean1.setSuccess(true);
					
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}else {
				bean1.setSuccess(false);
			}
		} catch ( Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3760", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return bean1;

	}
	
	
	@RequestMapping(value = "/getDgPieforTdrCompletion", method = RequestMethod.GET)
	public @ResponseBody DashBoardResultBean getDgPieForTdrCompletion(@RequestParam("fromDate") String fromDate, @RequestParam("toDate") String toDate, @RequestParam("sector") String sector, @RequestParam("port") String port, @RequestParam("option")String option, @RequestParam("vslType")String vslType) {
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean = dashBoardService.getDgPieForTdrCompletion(fromDate, toDate, sector, port, option, vslType);
		dashBoardResultBean.setSuccess(true);
		return dashBoardResultBean;
	}
	
	// tdr worst performers Month wise
	@RequestMapping("/getTdrOnMonthWise")
	public @ResponseBody List<DashBoardResultBean> getTdrMonthlyWise(@RequestParam("option") String option, @RequestParam("port") String port,
			@RequestParam("sector") String sector, @RequestParam("fromDate") String fromDate, @RequestParam("toDate") String toDate, @RequestParam("vslType") String vslType)
			throws Exception {
		List<DashBoardResultBean> rbean = new ArrayList<>();
		try {

			rbean = dashBoardService.getTdrMonthlyWise(option, port, sector, fromDate, toDate, vslType);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rbean;
	}
	
	@RequestMapping("/getRVCMonthWiseStat")
	public @ResponseBody List<DashBoardResultBean> getRVCMonthWiseStat(@RequestParam("sector")String sector
			,@RequestParam("fromDate")String fromDate,@RequestParam("toDate")String toDate,@RequestParam("range")String range,@RequestParam("vslType")String vslType) throws Exception {
		List<DashBoardResultBean> rbean = new ArrayList<>();
		try {

			rbean = dashBoardService.getRVCMonthWiseStat(sector,fromDate,toDate,range,vslType);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return rbean;
	}
	
	

	/** How far back the dashboard's TDR-pending panel looks, in days. */
	private static final int TDR_PENDING_SAILING_DAYS = 30;

	/**
	 * TDR pending on past sailings - loadings that sailed within the last TDR_PENDING_SAILING_DAYS
	 * days and still have no approval against them, grouped by voyage and port for the chart and
	 * its detail popup.
	 */
	@RequestMapping("/getTdrPendingSailings")
	public @ResponseBody DashBoardResultBean getTdrPendingSailings() throws Exception {
		if (!canAccessDashboardWidget("TDR_PENDING_SAILINGS")) {
			return dashboardAccessDenied();
		}
		DashBoardResultBean dashBoardResultBean = new DashBoardResultBean();
		dashBoardResultBean.setTdrPendingSailings(dashBoardService.getTdrPendingSailings(TDR_PENDING_SAILING_DAYS));
		return dashBoardResultBean;
	}

}
