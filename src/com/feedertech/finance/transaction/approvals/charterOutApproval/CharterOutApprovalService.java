package com.feedertech.finance.transaction.approvals.charterOutApproval;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;



public interface CharterOutApprovalService {
	
	public List<CharterOutApproval> getInvoiceList(int limit, int offset, String formCode, String userId) throws Exception;
	
	public boolean saveInvoiceForOwner(CharterOutApproval objInvoiceForOwnerBean) throws Exception;
	
	public PrintCharterOutApprovalBean getInvoiceForView(String invoiceNo);

	public BunkerRateEmployeeBean getUserMail(String userId);

	public String getPayerMail(String payerId);

	public String generatePDF(Email email, PrintCharterOutApprovalBean objGeneralInvoiceBean, HttpServletRequest request, HttpServletResponse response, String path);

	public boolean ApproveVoucher(String invoiceNo);

	public boolean RejectVoucSher(String invoiceNo);

}