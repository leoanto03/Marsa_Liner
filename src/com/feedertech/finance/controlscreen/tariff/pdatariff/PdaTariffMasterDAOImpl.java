package com.feedertech.finance.controlscreen.tariff.pdatariff;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class PdaTariffMasterDAOImpl implements PdaTariffMasterDAO {

	/* Must match the form code registered by dbscripts/pdaTariffMaster/pda_tariff_setup.sql */
	private static final String FORM_CODE = "F3906";

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<PdaTariffMasterBean> getList(int limit, int offset) {
		List<PdaTariffMasterBean> list = jdbcTemplate.query(PdaTariffMasterQueryUtil.GET_LIST,
				new Object[] { limit, offset }, new BeanPropertyRowMapper<>(PdaTariffMasterBean.class));
		auditLogDao.auditLogForInsertList(new Object(), FORM_CODE, "", "LIST");
		return list;
	}

	@Override
	public PdaTariffMasterBean getById(int pdaTariffId) {
		PdaTariffMasterBean bean = jdbcTemplate.queryForObject(PdaTariffMasterQueryUtil.GET_BY_ID,
				new Object[] { pdaTariffId }, new BeanPropertyRowMapper<>(PdaTariffMasterBean.class));
		bean.setCostDetails(jdbcTemplate.query(PdaTariffMasterQueryUtil.GET_DETAILS, new Object[] { pdaTariffId },
				new BeanPropertyRowMapper<>(PdaTariffCostDetailBean.class)));
		return bean;
	}

	@Override
	public List<SelectivityBean> getVessel() {
		return jdbcTemplate.query(PdaTariffMasterQueryUtil.GET_VESSEL,
				new BeanPropertyRowMapper<>(SelectivityBean.class));
	}

	@Override
	public List<SelectivityBean> getPort(String vesselCode) {
		return jdbcTemplate.query(PdaTariffMasterQueryUtil.GET_PORT, new Object[] { vesselCode },
				new BeanPropertyRowMapper<>(SelectivityBean.class));
	}

	@Override
	public List<SelectivityBean> getCurrency() {
		return jdbcTemplate.query(PdaTariffMasterQueryUtil.GET_CURRENCY,
				new BeanPropertyRowMapper<>(SelectivityBean.class));
	}

	@Override
	public boolean isCurrency(String currencyCode) {
		return jdbcTemplate.queryForObject(PdaTariffMasterQueryUtil.COUNT_CURRENCY, new Object[] { currencyCode },
				Integer.class) > 0;
	}

	@Override
	public List<PdaTariffCostDetailBean> getCostType() {
		return jdbcTemplate.query(PdaTariffMasterQueryUtil.GET_ACTIVE_COST_TYPE,
				new BeanPropertyRowMapper<>(PdaTariffCostDetailBean.class));
	}

	@Override
	public void saveCostType(PdaTariffCostDetailBean costType) throws CustomException {
		Integer count = jdbcTemplate.queryForObject(PdaTariffMasterQueryUtil.COUNT_COST_TYPE_NAME,
				new Object[] { costType.getCostTypeName() }, Integer.class);
		if (count > 0) {
			throw new CustomException(costType.getCostTypeName() + " already exists");
		}
		jdbcTemplate.update(PdaTariffMasterQueryUtil.INSERT_COST_TYPE, costType.getCostTypeName(),
				costType.getRemarks(), costType.getIsActive(), getUserId());
	}

	/* Runs inside the transaction opened by PdaTariffMasterServiceImpl.save */
	@Override
	public int save(PdaTariffMasterBean bean) throws CustomException {
		String userId = getUserId();
		int currentId = bean.getPdaTariffId() == null ? 0 : bean.getPdaTariffId();

		jdbcTemplate.queryForList(PdaTariffMasterQueryUtil.LOCK_TARIFF_KEY,
				"pda:" + bean.getVesselCode() + "|" + bean.getPortCode());

		List<String> overlap = jdbcTemplate.queryForList(PdaTariffMasterQueryUtil.FIND_OVERLAP, String.class,
				bean.getVesselCode(), bean.getPortCode(), currentId, bean.getValidityTo(), bean.getValidityFrom());
		if (!overlap.isEmpty()) {
			throw new CustomException("A Tariff for this vessel and port already covers " + overlap.get(0)
					+ ". Edit it and extend its Valid To instead.");
		}

		int pdaTariffId = currentId;
		if (currentId == 0) {
			pdaTariffId = jdbcTemplate.queryForObject(PdaTariffMasterQueryUtil.INSERT_MASTER,
					new Object[] { bean.getVesselCode(), bean.getPortCode(), bean.getTerminalCode(),
							bean.getValidityFrom(), bean.getValidityTo(), bean.getCurrencyCode(), userId },
					Integer.class);
		} else {
			int updated = jdbcTemplate.update(PdaTariffMasterQueryUtil.UPDATE_MASTER, bean.getVesselCode(),
					bean.getPortCode(), bean.getTerminalCode(), bean.getValidityFrom(), bean.getValidityTo(),
					bean.getCurrencyCode(), userId,
					currentId);
			if (updated == 0) {
				throw new CustomException("Record not found");
			}
			jdbcTemplate.update(PdaTariffMasterQueryUtil.DELETE_DETAILS, currentId);
		}

		int lineNo = 1;
		for (PdaTariffCostDetailBean detail : bean.getCostDetails()) {
			jdbcTemplate.update(PdaTariffMasterQueryUtil.INSERT_DETAIL, pdaTariffId, detail.getCostTypeId(), lineNo++,
					detail.getAmount(), userId);
		}
		return pdaTariffId;
	}

	@Override
	public boolean delete(int pdaTariffId) {
		return jdbcTemplate.update(PdaTariffMasterQueryUtil.DELETE_MASTER, pdaTariffId) > 0;
	}

	@Override
	public void updateFile(int pdaTariffId, String fileType, String fileName, String filePath) {
		String query;
		if ("portTariff".equals(fileType)) {
			query = PdaTariffMasterQueryUtil.UPDATE_PORT_TARIFF_FILE;
		} else if ("calcExcel".equals(fileType)) {
			query = PdaTariffMasterQueryUtil.UPDATE_CALC_EXCEL_FILE;
		} else {
			query = PdaTariffMasterQueryUtil.UPDATE_CHANGES_FILE;
		}
		jdbcTemplate.update(query, fileName, filePath, getUserId(), pdaTariffId);
	}

	private String getUserId() {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return userDetails.getUserId();
	}
}
