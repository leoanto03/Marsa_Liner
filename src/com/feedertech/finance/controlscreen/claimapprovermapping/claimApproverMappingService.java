package com.feedertech.finance.controlscreen.claimapprovermapping;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserMasterBean;


public interface claimApproverMappingService {
	
	public claimApproverMappingBean getclaimApproverMappingList();
	
	public List<SelectivityBean> approverMailList();
	
	public List<SelectivityBean> departmentList();
	
	List<UserMasterBean> getUserList() throws Exception;
	
	/* public List<SelectivityBean> getEmpDtl(String empId); */
	
	public claimApproverMappingBean getEmpDtl(String empId); 
	
	public claimApproverMappingBean save(claimApproverMappingBean claimApproverMappingBean);
	
	public claimApproverMappingBean edit(claimApproverMappingBean claimApproverMappingBean);
	
	public claimApproverMappingBean delete(String claimApproverMappingId);

}
