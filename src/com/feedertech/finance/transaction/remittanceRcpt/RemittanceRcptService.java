package com.feedertech.finance.transaction.remittanceRcpt;

import java.text.ParseException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.controlscreen.payersuppliermapping.PayerSupplierMappingBean;

public interface RemittanceRcptService {

	public RemittanceRcptResultBean getBankDrpDwn() throws CustomException;

	public List<SelectivityBean> getBankDrpDwnwithcomp(String scompanyCode);

	public RemittanceRcptResultBean getCashDrpDwn() throws CustomException;
	public List<SelectivityBean> getCashDrpDwnwithcomp(String scompanyCode);

	


	public RemittanceRcptResultBean getCurrencyAndExchangeRate(String accountNo) throws CustomException;

	public RemittanceRcptResultBean addCashBankReceiptHdr(RemittanceRcptListBean objCashBankReceiptListBean, String userId, String companyCode)
			throws CustomException;
	public RemittanceRcptResultBean addCashBankReceiptHdrDraft(RemittanceRcptListBean objCashBankReceiptListBean, String userId, String companyCode)
			throws CustomException;

	public List<RemittanceRcptListBean> getCashBankReceiptHdrList(int limit, int offset, String formCode, String userId);
	
	public List<RemittanceRcptListBean> getCashBankReceiptAllList(int limit, int offset, String formCode, String userId);

	public List<RemittanceRcptListBean> getCashBankReceiptSerachList(int limit, int offset, String formCode, String userId,String voucherNo);
	public List<RemittanceRcptListBean> getCashBankReceiptHdrListdraft(int limit, int offset, String formCode, String userId);

	public boolean deleteCBReceiptData(String voucherNo);

	public RemittanceRcptListBean getReceiptVoucherDetailforEdit(String voucherNo);
	
	public RemittanceRcptListBean getReceiptHdrforEdit(String voucherNo);

	public boolean updateCashBankReceiptData(RemittanceRcptListBean objCashBankReceiptListBean);

	public RemittanceRcptResultBean getCompanyListWithUser(String userId, String companyCode);
	List<RemittanceRcptListBean> getVoucherno(String vouchercode);

	List<RemittanceRcptListBean> getVoucno(String vouchercode);

	public List<SelectivityBean> getIACustomerList();

	public List<SelectivityBean> getIAReceiptList(String sCustomerCode);

	public RRInvoiceAllocationBean getAdvanceAmount(String sReceiptCode,String scustomerCode, String sCompanyCode);

	public RRInvoiceAllocationBean getAdvanceAmountProforma(String sReceiptCode,String scustomerCode, String sCompanyCode);

	public List<RRInvoiceAllocationBean> getPendingInvoices(String sCustomerCode);

	public boolean allocateInvoice(RemittanceRcptResultBean objCashBankReceiptResultBean);
	
	public boolean allocateProformaInvoice(RemittanceRcptResultBean objCashBankReceiptResultBean);

	public String reverseReceipt(RemittanceRcptListBean voucherBean);

	public RemittanceRcptListBean getReceiptVoucherforView(String voucherNo);

	public RemittanceRcptListBean getAgencyReceiptVoucherDetailforView(String voucherNo);

	public RemittanceRcptListBean getReceiptVoucherforPrint(String voucherNo,String voucherNo1,String voucherNo2,String voucherNo3);

	public List<RemittanceRcptListBean> getCashBankReceiptAgencyList(int limit, int offset, String formCode, String userId);

	public RemittanceRcptResultBean addAgencyReceiptHdr(RemittanceRcptListBean objCashBankReceiptListBean, String userId, String companyCode) throws ParseException;

	public RemittanceRcptListBean getAgencyReceiptVoucherforPrint(String voucherNo,String voucherNo1,String voucherNo2,String voucherNo3);

	public List<ContraEntryBean> getContraEntryList();

	public boolean setOff(RemittanceRcptResultBean objCashBankReceiptResultBean);

	public RemittanceRcptResultBean pendingInvoiceUpload(MultipartFile file, String customerCode);

	public List<SetOffBean> getsetOffList();

	public List<PayerSupplierMappingBean> getMappedPayerList();

	public List<PayerSupplierMappingBean> getMappedSupplierList(String sPayerCode);

	public boolean setOffSupplierPayerInvoices(SetOffBean objSetOffBean);

	public List<ContraEntryBean> getContraView(String contraNo);

	public RemittanceRcptResultBean getSetOffView(String setOff);

	public List<RRInvoiceAllocationBean> getPendingInvoicesWithCompany(String sCustomerCode, String scompanyCode);
	
	public List<RRInvoiceAllocationBean> getPendingProformaInvoicesWithCompany(String sCustomerCode, String scompanyCode);


	public List<SelectivityBean> getAgentHdrList();

	public List<SelectivityBean> getIAReceiptListWithCompany(String sCustomerCode, String scompanyCode);
	
	public List<SelectivityBean> getPIAReceiptListWithCompany(String sCustomerCode, String scompanyCode);

	public boolean getloggedcompany(String closingDate);
	
	public boolean checkOwnerUser();
	
	public List<RemittanceRcptListBean> getVoucherCode(String quotation);
	
	public void excellexport(RemittanceRcptResultBean objWholeData, String filepath, String fileNme);
	public void generateExcelContra(RemittanceRcptResultBean objWholeData, String filepath, String fileNme);


	public String exportToExcel(String sFilePath, String voucherNo);
	
	public RemittanceRcptResultBean setOffSupplierPayerInvoicesNew(SetOffBean objSetOffBean);

	public List<SelectivityBean> getonlySupplier();


}