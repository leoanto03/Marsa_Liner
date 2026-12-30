package com.feedertech.operation.agency.agencyJob;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingBean;
import com.feedertech.master.user.UserDetail;

public interface AgencyJobService {
	List<AgencyJobBean> getDisbursementAccList(int limit, int offset);

	List<AgencyJobBean> getSupplierList(UserDetail userDetails);

	List<AgencyJobBean> getCurrencyList();

	AgencyJobBean getExchangeRate(String currencyCode);

	List<AgencyJobBean> getPortList(String voyage, String supplierCode, UserDetail userDetails);

	AgencyJobResultBean getExpensesList(String expenseCode);

	List<AgencyJobDetailBean> getSubGroupAcctHeadList();

	List<AgencyJobDetailBean> getAcctHeadList(String acctType);

	List<AgencyJobBean> getVesselList();

	List<AgencyJobBean> getVoyageList(String vesselCode, String company);
	
	List<AgencyJobBean> getVoyageCmpy(String company);

	List<AgencyJobBean> getSlotAcc();

	List<AgencyJobBean> saveDisbursementAccting(AgencyJobBean disbursementAccountingBean, String userId);
	
	List<AgencyJobBean> finalSave(AgencyJobBean disbursementAccountingBean, String userId);

	AgencyJobBean editDisbursementAccting(String disbursementAcctCode);

	ExpensesResultBean getExpensesType();

	boolean addExpences(ExpensesBean objExpensesBean);

	List<ExpensesBean> getExpensesTypeList();

	AgencyJobBean getDisbursementLoadingList(String voyageNo, String portCode, String slotCode, int portSeq);
	
	AgencyJobBean getArrivalSailingDate(String voyageNo, String portCode, int portSeq);

	boolean editExpences(ExpensesBean objExpensesBean);

	boolean deleteExpences(int exDescCode);

	List<SelectivityBean> getDisbursementExpense();

	List<AgencyJobBean> updateDisbursementAccting(AgencyJobBean disbursementAccountingBean, String userId);
	
	List<AgencyJobBean> finalUpdate(AgencyJobBean disbursementAccountingBean, String userId);

	String approveDisbursementAccting(String userId, String disbursementAcctCode);

	
	Map<String, Double> getAgencyTariffAmount(AgencyJobBean disbAcctBean);

	AgencyJobResultBean excelExport(AgencyJobBean disbursementAccountingBean,String imgPath, String exportFilesPath);
    void insertFiles(String disbursementId, String originalFilename, String filepath);

	List<SelectivityBean> getOperationExpense();



	AgencyJobResultBean getOprExpenses(String expenseTypeOpr, String voyageNo, String portCode, String supplierCode,String companyCode,String slotAccCode);

	boolean deleteDisbursementAccting(String disbursementAcctCode);

	AgencyJobResultBean getExpCode(String expName);

	AgencyJobBean getVesselOperator(String voyageNo);

	AgencyJobBean DisbursementAcctingList(AgencyJobBean disbursementAccountingBean);

	AgencyJobBean getvoyagecount(String voyageNo, String portCode);

	AgencyJobBean DisbursementAcctingListForCheck(AgencyJobBean disbursementAccountingBean);

	List<AgencyJobDetailBean> agencytariffList(AgencyJobBean disbursementAccountingBean);

	public AgencyJobBean  checkMsaForDisDate(String agent,int month,int year,String companyCode);
	
	public AgencyJobBean  checkagentinMSA(String agent,String companyCode);
	
	public boolean deleteJournalVoucherfile(String objJournalVoucherId) throws Exception;
	
	public AgencyJobBean getmda(String supplierCode,String companyCode);

	AgencyJobResultBean getOptExpenses();

	List<AgencyJobBean> getSectorList(String voyageNo);

	AgencyJobBean getExchangeRateWithSailed(String currencyCode, String sailedDate);
	
	public List<AgencyJobDetailBean> getCharges(AgencyJobDetailBean disbursementAccountingBean);
	
	AgencyJobBean additionalCharge(AgencyJobDetailBean disbursementAccountingBean);


//	DisbursementAccountingResultBean getDisbursementExportLoadingList(String voyageNo, String portCode, String slotAccCode, int portSequence,String exportFilesPath);

	AgencyJobResultBean getDisbursementExportLoadingList(AgencyJobBean disbursementAccountingBean,String imgPath, String exportFilesPath);

	AgencyJobBean getDisbursementExportLoadingList(String voyageNo, String portCode, String slotCode, int portSeq,String status);
	
	AgencyJobBean getDebitNoteNo(String voyage, String vessel, String port, String expense,String da);

	List<AgencyJobDetailBean>checkCredittable(AgencyJobBean disbursementAccountingBean);
	List<AgencyJobDetailBean>checkOprtable(AgencyJobBean disbursementAccountingBean);
	
	public AgencyJobBean  checkFileUpload(String daCode);



//	boolean refreshdata(List<DisbursementAccountingDetailBean> objlist);

	

	AgencyJobResultBean refresh();

	
	List<DisbursementAccountingBean> getVesselDa(String voyage, String jobType, String status);
	
	List<AgencyJobBean> getSearchList(String voyage, String jobType, String status);

	List<AgencyJobBean> saveVoyageWise(AgencyJobBean disbursementAccountingBean, String userId);

	AgencyJobBean getEtaAndEtd(String voyageCode, String seqId, String portId) throws Exception;
	

}
