package com.feedertech.master.port;

import java.sql.Types;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.TransactionCallbackWithoutResult;
import org.springframework.transaction.support.TransactionTemplate;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.Integration.GFSVoyageIntegrationDAO;
import com.feedertech.master.user.UserDetail;

@Repository
public class PortMasterDAOImpl implements PortMasterDAO {

	private final static Logger LOGGER = LoggerFactory.getLogger(PortMasterDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	GFSVoyageIntegrationDAO gfsvoyageintegrationDAO;

	/** Used by the Query Editor to run a multi-statement script atomically. */
	@Autowired
	PlatformTransactionManager transactionManager;

	/** First table named in a FROM clause, used to guess an INSERT target. */
	private static final Pattern FROM_TABLE = Pattern.compile(
			"(?is)\\bFROM\\s+([A-Za-z_][A-Za-z0-9_]*(?:\\.[A-Za-z_][A-Za-z0-9_]*)?)");

	@SuppressWarnings("deprecation")
	@Override
	public List<PortMasterBean> getPortMasterList() throws CustomException {
		List<PortMasterBean> ObjPortMasterList = new ArrayList<>();
		try {
			ObjPortMasterList = jdbcTemplate.query(PortMasterQueryUtil.GET_PORT_MASTER_LIST, new BeanPropertyRowMapper<>(
					PortMasterBean.class));

			try {
				PortMasterBean beanLog = new PortMasterBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			return ObjPortMasterList;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
		}
	}

	@Override
	public List<PortMasterBean> getPortMasterListExcel() throws CustomException {
		List<PortMasterBean> ObjPortMasterListExcel = new ArrayList<>();
		try {
			ObjPortMasterListExcel = jdbcTemplate.query(PortMasterQueryUtil.GET_PORT_MASTER_INFO_EXCEL, new BeanPropertyRowMapper<>(
					PortMasterBean.class));
			return ObjPortMasterListExcel;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
		}
	}

	@Override
	public boolean addPortMasterInfo(PortMasterBean objPortMasInfo, String userId) throws CustomException {
		boolean isAdded = false;
		int portType = 0;
		int row1 = 1;
		boolean isExistPort = isPortCodeExist(objPortMasInfo);
		if (!isExistPort) {
			System.out.println("port status::" + objPortMasInfo.getPortStatus());
			if (objPortMasInfo.getPortStatus().equalsIgnoreCase("Y")) {
				objPortMasInfo.setPortStatus("Y");
			} else {
				objPortMasInfo.setPortStatus("N");
			}

			String portCode = objPortMasInfo.getPortCode().toUpperCase();
			System.out.println("port code +++++++++++++" + portCode);
			String portName = objPortMasInfo.getPortName().toUpperCase();
			System.out.println("port name +++++++++++++" + portName);
			String portDesc = objPortMasInfo.getPortDesc().toUpperCase();
			
			String dockId = objPortMasInfo.getDocksId();
			String berthId = objPortMasInfo.getBerthId();
			String rtg = objPortMasInfo.getRtg();
			String qgc = objPortMasInfo.getQgc();
			String rmqc = objPortMasInfo.getRmqc();
			String rmgc = objPortMasInfo.getRmgc();
			String numCranes = objPortMasInfo.getNoOfCranes();
			String referPoint = objPortMasInfo.getReferPoints();
			String icd = objPortMasInfo.getIcd();
			String reachStack = objPortMasInfo.getReachStack();
			String empHandler = objPortMasInfo.getEmptyHandlers();
			String website = objPortMasInfo.getWebsiteAddress();
			String countryId = objPortMasInfo.getCountryId().toUpperCase();
			String emailId = objPortMasInfo.getPortEmail();
			long transDays = objPortMasInfo.getTransFreeDays();
			String isoCode = objPortMasInfo.getPortIsoCode().toUpperCase();
			String isoName = objPortMasInfo.getPortIsoName().toUpperCase();
			String status = objPortMasInfo.getPortStatus();
			String port = objPortMasInfo.getPortType();
			String dstsymb =objPortMasInfo.getDstsymb();
			String dstimezone =objPortMasInfo.getDstimezone();
			String stdsymb =objPortMasInfo.getStdsymb();
			String stdtimezone =objPortMasInfo.getStdtimezone();
			
		     String stdtime=stdsymb+stdtimezone;
		     String dsttime=dstsymb+dstimezone;
			
			if (port.equalsIgnoreCase("Y")) {
				
				portType = 1;
			}			try {

				Object[] params = new Object[] { portCode,  portName, portDesc, dockId, berthId, rtg, qgc, rmqc, rmgc, numCranes, referPoint, icd,
						reachStack, empHandler, website, countryId, emailId, transDays, isoCode,isoName, status, userId, portType,stdtime,dsttime };
				int row = jdbcTemplate.update(PortMasterQueryUtil.ADD_PORT_MASTER_INFO, params);

				if (portType == 1) {
					List<String> temp = objPortMasInfo.getMulPort();
					Iterator<String> iterator = temp.iterator();
					while (iterator.hasNext()) {
						String termCode = iterator.next();

						int[] type = new int[] { Types.VARCHAR, Types.VARCHAR };
						Object[] param = new Object[] { portCode, termCode };
						row1 = jdbcTemplate.update(PortMasterQueryUtil.INSERT_PORT_MASTER_DTL, param, type);

					}
				}
				isAdded = true;
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				UserLog userLog = userlogDao.userLogForInsert(objPortMasInfo, portCode, userDetails.getUserId());
				auditLogDao.auditLogForInsert(objPortMasInfo, userLog, null);
				
//				try {
//					gfsvoyageintegrationDAO.portSync(portCode,"PortMasterDAOImpl.addPortMasterInfo");
//				}catch (Exception e) {
//					throw new CustomException(PortMasterMsgUtil.ERROR_SYNC);
//				}
				

			} catch (DataAccessException e) {
				//LOGGER.error("Error in addCodeStandard", e);
				throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
			}
		} else {
			isAdded = false;
		}
		return isAdded;

	}

	@Override
	public boolean updatePortMasterInfo(PortMasterBean objPortMasInfo, String userId) throws CustomException {
		boolean isAdded = false;
		int portType = 0;
		String portCode = objPortMasInfo.getPortCode().toUpperCase();
		String portName = objPortMasInfo.getPortName().toUpperCase();
		String dockId = objPortMasInfo.getDocksId();
		String berthId = objPortMasInfo.getBerthId();
		String rtg = objPortMasInfo.getRtg();
		String qgc = objPortMasInfo.getQgc();
		String rmqc = objPortMasInfo.getRmqc();
		String rmgc = objPortMasInfo.getRmgc();
		String numCranes = objPortMasInfo.getNoOfCranes();
		String referPoint = objPortMasInfo.getReferPoints();
		String icd = objPortMasInfo.getIcd();
		String reachStack = objPortMasInfo.getReachStack();
		String empHandler = objPortMasInfo.getEmptyHandlers();
		String website = objPortMasInfo.getWebsiteAddress();
		String countryId = objPortMasInfo.getCountryId().toUpperCase();
		String emailId = objPortMasInfo.getPortEmail();
		long transDays = objPortMasInfo.getTransFreeDays();
		String isoCode = objPortMasInfo.getPortIsoCode().toUpperCase();
		String isoName = objPortMasInfo.getPortIsoName().toUpperCase();
		String status = objPortMasInfo.getPortStatus();
		String port = objPortMasInfo.getPortType();
		String dstsymb =objPortMasInfo.getDstsymb();
		String dstimezone =objPortMasInfo.getDstimezone();
		String stdsymb =objPortMasInfo.getStdsymb();
		String stdtimezone =objPortMasInfo.getStdtimezone();
		if (port.equalsIgnoreCase("Y")) {
			portType = 1;
		}
		if (objPortMasInfo.getPortStatus().equalsIgnoreCase("Y")) {
			objPortMasInfo.setPortStatus("Y");
		} else {
			objPortMasInfo.setPortStatus("N");
		}
		
	     String stdtime=stdsymb+stdtimezone;
	     String dsttime=dstsymb+dstimezone;
		try {
			portCode = objPortMasInfo.getPortCode();
			PortMasterBean objportyBeanOld = getPortMaster(portCode);
			Object[] params = new Object[] { countryId, portName, emailId, objPortMasInfo.getPortStatus(), userId, dockId, berthId, rtg, qgc, rmqc,
					rmgc, numCranes, referPoint, icd, reachStack, empHandler, website, isoCode,isoName, transDays, portType,stdtime,dsttime, portCode };
			int row = jdbcTemplate.update(PortMasterQueryUtil.UPDATE_PORT_MASTER_INFO, params);
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForUpdate(objportyBeanOld, objPortMasInfo, portName, userDetails.getUserId());
			auditLogDao.auditLogForUpdate(objportyBeanOld, objPortMasInfo, userLog, null);
			jdbcTemplate.update(PortMasterQueryUtil.DELETE_PORT_MASTER_DTL, portCode);

			if (portType == 1) {
				List<String> temp = objPortMasInfo.getMulPort();
				Iterator<String> iterator = temp.iterator();
				while (iterator.hasNext()) {
					String termCode = iterator.next();

					int[] type = new int[] { Types.VARCHAR, Types.VARCHAR };
					Object[] param = new Object[] { portCode, termCode };
					int row1 = jdbcTemplate.update(PortMasterQueryUtil.INSERT_PORT_MASTER_DTL, param, type);
				}
			}
			try {
				gfsvoyageintegrationDAO.portSync(portCode,"PortMasterDAOImpl.updatePortMasterInfo");
			}catch (Exception e) {
				throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
			}
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Update PortMaster", e);
			//throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
			e.printStackTrace();;
		}

		return isAdded;

	}

	@Override
	public PortMasterResultBean getCountryInfo() throws CustomException {
		PortMasterResultBean objResultBean = new PortMasterResultBean();
		List<PortMasterBean> ObjPortMasterList = new ArrayList<>();

		try {
			ObjPortMasterList = jdbcTemplate.query(PortMasterQueryUtil.GET_COUNTRY_LIST, new BeanPropertyRowMapper<>(
					PortMasterBean.class));

			objResultBean.setObjcountryList(ObjPortMasterList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_COUNTRY_LIST);
		}
		try {
			List<PortMasterBean> ObjDockList = new ArrayList<>();
			ObjDockList = jdbcTemplate.query(PortMasterQueryUtil.GET_DOCKS_LIST, new BeanPropertyRowMapper<>(PortMasterBean.class));

			objResultBean.setObjDocksList(ObjDockList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_DOCKS_LIST);
		}
		try {
			List<PortMasterBean> ObjBerthList = new ArrayList<>();
			ObjBerthList = jdbcTemplate.query(PortMasterQueryUtil.GET_BERTHS_LIST, new BeanPropertyRowMapper<>(PortMasterBean.class));

			objResultBean.setObjBerthList(ObjBerthList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_BERTHS_LIST);
		}

		try {
			List<PortMasterBean> ObjBerthList = new ArrayList<>();
			ObjBerthList = jdbcTemplate.query(PortMasterQueryUtil.sPortTerminalDropDown, new BeanPropertyRowMapper<>(
					PortMasterBean.class));

			objResultBean.setPortTerminalList(ObjBerthList);
			objResultBean.setSuccess(true);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_BERTHS_LIST);
		}

		return objResultBean;
	}

	@Override
	public boolean addDocksInfo(String docksName) throws CustomException {
		boolean isAdded = false;
		String dockId = GetMaxDocksId();
		try {
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { dockId, docksName };
			int row = jdbcTemplate.update(PortMasterQueryUtil.ADD_PORT_DOCKS, params, types);
			isAdded = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_ADD_DOCKS);
		}
		return isAdded;
	}

	@Override
	public boolean deleteDockeInfo(String docksId) throws CustomException {
		boolean isDeleted = false;
		try {
			int row = jdbcTemplate.update(PortMasterQueryUtil.DELETE_PORT_DOCKS, docksId);
			isDeleted = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_DELETE_DOCKS);
		}
		return isDeleted;
	}

	@Override
	public boolean addBerthsInfo(String berthsName) throws CustomException {
		boolean isAdded = false;
		String berthId = GetMaxBerthsId();
		try {
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR };
			Object[] params = new Object[] { berthId, berthsName };
			int row = jdbcTemplate.update(PortMasterQueryUtil.ADD_PORT_BERTHS, params, types);
			isAdded = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_ADD_BERTH);
		}
		return isAdded;
	}

	@Override
	public boolean deleteBrethsInfo(String berthsId) throws CustomException {
		boolean isDeleted = false;
		try {
			int row = jdbcTemplate.update(PortMasterQueryUtil.DELETE_PORT_BERTHS, berthsId);
			isDeleted = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_DELETE_BERTH);
		}
		return isDeleted;
	}

	@Override
	public PortMasterResultBean getDocksInfo() throws CustomException {
		PortMasterResultBean objResultBean = new PortMasterResultBean();
		List<PortMasterBean> ObjPortMasterList = new ArrayList<>();
		try {
			ObjPortMasterList = new ArrayList<>();
			List<Map<String, Object>> rowdocks = jdbcTemplate.queryForList(PortMasterQueryUtil.GET_DOCKS_LIST);
			for (Map row : rowdocks) {
				PortMasterBean objPortMaster = new PortMasterBean();
				objPortMaster.setDocksId((String) row.get("PORT_DOCKS_ID"));
				objPortMaster.setDocksName((String) row.get("PORT_DOCKS_NAME"));
				ObjPortMasterList.add(objPortMaster);
			}
			objResultBean.setObjDocksList(ObjPortMasterList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_DOCKS_LIST);
		}
		return objResultBean;
	}

	@Override
	public PortMasterResultBean getBerthsInfo() throws CustomException {
		PortMasterResultBean objResultBean = new PortMasterResultBean();
		List<PortMasterBean> ObjPortMasterList = new ArrayList<>();
		try {
			ObjPortMasterList = new ArrayList<>();
			List<Map<String, Object>> rowberth = jdbcTemplate.queryForList(PortMasterQueryUtil.GET_BERTHS_LIST);
			for (Map row : rowberth) {
				PortMasterBean objPortMaster = new PortMasterBean();
				objPortMaster.setBerthId((String) row.get("PORT_BERTHS_ID"));
				objPortMaster.setBreachName((String) row.get("PORT_BERTHS_NAME"));
				ObjPortMasterList.add(objPortMaster);
			}
			objResultBean.setObjBerthList(ObjPortMasterList);
			objResultBean.setSuccess(true);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_BERTHS_LIST);
		}
		return objResultBean;
	}

	@Override
	public PortMasterBean getPortMasterInfo(String objPortMasterId) throws CustomException {
		PortMasterResultBean objPortMasterRsltBean = new PortMasterResultBean();
		PortMasterBean objPortMaster = new PortMasterBean();
		List<String> objMulPort = new ArrayList<>();
		List listname = new ArrayList();
		boolean isAvailablePort = isEditPortCodeExist(objPortMasterId);
		if (isAvailablePort) {
			try {

				Map portMasterVal = jdbcTemplate.queryForMap(PortMasterQueryUtil.GET_PORT_MASTER_INFO + "'" + objPortMasterId + "'");
				objPortMaster.setPortCode(String.valueOf(portMasterVal.get("PORT_CODE")));
				objPortMaster.setCountryId(String.valueOf(portMasterVal.get("COUNTRY_ID")));
				objPortMaster.setPortName(String.valueOf(portMasterVal.get("portName")));
				objPortMaster.setPortDesc(String.valueOf(portMasterVal.get("PORT_DESC"))); 
				objPortMaster.setPortEmail(String.valueOf(portMasterVal.get("PORT_EMAIL")));
				objPortMaster.setPortStatus(String.valueOf(portMasterVal.get("PORT_STATUS")));
				objPortMaster.setDocksId(String.valueOf(portMasterVal.get("DOCKS_ID")));
				objPortMaster.setBerthId(String.valueOf(portMasterVal.get("BERTHS_ID")));
				objPortMaster.setRtg(String.valueOf(portMasterVal.get("RTG")));
				objPortMaster.setQgc(String.valueOf(portMasterVal.get("QGC")));
				objPortMaster.setRmqc(String.valueOf(portMasterVal.get("RMQC")));
				objPortMaster.setRmgc(String.valueOf(portMasterVal.get("RMGC")));
				objPortMaster.setNoOfCranes(String.valueOf(portMasterVal.get("NO_OF_CRANES")));
				objPortMaster.setReferPoints(String.valueOf(portMasterVal.get("REEFER_POINTS")));
				objPortMaster.setIcd(String.valueOf(portMasterVal.get("ICD")));
				objPortMaster.setReachStack(String.valueOf(portMasterVal.get("REACH_STACK")));
				objPortMaster.setEmptyHandlers(String.valueOf(portMasterVal.get("EMPTY_HANDLERS")));
				objPortMaster.setWebsiteAddress(String.valueOf(portMasterVal.get("WEBSITE_ADDRESS")));
				objPortMaster.setPortIsoCode(String.valueOf(portMasterVal.get("PORT_ISO_CODE")));
				objPortMaster.setPortIsoName(String.valueOf(portMasterVal.get("PORT_ISO_NAME")));
				objPortMaster.setTransFreeDays((long) portMasterVal.get("TRANS_FREE_DAYS"));
				objPortMaster.setCreatedBy(String.valueOf(portMasterVal.get("createdBy")));
				objPortMaster.setCreatedDate(String.valueOf(portMasterVal.get("createdDt")));			
				objPortMaster.setModifiedBy(String.valueOf(portMasterVal.get("modifiedBy")));
				objPortMaster.setModifiedDate(String.valueOf(portMasterVal.get("modifiedDate")));
				objPortMaster.setPortType(String.valueOf(portMasterVal.get("IS_PORT")));
				objPortMaster.setisEdit(true);
				String std = String.valueOf(portMasterVal.get("STD"));
				if (std != null && !std.isEmpty()) {
				    objPortMaster.setStdsymb(std.substring(0, 1));
				    objPortMaster.setStdtimezone(std.length() > 1 ? std.substring(1) : "");
				}

				String dst = String.valueOf(portMasterVal.get("DST"));
				if (dst != null && !dst.isEmpty()) {
				    objPortMaster.setDstsymb(dst.substring(0, 1));
				    objPortMaster.setDstimezone(dst.length() > 1 ? dst.substring(1) : "");
				}

				
				

				List<Map<String, Object>> rowdetail = jdbcTemplate.queryForList(PortMasterQueryUtil.GET_PORT_MASTER_DTL_INFO,
						new Object[] { objPortMasterId });
				for (Map row1 : rowdetail) {
					objPortMaster.setMulPortItem((String) row1.get("TERMINAL_CODE"));
				}
			} catch (DataAccessException e) {
				//LOGGER.error("Error in addCodeStandard", e);
				throw new CustomException(PortMasterMsgUtil.ERROR_LIST);
			}
		}
		return objPortMaster;
	}

	@Override
	public PortMasterBean getmulport(String objPortMasterId) throws CustomException {
		List<String> objMulPort = new ArrayList<>();
		PortMasterBean objPortMaster = new PortMasterBean();

		List<Map<String, Object>> rowdetail = jdbcTemplate.queryForList(PortMasterQueryUtil.GET_PORT_MASTER_DTL_INFO,
				new Object[] { objPortMasterId });
		for (Map row1 : rowdetail) {

			String mulports = (String) row1.get("TERMINAL_CODE");
			System.out.println("mulports++++++++++++++++++++++" + mulports);
			objPortMaster.setMulPortItem((String) row1.get("TERMINAL_CODE"));
		}
		return objPortMaster;

	}

	@Override
	public boolean deletePortMasterInfo(String objPortMasterId) throws CustomException {
		boolean isDeleted = false;
		PortMasterBean objPortMaster = getPortMaster(objPortMasterId);
		int value = 0;
		boolean isAvailablePort = isEditPortCodeExist(objPortMasterId);
		if (isAvailablePort) {
			try {
				value = jdbcTemplate.queryForObject(PortMasterQueryUtil.sCheckDtlInfo, new Object[]{objPortMasterId}, Integer.class);
				if (value != 0) {
					int chrow = jdbcTemplate.update(PortMasterQueryUtil.DELETE_PORT_MASTER_DTL, objPortMasterId);
				}

				int row = jdbcTemplate.update(PortMasterQueryUtil.DELETE_PORT_INFO, objPortMasterId);
				if (row != 0) {
					isDeleted = true;
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					UserLog userLog = userlogDao.userLogForDelete(objPortMaster, objPortMasterId, userDetails.getUserId());
					auditLogDao.auditLogForDelete(objPortMaster, userLog, null);

				}
			} catch (DataAccessException e) {
				//LOGGER.error("Error in Delete Port", e);
				throw new CustomException(PortMasterMsgUtil.ERROR_DELETE_BERTH);
			}
		}
		return isDeleted;
	}

	public PortMasterBean getPortMaster(String objPortMasterId) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			PortMasterBean obj = jdbcTemplate.queryForObject(PortMasterQueryUtil.GET_PORT_MASTER_LISTs, new Object[] { objPortMasterId },
					new BeanPropertyRowMapper<>(PortMasterBean.class));
			return obj;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting obj");
		}
	}

	public String GetMaxDocksId() {
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		String dockId;
		Map getDock = jdbcTemplate.queryForMap(PortMasterQueryUtil.GET_DOCKS_ID);
		dockId = (String) getDock.get("docksID");

		return dockId;
	}

	public String GetMaxBerthsId() {
		String BerthId;
		Map getDock = jdbcTemplate.queryForMap(PortMasterQueryUtil.GET_BERTH_ID);
		BerthId = (String) getDock.get("BerthId");

		return BerthId;
	}

	public boolean isPortCodeExist(PortMasterBean objPortMasInfo) {
		boolean isExist = false;
		String upperPortId = objPortMasInfo.getPortCode().toUpperCase();
		String upperISOCode = objPortMasInfo.getPortIsoCode().toUpperCase();
		try {
			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { upperPortId };
			int rows = jdbcTemplate.queryForInt(PortMasterQueryUtil.IS_DUPLICATE_PORT, params, types);

			if (rows >= 1)
				isExist = true;
			else
				isExist = false;
		} catch (Exception e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return isExist;

	}

	public boolean isEditPortCodeExist(String objPortMasterId) {
		boolean isAvailable = false;
		String upperPortId = objPortMasterId.toUpperCase();
		try {

			int rows = jdbcTemplate.queryForInt(PortMasterQueryUtil.IS_AVILABLE_PORT + "'" + upperPortId + "'");

			if (rows >= 1)
				isAvailable = true;
			else
				isAvailable = false;
		} catch (Exception e) {
			//LOGGER.error("Error in addCodeStandard", e);
		}
		return isAvailable;

	}

	@Override
	public List getPort() throws Exception {
		List lPortMasterBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortMasterQueryUtil.sPortDropDown);

			for (Map row : rows) {
				PortMasterBean bean = new PortMasterBean();
				bean.setPortCode((String) row.get("portCode"));
				bean.setPortName((String) row.get("portName"));
				lPortMasterBean.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lPortMasterBean;
	}

	@Override
	public List getPortTerminal() throws Exception {
		List lPortMasterBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(PortMasterQueryUtil.sPortTerminalDropDown);

			for (Map row : rows) {
				PortMasterBean bean = new PortMasterBean();
				bean.setPortCode((String) row.get("portCode"));
				bean.setPortName((String) row.get("portName"));
				lPortMasterBean.add(bean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lPortMasterBean;
	}
	
	/**
	 * Runs the Query Editor script.
	 *
	 * The script may hold several statements separated by ';'. Each one is
	 * classified first, then routed to the right Spring JDBC call: statements
	 * that yield rows go through queryForList, INSERT/UPDATE/DELETE go through
	 * update so the row count comes back, and DDL / utility commands go through
	 * execute. Sending a non-SELECT through queryForList is what previously made
	 * INSERT, DELETE and ALTER look like they had not run.
	 *
	 * When the caller sets runInTransaction, every statement shares one
	 * transaction and a failure anywhere rolls the whole script back.
	 */
	@Override
	public PortMasterResultBean queryMasterInfo(final PortMasterBean bean, String userId) {

		final PortMasterResultBean result = new PortMasterResultBean();
		String script = bean.getQuerycheck();

		if (script == null || script.trim().isEmpty()) {
			result.setSuccess(false);
			result.setMessage("Please enter a SQL statement.");
			return result;
		}

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String createdBy = userDetails.getUserId();

		// Audit the attempt, but never let a logging failure abort the request.
		try {
			jdbcTemplate.update(PortMasterQueryUtil.updateLog, new Object[] { createdBy, script });
		} catch (DataAccessException e) {
			LOGGER.warn("Could not write query editor audit log", e);
		}

		final List<String> statements = SqlScriptUtil.splitStatements(script);
		if (statements.isEmpty()) {
			result.setSuccess(false);
			result.setMessage("No executable statement found.");
			return result;
		}

		if (bean.isRunInTransaction()) {
			TransactionTemplate tx = new TransactionTemplate(transactionManager);
			try {
				tx.execute(new TransactionCallbackWithoutResult() {
					@Override
					protected void doInTransactionWithoutResult(TransactionStatus status) {
						if (!runStatements(statements, result)) {
							status.setRollbackOnly();
						}
					}
				});
				if (!result.isSuccess()) {
					result.setMessage(result.getMessage() + " — all statements were rolled back.");
				}
			} catch (Exception e) {
				LOGGER.error("Query editor transaction failed", e);
				result.setSuccess(false);
				result.setMessage("Transaction failed: " + rootMessage(e));
			}
		} else {
			runStatements(statements, result);
		}

		return result;
	}

	@Override
	public List<Map<String, Object>> list(PortMasterBean portMasterBean) {
		

		PortMasterResultBean bean = new PortMasterResultBean();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		 String userId = userDetails.getUserId();
		 List<Map<String, Object>> rows2=null;
		try {	
            rows2 = jdbcTemplate.queryForList(portMasterBean.getQuerycheck());
            int i =0;
            int j=0;
            
            for (Map<String, Object> map : rows2) {
            	i++;
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    System.out.println(entry.getKey());
                    System.out.println(entry.getValue());
                    j++;
                }
                
            }
            
            System.out.println("i and j"+i+"-"+j);
	
            bean.setLgllist(rows2);
	bean.setSuccess(true);
		} catch (Exception e) {
				bean.setSuccess(false);
			bean.setMessage("Error :" + e.getMessage());
		}
		//List<Map<String, Object>> rows1 = bean.setLgllist(rows1);
		return rows2;			
	
	}
	
	@Override
	public PortMasterResultBean getOnloadVal() {
		Boolean isSuccess = false;
		PortMasterResultBean Bean = new PortMasterResultBean();

		List<SelectivityBean> schematypeList = new ArrayList<>();
		List<SelectivityBean> tabletypeList = new ArrayList<>();
		List<SelectivityBean> tableList = new ArrayList<>();

		try {

			schematypeList = jdbcTemplate.query(PortMasterQueryUtil.getschematypeList, new BeanPropertyRowMapper<>(SelectivityBean.class));
			tabletypeList = jdbcTemplate.query(PortMasterQueryUtil.gettabletypeList, new BeanPropertyRowMapper<>(SelectivityBean.class));
			tableList = jdbcTemplate.query(PortMasterQueryUtil.gettableList, new BeanPropertyRowMapper<>(SelectivityBean.class));
			Bean.setSchematypeList(schematypeList);
			Bean.setTabletypeList(tabletypeList);
			Bean.setTableList(tableList);
			Bean.setSuccess(true);

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			Bean.setSuccess(isSuccess);
			Bean.setMessage("Error in Execution :" + e.getMessage());
		}
		return Bean;
	}
	
	@Override
	public PortMasterResultBean gettableList(String schematype, String tabletype) {
		Boolean isSuccess = false;
		PortMasterResultBean Bean = new PortMasterResultBean();
		List<SelectivityBean> tableList = new ArrayList<>();

		try {
			if (tabletype.equalsIgnoreCase("FUNCTION")) {
				tableList = jdbcTemplate.query(PortMasterQueryUtil.gettableListFunction, new Object[] { schematype },
						new BeanPropertyRowMapper<>(SelectivityBean.class));
			} else {
				tableList = jdbcTemplate.query(PortMasterQueryUtil.gettableListViewTable, new Object[] { schematype, tabletype },
						new BeanPropertyRowMapper<>(SelectivityBean.class));

			}

			Bean.setTableList(tableList);
			Bean.setSuccess(true);

		} catch (DataAccessException e) {
			e.printStackTrace();
			isSuccess = false;
			Bean.setSuccess(isSuccess);
			Bean.setMessage("Error in Execution :" + e.getMessage());
		}
		return Bean;
	}
	
	/**
	 * Builds a runnable script for one database object.
	 *
	 * For a table this is a full CREATE TABLE with column definitions, table
	 * constraints and indexes; for a view a CREATE OR REPLACE VIEW; for a
	 * function or procedure the complete source from pg_get_functiondef. The
	 * column list is also returned so the UI can show the object's structure
	 * alongside the script.
	 */
	@Override
	public PortMasterResultBean getdbscript(PortMasterBean bean) {

		PortMasterResultBean result = new PortMasterResultBean();

		String schema = defaultIfBlank(bean.getSchematype(), "public");
		String object = bean.getTable();
		String type = defaultIfBlank(bean.getTabletype(), "BASE TABLE").toUpperCase();

		if (object == null || object.trim().isEmpty()) {
			result.setSuccess(false);
			result.setMessage("Please choose an object first.");
			return result;
		}

		try {
			String script;

			if ("FUNCTION".equals(type)) {
				List<String> defs = jdbcTemplate.queryForList(PortMasterQueryUtil.getFunctionDdl,
						new Object[] { schema, object }, String.class);
				if (defs.isEmpty()) {
					result.setSuccess(false);
					result.setMessage("Function not found: " + schema + "." + object);
					return result;
				}
				script = defs.get(0);

			} else {
				String qualified = quoteIdent(schema) + "." + quoteIdent(object);

				// Structure grid — shown next to the script.
				List<Map<String, Object>> columns = jdbcTemplate.queryForList(
						PortMasterQueryUtil.getObjectColumns, new Object[] { qualified });
				if (columns.isEmpty()) {
					result.setSuccess(false);
					result.setMessage("Object not found: " + schema + "." + object);
					return result;
				}
				result.setLgllist(columns);

				if ("VIEW".equals(type)) {
					List<String> defs = jdbcTemplate.queryForList(PortMasterQueryUtil.getViewDdl,
							new Object[] { qualified, qualified }, String.class);
					script = defs.isEmpty() ? "" : defs.get(0);
				} else {
					List<String> ddl = jdbcTemplate.queryForList(PortMasterQueryUtil.getTableDdl,
							new Object[] { qualified, qualified, qualified }, String.class);
					StringBuilder sb = new StringBuilder(ddl.isEmpty() ? "" : ddl.get(0));

					List<String> indexes = jdbcTemplate.queryForList(PortMasterQueryUtil.getTableIndexes,
							new Object[] { schema, object }, String.class);
					if (!indexes.isEmpty()) {
						sb.append("\n");
						for (String indexDef : indexes) {
							sb.append("\n").append(indexDef);
						}
					}
					script = sb.toString();
				}
			}

			result.setQuerycheck(script);
			result.setSuccess(true);

		} catch (DataAccessException e) {
			LOGGER.error("Could not build script for {}.{}", schema, object, e);
			result.setSuccess(false);
			result.setMessage("Error in Execution :" + rootMessage(e));
		}
		return result;
	}

	/**
	 * Executes each statement in order, recording an outcome for every one.
	 * Stops at the first failure. Returns true when all statements succeeded.
	 */
	private boolean runStatements(List<String> statements, PortMasterResultBean result) {

		List<SqlExecResultBean> outcomes = new ArrayList<>();
		result.setStatementResults(outcomes);
		result.setLgllist(new ArrayList<Map<String, Object>>());

		int totalAffected = 0;
		int sequence = 0;

		for (String statement : statements) {
			sequence++;
			SqlExecResultBean outcome = new SqlExecResultBean();
			outcome.setSequence(sequence);
			outcome.setSql(SqlScriptUtil.abbreviate(statement, 160));
			outcome.setStatementType(SqlScriptUtil.detectStatementType(statement));

			long started = System.currentTimeMillis();
			try {
				if (SqlScriptUtil.returnsRows(statement)) {
					List<Map<String, Object>> rows = jdbcTemplate.queryForList(statement);
					outcome.setRowCount(rows.size());
					// The grid shows the last result set produced by the script.
					result.setLgllist(rows);
					result.setColumnList(columnNamesOf(rows));
				} else if (SqlScriptUtil.isRowCounting(statement)) {
					int affected = jdbcTemplate.update(statement);
					outcome.setRowsAffected(affected);
					totalAffected += affected;
				} else {
					// DDL and utility commands: CREATE, ALTER, DROP, TRUNCATE, GRANT, CALL ...
					jdbcTemplate.execute(statement);
				}
				outcome.setSuccess(true);
			} catch (DataAccessException e) {
				LOGGER.error("Query editor statement {} failed", sequence, e);
				outcome.setSuccess(false);
				outcome.setMessage(rootMessage(e));
				outcome.setElapsedMs(System.currentTimeMillis() - started);
				outcomes.add(outcome);

				result.setSuccess(false);
				result.setMessage(statements.size() > 1
						? "Statement " + sequence + " (" + outcome.getStatementType() + ") failed: " + rootMessage(e)
						: "Error in Execution : " + rootMessage(e));
				return false;
			}
			outcome.setElapsedMs(System.currentTimeMillis() - started);
			outcomes.add(outcome);
		}

		result.setRowsAffected(totalAffected);
		result.setSuccess(true);
		result.setMessage(summarise(outcomes));
		return true;
	}

	/** Builds the one-line status text shown under the editor. */
	private String summarise(List<SqlExecResultBean> outcomes) {
		if (outcomes.size() == 1) {
			SqlExecResultBean only = outcomes.get(0);
			if (only.getRowsAffected() >= 0) {
				return only.getStatementType() + " — " + only.getRowsAffected() + " row(s) affected.";
			}
			if (only.getRowCount() > 0 || "SELECT".equals(only.getStatementType())) {
				return only.getRowCount() + " row(s) returned.";
			}
			return only.getStatementType() + " executed successfully.";
		}
		return outcomes.size() + " statements executed successfully.";
	}

	/** Column names in the order the driver returned them. */
	private List<String> columnNamesOf(List<Map<String, Object>> rows) {
		List<String> names = new ArrayList<>();
		if (rows != null && !rows.isEmpty()) {
			names.addAll(rows.get(0).keySet());
		}
		return names;
	}

	/**
	 * Unwraps a Spring DataAccessException down to the message the database
	 * actually produced, which is far more useful than the wrapper text.
	 */
	private String rootMessage(Throwable e) {
		Throwable cause = e;
		while (cause.getCause() != null && cause.getCause() != cause) {
			cause = cause.getCause();
		}
		String msg = cause.getMessage();
		return (msg == null || msg.trim().isEmpty()) ? e.toString() : msg.trim();
	}

	/**
	 * Finds tables, views, functions and procedures whose name contains the
	 * given fragment, so a user who knows only part of a name can still reach
	 * its script.
	 */
	@Override
	public PortMasterResultBean searchDbObject(String searchText) {

		PortMasterResultBean result = new PortMasterResultBean();
		String term = (searchText == null) ? "" : searchText.trim();

		if (term.isEmpty()) {
			result.setSuccess(false);
			result.setMessage("Enter at least one character to search.");
			return result;
		}

		try {
			String pattern = "%" + term.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_") + "%";
			result.setLgllist(jdbcTemplate.queryForList(PortMasterQueryUtil.searchDbObject,
					new Object[] { pattern, pattern }));
			result.setSuccess(true);
		} catch (DataAccessException e) {
			LOGGER.error("Object search failed for '{}'", term, e);
			result.setSuccess(false);
			result.setMessage("Error in Execution :" + rootMessage(e));
		}
		return result;
	}

	/**
	 * Runs the editor's SELECT and turns each row into an INSERT statement.
	 *
	 * Literals are formatted from the values the JDBC driver returned, so
	 * numbers stay unquoted, timestamps keep their full precision and text is
	 * escaped properly. When the caller does not name a target table, the table
	 * is taken from the query's FROM clause.
	 */
	@Override
	public PortMasterResultBean generateInsertScript(PortMasterBean bean) {

		PortMasterResultBean result = new PortMasterResultBean();
		String sql = bean.getQuerycheck();

		if (sql == null || sql.trim().isEmpty()) {
			result.setSuccess(false);
			result.setMessage("Run a SELECT query first.");
			return result;
		}

		// Only the first statement is used; generating inserts from a script makes no sense.
		List<String> statements = SqlScriptUtil.splitStatements(sql);
		if (statements.isEmpty()) {
			result.setSuccess(false);
			result.setMessage("No executable statement found.");
			return result;
		}
		String select = statements.get(0);

		if (!SqlScriptUtil.returnsRows(select)) {
			result.setSuccess(false);
			result.setMessage("INSERT scripts can only be generated from a query that returns rows.");
			return result;
		}

		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(select);

			if (rows.isEmpty()) {
				result.setSuccess(false);
				result.setMessage("The query returned no rows, so there is nothing to script.");
				return result;
			}

			String target = defaultIfBlank(bean.getTable(), inferTableName(select));
			List<String> allColumns = columnNamesOf(rows);

			// Honour an explicit column selection when the UI sends one.
			List<String> columns = new ArrayList<>();
			if (bean.getColumnList() != null && !bean.getColumnList().isEmpty()) {
				for (String requested : bean.getColumnList()) {
					if (allColumns.contains(requested)) {
						columns.add(requested);
					}
				}
			}
			if (columns.isEmpty()) {
				columns = allColumns;
			}

			StringBuilder columnClause = new StringBuilder();
			for (int i = 0; i < columns.size(); i++) {
				if (i > 0) {
					columnClause.append(", ");
				}
				columnClause.append(quoteIdent(columns.get(i)));
			}

			String prefix = "INSERT INTO " + target + " (" + columnClause + ") VALUES (";
			StringBuilder script = new StringBuilder();

			for (Map<String, Object> row : rows) {
				script.append(prefix);
				for (int i = 0; i < columns.size(); i++) {
					if (i > 0) {
						script.append(", ");
					}
					script.append(toSqlLiteral(row.get(columns.get(i))));
				}
				script.append(");\n");
			}

			result.setQuerycheck(script.toString());
			result.setColumnList(allColumns);
			result.setRowsAffected(rows.size());
			result.setSuccess(true);
			result.setMessage(rows.size() + " INSERT statement(s) generated for " + target + ".");

		} catch (DataAccessException e) {
			LOGGER.error("Could not generate INSERT script", e);
			result.setSuccess(false);
			result.setMessage("Error in Execution :" + rootMessage(e));
		}
		return result;
	}

	/**
	 * Formats a value returned by the driver as a PostgreSQL literal.
	 * Numbers and booleans stay bare, byte arrays become hex strings and
	 * everything else is single-quoted with embedded quotes doubled.
	 */
	private String toSqlLiteral(Object value) {
		if (value == null) {
			return "NULL";
		}
		if (value instanceof Number) {
			return value.toString();
		}
		if (value instanceof Boolean) {
			return ((Boolean) value) ? "true" : "false";
		}
		if (value instanceof byte[]) {
			StringBuilder hex = new StringBuilder("'\\x");
			for (byte b : (byte[]) value) {
				hex.append(String.format("%02x", b));
			}
			return hex.append("'").toString();
		}
		return "'" + value.toString().replace("'", "''") + "'";
	}

	/**
	 * Picks the table name out of a query's FROM clause so the generated
	 * INSERTs have a sensible default target. Falls back to a placeholder when
	 * the query is too complex to read a single table from.
	 */
	private String inferTableName(String sql) {
		Matcher m = FROM_TABLE.matcher(SqlScriptUtil.stripNoise(sql));
		return m.find() ? m.group(1) : "target_table";
	}

	/** Quotes an identifier only when it is not a plain lower-case name. */
	private String quoteIdent(String identifier) {
		if (identifier == null) {
			return "";
		}
		return identifier.matches("[a-z_][a-z0-9_]*") ? identifier : "\"" + identifier.replace("\"", "\"\"") + "\"";
	}

	private String defaultIfBlank(String value, String fallback) {
		return (value == null || value.trim().isEmpty()) ? fallback : value.trim();
	}

}
