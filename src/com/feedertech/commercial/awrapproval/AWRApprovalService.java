package com.feedertech.commercial.awrapproval;



public interface AWRApprovalService {
	
	AWRApprovalResultBean getAWRPApprovalList(String selYear);

	AWRApprovalResultBean getAWRPVslApprovalList(String selYear,String vslName, String voyage);
	
	AWRApprovalResultBean getAWRPVoyApprovalList(String vslName);
	
	AWRApprovalResultBean getAWRPDtlList(String selYear,String vslName, String voyage, String port);

	AWRApprovalResultBean saveAWRPDetail(AWRApprovalBean awrApprovalBean);
	
	AWRApprovalResultBean updateAWRPDetail(AWRApprovalBean awrApprovalBean);
	
	AWRApprovalResultBean approveAWRPDetail(AWRApprovalBean awrApprovalBean);
	
	AWRApprovalResultBean exportAWRP(AWRApprovalBean awrApprovalBean);

}