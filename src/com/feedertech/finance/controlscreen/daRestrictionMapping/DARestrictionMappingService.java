package com.feedertech.finance.controlscreen.daRestrictionMapping;

import java.util.List;

public interface DARestrictionMappingService {
	
	public DARestrictionMappingResultBean getVendorList();
	
	public List getChargesList();

	public DARestrictionMappingResultBean add(DARestrictionMappingBean objDARestrictionMappingBean) throws Exception;
	
	List<DARestrictionMappingBean> getList(int limit, int offset) throws Exception;
	
	public DARestrictionMappingBean getEdit(String vendorCode) throws Exception;
	
	public boolean update(DARestrictionMappingBean objDARestrictionMappingBean) throws Exception;
	
	public boolean delete(String vendorCode) throws Exception;
}
