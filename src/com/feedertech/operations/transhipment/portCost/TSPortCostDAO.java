package com.feedertech.operations.transhipment.portCost;

import java.util.List;
import java.util.Map;

import com.feedertech.common.util.CustomException;

public interface TSPortCostDAO {

	public List<TSPortCostBean> getRateControlList(int limit, int offset) throws Exception;

	public List<TSPortCostBean> getContainerTypeList() throws Exception;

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
	
	List<Map<String, Object>> generateExcelExport();

	public List<TSPortCostBean> getEmailBankMasterListExcel() throws CustomException;

	public void approveJVTS(String loadingId, String correctionId);
}
