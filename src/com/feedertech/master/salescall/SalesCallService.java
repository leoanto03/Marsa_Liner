package com.feedertech.master.salescall;

import java.util.List;


public interface SalesCallService {

	//List
	public List<SalesCallBean> getSalesCallList(SalesCallBean bean);

	public Integer getCallNumber();
	
	//Add
	public SalesCallResultBean insert(SalesCallResultBean customer) throws Exception;

	//Edit
	public SalesCallBean getSalesCallEdit(String salescallAutoId);

	//Update
	public SalesCallResultBean update(SalesCallResultBean customer) throws Exception;

	//Delete
	public SalesCallBean delete(String salescallAutoId);
	
	//Drop Down
	public List<SalesCallBean> getexecutive();
		
	//Drop Down
	public List<SalesCallBean> getpol(); 
		
	//Drop Down
	public List<SalesCallBean> getpod(); 
	
	//Drop Down
	public List<SalesCallBean> getcontainer();
	
	//Drop Down
	public List<SalesCallBean> getcustomer();
	
	//Drop Down
	public List<SalesCallBean> getsalesPlanEntryCustomer();
	
	public SalesCallResultBean SendMail(SalesCallBean bean);

	public boolean exportExcel(String exportFilesPath, List<SalesCallBean> salesList);
	
	List getAssignToList(String Location) throws Exception;

	List<SalesCallBean> getSalesCallListMob(SalesCallBean bean);
}
