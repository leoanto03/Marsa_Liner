package com.feedertech.master.customer.customergroup;

import java.util.List;

public interface customergroupService {

	public boolean addCustomerGroup(customergroupResultBean objcustomergroupResultBean, String userId) throws Exception;
	
	public boolean addSector(customergroupResultBean objcustomergroupResultBean, String userId) throws Exception;

	public List<customergroupBean> getCustomerDetailsList() throws Exception;
	
	public List<customergroupBean> getSectorDetailsList() throws Exception;

	public List<customergroupBean> getCustomerListView(String customergroupcode) throws Exception;
	
	public List<customergroupBean> getsectorListView(String customergroupcode) throws Exception;

	
	public List<customergroupBean> getCustomerList() throws Exception;
	
	public List<customergroupBean> grouplist() throws Exception;
	
	public List<customergroupBean> getSectorList() throws Exception;
	
	public List<customergroupBean> getSectorListedit() throws Exception;


	boolean deleteCustomerGroup(String customergroupcode) throws Exception;
	
	boolean deleteSectorGroup(String customergroupcode) throws Exception;


	public customergroupResultBean editCustomerGroup(String customergroupcode) throws Exception;
	
	public customergroupResultBean editsectorGroup(String customergroupcode) throws Exception;

	public boolean updateCustomerGroup(customergroupResultBean objcustomergroupBean, String userId) throws Exception;
	
	public boolean updatesectorGroup(customergroupResultBean objcustomergroupBean, String userId) throws Exception;


}
