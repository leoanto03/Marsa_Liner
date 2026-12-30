package com.feedertech.operation.dpa.portnet;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.util.BasicResultBean;

@AuditLoggableType(tableName = "Portnet Upload", formCode = "F0112")
public class PortNetResultBean extends BasicResultBean implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<PortNetBean> lPortNetBean;

	private String portNetData;

	public List<PortNetBean> getlPortNetBean() {
		return lPortNetBean;
	}

	public void setlPortNetBean(List<PortNetBean> lPortNetBean) {
		this.lPortNetBean = lPortNetBean;
	}

	@AuditLoggable(fieldName = "PortNetDetail", displayName = "PortNetDetail")
	public String getPortNetData() {
		return portNetData;
	}

	public void setPortNetData(String portNetData) {
		this.portNetData = portNetData;
	}

}
