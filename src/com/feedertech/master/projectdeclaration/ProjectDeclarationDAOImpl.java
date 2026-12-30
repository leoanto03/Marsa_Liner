package com.feedertech.master.projectdeclaration;

import java.sql.Types;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.Asset.AssetMasterMsgUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class ProjectDeclarationDAOImpl implements ProjectDeclarationDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ProjectDeclarationDAOImpl.class);

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@SuppressWarnings("deprecation")
	// Populate Grid
	@Override
	public List<ProjectDeclarationBean> getProjectDeclarationList(int limit, int offset) throws CustomException {
		List<ProjectDeclarationBean> lProjectDeclarationBean = new ArrayList<ProjectDeclarationBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProjectDeclarationQueryUtil.sViewProject);
			for (Map row : rows) {
				ProjectDeclarationBean objProjectDeclarationBean = new ProjectDeclarationBean();
				objProjectDeclarationBean.setProjectcode((String) row.get("projectcode"));
				objProjectDeclarationBean.setProjectname((String) row.get("projectname"));
				objProjectDeclarationBean.setAcctheadname((String) row.get("acctheadname"));
				objProjectDeclarationBean.setAcctheadcode((String) row.get("acctheadcode"));
				lProjectDeclarationBean.add(objProjectDeclarationBean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCompanyDetailsList", e);
			throw new CustomException(AssetMasterMsgUtil.ERROR_GET);
		}
		return lProjectDeclarationBean;
	}

	// Asset Add
	@Override
	public boolean addProjectDeclaration(ProjectDeclarationResultBean objProjectDeclarationResultBean, String userId) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAdded = false;
		String customerCode = null;
		String projectCode = "";
		ProjectDeclarationBean projectDeclaration = new ProjectDeclarationBean();
		try {

			String projectname = objProjectDeclarationResultBean.getProjectdeclarationBean().getProjectname().toUpperCase();
			String objective = objProjectDeclarationResultBean.getProjectdeclarationBean().getObjective().toUpperCase();
			String projectcoordination = objProjectDeclarationResultBean.getProjectdeclarationBean().getProjectcoordination().toUpperCase();
			String acctheadcode = objProjectDeclarationResultBean.getProjectdeclarationBean().getAcctheadcode().toUpperCase();
			NamedParameterJdbcTemplate namedjdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
			SimpleJdbcInsert jtemplate1 = new SimpleJdbcInsert(dataSource);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			projectCode = jdbcTemplate.queryForObject(ProjectDeclarationQueryUtil.PROJECT_CODE, String.class);
			projectDeclaration.setProjectname(projectname);
			projectDeclaration.setObjective(objective);
			projectDeclaration.setProjectcoordination(projectcoordination);
			projectDeclaration.setAcctheadcode(acctheadcode);
			Map parameters = new HashMap();
			parameters.put("projectCode", projectCode);
			parameters.put("projectname", projectname);
			parameters.put("objective", objective);
			parameters.put("projectcoordination", projectcoordination);
			parameters.put("acctheadcode", acctheadcode);
			namedjdbcTemplate.update(ProjectDeclarationQueryUtil.sAddProjectDeclaration, parameters);
			UserLog userLog = userlogDao.userLogForInsert(projectDeclaration, projectCode, userDetails.getUserId());
			auditLogDao.auditLogForInsert(projectDeclaration, userLog, null);
			isAdded = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCompanyDetails", e);
			throw new CustomException(AssetMasterMsgUtil.ERROR_ADD);
		}
		return isAdded;
	}

	// Fetching AcctHeadName DropDown

	@Override
	public List getAcctHeadName() {
		List lProjectDeclarationBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ProjectDeclarationQueryUtil.sAcctHeadName);
			for (Map row : rows) {
				ProjectDeclarationBean bean = new ProjectDeclarationBean();
				bean.setAcctheadcode((String) row.get("acctheadcode"));
				bean.setAcctheadname((String) row.get("acctheadname"));
				lProjectDeclarationBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVessel", e);
		}
		return lProjectDeclarationBean;
	}

	// Asset Delete
	@Override
	public boolean deleteProjectDeclaration(String projectcode) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int val = 1;
		boolean isDeleted = false;
		try {
			ProjectDeclarationBean oldProjectDeclarationBean =  editProjectDeclaration(projectcode);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			val = jdbcTemplate.update(ProjectDeclarationQueryUtil.sDeleteProjectDeclaration, projectcode);
			UserLog userLog = userlogDao.userLogForDelete(oldProjectDeclarationBean, projectcode, userDetails.getUserId());
			auditLogDao.auditLogForDelete(oldProjectDeclarationBean, userLog, null);
			isDeleted = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in deleteCompanyDetail", e);
			throw new CustomException(AssetMasterMsgUtil.ERROR_DELETE);
		}
		return isDeleted;
	}

	// Asset Edit
	@Override
	public ProjectDeclarationBean editProjectDeclaration(String projectcode) throws CustomException {
		ProjectDeclarationBean objProjectDeclarationBean = new ProjectDeclarationBean();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { projectcode };
			Map row = jdbcTemplate.queryForMap(ProjectDeclarationQueryUtil.sEditProjectDeclaration, params, types);
			objProjectDeclarationBean.setProjectcode((String) row.get("projectcode"));
			objProjectDeclarationBean.setProjectname((String) row.get("projectname"));
			objProjectDeclarationBean.setObjective((String) row.get("objective"));
			objProjectDeclarationBean.setProjectcoordination((String) row.get("projectcoordination"));
			objProjectDeclarationBean.setAcctheadcode((String) row.get("acctheadcode"));
			objProjectDeclarationBean.setEdit(true);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in editCompanyDetails", e);
			throw new CustomException(AssetMasterMsgUtil.ERROR_EDIT);
		}
		return objProjectDeclarationBean;
	}

	// Asset Update
	@Override
	public boolean updateProjectDeclaration(ProjectDeclarationBean objProjectDeclarationBean, String userId) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isAdded = false;
		int i = 1;
		try {
			
			String projectcode = objProjectDeclarationBean.getProjectcode().toUpperCase();
			String projectname = objProjectDeclarationBean.getProjectname().toUpperCase();
			String objective = objProjectDeclarationBean.getObjective().toUpperCase();
			String projectcoordination = objProjectDeclarationBean.getProjectcoordination().toUpperCase();
			String acctheadcode = objProjectDeclarationBean.getAcctheadcode().toUpperCase();
			NamedParameterJdbcTemplate namedjdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			ProjectDeclarationBean oldProjectDeclarationBean =  editProjectDeclaration(projectcode);
			Map parameters = new HashMap();
			parameters.put("projectcode", projectcode);
			parameters.put("projectname", projectname);
			parameters.put("objective", objective);
			parameters.put("projectcoordination", projectcoordination);
			parameters.put("acctheadcode", acctheadcode);
			namedjdbcTemplate.update(ProjectDeclarationQueryUtil.sUpdateProjectDeclaration, parameters);
			UserLog userLog = userlogDao.userLogForUpdate(oldProjectDeclarationBean, objProjectDeclarationBean, projectcode, userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldProjectDeclarationBean, objProjectDeclarationBean, userLog, null);
			isAdded = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in updateCompanyDetail", e);
			throw new CustomException(AssetMasterMsgUtil.ERROR_UPDATE);
		}
		return isAdded;
	}

}
