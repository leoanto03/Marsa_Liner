package com.feedertech.master.costcentre;

import java.util.List;

public interface CostcentreService {

	public CostcentreResultBean getCompany();

	public CostcentreResultBean getType();

	public CostcentreResultBean getProject();

	public boolean addCostcentre(CostcentreBean objCostcentreBean) throws Exception;

	List<CostcentreBean> getCostCentreList(int limit, int offset) throws Exception;

}