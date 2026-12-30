package com.feedertech.master.vesselInsuranceValues;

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

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;

@Repository
@Transactional
public class VesselInsuranceValuesDAOImpl implements VesselInsuranceValuesDAO {

	private static final Logger LOGGER = Logger.getLogger(VesselInsuranceValuesDAOImpl.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<VesselInsuranceValuesBean> getList() {
		List<VesselInsuranceValuesBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(
				VesselInsuranceValuesQueryUtil.list,
				new BeanPropertyRowMapper<>(VesselInsuranceValuesBean.class)
			);
		} catch (Exception e) {
			LOGGER.error("Error in getList()", e);
		}
		return list;
	}

	@Override
	public VesselInsuranceValuesBean insert(VesselInsuranceValuesBean bean) {
		VesselInsuranceValuesBean result = new VesselInsuranceValuesBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int count = jdbcTemplate.queryForObject(
				VesselInsuranceValuesQueryUtil.CHECK_DUPLICATE_VESSEL,
				Integer.class,
				bean.getVesselCode()
			);
			if (count > 0) {
				result.setIsSuccess(false);
				result.setMessage("Vessel already has insurance values registered.");
				return result;
			}

			String code = jdbcTemplate.queryForObject(
				VesselInsuranceValuesQueryUtil.edit_code, String.class);
			bean.setVivCode(code);

			int rows = jdbcTemplate.update(
				VesselInsuranceValuesQueryUtil.insert,
				bean.getVivCode(),
				bean.getVesselCode(),
				bean.getTiv(),
				bean.getHnmValue(),
				bean.getIvValue(),
				bean.getLohValue(),
				bean.getLohPerDay(),
				bean.getLohDaysCovered() != null ? bean.getLohDaysCovered() : 180,
				bean.getLohDeductibleDays() != null ? bean.getLohDeductibleDays() : 3,
				bean.getStatus() != null ? bean.getStatus() : true,
				userDetails.getUserId()
			);

			if (rows > 0) {
				result.setIsSuccess(true);
				result.setMessage("Saved successfully!");
			} else {
				result.setIsSuccess(false);
				result.setMessage("Insert failed.");
			}
		} catch (Exception e) {
			LOGGER.error("Error in insert()", e);
			result.setIsSuccess(false);
			result.setMessage("Error during insert.");
		}
		return result;
	}

	@Override
	public VesselInsuranceValuesBean getEdit(String id) {
		VesselInsuranceValuesBean bean = null;
		try {
			bean = jdbcTemplate.queryForObject(
				VesselInsuranceValuesQueryUtil.edit,
				new BeanPropertyRowMapper<>(VesselInsuranceValuesBean.class),
				id
			);
		} catch (DataAccessException e) {
			LOGGER.error("Error in getEdit()", e);
		}
		return bean;
	}

	@Override
	public VesselInsuranceValuesBean update(VesselInsuranceValuesBean bean) {
		VesselInsuranceValuesBean result = new VesselInsuranceValuesBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int count = jdbcTemplate.queryForObject(
				VesselInsuranceValuesQueryUtil.CHECK_DUPLICATE_VESSEL_EXCLUDE,
				Integer.class,
				bean.getVesselCode(),
				bean.getVivCode()
			);
			if (count > 0) {
				result.setIsSuccess(false);
				result.setMessage("Another row already exists for that vessel.");
				return result;
			}

			int rows = jdbcTemplate.update(
				VesselInsuranceValuesQueryUtil.update,
				bean.getVesselCode(),
				bean.getTiv(),
				bean.getHnmValue(),
				bean.getIvValue(),
				bean.getLohValue(),
				bean.getLohPerDay(),
				bean.getLohDaysCovered() != null ? bean.getLohDaysCovered() : 180,
				bean.getLohDeductibleDays() != null ? bean.getLohDeductibleDays() : 3,
				bean.getStatus() != null ? bean.getStatus() : true,
				userDetails.getUserId(),
				bean.getVivCode()
			);

			if (rows > 0) {
				result.setIsSuccess(true);
				result.setMessage("Updated successfully!");
			} else {
				result.setIsSuccess(false);
				result.setMessage("Update failed.");
			}
		} catch (Exception e) {
			LOGGER.error("Error in update()", e);
			result.setIsSuccess(false);
			result.setMessage("Error during update.");
		}
		return result;
	}

	@Override
	public boolean delete(String id) {
		try {
			jdbcTemplate.update(VesselInsuranceValuesQueryUtil.delete, id);
			return true;
		} catch (Exception e) {
			LOGGER.error("Error in delete()", e);
			return false;
		}
	}

	@Override
	public List<SelectivityBean> getVesselDropdown() {
		List<SelectivityBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(
				VesselInsuranceValuesQueryUtil.VESSEL_DROPDOWN,
				new BeanPropertyRowMapper<>(SelectivityBean.class)
			);
		} catch (Exception e) {
			LOGGER.error("Error in getVesselDropdown()", e);
		}
		return list;
	}

	@Override
	public VesselInsuranceValuesBean getByVesselCode(String vesselCode) {
		try {
			return jdbcTemplate.queryForObject(
				VesselInsuranceValuesQueryUtil.GET_BY_VESSEL,
				new BeanPropertyRowMapper<>(VesselInsuranceValuesBean.class),
				vesselCode
			);
		} catch (DataAccessException e) {
			return null;
		}
	}
}
