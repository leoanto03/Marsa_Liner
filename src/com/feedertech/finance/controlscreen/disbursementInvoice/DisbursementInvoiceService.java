package com.feedertech.finance.controlscreen.disbursementInvoice;

import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PrintPurchaseInvoiceBean;

public interface DisbursementInvoiceService {

	public List<DisbursementInvoiceBean> getDisbursemenrInvoiceList(String formCode, String userId);
	
	public List<DisbursementInvoiceBean> getDisbursemenrSerachInvoiceList(String formCode, String userId,String allocno);
	
	List<DisbursementInvoiceBean> getdisbursementinvoice(String pocode);


	
	public DisbursementInvoiceResultBean allocateInvoice(DisbursementInvoiceBean objDisbursementInvoiceBean);
	
	public DisbursementInvoiceResultBean getDisPortCostSplit(DisbursementInvoiceBean objDisbursementInvoiceBean);
	
	public DisbursementInvoiceResultBean getDisAgencyCostSplit(DisbursementInvoiceBean objDisbursementInvoiceBean);
	
	public DisbursementInvoiceResultBean getAgencyMonFeeSplit(DisbursementInvoiceBean objDisbursementInvoiceBean);
	
	public DisbursementInvoiceResultBean getDisOtherCostSplit(DisbursementInvoiceBean objDisbursementInvoiceBean);
	
	public DisbursementInvoiceResultBean getDisTHCCostSplit(DisbursementInvoiceBean objDisbursementInvoiceBean);
	
	public DisbursementInvoiceResultBean getDisTSTHCCostSplit(DisbursementInvoiceBean objDisbursementInvoiceBean);

	public DisbursementInvoiceBean getViewData(String disbursementNo);
	
	public DisbursementInvoiceBean getViewPIAData(String disbursementNo);

	public DisbursementInvoiceDtlBean getEstAmount(DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean);

	public DisbursementInvoiceResultBean getProvisionalList(ProvisionalAllocationBean objProvisionalAllocationBean);

	public boolean allocateProvisionalInvoice(ProvisionalAllocationBean objProvisionalAllocationBean);

	public List<ProvisionalAllocationBean> getSavedAllocationList();

	public List<ProvisionalAllocationDtlBean> getDisbEstAmount(ProvisionalAllocationBean objProvisionalAllocationBean);

	public boolean saveProvisionAlloc(DisbursementInvoiceBean objDisbursementInvoiceBean);
	List<DisbursementInvoiceBean> getMonthlyDisbursementList(String agentCode);
	DisbursementInvoiceResultBean getMonthlyDisbursementVoyageList(String agent, String month);
	
	DisbursementInvoiceResultBean getEstAmtList(String acctHdCode, String voyage);

	public PrintPurchaseInvoiceBean getPurchaseInvoiceForView(String sInvoiceNo);

	public double getDisbEstAmountOthers(ProvisionalAllocationBean objProvisionalAllocationBean);

	public List<DisbursementInvoiceBean> getAgentDisbList();

	public DisbursementInvoiceResultBean approve(String disbursementNo, String invoiceDate) throws Exception;
	
	public DisbursementInvoiceResultBean approveNew(DisbursementInvoiceBean objDisbursementInvoiceBean) throws Exception;


	public DisbursementInvoiceBean reject(String disbursementNo);
	
	public boolean updateProvisionAllocDraft(DisbursementInvoiceBean objDisbursementInvoiceBean);
	
	public boolean updateProvisionAlloc(DisbursementInvoiceBean objDisbursementInvoiceBean);
	
	public boolean approveProvisionAlloc(DisbursementInvoiceBean objDisbursementInvoiceBean);
	
	public DisbursementInvoiceResultBean checkDraft(String acctHead,String voyage,String port,String invoiceNo);
	
	public String checkPartyInv(String partyInvNo);

	public DisbursementInvoiceResultBean rejectDisAllocation(ProvisionalAllocationBean objProvisionalAllocationBean);

	public List<ProvisionalAllocationBean> getCharges(DisbursementInvoiceDtlBean disbursementInvoiceDtlBean);
	
	public List<ProvisionalAllocationBean> 	getAllocateCharges(DisbursementInvoiceDtlBean disbursementInvoiceDtlBean);

	public DisbursementInvoiceDtlBean deletePIA(String dNo) throws Exception;
	
	public List<DisbursementInvoiceBean> getvoyageUnallocatedList(DisbursementInvoiceBean invoiceBean);
	
	public DisbursementInvoiceBean getvoyageUnallocatedList1(DisbursementInvoiceBean invoiceBean);

	public DisbursementInvoiceResultBean getAmount(DisbursementInvoiceDtlBean disbursementInvoiceDtlBean);

	public DisbursementInvoiceResultBean saveDisAllocation(ProvisionalAllocationBean objProvisionalAllocationBean);
	
	public DisbursementInvoiceResultBean approveMonitoringFee(DisbursementInvoiceBean objDisbursementInvoiceBean);
	
	public List<DisbursementInvoiceBean> getDisbursemenrInvoiceListAll(String formCode, String userId);

	public void insertFiles(String piano, String originalFilename, String filepath);
	
	public void insertInvoiceFile(String invoiceNo, List<String> fileNames, String filePath);
	
	public List getPortList(String voyage);
	
	public List<DisbursementInvoiceBean> getSmileCcgSeviceVoyagesList() throws CustomException;

	public List getPortList1();
	
	public List<String> getWPRDisabledAccountHeads() throws CustomException;
	
	public double[] getCorrectedEstimateAmount(DisbursementInvoiceDtlBean invoiceBean) throws Exception;

	public void deleteInvoice(String invoiceId);
}
