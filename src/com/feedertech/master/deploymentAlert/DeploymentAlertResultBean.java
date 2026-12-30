package com.feedertech.master.deploymentAlert;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class DeploymentAlertResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	/** The single alert relevant to the caller (currently-visible one for the poller,
	 *  or the latest active one for the admin screen). */
	private DeploymentAlertBean alert;

	/** Recent notices, newest first -- history table on the admin screen. */
	private List<DeploymentAlertBean> alertList;

	public DeploymentAlertBean getAlert() {
		return alert;
	}

	public void setAlert(DeploymentAlertBean alert) {
		this.alert = alert;
	}

	public List<DeploymentAlertBean> getAlertList() {
		return alertList;
	}

	public void setAlertList(List<DeploymentAlertBean> alertList) {
		this.alertList = alertList;
	}
}
