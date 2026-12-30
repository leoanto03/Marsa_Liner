package com.feedertech.master.partyLiable;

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
public class PartyLiableDAOImpl implements PartyLiableDAO {

	private static final Logger LOGGER = Logger.getLogger(PartyLiableDAOImpl.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<PartyLiableBean> getList() {
		List<PartyLiableBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(
				PartyLiableQueryUtil.list,
				new BeanPropertyRowMapper<>(PartyLiableBean.class)
			);
		} catch (Exception e) {
			LOGGER.error("Error in getList()", e);
		}
		return list;
	}

	@Override
	public List<SelectivityBean> getDropdown() {
		List<SelectivityBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(
				PartyLiableQueryUtil.DROPDOWN,
				new BeanPropertyRowMapper<>(SelectivityBean.class)
			);
		} catch (Exception e) {
			LOGGER.error("Error in getDropdown()", e);
		}
		return list;
	}

	@Override
	public PartyLiableBean insert(PartyLiableBean bean) {
		PartyLiableBean result = new PartyLiableBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int count = jdbcTemplate.queryForObject(
				PartyLiableQueryUtil.CHECK_DUPLICATE_NAME,
				Integer.class,
				bean.getPartyLiableName()
			);
			if (count > 0) {
				result.setIsSuccess(false);
				result.setMessage("Party Liable Name already exists!");
				return result;
			}

			String code = jdbcTemplate.queryForObject(
				PartyLiableQueryUtil.edit_code,
				String.class
			);
			bean.setPartyLiableCode(code);

			int rows = jdbcTemplate.update(
				PartyLiableQueryUtil.insert,
				bean.getPartyLiableCode(),
				bean.getPartyLiableName(),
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
	public PartyLiableBean getEdit(String id) {
		PartyLiableBean bean = null;
		try {
			bean = jdbcTemplate.queryForObject(
				PartyLiableQueryUtil.edit,
				new BeanPropertyRowMapper<>(PartyLiableBean.class),
				id
			);
		} catch (DataAccessException e) {
			LOGGER.error("Error in getEdit()", e);
		}
		return bean;
	}

	@Override
	public PartyLiableBean update(PartyLiableBean bean) {
		PartyLiableBean result = new PartyLiableBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int count = jdbcTemplate.queryForObject(
				PartyLiableQueryUtil.CHECK_DUPLICATE_NAME_EXCLUDE_ID,
				Integer.class,
				bean.getPartyLiableName(),
				bean.getPartyLiableCode()
			);
			if (count > 0) {
				result.setIsSuccess(false);
				result.setMessage("Party Liable Name already exists!");
				return result;
			}

			int rows = jdbcTemplate.update(
				PartyLiableQueryUtil.update,
				bean.getPartyLiableName(),
				bean.getStatus() != null ? bean.getStatus() : true,
				userDetails.getUserId(),
				bean.getPartyLiableCode()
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
			jdbcTemplate.update(PartyLiableQueryUtil.delete, id);
			return true;
		} catch (Exception e) {
			LOGGER.error("Error in delete()", e);
			return false;
		}
	}
}
