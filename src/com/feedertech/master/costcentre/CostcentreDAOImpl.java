package com.feedertech.master.costcentre;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class CostcentreDAOImpl implements CostcentreDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CostcentreDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@SuppressWarnings("deprecation")
	@Override
	public boolean addCostcentre(CostcentreBean objCostcentreBean) throws CustomException {
		int val = 1;
		boolean isSuccess = false;
		try {
			String ccName = objCostcentreBean.getCcName();
			String companyCode = objCostcentreBean.getCompany();
			String typeId = objCostcentreBean.getType();
			String projectId = objCostcentreBean.getProject();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String createdBy = userDetails.getUserId();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			val = jdbcTemplate.update(CostcentreQueryUtil.sAddCostCentre, new Object[] { ccName, companyCode, typeId, projectId, createdBy });
			isSuccess = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCostCentre", e);

		}
		return isSuccess;
	}

	@Override
	public CostcentreResultBean getCompany() {
		CostcentreResultBean resultBean = new CostcentreResultBean();
		List<CostcentreBean> companyList = new ArrayList<CostcentreBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			companyList = jdbcTemplate.query(CostcentreQueryUtil.sCompanyDropDown, new BeanPropertyRowMapper<CostcentreBean>(CostcentreBean.class));
			resultBean.setCompanyList(companyList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public CostcentreResultBean getType() {
		CostcentreResultBean resultBean = new CostcentreResultBean();
		List<CostcentreBean> typeList = new ArrayList<CostcentreBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			typeList = jdbcTemplate.query(CostcentreQueryUtil.sTypeDropDown, new BeanPropertyRowMapper<CostcentreBean>(CostcentreBean.class));
			resultBean.setTypeList(typeList);
			resultBean.setMessage("success");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getType", e);
		}
		return resultBean;
	}

	@Override
	public CostcentreResultBean getProject() {
		CostcentreResultBean resultBean = new CostcentreResultBean();
		List<CostcentreBean> projectList = new ArrayList<CostcentreBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			projectList = jdbcTemplate.query(CostcentreQueryUtil.sProjectDropDown, new BeanPropertyRowMapper<CostcentreBean>(CostcentreBean.class));
			resultBean.setProjectList(projectList);
			resultBean.setMessage("success");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getProject", e);
		}
		return resultBean;
	}

	@Override
	public List<CostcentreBean> getCostCentreList(int limit, int offset) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<CostcentreBean> lCostcentreBean = jdbcTemplate.query(CostcentreQueryUtil.sGetCostCentreValues, new BeanPropertyRowMapper<CostcentreBean>(CostcentreBean.class));
			return lCostcentreBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

}
