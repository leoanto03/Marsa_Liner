package com.feedertech.operations.transhipment.portCost;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface TSPortCostService {

	public List<TSPortCostBean> getRateControlList(int limit, int offset) throws Exception;

	public List getContainerTypeList() throws Exception;

	public boolean addRateControl(TSPortCostBean objTSPortCostBean) throws Exception;

	public TSPortCostBean getRateControlEditList(String rateControlCode) throws Exception;

	public boolean deleteRateControl(String rCode) throws Exception;

	public boolean updateRateControl(TSPortCostBean objTSPortCostBean) throws Exception;

	public List getPort() throws CustomException;
	
	public boolean saveControl(TSPortCostBean objTSPortCostBean) throws Exception;
	
	public List<TSPortCostBean> getList(int limit, int offset) throws Exception;
	
	public TSPortCostBean getValues(String objallocId) throws Exception;
	
	public boolean updateControl(TSPortCostBean objTSPortCostBean) throws Exception;
	
	public boolean deleteServiceAllocation(String allocId) throws Exception;
	
	void excellexport(String filepath, String fileNme);

	public List<TSPortCostBean> getEmailBankMasterListExcel() throws CustomException;

	public void exportExcelEmailBank(TSPortCostResultBean objWholeData, String filepath, String fileNme);
}
