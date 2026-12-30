package com.feedertech.report.finance.recievableondate;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.Mlo;

@Repository
public class RecievableOnDateDAOImpl implements RecievableOnDateDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(RecievableOnDateDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<Mlo> getSlotList() {
		List<Mlo> slotList = new ArrayList<Mlo>();
		try {
			slotList = jdbcTemplate.query(RecievableOnDateQueryUtil.GET_SLOT_LIST, new BeanPropertyRowMapper<Mlo>(Mlo.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getMloSlotMappingList", e.getMessage());
		}
		return slotList;
	}

	@Override
	public List<String> getReceivableReport(String slotId, String mlo, String year) {
		DecimalFormat formatter = new DecimalFormat("#.00");
		List<String> reportList = new ArrayList<String>();
		try {
			Object[] selectedMloparams = new Object[] { slotId, mlo, year };
			Object[] selectedSSFParams = new Object[] { mlo, year };

			int selectedMloCount = jdbcTemplate.queryForObject(RecievableOnDateQueryUtil.GET_SELECTED_MLO_COUNT, selectedMloparams, Integer.class);
			int selectedSSFCount = jdbcTemplate.queryForObject(RecievableOnDateQueryUtil.GET_SELECTED_SSF_COUNT, selectedSSFParams, Integer.class);

			if (selectedMloCount > 0 && selectedSSFCount > 0) {
				int selectedMlo = jdbcTemplate.queryForObject(RecievableOnDateQueryUtil.GET_SELECTED_MLO_REPORT, selectedMloparams, Integer.class);
				int totalMlo = jdbcTemplate.queryForObject(RecievableOnDateQueryUtil.GET_TOTAL_MLO_REPORT, selectedMloparams, Integer.class);

				Object[] totalMloParams = new Object[] { year, slotId };
				int mloCount = jdbcTemplate.queryForObject(RecievableOnDateQueryUtil.GET_MLO_COUNT, totalMloParams, Integer.class);

				String selectedMloPrec = formatter.format(((double) selectedMlo / mloCount) * 100);
				String totalMloPerc = formatter.format(((double) totalMlo / mloCount) * 100);

				int selectedSSF = jdbcTemplate.queryForObject(RecievableOnDateQueryUtil.GET_SELECTED_SSF, selectedSSFParams, Integer.class);
				int totalSSF = jdbcTemplate.queryForObject(RecievableOnDateQueryUtil.GET_TOTAL_SSF, selectedSSFParams, Integer.class);
				Object[] totalSSFParams = new Object[] { year };
				int ssfCount = jdbcTemplate.queryForObject(RecievableOnDateQueryUtil.GET_SSF_COUNT, totalSSFParams, Integer.class);

				String selectedSSFPrec = formatter.format(((double) selectedSSF / ssfCount) * 100);
				String totalSSFPerc = formatter.format(((double) totalSSF / ssfCount) * 100);

				reportList.add(selectedMloPrec);
				reportList.add(totalMloPerc);
				reportList.add(selectedSSFPrec);
				reportList.add(totalSSFPerc);
			}
		} catch (Exception e) {
			//LOGGER.info(e.getMessage());
		}
		return reportList;
	}
}
