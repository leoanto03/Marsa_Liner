package com.feedertech.finance.controlscreen.payer;

import java.util.HashMap;
import java.util.List;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.PayerCustomMasterBean;
import com.feedertech.common.model.PayerMasterBean;
import com.feedertech.common.model.PayerMasterResultBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface PayerMasterService {

	List<PayerMasterBean> getCustomerList(int limit, int offset) throws Exception;
	
	List<PayerCustomMasterBean> getExcelDetails() throws CustomException;

	List<SelectivityBean> getCustomerShortNames() throws Exception;

	List<SelectivityBean> getCountryList() throws Exception;
	
	List<SelectivityBean> getLocationList() throws Exception;
	
	List<SelectivityBean> getListCountryCodeList() throws Exception;

	List<SelectivityBean> getCustomerTypeList() throws Exception;

	List<SelectivityBean> getPaymentCenterList() throws Exception;

	List<SelectivityBean> getCurrencyList() throws Exception;

	List<SelectivityBean> getPortList() throws Exception;

	List<SelectivityBean> getPayerList() throws Exception;

	public boolean checkCustomerExist(PayerCustomMasterBean customerMasterBean) throws Exception;

	public boolean saveCustomer(PayerCustomMasterBean customerMasterBean) throws Exception;

	public boolean updatePayerCredtCont(PayerCustomMasterBean customerMasterBean,String userId) throws Exception;
	
	public boolean updatePayerFinanceDtl(PayerCustomMasterBean customerMasterBean) throws Exception;

	public Double getCurrency(String currencyCode) throws Exception;

	public HashMap<Boolean,String> deleteCustomer(String customerCode) throws Exception;

	public PayerCustomMasterBean editCustomer(String customerCode) throws Exception;

	public PayerCustomMasterBean viewCustomer(String customerCode) throws Exception;

	public String getMloCode(String mloShortName) throws Exception;

	public boolean checkCustomerNameExist(PayerCustomMasterBean customerMasterBean) throws CustomException;

	List<CustomMasterBean> getrelatedCustomer(String customerCode) throws CustomException;
	

	public void excellexport(PayerMasterResultBean objWholeData, String filepath, String fileNme);
	
	public void insertFiles(String code, String  filename,String  path);
	
	public boolean delete(PayerCustomMasterBean objcustomer);

	PayerCustomMasterBean viewCustomerCP(String customerCode);

	






}
