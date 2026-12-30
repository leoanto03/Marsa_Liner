package com.feedertech.master.deploymentAlert;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeploymentAlertServiceImpl implements DeploymentAlertService {

	@Autowired
	private DeploymentAlertDAO deploymentAlertDAO;

	@Override
	public DeploymentAlertBean getActiveAlert() {
		return deploymentAlertDAO.getActiveAlert();
	}

	@Override
	public DeploymentAlertBean getCurrent() {
		return deploymentAlertDAO.getCurrent();
	}

	@Override
	public List<DeploymentAlertBean> getHistory() {
		return deploymentAlertDAO.getHistory();
	}

	@Override
	public int saveAndEnable(DeploymentAlertBean bean, String userId) throws Exception {
		return deploymentAlertDAO.saveAndEnable(bean, userId);
	}

	@Override
	public boolean disable(int noticeId, String userId) throws Exception {
		return deploymentAlertDAO.disable(noticeId, userId);
	}
}
