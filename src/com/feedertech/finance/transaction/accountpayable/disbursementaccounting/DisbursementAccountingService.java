package com.feedertech.finance.transaction.accountpayable.disbursementaccounting;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;

public interface DisbursementAccountingService {
	List<DisbursementAccountingBean> getDisbursementAccList(int limit, int offset);

	List<DisbursementAccountingBean> getSupplierList(UserDetail userDetails);

	List<DisbursementAccountingBean> getCurrencyList();

	DisbursementAccountingBean getExchangeRate(String currencyCode);

	List<DisbursementAccountingBean> getPortList(String voyage, String supplierCode, UserDetail userDetails);

	DisbursementAccountingResultBean getExpensesList(String expenseCode);

	List<DisbursementAccountingDetailBean> getSubGroupAcctHeadList();

	List<DisbursementAccountingDetailBean> getAcctHeadList(String acctType);

	List<DisbursementAccountingBean> getVesselList();

	List<DisbursementAccountingBean> getVoyageList(String vesselCode, String company);
	
	List<DisbursementAccountingBean> getVoyageCmpy(String company);
	
	List<DisbursementAccountingBean> getVesselDa(String port,String month,String year,String agent,String companyCode);

	List<DisbursementAccountingBean> getSlotAcc();

	List<DisbursementAccountingBean> saveDisbursementAccting(DisbursementAccountingBean disbursementAccountingBean, String userId);
	
	List<DisbursementAccountingBean> finalSave(DisbursementAccountingBean disbursementAccountingBean, String userId);

	DisbursementAccountingBean editDisbursementAccting(String disbursementAcctCode);

	ExpensesResultBean getExpensesType();

	boolean addExpences(ExpensesBean objExpensesBean);
	
	//boolean getAgent();

	List<ExpensesBean> getExpensesTypeList();

	DisbursementAccountingBean getDisbursementLoadingList(String voyageNo, String portCode, String slotCode, int portSeq);
	
	DisbursementAccountingBean getArrivalSailingDate(String voyageNo, String portCode, int portSeq);

	boolean editExpences(ExpensesBean objExpensesBean);

	boolean deleteExpences(int exDescCode);

	List<SelectivityBean> getDisbursementExpense();

	List<DisbursementAccountingBean> updateDisbursementAccting(DisbursementAccountingBean disbursementAccountingBean, String userId);
	
	List<DisbursementAccountingBean> finalUpdate(DisbursementAccountingBean disbursementAccountingBean, String userId);

	String approveDisbursementAccting(String userId, String disbursementAcctCode);

	
	Map<String, Double> getAgencyTariffAmount(DisbursementAccountingBean disbAcctBean);

	DisbursementAccountingResultBean excelExport(DisbursementAccountingBean disbursementAccountingBean,String imgPath, String exportFilesPath);
    void insertFiles(String disbursementId, String originalFilename, String filepath);

	List<SelectivityBean> getOperationExpense();



	DisbursementAccountingResultBean getOprExpenses(String expenseTypeOpr, String voyageNo, String portCode, String supplierCode,String companyCode,String slotAccCode) throws Exception;

	boolean deleteDisbursementAccting(String disbursementAcctCode);

	DisbursementAccountingResultBean getExpCode(String expName);

	DisbursementAccountingBean getVesselOperator(String voyageNo);

	DisbursementAccountingBean DisbursementAcctingList(DisbursementAccountingBean disbursementAccountingBean);

	DisbursementAccountingBean getvoyagecount(String voyageNo, String portCode);

	DisbursementAccountingBean DisbursementAcctingListForCheck(DisbursementAccountingBean disbursementAccountingBean);

	List<DisbursementAccountingDetailBean> agencytariffList(DisbursementAccountingBean disbursementAccountingBean);

	public DisbursementAccountingBean  checkMsaForDisDate(String agent,int month,int year,String companyCode);
	
	public DisbursementAccountingBean  checkagentinMSA(String agent,String companyCode);
	
	public boolean deleteJournalVoucherfile(String objJournalVoucherId) throws Exception;
	
	public DisbursementAccountingBean getmda(String supplierCode,String companyCode);

	DisbursementAccountingResultBean getOptExpenses();

	List<DisbursementAccountingBean> getSectorList(String voyageNo);

	DisbursementAccountingBean getExchangeRateWithSailed(String currencyCode, String sailedDate);
	
	public List<DisbursementAccountingDetailBean> getCharges(DisbursementAccountingDetailBean disbursementAccountingBean);
	
	DisbursementAccountingBean additionalCharge(DisbursementAccountingDetailBean disbursementAccountingBean);


//	DisbursementAccountingResultBean getDisbursementExportLoadingList(String voyageNo, String portCode, String slotAccCode, int portSequence,String exportFilesPath);

	DisbursementAccountingResultBean getDisbursementExportLoadingList(DisbursementAccountingBean disbursementAccountingBean,String imgPath, String exportFilesPath);

	DisbursementAccountingBean getDisbursementExportLoadingList(String voyageNo, String portCode, String slotCode, int portSeq,String status);
	
	DisbursementAccountingBean getDebitNoteNo(String voyage, String vessel, String port, String expense,String da);

	List<DisbursementAccountingDetailBean>checkCredittable(DisbursementAccountingBean disbursementAccountingBean);
	List<DisbursementAccountingDetailBean>checkOprtable(DisbursementAccountingBean disbursementAccountingBean);
	
	public DisbursementAccountingBean  checkFileUpload(String daCode);



//	boolean refreshdata(List<DisbursementAccountingDetailBean> objlist);

	

	DisbursementAccountingResultBean refresh();

	public String getAgencyTariffCurrency(DisbursementAccountingBean disbursementAccountingBean);

	
	DisbursementAccountingResultBean getdaRestriction(String supplierCode);
	

}
