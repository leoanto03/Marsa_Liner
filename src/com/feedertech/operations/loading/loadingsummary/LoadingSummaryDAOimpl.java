package com.feedertech.operations.loading.loadingsummary;

import java.io.File;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailDAO;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailQueryUtil;
import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewQueryUtil;
import com.feedertech.finance.jvoucher.JournalVoucherDAO;
import com.feedertech.finance.transaction.approvals.disputeCorrection.DisputeCorrectionBean;
import com.feedertech.finance.transaction.approvals.disputeCorrection.DisputeCorrectionQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.dpa.tdrconvert.TdrConvertQueryUtil;
import com.feedertech.operations.loading.loadingWorkOrder.LoadingWorkorderQueryutil;
import com.feedertech.operations.transhipment.portCost.TSPortCostDAO;
import com.feedertech.salesmktg.bkgrequest.BookingConstants;
import com.feedertech.salesmktg.bkgrequest.BookingLog;
import com.feedertech.salesmktg.bkgrequest.BookingRequestQueryUtil;
import com.feedertech.salesmktg.reports.salesReport.SalesRptQueryUtil;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingQueryUtil;

@Repository
public class LoadingSummaryDAOimpl implements LoadingSummaryDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(LoadingSummaryDAOimpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	@Autowired
	JournalVoucherDAO journalVoucherDAO;

	@Autowired
	AgencyTariffDetailDAO agencyTariffDetailDAO;
	
	@Autowired
	TSPortCostDAO tsPortCostDao;
	
	final static String specialArray[]={  "One-Off Rate",  "SPECIAL RATE", "Diff Ex.Vsls", "Multi Agent", "Correction Adv.","OT/FR IG", "Accomodation", "Nil Slot Loss", "Direct", "Stack Usage", "Indirect", "ROB", "PRMOC","T/S","LOCAL","MUNTAJAT CARGO / Q TERMINAL","BREAKBULK","VESSEL SKIPPING","OVERWEIGHT UNITS","LPG TANKS","HELIUM TANKS","CAR","FLEXI GENERAL","ANIMAL FEED","MESSAID CARGO","RFDRY","T/S HAZ","JV TBL","IMCO+OOG","IMCO+IG","T/S REEFER","DAMAGED UNIT","OOG SPECIAL", "GWADAR", "WET BLUE SHIPMENTS","MIXED IMCO","REEFER+OOG","REEFER SPECIAL RATE","TANK SURCHARGE","PALLET WIDE","QATALUM CARGO","T/S ON CUSTOMER ACCOUNT AND T/S CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO","T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO","ENTRY AND EXIT SURCHARGE","BITUTAINER",
	           "T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL","T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL","BOROUGE","T/S REEFER AND IMCO","AGENCY COMM FOR T/S","BUNDLE","LUMPSUM","IKEA BIZ" };
//	removed "REEFER BAF" on 25/02/2020 
	final static String shipmentArray[]={ "FIFO", "CY/FO", "FI/CY", "FI/HK", "HK/FO", "HK/CY", "CY/HK", "CY/CY", "FI/TK", "TK/FO", "CY/TK", "TK/CY" };
	
	final static String billingTermsArray[]={"SWAP", "DF", "Not to be Invoiced","Direct rates","One-Off Rate","VESSEL SKIPPING","SPECIAL RATE","GWADAR", "WET BLUE SHIPMENTS","MUNTAJAT", "FLEXI GENERAL","JV TBL","T/S","T/S ON CUSTOMER ACCOUNT","TANK SURCHARGE","ENTRY AND EXIT SURCHARGE","Diff Ex.Vsls" };
		
	@Override
	public List<LoadingSummaryBean> getLoadingSummaryDetails(int limit, int offset, String formCode, String userId, boolean isAgent, String portList) {
		List<LoadingSummaryBean> alResultList = new ArrayList<>();
		LoadingSummaryBean objbean = null;
		List<Map<String, Object>> rows = null;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {

			if (!isAgent) {
				
				if(userDetails.getCompanyCode().equalsIgnoreCase("C0001")){	
				rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.sGetLoadingSummary(null), new Object[] { formCode, userId });
				}else if(userDetails.getCompanyCode().equalsIgnoreCase("C0028")){
				rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.sGetLoadingSummarySinUser(null), new Object[] { formCode, userId });	
				}else if(userDetails.getCompanyCode().equalsIgnoreCase("C0029")){
					rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.sGetLoadingSummaryMYUser(null), new Object[] { formCode, userId });	
					}
				
			} else if (!portList.equalsIgnoreCase(null)) {
				rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.sGetLoadingSummary(portList), new Object[] { formCode, userId });
			}

			if (rows.size() > 0) {

				for (Map<String, Object> row : rows) {
					objbean = new LoadingSummaryBean();
					objbean.setLoadingId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("loading_id"))));
					objbean.setSailingDate(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("sailingdt"))));
					objbean.setPol(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pol"))));
					objbean.setPod(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pod"))));
					objbean.setBookDetailId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("book_dtl_id"))));
					objbean.setMloName(String.valueOf(row.get("mlo_name")));
					objbean.setSlotName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("slot_name"))));
					objbean.setVoyage(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("voyage_id"))));
					objbean.setVessel(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("VESSEL_ID"))));
					objbean.setUrIsDelete((String) row.get("urIsDelete"));
					objbean.setUrIsEdit((String) row.get("urIsEdit"));
					objbean.setUrIsPrint((String) row.get("urIsPrint"));
					objbean.setUrIsView((String) row.get("urIsView"));
					alResultList.add(objbean);
				}
			}
			
			try {
				
				auditLogDao.auditLogForInsertList("", "F0079", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselList", e);
		}

		return alResultList;
	}

	@Override
	public List<LoadingSummaryBean> getMyVesslList(String formCode, String userId) {
		List<LoadingSummaryBean> alResultVesselList = new ArrayList<>();
		LoadingSummaryBean objbean = null;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.sGetVesselList, new Object[] { formCode, userId });
			for (Map<String, Object> row : rows) {
				objbean = new LoadingSummaryBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				alResultVesselList.add(objbean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselList", e);
		}

		return alResultVesselList;
	}

	@Override
	public List<LoadingSummaryBean> getVoyageList() {
		List<LoadingSummaryBean> alResultVoyageList = new ArrayList<>();
		LoadingSummaryBean objbean = null;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.sGetVoyageList);
			for (Map<String, Object> row : rows) {
				objbean = new LoadingSummaryBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				alResultVoyageList.add(objbean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyageList", e);
		}

		return alResultVoyageList;
	}

	@Override
	public List<LoadingSummaryBean> getSlotDropDownList() {
		List<LoadingSummaryBean> alResultVoyageList = new ArrayList<>();
		LoadingSummaryBean objbean = null;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getSlotAccounts);
			for (Map<String, Object> row : rows) {
				objbean = new LoadingSummaryBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				alResultVoyageList.add(objbean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSlotList", e);
		}

		return alResultVoyageList;
	}
	
	@Override
	public List<LoadingSummaryBean> getSubSlotDropDownList() {
		List<LoadingSummaryBean> alResultVoyageList = new ArrayList<>();
		LoadingSummaryBean objbean = null;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getSubSlotAccounts);
			for (Map<String, Object> row : rows) {
				objbean = new LoadingSummaryBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				alResultVoyageList.add(objbean);
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSlotList", e);
		}

		return alResultVoyageList;
	}
	

	@Override
	public List<LoadingSummaryBean> getVesselList(String voyageCode) {
		List<LoadingSummaryBean> alResultVesselList = new ArrayList<>();
		LoadingSummaryBean objbean = null;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.sGetVesseListonVoyage, new Object[] { voyageCode });
			for (Map<String, Object> row : rows) {
				objbean = new LoadingSummaryBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				alResultVesselList.add(objbean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVesselList", e);
		}
		return alResultVesselList;
	}

	@Override
	public List<LoadingSummaryBean> getVoyageList(String vesselCode) {
		List<LoadingSummaryBean> alResultVoyageList = new ArrayList<>();
		LoadingSummaryBean objbean = null;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.sGetVoyageListonVessel, new Object[] { vesselCode });
			for (Map<String, Object> row : rows) {
				objbean = new LoadingSummaryBean();
				objbean.setId(String.valueOf(row.get("id")));
				objbean.setText(String.valueOf(row.get("text")));
				alResultVoyageList.add(objbean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyageList", e);
		}
		return alResultVoyageList;
	}

	@Override
	public LoadingSummaryResultBean getVoyagePortList(String voyageCode, boolean isAgent, String portList) {
		LoadingSummaryResultBean objResultBean = new LoadingSummaryResultBean();
		LoadingSummaryBean polobjbean = null;
		LoadingSummaryBean podobjbean = null;
		List<Map<String, Object>> polrows = null;
		List<Map<String, Object>> podrows = null;
		List<LoadingSummaryBean> alPolList = new ArrayList<>();
		List<LoadingSummaryBean> alPodList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			if (!isAgent ){
				if( portList!=null  && !portList.isEmpty() && !portList.equalsIgnoreCase("''") ){
					if(userDetails.getCompanyCode().matches("C0028")){
						String query = "";
						if (userDetails.getUserId().equalsIgnoreCase("E685") || userDetails.getUserId().equalsIgnoreCase("E753") || userDetails.getUserId().equalsIgnoreCase("E743") 
								|| userDetails.getUserId().equalsIgnoreCase("E751") || userDetails.getUserId().equalsIgnoreCase("E1349") || userDetails.getUserId().equalsIgnoreCase("E1348") || userDetails.getUserId().equalsIgnoreCase("E1347") || userDetails.getUserId().equalsIgnoreCase("E829") || userDetails.getUserId().equalsIgnoreCase("E830") || userDetails.getUserId().equalsIgnoreCase("E1416")
								 || userDetails.getUserId().equalsIgnoreCase("E989") || userDetails.getUserId().equalsIgnoreCase("E1141") || userDetails.getUserId().equalsIgnoreCase("E1151") 
								 || userDetails.getUserId().equalsIgnoreCase("E1229") || userDetails.getUserId().equalsIgnoreCase("E1244") || userDetails.getUserId().equalsIgnoreCase("E1245") || userDetails.getUserId().equalsIgnoreCase("E1452") 
								 || userDetails.getUserId().equalsIgnoreCase("E1253") || userDetails.getUserId().equalsIgnoreCase("E1144") || userDetails.getUserId().equalsIgnoreCase("E1352") || userDetails.getUserId().equalsIgnoreCase("E1401")) {
							query = "and (case when (select count(*) from voyage vt where (vt.sector_id in('CIX','GALEX','ADHOC','ADHOC (SIN)','CISC','AES','SGS','ADHOC-SPICT','CSC','CUL- ADHOC','EBS','COSMOS','ADHOC','COSMOS','SMX','FMS','FAD','FAM','FAS') or null_or_empty(vt.mktg_flag,'')='SIN-MKTG') and vt.voyage_id= '"+voyageCode+"')>0 then 1=1 else  ( from_port_id in (" + portList + ") ) end)";
						} else {
							query = "and (case when (select count(*) from voyage vt where vt.sector_id in('CIX','GALEX','AES','ADHOC (SIN)','SGS','ADHOC-SPICT') and vt.voyage_id= '"+voyageCode+"')>0 then 1=1 else  ( from_port_id in (" + portList + ") ) end)";
						}
						polrows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getPortByVoyageId(query), new Object[] { voyageCode });
					}else{
						String query = "and  ( from_port_id in (" + portList + ") ) ";
						polrows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getPortByVoyageId(query), new Object[] { voyageCode });
					}
				}else{
					if (userDetails.getUserId().equalsIgnoreCase("E668")) {
						String query = "and  ( from_port_id in ('AEJE1','AEJE2','AEJE3','AEJE4','JEA ANCH') ) ";
						polrows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getPortByVoyageId(query), new Object[] { voyageCode });		
					} else {
						polrows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getPortByVoyageId(null), new Object[] { voyageCode });							
					}
				}
				podrows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.GET_POD, new Object[] { voyageCode });	
				
				
			}else if (isAgent && !portList.equalsIgnoreCase(null) ) {
				String query = "and  ( from_port_id in (" + portList + ") ) ";
				polrows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getPortByVoyageId(query), new Object[] { voyageCode });
				podrows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.GET_POD, new Object[] { voyageCode });
			}

			for (Map row : polrows) {
				polobjbean = new LoadingSummaryBean();
				String from_port_id = String.valueOf(row.get("from_port_id"));
				String port_sequence = String.valueOf(row.get("port_sequence"));
				String port = port_sequence + "-" + from_port_id;
				polobjbean.setId(port);
				polobjbean.setText(port);
				polobjbean.setPortSeqid(port);
				alPolList.add(polobjbean);
			}
			objResultBean.setListPolList(alPolList);

			for (Map row1 : podrows) {
				podobjbean = new LoadingSummaryBean();
				String from_port_id = String.valueOf(row1.get("from_port_id"));
				String port_sequence = String.valueOf(row1.get("port_sequence"));
				String port = port_sequence + "-" + from_port_id;
				podobjbean.setId(port);
				podobjbean.setText(port);
				podobjbean.setPortSeqid(port);
				alPodList.add(podobjbean);
			}

			objResultBean.setListPodList(alPodList);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getVoyagePortList", e);
		}
		return objResultBean;

	}

	@Override
	public boolean checkexistvoyage(String voyage) {
		boolean isResult = false;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.sCheckExistVoyage, new Object[] { voyage });
			if (rows.size() != 0) {
				isResult = true;
			} else {
				isResult = false;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isResult;
	}

	@Override
	public String getVoaygeParty(String voyage) {
		String voyageParty = "";
		List<Map<String, Object>> rows =null;
		try {
			rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.CHECK_VOYAGE_OPERATION, new Object[] { voyage });
			if (rows.size() != 0) {
				for (Map<String, Object> row : rows) {
					voyageParty = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("vsl_operation_flag")));
				}
			}
			if(CommonExcelUtils.checkEmptyString(voyageParty).equals("")){
				rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getVoyageParty, new Object[] { voyage });
				if (rows.size() != 0) {
					for (Map<String, Object> row : rows) {
						voyageParty = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("FLAG")));
					}
				}
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return voyageParty;
	}

	/**
	 * 
	 * @param voyage
	 * @param pol
	 * @param polSequence
	 * @param methodId -- If 1 means, while Approval scenario 
	 * @return
	 */
	@Override
	public boolean checkETD(String voyage, String pol, int polSequence,int methodId) {
		boolean isResult = false;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.checkETD1, new Object[] { voyage, pol, polSequence });

			if(methodId == 1 || methodId == 0 ){
				@SuppressWarnings("deprecation")
				int checkDeptReportExist = jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.CHECK_DEPARTURE_EXIST_OR_NOT, new Object[] { voyage, pol, polSequence });
				if(checkDeptReportExist > 0){
					isResult = true;
				}else{
					isResult = false;
				}
			}
			
			int checkDeptReportExistForVoyagePort = jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.CHECK_DEPARTURE_EXIST_OR_NOT_FOR_VOYAGE, new Object[] { voyage, pol, polSequence });
			
			if (rows.size() != 0 && isResult==false && methodId ==0 && checkDeptReportExistForVoyagePort==0) {
				for (Map<String, Object> rowValues : rows) {

					String eta = String.valueOf(rowValues.get("eta"));
					int stayHrs = CommonExcelUtils.convertStringToInt(String.valueOf(rowValues.get("stayhrs")));
					int stayMin = CommonExcelUtils.convertStringToInt(String.valueOf(rowValues.get("stayMin")));
					int stayHrsCon = CommonExcelUtils.convertStringToInt(String.valueOf(rowValues.get("STAY_HRS_CON")));
					SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy hh:MM");
					Date date = dateFormat.parse(eta);

					Calendar calendar = Calendar.getInstance();
					calendar.setTime(date);
					calendar.add(Calendar.HOUR, stayHrs);
					calendar.add(Calendar.MINUTE, stayMin);
					calendar.add(Calendar.HOUR, stayHrsCon);

					SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
					String stringtoDate = dateFormat1.format(calendar.getTime());

					List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.checkETD, new Object[] { stringtoDate,stringtoDate,
							voyage, pol, polSequence });
					if (rows1.size() > 0) {
						isResult = true;
					} else {
						isResult = false;
					}

				}

			} 
			

		} catch (DataAccessException | ParseException e) {
			//LOGGER.error("Error", e);
		}
		return isResult;
	}
	
	
	
	
	@Override
	public boolean checkETDforo(String voyage, String pol, int polSequence,int methodId) {
		boolean isResult = false;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.checkETD1, new Object[] { voyage, pol, polSequence });

			
			
			if (rows.size() != 0 && isResult==false) {
				for (Map<String, Object> rowValues : rows) {

					String eta = String.valueOf(rowValues.get("eta"));
					int stayHrs = CommonExcelUtils.convertStringToInt(String.valueOf(rowValues.get("stayhrs")));
					int stayMin = CommonExcelUtils.convertStringToInt(String.valueOf(rowValues.get("stayMin")));
					int stayHrsCon = CommonExcelUtils.convertStringToInt(String.valueOf(rowValues.get("STAY_HRS_CON")));
					SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy hh:MM");
					Date date = dateFormat.parse(eta);

					Calendar calendar = Calendar.getInstance();
					calendar.setTime(date);
					calendar.add(Calendar.HOUR, stayHrs);
					calendar.add(Calendar.MINUTE, stayMin);
					calendar.add(Calendar.HOUR, stayHrsCon);

					SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
					String stringtoDate = dateFormat1.format(calendar.getTime());

					List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.checkETD, new Object[] { stringtoDate,stringtoDate,
							voyage, pol, polSequence });
					if (rows1.size() > 0) {
						isResult = true;
					} else {
						isResult = false;
					}

				}

			} 
			

		} catch (DataAccessException | ParseException e) {
			//LOGGER.error("Error", e);
		}
		return isResult;
	}
	
	
	
	
	
	
	
	
	
	@Override
	public boolean checkdepartuerhdr(String voyage, String pol, int polSequence) {
		boolean isResult = false;
		try {

			
			
			int checkDeptReportExistForVoyagePort = jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.CHECK_DEPARTURE_EXIST_OR_NOT_FOR_VOYAGE, new Object[] { voyage, pol, polSequence });
			if(checkDeptReportExistForVoyagePort > 0){
				isResult = false;
			}else{
				isResult = true;
			}
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isResult;
	}
	
	
	
	

	@Override
	public boolean checkApprvedaft48hrs(String voyage, String pol, String polSequence) {
		boolean isResult = false;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.after48approvedloading, new Object[] { voyage, pol,
					polSequence });
			if (rows.size() != 0) {
				isResult = true;
			} else {
				isResult = false;
			}
			if (!isResult) {
				List<Map<String, Object>> rowss = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.checkininvoice, new Object[] { voyage, pol,
						polSequence });
				if (rowss.size() > 0) {
					isResult = true;
				} else {
					isResult = false;
				}
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return isResult;
	}

	@Override
	public String getExVoyage(String bookingReqid) {
		String exVoyage = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getExVoyage, bookingReqid);
			if (rows.size() != 0) {
				for (Map<String, Object> row : rows) {
					exVoyage = String.valueOf(row.get("ex_voyage"));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return exVoyage;
	}

	
	@Override
	public String getSailingDate(String voyage, String pol, String polSequence, String pod, String podSequence) {
		String returnsailingDate = "";
		String query = "";
		List<Map<String, Object>> rows = null;
		try {

			query = "SELECT distinct to_Char(sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT FROM loading_summary where  VOYAGE_ID='" + voyage
					+ "' and POL='" + pol + "' and PORT_SEQUENCE ='" + polSequence + "'";
			if (!("").equals(pod)) {
				query = query + " and POD='" + pod + "'";
			}
			rows = jdbcTemplate.queryForList(query);

			if (rows.size() != 0) {
				for (Map<String, Object> row1 : rows) {
					returnsailingDate = CommonExcelUtils.checkEmptyString(String.valueOf(row1.get("SAILING_DT")));
				}
			}

			if (returnsailingDate.equals("")) {
				query = "select to_Char(vessel_sailed,'dd/MM/yyyy hh24:mi') as vessel_sailed from vessel_departure_hdr where voyage_no='" + voyage
						+ "' and PORT_ID='" + pol + "' and PORT_SEQUENCE ='" + polSequence + "'";

				if (!pod.equals("")) {
					query = query + "and NEXT_PORT='" + pod + "'";
				}
				rows = jdbcTemplate.queryForList(query);

				if (rows.size() != 0) {
					for (Map<String, Object> row : rows) {
						returnsailingDate = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("vessel_sailed")));
					}
				}
			}

			if (returnsailingDate.equals("")) {
				query = "SELECT distinct null_or_empty(to_char (etd ,'dd/mm/yyyy hh24:mi'), to_char((eta + interval '1 HOUR'*(stay_hrs+stay_hrs_con+berth_hour) + interval '1 minute'*(stay_min+berth_min)), 'dd/mm/yyyy hh24:mi')) ETD FROM VOYAGE a, VOYAGE_PORT b where a.VOYAGE_ID = b.VOYAGE_ID and a.voyage_id ='" + voyage + "' and "
						+ "FROM_PORT_ID='" + pol + "' and PORT_SEQUENCE='" + polSequence + "'";
				
//				<<<<< Commented due to issue while inserting NIL Loading as the below conditions satisfies and makes the sailing date empty >>>>>        //
				
//				if (!"select".equals(pol)) {
//					query = query + " and TO_PORT_ID='" + pol + "'";
//				}
				rows = jdbcTemplate.queryForList(query);

				if (rows.size() != 0) {
					for (Map<String, Object> row2 : rows) {
						returnsailingDate = CommonExcelUtils.checkEmptyString(String.valueOf(row2.get("ETD")));
					}
				}

			}

			if (returnsailingDate.equals("")) {
				Date date = new Date();
				returnsailingDate = CommonExcelUtils.getCurrentDateToStringwithTime(date);
			}

		} catch (Exception e) {

		}
		return returnsailingDate;
	}

	@Override
	public int getCountDays(String sailingDate) {
		int countDays = 0;

		try {
			SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
			Date date = dateFormat1.parse(sailingDate);
			sailingDate = dateFormat1.format(date);

			//String query = "select trunc(sysdate -to_date('" + sailingDate + "','dd/MM/yyyy'))as days from dual";
			
			String query ="select NOW()::date - to_date('" + sailingDate + "','dd/MM/yyyy')::date as days ";

			countDays = jdbcTemplate.queryForInt(query);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return countDays;
	}

	@Override
	public String getShowSailingDate(String voyage, String pol, String polSequence, String pod, String slotAc,int id) {
		String sailingDate = "";
		String query = "";
		List<Map<String, Object>> rows = null;
		try {
			String tablName = (id == 0 ) ? "LOADING_SUMMARY" : "LOADING_SUMMARY_DRAFT" ; 
					
			String whereCond = "VOYAGE_ID = '" + voyage + "' and POL = '" + pol + "' and trim(PORT_SEQUENCE) = '" + polSequence.trim() + "'";

			if (!("").equals(pod)) {
				whereCond = whereCond + " and POD ='" + pod + "' ";
			}

			query = "select distinct to_Char(sailing_dt,'dd/MM/yyyy hh24:mi') as sailing_dt from "+tablName+" where " + whereCond;

			rows = jdbcTemplate.queryForList(query);
			if (rows.size() != 0) {
				for (Map<String, Object> row1 : rows) {
					sailingDate = CommonExcelUtils.checkEmptyString(String.valueOf(row1.get("sailing_dt")));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sailingDate;
	}

	/**
	 * Add View lOading Summary
	 */
	@Override
	public List<LoadingSummaryBean> getViewAddLoadingSummary(String vessel, String voyage, String pol, String polSequence, String pod, String slotAc,
			String stack,String mloName) {
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		String bookingquery = "";
		String poldtl = "", poddtl = "", polseq = "";
		LoadingSummaryBean objLoadingSummaryBean = null;
		try {

			bookingquery = bookingId(vessel, voyage, pol, pod, polSequence, slotAc, stack,mloName);

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(bookingquery);
			if (rows.size() != 0) {
				for (Map<String, Object> row : rows) {

					objLoadingSummaryBean = new LoadingSummaryBean();
					objLoadingSummaryBean.setDefaultcheckBoxId(true);
					objLoadingSummaryBean.setBookingReqId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("BOOK_REQ_ID"))));
					objLoadingSummaryBean.setBookDetailId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("book_dtl_id"))));
					objLoadingSummaryBean.setBookingDate(CommonExcelUtils.getCurrentDateToString((Timestamp) (row.get("BOOK_REQ_DT"))));
					objLoadingSummaryBean.setSectorId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("sector_id"))));
					objLoadingSummaryBean.setRotationNo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation_no"))));
					objLoadingSummaryBean.setTranshipmentdtlId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("TRANSHIPMENT_DTL_ID"))));
					String slotHeaderId = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SLOT_AC")));
					String slotAccount = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("slot_hdr_name")));
					String slotAccountIddtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("slot")));
					String slotHeaderdtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("slot_name")));
//					if (!slotHeaderId.equals("")) {
//						objLoadingSummaryBean.setSlotId(slotHeaderId);
//						objLoadingSummaryBean.setSlotName(slotAccount);
//					} else {
						objLoadingSummaryBean.setSlotId(slotAccountIddtl);
						objLoadingSummaryBean.setSlotName(slotHeaderdtl);
//					}

					objLoadingSummaryBean.setMlo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO"))));
					objLoadingSummaryBean.setMloName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO_SHORT_NAME"))));
					poldtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POL")));
					polseq = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POLSEQ")));
					poddtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD")));
					polseq = polseq.replaceAll("\\s", "");
					objLoadingSummaryBean.setPol(polseq + "-" + poldtl);
					objLoadingSummaryBean.setPod(poddtl);
					objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("PODSEQ"))));
					objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("FPOD"))));

					objLoadingSummaryBean.setFlag(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("FLAG"))));
					objLoadingSummaryBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M20"))));
					objLoadingSummaryBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M40"))));
					objLoadingSummaryBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M45"))));
					objLoadingSummaryBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D20"))));
					objLoadingSummaryBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D40"))));
					objLoadingSummaryBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D45"))));
					objLoadingSummaryBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R20"))));
					objLoadingSummaryBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R40"))));
					objLoadingSummaryBean.setOOG20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG20"))));
					objLoadingSummaryBean.setOOG40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG40"))));
					objLoadingSummaryBean.setrI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI20"))));
					objLoadingSummaryBean.setrI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI40"))));
					objLoadingSummaryBean.setmH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MH40"))));
					objLoadingSummaryBean.setDH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DH40"))));
					objLoadingSummaryBean.setrH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RH40"))));
					objLoadingSummaryBean.setdI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI20"))));
					objLoadingSummaryBean.setdI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI40"))));
					
					objLoadingSummaryBean.setdI45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI45"))));
					
					objLoadingSummaryBean.setmI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI20"))));
					objLoadingSummaryBean.setmI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI40"))));
					objLoadingSummaryBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ODO20"))));
					objLoadingSummaryBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ODO40"))));
					objLoadingSummaryBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI20"))));
					objLoadingSummaryBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI40"))));
					
					objLoadingSummaryBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_20"))));
					objLoadingSummaryBean.setIm20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_20"))));
					objLoadingSummaryBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_40"))));
					objLoadingSummaryBean.setIm40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IM51_40"))));
					objLoadingSummaryBean.setOogslotLoss(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG_SLOT_LOSS"))));
					objLoadingSummaryBean.setTotalTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("TOTAL_TUES"))));
					objLoadingSummaryBean.setWeight(Double.parseDouble(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("WEIGHT")))));
					objLoadingSummaryBean.setREMARKS(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("REMARKS"))));
					objLoadingSummaryBean.setWoNumber(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("WO_NO"))));
					objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("STACK"))));
					objLoadingSummaryBean.setInvoiceTo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("INVOICE_TO"))));
					objLoadingSummaryBean.setImCharge(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("IMCHARGE"))));
					objLoadingSummaryBean.setShipment(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SHIPMENT"))));
					objLoadingSummaryBean.setApprovedBy(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("APPROVED_BY"))));
					objLoadingSummaryBean.setTotal20(Integer.parseInt(String.valueOf(row.get("TOTAL20"))));
					objLoadingSummaryBean.setTotal40(Integer.parseInt(String.valueOf(row.get("TOTAL40"))));
					objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT"))));
					objLoadingSummaryBean.setSubSlot(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT_name"))));
					objLoadingSummaryBean.setSpecial(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("special"))));
					objLoadingSummaryBean.setExvoyage(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("ex_voyage"))));
					objLoadingSummaryBean.setBookingStatus(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("status"))));
					objLoadingSummaryBean.setShipper(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("shipper"))));
					objLoadingSummaryBean.setBillingTerms(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("BILLING_TERMS"))));
					alLoadingSummaryBean.add(objLoadingSummaryBean);
				}

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}

		return alLoadingSummaryBean;
	}

	/**
	 * Method to get booking details
	 * 
	 * @param loadingSummary
	 * @return query
	 */
	public String bookingId(String vessel, String voyage, String pol, String pod, String polSequence, String slotAc, String stack,String mloName) {
		String query = null;
		String whereCond = "br.voyage_no = '" + voyage + "' and brdn.POL = '" + pol + "' and brdn.POLSEQ = '" + polSequence + "'";

		if (!("").equals(pod)) {
			whereCond = whereCond + " and brdn.POD ='" + pod + "'";
		}

		if (!("").equals(slotAc)) {
			whereCond = whereCond + " and brdn.SLOT ='" + slotAc + "'";
		}
		if (!("").equals(stack)) {
			whereCond = whereCond + " and brdn.STACK ='" + stack + "'";
		}
		
		if (!("").equals(mloName)) {
			whereCond = whereCond + " and brdn.mlo ='" + mloName + "'";
		}


		query = "SELECT br.BOOK_REQ_ID , brdn.book_dtl_id ,brdn.BOOK_REQ_DT,br.sector_id,br.ROTATION_NO,brdn.TRANSHIPMENT_DTL_ID,br.SLOT_AC,get_company(br.SLOT_AC) AS slot_hdr_name,brdn.slot ,get_company(brdn.slot) AS slot_name ,brdn.MLO ,get_company(brdn.MLO) AS MLO_SHORT_NAME ,brdn.POL ,brdn.POLSEQ ,brdn.POD ,brdn.PODSEQ,brdn.FPOD "
				+ "	,brdn.FLAG 	,brdn.M20 ,brdn.M40 ,brdn.M45 ,brdn.D20 ,brdn.D40 ,brdn.D45 ,brdn.R20,brdn.R40 ,brdn.OOG20 ,brdn.OOG40 ,brdn.RI20 ,brdn.RI40 	,brdn.MH40 ,brdn.DH40 ,brdn.RH40 ,brdn.DI20 ,brdn.DI40, brdn.DI45,brdn.MI20,brdn.MI40, brdn.ODO20,brdn.ODO40,brdn.OOGI20, brdn.OOGI40 ,brdn.FLEXI_20   ,brdn.FLEXI_40 "
				+ "	,brdn.IM51_20 "
				+ " ,brdn.IM51_40 "
				+ "	,brdn.TOTAL_TUES "
				+ "	,brdn.WEIGHT "
				+ "	,brdn.OOG_SLOT_LOSS "
				+ "	,brdn.REMARKS "
				+ "	,brdn.WO_NO "
				+ "	,brdn.STACK "
				+ "	,brdn.INVOICE_TO "
				+ "	,brdn.IMCHARGE "
				+ "	,brdn.SHIPMENT "
				+ "	,brdn.APPROVED_BY,brdn.ex_voyage,brdn.status "
				+ "	,(COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IM51_20,0) ) AS total20 "
				+ "	,(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IM51_40,0) ) AS TOTAL40 "
				+ "	,brdn.SUBSLOT "
				+ "	,get_company(brdn.SUBSLOT) AS SUBSLOT_name ,special,shipper,BILLING_TERMS "
				+ "FROM BOOKING_REQUEST_HEADER br "
				+ "INNER JOIN BOOKING_REQUEST_DETAIL brdn ON br.BOOK_REQ_ID = brdn.BOOK_REQ_ID  where "
				+ whereCond
				+ " AND	brdn.APPROVED_BY IS NULl  AND brdn.book_dtl_id NOT IN (select book_dtl_id from LOADING_SUMMARY where book_dtl_id is not null )";

		return query;
	}

	/**
	 * Insert values in Loading table
	 **/
	@Override
	@Transactional
	public LoadingSummaryResult insertLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean, LoadingSummaryBean listLoadingSummarybean,
			String blgenerated, String exvoyage, String userId) {
		LoadingSummaryResult objInsResult = new LoadingSummaryResult();
		boolean isSucces = false;
		String loadingid = "";
		int polSequence = 0, podSequence = 0;
		String pol = "", pod = "", fpod = "",nilerror= "";
		int value = 0;
		try {

			// Check for NIL Loading with respect to voyage and the POL - included by Moorthy on 17-02-2025
			@SuppressWarnings("deprecation")
			int count = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getNILCount_beforeLoading, new Object[] {objLoadingSummaryDTOBean.getVoyage(), objLoadingSummaryDTOBean.getPol()},Integer.class);

			if (count != 0) {
				nilerror = "NIL Loading already available for this Voyage and POL, Please remove the NIL Loading and Booking and then proceed to include the loadings";
			}
	
			if(nilerror.isEmpty()) {
			// insert into Loading table
			String sailingDate = objLoadingSummaryDTOBean.getSailingDate();

			loadingid = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getAutoGenerateLoadingId, String.class);
			String voyageId = objLoadingSummaryDTOBean.getVoyage();
			String bookDtlId = listLoadingSummarybean.getBookDetailId();
			String pollist[] = objLoadingSummaryDTOBean.getPol().split("-");
			polSequence = Integer.parseInt(pollist[0]);
			pol = pollist[1];

			podSequence = Integer.parseInt(listLoadingSummarybean.getPodSequence());
			pod = listLoadingSummarybean.getPod();

			fpod = listLoadingSummarybean.getFpod();
			String slotCode = listLoadingSummarybean.getSlotId();
			String mlo = listLoadingSummarybean.getMlo();
			int m20 = listLoadingSummarybean.getM20();
			int m40 = listLoadingSummarybean.getM40();
			int m45 = listLoadingSummarybean.getM45();
			int d20 = listLoadingSummarybean.getD20();
			int d40 = listLoadingSummarybean.getD40();
			int d45 = listLoadingSummarybean.getD45();
			int r20 = listLoadingSummarybean.getR20();
			int r40 = listLoadingSummarybean.getR40();
			int oog20 = listLoadingSummarybean.getOOG20();
			int oog40 = listLoadingSummarybean.getOOG40();
			int ri20 = listLoadingSummarybean.getrI20();
			int ri40 = listLoadingSummarybean.getrI40();
			int mh40 = listLoadingSummarybean.getmH40();
			int dh40 = listLoadingSummarybean.getDH40();
			int rh40 = listLoadingSummarybean.getrH40();
			int di20 = listLoadingSummarybean.getdI20();
			int di40 = listLoadingSummarybean.getdI40();
			
			int di45 = listLoadingSummarybean.getdI45();
			
			int mi20 = listLoadingSummarybean.getmI20();
			int mi40 = listLoadingSummarybean.getmI40();
			
			int odo20 = listLoadingSummarybean.getOdo20();
			int odo40 = listLoadingSummarybean.getOdo40();
			int oogi20 = listLoadingSummarybean.getOogi20();
			int oogi40 = listLoadingSummarybean.getOogi40();
			
			int flexi20 = listLoadingSummarybean.getFlexi20();
			int flexi40 = listLoadingSummarybean.getFlexi40();
			double weight = listLoadingSummarybean.getWeight();
			int oogsl = listLoadingSummarybean.getOogslotLoss();
			String remarks = listLoadingSummarybean.getREMARKS();
			String wo = listLoadingSummarybean.getWoNumber();
			int IM20 = listLoadingSummarybean.getIm20();
			int IM40 = listLoadingSummarybean.getIm40();
			String stack = CommonExcelUtils.returnEmptyNull(listLoadingSummarybean.getStack());
			String inCharge = listLoadingSummarybean.getImCharge();
			String invoiceTo = listLoadingSummarybean.getInvoiceTo();
			String shipment = listLoadingSummarybean.getShipment();
			String shipper = listLoadingSummarybean.getShipper();
			String flag = listLoadingSummarybean.getFlag();
			String subSlot = listLoadingSummarybean.getSubSlotId();
			String special = listLoadingSummarybean.getSpecial();
			int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + IM40) * 2));
			int totMoves = m20 + m40  + m45 + d20 + d40 + d45 + r20 + r40 + oog20 +oog40 + ri20 + ri40 + flexi20 +flexi40 + IM20 + IM40;
			String bilTerms=listLoadingSummarybean.getBillingTerms();
					 
			Object[] paramsDtl = new Object[] { loadingid, bookDtlId, voyageId, CommonUtil.stringToSqlDateTimestamp(sailingDate,CommonUtil.DISPLAY_DATE_TIME_FORMAT_HH), mlo, pol, polSequence, pod, podSequence, fpod, m20, m40,
					m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, di45, mi20, mi40,odo20,odo40,oogi20,oogi40, flexi20, flexi40, totTues,
					weight, oogsl, remarks, wo, IM20, IM40, stack, inCharge, invoiceTo, shipment, shipper, blgenerated, exvoyage, slotCode, userId,
					flag, subSlot, special,totMoves,bilTerms};
			value = jdbcTemplate.update(LoadingSummaryQueryUtil.SInsertLoadingSummary, paramsDtl);
//			if (value != 0) {
				isSucces = updateBookingRequstdtl(listLoadingSummarybean.getBookDetailId());

				UserLog userLog = userlogDao.userLogForInsert(listLoadingSummarybean, loadingid, userId);
				auditLogDao.auditLogForInsert(listLoadingSummarybean, userLog, null);
				objInsResult.setSuccess(isSucces);
//			}
			}else {
				objInsResult.setError(nilerror);
				objInsResult.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			objInsResult.setError(error[0] + "-" + error[1]);
		}
		return objInsResult;
	}

	private boolean updateBookingRequstdtl(String bookDetailId) {
		boolean isSucces = false;
		String query = "";
		try {

			query = "update BOOKING_REQUEST_DETAIL set approved_by = 'Y', approved_date = NOW(), status='C' where book_dtl_id = '" + bookDetailId
					+ "'";
			int value = jdbcTemplate.update(query);
			if (value != 0) {
				isSucces = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSucces;
	}

	/**
	 * Modify Loading Summary
	 */
	@Override
	public List<LoadingSummaryBean> getViewModifyLoadingSummary(String voyage, String polName, String polSequence, String podName, String slotAc,
			String methodName, String stack,String mloName) {
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		String loadingquery = "";
		try {
			if (methodName.equalsIgnoreCase("modify")) {
				loadingquery = queryForLoadingModify(voyage, polName, podName, polSequence, slotAc, stack, mloName);

			} else if (methodName.equalsIgnoreCase("adminModify")) {
				loadingquery = queryForLoadingAdminModify(voyage, polName, podName, polSequence, slotAc, stack, mloName);
			}else if(methodName.equalsIgnoreCase("adminDelete")){
				loadingquery = queryForadminDelete(voyage, polName, podName, polSequence, slotAc, stack, mloName);
			}

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(loadingquery);
			if (rows.size() != 0) {
				alLoadingSummaryBean = valuesMappedfromRowstoBean(rows);

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}

		return alLoadingSummaryBean;
	}

	private String whereCondition(String voyage, String polName, String podName, String polSequence, String slotAc, String stack,String mloName){
		String queryConstraint="";
		
		if(!("").equals(voyage)){
			queryConstraint += " AND VOYAGE_ID = '" + voyage + "'";
		}
		if(!("").equals(polName)){
			queryConstraint +=" AND POL = '" + polName + "' and PORT_SEQUENCE = '" + polSequence + "'";
		}
		if (!("").equals(podName)) {
			queryConstraint += " AND POD ='" + podName + "'";
		}

		if (!("").equals(slotAc)) {
			queryConstraint += " AND SLOT_CODE ='" + slotAc + "'";
		}

		if (!("").equals(stack)) {
			queryConstraint += " AND STACK_TYPE ='" + stack + "'";
		}

		if(!("").equals(mloName)){
			queryConstraint += " AND mlo= '" + mloName + "'";
		}
		return queryConstraint;
	}
	
	private String queryForLoadingAdminModify(String voyage, String polName, String podName, String polSequence, String slotAc, String stack,String mloName) {
		String query = whereCondition(voyage, polName, podName, polSequence, slotAc, stack,mloName).equals("") ?  " order by loading_id desc" : (whereCondition(voyage, polName, podName, polSequence, slotAc, stack,mloName) + "order by loading_id desc");
		
		return  "SELECT voyage_id ,LOADING_ID ,BOOK_DTL_ID ,SAILING_DT ,MLO ,get_company(mlo) AS mlo_short_name	,POL ,PORT_SEQUENCE ,POD ,POD_SEQ ,FPOD "
				+ "	,M20 "
				+ "	,M40 "
				+ "	,M45 "
				+ "	,D20 "
				+ "	,D40 "
				+ "	,D45 "
				+ "	,R20 "
				+ "	,R40 "
				+ "	,OOG20 "
				+ "	,OOG40 "
				+ "	,RI20 "
				+ "	,RI40 "
				+ "	,MH40 "
				+ "	,DH40 "
				+ "	,RH40 "
				+ "	,DI20 "
				+ "	,DI40 "
				
				+ "	,DI45 "
				
				+ "	,MI20 "
				+ "	,MI40 "
				
				+ "	,ODO20 "
				+ "	,ODO40 "
				+ "	,OOGI20 "
				+ "	,OOGI40 "
				
				+ "  ,FLEXI_20,FLEXI_40,IMCO_20,IMCO_40"
				+ "	,NO_OF_TEUS "
				+ "	,TOTAL_WEIGHT "
				+ "	,OOG_SLOT_LOSS "
				+ "	,REMARKS "
				+ "	,WO_NO "
				+ "	,STACK_TYPE "
				+ "	,INCHARGE "
				+ "	,INVOICE_TO "
				+ "	,SHIPMENT "
				+ "	,SHIPPER_ID "
				+ "	,BL_GENERATED "
				+ "	,EXVOYAGE "
				+ "	,SLOT_CODE "
				+ "	,get_company(SLOT_CODE) AS slot_name "
				+ "	,LOADING_DT "
				+ "	,flag "
				+ "	,(COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) ) AS total20 "
				+ "	,(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) ) AS TOTAL40 "
				+ "	,SUBSLOT "
				+ "	,get_company(SUBSLOT) AS SUBSLOT_name "
				+ "	,Total_Moves,SPECIAL,APPROVED_BY,BILLING_TERMS "
				+ "FROM LOADING_SUMMARY  where (APPROVED_BY = '' or  APPROVED_BY is null) "+query;

		

	}

	
	private String queryForadminDelete(String voyage, String polName, String podName, String polSequence, String slotAc, String stack,String mloName) {
		String query = whereCondition(voyage, polName, podName, polSequence, slotAc, stack,mloName).equals("") ?  " order by loading_id desc" : (whereCondition(voyage, polName, podName, polSequence, slotAc, stack, mloName) + "order by loading_id desc");
		return "SELECT voyage_id,loading_id,book_dtl_id,sailing_dt,mlo,Get_company(mlo) AS mlo_short_name,pol,port_sequence," 
				 	+" pod,pod_seq,fpod,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,mh40,"
				 	+" dh40,rh40,di20,di40,di45, mi20, mi40,odo20,odo40,oogi20,oogi40, FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,no_of_teus,total_weight,"
				 	+" oog_slot_loss,remarks, wo_no, stack_type,incharge,invoice_to,shipment, shipper_id, bl_generated,exvoyage,"
				 	+" slot_code,Get_company(slot_code) AS SLOT_NAME,loading_dt,flag ,"
				 	+" (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) ) AS total20 ," 
				 	+" (COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) +COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) ) AS TOTAL40, " 
				 	+" subslot,Get_company(subslot)  AS SUBSLOT_name,total_moves,SPECIAL,BILLING_TERMS FROM loading_summary where "
				 	+" APPROVED_BY = '' or  APPROVED_BY is null "+query;
	}
	
	private String queryForLoadingModify(String voyage, String polName, String podName, String polSequence, String slotAc, String stack,String mloName) {
		String query = whereCondition(voyage, polName, podName, polSequence, slotAc, stack, mloName).equals("") ?  " order by loading_id desc" : (whereCondition(voyage, polName, podName, polSequence, slotAc, stack, mloName) + "order by loading_id desc");
		return "SELECT voyage_id,loading_id,book_dtl_id,sailing_dt,mlo,Get_company(mlo) AS mlo_short_name,pol,port_sequence, "
				+ "	pod,pod_seq,fpod,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,mh40, "
				+ "	dh40,rh40,di20,di40,di45, mi20, mi40,odo20,odo40,oogi20,oogi40,FLEXI_20,FLEXI_40,IMCO_20,IMCO_40,no_of_teus,total_weight,oog_slot_loss,remarks, wo_no, "
				+ "	stack_type,incharge,invoice_to,shipment, shipper_id, bl_generated,exvoyage, slot_code, "
				+ "	Get_company(slot_code) AS SLOT_NAME,loading_dt,flag ,(COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) ) AS total20 "
				+ "	,(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) +COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) ) AS TOTAL40 "
				+ "	,subslot,Get_company(subslot)  AS SUBSLOT_name,total_moves,SPECIAL,BILLING_TERMS FROM loading_summary  where "
				+ "	(APPROVED_BY = '' or  APPROVED_BY is null) "+query ; 

	}

	@Override
	public LoadingSummaryResult modifyLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean,
			LoadingSummaryBean objModifyLoadingSummaryListBean, String userId) {
		LoadingSummaryResult objResult = new LoadingSummaryResult();
		int value = 0;
		try {
			final LoadingSummaryBean oldObject = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingSummaryDetails,
					new Object[] { objModifyLoadingSummaryListBean.getLoadingId() }, new BeanPropertyRowMapper<>(
							LoadingSummaryBean.class));

			String sailingDate = objLoadingSummaryDTOBean.getSailingDate();
			final String loadingid = objModifyLoadingSummaryListBean.getLoadingId();
			int m20 = objModifyLoadingSummaryListBean.getM20();
			int m40 = objModifyLoadingSummaryListBean.getM40();
			int m45 = objModifyLoadingSummaryListBean.getM45();
			int d20 = objModifyLoadingSummaryListBean.getD20();
			int d40 = objModifyLoadingSummaryListBean.getD40();
			int d45 = objModifyLoadingSummaryListBean.getD45();
			int r20 = objModifyLoadingSummaryListBean.getR20();
			int r40 = objModifyLoadingSummaryListBean.getR40();
			int oog20 = objModifyLoadingSummaryListBean.getOOG20();
			int oog40 = objModifyLoadingSummaryListBean.getOOG40();
			int ri20 = objModifyLoadingSummaryListBean.getrI20();
			int ri40 = objModifyLoadingSummaryListBean.getrI40();
			int mh40 = objModifyLoadingSummaryListBean.getmH40();
			int dh40 = objModifyLoadingSummaryListBean.getDH40();
			int rh40 = objModifyLoadingSummaryListBean.getrH40();
			int di20 = objModifyLoadingSummaryListBean.getdI20();
			int di40 = objModifyLoadingSummaryListBean.getdI40();
			int di45 = objModifyLoadingSummaryListBean.getdI45();
			
			int mi20 = objModifyLoadingSummaryListBean.getmI20();
			int mi40 = objModifyLoadingSummaryListBean.getmI40();
			
			int odo20 = objModifyLoadingSummaryListBean.getOdo20();
			int odo40 = objModifyLoadingSummaryListBean.getOdo40();
			int oogi20 = objModifyLoadingSummaryListBean.getOogi20();
			int oogi40 = objModifyLoadingSummaryListBean.getOogi40();
			
			int flexi20 = objModifyLoadingSummaryListBean.getFlexi20();
			int flexi40 = objModifyLoadingSummaryListBean.getFlexi40();
			double weight = objModifyLoadingSummaryListBean.getWeight();
			int oogsl = objModifyLoadingSummaryListBean.getOogslotLoss();
			String remarks = objModifyLoadingSummaryListBean.getREMARKS();
			int IM20 = objModifyLoadingSummaryListBean.getIm20();
			int IM40 = objModifyLoadingSummaryListBean.getIm40();
			int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + IM40) * 2));
			String imcoFlag = objModifyLoadingSummaryListBean.getREMARKS() == null ? "N" : (objModifyLoadingSummaryListBean.getREMARKS()
					.toUpperCase().contains("IMCO")) ? "Y" : "N";
			String flexiFlag = objModifyLoadingSummaryListBean.getREMARKS() == null ? "N" : (objModifyLoadingSummaryListBean.getREMARKS()
					.toUpperCase().contains("FLEXI")) ? "Y" : "N";
			String spl=CommonExcelUtils.returnNull(objModifyLoadingSummaryListBean.getSpecial());
			String shipment=CommonExcelUtils.returnNull(objModifyLoadingSummaryListBean.getShipment());
			String woNo=CommonExcelUtils.returnNull(objModifyLoadingSummaryListBean.getWoNumber());
			int totMoves = m20 + m40  + m45 + d20 + d40 + d45 + r20 + r40 + oog20 +oog40 + ri20 + ri40 + flexi20 +flexi40 + IM20 + IM40;


			int[] typesDtl = new int[] { Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
					Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
					Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
					Types.DOUBLE, Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,Types.VARCHAR,Types.INTEGER,
					Types.VARCHAR,Types.VARCHAR };
			Object[] paramsDtl = new Object[] { sailingDate, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40,
					di20, di40,di45, mi20, mi40,odo20,odo40,oogi20,oogi40, flexi20, flexi40, totTues, weight, oogsl, remarks, IM20, IM40, userId, imcoFlag, flexiFlag,spl,shipment,totMoves,woNo, loadingid };

			value = jdbcTemplate.update(LoadingSummaryQueryUtil.sUpdateLoadingSummary, paramsDtl, typesDtl);
			if (value != 0) {
				objResult.setSuccess(true);
				final LoadingSummaryBean newObject = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingSummaryDetails,
						new Object[] { objModifyLoadingSummaryListBean.getLoadingId() }, new BeanPropertyRowMapper<>(
								LoadingSummaryBean.class));

				UserLog userLog = userlogDao.userLogForUpdate(oldObject, newObject, loadingid, userId);
				auditLogDao.auditLogForUpdate(oldObject, newObject, userLog, loadingid);

			}

		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			objResult.setError(error[0] + "-" + error[1]);
		}
		return objResult;
	}

	@Override
	public LoadingSummaryResult deleteLoadingSummary(final String LoadingID,final String bookdtlid,String userId) {
		LoadingSummaryResult objDelsSummaryResult = new LoadingSummaryResult();
		String query = "";
		int valus = 0;
		ExecutorService executorService = Executors.newSingleThreadExecutor();
	    Future<?> futureTask = null;
		try {
			final LoadingSummaryBean oldObject = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingSummaryDetails,
					new Object[] { LoadingID }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
			int value=0;
			if(!bookdtlid.equals("")){
				query = "update BOOKING_REQUEST_DETAIL set APPROVED_BY = null, APPROVED_DATE = null, STATUS='P' where BOOK_DTL_ID = (Select BOOK_DTL_ID  from LOADING_SUMMARY where loading_id='"
						+ LoadingID + "')";
				value = jdbcTemplate.update(query);	
			}else{
				value =1;
			}
			
			if (value != 0) {
				valus = jdbcTemplate.update(LoadingSummaryQueryUtil.sDeleteLoadingSummary, LoadingID);
			}
			if (valus != 0) {
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.GET_JVNO_LOADING_ID, new Object[] { LoadingID,LoadingID });
				
				for (Map row : rows) {
					// reversal logic of JVT and JVTS while loading deletion
					Connection connection = null;
					connection = jdbcTemplate.getDataSource().getConnection();
					// Loading no based
					CallableStatement cs2 = connection.prepareCall("{call sp_reverse_jvt_by_jvno('" +String.valueOf(row.get("journal_no")) + "','M001')}");
					cs2.execute();
					cs2.close();
					// End reversal logic of JVT and JVTS while loading deletion
				}
				
//				futureTask = executorService.submit(() -> {
//	                try {
//						int voyageCount = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.GET_VOYAGE_COMPANY_COUNT, new Object[] { LoadingID.trim() }, Integer.class);
//
//						String voyageCompany = "";
//						if (voyageCount > 0) {
//							voyageCompany = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.GET_VOYAGE_COMPANY, new Object[] { LoadingID.trim() }, String.class);
//						} else {
//							voyageCompany = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.GET_VOYAGE_COMPANY_FROM_BK, new Object[] { LoadingID.trim() }, String.class);
//						}
//
//						if (!voyageCompany.equalsIgnoreCase("")) {
//							Connection connection1 = null;
//							connection1 = jdbcTemplate.getDataSource().getConnection();
//							CallableStatement cs3 = connection1.prepareCall("{call sp_reverse_jvpr('" + LoadingID.trim() + "','M001','" + voyageCompany.trim() + "')}");
//							cs3.execute();
//							cs3.close();
//						}
//	                } catch (Exception e) {
//	                    e.printStackTrace();
//	                    String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
//	                    objDelsSummaryResult.setError(error[0] + "-" + error[1]);
//	                }
//	            });

				objDelsSummaryResult.setSuccess(true);
				UserLog userLog = userlogDao.userLogForDelete(oldObject, LoadingID, userId);
				auditLogDao.auditLogForDelete(oldObject, userLog, LoadingID);

			}
		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			objDelsSummaryResult.setError(error[0] + "-" + error[1]);
		}
		return objDelsSummaryResult;
	}

	@Override
	public List<LoadingSummaryBean> getViewApproveLoadingSummary(String voyage, String polName, String polSequence, String podName, String slotAc,
			String stack,String mloName) {
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		String viewquery = "";
		try {

			viewquery = queryForLoadingView(voyage, polName, podName, polSequence, slotAc, stack, mloName);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(viewquery);
			if (rows.size() != 0) {
				alLoadingSummaryBean = valuesMappedfromRowstoBean(rows);
			}

		} catch (Exception ae) {
			ae.printStackTrace();
		}
		return alLoadingSummaryBean;
	}

	private String queryForLoadingView(String voyage, String polName, String podName, String polSequence, String slotAc, String stack,String mloName) {
		String query = whereCondition(voyage, polName, podName, polSequence, slotAc, stack, mloName).equals("") ?  " order by loading_id desc" : (whereCondition(voyage, polName, podName, polSequence, slotAc, stack, mloName) + "order by loading_id desc");
		return 	"SELECT voyage_id,loading_id,book_dtl_id,sailing_dt,mlo,Get_company(mlo) AS mlo_short_name,pol,port_sequence, "
						+ "	pod,pod_seq,fpod,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,ri40,mh40, "
						+ "	dh40,rh40,di20,di40,di45, mi20, mi40,odo20,odo40,oogi20,oogi40, no_of_teus,total_weight,oog_slot_loss,remarks, wo_no, FLEXI_20, FLEXI_40, IMCO_20, IMCO_40, "
						+ "	stack_type,incharge,invoice_to,shipment, shipper_id, bl_generated,exvoyage, slot_code, "
						+ "	Get_company(slot_code) AS SLOT_NAME,loading_dt,flag ,(COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) ) AS total20 "
						+ "	,(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) +COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) ) AS TOTAL40 "
						+ "	,subslot,Get_company(subslot)  AS SUBSLOT_name,total_moves,SPECIAL,BILLING_TERMS FROM loading_summary where " 
						+" (APPROVED_BY = '' or  APPROVED_BY is null) "+query; 

		

	}

	@Override
	public List<LoadingSummaryBean> getViewUnlockLoadingSummary(String voyage, String polName, String polSequence, String podName, String slotAc,
			String methodName, String stack,String mloName) {
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		String whereCond = "";
		String viewUnlockQuery = null;
		try {
			if (methodName.equalsIgnoreCase("unlock")) {
				/*String query = whereCondition(voyage, polName, podName, polSequence, slotAc, stack).equals("") ?  " order by loading_id desc" : (whereCondition(voyage, polName, podName, polSequence, slotAc, stack) + "order by loading_id desc");
				viewUnlockQuery = "select voyage_id,LOADING_ID,MLO,get_company(mlo) as mlo_short_name,POL,PORT_SEQUENCE,POD, "
						+ "	POD_SEQ,POD,FPOD,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40, "
						+ "	MH40,DH40,RH40,DI20,DI40,MI20,MI40,FLEXI_20,FLEXI_40,NO_OF_TEUS,TOTAL_WEIGHT,OOG_SLOT_LOSS "
						+ "	,REMARKS,WO_NO,IMCO_20,IMCO_40,STACK_TYPE,INCHARGE,INVOICE_TO,SHIPMENT,SHIPPER_ID,BL_GENERATED "
						+ "	,EXVOYAGE,SLOT_CODE,get_company(SLOT_CODE) as slot_name,flag, "
						+ "	(COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20, 0) + COALESCE(OOG20, 0) + COALESCE(RI20, 0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) ) AS total20, "
						+ "	(COALESCE(M40, 0) + COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40, 0) + COALESCE(OOG40, 0) + COALESCE(RI40, 0) +COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) ) AS TOTAL40, "
						+ "	SUBSLOT,get_company(SUBSLOT) as SUBSLOT_name,Total_Moves,SPECIAL "
						+ "	from LOADING_SUMMARY  where "
						+ "	 (UNLOCK_BY = '' or  UNLOCK_BY is null) AND (APPROVED_BY IS NOT NULL ) "+query;
				*/
				
				whereCond = "lo.voyage_id = '" + voyage + "' and lo.pol = '" + polName + "' and trim(lo.PORT_SEQUENCE) = '" + polSequence + "'";

				if (!("").equals(podName)) {
					whereCond = whereCond + " and lo.pod ='" + podName + "'";
				}

				if (!("").equals(slotAc)) {
					whereCond = whereCond + " and lo.SLOT_CODE ='" + slotAc + "'";
				}

				if (!("").equals(stack)) {
					whereCond = whereCond + " and lo.STACK_TYPE ='" + stack + "'";
				}
				if (!("").equals(mloName)) {
					whereCond = whereCond + " and lo.mlo ='" + mloName + "'";
				}
				
				viewUnlockQuery =" select lo.voyage_id,lo.LOADING_ID,lo.MLO,get_company(lo.mlo) AS mlo_short_name,lo.POL,lo.PORT_SEQUENCE "
						+" ,lo.POD,lo.POD_SEQ,lo.POD,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40 "
						+" ,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40,lo.DH40,lo.RH40,lo.DI20,lo.DI40,lo.DI45,lo.MI20,lo.MI40 ,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40 "
						+" ,lo.FLEXI_20,lo.FLEXI_40,lo.NO_OF_TEUS,lo.TOTAL_WEIGHT,lo.OOG_SLOT_LOSS,lo.REMARKS,lo.WO_NO "
						+" ,lo.IMCO_20,lo.IMCO_40,lo.STACK_TYPE,lo.INCHARGE,lo.INVOICE_TO,lo.SHIPMENT,lo.SHIPPER_ID "
						+" ,lo.BL_GENERATED,lo.EXVOYAGE,lo.SLOT_CODE,get_company(lo.SLOT_CODE) AS slot_name "
						+" ,lo.flag,(COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20, 0) + COALESCE(lo.OOG20, 0) + COALESCE(lo.RI20, 0) + COALESCE(lo.FLEXI_20, 0) + COALESCE(lo.IMCO_20, 0)) AS total20 "
						+" ,(COALESCE(lo.M40, 0) + COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40, 0) + COALESCE(lo.OOG40, 0) + COALESCE(lo.RI40, 0) + COALESCE(lo.FLEXI_40, 0) + COALESCE(lo.IMCO_40, 0)) AS TOTAL40 "
						+" ,lo.SUBSLOT,get_company(lo.SUBSLOT) AS SUBSLOT_name,lo.Total_Moves,lo.SPECIAL,lo.BILLING_TERMS "
						+" from loading_summary lo left JOIN BILL_OF_LADING_HDR bL on lo.loading_id=bl.loading_no "
						+" where (lo.UNLOCK_BY = '' OR lo.UNLOCK_BY IS NULL) AND (lo.APPROVED_BY IS NOT NULL) AND "
						+  whereCond 
						+" and lo.loading_id not in (SELECT  LOADING_no FROM correction_advise where status IN ('W','PA')) "
						+" and ( " 
						+" bl_no NOT IN ( SELECT bl_no FROM SINGLEINVOICE_BL_DTL WHERE voyage ='" + voyage + "') and "
						+" bl_no NOT IN ( SELECT bl_no FROM generalinvoice_hdr ghdr "
						+" INNER JOIN general_invoice_bl gib on ghdr.invoice_no=gib.invoice_no where ghdr.voyage_code='" + voyage + "') "
						+ " and   bl_no NOT IN (select bl_no from revenue_completion) "
						+ " and   bl_no NOT IN (select bl_no from revenue_completion_close ) "
						+ " and   bl_no NOT IN (select bl_no from phc_invoice_bl_dtl ) "
						+ " or bl_no is null) ORDER BY lo.LOADING_ID ";
			
			}
			if (methodName.equalsIgnoreCase("adminunlock")) {
				whereCond = "lo.voyage_id = '" + voyage + "' and lo.pol = '" + polName + "' and trim(lo.PORT_SEQUENCE) = '" + polSequence + "'";

				if (!("").equals(podName)) {
					whereCond = whereCond + " and lo.pod ='" + podName + "'";
				}

				if (!("").equals(slotAc)) {
					whereCond = whereCond + " and lo.SLOT_CODE ='" + slotAc + "'";
				}

				if (!("").equals(stack)) {
					whereCond = whereCond + " and lo.STACK_TYPE ='" + stack + "'";
				}

				
				if (!("").equals(mloName)) {
					whereCond = whereCond + " and lo.mlo ='" + mloName + "'";
				}
				/*viewUnlockQuery = "select lo.voyage_id,lo.LOADING_ID,lo.MLO,get_company(lo.mlo) as mlo_short_name,lo.POL,lo.PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.POD,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20	,lo.RI40,lo.MH40	,lo.DH40	,lo.RH40	,lo.DI20	,lo.DI40	,lo.MI20	,lo.MI40	,lo.FLEXI_20,lo.FLEXI_40	,lo.NO_OF_TEUS	,lo.TOTAL_WEIGHT,lo.OOG_SLOT_LOSS	,lo.REMARKS	,lo.WO_NO	,lo.IMCO_20	,lo.IMCO_40,lo.STACK_TYPE,lo.INCHARGE	,lo.INVOICE_TO	,lo.SHIPMENT	,lo.SHIPPER_ID	,lo.BL_GENERATED	,lo.EXVOYAGE,lo.SLOT_CODE,get_company(lo.SLOT_CODE) as slot_name,lo.flag,(COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20, 0) + COALESCE(lo.OOG20, 0) + COALESCE(lo.RI20, 0) + COALESCE(lo.FLEXI_20,0) + COALESCE(lo.IMCO_20,0) ) AS total20,(COALESCE(lo.M40, 0) + COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40, 0) + COALESCE(lo.OOG40, 0) + COALESCE(lo.RI40, 0) +COALESCE(lo.FLEXI_40,0) + COALESCE(lo.IMCO_40,0) ) AS TOTAL40,lo.SUBSLOT,get_company(lo.SUBSLOT) as SUBSLOT_name,lo.Total_Moves,lo.SPECIAL from loading_summary lo where lo.loading_id  in (select loading_no from BILL_OF_LADING_HDR where bl_no not in ( select bl_no  from SINGLEINVOICE_BL_DTL where voyage='"
						+ voyage
						+ "')) and "
						+ whereCond
						+ " and (lo.UNLOCK_BY = '' or  lo.UNLOCK_BY is null) "
						+ " union all "
						+ " select lo.voyage_id,lo.LOADING_ID,lo.MLO,get_company(lo.mlo) as mlo_short_name,lo.POL,lo.PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.POD,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20	,lo.RI40,lo.MH40	,lo.DH40	,lo.RH40	,lo.DI20	,lo.DI40	,lo.MI20	,lo.MI40	,lo.FLEXI_20,lo.FLEXI_40	,lo.NO_OF_TEUS	,lo.TOTAL_WEIGHT,lo.OOG_SLOT_LOSS	,lo.REMARKS	,lo.WO_NO	,lo.IMCO_20	,lo.IMCO_40,lo.STACK_TYPE,lo.INCHARGE	,lo.INVOICE_TO	,lo.SHIPMENT	,lo.SHIPPER_ID	,lo.BL_GENERATED	,lo.EXVOYAGE,lo.SLOT_CODE,get_company(lo.SLOT_CODE) as slot_name,lo.flag,(COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20, 0) + COALESCE(lo.OOG20, 0) + COALESCE(lo.RI20, 0) + COALESCE(lo.FLEXI_20,0) + COALESCE(lo.IMCO_20,0) ) AS total20,(COALESCE(lo.M40, 0) + COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40, 0) + COALESCE(lo.OOG40, 0) + COALESCE(lo.RI40, 0) +COALESCE(lo.FLEXI_40,0) + COALESCE(lo.IMCO_40,0) ) AS TOTAL40,lo.SUBSLOT,get_company(lo.SUBSLOT) as SUBSLOT_name,lo.Total_Moves,lo.SPECIAL from loading_summary lo where "
						+ whereCond + " and lo.BL_GENERATED='C' and (lo.UNLOCK_BY = '' or  lo.UNLOCK_BY is null) ";
				*/
				
				viewUnlockQuery =" select lo.voyage_id,lo.LOADING_ID,lo.MLO,get_company(lo.mlo) AS mlo_short_name,lo.POL,lo.PORT_SEQUENCE "
						+" ,lo.POD,lo.POD_SEQ,lo.POD,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40 "
						+" ,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40,lo.DH40,lo.RH40,lo.DI20,lo.DI40,lo.DI45,lo.MI20,lo.MI40 ,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40 "
						+" ,lo.FLEXI_20,lo.FLEXI_40,lo.NO_OF_TEUS,lo.TOTAL_WEIGHT,lo.OOG_SLOT_LOSS,lo.REMARKS,lo.WO_NO "
						+" ,lo.IMCO_20,lo.IMCO_40,lo.STACK_TYPE,lo.INCHARGE,lo.INVOICE_TO,lo.SHIPMENT,lo.SHIPPER_ID "
						+" ,lo.BL_GENERATED,lo.EXVOYAGE,lo.SLOT_CODE,get_company(lo.SLOT_CODE) AS slot_name "
						+" ,lo.flag,(COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20, 0) + COALESCE(lo.OOG20, 0) + COALESCE(lo.RI20, 0) + COALESCE(lo.FLEXI_20, 0) + COALESCE(lo.IMCO_20, 0)) AS total20 "
						+" ,(COALESCE(lo.M40, 0) + COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40, 0) + COALESCE(lo.OOG40, 0) + COALESCE(lo.RI40, 0) + COALESCE(lo.FLEXI_40, 0) + COALESCE(lo.IMCO_40, 0)) AS TOTAL40 "
						+" ,lo.SUBSLOT,get_company(lo.SUBSLOT) AS SUBSLOT_name,lo.Total_Moves,lo.SPECIAL,lo.BILLING_TERMS "
						+" from loading_summary lo left JOIN BILL_OF_LADING_HDR bL on lo.loading_id=bl.loading_no "
						+" where (lo.UNLOCK_BY = '' OR lo.UNLOCK_BY IS NULL)  AND (lo.APPROVED_BY IS NOT NULL) AND "
						+  whereCond  
						+" and lo.loading_id not in (SELECT  LOADING_no FROM correction_advise where status IN ('W','PA')) "
						+" and ( " 
						+" bl_no NOT IN ( SELECT bl_no FROM SINGLEINVOICE_BL_DTL WHERE voyage ='" + voyage + "') and "
						+" bl_no NOT IN ( SELECT bl_no FROM generalinvoice_hdr ghdr "
						+" INNER JOIN general_invoice_bl gib on ghdr.invoice_no=gib.invoice_no where ghdr.voyage_code='" + voyage + "') "
						+ " and   bl_no NOT IN (select bl_no from revenue_completion) "
						+ " and   bl_no NOT IN (select bl_no from revenue_completion_close )"
						+ " and   bl_no NOT IN (select bl_no from phc_invoice_bl_dtl ) "
						+ " or bl_no is null) ORDER BY lo.LOADING_ID";
			
			}

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(viewUnlockQuery);
			if (rows.size() != 0) {
				alLoadingSummaryBean = valuesMappedfromRowstoBean(rows);
			}

		} catch (Exception ae) {
			ae.printStackTrace();
		}
		return alLoadingSummaryBean;
	}

	@Override
	public boolean checkLoadingId(String voyage, String pol, String polSequence) {
		boolean isLoadingId = false;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.checkLoading,
					new Object[] { voyage, pol, polSequence });

			if (rows.size() > 0) {
				isLoadingId = false;
			} else {
				isLoadingId = true;
			}

		} catch (Exception ae) {
			ae.printStackTrace();
		}
		return isLoadingId;
	}

	@Override
	public boolean checkApproveDate(String voyage, String pol, String polSequence) {
		boolean isSuccess = false;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.checkApprove,
					new Object[] { voyage, pol, polSequence });
			if (rows.size() > 0) {
				isSuccess = false;
			} else {
				isSuccess = true;
			}
		} catch (Exception ae) {
			ae.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public boolean checkSailingDate(String voyage, String pol, String polSequence) {
		boolean isSuccess = false;
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.checkSailing,
					new Object[] { voyage, pol, polSequence });

			if (rows.size() > 0) {
				isSuccess = false;
			} else {
				isSuccess = true;
			}
		} catch (Exception ae) {
			ae.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public LoadingSummaryResult approveLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean, LoadingSummaryBean ListIteratornext,
			String userId, Map purchasequoteMP) {
		LoadingSummaryResult objResult = new LoadingSummaryResult();
		boolean isSucces = false;
		int value = 0;
		try {
			final String loadingid = ListIteratornext.getLoadingId();
			final LoadingSummaryBean oldObject = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingSummaryDetails,
					new Object[] { loadingid }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
//			String PqNo = null;
			Map pqMap = new HashMap<>();
			if(purchasequoteMP!=null && purchasequoteMP.size()>1){
				try{
					pqMap = (Map) purchasequoteMP.get(ListIteratornext.getVoyage()+"~"+ListIteratornext.getPortSequence()+"-"+ ListIteratornext.getPol()+"~"+ListIteratornext.getPodSequence()+"-"+ListIteratornext.getPod()) ;
					if(pqMap==null || pqMap.isEmpty()){
						pqMap = (Map) purchasequoteMP.get(ListIteratornext.getVoyage()+"~"+ListIteratornext.getPortSequence()+"-"+ListIteratornext.getPol()+"~"+ListIteratornext.getPod()) ;
					}
				}catch(Exception e){
					e.printStackTrace();
					pqMap=new HashMap<>();
				}
			}
			String blgenerateFlag =jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.blCheckQuery,new Object[] { ListIteratornext.getLoadingId() }, String.class);
			if (!(blgenerateFlag).equals("C")) {
				String vessel = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.sGetVesselId,new Object[]{ListIteratornext.getVoyage()},String.class);
				String voyage = ListIteratornext.getVoyage();
				String pol = ListIteratornext.getPol();
				String pod = ListIteratornext.getPod();
				String blNo = getBlNo(pol,pod);
				String pot = CommonExcelUtils.checkEmptyString(ListIteratornext.getPot());
				String fpod = ListIteratornext.getFpod();
				String mlo = ListIteratornext.getMlo();
				String shipper = ListIteratornext.getShipper();
				double weight = ListIteratornext.getWeight();

				// Here mlo code Act as consignee and notify party. as in Old
				// feederTech
				String mloName = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.get_MLO_Name, new Object[] { mlo }, String.class);
				String consignee = mloName;
				String notifyParty = consignee;
				String delivery = ListIteratornext.getPlaceOfreceipt();
				String freightPaidAt = ListIteratornext.getFreightToPaidAT();
				int total = ListIteratornext.getTotalTues();

				if (!pot.equals("")) {
					pod = fpod;
				}
				String goodsDesciption = getContainerDescription(ListIteratornext);
				int[] typesDtl = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.VARCHAR,
						Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				Object[] paramsDtl = new Object[] { blNo, loadingid, mlo, shipper, consignee, voyage, pol, pod, pot, fpod, delivery, freightPaidAt,
						notifyParty, total, goodsDesciption, weight, voyage, userId, vessel,pqMap.get(loadingid) };
				value = jdbcTemplate.update(LoadingSummaryQueryUtil.sGenerateBill, paramsDtl, typesDtl);

				/*SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
				 String sCurrentdate = sdf.format(new Date());
				String slothdr = jdbcTemplate.queryForObject(TdrConvertQueryUtil.GET_SLOT_MSG_ID, String.class);
				jdbcTemplate.update(LoadingSummaryQueryUtil.INSERT_SLOT_LOAD_LIST, new Object[] { slothdr,sCurrentdate, userId, ListIteratornext.getLoadingId() });

				jdbcTemplate.update(LoadingSummaryQueryUtil.INSERT_SLOT_LOAD_DTL_LIST, new Object[] { slothdr, ListIteratornext.getLoadingId() }); */
				
				try {

				    String bookDtlId = jdbcTemplate.queryForObject(
				            "select book_dtl_id from loading_summary where loading_id = ?",
				            new Object[] { ListIteratornext.getLoadingId() },
				            String.class);

				    String quotationNo = jdbcTemplate.queryForObject(
				            "select quotation_no from booking_request_detail where book_dtl_id = ?",
				            new Object[] { bookDtlId },
				            String.class);

				    // Quotation is optional. If not available, skip the validation.
				    if (quotationNo != null && !quotationNo.trim().isEmpty()) {

				        Map<String, Object> quotationData = jdbcTemplate.queryForMap(
				                "select valid_from, valid_till, remarks from quotation_port_pair where quotation_no = ?",
				                new Object[] { quotationNo });

				        Timestamp validFrom = (Timestamp) quotationData.get("valid_from");
				        Timestamp validTill = (Timestamp) quotationData.get("valid_till");
				        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
				        Date sailingDt = sdf.parse(ListIteratornext.getSailingDate());
				        Timestamp sailingDate = new Timestamp(sailingDt.getTime());

				        if (sailingDate.after(validTill)) {

				            String remarks = quotationData.get("remarks") == null
				                    ? ""
				                    : quotationData.get("remarks").toString();

				            String message = "The valid till date is extended because the sailing date is not within the quotation valid period.";

				            if (!remarks.contains(message)) {
				                remarks = remarks.isEmpty()
				                        ? message
				                        : remarks + "\n" + message;
				            }

				            jdbcTemplate.update(
				                    "update quotation_port_pair set valid_till = ?, remarks = ? where quotation_no = ?",
				                    new Object[] { sailingDate, remarks, quotationNo });
				        }
				    }

				} catch (Exception e) {
				    e.printStackTrace();
				}

				if (value > 0) {
					jdbcTemplate.update(LoadingSummaryQueryUtil.sApproveLoading, new Object[] { userId, ListIteratornext.getLoadingId() });
					jdbcTemplate.update( "update loading_summary set ldpqno=? where loading_id = ?", new Object[] { pqMap.get(loadingid) , ListIteratornext.getLoadingId() });
					isSucces = true;
					objResult.setSuccess(isSucces);
					final LoadingSummaryBean newObject = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingSummaryDetails,
							new Object[] { loadingid }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));

					UserLog userLog = userlogDao.userLogForUpdate(oldObject, newObject, loadingid, userId);
					auditLogDao.auditLogForUpdate(oldObject, newObject, userLog, loadingid);
				}
			} else {
				value = jdbcTemplate.update(LoadingSummaryQueryUtil.sApproveLoading, new Object[] { userId, ListIteratornext.getLoadingId() });
				if (value > 0) {
					jdbcTemplate.update( "update loading_summary set ldpqno=? where loading_id = ?", new Object[] { pqMap.get(loadingid) , ListIteratornext.getLoadingId() });
					isSucces = true;
					objResult.setSuccess(isSucces);
					final LoadingSummaryBean newObject = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingSummaryDetails,
							new Object[] { loadingid }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));

					UserLog userLog = userlogDao.userLogForUpdate(oldObject, newObject, loadingid, userId);
					auditLogDao.auditLogForUpdate(oldObject, newObject, userLog, loadingid);

				}
				String flagId="";
				int count =0;
				String trandetId="";
				 
				List<Map<String, Object>> brows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.GET_BOOKING_FLAG, new Object[] { loadingid});
				for (Map drow : brows) {
					trandetId=String.valueOf(drow.get("TRANSHIPMENT_DTL_ID"));
					flagId=String.valueOf(drow.get("trans_flag"));
				}
					List<Map<String, Object>> drows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.GET_COUNT_CONTAINER, new Object[] { trandetId,loadingid,trandetId});
					
					for (Map drow : drows) {
						count = Integer.parseInt(String.valueOf(drow.get("countdta")));
						
												
					}
				
					
					if (count > 0) {
						String updateFlag = "update TRANSHIPMENT_REQUEST_DETAIL set " + flagId + " = ?  where TRANSHIPMENT_DTL_ID = ?";
						jdbcTemplate.update(updateFlag, new Object[] { 1, trandetId });

					}else{
						if(flagId!=null && !flagId.equals("null")){
							String updateFlag = "update TRANSHIPMENT_REQUEST_DETAIL set " + flagId + " = ?  where TRANSHIPMENT_DTL_ID = ?";
							jdbcTemplate.update(updateFlag, new Object[] { 0, trandetId });
						}
					

					}
						 jdbcTemplate.update("insert into revenuposting_invoice(invoice_no,created_date) values (?,now())",new Object[]{ loadingid});
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			objResult.setError(error[0] + "-" + error[1]);
		}
		return objResult;
	}
	 public String generateJournalNumber(String sCompanyCode) {

		  String GET_LOCATION_WITH_COMPANY_ID = "select country as location from company_master where company_code = ? ";
		  String AUTO_GEN_PG_JOURNAL_NO_SIN ="SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ? ELSE rpad(MAX(JOURNAL_NO),8,?)|| "
					+ "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),8)) as int)+1 as text),4,'0') END AS JOURNAL_NO "
					+ "FROM JOURNALVOUCHER_HDR where JOURNAL_NO like ?";

		  String  AUTO_GEN_PG_JOURNAL_NO = "SELECT CASE WHEN MAX(JOURNAL_NO) IS NULL THEN ? ELSE rpad(MAX(JOURNAL_NO),6,?)|| "
					+ "lpad(cast(cast((SUBSTRING(MAX(JOURNAL_NO),6)) as int)+1 as text),4,'0') END AS JOURNAL_NO "
					+ "FROM JOURNALVOUCHER_HDR where JOURNAL_NO like ?";
		  
		  AUTO_GEN_PG_JOURNAL_NO ="select 'JVT16' || nextval('JOURNALVOUCHER_HDR_seq') JOURNAL_NO";
		  String sLocnName="";
		  String journalNo = "";
		  try{
			  System.out.println(sCompanyCode);
			 
			
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GET_LOCATION_WITH_COMPANY_ID,new Object[]{sCompanyCode});

			for(Map<String, Object> rs1:rows1){
				sLocnName = String.valueOf(rs1.get("LOCATION"));
			}
			
			
			  sLocnName = sLocnName.substring(0, 2);



		  String sJVYearWithLike = "", sJVYear = "",sJVLocn="",sJVstartingNo="";

		   String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		   sCurrentYear = sCurrentYear.substring(2);

		   if (!sLocnName.equalsIgnoreCase("DU")) {
		    sJVYearWithLike = sLocnName+"JVT" + sCurrentYear + "%";
		    sJVLocn = sLocnName+"JVT";
		    sJVYear = sLocnName+"JVT" + sCurrentYear;
		    sJVstartingNo = sLocnName+"JVT" + sCurrentYear+"00001";

		   
			
			List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO,new Object[]{sJVstartingNo,sJVLocn,sJVYearWithLike});

			for(Map<String, Object> rs1:rows2){
				journalNo = String.valueOf(rs1.get("JOURNAL_NO"));
			}
			
			

		   } else {
		    sJVYearWithLike = "JVT" + sCurrentYear + "%";
		    sJVYear = "JVT" + sCurrentYear;
		    sJVLocn = "JVT";
		    sJVstartingNo = "JVT" + sCurrentYear+"00001";


		 
		    
		    List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(AUTO_GEN_PG_JOURNAL_NO);

			for(Map<String, Object> rs1:rows2){
				journalNo = String.valueOf(rs1.get("JOURNAL_NO"));
			}
			
	 
		 

		   }

		  } catch (Exception e) {
			  e.printStackTrace();
		  }
		  return journalNo;
		 }
		 public String getRefernceNo(String sCompanyCode, String journalNumber)   {
		  String refno = "";
		  String GET_OWNERS_COMPANY = "select company_code from owners_company";

			String GET_REF_NO_FEEDER = "select replace( 'MJVT18' || to_char(COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR  where REF_NO like 'MJVT18%'";


			String GET_REF_NO_OWNERS ="select replace( 'OJVT18' || to_char( COALESCE(max(substr(REF_NO,8,5))::int,0) +1,'00000'),' ','') as ref from JOURNALVOUCHER_HDR where REF_NO like 'OJVT18%'";

		  try{
			  List<String> lOwnersCompany = new ArrayList<>();
		
		  
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(GET_OWNERS_COMPANY);

			for(Map<String, Object> rowVale:rows1){
				  lOwnersCompany.add(String.valueOf(rowVale.get("COMPANY_CODE")));
			}



		  if ("C0001".equalsIgnoreCase(sCompanyCode)) {			   

				rows1 = jdbcTemplate.queryForList(GET_REF_NO_FEEDER);

				for(Map<String, Object> rowVale:rows1){
					refno =String.valueOf(rowVale.get("ref"));
				}
				

		  } else if (lOwnersCompany.contains(sCompanyCode)) {
			 
				
				rows1 = jdbcTemplate.queryForList(GET_REF_NO_OWNERS);

				for(Map<String, Object> rowVale:rows1){
					refno =String.valueOf(rowVale.get("ref"));
				}
				
		  } else {
		   refno = journalNumber;
		  }
		  }catch(Exception e){
			  e.printStackTrace();
		  }
		  return refno;
		 }
	 public void transRevenueNotCYFO(String loadingId){

			try{
				
				List<Map<String, Object>> rows = jdbcTemplate.queryForList("select  distinct invoice_no,si_company_code from trans_posting_with_thcphc_old where invoice_no=(select * from trans_posting_with_thcphc_old where loading_id=?) AND invoice_no not in  (select substring(journal_narration,20, position('-' in substring(journal_narration,20,length(journal_narration)))-1)    from journalvoucher_dtl  where journal_no like '%JVT%')  ",new Object[]{loadingId});
				for(Map<String, Object> rs:rows){	 
					String jvno=generateJournalNumber(String.valueOf(rs.get("si_company_code")));
					String ref=getRefernceNo(String.valueOf(rs.get("si_company_code")),jvno);					
					String invoiceNo=String.valueOf(rs.get("invoice_no"));
					String si_company_code =String.valueOf(rs.get("si_company_code"));

					jdbcTemplate.update(" INSERT INTO JOURNALVOUCHER_HDR(JOURNAL_NO, JOURNAL_DATE, JOURNAL_NARRATION, "+
							  " JOURNAL_CREATED_BY, "+
							  " JOURNAL_CREATED_DT, JOURNAL_COMPANY_CODE,ref_no) "+
							  " select ?,now(),systemnarration,'M001',now(),si_company_code,? from trans_posting_with_thcphc_old  where invoice_no=? and si_company_code=? limit 1   "
							  
							  ,new Object[]{jvno,ref,invoiceNo,si_company_code} );
					
				 
					
					jdbcTemplate.update("INSERT INTO JOURNALVOUCHER_DTL (JOURNAL_NO,JOURNAL_ACCOUNT_HEAD,JOURNAL_CURRENCY,JOURNAL_EXCHANGE_RATE,JOURNAL_DEBIT, "
							+ "			 JOURNAL_CREDIT,JOURNAL_NARRATION,JOURNAL_VOYAGE,JOURNAL_VESSEL,JOURNAL_SECTOR,SUB_GROUP_CODE, "
							+ "			 JOURNAL_DEBITUSD,JOURNAL_CREDITUSD,SL_NO,SUB_ACCOUNT_CODE, "
							+ "		 COMPANY,ref_no,port,pod) "
							+ "     SELECT ?,account_head,currency,EXCHANGE_RATE,cast( DEBIT as double precision)*EXCHANGE_RATE,cast( CREDIT as double precision)*EXCHANGE_RATE,systemnarration, "
							+ "     voyage_id,vessel_id,sector_id,sub_group_code, "
							+ "     cast( DEBIT as double precision) as DEBIT,cast( credit as double precision) as credit,row_number() over (order by loading_no asc) as rownum,customer,si_company_code,?,curpol,curpod from trans_posting_with_thcphc_old where invoice_no=? and si_company_code=?"
							  
							  ,new Object[]{jvno,ref,invoiceNo,si_company_code} );					 
					 
				}

			}catch(Exception e){
				e.printStackTrace();
			}
		}

//	private String getBlNo(String pol,String pod) {
//		String blNo = null;
//		try {
//			
////			String query =
////				    "SELECT 'MOBL' || ? || ? || " +
////				    "lpad((COALESCE(MAX(CAST(regexp_replace(bl_no, '\\D', '', 'g') AS INTEGER)), 0) + 1)::text, 7, '0') " +
////				    "FROM bill_of_lading_hdr";
//			
//			String query = 
//		            "SELECT 'MOBL' || ? || ? || lpad((COALESCE(MAX(CAST(REGEXP_REPLACE(bl_no, '\\D', '', 'g') AS INTEGER)), 0) + 1)::text, 7, '0') " +
//		            "FROM bill_of_lading_hdr WHERE bl_no LIKE 'MOBL%' FOR UPDATE";
//
//			blNo = jdbcTemplate.queryForObject(query,new Object[]{pol, pod}, String.class);
//
//		} catch (Exception sqle) {
//			throw sqle;
//		}
//		return blNo;
//	}
	 
	 
	 private String getBlNo(String pol, String pod) {
		    try {

		        Long seqVal = jdbcTemplate.queryForObject("SELECT nextval('bl_global_seq')", Long.class);
		        
		        return "MOBL" + pol + pod + String.format("%07d", seqVal);

		    } catch (Exception sqle) {
		        throw new RuntimeException("Error generating unique Bill of Lading number for POL: " + pol + ", POD: " + pod, sqle);
		    }
		}

	private String getContainerDescription(LoadingSummaryBean listIteratornext) {
		String containerDescription = "";
		try {
			if (listIteratornext.getM20() != 0) {
				String m20 = " M20 " + "X " + listIteratornext.getM20() + " 20 MTY";
				containerDescription = containerDescription + m20;
			}
			if (listIteratornext.getM40() != 0) {
				String m40 = " M40 " + "X " + listIteratornext.getM40() + " 40 MTY";
				containerDescription = containerDescription + m40;
			}
			if (listIteratornext.getM45() != 0) {
				String m45 = " M45 " + "X " + listIteratornext.getM45() + " 45 MTY";
				containerDescription = containerDescription + m45;
			}

			if (listIteratornext.getD20() != 0) {
				String d20 = " D20 " + "X " + listIteratornext.getD20() + " 20 FT FCL DRY";
				containerDescription = containerDescription + d20;

			}
			if (listIteratornext.getD40() != 0) {
				String d40 = " D40 " + "X " + listIteratornext.getD40() + " 40 FT FCL DRY";
				containerDescription = containerDescription + d40;
			}
			if (listIteratornext.getD45() != 0) {
				String d45 = " D45 " + "X " + listIteratornext.getD45() + " 45 FT FCL DRY";
				containerDescription = containerDescription + d45;
			}

			if (listIteratornext.getR20() != 0) {
				String r20 = " R20 " + "X " + listIteratornext.getR20() + " 20 REEFER FCL";
				containerDescription = containerDescription + r20;
			}
			if (listIteratornext.getR40() != 0) {
				String r40 = " R40 " + "X " + listIteratornext.getR40() + " 40 REEFER FCL";
				containerDescription = containerDescription + r40;
			}

			if (listIteratornext.getrI20() != 0) {
				String ri20 = " RI20 " + "X " + listIteratornext.getrI20() + " RI20";
				containerDescription = containerDescription + ri20;
			}
			if (listIteratornext.getrI40() != 0) {
				String ri40 = " RI40 " + "X " + listIteratornext.getrI40() + " ReeferIMCO";
				containerDescription = containerDescription + ri40;
			}

			if (listIteratornext.getOOG20() != 0) {
				String oog20 = " OOG20 " + "X " + listIteratornext.getOOG20() + " OOG 20";
				containerDescription = containerDescription + oog20;
			}
			if (listIteratornext.getOOG40() != 0) {
				String oog40 = " OOG40 " + "X" + listIteratornext.getOOG40() + " OOG 40";
				containerDescription = containerDescription + oog40;
			}
			
			if (listIteratornext.getFlexi20() != 0) {
				String flexi20 = " FLEXI 20 " + "X " + listIteratornext.getFlexi20() + " FLEXI 20";
				containerDescription = containerDescription + flexi20;
			}
			if (listIteratornext.getFlexi40() != 0) {
				String flexi40 = " FLEXI 40 " + "X" + listIteratornext.getFlexi40() + " FLEXI 40";
				containerDescription = containerDescription + flexi40;
			}
			
			if (listIteratornext.getIm20() != 0) {
				String im20 = " IMCO 20 " + "X " + listIteratornext.getIm20() + " IMCO 20";
				containerDescription = containerDescription + im20;
			}
			if (listIteratornext.getIm40() != 0) {
				String im40 = " IMCO 40 " + "X" + listIteratornext.getIm40() + " IMCO 40";
				containerDescription = containerDescription + im40;
			}

		} catch (Exception ae) {
			ae.printStackTrace();
		}
		return containerDescription;

	}

	@Override
	public LoadingSummaryResult unlockLoadingSummary(final String LoadingID,final String bookdtlid, String userId) {
		LoadingSummaryResult objResult = new LoadingSummaryResult();
		try {
			final LoadingSummaryBean oldObject = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingSummaryDetails,
					new Object[] { LoadingID }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
			
			int count=jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.getSlotDtls,LoadingID);
			if(count > 0){
				jdbcTemplate.update(LoadingSummaryQueryUtil.updateSlotDtls, LoadingID);	
			}
			int value = jdbcTemplate.update(LoadingSummaryQueryUtil.deleteBl, LoadingID);
			value = bookdtlid.equals("") ? 1 : value;
			if (value > 0) {
				jdbcTemplate.update(LoadingSummaryQueryUtil.unlockLoading, userId, LoadingID);
				jdbcTemplate.update(LoadingSummaryQueryUtil.deleteLoadingDraft, LoadingID);
				final LoadingSummaryBean newObject = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingSummaryDetails,
						new Object[] { LoadingID }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
				UserLog userLog = userlogDao.userLogForUpdate(oldObject, newObject, LoadingID, userId);
				auditLogDao.auditLogForUpdate(oldObject, newObject, userLog, LoadingID);
				objResult.setSuccess(true);
			}
		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getCause(e)).split(":");
			objResult.setError(error[0] + "-" + error[1]);

		}
		return objResult;
	}

	
	@Override
	public List<LoadingSummaryBean> getViewAdminUnlockLoadingSummary(String voyage, String polName, String polSequence, String podName, String slotAc,
			String stack,String mloName) {
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		List<Map<String, Object>> rowValuesforadminEditUnlockdraft = null;
		List<Map<String, Object>> rowValuesiterate = null;
		LoadingSummaryBean objLoadingSummaryBean = null;
		try {
			String query = adminEditUnlockQuery(voyage, polName, podName, polSequence, slotAc, stack,mloName);

			List<Map<String, Object>> loadingIdrows = jdbcTemplate.queryForList(query);
			if (loadingIdrows.size() != 0) {
				for (Map<String, Object> rows : loadingIdrows) {
					String loadingId = rows.get("loading_id").toString();
					String adminEditUnloakQueryDraft = adminEditUnlockQueryDraft1(voyage, polName, podName, polSequence, slotAc, loadingId, stack);
					rowValuesforadminEditUnlockdraft = jdbcTemplate.queryForList(adminEditUnloakQueryDraft);

					if (rowValuesforadminEditUnlockdraft.size() != 0) {
						rowValuesiterate = rowValuesforadminEditUnlockdraft;
					} else if (rowValuesforadminEditUnlockdraft.size() == 0) {
						String adminEditUnloakQuery = adminEditUnlockQuery1(voyage, polName, podName, polSequence, slotAc, loadingId, stack);
						List<Map<String, Object>> rowValuesforadminEditUnlock = jdbcTemplate.queryForList(adminEditUnloakQuery);
						rowValuesiterate = rowValuesforadminEditUnlock;
					}
					if (rowValuesiterate.size() > 0) {
						for (Map<String, Object> row : rowValuesiterate) {

							objLoadingSummaryBean = new LoadingSummaryBean();
							objLoadingSummaryBean.setDefaultcheckBoxId(true);
							objLoadingSummaryBean.setVoyage(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("voyage_id"))));
							objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("LOADING_ID"))));
							objLoadingSummaryBean.setLoadingDate(CommonExcelUtils.getCurrentDateToString((Timestamp) row.get("LOADING_DT")));
							objLoadingSummaryBean.setBookDetailId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("BOOK_DTL_ID"))));
							objLoadingSummaryBean.setSailingDate(CommonExcelUtils.getCurrentDateToString((Timestamp) row.get("SAILING_DT")));
							objLoadingSummaryBean.setMlo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO"))));
							objLoadingSummaryBean.setMloName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO_SHORT_NAME"))));
							objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SLOT_CODE"))));
							objLoadingSummaryBean.setSlotName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SLOT_NAME"))));

							String poldtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POL")));
							String polseq = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("PORT_SEQUENCE")));
							String poddtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD")));
							polseq = polseq.replaceAll("\\s", "");
							objLoadingSummaryBean.setPol(polseq + "-" + poldtl);
							objLoadingSummaryBean.setPod(poddtl);
							objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD_SEQ"))));
							objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("FPOD"))));

							objLoadingSummaryBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M20"))));
							objLoadingSummaryBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M40"))));
							objLoadingSummaryBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M45"))));
							objLoadingSummaryBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D20"))));
							objLoadingSummaryBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D40"))));
							objLoadingSummaryBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D45"))));
							objLoadingSummaryBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R20"))));
							objLoadingSummaryBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R40"))));
							objLoadingSummaryBean.setOOG20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG20"))));
							objLoadingSummaryBean.setOOG40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG40"))));
							objLoadingSummaryBean.setrI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI20"))));
							objLoadingSummaryBean.setrI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI40"))));
							objLoadingSummaryBean.setmH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MH40"))));
							objLoadingSummaryBean.setDH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DH40"))));
							objLoadingSummaryBean.setrH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RH40"))));
							objLoadingSummaryBean.setdI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI20"))));
							objLoadingSummaryBean.setdI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI40"))));
							
							objLoadingSummaryBean.setdI45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI45"))));
							
							objLoadingSummaryBean.setmI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI20"))));
							objLoadingSummaryBean.setmI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI40"))));
							
							objLoadingSummaryBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ODO20"))));
							objLoadingSummaryBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ODO40"))));
							objLoadingSummaryBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI20"))));
							objLoadingSummaryBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI40"))));
							
							objLoadingSummaryBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_20"))));
							objLoadingSummaryBean.setIm20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_20"))));
							objLoadingSummaryBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_40"))));
							objLoadingSummaryBean.setIm40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_40"))));
							objLoadingSummaryBean.setOogslotLoss(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG_SLOT_LOSS"))));
							objLoadingSummaryBean.setTotalTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("NO_OF_TEUS"))));
							objLoadingSummaryBean.setWeight(CommonExcelUtils.convertStringToDouble((String.valueOf(row.get("TOTAL_WEIGHT")))));
							objLoadingSummaryBean.setREMARKS(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("REMARKS"))));
							objLoadingSummaryBean.setWoNumber(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("WO_NO"))));
							objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("STACK_TYPE"))));
							objLoadingSummaryBean.setImCharge(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("INCHARGE"))));
							objLoadingSummaryBean.setInvoiceTo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("INVOICE_TO"))));
							objLoadingSummaryBean.setShipment(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SHIPMENT"))));
							objLoadingSummaryBean.setApprovedBy(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("APPROVED_BY"))));
							objLoadingSummaryBean.setFlag(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("flag"))));
							objLoadingSummaryBean.setShipper(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SHIPPER_ID"))));
							objLoadingSummaryBean.setTotal20(Integer.parseInt(String.valueOf(row.get("TOTAL20"))));
							objLoadingSummaryBean.setTotal40(Integer.parseInt(String.valueOf(row.get("TOTAL40"))));
							objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT"))));
							objLoadingSummaryBean.setSubSlot(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT_name"))));
							objLoadingSummaryBean.setSpecial(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("special"))));
							objLoadingSummaryBean.setBillingTerms(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("BILLING_TERMS"))));
							alLoadingSummaryBean.add(objLoadingSummaryBean);
						}
					}
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alLoadingSummaryBean;
	}

	private String adminEditUnlockQuery(String voyage, String polName, String podName, String polSequence, String slotAc, String stack,String mloName) {
		String query = whereCondition(voyage, polName, podName, polSequence, slotAc, stack ,mloName).equals("") ?  " order by loading_id desc" : (whereCondition(voyage, polName, podName, polSequence, slotAc, stack,mloName) + "order by loading_id desc");
		return "select LOADING_ID from LOADING_SUMMARY  where (APPROVED_BY != '' or  APPROVED_BY is not null) "+query;
	}

	private String adminEditUnlockQueryDraft(String voyage, String polName, String podName, String polSequence, String slotAc, String stack,String mloName) {
		String query = whereCondition(voyage, polName, podName, polSequence, slotAc, stack,mloName).equals("") ?  " order by loading_id desc" : (whereCondition(voyage, polName, podName, polSequence, slotAc, stack,mloName) + "order by loading_id desc");
		return "select LOADING_ID from LOADING_SUMMARY_Draft WHERE (approved_by != '' or approved_by is not null) "+query;
	}

	private String adminEditUnlockQueryDraft1(String voyage, String polName, String podName, String polSequence, String slotAc, String loadingId,
			String stack) {
		//String query = whereCondition(voyage, polName, podName, polSequence, slotAc, stack).equals("") ?  " order by loading_id desc" : (whereCondition(voyage, polName, podName, polSequence, slotAc, stack) + "order by loading_id desc");
		return "select voyage_id,LOADING_ID,BOOK_DTL_ID,SAILING_DT,mlo,get_company(MLO) as MLO_SHORT_NAME, "
		+ "	POL,PORT_SEQUENCE,POD,POD_SEQ,FPOD,M20,M40,M45, "
		+ "	D20,D40,D45,R20,R40,OOG20,OOG40,RI20, "
		+ "	RI40,MH40,DH40,RH40,DI20,DI40,DI45,MI20,MI40,ODO20,ODO40,OOGI20,OOGI40, "
		+ "	FLEXI_20,FLEXI_40,NO_OF_TEUS,TOTAL_WEIGHT,OOG_SLOT_LOSS,REMARKS, "
		+ "	WO_NO,IMCO_20,IMCO_40,STACK_TYPE,INCHARGE,INVOICE_TO,SHIPMENT, "
		+ "	SHIPPER_ID,BL_GENERATED	,EXVOYAGE,slot_code,get_company(slot_code) as slot_name, "
		+ "	LOADING_DT,flag, "
		+ "	(COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) ) as total20 , "
		+ "	 (COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0))  AS TOTAL40, "
		+ "	 SUBSLOT,get_company(SUBSLOT) as SUBSLOT_name,special,approved_by,BILLING_TERMS "
		+ "	 from LOADING_SUMMARY_Draft where loading_id='"+ loadingId+ "' "
		+ "	and (approved_by != '' or  approved_by is not null) ";

		
	}

	private String adminEditUnlockQuery1(String voyage, String polName, String podName, String polSequence, String slotAc, String loadingId, String stack) {
		/*String query = whereCondition(voyage, polName, podName, polSequence, slotAc, stack).equals("") ?  " order by loading_id desc" : (whereCondition(voyage, polName, podName, polSequence, slotAc, stack) + "order by loading_id desc");
		return "select voyage_id,LOADING_ID,BOOK_DTL_ID,SAILING_DT,MLO,get_company(mlo) as mlo_short_name,POL,PORT_SEQUENCE, "
		+ "POD,POD_SEQ,FPOD,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,MH40,DH40, "
		+ "RH40,DI20,DI40,DI45,MI20,MI40,ODO20,ODO40,OOGI20,OOGI40,FLEXI_20,FLEXI_40,NO_OF_TEUS,TOTAL_WEIGHT,OOG_SLOT_LOSS,REMARKS,WO_NO, "
		+ "IMCO_20,IMCO_40,STACK_TYPE,INCHARGE,INVOICE_TO,SHIPMENT,SHIPPER_ID,BL_GENERATED,EXVOYAGE,SLOT_CODE, "
		+ "get_company(SLOT_CODE) as slot_name,LOADING_DT,flag, "
		+ "(COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) ) as total20 , "
		+ " (COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) +  COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) )  AS TOTAL40, "
		+ " SUBSLOT,get_company(SUBSLOT) as SUBSLOT_name,special,BILLING_TERMS from LOADING_SUMMARY  where (APPROVED_BY != '' or  APPROVED_BY is not null) and loading_id='" + loadingId + "'";*/

		return 	 " select lo.voyage_id,lo.LOADING_ID,lo.BOOK_DTL_ID,lo.SAILING_DT,lo.MLO,get_company(lo.mlo) as mlo_short_name,lo.POL,lo.PORT_SEQUENCE, " 
				+ " lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40,lo.DH40, "
				+ " lo.RH40,lo.DI20,lo.DI40,lo.DI45,lo.MI20,lo.MI40,lo.ODO20,lo.ODO40,lo.OOGI20,lo.OOGI40,lo.FLEXI_20,lo.FLEXI_40,lo.NO_OF_TEUS,lo.TOTAL_WEIGHT,lo.OOG_SLOT_LOSS,lo.REMARKS,lo.WO_NO, " 
				+ " lo.IMCO_20,lo.IMCO_40,lo.STACK_TYPE,lo.INCHARGE,lo.INVOICE_TO,lo.SHIPMENT,lo.SHIPPER_ID,lo.BL_GENERATED,lo.EXVOYAGE,lo.SLOT_CODE, "
				+ " get_company(lo.SLOT_CODE) as slot_name,lo.LOADING_DT,lo.flag, " 
				+ " (COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20,0) + COALESCE(lo.OOG20,0) + COALESCE(lo.RI20,0) + COALESCE(lo.FLEXI_20,0) + COALESCE(lo.IMCO_20,0) ) as total20 , " 
				+ " (COALESCE(lo.M40, 0)+  COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40,0) + COALESCE(lo.OOG40,0) + COALESCE(lo.RI40,0) +  COALESCE(lo.FLEXI_40,0) + COALESCE(lo.IMCO_40,0) )  AS TOTAL40, " 
				+ " lo.SUBSLOT,get_company(lo.SUBSLOT) as SUBSLOT_name,lo.special,lo.BILLING_TERMS "
				+ " from LOADING_SUMMARY lo left JOIN BILL_OF_LADING_HDR bL on lo.loading_id=bl.loading_no "
				+ " where (lo.APPROVED_BY != '' or  lo.APPROVED_BY is not null) "
				+ " and lo.loading_id not in (SELECT  LOADING_no FROM correction_advise where status IN ('W','PA')) "
				+ " and ( bl_no NOT IN ( SELECT bl_no FROM SINGLEINVOICE_BL_DTL WHERE voyage = '"+voyage+"') and " 
				+ " bl_no NOT IN ( SELECT bl_no FROM generalinvoice_hdr ghdr  "
				+ " INNER JOIN general_invoice_bl gib on ghdr.invoice_no=gib.invoice_no where ghdr.voyage_code='"+voyage+"') " 
				+ " and   bl_no NOT IN (select bl_no from revenue_completion)  "
				+ " and   bl_no NOT IN (select bl_no from revenue_completion_close ) "
				+ " and   bl_no NOT IN (select bl_no from phc_invoice_bl_dtl ) "
				+ " or bl_no is null)   and lo.loading_id= '" + loadingId + "'";
	}

	@Override
	public boolean updateDraftLoadingList(LoadingSummaryDTOBean objLoadingSummaryDTOBean, LoadingSummaryBean ListIteratornext, String userId) {
		boolean isUpdate = false;
		int value = 0;
		try {
			int draftNew = jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.adminInlockFirst, ListIteratornext.getLoadingId());

			if (draftNew == 0) {

				jdbcTemplate.update(LoadingSummaryQueryUtil.sinsertLoadingSummaryDraft, ListIteratornext.getLoadingId());
				String sailingDate = objLoadingSummaryDTOBean.getSailingDate();
				String loadingid = ListIteratornext.getLoadingId();
				int m20 = ListIteratornext.getM20();
				int m40 = ListIteratornext.getM40();
				int m45 = ListIteratornext.getM45();
				int d20 = ListIteratornext.getD20();
				int d40 = ListIteratornext.getD40();
				int d45 = ListIteratornext.getD45();
				int r20 = ListIteratornext.getR20();
				int r40 = ListIteratornext.getR40();
				int oog20 = ListIteratornext.getOOG20();
				int oog40 = ListIteratornext.getOOG40();
				int ri20 = ListIteratornext.getrI20();
				int ri40 = ListIteratornext.getrI40();
				int mh40 = ListIteratornext.getmH40();
				int dh40 = ListIteratornext.getDH40();
				int rh40 = ListIteratornext.getrH40();
				int di20 = ListIteratornext.getdI20();
				int di40 = ListIteratornext.getdI40();
				int di45 = ListIteratornext.getdI45();
				int mi20 = ListIteratornext.getmI20();
				int mi40 = ListIteratornext.getmI40();
				int odo20 = ListIteratornext.getOdo20();
				int odo40 = ListIteratornext.getOdo40();
				int oogi20 = ListIteratornext.getOogi20();
				int oogi40 = ListIteratornext.getOogi40();
				int flexi20 = ListIteratornext.getFlexi20();
				int flexi40 = ListIteratornext.getFlexi40();
				double weight = ListIteratornext.getWeight();
				int oogsl = ListIteratornext.getOogslotLoss();
				String remarks = ListIteratornext.getREMARKS();
				int IM20 = ListIteratornext.getIm20();
				int IM40 = ListIteratornext.getIm40();
				int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + IM40) * 2));
				int adminUnlockStatus = 1;
				String spl=CommonExcelUtils.checkEmptyString(ListIteratornext.getSpecial());
				String shipment=CommonExcelUtils.checkEmptyString(ListIteratornext.getShipment());
				String woNo=CommonExcelUtils.returnNull(ListIteratornext.getWoNumber());
				Object[] paramsDtl = new Object[] { sailingDate, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40,
						di20, di40,di45, mi20, mi40,odo20,odo40,oogi20,oogi40, flexi20, flexi40, totTues, weight, oogsl, remarks, IM20, IM40, adminUnlockStatus,spl,shipment,woNo, userId, loadingid };

				value = jdbcTemplate.update(LoadingSummaryQueryUtil.sUpdateLoadingSummaryDraft, paramsDtl);
				if (value != 0) {
					isUpdate = true;
				}
			} else {
				String sailingDate = objLoadingSummaryDTOBean.getSailingDate();
				String loadingid = ListIteratornext.getLoadingId();
				int m20 = ListIteratornext.getM20();
				int m40 = ListIteratornext.getM40();
				int m45 = ListIteratornext.getM45();
				int d20 = ListIteratornext.getD20();
				int d40 = ListIteratornext.getD40();
				int d45 = ListIteratornext.getD45();
				int r20 = ListIteratornext.getR20();
				int r40 = ListIteratornext.getR40();
				int oog20 = ListIteratornext.getOOG20();
				int oog40 = ListIteratornext.getOOG40();
				int ri20 = ListIteratornext.getrI20();
				int ri40 = ListIteratornext.getrI40();
				int mh40 = ListIteratornext.getmH40();
				int dh40 = ListIteratornext.getDH40();
				int rh40 = ListIteratornext.getrH40();
				int di20 = ListIteratornext.getdI20();
				int di40 = ListIteratornext.getdI40();
				int di45 = ListIteratornext.getdI45();
				int mi20 = ListIteratornext.getmI20();
				int mi40 = ListIteratornext.getmI40();
				int odo20 = ListIteratornext.getOdo20();
				int odo40 = ListIteratornext.getOdo40();
				int oogi20 = ListIteratornext.getOogi20();
				int oogi40 = ListIteratornext.getOogi40();
				int flexi20 = ListIteratornext.getFlexi20();
				int flexi40 = ListIteratornext.getFlexi40();
				double weight = ListIteratornext.getWeight();
				int oogsl = ListIteratornext.getOogslotLoss();
				String remarks = ListIteratornext.getREMARKS();
				int IM20 = ListIteratornext.getIm20();
				int IM40 = ListIteratornext.getIm40();
				int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + IM40) * 2));
				int adminUnlockStatus = 1;
				String spl=CommonExcelUtils.checkEmptyString(ListIteratornext.getSpecial());
				String shipment=CommonExcelUtils.checkEmptyString(ListIteratornext.getShipment());
				String woNo=CommonExcelUtils.returnNull(ListIteratornext.getWoNumber());
				Object[] paramsDtl = new Object[] { sailingDate, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40,
						di20, di40,di45, mi20, mi40,odo20,odo40,oogi20,oogi40, flexi20, flexi40, totTues, weight, oogsl, remarks, IM20, IM40, adminUnlockStatus,spl,shipment,woNo, userId, loadingid };

				value = jdbcTemplate.update(LoadingSummaryQueryUtil.sUpdateLoadingSummaryDraft, paramsDtl);
				if (value != 0) {
					isUpdate = true;
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isUpdate;
	}

	/**
	 * Admin Unlock Approve
	 */

	@Override
	public List<LoadingSummaryBean> getViewAdminUnlockApproveLoadingSummary(String voyage, String polName, String polSequence, String podName,
			String slotAc, String stack,String mloName) {
		LoadingSummaryBean objLoadingSummaryBean = null;
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		List<Map<String, Object>> rowValuesforadminEditUnlockdraft = null;
		try {

			 String methodName = "adminModify";
			 alLoadingSummaryBean = getViewModifyLoadingSummary(voyage,
			 polName, polSequence, podName, slotAc, methodName, stack , mloName);
			String query = adminEditUnlockQuery(voyage, polName, podName, polSequence, slotAc, stack,mloName);
			List<Map<String, Object>> loadingIdrows = jdbcTemplate.queryForList(query);
			if (loadingIdrows.size() != 0) {
				for (Map<String, Object> rows : loadingIdrows) {
					String loadingId = rows.get("loading_id").toString();
					String adminEditUnloakQueryDraft = adminEditUnlockQueryDraft1(voyage, polName, podName, polSequence, slotAc, loadingId, stack);
					rowValuesforadminEditUnlockdraft = jdbcTemplate.queryForList(adminEditUnloakQueryDraft);
					if (rowValuesforadminEditUnlockdraft.size() != 0) {
						for (Map<String, Object> row : rowValuesforadminEditUnlockdraft) {

							objLoadingSummaryBean = new LoadingSummaryBean();
							objLoadingSummaryBean.setDefaultcheckBoxId(true);
							objLoadingSummaryBean.setVoyage(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("voyage_id"))));
							objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("LOADING_ID"))));
							objLoadingSummaryBean.setLoadingDate(CommonExcelUtils.getCurrentDateToString((Timestamp) row.get("LOADING_DT")));
							objLoadingSummaryBean.setBookDetailId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("BOOK_DTL_ID"))));
							objLoadingSummaryBean.setSailingDate(CommonExcelUtils.getCurrentDateToString((Timestamp) row.get("SAILING_DT")));
							objLoadingSummaryBean.setMlo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO"))));
							objLoadingSummaryBean.setMloName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO_SHORT_NAME"))));
							objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SLOT_CODE"))));
							objLoadingSummaryBean.setSlotName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SLOT_NAME"))));

							String poldtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POL")));
							String polseq = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("PORT_SEQUENCE")));
							String poddtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD")));
							polseq = polseq.replaceAll("\\s", "");
							objLoadingSummaryBean.setPol(polseq + "-" + poldtl);
							objLoadingSummaryBean.setPod(poddtl);
							objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD_SEQ"))));
							objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("FPOD"))));

							objLoadingSummaryBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M20"))));
							objLoadingSummaryBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M40"))));
							objLoadingSummaryBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M45"))));
							objLoadingSummaryBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D20"))));
							objLoadingSummaryBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D40"))));
							objLoadingSummaryBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D45"))));
							objLoadingSummaryBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R20"))));
							objLoadingSummaryBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R40"))));
							objLoadingSummaryBean.setOOG20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG20"))));
							objLoadingSummaryBean.setOOG40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG40"))));
							objLoadingSummaryBean.setrI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI20"))));
							objLoadingSummaryBean.setrI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI40"))));
							objLoadingSummaryBean.setmH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MH40"))));
							objLoadingSummaryBean.setDH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DH40"))));
							objLoadingSummaryBean.setrH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RH40"))));
							objLoadingSummaryBean.setdI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI20"))));
							objLoadingSummaryBean.setdI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI40"))));
							objLoadingSummaryBean.setdI45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI45"))));
							
							objLoadingSummaryBean.setmI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI20"))));
							objLoadingSummaryBean.setmI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI40"))));
							
							objLoadingSummaryBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ODO20"))));
							objLoadingSummaryBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ODO40"))));
							objLoadingSummaryBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI20"))));
							objLoadingSummaryBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI40"))));
							
							objLoadingSummaryBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_20"))));
							objLoadingSummaryBean.setIm20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_20"))));
							objLoadingSummaryBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_40"))));
							objLoadingSummaryBean.setIm40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_40"))));
							objLoadingSummaryBean.setOogslotLoss(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG_SLOT_LOSS"))));
							objLoadingSummaryBean.setTotalTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("NO_OF_TEUS"))));
							objLoadingSummaryBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("TOTAL_WEIGHT"))));
							objLoadingSummaryBean.setREMARKS(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("REMARKS"))));
							objLoadingSummaryBean.setWoNumber(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("WO_NO"))));
							objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("STACK_TYPE"))));
							objLoadingSummaryBean.setImCharge(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("INCHARGE"))));
							objLoadingSummaryBean.setInvoiceTo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("INVOICE_TO"))));
							objLoadingSummaryBean.setShipment(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SHIPMENT"))));
							objLoadingSummaryBean.setApprovedBy(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("APPROVED_BY"))));
							objLoadingSummaryBean.setFlag(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("flag"))));
							objLoadingSummaryBean.setShipper(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SHIPPER_ID"))));
							objLoadingSummaryBean.setTotal20(Integer.parseInt(String.valueOf(row.get("TOTAL20"))));
							objLoadingSummaryBean.setTotal40(Integer.parseInt(String.valueOf(row.get("TOTAL40"))));
							objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT"))));
							objLoadingSummaryBean.setSubSlot(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT_name"))));
							objLoadingSummaryBean.setSpecial(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("special"))));
							objLoadingSummaryBean.setBillingTerms(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("BILLING_TERMS"))));
							objLoadingSummaryBean.setVessel(getVesselName(objLoadingSummaryBean.getVoyage()));
							alLoadingSummaryBean.add(objLoadingSummaryBean);
						}

					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alLoadingSummaryBean;
	}

	@Override
	public List<LoadingSummaryBean> getViewAdminUnlockOldDraft(String voyage, String polName, String polSequence, String podName, String slotAc,String mloName) {
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		List<Map<String, Object>> rowValuesforadminEditUnlockdraft = null;
		String loadingId = "";
		String loadingIds = "";
		try {
			String query = adminEditUnlockQueryDraft(voyage, polName, podName, polSequence, slotAc, "",mloName);

			List<Map<String, Object>> loadingIdrows = jdbcTemplate.queryForList(query);
			if (loadingIdrows.size() != 0) {
				for (Map<String, Object> rows : loadingIdrows) {
					loadingId += "'" + rows.get("loading_id").toString() + "',";
					loadingIds = loadingId + "''";
				}

				String adminEditUnloakQueryDraft = adminEditUnlockQueryViewOldData(voyage, polName, podName, polSequence, loadingIds);
				rowValuesforadminEditUnlockdraft = jdbcTemplate.queryForList(adminEditUnloakQueryDraft);

				if (rowValuesforadminEditUnlockdraft.size() != 0) {
					alLoadingSummaryBean = valuesMappedfromRowstoBean(rowValuesforadminEditUnlockdraft);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alLoadingSummaryBean;
	}

	private String adminEditUnlockQueryViewOldData(String voyage, String polName, String podName, String polSequence, String loadingId) {
		String viewApprove;
		String whereCond = "lo.voyage_id = '" + voyage + "' and lo.pol = '" + polName + "' and lo.PORT_SEQUENCE = '" + polSequence + "'";

		if (!("").equals(podName)) {
			whereCond = whereCond + " and lo.pod ='" + podName + "'";
		}

		viewApprove = "SELECT * FROM (select lo.voyage_id,lo.LOADING_ID,lo.BOOK_DTL_ID,lo.SAILING_DT,lo.MLO,mo.mlo_short_name,lo.POL,lo.PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20	,lo.RI40	,lo.MH40	,lo.DH40	,lo.RH40	,lo.DI20	,lo.DI40	,lo.DI45,lo.MI20,lo.MI40 ,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40 , lo.FLEXI_20,lo.FLEXI_40	,lo.NO_OF_TEUS	,lo.TOTAL_WEIGHT	,lo.OOG_SLOT_LOSS	,lo.REMARKS	,lo.WO_NO	,lo.IMCO_20	,lo.IMCO_40	,lo.STACK_TYPE	,lo.INCHARGE	,lo.INVOICE_TO	,lo.SHIPMENT	,lo.SHIPPER_ID	,lo.BL_GENERATED	,lo.EXVOYAGE	,lo.SLOT_CODE,get_company(lo.SLOT_CODE) as slot_name,lo.LOADING_DT,lo.flag ,(COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20, 0) + COALESCE(lo.OOG20, 0) + COALESCE(lo.RI20, 0) + COALESCE(lo.FLEXI_20,0) + COALESCE(lo.IMCO_20,0) ) AS total20,(COALESCE(lo.M40, 0) + COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40, 0) + COALESCE(lo.OOG40, 0) + COALESCE(lo.RI40, 0) +COALESCE(lo.FLEXI_40,0) + COALESCE(lo.IMCO_40,0) ) AS TOTAL40,lo.SUBSLOT,get_company(lo.SUBSLOT) as SUBSLOT_name,lo.Total_Moves,lo.SPECIAL,lo.BILLING_TERMS from LOADING_SUMMARY_DRAFT lo "
				+ "	INNER JOIN MLO_MASTER mo on lo.mlo = mo.mlo_code WHERE   "
				+ whereCond
				+ " and (lo.APPROVED_BY != '' or  lo.APPROVED_BY is not null) and lo.loading_id in("
				+ loadingId
				+ " ) "
				+ " UNION ALL "
				+ "	select lo.voyage_id,lo.LOADING_ID,lo.BOOK_DTL_ID,lo.SAILING_DT,lo.MLO,mo.mlo_short_name,lo.POL,lo.PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20	,lo.RI40	,lo.MH40	,lo.DH40	,lo.RH40	,lo.DI20	,lo.DI40	,lo.DI45,lo.MI20,lo.MI40 ,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40 , lo.FLEXI_20,lo.FLEXI_40	,lo.NO_OF_TEUS	,lo.TOTAL_WEIGHT	,lo.OOG_SLOT_LOSS	,lo.REMARKS	,lo.WO_NO	,lo.IMCO_20	,lo.IMCO_40	,lo.STACK_TYPE	,lo.INCHARGE	,lo.INVOICE_TO	,lo.SHIPMENT	,lo.SHIPPER_ID	,lo.BL_GENERATED	,lo.EXVOYAGE	,lo.SLOT_CODE,get_company(lo.SLOT_CODE) as slot_name,lo.LOADING_DT,lo.flag ,(COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20, 0) + COALESCE(lo.OOG20, 0) + COALESCE(lo.RI20, 0) + COALESCE(lo.FLEXI_20,0) + COALESCE(lo.IMCO_20,0) ) AS total20,(COALESCE(lo.M40, 0) + COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40, 0) + COALESCE(lo.OOG40, 0) + COALESCE(lo.RI40, 0) +COALESCE(lo.FLEXI_40,0) + COALESCE(lo.IMCO_40,0) ) AS TOTAL40,lo.SUBSLOT,get_company(lo.SUBSLOT) as SUBSLOT_name,lo.Total_Moves,lo.SPECIAL,lo.BILLING_TERMS from LOADING_SUMMARY lo  "
				+ " INNER JOIN MLO_MASTER mo on lo.mlo = mo.mlo_code where  "
				+ whereCond
				+ "  and (lo.APPROVED_BY != '' or  lo.APPROVED_BY is not null) and lo.loading_id in(" + loadingId + ")  )temp ORDER BY LOADING_ID ";

		return viewApprove;
	}

	@Override
	public boolean adminConfirmmodifyLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean, LoadingSummaryBean ListIteratornext, String userId) {
		int value = 0;
		LoadingSummaryResult objAdminConfrmLoadingSummaryResult = new LoadingSummaryResult();
		boolean isSuccess = false;
		boolean isResult = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			boolean billExist = modifyStatusadmin(ListIteratornext.getLoadingId(), true);
			if (!billExist) {
				Map purchasequoteMP = purchaseQuoteConfirmationMail1New(objLoadingSummaryDTOBean,0,userDetails);
				String error = purchasequoteMP.get("error").toString();
				if(error.equals("")) {
					objAdminConfrmLoadingSummaryResult = approveLoadingSummary(objLoadingSummaryDTOBean, ListIteratornext, userId,purchasequoteMP);
					isSuccess = objAdminConfrmLoadingSummaryResult.isSuccess();
					// Delete Draft Details
					if (isSuccess) {
						jdbcTemplate.update(LoadingSummaryQueryUtil.sDraftApproveLoading, userId, ListIteratornext.getLoadingId());
						value = jdbcTemplate.update(LoadingSummaryQueryUtil.deleteLoadingDraft, ListIteratornext.getLoadingId());
						if (value > 0) {
							isResult = true;
						}
						isResult = isSuccess;
					}
				}else {
					isResult = false;
				}

			} else {
				// Update Loading table
				objAdminConfrmLoadingSummaryResult = modifyLoadingSummary(objLoadingSummaryDTOBean, ListIteratornext, userId);
				isSuccess = objAdminConfrmLoadingSummaryResult.isSuccess();
				if (isSuccess) {
					jdbcTemplate.update(LoadingSummaryQueryUtil.sDraftApproveLoading, userId, ListIteratornext.getLoadingId());
					value = jdbcTemplate.update(LoadingSummaryQueryUtil.deleteLoadingDraft, ListIteratornext.getLoadingId());
					if (value > 0) {
						isResult = true;
						boolean billExist1 = modifyStatusadmin1(ListIteratornext.getLoadingId());
						if (billExist1) {
							double weight = ListIteratornext.getWeight();
							int total = ListIteratornext.getTotalTues();
							String goodsDesciption = getContainerDescription(ListIteratornext);
							jdbcTemplate.update(LoadingSummaryQueryUtil.sUpateBlRemarksLoading, weight, total, goodsDesciption, userId,
									ListIteratornext.getLoadingId());
						}

					}
					isResult = isSuccess;
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isResult;
	}

	private boolean modifyStatusadmin1(String loadingId) {

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.blValue, loadingId);
		if (rows.size() > 0) {
			return true;
		} else {
			return false;
		}

	}

	private boolean modifyStatusadmin(String loadingId, boolean flag) {

		List<Map<String, Object>> rows = null;
		try {

			if (flag) {
				rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.blValue, loadingId);

			}
			if (rows.size() != 0) {
				flag = true;

			} else {
				rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.isSecLeg, loadingId);

				if (rows.size() != 0) {
					flag = true;
				} else {
					flag = false;
				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return flag;
	}

	private boolean modifyStatus(String loadingId, boolean flag) {
		int count = 0;
		String blNo = null;

		List<Map<String, Object>> rows = null, rows1 = null;
		if (flag) {
			rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.blValue, loadingId);
			if (rows.size() != 0) {
				for (Map<String, Object> row : rows) {
					blNo = String.valueOf(row.get("bl_no"));
				}
			}
		}
		if (blNo != null) {
			count = jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.blCount, blNo);
		}
		if (count > 0) {
			flag = false;
		}

		return flag;
	}
	
	private boolean modifyStatus(String loadingId) {
		boolean flag=false;
		 List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.blValue, loadingId);
			if (rows.size() > 0) {
				flag =true;
			}
		return flag;
	}

	@Override
	public boolean updateCorrectionApprove(LoadingSummaryCorrectionBean objCBean, String userId) {
		boolean isUpdate=false;
		if(!CommonExcelUtils.checkEmptyString(objCBean.getCorrectionInv()).equals("")){
			isUpdate=true;
			updateLoadingSummaryCorrection(objCBean,userId);
		}else if(CommonExcelUtils.checkEmptyString(objCBean.getCorrectionInv()).equals("")){
			isUpdate=true;
		}
		return isUpdate;
	}

	/**
	 * This Method Modifies the existing record which is not invoiced
	 * @param objLoadingCBean
	 * @param userId
	 */
	/*private void modifyLoadingSummaryBasedOnCorrectionData(LoadingSummaryCorrectionBean objLoadingCBean, String userId) {
		int value=0;
		try {
			final LoadingSummaryBean oldObject = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingSummaryDetails,
					new Object[] { objLoadingCBean.getLoadingId() }, new BeanPropertyRowMapper<LoadingSummaryBean>(
							LoadingSummaryBean.class));

			String sailingDate = objLoadingCBean.getSailingDate();
			final String loadingid = objLoadingCBean.getLoadingId();
			String pollist[] = objLoadingCBean.getPol().split("-");
			int polSequence = Integer.parseInt(pollist[0]);
			String pol = pollist[1];

			int podSequence = Integer.parseInt(objLoadingCBean.getPodSequence());
			String podlist[] = objLoadingCBean.getPod().split("-");
			String pod = podlist[1];

			String fpod = pod;
			String mlo = objLoadingCBean.getMlo();
			int m20 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getM20());
			int m40 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getM40());
			int m45 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getM45());
			int d20 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getD20());
			int d40 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getD40());
			int d45 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getD45());
			int r20 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getR20());
			int r40 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getR40());
			int oog20 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getOOG20());
			int oog40 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getOOG40());
			int ri20 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getrI20());
			int ri40 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getrI40());
			int mh40 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getmH40());
			int dh40 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getDH40());
			int rh40 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getrH40());
			int di20 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getdI20());
			int di40 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getdI40());
			int di45 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getdI45());
			
			int mi20 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getmI20());
			int mi40 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getmI40());
			
			int odo20 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getOdo20());
			int odo40 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getOdo40());
			int oogi20 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getOogi20());
			int oogi40 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getOogi40());
			
			int flexi20 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getFlexi20());
			int flexi40 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getFlexi40());
			double weight = objLoadingCBean.getWeight();
			int oogsl = CommonExcelUtils.convertStringToInt(objLoadingCBean.getOogslotLoss());
			String remarks = objLoadingCBean.getRemarks()+ "-"+objLoadingCBean.getCorrectionId();
			int IM20 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getIm20());
			int IM40 = CommonExcelUtils.convertStringToInt(objLoadingCBean.getIm40());
			int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + IM40) * 2));
			String imcoFlag = objLoadingCBean.getRemarks() == null ? "N" : (objLoadingCBean.getRemarks()
					.toUpperCase().contains("IMCO")) ? "Y" : "N";
			String flexiFlag = objLoadingCBean.getRemarks() == null ? "N" : (objLoadingCBean.getRemarks()
					.toUpperCase().contains("FLEXI")) ? "Y" : "N";
			String spl=CommonExcelUtils.returnNull(objLoadingCBean.getSpecial());
			String shipment=CommonExcelUtils.returnNull(objLoadingCBean.getShipment());
			int totMoves = m20 + m40  + m45 + d20 + d40 + d45 + r20 + r40 + oog20 +oog40 + ri20 + ri40 + flexi20 +flexi40 + IM20 + IM40;

			String mloName = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.get_MLO_Name, new Object[] { mlo }, String.class);
			String consignee = mloName;
			String notifyParty = consignee;

			Object[] paramsDtl = new Object[] { mlo,pol,polSequence,pod,podSequence,fpod,sailingDate, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40,
					di20, di40,di45, mi20, mi40,odo20,odo40,oogi20,oogi40, flexi20, flexi40, totTues, weight, oogsl, remarks, IM20, IM40, userId, imcoFlag, flexiFlag,spl,shipment,totMoves, loadingid };

			value = jdbcTemplate.update(LoadingSummaryQueryUtil.sUpdateLoadingSummaryCA, paramsDtl);
			if (value != 0) {
				final LoadingSummaryBean newObject = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingSummaryDetails,
						new Object[] { objLoadingCBean.getLoadingId() }, new BeanPropertyRowMapper<LoadingSummaryBean>(
								LoadingSummaryBean.class));

				UserLog userLog = userlogDao.userLogForUpdate(oldObject, newObject, loadingid, userId);
				auditLogDao.auditLogForUpdate(oldObject, newObject, userLog, loadingid);
					boolean billExist1 = modifyStatusadmin1(objLoadingCBean.getLoadingId());
					if (billExist1) {
						String goodsDesciption = getContainerDescription(objLoadingCBean);
						Object[] paramsDtl1 = new Object[] { mlo,pol,pod,fpod,consignee,notifyParty,weight, totTues, goodsDesciption, userId,
								objLoadingCBean.getLoadingId() };
						jdbcTemplate.update(LoadingSummaryQueryUtil.sUpateBlRemarksLoadingCA,paramsDtl1);
					}

				}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}*/

	/**
	 * This One Makes Existing loading which is Invoiced makes Zero
	 */
	@Transactional
	private void updateLoadingSummaryCorrection(LoadingSummaryCorrectionBean listIteratornext, String user) {
		int value = 0;
		try {
			final LoadingSummaryBean oldObject = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingSummaryDetails,
					new Object[] { listIteratornext.getLoadingId() }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
			// Constantly the Container values are zero.
			final String loadingid = listIteratornext.getLoadingId();
			int m20 = 0;
			int m40 = 0;
			int m45 = 0;
			int d20 = 0;
			int d40 = 0;
			int d45 = 0;
			int r20 = 0;
			int r40 = 0;
			int oog20 = 0;
			int oog40 = 0;
			int ri20 = 0;
			int ri40 = 0;
			int mh40 = 0;
			int dh40 = 0;
			int rh40 = 0;
			int di20 = 0;
			int di40 = 0;
			int mi20 = 0;
			int mi40 = 0;
			int flexi20 = 0;
			int flexi40 = 0;
			int oogsl = 0;
			int IM20 = 0;
			int IM40 = 0;
			int totTues =0;
			int di45 = 0;
			int odo20=0;
			int odo40=0;
			int oogi20=0;
			int oogi40=0;
			System.out.println("Updating Zero for Invoiced Loading Start - Loading ID & Correction ID - "+loadingid +" - "+listIteratornext.getCorrectionId());
			String remarks = listIteratornext.getRemarks() + " - " + listIteratornext.getCorrectionId();
			Object[] paramsDtl = new Object[] { m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40,di45, mi20, mi40,odo20,odo40,oogi20,oogi40, 
					flexi20, flexi40, totTues, oogsl, remarks, IM20, IM40, user, loadingid };

			Object[] paramsDtl1 = new Object[] {  listIteratornext.getCorrectionId(),loadingid };
			
				value = jdbcTemplate.update(LoadingSummaryQueryUtil.sUpdateLoadingSummaryCorrection, paramsDtl);
				////////added to update flag of old invoiced t/s book dtl value
				value = jdbcTemplate.update(LoadingSummaryQueryUtil.trans_booking_old_dtl_stop_assigning, paramsDtl1);
				///////////
				if (value != 0) {
				boolean billExist1 = modifyStatusadmin1(loadingid);
				if (billExist1) {
					String goodsDesciption = "";
					jdbcTemplate.update(LoadingSummaryQueryUtil.sUpateBlRemarksLoading1, totTues, goodsDesciption, user, loadingid);
				}
				final LoadingSummaryBean newObject = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingSummaryDetails,
						new Object[] { listIteratornext.getLoadingId() }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));

				UserLog userLog = userlogDao.userLogForUpdate(oldObject, newObject, loadingid, user);
				auditLogDao.auditLogForUpdate(oldObject, newObject, userLog, loadingid);
				
				Boolean Tsflag = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.GET_TS_FLAG, new Object[] { loadingid }, Boolean.class);
				if(Tsflag==true){
				Connection connection = null;
				   connection = jdbcTemplate.getDataSource().getConnection();
				   // Invoice no based
				   CallableStatement cs1 = connection.prepareCall("{call sp_reverse_JVT('"+listIteratornext.getCorrectionInv()+"','M001')}");
				   
				   cs1.execute();
				   cs1.close();

				   // Loading no based
				   CallableStatement cs2 = connection.prepareCall("{call sp_reverse_JVT('"+loadingid+"','M001')}");
				   
				   cs2.execute();
				   cs2.close();
				   
				   String voyageCompany = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.GET_VOYAGE_COMPANY, new Object[] { loadingid.trim() }, String.class);
				   CallableStatement cs3 = connection.prepareCall("{call sp_reverse_jvpr('" + loadingid.trim() + "','M001','" + voyageCompany.trim() + "')}");
				   cs3.execute();
				   cs3.close();
				}
			}
				System.out.println("Updating Zero for Invoiced Loading End - Loading ID & Correction ID - "+loadingid +" - "+listIteratornext.getCorrectionId());
			try{
				System.out.println("Updating Zero for singleinvoice_bl_dtl Start - Invoice No - "+listIteratornext.getCorrectionInv());
				List<String> BLList = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.GET_CA_BL_LIST, String.class,listIteratornext.getCorrectionInv());
				if(BLList!=null && BLList.size()>1){
					for(String bl:BLList){
						jdbcTemplate.update(LoadingSummaryQueryUtil.UPDATE_REVENUE_FOR_CA,listIteratornext.getCorrectionId(), bl);
					}
					jdbcTemplate.update(LoadingSummaryQueryUtil.UPDATE_OF_INV_BL_DTL_R,listIteratornext.getCorrectionInv(),loadingid);
				}
				System.out.println("Updating Zero for singleinvoice_bl_dtl End - Invoice No - "+listIteratornext.getCorrectionInv());

				int countDisTrac = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.CHECK_DISPUTE_STATUS_FOR_LD, new Object[] { listIteratornext.getCorrectionInv() }, Integer.class);
				if (countDisTrac > 0) {
					updateDisputeDepartment(listIteratornext.getCorrectionInv(), listIteratornext.getCorrectionId());
				}
			}catch(Exception e){
				e.printStackTrace();
			}
			
		} catch (Exception e) {
			e.printStackTrace();

		}

	}
	public boolean updateDisputeDepartment(String invoiceNumber, String caNumber) {
		DisputeCorrectionBean objChequeDepositCollectionBean = new DisputeCorrectionBean();
		String disputeId = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.disputeId, new Object[] { invoiceNumber }, String.class);
		
		try {
			objChequeDepositCollectionBean = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.GET_DISPUTE_LD_DTL,
					new Object[] { disputeId }, new BeanPropertyRowMapper<>(DisputeCorrectionBean.class));

			String oldDept = jdbcTemplate.queryForObject(DisputeCorrectionQueryUtil.department, new Object[] { objChequeDepositCollectionBean.getDisputeId() }, String.class);

			boolean deptFlag = false;
			if (oldDept.equalsIgnoreCase("DP016")){
				deptFlag = true;
			} else {
				deptFlag = false;
			}

			jdbcTemplate.update(DisputeCorrectionQueryUtil.updateQuery,
					new Object[] { "DP016", "CA ("+caNumber+") approved for this Invoice. Hence Auto Department Changed.", objChequeDepositCollectionBean.getStatus(),
							"M001", objChequeDepositCollectionBean.getBcAmount(), deptFlag, objChequeDepositCollectionBean.getDisputeId() });

			if (!oldDept.equalsIgnoreCase("DP016")) {
				jdbcTemplate.update(
						DisputeCorrectionQueryUtil.departmentInsert,
						new Object[] { objChequeDepositCollectionBean.getDisputeId(), objChequeDepositCollectionBean.getTransactionNo(),
								objChequeDepositCollectionBean.getTransactionDate(), oldDept, "DP016",
								objChequeDepositCollectionBean.getBcAmount(), objChequeDepositCollectionBean.getStatus(), "CA ("+caNumber+") approved for this Invoice. Hence Auto Department Changed.",
								"M001" });
			}
			System.out.println("Closed");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return true;

	}

	/*@Override
	public boolean addLoadingSummaryByCorrectionApprove(LoadingSummaryCorrectionBean objmodifyLoadingSummaryBean, String userId) {
		boolean isInsert=false;
		String loadingid = "";
		int polSequence = 0, podSequence = 0;
		String pol = "", pod = "", fpod = "";
		int value = 0;
		try {
			//Update Correction Advice
			jdbcTemplate.update(LoadingSummaryQueryUtil.sUpdateCorrectionAdviceapprove,new Object[] {  userId, objmodifyLoadingSummaryBean.getCorrectionCost(),objmodifyLoadingSummaryBean.getCostType(),
					 objmodifyLoadingSummaryBean.getCorrectionId() });
			
			if(!CommonExcelUtils.checkEmptyString(objmodifyLoadingSummaryBean.getCorrectionInv()).equals("")){
				jdbcTemplate.update(LoadingSummaryQueryUtil.sdeleteInvoicedSlotMessageContainer,new Object[] {  objmodifyLoadingSummaryBean.getCorrectionInv()});
			// insert into Loading table
			loadingid = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getAutoGenerateLoadingId, String.class);
			System.out.println(loadingid);
			String sailingDate = objmodifyLoadingSummaryBean.getSailingDate();
			String voyageId = objmodifyLoadingSummaryBean.getVoyage();
			String pollist[] = objmodifyLoadingSummaryBean.getPol().split("-");
			polSequence = Integer.parseInt(pollist[0]);
			pol = pollist[1];
			String bookdtlid=null;
			
			String podlist[] = objmodifyLoadingSummaryBean.getPod().split("-");
			podSequence = Integer.parseInt(podlist[0]);
			pod = podlist[1];

			
			fpod = pod;
			String slotCode = objmodifyLoadingSummaryBean.getSlotId();
			String mlo = objmodifyLoadingSummaryBean.getMlo();
			int m20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getM20());
			int m40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getM40());
			int m45 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getM45());
			int d20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getD20());
			int d40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getD40());
			int d45 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getD45());
			int r20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getR20());
			int r40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getR40());
			int oog20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getOOG20());
			int oog40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getOOG40());
			int ri20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getrI20());
			int ri40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getrI40());
			int mh40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getmH40());
			int dh40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getDH40());
			int rh40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getrH40());
			int di20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getdI20());
			int di40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getdI40());
			int di45 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getdI45());
			
			int mi20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getmI20());
			int mi40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getmI40());
			
			int odo20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getOdo20());
			int odo40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getOdo40());
			int oogi20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getOogi20());
			int oogi40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getOogi40());
			
			int flexi20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getFlexi20());
			int flexi40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getFlexi40());
			double weight = objmodifyLoadingSummaryBean.getWeight();
			int oogsl = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getOogslotLoss());
			String remarks = objmodifyLoadingSummaryBean.getCorrectionremarks() +"-"+objmodifyLoadingSummaryBean.getCorrectionId();
			String wo = CommonExcelUtils.checkEmptyString(objmodifyLoadingSummaryBean.getWoNumber());
			int IM20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getIm20());
			int IM40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getIm40());
			String stack = objmodifyLoadingSummaryBean.getStack();
			String inCharge = objmodifyLoadingSummaryBean.getImCharge();
			String invoiceTo = objmodifyLoadingSummaryBean.getInvoiceTo();
			String shipment = objmodifyLoadingSummaryBean.getShipment();
			String shipper = objmodifyLoadingSummaryBean.getShipper();
			String flag = objmodifyLoadingSummaryBean.getFlag();
			String subSlot = objmodifyLoadingSummaryBean.getSubSlotId();
			String special = objmodifyLoadingSummaryBean.getSpecial();
			String exvoyage=objmodifyLoadingSummaryBean.getExvoyage();
			String isdpa=objmodifyLoadingSummaryBean.getIsdpa();
			String bilTerms=objmodifyLoadingSummaryBean.getBillingTerms();
			int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + IM40) * 2));
			int totMoves = m20 + m40  + m45 + d20 + d40 + d45 + r20 + r40 + oog20 +oog40 + ri20 + ri40 + flexi20 +flexi40 + IM20 + IM40;

		
			Object[] paramsDtl = new Object[] { loadingid, bookdtlid, voyageId, sailingDate, mlo, pol, polSequence, pod, podSequence, fpod, m20, m40,
					m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40,di45, mi20, mi40,odo20,odo40,oogi20,oogi40, flexi20, flexi40, totTues,
					weight, oogsl, remarks, wo, IM20, IM40, stack, inCharge, invoiceTo, shipment, shipper, "C", exvoyage, slotCode, userId,
					flag, subSlot, special,isdpa,userId,bilTerms,totMoves};
			
			
			value = jdbcTemplate.update(LoadingSummaryQueryUtil.SInsertCorrectionLoadingSummary, paramsDtl);
			if (value != 0) {
				isInsert=true;
				UserLog userLog = userlogDao.userLogForInsert(objmodifyLoadingSummaryBean, loadingid, userId);
				auditLogDao.auditLogForInsert(objmodifyLoadingSummaryBean, userLog, null);
			}
			}else if(CommonExcelUtils.checkEmptyString(objmodifyLoadingSummaryBean.getCorrectionInv()).equals("")){
				modifyLoadingSummaryBasedOnCorrectionData(objmodifyLoadingSummaryBean,userId);
				isInsert=true;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isInsert;
	}*/
	
	@SuppressWarnings("deprecation")
	@Override
	public boolean rejectCorrectionApprove(String correctionid,String userId,Set<String> correctionSet) {
		boolean isDelete = false;
		int value = 0;
		try {
			//String query = "DELETE FROM CORRECTION_ADVISE WHERE FC_ADVISE_NO IN ( " + correctionid + " )";
			String query = "UPDATE  correction_advise_detail SET REJECTED_BY= '"+userId+"',rejected_date =NOW() WHERE fc_advise_no_dtl IN ( " + correctionid + " )";
			value = jdbcTemplate.update(query);
			if (value > 0) {
				isDelete = true;
			}
			
			if(correctionSet.size() > 0){
				for(String rsCorrection :correctionSet){
					int count=jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.Check_Correction_detail_count,rsCorrection);
					if(count == 0){
						query = "UPDATE  correction_advise  SET STATUS='R' , REJECTED_BY= '"+userId+"',rejected_date =NOW() WHERE fc_advise_no IN ('" + rsCorrection + "')";
						value = jdbcTemplate.update(query);
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isDelete;
	}

	@Override
	public List<LoadingSummaryBean> getViewLoadingSummary(String voyage, String pol, String polSequence, String pod, String slotAc, String LoadingId,
			String stack,String mloName) {
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		String finalQuery = "";
		try {

			finalQuery = finalViewQuery(voyage, pol, pod, polSequence, slotAc, LoadingId, stack,mloName);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(finalQuery);
			if (rows.size() != 0) {
				alLoadingSummaryBean = valuesMappedfromRowstoBean(rows);

			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return alLoadingSummaryBean;
	}

	private String finalViewQuery(String voyage, String polName, String podName, String polSequence, String slotAc, String loadingid, String stack,String mloName) {
		String viewQuery;
		String whereCond = "";
		if (loadingid.equals("")) {
			whereCond = "voyage_id = '" + voyage + "' and pol = '" + polName + "' and PORT_SEQUENCE = '" + polSequence + "'";

			if (!("").equals(podName)) {
				whereCond = whereCond + " and pod ='" + podName + "'";
			}

			if (!("").equals(slotAc)) {
				whereCond = whereCond + " and SLOT_CODE ='" + slotAc + "'";
			}

			if (!("").equals(stack)) {
				whereCond = whereCond + " and STACK_TYPE ='" + stack + "'";
			}
			if (!("").equals(mloName)) {
				whereCond = whereCond + " and mlo ='" + mloName + "'";
			}

		} else {
			whereCond = "LOADING_ID ='" + loadingid + "'";
		}
		viewQuery = "select  voyage_id,LOADING_ID,BOOK_DTL_ID,SAILING_DT,MLO,get_company(mlo) as mlo_short_name,POL,trim(PORT_SEQUENCE) as PORT_SEQUENCE,"
				+ "POD,POD_SEQ,FPOD,M20,M40,M45,D20,D40,D45,R20,R40,OOG20,OOG40,RI20,RI40,MH40,DH40,RH40,DI20,DI40,DI45,MI20,MI40,ODO20,ODO40,OOGI20,OOGI40,"
				+ "FLEXI_20,FLEXI_40,NO_OF_TEUS	,TOTAL_WEIGHT,OOG_SLOT_LOSS	,REMARKS,WO_NO,IMCO_20,IMCO_40,STACK_TYPE,INCHARGE"
				+ ",get_payer_shortname(INVOICE_TO) as INVOICE_TO,SHIPMENT,SHIPPER_ID,BL_GENERATED,EXVOYAGE,SLOT_CODE,get_company(SLOT_CODE) as slot_name,LOADING_DT"
				+ ",flag,"
				+ "(COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20 ,"
				+ "(COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) +COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) )  AS TOTAL40,"
				+ "SUBSLOT,get_company(SUBSLOT) as SUBSLOT_name,Total_Moves,special,approved_by,BILLING_TERMS from LOADING_SUMMARY  where "
				+ whereCond + " order by pod,mlo";
//		System.out.println(viewQuery);
		return viewQuery;
	}

	@Override
	public List<LoadingSummaryBean> getSlotList(String voyage, String pol, String polSequence, String pod, String slotAc, String LoadingId, String stack) {
		ArrayList<LoadingSummaryBean> alResult = new ArrayList<>();
		String viewQuery = "";
		String whereCond = "";
		LoadingSummaryBean objLoadingSummaryBean = null;
		try {

			if (LoadingId.equals("")) {
				whereCond = "lo.voyage_id = '" + voyage + "' and lo.pol = '" + pol + "' and lo.PORT_SEQUENCE = '" + polSequence + "'";

				if (!("").equals(pod)) {
					whereCond = whereCond + " and lo.pod ='" + pod + "'";
				}

				if (!("").equals(slotAc)) {
					whereCond = whereCond + " and lo.SLOT_CODE ='" + slotAc + "'";
				}

				if (!("").equals(stack)) {
					whereCond = whereCond + " and lo.STACK_TYPE ='" + stack + "'";
				}

			} else {
				whereCond = "lo.LOADING_ID ='" + LoadingId + "'";
			}

			viewQuery = "select distinct SLOT_CODE, get_company(SLOT_CODE) as slot_name  from LOADING_SUMMARY lo  where " + whereCond
					+ " order by slot_name";
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {
					objLoadingSummaryBean = new LoadingSummaryBean();
					objLoadingSummaryBean.setSlotId(String.valueOf(rows.get("SLOT_CODE")));
					objLoadingSummaryBean.setSlotName(String.valueOf(rows.get("slot_name").toString()));
					objLoadingSummaryBean.setColumn20("20'S");
					objLoadingSummaryBean.setColumn40("40'S");
					objLoadingSummaryBean.setColumntotal("Total Teus");
					objLoadingSummaryBean.setColumnWeight("weight");
					alResult.add(objLoadingSummaryBean);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResult;
	}

	@Override
	public List<LoadingSummarySlotBean> getViewSlotListLoadingSummary(String voyage, String pol, String polSequence, String pod, String slotAc,
			String LoadingId, String stack) {
		ArrayList<LoadingSummarySlotBean> alResult = new ArrayList<>();
		String viewQuery = "", whereCond = "";
		LoadingSummarySlotBean objLoadingSummarySlotBean = null;
		try {

			if (LoadingId.equals("")) {
				whereCond = "voyage_id = '" + voyage + "' and pol = '" + pol + "' and PORT_SEQUENCE = '" + polSequence + "'";
				if (!("").equals(pod)) {
					whereCond = whereCond + " and pod ='" + pod + "'";
				}

				if (!("").equals(slotAc)) {
					whereCond = whereCond + " and SLOT_CODE ='" + slotAc + "'";
				}

				if (!("").equals(stack)) {
					whereCond = whereCond + " and STACK_TYPE ='" + stack + "'";
				}

			} else {
				whereCond = "LOADING_ID ='" + LoadingId + "'";
			}

			viewQuery = "select pol,pod, SLOT_CODE, get_company(SLOT_CODE) as slot_name,sum(total20) AS total20 ,sum(total40) as total40,sum(TOTAL_WEIGHT) as weight ,sum(NO_OF_TEUS) as totaltues from (select pol,pod, SLOT_CODE, (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) ) as total20,(COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) ) as total40,TOTAL_WEIGHT,NO_OF_TEUS from LOADING_SUMMARY where "
					+ whereCond + ")temp group by SLOT_CODE,pol,pod order by pod";
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {
					objLoadingSummarySlotBean = new LoadingSummarySlotBean();
					objLoadingSummarySlotBean.setSlotid(rows.get("SLOT_CODE").toString());
					objLoadingSummarySlotBean.setSlotName(rows.get("slot_name").toString());
					objLoadingSummarySlotBean.setPol(rows.get("pol").toString());
					objLoadingSummarySlotBean.setPod(rows.get("pod").toString());
					objLoadingSummarySlotBean.setTotal20(Integer.parseInt(String.valueOf(rows.get("total20"))));
					objLoadingSummarySlotBean.setTota40(Integer.parseInt(String.valueOf(rows.get("total40"))));
					objLoadingSummarySlotBean.setTotalweight(Double.parseDouble(String.valueOf(rows.get("weight"))));
					objLoadingSummarySlotBean.setTotaltues(Integer.parseInt(String.valueOf(rows.get("totaltues"))));
					alResult.add(objLoadingSummarySlotBean);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResult;
	}

	@Override
	public List<LoadingSummarySlotBean> getViewSlotPortListLoadingSummary(String voyage, String pol, String polSequence, String pod, String slotAc,
			String LoadingId, String stack) {
		ArrayList<LoadingSummarySlotBean> alResultslotport = new ArrayList<>();
		String viewQuery = "";
		String whereCond = "";
		LoadingSummarySlotBean objLoadingSummarySlotBean = null;
		try {

			if (LoadingId.equals("")) {
				whereCond = "voyage_id = '" + voyage + "' and pol = '" + pol + "' and PORT_SEQUENCE = '" + polSequence + "'";

				if (!("").equals(pod)) {
					whereCond = whereCond + " and pod ='" + pod + "'";
				}

				if (!("").equals(slotAc)) {
					whereCond = whereCond + " and SLOT_CODE ='" + slotAc + "'";
				}

				if (!("").equals(stack)) {
					whereCond = whereCond + " and STACK_TYPE ='" + stack + "'";
				}
				

			} else {
				whereCond = "LOADING_ID ='" + LoadingId + "'";
			}
			viewQuery = "select pol,pod,sum(total20) as finaltotal20,sum(total40) as finaltotal40,sum(weight) as finalweight,sum(totaltues) as finaltotal from (select pol,pod, SLOT_CODE,sum(total20) AS total20 ,sum(total40) as total40,sum(TOTAL_WEIGHT) as weight ,sum(NO_OF_TEUS) as totaltues from (select pol,pod, SLOT_CODE, (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20,(COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)) as total40,TOTAL_WEIGHT,NO_OF_TEUS from LOADING_SUMMARY where "
					+ whereCond + " )temp  group by SLOT_CODE,pol,pod) temp group by pol,pod order by pod";
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {
					objLoadingSummarySlotBean = new LoadingSummarySlotBean();
					objLoadingSummarySlotBean.setPol(rows.get("pol").toString());
					objLoadingSummarySlotBean.setPod(rows.get("pod").toString());
					objLoadingSummarySlotBean.setFinaltotal20(Integer.parseInt(String.valueOf(rows.get("finaltotal20"))));
					objLoadingSummarySlotBean.setFinaltota40(Integer.parseInt(String.valueOf(rows.get("finaltotal40"))));
					objLoadingSummarySlotBean.setFinaltotalweight(Double.parseDouble(String.valueOf(rows.get("finalweight"))));
					objLoadingSummarySlotBean.setFinaltotaltues(Integer.parseInt(String.valueOf(rows.get("finaltotal"))));
					alResultslotport.add(objLoadingSummarySlotBean);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResultslotport;
	}

	@Override
	public boolean getLoadingSummaryStatus(String loadingid) {
		boolean flag = false;
		try {

			Map<String, Object> getVoaygeRows = jdbcTemplate.queryForMap(LoadingSummaryQueryUtil.getVoyPolandPort, new Object[] { loadingid.trim() });
			flag = checkApprvedaft48hrs(String.valueOf(getVoaygeRows.get("voyage_id")).trim(),
					String.valueOf(getVoaygeRows.get("pol")).trim(),
					String.valueOf(getVoaygeRows.get("PORT_SEQUENCE")).trim());
			if (!flag){
				flag = modifyStatus(loadingid);
				if(!flag){
					int count = jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.sApprovedBy,loadingid);
					flag = count > 0 ? true : false;
				}
			}
		} catch (Exception sqle) {
			sqle.printStackTrace();
		}
		return flag;
	}

	@Override
	public List<LoadingSummaryBean> getViewUpdateLoadingSummary(String loadingid) {
		ArrayList<LoadingSummaryBean> alResult = new ArrayList<>();
		LoadingSummaryBean objLoadingSummaryBean = null;
		String poldtl = "", polseq = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.sGetUpadteDetailQuery, new Object[] { loadingid });
			for (Map<String, Object> row : rows) {

				if (row.size() > 0) {
					objLoadingSummaryBean = new LoadingSummaryBean();
					objLoadingSummaryBean.setDefaultcheckBoxId(true);
					objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("LOADING_ID"))));
					objLoadingSummaryBean.setLoadingDate(CommonExcelUtils.getCurrentDateToString((Timestamp) row.get("LOADING_DT")));
					objLoadingSummaryBean.setBookDetailId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("BOOK_DTL_ID"))));
					objLoadingSummaryBean.setSailingDate(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SAILING_DT"))));
					objLoadingSummaryBean.setMlo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO"))));
					objLoadingSummaryBean.setMloName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("mlo_name"))));
					objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SLOT_CODE"))));
					objLoadingSummaryBean.setSlotName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SLOT_NAME"))));

					poldtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POL")));
					polseq = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("PORT_SEQUENCE")));
					polseq = polseq.replaceAll("\\s", "");
					objLoadingSummaryBean.setPol(polseq + "-" + poldtl);
					objLoadingSummaryBean.setPod(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD"))));
					objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD_SEQ"))));
					objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("FPOD"))));
					objLoadingSummaryBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M20"))));
					objLoadingSummaryBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M40"))));
					objLoadingSummaryBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M45"))));
					objLoadingSummaryBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D20"))));
					objLoadingSummaryBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D40"))));
					objLoadingSummaryBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D45"))));
					objLoadingSummaryBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R20"))));
					objLoadingSummaryBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R40"))));
					objLoadingSummaryBean.setOOG20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG20"))));
					objLoadingSummaryBean.setOOG40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG40"))));
					objLoadingSummaryBean.setrI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI20"))));
					objLoadingSummaryBean.setrI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI40"))));
					objLoadingSummaryBean.setmH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MH40"))));
					objLoadingSummaryBean.setDH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DH40"))));
					objLoadingSummaryBean.setrH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RH40"))));
					objLoadingSummaryBean.setdI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI20"))));
					objLoadingSummaryBean.setdI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI40"))));
					
					objLoadingSummaryBean.setdI45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI45"))));
					
					objLoadingSummaryBean.setmI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI20"))));
					objLoadingSummaryBean.setmI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI40"))));
					
					objLoadingSummaryBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ODO20"))));
					objLoadingSummaryBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ODO40"))));
					objLoadingSummaryBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI20"))));
					objLoadingSummaryBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI40"))));
					
					objLoadingSummaryBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_20"))));
					objLoadingSummaryBean.setIm20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_20"))));
					objLoadingSummaryBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_40"))));
					objLoadingSummaryBean.setIm40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_40"))));
					objLoadingSummaryBean.setOogslotLoss(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG_SLOT_LOSS"))));
					objLoadingSummaryBean.setTotalTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("no_of_teus"))));
					objLoadingSummaryBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("total_weight"))));
					objLoadingSummaryBean.setREMARKS(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("REMARKS"))));
					objLoadingSummaryBean.setWoNumber(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("WO_NO"))));

					objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("STACK_TYPE"))));
					objLoadingSummaryBean.setImCharge(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("INCHARGE"))));
					objLoadingSummaryBean.setInvoiceTo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("INVOICE_TO"))));
					objLoadingSummaryBean.setShipment(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SHIPMENT"))));
					objLoadingSummaryBean.setApprovedBy(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("APPROVED_BY"))));
					objLoadingSummaryBean.setFlag(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("flag"))));
					objLoadingSummaryBean.setShipper(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("shipper_ID"))));
					objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT"))));
					objLoadingSummaryBean.setSubSlot(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT_name"))));
					objLoadingSummaryBean.setTotalMoves(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("Total_Moves"))));
					objLoadingSummaryBean.setSpecial(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("special"))));
					objLoadingSummaryBean.setBillingTerms(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("BILLING_TERMS"))));
					Map<String, Object> totals = jdbcTemplate.queryForMap(LoadingSummaryQueryUtil.Quantity, objLoadingSummaryBean.getLoadingId());
					if (totals.size() > 0) {

						objLoadingSummaryBean.setTotal20(Integer.parseInt(String.valueOf(totals.get("TOTAL20"))));
						objLoadingSummaryBean.setTotal40(Integer.parseInt(String.valueOf(totals.get("TOTAL40"))));
					}
					alResult.add(objLoadingSummaryBean);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResult;
	}

	@Override
	public LoadingSummaryResult updateLoadingSummary(LoadingSummaryDTOBean objUpdateloadingSummaryData, LoadingSummaryBean objListLoadingSummaryBean,
			String userId) {
		LoadingSummaryResult objResult = new LoadingSummaryResult();
		int value = 0;
		try {
			final LoadingSummaryBean oldObject = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingSummaryDetails,
					new Object[] { objListLoadingSummaryBean.getLoadingId() },
					new BeanPropertyRowMapper<>(LoadingSummaryBean.class));

			String sailingDate = objUpdateloadingSummaryData.getSailingDate();
			final String loadingid = objListLoadingSummaryBean.getLoadingId();
			int m20 = objListLoadingSummaryBean.getM20();
			int m40 = objListLoadingSummaryBean.getM40();
			int m45 = objListLoadingSummaryBean.getM45();
			int d20 = objListLoadingSummaryBean.getD20();
			int d40 = objListLoadingSummaryBean.getD40();
			int d45 = objListLoadingSummaryBean.getD45();
			int r20 = objListLoadingSummaryBean.getR20();
			int r40 = objListLoadingSummaryBean.getR40();
			int oog20 = objListLoadingSummaryBean.getOOG20();
			int oog40 = objListLoadingSummaryBean.getOOG40();
			int ri20 = objListLoadingSummaryBean.getrI20();
			int ri40 = objListLoadingSummaryBean.getrI40();
			int mh40 = objListLoadingSummaryBean.getmH40();
			int dh40 = objListLoadingSummaryBean.getDH40();
			int rh40 = objListLoadingSummaryBean.getrH40();
			int di20 = objListLoadingSummaryBean.getdI20();
			int di40 = objListLoadingSummaryBean.getdI40();
			
			int di45 = objListLoadingSummaryBean.getdI45();
			
			int mi20 = objListLoadingSummaryBean.getmI20();
			int mi40 = objListLoadingSummaryBean.getmI40();
			
			int odo20 = objListLoadingSummaryBean.getOdo20();
			int odo40 = objListLoadingSummaryBean.getOdo40();
			int oogi20 = objListLoadingSummaryBean.getOogi20();
			int oogi40 = objListLoadingSummaryBean.getOogi40();
			

			int flexi20 = objListLoadingSummaryBean.getFlexi20();
			int flexi40 = objListLoadingSummaryBean.getFlexi40();
			double weight = objListLoadingSummaryBean.getWeight();
			int oogsl = objListLoadingSummaryBean.getOogslotLoss();
			String remarks = objListLoadingSummaryBean.getREMARKS();
			int IM20 = objListLoadingSummaryBean.getIm20();
			int IM40 = objListLoadingSummaryBean.getIm40();
			int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + IM40) * 2));
			String imcoFlag = objListLoadingSummaryBean.getREMARKS() == null ? "N" : (objListLoadingSummaryBean.getREMARKS().toUpperCase()
					.contains("IMCO")) ? "Y" : "N";
			String flexiFlag = objListLoadingSummaryBean.getREMARKS() == null ? "N" : (objListLoadingSummaryBean.getREMARKS().toUpperCase()
					.contains("FLEXI")) ? "Y" : "N";
			String spl=CommonExcelUtils.returnNull(objListLoadingSummaryBean.getSpecial());
			String shipment=CommonExcelUtils.returnNull(objListLoadingSummaryBean.getShipment());
			String woNo=CommonExcelUtils.returnNull(objListLoadingSummaryBean.getWoNumber());
			int totMoves = m20 + m40  + m45 + d20 + d40 + d45 + r20 + r40 + oog20 +oog40 + ri20 + ri40 + flexi20 +flexi40 + IM20 + IM40;


			int[] typesDtl = new int[] { Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
					Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
					Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER, Types.INTEGER,
					Types.DOUBLE, Types.INTEGER, Types.VARCHAR, Types.INTEGER, Types.INTEGER, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,Types.VARCHAR,Types.INTEGER,
					Types.VARCHAR,Types.VARCHAR };
			Object[] paramsDtl = new Object[] { sailingDate, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40,
					di20, di40,di45, mi20, mi40,odo20,odo40,oogi20,oogi40, flexi20, flexi40, totTues, weight, oogsl, remarks, IM20, IM40, userId, imcoFlag, flexiFlag,spl,shipment,totMoves,woNo, loadingid };

			value = jdbcTemplate.update(LoadingSummaryQueryUtil.sUpdateLoadingSummary, paramsDtl, typesDtl);
			if (value != 0) {
				objResult.setSuccess(true);
				final LoadingSummaryBean newObject = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingSummaryDetails,
						new Object[] { objListLoadingSummaryBean.getLoadingId() }, new BeanPropertyRowMapper<>(
								LoadingSummaryBean.class));

				UserLog userLog = userlogDao.userLogForUpdate(oldObject, newObject, loadingid, userId);
				auditLogDao.auditLogForUpdate(oldObject, newObject, userLog, loadingid);
			}

		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			objResult.setError(error[0] + "-" + error[1]);
		}
		return objResult;
	}

	@Override
	public String getShowSailingDate1(String voyage, String pol, String polSequence, String pod, String slotAc, String loadingId) {
		String sailingDate = "";
		String query = "";
		String whereCond = "";
		List<Map<String, Object>> rows = null;
		try {
			if (loadingId.equals("")) {
				whereCond = "VOYAGE_ID = '" + voyage + "' and POL = '" + pol + "' and PORT_SEQUENCE ='" + polSequence + "'";

				if (!("").equals(pod)) {
					whereCond = whereCond + " and POD ='" + pod + "' ";
				}

			} else {
				whereCond = "Loading_id ='" + loadingId + "'";
			}

			query = "select distinct to_Char(sailing_dt,'dd/MM/yyyy hh24:mi') as sailing_dt  from LOADING_SUMMARY where " + whereCond;

			rows = jdbcTemplate.queryForList(query);
			if (rows.size() != 0) {
				for (Map<String, Object> row1 : rows) {
					sailingDate = CommonExcelUtils.checkEmptyString(String.valueOf(row1.get("sailing_dt")));
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return sailingDate;
	}

	@Override
	public String getVesselName(String voyage) {
		String vesselName = "";
		try {

			Map<String, Object> rows = jdbcTemplate.queryForMap(LoadingSummaryQueryUtil.sGetVesselName, new Object[] { voyage });

			vesselName = rows.get("vessel_name").toString();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselName;
	}

	private List<LoadingSummaryBean> valuesMappedfromRowstoBean(List<Map<String, Object>> rows) {
		List<LoadingSummaryBean> alResultLoadingSummary = new ArrayList<>();
		LoadingSummaryBean objLoadingSummaryBean = null;
		try {
			if (rows.size() != 0) {
				for (Map<String, Object> row : rows) {
					objLoadingSummaryBean = new LoadingSummaryBean();
					objLoadingSummaryBean.setDefaultcheckBoxId(true);
					objLoadingSummaryBean.setVoyage(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("voyage_id"))));
					objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("LOADING_ID"))));
					objLoadingSummaryBean.setLoadingDate(CommonExcelUtils.getCurrentDateToString((Timestamp) row.get("LOADING_DT")));
					objLoadingSummaryBean.setBookDetailId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("BOOK_DTL_ID"))));
					objLoadingSummaryBean.setSailingDate(CommonExcelUtils.getCurrentDateToStringWihTime((Timestamp) row.get("SAILING_DT")));
					objLoadingSummaryBean.setMlo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO"))));
					objLoadingSummaryBean.setMloName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO_SHORT_NAME"))));
					objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SLOT_CODE"))));
					objLoadingSummaryBean.setSlotName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SLOT_NAME"))));

					String poldtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POL")));
					String polseq = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("PORT_SEQUENCE")));
					String poddtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD")));
					polseq = polseq.replaceAll("\\s", "");
					objLoadingSummaryBean.setPol(polseq + "-" + poldtl);
					objLoadingSummaryBean.setPod(poddtl);
					objLoadingSummaryBean.setPodSequence(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD_SEQ"))));
					objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("FPOD"))));

					objLoadingSummaryBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M20"))));
					objLoadingSummaryBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M40"))));
					objLoadingSummaryBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M45"))));
					objLoadingSummaryBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D20"))));
					objLoadingSummaryBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D40"))));
					objLoadingSummaryBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D45"))));
					objLoadingSummaryBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R20"))));
					objLoadingSummaryBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R40"))));
					objLoadingSummaryBean.setOOG20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG20"))));
					objLoadingSummaryBean.setOOG40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG40"))));
					objLoadingSummaryBean.setrI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI20"))));
					objLoadingSummaryBean.setrI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI40"))));
					objLoadingSummaryBean.setmH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MH40"))));
					objLoadingSummaryBean.setDH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DH40"))));
					objLoadingSummaryBean.setrH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RH40"))));
					objLoadingSummaryBean.setdI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI20"))));
					objLoadingSummaryBean.setdI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI40"))));
					
					objLoadingSummaryBean.setdI45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI45"))));
					
					objLoadingSummaryBean.setmI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI20"))));
					objLoadingSummaryBean.setmI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI40"))));
					
					objLoadingSummaryBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ODO20"))));
					objLoadingSummaryBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ODO40"))));
					objLoadingSummaryBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI20"))));
					objLoadingSummaryBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI40"))));
					
					objLoadingSummaryBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_20"))));
					objLoadingSummaryBean.setIm20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_20"))));
					objLoadingSummaryBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_40"))));
					objLoadingSummaryBean.setIm40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_40"))));
					objLoadingSummaryBean.setOogslotLoss(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG_SLOT_LOSS"))));
					objLoadingSummaryBean.setTotalTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("no_of_teus"))));
					objLoadingSummaryBean.setWeight(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("total_weight"))));
					objLoadingSummaryBean.setREMARKS(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("REMARKS"))));
					objLoadingSummaryBean.setWoNumber(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("WO_NO"))));
					objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("STACK_TYPE"))));
					objLoadingSummaryBean.setImCharge(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("INCHARGE"))));
					objLoadingSummaryBean.setInvoiceTo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("INVOICE_TO"))));
					objLoadingSummaryBean.setShipment(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SHIPMENT"))));
					objLoadingSummaryBean.setApprovedBy(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("APPROVED_BY"))));
					objLoadingSummaryBean.setFlag(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("flag"))));
					objLoadingSummaryBean.setShipper(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SHIPPER_ID"))));
					objLoadingSummaryBean.setTotal20(Integer.parseInt(String.valueOf(row.get("TOTAL20"))));
					objLoadingSummaryBean.setTotal40(Integer.parseInt(String.valueOf(row.get("TOTAL40"))));
					objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT"))));
					objLoadingSummaryBean.setSubSlot(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT_name"))));
					objLoadingSummaryBean.setTotalMoves(calculateTotalValues("Total Moves", objLoadingSummaryBean));
					objLoadingSummaryBean.setTotalEmpty(calculateTotalValues("Total Empty", objLoadingSummaryBean));
					objLoadingSummaryBean.setTotalRefer(calculateTotalValues("Total Refer", objLoadingSummaryBean));
					objLoadingSummaryBean.setTotaloogSlot(calculateTotalValues("Total OogSlot", objLoadingSummaryBean));
					objLoadingSummaryBean.setTotalEmptyMoves(calculateTotalValues("Total Empty Moves", objLoadingSummaryBean));
					objLoadingSummaryBean.setTotalLadenMoves(calculateTotalValues("Total Latent Moves", objLoadingSummaryBean));
					objLoadingSummaryBean.setSpecial(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("special"))));
					objLoadingSummaryBean.setExvoyage(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("EXVOYAGE"))));
					objLoadingSummaryBean.setBillingTerms(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("BILLING_TERMS"))));

					alResultLoadingSummary.add(objLoadingSummaryBean);
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alResultLoadingSummary;
	}

	@Override
	public boolean CompareSailingDateWithLoading(String sailingDate, String voyage, String polName, String polSequence, String podName, String slotAc) {
		boolean isExist = false;
		String query = "", whereCondition = "", returnsailingDate = "";
		List<Map<String, Object>> rows = null;
		try {

			whereCondition = "  VOYAGE_ID='" + voyage + "' and POL='" + polName + "' and PORT_SEQUENCE ='" + polSequence + "'";
			if (!("").equals(podName)) {
				whereCondition = whereCondition + " and POD='" + podName + "'";
			}
			if (!("").equals(slotAc)) {
				whereCondition = whereCondition + " and SLOT_CODE ='" + slotAc + "'";
			}

			query = "SELECT distinct to_Char(sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT FROM loading_summary where" + whereCondition
					+ "AND (APPROVED_DT IS NOT NULL)";

			rows = jdbcTemplate.queryForList(query);
			if (rows.size() != 0) {
				for (Map<String, Object> row1 : rows) {
					returnsailingDate = CommonExcelUtils.checkEmptyString(String.valueOf(row1.get("SAILING_DT")));
				}
			}
			if (returnsailingDate.equalsIgnoreCase(sailingDate)) {
				isExist = true;
			} else {
				isExist = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isExist;
	}

	@Override
	public boolean CompareSailingDateWithLoading(int size, String voyage, String polName, String polSequence, String podName, String slotAc) {
		boolean isExist = false;
		String query = "", whereCondition = "";
		int count = 0;
		try {

			whereCondition = "  VOYAGE_ID='" + voyage + "' and POL='" + polName + "' and PORT_SEQUENCE ='" + polSequence + "'";
			if (!("").equals(podName)) {
				whereCondition = whereCondition + " and POD='" + podName + "'";
			}
			if (!("").equals(slotAc)) {
				whereCondition = whereCondition + " and SLOT_CODE ='" + slotAc + "'";
			}

			query = "SELECT count(*) FROM loading_summary where" + whereCondition + "AND (APPROVED_DT IS NOT NULL )";

			count = jdbcTemplate.queryForInt(query);

			if (count > 0) {
				isExist = true;
			} else {
				isExist = false;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isExist;
	}

	private double calculateTotalValues(String methdName, LoadingSummaryBean objLoadingSummaryBean) {

		double value = 0;
		try {
			switch (methdName) {
			case "Total Empty":
				value = objLoadingSummaryBean.getM20() + objLoadingSummaryBean.getM40() + objLoadingSummaryBean.getM45();
				break;
			case "Total Refer":
				value = objLoadingSummaryBean.getrI20() + objLoadingSummaryBean.getrI40() + objLoadingSummaryBean.getR20()
						+ objLoadingSummaryBean.getR40();
				break;
			case "Total OogSlot":
				value = objLoadingSummaryBean.getOogslotLoss();
				break;
			case "Total Empty Moves":
				value = objLoadingSummaryBean.getM20() + objLoadingSummaryBean.getM40() + objLoadingSummaryBean.getM45();
				break;
			case "Total Latent Moves":
				value = (objLoadingSummaryBean.getD20() + objLoadingSummaryBean.getD40() + objLoadingSummaryBean.getD45()
						+ objLoadingSummaryBean.getR20() + objLoadingSummaryBean.getR40() + objLoadingSummaryBean.getOOG20()
						+ objLoadingSummaryBean.getOOG40() + objLoadingSummaryBean.getrI20() + objLoadingSummaryBean.getrI40()
						+ objLoadingSummaryBean.getFlexi20() + objLoadingSummaryBean.getFlexi40() + objLoadingSummaryBean.getIm20() + objLoadingSummaryBean
						.getIm40());
				break;
			case "Total Moves":
				value = (objLoadingSummaryBean.getD20() + objLoadingSummaryBean.getD40() + objLoadingSummaryBean.getD45()
						+ objLoadingSummaryBean.getR20() + objLoadingSummaryBean.getR40() + objLoadingSummaryBean.getOOG20()
						+ objLoadingSummaryBean.getOOG40() + objLoadingSummaryBean.getrI20() + objLoadingSummaryBean.getrI40()
						+ objLoadingSummaryBean.getFlexi20() + objLoadingSummaryBean.getFlexi40() + objLoadingSummaryBean.getIm20()
						+ objLoadingSummaryBean.getIm40() + objLoadingSummaryBean.getM20() + objLoadingSummaryBean.getM40() + objLoadingSummaryBean
						.getM45());
				break;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return value;
	}

	@Override
	public boolean agencyTariffUpdate(String userId, LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		boolean isInsert = false;
		int emptyCon = 0, dryCon = 0;
		double dryAmt = 0.0;
		double emptyAmt = 0.0;
		try {

			String service = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.activityservice,
					new Object[] { objLoadingSummaryDTOBean.getVoyage() }, String.class);

			String pollist[] = objLoadingSummaryDTOBean.getPol().split("-");
			String polSequence = pollist[0];
			String pol = pollist[1];

			String whereCondition = "  VOYAGE_ID='" + objLoadingSummaryDTOBean.getVoyage() + "' and POL='" + pol + "' and PORT_SEQUENCE ='"
					+ polSequence + "'";

			String query1 = "SELECT sum(M20+M40+M45) as EMPTY,sum(D20+D40+D45) as DRY FROM loading_summary where " + whereCondition + "";

			Map<String, Object> rowstoiterate = jdbcTemplate.queryForMap(query1);
			emptyCon = Integer.parseInt(String.valueOf(rowstoiterate.get("EMPTY")));
			dryCon = Integer.parseInt(String.valueOf(rowstoiterate.get("DRY")));

			String query = "select EXPORT_LADEN_SSF as DRY_AMT,EXPORT_EMPTY_SSF as EMPTY_AMT "
					+ "from agency_tariff where ACTIVE ='Y' and PORT like '%" + pol + "%' and SECTOR_CODE like '%" + service + "%'";

			List<Map<String, Object>> amtValues = jdbcTemplate.queryForList(query);
			if (amtValues.size() > 0) {
				for (Map<String, Object> rows : amtValues) {
					dryAmt = Integer.parseInt(String.valueOf(rows.get("DRY_AMT")));
					emptyAmt = Integer.parseInt(String.valueOf(rows.get("EMPTY_AMT")));
				}

			} else {
				dryAmt = 5;
				emptyAmt = 3;
			}

			agencyTariffDelete(objLoadingSummaryDTOBean.getVoyage(), pol, polSequence, service);

			int count = jdbcTemplate.update(LoadingSummaryQueryUtil.addAgencyTariff, new Object[] { objLoadingSummaryDTOBean.getVessel(),
					objLoadingSummaryDTOBean.getVoyage(), pol, service, emptyCon, dryCon, emptyAmt, dryAmt, emptyAmt * emptyCon, dryAmt * dryCon,
					userId, polSequence });
			if (count > 0) {
				isInsert = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isInsert;
	}

	private void agencyTariffDelete(String voyage, String pol, String polSequence, String service) {
		try {
			String whereCondition = "  VOYAGE_ID='" + voyage + "' and POL='" + pol + "' and PORT_SEQ ='" + polSequence + "' and SERVICE ='" + service
					+ "'";

			String query = "Delete from AGENCY_TARIFF_HDR where " + whereCondition + "";
			jdbcTemplate.update(query);

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public void sailingDateExist(LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		int count = 0;
		try {
			if(!CommonExcelUtils.checkEmptyString(objLoadingSummaryDTOBean.getSailingDate()).equals("")){
			String pollist[] = objLoadingSummaryDTOBean.getPol().split("-");
			String query = "select count(*) from loading_summary where VOYAGE_ID='" + objLoadingSummaryDTOBean.getVoyage() + "' and pol='" + pollist[1]
					+ "' and PORT_SEQUENCE='" + pollist[0] + "'";
			count = jdbcTemplate.queryForInt(query);

			if (count > 0) {

				query = "update loading_summary set SAILING_DT ='" +CommonUtil.stringToSqlDateTimestamp(objLoadingSummaryDTOBean.getSailingDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT_HH)  
						+ "'  where VOYAGE_ID='" + objLoadingSummaryDTOBean.getVoyage() + "' and pol='" + pollist[1]
						+ "' and PORT_SEQUENCE='" + pollist[0] + "'";

				count = jdbcTemplate.update(query);
			}
		}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	

	@Override
	public String getactivityCode(String voyage) {
		String activity = "";
		try {
			String query = "select ACTIVITY_CODE from voyage where voyage_id= '" + voyage + "'";

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
			if (rows.size() > 0) {
				for (Map<String, Object> rowsToIterate : rows) {
					activity = CommonExcelUtils.checkEmptyString(String.valueOf(rowsToIterate.get("ACTIVITY_CODE")));
				}
			} else {
				activity = "";
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return activity;

	}

	@Override
	public boolean checkarrivalrpt(String voyage, String polSequence) {
		// TODO Auto-generated method stub
		boolean arrivalrpt = false;
		try {
			String query = "select ARRIVAL_RPT_ID from vessel_arrival_hdr ar, voyage v where v.VOYAGE_ID=ar.VOYAGE_ID   and ar.VOYAGE_ID='" + voyage
					+ "' and ar.PORT_SEQUENCE='" + polSequence + "'";

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
			if (rows.size() > 0) {
				arrivalrpt = true;
			} else {
				arrivalrpt = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return arrivalrpt;
	}

	@Override
	public boolean checkDeparturerpt(String voyage, String polSequence) {
		// TODO Auto-generated method stub
		boolean Departurerpt = false;
		try {
			String query = "select DEPARTURE_ID from vessel_departure_hdr vd,voyage v where v.VOYAGE_ID=VD.VOYAGE_NO   and voyage_no='" + voyage
					+ "' and PORT_SEQUENCE='" + polSequence + "'";

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
			if (rows.size() > 0) {
				Departurerpt = true;
			} else {
				Departurerpt = false;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return Departurerpt;
	}

	@Override
	public String checkUnlockTime(String voyage, String pol, String polSequence) {
		// TODO Auto-generated method stub
		String flag = "";
		/*
		 * String checkUnlockTime =
		 * "select (CASE WHEN HRS >= 24 THEN 'Y' ELSE 'N' END) as flag  from (select ((to_date(NOW(),'dd/mm/yyyy hh24:mi:ss') - to_date(UNLOCK_DT,'dd/mm/yyyy hh24:mi:ss'))*24) as HRS  from loading_summary where VOYAGE_ID= '"
		 * + voyage + "' and POL= '" + pol + "' and PORT_SEQUENCE = '" +
		 * polSequence + "' and  UNLOCK_DT is not null and rownum = 1) temp";
		 */
		String checkUnlockTime = "select (CASE WHEN days >= 1 THEN 'Y' ELSE 'N' END) as flag  from ( SELECT EXTRACT (day FROM now() - UNLOCK_DT) as days from loading_summary where VOYAGE_ID= '"
				+ voyage + "' and POL= '" + pol + "' and PORT_SEQUENCE = '" + polSequence + "' and  UNLOCK_DT is not null LIMIT 1) temp";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(checkUnlockTime);
		if (rows.size() > 0) {
			for (Map<String, Object> rowsToIterate : rows) {
				flag = CommonExcelUtils.checkEmptyString(String.valueOf(rowsToIterate.get("flag")));
			}
		} else {
			flag = "N";
		}

		return flag;
	}

	@Override
	public boolean checkCharterHired(String vessel, String voyage, String pol, String polseq) {
		// TODO Auto-generated method stub
		boolean charterHire = false;
		try {
			String sailinngDate = getShowSailingDate(voyage, pol, polseq, "", "",0);
			if (!sailinngDate.equals("")) {
				SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
				Date date = dateFormat1.parse(sailinngDate);
				sailinngDate = dateFormat1.format(date);
				/*
				 * String query =
				 * "select count(*) from VESSEL_APPROVAL_CHRTRHIRE_HDR HDR inner join  VESSEL_APPROVAL_CHRTRHIRE_DTL ch on ch.CHARTER_HIRE_CODE =HDR.CHARTER_HIRE_CODE  where VESSEL_CODE='"
				 * + vessel + "' and    ch.FROM_DATE <= to_date('" +
				 * sailinngDate + "','dd/MM/yyyy')  and to_date('" +
				 * sailinngDate + "','dd/MM/yyyy') <= ch.TO_DATE";
				 * //System.out.println(query);
				 */
				String query = "select   count(*)   from VESSEL_APPROVAL_CHRTRHIRE_DTL   where CHARTER_HIRE_CODE in (select CHARTER_HIRE_CODE from VESSEL_APPROVAL_CHRTRHIRE_HDR where VESSEL_CODE = '"
						+ vessel + "')   and to_date('" + sailinngDate + "','DD/MM/YYYY') between FROM_DATE::date  and  TO_DATE::date ";
				int rows1 = jdbcTemplate.queryForInt(query);
				if (rows1 > 0) {
					charterHire = true;
				} else {
					charterHire = false;
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return charterHire;
	}

	@Override
	public String getVessel(String voyage) {
		String vesselid = "";
		try {

			Map<String, Object> rows = jdbcTemplate.queryForMap(LoadingSummaryQueryUtil.sGetVesselCode, new Object[] { voyage });

			vesselid = rows.get("vessel_id").toString();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return vesselid;
	}

	@Override
	public List<LoadingSummaryBean> getViewAdminApproveLoadingSummary(LoadingSummaryResult objLoadingSummaryResult) {
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		String viewquery = "";
		LoadingSummaryBean objLoadingSummaryBean = null;
		String poldtl = "", poddtl = "", polseq = "", podSeq = "";
		try {

			viewquery = queryForToApproveLoadingView(objLoadingSummaryResult);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(viewquery);
			if (rows.size() != 0) {
				for (Map<String, Object> row : rows) {
					objLoadingSummaryBean = new LoadingSummaryBean();
					objLoadingSummaryBean.setDefaultcheckBoxId(true);
					objLoadingSummaryBean.setVessel(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("VESSEL_NAME"))));
					objLoadingSummaryBean.setVoyage(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("voyage_id"))));
					objLoadingSummaryBean.setLoadingId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("LOADING_ID"))));
					objLoadingSummaryBean.setBookDetailId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("BOOK_DTL_ID"))));
					objLoadingSummaryBean.setSailingDate(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SAILING_DaTe"))));
					objLoadingSummaryBean.setMlo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO"))));
					objLoadingSummaryBean.setMloName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO_SHORT_NAME"))));
					objLoadingSummaryBean.setSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("slot_code"))));
					objLoadingSummaryBean.setSlotName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SLOT_NAME"))));
					objLoadingSummaryBean.setSubSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT"))));

					poldtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POL")));
					polseq = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("PORT_SEQUENCE")));
					polseq = polseq.replaceAll("\\s", "");
					poddtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD")));
					podSeq = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD_SEQ")));
					podSeq = podSeq.replaceAll("\\s", "");
					objLoadingSummaryBean.setPol(polseq + "-" + poldtl);
					objLoadingSummaryBean.setPod(podSeq + "-" + poddtl);
					objLoadingSummaryBean.setPodSequence(podSeq);
					objLoadingSummaryBean.setFpod(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("FPOD"))));
					objLoadingSummaryBean.setM20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M20"))));
					objLoadingSummaryBean.setM40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M40"))));
					objLoadingSummaryBean.setM45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("M45"))));
					objLoadingSummaryBean.setD20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D20"))));
					objLoadingSummaryBean.setD40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D40"))));
					objLoadingSummaryBean.setD45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("D45"))));
					objLoadingSummaryBean.setR20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R20"))));
					objLoadingSummaryBean.setR40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("R40"))));
					objLoadingSummaryBean.setOOG20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG20"))));
					objLoadingSummaryBean.setOOG40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG40"))));
					objLoadingSummaryBean.setrI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI20"))));
					objLoadingSummaryBean.setrI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RI40"))));
					objLoadingSummaryBean.setmH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MH40"))));
					objLoadingSummaryBean.setDH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DH40"))));
					objLoadingSummaryBean.setrH40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("RH40"))));
					objLoadingSummaryBean.setFlag(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("flag"))));
					objLoadingSummaryBean.setdI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI20"))));
					objLoadingSummaryBean.setdI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI40"))));
					
					objLoadingSummaryBean.setdI45(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("DI45"))));
					
					objLoadingSummaryBean.setmI20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI20"))));
					objLoadingSummaryBean.setmI40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("MI40"))));
					
					objLoadingSummaryBean.setOdo20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ODO20"))));
					objLoadingSummaryBean.setOdo40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("ODO40"))));
					objLoadingSummaryBean.setOogi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI20"))));
					objLoadingSummaryBean.setOogi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOGI40"))));
					
					objLoadingSummaryBean.setFlexi20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_20"))));
					objLoadingSummaryBean.setIm20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_20"))));
					objLoadingSummaryBean.setFlexi40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("FLEXI_40"))));
					objLoadingSummaryBean.setIm40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("IMCO_40"))));
					objLoadingSummaryBean.setOogslotLoss(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("OOG_SLOT_LOSS"))));
					objLoadingSummaryBean.setTotal20(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("total20"))));
					objLoadingSummaryBean.setTotal40(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("TOTAL40"))));
					objLoadingSummaryBean.setTotalTues(CommonExcelUtils.convertStringToInt(String.valueOf(row.get("NO_OF_TEUS"))));
					objLoadingSummaryBean.setWeight(Double.parseDouble(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("TOTAL_WEIGHT")))));
					objLoadingSummaryBean.setREMARKS(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("REMARKS"))));
					objLoadingSummaryBean.setWoNumber(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("WO_NO"))));
					objLoadingSummaryBean.setStack(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("stack_type"))));
					objLoadingSummaryBean.setImCharge(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("INCHARGE"))));
					objLoadingSummaryBean.setInvoiceTo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("INVOICE_TO"))));
					objLoadingSummaryBean.setShipment(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SHIPMENT"))));
					objLoadingSummaryBean.setSubSlot(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT_name"))));
					objLoadingSummaryBean.setSpecial(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("special"))));
					objLoadingSummaryBean.setShipper(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SHIPPER_ID"))));
					objLoadingSummaryBean.setBillingTerms(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("BILLING_TERMS"))));

					alLoadingSummaryBean.add(objLoadingSummaryBean);
				}
			}

		} catch (Exception ae) {
			ae.printStackTrace();
		}
		return alLoadingSummaryBean;
	}

	private String queryForToApproveLoadingView(LoadingSummaryResult objLoadingSummaryResult) {
		String viewApprove;
		String whereCond = "";

		if (!("").equals(objLoadingSummaryResult.getVoyage())) {
			whereCond = whereCond + " and lo.voyage_id='" + objLoadingSummaryResult.getVoyage() + "'";
		}
		if (!("").equals(objLoadingSummaryResult.getPol())) {
			whereCond = whereCond + " and lo.pol ='" + objLoadingSummaryResult.getPol() + "'  and trim(lo.PORT_SEQUENCE) ='"
					+ objLoadingSummaryResult.getPolSeq() + "'";
		}
		if (!("").equals(objLoadingSummaryResult.getPod())) {
			whereCond = whereCond + " and lo.pod ='" + objLoadingSummaryResult.getPod() + "' and trim(pod_seq) = '" + objLoadingSummaryResult.getPodSeq()
					+ "'";
		}

		if (!("").equals(objLoadingSummaryResult.getSlot())) {
			whereCond = whereCond + " and lo.SLOT_CODE ='" + objLoadingSummaryResult.getSlot() + "'";
		}
		if (!("").equals(objLoadingSummaryResult.getStack())) {
			whereCond = whereCond + " and lo.STACK_TYPE ='" + objLoadingSummaryResult.getStack() + "'";
		}

		if (!("").equals(objLoadingSummaryResult.getMloName())) {
			whereCond = whereCond + " and lo.mlo ='" + objLoadingSummaryResult.getMloName() + "'";
		}
		
		whereCond = whereCond.equals("") ? " ORDER BY lo.loading_id asc " : (whereCond + " ORDER BY lo.loading_id asc ");
		
		viewApprove = "SELECT VM.VESSEL_NAME,lo.MLO,lo.voyage_id,lo.loading_id,to_char(lo.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DaTe ,Get_company(lo.mlo) AS mlo_short_name,lo.pol,lo.port_sequence, "
				+ " lo.pod,lo.pod_seq,lo.fpod,lo.m20,lo.m40,lo.m45,lo.d20,lo.d40,lo.d45,lo.r20,lo.r40,lo.oog20,lo.oog40,lo.ri20,lo.ri40,lo.mh40, "
				+ " lo.dh40,lo.rh40,lo.di20,lo.di40,lo.DI45,lo.MI20,lo.MI40 ,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40 ,lo.no_of_teus,lo.total_weight,lo.oog_slot_loss,lo.remarks, lo.wo_no, "
				+ " lo.stack_type,lo.incharge,lo.invoice_to,lo.shipment, lo.shipper_id,lo.exvoyage,lo.FLEXI_20,lo.FLEXI_40,lo.IMCO_20,lo.IMCO_40, "
				+ " Get_company(lo.slot_code) AS SLOT_NAME,lo.slot_code,lo.loading_dt,lo.flag ,(COALESCE(lo.M20, 0) + COALESCE(lo.D20, 0) + COALESCE(lo.R20, 0) + COALESCE(lo.OOG20, 0) + COALESCE(lo.RI20, 0) + COALESCE(lo.FLEXI_20,0) + COALESCE(lo.IMCO_20,0) ) AS total20 "
				+ " ,(COALESCE(lo.M40, 0) + COALESCE(lo.M45, 0) + COALESCE(lo.D40, 0) + COALESCE(lo.D45, 0) + COALESCE(lo.R40, 0) + COALESCE(lo.OOG40, 0) + COALESCE(lo.RI40, 0) +COALESCE(lo.FLEXI_40,0) + COALESCE(lo.IMCO_40,0) ) AS TOTAL40 , subslot,  "
				+ "  Get_company(lo.subslot)  AS SUBSLOT_name,lo.SPECIAL,lo.BOOK_DTL_ID,lo.BILLING_TERMS FROM loading_summary lo INNER JOIN VOYAGE VOY ON  LO.VOYAGE_ID=VOY.VOYAGE_ID INNER JOIN VESSEL_MASTER VM ON VOY.VESSEL_ID= VM.VESSEL_CODE where "
				+ " (lo.APPROVED_BY = '' or  lo.APPROVED_BY is null) " + whereCond;

		return viewApprove;
	}

	@Override
	public List<LoadingSummaryCorrectionBean> getViewCorrectionApproveDetailsLatest(LoadingSummaryResult objPassedParmeters,String dept) {
		// Legacy String API: wrap single dept into the effective-depts set and
		// delegate. Null/empty dept becomes null -> no department restriction
		// (preserves the C0003 service bypass that dispute flow relies on).
		Set<String> wrappedDepts = null;
		if (dept != null && !dept.trim().isEmpty()) {
			wrappedDepts = new HashSet<>();
			wrappedDepts.add(dept);
		}
		return getViewCorrectionApproveDetailsLatest(objPassedParmeters, wrappedDepts);
	}

	@Override
	public List<LoadingSummaryCorrectionBean> getViewCorrectionApproveDetailsLatest(LoadingSummaryResult objPassedParmeters, Set<String> effectiveDepts) {
		List<LoadingSummaryCorrectionBean> alLoadingSummaryCorctBean = new ArrayList<>();
		LoadingSummaryCorrectionBean objLoadingSummaryCorrectionBean= null;
		String viewquery = "";
		String poldtl = "", poddtl = "", fpoddtl = "", polseq = "", podSeq = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try{
			List<SelectivityBean> polList =getpolList(objPassedParmeters.getVoyage(),userDetails.isAgent(),userDetails.getUserPortStr(),userDetails.getCompanyCode());
			List<SelectivityBean> podList =getpodList(objPassedParmeters.getVoyage(),userDetails.isAgent(),userDetails.getUserPortStr(),userDetails.getCompanyCode());
			List<SelectivityBean> mloList =getmlo();
			List<SelectivityBean> fpodList = getfpod(userDetails.isAgent(),userDetails.getUserPortStr(),userDetails.getCompanyCode());
			List<SelectivityBean> slotList = getSlotList();
			List<SelectivityBean> subSlotList = getSubSlotList();
			List<SelectivityBean> stackList =getstackDtlList();
			viewquery = queryForCorrectionApproveDetailsLatest(objPassedParmeters, effectiveDepts);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(viewquery);
			if (rows.size() != 0) {
				int i=1;
				for (Map<String, Object> row : rows) {
					objLoadingSummaryCorrectionBean = new LoadingSummaryCorrectionBean();
					objLoadingSummaryCorrectionBean.setIndex(i);
					objLoadingSummaryCorrectionBean.setDefaultcheckBoxId(false);
					objLoadingSummaryCorrectionBean.setReference(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("reference"))));
					objLoadingSummaryCorrectionBean.setLoadingId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("LOADING_ID"))));
					objLoadingSummaryCorrectionBean.setCorrectionInv(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("INVOICE_NO"))));
					objLoadingSummaryCorrectionBean.setSailingDate(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SAILING_DT"))));
					objLoadingSummaryCorrectionBean.setMlo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO"))).replaceAll("\\s", ""));
					objLoadingSummaryCorrectionBean.setMloName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO_SHORT_NAME"))));
					poldtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POL")));
					polseq = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("PORT_SEQUENCE")));
					polseq = polseq.replaceAll("\\s", "");
					poddtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD")));
					podSeq = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD_SEQ")));
					podSeq = podSeq.replaceAll("\\s", "");
					fpoddtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("FPOD")));
					objLoadingSummaryCorrectionBean.setPol(polseq + "-" + poldtl);
					objLoadingSummaryCorrectionBean.setPod(podSeq + "-" + poddtl);
					objLoadingSummaryCorrectionBean.setPodSequence(podSeq);
					objLoadingSummaryCorrectionBean.setFpod(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("FPOD"))));
					objLoadingSummaryCorrectionBean.setM20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M20"))));
					objLoadingSummaryCorrectionBean.setM40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M40"))));
					objLoadingSummaryCorrectionBean.setM45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M45"))));
					objLoadingSummaryCorrectionBean.setD20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D20"))));
					objLoadingSummaryCorrectionBean.setD40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D40"))));
					objLoadingSummaryCorrectionBean.setD45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D45"))));
					objLoadingSummaryCorrectionBean.setR20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("R20"))));
					objLoadingSummaryCorrectionBean.setR40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("R40"))));
					objLoadingSummaryCorrectionBean.setOOG20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG20"))));
					objLoadingSummaryCorrectionBean.setOOG40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG40"))));
					objLoadingSummaryCorrectionBean.setrI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RI20"))));
					objLoadingSummaryCorrectionBean.setrI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RI40"))));
					objLoadingSummaryCorrectionBean.setmH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MH40"))));
					objLoadingSummaryCorrectionBean.setDH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DH40"))));
					objLoadingSummaryCorrectionBean.setrH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RH40"))));
					objLoadingSummaryCorrectionBean.setdI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI20"))));
					objLoadingSummaryCorrectionBean.setdI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI40"))));
					objLoadingSummaryCorrectionBean.setdI45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI45"))));
					objLoadingSummaryCorrectionBean.setmI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MI20"))));
					objLoadingSummaryCorrectionBean.setmI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MI40"))));
					objLoadingSummaryCorrectionBean.setOdo20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("ODO20"))));
					objLoadingSummaryCorrectionBean.setOdo40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("ODO40"))));
					objLoadingSummaryCorrectionBean.setOogi20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOGI20"))));
					objLoadingSummaryCorrectionBean.setOogi40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOGI40"))));
					objLoadingSummaryCorrectionBean.setFlexi20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("FLEXI_20"))));
					objLoadingSummaryCorrectionBean.setIm20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("IMCO_20"))));
					objLoadingSummaryCorrectionBean.setFlexi40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("FLEXI_40"))));
					objLoadingSummaryCorrectionBean.setIm40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("IMCO_40"))));
					objLoadingSummaryCorrectionBean.setOogslotLoss(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG_SLOT_LOSS"))));
					objLoadingSummaryCorrectionBean.setWeight(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("TOTAL_WEIGHT")))));
					
					objLoadingSummaryCorrectionBean.setVessel(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("VESSEL"))));
					objLoadingSummaryCorrectionBean.setVoyage(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("voyage"))));
					objLoadingSummaryCorrectionBean.setCorrectionId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("FC_ADVISE_NO"))));
					objLoadingSummaryCorrectionBean.setCorrectionReqDtlId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("fc_advise_no_dtl"))));
					
					objLoadingSummaryCorrectionBean.setSlotName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SLOT_NAME"))));
					objLoadingSummaryCorrectionBean.setSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SLOT_CODE"))));
					
					objLoadingSummaryCorrectionBean.setRemarks(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("REMARKS"))));
					objLoadingSummaryCorrectionBean.setCorrectionremarks(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("ADVICE_REMARKS"))));
					objLoadingSummaryCorrectionBean.setWoNumber(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("WO_NO"))));
					objLoadingSummaryCorrectionBean.setStack(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("stack_type"))));
					objLoadingSummaryCorrectionBean.setSubSlot(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT_name"))));
					objLoadingSummaryCorrectionBean.setSubSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT"))));
					objLoadingSummaryCorrectionBean.setSpecial(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("special"))));
					objLoadingSummaryCorrectionBean.setShipment(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("shipment"))));
					objLoadingSummaryCorrectionBean.setCorrectionReqId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("empName"))));
					objLoadingSummaryCorrectionBean.setMailId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("mailId"))));
					objLoadingSummaryCorrectionBean.setBillingTerms(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("BILLING_TERMS"))));
					objLoadingSummaryCorrectionBean.setCorrectionReason(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("reason"))));
					objLoadingSummaryCorrectionBean.setInvoiceTo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("INVOICE_TO"))));
					objLoadingSummaryCorrectionBean.setInvoiceToName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("invoicetoName"))));
					objLoadingSummaryCorrectionBean.setStatus(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("status"))));
					objLoadingSummaryCorrectionBean.setCorrectionCost(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("cost")))));
					objLoadingSummaryCorrectionBean.setCostType(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cost_type"))));
					// Carry the row's currently-stored dept (CORRECTION_ADVISE.department) so
					// the JSP can show it read-only and the per-row Final-Approve guard server-side
					// can compare against the user's dept. For L1 (post-invoicing) rows, the
					// approver overwrites this via the new dept dropdown before clicking Approve.
					objLoadingSummaryCorrectionBean.setDepartment(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("department"))));
					if(objLoadingSummaryCorrectionBean.getReference().equals("C")){
						objLoadingSummaryCorrectionBean.setMloList(mloList);
						objLoadingSummaryCorrectionBean.setFpodList(fpodList);
						objLoadingSummaryCorrectionBean.setPolList(polList);
						objLoadingSummaryCorrectionBean.setPodList(podList);
						objLoadingSummaryCorrectionBean.setSlotList(slotList);
						objLoadingSummaryCorrectionBean.setSubSlotList(subSlotList);
						objLoadingSummaryCorrectionBean.setStackList(stackList);
						objLoadingSummaryCorrectionBean.setShipmentList(Arrays.asList(shipmentArray));
						Collections.sort(objLoadingSummaryCorrectionBean.getShipmentList());
						objLoadingSummaryCorrectionBean.setBillingTermsList(Arrays.asList(billingTermsArray));
						Collections.sort(objLoadingSummaryCorrectionBean.getBillingTermsList());
						objLoadingSummaryCorrectionBean.setSpecialList(Arrays.asList(specialArray));
						Collections.sort(objLoadingSummaryCorrectionBean.getSpecialList());
						objLoadingSummaryCorrectionBean.setPayerList(getMloPayerList(objLoadingSummaryCorrectionBean.getMlo(),poldtl,fpoddtl,CommonExcelUtils.checkEmptyString(String.valueOf(row.get("LOADING_ID")))));
					}
					
					objLoadingSummaryCorrectionBean.setFilelist(fetchFileName(String.valueOf(row.get("FC_ADVISE_NO"))));
					
					List<LoadingSummaryCorrectionBean> al=new ArrayList<>();
					objLoadingSummaryCorrectionBean.setSubCorrectionReqList(al);
					alLoadingSummaryCorctBean.add(objLoadingSummaryCorrectionBean);
					i++;
				}
				
				
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return alLoadingSummaryCorctBean;
	}
	
	
	private List<LoadingSummaryCorrectionBean> fetchFileName(String crId) {
		// TODO Auto-generated method stub
		List<LoadingSummaryCorrectionBean> quotCharges = new ArrayList<>();
		try {
			String filepath = ConfigurationProps.quotationFilesPath+"/"+ crId;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						LoadingSummaryCorrectionBean bean = new LoadingSummaryCorrectionBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(crId);
						bean.setCorrectionId(crId);
						quotCharges.add(bean);

					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return quotCharges;
	}

	/*private String queryForCorrectionApproveDetailsLatest(LoadingSummaryResult objLoadingSummaryResult) {
		String viewApprove;
		String whereCond = "";

		if (!("").equals(objLoadingSummaryResult.getVoyage())) {
			whereCond = whereCond + " and lo.voyage_id='" + objLoadingSummaryResult.getVoyage() + "'";
		}
		if (!("").equals(objLoadingSummaryResult.getPol())) {
			whereCond = whereCond + " and lo.pol ='" + objLoadingSummaryResult.getPol() + "'  and trim(lo.PORT_SEQUENCE) ='"
					+ objLoadingSummaryResult.getPolSeq() + "'";
		}
		if (!("").equals(objLoadingSummaryResult.getPod())) {
			whereCond = whereCond + " and lo.pod ='" + objLoadingSummaryResult.getPod() + "' and trim(lo.pod_seq) = '" + objLoadingSummaryResult.getPodSeq()
					+ "'";
		}

		if (!("").equals(objLoadingSummaryResult.getSlot())) {
			whereCond = whereCond + " and lo.SLOT_CODE ='" + objLoadingSummaryResult.getSlot() + "'";
		}
		if (!("").equals(objLoadingSummaryResult.getStack())) {
			whereCond = whereCond + " and lo.STACK_TYPE ='" + objLoadingSummaryResult.getStack() + "'";
		}

			viewApprove = "select * from ( "
						+ "select 'L'as reference,lo.LOADING_ID,INVOICE_NO,to_Char(lo.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT,lo.MLO,get_company(lo.mlo) as mlo_short_name, "
						+ " lo.POL,lo.PORT_SEQUENCE, lo.POD,lo.POD_SEQ,lo.FPOD, "
						+ " lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40,lo.DH40,lo.RH40, "
						+ " lo.DI20,lo.DI40,lo.DI45,lo.MI20,lo.MI40,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40,lo.FLEXI_20,lo.FLEXI_40,lo.NO_OF_TEUS	,lo.TOTAL_WEIGHT,lo.OOG_SLOT_LOSS, "
						+ " lo.REMARKS,lo.WO_NO,lo.IMCO_20,lo.IMCO_40,lo.STACK_TYPE, "
						+ "	lo.SHIPPER_ID,lo.BL_GENERATED,lo.EXVOYAGE,lo.shipment, "
						+ "	lo.SLOT_CODE,get_Company(lo.SLOT_CODE) as slot_name, "
						+ "	lo.flag,c.FC_ADVISE_NO,C.ADVICE_REMARKS,e.emp_id ||'-'|| e.emp_name as empName,lo.SUBSLOT, lo.IS_DPA,lo.BILLING_TERMS, "
						+ "	get_company(lo.SUBSLOT) as SUBSLOT_name,lo.special,vm.VESSEL_NAME as vessel,lo.VOYAGE_ID as voyage,email_id as mailId "
						+ "	from LOADING_SUMMARY lo INNER JOIN  CORRECTION_ADVISE C ON lo.loading_id =c.LOADING_NO "
						+ "	INNER JOIN employee_master e ON e.emp_id=C.CREATED_BY "
						+ "	INNER JOIN vessel_master vm ON vm.VESSEL_CODE=C.VESSEL "
						+ " INNER JOIN  BILL_OF_LADING_HDR BL on BL.LOADING_NO=lo.loading_id  LEFT JOIN SINGLEINVOICE_BL_DTL SI ON SI.BL_NO=BL.BL_NO "
						+ "	where lo.APPROVED_BY is not null and lo.UNLOCK_BY is null and c.STATUS ='Y' and e.emp_id=c.CREATED_BY  "
						+   whereCond 
						+ " UNION ALL "
						+ "	select 'C'as reference,lo.LOADING_ID,INVOICE_NO,to_Char(lo.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT,"
						+ " case when c.MLO is null then lo.mlo else c.mlo end, "
						+ " case when c.MLO is null then get_company(lo.mlo) else get_company(c.mlo) end as mlo_short_name, " 
						+ " c.POL,case when c.PORT_SEQUENCE is null then lo.PORT_SEQUENCE else c.PORT_SEQUENCE end ,c.POD, "
						+ " case when c.POD_SEQ is null then lo.POD_SEQ else c.POD_SEQ end , "
						+ " case when c.FPOD is null then lo.fpod else c.fpod end,  "
						+ "	c.M20,c.M40,c.M45,c.D20,c.D40,c.D45,c.R20,c.R40,c.OOG20,c.OOG40,c.RI20,c.RI40,c.MH40,c.DH40,c.RH40, "
						+ "	c.DI20,c.DI40,c.DI45,c.MI20,c.MI40,c.ODO20,c.ODO40 ,c.OOGI20,c.OOGI40,c.FLEXI_20,c.FLEXI_40,c.NO_OF_TEUS	,c.TOTAL_WEIGHT,c.OOG_SLOT_LOSS, "
						+ "	lo.REMARKS,lo.WO_NO,c.IMCO_20,c.IMCO_40,lo.STACK_TYPE, "
						+ "	lo.SHIPPER_ID,lo.BL_GENERATED,lo.EXVOYAGE,lo.shipment, "
						+ "	lo.SLOT_CODE,get_Company(lo.SLOT_CODE) as slot_name, "
						+ "	lo.flag,c.FC_ADVISE_NO,C.ADVICE_REMARKS,e.emp_id ||'-'|| e.emp_name as empName,lo.SUBSLOT, lo.IS_DPA,lo.BILLING_TERMS, "
						+ "	get_company(lo.SUBSLOT) as SUBSLOT_name,lo.special,vm.VESSEL_NAME as vessel,lo.VOYAGE_ID as voyage,email_id as mailId "
						+ "	from LOADING_SUMMARY lo INNER JOIN  CORRECTION_ADVISE C ON lo.loading_id =c.LOADING_NO "
						+ "	INNER JOIN employee_master e ON e.emp_id=C.CREATED_BY "
						+ "	INNER JOIN vessel_master vm ON vm.VESSEL_CODE=C.VESSEL "
						+ " INNER JOIN  BILL_OF_LADING_HDR BL on BL.LOADING_NO=lo.loading_id  LEFT JOIN SINGLEINVOICE_BL_DTL SI ON SI.BL_NO=BL.BL_NO "
						+ "	where lo.APPROVED_BY is not null and lo.UNLOCK_BY is null and c.STATUS ='Y' and e.emp_id=c.CREATED_BY  "
						+ whereCond 
						+ "	)temp order by  FC_ADVISE_NO,loading_id";
		
		return viewApprove;
	}*/
	
	@Override
	public List<SelectivityBean> getmlo() {
		List<SelectivityBean> lmlo = new ArrayList<>();

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_MLO);
		for (Map row : rows) {
			SelectivityBean bean = new SelectivityBean();
			bean.setId(String.valueOf(row.get("MLO_CODE")));
			bean.setText(String.valueOf(row.get("MLO_SHORT_NAME")));
			lmlo.add(bean);

		}
		return lmlo;
	}
	
	private List<SelectivityBean> getfpod(boolean isAgent,String portList,String company) {
		List<SelectivityBean> lfpod = new ArrayList<>();
		List<Map<String, Object>> rows =null;
		if (!isAgent) {
			rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_FPOD(null,company));
		} else if (!portList.equalsIgnoreCase(null)) {
			rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_FPOD(portList,company));
		}
		
		//List<Map<String, Object>> rows = jdbcTemplate.queryForList(TranshipmentBookingQueryUtil.GET_FPOD);
		for (Map row : rows) {
			SelectivityBean bean = new SelectivityBean();
			bean.setId((String) row.get("port_code"));
			bean.setText((String) row.get("port_name"));
			lfpod.add(bean);

		}
		return lfpod;
	}
	private List<SelectivityBean> getpolList(String voyage,boolean isAgent,String portList,String company) {
		List<SelectivityBean> lpol = new ArrayList<>();
		List<Map<String, Object>> rows=null;
		if (!isAgent) {
			rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POL(null,company), new Object[] { voyage });
		} else if (!portList.equalsIgnoreCase(null)) {
			rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POL(portList,""), new Object[] { voyage });
		}
		for (Map<String,Object> row : rows) {
			SelectivityBean bean = new SelectivityBean();
			String from_port_id = String.valueOf(row.get("from_port_id"));
			String port_sequence = String.valueOf(row.get("port_sequence"));
			String port = port_sequence + "-" + from_port_id;
			bean.setId(port);
			bean.setText(port);
			lpol.add(bean);
		}
		return lpol;
	}
	private List<SelectivityBean> getpodList(String voyage,boolean isAgent,String portList,String company) {
		List<SelectivityBean> lpod = new ArrayList<>();
		//List<Map<String, Object>> podrows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.GET_POD, new Object[] { voyage });
		List<Map<String, Object>> podrows = null;
		if (!isAgent) {
			if(!CommonExcelUtils.checkEmptyString(company).equals("C0001")){
				podrows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POD_COMPANY, new Object[] { voyage });	
			}else{
				podrows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POD, new Object[] { voyage });
			}
		} else if (!portList.equalsIgnoreCase(null)) {
			podrows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_POD_COMPANY, new Object[] { voyage });
		}
		
		for (Map<String,Object> row : podrows) {
			SelectivityBean bean = new SelectivityBean();
			String from_port_id = String.valueOf(row.get("from_port_id"));
			String port_sequence = String.valueOf(row.get("port_sequence"));
			String port = port_sequence + "-" + from_port_id;
			bean.setId(port);
			bean.setText(port);
			lpod.add(bean);
		}
		return lpod;
	}
	@Override
	public List<SelectivityBean> getSlotList() {
		List<SelectivityBean> lSlot = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_SLOT);
		for (Map<String, Object> slotrow : rows) {
			SelectivityBean slotBean = new SelectivityBean();
			slotBean.setId((String) slotrow.get("mlo_CODE"));
			slotBean.setText((String) slotrow.get("MLO_SHORT_NAME"));
			lSlot.add(slotBean);
		}
		return lSlot;
	}
	
	private List<SelectivityBean> getstackDtlList() {
		List<SelectivityBean> stackList = new ArrayList<>();
		try {
			List<Map<String, Object>> srows = new ArrayList<>();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if(!userDetails.isAgent()){
				////not agent
				srows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_STACK);
			}else{
				////for agents
				srows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_STACK_AGENT+" order by code asc");
			}
			for (Map<String, Object> stackrow : srows) {
				SelectivityBean stackBean = new SelectivityBean();
				stackBean.setId(String.valueOf(stackrow.get("code")));
				stackBean.setText(String.valueOf(stackrow.get("code")));
				stackList.add(stackBean);

			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in slot", e);
		}
		return stackList;
	}
	@Override
	public List<SelectivityBean> getSubSlotList() {
		List<SelectivityBean> subSlotList = new ArrayList<>();
		try {
			subSlotList = jdbcTemplate.query(LoadingSummaryQueryUtil.GET_SUB_SLOT, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return subSlotList;
	}
	
	@Override
	@SuppressWarnings("deprecation")
	public boolean checkQuotaionExist(String loadingId) {
		int count= jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.check_quotaion_exist, new Object[] { loadingId });
		return (count > 0) ? true : false; 
		
	}

	@Override
	public List<LoadingSummaryCorrectionBean> getViewCorrectionAdviceDetailsNew(LoadingSummaryResult objPassedParmeters) {
		List<LoadingSummaryCorrectionBean> alLoadingSummaryBean = new ArrayList<>();
		LoadingSummaryCorrectionBean objLoadingSumaryAdviceBean = null;
		String poldtl = "", poddtl = "", fpoddtl = "", polseq = "", podSeq = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			List<SelectivityBean> polList =getpolList(objPassedParmeters.getVoyage(),userDetails.isAgent(),userDetails.getUserPortStr(),userDetails.getCompanyCode());
			List<SelectivityBean> podList =getpodList(objPassedParmeters.getVoyage(),userDetails.isAgent(),userDetails.getUserPortStr(),userDetails.getCompanyCode());
			List<SelectivityBean> mloList =getmlo();
			List<SelectivityBean> fpodList = getfpod(userDetails.isAgent(),userDetails.getUserPortStr(),userDetails.getCompanyCode());
			List<SelectivityBean> slotList = getSlotList();
			List<SelectivityBean> subSlotList = getSubSlotList();
			List<SelectivityBean> stackList =getstackDtlList();
			String viewAdvices = correctionAdvicesQueryNew(objPassedParmeters);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(viewAdvices);
			if (rows.size() != 0) {
				int i=1;
				for (Map<String, Object> row : rows) {
					objLoadingSumaryAdviceBean = new LoadingSummaryCorrectionBean();
					objLoadingSumaryAdviceBean.setIndex(i);
					objLoadingSumaryAdviceBean.setReference(String.valueOf(row.get("reference")));
					objLoadingSumaryAdviceBean.setBlNo(String.valueOf(row.get("blNo")));
					objLoadingSumaryAdviceBean.setDefaultcheckBoxId(false);
					objLoadingSumaryAdviceBean.setCorrectionInv(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("invoice_no"))));
					objLoadingSumaryAdviceBean.setPhcInvoiceNo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("phc_invoice_no"))));
					objLoadingSumaryAdviceBean.setLoadingId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("LOADING_ID"))));
					objLoadingSumaryAdviceBean.setMlo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO"))));
					objLoadingSumaryAdviceBean.setMloName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO_SHORT_NAME"))));
					poldtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POL")));
					polseq = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("PORT_SEQUENCE")));
					poddtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD")));
					podSeq = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD_SEQ")));
					polseq = polseq.replaceAll("\\s", "");
					fpoddtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("FPOD")));
					objLoadingSumaryAdviceBean.setPol(polseq + "-" + poldtl);
					objLoadingSumaryAdviceBean.setPod(podSeq+"-"+poddtl);
					objLoadingSumaryAdviceBean.setPodSequence(podSeq);
					objLoadingSumaryAdviceBean.setFpod(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("FPOD"))));
					objLoadingSumaryAdviceBean.setM20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M20"))));
					objLoadingSumaryAdviceBean.setM40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M40"))));
					objLoadingSumaryAdviceBean.setM45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M45"))));
					objLoadingSumaryAdviceBean.setD20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D20"))));
					objLoadingSumaryAdviceBean.setD40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D40"))));
					objLoadingSumaryAdviceBean.setD45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D45"))));
					objLoadingSumaryAdviceBean.setR20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("R20"))));
					objLoadingSumaryAdviceBean.setR40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("R40"))));
					objLoadingSumaryAdviceBean.setOOG20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG20"))));
					objLoadingSumaryAdviceBean.setOOG40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG40"))));
					objLoadingSumaryAdviceBean.setrI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RI20"))));
					objLoadingSumaryAdviceBean.setrI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RI40"))));
					objLoadingSumaryAdviceBean.setmH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MH40"))));
					objLoadingSumaryAdviceBean.setDH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DH40"))));
					objLoadingSumaryAdviceBean.setrH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RH40"))));
					objLoadingSumaryAdviceBean.setdI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI20"))));
					objLoadingSumaryAdviceBean.setdI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI40"))));
					objLoadingSumaryAdviceBean.setmI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MI20"))));
					objLoadingSumaryAdviceBean.setmI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MI40"))));
					objLoadingSumaryAdviceBean.setdI45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI45"))));
					objLoadingSumaryAdviceBean.setOdo20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("ODO20"))));
					objLoadingSumaryAdviceBean.setOdo40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("ODO40"))));
					objLoadingSumaryAdviceBean.setOogi20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOGI20"))));
					objLoadingSumaryAdviceBean.setOogi40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOGI40"))));
					objLoadingSumaryAdviceBean.setFlexi20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("FLEXI_20"))));
					objLoadingSumaryAdviceBean.setIm20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("IMCO_20"))));
					objLoadingSumaryAdviceBean.setFlexi40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("FLEXI_40"))));
					objLoadingSumaryAdviceBean.setIm40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("IMCO_40"))));
					objLoadingSumaryAdviceBean.setOogslotLoss(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG_SLOT_LOSS"))));
					objLoadingSumaryAdviceBean.setWeight(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("TOTAL_WEIGHT")))));
					objLoadingSumaryAdviceBean.setRemarks(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("REMARKS"))));
					objLoadingSumaryAdviceBean.setWoNumber(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("WO_NO"))));
					objLoadingSumaryAdviceBean.setStack(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("STACK_TYPE"))));
					objLoadingSumaryAdviceBean.setShipment(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SHIPMENT"))));
					objLoadingSumaryAdviceBean.setFlag(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("flag"))));
					objLoadingSumaryAdviceBean.setSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SLOT_CODE"))));
					objLoadingSumaryAdviceBean.setSlotName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SLOT_NAME"))));
					objLoadingSumaryAdviceBean.setSubSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT"))));
					objLoadingSumaryAdviceBean.setSubSlot(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT_name"))));
					objLoadingSumaryAdviceBean.setBillingTerms(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("billing_terms"))));
					objLoadingSumaryAdviceBean.setSpecial(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("special"))));
					objLoadingSumaryAdviceBean.setInvoiceTo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("INVOICE_TO"))));
					objLoadingSumaryAdviceBean.setInvoiceToName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("invoicetoName"))));
					if(objLoadingSumaryAdviceBean.getReference().equals("B")){
						objLoadingSumaryAdviceBean.setMloList(mloList);
						objLoadingSumaryAdviceBean.setFpodList(fpodList);
						objLoadingSumaryAdviceBean.setPolList(polList);
						objLoadingSumaryAdviceBean.setPodList(podList);
						objLoadingSumaryAdviceBean.setSlotList(slotList);
						objLoadingSumaryAdviceBean.setSubSlotList(subSlotList);
						objLoadingSumaryAdviceBean.setShipmentList(Arrays.asList(shipmentArray));
						objLoadingSumaryAdviceBean.setStackList(stackList);
						objLoadingSumaryAdviceBean.setPayerList(getMloPayerList(objLoadingSumaryAdviceBean.getMlo(),poldtl,fpoddtl,CommonExcelUtils.checkEmptyString(String.valueOf(row.get("LOADING_ID")))));
						Collections.sort(objLoadingSumaryAdviceBean.getShipmentList());
						objLoadingSumaryAdviceBean.setBillingTermsList(Arrays.asList(billingTermsArray));
						Collections.sort(objLoadingSumaryAdviceBean.getBillingTermsList());
						objLoadingSumaryAdviceBean.setSpecialList(Arrays.asList(specialArray));
						Collections.sort(objLoadingSumaryAdviceBean.getSpecialList());
					}
					List<LoadingSummaryCorrectionBean> al=new ArrayList<>();
					objLoadingSumaryAdviceBean.setSubCorrectionReqList(al);
					
					alLoadingSummaryBean.add(objLoadingSumaryAdviceBean);
					i++;
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alLoadingSummaryBean;
	
	}

	private String correctionAdvicesQueryNew(LoadingSummaryResult objPassedParmeters) {
		String viewQuery;
		String whereCond = "and lo.voyage_id = '" + objPassedParmeters.getVoyage() + "' and lo.pol = '" + objPassedParmeters.getPol() + "' and trim(lo.PORT_SEQUENCE) = '" + objPassedParmeters.getPolSeq() + "'";

		if (!("").equals(objPassedParmeters.getPod())) {
			whereCond += whereCond + " and lo.pod ='" + objPassedParmeters.getPod() + "' and trim(lo.POD_SEQ)='"+objPassedParmeters.getPodSeq()+"'";
		}

		if (!("").equals(objPassedParmeters.getSlot())) {
			whereCond += " and lo.SLOT_CODE ='" + objPassedParmeters.getSlot() + "'";
		}

		if (!("").equals(objPassedParmeters.getStack())) {
			whereCond += " and lo.STACK_TYPE ='" + objPassedParmeters.getStack() + "'";
		}
		
		if (!("").equals(objPassedParmeters.getMloName())) {
			whereCond += " and lo.mlo ='" + objPassedParmeters.getMloName() + "'";
		}
	
			viewQuery =
					"select * from (select 	'A' as reference,si.invoice_no,string_agg(pi.invoice_no,',') as phc_invoice_no,lo.LOADING_ID,lo.MLO,get_company(lo.MLO) AS mlo_short_name,lo.POL,lo.PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45, "
							+ "	lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40,lo.DH40,lo.RH40,lo.DI20,lo.DI40,lo.DI45,lo.MI20,lo.MI40,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40,lo.FLEXI_20,lo.FLEXI_40,BL.bl_no as blNo, "
							+ "	lo.NO_OF_TEUS,lo.TOTAL_WEIGHT,lo.OOG_SLOT_LOSS,lo.REMARKS,lo.WO_NO,lo.IMCO_20	,lo.IMCO_40,lo.STACK_TYPE,lo.SHIPMENT,lo.SLOT_CODE,get_company(lo.SLOT_CODE) AS slot_name "
							+ "	,lo.flag,lo.SUBSLOT,get_company(lo.SUBSLOT) AS SUBSLOT_name,lo.billing_terms,lo.special,lo.INVOICE_TO,GET_PAYER_SHORTNAME(lo.INVOICE_TO)  as invoicetoName "
							+ "	from loading_summary lo INNER JOIN BILL_OF_LADING_HDR BL ON lo.LOADING_ID=BL.LOADING_NO inner join voyage v on v.voyage_id =lo.voyage_id LEFT JOIN (select invoice_no,unnest(array_append(string_to_array(null_or_empty(other_bl,''), ','),bl_no::text)) bl_no from SINGLEINVOICE_BL_DTL ) SI ON SI.BL_NO=BL.BL_NO "
							+ " left join phc_invoice_bl_dtl pi on pi.BL_NO=BL.BL_NO WHERE v.company_wise in('C0001','C0003','C0004','C0028','C0029') and "
							+ "	lo.loading_id NOT IN (SELECT  LOADING_no FROM correction_advise where status IN ('W','PA') ) and (lo.APPROVED_BY is not null) and lo.book_dtl_id not in (select booking_request_detail.book_dtl_id from (select * from booking_request_detail where book_req_id = (select book_req_id from booking_request_header where voyage_no='"+objPassedParmeters.getVoyage()+"') "
							+ "	) booking_request_detail "
							+ " inner join transhipment_request_detail on transhipment_request_detail.booking_req_dtl_id=booking_request_detail.book_dtl_id "
							+ "inner join booking_request_detail booking_request_details on transhipment_request_detail.transhipment_dtl_id=booking_request_details.transhipment_dtl_id ) and lo.NO_OF_TEUS > 0 "
							+ whereCond 
							+ " group by si.invoice_no,BL.bl_no,lo.LOADING_ID,lo.MLO,get_company(lo.MLO) ,lo.POL,lo.PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45, 	lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40,lo.DH40,lo.RH40,lo.DI20,lo.DI40,lo.DI45,lo.MI20,lo.MI40,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40,lo.FLEXI_20,lo.FLEXI_40, 	lo.NO_OF_TEUS,lo.TOTAL_WEIGHT,lo.OOG_SLOT_LOSS,lo.REMARKS,lo.WO_NO,lo.IMCO_20	,lo.IMCO_40,lo.STACK_TYPE,lo.SHIPMENT,lo.SLOT_CODE,get_company(lo.SLOT_CODE) ,lo.flag,lo.SUBSLOT,get_company(lo.SUBSLOT) ,lo.billing_terms,lo.special,lo.INVOICE_TO,GET_PAYER_SHORTNAME(lo.INVOICE_TO) "
							+ " union all "
							+ "select 	'B' as reference,si.invoice_no,string_agg(pi.invoice_no,',') as phc_invoice_no,lo.LOADING_ID,lo.MLO,get_company(lo.MLO) AS mlo_short_name,lo.POL,lo.PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45, "
							+ "	lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40,lo.DH40,lo.RH40,lo.DI20,lo.DI40,lo.DI45,lo.MI20,lo.MI40,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40,lo.FLEXI_20,lo.FLEXI_40,BL.bl_no as blNo, "
							+ "	lo.NO_OF_TEUS,lo.TOTAL_WEIGHT,lo.OOG_SLOT_LOSS,lo.REMARKS,lo.WO_NO,lo.IMCO_20	,lo.IMCO_40,lo.STACK_TYPE,lo.SHIPMENT,lo.SLOT_CODE,get_company(lo.SLOT_CODE) AS slot_name "
							+ "	,lo.flag,lo.SUBSLOT,get_company(lo.SUBSLOT) AS SUBSLOT_name,lo.billing_terms,lo.special,lo.INVOICE_TO,GET_PAYER_SHORTNAME(lo.INVOICE_TO)  as invoicetoName "
							+ "	from loading_summary lo INNER JOIN BILL_OF_LADING_HDR BL ON lo.LOADING_ID=BL.LOADING_NO inner join voyage v on v.voyage_id =lo.voyage_id  LEFT JOIN (select invoice_no,unnest(array_append(string_to_array(null_or_empty(other_bl,''), ','),bl_no::text)) bl_no from SINGLEINVOICE_BL_DTL ) SI ON SI.BL_NO=BL.BL_NO "
							+ " left join phc_invoice_bl_dtl pi on pi.BL_NO=BL.BL_NO WHERE v.company_wise in('C0001','C0003','C0004','C0028','C0029') and "
							+ "	lo.loading_id NOT IN (SELECT  LOADING_no FROM correction_advise  where status IN ('W','PA') ) and (lo.APPROVED_BY is not null) and lo.book_dtl_id not in (select booking_request_detail.book_dtl_id from (select * from booking_request_detail where book_req_id = (select book_req_id from booking_request_header where voyage_no='"+objPassedParmeters.getVoyage()+"') "
							+ ") booking_request_detail "
							+ " inner join transhipment_request_detail on transhipment_request_detail.booking_req_dtl_id=booking_request_detail.book_dtl_id "
							+ " inner join booking_request_detail booking_request_details on transhipment_request_detail.transhipment_dtl_id=booking_request_details.transhipment_dtl_id) and lo.NO_OF_TEUS > 0 " 
							+ whereCond
							+" group by si.invoice_no,BL.bl_no,lo.LOADING_ID,lo.MLO,get_company(lo.MLO) ,lo.POL,lo.PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45, 	lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40,lo.DH40,lo.RH40,lo.DI20,lo.DI40,lo.DI45,lo.MI20,lo.MI40,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40,lo.FLEXI_20,lo.FLEXI_40, 	lo.NO_OF_TEUS,lo.TOTAL_WEIGHT,lo.OOG_SLOT_LOSS,lo.REMARKS,lo.WO_NO,lo.IMCO_20	,lo.IMCO_40,lo.STACK_TYPE,lo.SHIPMENT,lo.SLOT_CODE,get_company(lo.SLOT_CODE)  ,lo.flag,lo.SUBSLOT,get_company(lo.SUBSLOT) ,lo.billing_terms,lo.special,lo.INVOICE_TO,GET_PAYER_SHORTNAME(lo.INVOICE_TO))temp order by temp.LOADING_ID,reference";
			
			
			System.out.println(viewQuery);

			
			return viewQuery;
			
			
		
		
		
	}

	@Override
	public LoadingSummaryCorrectionBean getApprovedCorrectionDtls(String correctionId) {
			LoadingSummaryCorrectionBean objCreatedDtls=jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.sFETCH_CORRECTION_ADVICE,new Object[]{correctionId}, new BeanPropertyRowMapper<>(LoadingSummaryCorrectionBean.class));
		return objCreatedDtls;
	}
	
	@Override
	public List<LoadingSummaryCorrectionBean> getRejectCorrectionDtls(String correctionId) {
		String query ="select fc_advise_no as correctionId, email_id as mailId from correction_advise ca INNER JOIN employee_master em on ca.created_by=em.emp_id where fc_advise_no in ("+correctionId+") ";
		List<LoadingSummaryCorrectionBean> lobjCreatedDtls=jdbcTemplate.query(query, new BeanPropertyRowMapper<>(LoadingSummaryCorrectionBean.class));
		return lobjCreatedDtls;
	}

	@Override
	@SuppressWarnings("deprecation")
	public boolean bunkerConfirmation(String voyage,String pol,String type,String sailingDat) {
		boolean isBunkerConfirm=false;
		String robVoyage="";
		int bunkercount=0;
		try{
			int count=jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.CHECK_BUNKER_CONFIRMATION,new Object[]{voyage});
			if(count > 0){
				//Pre Voyage Check
				switch(type){
				case "B" :
						/*List<Map<String,Object>> robVoyagels=jdbcTemplate.queryForList(BookingReportQueryUtil.GET_ROB_Voyage_DETAILS,	new Object[]{voyage});
						 for(Map<String,Object> rows:robVoyagels){
							 robVoyage=CommonExcelUtils.checkEmptyString(String.valueOf(rows.get("PRE_VOYAGE")));
						 }				
						if(!robVoyage.equals("")){
							bunkercount=jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.CHECK_BUNKER_CONFIRMATION_PRE_VOYAGE,new Object[]{robVoyage});
						}else{
							bunkercount=jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.CHECK_BUNKER_CONFIRMATION_ON_HIRE,new Object[]{voyage});
						}*/
					bunkercount=jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.CHECK_BUNKER_CONFIRMATION_PRE_VOYAGE,new Object[]{voyage,pol});
					break;
				case "C":
					SimpleDateFormat dateFormat1 = new SimpleDateFormat("dd/MM/yyyy");
					Date date = dateFormat1.parse(sailingDat);
					sailingDat = dateFormat1.format(date);
					bunkercount=jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.CHECK_CHARTER_CONFIRMATION_VOYAGE,new Object[]{voyage,sailingDat});
					break;
				}
			isBunkerConfirm = bunkercount == 0 ? true : false ;
			}else{
				isBunkerConfirm =false;
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return isBunkerConfirm;
	}


	@Override
	public List<LoadingSummaryCorrectionBean> requestForCorrection(LoadingSummaryCorrectionBean objs) throws SQLException, DataAccessException, NumberFormatException {
		HashMap<String,String> mapDept=new HashMap<>();
		mapDept.put("DP002", "OPERATION");
		mapDept.put("DP003", "CUSTOMER SERVICE");
		mapDept.put("DP011", "FINANCE");
		mapDept.put("DP013", "PRICING");
		mapDept.put("DP015", "TRADE");
		mapDept.put("DP022", "TENDER");
		mapDept.put("DP023", "RED SEA");
		mapDept.put("DP024", "PRICING C/O SALES");
		mapDept.put("DP025", "SINGAPORE TEAM");
		String whereCond = "";
		String filterQuery = null;
		String getAgentPorts = null;
		String agentPorts = null;
		String EmpFlag = null;
		String query = "";
		
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		List<LoadingSummaryCorrectionBean> alLoadingSummaryBean = new ArrayList<>();
		if(objs.getVesselId()=="" && objs.getVoyageNo()=="" && objs.getPol()!=""){
			String polADVICE = "SELECT fc_advise_no as correctionId, loading_no as loadingId, vessel, voyage,   TO_CHAR( sailing_dt,'DD/MM/YYYY') as sailing_dt , "
					+ " ca.status, ca.created_by ||'-'||get_empname(ca.created_by) as createdBy, TO_CHAR( created_dt,'DD/MM/YYYY hh24:mi')  as createdDate , approved_by ||'-'|| get_empname(approved_by) as approvedBy, TO_CHAR (approved_date,'DD/MM/YYYY hh24:mi') as approvedDt,rejected_by ||'-'|| get_empname(rejected_by) as rejectedBy, TO_CHAR (rejected_date,'DD/MM/YYYY hh24:mi') as rejectedDt, "
					+ " get_company(mlo) as mlo, port_sequence ||'-'|| pol as pol,pod_seq ||'-'|| pod as pod, fpod, m20, m40, m45, d20, d40, d45, "
					+ " r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, "
					+ " mi20, mi40, flexi_20, flexi_40, imco_20, imco_40, total_weight,ODO20,ODO40,OOGI20,OOGI40, "
					+ " oog_slot_loss, no_of_teus,get_company(slot) as slotName,get_company(subslot) as subSlot,special,shipment,stack,wono,invoice_no,billingterms,department,requested_department reqdepartment "
					+ " FROM correction_advise ca, voyage vo where loading_no is not null and vo.voyage_id = ca.voyage and ca.voyage in (select distinct v.voyage_id from "
					+ " voyage v, sector_master sm, VIEW_USER_RIGHTS_FOR_LIST ur  where v.sector_id = sm.sector_code and sm.sec_company_code = ur.company_code and "
					+ " ur.form_code =  '"+ objs.getReference() +"' and ur.user_id = '"+ userId +"') ";
			
			if(objs.getPol()!=null && objs.getPol().indexOf("-")==-1){
				whereCond = search(objs);
				query = polADVICE +" and fc_advise_no is not null " + whereCond;
			}else{
				whereCond = searchDet(objs);	
				query = "select * from ( "+polADVICE +") as a where correctionId is not null " + whereCond;
			}
			
			
		} else{
			if(objs.getPol()!=null && objs.getPol().indexOf("-")==-1){
				whereCond = search(objs);
				query = LoadingSummaryQueryUtil.ADVICE +" and fc_advise_no is not null " + whereCond +" ORDER BY created_dt DESC";
			}else{
				whereCond = searchDet(objs);	
				query = "select * from ( "+LoadingSummaryQueryUtil.ADVICE  +") as a where correctionId is not null " + whereCond;
			}
		}
			
		// agent

		
		List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SalesRptQueryUtil.getEmpDetails, new Object[] { userId });
		for (Map<String, Object> row : rows1) {
			EmpFlag = row.get("LOGIN_FLAG").toString();
			if (row.get("PORT") != null)
				getAgentPorts = row.get("PORT").toString();

		}
		if (getAgentPorts == null)
			getAgentPorts = "";
		if (EmpFlag.equals("A")) {
			if (getAgentPorts == null || getAgentPorts.equals("")) {
				getAgentPorts = "";
			} else {
				String[] portList = getAgentPorts.split(",");
				for (int i = 0; i < portList.length; i++) {
					if (agentPorts == null) {
						agentPorts = "'" + portList[i] + "'";
					} else {
						agentPorts = agentPorts + ",'" + portList[i] + "'";
					}
				}
			}
			if (agentPorts == null) {
				agentPorts = "''";
			}
			filterQuery = "select * from (" + query + ") as aa  where pol in (" + agentPorts + ") or pod in (" + agentPorts + ")";
		}
		if (!CommonExcelUtils.checkEmptyString(objs.getCompanyCode()).equals("")) {
			filterQuery = "select * from (" + query + ") as aa where voyage  in (select voyage_id from voyage  where sector_id in (select Sector_code  from sector_master where sec_company_code ='" + objs.getCompanyCode() + "'))";
			filterQuery += " ORDER BY createdDate DESC";
		} else {
			filterQuery = query;
		}
		
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(filterQuery);
		LoadingSummaryCorrectionBean obj = null;
		for (Map<String, Object> row : rows) {
			obj = new LoadingSummaryCorrectionBean();
			obj.setCorrectionId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("correctionId"))));
			obj.setLoadingId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("loadingId"))));
			obj.setVessel(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("vessel"))));
			obj.setVoyage(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("voyage"))));
			obj.setPol(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("pol"))));
			obj.setPod(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("pod"))));
			obj.setSailingDate(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("sailing_dt"))));
			obj.setCorrectionInv(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("invoice_no"))));
			String status = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("status")));
			if(status.equals("A")){
				obj.setStatus("Approved");
				obj.setOperatedBy(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("approvedBy"))));
				obj.setOperatedDt(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("approvedDt"))));
			}else if(status.equals("R")){
				obj.setStatus("Rejected");
				obj.setOperatedBy(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rejectedBy"))));
				obj.setOperatedDt(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rejectedDt"))));
			}else if(status.equals("PA")){
				// Pre-existing branch was missing: PA was silently shown as "Pending".
				obj.setStatus("Partially Approved");
			}else{
				obj.setStatus("Pending");
			}
			obj.setCreatedBy(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("createdBy"))));
			obj.setCreatedDate(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("createdDate"))));
			obj.setMlo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("mlo"))));
			obj.setM20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M20"))));
			obj.setM40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M40"))));
			obj.setM45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M45"))));
			obj.setD20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D20"))));
			obj.setD40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D40"))));
			obj.setD45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D45"))));
			obj.setR20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("R20"))));
			obj.setR40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("R40"))));
			obj.setOOG20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG20"))));
			obj.setOOG40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG40"))));
			obj.setrI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RI20"))));
			obj.setrI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RI40"))));
			obj.setmH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MH40"))));
			obj.setDH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DH40"))));
			obj.setrH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RH40"))));
			obj.setdI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI20"))));
			obj.setdI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI40"))));
			obj.setmI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MI20"))));
			obj.setmI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MI40"))));
			obj.setdI45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI45"))));
			obj.setOdo20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("ODO20"))));
			obj.setOdo40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("ODO40"))));
			obj.setOogi20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOGI20"))));
			obj.setOogi40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOGI40"))));
			obj.setFlexi20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("FLEXI_20"))));
			obj.setIm20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("IMCO_20"))));
			obj.setFlexi40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("FLEXI_40"))));
			obj.setIm40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("IMCO_40"))));
			obj.setOogslotLoss(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG_SLOT_LOSS"))));
			obj.setWeight(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("TOTAL_WEIGHT")))));
			obj.setTotalTeus(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("no_of_teus"))));
			obj.setWoNumber(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("wono"))));
			obj.setStack(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("stack"))));
			obj.setShipment(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("shipment"))));
			obj.setSlotName(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("slotName"))));
			obj.setSubSlot(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("subSlot"))));
			obj.setSpecial(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("special"))));
			obj.setFpod(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("fpod"))));
			obj.setBillingTerms(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("billingterms"))));
			obj.setDepartment(CommonExcelUtils.checkEmptyStringSToHypen(mapDept.get(String.valueOf(row.get("department")))));
			obj.setReqdepartment(CommonExcelUtils.checkEmptyStringSToHypen(mapDept.get(String.valueOf(row.get("reqdepartment")))));
			obj.setSubList(false);
			obj.setFilelist(fetchFileName(obj.getCorrectionId()));
			List<LoadingSummaryCorrectionBean> alList=jdbcTemplate.query(LoadingSummaryQueryUtil.getCorrectionADviceReportDetails, new Object[] { obj.getCorrectionId() },new BeanPropertyRowMapper<>(LoadingSummaryCorrectionBean.class));
			//obj.setSubCorrectionReqList(new ArrayList<LoadingSummaryCorrectionBean>());
			obj.setSubCorrectionReqList(alList);
			alLoadingSummaryBean.add(obj);
		}
		
		
		try {
			LoadingSummaryCorrectionBean beanLog = new LoadingSummaryCorrectionBean();
			auditLogDao.auditLogForInsertList("", "F3491", "", "LIST");
		} catch (Exception e) {
			e.printStackTrace();
		}

		return alLoadingSummaryBean;
	}
	
	@Override
	public List<LoadingSummaryCorrectionBean> getPendingList(int limit, int offset, String formCode, String userId) {
//		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<LoadingSummaryCorrectionBean> alLoadingSummaryBean = new ArrayList<>();
		HashMap<String,String> mapDept=new HashMap<>();
		mapDept.put("DP002", "OPERATION");
		mapDept.put("DP003", "CUSTOMER SERVICE");
		mapDept.put("DP011", "FINANCE");
		mapDept.put("DP013", "PRICING");
		mapDept.put("DP015", "TRADE");
		try {
			String query = ""
					+ "SELECT fc_advise_no as correctionId, loading_no as loadingId, vessel, voyage, "
					+ "TO_CHAR( sailing_dt,'DD/MM/YYYY') as sailing_dt ,  status, created_by ||'-'||get_empname(created_by) as createdBy, "
					+ "TO_CHAR( created_dt,'DD/MM/YYYY hh24:mi')  as createdDate , approved_by ||'-'|| get_empname(approved_by) as approvedBy, "
					+ "TO_CHAR (approved_date,'DD/MM/YYYY hh24:mi') as approvedDt,rejected_by ||'-'|| get_empname(rejected_by) as rejectedBy, "
					+ "TO_CHAR (rejected_date,'DD/MM/YYYY hh24:mi') as rejectedDt, get_company(mlo) as mlo, port_sequence ||'-'|| pol as pol,pod_seq ||'-'|| pod as pod, "
					+ "fpod, m20, m40, m45, d20, d40, d45,  r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, "
					+ "mi20, mi40, flexi_20, flexi_40, imco_20, imco_40, total_weight,ODO20,ODO40,OOGI20,OOGI40, "
					+ "oog_slot_loss, no_of_teus,get_company(slot) as slotName,get_company(subslot) as subSlot,special,shipment, "
					+ "stack,wono,invoice_no,billingterms,department FROM correction_advise ca where loading_no is not null and fc_advise_no is not null  and ca.status in ('A','R','W','PA') ORDER BY created_dt DESC";
			
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
			LoadingSummaryCorrectionBean obj = new LoadingSummaryCorrectionBean();
			for (Map<String, Object> row : rows) 
			{
				obj.setCorrectionId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("correctionId"))));
				obj.setLoadingId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("loadingId"))));
				obj.setVessel(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("vessel"))));
				obj.setVoyage(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("voyage"))));
				obj.setPol(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("pol"))));
				obj.setPod(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("pod"))));
				obj.setSailingDate(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("sailing_dt"))));
				obj.setCorrectionInv(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("invoice_no"))));
				String status = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("status")));
				if(status.equals("A")){
					obj.setStatus("Approved");
					obj.setOperatedBy(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("approvedBy"))));
					obj.setOperatedDt(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("approvedDt"))));
				}else if(status.equals("R")){
					obj.setStatus("Rejected");
					obj.setOperatedBy(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rejectedBy"))));
					obj.setOperatedDt(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rejectedDt"))));
				}else if(status.equals("PA")){
					// Pre-existing branch was missing: PA was silently shown as "Pending".
					obj.setStatus("Partially Approved");
				}else{
					obj.setStatus("Pending");
				}
				obj.setCreatedBy(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("createdBy"))));
				obj.setCreatedDate(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("createdDate"))));
				obj.setMlo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("mlo"))));
				obj.setM20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M20"))));
				obj.setM40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M40"))));
				obj.setM45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M45"))));
				obj.setD20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D20"))));
				obj.setD40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D40"))));
				obj.setD45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D45"))));
				obj.setR20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("R20"))));
				obj.setR40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("R40"))));
				obj.setOOG20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG20"))));
				obj.setOOG40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG40"))));
				obj.setrI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RI20"))));
				obj.setrI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RI40"))));
				obj.setmH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MH40"))));
				obj.setDH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DH40"))));
				obj.setrH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RH40"))));
				obj.setdI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI20"))));
				obj.setdI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI40"))));
				obj.setmI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MI20"))));
				obj.setmI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MI40"))));
				obj.setdI45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI45"))));
				obj.setOdo20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("ODO20"))));
				obj.setOdo40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("ODO40"))));
				obj.setOogi20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOGI20"))));
				obj.setOogi40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOGI40"))));
				obj.setFlexi20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("FLEXI_20"))));
				obj.setIm20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("IMCO_20"))));
				obj.setFlexi40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("FLEXI_40"))));
				obj.setIm40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("IMCO_40"))));
				obj.setOogslotLoss(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG_SLOT_LOSS"))));
				obj.setWeight(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("TOTAL_WEIGHT")))));
				obj.setTotalTeus(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("no_of_teus"))));
				obj.setWoNumber(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("wono"))));
				obj.setStack(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("stack"))));
				obj.setShipment(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("shipment"))));
				obj.setSlotName(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("slotName"))));
				obj.setSubSlot(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("subSlot"))));
				obj.setSpecial(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("special"))));
				obj.setFpod(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("fpod"))));
				obj.setBillingTerms(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("billingterms"))));
				obj.setDepartment(CommonExcelUtils.checkEmptyStringSToHypen(mapDept.get(String.valueOf(row.get("department")))));
				obj.setSubList(false);
				alLoadingSummaryBean.add(obj);
			}
		}catch (DataAccessException e) {
			//LOGGER.error("Error in get Credit Note List", e);
		}
		return alLoadingSummaryBean;
	}

	public String search(LoadingSummaryCorrectionBean objrevenueregister) throws SQLException {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		
		String whereCond = "";
		if (objrevenueregister.getVesselId() != null && !objrevenueregister.getVesselId().isEmpty()) {
			whereCond += " and ca.vessel  = '" + objrevenueregister.getVesselId() + "'";
		}

		if (objrevenueregister.getVoyageNo() != null && !objrevenueregister.getVoyageNo().isEmpty()) {
			whereCond += " and ca.voyage  = '" + objrevenueregister.getVoyageNo() + "'";
		}
		if (userId.equalsIgnoreCase("E685")) {
			whereCond += " and ca.voyage in (select voyage_id from voyage where  (sector_id   in ('CIX','GALEX','ADHOC','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS','FMS','FAS') or null_or_empty(mktg_flag,'')='SIN-MKTG'))";
		}
		if ((objrevenueregister.getFromDate() != null && !objrevenueregister.getFromDate().isEmpty())
				&& (objrevenueregister.getToDate() != null && !objrevenueregister.getToDate().isEmpty())) {
			whereCond += " and ((ca.created_dt >= to_date('" + objrevenueregister.getFromDate() + "','dd/mm/yyyy')";
			whereCond += " and ca.created_dt <= to_date('" + objrevenueregister.getToDate() + "','dd/mm/yyyy')))";
		} else if (objrevenueregister.getFromDate() != null && !objrevenueregister.getFromDate().isEmpty()) {
			whereCond += " and (ca.created_dt >= to_date('" + objrevenueregister.getFromDate() + "','dd/mm/yyyy'))";
		} else if (objrevenueregister.getToDate() != null && !objrevenueregister.getToDate().isEmpty()) {
			whereCond += " and (ca.created_dt <= to_date('" + objrevenueregister.getToDate() + "','dd/mm/yyyy'))";
		}
		if (objrevenueregister.getPol() != null && !objrevenueregister.getPol().isEmpty()) {
			whereCond += " and ca.pol ='" + objrevenueregister.getPol() + "'";
		}
		if (objrevenueregister.getPod() != null && !objrevenueregister.getPod().isEmpty()) {
			whereCond += " and ca.pod ='" + objrevenueregister.getPod() + "'";
		}
		if (!CommonExcelUtils.checkEmptyString(objrevenueregister.getStatus()).equals("") && !CommonExcelUtils.checkEmptyString(objrevenueregister.getStatus()).equals("B")) {
				whereCond += " and ca.status ='" + objrevenueregister.getStatus() + "'";
		} else {
				whereCond += " and ca.status in ('A','R','W','PA')";
		}
		if(objrevenueregister.getCorrectionId()!=null && !objrevenueregister.getCorrectionId().isEmpty()){
			whereCond += " and ca.fc_advise_no = '"+objrevenueregister.getCorrectionId()+"'";
		}
		if(objrevenueregister.getCrDeptId()!=null && !objrevenueregister.getCrDeptId().isEmpty()){
			whereCond += " and get_emp_dept(ca.created_by) = '"+objrevenueregister.getCrDeptId()+"'";
		}
		if(objrevenueregister.getCaDeptId()!=null && !objrevenueregister.getCaDeptId().isEmpty()){
			whereCond += " and ( requested_department = '"+objrevenueregister.getCaDeptId()+"' or ( '"+objrevenueregister.getCaDeptId()+"' in (select distinct dept from  employee_master em where emp_id=pa_approved_by)))";
		}
		return whereCond;
	}

	public String searchDet(LoadingSummaryCorrectionBean objrevenueregister) throws SQLException {

		String whereCond = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		if (objrevenueregister.getVesselId() != null && !objrevenueregister.getVesselId().isEmpty()) {
			whereCond += " and vessel  = '" + objrevenueregister.getVesselId() + "'";
		}

		if (objrevenueregister.getVoyageNo() != null && !objrevenueregister.getVoyageNo().isEmpty()) {
			whereCond += " and voyage  = '" + objrevenueregister.getVoyageNo() + "'";
		}
		if (userId.equalsIgnoreCase("E685")) {
			whereCond += " and voyage in (select voyage_id from voyage where  (sector_id   in ('CIX','GALEX','ADHOC','ADHOC (SIN)','CISC','CSC','AES','SGS','ADHOC-SPICT','CUL- ADHOC','EBS','FAS') or null_or_empty(mktg_flag,'')='SIN-MKTG'))";
		}
		if ((objrevenueregister.getFromDate() != null && !objrevenueregister.getFromDate().isEmpty())
				&& (objrevenueregister.getToDate() != null && !objrevenueregister.getToDate().isEmpty())) {
			whereCond += " and ((to_date(created_dt,'dd/mm/yyyy') >= to_date('" + objrevenueregister.getFromDate() + "','dd/mm/yyyy')";
			whereCond += " and to_date(created_dt,'dd/mm/yyyy') <= to_date('" + objrevenueregister.getToDate() + "','dd/mm/yyyy')))";
		} else if (objrevenueregister.getFromDate() != null && !objrevenueregister.getFromDate().isEmpty()) {
			whereCond += " and (to_date(created_dt,'dd/mm/yyyy') >= to_date('" + objrevenueregister.getFromDate() + "','dd/mm/yyyy'))";
		} else if (objrevenueregister.getToDate() != null && !objrevenueregister.getToDate().isEmpty()) {
			whereCond += " and (to_date(created_dt,'dd/mm/yyyy') <= to_date('" + objrevenueregister.getToDate() + "','dd/mm/yyyy'))";
		}
		if (objrevenueregister.getPol() != null && !objrevenueregister.getPol().isEmpty()) {
			whereCond += " and pol ='" + objrevenueregister.getPol() + "'";
		}
		if (objrevenueregister.getPod() != null && !objrevenueregister.getPod().isEmpty()) {
			whereCond += " and pod ='" + objrevenueregister.getPod() + "'";
		}
		if (!CommonExcelUtils.checkEmptyString(objrevenueregister.getStatus()).equals("") && !CommonExcelUtils.checkEmptyString(objrevenueregister.getStatus()).equals("B")) {
				whereCond += " and status ='" + objrevenueregister.getStatus() + "'";
		} else {
				whereCond += " and status in ('A','R','W','PA')";
		}
		if(objrevenueregister.getCorrectionId()!=null && !objrevenueregister.getCorrectionId().isEmpty()){
			whereCond += " and fc_advise_no = '"+objrevenueregister.getCorrectionId()+"'";
		}
		if(objrevenueregister.getCrDeptId()!=null && !objrevenueregister.getCrDeptId().isEmpty()){
			whereCond += " and get_emp_dept(created_by) = '"+objrevenueregister.getCrDeptId()+"'";
		}
		
		if(objrevenueregister.getCaDeptId()!=null && !objrevenueregister.getCaDeptId().isEmpty()){
			whereCond += " and requested_department = '"+objrevenueregister.getCaDeptId()+"'";
		}
		return whereCond;
	}
	
	public String searchEXPDET(LoadingSummaryCorrectionBean objrevenueregister) throws SQLException {

		String whereCond = "";
		if (objrevenueregister.getVesselId() != null && !objrevenueregister.getVesselId().isEmpty()) {
			whereCond += " and vessel  = '" + objrevenueregister.getVesselId() + "'";
		}

		if (objrevenueregister.getVoyageNo() != null && !objrevenueregister.getVoyageNo().isEmpty()) {
			whereCond += " and voyage  = '" + objrevenueregister.getVoyageNo() + "'";
		}
		if ((objrevenueregister.getFromDate() != null && !objrevenueregister.getFromDate().isEmpty())
				&& (objrevenueregister.getToDate() != null && !objrevenueregister.getToDate().isEmpty())) {
			whereCond += " and ((ca.created_dt >= to_date('" + objrevenueregister.getFromDate() + "','dd/mm/yyyy')";
			whereCond += " and ca.created_dt <= to_date('" + objrevenueregister.getToDate() + "','dd/mm/yyyy')))";
		} else if (objrevenueregister.getFromDate() != null && !objrevenueregister.getFromDate().isEmpty()) {
			whereCond += " and (ca.created_dt >= to_date('" + objrevenueregister.getFromDate() + "','dd/mm/yyyy'))";
		} else if (objrevenueregister.getToDate() != null && !objrevenueregister.getToDate().isEmpty()) {
			whereCond += " and (ca.created_dt <= to_date('" + objrevenueregister.getToDate() + "','dd/mm/yyyy'))";
		}
		if (objrevenueregister.getPol() != null && !objrevenueregister.getPol().isEmpty()) {
			whereCond += " and cad.pol ='" + objrevenueregister.getPol() + "'";
		}
		if (objrevenueregister.getPod() != null && !objrevenueregister.getPod().isEmpty()) {
			whereCond += " and cad.pod ='" + objrevenueregister.getPod() + "'";
		}
		if (!CommonExcelUtils.checkEmptyString(objrevenueregister.getStatus()).equals("") && !CommonExcelUtils.checkEmptyString(objrevenueregister.getStatus()).equals("B")) {
				whereCond += " and ca.status ='" + objrevenueregister.getStatus() + "'";
		} else {
				whereCond += " and ca.status in ('A','R','W','PA')";
		}
		if(objrevenueregister.getCorrectionId()!=null && !objrevenueregister.getCorrectionId().isEmpty()){
			whereCond += " and fc_advise_no = '"+objrevenueregister.getCorrectionId()+"'";
		}
		
		return whereCond;
	}
	
	@SuppressWarnings("deprecation")
	@Override
	public boolean purcahseQuoteConfirmation(String voyage) {
		int count=jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.CHECK_PURCHASEQUOTE_CONFIRMATION,new Object[]{voyage});
		return count > 0 ? true : false;
	}

	@SuppressWarnings("deprecation")
	@Override
	public Boolean checkFirtLgAppr(String ladgIds) {
		Boolean checkFirtLgAppr = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.CHK_FRST_LEG_APPR, Boolean.class, ladgIds );
		return checkFirtLgAppr;
	}
	
	@Override
	public String getFirtLgAppr(String ladgIds) {
		String getFirtLgAppr = "";
		try{
			getFirtLgAppr = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.GET_FRST_LEG_NON_APPR, String.class, ladgIds );
		}catch(Exception e){
			e.printStackTrace();
		}
		return getFirtLgAppr;
	}
	
	@SuppressWarnings("deprecation")
	@Override
	public boolean checkPurchaseQuotaionExist(String loadingId,int id) {
		//String sql=id == 0 ? LoadingSummaryQueryUtil.CHECK_PURCHASEQUOTE_WSHIPMENT : LoadingSummaryQueryUtil.CHECK_PURCHASEQUOTE_WOSHIPMENT; 
		String sql=LoadingSummaryQueryUtil.CHECK_PURCHASEQUOTE_NOSHIPMENT;
		int count=jdbcTemplate.queryForInt(sql,new Object[]{loadingId});
		return count > 0 ? true : false;
	}

	@Override
	public List<LoadingSummarySlotNtApBean> setSlotWiseNtApprovedDtl(String voyage, String pol, String polSeq,String pod,String podSeq, String slot, String stack) {

		List<LoadingSummarySlotNtApBean> alistSummarySlotDtls=null;
		String viewQuery = "";
		String whereCond = "";
		LoadingSummaryBean objLoadingSummaryBean = null;
		try {

				whereCond = "voyage_id = '" + voyage + "' and pol = '" + pol + "' and trim(PORT_SEQUENCE) = '" + polSeq + "'";

				if (!("").equals(pod)) {
					whereCond = whereCond + " and pod ='" + pod + "' and trim(POD_SEQ) = '" + podSeq + "'";
				}

				if (!("").equals(slot)) {
					whereCond = whereCond + " and SLOT_CODE ='" + slot + "'";
				}

				if (!("").equals(stack)) {
					whereCond = whereCond + " and STACK_TYPE ='" + stack + "'";
				}

			//Slot Header List
			ArrayList<LoadingSummaryBean> slotheaderList = new ArrayList<>();
			viewQuery = "select distinct SLOT_CODE, get_company(SLOT_CODE) as slot_name  from LOADING_SUMMARY   where " + whereCond
					+ " order by slot_name";
			List<Map<String, Object>> rowsToIterate = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate) {
					objLoadingSummaryBean = new LoadingSummaryBean();
					objLoadingSummaryBean.setSlotId(String.valueOf(rows.get("SLOT_CODE")));
					objLoadingSummaryBean.setSlotName(String.valueOf(rows.get("slot_name").toString()));
					objLoadingSummaryBean.setColumn20("20'S");
					objLoadingSummaryBean.setColumn40("40'S");
					objLoadingSummaryBean.setColumntotal("Total Teus");
					objLoadingSummaryBean.setColumnWeight("weight");
					slotheaderList.add(objLoadingSummaryBean);
				}
			}

			ArrayList<LoadingSummarySlotNtApBean> slotWithportfinalTotLoadingSummary = new ArrayList<>();
			viewQuery = "select pol,PORT_SEQUENCE,pod,sum(total20) as finaltotal20,sum(total40) as finaltotal40,sum(weight) as finalweight,sum(totaltues) as finaltotal from (select pol,PORT_SEQUENCE,pod, SLOT_CODE,sum(total20) AS total20 ,sum(total40) as total40,sum(TOTAL_WEIGHT) as weight ,sum(NO_OF_TEUS) as totaltues from (select pol,PORT_SEQUENCE,pod, SLOT_CODE, (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0)) as total20,(COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0)) as total40,TOTAL_WEIGHT,NO_OF_TEUS from LOADING_SUMMARY where "
					+ whereCond + " )temp  group by SLOT_CODE,PORT_SEQUENCE,pol,pod) temp group by pol,PORT_SEQUENCE,pod order by pod";
			List<Map<String, Object>> rowsToIterate1 = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate1.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate1) {
					LoadingSummarySlotNtApBean objLoadingSummarySlotBean = new LoadingSummarySlotNtApBean();
					objLoadingSummarySlotBean.setPol(rows.get("pol").toString());
					objLoadingSummarySlotBean.setPod(rows.get("pod").toString());
					objLoadingSummarySlotBean.setPolSeq(String.valueOf(rows.get("PORT_SEQUENCE")).trim());
					objLoadingSummarySlotBean.setFinaltotal20(Integer.parseInt(String.valueOf(rows.get("finaltotal20"))));
					objLoadingSummarySlotBean.setFinaltota40(Integer.parseInt(String.valueOf(rows.get("finaltotal40"))));
					objLoadingSummarySlotBean.setFinaltotalweight(Double.parseDouble(String.valueOf(rows.get("finalweight"))));
					objLoadingSummarySlotBean.setFinaltotaltues(Integer.parseInt(String.valueOf(rows.get("finaltotal"))));
					slotWithportfinalTotLoadingSummary.add(objLoadingSummarySlotBean);
				}
			}
			
			ArrayList<LoadingSummarySlotNtApBean> slotTotalLoadingSummary = new ArrayList<>();
			viewQuery = "select pol,PORT_SEQUENCE,pod, SLOT_CODE, get_company(SLOT_CODE) as slot_name,sum(total20) AS total20 ,sum(total40) as total40,sum(TOTAL_WEIGHT) as weight ,sum(NO_OF_TEUS) as totaltues from (select pol,pod,PORT_SEQUENCE, SLOT_CODE, (COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) ) as total20,(COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) ) as total40,TOTAL_WEIGHT,NO_OF_TEUS from LOADING_SUMMARY where "
					+ whereCond + ")temp group by SLOT_CODE,pol,PORT_SEQUENCE,pod order by pod";
			List<Map<String, Object>> rowsToIterate2 = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate2.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate2) {
					LoadingSummarySlotNtApBean objLoadingSummarySlotBean = new LoadingSummarySlotNtApBean();
					objLoadingSummarySlotBean.setSlotid(rows.get("SLOT_CODE").toString());
					objLoadingSummarySlotBean.setSlotName(rows.get("slot_name").toString());
					objLoadingSummarySlotBean.setPol(rows.get("pol").toString());
					objLoadingSummarySlotBean.setPod(rows.get("pod").toString());
					objLoadingSummarySlotBean.setPolSeq(String.valueOf(rows.get("PORT_SEQUENCE")).trim());
					objLoadingSummarySlotBean.setTotal20(Integer.parseInt(String.valueOf(rows.get("total20"))));
					objLoadingSummarySlotBean.setTota40(Integer.parseInt(String.valueOf(rows.get("total40"))));
					objLoadingSummarySlotBean.setTotalweight(Double.parseDouble(String.valueOf(rows.get("weight"))));
					objLoadingSummarySlotBean.setTotaltues(Integer.parseInt(String.valueOf(rows.get("totaltues"))));
					slotTotalLoadingSummary.add(objLoadingSummarySlotBean);
				}
			}
			
			
			alistSummarySlotDtls =new ArrayList<>();
			LoadingSummarySlotNtApBean objSummarySlotBean =null;
			for(LoadingSummarySlotNtApBean objFinalTotalTeus: slotWithportfinalTotLoadingSummary ){
				objSummarySlotBean =new LoadingSummarySlotNtApBean();
				
				List<LoadingSummarySlotNtApBean> alSlotResult =new ArrayList<>();
				objSummarySlotBean.setPol(objFinalTotalTeus.getPol());
				objSummarySlotBean.setPod(objFinalTotalTeus.getPod());
				objSummarySlotBean.setPolSeq(objFinalTotalTeus.getPolSeq());
				
				for(LoadingSummaryBean objSlotHdrDtlBean:slotheaderList ){
					LoadingSummarySlotNtApBean obsLotjBean=filterSlotList(slotTotalLoadingSummary,objSlotHdrDtlBean.getSlotId(),objSlotHdrDtlBean.getSlotName(),objFinalTotalTeus.getPol(),
							objFinalTotalTeus.getPod(),objFinalTotalTeus.getPolSeq());
					if(obsLotjBean == null){
						obsLotjBean =new LoadingSummarySlotNtApBean();
						obsLotjBean.setSlotid(objSlotHdrDtlBean.getSlotId());
						obsLotjBean.setSlotName(objSlotHdrDtlBean.getSlotName());
						obsLotjBean.setPol(objFinalTotalTeus.getPol());
						obsLotjBean.setPod(objFinalTotalTeus.getPod());
						obsLotjBean.setPolSeq(objFinalTotalTeus.getPolSeq());
						obsLotjBean.setTotal20(0);
						obsLotjBean.setTota40(0);
						obsLotjBean.setTotalweight(0);
						obsLotjBean.setTotaltues(0);
						obsLotjBean.setTotalSlotLoss(0);
						}
					alSlotResult.add(obsLotjBean);	
					}
				objSummarySlotBean.setPolWiseSlotlistDetails(alSlotResult);
				objSummarySlotBean.setFinaltotal20(objFinalTotalTeus.getFinaltotal20());
				objSummarySlotBean.setFinaltota40(objFinalTotalTeus.getFinaltota40());
				objSummarySlotBean.setFinaltotaltues(objFinalTotalTeus.getFinaltotaltues());
				objSummarySlotBean.setFinaltotalweight(objFinalTotalTeus.getFinaltotalweight());
				objSummarySlotBean.setFinalTotalSlotLoss(objFinalTotalTeus.getFinalTotalSlotLoss());
				alistSummarySlotDtls.add(objSummarySlotBean);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alistSummarySlotDtls;
	}
	
	private LoadingSummarySlotNtApBean filterSlotList(List<LoadingSummarySlotNtApBean> slotTotalLoadingSummary,String SlotCode,String SlotName, String pol,String pod,String polSeq) {
		LoadingSummarySlotNtApBean objSetZeroValues=null;
		for (LoadingSummarySlotNtApBean objBean : slotTotalLoadingSummary) {
			if (pol.equalsIgnoreCase(objBean.getPol()) && pod.equalsIgnoreCase(objBean.getPod()) && 
					polSeq.equalsIgnoreCase(objBean.getPolSeq().trim()) && 	SlotCode.equalsIgnoreCase(objBean.getSlotid())) {
				objSetZeroValues =new LoadingSummarySlotNtApBean();
				objSetZeroValues.setSlotid(objBean.getSlotid());
				objSetZeroValues.setSlotName(objBean.getSlotName());
				objSetZeroValues.setPol(objBean.getPol());
				objSetZeroValues.setPod(objBean.getPod());
				objSetZeroValues.setPolSeq(objBean.getPolSeq());
				objSetZeroValues.setTotal20(objBean.getTotal20());
				objSetZeroValues.setTota40(objBean.getTota40());
				objSetZeroValues.setTotalweight(objBean.getTotalweight());
				objSetZeroValues.setTotaltues(objBean.getTotaltues());
				objSetZeroValues.setTotalSlotLoss(objBean.getTotalSlotLoss());
				break;
			}
		}
		return objSetZeroValues;
	}

	@Override
	public List<LoadingSummarySlotBean> setSlotWiseNtApprovedDtlFinal(String voyage, String pol, String polSeq, String pod, String podSeq, String slot, String stack) {
		List<LoadingSummarySlotBean> alistSummarySlotDtls=null;
		String viewQuery = "";
		String whereCond = "";
		try{
			whereCond = "voyage_id = '" + voyage + "' and pol = '" + pol + "' and trim(PORT_SEQUENCE) = '" + polSeq + "'";

			if (!("").equals(pod)) {
				whereCond = whereCond + " and pod ='" + pod + "' and trim(POD_SEQ) = '" + podSeq + "'";
			}

			if (!("").equals(slot)) {
				whereCond = whereCond + " and SLOT_CODE ='" + slot + "'";
			}

			if (!("").equals(stack)) {
				whereCond = whereCond + " and STACK_TYPE ='" + stack + "'";
			}
			
			viewQuery ="select pol,PORT_SEQUENCE, SLOT_CODE, get_company(SLOT_CODE) as slot_name,sum(total20) AS total20 ,sum(total40) as tota40,sum(TOTAL_WEIGHT) as totalweight ,"
					+" sum(NO_OF_TEUS) as totaltues from (select pol,PORT_SEQUENCE, SLOT_CODE, "
					+"	(COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) ) " 
					+"	as total20, "
					+" (COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + " 
					+" COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) ) as total40,TOTAL_WEIGHT,NO_OF_TEUS from "
					+" LOADING_SUMMARY where " + whereCond + ") temp group by SLOT_CODE,pol,PORT_SEQUENCE order by slot_name";
			alistSummarySlotDtls = jdbcTemplate.query(viewQuery, new BeanPropertyRowMapper<>(LoadingSummarySlotBean.class) );
			
			viewQuery= "select pol,PORT_SEQUENCE,sum(COALESCE(M20, 0) + COALESCE(D20, 0) + COALESCE(R20,0) + COALESCE(OOG20,0) + COALESCE(RI20,0) + COALESCE(FLEXI_20,0) + COALESCE(IMCO_20,0) ) " 
					+"	as total20, "
					+" sum(COALESCE(M40, 0)+  COALESCE(M45, 0) + COALESCE(D40, 0) + COALESCE(D45, 0) + COALESCE(R40,0) + COALESCE(OOG40,0) + COALESCE(RI40,0) + " 
					+" COALESCE(FLEXI_40,0) + COALESCE(IMCO_40,0) ) as total40,sum(TOTAL_WEIGHT) as weight,sum(NO_OF_TEUS) as totaltues from "
					+" LOADING_SUMMARY where " + whereCond + " group by pol,PORT_SEQUENCE ";
			List<Map<String, Object>> rowsToIterate2 = jdbcTemplate.queryForList(viewQuery);
			if (rowsToIterate2.size() > 0) {
				for (Map<String, Object> rows : rowsToIterate2) {
					LoadingSummarySlotBean objLoadingSummarySlotBean = new LoadingSummarySlotBean();
					objLoadingSummarySlotBean.setPol(rows.get("pol").toString());
					objLoadingSummarySlotBean.setPolSeq(String.valueOf(rows.get("PORT_SEQUENCE")).trim());
					objLoadingSummarySlotBean.setTotal20(Integer.parseInt(String.valueOf(rows.get("total20"))));
					objLoadingSummarySlotBean.setTota40(Integer.parseInt(String.valueOf(rows.get("total40"))));
					objLoadingSummarySlotBean.setTotalweight(Double.parseDouble(String.valueOf(rows.get("weight"))));
					objLoadingSummarySlotBean.setTotaltues(Integer.parseInt(String.valueOf(rows.get("totaltues"))));
					alistSummarySlotDtls.add(objLoadingSummarySlotBean);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alistSummarySlotDtls;
	}

	@Override
	public boolean checkPurchaseQuotaionExistOrNot(String voyage, String pol, String pod) {
		try {
			String query = "with t as (  select distinct  sector_id sector, vendor_code,mlo,pol,pod,LO.VOYAGE_ID,SAILING_DT from loading_summary lo "
					+ "INNER JOIN voyage voy on lo.voyage_id=voy.voyage_id  "
					+ "INNER JOIN vendor_master vm on voy.vessel_optr=vm.vendor_short_name "
					+ "where lo.VOYAGE_ID ='"
					+ voyage
					+ "' AND trim(lo.PORT_SEQUENCE) ||'-'||lo.pol IN ('"
					+ pol
					+ "') AND  trim(lo.POD_SEQ) ||'-'||lo.POD IN ('"
					+ pod
					+ "') "
					+ " and lo.Loading_id not in (select loading_id from loading_summary s,VOYAGE where S.VOYAGE_ID = VOYAGE.VOYAGE_ID  and SECTOR_ID='IWCS' and mlo='C00318') "
					+ " 	) "
					+ " select count(*) from purchase_quotation pq "
					+ "inner join purchase_quotation_port_pair pqd on pq.QUOTATION_NO =pqd.QUOTATION_NO  "
					+ "inner join t on t.vendor_code=vendor_id and get_port_iso(t.pol)=get_port_iso(pqd.pol) and get_port_iso(t.pod) = get_port_iso(pqd.pod)  "
					+ "where  case when t.sector='COASTAL' then  (  pqd.customer_id = t.mlo) else true end and SAILING_DT::date>=valid_from::date and case when valid_till is null then true else "
					+ "SAILING_DT::date<=valid_till::date end ";

			query = "select   coalesce(nullif(sum (case when  (quotation_no is null or quotation_no='') then 0  else 1 end),null),0) from vw_pq_report_load_appr('" + voyage
					+ "') where trim(PORT_SEQUENCE) ||'-'||pol IN ('" + pol + "') and trim(POD_SEQ) ||'-'||POD IN ('" + pod + "')";

			// +
			// "or  SAILING_DT::date between valid_from::date and valid_till::date ";

			// +" select count(*) from purchase_quotation pq inner join purchase_quotation_port_pair pqd on pq.QUOTATION_NO =pqd.QUOTATION_NO "
			// +" where (vendor_id,get_port_iso(pol),get_port_iso(pod) ) in (select vendor_code,get_port_iso(pol),get_port_iso(pod) from t) "
			// +" and  (select SAILING_DT::date from t) between valid_from::date and valid_till::date ";
			Integer count = jdbcTemplate.queryForInt(query);
			return count != null && count > 0 ? true : false;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public Map checkPurchaseQuotaionExistOrNotNew(String voyage, String pol, String pod) {
		String pq = "";
		List<Map<String, Object>> rows = new ArrayList<>();
		Map pqMap = new HashMap<>();
		try {

//			pq = jdbcTemplate.queryForObject("select  string_agg(distinct quotation_no,',') as pquotationNo from vw_pq_report_load_appr('" + voyage
//					+ "') where trim(PORT_SEQUENCE) ||'-'||pol IN ('" + pol + "') and trim(POD_SEQ) ||'-'||POD IN ('" + pod + "')  ", new Object[] { },String.class);
			rows = jdbcTemplate.queryForList("select  pqloadingid,quotation_no  from vw_pq_report_load_appr('" + voyage
					+ "') where trim(PORT_SEQUENCE) ||'-'||pol IN ('" + pol + "') and trim(POD_SEQ) ||'-'||POD IN ('" + pod + "')  " );
			for (Map<String, Object> row : rows) {
				if(!CommonExcelUtils.isEmpty(row.get("quotation_no").toString()) ){
					pqMap.put(row.get("pqloadingid").toString(), row.get("quotation_no").toString());
				}else{
					pqMap = new HashMap<>();
					break;
				}
			}
			
			return pqMap;
		} catch (Exception e) {
			e.printStackTrace();
			return pqMap;
		}
	}
	@Override
	public String getVoyaageCompanyCode(String voyage) {
		String voyageCompanyCode = "";
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getVoyaageCompanyCode, new Object[] { voyage });
			if (rows.size() != 0) {
				for (Map<String, Object> row : rows) {
					voyageCompanyCode = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("company_wise")));
				}

			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return voyageCompanyCode;
	}
	
	private String getContainerDescription(LoadingSummaryCorrectionBean listIteratornext) {
		String containerDescription = "";
		try {
			if (CommonExcelUtils.convertStringToInt(listIteratornext.getM20()) != 0) {
				String m20 = " M20 " + "X " + CommonExcelUtils.convertStringToInt(listIteratornext.getM20()) + " 20 MTY";
				containerDescription = containerDescription + m20;
			}
			if (CommonExcelUtils.convertStringToInt(listIteratornext.getM40()) != 0) {
				String m40 = " M40 " + "X " + CommonExcelUtils.convertStringToInt(listIteratornext.getM40()) + " 40 MTY";
				containerDescription = containerDescription + m40;
			}
			if (CommonExcelUtils.convertStringToInt(listIteratornext.getM45()) != 0) {
				String m45 = " M45 " + "X " + CommonExcelUtils.convertStringToInt(listIteratornext.getM45()) + " 45 MTY";
				containerDescription = containerDescription + m45;
			}

			if (CommonExcelUtils.convertStringToInt(listIteratornext.getD20()) != 0) {
				String d20 = " D20 " + "X " + CommonExcelUtils.convertStringToInt(listIteratornext.getD20()) + " 20 FT FCL DRY";
				containerDescription = containerDescription + d20;

			}
			if (CommonExcelUtils.convertStringToInt(listIteratornext.getD40()) != 0) {
				String d40 = " D40 " + "X " + CommonExcelUtils.convertStringToInt(listIteratornext.getD40()) + " 40 FT FCL DRY";
				containerDescription = containerDescription + d40;
			}
			if (CommonExcelUtils.convertStringToInt(listIteratornext.getD45()) != 0) {
				String d45 = " D45 " + "X " + CommonExcelUtils.convertStringToInt(listIteratornext.getD45()) + " 45 FT FCL DRY";
				containerDescription = containerDescription + d45;
			}

			if (CommonExcelUtils.convertStringToInt(listIteratornext.getR20()) != 0) {
				String r20 = " R20 " + "X " + CommonExcelUtils.convertStringToInt(listIteratornext.getR20()) + " 20 REEFER FCL";
				containerDescription = containerDescription + r20;
			}
			if (CommonExcelUtils.convertStringToInt(listIteratornext.getR40()) != 0) {
				String r40 = " R40 " + "X " + CommonExcelUtils.convertStringToInt(listIteratornext.getR40()) + " 40 REEFER FCL";
				containerDescription = containerDescription + r40;
			}

			if (CommonExcelUtils.convertStringToInt(listIteratornext.getrI20()) != 0) {
				String ri20 = " RI20 " + "X " + CommonExcelUtils.convertStringToInt(listIteratornext.getrI20()) + " RI20";
				containerDescription = containerDescription + ri20;
			}
			if (CommonExcelUtils.convertStringToInt(listIteratornext.getrI40()) != 0) {
				String ri40 = " RI40 " + "X " + CommonExcelUtils.convertStringToInt(listIteratornext.getrI40()) + " ReeferIMCO";
				containerDescription = containerDescription + ri40;
			}

			if (CommonExcelUtils.convertStringToInt(listIteratornext.getOOG20()) != 0) {
				String oog20 = " OOG20 " + "X " + CommonExcelUtils.convertStringToInt(listIteratornext.getOOG20()) + " OOG 20";
				containerDescription = containerDescription + oog20;
			}
			if (CommonExcelUtils.convertStringToInt(listIteratornext.getOOG40()) != 0) {
				String oog40 = " OOG40 " + "X" + CommonExcelUtils.convertStringToInt(listIteratornext.getOOG40()) + " OOG 40";
				containerDescription = containerDescription + oog40;
			}
			
			if (CommonExcelUtils.convertStringToInt(listIteratornext.getFlexi20()) != 0) {
				String flexi20 = " FLEXI 20 " + "X " + CommonExcelUtils.convertStringToInt(listIteratornext.getFlexi20()) + " FLEXI 20";
				containerDescription = containerDescription + flexi20;
			}
			if (CommonExcelUtils.convertStringToInt(listIteratornext.getFlexi40()) != 0) {
				String flexi40 = " FLEXI 40 " + "X" + CommonExcelUtils.convertStringToInt(listIteratornext.getFlexi40()) + " FLEXI 40";
				containerDescription = containerDescription + flexi40;
			}
			
			if (CommonExcelUtils.convertStringToInt(listIteratornext.getIm20()) != 0) {
				String im20 = " IMCO 20 " + "X " + CommonExcelUtils.convertStringToInt(listIteratornext.getIm20()) + " IMCO 20";
				containerDescription = containerDescription + im20;
			}
			if (CommonExcelUtils.convertStringToInt(listIteratornext.getIm40()) != 0) {
				String im40 = " IMCO 40 " + "X" + CommonExcelUtils.convertStringToInt(listIteratornext.getIm40()) + " IMCO 40";
				containerDescription = containerDescription + im40;
			}

		} catch (Exception ae) {
			ae.printStackTrace();
		}
		return containerDescription;

	}
	@SuppressWarnings("deprecation")
	@Override
	public boolean addLoadingSummaryByCorrectionApprove(LoadingSummaryCorrectionBean objmodifyLoadingSummaryBean, String userId) {
		boolean isInsert=false;
		try {
			if(!CommonExcelUtils.checkEmptyString(objmodifyLoadingSummaryBean.getCorrectionInv()).equals("")){
				///if invoice no. exists
				jdbcTemplate.update(LoadingSummaryQueryUtil.sdeleteInvoicedSlotMessageContainer,new Object[] {  objmodifyLoadingSummaryBean.getCorrectionInv()});
				isInsert=insertintoBookingTsLoading(objmodifyLoadingSummaryBean,userId,"I");
			}else if(CommonExcelUtils.checkEmptyString(objmodifyLoadingSummaryBean.getCorrectionInv()).equals("")){
				///if invoice no. not exists
				if(!CommonExcelUtils.checkEmptyString(objmodifyLoadingSummaryBean.getLoadingId()).equals("")){
					isInsert=insertintoBookingTsLoading(objmodifyLoadingSummaryBean,userId,"U");	
				}else{
					isInsert=insertintoBookingTsLoading(objmodifyLoadingSummaryBean,userId,"I");
				}
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return isInsert;
	}
	
	@SuppressWarnings("deprecation")
	@Transactional
	private boolean insertintoBookingTsLoading(LoadingSummaryCorrectionBean objmodifyLoadingSummaryBean,String userId,String method) {
		String loadingid = "",bookingDetailId="";
		boolean isInsert =false;
		int polSequence = 0, podSequence = 0,value = 0;;
		String pol = "", pod = "", fpod = "",shipper=null,flag="0";
		String bookingRequestNo=null;
		boolean isTrans=false;
		CommonUtilityBean objCommonUtilityBean = new CommonUtilityBean();
		try{
		String sailingDate = objmodifyLoadingSummaryBean.getSailingDate();
		String voyageId = objmodifyLoadingSummaryBean.getVoyage();
		String vessel=getVessel(voyageId);
		try {
			objCommonUtilityBean = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.GET_VESSEL_SERVICE, new Object[] { voyageId, voyageId },
					new BeanPropertyRowMapper<>(CommonUtilityBean.class));
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		String pollist[] = objmodifyLoadingSummaryBean.getPol().split("-");
		polSequence = Integer.parseInt(pollist[0]);
		pol = pollist[1];
		String podlist[] = objmodifyLoadingSummaryBean.getPod().split("-");
		podSequence = Integer.parseInt(podlist[0]);
		pod = podlist[1];
		fpod = objmodifyLoadingSummaryBean.getFpod();
		String mlo = objmodifyLoadingSummaryBean.getMlo();
		String slotCode = objmodifyLoadingSummaryBean.getSlotId();
		String subSlot = objmodifyLoadingSummaryBean.getSubSlotId();
		
		int m20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getM20());
		int m40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getM40());
		int m45 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getM45());
		int d20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getD20());
		int d40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getD40());
		int d45 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getD45());
		int r20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getR20());
		int r40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getR40());
		int oog20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getOOG20());
		int oog40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getOOG40());
		int ri20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getrI20());
		int ri40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getrI40());
		int mh40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getmH40());
		int dh40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getDH40());
		int rh40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getrH40());
		int di20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getdI20());
		int di40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getdI40());
		int di45 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getdI45());
		int mi20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getmI20());
		int mi40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getmI40());
		int odo20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getOdo20());
		int odo40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getOdo40());
		int oogi20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getOogi20());
		int oogi40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getOogi40());
		int flexi20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getFlexi20());
		int flexi40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getFlexi40());
		double weight = objmodifyLoadingSummaryBean.getWeight();
		int oogsl = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getOogslotLoss());
		int im20 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getIm20());
		int im40 = CommonExcelUtils.convertStringToInt(objmodifyLoadingSummaryBean.getIm40());
		
		String oldldRmks = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.GET_LDING_RMKS, new Object[] { objmodifyLoadingSummaryBean.getCorrectionId() }, String.class);
		String oldCaNo = "";
		if(oldldRmks!=null) {
			int i = oldldRmks.indexOf("-CA");
			while(i >= 0) {
				oldCaNo= oldCaNo+ "-"+(oldldRmks.substring(i, i+10));
			    i = oldldRmks.indexOf("-CA", i+1);
			}
		}
		
		String remarks = objmodifyLoadingSummaryBean.getCorrectionremarks() +"-"+objmodifyLoadingSummaryBean.getCorrectionReason()+"-"+oldCaNo+"-"+ objmodifyLoadingSummaryBean.getCorrectionId();
		String wo = CommonExcelUtils.returnEmptyNull(objmodifyLoadingSummaryBean.getWoNumber());
		String stack = CommonExcelUtils.returnEmptyNull(objmodifyLoadingSummaryBean.getStack())!=null ? CommonExcelUtils.returnEmptyNull(objmodifyLoadingSummaryBean.getStack()).trim().toUpperCase():CommonExcelUtils.returnEmptyNull(objmodifyLoadingSummaryBean.getStack());
		String invoiceTo = CommonExcelUtils.returnEmptyNull(objmodifyLoadingSummaryBean.getInvoiceTo());
		String shipment = CommonExcelUtils.returnEmptyNull(objmodifyLoadingSummaryBean.getShipment());
//		String special = "Correction Adv.";
		String special = CommonExcelUtils.returnEmptyNull(objmodifyLoadingSummaryBean.getSpecial());
		String bilTerms=CommonExcelUtils.returnEmptyNull(objmodifyLoadingSummaryBean.getBillingTerms());
		shipper = "BA1000".equalsIgnoreCase(slotCode.trim()) ? mlo : slotCode;
		flag = (!pod.equalsIgnoreCase(objmodifyLoadingSummaryBean.getFpod()) || CommonExcelUtils.checkEmptyString(shipment).toLowerCase().contains("cy")) ? "1" : "0";
		String mloName = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.get_MLO_Name, new Object[] { mlo }, String.class);
		String goodsdescription=getContainerDescription(objmodifyLoadingSummaryBean);
		
		
		if ((!pod.equalsIgnoreCase(objmodifyLoadingSummaryBean.getFpod()) || CommonExcelUtils.checkEmptyString(shipment).toLowerCase().contains("cy"))) {
			flag = "1";
			isTrans =true;
		}else{
			flag = "0";
		}
		int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + im20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + im40) * 2));
		int totMoves = m20 + m40  + m45 + d20 + d40 + d45 + r20 + r40 + oog20 +oog40 + ri20 + ri40 + flexi20 +flexi40 + im20 + im40;

		if(method.equals("I")){
			System.out.println("Updating values for Non Invoiced Loading Start - Method(I)");
		bookingDetailId= jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_BOOKING_DETAIL_ROWID,new Object[]{pol, pod},String.class);
		Map<String, Object> rows = jdbcTemplate.queryForMap(TdrConvertQueryUtil.BOOKING_HEADER,new Object[] { vessel, voyageId });
		bookingRequestNo = String.valueOf(rows.get("BOOK_REQ_ID"));

		Object[] bookingParamsDtl = new Object[] { bookingDetailId, bookingRequestNo, mlo, pol, pod, fpod, slotCode, subSlot, m20, m40, m45, d20,d40, d45, r20, r40, oog20, oog40, ri20,ri40, 
				mh40, dh40, rh40, di20, di40, di45, mi20, mi40, odo20, odo40,oogi20, oogi40, flexi20, flexi40,
				totTues, weight, oogsl, remarks, wo, im20, im40, stack,  invoiceTo, shipment, "Y",userId, flag, shipper, userId,
				polSequence, podSequence,special,bilTerms,"CA" };
		jdbcTemplate.update(LoadingSummaryQueryUtil.INSERT_BOOKING, bookingParamsDtl);
		
		if(isTrans){
			String transhipmentDetailId =  jdbcTemplate.queryForObject(TranshipmentBookingQueryUtil.GETTRANSHIPMENTDETAILID,String.class);
			String transbsbookingDetailId = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_TRANSHIPMENT_DTL_ID,String.class);
			String transhipmentRequestNo = getTransReqIdorInsert(objCommonUtilityBean.getVesselCode(),voyageId,objCommonUtilityBean.getSectorCode(), userId);
			Object[] tsParamsDtl = new Object[] { transbsbookingDetailId, transhipmentDetailId, transhipmentRequestNo, mlo, pol, polSequence,
					pod, "", "", "", fpod, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20,
					di40, di45, mi20, mi40, odo20, odo40,oogi20, oogi40, flexi20, flexi40, totTues, weight, oogsl, remarks, wo, im20, im40, stack, null,
					invoiceTo, shipment, "P", shipper, "1", "1", "I", podSequence, "nosplit", userId, 1, 0, 6, 6, 6, slotCode,
					bookingDetailId, special,bilTerms, 1, null, subSlot, null };
		jdbcTemplate.update(TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_DETAIL, tsParamsDtl);
		}
		
		loadingid = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getAutoGenerateLoadingId, String.class);
		Object[] loadingParamsDtl = new Object[] { loadingid, bookingDetailId, voyageId, CommonUtil.stringToSqlDateTimestamp(sailingDate,CommonUtil.DISPLAY_DATE_TIME_FORMAT_HH), mlo, pol, polSequence, pod, podSequence, fpod, m20, m40,
				m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40,di45, mi20, mi40,odo20,odo40,oogi20,oogi40, flexi20, flexi40, totTues,
				weight, oogsl, remarks, wo, im20, im40, stack, invoiceTo, shipment, shipper, "B", slotCode, userId,
				flag, subSlot, special,"CA",userId,bilTerms,totMoves};
		jdbcTemplate.update(LoadingSummaryQueryUtil.SInsertCorrectionLoadingSummary, loadingParamsDtl);
		
		String blNo = getBlNo(pol,pod);
		Object[] blParamsDtl = new Object[] { blNo, loadingid, mlo, shipper, mloName, voyageId, pol, pod, null, fpod, null, null,
				mloName, totTues, goodsdescription, weight, voyageId, userId, vessel,null };
		
		jdbcTemplate.update(LoadingSummaryQueryUtil.sGenerateBill, blParamsDtl);
		if(pol.matches("PSA")){
			jdbcTemplate.update(LoadingSummaryQueryUtil.Ctrl_dtl_insert,new Object[] { voyageId,mlo, pol,polSequence,pod });
		
			jdbcTemplate.update(LoadingSummaryQueryUtil.OUTBOUND_TANS_DTL_INSERT,new Object[] { vessel,voyageId,userId, voyageId,polSequence,pod });
	
			jdbcTemplate.update(LoadingSummaryQueryUtil.Ctrl_dtl_CA_UPDATE,new Object[] { objmodifyLoadingSummaryBean.getCorrectionId(),voyageId,mlo, pol,polSequence,pod });
		}
		isInsert=true;
		System.out.println("Updating values for Non Invoiced Loading End - Method(I)");
		}else if(method.equals("U")){
			System.out.println("Updating values for Non Invoiced Loading Start - Method(U) - Loading ID - "+objmodifyLoadingSummaryBean.getLoadingId());
			loadingid =objmodifyLoadingSummaryBean.getLoadingId();
			
			Object[] loadingParamsDtl = new Object[] { mlo,slotCode, subSlot,pol,polSequence,pod,podSequence,fpod, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40,
					di20, di40,di45, mi20, mi40,odo20,odo40,oogi20,oogi40, flexi20, flexi40, totTues, weight, oogsl, remarks, im20, im40, userId, special,shipment,shipper,totMoves,flag,bilTerms,stack,wo,invoiceTo, loadingid };
			value=jdbcTemplate.update(LoadingSummaryQueryUtil.sUpdateLoadingSummaryCA, loadingParamsDtl);
			
			boolean billExist1 = modifyStatusadmin1(loadingid);
			if (billExist1) {
				Object[] paramsDtl1 = new Object[] { mlo,pol,pod,fpod,mloName,mloName,weight, totTues, goodsdescription, userId,loadingid };
				value=jdbcTemplate.update(LoadingSummaryQueryUtil.sUpateBlRemarksLoadingCA,paramsDtl1);
			}
			bookingDetailId = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.GET_BOOK_DTL_ID,new Object[]{ loadingid},String.class);
			
			Object[] paramsDtl = new Object[] { mlo, pol, pod, slotCode, subSlot, fpod, m20, m40, m45, d20, d40, d45, r20, r40, oog20,
					oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, di45, mi20, mi40, odo20, odo40,oogi20, oogi40, flexi20, flexi40, totTues, weight, oogsl, remarks,
					wo, im20, im40, stack, invoiceTo, shipment, shipper, polSequence, podSequence, special, userId, flag,
					bilTerms, bookingDetailId };
			value=jdbcTemplate.update(LoadingSummaryQueryUtil.UPDATE_BOOKING_REQUEST_DETAIL, paramsDtl);
			
			int total = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.GET_TRANSHIPMENT_COUNT, new Object[] { bookingDetailId }, Integer.class);
			if(!isTrans && total > 0){
				value=jdbcTemplate.update(BookingRequestQueryUtil.DELETE_TRANSHIPMENT_REQUEST_DETAIL,	new Object[] { bookingDetailId });
			} else if ( isTrans && total > 0) {
				Object[] paramsRequestDtl = new Object[] { mlo, pol, polSequence, podSequence, pod, slotCode, fpod, m20, m40, m45, d20, d40,
						d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40,di45, mi20, mi40, odo20, odo40, oogi20, oogi40, flexi20, flexi40,
						totTues, weight, oogsl, remarks, wo, im20, im40, stack, null, invoiceTo, shipment, shipper,
						special,bilTerms, 1,subSlot,0, bookingDetailId };
				value=jdbcTemplate.update(LoadingSummaryQueryUtil.UPDATE_TRANSHIPMENT_REQUEST_DTL, paramsRequestDtl);
			} else if (isTrans) {
				String transhipmentDetailId =  jdbcTemplate.queryForObject(TranshipmentBookingQueryUtil.GETTRANSHIPMENTDETAILID,String.class);
				String transbsbookingDetailId = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_TRANSHIPMENT_DTL_ID,String.class);
				String transhipmentRequestNo = getTransReqIdorInsert(objCommonUtilityBean.getVesselCode(),voyageId,objCommonUtilityBean.getSectorCode(), userId);
				Object[] tsParamsDtl = new Object[] { transbsbookingDetailId, transhipmentDetailId, transhipmentRequestNo, mlo, pol, polSequence,
						pod, "", "", "", fpod, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20,
						di40, di45, mi20, mi40, odo20, odo40,oogi20, oogi40, flexi20, flexi40, totTues, weight, oogsl, remarks, wo, im20, im40, stack, null,
						invoiceTo, shipment, "P", shipper, "1", "1", "I", podSequence, "nosplit", userId, 1, 0, 6, 6, 6, slotCode,
						bookingDetailId, special,bilTerms, 1, null, subSlot, null };
				value=jdbcTemplate.update(TranshipmentBookingQueryUtil.INSERT_TRANSHIPMENT_BOOKING_DETAIL, tsParamsDtl);
			}
			isInsert=true;
			
			Boolean Tsflag = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.GET_TS_FLAG, new Object[] { loadingid }, Boolean.class);
			if(Tsflag==true){
			Connection connection = null;
			   connection = jdbcTemplate.getDataSource().getConnection();
			  // Loading no based
			   CallableStatement cs2 = connection.prepareCall("{call sp_reverse_JVT('"+loadingid+"','M001')}");
			   cs2.execute();
			   cs2.close();
			   
			   String voyageCompany = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.GET_VOYAGE_COMPANY, new Object[] { loadingid.trim() }, String.class);
			   CallableStatement cs3 = connection.prepareCall("{call sp_reverse_jvpr('" + loadingid.trim() + "','M001','" + voyageCompany.trim() + "')}");
			   cs3.execute();
			   cs3.close();
			   
			   // Mail : T/S THC - GBHU-057 - JCT
			   tsPortCostDao.approveJVTS(loadingid, objmodifyLoadingSummaryBean.getCorrectionId());
			   
			}
			System.out.println("Updating values for Non Invoiced Loading End - Method(U) - Loading ID - "+objmodifyLoadingSummaryBean.getLoadingId());
		}
		System.out.println("Updating values for CA Table Start - Approval - CA ID - "+objmodifyLoadingSummaryBean.getCorrectionId());
		//Update Correction Advice
		jdbcTemplate.update(LoadingSummaryQueryUtil.sUpdateCorrectionAdviceapprove,new Object[] { loadingid,objmodifyLoadingSummaryBean.getCorrectionremarks(), userId, objmodifyLoadingSummaryBean.getCorrectionCost(),objmodifyLoadingSummaryBean.getCostType(),
				 Integer.valueOf(objmodifyLoadingSummaryBean.getCorrectionReqDtlId()) });
		

		int count=jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.Check_Correction_Approvdetail_count,objmodifyLoadingSummaryBean.getCorrectionId());
			if(count == 0){
				String query = "UPDATE  correction_advise  SET STATUS='A' , Approved_by= '"+userId+"',approved_date =NOW() WHERE fc_advise_no IN ('" + objmodifyLoadingSummaryBean.getCorrectionId() + "')";
				jdbcTemplate.update(query);
			}
			
			/*String query ="select company_wise from voyage where voyage_id= '"+voyageId+"'"   ;
			  String companyCode = jdbcTemplate.queryForObject(query, String.class);
				if	("C0001".equalsIgnoreCase(companyCode)){
					agencyTariffDetailDAO.refreshData(voyageId,"YES");
					THCestimateEntriesPass(voyageId ,pol, String.valueOf(polSequence) );
					SlotCostEstimatePass(voyageId ,pol, String.valueOf(polSequence) );
				}
		*/
			System.out.println("Updating values for CA Table End - Approval - CA ID - "+objmodifyLoadingSummaryBean.getCorrectionId());
		}catch(Exception e){
			e.printStackTrace();
			isInsert=false;
		}
		return isInsert;
	}
	
	private void THCestimateEntriesPass(String sVoyage, String sPort, String sPortSeq) {
		  DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		String sCurrentdate = sdf.format(new Date());
		try{ 
			int CheckEstAmt= 0;
			 Double getEstAmt= 0.0;
			 Double currentThcAmt= 0.0;
			 String vessel="",sector="";
			 
		  List<Map<String, Object>>  estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountTHC, new Object[] {  sVoyage,sPort,sPortSeq  }); 
				for (Map row : estRows) {
					CheckEstAmt =  Integer.parseInt(String.valueOf(row.get("cnt"))) ;
				}
			
				if( CheckEstAmt > 0){
					 List<Map<String, Object>>  estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtTHC, new Object[] {   sVoyage,sPort,sPortSeq }); 
						for (Map row : estAmtRows) {
							   getEstAmt=   Double.parseDouble(String.valueOf(row.get("debit"))) ;
						}
							 List<Map<String, Object>>  getCurrentThcCost = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtCurrentTHC, new Object[] {   sVoyage,sPort,sPortSeq }); 
								for (Map row : getCurrentThcCost) {
									currentThcAmt=   Double.parseDouble(String.valueOf(row.get("cost"))) ;
								}
						String drAccountHead ="",crAccountHead="";
						if( currentThcAmt - getEstAmt > 0 || currentThcAmt - getEstAmt < 0) {
							
							if("IDJKT".equalsIgnoreCase(sPort)){
								drAccountHead = "50130027";
							}else if("BDCGP".equalsIgnoreCase(sPort)){
								drAccountHead = "50130020";
							}else if("QAHMD".equalsIgnoreCase(sPort)){
								drAccountHead = "50130012";
							}
							else{
								try{
							       drAccountHead = jdbcTemplate.queryForObject("select acct_head_code from account_head_master where acct_head_name like '%THC EXPENSES%"+sPort+"'", String.class);
						        }catch(Exception e){
						           drAccountHead = "50130013";
						        } 
							}
							crAccountHead = "20050004";
							
							 List<Map<String, Object>>  getvslSectorDet = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] {   sVoyage }); 
								for (Map row : getvslSectorDet) {
									vessel=   String.valueOf(row.get("vessel_id"))  ;
									sector=    String.valueOf(row.get("sector_id"))  ;
								}
							
							
						 int iJvDtlCount =0;
						 String journalNo= generateJournalNumber("C0001");
							String refernceNo = getRefernceNo("C0001", journalNo);
							
							   Date date = new Date();
						        System.out.println(sdf.format(date));
						        
							jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNo, sdf.format(date),
									"Estimate accounting- "+sVoyage, "M001", "C0001", refernceNo, null });
						
						iJvDtlCount++;
						jdbcTemplate.update(
								EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNo, drAccountHead, "USD", 1,
										currentThcAmt - getEstAmt, 0, "NET THC COST FOR -  "+sVoyage, null,
										sVoyage,
										vessel, sector, "5013",
										currentThcAmt - getEstAmt, 0, iJvDtlCount, 
										null, null, sPort, null, null, null, null, null,
										"C0001", null, null, null, sPortSeq, refernceNo,null,0,null });
						iJvDtlCount++;
						jdbcTemplate.update(
								EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
								new Object[] { journalNo, crAccountHead, "USD", 1, 0,
										currentThcAmt - getEstAmt, "NET THC COST FOR -  "+sVoyage, null,
										sVoyage,
										vessel, sector, "2005", 0,
										currentThcAmt - getEstAmt, iJvDtlCount, null, null, sPort,
										null, null, null, null, null,
										"C0001", null, null, null,sPortSeq, refernceNo,null,0,null });

						jdbcTemplate.update(
								EstimatesQueryUtil.updateEstimatesTHC,
								new Object[] { journalNo,sVoyage,sPort,sPortSeq });
						}
				}
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	private void SlotCostEstimatePass(String sVoyage, String sPort, String sPortSeq) {
		 DateFormat sdf = new SimpleDateFormat("dd-MM-yy");
		try{
			List<List<Map<String, Object>>> list=new ArrayList<>();
		List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.GET_FLS_PORT_PAIR, new Object[] { sVoyage,sPort,sPortSeq });
			
			for (Map<String, Object> row1 : rows1) {
				String pol =CommonUtil.returnEmptyForNull(String.valueOf(row1.get("pol")));
				String   pod=CommonUtil.returnEmptyForNull(String.valueOf(row1.get("pod")));	
				String   pol_seq=CommonUtil.returnEmptyForNull(String.valueOf(row1.get("port_sequence")));
				String   pod_seq=CommonUtil.returnEmptyForNull(String.valueOf(row1.get("pod_seq")));	
				  
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(EstimatesQueryUtil.getEstSlotCostCA,
						new Object[] { sVoyage,pol,pod });
				
			//	list.add(rows);
				
			
				if (rows != null && rows.size() > 0) {
			//for (int i = 0; i < list.size(); i++) {
				

					for (Map<String, Object> data : rows) {
						
						int CheckEstAmt= 0;
						 Double getEstAmt= 0.0;
						 Double currentSlotAmt= 0.0;
						 String vessel="",sector="";
						 
						 currentSlotAmt=returnEmptyForDouble(String.valueOf(data.get("bcamount")));
					 	
							  
					  List<Map<String, Object>>  estRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.checkEstCountSlot, new Object[] {  sVoyage,pol,pol_seq.trim(),pod,pod_seq.trim()  }); 
							for (Map row : estRows) {
								CheckEstAmt =  Integer.parseInt(String.valueOf(row.get("cnt"))) ;
							}
						
							if( CheckEstAmt > 0){
								 List<Map<String, Object>>  estAmtRows = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getEstAmtSlot, new Object[] {   sVoyage,pol,pol_seq.trim(),pod,pod_seq.trim() }); 
									for (Map row : estAmtRows) {
										   getEstAmt=   Double.parseDouble(String.valueOf(row.get("debit"))) ;
									}
										 
									String drAccountHead ="",crAccountHead="";
									if( currentSlotAmt - getEstAmt > 0 || currentSlotAmt - getEstAmt < 0) {
										
										drAccountHead = "50000003";
										crAccountHead = "20050003";
										
										 List<Map<String, Object>>  getvslSectorDet = jdbcTemplate.queryForList(AgencyTariffDetailQueryUtil.getvslSectorDet, new Object[] {   sVoyage }); 
											for (Map row : getvslSectorDet) {
												vessel=   String.valueOf(row.get("vessel_id"))  ;
												sector=    String.valueOf(row.get("sector_id"))  ;
											}
										
										
									 int iJvDtlCount =0;
									 String journalNo= generateJournalNumber("C0001");
										String refernceNo = getRefernceNo("C0001", journalNo);
										
										   Date date = new Date();
									        System.out.println(sdf.format(date));
									        
										jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNo, sdf.format(date),
												"Estimate accounting- "+sVoyage, "M001", "C0001", refernceNo, null });
									
									iJvDtlCount++;
									jdbcTemplate.update(
											EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
											new Object[] { journalNo, drAccountHead, "USD", 1,
													currentSlotAmt - getEstAmt, 0, "NET SLOT COST FOR -  "+sVoyage, null,
													sVoyage,
													vessel, sector, "5000",
													currentSlotAmt - getEstAmt, 0, iJvDtlCount, 
													null, null, pol, null, null, null, null, null,
													"C0001", null, null, null, pol_seq.trim(), refernceNo,pod,pod_seq.trim(),null });
									iJvDtlCount++;
									jdbcTemplate.update(
											EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
											new Object[] { journalNo, crAccountHead, "USD", 1, 0,
													currentSlotAmt - getEstAmt, "NET SLOT COST FOR -  "+sVoyage, null,
													sVoyage,
													vessel, sector, "2005", 0,
													currentSlotAmt - getEstAmt, iJvDtlCount, null, null, pol,
													null, null, null, null, null,
													"C0001", null, null, null,pol_seq.trim(), refernceNo,pod,pod_seq.trim(),null });

									jdbcTemplate.update(
											EstimatesQueryUtil.updateEstimatesSlot,
											new Object[] { journalNo,sVoyage,pol,pol_seq.trim(),pod,pod_seq.trim() });
									}
							}

					}
				//}
			}
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
	public static double returnEmptyForDouble(String inputString) {
		double s = 0.0;
		if ( inputString == null || inputString.equals("") || inputString.equalsIgnoreCase("null")) {
			s = 0.0;
		} else {
			s=Double.parseDouble(inputString);
		}
		return s;
	}
	
	
	public String getTransReqIdorInsert(String vesselId,String voyageNo,String serviceId, String createdBy) {
		String transRequestId = null;
		int rowCount = jdbcTemplate.queryForObject(BookingRequestQueryUtil.checkAvailVoyageforT, new Object[] { vesselId, voyageNo }, Integer.class);
		if (rowCount > 0) {
			transRequestId = jdbcTemplate.queryForObject(BookingRequestQueryUtil.getTRansReqId, new Object[] { vesselId, voyageNo }, String.class);
		} else {
			transRequestId = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_TRANSHIPMENT_HDR_ID,String.class);
			Object[] params1 = new Object[] { transRequestId, vesselId, voyageNo, serviceId, "BA1000", "BOOKING", "1", "A", createdBy };
			jdbcTemplate.update(LoadingSummaryQueryUtil.INSERT_TRANSHIPMENT_BOOKING_HDR, params1);

		}
		return transRequestId;
	}
	
	@Override
	public LoadingSummaryResult insertCorrectionAdviceNew(LoadingSummaryCorrectionBean objCorrectionBean, String userId) {
		LoadingSummaryResult objResult = new LoadingSummaryResult();
		int value = 0;
		String correctionId ="";
		try {
			String invoiceNo=CommonExcelUtils.returnEmptyNull(objCorrectionBean.getCorrectionInv());
			////// checked for invoice no before ca requesting////
			Boolean isCaAllow = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.CA_ALLOW, Boolean.class, objCorrectionBean.getLoadingId(), invoiceNo );
			if(isCaAllow!=null && isCaAllow){
				correctionId = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getCorrectionId, String.class);
				String vessel = objCorrectionBean.getVessel();
				String voyage = objCorrectionBean.getVoyage();
				boolean isSinservice = getserviceBasedLocation(voyage);
				String sailingDate = objCorrectionBean.getSailingDate();	
				String loadingId = objCorrectionBean.getLoadingId();
				String pol = objCorrectionBean.getPol();
				String pod = objCorrectionBean.getPod();
				String remarks = objCorrectionBean.getCorrectionremarks();
				String polSequence = objCorrectionBean.getPortSequence().trim();
				String podSequence = objCorrectionBean.getPodSequence().trim();
				String fpod = objCorrectionBean.getFpod();
				String mlo = objCorrectionBean.getMlo();
				int m20 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getM20());
				int m40 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getM40());
				int m45 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getM45());
				int d20 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getD20());
				int d40 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getD40());
				int d45 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getD45());
				int r20 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getR20());
				int r40 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getR40());
				int oog20 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getOOG20());
				int oog40 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getOOG40());
				int ri20 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getrI20());
				int ri40 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getrI40());
				int mh40 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getmH40());
				int dh40 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getDH40());
				int rh40 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getrH40());
				int di20 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getdI20());
				int di40 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getdI40());
				int di45 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getdI45());
				int mi20 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getmI20());
				int mi40 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getmI40());
				int odo20 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getOdo20());
				int odo40 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getOdo40());
				int oogi20 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getOogi20());
				int oogi40 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getOogi40());
				int flexi20 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getFlexi20());
				int flexi40 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getFlexi40());
				int IM20 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getIm20());
				int IM40 = CommonExcelUtils.convertStringToInt(objCorrectionBean.getIm40());
				double weight = objCorrectionBean.getWeight();
				int oogsl = CommonExcelUtils.convertStringToInt(objCorrectionBean.getOogslotLoss());
				int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + IM40) * 2));
				String stack = CommonExcelUtils.returnEmptyNull(objCorrectionBean.getStack())!= null ? CommonExcelUtils.returnEmptyNull(objCorrectionBean.getStack()).trim().toUpperCase() :CommonExcelUtils.returnEmptyNull(objCorrectionBean.getStack());
				String shipment = CommonExcelUtils.returnEmptyNull(objCorrectionBean.getShipment());
				String special = CommonExcelUtils.returnEmptyNull(objCorrectionBean.getSpecial());
				String slot=objCorrectionBean.getSlotId();
				String subslot=objCorrectionBean.getSubSlotId();
				String billingterms=objCorrectionBean.getBillingTerms();
				String wono =CommonExcelUtils.returnEmptyNull(objCorrectionBean.getWoNumber());
				String correctionReason=CommonExcelUtils.returnEmptyNull(objCorrectionBean.getCorrectionReason());
				String payer=CommonExcelUtils.returnEmptyNull(objCorrectionBean.getInvoiceTo());
				
				String dept = CommonExcelUtils.returnEmptyNull(objCorrectionBean.getDepartment());
				// Correction advice header Insert

				jdbcTemplate.update(LoadingSummaryQueryUtil.sInsertCA_header,correctionId,vessel,userId,invoiceNo,dept,dept,loadingId);
				
				
				Object[] paramsDtl = new Object[] { correctionId,loadingId, vessel, voyage,CommonUtil.stringToSqlDateTimestamp(sailingDate,CommonUtil.DISPLAY_DATE_TIME_FORMAT_HH),mlo,pol,pod, polSequence,podSequence,fpod,slot,subslot,stack,  
						 m20, m40,m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40,flexi20, flexi40,IM20, IM40,oogsl,weight ,totTues,mh40,
						dh40, rh40, di20, di40,mi20, mi40,di45,odo20,odo40,oogi20,oogi40,wono,special,shipment,billingterms, remarks,correctionReason ,userId,payer};
				
				value = jdbcTemplate.update(LoadingSummaryQueryUtil.SINSERT_CORRECTION_ADVICE_detial, paramsDtl);
				
				
				if(objCorrectionBean.getSubCorrectionReqList().size() > 0){
					for(int i=0;i<objCorrectionBean.getSubCorrectionReqList().size();i++){
						objCorrectionBean.getSubCorrectionReqList().get(i).setVoyage(voyage);
						objCorrectionBean.getSubCorrectionReqList().get(i).setVessel(vessel);
						String pollist[] = getStringSplit1(objCorrectionBean.getSubCorrectionReqList().get(i).getPol());
						objCorrectionBean.getSubCorrectionReqList().get(i).setPortSequence(pollist[0]);
						objCorrectionBean.getSubCorrectionReqList().get(i).setPol(pollist[1]);
						
						String podlist[] = getStringSplit1(objCorrectionBean.getSubCorrectionReqList().get(i).getPod());
						objCorrectionBean.getSubCorrectionReqList().get(i).setPodSequence(podlist[0]);
						objCorrectionBean.getSubCorrectionReqList().get(i).setPod(podlist[1]);
						objCorrectionBean.getSubCorrectionReqList().get(i).setSailingDate(sailingDate);
						insertCorrectionAdviceDetail(objCorrectionBean.getSubCorrectionReqList().get(i),userId,correctionId);
					}
				}
				if (value > 0) {
					objResult.setSuccess(true);
					objResult.setCode(correctionId);
				}
				
			}else{
				objResult.setSuccess(false);
				objResult.setError("Please refresh the page!");
			}

		} catch (Exception e) {
			e.printStackTrace();
			objResult.setSuccess(false);
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			objResult.setError(error[0] + "-" + error[1]);
		}
		return objResult;
	
	}
	private void insertCorrectionAdviceDetail(LoadingSummaryCorrectionBean objPartialApprovCA, String userId, String correctionId) {
		try {
			String vessel = objPartialApprovCA.getVessel();
			String voyage = objPartialApprovCA.getVoyage();
			String sailingDate = objPartialApprovCA.getSailingDate();	
			String pol = objPartialApprovCA.getPol();
			String pod = objPartialApprovCA.getPod();
			String remarks = objPartialApprovCA.getCorrectionremarks();
			String polSequence = objPartialApprovCA.getPortSequence().trim();
			String podSequence = objPartialApprovCA.getPodSequence().trim();
			String fpod = objPartialApprovCA.getFpod();
			String mlo = objPartialApprovCA.getMlo();
			int m20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getM20());
			int m40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getM40());
			int m45 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getM45());
			int d20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getD20());
			int d40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getD40());
			int d45 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getD45());
			int r20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getR20());
			int r40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getR40());
			int oog20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getOOG20());
			int oog40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getOOG40());
			int ri20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getrI20());
			int ri40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getrI40());
			int mh40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getmH40());
			int dh40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getDH40());
			int rh40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getrH40());
			int di20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getdI20());
			int di40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getdI40());
			int di45 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getdI45());
			int mi20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getmI20());
			int mi40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getmI40());
			int odo20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getOdo20());
			int odo40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getOdo40());
			int oogi20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getOogi20());
			int oogi40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getOogi40());
			int flexi20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getFlexi20());
			int flexi40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getFlexi40());
			int IM20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getIm20());
			int IM40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getIm40());
			double weight = objPartialApprovCA.getWeight();
			int oogsl = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getOogslotLoss());
			int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + IM40) * 2));
			String stack = CommonExcelUtils.returnEmptyNull(objPartialApprovCA.getStack());
			String shipment = CommonExcelUtils.returnEmptyNull(objPartialApprovCA.getShipment());
			String special = CommonExcelUtils.returnEmptyNull(objPartialApprovCA.getSpecial());
			String slot=objPartialApprovCA.getSlotId();
			String subslot=objPartialApprovCA.getSubSlotId();
			String billingterms=objPartialApprovCA.getBillingTerms();
			String wono =CommonExcelUtils.returnEmptyNull(objPartialApprovCA.getWoNumber());
			String correctionReason=CommonExcelUtils.returnEmptyNull(objPartialApprovCA.getCorrectionReason());
			String payer=CommonExcelUtils.returnEmptyNull(objPartialApprovCA.getInvoiceTo());

			Object[] paramsDtl = new Object[] { correctionId,null ,vessel, voyage,CommonUtil.stringToSqlDateTimestamp(sailingDate,CommonUtil.DISPLAY_DATE_TIME_FORMAT_HH),mlo,pol,pod, polSequence,podSequence,fpod,slot,subslot,stack,  
					 m20, m40,m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40,flexi20, flexi40,IM20, IM40,oogsl,weight ,totTues,mh40,
					dh40, rh40, di20, di40, mi20, mi40,di45,odo20,odo40,oogi20,oogi40,wono,special,shipment,billingterms, remarks,correctionReason ,userId,payer};
			
			 jdbcTemplate.update(LoadingSummaryQueryUtil.SINSERT_CORRECTION_ADVICE_detial, paramsDtl);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public String[] getStringSplit1(String text) {
		String[] str = text.split("-");
		return str;
	}
	
	private String queryForCorrectionApproveDetailsLatest(LoadingSummaryResult objLoadingSummaryResult, Set<String> effectiveDepts) {
		String viewApprove;
		String whereCond = "",status="";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		/*if (!("").equals(objLoadingSummaryResult.getVoyage())) {
			whereCond = whereCond + " and lo.voyage_id='" + objLoadingSummaryResult.getVoyage() + "'";
		}
		if (!("").equals(objLoadingSummaryResult.getPol())) {
			whereCond = whereCond + " and lo.pol ='" + objLoadingSummaryResult.getPol() + "'  and trim(lo.PORT_SEQUENCE) ='"
					+ objLoadingSummaryResult.getPolSeq() + "'";
		}
		if (!("").equals(objLoadingSummaryResult.getPod())) {
			whereCond = whereCond + " and lo.pod ='" + objLoadingSummaryResult.getPod() + "' and trim(lo.pod_seq) = '" + objLoadingSummaryResult.getPodSeq()
					+ "'";
		}

		if (!("").equals(objLoadingSummaryResult.getSlot())) {
			whereCond = whereCond + " and lo.SLOT_CODE ='" + objLoadingSummaryResult.getSlot() + "'";
		}
		if (!("").equals(objLoadingSummaryResult.getStack())) {
			whereCond = whereCond + " and lo.STACK_TYPE ='" + objLoadingSummaryResult.getStack() + "'";
		}*/

			/*viewApprove =  "select * from ( "
					+ "select 'L'as reference,lo.LOADING_ID,INVOICE_NO,to_Char(lo.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT,lo.MLO,get_company(lo.mlo) as mlo_short_name, "
					+ " lo.POL,lo.PORT_SEQUENCE, lo.POD,lo.POD_SEQ,lo.FPOD, "
					+ " lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40,lo.DH40,lo.RH40, "
					+ " lo.DI20,lo.DI40,lo.DI45,lo.MI20,lo.MI40,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40,lo.FLEXI_20,lo.FLEXI_40,lo.NO_OF_TEUS	,lo.TOTAL_WEIGHT,lo.OOG_SLOT_LOSS, "
					+ " lo.REMARKS,lo.WO_NO,lo.IMCO_20,lo.IMCO_40,lo.STACK_TYPE,lo.shipment, "
					+ " lo.SLOT_CODE,get_Company(lo.SLOT_CODE) as slot_name, "
					+ " c.FC_ADVISE_NO,C.ADVICE_REMARKS,e.emp_id ||'-'|| e.emp_name as empName,lo.SUBSLOT,lo.BILLING_TERMS, "
					+ " get_company(lo.SUBSLOT) as SUBSLOT_name,lo.special,vm.VESSEL_NAME as vessel,lo.VOYAGE_ID as voyage,email_id as mailId,0 as fc_advise_no_dtl "
					+ " from LOADING_SUMMARY lo INNER JOIN  CORRECTION_ADVISE C ON lo.loading_id =c.LOADING_NO "
					+ " INNER JOIN employee_master e ON e.emp_id=C.CREATED_BY "
					+ " INNER JOIN vessel_master vm ON vm.VESSEL_CODE=C.VESSEL "
					+ " INNER JOIN  BILL_OF_LADING_HDR BL on BL.LOADING_NO=lo.loading_id  LEFT JOIN SINGLEINVOICE_BL_DTL SI ON SI.BL_NO=BL.BL_NO "
					+ " where lo.APPROVED_BY is not null and lo.UNLOCK_BY is null and c.STATUS ='Y' and e.emp_id=c.CREATED_BY "
					 +   whereCond 
					+ " UNION ALL "
					+ "	select 'C'as reference,cad.loading_id,INVOICE_NO,to_Char(cad.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT, "
					+ " case when cad.MLO is null then lo.mlo else cad.mlo end, "
					+ " case when cad.MLO is null then get_company(lo.mlo) else get_company(cad.mlo) end as mlo_short_name, "
					+ " cad.POL,case when cad.PORT_SEQUENCE is null then lo.PORT_SEQUENCE else cad.PORT_SEQUENCE end ,cad.POD, "
					+ " case when cad.POD_SEQ is null then lo.POD_SEQ else cad.POD_SEQ end , "
					+ " case when cad.FPOD is null then lo.fpod else cad.fpod end, "
					+ "	cad.M20,cad.M40,cad.M45,cad.D20,cad.D40,cad.D45,cad.R20,cad.R40,cad.OOG20,cad.OOG40,cad.RI20,cad.RI40,cad.MH40,cad.DH40,cad.RH40, "
					+ "	cad.DI20,cad.DI40,cad.DI45,cad.MI20,cad.MI40,cad.ODO20,cad.ODO40 ,cad.OOGI20,cad.OOGI40,cad.FLEXI_20,cad.FLEXI_40,cad.NO_OF_TEUS,cad.TOTAL_WEIGHT,cad.OOG_SLOT_LOSS, "
					+ "	lo.REMARKS,cad.WONO,cad.IMCO_20,cad.IMCO_40,cad.STACK,cad.shipment, "
					+ "	cad.SLOT,get_Company(cad.SLOT) as slot_name, "
					+ "	cad.FC_ADVISE_NO,cad.ADVICE_REMARKS,e.emp_id ||'-'|| e.emp_name as empName,cad.SUBSLOT,cad.billingTerms, "
					+ "	get_company(cad.SUBSLOT) as SUBSLOT_name,cad.special,vm.VESSEL_NAME as vessel,cad.voyage as voyage,email_id as mailId,cad.fc_advise_no_dtl "
					+ "	from LOADING_SUMMARY lo INNER JOIN  CORRECTION_ADVISE C ON lo.loading_id =c.LOADING_NO "
					+ "	INNER JOIN employee_master e ON e.emp_id=C.CREATED_BY "
					+ "	INNER JOIN vessel_master vm ON vm.VESSEL_CODE=C.VESSEL "
					+ "	INNER JOIN correction_advise_detail cad ON cad.fc_advise_no = c.fc_advise_no "
					+ " INNER JOIN  BILL_OF_LADING_HDR BL on BL.LOADING_NO=lo.loading_id  LEFT JOIN SINGLEINVOICE_BL_DTL SI ON SI.BL_NO=BL.BL_NO "
					+ "	where cad.APPROVED_BY is null and cad.rejected_by is  null and c.STATUS ='Y' and e.emp_id=c.CREATED_BY "
					+ whereCond 
					+ "	)temp order by  FC_ADVISE_NO,loading_id";*/
		
		/*viewApprove = "select * from ( " 
				+ " select 'L'as reference,lo.LOADING_ID,INVOICE_NO,to_Char(lo.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT,lo.MLO,get_company(lo.mlo) as mlo_short_name, " 
				+ " lo.POL,lo.PORT_SEQUENCE, lo.POD,lo.POD_SEQ,lo.FPOD,  lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45,lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40, "
				 + " lo.DH40,lo.RH40,  lo.DI20,lo.DI40,lo.DI45,lo.MI20,lo.MI40,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40,lo.FLEXI_20,lo.FLEXI_40,lo.NO_OF_TEUS,lo.TOTAL_WEIGHT, "
				 + " lo.OOG_SLOT_LOSS,  lo.REMARKS,lo.WO_NO,lo.IMCO_20,lo.IMCO_40,lo.STACK_TYPE,lo.shipment,  lo.SLOT_CODE,get_Company(lo.SLOT_CODE) as slot_name,"
				 + "   cad.FC_ADVISE_NO,cad.ADVICE_REMARKS,e.emp_id ||'-'|| e.emp_name as empName,lo.SUBSLOT,lo.BILLING_TERMS,  get_company(lo.SUBSLOT) as SUBSLOT_name,"
				   + " lo.special,vm.VESSEL_NAME as vessel,lo.VOYAGE_ID as voyage,email_id as mailId,0 as fc_advise_no_dtl "
				     + " from LOADING_SUMMARY lo  INNER JOIN correction_advise_detail cad ON cad.loading_id =  lo.loading_id "
				       + " INNER JOIN employee_master e ON e.emp_id=cad.CREATED_BY  "
				       + " INNER JOIN vessel_master vm ON vm.VESSEL_CODE=Cad.VESSEL  "
				       + " INNER JOIN  BILL_OF_LADING_HDR BL on BL.LOADING_NO=lo.loading_id " 
				       + " LEFT JOIN SINGLEINVOICE_BL_DTL SI ON SI.BL_NO=BL.BL_NO "
				       + " where lo.APPROVED_BY is not null and lo.UNLOCK_BY is null and cad.APPROVED_BY is null and cad.rejected_by is  null " 
				       +   whereCond 
				       +" UNION ALL "
				    + " select 'C'as reference,cad.loading_id,INVOICE_NO,to_Char(cad.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT, " 
				    + " case when cad.MLO is null then lo.mlo else cad.mlo end, "
				    + " case when cad.MLO is null then get_company(lo.mlo) else get_company(cad.mlo) end as mlo_short_name,  cad.POL,"
				    + " case when cad.PORT_SEQUENCE is null then lo.PORT_SEQUENCE else cad.PORT_SEQUENCE end ,cad.POD, "
				    + " case when cad.POD_SEQ is null then lo.POD_SEQ else cad.POD_SEQ end , "
				    + " 				        case when cad.FPOD is null then lo.fpod else cad.fpod end," 
				        	+ " cad.M20,cad.M40,cad.M45,cad.D20,cad.D40,cad.D45,cad.R20,cad.R40,cad.OOG20,cad.OOG40,cad.RI20,cad.RI40,cad.MH40,cad.DH40,cad.RH40, "
				+ " cad.DI20,cad.DI40,cad.DI45,cad.MI20,cad.MI40,cad.ODO20,cad.ODO40 ,cad.OOGI20,cad.OOGI40,cad.FLEXI_20,cad.FLEXI_40,cad.NO_OF_TEUS, "
				+ " cad.TOTAL_WEIGHT,cad.OOG_SLOT_LOSS, 	lo.REMARKS,cad.WONO,cad.IMCO_20,cad.IMCO_40,cad.STACK,cad.shipment, "
				+ " cad.SLOT,get_Company(cad.SLOT) as slot_name, 	cad.FC_ADVISE_NO,cad.ADVICE_REMARKS,e.emp_id ||'-'|| e.emp_name as empName,"
				+ " cad.SUBSLOT,cad.billingTerms, 	get_company(cad.SUBSLOT) as SUBSLOT_name,cad.special,vm.VESSEL_NAME as vessel,cad.voyage as voyage,"
				+ " email_id as mailId,cad.fc_advise_no_dtl 	from LOADING_SUMMARY lo INNER JOIN  CORRECTION_ADVISE C ON lo.loading_id =c.LOADING_NO "
+ " 					INNER JOIN employee_master e ON e.emp_id=C.CREATED_BY 	INNER JOIN vessel_master vm ON vm.VESSEL_CODE=C.VESSEL "
						+ " INNER JOIN correction_advise_detail cad ON cad.fc_advise_no = c.fc_advise_no "
						 + " INNER JOIN  BILL_OF_LADING_HDR BL on BL.LOADING_NO=lo.loading_id "
						  + " LEFT JOIN SINGLEINVOICE_BL_DTL SI ON SI.BL_NO=BL.BL_NO "
						  	+ " where cad.APPROVED_BY is null and cad.rejected_by is  null" 
						  	+ " and c.STATUS ='Y' and e.emp_id=c.CREATED_BY "
						  	+   whereCond
						  	+ "	)temp order by  FC_ADVISE_NO,loading_id ";*/
		
		if (!("").equals(objLoadingSummaryResult.getVoyage())) {
			whereCond += " and c.voyage='" + objLoadingSummaryResult.getVoyage() + "'";
		}
		if (!("").equals(objLoadingSummaryResult.getPol())) {
			whereCond += " and c.pol ='" + objLoadingSummaryResult.getPol() + "'  and trim(c.PORT_SEQUENCE) ='"+objLoadingSummaryResult.getPolSeq() + "'";
		}
		if (!("").equals(objLoadingSummaryResult.getPod())) {
			whereCond  += " and c.pod ='" + objLoadingSummaryResult.getPod() + "' and trim(c.pod_seq) = '" + objLoadingSummaryResult.getPodSeq()+ "'";
		}
		if (!("").equals(objLoadingSummaryResult.getMloName())) {
			whereCond += " and c.mlo='" + objLoadingSummaryResult.getMloName() + "'";
		}
		if (userDetails.getUserId().equals("E753") || userDetails.getUserId().equalsIgnoreCase("E1352")) {
			whereCond += " and c.voyage in (select voyage_id from voyage where sector_id in ('CSC','GALEX','ADHOC (SIN)','SGS','ADHOC-SPICT','FAS','COSMOS','SMX','FAD','FAM','FMS'))";
		}

		// Effective-depts gating. A row surfaces for the logged-in approver in three cases:
		//   1. status='W' AND no invoice  -> single-level Final Approve; row.department must
		//      be in the user's effective depts.
		//   2. status='W' AND invoice present -> L1 (Partial) Approve; FINANCE (DP011) must
		//      be in the user's effective depts; row.department is ignored at this stage.
		//   3. status='PA' -> L2 (Final) Approve; row.department must be in the user's
		//      effective depts (which was set by the L1 approver).
		// Two sentinels: effectiveDepts == null means "no department restriction" (legacy
		// service='C0003' bypass); empty set means "user has no approver mapping at all" so
		// no rows surface.
		if(effectiveDepts == null){
			status = "(c.STATUS in ('W','PA'))";
		} else if(effectiveDepts.isEmpty()){
			status = "(1=0)";
		} else {
			StringBuilder inList = new StringBuilder();
			for (String d : effectiveDepts) {
				if (d == null || d.trim().isEmpty()) continue;
				if (inList.length() > 0) inList.append(",");
				inList.append("'").append(d).append("'");
			}
			if (inList.length() == 0) {
				status = "(1=0)";
			} else if (effectiveDepts.contains(BookingConstants.FINANCE_KEY)) {
				status = "("
						+ "(c.STATUS='W' and (c.invoice_no is null or c.invoice_no='') and c.department in ("+inList+")) "
						+ "OR (c.STATUS='W' and (c.invoice_no is not null and c.invoice_no<>'')) "
						+ "OR (c.STATUS='PA' and c.department in ("+inList+"))"
						+ ")";
			} else {
				status = "("
						+ "(c.STATUS='W' and (c.invoice_no is null or c.invoice_no='') and c.department in ("+inList+")) "
						+ "OR (c.STATUS='PA' and c.department in ("+inList+"))"
						+ ")";
			}
		}
		
		viewApprove = "	select * from ( "
						+ "select DISTINCT 'L'as reference,C.LOADING_nO as loading_id,C.INVOICE_NO,to_Char(C.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT,C.MLO, "
						+ "get_company(C.mlo) as mlo_short_name,C.POL,C.PORT_SEQUENCE, C.POD,C.POD_SEQ,C.FPOD,  C.M20,C.M40,C.M45,C.D20,C.D40,C.D45,C.R20,C.R40,C.OOG20,C.OOG40,C.RI20,C.RI40,C.MH40, "
						+ "C.DH40,C.RH40,  C.DI20,C.DI40,C.DI45,C.MI20,C.MI40,C.ODO20,C.ODO40 ,C.OOGI20,C.OOGI40,C.FLEXI_20,C.FLEXI_40,C.NO_OF_TEUS,C.TOTAL_WEIGHT, "
						+ "C.OOG_SLOT_LOSS,c.remarks,C.WONO AS WO_NO,C.IMCO_20,C.IMCO_40,C.STACK as stack_type,C.shipment,  C.SLOT as SLOT_CODE,get_Company( C.SLOT) as slot_name, "
						+ " C.FC_ADVISE_NO, C.ADVICE_REMARKS,e.emp_id ||'-'|| e.emp_name as empName, C.SUBSLOT,C.billingTerms as BILLING_TERMS, get_company( C.SUBSLOT) as SUBSLOT_name, "
						+ " C.special,vm.VESSEL_NAME as vessel, C.voyage as voyage,email_id as mailId,0 as fc_advise_no_dtl,'' as reason ,C.INVOICE_TO,GET_PAYER_SHORTNAME(C.INVOICE_TO)  as invoicetoName,c.STATUS,C.cost,C.cost_type, c.department as department "
						+ "from CORRECTION_ADVISE C INNER JOIN  correction_advise_detail cad ON cad.fc_advise_no = c.fc_advise_no  "
						+ "INNER JOIN employee_master e ON e.emp_id=C.CREATED_BY "
						+ "INNER JOIN vessel_master vm ON vm.VESSEL_CODE=C.VESSEL "
						+ " where cad.APPROVED_BY is null and cad.rejected_by is  null and "+status+""
						+ whereCond
						+ " UNION ALL "
						+ "select 'C'as reference,cad.loading_id,C.INVOICE_NO,to_Char(cad.sailing_dt,'dd/MM/yyyy hh24:mi') as SAILING_DT, "
						+ "cad.MLO, get_company(cad.mlo) as mlo_short_name,  cad.POL,cad.PORT_SEQUENCE ,cad.POD, cad.POD_SEQ, cad.fpod, "
						+ "cad.M20,cad.M40,cad.M45,cad.D20,cad.D40,cad.D45,cad.R20,cad.R40,cad.OOG20,cad.OOG40,cad.RI20,cad.RI40,cad.MH40,cad.DH40,cad.RH40, "
						+ "cad.DI20,cad.DI40,cad.DI45,cad.MI20,cad.MI40,cad.ODO20,cad.ODO40 ,cad.OOGI20,cad.OOGI40,cad.FLEXI_20,cad.FLEXI_40,cad.NO_OF_TEUS, "
						+ "cad.TOTAL_WEIGHT,cad.OOG_SLOT_LOSS,'' as remarks,cad.WONO AS WO_NO,cad.IMCO_20,cad.IMCO_40,cad.STACK as stack_type,cad.shipment, "
						+ "cad.SLOT  as SLOT_CODE,get_Company(cad.SLOT) as slot_name,cad.FC_ADVISE_NO,cad.ADVICE_REMARKS,e.emp_id ||'-'|| e.emp_name as empName, "
						+ "cad.SUBSLOT,cad.billingTerms as BILLING_TERMS, 	get_company(cad.SUBSLOT) as SUBSLOT_name,cad.special,vm.VESSEL_NAME as vessel,cad.voyage as voyage, "
						+ "email_id as mailId,cad.fc_advise_no_dtl,cad.reason,CAD.INVOICE_TO,GET_PAYER_SHORTNAME(CAD.INVOICE_TO)  as invoicetoName,c.STATUS,C.cost,C.cost_type, c.department as department "
						+ "from CORRECTION_ADVISE C INNER JOIN employee_master e ON e.emp_id=C.CREATED_BY "
						+ "INNER JOIN vessel_master vm ON vm.VESSEL_CODE=C.VESSEL "
						+ "INNER JOIN correction_advise_detail cad ON cad.fc_advise_no = c.fc_advise_no "
						+ "where cad.APPROVED_BY is null and cad.rejected_by is  null  and "+status+""
						+ whereCond
						+ ")temp order by FC_ADVISE_NO asc,loading_id asc,reference desc ";
		
		System.out.println(viewApprove);
		
		return viewApprove;
	}

	@Override
	public List<LoadingSummaryCorrectionBean> getRequestForCorrectDetls(LoadingSummaryCorrectionBean objValues) {
		HashMap<String,String> mapDept=new HashMap<>();
		mapDept.put("DP002", "OPERATION");
		mapDept.put("DP003", "CUSTOMER SERVICE");
		mapDept.put("DP011", "FINANCE");
		mapDept.put("DP013", "PRICING");
		mapDept.put("DP015", "TRADE");
		String whereCond = "";
		String filterQuery = null;
		String getAgentPorts = null;
		String agentPorts = null;
		String EmpFlag = null;
		String query = "";
		try {
			if(objValues.getPol()!=null && objValues.getPol().indexOf("-")==-1){
				whereCond = search(objValues);
				query="select * from (SELECT cad.fc_advise_no as correctionId, loading_id as loadingId, cad.vessel, cad.voyage,cad.port_sequence ||'-'|| cad.pol as pol, cad.pod_seq ||'-'||cad.pod as pod,  TO_CHAR( cad.sailing_dt,'DD/MM/YYYY') as sailingDate , "  
			+" invoice_no,status,cad.created_by ||'-'|| get_empname(cad.created_by) as createdBy, TO_CHAR( cad.created_dt,'DD/MM/YYYY')  as created_dt ,cad.advice_remarks as adviceRemarks,  "
			+" case when cad.cost is null then 0 else cad.cost end as  correctionCost, cad.cost_type as costType, get_company(cad.mlo) as mlo, "  
			+" cad.fpod, cad.m20, cad.m40, cad.m45, cad.d20, cad.d40, cad.d45,  "
			+" cad.r20, cad.r40, cad.oog20 as OOG20, cad.oog40 as OOG40, cad.ri20 as rI20, cad.ri40 as rI40, cad.mh40 as mH40,cad.dh40 as DH40, cad.rh40 as rH40,  "
			+" cad.di20 as dI20, cad.di40 as dI40,cad.di45 as dI45,cad.mi20 as mI20 , cad.mi40 as mI40,cad.odo20,cad.odo40,cad.oogi20,cad.oogi40,cad.flexi_20 as flexi20, cad.flexi_40 as flexi40, "  
			+"  cad.imco_20 as im20, cad.imco_40 as im40, cad.total_weight as weight,cad.oog_slot_loss as oogslotLoss, cad.no_of_teus as totalTeus,  "
			+" ref_loading_id as refLoadingId,get_company(cad.slot) as slotName,get_company(cad.subslot) as subSlot,cad.special,cad.shipment,cad.stack,cad.wono as woNumber,cad.reason  as correctionReason,cad.approved_by ||'-'|| get_empname(cad.approved_by) as approvedBy, TO_CHAR (cad.approved_date,'DD/MM/YYYY hh24:mi') as approvedDt,cad.rejected_by ||'-'|| get_empname(cad.rejected_by) as rejectedBy, TO_CHAR (cad.rejected_date,'DD/MM/YYYY hh24:mi') as rejectedDt,reason,ca.department,ca.requested_department reqdepartment "
			+" FROM correction_advise_detail cad inner join correction_advise ca on ca.fc_advise_no=cad.fc_advise_no where cad.fc_advise_no is not null "+whereCond+" ORDER BY ca.created_dt DESC ) temp  where correctionId is not null ";
			}else{
				whereCond = searchDet(objValues);
				query = LoadingSummaryQueryUtil.getCorrectionApproveDetails + whereCond;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		List<LoadingSummaryCorrectionBean> alLoadingSummaryBean = new ArrayList<>();
		// agent

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(SalesRptQueryUtil.getEmpDetails, new Object[] { userId });
		for (Map<String, Object> row : rows1) {
			EmpFlag = row.get("LOGIN_FLAG").toString();
			if (row.get("PORT") != null)
				getAgentPorts = row.get("PORT").toString();

		}
		if (getAgentPorts == null)
			getAgentPorts = "";
		if (EmpFlag.equals("A")) {
			if (getAgentPorts == null || getAgentPorts.equals("")) {
				getAgentPorts = "";
			} else {
				String[] portList = getAgentPorts.split(",");
				for (int i = 0; i < portList.length; i++) {
					if (agentPorts == null) {
						agentPorts = "'" + portList[i] + "'";
					} else {
						agentPorts = agentPorts + ",'" + portList[i] + "'";
					}
				}
			}
			if (agentPorts == null) {
				agentPorts = "''";
			}
			filterQuery = "select * from (" + query + ") as aa  where pol in (" + agentPorts + ") or pod in (" + agentPorts + ")";
		}
		if (!CommonExcelUtils.checkEmptyString(objValues.getCompanyCode()).equals("")) {
			filterQuery = "select * from (" + query + ") as aa where voyage  in (select voyage_id from voyage  where sector_id in (select Sector_code  from sector_master where sec_company_code ='" + objValues.getCompanyCode() + "'))";
//			filterQuery += " ORDER BY created_dt DESC";
		} else {
			filterQuery = query;
		}
		
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(filterQuery);
		LoadingSummaryCorrectionBean obj = null;
		for (Map<String, Object> row : rows) {
			obj = new LoadingSummaryCorrectionBean();
			obj.setCorrectionId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("correctionId"))));
			obj.setLoadingId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("loadingId"))));
			obj.setVessel(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("vessel"))));
			obj.setVoyage(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("voyage"))));
			obj.setPol(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("pol"))));
			obj.setPod(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("pod"))));
			obj.setSailingDate(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("sailingDate"))));
			obj.setCorrectionInv(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("invoice_no"))));
			String status = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("status")));
			if(status.equals("A")){
				obj.setStatus("Approved");
				obj.setOperatedBy(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("approvedBy"))));
				obj.setOperatedDt(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("approvedDt"))));
			}else if(status.equals("R")){
				obj.setStatus("Rejected");
				obj.setOperatedBy(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rejectedBy"))));
				obj.setOperatedDt(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rejectedDt"))));
			}else if(status.equals("PA")){
				// Pre-existing branch was missing: PA was silently shown as "Pending".
				obj.setStatus("Partially Approved");
			}else{
				obj.setStatus("Pending");
			}
			obj.setCreatedBy(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("createdBy"))));
			obj.setCreatedDate(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("created_dt"))));
			obj.setMlo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("mlo"))));
			obj.setM20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M20"))));
			obj.setM40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M40"))));
			obj.setM45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M45"))));
			obj.setD20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D20"))));
			obj.setD40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D40"))));
			obj.setD45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D45"))));
			obj.setR20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("R20"))));
			obj.setR40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("R40"))));
			obj.setOOG20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG20"))));
			obj.setOOG40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG40"))));
			obj.setrI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RI20"))));
			obj.setrI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RI40"))));
			obj.setmH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MH40"))));
			obj.setDH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DH40"))));
			obj.setrH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RH40"))));
			obj.setdI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI20"))));
			obj.setdI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI40"))));
			obj.setmI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MI20"))));
			obj.setmI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MI40"))));
			obj.setdI45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI45"))));
			obj.setOdo20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("ODO20"))));
			obj.setOdo40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("ODO40"))));
			obj.setOogi20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOGI20"))));
			obj.setOogi40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOGI40"))));
			obj.setFlexi20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("FLEXI_20"))));
			obj.setIm20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("IMCO_20"))));
			obj.setFlexi40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("FLEXI_40"))));
			obj.setIm40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("IMCO_40"))));
			obj.setOogslotLoss(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG_SLOT_LOSS"))));
			obj.setWeight(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("TOTAL_WEIGHT")))));
			obj.setTotalTeus(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("no_of_teus"))));
			obj.setWoNumber(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("wono"))));
			obj.setStack(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("stack"))));
			obj.setShipment(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("shipment"))));
			obj.setSlotName(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("slotName"))));
			obj.setSubSlot(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("subSlot"))));
			obj.setSpecial(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("special"))));
			obj.setFpod(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("fpod"))));
			obj.setBillingTerms(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("billingterms"))));
			obj.setCorrectionReason(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("reason"))));
			obj.setCorrectionCost(CommonExcelUtils.convertStringToDouble(String.valueOf(row.get("correctionCost"))));
			obj.setCostType(CommonExcelUtils.checkEmptyStringSToHypen(String.valueOf(row.get("costType"))));
			obj.setDepartment(CommonExcelUtils.checkEmptyStringSToHypen(mapDept.get(String.valueOf(row.get("department")))));
			obj.setReqdepartment(CommonExcelUtils.checkEmptyStringSToHypen(mapDept.get(String.valueOf(row.get("reqdepartment")))));
			alLoadingSummaryBean.add(obj);
		}

		return alLoadingSummaryBean;
		}

	@Override
	@SuppressWarnings("deprecation")
	public boolean getSectorId(String voyage) {
			int count=jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.CHECK_CCG_SERVCIE,new Object[]{voyage});
			return count > 0 ? true : false;
	}
	@Override
	public List<SelectivityBean> getMloPayerList(String mlo, String poldtl, String poddtl, String loadingID) {

		if (poldtl.contains("-")) {
			String[] splitPol = poldtl.split("-");
			poldtl = splitPol[1];
		}
		if (poddtl.contains("-")) {
			String[] splitPod = poddtl.split("-");
			poddtl = splitPod[1];
		}
		
		List<SelectivityBean> lspayer = jdbcTemplate.query(LoadingSummaryQueryUtil.GET_MLO_PAYER,new Object[]{ mlo, poldtl, poddtl, loadingID},new BeanPropertyRowMapper<>(SelectivityBean.class));
		return lspayer;
	}

	@Override
	@Transactional
	public boolean updateCorrectionPartialApproveDetail(LoadingSummaryCorrectionBean objPartialApprovCA, String userId) {
		int updatecount=0;
		String beforeUpdate ="INSERT INTO correction_advise_detail_log(fc_advise_no_dtl, fc_advise_no, loading_id, vessel, voyage, sailing_dt, "
							+" mlo, pol, pod, port_sequence, pod_seq, fpod, slot, subslot, stack,m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, " 
							+" flexi_20, flexi_40, imco_20, imco_40, oog_slot_loss, total_weight,no_of_teus, mh40, dh40, rh40, di20, di40, mi20, mi40, di45, odo20, " 
							+" odo40, oogi20, oogi40, wono, special, shipment, billingterms,advice_remarks, approve_remarks, cost, cost_type, created_by, "
							+" created_dt, approved_by, approved_date, rejected_by, rejected_date,reason, ref_loading_id, modified_by, modified_date) "
							+" SELECT fc_advise_no_dtl, fc_advise_no, loading_id, vessel, voyage, sailing_dt, "
							+" mlo, pol, pod, port_sequence, pod_seq, fpod, slot, subslot, stack, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, " 
							+" flexi_20, flexi_40, imco_20, imco_40, oog_slot_loss, total_weight,no_of_teus, mh40, dh40, rh40, di20, di40, mi20, mi40, di45, odo20, " 
							+" odo40, oogi20, oogi40, wono, special, shipment, billingterms,advice_remarks, approve_remarks, cost, cost_type, created_by,  "
							+" created_dt, approved_by, approved_date, rejected_by, rejected_date,reason, ref_loading_id,'"+userId+"',now() FROM correction_advise_detail where fc_advise_no_dtl ='"+objPartialApprovCA.getCorrectionReqDtlId()+"'";
		jdbcTemplate.update(beforeUpdate);
		String caDtlId=objPartialApprovCA.getCorrectionReqDtlId();
		String pol = objPartialApprovCA.getPol();
		String pod = objPartialApprovCA.getPod();
		String remarks = objPartialApprovCA.getCorrectionremarks();
		String pollist[] = objPartialApprovCA.getPol().split("-");
		int polSequence = Integer.parseInt(pollist[0]);
		pol = pollist[1];
		String podlist[] = objPartialApprovCA.getPod().split("-");
		int podSequence = Integer.parseInt(podlist[0]);
		pod = podlist[1];
		String fpod = objPartialApprovCA.getFpod();
		String mlo = objPartialApprovCA.getMlo();
		int m20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getM20());
		int m40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getM40());
		int m45 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getM45());
		int d20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getD20());
		int d40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getD40());
		int d45 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getD45());
		int r20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getR20());
		int r40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getR40());
		int oog20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getOOG20());
		int oog40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getOOG40());
		int ri20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getrI20());
		int ri40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getrI40());
		int mh40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getmH40());
		int dh40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getDH40());
		int rh40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getrH40());
		int di20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getdI20());
		int di40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getdI40());
		int di45 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getdI45());
		int mi20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getmI20());
		int mi40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getmI40());
		int odo20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getOdo20());
		int odo40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getOdo40());
		int oogi20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getOogi20());
		int oogi40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getOogi40());
		int flexi20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getFlexi20());
		int flexi40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getFlexi40());
		int IM20 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getIm20());
		int IM40 = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getIm40());
		double weight = objPartialApprovCA.getWeight();
		int oogsl = CommonExcelUtils.convertStringToInt(objPartialApprovCA.getOogslotLoss());
		int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + IM40) * 2));
		String stack = CommonExcelUtils.returnEmptyNull(objPartialApprovCA.getStack());
		String shipment = CommonExcelUtils.returnEmptyNull(objPartialApprovCA.getShipment());
		String slot=objPartialApprovCA.getSlotId();
		String subslot=objPartialApprovCA.getSubSlotId();
		String billingterms=CommonExcelUtils.returnEmptyNull(objPartialApprovCA.getBillingTerms());
		String wono =CommonExcelUtils.returnEmptyNull(objPartialApprovCA.getWoNumber());
		String correctionReason=CommonExcelUtils.returnEmptyNull(objPartialApprovCA.getCorrectionReason());
		String payer=CommonExcelUtils.returnEmptyNull(objPartialApprovCA.getInvoiceTo());
		double cost=CommonExcelUtils.convertStringToDouble(String.valueOf(objPartialApprovCA.getCorrectionCost()));
		String costtype=CommonExcelUtils.returnEmptyNull(objPartialApprovCA.getCostType());
		String special = CommonExcelUtils.returnEmptyNull(objPartialApprovCA.getSpecial());
			
		Object[] paramsDtl = new Object[] { mlo,pol,pod, polSequence,podSequence,fpod,slot,subslot,stack,  
				 m20, m40,m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40,flexi20, flexi40,IM20, IM40,oogsl,weight ,totTues,mh40,
				dh40, rh40, di20, di40,di45, mi20, mi40,odo20,odo40,oogi20,oogi40,wono,shipment,billingterms, remarks,correctionReason ,cost,costtype,payer,userId,special,Integer.valueOf(caDtlId)};
		 

		updatecount=jdbcTemplate.update(LoadingSummaryQueryUtil.SUPDATE_CORRECTION_ADVICE_detial, paramsDtl);
		
		return updatecount > 0 ? true : false;
	}

	@Override
	@Transactional
	public boolean updateCorrectionPartialHeaderDetail(String correctionId, String userId, String department) {
		int updatecount=0;
		String beforUpdateHdr="INSERT INTO correction_advise_log(fc_advise_no, loading_no, vessel, voyage, pol, pod, "
				+" sailing_dt, status, created_by, created_dt, approved_by, approved_date,advice_remarks, approve_remarks, cost, cost_type, mlo, port_sequence, "
				+" pod_seq, fpod, m20, m40, m45, d20, d40, d45, r20, r40, oog20,oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, mi20, mi40, "
				+" flexi_20, flexi_40, imco_20, imco_40, total_weight, oog_slot_loss,no_of_teus, di45, odo20, odo40, oogi20, oogi40, slot, subslot, "
				+" stack, wono, special, shipment, rejected_by, rejected_date, remarks,billingterms, invoice_no, invoice_to, department, pa_approved_by,pa_approved_date) "
				+" SELECT fc_advise_no, loading_no, vessel, voyage, pol, pod, sailing_dt,status, created_by, created_dt, approved_by, approved_date, advice_remarks, "
				+" approve_remarks, cost, cost_type, mlo, port_sequence, pod_seq,fpod, m20, m40, m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, "
				+" ri40, mh40, dh40, rh40, di20, di40, mi20, mi40, flexi_20, flexi_40,imco_20, imco_40, total_weight, oog_slot_loss, no_of_teus, di45,"
				+" odo20, odo40, oogi20, oogi40, slot, subslot, stack, wono, special,shipment, rejected_by, rejected_date, remarks, billingterms, "
				+" invoice_no, invoice_to, department, pa_approved_by, pa_approved_date  FROM correction_advise where fc_advise_no ='"+correctionId+"'";
		jdbcTemplate.update(beforUpdateHdr);
		// L2 department captured at L1 click is persisted here (replaces legacy hardcoded DP002 route).
		updatecount=jdbcTemplate.update(LoadingSummaryQueryUtil.UPDATE_CORRECTION_ADVICE_PARTIAL_HDR,
				new Object[]{ department, userId, correctionId });
		return updatecount > 0 ? true : false;
	}

	@Override
	public List<String> getUserApproverDepts(String empId) {
		try {
			return jdbcTemplate.queryForList(LoadingSummaryQueryUtil.GET_USER_APPROVER_DEPTS,
					new Object[]{ empId }, String.class);
		} catch (DataAccessException e) {
			e.printStackTrace();
			return new ArrayList<>();
		}
	}

	private boolean getserviceBasedLocation(String voyageId) {
		String serviceLocation="";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(BookingRequestQueryUtil.GET_SERVICE_LOCATION_NAME, new Object[] { voyageId });
		for (Map<String, Object> row : rows) {
			serviceLocation = String.valueOf(row.get("company"));
		}
		return serviceLocation.equals("C0003") ? true : false;
	}

	@Override
	public List<LoadingSummaryCorrectionBean> getDepartwiseCAReqdetails(String caNo, String Dept) {
		String query="select * from ( "
				+" select distinct 'L'as reference,C.FC_ADVISE_NO as correctionId,C.LOADING_nO as loadingId,C.INVOICE_NO as correctionInv, "
				+" c.voyage as voyage,C.PORT_SEQUENCE || '-' || C.POL as pol, C.POD_SEQ ||'-'||C.POD as pod,C.FPOD as fpod, "
				+" to_Char(C.sailing_dt,'dd/MM/yyyy hh24:mi') as sailingDate, get_company(C.mlo) as mloName,C.STACK as stack, "
				+" get_Company( C.SLOT) as slotName,get_company( C.SUBSLOT) as subSlot,C.M20 as m20,C.M40 as m40,C.M45 as m45,C.D20 as d20, "
				+" C.D40 as d40,C.D45 as d45,C.R20 as r20,C.R40 as r40,C.OOG20 as OOG20,C.OOG40 as OOG40,C.RI20 as rI20,C.RI40 as rI40,C.MH40 as mH40, "
				+" C.DH40 as DH40,C.RH40 as rH40,  C.DI20 as dI20,C.DI40 as dI40,C.DI45 as dI45,C.MI20 as mI20,C.MI40 as mI40,C.ODO20 as odo20, "
				+" C.ODO40 as odo40 ,C.OOGI20 as oogi20,C.OOGI40 as oogi40,C.IMCO_20 as im20,C.IMCO_40 as im40,C.FLEXI_20 as flexi20, "
				+" C.FLEXI_40 as flexi40,C.TOTAL_WEIGHT as weight,C.OOG_SLOT_LOSS as oogslotLoss,C.WONO AS woNumber,C.shipment as shipment, "  
				+" C.billingTerms as billingTerms,GET_PAYER_SHORTNAME(C.INVOICE_TO)  as invoicetoName,c.Department  "
				+" from CORRECTION_ADVISE C INNER JOIN  correction_advise_detail cad ON cad.fc_advise_no = c.fc_advise_no "  
				+"  where  C.fc_advise_no in ("+caNo+") and c.Department = '"+Dept+"' "
				+" UNION ALL  "
				+" select 'C' as reference,cad.FC_ADVISE_NO as correctionId,'' as loadingId,c.INVOICE_NO as correctionInv, "
				+" cad.voyage as voyage,cad.PORT_SEQUENCE || '-' || cad.POL as pol, cad.POD_SEQ ||'-'||cad.POD as pod,cad.FPOD as fpod, "
				+" to_Char(cad.sailing_dt,'dd/MM/yyyy hh24:mi') as sailingDate, get_company(cad.mlo) as mloName,cad.STACK as stack, "
				+" get_Company( cad.SLOT) as slotName,get_company( cad.SUBSLOT) as subSlot,cad.M20 as m20,cad.M40 as m40,cad.M45 as m45,cad.D20 as d20, "
				+" cad.D40 as d40,cad.D45 as d45,cad.R20 as r20,cad.R40 as r40,cad.OOG20 as OOG20,cad.OOG40 as OOG40,cad.RI20 as rI20,cad.RI40 as rI40,cad.MH40 as mH40, "
				+" cad.DH40 as DH40,cad.RH40 as rH40,  cad.DI20 as dI20,cad.DI40 as dI40,cad.DI45 as dI45,cad.MI20 as mI20,cad.MI40 as mI40,cad.ODO20 as odo20, "
				+" cad.ODO40 as odo40 ,cad.OOGI20 as oogi20,cad.OOGI40 as oogi40,cad.IMCO_20 as im20,cad.IMCO_40 as im40,cad.FLEXI_20 as flexi20, "
				+" cad.FLEXI_40 as flexi40,cad.TOTAL_WEIGHT as weight,cad.OOG_SLOT_LOSS as oogslotLoss,cad.WONO AS woNumber,cad.shipment as shipment, "  
				+" cad.billingTerms as billingTerms,GET_PAYER_SHORTNAME(cad.INVOICE_TO)  as invoicetoName, '' as department "
				+" from CORRECTION_ADVISE C INNER JOIN correction_advise_detail cad ON cad.fc_advise_no = c.fc_advise_no  "
				+" where cad.APPROVED_BY is null and cad.rejected_by is  null "
				+" and cad.fc_advise_no in ("+caNo+") and c.Department = '"+Dept+"' "
				+" )temp order by  reference desc";
		List<LoadingSummaryCorrectionBean> lsDeptrows = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(LoadingSummaryCorrectionBean.class));
		return lsDeptrows;
	}

	@Override
	public List<LoadingSummaryBean> getAllPol(String formCode) {
		List<LoadingSummaryBean> polList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		polList = jdbcTemplate.query(LoadingSummaryQueryUtil.getAllPolList, new BeanPropertyRowMapper<>(LoadingSummaryBean.class),formCode,userDetails.getUserId());
		return polList;
	}

	@Override
	public List<LoadingSummaryBean> getVoyage(String vesselId, String formCode) {
		List<LoadingSummaryBean> vogayeList = new ArrayList<>();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		vogayeList = jdbcTemplate.query(LoadingSummaryQueryUtil.getVoyage, new BeanPropertyRowMapper<>(LoadingSummaryBean.class),vesselId,formCode,userDetails.getUserId());
		return vogayeList;
	}
	
	@Override
	public Boolean checkShiftBooking(LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		Boolean shiftBookingDone = false;
		try{
			shiftBookingDone = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.CHECK_SHIFT_BOOKING_DONE, new Object[] { objLoadingSummaryDTOBean.getVoyage(),objLoadingSummaryDTOBean.getVoyage(),objLoadingSummaryDTOBean.getVoyage(),objLoadingSummaryDTOBean.getVoyage(),objLoadingSummaryDTOBean.getVoyage() }, Boolean.class);

		}catch(Exception e){
			e.printStackTrace();
		}
		return shiftBookingDone;
	}
	
	@Override
	public Boolean checkVoyageStartDate(String voyageId) {
		Boolean voyageAlert = false;
		try{
			voyageAlert = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.CHECK_Voyage_Start_Before_May, new Object[] {voyageId }, Boolean.class);

		}catch(Exception e){
			e.printStackTrace();
		}
		return voyageAlert;
	}
	
	
	@Override
	public List<LoadingSummaryCorrectionBean> getViewCorrectionAdviceDetailsNewDispute(LoadingSummaryResult objPassedParmeters) {
		List<LoadingSummaryCorrectionBean> alLoadingSummaryBean = new ArrayList<>();
		LoadingSummaryCorrectionBean objLoadingSumaryAdviceBean = null;
		String poldtl = "", poddtl = "", fpoddtl = "", polseq = "", podSeq = "";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			List<SelectivityBean> polList =getpolList(objPassedParmeters.getVoyage(),userDetails.isAgent(),userDetails.getUserPortStr(),userDetails.getCompanyCode());
			List<SelectivityBean> podList =getpodList(objPassedParmeters.getVoyage(),userDetails.isAgent(),userDetails.getUserPortStr(),userDetails.getCompanyCode());
			List<SelectivityBean> mloList =getmlo();
			List<SelectivityBean> fpodList = getfpod(userDetails.isAgent(),userDetails.getUserPortStr(),userDetails.getCompanyCode());
			List<SelectivityBean> slotList = getSlotList();
			List<SelectivityBean> subSlotList = getSubSlotList();
			List<SelectivityBean> stackList =getstackDtlList();
			String viewAdvices = correctionAdvicesQueryNewDispute(objPassedParmeters);
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(viewAdvices);
			if (rows.size() != 0) {
				int i=1;
				for (Map<String, Object> row : rows) {
					objLoadingSumaryAdviceBean = new LoadingSummaryCorrectionBean();
					objLoadingSumaryAdviceBean.setIndex(i);
					objLoadingSumaryAdviceBean.setReference(String.valueOf(row.get("reference")));
					objLoadingSumaryAdviceBean.setBlNo(String.valueOf(row.get("blNo")));
					objLoadingSumaryAdviceBean.setDefaultcheckBoxId(false);
					objLoadingSumaryAdviceBean.setCorrectionInv(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("invoice_no"))));
					objLoadingSumaryAdviceBean.setPhcInvoiceNo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("phc_invoice_no"))));
					objLoadingSumaryAdviceBean.setLoadingId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("LOADING_ID"))));
					objLoadingSumaryAdviceBean.setMlo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO"))));
					objLoadingSumaryAdviceBean.setMloName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("MLO_SHORT_NAME"))));
					poldtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POL")));
					polseq = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("PORT_SEQUENCE")));
					poddtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD")));
					podSeq = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD_SEQ")));
					polseq = polseq.replaceAll("\\s", "");
					fpoddtl = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("FPOD")));
					objLoadingSumaryAdviceBean.setPol(polseq + "-" + poldtl);
					objLoadingSumaryAdviceBean.setPod(podSeq+"-"+poddtl);
					objLoadingSumaryAdviceBean.setPodSequence(podSeq);
					objLoadingSumaryAdviceBean.setFpod(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("FPOD"))));
					objLoadingSumaryAdviceBean.setM20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M20"))));
					objLoadingSumaryAdviceBean.setM40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M40"))));
					objLoadingSumaryAdviceBean.setM45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("M45"))));
					objLoadingSumaryAdviceBean.setD20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D20"))));
					objLoadingSumaryAdviceBean.setD40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D40"))));
					objLoadingSumaryAdviceBean.setD45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("D45"))));
					objLoadingSumaryAdviceBean.setR20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("R20"))));
					objLoadingSumaryAdviceBean.setR40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("R40"))));
					objLoadingSumaryAdviceBean.setOOG20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG20"))));
					objLoadingSumaryAdviceBean.setOOG40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG40"))));
					objLoadingSumaryAdviceBean.setrI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RI20"))));
					objLoadingSumaryAdviceBean.setrI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RI40"))));
					objLoadingSumaryAdviceBean.setmH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MH40"))));
					objLoadingSumaryAdviceBean.setDH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DH40"))));
					objLoadingSumaryAdviceBean.setrH40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("RH40"))));
					objLoadingSumaryAdviceBean.setdI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI20"))));
					objLoadingSumaryAdviceBean.setdI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI40"))));
					objLoadingSumaryAdviceBean.setmI20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MI20"))));
					objLoadingSumaryAdviceBean.setmI40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("MI40"))));
					objLoadingSumaryAdviceBean.setdI45(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("DI45"))));
					objLoadingSumaryAdviceBean.setOdo20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("ODO20"))));
					objLoadingSumaryAdviceBean.setOdo40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("ODO40"))));
					objLoadingSumaryAdviceBean.setOogi20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOGI20"))));
					objLoadingSumaryAdviceBean.setOogi40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOGI40"))));
					objLoadingSumaryAdviceBean.setFlexi20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("FLEXI_20"))));
					objLoadingSumaryAdviceBean.setIm20(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("IMCO_20"))));
					objLoadingSumaryAdviceBean.setFlexi40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("FLEXI_40"))));
					objLoadingSumaryAdviceBean.setIm40(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("IMCO_40"))));
					objLoadingSumaryAdviceBean.setOogslotLoss(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("OOG_SLOT_LOSS"))));
					objLoadingSumaryAdviceBean.setWeight(Double.parseDouble(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(row.get("TOTAL_WEIGHT")))));
					objLoadingSumaryAdviceBean.setRemarks(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("REMARKS"))));
					objLoadingSumaryAdviceBean.setWoNumber(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("WO_NO"))));
					objLoadingSumaryAdviceBean.setStack(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("STACK_TYPE"))));
					objLoadingSumaryAdviceBean.setShipment(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SHIPMENT"))));
					objLoadingSumaryAdviceBean.setFlag(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("flag"))));
					objLoadingSumaryAdviceBean.setSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SLOT_CODE"))));
					objLoadingSumaryAdviceBean.setSlotName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SLOT_NAME"))));
					objLoadingSumaryAdviceBean.setSubSlotId(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT"))));
					objLoadingSumaryAdviceBean.setSubSlot(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("SUBSLOT_name"))));
					objLoadingSumaryAdviceBean.setBillingTerms(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("billing_terms"))));
					objLoadingSumaryAdviceBean.setSpecial(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("special"))));
					objLoadingSumaryAdviceBean.setInvoiceTo(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("INVOICE_TO"))));
					objLoadingSumaryAdviceBean.setInvoiceToName(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("invoicetoName"))));
					if(objLoadingSumaryAdviceBean.getReference().equals("B")){
						objLoadingSumaryAdviceBean.setMloList(mloList);
						objLoadingSumaryAdviceBean.setFpodList(fpodList);
						objLoadingSumaryAdviceBean.setPolList(polList);
						objLoadingSumaryAdviceBean.setPodList(podList);
						objLoadingSumaryAdviceBean.setSlotList(slotList);
						objLoadingSumaryAdviceBean.setSubSlotList(subSlotList);
						objLoadingSumaryAdviceBean.setShipmentList(Arrays.asList(shipmentArray));
						objLoadingSumaryAdviceBean.setStackList(stackList);
						objLoadingSumaryAdviceBean.setPayerList(getMloPayerList(objLoadingSumaryAdviceBean.getMlo(),poldtl,fpoddtl,CommonExcelUtils.checkEmptyString(String.valueOf(row.get("LOADING_ID")))));
						Collections.sort(objLoadingSumaryAdviceBean.getShipmentList());
						objLoadingSumaryAdviceBean.setBillingTermsList(Arrays.asList(billingTermsArray));
						Collections.sort(objLoadingSumaryAdviceBean.getBillingTermsList());
						objLoadingSumaryAdviceBean.setSpecialList(Arrays.asList(specialArray));
						Collections.sort(objLoadingSumaryAdviceBean.getSpecialList());
					}
					List<LoadingSummaryCorrectionBean> al=new ArrayList<>();
					objLoadingSumaryAdviceBean.setSubCorrectionReqList(al);
					
					alLoadingSummaryBean.add(objLoadingSumaryAdviceBean);
					i++;
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alLoadingSummaryBean;
	
	}

	
	
	private String correctionAdvicesQueryNewDispute(LoadingSummaryResult objPassedParmeters) {
		String viewQuery;
	

		
		String whereCond = "and lo.voyage_id = '" + objPassedParmeters.getVoyage() + "' and lo.pol = '" + objPassedParmeters.getPol() + "' and trim(lo.PORT_SEQUENCE) ='"+objPassedParmeters.getPolSeq().trim()+"'";

		
		
		if (!("").equals(objPassedParmeters.getPod())) {
			whereCond += whereCond + " and lo.pod ='" + objPassedParmeters.getPod() + "' and trim(lo.POD_SEQ)='"+objPassedParmeters.getPodSeq()+"'";
		}

		if (!("").equals(objPassedParmeters.getSlot())) {
			whereCond += " and lo.SLOT_CODE ='" + objPassedParmeters.getSlot() + "'";
		}

		if (!("").equals(objPassedParmeters.getStack())) {
			whereCond += " and lo.STACK_TYPE ='" + objPassedParmeters.getStack() + "'";
		}
		
		viewQuery =
				"select * from (select 	'A' as reference,si.invoice_no,string_agg(pi.invoice_no,',') as phc_invoice_no,lo.LOADING_ID,lo.MLO,get_company(lo.MLO) AS mlo_short_name,lo.POL,lo.PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45, "
						+ "	lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40,lo.DH40,lo.RH40,lo.DI20,lo.DI40,lo.DI45,lo.MI20,lo.MI40,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40,lo.FLEXI_20,lo.FLEXI_40,BL.bl_no as blNo, "
						+ "	lo.NO_OF_TEUS,lo.TOTAL_WEIGHT,lo.OOG_SLOT_LOSS,lo.REMARKS,lo.WO_NO,lo.IMCO_20	,lo.IMCO_40,lo.STACK_TYPE,lo.SHIPMENT,lo.SLOT_CODE,get_company(lo.SLOT_CODE) AS slot_name "
						+ "	,lo.flag,lo.SUBSLOT,get_company(lo.SUBSLOT) AS SUBSLOT_name,lo.billing_terms,lo.special,lo.INVOICE_TO,GET_PAYER_SHORTNAME(lo.INVOICE_TO)  as invoicetoName "
						+ "	from loading_summary lo INNER JOIN BILL_OF_LADING_HDR BL ON lo.LOADING_ID=BL.LOADING_NO inner join voyage v on v.voyage_id =lo.voyage_id LEFT JOIN SINGLEINVOICE_BL_DTL SI ON SI.BL_NO=BL.BL_NO "
						+ " left join phc_invoice_bl_dtl pi on pi.BL_NO=BL.BL_NO WHERE v.company_wise='C0001' and "
						+ "	lo.loading_id NOT IN (SELECT  LOADING_no FROM correction_advise where status IN ('W','PA') ) and (lo.APPROVED_BY is not null) and lo.book_dtl_id not in (select booking_request_detail.book_dtl_id from (select * from booking_request_detail where book_req_id = (select book_req_id from booking_request_header where voyage_no='"+objPassedParmeters.getVoyage()+"') "
						+ "	) booking_request_detail "
						+ " inner join transhipment_request_detail on transhipment_request_detail.booking_req_dtl_id=booking_request_detail.book_dtl_id "
						+ "inner join booking_request_detail booking_request_details on transhipment_request_detail.transhipment_dtl_id=booking_request_details.transhipment_dtl_id ) and lo.NO_OF_TEUS > 0 "
						+ whereCond 
						+ " group by si.invoice_no,BL.bl_no,lo.LOADING_ID,lo.MLO,get_company(lo.MLO) ,lo.POL,lo.PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45, 	lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40,lo.DH40,lo.RH40,lo.DI20,lo.DI40,lo.DI45,lo.MI20,lo.MI40,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40,lo.FLEXI_20,lo.FLEXI_40, 	lo.NO_OF_TEUS,lo.TOTAL_WEIGHT,lo.OOG_SLOT_LOSS,lo.REMARKS,lo.WO_NO,lo.IMCO_20	,lo.IMCO_40,lo.STACK_TYPE,lo.SHIPMENT,lo.SLOT_CODE,get_company(lo.SLOT_CODE) ,lo.flag,lo.SUBSLOT,get_company(lo.SUBSLOT) ,lo.billing_terms,lo.special,lo.INVOICE_TO,GET_PAYER_SHORTNAME(lo.INVOICE_TO) "
						+ " union all "
						+ "select 	'B' as reference,si.invoice_no,string_agg(pi.invoice_no,',') as phc_invoice_no,lo.LOADING_ID,lo.MLO,get_company(lo.MLO) AS mlo_short_name,lo.POL,lo.PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45, "
						+ "	lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40,lo.DH40,lo.RH40,lo.DI20,lo.DI40,lo.DI45,lo.MI20,lo.MI40,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40,lo.FLEXI_20,lo.FLEXI_40,BL.bl_no as blNo, "
						+ "	lo.NO_OF_TEUS,lo.TOTAL_WEIGHT,lo.OOG_SLOT_LOSS,lo.REMARKS,lo.WO_NO,lo.IMCO_20	,lo.IMCO_40,lo.STACK_TYPE,lo.SHIPMENT,lo.SLOT_CODE,get_company(lo.SLOT_CODE) AS slot_name "
						+ "	,lo.flag,lo.SUBSLOT,get_company(lo.SUBSLOT) AS SUBSLOT_name,lo.billing_terms,lo.special,lo.INVOICE_TO,GET_PAYER_SHORTNAME(lo.INVOICE_TO)  as invoicetoName "
						+ "	from loading_summary lo INNER JOIN BILL_OF_LADING_HDR BL ON lo.LOADING_ID=BL.LOADING_NO inner join voyage v on v.voyage_id =lo.voyage_id  LEFT JOIN SINGLEINVOICE_BL_DTL SI ON SI.BL_NO=BL.BL_NO "
						+ " left join phc_invoice_bl_dtl pi on pi.BL_NO=BL.BL_NO WHERE v.company_wise='C0001' and "
						+ "	lo.loading_id NOT IN (SELECT  LOADING_no FROM correction_advise  where status IN ('W','PA') ) and (lo.APPROVED_BY is not null) and lo.book_dtl_id not in (select booking_request_detail.book_dtl_id from (select * from booking_request_detail where book_req_id = (select book_req_id from booking_request_header where voyage_no='"+objPassedParmeters.getVoyage()+"') "
						+ ") booking_request_detail "
						+ " inner join transhipment_request_detail on transhipment_request_detail.booking_req_dtl_id=booking_request_detail.book_dtl_id "
						+ " inner join booking_request_detail booking_request_details on transhipment_request_detail.transhipment_dtl_id=booking_request_details.transhipment_dtl_id) and lo.NO_OF_TEUS > 0 " 
						+ whereCond
						+" group by si.invoice_no,BL.bl_no,lo.LOADING_ID,lo.MLO,get_company(lo.MLO) ,lo.POL,lo.PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.M20,lo.M40,lo.M45,lo.D20,lo.D40,lo.D45, 	lo.R20,lo.R40,lo.OOG20,lo.OOG40,lo.RI20,lo.RI40,lo.MH40,lo.DH40,lo.RH40,lo.DI20,lo.DI40,lo.DI45,lo.MI20,lo.MI40,lo.ODO20,lo.ODO40 ,lo.OOGI20,lo.OOGI40,lo.FLEXI_20,lo.FLEXI_40, 	lo.NO_OF_TEUS,lo.TOTAL_WEIGHT,lo.OOG_SLOT_LOSS,lo.REMARKS,lo.WO_NO,lo.IMCO_20	,lo.IMCO_40,lo.STACK_TYPE,lo.SHIPMENT,lo.SLOT_CODE,get_company(lo.SLOT_CODE)  ,lo.flag,lo.SUBSLOT,get_company(lo.SUBSLOT) ,lo.billing_terms,lo.special,lo.INVOICE_TO,GET_PAYER_SHORTNAME(lo.INVOICE_TO))temp where invoice_no ='"+objPassedParmeters.getInvoice()+"' order by temp.LOADING_ID,reference";
		return viewQuery;
		
		
	}
	
	
	@Override
	public LoadingSummaryResult getPortSeq(String invoice) {
		LoadingSummaryResult resultBean = new LoadingSummaryResult();
		try {
			if (!("").equals(invoice))
			{
		String BlNo =   jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getBlNo,new Object[] {invoice},String.class);
		String LoadingNo =   jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingNo,new Object[] {BlNo},String.class);
		String polSeq =   jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getPolSeq,new Object[] {LoadingNo},String.class);
		String podSeq =   jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getPodSeq,new Object[] {LoadingNo},String.class);
		resultBean.setPolSeq(polSeq);
		resultBean.setPodSeq(podSeq);
			
			}
//		BlNo = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getBlNo, new object[]{invoice} String.class);
		}
		 catch (DataAccessException e) {
				//LOGGER.error("Error", e);
			}
		return resultBean;
	}

	@Override
	public Boolean checkCAStatus(String correctionId) {
		Boolean checkCAStatus = false;
		try{
			checkCAStatus = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.CHECK__CA_STATUS, new Object[] {correctionId }, Boolean.class);
			//////if checkCAStatus is true then CA is approved///
		}catch(Exception e){
			e.printStackTrace();
		}
		return checkCAStatus;
	}

	@Override
	public boolean checkIsLoadingApproved(String vessel,String voyage,String pol, String pod, String mlo) {
		// TODO Auto-generated method stub
		boolean throwError = false;
		String whereCond = "";
		try{
			if (pod != null && !pod.isEmpty()){
				whereCond += " and pod='"+pod.split("-")[1].trim()+"' and pod_seq ='"+pod.split("-")[0].trim()+"' ";
			}
			if (mlo != null && !mlo.isEmpty()){
				whereCond += " and mlo ='"+mlo+"' ";
			}
			int total = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.GET_VOYAGE_EXISTS_IN_SYNC, new Object[] { voyage }, Integer.class);
			if(total>0){
				int approvedCount = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.GET_LOADING_APPROVED_COUNT + whereCond, new Object[] { voyage, pol.split("-")[1].trim(), pol.split("-")[0].trim()  }, Integer.class);
			if(approvedCount>0){
				throwError = true;
			}else{
				throwError = false;
			}
			}
		}catch(Exception e){
			e.getStackTrace();
		}
		return throwError;
	}

	@Override
	public String getVoyageType(String voyage) {
		String voyageType = "";
		List<Map<String, Object>> rows =null;
		try {
			rows = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.GET_VOYAGE_THIRD_PARTY_TYPE, new Object[] { voyage });
			if (rows.size() != 0) {
				for (Map<String, Object> row : rows) {
					voyageType = CommonExcelUtils.checkEmptyString(String.valueOf(row.get("third_party")));
				}
			}
			if(CommonExcelUtils.checkEmptyString(voyageType).equals("")){
				voyageType = "S";
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error", e);
		}
		return voyageType;
	}
	
	@Override
	public LoadingSummaryCorrectionBean getCorrectionDetailsforMailManual(String caNumber) {
			LoadingSummaryCorrectionBean bean = new LoadingSummaryCorrectionBean();
			bean = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getCADetailsforMailManual,
					new Object[] { caNumber }, new BeanPropertyRowMapper<>(LoadingSummaryCorrectionBean.class));
		return bean;
	}

	
	@Override
	public boolean checkWoNumberExist(String woNumber, String voyageNo) {
		boolean cond = false;
		try {
			int countCheck = jdbcTemplate.queryForObject(LoadingWorkorderQueryutil.get_wo_no_exist_count,
					new Object[] { woNumber, voyageNo }, Integer.class);
			if (countCheck == 0) {
			} else if (countCheck > 0) {
				cond = true;
				String voyageNoinn = jdbcTemplate.queryForObject(LoadingWorkorderQueryutil.get_wo_no_exist_voyage,
						new Object[] { woNumber, voyageNo }, String.class);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return cond;
	}
	
	@Override
	public String getWoNumberExistVoy(String woNumber, String voyage) {
		String voyageOut = "";
		try {
			int countCheck = jdbcTemplate.queryForObject(LoadingWorkorderQueryutil.get_wo_no_exist_count,
					new Object[] { woNumber, voyage }, Integer.class);
			if (countCheck == 0) {
			} else if (countCheck > 0) {
				voyageOut = jdbcTemplate.queryForObject(LoadingWorkorderQueryutil.get_wo_no_exist_voyage,
						new Object[] { woNumber, voyage }, String.class);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return voyageOut;
	}
	
	public Map purchaseQuoteConfirmationMail1New( LoadingSummaryDTOBean objLoadingSummaryDTOBean,int id,UserDetail userDetails){
		List<LoadingSummaryBean> filteredVoyage= new ArrayList<>();
		if(objLoadingSummaryDTOBean.getListLoadingSummary()!=null && objLoadingSummaryDTOBean.getListLoadingSummary().size()>0){
			filteredVoyage = whenFilteringLoadingSummaryList(objLoadingSummaryDTOBean.getListLoadingSummary(),userDetails);
		}else if(objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean()!=null && objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean().size()>0){
			filteredVoyage = whenFilteringLoadingSummaryListCA(objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean());
		}
		String error="";
		boolean isVoyage = false;
		Map<String,String> ldgmp = new HashMap<>();
		Map pqMap = new HashMap<>();
		Set<String> voyageset=new HashSet<>();
		Set<String> errorSet=new HashSet<>();
		for(LoadingSummaryBean pickVoyage :filteredVoyage){
			voyageset.add(pickVoyage.getVoyage()+"~"+pickVoyage.getPortSequence()+"-"+pickVoyage.getPol()+"~"+((id == 0) ? pickVoyage.getPodSequence()+"-"+pickVoyage.getPod() : pickVoyage.getPod()));
		}
		String nwld = "";
		for(LoadingSummaryBean pickVoyage :filteredVoyage){
			if(pickVoyage.getLoadingId()!=null){
				nwld = nwld.isEmpty() ? pickVoyage.getLoadingId() : nwld+","+pickVoyage.getLoadingId() ;
			}
		}
		Boolean frstlgchkflg = checkFirtLgAppr(nwld);
		 if(frstlgchkflg){
			if (voyageset.size() > 0 ) {
				for (String voyagePortDtls : voyageset) {
					String splitVoyagePortDtls[] = voyagePortDtls.split("~");
					isVoyage = purcahseQuoteConfirmation(splitVoyagePortDtls[0]);
					if (isVoyage) {
						Map pqNo = checkPurchaseQuotaionExistOrNotNew(splitVoyagePortDtls[0], splitVoyagePortDtls[1], splitVoyagePortDtls[2]);
						if (pqNo==null || pqNo.isEmpty() ) {
							errorSet.add("Purchase Quote is not available for POL : " + splitVoyagePortDtls[1].substring(splitVoyagePortDtls[1].indexOf("-") + 1)
									+ " , POD :" + splitVoyagePortDtls[2].substring(splitVoyagePortDtls[2].indexOf("-") + 1) + "<br>");
						}else{
							pqMap.put(voyagePortDtls, pqNo);
							ldgmp.putAll(pqNo);
						}
					}
				}
				
				if(isVoyage){
					if(objLoadingSummaryDTOBean.getListLoadingSummary()!=null && objLoadingSummaryDTOBean.getListLoadingSummary().size()>0){
						for(LoadingSummaryBean obj :objLoadingSummaryDTOBean.getListLoadingSummary()){
							if(obj.getDefaultcheckBoxId()){
								boolean chk =false;
								for ( Entry<String, String> ent : ldgmp.entrySet()) {
									if(ent.getKey().equals(obj.getLoadingId())){
										chk =true;
										break;
									}
						        }
								if(chk==false){
									errorSet.add("Purchase Quote is not available for Loading : " + obj.getLoadingId()+ "<br>");
									break;
								}
							}
						}
					}else if(objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean()!=null && objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean().size()>0){
						for(LoadingSummaryCorrectionBean obj :objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean()){
							if(obj.getReference().equalsIgnoreCase("C")){
								boolean chk =false;
								if(obj.getLoadingId()!=null && !obj.getLoadingId().isEmpty()){
									for ( Entry<String, String> ent : ldgmp.entrySet()) {
										if(ent.getKey().equals(obj.getLoadingId())){
											chk =true;
											break;
										}else if(ent.getKey()==null || ent.getKey().isEmpty()){
											chk =true;
											break;
										}
							        }
								}else if(obj.getLoadingId()==null || obj.getLoadingId().isEmpty()){
									 chk =true;
								}
								
								if(chk==false){
									errorSet.add("Purchase Quote is not available for Loading : " + obj.getLoadingId()+ "<br>");
									break;
								}
							}
						}
					}
				}
			}
		}else{
			errorSet.add("Selected T/S loadings first leg is not approved still! for the loadings<br>"+getFirtLgAppr(nwld));
		} 
		
		for(String s : errorSet){
			error +=s;	
		}
		pqMap.put("error", error);
	return pqMap;
	}
	
	private List<LoadingSummaryBean> whenFilteringLoadingSummaryList(List<LoadingSummaryBean> listfullyobjectLoadingSummaryval,UserDetail userDetails){
		List<LoadingSummaryBean> alResult=new ArrayList<>();
		for(LoadingSummaryBean objLoadingBean :listfullyobjectLoadingSummaryval){
			if(objLoadingBean.getDefaultcheckBoxId()){
				if( (objLoadingBean.getBillingTerms()!=null && !objLoadingBean.getBillingTerms().equalsIgnoreCase("Not to be Invoiced")) || (userDetails.getUserId().matches("E046|E367|M001") && objLoadingBean.getBillingTerms()!=null && objLoadingBean.getBillingTerms().equalsIgnoreCase("Not to be Invoiced")) ){
					alResult.add(objLoadingBean);					
				}else{
					objLoadingBean.setDefaultcheckBoxId(false);
				}
			}
		}
		return alResult;
	}
	
	private List<LoadingSummaryBean> whenFilteringLoadingSummaryListCA(List<LoadingSummaryCorrectionBean> listfullyobjectLoadingSummaryval){
		List<LoadingSummaryBean> alResult=new ArrayList<>();
		for(LoadingSummaryCorrectionBean objLoadingBean :listfullyobjectLoadingSummaryval){
			if(objLoadingBean.getReference().equalsIgnoreCase("C")){
				LoadingSummaryBean bn = new LoadingSummaryBean();
				bn.setVoyage(objLoadingBean.getVoyage());
				bn.setPol(objLoadingBean.getPol() );
				bn.setPod(objLoadingBean.getPod() );
				alResult.add(bn);	
			}
		}
		return alResult;
	}

	@Override
	public boolean insertFiles(String crId, String filename, String path) {
		// TODO Auto-generated method stub
		boolean isSuccess = false;
		try {
			int value = jdbcTemplate.update(LoadingSummaryQueryUtil.INSERT_FILES, new Object[] { crId,  path ,filename});
			
			if(value > 0) {
				isSuccess = true;
			}
			
		} catch (Exception se) {
			se.printStackTrace();
			isSuccess = false;
			throw se;
		}
		return isSuccess;
	}

	@Override
	public String getcorrectionId(String crId) {
		// TODO Auto-generated method stub
		String correctionId = "";
		try {
			correctionId = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getcorrectionId,new Object[] {crId},String.class);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return correctionId;
	}

	@Override
	public List<Map<String, Object>> checkTsTHCRateAvailablity(String voyageId) {
		List<Map<String, Object>> list = new ArrayList<>();
		try {
			list = jdbcTemplate.queryForList(LoadingSummaryQueryUtil.getLoadingWisTsTHCAvailability, new Object[] { voyageId });
		}catch(Exception e) {
			e.printStackTrace();
		}
		return list;
	}

	@Override
	public void addTdrDelayedApprovalDetails(LoadingSummaryDTOBean loadingSummaryDTOBean, String approvedUserId) {
		try {
						
			int rowsAffected = jdbcTemplate.update(LoadingSummaryQueryUtil.ADD_TDR_DELAYED_APPROVAL, approvedUserId, loadingSummaryDTOBean.getReason(), loadingSummaryDTOBean.getExceededLoadingIds());
			
		} catch(Exception e) {
			e.printStackTrace();
		}		
	}

	@Override
	public List<LoadingSummaryBean> getViewAddNILLoadingSummary(String vessel, String voyage, String pol, String polSeq, String pod, String slot, String stack, String mloName) {
		List<LoadingSummaryBean> alLoadingSummaryBean = new ArrayList<>();
		String poldtl = "", poddtl = "", polseq = "";
		LoadingSummaryBean objLoadingSummaryBean = null;
		try {

			objLoadingSummaryBean = new LoadingSummaryBean();
			objLoadingSummaryBean.setDefaultcheckBoxId(true);
			objLoadingSummaryBean.setBookingReqId("");
			objLoadingSummaryBean.setBookDetailId("");
			objLoadingSummaryBean.setBookingDate("");
			objLoadingSummaryBean.setSectorId("");
			objLoadingSummaryBean.setRotationNo("");
			objLoadingSummaryBean.setTranshipmentdtlId("");
			objLoadingSummaryBean.setSlotId("");
			objLoadingSummaryBean.setSlotName("");
			objLoadingSummaryBean.setMlo("C02622");
			objLoadingSummaryBean.setMloName("NIL LOAD CUST");
			poldtl = pol;
			polseq = polSeq;
			poddtl = pod;
			polseq = polseq.replaceAll("\\s", "");
			objLoadingSummaryBean.setPol(polseq + "-" + poldtl);
			objLoadingSummaryBean.setPod(poddtl);
			objLoadingSummaryBean.setPodSequence("");
			objLoadingSummaryBean.setFpod("");

			objLoadingSummaryBean.setFlag("0");
			objLoadingSummaryBean.setM20(0);
			objLoadingSummaryBean.setM40(0);
			objLoadingSummaryBean.setM45(0);
			objLoadingSummaryBean.setD20(0);
			objLoadingSummaryBean.setD40(0);
			objLoadingSummaryBean.setD45(0);
			objLoadingSummaryBean.setR20(0);
			objLoadingSummaryBean.setR40(0);
			objLoadingSummaryBean.setOOG20(0);
			objLoadingSummaryBean.setOOG40(0);
			objLoadingSummaryBean.setrI20(0);
			objLoadingSummaryBean.setrI40(0);
			objLoadingSummaryBean.setmH40(0);
			objLoadingSummaryBean.setDH40(0);
			objLoadingSummaryBean.setrH40(0);
			objLoadingSummaryBean.setdI20(0);
			objLoadingSummaryBean.setdI40(0);

			objLoadingSummaryBean.setdI45(0);

			objLoadingSummaryBean.setmI20(0);
			objLoadingSummaryBean.setmI40(0);
			objLoadingSummaryBean.setOdo20(0);
			objLoadingSummaryBean.setOdo40(0);
			objLoadingSummaryBean.setOogi20(0);
			objLoadingSummaryBean.setOogi40(0);

			objLoadingSummaryBean.setFlexi20(0);
			objLoadingSummaryBean.setIm20(0);
			objLoadingSummaryBean.setFlexi40(0);
			objLoadingSummaryBean.setIm40(0);
			objLoadingSummaryBean.setOogslotLoss(0);
			objLoadingSummaryBean.setTotalTues(0);
			objLoadingSummaryBean.setWeight(0);
			objLoadingSummaryBean.setREMARKS("Manual NIL Loading");
			objLoadingSummaryBean.setWoNumber("");
			objLoadingSummaryBean.setStack("");
			objLoadingSummaryBean.setInvoiceTo("");
			objLoadingSummaryBean.setImCharge("");
			objLoadingSummaryBean.setShipment("");
			objLoadingSummaryBean.setApprovedBy("");
			objLoadingSummaryBean.setTotal20(0);
			objLoadingSummaryBean.setTotal40(0);
			objLoadingSummaryBean.setSubSlotId("");
			objLoadingSummaryBean.setSubSlot("");
			objLoadingSummaryBean.setSpecial("");
			objLoadingSummaryBean.setExvoyage("");
			objLoadingSummaryBean.setBookingStatus("");
			objLoadingSummaryBean.setShipper("");
			objLoadingSummaryBean.setBillingTerms("");
			alLoadingSummaryBean.add(objLoadingSummaryBean);

		} catch (DataAccessException e) {
			e.printStackTrace();
		}

		return alLoadingSummaryBean;
	}

	@Override
	@Transactional
	public LoadingSummaryResult insertNILLoadingSummary(LoadingSummaryDTOBean objLoadingSummaryDTOBean, LoadingSummaryBean listLoadingSummarybean, String blgenerated,
			String exVoyage, String userId) {
		LoadingSummaryResult objInsResult = new LoadingSummaryResult();
		boolean isSucces = false;
		String loadingid = "";
		String shipper= "";
		int polSequence = 0, podSequence = 0;
		String pol = "", pod = "", fpod = "";
		int value = 0;
		String todayDateString;
		java.sql.Timestamp timeStampDate;
		try {

			// insert into Loading table
			String sailingDate = objLoadingSummaryDTOBean.getSailingDate();

			loadingid = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getAutoGenerateLoadingId, String.class);
			String voyageId = objLoadingSummaryDTOBean.getVoyage();
			String pollist[] = objLoadingSummaryDTOBean.getPol().split("-");
			polSequence = Integer.parseInt(pollist[0]);
			pol = pollist[1];
			
			String podlist[] = listLoadingSummarybean.getPod().split("-");
			podSequence = Integer.parseInt(podlist[0]);
			pod = podlist[1];

			fpod = listLoadingSummarybean.getFpod();
			String slotCode = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_SlOT_CODE, new Object[] { listLoadingSummarybean.getSlotId() },String.class);
			String mlo = listLoadingSummarybean.getMlo();
			int m20 = listLoadingSummarybean.getM20();
			int m40 = listLoadingSummarybean.getM40();
			int m45 = listLoadingSummarybean.getM45();
			int d20 = listLoadingSummarybean.getD20();
			int d40 = listLoadingSummarybean.getD40();
			int d45 = listLoadingSummarybean.getD45();
			int r20 = listLoadingSummarybean.getR20();
			int r40 = listLoadingSummarybean.getR40();
			int oog20 = listLoadingSummarybean.getOOG20();
			int oog40 = listLoadingSummarybean.getOOG40();
			int ri20 = listLoadingSummarybean.getrI20();
			int ri40 = listLoadingSummarybean.getrI40();
			int mh40 = listLoadingSummarybean.getmH40();
			int dh40 = listLoadingSummarybean.getDH40();
			int rh40 = listLoadingSummarybean.getrH40();
			int di20 = listLoadingSummarybean.getdI20();
			int di40 = listLoadingSummarybean.getdI40();
			
			int di45 = listLoadingSummarybean.getdI45();
			
			int mi20 = listLoadingSummarybean.getmI20();
			int mi40 = listLoadingSummarybean.getmI40();
			
			int odo20 = listLoadingSummarybean.getOdo20();
			int odo40 = listLoadingSummarybean.getOdo40();
			int oogi20 = listLoadingSummarybean.getOogi20();
			int oogi40 = listLoadingSummarybean.getOogi40();
			
			int flexi20 = listLoadingSummarybean.getFlexi20();
			int flexi40 = listLoadingSummarybean.getFlexi40();
			double weight = listLoadingSummarybean.getWeight();
			int oogsl = listLoadingSummarybean.getOogslotLoss();
			String remarks = listLoadingSummarybean.getREMARKS();
			String wo = listLoadingSummarybean.getWoNumber();
			int IM20 = listLoadingSummarybean.getIm20();
			int IM40 = listLoadingSummarybean.getIm40();
			String stack = CommonExcelUtils.returnEmptyNull(listLoadingSummarybean.getStack());
			String inCharge = listLoadingSummarybean.getImCharge();
			String invoiceTo = listLoadingSummarybean.getInvoiceTo();
			String shipment = listLoadingSummarybean.getShipment();
			String flag = listLoadingSummarybean.getFlag();
			String subSlot = jdbcTemplate.queryForObject(BookingRequestQueryUtil.GET_SUB_SlOT_CODE, new Object[] { listLoadingSummarybean.getSubSlotId() },String.class);
			String special = listLoadingSummarybean.getSpecial();
			int totTues = ((m20 + d20 + r20 + oog20 + oogsl + ri20 + flexi20 + IM20) + ((m40 + m45 + d40 + d45 + r40 + oog40 + ri40 + flexi40 + IM40) * 2));
			int totMoves = m20 + m40  + m45 + d20 + d40 + d45 + r20 + r40 + oog20 +oog40 + ri20 + ri40 + flexi20 +flexi40 + IM20 + IM40;
			String bilTerms=listLoadingSummarybean.getBillingTerms();
			
			if ("BA1000".equalsIgnoreCase(slotCode.trim())){
				shipper = mlo;
			}else{
				shipper = "BA1000";
			}
			
			//Booking Creation START
			
			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_BOOKING_DETAIL_ROWID ,new Object[]{pol, pod});
			
			
			
			String bookingDetailId = (String) bookingReq.get("bookingDetailId");
			
			String bookingRequestNo = jdbcTemplate.queryForObject(BookingRequestQueryUtil.getBookReqId,new Object[] {voyageId},String.class);
			
			if(bookingRequestNo != null && !bookingRequestNo.isEmpty()) {
			
//				bookingRequestNo = generateBookingRequestNo();
//				Object[] params = new Object[] { bookingRequestNo, jdbcTemplate.queryForObject("select vessel_id from voyage where voyage_Id = '"+voyageId+"'",new Object[] {},String.class), voyageId, 
//						jdbcTemplate.queryForObject("select sector_id from voyage where voyage_Id = '"+voyageId+"'",new Object[] {},String.class), "BOOKING", "A", userId, 0 };
//				
//				int row = jdbcTemplate.update(BookingRequestQueryUtil.INSERT_BOOKING_REQUEST_HEADER, params);
//				new BookingLog().logBookingHeader(params, row, userlogDao, auditLogDao);
//				
//			}
			
			System.out.println("Book_Req_no -- "+bookingRequestNo);
			System.out.println("Book_Dtl_no -- "+bookingDetailId);
			
			int im51 = 1;

			Object[] paramsDtl2 = new Object[] { bookingDetailId, bookingRequestNo, mlo, pol, pod, fpod, slotCode, subSlot, m20, m40, m45, d20,
					d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, di45, mi20, mi40, odo20, odo40,oogi20, oogi40, flexi20, flexi40, totTues,
					weight, oogsl, remarks, wo, IM20, IM40, stack, inCharge, invoiceTo, shipment, "P", flag, shipper, userId,
					polSequence, podSequence, special, im51,bilTerms };
			
			int rowDtl = jdbcTemplate.update(BookingRequestQueryUtil.INSERT_BOOKING_REQUEST_DETAIL_NIL, paramsDtl2);
			
			jdbcTemplate.update(BookingRequestQueryUtil.UPDATE_MODE_BOOKING_REQUEST_DETAIL, new Object[] {"I",bookingDetailId});
			
			//Booking Creation END
			
			//LOADING CREATION START
			
			System.out.println("Loading_no -- "+loadingid);
			System.out.print("Check --- m20-"+m20+",m40-"+m40+",m45-"+m45+",d20-"+d20+",d40-"+d40+",d45-"+d45+",r20-"+r20+",r40-"+r40+",oog20-"+oog20+",oog40-"+oog40+",ri20-"+ri20+",ri40-"+ri40+",mh40-"+mh40+",dh40-"+dh40+",rh40-"+rh40+",di20-"+di20+",di40-"+di40+",di45-"+di45+",mi20-"+mi20+",mi40-"+mi40+",odo20-"+odo20+",odo40-"+odo40+",oogi20-"+oogi20+",oogi40-"+oogi40+",flexi20-"+flexi20+",flexi40-"+flexi40+",totTues-"+totTues+",weight-"+weight+",oogsl-"+oogsl+",IM20-"+IM20+",IM40-"+IM40+",totMoves-"+totMoves);
					 
			Object[] paramsDtl = new Object[] { loadingid,bookingDetailId, voyageId, CommonUtil.stringToSqlDateTimestamp(sailingDate,CommonUtil.DISPLAY_DATE_TIME_FORMAT_HH), mlo, pol, polSequence, pod, podSequence, fpod, m20, m40,
					m45, d20, d40, d45, r20, r40, oog20, oog40, ri20, ri40, mh40, dh40, rh40, di20, di40, di45, mi20, mi40,odo20,odo40,oogi20,oogi40, flexi20, flexi40, totTues,
					weight, oogsl, remarks, null, IM20, IM40, stack, null, null, null, shipper, blgenerated, null, slotCode, userId,
					null, subSlot, null,totMoves,null};
			
			value = jdbcTemplate.update(LoadingSummaryQueryUtil.SInsertLoadingSummary, paramsDtl);
			
			//LOADING CREATION END
			
			if (value != 0) {				

				// BL GENERATION START
								
				String blNo = getBlNo(pol,pod);

				System.out.println("bl_no -- "+blNo);
				
				String vessel = jdbcTemplate.queryForObject(PHCInvoiceNewQueryUtil.sGetVesselId,new Object[]{objLoadingSummaryDTOBean.getVoyage()},String.class);
				String voyage = objLoadingSummaryDTOBean.getVoyage();
				String pot = "";
				String mloName = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.get_MLO_Name, new Object[] { mlo }, String.class);
				String consignee = mloName;
				String notifyParty = consignee;
				String delivery = "";
				String freightPaidAt = "";
				int total = totTues;
				
				String goodsDesciption = remarks;
				
				int[] typesDtl = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.INTEGER, Types.VARCHAR,
						Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR };
				
				Object[] paramsDtl1 = new Object[] { blNo, loadingid, mlo, shipper, consignee, voyage, pol, pod, pot, fpod, delivery, freightPaidAt,
						notifyParty, total, goodsDesciption, weight, voyage, userId, vessel,loadingid };
				
				value = jdbcTemplate.update(LoadingSummaryQueryUtil.sGenerateBill, paramsDtl1, typesDtl);

				// BL GENERATION END
				
				//APPROVAL OF BOOKING AND LOADING
				
				final LoadingSummaryBean oldObject = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingSummaryDetails,
						new Object[] { loadingid }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
				
				///////////-------------------<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>-----------------------/////////////
				
				isSucces = updateBookingRequstdtl(bookingDetailId);		
				jdbcTemplate.update(LoadingSummaryQueryUtil.sApproveLoading, new Object[] { userId,loadingid});
				
				/////////// -------------------<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>-----------------------/////////////
				
				final LoadingSummaryBean newObject = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.getLoadingSummaryDetails,
						new Object[] { loadingid }, new BeanPropertyRowMapper<>(LoadingSummaryBean.class));

				UserLog userLog = userlogDao.userLogForUpdate(oldObject, newObject, loadingid, userId);
				auditLogDao.auditLogForUpdate(oldObject, newObject, userLog, loadingid);
				
				objInsResult.setSuccess(isSucces);
			}
			}else {
				objInsResult.setSuccess(false);
				objInsResult.setMessage("NO Booking available for this Voyage in the system! NIL Loading Can't be add..!");
			}

		} catch (Exception e) {
			e.printStackTrace();
			objInsResult.setSuccess(false);
		}
		return objInsResult;
	}

//	private String generateBookingRequestNo() {
//
//		String bookingRequestNoValue = "";
//
//		try {
////			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//			Map bookingReq = jdbcTemplate.queryForMap(BookingRequestQueryUtil.GET_BOOKING_REQUEST_ROWID);
//			bookingRequestNoValue = (String) bookingReq.get("BookingRequestId");
//
//		} catch (EmptyResultDataAccessException e) {
//
//		} catch (Exception sqle) {
//			sqle.printStackTrace();
//
//		}
//		return bookingRequestNoValue;
//	}

	@Override
	public String checkForNIL_Loadings(List<LoadingSummaryBean> listLoadingSummary, UserDetail userDetails,
			String voyage) {
		// TODO Auto-generated method stub
		String error = "";
		String pol[] = null;
		String pod[] = null;
		boolean checklastport = false;
		LoadingSummaryBean newBean = new LoadingSummaryBean();
		try {
			
			newBean = listLoadingSummary.get(0);
			
			if (newBean.getPol() != null && !newBean.getPol().isEmpty()) {
				pol = newBean.getPol().trim().split("-");
			}
			if (newBean.getPod() != null && !newBean.getPod().isEmpty()) {
				pod = newBean.getPod().trim().split("-");
			}
			
			// Check for availability of Loadings in the system for the voyage and the POL

			@SuppressWarnings("deprecation")
			int loadcount = jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.getLoadCount, voyage, pol[1], pol[0]);

			if (loadcount != 0) {
				error = "Loadings are already available for this Voyage and POL, NIL loadings are not allowed to add.";
			}
			
			if(error.isEmpty()) {
			
			// Check for Duplication NIL Loading with respect to POL - POD - FPOD
			@SuppressWarnings("deprecation")
			int count = jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.getNILCount,voyage,pol[1],pol[0],pod[1],pod[0],newBean.getFpod());
			
			if(count != 0) {
				error = "NIL Loading already available for the same Voyage,POL,POD and FPOD";
			}
			
			// Check for OFF hire with respect to Voyage and the POL ( only applicable for the last port in the voyage without next voyage flag check )
			
			if(error.isEmpty()) {
				
				int countcheck = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.last_port_check,new Object[] {pol[0],voyage},Integer.class);
				
				if(countcheck == 1) {
					
					@SuppressWarnings("deprecation")
					int offhireCount = jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.getOffHireCount,voyage,pol[1],pol[0]);
					
					if(offhireCount > 0) {
						error = "Off Hire is already available in the system..! Don't need to add the NIL loading in the system for this Last port " + newBean.getPol();
					}else {
						error = "Off Hire is not available in the system for this voyage and the port.. Please add inorder to avoid disputes at the time of voyage closing and Don't need to add the NIL loading in the system for this Last port " + newBean.getPol();
					}				
					
				}
				
			}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return error;
	}

	@Override
	public String getOffHireCheck(String voyage, String pol, String polSeq) {
		// TODO Auto-generated method stub
		String error = "";
		boolean checklastport = false;
		try {

			// Check for OFF hire with respect to Voyage and the POL ( only applicable for
			// the last port in the voyage without next voyage flag check )

			if (error.isEmpty()) {

				int count = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.last_port_check,
						new Object[] { polSeq, voyage }, Integer.class);

				if (count == 1) {

					@SuppressWarnings("deprecation")
					int offhireCount = jdbcTemplate.queryForInt(LoadingSummaryQueryUtil.getOffHireCount, voyage, pol,
							polSeq);

					if (offhireCount > 0) {
						error = "Off Hire is already available in the system..! Don't need to add the NIL loading in the system for this Last port "
								+ polSeq + "-" + pol;
					} else {
						error = "Off Hire is not available in the system for this voyage and the port.. Please add inorder to avoid disputes at the time of voyage closing and Don't need to add the NIL loading in the system for this Last port "
								+ polSeq + "-" + pol;
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return error;
	}

	@Override
	public String checkSailing_date(LoadingSummaryDTOBean objLoadingSummaryDTOBean) {
		// TODO Auto-generated method stub
		String error = "";
		try {
			
			String [] pol = objLoadingSummaryDTOBean.getPol().split("-");

			if((jdbcTemplate.queryForObject("select activity_code from voyage where voyage_id = '"+objLoadingSummaryDTOBean.getVoyage()+"'",String.class)).matches("A0004|A0014")) {

				int count = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.sailing_date_check,
						new Object[] { objLoadingSummaryDTOBean.getVoyage(),pol[1],pol[0],objLoadingSummaryDTOBean.getSailingDate()  }, Integer.class);

				if (count > 0) {

						error = "Sailing date does not matches with the system for the port " + objLoadingSummaryDTOBean.getPol() + " please verify..!";

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return error;
	}

	@Override
	@Transactional
	public boolean isProformaAllocated(String BookDtlId) {
		boolean updatecount=false;
		try {
			updatecount = jdbcTemplate.queryForObject(LoadingSummaryQueryUtil.GET_PRIORLOADING_ALLOCATE_CHECK, new Object[] { BookDtlId }, Boolean.class);
		}catch(Exception e) {
			e.printStackTrace();
		}
		return updatecount;
	}
	
}