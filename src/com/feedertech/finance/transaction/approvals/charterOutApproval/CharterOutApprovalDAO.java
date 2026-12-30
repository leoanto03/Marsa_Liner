package com.feedertech.finance.transaction.approvals.charterOutApproval;

import java.util.List;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.common.util.CustomException;



public interface CharterOutApprovalDAO {
	
	public List<CharterOutApproval> getInvoiceList(int limit, int offset, String formCode, String userId) throws CustomException;
	
	public boolean saveInvoiceForOwner(CharterOutApproval objInvoiceForOwnerBean) throws Exception;
	
	public PrintCharterOutApprovalBean getInvoiceForView(String invoiceNo);

	public BunkerRateEmployeeBean getUserMail(String userId);

	public String getPayerMail(String userId);

	public boolean ApproveVoucher(String invoiceNo);

	public boolean RejectVoucSher(String invoiceNo);
}