package com.feedertech.finance.controlscreen.mda;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingBean;

public interface MDAAccountingService {

	List<MDAAccountingBean> getMDAList(MDAAccountingBean objMDAAccountingBean);

	List<MDAAccountingBean> getMDAMonthlyList(String agentCode, int month, int year, String companyCode);
	
	List<MDAAccountingDtlBean> getUnbudgetCostForAgent(String agentCode,int month,int year,String companyCode);

	boolean saveMda(MDAAccountingBean objMDAAccountingBean);
	
	boolean saveSubmitMda(MDAAccountingBean objMDAAccountingBean);

	List<MDAAccountingDtlBean> getAgentCollectionList(String agentCode, int month, int year, String companyCode);
	
	List<MDAAccountingDtlBean> getOtherCreditlist(String agentCode, int month, int year, String companyCode);

	MDAAccountingBean getMDADetails(String agentCode, int month, int year, String companyCode);

	boolean exportExcel(String agentCode, int month, int year, String exportFilesPath,String companyCode);
	boolean exportExcelnew(String agentCode, int month, int year, String exportFilesPath,String companyCode);

	boolean approve(MDAAccountingBean objMDAAccountingBean);

	List<MDAAccountingBean> getMdaAgentList();

	boolean updateMda(MDAAccountingBean objMDAAccountingBean);
	
	boolean updateSubmitMda(MDAAccountingBean objMDAAccountingBean);

	MDAAccountingResultBean getDropDown();

	List<MDAAccountingBean> getMDAListAgent(MDAAccountingBean objMDAAccountingBean);

	List<MDAAccountingBean> getSupplierYear(String agentCode,String companyCode);

	List<MDAAccountingBean> getSupplierMonth(String agentCode, String companyCode,String year);
	
	boolean updateClosingBalance(MDAAccountingBean objMDAAccountingBean);

	MDAAccountingResultBean approveClaim(MDAAccountingBean objMDAAccountingBean);

	List<MDAAccountingDtlBean> getRemittancePaidList(String agentCode, int month, int year, String companyCode);
	
	List<MDAAccountingDtlBean> getlOtherdebitslist(String agentCode, int month, int year, String companyCode);

	List<MDAAccountingDtlBean> getRemittanceReceivedList(String agentCode, int month, int year, String companyCode);

	MDAAccountingResultBean approveAC(MDAAccountingBean objMDAAccountingBean);

	MDAAccountingResultBean approveOCR(MDAAccountingBean objMDAAccountingBean);
	
	boolean voyageOPR(MDAAccountingBean objMDAAccountingBean);
	
	List<MDAAccountingBean> getMatchTcBc(String agentCode,int month,int year,String companyCode);
	
	boolean getApproveMda(MDAAccountingBean objMDAAccountingBean);
	
	List<MDAAccountingBean>getSubmitNilMsa(String agentCode, String companyCode);
	
	public void excellexport(List<MDAAccountingDtlBean> rowCollectionsplit, String filepath);

	boolean uploadOtherCreditsFiles(MultipartFile[] multiFile);

	boolean approveOD(MDAAccountingBean objMDAAccountingBean);

	boolean rejectOD(String agentCode, int month, int year, String companyCode, String invoiceNo);

	List<MDAAccountingBean> getPostPonedList(String agentCode, int mon, int lastyear, String companyCode, int originalmonth, int originalyear);

	List<MDAAccountingDtlBean> getOverDueFreightCollectionList(String agentCode, int month, int year, String companyCode);

	MDAAccountingResultBean approveOCRNew(MDAAccountingBean objMDAAccountingBean);
	
	public MDAAccountingBean getvoyageUnallocatedList1(MDAAccountingBean invoiceBean);
	
	boolean uploadOtherDebitsFiles(MultipartFile[] multiFile);

	public List<MDAAccountingBean> getRejectedDAList(String agentCode, int mon, int lastyear, String companyCode);

	List<MDAAccountingDtlBean> getSetOffList(String agentCode, int month, int year, String companyCode);
	
	List<MDAAccountingDtlBean> getAgencyMonitoringList(String agentCode, int month, int year);

	boolean entirePostpone(DisbursementAccountingBean objDAAccountingBean, String userId);

	MDAAccountingResultBean approveOtherCredit(MDAAccountingBean objMDAAccountingBean);

	//List<MDAAccountingBean> getMsaList() throws Exception;
	
	public MDAAccountingResultBean getMsaList() throws CustomException;
	
	public String exportMSAExcel(List<MDAAccountingBean> ob, String path) throws IOException;

	CommonUtilityBean approveAMF(MDAAccountingBean objMDAAccountingBean);
 
}