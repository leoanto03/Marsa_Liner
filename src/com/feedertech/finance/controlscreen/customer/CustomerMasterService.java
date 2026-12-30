package com.feedertech.finance.controlscreen.customer;

import java.util.List;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.CustomerMasterBean;
import com.feedertech.common.model.CustomerMasterResultBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.InvoiceBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequestHeader;
import com.feedertech.salesmktg.quotation.QuotationBean;

public interface CustomerMasterService {

	List<CustomerMasterBean> getCustomerList(int limit, int offset) throws Exception;
	
	public void excellexport( String filepath, String fileNme);

	List<SelectivityBean> getCustomerShortNames() throws Exception;

	List<SelectivityBean> getCountryList() throws Exception;

	List<SelectivityBean> getCustomerTypeList() throws Exception;

	List<SelectivityBean> getPaymentCenterList() throws Exception;

	List<SelectivityBean> getCurrencyList() throws Exception;

	List<SelectivityBean> getPortList() throws Exception;
	List<SelectivityBean> getcountrybasedport(String port) throws Exception;

	List<SelectivityBean> getPayerList() throws Exception;

	public boolean checkCustomerExist(CustomMasterBean customerMasterBean) throws Exception;

	public boolean saveCustomer(CustomMasterBean customerMasterBean,String userId) throws Exception;

	public boolean updateCustomerCredtCont(CustomMasterBean customerMasterBean,String userId) throws Exception;

	public Double getCurrency(String currencyCode) throws Exception;

	public boolean deleteCustomer(String customerCode) throws Exception;

	public CustomMasterBean editCustomer(String customerCode) throws Exception;

	public CustomMasterBean viewCustomer(String customerCode) throws Exception;
	
	public CustomMasterBean viewCustomerWithPayerName(String customerCode) throws Exception;

	public boolean saveCustomCommDetail(CustomerMasterCommDetail customerMasterCommDetail,String userId) throws Exception;

	public CustomMasterBean getCustomCommDetail(String mloCode) throws Exception;

	public boolean updateCustomerCommDetail(CustomerMasterCommDetail customerMasterCommDetail,String userId) throws Exception;

	public boolean deleteCustomerComm(String customCommId, String customId) throws Exception;

	public List<SelectivityBean> getReferralList() throws Exception;

	public String getMloCode(String mloShortName) throws Exception;

	public boolean checkCustomerNameExist(CustomMasterBean customerMasterBean) throws CustomException;

	public boolean checkRights() throws Exception;

	public CustomerMasterResultBean getCustCatHistory(String custCode) throws Exception;

	public CustomerMasterResultBean getCustRank(String custCode) throws Exception;
	//public CustomMasterBean getCategory(String mloCode) throws Exception;

	/*public CustomerMasterResultBean saveCustomerCategory(CustomerMasterCategoryDtlBean customerMasterCategory) throws Exception;

	public boolean updateCategory(CustomerMasterCategoryDtlBean customerMasterCategory) throws Exception;

	public CustomMasterBean getCategory(String mloCode) throws Exception;*/

	//public boolean deleteCategory(String mloCode) throws Exception;
	
	public void insertFiles(String code, String  filename,String  path);
	
	public boolean delete(CustomMasterBean objcustomer);

	CustomMasterBean viewCustomerCP(String customerCode);

	void insertFilesCCA(String code, String originalFilename, String filepath, String passkey);

	public List<QuotationBean> getCrrListForCustomerProfile(String customerCode, String userId);
	
	List<BookingRequestHeader> getBookingRequestListForCustomerProfile( String userId, String customerCode) throws Exception;
	
	List<InvoiceBean> getInvoiceListForCustomerProfile(String customerCode, String userId) throws CustomException;
	
	public List<QuotationBean> getQuoteListByCustomerProfile(String customerCode, String userId);

}
