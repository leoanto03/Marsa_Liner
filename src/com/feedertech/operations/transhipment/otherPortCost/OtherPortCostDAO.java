package com.feedertech.operations.transhipment.otherPortCost;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface OtherPortCostDAO {
	public List<OtherPortCostBean> getRateControlList(int limit, int offset) throws Exception;

	public List<OtherPortCostBean> getContainerTypeList() throws Exception;

	public boolean addRateControl(OtherPortCostBean objOtherPortCostBean) throws Exception;

	public OtherPortCostBean getRateControlEditList(String rateControlCode) throws Exception;

	public boolean deleteRateControl(String rCode) throws Exception;

	public boolean updateRateControl(OtherPortCostBean objOtherPortCostBean) throws Exception;

	public List getPort() throws CustomException;
	
	public boolean saveControl(OtherPortCostBean objOtherPortCostBean) throws Exception;
	
	public List<OtherPortCostBean> getList(int limit, int offset) throws Exception;
	
	public OtherPortCostBean getValues(String objallocId) throws Exception;
	
	public boolean updateControl(OtherPortCostBean objOtherPortCostBean) throws Exception;
	
	public boolean deleteServiceAllocation(String allocId) throws Exception;
}
