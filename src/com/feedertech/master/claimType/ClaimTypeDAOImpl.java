package com.feedertech.master.claimType;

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
public class ClaimTypeDAOImpl implements ClaimTypeDAO {

	private static final Logger LOGGER = Logger.getLogger(ClaimTypeDAOImpl.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<ClaimTypeBean> getList() {
		List<ClaimTypeBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(
				ClaimTypeQueryUtil.list,
				new BeanPropertyRowMapper<>(ClaimTypeBean.class)
			);
		} catch (Exception e) {
			LOGGER.error("Error in getList()", e);
		}
		return list;
	}

	@Override
	public ClaimTypeBean insert(ClaimTypeBean bean) {
		ClaimTypeBean result = new ClaimTypeBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int count = jdbcTemplate.queryForObject(
				ClaimTypeQueryUtil.CHECK_DUPLICATE_NAME,
				Integer.class,
				bean.getClaimTypeName()
			);
			if (count > 0) {
				result.setIsSuccess(false);
				result.setMessage("Claim Type Name already exists!");
				return result;
			}

			String code = jdbcTemplate.queryForObject(
				ClaimTypeQueryUtil.edit_code,
				String.class
			);
			bean.setClaimTypeCode(code);

			int rows = jdbcTemplate.update(
				ClaimTypeQueryUtil.insert,
				bean.getClaimTypeCode(),
				bean.getClaimTypeName(),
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
	public ClaimTypeBean getEdit(String id) {
		ClaimTypeBean bean = null;
		try {
			bean = jdbcTemplate.queryForObject(
				ClaimTypeQueryUtil.edit,
				new BeanPropertyRowMapper<>(ClaimTypeBean.class),
				id
			);
		} catch (DataAccessException e) {
			LOGGER.error("Error in getEdit()", e);
		}
		return bean;
	}

	@Override
	public ClaimTypeBean update(ClaimTypeBean bean) {
		ClaimTypeBean result = new ClaimTypeBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int count = jdbcTemplate.queryForObject(
				ClaimTypeQueryUtil.CHECK_DUPLICATE_NAME_EXCLUDE_ID,
				Integer.class,
				bean.getClaimTypeName(),
				bean.getClaimTypeCode()
			);
			if (count > 0) {
				result.setIsSuccess(false);
				result.setMessage("Claim Type Name already exists!");
				return result;
			}

			int rows = jdbcTemplate.update(
				ClaimTypeQueryUtil.update,
				bean.getClaimTypeName(),
				bean.getStatus() != null ? bean.getStatus() : true,
				userDetails.getUserId(),
				bean.getClaimTypeCode()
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
			jdbcTemplate.update(ClaimTypeQueryUtil.delete, id);
			return true;
		} catch (Exception e) {
			LOGGER.error("Error in delete()", e);
			return false;
		}
	}
}
