package com.feedertech.master.prePlanCalen;

import java.util.List;



public interface PrePlanService {

	PrePlanResultBean insertPrePlan(PrePlanBean bean);
	
	PrePlanResultBean getList(PrePlanBean bean);
	
	public PrePlanResultBean edit(String calCode, Integer prePlanId) throws Exception;
	
	List getCustomer() throws Exception;
	
	List getCustomerTerr(String terrCode) throws Exception;  
	
	
	public PrePlanResultBean pdfExport(PrePlanBean rbean, String exportFilesPath) throws Exception;
}
