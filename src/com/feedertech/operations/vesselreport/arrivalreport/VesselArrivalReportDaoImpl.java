package com.feedertech.operations.vesselreport.arrivalreport;

import java.io.File;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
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

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerType.ArrivalBunkerTypeBean;
import com.feedertech.commercial.bunkerType.BunkerTypeBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesDtlBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailDAO;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailQueryUtil;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDao;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceDetailBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceResultBean;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceService;
import com.feedertech.finance.invoice.generalInvoice.PrintGeneralInvoiceBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceGenerateQuery;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.vesselreport.departurereport.MandatoryTugsUsedBean;
import com.feedertech.operations.vesselreport.departurereport.VesselDepartureReportBean;
import com.feedertech.operations.vesselreport.departurereport.VesselDepartureReportQueryUtil;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageDAOImpl;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageQueryUtil;

@Repository
@Transactional
public class VesselArrivalReportDaoImpl implements IVesselArrivalReportDao {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselArrivalReportDaoImpl.class);
	@Autowired
	JdbcTemplate jdbcTemplate;
	@Autowired
	GeneralInvoiceDao generalInvoiceDao;
	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Autowired
	AgencyTariffDetailDAO agencyTariffDetailDAO;
	
	@Autowired
	GeneralInvoiceService objGeneralInvoiceService;

	@Override
	public VesselArrivalReportResultBean getVesselList(boolean isAgent, String userPort) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		List<SelectivityBean> vesselList = new ArrayList<>();
		try {
			if (isAgent == false) {
				vesselList = jdbcTemplate.query(VesselArrivalReportQueryUtil.getActiveVessels(null), new BeanPropertyRowMapper<>(SelectivityBean.class));
			} else if (userPort != null && !userPort.isEmpty()) {
				vesselList = jdbcTemplate.query(VesselArrivalReportQueryUtil.getActiveVessels(userPort), new BeanPropertyRowMapper<>(SelectivityBean.class));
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
	public VesselArrivalReportResultBean getVoyageList(String vesselCode, boolean isAgent, String userPort) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		List<SelectivityBean> voyageList = new ArrayList<>();
		try {
			if (isAgent == false) {
				voyageList = jdbcTemplate.query(VesselArrivalReportQueryUtil.getVoyageByVesselId(null), new BeanPropertyRowMapper<>(SelectivityBean.class),
						vesselCode);
			} else if (userPort != null && !userPort.isEmpty()) {
				voyageList = jdbcTemplate.query(VesselArrivalReportQueryUtil.getVoyageByVesselId(userPort), new BeanPropertyRowMapper<>(SelectivityBean.class),
						vesselCode);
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
	public VesselArrivalReportResultBean getPortList(String voyageId, boolean isAgent, String userPort) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		List<SelectivityBean> portList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if (isAgent == false) {
				if (userPort != null && !userPort.isEmpty() && !userPort.equals("''")) {
					if(userDetails.getCompanyCode().matches("C0028")){
						String query = "";
						if (userDetails.getUserId().equalsIgnoreCase("E685") || userDetails.getUserId().equalsIgnoreCase("E753") || userDetails.getUserId().equalsIgnoreCase("E743") 
								|| userDetails.getUserId().equalsIgnoreCase("E751") || userDetails.getUserId().equalsIgnoreCase("E1349") || userDetails.getUserId().equalsIgnoreCase("E1348") || userDetails.getUserId().equalsIgnoreCase("E1347") || userDetails.getUserId().equalsIgnoreCase("E829") || userDetails.getUserId().equalsIgnoreCase("E830") || userDetails.getUserId().equalsIgnoreCase("E1416")
								 || userDetails.getUserId().equalsIgnoreCase("E989") || userDetails.getUserId().equalsIgnoreCase("E1141") || userDetails.getUserId().equalsIgnoreCase("E1151") 
								 || userDetails.getUserId().equalsIgnoreCase("E1229") || userDetails.getUserId().equalsIgnoreCase("E1244") || userDetails.getUserId().equalsIgnoreCase("E1245") || userDetails.getUserId().equalsIgnoreCase("E1452") 
								 || userDetails.getUserId().equalsIgnoreCase("E1253") || userDetails.getUserId().equalsIgnoreCase("E1352")) {
							query = "and (case when (select count(*) from voyage vt where (vt.sector_id in('CIX','GALEX','ADHOC','ADHOC (SIN)','CISC','AES','SGS','ADHOC-SPICT','CSC','CUL- ADHOC','EBS','FAS') or null_or_empty(vt.mktg_flag,'')='SIN-MKTG') and vt.voyage_id= '"+voyageId+"')>0 then 1=1 else  ( from_port_id in (" + userPort + ") ) end)";
						} else {
							query = "and (case when (select count(*) from voyage vt where vt.sector_id in('CIX','GALEX','AES','ADHOC (SIN)','SGS','ADHOC-SPICT') and vt.voyage_id= '"+voyageId+"')>0 then 1=1 else  ( from_port_id in (" + userPort + ") ) end)";
						}
						portList = jdbcTemplate.query(VesselArrivalReportQueryUtil.getPortByVoyageId_SINGAPORE_TEAM(query), new BeanPropertyRowMapper<>(SelectivityBean.class), voyageId);

					} else {				
						portList = jdbcTemplate.query(VesselArrivalReportQueryUtil.getPortByVoyageId(userPort), new BeanPropertyRowMapper<>(SelectivityBean.class), voyageId);
					}
				} else {
					portList = jdbcTemplate.query(VesselArrivalReportQueryUtil.getPortByVoyageId(null), new BeanPropertyRowMapper<>(SelectivityBean.class), voyageId);					
				}
			} else if (userPort != null && !userPort.isEmpty() && !userPort.equals("''")) {
				portList = jdbcTemplate
						.query(VesselArrivalReportQueryUtil.getPortByVoyageId(userPort), new BeanPropertyRowMapper<>(SelectivityBean.class), voyageId);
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
	public VesselArrivalReportResultBean getArrivalReportList(VesselArrivalReportBean arrivalReport, boolean isAgent, String userPort) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		List<VesselArrivalReportBean> arrivalReportList = new ArrayList<>();
		try {
			if (isAgent == false) {
				arrivalReportList = jdbcTemplate.query(VesselArrivalReportQueryUtil.getVesselArrivalReport(arrivalReport, null),
						new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));
			} else if (userPort != null && !userPort.isEmpty()) {
				arrivalReportList = jdbcTemplate.query(VesselArrivalReportQueryUtil.getVesselArrivalReport(arrivalReport, userPort),
						new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));
			}
			resultBean.setArrivalReportList(arrivalReportList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			resultBean.setMessage("failure");
			//LOGGER.error("Error in ", e);
		}
		return resultBean;
	}

	@Override
	public List<Integer> getContainerList(VesselArrivalReportBean arrivalReport) {
		List<Integer> containerList = new ArrayList<>();
		try {
			Integer maxPortSeq = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_MAX_PORT_SEQUENCE, Integer.class, arrivalReport.getVoyageId());

			Integer minPortSeq = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_MIN_PORT_SEQUENCE, Integer.class, arrivalReport.getVoyageId());
			int totaldis20 = 0, totaldis40 = 0;
			if (maxPortSeq == Integer.parseInt(arrivalReport.getPortSeq())) {
				Integer tempSeq = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_TEMP_SEQUENCE, Integer.class, arrivalReport.getVoyageId(),
						arrivalReport.getPortCode(), arrivalReport.getPortCode());
				String dischargequery = VesselArrivalReportQueryUtil.containersdischargeif(arrivalReport, tempSeq);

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
				 * Current Discharged Details From Loading Summary ,by passing
				 * Arrival Report direct details
				 */
				/*
				 * String dischargequery =
				 * VesselArrivalReportQueryUtil.containersdischargeelse
				 * (arrivalReport,
				 * Integer.parseInt(arrivalReport.getPortSeq()));
				 * 
				 * List<Map<String, Object>> resultlist =
				 * jdbcTemplate.queryForList(dischargequery); for (Map<String,
				 * Object> row : resultlist) { if (row.get("total20") != null) {
				 * totaldis20 = Integer.parseInt(row.get("total20").toString());
				 * } if (row.get("total40") != null) { totaldis40 =
				 * Integer.parseInt(row.get("total40").toString()); } }
				 */

				/**
				 * Previous Voyage port Discharged Details From Loading Summary
				 * ,by passing Previous voyage,Max PortSeq,Port from Arrival
				 * Report direct details
				 */
				int preVoyTotalDis20 = 0, preVoyTotalDis40 = 0;
				String previousVoyageDischargeQuery = VesselArrivalReportQueryUtil.GET_PRE_VOYAGE(arrivalReport.getVoyageId(), arrivalReport.getPortCode(),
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
			bunkerList = jdbcTemplate.query(VesselArrivalReportQueryUtil.SELECT_BUNKER_TYPE_LIST, new BeanPropertyRowMapper<>(BunkerTypeBean.class));
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return bunkerList;
	}

	@Override
	public String checkVesselArrivalExists(VesselArrivalReportBean vesselArrivalReport) {
		String displaymsg = "";
		int sequence = Integer.parseInt(vesselArrivalReport.getPortSeq());
		int tempseq = sequence - 1;
		boolean flag = false;

		int checknxtvyg = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.checkNext_voyage, Integer.class, vesselArrivalReport.getVoyageId(),
				vesselArrivalReport.getPortCode(), vesselArrivalReport.getPortSeq());
		if (checknxtvyg == 0) {
			displaymsg = "nextvoyage";
			flag = true;
		}
		
		if(flag==false){
			Long vesselHdrCount = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.CHECK_VESSEL_ARRIVAL_BY_VOYAGE_PORT, Long.class, vesselArrivalReport.getVoyageId(),
					vesselArrivalReport.getPortCode(), vesselArrivalReport.getPortSeq());
			if (vesselHdrCount > 0) {
				displaymsg = "arrivalexists";
				flag = true;
			} else {
				Long portCount = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.CHECK_VESSEL_ARRIVAL_BY_VOYAGE_PORT_SEQ, Long.class, vesselArrivalReport.getVoyageId(),
						vesselArrivalReport.getPortSeq());
				if (portCount > 0) {
					displaymsg = "arrivalexists";
					flag = true;
				}
			}	
		}
		
		if (tempseq > 0 && flag == false) {

			String tempPortCode = portCode(vesselArrivalReport.getVoyageId(), tempseq);

			Long tempcount = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.CHECK_VESSEL_ARRIVAL_BY_VOYAGE_PORT, Long.class, vesselArrivalReport.getVoyageId(),
					tempPortCode, tempseq + "");

			if (tempcount == 0) {
				displaymsg = "arrivalmsg";
			}

			Long departureCount = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.CHECK_VESSEL_DEPARTURE_BY_VOYAGE_PORT, Long.class, vesselArrivalReport.getVoyageId(),
					tempPortCode, tempseq + "");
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
			tempPortCode = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_PORT_ID_BY_VOYAGE_PORTSEQ, String.class, voyageId, seqId);
		} catch (Exception e) {

		}
		return tempPortCode;
	}

	@Override
	public String vesselCode(String vesselName) {
		String vesselCode = "";
		try {
			vesselCode = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_VESSEL, String.class, vesselName, vesselName);
		} catch (Exception e) {

		}
		return vesselCode;
	}

	@Override
	public VesselArrivalReportResultBean insertVesslArrivalReport(VesselArrivalReportBean vesselArrivalReport) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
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
			vesselArrivalReportMap.put("tug1hp", vesselArrivalReport.getTug1hp());
			vesselArrivalReportMap.put("tug2hp", vesselArrivalReport.getTug2hp());
			vesselArrivalReportMap.put("tug3hp", vesselArrivalReport.getTug3hp());
			vesselArrivalReportMap.put("tug4hp", vesselArrivalReport.getTug4hp());
			vesselArrivalReportMap.put("holiday", vesselArrivalReport.getHoliday());
			vesselArrivalReportMap.put("tugOvertime", vesselArrivalReport.getTugOvertime());
			vesselArrivalReportMap.put("dieselPrice", vesselArrivalReport.getDieselPrice());
			vesselArrivalReportMap.put("wfm", vesselArrivalReport.getWfm());
			vesselArrivalReportMap.put("wdu", vesselArrivalReport.getWdu());
			vesselArrivalReportMap.put("wmv", vesselArrivalReport.getWmv());
			vesselArrivalReportMap.put("firstLineAshore", vesselArrivalReport.getFirstLineAshore()); // ADDED BY SUNDAR
			vesselArrivalReportMap.put("arrivalSpeedBoatHrs", vesselArrivalReport.getArrivalSpeedBoatHrs()); // ADDED BY SUNDAR
			vesselArrivalReportMap.put("nsdIdleBerthDate", vesselArrivalReport.getNsdIdleBerthDate()); // ADDED BY SUNDAR
			vesselArrivalReportMap.put("nsdIdleUnberthDate", vesselArrivalReport.getNsdIdleUnberthDate()); // ADDED BY SUNDAR
			vesselArrivalReportMap.put("numberOfRopesUsed", vesselArrivalReport.getNumberOfRopesUsed()); // ADDED BY JAWAHIR
			vesselArrivalReportMap.put("additionalTugUsed", vesselArrivalReport.getAdditionalTugUsed()); // ADDED BY JAWAHIR
			vesselArrivalReportMap.put("neapingPriority", vesselArrivalReport.getNeapingPriority()); // ADDED BY SUNDAR
			
			vesselArrivalReportMap.put("harbourDateFoQty", vesselArrivalReport.getHarbourDateFoQty());
			vesselArrivalReportMap.put("harbourDateDoQty", vesselArrivalReport.getHarbourDateDoQty());
			vesselArrivalReportMap.put("harbourDateDoDate", vesselArrivalReport.getHarbourDateDoDate());

			// 2. Pilot Station
			vesselArrivalReportMap.put("pilotStationDateFoQty", vesselArrivalReport.getPilotStationDateFoQty());
			vesselArrivalReportMap.put("pilotStationDateDoQty", vesselArrivalReport.getPilotStationDateDoQty());
			vesselArrivalReportMap.put("pilotStationDateDoDate", vesselArrivalReport.getPilotStationDateDoDate());

			// 3. Anchor Drop
			vesselArrivalReportMap.put("anchorDropDate", vesselArrivalReport.getAnchorDropDate());
			vesselArrivalReportMap.put("anchorDropFoQty", vesselArrivalReport.getAnchorDropFoQty());
			vesselArrivalReportMap.put("anchorDropDoQty", vesselArrivalReport.getAnchorDropDoQty());
			vesselArrivalReportMap.put("anchorDropDoDate", vesselArrivalReport.getAnchorDropDoDate());

			// 4. Anchored ON
			vesselArrivalReportMap.put("anchoredDateFoQty", vesselArrivalReport.getAnchoredDateFoQty());
			vesselArrivalReportMap.put("anchoredDateDoQty", vesselArrivalReport.getAnchoredDateDoQty());
			vesselArrivalReportMap.put("anchoredDateDoDate", vesselArrivalReport.getAnchoredDateDoDate());

			// 5. Anchor Aweigh
			vesselArrivalReportMap.put("anchoredAwayDateFoQty", vesselArrivalReport.getAnchoredAwayDateFoQty());
			vesselArrivalReportMap.put("anchoredAwayDateDoQty", vesselArrivalReport.getAnchoredAwayDateDoQty());
			vesselArrivalReportMap.put("anchoredAwayDateDoDate", vesselArrivalReport.getAnchoredAwayDateDoDate());

			// 6. Pilot On Board
			vesselArrivalReportMap.put("pilotOnBoardDateFoQty", vesselArrivalReport.getPilotOnBoardDateFoQty());
			vesselArrivalReportMap.put("pilotOnBoardDateDoQty", vesselArrivalReport.getPilotOnBoardDateDoQty());
			vesselArrivalReportMap.put("pilotOnBoardDateDoDate", vesselArrivalReport.getPilotOnBoardDateDoDate());

			// 7. Berthing POB
			vesselArrivalReportMap.put("berthingPobDate", vesselArrivalReport.getBerthingPobDate());
			vesselArrivalReportMap.put("berthingPobFoQty", vesselArrivalReport.getBerthingPobFoQty());
			vesselArrivalReportMap.put("berthingPobDoQty", vesselArrivalReport.getBerthingPobDoQty());
			vesselArrivalReportMap.put("berthingPobDoDate", vesselArrivalReport.getBerthingPobDoDate());

			// 8. Berthed ON
			vesselArrivalReportMap.put("birthedOnDateFoQty", vesselArrivalReport.getBirthedOnDateFoQty());
			vesselArrivalReportMap.put("birthedOnDateDoQty", vesselArrivalReport.getBirthedOnDateDoQty());
			vesselArrivalReportMap.put("birthedOnDateDoDate", vesselArrivalReport.getBirthedOnDateDoDate());

			// 9. All Fast
			vesselArrivalReportMap.put("allFastDate", vesselArrivalReport.getAllFastDate());
			vesselArrivalReportMap.put("allFastFoQty", vesselArrivalReport.getAllFastFoQty());
			vesselArrivalReportMap.put("allFastDoQty", vesselArrivalReport.getAllFastDoQty());
			vesselArrivalReportMap.put("allFastDoDate", vesselArrivalReport.getAllFastDoDate());

			// 10. Pilot Away
			vesselArrivalReportMap.put("pilotAwayFoQty", vesselArrivalReport.getPilotAwayFoQty());
			vesselArrivalReportMap.put("pilotAwayDoQty", vesselArrivalReport.getPilotAwayDoQty());
			vesselArrivalReportMap.put("pilotAwayDoDate", vesselArrivalReport.getPilotAwayDoDate());
			
			
			
			int noOfTugs = 0;
			if ((vesselArrivalReport.getTug1Hour() != null && !vesselArrivalReport.getTug1Hour().isEmpty() && !vesselArrivalReport.getTug1Hour().equals("00"))
					|| (vesselArrivalReport.getTug1Min() != null && !vesselArrivalReport.getTug1Min().isEmpty() && !vesselArrivalReport.getTug1Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug2Hour() != null && !vesselArrivalReport.getTug2Hour().isEmpty() && !vesselArrivalReport.getTug2Hour().equals("00"))
					|| (vesselArrivalReport.getTug2Min() != null && !vesselArrivalReport.getTug2Min().isEmpty() && !vesselArrivalReport.getTug2Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug3Hour() != null && !vesselArrivalReport.getTug3Hour().isEmpty() && !vesselArrivalReport.getTug3Hour().equals("00"))
					|| (vesselArrivalReport.getTug3Min() != null && !vesselArrivalReport.getTug3Min().isEmpty() && !vesselArrivalReport.getTug3Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug4Hour() != null && !vesselArrivalReport.getTug4Hour().isEmpty() && !vesselArrivalReport.getTug4Hour().equals("00"))
					|| (vesselArrivalReport.getTug4Min() != null && !vesselArrivalReport.getTug4Min().isEmpty() && !vesselArrivalReport.getTug4Min().equals("00"))) {
				noOfTugs++;
			}

			vesselArrivalReport.setNoOfTugs(noOfTugs + "");
			vesselArrivalReportMap.put("noOfTugs", noOfTugs);
			String totalTugBerthingTime = totalBerthingHourMins(vesselArrivalReport);
			vesselArrivalReportMap.put("tugBerthingTime", totalTugBerthingTime);

			if (vesselArrivalReport.getArrivalId() != null) {

				UserLog userLog = userlogDao.userLogForInsert(vesselArrivalReport, "B" + vesselArrivalReport.getArrivalId(), vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(vesselArrivalReport, userLog, null);

			}
			if(vesselArrivalReport.getWmv().equalsIgnoreCase("")){
			namedParameterJdbcTemplate.update(VesselArrivalReportQueryUtil.INSERT_VESSEL_ARRIVAL_HDRW, vesselArrivalReportMap);
			}else{
				namedParameterJdbcTemplate.update(VesselArrivalReportQueryUtil.INSERT_VESSEL_ARRIVAL_HDR, vesselArrivalReportMap);
			}

			if (vesselArrivalReport.getArrivalId() != null) {

				UserLog userLog = userlogDao.userLogForInsert(vesselArrivalReport, vesselArrivalReport.getArrivalId(), vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(vesselArrivalReport, userLog, null);

			}

			List<ArrivalBunkerTypeBean> bunkerTypeList = vesselArrivalReport.getBunkerTypeList();
			for (ArrivalBunkerTypeBean bunkerType : bunkerTypeList) {
				bunkerType.setArrivalRptId(vesselArrivalReport.getArrivalId());
				UserLog userLog = userlogDao.userLogForInsert(bunkerType, "B" + vesselArrivalReport.getArrivalId() + ',' + bunkerType.getBunkerId(),
						vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselArrivalReport.getArrivalId());

				Double quantityRate = null;
				if (bunkerType.getQuantityRate() != null && !bunkerType.getQuantityRate().isEmpty()) {
					quantityRate = Double.valueOf(bunkerType.getQuantityRate());
				}

				jdbcTemplate.update(VesselArrivalReportQueryUtil.INSERT_VESSEL_ROB_DTL, vesselArrivalReport.getArrivalId(), bunkerType.getBunkerId(), quantityRate);

				userLog = userlogDao.userLogForInsert(bunkerType, vesselArrivalReport.getArrivalId() + ',' + bunkerType.getBunkerId(), vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselArrivalReport.getArrivalId());
			}
			
			if (vesselArrivalReport.getAdditionalTugUsed().equalsIgnoreCase("YES") && vesselArrivalReport.getTugsMand() != null) {

				jdbcTemplate.update(VesselArrivalReportQueryUtil.INSERT_TUGS_Mandatory,
						vesselArrivalReport.getArrivalId(), vesselArrivalReport.getTugsMand().getMandTugsUsed(),vesselArrivalReport.getTugsMand().getIsBowThrustOpr(),
						vesselArrivalReport.getTugsMand().getBowThrustUsed(),vesselArrivalReport.getTugsMand().getMandRemarks());

			}

			if ("1".equalsIgnoreCase(vesselArrivalReport.getPortSeq())) {

				int CheckvoyCount = 0;
				int CheckPinCount = 0;
				String prevoyage = "";
				String emailId = "";
				List<Map<String, Object>> voyCount = jdbcTemplate.queryForList(VesselArrivalReportQueryUtil.CheckVoyageCount, new Object[] { vesselArrivalReport.getVoyageId() });
				for (Map row : voyCount) {
					CheckvoyCount = Integer.parseInt(String.valueOf(row.get("cnt")));
				}

				if (CheckvoyCount > 0) {
					List<Map<String, Object>> pinCount = jdbcTemplate.queryForList(VesselArrivalReportQueryUtil.CheckPinCount, new Object[] { vesselArrivalReport.getVoyageId() });
					for (Map row1 : pinCount) {
						CheckPinCount = Integer.parseInt(String.valueOf(row1.get("cnt")));
					}
				}

				if (CheckPinCount > 0) {

					List<Map<String, Object>> preVoy = jdbcTemplate.queryForList(VesselArrivalReportQueryUtil.getPreVoyage, new Object[] { vesselArrivalReport.getVoyageId() });
					for (Map row2 : preVoy) {
						prevoyage = String.valueOf(row2.get("pre_voyage"));
					}

					List<Map<String, Object>> email_id = jdbcTemplate.queryForList(ActualVoyageQueryUtil.getEmail, new Object[] { prevoyage });
					for (Map row2 : email_id) {
						emailId = String.valueOf(row2.get("email_id"));
					}

					ActualVoyageDAOImpl.mailNotify(prevoyage, emailId, "Arrival Report");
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
	public VesselArrivalReportResultBean insertVesslArrivalReportCr(VesselArrivalReportBean vesselArrivalReport) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		Integer crreqid = 0;
		String arrivalIdCR = "";
		arrivalIdCR = generateVesselArrivalIdCR();
		vesselArrivalReport.setArrivalIdCR(arrivalIdCR);
		String arrivalId = vesselArrivalReport.getArrivalId();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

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
			vesselArrivalReportMap.put("tug1hp", vesselArrivalReport.getTug1hp());
			vesselArrivalReportMap.put("tug2hp", vesselArrivalReport.getTug2hp());
			vesselArrivalReportMap.put("tug3hp", vesselArrivalReport.getTug3hp());
			vesselArrivalReportMap.put("tug4hp", vesselArrivalReport.getTug4hp());
			vesselArrivalReportMap.put("holiday", vesselArrivalReport.getHoliday());
			vesselArrivalReportMap.put("tugOvertime", vesselArrivalReport.getTugOvertime());
			vesselArrivalReportMap.put("dieselPrice", vesselArrivalReport.getDieselPrice());// ADDED BY SUNDAR
			vesselArrivalReportMap.put("wfm", vesselArrivalReport.getWfm());
			vesselArrivalReportMap.put("wdu", vesselArrivalReport.getWdu());
			vesselArrivalReportMap.put("wmv", vesselArrivalReport.getWmv());
			vesselArrivalReportMap.put("firstLineAshore", vesselArrivalReport.getFirstLineAshore()); // ADDED BY SUNDAR
			vesselArrivalReportMap.put("arrivalSpeedBoatHrs", vesselArrivalReport.getArrivalSpeedBoatHrs()); // ADDED BY SUNDAR
			vesselArrivalReportMap.put("nsdIdleBerthDate", vesselArrivalReport.getNsdIdleBerthDate()); // ADDED BY SUNDAR
			vesselArrivalReportMap.put("nsdIdleUnberthDate", vesselArrivalReport.getNsdIdleUnberthDate()); // ADDED BY SUNDAR
			vesselArrivalReportMap.put("numberOfRopesUsed", vesselArrivalReport.getNumberOfRopesUsed()); // ADDED BY JAWAHIR
			vesselArrivalReportMap.put("additionalTugUsed", vesselArrivalReport.getAdditionalTugUsed()); // ADDED BY JAWAHIR
			vesselArrivalReportMap.put("neapingPriority", vesselArrivalReport.getNeapingPriority()); // ADDED BY SUNDAR
			vesselArrivalReportMap.put("reason", vesselArrivalReport.getReason()); // ADDED BY JAWAHIR
			// 1. EOSP
						vesselArrivalReportMap.put("harbourDateFoQty", vesselArrivalReport.getHarbourDateFoQty());
						vesselArrivalReportMap.put("harbourDateDoQty", vesselArrivalReport.getHarbourDateDoQty());
						vesselArrivalReportMap.put("harbourDateDoDate", vesselArrivalReport.getHarbourDateDoDate());

						// 2. Pilot Station
						vesselArrivalReportMap.put("pilotStationDateFoQty", vesselArrivalReport.getPilotStationDateFoQty());
						vesselArrivalReportMap.put("pilotStationDateDoQty", vesselArrivalReport.getPilotStationDateDoQty());
						vesselArrivalReportMap.put("pilotStationDateDoDate", vesselArrivalReport.getPilotStationDateDoDate());

						// 3. Anchor Drop
						vesselArrivalReportMap.put("anchorDropDate", vesselArrivalReport.getAnchorDropDate());
						vesselArrivalReportMap.put("anchorDropFoQty", vesselArrivalReport.getAnchorDropFoQty());
						vesselArrivalReportMap.put("anchorDropDoQty", vesselArrivalReport.getAnchorDropDoQty());
						vesselArrivalReportMap.put("anchorDropDoDate", vesselArrivalReport.getAnchorDropDoDate());

						// 4. Anchored ON
						vesselArrivalReportMap.put("anchoredDateFoQty", vesselArrivalReport.getAnchoredDateFoQty());
						vesselArrivalReportMap.put("anchoredDateDoQty", vesselArrivalReport.getAnchoredDateDoQty());
						vesselArrivalReportMap.put("anchoredDateDoDate", vesselArrivalReport.getAnchoredDateDoDate());

						// 5. Anchor Aweigh
						vesselArrivalReportMap.put("anchoredAwayDateFoQty", vesselArrivalReport.getAnchoredAwayDateFoQty());
						vesselArrivalReportMap.put("anchoredAwayDateDoQty", vesselArrivalReport.getAnchoredAwayDateDoQty());
						vesselArrivalReportMap.put("anchoredAwayDateDoDate", vesselArrivalReport.getAnchoredAwayDateDoDate());

						// 6. Pilot On Board
						vesselArrivalReportMap.put("pilotOnBoardDateFoQty", vesselArrivalReport.getPilotOnBoardDateFoQty());
						vesselArrivalReportMap.put("pilotOnBoardDateDoQty", vesselArrivalReport.getPilotOnBoardDateDoQty());
						vesselArrivalReportMap.put("pilotOnBoardDateDoDate", vesselArrivalReport.getPilotOnBoardDateDoDate());

						// 7. Berthing POB
						vesselArrivalReportMap.put("berthingPobDate", vesselArrivalReport.getBerthingPobDate());
						vesselArrivalReportMap.put("berthingPobFoQty", vesselArrivalReport.getBerthingPobFoQty());
						vesselArrivalReportMap.put("berthingPobDoQty", vesselArrivalReport.getBerthingPobDoQty());
						vesselArrivalReportMap.put("berthingPobDoDate", vesselArrivalReport.getBerthingPobDoDate());

						// 8. Berthed ON
						vesselArrivalReportMap.put("birthedOnDateFoQty", vesselArrivalReport.getBirthedOnDateFoQty());
						vesselArrivalReportMap.put("birthedOnDateDoQty", vesselArrivalReport.getBirthedOnDateDoQty());
						vesselArrivalReportMap.put("birthedOnDateDoDate", vesselArrivalReport.getBirthedOnDateDoDate());

						// 9. All Fast
						vesselArrivalReportMap.put("allFastDate", vesselArrivalReport.getAllFastDate());
						vesselArrivalReportMap.put("allFastFoQty", vesselArrivalReport.getAllFastFoQty());
						vesselArrivalReportMap.put("allFastDoQty", vesselArrivalReport.getAllFastDoQty());
						vesselArrivalReportMap.put("allFastDoDate", vesselArrivalReport.getAllFastDoDate());

						// 10. Pilot Away
						vesselArrivalReportMap.put("pilotAwayFoQty", vesselArrivalReport.getPilotAwayFoQty());
						vesselArrivalReportMap.put("pilotAwayDoQty", vesselArrivalReport.getPilotAwayDoQty());
						vesselArrivalReportMap.put("pilotAwayDoDate", vesselArrivalReport.getPilotAwayDoDate());
			
			int noOfTugs = 0;
			if ((vesselArrivalReport.getTug1Hour() != null && !vesselArrivalReport.getTug1Hour().isEmpty() && !vesselArrivalReport.getTug1Hour().equals("00"))
					|| (vesselArrivalReport.getTug1Min() != null && !vesselArrivalReport.getTug1Min().isEmpty() && !vesselArrivalReport.getTug1Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug2Hour() != null && !vesselArrivalReport.getTug2Hour().isEmpty() && !vesselArrivalReport.getTug2Hour().equals("00"))
					|| (vesselArrivalReport.getTug2Min() != null && !vesselArrivalReport.getTug2Min().isEmpty() && !vesselArrivalReport.getTug2Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug3Hour() != null && !vesselArrivalReport.getTug3Hour().isEmpty() && !vesselArrivalReport.getTug3Hour().equals("00"))
					|| (vesselArrivalReport.getTug3Min() != null && !vesselArrivalReport.getTug3Min().isEmpty() && !vesselArrivalReport.getTug3Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug4Hour() != null && !vesselArrivalReport.getTug4Hour().isEmpty() && !vesselArrivalReport.getTug4Hour().equals("00"))
					|| (vesselArrivalReport.getTug4Min() != null && !vesselArrivalReport.getTug4Min().isEmpty() && !vesselArrivalReport.getTug4Min().equals("00"))) {
				noOfTugs++;
			}

			vesselArrivalReport.setNoOfTugs(noOfTugs + "");
			vesselArrivalReportMap.put("noOfTugs", noOfTugs);
			String totalTugBerthingTime = totalBerthingHourMins(vesselArrivalReport);
			vesselArrivalReportMap.put("tugBerthingTime", totalTugBerthingTime);

			if (vesselArrivalReport.getArrivalId() != null) {

				UserLog userLog = userlogDao.userLogForInsert(vesselArrivalReport, "B" + vesselArrivalReport.getArrivalId(), vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(vesselArrivalReport, userLog, null);

			}
			int countvendor =0;
			if(userDetails.isAgent()){
			 countvendor = jdbcTemplate
					.queryForObject(VesselArrivalReportQueryUtil.GET_VENDOR_MAPPING_COUNT, new Object[] { vesselArrivalReport.getCreatedBy() }, Integer.class);
			}else{
				countvendor =1;
			}
			if (countvendor > 0) {
				namedParameterJdbcTemplate.update(VesselArrivalReportQueryUtil.INSERT_VESSEL_ARRIVAL_HDR_CR, vesselArrivalReportMap);

				crreqid = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_LAST_ID, Integer.class);
				resultBean.setCrreqid(crreqid);
				int count = jdbcTemplate.update(VesselArrivalReportQueryUtil.UPDATE_APROVE_STATUS_PENDING_for_level, new Object[] { crreqid });

				if (vesselArrivalReport.getArrivalId() != null) {

					UserLog userLog = userlogDao.userLogForInsert(vesselArrivalReport, vesselArrivalReport.getArrivalId(), vesselArrivalReport.getCreatedBy());
					auditLogDao.auditLogForInsert(vesselArrivalReport, userLog, null);

				}

				List<ArrivalBunkerTypeBean> bunkerTypeList = vesselArrivalReport.getBunkerTypeList();
				for (ArrivalBunkerTypeBean bunkerType : bunkerTypeList) {
					bunkerType.setArrivalRptId(vesselArrivalReport.getArrivalId());
					UserLog userLog = userlogDao.userLogForInsert(bunkerType, "B" + vesselArrivalReport.getArrivalId() + ',' + bunkerType.getBunkerId(),
							vesselArrivalReport.getCreatedBy());
					auditLogDao.auditLogForInsert(bunkerType, userLog, vesselArrivalReport.getArrivalId());

					Double quantityRate = null;
					if (bunkerType.getQuantityRate() != null && !bunkerType.getQuantityRate().isEmpty()) {
						quantityRate = Double.valueOf(bunkerType.getQuantityRate());
					}

					jdbcTemplate.update(VesselArrivalReportQueryUtil.INSERT_VESSEL_ROB_DTL_CR, crreqid, vesselArrivalReport.getArrivalIdCR(), bunkerType.getBunkerId(),
							quantityRate);

					userLog = userlogDao.userLogForInsert(bunkerType, vesselArrivalReport.getArrivalId() + ',' + bunkerType.getBunkerId(), vesselArrivalReport.getCreatedBy());
					auditLogDao.auditLogForInsert(bunkerType, userLog, vesselArrivalReport.getArrivalId());
				}
				
				if (vesselArrivalReport.getAdditionalTugUsed().equalsIgnoreCase("YES") && vesselArrivalReport.getTugsMand() != null) {

					jdbcTemplate.update(VesselArrivalReportQueryUtil.INSERT_TUGS_Mandatory_CR_REQ,
							vesselArrivalReport.getArrivalId(),crreqid, vesselArrivalReport.getTugsMand().getMandTugsUsed(),vesselArrivalReport.getTugsMand().getIsBowThrustOpr(),
							vesselArrivalReport.getTugsMand().getBowThrustUsed(),vesselArrivalReport.getTugsMand().getMandRemarks());

				}

				/*
				 * if ("1".equalsIgnoreCase(vesselArrivalReport.getPortSeq())){
				 * 
				 * int CheckvoyCount=0; int CheckPinCount=0; String
				 * prevoyage=""; String emailId =""; List<Map<String, Object>>
				 * voyCount = jdbcTemplate
				 * .queryForList(VesselArrivalReportQueryUtil.CheckVoyageCount,
				 * new Object[] { vesselArrivalReport.getVoyageId()}); for (Map
				 * row : voyCount) { CheckvoyCount =
				 * Integer.parseInt(String.valueOf( row.get("cnt"))); }
				 * 
				 * if (CheckvoyCount > 0) { List<Map<String, Object>> pinCount =
				 * jdbcTemplate
				 * .queryForList(VesselArrivalReportQueryUtil.CheckPinCount, new
				 * Object[] { vesselArrivalReport.getVoyageId() }); for (Map
				 * row1 : pinCount) { CheckPinCount =
				 * Integer.parseInt(String.valueOf(row1.get("cnt"))); } }
				 * 
				 * if(CheckPinCount >0 ){
				 * 
				 * List<Map<String, Object>> preVoy =
				 * jdbcTemplate.queryForList(VesselArrivalReportQueryUtil
				 * .getPreVoyage, new Object[] {
				 * vesselArrivalReport.getVoyageId() }); for (Map row2 : preVoy)
				 * { prevoyage = String.valueOf(row2.get("pre_voyage")) ; }
				 * 
				 * List<Map<String, Object>> email_id =
				 * jdbcTemplate.queryForList(ActualVoyageQueryUtil.getEmail, new
				 * Object[] { prevoyage }); for (Map row2 : email_id) { emailId
				 * = String.valueOf(row2.get("email_id")) ; }
				 * 
				 * ActualVoyageDAOImpl.mailNotify(prevoyage,emailId,
				 * "Arrival Report"); } }
				 */
				resultBean.setSuccess(true);

			} else {
				resultBean.setSuccess(false);
				resultBean.setMessage("Payer not mapped for this agent");
			}

		} catch (Exception ex) {
			resultBean.setSuccess(false);
			ex.printStackTrace();
		}
		return resultBean;
	}

	private String generateVesselArrivalId() {
		String arrivalId = "";
		try {
			arrivalId = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GENERATE_VESSEL_REPORT_ARRIVAL_ID, String.class);
		} catch (Exception ex) {
			throw ex;
		}
		return arrivalId;
	}

	private String generateVesselArrivalIdCR() {
		String arrivalId = "";
		try {
			arrivalId = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GENERATE_VESSEL_REPORT_ARRIVAL_CR_ID, String.class);
		} catch (Exception ex) {
			throw ex;
		}
		return arrivalId;
	}

	@Override
	public VesselArrivalReportBean getVesselArrivalReport(String vesselArrivalid) {
		VesselArrivalReportBean arrivalReport = null;
		try {
			arrivalReport = editVesselArrivalReportHeader(vesselArrivalid);
			arrivalReport.setBunkerTypeList(getBunkerTypeList(vesselArrivalid));
			arrivalReport.setTugsMand(MandatoryTugs(vesselArrivalid,0));
		} catch (Exception ex) {
			ex.printStackTrace();
			throw ex;
		}
		return arrivalReport;
	}

	public VesselArrivalReportBean getVesselArrivalReportcrreq(String vesselArrivalid) {
		VesselArrivalReportBean arrivalReport = null;
		try {
			arrivalReport = editVesselArrivalReportHeaderCRREQ(vesselArrivalid);
			arrivalReport.setBunkerTypeList(getBunkerTypeListcrreq(arrivalReport.getRowId()));
			arrivalReport.setTugsMand(MandatoryTugs(vesselArrivalid,arrivalReport.getRowId()));
		} catch (Exception ex) {
			ex.printStackTrace();
			throw ex;
		}
		return arrivalReport;
	}
	
	private MandatoryTugsUsedBean MandatoryTugs(String vesselArrivalid, Integer crreqid) {
	    MandatoryTugsUsedBean objBean = new MandatoryTugsUsedBean();
	    try {
	        if(crreqid == 0) {
	            objBean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_TUGS_Mandatory, new BeanPropertyRowMapper<>(MandatoryTugsUsedBean.class), vesselArrivalid);
	        } else {
	            objBean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_TUGS_Mandatory_CR_REQ, new BeanPropertyRowMapper<>(MandatoryTugsUsedBean.class), crreqid);
	        }
	    } catch(org.springframework.dao.EmptyResultDataAccessException e) {
	        System.out.println("No mandatory tugs found for vesselArrivalid: " + vesselArrivalid);
	    } catch(Exception e) {
	        e.printStackTrace();
	    }
	    return objBean;
	}

	private List<ArrivalBunkerTypeBean> getBunkerTypeList(String vesselArrivalid) {
		List<ArrivalBunkerTypeBean> bunkerTypeList = null;
		try {
			bunkerTypeList = jdbcTemplate.query(VesselArrivalReportQueryUtil.SELECT_BUNKER_TYPE_BY_ARRIVAL_ID, new BeanPropertyRowMapper<>(
					ArrivalBunkerTypeBean.class), vesselArrivalid, vesselArrivalid);
		} catch (Exception e) {
			throw e;
		}
		return bunkerTypeList;
	}

	private List<ArrivalBunkerTypeBean> getBunkerTypeListcrreq(Integer vesselArrivalid) {
		List<ArrivalBunkerTypeBean> bunkerTypeList = null;
		try {
			bunkerTypeList = jdbcTemplate.query(VesselArrivalReportQueryUtil.SELECT_BUNKER_TYPE_BY_ARRIVAL_ID_cr_req, new BeanPropertyRowMapper<>(
					ArrivalBunkerTypeBean.class), vesselArrivalid);
		} catch (Exception e) {
			throw e;
		}
		return bunkerTypeList;
	}

	private VesselArrivalReportBean editVesselArrivalReportHeader(String vesselArrivalid) {
		VesselArrivalReportBean arrivalReport = null;
		try {
			Map<String, Object> map = jdbcTemplate.queryForMap(VesselArrivalReportQueryUtil.SELECT_ARRIVAL_REPORT_BY_ID, vesselArrivalid);

			if (map != null) {
				arrivalReport = new VesselArrivalReportBean();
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
				if (map.get("holiday") != null) {
					arrivalReport.setHoliday(map.get("holiday").toString().trim());
				}
				
				if (map.get("tugOvertime") != null) {
					arrivalReport.setTugOvertime(map.get("tugOvertime").toString().trim());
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
				if (map.get("pilotHrs") != null) {
					arrivalReport.setPilotHrs(Integer.parseInt(map.get("pilotHrs").toString().trim()));
				} else {
					arrivalReport.setPilotHrs(null);
				}
				if (map.get("tug1hp") != null) {
					arrivalReport.setTug1hp(Double.valueOf(map.get("tug1hp").toString().trim()));
				} else {
					arrivalReport.setTug1hp(null);
				}
				if (map.get("tug2hp") != null) {
					arrivalReport.setTug2hp(Double.valueOf(map.get("tug2hp").toString().trim()));
				} else {
					arrivalReport.setTug2hp(null);
				}
				if (map.get("tug3hp") != null) {
					arrivalReport.setTug3hp(Double.valueOf(map.get("tug3hp").toString().trim()));
				} else {
					arrivalReport.setTug3hp(null);
				}
				if (map.get("tug4hp") != null) {
					arrivalReport.setTug4hp(Double.valueOf(map.get("tug4hp").toString().trim()));
				} else {
					arrivalReport.setTug4hp(null);
				}
				if (map.get("dieselPrice") != null) {
					arrivalReport.setDieselPrice(map.get("dieselPrice").toString().trim());
				} else {
					arrivalReport.setDieselPrice(null);
				}
				if (map.get("firstLineAshore") != null) {
					arrivalReport.setFirstLineAshore(map.get("firstLineAshore").toString().trim());
				}
				if (map.get("arrivalSpeedBoatHrs") != null) {
					arrivalReport.setArrivalSpeedBoatHrs(map.get("arrivalSpeedBoatHrs").toString().trim());
				} else {
					arrivalReport.setArrivalSpeedBoatHrs(null);
				}
				if (map.get("nsdIdleBerthDate") != null) {
					arrivalReport.setNsdIdleBerthDate(map.get("nsdIdleBerthDate").toString().trim());
				}
				if (map.get("nsdIdleUnBerthDate") != null) {
					arrivalReport.setNsdIdleUnberthDate(map.get("nsdIdleUnBerthDate").toString().trim());
				}
				if (map.get("wfm") != null) {
					arrivalReport.setWfm(map.get("wfm").toString().trim());
				}
				
				if (map.get("wdu") != null) {
					arrivalReport.setWdu(map.get("wdu").toString().trim());
				}
				
				if (map.get("wmv") != null) {
					arrivalReport.setWmv(map.get("wmv").toString().trim());
				}
				
				if (map.get("numberOfRopesUsed") != null) {
					arrivalReport.setNumberOfRopesUsed(map.get("numberOfRopesUsed").toString().trim());
				}
				
				if (map.get("additionalTugUsed") != null) {
					arrivalReport.setAdditionalTugUsed(map.get("additionalTugUsed").toString().trim());
				}
				
				if (map.get("neapingPriority") != null) {
					arrivalReport.setNeapingPriority(map.get("neapingPriority").toString().trim());
				}		
				
				if (map.get("harbourDateFoQty") != null) arrivalReport.setHarbourDateFoQty(map.get("harbourDateFoQty").toString().trim());
				if (map.get("harbourDateDoQty") != null) arrivalReport.setHarbourDateDoQty(map.get("harbourDateDoQty").toString().trim());
				if (map.get("harbourDateDoDate") != null) arrivalReport.setHarbourDateDoDate(map.get("harbourDateDoDate").toString().trim());

				// 2. Pilot Station
				if (map.get("pilotStationDateFoQty") != null) arrivalReport.setPilotStationDateFoQty(map.get("pilotStationDateFoQty").toString().trim());
				if (map.get("pilotStationDateDoQty") != null) arrivalReport.setPilotStationDateDoQty(map.get("pilotStationDateDoQty").toString().trim());
				if (map.get("pilotStationDateDoDate") != null) arrivalReport.setPilotStationDateDoDate(map.get("pilotStationDateDoDate").toString().trim());

				// 3. Anchor Drop
				if (map.get("anchorDropDate") != null) arrivalReport.setAnchorDropDate(map.get("anchorDropDate").toString().trim());
				if (map.get("anchorDropFoQty") != null) arrivalReport.setAnchorDropFoQty(map.get("anchorDropFoQty").toString().trim());
				if (map.get("anchorDropDoQty") != null) arrivalReport.setAnchorDropDoQty(map.get("anchorDropDoQty").toString().trim());
				if (map.get("anchorDropDoDate") != null) arrivalReport.setAnchorDropDoDate(map.get("anchorDropDoDate").toString().trim());

				// 4. Anchored ON
				if (map.get("anchoredDateFoQty") != null) arrivalReport.setAnchoredDateFoQty(map.get("anchoredDateFoQty").toString().trim());
				if (map.get("anchoredDateDoQty") != null) arrivalReport.setAnchoredDateDoQty(map.get("anchoredDateDoQty").toString().trim());
				if (map.get("anchoredDateDoDate") != null) arrivalReport.setAnchoredDateDoDate(map.get("anchoredDateDoDate").toString().trim());

				// 5. Anchor Aweigh
				if (map.get("anchoredAwayDateFoQty") != null) arrivalReport.setAnchoredAwayDateFoQty(map.get("anchoredAwayDateFoQty").toString().trim());
				if (map.get("anchoredAwayDateDoQty") != null) arrivalReport.setAnchoredAwayDateDoQty(map.get("anchoredAwayDateDoQty").toString().trim());
				if (map.get("anchoredAwayDateDoDate") != null) arrivalReport.setAnchoredAwayDateDoDate(map.get("anchoredAwayDateDoDate").toString().trim());

				// 6. Pilot On Board
				if (map.get("pilotOnBoardDateFoQty") != null) arrivalReport.setPilotOnBoardDateFoQty(map.get("pilotOnBoardDateFoQty").toString().trim());
				if (map.get("pilotOnBoardDateDoQty") != null) arrivalReport.setPilotOnBoardDateDoQty(map.get("pilotOnBoardDateDoQty").toString().trim());
				if (map.get("pilotOnBoardDateDoDate") != null) arrivalReport.setPilotOnBoardDateDoDate(map.get("pilotOnBoardDateDoDate").toString().trim());

				// 7. Berthing POB
				if (map.get("berthingPobDate") != null) arrivalReport.setBerthingPobDate(map.get("berthingPobDate").toString().trim());
				if (map.get("berthingPobFoQty") != null) arrivalReport.setBerthingPobFoQty(map.get("berthingPobFoQty").toString().trim());
				if (map.get("berthingPobDoQty") != null) arrivalReport.setBerthingPobDoQty(map.get("berthingPobDoQty").toString().trim());
				if (map.get("berthingPobDoDate") != null) arrivalReport.setBerthingPobDoDate(map.get("berthingPobDoDate").toString().trim());

				// 8. Berthed ON
				if (map.get("birthedOnDateFoQty") != null) arrivalReport.setBirthedOnDateFoQty(map.get("birthedOnDateFoQty").toString().trim());
				if (map.get("birthedOnDateDoQty") != null) arrivalReport.setBirthedOnDateDoQty(map.get("birthedOnDateDoQty").toString().trim());
				if (map.get("birthedOnDateDoDate") != null) arrivalReport.setBirthedOnDateDoDate(map.get("birthedOnDateDoDate").toString().trim());

				// 9. All Fast
				if (map.get("allFastDate") != null) arrivalReport.setAllFastDate(map.get("allFastDate").toString().trim());
				if (map.get("allFastFoQty") != null) arrivalReport.setAllFastFoQty(map.get("allFastFoQty").toString().trim());
				if (map.get("allFastDoQty") != null) arrivalReport.setAllFastDoQty(map.get("allFastDoQty").toString().trim());
				if (map.get("allFastDoDate") != null) arrivalReport.setAllFastDoDate(map.get("allFastDoDate").toString().trim());

				// 10. Pilot Away
				if (map.get("pilotAwayFoQty") != null) arrivalReport.setPilotAwayFoQty(map.get("pilotAwayFoQty").toString().trim());
				if (map.get("pilotAwayDoQty") != null) arrivalReport.setPilotAwayDoQty(map.get("pilotAwayDoQty").toString().trim());
				if (map.get("pilotAwayDoDate") != null) arrivalReport.setPilotAwayDoDate(map.get("pilotAwayDoDate").toString().trim());

			}
			Map<String, Object> vesselMap = jdbcTemplate.queryForMap(VesselArrivalReportQueryUtil.SELECT_VESSEL_BY_CODE, arrivalReport.getVesselCode());
			if (vesselMap.get("vessel_name") != null) {
				arrivalReport.setVesselName(vesselMap.get("vessel_name").toString());
			}
			Map<String, Object> portMap = jdbcTemplate.queryForMap(VesselArrivalReportQueryUtil.SELECT_PORT_BY_CODE, arrivalReport.getPortCode());
			if (portMap.get("port_name") != null) {
				arrivalReport.setPort(arrivalReport.getPortSeq() + " - " + portMap.get("port_name").toString().trim());
			}
			int goApprovedcount = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_GO_COUNT, arrivalReport.getVoyageId());
			int foApprovedcount = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_FO_COUNT, arrivalReport.getVoyageId());
			if (goApprovedcount > 0) {
				arrivalReport.setGoStatus("A");
			}
			if (foApprovedcount > 0) {
				arrivalReport.setFoStatus("A");
			}
			if (arrivalReport.getPortSeq() != null && !arrivalReport.getPortSeq().isEmpty() && arrivalReport.getPortSeq().equalsIgnoreCase("1")) {
				Integer countStat = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.checkPrevVoyageClose, Integer.class, arrivalReport.getVoyageId());
				if (countStat > 0) {
					String prevVoyClosingDate = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.getPrevVoyageClosingDate, String.class, arrivalReport.getVoyageId());
					arrivalReport.setPrevVoyageClosed(true);
					arrivalReport.setPrevVoyageClosingDate(prevVoyClosingDate);

					// closing qty is needed on edit too, for the Actual Voyage bunker check on Update
					List<Map<String, Object>> beanInner = jdbcTemplate.queryForList(VesselArrivalReportQueryUtil.getPrevVoyageBunkerQty, arrivalReport.getVoyageId());
					for (Map closingRow : beanInner) {
						if (closingRow.get("from_fo") != null) {
							arrivalReport.setPrevVoyClosingFOQty(Double.parseDouble(closingRow.get("from_fo").toString()));
						}

						if (closingRow.get("from_do") != null) {
							arrivalReport.setPrevVoyClosingGOQty(Double.parseDouble(closingRow.get("from_do").toString()));
						}

						if (closingRow.get("from_vlsfo") != null) {
							arrivalReport.setPrevVoyClosingVLSFOQty(Double.parseDouble(closingRow.get("from_vlsfo").toString()));
						}

						if (closingRow.get("from_lsmgo") != null) {
							arrivalReport.setPrevVoyClosingLSMGOQty(Double.parseDouble(closingRow.get("from_lsmgo").toString()));
						}
					}
				}

			} else {
				arrivalReport.setPrevVoyageClosed(false);
			}
		} catch (Exception e) {
			throw e;
		}
		return arrivalReport;
	}

	@SuppressWarnings("deprecation")
	private VesselArrivalReportBean editVesselArrivalReportHeaderCRREQ(String vesselArrivalid) {
		VesselArrivalReportBean arrivalReport = null;
		try {
			Map<String, Object> map = jdbcTemplate.queryForMap(VesselArrivalReportQueryUtil.SELECT_ARRIVAL_REPORT_BY_ID_CR_REQ, vesselArrivalid);

			if (map != null) {
				arrivalReport = new VesselArrivalReportBean();

				if (map.get("rowId") != null) {
					String rowid = (map.get("rowId").toString().trim());
					arrivalReport.setRowId(Integer.parseInt(rowid));
				}
				if (map.get("arrivalId") != null) {
					arrivalReport.setArrivalId(map.get("arrivalId").toString().trim());
				}
				if (map.get("cost") != null) {
					String cost = (map.get("cost").toString());
					arrivalReport.setCost(Double.parseDouble(cost));
				}
				if (map.get("cntype") != null) {
					arrivalReport.setCntype(map.get("cntype").toString().trim());
				}
				if (map.get("remarks_first_approval") != null) {
					arrivalReport.setRemarks_first_approval(map.get("remarks_first_approval").toString().trim());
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
				if (map.get("tugOvertime") != null) {
					arrivalReport.setTugOvertime(map.get("tugOvertime").toString().trim());
				}
				
				if (map.get("holiday") != null) {
					arrivalReport.setHoliday(map.get("holiday").toString().trim());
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
				if (map.get("pilotHrs") != null) {
					arrivalReport.setPilotHrs(Integer.parseInt(map.get("pilotHrs").toString().trim()));
				} else {
					arrivalReport.setPilotHrs(null);
				}
				if (map.get("tug1hp") != null) {
					arrivalReport.setTug1hp(Double.valueOf(map.get("tug1hp").toString().trim()));
				} else {
					arrivalReport.setTug1hp(null);
				}
				if (map.get("tug2hp") != null) {
					arrivalReport.setTug2hp(Double.valueOf(map.get("tug2hp").toString().trim()));
				} else {
					arrivalReport.setTug2hp(null);
				}
				if (map.get("tug3hp") != null) {
					arrivalReport.setTug3hp(Double.valueOf(map.get("tug3hp").toString().trim()));
				} else {
					arrivalReport.setTug3hp(null);
				}
				if (map.get("tug4hp") != null) {
					arrivalReport.setTug4hp(Double.valueOf(map.get("tug4hp").toString().trim()));
				} else {
					arrivalReport.setTug4hp(null);
				}
				if(map.get("dieselPrice") != null) {
					arrivalReport.setDieselPrice(map.get("dieselPrice").toString().trim());
			    }else{
					arrivalReport.setDieselPrice(null);
				}
				if (map.get("firstLineAshore") != null) {
					arrivalReport.setFirstLineAshore(map.get("firstLineAshore").toString().trim());
				}
				if(map.get("arrivalSpeedBoatHrs") != null) {
					arrivalReport.setArrivalSpeedBoatHrs(map.get("arrivalSpeedBoatHrs").toString().trim());
			    }else{
					arrivalReport.setArrivalSpeedBoatHrs(null);
				}
				if (map.get("nsdIdleBerthDate") != null) {
					arrivalReport.setNsdIdleBerthDate(map.get("nsdIdleBerthDate").toString().trim());
				}
				if (map.get("nsdIdleUnBerthDate") != null) {
					arrivalReport.setNsdIdleUnberthDate(map.get("nsdIdleUnBerthDate").toString().trim());
				}
				if (map.get("numberOfRopesUsed") != null) {
					arrivalReport.setNumberOfRopesUsed(map.get("numberOfRopesUsed").toString().trim());
				}
				if (map.get("additionalTugUsed") != null) {
					arrivalReport.setAdditionalTugUsed(map.get("additionalTugUsed").toString().trim());
				}
				if (map.get("neapingPriority") != null) {
					arrivalReport.setNeapingPriority(map.get("neapingPriority").toString().trim());
				}
				if (map.get("harbourDateFoQty") != null) arrivalReport.setHarbourDateFoQty(map.get("harbourDateFoQty").toString().trim());
				if (map.get("harbourDateDoQty") != null) arrivalReport.setHarbourDateDoQty(map.get("harbourDateDoQty").toString().trim());
				if (map.get("harbourDateDoDate") != null) arrivalReport.setHarbourDateDoDate(map.get("harbourDateDoDate").toString().trim());

				if (map.get("pilotStationDateFoQty") != null) arrivalReport.setPilotStationDateFoQty(map.get("pilotStationDateFoQty").toString().trim());
				if (map.get("pilotStationDateDoQty") != null) arrivalReport.setPilotStationDateDoQty(map.get("pilotStationDateDoQty").toString().trim());
				if (map.get("pilotStationDateDoDate") != null) arrivalReport.setPilotStationDateDoDate(map.get("pilotStationDateDoDate").toString().trim());

				if (map.get("anchorDropDate") != null) arrivalReport.setAnchorDropDate(map.get("anchorDropDate").toString().trim());
				if (map.get("anchorDropFoQty") != null) arrivalReport.setAnchorDropFoQty(map.get("anchorDropFoQty").toString().trim());
				if (map.get("anchorDropDoQty") != null) arrivalReport.setAnchorDropDoQty(map.get("anchorDropDoQty").toString().trim());
				if (map.get("anchorDropDoDate") != null) arrivalReport.setAnchorDropDoDate(map.get("anchorDropDoDate").toString().trim());

				if (map.get("anchoredDateFoQty") != null) arrivalReport.setAnchoredDateFoQty(map.get("anchoredDateFoQty").toString().trim());
				if (map.get("anchoredDateDoQty") != null) arrivalReport.setAnchoredDateDoQty(map.get("anchoredDateDoQty").toString().trim());
				if (map.get("anchoredDateDoDate") != null) arrivalReport.setAnchoredDateDoDate(map.get("anchoredDateDoDate").toString().trim());

				if (map.get("anchoredAwayDateFoQty") != null) arrivalReport.setAnchoredAwayDateFoQty(map.get("anchoredAwayDateFoQty").toString().trim());
				if (map.get("anchoredAwayDateDoQty") != null) arrivalReport.setAnchoredAwayDateDoQty(map.get("anchoredAwayDateDoQty").toString().trim());
				if (map.get("anchoredAwayDateDoDate") != null) arrivalReport.setAnchoredAwayDateDoDate(map.get("anchoredAwayDateDoDate").toString().trim());

				if (map.get("pilotOnBoardDateFoQty") != null) arrivalReport.setPilotOnBoardDateFoQty(map.get("pilotOnBoardDateFoQty").toString().trim());
				if (map.get("pilotOnBoardDateDoQty") != null) arrivalReport.setPilotOnBoardDateDoQty(map.get("pilotOnBoardDateDoQty").toString().trim());
				if (map.get("pilotOnBoardDateDoDate") != null) arrivalReport.setPilotOnBoardDateDoDate(map.get("pilotOnBoardDateDoDate").toString().trim());

				if (map.get("berthingPobDate") != null) arrivalReport.setBerthingPobDate(map.get("berthingPobDate").toString().trim());
				if (map.get("berthingPobFoQty") != null) arrivalReport.setBerthingPobFoQty(map.get("berthingPobFoQty").toString().trim());
				if (map.get("berthingPobDoQty") != null) arrivalReport.setBerthingPobDoQty(map.get("berthingPobDoQty").toString().trim());
				if (map.get("berthingPobDoDate") != null) arrivalReport.setBerthingPobDoDate(map.get("berthingPobDoDate").toString().trim());

				if (map.get("birthedOnDateFoQty") != null) arrivalReport.setBirthedOnDateFoQty(map.get("birthedOnDateFoQty").toString().trim());
				if (map.get("birthedOnDateDoQty") != null) arrivalReport.setBirthedOnDateDoQty(map.get("birthedOnDateDoQty").toString().trim());
				if (map.get("birthedOnDateDoDate") != null) arrivalReport.setBirthedOnDateDoDate(map.get("birthedOnDateDoDate").toString().trim());

				if (map.get("allFastDate") != null) arrivalReport.setAllFastDate(map.get("allFastDate").toString().trim());
				if (map.get("allFastFoQty") != null) arrivalReport.setAllFastFoQty(map.get("allFastFoQty").toString().trim());
				if (map.get("allFastDoQty") != null) arrivalReport.setAllFastDoQty(map.get("allFastDoQty").toString().trim());
				if (map.get("allFastDoDate") != null) arrivalReport.setAllFastDoDate(map.get("allFastDoDate").toString().trim());

				if (map.get("pilotAwayFoQty") != null) arrivalReport.setPilotAwayFoQty(map.get("pilotAwayFoQty").toString().trim());
				if (map.get("pilotAwayDoQty") != null) arrivalReport.setPilotAwayDoQty(map.get("pilotAwayDoQty").toString().trim());
				if (map.get("pilotAwayDoDate") != null) arrivalReport.setPilotAwayDoDate(map.get("pilotAwayDoDate").toString().trim());
			}
			Map<String, Object> vesselMap = jdbcTemplate.queryForMap(VesselArrivalReportQueryUtil.SELECT_VESSEL_BY_CODE, arrivalReport.getVesselCode());
			if (vesselMap.get("vessel_name") != null) {
				arrivalReport.setVesselName(vesselMap.get("vessel_name").toString());
			}
			Map<String, Object> portMap = jdbcTemplate.queryForMap(VesselArrivalReportQueryUtil.SELECT_PORT_BY_CODE, arrivalReport.getPortCode());
			if (portMap.get("port_name") != null) {
				arrivalReport.setPort(arrivalReport.getPortSeq() + " - " + portMap.get("port_name").toString().trim());
			}
			int goApprovedcount = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_GO_COUNT, arrivalReport.getVoyageId());
			int foApprovedcount = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_FO_COUNT, arrivalReport.getVoyageId());
			if (goApprovedcount > 0) {
				arrivalReport.setGoStatus("A");
			}
			if (foApprovedcount > 0) {
				arrivalReport.setFoStatus("A");
			}
		} catch (Exception e) {
			throw e;
		}
		return arrivalReport;
	}

	@Override
	public VesselArrivalReportResultBean deleteVesselarrival(String arrivalId, String userId) {
		VesselArrivalReportResultBean vesselArrivalReport = new VesselArrivalReportResultBean();
		try {

			VesselArrivalReportBean oldArrivalReport = editVesselArrivalReportHeader(arrivalId);

			List<ArrivalBunkerTypeBean> oldBunkerTypeList = getBunkerTypeList(arrivalId);

			jdbcTemplate.update(VesselArrivalReportQueryUtil.DELETE_VESSEL_ROB_BUNKER, arrivalId);
			
			jdbcTemplate.update(VesselArrivalReportQueryUtil.DELETE_Tugs_Mandatory, arrivalId);

			jdbcTemplate.update(VesselArrivalReportQueryUtil.DELETE_VESSEL_ARRIVAL, arrivalId);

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
	public VesselArrivalReportResultBean updateVesselArrivalReport(VesselArrivalReportBean vesselArrivalReport) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		// final Email email = new Email();
		StringBuffer sb = new StringBuffer();
		String emailId = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			VesselArrivalReportBean oldArrivalReport = editVesselArrivalReportHeader(vesselArrivalReport.getArrivalId());
			int noOfTugs = 0;
			if ((vesselArrivalReport.getTug1Hour() != null && !vesselArrivalReport.getTug1Hour().isEmpty() && !vesselArrivalReport.getTug1Hour().equals("00"))
					|| (vesselArrivalReport.getTug1Min() != null && !vesselArrivalReport.getTug1Min().isEmpty() && !vesselArrivalReport.getTug1Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug2Hour() != null && !vesselArrivalReport.getTug2Hour().isEmpty() && !vesselArrivalReport.getTug2Hour().equals("00"))
					|| (vesselArrivalReport.getTug2Min() != null && !vesselArrivalReport.getTug2Min().isEmpty() && !vesselArrivalReport.getTug2Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug3Hour() != null && !vesselArrivalReport.getTug3Hour().isEmpty() && !vesselArrivalReport.getTug3Hour().equals("00"))
					|| (vesselArrivalReport.getTug3Min() != null && !vesselArrivalReport.getTug3Min().isEmpty() && !vesselArrivalReport.getTug3Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug4Hour() != null && !vesselArrivalReport.getTug4Hour().isEmpty() && !vesselArrivalReport.getTug4Hour().equals("00"))
					|| (vesselArrivalReport.getTug4Min() != null && !vesselArrivalReport.getTug4Min().isEmpty() && !vesselArrivalReport.getTug4Min().equals("00"))) {
				noOfTugs++;
			}
			vesselArrivalReport.setNoOfTugs(noOfTugs + "");
			String totalTugBerthingTime = totalBerthingHourMins(vesselArrivalReport);
			jdbcTemplate.update(VesselArrivalReportQueryUtil.UPDATE_VESSEL_ARRIVAL_REPORT, vesselArrivalReport.getVoyageId(), vesselArrivalReport.getVesselCode(),
					vesselArrivalReport.getPortCode(), vesselArrivalReport.getVesselFlag(), vesselArrivalReport.getHarbourDate(), vesselArrivalReport.getPilotStationDate(),
					vesselArrivalReport.getAnchoredDate(), vesselArrivalReport.getAnchoredAwayDate(), vesselArrivalReport.getPilotOnBoardDate(),
					vesselArrivalReport.getPilotAway(), vesselArrivalReport.getBirthedOnDate(), vesselArrivalReport.getBirthNo(), vesselArrivalReport.getForward(),
					vesselArrivalReport.getAfter(), vesselArrivalReport.getExpectDepartDate(), vesselArrivalReport.getBerthingDelayHour(),
					vesselArrivalReport.getBerthingDelayMin(), vesselArrivalReport.getComments(), vesselArrivalReport.getTug1Hour(), vesselArrivalReport.getTug1Min(),
					vesselArrivalReport.getTug2Hour(), vesselArrivalReport.getTug2Min(), vesselArrivalReport.getTug3Hour(), vesselArrivalReport.getTug3Min(),
					vesselArrivalReport.getTug4Hour(), vesselArrivalReport.getTug4Min(), noOfTugs, totalTugBerthingTime, vesselArrivalReport.getPilotHrs(),vesselArrivalReport.getTug1hp(),
					vesselArrivalReport.getTug2hp(),vesselArrivalReport.getTug3hp(),vesselArrivalReport.getTug4hp(),vesselArrivalReport.getHoliday(),vesselArrivalReport.getTugOvertime(),
					vesselArrivalReport.getDieselPrice(),vesselArrivalReport.getWfm(),vesselArrivalReport.getWdu(),vesselArrivalReport.getWmv(),
					vesselArrivalReport.getFirstLineAshore(),vesselArrivalReport.getArrivalSpeedBoatHrs(),vesselArrivalReport.getNsdIdleBerthDate(),
					vesselArrivalReport.getNsdIdleUnberthDate(),vesselArrivalReport.getNumberOfRopesUsed(),vesselArrivalReport.getAdditionalTugUsed(),
					vesselArrivalReport.getNeapingPriority(),
					vesselArrivalReport.getAnchorDropDate(), vesselArrivalReport.getBerthingPobDate(), vesselArrivalReport.getAllFastDate(),
					vesselArrivalReport.getHarbourDateFoQty(), vesselArrivalReport.getHarbourDateDoQty(), vesselArrivalReport.getHarbourDateDoDate(),
					vesselArrivalReport.getPilotStationDateFoQty(), vesselArrivalReport.getPilotStationDateDoQty(), vesselArrivalReport.getPilotStationDateDoDate(),
					vesselArrivalReport.getAnchorDropFoQty(), vesselArrivalReport.getAnchorDropDoQty(), vesselArrivalReport.getAnchorDropDoDate(),
					vesselArrivalReport.getAnchoredDateFoQty(), vesselArrivalReport.getAnchoredDateDoQty(), vesselArrivalReport.getAnchoredDateDoDate(),
					vesselArrivalReport.getAnchoredAwayDateFoQty(), vesselArrivalReport.getAnchoredAwayDateDoQty(), vesselArrivalReport.getAnchoredAwayDateDoDate(),
					vesselArrivalReport.getPilotOnBoardDateFoQty(), vesselArrivalReport.getPilotOnBoardDateDoQty(), vesselArrivalReport.getPilotOnBoardDateDoDate(),
					vesselArrivalReport.getBerthingPobFoQty(), vesselArrivalReport.getBerthingPobDoQty(), vesselArrivalReport.getBerthingPobDoDate(),
					vesselArrivalReport.getBirthedOnDateFoQty(), vesselArrivalReport.getBirthedOnDateDoQty(), vesselArrivalReport.getBirthedOnDateDoDate(),
					vesselArrivalReport.getAllFastFoQty(), vesselArrivalReport.getAllFastDoQty(), vesselArrivalReport.getAllFastDoDate(),
					vesselArrivalReport.getPilotAwayFoQty(), vesselArrivalReport.getPilotAwayDoQty(), vesselArrivalReport.getPilotAwayDoDate(),
					vesselArrivalReport.getArrivalId());

			if (vesselArrivalReport.getArrivalId() != null) {

				UserLog userLog = userlogDao.userLogForUpdate(oldArrivalReport, vesselArrivalReport, vesselArrivalReport.getArrivalId(), vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForUpdate(oldArrivalReport, vesselArrivalReport, userLog, null);

			}
			/*
			 * String[] tempToEmailId = new String[] {
			 * "vigneshvijycs18@gmail.com" }; String toCCMailIds =
			 * "vigneshvijycs18@gmail.com"; String
			 * ccEmailAddress=" vigneshvijaycs18@gmail.com";
			 * sb.append("<html><body>");
			 * sb.append("<div>Dear Commercial Team,</div><br>");
			 * sb.append("<div style=\"width:100%;color:red;\">"
			 * +" voyage closed through "+" . Still Bunker PIN not generated " +
			 * "</div></body></html>"); email.setBodyHtml(sb.toString());
			 * email.setFromEmailAddress("vigneshvijaycs18@gmail.com");
			 * email.setToEmailAddress(tempToEmailId);
			 * 
			 * 
			 * MailUtility.sendMail(email, "");
			 */
			/*
			 * String a=oldArrivalReport.getBirthNo(); String
			 * b=vesselArrivalReport.getBirthNo(); String
			 * preVoy=a+"Changed to"+b;
			 */

			// String logdes="";
			String email = "test";
			String userid = userDetails.getUserId();
			String email_id = jdbcTemplate.queryForObject(ActualVoyageQueryUtil.mail, new Object[] { userid }, String.class);

			String voyag = vesselArrivalReport.getVoyageId();
			String s = vesselArrivalReport.getPort();
			String port = vesselArrivalReport.getPortCode();
			String b = s.replaceAll("\\s", "");
			String[] c = s.split("-");
			String seq = c[0];

			String voyage = "Voyage:" + " " + voyag + " " + "and" + " " + "Port Sequence:" + b;
			String header = "-" + " " + voyag + " " + "-" + " " + b;
			String preVoy = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.logdescription, new Object[] {}, String.class);
			int count1 = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.count, Integer.class, voyag, seq, seq);
			if (count1 > 0) {
				ActualVoyageDAOImpl.mailNotify1(voyage, preVoy, header, email_id, "Arrival Report");
			}

			List<ArrivalBunkerTypeBean> oldBunkerTypeList = getBunkerTypeList(vesselArrivalReport.getArrivalId());
			jdbcTemplate.update(VesselArrivalReportQueryUtil.DELETE_VESSEL_ROB_BUNKER, vesselArrivalReport.getArrivalId());

			for (ArrivalBunkerTypeBean bunkerType : oldBunkerTypeList) {
				UserLog userLog = userlogDao.userLogForDelete(bunkerType, vesselArrivalReport.getArrivalId() + ',' + bunkerType.getBunkerId(), vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForDelete(bunkerType, userLog, vesselArrivalReport.getArrivalId());
			}

			List<ArrivalBunkerTypeBean> bunkerTypeList = vesselArrivalReport.getBunkerTypeList();

			Long count = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.CHECK_DPT_FLAG, Long.class, vesselArrivalReport.getArrivalId());

			for (ArrivalBunkerTypeBean bunkerType : bunkerTypeList) {
				Double quantityRate = null;
				if (bunkerType.getQuantityRate() != null && !bunkerType.getQuantityRate().isEmpty()) {
					quantityRate = Double.valueOf(bunkerType.getQuantityRate());
				}
				jdbcTemplate.update(VesselArrivalReportQueryUtil.INSERT_VESSEL_ROB_DTL, vesselArrivalReport.getArrivalId(), bunkerType.getBunkerId(), quantityRate);

				UserLog userLog = userlogDao.userLogForInsert(bunkerType, vesselArrivalReport.getArrivalId() + ',' + bunkerType.getBunkerId(), vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselArrivalReport.getArrivalId());

				if (count > 0) {
					jdbcTemplate.update(VesselArrivalReportQueryUtil.UPDATE_DEP_ROB, quantityRate, vesselArrivalReport.getArrivalId(), bunkerType.getBunkerId());
				}
			}
			
			if (vesselArrivalReport.getAdditionalTugUsed().equalsIgnoreCase("YES") && vesselArrivalReport.getTugsMand() != null) {

				jdbcTemplate.update(VesselArrivalReportQueryUtil.UPDATE_TUGS_Mandatory,
						vesselArrivalReport.getTugsMand().getMandTugsUsed(),
						vesselArrivalReport.getTugsMand().getIsBowThrustOpr(),
						vesselArrivalReport.getTugsMand().getBowThrustUsed(),
						vesselArrivalReport.getTugsMand().getMandRemarks(),vesselArrivalReport.getArrivalId());

			}
			
			resultBean.setSuccess(true);
		} catch (Exception e) {
			resultBean.setSuccess(false);
			e.printStackTrace();
			// throw e;
		}
		return resultBean;
	}

	@Override
	public VesselArrivalReportBean getAddDetails(VesselArrivalReportBean arrivalReport) {
		try {

			Map<String, Object> vesselMap = jdbcTemplate.queryForMap(VesselArrivalReportQueryUtil.SELECT_VESSEL_BY_CODE, arrivalReport.getVesselCode());
			if (vesselMap.get("vessel_name") != null) {
				arrivalReport.setVesselName(vesselMap.get("vessel_name").toString());
			}
			if (vesselMap.get("flagofficial_no") != null) {
				arrivalReport.setVesselFlag(vesselMap.get("flagofficial_no").toString());
			}
			if (vesselMap.get("call_sign") != null) {
				arrivalReport.setCallSign(vesselMap.get("call_sign").toString());
			}
			String voyageNo = "";
			if (arrivalReport.getVoyageId() != null && !arrivalReport.getVesselCode().trim().isEmpty()) {
				String voyageArr[] = arrivalReport.getVoyageId().split("-");
				voyageNo = voyageArr[1];
			}
			System.out.println(arrivalReport.getVoyageId() + "=" + arrivalReport.getPortCode());
			List<Map<String, Object>> spcaVAMaps = jdbcTemplate.queryForList(VesselArrivalReportQueryUtil.GET_ARRIVAL_FROM_SPCA, arrivalReport.getVesselCode(), voyageNo, voyageNo,
					arrivalReport.getPortCode());
			for (Map map : spcaVAMaps) {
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
			if (arrivalReport.getPortSeq() != null && !arrivalReport.getPortSeq().isEmpty() && arrivalReport.getPortSeq().equalsIgnoreCase("1")) {
				Integer countStat = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.checkPrevVoyageClose, Integer.class, arrivalReport.getVoyageId());
				if (countStat > 0) {	
					String prevVoyClosingDate = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.getPrevVoyageClosingDate, String.class, arrivalReport.getVoyageId());
					arrivalReport.setPrevVoyageClosed(true);
					arrivalReport.setPrevVoyageClosingDate(prevVoyClosingDate);
					

					List<Map<String, Object>> beanInner = jdbcTemplate.queryForList(VesselArrivalReportQueryUtil.getPrevVoyageBunkerQty, arrivalReport.getVoyageId());
					for (Map map : beanInner) {
						if (map.get("from_fo") != null) {
							arrivalReport.setPrevVoyClosingFOQty(Double.parseDouble(map.get("from_fo").toString()));
						}

						if (map.get("from_do") != null) {
							arrivalReport.setPrevVoyClosingGOQty(Double.parseDouble(map.get("from_do").toString()));
						}

						if (map.get("from_vlsfo") != null) {
							arrivalReport.setPrevVoyClosingVLSFOQty(Double.parseDouble(map.get("from_vlsfo").toString()));
						}

						if (map.get("from_lsmgo") != null) {
							arrivalReport.setPrevVoyClosingLSMGOQty(Double.parseDouble(map.get("from_lsmgo").toString()));
						}

					}
				}

			} else {
				arrivalReport.setPrevVoyageClosed(false);
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return arrivalReport;
	}

	@Override
	public String checkArrivalDtlIsThere(VesselArrivalReportBean arrivalReport) throws SQLException {
		boolean flag = false;
		String alertMsg = null;
		try {
			String vesselCode = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_VESSEL, String.class, arrivalReport.getVesselName(), arrivalReport.getVesselName());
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
				String voyageId = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_VOYAGE_CODE, String.class, arrivalReport.getVoyageId());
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
			polCount = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.CHECK_POL_POD, Long.class, arrivalReport.getVoyageId(), arrivalReport.getPortCode());
			if (polCount > 0) {
				flag = true;
			} else {
				flag = false;
				alertMsg = "The port " + arrivalReport.getPortCode() + " is not available for the voyage " + arrivalReport.getVoyageId() + ". " + "Excel file cannot be uploaded";
			}
		}

		// Check whether the pol is available for the voyage or not
		if (flag) {
			long polCount = 0;
			polCount = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.CHECK_POL_SEQ, Long.class, arrivalReport.getVoyageId(), arrivalReport.getPortCode(),
					Integer.parseInt(arrivalReport.getPortSeq()));
			flag = true;
			if (polCount > 0) {
				flag = true;

			} else {
				flag = false;
				alertMsg = "The Sequence " + arrivalReport.getPortSeq() + " is not available for the Port " + arrivalReport.getPortCode() + ". " + "Excel file cannot be uploaded";
			}

		}
		return alertMsg;
	}

	private String totalBerthingHourMins(VesselArrivalReportBean vesselArrivalReport) {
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
	public double getBunkerDeptFuelQuantity(VesselArrivalReportBean arrivalReport) {
		double deptQuantity = 0;
		int portseq = Integer.parseInt(arrivalReport.getPortSeq());
		try {
			if (portseq > 1) {
				deptQuantity = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_DEPARTURE_QUANTITY, Double.class, arrivalReport.getVoyageId(), (portseq - 1) + "");
			} else {
				String preVoyage = null;
				int preVoyageSeq = 0;
				List<Map<String, Object>> preVoyageMap = jdbcTemplate.queryForList(VesselArrivalReportQueryUtil.SELECT_PREV_VOYAGE_DEPT_QUANTITY, arrivalReport.getVoyageId());
				if (preVoyageMap.size() > 0) {
					for (Map<String, Object> rowsToiterate : preVoyageMap) {
						if (rowsToiterate.get("voyage_id") != null) {
							preVoyage = rowsToiterate.get("voyage_id").toString();
						}
						if (rowsToiterate.get("portSeq") != null) {
							preVoyageSeq = Integer.parseInt(String.valueOf(rowsToiterate.get("portSeq")));
						}
					}
					deptQuantity = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_DEPARTURE_QUANTITY, Double.class, preVoyage, preVoyageSeq + "");
				}
				if (preVoyage == null || preVoyage.isEmpty() || portseq == 0) {
					try {
						deptQuantity = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_ONHIRE_QUANTITY, Double.class, arrivalReport.getVoyageId());
					} catch (Exception ex) {
						deptQuantity = 0;
					}

				}
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return deptQuantity;
	}
	

	@Override
	public double getBunkerROBDeptFuelQuantity(VesselArrivalReportBean arrivalReport, String bunkerTypeID) {
		double deptQuantity = 0;
		int portseq = Integer.parseInt(arrivalReport.getPortSeq());
		try {
			if (portseq > 1) {
				deptQuantity = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_DEPARTURE_QUANTITY_WITH_BUNTYPID, Double.class, bunkerTypeID, bunkerTypeID, bunkerTypeID, arrivalReport.getVoyageId(), (portseq - 1) + "");
			} else {
				String preVoyage = null;
				int preVoyageSeq = 0;
				List<Map<String, Object>> preVoyageMap = jdbcTemplate.queryForList(VesselArrivalReportQueryUtil.SELECT_PREV_VOYAGE_DEPT_QUANTITY, arrivalReport.getVoyageId());
				if (preVoyageMap.size() > 0) {
					for (Map<String, Object> rowsToiterate : preVoyageMap) {
						if (rowsToiterate.get("voyage_id") != null) {
							preVoyage = rowsToiterate.get("voyage_id").toString();
						}
						if (rowsToiterate.get("portSeq") != null) {
							preVoyageSeq = Integer.parseInt(String.valueOf(rowsToiterate.get("portSeq")));
						}
					}
					deptQuantity = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_DEPARTURE_QUANTITY_WITH_BUNTYPID, Double.class, bunkerTypeID, bunkerTypeID, bunkerTypeID, preVoyage, preVoyageSeq + "");
				}
				if (preVoyage == null || preVoyage.isEmpty() || portseq == 0) {
					try {
						deptQuantity = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_ONHIRE_QUANTITY_WITH_BUNTYPID, Double.class, bunkerTypeID, arrivalReport.getVoyageId());
					} catch (Exception ex) {
						deptQuantity = 0;
					}

				}
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return deptQuantity;
	}

	@Override
	public VesselArrivalReportResultBean search(VesselArrivalReportBean vesselPerf) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		List<VesselArrivalReportBean> searchList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String whereCond = "";
			String query = "";
			if (vesselPerf.getVesselCode() != null && vesselPerf.getVesselCode() != "") {
				if (whereCond == "")
					whereCond += " where va.vessel = '" + vesselPerf.getVesselCode() + "' and vd.vessel_name = '" + vesselPerf.getVesselCode() + "'";
				else
					whereCond += " and va.vessel = '" + vesselPerf.getVesselCode() + "' and vd.vessel_name = '" + vesselPerf.getVesselCode() + "'";
			}
			if (vesselPerf.getVoyageCode() != null && vesselPerf.getVoyageCode() != "") {
				if (whereCond == "")
					whereCond += " where vd.voyage_no = '" + vesselPerf.getVoyageCode() + "' ";
				else
					whereCond += " and vd.voyage_no = '" + vesselPerf.getVoyageCode() + "' ";
			}
			if (vesselPerf.getFromDate() != null && vesselPerf.getFromDate() != "") {
				if (whereCond == "")
					whereCond += " where anchored >= to_date('" + vesselPerf.getFromDate() + "','dd/mm/yyyy') and berthed >= to_date('" + vesselPerf.getFromDate()
							+ "','dd/mm/yyyy')";
				else
					whereCond += " and anchored >= to_date('" + vesselPerf.getFromDate() + "','dd/mm/yyyy') and berthed >= to_date('" + vesselPerf.getFromDate()
							+ "','dd/mm/yyyy')";
			}
			if (vesselPerf.getToDate() != null && vesselPerf.getToDate() != "") {
				if (whereCond == "")
					whereCond += " where anchored <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy') and berthed <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy')";
				else
					whereCond += " and anchored <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy') and berthed <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy')";
			}
			
			if (vesselPerf.getPortCodeISO() != null && vesselPerf.getPortCodeISO() != "") {
				if (whereCond == "")
					whereCond += " where GET_PORT_ISO(va.to_port) = '" + vesselPerf.getPortCodeISO() + "'";
				else
					whereCond += " and GET_PORT_ISO(va.to_port) = '" + vesselPerf.getPortCodeISO() + "'";
			}
			if(vesselPerf.getService()!=null && !vesselPerf.getService().isEmpty()){
				if (whereCond == "")
					whereCond += " where (v.sector_id ) in (" + vesselPerf.getService() + ")";
				else
					whereCond += " and (v.sector_id ) in (" + vesselPerf.getService() + ")";
			}
			if(vesselPerf.getVesselOptr()!=null && !vesselPerf.getVesselOptr().isEmpty()){
				if (whereCond == "")
					whereCond += " where (v.vessel_optr ) = '" + vesselPerf.getVesselOptr() + "'";
				else
					whereCond += " and (v.vessel_optr ) = '" + vesselPerf.getVesselOptr() + "'";
			}
			
			// Is agent
			if(userDetails.isAgent()){ 
				if (vesselPerf.getPortCode() != null && vesselPerf.getPortCode() != "") {
					if (whereCond == "")
						whereCond += " where va.to_port = '" + vesselPerf.getPortCode() + "' ";
					else
						whereCond += " and va.to_port = '" + vesselPerf.getPortCode() + "' ";

				}else{
					if (whereCond == "")
						whereCond += " where va.to_port in (" + userDetails.getUserPortStr() + ")"; 
					else
						whereCond += " and va.to_port in (" + userDetails.getUserPortStr() + ")"; 
 				} 	 
			}else{
				if (vesselPerf.getPortCode() != null && vesselPerf.getPortCode() != "") {
					if (whereCond == "")
						whereCond += " where va.to_port = '" + vesselPerf.getPortCode() + "'";
					else
						whereCond += " and va.to_port = '" + vesselPerf.getPortCode() + "'";

				}
			}
			
			query += VesselArrivalReportQueryUtil.GET_LIST_BY_SEARCH + whereCond;
			System.out.println(query);
			searchList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));
			resultBean.setSearchList(searchList);
			resultBean.setMessage("success");
			
			try {
				VesselArrivalReportBean beanLog = new VesselArrivalReportBean();
				auditLogDao.auditLogForInsertList(beanLog, "", "", "Search");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public VesselArrivalReportResultBean searchForRef(VesselArrivalReportBean vesselPerf) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		List<VesselArrivalReportBean> searchList1 = new ArrayList<>();
		List<VesselArrivalReportBean> searchList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String whereCond = "";
			String query = "";
			double productivity = 0;
			if (vesselPerf.getVesselCode() != null && vesselPerf.getVesselCode() != "") {
				if (whereCond == "")
					whereCond += " where va.vessel = '" + vesselPerf.getVesselCode() + "' and vd.vessel_name = '" + vesselPerf.getVesselCode() + "' ";
				else
					whereCond += " and va.vessel = '" + vesselPerf.getVesselCode() + "' and vd.vessel_name = '" + vesselPerf.getVesselCode() + "' ";
			}
			if (vesselPerf.getVoyageCode() != null && vesselPerf.getVoyageCode() != "") {
				if (whereCond == "")
					whereCond += " where vd.voyage_no = '" + vesselPerf.getVoyageCode() + "' ";
				else
					whereCond += " and  vd.voyage_no = '" + vesselPerf.getVoyageCode() + "' ";
			}
			if (vesselPerf.getFromDate() != null && vesselPerf.getFromDate() != "") {
				if (whereCond == "")
					whereCond += " where anchored >= to_date('" + vesselPerf.getFromDate() + "','dd/mm/yyyy') and berthed >= to_date('" + vesselPerf.getFromDate()
							+ "','dd/mm/yyyy') ";
				else
					whereCond += " and anchored >= to_date('" + vesselPerf.getFromDate() + "','dd/mm/yyyy') and berthed >= to_date('" + vesselPerf.getFromDate()
							+ "','dd/mm/yyyy') ";
			}
			if (vesselPerf.getToDate() != null && vesselPerf.getToDate() != "") {
				if (whereCond == "")
					whereCond += " where anchored <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy') and berthed <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy') ";
				else
					whereCond += " and anchored <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy') and berthed <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy') ";
			}
			
			if (vesselPerf.getPortCodeISO() != null && vesselPerf.getPortCodeISO() != "") {
				if (whereCond == "")
					whereCond += " where GET_PORT_ISO(va.to_port)=('" + vesselPerf.getPortCodeISO() + "') ";
				else
					whereCond += " and GET_PORT_ISO(va.to_port) =('" + vesselPerf.getPortCodeISO() + "') ";

			}
			if(vesselPerf.getService()!=null && !vesselPerf.getService().isEmpty()){
				if (whereCond == "")
					whereCond += " where (v.sector_id ) in (" + vesselPerf.getService() + ") ";
				else
					whereCond += " and (v.sector_id ) in (" + vesselPerf.getService() + ") ";
			}
			if(vesselPerf.getVesselOptr()!=null && !vesselPerf.getVesselOptr().isEmpty()){
				if (whereCond == "")
					whereCond += " where (v.vessel_optr ) = '" + vesselPerf.getVesselOptr() + "' ";
				else
					whereCond += " and (v.vessel_optr ) = '" + vesselPerf.getVesselOptr() + "' ";
			}
			
			//is agent
			if(userDetails.isAgent()){ 
				if (vesselPerf.getPortCode() != null && vesselPerf.getPortCode() != "") {
					if (whereCond == "")
						whereCond += " where va.to_port = '" + vesselPerf.getPortCode() + "' ";
					else
						whereCond += " and va.to_port = '" + vesselPerf.getPortCode() + "' ";

				}else{
					if (whereCond == "")
						whereCond += " where va.to_port in (" + userDetails.getUserPortStr() + ")"; 
					else
						whereCond += " and va.to_port in (" + userDetails.getUserPortStr() + ")"; 
 				} 	 
			}else{
				if (vesselPerf.getPortCode() != null && vesselPerf.getPortCode() != "") {
					if (whereCond == "")
						whereCond += " where va.to_port = '" + vesselPerf.getPortCode() + "'";
					else
						whereCond += " and va.to_port = '" + vesselPerf.getPortCode() + "'";

				}
			}
			
			
			 whereCond+=") select *,a.outofwin as outofwin,a.opshrs1::numeric(18,2) as opshrs from a order by arrived,vesselname,voyageCode";
			 	
				query += VesselArrivalReportQueryUtil.GET_LIST_BY_SEARCH_REF + whereCond + " ";

			 searchList1 = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

			
				//searchList1 = jdbcTemplate.query(VesselArrivalReportQueryUtil.GET_LIST_BY_SEARCH_REF,new Object[] {vesselPerf.getFromDate(),vesselPerf.getFromDate(),vesselPerf.getToDate(),vesselPerf.getToDate(),vesselPerf.getVesselCode(),vesselPerf.getVesselCode(),vesselPerf.getVoyageCode(),vesselPerf.getVoyageCode(),vesselPerf.getPortCode(),vesselPerf.getPortCodeISO(),vesselPerf.getService(),vesselPerf.getVesselOptr()}, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));
			System.out.println(query);
			//searchList1 = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));
			int i = 0;
			for (VesselArrivalReportBean bean : searchList1) {
				VesselArrivalReportBean result = new VesselArrivalReportBean();
				VesselArrivalReportBean obj = new VesselArrivalReportBean();
				VesselDepartureReportBean dep = new VesselDepartureReportBean();
				obj.setVoyageId(bean.getVoyageCode());
				obj.setPortCode(bean.getPortCode());
				obj.setNxtPort(bean.getNxtPort());
				obj.setPortSeq(bean.getPortSeq().replace(" ", ""));
				dep.setVoyageId(bean.getVoyageCode());
				dep.setPortCode(bean.getPortCode());
				dep.setPortSeq(bean.getPortSeq());
				Integer totalDis = getContainerListForDis(obj);
				Integer totalLoa = getContainerListForLoa(dep);
				Integer crans = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_CRANES, Integer.class,bean.getVoyageCode(),bean.getPortCode(),bean.getPortSeq().replace(" ", ""));
				DecimalFormat numberFormat = new DecimalFormat("#.0");

				//
				result.setSlNo(bean.getSlNo());
				result.setVesselName(bean.getVesselName());
				result.setVesselOptr(bean.getVesselOptr());
				result.setVoyageCode(bean.getVoyageCode());
				result.setPortCode(bean.getPortCode());
				result.setNxtPort(bean.getNxtPort());
				result.setBerthNo(bean.getBerthNo());
				result.setService(bean.getService());
				result.setRotationNo(bean.getRotationNo());
				result.setArrived(bean.getArrived());
				result.setBerthed(bean.getBerthed());
				result.setPilotboard(bean.getPilotboard());
				result.setUnberth(bean.getUnberth());
				result.setBerthingDelay1(Double.valueOf(numberFormat.format(bean.getBerthingDelay1())));
				result.setArrivedMonth(bean.getArrivedMonth());
				result.setOpsCommenced(bean.getOpsCommenced());
				result.setOpsCompleted(bean.getOpsCompleted());
				result.setVesselUnBerth(bean.getVesselUnBerth());
				result.setBerthStay(Double.valueOf(numberFormat.format(bean.getBerthStay())));
				result.setPortStay(Double.valueOf(numberFormat.format(bean.getPortStay())));
				result.setDish(bean.getTotDischarge());
				result.setLoading(bean.getTotLoad());
				result.setTotalMoves(bean.getTotalMoves());
				result.setCrans(crans);
				result.setWeekNo(bean.getWeekNo());
				result.setWfmdt(bean.getWfmdt());
				result.setBerthreson(bean.getBerthreson());
				result.setShiftremarks(bean.getShiftremarks());
				result.setOdremarks(bean.getOdremarks());
				result.setRemarks(bean.getRemarks());
				result.setOutofwin(Double.valueOf(numberFormat.format(bean.getOutofwin())));
				result.setOpshrs(bean.getOpshrs());
				result.setWinportstay(bean.getWinportstay());
				result.setWinmoves(bean.getWinmoves());
				result.setProductWeekNo(bean.getProductWeekNo());
				result.setIdlePostTime(Double.valueOf(numberFormat.format(bean.getIdlePostTime())));
				result.setIdleBerth(Double.valueOf(numberFormat.format(bean.getIdleBerth())));
				result.setIdleUnBerth(Double.valueOf(numberFormat.format(bean.getIdleUnBerth())));
				result.setBerthProd(Double.valueOf(numberFormat.format(bean.getBerthProd())));
				result.setTerminalProd(Double.valueOf(numberFormat.format(bean.getTerminalProd())));
				result.setTotLoad(bean.getTotLoad());
				result.setTotDischarge(bean.getTotDischarge());
				result.setLoadTeus(bean.getLoadTeus());
				result.setDischargeTeus(bean.getDischargeTeus());
				result.setTotalTeus(bean.getTotalTeus());
				result.setCompDischarge(bean.getCompDischarge());
				result.setCmDischarged(bean.getCmDischarged());
				result.setCompLoading(bean.getCompLoading());
				result.setComLoading(bean.getComLoading());

				result.setLoadladen(bean.getLoadladen());
				result.setLoadmty(bean.getLoadmty());
				result.setDisladen(bean.getDisladen());
				result.setDismty(bean.getDismty()); 
				result.setTotalladen(bean.getTotalladen());
				result.setTotalmty(bean.getTotalmty());
				result.setNoOfHatches(bean.getNoOfHatches());
				result.setTotalHatches(bean.getTotalHatches());
				result.setGearBox(bean.getGearBox());
			/*	result.setBmph(bean.getBmph());
				result.setExcessmoves(bean.getExcessmoves());*/
				
				if (result.getTotalMoves() == 0 || crans == 0 || bean.getBerthStay() == 0)
					productivity = 0;
				else {
					productivity = bean.getTotalMoves() / crans / bean.getBerthStay();
					productivity = Double.valueOf(numberFormat.format(productivity));
				}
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
	
	
	
	@Override
	public VesselArrivalReportResultBean searchForRef1(VesselArrivalReportBean vesselPerf) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		List<VesselArrivalReportBean> searchList1 = new ArrayList<>();
		List<VesselArrivalReportBean> searchList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			String whereCond = "";
			String query = "";
			double productivity = 0;
			if (vesselPerf.getVesselCode() != null && vesselPerf.getVesselCode() != "") {
				if (whereCond == "")
					whereCond += " where va.vessel = '" + vesselPerf.getVesselCode() + "' and vd.vessel_name = '" + vesselPerf.getVesselCode() + "'";
				else
					whereCond += " and va.vessel = '" + vesselPerf.getVesselCode() + "' and vd.vessel_name = '" + vesselPerf.getVesselCode() + "'";
			}
			if (vesselPerf.getVoyageCode() != null && vesselPerf.getVoyageCode() != "") {
				if (whereCond == "")
					whereCond += " where vd.voyage_no = '" + vesselPerf.getVoyageCode() + "' ";
				else
					whereCond += " and vd.voyage_no = '" + vesselPerf.getVoyageCode() + "' ";
			}
			if (vesselPerf.getFromDate() != null && vesselPerf.getFromDate() != "") {
				if (whereCond == "")
					whereCond += " where anchored >= to_date('" + vesselPerf.getFromDate() + "','dd/mm/yyyy') and berthed >= to_date('" + vesselPerf.getFromDate()
							+ "','dd/mm/yyyy')";
				else
					whereCond += " and anchored >= to_date('" + vesselPerf.getFromDate() + "','dd/mm/yyyy') and berthed >= to_date('" + vesselPerf.getFromDate()
							+ "','dd/mm/yyyy')";
			}
			if (vesselPerf.getToDate() != null && vesselPerf.getToDate() != "") {
				if (whereCond == "")
					whereCond += " where anchored <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy') and berthed <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy')";
				else
					whereCond += " and anchored <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy') and berthed <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy')";
			}
			
			if (vesselPerf.getPortCodeISO() != null && vesselPerf.getPortCodeISO() != "") {
				if (whereCond == "")
					whereCond += " where GET_PORT_ISO(va.to_port)=('" + vesselPerf.getPortCodeISO() + "')";
				else
					whereCond += " and GET_PORT_ISO(va.to_port) =('" + vesselPerf.getPortCodeISO() + "')";

			}
			if(vesselPerf.getService()!=null && !vesselPerf.getService().isEmpty()){
				if (whereCond == "")
					whereCond += " where (v.sector_id ) in (" + vesselPerf.getService() + ")";
				else
					whereCond += " and (v.sector_id ) in (" + vesselPerf.getService() + ")";
			}
			if(vesselPerf.getVesselOptr()!=null && !vesselPerf.getVesselOptr().isEmpty()){
				if (whereCond == "")
					whereCond += " where (v.vessel_optr ) = '" + vesselPerf.getVesselOptr() + "'";
				else
					whereCond += " and (v.vessel_optr ) = '" + vesselPerf.getVesselOptr() + "'";
			}
			
			//is agent
			if(userDetails.isAgent()){ 
				if (vesselPerf.getPortCode() != null && vesselPerf.getPortCode() != "") {
					if (whereCond == "")
						whereCond += " where va.to_port = '" + vesselPerf.getPortCode() + "' ";
					else
						whereCond += " and va.to_port = '" + vesselPerf.getPortCode() + "' ";

				}else{
					if (whereCond == "")
						whereCond += " where va.to_port in (" + userDetails.getUserPortStr() + ")"; 
					else
						whereCond += " and va.to_port in (" + userDetails.getUserPortStr() + ")"; 
 				} 	 
			}else{
				if (vesselPerf.getPortCode() != null && vesselPerf.getPortCode() != "") {
					if (whereCond == "")
						whereCond += " where va.to_port = '" + vesselPerf.getPortCode() + "'";
					else
						whereCond += " and va.to_port = '" + vesselPerf.getPortCode() + "'";

				}
			}
			 
			 whereCond+=""
					 + ") ,tot as ( "
					 + "select row_number() over (partition by voyageCode,portisocode ORDER BY voyageCode,anc desc) maxno,a.* from a   join port_master pm on pm.port_code=a.portCode order by voyageCode,anc "
					 + "),t1 as ( "
					 + "select case   when row_number() over (partition by voyageCode, portisocode order by voyageCode,portseq::int) = 1 or "
					 + " portseq::int - lag(portseq::int,1,portseq::int) over (partition by voyageCode, portisocode order by voyageCode,portseq::int) > 1 then 1 "
					 + " else 0 end group_cnt, * from tot "
					 + "),t2 as ( "
					 + "select sum(group_cnt) over (order by voyageCode, portseq::int) as group_nr,* "
					 + "from t1 "
					 + "),t21 as ( "
					 + "select *,EXTRACT(EPOCH FROM (berthed - LAG(vesselUnBerth) OVER (PARTITION BY voyageCode,portisocode,group_nr ORDER BY voyageCode,portSeq,group_nr))) / 3600 AS berthdiff from t2 "
 					 + "),t3 as ( "
					 + "select vesselName,voyageCode, portisocode,service,vesseloptr,min(arrived) arrived,min(berthed) berthed,max(berthed) maxberthed, string_agg(distinct rotationno,',') rotationno, string_agg(distinct berthno,',') berthno,min(vesselUnBerth) minvesselUnBerth, max(vesselUnBerth) vesselUnBerth,sum(totalmoves) totalmoves,string_agg(distinct nxtport,',') nxtport, min(pilotboard) pilotboard,max(unberth) unberth,string_agg(distinct remarks,',') remarks,min(anc) anc,string_agg(distinct wfmdt,',') wfmdt,string_agg(distinct berthreson,',') berthreson,string_agg(distinct shiftremarks,',') shiftremarks,string_agg(distinct odremarks,',') odremarks, "
					 + "sum(outofwin) as outofwin,sum(opshrs) as opshrs,sum(berthStay) as berthStay, "
					 + "string_agg(winportstay,',') winportstay, sum(winmoves::int) winmoves, sum(crans) scrans, sum(loadtotal20) loadtotal20, sum(loadtotal40) loadtotal40,sum(dischargetotal20) dischargetotal20,sum(dischargetotal40) dischargetotal40,sum(total20moves) total20moves, "
					 + "sum(total40moves) total40moves,sum(totload) totload,sum(totdischarge) totdischarge, sum(loadteus) loadteus,"
					 + " sum(dischargeteus) dischargeteus, sum(totalteus) totalteus, min(comloading) comloading,min(cmdischarged) cmdischarged, "
					 + "max(comploading) comploading, max(compdischarge) compdischarge, sum(totload) loadmoves, sum(totdischarge) dismoves, "
					 + "array_agg(portseq) as portseq,count(portseq) slNo,sum(berthdiff) berthdiff,"
					 + "null_or_empty(sum(loadladen),0) loadladen,null_or_empty(sum(loadmty),0) loadmty,null_or_empty(sum(disladen),0) disladen,null_or_empty(sum(dismty),0) dismty,null_or_empty(sum(totalladen),0) totalladen,null_or_empty(sum(totalmty),0) totalmty,null_or_empty(sum(coalesce(noofhatches::integer, 0)), 0) noofhatches,null_or_empty(sum(coalesce(totalHatches::integer, 0)), 0) totalHatches,null_or_empty(sum(coalesce(gearBox::integer, 0)), 0) gearBox  from t21 group by  voyageCode,service,portisocode,vesseloptr,group_nr,vesselName order by group_nr "
					  + ") "
					 + "select *,COALESCE((date_part('epoch'::text, pilotboard-arrived ) / 3600::double precision)::numeric(18,2),0) berthingDelay1, (SELECT LEAST(cmDischarged, comLoading)) opsCommenced, "
					 + "(SELECT GREATEST(compDischarge, compLoading)) opsCompleted, "
					 + " COALESCE((date_part('epoch'::text, unberth - arrived ) / 3600::double precision)::numeric(18,2),0) portStay,  "
					 + "COALESCE((date_part('epoch'::text, vesselUnBerth - (SELECT GREATEST(compDischarge, compLoading))) / 3600::double precision)::numeric(18,2),0) as idleBerth, "
					 + "COALESCE((date_part('epoch'::text, (SELECT LEAST(cmDischarged, comLoading)) - berthed ) / 3600::double precision)::numeric(18,2),0) as idlePostTime, "
					 + "COALESCE((date_part('epoch'::text, vesselUnBerth - (SELECT GREATEST(compDischarge, compLoading))) / 3600::double precision)::numeric(18,2),0) as idleUnBerth, "
					 + "(COALESCE(COALESCE(totalmoves, 0) / NULLIF(CASE WHEN date_part('epoch'::text, vesselUnBerth - berthed) / 3600::double precision = 0 THEN 1 ELSE date_part('epoch'::text,vesselUnBerth - berthed) / 3600::double precision END, 0),0))::numeric(18,2) as berthProd,  null_or_empty(berthdiff,0)::numeric(18,2) as shiftingDelay, "
					 + "to_char(vesselUnBerth,'Mon') as arrivedMonth,get_week_no(vesselUnBerth::date) productWeekNo ,  case when (totalmoves-winmoves::integer)>0 then totalmoves-winmoves::integer else 0 end as excessmoves,  (totalmoves/opshrs)::numeric(18,2)  as bmph, "
					 + "case when ( scrans=0 or COALESCE((date_part('epoch'::text, (SELECT GREATEST(compDischarge, compLoading)) - (SELECT LEAST(cmDischarged, comLoading)) ) / 3600::double precision)::numeric(18,2),0)=0) then 0 else   ((totalmoves/opshrs)/scrans)::numeric(18,2) end as cmph "
					 + " from t3";
			
			query += VesselArrivalReportQueryUtil.GET_LIST_BY_SEARCH_REF1 + whereCond + " ";
			System.out.println(query);
			searchList1 = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));
			int i = 0;
			for (VesselArrivalReportBean bean : searchList1) {
				VesselArrivalReportBean result = new VesselArrivalReportBean();
				VesselArrivalReportBean obj = new VesselArrivalReportBean();
				VesselDepartureReportBean dep = new VesselDepartureReportBean();
				/*obj.setVoyageId(bean.getVoyageCode());
				obj.setPortCode(bean.getPortCode());
				obj.setNxtPort(bean.getNxtPort());
				//obj.setPortSeq(bean.getPortSeq().replace(" ", ""));
				dep.setVoyageId(bean.getVoyageCode());
				dep.setPortCode(bean.getPortCode());
				//dep.setPortSeq(bean.getPortSeq());
				Integer totalDis = getContainerListForDis(obj);
				Integer totalLoa = getContainerListForLoa(dep);*/
				//Integer crans = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_CRANES, Integer.class,bean.getVoyageCode(),bean.getPortCode(),bean.getPortSeq().replace(" ", ""));
				DecimalFormat numberFormat = new DecimalFormat("#.0");

				//
				result.setSlNo(bean.getSlNo());
				result.setVesselName(bean.getVesselName());
				result.setVesselOptr(bean.getVesselOptr());
				result.setVoyageCode(bean.getVoyageCode());
				//result.setPortCode(bean.getPortCode());
				result.setService(bean.getService());
				result.setNxtPort(bean.getNxtPort());
				result.setBerthNo(bean.getBerthNo());
				result.setRotationNo(bean.getRotationNo());
				result.setArrived(bean.getArrived());
				result.setBerthed(bean.getBerthed());
				result.setPilotboard(bean.getPilotboard());
				result.setLoadmoves(bean.getLoadmoves());
				result.setDismoves(bean.getDismoves());
				result.setUnberth(bean.getUnberth());
				result.setBerthingDelay1(Double.valueOf(numberFormat.format(bean.getBerthingDelay1())));
				result.setArrivedMonth(bean.getArrivedMonth());
				result.setOpsCommenced(bean.getOpsCommenced());
				result.setOpsCompleted(bean.getOpsCompleted());
				result.setVesselUnBerth(bean.getVesselUnBerth());
				result.setPortisocode(bean.getPortisocode());
				result.setBerthStay(Double.valueOf(numberFormat.format(bean.getBerthStay())));
				result.setPortStay(Double.valueOf(numberFormat.format(bean.getPortStay())));
			/*	result.setDish(totalDis);
				result.setLoading(totalLoa);*/
				result.setTotalMoves(bean.getTotalMoves());
				result.setScrans(bean.getScrans());
				result.setWeekNo(bean.getWeekNo());
				result.setWfmdt(bean.getWfmdt());
				result.setBerthreson(bean.getBerthreson());
				result.setShiftremarks(bean.getShiftremarks());
				result.setOdremarks(bean.getOdremarks());
				result.setRemarks(bean.getRemarks());
				result.setOutofwin(Double.valueOf(numberFormat.format(bean.getOutofwin())));
				result.setOpshrs(bean.getOpshrs());
				result.setWinportstay(bean.getWinportstay());
				result.setWinmoves(bean.getWinmoves());
				result.setBmph(bean.getBmph());
				result.setExcessmoves(bean.getExcessmoves());
				result.setCmph(bean.getCmph());
				result.setProductWeekNo(bean.getProductWeekNo());
				result.setIdlePostTime(Double.valueOf(numberFormat.format(bean.getIdlePostTime())));
				result.setIdleBerth(Double.valueOf(numberFormat.format(bean.getIdleBerth())));
				result.setIdleUnBerth(Double.valueOf(numberFormat.format(bean.getIdleUnBerth())));
				result.setBerthProd(Double.valueOf(numberFormat.format(bean.getBerthProd())));
				result.setTerminalProd(Double.valueOf(numberFormat.format(bean.getTerminalProd())));
				result.setTotLoad(bean.getTotLoad());
				result.setTotDischarge(bean.getTotDischarge());
				result.setLoadTeus(bean.getLoadTeus());
				result.setDischargeTeus(bean.getDischargeTeus());
				result.setTotalTeus(bean.getTotalTeus());
				result.setCompDischarge(bean.getCompDischarge());
				result.setCmDischarged(bean.getCmDischarged());
				result.setCompLoading(bean.getCompLoading());
				result.setComLoading(bean.getComLoading());
				result.setShiftingDelay(bean.getShiftingDelay());
				
				result.setLoadladen(bean.getLoadladen());
				result.setLoadmty(bean.getLoadmty());
				result.setDisladen(bean.getDisladen());
				result.setDismty(bean.getDismty()); 
				result.setTotalladen(bean.getTotalladen());
				result.setTotalmty(bean.getTotalmty());
				result.setNoOfHatches(bean.getNoOfHatches());
				result.setTotalHatches(bean.getTotalHatches());
				result.setGearBox(bean.getGearBox());
			/*	if (result.getTotalMoves() == 0 || crans == 0 || bean.getBerthStay() == 0)
					productivity = 0;
				else {
					productivity = bean.getTotalMoves() / crans / bean.getBerthStay();
					productivity = Double.valueOf(numberFormat.format(productivity));
				}
				result.setProductivity(productivity);*/
				searchList.add(result);
				resultBean.setSearchListdata(searchList);
			}
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	public Integer getContainerListForDis(VesselArrivalReportBean arrivalReport) {
		Integer total = 0;
		try {
			Integer maxPortSeq = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_MAX_PORT_SEQUENCE, Integer.class, arrivalReport.getVoyageId());

			Integer minPortSeq = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_MIN_PORT_SEQUENCE, Integer.class, arrivalReport.getVoyageId());
			int totaldis20 = 0, totaldis40 = 0;
			if (maxPortSeq == Integer.parseInt(arrivalReport.getPortSeq())) {
				Integer tempSeq = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_TEMP_SEQUENCE, Integer.class, arrivalReport.getVoyageId(),
						arrivalReport.getPortCode(), arrivalReport.getPortCode());
				String dischargequery = VesselArrivalReportQueryUtil.containersdischargeif(arrivalReport, tempSeq);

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
				 * Current Discharged Details From Loading Summary ,by passing
				 * Arrival Report direct details
				 */
				/**
				 * Previous Voyage port Discharged Details From Loading Summary
				 * ,by passing Previous voyage,Max PortSeq,Port from Arrival
				 * Report direct details
				 */
				int preVoyTotalDis20 = 0, preVoyTotalDis40 = 0;
				String previousVoyageDischargeQuery = VesselArrivalReportQueryUtil.GET_PRE_VOYAGE(arrivalReport.getVoyageId(), arrivalReport.getPortCode(),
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
		} catch (Exception e) {

			//LOGGER.error("Error in ", e);
		}
		return total;
	}

	@Override
	public String checkEstimateApproved(String arrivalId) {
		String alertMsg = null;
		try {
			String checkEstimateApproved = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.checkEstimateApproved, String.class, arrivalId);
			
			Boolean check_pre_voyage_close = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.CHECK_CLOSING_PRE_VOY, Boolean.class, arrivalId);
			
			if (checkEstimateApproved == null) {
				
				if(check_pre_voyage_close){  
					
					alertMsg = "PRE";
			
				}else{
					
					alertMsg = "P";
				}
			} else {
				
                if(check_pre_voyage_close){  
					
					alertMsg = "PRE";
			
				}else{
					
					alertMsg = checkEstimateApproved;
				}
				
			}
			
			//check excluded voyage
			Integer exclude_check = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.CHECK_EXCLUDE, Integer.class, arrivalId);
			if(exclude_check>0)
			{
				
				alertMsg = "P";
				
			}
			
		} catch (EmptyResultDataAccessException ex) {
			alertMsg = "P";
		}

		return alertMsg;
	}

	@Override
	public VesselArrivalReportResultBean checkDeparture(VesselArrivalReportBean bean) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		resultBean.setSuccess(false);
		try {
			String port = bean.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				bean.setPortCode(portValues[1]);
				bean.setPortSeq(portValues[0]);
			}
			if (bean.getPortSeq() != null && Integer.parseInt(bean.getPortSeq()) > 1) {
				resultBean.setSuccess(jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.CHECK_DEP_DT, Boolean.class, bean.getHarbourDate(), bean.getVoyageId(),
						Integer.parseInt(bean.getPortSeq()) - 1 + ""));
			} else {
				resultBean.setSuccess(true);
			}
		} catch (EmptyResultDataAccessException ex) {
			resultBean.setSuccess(false);
		}
		return resultBean;
	}

	@Override
	public VesselArrivalReportResultBean sendMail(VesselArrivalReportResultBean arrivalReport, HttpServletRequest request) {
		System.out.println("sendMail DAO");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();

		VesselArrivalReportBean bean = new VesselArrivalReportBean();

		String http = "http";
		String host = "localhost";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";

		Integer crreqid = arrivalReport.getCrreqid();

		bean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

		String level = "";

		try {

			// String tenantId = (String) request.getAttribute("tenantid");

			try {

				String toMail = null;
				String bccMail = null;
//				String ccMail = null;
				String agentName = "";
				String deptName = "";
				String url = "";
				String url1 = "";
				Email email = new Email();


				String requestedby = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.getemp, new Object[]{userDetails.getUserId()},(String.class));

				url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/arrivalreport/approveLevel1?id=" + crreqid;

				url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/arrivalreport/rejectLevel1?id=" + crreqid;

				toMail = "appsupport@marsaocean.com";
 				bccMail ="support@paragondynamics.in"; 

				String sFromAddress = "support@paragondynamics.in";

 
				email.setFromEmailAddress(sFromAddress);

				String[] toEmailIds = toMail.split(",");
				String[] bccEmailIds = bccMail.split(",");
//				String[] ccEmailIds = { ccMail };
				email.setToEmailAddress(toEmailIds);
				email.setBccEmailAddress(bccEmailIds);
//				email.setCcEmailAddress(ccEmailIds);
				email.setSubject("Request Approval for Arrival Report");//v
				StringBuffer sb = new StringBuffer();

				sb.append("<html><body>");

				/*sb.append("<div>From : " + sFromAddress + "</div><br>");

				sb.append("<div>To : " + toMail + "</div><br>");

				sb.append("<div>CC : sgopes@gmail.com</div><br><br>");
*/
				sb.append("<div>Hi,</div><br>");

				sb.append("<div style=\"width:100%\">Arrival Report Details for your Approval" + "</b></div><br><br>");

				sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
				sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Arrival id</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Requested By</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

				sb.append("<tbody style=\"background: #efeded;\">");
				String trTag = "";
				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getArrivalId() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getPortCode() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getPortSeq() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getVesselName() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getVoyageId() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + requestedby + "</td>";
				/*sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" ><button style=\"background-color: #4CAF50;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
				sTrHtml = sTrHtml.concat(url);
				sTrHtml += "\">"
						+ approve
						+ "</a></button>&nbsp;&nbsp;&nbsp;<button style=\"background-color: #f44336;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
				sTrHtml = sTrHtml.concat(url1);
				sTrHtml += "\">" + reject + "</a></button></td>";*/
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
				count = jdbcTemplate.update(VesselArrivalReportQueryUtil.UPDATE_APROVE_STATUS_PENDING_for_level, new Object[] { crreqid });

			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselArrivalReportResultBean;

	}

	@Override
	public VesselArrivalReportResultBean approveLevel1(Integer crreqid, HttpServletRequest request) {
		System.out.println("approveLevel1 DAO");
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();

		VesselArrivalReportBean bean = new VesselArrivalReportBean();

		boolean isSuccess = false;

		String http = "http";
		String host = "80.227.247.14";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";
		String level = " - Second Level";

		bean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

		vesselArrivalReportResultBean.setDepartment_id(bean.getArrivalId());

		try {

			String status = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.LEVEL1_APPROVE_STATUS, new Object[] { crreqid }, String.class);

			if (status.equalsIgnoreCase("Pending")) {

				// String tenantId = (String) request.getAttribute("tenantid");

				try {

					/*
					 * String url = request.getScheme() + "://" +
					 * request.getServerName() + ":" + request.getServerPort() +
					 * "/MARSALINER/app/operations/arrivalreport/approveLevel2?id=" +
					 * crreqid;
					 * 
					 * String url1 = request.getScheme() + "://" +
					 * request.getServerName() + ":" + request.getServerPort() +
					 * "/MARSALINER/app/operations/arrivalreport/rejectLevel2?id=" +
					 * crreqid;
					 */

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
//					String[] ccEmailIds = { ccMail };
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

					/*sb.append("<div>From : " + sFromAddress + "</div><br>");

					sb.append("<div>To : " + toMail + "</div><br>");

					sb.append("<div>CC : sgopes@gmail.com</div><br><br>");
*/
					sb.append("<div>Hi,</div><br>");

					sb.append("<div style=\"width:100%\">Arrival Report Details for your Approval" + "</b></div><br><br>");

					sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
					sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Arrival id</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
							+ "Action</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

					sb.append("<tbody style=\"background: #efeded;\">");
					String trTag = "";
					String sTrHtml = "<tr>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getArrivalId() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getPortCode() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getPortSeq() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getVoyageId() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getVesselName() + "</td>";

					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\" ><button style=\"background-color: #4CAF50;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
					//sTrHtml = sTrHtml.concat(url);
					sTrHtml += "\">"
							+ approve
							+ "</a></button>&nbsp;&nbsp;&nbsp;<button style=\"background-color: #f44336;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
					//sTrHtml = sTrHtml.concat(url1);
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

					//	MailUtility.sendMail(email, "");
						// agentCorrectionResultBean =
						// sendCCMail(agentCorrectionBean,agentCorrectionId,toMail,level);
						// agentCorrectionResultBean =
						// sendMailToAgentForApprove1Info(agentCorrectionBean,agentCorrectionId,toMail);

					} catch (Exception e) {

					}

					int count = 0;
					count = jdbcTemplate.update(VesselArrivalReportQueryUtil.APROVE_STATUS_LEVEL1, new Object[] { crreqid });
					count = jdbcTemplate.update(VesselArrivalReportQueryUtil.UPDATE_APROVE_STATUS_PENDING,
							new Object[] { bean.getCntype(), bean.getRemarks_first_approval(), bean.getCosp(), crreqid });

					vesselArrivalReportResultBean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
				}

			} else {

				if (status.equalsIgnoreCase("Level One Approved")) {

					//vesselArrivalReportResultBean.setErrorMessage("Already Approved");
				} else {

					//vesselArrivalReportResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselArrivalReportResultBean;
	}

	@Override
	public VesselArrivalReportResultBean rejectLevel1(Integer crreqid, HttpServletRequest request) {
		System.out.println("rejectLevel1 DAO");
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();

		VesselArrivalReportBean bean = new VesselArrivalReportBean();

		bean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

		vesselArrivalReportResultBean.setDepartment_id(bean.getArrivalId());

		try {

			if (bean.getLevel1Approval().equalsIgnoreCase("Pending")) {

				int count = 0;

				count = jdbcTemplate.update(VesselArrivalReportQueryUtil.UPDATE_REJECT_STATUS, new Object[] { crreqid });

				int count1 = 0;
				count1 = jdbcTemplate.update(VesselArrivalReportQueryUtil.REJECT_STATUS_LEVEL1, new Object[] { crreqid });

				if (count > 0) {
					vesselArrivalReportResultBean.setSuccess(true);

				} else {
					vesselArrivalReportResultBean.setSuccess(false);
				}
			} else {

				if (bean.getLevel1Approval().equalsIgnoreCase("Level One Approved")) {

					//vesselArrivalReportResultBean.setErrorMessage("Already Approved");
				} else {

					//vesselArrivalReportResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselArrivalReportResultBean;
	}

	@Override
	public VesselArrivalReportResultBean approveLevel2(Integer crreqid, HttpServletRequest request) {
		System.out.println("approveLevel2 DAO");
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();

		VesselArrivalReportBean bean = new VesselArrivalReportBean();
		VesselArrivalReportBean editbean = new VesselArrivalReportBean();

		bean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

		vesselArrivalReportResultBean.setDepartment_id(bean.getArrivalId());
		try {

			int count = 0;

			if (bean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				count = jdbcTemplate.update(VesselArrivalReportQueryUtil.UPDATE_APROVE_STATUS, new Object[] { crreqid });
				count = jdbcTemplate.update(VesselArrivalReportQueryUtil.APROVE_STATUS_LEVEL2, new Object[] { crreqid });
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
			vesselArrivalReportResultBean.setVessel_code(bean.getVesselName());
			vesselArrivalReportResultBean.setPortCode(bean.getPortCode());
			vesselArrivalReportResultBean.setPortSeq(bean.getPortSeq());
			agencyTariffDetailDAO.refreshData(bean.getVoyageId(), "YES");
			//THCestimateEntriesPass(bean.getVoyageId(), bean.getPort(), String.valueOf(bean.getPortSeq()));
			//SlotCostEstimatePass(bean.getVoyageId(), bean.getPort(), String.valueOf(bean.getPortSeq()));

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
			String getjournalno = "";
			List<Map<String, Object>> estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountTHC, new Object[] { sVoyage, sPort, sPortSeq });
			for (Map row : estRows) {
				CheckEstAmt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (CheckEstAmt > 0) {
				List<Map<String, Object>> estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtTHC, new Object[] { sVoyage, sPort, sPortSeq });
				for (Map row : estAmtRows) {
					getEstAmt = Double.parseDouble(String.valueOf(row.get("debit")));
					if (String.valueOf("journal_no") != null || String.valueOf("journal_no") != "") {
						getjournalno = String.valueOf(row.get("journal_no"));
					}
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

					/*int iJvDtlCount = 0;
					String journalNo = generateJournalNumber("C0001");
					String refernceNo = getRefernceNo("C0001", journalNo);

					Date date = new Date();
					System.out.println(sdf.format(date));

					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNo, sdf.format(date), "Correction Request Estimate accounting- " + sVoyage, "M001",
							"C0001", refernceNo });

					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, drAccountHead, "USD", 1, currentThcAmt - getEstAmt, 0,
							"NET THC COST FOR -  " + sVoyage, null, sVoyage, vessel, sector, "5013", currentThcAmt - getEstAmt, 0, iJvDtlCount, null, null, sPort, null, null,
							null, null, null, "C0001", null, null, null, sPortSeq, refernceNo, null, 0, null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentThcAmt - getEstAmt,
							"NET THC COST FOR -  " + sVoyage, null, sVoyage, vessel, sector, "2005", 0, currentThcAmt - getEstAmt, iJvDtlCount, null, null, sPort, null, null,
							null, null, null, "C0001", null, null, null, sPortSeq, refernceNo, null, 0, null });
					String jvno = "";
					if (getjournalno != null || getjournalno != "" || getjournalno.equalsIgnoreCase(null)) {
						jvno = getjournalno + "," + journalNo;
					} else {
						jvno = journalNo;

					}*/
					double bcamount = 0;
					bcamount = currentThcAmt;
					jdbcTemplate.update(EstimatesQueryUtil.updateEstimatesTHC1, new Object[] {  bcamount, bcamount, bcamount, sVoyage, sPort, sPortSeq });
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
						String getjournalno = "";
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
								if (String.valueOf("journal_no") != null || String.valueOf("journal_no") != "") {
									getjournalno = String.valueOf(row.get("journal_no"));
								}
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

								/*int iJvDtlCount = 0;
								String journalNo = generateJournalNumber("C0001");
								String refernceNo = getRefernceNo("C0001", journalNo);

								Date date = new Date();
								System.out.println(sdf.format(date));

								jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNo, sdf.format(date), "Correction Request Estimate accounting- " + sVoyage,
										"M001", "C0001", refernceNo });

								iJvDtlCount++;
								jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, drAccountHead, "USD", 1, currentSlotAmt - getEstAmt, 0,
										"NET SLOT COST FOR -  " + sVoyage, null, sVoyage, vessel, sector, "5000", currentSlotAmt - getEstAmt, 0, iJvDtlCount, null, null, pol,
										null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo, pod, pod_seq.trim(), null });
								iJvDtlCount++;
								jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentSlotAmt - getEstAmt,
										"NET SLOT COST FOR -  " + sVoyage, null, sVoyage, vessel, sector, "2005", 0, currentSlotAmt - getEstAmt, iJvDtlCount, null, null, pol,
										null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo, pod, pod_seq.trim(), null });
								String jvno = "";
								if (getjournalno != null || getjournalno != "" || getjournalno.equalsIgnoreCase(null)) {
									jvno = getjournalno + "," + journalNo;
								} else {
									jvno = journalNo;

								}*/
								double bcamount = 0;
								bcamount = currentSlotAmt;
								jdbcTemplate.update(EstimatesQueryUtil.updateEstimatesSlot1, new Object[] {  bcamount, bcamount, bcamount, sVoyage, pol, pol_seq.trim(), pod,
										pod_seq.trim() });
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

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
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
				sJVYearWithLike = sLocnName + "MJVPR" + sCurrentYear + "%";
				sJVYear = sLocnName + "MJVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO_SIN, new Object[] { sJVYear, sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			} else {
				sJVYearWithLike = "MJVPR" + sCurrentYear + "%";
				sJVYear = "MJVPR" + sCurrentYear;
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.AUTO_GEN_JOURNAL_NO, new Object[] { sJVYear, sJVYear, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	/*
	 * public String generateJournalNumber(String sCompanyCode) {
	 * 
	 * String GET_LOCATION_WITH_COMPANY_ID =
	 * "select country as location from company_master where company_code = ? ";
	 * String AUTO_GEN_PG_JOURNAL_NO_SIN =
	 * "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ? ELSE rpad(MAX(JOURNAL_NO),8,?)|| "
	 * +
	 * "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text),4,'0') END AS JOURNAL_NO "
	 * + "FROM JOURNALVOUCHER_HDR where JOURNAL_NO like ?";
	 * 
	 * String AUTO_GEN_PG_JOURNAL_NO =
	 * "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ? ELSE rpad(MAX(JOURNAL_NO),6,?)|| "
	 * +
	 * "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),6)) as int)+1 as text),4,'0') END AS JOURNAL_NO "
	 * + "FROM JOURNALVOUCHER_HDR where JOURNAL_NO like ?";
	 * 
	 * AUTO_GEN_PG_JOURNAL_NO =
	 * "select 'JVT16' || nextval('JOURNALVOUCHER_HDR_seq') JOURNAL_NO"; String
	 * sLocnName = ""; String journalNo = ""; try {
	 * System.out.println(sCompanyCode);
	 * 
	 * List<Map<String, Object>> rows1 =
	 * jdbcTemplate.queryForList(GET_LOCATION_WITH_COMPANY_ID, new Object[] {
	 * sCompanyCode });
	 * 
	 * for (Map<String, Object> rs1 : rows1) { sLocnName =
	 * String.valueOf(rs1.get("LOCATION")); }
	 * 
	 * sLocnName = sLocnName.substring(0, 2);
	 * 
	 * String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo =
	 * "";
	 * 
	 * String sCurrentYear =
	 * String.valueOf(Calendar.getInstance().get(Calendar.YEAR)); sCurrentYear =
	 * sCurrentYear.substring(2);
	 * 
	 * if (!sLocnName.equalsIgnoreCase("DU")) { sJVYearWithLike = sLocnName +
	 * "JVT" + sCurrentYear + "%"; sJVLocn = sLocnName + "JVT"; sJVYear =
	 * sLocnName + "JVT" + sCurrentYear; sJVstartingNo = sLocnName + "JVT" +
	 * sCurrentYear + "00001";
	 * 
	 * List<Map<String, Object>> rows2 =
	 * jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO, new Object[] {
	 * sJVstartingNo, sJVLocn, sJVYearWithLike });
	 * 
	 * for (Map<String, Object> rs1 : rows2) { journalNo =
	 * String.valueOf(rs1.get("JOURNAL_NO")); }
	 * 
	 * } else { sJVYearWithLike = "JVT" + sCurrentYear + "%"; sJVYear = "JVT" +
	 * sCurrentYear; sJVLocn = "JVT"; sJVstartingNo = "JVT" + sCurrentYear +
	 * "00001";
	 * 
	 * List<Map<String, Object>> rows2 =
	 * jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO);
	 * 
	 * for (Map<String, Object> rs1 : rows2) { journalNo =
	 * String.valueOf(rs1.get("JOURNAL_NO")); }
	 * 
	 * }
	 * 
	 * } catch (Exception e) { e.printStackTrace(); } return journalNo; }
	 */

	public String getRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}

		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = journalNumber;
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
	public VesselArrivalReportResultBean rejectLevel2(Integer crreqid, HttpServletRequest request) {
		System.out.println("rejectLevel2");
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();

		VesselArrivalReportBean bean = new VesselArrivalReportBean();

		VesselArrivalReportBean editbean = new VesselArrivalReportBean();

		bean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

		vesselArrivalReportResultBean.setDepartment_id(bean.getArrivalId());

		try {

			int count1 = 0;
			if (bean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				count1 = jdbcTemplate.update(VesselArrivalReportQueryUtil.REJECT_STATUS_LEVEL2, new Object[] { crreqid });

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
	public EstimatesResultBean approveestimatesCharterHireCost(Estimates estimates) {
		boolean ischartercost = true;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		Estimates est = new Estimates();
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
			String getjournalno = "";
			currentCharterhireAmt = returnEmptyForDouble(String.valueOf(estimates.getCharterHireCost()));

			List<Map<String, Object>> estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountCharterhire, new Object[] { estimates.getVoyageId() });
			for (Map row : estRows) {
				CheckEstAmt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (CheckEstAmt > 0) {
				List<Map<String, Object>> estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtCharterhire, new Object[] { estimates.getVoyageId() });
				for (Map row : estAmtRows) {
					getEstAmt = Double.parseDouble(String.valueOf(row.get("debit")));
					if (String.valueOf("journal_no") != null || String.valueOf("journal_no") != "") {
						getjournalno = String.valueOf(row.get("journal_no"));
					}
				}

				String drAccountHead = "", crAccountHead = "",subAcctCode =null;
				if (currentCharterhireAmt - getEstAmt > 0 || currentCharterhireAmt - getEstAmt < 0) {
					if(rows1.getCostType()!=null & rows1.getCostType()!="") {
						if (rows1.getCostType().equalsIgnoreCase("Charter Hire Cost") && estimates.getVesselOwner().equalsIgnoreCase("Owned - MARSALINER")) {
							drAccountHead = "50000001";
							crAccountHead = "10070004";
						} else if (rows1.getCostType().equalsIgnoreCase("Charter Hire Cost") && !estimates.getVesselOwner().equalsIgnoreCase("Owned - MARSALINER")) {
							drAccountHead = "50000002";
							crAccountHead = "10070004";
						}	
					}
					if (!"MARSALINER".equalsIgnoreCase(estimates.getVesselOperator().trim())) {
						crAccountHead = "20010004";
						subAcctCode = estimates.getVesselOpeatorAcctCode();
						if (estimates.getVesselOperator().equalsIgnoreCase("XPRESS")) {
							estimates.setVesselOpeatorAcctCode("VXPR0001");
						}
					}

                    List<Map<String, Object>> getvslSectorDet = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] { estimates.getVoyageId() });
					for (Map row : getvslSectorDet) {
						vessel = String.valueOf(row.get("vessel_id"));
						sector = String.valueOf(row.get("sector_id"));
					}

					

				/*	int iJvDtlCount = 0;
					String journalNo = generateJournalNumber("C0001");
					String refernceNo = getRefernceNo("C0001", journalNo);

					Date date = new Date();
					System.out.println(sdf.format(date));

					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
							new Object[] { journalNo, sdf.format(date), "Correction Request Estimate accounting- " + estimates.getVoyageId(), "M001", "C0001", refernceNo });

					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, drAccountHead, "USD", 1, currentCharterhireAmt - getEstAmt, 0,
							"NET CHARTER HIRE COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, drAccountHead.substring(0, 4),
							currentCharterhireAmt - getEstAmt, 0, iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq, refernceNo, pod,
							pod_seq, null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentCharterhireAmt - getEstAmt,
							"NET CHARTER HIRE COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, crAccountHead.substring(0, 4), 0,
							currentCharterhireAmt - getEstAmt, iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq, refernceNo, pod,
							pod_seq, null });
					String jvno = "";
					if (getjournalno != null || getjournalno != "" || getjournalno.equalsIgnoreCase(null)) {
						jvno = getjournalno + "," + journalNo;
					} else {
						jvno = journalNo;

					}
					double bcamount = 0;
					bcamount = currentCharterhireAmt;
					jdbcTemplate.update(EstimatesQueryUtil.updateEstimatescharterhire, new Object[] { jvno, bcamount, bcamount, bcamount, estimates.getVoyageId() });
				*/
					
				}
				est.setCharterHireCost(currentCharterhireAmt);
				est.setCharterHireCostcrt(getEstAmt);
				est.setCharterHireCostbalance(currentCharterhireAmt - getEstAmt);
				estimatesResultBean.setEstimates(est);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return estimatesResultBean;
	}

	@Override
	public EstimatesResultBean approveestimatesBunkerGOCost(Estimates estimates) {
		DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		Estimates est = new Estimates();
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
			String getjournalno = "";
			currentbunkerfoAmt = returnEmptyForDouble(String.valueOf(estimates.getGasOilCost()));

			List<Map<String, Object>> estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountBunkerGOCost, new Object[] { estimates.getVoyageId() });
			for (Map row : estRows) {
				CheckEstAmt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (CheckEstAmt > 0) {
				List<Map<String, Object>> estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtBunkerGOCost, new Object[] { estimates.getVoyageId() });
				for (Map row : estAmtRows) {
					getEstAmt = Double.parseDouble(String.valueOf(row.get("debit")));
					if (String.valueOf("journal_no") != null || String.valueOf("journal_no") != "") {
						getjournalno = String.valueOf(row.get("journal_no"));
					}
				}

				String drAccountHead = "", crAccountHead = "";
				if (currentbunkerfoAmt - getEstAmt > 0 || currentbunkerfoAmt - getEstAmt < 0) {
					String subAcctCode = null;
					drAccountHead = "50020002";
					crAccountHead = "10050002";

					if (!"MARSALINER".equalsIgnoreCase(estimates.getVesselOperator().trim())) {
						crAccountHead = "20010004";
						subAcctCode = estimates.getVesselOpeatorAcctCode();
						if (estimates.getVesselOperator().equalsIgnoreCase("XPRESS")) {
							estimates.setVesselOpeatorAcctCode("VXPR0001");
						}
					}

					List<Map<String, Object>> getvslSectorDet = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] { estimates.getVoyageId() });
					for (Map row : getvslSectorDet) {
						vessel = String.valueOf(row.get("vessel_id"));
						sector = String.valueOf(row.get("sector_id"));
					}
					
					

				/*	int iJvDtlCount = 0;
					String journalNo = generateJournalNumber("C0001");
					String refernceNo = getRefernceNo("C0001", journalNo);

					Date date = new Date();
					System.out.println(sdf.format(date));

					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
							new Object[] { journalNo, sdf.format(date), "Correction Request Estimate accounting- " + estimates.getVoyageId(), "M001", "C0001", refernceNo });

					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, drAccountHead, "USD", 1, currentbunkerfoAmt - getEstAmt, 0,
							"GAS OIL COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, drAccountHead.substring(0, 4),
							currentbunkerfoAmt - getEstAmt, 0, iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq, refernceNo, pod,
							pod_seq, null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentbunkerfoAmt - getEstAmt,
							"GAS OIL COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, crAccountHead.substring(0, 4), 0,
							currentbunkerfoAmt - getEstAmt, iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq, refernceNo, pod,
							pod_seq, null });
					String jvno = "";
					if (getjournalno != null || getjournalno != "" || getjournalno.equalsIgnoreCase(null)) {
						jvno = getjournalno + "," + journalNo;
					} else {
						jvno = journalNo;

					}
					double bcamount = 0;
					bcamount = currentbunkerfoAmt;
					jdbcTemplate.update(EstimatesQueryUtil.updateEstimatesbunkerGOcost, new Object[] { jvno, bcamount, bcamount, bcamount, estimates.getVoyageId() });
				*/
				}
				
				est.setGasOilCost(currentbunkerfoAmt);
				est.setGasOilCostcrt(getEstAmt);
				est.setGasOilCostbalance(currentbunkerfoAmt - getEstAmt);
				estimatesResultBean.setEstimates(est);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return estimatesResultBean;
	}

	@Override
	public EstimatesResultBean PortCostEstimatePass(Estimates estimates) {
		boolean portcost = true;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		Estimates est = new Estimates();
		EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();
		List<EstimatesDtlBean> portCostList =  new ArrayList<>();

		try {
			List<List<Map<String, Object>>> list = new ArrayList<>();
			int portseq = Integer.parseInt(estimates.getPortSeq().trim());
			jdbcTemplate.execute(" set datestyle to DMY");
			String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class, estimates.getVoyageId());
			String query = EstimatesQueryUtil.sgetPortPerformanceNCostNew;
			if (company != null && company.equalsIgnoreCase("C0003")) {
				query = query + " order by vp.voyage_id,vp.PORT_SEQUENCE asc ";
			} else {
				query = query + " and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null)   order by vp.voyage_id,vp.PORT_SEQUENCE asc ";
			}
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query, new Object[] { estimates.getVoyageId(),portseq });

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
				/*
				 * List<Map<String, Object>> estRows =
				 * jdbcTemplate.queryForList(
				 * AgencyTariffDetailQueryUtil.checkEstCountPort, new Object[] {
				 * estimates.getVoyageId(), estimates.getPortCode(),
				 * estimates.getPortSeq().trim()});
				 */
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
						String subAcctCode = null;
						drAccountHead = "50080001";
						crAccountHead = "20050005";

						if (!"MARSALINER".equalsIgnoreCase(estimates.getVesselOperator().trim())) {
							crAccountHead = "20010004";
							subAcctCode = estimates.getVesselOpeatorAcctCode();
							if (estimates.getVesselOperator().equalsIgnoreCase("XPRESS")) {
								estimates.setVesselOpeatorAcctCode("VXPR0001");
							}
						}

						List<Map<String, Object>> getvslSectorDet = jdbcTemplate
								.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] { estimates.getVoyageId() });
						for (Map row : getvslSectorDet) {
							vessel = String.valueOf(row.get("vessel_id"));
							sector = String.valueOf(row.get("sector_id"));
						}
						EstimatesDtlBean portCostObj = new EstimatesDtlBean();
						portCostObj.setCostType("Port Cost");
						portCostObj.setPort(String.valueOf(pol));
						portCostObj.setAccountHeadCode("");
						portCostObj.setCurrency("USD");
						portCostObj.setExchangeRate(1);
						portCostObj.setBcAmount((getEstAmt));
						portCostObj.setTcAmount((getEstAmt));
						portCostObj.setBcAmountbal(currentPortAmt - getEstAmt);
						portCostObj.setTcAmountbal(currentPortAmt - getEstAmt);
						portCostObj.setBcAmountcrt(currentPortAmt);
						portCostObj.setTcAmountcrt(currentPortAmt);
						portCostObj.setOtherRemarks("NET PORT COST FOR - " + estimates.getVoyageId());
						portCostList.add(portCostObj);
						est.setPortCostList(portCostList);
						
					
						estimatesResultBean.setEstimates(est);
					/*	int iJvDtlCount = 0;
						String journalNo = generateJournalNumber("C0001");
						String refernceNo = getRefernceNo("C0001", journalNo);

						Date date = new Date();
						System.out.println(sdf.format(date));

						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
								new Object[] { journalNo, sdf.format(date), "Correction Request Estimate accounting- " + estimates.getVoyageId(), "M001", "C0001", refernceNo });

						iJvDtlCount++;
						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, drAccountHead, "USD", 1, currentPortAmt - getEstAmt, 0,
								"NET PORT COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, drAccountHead.substring(0, 4),
								currentPortAmt - getEstAmt, 0, iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo,
								pod, pod_seq.trim(), null });
						iJvDtlCount++;
						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentPortAmt - getEstAmt,
								"NET PORT COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, crAccountHead.substring(0, 4), 0,
								currentPortAmt - getEstAmt, iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo, pod,
								pod_seq.trim(), null });
						String jvno = "";
						if (getjournalno != null || getjournalno != "" || getjournalno.equalsIgnoreCase(null)) {
							jvno = getjournalno + "," + journalNo;
						} else {
							jvno = journalNo;

						}*/
						/*double bcamount = 0;
						bcamount = currentPortAmt;

						jdbcTemplate.update(EstimatesQueryUtil.updateEstimatesPortCost,
								new Object[] { jvno, bcamount, bcamount, bcamount, estimates.getVoyageId(), pol, pol_seq.trim() });
					*/
					}
					
					else if(currentPortAmt - getEstAmt == 0)
					{
						EstimatesDtlBean portCostObj = new EstimatesDtlBean();
						portCostObj.setCostType("Port Cost");
						portCostObj.setPort(String.valueOf(pol));
						portCostObj.setAccountHeadCode("");
						portCostObj.setCurrency("USD");
						portCostObj.setExchangeRate(1);
						portCostObj.setBcAmount((getEstAmt));
						portCostObj.setTcAmount((getEstAmt));
						portCostObj.setBcAmountbal(currentPortAmt - getEstAmt);
						portCostObj.setTcAmountbal(currentPortAmt - getEstAmt);
						portCostObj.setBcAmountcrt(currentPortAmt);
						portCostObj.setTcAmountcrt(currentPortAmt);
						portCostObj.setOtherRemarks("NET PORT COST FOR - " + estimates.getVoyageId());
						portCostList.add(portCostObj);
						est.setPortCostList(portCostList);
						
					
						estimatesResultBean.setEstimates(est);
					}
				}

			}
			// }

		} catch (Exception e) {
			e.printStackTrace();
		}
		return estimatesResultBean;
	}

	@Override
	public EstimatesResultBean approveestimatesBunkerFOCost(Estimates estimates) {
		DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		boolean bunkerFOcost = true;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		Estimates est = new Estimates();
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
			String getjournalno = "";
			currentbunkerfoAmt = returnEmptyForDouble(String.valueOf(estimates.getFuelOilCost()));

			List<Map<String, Object>> estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountBunkerFOCost, new Object[] { estimates.getVoyageId() });
			for (Map row : estRows) {
				CheckEstAmt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (CheckEstAmt > 0) {
				List<Map<String, Object>> estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtBunkerFOCost, new Object[] { estimates.getVoyageId() });
				for (Map row : estAmtRows) {
					getEstAmt = Double.parseDouble(String.valueOf(row.get("debit")));
					if (String.valueOf("journal_no") != null || String.valueOf("journal_no") != "") {
						getjournalno = String.valueOf(row.get("journal_no"));
					}
				}

				String drAccountHead = "", crAccountHead = "";
				if (currentbunkerfoAmt - getEstAmt > 0 || currentbunkerfoAmt - getEstAmt < 0) {
					String subAcctCode = null;
					drAccountHead = "50020001";
					crAccountHead = "10050001";
					if (!"MARSALINER".equalsIgnoreCase(estimates.getVesselOperator().trim())) {
						crAccountHead = "20010004";
						subAcctCode = estimates.getVesselOpeatorAcctCode();
						if (estimates.getVesselOperator().equalsIgnoreCase("XPRESS")) {
							estimates.setVesselOpeatorAcctCode("VXPR0001");
						}
					}
					List<Map<String, Object>> getvslSectorDet = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] { estimates.getVoyageId() });
					for (Map row : getvslSectorDet) {
						vessel = String.valueOf(row.get("vessel_id"));
						sector = String.valueOf(row.get("sector_id"));
					}
					

					/*int iJvDtlCount = 0;
					String journalNo = generateJournalNumber("C0001");
					String refernceNo = getRefernceNo("C0001", journalNo);

					Date date = new Date();
					System.out.println(sdf.format(date));

					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
							new Object[] { journalNo, sdf.format(date), "Correction Request Estimate accounting- " + estimates.getVoyageId(), "M001", "C0001", refernceNo });

					iJvDtlCount++;

					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, drAccountHead, "USD", 1, currentbunkerfoAmt - getEstAmt, 0,
							"FUEL OIL COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, drAccountHead.substring(0, 4),
							currentbunkerfoAmt - getEstAmt, 0, iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq, refernceNo, pod,
							pod_seq, null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentbunkerfoAmt - getEstAmt,
							"FUEL OIL COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, crAccountHead.substring(0, 4), 0,
							currentbunkerfoAmt - getEstAmt, iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq, refernceNo, pod,
							pod_seq, null });
					String jvno = "";
					if (getjournalno != null || getjournalno != "" || getjournalno.equalsIgnoreCase(null)) {
						jvno = getjournalno + "," + journalNo;
					} else {
						jvno = journalNo;

					}
					double bcamount = 0;
					bcamount = currentbunkerfoAmt;
					jdbcTemplate.update(EstimatesQueryUtil.updateEstimatesbunkercost, new Object[] { jvno, bcamount, bcamount, bcamount, estimates.getVoyageId() });
				*/
				}
				est.setFuelOilCost(currentbunkerfoAmt);
				est.setFuelOilCostcrt(getEstAmt);
				est.setFuelOilCostbalance(currentbunkerfoAmt - getEstAmt);
				estimatesResultBean.setEstimates(est);

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return estimatesResultBean;
	}

	@Override
	public List<VesselArrivalReportBean> getVesselarrlist() throws Exception {
		List<VesselArrivalReportBean> list = new ArrayList<>();
		try {

			list = jdbcTemplate.query(VesselArrivalReportQueryUtil.Get_vessel_Arr_list, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public VesselArrivalReportResultBean approve1(Integer crreqid, HttpServletRequest request) {
		System.out.println("approve1 DAO");
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();

		VesselArrivalReportBean bean = new VesselArrivalReportBean();

		boolean isSuccess = false;

		String http = "http";
		String host = "80.227.247.14";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";
		String level = " - Second Level";

		bean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

		vesselArrivalReportResultBean.setDepartment_id(bean.getArrivalId());

		try {

			String status = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.LEVEL1_APPROVE_STATUS, new Object[] { crreqid }, String.class);

			if (status.equalsIgnoreCase("Pending")) {

				try {

					String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/arrivalreport/approveLevel2?id="
							+ crreqid;

					String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/arrivalreport/rejectLevel2?id="
							+ crreqid;

					String toMail = null;
					String bccMail = null;
//					String ccMail = null;
					Email email = new Email();

					toMail = "appsupport@marsaocean.com";
//					ccMail = "support@paragondynamics.in";
					bccMail ="support@paragondynamics.in";

					String sFromAddress = "support@paragondynamics.in";

					email.setFromEmailAddress(sFromAddress);

					String[] toEmailIds = toMail.split(",");
					String[] bccEmailIds = bccMail.split(",");
//					String[] ccEmailIds = { ccMail };
					email.setToEmailAddress(toEmailIds);
//					email.setCcEmailAddress(ccEmailIds);
					email.setBccEmailAddress(bccEmailIds);

					email.setSubject("Second Level Request Approval for Arrival Report");
					StringBuffer sb = new StringBuffer();

					sb.append("<html><body>");

					/*sb.append("<div>From : " + sFromAddress + "</div><br>");

					sb.append("<div>To : " + toMail + "</div><br>");

					sb.append("<div>CC : sgopes@gmail.com</div><br><br>");*/

					sb.append("<div>Hi,</div><br>");

					sb.append("<div style=\"width:100%\">Arrival Report Details for your Approval" + "</b></div><br><br>");

					sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
					sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Arrival id</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
							+ "Action</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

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

						///MailUtility.sendMail(email, "");

					} catch (Exception e) {

					}

					int count = 0;
					count = jdbcTemplate.update(VesselArrivalReportQueryUtil.APROVE_STATUS_LEVEL1, new Object[] { crreqid });
					count = jdbcTemplate.update(VesselArrivalReportQueryUtil.UPDATE_APROVE_STATUS_PENDING, new Object[] { crreqid });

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
	public VesselArrivalReportResultBean approve2(Integer crreqid, HttpServletRequest request) {
		System.out.println("approve2 DAO");
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();

		VesselArrivalReportBean bean = new VesselArrivalReportBean();
		VesselArrivalReportBean editbean = new VesselArrivalReportBean();

		bean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

		vesselArrivalReportResultBean.setDepartment_id(bean.getArrivalId());
		try {

			int count = 0;

			if (bean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				count = jdbcTemplate.update(VesselArrivalReportQueryUtil.UPDATE_APROVE_STATUS, new Object[] { crreqid });
				count = jdbcTemplate.update(VesselArrivalReportQueryUtil.APROVE_STATUS_LEVEL2, new Object[] { crreqid });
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
			vesselArrivalReportResultBean.setVessel_code(bean.getVesselName());
			vesselArrivalReportResultBean.setPortCode(bean.getPortCode());
			vesselArrivalReportResultBean.setPortSeq(bean.getPortSeq());
			agencyTariffDetailDAO.refreshData(bean.getVoyageId(), "YES");
			//THCestimateEntriesPass(bean.getVoyageId(), bean.getPort(), String.valueOf(bean.getPortSeq()));
			//SlotCostEstimatePass(bean.getVoyageId(), bean.getPort(), String.valueOf(bean.getPortSeq()));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselArrivalReportResultBean;
	}

	@Override
	public VesselArrivalReportResultBean resendMail(Integer crreqid, HttpServletRequest request) {
		System.out.println("resendMail");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();

		VesselArrivalReportBean bean = new VesselArrivalReportBean();

		String http = "http";
		String host = "localhost";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";

		// Integer crreqid = arrivalReport.getCrreqid();

		bean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

		String level = "";

		try {

			// String tenantId = (String) request.getAttribute("tenantid");

			try {

				String toMail = null;
				String bccMail = null;
//				String ccMail = null;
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
//				String[] ccEmailIds = { ccMail };
				email.setToEmailAddress(toEmailIds);
				email.setBccEmailAddress(bccEmailIds);
//				email.setCcEmailAddress(ccEmailIds);
				email.setSubject("Request Approval for Arrival Report");//First Level 
				StringBuffer sb = new StringBuffer();

				sb.append("<html><body>");

				/*sb.append("<div>From : " + sFromAddress + "</div><br>");

				sb.append("<div>To : " + toMail + "</div><br>");

				sb.append("<div>CC : sgopes@gmail.com</div><br><br>");
*/
				sb.append("<div>Hi,</div><br>");

				sb.append("<div style=\"width:100%\">Arrival Report Details for your Approval" + "</b></div><br><br>");

				sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
				sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Arrival id</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
						+ "Action</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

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
				count = jdbcTemplate.update(VesselArrivalReportQueryUtil.UPDATE_APROVE_STATUS_PENDING_for_level, new Object[] { crreqid });

			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselArrivalReportResultBean;

	}

	@Override
	public VesselArrivalReportResultBean editArrival(Integer crreqid) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		VesselArrivalReportBean bean = new VesselArrivalReportBean();
		VesselArrivalReportBean editbean = new VesselArrivalReportBean();

		try {
			bean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

			resultBean.setDepartment_id(bean.getArrivalId());
			editbean = getVesselArrivalReportcrreq(bean.getArrival_id());

			List<Integer> containerList = getContainerList(editbean);
			List<String> hourList = CommonUtil.getHoursList();
			List<String> minuteList = CommonUtil.getMinuteList();
			List<String> berthNumberList = CommonUtil.getBerthNumberList();
			resultBean.setContainerList(containerList);
			resultBean.setHoursList(hourList);
			resultBean.setMinuteList(minuteList);
			resultBean.setBerthNumberList(berthNumberList);
			resultBean.setArrivalReportBean(editbean);
			resultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;
	}

	@Override
	public VesselArrivalReportResultBean approveLevelManual(VesselArrivalReportBean bean, HttpServletRequest request) {
		System.out.println("approveLevelManual DAO");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();
		VesselArrivalReportBean bean1 = new VesselArrivalReportBean();
		boolean isSuccess = false;

		String http = "http";
		String host = "80.227.247.14";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";
		String level = " - Second Level";
		String payer ="";
		String vendor="";
		String currency ="";
		String exchangerate="";

		 bean1 =jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS,new Object[] { bean.getRowId()}, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

		vesselArrivalReportResultBean.setDepartment_id(bean.getArrivalId());

		try {

			String status = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.LEVEL1_APPROVE_STATUS, new Object[] { bean.getRowId() }, String.class);

			if (status.equalsIgnoreCase("Pending")) {

				try {



					int count = 0;
					count = jdbcTemplate.update(VesselArrivalReportQueryUtil.APROVE_STATUS_LEVEL1, new Object[] { bean.getRowId() });
					count = jdbcTemplate.update(VesselArrivalReportQueryUtil.UPDATE_APROVE_STATUS_PENDING,
							new Object[] { bean.getCntype(), bean.getRemarks_first_approval(), bean.getCost(), bean.getRowId() });

					vesselArrivalReportResultBean.setSuccess(true);
					GeneralInvoiceResultBean generalInvoiceResultBean = new GeneralInvoiceResultBean();

					GeneralInvoiceBean objGeneralInvoiceBean = new GeneralInvoiceBean();
					GeneralInvoiceDetailBean giDtlBean = new GeneralInvoiceDetailBean();
					List<GeneralInvoiceDetailBean> giDtlList = new ArrayList<>();
					DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
					String currentdate = dateFormat.format(new Date());
					try{
						vendor = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_Payer, new Object[] { bean1.getCreatedBy() }, String.class);
					}catch(EmptyResultDataAccessException e){
						
					}
					try{
						payer= jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_Vendor, new Object[] { vendor }, String.class);
					}catch(EmptyResultDataAccessException e){
						
					}
					try{
					currency = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_currency, new Object[] { payer }, String.class);
					}catch(EmptyResultDataAccessException e){
						
					}
					try{
					exchangerate = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_exchangerate, new Object[] { payer }, String.class);
					}catch(EmptyResultDataAccessException e){
						
					}
					
					if(bean.getCntype()!=null && !bean.getCntype().equals("")) {
						String voyageSector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getVoyageSector,new Object[]{ bean.getVoyageId() },String.class);
						if(bean.getCntype().equalsIgnoreCase("Agent"))
						{
						giDtlBean.setAccountHead("40050003");
						giDtlBean.setNarration("Automation GI from VESSEL ARIVAL");
						giDtlBean.setBcAmount(bean.getCost());
						giDtlBean.setTcAmount(bean.getCost());
						giDtlBean.setSubAccountCode("");
						giDtlBean.setVoyageCode(bean.getVoyageId());
						giDtlBean.setSectorCode("");
						giDtlBean.setVesselCode(bean.getVesselCode());
						giDtlBean.setVatPerc("0");
						giDtlBean.setVatAccount("20020028");
						giDtlList.add(giDtlBean);
						if (voyageSector != null && !voyageSector.isEmpty() && voyageSector.equals("CSC")) {
							objGeneralInvoiceBean.setCompanyCode("C0028");
						} else {
							objGeneralInvoiceBean.setCompanyCode("C0001");
						} 
						objGeneralInvoiceBean.setInvoiceDate(currentdate);
						objGeneralInvoiceBean.setBlRelated("False");
						objGeneralInvoiceBean.setCustomerName("C01022");
						objGeneralInvoiceBean.setMloName(payer);
						objGeneralInvoiceBean.setQuotationNumber("");
						objGeneralInvoiceBean.setSubject("Automation GI from VESSEL ARIVAL");
						objGeneralInvoiceBean.setCurrencyName(currency);
						objGeneralInvoiceBean.setExchangeRate(exchangerate);
						objGeneralInvoiceBean.setVoyage(bean.getVoyageId());
						objGeneralInvoiceBean.setVesselName(bean.getVesselCode());
						objGeneralInvoiceBean.setPol(bean1.getPortCode());
						objGeneralInvoiceBean.setGIDtl(giDtlList);
						if (vesselArrivalReportResultBean.isSuccess() == true) {
							generalInvoiceResultBean = generalInvoiceDao.saveGeneralInvoice(objGeneralInvoiceBean, userDetails.getUserId(), "");
							String InvNo = generalInvoiceResultBean.getCode();
							System.out.println(InvNo);
							
							
							if (InvNo != null){
								generalInvoiceMailSend(InvNo);
								System.out.println("AUTO GI INSERT DONE!");
								
								
							}
						}
							
							
						String requestedby = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.getemp, new Object[]{userDetails.getUserId()},(String.class));

							
							/*
							 * String url = request.getScheme() + "://" +
							 * request.getServerName() + ":" +
							 * request.getServerPort() +
							 * "/MARSALINER/app/operations/arrivalreport/approveLevel2?id="
							 * + bean.getRowId();
							 * 
							 * String url1 = request.getScheme() + "://" +
							 * request.getServerName() + ":" +
							 * request.getServerPort() +
							 * "/MARSALINER/app/operations/arrivalreport/rejectLevel2?id="
							 * + bean.getRowId();
							 */

							String toMail = null;
							String bccMail = null;
//							String ccMail = null;
							Email email = new Email();

							toMail = "appsupport@marsaocean.com"+","+userDetails.getEmail();
//							ccMail = "support@paragondynamics.in";
							bccMail ="support@paragondynamics.in";

							String sFromAddress = "support@paragondynamics.in";

							email.setFromEmailAddress(sFromAddress);

							String[] toEmailIds = toMail.split(",");
							String[] bccEmailIds = bccMail.split(",");
//							String[] ccEmailIds = { ccMail };
							email.setToEmailAddress(toEmailIds);
//							email.setCcEmailAddress(ccEmailIds);
							email.setBccEmailAddress(bccEmailIds);

							email.setSubject("Second Level Request Raised for Arrival Report");
							StringBuffer sb = new StringBuffer();

							sb.append("<html><body>");

							/*sb.append("<div>From : " + sFromAddress + "</div><br>");

							sb.append("<div>To : " + toMail + "</div><br>");

							sb.append("<div>CC : sgopes@gmail.com</div><br><br>");*/

							sb.append("<div>Hi,</div><br>");

							sb.append("<div style=\"width:100%\">Arrival Report Details for your Approval" + "</b></div><br><br>");

							sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
							sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
									+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Arrival id</td>"
									+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>"
									+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
									+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Requested By</td>"
									+ "</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

							sb.append("<tbody style=\"background: #efeded;\">");
							String trTag = "";
							String sTrHtml = "<tr>";
							sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getArrivalId() + "</td>";
							sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortCode() + "</td>";
							sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortSeq() + "</td>";
							sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVesselName()+ "</td>";
							sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVoyageId() + "</td>";
							sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + requestedby + "</td>";

						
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

							//	MailUtility.sendMail(email, "");

							} catch (Exception e) {

							}
							
							
							
							
							
							
							
							
							
							
							
							
							
							
							
						
							/*
							 * String url11 = request.getScheme() + "://" +
							 * request.getServerName() + ":" +
							 * request.getServerPort() +
							 * "/MARSALINER/app/operations/arrivalreport/approveLevel2?id="
							 * + bean.getRowId();
							 * 
							 * String url111 = request.getScheme() + "://" +
							 * request.getServerName() + ":" +
							 * request.getServerPort() +
							 * "/MARSALINER/app/operations/arrivalreport/rejectLevel2?id="
							 * + bean.getRowId();
							 */
							String toMail1 = null;
							String bccMail1 = null;
//							String ccMail1 = null;
							Email email1 = new Email();

							String emp_id = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_Arrival_createdBy, new Object[] { bean1.getArrivalId() }, String.class);
							String email_id = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.email_id, new Object[] { emp_id }, String.class);

							toMail1 = "appsupport@marsaocean.com"+","+userDetails.getEmail()+","+email_id;
							
//							ccMail1 = "support@paragondynamics.in";
							bccMail ="support@paragondynamics.in";

							String sFromAddress1 = "support@paragondynamics.in";

							email1.setFromEmailAddress(sFromAddress1);

							String[] toEmailIds1 = toMail1.split(",");
							String[] bccEmailIds1 = bccMail1.split(",");
//							String[] ccEmailIds1 = { ccMail1 };
							email1.setToEmailAddress(toEmailIds1);
//							email1.setCcEmailAddress(ccEmailIds1);
							email1.setBccEmailAddress(bccEmailIds1);

							email1.setSubject("First Level Approved  for Arrival Report");
							StringBuffer sb1 = new StringBuffer();

							sb1.append("<html><body>");

							sb1.append("<div>From : " + sFromAddress1 + "</div><br>");

							sb1.append("<div>To : " + toMail1 + "</div><br>");

							sb1.append("<div>CC : sgopes@gmail.com</div><br><br>");

							sb1.append("<div>Hi,</div><br>");

							sb1.append("<div style=\"width:100%\">First Level Approved for below Arrival Report Details." + "</b></div><br><br>");

							sb1.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
							sb1.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
									+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Arrival id</td>"
									+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>"
									+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
									+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Approved By</td>"
									+ "</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

							sb1.append("<tbody style=\"background: #efeded;\">");
							String trTag1 = "";
							String sTrHtml1 = "<tr>";
							sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getArrivalId() + "</td>";
							sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortCode() + "</td>";
							sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortSeq() + "</td>";
							sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVesselName()+ "</td>";
							sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVoyageId() + "</td>";
							sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + requestedby + "</td>";

						
							sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
							sTrHtml1 += "</tr> ";
							trTag1 = trTag1 + sTrHtml1;

							sb1.append(trTag1);
							sb1.append("</tbody>");
							sb1.append("</table>");

							sb1.append("</body>");

							sb1.append("</table></body></html>");

							sb1.append("<br>");

							email1.setBodyHtml(sb1.toString());
							try {

							//	MailUtility.sendMail(email1, "");

							} catch (Exception e) {

							}		
							
							
						}
						
					}
					
				} catch (Exception e) {
					e.printStackTrace();
				}

			} else {

				if (status.equalsIgnoreCase("Level One Approved")) {

					int count = jdbcTemplate.update(VesselArrivalReportQueryUtil.UPDATE_COST_TYPE, new Object[] { bean.getCntype(), bean.getCost(), bean.getRowId() });
					//vesselArrivalReportResultBean.setErrorMessage("Already Approved");
				} else {

					//vesselArrivalReportResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselArrivalReportResultBean;
	}

	@Override
	public VesselArrivalReportResultBean rejectLevelManual(VesselArrivalReportBean bean, HttpServletRequest request) {
		System.out.println("rejectLevelManual DAO");
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();

		bean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS, new Object[] { bean.getRowId() }, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

		vesselArrivalReportResultBean.setDepartment_id(bean.getArrivalId());

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		VesselArrivalReportBean bean1 = new VesselArrivalReportBean();

		 bean1 =jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS,new Object[] { bean.getRowId()}, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

			String emp_id = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_Arrival_createdBy, new Object[] { bean1.getArrivalId() }, String.class);
			String email_id = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.email_id, new Object[] { emp_id }, String.class);
		
		try {

			if (bean.getLevel1Approval().equalsIgnoreCase("Pending")) {

				int count = 0;

				count = jdbcTemplate.update(VesselArrivalReportQueryUtil.UPDATE_REJECT_STATUS, new Object[] { bean.getRowId() });

				int count1 = 0;
				count1 = jdbcTemplate.update(VesselArrivalReportQueryUtil.REJECT_STATUS_LEVEL1, new Object[] { bean.getRowId() });

				
				String rejectedby = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.getemp, new Object[]{userDetails.getUserId()},(String.class));

				/*
				 * String url = request.getScheme() + "://" +
				 * request.getServerName() + ":" + request.getServerPort() +
				 * "/MARSALINER/app/operations/arrivalreport/approveLevel2?id=" +
				 * bean.getRowId();
				 * 
				 * String url1 = request.getScheme() + "://" +
				 * request.getServerName() + ":" + request.getServerPort() +
				 * "/MARSALINER/app/operations/arrivalreport/rejectLevel2?id=" +
				 * bean.getRowId();
				 */

				String toMail = null;
				String bccMail = null;
//				String ccMail = null;
				Email email = new Email();

				toMail = "appsupport@marsaocean.com"+","+userDetails.getEmail()+","+email_id;
//				ccMail = "support@paragondynamics.in";
				bccMail ="support@paragondynamics.in";

				String sFromAddress = "support@paragondynamics.in";

				email.setFromEmailAddress(sFromAddress);

				String[] toEmailIds = toMail.split(",");
				String[] bccEmailIds = bccMail.split(",");
//				String[] ccEmailIds = { ccMail };
				email.setToEmailAddress(toEmailIds);
//				email.setCcEmailAddress(ccEmailIds);
				email.setBccEmailAddress(bccEmailIds);

				email.setSubject("First Level Rejected  for Arrival Report");
				StringBuffer sb = new StringBuffer();

				sb.append("<html><body>");

				/*sb.append("<div>From : " + sFromAddress + "</div><br>");

				sb.append("<div>To : " + toMail + "</div><br>");

				sb.append("<div>CC : sgopes@gmail.com</div><br><br>");*/

				sb.append("<div>Hi,</div><br>");

				sb.append("<div style=\"width:100%\">First Level Rejected for the below Arrival Report Details" + "</b></div><br><br>");

				sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
				sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Arrival id</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Rejected By</td>"
						+ "</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

				sb.append("<tbody style=\"background: #efeded;\">");
				String trTag = "";
				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getArrivalId() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortCode() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortSeq() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVesselName()+ "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVoyageId() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + rejectedby + "</td>";
			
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

				//	MailUtility.sendMail(email, "");

				} catch (Exception e) {

				}
				
				
				
				if (count > 0) {
					vesselArrivalReportResultBean.setSuccess(true);

				} else {
					vesselArrivalReportResultBean.setSuccess(false);
				}
			} else {

				if (bean.getLevel1Approval().equalsIgnoreCase("Level One Approved")) {

					//vesselArrivalReportResultBean.setErrorMessage("Already Approved");
				} else {

					//vesselArrivalReportResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselArrivalReportResultBean;
	}

	@Override
	public VesselArrivalReportResultBean approveLevel2Manual(VesselArrivalReportBean bean, VesselArrivalReportBean bean2, HttpServletRequest request) {
		System.out.println("approveLevel2Manual DAO");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();

		VesselArrivalReportBean editbean = new VesselArrivalReportBean();
		VesselArrivalReportBean oldeditbean = new VesselArrivalReportBean();

		bean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS, new Object[] { bean.getRowId() }, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

		VesselArrivalReportBean bean1 = new VesselArrivalReportBean();

		 bean1 =jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS,new Object[] { bean.getRowId()}, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

			String emp_id = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_Arrival_createdBy, new Object[] { bean1.getArrivalId() }, String.class);
			String email_id = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.email_id, new Object[] { emp_id }, String.class);

		vesselArrivalReportResultBean.setDepartment_id(bean.getArrivalId());
		try {

			int count = 0;

			if (bean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				String approvedby = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.getemp, new Object[]{userDetails.getUserId()},(String.class));

				count = jdbcTemplate.update(VesselArrivalReportQueryUtil.UPDATE_APROVE_STATUS, new Object[] { bean.getRowId() });
				count = jdbcTemplate.update(VesselArrivalReportQueryUtil.APROVE_STATUS_LEVEL2, new Object[] { bean.getRowId() });
				// count=
				// jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_APROVE_STATUS_PENDING,
				// new Object[] {agentCorrectionId});
				
				/*
				 * String url11 = request.getScheme() + "://" +
				 * request.getServerName() + ":" + request.getServerPort() +
				 * "/MARSALINER/app/operations/arrivalreport/approveLevel2?id=" +
				 * bean.getRowId();
				 * 
				 * String url111 = request.getScheme() + "://" +
				 * request.getServerName() + ":" + request.getServerPort() +
				 * "/MARSALINER/app/operations/arrivalreport/rejectLevel2?id=" +
				 * bean.getRowId();
				 */

				String toMail1 = null;
				String bccMail1 = null;
//				String ccMail1 = null;
				Email email1 = new Email();

				if (bean1.getPortCode().equalsIgnoreCase("DJJIB")){
					toMail1 = "appsupport@marsaocean.com"+","+userDetails.getEmail()+","+email_id+","+"appsupport@marsaocean.com";
				} else {
					toMail1 = "appsupport@marsaocean.com"+","+userDetails.getEmail()+","+email_id;
				}
//				ccMail1 = "support@paragondynamics.in";
				bccMail1 ="support@paragondynamics.in";
				String sFromAddress1 = "support@paragondynamics.in";

				email1.setFromEmailAddress(sFromAddress1);

				String[] toEmailIds1 = toMail1.split(",");
				String[] bccEmailIds1 = bccMail1.split(",");
//				String[] ccEmailIds1 = { ccMail1 };
				email1.setToEmailAddress(toEmailIds1);
//				email1.setCcEmailAddress(ccEmailIds1);
				email1.setBccEmailAddress(bccEmailIds1);

				email1.setSubject("Approved  for Arrival Report");//Second Level 
				StringBuffer sb1 = new StringBuffer();

				sb1.append("<html><body>");

				sb1.append("<div>From : " + sFromAddress1 + "</div><br>");

				sb1.append("<div>To : " + toMail1 + "</div><br>");

				sb1.append("<div>CC : sgopes@gmail.com</div><br><br>");

				sb1.append("<div>Hi,</div><br>");

				sb1.append("<div style=\"width:100%\"> Approved for below Arrival Report Details." + "</b></div><br><br>");//Second Levevl

				sb1.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
				sb1.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Arrival id</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Cost Type</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">CR Fee</td>"+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Approved By</td>" 
						+ "</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

				sb1.append("<tbody style=\"background: #efeded;\">");
				String trTag1 = "";
				String sTrHtml1 = "<tr>";
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getArrivalId() + "</td>";
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortCode() + "</td>";
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortSeq() + "</td>";
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVesselName()+ "</td>";
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVoyageId() + "</td>";
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getCntype() + "</td>";
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getCost() + "</td>";
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + approvedby + "</td>";

			
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
				sTrHtml1 += "</tr> ";
				trTag1 = trTag1 + sTrHtml1;

				sb1.append(trTag1);
				sb1.append("</tbody>");
				sb1.append("</table>");
				
				// NEWLY ADDED BY SUNDAR FOR POP VALUES SHOWS IN MAIL
				
				sb1.append("<div style=\"width:100%\"> Approved for below Arrival Report Details PopUp Values." + "</b></div><br><br>");

				sb1.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
				sb1.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px;text-align: center;background-color: #42A5F5;\">Cost Types</td>" + "<td style=\"padding: 10px;text-align: center;background-color: #42A5F5;\">Estimate Amount</td>"
						+ "<td style=\"padding: 10px;text-align: center;background-color: #42A5F5;\">After Correction Amount</td>"
						+ "<td style=\"padding: 10px;text-align: center;background-color: #42A5F5;\">Balance</td>" + "</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>"
						+ "</tr></tbody>");
				
				sb1.append("<tbody style=\"background: #efeded;\">");
				String charter = "Charter Hire Cost";
				String bunkerFO = "Bunker Fo Cost";
				String bunkerGO = "Bunker Go Cost";
				String portCost = "Port Cost";
				Double charterHireCost = 0.0;
				Double charterHireCostCorrect = 0.0;
				Double charterHireCostBalance = 0.0;
				Double fuelOilCost = 0.0;
				Double fuelOilCostCrct = 0.0;
				Double fuelOilCostBalance = 0.0;
				Double gasOilCost = 0.0;
				Double gasOilCostCrct = 0.0;
				Double gasOilCostBalance = 0.0;
				Double bcAmount = 0.0;
				Double bcAmountCrct = 0.0;
				Double bcAmountBal = 0.0;
				
				Estimates charterHireCostList = new Estimates();
				Estimates bunkerFoCostList = new Estimates();
				Estimates bunkerGoCostList = new Estimates();
				List<EstimatesDtlBean> portCostList = new ArrayList();
				
				if (bean2.getEstimatescharterHireCost() != null && !bean2.getEstimatescharterHireCost().equals("")) {

					charterHireCostList = bean2.getEstimatescharterHireCost();

					charterHireCost = charterHireCostList.getCharterHireCost();
					charterHireCostCorrect = charterHireCostList.getCharterHireCostcrt();
					charterHireCostBalance = charterHireCostList.getCharterHireCostbalance();

				}

				if (bean2.getEstimatesbunkerFOCost() != null && !bean2.getEstimatesbunkerFOCost().equals("")) {

					bunkerFoCostList = bean2.getEstimatesbunkerFOCost();

					fuelOilCost = bunkerFoCostList.getFuelOilCost();
					fuelOilCostCrct = bunkerFoCostList.getFuelOilCostcrt();
					fuelOilCostBalance = bunkerFoCostList.getFuelOilCostbalance();

				}

				if (bean2.getEstimatesbunkerGOCost() != null && !bean2.getEstimatesbunkerGOCost().equals("")) {

					bunkerGoCostList = bean2.getEstimatesbunkerGOCost();

					gasOilCost = bunkerFoCostList.getGasOilCost();
					gasOilCostCrct = bunkerFoCostList.getGasOilCostcrt();
					gasOilCostBalance = bunkerFoCostList.getGasOilCostbalance();

				}
				
				if(bean2.getEstimates()!=null && !bean2.getEstimates().equals("")) {
					
					if (bean2.getEstimates().getPortCostList() != null && !bean2.getEstimates().getPortCostList().equals("")) {

						portCostList = bean2.getEstimates().getPortCostList();

						EstimatesDtlBean bcAmountGet = portCostList.get(0);
						
						bcAmount = bcAmountGet.getBcAmount();
						
						EstimatesDtlBean bcAmountCrctGet = portCostList.get(0);
						
						bcAmountCrct = bcAmountCrctGet.getBcAmountcrt();
						
						EstimatesDtlBean bcAmountBalGet = portCostList.get(0);
						
						bcAmountBal = bcAmountBalGet.getBcAmountbal();

					}
					
				}

				String trTag2 = "";
				String sTrHtml2 = "<tr>";
				
				sTrHtml2 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + charter + "</td>";
				sTrHtml2 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + charterHireCost + "</td>";
				sTrHtml2 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + charterHireCostCorrect + "</td>";
				sTrHtml2 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + charterHireCostBalance + "</td>";
				
				sTrHtml2 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
				sTrHtml2 += "</tr> ";
				trTag2 = trTag2 + sTrHtml2;
				
				
				String sTrHtml3 = "<tr>";

				sTrHtml3 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bunkerFO + "</td>";
				sTrHtml3 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + fuelOilCost + "</td>";
				sTrHtml3 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + fuelOilCostCrct + "</td>";
				sTrHtml3 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + fuelOilCostBalance + "</td>";
				
				sTrHtml3 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
				sTrHtml3 += "</tr> ";
				trTag2 = trTag2 + sTrHtml3;
				
				String sTrHtml4 = "<tr>";

				sTrHtml4 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bunkerGO + "</td>";
				sTrHtml4 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + gasOilCost + "</td>";
				sTrHtml4 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + gasOilCostCrct + "</td>";
				sTrHtml4 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + gasOilCostBalance + "</td>";
				
				sTrHtml4 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
				sTrHtml4 += "</tr> ";
				trTag2 = trTag2 + sTrHtml4;
				
				String sTrHtml5 = "<tr>";

				sTrHtml5 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + portCost + "</td>";
				sTrHtml5 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bcAmount + "</td>";
				sTrHtml5 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bcAmountCrct + "</td>";
				sTrHtml5 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bcAmountBal + "</td>";
				
				sTrHtml5 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
				sTrHtml5 += "</tr> ";
				trTag2 = trTag2 + sTrHtml5;

				sb1.append(trTag2);
				sb1.append("</tbody>");
				sb1.append("</table>");
				
				// END

				sb1.append("</body>");

				sb1.append("</table></body></html>");

				sb1.append("<br>");

				email1.setBodyHtml(sb1.toString());
				try {

					MailUtility.sendMail(email1, "");

				} catch (Exception e) {

				}		
				
			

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
			oldeditbean = getVesselArrivalReport(bean.getArrival_id());
			oldeditbean.setArrivalIdCR(bean.getArrivalId());
			oldeditbean.setRowId(bean.getRowId());

			vesselArrivalReportResultBean =insertVesslArrivalReportlog(oldeditbean);
			vesselArrivalReportResultBean = updateVesselArrivalReport(editbean);

			vesselArrivalReportResultBean.setVoyage_id(bean.getVoyageId());
			vesselArrivalReportResultBean.setVessel_code(bean.getVesselName());
			vesselArrivalReportResultBean.setPortCode(bean.getPortCode());
			vesselArrivalReportResultBean.setPortSeq(bean.getPortSeq());
			agencyTariffDetailDAO.refreshData(bean.getVoyageId(), "YES");
			//THCestimateEntriesPass(bean.getVoyageId(), bean.getPort(), String.valueOf(bean.getPortSeq()));
			//SlotCostEstimatePass(bean.getVoyageId(), bean.getPort(), String.valueOf(bean.getPortSeq()));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselArrivalReportResultBean;
	}
	
	
	public VesselArrivalReportResultBean insertVesslArrivalReportlog(VesselArrivalReportBean vesselArrivalReport) {
		System.out.println("insertVesslArrivalReportlog DAO");
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		/*String arrivalId = "";
		arrivalId = generateVesselArrivalId();
		vesselArrivalReport.setArrivalId(arrivalId);*/
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			Map<String, Object> vesselArrivalReportMap = new HashMap<>();
			vesselArrivalReportMap.put("arrivalRptIdCR", vesselArrivalReport.getArrivalIdCR());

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
			vesselArrivalReportMap.put("createdBy",userDetails.getUserId());
			vesselArrivalReportMap.put("pilotHrs", vesselArrivalReport.getPilotHrs());
			vesselArrivalReportMap.put("dieselPrice", vesselArrivalReport.getDieselPrice()); // ADDED BY SUNDAR
			vesselArrivalReportMap.put("wfm", vesselArrivalReport.getWfm());
			vesselArrivalReportMap.put("wdu", vesselArrivalReport.getWdu());
			vesselArrivalReportMap.put("wmv", vesselArrivalReport.getWmv());
			vesselArrivalReportMap.put("firstLineAshore", vesselArrivalReport.getFirstLineAshore()); // ADDED BY SUNDAR
			vesselArrivalReportMap.put("arrivalSpeedBoatHrs", vesselArrivalReport.getArrivalSpeedBoatHrs()); // ADDED BY SUNDAR
			vesselArrivalReportMap.put("nsdIdleBerthDate", vesselArrivalReport.getNsdIdleBerthDate()); // ADDED BY SUNDAR
			vesselArrivalReportMap.put("nsdIdleUnberthDate", vesselArrivalReport.getNsdIdleUnberthDate()); // ADDED BY SUNDAR
			vesselArrivalReportMap.put("numberOfRopesUsed", vesselArrivalReport.getNumberOfRopesUsed()); // ADDED BY JAWAHIR
			vesselArrivalReportMap.put("additionalTugUsed", vesselArrivalReport.getAdditionalTugUsed()); // ADDED BY JAWAHIR
			vesselArrivalReportMap.put("neapingPriority", vesselArrivalReport.getNeapingPriority()); // ADDED BY SUNDAR
			int noOfTugs = 0;
			if ((vesselArrivalReport.getTug1Hour() != null && !vesselArrivalReport.getTug1Hour().isEmpty() && !vesselArrivalReport.getTug1Hour().equals("00"))
					|| (vesselArrivalReport.getTug1Min() != null && !vesselArrivalReport.getTug1Min().isEmpty() && !vesselArrivalReport.getTug1Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug2Hour() != null && !vesselArrivalReport.getTug2Hour().isEmpty() && !vesselArrivalReport.getTug2Hour().equals("00"))
					|| (vesselArrivalReport.getTug2Min() != null && !vesselArrivalReport.getTug2Min().isEmpty() && !vesselArrivalReport.getTug2Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug3Hour() != null && !vesselArrivalReport.getTug3Hour().isEmpty() && !vesselArrivalReport.getTug3Hour().equals("00"))
					|| (vesselArrivalReport.getTug3Min() != null && !vesselArrivalReport.getTug3Min().isEmpty() && !vesselArrivalReport.getTug3Min().equals("00"))) {
				noOfTugs++;
			}
			if ((vesselArrivalReport.getTug4Hour() != null && !vesselArrivalReport.getTug4Hour().isEmpty() && !vesselArrivalReport.getTug4Hour().equals("00"))
					|| (vesselArrivalReport.getTug4Min() != null && !vesselArrivalReport.getTug4Min().isEmpty() && !vesselArrivalReport.getTug4Min().equals("00"))) {
				noOfTugs++;
			}

			vesselArrivalReport.setNoOfTugs(noOfTugs + "");
			vesselArrivalReportMap.put("noOfTugs", noOfTugs);
			String totalTugBerthingTime = totalBerthingHourMins(vesselArrivalReport);
			vesselArrivalReportMap.put("tugBerthingTime", totalTugBerthingTime);

			if (vesselArrivalReport.getArrivalId() != null) {

				UserLog userLog = userlogDao.userLogForInsert(vesselArrivalReport, "B" + vesselArrivalReport.getArrivalId(), vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(vesselArrivalReport, userLog, null);

			}

			namedParameterJdbcTemplate.update(VesselArrivalReportQueryUtil.INSERT_VESSEL_ARRIVAL_HDR_LOG, vesselArrivalReportMap);

			if (vesselArrivalReport.getArrivalId() != null) {

				UserLog userLog = userlogDao.userLogForInsert(vesselArrivalReport, vesselArrivalReport.getArrivalId(), vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(vesselArrivalReport, userLog, null);

			}

			List<ArrivalBunkerTypeBean> bunkerTypeList = vesselArrivalReport.getBunkerTypeList();
			for (ArrivalBunkerTypeBean bunkerType : bunkerTypeList) {
				bunkerType.setArrivalRptId(vesselArrivalReport.getArrivalId());
				UserLog userLog = userlogDao.userLogForInsert(bunkerType, "B" + vesselArrivalReport.getArrivalId() + ',' + bunkerType.getBunkerId(),
						vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselArrivalReport.getArrivalId());

				Double quantityRate = null;
				if (bunkerType.getQuantityRate() != null && !bunkerType.getQuantityRate().isEmpty()) {
					quantityRate = Double.valueOf(bunkerType.getQuantityRate());
				}

				jdbcTemplate.update(VesselArrivalReportQueryUtil.INSERT_VESSEL_ROB_DTL_CR_log,vesselArrivalReport.getRowId(), vesselArrivalReport.getArrivalIdCR(), bunkerType.getBunkerId(), quantityRate);

				userLog = userlogDao.userLogForInsert(bunkerType, vesselArrivalReport.getArrivalId() + ',' + bunkerType.getBunkerId(), vesselArrivalReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselArrivalReport.getArrivalId());
			}
			
			if (vesselArrivalReport.getAdditionalTugUsed().equalsIgnoreCase("YES") && vesselArrivalReport.getTugsMand() != null) {

				jdbcTemplate.update(VesselArrivalReportQueryUtil.INSERT_TUGS_Mandatory_Log,
						vesselArrivalReport.getArrivalId(),vesselArrivalReport.getRowId(), vesselArrivalReport.getTugsMand().getMandTugsUsed(),vesselArrivalReport.getTugsMand().getIsBowThrustOpr(),
						vesselArrivalReport.getTugsMand().getBowThrustUsed(),vesselArrivalReport.getTugsMand().getMandRemarks());

			}


			if ("1".equalsIgnoreCase(vesselArrivalReport.getPortSeq())) {

				int CheckvoyCount = 0;
				int CheckPinCount = 0;
				String prevoyage = "";
				String emailId = "";
				List<Map<String, Object>> voyCount = jdbcTemplate.queryForList(VesselArrivalReportQueryUtil.CheckVoyageCount, new Object[] { vesselArrivalReport.getVoyageId() });
				for (Map row : voyCount) {
					CheckvoyCount = Integer.parseInt(String.valueOf(row.get("cnt")));
				}

				if (CheckvoyCount > 0) {
					List<Map<String, Object>> pinCount = jdbcTemplate.queryForList(VesselArrivalReportQueryUtil.CheckPinCount, new Object[] { vesselArrivalReport.getVoyageId() });
					for (Map row1 : pinCount) {
						CheckPinCount = Integer.parseInt(String.valueOf(row1.get("cnt")));
					}
				}

				if (CheckPinCount > 0) {

					List<Map<String, Object>> preVoy = jdbcTemplate.queryForList(VesselArrivalReportQueryUtil.getPreVoyage, new Object[] { vesselArrivalReport.getVoyageId() });
					for (Map row2 : preVoy) {
						prevoyage = String.valueOf(row2.get("pre_voyage"));
					}

					List<Map<String, Object>> email_id = jdbcTemplate.queryForList(ActualVoyageQueryUtil.getEmail, new Object[] { prevoyage });
					for (Map row2 : email_id) {
						emailId = String.valueOf(row2.get("email_id"));
					}

					//ActualVoyageDAOImpl.mailNotify(prevoyage, emailId, "Arrival Report");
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
	public VesselArrivalReportResultBean rejectLevel2Manual(VesselArrivalReportBean bean, HttpServletRequest request) {
		System.out.println("rejectLevel2Manual DAO");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();

		VesselArrivalReportBean editbean = new VesselArrivalReportBean();

		bean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS, new Object[] { bean.getRowId() }, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

		vesselArrivalReportResultBean.setDepartment_id(bean.getArrivalId());

		VesselArrivalReportBean bean1 = new VesselArrivalReportBean();

		 bean1 =jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS,new Object[] { bean.getRowId()}, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

			String emp_id = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_Arrival_createdBy, new Object[] { bean1.getArrivalId() }, String.class);
			String email_id = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.email_id, new Object[] { emp_id }, String.class);
			
		try {

			int count1 = 0;
			if (bean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				String rejectedby = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.getemp, new Object[]{userDetails.getUserId()},(String.class));

				count1 = jdbcTemplate.update(VesselArrivalReportQueryUtil.REJECT_STATUS_LEVEL2, new Object[] { bean.getRowId() });
				
				/*
				 * String url = request.getScheme() + "://" +
				 * request.getServerName() + ":" + request.getServerPort() +
				 * "/MARSALINER/app/operations/arrivalreport/approveLevel2?id=" +
				 * bean.getRowId();
				 * 
				 * String url1 = request.getScheme() + "://" +
				 * request.getServerName() + ":" + request.getServerPort() +
				 * "/MARSALINER/app/operations/arrivalreport/rejectLevel2?id=" +
				 * bean.getRowId();
				 */

				String toMail = null;
				String bccMail = null;
//				String ccMail = null;
				Email email = new Email();

				toMail = "appsupport@marsaocean.com"+","+userDetails.getEmail()+","+email_id;
//				ccMail = "support@paragondynamics.in";
				bccMail ="support@paragondynamics.in";

				String sFromAddress = "support@paragondynamics.in";

				email.setFromEmailAddress(sFromAddress);

				String[] toEmailIds = toMail.split(",");
				String[] bccEmailIds = bccMail.split(",");
//				String[] ccEmailIds = { ccMail };
 				email.setToEmailAddress(toEmailIds);
//				email.setCcEmailAddress(ccEmailIds);
				email.setBccEmailAddress(bccEmailIds);

				email.setSubject("Rejected  for Arrival Report");//Second Level 
				StringBuffer sb = new StringBuffer();

				sb.append("<html><body>");

				/*sb.append("<div>From : " + sFromAddress + "</div><br>");

				sb.append("<div>To : " + toMail + "</div><br>");

				sb.append("<div>CC : sgopes@gmail.com</div><br><br>");*/

				sb.append("<div>Hi,</div><br>");

				sb.append("<div style=\"width:100%\">Rejected for the below Arrival Report Details" + "</b></div><br><br>");//Second Level 

				sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
				sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Arrival id</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Rejected By</td>"
						+ "</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

				sb.append("<tbody style=\"background: #efeded;\">");
				String trTag = "";
				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getArrivalId() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortCode() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortSeq() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVesselName()+ "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVoyageId() + "</td>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + rejectedby + "</td>";

			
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
	public VesselArrivalReportResultBean viewArrival(Integer crreqid) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		VesselArrivalReportBean bean = new VesselArrivalReportBean();
		VesselArrivalReportBean editbean = new VesselArrivalReportBean();

		try {
			bean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

			resultBean.setDepartment_id(bean.getArrivalId());
			resultBean.setArrival_id(bean.getArrival_id());
			editbean = getVesselArrivalReportcrreq(bean.getArrival_id());
			resultBean.setEstatus(bean.getLevel2Approval());
			List<Integer> containerList = getContainerList(editbean);
			List<String> hourList = CommonUtil.getHoursList();
			List<String> minuteList = CommonUtil.getMinuteList();
			List<String> berthNumberList = CommonUtil.getBerthNumberList();
			resultBean.setNewcontainerList(containerList);
			resultBean.setNewhoursList(hourList);
			resultBean.setNewminuteList(minuteList);
			resultBean.setNewberthNumberList(berthNumberList);
			
			resultBean.setNewarrivalReportBean(editbean);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return resultBean;
	}

	
	public void generalInvoiceMailSend(String invoice) {
		Email email = new Email();
		GeneralInvoiceResultBean objGeneralInvoiceResultBean = new GeneralInvoiceResultBean();
		PrintGeneralInvoiceBean objGeneralInvoiceBean = new PrintGeneralInvoiceBean();
		objGeneralInvoiceBean = objGeneralInvoiceService.getGeneralInvoiceForView(invoice);
		objGeneralInvoiceResultBean.setPrintGLInvoice(objGeneralInvoiceBean);
		// get user mail
		BunkerRateEmployeeBean objEmployeeBean = objGeneralInvoiceService.getUserMail("M001");
		// get payer email
		String userMailId = objEmployeeBean.getEmployeeEmailId();
		String sPayerMailId = objGeneralInvoiceService.getPayerMail(objGeneralInvoiceBean.getMloCode());
		String path = ConfigurationProps.exportFilesPath;

		String[] toEmailIds = null;
		email.setSubject("Invoice NO:" + invoice);
		if (!sPayerMailId.isEmpty()) {
			sPayerMailId = sPayerMailId + "," + userMailId + "," + "appsupport@marsaocean.com";
			String id = new String(userMailId);
			int index = id.indexOf('@');
			String ext = id.substring(index + 1);
			System.out.println(ext);

			if (!ext.equalsIgnoreCase("@paragondynamics.in"))
				userMailId = "appsupport@marsaocean.com";

			else {
				// if (!ext.equalsIgnoreCase("@paragondynamics.in"))
				userMailId = "appsupport@marsaocean.com";
			}

			toEmailIds = sPayerMailId.split(",");
			// email = new Email();
			email.setFromEmailAddress(userMailId);
			email.setToEmailAddress(toEmailIds);
		}

		StringBuffer sb1 = new StringBuffer();

		sb1.append("Dear " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getMloName()) + "\n\n");
		sb1.append("Please find the attachment for Invoice details:\n\n");
		if (objGeneralInvoiceBean.getCustomerName().startsWith("EVERGREEN")) {
			sb1.append("Vessel :" + objGeneralInvoiceBean.getVesselName() + "\n");
			sb1.append("Voyage :" + objGeneralInvoiceBean.getVoyage() + "\n");
			sb1.append("Amount :" + objGeneralInvoiceBean.getTotalBCamount() + "\n\n");
		}

		sb1.append("Best Regards" + "\n\n");

		sb1.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName()) + "\n\n" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "\n\n");
		sb1.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "\n\n");
		sb1.append(CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "\n\n");
		sb1.append("T: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "\n\nF: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax())
				+ "\n\nEmail: " + CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()));

		email.setBodyText(sb1.toString());

		List<String> files = new ArrayList<>();

		String sFilePath = objGeneralInvoiceService.generatePDF(objGeneralInvoiceBean, path);

		if (sFilePath != null) {
			files.add(sFilePath);
		}

		try {
			String filepathdoc = ConfigurationProps.quotationFilesPath + "/" + invoice;
			File folder = new File(filepathdoc);

			File[] listfiles = folder.listFiles();
			String filePath = "";
			int i = 0;
			if (folder.listFiles() != null) {

				for (File fileEntry : folder.listFiles()) {

					if (fileEntry.isDirectory()) {

					} else {
						filePath = listfiles[i].toString();
						files.add(filePath);

					}

					i++;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			MailUtility.sendMailMultipleAttachments(email, files);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public VesselArrivalReportBean getVesselArrivalReportlog(String arrival_id) {
		VesselArrivalReportBean arrivalReport = null;
		try {
			arrivalReport = editVesselArrivalReportHeaderlog(arrival_id);
			arrivalReport.setBunkerTypeList(getBunkerTypeListlog(arrival_id));
			arrivalReport.setTugsMand(MandatoryTugsLog(arrival_id));
		} catch (Exception ex) {
			ex.printStackTrace();
			throw ex;
		}
		return arrivalReport;
	}
	private MandatoryTugsUsedBean MandatoryTugsLog(String arrival_id) {
		// TODO Auto-generated method stub
		MandatoryTugsUsedBean objBean = new MandatoryTugsUsedBean();
		try {

			objBean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.SELECT_TUGS_Mandatory_Log, new BeanPropertyRowMapper<>(
					MandatoryTugsUsedBean.class), arrival_id);

		} catch(Exception e) {
			e.printStackTrace();
		}
		return objBean;
	}

	private VesselArrivalReportBean editVesselArrivalReportHeaderlog(String vesselArrivalid) {
		VesselArrivalReportBean arrivalReport = null;
		try {
			Map<String, Object> map = jdbcTemplate.queryForMap(VesselArrivalReportQueryUtil.SELECT_ARRIVAL_REPORT_BY_ID_LOG, vesselArrivalid);

			if (map != null) {
				arrivalReport = new VesselArrivalReportBean();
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
				if (map.get("pilotHrs") != null) {
					arrivalReport.setPilotHrs(Integer.parseInt(map.get("pilotHrs").toString().trim()));
				} else {
					arrivalReport.setPilotHrs(null);
				}
				if (map.get("dieselPrice") != null) {
					arrivalReport.setDieselPrice(map.get("dieselPrice").toString().trim());
				} else {
					arrivalReport.setDieselPrice(null);
				}
				if (map.get("arrivalSpeedBoatHrs") != null) {
					arrivalReport.setArrivalSpeedBoatHrs(map.get("arrivalSpeedBoatHrs").toString().trim());
				} else {
					arrivalReport.setArrivalSpeedBoatHrs(null);
				}
				if (map.get("firstLineAshore") != null) {
					arrivalReport.setFirstLineAshore(map.get("firstLineAshore").toString().trim());
				}
				if (map.get("nsdIdleBerthDate") != null) {
					arrivalReport.setNsdIdleBerthDate(map.get("nsdIdleBerthDate").toString().trim());
				}
				if (map.get("nsdIdleUnBerthDate") != null) {
					arrivalReport.setNsdIdleUnberthDate(map.get("nsdIdleUnBerthDate").toString().trim());
				}
				if (map.get("numberOfRopesUsed") != null) {
					arrivalReport.setNumberOfRopesUsed(map.get("numberOfRopesUsed").toString().trim());
				}
				if (map.get("additionalTugUsed") != null) {
					arrivalReport.setAdditionalTugUsed(map.get("additionalTugUsed").toString().trim());
				}
				if (map.get("neapingPriority") != null) {
					arrivalReport.setNeapingPriority(map.get("neapingPriority").toString().trim());
				}

			}
			Map<String, Object> vesselMap = jdbcTemplate.queryForMap(VesselArrivalReportQueryUtil.SELECT_VESSEL_BY_CODE, arrivalReport.getVesselCode());
			if (vesselMap.get("vessel_name") != null) {
				arrivalReport.setVesselName(vesselMap.get("vessel_name").toString());
			}
			Map<String, Object> portMap = jdbcTemplate.queryForMap(VesselArrivalReportQueryUtil.SELECT_PORT_BY_CODE, arrivalReport.getPortCode());
			if (portMap.get("port_name") != null) {
				arrivalReport.setPort(arrivalReport.getPortSeq() + " - " + portMap.get("port_name").toString().trim());
			}
			int goApprovedcount = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_GO_COUNT, arrivalReport.getVoyageId());
			int foApprovedcount = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_FO_COUNT, arrivalReport.getVoyageId());
			if (goApprovedcount > 0) {
				arrivalReport.setGoStatus("A");
			}
			if (foApprovedcount > 0) {
				arrivalReport.setFoStatus("A");
			}
		} catch (Exception e) {
			throw e;
		}
		return arrivalReport;
	}
	private List<ArrivalBunkerTypeBean> getBunkerTypeListlog(String vesselArrivalid) {
		List<ArrivalBunkerTypeBean> bunkerTypeList = null;
		try {
			bunkerTypeList = jdbcTemplate.query(VesselArrivalReportQueryUtil.SELECT_BUNKER_TYPE_BY_ARRIVAL_ID_LOG, new BeanPropertyRowMapper<>(
					ArrivalBunkerTypeBean.class), vesselArrivalid, vesselArrivalid);
		} catch (Exception e) {
			throw e;
		}
		return bunkerTypeList;
	}

	@Override
	public int logcount(String arrival_id) {
		// TODO Auto-generated method stub
		int count1 = 0;
		try{
			
			count1 = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.LOG_COUNT, Integer.class, arrival_id);

		}catch(Exception e){
			e.printStackTrace();
		}
		return count1;
	}

	@Override
	public EstimatesResultBean approveestimatesCharterHireCostJVPOSTING(Estimates estimates) {
		boolean ischartercost = true;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		Estimates est = new Estimates();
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
			String getjournalno = "";
			currentCharterhireAmt = returnEmptyForDouble(String.valueOf(estimates.getCharterHireCost()));

			List<Map<String, Object>> estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountCharterhire, new Object[] { estimates.getVoyageId() });
			for (Map row : estRows) {
				CheckEstAmt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (CheckEstAmt > 0) {
				List<Map<String, Object>> estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtCharterhire, new Object[] { estimates.getVoyageId() });
				for (Map row : estAmtRows) {
					getEstAmt = Double.parseDouble(String.valueOf(row.get("debit")));
					if (String.valueOf("journal_no") != null || String.valueOf("journal_no") != "") {
						getjournalno = String.valueOf(row.get("journal_no"));
					}
				}

				String drAccountHead = "", crAccountHead = "",subAcctCode =null;
				if (currentCharterhireAmt - getEstAmt > 0 || currentCharterhireAmt - getEstAmt < 0) {
					
					if(rows1.getCostType()!=null && !rows1.getCostType().equals("")) {
						if (rows1.getCostType().equalsIgnoreCase("Charter Hire Cost") && estimates.getVesselOwner().equalsIgnoreCase("Owned - MARSALINER")) {
							drAccountHead = "50000001";
							crAccountHead = "10070004";
						} else if (rows1.getCostType().equalsIgnoreCase("Charter Hire Cost") && !estimates.getVesselOwner().equalsIgnoreCase("Owned - MARSALINER")) {
							drAccountHead = "50000002";
							crAccountHead = "10070004";
						}
						
						if (!"MARSALINER".equalsIgnoreCase(estimates.getVesselOperator().trim())) {
							crAccountHead = "20010004";
							subAcctCode = estimates.getVesselOpeatorAcctCode();
							if (estimates.getVesselOperator().equalsIgnoreCase("XPRESS")) {
								estimates.setVesselOpeatorAcctCode("VXPR0001");
							}
						}


						List<Map<String, Object>> getvslSectorDet = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] { estimates.getVoyageId() });
						for (Map row : getvslSectorDet) {
							vessel = String.valueOf(row.get("vessel_id"));
							sector = String.valueOf(row.get("sector_id"));
						}
					}
					
					est.setCharterHireCost(currentCharterhireAmt);
					est.setCharterHireCostcrt(getEstAmt);
					est.setCharterHireCostbalance(currentCharterhireAmt - getEstAmt);
					estimatesResultBean.setEstimates(est);

					/*int iJvDtlCount = 0;
					String journalNo = generateJournalNumber("C0001");
					String refernceNo = getRefernceNo("C0001", journalNo);

					Date date = new Date();
					System.out.println(sdf.format(date));

					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
							new Object[] { journalNo, sdf.format(date), "Correction Request Estimate accounting- " + estimates.getVoyageId(), "M001", "C0001", refernceNo });

					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, drAccountHead, "USD", 1, currentCharterhireAmt - getEstAmt, 0,
							"NET CHARTER HIRE COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, drAccountHead.substring(0, 4),
							currentCharterhireAmt - getEstAmt, 0, iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq, refernceNo, pod,
							pod_seq, null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentCharterhireAmt - getEstAmt,
							"NET CHARTER HIRE COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, crAccountHead.substring(0, 4), 0,
							currentCharterhireAmt - getEstAmt, iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq, refernceNo, pod,
							pod_seq, null });
					
					
					
					
					String jvno = "";
					if (getjournalno != null || getjournalno != "" || getjournalno.equalsIgnoreCase(null)) {
						jvno = getjournalno + "," + journalNo;
					} else {
						jvno = journalNo;

					}*/
					double bcamount = 0;
					bcamount = currentCharterhireAmt;
					
					jdbcTemplate.update(EstimatesQueryUtil.updateEstimatescharterhire1, new Object[] {  bcamount, bcamount, bcamount, estimates.getVoyageId() });
				
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return estimatesResultBean;
	}

	@Override
	public EstimatesResultBean approveestimatesBunkerFOCostJVPOSTING(Estimates estimates) {
		DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		boolean bunkerFOcost = true;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		Estimates est = new Estimates();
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
			String getjournalno = "";
			currentbunkerfoAmt = returnEmptyForDouble(String.valueOf(estimates.getFuelOilCost()));

			List<Map<String, Object>> estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountBunkerFOCost, new Object[] { estimates.getVoyageId() });
			for (Map row : estRows) {
				CheckEstAmt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (CheckEstAmt > 0) {
				List<Map<String, Object>> estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtBunkerFOCost, new Object[] { estimates.getVoyageId() });
				for (Map row : estAmtRows) {
					getEstAmt = Double.parseDouble(String.valueOf(row.get("debit")));
					if (String.valueOf("journal_no") != null || String.valueOf("journal_no") != "") {
						getjournalno = String.valueOf(row.get("journal_no"));
					}
				}

				String drAccountHead = "", crAccountHead = "";
				if (currentbunkerfoAmt - getEstAmt > 0 || currentbunkerfoAmt - getEstAmt < 0) {
					String subAcctCode = null;
					drAccountHead = "50020001";
					crAccountHead = "10050001";
					if (!"MARSALINER".equalsIgnoreCase(estimates.getVesselOperator().trim())) {
						crAccountHead = "20010004";
						subAcctCode = estimates.getVesselOpeatorAcctCode();
						if (estimates.getVesselOperator().equalsIgnoreCase("XPRESS")) {
							estimates.setVesselOpeatorAcctCode("VXPR0001");
						}
					}
					List<Map<String, Object>> getvslSectorDet = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] { estimates.getVoyageId() });
					for (Map row : getvslSectorDet) {
						vessel = String.valueOf(row.get("vessel_id"));
						sector = String.valueOf(row.get("sector_id"));
					}
					est.setFuelOilCost(currentbunkerfoAmt);
					est.setFuelOilCostcrt(getEstAmt);
					est.setFuelOilCostbalance(currentbunkerfoAmt - getEstAmt);
					estimatesResultBean.setEstimates(est);

					/*int iJvDtlCount = 0;
					String journalNo = generateJournalNumber("C0001");
					String refernceNo = getRefernceNo("C0001", journalNo);

					Date date = new Date();
					System.out.println(sdf.format(date));

					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
							new Object[] { journalNo, sdf.format(date), "Correction Request Estimate accounting- " + estimates.getVoyageId(), "M001", "C0001", refernceNo });

					iJvDtlCount++;

					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, drAccountHead, "USD", 1, currentbunkerfoAmt - getEstAmt, 0,
							"FUEL OIL COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, drAccountHead.substring(0, 4),
							currentbunkerfoAmt - getEstAmt, 0, iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq, refernceNo, pod,
							pod_seq, null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentbunkerfoAmt - getEstAmt,
							"FUEL OIL COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, crAccountHead.substring(0, 4), 0,
							currentbunkerfoAmt - getEstAmt, iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq, refernceNo, pod,
							pod_seq, null });
					String jvno = "";
					if (getjournalno != null || getjournalno != "" || getjournalno.equalsIgnoreCase(null)) {
						jvno = getjournalno + "," + journalNo;
					} else {
						jvno = journalNo;

					}*/
					double bcamount = 0;
					bcamount = currentbunkerfoAmt;
					jdbcTemplate.update(EstimatesQueryUtil.updateEstimatesbunkercost1, new Object[] {  bcamount, bcamount, bcamount, estimates.getVoyageId() });
				
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return estimatesResultBean;
	}

	@Override
	public EstimatesResultBean approveestimatesBunkerGOCostJVPOSTING(Estimates estimates) {
		DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		Estimates est = new Estimates();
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
			String getjournalno = "";
			currentbunkerfoAmt = returnEmptyForDouble(String.valueOf(estimates.getGasOilCost()));

			List<Map<String, Object>> estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountBunkerGOCost, new Object[] { estimates.getVoyageId() });
			for (Map row : estRows) {
				CheckEstAmt = Integer.parseInt(String.valueOf(row.get("cnt")));
			}

			if (CheckEstAmt > 0) {
				List<Map<String, Object>> estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtBunkerGOCost, new Object[] { estimates.getVoyageId() });
				for (Map row : estAmtRows) {
					getEstAmt = Double.parseDouble(String.valueOf(row.get("debit")));
					if (String.valueOf("journal_no") != null || String.valueOf("journal_no") != "") {
						getjournalno = String.valueOf(row.get("journal_no"));
					}
				}

				String drAccountHead = "", crAccountHead = "";
				if (currentbunkerfoAmt - getEstAmt > 0 || currentbunkerfoAmt - getEstAmt < 0) {
					String subAcctCode = null;
					drAccountHead = "50020002";
					crAccountHead = "10050002";

					if (!"MARSALINER".equalsIgnoreCase(estimates.getVesselOperator().trim())) {
						crAccountHead = "20010004";
						subAcctCode = estimates.getVesselOpeatorAcctCode();
						if (estimates.getVesselOperator().equalsIgnoreCase("XPRESS")) {
							estimates.setVesselOpeatorAcctCode("VXPR0001");
						}
					}

					List<Map<String, Object>> getvslSectorDet = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] { estimates.getVoyageId() });
					for (Map row : getvslSectorDet) {
						vessel = String.valueOf(row.get("vessel_id"));
						sector = String.valueOf(row.get("sector_id"));
					}
					
					est.setGasOilCost(currentbunkerfoAmt);
					est.setGasOilCostcrt(getEstAmt);
					est.setGasOilCostbalance(currentbunkerfoAmt - getEstAmt);
					estimatesResultBean.setEstimates(est);

				/*int iJvDtlCount = 0;
					String journalNo = generateJournalNumber("C0001");
					String refernceNo = getRefernceNo("C0001", journalNo);

					Date date = new Date();
					System.out.println(sdf.format(date));

					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
							new Object[] { journalNo, sdf.format(date), "Correction Request Estimate accounting- " + estimates.getVoyageId(), "M001", "C0001", refernceNo });

					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, drAccountHead, "USD", 1, currentbunkerfoAmt - getEstAmt, 0,
							"GAS OIL COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, drAccountHead.substring(0, 4),
							currentbunkerfoAmt - getEstAmt, 0, iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq, refernceNo, pod,
							pod_seq, null });
					iJvDtlCount++;
					jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentbunkerfoAmt - getEstAmt,
							"GAS OIL COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, crAccountHead.substring(0, 4), 0,
							currentbunkerfoAmt - getEstAmt, iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq, refernceNo, pod,
							pod_seq, null });
					String jvno = "";
					if (getjournalno != null || getjournalno != "" || getjournalno.equalsIgnoreCase(null)) {
						jvno = getjournalno + "," + journalNo;
					} else {
						jvno = journalNo;

					}*/
					double bcamount = 0;
					bcamount = currentbunkerfoAmt;
					jdbcTemplate.update(EstimatesQueryUtil.updateEstimatesbunkerGOcost1, new Object[] {  bcamount, bcamount, bcamount, estimates.getVoyageId() });
				
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return estimatesResultBean;
	}

	@Override
	public EstimatesResultBean PortCostEstimatePassJVPOSTING(Estimates estimates) {
		boolean portcost = true;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		Estimates est = new Estimates();
		EstimatesDtlBean estimatesDtlBean = new EstimatesDtlBean();
		List<EstimatesDtlBean> portCostList =  new ArrayList<>();

		try {
			List<List<Map<String, Object>>> list = new ArrayList<>();

			jdbcTemplate.execute(" set datestyle to DMY");
			int portseq = Integer.parseInt(estimates.getPortSeq().trim());
			String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class, estimates.getVoyageId());
			String query = EstimatesQueryUtil.sgetPortPerformanceNCostNew;
			if (company != null && company.equalsIgnoreCase("C0003")) {
				query = query + " order by vp.voyage_id,vp.PORT_SEQUENCE asc ";
			} else {
				query = query + " and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null)   order by vp.voyage_id,vp.PORT_SEQUENCE asc ";
			}
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query, new Object[] { estimates.getVoyageId(),portseq});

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
				/*
				 * List<Map<String, Object>> estRows =
				 * jdbcTemplate.queryForList(
				 * AgencyTariffDetailQueryUtil.checkEstCountPort, new Object[] {
				 * estimates.getVoyageId(), estimates.getPortCode(),
				 * estimates.getPortSeq().trim()});
				 */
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
						String subAcctCode = null;
						drAccountHead = "50080001";
						crAccountHead = "20050005";

						if (!"MARSALINER".equalsIgnoreCase(estimates.getVesselOperator().trim())) {
							crAccountHead = "20010004";
							subAcctCode = estimates.getVesselOpeatorAcctCode();
							if (estimates.getVesselOperator().equalsIgnoreCase("XPRESS")) {
								estimates.setVesselOpeatorAcctCode("VXPR0001");
							}
						}

						List<Map<String, Object>> getvslSectorDet = jdbcTemplate
								.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] { estimates.getVoyageId() });
						for (Map row : getvslSectorDet) {
							vessel = String.valueOf(row.get("vessel_id"));
							sector = String.valueOf(row.get("sector_id"));
						}
						EstimatesDtlBean portCostObj = new EstimatesDtlBean();
						portCostObj.setCostType("Port Cost");
						portCostObj.setPort(String.valueOf(pol));
						portCostObj.setAccountHeadCode("");
						portCostObj.setCurrency("USD");
						portCostObj.setExchangeRate(1);
						portCostObj.setBcAmount((getEstAmt));
						portCostObj.setTcAmount((getEstAmt));
						portCostObj.setBcAmountbal(currentPortAmt - getEstAmt);
						portCostObj.setTcAmountbal(currentPortAmt - getEstAmt);
						portCostObj.setBcAmountcrt(currentPortAmt);
						portCostObj.setTcAmountcrt(currentPortAmt);
						portCostObj.setOtherRemarks("NET PORT COST FOR - " + estimates.getVoyageId());
						portCostList.add(portCostObj);
						est.setPortCostList(portCostList);
						
					
						estimatesResultBean.setEstimates(est);
						/*int iJvDtlCount = 0;
						String journalNo = generateJournalNumber("C0001");
						String refernceNo = getRefernceNo("C0001", journalNo);

						Date date = new Date();
						System.out.println(sdf.format(date));

						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
								new Object[] { journalNo, sdf.format(date), "Correction Request Estimate accounting- " + estimates.getVoyageId(), "M001", "C0001", refernceNo });

						iJvDtlCount++;
						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, drAccountHead, "USD", 1, currentPortAmt - getEstAmt, 0,
								"NET PORT COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, drAccountHead.substring(0, 4),
								currentPortAmt - getEstAmt, 0, iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo,
								pod, pod_seq.trim(), null });
						iJvDtlCount++;
						jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL, new Object[] { journalNo, crAccountHead, "USD", 1, 0, currentPortAmt - getEstAmt,
								"NET PORT COST FOR -  " + estimates.getVoyageId(), null, estimates.getVoyageId(), vessel, sector, crAccountHead.substring(0, 4), 0,
								currentPortAmt - getEstAmt, iJvDtlCount, null, null, pol, null, null, null, null, null, "C0001", null, null, null, pol_seq.trim(), refernceNo, pod,
								pod_seq.trim(), null });
						String jvno = "";
						if (getjournalno != null || getjournalno != "" || getjournalno.equalsIgnoreCase(null)) {
							jvno = getjournalno + "," + journalNo;
						} else {
							jvno = journalNo;

						}*/
						double bcamount = 0;
						bcamount = currentPortAmt;

						jdbcTemplate.update(EstimatesQueryUtil.updateEstimatesPortCost1,
								new Object[] {  bcamount, bcamount, bcamount, estimates.getVoyageId(), pol, pol_seq.trim() });
					
					}
				}

			}
			// }

		} catch (Exception e) {
			e.printStackTrace();
		}
		return estimatesResultBean;
	}

	@Override
	public VesselArrivalReportResultBean finalreject(VesselArrivalReportBean bean, HttpServletRequest request) {
		System.out.println("finalreject DAO");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();
		VesselArrivalReportBean vesselArrivalReportBean = new VesselArrivalReportBean();

		VesselArrivalReportBean editbean = new VesselArrivalReportBean();
		VesselArrivalReportBean oldeditbean = new VesselArrivalReportBean();

//		vesselArrivalReportBean = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS_reject, new Object[] { bean.getArrivalId() }, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

		VesselArrivalReportBean bean1 = new VesselArrivalReportBean();

//		 bean1 =jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS_to_Reject,new Object[] { bean.getArrivalId()}, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));
//
//			
//
//		vesselArrivalReportResultBean.setDepartment_id(bean.getArrivalId());
		try {

			int count = 0;

			count = jdbcTemplate.update(VesselArrivalReportQueryUtil.REJECT_STATUS_LEVEL2_FINAL, new Object[] { bean.getArrivalId() });

			
			
//			editbean = getVesselArrivalReportlog(bean.getArrivalId());
//			oldeditbean = getVesselArrivalReport(bean.getArrivalId());
//			oldeditbean.setArrivalIdCR(bean.getArrivalId());
//
//			vesselArrivalReportResultBean = updateVesselArrivalReport(editbean);
//
//			vesselArrivalReportResultBean.setVoyage_id(bean.getVoyageId());
//			vesselArrivalReportResultBean.setVessel_code(bean.getVesselName());
//			vesselArrivalReportResultBean.setPortCode(bean.getPortCode());
//			vesselArrivalReportResultBean.setPortSeq(bean.getPortSeq());
//			agencyTariffDetailDAO.refreshData(bean.getVoyageId(), "YES");
			//THCestimateEntriesPass(bean.getVoyageId(), bean.getPort(), String.valueOf(bean.getPortSeq()));
			//SlotCostEstimatePass(bean.getVoyageId(), bean.getPort(), String.valueOf(bean.getPortSeq()));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselArrivalReportResultBean;
	}
	
	@Override
	public VesselArrivalReportResultBean approveLevel2ManualAgentMailSent(VesselArrivalReportBean bean, HttpServletRequest request) {
		System.out.println("approveLevel2Manual DAO");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();

		VesselArrivalReportBean editbean = new VesselArrivalReportBean();
		VesselArrivalReportBean oldeditbean = new VesselArrivalReportBean();

		VesselArrivalReportBean bean1 = new VesselArrivalReportBean();

		bean1 = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_DETAILS, new Object[] { bean.getRowId() }, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

		String emp_id = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_Arrival_createdBy, new Object[] { bean1.getArrivalId() }, String.class);
		String email_id = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.email_id, new Object[] { emp_id }, String.class);

		vesselArrivalReportResultBean.setDepartment_id(bean.getArrivalId());
		
		try {
			
			int count = 0;
			String status = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.LEVEL2_APPROVE_STATUS, new Object[] { bean.getRowId() }, String.class);
			
			if (status.equalsIgnoreCase("Level Two Approved")) {
				
				String toMail1 = null;
				Email email = new Email();
				String printemail = "";
				String[] emailIds = null;
				
				if(bean.getPortCode()!=null && !bean.getPortCode().equals("")) {
					
					String queryForEmail = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.AGENT_EMAIL_PICK,new Object[]{bean.getPortCode()}, String.class);
					
					String approvedby = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.getemp, new Object[]{userDetails.getUserId()},(String.class));
					
					String from = "support@paragondynamics.in";
					email.setFromEmailAddress(from);
//					String to = "sugand@paragondynamics.in,vishnuselvan@paragondynamics.in";
					if(queryForEmail.contains(",")) {
						emailIds = queryForEmail.split(",");
						List<String> list = new ArrayList<>(Arrays.asList(emailIds));
						list.remove("appsupport@marsaocean.com");
						emailIds = list.toArray(new String[0]);
						printemail = toString(emailIds);
					}else {
						emailIds = new String[] {queryForEmail};
						printemail = queryForEmail;
					}
					
					
					if(emailIds.length > 0){
					
					email.setToEmailAddress(emailIds);
					
					email.setSubject("Approved  for Arrival Report");//Second Level 
					StringBuffer sb1 = new StringBuffer();

					sb1.append("<html><body>");

					sb1.append("<div>From : " + from + "</div><br>");

					sb1.append("<div>To : " + printemail + "</div><br>");

					sb1.append("<div>Hi,</div><br>");

					sb1.append("<div style=\"width:100%\"> Approved for below Arrival Report Details." + "</b></div><br><br>");//Second Levevl

					sb1.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
					sb1.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Arrival id</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">CR Fee</td>"+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Approved By</td>" 
							+ "</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

					sb1.append("<tbody style=\"background: #efeded;\">");
					String trTag1 = "";
					String sTrHtml1 = "<tr>";
					sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getArrivalId() + "</td>";
					sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortCode() + "</td>";
					sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortSeq() + "</td>";
					sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVesselName()+ "</td>";
					sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVoyageId() + "</td>";
					sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getCost() + "</td>";
					sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + approvedby + "</td>";

				
					sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
					sTrHtml1 += "</tr> ";
					trTag1 = trTag1 + sTrHtml1;

					sb1.append(trTag1);
					sb1.append("</tbody>");
					sb1.append("</table>");
					
                    // NEWLY ADDED BY SUNDAR FOR POPUP VALUES SHOW IN MAIL
					
					sb1.append("<div style=\"width:100%\"> Approved for below Arrival Report Details PopUp Values." + "</b></div><br><br>");

					sb1.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
					sb1.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							+ "<td style=\"padding: 10px;text-align: center;background-color: #42A5F5;\">Cost Types</td>" + "<td style=\"padding: 10px;text-align: center;background-color: #42A5F5;\">Estimate Amount</td>"
							+ "<td style=\"padding: 10px;text-align: center;background-color: #42A5F5;\">After Correction Amount</td>"
							+ "<td style=\"padding: 10px;text-align: center;background-color: #42A5F5;\">Balance</td>" + "</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>"
							+ "</tr></tbody>");
					
					sb1.append("<tbody style=\"background: #efeded;\">");
					String charter = "Charter Hire Cost";
					String bunkerFO = "Bunker Fo Cost";
					String bunkerGO = "Bunker Go Cost";
					String portCost = "Port Cost";
					Double charterHireCost = 0.0;
					Double charterHireCostCorrect = 0.0;
					Double charterHireCostBalance = 0.0;
					Double fuelOilCost = 0.0;
					Double fuelOilCostCrct = 0.0;
					Double fuelOilCostBalance = 0.0;
					Double gasOilCost = 0.0;
					Double gasOilCostCrct = 0.0;
					Double gasOilCostBalance = 0.0;
					Double bcAmount = 0.0;
					Double bcAmountCrct = 0.0;
					Double bcAmountBal = 0.0;
					
					Estimates charterHireCostList = new Estimates();
					Estimates bunkerFoCostList = new Estimates();
					Estimates bunkerGoCostList = new Estimates();
					List<EstimatesDtlBean> portCostList = new ArrayList();
					
					if (bean.getEstimatescharterHireCost() != null && !bean.getEstimatescharterHireCost().equals("")) {

						charterHireCostList = bean.getEstimatescharterHireCost();

						charterHireCost = charterHireCostList.getCharterHireCost();
						charterHireCostCorrect = charterHireCostList.getCharterHireCostcrt();
						charterHireCostBalance = charterHireCostList.getCharterHireCostbalance();

					}

					if (bean.getEstimatesbunkerFOCost() != null && !bean.getEstimatesbunkerFOCost().equals("")) {

						bunkerFoCostList = bean.getEstimatesbunkerFOCost();

						fuelOilCost = bunkerFoCostList.getFuelOilCost();
						fuelOilCostCrct = bunkerFoCostList.getFuelOilCostcrt();
						fuelOilCostBalance = bunkerFoCostList.getFuelOilCostbalance();

					}

					if (bean.getEstimatesbunkerGOCost() != null && !bean.getEstimatesbunkerGOCost().equals("")) {

						bunkerGoCostList = bean.getEstimatesbunkerGOCost();

						gasOilCost = bunkerFoCostList.getGasOilCost();
						gasOilCostCrct = bunkerFoCostList.getGasOilCostcrt();
						gasOilCostBalance = bunkerFoCostList.getGasOilCostbalance();

					}
					
					if(bean.getEstimates()!=null && !bean.getEstimates().equals("")) {
						
						if (bean.getEstimates().getPortCostList() != null && !bean.getEstimates().getPortCostList().equals("")) {

							portCostList = bean.getEstimates().getPortCostList();

							EstimatesDtlBean bcAmountGet = portCostList.get(0);
							
							bcAmount = bcAmountGet.getBcAmount();
							
							EstimatesDtlBean bcAmountCrctGet = portCostList.get(0);
							
							bcAmountCrct = bcAmountCrctGet.getBcAmountcrt();
							
							EstimatesDtlBean bcAmountBalGet = portCostList.get(0);
							
							bcAmountBal = bcAmountBalGet.getBcAmountbal();

						}
						
					}

					String trTag2 = "";
					String sTrHtml2 = "<tr>";
					
					sTrHtml2 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + charter + "</td>";
					sTrHtml2 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + charterHireCost + "</td>";
					sTrHtml2 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + charterHireCostCorrect + "</td>";
					sTrHtml2 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + charterHireCostBalance + "</td>";
					
					sTrHtml2 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
					sTrHtml2 += "</tr> ";
					trTag2 = trTag2 + sTrHtml2;
					
					
					String sTrHtml3 = "<tr>";

					sTrHtml3 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bunkerFO + "</td>";
					sTrHtml3 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + fuelOilCost + "</td>";
					sTrHtml3 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + fuelOilCostCrct + "</td>";
					sTrHtml3 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + fuelOilCostBalance + "</td>";
					
					sTrHtml3 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
					sTrHtml3 += "</tr> ";
					trTag2 = trTag2 + sTrHtml3;
					
					String sTrHtml4 = "<tr>";

					sTrHtml4 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bunkerGO + "</td>";
					sTrHtml4 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + gasOilCost + "</td>";
					sTrHtml4 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + gasOilCostCrct + "</td>";
					sTrHtml4 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + gasOilCostBalance + "</td>";
					
					sTrHtml4 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
					sTrHtml4 += "</tr> ";
					trTag2 = trTag2 + sTrHtml4;
					
					String sTrHtml5 = "<tr>";

					sTrHtml5 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + portCost + "</td>";
					sTrHtml5 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bcAmount + "</td>";
					sTrHtml5 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bcAmountCrct + "</td>";
					sTrHtml5 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bcAmountBal + "</td>";
					
					sTrHtml5 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
					sTrHtml5 += "</tr> ";
					trTag2 = trTag2 + sTrHtml5;

					sb1.append(trTag2);
					sb1.append("</tbody>");
					sb1.append("</table>");
					
					sb1.append("</body>");

					sb1.append("</table></body></html>");

					sb1.append("<br>");

					email.setBodyHtml(sb1.toString());
					try {

						MailUtility.sendMail(email, "");

					} catch (Exception e) {

					}	
					
				}
					
				}
				
				
				
			}else {
				
				vesselArrivalReportResultBean.setErrorMessage("Record is Pending");
				
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		
		return vesselArrivalReportResultBean;
		
	}
	
	public static String toString(Object[] a) {
	    if (a == null)
	        return "null";

	    int iMax = a.length - 1;
	    if (iMax == -1)
	        return "[]";

	    StringBuilder b = new StringBuilder();
	   // b.append('[');
	    for (int i = 0; ; i++) {
	        b.append(String.valueOf(a[i]).trim());
	        if (i == iMax)
	            return b.toString().trim();
	        b.append(",");
	    }
	}

	@Override
	public VesselArrivalReportResultBean approveestimatesCharterBunkerFoBunkerGoPortCost(Estimates estimates) {
		VesselArrivalReportResultBean vesselArrivalReportResultBean = new VesselArrivalReportResultBean();
		EstimatesResultBean resultBeanCharter = new EstimatesResultBean();
		EstimatesResultBean resultBeanBunkerFO = new EstimatesResultBean();
		EstimatesResultBean resultBeanBunkerGO = new EstimatesResultBean();
		EstimatesResultBean resultBeanPort = new EstimatesResultBean();
		try {
			resultBeanCharter = approveestimatesCharterHireCost(estimates);
			resultBeanBunkerFO = approveestimatesBunkerFOCost(estimates);
			resultBeanBunkerGO = approveestimatesBunkerGOCost(estimates);
			resultBeanPort = PortCostEstimatePass(estimates);
			vesselArrivalReportResultBean.setEstimatescharterHireCost(resultBeanCharter.getEstimates());
			vesselArrivalReportResultBean.setEstimatesbunkerFOCost(resultBeanBunkerFO.getEstimates());
			vesselArrivalReportResultBean.setEstimatesbunkerGOCost(resultBeanBunkerGO.getEstimates());
			vesselArrivalReportResultBean.setEstimates(resultBeanPort.getEstimates());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselArrivalReportResultBean;
	}

	@Override
	public VesselArrivalReportResultBean getchartSearch(VesselArrivalReportBean vesselPerf) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		List<VesselArrivalReportBean> searchList = new ArrayList<>();
		try {
			String whereCond = "";
			String groupby = "";
			String selectquery = "";
			String query = "";
			String xAxis = "";
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			if(vesselPerf.getOption()== null ||vesselPerf.getOption() == ""|| vesselPerf.getOption().equals("1")){
				
				if (vesselPerf.getFromDate() != null && vesselPerf.getFromDate() != "") {
					if (whereCond == "")
						whereCond += " where anchored >= to_date('" + vesselPerf.getFromDate() + "','dd/mm/yyyy') and berthed >= to_date('" + vesselPerf.getFromDate()
								+ "','dd/mm/yyyy') ";
					else
						whereCond += " and anchored >= to_date('" + vesselPerf.getFromDate() + "','dd/mm/yyyy') and berthed >= to_date('" + vesselPerf.getFromDate()
								+ "','dd/mm/yyyy') ";
				}
				
				if (vesselPerf.getToDate() != null && vesselPerf.getToDate() != "") {
					if (whereCond == "")
						whereCond += " where anchored <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy') and berthed <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy')";
					else
						whereCond += " and anchored <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy') and berthed <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy')"
								+ " AND get_week_no(vessel_sailed::date)||'-'||get_year_by_date(vessel_sailed::date) IS NOT NULL ";
					
					selectquery += "with a as (  SELECT get_year_by_date(vessel_sailed::date)||'-'|| get_week_no(vessel_sailed::date) weekAndYear, ";
					xAxis = "Year and Week";

				}
				
				 if (vesselPerf.getVesselCode() != null && vesselPerf.getVesselCode() != "") {
					if (whereCond == "")
						whereCond += " where va.vessel = '" + vesselPerf.getVesselCode() + "' and vd.vessel_name = '" + vesselPerf.getVesselCode() + "'";
					else
						whereCond += " and va.vessel = '" + vesselPerf.getVesselCode() + "' and vd.vessel_name = '" + vesselPerf.getVesselCode() + "'";
					if(selectquery !=""){
						selectquery="";
					}
					selectquery += "with a as (  SELECT va.voyage_id  weekAndYear, "; 
					if(xAxis !=""){
						xAxis="";
					}
					xAxis = "Voyage";
				} 
				 if (vesselPerf.getVoyageCode() != null && vesselPerf.getVoyageCode() != "") {
					if (whereCond == "")
						whereCond += " where vd.voyage_no = '" + vesselPerf.getVoyageCode() + "' ";
					else
						whereCond += " and vd.voyage_no = '" + vesselPerf.getVoyageCode() + "' ";
					if(selectquery !=""){
						selectquery="";
					}
					selectquery += "with a as (  SELECT va.port_sequence ||'-'|| va.to_port  weekAndYear, ";
					if(xAxis !=""){
						xAxis="";
					}
					xAxis = "Port";
				}  
				 
				if (vesselPerf.getPortCodeISO() != null && vesselPerf.getPortCodeISO() != "") {
					if (whereCond == "")
						whereCond += " where GET_PORT_ISO(va.to_port) = '" + vesselPerf.getPortCodeISO() + "' ";
					else
						whereCond += " and GET_PORT_ISO(va.to_port) = '" + vesselPerf.getPortCodeISO() + "' ";
				}
				if(vesselPerf.getService()!=null && !vesselPerf.getService().isEmpty()){
					if (whereCond == "")
						whereCond += " where (v.sector_id ) in (" + vesselPerf.getService() + ") ";
					else
						whereCond += " and (v.sector_id ) in (" + vesselPerf.getService() + ") ";
				}
				if(vesselPerf.getVesselOptr()!=null && !vesselPerf.getVesselOptr().isEmpty()){
					if (whereCond == "")
						whereCond += " where (v.vessel_optr ) = '" + vesselPerf.getVesselOptr() + "' ";
					else
						whereCond += " and (v.vessel_optr ) = '" + vesselPerf.getVesselOptr() + "' ";
				}
				
				
				//Is agent
				if(userDetails.isAgent()){ 
					if (vesselPerf.getPortCode() != null && vesselPerf.getPortCode() != "") {
						if (whereCond == "")
							whereCond += " where va.to_port = '" + vesselPerf.getPortCode() + "' ";
						else
							whereCond += " and va.to_port = '" + vesselPerf.getPortCode() + "' ";

					}else{
						whereCond += " and va.to_port in (" + userDetails.getUserPortStr() + ")"; 
					} 	 
				}else{
					if (vesselPerf.getPortCode() != null && vesselPerf.getPortCode() != "") {
						if (whereCond == "")
							whereCond += " where va.to_port = '" + vesselPerf.getPortCode() + "' ";
						else
							whereCond += " and va.to_port = '" + vesselPerf.getPortCode() + "' ";

					}
				}
				
			}else{
				
				if (vesselPerf.getFromDate() != null && vesselPerf.getFromDate() != "") {
					if (whereCond == "")
						whereCond += " where anchored >= to_date('" + vesselPerf.getFromDate() + "','dd/mm/yyyy') and berthed >= to_date('" + vesselPerf.getFromDate()
								+ "','dd/mm/yyyy') ";
					else
						whereCond += " and anchored >= to_date('" + vesselPerf.getFromDate() + "','dd/mm/yyyy') and berthed >= to_date('" + vesselPerf.getFromDate()
								+ "','dd/mm/yyyy') ";
				}
				
				if (vesselPerf.getToDate() != null && vesselPerf.getToDate() != "") {
					if (whereCond == "")
						whereCond += " where anchored <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy') and berthed <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy')";
					else
						whereCond += " and anchored <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy') and berthed <= to_date('" + vesselPerf.getToDate() + "','dd/mm/yyyy')"
								+ " AND get_week_no(vessel_sailed::date)||'-'||get_year_by_date(vessel_sailed::date) IS NOT NULL ";
					
					selectquery += "with a as (  SELECT va.voyage_id  weekAndYear, ";
					xAxis = "Year and Week_Voyage";

				}
				
				 if (vesselPerf.getVesselCode() != null && vesselPerf.getVesselCode() != "") {
					if (whereCond == "")
						whereCond += " where va.vessel = '" + vesselPerf.getVesselCode() + "' and vd.vessel_name = '" + vesselPerf.getVesselCode() + "'";
					else
						whereCond += " and va.vessel = '" + vesselPerf.getVesselCode() + "' and vd.vessel_name = '" + vesselPerf.getVesselCode() + "'";
					if(selectquery !=""){
						selectquery="";
					}
					selectquery += "with a as (  SELECT va.voyage_id  weekAndYear, "; 
					if(xAxis !=""){
						xAxis="";
					}
					xAxis = "Voyage";
				} 
				 if (vesselPerf.getVoyageCode() != null && vesselPerf.getVoyageCode() != "") {
					if (whereCond == "")
						whereCond += " where vd.voyage_no = '" + vesselPerf.getVoyageCode() + "' ";
					else
						whereCond += " and vd.voyage_no = '" + vesselPerf.getVoyageCode() + "' ";
					if(selectquery !=""){
						selectquery="";
					}
					selectquery += "with a as (  SELECT va.port_sequence ||'-'|| va.to_port  weekAndYear, ";
					if(xAxis !=""){
						xAxis="";
					}
					xAxis = "Port";
				}  
				 
				if (vesselPerf.getPortCodeISO() != null && vesselPerf.getPortCodeISO() != "") {
					if (whereCond == "")
						whereCond += " where GET_PORT_ISO(va.to_port) = '" + vesselPerf.getPortCodeISO() + "' ";
					else
						whereCond += " and GET_PORT_ISO(va.to_port) = '" + vesselPerf.getPortCodeISO() + "' ";
				}
				if(vesselPerf.getService()!=null && !vesselPerf.getService().isEmpty()){
					if (whereCond == "")
						whereCond += " where (v.sector_id ) in (" + vesselPerf.getService() + ") ";
					else
						whereCond += " and (v.sector_id ) in (" + vesselPerf.getService() + ") ";
				}
				if(vesselPerf.getVesselOptr()!=null && !vesselPerf.getVesselOptr().isEmpty()){
					if (whereCond == "")
						whereCond += " where (v.vessel_optr ) = '" + vesselPerf.getVesselOptr() + "' ";
					else
						whereCond += " and (v.vessel_optr ) = '" + vesselPerf.getVesselOptr() + "' ";
				}
				
				
				//Is agent
				if(userDetails.isAgent()){ 
					if (vesselPerf.getPortCode() != null && vesselPerf.getPortCode() != "") {
						if (whereCond == "")
							whereCond += " where va.to_port = '" + vesselPerf.getPortCode() + "' ";
						else
							whereCond += " and va.to_port = '" + vesselPerf.getPortCode() + "' ";

					}else{
						whereCond += " and va.to_port in (" + userDetails.getUserPortStr() + ")"; 
					} 	 
				}else{
					if (vesselPerf.getPortCode() != null && vesselPerf.getPortCode() != "") {
						if (whereCond == "")
							whereCond += " where va.to_port = '" + vesselPerf.getPortCode() + "' ";
						else
							whereCond += " and va.to_port = '" + vesselPerf.getPortCode() + "' ";

					}
				}
				
			}

			
			
			 
			 // Service-wise x-axis (radio option 3). Set last so an explicit radio choice wins
			 // over the vessel/voyage overrides above.
			 if (vesselPerf.getOption() != null && vesselPerf.getOption().equals("3")) {
				 selectquery = "with a as (  SELECT v.sector_id  weekAndYear, ";
				 xAxis = "Year and Week_Service";
			 }

			 whereCond += "GROUP BY v.sector_id,vessel_sailed,va.voyage_id,va.port_sequence,va.to_port, completed_discharge,completed_loading,commenced_discharge,commenced_loading,berthed, va.pilot_on_board, vessel_arrived_harbour, t.loadtotal20,t.loadtotal40, t.dischargetotal20,t.dischargetotal40,t.totalmoves,bosp_dt, "
			 		+ " total20moves,total40moves,loadtonnage,disctonnage,totaltonnage,totalladen,totalmty,loadmty20,loadmty40,loadladen20,loadladen40,dismty20,dismty40,disladen20,disladen40,t.loadslotloss, t.discslotloss, vd.tugs_for_sailing, mtd.mandtugsused, mtd.bowthrustused, va.no_of_tugs, mta.mandtugsused, mta.bowthrustused  "
					 + " ),b as ( "
					 + " select weekandyear, voyagecode,vessel_sailed, (idleBerth)::numeric(18,2) idleBerth, "
					 + "  (idlePostTime)::numeric(18,2) idlePostTime, "
					 + "  (idleUnBerth)::numeric(18,2) idleUnBerth, "
					 + "  (berthingDelay)::numeric(18,2) berthingDelay, "
					 + "  (opshrs)::numeric(18,2) opshrs, "
					 + "  (crans)::numeric(18,0) crans, "
					 + "  (berthProd)::numeric(18,2) berthProd, "
					 + "  (loadtotal20)::numeric(18,0) loadtotal20, "
					 + "  (loadtotal40)::numeric(18,0) loadtotal40, "
					 + "  (dischargetotal20)::numeric(18,0) dischargetotal20, "
					 + "  (dischargetotal40)::numeric(18,0) dischargetotal40, "
					 + "  (totalmoves)::numeric(18,0)totalmoves, "
					 + "  (totLoad)::numeric(18,0) totLoad, "
					 + "   (totDischarge)::numeric(18,0) totDischarge, "
					 + "(loadTeus)::numeric(18,0) loadTeus,"
					 + "(dischargeTeus)::numeric(18,0) dischargeTeus,"
					 + "(totalTeus)::numeric(18,0) totalTeus,"
					 + "loadtonnage,"
					 + "disctonnage,totaltonnage,"
					 + " (portStay)::numeric(18,2) portStay, (berthStay)::numeric(18,2) berthStay,"
					 + " (totalmoves/opshrs)::integer  as bmph, "
					 + " case when ( crans=0 or opshrs=0) then 0 else   ((totalmoves/opshrs)/crans)::numeric(18,2) end as cmph,(totalladen)::numeric(18,2)  totalladen, "
					 + "(totalmty)::numeric(18,2) totalmty, "
					 + "(loadmty20)::numeric(18,2) loadmty20, "
					 + "(loadmty40)::numeric(18,2) loadmty40, "
					 + "(loadladen20)::numeric(18,2) loadladen20, "
					 + "(loadladen40)::numeric(18,2) loadladen40, "
					 + "(dismty20)::numeric(18,2) dismty20, "
					 + "(dismty40)::numeric(18,2) dismty40, "
					 + "(disladen20)::numeric(18,2) disladen20, "
					 + "(disladen40)::numeric(18,2)disladen40 "
					 + " , arrtugsused, arrmandtugused, arrbowthrusters, deptugsused, depmandtugused, depbowthrusters "
					 + " from a) "
					 + " select weekandyear, "
					 + "string_agg(voyagecode||'~'||idleBerth,',') voyageidleBerth, "
					 + "string_agg(voyagecode||'~'||idleUnBerth,',') voyageidleUnBerth, "
					 + "string_agg(voyagecode||'~'||idlePostTime,',') voyageidlePostTime, "
					 + "string_agg(voyagecode||'~'||berthingDelay,',') voyageberthingDelay, "
					 + "string_agg(voyagecode||'~'||opshrs,',') voyageopshrs, "
					 + "string_agg(voyagecode||'~'||berthProd,',') voyageberthProd, "
					 + "string_agg(voyagecode||'~'||arrtugsused,',') voyagearrtugused, "
					 + "string_agg(voyagecode||'~'||arrmandtugused,',') voyagearrmandtugused, "
					 + "string_agg(voyagecode||'~'||arrbowthrusters,',') voyagearrbowthrusters, "
					 + "string_agg(voyagecode||'~'||deptugsused,',') voyagedeptugused, "
					 + "string_agg(voyagecode||'~'||depmandtugused,',') voyagedepmandtugused, "
					 + "string_agg(voyagecode||'~'||depbowthrusters,',') voyagedepbowthrusters, "
					 + "string_agg(voyagecode||'~'||loadtotal20,',') voyageloadtotal20, "
					 + "string_agg(voyagecode||'~'||loadtotal40,',') voyageloadtotal40, "
					 + "string_agg(voyagecode||'~'||dischargetotal20,',') voyagedischargetotal20, "
					 + "string_agg(voyagecode||'~'||dischargetotal40,',') voyagedischargetotal40, "
					 + "string_agg(voyagecode||'~'||totalMoves,',') voyagetotalMoves, "
					 + "string_agg(voyagecode||'~'||totLoad,',') voyageidtotLoad, "
					 + "string_agg(voyagecode||'~'||totDischarge,',') voyagetotDischarge, "
					 + "string_agg(voyagecode||'~'||loadteus,',') voyageloadT, "
					 + "string_agg(voyagecode||'~'||dischargeteus,',') voyagediscT, "
					 + "string_agg(voyagecode||'~'||totalteus,',') voyagetotalT, "
 					 + "string_agg(voyagecode||'~'||(bmph)::numeric(18,2),',') voyagebmph, "
					 + "string_agg(voyagecode||'~'||cmph,',') voyagecmph, "
  					 + "string_agg(voyagecode||'~'||portStay,',') voyageportStay, "
					 + "string_agg(voyagecode||'~'||berthStay,',') voyageberthStay, "
					 + "string_agg(voyagecode||'~'||loadtonnage,',') voyageloadtonnage, "
					 + "string_agg(voyagecode||'~'||disctonnage,',') voyagedisctonnage, "
					 + "string_agg(voyagecode||'~'||totaltonnage,',') voyagetotaltonnage, "
					 + "string_agg(voyagecode||'~'||totalladen,',') voyagetotalladen,"
					 + "string_agg(voyagecode||'~'||totalmty,',') voyagetotalmty, "
					 + "string_agg(voyagecode||'~'||loadmty20,',') voyageloadmty20, "
					 + "string_agg(voyagecode||'~'||loadmty40,',') voyageloadmty40, "
					 + "string_agg(voyagecode||'~'||loadladen20,',') voyageloadladen20, "
					 + "string_agg(voyagecode||'~'||loadladen40,',') voyageloadladen40, "
					 + "string_agg(voyagecode||'~'||dismty20,',') voyagedismty20, "
					 + "string_agg(voyagecode||'~'||dismty40,',') voyagedismty40, "
					 + "string_agg(voyagecode||'~'||disladen20,',') voyagedisladen20, "
					 + "string_agg(voyagecode||'~'||disladen40,',') voyagedisladen40, "
					 + "GREATEST(sum(idleBerth)::numeric(18,2),0) idleBerth, "
					 + "GREATEST(sum(idlePostTime)::numeric(18,2),0) idlePostTime, "
					 + "GREATEST(sum(idleUnBerth)::numeric(18,2),0) idleUnBerth, "
					 + "GREATEST(sum(berthingDelay)::numeric(18,2),0) berthingDelay, "
					 + "GREATEST(avg(opshrs)::numeric(18,2),0) opshrs, "
					 + "GREATEST(avg(crans)::numeric(18,0),0) crans, "
					 + "GREATEST(avg(berthProd)::numeric(18,2),0) berthProd, "
					 + "GREATEST(sum(arrtugsused)::numeric(18,2),0) arrtugused, "
					 + "GREATEST(sum(arrmandtugused)::numeric(18,2),0) arrmandtugused, "
					 + "GREATEST(sum(arrbowthrusters)::numeric(18,2),0) arrbowthrusters, "
					 + "GREATEST(sum(deptugsused)::numeric(18,2),0) deptugused, "
					 + "GREATEST(sum(depmandtugused)::numeric(18,2),0) depmandtugused, "
					 + "GREATEST(sum(depbowthrusters)::numeric(18,2),0) depbowthrusters, "
					 + "GREATEST(sum(loadtotal20)::numeric(18,0),0) loadtotal20, "
					 + "GREATEST(sum(loadtotal40)::numeric(18,0),0) dischargetotal20, "
					 + "GREATEST(sum(dischargetotal40)::numeric(18,0),0) dischargetotal40, "
					 + "GREATEST(sum(totalmoves)::numeric(18,0),0) totalmoves, "
					 + "GREATEST(sum(totLoad)::numeric(18,0),0) totLoad, "
					 + "GREATEST(sum(totDischarge)::numeric(18,0),0) totDischarge, "
					 + "GREATEST(sum(loadteus),0) loadteus, "
					 + "GREATEST(sum(dischargeteus),0) dischargeteus, "
					 + "GREATEST(sum(totalteus),0) totalteus, "
					 + "GREATEST(sum(loadtonnage),0) loadtonnage, "
					 + "GREATEST(sum(disctonnage),0) disctonnage, "
					 + "GREATEST(sum(totaltonnage),0) totaltonnage, "
					 + "GREATEST(avg(bmph)::numeric(18,2),0)  as bmph, "
					 + "GREATEST(avg(cmph)::numeric(18,2),0) as cmph, "
					 + "GREATEST(sum(portStay)::numeric(18,2),0) portStay, "
					 + "GREATEST(sum(berthStay)::numeric(18,2),0) berthStay, "
					 + "GREATEST(sum(totalladen)::numeric(18,2),0) totalladen, "
					 + "GREATEST(sum(totalmty)::numeric(18,2),0) totalmty, "
					 + "GREATEST(sum(loadmty20)::numeric(18,2),0) loadmty20, "
					 + "GREATEST(sum(loadmty40)::numeric(18,2),0) loadmty40, "
					 + "GREATEST(sum(loadladen20)::numeric(18,2),0) loadladen20, "
					 + "GREATEST(sum(loadladen40)::numeric(18,2),0) loadladen40, "
					 + "GREATEST(sum(dismty20)::numeric(18,2),0) dismty20, "
					 + "GREATEST(sum(dismty40)::numeric(18,2),0) dismty40, "
					 + "GREATEST(sum(disladen20)::numeric(18,2),0) disladen20, "
					 + "GREATEST(sum(disladen40)::numeric(18,2),0) disladen40, "
					 + "GREATEST(avg(idleBerth)::numeric(18,2),0) avgidleBerth, "
					 + "GREATEST(avg(idlePostTime)::numeric(18,2),0) avgidlePostTime, "
					 + "GREATEST(avg(idleUnBerth)::numeric(18,2),0) avgidleUnBerth, "
					 + "GREATEST(avg(berthingDelay)::numeric(18,2),0) avgberthingDelay, "
					 + "GREATEST(avg(loadtotal20)::numeric(18,0),0) avgloadtotal20, "
					 + "GREATEST(avg(loadtotal40)::numeric(18,0),0) avgloadtotal40, "
					 + "GREATEST(avg(dischargetotal20)::numeric(18,0),0) avgdischargetotal20, "
					 + "GREATEST(avg(dischargetotal40)::numeric(18,0),0) avgdischargetotal40, "
					 + "GREATEST(avg(totalmoves)::numeric(18,0),0) avgtotalmoves, "
					 + "GREATEST(avg(totLoad)::numeric(18,0),0) avgtotLoad, "
					 + "GREATEST(avg(totDischarge)::numeric(18,0),0) avgtotDischarge, "
					 + "GREATEST(avg(loadteus),0) avgloadteus, "
					 + "GREATEST(avg(dischargeteus),0) avgdischargeteus, "
					 + "GREATEST(avg(totalteus),0) avgtotalteus, "
					 + "GREATEST(avg(loadtonnage)::numeric(18,2),0) avgloadtonnage , "
					 + "GREATEST(avg(disctonnage)::numeric(18,2),0) avgdisctonnage, "
					 + "GREATEST(avg(totaltonnage)::numeric(18,2),0) avgtotaltonnage, "
					 + "GREATEST(avg(portStay)::numeric(18,2),0) avgportStay, "
					 + "GREATEST(avg(berthStay)::numeric(18,2),0) avgberthStay,"
					 + "GREATEST(avg(totalladen)::numeric(18,2),0) avgtotalladen,"
					 + "GREATEST(avg(totalmty)::numeric(18,2),0) avgtotalmty, "
					 + "GREATEST(avg(loadmty20)::numeric(18,2),0) avgloadmty20, "
					 + "GREATEST(avg(loadmty40)::numeric(18,2),0) avgloadmty40, "
					 + "GREATEST(avg(loadladen20)::numeric(18,2),0) avgloadladen20, "
					 + "GREATEST(avg(loadladen40)::numeric(18,2),0) avgloadladen40, "
					 + "GREATEST(avg(dismty20)::numeric(18,2),0) avgdismty20, "
					 + "GREATEST(avg(dismty40)::numeric(18,2),0) avgdismty40, "
					 + "GREATEST(avg(disladen20)::numeric(18,2),0) avgdisladen20, "
					 + "GREATEST(avg(disladen40)::numeric(18,2),0) avgdisladen40 "
					 + "from b group by b.weekandyear order by max(vessel_sailed) asc";
			
			query += selectquery + VesselArrivalReportQueryUtil.GET_LIST_BY_CHART_SEARCH + whereCond;
			System.out.println(query);
			searchList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));
			resultBean.setSearchChartList(searchList);
			resultBean.setMessage("success");
			resultBean.setxAxisText(xAxis);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public VesselArrivalReportResultBean vesselListByPort(String port) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		List<SelectivityBean> vesselList = new ArrayList<>();
		try { 
  				vesselList = jdbcTemplate.query(VesselArrivalReportQueryUtil.getActiveVesselByport(port), new BeanPropertyRowMapper<>(SelectivityBean.class));
		 
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public VesselArrivalReportResultBean getCompiledChartSearch(VesselArrivalReportBean vesselPerf) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		List<VesselArrivalReportBean> searchList = new ArrayList<>();
		try {
			String whereCond = "";
			String groupby = "";
			String selectquery = "";
			String query = "";
			String xAxis = "";
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			 
			if(vesselPerf.getConsolidateOption() == null ||vesselPerf.getConsolidateOption() == ""|| vesselPerf.getConsolidateOption().equals("1")){
				
				if (vesselPerf.getFromDate() != null && vesselPerf.getFromDate() != "" && vesselPerf.getToDate() != null && vesselPerf.getToDate() != "") {
					selectquery += "select get_year_by_date(vesselUnBerth::date)||'-'||get_week_no(vesselUnBerth::date) weekAndYear  , ";

					xAxis = "Year and Week";
				}
				
				 if (vesselPerf.getVesselCode() != null && vesselPerf.getVesselCode() != "") {
					if (whereCond == "")
						whereCond += " where vsl = '" + vesselPerf.getVesselCode() + "' and vslName = '" + vesselPerf.getVesselCode() + "'";
					else
						whereCond += " and vsl = '" + vesselPerf.getVesselCode() + "' and vslName = '" + vesselPerf.getVesselCode() + "'";
					if(selectquery !=""){
						selectquery="";
					}
					selectquery += "SELECT voyageCode  weekAndYear, "; 
					if(xAxis !=""){
						xAxis="";
					}
					xAxis = "Voyage";
				} 
				 if (vesselPerf.getVoyageCode() != null && vesselPerf.getVoyageCode() != "") {
					if (whereCond == "")
						whereCond += " where voyageNo = '" + vesselPerf.getVoyageCode() + "' ";
					else
						whereCond += " and voyageNo = '" + vesselPerf.getVoyageCode() + "' ";
					if(selectquery !=""){
						selectquery="";
					}
					selectquery += "SELECT portisocode  weekAndYear, ";
					if(xAxis !=""){
						xAxis="";
					}
					xAxis = "Port";
				}  
				 
				if (vesselPerf.getPortCodeISO() != null && vesselPerf.getPortCodeISO() != "") {
					if (whereCond == "")
						whereCond += " where portisocode = '" + vesselPerf.getPortCodeISO() + "' ";
					else
						whereCond += " and portisocode = '" + vesselPerf.getPortCodeISO() + "' ";
				}
				if(vesselPerf.getService()!=null && !vesselPerf.getService().isEmpty()){
					if (whereCond == "")
						whereCond += " where (service) in (" + vesselPerf.getService() + ") ";
					else
						whereCond += " and (service) in (" + vesselPerf.getService() + ") ";
				}
				if(vesselPerf.getVesselOptr()!=null && !vesselPerf.getVesselOptr().isEmpty()){
					if (whereCond == "")
						whereCond += " where (vesselOptr) = '" + vesselPerf.getVesselOptr() + "' ";
					else
						whereCond += " and (vesselOptr) = '" + vesselPerf.getVesselOptr() + "' ";
				}
				 
				//Is agent
				if(userDetails.isAgent()){ 
					if (vesselPerf.getPortCode() != null && vesselPerf.getPortCode() != "") {
						if (whereCond == "")
							whereCond += " where portisocode = GET_PORT_ISO('" + vesselPerf.getPortCode() + "') ";
						else
							whereCond += " and portisocode = GET_PORT_ISO('" + vesselPerf.getPortCode() + "' )";

					}else{
						if (whereCond == "")
							whereCond += " where portisocode in ( select get_port_iso(port_code) from port_master pm where pm.port_code in(" + userDetails.getUserPortStr() + "))"; 
						else
							whereCond += " and portisocode in ( select get_port_iso(port_code) from port_master pm where pm.port_code in(" + userDetails.getUserPortStr() + "))"; 
	 				} 	 
				}else{
					if (vesselPerf.getPortCode() != null && vesselPerf.getPortCode() != "") {
						if (whereCond == "")
							whereCond += " where portisocode = GET_PORT_ISO('" + vesselPerf.getPortCode() + "') ";
						else
							whereCond += " and portisocode = GET_PORT_ISO('" + vesselPerf.getPortCode() + "' )";

					}
				}
				
			}else{
				
				if (vesselPerf.getFromDate() != null && vesselPerf.getFromDate() != "" && vesselPerf.getToDate() != null && vesselPerf.getToDate() != "") {
					selectquery += "SELECT voyageCode  weekAndYear, ";

					xAxis = "Year and Week_Voyage";
				}
				
				 if (vesselPerf.getVesselCode() != null && vesselPerf.getVesselCode() != "") {
					if (whereCond == "")
						whereCond += " where vsl = '" + vesselPerf.getVesselCode() + "' and vslName = '" + vesselPerf.getVesselCode() + "'";
					else
						whereCond += " and vsl = '" + vesselPerf.getVesselCode() + "' and vslName = '" + vesselPerf.getVesselCode() + "'";
					if(selectquery !=""){
						selectquery="";
					}
					selectquery += "SELECT voyageCode  weekAndYear, "; 
					if(xAxis !=""){
						xAxis="";
					}
					xAxis = "Voyage";
				} 
				 if (vesselPerf.getVoyageCode() != null && vesselPerf.getVoyageCode() != "") {
					if (whereCond == "")
						whereCond += " where voyageNo = '" + vesselPerf.getVoyageCode() + "' ";
					else
						whereCond += " and voyageNo = '" + vesselPerf.getVoyageCode() + "' ";
					if(selectquery !=""){
						selectquery="";
					}
					selectquery += "SELECT portisocode  weekAndYear, ";
					if(xAxis !=""){
						xAxis="";
					}
					xAxis = "Port";
				}  
				 
				if (vesselPerf.getPortCodeISO() != null && vesselPerf.getPortCodeISO() != "") {
					if (whereCond == "")
						whereCond += " where portisocode = '" + vesselPerf.getPortCodeISO() + "' ";
					else
						whereCond += " and portisocode = '" + vesselPerf.getPortCodeISO() + "' ";
				}
				if(vesselPerf.getService()!=null && !vesselPerf.getService().isEmpty()){
					if (whereCond == "")
						whereCond += " where (service) in (" + vesselPerf.getService() + ") ";
					else
						whereCond += " and (service) in (" + vesselPerf.getService() + ") ";
				}
				if(vesselPerf.getVesselOptr()!=null && !vesselPerf.getVesselOptr().isEmpty()){
					if (whereCond == "")
						whereCond += " where (vesselOptr) = '" + vesselPerf.getVesselOptr() + "' ";
					else
						whereCond += " and (vesselOptr) = '" + vesselPerf.getVesselOptr() + "' ";
				}
				 
				//Is agent
				if(userDetails.isAgent()){ 
					if (vesselPerf.getPortCode() != null && vesselPerf.getPortCode() != "") {
						if (whereCond == "")
							whereCond += " where portisocode = GET_PORT_ISO('" + vesselPerf.getPortCode() + "') ";
						else
							whereCond += " and portisocode = GET_PORT_ISO('" + vesselPerf.getPortCode() + "' )";

					}else{
						if (whereCond == "")
							whereCond += " where portisocode in ( select get_port_iso(port_code) from port_master pm where pm.port_code in(" + userDetails.getUserPortStr() + "))"; 
						else
							whereCond += " and portisocode in ( select get_port_iso(port_code) from port_master pm where pm.port_code in(" + userDetails.getUserPortStr() + "))"; 
	 				} 	 
				}else{
					if (vesselPerf.getPortCode() != null && vesselPerf.getPortCode() != "") {
						if (whereCond == "")
							whereCond += " where portisocode = GET_PORT_ISO('" + vesselPerf.getPortCode() + "') ";
						else
							whereCond += " and portisocode = GET_PORT_ISO('" + vesselPerf.getPortCode() + "' )";

					}
				}
				
			}
			
			
			// Service-wise x-axis (radio option 3). Set last so an explicit radio choice wins
			// over the vessel/voyage overrides above.
			if (vesselPerf.getConsolidateOption() != null && vesselPerf.getConsolidateOption().equals("3")) {
				selectquery = "SELECT service  weekAndYear, ";
				xAxis = "Year and Week_Service";
			}

			whereCond += " group by weekAndYear order by max(vesselUnBerth) asc";
			
			query += selectquery + VesselArrivalReportQueryUtil.GET_COMPILED_CHART_SEARCH + whereCond;
			System.out.println(query);
			jdbcTemplate.execute(" set datestyle to DMY");
			searchList = jdbcTemplate.query(query,new Object[]{vesselPerf.getFromDate(),vesselPerf.getToDate(),vesselPerf.getPortCode(),vesselPerf.getVesselCode(),vesselPerf.getVoyageCode(),vesselPerf.getPortCodeISO()}, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));
			resultBean.setSearchChartList(searchList);
			resultBean.setMessage("success");
			resultBean.setxAxisText(xAxis);
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public VesselArrivalReportResultBean getWorstPerformerChart(VesselArrivalReportBean vesselPerf) {
		VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
		List<VesselArrivalReportBean> searchList1 = new ArrayList<>();
		List<VesselArrivalReportBean> searchList = new ArrayList<>();
		try {
			String service = "";
			String whereCond = "";
			if(vesselPerf.getService() == null ||vesselPerf.getService().isEmpty()) {
				service = "";
			}else {
				service = vesselPerf.getService();
			}
			String query = "select * from get_worstperformer_details_new('" + vesselPerf.getFromDate() + "','" + vesselPerf.getToDate() + "','" + service + "')";
			String query1 = "select * from get_worstperformer_drilldown('" + vesselPerf.getFromDate() + "','" + vesselPerf.getToDate() + "','" + service + "')";

			 searchList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));
			 searchList1 = jdbcTemplate.query(query1, new BeanPropertyRowMapper<>(VesselArrivalReportBean.class));

			
 			System.out.println(query);
 			System.out.println(query1);
 			List<VesselArrivalReportBean> modifiedSearchList = new ArrayList<>();

			for (VesselArrivalReportBean bean : searchList) {
				VesselArrivalReportBean result = new VesselArrivalReportBean();
 			    DecimalFormat numberFormat = new DecimalFormat("#.0"); 
 			    
				result.setPortCode(bean.getPortCode()); 
				result.setBerthingDelay1(Double.valueOf(numberFormat.format(bean.getBerthingDelay1()))); 
				result.setBerthStay(Double.valueOf(numberFormat.format(bean.getBerthStay())));
				result.setPortStay(Double.valueOf(numberFormat.format(bean.getPortStay()))); 
				result.setIdlePostTime(Double.valueOf(numberFormat.format(bean.getIdlePostTime()))); 
				result.setBerthProd(Double.valueOf(numberFormat.format(bean.getBerthProd())));
				result.setIdleBerth(Double.valueOf(numberFormat.format(bean.getIdleBerth())));
				result.setTotalTeus(bean.getTotalTeus());
				modifiedSearchList.add(result); 
			}
			resultBean.setSearchList(modifiedSearchList);
			
			List<VesselArrivalReportBean> modifiedSearchList1 = new ArrayList<>();
			for (VesselArrivalReportBean bean1 : searchList1) {
				VesselArrivalReportBean result1 = new VesselArrivalReportBean();
 			    DecimalFormat numberFormat = new DecimalFormat("#.0"); 
 			    
 			     result1.setPortCode(bean1.getPortCode()); 
 		  	     result1.setVoyageCode(bean1.getVoyageCode()); 
 		    	 result1.setBerthingDelay1(Double.valueOf(numberFormat.format(bean1.getBerthingDelay1()))); 
 			     result1.setBerthStay(Double.valueOf(numberFormat.format(bean1.getBerthStay())));
 			     result1.setPortStay(Double.valueOf(numberFormat.format(bean1.getPortStay()))); 
 			     result1.setIdlePostTime(Double.valueOf(numberFormat.format(bean1.getIdlePostTime()))); 
 			     result1.setBerthProd(Double.valueOf(numberFormat.format(bean1.getBerthProd())));
 			     result1.setIdleBerth(Double.valueOf(numberFormat.format(bean1.getIdleBerth())));
  			     result1.setTotalTeus(bean1.getTotalTeus());
  			     result1.setAnchored(bean1.getAnchored());
 			    modifiedSearchList1.add(result1);
			}
			resultBean.setSearchListdata(modifiedSearchList1);

			resultBean.setMessage("success");
			
			try {
				
				auditLogDao.auditLogForInsertList("", "F3749", "", "Search");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public VesselArrivalReportResultBean voyageListbyTimeframe(String vesselCode, String fromDate, String toDate) {
	    VesselArrivalReportResultBean resultBean = new VesselArrivalReportResultBean();
	    List<SelectivityBean> voyageList = new ArrayList<>();
	    String query = "SELECT DISTINCT vo.voyage_id AS id, vo.voyage_id AS text " +
	                   " from voyage vo, voyage_port vp where vo.voyage_id = vp.voyage_id " + 
	                   "and vessel_id = ? ";

	    try {
	        if (fromDate != null && !fromDate.isEmpty() && toDate != null && !toDate.isEmpty()) {
	            query += "AND vo.sch_start_date BETWEEN to_date(?,'dd/mm/yyyy') AND to_date(?,'dd/mm/yyyy') " +
	                     "AND vo.sch_end_date BETWEEN to_date(?,'dd/mm/yyyy') AND to_date(?,'dd/mm/yyyy') ";
	            voyageList = jdbcTemplate.query(query+ " order by vo.voyage_id asc",new Object[] {vesselCode, fromDate, toDate, fromDate, toDate},
	            		new BeanPropertyRowMapper<>(SelectivityBean.class));
	        } else {
	            voyageList = jdbcTemplate.query(query+ " order by vo.voyage_id asc",new Object[] {vesselCode}, 
	            		new BeanPropertyRowMapper<>(SelectivityBean.class));
	        }
	        System.out.println(query);
	        resultBean.setVoyageList(voyageList);
	        resultBean.setMessage("success");
	    } catch (Exception e) {
	        e.printStackTrace();
	        resultBean.setMessage("failure");
	    }
	    return resultBean;
	}

	@Override
	public String checkOnHire(String voyageId) {
		// TODO Auto-generated method stub
		String ohiredt ="";
		try {
		List<Map<String,Object>> harbourHireId = jdbcTemplate.queryForList (VesselArrivalReportQueryUtil.HARBOUR_ONHIRED, new Object[] { voyageId });
		
		for(Map harbourHire : harbourHireId) {
			
			ohiredt = harbourHire.get("onhiredt").toString();
		}	
		} catch(Exception e) {
			e.printStackTrace();
		}
		return ohiredt;
	}

	@Override
	public boolean isPreviousVoyageCompleted(String currentVoyageId) {

	    String prevVoyageQuery =
	            "SELECT pre_voyage " +
	            "FROM voyage " +
	            "WHERE voyage_id = ?";

	    String previousVoyageId = jdbcTemplate.queryForObject(
	            prevVoyageQuery,
	            String.class,
	            currentVoyageId);

	    if (previousVoyageId == null ||
	        previousVoyageId.trim().isEmpty()) {

	        return true;
	    }

	    String lastPortQuery =
	            "SELECT from_port_id, port_sequence " +
	            "FROM voyage_port " +
	            "WHERE voyage_id = ? " +
	            "AND COALESCE(is_next_voyage, 'N') <> 'Y' " +
	            "ORDER BY port_sequence DESC " +
	            "LIMIT 1";

	    Map<String, Object> portData =
	            jdbcTemplate.queryForMap(
	                    lastPortQuery,
	                    previousVoyageId);

	    String lastPortId =
	            (String) portData.get("from_port_id");

	    Integer lastPortSequence =
	            ((Number) portData.get("port_sequence")).intValue();

	    String departureCheckQuery =
	            "SELECT COUNT(*) " +  "FROM vessel_departure_hdr " + "WHERE voyage_no = ? " +
	            "AND port_id = ? " + "AND TRIM(port_sequence) = ?";

	    Integer count = jdbcTemplate.queryForObject(
	            departureCheckQuery,
	            Integer.class,
	            previousVoyageId,
	            lastPortId,
	            String.valueOf(lastPortSequence));

	    return count != null && count > 0;
	}
	
	public String getPreviousVoyage(String currentVoyageId) {

	    String query =
	            "SELECT pre_voyage " +
	            "FROM voyage " +
	            "WHERE voyage_id = ?";

	    return jdbcTemplate.queryForObject(
	            query,
	            String.class,
	            currentVoyageId);
	}
}
