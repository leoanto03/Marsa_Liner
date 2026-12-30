package com.feedertech.master.riskType;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.master.user.UserDetail;

@Repository
@Transactional
public class RiskTypeDAOImpl implements RiskTypeDAO {

	private static final Logger LOGGER = Logger.getLogger(RiskTypeDAOImpl.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<RiskTypeBean> getList() {
		List<RiskTypeBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(
				RiskTypeQueryUtil.list,
				new BeanPropertyRowMapper<>(RiskTypeBean.class)
			);
		} catch (Exception e) {
			LOGGER.error("Error in getList()", e);
		}
		return list;
	}

	@Override
	public RiskTypeBean insert(RiskTypeBean bean) {
		RiskTypeBean result = new RiskTypeBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int count = jdbcTemplate.queryForObject(
				RiskTypeQueryUtil.CHECK_DUPLICATE_NAME,
				Integer.class,
				bean.getRiskTypeName()
			);
			if (count > 0) {
				result.setIsSuccess(false);
				result.setMessage("Risk Type Name already exists!");
				return result;
			}

			String code = jdbcTemplate.queryForObject(
				RiskTypeQueryUtil.edit_code,
				String.class
			);
			bean.setRiskTypeCode(code);

			int rows = jdbcTemplate.update(
				RiskTypeQueryUtil.insert,
				bean.getRiskTypeCode(),
				bean.getRiskTypeName(),
				bean.getStatus() != null ? bean.getStatus() : true,
				userDetails.getUserId()
			);

			if (rows > 0) {
				result.setIsSuccess(true);
				result.setMessage("Inserted Successfully!");
			} else {
				result.setIsSuccess(false);
				result.setMessage("Insert Failed!");
			}
		} catch (Exception e) {
			LOGGER.error("Error in insert()", e);
			result.setIsSuccess(false);
			result.setMessage("Error during insert");
		}
		return result;
	}

	@Override
	public RiskTypeBean getEdit(String id) {
		RiskTypeBean bean = null;
		try {
			bean = jdbcTemplate.queryForObject(
				RiskTypeQueryUtil.edit,
				new BeanPropertyRowMapper<>(RiskTypeBean.class),
				id
			);
		} catch (DataAccessException e) {
			LOGGER.error("Error in getEdit()", e);
		}
		return bean;
	}

	@Override
	public RiskTypeBean update(RiskTypeBean bean) {
		RiskTypeBean result = new RiskTypeBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int count = jdbcTemplate.queryForObject(
				RiskTypeQueryUtil.CHECK_DUPLICATE_NAME_EXCLUDE_ID,
				Integer.class,
				bean.getRiskTypeName(),
				bean.getRiskTypeCode()
			);
			if (count > 0) {
				result.setIsSuccess(false);
				result.setMessage("Risk Type Name already exists!");
				return result;
			}

			int rows = jdbcTemplate.update(
				RiskTypeQueryUtil.update,
				bean.getRiskTypeName(),
				bean.getStatus() != null ? bean.getStatus() : true,
				userDetails.getUserId(),
				bean.getRiskTypeCode()
			);

			if (rows > 0) {
				result.setIsSuccess(true);
				result.setMessage("Updated Successfully!");
			} else {
				result.setIsSuccess(false);
				result.setMessage("Update Failed!");
			}
		} catch (Exception e) {
			LOGGER.error("Error in update()", e);
			result.setIsSuccess(false);
			result.setMessage("Error during update");
		}
		return result;
	}

	@Override
	public boolean delete(String id) {
		try {
			jdbcTemplate.update(RiskTypeQueryUtil.delete, id);
			return true;
		} catch (Exception e) {
			LOGGER.error("Error in delete()", e);
			return false;
		}
	}
}
