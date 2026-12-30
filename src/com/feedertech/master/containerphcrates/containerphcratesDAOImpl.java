package com.feedertech.master.containerphcrates;

import java.math.BigDecimal;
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
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.CompanyDetails.CompanyDetailsMsgUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class containerphcratesDAOImpl implements containerphcratesDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(containerphcratesDAOImpl.class);

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@SuppressWarnings("deprecation")
	// Locaton DropDown
	@Override
	public List getlocation() {
		List lcontainerphcratesBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(containerphcratesQueryUtil.sLocationDropDown);
			for (Map row : rows) {
				containerphcratesBean bean = new containerphcratesBean();
				bean.setLocation((String) row.get("companycode"));
				bean.setLocationname((String) row.get("location"));
				lcontainerphcratesBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVessel", e);
		}
		return lcontainerphcratesBean;
	}

	// Container Type Drop Down
	@Override
	public List getcontainertype() {
		List lcontainerphcratesBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(containerphcratesQueryUtil.sContainerTypeDropDown);
			for (Map row : rows) {
				containerphcratesBean bean = new containerphcratesBean();
				bean.setContainertype((String) row.get("containertype"));
				lcontainerphcratesBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVessel", e);
		}
		return lcontainerphcratesBean;
	}

	// PortISOCode Drop Down
	@Override
	public List getportisocode() {
		List lcontainerphcratesBean = new ArrayList();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(containerphcratesQueryUtil.sPortISOCode);
			for (Map row : rows) {
				containerphcratesBean bean = new containerphcratesBean();
				bean.setPortid((String) row.get("portid"));
				bean.setPortisocode((String) row.get("portisocode"));
				lcontainerphcratesBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVessel", e);
		}
		return lcontainerphcratesBean;
	}

	// Populate Grid
	@Override
	public List<containerphcratesBean> getcontainerphcratesList(int limit, int offset) {
		List<containerphcratesBean> lcontainerphcratesBean = new ArrayList<containerphcratesBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(containerphcratesQueryUtil.sViewcontainerphcrates);
			for (Map row : rows) {
				containerphcratesBean objcontainerphcratesBean = new containerphcratesBean();
				objcontainerphcratesBean.setPhc_rate_id((String) row.get("phc_rate_id"));
				objcontainerphcratesBean.setContainertype((String) row.get("containertype"));
				objcontainerphcratesBean.setLocation((String) row.get("location"));
				objcontainerphcratesBean.setLocationname((String) row.get("locationname"));
				objcontainerphcratesBean.setService((String) row.get("service"));
				BigDecimal bdrate = (BigDecimal) row.get("rate");
				double drate = bdrate.doubleValue();
				objcontainerphcratesBean.setRate(drate);
				objcontainerphcratesBean.setDescr((String) row.get("descr"));
				objcontainerphcratesBean.setPortisocode((String) row.get("portid"));
				lcontainerphcratesBean.add(objcontainerphcratesBean);
			}
			
			try {
				containerphcratesBean beanLog = new containerphcratesBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getcontainerphcratesList", e);
		}
		return lcontainerphcratesBean;
	}

	// Container PHC Rates Add
	@Override
	public boolean addContainerPHCRate(List<containerphcratesBean> objcontainerphcratesBean, String userId) throws CustomException {
		boolean isAdded = false;
		String description;
		String containerCode = "";
		try {
				for (int i = 0; i < objcontainerphcratesBean.size(); i++) {
				String phc_rate_id 	=objcontainerphcratesBean.get(i).getPhc_rate_id();
				String containerid = objcontainerphcratesBean.get(i).getContainertype().trim().toUpperCase();
				String location = objcontainerphcratesBean.get(i).getLocation().trim().toUpperCase();
				String service = objcontainerphcratesBean.get(i).getService().trim().toUpperCase();
				double Rate = (objcontainerphcratesBean.get(i)).getRate();
				BigDecimal bdRate = new BigDecimal(Rate);
				if (objcontainerphcratesBean.get(i).getDescr() == null) {
					description = "";
				} else {
					description = objcontainerphcratesBean.get(i).getDescr().trim().toUpperCase();
				}
				String portcode = objcontainerphcratesBean.get(i).getPortid().trim();
				NamedParameterJdbcTemplate namedjdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				containerCode = jdbcTemplate.queryForObject(containerphcratesQueryUtil.CONTAINER_CODE, String.class);
				Map parameters = new HashMap();
				
				parameters.put("containerCode", containerCode);
				parameters.put("containerId", containerid);
				parameters.put("location", location);
				parameters.put("service", service);
				parameters.put("rate", bdRate);
				parameters.put("descr", description);
				parameters.put("portisocode", portcode);
				parameters.put("userid", userId);
				namedjdbcTemplate.update(containerphcratesQueryUtil.sAddContainerPHCRate, parameters);
				isAdded = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForInsert(objcontainerphcratesBean.get(i), containerCode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objcontainerphcratesBean.get(i), userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCompanyDetails", e);
			throw new CustomException(CompanyDetailsMsgUtil.ERROR_ADD);
		}
		return isAdded;
	}

	// Container PHC Rates Edit
	@Override
	public containerphcratesBean editContainerPHCRate(String phc_rate_id) throws CustomException {
		containerphcratesBean objcontainerphcratesBean = new containerphcratesBean();
		String containertype="";
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { phc_rate_id };
			Map row = jdbcTemplate.queryForMap(containerphcratesQueryUtil.sEditContainerPHCRate, params, types);
			objcontainerphcratesBean.setPhc_rate_id((String) row.get("phc_rate_id"));
			objcontainerphcratesBean.setContainerId((String) row.get("containerId"));
			objcontainerphcratesBean.setLocation((String) row.get("location"));
			objcontainerphcratesBean.setDescr((String) row.get("descr"));
			BigDecimal bdrate = (BigDecimal) row.get("rate");
			double drate = bdrate.doubleValue();
			objcontainerphcratesBean.setRate(drate);
			objcontainerphcratesBean.setService((String) row.get("service"));
			objcontainerphcratesBean.setPortid((String) row.get("portid"));
			objcontainerphcratesBean.setEdit(true);
			objcontainerphcratesBean.setContainertype(containertype);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in editCompanyDetails", e);
			throw new CustomException(CompanyDetailsMsgUtil.ERROR_ADD);
		}
		return objcontainerphcratesBean;
	}

	// Container PHC Rates Update
	@Override
	public boolean updateContainerPHCRate(containerphcratesBean objcontainerphcratesBean, String userId) throws CustomException {
		boolean isAdded = false;
		int i = 1;
		try {
			String phcrateid = objcontainerphcratesBean.getPhc_rate_id();
			containerphcratesBean oldBean = editContainerPHCRate(phcrateid);
			double rate = objcontainerphcratesBean.getRate();
			BigDecimal bdrate = new BigDecimal(rate);
			String location = objcontainerphcratesBean.getLocation();
			String service = objcontainerphcratesBean.getService();
			String Desc = objcontainerphcratesBean.getDescr();
			NamedParameterJdbcTemplate namedjdbcTemplate = new NamedParameterJdbcTemplate(dataSource);
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map parameters = new HashMap();
			parameters.put("phc_rate_id", phcrateid);
			parameters.put("rate", rate);
			parameters.put("location", location);
			parameters.put("service", service);
			parameters.put("descr", Desc);
			parameters.put("userid", userId);
			namedjdbcTemplate.update(containerphcratesQueryUtil.sUpdateContainerPHCRate, parameters);
			isAdded = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForUpdate(oldBean, objcontainerphcratesBean,objcontainerphcratesBean.getPhc_rate_id(), userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldBean, objcontainerphcratesBean, userLog, null);
		
		} catch (DataAccessException e) {
			//LOGGER.error("Error in updateCompanyDetail", e);
			// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return isAdded;
	}

	// Container PHC Rates Delete
	@Override
	public boolean deleteContainerPHCRate(String phcrateid) throws CustomException {
		int val = 1;
		boolean isDeleted = false;
		containerphcratesBean objcontainerphcratesBean ;
		objcontainerphcratesBean = editContainerPHCRate(phcrateid);
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			val = jdbcTemplate.update(containerphcratesQueryUtil.sDeleteContainerPHCRate, phcrateid);
			isDeleted = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(objcontainerphcratesBean, objcontainerphcratesBean.getPhc_rate_id(), userDetails.getUserId());
			auditLogDao.auditLogForDelete(objcontainerphcratesBean, userLog, null);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in deleteCompanyDetail", e);
			throw new CustomException(CompanyDetailsMsgUtil.ERROR_DELETE);
		}
		return isDeleted;
	}
}
