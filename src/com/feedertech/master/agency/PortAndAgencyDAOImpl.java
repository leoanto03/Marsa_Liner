package com.feedertech.master.agency;

import java.math.BigDecimal;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.jvoucher.JournalVoucherMsgUtil;
import com.feedertech.master.port.PortMasterMsgUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class PortAndAgencyDAOImpl implements PortAndAgencyDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PortAndAgencyController.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<PortAndAgency> getPortAndAgencyList(int limit, int offset) throws CustomException {
		List<PortAndAgency> lPortAndAgency = new ArrayList<PortAndAgency>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lPortAndAgency = jdbcTemplate.query(PortAndAgencyQueryUtil.GETPORTANDAGENCYLIST, new BeanPropertyRowMapper<PortAndAgency>(PortAndAgency.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getTransQuotList", e);
			// throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return lPortAndAgency;
	}

	@Override
	public PortAndAgencyResultBean getdpvalues() throws CustomException {

		PortAndAgencyResultBean objportAgency = new PortAndAgencyResultBean();
		List<PortAndAgency> objPortAndAgeList = new ArrayList<PortAndAgency>();

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objPortAndAgeList = jdbcTemplate.query(PortAndAgencyQueryUtil.GET_VESSEL, new BeanPropertyRowMapper<PortAndAgency>(PortAndAgency.class));
			objportAgency.setVesselInfo(objPortAndAgeList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(JournalVoucherMsgUtil.ERROR_LIST);
		}

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			objPortAndAgeList = jdbcTemplate.query(PortAndAgencyQueryUtil.GET_PORT, new BeanPropertyRowMapper<PortAndAgency>(PortAndAgency.class));
			objportAgency.setPortInfo(objPortAndAgeList);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in add Port and Agency", e);
			throw new CustomException(JournalVoucherMsgUtil.ERROR_LIST);
		}

		objportAgency.setSuccess(true);
		return objportAgency;
	}

	@Override
	public boolean addPortAndAgency(PortAndAgency portAgency) throws CustomException {
		boolean isSuccess = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String vesselCode = portAgency.getVesselCode();
			String portName = portAgency.getPortName();
			BigDecimal portDues = portAgency.getPortDues();
			BigDecimal agencyCharges = portAgency.getAgencyCharges();
			long slNo = this.getSlNo();
			String sslno = String.valueOf(slNo);
			System.out.println("slNo" + slNo);
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.DECIMAL, Types.DECIMAL, Types.INTEGER ,Types.VARCHAR,};
			Object[] params = new Object[] { vesselCode, portName, portDues, agencyCharges, slNo,userId };
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int row = jdbcTemplate.update(PortAndAgencyQueryUtil.INSERT_PORT_AGENCY, params, types);
			isSuccess = true;
			UserLog userLog = userlogDao.userLogForInsert(portAgency, sslno, userDetails.getUserId());
			auditLogDao.auditLogForInsert(portAgency, userLog, null);

		} catch (Exception e) {
			//LOGGER.error("Error in add Port and Agency", e);
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public long getSlNo() {
		// Holds the serial no

		long val = 0;
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rowsubTpe = jdbcTemplate.queryForList(PortAndAgencyQueryUtil.PORT_AGENCY_SL_NO);
			for (Map row : rowsubTpe) {
				 val = (long) row.get("maxval");
				 System.out.println("val" +val);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return val;

	}

	@Override
	public boolean deletePortAndAgency(int slNo) throws CustomException {
		boolean isDeleted = false;
		PortAndAgency portAgency ;
		portAgency = editPortAndAgency(slNo);
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			String sslno = String.valueOf(slNo);
			int row = jdbcTemplate.update(PortAndAgencyQueryUtil.DELPORT, slNo);
			isDeleted = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			UserLog userLog = userlogDao.userLogForDelete(portAgency, sslno, userDetails.getUserId());
			auditLogDao.auditLogForDelete(portAgency, userLog, null);
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addCodeStandard", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_DELETE_DOCKS);
		}
		return isDeleted;
	}

	@Override
	public PortAndAgency editPortAndAgency(int slNo) throws CustomException {
		PortAndAgency objPortAndAgencyBean = new PortAndAgency();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			Map row = jdbcTemplate.queryForMap(PortAndAgencyQueryUtil.EDITPORTANDAGENCY + "'" + slNo + "'");
			objPortAndAgencyBean.setVesselName((String) row.get("vesselName"));
			objPortAndAgencyBean.setVesselCode((String) row.get("vesselCode"));
			objPortAndAgencyBean.setPortName((String) row.get("portName"));
			objPortAndAgencyBean.setPortDues((BigDecimal) row.get("portDues"));
			objPortAndAgencyBean.setAgencyCharges((BigDecimal) row.get("agencyCharges"));
			objPortAndAgencyBean.setSlNo(((Long) row.get("slNo")).intValue());
			objPortAndAgencyBean.setisEdit(true);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselSectorList", e);
			throw new CustomException(PortMasterMsgUtil.ERROR_ADD);
		}
		return objPortAndAgencyBean;
	}

	@Override
	public boolean updatePortAndAgency(PortAndAgency portAgency) throws CustomException {
		boolean isSuccess = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String getVesselCode = "";
		try {
			long slNo = portAgency.getSlNo();
			int intslno = Integer.parseInt(String.valueOf(slNo));
			String sslno = String.valueOf(slNo);
			PortAndAgency portAgencyOld = editPortAndAgency(intslno);
			BigDecimal portDues = portAgency.getPortDues();
			BigDecimal agencyCharges = portAgency.getAgencyCharges();
			getVesselCode = portAgency.getVesselCode();
			System.out.println("slNo ++++++++++++++++++++++++++++" +slNo);
			int[] types = new int[] { Types.VARCHAR, Types.VARCHAR,Types.DECIMAL, Types.DECIMAL,Types.VARCHAR,  Types.INTEGER };
			Object[] params = new Object[] { portAgency.getVesselCode(),portAgency.getPortName(),portDues, agencyCharges,userId ,slNo  };
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			int row = jdbcTemplate.update(PortAndAgencyQueryUtil.UPDATE_PORT_AGENCY, params, types);
			isSuccess = true;
			UserLog userLog = userlogDao.userLogForUpdate(portAgencyOld, portAgency,sslno, userDetails.getUserId());
			auditLogDao.auditLogForUpdate(portAgencyOld, portAgency, userLog, null);
		} catch (Exception e) {
			//LOGGER.error("Error in add Port and Agency", e);
			e.printStackTrace();
		}
		return isSuccess;
	}

	public PortAndAgency getdata(String sslno) throws CustomException {
		try {
			PortAndAgency portAgency = jdbcTemplate.queryForObject(PortAndAgencyQueryUtil.EDITPORTANDAGENCY, new Object[] { sslno },
					new BeanPropertyRowMapper<PortAndAgency>(PortAndAgency.class));
			return portAgency;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting obj");
		}
	}
}
