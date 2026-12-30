package com.feedertech.finance.invoice.safeenphcinvoice;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface SafeenPHCInvoiceService {

	ArrayList getActivityList(String voyageId) throws CustomException;
	
	public List<SafeenPHCInvoiceBean> getAcctHeadComboList();

	public List<SafeenPHCInvoiceBean> getInvoiceNoList(String sAcctHeadCode);

	public List<SafeenPHCInvoiceBean> getVoyageList(String sVesselCode);

	public List<CommonUtilityBean> getVoyageAllList();

	public List<SafeenPHCInvoiceBean> getPortList(String sVesselCode);

	public String getPHCRate(SafeenPHCInvoiceDetailBean objPHCInvoiceDetailBean);

	public SafeenPHCInvoiceBean getFeeRate(SafeenPHCInvoiceBean objPHCInvoiceBean);

	public List<SafeenPHCInvoiceBean> getPHCInvoiceList(int limit, int offset, String formCode, String userId) throws Exception;

	public List<SafeenPHCInvoiceBean> saveCRData(SafeenPHCInvoiceBean objPHCInvoiceBean, String userId);

	public SafeenPHCInvoiceBean getVesselVoyageDetail(String creditCode);

	public SafeenPHCInvoiceBean getPHCInvoiceForView(String phcinvoiceNo);

	public List<SafeenPHCInvoiceBean> getBlList(SafeenPHCFilterBean objPHCInvoiceBean);

	public List<SafeenPHCInvoiceBean> getPayerList(SafeenPHCFilterBean objPHCInvoiceBean);

	public List<SafeenPHCInvoiceBean> getMloList(SafeenPHCFilterBean objPHCInvoiceBean);

	public String checkPayerForIndiaBankDetails(String phcInvoiceNo);

	public SafeenPHCInvoiceResultBean sendMailForPHCInvoice(String phcInvoiceNo, String compCode,String mailId,String UserId, String selectedInvDropDown);
	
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
	
	void excellExport(SafeenPHCInvoiceResultBean objPHCInvoiceNewResultBean, SafeenPHCInvoiceBean objPHCInvoiceNewBean,String pdfFile);

	public List<SafeenPHCInvoiceBean> searchportDtl(SafeenPHCInvoiceBean objPHCInvoiceNewBean) throws Exception;

	public List<CommonUtilityBean> getVesselList();
	
	public List<SafeenPHCInvoiceBean> getVesselphcList();
	
	public List<SafeenPHCInvoiceBean> getPortphcList();

	


	public List<SafeenPHCInvoiceBean> viewPendingPhcToInvoiceList(SafeenPHCFilterBean objPHCInvoiceBean,String mode);

	public SafeenPHCInvoiceResultBean viewPhcDetail(String blNo, Integer flag, String bookdtlid, String slNo,String pr,String sp,String mode);

	public boolean checkBlExistWthSamePayer(String blNo, String payer,String voyage);

	
}
