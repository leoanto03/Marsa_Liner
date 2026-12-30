package com.feedertech.finance.transaction.accountpayable.monthlydisbursement;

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

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.reports.sailings.SailingsReportDAOImpl;

@Repository
public class MonthlyDisbursementDAOImpl implements MonthlyDisbursementDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(SailingsReportDAOImpl.class);
	/*
	 * @Autowired DataSource dataSource;
	 * 
	 * @Autowired JdbcTemplate jdbcTemplate;
	 */
	@Autowired
	DataSource dataSource;

	@Override
	public List<SelectivityBean> getVendorList() {
		List<SelectivityBean> companyList = new ArrayList<SelectivityBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<SelectivityBean> companyList1 = new ArrayList<SelectivityBean>();
			List<SelectivityBean> companyList2 = new ArrayList<SelectivityBean>();
			SelectivityBean selObj = new SelectivityBean();
			/*
			 * selObj.setId("C0000"); selObj.setText("ALL");
			 * companyList1.add(selObj);
			 */
			companyList2 = jdbcTemplate.query(MonthlyDisbursementQueryUtil.GET_VENDOR, new BeanPropertyRowMapper<SelectivityBean>(SelectivityBean.class));
			companyList.addAll(companyList1);
			companyList.addAll(companyList2);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return companyList;
	}

	@Override
	public List<MonthlyDisbursementBean> getMonthlyDisbursementGroupList(MonthlyDisbursementBean monthlyDisbursementBean) {
		List<MonthlyDisbursementBean> monthlyDisbursementBeanList = new ArrayList<MonthlyDisbursementBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println("vendor code :" + monthlyDisbursementBean.getVendorCode());
			System.out.println("from dt :" + monthlyDisbursementBean.getFromDate());
			System.out.println("to dt :" + monthlyDisbursementBean.getToDate());
			String whrCondition = "";
			boolean ifand = false;
			if (monthlyDisbursementBean.getVendorCode() != null && !monthlyDisbursementBean.getVendorCode().isEmpty() && !monthlyDisbursementBean.getVendorCode().equals("C0000")) {
				whrCondition = whrCondition + " vendor_code='" + monthlyDisbursementBean.getVendorCode() + "' ";
				ifand = true;
			}

			if (monthlyDisbursementBean.getFromDate() != null && !monthlyDisbursementBean.getFromDate().isEmpty()) {
				if (ifand) {
					whrCondition = whrCondition + " and ";
				}
				whrCondition = whrCondition + " JOURNAL_DATE>=to_Date('" + monthlyDisbursementBean.getFromDate().trim() + "','dd/mm/yyyy') ";
				if (monthlyDisbursementBean.getToDate() != null && !monthlyDisbursementBean.getToDate().isEmpty()) {
					whrCondition = whrCondition + " and JOURNAL_DATE<=to_Date('" + monthlyDisbursementBean.getToDate().trim() + "','dd/mm/yyyy') ";
				}
			}

			whrCondition = whrCondition + "  group by VENDOR_NAME, VENDOR_CODE ORDER BY VENDOR_NAME";
			System.out.println("sailingCont :" + whrCondition);
			monthlyDisbursementBeanList = jdbcTemplate.query(MonthlyDisbursementQueryUtil.GET_MONTHLY_DISBUR_GROUP + whrCondition, new BeanPropertyRowMapper<MonthlyDisbursementBean>(MonthlyDisbursementBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return monthlyDisbursementBeanList;
	}

	@Override
	public List<MonthlyDisbursementBean> getMonthlyDisbursementList(MonthlyDisbursementBean monthlyDisbursementBean) {
		List<MonthlyDisbursementBean> monthlyDisbursementBeanList = new ArrayList<MonthlyDisbursementBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			System.out.println("vendor code: " + monthlyDisbursementBean.getVendorCode());
			monthlyDisbursementBeanList = jdbcTemplate.query(MonthlyDisbursementQueryUtil.GET_MONTHLY_DISBUR_LIST, new Object[] { monthlyDisbursementBean.getVendorCode() }, new BeanPropertyRowMapper<MonthlyDisbursementBean>(MonthlyDisbursementBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get company List", e);
		}
		return monthlyDisbursementBeanList;
	}

	@Override
	public List<MonthlyDisbursementBean> getExcelExportDataList(MonthlyDisbursementBean monthlyDisbursementBean) {
		List<MonthlyDisbursementBean> objMonthlyDisbursementBeanList = new ArrayList<MonthlyDisbursementBean>();
		try {
			List<MonthlyDisbursementBean> monthlyDisbursementBeanList = getMonthlyDisbursementGroupList(monthlyDisbursementBean);

			for (MonthlyDisbursementBean objMonthlyDisbursementBean : monthlyDisbursementBeanList) {
				MonthlyDisbursementBean monthlyDisbursementBean1 = objMonthlyDisbursementBean;
				monthlyDisbursementBean1.setMonthlyDisbursementBeanList(getMonthlyDisbursementList(objMonthlyDisbursementBean));
				objMonthlyDisbursementBeanList.add(monthlyDisbursementBean1);
			}
		} catch (DataAccessException e) {
		}
		return objMonthlyDisbursementBeanList;
	}

}
