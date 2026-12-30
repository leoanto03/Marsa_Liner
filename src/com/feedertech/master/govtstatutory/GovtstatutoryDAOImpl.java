package com.feedertech.master.govtstatutory;

import java.sql.Types;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
public class GovtstatutoryDAOImpl implements GovtstatutoryDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(GovtstatutoryDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@SuppressWarnings("deprecation")
	@Override
	public boolean addGovtstatutory(GovtstatutoryBean objGovtstatutoryBean) throws CustomException {
		boolean issucces = false;
		int value = 0;
		String getstatIdAutoIncrement = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map parameters = new HashMap();

			getstatIdAutoIncrement = jdbcTemplate.queryForObject(GovtstatutoryQueryUtil.getGovtStatIdAutoIncrement, String.class);

			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { getstatIdAutoIncrement, objGovtstatutoryBean.getName(), objGovtstatutoryBean.getDeptName(), objGovtstatutoryBean.getDesignation(), objGovtstatutoryBean.getCountryName(), objGovtstatutoryBean.getNature() };

			value = jdbcTemplate.update(GovtstatutoryQueryUtil.sInsertGovtStatDetails, params, types);
			if (value != 0) {
				issucces = true;
			}
		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public boolean updateGovtstatutory(GovtstatutoryBean objGovtstatutoryBean) throws CustomException {

		boolean issucces = false;
		int value = 0;
		String getstatId = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			getstatId = objGovtstatutoryBean.getStatutoryCode();
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { objGovtstatutoryBean.getName(), objGovtstatutoryBean.getDeptName(), objGovtstatutoryBean.getDesignation(), objGovtstatutoryBean.getCountryName(), objGovtstatutoryBean.getNature(), getstatId };

			value = jdbcTemplate.update(GovtstatutoryQueryUtil.sUpdateGovtStat, params, types);
			System.out.println("Update Value" + value);
			if (value != 0) {
				issucces = true;
			}
		}

		catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public boolean deleteGovtStatutory(String gsId) throws CustomException {

		boolean issucces = false;
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			value = jdbcTemplate.update(GovtstatutoryQueryUtil.sDeleteGovtStatDetail, gsId);

			if (value != 0) {
				issucces = true;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public List<GovtstatutoryBean> getGovtStatutoryList(int limit, int offset) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<GovtstatutoryBean> lGovtstatutoryBean = jdbcTemplate.query(GovtstatutoryQueryUtil.sGetGovtstatutoryValues, new BeanPropertyRowMapper<GovtstatutoryBean>(GovtstatutoryBean.class));
			return lGovtstatutoryBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public GovtstatutoryResultBean getDepartment() {
		GovtstatutoryResultBean resultBean = new GovtstatutoryResultBean();
		List<GovtstatutoryBean> departmentList = new ArrayList<GovtstatutoryBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			departmentList = jdbcTemplate.query(GovtstatutoryQueryUtil.sDepartmentDropDown, new BeanPropertyRowMapper<GovtstatutoryBean>(GovtstatutoryBean.class));
			resultBean.setDepartmentList(departmentList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public GovtstatutoryResultBean getCountry() {
		GovtstatutoryResultBean resultBean = new GovtstatutoryResultBean();
		List<GovtstatutoryBean> countryList = new ArrayList<GovtstatutoryBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			countryList = jdbcTemplate.query(GovtstatutoryQueryUtil.sCountryDropDown, new BeanPropertyRowMapper<GovtstatutoryBean>(GovtstatutoryBean.class));
			resultBean.setCountryList(countryList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public GovtstatutoryResultBean getNature() {
		GovtstatutoryResultBean resultBean = new GovtstatutoryResultBean();
		List<GovtstatutoryBean> natureList = new ArrayList<GovtstatutoryBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			natureList = jdbcTemplate.query(GovtstatutoryQueryUtil.sCountryDropDown, new BeanPropertyRowMapper<GovtstatutoryBean>(GovtstatutoryBean.class));
			resultBean.setNatureList(natureList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

}