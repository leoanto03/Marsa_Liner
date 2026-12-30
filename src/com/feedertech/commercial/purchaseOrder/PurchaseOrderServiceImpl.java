package com.feedertech.commercial.purchaseOrder;

import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CustomException;

@Transactional
@Service
public class PurchaseOrderServiceImpl implements PurchaseOrderService {

	@Autowired
	PurchaseOrderDAO objPurchaseOrderDAO;

	@Override
	public List<PurchaseOrderBean> getPurchaseOrderList() throws CustomException {
		return objPurchaseOrderDAO.getPurchaseOrderList();
	}
	@Override
	public List<PurchaseOrderBean> getPurchaseOrderList1() throws CustomException {
		return objPurchaseOrderDAO.getPurchaseOrderList1();
	}
	
	
	@Override
	public List<PurchaseOrderBean> getPurchaseOrderconfirmList() throws CustomException {
		return objPurchaseOrderDAO.getPurchaseOrderconfirmList();
	}
	@Override
	public List<PurchaseOrderBean> getPurchaseSurveyorOrderconfirmList() throws CustomException {
		return objPurchaseOrderDAO.getPurchaseSurveyorOrderconfirmList();
	}
	
	

	@Override
	public List<PurchaseOrderBean> getVoyageList() throws CustomException {
		return objPurchaseOrderDAO.getVoyageList();
	}

	@Override
	public PurchaseOrderBean getPurchaseOrder(String purchaseOrderId) {
		return objPurchaseOrderDAO.getPurchaseOrder(purchaseOrderId);
	}

	@Override
	public PurchaseOrderBean getPurchaseOrderPrint(String purchaseOrderId) {
		return objPurchaseOrderDAO.getPurchaseOrderPrint(purchaseOrderId);
	}
	
	@Override
	public PurchaseOrderBean getPurchaseOrder1(String purchaseOrderId) {
		return objPurchaseOrderDAO.getPurchaseOrder1(purchaseOrderId);
	}

	@Transactional
	@Override
	public void updatePurchaseOrder(PurchaseOrderBean purchaseOrderBean) throws CustomException {
		objPurchaseOrderDAO.updatePurchaseOrder(purchaseOrderBean);
	}
	
	@Transactional
	@Override
	public void updatePurchaseOrder1(PurchaseOrderBean purchaseOrderBean) throws CustomException {
		objPurchaseOrderDAO.updatePurchaseOrder1(purchaseOrderBean);
	}


	@Override
	public PurchaseOrderBean cancelPOSurveyor(String purchaseOrderId) {
		return objPurchaseOrderDAO.cancelPOSurveyor(purchaseOrderId);
	}

	@Override
	public PurchaseOrderBean verifyRemarksSurveyor(PurchaseOrderBean purchaseOrderBean) throws CustomException {
		return objPurchaseOrderDAO.verifyRemarksSurveyor(purchaseOrderBean);
	}

	@Override
	public PurchaseOrderBean cancelPO(String purchaseOrderId) {
		return objPurchaseOrderDAO.cancelPO(purchaseOrderId);
	}

	@Transactional(rollbackFor = Exception.class)
	@Override
	public PurchaseOrderBean verifyRemarks(PurchaseOrderBean purchaseOrderBean) throws CustomException {
		return objPurchaseOrderDAO.verifyRemarks(purchaseOrderBean);
	}

	@Override
	public List<PurchaseOrderBean> getPhysicalSupplierList() {
		return objPurchaseOrderDAO.getPhysicalSupplierList();
	}

	@Override
	public boolean addPhysicalSupplier(String physicalSupplier) {
		return objPurchaseOrderDAO.addPhysicalSupplier(physicalSupplier);
	}
	@Override
	public PurchaseOrderBean sendMail(String purchaseOrderNo) throws CustomException {
		
		return objPurchaseOrderDAO.sendMail(purchaseOrderNo);
	}
	@Override
	public List<PurchaseOrderBean> getPurchaseOrderLabInvConf() throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseOrderDAO.getPurchaseOrderLabInvConf();
	}
	@Override
	public PurchaseOrderBean verifyRemarksLabInvConfPO(PurchaseOrderBean purchaseOrderBean) throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseOrderDAO.verifyRemarksLabInvConfPO(purchaseOrderBean);
	}
	@Override
	public PurchaseOrderBean cancelLabInvConfPO(String purchaseOrderId) throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseOrderDAO.cancelLabInvConfPO(purchaseOrderId);
	}
	@Override
	public List<PurchaseOrderBean> getlabInvoiceConfirmListPO() throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseOrderDAO.getlabInvoiceConfirmListPO();
	}
	@Override
	public PurchaseOrderBean sendMailLabInvConfPO(String purchaseOrderNo) throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseOrderDAO.sendMailLabInvConfPO(purchaseOrderNo);
	}

	@Override
	public String generateExcelReport(String path, String number) throws IOException {
		// TODO Auto-generated method stub
		return objPurchaseOrderDAO.generateExcelReport(path, number);
	}

	@Override
	public boolean sentFeedbacktoMaster(HttpServletRequest request, HttpServletResponse response, String poNumber) throws Exception {
		// TODO Auto-generated method stub
		return objPurchaseOrderDAO.sentFeedbacktoMaster(request, response,poNumber);
	}

	@Override
	public PurchaseOrderBean submitFeedback(PurchaseOrderBean purchaseOrderBean) throws IOException {
		// TODO Auto-generated method stub
		return objPurchaseOrderDAO.submitFeedback(purchaseOrderBean);
	}

	@Override
	public boolean checkPOFeedbackSumitted(String poNumber) throws IOException {
		// TODO Auto-generated method stub
		return objPurchaseOrderDAO.checkPOFeedbackSumitted(poNumber);
	}

	@Override
	public PurchaseOrderBean viewPOFeedback(String purchaseOrderId) {
		return objPurchaseOrderDAO.viewPOFeedback(purchaseOrderId);
	}
	
	@Override
	public List<PurchaseOrderBean> getsupplierFeedbackList() throws CustomException {
		return objPurchaseOrderDAO.getsupplierFeedbackList();
	}
	
	@Override
	public List<PurchaseOrderBean> getsupplierFeedbackConfirmList() throws CustomException {
		return objPurchaseOrderDAO.getsupplierFeedbackConfirmList();
	}

	@Override
	public boolean deleteandreSendMailFeedback(HttpServletRequest request, HttpServletResponse response, String poNumber) throws Exception {
		// TODO Auto-generated method stub
		return objPurchaseOrderDAO.deleteandreSendMailFeedback(request, response,poNumber);
	}
	
	@Override
	public List<SupplierMonthlyFeedbackBean> getsupplierMonthlyFeedbackList(String yearID, String portCode) throws CustomException {
		return objPurchaseOrderDAO.getsupplierMonthlyFeedbackList(yearID, portCode);
	}
	
	@Override
	public void insertFiles(String poNo, String filename, String path) {
		objPurchaseOrderDAO.insertFiles(poNo, filename, path);
	}

	@Override
	public boolean deleteuploadedFiles(PurchaseOrderBean purchaseOrderBean) {
		return objPurchaseOrderDAO.deleteuploadedFiles(purchaseOrderBean);
	}

	// one-time sync: no transaction, so one failing file cannot undo the files already copied
	@Transactional(propagation = org.springframework.transaction.annotation.Propagation.NOT_SUPPORTED)
	@Override
	public java.util.Map<String, Object> syncOldPOFilesToPurchaseInvoice(String purchaseOrderNo, boolean dryRun) {
		return objPurchaseOrderDAO.syncOldPOFilesToPurchaseInvoice(purchaseOrderNo, dryRun);
	}

}
