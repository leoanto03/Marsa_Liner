package com.feedertech.finance.transaction.accountpayable.chinaadditionalCharges;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;

public interface ChinaAdditionalChargesDAService {
	List<ChinaAdditionalChargesDABean> getDisbursementAccList(int limit, int offset);

	List<ChinaAdditionalChargesDABean> getSupplierList(UserDetail userDetails);

	List<ChinaAdditionalChargesDABean> getCurrencyList();

	ChinaAdditionalChargesDABean getExchangeRate(String currencyCode);

	List<ChinaAdditionalChargesDABean> getPortList(String voyage, String supplierCode, UserDetail userDetails);

	ChinaAdditionalChargesDAResultBean getExpensesList(String expenseCode);

	List<ChinaAdditionalChargesDADetailBean> getSubGroupAcctHeadList();

	List<ChinaAdditionalChargesDADetailBean> getAcctHeadList(String acctType);

	List<ChinaAdditionalChargesDABean> getVesselList();

	List<ChinaAdditionalChargesDABean> getVoyageList(String vesselCode);

	List<ChinaAdditionalChargesDABean> getSlotAcc();

	List<ChinaAdditionalChargesDABean> saveDisbursementAccting(ChinaAdditionalChargesDABean disbursementAccountingBean, String userId);
	
	List<ChinaAdditionalChargesDABean> finalSave(ChinaAdditionalChargesDABean disbursementAccountingBean, String userId);

	ChinaAdditionalChargesDABean editDisbursementAccting(String disbursementAcctCode);

	ChinaAdditionalChargesDABean getDisbursementLoadingList(String voyageNo, String portCode, String slotCode, int portSeq);


	boolean deleteExpences(int exDescCode);

	List<SelectivityBean> getDisbursementExpense();

	List<ChinaAdditionalChargesDABean> updateDisbursementAccting(ChinaAdditionalChargesDABean disbursementAccountingBean, String userId);
	
	List<ChinaAdditionalChargesDABean> finalUpdate(ChinaAdditionalChargesDABean disbursementAccountingBean, String userId);

	String approveDisbursementAccting(String userId, String disbursementAcctCode);

	
	Map<String, Double> getAgencyTariffAmount(ChinaAdditionalChargesDABean disbAcctBean);

	ChinaAdditionalChargesDAResultBean excelExport(ChinaAdditionalChargesDABean disbursementAccountingBean,String imgPath, String exportFilesPath);
    void insertFiles(String disbursementId, String originalFilename, String filepath);

	List<SelectivityBean> getOperationExpense();



	ChinaAdditionalChargesDAResultBean getOprExpenses(String expenseTypeOpr, String voyageNo, String portCode, String supplierCode);

	boolean deleteDisbursementAccting(String disbursementAcctCode);

	ChinaAdditionalChargesDAResultBean getExpCode(String expName);

	ChinaAdditionalChargesDABean getVesselOperator(String voyageNo);

	ChinaAdditionalChargesDABean DisbursementAcctingList(ChinaAdditionalChargesDABean disbursementAccountingBean);

	ChinaAdditionalChargesDABean getvoyagecount(String voyageNo, String portCode);

	ChinaAdditionalChargesDABean DisbursementAcctingListForCheck(ChinaAdditionalChargesDABean disbursementAccountingBean);

	List<ChinaAdditionalChargesDADetailBean> agencytariffList(ChinaAdditionalChargesDABean disbursementAccountingBean);

	public ChinaAdditionalChargesDABean  checkMsaForDisDate(String agent,int month,int year);
	
	public ChinaAdditionalChargesDABean  checkagentinMSA(String agent);
	
	public boolean deleteJournalVoucherfile(String objJournalVoucherId) throws Exception;
	
	public ChinaAdditionalChargesDABean getmda(String supplierCode);

	ChinaAdditionalChargesDAResultBean getOptExpenses();

	List<ChinaAdditionalChargesDABean> getSectorList(String voyageNo);

	ChinaAdditionalChargesDABean getExchangeRateWithSailed(String currencyCode, String sailedDate);
	
	public List<ChinaAdditionalChargesDADetailBean> getCharges(ChinaAdditionalChargesDADetailBean disbursementAccountingBean);
	
	public List<ChinaAdditionalChargesDADetailBean> additionalCharge(ChinaAdditionalChargesDADetailBean disbursementAccountingBean);

	public List<ChinaAdditionalChargesDADetailBean> loadList(ChinaAdditionalChargesDADetailBean disbursementAccountingBean);
	
	public List<ChinaAdditionalChargesDADetailBean> dischargeList(ChinaAdditionalChargesDADetailBean disbursementAccountingBean);
	
	List<ChinaAdditionalChargesDADetailBean> getPort(String voyage);

}
