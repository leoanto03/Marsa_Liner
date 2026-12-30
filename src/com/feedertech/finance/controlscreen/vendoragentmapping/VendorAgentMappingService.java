package com.feedertech.finance.controlscreen.vendoragentmapping;

import java.util.List;

import com.feedertech.common.util.CustomException;

/**
 * 
 * @author paragon
 *
 */
public interface VendorAgentMappingService {

	

	public List<VendorAgentMappingBean> getEmpList() throws CustomException;

	public List<VendorAgentMappingBean> getVendorList() throws CustomException;

	
	public VendorAgentMappingResultBean sInsertVendoragentMappingDetails(VendorAgentMappingResultBean objBean);

	public List getVendorAgentMappingList();

	public void deleteVendorAgentMapping(String empId, String vendorCode);





}
