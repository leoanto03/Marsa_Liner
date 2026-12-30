package com.feedertech.commercial.awrapproval;

import java.util.List;
import java.util.Map;



public interface AWRApprovalDAO {
	
	AWRApprovalResultBean getAWRPApprovalList(String selYear);

	AWRApprovalResultBean getAWRPVslApprovalList(String selYear, String vslName, String voyage);
	
	AWRApprovalResultBean getAWRPVoyApprovalList(String vslName);
	
	AWRApprovalResultBean getAWRPDtlList(String selYear, String vslName, String voyage, String port);

	AWRApprovalResultBean saveAWRPDetail(AWRApprovalBean awrApproval);
	
	AWRApprovalResultBean updateAWRPDetail(AWRApprovalBean awrApproval);
	
	AWRApprovalResultBean approveAWRPDetail(AWRApprovalBean awrApproval);
	
	List<Map<String, Object>> exportAWRP(AWRApprovalBean awrApproval);
	
	List<Map<String, Object>> exportAWRPDtl(Map row);
	
	List<Map<String, Object>> exportAWRPGetPort(Map row);

}