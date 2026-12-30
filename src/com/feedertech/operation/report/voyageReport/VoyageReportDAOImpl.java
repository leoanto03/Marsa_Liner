package com.feedertech.operation.report.voyageReport;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;

@Repository
public class VoyageReportDAOImpl implements VoyageReportDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VoyageReportDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<VoyageReport> getLineChart(VoyageReport report) {
		List<VoyageReport> list = new ArrayList<VoyageReport>();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VoyageReportQueryUtil.GET_SECTOR_PORT);

			for (Map row : rows) {
				VoyageReport bean = new VoyageReport();
				List<Object> portdata = new ArrayList<Object>();
				List<Object> piedata = new ArrayList<Object>();

				bean.setPort(String.valueOf(row.get("port")));
				List<Map<String, Object>> weekrows = jdbcTemplate.queryForList(VoyageReportQueryUtil.GET_LAST_WEEK_DATA, new Object[] { String.valueOf(row.get("port")) });
				double total = 0.0;
				for (Map weekrow : weekrows) {
					total = total + Double.parseDouble(String.valueOf(weekrow.get("moves")));
					List<Object> data = new ArrayList<Object>();

					data.add(weekrow.get("port") + " " + weekrow.get("loaddate") + ":" + weekrow.get("moves"));
					data.add(weekrow.get("moves"));
					portdata.add(data);

				}

				bean.setLinechartdata(portdata);
				bean.setNoofmoves(total);
				piedata.add(total);
				list.add(bean);
			}
			
			try {
				
				auditLogDao.auditLogForInsertList("", "F0289", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();

		}

		return list;
	}

}