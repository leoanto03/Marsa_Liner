package com.feedertech.finance.controlscreen.disbursementInvoice;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;
import com.feedertech.finance.invoice.purchaseinvoice.PrintPurchaseInvoiceBean;

@Service
public class DisbursementInvoiceServiceImpl implements DisbursementInvoiceService{
	
	@Autowired
	DisbursementInvoiceDao objDisbursementInvoiceDao;

	@Autowired
	private AgencyTariffDetailService agencyTariffService;
	
	@Override
	public List<DisbursementInvoiceBean> getDisbursemenrInvoiceList(String formCode, String userId) {
		return objDisbursementInvoiceDao.getDisbursemenrInvoiceList(formCode, userId);
	}
	@Override
	public List<DisbursementInvoiceBean> getdisbursementinvoice(String pocode) {
		return objDisbursementInvoiceDao.getdisbursementinvoice(pocode); 
		
		
		
	}
	
	@Override
	public List<DisbursementInvoiceBean> getDisbursemenrSerachInvoiceList(String formCode, String userId,String allocno) {
		return objDisbursementInvoiceDao.getDisbursemenrSerachInvoiceList(formCode, userId,allocno); 
	}
	
	@Transactional
	@Override
	public DisbursementInvoiceResultBean allocateInvoice(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		return objDisbursementInvoiceDao.allocateInvoice(objDisbursementInvoiceBean);
	}
	
	@Override
	public void deleteInvoice(String invoiceNo) {
		objDisbursementInvoiceDao.deleteInvoice(invoiceNo);
	}
	
	@Override
	public DisbursementInvoiceResultBean getDisPortCostSplit(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		return objDisbursementInvoiceDao.getDisPortCostSplit(objDisbursementInvoiceBean);
	}
	
	@Override
	public DisbursementInvoiceResultBean getDisAgencyCostSplit(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		return objDisbursementInvoiceDao.getDisAgencyCostSplit(objDisbursementInvoiceBean);
	}
	
	@Override
	public DisbursementInvoiceResultBean getAgencyMonFeeSplit(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		return objDisbursementInvoiceDao.getAgencyMonFeeSplit(objDisbursementInvoiceBean);
	}
	
	@Override
	public DisbursementInvoiceResultBean getDisOtherCostSplit(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		return objDisbursementInvoiceDao.getDisOtherCostSplit(objDisbursementInvoiceBean);
	}
	
	@Override
	public DisbursementInvoiceResultBean getDisTHCCostSplit(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		return objDisbursementInvoiceDao.getDisTHCCostSplit(objDisbursementInvoiceBean);
	}
	
	@Override
	public DisbursementInvoiceResultBean getDisTSTHCCostSplit(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		return objDisbursementInvoiceDao.getDisTSTHCCostSplit(objDisbursementInvoiceBean);
	}

	@Override
	public DisbursementInvoiceBean getViewData(String disbursementNo) {
		return objDisbursementInvoiceDao.getViewData(disbursementNo);
	}
	
	@Override
	public DisbursementInvoiceBean getViewPIAData(String disbursementNo) {
		return objDisbursementInvoiceDao.getViewPIAData(disbursementNo);
	}

	@Override
	public DisbursementInvoiceDtlBean getEstAmount(DisbursementInvoiceDtlBean objDisbursementInvoiceDtlBean) {
		return objDisbursementInvoiceDao.getEstAmount(objDisbursementInvoiceDtlBean);
	}

	@Override
	public DisbursementInvoiceResultBean getProvisionalList(ProvisionalAllocationBean objProvisionalAllocationBean) {
		return objDisbursementInvoiceDao.getProvisionalList(objProvisionalAllocationBean);
	}

	@Override
	public boolean allocateProvisionalInvoice(ProvisionalAllocationBean objProvisionalAllocationBean) {
		return objDisbursementInvoiceDao.allocateProvisionalInvoice(objProvisionalAllocationBean);
	}

	@Override
	public List<ProvisionalAllocationBean> getSavedAllocationList() {
		return objDisbursementInvoiceDao.getSavedAllocationList();
	}

	@Override
	public List<ProvisionalAllocationDtlBean> getDisbEstAmount(ProvisionalAllocationBean objProvisionalAllocationBean) {
		return objDisbursementInvoiceDao.getDisbEstAmount(objProvisionalAllocationBean);
	}
	
	@Transactional
	@Override
	public boolean saveProvisionAlloc(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		return objDisbursementInvoiceDao.saveProvisionAlloc(objDisbursementInvoiceBean);
	}

	@Override
	public List<DisbursementInvoiceBean> getMonthlyDisbursementList(String agentCode) {
		return objDisbursementInvoiceDao.getMonthlyDisbursementList(agentCode);
	}

	@Override
	public DisbursementInvoiceResultBean getMonthlyDisbursementVoyageList(String agent, String month) {
		return objDisbursementInvoiceDao.getMonthlyDisbursementVoyageList(agent, month);
	}
	
	@Override
	public DisbursementInvoiceResultBean getEstAmtList(String acctHdCode, String voyage) {
		return objDisbursementInvoiceDao.getEstAmtList(acctHdCode,voyage);
	}

	@Override
	public PrintPurchaseInvoiceBean getPurchaseInvoiceForView(String sInvoiceNo) {
		return objDisbursementInvoiceDao.getPurchaseInvoiceForView(sInvoiceNo);
	}
	
	@Transactional
	@Override
	public DisbursementInvoiceResultBean saveDisAllocation(ProvisionalAllocationBean objProvisionalAllocationBean) {
		return objDisbursementInvoiceDao.saveDisAllocation(objProvisionalAllocationBean);
	}

	@Override
	public DisbursementInvoiceResultBean approveMonitoringFee(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		return objDisbursementInvoiceDao.approveMonitoringFee(objDisbursementInvoiceBean);
	}
	
	@Override
	public double getDisbEstAmountOthers(ProvisionalAllocationBean objProvisionalAllocationBean) {
		return objDisbursementInvoiceDao.getDisbEstAmountOthers(objProvisionalAllocationBean);
	}

	@Override
	public List<DisbursementInvoiceBean> getAgentDisbList() {
		return objDisbursementInvoiceDao.getAgentDisbList();
	}
	
	@Transactional
	@Override
	public DisbursementInvoiceResultBean approve(String disbursementNo, String invoiceDate) throws Exception {
		return objDisbursementInvoiceDao.approve(disbursementNo, invoiceDate);
	}
	
	@Transactional
	@Override
	public DisbursementInvoiceResultBean approveNew(DisbursementInvoiceBean objDisbursementInvoiceBean) throws Exception {
		return objDisbursementInvoiceDao.approveNew(objDisbursementInvoiceBean);
	}

	@Override
	public DisbursementInvoiceBean reject(String disbursementNo) {
		return objDisbursementInvoiceDao.reject(disbursementNo);
	}
	
	@Transactional
	@Override
	public boolean updateProvisionAllocDraft(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		return objDisbursementInvoiceDao.updateProvisionAllocDraft(objDisbursementInvoiceBean);
	}
	
	@Transactional
	@Override
	public boolean approveProvisionAlloc(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		return objDisbursementInvoiceDao.approveProvisionAlloc(objDisbursementInvoiceBean);
	}
	
	@Transactional
	@Override
	public boolean updateProvisionAlloc(DisbursementInvoiceBean objDisbursementInvoiceBean) {
		return objDisbursementInvoiceDao.updateProvisionAlloc(objDisbursementInvoiceBean);
	}
	
	@Override
	public DisbursementInvoiceResultBean checkDraft(String acctHead,String voyage,String port,String invoiceNo) {
		return objDisbursementInvoiceDao.checkDraft(acctHead,voyage,port,invoiceNo);
	}

	@Override
	public String checkPartyInv(String partyInvNo) {
		// TODO Auto-generated method stub
		return objDisbursementInvoiceDao.checkPartyInv(partyInvNo);
	}

	@Override
	public DisbursementInvoiceResultBean rejectDisAllocation(ProvisionalAllocationBean objProvisionalAllocationBean) {
		return objDisbursementInvoiceDao.rejectDisAllocation(objProvisionalAllocationBean);
	}

	@Override
	public List<ProvisionalAllocationBean> getCharges(DisbursementInvoiceDtlBean disbursementInvoiceDtlBean) {
		return objDisbursementInvoiceDao.getCharges(disbursementInvoiceDtlBean);
	}
	
	@Override
	public List<ProvisionalAllocationBean> getAllocateCharges(DisbursementInvoiceDtlBean disbursementInvoiceDtlBean) {
		return objDisbursementInvoiceDao.getAllocateCharges(disbursementInvoiceDtlBean);
	}
	
	@Override
	public DisbursementInvoiceResultBean getAmount(DisbursementInvoiceDtlBean disbursementInvoiceDtlBean) {
		return objDisbursementInvoiceDao.getAmount(disbursementInvoiceDtlBean);
	}

	@Override
	public DisbursementInvoiceDtlBean deletePIA(String dNo) throws Exception {
		return objDisbursementInvoiceDao.deletePIA(dNo);
	}

	@Override
	public List<DisbursementInvoiceBean> getvoyageUnallocatedList(DisbursementInvoiceBean invoiceBean) {
		// TODO Auto-generated method stub
		return objDisbursementInvoiceDao.getvoyageUnallocatedList(invoiceBean);
	}
	
	@Override
	public DisbursementInvoiceBean getvoyageUnallocatedList1(DisbursementInvoiceBean invoiceBean) {
		// TODO Auto-generated method stub
		return objDisbursementInvoiceDao.getvoyageUnallocatedList1(invoiceBean);
	}
	
	@Override
	public List<DisbursementInvoiceBean> getDisbursemenrInvoiceListAll(String formCode, String userId) {
		return objDisbursementInvoiceDao.getDisbursemenrInvoiceListAll(formCode, userId);
	}
	@Override
	public void insertFiles(String piano, String originalFilename, String filepath) {
		// TODO Auto-generated method stub
	    objDisbursementInvoiceDao.insertFiles(piano, originalFilename,filepath);
	}
	
	@Override
	public void insertInvoiceFile(String invoiceNo, List<String> fileNames, String filePath) {
		objDisbursementInvoiceDao.insertInvoiceFile(invoiceNo, fileNames,filePath);
	}
	
	@Override
	public List getPortList(String voyage) {
		return objDisbursementInvoiceDao.getPortList(voyage);
	}
	
	@Override
	public List<DisbursementInvoiceBean> getSmileCcgSeviceVoyagesList() throws CustomException {
		// TODO Auto-generated method stub
		return objDisbursementInvoiceDao.getSmileCcgSeviceVoyagesList();
	}
	
	@Override
	public List getPortList1() {
		return objDisbursementInvoiceDao.getPortList1();
	}
	
	@Override
	public List<String> getWPRDisabledAccountHeads() throws CustomException {
		return objDisbursementInvoiceDao.getWPRDisabledAccountHeads();
	}
	
	@Override
	public double[] getCorrectedEstimateAmount(DisbursementInvoiceDtlBean bean) throws Exception {
		String accountHeadCode = bean.getAccountHeadCode();
		String portWithSeq = null, port = null, portSeq = null;
		
		if(bean.getPortCode() != null && !bean.getPortCode().equals("")) {
			portWithSeq = bean.getPortCode();
			port = portWithSeq.split("-")[1];
			portSeq = portWithSeq.split("-")[0];
		}
		
		String voyage = bean.getVoyageCode();
		double correctedEstAmount = 0, estimateAmount = 0;
		
		List<String> thcPortCodes = Arrays.asList(
			    "CNXMN", "CNHUA", "CNSHA", "CNNGB", "KRINC", "KRPUS", "KRKAN",
			    "CNTSN", "CNTAO", "CNSHK", "CNXGG", "ESBST", "ESBCN", "CNNSA"
			);
		
		DisbursementInvoiceBean obj = new DisbursementInvoiceBean();
		obj.setAccountHeadCode(accountHeadCode);
		obj.setVoyageCode(voyage); obj.setVoyage(voyage);
		obj.setPort(port);
		obj.setPortSeq(portSeq == null ? 0 : Integer.parseInt(portSeq.trim()));
		
		if(accountHeadCode.equals("20050005")) {
			
			List<DisbursementInvoiceBean> portCostBreakup = objDisbursementInvoiceDao.getDisPortCostSplit(obj).getlDisbursementInvoiceList();
			for(DisbursementInvoiceBean obj1 : portCostBreakup) {
				if(obj1.getStatus() == null || !obj1.getStatus().equalsIgnoreCase("APPROVED")) {
					correctedEstAmount += obj1.getBcAmountCorrected();
					estimateAmount += obj1.getBcAmount();
				}
			}
			
		} else if (accountHeadCode.equals("20050001")) {
			agencyTariffService.refreshDataForAutoApproval(obj.getVoyage());
			List<DisbursementInvoiceBean> agencyCostBreakup = objDisbursementInvoiceDao.getDisAgencyCostSplit(obj).getlDisbursementInvoiceList();
			for(DisbursementInvoiceBean obj1 : agencyCostBreakup) {
				if(obj1.getStatus() == null || !obj1.getStatus().equalsIgnoreCase("APPROVED")) {
					correctedEstAmount += obj1.getBcAmountCorrected();
					estimateAmount += obj1.getBcAmount();
				}
			}
			
		} else if (accountHeadCode.equals("20050031")) {
			
			List<DisbursementInvoiceBean> agencyMonitoringBreakup = objDisbursementInvoiceDao.getAgencyMonFeeSplit(obj).getlDisbursementInvoiceList();
			for(DisbursementInvoiceBean obj1 : agencyMonitoringBreakup) {
				correctedEstAmount += obj1.getBcAmountCorrected();
			}
			
		} else if (accountHeadCode.equals("20050002")) {
			
			obj.setPort(portWithSeq);
			obj.setCheckBasedOnPortSeq(true);
			List<DisbursementInvoiceBean> otherCostBreakup = objDisbursementInvoiceDao.getDisOtherCostSplit(obj).getlDisbursementInvoiceList();
			for(DisbursementInvoiceBean obj1 : otherCostBreakup) {
				correctedEstAmount += obj1.getBcAmount();
			}
			
		} else if (accountHeadCode.equals("20050004")) {
			
			if(thcPortCodes.contains(port)) {
				
				List<DisbursementInvoiceBean> thcCostBreakup = objDisbursementInvoiceDao.getDisTHCCostSplit(obj).getlDisbursementInvoiceList();
				for(DisbursementInvoiceBean obj1 : thcCostBreakup) {
					correctedEstAmount += obj1.getBcAmountCorrected();
				}
				
			} else {
				
				correctedEstAmount = bean.getSysBcAmount();
				
			}
			
		} else if (accountHeadCode.equals("20050003")) {
			
			correctedEstAmount = bean.getSysBcAmount();
			
		} else if (accountHeadCode.equals("20050017")) {
			
			correctedEstAmount = bean.getSysBcAmount();
			
		} else {
			
			// TO CHANGE
			correctedEstAmount = bean.getSysBcAmount();
			
		}
		
		return new double[] {estimateAmount, correctedEstAmount};
	}
}
