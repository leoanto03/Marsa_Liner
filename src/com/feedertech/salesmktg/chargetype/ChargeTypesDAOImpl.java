package com.feedertech.salesmktg.chargetype;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.master.user.UserDetail;

@Repository
public class ChargeTypesDAOImpl implements ChargeTypesDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ChargeTypesDAOImpl.class);
	@Autowired
	@Qualifier("dataSource")
	DataSource dataSource;

	@Override
	public List<ChargeTypesBean> getChargesType() {
		List<ChargeTypesBean> lPortTariffBean = new ArrayList<ChargeTypesBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lPortTariffBean = jdbcTemplate
					.query(ChargeTypesQueryUtil.CHARGES_TYPE, new BeanPropertyRowMapper<ChargeTypesBean>(ChargeTypesBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lPortTariffBean;
	}

	@Override
	public boolean checkChargeType(String chargeType) {
		boolean result = false;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int id = 0;
		id = jdbcTemplate.queryForObject(ChargeTypesQueryUtil.CHECK_CHARGE_TYPE + "'" + chargeType + "'", Integer.class);
		System.out.println(id);
		if (id > 0) {
			result = true;
		}
		return result;

	}

	@Override
	public boolean editcheckChargeType(ChargeTypesBean bean) {
		boolean result = false;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		int id = 0;
		id = jdbcTemplate.queryForObject(ChargeTypesQueryUtil.CHECK_CHARGE_TYPE + "'" + bean.getChargeType() + "'", new Object[] { bean.getId() },
				Integer.class);
		System.out.println(id);
		if (id > 0) {
			result = true;
		}
		return result;

	}

	@Override
	public ChargeTypesResultBean insertChargeType(ChargeTypesBean bean) {
		boolean result = false;
		ChargeTypesResultBean rebean = new ChargeTypesResultBean();
		String chargeCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			chargeCode = jdbcTemplate.queryForObject(ChargeTypesQueryUtil.geChargeTypeCode, String.class);

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			String active = bean.isActive() ? "Y" : "N";
			jdbcTemplate.update(ChargeTypesQueryUtil.INSERT, new Object[] { chargeCode, bean.getChargeType(), bean.getRemarks(), active, userId });
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		rebean.setSuccess(result);
		rebean.setCode(chargeCode);
		return rebean;

	}

	@Override
	public ChargeTypesResultBean updateChargeType(ChargeTypesBean bean) {
		boolean result = false;
		ChargeTypesResultBean rebean = new ChargeTypesResultBean();
		String chargeCode = "";
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String active = bean.isActive() ? "Y" : "N";
			jdbcTemplate.update(ChargeTypesQueryUtil.UPDATE, new Object[] { bean.getChargeType(), bean.getRemarks(), active, userId, bean.getId() });
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		rebean.setSuccess(result);
		rebean.setCode(chargeCode);
		return rebean;

	}

	@Override
	public boolean deleteChargeType(String chargecode) {
		boolean result = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update(ChargeTypesQueryUtil.DELETE, new Object[] { chargecode });
			result = true;

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;

	}

	@Override
	public List<ChargeTypesBean> editChargeType(String chargeCode) {
		List<ChargeTypesBean> lChargeTypesBean = new ArrayList<ChargeTypesBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lChargeTypesBean = jdbcTemplate.query(ChargeTypesQueryUtil.EDIT_CHARGES_TYPE, new Object[] { chargeCode },
					new BeanPropertyRowMapper<ChargeTypesBean>(ChargeTypesBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lChargeTypesBean;
	}
}
