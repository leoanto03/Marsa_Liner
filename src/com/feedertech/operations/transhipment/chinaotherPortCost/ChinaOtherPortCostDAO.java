package com.feedertech.operations.transhipment.chinaotherPortCost;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface ChinaOtherPortCostDAO {
	public List<ChinaOtherPortCostBean> getRateControlList(int limit, int offset) throws Exception;

	public List<ChinaOtherPortCostBean> getContainerTypeList() throws Exception;

	public boolean addRateControl(ChinaOtherPortCostBean objOtherPortCostBean) throws Exception;

	public ChinaOtherPortCostBean getRateControlEditList(String rateControlCode) throws Exception;

	public boolean deleteRateControl(String rCode) throws Exception;

	public boolean updateRateControl(ChinaOtherPortCostBean objOtherPortCostBean) throws Exception;

	public List getPort() throws CustomException;
	
	public boolean saveControl(ChinaOtherPortCostBean objOtherPortCostBean) throws Exception;
	
	public List<ChinaOtherPortCostBean> getList(int limit, int offset) throws Exception;
	
	public ChinaOtherPortCostBean getValues(String objallocId) throws Exception;
	
	public boolean updateControl(ChinaOtherPortCostBean objOtherPortCostBean) throws Exception;
	
	public boolean deleteServiceAllocation(String allocId) throws Exception;
}
