package com.feedertech.common.exportLog;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;

@Repository
public class ExportLogDAOImpl implements ExportLogDAO {
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public ExportLogBean InsertExportLog(ExportLogBean logbean) {
		ExportLogBean bean = new ExportLogBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		try {

			jdbcTemplate.update(ExportLogQueryUtil.INSERT_DTL, logbean.getFormcode(), logbean.getExporttype(), userId, logbean.getExportName());

		} catch (Exception e) {
			e.printStackTrace();

		}

		return logbean;
	}

}
