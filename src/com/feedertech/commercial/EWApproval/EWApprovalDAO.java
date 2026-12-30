package com.feedertech.commercial.EWApproval;

import java.util.HashMap;
import java.util.List;

import com.feedertech.common.model.CommonUtilityResultBean;

public interface EWApprovalDAO {

	EWApprovalResultBean getHMApprovalList(String selYear,String selVessel);
	
	EWApprovalResultBean getVesselQtrAmt(String selYear,String vessel);

	EWApprovalResultBean update(EWApprovalDtlBean hmApproval);

	EWApprovalResultBean saveHMDetail(EWApproval hmApproval);

	EWApprovalResultBean AprroveWarRisk(EWApproval hmApproval);

	EWApprovalResultBean sendMail(EWApprovalDtlBean hmApproval);
	
	public String insertUploadData(List<EWApprovalDtlBean> listbean);

	public HashMap<String, String> geInsurancevesselList();

	public String getVesselCode(String vesselName);

	public boolean checkAmount(EWApprovalDtlBean bean);

	public	CommonUtilityResultBean getCLVessel();
	
	public EWApprovalResultBean ApprovedList(String year,String vessel) ;

	
}
