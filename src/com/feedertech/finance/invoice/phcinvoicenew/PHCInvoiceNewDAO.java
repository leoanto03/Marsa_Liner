package com.feedertech.finance.invoice.phcinvoicenew;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.invoice.BillOfLadingBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceServiceTAX;

public interface PHCInvoiceNewDAO {

	public List<PHCInvoiceNewBean> getAcctHeadComboList();

	public List<PHCInvoiceNewBean> getInvoiceNoList(String sAcctHeadCode);

	public List<PHCInvoiceNewBean> getVoyageList(String sVesselCode,String basedon);

	public List<CommonUtilityBean> getVoyageList();

	public List<PHCInvoiceNewBean> getPortList(String sVesselCode);

	public String getPHCRate(PHCInvoiceNewDetailBean objPHCInvoiceDetailBean);

	public PHCInvoiceNewBean getFeeRate(PHCInvoiceNewBean objPHCInvoiceBean);

	public List<PHCInvoiceNewBean> getPHCInvoiceList(int limit, int offset, String formCode, String userId, String basedon);


	public List<PHCInvoiceNewBean> savePHCInvoiceData(PHCInvoiceNewBean objPHCInvoiceBean, String userId);

	public PHCInvoiceNewBean getPHCInvoiceForView(String phcinvoiceNo);

	public PHCInvoiceNewBean getVesselVoyageDetail(String invoiceNumber);

	public List<PHCInvoiceNewBean> getBlList(PHCFilterBean objPHCInvoiceBean);

	public List<PHCInvoiceNewBean> getPayerList(PHCFilterBean objPHCInvoiceBean);

	public List<PHCInvoiceNewBean> getMloList(PHCFilterBean objPHCInvoiceBean);

	public String checkPayerForIndiaBankDetails(String phcInvoiceNo);

	/**
	 * for Mail
	 * 
	 */
	public String getUserPayerId(String payerAcctCode, String selection);

	public String getUserMailId(String userOrPayAcctId, String selection);

	public String getFileAttachedformat(String phcInvoiceNo);
	
	public int insertMailSentDetails(String phcInvoiceNo, String userId, String attachment, String userMailId, String payerMailId);

	public boolean checkbLRelated_payer(String payerName);

	public BillOfLadingBean viewBL(PHCInvoiceNewBean phcInvoiceBean, String billType);

	public void updateMailSentDetails(int emailSeq);
	
	public void updateMailSentErrorDetails(int seq,String msg) throws Exception;

	public List<InvoiceServiceTAX> printInvoicetaxList(String phcInvoiceNo);
	
	public boolean deleteInvoice(String phcInvoiceNo);

	public PHCInvoiceNewBean getPHCExchangeRate(PHCInvoiceNewBean objPHCInvoiceBean);
	
	public List<PendingPhcBean> viewPhcPendingList(PHCFilterBean objPHCInvoiceBean);
	
	public PHCInvoiceNewResultBean viewPhcPendingList(String blNo, Integer flag, String bookdtlid);
	
	public String getSlotstatus(String blNo);
	
	public List<PHCInvoiceNewBean> getPayerDetails(PHCFilterBean objPHCInvoiceBean);
	
	public List<PHCInvoiceNewBean> saveTempData(PHCInvoiceNewBean objPHCInvoiceBean, String userId,String mode);
	
	public List<PHCInvoiceNewBean> getPHCInvoiceListtemp(PHCFilterBean objPHCInvoiceBean);
	
	public List<SelectivityBean> getPayerListDtls();

	public List<PHCInvoiceNewBean> getVoyageFilerList(String vesselCode);
	
	public Boolean checkPayment (String invoiceNo);
	
	public List<PHCInvoiceNewBean> searchportDtl(PHCInvoiceNewBean objPHCInvoiceNewBean) throws Exception;
	
	public List<PHCInvoiceNewBean> getVesselphcList();
	
	public List<PHCInvoiceNewBean> getPortphcList();

	
	

}
