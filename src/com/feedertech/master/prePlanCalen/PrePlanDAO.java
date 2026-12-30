package com.feedertech.master.prePlanCalen;

import java.util.List;

public interface PrePlanDAO {

	PrePlanResultBean insertPrePlan(PrePlanBean bean);
	
	PrePlanResultBean getList(PrePlanBean bean);
	
	public PrePlanResultBean edit(String calCode, Integer prePlanId) throws Exception;
	
	public List getCustomer() throws Exception;
	
	public List getCustomerTerr(String terrCode) throws Exception;
	
}
