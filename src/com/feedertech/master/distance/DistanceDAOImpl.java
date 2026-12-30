package com.feedertech.master.distance;

import java.math.BigDecimal;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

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
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.vessel.VesselMasterMsgUtil;

@Repository
public class DistanceDAOImpl implements DistanceDAO {
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	//private final static Logger LOGGER = LoggerFactory.getLogger(DistanceDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@SuppressWarnings("deprecation")
	@Override
	public boolean addDistance(DistanceBean objDistanceBean) throws CustomException {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int val = 1;
		boolean isSuccess = false;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			try{
			String fromPort = objDistanceBean.getFromPort();
			String toPort = objDistanceBean.getToPort();
			int disMiles = objDistanceBean.getDisMiles();
			String bound = objDistanceBean.getBound();
			String disId = getId();
			String createdBy = userDetails.getUserId();
            System.out.println("disId++++++++++++++++++++++++++++++++++" +disId);
			val = jdbcTemplate.update(DistanceQueryUtil.sAddDistance, new Object[] { Integer.parseInt(disId),fromPort, toPort, disMiles, createdBy,bound });
		//	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForInsert(objDistanceBean, disId, userDetails.getUserId());
			auditLogDao.auditLogForInsert(objDistanceBean, userLog, null);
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
			prCode = jdbcTemplate.queryForObject(DistanceQueryUtil.getAutoIncrement, String.class);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in FY_CODE Generation", e);
		}
		return prCode;
	}
	@Override
	public boolean updateDistance(DistanceBean objDistanceBean) throws CustomException {
		boolean issuccess = false;
		int value = 1;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	     	String  getDisId = objDistanceBean.getdNo(); 
	     	DistanceBean oldData = getOldData(getDisId);
	     	System.out.println("idsssssssss"  +getDisId);
/*			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { objDistanceBean.getFromPort(), objDistanceBean.getToPort(), objDistanceBean.getDisMiles(), Integer.parseInt(objDistanceBean.getdNo()) };
*/
			value = jdbcTemplate.update(DistanceQueryUtil.sUpdateDistance, objDistanceBean.getFromPort(),objDistanceBean.getToPort(),objDistanceBean.getDisMiles(),objDistanceBean.getBound(), Integer.parseInt(objDistanceBean.getdNo()));
			//value = jdbcTemplate.update(DistanceQueryUtil.sUpdateDistance, params, types);
			issuccess = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForUpdate(oldData, objDistanceBean, getDisId, userDetails.getUserId());
			auditLogDao.auditLogForUpdate(oldData, objDistanceBean, userLog, null);

		}

		catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issuccess;
	}
	
	
	public DistanceBean getOldData(String getDisId) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			DistanceBean obj = jdbcTemplate.queryForObject(DistanceQueryUtil.getauditdata, new Object[] { Integer.parseInt(getDisId) },
					new BeanPropertyRowMapper<DistanceBean>(DistanceBean.class));
			return obj;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting obj");
		}
	}

	@Override
	public DistanceBean getdistanceValues(String dNo) throws CustomException {
		DistanceBean objBean = new DistanceBean();
		List<DistanceBean> distanceList = new ArrayList<DistanceBean>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { Integer.parseInt(dNo) };
			//Map row = jdbcTemplate.queryForMap(DistanceQueryUtil.sEditDistance, params, types);
			Map row = jdbcTemplate.queryForMap(DistanceQueryUtil.sEditDistance, new Object[] { Integer.parseInt(dNo) });
			objBean.setFromPort((String) row.get("fromPort"));
			objBean.setToPort((String) row.get("toPort"));
			objBean.setDisMiles(((BigDecimal) row.get("disMiles")).intValue());
			objBean.setBound((String) row.get("bound"));
			objBean.setisEdit(true);
			distanceList.add(objBean);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getList", e);
			throw new CustomException(VesselMasterMsgUtil.ERROR_ADD);
		}
		return objBean;
	}

	@Override
	public List<DistanceBean> getDistanceList(int limit, int offset) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<DistanceBean> lDistanceBean = jdbcTemplate.query(DistanceQueryUtil.sGetDistanceValues, new BeanPropertyRowMapper<DistanceBean>(DistanceBean.class));
			
			try {
				DistanceBean beanLog = new DistanceBean();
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
	public DistanceResultBean getPort() {
		DistanceResultBean resultBean = new DistanceResultBean();
		List<DistanceBean> portList = new ArrayList<DistanceBean>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			portList = jdbcTemplate.query(DistanceQueryUtil.sPortDropDown, new BeanPropertyRowMapper<DistanceBean>(DistanceBean.class));
			resultBean.setPortList(portList);
			resultBean.setMessage("success");
		} catch (Exception e1) {
			//LOGGER.error("Error in ", e1);
			resultBean.setMessage("failure");
		}

		return resultBean;
	}

	@Override
	public boolean deleteDistance(String dNo) throws CustomException {

		boolean issucces = false;
		int value = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			DistanceBean oldData = getOldData(dNo);
			value = jdbcTemplate.update(DistanceQueryUtil.sDeleteDistanceDetail, Integer.parseInt(dNo));
			if (value != 0) {
				issucces = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForDelete(oldData,dNo, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldData, userLog, null);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}
	
	@Override
	public int getPortsDistance(String fromPort, String toPort) throws CustomException {
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		
		Integer distance = jdbcTemplate.queryForObject(DistanceQueryUtil.GET_PORTS_DISTANCE, new Object[] { fromPort, toPort }, Integer.class);
		
		return distance;
		
	}

}
