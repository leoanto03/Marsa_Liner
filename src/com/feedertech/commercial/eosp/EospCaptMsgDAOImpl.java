package com.feedertech.commercial.eosp;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogUtil;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.operations.vesselrequest.VesselSectorBean;

@Repository
public class EospCaptMsgDAOImpl implements EospCaptMsgDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(EospCaptMsgDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogUtil auditLogUtil;

	/***************
	 * GET VESSEL REQUEST LIST
	 ************************************/
	@Override
	public List<EospCaptMsgBean> getEospCaptMsgList(int limit, int offset) throws Exception {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<EospCaptMsgBean> lEospCaptMsgBean = jdbcTemplate.query(EospCaptMsgQueryUtil.GET_LIST, new BeanPropertyRowMapper<>(
					EospCaptMsgBean.class));
			return lEospCaptMsgBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public List getPortList() {
		List alResultPortList = new ArrayList();
		EospCaptMsgBean objbean = null;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EospCaptMsgQueryUtil.GET_PORT_LIST);
			for (Map<String, Object> row : rows) {
				objbean = new EospCaptMsgBean();
				objbean.setId(String.valueOf(row.get("port_code")));
				objbean.setText(String.valueOf(row.get("port_name")));
				alResultPortList.add(objbean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselList", e);
		}

		return alResultPortList;
	}

	/*************** Insert Draft ************************************/
	@Override
	public boolean insertVesselRequest(EospCaptMsgBean objEospCaptMsgBean) throws Exception {

		boolean issucces = false;
		int value = 0;

		try {
			value = jdbcTemplate.update(EospCaptMsgQueryUtil.INSERT_VESSEL_REQUEST, new Object[] { objEospCaptMsgBean.getSectorCode(),
					objEospCaptMsgBean.getRemarks(), objEospCaptMsgBean.getStatus(), objEospCaptMsgBean.getPeriod(), objEospCaptMsgBean.getLayCan(),
					objEospCaptMsgBean.getHireRateExpectation(), objEospCaptMsgBean.getPortRotation(), objEospCaptMsgBean.getDeliveryPort(),
					objEospCaptMsgBean.getReDeliveryPort(), objEospCaptMsgBean.getNominalTues(), objEospCaptMsgBean.getEffectiveTues() });
			if (value != 0) {
				issucces = true;
			}
		} catch (Exception ae) {
			//LOGGER.error("Error in addCodeStandard", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	/*************** UPDATE DRAFT ************************************/
	@Override
	public boolean updateVesselRequestDraft(EospCaptMsgBean objEospCaptMsgBean) throws Exception {

		boolean issucces = false;
		int value = 0;

		try {

			value = jdbcTemplate.update(EospCaptMsgQueryUtil.UPDATE_VESSEL_REQUEST_DRAFT, new Object[] { objEospCaptMsgBean.getSectorCode(),
					objEospCaptMsgBean.getRemarks(), objEospCaptMsgBean.getStatus(), objEospCaptMsgBean.getPeriod(), objEospCaptMsgBean.getLayCan(),
					objEospCaptMsgBean.getHireRateExpectation(), objEospCaptMsgBean.getPortRotation(), objEospCaptMsgBean.getDeliveryPort(),
					objEospCaptMsgBean.getReDeliveryPort(), objEospCaptMsgBean.getNominalTues(), objEospCaptMsgBean.getEffectiveTues(),
					objEospCaptMsgBean.getVesselName(), objEospCaptMsgBean.getRequestId() });

			if (value != 0) {
				issucces = true;
			}

		} catch (Exception ae) {
			//LOGGER.error("Error in Update Draft", ae);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return issucces;
	}

	/*************** EDIT LIST ************************************/
	@Override
	public EospCaptMsgBean getVesselRequest(int requestId) throws Exception {
		EospCaptMsgBean objEospCaptMsgBean = new EospCaptMsgBean();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EospCaptMsgQueryUtil.GET_VESSEL_REQUEST, new Object[] { requestId });
			for (Map<String, Object> row : rows) {
				objEospCaptMsgBean.setRequestId(((BigDecimal) row.get("REQUEST_ID")).longValueExact());
				objEospCaptMsgBean.setDeliveryPort((String) row.get("DELIVERY_PORT"));
				objEospCaptMsgBean.setDeliveryPortApproved((String) row.get("DELIVERY_PORT_APPROVED"));
				if (row.get("EFFECTIVE_TUES") != null) {
					objEospCaptMsgBean.setEffectiveTues(((BigDecimal) row.get("EFFECTIVE_TUES")).doubleValue());
				}
				if (row.get("EFFECTIVE_TUES_APPROVED") != null) {
					objEospCaptMsgBean.setEffectiveTuesApproved(((BigDecimal) row.get("EFFECTIVE_TUES_APPROVED")).doubleValue());
				}
				if (row.get("NOMINAL_TUES") != null) {
					objEospCaptMsgBean.setNominalTues(((BigDecimal) row.get("NOMINAL_TUES")).doubleValue());
				}
				if (row.get("NOMINAL_TUES_APPROVED") != null) {
					objEospCaptMsgBean.setNominalTuesApproved(((BigDecimal) row.get("NOMINAL_TUES_APPROVED")).doubleValue());
				}
				objEospCaptMsgBean.setHireRateApproved((String) row.get("HIRE_RATE_APPROVED"));
				objEospCaptMsgBean.setHireRateExpectation((String) row.get("HIRE_RATE_EXPECTATION"));
				objEospCaptMsgBean.setLayCan((String) row.get("LAYCAN"));
				objEospCaptMsgBean.setLayCanApproved((String) row.get("LAYCAN_APPROVED"));
				objEospCaptMsgBean.setPeriod((String) row.get("PERIOD"));
				objEospCaptMsgBean.setPeriodApproved((String) row.get("PERIOD_APPROVED"));
				objEospCaptMsgBean.setPortRotation((String) row.get("PORT_ROTATION"));
				objEospCaptMsgBean.setReDeliveryPort((String) row.get("RE_DELIVERY_PORT"));
				objEospCaptMsgBean.setReDeliveryPortApproved((String) row.get("RE_DELIVERY_PORT_APPROVED"));
				objEospCaptMsgBean.setRemarks((String) row.get("REMARKS"));
				objEospCaptMsgBean.setRemarksApproved((String) row.get("REMARKS_APPROVED"));
				objEospCaptMsgBean.setSectorCode((String) row.get("SECTOR_CODE"));
				objEospCaptMsgBean.setStatus((String) row.get("STATUS"));
				objEospCaptMsgBean.setVesselName((String) row.get("VESSEL_NAME"));
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return objEospCaptMsgBean;
	}

	/***************
	 * UPDATE REQUEST APPROVAL
	 ************************************/
	@Override
	public boolean updateRequestApproval(EospCaptMsgBean objEospCaptMsgBean) throws Exception {
		boolean issucces = false;
		int value = 0;

		try {

			value = jdbcTemplate.update(
					EospCaptMsgQueryUtil.UPDATE_VESSEL_REQUEST_REQUEST_APPROVAL,
					new Object[] { objEospCaptMsgBean.getSectorCode(), objEospCaptMsgBean.getRemarks(), objEospCaptMsgBean.getStatus(),
							objEospCaptMsgBean.getPeriod(), objEospCaptMsgBean.getLayCan(), objEospCaptMsgBean.getHireRateExpectation(),
							objEospCaptMsgBean.getPortRotation(), objEospCaptMsgBean.getDeliveryPort(), objEospCaptMsgBean.getReDeliveryPort(),
							objEospCaptMsgBean.getNominalTues(), objEospCaptMsgBean.getEffectiveTues(), objEospCaptMsgBean.getVesselName(),
							objEospCaptMsgBean.getPeriodApproved(), objEospCaptMsgBean.getHireRateApproved(),
							objEospCaptMsgBean.getDeliveryPortApproved(), objEospCaptMsgBean.getReDeliveryPortApproved(),
							objEospCaptMsgBean.getNominalTuesApproved(), objEospCaptMsgBean.getEffectiveTuesApproved(),
							objEospCaptMsgBean.getLayCanApproved(), objEospCaptMsgBean.getRemarksApproved(), objEospCaptMsgBean.getRequestId() });

			if (value != 0) {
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
	public boolean approved(EospCaptMsgBean objEospCaptMsgBean) throws Exception {
		boolean issucces = false;
		int value = 0, detailValue = 0;
		String status = "RA";
		try {
			value = jdbcTemplate.update(
					EospCaptMsgQueryUtil.UPDATE_VESSEL_REQUEST_APPROVED,
					new Object[] { objEospCaptMsgBean.getSectorCode(), objEospCaptMsgBean.getRemarks(), objEospCaptMsgBean.getStatus(),
							objEospCaptMsgBean.getPeriod(), objEospCaptMsgBean.getLayCan(), objEospCaptMsgBean.getHireRateExpectation(),
							objEospCaptMsgBean.getPortRotation(), objEospCaptMsgBean.getDeliveryPort(), objEospCaptMsgBean.getReDeliveryPort(),
							objEospCaptMsgBean.getNominalTues(), objEospCaptMsgBean.getEffectiveTues(), objEospCaptMsgBean.getVesselName(),
							objEospCaptMsgBean.getPeriodApproved(), objEospCaptMsgBean.getHireRateApproved(),
							objEospCaptMsgBean.getDeliveryPortApproved(), objEospCaptMsgBean.getReDeliveryPortApproved(),
							objEospCaptMsgBean.getNominalTuesApproved(), objEospCaptMsgBean.getEffectiveTuesApproved(),
							objEospCaptMsgBean.getLayCanApproved(), objEospCaptMsgBean.getRemarksApproved(), objEospCaptMsgBean.getRequestId() });
			if (value != 0) {
				detailValue = jdbcTemplate.update(EospCaptMsgQueryUtil.INSERT_VESSEL_APPROVAL, new Object[] { objEospCaptMsgBean.getRequestId(),
						objEospCaptMsgBean.getVesselName(), status });
				if (detailValue != 0) {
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
		try {
			int detailValue = jdbcTemplate.update(EospCaptMsgQueryUtil.DELETE_VESSEL_APPROVAL, requestId);

			int value = jdbcTemplate.update(EospCaptMsgQueryUtil.DELETE_VESSEL_REQUEST, requestId);

			if (detailValue != 0 && value != 0) {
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
		List<VesselSectorBean> lSectorList = new ArrayList<>();
		List<String> slSectorList = new ArrayList<>();
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(EospCaptMsgQueryUtil.GET_SECTOR_LIST);

			for (Map<String, Object> row : rows) {
				slSectorList.add((String) row.get("sector"));
			}

			List<Map<String, Object>> rowsPortRotation = jdbcTemplate.queryForList(EospCaptMsgQueryUtil.GET_PORT_ROTATION);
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
