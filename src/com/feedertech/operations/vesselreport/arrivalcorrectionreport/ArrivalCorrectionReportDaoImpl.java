package com.feedertech.operations.vesselreport.arrivalcorrectionreport;

import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.commercial.bunkerType.ArrivalBunkerTypeBean;
import com.feedertech.commercial.bunkerType.BunkerTypeBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesDtlBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailDAO;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.vesselreport.departurereport.VesselDepartureReportBean;
import com.feedertech.operations.vesselreport.departurereport.VesselDepartureReportQueryUtil;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageDAOImpl;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageQueryUtil;

@Repository
@Transactional
public class ArrivalCorrectionReportDaoImpl implements IArrivalCorrectionReportDao {
	//private final static Logger LOGGER = LoggerFactory.getLogger(ArrivalCorrectionReportDaoImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	AgencyTariffDetailDAO agencyTariffDetailDAO;
	
	@Override
	public ArrivalCorrectionReportResultBean getVesselList(boolean isAgent, String userPort) {
		ArrivalCorrectionReportResultBean resultBean = new ArrivalCorrectionReportResultBean();
		List<SelectivityBean> vesselList = new ArrayList<>();
		try {
			if (isAgent == false) {
				vesselList = jdbcTemplate.query(ArrivalCorrectionReportQueryUtil.getActiveVessels(null), new BeanPropertyRowMapper<>(
						SelectivityBean.class));
			} else if (userPort != null && !userPort.isEmpty()) {
				vesselList = jdbcTemplate.query(ArrivalCorrectionReportQueryUtil.getActiveVessels(userPort), new BeanPropertyRowMapper<>(
						SelectivityBean.class));
			}
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public ArrivalCorrectionReportResultBean getVoyageList(String vesselCode, boolean isAgent, String userPort) {
		ArrivalCorrectionReportResultBean resultBean = new ArrivalCorrectionReportResultBean();
		List<SelectivityBean> voyageList = new ArrayList<>();
		try {
			if (isAgent == false) {
				voyageList = jdbcTemplate.query(ArrivalCorrectionReportQueryUtil.getVoyageByVesselId(null), new BeanPropertyRowMapper<>(
						SelectivityBean.class), vesselCode);
			} else if (userPort != null && !userPort.isEmpty()) {
				voyageList = jdbcTemplate.query(ArrivalCorrectionReportQueryUtil.getVoyageByVesselId(userPort),
						new BeanPropertyRowMapper<>(SelectivityBean.class), vesselCode);
			}
			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public ArrivalCorrectionReportResultBean getPortList(String voyageId, boolean isAgent, String userPort) {
		ArrivalCorrectionReportResultBean resultBean = new ArrivalCorrectionReportResultBean();
		List<SelectivityBean> portList = new ArrayList<>();
		try {
			if (isAgent == false) {
				portList = jdbcTemplate.query(ArrivalCorrectionReportQueryUtil.getPortByVoyageId(null), new BeanPropertyRowMapper<>(
						SelectivityBean.class), voyageId);
			} else if (userPort != null && !userPort.isEmpty()) {
				portList = jdbcTemplate.query(ArrivalCorrectionReportQueryUtil.getPortByVoyageId(userPort), new BeanPropertyRowMapper<>(
						SelectivityBean.class), voyageId);
			}

			resultBean.setPortList(portList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			resultBean.setMessage("failure");
			//LOGGER.error("Error in ", e);

		}
		return resultBean;
	}

	@Override
	public ArrivalCorrectionReportResultBean getArrivalReportList(ArrivalCorrectionReportBean arrivalReport, boolean isAgent, String userPort) {
		ArrivalCorrectionReportResultBean resultBean = new ArrivalCorrectionReportResultBean();
		List<ArrivalCorrectionReportBean> arrivalReportList = new ArrayList<>();
		try {
			if (isAgent == false) {
				arrivalReportList = jdbcTemplate.query(ArrivalCorrectionReportQueryUtil.getVesselArrivalReport(arrivalReport, null),
						new BeanPropertyRowMapper<>(ArrivalCorrectionReportBean.class));
			} else if (userPort != null && !userPort.isEmpty()) {
				arrivalReportList = jdbcTemplate.query(ArrivalCorrectionReportQueryUtil.getVesselArrivalReport(arrivalReport, userPort),
						new BeanPropertyRowMapper<>(ArrivalCorrectionReportBean.class));
			}
			resultBean.setArrivalReportList(arrivalReportList);
			resultBean.setMessage("success");
			
			try {
				ArrivalCorrectionReportBean beanLog = new ArrivalCorrectionReportBean();
				auditLogDao.auditLogForInsertList(beanLog, "", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		} catch (Exception e) {
			resultBean.setMessage("failure");
			//LOGGER.error("Error in ", e);
		}
		return resultBean;
	}

	@Override
	public List<Integer> getContainerList(ArrivalCorrectionReportBean arrivalReport) {
		List<Integer> containerList = new ArrayList<>();
		try {
			Integer maxPortSeq = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.SELECT_MAX_PORT_SEQUENCE, Integer.class,
					arrivalReport.getVoyageId());

			Integer minPortSeq = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.SELECT_MIN_PORT_SEQUENCE, Integer.class,
					arrivalReport.getVoyageId());
			int totaldis20 = 0, totaldis40 = 0;
			if (maxPortSeq == Integer.parseInt(arrivalReport.getPortSeq())) {
				Integer tempSeq = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.SELECT_TEMP_SEQUENCE, Integer.class,
						arrivalReport.getVoyageId(), arrivalReport.getPortCode(), arrivalReport.getPortCode());
				String dischargequery = ArrivalCorrectionReportQueryUtil.containersdischargeif(arrivalReport, tempSeq);

				List<Map<String, Object>> resultlist = jdbcTemplate.queryForList(dischargequery);
				for (Map<String, Object> row : resultlist) {
					if (row.get("total20") != null) {
						totaldis20 = Integer.parseInt(row.get("total20").toString());
					}
					if (row.get("total40") != null) {
						totaldis40 = Integer.parseInt(row.get("total40").toString());
					}
					containerList.add(new Integer(totaldis20));
					containerList.add(new Integer(totaldis40));
				}
			} else {
				/**
				 * Current Discharged Details From Loading Summary ,by passing Arrival Report direct details
				 */
				/*String dischargequery = VesselArrivalReportQueryUtil.containersdischargeelse(arrivalReport,
						Integer.parseInt(arrivalReport.getPortSeq()));

				List<Map<String, Object>> resultlist = jdbcTemplate.queryForList(dischargequery);
				for (Map<String, Object> row : resultlist) {
					if (row.get("total20") != null) {
						totaldis20 = Integer.parseInt(row.get("total20").toString());
					}
					if (row.get("total40") != null) {
						totaldis40 = Integer.parseInt(row.get("total40").toString());
					}
				}*/
				
				/**
				 * Previous Voyage port Discharged Details From Loading Summary ,by passing Previous voyage,Max PortSeq,Port 
				 * from Arrival Report direct details
				 */
				int preVoyTotalDis20=0,preVoyTotalDis40=0;
				String previousVoyageDischargeQuery= ArrivalCorrectionReportQueryUtil.GET_PRE_VOYAGE(arrivalReport.getVoyageId(),arrivalReport.getPortCode(),
						Integer.parseInt(arrivalReport.getPortSeq()));
				
				List<Map<String, Object>> preVoyageResultLs = jdbcTemplate.queryForList(previousVoyageDischargeQuery);
				for (Map<String, Object> rowValToIterate : preVoyageResultLs) {
					if (rowValToIterate.get("total20") != null) {
						preVoyTotalDis20 = Integer.parseInt(rowValToIterate.get("total20").toString());
					}
					if (rowValToIterate.get("total40") != null) {
						preVoyTotalDis40 = Integer.parseInt(rowValToIterate.get("total40").toString());
					}
				}
				containerList.add(new Integer(preVoyTotalDis20));
				containerList.add(new Integer(preVoyTotalDis40));
			}
		} catch (Exception e) {
			containerList.add(new Integer(0));
			containerList.add(new Integer(0));
			//LOGGER.error("Error in ", e);
		}
		return containerList;
	}

	@Override
	public List<BunkerTypeBean> getBunkerTypeList() {
		List<BunkerTypeBean> bunkerList = new ArrayList<>();
		try {
			bunkerList = jdbcTemplate.query(ArrivalCorrectionReportQueryUtil.SELECT_BUNKER_TYPE_LIST, new BeanPropertyRowMapper<>(
					BunkerTypeBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return bunkerList;
	}

	@Override
	public String checkVesselArrivalExists(ArrivalCorrectionReportBean vesselArrivalReport) {
		String displaymsg = "";
		int sequence = Integer.parseInt(vesselArrivalReport.getPortSeq());
		int tempseq = sequence - 1;
		boolean flag = false;

		Long vesselHdrCount = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.CHECK_VESSEL_ARRIVAL_BY_VOYAGE_PORT, Long.class,
				vesselArrivalReport.getVoyageId(), vesselArrivalReport.getPortCode(), vesselArrivalReport.getPortSeq());
		if (vesselHdrCount > 0) {
			displaymsg = "arrivalexists";
			flag = true;
		}else{
			Long portCount = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.CHECK_VESSEL_ARRIVAL_BY_VOYAGE_PORT_SEQ, Long.class,
					vesselArrivalReport.getVoyageId(), vesselArrivalReport.getPortSeq());
			if(portCount > 0){
				displaymsg = "arrivalexists";
				flag = true;
			}
		}
		if (tempseq > 0 && flag == false) {

			String tempPortCode = portCode(vesselArrivalReport.getVoyageId(), tempseq);

			Long tempcount = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.CHECK_VESSEL_ARRIVAL_BY_VOYAGE_PORT, Long.class,
					vesselArrivalReport.getVoyageId(), tempPortCode, tempseq+"");

			if (tempcount == 0) {
				displaymsg = "arrivalmsg";
			}

			Long departureCount = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.CHECK_VESSEL_DEPARTURE_BY_VOYAGE_PORT, Long.class,
					vesselArrivalReport.getVoyageId(), tempPortCode, tempseq+"");
			if (departureCount == null || departureCount == 0) {
				displaymsg = "departuremsg";
			}
		}

		return displaymsg;
	}

	@Override
	public String portCode(String voyageId, int seqId) {
		String tempPortCode = "";
		try {
			tempPortCode = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.SELECT_PORT_ID_BY_VOYAGE_PORTSEQ, String.class, voyageId, seqId);
		} catch (Exception e) {

		}
		return tempPortCode;
	}

	@Override
	public String vesselCode(String vesselName) {
		String vesselCode = "";
		try {
			vesselCode = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.SELECT_VESSEL, String.class, vesselName,vesselName);
		} catch (Exception e) {

		}
		return vesselCode;
	}

	@Override
	public ArrivalCorrectionReportResultBean insertVesslArrivalReport(ArrivalCorrectionReportBean vesselArrivalReport) {
		ArrivalCorrectionReportResultBean resultBean = new ArrivalCorrectionReportResultBean();
		String arrivalId = "";
		arrivalId = generateVesselArrivalId();
		vesselArrivalReport.setArrivalId(arrivalId);
		try {
			Map<String, Object> vesselArrivalReportMap = new HashMap<>();
			vesselArrivalReportMap.put("arrivalRptId", vesselArrivalReport.getArrivalId());
			vesselArrivalReportMap.put("voyageId", vesselArrivalReport.getVoyageId());
			vesselArrivalReportMap.put("vesselCode", vesselArrivalReport.getVesselCode());
			vesselArrivalReportMap.put("portCode", vesselArrivalReport.getPortCode());
			vesselArrivalReportMap.put("vesselFlag", vesselArrivalReport.getVesselFlag());
			vesselArrivalReportMap.put("harbourDate", vesselArrivalReport.getHarbourDate());
			vesselArrivalReportMap.put("pilotStationDate", vesselArrivalReport.getPilotStationDate());
			vesselArrivalReportMap.put("pilotAway", vesselArrivalReport.getPilotAway());
			vesselArrivalReportMap.put("anchoredDate", vesselArrivalReport.getAnchoredDate());
			vesselArrivalReportMap.put("anchoredAwayDate", vesselArrivalReport.getAnchoredAwayDate());
			vesselArrivalReportMap.put("pilotOnBoardDate", vesselArrivalReport.getPilotOnBoardDate());
			vesselArrivalReportMap.put("berthedOnDate", vesselArrivalReport.getBirthedOnDate());
			vesselArrivalReportMap.put("berthNo", vesselArrivalReport.getBirthNo());
			vesselArrivalReportMap.put("draftFwd", vesselArrivalReport.getForward());
			vesselArrivalReportMap.put("draftAft", vesselArrivalReport.getAfter());
			vesselArrivalReportMap.put("etdDate", vesselArrivalReport.getExpectDepartDate());
			vesselArrivalReportMap.put("sailingDelayHrs", vesselArrivalReport.getBerthingDelayHour());
			vesselArrivalReportMap.put("sailingDelaryMins", vesselArrivalReport.getBerthingDelayMin());
			vesselArrivalReportMap.put("comments", vesselArrivalReport.getComments());
			vesselArrivalReportMap.put("portSequence", vesselArrivalReport.getPortSeq());
			vesselArrivalReportMap.put("tug1Hour", vesselArrivalReport.getTug1Hour());
			vesselArrivalReportMap.put("tug1Min", vesselArrivalReport.getTug1Min());
			vesselArrivalReportMap.put("tug2Hour", vesselArrivalReport.getTug2Hour());
			vesselArrivalReportMap.put("tug2Min", vesselArrivalReport.getTug2Min());
			vesselArrivalReportMap.put("tug3Hour", vesselArrivalReport.getTug3Hour());
			vesselArrivalReportMap.put("tug3Min", vesselArrivalReport.getTug3Min());
			vesselArrivalReportMap.put("tug4Hour", vesselArrivalReport.getTug4Hour());
			vesselArrivalReportMap.put("tug4Min", vesselArrivalReport.getTug4Min());
			vesselArrivalReportMap.put("createdBy", vesselArrivalReport.getCreatedBy());
			vesselArrivalReportMap.put("pilotHrs", vesselArrivalReport.getPilotHrs());
			int noOfTugs = 0;
			if ((vesselArrivalReport.getTug1Hour() != null && !vesselArrivalReport.getTug1Hour().isEmpty() && !vesselArrivalReport.getTug1Hour()
					.equals("00"))
					|| (vesselArrivalReport.getTug1Min() != null && !vesselArrivalReport.getTug1Min().isEmpty() && !vesselArrivalReport.getTug1Min()
							.equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug2Hour() != null && !vesselArrivalReport.getTug2Hour().isEmpty() && !vesselArrivalReport.getTug2Hour()
					.equals("00"))
					|| (vesselArrivalReport.getTug2Min() != null && !vesselArrivalReport.getTug2Min().isEmpty() && !vesselArrivalReport.getTug2Min()
							.equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug3Hour() != null && !vesselArrivalReport.getTug3Hour().isEmpty() && !vesselArrivalReport.getTug3Hour()
					.equals("00"))
					|| (vesselArrivalReport.getTug3Min() != null && !vesselArrivalReport.getTug3Min().isEmpty() && !vesselArrivalReport.getTug3Min()
							.equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug4Hour() != null && !vesselArrivalReport.getTug4Hour().isEmpty() && !vesselArrivalReport.getTug4Hour()
					.equals("00"))
					|| (vesselArrivalReport.getTug4Min() != null && !vesselArrivalReport.getTug4Min().isEmpty() && !vesselArrivalReport.getTug4Min()
							.equals("00"))) {
				noOfTugs++;
			}

			vesselArrivalReport.setNoOfTugs(noOfTugs + "");
			vesselArrivalReportMap.put("noOfTugs", noOfTugs);
			String totalTugBerthingTime = totalBerthingHourMins(vesselArrivalReport);
			vesselArrivalReportMap.put("tugBerthingTime", totalTugBerthingTime);

			if (vesselArrivalReport.getArrivalId() != null) {

				UserLog userLog = userlogDao.userLogForInsert(vesselArrivalReport, "B" + vesselArrivalReport.getArrivalId(),
						vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(vesselArrivalReport, userLog, null);

			}

			namedParameterJdbcTemplate.update(ArrivalCorrectionReportQueryUtil.INSERT_VESSEL_ARRIVAL_HDR, vesselArrivalReportMap);

			if (vesselArrivalReport.getArrivalId() != null) {

				UserLog userLog = userlogDao.userLogForInsert(vesselArrivalReport, vesselArrivalReport.getArrivalId(),
						vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(vesselArrivalReport, userLog, null);

			}

			List<ArrivalBunkerTypeBean> bunkerTypeList = vesselArrivalReport.getBunkerTypeList();
			for (ArrivalBunkerTypeBean bunkerType : bunkerTypeList) {
				bunkerType.setArrivalRptId(vesselArrivalReport.getArrivalId());
				UserLog userLog = userlogDao.userLogForInsert(bunkerType, "B" + vesselArrivalReport.getArrivalId() + ',' + bunkerType.getBunkerId(),
						vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselArrivalReport.getArrivalId());
				
				Double quantityRate = null;
				if(bunkerType.getQuantityRate() != null && !bunkerType.getQuantityRate().isEmpty()){
					quantityRate = Double.valueOf(bunkerType.getQuantityRate());
				}

				jdbcTemplate.update(ArrivalCorrectionReportQueryUtil.INSERT_VESSEL_ROB_DTL, vesselArrivalReport.getArrivalId(), bunkerType.getBunkerId(),
						quantityRate);

				userLog = userlogDao.userLogForInsert(bunkerType, vesselArrivalReport.getArrivalId() + ',' + bunkerType.getBunkerId(),
						vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselArrivalReport.getArrivalId());
			}
			
			if ("1".equalsIgnoreCase(vesselArrivalReport.getPortSeq())){
				
				int CheckvoyCount=0;
				int CheckPinCount=0;
				String prevoyage="";
				String emailId ="";
			 List<Map<String, Object>>  voyCount = jdbcTemplate.queryForList(ArrivalCorrectionReportQueryUtil.CheckVoyageCount, new Object[] { vesselArrivalReport.getVoyageId()});
				for (Map  row : voyCount) {
					CheckvoyCount = Integer.parseInt(String.valueOf( row.get("cnt")));
				}
				
						if (CheckvoyCount > 0) {
							List<Map<String, Object>> pinCount = jdbcTemplate.queryForList(ArrivalCorrectionReportQueryUtil.CheckPinCount, new Object[] { vesselArrivalReport.getVoyageId() });
							for (Map row1 : pinCount) {
								CheckPinCount = Integer.parseInt(String.valueOf(row1.get("cnt")));
							}
						}
						
					if(CheckPinCount >0 ){	
						
						List<Map<String, Object>> preVoy = jdbcTemplate.queryForList(ArrivalCorrectionReportQueryUtil.getPreVoyage, new Object[] { vesselArrivalReport.getVoyageId() });
						for (Map row2 : preVoy) {
							prevoyage =  String.valueOf(row2.get("pre_voyage")) ;
						}
						
						List<Map<String, Object>> email_id = jdbcTemplate.queryForList(ActualVoyageQueryUtil.getEmail, new Object[] { prevoyage });
						for (Map row2 : email_id) {
							emailId =  String.valueOf(row2.get("email_id")) ;
						}
						
						ActualVoyageDAOImpl.mailNotify(prevoyage,emailId, "Arrival Report");
					}
			}
			 
			resultBean.setSuccess(true);
		} catch (Exception ex) {
			resultBean.setSuccess(false);
			ex.printStackTrace();
		}
		return resultBean;
	}

	
	@Override
	public ArrivalCorrectionReportResultBean insertVesslArrivalReportCr(ArrivalCorrectionReportBean vesselArrivalReport) {
		ArrivalCorrectionReportResultBean resultBean = new ArrivalCorrectionReportResultBean();
		Integer crreqid = 0;
		String arrivalIdCR = "";
		arrivalIdCR = generateVesselArrivalIdCR();
		vesselArrivalReport.setArrivalIdCR(arrivalIdCR);
		String arrivalId = vesselArrivalReport.getArrivalId();
		try {
			Map<String, Object> vesselArrivalReportMap = new HashMap<>();
			vesselArrivalReportMap.put("arrivalId", vesselArrivalReport.getArrivalId());
			vesselArrivalReportMap.put("arrivalRptIdCR", arrivalIdCR);
			vesselArrivalReportMap.put("voyageId", vesselArrivalReport.getVoyageId());
			vesselArrivalReportMap.put("vesselCode", vesselArrivalReport.getVesselCode());
			vesselArrivalReportMap.put("portCode", vesselArrivalReport.getPortCode());
			vesselArrivalReportMap.put("vesselFlag", vesselArrivalReport.getVesselFlag());
			vesselArrivalReportMap.put("harbourDate", vesselArrivalReport.getHarbourDate());
			vesselArrivalReportMap.put("pilotStationDate", vesselArrivalReport.getPilotStationDate());
			vesselArrivalReportMap.put("pilotAway", vesselArrivalReport.getPilotAway());
			vesselArrivalReportMap.put("anchoredDate", vesselArrivalReport.getAnchoredDate());
			vesselArrivalReportMap.put("anchoredAwayDate", vesselArrivalReport.getAnchoredAwayDate());
			vesselArrivalReportMap.put("pilotOnBoardDate", vesselArrivalReport.getPilotOnBoardDate());
			vesselArrivalReportMap.put("berthedOnDate", vesselArrivalReport.getBirthedOnDate());
			vesselArrivalReportMap.put("berthNo", vesselArrivalReport.getBirthNo());
			vesselArrivalReportMap.put("draftFwd", vesselArrivalReport.getForward());
			vesselArrivalReportMap.put("draftAft", vesselArrivalReport.getAfter());
			vesselArrivalReportMap.put("etdDate", vesselArrivalReport.getExpectDepartDate());
			vesselArrivalReportMap.put("sailingDelayHrs", vesselArrivalReport.getBerthingDelayHour());
			vesselArrivalReportMap.put("sailingDelaryMins", vesselArrivalReport.getBerthingDelayMin());
			vesselArrivalReportMap.put("comments", vesselArrivalReport.getComments());
			vesselArrivalReportMap.put("portSequence", vesselArrivalReport.getPortSeq());
			vesselArrivalReportMap.put("tug1Hour", vesselArrivalReport.getTug1Hour());
			vesselArrivalReportMap.put("tug1Min", vesselArrivalReport.getTug1Min());
			vesselArrivalReportMap.put("tug2Hour", vesselArrivalReport.getTug2Hour());
			vesselArrivalReportMap.put("tug2Min", vesselArrivalReport.getTug2Min());
			vesselArrivalReportMap.put("tug3Hour", vesselArrivalReport.getTug3Hour());
			vesselArrivalReportMap.put("tug3Min", vesselArrivalReport.getTug3Min());
			vesselArrivalReportMap.put("tug4Hour", vesselArrivalReport.getTug4Hour());
			vesselArrivalReportMap.put("tug4Min", vesselArrivalReport.getTug4Min());
			vesselArrivalReportMap.put("createdBy", vesselArrivalReport.getCreatedBy());
			vesselArrivalReportMap.put("pilotHrs", vesselArrivalReport.getPilotHrs());
			int noOfTugs = 0;
			if ((vesselArrivalReport.getTug1Hour() != null && !vesselArrivalReport.getTug1Hour().isEmpty() && !vesselArrivalReport.getTug1Hour()
					.equals("00"))
					|| (vesselArrivalReport.getTug1Min() != null && !vesselArrivalReport.getTug1Min().isEmpty() && !vesselArrivalReport.getTug1Min()
							.equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug2Hour() != null && !vesselArrivalReport.getTug2Hour().isEmpty() && !vesselArrivalReport.getTug2Hour()
					.equals("00"))
					|| (vesselArrivalReport.getTug2Min() != null && !vesselArrivalReport.getTug2Min().isEmpty() && !vesselArrivalReport.getTug2Min()
							.equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug3Hour() != null && !vesselArrivalReport.getTug3Hour().isEmpty() && !vesselArrivalReport.getTug3Hour()
					.equals("00"))
					|| (vesselArrivalReport.getTug3Min() != null && !vesselArrivalReport.getTug3Min().isEmpty() && !vesselArrivalReport.getTug3Min()
							.equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug4Hour() != null && !vesselArrivalReport.getTug4Hour().isEmpty() && !vesselArrivalReport.getTug4Hour()
					.equals("00"))
					|| (vesselArrivalReport.getTug4Min() != null && !vesselArrivalReport.getTug4Min().isEmpty() && !vesselArrivalReport.getTug4Min()
							.equals("00"))) {
				noOfTugs++;
			}

			vesselArrivalReport.setNoOfTugs(noOfTugs + "");
			vesselArrivalReportMap.put("noOfTugs", noOfTugs);
			String totalTugBerthingTime = totalBerthingHourMins(vesselArrivalReport);
			vesselArrivalReportMap.put("tugBerthingTime", totalTugBerthingTime);

			if (vesselArrivalReport.getArrivalId() != null) {

				UserLog userLog = userlogDao.userLogForInsert(vesselArrivalReport, "B" + vesselArrivalReport.getArrivalId(),
						vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(vesselArrivalReport, userLog, null);

			}
	
			namedParameterJdbcTemplate.update(ArrivalCorrectionReportQueryUtil.INSERT_VESSEL_ARRIVAL_HDR_CR, vesselArrivalReportMap);

			crreqid = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.GET_LAST_ID, Integer.class);
			resultBean.setCrreqid(crreqid);
			
			if (vesselArrivalReport.getArrivalId() != null) {

				UserLog userLog = userlogDao.userLogForInsert(vesselArrivalReport, vesselArrivalReport.getArrivalId(),
						vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(vesselArrivalReport, userLog, null);

			}

			List<ArrivalBunkerTypeBean> bunkerTypeList = vesselArrivalReport.getBunkerTypeList();
			for (ArrivalBunkerTypeBean bunkerType : bunkerTypeList) {
				bunkerType.setArrivalRptId(vesselArrivalReport.getArrivalId());
				UserLog userLog = userlogDao.userLogForInsert(bunkerType, "B" + vesselArrivalReport.getArrivalId() + ',' + bunkerType.getBunkerId(),
						vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselArrivalReport.getArrivalId());
				
				Double quantityRate = null;
				if(bunkerType.getQuantityRate() != null && !bunkerType.getQuantityRate().isEmpty()){
					quantityRate = Double.valueOf(bunkerType.getQuantityRate());
				}

				jdbcTemplate.update(ArrivalCorrectionReportQueryUtil.INSERT_VESSEL_ROB_DTL_CR, crreqid,vesselArrivalReport.getArrivalIdCR(), bunkerType.getBunkerId(),
						quantityRate);

				userLog = userlogDao.userLogForInsert(bunkerType, vesselArrivalReport.getArrivalId() + ',' + bunkerType.getBunkerId(),
						vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselArrivalReport.getArrivalId());
			}
			
			if ("1".equalsIgnoreCase(vesselArrivalReport.getPortSeq())){
				
				int CheckvoyCount=0;
				int CheckPinCount=0;
				String prevoyage="";
				String emailId ="";
			 List<Map<String, Object>>  voyCount = jdbcTemplate.queryForList(ArrivalCorrectionReportQueryUtil.CheckVoyageCount, new Object[] { vesselArrivalReport.getVoyageId()});
				for (Map  row : voyCount) {
					CheckvoyCount = Integer.parseInt(String.valueOf( row.get("cnt")));
				}
				
						if (CheckvoyCount > 0) {
							List<Map<String, Object>> pinCount = jdbcTemplate.queryForList(ArrivalCorrectionReportQueryUtil.CheckPinCount, new Object[] { vesselArrivalReport.getVoyageId() });
							for (Map row1 : pinCount) {
								CheckPinCount = Integer.parseInt(String.valueOf(row1.get("cnt")));
							}
						}
						
					if(CheckPinCount >0 ){	
						
						List<Map<String, Object>> preVoy = jdbcTemplate.queryForList(ArrivalCorrectionReportQueryUtil.getPreVoyage, new Object[] { vesselArrivalReport.getVoyageId() });
						for (Map row2 : preVoy) {
							prevoyage =  String.valueOf(row2.get("pre_voyage")) ;
						}
						
						List<Map<String, Object>> email_id = jdbcTemplate.queryForList(ActualVoyageQueryUtil.getEmail, new Object[] { prevoyage });
						for (Map row2 : email_id) {
							emailId =  String.valueOf(row2.get("email_id")) ;
						}
						
						ActualVoyageDAOImpl.mailNotify(prevoyage,emailId, "Arrival Report");
					}
			}
			 
			resultBean.setSuccess(true);
		} catch (Exception ex) {
			resultBean.setSuccess(false);
			ex.printStackTrace();
		}
		return resultBean;
	}

	private String generateVesselArrivalId() {
		String arrivalId = "";
		try {
			arrivalId = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.GENERATE_VESSEL_REPORT_ARRIVAL_ID, String.class);
		} catch (Exception ex) {
			throw ex;
		}
		return arrivalId;
	}

	private String generateVesselArrivalIdCR() {
		String arrivalId = "";
		try {
			arrivalId = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.GENERATE_VESSEL_REPORT_ARRIVAL_CR_ID, String.class);
		} catch (Exception ex) {
			throw ex;
		}
		return arrivalId;
	}

	@Override
	public ArrivalCorrectionReportBean getVesselArrivalReport(String vesselArrivalid) {
		ArrivalCorrectionReportBean arrivalReport = null;
		try {
			arrivalReport = editVesselArrivalReportHeader(vesselArrivalid);
			arrivalReport.setBunkerTypeList(getBunkerTypeList(vesselArrivalid));
		} catch (Exception ex) {
			ex.printStackTrace();
			throw ex;
		}
		return arrivalReport;
	}

	
	public ArrivalCorrectionReportBean getVesselArrivalReportcrreq(String vesselArrivalid) {
		ArrivalCorrectionReportBean arrivalReport = null;
		try {
			arrivalReport = editVesselArrivalReportHeaderCRREQ(vesselArrivalid);
			arrivalReport.setBunkerTypeList(getBunkerTypeListcrreq(arrivalReport.getArrivalId()));
		} catch (Exception ex) {
			ex.printStackTrace();
			throw ex;
		}
		return arrivalReport;
	}
	private List<ArrivalBunkerTypeBean> getBunkerTypeList(String vesselArrivalid) {
		List<ArrivalBunkerTypeBean> bunkerTypeList = null;
		try {
			bunkerTypeList = jdbcTemplate.query(ArrivalCorrectionReportQueryUtil.SELECT_BUNKER_TYPE_BY_ARRIVAL_ID,
					new BeanPropertyRowMapper<>(ArrivalBunkerTypeBean.class),vesselArrivalid, vesselArrivalid);
		} catch (Exception e) {
			throw e;
		}
		return bunkerTypeList;
	}
	
	private List<ArrivalBunkerTypeBean> getBunkerTypeListcrreq(String vesselArrivalid) {
		List<ArrivalBunkerTypeBean> bunkerTypeList = null;
		try {
			bunkerTypeList = jdbcTemplate.query(ArrivalCorrectionReportQueryUtil.SELECT_BUNKER_TYPE_BY_ARRIVAL_ID_cr_req,
					new BeanPropertyRowMapper<>(ArrivalBunkerTypeBean.class),vesselArrivalid, vesselArrivalid);
		} catch (Exception e) {
			throw e;
		}
		return bunkerTypeList;
	}

	private ArrivalCorrectionReportBean editVesselArrivalReportHeader(String vesselCorrectionid) {
		ArrivalCorrectionReportBean arrivalReport = null;
		List<ArrivalCorrectionReportBean> correctionList = new ArrayList<>();
//		ArrivalCorrectionReportBean arrivalCorrectionReport = null;
		try {
			String arrival ="";
			arrival = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.GET_Arrival_id,  new Object[] { vesselCorrectionid },String.class);

			Map<String, Object> map = jdbcTemplate.queryForMap(ArrivalCorrectionReportQueryUtil.SELECT_ARRIVAL_REPORT_BY_ID, arrival);
			
			Map<String, Object> map1 = jdbcTemplate.queryForMap(ArrivalCorrectionReportQueryUtil.SELECT_ARRIVAL_REPORT_BY_ID_CR, vesselCorrectionid);

			if (map != null) {
				arrivalReport = new ArrivalCorrectionReportBean();
				if (map.get("correctionId") != null) {
					arrivalReport.setCorrectionId(map.get("correctionId").toString().trim());
				}
				if (map.get("arrivalId") != null) {
					arrivalReport.setArrivalId(map.get("arrivalId").toString().trim());
				}
				if (map.get("voyageId") != null) {
					arrivalReport.setVoyageId(map.get("voyageId").toString().trim());
				}
				if (map.get("vesselCode") != null) {
					arrivalReport.setVesselCode(map.get("vesselCode").toString().trim());
				}
				if (map.get("vesselFlag") != null) {
					arrivalReport.setVesselFlag(map.get("vesselFlag").toString().trim());
				}
				if (map.get("port") != null) {
					arrivalReport.setPortCode(map.get("port").toString().trim());
				}
				if (map.get("harbourDate") != null) {
					arrivalReport.setHarbourDate(map.get("harbourDate").toString().trim());
					// arrivalReport.setHarbourDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getHarbourDate()));
				}
				if (map.get("pilotStationDate") != null) {
					arrivalReport.setPilotStationDate(map.get("pilotStationDate").toString().trim());
					// arrivalReport.setPilotStationDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getPilotStationDate()));
				}
				if (map.get("anchoredDate") != null) {
					arrivalReport.setAnchoredDate(map.get("anchoredDate").toString().trim());
					// arrivalReport.setAnchoredDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getAnchoredDate()));
				}
				if (map.get("anchoredDate") != null) {
					arrivalReport.setAnchoredAwayDate(map.get("anchoredAwayDate").toString().trim());
					// arrivalReport.setAnchoredAwayDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getAnchoredAwayDate()));
				}
				if (map.get("pilotOnBoardDate") != null) {
					arrivalReport.setPilotOnBoardDate(map.get("pilotOnBoardDate").toString().trim());
					// arrivalReport.setPilotOnBoardDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getPilotOnBoardDate()));
				}
				if (map.get("pilotAway") != null) {
					arrivalReport.setPilotAway(map.get("pilotAway").toString().trim());
					// arrivalReport.setPilotOnBoardDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getPilotOnBoardDate()));
				}
				if (map.get("birthedOnDate") != null) {
					arrivalReport.setBirthedOnDate(map.get("birthedOnDate").toString().trim());
					// arrivalReport.setBirthedOnDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getBirthedOnDate()));
				}
				if (map.get("birthNo") != null) {
					arrivalReport.setBirthNo(map.get("birthNo").toString().trim());
				}
				if (map.get("noOfTugs") != null) {
					arrivalReport.setNoOfTugs(map.get("noOfTugs").toString().trim());
				}
				if (map.get("forward") != null) {
					arrivalReport.setForward(map.get("forward").toString().trim());
				}
				if (map.get("after") != null) {
					arrivalReport.setAfter(map.get("after").toString().trim());
				}
				if (map.get("expectDepartDate") != null) {
					arrivalReport.setExpectDepartDate(map.get("expectDepartDate").toString().trim());
					// arrivalReport.setExpectDepartDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getExpectDepartDate()));
				}
				if (map.get("berthingDelayHour") != null) {
					arrivalReport.setBerthingDelayHour(map.get("berthingDelayHour").toString().trim());
					arrivalReport.setBerthingDelay(arrivalReport.getBerthingDelayHour());
				} else {
					arrivalReport.setBerthingDelay("00");
				}
				if (map.get("berthingDelayMin") != null) {
					arrivalReport.setBerthingDelayMin(map.get("berthingDelayMin").toString().trim());
					arrivalReport.setBerthingDelay(arrivalReport.getBerthingDelayHour() + ":" + arrivalReport.getBerthingDelayMin());
				} else {
					arrivalReport.setBerthingDelay(arrivalReport.getBerthingDelayHour() + ":00");
				}
				if (map.get("tug1Hour") != null) {
					arrivalReport.setTug1Hour(map.get("tug1Hour").toString().trim());
					arrivalReport.setTug1(arrivalReport.getTug1Hour());
				} else {
					arrivalReport.setTug1("00");
				}
				if (map.get("tug1Min") != null) {
					arrivalReport.setTug1Min(map.get("tug1Min").toString().trim());
					arrivalReport.setTug1(arrivalReport.getTug1() + ":" + arrivalReport.getTug1Min());
				} else {
					arrivalReport.setTug1(arrivalReport.getTug1() + ":00");
				}
				if (map.get("tug2Hour") != null) {
					arrivalReport.setTug2Hour(map.get("tug2Hour").toString().trim());
					arrivalReport.setTug2(arrivalReport.getTug2Hour());
				} else {
					arrivalReport.setTug2("00");
				}
				if (map.get("tug2Min") != null) {
					arrivalReport.setTug2Min(map.get("tug2Min").toString().trim());
					arrivalReport.setTug2(arrivalReport.getTug2() + ":" + arrivalReport.getTug2Min());
				} else {
					arrivalReport.setTug2(arrivalReport.getTug2() + ":00");
				}
				if (map.get("tug3Hour") != null) {
					arrivalReport.setTug3Hour(map.get("tug3Hour").toString().trim());
					arrivalReport.setTug3(arrivalReport.getTug3Hour());
				} else {
					arrivalReport.setTug3("00");
				}
				if (map.get("tug3Min") != null) {
					arrivalReport.setTug3Min(map.get("tug3Min").toString().trim());
					arrivalReport.setTug3(arrivalReport.getTug3() + ":" + arrivalReport.getTug3Min());
				} else {
					arrivalReport.setTug3(arrivalReport.getTug3() + ":00");
				}
				if (map.get("tug4Hour") != null) {
					arrivalReport.setTug4Hour(map.get("tug4Hour").toString().trim());
					arrivalReport.setTug4(arrivalReport.getTug4Hour());
				} else {
					arrivalReport.setTug4("00");
				}
				if (map.get("tug4Min") != null) {
					arrivalReport.setTug4Min(map.get("tug4Min").toString().trim());
					arrivalReport.setTug4(arrivalReport.getTug4() + ":" + arrivalReport.getTug4Min());
				} else {
					arrivalReport.setTug4(arrivalReport.getTug4() + ":00");
				}
				if (map.get("comments") != null) {
					arrivalReport.setComments(map.get("comments").toString().trim());
				}
				if (map.get("callSign") != null) {
					arrivalReport.setCallSign(map.get("callSign").toString().trim());
				}
				if (map.get("portSeq") != null) {
					arrivalReport.setPortSeq(map.get("portSeq").toString().trim());
					arrivalReport.setPort(arrivalReport.getPortSeq() + " - " + arrivalReport.getPortCode().trim());
				}
				if (map.get("tugBirthTime") != null) {
					arrivalReport.setTugBirthTime(map.get("tugBirthTime").toString().trim());
				}
				if(map.get("pilotHrs")!=null){
					arrivalReport.setPilotHrs(Integer.parseInt(map.get("pilotHrs").toString().trim()));	
				}else{
					arrivalReport.setPilotHrs(null);	
				}
				
			}
			ArrivalCorrectionReportBean arrivalCorrectionReport = new ArrivalCorrectionReportBean();

			if (map1 != null) {
				if (map1.get("correctionId") != null) {
					arrivalCorrectionReport.setCorrectionId(map1.get("correctionId").toString().trim());
				}
				if (map1.get("arrivalId") != null) {
					arrivalCorrectionReport.setArrivalId(map1.get("arrivalId").toString().trim());
				}
				if (map1.get("voyageIdCR") != null) {
					arrivalCorrectionReport.setVoyageIdCR(map1.get("voyageIdCR").toString().trim());
				}
				if (map1.get("vesselCodeCR") != null) {
					arrivalCorrectionReport.setVesselCodeCR(map1.get("vesselCodeCR").toString().trim());
				}
				if (map1.get("vesselFlagCR") != null) {
					arrivalCorrectionReport.setVesselFlagCR(map1.get("vesselFlagCR").toString().trim());
				}
				if (map1.get("portCR") != null) {
					arrivalCorrectionReport.setPortCodeCR(map1.get("portCR").toString().trim());
				}
				if (map1.get("harbourDateCR") != null) {
					arrivalCorrectionReport.setHarbourDateCR(map1.get("harbourDateCR").toString().trim());
					// arrivalReport.setHarbourDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getHarbourDate()));
				}
				if (map1.get("pilotStationDateCR") != null) {
					arrivalCorrectionReport.setPilotStationDateCR(map1.get("pilotStationDateCR").toString().trim());
					// arrivalReport.setPilotStationDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getPilotStationDate()));
				}
				if (map1.get("anchoredDateCR") != null) {
					arrivalCorrectionReport.setAnchoredDateCR(map1.get("anchoredDateCR").toString().trim());
					// arrivalReport.setAnchoredDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getAnchoredDate()));
				}
				if (map1.get("anchoredDateCR") != null) {
					arrivalCorrectionReport.setAnchoredAwayDateCR(map1.get("anchoredAwayDateCR").toString().trim());
					// arrivalReport.setAnchoredAwayDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getAnchoredAwayDate()));
				}
				if (map1.get("pilotOnBoardDateCR") != null) {
					arrivalCorrectionReport.setPilotOnBoardDateCR(map1.get("pilotOnBoardDateCR").toString().trim());
					// arrivalReport.setPilotOnBoardDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getPilotOnBoardDate()));
				}
				if (map1.get("pilotAwayCR") != null) {
					arrivalCorrectionReport.setPilotAwayCR(map1.get("pilotAwayCR").toString().trim());
					// arrivalReport.setPilotOnBoardDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getPilotOnBoardDate()));
				}
				if (map1.get("birthedOnDateCR") != null) {
					arrivalCorrectionReport.setBirthedOnDateCR(map1.get("birthedOnDateCR").toString().trim());
					// arrivalReport.setBirthedOnDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getBirthedOnDate()));
				}
				if (map1.get("birthNoCR") != null) {
					arrivalCorrectionReport.setBirthNoCR(map1.get("birthNoCR").toString().trim());
				}
				if (map1.get("noOfTugsCR") != null) {
					arrivalCorrectionReport.setNoOfTugsCR(map1.get("noOfTugsCR").toString().trim());
				}
				if (map1.get("forwardCR") != null) {
					arrivalCorrectionReport.setForwardCR(map1.get("forwardCR").toString().trim());
				}
				if (map1.get("afterCR") != null) {
					arrivalCorrectionReport.setAfterCR(map1.get("afterCR").toString().trim());
				}
				if (map1.get("expectDepartDateCR") != null) {
					arrivalCorrectionReport.setExpectDepartDateCR(map1.get("expectDepartDateCR").toString().trim());
					// arrivalReport.setExpectDepartDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getExpectDepartDate()));
				}
				if (map1.get("berthingDelayHourCR") != null) {
					arrivalCorrectionReport.setBerthingDelayHourCR(map1.get("berthingDelayHourCR").toString().trim());
					arrivalCorrectionReport.setBerthingDelayCR(arrivalCorrectionReport.getBerthingDelayHourCR());
				} else {
					arrivalCorrectionReport.setBerthingDelayCR("00");
				}
				if (map1.get("berthingDelayMinCR") != null) {
					arrivalCorrectionReport.setBerthingDelayMinCR(map1.get("berthingDelayMinCR").toString().trim());
					arrivalCorrectionReport.setBerthingDelayCR(arrivalCorrectionReport.getBerthingDelayHourCR() + ":" + arrivalCorrectionReport.getBerthingDelayMinCR());
				} else {
					arrivalCorrectionReport.setBerthingDelayCR(arrivalCorrectionReport.getBerthingDelayHourCR() + ":00");
				}
				if (map1.get("tug1HourCR") != null) {
					arrivalCorrectionReport.setTug1HourCR(map1.get("tug1HourCR").toString().trim());
					arrivalCorrectionReport.setTug1CR(arrivalCorrectionReport.getTug1HourCR());
				} else {
					arrivalCorrectionReport.setTug1CR("00");
				}
				if (map1.get("tug1MinCR") != null) {
					arrivalCorrectionReport.setTug1MinCR(map1.get("tug1MinCR").toString().trim());
					arrivalCorrectionReport.setTug1CR(arrivalCorrectionReport.getTug1CR() + ":" + arrivalCorrectionReport.getTug1MinCR());
				} else {
					arrivalReport.setTug1(arrivalCorrectionReport.getTug1CR() + ":00");
				}
				if (map1.get("tug2HourCR") != null) {
					arrivalCorrectionReport.setTug2HourCR(map1.get("tug2HourCR").toString().trim());
					arrivalCorrectionReport.setTug2CR(arrivalCorrectionReport.getTug2HourCR());
				} else {
					arrivalCorrectionReport.setTug2CR("00");
				}
				if (map1.get("tug2MinCR") != null) {
					arrivalCorrectionReport.setTug2MinCR(map1.get("tug2MinCR").toString().trim());
					arrivalCorrectionReport.setTug2CR(arrivalCorrectionReport.getTug2CR() + ":" + arrivalCorrectionReport.getTug2MinCR());
				} else {
					arrivalCorrectionReport.setTug2CR(arrivalCorrectionReport.getTug2CR() + ":00");
				}
				if (map1.get("tug3HourCR") != null) {
					arrivalCorrectionReport.setTug3HourCR(map1.get("tug3HourCR").toString().trim());
					arrivalCorrectionReport.setTug3CR(arrivalCorrectionReport.getTug3HourCR());
				} else {
					arrivalCorrectionReport.setTug3CR("00");
				}
				if (map1.get("tug3MinCR") != null) {
					arrivalCorrectionReport.setTug3MinCR(map1.get("tug3MinCR").toString().trim());
					arrivalCorrectionReport.setTug3CR(arrivalCorrectionReport.getTug3CR() + ":" + arrivalCorrectionReport.getTug3MinCR());
				} else {
					arrivalReport.setTug3CR(arrivalReport.getTug3() + ":00");
				}
				if (map1.get("tug4HourCR") != null) {
					arrivalCorrectionReport.setTug4HourCR(map1.get("tug4HourCR").toString().trim());
					arrivalCorrectionReport.setTug4CR(arrivalCorrectionReport.getTug4HourCR());
				} else {
					arrivalCorrectionReport.setTug4CR("00");
				}
				if (map1.get("tug4MinCR") != null) {
					arrivalCorrectionReport.setTug4MinCR(map1.get("tug4MinCR").toString().trim());
					arrivalCorrectionReport.setTug4CR(arrivalCorrectionReport.getTug4CR() + ":" + arrivalCorrectionReport.getTug4MinCR());
				} else {
					arrivalCorrectionReport.setTug4CR(arrivalCorrectionReport.getTug4CR() + ":00");
				}
				if (map1.get("commentsCR") != null) {
					arrivalCorrectionReport.setCommentsCR(map1.get("commentsCR").toString().trim());
				}
				if (map1.get("callSignCR") != null) {
					arrivalCorrectionReport.setCallSignCR(map1.get("callSignCR").toString().trim());
				}
				if (map1.get("portSeqCR") != null) {
					arrivalCorrectionReport.setPortSeqCR(map1.get("portSeqCR").toString().trim());
					arrivalCorrectionReport.setPortCR(arrivalCorrectionReport.getPortSeqCR() + " - " + arrivalCorrectionReport.getPortCodeCR().trim());
				}
				if (map1.get("tugBirthTimeCR") != null) {
					arrivalCorrectionReport.setTugBirthTimeCR(map1.get("tugBirthTimeCR").toString().trim());
				}
				if(map1.get("pilotHrsCR")!=null){
					arrivalCorrectionReport.setPilotHrsCR(Integer.parseInt(map1.get("pilotHrsCR").toString().trim()));	
				}else{
					arrivalCorrectionReport.setPilotHrsCR(null);	
				}
				
			}
			
			Map<String, Object> vesselMap = jdbcTemplate.queryForMap(ArrivalCorrectionReportQueryUtil.SELECT_VESSEL_BY_CODE,
					arrivalReport.getVesselCode());
			if (vesselMap.get("vessel_name") != null) {
				arrivalReport.setVesselName(vesselMap.get("vessel_name").toString());
			}
			
			Map<String, Object> vesselMap1 = jdbcTemplate.queryForMap(ArrivalCorrectionReportQueryUtil.SELECT_VESSEL_BY_CODE,
					arrivalCorrectionReport.getVesselCodeCR());
			if (vesselMap1.get("vessel_name") != null) {
				arrivalCorrectionReport.setVesselNameCR(vesselMap1.get("vessel_name").toString());
			}
			Map<String, Object> portMap = jdbcTemplate.queryForMap(ArrivalCorrectionReportQueryUtil.SELECT_PORT_BY_CODE, arrivalReport.getPortCode());
			if (portMap.get("port_name") != null) {
				arrivalReport.setPort(arrivalReport.getPortSeq() + " - " + portMap.get("port_name").toString().trim());
			}
			
			Map<String, Object> portMap1 = jdbcTemplate.queryForMap(ArrivalCorrectionReportQueryUtil.SELECT_PORT_BY_CODE, arrivalCorrectionReport.getPortCodeCR());
			if (portMap1.get("port_name") != null) {
				arrivalCorrectionReport.setPortCR(arrivalCorrectionReport.getPortSeqCR() + " - " + portMap1.get("port_name").toString().trim());
			}
			int goApprovedcount = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_GO_COUNT, arrivalReport.getVoyageId());
			int goApprovedcountCR = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_GO_COUNT, arrivalCorrectionReport.getVoyageIdCR());

			int foApprovedcount = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_FO_COUNT, arrivalReport.getVoyageId());
			int foApprovedcountCR = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_FO_COUNT, arrivalCorrectionReport.getVoyageIdCR());

			if(goApprovedcount > 0){
				arrivalReport.setGoStatus("A");
			}
			if(foApprovedcount > 0){
				arrivalReport.setFoStatus("A");
			}
			if(goApprovedcountCR > 0){
				arrivalCorrectionReport.setGoStatusCR("A");
			}
			if(foApprovedcountCR > 0){
				arrivalCorrectionReport.setFoStatusCR("A");
			}
			correctionList.add(arrivalCorrectionReport);
			arrivalReport.setCorrectionList(correctionList);
		} catch (Exception e) {
			throw e;
		}
		return arrivalReport;
	}
	@SuppressWarnings("deprecation")
	private ArrivalCorrectionReportBean editVesselArrivalReportHeaderCRREQ(String vesselArrivalid) {
		ArrivalCorrectionReportBean arrivalReport = null;
		try {
			Map<String, Object> map = jdbcTemplate.queryForMap(ArrivalCorrectionReportQueryUtil.SELECT_ARRIVAL_REPORT_BY_ID_CR_REQ, vesselArrivalid);

			if (map != null) {
				arrivalReport = new ArrivalCorrectionReportBean();
				if (map.get("arrivalId") != null) {
					arrivalReport.setArrivalId(map.get("arrivalId").toString().trim());
				}
				if (map.get("voyageId") != null) {
					arrivalReport.setVoyageId(map.get("voyageId").toString().trim());
				}
				if (map.get("vesselCode") != null) {
					arrivalReport.setVesselCode(map.get("vesselCode").toString().trim());
				}
				if (map.get("vesselFlag") != null) {
					arrivalReport.setVesselFlag(map.get("vesselFlag").toString().trim());
				}
				if (map.get("port") != null) {
					arrivalReport.setPortCode(map.get("port").toString().trim());
				}
				if (map.get("harbourDate") != null) {
					arrivalReport.setHarbourDate(map.get("harbourDate").toString().trim());
					// arrivalReport.setHarbourDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getHarbourDate()));
				}
				if (map.get("pilotStationDate") != null) {
					arrivalReport.setPilotStationDate(map.get("pilotStationDate").toString().trim());
					// arrivalReport.setPilotStationDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getPilotStationDate()));
				}
				if (map.get("anchoredDate") != null) {
					arrivalReport.setAnchoredDate(map.get("anchoredDate").toString().trim());
					// arrivalReport.setAnchoredDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getAnchoredDate()));
				}
				if (map.get("anchoredDate") != null) {
					arrivalReport.setAnchoredAwayDate(map.get("anchoredAwayDate").toString().trim());
					// arrivalReport.setAnchoredAwayDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getAnchoredAwayDate()));
				}
				if (map.get("pilotOnBoardDate") != null) {
					arrivalReport.setPilotOnBoardDate(map.get("pilotOnBoardDate").toString().trim());
					// arrivalReport.setPilotOnBoardDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getPilotOnBoardDate()));
				}
				if (map.get("pilotAway") != null) {
					arrivalReport.setPilotAway(map.get("pilotAway").toString().trim());
					// arrivalReport.setPilotOnBoardDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getPilotOnBoardDate()));
				}
				if (map.get("birthedOnDate") != null) {
					arrivalReport.setBirthedOnDate(map.get("birthedOnDate").toString().trim());
					// arrivalReport.setBirthedOnDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getBirthedOnDate()));
				}
				if (map.get("birthNo") != null) {
					arrivalReport.setBirthNo(map.get("birthNo").toString().trim());
				}
				if (map.get("noOfTugs") != null) {
					arrivalReport.setNoOfTugs(map.get("noOfTugs").toString().trim());
				}
				if (map.get("forward") != null) {
					arrivalReport.setForward(map.get("forward").toString().trim());
				}
				if (map.get("after") != null) {
					arrivalReport.setAfter(map.get("after").toString().trim());
				}
				if (map.get("expectDepartDate") != null) {
					arrivalReport.setExpectDepartDate(map.get("expectDepartDate").toString().trim());
					// arrivalReport.setExpectDepartDate(CommonUtil.converToDisplayDateTimeFormat(arrivalReport.getExpectDepartDate()));
				}
				if (map.get("berthingDelayHour") != null) {
					arrivalReport.setBerthingDelayHour(map.get("berthingDelayHour").toString().trim());
					arrivalReport.setBerthingDelay(arrivalReport.getBerthingDelayHour());
				} else {
					arrivalReport.setBerthingDelay("00");
				}
				if (map.get("berthingDelayMin") != null) {
					arrivalReport.setBerthingDelayMin(map.get("berthingDelayMin").toString().trim());
					arrivalReport.setBerthingDelay(arrivalReport.getBerthingDelayHour() + ":" + arrivalReport.getBerthingDelayMin());
				} else {
					arrivalReport.setBerthingDelay(arrivalReport.getBerthingDelayHour() + ":00");
				}
				if (map.get("tug1Hour") != null) {
					arrivalReport.setTug1Hour(map.get("tug1Hour").toString().trim());
					arrivalReport.setTug1(arrivalReport.getTug1Hour());
				} else {
					arrivalReport.setTug1("00");
				}
				if (map.get("tug1Min") != null) {
					arrivalReport.setTug1Min(map.get("tug1Min").toString().trim());
					arrivalReport.setTug1(arrivalReport.getTug1() + ":" + arrivalReport.getTug1Min());
				} else {
					arrivalReport.setTug1(arrivalReport.getTug1() + ":00");
				}
				if (map.get("tug2Hour") != null) {
					arrivalReport.setTug2Hour(map.get("tug2Hour").toString().trim());
					arrivalReport.setTug2(arrivalReport.getTug2Hour());
				} else {
					arrivalReport.setTug2("00");
				}
				if (map.get("tug2Min") != null) {
					arrivalReport.setTug2Min(map.get("tug2Min").toString().trim());
					arrivalReport.setTug2(arrivalReport.getTug2() + ":" + arrivalReport.getTug2Min());
				} else {
					arrivalReport.setTug2(arrivalReport.getTug2() + ":00");
				}
				if (map.get("tug3Hour") != null) {
					arrivalReport.setTug3Hour(map.get("tug3Hour").toString().trim());
					arrivalReport.setTug3(arrivalReport.getTug3Hour());
				} else {
					arrivalReport.setTug3("00");
				}
				if (map.get("tug3Min") != null) {
					arrivalReport.setTug3Min(map.get("tug3Min").toString().trim());
					arrivalReport.setTug3(arrivalReport.getTug3() + ":" + arrivalReport.getTug3Min());
				} else {
					arrivalReport.setTug3(arrivalReport.getTug3() + ":00");
				}
				if (map.get("tug4Hour") != null) {
					arrivalReport.setTug4Hour(map.get("tug4Hour").toString().trim());
					arrivalReport.setTug4(arrivalReport.getTug4Hour());
				} else {
					arrivalReport.setTug4("00");
				}
				if (map.get("tug4Min") != null) {
					arrivalReport.setTug4Min(map.get("tug4Min").toString().trim());
					arrivalReport.setTug4(arrivalReport.getTug4() + ":" + arrivalReport.getTug4Min());
				} else {
					arrivalReport.setTug4(arrivalReport.getTug4() + ":00");
				}
				if (map.get("comments") != null) {
					arrivalReport.setComments(map.get("comments").toString().trim());
				}
				if (map.get("callSign") != null) {
					arrivalReport.setCallSign(map.get("callSign").toString().trim());
				}
				if (map.get("portSeq") != null) {
					arrivalReport.setPortSeq(map.get("portSeq").toString().trim());
					arrivalReport.setPort(arrivalReport.getPortSeq() + " - " + arrivalReport.getPortCode().trim());
				}
				if (map.get("tugBirthTime") != null) {
					arrivalReport.setTugBirthTime(map.get("tugBirthTime").toString().trim());
				}
				if(map.get("pilotHrs")!=null){
					arrivalReport.setPilotHrs(Integer.parseInt(map.get("pilotHrs").toString().trim()));	
				}else{
					arrivalReport.setPilotHrs(null);	
				}
				
			}
			Map<String, Object> vesselMap = jdbcTemplate.queryForMap(ArrivalCorrectionReportQueryUtil.SELECT_VESSEL_BY_CODE,
					arrivalReport.getVesselCode());
			if (vesselMap.get("vessel_name") != null) {
				arrivalReport.setVesselName(vesselMap.get("vessel_name").toString());
			}
			Map<String, Object> portMap = jdbcTemplate.queryForMap(ArrivalCorrectionReportQueryUtil.SELECT_PORT_BY_CODE, arrivalReport.getPortCode());
			if (portMap.get("port_name") != null) {
				arrivalReport.setPort(arrivalReport.getPortSeq() + " - " + portMap.get("port_name").toString().trim());
			}
			int goApprovedcount = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_GO_COUNT, arrivalReport.getVoyageId());
			int foApprovedcount = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_FO_COUNT, arrivalReport.getVoyageId());
			if(goApprovedcount > 0){
				arrivalReport.setGoStatus("A");
			}
			if(foApprovedcount > 0){
				arrivalReport.setFoStatus("A");
			}
		} catch (Exception e) {
			throw e;
		}
		return arrivalReport;
	}

	@Override
	public ArrivalCorrectionReportResultBean deleteVesselarrival(String arrivalId, String userId) {
		ArrivalCorrectionReportResultBean vesselArrivalReport = new ArrivalCorrectionReportResultBean();
		try {

			ArrivalCorrectionReportBean oldArrivalReport = editVesselArrivalReportHeader(arrivalId);

			List<ArrivalBunkerTypeBean> oldBunkerTypeList = getBunkerTypeList(arrivalId);

			jdbcTemplate.update(ArrivalCorrectionReportQueryUtil.DELETE_VESSEL_ROB_BUNKER, arrivalId);

			jdbcTemplate.update(ArrivalCorrectionReportQueryUtil.DELETE_VESSEL_ARRIVAL, arrivalId);

			if (arrivalId != null) {
				UserLog userLog = userlogDao.userLogForDelete(oldArrivalReport, arrivalId, userId);
				auditLogDao.auditLogForDelete(oldArrivalReport, userLog, null);
			}

			for (ArrivalBunkerTypeBean bunkerType : oldBunkerTypeList) {
				bunkerType.setArrivalRptId(arrivalId);
				UserLog userLog = userlogDao.userLogForDelete(bunkerType, arrivalId + ',' + bunkerType.getBunkerId(), userId);
				auditLogDao.auditLogForDelete(bunkerType, userLog, arrivalId);
			}

			vesselArrivalReport.setSuccess(true);
		} catch (Exception ex) {
			vesselArrivalReport.setSuccess(false);
			ex.printStackTrace();
		}
		return vesselArrivalReport;
	}

	@Override
	public ArrivalCorrectionReportResultBean updateVesselArrivalReport(ArrivalCorrectionReportBean vesselArrivalReport) {
		ArrivalCorrectionReportResultBean resultBean = new ArrivalCorrectionReportResultBean();
		//final Email email = new Email();
		StringBuffer sb = new StringBuffer();
		String emailId ="";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			ArrivalCorrectionReportBean oldArrivalReport = editVesselArrivalReportHeader(vesselArrivalReport.getArrivalId());
			int noOfTugs = 0;
			if ((vesselArrivalReport.getTug1Hour() != null && !vesselArrivalReport.getTug1Hour().isEmpty() && !vesselArrivalReport.getTug1Hour()
					.equals("00"))
					|| (vesselArrivalReport.getTug1Min() != null && !vesselArrivalReport.getTug1Min().isEmpty() && !vesselArrivalReport.getTug1Min()
							.equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug2Hour() != null && !vesselArrivalReport.getTug2Hour().isEmpty() && !vesselArrivalReport.getTug2Hour()
					.equals("00"))
					|| (vesselArrivalReport.getTug2Min() != null && !vesselArrivalReport.getTug2Min().isEmpty() && !vesselArrivalReport.getTug2Min()
							.equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug3Hour() != null && !vesselArrivalReport.getTug3Hour().isEmpty() && !vesselArrivalReport.getTug3Hour()
					.equals("00"))
					|| (vesselArrivalReport.getTug3Min() != null && !vesselArrivalReport.getTug3Min().isEmpty() && !vesselArrivalReport.getTug3Min()
							.equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug4Hour() != null && !vesselArrivalReport.getTug4Hour().isEmpty() && !vesselArrivalReport.getTug4Hour()
					.equals("00"))
					|| (vesselArrivalReport.getTug4Min() != null && !vesselArrivalReport.getTug4Min().isEmpty() && !vesselArrivalReport.getTug4Min()
							.equals("00"))) {
				noOfTugs++;
			}
			vesselArrivalReport.setNoOfTugs(noOfTugs + "");
			String totalTugBerthingTime = totalBerthingHourMins(vesselArrivalReport);
			jdbcTemplate.update(ArrivalCorrectionReportQueryUtil.UPDATE_VESSEL_ARRIVAL_REPORT, vesselArrivalReport.getVoyageId(),
					vesselArrivalReport.getVesselCode(), vesselArrivalReport.getPortCode(), vesselArrivalReport.getVesselFlag(),
					vesselArrivalReport.getHarbourDate(), vesselArrivalReport.getPilotStationDate(), vesselArrivalReport.getAnchoredDate(),
					vesselArrivalReport.getAnchoredAwayDate(), vesselArrivalReport.getPilotOnBoardDate(), vesselArrivalReport.getPilotAway(),
					vesselArrivalReport.getBirthedOnDate(), vesselArrivalReport.getBirthNo(), vesselArrivalReport.getForward(),
					vesselArrivalReport.getAfter(), vesselArrivalReport.getExpectDepartDate(), vesselArrivalReport.getBerthingDelayHour(),
					vesselArrivalReport.getBerthingDelayMin(), vesselArrivalReport.getComments(), 
					vesselArrivalReport.getTug1Hour(), vesselArrivalReport.getTug1Min(), vesselArrivalReport.getTug2Hour(),
					vesselArrivalReport.getTug2Min(), vesselArrivalReport.getTug3Hour(), vesselArrivalReport.getTug3Min(),
					vesselArrivalReport.getTug4Hour(), vesselArrivalReport.getTug4Min(), noOfTugs, totalTugBerthingTime,vesselArrivalReport.getPilotHrs(),
					vesselArrivalReport.getArrivalId());

			if (vesselArrivalReport.getArrivalId() != null) {

				UserLog userLog = userlogDao.userLogForUpdate(oldArrivalReport, vesselArrivalReport, vesselArrivalReport.getArrivalId(),
						vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForUpdate(oldArrivalReport, vesselArrivalReport, userLog, null);

			}
			/*String[] tempToEmailId = new String[] { "vigneshvijycs18@gmail.com" };
			String toCCMailIds = "vigneshvijycs18@gmail.com";
			String ccEmailAddress=" vigneshvijaycs18@gmail.com";
			sb.append("<html><body>");
			sb.append("<div>Dear Commercial Team,</div><br>");
			sb.append("<div style=\"width:100%;color:red;\">"  +" voyage closed through "+" . Still Bunker PIN not generated " + "</div></body></html>");
			email.setBodyHtml(sb.toString());
			email.setFromEmailAddress("vigneshvijaycs18@gmail.com");
			email.setToEmailAddress(tempToEmailId);
			
			
			MailUtility.sendMail(email, "");*/
	/*		String a=oldArrivalReport.getBirthNo();
			String b=vesselArrivalReport.getBirthNo();
			String preVoy=a+"Changed to"+b;*/
			
			//String logdes="";
			String email="test";
			String userid=userDetails.getUserId();
			String email_id = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.mail, new Object[] { userid },String.class);
			
			
			String voyag=vesselArrivalReport.getVoyageId();
			String s=vesselArrivalReport.getPort();
			String port=vesselArrivalReport.getPortCode();
			String b = s.replaceAll("\\s","");
			String[] c = s.split("-");
			String seq= c[0];
			
			String voyage="Voyage:"+" "+voyag+" "+"and"+" "+"Port Sequence:"+b;
			String header="-"+" "+voyag+" "+"-"+" "+b;
			String preVoy = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.logdescription, new Object[] {},String.class);
			int count1=jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.count,Integer.class,voyag,seq,seq);
			if(count1>0){
				ActualVoyageDAOImpl.mailNotify1(voyage,preVoy,header,email_id,"Arrival Report");
			}
		
			
			
			List<ArrivalBunkerTypeBean> oldBunkerTypeList = getBunkerTypeList(vesselArrivalReport.getArrivalId());
			jdbcTemplate.update(ArrivalCorrectionReportQueryUtil.DELETE_VESSEL_ROB_BUNKER, vesselArrivalReport.getArrivalId());

			for (ArrivalBunkerTypeBean bunkerType : oldBunkerTypeList) {
				UserLog userLog = userlogDao.userLogForDelete(bunkerType, vesselArrivalReport.getArrivalId() + ',' + bunkerType.getBunkerId(),
						vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForDelete(bunkerType, userLog, vesselArrivalReport.getArrivalId());
			}

			List<ArrivalBunkerTypeBean> bunkerTypeList = vesselArrivalReport.getBunkerTypeList();

			Long count = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.CHECK_DPT_FLAG, Long.class, vesselArrivalReport.getArrivalId());

			for (ArrivalBunkerTypeBean bunkerType : bunkerTypeList) {
				Double quantityRate = null;
				if(bunkerType.getQuantityRate() != null && !bunkerType.getQuantityRate().isEmpty()){
					quantityRate = Double.valueOf(bunkerType.getQuantityRate());
				}
				jdbcTemplate.update(ArrivalCorrectionReportQueryUtil.INSERT_VESSEL_ROB_DTL, vesselArrivalReport.getArrivalId(), bunkerType.getBunkerId(),
						quantityRate);

				UserLog userLog = userlogDao.userLogForInsert(bunkerType, vesselArrivalReport.getArrivalId() + ',' + bunkerType.getBunkerId(),
						vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselArrivalReport.getArrivalId());

				if (count > 0) {
					jdbcTemplate.update(ArrivalCorrectionReportQueryUtil.UPDATE_DEP_ROB, quantityRate,
							vesselArrivalReport.getArrivalId(), bunkerType.getBunkerId());
				}
			}
			resultBean.setSuccess(true);
		} catch (Exception e) {
			resultBean.setSuccess(false);
			e.printStackTrace();
			//throw e;
		}
		return resultBean;
	}

	@Override
	public ArrivalCorrectionReportBean getAddDetails(ArrivalCorrectionReportBean arrivalReport) {
		try {

			Map<String, Object> vesselMap = jdbcTemplate.queryForMap(ArrivalCorrectionReportQueryUtil.SELECT_VESSEL_BY_CODE,
					arrivalReport.getVesselCode());
			if (vesselMap.get("vessel_name") != null) {
				arrivalReport.setVesselName(vesselMap.get("vessel_name").toString());
			}
			if (vesselMap.get("flagofficial_no") != null) {
				arrivalReport.setVesselFlag(vesselMap.get("flagofficial_no").toString());
			}
			if (vesselMap.get("call_sign") != null) {
				arrivalReport.setCallSign(vesselMap.get("call_sign").toString());
			}
			String voyageNo="";
			if(arrivalReport.getVoyageId()!=null && !arrivalReport.getVesselCode().trim().isEmpty()){
				String voyageArr[]=arrivalReport.getVoyageId().split("-");
				voyageNo=voyageArr[1];
			}
			System.out.println(arrivalReport.getVoyageId()+"="+arrivalReport.getPortCode());
			List<Map<String, Object>> spcaVAMaps = jdbcTemplate.queryForList(ArrivalCorrectionReportQueryUtil.GET_ARRIVAL_FROM_SPCA,
					arrivalReport.getVesselCode(),voyageNo,voyageNo,arrivalReport.getPortCode());
			for(Map map:spcaVAMaps){
				if (map.get("harbourDate") != null) {
					arrivalReport.setHarbourDate(map.get("harbourDate").toString().trim());
				}
			
				if (map.get("pilotOnBoardDate") != null) {
					arrivalReport.setPilotOnBoardDate(map.get("pilotOnBoardDate").toString().trim());
				}
				
				if (map.get("birthedOnDate") != null) {
					arrivalReport.setBirthedOnDate(map.get("birthedOnDate").toString().trim());
				}
			
				if (map.get("forward") != null) {
					arrivalReport.setForward(map.get("forward").toString().trim());
				}
				if (map.get("after") != null) {
					arrivalReport.setAfter(map.get("after").toString().trim());
				}
			
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return arrivalReport;
	}

	@Override
	public String checkArrivalDtlIsThere(ArrivalCorrectionReportBean arrivalReport) throws SQLException {
		boolean flag = false;
		String alertMsg = null;
		try {
			String vesselCode = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.SELECT_VESSEL, String.class, arrivalReport.getVesselName(),arrivalReport.getVesselName());
			if (vesselCode == null) {
				flag = false;
			} else {
				flag = true;
			}
		} catch (EmptyResultDataAccessException ex) {
			flag = false;
		}
		if (flag == false) {
			alertMsg = "The vessel name " + arrivalReport.getVesselName() + " is not available. " + "Excel file cannot be uploaded";
		}
		if (flag) {

			try {
				System.out.println("Voyage Id::::::::::" + arrivalReport.getVoyageId());
				String voyageId = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.SELECT_VOYAGE_CODE, String.class,
						arrivalReport.getVoyageId());
				if (voyageId == null) {
					flag = false;
				} else {
					flag = true;
				}
			} catch (EmptyResultDataAccessException ex) {
				flag = false;
			}
			if (flag == false) {
				alertMsg = "The voyage code " + arrivalReport.getVoyageId() + " is not available. " + "Excel file cannot be uploaded";
			}
		}

		// Check whether the pol is available for the voyage or not
		if (flag) {
			long polCount = 0;
			polCount = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.CHECK_POL_POD, Long.class, arrivalReport.getVoyageId(),
					arrivalReport.getPortCode());
			if (polCount > 0) {
				flag = true;
			} else {
				flag = false;
				alertMsg = "The port " + arrivalReport.getPortCode() + " is not available for the voyage " + arrivalReport.getVoyageId() + ". "
						+ "Excel file cannot be uploaded";
			}
		}

		// Check whether the pol is available for the voyage or not
		if (flag) {
			long polCount = 0;
			polCount = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.CHECK_POL_SEQ, Long.class, arrivalReport.getVoyageId(),
					arrivalReport.getPortCode(), Integer.parseInt(arrivalReport.getPortSeq()));
			flag = true;
			if (polCount > 0) {
				flag = true;

			} else {
				flag = false;
				alertMsg = "The Sequence " + arrivalReport.getPortSeq() + " is not available for the Port " + arrivalReport.getPortCode() + ". "
						+ "Excel file cannot be uploaded";
			}

		}
		return alertMsg;
	}

	private String totalBerthingHourMins(ArrivalCorrectionReportBean vesselArrivalReport) {
		String totalTime = "";
		int totalTugBerthingHours = 0;
		int totalTugBerthingMins = 0;
		if (vesselArrivalReport.getTug1Min() != null && !vesselArrivalReport.getTug1Min().isEmpty()) {
			int min = Integer.parseInt(vesselArrivalReport.getTug1Min());
			int modMin = min % 15;
			if (modMin == 0) {
				totalTugBerthingMins += min;
			} else {
				min = min + (15 - modMin);
				if (min >= 60) {
					totalTugBerthingHours = totalTugBerthingHours + 1;
				} else {
					totalTugBerthingMins = totalTugBerthingMins + min;
				}
			}
		}
		if (vesselArrivalReport.getTug1Hour() != null && !vesselArrivalReport.getTug1Hour().isEmpty()) {
			int hour = Integer.parseInt(vesselArrivalReport.getTug1Hour());
			totalTugBerthingHours = totalTugBerthingHours + hour;
		}
		if (vesselArrivalReport.getTug2Min() != null && !vesselArrivalReport.getTug2Min().isEmpty()) {
			int min = Integer.parseInt(vesselArrivalReport.getTug2Min());
			int modMin = min % 15;
			if (modMin == 0) {
				totalTugBerthingMins += min;
			} else {
				min = min + (15 - modMin);
				if (min >= 60) {
					totalTugBerthingHours = totalTugBerthingHours + 1;
				} else {
					totalTugBerthingMins = totalTugBerthingMins + min;
				}
			}
		}
		if (vesselArrivalReport.getTug2Hour() != null && !vesselArrivalReport.getTug2Hour().isEmpty()) {
			int hour = Integer.parseInt(vesselArrivalReport.getTug2Hour());
			totalTugBerthingHours = totalTugBerthingHours + hour;
		}
		if (vesselArrivalReport.getTug3Min() != null && !vesselArrivalReport.getTug3Min().isEmpty()) {
			int min = Integer.parseInt(vesselArrivalReport.getTug3Min());
			int modMin = min % 15;
			if (modMin == 0) {
				totalTugBerthingMins += min;
			} else {
				min = min + (15 - modMin);
				if (min >= 60) {
					totalTugBerthingHours = totalTugBerthingHours + 1;
				} else {
					totalTugBerthingMins = totalTugBerthingMins + min;
				}
			}
		}
		if (vesselArrivalReport.getTug3Hour() != null && !vesselArrivalReport.getTug3Hour().isEmpty()) {
			int hour = Integer.parseInt(vesselArrivalReport.getTug3Hour());
			totalTugBerthingHours = totalTugBerthingHours + hour;
		}
		if (vesselArrivalReport.getTug4Min() != null && !vesselArrivalReport.getTug4Min().isEmpty()) {
			int min = Integer.parseInt(vesselArrivalReport.getTug4Min());
			int modMin = min % 15;
			if (modMin == 0) {
				totalTugBerthingMins += min;
			} else {
				min = min + (15 - modMin);
				if (min >= 60) {
					totalTugBerthingHours = totalTugBerthingHours + 1;
				} else {
					totalTugBerthingMins = totalTugBerthingMins + min;
				}
			}
		}
		if (vesselArrivalReport.getTug4Hour() != null && !vesselArrivalReport.getTug4Hour().isEmpty()) {
			int hour = Integer.parseInt(vesselArrivalReport.getTug4Hour());
			totalTugBerthingHours = totalTugBerthingHours + hour;
		}

		if (totalTugBerthingMins >= 60) {
			int hour = totalTugBerthingMins / 60;
			totalTugBerthingHours = totalTugBerthingHours + hour;
			totalTugBerthingMins = totalTugBerthingMins - (hour * 60);
		}

		if (totalTugBerthingHours == 0) {
			totalTime = "00";
		} else {
			totalTime = totalTugBerthingHours + "";
			if (totalTime.length() == 1) {
				totalTime = "0" + totalTime;
			}
		}
		if (totalTugBerthingMins == 0) {
			totalTime = totalTime + ":00";
		} else {
			totalTime = totalTime + ":" + totalTugBerthingMins;
		}
		return totalTime;
	}

	@Override
	public double getBunkerDeptFuelQuantity(ArrivalCorrectionReportBean arrivalReport){
		double deptQuantity = 0;
		int portseq = Integer.parseInt(arrivalReport.getPortSeq());
		try{
			if(portseq > 1){
				deptQuantity = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.SELECT_DEPARTURE_QUANTITY, Double.class, arrivalReport.getVoyageId(), (portseq-1)+"");
			}else{
				String preVoyage = null;
				int preVoyageSeq  = 0;
				List<Map<String, Object>> preVoyageMap = jdbcTemplate.queryForList(ArrivalCorrectionReportQueryUtil.SELECT_PREV_VOYAGE_DEPT_QUANTITY,
						arrivalReport.getVoyageId());
				if (preVoyageMap.size() > 0) {
					for (Map<String, Object> rowsToiterate : preVoyageMap) {
						if (rowsToiterate.get("voyage_id") != null) {
							preVoyage = rowsToiterate.get("voyage_id").toString();
						}
						if (rowsToiterate.get("portSeq") != null) {
							preVoyageSeq = Integer.parseInt(String.valueOf(rowsToiterate.get("portSeq")));
						}
					}
					deptQuantity = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.SELECT_DEPARTURE_QUANTITY, Double.class, preVoyage, preVoyageSeq+"");
				}
				if(preVoyage == null || preVoyage.isEmpty() || portseq == 0){
					try{
						deptQuantity = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.GET_ONHIRE_QUANTITY, Double.class, arrivalReport.getVoyageId());
					}catch(Exception ex){
						deptQuantity = 0;
					}
					
				}
			}
		}catch(Exception ex){
			ex.printStackTrace();
		}
		return deptQuantity;
	}
	
	@Override
	public ArrivalCorrectionReportResultBean search(ArrivalCorrectionReportBean vesselPerf) {
		ArrivalCorrectionReportResultBean resultBean = new ArrivalCorrectionReportResultBean();
		List<ArrivalCorrectionReportBean> searchList = new ArrayList<>();
		try {
			String whereCond = "";
			String query = "";
			if(vesselPerf.getVesselCode() != null && vesselPerf.getVesselCode() != ""){
				if(whereCond == "")
					whereCond += " where va.vessel = '" + vesselPerf.getVesselCode() +"' and vd.vessel_name = '" + vesselPerf.getVesselCode() +"'";
				else
					whereCond += " and va.vessel = '" + vesselPerf.getVesselCode() +"' and vd.vessel_name = '" + vesselPerf.getVesselCode() +"'";
			}if(vesselPerf.getVoyageCode() != null && vesselPerf.getVoyageCode() != ""){
				if(whereCond == "")
					whereCond += " where voyage_no = '" + vesselPerf.getVoyageCode() +"' and voyage_no = '" + vesselPerf.getVoyageCode() +"'";
				else
					whereCond += " and voyage_no = '" + vesselPerf.getVoyageCode() +"' and voyage_no = '" + vesselPerf.getVoyageCode() +"'";
			}if(vesselPerf.getFromDate() != null && vesselPerf.getFromDate() != ""){
				if(whereCond == "")
					whereCond += " where anchored >= to_date('" + vesselPerf.getFromDate() +"','dd/mm/yyyy') and berthed >= to_date('" + vesselPerf.getFromDate() +"','dd/mm/yyyy')";
				else
					whereCond += " and anchored >= to_date('" + vesselPerf.getFromDate() +"','dd/mm/yyyy') and berthed >= to_date('" + vesselPerf.getFromDate() +"','dd/mm/yyyy')";
			}if(vesselPerf.getToDate() != null && vesselPerf.getToDate() != ""){
				if(whereCond == "")
					whereCond += " where anchored <= to_date('" + vesselPerf.getToDate() +"','dd/mm/yyyy') and berthed <= to_date('" + vesselPerf.getToDate() +"','dd/mm/yyyy')";
				else
					whereCond += " and anchored <= to_date('" + vesselPerf.getToDate() +"','dd/mm/yyyy') and berthed <= to_date('" + vesselPerf.getToDate() +"','dd/mm/yyyy')";
			}if(vesselPerf.getPortCode() != null && vesselPerf.getPortCode() != ""){
				if(whereCond == "")
					whereCond += " where va.to_port = '"+vesselPerf.getPortCode() +"'";
				else
					whereCond += " and va.to_port = '"+vesselPerf.getPortCode() +"'";

			}if(vesselPerf.getPortCodeISO() != null && vesselPerf.getPortCodeISO() != ""){
				if(whereCond == "")
					whereCond += " where GET_PORT_ISO(va.to_port) = '"+vesselPerf.getPortCodeISO() +"'";
				else
					whereCond += " and GET_PORT_ISO(va.to_port) = '"+vesselPerf.getPortCodeISO() +"'";

			}
			query += ArrivalCorrectionReportQueryUtil.GET_LIST_BY_SEARCH + whereCond;
			//System.out.println(query);
			searchList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(
					ArrivalCorrectionReportBean.class));
			resultBean.setSearchList(searchList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	@Override
	public ArrivalCorrectionReportResultBean searchForRef(ArrivalCorrectionReportBean vesselPerf) {
		ArrivalCorrectionReportResultBean resultBean = new ArrivalCorrectionReportResultBean();
		List<ArrivalCorrectionReportBean> searchList1 = new ArrayList<>();
		List<ArrivalCorrectionReportBean> searchList = new ArrayList<>();
		try {
			String whereCond = "";
			String query = "";
			double productivity = 0;
			if(vesselPerf.getVesselCode() != null && vesselPerf.getVesselCode() != ""){
				if(whereCond == "")
					whereCond += " where va.vessel = '" + vesselPerf.getVesselCode() +"' and vd.vessel_name = '" + vesselPerf.getVesselCode() +"'";
				else
					whereCond += " and va.vessel = '" + vesselPerf.getVesselCode() +"' and vd.vessel_name = '" + vesselPerf.getVesselCode() +"'";
			}if(vesselPerf.getVoyageCode() != null && vesselPerf.getVoyageCode() != ""){
				if(whereCond == "")
					whereCond += " where voyage_no = '" + vesselPerf.getVoyageCode() +"' and voyage_no = '" + vesselPerf.getVoyageCode() +"'";
				else
					whereCond += " and voyage_no = '" + vesselPerf.getVoyageCode() +"' and voyage_no = '" + vesselPerf.getVoyageCode() +"'";
			}if(vesselPerf.getFromDate() != null && vesselPerf.getFromDate() != ""){
				if(whereCond == "")
					whereCond += " where anchored >= to_date('" + vesselPerf.getFromDate() +"','dd/mm/yyyy') and berthed >= to_date('" + vesselPerf.getFromDate() +"','dd/mm/yyyy')";
				else
					whereCond += " and anchored >= to_date('" + vesselPerf.getFromDate() +"','dd/mm/yyyy') and berthed >= to_date('" + vesselPerf.getFromDate() +"','dd/mm/yyyy')";
			}if(vesselPerf.getToDate() != null && vesselPerf.getToDate() != ""){
				if(whereCond == "")
					whereCond += " where anchored <= to_date('" + vesselPerf.getToDate() +"','dd/mm/yyyy') and berthed <= to_date('" + vesselPerf.getToDate() +"','dd/mm/yyyy')";
				else
					whereCond += " and anchored <= to_date('" + vesselPerf.getToDate() +"','dd/mm/yyyy') and berthed <= to_date('" + vesselPerf.getToDate() +"','dd/mm/yyyy')";
			}if(vesselPerf.getPortCode() != null && vesselPerf.getPortCode() != ""){
				if(whereCond == "")
					whereCond += " where va.to_port = '"+vesselPerf.getPortCode() +"'";
				else
					whereCond += " and va.to_port = '"+vesselPerf.getPortCode() +"'";

			}if(vesselPerf.getPortCodeISO() != null && vesselPerf.getPortCodeISO() != ""){
				if(whereCond == "")
					whereCond += " where GET_PORT_ISO(va.to_port) in("+vesselPerf.getPortCodeISO() +")";
				else
					whereCond += " and GET_PORT_ISO(va.to_port) in ("+vesselPerf.getPortCodeISO() +")";

			}
			query += ArrivalCorrectionReportQueryUtil.GET_LIST_BY_SEARCH_REF + whereCond + " ";
			//System.out.println(query);
			searchList1 = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(
					ArrivalCorrectionReportBean.class));
			int i = 0;
			for(ArrivalCorrectionReportBean bean :searchList1){
				ArrivalCorrectionReportBean result = new ArrivalCorrectionReportBean();
				ArrivalCorrectionReportBean obj = new ArrivalCorrectionReportBean();
				VesselDepartureReportBean dep = new VesselDepartureReportBean();
				obj.setVoyageId(bean.getVoyageCode());
				obj.setPortCode(bean.getPortCode());
				obj.setPortSeq(bean.getPortSeq().replace(" ", ""));
				dep.setVoyageId(bean.getVoyageCode());
				dep.setPortCode(bean.getPortCode());
				dep.setPortSeq(bean.getPortSeq());
				Integer totalDis = getContainerListForDis(obj);
				Integer totalLoa = getContainerListForLoa(dep);
				Integer crans = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.GET_CRANES, Integer.class,	bean.getArrivalId());
				DecimalFormat numberFormat = new DecimalFormat("#.0"); 
				if(bean.getTotalMoves() == 0 || crans == 0 || bean.getBerthStay() == 0)
					productivity = 0;
				else{
					productivity = bean.getTotalMoves()/crans/bean.getBerthStay();
					productivity = Double.valueOf(numberFormat.format(productivity));
				}
				
				//
				result.setSlNo(bean.getSlNo());
				result.setVesselName(bean.getVesselName());
				result.setVoyageCode(bean.getVoyageCode());
				result.setPortCode(bean.getPortCode());
				result.setBerthNo(bean.getBerthNo());
				result.setService(bean.getService());
				result.setRotationNo(bean.getRotationNo());
				result.setArrived(bean.getArrived());
				result.setBerthed(bean.getBerthed());
				result.setBerthingDelay1(Double.valueOf(numberFormat.format(bean.getBerthingDelay1())));
				result.setArrivedMonth(bean.getArrivedMonth());
				result.setCmDischarged(bean.getCmDischarged());
				result.setCompDischarge(bean.getCompDischarge());
				result.setVesselUnBerth(bean.getVesselUnBerth());
				result.setBerthStay(Double.valueOf(numberFormat.format(bean.getBerthStay())));
				result.setPortStay(Double.valueOf(numberFormat.format(bean.getPortStay())));
				result.setDish(totalDis);
				result.setLoading(totalLoa);
				result.setTotalMoves(bean.getTotalMoves());
				result.setCrans(crans);
				result.setWeekNo(bean.getWeekNo());
				result.setProductivity(productivity);
				searchList.add(result);
				resultBean.setSearchList(searchList);
			}
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	public Integer getContainerListForDis(ArrivalCorrectionReportBean arrivalReport) {
		Integer total = 0;
		try {
			Integer maxPortSeq = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.SELECT_MAX_PORT_SEQUENCE, Integer.class,
					arrivalReport.getVoyageId());

			Integer minPortSeq = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.SELECT_MIN_PORT_SEQUENCE, Integer.class,
					arrivalReport.getVoyageId());
			int totaldis20 = 0, totaldis40 = 0;
			if (maxPortSeq == Integer.parseInt(arrivalReport.getPortSeq())) {
				Integer tempSeq = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.SELECT_TEMP_SEQUENCE, Integer.class,
						arrivalReport.getVoyageId(), arrivalReport.getPortCode(), arrivalReport.getPortCode());
				String dischargequery = ArrivalCorrectionReportQueryUtil.containersdischargeif(arrivalReport, tempSeq);

				List<Map<String, Object>> resultlist = jdbcTemplate.queryForList(dischargequery);
				for (Map<String, Object> row : resultlist) {
					if (row.get("total20") != null) {
						totaldis20 = Integer.parseInt(row.get("total20").toString());
						total += totaldis20;
					}
					if (row.get("total40") != null) {
						totaldis40 = Integer.parseInt(row.get("total40").toString());
						total += totaldis40;
					}
					
				}
			} else {
				/**
				 * Current Discharged Details From Loading Summary ,by passing Arrival Report direct details
				 */
				/**
				 * Previous Voyage port Discharged Details From Loading Summary ,by passing Previous voyage,Max PortSeq,Port 
				 * from Arrival Report direct details
				 */
				int preVoyTotalDis20=0,preVoyTotalDis40=0;
				String previousVoyageDischargeQuery= ArrivalCorrectionReportQueryUtil.GET_PRE_VOYAGE(arrivalReport.getVoyageId(),arrivalReport.getPortCode(),
						Integer.parseInt(arrivalReport.getPortSeq()));
				
				List<Map<String, Object>> preVoyageResultLs = jdbcTemplate.queryForList(previousVoyageDischargeQuery);
				for (Map<String, Object> rowValToIterate : preVoyageResultLs) {
					if (rowValToIterate.get("total20") != null) {
						preVoyTotalDis20 = Integer.parseInt(rowValToIterate.get("total20").toString());
						total += preVoyTotalDis20;
					}
					if (rowValToIterate.get("total40") != null) {
						preVoyTotalDis40 = Integer.parseInt(rowValToIterate.get("total40").toString());
						total += preVoyTotalDis40;
					}
				}
				
			}
		} catch (Exception e) {
			
			//LOGGER.error("Error in ", e);
		}
		return total;
	}
	
	public Integer getContainerListForLoa(VesselDepartureReportBean departureReport) {
		Integer total = 0;
		int totalload20 = 0, totalload40 = 0;
		List<Integer> containersLoadList = new ArrayList<>();
		List<List<Integer>> containerslist = new ArrayList<>();
		String query = VesselDepartureReportQueryUtil.selectContainerLoading(departureReport);
		try {
			
			List<Map<String, Object>> resultlist = jdbcTemplate.queryForList(query);
			for (Map<String, Object> row : resultlist) {
				if (row.get("total20") != null) {
					totalload20 = Integer.parseInt(row.get("total20").toString());
					total += totalload20;
				}
				if (row.get("total40") != null) {
					totalload40 = Integer.parseInt(row.get("total40").toString());
					total += totalload40;
				}

			}
		}catch (Exception e) {
			
			//LOGGER.error("Error in ", e);
		}
		return total;
	}
	
	
	@Override
	public String checkEstimateApproved(String arrivalId) {
		String alertMsg = null;
		try {
			String checkEstimateApproved = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.checkEstimateApproved, String.class, arrivalId);
			if (checkEstimateApproved == null) {
				alertMsg = "P";
			} else {
				alertMsg = checkEstimateApproved;
			}
		} catch (EmptyResultDataAccessException ex) {
			alertMsg = "P";
		}
  
		return alertMsg;
	}

		
	@Override
	public ArrivalCorrectionReportResultBean checkDeparture(ArrivalCorrectionReportBean bean) {
		ArrivalCorrectionReportResultBean resultBean = new ArrivalCorrectionReportResultBean();
		resultBean.setSuccess(false);
		try {
			String port = bean.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				bean.setPortCode(portValues[1]);
				bean.setPortSeq(portValues[0]);
			}
			if(bean.getPortSeq()!=null && Integer.parseInt(bean.getPortSeq())>1){
				resultBean.setSuccess(jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.CHECK_DEP_DT, Boolean.class, bean.getHarbourDate(), bean.getVoyageId(),Integer.parseInt(bean.getPortSeq())-1+""));	
			}else{
				resultBean.setSuccess(true);	
			}
		} catch (EmptyResultDataAccessException ex) {
			resultBean.setSuccess(false);
		}
		return resultBean;
	}
	
	@Override
	public ArrivalCorrectionReportResultBean sendMail(ArrivalCorrectionReportResultBean arrivalReport, HttpServletRequest request) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		ArrivalCorrectionReportResultBean vesselArrivalReportResultBean = new ArrivalCorrectionReportResultBean();

		ArrivalCorrectionReportBean bean = new ArrivalCorrectionReportBean();

		String http = "http";
		String host = "localhost";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";

		Integer crreqid = arrivalReport.getCrreqid();

		bean = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(ArrivalCorrectionReportBean.class));

		String level = "";

		try {

			// String tenantId = (String) request.getAttribute("tenantid");

			try {

				String toMail = null;
				String bccMail = null;
//				String ccMail =null;
				String agentName = "";
				String deptName = "";
				String url = "";
				String url1 = "";
				Email email = new Email();

				url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/arrivalreport/approveLevel1?id=" + crreqid;

				url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/arrivalreport/rejectLevel1?id=" + crreqid;

				toMail = "appsupport@marsaocean.com";
 				bccMail ="support@paragondynamics.in"; 

				String sFromAddress = "support@paragondynamics.in";

 
				email.setFromEmailAddress(sFromAddress);
				
				String[] toEmailIds = toMail.split(",");
				String[] bccEmailIds = bccMail.split(",");
 				email.setToEmailAddress(toEmailIds);
				email.setBccEmailAddress(bccEmailIds);
 				email.setSubject("First Level Request Approval for Arrival Report");
				StringBuffer sb = new StringBuffer();

				sb.append("<html><body>");

				sb.append("<div>From : " + sFromAddress + "</div><br>");

				sb.append("<div>To : " + toMail + "</div><br>");

				sb.append("<div>CC : sgopes@gmail.com</div><br><br>");

				sb.append("<div>Hi,</div><br>");

				sb.append("<div style=\"width:100%\">Arrival Report Details for your Approval" + "</b></div><br><br>");

				sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
				sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Arrival id</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" 
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>" +"<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>" + "Action</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>"
						+ "</tr></tbody>");

				sb.append("<tbody style=\"background: #efeded;\">");
				String trTag = "";
				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getArrivalId() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getPortCode() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getPortSeq() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getVoyageId() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getVesselName() + "</td>";

				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" ><button style=\"background-color: #4CAF50;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
				sTrHtml = sTrHtml.concat(url);
				sTrHtml += "\">"
						+ approve
						+ "</a></button>&nbsp;&nbsp;&nbsp;<button style=\"background-color: #f44336;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
				sTrHtml = sTrHtml.concat(url1);
				sTrHtml += "\">" + reject + "</a></button></td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
				sTrHtml += "</tr> ";
				trTag = trTag + sTrHtml;

				sb.append(trTag);
				sb.append("</tbody>");
				sb.append("</table>");

				sb.append("</body>");

				sb.append("</table></body></html>");

				sb.append("<br>");

				email.setBodyHtml(sb.toString());
				try {

					MailUtility.sendMail(email, "");
				} catch (Exception e) {

				}
				int count = 0;
				count = jdbcTemplate.update(ArrivalCorrectionReportQueryUtil.UPDATE_APROVE_STATUS_PENDING_for_level, new Object[] { crreqid });

			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselArrivalReportResultBean;

	}

	@Override
	public ArrivalCorrectionReportResultBean approveLevel1(Integer crreqid, HttpServletRequest request) {

		ArrivalCorrectionReportResultBean vesselArrivalReportResultBean = new ArrivalCorrectionReportResultBean();

		ArrivalCorrectionReportBean bean = new ArrivalCorrectionReportBean();

		boolean isSuccess = false;

		String http = "http";
		String host = "80.227.247.14";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";
		String level = " - Second Level";

		bean = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(ArrivalCorrectionReportBean.class));

		vesselArrivalReportResultBean.setDepartment_id(bean.getArrivalId());

		try {

			String status = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.LEVEL1_APPROVE_STATUS, new Object[] { crreqid }, String.class);

			if (status.equalsIgnoreCase("Pending")) {

				// String tenantId = (String) request.getAttribute("tenantid");

				try {

					String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/arrivalreport/approveLevel2?id="
							+ crreqid;

					String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/arrivalreport/rejectLevel2?id="
							+ crreqid;

					String toMail = null;
					String bccMail= null;
//					String ccMail = null;
					Email email = new Email();

					toMail = "appsupport@marsaocean.com";
 					bccMail ="support@paragondynamics.in"; 

					String sFromAddress = "support@paragondynamics.in";

 
					email.setFromEmailAddress(sFromAddress);

					String[] toEmailIds = toMail.split(",");
					String[] bccEmailIds = bccMail.split(",");
//					String[] ccEmailIds = {ccMail};
					email.setToEmailAddress(toEmailIds);
//					email.setCcEmailAddress(ccEmailIds);
					email.setBccEmailAddress(bccEmailIds);
					// String[] toEmailIds = {toMail};

					/*
					 * String[] bccEmailAddress = sPayerMailId.split(",");
					 * email.setBccEmailAddress(bccEmailAddress);
					 */

					email.setSubject("Second Level Request Approval for Arrival Report");
					StringBuffer sb = new StringBuffer();

					sb.append("<html><body>");

					sb.append("<div>From : " + sFromAddress + "</div><br>");

					sb.append("<div>To : " + toMail + "</div><br>");

					sb.append("<div>CC : sgopes@gmail.com</div><br><br>");

					sb.append("<div>Hi,</div><br>");

					sb.append("<div style=\"width:100%\">Arrival Report Details for your Approval" + "</b></div><br><br>");

					sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
					sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Arrival id</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" 
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>" 
							+"<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>" + "Action</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

					sb.append("<tbody style=\"background: #efeded;\">");
					String trTag = "";
					String sTrHtml = "<tr>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getArrivalId() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getPortCode() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getPortSeq() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getVoyageId() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getVesselName() + "</td>";

					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" ><button style=\"background-color: #4CAF50;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
					sTrHtml = sTrHtml.concat(url);
					sTrHtml += "\">"
							+ approve
							+ "</a></button>&nbsp;&nbsp;&nbsp;<button style=\"background-color: #f44336;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
					sTrHtml = sTrHtml.concat(url1);
					sTrHtml += "\">" + reject + "</a></button></td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
					sTrHtml += "</tr> ";
					trTag = trTag + sTrHtml;

					sb.append(trTag);
					sb.append("</tbody>");
					sb.append("</table>");

					sb.append("</body>");

					sb.append("</table></body></html>");

					sb.append("<br>");

					email.setBodyHtml(sb.toString());
					try {

						MailUtility.sendMail(email, "");
						// agentCorrectionResultBean =
						// sendCCMail(agentCorrectionBean,agentCorrectionId,toMail,level);
						// agentCorrectionResultBean =
						// sendMailToAgentForApprove1Info(agentCorrectionBean,agentCorrectionId,toMail);

					} catch (Exception e) {

					}

					int count = 0;
					count = jdbcTemplate.update(ArrivalCorrectionReportQueryUtil.APROVE_STATUS_LEVEL1, new Object[] { crreqid });
					count = jdbcTemplate.update(ArrivalCorrectionReportQueryUtil.UPDATE_APROVE_STATUS_PENDING, new Object[] { crreqid });

					vesselArrivalReportResultBean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
				}

			} else {

				if (status.equalsIgnoreCase("Level One Approved")) {

					vesselArrivalReportResultBean.setErrorMessage("Already Approved");
				} else {

					vesselArrivalReportResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselArrivalReportResultBean;
	}

	@Override
	public ArrivalCorrectionReportResultBean rejectLevel1(Integer crreqid, HttpServletRequest request) {

		ArrivalCorrectionReportResultBean vesselArrivalReportResultBean = new ArrivalCorrectionReportResultBean();

		ArrivalCorrectionReportBean bean = new ArrivalCorrectionReportBean();

		bean = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(ArrivalCorrectionReportBean.class));

		vesselArrivalReportResultBean.setDepartment_id(bean.getArrivalId());

		try {

			if (bean.getLevel1Approval().equalsIgnoreCase("Pending")) {

				int count = 0;

				count = jdbcTemplate.update(ArrivalCorrectionReportQueryUtil.UPDATE_REJECT_STATUS, new Object[] { crreqid });

				int count1 = 0;
				count1 = jdbcTemplate.update(ArrivalCorrectionReportQueryUtil.REJECT_STATUS_LEVEL1, new Object[] { crreqid });

				if (count > 0) {
					vesselArrivalReportResultBean.setSuccess(true);

				} else {
					vesselArrivalReportResultBean.setSuccess(false);
				}
			} else {

				if (bean.getLevel1Approval().equalsIgnoreCase("Level One Approved")) {

					vesselArrivalReportResultBean.setErrorMessage("Already Approved");
				} else {

					vesselArrivalReportResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselArrivalReportResultBean;
	}

	
	@Override
	public ArrivalCorrectionReportResultBean approveLevel2(Integer crreqid, HttpServletRequest request) {

		ArrivalCorrectionReportResultBean vesselArrivalReportResultBean = new ArrivalCorrectionReportResultBean();

		ArrivalCorrectionReportBean bean = new ArrivalCorrectionReportBean();
		ArrivalCorrectionReportBean editbean = new ArrivalCorrectionReportBean();

		bean = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(ArrivalCorrectionReportBean.class));

		vesselArrivalReportResultBean.setDepartment_id(bean.getArrivalId());
		try {

			int count = 0;

			if (bean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				count = jdbcTemplate.update(ArrivalCorrectionReportQueryUtil.UPDATE_APROVE_STATUS, new Object[] { crreqid });
				count = jdbcTemplate.update(ArrivalCorrectionReportQueryUtil.APROVE_STATUS_LEVEL2, new Object[] { crreqid });
				// count=
				// jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_APROVE_STATUS_PENDING,
				// new Object[] {agentCorrectionId});

			} else {

				if (bean.getLevel2Approval().equalsIgnoreCase("Level Two Approved")) {

					vesselArrivalReportResultBean.setErrorMessage("Already Approved");
				} else {

					vesselArrivalReportResultBean.setErrorMessage("Already Rejected");
				}

			}

			if (count > 0) {
				vesselArrivalReportResultBean.setSuccess(true);

			} else {
				vesselArrivalReportResultBean.setSuccess(false);
			}
			editbean = getVesselArrivalReportcrreq(bean.getArrival_id());

			vesselArrivalReportResultBean = updateVesselArrivalReport(editbean);
			
			vesselArrivalReportResultBean.setVoyage_id(bean.getVoyageId());
			vesselArrivalReportResultBean.setVessel_code(bean.getVesselCode());
			vesselArrivalReportResultBean.setPortCode(bean.getPortCode());
			vesselArrivalReportResultBean.setPortSeq(bean.getPortSeq());
			agencyTariffDetailDAO.refreshData(bean.getVoyageId(), "YES");
			THCestimateEntriesPass(bean.getVoyageId(), bean.getPort(), String.valueOf(bean.getPortSeq()));
			SlotCostEstimatePass(bean.getVoyageId(), bean.getPort(), String.valueOf(bean.getPortSeq()));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselArrivalReportResultBean;
	}

	
	private void THCestimateEntriesPass(String sVoyage, String sPort, String sPortSeq) {
		DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		String sCurrentdate = sdf.format(new Date());
		try {
			int CheckEstAmt = 0;
			Double getEstAmt = 0.0;
			Double currentThcAmt = 0.0;
			String vessel = "", sector = "";

			List<Map<String, Object>> estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountTHC, new Object[] { sVoyage, sPort, sPortSeq });
			for (Map row : estRows) {
				CheckEstAmt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (CheckEstAmt > 0) {
				List<Map<String, Object>> estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtTHC, new Object[] { sVoyage, sPort, sPortSeq });
				for (Map row : estAmtRows) {
					getEstAmt = Double.parseDouble(String.valueOf(row.get("debit")));
				}
				List<Map<String, Object>> getCurrentThcCost = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtCurrentTHC, new Object[] { sVoyage, sPort, sPortSeq });
				for (Map row : getCurrentThcCost) {
					currentThcAmt = Double.parseDouble(String.valueOf(row.get("cost")));
				}
				String drAccountHead = "", crAccountHead = "";
				if (currentThcAmt - getEstAmt > 0 || currentThcAmt - getEstAmt < 0) {

					if ("IDJKT".equalsIgnoreCase(sPort)) {
						drAccountHead = "50130027";
					} else if ("BDCGP".equalsIgnoreCase(sPort)) {
						drAccountHead = "50130020";
					} else if ("QAHMD".equalsIgnoreCase(sPort)) {
						drAccountHead = "50130012";
					} else {
						try {
							drAccountHead = jdbcTemplate.queryForObject("select acct_head_code from account_head_master where acct_head_name like '%THC EXPENSES%" + sPort + "'",
									String.class);
						} catch (Exception e) {
							drAccountHead = "50130013";
						}
					}
					crAccountHead = "20050004";

					List<Map<String, Object>> getvslSectorDet = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] { sVoyage });
					for (Map row : getvslSectorDet) {
						vessel = String.valueOf(row.get("vessel_id"));
						sector = String.valueOf(row.get("sector_id"));
					}

					int iJvDtlCount = 0;
					String journalNo = generateJournalNumber("C0001");
					String refernceNo = getRefernceNo("C0001", journalNo);

					Date date = new Date();
					System.out.println(sdf.format(date));

					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNo, sdf.format(date), "Estimate accounting- " + sVoyage, "M001",
							"C0001", refernceNo, null });

					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, drAccountHead, "USD", 1, currentThcAmt - getEstAmt, 0,
							"NET THC COST FOR -  " + sVoyage, null, sVoyage, vessel, sector, "5013", currentThcAmt - getEstAmt, 0, iJvDtlCount, null, null, sPort, null, null,
							null, null, null, "C0001", null, null, null, sPortSeq, refernceNo, null, 0, null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentThcAmt - getEstAmt,
							"NET THC COST FOR -  " + sVoyage, null, sVoyage, vessel, sector, "2005", 0, currentThcAmt - getEstAmt, iJvDtlCount, null, null, sPort, null, null,
							null, null, null, "C0001", null, null, null, sPortSeq, refernceNo, null, 0, null });

					jdbcTemplate.update(EstimatesQueryUtil.updateEstimatesTHC, new Object[] { journalNo, sVoyage, sPort, sPortSeq });
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void SlotCostEstimatePass(String sVoyage, String sPort, String sPortSeq) {
		DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		try {
			List<List<Map<String, Object>>> list = new ArrayList<>();
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.GET_FLS_PORT_PAIR, new Object[] { sVoyage, sPort, sPortSeq });

			for (Map<String, Object> row1 : rows1) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row1.get("pol")));
				String pod = CommonUtil.returnEmptyForNull(String.valueOf(row1.get("pod")));
				String pol_seq = CommonUtil.returnEmptyForNull(String.valueOf(row1.get("port_sequence")));
				String pod_seq = CommonUtil.returnEmptyForNull(String.valueOf(row1.get("pod_seq")));

				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.getEstSlotCostCA, new Object[] { sVoyage, pol, pod });

				// list.add(rows);

				if (rows != null && rows.size() > 0) {
					// for (int i = 0; i < list.size(); i++) {

					for (Map<String, Object> data : rows) {

						int CheckEstAmt = 0;
						Double getEstAmt = 0.0;
						Double currentSlotAmt = 0.0;
						String vessel = "", sector = "";

						currentSlotAmt = returnEmptyForDouble(String.valueOf(data.get("bcamount")));

						List<Map<String, Object>> estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountSlot, new Object[] { sVoyage, pol, pol_seq.trim(),
								pod, pod_seq.trim() });
						for (Map row : estRows) {
							CheckEstAmt = Integer.parseInt(String.valueOf(row.get("cnt")));
						}

						if (CheckEstAmt > 0) {
							List<Map<String, Object>> estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtSlot, new Object[] { sVoyage, pol,
									pol_seq.trim(), pod, pod_seq.trim() });
							for (Map row : estAmtRows) {
								getEstAmt = Double.parseDouble(String.valueOf(row.get("debit")));
							}

							String drAccountHead = "", crAccountHead = "";
							if (currentSlotAmt - getEstAmt > 0 || currentSlotAmt - getEstAmt < 0) {

								drAccountHead = "50000003";
								crAccountHead = "20050003";

								List<Map<String, Object>> getvslSectorDet = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] { sVoyage });
								for (Map row : getvslSectorDet) {
									vessel = String.valueOf(row.get("vessel_id"));
									sector = String.valueOf(row.get("sector_id"));
								}

								int iJvDtlCount = 0;
								String journalNo = generateJournalNumber("C0001");
								String refernceNo = getRefernceNo("C0001", journalNo);

								Date date = new Date();
								System.out.println(sdf.format(date));

								jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNo, sdf.format(date), "Estimate accounting- " + sVoyage,
										"M001", "C0001", refernceNo, null });

								iJvDtlCount++;
								jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, drAccountHead, "USD", 1, currentSlotAmt - getEstAmt, 0,
										"NET SLOT COST FOR -  " + sVoyage, null, sVoyage, vessel, sector, "5000", currentSlotAmt - getEstAmt, 0, iJvDtlCount, null, null, pol,
										null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo, pod, pod_seq.trim(), null });
								iJvDtlCount++;
								jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentSlotAmt - getEstAmt,
										"NET SLOT COST FOR -  " + sVoyage, null, sVoyage, vessel, sector, "2005", 0, currentSlotAmt - getEstAmt, iJvDtlCount, null, null, pol,
										null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo, pod, pod_seq.trim(), null });

								jdbcTemplate.update(EstimatesQueryUtil.updateEstimatesSlot, new Object[] { journalNo, sVoyage, pol, pol_seq.trim(), pod, pod_seq.trim() });
							}
						}

					}
					// }
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	public String generateJournalNumber(String sCompanyCode) {

		String sLocnName="";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID,
				new Object[] {sCompanyCode});
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("LOCATION");
		}
		sLocnName = sLocnName.substring(0, 2);
		
		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "";
		try {
			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName+"MJVPR" + sCurrentYear + "%";
				sJVYear = sLocnName+"MJVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO_SIN,
						new Object[] { sJVYear,sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJVPR" + sCurrentYear + "%";
				sJVYear = "MJVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO,
						new Object[] { sJVYear,sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}
	
	/*public String generateJournalNumber(String sCompanyCode) {

		String GET_LOCATION_WITH_COMPANY_ID = "select country as location from company_master where company_code = ? ";
		String AUTO_GEN_PG_JOURNAL_NO_SIN = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ? ELSE rpad(MAX(JOURNAL_NO),8,?)|| "
				+ "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text),4,'0') END AS JOURNAL_NO " + "FROM JOURNALVOUCHER_HDR where JOURNAL_NO like ?";

		String AUTO_GEN_PG_JOURNAL_NO = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ? ELSE rpad(MAX(JOURNAL_NO),6,?)|| "
				+ "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),6)) as int)+1 as text),4,'0') END AS JOURNAL_NO " + "FROM JOURNALVOUCHER_HDR where JOURNAL_NO like ?";

		AUTO_GEN_PG_JOURNAL_NO = "select 'JVT16' || nextval('JOURNALVOUCHER_HDR_seq') JOURNAL_NO";
		String sLocnName = "";
		String journalNo = "";
		try {
			System.out.println(sCompanyCode);

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });

			for (Map<String, Object> rs1 : rows1) {
				sLocnName = String.valueOf(rs1.get("LOCATION"));
			}

			sLocnName = sLocnName.substring(0, 2);

			String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";

			String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
			sCurrentYear = sCurrentYear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				sJVYearWithLike = sLocnName + "JVT" + sCurrentYear + "%";
				sJVLocn = sLocnName + "JVT";
				sJVYear = sLocnName + "JVT" + sCurrentYear;
				sJVstartingNo = sLocnName + "JVT" + sCurrentYear + "00001";

				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO, new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });

				for (Map<String, Object> rs1 : rows2) {
					journalNo = String.valueOf(rs1.get("JOURNAL_NO"));
				}

			} else {
				sJVYearWithLike = "JVT" + sCurrentYear + "%";
				sJVYear = "JVT" + sCurrentYear;
				sJVLocn = "JVT";
				sJVstartingNo = "JVT" + sCurrentYear + "00001";

				List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO);

				for (Map<String, Object> rs1 : rows2) {
					journalNo = String.valueOf(rs1.get("JOURNAL_NO"));
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return journalNo;
	}*/
	
	public String getRefernceNo(String sCompanyCode, String journalNumber) {
		String refno = "";
		String GET_OWNERS_COMPANY = "select company_code from owners_company";

		String GET_REF_NO_FEEDER = "select replace( 'MJVT18' || to_char(COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR  where REF_NO like 'MJVT18%'";

		String GET_REF_NO_OWNERS = "select replace( 'OJVT18' || to_char( COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR where REF_NO like 'OJVT18%'";

		try {
			List<String> lOwnersCompany = new ArrayList<>();

			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GET_OWNERS_COMPANY);

			for (Map<String, Object> rowVale : rows1) {
				lOwnersCompany.add(String.valueOf(rowVale.get("COMPANY_CODE")));
			}

			if ("C0001".equalsIgnoreCase(sCompanyCode)) {

				rows1 = jdbcTemplate.queryForList(GET_REF_NO_FEEDER);

				for (Map<String, Object> rowVale : rows1) {
					refno = String.valueOf(rowVale.get("ref"));
				}

			} else if (lOwnersCompany.contains(sCompanyCode)) {

				rows1 = jdbcTemplate.queryForList(GET_REF_NO_OWNERS);

				for (Map<String, Object> rowVale : rows1) {
					refno = String.valueOf(rowVale.get("ref"));
				}

			} else {
				refno = journalNumber;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return refno;
	}

	public static double returnEmptyForDouble(String inputString) {
		double s = 0.0;
		if (inputString == null || inputString.equals("") || inputString.equalsIgnoreCase("null")) {
			s = 0.0;
		} else {
			s = Double.parseDouble(inputString);
		}
		return s;
	}

	
	@Override
	public ArrivalCorrectionReportResultBean rejectLevel2(Integer crreqid, HttpServletRequest request) {

		ArrivalCorrectionReportResultBean vesselArrivalReportResultBean = new ArrivalCorrectionReportResultBean();

		ArrivalCorrectionReportBean bean = new ArrivalCorrectionReportBean();

		ArrivalCorrectionReportBean editbean = new ArrivalCorrectionReportBean();

		bean = jdbcTemplate.queryForObject(ArrivalCorrectionReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(ArrivalCorrectionReportBean.class));

		vesselArrivalReportResultBean.setDepartment_id(bean.getArrivalId());

		try {

			int count1 = 0;
			if (bean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				count1 = jdbcTemplate.update(ArrivalCorrectionReportQueryUtil.REJECT_STATUS_LEVEL2, new Object[] { bean });

			} else {

				if (bean.getLevel2Approval().equalsIgnoreCase("Level Two Approved")) {

					vesselArrivalReportResultBean.setErrorMessage("Already Approved");
				} else {

					vesselArrivalReportResultBean.setErrorMessage("Already Rejected");
				}

			}

			if (count1 > 0) {
				vesselArrivalReportResultBean.setSuccess(true);

			} else {
				vesselArrivalReportResultBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselArrivalReportResultBean;
	}
	
	
	@Override
	public EstimatesResultBean approveEstimates(Estimates estimates, String string) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public boolean approveestimatesCharterHireCost(Estimates estimates) {
		boolean ischartercost = true;

		DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		try {
			List<List<Map<String, Object>>> list = new ArrayList<>();

			EstimatesDtlBean rows1 = new EstimatesDtlBean();
			String pol = null;
			String pod = null;
			String pol_seq = null;
			String pod_seq = null;
			int CheckEstAmt = 0;
			Double getEstAmt = 0.0;
			Double currentCharterhireAmt = 0.0;
			String vessel = "", sector = "";

			currentCharterhireAmt = returnEmptyForDouble(String.valueOf(estimates.getCharterHireCost()));

			List<Map<String, Object>> estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountCharterhire, new Object[] { estimates.getVoyageId() });
			for (Map row : estRows) {
				CheckEstAmt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (CheckEstAmt > 0) {
				List<Map<String, Object>> estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtCharterhire, new Object[] { estimates.getVoyageId() });
				for (Map row : estAmtRows) {
					getEstAmt = Double.parseDouble(String.valueOf(row.get("debit")));
				}

				String drAccountHead = "", crAccountHead = "";
				if (currentCharterhireAmt - getEstAmt > 0 || currentCharterhireAmt - getEstAmt < 0) {
					if (rows1.getCostType().equalsIgnoreCase("Charter Hire Cost") && estimates.getVesselOwner().equalsIgnoreCase("Owned - MARSALINER")) {
						drAccountHead = "50000001";
						crAccountHead = "10070004";
					} else if (rows1.getCostType().equalsIgnoreCase("Charter Hire Cost") && !estimates.getVesselOwner().equalsIgnoreCase("Owned - MARSALINER")) {
						drAccountHead = "50000002";
						crAccountHead = "10070004";
					}

					List<Map<String, Object>> getvslSectorDet = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] { estimates.getVoyageId() });
					for (Map row : getvslSectorDet) {
						vessel = String.valueOf(row.get("vessel_id"));
						sector = String.valueOf(row.get("sector_id"));
					}

					int iJvDtlCount = 0;
					String journalNo = generateJournalNumber("C0001");
					String refernceNo = getRefernceNo("C0001", journalNo);

					Date date = new Date();
					System.out.println(sdf.format(date));

					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
							new Object[] { journalNo, sdf.format(date), "Estimate accounting- " + estimates.getVoyageId(), "M001", "C0001", refernceNo, null });

					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, drAccountHead, "USD", 1, currentCharterhireAmt - getEstAmt, 0,
							"NET CHARTER HIRE COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, "5000", currentCharterhireAmt - getEstAmt, 0,
							iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo, pod, pod_seq.trim(), null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentCharterhireAmt - getEstAmt,
							"NET CHARTER HIRE COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, "1007", 0, currentCharterhireAmt - getEstAmt,
							iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo, pod, pod_seq.trim(), null });

					jdbcTemplate.update(EstimatesQueryUtil.updateEstimatescharterhire, new Object[] { journalNo, estimates.getVoyageId() });
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ischartercost;
	}

	@Override
	public boolean approveestimatesBunkerGOCost(Estimates estimates) {
		DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		try {
			List<List<Map<String, Object>>> list = new ArrayList<>();

			EstimatesDtlBean rows1 = new EstimatesDtlBean();

			String pol = null;
			String pod = null;
			String pol_seq = null;
			String pod_seq = null;
			int CheckEstAmt = 0;
			Double getEstAmt = 0.0;
			Double currentbunkerfoAmt = 0.0;
			String vessel = "", sector = "";

			currentbunkerfoAmt = returnEmptyForDouble(String.valueOf(estimates.getGasOilCost()));

			List<Map<String, Object>> estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountBunkerGOCost, new Object[] { estimates.getVoyageId() });
			for (Map row : estRows) {
				CheckEstAmt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (CheckEstAmt > 0) {
				List<Map<String, Object>> estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtBunkerGOCost, new Object[] { estimates.getVoyageId() });
				for (Map row : estAmtRows) {
					getEstAmt = Double.parseDouble(String.valueOf(row.get("debit")));
				}

				String drAccountHead = "", crAccountHead = "";
				if (currentbunkerfoAmt - getEstAmt > 0 || currentbunkerfoAmt - getEstAmt < 0) {

					drAccountHead = "50020002";
					crAccountHead = "10050002";

					List<Map<String, Object>> getvslSectorDet = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] { estimates.getVoyageId() });
					for (Map row : getvslSectorDet) {
						vessel = String.valueOf(row.get("vessel_id"));
						sector = String.valueOf(row.get("sector_id"));
					}

					int iJvDtlCount = 0;
					String journalNo = generateJournalNumber("C0001");
					String refernceNo = getRefernceNo("C0001", journalNo);

					Date date = new Date();
					System.out.println(sdf.format(date));

					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
							new Object[] { journalNo, sdf.format(date), "Estimate accounting- " + estimates.getVoyageId(), "M001", "C0001", refernceNo, null });

					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, drAccountHead, "USD", 1, currentbunkerfoAmt - getEstAmt, 0,
							"GAS OIL COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, "5002", currentbunkerfoAmt - getEstAmt, 0,
							iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo, pod, pod_seq.trim(), null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentbunkerfoAmt - getEstAmt,
							"GAS OIL COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, "1005", 0, currentbunkerfoAmt - getEstAmt,
							iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo, pod, pod_seq.trim(), null });

					jdbcTemplate.update(EstimatesQueryUtil.updateEstimatesbunkerGOcost, new Object[] { journalNo, estimates.getVoyageId() });
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
return true;
	}

	@Override
	public boolean PortCostEstimatePass(Estimates estimates) {
		boolean portcost = true;
		DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		try {
			List<List<Map<String, Object>>> list = new ArrayList<>();

			jdbcTemplate.execute(" set datestyle to DMY");
			String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class, estimates.getVoyageId());
			String query = EstimatesQueryUtil.sgetPortPerformanceNCost;
			if (company != null && company.equalsIgnoreCase("C0003")) {
				query = query + " order by vp.voyage_id,vp.PORT_SEQUENCE asc ";
			} else {
				query = query + " and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null)   order by vp.voyage_id,vp.PORT_SEQUENCE asc ";
			}
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query, new Object[] { estimates.getVoyageId() });

			for (Map<String, Object> row1 : rows1) {
				String pol = CommonUtil.returnEmptyForNull(String.valueOf(row1.get("pol")));
				String pod = CommonUtil.returnEmptyForNull(String.valueOf(row1.get("pod")));
				String pol_seq = CommonUtil.returnEmptyForNull(String.valueOf(row1.get("port_sequence")));
				String pod_seq = CommonUtil.returnEmptyForNull(String.valueOf(row1.get("pod_seq")));

				int CheckEstAmt = 0;
				Double getEstAmt = 0.0;
				Double currentPortAmt = 0.0;
				String vessel = "", sector = "";
String getjournalno = "";
				currentPortAmt = returnEmptyForDouble(String.valueOf(row1.get("port_tariff")));

				List<Map<String, Object>> estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountPort,
						new Object[] { estimates.getVoyageId(), pol, pol_seq.trim()});
				/*List<Map<String, Object>> estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountPort,
						new Object[] { estimates.getVoyageId(), estimates.getPortCode(), estimates.getPortSeq().trim()});*/
				for (Map row : estRows) {
					CheckEstAmt = Integer.parseInt(String.valueOf(row.get("cnt")));
				}

				if (CheckEstAmt > 0) {
					List<Map<String, Object>> estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtPort, new Object[] { estimates.getVoyageId(), pol,
							pol_seq.trim() });
					for (Map row : estAmtRows) {
						getEstAmt = Double.parseDouble(String.valueOf(row.get("debit")));
						getjournalno = String.valueOf(row.get("journal_no"));
					}

					String drAccountHead = "", crAccountHead = "";
					if (currentPortAmt - getEstAmt > 0 || currentPortAmt - getEstAmt < 0) {

						drAccountHead = "50080001";
						crAccountHead = "20050005";

						List<Map<String, Object>> getvslSectorDet = jdbcTemplate
								.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] { estimates.getVoyageId() });
						for (Map row : getvslSectorDet) {
							vessel = String.valueOf(row.get("vessel_id"));
							sector = String.valueOf(row.get("sector_id"));
						}

						int iJvDtlCount = 0;
						String journalNo = generateJournalNumber("C0001");
						String refernceNo = getRefernceNo("C0001", journalNo);

						Date date = new Date();
						System.out.println(sdf.format(date));

						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
								new Object[] { journalNo, sdf.format(date), "Estimate accounting- " + estimates.getVoyageId(), "M001", "C0001", refernceNo, null });

						iJvDtlCount++;
						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, drAccountHead, "USD", 1, currentPortAmt - getEstAmt, 0,
								"NET SLOT COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, "5008", currentPortAmt - getEstAmt, 0,
								iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo, pod, pod_seq.trim(), null });
						iJvDtlCount++;
						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentPortAmt - getEstAmt,
								"NET SLOT COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, "2005", 0, currentPortAmt - getEstAmt,
								iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo, pod, pod_seq.trim(), null });
						String jvno = "";
						if (getjournalno != null || getjournalno != "" || getjournalno.equalsIgnoreCase(null)) {
						 jvno = getjournalno + "," + journalNo;
						}else {
							 jvno = journalNo;

						}
						double bcamount = 0;
						bcamount = currentPortAmt;
						
						
						jdbcTemplate.update(EstimatesQueryUtil.updateEstimatesPortCost,
								new Object[] { jvno, estimates.getVoyageId(),bcamount,bcamount,bcamount, pol, pol_seq.trim() });
					}
				}

			}
			// }

		} catch (Exception e) {
			e.printStackTrace();
		}
return portcost;
	}

	@Override
	public boolean approveestimatesBunkerFOCost(Estimates estimates) {
		DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		boolean bunkerFOcost = true;
		try {
			List<List<Map<String, Object>>> list = new ArrayList<>();

			EstimatesDtlBean rows1 = new EstimatesDtlBean();

			String pol = null;
			String pod = null;
			String pol_seq = null;
			String pod_seq = null;
			int CheckEstAmt = 0;
			Double getEstAmt = 0.0;
			Double currentbunkerfoAmt = 0.0;
			String vessel = "", sector = "";

			currentbunkerfoAmt = returnEmptyForDouble(String.valueOf(estimates.getFuelOilCost()));

			List<Map<String, Object>> estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountBunkerFOCost, new Object[] { estimates.getVoyageId() });
			for (Map row : estRows) {
				CheckEstAmt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (CheckEstAmt > 0) {
				List<Map<String, Object>> estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtBunkerFOCost, new Object[] { estimates.getVoyageId() });
				for (Map row : estAmtRows) {
					getEstAmt = Double.parseDouble(String.valueOf(row.get("debit")));
				}

				String drAccountHead = "", crAccountHead = "";
				if (currentbunkerfoAmt - getEstAmt > 0 || currentbunkerfoAmt - getEstAmt < 0) {

					drAccountHead = "50020001";
					crAccountHead = "10050001";

					List<Map<String, Object>> getvslSectorDet = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] { estimates.getVoyageId() });
					for (Map row : getvslSectorDet) {
						vessel = String.valueOf(row.get("vessel_id"));
						sector = String.valueOf(row.get("sector_id"));
					}

					int iJvDtlCount = 0;
					String journalNo = generateJournalNumber("C0001");
					String refernceNo = getRefernceNo("C0001", journalNo);

					Date date = new Date();
					System.out.println(sdf.format(date));

					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
							new Object[] { journalNo, sdf.format(date), "Estimate accounting- " + estimates.getVoyageId(), "M001", "C0001", refernceNo, null });

					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, drAccountHead, "USD", 1, currentbunkerfoAmt - getEstAmt, 0,
							"FUEL OIL COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, "5002", currentbunkerfoAmt - getEstAmt, 0,
							iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo, pod, pod_seq.trim(), null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentbunkerfoAmt - getEstAmt,
							"FUEL OIL COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, "1005", 0, currentbunkerfoAmt - getEstAmt,
							iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo, pod, pod_seq.trim(), null });

					jdbcTemplate.update(EstimatesQueryUtil.updateEstimatesbunkercost, new Object[] { journalNo, estimates.getVoyageId() });
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
return bunkerFOcost;
	}
	
	@Override
	public boolean CheckCorrectionRequest(String arrivalReportId) {
		boolean crreq = false;
		Integer crcount =0;
			crcount= jdbcTemplate.queryForInt(ArrivalCorrectionReportQueryUtil.GET_CR_COUNT,new Object[] {arrivalReportId});

			if(crcount>0)
			{
				crreq = true;
			}
		
		
		return crreq;
	}
}
