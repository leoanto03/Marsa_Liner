package com.feedertech.finance.controlscreen.claimapprovermapping;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserMasterBean;

@Service
public class claimApproverMappingServiceImpl implements claimApproverMappingService {

	@Autowired
	claimApproverMappingDAO objClaimApproverMappingDAO;
	
	@Override
	public claimApproverMappingBean getclaimApproverMappingList() {
		// TODO Auto-generated method stub
		return objClaimApproverMappingDAO.getclaimApproverMappingList();
	}
	
	@Override
	public List<SelectivityBean> approverMailList() {
		return objClaimApproverMappingDAO.approverMailList();
	}
	
	@Override
	public List<SelectivityBean> departmentList() {
		return objClaimApproverMappingDAO.departmentList();
	}
	
	@Override
	public List<UserMasterBean> getUserList() throws Exception {
		return objClaimApproverMappingDAO.getUserList();
	}
	
	/*
	 * @Override public List<SelectivityBean> getEmpDtl(String getEmpDtl) {
	 * return objClaimApproverMappingDAO.getEmpDtl(getEmpDtl); }
	 */
	
	
	  @Override public claimApproverMappingBean getEmpDtl(String getEmpDtl) {
		  // TODO Auto-generated method stub return
		  return objClaimApproverMappingDAO.getEmpDtl(getEmpDtl); 
	  }
	 
	
	@Override
	public claimApproverMappingBean save(claimApproverMappingBean claimApproverMappingBean) {
		// TODO Auto-generated method stub
		return objClaimApproverMappingDAO.save(claimApproverMappingBean);
	}
	
	@Override
	public claimApproverMappingBean edit(claimApproverMappingBean claimApproverMappingBean) {
		// TODO Auto-generated method stub
		return objClaimApproverMappingDAO.edit(claimApproverMappingBean);
	}
	
	@Override
	public claimApproverMappingBean delete(String claimApproverMappingId) {
		// TODO Auto-generated method stub
		return objClaimApproverMappingDAO.delete(claimApproverMappingId);
	}
}
