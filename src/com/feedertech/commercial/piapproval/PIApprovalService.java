package com.feedertech.commercial.piapproval;

import org.springframework.web.multipart.MultipartFile;


public interface PIApprovalService {

	PIApprovalResultBean getPIApproval(String yearValue);
	
	PIApprovalResultBean approvedList(String yearValue);
	
	PIApprovalResultBean getVslPIApproval(String yearValue,String vessel);

	PIApprovalResultBean approveDetail(PIApproveBeanDto PIApprovalBean);

	PIApprovalResultBean updateDetail(PIApprovalDtlBean pIApprovalBean);

	PIApprovalResultBean AprrovePi(PIApproveBeanDto pIApprovalBean);

	PIApprovalResultBean sendMail(PIApproveBeanDto pIApprovalBean);

	public String  uploadFile(MultipartFile file);

}
