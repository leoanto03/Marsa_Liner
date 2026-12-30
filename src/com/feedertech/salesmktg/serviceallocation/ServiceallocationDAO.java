package com.feedertech.salesmktg.serviceallocation;

import java.util.List;

public interface ServiceallocationDAO {

	List<ServiceallocationBean> getServiceallocationList(int limit, int offset) throws Exception;

	public List getService(String formCode, String userId);

	public List getVao();

	public List getVessel();

	public boolean addServiceAllocation(ServiceallocationRowBean objServiceallocationRowBean) throws Exception;

	public boolean updateServiceAllocation(ServiceallocationRowBean objServiceallocationRowBean) throws Exception;

	public boolean deleteServiceAllocation(String allocId) throws Exception;

	public ServiceallocationRowBean getValues(String objallocId) throws Exception;

}