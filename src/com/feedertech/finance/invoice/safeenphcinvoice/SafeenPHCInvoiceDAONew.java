package com.feedertech.finance.invoice.safeenphcinvoice;

import java.util.List;

import com.feedertech.finance.transaction.pendingBL.PendingBLBeanDTO;

public interface SafeenPHCInvoiceDAONew {
	
	public List<SafeenPHCInvoiceBean> viewPendingPhcToInvoiceList(SafeenPHCFilterBean objPHCInvoiceBean,String mode);

	public SafeenPHCInvoiceResultBean viewPhcDetail(String blNo, Integer flag, String bookdtlid, String slNo, String payer, String Quotshipment,String mode);
	
	public boolean checkBlExistWthSamePayer(String blNo, String payer,String voyageId);

	List<SafeenPHCInvoiceBean> getPendingBill(SafeenPHCFilterBean objPHCInvoiceBean, List<SafeenPHCInvoiceBean> pendingInvoiceList);
	
	public List<SafeenPHCInvoiceBean> getLoadingDetailsByBL(String blNo);
	
	void getDeletePendingBill (List<SafeenPHCInvoiceBean> delList);
	
	public List<SafeenPHCInvoiceBean> viewTempPendingPhcToInvoiceList(PendingBLBeanDTO objPendingBLBeanDTO);

	
}
