package com.feedertech.finance.reports.schedule.inventry;

import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;

@Repository
public class InventryDAOImpl implements InventryDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(InventryDAOImpl.class);
	@Autowired
	DataSource dataSource;

	@Override
	public List<InventryBean> getInventryList(String vesselCode) throws CustomException {
		List<InventryBean> lInventryBean = new ArrayList<InventryBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lInventryBean = jdbcTemplate.query(InventryQueryUtill.sGetInventryValues, new BeanPropertyRowMapper<InventryBean>(InventryBean.class),
					vesselCode);

		} catch (Exception e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return lInventryBean;
	}

}
