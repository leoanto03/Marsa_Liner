package com.feedertech.finance.controlscreen.vendorPortMapping;

import java.util.List;

public interface VendorPortMappingService {

	public VendorPortMappingResultBean getVendorList();

	public VendorPortMappingResultBean addVendorPortMap(VendorPortMappingBean objVendorPortMappingBean) throws Exception;

	List<VendorPortMappingBean> getVendorPortMappingList(int limit, int offset) throws Exception;

	public boolean deleteVendorPortMapping(String vendorCode) throws Exception;

	public VendorPortMappingBean getEditVendorPortMappingValues(String vendorCode) throws Exception;

	public boolean updateVendorPortMapping(VendorPortMappingBean objVendorPortMappingBean) throws Exception;

	public void insertFiles(String journalNumber, String fileName, String originalDestinationPath);

}
