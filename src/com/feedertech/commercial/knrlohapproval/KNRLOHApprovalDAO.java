package com.feedertech.commercial.knrlohapproval;

import java.util.List;
import java.util.Map;



public interface KNRLOHApprovalDAO {
	
	KNRLOHApprovalResultBean getAWRPApprovalList(String selYear);

	KNRLOHApprovalResultBean getAWRPVslApprovalList(String selYear, String vslName, String voyage);
	
	KNRLOHApprovalResultBean getAWRPVoyApprovalList(String selYear, String vslName);
	
	KNRLOHApprovalResultBean getAWRPDtlList(String selYear, String vslName,String voyage, String port);

	KNRLOHApprovalResultBean saveAWRPDetail(KNRLOHApprovalBean awrApproval);
	
	KNRLOHApprovalResultBean updateAWRPDetail(KNRLOHApprovalBean awrApproval);
	
	KNRLOHApprovalResultBean approveAWRPDetail(KNRLOHApprovalBean awrApproval);
	
	List<Map<String, Object>> exportAWRP(KNRLOHApprovalBean awrApproval);
	
	List<Map<String, Object>> exportAWRPDtl(Map row);
	
	List<Map<String, Object>> exportAWRPGetPort(Map row);

}