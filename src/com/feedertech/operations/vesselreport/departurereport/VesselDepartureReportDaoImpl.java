package com.feedertech.operations.vesselreport.departurereport;

import java.io.File;
import java.io.IOException;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.sql.DataSource;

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
import com.feedertech.operations.vesselreport.arrivalreport.VesselArrivalReportQueryUtil;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageQueryUtil;

@Repository
@Transactional
public class VesselDepartureReportDaoImpl implements IVesselDepartureReportDao {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselDepartureReportDaoImpl.class);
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
	DataSource dataSource;

	@Autowired
	AgencyTariffDetailDAO agencyTariffDetailDAO;
	
	@Autowired
	GeneralInvoiceService objGeneralInvoiceService;

	// Used when departure.delay.alert.threshold.hours is absent or not a number.
	private static final int DEFAULT_DEPARTURE_DELAY_THRESHOLD_HOURS = 24;


	@Override
	public VesselDepartureReportResultBean getVesselList() {
		VesselDepartureReportResultBean resultBean = new VesselDepartureReportResultBean();
		List<SelectivityBean> vesselList = new ArrayList<>();
		try {
			vesselList = jdbcTemplate.query(VesselDepartureReportQueryUtil.SELECT_ACTIVE_VESSELS, new BeanPropertyRowMapper<>(SelectivityBean.class));
			resultBean.setVesselList(vesselList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public VesselDepartureReportResultBean getVoyageList(String vesselCode) {
		VesselDepartureReportResultBean resultBean = new VesselDepartureReportResultBean();
		List<SelectivityBean> voyageList = new ArrayList<>();
		try {
			voyageList = jdbcTemplate.query(VesselDepartureReportQueryUtil.SELECT_VOYAGE_BY_VESSEL_ID, new BeanPropertyRowMapper<>(SelectivityBean.class), vesselCode);
			resultBean.setVoyageList(voyageList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public VesselDepartureReportResultBean getPortList(String voyageId, boolean isAgent, String portCodes) {
		VesselDepartureReportResultBean resultBean = new VesselDepartureReportResultBean();
		List<SelectivityBean> portList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			if (isAgent == false) {
				if (portCodes != null && !portCodes.isEmpty()&& !portCodes.equals("''")) {
					if(userDetails.getCompanyCode().matches("C0028")){
						String query = "";
						if (userDetails.getUserId().equalsIgnoreCase("E685") || userDetails.getUserId().equalsIgnoreCase("E753") || userDetails.getUserId().equalsIgnoreCase("E743") 
								|| userDetails.getUserId().equalsIgnoreCase("E751") || userDetails.getUserId().equalsIgnoreCase("E1349") || userDetails.getUserId().equalsIgnoreCase("E1348") || userDetails.getUserId().equalsIgnoreCase("E1347")  || userDetails.getUserId().equalsIgnoreCase("E829") || userDetails.getUserId().equalsIgnoreCase("E830") || userDetails.getUserId().equalsIgnoreCase("E1416")
								 || userDetails.getUserId().equalsIgnoreCase("E989") || userDetails.getUserId().equalsIgnoreCase("E1141") || userDetails.getUserId().equalsIgnoreCase("E1151") 
								 || userDetails.getUserId().equalsIgnoreCase("E1229") || userDetails.getUserId().equalsIgnoreCase("E1244") || userDetails.getUserId().equalsIgnoreCase("E1245")  || userDetails.getUserId().equalsIgnoreCase("E1452")
								 || userDetails.getUserId().equalsIgnoreCase("E1253") || userDetails.getUserId().equalsIgnoreCase("E1352")) {
							query = "and (case when (select count(*) from voyage vt where (vt.sector_id in('CIX','GALEX','ADHOC','ADHOC (SIN)','CISC','AES','SGS','ADHOC-SPICT','CSC','CUL- ADHOC','EBS','FAS') or null_or_empty(vt.mktg_flag,'')='SIN-MKTG') and vt.voyage_id= '"+voyageId+"')>0 then 1=1 else  ( from_port_id in (" + portCodes + ") ) end)";
						} else {
							query = "and (case when (select count(*) from voyage vt where vt.sector_id in('CIX','GALEX','AES','ADHOC (SIN)','SGS','ADHOC-SPICT') and vt.voyage_id= '"+voyageId+"')>0 then 1=1 else  ( from_port_id in (" + portCodes + ") ) end)";
						}
						portList = jdbcTemplate.query(VesselDepartureReportQueryUtil.getPortByVoyageId_SINGAPORE_TEAM(query), new BeanPropertyRowMapper<>(SelectivityBean.class), voyageId);

					} else {				
						portList = jdbcTemplate.query(VesselDepartureReportQueryUtil.getPortByVoyageId(portCodes), new BeanPropertyRowMapper<>(SelectivityBean.class), voyageId);
					}
				
				} else {
					portList = jdbcTemplate.query(VesselDepartureReportQueryUtil.getPortByVoyageId(null), new BeanPropertyRowMapper<>(SelectivityBean.class), voyageId);
				}
			} else if (portCodes != null && !portCodes.isEmpty()&& !portCodes.equals("''")) {
				portList = jdbcTemplate.query(VesselDepartureReportQueryUtil.getPortByVoyageId(portCodes), new BeanPropertyRowMapper<>(SelectivityBean.class), voyageId);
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
	public VesselDepartureReportResultBean getDepartureReportList(VesselDepartureReportBean departureReport, boolean isAgent, String userPort) {
		VesselDepartureReportResultBean resultBean = new VesselDepartureReportResultBean();
		List<VesselDepartureReportBean> departureReportList = new ArrayList<>();
		try {
			if (isAgent == false) {
				departureReportList = jdbcTemplate.query(VesselDepartureReportQueryUtil.searchDepartureReport(departureReport, null), new BeanPropertyRowMapper<>(
						VesselDepartureReportBean.class));
			} else if (userPort != null && !userPort.isEmpty()) {
				departureReportList = jdbcTemplate.query(VesselDepartureReportQueryUtil.searchDepartureReport(departureReport, userPort), new BeanPropertyRowMapper<>(
						VesselDepartureReportBean.class));
			}
			resultBean.setDepartureReportList(departureReportList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			resultBean.setMessage("failure");
			//LOGGER.error("Error in ", e);
		}
		return resultBean;
	}

	@Override
	@SuppressWarnings("deprecation")
	public String checkDepartureExist(VesselDepartureReportBean departureReport) {
		String isDepartureExists = new String();
		try {
			Long count = jdbcTemplate.queryForLong(VesselDepartureReportQueryUtil.CHECK_DEPARTURE_REPORT, departureReport.getVoyageId(), departureReport.getPortCode(),
					departureReport.getPortSeq());
			if (count > 0) {
				isDepartureExists = "departureexists";
			} else {
				Long portCount = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.CHECK_DEPARTURE_REPORT_PORT_SEQ, Long.class, departureReport.getVoyageId(),
						departureReport.getPortSeq());
				if (portCount > 0) {
					isDepartureExists = "departureexists";
				}
			}
			if(isDepartureExists==null || isDepartureExists.isEmpty()){
				int portCount = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.checkNext_voyage, Integer.class, departureReport.getVoyageId(),
						departureReport.getPortCode(), departureReport.getPortSeq());
				if (portCount == 0) {
					isDepartureExists = "nextvoyage";
				}
			}
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return isDepartureExists;
	}

	@Override
	@SuppressWarnings("deprecation")
	public boolean checkArrivalExist(VesselDepartureReportBean departureReport) {
		boolean isArrivalExists = true;
		try {
			Long count = jdbcTemplate.queryForLong(VesselDepartureReportQueryUtil.CHECK_ARRIVAL_REPORT, departureReport.getVoyageId(), departureReport.getPortCode(),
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
			tempPortSeq = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.SELECT_NEXT_PORT, String.class, voyageNo, nextPortSeq);
		} catch (EmptyResultDataAccessException e) {
			tempPortSeq = "";
		}
		return tempPortSeq;
	}

	@Override
	public VesselDepartureReportBean getVesselSpeed(String vesselCode) {
		VesselDepartureReportBean vesselDepartureReport = new VesselDepartureReportBean();
		try {
			Map<String, Object> vesselDepartureReportMap = jdbcTemplate.queryForMap(VesselDepartureReportQueryUtil.SELECT_VESSEL_SPEED_BY_VESSEL_CODE, vesselCode);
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
	public List<BunkerTypeBean> getbunkerquantity(VesselDepartureReportBean departureReport) {

		List<BunkerTypeBean> bunkerRateList = null;
		try {

			bunkerRateList = jdbcTemplate.query(VesselDepartureReportQueryUtil.SELECT_BUNKER_ROB_ARRIVAL, new BeanPropertyRowMapper<>(BunkerTypeBean.class),
					departureReport.getVoyageId(), departureReport.getVesselCode(), departureReport.getPortCode(), departureReport.getPortSeq());
			if (bunkerRateList == null || bunkerRateList.size() == 0) {
				bunkerRateList = jdbcTemplate.query(VesselDepartureReportQueryUtil.SELECT_BUNKER_TYPE, new BeanPropertyRowMapper<>(BunkerTypeBean.class));
			}

		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}

		return bunkerRateList;
	}

	@Override
	public boolean getCountStatus(VesselDepartureReportBean departureReport) {
		boolean countStatus = false;
		try {

			String lineWithoutSpaces = departureReport.getPortSeq().replaceAll("\\s+", "");
			departureReport.setPortSeq(lineWithoutSpaces);
			Long loadCount = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.SELECT_LOAD_COUNT, Long.class, departureReport.getVoyageId(),
					departureReport.getPortCode(), departureReport.getPortSeq());

			long dischargeCount = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.SELECT_DISCHARGE_COUNT, Long.class, departureReport.getVoyageId(),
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
	public List<List<Integer>> getContainerList(VesselDepartureReportBean departureReport) {
		String dischargequery = "";
		int maxPortSeq, tempseq = 0;
		int totalload20 = 0, totalload40 = 0, totaldis20 = 0, totaldis40 = 0;
		List<Integer> containersLoadList = new ArrayList<>();
		List<Integer> containersdischrglist = new ArrayList<>();
		List<Integer> conatienrstotalonboard = new ArrayList<>();
		List<List<Integer>> containerslist = new ArrayList<>();
		String query = VesselDepartureReportQueryUtil.selectContainerLoading(departureReport);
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

			maxPortSeq = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.SELECT_MAX_PORT_SEQUENCE_BY_VOYAGE, Integer.class, departureReport.getVoyageId());

			String prvVoyagePort = null;
			int prvPortSeq = 0;

			String tempVoyage = null;

			if (Integer.parseInt(departureReport.getPortSeq()) == 0) {

				List<Map<String, Object>> preVoyageMap = jdbcTemplate.queryForList(VesselDepartureReportQueryUtil.SELECT_PRE_VOYAGE, departureReport.getVoyageId());
				if (preVoyageMap.size() > 0) {
					for (Map<String, Object> rowsToiterate : preVoyageMap) {
						if (rowsToiterate.get("voyage_id") != null) {
							tempVoyage = rowsToiterate.get("voyage_id").toString();
						}
						if (rowsToiterate.get("portSeq") != null) {
							prvPortSeq = Integer.parseInt(rowsToiterate.get("portSeq").toString());
						}
					}

					prvVoyagePort = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.SELECT_MAX_PORT_PRE_VOYAGE_BY_VOYAGE_PORT, String.class, prvPortSeq, tempVoyage);
					dischargequery = VesselDepartureReportQueryUtil.containersdischargeprevvoyage(tempVoyage, prvVoyagePort, prvPortSeq);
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
						List<Map<String, Object>> list = jdbcTemplate.queryForList(VesselDepartureReportQueryUtil.SELECT_TEMP_SEQUENCE, departureReport.getVoyageId(),
								departureReport.getPortCode(), departureReport.getPortCode());
						for (Map<String, Object> row : list) {
							if (row.get("port_sequence") != null && !row.get("port_sequence").toString().trim().isEmpty()) {
								tempseq = Integer.parseInt(row.get("port_sequence").toString().trim());
							}
						}
					} catch (EmptyResultDataAccessException ex) {
						tempseq = 0;
					}

					dischargequery = VesselDepartureReportQueryUtil.containersdischargeif(departureReport, tempseq);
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
					dischargequery = VesselDepartureReportQueryUtil.containersdischargeelse(departureReport, k);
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
			dischargequery = VesselDepartureReportQueryUtil.onBoardQuery(departureReport.getVoyageId(), Integer.parseInt(departureReport.getPortSeq()));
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
			throw e;
		}
		return containerslist;
	}

	@Transactional
	@Override
	public VesselDepartureReportResultBean insertVesslDepartureReport(VesselDepartureReportBean vesselDepartureReport) {
		VesselDepartureReportResultBean resultBean = new VesselDepartureReportResultBean();
		String departuredesdetailid = "";
		ArrayList<String> desdetailid = new ArrayList<>();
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
			
			String localPath = ConfigurationProps.miscFilesPath;
			File dir = new File(localPath);
			
			Map<String, Object> vesselDepartureReportMap = new HashMap<>();
			vesselDepartureReportMap.put("departureId", departureId);
			vesselDepartureReportMap.put("tug1hp", vesselDepartureReport.getTug1hp());
			vesselDepartureReportMap.put("tug2hp", vesselDepartureReport.getTug2hp());
			vesselDepartureReportMap.put("tug3hp", vesselDepartureReport.getTug3hp());
			vesselDepartureReportMap.put("tug4hp", vesselDepartureReport.getTug4hp());
			vesselDepartureReportMap.put("noofTractor", vesselDepartureReport.getNoofTractor());
			vesselDepartureReportMap.put("tuesCheck", vesselDepartureReport.getTuesCheck());
		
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
			vesselDepartureReportMap.put("sdremarks", vesselDepartureReport.getSdremarks());
			vesselDepartureReportMap.put("opremarks", vesselDepartureReport.getOpremarks());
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
			//vesselDepartureReportMap.put("miscCost", Double.valueOf(vesselDepartureReport.getMiscellaneousCost()));
		//	vesselDepartureReportMap.put("slotLoss", Double.parseDouble(vesselDepartureReport.getSlotLoss()));
			vesselDepartureReportMap.put( "slotLoss", vesselDepartureReport.getSlotLoss() != null    && !vesselDepartureReport.getSlotLoss().trim().isEmpty()  ?Double.parseDouble(vesselDepartureReport.getSlotLoss())   : 0.0 );
			vesselDepartureReportMap.put("gearBox", vesselDepartureReport.getGearBox());
			vesselDepartureReportMap.put("gearBox20", vesselDepartureReport.getGearBox20());
			vesselDepartureReportMap.put("gearBox40", vesselDepartureReport.getGearBox40());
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
			vesselDepartureReportMap.put("tugOvertime", vesselDepartureReport.getTugOvertime());
			
			if(vesselDepartureReport.getMiscelList()!=null){
				for(MiscellaneousBean  bean : vesselDepartureReport.getMiscelList()){
					
					if(bean.getDescription().equalsIgnoreCase("reStowCost")){
						vesselDepartureReport.setReStowCost(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("reeferPlug")){
						vesselDepartureReport.setReeferPlug(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("hazardousSurcharge")){
						vesselDepartureReport.setHazardousSurcharge(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("others")){
						vesselDepartureReport.setOthers(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("lashingunlashingCharge")){
						vesselDepartureReport.setLashingunlashingCharge(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("ittCost")){
						vesselDepartureReport.setIttCost(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("etsEmissionTradingScheme")){
						vesselDepartureReport.setEtsEmissionTradingScheme(bean.getAmount());
					}
				}
			}
			
			if(vesselDepartureReport.getReStowCost() > 0){
				vesselDepartureReportMap.put("reStowCost", vesselDepartureReport.getReStowCost());
			}else {
				vesselDepartureReportMap.put("reStowCost", 0);
			}
			if(vesselDepartureReport.getReeferPlug() > 0){
				vesselDepartureReportMap.put("reeferPlug", vesselDepartureReport.getReeferPlug());
			}else {
				vesselDepartureReportMap.put("reeferPlug", 0);
			}
			if(vesselDepartureReport.getHazardousSurcharge() > 0){
				vesselDepartureReportMap.put("hazardousSurcharge", vesselDepartureReport.getHazardousSurcharge());
			}else {
				vesselDepartureReportMap.put("hazardousSurcharge", 0);
			}
			if(vesselDepartureReport.getHazardousSurcharge() > 0){
				vesselDepartureReportMap.put("hazardousSurcharge", vesselDepartureReport.getHazardousSurcharge());
			}else {
				vesselDepartureReportMap.put("hazardousSurcharge", 0);
			}
			if(vesselDepartureReport.getOthers() > 0){
				vesselDepartureReportMap.put("others", vesselDepartureReport.getOthers());
			}else {
				vesselDepartureReportMap.put("others", 0);
			}
			if(vesselDepartureReport.getLashingunlashingCharge() > 0){
				vesselDepartureReportMap.put("lashingunlashingCharge", vesselDepartureReport.getLashingunlashingCharge());
			}else {
				vesselDepartureReportMap.put("lashingunlashingCharge", 0);
			}
			if(vesselDepartureReport.getIttCost() > 0){
				vesselDepartureReportMap.put("ittCost", vesselDepartureReport.getIttCost());
			}else {
				vesselDepartureReportMap.put("ittCost", 0);
			}
			if(vesselDepartureReport.getEtsEmissionTradingScheme() > 0){
				vesselDepartureReportMap.put("etsEmissionTradingScheme", vesselDepartureReport.getEtsEmissionTradingScheme());
			}else {
				vesselDepartureReportMap.put("etsEmissionTradingScheme", 0);
			}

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
			
			vesselDepartureReportMap.put( "foConsumpionQty", vesselDepartureReport.getFoConsumpionQty() != null    && !vesselDepartureReport.getFoConsumpionQty().trim().isEmpty()  ?Double.parseDouble(vesselDepartureReport.getFoConsumpionQty())  : 0.0 );
			vesselDepartureReportMap.put( "goConsumptionQty", vesselDepartureReport.getGoConsumptionQty() != null  && !vesselDepartureReport.getGoConsumptionQty().trim().isEmpty() ? Double.valueOf(vesselDepartureReport.getGoConsumptionQty()) : 0.0);
			vesselDepartureReportMap.put( "foSuppliedQty", vesselDepartureReport.getFoSuppliedQty() != null && !vesselDepartureReport.getFoSuppliedQty().trim().isEmpty() ? Double.valueOf(vesselDepartureReport.getFoSuppliedQty()) : 0.0);
			vesselDepartureReportMap.put( "foSuppliedRate", vesselDepartureReport.getFoSuppliedRate() != null && !vesselDepartureReport.getFoSuppliedRate().trim().isEmpty() ? Double.valueOf(vesselDepartureReport.getFoSuppliedRate()) : 0.0);
			vesselDepartureReportMap.put( "goSuppliedQty", vesselDepartureReport.getGoSuppliedQty() != null && !vesselDepartureReport.getGoSuppliedQty().trim().isEmpty() ? Double.valueOf(vesselDepartureReport.getGoSuppliedQty()) : 0.0);
			vesselDepartureReportMap.put( "goSuppliedRate", vesselDepartureReport.getGoSuppliedRate() != null && !vesselDepartureReport.getGoSuppliedRate().trim().isEmpty() ? Double.valueOf(vesselDepartureReport.getGoSuppliedRate()) : 0.0);

//			vesselDepartureReportMap.put("foConsumpionQty", Double.valueOf(vesselDepartureReport.getFoConsumpionQty()));
//			vesselDepartureReportMap.put("goConsumptionQty", Double.valueOf(vesselDepartureReport.getGoConsumptionQty()));
			vesselDepartureReportMap.put("fuelSuppliedDate", fuelSuppliedDate);
//			vesselDepartureReportMap.put("foSuppliedQty", Double.valueOf(vesselDepartureReport.getFoSuppliedQty()));
//			vesselDepartureReportMap.put("foSuppliedRate", Double.valueOf(vesselDepartureReport.getFoSuppliedRate()));
//			vesselDepartureReportMap.put("goSuppliedQty", Double.valueOf(vesselDepartureReport.getGoSuppliedQty()));
//			vesselDepartureReportMap.put("goSuppliedRate", Double.valueOf(vesselDepartureReport.getGoSuppliedRate()));
	 
			vesselDepartureReportMap.put("lsFoqty", vesselDepartureReport.getLsFoqty());
			vesselDepartureReportMap.put("lsFoRate", vesselDepartureReport.getLsFoRate());
			vesselDepartureReportMap.put("lsMgoQty", vesselDepartureReport.getLsMgoQty());
			vesselDepartureReportMap.put("lsMgoRate", vesselDepartureReport.getLsMgoRate());
			vesselDepartureReportMap.put("hsFoQty", vesselDepartureReport.getHsFoQty());
			vesselDepartureReportMap.put("hsFoRate", vesselDepartureReport.getHsFoRate());
			vesselDepartureReportMap.put("vlsFoQty", vesselDepartureReport.getVlsFoQty());
			vesselDepartureReportMap.put("vlsFoRate", vesselDepartureReport.getVlsFoRate());
			vesselDepartureReportMap.put("tonnageDues", vesselDepartureReport.getTonnageDues());
			vesselDepartureReportMap.put("holiday", vesselDepartureReport.getHoliday());
			vesselDepartureReportMap.put("noOfPilotage", vesselDepartureReport.getNoOfPilotage()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("dieselPrice", vesselDepartureReport.getDieselPrice()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("customsOvertimeHrsLoading", vesselDepartureReport.getCustomsOvertimeHrsLoading()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("customsOvertimeHrsDischarge", vesselDepartureReport.getCustomsOvertimeHrsDischarge()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lashingUnlashingEmptyCont", vesselDepartureReport.getLashingUnlashingEmptyCont()); // ADDED BY SUGAND
			vesselDepartureReportMap.put("lashingUnlashingFullCont", vesselDepartureReport.getLashingUnlashingFullCont()); // ADDED BY SUGAND
			vesselDepartureReportMap.put("shifting", vesselDepartureReport.getShifting()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("additionalShifting", vesselDepartureReport.getAdditionalShifting()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("itt20Container", vesselDepartureReport.getItt20Container()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("itt40Container", vesselDepartureReport.getItt40Container()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("itt45Container", vesselDepartureReport.getItt45Container()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("ittEmpty20Container", vesselDepartureReport.getIttEmpty20Container()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("ittEmpty40Container", vesselDepartureReport.getIttEmpty40Container()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("hkgTugInTime", vesselDepartureReport.getHkgTugInTime()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("hkgTugOutTime", vesselDepartureReport.getHkgTugOutTime()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("dardanellesPassage", "NO"); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("bunkerAdjHours", vesselDepartureReport.getBunkerAdjHours()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("tugServiceWithoutShipAid", vesselDepartureReport.getTugServiceWithoutShipAid()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("tugPushing", vesselDepartureReport.getTugPushing()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lashingUnlashing", vesselDepartureReport.getLashingUnlashing()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("nmOverTenMiles", vesselDepartureReport.getNmOverTenMiles()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("noOfWatchman", vesselDepartureReport.getNoOfWatchman()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("noOfShift", vesselDepartureReport.getNoOfShift()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("doubleBanging", vesselDepartureReport.getDoubleBanging()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("nsdIdleBerthDate", vesselDepartureReport.getNsdIdleBerthDate()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("nsdIdleUnberthDate", vesselDepartureReport.getNsdIdleUnberthDate()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("craneOtHours", vesselDepartureReport.getCraneOtHours()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("suezCanalTransitCharges", vesselDepartureReport.getSuezCanalTransitCharges()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lastLineAshore", vesselDepartureReport.getLastLineAshore()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("berthOneAndTwo", vesselDepartureReport.getBerthOneAndTwo()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("departureSpeedBoatHrs", vesselDepartureReport.getDepartureSpeedBoatHrs()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("shorePowerUsage", vesselDepartureReport.getShorePowerUsage()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lashingUnlashingContainerCountOnHoliday", vesselDepartureReport.getLashingUnlashingContainerCountOnHoliday()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("reHatchCover", vesselDepartureReport.getReHatchCover()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("additionalTugUsed", vesselDepartureReport.getAdditionalTugUsed()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("motorBoatUsedDays", vesselDepartureReport.getMotorBoatUsedDays()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lashingUnlashingContainerCountAfterMidNight", vesselDepartureReport.getLashingUnlashingContainerCountAfterMidNight()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("hatchCoverMovesDuringTheHoliday", vesselDepartureReport.getHatchCoverMovesDuringTheHoliday()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("hatchCoverMovesAfterMidNight", vesselDepartureReport.getHatchCoverMovesAfterMidNight()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("noOfGangsUsed", vesselDepartureReport.getNoOfGangsUsed()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("numberOfMarineEventAlert", vesselDepartureReport.getNumberOfMarineEventAlert()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("shipGarbageVolume", vesselDepartureReport.getShipGarbageVolume()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("numberOfRopesUsed", vesselDepartureReport.getNumberOfRopesUsed()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("totalOilConsumption", vesselDepartureReport.getTotalOilConsumption()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("scnt", vesselDepartureReport.getScnt()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("sdrRate", vesselDepartureReport.getSdrRate()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("southBondVessel", vesselDepartureReport.getSouthBondVessel()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("northBondVessel", vesselDepartureReport.getNorthBondVessel()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("tiresOnDeck", vesselDepartureReport.getTiresOnDeck()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("berthToBerthShifting", vesselDepartureReport.getBerthToBerthShifting()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("hatchCoverCbmM3", vesselDepartureReport.getHatchCoverCbmM3()); // ADDED BY PRATHAP
			vesselDepartureReportMap.put("fuelPriceForMgo", vesselDepartureReport.getFuelPriceForMgo()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("lashingUnlashingCtnr", vesselDepartureReport.getLashingUnlashingCtnr()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("noOfOvertimeHatchesShift1", vesselDepartureReport.getNoOfOvertimeHatchesShift1()); // ADDED BY JAWAHIR			
			vesselDepartureReportMap.put("noOfOvertimeHatchesShift2", vesselDepartureReport.getNoOfOvertimeHatchesShift2()); // ADDED BY JAWAHIR			
			vesselDepartureReportMap.put("noOfOvertimeHatchesShift3", vesselDepartureReport.getNoOfOvertimeHatchesShift3()); // ADDED BY JAWAHIR			
			vesselDepartureReportMap.put("noOfOvertimeHatchesShift4", vesselDepartureReport.getNoOfOvertimeHatchesShift4()); // ADDED BY JAWAHIR			
			vesselDepartureReportMap.put("hatchCoverOvertimeShift", String.join(",", vesselDepartureReport.getHatchCoverOvertimeShift())); // ADDED BY JAWAHIR
			
			vesselDepartureReportMap.put("estimatesOverTime", vesselDepartureReport.getEstimateOverTime());
			
			vesselDepartureReportMap.put("bunkerSupplyDate", vesselDepartureReport.getBunkerSupplyDate());
			vesselDepartureReportMap.put("bunkerSupplyFoQty", vesselDepartureReport.getBunkerSupplyFoQty());
			vesselDepartureReportMap.put("bunkerSupplyDoQty", vesselDepartureReport.getBunkerSupplyDoQty());
			vesselDepartureReportMap.put("bunkerSupplyDoDate", vesselDepartureReport.getBunkerSupplyDoDate());

			// 2. Vessel Ready for Sailing (3 new beans - Date is already mapped as vesselReadyForSail)
			vesselDepartureReportMap.put("vesselReadyForSailFoQty", vesselDepartureReport.getVesselReadyForSailFoQty());
			vesselDepartureReportMap.put("vesselReadyForSailDoQty", vesselDepartureReport.getVesselReadyForSailDoQty());
			vesselDepartureReportMap.put("vesselReadyForSailDoDate", vesselDepartureReport.getVesselReadyForSailDoDate());

			// 3. Pilot on Board for Sailing (3 new beans - Date is already mapped as pobForSailing)
			vesselDepartureReportMap.put("pobForSailingFoQty", vesselDepartureReport.getPobForSailingFoQty());
			vesselDepartureReportMap.put("pobForSailingDoQty", vesselDepartureReport.getPobForSailingDoQty());
			vesselDepartureReportMap.put("pobForSailingDoDate", vesselDepartureReport.getPobForSailingDoDate());

			// 4. Vessel unberthed (3 new beans - Date is already mapped as vesselUnberthed)
			vesselDepartureReportMap.put("vesselUnberthedFoQty", vesselDepartureReport.getVesselUnberthedFoQty());
			vesselDepartureReportMap.put("vesselUnberthedDoQty", vesselDepartureReport.getVesselUnberthedDoQty());
			vesselDepartureReportMap.put("vesselUnberthedDoDate", vesselDepartureReport.getVesselUnberthedDoDate());

			// 5. BOSP (4 new beans)
			vesselDepartureReportMap.put("bospDate", vesselDepartureReport.getBospDate());
			vesselDepartureReportMap.put("bospFoQty", vesselDepartureReport.getBospFoQty());
			vesselDepartureReportMap.put("bospDoQty", vesselDepartureReport.getBospDoQty());
			vesselDepartureReportMap.put("bospDoDate", vesselDepartureReport.getBospDoDate());
			
			if (departureId != null) {

				UserLog userLog = userlogDao.userLogForInsert(vesselDepartureReport, "B" + departureId, vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(vesselDepartureReport, userLog, null);

			}

			namedParameterJdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_DEPARTURE_REPORT, vesselDepartureReportMap);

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

				jdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_DEPARTURE_ROB_DTL, vesselDepartureReport.getDepartureId(), bunkerType.getBunkerId(), robArrival,
						bunkerDeparture, bunkerReceived);

				userLog = userlogDao.userLogForInsert(bunkerType, departureId + ',' + bunkerType.getBunkerId(), vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselDepartureReport.getDepartureId());

			}

			List<DepartureCraneBean> craneList = vesselDepartureReport.getCraneList();
			for (DepartureCraneBean craneBean : craneList) {
				craneBean.setDepartureId(departureId);
				UserLog userLog = userlogDao.userLogForInsert(craneBean, "B" + departureId, vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(craneBean, userLog, vesselDepartureReport.getDepartureId());

				jdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_DEPARTURE_CRANE_DTL, vesselDepartureReport.getDepartureId(), craneBean.getSlNo(),
						craneBean.getCraneHours(), craneBean.getCraneMins());

				userLog = userlogDao.userLogForInsert(craneBean, departureId, vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(craneBean, userLog, vesselDepartureReport.getDepartureId());

			}
			
			if(vesselDepartureReport.getMiscelList()!=null){
				List<MiscellaneousBean> miscelList = vesselDepartureReport.getMiscelList();
				for (MiscellaneousBean miscelBean : miscelList) {
					miscelBean.setDepartureId(departureId);
					
					departuredesdetailid = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.INSERT_DEPARTURE_MISCELL_DTL, new Object[] {miscelBean.getDescription(),vesselDepartureReport.getDepartureId(),
								 miscelBean.getCost(), miscelBean.getCurrency(),miscelBean.getExChange(),miscelBean.getAmount(),miscelBean.getCostType(),miscelBean.getRemarks()}, String.class);
					
					desdetailid.add(departuredesdetailid);
	            }
			}
			
			if(vesselDepartureReport.getAdditionalTugUsed().equalsIgnoreCase("YES") && vesselDepartureReport.getTugsMand() != null) {
				
				jdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_TUGS_Mandatory, vesselDepartureReport.getDepartureId(),vesselDepartureReport.getTugsMand().getMandTugsUsed(), 
						vesselDepartureReport.getTugsMand().getIsBowThrustOpr(), vesselDepartureReport.getTugsMand().getBowThrustUsed(), vesselDepartureReport.getTugsMand().getMandRemarks());
				
			}
			
			resultBean.setSuccess(true);
			resultBean.setGetDepartureId(departureId);
			resultBean.setDepartureDesDetailId(desdetailid);
		} catch (Exception ex) {
			resultBean.setSuccess(false);
			ex.printStackTrace();
		}
		return resultBean;
	}

	@Transactional
	@Override
	public VesselDepartureReportResultBean insertVesslDepartureReportCrReq(VesselDepartureReportBean vesselDepartureReport) {
		VesselDepartureReportResultBean resultBean = new VesselDepartureReportResultBean();
		String departuredesdetailcrid = "";
		ArrayList<String> desdetailid = new ArrayList<>();
		Integer crreqid = 0;
		String departureIdCR = "";
		departureIdCR = generateVesselDepartureCRId();
		vesselDepartureReport.setDepartureIdCR(departureIdCR);

		String departureId = vesselDepartureReport.getDepartureId();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();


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
			vesselDepartureReportMap.put("tug1hp", vesselDepartureReport.getTug1hp());
			vesselDepartureReportMap.put("tug2hp", vesselDepartureReport.getTug2hp());
			vesselDepartureReportMap.put("tug3hp", vesselDepartureReport.getTug3hp());
			vesselDepartureReportMap.put("tug4hp", vesselDepartureReport.getTug4hp());
			if(vesselDepartureReport.getNoofTractor() == null) {
				vesselDepartureReportMap.put("noofTractor", 0);
			}else {
				vesselDepartureReportMap.put("noofTractor", Double.valueOf(vesselDepartureReport.getNoofTractor()));
			}
			

			//vesselDepartureReportMap.put("noofTractor", vesselDepartureReport.getNoofTractor());
			vesselDepartureReportMap.put("tuesCheck", vesselDepartureReport.getTuesCheck());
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
			vesselDepartureReportMap.put("sdremarks", vesselDepartureReport.getSdremarks());
			vesselDepartureReportMap.put("opremarks", vesselDepartureReport.getOpremarks());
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
		//	vesselDepartureReportMap.put("miscCost", Double.valueOf(vesselDepartureReport.getMiscellaneousCost()));
			vesselDepartureReportMap.put("slotLoss", Double.parseDouble(vesselDepartureReport.getSlotLoss()));
			vesselDepartureReportMap.put("gearBox", vesselDepartureReport.getGearBox());
			vesselDepartureReportMap.put("gearBox20", vesselDepartureReport.getGearBox20());
			vesselDepartureReportMap.put("gearBox40", vesselDepartureReport.getGearBox40());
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
			vesselDepartureReportMap.put("tugOvertime", vesselDepartureReport.getTugOvertime());
			vesselDepartureReportMap.put("reason", vesselDepartureReport.getReason());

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
			
			vesselDepartureReportMap.put("lsFoqty", vesselDepartureReport.getLsFoqty());
			vesselDepartureReportMap.put("lsFoRate", vesselDepartureReport.getLsFoRate());
			vesselDepartureReportMap.put("lsMgoQty", vesselDepartureReport.getLsMgoQty());
			vesselDepartureReportMap.put("lsMgoRate", vesselDepartureReport.getLsMgoRate());
			vesselDepartureReportMap.put("hsFoQty", vesselDepartureReport.getHsFoQty());
			vesselDepartureReportMap.put("hsFoRate", vesselDepartureReport.getHsFoRate());
			vesselDepartureReportMap.put("vlsFoQty", vesselDepartureReport.getVlsFoQty());
			vesselDepartureReportMap.put("vlsFoRate", vesselDepartureReport.getVlsFoRate());
			vesselDepartureReportMap.put("tonnageDues", vesselDepartureReport.getTonnageDues());
			vesselDepartureReportMap.put("holiday", vesselDepartureReport.getHoliday());
			// ADDED BY SUGAND 
			vesselDepartureReportMap.put("pilotageRiverHrs",vesselDepartureReport.getPilotageRiverHrs());
			vesselDepartureReportMap.put("pilotageSeaHrs",vesselDepartureReport.getPilotageSeaHrs());
			vesselDepartureReportMap.put("noOfPilotage",vesselDepartureReport.getNoOfPilotage()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("dieselPrice",vesselDepartureReport.getDieselPrice()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("customsOvertimeHrsLoading",vesselDepartureReport.getCustomsOvertimeHrsLoading()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("customsOvertimeHrsDischarge",vesselDepartureReport.getCustomsOvertimeHrsDischarge()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lashingUnlashingEmptyCont", vesselDepartureReport.getLashingUnlashingEmptyCont()); // ADDED BY SUGAND
			vesselDepartureReportMap.put("lashingUnlashingFullCont", vesselDepartureReport.getLashingUnlashingFullCont()); // ADDED BY SUGAND
			vesselDepartureReportMap.put("shifting", vesselDepartureReport.getShifting()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("additionalShifting", vesselDepartureReport.getAdditionalShifting()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("itt20Container",vesselDepartureReport.getItt20Container()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("itt40Container",vesselDepartureReport.getItt40Container()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("itt45Container",vesselDepartureReport.getItt45Container()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("ittEmpty20Container", vesselDepartureReport.getIttEmpty20Container()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("ittEmpty40Container", vesselDepartureReport.getIttEmpty40Container()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("hkgTugInTime", vesselDepartureReport.getHkgTugInTime()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("hkgTugOutTime", vesselDepartureReport.getHkgTugOutTime()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("dardanellesPassage", "NO"); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("bunkerAdjHours", vesselDepartureReport.getBunkerAdjHours()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("tugServiceWithoutShipAid", vesselDepartureReport.getTugServiceWithoutShipAid()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("tugPushing", vesselDepartureReport.getTugPushing()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lashingUnlashing", vesselDepartureReport.getLashingUnlashing()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("nmOverTenMiles", vesselDepartureReport.getNmOverTenMiles()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("noOfWatchman", vesselDepartureReport.getNoOfWatchman()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("noOfShift", vesselDepartureReport.getNoOfShift()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("doubleBanging", vesselDepartureReport.getDoubleBanging()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("nsdIdleBerthDate", vesselDepartureReport.getNsdIdleBerthDate()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("nsdIdleUnberthDate", vesselDepartureReport.getNsdIdleUnberthDate()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("craneOtHours", vesselDepartureReport.getCraneOtHours()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("suezCanalTransitCharges", vesselDepartureReport.getSuezCanalTransitCharges()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lastLineAshore", vesselDepartureReport.getLastLineAshore()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("berthOneAndTwo", vesselDepartureReport.getBerthOneAndTwo()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("departureSpeedBoatHrs", vesselDepartureReport.getDepartureSpeedBoatHrs()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("shorePowerUsage", vesselDepartureReport.getShorePowerUsage()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lashingUnlashingContainerCountOnHoliday", vesselDepartureReport.getLashingUnlashingContainerCountOnHoliday()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("reHatchCover", vesselDepartureReport.getReHatchCover()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("additionalTugUsed", vesselDepartureReport.getAdditionalTugUsed()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("motorBoatUsedDays", vesselDepartureReport.getMotorBoatUsedDays()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lashingUnlashingContainerCountAfterMidNight", vesselDepartureReport.getLashingUnlashingContainerCountAfterMidNight()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("hatchCoverMovesDuringTheHoliday", vesselDepartureReport.getHatchCoverMovesDuringTheHoliday()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("hatchCoverMovesAfterMidNight", vesselDepartureReport.getHatchCoverMovesAfterMidNight()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("noOfGangsUsed", vesselDepartureReport.getNoOfGangsUsed()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("numberOfMarineEventAlert", vesselDepartureReport.getNumberOfMarineEventAlert()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("shipGarbageVolume", vesselDepartureReport.getShipGarbageVolume()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("numberOfRopesUsed", vesselDepartureReport.getNumberOfRopesUsed()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("totalOilConsumption", vesselDepartureReport.getTotalOilConsumption()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("estimatesOverTime", vesselDepartureReport.getEstimateOverTime());
			vesselDepartureReportMap.put("scnt", vesselDepartureReport.getScnt()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("sdrRate", vesselDepartureReport.getSdrRate()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("southBondVessel", vesselDepartureReport.getSouthBondVessel()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("northBondVessel", vesselDepartureReport.getNorthBondVessel()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("tiresOnDeck", vesselDepartureReport.getTiresOnDeck()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("berthToBerthShifting", vesselDepartureReport.getBerthToBerthShifting()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("hatchCoverCbmM3", vesselDepartureReport.getHatchCoverCbmM3()); // ADDED BY PRATHAP
			vesselDepartureReportMap.put("fuelPriceForMgo", vesselDepartureReport.getFuelPriceForMgo()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("lashingUnlashingCtnr", vesselDepartureReport.getLashingUnlashingCtnr()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("noOfOvertimeHatchesShift1", vesselDepartureReport.getNoOfOvertimeHatchesShift1()); // ADDED BY JAWAHIR			
			vesselDepartureReportMap.put("noOfOvertimeHatchesShift2", vesselDepartureReport.getNoOfOvertimeHatchesShift2()); // ADDED BY JAWAHIR			
			vesselDepartureReportMap.put("noOfOvertimeHatchesShift3", vesselDepartureReport.getNoOfOvertimeHatchesShift3()); // ADDED BY JAWAHIR			
			vesselDepartureReportMap.put("noOfOvertimeHatchesShift4", vesselDepartureReport.getNoOfOvertimeHatchesShift4()); // ADDED BY JAWAHIR			
			vesselDepartureReportMap.put("hatchCoverOvertimeShift", String.join(",", vesselDepartureReport.getHatchCoverOvertimeShift())); // ADDED BY JAWAHIR
			
			vesselDepartureReportMap.put("bunkerSupplyDate", vesselDepartureReport.getBunkerSupplyDate());
			vesselDepartureReportMap.put("bunkerSupplyFoQty", vesselDepartureReport.getBunkerSupplyFoQty());
			vesselDepartureReportMap.put("bunkerSupplyDoQty", vesselDepartureReport.getBunkerSupplyDoQty());
			vesselDepartureReportMap.put("bunkerSupplyDoDate", vesselDepartureReport.getBunkerSupplyDoDate());

			// 2. Vessel Ready for Sailing (3 new beans - Date is already mapped as vesselReadyForSail)
			vesselDepartureReportMap.put("vesselReadyForSailFoQty", vesselDepartureReport.getVesselReadyForSailFoQty());
			vesselDepartureReportMap.put("vesselReadyForSailDoQty", vesselDepartureReport.getVesselReadyForSailDoQty());
			vesselDepartureReportMap.put("vesselReadyForSailDoDate", vesselDepartureReport.getVesselReadyForSailDoDate());

			// 3. Pilot on Board for Sailing (3 new beans - Date is already mapped as pobForSailing)
			vesselDepartureReportMap.put("pobForSailingFoQty", vesselDepartureReport.getPobForSailingFoQty());
			vesselDepartureReportMap.put("pobForSailingDoQty", vesselDepartureReport.getPobForSailingDoQty());
			vesselDepartureReportMap.put("pobForSailingDoDate", vesselDepartureReport.getPobForSailingDoDate());

			// 4. Vessel unberthed (3 new beans - Date is already mapped as vesselUnberthed)
			vesselDepartureReportMap.put("vesselUnberthedFoQty", vesselDepartureReport.getVesselUnberthedFoQty());
			vesselDepartureReportMap.put("vesselUnberthedDoQty", vesselDepartureReport.getVesselUnberthedDoQty());
			vesselDepartureReportMap.put("vesselUnberthedDoDate", vesselDepartureReport.getVesselUnberthedDoDate());

			// 5. BOSP (4 new beans)
			vesselDepartureReportMap.put("bospDate", vesselDepartureReport.getBospDate());
			vesselDepartureReportMap.put("bospFoQty", vesselDepartureReport.getBospFoQty());
			vesselDepartureReportMap.put("bospDoQty", vesselDepartureReport.getBospDoQty());
			vesselDepartureReportMap.put("bospDoDate", vesselDepartureReport.getBospDoDate());
			
			
			if(vesselDepartureReport.getMiscelList()!=null){
				for(MiscellaneousBean  bean : vesselDepartureReport.getMiscelList()){
					
					if(bean.getDescription().equalsIgnoreCase("reStowCost")){
						vesselDepartureReport.setReStowCost(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("reeferPlug")){
						vesselDepartureReport.setReeferPlug(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("hazardousSurcharge")){
						vesselDepartureReport.setHazardousSurcharge(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("others")){
						vesselDepartureReport.setOthers(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("lashingunlashingCharge")){
						vesselDepartureReport.setLashingunlashingCharge(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("ittCost")){
						vesselDepartureReport.setIttCost(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("etsEmissionTradingScheme")){
						vesselDepartureReport.setEtsEmissionTradingScheme(bean.getAmount());
					}
				}
			}
			
			if (departureId != null) {

				UserLog userLog = userlogDao.userLogForInsert(vesselDepartureReport, "B" + departureId, vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(vesselDepartureReport, userLog, null);

			}
			int countvendor =0;
			if(userDetails.isAgent()){
				 countvendor = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_VENDOR_MAPPING_COUNT, new Object[] { vesselDepartureReport.getCreatedBy() },
							Integer.class);
			}else{
			
			 countvendor =1;
			}
			
			if (countvendor > 0) {
				int i = namedParameterJdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_DEPARTURE_REPORT_CR_REQ, vesselDepartureReportMap);
				if (i>0) {
				//crreqid = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_LAST_ID, Integer.class);
				crreqid = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_LAST_ID_NEW, new Object[] { departureIdCR},
							Integer.class);
				resultBean.setCrreqid(crreqid);
				int count = jdbcTemplate.update(VesselDepartureReportQueryUtil.UPDATE_APROVE_STATUS_PENDING_for_level, new Object[] { crreqid });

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

					jdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_DEPARTURE_ROB_DTL_CR_REQ, crreqid, vesselDepartureReport.getDepartureIdCR(),
							bunkerType.getBunkerId(), robArrival, bunkerDeparture, bunkerReceived);

					userLog = userlogDao.userLogForInsert(bunkerType, departureId + ',' + bunkerType.getBunkerId(), vesselDepartureReport.getCreatedBy());
					auditLogDao.auditLogForInsert(bunkerType, userLog, vesselDepartureReport.getDepartureId());

				}

				List<DepartureCraneBean> craneList = vesselDepartureReport.getCraneList();
				for (DepartureCraneBean craneBean : craneList) {
					craneBean.setDepartureId(departureId);
					UserLog userLog = userlogDao.userLogForInsert(craneBean, "B" + departureId, vesselDepartureReport.getCreatedBy());
					auditLogDao.auditLogForInsert(craneBean, userLog, vesselDepartureReport.getDepartureId());

					jdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_DEPARTURE_CRANE_DTL_CR_REQ, crreqid, vesselDepartureReport.getDepartureIdCR(), craneBean.getSlNo(),
							craneBean.getCraneHours(), craneBean.getCraneMins());

					userLog = userlogDao.userLogForInsert(craneBean, departureId, vesselDepartureReport.getCreatedBy());
					auditLogDao.auditLogForInsert(craneBean, userLog, vesselDepartureReport.getDepartureId());

				}
				
					if (vesselDepartureReport.getMiscelList() != null) {

						JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
						jdbcTemplate.update(VesselDepartureReportQueryUtil.DELETE_MISC_COST_CR, new Object[] { vesselDepartureReport.getDepartureId() });

						List<MiscellaneousBean> miscelListCr = vesselDepartureReport.getMiscelList();
						for (MiscellaneousBean miscelBean : miscelListCr) {
							miscelBean.setDepartureId(departureId);

							departuredesdetailcrid = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.INSERT_DEPARTURE_MISCELL_DTL_CR_REQ, new Object[] {miscelBean.getDescription(),
										vesselDepartureReport.getDepartureId(), miscelBean.getCost(), miscelBean.getCurrency(), miscelBean.getExChange(), miscelBean.getAmount(),
										miscelBean.getCostType(),miscelBean.getRemarks()}, String.class);
								
								
							desdetailid.add(departuredesdetailcrid);
								
							 

							
						}
					}
					
					if(vesselDepartureReport.getAdditionalTugUsed().equalsIgnoreCase("YES") && vesselDepartureReport.getTugsMand() != null) {
						
						jdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_TUGS_Mandatory_CR_REQ, vesselDepartureReport.getDepartureId(),crreqid,vesselDepartureReport.getTugsMand().getMandTugsUsed(), 
								vesselDepartureReport.getTugsMand().getIsBowThrustOpr(), vesselDepartureReport.getTugsMand().getBowThrustUsed(), vesselDepartureReport.getTugsMand().getMandRemarks());
						
					}

				resultBean.setSuccess(true);
				resultBean.setGetDepartureId(departureId);
				resultBean.setDepartureDesDetailCrId(desdetailid);
				}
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

	private String generateVesselDepartureId() {
		String departureId = "";
		try {
			departureId = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GENERATE_VESSEL_DEPARTURE_ID, String.class);
		} catch (Exception ex) {
			throw ex;
		}
		return departureId;
	}

	private String generateVesselDepartureCRId() {
		String departureId = "";
		try {
			departureId = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GENERATE_VESSEL_DEPARTURE_CR_ID, String.class);
		} catch (Exception ex) {
			throw ex;
		}
		return departureId;
	}

	@Override
	public VesselDepartureReportBean getVesselDepartureReport(String vesselDepartureId) {
		VesselDepartureReportBean departureReport = null;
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
			List<DepartureCraneBean> craneList = getCraneList(vesselDepartureId);
			departureReport.setUsedCranes(craneList.size());
			departureReport.setCraneList(craneList);
			List<BunkerTypeBean> bunkerTypeList = getBunkerTypeList(vesselDepartureId);
			departureReport.setBunkerTypeList(bunkerTypeList);
			List<MiscellaneousBean> miscelList = getmiscelList(vesselDepartureId);
			departureReport.setMiscelList(miscelList);
//			List<MiscellaneousBean> miscelListCr = getmiscelListCr(vesselDepartureId);
//			departureReport.setMiscelListCr(miscelListCr);
		} catch (Exception ex) {
			ex.printStackTrace();
			throw ex;
		}
		return departureReport;
	}

	private MandatoryTugsUsedBean MandatoryTugs(String vesselDepartureId, Integer crreqid) {
	    MandatoryTugsUsedBean objBean = new MandatoryTugsUsedBean();
	    try {
	        if(crreqid == 0) {
	            objBean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.SELECT_TUGS_Mandatory, new BeanPropertyRowMapper<>(MandatoryTugsUsedBean.class), vesselDepartureId);
	        } else {
	            objBean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.SELECT_TUGS_Mandatory_CR_REQ, new BeanPropertyRowMapper<>(MandatoryTugsUsedBean.class), crreqid);
	        }
	    } catch(org.springframework.dao.EmptyResultDataAccessException e) {
	        System.out.println("No mandatory tugs found for vesselDepartureId: " + vesselDepartureId);
	    } catch(Exception e) {
	        e.printStackTrace();
	    }
	    return objBean;
	}
	@SuppressWarnings("deprecation")
	private VesselDepartureReportBean editVesselDepartureReportHeader(String vesselDepartureId) {
		VesselDepartureReportBean departureReport = null;
		try {
			departureReport = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.SELECT_VESSEL_DEPARTURE_BY_DEPARTURE_ID, new BeanPropertyRowMapper<>(
					VesselDepartureReportBean.class), vesselDepartureId);
			departureReport.setHatchCoverOvertimeShift(Arrays.asList(departureReport.getHatchCoverOvertimeShiftStr().split(",")));
			int goApprovedcount = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_GO_COUNT, departureReport.getVoyageId());
			int foApprovedcount = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_FO_COUNT, departureReport.getVoyageId());
			if (goApprovedcount > 0) {
				departureReport.setGoStatus("A");
			}
			if (foApprovedcount > 0) {
				departureReport.setFoStatus("A");
			}
			departureReport.setPort(departureReport.getPortSeq().trim() + " - " + departureReport.getPort());
			departureReport.setTugsMand(MandatoryTugs(vesselDepartureId,0));
		} catch (Exception e) {
			throw e;
		}
		return departureReport;
	}

	private List<BunkerTypeBean> getBunkerTypeList(String vesselDepartureId) {
		List<BunkerTypeBean> bunkerTypeList = new ArrayList<>();
		try {
			bunkerTypeList = jdbcTemplate.query(VesselDepartureReportQueryUtil.SELECT_BUNKER_TYPE_BY_DEPARTURE_ID, new BeanPropertyRowMapper<>(BunkerTypeBean.class),
					vesselDepartureId);
		} catch (Exception e) {
			throw e;
		}
		return bunkerTypeList;
	}

	private List<DepartureCraneBean> getCraneList(String vesselDepartureId) {
		List<DepartureCraneBean> craneList = null;
		try {
			craneList = jdbcTemplate.query(VesselDepartureReportQueryUtil.SELECT_DEPARTURE_TOTAL_CRANES, new BeanPropertyRowMapper<>(DepartureCraneBean.class), vesselDepartureId);
		} catch (Exception e) {
			throw e;
		}
		return craneList;
	}
	
	private List<MiscellaneousBean> getmiscelList(String vesselDepartureId) {
		List<MiscellaneousBean> miscelList = null;
		List<MiscellaneousBean> miscDetailtableFiles = new ArrayList<>();
		try {
			miscelList = jdbcTemplate.query(VesselDepartureReportQueryUtil.SELECT_DEPARTURE_TOTAL_MISCEL,
					new BeanPropertyRowMapper<>(MiscellaneousBean.class), vesselDepartureId);
			
			for (int i = 0; i<miscelList.size(); i++) {
				
				miscDetailtableFiles = jdbcTemplate.query(VesselDepartureReportQueryUtil.MISC_FILE_LIST,new BeanPropertyRowMapper<>(MiscellaneousBean.class), miscelList.get(i).getDepartureDetailId(),vesselDepartureId );
			
				miscelList.get(i).setFiles(miscDetailtableFiles);
			}
			
		} catch (Exception e) {
			throw e;
		}
		return miscelList;
	}
	
	private List<MiscellaneousBean> getmiscelListCr(String vesselDepartureId) {
		List<MiscellaneousBean> miscelListCr = null;
		List<MiscellaneousBean> miscDetailtableFilesCR = new ArrayList<>();
		try {
			miscelListCr = jdbcTemplate.query(VesselDepartureReportQueryUtil.SELECT_DEPARTURE_TOTAL_MISCEL_CR,
					new BeanPropertyRowMapper<>(MiscellaneousBean.class), vesselDepartureId);
			
           for (int i = 0; i<miscelListCr.size(); i++) {
				
        	   miscDetailtableFilesCR = jdbcTemplate.query(VesselDepartureReportQueryUtil.MISC_CR_FILE_LIST,new BeanPropertyRowMapper<>(MiscellaneousBean.class), miscelListCr.get(i).getDepartureDetailId(),vesselDepartureId );
			
				miscelListCr.get(i).setFiles(miscDetailtableFilesCR);
			}
		} catch (Exception e) {
			throw e;
		}
		return miscelListCr;
	}
	
	
	private List<MiscellaneousBean> getmiscelList1(String vesselDepartureId) {
		List<MiscellaneousBean> miscelList = null;
		try {
			miscelList = jdbcTemplate.query(VesselDepartureReportQueryUtil.SELECT_DEPARTURE_TOTAL_MISCEL,
					new BeanPropertyRowMapper<>(MiscellaneousBean.class), vesselDepartureId);
		} catch (Exception e) {
			throw e;
		}
		return miscelList;
	}

	@Override
	public VesselDepartureReportResultBean deleteVesselDeparture(String departureId, String userId) {
		VesselDepartureReportResultBean vesselDepartureReport = new VesselDepartureReportResultBean();
		try {
			VesselDepartureReportBean oldDepartureReport = editVesselDepartureReportHeader(departureId);

			List<DepartureCraneBean> oldCraneList = getCraneList(departureId);

			List<BunkerTypeBean> oldBunkerTypeList = getBunkerTypeList(departureId);

			jdbcTemplate.update(VesselDepartureReportQueryUtil.DELETE_VESSEL_ROB_BUNKER, departureId);

			jdbcTemplate.update(VesselDepartureReportQueryUtil.DELETE_VESSEL_CRANES, departureId);
			
			jdbcTemplate.update(VesselDepartureReportQueryUtil.DELETE_Tugs_Mandatory, departureId);

			jdbcTemplate.update(VesselDepartureReportQueryUtil.DELETE_VESSEL_DEPARTURE, departureId);
			
			jdbcTemplate.update(VesselDepartureReportQueryUtil.DELETE_DEPARTURE_DES_DETAILS, departureId);

			if (departureId != null) {
				UserLog userLog = userlogDao.userLogForDelete(oldDepartureReport, departureId, userId);
				auditLogDao.auditLogForDelete(oldDepartureReport, userLog, null);
			}

			for (BunkerTypeBean bunkerType : oldBunkerTypeList) {
				bunkerType.setDepartureId(departureId);
				UserLog userLog = userlogDao.userLogForDelete(bunkerType, departureId + ',' + bunkerType.getBunkerId(), userId);
				auditLogDao.auditLogForDelete(bunkerType, userLog, departureId);
			}

			for (DepartureCraneBean craneBean : oldCraneList) {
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
	public VesselDepartureReportResultBean updateVesslDepartureReport(VesselDepartureReportBean vesselDepartureReport) {
		VesselDepartureReportResultBean resultBean = new VesselDepartureReportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String test = "";
		String departuredesdetailid = "";
		ArrayList<String> desdetailid = new ArrayList<>();
		try {

			VesselDepartureReportBean oldDepartureReport = editVesselDepartureReportHeader(vesselDepartureReport.getDepartureId());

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
			vesselDepartureReportMap.put("tug1hp", vesselDepartureReport.getTug1hp());
			vesselDepartureReportMap.put("tug2hp", vesselDepartureReport.getTug2hp());
			vesselDepartureReportMap.put("tug3hp", vesselDepartureReport.getTug3hp());
			vesselDepartureReportMap.put("tug4hp", vesselDepartureReport.getTug4hp());
			vesselDepartureReportMap.put("noofTractor", vesselDepartureReport.getNoofTractor());
			vesselDepartureReportMap.put("tuesCheck", vesselDepartureReport.getTuesCheck());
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
			vesselDepartureReportMap.put("sdremarks", vesselDepartureReport.getSdremarks());
			vesselDepartureReportMap.put("opremarks", vesselDepartureReport.getOpremarks());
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
		//	vesselDepartureReportMap.put("miscCost", Double.valueOf(vesselDepartureReport.getMiscellaneousCost()));
			vesselDepartureReportMap.put("slotLoss", Double.valueOf(vesselDepartureReport.getSlotLoss()));
			vesselDepartureReportMap.put("gearBox", vesselDepartureReport.getGearBox());
			vesselDepartureReportMap.put("gearBox20", vesselDepartureReport.getGearBox20());
			vesselDepartureReportMap.put("gearBox40", vesselDepartureReport.getGearBox40());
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
			vesselDepartureReportMap.put("tonnageDues", vesselDepartureReport.getTonnageDues());
			vesselDepartureReportMap.put("holiday", vesselDepartureReport.getHoliday());
			vesselDepartureReportMap.put("tugOvertime", vesselDepartureReport.getTugOvertime());
			
			if(vesselDepartureReport.getMiscelListCr()!=null) {
								
              for(MiscellaneousBean  bean : vesselDepartureReport.getMiscelListCr()){
					
					if(bean.getDescription().equalsIgnoreCase("reStowCost")){
						vesselDepartureReport.setReStowCost(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("reeferPlug")){
						vesselDepartureReport.setReeferPlug(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("hazardousSurcharge")){
						vesselDepartureReport.setHazardousSurcharge(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("others")){
						vesselDepartureReport.setOthers(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("lashingunlashingCharge")){
						vesselDepartureReport.setLashingunlashingCharge(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("ittCost")){
						vesselDepartureReport.setIttCost(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("etsEmissionTradingScheme")){
						vesselDepartureReport.setEtsEmissionTradingScheme(bean.getAmount());
					}
				}
				
				
			} else if(vesselDepartureReport.getMiscelList()!=null){
				for(MiscellaneousBean  bean : vesselDepartureReport.getMiscelList()){
					
					if(bean.getDescription().equalsIgnoreCase("reStowCost")){
						vesselDepartureReport.setReStowCost(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("reeferPlug")){
						vesselDepartureReport.setReeferPlug(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("hazardousSurcharge")){
						vesselDepartureReport.setHazardousSurcharge(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("others")){
						vesselDepartureReport.setOthers(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("lashingunlashingCharge")){
						vesselDepartureReport.setLashingunlashingCharge(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("ittCost")){
						vesselDepartureReport.setIttCost(bean.getAmount());
					}else if(bean.getDescription().equalsIgnoreCase("etsEmissionTradingScheme")){
						vesselDepartureReport.setEtsEmissionTradingScheme(bean.getAmount());
					}
				}
			}
			
			if(vesselDepartureReport.getReStowCost() > 0){
				vesselDepartureReportMap.put("reStowCost", vesselDepartureReport.getReStowCost());
			}else {
				vesselDepartureReportMap.put("reStowCost", 0);
			}
			if(vesselDepartureReport.getReeferPlug() > 0){
				vesselDepartureReportMap.put("reeferPlug", vesselDepartureReport.getReeferPlug());
			}else {
				vesselDepartureReportMap.put("reeferPlug", 0);
			}
			if(vesselDepartureReport.getHazardousSurcharge() > 0){
				vesselDepartureReportMap.put("hazardousSurcharge", vesselDepartureReport.getHazardousSurcharge());
			}else {
				vesselDepartureReportMap.put("hazardousSurcharge", 0);
			}
			if(vesselDepartureReport.getOthers() > 0){
				vesselDepartureReportMap.put("others", vesselDepartureReport.getOthers());
			}else {
				vesselDepartureReportMap.put("others", 0);
			}
			if(vesselDepartureReport.getLashingunlashingCharge() > 0){
				vesselDepartureReportMap.put("lashingunlashingCharge", vesselDepartureReport.getLashingunlashingCharge());
			}else {
				vesselDepartureReportMap.put("lashingunlashingCharge", 0);
			}
			if(vesselDepartureReport.getIttCost() > 0){
				vesselDepartureReportMap.put("ittCost", vesselDepartureReport.getIttCost());
			}else {
				vesselDepartureReportMap.put("ittCost", 0);
			}
			if(vesselDepartureReport.getEtsEmissionTradingScheme() > 0){
				vesselDepartureReportMap.put("etsEmissionTradingScheme", vesselDepartureReport.getEtsEmissionTradingScheme());
			}else {
				vesselDepartureReportMap.put("etsEmissionTradingScheme", 0);
			}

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
			vesselDepartureReportMap.put("lsFoqty", vesselDepartureReport.getLsFoqty());
			vesselDepartureReportMap.put("lsFoRate", vesselDepartureReport.getLsFoRate());
			vesselDepartureReportMap.put("lsMgoQty", vesselDepartureReport.getLsMgoQty());
			vesselDepartureReportMap.put("lsMgoRate", vesselDepartureReport.getLsMgoRate());
			vesselDepartureReportMap.put("hsFoQty", vesselDepartureReport.getHsFoQty());
			vesselDepartureReportMap.put("hsFoRate", vesselDepartureReport.getHsFoRate());
			vesselDepartureReportMap.put("vlsFoQty", vesselDepartureReport.getVlsFoQty());
			vesselDepartureReportMap.put("vlsFoRate", vesselDepartureReport.getVlsFoRate());
			vesselDepartureReportMap.put("estimatesOverTime", vesselDepartureReport.getEstimateOverTime());
			// ADDED BY SUGAND 
			vesselDepartureReportMap.put("pilotageRiverHrs",vesselDepartureReport.getPilotageRiverHrs());
			vesselDepartureReportMap.put("pilotageSeaHrs",vesselDepartureReport.getPilotageSeaHrs());
			vesselDepartureReportMap.put("noOfPilotage",vesselDepartureReport.getNoOfPilotage()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("dieselPrice",vesselDepartureReport.getDieselPrice()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("customsOvertimeHrsLoading",vesselDepartureReport.getCustomsOvertimeHrsLoading()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("customsOvertimeHrsDischarge",vesselDepartureReport.getCustomsOvertimeHrsDischarge()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lashingUnlashingEmptyCont", vesselDepartureReport.getLashingUnlashingEmptyCont()); // ADDED BY SUGAND
			vesselDepartureReportMap.put("lashingUnlashingFullCont", vesselDepartureReport.getLashingUnlashingFullCont()); // ADDED BY SUGAND
			vesselDepartureReportMap.put("shifting", vesselDepartureReport.getShifting()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("additionalShifting", vesselDepartureReport.getAdditionalShifting()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("itt20Container",vesselDepartureReport.getItt20Container()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("itt40Container",vesselDepartureReport.getItt40Container()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("itt45Container",vesselDepartureReport.getItt45Container()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("ittEmpty20Container", vesselDepartureReport.getIttEmpty20Container()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("ittEmpty40Container", vesselDepartureReport.getIttEmpty40Container()); // ADDED BY JAWAHIR
            vesselDepartureReportMap.put("hkgTugInTime",vesselDepartureReport.getHkgTugInTime()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("hkgTugOutTime",vesselDepartureReport.getHkgTugOutTime()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("dardanellesPassage", "NO"); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("bunkerAdjHours", vesselDepartureReport.getBunkerAdjHours()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("tugServiceWithoutShipAid", vesselDepartureReport.getTugServiceWithoutShipAid()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("tugPushing", vesselDepartureReport.getTugPushing()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lashingUnlashing", vesselDepartureReport.getLashingUnlashing()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("nmOverTenMiles", vesselDepartureReport.getNmOverTenMiles()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("noOfWatchman", vesselDepartureReport.getNoOfWatchman()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("noOfShift", vesselDepartureReport.getNoOfShift()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("doubleBanging", vesselDepartureReport.getDoubleBanging()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("nsdIdleBerthDate", vesselDepartureReport.getNsdIdleBerthDate()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("nsdIdleUnberthDate", vesselDepartureReport.getNsdIdleUnberthDate()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("craneOtHours", vesselDepartureReport.getCraneOtHours()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("suezCanalTransitCharges", vesselDepartureReport.getSuezCanalTransitCharges()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lastLineAshore", vesselDepartureReport.getLastLineAshore()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("berthOneAndTwo", vesselDepartureReport.getBerthOneAndTwo()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("departureSpeedBoatHrs", vesselDepartureReport.getDepartureSpeedBoatHrs()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("shorePowerUsage", vesselDepartureReport.getShorePowerUsage()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lashingUnlashingContainerCountOnHoliday", vesselDepartureReport.getLashingUnlashingContainerCountOnHoliday()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("reHatchCover", vesselDepartureReport.getReHatchCover()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("additionalTugUsed", vesselDepartureReport.getAdditionalTugUsed()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("motorBoatUsedDays", vesselDepartureReport.getMotorBoatUsedDays()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lashingUnlashingContainerCountAfterMidNight", vesselDepartureReport.getLashingUnlashingContainerCountAfterMidNight()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("hatchCoverMovesDuringTheHoliday", vesselDepartureReport.getHatchCoverMovesDuringTheHoliday()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("hatchCoverMovesAfterMidNight", vesselDepartureReport.getHatchCoverMovesAfterMidNight()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("noOfGangsUsed", vesselDepartureReport.getNoOfGangsUsed()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("numberOfMarineEventAlert", vesselDepartureReport.getNumberOfMarineEventAlert()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("shipGarbageVolume", vesselDepartureReport.getShipGarbageVolume()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("numberOfRopesUsed", vesselDepartureReport.getNumberOfRopesUsed()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("totalOilConsumption", vesselDepartureReport.getTotalOilConsumption()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("scnt", vesselDepartureReport.getScnt()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("sdrRate", vesselDepartureReport.getSdrRate()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("southBondVessel", vesselDepartureReport.getSouthBondVessel()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("northBondVessel", vesselDepartureReport.getNorthBondVessel()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("tiresOnDeck", vesselDepartureReport.getTiresOnDeck()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("berthToBerthShifting", vesselDepartureReport.getBerthToBerthShifting()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("hatchCoverCbmM3", vesselDepartureReport.getHatchCoverCbmM3()); // ADDED BY PRATHAP
			vesselDepartureReportMap.put("fuelPriceForMgo", vesselDepartureReport.getFuelPriceForMgo()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("lashingUnlashingCtnr", vesselDepartureReport.getLashingUnlashingCtnr()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("noOfOvertimeHatchesShift1", vesselDepartureReport.getNoOfOvertimeHatchesShift1()); // ADDED BY JAWAHIR			
			vesselDepartureReportMap.put("noOfOvertimeHatchesShift2", vesselDepartureReport.getNoOfOvertimeHatchesShift2()); // ADDED BY JAWAHIR			
			vesselDepartureReportMap.put("noOfOvertimeHatchesShift3", vesselDepartureReport.getNoOfOvertimeHatchesShift3()); // ADDED BY JAWAHIR			
			vesselDepartureReportMap.put("noOfOvertimeHatchesShift4", vesselDepartureReport.getNoOfOvertimeHatchesShift4()); // ADDED BY JAWAHIR			
			vesselDepartureReportMap.put("hatchCoverOvertimeShift", String.join(",", vesselDepartureReport.getHatchCoverOvertimeShift())); // ADDED BY JAWAHIR

			vesselDepartureReportMap.put("bunkerSupplyDate", vesselDepartureReport.getBunkerSupplyDate());
			vesselDepartureReportMap.put("bunkerSupplyFoQty", vesselDepartureReport.getBunkerSupplyFoQty());
			vesselDepartureReportMap.put("bunkerSupplyDoQty", vesselDepartureReport.getBunkerSupplyDoQty());
			vesselDepartureReportMap.put("bunkerSupplyDoDate", vesselDepartureReport.getBunkerSupplyDoDate());

			// 2. Vessel Ready for Sailing (3 new beans - Date is already mapped as vesselReadyForSail)
			vesselDepartureReportMap.put("vesselReadyForSailFoQty", vesselDepartureReport.getVesselReadyForSailFoQty());
			vesselDepartureReportMap.put("vesselReadyForSailDoQty", vesselDepartureReport.getVesselReadyForSailDoQty());
			vesselDepartureReportMap.put("vesselReadyForSailDoDate", vesselDepartureReport.getVesselReadyForSailDoDate());

			// 3. Pilot on Board for Sailing (3 new beans - Date is already mapped as pobForSailing)
			vesselDepartureReportMap.put("pobForSailingFoQty", vesselDepartureReport.getPobForSailingFoQty());
			vesselDepartureReportMap.put("pobForSailingDoQty", vesselDepartureReport.getPobForSailingDoQty());
			vesselDepartureReportMap.put("pobForSailingDoDate", vesselDepartureReport.getPobForSailingDoDate());

			// 4. Vessel unberthed (3 new beans - Date is already mapped as vesselUnberthed)
			vesselDepartureReportMap.put("vesselUnberthedFoQty", vesselDepartureReport.getVesselUnberthedFoQty());
			vesselDepartureReportMap.put("vesselUnberthedDoQty", vesselDepartureReport.getVesselUnberthedDoQty());
			vesselDepartureReportMap.put("vesselUnberthedDoDate", vesselDepartureReport.getVesselUnberthedDoDate());

			// 5. BOSP (4 new beans)
			vesselDepartureReportMap.put("bospDate", vesselDepartureReport.getBospDate());
			vesselDepartureReportMap.put("bospFoQty", vesselDepartureReport.getBospFoQty());
			vesselDepartureReportMap.put("bospDoQty", vesselDepartureReport.getBospDoQty());
			vesselDepartureReportMap.put("bospDoDate", vesselDepartureReport.getBospDoDate());
			
			namedParameterJdbcTemplate.update(VesselDepartureReportQueryUtil.UPDATE_VESSEL_DEPARTURE_REPORT, vesselDepartureReportMap);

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
			jdbcTemplate.update(VesselDepartureReportQueryUtil.DELETE_VESSEL_ROB_BUNKER, vesselDepartureReport.getDepartureId());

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
				jdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_DEPARTURE_ROB_DTL, vesselDepartureReport.getDepartureId(), bunkerType.getBunkerId(), robArrival,
						bunkerDeparture, bunkerReceived);

				UserLog userLog = userlogDao.userLogForInsert(bunkerType, vesselDepartureReport.getDepartureId() + ',' + bunkerType.getBunkerId(),
						vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselDepartureReport.getDepartureId());
			}

			List<DepartureCraneBean> oldCraneList = getCraneList(vesselDepartureReport.getDepartureId());

			jdbcTemplate.update(VesselDepartureReportQueryUtil.DELETE_VESSEL_CRANES, vesselDepartureReport.getDepartureId());

			for (DepartureCraneBean craneBean : oldCraneList) {
				craneBean.setDepartureId(vesselDepartureReport.getDepartureId());
				UserLog userLog = userlogDao.userLogForDelete(craneBean, vesselDepartureReport.getDepartureId(), vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForDelete(craneBean, userLog, vesselDepartureReport.getDepartureId());
			}

			List<DepartureCraneBean> craneList = vesselDepartureReport.getCraneList();
			for (DepartureCraneBean craneBean : craneList) {
				craneBean.setDepartureId(vesselDepartureReport.getDepartureId());
				jdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_DEPARTURE_CRANE_DTL, vesselDepartureReport.getDepartureId(), craneBean.getSlNo(),
						craneBean.getCraneHours(), craneBean.getCraneMins());

				UserLog userLog = userlogDao.userLogForInsert(craneBean, vesselDepartureReport.getDepartureId(), vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(craneBean, userLog, vesselDepartureReport.getDepartureId());
			}
			
			List<MiscellaneousBean> oldMiscelList = getmiscelList(vesselDepartureReport.getDepartureId());

			jdbcTemplate.update(VesselDepartureReportQueryUtil.DELETE_VESSEL_MISCELL, vesselDepartureReport.getDepartureId());

			for (MiscellaneousBean miscelList : oldMiscelList) {
				miscelList.setDepartureId(vesselDepartureReport.getDepartureId());
				/*UserLog userLog = userlogDao
						.userLogForDelete(miscelList, vesselDepartureReport.getDepartureId(), vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForDelete(miscelList, userLog, vesselDepartureReport.getDepartureId());*/
			}
			
			int countdeparturecr = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.COUNT_DEPARTURE_MISCELL_DTL_CR, Integer.class, vesselDepartureReport.getDepartureId());
            
			List<MiscellaneousBean> miscelList = new ArrayList<>();
			
			if(countdeparturecr > 0 && vesselDepartureReport.getMiscelListCr() != null) {
				miscelList = vesselDepartureReport.getMiscelListCr();
			} else {
				miscelList = vesselDepartureReport.getMiscelList();
			}
			for (MiscellaneousBean miscelBean : miscelList) {
				miscelBean.setDepartureId(vesselDepartureReport.getDepartureId());
				
				departuredesdetailid = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.INSERT_DEPARTURE_MISCELL_DTL, new Object[] {miscelBean.getDescription(),vesselDepartureReport.getDepartureId(),
						 miscelBean.getCost(), miscelBean.getCurrency(),miscelBean.getExChange(),miscelBean.getAmount(),miscelBean.getCostType(),miscelBean.getRemarks()}, String.class);
              

			//	jdbcTemplate.update(VesselDepartureReportQueryUtil.UPDATE_DEPARTURE_MISC_FILES, new Object[] { departuredesdetailid,miscelBean.getDepartureDetailId(),miscelBean.getDepartureId()});
				
				desdetailid.add(departuredesdetailid);
			}

			if (vesselDepartureReport.getAdditionalTugUsed().equalsIgnoreCase("YES") && vesselDepartureReport.getTugsMand() != null) {

				jdbcTemplate.update(VesselDepartureReportQueryUtil.UPDATE_TUGS_Mandatory,
						vesselDepartureReport.getTugsMand().getMandTugsUsed(),
						vesselDepartureReport.getTugsMand().getIsBowThrustOpr(),
						vesselDepartureReport.getTugsMand().getBowThrustUsed(),
						vesselDepartureReport.getTugsMand().getMandRemarks(),vesselDepartureReport.getDepartureId());

			}
			
			resultBean.setSuccess(true);
			resultBean.setDepartureDesDetailId(desdetailid);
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
	public String checkarrivaldtlisthere(VesselDepartureReportBean vesselDepartureReport) {
		String alertMsg = "";
		try {
			boolean flag = false;
			String vesselCode = "";
			try {
				vesselCode = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.getVessel, String.class, vesselDepartureReport.getVesselCode());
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
				int voyageExists = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.getVoyageCode, Integer.class, vesselDepartureReport.getVoyageId().trim());
				if (voyageExists > 0) {
					flag = true;
				} else {
					flag = false;
					alertMsg = "The voyage code " + vesselDepartureReport.getVoyageId() + " is not available. " + "Excel file cannot be uploaded";
				}
			}

			if (flag) {

				int polCount = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.checkPolPod, Integer.class, vesselDepartureReport.getVoyageId().trim(),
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
				int polSeqCount = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.checkPolseq, Integer.class, vesselDepartureReport.getVoyageId().trim(),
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
	public boolean isthereinArrival(VesselDepartureReportBean vesselDepartureReport) {
		int arrivalcount = 0;
		boolean isthereinarrival = false;
		try {
			int portSeq = 0;
			if (vesselDepartureReport.getPortSeq() != null && !vesselDepartureReport.getPortSeq().isEmpty()) {
				portSeq = Integer.parseInt(vesselDepartureReport.getPortSeq().trim());
			}
			arrivalcount = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.arrivalisthere, Integer.class, vesselDepartureReport.getVoyageId().trim(),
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
	public boolean getcheckrecordexists(VesselDepartureReportBean vesselDepartureReport) {
		boolean alreadyexist = true;
		try {
			int arrivalcount = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.alreadyexists, Integer.class, vesselDepartureReport.getVoyageId(),
					vesselDepartureReport.getPortCode(), vesselDepartureReport.getPortSeq());
			if (arrivalcount == 0) {
				alreadyexist = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alreadyexist;
	}

	private String totalUnBerthingHourMins(VesselDepartureReportBean vesselDepartureReport) {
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
	public double getArrivalRobQuantity(VesselDepartureReportBean vesselDepartureReport) {
		double robQuantity = 0;
		try {
			robQuantity = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_ROB_QUANTITY, Double.class, vesselDepartureReport.getVoyageId(),
					vesselDepartureReport.getPortSeq());
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return robQuantity;
	}

	@Override
	public VesselDepartureReportBean getVesselDepartureReportFromSPCA(VesselDepartureReportBean departureReport1) {
		VesselDepartureReportBean departureReport = new VesselDepartureReportBean();
		try {
			String voyageNo = "";
			if (departureReport1.getVoyageId() != null && !departureReport1.getVesselCode().trim().isEmpty()) {
				String voyageArr[] = departureReport1.getVoyageId().split("-");
				voyageNo = voyageArr[1];
			}
			System.out.println(departureReport1.getVesselCode() + " " + departureReport1.getVoyageId() + "=" + departureReport1.getPortCode());

			departureReport = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DEPATURE_FROM_SPCA, new Object[] { departureReport1.getVesselCode(), voyageNo,
					voyageNo, departureReport1.getPortCode() }, new BeanPropertyRowMapper<>(VesselDepartureReportBean.class));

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
			String checkEstimateApproved = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.checkEstimateApproved, String.class, arrivalId);
			if (checkEstimateApproved == null) {
				alertMsg = "P";
			} else {
				alertMsg = checkEstimateApproved;
			}
			
			//check excluded voyage
			Integer exclude_check = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.CHECK_EXCLUDE, Integer.class, arrivalId);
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
	public VesselDepartureReportResultBean checkArrival(VesselDepartureReportBean bean) {
		VesselDepartureReportResultBean resultBean = new VesselDepartureReportResultBean();
		resultBean.setSuccess(false);
		int count = 0;
		try {
			String port = bean.getPort();
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				bean.setPortCode(portValues[1]);
				bean.setPortSeq(portValues[0]);
			}
			count = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.CHECK_COUNT_ARR_DT, Integer.class, bean.getVoyageId(),bean.getPortCode(), bean.getPortSeq());
			if (count > 0) {
				resultBean.setSuccess(jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.CHECK_ARR_DT, Boolean.class, bean.getDepartureDate(), bean.getVoyageId(),
					bean.getPortCode(), bean.getPortSeq()));
			} else {
				resultBean.setSuccess(false);
			}
		} catch (EmptyResultDataAccessException ex) {
			resultBean.setSuccess(false);
		}
		return resultBean;
	}

	@Override
	public VesselDepartureReportResultBean resendMail(Integer crreqid, HttpServletRequest request) {
		System.out.println("resendMail DAO");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();

		VesselDepartureReportBean bean = new VesselDepartureReportBean();

		String http = "http";
		String host = "localhost";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";

		bean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselDepartureReportBean.class));

		String level = "";

		try {

			try {

				String toMail = null;
				String bccMail = null;
//				String ccMail = null;
				String agentName = "";
				String deptName = "";
				String url = "";
				String url1 = "";
				Email email = new Email();

				url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/departurereport/approveLevel1?id=" + crreqid;

				url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/departurereport/rejectLevel1?id=" + crreqid;

				toMail = "appsupport@marsaocean.com";
				bccMail = "support@paragondynamics.in"; 

				String sFromAddress = "support@paragondynamics.in";

 
				email.setFromEmailAddress(sFromAddress);
				String[] toEmailIds = toMail.split(",");
				String[] bccEmailIds = bccMail.split(",");

 				email.setToEmailAddress(toEmailIds);
				email.setBccEmailAddress(bccEmailIds);
 				email.setSubject("First Level Request Approval for Departure Report");
				StringBuffer sb = new StringBuffer();

				sb.append("<html><body>"); 

				sb.append("<div>Hi,</div><br>");

				sb.append("<div style=\"width:100%\">Departure Report Details for your Approval" + "</b></div><br><br>");

				sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
				sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure id</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure Date</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence </td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
						+ "Action</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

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
				count = jdbcTemplate.update(VesselDepartureReportQueryUtil.UPDATE_APROVE_STATUS_PENDING_for_level, new Object[] { crreqid });

			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselDepartureReportResultBean;

	}

	@Override
	public VesselDepartureReportResultBean sendMail(VesselDepartureReportBean departureReport, HttpServletRequest request) {
		System.out.println("sendMail DAO");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();

		VesselDepartureReportBean bean = new VesselDepartureReportBean();

		String http = "http";
		String host = "localhost";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";

		Integer crreqid = departureReport.getCrreqid();
		try {
		bean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselDepartureReportBean.class));
		} catch (EmptyResultDataAccessException e) {

		}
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
				
				url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/departurereport/approveLevel1?id=" + crreqid;

				url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/departurereport/rejectLevel1?id=" + crreqid;

				toMail = "appsupport@marsaocean.com";
				bccMail = "support@paragondynamics.in"; 

				String sFromAddress = "support@paragondynamics.in";

 
				email.setFromEmailAddress(sFromAddress);
				String[] toEmailIds = toMail.split(",");
				String[] bccEmailIds = bccMail.split(",");

 				email.setToEmailAddress(toEmailIds);
				email.setBccEmailAddress(bccEmailIds);
 				email.setSubject("Request Approval for Departure Report");//First Level 
				StringBuffer sb = new StringBuffer();

				sb.append("<html><body>"); 
 
				sb.append("<div>Hi,</div><br>");

				sb.append("<div style=\"width:100%\">Departure Report Details for your Approval" + "</b></div><br><br>");

				sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
				sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure id</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure Date</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence </td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Requested By</td>"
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
				count = jdbcTemplate.update(VesselDepartureReportQueryUtil.UPDATE_APROVE_STATUS_PENDING_for_level, new Object[] { crreqid });

			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselDepartureReportResultBean;

	}

	/**
	 * Raises the "departure entered late" alert for a departure record that has just been created. Nothing is sent
	 * when the record was keyed in within the configured threshold of the sailing date - the query itself decides
	 * that and returns no row. The whole method is defensive: an alert must never fail the departure save.
	 */
	@Override
	public void sendDepartureDelayAlert(String departureId) {

		if (departureId == null || departureId.trim().isEmpty()) {
			return;
		}

		try {

			int thresholdHours = DEFAULT_DEPARTURE_DELAY_THRESHOLD_HOURS;
			try {
				if (ConfigurationProps.departureDelayAlertThresholdHours != null
						&& !ConfigurationProps.departureDelayAlertThresholdHours.trim().isEmpty()) {
					thresholdHours = Integer.parseInt(ConfigurationProps.departureDelayAlertThresholdHours.trim());
				}
			} catch (NumberFormatException e) {
				e.printStackTrace();
			}

			DepartureDelayAlertBean alert = null;
			try {
				alert = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.SELECT_DEPARTURE_DELAY_ALERT, new Object[] { departureId, thresholdHours },
						new BeanPropertyRowMapper<>(DepartureDelayAlertBean.class));
			} catch (EmptyResultDataAccessException e) {
				return; // entered within the threshold, or no sailing date keyed in - no alert due
			}

			String toMail = ConfigurationProps.departureDelayAlertToMail;
			if (toMail == null || toMail.trim().isEmpty()) {
				return;
			}
			List<String> toEmailIds = new ArrayList<>();
			for (String id : toMail.split(",")) {
				if (!id.trim().isEmpty()) {
					toEmailIds.add(id.trim());
				}
			}
			if (toEmailIds.isEmpty()) {
				return;
			}

			String fromMail = "support@paragondynamics.in";
			String subject = "Departure Entry Delay Alert - " + alert.getVesselName() + " / " + alert.getVoyageId() + " - entered " + alert.getDelayHours()
					+ " hrs after " + alert.getSailingDateType();

			Email email = new Email();
			email.setFromEmailAddress(fromMail);
			email.setToEmailAddress(toEmailIds.toArray(new String[toEmailIds.size()]));
			email.setSubject(subject);

			String headerStyle = "padding: 10px; background-color: #42A5F5;";
			String cellStyle = "padding: 6px;font-size: 14px;text-align: center;color: #000;";

			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");
			sb.append("<div>Hi,</div><br>");
			sb.append("<div style=\"width:100%\">The departure below was entered in the system more than " + thresholdHours + " hours after its sailing date ("
					+ alert.getSailingDateType() + ").</div><br>");

			sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
			sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
					+ "<td style=\"" + headerStyle + "\">Vessel</td>"
					+ "<td style=\"" + headerStyle + "\">Voyage</td>"
					+ "<td style=\"" + headerStyle + "\">Sector Name</td>"
					+ "<td style=\"" + headerStyle + "\">Port</td>"
					+ "<td style=\"" + headerStyle + "\">Created Date &amp; Time</td>"
					+ "<td style=\"" + headerStyle + "\">Sailing Date (" + alert.getSailingDateType() + ")</td>"
					+ "<td style=\"" + headerStyle + "\">Delay (Hrs)</td>" + "</tr></tbody>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"" + cellStyle + "\">" + nullToBlank(alert.getVesselName()) + "</td>";
			sTrHtml += "<td style=\"" + cellStyle + "\">" + nullToBlank(alert.getVoyageId()) + "</td>";
			sTrHtml += "<td style=\"" + cellStyle + "\">" + nullToBlank(alert.getSectorName()) + "</td>";
			sTrHtml += "<td style=\"" + cellStyle + "\">" + nullToBlank(alert.getPortName()) + "</td>";
			sTrHtml += "<td style=\"" + cellStyle + "\">" + nullToBlank(alert.getCreatedDate()) + "</td>";
			sTrHtml += "<td style=\"" + cellStyle + "\">" + nullToBlank(alert.getSailingDate()) + "</td>";
			sTrHtml += "<td style=\"" + cellStyle + "\">" + nullToBlank(alert.getDelayHours()) + "</td>";
			sTrHtml += "</tr> ";
			sb.append(sTrHtml);
			sb.append("</tbody>");
			sb.append("</table>");

			sb.append("<br>");
			sb.append("<div>Departure Id : " + nullToBlank(alert.getDepartureId()) + "</div>");
			sb.append("<div>Entered By : " + nullToBlank(alert.getCreatedBy()) + "</div>");
			sb.append("<br>");
			sb.append("<div>This is a system generated mail.</div>");
			sb.append("</body></html>");

			email.setBodyHtml(sb.toString());

			MailUtility.sendMail(email, "");

			// Written only after a successful send. This alert fires on save rather than on a cron, so it has no
			// schedulerinfo row to stamp - schedule_mail_log is the only trail that it actually went out.
			try {
				jdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_MAIL_LOG, new Object[] { subject, fromMail, toMail });
			} catch (Exception e) {
				e.printStackTrace();
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String nullToBlank(String value) {
		return value == null ? "" : value;
	}

	@Override
	public VesselDepartureReportResultBean approve1(Integer crreqid, HttpServletRequest request) {
		System.out.println("approve1 DAO");
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();

		VesselDepartureReportBean bean = new VesselDepartureReportBean();

		boolean isSuccess = false;

		String http = "http";
		String host = "80.227.247.14";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";
		String level = " - Second Level";

		bean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselDepartureReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());

		try {

			String status = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.LEVEL1_APPROVE_STATUS, new Object[] { crreqid }, String.class);

			if (status.equalsIgnoreCase("Pending")) {

				try {
					
					/*
					 * 
					 * String url = request.getScheme() + "://" +
					 * request.getServerName() + ":" + request.getServerPort() +
					 * "/MARSALINER/app/operations/departurereport/approveLevel2?id=" +
					 * crreqid;
					 * 
					 * String url1 = request.getScheme() + "://" +
					 * request.getServerName() + ":" + request.getServerPort() +
					 * "/MARSALINER/app/operations/departurereport/rejectLevel2?id=" +
					 * crreqid;
					 * 
					 */
					

					String toMail = null;
					String bccMail = null;
//					String ccMail = null;
					Email email = new Email();

					toMail = "appsupport@marsaocean.com";
					bccMail = "support@paragondynamics.in";
//					ccMail = "support@paragondynamics.in";

					String sFromAddress = "support@paragondynamics.in";

					email.setFromEmailAddress(sFromAddress);

					String[] toEmailIds = toMail.split(",");
					String[] bccEmailIds = bccMail.split(",");
//					String[] ccEmailIds = { ccMail };
					email.setToEmailAddress(toEmailIds);
					email.setBccEmailAddress(bccEmailIds);
//					email.setCcEmailAddress(ccEmailIds);

					email.setSubject("Second Level Request Approval for Departure Report");
					StringBuffer sb = new StringBuffer();

					sb.append("<html><body>");

					/*sb.append("<div>From : " + sFromAddress + "</div><br>");

					sb.append("<div>To : " + toMail + "</div><br>");

					sb.append("<div>CC : sgopes@gmail.com</div><br><br>");
*/
					sb.append("<div>Hi,</div><br>");

					sb.append("<div style=\"width:100%\">Departure Report Details for your Approval" + "</b></div><br><br>");

					sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
					sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure id</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure Date</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence </td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
							+ "Action</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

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

					} catch (Exception e) {

					}

					int count = 0;
					count = jdbcTemplate.update(VesselDepartureReportQueryUtil.APROVE_STATUS_LEVEL1, new Object[] { crreqid });
					count = jdbcTemplate.update(VesselDepartureReportQueryUtil.UPDATE_APROVE_STATUS_PENDING, new Object[] { crreqid });
					
					
					
					/*
					 * ////Adding code - change 2 count =
					 * jdbcTemplate.update(VesselDepartureReportQueryUtil.
					 * UPDATE_APROVE_STATUS, new Object[] { crreqid }); count =
					 * jdbcTemplate.update(VesselDepartureReportQueryUtil.
					 * APROVE_STATUS_LEVEL2, new Object[] { crreqid });
					 * 
					 * if (count > 0) {
					 * vesselDepartureReportResultBean.setSuccess(true);
					 * 
					 * } else {
					 * vesselDepartureReportResultBean.setSuccess(false); }
					 * VesselDepartureReportBean editbean = new
					 * VesselDepartureReportBean(); editbean =
					 * getVesselDepartureReportcrreq(bean.getDeparture_id());
					 * 
					 * vesselDepartureReportResultBean =
					 * updateVesslDepartureReport(editbean);
					 * 
					 * vesselDepartureReportResultBean.setVoyage_id(bean.
					 * getVoyageId());
					 * vesselDepartureReportResultBean.setVessel_code(bean.
					 * getVesselCode());
					 * agencyTariffDetailDAO.refreshData(bean.getVoyageId(),
					 * "YES");
					 * 
					 */
					

					vesselDepartureReportResultBean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
				}

			} else {

				if (status.equalsIgnoreCase("Level One Approved")) {

					//vesselDepartureReportResultBean.setErrorMessage("Already Approved");
				} else {

					//vesselDepartureReportResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselDepartureReportResultBean;
	}

	@Override
	public VesselDepartureReportResultBean approveLevel1(Integer crreqid, HttpServletRequest request) {
		System.out.println("approveLevel1 DAO");
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();

		VesselDepartureReportBean bean = new VesselDepartureReportBean();

		boolean isSuccess = false;

		String http = "http";
		String host = "80.227.247.14";
		String port = "8080";
		String approve = "Approve";
		String reject = "Reject";
		String level = " - Second Level";

		bean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselDepartureReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());

		try {

			String status = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.LEVEL1_APPROVE_STATUS, new Object[] { crreqid }, String.class);

			if (status.equalsIgnoreCase("Pending")) {

 
				try {

					 

					String toMail = null;
					String bccMail = null;
 					Email email = new Email();

					toMail = "appsupport@marsaocean.com";
					bccMail = "support@paragondynamics.in"; 

					String sFromAddress = "support@paragondynamics.in";

 
					email.setFromEmailAddress(sFromAddress);

					String[] toEmailIds = toMail.split(",");
					String[] bccEmailIds = bccMail.split(",");
 					email.setToEmailAddress(toEmailIds);
					email.setBccEmailAddress(bccEmailIds);
  

					email.setSubject("Second Level Request Approval for Departure Report");
					StringBuffer sb = new StringBuffer();

					sb.append("<html><body>"); 
 
					sb.append("<div>Hi,</div><br>");

					sb.append("<div style=\"width:100%\">Departure Report Details for your Approval" + "</b></div><br><br>");

					sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
					sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure id</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure Date</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence </td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
							+ "Action</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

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
 					sTrHtml += "\">"
							+ approve
							+ "</a></button>&nbsp;&nbsp;&nbsp;<button style=\"background-color: #f44336;  border: none; color: white; padding: 8px 8px; text-align: center; text-decoration: none; display: inline-block; font-size: 16px; margin: 4px 2px; cursor: pointer;\"><a style=\"text-decoration:none; color: blue;\" href=\"";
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

			 
					} catch (Exception e) {

					}

					int count = 0;
					count = jdbcTemplate.update(VesselDepartureReportQueryUtil.APROVE_STATUS_LEVEL1, new Object[] { crreqid });
					count = jdbcTemplate.update(VesselDepartureReportQueryUtil.UPDATE_APROVE_STATUS_PENDING, new Object[] { bean.getCntype(), bean.getRemarks_first_approval(),
							bean.getCost(), crreqid }); 
					

					vesselDepartureReportResultBean.setSuccess(true);
				} catch (Exception e) {
					e.printStackTrace();
				}

			} else {

				if (status.equalsIgnoreCase("Level One Approved")) {

					//vesselDepartureReportResultBean.setErrorMessage("Already Approved");
				} else {

					//vesselDepartureReportResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselDepartureReportResultBean;
	}

	@Override
	public VesselDepartureReportResultBean rejectLevel1(Integer crreqid, HttpServletRequest request) {
		System.out.println("rejectLevel1 DAO");
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();

		VesselDepartureReportBean bean = new VesselDepartureReportBean();

		bean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselDepartureReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());

		try {

			if (bean.getLevel1Approval().equalsIgnoreCase("Pending")) {

				int count = 0;

				count = jdbcTemplate.update(VesselDepartureReportQueryUtil.UPDATE_REJECT_STATUS, new Object[] { crreqid });

				int count1 = 0;
				count1 = jdbcTemplate.update(VesselDepartureReportQueryUtil.REJECT_STATUS_LEVEL1, new Object[] { crreqid });

				if (count > 0) {
					vesselDepartureReportResultBean.setSuccess(true);

				} else {
					vesselDepartureReportResultBean.setSuccess(false);
				}
			} else {

				if (bean.getLevel1Approval().equalsIgnoreCase("Level One Approved")) {

					//vesselDepartureReportResultBean.setErrorMessage("Already Approved");
				} else {

					//vesselDepartureReportResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselDepartureReportResultBean;
	}

	@Override
	public VesselDepartureReportResultBean reject1(Integer crreqid, HttpServletRequest request) {
		System.out.println("reject1 DAO");
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();

		VesselDepartureReportBean bean = new VesselDepartureReportBean();

		bean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselDepartureReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());

		try {

			if (bean.getLevel1Approval().equalsIgnoreCase("Pending")) {

				int count = 0;

				count = jdbcTemplate.update(VesselDepartureReportQueryUtil.UPDATE_REJECT_STATUS, new Object[] { crreqid });

				int count1 = 0;
				count1 = jdbcTemplate.update(VesselDepartureReportQueryUtil.REJECT_STATUS_LEVEL1, new Object[] { crreqid });

				if (count > 0) {
					vesselDepartureReportResultBean.setSuccess(true);

				} else {
					vesselDepartureReportResultBean.setSuccess(false);
				}
			} else {

				if (bean.getLevel1Approval().equalsIgnoreCase("Level One Approved")) {

					//vesselDepartureReportResultBean.setErrorMessage("Already Approved");
				} else {

					//vesselDepartureReportResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselDepartureReportResultBean;
	}

	@Override
	public VesselDepartureReportResultBean reject2(Integer crreqid, HttpServletRequest request) {
		System.out.println("reject2 DAO");
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();

		VesselDepartureReportBean bean = new VesselDepartureReportBean();

		VesselDepartureReportBean editbean = new VesselDepartureReportBean();

		bean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselDepartureReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());

		try {

			int count1 = 0;
			if (bean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				count1 = jdbcTemplate.update(VesselDepartureReportQueryUtil.REJECT_STATUS_LEVEL2, new Object[] { bean });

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

	@Override
	public VesselDepartureReportResultBean approve2(Integer crreqid, HttpServletRequest request) {
		System.out.println("approve2 DAO");
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();

		VesselDepartureReportBean bean = new VesselDepartureReportBean();
		VesselDepartureReportBean editbean = new VesselDepartureReportBean();

		bean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselDepartureReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());

		try {

			int count = 0;

			if (bean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				count = jdbcTemplate.update(VesselDepartureReportQueryUtil.UPDATE_APROVE_STATUS, new Object[] { crreqid });
				count = jdbcTemplate.update(VesselDepartureReportQueryUtil.APROVE_STATUS_LEVEL2, new Object[] { crreqid });

				if (count > 0) {
					vesselDepartureReportResultBean.setSuccess(true);

				} else {
					vesselDepartureReportResultBean.setSuccess(false);
				}
				editbean = getVesselDepartureReportcrreq(bean.getDeparture_id(),crreqid);

				vesselDepartureReportResultBean = updateVesslDepartureReport(editbean);

				vesselDepartureReportResultBean.setVoyage_id(bean.getVoyageId());
				vesselDepartureReportResultBean.setVessel_code(bean.getVesselCode());
				agencyTariffDetailDAO.refreshData(bean.getVoyageId(), "YES");
				//THCestimateEntriesPass(bean.getVoyageId(), bean.getPort(), String.valueOf(bean.getPortSeq()));
				//SlotCostEstimatePass(bean.getVoyageId(), bean.getPort(), String.valueOf(bean.getPortSeq()));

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
	public VesselDepartureReportResultBean approveLevel2(Integer crreqid, HttpServletRequest request) {
		System.out.println("approveLevel2 DAO");
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();

		VesselDepartureReportBean bean = new VesselDepartureReportBean();
		VesselDepartureReportBean editbean = new VesselDepartureReportBean();

		bean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselDepartureReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());

		try {

			int count = 0;

			if (bean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				count = jdbcTemplate.update(VesselDepartureReportQueryUtil.UPDATE_APROVE_STATUS, new Object[] { crreqid });
				count = jdbcTemplate.update(VesselDepartureReportQueryUtil.APROVE_STATUS_LEVEL2, new Object[] { crreqid });
				// count=
				// jdbcTemplate.update(AgentCorrectionQueryUtil.UPDATE_APROVE_STATUS_PENDING,
				// new Object[] {agentCorrectionId});

				if (count > 0) {
					vesselDepartureReportResultBean.setSuccess(true);

				} else {
					vesselDepartureReportResultBean.setSuccess(false);
				}
				editbean = getVesselDepartureReportcrreq(bean.getDeparture_id(),crreqid);

				vesselDepartureReportResultBean = updateVesslDepartureReport(editbean);

				vesselDepartureReportResultBean.setVoyage_id(bean.getVoyageId());
				vesselDepartureReportResultBean.setVessel_code(bean.getVesselCode());
				agencyTariffDetailDAO.refreshData(bean.getVoyageId(), "YES");
				//THCestimateEntriesPass(bean.getVoyageId(), bean.getPort(), String.valueOf(bean.getPortSeq()));
				//SlotCostEstimatePass(bean.getVoyageId(), bean.getPort(), String.valueOf(bean.getPortSeq()));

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
	public VesselDepartureReportResultBean rejectLevel2(Integer crreqid, HttpServletRequest request) {
		System.out.println("rejectLevel2 DAO");
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();

		VesselDepartureReportBean bean = new VesselDepartureReportBean();

		VesselDepartureReportBean editbean = new VesselDepartureReportBean();

		bean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselDepartureReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());

		try {

			int count1 = 0;
			if (bean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				count1 = jdbcTemplate.update(VesselDepartureReportQueryUtil.REJECT_STATUS_LEVEL2, new Object[] { crreqid });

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

	public VesselDepartureReportBean getVesselDepartureReportcrreq(String vesselDepartureId,Integer crreqid) {
		VesselDepartureReportBean departureReport = null;
		try {
			departureReport = editVesselDepartureReportHeaderCRREQ(vesselDepartureId,crreqid);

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
			List<DepartureCraneBean> craneList = getCraneListcrreq(departureReport.getCrreqid());
			departureReport.setUsedCranes(craneList.size());
			departureReport.setCraneList(craneList);
			List<BunkerTypeBean> bunkerTypeList = getBunkerTypeListcrreq(departureReport.getCrreqid());
			departureReport.setBunkerTypeList(bunkerTypeList);
			
//			List<MiscellaneousBean> miscelList = getmiscelList1(vesselDepartureId);
//			departureReport.setMiscelList(miscelList);
			
			List<MiscellaneousBean> miscelListCr = getmiscelListCr(vesselDepartureId);
			departureReport.setMiscelListCr(miscelListCr);
			
		} catch (Exception ex) {
			ex.printStackTrace();
			throw ex;
		}
		return departureReport;
	}

	@SuppressWarnings("deprecation")
	private VesselDepartureReportBean editVesselDepartureReportHeaderCRREQ(String vesselDepartureId,Integer crreqid) {
		VesselDepartureReportBean departureReport = null;
		try {
			departureReport = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.SELECT_VESSEL_DEPARTURE_BY_DEPARTURE_ID_cr_req1, new BeanPropertyRowMapper<>(
					VesselDepartureReportBean.class), crreqid);
			departureReport.setHatchCoverOvertimeShift(Arrays.asList(departureReport.getHatchCoverOvertimeShiftStr().split(",")));
			int goApprovedcount = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_GO_COUNT, departureReport.getVoyageId());
			int foApprovedcount = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_FO_COUNT, departureReport.getVoyageId());
			if (goApprovedcount > 0) {
				departureReport.setGoStatus("A");
			}
			if (foApprovedcount > 0) {
				departureReport.setFoStatus("A");
			}
			departureReport.setPort(departureReport.getPortSeq().trim() + " - " + departureReport.getPort());
			departureReport.setTugsMand(MandatoryTugs(vesselDepartureId,crreqid));
		} catch (Exception e) {
			throw e;
		}
		return departureReport;
	}

	private List<DepartureCraneBean> getCraneListcrreq(Integer crreqid) {
		List<DepartureCraneBean> craneList = null;
		try {
			craneList = jdbcTemplate.query(VesselDepartureReportQueryUtil.SELECT_DEPARTURE_TOTAL_CRANES_cr_req, new BeanPropertyRowMapper<>(DepartureCraneBean.class), crreqid);
		} catch (Exception e) {
			throw e;
		}
		return craneList;
	}

	private List<BunkerTypeBean> getBunkerTypeListcrreq(Integer crreqid) {
		List<BunkerTypeBean> bunkerTypeList = new ArrayList<>();
		try {
			bunkerTypeList = jdbcTemplate.query(VesselDepartureReportQueryUtil.SELECT_BUNKER_TYPE_BY_DEPARTURE_ID_cr_req, new BeanPropertyRowMapper<>(BunkerTypeBean.class),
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
	 * "MJVPR" + sCurrentYear + "%"; sJVLocn = sLocnName + "JVT"; sJVYear =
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

				String drAccountHead = "", crAccountHead = "", subAcctCode = "";
				if (currentCharterhireAmt - getEstAmt > 0 || currentCharterhireAmt - getEstAmt < 0) {
					if(rows1.getCostType()!=null & rows1.getCostType()!="") {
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
					
//					est.setCharterHireCost(currentCharterhireAmt);
//					est.setCharterHireCostcrt(getEstAmt);
//					est.setCharterHireCostbalance(currentCharterhireAmt - getEstAmt);
//					estimatesResultBean.setEstimates(est);
					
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
		Estimates	est =new Estimates();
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

				String drAccountHead = "", crAccountHead = "", subAcctCode = "";
				if (currentbunkerfoAmt - getEstAmt > 0 || currentbunkerfoAmt - getEstAmt < 0) {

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
//					est.setGasOilCost(currentbunkerfoAmt);
//					est.setGasOilCostcrt(getEstAmt);
//					est.setGasOilCostbalance(currentbunkerfoAmt - getEstAmt);
//					estimatesResultBean.setEstimates(est);

					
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
		DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		EstimatesResultBean	estimatesResultBean =  new EstimatesResultBean();
		List<EstimatesDtlBean> portCostList = new ArrayList<>();
		Estimates est = new Estimates();
		try {
			List<List<Map<String, Object>>> list = new ArrayList<>();
			int portseq = Integer.parseInt(estimates.getPortSeq().trim());
			jdbcTemplate.execute(" set datestyle to DMY");
			String company = jdbcTemplate.queryForObject(EstimatesQueryUtil.GET_COMPANY, String.class, estimates.getVoyageId());
			String query = EstimatesQueryUtil.sgetPortPerformanceNCostNew;
			if (company != null && company.equalsIgnoreCase("C0003")) {
				query = query + " order by vp.voyage_id,vp.PORT_SEQUENCE asc ";
			} else {
				query = query + " and (vp.IS_NEXT_VOYAGE ='N' or vp.IS_NEXT_VOYAGE is null)  order by vp.voyage_id,vp.PORT_SEQUENCE asc ";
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

					String drAccountHead = "", crAccountHead = "", subAcctCode = "";
					if (currentPortAmt - getEstAmt > 0 || currentPortAmt - getEstAmt < 0) {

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

						}
						double bcamount = 0;
						bcamount = currentPortAmt;

						jdbcTemplate.update(EstimatesQueryUtil.updateEstimatesPortCost,
								new Object[] { jvno, bcamount, bcamount, bcamount, estimates.getVoyageId(), pol, pol_seq.trim() });
					*/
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
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		Estimates est = new Estimates();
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

				String drAccountHead = "", crAccountHead = "",subAcctCode="";
				if (currentbunkerfoAmt - getEstAmt > 0 || currentbunkerfoAmt - getEstAmt < 0) {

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
//					est.setFuelOilCost(currentbunkerfoAmt);
//					est.setFuelOilCostcrt(getEstAmt);
//					est.setFuelOilCostbalance(currentbunkerfoAmt - getEstAmt);
//					estimatesResultBean.setEstimates(est);

					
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
	public VesselDepartureReportResultBean editapprove(Integer crreqid) {
		VesselDepartureReportResultBean resultBean = new VesselDepartureReportResultBean();
		VesselDepartureReportBean editbean = new VesselDepartureReportBean();
		VesselDepartureReportBean bean = new VesselDepartureReportBean();

		VesselDepartureReportBean bean1 = null;
		try {

			bean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselDepartureReportBean.class));
			resultBean.setDepartment_id(bean.getDepartureId());
			resultBean.setGetDepartureId(bean.getDeparture_id());
			editbean = getVesselDepartureReportcrreq(bean.getDeparture_id(),crreqid);
			resultBean.setEstatus(bean.getLevel2Approval());
			boolean countStatus = getCountStatus(editbean);
			if (countStatus) {
				editbean.setCountStatus(1);
//				List<List<Integer>> containerList = getContainerList(editbean);
//				editbean.setContainerLoadList(containerList.get(0));
//				editbean.setContainerDischargeList(containerList.get(1));
//				editbean.setContainerBoardList(containerList.get(2));
			}
			resultBean.setNewdepartureReportBean(editbean);

			/*
			 * bean1 = getVesselDepartureReport(bean.getDepartureId());
			 * 
			 * resultBean.setNewdepartureReportBean(bean1);
			 */

			resultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public VesselDepartureReportResultBean approveLevelManual(VesselDepartureReportBean bean, HttpServletRequest request) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		System.out.println("approveLevelManual DAO");
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		VesselDepartureReportBean bean1= new VesselDepartureReportBean();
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


		 bean1 = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS,new Object[] { bean.getCrreqid() }, new BeanPropertyRowMapper<>(VesselDepartureReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());

		try {

			String status = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.LEVEL1_APPROVE_STATUS, new Object[] { bean.getCrreqid() }, String.class);

			if (status.equalsIgnoreCase("Pending")) {

				try {

	

					int count = 0;
					count = jdbcTemplate.update(VesselDepartureReportQueryUtil.APROVE_STATUS_LEVEL1, new Object[] { bean1.getCrreqid() });
					count = jdbcTemplate.update(VesselDepartureReportQueryUtil.UPDATE_APROVE_STATUS_PENDING, new Object[] { bean.getCntype(), bean.getRemarks_first_approval(),
							bean.getCost(), bean.getCrreqid() });

					vesselDepartureReportResultBean.setSuccess(true);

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
					 payer = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_Vendor, new Object[] { vendor }, String.class);
					}catch(EmptyResultDataAccessException e){
						
					}
					try{
					 currency = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_currency, new Object[] { payer }, String.class);
					}catch(EmptyResultDataAccessException e){
						
					}
					try{
					    exchangerate = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.GET_exchangerate, new Object[] { payer }, String.class);
					}catch(org.springframework.dao.EmptyResultDataAccessException e){
					    exchangerate = "1";
					}
					if(exchangerate == null || exchangerate.trim().isEmpty()){
					    exchangerate = "1"; 
					}
					double tcamount = bean.getCost() * Double.parseDouble(exchangerate);
					
					if(bean.getCntype()!=null) {
						String voyageSector = jdbcTemplate.queryForObject(InvoiceGenerateQuery.getVoyageSector,new Object[]{ bean.getVoyageId() },String.class);
						if(bean.getCntype().equalsIgnoreCase("Agent"))
						{
						giDtlBean.setAccountHead("40050003");
						giDtlBean.setNarration("Automation GI from VESSEL Departure");
						giDtlBean.setBcAmount(bean.getCost());
						giDtlBean.setTcAmount(tcamount);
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
						objGeneralInvoiceBean.setSubject("Automation GI from VESSEL Departure");
						objGeneralInvoiceBean.setCurrencyName(currency);
						objGeneralInvoiceBean.setExchangeRate(exchangerate);
						objGeneralInvoiceBean.setVoyage(bean.getVoyageId());
						objGeneralInvoiceBean.setVesselName(bean.getVesselCode());
						objGeneralInvoiceBean.setPol(bean1.getPortCode());
						objGeneralInvoiceBean.setGIDtl(giDtlList);
						if (vesselDepartureReportResultBean.isSuccess() == true) {
							generalInvoiceResultBean = generalInvoiceDao.saveGeneralInvoice(objGeneralInvoiceBean, userDetails.getUserId(), "");
						
						
						
							String InvNo = generalInvoiceResultBean.getCode();
							System.out.println(InvNo);
							
							
							if (InvNo != null){
								generalInvoiceMailSend(InvNo);
								System.out.println("AUTO GI INSERT DONE!");
								
								
							}
							
						
						
						}
						}
					}
					
//					if(bean.getCntype().equalsIgnoreCase("Agent"))
//					{
//					giDtlBean.setAccountHead("40050003");
//					giDtlBean.setNarration("Automation GI from VESSEL Departure");
//					giDtlBean.setBcAmount(bean.getCost());
//					giDtlBean.setTcAmount(bean.getCost());
//					giDtlBean.setSubAccountCode("");
//					giDtlBean.setVoyageCode(bean.getVoyageId());
//					giDtlBean.setSectorCode("");
//					giDtlBean.setVesselCode(bean.getVesselCode());
//					giDtlBean.setVatPerc("0");
//					giDtlBean.setVatAccount("20020028");
//					giDtlList.add(giDtlBean);
//					objGeneralInvoiceBean.setCompanyCode("C0001");
//					objGeneralInvoiceBean.setInvoiceDate(currentdate);
//					objGeneralInvoiceBean.setBlRelated("False");
//					objGeneralInvoiceBean.setCustomerName("C01022");
//					objGeneralInvoiceBean.setMloName(payer);
//					objGeneralInvoiceBean.setQuotationNumber("");
//					objGeneralInvoiceBean.setSubject("Automation GI from VESSEL Departure");
//					objGeneralInvoiceBean.setCurrencyName(currency);
//					objGeneralInvoiceBean.setExchangeRate(exchangerate);
//					objGeneralInvoiceBean.setVoyage(bean.getVoyageId());
//					objGeneralInvoiceBean.setVesselName(bean.getVesselCode());
//					objGeneralInvoiceBean.setGIDtl(giDtlList);
//					if (vesselDepartureReportResultBean.isSuccess() == true) {
//						generalInvoiceResultBean = generalInvoiceDao.saveGeneralInvoice(objGeneralInvoiceBean, userDetails.getUserId(), "");
//					
//					
//					
//						String InvNo = generalInvoiceResultBean.getCode();
//						System.out.println(InvNo);
//						
//						
//						if (InvNo != null){
//							generalInvoiceMailSend(InvNo);
//							System.out.println("AUTO GI INSERT DONE!");
//							
//							
//						}
//						
//					
//					
//					}
//					}
					
					String requestedby = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.getemp, new Object[]{userDetails.getUserId()},(String.class));

					
					
					/*
					 * String url = request.getScheme() + "://" +
					 * request.getServerName() + ":" + request.getServerPort() +
					 * "/MARSALINER/app/operations/departurereport/approveLevel2?id=" +
					 * bean.getCrreqid();
					 * 
					 * String url1 = request.getScheme() + "://" +
					 * request.getServerName() + ":" + request.getServerPort() +
					 * "/MARSALINER/app/operations/departurereport/rejectLevel2?id=" +
					 * bean.getCrreqid();
					 */

					String toMail = null;
					String bccMail = null;
//					String ccMail = null;
					Email email = new Email();

					toMail = "appsupport@marsaocean.com";
					bccMail = "support@paragondynamics.in";
//					ccMail = "support@paragondynamics.in";

					String sFromAddress = "support@paragondynamics.in";

					email.setFromEmailAddress(sFromAddress);

					String[] toEmailIds = toMail.split(",");
					String[] bccEmailIds = bccMail.split(",");
//					String[] ccEmailIds = { ccMail };
					email.setToEmailAddress(toEmailIds);
					email.setBccEmailAddress(bccEmailIds);
//					email.setCcEmailAddress(ccEmailIds);

					email.setSubject("Request Raised for Departure Report");//Second Level 
					StringBuffer sb = new StringBuffer();

					sb.append("<html><body>");

				/*	sb.append("<div>From : " + sFromAddress + "</div><br>");

					sb.append("<div>To : " + toMail + "</div><br>");

					sb.append("<div>CC : sgopes@gmail.com</div><br><br>");*/

					sb.append("<div>Hi,</div><br>");

					sb.append("<div style=\"width:100%\">Departure Report Details for your Approval" + "</b></div><br><br>");

					sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
					sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure id</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure Date</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence </td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Requested By</td>"
							+ "</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

					sb.append("<tbody style=\"background: #efeded;\">");
					String trTag = "";
					String sTrHtml = "<tr>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getDepartureId() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getDepartureDate() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortCode() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortSeq() + "</td>";
					sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVesselName() + "</td>";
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

						MailUtility.sendMail(email, "");

					} catch (Exception e) {

					}
					
					
					
					
					

					/*
					 * 
					 * String url11 = request.getScheme() + "://" +
					 * request.getServerName() + ":" + request.getServerPort() +
					 * "/MARSALINER/app/operations/arrivalreport/approveLevel2?id=" +
					 * bean.getCrreqid(); String url111 = request.getScheme() +
					 * "://" + request.getServerName() + ":" +
					 * request.getServerPort() +
					 * "/MARSALINER/app/operations/arrivalreport/rejectLevel2?id=" +
					 * bean.getCrreqid();
					 * 
					 */
					
					String toMail1 = "";
					String bccMail1 = "";
//					String ccMail1 = null;
					Email email1 = new Email();

					String emp_id = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_Departure_createdBy, new Object[] { bean1.getDepartureId() }, String.class);
					String email_id = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.email_id, new Object[] { emp_id }, String.class);

//					ccMail1 = "support@paragondynamics.in";
//					bccMail1 = "support@paragondynamics.in";
					String sFromAddress1 = "support@paragondynamics.in";

					email1.setFromEmailAddress(sFromAddress1);

					String[] toEmailIds1 = toMail1.split(",");
					String[] bccEmailIds1 = bccMail1.split(",");
//					String[] ccEmailIds1 = { ccMail1 };
					email1.setToEmailAddress(toEmailIds1);
//					email1.setCcEmailAddress(ccEmailIds1);
					email1.setBccEmailAddress(bccEmailIds1);

					email1.setSubject("First Level Approved  for Departure Report");
					StringBuffer sb1 = new StringBuffer();

					sb1.append("<html><body>");

					sb1.append("<div>From : " + sFromAddress1 + "</div><br>");

					sb1.append("<div>To : " + toMail1 + "</div><br>");

					sb1.append("<div>CC : sgopes@gmail.com</div><br><br>");

					sb1.append("<div>Hi,</div><br>");

					sb1.append("<div style=\"width:100%\">First Level Approved for below Departure Report Details." + "</b></div><br><br>");

					sb1.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
					sb1.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure id</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Approved By</td>"
							+ "</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

					sb1.append("<tbody style=\"background: #efeded;\">");
					String trTag1 = "";
					String sTrHtml1 = "<tr>";
					sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getDepartureId()  + "</td>";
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
					
					
					
					
					//Adding Code - change 3
					/*
					 * count =
					 * jdbcTemplate.update(VesselDepartureReportQueryUtil.
					 * UPDATE_APROVE_STATUS, new Object[] { bean.getCrreqid()
					 * }); count =
					 * jdbcTemplate.update(VesselDepartureReportQueryUtil.
					 * APROVE_STATUS_LEVEL2, new Object[] { bean.getCrreqid()
					 * });
					 * 
					 * VesselDepartureReportBean editbean = new
					 * VesselDepartureReportBean(); VesselDepartureReportBean
					 * oldeditbean = new VesselDepartureReportBean();
					 * 
					 * editbean =
					 * getVesselDepartureReportcrreq(bean1.getDeparture_id());
					 * oldeditbean =
					 * getVesselDepartureReport(bean1.getDeparture_id());
					 * oldeditbean.setDepartureIdCR(bean1.getDepartureId());
					 * vesselDepartureReportResultBean =
					 * insertVesselDepartureReportlog(oldeditbean);
					 * vesselDepartureReportResultBean =
					 * updateVesslDepartureReport(editbean);
					 * 
					 * vesselDepartureReportResultBean.setVoyage_id(bean1.
					 * getVoyageId());
					 * vesselDepartureReportResultBean.setVessel_code(bean1.
					 * getVesselName());
					 * vesselDepartureReportResultBean.setPortSeq(bean1.
					 * getPortSeq());
					 * agencyTariffDetailDAO.refreshData(bean1.getVoyageId(),
					 * "YES");
					 */
					
					
				} catch (Exception e) {
					e.printStackTrace();
				}

			} else {

				if (status.equalsIgnoreCase("Level One Approved")) {

					//vesselDepartureReportResultBean.setErrorMessage("Already Approved");
					int count = jdbcTemplate.update(VesselDepartureReportQueryUtil.UPDATE_COST_TYPE, new Object[] { bean.getCntype(), bean.getCost(), bean.getCrreqid() });
				} else {

					//vesselDepartureReportResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselDepartureReportResultBean;
	}

	@Override
	public VesselDepartureReportResultBean rejectLevelManual(VesselDepartureReportBean bean, HttpServletRequest request) {
		System.out.println("rejectLevelManual DAO");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();

		VesselDepartureReportBean bean1 = new VesselDepartureReportBean();

		bean1 = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { bean.getCrreqid() }, new BeanPropertyRowMapper<>(
				VesselDepartureReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean1.getDepartureId());

		try {

			if (bean1.getLevel1Approval().equalsIgnoreCase("Pending")) {

				int count = 0;

				count = jdbcTemplate.update(VesselDepartureReportQueryUtil.UPDATE_REJECT_STATUS, new Object[] { bean1.getCrreqid() });

				int count1 = 0;
				count1 = jdbcTemplate.update(VesselDepartureReportQueryUtil.REJECT_STATUS_LEVEL1, new Object[] { bean1.getCrreqid() });

				String emp_id = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_Departure_createdBy, new Object[] { bean1.getDepartureId() }, String.class);
				String email_id = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.email_id, new Object[] { emp_id }, String.class);

				
				String rejectedby = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.getemp, new Object[]{userDetails.getUserId()},(String.class));

				/*
				 * String url = request.getScheme() + "://" +
				 * request.getServerName() + ":" + request.getServerPort() +
				 * "/MARSALINER/app/operations/arrivalreport/approveLevel2?id=" +
				 * bean.getCrreqid();
				 * 
				 * String url1 = request.getScheme() + "://" +
				 * request.getServerName() + ":" + request.getServerPort() +
				 * "/MARSALINER/app/operations/arrivalreport/rejectLevel2?id=" +
				 * bean.getCrreqid();
				 */
				String toMail = null;
				String bccMail = null;
//				String ccMail = null;
				Email email = new Email();
 
 
				String sFromAddress = "support@paragondynamics.in";

				email.setFromEmailAddress(sFromAddress);

				String[] toEmailIds = toMail.split(",");
				String[] bccEmailIds = bccMail.split(",");
//				String[] ccEmailIds = { ccMail };
				email.setToEmailAddress(toEmailIds);
//				email.setCcEmailAddress(ccEmailIds);
				email.setBccEmailAddress(bccEmailIds);

				email.setSubject("First Level Rejected  for Departure Report");
				StringBuffer sb = new StringBuffer();

				sb.append("<html><body>");

				/*sb.append("<div>From : " + sFromAddress + "</div><br>");

				sb.append("<div>To : " + toMail + "</div><br>");

				sb.append("<div>CC : sgopes@gmail.com</div><br><br>");*/

				sb.append("<div>Hi,</div><br>");

				sb.append("<div style=\"width:100%\">First Level Rejected for the below Departure Report Details" + "</b></div><br><br>");

				sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
				sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure id</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Rejected By</td>"
						+ "</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

				sb.append("<tbody style=\"background: #efeded;\">");
				String trTag = "";
				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getDepartureId() + "</td>";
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

					//MailUtility.sendMail(email, "");

				} catch (Exception e) {

				}
				
				
				if (count > 0) {
					vesselDepartureReportResultBean.setSuccess(true);

				} else {
					vesselDepartureReportResultBean.setSuccess(false);
				}
			} else {

				if (bean1.getLevel1Approval().equalsIgnoreCase("Level One Approved")) {

					//vesselDepartureReportResultBean.setErrorMessage("Already Approved");
				} else {

					//vesselDepartureReportResultBean.setErrorMessage("Already Rejected");
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselDepartureReportResultBean;
	}

	@Override
	public VesselDepartureReportResultBean approveLevel2Manual(VesselDepartureReportBean bean, VesselDepartureReportBean bean2, HttpServletRequest request) { 
		System.out.println("approveLevel2Manual DAO");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();

		VesselDepartureReportBean editbean = new VesselDepartureReportBean();
		VesselDepartureReportBean bean1 = new VesselDepartureReportBean();
		
		VesselDepartureReportBean oldeditbean = new VesselDepartureReportBean();

		bean1 = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { bean.getCrreqid() }, new BeanPropertyRowMapper<>(
				VesselDepartureReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());

		try {

			int count = 0;
			String status = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.LEVEL2_APPROVE_STATUS, new Object[] { bean.getCrreqid() }, String.class);

			if (status.equalsIgnoreCase("Pending")) {
				
				String approvedby = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.getemp, new Object[]{userDetails.getUserId()},(String.class));


				count = jdbcTemplate.update(VesselDepartureReportQueryUtil.UPDATE_APROVE_STATUS, new Object[] { bean.getCrreqid() });
				count = jdbcTemplate.update(VesselDepartureReportQueryUtil.APROVE_STATUS_LEVEL2, new Object[] { bean.getCrreqid() });

				String emp_id = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_Departure_createdBy, new Object[] { bean1.getDepartureId() }, String.class);
				String email_id = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.email_id, new Object[] { emp_id }, String.class);


				
				String url11 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/arrivalreport/approveLevel2?id="
						+ bean.getCrreqid();

				String url111 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/arrivalreport/rejectLevel2?id="
						+ bean.getCrreqid();

				String toMail1 = null;
				String bccMail1 = null;
//				String ccMail1 = null;
				Email email1 = new Email();

				toMail1 = "appsupport@marsaocean.com"+","+userDetails.getEmail()+","+email_id;
//				ccMail1 = "support@paragondynamics.in";
				bccMail1 = "support@paragondynamics.in";

				String sFromAddress1 = "support@paragondynamics.in";

				email1.setFromEmailAddress(sFromAddress1);

				String[] toEmailIds1 = toMail1.split(",");
				String[] bccEmailIds1 = bccMail1.split(",");
//				String[] ccEmailIds1 = { ccMail1 };
				email1.setToEmailAddress(toEmailIds1);
//				email1.setCcEmailAddress(ccEmailIds1);
				email1.setBccEmailAddress(bccEmailIds1);

				email1.setSubject("Approved  for Departure Report");//Second Level 
				StringBuffer sb1 = new StringBuffer();

				sb1.append("<html><body>");

				sb1.append("<div>From : " + sFromAddress1 + "</div><br>");

				sb1.append("<div>To : " + toMail1 + "</div><br>");

				sb1.append("<div>CC : sgopes@gmail.com</div><br><br>");

				sb1.append("<div>Hi,</div><br>");

				sb1.append("<div style=\"width:100%\"> Approved for below Departure Report Details." + "</b></div><br><br>");//Second Level

				sb1.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
				sb1.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure id</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Cost Type</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Cost</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Approved By</td>" 
						+ "</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

				sb1.append("<tbody style=\"background: #efeded;\">");
				String trTag1 = "";
				String sTrHtml1 = "<tr>";
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getDepartureId() + "</td>";
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortCode() + "</td>";
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortSeq() + "</td>";
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVesselName()+ "</td>";
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVoyageId() + "</td>";
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getCntype() + "</td>";
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean.getCost() + "</td>";
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + approvedby + "</td>";
			
				sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
				sTrHtml1 += "</tr> ";
				trTag1 = trTag1 + sTrHtml1;

				sb1.append(trTag1);
				sb1.append("</tbody>");
				sb1.append("</table>");
				
				// NEWLY ADDED BY SUNDAR FOR POP VALUES SHOWS IN MAIL
				
				sb1.append("<div style=\"width:100%\"> Approved for below Departure Report Details PopUp Values." + "</b></div><br><br>");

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
				
				
				
				if (count > 0) {
					vesselDepartureReportResultBean.setSuccess(true);

				} else {
					vesselDepartureReportResultBean.setSuccess(false);
				}
				editbean = getVesselDepartureReportcrreq(bean1.getDeparture_id(), bean.getCrreqid());
				oldeditbean = getVesselDepartureReport(bean1.getDeparture_id());
				oldeditbean.setDepartureIdCR(bean1.getDepartureId());
				vesselDepartureReportResultBean = insertVesselDepartureReportlog(oldeditbean);
				vesselDepartureReportResultBean = updateVesslDepartureReport(editbean);
				
				vesselDepartureReportResultBean.setVoyage_id(bean1.getVoyageId());
				vesselDepartureReportResultBean.setVessel_code(bean1.getVesselName());
				vesselDepartureReportResultBean.setPortSeq(bean1.getPortSeq());
				agencyTariffDetailDAO.refreshData(bean1.getVoyageId(), "YES");
				//THCestimateEntriesPass(bean1.getVoyageId(), bean1.getPort(), String.valueOf(bean1.getPortSeq()));
				//SlotCostEstimatePass(bean1.getVoyageId(), bean1.getPort(), String.valueOf(bean1.getPortSeq()));

			} else {

				if (status.equalsIgnoreCase("Level Two Approved")) {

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
	public VesselDepartureReportResultBean rejectLevel2Manual(VesselDepartureReportBean bean, HttpServletRequest request) {
		System.out.println("rejectLevel2Manual DAO");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();

		VesselDepartureReportBean editbean = new VesselDepartureReportBean();
		VesselDepartureReportBean bean1 = new VesselDepartureReportBean();
		bean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { bean.getCrreqid() }, new BeanPropertyRowMapper<>(
				VesselDepartureReportBean.class));
		bean1 = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { bean.getCrreqid() }, new BeanPropertyRowMapper<>(VesselDepartureReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());

		String emp_id = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_Departure_createdBy, new Object[] { bean1.getDepartureId() }, String.class);
		String email_id = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.email_id, new Object[] { emp_id }, String.class);
		try {

			int count1 = 0;
			if (bean.getLevel2Approval().equalsIgnoreCase("Pending")) {

				String rejectedby = jdbcTemplate.queryForObject(VesselArrivalReportQueryUtil.getemp, new Object[]{userDetails.getUserId()},(String.class));

				count1 = jdbcTemplate.update(VesselDepartureReportQueryUtil.REJECT_STATUS_LEVEL2, new Object[] { bean.getCrreqid() });

				String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/arrivalreport/approveLevel2?id="
						+ bean.getCrreqid();

				String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/MARSALINER/app/operations/arrivalreport/rejectLevel2?id="
						+ bean.getCrreqid();

				String toMail = null;
				String bccMail = null;
//				String ccMail = null;
				Email email = new Email();

				toMail = "appsupport@marsaocean.com"+","+userDetails.getEmail()+","+email_id;
//				ccMail = "support@paragondynamics.in";
				bccMail = "support@paragondynamics.in";

				String sFromAddress = "support@paragondynamics.in";

				email.setFromEmailAddress(sFromAddress);

				String[] toEmailIds = toMail.split(",");
				String[] bccEmailIds = bccMail.split(",");
//				String[] ccEmailIds = { ccMail };
				email.setToEmailAddress(toEmailIds);
//				email.setCcEmailAddress(ccEmailIds);
				email.setBccEmailAddress(bccEmailIds);

				email.setSubject("Rejected  for Departure Report"); // Second Level 
				StringBuffer sb = new StringBuffer();

				sb.append("<html><body>");

				/*sb.append("<div>From : " + sFromAddress + "</div><br>");

				sb.append("<div>To : " + toMail + "</div><br>");

				sb.append("<div>CC : sgopes@gmail.com</div><br><br>");*/

				sb.append("<div>Hi,</div><br>");

				sb.append("<div style=\"width:100%\"> Rejected for the below Departure Report Details" + "</b></div><br><br>");//Second Level 

				sb.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
				sb.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure id</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
						+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Rejected By</td>"
						+ "</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

				sb.append("<tbody style=\"background: #efeded;\">");
				String trTag = "";
				String sTrHtml = "<tr>";
				sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getDepartureId() + "</td>";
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
	
	public VesselDepartureReportResultBean insertVesselDepartureReportlog(VesselDepartureReportBean vesselDepartureReport) {
		VesselDepartureReportResultBean resultBean = new VesselDepartureReportResultBean();
		String departureId = "";
		departureId = vesselDepartureReport.getDepartureId();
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
			vesselDepartureReportMap.put("departureIdCR", vesselDepartureReport.getDepartureIdCR());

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
			vesselDepartureReportMap.put("sdremarks", vesselDepartureReport.getSdremarks());
			vesselDepartureReportMap.put("opremarks", vesselDepartureReport.getOpremarks());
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
			vesselDepartureReportMap.put("gearBox20", vesselDepartureReport.getGearBox20());
			vesselDepartureReportMap.put("gearBox40", vesselDepartureReport.getGearBox40());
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
			vesselDepartureReportMap.put("tugOvertime", vesselDepartureReport.getTugOvertime());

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
			
			if (vesselDepartureReport.getLsFoqty() != null) {
				vesselDepartureReportMap.put("lsFoqty", Double.valueOf(vesselDepartureReport.getLsFoqty()));
			} else {
				vesselDepartureReport.setLsFoqty(0.0);
				vesselDepartureReportMap.put("lsFoqty", Double.valueOf(vesselDepartureReport.getLsFoqty()));
			}
			
			
			if (vesselDepartureReport.getLsFoRate() != null) {
				vesselDepartureReportMap.put("lsFoRate", Double.valueOf(vesselDepartureReport.getLsFoRate()));
			} else {
				vesselDepartureReport.setLsFoRate(0.0);
				vesselDepartureReportMap.put("lsFoRate", Double.valueOf(vesselDepartureReport.getLsFoRate()));
			}
			
			
			if(vesselDepartureReport.getLsMgoQty()!=null) {
				vesselDepartureReportMap.put("lsMgoQty", Double.valueOf(vesselDepartureReport.getLsMgoQty()));
			} else {
				vesselDepartureReport.setLsMgoQty(0.0);
				vesselDepartureReportMap.put("lsMgoQty", Double.valueOf(vesselDepartureReport.getLsMgoQty()));
			}
			
			
			if(vesselDepartureReport.getLsMgoRate()!=null) {
				vesselDepartureReportMap.put("lsMgoRate", Double.valueOf(vesselDepartureReport.getLsMgoRate()));
			} else {
				vesselDepartureReport.setLsMgoRate(0.0);
				vesselDepartureReportMap.put("lsMgoRate", Double.valueOf(vesselDepartureReport.getLsMgoRate()));
			}
			
			
			if(vesselDepartureReport.getHsFoQty()!=null) {
				vesselDepartureReportMap.put("hsFoQty", Double.valueOf(vesselDepartureReport.getHsFoQty()));
			} else {
				vesselDepartureReport.setHsFoQty(0.0);
				vesselDepartureReportMap.put("hsFoQty", Double.valueOf(vesselDepartureReport.getHsFoQty()));
			}
			
			
			if(vesselDepartureReport.getHsFoRate()!=null) {
				vesselDepartureReportMap.put("hsFoRate", Double.valueOf(vesselDepartureReport.getHsFoRate()));
			} else {
				vesselDepartureReport.setHsFoRate(0.0);
				vesselDepartureReportMap.put("hsFoRate", Double.valueOf(vesselDepartureReport.getHsFoRate()));
			}
			
			
			if(vesselDepartureReport.getVlsFoQty()!=null) {
				vesselDepartureReportMap.put("vlsFoQty", Double.valueOf(vesselDepartureReport.getVlsFoQty()));
			} else {
				vesselDepartureReport.setVlsFoQty(0.0);
				vesselDepartureReportMap.put("vlsFoQty", Double.valueOf(vesselDepartureReport.getVlsFoQty()));
			}
			
			
			if(vesselDepartureReport.getVlsFoRate()!=null) {
				vesselDepartureReportMap.put("vlsFoRate", Double.valueOf(vesselDepartureReport.getVlsFoRate()));
			} else {
				vesselDepartureReport.setVlsFoRate(0.0);
				vesselDepartureReportMap.put("vlsFoRate", Double.valueOf(vesselDepartureReport.getVlsFoRate()));
			}
			
			
			vesselDepartureReportMap.put("estimatesOverTime", vesselDepartureReport.getEstimateOverTime());
			vesselDepartureReportMap.put("noOfPilotage", Double.valueOf(vesselDepartureReport.getNoOfPilotage())); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("dieselPrice", Double.valueOf(vesselDepartureReport.getDieselPrice())); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("customsOvertimeHrsLoading", Double.valueOf(vesselDepartureReport.getCustomsOvertimeHrsDischarge())); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("customsOvertimeHrsDischarge", Double.valueOf(vesselDepartureReport.getCustomsOvertimeHrsDischarge())); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lashingUnlashingEmptyCont", Double.valueOf(vesselDepartureReport.getLashingUnlashingEmptyCont())); // ADDED BY SUGAND
			vesselDepartureReportMap.put("lashingUnlashingFullCont", Double.valueOf(vesselDepartureReport.getLashingUnlashingFullCont())); // ADDED BY SUGAND
			vesselDepartureReportMap.put("shifting", vesselDepartureReport.getShifting()); // ADDED BY SUGAND
			vesselDepartureReportMap.put("additionalShifting", vesselDepartureReport.getAdditionalShifting()); // ADDED BY SUGAND
			vesselDepartureReportMap.put("itt20Container", Double.valueOf(vesselDepartureReport.getItt20Container())); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("itt40Container", Double.valueOf(vesselDepartureReport.getItt40Container())); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("itt45Container", Double.valueOf(vesselDepartureReport.getItt45Container())); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("ittEmpty20Container", Double.valueOf(vesselDepartureReport.getIttEmpty20Container())); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("ittEmpty40Container", Double.valueOf(vesselDepartureReport.getIttEmpty40Container())); // ADDED BY JAWAHIR
            vesselDepartureReportMap.put("hkgTugInTime",vesselDepartureReport.getHkgTugInTime()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("hkgTugOutTime",vesselDepartureReport.getHkgTugOutTime()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("dardanellesPassage", "NO"); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("bunkerAdjHours", vesselDepartureReport.getBunkerAdjHours()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("tugServiceWithoutShipAid", vesselDepartureReport.getTugServiceWithoutShipAid()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("tugPushing", vesselDepartureReport.getTugPushing()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lashingUnlashing", vesselDepartureReport.getLashingUnlashing()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("nmOverTenMiles", vesselDepartureReport.getNmOverTenMiles()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("noOfWatchman", vesselDepartureReport.getNoOfWatchman()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("noOfShift", vesselDepartureReport.getNoOfShift()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("doubleBanging", vesselDepartureReport.getDoubleBanging()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("nsdIdleBerthDate", vesselDepartureReport.getNsdIdleBerthDate()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("nsdIdleUnberthDate", vesselDepartureReport.getNsdIdleUnberthDate()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("craneOtHours", vesselDepartureReport.getCraneOtHours()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("suezCanalTransitCharges", vesselDepartureReport.getSuezCanalTransitCharges()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lastLineAshore", vesselDepartureReport.getLastLineAshore()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("berthOneAndTwo", vesselDepartureReport.getBerthOneAndTwo()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("departureSpeedBoatHrs", vesselDepartureReport.getDepartureSpeedBoatHrs()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("shorePowerUsage", vesselDepartureReport.getShorePowerUsage()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lashingUnlashingContainerCountOnHoliday", vesselDepartureReport.getLashingUnlashingContainerCountOnHoliday()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("reHatchCover", vesselDepartureReport.getReHatchCover()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("additionalTugUsed", vesselDepartureReport.getAdditionalTugUsed()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("motorBoatUsedDays", vesselDepartureReport.getMotorBoatUsedDays()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("lashingUnlashingContainerCountAfterMidNight", vesselDepartureReport.getLashingUnlashingContainerCountAfterMidNight()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("hatchCoverMovesDuringTheHoliday", vesselDepartureReport.getHatchCoverMovesDuringTheHoliday()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("hatchCoverMovesAfterMidNight", vesselDepartureReport.getHatchCoverMovesAfterMidNight()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("noOfGangsUsed", vesselDepartureReport.getNoOfGangsUsed()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("numberOfMarineEventAlert", vesselDepartureReport.getNumberOfMarineEventAlert()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("shipGarbageVolume", vesselDepartureReport.getShipGarbageVolume()); // ADDED BY SUNDAR
			vesselDepartureReportMap.put("numberOfRopesUsed", vesselDepartureReport.getNumberOfRopesUsed()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("totalOilConsumption", vesselDepartureReport.getTotalOilConsumption()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("scnt", vesselDepartureReport.getScnt()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("sdrRate", vesselDepartureReport.getSdrRate()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("southBondVessel", vesselDepartureReport.getSouthBondVessel()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("northBondVessel", vesselDepartureReport.getNorthBondVessel()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("tiresOnDeck", vesselDepartureReport.getTiresOnDeck()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("berthToBerthShifting", vesselDepartureReport.getBerthToBerthShifting()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("hatchCoverCbmM3", vesselDepartureReport.getHatchCoverCbmM3()); // ADDED BY PRATHAP
			vesselDepartureReportMap.put("fuelPriceForMgo", vesselDepartureReport.getFuelPriceForMgo()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("lashingUnlashingCtnr", vesselDepartureReport.getLashingUnlashingCtnr()); // ADDED BY JAWAHIR
			vesselDepartureReportMap.put("noOfOvertimeHatchesShift1", vesselDepartureReport.getNoOfOvertimeHatchesShift1()); // ADDED BY JAWAHIR			
			vesselDepartureReportMap.put("noOfOvertimeHatchesShift2", vesselDepartureReport.getNoOfOvertimeHatchesShift2()); // ADDED BY JAWAHIR			
			vesselDepartureReportMap.put("noOfOvertimeHatchesShift3", vesselDepartureReport.getNoOfOvertimeHatchesShift3()); // ADDED BY JAWAHIR			
			vesselDepartureReportMap.put("noOfOvertimeHatchesShift4", vesselDepartureReport.getNoOfOvertimeHatchesShift4()); // ADDED BY JAWAHIR			
			vesselDepartureReportMap.put("hatchCoverOvertimeShift", String.join(",", vesselDepartureReport.getHatchCoverOvertimeShift())); // ADDED BY JAWAHIR
			
			if (departureId != null) {

				UserLog userLog = userlogDao.userLogForInsert(vesselDepartureReport, "B" + departureId, vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(vesselDepartureReport, userLog, null);

			}

			namedParameterJdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_DEPARTURE_REPORT_LOG, vesselDepartureReportMap);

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

				jdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_DEPARTURE_ROB_DTL_LOG,vesselDepartureReport.getDepartureIdCR(), vesselDepartureReport.getDepartureId(), bunkerType.getBunkerId(), robArrival,
						bunkerDeparture, bunkerReceived);

				userLog = userlogDao.userLogForInsert(bunkerType, departureId + ',' + bunkerType.getBunkerId(), vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(bunkerType, userLog, vesselDepartureReport.getDepartureId());

			}

			List<DepartureCraneBean> craneList = vesselDepartureReport.getCraneList();
			for (DepartureCraneBean craneBean : craneList) {
				craneBean.setDepartureId(departureId);
				UserLog userLog = userlogDao.userLogForInsert(craneBean, "B" + departureId, vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(craneBean, userLog, vesselDepartureReport.getDepartureId());

				jdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_DEPARTURE_CRANE_DTL_LOG,vesselDepartureReport.getDepartureIdCR(), vesselDepartureReport.getDepartureId(), craneBean.getSlNo(),
						craneBean.getCraneHours(), craneBean.getCraneMins());

				userLog = userlogDao.userLogForInsert(craneBean, departureId, vesselDepartureReport.getCreatedBy());
				auditLogDao.auditLogForInsert(craneBean, userLog, vesselDepartureReport.getDepartureId());

			}
			
			if (vesselDepartureReport.getAdditionalTugUsed().equalsIgnoreCase("YES") && vesselDepartureReport.getTugsMand() != null) {

				jdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_TUGS_Mandatory_Log,
						vesselDepartureReport.getDepartureId(),vesselDepartureReport.getDepartureIdCR(), vesselDepartureReport.getTugsMand().getMandTugsUsed(),vesselDepartureReport.getTugsMand().getIsBowThrustOpr(),
						vesselDepartureReport.getTugsMand().getBowThrustUsed(),vesselDepartureReport.getTugsMand().getMandRemarks());

			}
			
			resultBean.setSuccess(true);
		} catch (Exception ex) {
			resultBean.setSuccess(false);
			ex.printStackTrace();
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

			 
 				userMailId = "appsupport@marsaocean.com";
			 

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
	public int logcount(String getDepartureId) {
		// TODO Auto-generated method stub
		int count1 = 0;
		try{
			
			count1 = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.LOG_COUNT, Integer.class, getDepartureId);

		}catch(Exception e){
			e.printStackTrace();
		}
		return count1;
	}

	@Override
	public VesselDepartureReportBean getVesselDepartureReportlog(String vesselDepartureId) {
		VesselDepartureReportBean departureReport = null;
		try {
			departureReport = editVesselDepartureReportHeaderlog(vesselDepartureId);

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
			List<DepartureCraneBean> craneList = getCraneList(vesselDepartureId);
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
	private VesselDepartureReportBean editVesselDepartureReportHeaderlog(String vesselDepartureId) {
		VesselDepartureReportBean departureReport = null;
		try {
			departureReport = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.SELECT_VESSEL_DEPARTURE_BY_DEPARTURE_ID_log, new BeanPropertyRowMapper<>(
					VesselDepartureReportBean.class), vesselDepartureId);
			departureReport.setHatchCoverOvertimeShift(Arrays.asList(departureReport.getHatchCoverOvertimeShiftStr().split(",")));
			int goApprovedcount = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_GO_COUNT, departureReport.getVoyageId());
			int foApprovedcount = jdbcTemplate.queryForInt(VesselDepartureReportQueryUtil.SELECT_BUNKER_FO_COUNT, departureReport.getVoyageId());
			if (goApprovedcount > 0) {
				departureReport.setGoStatus("A");
			}
			if (foApprovedcount > 0) {
				departureReport.setFoStatus("A");
			}
			departureReport.setPort(departureReport.getPortSeq().trim() + " - " + departureReport.getPort());
			departureReport.setTugsMand(MandatoryTugslog(vesselDepartureId));
		} catch (Exception e) {
			throw e;
		}
		return departureReport;
	}

	private MandatoryTugsUsedBean MandatoryTugslog(String vesselDepartureId) {
		// TODO Auto-generated method stub
		MandatoryTugsUsedBean objBean = new MandatoryTugsUsedBean();
		try {

			objBean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.SELECT_TUGS_Mandatory_Log,
					new BeanPropertyRowMapper<>(MandatoryTugsUsedBean.class), vesselDepartureId);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBean;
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

				String drAccountHead = "", crAccountHead = "", subAcctCode = "";
				if (currentCharterhireAmt - getEstAmt > 0 || currentCharterhireAmt - getEstAmt < 0) {
					
					if(rows1.getCostType()!=null & rows1.getCostType()!="") {
						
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
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		Estimates est = new Estimates();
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

				String drAccountHead = "", crAccountHead = "",subAcctCode="";
				if (currentbunkerfoAmt - getEstAmt > 0 || currentbunkerfoAmt - getEstAmt < 0) {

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
		Estimates	est =new Estimates();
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

				String drAccountHead = "", crAccountHead = "", subAcctCode = "";
				if (currentbunkerfoAmt - getEstAmt > 0 || currentbunkerfoAmt - getEstAmt < 0) {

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

					/*
					int iJvDtlCount = 0;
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
		DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		EstimatesResultBean	estimatesResultBean =  new EstimatesResultBean();
		List<EstimatesDtlBean> portCostList = new ArrayList<>();
		Estimates est = new Estimates();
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

					String drAccountHead = "", crAccountHead = "", subAcctCode = "";
					if (currentPortAmt - getEstAmt > 0 || currentPortAmt - getEstAmt < 0) {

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
	public VesselDepartureReportResultBean finalreject(VesselDepartureReportBean bean, HttpServletRequest request) {
			System.out.println("finalreject DAO");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();

		VesselDepartureReportBean editbean = new VesselDepartureReportBean();
		VesselDepartureReportBean bean1 = new VesselDepartureReportBean();
		
		VesselDepartureReportBean oldeditbean = new VesselDepartureReportBean();
/*
		bean1 = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS_LOG, new Object[] { bean.getDepartureId() }, new BeanPropertyRowMapper<>(
				VesselDepartureReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());*/

		try {

			int count = 0;
		//	String status = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.LEVEL2_APPROVE_STATUS, new Object[] { bean.getCrreqid() }, String.class);

			count = jdbcTemplate.update(VesselDepartureReportQueryUtil.REJECT_STATUS_LEVEL2_FINAL, new Object[] { bean.getVoyageId(),bean.getPortCode(),bean.getPortSeq() });

//				editbean = getVesselDepartureReportlog(bean1.getDeparture_id());
//				oldeditbean = getVesselDepartureReportcrreq(bean1.getDeparture_id(), bean.getCrreqid());
//				oldeditbean.setDepartureIdCR(bean1.getDeparture_id());
//				vesselDepartureReportResultBean = updateVesslDepartureReport(editbean);
//				
//				vesselDepartureReportResultBean.setVoyage_id(bean1.getVoyageId());
//				vesselDepartureReportResultBean.setVessel_code(bean1.getVesselName());
				//agencyTariffDetailDAO.refreshData(bean1.getVoyageId(), "YES");
				//THCestimateEntriesPass(bean1.getVoyageId(), bean1.getPort(), String.valueOf(bean1.getPortSeq()));
				//SlotCostEstimatePass(bean1.getVoyageId(), bean1.getPort(), String.valueOf(bean1.getPortSeq()));

			

			

		} catch (Exception e) {
			e.printStackTrace();
		}

		return vesselDepartureReportResultBean;
	}

	
	@Override
	public VesselDepartureReportBean getCompany(String portCode) {
		VesselDepartureReportBean vesselDepartureReport = new VesselDepartureReportBean();
		try {
		
			String companyId = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_COMPANY_BY_PORT,String.class, portCode.trim());
			vesselDepartureReport.setCompanyId(companyId);
			vesselDepartureReport.setSuccess(true);
		} catch (Exception ex) {
			vesselDepartureReport.setSuccess(false);
			ex.printStackTrace();
		}
		return vesselDepartureReport;
	}
	
	@Override
	public VesselDepartureReportResultBean approveLevel2ManualAgentMailSent(VesselDepartureReportBean bean, VesselDepartureReportBean bean2, HttpServletRequest request) {
		System.out.println("approveLevel2Manual Mail Sent DAO");
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		
		VesselDepartureReportBean editbean = new VesselDepartureReportBean();
		VesselDepartureReportBean bean1 = new VesselDepartureReportBean();
		
		VesselDepartureReportBean oldeditbean = new VesselDepartureReportBean();

		bean1 = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { bean.getCrreqid() }, new BeanPropertyRowMapper<>(
				VesselDepartureReportBean.class));

		vesselDepartureReportResultBean.setDepartment_id(bean.getDepartureId());
		
		try {
			
			int count = 0;
			String status = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.LEVEL2_APPROVE_STATUS, new Object[] { bean.getCrreqid() }, String.class);
			
			if (status.equalsIgnoreCase("Level Two Approved")) {
				
				String toMail1 = null;
				Email email = new Email();
				String printemail = "";
				String[] emailIds = null;
								
				if(bean.getPortCode()!=null && !bean.getPortCode().equals("")) {
					
					String queryForEmail = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.AGENT_EMAIL_PICK,new Object[]{bean.getPortCode()}, String.class);
					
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
					
					email.setSubject("Approved  for Departure Report");//Second Level 
					StringBuffer sb1 = new StringBuffer();

					sb1.append("<html><body>");

					sb1.append("<div>From : " + from + "</div><br>");

					sb1.append("<div>To : " + printemail + "</div><br>");

					sb1.append("<div>Hi,</div><br>");

					sb1.append("<div style=\"width:100%\"> Approved for below Departure Report Details." + "</b></div><br><br>");//Second Level
					
					sb1.append("<table align='center' border='0' style=\"width:100%; border: 1px solid #000;\">");
					sb1.append("<tbody style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Correction Departure id</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Port</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Port Sequence</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Vessel</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\">Voyage</td>"
							+ "<td style=\"padding: 10px; background-color: #42A5F5;\">Approved By</td>" 
							+ "</td>" + "<td style=\"padding: 10px; background-color: #42A5F5;\"> </td>" + "</tr></tbody>");

					sb1.append("<tbody style=\"background: #efeded;\">");
					String trTag1 = "";
					String sTrHtml1 = "<tr>";
					sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getDepartureId() + "</td>";
					sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortCode() + "</td>";
					sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getPortSeq() + "</td>";
					sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVesselName()+ "</td>";
					sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + bean1.getVoyageId() + "</td>";
					sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\">" + approvedby + "</td>";
				
					sTrHtml1 += "<td style=\"padding: 6px;font-size: 14px;text-align: center;color: #000;\"> </td>";
					sTrHtml1 += "</tr> ";
					trTag1 = trTag1 + sTrHtml1;

					sb1.append(trTag1);
					sb1.append("</tbody>");
					sb1.append("</table>");
					
					// NEWLY ADDED BY SUNDAR FOR POPUP VALUES SHOW IN MAIL
					
					sb1.append("<div style=\"width:100%\"> Approved for below Departure Report Details PopUp Values." + "</b></div><br><br>");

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

					sb1.append("</body>");

					sb1.append("</table></body></html>");

					sb1.append("<br>");

					// END

					email.setBodyHtml(sb1.toString());
					
					try {

						MailUtility.sendMail(email, "");

					} catch (Exception e) {

					}	
					
				}
				
				}
			}else {

			   vesselDepartureReportResultBean.setErrorMessage("Pending");

			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		return vesselDepartureReportResultBean;
		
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
	public VesselDepartureReportBean approveestimatesCharterBunkerFoBunkerGoPortCost(Estimates estimates) {
		VesselDepartureReportBean VesselDepartureReportBean = new VesselDepartureReportBean();
		EstimatesResultBean resultBeanCharter = new EstimatesResultBean();
		EstimatesResultBean resultBeanBunkerFO = new EstimatesResultBean();
		EstimatesResultBean resultBeanBunkerGO = new EstimatesResultBean();
		EstimatesResultBean resultBeanPort = new EstimatesResultBean();
		try {
			resultBeanCharter = approveestimatesCharterHireCost(estimates);
			resultBeanBunkerFO = approveestimatesBunkerFOCost(estimates);
			resultBeanBunkerGO = approveestimatesBunkerGOCost(estimates);
			resultBeanPort = PortCostEstimatePass(estimates);
			VesselDepartureReportBean.setEstimatescharterHireCost(resultBeanCharter.getEstimates());
			VesselDepartureReportBean.setEstimatesbunkerFOCost(resultBeanBunkerFO.getEstimates());
			VesselDepartureReportBean.setEstimatesbunkerGOCost(resultBeanBunkerGO.getEstimates());
			VesselDepartureReportBean.setEstimates(resultBeanPort.getEstimates());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return VesselDepartureReportBean;
	}

	@Override
	public VesselDepartureReportResultBean approveestimatesCharterBunkerFoBunkerGoPortCostJVPOSTING(Estimates estimates) {
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		EstimatesResultBean resultBean = new EstimatesResultBean();
		try {
			resultBean = approveestimatesCharterHireCostJVPOSTING(estimates);
			resultBean = approveestimatesBunkerFOCostJVPOSTING(estimates);
			resultBean = approveestimatesBunkerGOCostJVPOSTING(estimates);
			resultBean = PortCostEstimatePassJVPOSTING(estimates);
			vesselDepartureReportResultBean.setEstimates(resultBean.getEstimates());
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselDepartureReportResultBean;
	}
	
	@Override
	public VesselDepartureReportResultBean getPortCurrency(VesselDepartureReportBean bean) {
		VesselDepartureReportResultBean resultBean = new VesselDepartureReportResultBean();
		VesselDepartureReportBean objBean = new VesselDepartureReportBean();
		String vendorCurrency = "";
		try {
			
            int count = 0;
            
            String portCode = "%" + bean.getPortCode() + "%" ;
			
				count = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.getVendorPortCount,
						new Object[] { portCode }, (Integer.class));
			
			if (count != 0) {
				vendorCurrency = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.getVendorCurrency,
						new Object[] { portCode }, String.class);
			} else {
				
				vendorCurrency = "USD" ;
			}
			
			
			resultBean.setCurrency(vendorCurrency);

			
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
	@Override
	public VesselDepartureReportResultBean getExchangeRate(VesselDepartureReportBean bean) {
		VesselDepartureReportResultBean resultBean = new VesselDepartureReportResultBean();
		VesselDepartureReportBean objBean = new VesselDepartureReportBean();
		String SailedDt = "";
		double exchangeRatePort = 1;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VesselDepartureReportQueryUtil.sgetSailedDt, new Object[] { bean.getVoyageId(),bean.getPortCode(),bean.getPortSeq()});
			for (Map row : rows) {
				SailedDt = (String) row.get("VESSEL_SAILED");
			}
			
            int count = 0;
			
			if (SailedDt != null && !SailedDt.equalsIgnoreCase("")) {
				count = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.getExchangeRateCountSailed,
						new Object[] { bean.getCurrency(), SailedDt }, (Integer.class));
			}
			if (count != 0) {
				exchangeRatePort = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.getExchangeRateWithSailed,
						new Object[] { bean.getCurrency(), SailedDt }, Double.class);
			} else {
				exchangeRatePort = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.getExchangeRateWithOutSailed,
						new Object[] { bean.getCurrency() }, Double.class);
			}
			
			objBean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_EXCHANGE_RATE_WITH_CURR, new Object[]{bean.getCurrency()}, new BeanPropertyRowMapper<>(VesselDepartureReportBean.class));
			
			resultBean.setExchangeRate(exchangeRatePort);
			resultBean.setFromCurrency(objBean.getFromCurrency());
			resultBean.setToCurrency(objBean.getToCurrency());
			resultBean.setDefExchangeRate(objBean.getDefExchangeRate());
			
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			resultBean.setMessage("failure");
		}
		return resultBean;
	}
	
    @Override
	public void insertMiscFiles(String departureId,String filedetailid,String description, String filename,String path)  {
		try {
			
				jdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_MISC_FILES, new Object[] { departureId,filedetailid,description, filename,path });
				
		}catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		
	}
    
    @Override
	public boolean deleteFile(MiscellaneousBean objMiscellaneousBean) {
		// TODO Auto-generated method stub
		boolean isdeleted = false;

		try {
			isdeleted = deleteSavedFiles(objMiscellaneousBean.getDepartureId(),objMiscellaneousBean.getDepartureDetailId(),objMiscellaneousBean.getDescription(),objMiscellaneousBean.getFilename());
			jdbcTemplate.update(VesselDepartureReportQueryUtil.DELETE_MISC_FILES, objMiscellaneousBean.getDepartureId(),objMiscellaneousBean.getFilename());
			
		} catch (Exception e) {
			e.printStackTrace();
			isdeleted= false;
		}
		return isdeleted;
	}
    
    public boolean deleteSavedFiles(String departureId,String departureDetailId,String description,String filename) {
    	boolean result = false;
		try {
			 String filepath = ConfigurationProps.miscFilesPath+departureId + "/"+departureDetailId + "/"+description+"/"+filename;
			 File file = new File(filepath);
			 result = Files.deleteIfExists(file.toPath());
	        } 
	        catch(NoSuchFileException e) 
	        { 
	            System.out.println("No such file/directory exists"); 
	        } 
	        catch(DirectoryNotEmptyException e) 
	        { 
	            System.out.println("Directory is not empty."); 
	        } 
	        catch(IOException e) 
	        { 
	            System.out.println("Invalid permissions."); 
	        } 
	          
	        System.out.println("Deletion successful.");
	        
	        if (result) {
				return true;
			} else {
				return false;
			}
	}
    
    @Override
	public boolean deleteMiscFilesPath(String departureId) {
		// TODO Auto-generated method stub
		boolean deleted = false;

		try {
			deleted = deleteMiscFiles(departureId);
			jdbcTemplate.update(VesselDepartureReportQueryUtil.DELETE_MISC_FILES_PATH, departureId);
			
		} catch (Exception e) {
			e.printStackTrace();
			deleted= false;
		}
		return deleted;
	}
    
    public boolean deleteMiscFiles(String departureId) {
    	boolean result = false;
		try {
			 String filepath = ConfigurationProps.miscFilesPath+departureId;
			 File file = new File(filepath);
			 result = Files.deleteIfExists(file.toPath());
	        } 
	        catch(NoSuchFileException e) 
	        { 
	            System.out.println("No such file/directory exists"); 
	        } 
	        catch(DirectoryNotEmptyException e) 
	        { 
	            System.out.println("Directory is not empty."); 
	        } 
	        catch(IOException e) 
	        { 
	            System.out.println("Invalid permissions."); 
	        } 
	          
	        System.out.println("Deletion successful.");
	        
	        if (result) {
				return true;
			} else {
				return false;
			}
	}
    
    
    @Override
   	public void insertMiscFilesCr(String departureId,String filedetailCrid,String description, String filename,String path)  {
   		try {
   			
   				jdbcTemplate.update(VesselDepartureReportQueryUtil.INSERT_MISC_FILES_CR, new Object[] { departureId,filedetailCrid,description, filename,path });
   				
   		}catch (Exception se) {
   			se.printStackTrace();
   			throw se;
   		}
   		
   	}
    
    @Override
	public boolean deleteMiscFilesPathCr(String departureId) {
		// TODO Auto-generated method stub
		boolean deletedCr = false;

		try {
			deletedCr = deleteMiscFiles(departureId);
			jdbcTemplate.update(VesselDepartureReportQueryUtil.DELETE_MISC_FILES_CR_PATH, departureId);
			
		} catch (Exception e) {
			e.printStackTrace();
			deletedCr= false;
		}
		return deletedCr;
	}

	@Override
	public List<List<Integer>> getContainerList1(VesselDepartureReportBean departureReport) {
		String dischargequery = "";
		int maxPortSeq, tempseq = 0;
		int totalload20 = 0, totalload40 = 0, totaldis20 = 0, totaldis40 = 0;
		List<Integer> containersLoadList = new ArrayList<>();
		List<Integer> containersdischrglist = new ArrayList<>();
		List<Integer> conatienrstotalonboard = new ArrayList<>();
		List<List<Integer>> containerslist = new ArrayList<>();
		String query = VesselDepartureReportQueryUtil.selectContainerLoading1(departureReport);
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

			maxPortSeq = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.SELECT_MAX_PORT_SEQUENCE_BY_VOYAGE, Integer.class, departureReport.getVoyageId());

			String prvVoyagePort = null;
			int prvPortSeq = 0;

			String tempVoyage = null;

			if (Integer.parseInt(departureReport.getPortSeq()) == 0) {

				List<Map<String, Object>> preVoyageMap = jdbcTemplate.queryForList(VesselDepartureReportQueryUtil.SELECT_PRE_VOYAGE, departureReport.getVoyageId());
				if (preVoyageMap.size() > 0) {
					for (Map<String, Object> rowsToiterate : preVoyageMap) {
						if (rowsToiterate.get("voyage_id") != null) {
							tempVoyage = rowsToiterate.get("voyage_id").toString();
						}
						if (rowsToiterate.get("portSeq") != null) {
							prvPortSeq = Integer.parseInt(rowsToiterate.get("portSeq").toString());
						}
					}

					prvVoyagePort = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.SELECT_MAX_PORT_PRE_VOYAGE_BY_VOYAGE_PORT, String.class, prvPortSeq, tempVoyage);
					dischargequery = VesselDepartureReportQueryUtil.containersdischargeprevvoyage(tempVoyage, prvVoyagePort, prvPortSeq);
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
						List<Map<String, Object>> list = jdbcTemplate.queryForList(VesselDepartureReportQueryUtil.SELECT_TEMP_SEQUENCE, departureReport.getVoyageId(),
								departureReport.getPortCode(), departureReport.getPortCode());
						for (Map<String, Object> row : list) {
							if (row.get("port_sequence") != null && !row.get("port_sequence").toString().trim().isEmpty()) {
								tempseq = Integer.parseInt(row.get("port_sequence").toString().trim());
							}
						}
					} catch (EmptyResultDataAccessException ex) {
						tempseq = 0;
					}

					dischargequery = VesselDepartureReportQueryUtil.containersdischargeif1(departureReport, tempseq);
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
					dischargequery = VesselDepartureReportQueryUtil.containersdischargeelse1(departureReport, k);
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
			dischargequery = VesselDepartureReportQueryUtil.onBoardQuery(departureReport.getVoyageId(), Integer.parseInt(departureReport.getPortSeq()));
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
			throw e;
		}
		return containerslist;
	}

	@Override
	public VesselDepartureReportResultBean editapprove1(Integer crreqid) {
		VesselDepartureReportResultBean resultBean = new VesselDepartureReportResultBean();
		VesselDepartureReportBean editbean = new VesselDepartureReportBean();
		VesselDepartureReportBean bean = new VesselDepartureReportBean();

		VesselDepartureReportBean bean1 = null;
		try {

			bean = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.GET_DETAILS, new Object[] { crreqid }, new BeanPropertyRowMapper<>(VesselDepartureReportBean.class));
			resultBean.setDepartment_id(bean.getDepartureId());
			resultBean.setGetDepartureId(bean.getDeparture_id());
			editbean = getVesselDepartureReportcrreq(bean.getDeparture_id(),crreqid);
			resultBean.setEstatus(bean.getLevel2Approval());
			boolean countStatus = getCountStatus(editbean);
			if (countStatus) {
				editbean.setCountStatus(1);
				List<List<Integer>> containerList = getContainerList1(editbean);
				editbean.setContainerLoadList(containerList.get(0));
				editbean.setContainerDischargeList(containerList.get(1));
				editbean.setContainerBoardList(containerList.get(2));
			}
			resultBean.setNewdepartureReportBean(editbean);

			resultBean.setSuccess(true);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}

	@Override
	public VesselDepartureReportResultBean checkCommencedLoad(String portcode, String voyage, String commenDtae) {
		VesselDepartureReportResultBean resultBean = new VesselDepartureReportResultBean();
		VesselDepartureReportBean bean = new VesselDepartureReportBean();
		resultBean.setSuccess(false);
		int count = 0;
		try {
			String port = portcode;
			if (port != null && !port.isEmpty()) {
				String[] portValues = port.split(" - ");
				bean.setPortCode(portValues[1]);
				bean.setPortSeq(portValues[0]);
			}
			count = jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.CHECK_COUNT_COMMENCED_DT, Integer.class, voyage,bean.getPortCode(), bean.getPortSeq());
			if (count > 0) {
				resultBean.setSuccess(jdbcTemplate.queryForObject(VesselDepartureReportQueryUtil.CHECK_COMMENCED_DT, Boolean.class, commenDtae, voyage,
					bean.getPortCode(), bean.getPortSeq()));
			} else {
				resultBean.setSuccess(false);
			}
		} catch (EmptyResultDataAccessException ex) {
			resultBean.setSuccess(false);
		}
		return resultBean;
	}
	
	@Override
	public VesselDepartureReportResultBean getArrivalRobData(VesselDepartureReportBean bean) {
	    VesselDepartureReportResultBean resultBean = new VesselDepartureReportResultBean();
	    try {
	        String query = "select pilot_away_fo_qty as pilotAwayFoQty, pilot_away_do_qty as pilotAwayDoQty from vessel_arrival_hdr where voyage_id = ? and to_port = ? and port_sequence = ?";
	        
	        // FIXED: Passing portSeq as a String to match the database column type
	        List<Map<String, Object>> rows = jdbcTemplate.queryForList(query, new Object[]{bean.getVoyageId(), bean.getPortCode(), bean.getPortSeq().trim()});
	        
	        if(rows.size() > 0) {
	            Map<String, Object> row = rows.get(0);
	            
	            if (row.get("pilotAwayFoQty") != null) {
	                resultBean.setPilotAwayFoQty(((Number) row.get("pilotAwayFoQty")).doubleValue());
	            } else {
	                resultBean.setPilotAwayFoQty(0.0);
	            }
	            
	            if (row.get("pilotAwayDoQty") != null) {
	                resultBean.setPilotAwayDoQty(((Number) row.get("pilotAwayDoQty")).doubleValue());
	            } else {
	                resultBean.setPilotAwayDoQty(0.0);
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return resultBean;
	}
	
}