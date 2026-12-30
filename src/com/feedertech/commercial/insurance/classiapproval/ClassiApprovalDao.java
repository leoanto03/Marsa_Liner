package com.feedertech.commercial.insurance.classiapproval;

import java.util.List;



public interface ClassiApprovalDao {

	public ClassiApprovalResultBean getClassiApprovalList(String year, String ownerType) ;
	
	public ClassiApprovalResultBean getClassiPeriodList(String year, int period) ;
	
	public ClassiApprovalResultBean getClassBasedOnVslPeriod(String year, int period, String vessel) ;
	
	public ClassiApprovalResultBean saveClassPeriodList(classApprovalDtlBean objClassApprovalDtlBean) ;
	
	public ClassiApprovalResultBean saveClass12Approval(classApprovalDtlBean objClassApprovalDtlBean) ;
	
	public ClassiApprovalResultBean saveClass3Approval(classApprovalDtlBean objClassApprovalDtlBean) ;
	
	ClassiApproval sendMail(ClassiApproval objClassiApproval);
	
	public ClassiApprovalResultBean approveClassPeriodList(ClassiApprovalResultBean resultBean) ;

	public void insertUploadData(List<classApprovalDtlBean> hmlist);
}
