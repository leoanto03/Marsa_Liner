package com.feedertech.commercial.piapproval;

import java.util.List;

public class PIApproveBean {
	private List<PIApprovalBean> PIApprovalList;
	private List<PIApprovalDtlBean> PIList;
	
	
	public List<PIApprovalBean> getPIApprovalList() {
		return PIApprovalList;
	}
	public void setPIApprovalList(List<PIApprovalBean> pIApprovalList) {
		PIApprovalList = pIApprovalList;
	}
	public List<PIApprovalDtlBean> getPIList() {
		return PIList;
	}
	public void setPIList(List<PIApprovalDtlBean> pIList) {
		PIList = pIList;
	}
	
	
}
