package com.feedertech.master.crmCustomer;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;



public interface CRMCustomerDAO {
	
	public List<CRMCustomer> getCustomerList();
	
	public CRMCustomer insert(CRMCustomer customer) throws Exception;
	
	public CRMCustomer delete(String custCode);
	public CRMCustomer deleteWebRegisterDetail(Integer webRegUniqId);

	public List<SelectivityBean> getportisocde(String bookingNo);

	public CRMCustomer getCustomerEdit(String custCode);
	public void insertFiles(String dbCode,String  filename,String  path) ;
	public void insertFiles2(String dbCode,String  filename,String  path) ;
	public void insertFiles3(String dbCode,String  filename,String  path) ;

	public void insertFiles1(String dbCode,String  filename,String  path) ;
	public List<CRMCustomer> getTerDropDown();

	public CRMCustomer update(CRMCustomer customer) throws Exception;
	
	/*public CustkycBean insert(CustkycBean custkyc) throws Exception;

	public CustkycBean getCustkycEdit(String custCode);
*/
	public List<CRMCustomer> getCountryDropDown();
	
	public List<CRMCustomer> getpayerDropDown();

	
	
	
	public List<CRMCustomer> getCurrencyDropDown();
	
	public List<CRMCustomer> getStateDropDown();
	
	public List<CRMCustomer> creditApprovedBy();
	
	public CRMCustomer CustomerWebRegister(CRMCustomer UserAdminMasterBean) throws Exception;

	public CRMCustomer approve(CRMCustomer UserAdminMasterBean) throws Exception;
	
	public void insertFilesTax(String dbCode, String originalFilename, String filepath);

	
	public void insertFilesGst(String dbCode, String originalFilename, String filepath);

	public List<CRMCustomer> getCustdtlist();

	public List<CRMCustomer> getCustAlllist();

	public CRMCustomerResultBean search(CRMcustomerListBean bean);
	
	public CRMCustomerResultBean searchExcel(CRMCustomer bean);


	public List<CRMCustomer> getsearchRatequote(CRMCustomer customer);

	List<CRMCustomer> getsearchCustomerTransaction(CRMCustomer customer);

	List<CRMCustomer> getsearchRateQ(CRMCustomer customer);

	CRMCustomerResultBean getInvType(String bookingNo);
	
	CRMCustomerResultBean creditReject(String userID);
	
	CRMCustomerResultBean creditApproved(String userID);
	
	

	List<CRMCustomer> getsearchDetention(CRMCustomer customer);

	public List<CRMCustomer> getbookingcancellationlist(CRMCustomer customer);
	
	
	public List<CRMCustomer> getsalescallEntryList(CRMCustomer customer);



}
