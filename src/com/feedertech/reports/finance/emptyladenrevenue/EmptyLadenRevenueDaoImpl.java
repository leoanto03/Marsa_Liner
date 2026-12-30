package com.feedertech.reports.finance.emptyladenrevenue;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;

@Repository
public class EmptyLadenRevenueDaoImpl implements EmptyLadenRevenueDao {
	//private final static Logger LOGGER = LoggerFactory.getLogger(EmptyLadenRevenueDaoImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	String whereCond;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<EmptyLadenRevenue> getemptyLadenrevenueData(EmptyLadenRevenue emptyLadenRevenue) {

		List<EmptyLadenRevenue> lEmptyLadenRevenue = new ArrayList<>();
		try {

			String sDynamicQuery = EmptyLadenRevenueQueryUtil.getemptyLadenrevenueData(emptyLadenRevenue);

			lEmptyLadenRevenue = jdbcTemplate.query(sDynamicQuery, new Object[] {}, new BeanPropertyRowMapper<>(EmptyLadenRevenue.class));
		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3649","","SEARCH");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return lEmptyLadenRevenue;

	}

}
