package com.feedertech.finance.invoice.deadfreight;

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
public class DeadFreightDAOImpl implements DeadFreightDAO {

	public static final Logger logger = LoggerFactory.getLogger(DeadFreightDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Override
	public List<DeadFreightBean> getCustomerList() {
		List<DeadFreightBean> customerList = new ArrayList<DeadFreightBean>();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			customerList = jdbcTemplate.query(DeadFreightQueryUtil.GETCUSTOMERLIST, new BeanPropertyRowMapper<DeadFreightBean>(DeadFreightBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error on customerList" + e);
		}

		return customerList;
	}

	@Override
	public List<DeadFreightBean> getVesselList() {
		// TODO Auto-generated method stub
		List<DeadFreightBean> vesselList = new ArrayList<DeadFreightBean>();
		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			vesselList = jdbcTemplate.query(DeadFreightQueryUtil.GETVESSELLIST, new BeanPropertyRowMapper<DeadFreightBean>(DeadFreightBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error on vesselList" + e);
		}
		return vesselList;
	}

	@Override
	public List<DeadFreightBean> getVoyageList(String vesselName) {
		// TODO Auto-generated method stub
		List<DeadFreightBean> voyageList = new ArrayList<DeadFreightBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			voyageList = jdbcTemplate.query(DeadFreightQueryUtil.GETVOYAGELIST, new BeanPropertyRowMapper<DeadFreightBean>(DeadFreightBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error on voyageList" + e);
		}
		return voyageList;
	}

	@Override
	public List<DeadFreightBean> getSlotList() {
		// TODO Auto-generated method stub
		List<DeadFreightBean> slotList = new ArrayList<DeadFreightBean>();

		try {

			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			slotList = jdbcTemplate.query(DeadFreightQueryUtil.GETSLOTLIST, new BeanPropertyRowMapper<DeadFreightBean>(DeadFreightBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error on slotList" + e);
		}
		return slotList;
	}

}
