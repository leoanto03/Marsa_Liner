package com.feedertech.master.insuranceComparison;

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
public class InsuranceComparisonDAOImpl implements InsuranceComparisonDAO {

	private static final Logger LOGGER = Logger.getLogger(InsuranceComparisonDAOImpl.class);

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public List<InsuranceComparisonBean> getList() {
		List<InsuranceComparisonBean> list = new ArrayList<>();
		try {
			list = jdbcTemplate.query(
				InsuranceComparisonQueryUtil.list,
				new BeanPropertyRowMapper<>(InsuranceComparisonBean.class)
			);
		} catch (Exception e) {
			LOGGER.error("Error in getList()", e);
		}
		return list;
	}

	@Override
	public InsuranceComparisonBean insert(InsuranceComparisonBean bean) {
		InsuranceComparisonBean result = new InsuranceComparisonBean();
		UserDetail user = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String code = jdbcTemplate.queryForObject(InsuranceComparisonQueryUtil.edit_code, String.class);
			bean.setComparisonId(code);

			jdbcTemplate.update(InsuranceComparisonQueryUtil.insert_hdr,
				bean.getComparisonId(), bean.getComparisonName(), bean.getComparisonDate(),
				bean.getLeftBroker(), bean.getLeftInsuranceCompany(), bean.getLeftUnderwriter(),
				bool(bean.getLeftIsDirectUnderwriter()),
				bean.getLeftHnmRate(), bean.getLeftIvRate(), bean.getLeftLohRate(), bean.getLeftNcbPct(),
				bean.getLeftAddlDisc1(), bean.getLeftAddlDisc2(), bean.getLeftAddlDisc3(),
				bean.getLeftLohDays(), bean.getLeftLohDeductibleDays(), bean.getLeftWarranties(),
				bean.getRightBroker(), bean.getRightInsuranceCompany(), bean.getRightUnderwriter(),
				bool(bean.getRightIsDirectUnderwriter()),
				bean.getRightHnmRate(), bean.getRightIvRate(), bean.getRightLohRate(), bean.getRightNcbPct(),
				bean.getRightAddlDisc1(), bean.getRightAddlDisc2(), bean.getRightAddlDisc3(),
				bean.getRightLohDays(), bean.getRightLohDeductibleDays(), bean.getRightWarranties(),
				bool(bean.getRiskEnabled()), bean.getRiskName(),
				bean.getRiskLeftHnmRate(), bean.getRiskRightHnmRate(),
				user.getUserId()
			);

			saveDetailRows(bean);

			result.setIsSuccess(true);
			result.setMessage("Saved successfully!");
			result.setComparisonId(code);
		} catch (Exception e) {
			LOGGER.error("Error in insert()", e);
			result.setIsSuccess(false);
			result.setMessage("Error during insert.");
		}
		return result;
	}

	@Override
	public InsuranceComparisonBean getEdit(String id) {
		InsuranceComparisonBean bean = null;
		try {
			bean = jdbcTemplate.queryForObject(
				InsuranceComparisonQueryUtil.edit_hdr,
				new BeanPropertyRowMapper<>(InsuranceComparisonBean.class),
				id
			);
			if (bean != null) {
				List<InsuranceComparisonVesselBean> vessels = jdbcTemplate.query(
					InsuranceComparisonQueryUtil.list_vessels,
					new BeanPropertyRowMapper<>(InsuranceComparisonVesselBean.class),
					id
				);
				List<InsuranceComparisonRiskBean> risks = jdbcTemplate.query(
					InsuranceComparisonQueryUtil.list_risks,
					new BeanPropertyRowMapper<>(InsuranceComparisonRiskBean.class),
					id
				);
				bean.setVessels(vessels);
				bean.setRiskVessels(risks);
			}
		} catch (DataAccessException e) {
			LOGGER.error("Error in getEdit()", e);
		}
		return bean;
	}

	@Override
	public InsuranceComparisonBean update(InsuranceComparisonBean bean) {
		InsuranceComparisonBean result = new InsuranceComparisonBean();
		UserDetail user = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			jdbcTemplate.update(InsuranceComparisonQueryUtil.update_hdr,
				bean.getComparisonName(), bean.getComparisonDate(),
				bean.getLeftBroker(), bean.getLeftInsuranceCompany(), bean.getLeftUnderwriter(),
				bool(bean.getLeftIsDirectUnderwriter()),
				bean.getLeftHnmRate(), bean.getLeftIvRate(), bean.getLeftLohRate(), bean.getLeftNcbPct(),
				bean.getLeftAddlDisc1(), bean.getLeftAddlDisc2(), bean.getLeftAddlDisc3(),
				bean.getLeftLohDays(), bean.getLeftLohDeductibleDays(), bean.getLeftWarranties(),
				bean.getRightBroker(), bean.getRightInsuranceCompany(), bean.getRightUnderwriter(),
				bool(bean.getRightIsDirectUnderwriter()),
				bean.getRightHnmRate(), bean.getRightIvRate(), bean.getRightLohRate(), bean.getRightNcbPct(),
				bean.getRightAddlDisc1(), bean.getRightAddlDisc2(), bean.getRightAddlDisc3(),
				bean.getRightLohDays(), bean.getRightLohDeductibleDays(), bean.getRightWarranties(),
				bool(bean.getRiskEnabled()), bean.getRiskName(),
				bean.getRiskLeftHnmRate(), bean.getRiskRightHnmRate(),
				user.getUserId(),
				bean.getComparisonId()
			);

			// Replace detail rows (simpler than diff-merge for an analytical screen).
			jdbcTemplate.update(InsuranceComparisonQueryUtil.delete_vessels_all, bean.getComparisonId());
			jdbcTemplate.update(InsuranceComparisonQueryUtil.delete_risks_all,   bean.getComparisonId());
			saveDetailRows(bean);

			result.setIsSuccess(true);
			result.setMessage("Updated successfully!");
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
			jdbcTemplate.update(InsuranceComparisonQueryUtil.delete_vessels_all, id);
			jdbcTemplate.update(InsuranceComparisonQueryUtil.delete_risks_all,   id);
			jdbcTemplate.update(InsuranceComparisonQueryUtil.delete_hdr,         id);
			return true;
		} catch (Exception e) {
			LOGGER.error("Error in delete()", e);
			return false;
		}
	}

	@Override
	public List<SelectivityBean> getVendorDropdown() {
		try {
			return jdbcTemplate.query(
				InsuranceComparisonQueryUtil.GET_VENDOR_DROPDOWN,
				new BeanPropertyRowMapper<>(SelectivityBean.class)
			);
		} catch (Exception e) {
			LOGGER.error("Error in getVendorDropdown()", e);
			return new ArrayList<>();
		}
	}

	// ---- helpers ----

	private void saveDetailRows(InsuranceComparisonBean bean) {
		if (bean.getVessels() != null) {
			for (InsuranceComparisonVesselBean v : bean.getVessels()) {
				jdbcTemplate.update(InsuranceComparisonQueryUtil.insert_vessel,
					bean.getComparisonId(), v.getVesselCode(),
					v.getTiv(), v.getHnmValue(), v.getIvValue(), v.getLohValue(),
					v.getLohDayLeft(), v.getLohDayRight(), v.getRemarks(),
					v.getLeftMonthlyUsd(), v.getLeftYearlyUsd(),
					v.getRightMonthlyBeforeDisc(), v.getRightMonthlyAfterDisc(), v.getRightYearlyUsd());
			}
		}
		if (bean.getRiskVessels() != null) {
			for (InsuranceComparisonRiskBean r : bean.getRiskVessels()) {
				jdbcTemplate.update(InsuranceComparisonQueryUtil.insert_risk,
					bean.getComparisonId(), r.getVesselCode(),
					r.getTiv(), r.getHnmValue(), r.getIvValue(), r.getLohValue(),
					r.getLeftMonthlyUsd(), r.getLeftYearlyUsd(),
					r.getRightMonthlyUsd(), r.getRightYearlyUsd());
			}
		}
	}

	private static Boolean bool(Boolean b) { return b != null ? b : Boolean.FALSE; }
}
