package com.feedertech.finance.controlscreen.vendoragentmapping;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class VendorAgentMappingServiceImpl implements VendorAgentMappingService {

	@Autowired
	private VendorAgentMappingDAO objVendorAgentDAo;

	@Override
	public List<VendorAgentMappingBean> getEmpList() throws CustomException{
		
		return objVendorAgentDAo.getEmpList();
	}

	@Override
	public List<VendorAgentMappingBean> getVendorList() throws CustomException  {
		
		return objVendorAgentDAo.getVendorList();
	}

	@Override
	public VendorAgentMappingResultBean sInsertVendoragentMappingDetails( VendorAgentMappingResultBean objBean) {
		
		return objVendorAgentDAo.sInsertVendoragentMappingDetails(objBean);
	}

	@Override
	public List getVendorAgentMappingList() {
		
		return objVendorAgentDAo. getVendorAgentMappingList();
	}
	
	@Override
	public void deleteVendorAgentMapping(String empId, String vendorCode) {
		try {
			objVendorAgentDAo.deleteVendorAgentMapping(empId, vendorCode);
		} catch(Exception e) {
			throw e;
		}
	}

	
}
