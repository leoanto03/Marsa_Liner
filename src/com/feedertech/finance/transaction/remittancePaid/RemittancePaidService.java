package com.feedertech.finance.transaction.remittancePaid;

import java.text.ParseException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.controlscreen.payersuppliermapping.PayerSupplierMappingBean;

public interface RemittancePaidService {

	public RemittancePaidResultBean getBankDrpDwn() throws CustomException;

	public List<SelectivityBean> getBankDrpDwnwithcomp(String scompanyCode);

	public RemittancePaidResultBean getCashDrpDwn() throws CustomException;
	public List<SelectivityBean> getCashDrpDwnwithcomp(String scompanyCode);

	


	public RemittancePaidResultBean getCurrencyAndExchangeRate(String accountNo) throws CustomException;

	public RemittancePaidResultBean addCashBankReceiptHdr(RemittancePaidListBean objCashBankReceiptListBean, String userId, String companyCode)
			throws CustomException;
	public RemittancePaidResultBean addCashBankReceiptHdrDraft(RemittancePaidListBean objCashBankReceiptListBean, String userId, String companyCode)
			throws CustomException;

	public List<RemittancePaidListBean> getCashBankReceiptHdrList(int limit, int offset, String formCode, String userId);
	
	public List<RemittancePaidListBean> getCashBankReceiptAllList(int limit, int offset, String formCode, String userId);
	public List<RemittancePaidListBean> getCashBankReceiptSearchList(int limit, int offset, String formCode, String userId,String voucherNo);
	
	public List<RemittancePaidListBean> getCashBankReceiptHdrListdraft(int limit, int offset, String formCode, String userId);

	public boolean deleteCBReceiptData(String voucherNo);

	public RemittancePaidListBean getReceiptVoucherDetailforEdit(String voucherNo);
	
	public RemittancePaidListBean getReceiptHdrforEdit(String voucherNo);

	public boolean updateCashBankReceiptData(RemittancePaidListBean objCashBankReceiptListBean);

	public RemittancePaidResultBean getCompanyListWithUser(String userId, String companyCode);

	List<RemittancePaidListBean> getVoucherno(String pocode);
	
	List<RemittancePaidListBean> getVouchernono(String pocode);


	public List<SelectivityBean> getIACustomerList();

	public List<SelectivityBean> getIAReceiptList(String sCustomerCode);

	public RPInvoiceAllocationBean getAdvanceAmount(String sReceiptCode,String scustomerCode, String sCompanyCode);

	public RPInvoiceAllocationBean getAdvanceAmountProforma(String sReceiptCode,String scustomerCode, String sCompanyCode);

	public List<RPInvoiceAllocationBean> getPendingInvoices(String sCustomerCode);

	public boolean allocateInvoice(RemittancePaidResultBean objCashBankReceiptResultBean);
	
	public boolean allocateProformaInvoice(RemittancePaidResultBean objCashBankReceiptResultBean);

	public String reverseReceipt(RemittancePaidListBean voucherBean);

	public RemittancePaidListBean getReceiptVoucherforView(String voucherNo);

	public RemittancePaidListBean getAgencyReceiptVoucherDetailforView(String voucherNo);

	public RemittancePaidListBean getReceiptVoucherforPrint(String voucherNo,String voucherNo1,String voucherNo2,String voucherNo3);

	public List<RemittancePaidListBean> getCashBankReceiptAgencyList(int limit, int offset, String formCode, String userId);

	public RemittancePaidResultBean addAgencyReceiptHdr(RemittancePaidListBean objCashBankReceiptListBean, String userId, String companyCode) throws ParseException;

	public RemittancePaidListBean getAgencyReceiptVoucherforPrint(String voucherNo,String voucherNo1,String voucherNo2,String voucherNo3);

	public List<ContraEntryBean> getContraEntryList();

	public boolean setOff(RemittancePaidResultBean objCashBankReceiptResultBean);

	public RemittancePaidResultBean pendingInvoiceUpload(MultipartFile file, String customerCode);

	public List<SetOffBean> getsetOffList();

	public List<PayerSupplierMappingBean> getMappedPayerList();

	public List<PayerSupplierMappingBean> getMappedSupplierList(String sPayerCode);

	public boolean setOffSupplierPayerInvoices(SetOffBean objSetOffBean);

	public List<ContraEntryBean> getContraView(String contraNo);

	public RemittancePaidResultBean getSetOffView(String setOff);

	public List<RPInvoiceAllocationBean> getPendingInvoicesWithCompany(String sCustomerCode, String scompanyCode);
	
	public List<RPInvoiceAllocationBean> getPendingProformaInvoicesWithCompany(String sCustomerCode, String scompanyCode);


	public List<SelectivityBean> getAgentHdrList();

	public List<SelectivityBean> getIAReceiptListWithCompany(String sCustomerCode, String scompanyCode);
	
	public List<SelectivityBean> getPIAReceiptListWithCompany(String sCustomerCode, String scompanyCode);

	public boolean getloggedcompany(String closingDate);
	
	public boolean checkOwnerUser();
	
	public List<RemittancePaidListBean> getVoucherCode(String quotation);
	
	public void excellexport(RemittancePaidResultBean objWholeData, String filepath, String fileNme);
	public void generateExcelContra(RemittancePaidResultBean objWholeData, String filepath, String fileNme);


	public String exportToExcel(String sFilePath, String voucherNo);
	
	public RemittancePaidResultBean setOffSupplierPayerInvoicesNew(SetOffBean objSetOffBean);

	public RemittancePaidResultBean checkReverseExistOrNot(String voucherNo);

	public String reversePayment(RemittancePaidListBean voucherBean);



}