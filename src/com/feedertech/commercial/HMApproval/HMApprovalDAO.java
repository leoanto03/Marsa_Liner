package com.feedertech.commercial.HMApproval;

import java.util.HashMap;
import java.util.List;

public interface HMApprovalDAO {

	HMApprovalResultBean getHMApprovalList(String selYear);
	
	HMApprovalResultBean getVesselQtrAmt(String selYear,String vessel);

	HMApprovalResultBean update(HMApprovalDtlBean hmApproval);

	HMApprovalResultBean saveHMDetail(HMApproval hmApproval);

	HMApprovalResultBean ApproveHM(HMApproval hmApproval);

	HMApprovalResultBean AprroveWarRisk(HMApproval hmApproval);

	HMApprovalResultBean sendMail(HMApprovalDtlBean hmApproval);
	
	public String insertUploadData(List<HMApprovalDtlBean> listbean);

	public HashMap<String, String> geInsurancevesselList();

	public String getVesselCode(String vesselName);

	public boolean checkAmount(HMApprovalDtlBean bean);

}
