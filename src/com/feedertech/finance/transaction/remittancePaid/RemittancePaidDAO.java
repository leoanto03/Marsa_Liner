package com.feedertech.finance.transaction.remittancePaid;

import java.text.ParseException;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.controlscreen.payersuppliermapping.PayerSupplierMappingBean;

public interface RemittancePaidDAO {

	public RemittancePaidResultBean getBankDrpDwn() throws CustomException;


	public RemittancePaidResultBean getCashDrpDwn() throws CustomException;
	


	public RemittancePaidResultBean getCurrencyAndExchangeRate(String accountNo) throws CustomException;

	public RemittancePaidResultBean addCashBankReceiptHdr(RemittancePaidListBean objCashBankReceiptListBean, String userId, String companyCode)
			throws CustomException;
	public RemittancePaidResultBean addCashBankReceiptHdrDraft(RemittancePaidListBean objCashBankReceiptListBean, String userId, String companyCode)
			throws CustomException;

	public List<RemittancePaidListBean> getCashBankReceiptHdrList(int limit, int offset, String formCode, String userId);
	
	
	public List<RemittancePaidListBean> getCashBankReceiptAllList(int limit, int offset, String formCode, String userId);

	
	public List<RemittancePaidListBean> getCashBankReceiptSearchList(int limit, int offset, String formCode, String userId,String voucherNo);
	public boolean deleteCashBankReceiptData(String voucherNo);

	public RemittancePaidListBean getReceiptVoucherDetailforEdit(String voucherNo);
	
	public RemittancePaidListBean getReceiptHdrforEdit(String voucherNo);

	public boolean updateCashBankReceiptData(RemittancePaidListBean objCashBankReceiptListBean);

	public RemittancePaidResultBean getCompanyListWithUser(String userId, String companyCode);

	public List<SelectivityBean> getIACustomerList();
	public List<RemittancePaidListBean>	getVoucherno(String pocode);
	
	public List<RemittancePaidListBean>	getVouchernono(String pocode);

	public List<SelectivityBean> getIAReceiptList(String sCustomerCode);
	
	public List<RPInvoiceAllocationBean> getPendingInvoicesWithCompany(String sCustomerCode, String scompanyCode);
	
	public List<RPInvoiceAllocationBean> getPendingProformaInvoicesWithCompany(String sCustomerCode, String scompanyCode);


	public RPInvoiceAllocationBean getAdvanceAmount(String sReceiptCode,String scustomerCode,String sCompanyCode);
	public RPInvoiceAllocationBean getAdvanceAmountProforma(String sReceiptCode,String scustomerCode,String sCompanyCode);

	public List<RPInvoiceAllocationBean> getPendingInvoices(String sCustomerCode);

	public boolean allocateInvoice(RemittancePaidResultBean objCashBankReceiptResultBean);
	
	public boolean allocateProformaInvoice(RemittancePaidResultBean objCashBankReceiptResultBean);

	public String reverseReceipt(RemittancePaidListBean voucherBean);

	public RemittancePaidListBean getReceiptVoucherforView(String voucherNo);

	public RemittancePaidListBean getReceiptVoucherforPrint(String voucherNo,String voucherNo1,String voucherNo2,String voucherNo3);

	public List<RemittancePaidListBean> getCashBankReceiptAgencyList(int limit, int offset, String formCode, String userId);

	public RemittancePaidResultBean addAgencyReceiptHdr(RemittancePaidListBean objCashBankReceiptListBean, String userId, String companyCode) throws ParseException;

	public RemittancePaidListBean getAgencyReceiptVoucherDetailforView(String voucherNo);

	public RemittancePaidListBean getAgencyReceiptVoucherforPrint(String voucherNo , String voucherNo1,String voucherNo2,String voucherNo3);

	public List<ContraEntryBean> getContraEntryList();

	public boolean setOff(RemittancePaidResultBean objCashBankReceiptResultBean);

	public String getCustomerCode(String customerEmptyCell);

	public List<SetOffBean> getsetOffList();

	public List<PayerSupplierMappingBean> getMappedPayerList();

	public List<PayerSupplierMappingBean> getMappedSupplierList(String sPayerCode);

	public boolean setOffSupplierPayerInvoices(SetOffBean objSetOffBean);

	public List<ContraEntryBean> getContraView(String contraNo);

	public RemittancePaidResultBean getSetOffView(String setOff);

	public List<SelectivityBean> getAgentHdrList();

	public List<SelectivityBean> getIAReceiptListWithCompany(String sCustomerCode, String scompanyCode);
	
	public List<SelectivityBean> getPIAReceiptListWithCompany(String sCustomerCode, String scompanyCode);

	public List<SelectivityBean> getBankDrpDwnwithcomp(String sCustomerCode);

	public List<SelectivityBean> getCashDrpDwnwithcomp(String sCustomerCode);


	public List<RemittancePaidListBean> getCashBankReceiptHdrListdraft(int limit, int offset, String formCode, String userId);

	public boolean getloggedcompany(String closingDate);
	
	public boolean checkOwnerUser(); 
	
	public List<RemittancePaidListBean> getVoucherCode(String quotation);

	//CashBankReceiptListBean getReceiptVoucherforPrint(String voucherNo);
	public RemittancePaidResultBean setOffSupplierPayerInvoicesNew(SetOffBean objSetOffBean);
	
	public List<SetOffBean> getsetOffListExportExcel( RemittancePaidResultBean objWholeData,String fileNme);
	
	public List<SetOffBean> getContraListExportExcel( RemittancePaidResultBean objWholeData,String fileNme);


	public RemittancePaidResultBean checkReverseExistOrNot(String voucherNo);


	public String reversePayment(RemittancePaidListBean voucherBean);




}