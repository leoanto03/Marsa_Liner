package com.feedertech.finance.transaction.cashbankreceipt;

import java.text.ParseException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.controlscreen.payersuppliermapping.PayerSupplierMappingBean;
import com.feedertech.reports.finance.generalLedger.GeneralLedgerBean;

public interface CashBankReceiptService {

	public CashBankReceiptResultBean getBankDrpDwn() throws CustomException;

	public List<SelectivityBean> getBankDrpDwnwithcomp(String scompanyCode);

	public CashBankReceiptResultBean getCashDrpDwn() throws CustomException;
	public List<SelectivityBean> getCashDrpDwnwithcomp(String scompanyCode);
	
	List<ContraEntryBean> getCnCode(String cncode);

	List<ContraEntryBean> getSetCode(String cncode);

	


	public CashBankReceiptResultBean getCurrencyAndExchangeRate(String accountNo) throws CustomException;

	public CashBankReceiptResultBean addCashBankReceiptHdr(CashBankReceiptListBean objCashBankReceiptListBean, String userId, String companyCode)
			throws CustomException;
	public CashBankReceiptResultBean addCashBankReceiptHdrDraft(CashBankReceiptListBean objCashBankReceiptListBean, String userId, String companyCode)
			throws CustomException;

	public List<CashBankReceiptListBean> getCashBankReceiptHdrList(int limit, int offset, String formCode, String userId, String paymentType);

	public List<CashBankReceiptListBean> getCashBankReceiptAllList(int limit, int offset, String formCode, String userId, String paymentType);

	public List<CashBankReceiptListBean> getCashBankReceiptSearchList(int limit, int offset, String formCode, String userId,String receiptCode, String paymentType);



	public List<CashBankReceiptListBean> getCashBankReceiptHdrListdraft(int limit, int offset, String formCode, String userId, String paymentType);

	public boolean deleteCBReceiptData(String voucherNo);

	public CashBankReceiptListBean getReceiptVoucherDetailforEdit(String voucherNo);
	
	public CashBankReceiptListBean getODFDetailforEdit(String voucherNo);

	
	public CashBankReceiptListBean getReceiptHdrforEdit(String voucherNo);

	public boolean updateCashBankReceiptData(CashBankReceiptListBean objCashBankReceiptListBean);

	public CashBankReceiptResultBean getCompanyListWithUser(String userId, String companyCode);

	public List<SelectivityBean> getIACustomerList();

	public List<SelectivityBean> getIAReceiptList(String sCustomerCode,String sCompanyCode);

	public CBInvoiceAllocationBean getAdvanceAmount(String sReceiptCode,String scustomerCode, String sCompanyCode);

	public CBInvoiceAllocationBean getAdvanceAmountProforma(String sReceiptCode,String scustomerCode, String sCompanyCode);

	public List<CBInvoiceAllocationBean> getPendingInvoices(String sCustomerCode,String sCompanyCode);

	public CashBankReceiptResultBean allocateInvoice(CashBankReceiptResultBean objCashBankReceiptResultBean);
	
	public boolean allocateProformaInvoice(CashBankReceiptResultBean objCashBankReceiptResultBean);

	public boolean checkPriorLoadSailingDate(CashBankReceiptResultBean objCashBankReceiptResultBean);
	
	public String reverseReceipt(CashBankReceiptListBean voucherBean);
	public String reversevoucher(CashBankReceiptListBean voucherBean);

	
	public String reverseODF(CashBankReceiptListBean voucherBean);


	public CashBankReceiptListBean getReceiptVoucherforView(String voucherNo);

	public CashBankReceiptListBean getAgencyReceiptVoucherDetailforView(String voucherNo);
	
	
	public CashBankReceiptListBean getOverdueDetailforView(String voucherNo);

	
	

	public CashBankReceiptListBean getReceiptVoucherforPrint(String voucherNo,String voucherNo1,String voucherNo2,String voucherNo3);

	public List<CashBankReceiptListBean> getCashBankReceiptAgencyList(int limit, int offset, String formCode, String userId);
	
	public List<CashBankReceiptListBean> getoverdueListList(int limit, int offset, String formCode, String userId);

	
	public List<CashBankReceiptListBean> getCashBankReceiptSearchAgencyList(int limit, int offset, String formCode, String userId,String invoiceNo);
	
	
	public List<CashBankReceiptListBean> getSearchODFList(int limit, int offset, String formCode, String userId,String invoiceNo);

	List<CashBankReceiptListBean> getAgencyno(String pocode);
	
	List<CashBankReceiptListBean> getODFNo(String pocode);

	List<CashBankReceiptListBean> getAgency(String pocode);


	List<CashBankReceiptListBean> getODF(String pocode);

	public List<CashBankReceiptListBean> getCashBankReceiptViewallAgencyList(int limit, int offset, String formCode, String userId);


	public CashBankReceiptResultBean addAgencyReceiptHdr(CashBankReceiptListBean objCashBankReceiptListBean, String userId, String companyCode) throws ParseException;

	
	
	public CashBankReceiptResultBean addoverdueHdr(CashBankReceiptListBean objCashBankReceiptListBean, String userId, String companyCode) throws ParseException;
	public CashBankReceiptListBean getAgencyReceiptVoucherforPrint(String voucherNo,String voucherNo1,String voucherNo2,String voucherNo3);
	
	public CashBankReceiptListBean getOverdueforPrint(String voucherNo,String voucherNo1,String voucherNo2,String voucherNo3);


	public List<ContraEntryBean> getContraEntryList();
	
	public List<ContraEntryBean> getContraEntrySearchList(String contraNo);
	
	public List<ContraEntryBean> getContraEntryViewList();



	public boolean setOff(CashBankReceiptResultBean objCashBankReceiptResultBean);

	public CashBankReceiptResultBean pendingInvoiceUpload(MultipartFile file, String customerCode);

	public List<SetOffBean> getsetOffList();
	
	public List<SetOffBean> getsetOffAllList();
	
	


	public List<SetOffBean> getsetOffSearchList(String setcode);


	public List<PayerSupplierMappingBean> getMappedPayerList();
	
	public List<PayerSupplierMappingBean> getMappedPayerListFilter(String payerCode);


	public List<PayerSupplierMappingBean> getMappedSupplierList(String sPayerCode);

	public boolean setOffSupplierPayerInvoices(SetOffBean objSetOffBean);

	public List<ContraEntryBean> getContraView(String contraNo);

	public CashBankReceiptResultBean getSetOffView(String setOff);

	public List<CBInvoiceAllocationBean> getPendingInvoicesWithCompany(String sCustomerCode, String scompanyCode,String voucherdt);
	
	public List<CBInvoiceAllocationBean> getPendingInvoicesWithCompany_Setoff(String sCustomerCode, String scompanyCode,String voucherdt);
	
	public List<CBInvoiceAllocationBean> getPendingInvoicesWithCompanyDis(String sCustomerCode, String scompanyCode,String voucherdt);
	
	public List<CBInvoiceAllocationBean> getPendingInvoicesWithCompanyFre(String sCustomerCode, String scompanyCode,String voucherdt);

	
	public List<CBInvoiceAllocationBean> getPendingProformaInvoicesWithCompany(String sCustomerCode, String scompanyCode);


	public List<SelectivityBean> getAgentHdrList();

	public List<SelectivityBean> getIAReceiptListWithCompany(String sCustomerCode, String scompanyCode);
	
	public List<SelectivityBean> getPIAReceiptListWithCompany(String sCustomerCode, String scompanyCode);

	public boolean getloggedcompany(String closingDate);
	
	public boolean getloggedcompany2(String closingDate,String voyage);
	
	public boolean getloggedcompany1(String closingDate,String company);
	
	public boolean checkOwnerUser();
	
	public List<CashBankReceiptListBean> getVoucherCode(String quotation, String paymentType);

	public List<CashBankReceiptListBean> getVoucherCodeno(String quotation, String paymentType);

	
	public void excellexport(CashBankReceiptResultBean objWholeData, String filepath, String fileNme);
	public void generateExcelContra(CashBankReceiptResultBean objWholeData, String filepath, String fileNme);


	public String exportToExcel(String sFilePath, String voucherNo);
	
	public CashBankReceiptResultBean setOffSupplierPayerInvoicesNew(SetOffBean objSetOffBean);

	public CBInvoiceAllocationBean getVoucherDate(String sReceiptCode);

//	public boolean sendMail(String getsReceiptCode);
	
	public String exportExcelForClaim(String sFilePath, String agentCorrectionId);
	
	public CashBankReceiptListBean getSetOffforPrint(String setOffNo);

	public CashBankReceiptResultBean insertFiles(String quotation, String originalFilename, String filepath);

	public CashBankReceiptListBean getVatReceipt(String voucherNo);

	boolean generateCBRExcelReportAgeWise(String sFilePath,CashBankReceiptListBean objCashBankReceiptListBean);
}