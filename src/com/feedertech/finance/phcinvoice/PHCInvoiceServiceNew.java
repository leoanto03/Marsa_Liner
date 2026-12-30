package com.feedertech.finance.phcinvoice;

import java.util.List;

import com.feedertech.finance.invoice.phcinvoicenew.PHCFilterBean;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewResultBean;

public interface PHCInvoiceServiceNew {

	public List<PHCInvoiceBeanNew> viewPendingPhcToInvoiceList(PHCFilterBean objPHCInvoiceBean,String mode);

	public PHCInvoiceNewResultBean viewPhcDetail(String blNo, Integer flag, String bookdtlid, String slNo,String pr,String sp,String mode);

	public boolean checkBlExistWthSamePayer(String blNo, String payer,String voyage);

}
