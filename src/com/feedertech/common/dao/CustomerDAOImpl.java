package com.feedertech.common.dao;

import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.model.CustomerBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.CustomerQueryUtil;

@Repository
public class CustomerDAOImpl implements CustomerDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CustomerDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Override
	public List<CustomerBean> getcustomer(int limit, int offset) throws CustomException {
		List<CustomerBean> lCustomerBean = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lCustomerBean = jdbcTemplate.query(CustomerQueryUtil.GETCODESTANDARDALL, new BeanPropertyRowMapper<CustomerBean>(CustomerBean.class));

			return lCustomerBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CustomerQueryUtil.ERROR_ADD);
		}
	}

	@Override
	public List<CustomerBean> getPortPerformance(int limit, int offset) throws CustomException {
		List<CustomerBean> lCustomerBean = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lCustomerBean = jdbcTemplate.query(CustomerQueryUtil.GETCODESTANDALL, new BeanPropertyRowMapper<CustomerBean>(CustomerBean.class));

			return lCustomerBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CustomerQueryUtil.ERROR_ADD);
		}
	}

	@Override
	public List<CustomerBean> getLoadingDetails(int limit, int offset) throws CustomException {
		List<CustomerBean> lCustomerBean = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lCustomerBean = jdbcTemplate.query(CustomerQueryUtil.GETCALL, new BeanPropertyRowMapper<CustomerBean>(CustomerBean.class));

			return lCustomerBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CustomerQueryUtil.ERROR_ADD);
		}
	}

	@Override
	public List<CustomerBean> getPaymentDetails(int limit, int offset) throws CustomException {
		List<CustomerBean> lCustomerBean = null;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lCustomerBean = jdbcTemplate.query(CustomerQueryUtil.GETPAYMENT, new BeanPropertyRowMapper<CustomerBean>(CustomerBean.class));

			return lCustomerBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(CustomerQueryUtil.ERROR_ADD);
		}
	}

}
