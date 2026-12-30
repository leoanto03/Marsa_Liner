package com.feedertech.mobileApp;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceBean;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceResultBean;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceService;
import com.feedertech.finance.invoice.purchaseinvoice.PrintPurchaseInvoiceBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceResultBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceService;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationResultBean;
import com.feedertech.master.employee.empmaster.EmpmasterBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.user.UserMasterDAO;
import com.feedertech.mis.utilization.UtilizationResultBean;
import com.feedertech.mis.utilization.UtilizationService;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerformanceBean;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerformanceResultBean;
import com.feedertech.operations.vesselreport.weeklyperformance.WeeklyPerformanceService;
import com.feedertech.reports.finance.corg.CorgBean;
import com.feedertech.reports.finance.corg.CorgResultBean;
import com.feedertech.reports.finance.corg.CorgService;
import com.feedertech.reports.finance.corgCustomerWise.CorgCustomerWiseBean;
import com.feedertech.reports.finance.corgCustomerWise.CorgCustomerWiseResultBean;
import com.feedertech.reports.finance.corgCustomerWise.CorgCustomerWiseService;

@RestController
@RequestMapping(value="feeder/mobileApp")
public class MobilAppController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(MobilAppController.class);

	@Autowired
	private MobileAppService mobileAppService;
	
	@Autowired
	UtilizationService utilizationService;
	
	@Autowired
	private WeeklyPerformanceService weeklyPerformanceService;
	
	@Autowired
	CorgService objCorgService;
	
	@Autowired
	CommonUtilityService commonUtilityService;
	
	@Autowired
	CorgCustomerWiseService objCorgCustomerWiseService;
	
	@Autowired
	DisbursementInvoiceService objDisbursementInvoiceService;
	
	@Autowired
	PurchaseInvoiceService purchaseInvoiceService;
	
	@Autowired
	UserMasterDAO userMasterServiceDAO;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/registerEmployee")
	public MobileAppResultBean resisterEmployee(@RequestBody MobLoginBean userLogin) {

		MobileAppResultBean resultBean = new MobileAppResultBean();
		try {
			resultBean = mobileAppService.registerEmployee(userLogin);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	@RequestMapping(value = "/signUp")
	public  MobileAppResultBean signUp(@RequestBody EmpmasterBean objEmpmasterBean) throws CustomException {
		boolean isSuccess = false;
		MobileAppResultBean resultBean = new MobileAppResultBean();
		try {

			resultBean.setSuccess(mobileAppService.signUp(objEmpmasterBean));
			

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping(value = "/appleRegister")
	public  MobileAppResultBean appleRegister(@RequestBody EmpmasterBean objEmpmasterBean) throws CustomException {
		MobileAppResultBean resultBean = new MobileAppResultBean();
		try {
			resultBean=(mobileAppService.appleRegister(objEmpmasterBean));
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}

		return resultBean;
	}
	
	/*@RequestMapping(value = "/signUp")
	public MobileAppResultBean signUp(@RequestBody MobLoginBean userLogin) {

		MobileAppResultBean resultBean = new MobileAppResultBean();
		try {
			resultBean = mobileAppService.signUp(userLogin);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}*/
	
	
	@RequestMapping("/getPortToPortStay")
	public @ResponseBody MobileAppResultBean getPortToPortStay(@RequestParam(value="pol") String pol,@RequestParam(value="pod") String pod,@RequestParam(value="customerCode") String customerCode) throws CustomException {
		MobileAppResultBean resultBean = new MobileAppResultBean();
		try {
			resultBean=mobileAppService.getPortToPortChart(pol,pod,customerCode);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping(value="/getCustomerDropdownList")
	public MobileAppResultBean getCustomerDropdownList(){
		MobileAppResultBean resultBean = new MobileAppResultBean();
		try{
			resultBean=mobileAppService.getCustomerList();
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}

	
	@RequestMapping(value="/getCustomerDetails")
	public MobileAppResultBean getCustomerDetails(@RequestParam(value="customerCode") String customerCode){
		MobileAppResultBean resultBean = new MobileAppResultBean();
		try{
			resultBean=mobileAppService.getCustomerDetails(customerCode);
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value="/getPortList")
	public MobileAppResultBean getPortList(){
		MobileAppResultBean resultBean=new MobileAppResultBean();
		try{
			resultBean=mobileAppService.getPortList();
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}
	
	
	@RequestMapping(value="/checkRegisteredEmp")
	public MobileAppResultBean checkRegisteredEmp(@RequestParam(value="deviceId") String employeeId){
		MobileAppResultBean resultBean=new MobileAppResultBean();
		try{
			resultBean.setSuccess(mobileAppService.checkRegisteredEmp(employeeId));
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
		
	}
	
	@RequestMapping(value="/logout")
	public MobileAppResultBean logout(@RequestParam(value="deviceId") String employeeId){
		MobileAppResultBean resultBean=new MobileAppResultBean();
		try{
			resultBean.setSuccess(mobileAppService.logout(employeeId));
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value="/getComments")
	public MobileAppResultBean getComments(@RequestParam(value="customerCode") String customerCode){
		MobileAppResultBean resultBean =new MobileAppResultBean();
		try{
			resultBean.setCommentsList(mobileAppService.getCommentList(customerCode));
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value="/saveComment")
	public MobileAppResultBean saveComment(@RequestParam(value="customerCode") String customerCode,
			@RequestParam(value="deviceId") String deviceId,@RequestParam(value="comment") String comment,
			@RequestParam(value="followUpDate") String followUpDate,
			@RequestParam(value="assignedTo") String assignedTo,@RequestParam(value="personmet") String personmet){
		MobileAppResultBean resultBean=new MobileAppResultBean();
		try{
			resultBean=mobileAppService.saveComment(customerCode,deviceId,comment,followUpDate,assignedTo,personmet);
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value="/getPortIsoList")
	public MobileAppResultBean getPortIsoList(){
		MobileAppResultBean resultBean=new MobileAppResultBean();
		try{
			resultBean=mobileAppService.getPortIsoList();
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}

	@RequestMapping(value="/getAllDetails")
	public MobileAppResultBean getAllDetails(){
		MobileAppResultBean resultBean=new MobileAppResultBean();
		List<CompleteListBean> customerList=new ArrayList<>();
		try{
			customerList=mobileAppService.getCustomerListForAll();
			for(CompleteListBean customer:customerList){
				MobileAppResultBean customerDtls=mobileAppService.getCustomerDetails(customer.getId());
				customer.setCustomerDetails(customerDtls.getCustomerDetails());
				customer.setListOfPayers(customerDtls.getListOfPayers());
				customer.setListOfPayersISO(customerDtls.getListOfPayersISO());
				customer.setCommentsList(mobileAppService.getCommentList(customer.getId()));
				if(!CommonUtil.returnEmptyForNull(customer.getCustomerDetails().getMostActivePortPair()).isEmpty()){
					String ports[]=customer.getCustomerDetails().getMostActivePortPair().split("-");
					customer.setPortChartBean(mobileAppService.getPortToPortChart(ports[0].trim(),ports[1].trim(),customer.getId()).getPortChartBean());
				}
				if(!CommonUtil.returnEmptyForNull(customer.getCustomerDetails().getMostActivePortIsoPair()).isEmpty()){
					String portIso[]=customer.getCustomerDetails().getMostActivePortIsoPair().split("-");
					customer.setPortIsoChartBean(mobileAppService.getPortToPortISOChart(portIso[0].trim(), portIso[1].trim(), customer.getId()).getPortIsoChartBean());
				}
			}
			resultBean.setOverAllDetailsOfCustomer(customerList);
			resultBean.setPortList(mobileAppService.getPortList().getPortList());
			resultBean.setPortIsoList(mobileAppService.getPortIsoList().getPortIsoList());
			resultBean.setEmployeeList(mobileAppService.getEmpList());
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value="/getPortToPortISOChart")
	public MobileAppResultBean getPortToPortISOChart(@RequestParam(value="polIsoCode") String polIsoCode,@RequestParam(value="podIsoCode") String podIsoCode,@RequestParam(value="customerCode") String customerCode) throws CustomException {
		MobileAppResultBean resultBean = new MobileAppResultBean();
		try {
			resultBean=mobileAppService.getPortToPortISOChart(polIsoCode,podIsoCode,customerCode);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping(value="/getEmpList")
	public  MobileAppResultBean getEmpList() throws CustomException {
		MobileAppResultBean resultBean = new MobileAppResultBean();
		try {
			resultBean.setEmployeeList(mobileAppService.getEmpList());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping(value="/getNotificationDtl")
	public MobileAppResultBean getNotificationDtl(@RequestParam(value="empId") String empId) throws CustomException {
		MobileAppResultBean resultBean = new MobileAppResultBean();
		try {
			resultBean.setNotificationList(mobileAppService.getNotificationDtl(empId));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping(value="/updateNotification")
	public  MobileAppResultBean updateNotification(@RequestParam(value="empId") String empId,@RequestParam(value="mloCommId") String mloCommId) throws CustomException {
		MobileAppResultBean resultBean = new MobileAppResultBean();
		try {
			resultBean=mobileAppService.updateNotification(empId,mloCommId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return resultBean;
	}
	
	@RequestMapping("/getVesselList")
	public UtilizationResultBean getVesselList(){
		UtilizationResultBean utilizationResultBean =new UtilizationResultBean();
		utilizationResultBean.setVesselList(utilizationService.getLoadingVesselList());
		return utilizationResultBean;
	}

	@RequestMapping("/vesselPerfChartData")
	public UtilizationResultBean vesselPerfChartData(@RequestParam(value="vesselId") String vesselId,@RequestParam(value="slotId") String slotId){
		UtilizationResultBean utilizationResultBean =new UtilizationResultBean();
		utilizationResultBean.setChartBean(utilizationService.getVesselPerformance(vesselId,slotId));
		return utilizationResultBean;
	}
	
	@RequestMapping("/slotList")
	public @ResponseBody UtilizationResultBean getDropDownList() throws CustomException {
		UtilizationResultBean objResultBean = new UtilizationResultBean();
		objResultBean.setSlotList(utilizationService.getslotList());
		return objResultBean;
	}
	
	@RequestMapping("/wprlist")
	public @ResponseBody WeeklyPerformanceResultBean getWeeklyPerformanceList(@RequestBody WeeklyPerformanceBean weeklyPerformanceBeanObj)
			throws CustomException {
		List objWeeklyPerformanceBean = new ArrayList();
		WeeklyPerformanceResultBean objWeeklyPerformanceResultBean = new WeeklyPerformanceResultBean();
		System.out.println("view weekly performance report");
		if(weeklyPerformanceBeanObj.getFromDate() == null){
			weeklyPerformanceBeanObj.setFromDate("");
		}
		if(weeklyPerformanceBeanObj.getToDate() == null){
			weeklyPerformanceBeanObj.setToDate("");
		}
		if(weeklyPerformanceBeanObj.getWeek() == null){
			weeklyPerformanceBeanObj.setWeek("");
		}
		try {
			WeeklyPerformanceBean weeklyBean=weeklyPerformanceService.getWeek(weeklyPerformanceBeanObj);
			weeklyPerformanceBeanObj.setFromDate(weeklyBean.getFromDate());
			weeklyPerformanceBeanObj.setToDate(weeklyBean.getToDate());
			
			objWeeklyPerformanceBean = weeklyPerformanceService.getWeeklyPerformanceList(weeklyPerformanceBeanObj,0).getlWeeklyPerformanceBean();
			objWeeklyPerformanceResultBean.setlWeeklyPerformanceBean(objWeeklyPerformanceBean);
			weeklyPerformanceBeanObj.setWeek(weeklyBean.getWeek());
			objWeeklyPerformanceResultBean.setWeeklyPerformanceBean(weeklyPerformanceBeanObj);
			objWeeklyPerformanceResultBean.setSuccess(true);

		} catch (Exception e) {
			System.out.println(e);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objWeeklyPerformanceResultBean;
	}
	
	@RequestMapping("/getCompany")
	public @ResponseBody WeeklyPerformanceResultBean getCompanyList() throws CustomException {
		List objWeeklyPerformanceBean = new ArrayList();
		WeeklyPerformanceResultBean objWeeklyPerformanceResultBean = new WeeklyPerformanceResultBean();

		try {
			objWeeklyPerformanceResultBean.setlWeeklyPerformanceBean(weeklyPerformanceService.getCompanyList());
			objWeeklyPerformanceResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objWeeklyPerformanceResultBean;
	}

	@RequestMapping("/getCountryList")
	public @ResponseBody List<CommonUtilityBean> getCountryList() throws CustomException {
		List<CommonUtilityBean> lCountryList = new ArrayList<>();
		try {
			lCountryList = commonUtilityService.getCompanyLocationList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lCountryList;
	}
	
	@RequestMapping("/getDepartmentList")
	public @ResponseBody List<CommonUtilityBean> getDepartmentList() throws CustomException {
		List<CommonUtilityBean> lDepartmentList = new ArrayList<>();
		try {
			lDepartmentList = commonUtilityService.getDepartmentList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lDepartmentList;
	}
	
	@RequestMapping("/getYear")
	public @ResponseBody WeeklyPerformanceResultBean getYearList() throws CustomException {
		List objWeeklyPerformanceBean = new ArrayList();
		WeeklyPerformanceResultBean objWeeklyPerformanceResultBean = new WeeklyPerformanceResultBean();

		try {
			objWeeklyPerformanceResultBean.setYearList(weeklyPerformanceService.getYearList());
			objWeeklyPerformanceResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objWeeklyPerformanceResultBean;
	}
	
	@RequestMapping(value = "/viewCorgReport", method = RequestMethod.POST)
	public @ResponseBody CorgResultBean viewCorgReport(@RequestBody CorgBean objCorgBean) {
		List<CorgBean> lCorgList = new ArrayList<>();
		CorgResultBean objCorgResultBean = new CorgResultBean();
		try {
			try {
				lCorgList = objCorgService.viewCorgReport(objCorgBean);
				objCorgResultBean.setlCorgList(lCorgList);
				objCorgResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objCorgResultBean;
	}

	@RequestMapping(value = "/viewCorgReportAsOnDate", method = RequestMethod.POST)
	public @ResponseBody CorgResultBean viewCorgReportAsOnDate(@RequestBody CorgBean objCorgBean) {
		List<CorgBean> lCorgList = new ArrayList<>();
		CorgResultBean objCorgResultBean = new CorgResultBean();
		try {
			try {
				lCorgList = objCorgService.viewCorgReportAsOnDate(objCorgBean);
				objCorgResultBean.setlCorgList(lCorgList);
				objCorgResultBean.setSuccess(true);
			} catch (Exception e) {
				objCorgResultBean.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objCorgResultBean;
	}
	
	@RequestMapping(value = "/getweekenddate", method = RequestMethod.POST)
	public @ResponseBody CorgResultBean getweekenddate(@RequestBody CorgBean objCorgBean) {

		CorgResultBean objCorgResultBean = new CorgResultBean();
		try {
			String sWeekEndDate =objCorgService.getweekenddate(objCorgBean);
			objCorgResultBean.setSuccess(true);
			objCorgResultBean.setWeekEndDate(sWeekEndDate);
		} catch (Exception e) {
			objCorgResultBean.setSuccess(false);
			e.printStackTrace();
		}
		return objCorgResultBean;
	}
	
	@RequestMapping("/getSubAccountCodeListTradeDebtorsCR")
	public @ResponseBody List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR(@RequestParam(value="empId") String empId) throws CustomException {
		List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
		try {
			lSubAccountList = mobileAppService.getSubAccountCodeListTradeDebtorsCR(empId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSubAccountList;
	}
	
	@RequestMapping(value = "/viewCorgReportAsOnDateWeekly", method = RequestMethod.POST)
	public @ResponseBody CorgCustomerWiseResultBean viewCorgReportAsOnDateWeekly(@RequestBody CorgCustomerWiseBean objCorgCustomerWiseBean) {
		CorgCustomerWiseResultBean objCorg = new CorgCustomerWiseResultBean();
		try {
			try {
				objCorg = objCorgCustomerWiseService.viewCorgReportAsOnDateWeekly(objCorgCustomerWiseBean);
				objCorg.setSuccess(true);
			} catch (Exception e) {
				objCorg.setSuccess(false);
				throw new CustomException();
			}

		} catch (Exception e) {
		}

		return objCorg;
	}
	
	@RequestMapping(value = "/scheduleVoyageList")
	public MobileAppResultBean getScheduleVoyageList() throws Exception {
		return mobileAppService.getScheduleVoyageList();
	}
	
	@RequestMapping(value = "/scheduleVoyageDetail")
	public MobileAppResultBean getScheduleVoyageList(@RequestParam(value = "vesselCode") String vesselCode,
			@RequestParam(value = "serviceCode") String serviceCode) throws Exception {
		return mobileAppService.getScheduleVoyageList(vesselCode,serviceCode);
	}
	@RequestMapping(value = "/kycdetails")
	public CustomMasterBean getKYCdetails(@RequestParam(value = "customer") String customer,
			@RequestParam(value = "validfrom") String validfrom,@RequestParam(value = "validtill") String validtill) throws Exception {
		CustomMasterBean customMaster=new CustomMasterBean();
		customMaster = mobileAppService.getCustomCommDetail(customer,validfrom,validtill);		 
	
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3523","","List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}

		return customMaster;
	}
	
	@RequestMapping(value = "/excelexport")
	public boolean excelexport(@RequestParam(value = "customer") String customer,
			@RequestParam(value = "validfrom") String validfrom,@RequestParam(value = "validtill") String validtill,@RequestParam(value = "filename") String fileNme) throws Exception {
		try{
			
		CustomMasterBean customMaster=new CustomMasterBean();
	     mobileAppService.excelexport(customer,validfrom,validtill,ConfigurationProps.exportFilesPath,fileNme);		 

		}catch(Exception e){
			e.printStackTrace();
			return false;
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3523","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return true;
	}
	
	@RequestMapping("/paymentInformationList")
	public @ResponseBody PaymentInformationResultBean getPaymentInformationList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		PaymentInformationResultBean objPaymentInformationResultBean = new PaymentInformationResultBean();
		try {
			objPaymentInformationResultBean.setlPaymentInformationList(mobileAppService.getPaymentInformationList(limit, offset));
			objPaymentInformationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPaymentInformationResultBean;
	}
	
	@RequestMapping("/approvePaymentInformation")
	public @ResponseBody PaymentInformationResultBean approvePaymentInformation(@RequestParam("approvedList") List<String> alApprovedList, @RequestParam("rejectedList") List<String> alRejectList 
			, @RequestParam("userId") String userId)
			throws CustomException, InterruptedException {
		PaymentInformationResultBean objPaymentInformationResultBean = new PaymentInformationResultBean();
		boolean isSuccess = false;
		try {
			isSuccess = mobileAppService.approvePaymentOrder(alApprovedList,alRejectList,userId);
			objPaymentInformationResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPaymentInformationResultBean;
	}
	
	@RequestMapping("/pdaList")
	public @ResponseBody DisbursementInvoiceResultBean getDisbursemenrInvoiceList() throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			objDisbursementInvoiceResultBean.setlDisbursementInvoiceList(mobileAppService.getDisbursemenrInvoiceList());
			objDisbursementInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping("/pdaViewData")
	public @ResponseBody DisbursementInvoiceBean getViewData(@RequestParam("disbursementNo") String disbursementNo) throws CustomException {
		DisbursementInvoiceBean objDisbursementInvoiceBean = new DisbursementInvoiceBean();
		try {
			objDisbursementInvoiceBean=objDisbursementInvoiceService.getViewData(disbursementNo);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDisbursementInvoiceBean;
	}
	

	@RequestMapping("/pdaApprove")
	public @ResponseBody DisbursementInvoiceResultBean approve(@RequestBody DisbursementInvoiceBean objDisbursementInvoiceBean) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		try {
			objDisbursementInvoiceResultBean=mobileAppService.approveNew(objDisbursementInvoiceBean);
			objDisbursementInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
			objDisbursementInvoiceResultBean.setSuccess(false);
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	
	@RequestMapping("/pdaReject")
	public @ResponseBody DisbursementInvoiceResultBean reject(@RequestParam("purInvNo") String disbursementNo) throws CustomException {
		DisbursementInvoiceResultBean objDisbursementInvoiceResultBean = new DisbursementInvoiceResultBean();
		DisbursementInvoiceBean objDisbursementInvoiceBean = new DisbursementInvoiceBean();
		try {
			objDisbursementInvoiceBean=objDisbursementInvoiceService.reject(disbursementNo);
			objDisbursementInvoiceResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return objDisbursementInvoiceResultBean;
	}
	
	@RequestMapping("/pinDraftlist")
	public @ResponseBody PurchaseInvoiceResultBean getPurchaseInvHdrListBeanDraft(@RequestParam("userId") String userName) throws CustomException {
		PurchaseInvoiceResultBean objPurInvLstHdrResultBean = new PurchaseInvoiceResultBean();
		UserDetail userDetails = null;
		try {
			
			String formCode = "F0186";
			/*userDetails = userMasterServiceDAO.loadUserByUsername(userName.toUpperCase());
			String userId = userDetails.getUserId();*/
			
			objPurInvLstHdrResultBean.setObjPuInvHdrLstBean(mobileAppService.getPurchaseInvHdrDraftList(formCode, userName));
			objPurInvLstHdrResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objPurInvLstHdrResultBean;
	}
	
	@RequestMapping("/pinViewData")
	public @ResponseBody PrintPurchaseInvoiceBean getPendingViewData(@RequestParam("purchaseInvoiceNo") String purchaseInvoiceNo) throws Exception {

		PrintPurchaseInvoiceBean objBean = new PrintPurchaseInvoiceBean();
		objBean = purchaseInvoiceService.getPurchaseInvoiceForPendingView(purchaseInvoiceNo);

		return objBean;
	}
	
	@RequestMapping("/pinReject")
	public @ResponseBody boolean deletePurchaseInvoice(@RequestParam("purchaseInvoiceNo") String invoiceNO) throws Exception {
		boolean isDeleted = false;
		isDeleted = purchaseInvoiceService.deletePurchaseInvoice(invoiceNO);
		return isDeleted;
	}
	
	@RequestMapping("/pinApprove")
	public @ResponseBody PurchaseInvoiceResultBean savePurchaseInvoicePend(@RequestParam("purchaseInvoiceNo") List<String> alApprovedList ,@RequestParam("approveDate") String approveDate,@RequestParam("userId") String userName) throws Exception {
		UserDetail userDetails = null;
		PurchaseInvoiceResultBean newobjectres = new PurchaseInvoiceResultBean();
	     try {
			
	    	 userDetails = userMasterServiceDAO.loadUserByUsername(userName.toUpperCase());
			 String userId = userDetails.getUserId();
			 
			 for(String purchaseInvoiceNo : alApprovedList){
				 newobjectres = purchaseInvoiceService.addPurchaseInvoiceMain( purchaseInvoiceNo,userId, approveDate);
			 }
	    	
		     newobjectres.setSuccess(true);
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);			
			throw new CustomException();
	
		}
		return newobjectres;
	}
}
