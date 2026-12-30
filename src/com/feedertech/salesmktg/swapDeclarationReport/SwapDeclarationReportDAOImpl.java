package com.feedertech.salesmktg.swapDeclarationReport;

import java.util.List;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLogDAO;

@Repository
public class SwapDeclarationReportDAOImpl implements SwapDeclarationReportDAO {

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<SwapDeclarationReportBean> getDFValues(SwapDeclarationReportBean bean) {
		List<SwapDeclarationReportBean> list = null;
		try {
			if (bean.getMonth().equalsIgnoreCase("1") || bean.getMonth().equalsIgnoreCase("2") || bean.getMonth().equalsIgnoreCase("3") || bean.getMonth().equalsIgnoreCase("4")
					|| bean.getMonth().equalsIgnoreCase("5") || bean.getMonth().equalsIgnoreCase("6") || bean.getMonth().equalsIgnoreCase("7")
					|| bean.getMonth().equalsIgnoreCase("8") || bean.getMonth().equalsIgnoreCase("9")) {
				String month = "0" + bean.getMonth();
				bean.setMonth(month);
			}
			list = jdbcTemplate.query(SwapDeclarationReportQueryUtil.GET_DF_VALUES, new Object[] { bean.getYear(), bean.getMonth() },
					new BeanPropertyRowMapper<>(SwapDeclarationReportBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public List<SwapDeclarationReportBean> getSWAPValues(SwapDeclarationReportBean bean) {
		List<SwapDeclarationReportBean> list = null;
		try {
			if (bean.getMonth().equalsIgnoreCase("1") || bean.getMonth().equalsIgnoreCase("2") || bean.getMonth().equalsIgnoreCase("3") || bean.getMonth().equalsIgnoreCase("4")
					|| bean.getMonth().equalsIgnoreCase("5") || bean.getMonth().equalsIgnoreCase("6") || bean.getMonth().equalsIgnoreCase("7")
					|| bean.getMonth().equalsIgnoreCase("8") || bean.getMonth().equalsIgnoreCase("9")) {
				String month = "0" + bean.getMonth();
				bean.setMonth(month);
			}
			String month = bean.getMonth() + "/";
			String year = bean.getYear();
			String yearMonth = month.concat(year);
			System.out.println(yearMonth);
			list = jdbcTemplate.query(SwapDeclarationReportQueryUtil.GET_SWAP_VALUES, new Object[] { yearMonth.trim(), yearMonth.trim() },
					new BeanPropertyRowMapper<>(SwapDeclarationReportBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

}
