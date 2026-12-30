package com.feedertech.mis.chairmanDashboard;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CustomException;

/**
 * Read-only. Each method runs in its own read-only transaction (the service is
 * not transactional), so one failing read -- e.g. voyage_rob_details on an odd
 * voyage -- cannot abort the others.
 */
@Repository
@Transactional(readOnly = true)
public class ChairmanDashboardDAOImpl implements ChairmanDashboardDAO {

	private static final Logger LOGGER = Logger.getLogger(ChairmanDashboardDAOImpl.class);

	@Autowired
	private NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	/** Cached once port_geo exists; until the setup script has run, ports simply have no pin. */
	private volatile boolean portGeoReady = false;

	@Override
	public List<Map<String, Object>> getCurrentVoyageCalls(Date asOn) throws CustomException {
		try {
			MapSqlParameterSource params = new MapSqlParameterSource();
			params.addValue("asOn", new Timestamp(asOn.getTime()));
			params.addValue("maxAgeDays", ChairmanDashboardConstants.CURRENT_VOYAGE_MAX_AGE_DAYS);
			return namedParameterJdbcTemplate.queryForList(ChairmanDashboardQueryUtil.CURRENT_VOYAGE_CALLS, params);
		} catch (DataAccessException e) {
			LOGGER.error("Error getting current voyage calls", e);
			throw new CustomException(ChairmanDashboardMsgUtil.ERROR_LOAD);
		}
	}

	@Override
	public List<Map<String, Object>> getRobDetails(String voyageId) throws CustomException {
		try {
			return namedParameterJdbcTemplate.queryForList(ChairmanDashboardQueryUtil.ROB_DETAILS,
					new MapSqlParameterSource("voyageId", voyageId));
		} catch (DataAccessException e) {
			LOGGER.error("Error getting TEU details for voyage " + voyageId, e);
			throw new CustomException(ChairmanDashboardMsgUtil.ERROR_LOAD);
		}
	}

	@Override
	public List<Map<String, Object>> getRecentNoonReports(Collection<String> vesselCodes, Date asOn)
			throws CustomException {
		if (vesselCodes == null || vesselCodes.isEmpty()) {
			return new ArrayList<>();
		}
		try {
			MapSqlParameterSource params = new MapSqlParameterSource();
			params.addValue("vesselCodes", new ArrayList<>(vesselCodes));
			params.addValue("asOn", new Timestamp(asOn.getTime()));
			return namedParameterJdbcTemplate.queryForList(ChairmanDashboardQueryUtil.RECENT_NOON_REPORTS, params);
		} catch (DataAccessException e) {
			LOGGER.error("Error getting noon reports", e);
			throw new CustomException(ChairmanDashboardMsgUtil.ERROR_LOAD);
		}
	}

	@Override
	public List<Map<String, Object>> getPorts(Collection<String> portCodes) throws CustomException {
		if (portCodes == null || portCodes.isEmpty()) {
			return new ArrayList<>();
		}
		try {
			String sql = isPortGeoReady() ? ChairmanDashboardQueryUtil.PORTS_WITH_GEO
					: ChairmanDashboardQueryUtil.PORTS_WITHOUT_GEO;
			return namedParameterJdbcTemplate.queryForList(sql,
					new MapSqlParameterSource("portCodes", new ArrayList<>(portCodes)));
		} catch (DataAccessException e) {
			LOGGER.error("Error getting port details", e);
			throw new CustomException(ChairmanDashboardMsgUtil.ERROR_LOAD);
		}
	}

	@Override
	public boolean isPortGeoReady() {
		if (portGeoReady) {
			return true;
		}
		try {
			Boolean ready = namedParameterJdbcTemplate.queryForObject(ChairmanDashboardQueryUtil.CHECK_PORT_GEO_READY,
					new MapSqlParameterSource(), Boolean.class);
			portGeoReady = Boolean.TRUE.equals(ready);
		} catch (DataAccessException e) {
			LOGGER.error("Error checking port_geo table", e);
			portGeoReady = false;
		}
		return portGeoReady;
	}
}
