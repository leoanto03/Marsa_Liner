package com.feedertech.salesmktg.pricing.sfsrate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
@Transactional
public class SfsRateDAOImpl implements SfsRateDAO {

	private static final Logger LOGGER = Logger.getLogger(SfsRateDAOImpl.class);

	/** A rate head filed as NIL is stored as -1 and skipped by the floor check. */
	private static final double NIL_RATE = -1d;

	/** Container columns of the Handsontable grid, in display order. */
	private static final String[] GRID_COLUMNS = { "M20", "M40", "M45", "D20", "D40", "D45" };

	/**
	 * Cached once the SFS tables are present. Until the setup script has been
	 * run every read short-circuits, so an un-migrated database never issues a
	 * query against a missing relation -- Customer Rate Request keeps working
	 * exactly as it did before this module existed.
	 */
	private volatile boolean tablesReady = false;

	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	private UserLogDAO userLogDao;

	@Autowired
	private AuditLogDAO auditLogDao;

	/**
	 * Whether the SFS tables exist. Re-checked until it first answers true, so
	 * the module starts working as soon as the setup script runs -- no restart.
	 */
	private boolean isReady() {
		if (tablesReady) {
			return true;
		}
		try {
			Boolean ready = namedParameterJdbcTemplate.queryForObject(SfsRateQueryUtil.CHECK_TABLES_READY,
					new MapSqlParameterSource(), Boolean.class);
			tablesReady = Boolean.TRUE.equals(ready);
		} catch (DataAccessException e) {
			LOGGER.error("Error checking SFS tables", e);
			tablesReady = false;
		}
		return tablesReady;
	}

	/* ================================================================= list */

	@Override
	public List<SfsRateBean> getList(SfsRateBean filter) {
		List<SfsRateBean> list = new ArrayList<>();
		if (!isReady()) {
			return list;
		}
		try {
			StringBuilder sql = new StringBuilder(SfsRateQueryUtil.GET_LIST);
			MapSqlParameterSource params = new MapSqlParameterSource();

			if (isFilled(filter.getSfsNo())) {
				sql.append(SfsRateQueryUtil.FILTER_SFS_NO);
				params.addValue("sfsNo", filter.getSfsNo().trim());
			}
			if (isFilled(filter.getMloCode())) {
				sql.append(SfsRateQueryUtil.FILTER_MLO);
				params.addValue("mloCode", filter.getMloCode().trim());
			}
			if (isFilled(filter.getPol())) {
				sql.append(SfsRateQueryUtil.FILTER_POL);
				params.addValue("pol", filter.getPol().trim());
			}
			if (isFilled(filter.getPod())) {
				sql.append(SfsRateQueryUtil.FILTER_POD);
				params.addValue("pod", filter.getPod().trim());
			}
			if (isFilled(filter.getSector())) {
				sql.append(SfsRateQueryUtil.FILTER_SECTOR);
				params.addValue("sector", filter.getSector().trim());
			}
			if (isFilled(filter.getValidOn())) {
				sql.append(SfsRateQueryUtil.FILTER_VALID_ON);
				params.addValue("validOn", filter.getValidOn().trim());
			}
			sql.append(SfsRateQueryUtil.LIST_ORDER);

			List<Map<String, Object>> rows = namedParameterJdbcTemplate.queryForList(sql.toString(), params);
			for (Map<String, Object> row : rows) {
				SfsRateBean bean = new SfsRateBean();
				bean.setSfsNo(str(row.get("sfsno")));
				bean.setMloCode(str(row.get("mlocode")));
				bean.setMloShortName(str(row.get("mloshortname")));
				bean.setMloName(str(row.get("mloname")));
				bean.setSppId(row.get("sppid") == null ? null : Long.valueOf(String.valueOf(row.get("sppid"))));
				bean.setPol(str(row.get("pol")));
				bean.setPod(str(row.get("pod")));
				bean.setPolName(str(row.get("polname")));
				bean.setPodName(str(row.get("podname")));
				bean.setSector(str(row.get("sector")));
				bean.setSectorName(str(row.get("sectorname")));
				bean.setValidFrom(str(row.get("validfrom")));
				bean.setValidTill(str(row.get("validtill")));
				bean.setSfsDate(str(row.get("sfsdate")));
				bean.setActive(str(row.get("active")));
				bean.setCreatedBy(str(row.get("createdby")));
				bean.setCreatedDate(str(row.get("createddate")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			LOGGER.error("Error in getList()", e);
		}
		return list;
	}

	/* ================================================================= read */

	@Override
	public SfsRateBean getSfsRate(String sfsNo) {
		SfsRateBean bean = null;
		if (!isReady()) {
			return null;
		}
		try {
			MapSqlParameterSource params = new MapSqlParameterSource("sfsNo", sfsNo);
			List<Map<String, Object>> rows = namedParameterJdbcTemplate.queryForList(SfsRateQueryUtil.FETCH_HEADER, params);
			if (rows.isEmpty()) {
				return null;
			}
			Map<String, Object> row = rows.get(0);
			bean = new SfsRateBean();
			bean.setSfsNo(str(row.get("sfsno")));
			bean.setMloCode(str(row.get("mlocode")));
			bean.setMloShortName(str(row.get("mloshortname")));
			bean.setMloName(str(row.get("mloname")));
			bean.setSfsDate(str(row.get("sfsdate")));
			bean.setActive(str(row.get("active")));
			bean.setCreatedBy(str(row.get("createdby")));
			bean.setCreatedDate(str(row.get("createddate")));
			bean.setModifiedBy(str(row.get("modifiedby")));
			bean.setModifiedDate(str(row.get("modifieddate")));
			bean.setPortPairs(fetchPortPairs(sfsNo));
		} catch (DataAccessException e) {
			LOGGER.error("Error in getSfsRate()", e);
		}
		return bean;
	}

	private List<SfsRatePortPairBean> fetchPortPairs(String sfsNo) {
		List<SfsRatePortPairBean> pairs = new ArrayList<>();
		MapSqlParameterSource params = new MapSqlParameterSource("sfsNo", sfsNo);
		List<Map<String, Object>> rows = namedParameterJdbcTemplate.queryForList(SfsRateQueryUtil.FETCH_PORT_PAIR, params);
		for (Map<String, Object> row : rows) {
			SfsRatePortPairBean pair = new SfsRatePortPairBean();
			pair.setSfsNo(sfsNo);
			pair.setSppId(Long.parseLong(String.valueOf(row.get("sppid"))));
			pair.setPol(str(row.get("pol")));
			pair.setPod(str(row.get("pod")));
			pair.setSector(str(row.get("sector")));
			pair.setValidFrom(str(row.get("validfrom")));
			pair.setValidTill(str(row.get("validtill")));
			pair.setActive(str(row.get("active")));
			pair.setRemarks(str(row.get("remarks")));
			fillCharges(pair);
			pairs.add(pair);
		}
		return pairs;
	}

	/** Loads both the grid rows and the typed charge beans for one port pair. */
	private void fillCharges(SfsRatePortPairBean pair) {
		MapSqlParameterSource params = new MapSqlParameterSource();
		params.addValue("sfsNo", pair.getSfsNo());
		params.addValue("sppId", pair.getSppId());

		List<Map<String, Object>> rows = namedParameterJdbcTemplate.queryForList(SfsRateQueryUtil.FETCH_CHARGES, params);

		List<Map<String, Object>> handson = new ArrayList<>();
		List<SfsRateChargesBean> charges = new ArrayList<>();

		for (Map<String, Object> row : rows) {
			boolean nil = "NIL".equalsIgnoreCase(str(row.get("nilval")));

			Map<String, Object> grid = new LinkedHashMap<>();
			grid.put("Type", str(row.get("surname")));
			for (String column : GRID_COLUMNS) {
				grid.put(column, nil ? "NIL" : row.get(column.toLowerCase()));
			}
			grid.put("nilvalues", nil ? "NIL" : "");
			handson.add(grid);

			SfsRateChargesBean charge = new SfsRateChargesBean();
			charge.setSurchargeId(str(row.get("surchargeid")));
			charge.setSurName(str(row.get("surname")));
			charge.setM20(dbl(row.get("m20")));
			charge.setM40(dbl(row.get("m40")));
			charge.setM45(dbl(row.get("m45")));
			charge.setD20(dbl(row.get("d20")));
			charge.setD40(dbl(row.get("d40")));
			charge.setD45(dbl(row.get("d45")));
			charge.setR20(dbl(row.get("r20")));
			charge.setR40(dbl(row.get("r40")));
			charge.setOog20(dbl(row.get("oog20")));
			charge.setOog40(dbl(row.get("oog40")));
			charge.setRi20(dbl(row.get("ri20")));
			charge.setRi40(dbl(row.get("ri40")));
			charge.setNilVal(nil ? "NIL" : "");
			charges.add(charge);
		}

		pair.setHandson(handson);
		pair.setCharges(charges);
	}

	/* ================================================================= save */

	@Override
	public synchronized String saveSfsRate(SfsRateBean bean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			String sfsNo = namedParameterJdbcTemplate.queryForObject(SfsRateQueryUtil.NEXT_SFS_NO,
					new MapSqlParameterSource(), String.class);

			MapSqlParameterSource params = new MapSqlParameterSource();
			params.addValue("sfsNo", sfsNo);
			params.addValue("mloCode", bean.getMloCode());
			params.addValue("userId", userId);
			namedParameterJdbcTemplate.update(SfsRateQueryUtil.INSERT_HEADER, params);

			bean.setSfsNo(sfsNo);
			savePortPairs(bean, userId);

			UserLog userLog = userLogDao.userLogForInsert(bean, sfsNo, userId);
			auditLogDao.auditLogForInsert(bean, userLog, null);

			return sfsNo;
		} catch (DataAccessException e) {
			LOGGER.error("Error in saveSfsRate()", e);
			throw new CustomException("Unable to save the SFS rate. Please try again.");
		}
	}

	@Override
	public String updateSfsRate(SfsRateBean bean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			MapSqlParameterSource params = new MapSqlParameterSource();
			params.addValue("sfsNo", bean.getSfsNo());
			params.addValue("mloCode", bean.getMloCode());
			params.addValue("userId", userId);
			params.addValue("active", isFilled(bean.getActive()) ? bean.getActive() : "Y");
			namedParameterJdbcTemplate.update(SfsRateQueryUtil.UPDATE_HEADER, params);

			MapSqlParameterSource key = new MapSqlParameterSource("sfsNo", bean.getSfsNo());
			namedParameterJdbcTemplate.update(SfsRateQueryUtil.DELETE_CHARGES, key);
			namedParameterJdbcTemplate.update(SfsRateQueryUtil.DELETE_PORT_PAIR, key);

			savePortPairs(bean, userId);

			UserLog userLog = userLogDao.userLogForInsert(bean, bean.getSfsNo(), userId);
			auditLogDao.auditLogForInsert(bean, userLog, null);

			return bean.getSfsNo();
		} catch (DataAccessException e) {
			LOGGER.error("Error in updateSfsRate()", e);
			throw new CustomException("Unable to update the SFS rate. Please try again.");
		}
	}

	private void savePortPairs(SfsRateBean bean, String userId) throws Exception {
		if (bean.getPortPairs() == null) {
			return;
		}
		long sppId = 0;
		for (SfsRatePortPairBean pair : bean.getPortPairs()) {
			if (!isFilled(pair.getPol()) || !isFilled(pair.getPod())) {
				continue;
			}
			sppId++;

			MapSqlParameterSource params = new MapSqlParameterSource();
			params.addValue("sppId", sppId);
			params.addValue("sfsNo", bean.getSfsNo());
			params.addValue("pol", pair.getPol());
			params.addValue("pod", pair.getPod());
			params.addValue("sector", isFilled(pair.getSector()) ? pair.getSector().trim() : null);
			params.addValue("validFrom", pair.getValidFrom());
			params.addValue("validTill", pair.getValidTill());
			params.addValue("remarks", pair.getRemarks());
			namedParameterJdbcTemplate.update(SfsRateQueryUtil.INSERT_PORT_PAIR, params);

			pair.setSppId(sppId);
			pair.setSfsNo(bean.getSfsNo());
			saveCharges(bean.getSfsNo(), sppId, pair.getHandson(), userId);

			UserLog userLog = userLogDao.userLogForInsert(pair, bean.getSfsNo(), userId);
			auditLogDao.auditLogForInsert(pair, userLog, null);
		}
	}

	private void saveCharges(String sfsNo, long sppId, List<Map<String, Object>> handson, String userId) throws Exception {
		if (handson == null) {
			return;
		}
		for (Map<String, Object> grid : handson) {
			String surName = str(grid.get("Type"));
			if (!isFilled(surName)) {
				continue;
			}
			String surchargeId = findSurchargeCode(surName);
			if (!isFilled(surchargeId)) {
				continue;
			}

			boolean nil = "NIL".equalsIgnoreCase(str(grid.get("nilvalues")));

			double m20 = nil ? NIL_RATE : rate(grid.get("M20"));
			double m40 = nil ? NIL_RATE : rate(grid.get("M40"));
			double m45 = nil ? NIL_RATE : rate(grid.get("M45"));
			double d20 = nil ? NIL_RATE : rate(grid.get("D20"));
			double d40 = nil ? NIL_RATE : rate(grid.get("D40"));
			double d45 = nil ? NIL_RATE : rate(grid.get("D45"));

			// A head with nothing filed anywhere is not a floor -- skip it.
			if (!nil && m20 == 0d && m40 == 0d && m45 == 0d && d20 == 0d && d40 == 0d && d45 == 0d) {
				continue;
			}

			MapSqlParameterSource params = new MapSqlParameterSource();
			params.addValue("sfsNo", sfsNo);
			params.addValue("sppId", sppId);
			params.addValue("surchargeId", surchargeId);
			params.addValue("m20", m20);
			params.addValue("m40", m40);
			params.addValue("m45", m45);
			params.addValue("d20", d20);
			params.addValue("d40", d40);
			params.addValue("d45", d45);
			params.addValue("oog20", 0d);
			params.addValue("oog40", 0d);
			params.addValue("r20", 0d);
			params.addValue("r40", 0d);
			params.addValue("ri20", 0d);
			params.addValue("ri40", 0d);
			params.addValue("transPortId", null);
			params.addValue("nilVal", nil ? "NIL" : "");
			namedParameterJdbcTemplate.update(SfsRateQueryUtil.INSERT_CHARGES, params);

			SfsRateChargesBean charge = new SfsRateChargesBean();
			charge.setSurchargeId(surchargeId);
			charge.setSurName(surName);
			charge.setM20(m20);
			charge.setM40(m40);
			charge.setM45(m45);
			charge.setD20(d20);
			charge.setD40(d40);
			charge.setD45(d45);
			charge.setNilVal(nil ? "NIL" : "");

			UserLog userLog = userLogDao.userLogForInsert(charge, sfsNo, userId);
			auditLogDao.auditLogForInsert(charge, userLog, null);
		}
	}

	private String findSurchargeCode(String surName) {
		try {
			return namedParameterJdbcTemplate.queryForObject(SfsRateQueryUtil.FIND_SURCHARGE_CODE,
					new MapSqlParameterSource("surName", surName), String.class);
		} catch (DataAccessException e) {
			LOGGER.warn("Surcharge not present in system: " + surName);
			return null;
		}
	}

	/* =============================================================== delete */

	@Override
	public boolean deleteSfsRate(String sfsNo) throws Exception {
		try {
			MapSqlParameterSource params = new MapSqlParameterSource("sfsNo", sfsNo);
			namedParameterJdbcTemplate.update(SfsRateQueryUtil.DELETE_CHARGES, params);
			namedParameterJdbcTemplate.update(SfsRateQueryUtil.DELETE_PORT_PAIR, params);
			namedParameterJdbcTemplate.update(SfsRateQueryUtil.DELETE_HEADER, params);
			return true;
		} catch (DataAccessException e) {
			LOGGER.error("Error in deleteSfsRate()", e);
			throw new CustomException("Unable to delete the SFS rate.");
		}
	}

	@Override
	public boolean deletePortPair(String sfsNo, long sppId) throws Exception {
		try {
			MapSqlParameterSource params = new MapSqlParameterSource();
			params.addValue("sfsNo", sfsNo);
			params.addValue("sppId", sppId);
			namedParameterJdbcTemplate.update(SfsRateQueryUtil.DELETE_CHARGES_FOR_PAIR, params);
			namedParameterJdbcTemplate.update(SfsRateQueryUtil.DELETE_ONE_PORT_PAIR, params);
			return true;
		} catch (DataAccessException e) {
			LOGGER.error("Error in deletePortPair()", e);
			throw new CustomException("Unable to delete the port pair.");
		}
	}

	/* ============================================================ duplicate */

	@Override
	public int countOverlappingPortPair(String sfsNo, String mloCode, String pol, String pod, String sector,
			String validFrom, String validTill) {
		if (!isReady()) {
			return 0;
		}
		try {
			MapSqlParameterSource params = new MapSqlParameterSource();
			params.addValue("mloCode", mloCode);
			params.addValue("pol", pol);
			params.addValue("pod", pod);
			params.addValue("sector", isFilled(sector) ? sector.trim() : null);
			params.addValue("validFrom", validFrom);
			params.addValue("validTill", validTill);
			params.addValue("sfsNo", isFilled(sfsNo) ? sfsNo : "");
			Integer count = namedParameterJdbcTemplate.queryForObject(SfsRateQueryUtil.CHECK_DUPLICATE_PORT_PAIR,
					params, Integer.class);
			return count == null ? 0 : count;
		} catch (DataAccessException e) {
			LOGGER.error("Error in countOverlappingPortPair()", e);
			return 0;
		}
	}

	/* ====================================================== CRR integration */

	@Override
	public SfsRatePortPairBean getRateForCrr(String mloCode, String pol, String pod, String sector, String validFrom, String validTill) {
		MapSqlParameterSource params = new MapSqlParameterSource();
		params.addValue("mloCode", mloCode);
		params.addValue("pol", pol);
		params.addValue("pod", pod);
		params.addValue("sector", isFilled(sector) ? sector.trim() : null);
		params.addValue("validFrom", validFrom);
		params.addValue("validTill", validTill);
		return loadPair(SfsRateQueryUtil.GET_SFS_NO_FOR_CRR, params);
	}

	@Override
	public SfsRatePortPairBean getRateForDate(String mloCode, String pol, String pod, String sector, String effectiveDate) {
		MapSqlParameterSource params = new MapSqlParameterSource();
		params.addValue("mloCode", mloCode);
		params.addValue("pol", pol);
		params.addValue("pod", pod);
		params.addValue("sector", isFilled(sector) ? sector.trim() : null);
		params.addValue("effectiveDate", effectiveDate);
		return loadPair(SfsRateQueryUtil.GET_SFS_NO_FOR_DATE, params);
	}

	private SfsRatePortPairBean loadPair(String sql, MapSqlParameterSource params) {
		if (!isReady()) {
			return null;
		}
		try {
			List<Map<String, Object>> rows = namedParameterJdbcTemplate.queryForList(sql, params);
			if (rows.isEmpty()) {
				return null;
			}
			Map<String, Object> row = rows.get(0);

			SfsRatePortPairBean pair = new SfsRatePortPairBean();
			pair.setSfsNo(str(row.get("sfsno")));
			pair.setSppId(Long.parseLong(String.valueOf(row.get("sppid"))));
			pair.setPol(str(params.getValue("pol")));
			pair.setPod(str(params.getValue("pod")));
			pair.setSector(str(row.get("sector")));
			fillCharges(pair);
			return pair;
		} catch (DataAccessException e) {
			LOGGER.error("Error in loadPair()", e);
			return null;
		}
	}

	/* ========================================================= master lists */

	@Override
	public List<SelectivityBean> getPortList() {
		return selectivity(SfsRateQueryUtil.GET_PORT_LIST);
	}

	@Override
	public List<SelectivityBean> getMloList() {
		return selectivity(SfsRateQueryUtil.GET_MLO_LIST);
	}

	@Override
	public List<SelectivityBean> getSectorList() {
		return selectivity(SfsRateQueryUtil.GET_SECTOR_LIST);
	}

	private List<SelectivityBean> selectivity(String sql) {
		List<SelectivityBean> list = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = namedParameterJdbcTemplate.queryForList(sql, new MapSqlParameterSource());
			for (Map<String, Object> row : rows) {
				SelectivityBean bean = new SelectivityBean();
				bean.setId(str(row.get("id")));
				bean.setText(str(row.get("text")));
				list.add(bean);
			}
		} catch (DataAccessException e) {
			LOGGER.error("Error in selectivity()", e);
		}
		return list;
	}

	@Override
	public List<String> getSurchargeList() {
		List<String> list = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = namedParameterJdbcTemplate.queryForList(
					SfsRateQueryUtil.GET_SURCHARGE_LIST, new MapSqlParameterSource());
			for (Map<String, Object> row : rows) {
				list.add(str(row.get("sur_name")));
			}
		} catch (DataAccessException e) {
			LOGGER.error("Error in getSurchargeList()", e);
		}
		return list;
	}

	@Override
	public String findMloCode(String customer) {
		if (!isFilled(customer)) {
			return null;
		}
		try {
			List<Map<String, Object>> rows = namedParameterJdbcTemplate.queryForList(SfsRateQueryUtil.FIND_MLO_CODE,
					new MapSqlParameterSource("customer", customer.trim()));
			return rows.isEmpty() ? null : str(rows.get(0).get("mlo_code"));
		} catch (DataAccessException e) {
			LOGGER.error("Error in findMloCode()", e);
			return null;
		}
	}

	@Override
	public boolean portExists(String port) {
		return countOf(SfsRateQueryUtil.CHECK_PORT_EXISTS, "port", port) > 0;
	}

	@Override
	public boolean sectorExists(String sector) {
		return countOf(SfsRateQueryUtil.CHECK_SECTOR_EXISTS, "sector", sector) > 0;
	}

	@Override
	public boolean surchargeExists(String surName) {
		return isFilled(findSurchargeCode(surName));
	}

	private int countOf(String sql, String param, String value) {
		if (!isFilled(value)) {
			return 0;
		}
		try {
			Integer count = namedParameterJdbcTemplate.queryForObject(sql,
					new MapSqlParameterSource(param, value.trim()), Integer.class);
			return count == null ? 0 : count;
		} catch (DataAccessException e) {
			LOGGER.error("Error checking " + param, e);
			return 0;
		}
	}

	@Override
	public void saveUploadLog(String fileName, String ipAddress, int rowCount, int sheetCount, String status,
			String remarks) {
		if (!isReady()) {
			return;
		}
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			MapSqlParameterSource params = new MapSqlParameterSource();
			params.addValue("fileName", fileName);
			params.addValue("ipAddress", ipAddress);
			params.addValue("rowCount", rowCount);
			params.addValue("sheetCount", sheetCount);
			params.addValue("status", status);
			params.addValue("remarks", remarks);
			params.addValue("uploadedBy", userDetails.getUserId());
			namedParameterJdbcTemplate.update(SfsRateQueryUtil.SAVE_UPLOAD_LOG, params);
		} catch (DataAccessException e) {
			LOGGER.error("Error in saveUploadLog()", e);
		}
	}

	/* ================================================================ utils */

	private static boolean isFilled(String value) {
		return value != null && !value.trim().isEmpty() && !"null".equalsIgnoreCase(value.trim());
	}

	private static String str(Object value) {
		return value == null ? "" : String.valueOf(value).trim();
	}

	private static double dbl(Object value) {
		if (value == null) {
			return 0d;
		}
		try {
			return Double.parseDouble(String.valueOf(value).trim());
		} catch (NumberFormatException e) {
			return 0d;
		}
	}

	/** Grid cell to a stored rate: blanks become 0, the literal NIL becomes -1. */
	private static double rate(Object value) {
		String text = str(value);
		if (text.isEmpty() || "null".equalsIgnoreCase(text)) {
			return 0d;
		}
		if ("NIL".equalsIgnoreCase(text)) {
			return NIL_RATE;
		}
		return dbl(text);
	}
}
