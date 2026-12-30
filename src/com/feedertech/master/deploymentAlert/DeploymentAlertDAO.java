package com.feedertech.master.deploymentAlert;

import java.util.List;

public interface DeploymentAlertDAO {

	/** The notice to show right now (active and inside its window), or null. */
	DeploymentAlertBean getActiveAlert();

	/** The latest enabled notice for the admin screen, or null. */
	DeploymentAlertBean getCurrent();

	/** Recent notices, newest first. */
	List<DeploymentAlertBean> getHistory();

	/** Retire any open notice and enable this one; returns the new notice id. */
	int saveAndEnable(DeploymentAlertBean bean, String userId) throws Exception;

	/** Turn one notice off. */
	boolean disable(int noticeId, String userId) throws Exception;
}
