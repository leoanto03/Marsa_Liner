package com.feedertech.commercial.purchaseOrder;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.postingservice.PostingBean;

public interface PurchaseOrderDAO {

	public List<PurchaseOrderBean> getPurchaseOrderList() throws CustomException;
	public List<PurchaseOrderBean> getPurchaseOrderList1() throws CustomException;
	
	public List<PurchaseOrderBean> getPurchaseOrderconfirmList() throws CustomException;

	public List<PurchaseOrderBean> getPurchaseSurveyorOrderconfirmList() throws CustomException;

	public void updatePurchaseOrder(PurchaseOrderBean purchaseOrderBean) throws CustomException;
	public void updatePurchaseOrder1(PurchaseOrderBean purchaseOrderBean) throws CustomException;

	public PurchaseOrderBean getPurchaseOrder(String purchaseOrderId);
	public PurchaseOrderBean getPurchaseOrderPrint(String purchaseOrderId);
	public PurchaseOrderBean getPurchaseOrder1(String purchaseOrderId);
	public PurchaseOrderBean verifyRemarksSurveyor(PurchaseOrderBean purchaseOrderBean) throws CustomException;
	public PurchaseOrderBean cancelPOSurveyor(String purchaseOrderId);
	public List<PurchaseOrderBean> getVoyageList() throws CustomException;

	public PurchaseOrderBean cancelPO(String purchaseOrderId);

	public PurchaseOrderBean verifyRemarks(PurchaseOrderBean purchaseOrderBean) throws CustomException;

	public List<PurchaseOrderBean> getPhysicalSupplierList();

	public boolean addPhysicalSupplier(String physicalSupplier);
	PurchaseOrderBean sendEmailConfirmation(PurchaseOrderBean purchaseOrderBean,PostingBean postingBean) throws Exception;
	
	PurchaseOrderBean sendMail(String purchaseOrderNo) throws CustomException;
	
	public List<PurchaseOrderBean> getPurchaseOrderLabInvConf() throws CustomException;
	
	public PurchaseOrderBean verifyRemarksLabInvConfPO(PurchaseOrderBean purchaseOrderBean) throws CustomException;

	public PurchaseOrderBean cancelLabInvConfPO(String purchaseOrderId) throws CustomException;
	
	public List<PurchaseOrderBean> getlabInvoiceConfirmListPO() throws CustomException;
	
	public PurchaseOrderBean sendMailLabInvConfPO(String purchaseOrderNo) throws CustomException;

	public String generateExcelReport(String path, String number) throws IOException;

	public boolean sentFeedbacktoMaster(HttpServletRequest request, HttpServletResponse response, String poNumber) throws Exception;

	public PurchaseOrderBean submitFeedback(PurchaseOrderBean purchaseOrderBean) throws IOException;

	public boolean checkPOFeedbackSumitted(String poNumber) throws IOException;

	public PurchaseOrderBean viewPOFeedback(String purchaseOrderId);
	
	public List<PurchaseOrderBean> getsupplierFeedbackList() throws CustomException;

	public List<PurchaseOrderBean> getsupplierFeedbackConfirmList() throws CustomException;

	public boolean deleteandreSendMailFeedback(HttpServletRequest request, HttpServletResponse response, String poNumber) throws Exception;

	public List<SupplierMonthlyFeedbackBean> getsupplierMonthlyFeedbackList(String yearID, String portCode) throws CustomException;
	void insertFiles(String poNo, String filename, String path);
	boolean deleteuploadedFiles(PurchaseOrderBean purchaseOrderBean);
	java.util.Map<String, Object> syncOldPOFilesToPurchaseInvoice(String purchaseOrderNo, boolean dryRun);

}
