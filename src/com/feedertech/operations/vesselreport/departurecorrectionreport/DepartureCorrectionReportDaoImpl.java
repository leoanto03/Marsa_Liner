package com.feedertech.operations.vesselreport.departurecorrectionreport;

import java.text.DateFormat;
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
import com.feedertech.operations.vesselreport.arrivalreport.VesselArrivalReportQueryUtil;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageQueryUtil;

@Repository
@Transactional
public class DepartureCorrectionReportDaoImpl implements DepartureCorrectionReportDao {
	//private final static Logger LOGGER = LoggerFactory.getLogger(DepartureCorrectionReportDaoImpl.class);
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
	public DepartureCorrectionReportResultBean getVesselList() {
		DepartureCorrectionReportResultBean resultBean = new DepartureCorrectionReportResultBean();
		List<SelectivityBean> vesselList = new ArrayList<>();
		try {
			vesselList = jdbcTemplate.query(DepartureCorrectionReportQueryUtil.SELECT_ACTIVE_VESSELS, new BeanPropertyRowMapper<>(SelectivityBean.class));
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public DepartureCorrectionReportResultBean getVoyageList(String vesselCode) {
		DepartureCorrectionReportResultBean resultBean = new DepartureCorrectionReportResultBean();
		List<SelectivityBean> voyageList = new ArrayList<>();
		try {
			voyageList = jdbcTemplate.query(DepartureCorrectionReportQueryUtil.SELECT_VOYAGE_BY_VESSEL_ID, new BeanPropertyRowMapper<>(SelectivityBean.class), vesselCode);
			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public DepartureCorrectionReportResultBean getPortList(String voyageId, boolean isAgent, String portCodes) {
		DepartureCorrectionReportResultBean resultBean = new DepartureCorrectionReportResultBean();
		List<SelectivityBean> portList = new ArrayList<>();
		try {
			if (isAgent == false) {
				portList = jdbcTemplate.query(DepartureCorrectionReportQueryUtil.getPortByVoyageId(null), new BeanPropertyRowMapper<>(SelectivityBean.class), voyageId);
			} else if (portCodes != null && !portCodes.isEmpty()) {
				portList = jdbcTemplate.query(DepartureCorrectionReportQueryUtil.getPortByVoyageId(portCodes), new BeanPropertyRowMapper<>(SelectivityBean.class), voyageId);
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
	public DepartureCorrectionReportResultBean getDepartureReportList(DepartureCorrectionReportBean departureReport, boolean isAgent, String userPort) {
		DepartureCorrectionReportResultBean resultBean = new DepartureCorrectionReportResultBean();
		List<DepartureCorrectionReportBean> departureReportList = new ArrayList<>();
		try {
			if (isAgent == false) {
				departureReportList = jdbcTemplate.query(DepartureCorrectionReportQueryUtil.searchDepartureReport(departureReport, null), new BeanPropertyRowMapper<>(
						DepartureCorrectionReportBean.class));
			} else if (userPort != null && !userPort.isEmpty()) {
				departureReportList = jdbcTemplate.query(DepartureCorrectionReportQueryUtil.searchDepartureReport(departureReport, userPort), new BeanPropertyRowMapper<>(
						DepartureCorrectionReportBean.class));
			}
			resultBean.setDepartureReportList(departureReportList);
			resultBean.setMessage("success");
			
			try {
				DepartureCorrectionReportBean beanLog = new DepartureCorrectionReportBean();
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
	@SuppressWarnings("deprecation")
	public boolean checkDepartureExist(DepartureCorrectionReportBean departureReport) {
		boolean isDepartureExists = false;
		try {
			Long count = jdbcTemplate.queryForLong(DepartureCorrectionReportQueryUtil.CHECK_DEPARTURE_REPORT, departureReport.getVoyageId(), departureReport.getPortCode(),
					departureReport.getPortSeq());
			if (count > 0) {
				isDepartureExists = true;
			} else {
				Long portCount = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.CHECK_DEPARTURE_REPORT_PORT_SEQ, Long.class, departureReport.getVoyageId(),
						departureReport.getPortSeq());
				if (portCount > 0) {
					isDepartureExists = true;
				}
			}
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return isDepartureExists;
	}

	@Override
	@SuppressWarnings("deprecation")
	public boolean checkArrivalExist(DepartureCorrectionReportBean departureReport) {
		boolean isArrivalExists = true;
		try {
			Long count = jdbcTemplate.queryForLong(DepartureCorrectionReportQueryUtil.CHECK_ARRIVAL_REPORT, departureReport.getVoyageId(), departureReport.getPortCode(),
					departureReport.getPortSeq());
			if (count > 0) {
				isArrivalExists = false;
			}
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return isArrivalExists;
	}

	@Override
	public String getNextPort(String voyageNo, int portSeq) {
		String tempPortSeq = "";
		int nextPortSeq = portSeq + 1;
		try {
			tempPortSeq = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.SELECT_NEXT_PORT, String.class, voyageNo, nextPortSeq);
		} catch (EmptyResultDataAccessException e) {
			tempPortSeq = "";
		}
		return tempPortSeq;
	}

	@Override
	public DepartureCorrectionReportBean getVesselSpeed(String vesselCode) {
		DepartureCorrectionReportBean vesselDepartureReport = new DepartureCorrectionReportBean();
		try {
			Map<String, Object> vesselDepartureReportMap = jdbcTemplate.queryForMap(DepartureCorrectionReportQueryUtil.SELECT_VESSEL_SPEED_BY_VESSEL_CODE, vesselCode);
			if (vesselDepartureReportMap != null) {
				if (vesselDepartureReportMap.get("vessel_name") != null) {
					vesselDepartureReport.setVesselName(vesselDepartureReportMap.get("vessel_name").toString());
				}
				if (vesselDepartureReportMap.get("vessel_speed") != null) {
					vesselDepartureReport.setSpeed(vesselDepartureReportMap.get("vessel_speed").toString());
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselDepartureReport;
	}

	@Override
	public List<BunkerTypeBean> getbunkerquantity(DepartureCorrectionReportBean departureReport) {

		List<BunkerTypeBean> bunkerRateList = null;
		try {

			bunkerRateList = jdbcTemplate.query(DepartureCorrectionReportQueryUtil.SELECT_BUNKER_ROB_ARRIVAL, new BeanPropertyRowMapper<>(BunkerTypeBean.class),
					departureReport.getVoyageId(), departureReport.getVesselCode(), departureReport.getPortCode(), departureReport.getPortSeq());
			if (bunkerRateList == null || bunkerRateList.size() == 0) {
				bunkerRateList = jdbcTemplate.query(DepartureCorrectionReportQueryUtil.SELECT_BUNKER_TYPE, new BeanPropertyRowMapper<>(BunkerTypeBean.class));
			}

		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}

		return bunkerRateList;
	}

	@Override
	public boolean getCountStatus(DepartureCorrectionReportBean departureReport) {
		boolean countStatus = false;
		try {
			Long loadCount = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.SELECT_LOAD_COUNT, Long.class, departureReport.getVoyageId(),
					departureReport.getPortCode(), departureReport.getPortSeq());

			long dischargeCount = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.SELECT_DISCHARGE_COUNT, Long.class, departureReport.getVoyageId(),
					departureReport.getPortCode(), Integer.parseInt(departureReport.getPortSeq()));
			if (loadCount > 0 || dischargeCount > 0) {
				countStatus = true;
			} else {
				countStatus = false;
			}
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}

		return countStatus;
	}

	@Override
	public List<List<Integer>> getContainerList(DepartureCorrectionReportBean departureReport) {
		String dischargequery = "";
		int maxPortSeq, tempseq = 0;
		int totalload20 = 0, totalload40 = 0, totaldis20 = 0, totaldis40 = 0;
		List<Integer> containersLoadList = new ArrayList<>();
		List<Integer> containersdischrglist = new ArrayList<>();
		List<Integer> conatienrstotalonboard = new ArrayList<>();
		List<List<Integer>> containerslist = new ArrayList<>();
		String query = DepartureCorrectionReportQueryUtil.selectContainerLoading(departureReport);
		try {

			List<Map<String, Object>> resultlist = jdbcTemplate.queryForList(query);
			for (Map<String, Object> row : resultlist) {
				if (row.get("total20") != null) {
					totalload20 = Integer.parseInt(row.get("total20").toString());
				}
				if (row.get("total40") != null) {
					totalload40 = Integer.parseInt(row.get("total40").toString());
				}

				containersLoadList.add(new Integer(totalload20));
				containersLoadList.add(new Integer(totalload40));
			}
			containerslist.add(containersLoadList);

			maxPortSeq = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.SELECT_MAX_PORT_SEQUENCE_BY_VOYAGE, Integer.class, departureReport.getVoyageId());

			String prvVoyagePort = null;
			int prvPortSeq = 0;

			String tempVoyage = null;

			if (Integer.parseInt(departureReport.getPortSeq()) == 1) {

				List<Map<String, Object>> preVoyageMap = jdbcTemplate.queryForList(DepartureCorrectionReportQueryUtil.SELECT_PRE_VOYAGE, departureReport.getVoyageId());
				if (preVoyageMap.size() > 0) {
					for (Map<String, Object> rowsToiterate : preVoyageMap) {
						if (rowsToiterate.get("voyage_id") != null) {
							tempVoyage = rowsToiterate.get("voyage_id").toString();
						}
						if (rowsToiterate.get("portSeq") != null) {
							prvPortSeq = Integer.parseInt(rowsToiterate.get("portSeq").toString());
						}
					}

					prvVoyagePort = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.SELECT_MAX_PORT_PRE_VOYAGE_BY_VOYAGE_PORT, String.class, prvPortSeq, tempVoyage);
					dischargequery = DepartureCorrectionReportQueryUtil.containersdischargeprevvoyage(tempVoyage, prvVoyagePort, prvPortSeq);
					List<Map<String, Object>> resultlist3 = jdbcTemplate.queryForList(dischargequery);
					for (Map<String, Object> row : resultlist3) {
						if (row.get("total20") != null) {
							totaldis20 = Integer.parseInt(row.get("total20").toString());
						}
						if (row.get("total40") != null) {
							totaldis40 = Integer.parseInt(row.get("total40").toString());
						}
						containersdischrglist.add(new Integer(totaldis20));
						containersdischrglist.add(new Integer(totaldis40));
					}

				}
				containerslist.add(containersdischrglist);
			} else {
				if (maxPortSeq == Integer.parseInt(departureReport.getPortSeq())) {

					try {
						List<Map<String, Object>> list = jdbcTemplate.queryForList(DepartureCorrectionReportQueryUtil.SELECT_TEMP_SEQUENCE, departureReport.getVoyageId(),
								departureReport.getPortCode(), departureReport.getPortCode());
						for (Map<String, Object> row : list) {
							if (row.get("port_sequence") != null && !row.get("port_sequence").toString().trim().isEmpty()) {
								tempseq = Integer.parseInt(row.get("port_sequence").toString().trim());
							}
						}
					} catch (EmptyResultDataAccessException ex) {
						tempseq = 0;
					}

					dischargequery = DepartureCorrectionReportQueryUtil.containersdischargeif(departureReport, tempseq);
					List<Map<String, Object>> resultlist1 = jdbcTemplate.queryForList(dischargequery);
					for (Map<String, Object> row : resultlist1) {
						if (row.get("total20") != null) {
							totaldis20 = Integer.parseInt(row.get("total20").toString());
						}
						if (row.get("total40") != null) {
							totaldis40 = Integer.parseInt(row.get("total40").toString());
						}
						containersdischrglist.add(new Integer(totaldis20));
						containersdischrglist.add(new Integer(totaldis40));
					}
					containerslist.add(containersdischrglist);
				} else {
					int k = Integer.parseInt(departureReport.getPortSeq());
					dischargequery = DepartureCorrectionReportQueryUtil.containersdischargeelse(departureReport, k);
					List<Map<String, Object>> resultlist2 = jdbcTemplate.queryForList(dischargequery);
					for (Map<String, Object> row : resultlist2) {
						if (row.get("total20") != null) {
							totaldis20 = Integer.parseInt(row.get("total20").toString());
						}
						if (row.get("total40") != null) {
							totaldis40 = Integer.parseInt(row.get("total40").toString());
						}
					}
					containersdischrglist.add(new Integer(totaldis20));
					containersdischrglist.add(new Integer(totaldis40));
					containerslist.add(containersdischrglist);
				}
			}

			int totalonboard20 = 0, totalonboard40 = 0;
			dischargequery = DepartureCorrectionReportQueryUtil.onBoardQuery(departureReport.getVoyageId(), Integer.parseInt(departureReport.getPortSeq()));
//			System.out.println(dischargequery);
			List<Map<String, Object>> resultlist1 = jdbcTemplate.queryForList(dischargequery);
			for (Map<String, Object> row : resultlist1) {
				if (row.get("total20") != null) {
					totalonboard20 = Integer.parseInt(row.get("total20").toString());
				}
				if (row.get("total40") != null) {
					totalonboard40 = Integer.parseInt(row.get("total40").toString());
				}
				conatienrstotalonboard.add(new Integer(Math.abs(totalonboard20)));
				conatienrstotalonboard.add(new Integer(Math.abs(totalonboard40)));
			}
			containerslist.add(conatienrstotalonboard);

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
		return containerslist;
	}

	@Transactional
	@Override
	public DepartureCorrectionReportResultBean insertVesslDepartureReport(DepartureCorrectionReportBean vesselDepartureReport) {
		DepartureCorrectionReportResultBean resultBean = new DepartureCorrectionReportResultBean();
		String departureId = "";
		departureId = generateVesselDepartureId();
		vesselDepartureReport.setDepartureId(departureId);

		String portStayMins = (vesselDepartureReport.getPortStayMins() == null || String.valueOf(vesselDepartureReport.getPortStayMins()).isEmpty()) ? "0" : String
				.valueOf(vesselDepartureReport.getPortStayMins());
		String portStayhrs = (vesselDepartureReport.getPortStayHours() == null || String.valueOf(vesselDepartureReport.getPortStayHours()).isEmpty()) ? "0" : String
				.valueOf(vesselDepartureReport.getPortStayHours());

		if (Integer.parseInt(portStayhrs) > 0 && Integer.parseInt(portStayhrs) < 9) {
			portStayhrs = "0" + portStayhrs;
		}
		if (Integer.parseInt(portStayMins) > 0 && Integer.parseInt(portStayMins) < 9) {
			portStayMins = "0" + portStayMins;
		}
		try {
			Map<String, Object> vesselDepartureReportMap = new HashMap<>();
			vesselDepartureReportMap.put("departureId", departureId);
			vesselDepartureReportMap.put("departureDate", vesselDepartureReport.getDepartureDate());
			vesselDepartureReportMap.put("portCode", vesselDepartureReport.getPortCode());
			vesselDepartureReportMap.put("voyageId", vesselDepartureReport.getVoyageId());
			vesselDepartureReportMap.put("vesselCode", vesselDepartureReport.getVesselCode());
			vesselDepartureReportMap.put("commencedDischarge", vesselDepartureReport.getCommencedDischarge());
			vesselDepartureReportMap.put("completedDischarge", vesselDepartureReport.getCompletedDischarge());
			vesselDepartureReportMap.put("commencedLoading", vesselDepartureReport.getCommencedLoading());
			vesselDepartureReportMap.put("completedLoading", vesselDepartureReport.getCompletedLoading());
			vesselDepartureReportMap.put("contactedPilotForSail", vesselDepartureReport.getVesselReadyForSail());
			vesselDepartureReportMap.put("pobForSail", vesselDepartureReport.getPobForSailing());
			vesselDepartureReportMap.put("vesselSailed", vesselDepartureReport.getVesselUnberthed());
			vesselDepartureReportMap.put("cosp", vesselDepartureReport.getCosp());
			vesselDepartureReportMap.put("etaNextPort", vesselDepartureReport.getEtaNextPort());
			vesselDepartureReportMap.put("birthingDelay", vesselDepartureReport.getSailingDelay());
			// vesselDepartureReportMap.put("birthingDelayMin",
			// vesselDepartureReport.getSailingDelayMin());
			vesselDepartureReportMap.put("operationalDelay", vesselDepartureReport.getOperationalDelay());
			// vesselDepartureReportMap.put("operationalDelayMin",
			// vesselDepartureReport.getOperationalDelayMin());
			vesselDepartureReportMap.put("nextPort", vesselDepartureReport.getNextport());
			vesselDepartureReportMap.put("remarks", vesselDepartureReport.getRemarks());
			vesselDepartureReportMap.put("createdBy", vesselDepartureReport.getCreatedBy());
			vesselDepartureReportMap.put("portSequence", (int) Double.parseDouble(vesselDepartureReport.getPortSeq()));
			vesselDepartureReportMap.put("draftAft", vesselDepartureReport.getDftAft());
			vesselDepartureReportMap.put("draftFwd", vesselDepartureReport.getDftFwd());
			vesselDepartureReportMap.put("vesselRelatedDelay", vesselDepartureReport.getVesselRelatedDelay());
			// vesselDepartureReportMap.put("vesselRelatedDelayMin",
			// vesselDepartureReport.getVesselRelatedMin());
			vesselDepartureReportMap.put("totalMoves", vesselDepartureReport.getTotalMoves());
			vesselDepartureReportMap.put("netProductivity", vesselDepartureReport.getNetProductvity());
			vesselDepartureReportMap.put("totalHrsMins", vesselDepartureReport.getTotalCraneWrkHrs());
			vesselDepartureReportMap.put("speed", (int) Double.parseDouble(vesselDepartureReport.getSpeed()));
			vesselDepartureReportMap.put("hatchCoverMoves", vesselDepartureReport.getHatchCoverMoves());
			vesselDepartureReportMap.put("totalHatchCoverMoves", vesselDepartureReport.getTotalHatchCoverMoves());
			vesselDepartureReportMap.put("miscCost", Double.valueOf(vesselDepartureReport.getMiscellaneousCost()));
			vesselDepartureReportMap.put("slotLoss", Double.parseDouble(vesselDepartureReport.getSlotLoss()));
			vesselDepartureReportMap.put("gearBox", vesselDepartureReport.getGearBox());
			vesselDepartureReportMap.put("portStay", portStayhrs + "." + portStayMins);
			vesselDepartureReportMap.put("ancellaries", (int) Double.parseDouble(vesselDepartureReport.getAncillaries()));
			vesselDepartureReportMap.put("tug1Hour", vesselDepartureReport.getTug1Hour());
			vesselDepartureReportMap.put("tug1Min", vesselDepartureReport.getTug1Min());
			vesselDepartureReportMap.put("tug2Hour", vesselDepartureReport.getTug2Hour());
			vesselDepartureReportMap.put("tug2Min", vesselDepartureReport.getTug2Min());
			vesselDepartureReportMap.put("tug3Hour", vesselDepartureReport.getTug3Hour());
			vesselDepartureReportMap.put("tug3Min", vesselDepartureReport.getTug3Min());
			vesselDepartureReportMap.put("tug4Hour", vesselDepartureReport.getTug4Hour());
			vesselDepartureReportMap.put("tug4Min", vesselDepartureReport.getTug4Min());
			vesselDepartureReportMap.put("pilotHrs", vesselDepartureReport.getPilotHrs());
			vesselDepartureReportMap.put("moorBoattHrs", vesselDepartureReport.getMoorBoattHrs());
			vesselDepartureReportMap.put("underDeck", vesselDepartureReport.getUnderDeck());
			vesselDepartureReportMap.put("onDeck", vesselDepartureReport.getOnDeck());
			vesselDepartureReportMap.put("numOfBerth", vesselDepartureReport.getNumOfBerth());

			int noOfTugs = 0;
			if ((vesselDepartureReport.getTug1Hour() != null && !vesselDepartureReport.getTug1Hour().isEmpty() && !vesselDepartureReport.getTug1Hour().equals("00"))
					|| (vesselDepartureReport.getTug1Min() != null && !vesselDepartureReport.getTug1Min().isEmpty() && !vesselDepartureReport.getTug1Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselDepartureReport.getTug2Hour() != null && !vesselDepartureReport.getTug2Hour().isEmpty() && !vesselDepartureReport.getTug2Hour().equals("00"))
					|| (vesselDepartureReport.getTug2Min() != null && !vesselDepartureReport.getTug2Min().isEmpty() && !vesselDepartureReport.getTug2Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselDepartureReport.getTug3Hour() != null && !vesselDepartureReport.getTug3Hour().isEmpty() && !vesselDepartureReport.getTug3Hour().equals("00"))
					|| (vesselDepartureReport.getTug3Min() != null && !vesselDepartureReport.getTug3Min().isEmpty() && !vesselDepartureReport.getTug3Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselDepartureReport.getTug4Hour() != null && !vesselDepartureReport.getTug4Hour().isEmpty() && !vesselDepartureReport.getTug4Hour().equals("00"))
					|| (vesselDepartureReport.getTug4Min() != null && !vesselDepartureReport.getTug4Min().isEmpty() && !vesselDepartureReport.getTug4Min().equals("00"))) {
				noOfTugs++;
			}
			vesselDepartureReport.setNoOfTugsForSailing(noOfTugs);
			vesselDepartureReportMap.put("tugsForSail", vesselDepartureReport.getNoOfTugsForSailing());
			String unBerthTime = totalUnBerthingHourMins(vesselDepartureReport);
			vesselDepartureReport.setTugUnBirthTime(unBerthTime);
			vesselDepartureReportMap.put("tugUnBerthTime", unBerthTime);
			String fuelSuppliedDate = vesselDepartureReport.getFuelSuppliedDate();
			if (fuelSuppliedDate != null && fuelSuppliedDate.trim().isEmpty()) {
				fuelSuppliedDate = null;
			}
			vesselDepartureReportMap.put("foConsumpionQty", Double.valueOf(vesselDepartureReport.getFoConsumpionQty()));
			vesselDepartureReportMap.put("goConsumptionQty", Double.valueOf(vesselDepartureReport.getGoConsumptionQty()));
			vesselDepartureReportMap.put("fuelSuppliedDate", fuelSuppliedDate);
			vesselDepartureReportMap.put("foSuppliedQty", Double.valueOf(vesselDepartureReport.getFoSuppliedQty()));
			vesselDepartureReportMap.put("foSuppliedRate", Double.valueOf(vesselDepartureReport.getFoSuppliedRate()));
			vesselDepartureReportMap.put("goSuppliedQty", Double.valueOf(vesselDepartureReport.getGoSuppliedQty()));
			vesselDepartureReportMap.put("goSuppliedRate", Double.valueOf(vesselDepartureReport.getGoSuppliedRate()));
			vesselDepartureReportMap.put("estimatesOverTime", vesselDepartureReport.getEstimateOverTime());
			if (departureId != null) {

				UserLog userLog = userlogDao.userLogForInsert(vesselDepartureReport, "B" + departureId, vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(vesselDepartureReport, userLog, null);

			}

			namedParameterJdbcTemplate.update(DepartureCorrectionReportQueryUtil.INSERT_DEPARTURE_REPORT, vesselDepartureReportMap);

			if (departureId != null) {

				UserLog userLog = userlogDao.userLogForInsert(vesselDepartureReport, departureId, vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(vesselDepartureReport, userLog, null);

			}
			List<BunkerTypeBean> bunkerTypeList = vesselDepartureReport.getBunkerTypeList();
			for (BunkerTypeBean bunkerType : bunkerTypeList) {
				UserLog userLog = userlogDao.userLogForInsert(bunkerType, "B" + departureId + ',' + bunkerType.getBunkerId(), vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselDepartureReport.getDepartureId());

				bunkerType.setDepartureId(departureId);
				Double robArrival = null;
				Double bunkerDeparture = null;
				Double bunkerReceived = null;
				if (bunkerType.getRobArrival() != null && !bunkerType.getRobArrival().isEmpty()) {
					robArrival = Double.valueOf(bunkerType.getRobArrival());
				}
				if (bunkerType.getBunkerDeparture() != null && !bunkerType.getBunkerDeparture().isEmpty()) {
					bunkerDeparture = Double.valueOf(bunkerType.getBunkerDeparture());
				}
				if (bunkerType.getBunkerReceived() != null && !bunkerType.getBunkerReceived().isEmpty()) {
					bunkerReceived = Double.valueOf(bunkerType.getBunkerReceived());
				}

				jdbcTemplate.update(DepartureCorrectionReportQueryUtil.INSERT_DEPARTURE_ROB_DTL, vesselDepartureReport.getDepartureId(), bunkerType.getBunkerId(), robArrival,
						bunkerDeparture, bunkerReceived);

				userLog = userlogDao.userLogForInsert(bunkerType, departureId + ',' + bunkerType.getBunkerId(), vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselDepartureReport.getDepartureId());

			}

			List<DepartureCorrectionCraneBean> craneList = vesselDepartureReport.getCraneList();
			for (DepartureCorrectionCraneBean craneBean : craneList) {
				craneBean.setDepartureId(departureId);
				UserLog userLog = userlogDao.userLogForInsert(craneBean, "B" + departureId, vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(craneBean, userLog, vesselDepartureReport.getDepartureId());

				jdbcTemplate.update(DepartureCorrectionReportQueryUtil.INSERT_DEPARTURE_CRANE_DTL, vesselDepartureReport.getDepartureId(), craneBean.getSlNo(),
						craneBean.getCraneHours(), craneBean.getCraneMins());

				userLog = userlogDao.userLogForInsert(craneBean, departureId, vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(craneBean, userLog, vesselDepartureReport.getDepartureId());

			}
			resultBean.setSuccess(true);
		} catch (Exception ex) {
			resultBean.setSuccess(false);
			ex.printStackTrace();
		}
		return resultBean;
	}

	@Transactional
	@Override
	public DepartureCorrectionReportResultBean insertVesslDepartureReportCrReq(DepartureCorrectionReportBean vesselDepartureReport) {
		DepartureCorrectionReportResultBean resultBean = new DepartureCorrectionReportResultBean();
		Integer crreqid = 0;
		String departureIdCR = "";
		departureIdCR = generateVesselDepartureCRId();
		vesselDepartureReport.setDepartureIdCR(departureIdCR);

		String departureId = vesselDepartureReport.getDepartureId();

		String portStayMins = (vesselDepartureReport.getPortStayMins() == null || String.valueOf(vesselDepartureReport.getPortStayMins()).isEmpty()) ? "0" : String
				.valueOf(vesselDepartureReport.getPortStayMins());
		String portStayhrs = (vesselDepartureReport.getPortStayHours() == null || String.valueOf(vesselDepartureReport.getPortStayHours()).isEmpty()) ? "0" : String
				.valueOf(vesselDepartureReport.getPortStayHours());

		if (Integer.parseInt(portStayhrs) > 0 && Integer.parseInt(portStayhrs) < 9) {
			portStayhrs = "0" + portStayhrs;
		}
		if (Integer.parseInt(portStayMins) > 0 && Integer.parseInt(portStayMins) < 9) {
			portStayMins = "0" + portStayMins;
		}
		try {
			Map<String, Object> vesselDepartureReportMap = new HashMap<>();
			vesselDepartureReportMap.put("departureId", vesselDepartureReport.getDepartureId());

			vesselDepartureReportMap.put("departureIdCR", departureIdCR);
			vesselDepartureReportMap.put("departureDate", vesselDepartureReport.getDepartureDate());
			vesselDepartureReportMap.put("portCode", vesselDepartureReport.getPortCode());
			vesselDepartureReportMap.put("voyageId", vesselDepartureReport.getVoyageId());
			vesselDepartureReportMap.put("vesselCode", vesselDepartureReport.getVesselCode());
			vesselDepartureReportMap.put("commencedDischarge", vesselDepartureReport.getCommencedDischarge());
			vesselDepartureReportMap.put("completedDischarge", vesselDepartureReport.getCompletedDischarge());
			vesselDepartureReportMap.put("commencedLoading", vesselDepartureReport.getCommencedLoading());
			vesselDepartureReportMap.put("completedLoading", vesselDepartureReport.getCompletedLoading());
			vesselDepartureReportMap.put("contactedPilotForSail", vesselDepartureReport.getVesselReadyForSail());
			vesselDepartureReportMap.put("pobForSail", vesselDepartureReport.getPobForSailing());
			vesselDepartureReportMap.put("vesselSailed", vesselDepartureReport.getVesselUnberthed());
			vesselDepartureReportMap.put("cosp", vesselDepartureReport.getCosp());
			vesselDepartureReportMap.put("etaNextPort", vesselDepartureReport.getEtaNextPort());
			vesselDepartureReportMap.put("birthingDelay", vesselDepartureReport.getSailingDelay());
			// vesselDepartureReportMap.put("birthingDelayMin",
			// vesselDepartureReport.getSailingDelayMin());
			vesselDepartureReportMap.put("operationalDelay", vesselDepartureReport.getOperationalDelay());
			// vesselDepartureReportMap.put("operationalDelayMin",
			// vesselDepartureReport.getOperationalDelayMin());
			vesselDepartureReportMap.put("nextPort", vesselDepartureReport.getNextport());
			vesselDepartureReportMap.put("remarks", vesselDepartureReport.getRemarks());
			vesselDepartureReportMap.put("createdBy", vesselDepartureReport.getCreatedBy());
			vesselDepartureReportMap.put("portSequence", (int) Double.parseDouble(vesselDepartureReport.getPortSeq()));
			vesselDepartureReportMap.put("draftAft", vesselDepartureReport.getDftAft());
			vesselDepartureReportMap.put("draftFwd", vesselDepartureReport.getDftFwd());
			vesselDepartureReportMap.put("vesselRelatedDelay", vesselDepartureReport.getVesselRelatedDelay());
			// vesselDepartureReportMap.put("vesselRelatedDelayMin",
			// vesselDepartureReport.getVesselRelatedMin());
			vesselDepartureReportMap.put("totalMoves", vesselDepartureReport.getTotalMoves());
			vesselDepartureReportMap.put("netProductivity", vesselDepartureReport.getNetProductvity());
			vesselDepartureReportMap.put("totalHrsMins", vesselDepartureReport.getTotalCraneWrkHrs());
			vesselDepartureReportMap.put("speed", (int) Double.parseDouble(vesselDepartureReport.getSpeed()));
			vesselDepartureReportMap.put("hatchCoverMoves", vesselDepartureReport.getHatchCoverMoves());
			vesselDepartureReportMap.put("totalHatchCoverMoves", vesselDepartureReport.getTotalHatchCoverMoves());
			vesselDepartureReportMap.put("miscCost", Double.valueOf(vesselDepartureReport.getMiscellaneousCost()));
			vesselDepartureReportMap.put("slotLoss", Double.parseDouble(vesselDepartureReport.getSlotLoss()));
			vesselDepartureReportMap.put("gearBox", vesselDepartureReport.getGearBox());
			vesselDepartureReportMap.put("portStay", portStayhrs + "." + portStayMins);
			vesselDepartureReportMap.put("ancellaries", (int) Double.parseDouble(vesselDepartureReport.getAncillaries()));
			vesselDepartureReportMap.put("tug1Hour", vesselDepartureReport.getTug1Hour());
			vesselDepartureReportMap.put("tug1Min", vesselDepartureReport.getTug1Min());
			vesselDepartureReportMap.put("tug2Hour", vesselDepartureReport.getTug2Hour());
			vesselDepartureReportMap.put("tug2Min", vesselDepartureReport.getTug2Min());
			vesselDepartureReportMap.put("tug3Hour", vesselDepartureReport.getTug3Hour());
			vesselDepartureReportMap.put("tug3Min", vesselDepartureReport.getTug3Min());
			vesselDepartureReportMap.put("tug4Hour", vesselDepartureReport.getTug4Hour());
			vesselDepartureReportMap.put("tug4Min", vesselDepartureReport.getTug4Min());
			vesselDepartureReportMap.put("pilotHrs", vesselDepartureReport.getPilotHrs());
			vesselDepartureReportMap.put("moorBoattHrs", vesselDepartureReport.getMoorBoattHrs());
			vesselDepartureReportMap.put("underDeck", vesselDepartureReport.getUnderDeck());
			vesselDepartureReportMap.put("onDeck", vesselDepartureReport.getOnDeck());
			vesselDepartureReportMap.put("numOfBerth", vesselDepartureReport.getNumOfBerth());

			int noOfTugs = 0;
			if ((vesselDepartureReport.getTug1Hour() != null && !vesselDepartureReport.getTug1Hour().isEmpty() && !vesselDepartureReport.getTug1Hour().equals("00"))
					|| (vesselDepartureReport.getTug1Min() != null && !vesselDepartureReport.getTug1Min().isEmpty() && !vesselDepartureReport.getTug1Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselDepartureReport.getTug2Hour() != null && !vesselDepartureReport.getTug2Hour().isEmpty() && !vesselDepartureReport.getTug2Hour().equals("00"))
					|| (vesselDepartureReport.getTug2Min() != null && !vesselDepartureReport.getTug2Min().isEmpty() && !vesselDepartureReport.getTug2Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselDepartureReport.getTug3Hour() != null && !vesselDepartureReport.getTug3Hour().isEmpty() && !vesselDepartureReport.getTug3Hour().equals("00"))
					|| (vesselDepartureReport.getTug3Min() != null && !vesselDepartureReport.getTug3Min().isEmpty() && !vesselDepartureReport.getTug3Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselDepartureReport.getTug4Hour() != null && !vesselDepartureReport.getTug4Hour().isEmpty() && !vesselDepartureReport.getTug4Hour().equals("00"))
					|| (vesselDepartureReport.getTug4Min() != null && !vesselDepartureReport.getTug4Min().isEmpty() && !vesselDepartureReport.getTug4Min().equals("00"))) {
				noOfTugs++;
			}
			vesselDepartureReport.setNoOfTugsForSailing(noOfTugs);
			vesselDepartureReportMap.put("tugsForSail", vesselDepartureReport.getNoOfTugsForSailing());
			String unBerthTime = totalUnBerthingHourMins(vesselDepartureReport);
			vesselDepartureReport.setTugUnBirthTime(unBerthTime);
			vesselDepartureReportMap.put("tugUnBerthTime", unBerthTime);
			String fuelSuppliedDate = vesselDepartureReport.getFuelSuppliedDate();
			if (fuelSuppliedDate != null && fuelSuppliedDate.trim().isEmpty()) {
				fuelSuppliedDate = null;
			}
			vesselDepartureReportMap.put("foConsumpionQty", Double.valueOf(vesselDepartureReport.getFoConsumpionQty()));
			vesselDepartureReportMap.put("goConsumptionQty", Double.valueOf(vesselDepartureReport.getGoConsumptionQty()));
			vesselDepartureReportMap.put("fuelSuppliedDate", fuelSuppliedDate);
			vesselDepartureReportMap.put("foSuppliedQty", Double.valueOf(vesselDepartureReport.getFoSuppliedQty()));
			vesselDepartureReportMap.put("foSuppliedRate", Double.valueOf(vesselDepartureReport.getFoSuppliedRate()));
			vesselDepartureReportMap.put("goSuppliedQty", Double.valueOf(vesselDepartureReport.getGoSuppliedQty()));
			vesselDepartureReportMap.put("goSuppliedRate", Double.valueOf(vesselDepartureReport.getGoSuppliedRate()));
			vesselDepartureReportMap.put("estimatesOverTime", vesselDepartureReport.getEstimateOverTime());
			if (departureId != null) {

				UserLog userLog = userlogDao.userLogForInsert(vesselDepartureReport, "B" + departureId, vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(vesselDepartureReport, userLog, null);

			}

			namedParameterJdbcTemplate.update(DepartureCorrectionReportQueryUtil.INSERT_DEPARTURE_REPORT_CR_REQ, vesselDepartureReportMap);
			crreqid = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.GET_LAST_ID, Integer.class);
			resultBean.setCrreqid(crreqid);
			if (departureId != null) {

				UserLog userLog = userlogDao.userLogForInsert(vesselDepartureReport, departureId, vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(vesselDepartureReport, userLog, null);

			}
			List<BunkerTypeBean> bunkerTypeList = vesselDepartureReport.getBunkerTypeList();
			for (BunkerTypeBean bunkerType : bunkerTypeList) {
				UserLog userLog = userlogDao.userLogForInsert(bunkerType, "B" + departureId + ',' + bunkerType.getBunkerId(), vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselDepartureReport.getDepartureId());

				bunkerType.setDepartureId(departureId);
				Double robArrival = null;
				Double bunkerDeparture = null;
				Double bunkerReceived = null;
				if (bunkerType.getRobArrival() != null && !bunkerType.getRobArrival().isEmpty()) {
					robArrival = Double.valueOf(bunkerType.getRobArrival());
				}
				if (bunkerType.getBunkerDeparture() != null && !bunkerType.getBunkerDeparture().isEmpty()) {
					bunkerDeparture = Double.valueOf(bunkerType.getBunkerDeparture());
				}
				if (bunkerType.getBunkerReceived() != null && !bunkerType.getBunkerReceived().isEmpty()) {
					bunkerReceived = Double.valueOf(bunkerType.getBunkerReceived());
				}

				jdbcTemplate.update(DepartureCorrectionReportQueryUtil.INSERT_DEPARTURE_ROB_DTL_CR_REQ, crreqid, vesselDepartureReport.getDepartureIdCR(), bunkerType.getBunkerId(),
						robArrival, bunkerDeparture, bunkerReceived);

				userLog = userlogDao.userLogForInsert(bunkerType, departureId + ',' + bunkerType.getBunkerId(), vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselDepartureReport.getDepartureId());

			}

			List<DepartureCorrectionCraneBean> craneList = vesselDepartureReport.getCraneList();
			for (DepartureCorrectionCraneBean craneBean : craneList) {
				craneBean.setDepartureId(departureId);
				UserLog userLog = userlogDao.userLogForInsert(craneBean, "B" + departureId, vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(craneBean, userLog, vesselDepartureReport.getDepartureId());

				jdbcTemplate.update(DepartureCorrectionReportQueryUtil.INSERT_DEPARTURE_CRANE_DTL_CR_REQ, crreqid, vesselDepartureReport.getDepartureIdCR(), craneBean.getSlNo(),
						craneBean.getCraneHours(), craneBean.getCraneMins());

				userLog = userlogDao.userLogForInsert(craneBean, departureId, vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(craneBean, userLog, vesselDepartureReport.getDepartureId());

			}

			resultBean.setSuccess(true);
		} catch (Exception ex) {
			resultBean.setSuccess(false);
			ex.printStackTrace();
		}
		return resultBean;
	}

	private String generateVesselDepartureId() {
		String departureId = "";
		try {
			departureId = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.GENERATE_VESSEL_DEPARTURE_ID, String.class);
		} catch (Exception ex) {
			throw ex;
		}
		return departureId;
	}

	private String generateVesselDepartureCRId() {
		String departureId = "";
		try {
			departureId = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.GENERATE_VESSEL_DEPARTURE_CR_ID, String.class);
		} catch (Exception ex) {
			throw ex;
		}
		return departureId;
	}

	@Override
	public DepartureCorrectionReportBean getVesselDepartureReport(String vesselDepartureId) {
		DepartureCorrectionReportBean departureReport = null;
		try {
			departureReport = editVesselDepartureReportHeader(vesselDepartureId);

			if (departureReport.getTug1Hour() != null) {
				departureReport.setTug1(departureReport.getTug1Hour());
			} else {
				departureReport.setTug1("00");
			}
			if (departureReport.getTug1Min() != null) {
				departureReport.setTug1(departureReport.getTug1() + ":" + departureReport.getTug1Min());
			} else {
				departureReport.setTug1(departureReport.getTug1() + ":00");
			}
			if (departureReport.getTug2Hour() != null) {
				departureReport.setTug2(departureReport.getTug2Hour());
			} else {
				departureReport.setTug2("00");
			}
			if (departureReport.getTug2Min() != null) {
				departureReport.setTug2(departureReport.getTug2() + ":" + departureReport.getTug2Min());
			} else {
				departureReport.setTug2(departureReport.getTug2() + ":00");
			}
			if (departureReport.getTug3Hour() != null) {
				departureReport.setTug3(departureReport.getTug3Hour());
			} else {
				departureReport.setTug3("00");
			}
			if (departureReport.getTug3Min() != null) {
				departureReport.setTug3(departureReport.getTug3() + ":" + departureReport.getTug3Min());
			} else {
				departureReport.setTug3(departureReport.getTug3() + ":00");
			}
			if (departureReport.getTug4Hour() != null) {
				departureReport.setTug4(departureReport.getTug4Hour());
			} else {
				departureReport.setTug4("00");
			}
			if (departureReport.getTug4Min() != null) {
				departureReport.setTug4(departureReport.getTug4() + ":" + departureReport.getTug4Min());
			} else {
				departureReport.setTug4(departureReport.getTug4() + ":00");
			}
			List<DepartureCorrectionCraneBean> craneList = getCraneList(vesselDepartureId);
			departureReport.setUsedCranes(craneList.size());
			departureReport.setCraneList(craneList);
			List<BunkerTypeBean> bunkerTypeList = getBunkerTypeList(vesselDepartureId);
			departureReport.setBunkerTypeList(bunkerTypeList);
		} catch (Exception ex) {
			ex.printStackTrace();
			throw ex;
		}
		return departureReport;
	}

	@SuppressWarnings("deprecation")
	private DepartureCorrectionReportBean editVesselDepartureReportHeader(String vesselDepartureId) {
		DepartureCorrectionReportBean departureReport = null;
		List<DepartureCorrectionReportBean> correctionList = new ArrayList<>();
		try {
			String departure ="";
			departure = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.GET_departure_id,  new Object[] { vesselDepartureId },String.class);

			departureReport = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.SELECT_VESSEL_DEPARTURE_BY_DEPARTURE_ID, new BeanPropertyRowMapper<>(
					DepartureCorrectionReportBean.class), departure);
			correctionList = jdbcTemplate.query(DepartureCorrectionReportQueryUtil.SELECT_VESSEL_DEPARTURE_BY_DEPARTURE_ID_CR, new BeanPropertyRowMapper<>(
					DepartureCorrectionReportBean.class), vesselDepartureId);
			departureReport.setCorrectionList(correctionList);
			int goApprovedcount = jdbcTemplate.queryForInt(DepartureCorrectionReportQueryUtil.SELECT_BUNKER_GO_COUNT, departureReport.getVoyageId());
			int foApprovedcount = jdbcTemplate.queryForInt(DepartureCorrectionReportQueryUtil.SELECT_BUNKER_FO_COUNT, departureReport.getVoyageId());
			if (goApprovedcount > 0) {
				departureReport.setGoStatus("A");
			}
			if (foApprovedcount > 0) {
				departureReport.setFoStatus("A");
			}
			departureReport.setPort(departureReport.getPortSeq().trim() + " - " + departureReport.getPort());
		} catch (Exception e) {
			throw e;
		}
		return departureReport;
	}

	private List<BunkerTypeBean> getBunkerTypeList(String vesselDepartureId) {
		List<BunkerTypeBean> bunkerTypeList = new ArrayList<>();
		try {
			bunkerTypeList = jdbcTemplate.query(DepartureCorrectionReportQueryUtil.SELECT_BUNKER_TYPE_BY_DEPARTURE_ID, new BeanPropertyRowMapper<>(BunkerTypeBean.class),
					vesselDepartureId);
		} catch (Exception e) {
			throw e;
		}
		return bunkerTypeList;
	}

	private List<DepartureCorrectionCraneBean> getCraneList(String vesselDepartureId) {
		List<DepartureCorrectionCraneBean> craneList = null;
		try {
			craneList = jdbcTemplate.query(DepartureCorrectionReportQueryUtil.SELECT_DEPARTURE_TOTAL_CRANES, new BeanPropertyRowMapper<>(DepartureCorrectionCraneBean.class), vesselDepartureId);
		} catch (Exception e) {
			throw e;
		}
		return craneList;
	}

	@Override
	public DepartureCorrectionReportResultBean deleteVesselDeparture(String departureId, String userId) {
		DepartureCorrectionReportResultBean vesselDepartureReport = new DepartureCorrectionReportResultBean();
		try {
			DepartureCorrectionReportBean oldDepartureReport = editVesselDepartureReportHeader(departureId);

			List<DepartureCorrectionCraneBean> oldCraneList = getCraneList(departureId);

			List<BunkerTypeBean> oldBunkerTypeList = getBunkerTypeList(departureId);

			jdbcTemplate.update(DepartureCorrectionReportQueryUtil.DELETE_VESSEL_ROB_BUNKER, departureId);

			jdbcTemplate.update(DepartureCorrectionReportQueryUtil.DELETE_VESSEL_CRANES, departureId);

			jdbcTemplate.update(DepartureCorrectionReportQueryUtil.DELETE_VESSEL_DEPARTURE, departureId);

			if (departureId != null) {
				UserLog userLog = userlogDao.userLogForDelete(oldDepartureReport, departureId, userId);
				auditLogDao.auditLogForDelete(oldDepartureReport, userLog, null);
			}

			for (BunkerTypeBean bunkerType : oldBunkerTypeList) {
				bunkerType.setDepartureId(departureId);
				UserLog userLog = userlogDao.userLogForDelete(bunkerType, departureId + ',' + bunkerType.getBunkerId(), userId);
				auditLogDao.auditLogForDelete(bunkerType, userLog, departureId);
			}

			for (DepartureCorrectionCraneBean craneBean : oldCraneList) {
				craneBean.setDepartureId(departureId);
				UserLog userLog = userlogDao.userLogForDelete(craneBean, departureId, userId);
				auditLogDao.auditLogForDelete(craneBean, userLog, departureId);
			}
			vesselDepartureReport.setSuccess(true);
		} catch (Exception ex) {
			vesselDepartureReport.setSuccess(false);
			ex.printStackTrace();
		}
		return vesselDepartureReport;
	}

	@Transactional
	@Override
	public DepartureCorrectionReportResultBean updateVesslDepartureReport(DepartureCorrectionReportBean vesselDepartureReport) {
		DepartureCorrectionReportResultBean resultBean = new DepartureCorrectionReportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String test = "";
		try {

			DepartureCorrectionReportBean oldDepartureReport = editVesselDepartureReportHeader(vesselDepartureReport.getDepartureId());

			String portStayhrs = (vesselDepartureReport.getPortStayHours() == null || String.valueOf(vesselDepartureReport.getPortStayHours()).isEmpty()) ? "0" : String
					.valueOf(vesselDepartureReport.getPortStayHours());
			String portStayMins = (vesselDepartureReport.getPortStayMins() == null || String.valueOf(vesselDepartureReport.getPortStayMins()).isEmpty()) ? "0" : String
					.valueOf(vesselDepartureReport.getPortStayMins());

			if (Integer.parseInt(portStayMins) > 0 && Integer.parseInt(portStayMins) < 9) {
				portStayMins = "0" + portStayMins;
			}
			if (Integer.parseInt(portStayhrs) > 0 && Integer.parseInt(portStayhrs) < 9) {
				portStayhrs = "0" + portStayhrs;
			}

			Map<String, Object> vesselDepartureReportMap = new HashMap<>();
			vesselDepartureReportMap.put("departureId", vesselDepartureReport.getDepartureId());
			vesselDepartureReportMap.put("departureDate", vesselDepartureReport.getDepartureDate());
			vesselDepartureReportMap.put("portCode", vesselDepartureReport.getPortCode());
			vesselDepartureReportMap.put("voyageId", vesselDepartureReport.getVoyageId());
			vesselDepartureReportMap.put("vesselCode", vesselDepartureReport.getVesselCode());
			vesselDepartureReportMap.put("commencedDischarge", vesselDepartureReport.getCommencedDischarge());
			vesselDepartureReportMap.put("completedDischarge", vesselDepartureReport.getCompletedDischarge());
			vesselDepartureReportMap.put("commencedLoading", vesselDepartureReport.getCommencedLoading());
			vesselDepartureReportMap.put("completedLoading", vesselDepartureReport.getCompletedLoading());
			vesselDepartureReportMap.put("contactedPilotForSail", vesselDepartureReport.getVesselReadyForSail());
			vesselDepartureReportMap.put("pobForSailing", vesselDepartureReport.getPobForSailing());
			vesselDepartureReportMap.put("vesselSailed", vesselDepartureReport.getVesselUnberthed());
			vesselDepartureReportMap.put("cosp", vesselDepartureReport.getCosp());
			vesselDepartureReportMap.put("etaNextPort", vesselDepartureReport.getEtaNextPort());
			vesselDepartureReportMap.put("berthingDelay", vesselDepartureReport.getSailingDelay());
			// vesselDepartureReportMap.put("berthingDelayMin",
			// vesselDepartureReport.getSailingDelayMin());
			vesselDepartureReportMap.put("operationalDelay", vesselDepartureReport.getOperationalDelay());
			// vesselDepartureReportMap.put("operationalDelayMin",
			// vesselDepartureReport.getOperationalDelayMin());
			vesselDepartureReportMap.put("nextPort", vesselDepartureReport.getNextport());
			vesselDepartureReportMap.put("remarks", vesselDepartureReport.getRemarks());
			vesselDepartureReportMap.put("modifiedBy", vesselDepartureReport.getCreatedBy());
			// vesselDepartureReportMap.put("portSequence",
			// Integer.parseInt(vesselDepartureReport.getPortSeq()));
			vesselDepartureReportMap.put("draftAft", vesselDepartureReport.getDftAft());
			vesselDepartureReportMap.put("draftFwd", vesselDepartureReport.getDftFwd());
			vesselDepartureReportMap.put("vesselRelatedDelay", vesselDepartureReport.getVesselRelatedDelay());
			// vesselDepartureReportMap.put("vesselRelatedDelayMin",
			// vesselDepartureReport.getVesselRelatedMin());
			vesselDepartureReportMap.put("totalMoves", vesselDepartureReport.getTotalMoves());
			vesselDepartureReportMap.put("netProductivity", vesselDepartureReport.getNetProductvity());
			vesselDepartureReportMap.put("totalHrsMins", vesselDepartureReport.getTotalCraneWrkHrs());
			vesselDepartureReportMap.put("speed", Integer.parseInt(vesselDepartureReport.getSpeed()));
			vesselDepartureReportMap.put("hatchCoverMoves", vesselDepartureReport.getHatchCoverMoves());
			vesselDepartureReportMap.put("totalHatchCoverMoves", vesselDepartureReport.getTotalHatchCoverMoves());
			vesselDepartureReportMap.put("miscCost", Double.valueOf(vesselDepartureReport.getMiscellaneousCost()));
			vesselDepartureReportMap.put("slotLoss", Double.valueOf(vesselDepartureReport.getSlotLoss()));
			vesselDepartureReportMap.put("gearBox", vesselDepartureReport.getGearBox());
			vesselDepartureReportMap.put("portstay", portStayhrs + "." + portStayMins);
			vesselDepartureReportMap.put("ancellaries", Integer.parseInt(vesselDepartureReport.getAncillaries()));
			vesselDepartureReportMap.put("tug1Hour", vesselDepartureReport.getTug1Hour());
			vesselDepartureReportMap.put("tug1Min", vesselDepartureReport.getTug1Min());
			vesselDepartureReportMap.put("tug2Hour", vesselDepartureReport.getTug2Hour());
			vesselDepartureReportMap.put("tug2Min", vesselDepartureReport.getTug2Min());
			vesselDepartureReportMap.put("tug3Hour", vesselDepartureReport.getTug3Hour());
			vesselDepartureReportMap.put("tug3Min", vesselDepartureReport.getTug3Min());
			vesselDepartureReportMap.put("tug4Hour", vesselDepartureReport.getTug4Hour());
			vesselDepartureReportMap.put("tug4Min", vesselDepartureReport.getTug4Min());
			vesselDepartureReportMap.put("pilotHrs", vesselDepartureReport.getPilotHrs());
			vesselDepartureReportMap.put("moorBoattHrs", vesselDepartureReport.getMoorBoattHrs());
			vesselDepartureReportMap.put("onDeck", vesselDepartureReport.getOnDeck());
			vesselDepartureReportMap.put("underDeck", vesselDepartureReport.getUnderDeck());
			vesselDepartureReportMap.put("numOfBerth", vesselDepartureReport.getNumOfBerth());

			int noOfTugs = 0;
			if ((vesselDepartureReport.getTug1Hour() != null && !vesselDepartureReport.getTug1Hour().isEmpty() && !vesselDepartureReport.getTug1Hour().equals("00"))
					|| (vesselDepartureReport.getTug1Min() != null && !vesselDepartureReport.getTug1Min().isEmpty() && !vesselDepartureReport.getTug1Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselDepartureReport.getTug2Hour() != null && !vesselDepartureReport.getTug2Hour().isEmpty() && !vesselDepartureReport.getTug2Hour().equals("00"))
					|| (vesselDepartureReport.getTug2Min() != null && !vesselDepartureReport.getTug2Min().isEmpty() && !vesselDepartureReport.getTug2Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselDepartureReport.getTug3Hour() != null && !vesselDepartureReport.getTug3Hour().isEmpty() && !vesselDepartureReport.getTug3Hour().equals("00"))
					|| (vesselDepartureReport.getTug3Min() != null && !vesselDepartureReport.getTug3Min().isEmpty() && !vesselDepartureReport.getTug3Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselDepartureReport.getTug4Hour() != null && !vesselDepartureReport.getTug4Hour().isEmpty() && !vesselDepartureReport.getTug4Hour().equals("00"))
					|| (vesselDepartureReport.getTug4Min() != null && !vesselDepartureReport.getTug4Min().isEmpty() && !vesselDepartureReport.getTug4Min().equals("00"))) {
				noOfTugs++;
			}
			vesselDepartureReport.setNoOfTugsForSailing(noOfTugs);
			vesselDepartureReportMap.put("tugsForSail", vesselDepartureReport.getNoOfTugsForSailing());
			String unBerthTime = totalUnBerthingHourMins(vesselDepartureReport);
			vesselDepartureReportMap.put("tugUnBerthTime", unBerthTime);
			String fuelSuppliedDate = vesselDepartureReport.getFuelSuppliedDate();
			if (fuelSuppliedDate != null && fuelSuppliedDate.trim().isEmpty()) {
				fuelSuppliedDate = null;
			}
			vesselDepartureReportMap.put("foConsumpionQty", Double.valueOf(vesselDepartureReport.getFoConsumpionQty()));
			vesselDepartureReportMap.put("goConsumptionQty", Double.valueOf(vesselDepartureReport.getGoConsumptionQty()));
			vesselDepartureReportMap.put("fuelSuppliedDate", fuelSuppliedDate);
			vesselDepartureReportMap.put("foSuppliedQty", Double.valueOf(vesselDepartureReport.getFoSuppliedQty()));
			vesselDepartureReportMap.put("foSuppliedRate", Double.valueOf(vesselDepartureReport.getFoSuppliedRate()));
			vesselDepartureReportMap.put("goSuppliedQty", Double.valueOf(vesselDepartureReport.getGoSuppliedQty()));
			vesselDepartureReportMap.put("goSuppliedRate", Double.valueOf(vesselDepartureReport.getGoSuppliedRate()));
			vesselDepartureReportMap.put("estimatesOverTime", vesselDepartureReport.getEstimateOverTime());
			namedParameterJdbcTemplate.update(DepartureCorrectionReportQueryUtil.UPDATE_VESSEL_DEPARTURE_REPORT, vesselDepartureReportMap);

			if (vesselDepartureReport.getDepartureId() != null) {
				UserLog userLog = userlogDao.userLogForUpdate(oldDepartureReport, vesselDepartureReport, vesselDepartureReport.getDepartureId(),
						vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForUpdate(oldDepartureReport, vesselDepartureReport, userLog, null);
				test = userLog.getLogDescription();
			}
			String email = "test";
			String userid = userDetails.getUserId();
			String email_id = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.mail, new Object[] { userid }, String.class);
			String voyag = vesselDepartureReport.getVoyageId();
			String port = vesselDepartureReport.getPort();
			String b = port.replaceAll("\\s", "");
			String voyage = "Voyage:" + " " + voyag + " " + "and" + " " + "Port Sequence:" + b;
			String header = "-" + " " + voyag + " " + "-" + " " + b;
			String[] c = port.split("-");
			String seq = c[0];
			String preVoy = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.logdescription, new Object[] {}, String.class);
			int count1 = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.count, Integer.class, voyag, seq, seq);
			if (count1 > 0) {
				// ActualVoyageDAOImpl.mailNotify1(voyage, test, header,
				// email_id, "Departure Report");
			}

			List<BunkerTypeBean> oldBunkerTypeList = getBunkerTypeList(vesselDepartureReport.getDepartureId());
			jdbcTemplate.update(DepartureCorrectionReportQueryUtil.DELETE_VESSEL_ROB_BUNKER, vesselDepartureReport.getDepartureId());

			for (BunkerTypeBean bunkerType : oldBunkerTypeList) {
				bunkerType.setDepartureId(vesselDepartureReport.getDepartureId());
				UserLog userLog = userlogDao.userLogForDelete(bunkerType, vesselDepartureReport.getDepartureId() + ',' + bunkerType.getBunkerId(),
						vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForDelete(bunkerType, userLog, vesselDepartureReport.getDepartureId());
			}

			List<BunkerTypeBean> bunkerTypeList = vesselDepartureReport.getBunkerTypeList();
			for (BunkerTypeBean bunkerType : bunkerTypeList) {
				Double robArrival = null;
				Double bunkerDeparture = null;
				Double bunkerReceived = null;
				if (bunkerType.getRobArrival() != null && !bunkerType.getRobArrival().isEmpty()) {
					robArrival = Double.valueOf(bunkerType.getRobArrival());
				}
				if (bunkerType.getBunkerDeparture() != null && !bunkerType.getBunkerDeparture().isEmpty()) {
					bunkerDeparture = Double.valueOf(bunkerType.getBunkerDeparture());
				}
				if (bunkerType.getBunkerReceived() != null && !bunkerType.getBunkerReceived().isEmpty()) {
					bunkerReceived = Double.valueOf(bunkerType.getBunkerReceived());
				}
				bunkerType.setDepartureId(vesselDepartureReport.getDepartureId());
				jdbcTemplate.update(DepartureCorrectionReportQueryUtil.INSERT_DEPARTURE_ROB_DTL, vesselDepartureReport.getDepartureId(), bunkerType.getBunkerId(), robArrival,
						bunkerDeparture, bunkerReceived);

				UserLog userLog = userlogDao.userLogForInsert(bunkerType, vesselDepartureReport.getDepartureId() + ',' + bunkerType.getBunkerId(),
						vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselDepartureReport.getDepartureId());
			}

			List<DepartureCorrectionCraneBean> oldCraneList = getCraneList(vesselDepartureReport.getDepartureId());

			jdbcTemplate.update(DepartureCorrectionReportQueryUtil.DELETE_VESSEL_CRANES, vesselDepartureReport.getDepartureId());

			for (DepartureCorrectionCraneBean craneBean : oldCraneList) {
				craneBean.setDepartureId(vesselDepartureReport.getDepartureId());
				UserLog userLog = userlogDao.userLogForDelete(craneBean, vesselDepartureReport.getDepartureId(), vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForDelete(craneBean, userLog, vesselDepartureReport.getDepartureId());
			}

			List<DepartureCorrectionCraneBean> craneList = vesselDepartureReport.getCraneList();
			for (DepartureCorrectionCraneBean craneBean : craneList) {
				craneBean.setDepartureId(vesselDepartureReport.getDepartureId());
				jdbcTemplate.update(DepartureCorrectionReportQueryUtil.INSERT_DEPARTURE_CRANE_DTL, vesselDepartureReport.getDepartureId(), craneBean.getSlNo(),
						craneBean.getCraneHours(), craneBean.getCraneMins());

				UserLog userLog = userlogDao.userLogForInsert(craneBean, vesselDepartureReport.getDepartureId(), vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(craneBean, userLog, vesselDepartureReport.getDepartureId());
			}
			resultBean.setSuccess(true);
		} catch (Exception ex) {
			resultBean.setSuccess(false);
			ex.printStackTrace();
		}
		return resultBean;
	}

	/*
	 * public ArrayList getbunkerquantity(VesselDepartureReportBean
	 * vesselDepartureReport) throws SQLException {
	 * 
	 * ResultSet rs = null; ArrayList bunkerqunatitylist = new ArrayList();
	 * boolean flag = false; try { PreparedStatement ps =
	 * connection.prepareStatement(bunkerROBArrival); ps.setString(1,
	 * departureReportHdr.getVoyage()); ps.setString(2,
	 * departureReportHdr.getVesselcode()); ps.setString(3,
	 * departureReportHdr.getPortCode()); ps.setInt(4,
	 * departureReportHdr.getPortseq()); rs = ps.executeQuery();
	 * 
	 * while (rs.next()) {
	 * 
	 * DepartureReport departureReport = new DepartureReport();
	 * departureReport.setRobstatus("yes");
	 * departureReport.setBunker_id(rs.getString(1));
	 * departureReport.setBunker_name(rs.getString(2));
	 * departureReport.setRobarrival(rs.getDouble(3));
	 * bunkerqunatitylist.add(departureReport); flag = true;
	 * 
	 * } if (flag == false) { PreparedStatement ps1 =
	 * connection1.prepareStatement(bunkertype); rs = ps1.executeQuery(); while
	 * (rs.next()) { DepartureReport departureReport = new DepartureReport();
	 * departureReport.setRobstatus("no");
	 * 
	 * departureReport.setBunker_id(rs.getString(1));
	 * departureReport.setBunker_name(rs.getString(2));
	 * bunkerqunatitylist.add(departureReport); } }
	 * 
	 * } catch (SQLException sql) { throw sql; }
	 * 
	 * return bunkerqunatitylist; }
	 */
	@Override
	public String checkarrivaldtlisthere(DepartureCorrectionReportBean vesselDepartureReport) {
		String alertMsg = "";
		try {
			boolean flag = false;
			String vesselCode = "";
			try {
				vesselCode = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.getVessel, String.class, vesselDepartureReport.getVesselCode());
				if (vesselCode == null) {
					flag = false;
				} else {
					flag = true;
				}
			} catch (EmptyResultDataAccessException ex) {
				flag = false;
			}

			if (flag == false) {
				alertMsg = "The vessel name " + vesselDepartureReport.getVesselCode() + " is not available. " + "Excel file cannot be uploaded";
			}
			vesselDepartureReport.setVesselCode(vesselCode);
			if (flag) {
				int voyageExists = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.getVoyageCode, Integer.class, vesselDepartureReport.getVoyageId().trim());
				if (voyageExists > 0) {
					flag = true;
				} else {
					flag = false;
					alertMsg = "The voyage code " + vesselDepartureReport.getVoyageId() + " is not available. " + "Excel file cannot be uploaded";
				}
			}

			if (flag) {

				int polCount = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.checkPolPod, Integer.class, vesselDepartureReport.getVoyageId().trim(),
						vesselDepartureReport.getPortCode().trim());
				if (polCount > 0) {
					flag = true;

				} else {
					flag = false;
					alertMsg = "The port " + vesselDepartureReport.getPortCode() + " is not available for the voyage " + vesselDepartureReport.getVoyageId() + ". "
							+ "Excel file cannot be uploaded";
				}

			}
			if (flag) {
				int polSeqCount = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.checkPolseq, Integer.class, vesselDepartureReport.getVoyageId().trim(),
						vesselDepartureReport.getPortCode().trim(), Integer.parseInt(vesselDepartureReport.getPortSeq().trim()));
				if (polSeqCount > 0) {
					flag = true;

				} else {
					flag = false;
					alertMsg = "The Sequence " + vesselDepartureReport.getPortSeq() + " is not available for the Port " + vesselDepartureReport.getPortCode() + ". "
							+ "Excel file cannot be uploaded";
				}

			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return alertMsg;

	}

	@Override
	public boolean isthereinArrival(DepartureCorrectionReportBean vesselDepartureReport) {
		int arrivalcount = 0;
		boolean isthereinarrival = false;
		try {
			int portSeq = 0;
			if (vesselDepartureReport.getPortSeq() != null && !vesselDepartureReport.getPortSeq().isEmpty()) {
				portSeq = Integer.parseInt(vesselDepartureReport.getPortSeq().trim());
			}
			arrivalcount = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.arrivalisthere, Integer.class, vesselDepartureReport.getVoyageId().trim(),
					vesselDepartureReport.getPortCode().trim(), portSeq + "");
			if (arrivalcount == 0) {
				isthereinarrival = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isthereinarrival;
	}

	@Override
	public boolean getcheckrecordexists(DepartureCorrectionReportBean vesselDepartureReport) {
		boolean alreadyexist = true;
		try {
			int arrivalcount = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.alreadyexists, Integer.class, vesselDepartureReport.getVoyageId(),
					vesselDepartureReport.getPortCode(), vesselDepartureReport.getPortSeq());
			if (arrivalcount == 0) {
				alreadyexist = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alreadyexist;
	}

	private String totalUnBerthingHourMins(DepartureCorrectionReportBean vesselDepartureReport) {
		String totalTime = "";
		int totalTugBerthingHours = 0;
		int totalTugBerthingMins = 0;
		if (vesselDepartureReport.getTug1Min() != null && !vesselDepartureReport.getTug1Min().isEmpty()) {
			int min = Integer.parseInt(vesselDepartureReport.getTug1Min());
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
		if (vesselDepartureReport.getTug1Hour() != null && !vesselDepartureReport.getTug1Hour().isEmpty()) {
			int hour = Integer.parseInt(vesselDepartureReport.getTug1Hour());
			totalTugBerthingHours = totalTugBerthingHours + hour;
		}
		if (vesselDepartureReport.getTug2Min() != null && !vesselDepartureReport.getTug2Min().isEmpty()) {
			int min = Integer.parseInt(vesselDepartureReport.getTug2Min());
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
		if (vesselDepartureReport.getTug2Hour() != null && !vesselDepartureReport.getTug2Hour().isEmpty()) {
			int hour = Integer.parseInt(vesselDepartureReport.getTug2Hour());
			totalTugBerthingHours = totalTugBerthingHours + hour;
		}
		if (vesselDepartureReport.getTug3Min() != null && !vesselDepartureReport.getTug3Min().isEmpty()) {
			int min = Integer.parseInt(vesselDepartureReport.getTug3Min());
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
		if (vesselDepartureReport.getTug3Hour() != null && !vesselDepartureReport.getTug3Hour().isEmpty()) {
			int hour = Integer.parseInt(vesselDepartureReport.getTug3Hour());
			totalTugBerthingHours = totalTugBerthingHours + hour;
		}
		if (vesselDepartureReport.getTug4Min() != null && !vesselDepartureReport.getTug4Min().isEmpty()) {
			int min = Integer.parseInt(vesselDepartureReport.getTug4Min());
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
		if (vesselDepartureReport.getTug4Hour() != null && !vesselDepartureReport.getTug4Hour().isEmpty()) {
			int hour = Integer.parseInt(vesselDepartureReport.getTug4Hour());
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
	public double getArrivalRobQuantity(DepartureCorrectionReportBean vesselDepartureReport) {
		double robQuantity = 0;
		try {
			robQuantity = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.GET_ROB_QUANTITY, Double.class, vesselDepartureReport.getVoyageId(),
					vesselDepartureReport.getPortSeq());
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return robQuantity;
	}

	@Override
	public DepartureCorrectionReportBean getVesselDepartureReportFromSPCA(DepartureCorrectionReportBean departureReport1) {
		DepartureCorrectionReportBean departureReport = new DepartureCorrectionReportBean();
		try {
			String voyageNo = "";
			if (departureReport1.getVoyageId() != null && !departureReport1.getVesselCode().trim().isEmpty()) {
				String voyageArr[] = departureReport1.getVoyageId().split("-");
				voyageNo = voyageArr[1];
			}
			System.out.println(departureReport1.getVesselCode() + " " + departureReport1.getVoyageId() + "=" + departureReport1.getPortCode());

			departureReport = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.GET_DEPATURE_FROM_SPCA, new Object[] { departureReport1.getVesselCode(), voyageNo,
					voyageNo, departureReport1.getPortCode() }, new BeanPropertyRowMapper<>(DepartureCorrectionReportBean.class));

		} catch (EmptyResultDataAccessException e) {

		}

		catch (Exception e) {
			throw e;
		}
		return departureReport;
	}

	@Override
	public String checkEstimateApproved(String arrivalId) {
		String alertMsg = null;
		try {
			String checkEstimateApproved = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.checkEstimateApproved, String.class, arrivalId);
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
	public DepartureCorrectionReportResultBean checkArrival(DepartureCorrectionReportBean bean) {
		DepartureCorrectionReportResultBean resultBean = new DepartureCorrectionReportResultBean();
		resultBean.setSuccess(false);
		try {
			String port = bean.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				bean.setPortCode(portValues[1]);
				bean.setPortSeq(portValues[0]);
			}
			resultBean.setSuccess(jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.CHECK_ARR_DT, Boolean.class, bean.getDepartureDate(), bean.getVoyageId(),
					bean.getPortCode(), bean.getPortSeq()));
		} catch (EmptyResultDataAccessException ex) {
			resultBean.setSuccess(false);
		}
		return resultBean;
	}

	@Override
	public DepartureCorrectionReportResultBean sendMail(DepartureCorrectionReportBean departureReport, HttpServletRequest request) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		DepartureCorrectionReportResultBean vesselDepartureReportResultBean = new DepartureCorrectionReportResultBean();

		DepartureCorrectionReportBean bean = new DepartureCorrectionReportBean();

		String http = "http";
		String host = "localhost";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";

		Integer crreqid = departureReport.getCrreqid();

		bean = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(DepartureCorrectionReportBean.class));

		String level = "";

		try {

			// String tenantId = (String) request.getAttribute("tenantid");

			try {

				String toMail = null;
				String bccMail =null;
//				String ccMail = null;
				String agentName = "";
				String deptName = "";
				String url = "";
				String url1 = "";
				Email email = new Email();

				url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/departurereport/approveLevel1?id=" + crreqid;

				url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/departurereport/rejectLevel1?id=" + crreqid;

				toMail = "appsupport@marsaocean.com";
				bccMail ="support@paragondynamics.in"; 

				String sFromAddress = "support@paragondynamics.in";

 
				email.setFromEmailAddress(sFromAddress);
				String[] toEmailIds = toMail.split(",");
				String[] bccEmailIds = bccMail.split(",");

 				email.setToEmailAddress(toEmailIds);
				email.setBccEmailAddress(bccEmailIds);
 				email.setSubject("First Level Request Approval for Departure Report");
				StringBuffer sb = new StringBuffer();

				sb.append("<html><body>");

				sb.append("<div>From : " + sFromAddress + "</div><br>");

				sb.append("<div>To : " + toMail + "</div><br>");

				sb.append("<div>CC : sgopes@gmail.com</div><br><br>");

				sb.append("<div>Hi,</div><br>");

				sb.append("<div style=\"width:100%\">Departure Report Details for your Approval" + "</b></div><br><br>");

				sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
				sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure id</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure Date</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" 
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence </td>" 
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>" + "Action</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>"
						+ "</tr></tbody>");

				sb.append("<tbody style=\"background: #efeded;\">");
				String trTag = "";
				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getDepartureId() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getDepartureDate() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getPortCode() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getPortSeq() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getVesselName() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getVoyageId() + "</td>";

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
				count = jdbcTemplate.update(DepartureCorrectionReportQueryUtil.UPDATE_APROVE_STATUS_PENDING_for_level, new Object[] { crreqid });

			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselDepartureReportResultBean;

	}

	@Override
	public DepartureCorrectionReportResultBean approveLevel1(Integer crreqid, HttpServletRequest request) {

		DepartureCorrectionReportResultBean vesselDepartureReportResultBean = new DepartureCorrectionReportResultBean();

		DepartureCorrectionReportBean bean = new DepartureCorrectionReportBean();

		boolean isSuccess = false;

		String http = "http";
		String host = "80.227.247.14";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";
		String level = " - Second Level";

		bean = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(DepartureCorrectionReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());

		try {

			String status = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.LEVEL1_APPROVE_STATUS, new Object[] { crreqid }, String.class);

			if (status.equalsIgnoreCase("Pending")) {

				// String tenantId = (String) request.getAttribute("tenantid");

				try {

					String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/departurereport/approveLevel2?id="
							+ crreqid;

					String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/departurereport/rejectLevel2?id="
							+ crreqid;

					String toMail = null;
					String bccMail = null;
//					String ccMail = null;
					Email email = new Email();

					toMail = "appsupport@marsaocean.com";
					bccMail ="support@paragondynamics.in"; 

					String sFromAddress = "support@paragondynamics.in";

 
					email.setFromEmailAddress(sFromAddress);

					String[] toEmailIds = toMail.split(",");
					String[] bccEmailIds = bccMail.split(",");
 					email.setToEmailAddress(toEmailIds);
					email.setBccEmailAddress(bccEmailIds);
  

					email.setSubject("Second Level Request Approval for Departure Report");
					StringBuffer sb = new StringBuffer();

					sb.append("<html><body>");

					sb.append("<div>From : " + sFromAddress + "</div><br>");

					sb.append("<div>To : " + toMail + "</div><br>");

					sb.append("<div>CC : sgopes@gmail.com</div><br><br>");

					sb.append("<div>Hi,</div><br>");

					sb.append("<div style=\"width:100%\">Departure Report Details for your Approval" + "</b></div><br><br>");

					sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
					sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure id</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure Date</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" 
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence </td>" 
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>" + "Action</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

					sb.append("<tbody style=\"background: #efeded;\">");
					String trTag = "";
					String sTrHtml = "<tr>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getDepartureId() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getDepartureDate() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getPortCode() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getPortSeq() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getVesselName() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getVoyageId() + "</td>";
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
					count = jdbcTemplate.update(DepartureCorrectionReportQueryUtil.APROVE_STATUS_LEVEL1, new Object[] { crreqid });
					count = jdbcTemplate.update(DepartureCorrectionReportQueryUtil.UPDATE_APROVE_STATUS_PENDING, new Object[] { crreqid });

					vesselDepartureReportResultBean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
				}

			} else {

				if (status.equalsIgnoreCase("Level One Approved")) {

					vesselDepartureReportResultBean.setErrorMessage("Already Approved");
				} else {

					vesselDepartureReportResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselDepartureReportResultBean;
	}

	@Override
	public DepartureCorrectionReportResultBean rejectLevel1(Integer crreqid, HttpServletRequest request) {

		DepartureCorrectionReportResultBean vesselDepartureReportResultBean = new DepartureCorrectionReportResultBean();

		DepartureCorrectionReportBean bean = new DepartureCorrectionReportBean();

		bean = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(DepartureCorrectionReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());

		try {

			if (bean.getLevel1Approval().equalsIgnoreCase("Pending")) {

				int count = 0;

				count = jdbcTemplate.update(DepartureCorrectionReportQueryUtil.UPDATE_REJECT_STATUS, new Object[] { crreqid });

				int count1 = 0;
				count1 = jdbcTemplate.update(DepartureCorrectionReportQueryUtil.REJECT_STATUS_LEVEL1, new Object[] { crreqid });

				if (count > 0) {
					vesselDepartureReportResultBean.setSuccess(true);

				} else {
					vesselDepartureReportResultBean.setSuccess(false);
				}
			} else {

				if (bean.getLevel1Approval().equalsIgnoreCase("Level One Approved")) {

					vesselDepartureReportResultBean.setErrorMessage("Already Approved");
				} else {

					vesselDepartureReportResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselDepartureReportResultBean;
	}

	@Override
	public DepartureCorrectionReportResultBean approveLevel2(Integer crreqid, HttpServletRequest request) {

		DepartureCorrectionReportResultBean vesselDepartureReportResultBean = new DepartureCorrectionReportResultBean();

		DepartureCorrectionReportBean bean = new DepartureCorrectionReportBean();
		DepartureCorrectionReportBean editbean = new DepartureCorrectionReportBean();

		bean = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(DepartureCorrectionReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());

		try {

			int count = 0;

			if (bean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				count = jdbcTemplate.update(DepartureCorrectionReportQueryUtil.UPDATE_APROVE_STATUS, new Object[] { crreqid });
				count = jdbcTemplate.update(DepartureCorrectionReportQueryUtil.APROVE_STATUS_LEVEL2, new Object[] { crreqid });
				// count=
				// jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_APROVE_STATUS_PENDING,
				// new Object[] {agentCorrectionId});

				if (count > 0) {
					vesselDepartureReportResultBean.setSuccess(true);

				} else {
					vesselDepartureReportResultBean.setSuccess(false);
				}
				editbean = getVesselDepartureReportcrreq(bean.getDeparture_id());

				vesselDepartureReportResultBean = updateVesslDepartureReport(editbean);

				vesselDepartureReportResultBean.setVoyage_id(bean.getVoyageId());
				vesselDepartureReportResultBean.setVessel_code(bean.getVesselCode());
				agencyTariffDetailDAO.refreshData(bean.getVoyageId(), "YES");
				THCestimateEntriesPass(bean.getVoyageId(), bean.getPort(), String.valueOf(bean.getPortSeq()));
				SlotCostEstimatePass(bean.getVoyageId(), bean.getPort(), String.valueOf(bean.getPortSeq()));

			} else {

				if (bean.getLevel2Approval().equalsIgnoreCase("Level Two Approved")) {

					vesselDepartureReportResultBean.setErrorMessage("Already Approved");
				} else {

					vesselDepartureReportResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselDepartureReportResultBean;
	}

	@Override
	public DepartureCorrectionReportResultBean rejectLevel2(Integer crreqid, HttpServletRequest request) {

		DepartureCorrectionReportResultBean vesselDepartureReportResultBean = new DepartureCorrectionReportResultBean();

		DepartureCorrectionReportBean bean = new DepartureCorrectionReportBean();

		DepartureCorrectionReportBean editbean = new DepartureCorrectionReportBean();

		bean = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(DepartureCorrectionReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());

		try {

			int count1 = 0;
			if (bean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				count1 = jdbcTemplate.update(DepartureCorrectionReportQueryUtil.REJECT_STATUS_LEVEL2, new Object[] { bean });

			} else {

				if (bean.getLevel2Approval().equalsIgnoreCase("Level Two Approved")) {

					vesselDepartureReportResultBean.setErrorMessage("Already Approved");
				} else {

					vesselDepartureReportResultBean.setErrorMessage("Already Rejected");
				}

			}

			if (count1 > 0) {
				vesselDepartureReportResultBean.setSuccess(true);

			} else {
				vesselDepartureReportResultBean.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselDepartureReportResultBean;
	}

	public DepartureCorrectionReportBean getVesselDepartureReportcrreq(String vesselDepartureId) {
		DepartureCorrectionReportBean departureReport = null;
		try {
			departureReport = editVesselDepartureReportHeaderCRREQ(vesselDepartureId);

			if (departureReport.getTug1Hour() != null) {
				departureReport.setTug1(departureReport.getTug1Hour());
			} else {
				departureReport.setTug1("00");
			}
			if (departureReport.getTug1Min() != null) {
				departureReport.setTug1(departureReport.getTug1() + ":" + departureReport.getTug1Min());
			} else {
				departureReport.setTug1(departureReport.getTug1() + ":00");
			}
			if (departureReport.getTug2Hour() != null) {
				departureReport.setTug2(departureReport.getTug2Hour());
			} else {
				departureReport.setTug2("00");
			}
			if (departureReport.getTug2Min() != null) {
				departureReport.setTug2(departureReport.getTug2() + ":" + departureReport.getTug2Min());
			} else {
				departureReport.setTug2(departureReport.getTug2() + ":00");
			}
			if (departureReport.getTug3Hour() != null) {
				departureReport.setTug3(departureReport.getTug3Hour());
			} else {
				departureReport.setTug3("00");
			}
			if (departureReport.getTug3Min() != null) {
				departureReport.setTug3(departureReport.getTug3() + ":" + departureReport.getTug3Min());
			} else {
				departureReport.setTug3(departureReport.getTug3() + ":00");
			}
			if (departureReport.getTug4Hour() != null) {
				departureReport.setTug4(departureReport.getTug4Hour());
			} else {
				departureReport.setTug4("00");
			}
			if (departureReport.getTug4Min() != null) {
				departureReport.setTug4(departureReport.getTug4() + ":" + departureReport.getTug4Min());
			} else {
				departureReport.setTug4(departureReport.getTug4() + ":00");
			}
			List<DepartureCorrectionCraneBean> craneList = getCraneListcrreq(departureReport.getCrreqid());
			departureReport.setUsedCranes(craneList.size());
			departureReport.setCraneList(craneList);
			List<BunkerTypeBean> bunkerTypeList = getBunkerTypeListcrreq(departureReport.getCrreqid());
			departureReport.setBunkerTypeList(bunkerTypeList);
		} catch (Exception ex) {
			ex.printStackTrace();
			throw ex;
		}
		return departureReport;
	}

	@SuppressWarnings("deprecation")
	private DepartureCorrectionReportBean editVesselDepartureReportHeaderCRREQ(String vesselDepartureId) {
		DepartureCorrectionReportBean departureReport = null;
		try {
			departureReport = jdbcTemplate.queryForObject(DepartureCorrectionReportQueryUtil.SELECT_VESSEL_DEPARTURE_BY_DEPARTURE_ID_cr_req, new BeanPropertyRowMapper<>(
					DepartureCorrectionReportBean.class), vesselDepartureId);
			int goApprovedcount = jdbcTemplate.queryForInt(DepartureCorrectionReportQueryUtil.SELECT_BUNKER_GO_COUNT, departureReport.getVoyageId());
			int foApprovedcount = jdbcTemplate.queryForInt(DepartureCorrectionReportQueryUtil.SELECT_BUNKER_FO_COUNT, departureReport.getVoyageId());
			if (goApprovedcount > 0) {
				departureReport.setGoStatus("A");
			}
			if (foApprovedcount > 0) {
				departureReport.setFoStatus("A");
			}
			departureReport.setPort(departureReport.getPortSeq().trim() + " - " + departureReport.getPort());
		} catch (Exception e) {
			throw e;
		}
		return departureReport;
	}

	private List<DepartureCorrectionCraneBean> getCraneListcrreq(Integer crreqid) {
		List<DepartureCorrectionCraneBean> craneList = null;
		try {
			craneList = jdbcTemplate.query(DepartureCorrectionReportQueryUtil.SELECT_DEPARTURE_TOTAL_CRANES_cr_req, new BeanPropertyRowMapper<>(DepartureCorrectionCraneBean.class), crreqid);
		} catch (Exception e) {
			throw e;
		}
		return craneList;
	}

	private List<BunkerTypeBean> getBunkerTypeListcrreq(Integer crreqid) {
		List<BunkerTypeBean> bunkerTypeList = new ArrayList<>();
		try {
			bunkerTypeList = jdbcTemplate.query(DepartureCorrectionReportQueryUtil.SELECT_BUNKER_TYPE_BY_DEPARTURE_ID_cr_req, new BeanPropertyRowMapper<>(BunkerTypeBean.class),
					crreqid);
		} catch (Exception e) {
			throw e;
		}
		return bunkerTypeList;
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
				sJVYearWithLike = sLocnName + "MJVPR" + sCurrentYear + "%";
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
	}
*/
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
						new Object[] { estimates.getVoyageId(), pol, pol_seq.trim() });
				for (Map row : estRows) {
					CheckEstAmt = Integer.parseInt(String.valueOf(row.get("cnt")));
				}

				if (CheckEstAmt > 0) {
					List<Map<String, Object>> estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtPort, new Object[] { estimates.getVoyageId(), pol,
							pol_seq.trim() });
					for (Map row : estAmtRows) {
						getEstAmt = Double.parseDouble(String.valueOf(row.get("debit")));
						if (String.valueOf("journal_no") != null || String.valueOf("journal_no") != "") {
							getjournalno = String.valueOf(row.get("journal_no"));
						}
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
								"NET PORT COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, "5008", currentPortAmt - getEstAmt, 0,
								iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo, pod, pod_seq.trim(), null });
						iJvDtlCount++;
						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentPortAmt - getEstAmt,
								"NET PORT COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, "2005", 0, currentPortAmt - getEstAmt,
								iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo, pod, pod_seq.trim(), null });
						String jvno = "";
						if (getjournalno != null || getjournalno != "" || getjournalno.equalsIgnoreCase(null)) {
						 jvno = getjournalno + "," + journalNo;
						}else {
							 jvno = journalNo;

						}
						double bcamount = 0;
						bcamount = currentPortAmt;
						
						
						jdbcTemplate.update(EstimatesQueryUtil.updateEstimatesPortCost, new Object[] { jvno,bcamount,bcamount,bcamount, estimates.getVoyageId(), pol, pol_seq.trim() });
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
}
