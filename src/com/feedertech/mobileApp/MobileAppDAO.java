package com.feedertech.mobileApp;

import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.transaction.paymentInformation.PaymentInformationBean;
import com.feedertech.master.employee.empmaster.EmpmasterBean;


public interface MobileAppDAO {
	
	public MobileAppResultBean registerEmployee(MobLoginBean userLogin) throws Exception;
	
	public MobileAppResultBean getCustomerList();
	
	public MobileAppResultBean getCustomerDetails(String customerCode);

	public MobileAppResultBean getPortToPortChart(String pol,String pod,String customerCode);
	
	public MobileAppResultBean getPortList();
	
	public boolean signUp(EmpmasterBean objEmpmasterBean);
	
	public EmpmasterBean getExtraDetEmp(String empId);
	
	public boolean checkRegisteredEmp(String empId);
	
	public boolean logout(String employeeId);
	
	public List<CommentsBean> getCommentList(String customerCode);
	
	public MobileAppResultBean saveComment(String customerCode,String deviceId,String comment,String followUpDate,String assignedTo,String personmet);
	
	public MobileAppResultBean getPortIsoList();
	
	public List<CompleteListBean> getCustomerListForAll();
	
	public MobileAppResultBean getPortToPortISOChart(String pol,String pod,String customerCode);
	
	public List<SelectivityBean> getEmpList();
	
	public List<NotificationBean> getNotificationDtl(String empId);
	
	public MobileAppResultBean updateNotification(String empId,String mloCommId);
	
	public List<CommonUtilityBean> getSubAccountCodeListTradeDebtorsCR(String userId) ;
	
	public CustomMasterBean getCustomCommDetail(String mloCode,String validfrom,String validtill) ;

	public List<PaymentInformationBean> getPaymentInformationList();
	
	boolean approvePaymentOrder(List<String> alApprovedList, List<String> alPendingList, String userId);

	public List<DisbursementInvoiceBean> getDisbursemenrInvoiceList();

	public List<PurchaseInvoiceListBean> getPurchaseInvHdrDraftList(String formCode, String userId) throws CustomException;

	public MobileAppResultBean appleRegister(EmpmasterBean objEmp);
}
