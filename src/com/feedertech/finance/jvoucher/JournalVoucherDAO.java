package com.feedertech.finance.jvoucher;

import java.text.ParseException;
import java.util.HashMap;
import java.util.List;

import com.feedertech.common.util.CustomException;

public interface JournalVoucherDAO {

	public List<JournalVoucherDTO> getJournalVoucherListAll(String formCode, String userId) throws Exception;

	public List<JournalVoucherDTO> getJournalVoucherList(String formCode, String userId) throws Exception;
	
	public List<JournalVoucherDTO> getJournalVoucherList1(String formCode, String userId,String code) throws Exception;


	public List<JournalVoucherDTO> getJournalVoucherDraftList(String formCode, String userId) throws Exception;

	public JournalVoucherResultBean saveJournalVoucherData(JournalVoucherDTO objJournalVoucherData, String userId) throws CustomException, ParseException;

	public boolean updateJournalVoucherData(JournalVoucherDTO objJournalVoucherData, String userId, String companyCode) throws CustomException;

	public boolean deleteJournalVoucherInfo(String objJournalVoucherId) throws Exception;
	
	public boolean delete(String objJournalVoucherId) throws Exception;

	public JournalVoucherDTO getJournalVoucherInfoOnEdit(String objJournalVoucherId) throws Exception;
	
	public JournalVoucherDTO getJournalVoucherEditDataDraft(String objJournalVoucherId) throws Exception;

	public List<JournalVoucherDTO> getAccountHeadList();

	public List<JournalVoucherDTO> getCurrencyList();

	public List<JournalVoucherDTO> getCompanyList();

	public JournalVoucherDTO getJournalVoucherforPrint(String journalNo);

	public String reverseJV(JournalVoucherDTO journalBean);
	
	public String reverseJVDraft(JournalVoucherDTO journalBean);

	public String reversevoucher(JournalVoucherDTO journalBean);
	
	public JournalVoucherDTO revsersefiles(JournalVoucherDTO journalBean);

	
	JournalVoucherResultBean journalVoucherBulkPrint(String frmJournalNo, String toJournalNo);

	String checkVessel(String vessel) throws Exception;

	JournalVoucherBean checkVoyage(String voyageCode) throws Exception;

	String getAccountHeadCode(String accountName);

	String getCompanyCode(String companyShortName);

	int checkAttibuteMandatory(String acctHeadCode, String attrType) throws Exception;

	public JournalVoucherResultBean saveJournalVoucherDataDraft(JournalVoucherDTO objJournalVoucherData, String userId) throws CustomException;

	String getSectorCode(String serviceName);
	
	String getJvType(String jvType);

	String getPOL(String pol);

	public List<JournalVoucherBean> getjournalNo(String quotation);
	
	public List<JournalVoucherBean> getjournalNumber(String quotation);

	public HashMap<String,String> getMandatoryFields();

	Integer checkRightforSave(String userId);

	Integer checkRightforSaveDraft(String userId);

	public List<JournalVoucherDTO> getJournalVoucherDraftListNew(String formCode, String userId, String compCode) throws Exception;

	public JournalVoucherResultBean approveJV(String jvNumber, String userId, String approveDate);
	
	JournalVoucherResultBean fileUploadCheck(String jvNumber) throws Exception;
	
	public int getcurrency(String currency);

	public List<JournalVoucherDTO> getPendingClosureList(String formCode);

	public List<JournalVoucherDTO> getPendingClosureListwithCompany(String formCode, String company);

	public JournalVoucherDTO getClosureJVEditDataDraft(String objJournalVoucherId)  throws Exception;

	public JournalVoucherResultBean updateConsolidatedClosureDraft(String consolidatedDrafts, String draftJV);
	
	public boolean saveJournalVoucherDetailDraft(JournalVoucherDTO objJournalVoucherData, String userId);
	
	public JournalVoucherResultBean addRecurringJV(JournalVoucherDTO objJournalVoucherData, String userId);

}
