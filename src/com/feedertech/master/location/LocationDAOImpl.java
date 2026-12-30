package com.feedertech.master.location;

import java.sql.Types;
import java.util.ArrayList;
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
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.vessel.VesselMasterMsgUtil;

@Repository
public class LocationDAOImpl implements LocationDAO {
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	//private final static Logger LOGGER = LoggerFactory.getLogger(LocationDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@SuppressWarnings("deprecation")
	@Override
	public boolean addDistance(LocationBean objDistanceBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int val = 1;
		boolean isSuccess = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			try{
			String locationCode = objDistanceBean.getLocationCode();
			String locationName = objDistanceBean.getLocationName();
			String countryId = objDistanceBean.getCountryId();
			String createdBy = userDetails.getUserId();
			String locId = getId();
			val = jdbcTemplate.update(LocationQueryUtil.sAddLocation, new Object[] { locId, locationName, countryId, createdBy });
		//	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		/*	UserLog userLog = userlogDao.userLogForInsert(objDistanceBean, disId, userDetails.getUserId());
			auditLogDao.auditLogForInsert(objDistanceBean, userLog, null);*/
			isSuccess = true;
			}catch(DuplicateKeyException de){
				isSuccess=false;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCostCentre", e);

		}
		return isSuccess;
	}

	private String getId() {
		// TODO Auto-generated method stub
		String prCode = "";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			prCode = jdbcTemplate.queryForObject(LocationQueryUtil.getAutoIncrement, String.class);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in FY_CODE Generation", e);
		}
		return prCode;
	}
	@Override
	public boolean updateDistance(LocationBean objDistanceBean) throws CustomException {
		boolean issuccess = false;
		int value = 1;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	     	String  getDisId = objDistanceBean.getLocationCode(); 
	   //  	LocationBean oldData = getOldData(getDisId);
	     	System.out.println("idsssssssss"  +getDisId);

		value = jdbcTemplate.update(LocationQueryUtil.sUpdateDistance, objDistanceBean.getLocationName(),objDistanceBean.getCountryId(),userDetails.getUserId(),objDistanceBean.getLocationCode());
	
			issuccess = true;
			/*UserLog userLog = userlogDao.userLogForUpdate(oldData, objDistanceBean, getDisId, userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldData, objDistanceBean, userLog, null);*/

		}

		catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issuccess;
	}
	
	
	/*public LocationBean getOldData(String getDisId) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			LocationBean obj = jdbcTemplate.queryForObject(LocationQueryUtil.getauditdata, new Object[] { Integer.parseInt(getDisId) },
					new BeanPropertyRowMapper<LocationBean>(LocationBean.class));
			return obj;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting obj");
		}
	}*/

	@Override
	public LocationBean getdistanceValues(String locationCode) throws CustomException {
		LocationBean objBean = new LocationBean();
		List<LocationBean> distanceList = new ArrayList<LocationBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { locationCode };
			//Map row = jdbcTemplate.queryForMap(DistanceQueryUtil.sEditDistance, params, types);
			Map row = jdbcTemplate.queryForMap(LocationQueryUtil.sEditLocation, new Object[] { locationCode });
			objBean.setLocationCode((String) row.get("locationCode"));
			objBean.setLocationName((String) row.get("locationName"));
			objBean.setCountryId((String) row.get("countryId"));
			
			objBean.setEdit(true);
			distanceList.add(objBean);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getList", e);
			throw new CustomException(VesselMasterMsgUtil.ERROR_ADD);
		}
		return objBean;
	}

	@Override
	public List<LocationBean> getDistanceList(int limit, int offset) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<LocationBean> lDistanceBean = jdbcTemplate.query(LocationQueryUtil.sGetLocationValues, new BeanPropertyRowMapper<LocationBean>(LocationBean.class));
		
			try {
				LocationBean beanLog = new LocationBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
			return lDistanceBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	
	@Override
	public boolean deleteDistance(String locationCode) throws CustomException {

		boolean issucces = false;
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		//	LocationBean oldData = getOldData(locationCode);
			value = jdbcTemplate.update(LocationQueryUtil.sDeleteDistanceDetail,locationCode);
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				/*UserLog userLog = userlogDao.userLogForDelete(oldData,dNo, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldData, userLog, null);*/
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

}
