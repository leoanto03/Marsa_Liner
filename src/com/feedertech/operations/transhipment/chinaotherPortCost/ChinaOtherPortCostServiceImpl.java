package com.feedertech.operations.transhipment.chinaotherPortCost;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;
@Service
public class ChinaOtherPortCostServiceImpl implements ChinaOtherPortCostService{

	@Autowired
	ChinaOtherPortCostDAO OtherPortCostDAO;

	@Override
	public List<ChinaOtherPortCostBean> getRateControlList(int limit, int offset) throws Exception {
		return OtherPortCostDAO.getRateControlList(limit, offset);
	}
	
	@Override
	public List<ChinaOtherPortCostBean> getContainerTypeList() throws Exception {
		return OtherPortCostDAO.getContainerTypeList();
	}

	@Override
	public boolean addRateControl(ChinaOtherPortCostBean objOtherPortCostBean) throws Exception {
		return OtherPortCostDAO.addRateControl(objOtherPortCostBean);
	}

	@Override
	public ChinaOtherPortCostBean getRateControlEditList(String rateControlCode) throws Exception {
		return OtherPortCostDAO.getRateControlEditList(rateControlCode);
	}

	@Override
	public boolean deleteRateControl(String rCode) throws Exception {
		return OtherPortCostDAO.deleteRateControl(rCode);
	}

	@Override
	public boolean updateRateControl(ChinaOtherPortCostBean objOtherPortCostBean) throws Exception {
		return OtherPortCostDAO.updateRateControl(objOtherPortCostBean);
	}

	@Override
	public List getPort() throws CustomException {
		return OtherPortCostDAO.getPort();
	}
	@Override
	public boolean saveControl(ChinaOtherPortCostBean objOtherPortCostBean) throws Exception {
		return OtherPortCostDAO.saveControl(objOtherPortCostBean);
	}
	@Override
	public List<ChinaOtherPortCostBean> getList(int limit, int offset) throws Exception {
		return OtherPortCostDAO.getList(limit, offset);
	}
	@Override
	public ChinaOtherPortCostBean getValues(String objallocId) throws Exception {

		return OtherPortCostDAO.getValues(objallocId);
	}
	@Override
	public boolean updateControl(ChinaOtherPortCostBean objOtherPortCostBean) throws Exception {
		return OtherPortCostDAO.updateControl(objOtherPortCostBean);
	}
	@Override
	public boolean deleteServiceAllocation(String allocId) throws Exception {
		return OtherPortCostDAO.deleteServiceAllocation(allocId);
	}
}
