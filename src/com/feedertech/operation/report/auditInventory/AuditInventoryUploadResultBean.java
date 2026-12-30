package com.feedertech.operation.report.auditInventory;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class AuditInventoryUploadResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<AuditInventoryUploadBean> lAuditInventoryUploadBean;
	
	private List<AuditInventoryContBean> lAuditInventoryContBean;

	public List<AuditInventoryUploadBean> getlAuditInventoryUploadBean() {
		return lAuditInventoryUploadBean;
	}

	public void setlAuditInventoryUploadBean(List<AuditInventoryUploadBean> lAuditInventoryUploadBean) {
		this.lAuditInventoryUploadBean = lAuditInventoryUploadBean;
	}

	public List<AuditInventoryContBean> getlAuditInventoryContBean() {
		return lAuditInventoryContBean;
	}

	public void setlAuditInventoryContBean(List<AuditInventoryContBean> lAuditInventoryContBean) {
		this.lAuditInventoryContBean = lAuditInventoryContBean;
	}

}
