package com.feedertech.commercial.piapproval;

import java.util.List;


public interface PIApprovalDAO {

	PIApprovalResultBean getPIApproval(String yearValue);
	
	PIApprovalResultBean approvedList(String yearValue);

	PIApprovalResultBean approveDetail(PIApproveBeanDto PIApprovalBean);

	PIApprovalResultBean updateDetail(PIApprovalDtlBean pIApprovalBean);

	PIApprovalResultBean AprrovePi(PIApproveBeanDto pIApprovalBean);

	PIApprovalResultBean sendMail(PIApproveBeanDto pIApprovalBean);

	PIApprovalResultBean getVslPIApproval(String yearValue,String vessel);

	public String  insertUploadData(List<PIApprovalDtlBean> pilist);
	
	Integer getVesselCount(String vesselNamed);
	
	public Integer getInsuranceCount(String vesselNamed, String year);

}
