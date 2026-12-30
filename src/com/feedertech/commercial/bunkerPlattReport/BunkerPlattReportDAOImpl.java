package com.feedertech.commercial.bunkerPlattReport;

import java.util.ArrayList;
import java.util.List;

//import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Repository
public class BunkerPlattReportDAOImpl implements BunkerPlattReportDAO {
//	//private final static Logger LOGGER = Logger.getLogger(BunkerPlattReportDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Override
	public List<BunkerPlattReportBean> getList(BunkerPlattReportBean bean) throws CustomException {
		// TODO Auto-generated method stub
		List<BunkerPlattReportBean> objbean = new ArrayList<>();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		String whereCond = "";
		try {
			
			if (bean.getPort() != null && !bean.getPort().isEmpty()) {
				whereCond = whereCond + " and  port='" + bean.getPort() + "'";
			}
			if (bean.getFromDate() != null && !bean.getFromDate().isEmpty()) {
				whereCond = whereCond + " and  from_date::Date >= to_date('" + bean.getFromDate() + "','dd/mm/yyyy')";
			}
			if (bean.getToDate() != null && !bean.getToDate().isEmpty()) {
				whereCond = whereCond + " and from_date::Date <= to_date('" + bean.getToDate() + "','dd/mm/yyyy')";
			}
			objbean = jdbcTemplate.query(BunkerPlattReportQueryUtil.VIEW_LIST  + whereCond ,
					new BeanPropertyRowMapper<>(BunkerPlattReportBean.class));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			auditLogDao.auditLogForInsertList("","F3608","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return objbean;
	}
}
