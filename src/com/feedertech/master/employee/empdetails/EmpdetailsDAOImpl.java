package com.feedertech.master.employee.empdetails;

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
public class EmpdetailsDAOImpl implements EmpdetailsDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(EmpdetailsDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@SuppressWarnings("deprecation")
	@Override
	public List<EmpdetailsBean> getEmpdetailsList(int limit, int offset) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<EmpdetailsBean> lEmpdetailsBean = jdbcTemplate.query(EmpdetailsQueryUtil.sGetEmpdetailsValues, new BeanPropertyRowMapper<EmpdetailsBean>(EmpdetailsBean.class));
			return lEmpdetailsBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}
}