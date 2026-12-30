package com.feedertech.master.customer.customergroup;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface customergroupDAO {

	public boolean addCustomerGroup(customergroupResultBean objcustomergroupResultBean, String userId) throws CustomException;
	
	public boolean addSector(customergroupResultBean objcustomergroupResultBean, String userId) throws CustomException;

	public List<customergroupBean> getCustomerDetailsList() throws CustomException;
	
	public List<customergroupBean> getSectorDetailsList() throws CustomException;

	public List<customergroupBean> getCustomerListView(String customergroupcode) throws Exception;
	
	public List<customergroupBean> getsectorListView(String customergroupcode) throws Exception;


	public List<customergroupBean> getCustomerList() throws CustomException;
	
	public List<customergroupBean> grouplist() throws CustomException;
	
	public List<customergroupBean> getSectorList() throws CustomException;
	
	public List<customergroupBean> getSectorListedit() throws CustomException;


	public boolean deleteCustomerGroup(String customergroupcode) throws CustomException;
	
	public boolean deleteSectorGroup(String customergroupcode) throws CustomException;


	public customergroupResultBean editCustomerGroup(String customergroupcode) throws CustomException;
	
	public customergroupResultBean editsectorGroup(String customergroupcode) throws CustomException;

	public boolean updateCustomerGroup(customergroupResultBean objcustomergroupBean, String userId) throws CustomException;
	
	public boolean updatesectorGroup(customergroupResultBean objcustomergroupBean, String userId) throws CustomException;


}
