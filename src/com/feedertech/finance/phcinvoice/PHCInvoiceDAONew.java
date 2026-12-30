package com.feedertech.finance.phcinvoice;

import java.util.List;

import com.feedertech.finance.invoice.phcinvoicenew.PHCFilterBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewResultBean;
import com.feedertech.finance.transaction.pendingBL.PendingBLBeanDTO;

public interface PHCInvoiceDAONew {
	
	public List<PHCInvoiceBeanNew> viewPendingPhcToInvoiceList(PHCFilterBean objPHCInvoiceBean,String mode);

	public PHCInvoiceNewResultBean viewPhcDetail(String blNo, Integer flag, String bookdtlid, String slNo, String payer, String Quotshipment,String mode);
	
	public boolean checkBlExistWthSamePayer(String blNo, String payer,String voyageId);

	List<PHCInvoiceBeanNew> getPendingBill(PHCFilterBean objPHCInvoiceBean, List<PHCInvoiceBeanNew> pendingInvoiceList);
	
	public List<PHCInvoiceBeanNew> getLoadingDetailsByBL(String blNo);
	
	void getDeletePendingBill (List<PHCInvoiceBeanNew> delList);
	
	public List<PHCInvoiceBeanNew> viewTempPendingPhcToInvoiceList(PendingBLBeanDTO objPendingBLBeanDTO);

	
}
