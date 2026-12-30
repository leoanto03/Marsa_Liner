package com.feedertech.operations.vesselrequest;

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
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.AuditLogUtil;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class VesselRequestDAOImpl implements VesselRequestDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselRequestDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogUtil auditLogUtil;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	/***************
	 * GET VESSEL REQUEST LIST
	 ************************************/
	@Override
	public List<VesselRequestBean> getVesselRequestList(int limit, int offset) throws Exception {
		List<VesselRequestBean> lVesselRequestBean = new ArrayList<VesselRequestBean>(); 
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			lVesselRequestBean = jdbcTemplate.query(VesselRequestQueryUtil.GET_VESSEL_REQUEST_LIST,
					new BeanPropertyRowMapper<VesselRequestBean>(VesselRequestBean.class));
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		try {
			auditLogDao.auditLogForInsertList("","F0235","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lVesselRequestBean;
	}

	/*************** Insert Draft ************************************/
	@Override
	public boolean insertVesselRequest(VesselRequestBean objVesselRequestBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		Integer value = 0;

		try {
			value = jdbcTemplate.queryForInt(VesselRequestQueryUtil.INSERT_VESSEL_REQUEST,
					new Object[] { objVesselRequestBean.getSectorCode(), objVesselRequestBean.getRemarks(), objVesselRequestBean.getStatus(),
							objVesselRequestBean.getPeriod(), objVesselRequestBean.getLayCan(), objVesselRequestBean.getHireRateExpectation(),
							objVesselRequestBean.getPortRotation(), objVesselRequestBean.getDeliveryPort(), objVesselRequestBean.getReDeliveryPort(),
							objVesselRequestBean.getNominalTues(), objVesselRequestBean.getEffectiveTues() });
			if (value != 0) {
				UserLog userLog = userlogDao.userLogForInsert(objVesselRequestBean, value.toString(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objVesselRequestBean, userLog, null);
				issucces = true;
			}
		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}
	
	/*************** EDIT LIST ************************************/
	@Override
	public VesselRequestBean getVesselRequest(int requestId) throws Exception {
		VesselRequestBean objVesselRequestBean = new VesselRequestBean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VesselRequestQueryUtil.GET_VESSEL_REQUEST, new Object[] { requestId });
			for (Map<String, Object> row : rows) {
				objVesselRequestBean.setRequestId((Long.parseLong(row.get("REQUEST_ID").toString())));
				objVesselRequestBean.setDeliveryPort((String) row.get("DELIVERY_PORT"));
				objVesselRequestBean.setDeliveryPortApproved((String) row.get("DELIVERY_PORT_APPROVED"));
				if (row.get("EFFECTIVE_TUES") != null) {
					objVesselRequestBean.setEffectiveTues(Double.valueOf((Long) row.get("EFFECTIVE_TUES")));
				}
				if (row.get("EFFECTIVE_TUES_APPROVED") != null) {
					objVesselRequestBean.setEffectiveTuesApproved(Double.valueOf((Long) row.get("EFFECTIVE_TUES_APPROVED")) );
				}
				if (row.get("NOMINAL_TUES") != null) {
					objVesselRequestBean.setNominalTues(Double.valueOf((Long) row.get("NOMINAL_TUES")) );
				}
				if (row.get("NOMINAL_TUES_APPROVED") != null) {
					objVesselRequestBean.setNominalTuesApproved(Double.valueOf((Long) row.get("NOMINAL_TUES_APPROVED")) );
				}
				objVesselRequestBean.setHireRateApproved((String) row.get("HIRE_RATE_APPROVED"));
				objVesselRequestBean.setHireRateExpectation((String) row.get("HIRE_RATE_EXPECTATION"));
				objVesselRequestBean.setLayCan((String) row.get("LAYCAN"));
				objVesselRequestBean.setLayCanApproved((String) row.get("LAYCAN_APPROVED"));
				objVesselRequestBean.setPeriod((String) row.get("PERIOD"));
				objVesselRequestBean.setPeriodApproved((String) row.get("PERIOD_APPROVED"));
				objVesselRequestBean.setPortRotation((String) row.get("PORT_ROTATION"));
				objVesselRequestBean.setReDeliveryPort((String) row.get("RE_DELIVERY_PORT"));
				objVesselRequestBean.setReDeliveryPortApproved((String) row.get("RE_DELIVERY_PORT_APPROVED"));
				objVesselRequestBean.setRemarks((String) row.get("REMARKS"));
				objVesselRequestBean.setRemarksApproved((String) row.get("REMARKS_APPROVED"));
				objVesselRequestBean.setSectorCode((String) row.get("SECTOR_CODE"));
				objVesselRequestBean.setStatus((String) row.get("STATUS"));
				objVesselRequestBean.setVesselName((String) row.get("VESSEL_NAME"));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return objVesselRequestBean;
	}

	/*************** UPDATE DRAFT ************************************/
	@Override
	public boolean updateVesselRequestDraft(VesselRequestBean objVesselRequestBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean issucces = false;
		int value = 0;
		VesselRequestBean oldVesselRequest = getVesselRequest(Integer.parseInt(String.valueOf((objVesselRequestBean.getRequestId()))));
		try {

			value = jdbcTemplate.update(VesselRequestQueryUtil.UPDATE_VESSEL_REQUEST_DRAFT,
					new Object[] { objVesselRequestBean.getSectorCode(), objVesselRequestBean.getRemarks(), objVesselRequestBean.getStatus(),
							objVesselRequestBean.getPeriod(), objVesselRequestBean.getLayCan(), objVesselRequestBean.getHireRateExpectation(),
							objVesselRequestBean.getPortRotation(), objVesselRequestBean.getDeliveryPort(), objVesselRequestBean.getReDeliveryPort(),
							objVesselRequestBean.getNominalTues(), objVesselRequestBean.getEffectiveTues(), objVesselRequestBean.getVesselName(),
							objVesselRequestBean.getRequestId() });

			if (value != 0) {
				UserLog userLog = userlogDao.userLogForUpdate(oldVesselRequest, objVesselRequestBean, objVesselRequestBean.getRequestId().toString(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldVesselRequest, objVesselRequestBean, userLog, null);
				issucces = true;
			}

		} catch (Exception ae) {
			//LOGGER.error("Error in Update Draft", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	

	/***************
	 * UPDATE REQUEST APPROVAL
	 ************************************/
	@Override
	public boolean updateRequestApproval(VesselRequestBean objVesselRequestBean) throws Exception {
		boolean issucces = false;
		int value = 0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			VesselRequestBean oldVesselRequest = getVesselRequest(Integer.parseInt(String.valueOf((objVesselRequestBean.getRequestId()))));
			value = jdbcTemplate
					.update(VesselRequestQueryUtil.UPDATE_VESSEL_REQUEST_REQUEST_APPROVAL,
							new Object[] { objVesselRequestBean.getSectorCode(), objVesselRequestBean.getRemarks(), objVesselRequestBean.getStatus(),
									objVesselRequestBean.getPeriod(), objVesselRequestBean.getLayCan(),
									objVesselRequestBean.getHireRateExpectation(), objVesselRequestBean.getPortRotation(),
									objVesselRequestBean.getDeliveryPort(), objVesselRequestBean.getReDeliveryPort(),
									objVesselRequestBean.getNominalTues(), objVesselRequestBean.getEffectiveTues(),
									objVesselRequestBean.getVesselName(), objVesselRequestBean.getPeriodApproved(),
									objVesselRequestBean.getHireRateApproved(), objVesselRequestBean.getDeliveryPortApproved(),
									objVesselRequestBean.getReDeliveryPortApproved(), objVesselRequestBean.getNominalTuesApproved(),
									objVesselRequestBean.getEffectiveTuesApproved(), objVesselRequestBean.getLayCanApproved(),
									objVesselRequestBean.getRemarksApproved(), objVesselRequestBean.getRequestId() });

			if (value != 0) {
				UserLog userLog = userlogDao.userLogForUpdate(oldVesselRequest, objVesselRequestBean, objVesselRequestBean.getRequestId().toString(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldVesselRequest, objVesselRequestBean, userLog, null);
				issucces = true;
			}

		} catch (Exception ae) {
			//LOGGER.error("Error in Update Draft", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	/*************** APPROVED ************************************/
	@Override
	@Transactional
	public boolean approved(VesselRequestBean objVesselRequestBean) throws Exception {
		boolean issucces = false;
		int value = 0;
		Integer detailValue = 0;
		String status = "RA";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			VesselRequestBean oldVesselRequest = getVesselRequest(Integer.parseInt(String.valueOf((objVesselRequestBean.getRequestId()))));
			value = jdbcTemplate
					.update(VesselRequestQueryUtil.UPDATE_VESSEL_REQUEST_APPROVED,
							new Object[] { objVesselRequestBean.getSectorCode(), objVesselRequestBean.getRemarks(), objVesselRequestBean.getStatus(),
									objVesselRequestBean.getPeriod(), objVesselRequestBean.getLayCan(),
									objVesselRequestBean.getHireRateExpectation(), objVesselRequestBean.getPortRotation(),
									objVesselRequestBean.getDeliveryPort(), objVesselRequestBean.getReDeliveryPort(),
									objVesselRequestBean.getNominalTues(), objVesselRequestBean.getEffectiveTues(),
									objVesselRequestBean.getVesselName(), objVesselRequestBean.getPeriodApproved(),
									objVesselRequestBean.getHireRateApproved(), objVesselRequestBean.getDeliveryPortApproved(),
									objVesselRequestBean.getReDeliveryPortApproved(), objVesselRequestBean.getNominalTuesApproved(),
									objVesselRequestBean.getEffectiveTuesApproved(), objVesselRequestBean.getLayCanApproved(),
									objVesselRequestBean.getRemarksApproved(), objVesselRequestBean.getRequestId() });
			if (value != 0) {
				UserLog userLog = userlogDao.userLogForUpdate(oldVesselRequest, objVesselRequestBean, objVesselRequestBean.getRequestId().toString(), userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldVesselRequest, objVesselRequestBean, userLog, null);
				detailValue = jdbcTemplate.queryForInt(VesselRequestQueryUtil.INSERT_VESSEL_APPROVAL, new Object[] { objVesselRequestBean.getRequestId(),
						objVesselRequestBean.getVesselName(), status });
				if (detailValue != 0) {
					UserLog userLog1 = userlogDao.userLogForInsert(objVesselRequestBean, detailValue.toString(), userDetails.getUserId());
					auditLogDao.auditLogForInsert(objVesselRequestBean, userLog1, null);
					issucces = true;
				}
			}
		} catch (Exception ae) {
			//LOGGER.error("Error in Update Approved", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public boolean deleteVesselRequest(int requestId) throws Exception {
		boolean issucces = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Integer requestId1 = requestId;
		try {
			VesselRequestBean oldVesselRequest = getVesselRequest(requestId);
			int detailValue = jdbcTemplate.update(VesselRequestQueryUtil.DELETE_VESSEL_APPROVAL, requestId);

			int value = jdbcTemplate.update(VesselRequestQueryUtil.DELETE_VESSEL_REQUEST, requestId);

			if (detailValue != 0 && value != 0) {
				UserLog userLog = userlogDao.userLogForDelete(oldVesselRequest, requestId1.toString(), userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldVesselRequest, userLog, null);
				issucces = true;
			}

		} catch (Exception e) {
			//LOGGER.error("Error in Delete", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	@Override
	public List<VesselSectorBean> getSector() throws CustomException {
		List<VesselSectorBean> lSectorList = new ArrayList<VesselSectorBean>();
		List<String> slSectorList = new ArrayList<String>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VesselRequestQueryUtil.GET_SECTOR_LIST);

			for (Map<String, Object> row : rows) {
				slSectorList.add((String) row.get("sector"));
			}

			List<Map<String, Object>> rowsPortRotation = jdbcTemplate.queryForList(VesselRequestQueryUtil.GET_PORT_ROTATION);
			for (Map<String, Object> row : rowsPortRotation) {
				VesselSectorBean vesselSectorBean = new VesselSectorBean();
				vesselSectorBean.setSectorCode((String) row.get("SECTOR_ID"));
				vesselSectorBean.setPortRotation((String) row.get("PORT_ROTATION"));
				lSectorList.add(vesselSectorBean);
				slSectorList.remove(vesselSectorBean.getSectorCode());
			}
			for (String sectorCode : slSectorList) {
				VesselSectorBean vesselSectorBean = new VesselSectorBean();
				vesselSectorBean.setSectorCode(sectorCode);
				lSectorList.add(vesselSectorBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSector", e);
		}
		return lSectorList;
	}
}
