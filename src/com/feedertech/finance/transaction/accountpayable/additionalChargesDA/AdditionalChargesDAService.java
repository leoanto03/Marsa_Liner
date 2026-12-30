package com.feedertech.finance.transaction.accountpayable.additionalChargesDA;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;

public interface AdditionalChargesDAService {
	List<AdditionalChargesDABean> getDisbursementAccList(int limit, int offset);

	List<AdditionalChargesDABean> getSupplierList(UserDetail userDetails);

	List<AdditionalChargesDABean> getCurrencyList();

	AdditionalChargesDABean getExchangeRate(String currencyCode);

	List<AdditionalChargesDABean> getPortList(String voyage, String supplierCode, UserDetail userDetails);

	AdditionalChargesDAResultBean getExpensesList(String expenseCode);

	List<AdditionalChargesDADetailBean> getSubGroupAcctHeadList();

	List<AdditionalChargesDADetailBean> getAcctHeadList(String acctType);

	List<AdditionalChargesDABean> getVesselList();

	List<AdditionalChargesDABean> getVoyageList(String vesselCode);

	List<AdditionalChargesDABean> getSlotAcc();

	List<AdditionalChargesDABean> saveDisbursementAccting(AdditionalChargesDABean disbursementAccountingBean, String userId);
	
	List<AdditionalChargesDABean> finalSave(AdditionalChargesDABean disbursementAccountingBean, String userId);

	AdditionalChargesDABean editDisbursementAccting(String disbursementAcctCode);

	AdditionalChargesDABean getDisbursementLoadingList(String voyageNo, String portCode, String slotCode, int portSeq);


	boolean deleteExpences(int exDescCode);

	List<SelectivityBean> getDisbursementExpense();

	List<AdditionalChargesDABean> updateDisbursementAccting(AdditionalChargesDABean disbursementAccountingBean, String userId);
	
	List<AdditionalChargesDABean> finalUpdate(AdditionalChargesDABean disbursementAccountingBean, String userId);

	String approveDisbursementAccting(String userId, String disbursementAcctCode);

	
	Map<String, Double> getAgencyTariffAmount(AdditionalChargesDABean disbAcctBean);

	AdditionalChargesDAResultBean excelExport(AdditionalChargesDABean disbursementAccountingBean,String imgPath, String exportFilesPath);
    void insertFiles(String disbursementId, String originalFilename, String filepath);

	List<SelectivityBean> getOperationExpense();



	AdditionalChargesDAResultBean getOprExpenses(String expenseTypeOpr, String voyageNo, String portCode, String supplierCode);

	boolean deleteDisbursementAccting(String disbursementAcctCode);

	AdditionalChargesDAResultBean getExpCode(String expName);

	AdditionalChargesDABean getVesselOperator(String voyageNo);

	AdditionalChargesDABean DisbursementAcctingList(AdditionalChargesDABean disbursementAccountingBean);

	AdditionalChargesDABean getvoyagecount(String voyageNo, String portCode);

	AdditionalChargesDABean DisbursementAcctingListForCheck(AdditionalChargesDABean disbursementAccountingBean);

	List<AdditionalChargesDADetailBean> agencytariffList(AdditionalChargesDABean disbursementAccountingBean);

	public AdditionalChargesDABean  checkMsaForDisDate(String agent,int month,int year);
	
	public AdditionalChargesDABean  checkagentinMSA(String agent);
	
	public boolean deleteJournalVoucherfile(String objJournalVoucherId) throws Exception;
	
	public AdditionalChargesDABean getmda(String supplierCode);

	AdditionalChargesDAResultBean getOptExpenses();

	List<AdditionalChargesDABean> getSectorList(String voyageNo);

	AdditionalChargesDABean getExchangeRateWithSailed(String currencyCode, String sailedDate);
	
	public List<AdditionalChargesDADetailBean> getCharges(AdditionalChargesDADetailBean disbursementAccountingBean);
	
	public List<AdditionalChargesDADetailBean> additionalCharge(AdditionalChargesDADetailBean disbursementAccountingBean);

	public List<AdditionalChargesDADetailBean> loadList(AdditionalChargesDADetailBean disbursementAccountingBean);
	
	public List<AdditionalChargesDADetailBean> dischargeList(AdditionalChargesDADetailBean disbursementAccountingBean);

}
