package com.feedertech.commercial.insurance.lohapproval;




public interface LohApprovalService {
	
	public LohApprovalResultBean getLohList(String year, String ownerType) ;
	
	public LohApprovalResultBean getLohPeriodList(String year, int period) ;
	
	public LohApprovalResultBean getLohVslPeriodList(String year, int period,String vessel) ;
	
	public LohApprovalResultBean saveLohDetailList(LohApproval lohApproval) ;
	
	public LohApprovalResultBean editLohDetailList(LohApproval lohApproval) ;
	
	public LohApprovalResultBean approveLohDetailList(LohApprovalResultBean resultBean) ;
	
	LohApprovalDtl sendMail(LohApprovalDtl lohApprovalDtl);
}
