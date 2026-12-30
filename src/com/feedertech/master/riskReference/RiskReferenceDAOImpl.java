package com.feedertech.master.riskReference;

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
public class RiskReferenceDAOImpl implements RiskReferenceDAO {

	private static final Logger LOGGER = Logger.getLogger(RiskReferenceDAOImpl.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<RiskReferenceBean> getList() {
		List<RiskReferenceBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(
				RiskReferenceQueryUtil.list,
				new BeanPropertyRowMapper<>(RiskReferenceBean.class)
			);
		} catch (Exception e) {
			LOGGER.error("Error in getList()", e);
		}
		return list;
	}

	@Override
	public RiskReferenceBean insert(RiskReferenceBean bean) {
		RiskReferenceBean result = new RiskReferenceBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int count = jdbcTemplate.queryForObject(
				RiskReferenceQueryUtil.CHECK_DUPLICATE_NAME,
				Integer.class,
				bean.getRiskReferenceName()
			);
			if (count > 0) {
				result.setIsSuccess(false);
				result.setMessage("Risk Reference Name already exists!");
				return result;
			}

			String code = jdbcTemplate.queryForObject(
				RiskReferenceQueryUtil.edit_code,
				String.class
			);
			bean.setRiskReferenceCode(code);

			int rows = jdbcTemplate.update(
				RiskReferenceQueryUtil.insert,
				bean.getRiskReferenceCode(),
				bean.getRiskReferenceName(),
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
	public RiskReferenceBean getEdit(String id) {
		RiskReferenceBean bean = null;
		try {
			bean = jdbcTemplate.queryForObject(
				RiskReferenceQueryUtil.edit,
				new BeanPropertyRowMapper<>(RiskReferenceBean.class),
				id
			);
		} catch (DataAccessException e) {
			LOGGER.error("Error in getEdit()", e);
		}
		return bean;
	}

	@Override
	public RiskReferenceBean update(RiskReferenceBean bean) {
		RiskReferenceBean result = new RiskReferenceBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int count = jdbcTemplate.queryForObject(
				RiskReferenceQueryUtil.CHECK_DUPLICATE_NAME_EXCLUDE_ID,
				Integer.class,
				bean.getRiskReferenceName(),
				bean.getRiskReferenceCode()
			);
			if (count > 0) {
				result.setIsSuccess(false);
				result.setMessage("Risk Reference Name already exists!");
				return result;
			}

			int rows = jdbcTemplate.update(
				RiskReferenceQueryUtil.update,
				bean.getRiskReferenceName(),
				bean.getStatus() != null ? bean.getStatus() : true,
				userDetails.getUserId(),
				bean.getRiskReferenceCode()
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
			jdbcTemplate.update(RiskReferenceQueryUtil.delete, id);
			return true;
		} catch (Exception e) {
			LOGGER.error("Error in delete()", e);
			return false;
		}
	}
}
