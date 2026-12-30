package com.feedertech.operation.dpa.portmsg;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.util.BasicResultBean;

@AuditLoggableType(tableName = "Portnet Message", formCode = "F0113")
public class PortMsgResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<PortMsgBean> lPortMsgBean;
	private PortMsgBean objPortMsgBean;
	private List ldata;
	private String portMsg;

	public List<PortMsgBean> getlPortMsgBean() {
		return lPortMsgBean;
	}

	public void setlPortMsgBean(List<PortMsgBean> lPortMsgBean) {
		this.lPortMsgBean = lPortMsgBean;
	}

	public List getLdata() {
		return ldata;
	}

	public void setLdata(List ldata) {
		this.ldata = ldata;
	}

	public PortMsgBean getObjPortMsgBean() {
		return objPortMsgBean;
	}

	public void setObjPortMsgBean(PortMsgBean objPortMsgBean) {
		this.objPortMsgBean = objPortMsgBean;
	}

	@AuditLoggable(fieldName = "Port Msg Details", displayName = "Port Msg Details")
	public String getPortMsg() {
		return portMsg;
	}

	public void setPortMsg(String portMsg) {
		this.portMsg = portMsg;
	}

}
