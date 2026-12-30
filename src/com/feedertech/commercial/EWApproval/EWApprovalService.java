package com.feedertech.commercial.EWApproval;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityResultBean;

public interface EWApprovalService {

	EWApprovalResultBean getHMApprovalList(String selYear,String selVessel);
	
	EWApprovalResultBean getVesselQtrAmt(String selYear,String vessel);

	EWApprovalResultBean saveHMDetail(EWApproval hmApproval);

	EWApprovalResultBean update(EWApprovalDtlBean hmApproval);

	EWApprovalResultBean AprroveWarRisk(EWApproval hmApproval);

	EWApprovalResultBean sendMail(EWApprovalDtlBean hmApproval);
	
	public String uploadFile(MultipartFile file);
	
	CommonUtilityResultBean getCLVessel();

	public EWApprovalResultBean ApprovedList(String year,String vessel) ;

}
