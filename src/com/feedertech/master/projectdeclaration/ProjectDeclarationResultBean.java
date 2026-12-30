package com.feedertech.master.projectdeclaration;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class ProjectDeclarationResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<ProjectDeclarationBean> lProjectDeclarationBean;

	private ProjectDeclarationBean projectdeclarationBean;

	public ProjectDeclarationBean getProjectdeclarationBean() {
		return projectdeclarationBean;
	}

	public void setProjectdeclarationBean(ProjectDeclarationBean projectdeclarationBean) {
		this.projectdeclarationBean = projectdeclarationBean;
	}

	public List<ProjectDeclarationBean> getlProjectDeclarationBean() {
		return lProjectDeclarationBean;
	}

	public void setlProjectDeclarationBean(List<ProjectDeclarationBean> lProjectDeclarationBean) {
		this.lProjectDeclarationBean = lProjectDeclarationBean;
	}

}
