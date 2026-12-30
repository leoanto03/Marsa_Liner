package com.feedertech.master.projectdeclaration;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface ProjectDeclarationDAO {

	public List<ProjectDeclarationBean> getProjectDeclarationList(int limit, int offset) throws CustomException;

	public boolean addProjectDeclaration(ProjectDeclarationResultBean objProjectDeclarationResultBean, String userId) throws CustomException;

	public List getAcctHeadName();

	public boolean deleteProjectDeclaration(String projectcode) throws CustomException;

	public ProjectDeclarationBean editProjectDeclaration(String projectcode) throws CustomException;

	public boolean updateProjectDeclaration(ProjectDeclarationBean objProjectDeclarationBean, String userId) throws CustomException;

}
