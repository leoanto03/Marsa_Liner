package com.feedertech.master.quarterlyReport;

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
public class QuarterlyReportDaoImpl implements QuarterlyReportDao {

	private static final Logger LOGGER = Logger.getLogger(QuarterlyReportDaoImpl.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	private String nullIfEmpty(String s) {
		return (s != null && !s.trim().isEmpty()) ? s : null;
	}

	@Override
	public List<QuarterlyReportBean> getList(QuarterlyReportBean bean) {
		List<QuarterlyReportBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(
				QuarterlyReportQueryUtil.list,
				new BeanPropertyRowMapper<>(QuarterlyReportBean.class)
			);
		} catch (Exception e) {
			LOGGER.error("Error in QuarterlyReport getList()", e);
		}
		return list;
	}

	@Override
	public QuarterlyReportBean insert(QuarterlyReportBean bean) {
		QuarterlyReportBean result = new QuarterlyReportBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String code = jdbcTemplate.queryForObject(QuarterlyReportQueryUtil.edit_code, String.class);
			bean.setQrId(code);

			int rows = jdbcTemplate.update(
				QuarterlyReportQueryUtil.insert,
				bean.getQrId(),
				bean.getSrNumber(),
				bean.getQuarterCode(),
				nullIfEmpty(bean.getReportDate()),
				nullIfEmpty(bean.getOpenDate()),
				nullIfEmpty(bean.getCloseDate()),
				bean.getStatus() != null ? bean.getStatus() : true,
				bean.getRemarks(),
				userDetails.getUserId()
			);

			if (rows > 0) {
				result.setSuccess(true);
				result.setMessage("Saved successfully!");
			} else {
				result.setSuccess(false);
				result.setMessage("Insert failed.");
			}
		} catch (Exception e) {
			LOGGER.error("Error in QuarterlyReport insert()", e);
			result.setSuccess(false);
			result.setMessage("Error during insert.");
		}
		return result;
	}

	@Override
	public QuarterlyReportBean getEdit(String qrId) {
		QuarterlyReportBean bean = null;
		try {
			bean = jdbcTemplate.queryForObject(
				QuarterlyReportQueryUtil.edit,
				new BeanPropertyRowMapper<>(QuarterlyReportBean.class),
				qrId
			);
		} catch (DataAccessException e) {
			LOGGER.error("Error in QuarterlyReport getEdit()", e);
		}
		return bean;
	}

	@Override
	public QuarterlyReportBean update(QuarterlyReportBean bean) {
		QuarterlyReportBean result = new QuarterlyReportBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int rows = jdbcTemplate.update(
				QuarterlyReportQueryUtil.update,
				bean.getSrNumber(),
				bean.getQuarterCode(),
				nullIfEmpty(bean.getReportDate()),
				nullIfEmpty(bean.getOpenDate()),
				nullIfEmpty(bean.getCloseDate()),
				bean.getStatus() != null ? bean.getStatus() : true,
				bean.getRemarks(),
				userDetails.getUserId(),
				bean.getQrId()
			);

			if (rows > 0) {
				result.setSuccess(true);
				result.setMessage("Updated successfully!");
			} else {
				result.setSuccess(false);
				result.setMessage("Update failed.");
			}
		} catch (Exception e) {
			LOGGER.error("Error in QuarterlyReport update()", e);
			result.setSuccess(false);
			result.setMessage("Error during update.");
		}
		return result;
	}

	@Override
	public boolean delete(String qrId) {
		try {
			jdbcTemplate.update(QuarterlyReportQueryUtil.delete, qrId);
			return true;
		} catch (Exception e) {
			LOGGER.error("Error in QuarterlyReport delete()", e);
			return false;
		}
	}
}
