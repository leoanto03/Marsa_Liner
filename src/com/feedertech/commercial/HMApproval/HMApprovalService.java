package com.feedertech.commercial.HMApproval;

import org.springframework.web.multipart.MultipartFile;

public interface HMApprovalService {

	HMApprovalResultBean getHMApprovalList(String selYear);
	
	HMApprovalResultBean getVesselQtrAmt(String selYear,String vessel);

	HMApprovalResultBean saveHMDetail(HMApproval hmApproval);

	HMApprovalResultBean update(HMApprovalDtlBean hmApproval);

	HMApprovalResultBean ApproveHM(HMApproval hmApproval);

	HMApprovalResultBean AprroveWarRisk(HMApproval hmApproval);

	HMApprovalResultBean sendMail(HMApprovalDtlBean hmApproval);
	
	public String uploadFile(MultipartFile file);

}
