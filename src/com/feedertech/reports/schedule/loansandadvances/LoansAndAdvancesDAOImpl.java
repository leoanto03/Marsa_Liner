package com.feedertech.reports.schedule.loansandadvances;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Repository
public class LoansAndAdvancesDAOImpl implements LoansAndAdvancesDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(LoansAndAdvancesDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Override
	public List<SelectivityBean> getDepartmentList() {
		List<SelectivityBean> lDepartmentList = new ArrayList<SelectivityBean>();
		try {

			lDepartmentList = jdbcTemplate.query(LoansAndAdvancesQueryUtil.GET_DEPARTMENT_LIST, new BeanPropertyRowMapper<SelectivityBean>(
					SelectivityBean.class));
		} catch (DataAccessException e) {

		}
		return lDepartmentList;
	}

	@Override
	public List<SelectivityBean> getCustomerList() {
		List<SelectivityBean> lCustomerList = new ArrayList<SelectivityBean>();
		try {

			lCustomerList = jdbcTemplate.query(LoansAndAdvancesQueryUtil.GET_CUSTOMER_LIST, new BeanPropertyRowMapper<SelectivityBean>(
					SelectivityBean.class));
		} catch (DataAccessException e) {

		}
		return lCustomerList;
	}

	@Override
	public List<SelectivityBean> getSupplierList() {
		List<SelectivityBean> lSupplierList = new ArrayList<SelectivityBean>();
		try {

			lSupplierList = jdbcTemplate.query(LoansAndAdvancesQueryUtil.GET_SUPPLIER_LIST, new BeanPropertyRowMapper<SelectivityBean>(
					SelectivityBean.class));
		} catch (DataAccessException e) {

		}
		return lSupplierList;
	}

	@Override
	public LoansAndAdvancesResultBean getEmployeeList(String department) throws CustomException {
		LoansAndAdvancesResultBean loansAndAdvancesResultBean = new LoansAndAdvancesResultBean();
		List<LoansAndAdvancesBean> employeeList = new ArrayList<LoansAndAdvancesBean>();
		try {

			employeeList = jdbcTemplate.query(LoansAndAdvancesQueryUtil.GET_EMPLOYEE_LIST, new BeanPropertyRowMapper<LoansAndAdvancesBean>(
					LoansAndAdvancesBean.class), department);
			loansAndAdvancesResultBean.setEmployeeList(employeeList);
		} catch (DataAccessException e) {
			System.out.println(e);
			//LOGGER.error("Error in employee list ", e);
			throw new CustomException("Error in loansAdvances list");
		}
		return loansAndAdvancesResultBean;
	}

	@Override
	public List<LoansAndAdvancesBean> generateLAReport(LoansAndAdvancesBean objLoansAndAdvancesBean) {
		List<LoansAndAdvancesBean> lLAList = new ArrayList<LoansAndAdvancesBean>();
		int advance = 2001;
		try {
			if (objLoansAndAdvancesBean.getCategory().equals("loan")) {
				lLAList = jdbcTemplate.query(LoansAndAdvancesQueryUtil.GET_LA_REPORT, new Object[] { (objLoansAndAdvancesBean.getEmployee()) },
						new BeanPropertyRowMapper<LoansAndAdvancesBean>(LoansAndAdvancesBean.class));
			} else if (objLoansAndAdvancesBean.getCategory().equals("advance")) {
				lLAList = jdbcTemplate.query(LoansAndAdvancesQueryUtil.GET_LA_ADVANCE_REPORT, new BeanPropertyRowMapper<LoansAndAdvancesBean>(
						LoansAndAdvancesBean.class));
			} else if (objLoansAndAdvancesBean.getCategory().equals("customer")) {
				lLAList = jdbcTemplate.query(LoansAndAdvancesQueryUtil.GET_LA_CUSTOMER_REPORT,
						new Object[] { (objLoansAndAdvancesBean.getCustomer()) }, new BeanPropertyRowMapper<LoansAndAdvancesBean>(
								LoansAndAdvancesBean.class));
			} else if (objLoansAndAdvancesBean.getCategory().equals("supplier")) {
				lLAList = jdbcTemplate.query(LoansAndAdvancesQueryUtil.GET_LA_SUPPLIER_REPORT, new Object[] {
						(objLoansAndAdvancesBean.getSupplier()), advance }, new BeanPropertyRowMapper<LoansAndAdvancesBean>(
						LoansAndAdvancesBean.class));
			}

		} catch (DataAccessException e) {

		}
		return lLAList;
	}

}
