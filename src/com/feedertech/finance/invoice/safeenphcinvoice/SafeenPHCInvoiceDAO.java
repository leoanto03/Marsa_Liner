package com.feedertech.finance.invoice.safeenphcinvoice;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.BillOfLadingBean;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceServiceTAX;

public interface SafeenPHCInvoiceDAO {

	ArrayList getActivityList(String voyageId) throws CustomException;
	
	public List<SafeenPHCInvoiceBean> getAcctHeadComboList();

	public List<SafeenPHCInvoiceBean> getInvoiceNoList(String sAcctHeadCode);

	public List<SafeenPHCInvoiceBean> getVoyageList(String sVesselCode);

	public List<CommonUtilityBean> getVoyageList();

	public List<SafeenPHCInvoiceBean> getPortList(String sVesselCode);

	public String getPHCRate(SafeenPHCInvoiceDetailBean objPHCInvoiceDetailBean);

	public SafeenPHCInvoiceBean getFeeRate(SafeenPHCInvoiceBean objPHCInvoiceBean);

	public List<SafeenPHCInvoiceBean> getPHCInvoiceList(int limit, int offset, String formCode, String userId);


	public List<SafeenPHCInvoiceBean> savePHCInvoiceData(SafeenPHCInvoiceBean objPHCInvoiceBean, String userId);

	public SafeenPHCInvoiceBean getPHCInvoiceForView(String phcinvoiceNo);

	public SafeenPHCInvoiceBean getVesselVoyageDetail(String invoiceNumber);

	public List<SafeenPHCInvoiceBean> getBlList(SafeenPHCFilterBean objPHCInvoiceBean);

	public List<SafeenPHCInvoiceBean> getPayerList(SafeenPHCFilterBean objPHCInvoiceBean);

	public List<SafeenPHCInvoiceBean> getMloList(SafeenPHCFilterBean objPHCInvoiceBean);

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

	public BillOfLadingBean viewBL(SafeenPHCInvoiceBean phcInvoiceBean, String billType);

	public void updateMailSentDetails(int emailSeq);
	
	public void updateMailSentErrorDetails(int seq,String msg) throws Exception;

	public List<InvoiceServiceTAX> printInvoicetaxList(String phcInvoiceNo);
	
	public boolean deleteInvoice(String phcInvoiceNo);

	public SafeenPHCInvoiceBean getPHCExchangeRate(SafeenPHCInvoiceBean objPHCInvoiceBean);
	
	public List<PendingPhcBean> viewPhcPendingList(SafeenPHCFilterBean objPHCInvoiceBean);
	
	public SafeenPHCInvoiceResultBean viewPhcPendingList(String blNo, Integer flag, String bookdtlid);
	
	public String getSlotstatus(String blNo);
	
	public List<SafeenPHCInvoiceBean> getPayerDetails(SafeenPHCFilterBean objPHCInvoiceBean);
	
	public List<SafeenPHCInvoiceBean> saveTempData(SafeenPHCInvoiceBean objPHCInvoiceBean, String userId,String mode);
	
	public List<SafeenPHCInvoiceBean> getPHCInvoiceListtemp(SafeenPHCFilterBean objPHCInvoiceBean);
	
	public List<SelectivityBean> getPayerListDtls();

	public List<SafeenPHCInvoiceBean> getVoyageFilerList(String vesselCode);
	
	public Boolean checkPayment (String invoiceNo);
	
	public List<SafeenPHCInvoiceBean> searchportDtl(SafeenPHCInvoiceBean objPHCInvoiceNewBean) throws Exception;

	public List<CommonUtilityBean> getVesselList();
	
	public List<SafeenPHCInvoiceBean> getVesselphcList();
	
	public List<SafeenPHCInvoiceBean> getPortphcList();


	public List<SafeenPHCInvoiceBean> viewPendingPhcToInvoiceList(SafeenPHCFilterBean objPHCInvoiceBean,String mode);
	
	

}
