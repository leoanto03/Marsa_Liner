package com.feedertech.master.customer.customergroup;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class customergroupServiceImpl implements customergroupService {

	@Autowired
	customergroupDAO objcustomergroupDAO;

	@Override
	public boolean addCustomerGroup(customergroupResultBean objcustomergroupResultBean, String userId) throws Exception {
		return objcustomergroupDAO.addCustomerGroup(objcustomergroupResultBean, userId);
	}
	
	@Override
	public boolean addSector(customergroupResultBean objcustomergroupResultBean, String userId) throws Exception {
		return objcustomergroupDAO.addSector(objcustomergroupResultBean, userId);
	}


	@Override
	public List<customergroupBean> getCustomerDetailsList() throws Exception {
		return objcustomergroupDAO.getCustomerDetailsList();
	}
	
	@Override
	public List<customergroupBean> getSectorDetailsList() throws Exception {
		return objcustomergroupDAO.getSectorDetailsList(); 
	}

	@Override
	public List<customergroupBean> getCustomerListView(String customergroupcode) throws Exception {
		return objcustomergroupDAO.getCustomerListView(customergroupcode);
	}
	
	@Override
	public List<customergroupBean> getsectorListView(String customergroupcode) throws Exception {
		return objcustomergroupDAO.getsectorListView(customergroupcode); 
	}

	@Override
	public List<customergroupBean> getCustomerList() throws Exception {
		return objcustomergroupDAO.getCustomerList();
	}
	
	@Override
	public List<customergroupBean> grouplist() throws Exception {
		return objcustomergroupDAO.grouplist();
	}
	
	@Override
	public List<customergroupBean> getSectorList() throws Exception {
		return objcustomergroupDAO.getSectorList();
	}
	
	@Override
	public List<customergroupBean> getSectorListedit() throws Exception {
		return objcustomergroupDAO.getSectorListedit(); 
	}

	@Override
	public boolean deleteCustomerGroup(String customergroupcode) throws Exception {
		// TODO Auto-generated method stub
		return objcustomergroupDAO.deleteCustomerGroup(customergroupcode);
	}
	
	@Override
	public boolean deleteSectorGroup(String customergroupcode) throws Exception {
		// TODO Auto-generated method stub
		return objcustomergroupDAO.deleteSectorGroup(customergroupcode);
	}

	@Override
	public customergroupResultBean editCustomerGroup(String customergroupcode) throws Exception {
		// TODO Auto-generated method stub
		return objcustomergroupDAO.editCustomerGroup(customergroupcode);
	}
	
	@Override
	public customergroupResultBean editsectorGroup(String customergroupcode) throws Exception {
		// TODO Auto-generated method stub
		return objcustomergroupDAO.editsectorGroup(customergroupcode);
	}

	@Override
	public boolean updateCustomerGroup(customergroupResultBean objcustomergroupBean, String userId) throws Exception {
		// TODO Auto-generated method stub
		return objcustomergroupDAO.updateCustomerGroup(objcustomergroupBean, userId);
	}
	
	@Override
	public boolean updatesectorGroup(customergroupResultBean objcustomergroupBean, String userId) throws Exception {
		// TODO Auto-generated method stub
		return objcustomergroupDAO.updatesectorGroup(objcustomergroupBean, userId);
	}

}
