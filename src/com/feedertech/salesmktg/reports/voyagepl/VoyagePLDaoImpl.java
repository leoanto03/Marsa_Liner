package com.feedertech.salesmktg.reports.voyagepl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class VoyagePLDaoImpl implements VoyagePLDao {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VoyagePLDaoImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	// DataSource dataSource;
	DataSource dataSource;

	@Override
	public VoyagePLResultBean getvessel() {
		VoyagePLResultBean resultBean = new VoyagePLResultBean();
		List<VoyagePL> vesselList = new ArrayList<VoyagePL>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			vesselList = jdbcTemplate.query(VoyagePLQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<VoyagePL>(VoyagePL.class));
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in getvessel", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;

	}

	@Override
	public VoyagePLResultBean getvoyage(String vesselId) {
		VoyagePLResultBean resultBean = new VoyagePLResultBean();
		List<VoyagePL> voyageList = new ArrayList<VoyagePL>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			voyageList = jdbcTemplate.query(VoyagePLQueryUtil.GET_VOYAGE, new BeanPropertyRowMapper<VoyagePL>(VoyagePL.class), new Object[] { vesselId });
			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in getvoyage", e1);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public List<Map<String, Object>> getVoyagePLVal(String voyage) {
		List<Map<String, Object>> rows = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			rows = jdbcTemplate.queryForList(VoyagePLQueryUtil.getVoyagePLVal, new Object[] { voyage });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyagePLVal", e);
		}
		return rows;
	}

	@Override
	public List<Map<String, Object>> getFromPort(String voyage) {
		List<Map<String, Object>> rows = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			rows = jdbcTemplate.queryForList(VoyagePLQueryUtil.getFromPort, new Object[] { voyage });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getFromPort", e);
		}
		return rows;
	}

	@Override
	public List<Map<String, Object>> getPortExpenses(String voyage) {
		List<Map<String, Object>> rows = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			rows = jdbcTemplate.queryForList(VoyagePLQueryUtil.getPortExpenses, new Object[] { voyage });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPortExpenses", e);
		}
		return rows;
	}

	@Override
	public List<Map<String, Object>> getPolPodTeus(String voyage) {
		List<Map<String, Object>> rows = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			rows = jdbcTemplate.queryForList(VoyagePLQueryUtil.getPolPodTeus, new Object[] { voyage });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPolPodTeus", e);
		}
		return rows;
	}

	@Override
	public List<Map<String, Object>> getRemarks(String voyage) {
		List<Map<String, Object>> rows = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			rows = jdbcTemplate.queryForList(VoyagePLQueryUtil.getRemarks, new Object[] { voyage });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getRemarks", e);
		}
		return rows;
	}

	@Override
	public List<Map<String, Object>> getTotalSales(String voyage) {
		List<Map<String, Object>> rows = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			rows = jdbcTemplate.queryForList(VoyagePLQueryUtil.getTotalSales, new Object[] { voyage });

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getRemarks", e);
		}
		return rows;
	}

}
