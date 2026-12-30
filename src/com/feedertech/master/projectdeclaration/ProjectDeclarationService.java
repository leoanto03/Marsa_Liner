package com.feedertech.master.projectdeclaration;

import java.util.List;

public interface ProjectDeclarationService {

	public List<ProjectDeclarationBean> getProjectDeclarationList(int limit, int offset) throws Exception;

	public boolean addProjectDeclaration(ProjectDeclarationResultBean objProjectDeclarationResultBean, String userId) throws Exception;

	public List getAcctHeadName();

	boolean deleteProjectDeclaration(String projectcode) throws Exception;

	public ProjectDeclarationBean editProjectDeclaration(String projectcode) throws Exception;

	public boolean updateProjectDeclaration(ProjectDeclarationBean objProjectDeclarationBean, String userId) throws Exception;
}
