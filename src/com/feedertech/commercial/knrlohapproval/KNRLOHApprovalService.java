package com.feedertech.commercial.knrlohapproval;




public interface KNRLOHApprovalService {
	
	KNRLOHApprovalResultBean getAWRPApprovalList(String selYear);

	KNRLOHApprovalResultBean getAWRPVslApprovalList(String selYear,String vslName, String voyage);
	
	KNRLOHApprovalResultBean getAWRPVoyApprovalList(String selYear,String vslName);
	
	KNRLOHApprovalResultBean getAWRPDtlList(String selYear,String vslName,String voyage, String port);

	KNRLOHApprovalResultBean saveAWRPDetail(KNRLOHApprovalBean awrApprovalBean);
	
	KNRLOHApprovalResultBean updateAWRPDetail(KNRLOHApprovalBean awrApprovalBean);
	
	KNRLOHApprovalResultBean approveAWRPDetail(KNRLOHApprovalBean awrApprovalBean);
	
	KNRLOHApprovalResultBean exportAWRP(KNRLOHApprovalBean awrApprovalBean);

}