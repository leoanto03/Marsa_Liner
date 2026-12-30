package com.feedertech.finance.controlscreen.conscyclecosts;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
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
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherDAO;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherResultBean;
import com.feedertech.master.user.UserDetail;

@Repository
public class ConsortiumCycleCostDAOImpl implements ConsortiumCycleCostDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ConsortiumCycleCostDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	JournalVoucherDAO objJournalVoucherDAO;

	@Override
	public ConsortiumCycleCostResultBean insert(ConsortiumCycleCostBean bean) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean isSuccess = false;
		ConsortiumCycleCostResultBean consortiumCycleCostResultBean = new ConsortiumCycleCostResultBean();
		try {

			int id = jdbcTemplate.queryForObject(ConsortiumCycleCostQueryUtil.CHECK_CYCLE, new Object[] { bean.getNumber() }, Integer.class);

			if (id == 0) {

				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

				jdbcTemplate.update(
						ConsortiumCycleCostQueryUtil.INSERT_HDR,
						new Object[] {bean.getNarration(), bean.getService(), bean.getNumber(), bean.getCommenceMent(), bean.getAllocatedDt(), bean.getCharterhire(), bean.getBunker(),
								bean.getPortcharges(), bean.getMainvoyage(), userDetails.getUserId(), bean.getSavestatus(), bean.getAllocationstatus() });
				UserLog userLog = userlogDao.userLogForInsert(bean, String.valueOf(id), userDetails.getUserId());
				auditLogDao.auditLogForInsert(bean, userLog, null);

				for (int i = 0; i < bean.getAllocation().size(); i++) {
					ConsortiumCycleCostDtlBean dbean = bean.getAllocation().get(i);
					jdbcTemplate.update(ConsortiumCycleCostQueryUtil.INSERT_DTL, new Object[] { bean.getNumber(), dbean.getVesselOptr(), dbean.getVessel(), dbean.getVoyage(),
							dbean.getPercentage() });
					userLog = userlogDao.userLogForInsert(dbean, String.valueOf(bean.getNumber()), userDetails.getUserId());
					auditLogDao.auditLogForInsert(bean, userLog, null);

				}
				isSuccess = true;

			} else {
				isSuccess = false;
				consortiumCycleCostResultBean.setMessage("Data already updated with \"" + bean.getNumber() + "\" Cycle Number");
			}
			consortiumCycleCostResultBean.setSuccess(isSuccess);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			isSuccess = false;
		}
		return consortiumCycleCostResultBean;

	}

	@Override
	public ConsortiumCycleCostResultBean getData() {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ConsortiumCycleCostResultBean consortiumCycleCostResultBean = new ConsortiumCycleCostResultBean();
		try {
			List<ConsortiumCycleCostBean> objConsortiumCycleCostBean = jdbcTemplate.query(ConsortiumCycleCostQueryUtil.GET_HDR, new Object[] {}, new BeanPropertyRowMapper<>(
					ConsortiumCycleCostBean.class));
			consortiumCycleCostResultBean.setlConsortiumCycleCostBean(objConsortiumCycleCostBean);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return consortiumCycleCostResultBean;

	}

	@Override
	public ConsortiumCycleCostResultBean editData(String cyclenumber) {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		ConsortiumCycleCostResultBean consortiumCycleCostResultBean = new ConsortiumCycleCostResultBean();
		try {
			ConsortiumCycleCostBean objConsortiumCycleCostBean = jdbcTemplate.queryForObject(ConsortiumCycleCostQueryUtil.EDIT_HDR, new Object[] { Integer.parseInt(cyclenumber) },
					new BeanPropertyRowMapper<>(ConsortiumCycleCostBean.class));

			List<ConsortiumCycleCostDtlBean> objConsortiumCycleCostDtlBean = jdbcTemplate.query(ConsortiumCycleCostQueryUtil.EDIT_DTL,
					new Object[] { Integer.parseInt(cyclenumber) }, new BeanPropertyRowMapper<>(ConsortiumCycleCostDtlBean.class));
			objConsortiumCycleCostBean.setAllocation(objConsortiumCycleCostDtlBean);
			consortiumCycleCostResultBean.setbConsortiumCycleCostBean(objConsortiumCycleCostBean);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}

		return consortiumCycleCostResultBean;

	}

	private String checkNullValue(String value) {

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	private String getDoubleValue(String text) {
		String decimalPlaces = "";
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces);
			} else {
				decimalPlaces = text;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}

	private String checkNullInteger(String value) {

		String t = "0.00";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "0.00";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}

	@Override
	public ConsortiumCycleCostResultBean update(ConsortiumCycleCostBean bean) throws CustomException, ParseException {
		JournalVoucherResultBean jbean = new JournalVoucherResultBean();
		JournalVoucherBean journalBean = new JournalVoucherBean();
		JournalVoucherDTO dto = new JournalVoucherDTO();
		List<JournalVoucherBean> list = new ArrayList<JournalVoucherBean>();
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		Date date = new Date();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		boolean isSuccess = false;
		ConsortiumCycleCostResultBean consortiumCycleCostResultBean = new ConsortiumCycleCostResultBean();
		try {

			int id = 0;
			if (bean.getId() != bean.getNumber()) {

				id = jdbcTemplate.queryForObject(ConsortiumCycleCostQueryUtil.CHECK_CYCLE, new Object[] { bean.getNumber() }, Integer.class);

			}
			if (id == 0) {

				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

				jdbcTemplate.update(
						ConsortiumCycleCostQueryUtil.UPDATE_HDR,
						new Object[] { bean.getNarration(),bean.getService(), bean.getNumber(), bean.getCommenceMent(), bean.getAllocatedDt(), bean.getCharterhire(), bean.getBunker(),
								bean.getPortcharges(), bean.getMainvoyage(), userDetails.getUserId(), bean.getSavestatus(), bean.getAllocationstatus(), bean.getId() });
				UserLog userLog = userlogDao.userLogForInsert(bean, String.valueOf(id), userDetails.getUserId());
				auditLogDao.auditLogForInsert(bean, userLog, null);

				for (int i = 0; i < bean.getAllocation().size(); i++) {
					ConsortiumCycleCostDtlBean dbean = bean.getAllocation().get(i);
					
					jdbcTemplate.update(ConsortiumCycleCostQueryUtil.UPDATE_DTL, new Object[] { bean.getNumber(), dbean.getVesselOptr(), bean.getAllocation().get(i).getVessel(), bean.getAllocation().get(i).getVoyage(),
							dbean.getPercentage(), bean.getId(), dbean.getVesselOptr() });
					userLog = userlogDao.userLogForInsert(dbean, String.valueOf(bean.getNumber()), userDetails.getUserId());
					auditLogDao.auditLogForInsert(bean, userLog, null);

				}
					// Credit
					journalBean = new JournalVoucherBean();
					journalBean.setAccountCode("50110005");
					journalBean.setCurrency("USD");
					journalBean.setExchangeRate(1);
					double credit = bean.getTotalCost();
					journalBean.setTcDebitAmount(0);
					journalBean.setTcCreditAmount(credit);
					journalBean.setBcDebitAmount(0);
					journalBean.setBcCreditAmount(credit);
					journalBean.setSectorCode(bean.getService());
					journalBean.setVoyageCode(bean.getMainvoyage());
					journalBean.setVesselCode(bean.getVesselOptr());
					journalBean.setCheckcc("true");
					journalBean.setNarration("SHARE OF ROUND TRIP EXPENSE -" + bean.getMainvoyage());
					journalBean.setSlNo(1);

					dto.setDataOfIssue(dateFormat.format(date).toString());
					journalBean.setCompanyCode(userDetails.getCompanyCode());
					dto.setNarration("SHARE OF ROUND TRIP EXPENSE -" + bean.getMainvoyage());
					list.add(journalBean);

					if (bean.getAllocation().size() > 0) {
						for (int y = 0; y < bean.getAllocation().size(); y++) {

							// Credit
							journalBean = new JournalVoucherBean();
							journalBean.setAccountCode("50110005");
							journalBean.setCurrency("USD");
							journalBean.setExchangeRate(1);
							double debit = bean.getAllocation().get(y).getDtlCost();
							journalBean.setTcDebitAmount(debit);
							journalBean.setTcCreditAmount(0);
							journalBean.setBcDebitAmount(debit);
							journalBean.setBcCreditAmount(0);
							journalBean.setSectorCode(bean.getService());
							journalBean.setVoyageCode(bean.getAllocation().get(y).getVoyage());
							journalBean.setVesselCode(bean.getAllocation().get(y).getVessel());
							journalBean.setNarration("SHARE OF ROUND TRIP EXPENSE -" + bean.getMainvoyage());
							journalBean.setSlNo((y) + 2);
							journalBean.setCheckcc("true");
							dto.setDataOfIssue(dateFormat.format(date).toString());
							journalBean.setCompanyCode("C0003");
							dto.setNarration("SHARE OF ROUND TRIP EXPENSE -" + bean.getMainvoyage());
							list.add(journalBean);
							dto.setTables(list);
						}

						

						jbean = objJournalVoucherDAO.saveJournalVoucherData(dto, userDetails.getUserId());

					}

					int iJvHdr = 0;
					if (jbean.getJournalNo() != null) {
						iJvHdr = jdbcTemplate.update(ConsortiumCycleCostQueryUtil.ADD_CYCLE_COST_HEADER, new Object[] { jbean.getJournalNo(), bean.getNumber() });

					}

					if (iJvHdr > 0) {
						isSuccess = true;

					}
				

				
			} else {
				isSuccess = false;
				consortiumCycleCostResultBean.setMessage("Data already updated with \"" + bean.getNumber() + "\" Cycle Number");
			}
			consortiumCycleCostResultBean.setListConsortiumCycleCostBean(jbean);

			consortiumCycleCostResultBean.setSuccess(isSuccess);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			isSuccess = false;
		}
		return consortiumCycleCostResultBean;

	}

	@Override
	public boolean deleteData(String subGrpAcctCode) throws CustomException {

		boolean issucces = false;
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int cycleNumber = Integer.parseInt(subGrpAcctCode);
			value = jdbcTemplate.update(ConsortiumCycleCostQueryUtil.sDeleteData, cycleNumber);
			value = jdbcTemplate.update(ConsortiumCycleCostQueryUtil.sDeleteDataDtl, cycleNumber);

			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				// UserLog userLog =
				// userlogDao.userLogForDelete(objAccountHeadMasterBean,
				// objAccountHeadMasterBean.getSubGroupAccountCode(),
				// userDetails.getUserId());
				// auditLogDao.auditLogForDelete(objAccountHeadMasterBean,
				// userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return issucces;
	}

}
