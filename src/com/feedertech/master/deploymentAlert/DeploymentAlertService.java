package com.feedertech.master.deploymentAlert;

import java.util.List;

public interface DeploymentAlertService {

	DeploymentAlertBean getActiveAlert();

	DeploymentAlertBean getCurrent();

	List<DeploymentAlertBean> getHistory();

	int saveAndEnable(DeploymentAlertBean bean, String userId) throws Exception;

	boolean disable(int noticeId, String userId) throws Exception;
}
