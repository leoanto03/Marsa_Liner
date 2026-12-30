package com.feedertech.master.costcentre;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CostcentreServiceImpl implements CostcentreService {

	@Autowired
	CostcentreDAO objCostcentreDAO;

	@Override
	public CostcentreResultBean getCompany() {
		return objCostcentreDAO.getCompany();
	}

	@Override
	public CostcentreResultBean getType() {
		return objCostcentreDAO.getType();
	}

	@Override
	public CostcentreResultBean getProject() {
		return objCostcentreDAO.getProject();
	}

	@Override
	public boolean addCostcentre(CostcentreBean objCostcentreBean) throws Exception {
		return objCostcentreDAO.addCostcentre(objCostcentreBean);
	}

	@Override
	public List<CostcentreBean> getCostCentreList(int limit, int offset) throws Exception {
		return objCostcentreDAO.getCostCentreList(limit, offset);
	}

}