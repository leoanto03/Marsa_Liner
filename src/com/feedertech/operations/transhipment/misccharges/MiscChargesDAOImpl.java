package com.feedertech.operations.transhipment.misccharges;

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

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.port.PortMasterMsgUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.tenderCalendar.TenderCalendarDAOImpl;

@Repository
public class MiscChargesDAOImpl implements MiscChargesDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(TenderCalendarDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<MiscChargesBean> getList() throws CustomException {
		List<MiscChargesBean> tenderCalendarList = new ArrayList<>();
		try {
			tenderCalendarList = jdbcTemplate.query(MiscChargesQueryUtil.GET_LIST, new BeanPropertyRowMapper<>(MiscChargesBean.class));
			return tenderCalendarList;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
		}
	}

	@Override
	public MiscChargesBean add(MiscChargesBean MiscChargesBean, String userId) throws CustomException {
		String customer = MiscChargesBean.getMlo();

		String payer = MiscChargesBean.getPayer();
		String fromdate = MiscChargesBean.getValidFrom();
		String todate = MiscChargesBean.getValidTo();
		String conttype = MiscChargesBean.getContype();
		Double D20rate = MiscChargesBean.getD20rate();
		Double D40rate = MiscChargesBean.getD40rate();
		Double M20rate = MiscChargesBean.getM20rate();
		Double M40rate = MiscChargesBean.getM40rate();
		Double D20hour = MiscChargesBean.getD20hour();
		Double D40hour = MiscChargesBean.getD40hour();
		Double M20hour = MiscChargesBean.getM20hour();
		Double M40hour = MiscChargesBean.getM40hour();
		
		boolean active =Boolean.valueOf(MiscChargesBean.getActive());

		MiscChargesBean bean = new MiscChargesBean();

		try {
			String id = "";
			id = jdbcTemplate.queryForObject(MiscChargesQueryUtil.GENERATE_CODE, String.class);
			jdbcTemplate.execute(MiscChargesQueryUtil.checkTariffDuplicate(null, customer, payer, conttype, fromdate, todate));
			if (conttype.equalsIgnoreCase("REEFER MONITORING CHARGES")) {
				Object[] params = new Object[] { id, customer, payer, fromdate, todate, conttype, D20rate, D40rate, M20rate, M40rate, 24, 24, 24, 24, active,userId };
				jdbcTemplate.update(MiscChargesQueryUtil.add, params);
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				userlogDao.userLogForInsert(MiscChargesBean, id, userDetails.getUserId());
				bean.setSuccess(true);
			} else if(conttype.equalsIgnoreCase("EGB CHARGES")){
				Object[] params = new Object[] { id, customer, payer, fromdate, todate, conttype, D20rate, D40rate, M20rate, M40rate,active, userId };
				jdbcTemplate.update(MiscChargesQueryUtil.ADD, params);
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				userlogDao.userLogForInsert(MiscChargesBean, id, userDetails.getUserId());
				bean.setSuccess(true);
			}
		} catch (DataAccessException e) {
			bean.setSuccess(false);
			if (e.getCause() != null) {
				String exce = e.getCause().toString();
				bean.setMessage(exce.replace(
						"org.postgresql.util.PSQLException: ERROR:", " "));
				bean.setSuccess(false);
			}
		}
		return bean;
	}

	@Override
	public MiscChargesResultBean getEdit(String tenderCalendarId) {
		MiscChargesResultBean MiscChargesResultBean = new MiscChargesResultBean();
		try {
			MiscChargesBean bean = new MiscChargesBean();
			bean = jdbcTemplate.queryForObject(MiscChargesQueryUtil.EDIT, new Object[] { tenderCalendarId }, new BeanPropertyRowMapper<>(MiscChargesBean.class));
			MiscChargesResultBean.setMiscChargesBean(bean);

			MiscChargesResultBean.setSuccess(true);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in get Exchange Rate List", e);
		}
		return MiscChargesResultBean;
	}

	@Override
	public MiscChargesBean update(MiscChargesBean MiscChargesBean, String userId) throws CustomException {

		String id = MiscChargesBean.getId();

		String customer = MiscChargesBean.getMlo();

		String payer = MiscChargesBean.getPayer();
		String fromdate = MiscChargesBean.getValidFrom();
		String todate = MiscChargesBean.getValidTo();
		String conttype = MiscChargesBean.getContype();
		Double D20rate = MiscChargesBean.getD20rate();
		Double D40rate = MiscChargesBean.getD40rate();
		Double M20rate = MiscChargesBean.getM20rate();
		Double M40rate = MiscChargesBean.getM40rate();
		Double D20hour = MiscChargesBean.getD20hour();
		Double D40hour = MiscChargesBean.getD40hour();
		Double M20hour = MiscChargesBean.getM20hour();
		Double M40hour = MiscChargesBean.getM40hour();
		boolean active =Boolean.valueOf(MiscChargesBean.getActive());
		MiscChargesBean bean = new MiscChargesBean();
		try {
			jdbcTemplate.execute(MiscChargesQueryUtil.checkTariffDuplicate(id, customer, payer, conttype, fromdate, todate));
			Object[] params = new Object[] { id, customer, payer, fromdate, todate, conttype, D20rate, D40rate, M20rate, M40rate, D20hour, D40hour, M20hour, M40hour, active,userId, id };
			jdbcTemplate.update(MiscChargesQueryUtil.UPDATE_TARIFF, params);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userlogDao.userLogForUpdate(bean, MiscChargesBean, id, userDetails.getUserId());
			bean.setSuccess(true);
		} catch (DataAccessException e) {
			bean.setSuccess(false);
			if (e.getCause() != null) {
				String exce = e.getCause().toString();
				bean.setMessage(exce.replace(
						"org.postgresql.util.PSQLException: ERROR:", " "));
				bean.setSuccess(false);
			}
		}
		return bean;
	}

	@Override
	public boolean delete(String id) {
		boolean isDeleted = false;
		MiscChargesBean bean = new MiscChargesBean();
		try {
			jdbcTemplate.update(MiscChargesQueryUtil.delete, id);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userlogDao.userLogForDelete(bean, id, userDetails.getUserId());
			isDeleted = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete Port", e);
		}
		return isDeleted;
	}

}
