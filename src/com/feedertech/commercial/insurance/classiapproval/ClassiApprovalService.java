package com.feedertech.commercial.insurance.classiapproval;

import org.springframework.web.multipart.MultipartFile;



public interface ClassiApprovalService {
	
	public ClassiApprovalResultBean getClassiApprovalList(String year, String ownerType) ;
	
	public ClassiApprovalResultBean getClassiPeriodList(String year, int period) ;
	
	public ClassiApprovalResultBean getClassBasedOnVslPeriod(String year, int period, String vessel) ;
	
	public ClassiApprovalResultBean saveClassPeriodList(classApprovalDtlBean objClassApprovalDtlBean) ;
	
	public ClassiApprovalResultBean saveClass12Approval(classApprovalDtlBean objClassApprovalDtlBean) ;
	
	public ClassiApprovalResultBean saveClass3Approval(classApprovalDtlBean objClassApprovalDtlBean) ;
	
	public ClassiApprovalResultBean approveClassPeriodList(ClassiApprovalResultBean resultBean) ;
	
	ClassiApproval sendMail(ClassiApproval hmApproval);

	public String uploadFile(MultipartFile file);
	
}
