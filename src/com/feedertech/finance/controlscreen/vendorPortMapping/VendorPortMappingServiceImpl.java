package com.feedertech.finance.controlscreen.vendorPortMapping;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VendorPortMappingServiceImpl implements VendorPortMappingService {

	@Autowired
	VendorPortMappingDAO objVendorPortMappingDAO;

	@Override
	public VendorPortMappingResultBean getVendorList() {
		return objVendorPortMappingDAO.getVendorList();
	}

	@Override
	public VendorPortMappingResultBean addVendorPortMap(VendorPortMappingBean objVendorPortMappingBean) throws Exception {
		return objVendorPortMappingDAO.addVendorPortMap(objVendorPortMappingBean);
	}

	@Override
	public List<VendorPortMappingBean> getVendorPortMappingList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return objVendorPortMappingDAO.getVendorPortMappingList(limit, offset);

	}

	@Override
	public boolean deleteVendorPortMapping(String vendorCode) throws Exception {
		return objVendorPortMappingDAO.deleteVendorPortMapping(vendorCode);

	}

	@Override
	public VendorPortMappingBean getEditVendorPortMappingValues(String vendorCode) throws Exception {
		return objVendorPortMappingDAO.getEditVendorPortMappingValues(vendorCode);
	}

	@Override
	public boolean updateVendorPortMapping(VendorPortMappingBean objVendorPortMappingBean) throws Exception {
		return objVendorPortMappingDAO.updateVendorPortMapping(objVendorPortMappingBean);
	}

	@Override
	public void insertFiles(String journalNumber, String fileName, String originalDestinationPath) {
		objVendorPortMappingDAO.insertFiles(journalNumber, fileName, originalDestinationPath);
	}

}
