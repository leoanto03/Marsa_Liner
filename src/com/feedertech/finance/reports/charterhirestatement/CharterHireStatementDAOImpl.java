package com.feedertech.finance.reports.charterhirestatement;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CharterHireStatementDAOImpl implements CharterHireStatementDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(CharterHireStatementDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<CharterHireStatementBean> getCharterHireStmtReportData(CharterHireStatementBean objCharterHireStatementBean) {
		List<CharterHireStatementBean> lCharterHireHdrStmtBean = new ArrayList<CharterHireStatementBean>();
		try {
			lCharterHireHdrStmtBean = jdbcTemplate.query(CharterHireStatementQueryUtil.GET_CHARTER_HIRE_STMT_REPORT,
					new Object[] { objCharterHireStatementBean.getVesselCode(), objCharterHireStatementBean.getChFromDate(),
							objCharterHireStatementBean.getChToDate() }, new BeanPropertyRowMapper<CharterHireStatementBean>(
							CharterHireStatementBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in GET_CHARTER_HIRE_STMT_REPORT", e);
		}
		return lCharterHireHdrStmtBean;
	}
}
