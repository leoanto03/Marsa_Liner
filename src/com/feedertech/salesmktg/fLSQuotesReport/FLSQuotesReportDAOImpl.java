package com.feedertech.salesmktg.fLSQuotesReport;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;

@Repository
public class FLSQuotesReportDAOImpl implements FLSQuotesReportDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(FLSQuotesReportDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public FLSQuotesReportBean getReportData(FLSQuotesReportBean bean) {
		List<FLSQuotesReportBean> list = new ArrayList<FLSQuotesReportBean>();
		FLSQuotesReportBean result = new FLSQuotesReportBean();
		try {
			String pol = bean.getPol();
			String pod = bean.getPod();
			String validFrom = bean.getValidFrom();
			String validTo = bean.getValidTo();
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(FLSQuotesReportQueryUtil.loadings,
					new Object[] { pol, pod, validFrom, validTo });

			for (Map row : rows) {
				FLSQuotesReportBean obj = new FLSQuotesReportBean();
				obj.setPol(pol);
				obj.setPod(pod);
				obj.setMlo(checkData(String.valueOf(row.get("mlo"))));
				obj.setD20Rate(checkData(String.valueOf(row.get("D20rate"))));
				obj.setD20Qty(checkData(String.valueOf(row.get("D20q"))));
				obj.setAvgRate(checkData(String.valueOf(row.get("D20Avg"))));
				obj.setTeus(checkData(String.valueOf(row.get("totalteus"))));
				list.add(obj);
			}

			List<Map<String, Object>> rowss = jdbcTemplate.queryForList(FLSQuotesReportQueryUtil.TotalLoad, new Object[] { pol, pod, validFrom,
					validTo });
			String totalavg = "";
			for (Map row : rowss) {
				totalavg = String.valueOf(row.get("totalavg"));
			}
			result.setDetails(list);
			result.setPol(checkData(pol));
			result.setPod(checkData(pod));
			result.setTotalAvg(checkData(totalavg));

		} catch (Exception e) {
			e.printStackTrace();

		}
		try {
			auditLogDao.auditLogForInsertList("","F0226","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return result;
		
	}

	public String checkData(String value) {
		value = value == null || value.equals("null") || value.isEmpty() ? "" : value;
		return value;
	}
}
