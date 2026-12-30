package com.feedertech.master.country;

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
import org.springframework.dao.DuplicateKeyException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.costcentre.CostcentreDAOImpl;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.vessel.VesselMasterMsgUtil;

@Repository
public class CountryDAOImpl implements CountryDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(CostcentreDAOImpl.class);

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@SuppressWarnings("deprecation")
	@Override
	public boolean addCountry(CountryBean objCountryBean) throws CustomException {
		boolean issucces = false;
		int value = 0;
		String countryCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map parameters = new HashMap();
			countryCode = jdbcTemplate.queryForObject(CountryQueryUtil.getCountryIdAutoIncrement, String.class);
			try{
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { countryCode, objCountryBean.getConName(), objCountryBean.getConAbb(),
					objCountryBean.getPortAbb(), objCountryBean.getClientType(),objCountryBean.getRegion() };
			objCountryBean.setConId(countryCode);
			int i = jdbcTemplate.queryForInt(CountryQueryUtil.sCheckCountryAdd, new Object[] { objCountryBean.getConName() });
			if (i == 0) {
				value = jdbcTemplate.update(CountryQueryUtil.sInsertCountryDetails, params, types);
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForInsert(objCountryBean, countryCode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objCountryBean, userLog, null);			

			}
			}catch(DuplicateKeyException de){
				issucces=false;
			}

		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CommonMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public boolean updateCountry(CountryBean objCountryBean) throws CustomException {

		boolean issucces = false;
		int value = 0;
		String getConId = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			getConId = objCountryBean.getConId();
			CountryBean objportyBeanOld = getCountry(getConId);
			
			int i = jdbcTemplate.queryForInt(CountryQueryUtil.sCheckCountryUpdate, new Object[] { getConId, objCountryBean.getConName() });
			if (i == 0) {
				value = jdbcTemplate.update(CountryQueryUtil.sUpdatecountry, objCountryBean.getConName(), objCountryBean.getConAbb(), objCountryBean.getPortAbb(), objCountryBean.getClientType(),objCountryBean.getRegion(), getConId);
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForUpdate(objportyBeanOld, objCountryBean, getConId, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(objportyBeanOld, objCountryBean, userLog, null);
			}
		}

		catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CommonMsgUtil.ERROR_UPDATE);
		}
		return issucces;
	}
	
	public CountryBean getCountry(String getConId) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			CountryBean obj = jdbcTemplate.queryForObject(CountryQueryUtil.sEditCountry, new Object[] { getConId },
					new BeanPropertyRowMapper<>(CountryBean.class));
			return obj;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting obj");
		}
	}
	

	@Override
	public CountryBean getcountryValues(String conId) throws CustomException {
		CountryBean objBean = new CountryBean();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { conId };
			Map row = jdbcTemplate.queryForMap(CountryQueryUtil.sEditCountry, params, types);
			objBean.setConName((String) row.get("conName"));
			objBean.setConAbb((String) row.get("conAbb"));
			objBean.setPortAbb((String) row.get("portAbb"));
			objBean.setClientType((String) row.get("clientType"));
			objBean.setRegion((String) row.get("region"));
			objBean.setIsEdit(true);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getList", e);
			throw new CustomException(VesselMasterMsgUtil.ERROR_ADD);
		}
		return objBean;
	}

	@Override
	public List getCountry() {
		List lCountry = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CountryQueryUtil.sCountryDropDown);

			for (Map row : rows) {
				CountryBean bean = new CountryBean();
				bean.setConName((String) row.get("country_name"));
				lCountry.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getService", e);
		}
		return lCountry;
	}

	@Override
	public boolean deleteCountry(String counId) throws CustomException {

		boolean issucces = false;
		CountryBean objPortMaster = getCountry(counId);
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			value = jdbcTemplate.update(CountryQueryUtil.sDeleteCountryDetail, counId);

			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForDelete(objPortMaster, counId, userDetails.getUserId());
				auditLogDao.auditLogForDelete(objPortMaster, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CommonMsgUtil.ERROR_DELETE);
		}
		return issucces;
	}

	@Override
	public List<CountryBean> getCountryList(int limit, int offset) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<CountryBean> lCountryBean = jdbcTemplate.query(CountryQueryUtil.sGetCountryValues, new BeanPropertyRowMapper<>(
					CountryBean.class));
			
			try {
				CountryBean beanLog = new CountryBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
			return lCountryBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CommonMsgUtil.ERROR_LIST);
		}

	}

	@Override
	public CountryResultBean queryMasterInfo(CountryBean bean, String userId) {
		
		Boolean isSuccess = false;
	
		CountryResultBean Bean =new CountryResultBean();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String createdBy = userDetails.getUserId();
		
		 jdbcTemplate.update(CountryQueryUtil.updateLog, new Object[] { createdBy, bean.getQuerycheck()  });
		
		try {
			
	
          if(bean.getQuerycheck().startsWith("insert")){
			jdbcTemplate.update(bean.getQuerycheck());
			
          }
          else if (bean.getQuerycheck().startsWith("update")) {
        	  jdbcTemplate.update(bean.getQuerycheck());
        		
          }else{
        	  
         List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(bean.getQuerycheck());

  		Bean.setLgllist(rows1);
  		
    }
          Bean.setSuccess(true);
	        
			}
		catch (DataAccessException e) {
				e.printStackTrace();
				isSuccess = false;
				Bean.setSuccess(isSuccess);
				Bean.setMessage("Error in Execution :" + e.getMessage());
			}
			return Bean;
	}

}
