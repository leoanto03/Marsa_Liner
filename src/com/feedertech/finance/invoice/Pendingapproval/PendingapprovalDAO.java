package com.feedertech.finance.invoice.Pendingapproval;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface PendingapprovalDAO {

	
	public List<PendingapprovalBean> List()  throws Exception;

	
	public List<PendingapprovalBean> getList(PendingapprovalBean list) throws CustomException;

	
	public List<PendingapprovalBean> searchportDtl(PendingapprovalBean objPendingapprovalBean) throws Exception;

}
