package com.feedertech.finance.controlscreen.daRestrictionMapping;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class DARestrictionMappingServiceImpl implements DARestrictionMappingService {
	
	@Autowired
	DARestrictionMappingDAO objDARestrictionMappingDAO;
	
	@Override
	public DARestrictionMappingResultBean getVendorList() {
		return objDARestrictionMappingDAO.getVendorList();
	}
	
	@Override
	public List getChargesList() {
		return objDARestrictionMappingDAO.getChargesList();
	}
	
	@Override
	public DARestrictionMappingResultBean add(DARestrictionMappingBean objDARestrictionMappingBean) throws Exception {
		return objDARestrictionMappingDAO.add(objDARestrictionMappingBean);
	}
	
	@Override
	public List<DARestrictionMappingBean> getList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return objDARestrictionMappingDAO.getList(limit, offset);

	}
	
	@Override
	public DARestrictionMappingBean getEdit(String vendorCode) throws Exception {
		return objDARestrictionMappingDAO.getEdit(vendorCode);
	}
	
	@Override
	public boolean update(DARestrictionMappingBean objDARestrictionMappingBean) throws Exception {
		return objDARestrictionMappingDAO.update(objDARestrictionMappingBean);
	}
	
	@Override
	public boolean delete(String vendorCode) throws Exception {
		return objDARestrictionMappingDAO.delete(vendorCode);

	}
}
