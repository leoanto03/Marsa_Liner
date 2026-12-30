package com.feedertech.master.projectdeclaration;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProjectDeclarationServiceImpl implements ProjectDeclarationService {

	@Autowired
	ProjectDeclarationDAO objProjectDeclarationDAO;

	@Override
	public List<ProjectDeclarationBean> getProjectDeclarationList(int limit, int offset) throws Exception {

		return objProjectDeclarationDAO.getProjectDeclarationList(limit, offset);
	}

	@Override
	public boolean addProjectDeclaration(ProjectDeclarationResultBean objProjectDeclarationResultBean, String userId) throws Exception {

		return objProjectDeclarationDAO.addProjectDeclaration(objProjectDeclarationResultBean, userId);
	}

	@Override
	public List getAcctHeadName() {
		// TODO Auto-generated method stub
		return objProjectDeclarationDAO.getAcctHeadName();
	}

	@Override
	public boolean deleteProjectDeclaration(String projectcode) throws Exception {
		// TODO Auto-generated method stub
		return objProjectDeclarationDAO.deleteProjectDeclaration(projectcode);
	}

	@Override
	public ProjectDeclarationBean editProjectDeclaration(String projectcode) throws Exception {
		// TODO Auto-generated method stub
		return objProjectDeclarationDAO.editProjectDeclaration(projectcode);
	}

	@Override
	public boolean updateProjectDeclaration(ProjectDeclarationBean objProjectDeclarationBean, String userId) throws Exception {

		return objProjectDeclarationDAO.updateProjectDeclaration(objProjectDeclarationBean, userId);

	}

}
