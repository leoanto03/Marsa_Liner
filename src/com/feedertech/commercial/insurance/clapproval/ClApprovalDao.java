package com.feedertech.commercial.insurance.clapproval;

import java.util.List;

import com.feedertech.common.model.CommonUtilityResultBean;




public interface ClApprovalDao {
	
	public ClApprovalResultBean getClList(String year, String ownerType,String vessel) ;

	public ClApprovalResultBean getClFullList(String year, String vessel) ;
	
	public ClApprovalResultBean ApprovedList(String year,String vessel) ;
	
	public ClApprovalResultBean ApprovedListWithFilter(String year,String vessel,String fromDate,String toDate) ;

	public ClApprovalResultBean getClPeriodList(String year, int period) ;
	
	public ClApprovalResultBean getClVslPeriodList(String year, int period,String vessel) ;
	
	public ClApprovalResultBean saveClDetailList(ClApproval lohApproval) ;
	
	public ClApprovalResultBean saveClDetailNewScreen(ClApproval lohApproval) ;

	public void insertFiles(String insuranceNo, String filename, String path);
	
	public ClApprovalResultBean editClDetailList(ClApproval lohApproval) ;
	
	public ClApprovalResultBean approveClDetailList(ClApprovalResultBean resultBean) ;
	
	ClApprovalDtl sendMail(ClApprovalDtl lohApprovalDtl);

	String insertUploadData(List<ClApprovalDtl> listbean);
	
	Integer getVesselCount(String vesselNamed);

	public Integer getInsuranceCount(String vesselNamed, String year);

	CommonUtilityResultBean getCLVessel();

	public boolean deleteStmt(String clApprovalDtlId);

	
}
