package com.feedertech.master.schedulertab;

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

import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;

@Repository
public class SchedulertabDAOImpl implements SchedulertabDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(SchedulertabDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Override
	public List<SchedulertabBean> getschedulertabList(int limit, int offset) throws CustomException {
		List<SchedulertabBean> lschedulertabBean = new ArrayList<SchedulertabBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lschedulertabBean = jdbcTemplate.query(SchedulertabQueryUtil.GETSCHEDULERTABSAMPLEALL, new BeanPropertyRowMapper<SchedulertabBean>(SchedulertabBean.class));

			return lschedulertabBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Schedulertab", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public List<SchedulertabBean> getschedulertab2List(int limit, int offset) throws CustomException {
		List<SchedulertabBean> lschedulertab2Bean = new ArrayList<SchedulertabBean>();
		// TODO Auto-generated method stub
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lschedulertab2Bean = jdbcTemplate.query(SchedulertabQueryUtil.GETSCHEDULERTAB1SAMPLEALL, new BeanPropertyRowMapper<SchedulertabBean>(SchedulertabBean.class));

			return lschedulertab2Bean;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Schedulertab", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);

		}

	}

	@Override
	public List<SchedulertabBean> getschedulertab3List(int limit, int offset) throws CustomException {
		List<SchedulertabBean> lschedulertab3Bean = new ArrayList<SchedulertabBean>();
		// TODO Auto-generated method stub
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lschedulertab3Bean = jdbcTemplate.query(SchedulertabQueryUtil.GETSCHEDULERTAB2SAMPLEALL, new BeanPropertyRowMapper<SchedulertabBean>(SchedulertabBean.class));

			return lschedulertab3Bean;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Schedulertab", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);

		}

	}

	@Override
	public List<SchedulertabBean> getschedulertab4List(int limit, int offset) throws CustomException {
		List<SchedulertabBean> lschedulertab4Bean = new ArrayList<SchedulertabBean>();
		// TODO Auto-generated method stub
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lschedulertab4Bean = jdbcTemplate.query(SchedulertabQueryUtil.GETSCHEDULERTAB3SAMPLEALL, new BeanPropertyRowMapper<SchedulertabBean>(SchedulertabBean.class));

			return lschedulertab4Bean;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Schedulertab", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);

		}

	}

}
