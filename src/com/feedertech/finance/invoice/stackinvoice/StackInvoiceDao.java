package com.feedertech.finance.invoice.stackinvoice;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.common.util.CustomException;

public interface StackInvoiceDao {
	public List<StackInvoiceBean> getPendingInvoiceList(StackInvoiceBean bean);

	public List<StackInvoiceBean> getGeneralInvoiceList(int limit, int offset, String formCode, String userId) throws CustomException;

	public List<StackInvoiceBean> getGeneralInvoiceViewList(int limit, int offset, String formCode, String userId) throws CustomException;

	public List<StackInvoiceBean> getGeneralInvoiceSearchList(int limit, int offset, String formCode, String userId,String invoiceNo) throws CustomException;
	public List<StackInvoiceBean> getMloMaster(String sCustomerCode, String sPol);

	public List<StackInvoiceBean> getCustomerList();
	
	List<StackInvoiceBean> getinvoiceNo(String pocode);


	public List<StackInvoiceBean> getportList(String sVoyageCode);

	public List<StackInvoiceBean> getAccountHeadList();

	public StackInvoiceResultBean saveGeneralInvoice(StackInvoiceBean objGeneralInvoiceBean,String userId,String mode) throws Exception;

	public List<StackInvoiceBean> getBlList(String sVoyageCode, String sPol, String sCustomer);

	public StackInvoiceBean edit(String generalInvoiceNo);

	public List<StackInvoiceBean> getVesselList();

	public List<StackInvoiceBean> getVoyageList(String vesselCode);

	public List<StackInvoiceBean> getCompanyList();

	public String getCompanyCurrency(String sCompanyCode);

	public PrintStackInvoiceBean getGeneralInvoiceForView(String invoiceNo);

	public BunkerRateEmployeeBean getUserMail(String userId);

	public String getPayerMail(String userId);

	public ArrayList getSlotDetail(String voyage, String mloCode, String pol, String pod, String invoiceNo);

	public StackInvoiceBean fetchDetailList(String sBlno);

	public boolean reverseInvoice(String invoiceNo);
}
