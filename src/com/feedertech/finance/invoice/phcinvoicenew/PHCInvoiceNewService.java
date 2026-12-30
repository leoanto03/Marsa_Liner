package com.feedertech.finance.invoice.phcinvoicenew;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;

public interface PHCInvoiceNewService {

	public List<PHCInvoiceNewBean> getAcctHeadComboList();

	public List<PHCInvoiceNewBean> getInvoiceNoList(String sAcctHeadCode);

	public List<PHCInvoiceNewBean> getVoyageList(String sVesselCode, String basedon);

	public List<CommonUtilityBean> getVoyageAllList();

	public List<PHCInvoiceNewBean> getPortList(String sVesselCode);

	public String getPHCRate(PHCInvoiceNewDetailBean objPHCInvoiceDetailBean);

	public PHCInvoiceNewBean getFeeRate(PHCInvoiceNewBean objPHCInvoiceBean);

	public List<PHCInvoiceNewBean> getPHCInvoiceList(int limit, int offset, String formCode, String userId, String basedon) throws Exception;

	public List<PHCInvoiceNewBean> saveCRData(PHCInvoiceNewBean objPHCInvoiceBean, String userId);

	public PHCInvoiceNewBean getVesselVoyageDetail(String creditCode);

	public PHCInvoiceNewBean getPHCInvoiceForView(String phcinvoiceNo);

	public List<PHCInvoiceNewBean> getBlList(PHCFilterBean objPHCInvoiceBean);

	public List<PHCInvoiceNewBean> getPayerList(PHCFilterBean objPHCInvoiceBean);

	public List<PHCInvoiceNewBean> getMloList(PHCFilterBean objPHCInvoiceBean);

	public String checkPayerForIndiaBankDetails(String phcInvoiceNo);

	public PHCInvoiceNewResultBean sendMailForPHCInvoice(String phcInvoiceNo, String compCode,String mailId,String UserId, String selectedInvDropDown);
	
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
	
	void excellExport(PHCInvoiceNewResultBean objPHCInvoiceNewResultBean, PHCInvoiceNewBean objPHCInvoiceNewBean,String pdfFile);

	public List<PHCInvoiceNewBean> searchportDtl(PHCInvoiceNewBean objPHCInvoiceNewBean) throws Exception;
	
	public List<PHCInvoiceNewBean> getVesselphcList();
	
	public List<PHCInvoiceNewBean> getPortphcList();

	


	
}
