package com.feedertech.finance.controlscreen.tariff.agencytariff;

import java.io.File;
import java.io.IOException;
import java.nio.file.DirectoryNotEmptyException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import javax.sql.DataSource;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class AgencyTariffDAOImpl implements AgencyTariffDAO {
	//private final static Logger LOGGER = LoggerFactory.getLogger(AgencyTariffDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	ExportLogDAO exportdao;

	@Autowired
	UserLogDAO userlogDao;

	
	// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
	//test

	@Override
	public List<AgencyTariffBean> getAgencyTariffList(int limit, int offset) throws CustomException {
		try {
			// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			//List<AgencyTariffBean> lAgencyTariffBean = jdbcTemplate.query(AgencyTariffQueryUtil.sGetAgencyTariffValues, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
			
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
			List<AgencyTariffBean> lAgencyTariffBean = jdbcTemplate.query(AgencyTariffQueryUtil.GET_AGENCY_TARIFF_VALUES_BY_USER, new Object[] { userDetails.getUserId() }, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
			
			auditLogDao.auditLogForInsertList(new Object(), "F0201", "", "LIST");
			return lAgencyTariffBean;
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}

	}

	@Override
	public AgencyTariffResultBean getvoyage(String serviceId) {
		AgencyTariffResultBean voyageList = new AgencyTariffResultBean();
		List lBookingRequest = new ArrayList();
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			lBookingRequest = jdbcTemplate.query(AgencyTariffQueryUtil.getVoyageQuery, new BeanPropertyRowMapper<>(AgencyTariffBean.class), new Object[] { serviceId });
			voyageList.setVoyageList(lBookingRequest);
			voyageList.setMessage("success");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in voyage", e);
		}
		return voyageList;
	}

	@Override
	public AgencyTariffResultBean getPol() {
		
		AgencyTariffResultBean polList = new AgencyTariffResultBean();
		List lPolRequest = new ArrayList();
		// JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		try {
			lPolRequest = jdbcTemplate.query(AgencyTariffQueryUtil.getPOLQuery, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
			polList.setPolList(lPolRequest);
			polList.setMessage("success");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in POL", e);
		}
		return polList;
	}

	@Override
	public AgencyTariffResultBean getService() {
		
		AgencyTariffResultBean serviceList = new AgencyTariffResultBean();
		List lServiceRequest = new ArrayList();
		List avgServiceList = new ArrayList();
		List linelist = new ArrayList();
		try {
			lServiceRequest = jdbcTemplate.query(AgencyTariffQueryUtil.getServiceQuery, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
			avgServiceList = jdbcTemplate.query(AgencyTariffQueryUtil.getAvgServiceQuery, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
			linelist =  jdbcTemplate.query(AgencyTariffQueryUtil.getLineQuery, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
			serviceList.setServiceList(lServiceRequest);
			serviceList.setAvgServiceList(avgServiceList);
			serviceList.setLineList(linelist);
			serviceList.setMessage("success");

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Service", e);
		}
		return serviceList;
	}

	@Override
	public AgencyTariffResultBean getCurrency() {
		
		AgencyTariffResultBean currencyList = new AgencyTariffResultBean();
		List lCurrencyRequest = new ArrayList();
		try {
			lCurrencyRequest = jdbcTemplate.query(AgencyTariffQueryUtil.getCurrency, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
			currencyList.setCurrencyList(lCurrencyRequest);
			currencyList.setMessage("success");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in currency", e);
		}
		return currencyList;
	}

	@Override
	public AgencyTariffResultBean getAgentName() {
		
		AgencyTariffResultBean agentNameList = new AgencyTariffResultBean();
		List lAgentName = new ArrayList();
		try {
			lAgentName = jdbcTemplate.query(AgencyTariffQueryUtil.getMloQuery1, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
			agentNameList.setAgentNameList(lAgentName);
			agentNameList.setMessage("success");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Mlo", e);
		}
		return agentNameList;
	}

	@Override
	public boolean deleteAgencyTatiffDetail(int agentCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		// int val = 1;

		boolean isDeleted = false;
		try {
			AgencyTariffBean oldAgencyTariffBean = editAgencyTariff(agentCode);
			//jdbcTemplate.update(AgencyTariffQueryUtil.deletePol, agentCode);
			jdbcTemplate.update(AgencyTariffQueryUtil.deleteMloCodes, agentCode);
			jdbcTemplate.update(AgencyTariffQueryUtil.deleteSlotCodes, agentCode);
			jdbcTemplate.update(AgencyTariffQueryUtil.deleteExtraCharges, agentCode);
			jdbcTemplate.update(AgencyTariffQueryUtil.deleteAgencyTariffDetail, agentCode);
			isDeleted = true;
			UserLog userLog = userlogDao.userLogForDelete(oldAgencyTariffBean, String.valueOf(agentCode), userDetails.getUserId());
			auditLogDao.auditLogForDelete(oldAgencyTariffBean, userLog, null);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in deleteCompanyDetail", e);
		}

		return isDeleted;
	}

	@Override
	public boolean CheckAgfDateRange(AgencyTariffBean objAgencyTariffBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		boolean isDeleted = false;
		try {
			Integer count=0;
			String query =" select count(*)::text as cnt  from agency_tariff where active='Y' and nullif(name_of_agent,'') is not null"
					+ "  and port='"+objAgencyTariffBean.getPol()+"' "
					+ " and  ( to_date('"+objAgencyTariffBean.getEffectiveDate()+"','dd/mm/yyyy')  between effective_from and effective_to  or "
					+ " to_date('"+objAgencyTariffBean.getEffectiveToDate()+"','dd/mm/yyyy')  between effective_from and effective_to )";
		 
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query);
			for (Map row : rows1) {
				System.out.println("value" + Integer.parseInt((String) row.get("cnt")));
				count= Integer.parseInt((String) row.get("cnt"));
					}
			
			if(count == 0){
			isDeleted = true;
			}
		 

		} catch (DataAccessException e) {
			//LOGGER.error("Error in CheckAgfDateRange", e);
		}

		return isDeleted;
	}

	public String checkNullString(String value) {
		try {
			value = value == null || value.equals("null") ? "" : value.trim();
		} catch (Exception e) {

			return value;
		}

		return value;
	}
	
	public String checkNullStringReturnZero(String value) {
		try {
			value = value == null || value.equals("null") ? "0" : value.trim();
		} catch (Exception e) {

			return value;
		}

		return value;
	}
	
	@Override
	public AgencyTariffResultBean addAgencyTariff(AgencyTariffBean objAgencyTariffBean) {
		
		AgencyTariffResultBean objBean = new AgencyTariffResultBean();
		boolean issucces = false;
		Integer agencyTariffId = 0;
		try {

			/*List<Map<String, Object>> rows = jdbcTemplate.queryForList(AgencyTariffQueryUtil.selectMlo, new Object[] { objAgencyTariffBean.getAgencyTariffId()});
			for (Map row : rows) {
				System.out.println("value" + row);
				jdbcTemplate.update(AgencyTariffQueryUtil.DIABLE_AGENCY_TARIFF, new Object[] { objAgencyTariffBean.getAgencyTariffId() });
			}
			
			String getMaxSeq= " select max(agency_tariff_id)::text  agency_tariff_id from agency_tariff where port='"+ objAgencyTariffBean.getPol()+"' ";
			String val = jdbcTemplate.queryForObject(getMaxSeq, String.class);
			if(!"".equalsIgnoreCase(checkNullString(val))){
				jdbcTemplate.update(AgencyTariffQueryUtil.DIABLE_AGENCY_TARIFF, new Object[] { Integer.parseInt(val) });
			}*/
			
			String NAME_OF_AGENT = objAgencyTariffBean.getAgentId();
			String AGENT_ADDRESS = objAgencyTariffBean.getAgentAddress();
			String SECTOR_CODE = objAgencyTariffBean.getService();
			String VOYAGE = objAgencyTariffBean.getVoyage();
			String PORT = objAgencyTariffBean.getPol();
			String CURRENCY_CODE = objAgencyTariffBean.getCurrency();
			String TRANSHIPMENT_CURRENCY_CODE = objAgencyTariffBean.getTranshipmentCurrency(); // NEWLY ADDED BY SUNDAR
			String MANAGING_OFFICE = objAgencyTariffBean.getPrincipal();
			String AGREEMENT_PERIOD = objAgencyTariffBean.getAgreePeriod();
			String INDEFINITE_DATE = objAgencyTariffBean.getEffectiveDate();
			String NOTICE_PERIOD = objAgencyTariffBean.getNoticePeriod();
			String TERMS_OF_PAYMENT = objAgencyTariffBean.getPaymentTerms().trim();
			String VESSEL_ATTEN_FEES_SSF = objAgencyTariffBean.getAttendanceFeesSSF();
			String VESSEL_ATTEN_FEES_NON_SSF = objAgencyTariffBean.getAttendanceFeesNonSSF();
			String SUPERVISION_FEES_SSF = objAgencyTariffBean.getSupervisionFeesSSF(); // NEWLY ADDED BY SUNDAR
			String SUPERVISION_FEES_NON_SSF = objAgencyTariffBean.getSupervisionFeesNonSSF(); // NEWLY ADDED BY SUNDAR
			String GST_SSF = objAgencyTariffBean.getGstSSF(); // NEWLY ADDED BY SUNDAR
			String GST_NON_SSF = objAgencyTariffBean.getGstNonSSF(); // NEWLY ADDED BY SUNDAR
			String DARDANELLES_IN_SSF = objAgencyTariffBean.getDardanellesInSSF(); // NEWLY ADDED BY SUNDAR
			String DARDANELLES_IN_NON_SSF = objAgencyTariffBean.getDardanellesInNonSSF(); // NEWLY ADDED BY SUNDAR
			String DARDANELLES_OUT_SSF = objAgencyTariffBean.getDardanellesOutSSF(); // NEWLY ADDED BY SUNDAR
			String DARDANELLES_OUT_NON_SSF = objAgencyTariffBean.getDardanellesOutNonSSF(); // NEWLY ADDED BY SUNDAR
			String COMMUNICATIONS_DARDANELLES_IN_SSF = objAgencyTariffBean.getCommunicationsDardanellesInSSF(); // NEWLY ADDED BY SUNDAR
			String COMMUNICATIONS_DARDANELLES_IN_NON_SSF = objAgencyTariffBean.getCommunicationsDardanellesInNonSSF(); // NEWLY ADDED BY SUNDAR
			String COMMUNICATIONS_DARDANELLES_OUT_SSF = objAgencyTariffBean.getCommunicationsDardanellesOutSSF(); // NEWLY ADDED BY SUNDAR
			String COMMUNICATIONS_DARDANELLES_OUT_NON_SSF = objAgencyTariffBean.getCommunicationsDardanellesOutNonSSF(); // NEWLY ADDED BY SUNDAR
			String INFORMATION_SERVICE_FEES_SSF = objAgencyTariffBean.getInformationServiceFeesSSF(); // NEWLY ADDED BY SUNDAR
			String INFORMATION_SERVICE_FEES_NON_SSF = objAgencyTariffBean.getInformationServiceFeesNonSSF(); // NEWLY ADDED BY SUNDAR
			String BERTHING_FACILITATE_FEES_SSF = objAgencyTariffBean.getBerthingFacilitateFeesSSF(); // NEWLY ADDED BY SUNDAR
			String BERTHING_FACILITATE_FEES_NON_SSF = objAgencyTariffBean.getBerthingFacilitateFeesNonSSF(); // NEWLY ADDED BY SUNDAR
			String ADMINISTRATIVE_FEE_SSF = objAgencyTariffBean.getAdministrativeFeeSSF(); // NEWLY ADDED BY JAWAHIR
			String ADMINISTRATIVE_FEE_NON_SSF = objAgencyTariffBean.getAdministrativeFeeNonSSF(); // NEWLY ADDED BY JAWAHIR
			//Spcl
			
			String spclexpLadenBasicsPayment = checkNullString(objAgencyTariffBean.getSpclexpLadenPaymentBasics());
			String spclexpEmptyBasicsPayment = checkNullString(objAgencyTariffBean.getSpclexpEmtyPaymentBasics());
			String spclimpLadenBasicsPayment = checkNullString(objAgencyTariffBean.getSpclimpLadenPaymentBasics());
			String spclimpEmptyBasicsPayment = checkNullString(objAgencyTariffBean.getSpclimpEmptyPaymentBasics());

			String SPCL_EXPORT_LADEN_SSF = checkNullStringReturnZero(objAgencyTariffBean.getSpclexportLadenSSF());
			String SPCL_EXPORT_LADEN_NON_SSF = checkNullStringReturnZero(objAgencyTariffBean.getSpclexportLadenNonSSF());
			String SPCL_EXPORT_EMPTY_SSF = checkNullStringReturnZero(objAgencyTariffBean.getSpclexportEmptySSF());
			String SPCL_EXPORT_EMPTY_NON_SSF = checkNullStringReturnZero(objAgencyTariffBean.getSpclexportEmptyNonSSF());
			String SPCL_IMPORT_LADEN_SSF = checkNullStringReturnZero(objAgencyTariffBean.getSpclimportLandanSSF());
			String SPCL_IMPORT_LADEN_NON_SSF = checkNullStringReturnZero(objAgencyTariffBean.getSpclimportLandanNonSSF());
			String SPCL_IMPORT_EMPTY_SSF = checkNullStringReturnZero(objAgencyTariffBean.getSpclimportEmptySSF());
			String SPCL_IMPORT_EMPTY_NON_SSF = checkNullStringReturnZero(objAgencyTariffBean.getSpclimportEmptyNonSSF());
			
			//
			
			String expLadenBasicsPayment = objAgencyTariffBean.getExpLadenPaymentBasics().trim();
			String expEmptyBasicsPayment = objAgencyTariffBean.getExpEmtyPaymentBasics().trim();
			String impLadenBasicsPayment = objAgencyTariffBean.getImpLadenPaymentBasics().trim();
			String impEmptyBasicsPayment = objAgencyTariffBean.getImpEmptyPaymentBasics().trim();
			
			
			String TbexpLadenBasicsPayment = objAgencyTariffBean.getTbExpLadenPaymentBasics().trim();
			String TbexpEmptyBasicsPayment = objAgencyTariffBean.getTbExpEmtyPaymentBasics().trim();
			String TbimpLadenBasicsPayment = objAgencyTariffBean.getTbImpLadenPaymentBasics().trim();
			String TbimpEmptyBasicsPayment = objAgencyTariffBean.getTbImpEmptyPaymentBasics().trim();
			
			String EXPORT_LADEN_SSF = objAgencyTariffBean.getExportLadenSSF();
			String EXPORT_LADEN_NON_SSF = objAgencyTariffBean.getExportLadenNonSSF();
			String EXPORT_EMPTY_SSF = objAgencyTariffBean.getExportEmptySSF();
			String EXPORT_EMPTY_NON_SSF = objAgencyTariffBean.getExportEmptyNonSSF();
			String IMPORT_LADEN_SSF = objAgencyTariffBean.getImportLandanSSF();
			String IMPORT_LADEN_NON_SSF = objAgencyTariffBean.getImportLandanNonSSF();
			String IMPORT_EMPTY_SSF = objAgencyTariffBean.getImportEmptySSF();
			String IMPORT_EMPTY_NON_SSF = objAgencyTariffBean.getImportEmptyNonSSF();
			
			String EXPORT_LADEN_TWENTY = objAgencyTariffBean.getExportLadenTwenty(); // NEWLY ADDED BY SUNDAR
			String EXPORT_LADEN_FOURTY = objAgencyTariffBean.getExportLadenFourty(); // NEWLY ADDED BY SUNDAR
			String EXPORT_EMPTY_TWENTY = objAgencyTariffBean.getExportEmptyTwenty(); // NEWLY ADDED BY SUNDAR
			String EXPORT_EMPTY_FOURTY = objAgencyTariffBean.getExportEmptyFourty(); // NEWLY ADDED BY SUNDAR
			String IMPORT_LADEN_TWENTY = objAgencyTariffBean.getImportLadenTwenty(); // NEWLY ADDED BY SUNDAR
			String IMPORT_LADEN_FOURTY = objAgencyTariffBean.getImportLadenFourty(); // NEWLY ADDED BY SUNDAR
			String IMPORT_EMPTY_TWENTY = objAgencyTariffBean.getImportEmptyTwenty(); // NEWLY ADDED BY SUNDAR
			String IMPORT_EMPTY_FOURTY = objAgencyTariffBean.getImportEmptyFourty(); // NEWLY ADDED BY SUNDAR
			
			String TRANS_EXPORT_LADEN_TWENTY = objAgencyTariffBean.getTransExportLadenTwenty(); // NEWLY ADDED BY SUNDAR
			String TRANS_EXPORT_LADEN_FOURTY = objAgencyTariffBean.getTransExportLadenFourty(); // NEWLY ADDED BY SUNDAR
			String TRANS_EXPORT_EMPTY_TWENTY = objAgencyTariffBean.getTransExportEmptyTwenty(); // NEWLY ADDED BY SUNDAR
			String TRANS_EXPORT_EMPTY_FOURTY = objAgencyTariffBean.getTransExportEmptyFourty(); // NEWLY ADDED BY SUNDAR
			String TRANS_IMPORT_LADEN_TWENTY = objAgencyTariffBean.getTransImportLadenTwenty(); // NEWLY ADDED BY SUNDAR
			String TRANS_IMPORT_LADEN_FOURTY = objAgencyTariffBean.getTransImportLadenFourty(); // NEWLY ADDED BY SUNDAR
			String TRANS_IMPORT_EMPTY_TWENTY = objAgencyTariffBean.getTransImportEmptyTwenty(); // NEWLY ADDED BY SUNDAR
			String TRANS_IMPORT_EMPTY_FOURTY = objAgencyTariffBean.getTransImportEmptyFourty(); // NEWLY ADDED BY SUNDAR
			
			// NEWLY ADDED BY SUNDAR FOR SLOT KILL CALCULATION START
			
			String SLOT_KILL_IMPORT_SSF = objAgencyTariffBean.getSlotKillImportSSF();
			String SLOT_KILL_IMPORT_NON_SSF = objAgencyTariffBean.getSlotKillImportNonSSF();
			String SLOT_KILL_EXPORT_SSF = objAgencyTariffBean.getSlotKillExportSSF();
			String SLOT_KILL_EXPORT_NON_SSF = objAgencyTariffBean.getSlotKillExportNonSSF();
			String SLOT_KILL_IMP_BASICS_PAYMENT = objAgencyTariffBean.getSlotKillImpPaymentBasics().trim();
			String SLOT_KILL_EXP_BASICS_PAYMENT = objAgencyTariffBean.getSlotKillExpPaymentBasics().trim();
			
			// NEWLY ADDED BY SUNDAR FOR SLOT KILL CALCULATION END
			
			String TB_EXPORT_LADEN_SSF = objAgencyTariffBean.getTbExportLadenSSF();
			String TB_EXPORT_LADEN_NON_SSF = objAgencyTariffBean.getTbExportLadenNonSSF();
			String TB_EXPORT_EMPTY_SSF = objAgencyTariffBean.getTbExportEmptySSF();
			String TB_EXPORT_EMPTY_NON_SSF = objAgencyTariffBean.getTbExportEmptyNonSSF();
			String TB_IMPORT_LADEN_SSF = objAgencyTariffBean.getTbImportLandanSSF();
			String TB_IMPORT_LADEN_NON_SSF = objAgencyTariffBean.getTbImportLandanNonSSF();
			String TB_IMPORT_EMPTY_SSF = objAgencyTariffBean.getTbImportEmptySSF();
			String TB_IMPORT_EMPTY_NON_SSF = objAgencyTariffBean.getTbImportEmptyNonSSF();
			
			String AGENCY_CONVEYANCE_SSF = objAgencyTariffBean.getAgencyConveyanceSSF();
			String AGENCY_CONVEYANCE_NON_SSF = objAgencyTariffBean.getAgencyConveyanceNonSSF();
			String AGENCY_CONVEY_BASIC_PAYMENT = objAgencyTariffBean.getAgencyConveyancePaymentBasis().trim();
			String AGENCY_COMMUNICATION_SSF = objAgencyTariffBean.getAgencyCommunicationSSF();
			String AGENCY_COMMUNICATION_NON_SSF = objAgencyTariffBean.getAgencyCommunicationNonSSF();
			String AGENCY_COMM_BASIC_PAYMENT = objAgencyTariffBean.getAgencyCommunicationBasis().trim();
			String TRANSPORTATION_SUNDRIES_SSF = objAgencyTariffBean.getTransportationSundriesSSF(); // NEWLY ADDED BY SUNDAR
			String TRANSPORTATION_SUNDRIES_NON_SSF = objAgencyTariffBean.getTransportationSundriesNonSSF(); // NEWLY ADDED BY SUNDAR
			String TRANSPORTATION_SUNDRIES_BASIC_PAYMENT = objAgencyTariffBean.getTransportationSundriesBasis().trim(); // NEWLY ADDED BY SUNDAR
			String STAMP_DUTY_POST_STAMPS_SSF = objAgencyTariffBean.getStampDutyPostStampsSSF(); // NEWLY ADDED BY JAWAHIR
			String STAMP_DUTY_POST_STAMPS_NON_SSF = objAgencyTariffBean.getStampDutyPostStampsNonSSF(); // NEWLY ADDED BY JAWAHIR
			String STAMP_DUTY_POST_STAMPS_BASIC_PAYMENT = objAgencyTariffBean.getStampDutyPostStampsBasis().trim(); // NEWLY ADDED BY JAWAHIR

			String CORRESPONDENCE_SSF = objAgencyTariffBean.getCorrespondenceSSF(); // NEWLY ADDED BY JAWAHIR
			String CORRESPONDENCE_NON_SSF = objAgencyTariffBean.getCorrespondenceNonSSF(); // NEWLY ADDED BY JAWAHIR
			String CORRESPONDENCE_BASIC_PAYMENT = objAgencyTariffBean.getCorrespondenceBasis().trim(); // NEWLY ADDED BY JAWAHIR

			String CUSTOMS_CLEARANCE_SSF = objAgencyTariffBean.getCustomsClearanceSSF(); // NEWLY ADDED BY JAWAHIR
			String CUSTOMS_CLEARANCE_NON_SSF = objAgencyTariffBean.getCustomsClearanceNonSSF(); // NEWLY ADDED BY JAWAHIR
			String CUSTOMS_CLEARANCE_BASIC_PAYMENT = objAgencyTariffBean.getCustomsClearanceBasis().trim(); // NEWLY ADDED BY JAWAHIR

			String CAR_HIRE_SSF = objAgencyTariffBean.getCarHireSSF(); // NEWLY ADDED BY JAWAHIR
			String CAR_HIRE_NON_SSF = objAgencyTariffBean.getCarHireNonSSF(); // NEWLY ADDED BY JAWAHIR
			String CAR_HIRE_BASIC_PAYMENT = objAgencyTariffBean.getCarHireBasis().trim(); // NEWLY ADDED BY JAWAHIR
			
			String OTHERS_SSF = objAgencyTariffBean.getOthersSSF();
			String OTHERS_NON_SSF = objAgencyTariffBean.getOthersNonSSF();
			String OTHERS_BASIC_PAYMENT = objAgencyTariffBean.getOthersPaymentBasis().trim();
			String NOTICE_PERIOD_TYPE = objAgencyTariffBean.getNoticePeriodType().trim();
			String DEFINITE_FROM = objAgencyTariffBean.getFromDate();
			String DEFINITE_TO = objAgencyTariffBean.getToDate();
			String AGENCY_LUMP_SUM_PAYMENT = objAgencyTariffBean.getAgencyLumpSum();
			String LUMP_SUM_AMT = objAgencyTariffBean.getLumpSumAmt();
			// String SLOT_CODE = objAgencyTariffBean.getSlotCodes();
			// String CUSTOMER_CODE = objAgencyTariffBean.getCustomerCodes();
			String active = "Y";
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String CREATED_BY = userDetails.getUserId();

			/*String query1="select max(id)::text id from agency_tariff_spcltariff_cust  where port='"+objAgencyTariffBean.getPol()+"'";
			List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(query1);
			for (Map row : rows1) {
				System.out.println("value" + row);
				if(row.size()>0){
					if(!"".equalsIgnoreCase(checkNullString((String) row.get("id")))){
				String query2= "delete from agency_tariff_spcltariff_cust where id = '"+Integer.parseInt((String) row.get("id"))+"'";
				jdbcTemplate.update(query2);
					}
				}
			}*/
			
				if (TERMS_OF_PAYMENT.equals("box")) {
				if (objAgencyTariffBean.getAgreePeriod().equals("d")) {
					//jdbcTemplate.update(AgencyTariffQueryUtil.deletePol, NAME_OF_AGENT);
					jdbcTemplate.update(AgencyTariffQueryUtil.deleteMloCodes, objAgencyTariffBean.getAgencyTariffId());
					jdbcTemplate.update(AgencyTariffQueryUtil.deleteSlotCodes, objAgencyTariffBean.getAgencyTariffId());
					jdbcTemplate.update(AgencyTariffQueryUtil.deleteExtraCharges, objAgencyTariffBean.getAgencyTariffId());
					 
					agencyTariffId = jdbcTemplate.queryForObject(AgencyTariffQueryUtil.sAgencyTariffDetail1, new Object[] { NAME_OF_AGENT, AGENT_ADDRESS, MANAGING_OFFICE, AGREEMENT_PERIOD, NOTICE_PERIOD, TERMS_OF_PAYMENT, VESSEL_ATTEN_FEES_SSF, VESSEL_ATTEN_FEES_NON_SSF, SUPERVISION_FEES_SSF, SUPERVISION_FEES_NON_SSF, GST_SSF, GST_NON_SSF, DARDANELLES_IN_SSF, DARDANELLES_IN_NON_SSF, DARDANELLES_OUT_SSF, DARDANELLES_OUT_NON_SSF, COMMUNICATIONS_DARDANELLES_IN_SSF, COMMUNICATIONS_DARDANELLES_IN_NON_SSF, COMMUNICATIONS_DARDANELLES_OUT_SSF, COMMUNICATIONS_DARDANELLES_OUT_NON_SSF, INFORMATION_SERVICE_FEES_SSF, INFORMATION_SERVICE_FEES_NON_SSF, BERTHING_FACILITATE_FEES_SSF, BERTHING_FACILITATE_FEES_NON_SSF, ADMINISTRATIVE_FEE_SSF, ADMINISTRATIVE_FEE_NON_SSF, expLadenBasicsPayment,expEmptyBasicsPayment,impLadenBasicsPayment,impEmptyBasicsPayment, EXPORT_LADEN_SSF, EXPORT_LADEN_NON_SSF, EXPORT_EMPTY_SSF, EXPORT_EMPTY_NON_SSF, IMPORT_LADEN_SSF, IMPORT_LADEN_NON_SSF, IMPORT_EMPTY_SSF, IMPORT_EMPTY_NON_SSF, EXPORT_LADEN_TWENTY, EXPORT_LADEN_FOURTY, EXPORT_EMPTY_TWENTY, EXPORT_EMPTY_FOURTY, IMPORT_LADEN_TWENTY, IMPORT_LADEN_FOURTY, IMPORT_EMPTY_TWENTY, IMPORT_EMPTY_FOURTY, TRANS_EXPORT_LADEN_TWENTY, TRANS_EXPORT_LADEN_FOURTY, TRANS_EXPORT_EMPTY_TWENTY, TRANS_EXPORT_EMPTY_FOURTY, TRANS_IMPORT_LADEN_TWENTY, TRANS_IMPORT_LADEN_FOURTY, TRANS_IMPORT_EMPTY_TWENTY, TRANS_IMPORT_EMPTY_FOURTY, AGENCY_CONVEYANCE_SSF, AGENCY_CONVEYANCE_NON_SSF, AGENCY_CONVEY_BASIC_PAYMENT, AGENCY_COMMUNICATION_SSF,
							AGENCY_COMMUNICATION_NON_SSF, TRANSPORTATION_SUNDRIES_SSF, TRANSPORTATION_SUNDRIES_NON_SSF, STAMP_DUTY_POST_STAMPS_SSF, STAMP_DUTY_POST_STAMPS_NON_SSF, STAMP_DUTY_POST_STAMPS_BASIC_PAYMENT, AGENCY_COMM_BASIC_PAYMENT, TRANSPORTATION_SUNDRIES_BASIC_PAYMENT, OTHERS_SSF, OTHERS_NON_SSF, OTHERS_BASIC_PAYMENT, active, CURRENCY_CODE, TRANSHIPMENT_CURRENCY_CODE, SECTOR_CODE, DEFINITE_FROM, DEFINITE_TO, CREATED_BY, NOTICE_PERIOD_TYPE,objAgencyTariffBean.getPol(),
							spclexpLadenBasicsPayment,spclexpEmptyBasicsPayment,spclimpLadenBasicsPayment,spclimpEmptyBasicsPayment,SPCL_EXPORT_LADEN_SSF,SPCL_EXPORT_LADEN_NON_SSF,
							SPCL_EXPORT_EMPTY_SSF,SPCL_EXPORT_EMPTY_NON_SSF,SPCL_IMPORT_LADEN_SSF,SPCL_IMPORT_LADEN_NON_SSF,SPCL_IMPORT_EMPTY_SSF,SPCL_IMPORT_EMPTY_NON_SSF,convertStringToTimestamp(objAgencyTariffBean.getEffectiveDate()),convertStringToTimestamp(objAgencyTariffBean.getEffectiveToDate()), SLOT_KILL_IMP_BASICS_PAYMENT, SLOT_KILL_EXP_BASICS_PAYMENT, SLOT_KILL_IMPORT_SSF, SLOT_KILL_IMPORT_NON_SSF, SLOT_KILL_EXPORT_SSF, SLOT_KILL_EXPORT_NON_SSF, CORRESPONDENCE_SSF, CORRESPONDENCE_NON_SSF, CORRESPONDENCE_BASIC_PAYMENT, CUSTOMS_CLEARANCE_SSF, CUSTOMS_CLEARANCE_NON_SSF, CUSTOMS_CLEARANCE_BASIC_PAYMENT, CAR_HIRE_SSF, CAR_HIRE_NON_SSF, CAR_HIRE_BASIC_PAYMENT},Integer.class);
					
					 
				 
				} else {
					//jdbcTemplate.update(AgencyTariffQueryUtil.deletePol, NAME_OF_AGENT);
					jdbcTemplate.update(AgencyTariffQueryUtil.deleteMloCodes, objAgencyTariffBean.getAgencyTariffId());
					jdbcTemplate.update(AgencyTariffQueryUtil.deleteSlotCodes, objAgencyTariffBean.getAgencyTariffId());
					jdbcTemplate.update(AgencyTariffQueryUtil.deleteSpclCharges, objAgencyTariffBean.getAgencyTariffId());
					 
					agencyTariffId = jdbcTemplate.queryForObject(AgencyTariffQueryUtil.sAgencyTariffDetail, new Object[] { NAME_OF_AGENT, AGENT_ADDRESS, MANAGING_OFFICE, AGREEMENT_PERIOD, NOTICE_PERIOD, TERMS_OF_PAYMENT, VESSEL_ATTEN_FEES_SSF, VESSEL_ATTEN_FEES_NON_SSF, SUPERVISION_FEES_SSF, SUPERVISION_FEES_NON_SSF, GST_SSF, GST_NON_SSF, DARDANELLES_IN_SSF, DARDANELLES_IN_NON_SSF, DARDANELLES_OUT_SSF, DARDANELLES_OUT_NON_SSF, COMMUNICATIONS_DARDANELLES_IN_SSF, COMMUNICATIONS_DARDANELLES_IN_NON_SSF, COMMUNICATIONS_DARDANELLES_OUT_SSF, COMMUNICATIONS_DARDANELLES_OUT_NON_SSF, INFORMATION_SERVICE_FEES_SSF, INFORMATION_SERVICE_FEES_NON_SSF, BERTHING_FACILITATE_FEES_SSF, BERTHING_FACILITATE_FEES_NON_SSF, ADMINISTRATIVE_FEE_SSF, ADMINISTRATIVE_FEE_NON_SSF, expLadenBasicsPayment,expEmptyBasicsPayment,impLadenBasicsPayment,impEmptyBasicsPayment, EXPORT_LADEN_SSF, EXPORT_LADEN_NON_SSF, EXPORT_EMPTY_SSF, EXPORT_EMPTY_NON_SSF, IMPORT_LADEN_SSF, IMPORT_LADEN_NON_SSF, IMPORT_EMPTY_SSF, IMPORT_EMPTY_NON_SSF, EXPORT_LADEN_TWENTY, EXPORT_LADEN_FOURTY, EXPORT_EMPTY_TWENTY, EXPORT_EMPTY_FOURTY, IMPORT_LADEN_TWENTY, IMPORT_LADEN_FOURTY, IMPORT_EMPTY_TWENTY, IMPORT_EMPTY_FOURTY, TRANS_EXPORT_LADEN_TWENTY, TRANS_EXPORT_LADEN_FOURTY, TRANS_EXPORT_EMPTY_TWENTY, TRANS_EXPORT_EMPTY_FOURTY, TRANS_IMPORT_LADEN_TWENTY, TRANS_IMPORT_LADEN_FOURTY, TRANS_IMPORT_EMPTY_TWENTY, TRANS_IMPORT_EMPTY_FOURTY, AGENCY_CONVEYANCE_SSF, AGENCY_CONVEYANCE_NON_SSF, AGENCY_CONVEY_BASIC_PAYMENT, AGENCY_COMMUNICATION_SSF,
							AGENCY_COMMUNICATION_NON_SSF, TRANSPORTATION_SUNDRIES_SSF, TRANSPORTATION_SUNDRIES_NON_SSF, STAMP_DUTY_POST_STAMPS_SSF, STAMP_DUTY_POST_STAMPS_NON_SSF, STAMP_DUTY_POST_STAMPS_BASIC_PAYMENT, AGENCY_COMM_BASIC_PAYMENT, TRANSPORTATION_SUNDRIES_BASIC_PAYMENT, OTHERS_SSF, OTHERS_NON_SSF, OTHERS_BASIC_PAYMENT, active, CURRENCY_CODE, TRANSHIPMENT_CURRENCY_CODE, SECTOR_CODE, INDEFINITE_DATE, CREATED_BY, NOTICE_PERIOD_TYPE,objAgencyTariffBean.getPol(),
							spclexpLadenBasicsPayment,spclexpEmptyBasicsPayment,spclimpLadenBasicsPayment,spclimpEmptyBasicsPayment,SPCL_EXPORT_LADEN_SSF,SPCL_EXPORT_LADEN_NON_SSF,
							SPCL_EXPORT_EMPTY_SSF,SPCL_EXPORT_EMPTY_NON_SSF,SPCL_IMPORT_LADEN_SSF,SPCL_IMPORT_LADEN_NON_SSF,SPCL_IMPORT_EMPTY_SSF,SPCL_IMPORT_EMPTY_NON_SSF,convertStringToTimestamp(objAgencyTariffBean.getEffectiveDate()),convertStringToTimestamp(objAgencyTariffBean.getEffectiveToDate()),TB_EXPORT_LADEN_SSF,TB_EXPORT_LADEN_NON_SSF,TB_EXPORT_EMPTY_SSF,TB_EXPORT_EMPTY_NON_SSF,TB_IMPORT_LADEN_SSF,TB_IMPORT_LADEN_NON_SSF,TB_IMPORT_EMPTY_SSF,TB_IMPORT_EMPTY_NON_SSF,TbexpLadenBasicsPayment,TbexpEmptyBasicsPayment,TbimpLadenBasicsPayment,TbimpEmptyBasicsPayment, SLOT_KILL_IMP_BASICS_PAYMENT, SLOT_KILL_EXP_BASICS_PAYMENT, SLOT_KILL_IMPORT_SSF, SLOT_KILL_IMPORT_NON_SSF, SLOT_KILL_EXPORT_SSF, SLOT_KILL_EXPORT_NON_SSF, CORRESPONDENCE_SSF, CORRESPONDENCE_NON_SSF, CORRESPONDENCE_BASIC_PAYMENT, CUSTOMS_CLEARANCE_SSF, CUSTOMS_CLEARANCE_NON_SSF, CUSTOMS_CLEARANCE_BASIC_PAYMENT, CAR_HIRE_SSF, CAR_HIRE_NON_SSF, CAR_HIRE_BASIC_PAYMENT},Integer.class);

				}
				System.out.println(agencyTariffId+": agency tariff id save");
				if (agencyTariffId != 0) {
					
					String agentCode = objAgencyTariffBean.getAgentId();
					List polList = objAgencyTariffBean.getPols();
					List customerList = objAgencyTariffBean.getCustomer();
					List spclCustomerList = objAgencyTariffBean.getSpclcustomer();
					List slotList = objAgencyTariffBean.getSlot();
					List<AgencyTariffExtraFeesBean> extraFeesDetails = objAgencyTariffBean.getExtraCharges();
					try {
						String pol = "";
						String customer = "";
						String spclCustomer = "";
						String slot = "";
						/*for (int i = 0; i < polList.size(); i++) {
							polList.get(i);
							pol = polList.get(i).toString() + ",";
							jdbcTemplate.update(AgencyTariffQueryUtil.insertPolCode, new Object[] { agentCode, polList.get(i) });
						}*/
						for (int i = 0; i < customerList.size(); i++) {
							customerList.get(i);
							customer = customerList.get(i).toString() + ",";
							jdbcTemplate.update(AgencyTariffQueryUtil.insertMloCode, new Object[] { agentCode, customerList.get(i),agencyTariffId });
							jdbcTemplate.update(AgencyTariffQueryUtil.insertExcludeMloCode, new Object[] {   customerList.get(i),agencyTariffId,objAgencyTariffBean.getPol(),customer,getmloName(customer) });
						}
						for (int i = 0; i < slotList.size(); i++) {
							slotList.get(i);
							slot = slotList.get(i).toString();
							jdbcTemplate.update(AgencyTariffQueryUtil.insertSlotCode, new Object[] { agentCode, slotList.get(i),agencyTariffId });
						}
						for (int i = 0; i < spclCustomerList.size(); i++) {
							spclCustomerList.get(i);
							spclCustomer = spclCustomerList.get(i).toString();
							jdbcTemplate.update(AgencyTariffQueryUtil.insertSpcltariffCustomer, new Object[] { agencyTariffId,objAgencyTariffBean.getPol(), spclCustomer,getmloName(spclCustomer) });
						}
						objAgencyTariffBean.setPol1(pol);
						objAgencyTariffBean.setCustomer1(customer);
						objAgencyTariffBean.setSlot1(slot);
						UserLog userLog = userlogDao.userLogForInsert(objAgencyTariffBean, NAME_OF_AGENT, userDetails.getUserId());
						auditLogDao.auditLogForInsert(objAgencyTariffBean, userLog, null);
						for (AgencyTariffExtraFeesBean agtExtraFeesBean : extraFeesDetails) {
							if((agtExtraFeesBean.getExtraAmount()!=null && !agtExtraFeesBean.getExtraAmount().trim().isEmpty()) || (agtExtraFeesBean.getExtraChargeName()!=null && !agtExtraFeesBean.getExtraChargeName().trim().isEmpty())){
								jdbcTemplate.update(AgencyTariffQueryUtil.insertExtraCharges, new Object[] { agentCode, agtExtraFeesBean.getExtraAmount(), agtExtraFeesBean.getExtraChargeName(),agencyTariffId });
								UserLog userLog1 = userlogDao.userLogForInsert(agtExtraFeesBean, NAME_OF_AGENT, userDetails.getUserId());
								auditLogDao.auditLogForInsert(agtExtraFeesBean, userLog1, null);
							}
						}
						
					} catch (Exception e) {
						e.printStackTrace();
					}
					objBean.setSuccess(true);
					objBean.setAgencyTariffId(agencyTariffId);
					
				}
			} else if (TERMS_OF_PAYMENT.equals("agf")) {
				if (!AGREEMENT_PERIOD.equals("d")) {
					 jdbcTemplate.update(AgencyTariffQueryUtil.sAgencyTariffDetailLumpSum, new Object[] { NAME_OF_AGENT, AGENT_ADDRESS, MANAGING_OFFICE, AGREEMENT_PERIOD, NOTICE_PERIOD, TERMS_OF_PAYMENT, CURRENCY_CODE, TRANSHIPMENT_CURRENCY_CODE, INDEFINITE_DATE, AGENCY_LUMP_SUM_PAYMENT, LUMP_SUM_AMT, active, NOTICE_PERIOD_TYPE,objAgencyTariffBean.getPol() });
				} else {
					jdbcTemplate.update(AgencyTariffQueryUtil.sAgencyTariffDetailLumpSumDefinite, new Object[] { NAME_OF_AGENT, AGENT_ADDRESS, MANAGING_OFFICE, AGREEMENT_PERIOD, NOTICE_PERIOD, TERMS_OF_PAYMENT, CURRENCY_CODE, TRANSHIPMENT_CURRENCY_CODE, DEFINITE_FROM, DEFINITE_TO, AGENCY_LUMP_SUM_PAYMENT, LUMP_SUM_AMT, active, NOTICE_PERIOD_TYPE,objAgencyTariffBean.getPol() });
				}
			 
				objBean.setSuccess(true);
				objBean.setAgencyTariffId(agencyTariffId);
			}
		} catch (Exception ae) {
			ae.printStackTrace();
			//LOGGER.error("Error in addCodeStandard", ae);
		}
		return objBean;
	}
	
	public static Timestamp convertStringToTimestamp(String str_date) {
	    try {
	      DateFormat formatter;
	      formatter = new SimpleDateFormat("dd/MM/yyyy");
	       // you can change format of date
	      Date date = formatter.parse(str_date);
	      java.sql.Timestamp timeStampDate = new Timestamp(date.getTime());

	      return timeStampDate;
	    } catch (ParseException e) {
	      System.out.println("Exception :" + e);
	      return null;
	    }
	  }
	
	public String getmloName(String Code) {

		String slotShort = "";
		try {

			Map bookingReq = jdbcTemplate.queryForMap(AgencyTariffQueryUtil.GET_MLO_SHORT, new Object[] { Code });
			slotShort = (String) bookingReq.get("MLO_SHORT_NAME");

		} catch (DataAccessException sqle) {
			//LOGGER.error("Error in slotId", sqle);
		}

		return slotShort;

	}

	@Override
	public AgencyTariffBean editAgencyTariff(int agencyTariffId) {
		
		AgencyTariffBean objAgencyTariffBean = new AgencyTariffBean();

		try {
			Object[] params = new Object[] { agencyTariffId };
			Map rowUpdate = jdbcTemplate.queryForMap(AgencyTariffQueryUtil.sGetAgencyTariffUpdateValues, params);
			objAgencyTariffBean.setAgencyTariffId(Integer.parseInt(rowUpdate.get("agency_tariff_id").toString()));
			objAgencyTariffBean.setAgentId((String) rowUpdate.get("NAME_OF_AGENT"));
			objAgencyTariffBean.setAgentAddress((String) rowUpdate.get("AGENT_ADDRESS"));
			objAgencyTariffBean.setPrincipal((String) rowUpdate.get("MANAGING_OFFICE"));
			objAgencyTariffBean.setAgreePeriod((String) rowUpdate.get("AGREEMENT_PERIOD"));
			objAgencyTariffBean.setNoticePeriod((String) rowUpdate.get("NOTICE_PERIOD"));
			objAgencyTariffBean.setPaymentTerms((String) rowUpdate.get("TERMS_OF_PAYMENT"));
			objAgencyTariffBean.setAttendanceFeesSSF((String) rowUpdate.get("VESSEL_ATTEN_FEES_SSF"));
			objAgencyTariffBean.setAttendanceFeesNonSSF((String) rowUpdate.get("VESSEL_ATTEN_FEES_NON_SSF"));
			objAgencyTariffBean.setSupervisionFeesSSF((String) rowUpdate.get("SUPERVISION_FEES_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setSupervisionFeesNonSSF((String) rowUpdate.get("SUPERVISION_FEES_NON_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setGstSSF((String) rowUpdate.get("GST_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setGstNonSSF((String) rowUpdate.get("GST_NON_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setDardanellesInSSF((String) rowUpdate.get("DARDANELLES_IN_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setDardanellesInNonSSF((String) rowUpdate.get("DARDANELLES_IN_NON_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setDardanellesOutSSF((String) rowUpdate.get("DARDANELLES_OUT_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setDardanellesOutNonSSF((String) rowUpdate.get("DARDANELLES_OUT_NON_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setCommunicationsDardanellesInSSF((String) rowUpdate.get("COMMUNICATIONS_DARDANELLES_IN_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setCommunicationsDardanellesInNonSSF((String) rowUpdate.get("COMMUNICATIONS_DARDANELLES_IN_NON_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setCommunicationsDardanellesOutSSF((String) rowUpdate.get("COMMUNICATIONS_DARDANELLES_OUT_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setCommunicationsDardanellesOutNonSSF((String) rowUpdate.get("COMMUNICATIONS_DARDANELLES_OUT_NON_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setInformationServiceFeesSSF((String) rowUpdate.get("INFORMATION_SERVICE_FEES_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setInformationServiceFeesNonSSF((String) rowUpdate.get("INFORMATION_SERVICE_FEES_NON_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setBerthingFacilitateFeesSSF((String) rowUpdate.get("BERTHING_FACILITATE_FEES_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setBerthingFacilitateFeesNonSSF((String) rowUpdate.get("BERTHING_FACILITATE_FEES_NON_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setAdministrativeFeeSSF((String) rowUpdate.get("ADMINISTRATIVE_FEE_SSF")); //NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setAdministrativeFeeNonSSF((String) rowUpdate.get("ADMINISTRATIVE_FEE_NON_SSF")); //NEWLY ADDED BY SUNDAR
			// objAgencyTariffBean.setAgencyFeePaymentBasis((String)
			// rowUpdate.get("VESSEL_ATTEN_BASIC_PAYMENT"));
			// objAgencyTariffBean.setAgencyFeesSSF((String)
			// rowUpdate.get("AGENCY_FEES_SSF"));
			// objAgencyTariffBean.setAgencyFeesNonSSF((String)
			// rowUpdate.get("AGENCY_FEES_NON_SSF"));
			//objAgencyTariffBean.setCommissionPaymentBasis((String) rowUpdate.get("BOX_CO_BASIC_PAYMENT"));
			
			objAgencyTariffBean.setExpLadenPaymentBasics((String) rowUpdate.get("export_laden_basics_payment"));
			objAgencyTariffBean.setExpEmtyPaymentBasics((String) rowUpdate.get("export_empty_basics_payment"));
			objAgencyTariffBean.setImpLadenPaymentBasics((String) rowUpdate.get("import_laden_basics_payment"));
			objAgencyTariffBean.setImpEmptyPaymentBasics((String) rowUpdate.get("import_empty_basics_payment"));
			
			//NEWLY ADDED
			
			objAgencyTariffBean.setTbExpLadenPaymentBasics((String) rowUpdate.get("tb_export_laden_basics_payment"));
			objAgencyTariffBean.setTbExpEmtyPaymentBasics((String) rowUpdate.get("tb_export_empty_basics_payment"));
			objAgencyTariffBean.setTbImpLadenPaymentBasics((String) rowUpdate.get("tb_import_laden_basics_payment"));
			objAgencyTariffBean.setTbImpEmptyPaymentBasics((String) rowUpdate.get("tb_import_empty_basics_payment"));
			
			
			
			
			objAgencyTariffBean.setExportLadenSSF((String) rowUpdate.get("EXPORT_LADEN_SSF"));
			objAgencyTariffBean.setExportLadenNonSSF((String) rowUpdate.get("EXPORT_LADEN_NON_SSF"));
			objAgencyTariffBean.setExportEmptySSF((String) rowUpdate.get("EXPORT_EMPTY_SSF"));
			objAgencyTariffBean.setExportEmptyNonSSF((String) rowUpdate.get("EXPORT_EMPTY_NON_SSF"));
			objAgencyTariffBean.setImportLandanSSF((String) rowUpdate.get("IMPORT_LADEN_SSF"));
			objAgencyTariffBean.setImportLandanNonSSF((String) rowUpdate.get("IMPORT_LADEN_NON_SSF"));
			objAgencyTariffBean.setImportEmptySSF((String) rowUpdate.get("IMPORT_EMPTY_SSF"));
			objAgencyTariffBean.setImportEmptyNonSSF((String) rowUpdate.get("IMPORT_EMPTY_NON_SSF"));
			
			// NEWLY ADDED
			
			// NEWLY ADDED BY SUNDAR
			
			objAgencyTariffBean.setExportLadenTwenty((String) rowUpdate.get("EXPORT_LADEN_TWENTY"));
			objAgencyTariffBean.setExportLadenFourty((String) rowUpdate.get("EXPORT_LADEN_FOURTY"));
			objAgencyTariffBean.setExportEmptyTwenty((String) rowUpdate.get("EXPORT_EMPTY_TWENTY"));
			objAgencyTariffBean.setExportEmptyFourty((String) rowUpdate.get("EXPORT_EMPTY_FOURTY"));
			objAgencyTariffBean.setImportLadenTwenty((String) rowUpdate.get("IMPORT_LADEN_TWENTY"));
			objAgencyTariffBean.setImportLadenFourty((String) rowUpdate.get("IMPORT_LADEN_FOURTY"));
			objAgencyTariffBean.setImportEmptyTwenty((String) rowUpdate.get("IMPORT_EMPTY_TWENTY"));
			objAgencyTariffBean.setImportEmptyFourty((String) rowUpdate.get("IMPORT_EMPTY_FOURTY"));
			
			objAgencyTariffBean.setTransExportLadenTwenty((String) rowUpdate.get("TRANS_EXPORT_LADEN_TWENTY"));
			objAgencyTariffBean.setTransExportLadenFourty((String) rowUpdate.get("TRANS_EXPORT_LADEN_FOURTY"));
			objAgencyTariffBean.setTransExportEmptyTwenty((String) rowUpdate.get("TRANS_EXPORT_EMPTY_TWENTY"));
			objAgencyTariffBean.setTransExportEmptyFourty((String) rowUpdate.get("TRANS_EXPORT_EMPTY_FOURTY"));
			objAgencyTariffBean.setTransImportLadenTwenty((String) rowUpdate.get("TRANS_IMPORT_LADEN_TWENTY"));
			objAgencyTariffBean.setTransImportLadenFourty((String) rowUpdate.get("TRANS_IMPORT_LADEN_FOURTY"));
			objAgencyTariffBean.setTransImportEmptyTwenty((String) rowUpdate.get("TRANS_IMPORT_EMPTY_TWENTY"));
			objAgencyTariffBean.setTransImportEmptyFourty((String) rowUpdate.get("TRANS_IMPORT_EMPTY_FOURTY"));
			
			// END
			
			// NEWLY ADDED BY SUNDAR FOR SLOT KILL CALCULATION START
			
			objAgencyTariffBean.setSlotKillImpPaymentBasics((String) rowUpdate.get("SLOT_KILL_IMPORT_BASICS_PAYMENT"));
			objAgencyTariffBean.setSlotKillExpPaymentBasics((String) rowUpdate.get("SLOT_KILL_EXPORT_BASICS_PAYMENT"));
			objAgencyTariffBean.setSlotKillImportSSF((String) rowUpdate.get("SLOT_KILL_IMPORT_SSF"));
			objAgencyTariffBean.setSlotKillImportNonSSF((String) rowUpdate.get("SLOT_KILL_IMPORT_NON_SSF"));
			objAgencyTariffBean.setSlotKillExportSSF((String) rowUpdate.get("SLOT_KILL_EXPORT_SSF"));
			objAgencyTariffBean.setSlotKillExportNonSSF((String) rowUpdate.get("SLOT_KILL_EXPORT_NON_SSF"));
			
			// NEWLY ADDED BY SUNDAR FOR SLOT KILL CALCULATION END
			
			objAgencyTariffBean.setTbExportLadenSSF((String) rowUpdate.get("tb_export_laden_ssf"));
			objAgencyTariffBean.setTbExportLadenNonSSF((String) rowUpdate.get("tb_export_laden_non_ssf"));
			objAgencyTariffBean.setTbExportEmptySSF((String) rowUpdate.get("tb_export_empty_ssf"));
			objAgencyTariffBean.setTbExportEmptyNonSSF((String) rowUpdate.get("tb_export_empty_non_ssf"));
			objAgencyTariffBean.setTbImportLandanSSF((String) rowUpdate.get("tb_import_laden_ssf"));
			objAgencyTariffBean.setTbImportLandanNonSSF((String) rowUpdate.get("tb_import_laden_non_ssf"));
			objAgencyTariffBean.setTbImportEmptySSF((String) rowUpdate.get("tb_import_empty_ssf"));
			objAgencyTariffBean.setTbImportEmptyNonSSF((String) rowUpdate.get("tb_import_empty_non_ssf"));
			
			objAgencyTariffBean.setAgencyConveyanceSSF((String) rowUpdate.get("AGENCY_CONVEYANCE_SSF"));
			objAgencyTariffBean.setAgencyConveyanceNonSSF((String) rowUpdate.get("AGENCY_CONVEYANCE_NON_SSF"));
			objAgencyTariffBean.setAgencyConveyancePaymentBasis((String) rowUpdate.get("AGENCY_CONVEY_BASIC_PAYMENT"));
			objAgencyTariffBean.setAgencyCommunicationSSF((String) rowUpdate.get("AGENCY_COMMUNICATION_SSF"));
			objAgencyTariffBean.setAgencyCommunicationNonSSF((String) rowUpdate.get("AGENCY_COMMUNICATION_NON_SSF"));
			objAgencyTariffBean.setAgencyCommunicationBasis((String) rowUpdate.get("AGENCY_COMM_BASIC_PAYMENT"));
			objAgencyTariffBean.setTransportationSundriesSSF((String) rowUpdate.get("TRANSPORTATION_SUNDRIES_SSF")); // NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setTransportationSundriesNonSSF((String) rowUpdate.get("TRANSPORTATION_SUNDRIES_NON_SSF")); // NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setTransportationSundriesBasis((String) rowUpdate.get("TRANSPORTATION_SUNDRIES_BASIC_PAYMENT")); // NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setStampDutyPostStampsSSF((String) rowUpdate.get("STAMP_DUTY_POST_STAMPS_SSF")); // NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setStampDutyPostStampsNonSSF((String) rowUpdate.get("STAMP_DUTY_POST_STAMPS_NON_SSF")); // NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setStampDutyPostStampsBasis((String) rowUpdate.get("STAMP_DUTY_POST_STAMPS_BASIC_PAYMENT")); // NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setOthersSSF((String) rowUpdate.get("OTHERS_SSF"));
			objAgencyTariffBean.setOthersNonSSF((String) rowUpdate.get("OTHERS_NON_SSF"));
			objAgencyTariffBean.setOthersPaymentBasis((String) rowUpdate.get("OTHERS_BASIC_PAYMENT"));
			objAgencyTariffBean.setCurrency((String) rowUpdate.get("CURRENCY_CODE"));
			objAgencyTariffBean.setTranshipmentCurrency((String) rowUpdate.get("TRANSHIPMENT_CURRENCY_CODE")); // NEWLY ADDED BY SUNDAR
			objAgencyTariffBean.setService((String) rowUpdate.get("SECTOR_CODE"));
			objAgencyTariffBean.setPol((String) rowUpdate.get("PORT"));
			objAgencyTariffBean.setVoyage((String) rowUpdate.get("VOYAGE"));
			//objAgencyTariffBean.setEffectiveDate((String) rowUpdate.get("INDEFINITE_DATE"));
			objAgencyTariffBean.setEffectiveDate((String) rowUpdate.get("DEFINITE_FROM"));
			objAgencyTariffBean.setEffectiveToDate((String) rowUpdate.get("DEFINITE_TO"));
			objAgencyTariffBean.setNoticePeriodType((String) rowUpdate.get("NOTICE_PERIOD_TYPE"));
			objAgencyTariffBean.setAgencyLumpSum((String) rowUpdate.get("AGENCY_LUMP_SUM_PAYMENT"));
			objAgencyTariffBean.setLumpSumAmt((String) rowUpdate.get("LUMP_SUM_AMT"));
			
			objAgencyTariffBean.setSpclexpLadenPaymentBasics((String) rowUpdate.get("spclexpLadenPaymentBasics"));
			objAgencyTariffBean.setSpclexpEmtyPaymentBasics((String) rowUpdate.get("spclexpEmtyPaymentBasics"));
			objAgencyTariffBean.setSpclimpLadenPaymentBasics((String) rowUpdate.get("spclimpLadenPaymentBasics"));
			objAgencyTariffBean.setSpclimpEmptyPaymentBasics((String) rowUpdate.get("spclimpEmptyPaymentBasics"));
			
			objAgencyTariffBean.setSpclexportLadenSSF((String) rowUpdate.get("spclexportLadenSSF"));
			objAgencyTariffBean.setSpclexportLadenNonSSF((String) rowUpdate.get("spclexportLadenNonSSF"));
			objAgencyTariffBean.setSpclexportEmptySSF((String) rowUpdate.get("spclexportEmptySSF"));
			objAgencyTariffBean.setSpclexportEmptyNonSSF((String) rowUpdate.get("spclexportEmptyNonSSF"));
			objAgencyTariffBean.setSpclimportLandanSSF((String) rowUpdate.get("spclimportLadenSSF"));
			objAgencyTariffBean.setSpclimportLandanNonSSF((String) rowUpdate.get("spclimportLadenNonSSF"));
			objAgencyTariffBean.setSpclimportEmptySSF((String) rowUpdate.get("spclimportEmptySSF"));
			objAgencyTariffBean.setSpclimportEmptyNonSSF((String) rowUpdate.get("spclimportEmptyNonSSF"));

			objAgencyTariffBean.setCorrespondenceSSF((String) rowUpdate.get("CORRESPONDENCE_SSF")); // NEWLY ADDED BY JAWAHIR
			objAgencyTariffBean.setCorrespondenceNonSSF((String) rowUpdate.get("CORRESPONDENCE_NON_SSF")); // NEWLY ADDED BY JAWAHIR
			objAgencyTariffBean.setCorrespondenceBasis((String) rowUpdate.get("CORRESPONDENCE_BASIC_PAYMENT")); // NEWLY ADDED BY JAWAHIR

			objAgencyTariffBean.setCustomsClearanceSSF((String) rowUpdate.get("CUSTOMS_CLEARANCE_SSF")); // NEWLY ADDED BY JAWAHIR
			objAgencyTariffBean.setCustomsClearanceNonSSF((String) rowUpdate.get("CUSTOMS_CLEARANCE_NON_SSF")); // NEWLY ADDED BY JAWAHIR
			objAgencyTariffBean.setCustomsClearanceBasis((String) rowUpdate.get("CUSTOMS_CLEARANCE_BASIC_PAYMENT")); // NEWLY ADDED BY JAWAHIR

			objAgencyTariffBean.setCarHireSSF((String) rowUpdate.get("CAR_HIRE_SSF")); // NEWLY ADDED BY JAWAHIR
			objAgencyTariffBean.setCarHireNonSSF((String) rowUpdate.get("CAR_HIRE_NON_SSF")); // NEWLY ADDED BY JAWAHIR
			objAgencyTariffBean.setCarHireBasis((String) rowUpdate.get("CAR_HIRE_BASIC_PAYMENT")); // NEWLY ADDED BY JAWAHIR
			
		 // objAgencyTariffBean.setSlotCodes((String)
			// rowUpdate.get("SLOT_CODE"));
			// objAgencyTariffBean.setCustomerCodes((String)
			// rowUpdate.get("CUSTOMER_CODE"));
			List<String> customerList = null;
			List<String> slotList = null;
			List<String> polLists = null;
			List<String> spclcustomer = null;
			List<AgencyTariffExtraFeesBean> extraFeesDetails = new ArrayList<>();
			List<AgencyTariffExtraFeesBean> tempExtraFeesDetails = new ArrayList<>();
			//List<AgencyTariffBean> fileList = new ArrayList<>();
			extraFeesDetails = jdbcTemplate.query(AgencyTariffQueryUtil.sGetExtraCharge, new Object[] { agencyTariffId }, new BeanPropertyRowMapper<>(AgencyTariffExtraFeesBean.class));
			for (AgencyTariffExtraFeesBean objAgencyTariffExtraFeesBean : extraFeesDetails) {
				tempExtraFeesDetails.add(objAgencyTariffExtraFeesBean);
			}
			objAgencyTariffBean.setExtraCharges(tempExtraFeesDetails);
		//	polLists = jdbcTemplate.queryForList(AgencyTariffQueryUtil.sGetPOL, new Object[] { agencyTariffId }, String.class);
			customerList = jdbcTemplate.queryForList(AgencyTariffQueryUtil.sGetMLOCode, new Object[] { agencyTariffId }, String.class);
			slotList = jdbcTemplate.queryForList(AgencyTariffQueryUtil.sGetSlotCode, new Object[] { agencyTariffId }, String.class);
			spclcustomer = jdbcTemplate.queryForList(AgencyTariffQueryUtil.sGetSpcltariffCustomer, new Object[] { agencyTariffId }, String.class);
//			fileList = jdbcTemplate.query(AgencyTariffQueryUtil.getFileList, new Object[] { String.valueOf(agencyTariffId) },new BeanPropertyRowMapper<>(AgencyTariffBean.class));
//			objAgencyTariffBean.setFileList(fileList);
			objAgencyTariffBean.setCustomer(customerList);
			objAgencyTariffBean.setSlot(slotList);
			objAgencyTariffBean.setPols(polLists);
			objAgencyTariffBean.setSpclcustomer(spclcustomer);
			objAgencyTariffBean.setEditFix(true);
			objAgencyTariffBean.setTempSlotList(getTempSlotList());
			objAgencyTariffBean.setTempMloList(getTempMLOList());
			objAgencyTariffBean.setTempPolList(getTempPOLList());

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objAgencyTariffBean;
	}

	public static String dateConversion(String dateString1) {
		String outputString = "";
		try {
			DateFormat inputFormat = new SimpleDateFormat("dd-MM-yyyy");
			Date date = inputFormat.parse(dateString1);
			DateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.S");
			outputString = outputFormat.format(date);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return outputString;
	}

	@Override
	public AgencyTariffResultBean updateAgencyTariff(AgencyTariffBean objAgencyTariffBean) throws CustomException {
		
		AgencyTariffResultBean objBean = new AgencyTariffResultBean();
		int value = 0;
		Integer agencyTariffId = 0;
		AgencyTariffBean oldAgencyTariffBean = editAgencyTariff(objAgencyTariffBean.getAgencyTariffId());
		boolean isSuccess = false;
		String NAME_OF_AGENT = objAgencyTariffBean.getAgentId();
		String AGENT_ADDRESS = objAgencyTariffBean.getAgentAddress();
		// String SECTOR_CODE = objAgencyTariffBean.getService();
		// String VOYAGE = objAgencyTariffBean.getVoyage();
		String PORT = objAgencyTariffBean.getPol();
		String CURRENCY_CODE = objAgencyTariffBean.getCurrency();
		String TRANSHIPMENT_CURRENCY_CODE = objAgencyTariffBean.getTranshipmentCurrency(); // NEWLY ADDED BY SUNDAR
		String MANAGING_OFFICE = objAgencyTariffBean.getPrincipal();
		String AGREEMENT_PERIOD = objAgencyTariffBean.getAgreePeriod();
		String INDEFINITE_DATE = objAgencyTariffBean.getEffectiveDate();
		String NOTICE_PERIOD = objAgencyTariffBean.getNoticePeriod();
		String TERMS_OF_PAYMENT = objAgencyTariffBean.getPaymentTerms().trim();
		String VESSEL_ATTEN_FEES_SSF = objAgencyTariffBean.getAttendanceFeesSSF();
		String VESSEL_ATTEN_FEES_NON_SSF = objAgencyTariffBean.getAttendanceFeesNonSSF();
		String SUPERVISION_FEES_SSF = objAgencyTariffBean.getSupervisionFeesSSF(); // NEWLY ADDED BY SUNDAR
		String SUPERVISION_FEES_NON_SSF = objAgencyTariffBean.getSupervisionFeesNonSSF(); // NEWLY ADDED BY SUNDAR
		String GST_SSF = objAgencyTariffBean.getGstSSF(); // NEWLY ADDED BY SUNDAR
		String GST_NON_SSF = objAgencyTariffBean.getGstNonSSF(); // NEWLY ADDED BY SUNDAR
		String DARDANELLES_IN_SSF = objAgencyTariffBean.getDardanellesInSSF(); // NEWLY ADDED BY SUNDAR
		String DARDANELLES_IN_NON_SSF = objAgencyTariffBean.getDardanellesInNonSSF(); // NEWLY ADDED BY SUNDAR
		String DARDANELLES_OUT_SSF = objAgencyTariffBean.getDardanellesOutSSF(); // NEWLY ADDED BY SUNDAR
		String DARDANELLES_OUT_NON_SSF = objAgencyTariffBean.getDardanellesOutNonSSF(); // NEWLY ADDED BY SUNDAR
		String COMMUNICATIONS_DARDANELLES_IN_SSF = objAgencyTariffBean.getCommunicationsDardanellesInSSF(); // NEWLY ADDED BY SUNDAR
		String COMMUNICATIONS_DARDANELLES_IN_NON_SSF = objAgencyTariffBean.getCommunicationsDardanellesInNonSSF(); // NEWLY ADDED BY SUNDAR
		String COMMUNICATIONS_DARDANELLES_OUT_SSF = objAgencyTariffBean.getCommunicationsDardanellesOutSSF(); // NEWLY ADDED BY SUNDAR
		String COMMUNICATIONS_DARDANELLES_OUT_NON_SSF = objAgencyTariffBean.getCommunicationsDardanellesOutNonSSF(); // NEWLY ADDED BY SUNDAR
		String INFORMATION_SERVICE_FEES_SSF = objAgencyTariffBean.getInformationServiceFeesSSF(); // NEWLY ADDED BY SUNDAR
		String INFORMATION_SERVICE_FEES_NON_SSF = objAgencyTariffBean.getInformationServiceFeesNonSSF(); // NEWLY ADDED BY SUNDAR
		String BERTHING_FACILITATE_FEES_SSF = objAgencyTariffBean.getBerthingFacilitateFeesSSF(); // NEWLY ADDED BY SUNDAR
		String BERTHING_FACILITATE_FEES_NON_SSF = objAgencyTariffBean.getBerthingFacilitateFeesNonSSF(); // NEWLY ADDED BY SUNDAR
		String ADMINISTRATIVE_FEE_SSF = objAgencyTariffBean.getAdministrativeFeeSSF(); // NEWLY ADDED BY JAWAHIR
		String ADMINISTRATIVE_FEE_NON_SSF = objAgencyTariffBean.getAdministrativeFeeNonSSF(); // NEWLY ADDED BY JAWAHIR
		String VESSEL_ATTEN_BASIC_PAYMENT = objAgencyTariffBean.getAgencyFeePaymentBasis().trim();
		String AGENCY_FEES_SSF = objAgencyTariffBean.getAgencyFeesSSF();
		String AGENCY_FEES_NON_SSF = objAgencyTariffBean.getAgencyFeesNonSSF();
		//String BOX_CO_BASIC_PAYMENT = objAgencyTariffBean.getCommissionPaymentBasis().trim();
		
		String expLadenBasicsPayment = objAgencyTariffBean.getExpLadenPaymentBasics().trim();
		String expEmptyBasicsPayment = objAgencyTariffBean.getExpEmtyPaymentBasics().trim();
		String impLadenBasicsPayment = objAgencyTariffBean.getImpLadenPaymentBasics().trim();
		String impEmptyBasicsPayment = objAgencyTariffBean.getImpEmptyPaymentBasics().trim();
		
		// NEWLY ADDED
		
		String TbexpLadenBasicsPayment = objAgencyTariffBean.getTbExpLadenPaymentBasics().trim();
		String TbexpEmptyBasicsPayment = objAgencyTariffBean.getTbExpEmtyPaymentBasics().trim();
		String TbimpLadenBasicsPayment = objAgencyTariffBean.getTbImpLadenPaymentBasics().trim();
		String TbimpEmptyBasicsPayment = objAgencyTariffBean.getTbImpEmptyPaymentBasics().trim();
		
		
		String EXPORT_LADEN_SSF = objAgencyTariffBean.getExportLadenSSF();
		String EXPORT_LADEN_NON_SSF = objAgencyTariffBean.getExportLadenNonSSF();
		String EXPORT_EMPTY_SSF = objAgencyTariffBean.getExportEmptySSF();
		String EXPORT_EMPTY_NON_SSF = objAgencyTariffBean.getExportEmptyNonSSF();
		String IMPORT_LADEN_SSF = objAgencyTariffBean.getImportLandanSSF();
		String IMPORT_LADEN_NON_SSF = objAgencyTariffBean.getImportLandanNonSSF();
		String IMPORT_EMPTY_SSF = objAgencyTariffBean.getImportEmptySSF();
		String IMPORT_EMPTY_NON_SSF = objAgencyTariffBean.getImportEmptyNonSSF();
		
		// NEWLY ADDED
		
		String EXPORT_LADEN_TWENTY = objAgencyTariffBean.getExportLadenTwenty(); // NEWLY ADDED BY SUNDAR
		String EXPORT_LADEN_FOURTY = objAgencyTariffBean.getExportLadenFourty(); // NEWLY ADDED BY SUNDAR
		String EXPORT_EMPTY_TWENTY = objAgencyTariffBean.getExportEmptyTwenty(); // NEWLY ADDED BY SUNDAR
		String EXPORT_EMPTY_FOURTY = objAgencyTariffBean.getExportEmptyFourty(); // NEWLY ADDED BY SUNDAR
		String IMPORT_LADEN_TWENTY = objAgencyTariffBean.getImportLadenTwenty(); // NEWLY ADDED BY SUNDAR
		String IMPORT_LADEN_FOURTY = objAgencyTariffBean.getImportLadenFourty(); // NEWLY ADDED BY SUNDAR
		String IMPORT_EMPTY_TWENTY = objAgencyTariffBean.getImportEmptyTwenty(); // NEWLY ADDED BY SUNDAR
		String IMPORT_EMPTY_FOURTY = objAgencyTariffBean.getImportEmptyFourty(); // NEWLY ADDED BY SUNDAR
		
		String TRANS_EXPORT_LADEN_TWENTY = objAgencyTariffBean.getTransExportLadenTwenty(); // NEWLY ADDED BY SUNDAR
		String TRANS_EXPORT_LADEN_FOURTY = objAgencyTariffBean.getTransExportLadenFourty(); // NEWLY ADDED BY SUNDAR
		String TRANS_EXPORT_EMPTY_TWENTY = objAgencyTariffBean.getTransExportEmptyTwenty(); // NEWLY ADDED BY SUNDAR
		String TRANS_EXPORT_EMPTY_FOURTY = objAgencyTariffBean.getTransExportEmptyFourty(); // NEWLY ADDED BY SUNDAR
		String TRANS_IMPORT_LADEN_TWENTY = objAgencyTariffBean.getTransImportLadenTwenty(); // NEWLY ADDED BY SUNDAR
		String TRANS_IMPORT_LADEN_FOURTY = objAgencyTariffBean.getTransImportLadenFourty(); // NEWLY ADDED BY SUNDAR
		String TRANS_IMPORT_EMPTY_TWENTY = objAgencyTariffBean.getTransImportEmptyTwenty(); // NEWLY ADDED BY SUNDAR
		String TRANS_IMPORT_EMPTY_FOURTY = objAgencyTariffBean.getTransImportEmptyFourty(); // NEWLY ADDED BY SUNDAR
		
		// NEWLY ADDED BY SUNDAR FOR SLOT KILL CALCULATION START
		
		String SLOT_KILL_IMPORT_SSF = objAgencyTariffBean.getSlotKillImportSSF();
		String SLOT_KILL_IMPORT_NON_SSF = objAgencyTariffBean.getSlotKillImportNonSSF();
		String SLOT_KILL_EXPORT_SSF = objAgencyTariffBean.getSlotKillExportSSF();
		String SLOT_KILL_EXPORT_NON_SSF = objAgencyTariffBean.getSlotKillExportNonSSF();
		String SLOT_KILL_IMP_BASICS_PAYMENT = objAgencyTariffBean.getSlotKillImpPaymentBasics().trim();
		String SLOT_KILL_EXP_BASICS_PAYMENT = objAgencyTariffBean.getSlotKillExpPaymentBasics().trim();
		
		// NEWLY ADDED BY SUNDAR FOR SLOT KILL CALCULATION END
		
		String TB_EXPORT_LADEN_SSF = objAgencyTariffBean.getTbExportLadenSSF();
		String TB_EXPORT_LADEN_NON_SSF = objAgencyTariffBean.getTbExportLadenNonSSF();
		String TB_EXPORT_EMPTY_SSF = objAgencyTariffBean.getTbExportEmptySSF();
		String TB_EXPORT_EMPTY_NON_SSF = objAgencyTariffBean.getTbExportEmptyNonSSF();
		String TB_IMPORT_LADEN_SSF = objAgencyTariffBean.getTbImportLandanSSF();
		String TB_IMPORT_LADEN_NON_SSF = objAgencyTariffBean.getTbImportLandanNonSSF();
		String TB_IMPORT_EMPTY_SSF = objAgencyTariffBean.getTbImportEmptySSF();
		String TB_IMPORT_EMPTY_NON_SSF = objAgencyTariffBean.getTbImportEmptyNonSSF();
		
		
		
		String AGENCY_CONVEYANCE_SSF = objAgencyTariffBean.getAgencyConveyanceSSF();
		String AGENCY_CONVEYANCE_NON_SSF = objAgencyTariffBean.getAgencyConveyanceNonSSF();
		String AGENCY_CONVEY_BASIC_PAYMENT = objAgencyTariffBean.getAgencyConveyancePaymentBasis();
		String AGENCY_COMMUNICATION_SSF = objAgencyTariffBean.getAgencyCommunicationSSF();
		String AGENCY_COMMUNICATION_NON_SSF = objAgencyTariffBean.getAgencyCommunicationNonSSF();
		String AGENCY_COMM_BASIC_PAYMENT = objAgencyTariffBean.getAgencyCommunicationBasis();
		String TRANSPORTATION_SUNDRIES_SSF = objAgencyTariffBean.getTransportationSundriesSSF(); // NEWLY ADDED BY SUNDAR
		String TRANSPORTATION_SUNDRIES_NON_SSF = objAgencyTariffBean.getTransportationSundriesNonSSF(); // NEWLY ADDED BY SUNDAR
		String TRANSPORTATION_SUNDRIES_BASIC_PAYMENT = objAgencyTariffBean.getTransportationSundriesBasis(); // NEWLY ADDED BY SUNDAR
		String STAMP_DUTY_POST_STAMPS_SSF = objAgencyTariffBean.getStampDutyPostStampsSSF(); // NEWLY ADDED BY SUNDAR
		String STAMP_DUTY_POST_STAMPS_NON_SSF = objAgencyTariffBean.getStampDutyPostStampsNonSSF(); // NEWLY ADDED BY SUNDAR
		String STAMP_DUTY_POST_STAMPS_BASIC_PAYMENT = objAgencyTariffBean.getStampDutyPostStampsBasis(); // NEWLY ADDED BY SUNDAR

		String CORRESPONDENCE_SSF = objAgencyTariffBean.getCorrespondenceSSF(); // NEWLY ADDED BY JAWAHIR
		String CORRESPONDENCE_NON_SSF = objAgencyTariffBean.getCorrespondenceNonSSF(); // NEWLY ADDED BY JAWAHIR
		String CORRESPONDENCE_BASIC_PAYMENT = objAgencyTariffBean.getCorrespondenceBasis().trim(); // NEWLY ADDED BY JAWAHIR

		String CUSTOMS_CLEARANCE_SSF = objAgencyTariffBean.getCustomsClearanceSSF(); // NEWLY ADDED BY JAWAHIR
		String CUSTOMS_CLEARANCE_NON_SSF = objAgencyTariffBean.getCustomsClearanceNonSSF(); // NEWLY ADDED BY JAWAHIR
		String CUSTOMS_CLEARANCE_BASIC_PAYMENT = objAgencyTariffBean.getCustomsClearanceBasis().trim(); // NEWLY ADDED BY JAWAHIR

		String CAR_HIRE_SSF = objAgencyTariffBean.getCarHireSSF(); // NEWLY ADDED BY JAWAHIR
		String CAR_HIRE_NON_SSF = objAgencyTariffBean.getCarHireNonSSF(); // NEWLY ADDED BY JAWAHIR
		String CAR_HIRE_BASIC_PAYMENT = objAgencyTariffBean.getCarHireBasis().trim(); // NEWLY ADDED BY JAWAHIR
		
		String OTHERS_SSF = objAgencyTariffBean.getOthersSSF();
		String OTHERS_NON_SSF = objAgencyTariffBean.getOthersNonSSF();
		String OTHERS_BASIC_PAYMENT = objAgencyTariffBean.getOthersPaymentBasis();
		String NOTICE_PERIOD_TYPE = objAgencyTariffBean.getNoticePeriodType().trim();
		String DEFINITE_FROM = objAgencyTariffBean.getEffectiveDate();
		String DEFINITE_TO = objAgencyTariffBean.getEffectiveToDate();
		String isEdit = "";
		String active = "Y";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String CREATED_BY = userDetails.getUserId();
		try {
			if (objAgencyTariffBean.getAgreePeriod().equals("d")) {
				value = jdbcTemplate.update(AgencyTariffQueryUtil.sUpdateAgencyTariffDetail1, new Object[] { MANAGING_OFFICE, AGREEMENT_PERIOD, NOTICE_PERIOD, TERMS_OF_PAYMENT, VESSEL_ATTEN_FEES_SSF, VESSEL_ATTEN_FEES_NON_SSF, SUPERVISION_FEES_SSF, SUPERVISION_FEES_NON_SSF, GST_SSF, GST_NON_SSF, DARDANELLES_IN_SSF, DARDANELLES_IN_NON_SSF, DARDANELLES_OUT_SSF, DARDANELLES_OUT_NON_SSF, COMMUNICATIONS_DARDANELLES_IN_SSF, COMMUNICATIONS_DARDANELLES_IN_NON_SSF, COMMUNICATIONS_DARDANELLES_OUT_SSF, COMMUNICATIONS_DARDANELLES_OUT_NON_SSF, INFORMATION_SERVICE_FEES_SSF, INFORMATION_SERVICE_FEES_NON_SSF, BERTHING_FACILITATE_FEES_SSF, BERTHING_FACILITATE_FEES_NON_SSF, ADMINISTRATIVE_FEE_SSF, ADMINISTRATIVE_FEE_NON_SSF,  VESSEL_ATTEN_BASIC_PAYMENT, AGENCY_FEES_SSF, AGENCY_FEES_NON_SSF, expLadenBasicsPayment,expEmptyBasicsPayment,impLadenBasicsPayment,impEmptyBasicsPayment, EXPORT_LADEN_SSF, EXPORT_LADEN_NON_SSF, EXPORT_EMPTY_SSF, EXPORT_EMPTY_NON_SSF, IMPORT_LADEN_SSF, IMPORT_LADEN_NON_SSF, IMPORT_EMPTY_SSF, IMPORT_EMPTY_NON_SSF, EXPORT_LADEN_TWENTY, EXPORT_LADEN_FOURTY, EXPORT_EMPTY_TWENTY, EXPORT_EMPTY_FOURTY, IMPORT_LADEN_TWENTY, IMPORT_LADEN_FOURTY, IMPORT_EMPTY_TWENTY, IMPORT_EMPTY_FOURTY, TRANS_EXPORT_LADEN_TWENTY, TRANS_EXPORT_LADEN_FOURTY, TRANS_EXPORT_EMPTY_TWENTY, TRANS_EXPORT_EMPTY_FOURTY, TRANS_IMPORT_LADEN_TWENTY, TRANS_IMPORT_LADEN_FOURTY, TRANS_IMPORT_EMPTY_TWENTY, TRANS_IMPORT_EMPTY_FOURTY, AGENCY_CONVEYANCE_SSF, AGENCY_CONVEYANCE_NON_SSF, AGENCY_CONVEY_BASIC_PAYMENT,
						AGENCY_COMMUNICATION_SSF, AGENCY_COMMUNICATION_NON_SSF, TRANSPORTATION_SUNDRIES_SSF, TRANSPORTATION_SUNDRIES_NON_SSF,STAMP_DUTY_POST_STAMPS_SSF,STAMP_DUTY_POST_STAMPS_NON_SSF,STAMP_DUTY_POST_STAMPS_BASIC_PAYMENT, AGENCY_COMM_BASIC_PAYMENT, TRANSPORTATION_SUNDRIES_BASIC_PAYMENT, OTHERS_SSF, OTHERS_NON_SSF, OTHERS_BASIC_PAYMENT, CURRENCY_CODE,  TRANSHIPMENT_CURRENCY_CODE,  DEFINITE_FROM, DEFINITE_TO,objAgencyTariffBean.getPol(),TbexpLadenBasicsPayment,TbexpEmptyBasicsPayment,TbimpLadenBasicsPayment,TbimpEmptyBasicsPayment,
						TB_EXPORT_LADEN_SSF,TB_EXPORT_LADEN_NON_SSF,TB_EXPORT_EMPTY_SSF,TB_EXPORT_EMPTY_NON_SSF,TB_IMPORT_LADEN_SSF,TB_IMPORT_LADEN_NON_SSF,TB_IMPORT_EMPTY_SSF,TB_IMPORT_EMPTY_NON_SSF, SLOT_KILL_IMP_BASICS_PAYMENT, SLOT_KILL_EXP_BASICS_PAYMENT, SLOT_KILL_IMPORT_SSF, SLOT_KILL_IMPORT_NON_SSF, SLOT_KILL_EXPORT_SSF, SLOT_KILL_EXPORT_NON_SSF, CORRESPONDENCE_SSF, CORRESPONDENCE_NON_SSF, CORRESPONDENCE_BASIC_PAYMENT, CUSTOMS_CLEARANCE_SSF, CUSTOMS_CLEARANCE_NON_SSF, CUSTOMS_CLEARANCE_BASIC_PAYMENT, CAR_HIRE_SSF, CAR_HIRE_NON_SSF, CAR_HIRE_BASIC_PAYMENT,objAgencyTariffBean.getAgencyTariffId() });
			} else {
				value = jdbcTemplate.update(AgencyTariffQueryUtil.sUpdateAgencyTariffDetail, new Object[] { MANAGING_OFFICE, AGREEMENT_PERIOD, NOTICE_PERIOD, TERMS_OF_PAYMENT, VESSEL_ATTEN_FEES_SSF, VESSEL_ATTEN_FEES_NON_SSF, SUPERVISION_FEES_SSF, SUPERVISION_FEES_NON_SSF, GST_SSF, GST_NON_SSF, DARDANELLES_IN_SSF, DARDANELLES_IN_NON_SSF, DARDANELLES_OUT_SSF, DARDANELLES_OUT_NON_SSF, COMMUNICATIONS_DARDANELLES_IN_SSF, COMMUNICATIONS_DARDANELLES_IN_NON_SSF, COMMUNICATIONS_DARDANELLES_OUT_SSF, COMMUNICATIONS_DARDANELLES_OUT_NON_SSF, INFORMATION_SERVICE_FEES_SSF, INFORMATION_SERVICE_FEES_NON_SSF, BERTHING_FACILITATE_FEES_SSF, BERTHING_FACILITATE_FEES_NON_SSF, ADMINISTRATIVE_FEE_SSF, ADMINISTRATIVE_FEE_NON_SSF, VESSEL_ATTEN_BASIC_PAYMENT, AGENCY_FEES_SSF, AGENCY_FEES_NON_SSF, expLadenBasicsPayment,expEmptyBasicsPayment,impLadenBasicsPayment,impEmptyBasicsPayment, EXPORT_LADEN_SSF, EXPORT_LADEN_NON_SSF, EXPORT_EMPTY_SSF, EXPORT_EMPTY_NON_SSF, IMPORT_LADEN_SSF, IMPORT_LADEN_NON_SSF, IMPORT_EMPTY_SSF, IMPORT_EMPTY_NON_SSF, EXPORT_LADEN_TWENTY, EXPORT_LADEN_FOURTY, EXPORT_EMPTY_TWENTY, EXPORT_EMPTY_FOURTY, IMPORT_LADEN_TWENTY, IMPORT_LADEN_FOURTY, IMPORT_EMPTY_TWENTY, IMPORT_EMPTY_FOURTY, TRANS_EXPORT_LADEN_TWENTY, TRANS_EXPORT_LADEN_FOURTY, TRANS_EXPORT_EMPTY_TWENTY, TRANS_EXPORT_EMPTY_FOURTY, TRANS_IMPORT_LADEN_TWENTY, TRANS_IMPORT_LADEN_FOURTY, TRANS_IMPORT_EMPTY_TWENTY, TRANS_IMPORT_EMPTY_FOURTY, AGENCY_CONVEYANCE_SSF, AGENCY_CONVEYANCE_NON_SSF, AGENCY_CONVEY_BASIC_PAYMENT,
						AGENCY_COMMUNICATION_SSF, AGENCY_COMMUNICATION_NON_SSF, TRANSPORTATION_SUNDRIES_SSF, TRANSPORTATION_SUNDRIES_NON_SSF,STAMP_DUTY_POST_STAMPS_SSF,STAMP_DUTY_POST_STAMPS_NON_SSF,STAMP_DUTY_POST_STAMPS_BASIC_PAYMENT, AGENCY_COMM_BASIC_PAYMENT, TRANSPORTATION_SUNDRIES_BASIC_PAYMENT, OTHERS_SSF, OTHERS_NON_SSF, OTHERS_BASIC_PAYMENT, CURRENCY_CODE, TRANSHIPMENT_CURRENCY_CODE,  DEFINITE_FROM,DEFINITE_TO,objAgencyTariffBean.getPol(),TbexpLadenBasicsPayment,TbexpEmptyBasicsPayment,TbimpLadenBasicsPayment,TbimpEmptyBasicsPayment,
						TB_EXPORT_LADEN_SSF,TB_EXPORT_LADEN_NON_SSF,TB_EXPORT_EMPTY_SSF,TB_EXPORT_EMPTY_NON_SSF,TB_IMPORT_LADEN_SSF,TB_IMPORT_LADEN_NON_SSF,TB_IMPORT_EMPTY_SSF,TB_IMPORT_EMPTY_NON_SSF, SLOT_KILL_IMP_BASICS_PAYMENT, SLOT_KILL_EXP_BASICS_PAYMENT, SLOT_KILL_IMPORT_SSF, SLOT_KILL_IMPORT_NON_SSF, SLOT_KILL_EXPORT_SSF, SLOT_KILL_EXPORT_NON_SSF, CORRESPONDENCE_SSF, CORRESPONDENCE_NON_SSF, CORRESPONDENCE_BASIC_PAYMENT, CUSTOMS_CLEARANCE_SSF, CUSTOMS_CLEARANCE_NON_SSF, CUSTOMS_CLEARANCE_BASIC_PAYMENT, CAR_HIRE_SSF, CAR_HIRE_NON_SSF, CAR_HIRE_BASIC_PAYMENT, objAgencyTariffBean.getAgencyTariffId() });
			}
			
			jdbcTemplate.update(AgencyTariffQueryUtil.deleteSpclCharges, objAgencyTariffBean.getAgencyTariffId());
			for (int i = 0; i < objAgencyTariffBean.getSpclcustomer().size(); i++) {
				objAgencyTariffBean.getSpclcustomer().get(i);
				String spclCustomer = objAgencyTariffBean.getSpclcustomer().get(i).toString();
				jdbcTemplate.update(AgencyTariffQueryUtil.insertSpcltariffCustomer, new Object[] { objAgencyTariffBean.getAgencyTariffId(),objAgencyTariffBean.getPol(), spclCustomer,getmloName(spclCustomer) });
			}
			
			jdbcTemplate.update(AgencyTariffQueryUtil.deleteExcludeMlo, objAgencyTariffBean.getAgencyTariffId());
			for (int i = 0; i < objAgencyTariffBean.getCustomer().size(); i++) {
				objAgencyTariffBean.getCustomer().get(i);
				String  customer = objAgencyTariffBean.getCustomer().get(i).toString();
				jdbcTemplate.update(AgencyTariffQueryUtil.insertExcludeMloCode, new Object[] { objAgencyTariffBean.getAgencyTariffId(),objAgencyTariffBean.getPol(), customer,getmloName(customer) });
			}
			
			if (value != 0) {

				objBean.setSuccess(true);
				objBean.setAgencyTariffId(objAgencyTariffBean.getAgencyTariffId());
//				UserLog userLog = userlogDao.userLogForUpdate(oldAgencyTariffBean, objAgencyTariffBean, NAME_OF_AGENT, userDetails.getUserId());
//				auditLogDao.auditLogForUpdate(oldAgencyTariffBean, objAgencyTariffBean, userLog, null);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in updateVesselSector", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		return objBean;
	}

	@Override
	public void uploadFile(MultipartFile file) {
		
		ArrayList<AgencyTariffBean> lAgencyTariffBean = new ArrayList<>();
		AgencyTariffBean objAgencyTariffBean = null;
		String fileName = file.getOriginalFilename();
		Iterator<Row> rowIterator = null;
		String datestring = "";
		int stopExec = 0;
		Workbook workbook = null;
		try {
			if (fileName.endsWith("xls")) {
				workbook = new HSSFWorkbook(file.getInputStream());
				HSSFSheet sheet = (HSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
			} else if (fileName.endsWith("xlsx")) {
				workbook = new XSSFWorkbook(file.getInputStream());
				XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
			} else {
				System.out.println("Not a valid file format");
			}

			int rowCnt = 0;
			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				rowCnt += 1;
				if (rowCnt > 1) {
					Iterator<Cell> cellIterator = row.cellIterator();
					String sDateCheck = "";
					objAgencyTariffBean = new AgencyTariffBean();
					while (cellIterator.hasNext()) {
						Cell cell = cellIterator.next();
						switch (cell.getCellType()) {
						case Cell.CELL_TYPE_STRING:
							if (cell.getColumnIndex() == 0) {
								objAgencyTariffBean.setAgentName(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 1) {
								objAgencyTariffBean.setAgentAddress(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 2) {
								objAgencyTariffBean.setService(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 3) {
								datestring = cell.getStringCellValue().trim();
								objAgencyTariffBean.setPol(datestring);
							} else if (cell.getColumnIndex() == 4) {
								objAgencyTariffBean.setPrincipal(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 5) {
								objAgencyTariffBean.setCurrency(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 6) {
								objAgencyTariffBean.setEffectiveDate(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 8) {
								objAgencyTariffBean.setNoticePeriodType(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 10) {
								objAgencyTariffBean.setAgencyFeePaymentBasis(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 12) {
								objAgencyTariffBean.setCommissionPaymentBasis(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 18) {
								objAgencyTariffBean.setAgencyConveyancePaymentBasis(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 20) {
								objAgencyTariffBean.setAgencyCommunicationBasis(cell.getStringCellValue().trim());
							} else if (cell.getColumnIndex() == 22) {
								objAgencyTariffBean.setOthersPaymentBasis(cell.getStringCellValue().trim());
							}
							break;
						case Cell.CELL_TYPE_NUMERIC:
							if (cell.getColumnIndex() == 7) {
								objAgencyTariffBean.setNoticePeriod(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 9) {
								objAgencyTariffBean.setAttendanceFeesSSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 11) {
								objAgencyTariffBean.setAgencyFeesSSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 13) {
								objAgencyTariffBean.setExportLadenSSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 14) {
								objAgencyTariffBean.setExportEmptySSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 15) {
								objAgencyTariffBean.setImportLandanSSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 16) {
								objAgencyTariffBean.setImportEmptySSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 17) {
								objAgencyTariffBean.setAgencyConveyanceSSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 19) {
								objAgencyTariffBean.setAgencyCommunicationSSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 21) {
								objAgencyTariffBean.setOthersSSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 23) {
								objAgencyTariffBean.setAttendanceFeesNonSSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 24) {
								objAgencyTariffBean.setAgencyFeesNonSSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 25) {
								objAgencyTariffBean.setExportLadenNonSSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 26) {
								objAgencyTariffBean.setExportEmptyNonSSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 27) {
								objAgencyTariffBean.setImportLandanNonSSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 28) {
								objAgencyTariffBean.setImportEmptyNonSSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 29) {
								objAgencyTariffBean.setAgencyConveyanceNonSSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 30) {
								objAgencyTariffBean.setAgencyCommunicationNonSSF(String.valueOf(cell.getNumericCellValue()));
							} else if (cell.getColumnIndex() == 31) {
								objAgencyTariffBean.setOthersNonSSF(String.valueOf(cell.getNumericCellValue()));
							}

							break;
						}
					}
					lAgencyTariffBean.add(objAgencyTariffBean);
				}

			}
			exportDataToDB(lAgencyTariffBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void exportDataToDB(ArrayList<AgencyTariffBean> lAgencyTariffBean) {
		
		try {

			for (AgencyTariffBean objAgencyTariffBean : lAgencyTariffBean) {
				String NAME_OF_AGENT = null;
				String MANAGING_OFFICE = null;
				// String mlo_Short = objAgencyTariffBean.getAgentName();
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(AgencyTariffQueryUtil.getMloCode, new Object[] { objAgencyTariffBean.getAgentName() });
				for (Map row : rows) {
					NAME_OF_AGENT = (String) row.get("MLO_CODE");
				}
				List<Map<String, Object>> rowOffice = jdbcTemplate.queryForList(AgencyTariffQueryUtil.getCompanyCode, new Object[] { objAgencyTariffBean.getPrincipal() });
				for (Map row : rowOffice) {
					MANAGING_OFFICE = (String) row.get("COMPANY_CODE");
				}
				// String NAME_OF_AGENT =agentName
				String AGENT_ADDRESS = objAgencyTariffBean.getAgentAddress();
				String SECTOR_CODE = objAgencyTariffBean.getService();
				String VOYAGE = objAgencyTariffBean.getVoyage();
				String PORT = objAgencyTariffBean.getPol();
				String CURRENCY_CODE = objAgencyTariffBean.getCurrency();
				// String MANAGING_OFFICE = objAgencyTariffBean.getPrincipal();
				String AGREEMENT_PERIOD = objAgencyTariffBean.getAgreePeriod();
				String INDEFINITE_DATE = objAgencyTariffBean.getEffectiveDate();
				String NOTICE_PERIOD = objAgencyTariffBean.getNoticePeriod();
				String TERMS_OF_PAYMENT = objAgencyTariffBean.getPaymentTerms();
				String VESSEL_ATTEN_FEES_SSF = objAgencyTariffBean.getAttendanceFeesSSF();
				String VESSEL_ATTEN_FEES_NON_SSF = objAgencyTariffBean.getAttendanceFeesNonSSF();
				String VESSEL_ATTEN_BASIC_PAYMENT = objAgencyTariffBean.getAgencyFeePaymentBasis();
				String AGENCY_FEES_SSF = objAgencyTariffBean.getAgencyFeesSSF();
				String AGENCY_FEES_NON_SSF = objAgencyTariffBean.getAgencyFeesNonSSF();
				
			//	String BOX_CO_BASIC_PAYMENT = objAgencyTariffBean.getCommissionPaymentBasis();
				
				String expLadenBasicsPayment = objAgencyTariffBean.getExpLadenPaymentBasics().trim();
				String expEmptyBasicsPayment = objAgencyTariffBean.getExpEmtyPaymentBasics().trim();
				String impLadenBasicsPayment = objAgencyTariffBean.getImpLadenPaymentBasics().trim();
				String impEmptyBasicsPayment = objAgencyTariffBean.getImpEmptyPaymentBasics().trim();
				
				String EXPORT_LADEN_SSF = objAgencyTariffBean.getExportLadenSSF();
				String EXPORT_LADEN_NON_SSF = objAgencyTariffBean.getExportLadenNonSSF();
				String EXPORT_EMPTY_SSF = objAgencyTariffBean.getExportEmptySSF();
				String EXPORT_EMPTY_NON_SSF = objAgencyTariffBean.getExportEmptyNonSSF();
				String IMPORT_LADEN_SSF = objAgencyTariffBean.getImportLandanSSF();
				String IMPORT_LADEN_NON_SSF = objAgencyTariffBean.getImportLandanNonSSF();
				String IMPORT_EMPTY_SSF = objAgencyTariffBean.getImportEmptySSF();
				String IMPORT_EMPTY_NON_SSF = objAgencyTariffBean.getImportEmptyNonSSF();
				String AGENCY_CONVEYANCE_SSF = objAgencyTariffBean.getAgencyConveyanceSSF();
				String AGENCY_CONVEYANCE_NON_SSF = objAgencyTariffBean.getAgencyConveyanceNonSSF();
				String AGENCY_CONVEY_BASIC_PAYMENT = objAgencyTariffBean.getAgencyConveyancePaymentBasis();
				String AGENCY_COMMUNICATION_SSF = objAgencyTariffBean.getAgencyCommunicationSSF();
				String AGENCY_COMMUNICATION_NON_SSF = objAgencyTariffBean.getAgencyCommunicationNonSSF();
				String AGENCY_COMM_BASIC_PAYMENT = objAgencyTariffBean.getAgencyCommunicationBasis();
				String OTHERS_SSF = objAgencyTariffBean.getOthersSSF();
				String OTHERS_NON_SSF = objAgencyTariffBean.getOthersNonSSF();
				String OTHERS_BASIC_PAYMENT = objAgencyTariffBean.getOthersPaymentBasis();
				String NOTICE_PERIOD_TYPE = objAgencyTariffBean.getNoticePeriodType();
				
				// NEWLY ADDED BY SUNDAR FOR SLOT KILL CALCULATION START
				
				String SLOT_KILL_IMPORT_SSF = objAgencyTariffBean.getSlotKillImportSSF();
				String SLOT_KILL_IMPORT_NON_SSF = objAgencyTariffBean.getSlotKillImportNonSSF();
				String SLOT_KILL_EXPORT_SSF = objAgencyTariffBean.getSlotKillExportSSF();
				String SLOT_KILL_EXPORT_NON_SSF = objAgencyTariffBean.getSlotKillExportNonSSF();
				String SLOT_KILL_IMP_BASICS_PAYMENT = objAgencyTariffBean.getSlotKillImpPaymentBasics().trim();
				String SLOT_KILL_EXP_BASICS_PAYMENT = objAgencyTariffBean.getSlotKillExpPaymentBasics().trim();
				
				String CORRESPONDENCE_SSF = objAgencyTariffBean.getCorrespondenceSSF(); // NEWLY ADDED BY JAWAHIR
				String CORRESPONDENCE_NON_SSF = objAgencyTariffBean.getCorrespondenceNonSSF(); // NEWLY ADDED BY JAWAHIR
				String CORRESPONDENCE_BASIC_PAYMENT = objAgencyTariffBean.getCorrespondenceBasis().trim(); // NEWLY ADDED BY JAWAHIR

				String CUSTOMS_CLEARANCE_SSF = objAgencyTariffBean.getCustomsClearanceSSF(); // NEWLY ADDED BY JAWAHIR
				String CUSTOMS_CLEARANCE_NON_SSF = objAgencyTariffBean.getCustomsClearanceNonSSF(); // NEWLY ADDED BY JAWAHIR
				String CUSTOMS_CLEARANCE_BASIC_PAYMENT = objAgencyTariffBean.getCustomsClearanceBasis().trim(); // NEWLY ADDED BY JAWAHIR

				String CAR_HIRE_SSF = objAgencyTariffBean.getCarHireSSF(); // NEWLY ADDED BY JAWAHIR
				String CAR_HIRE_NON_SSF = objAgencyTariffBean.getCarHireNonSSF(); // NEWLY ADDED BY JAWAHIR
				String CAR_HIRE_BASIC_PAYMENT = objAgencyTariffBean.getCarHireBasis().trim(); // NEWLY ADDED BY JAWAHIR
				
				// NEWLY ADDED BY SUNDAR FOR SLOT KILL CALCULATION END
				
				String active = "Y";
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String CREATED_BY = userDetails.getUserId();
				System.out.println(AGENCY_COMM_BASIC_PAYMENT);
				jdbcTemplate.update(AgencyTariffQueryUtil.sAgencyTariffDetail, new Object[] { NAME_OF_AGENT, AGENT_ADDRESS, MANAGING_OFFICE, AGREEMENT_PERIOD, NOTICE_PERIOD, TERMS_OF_PAYMENT, VESSEL_ATTEN_FEES_SSF, VESSEL_ATTEN_FEES_NON_SSF, VESSEL_ATTEN_BASIC_PAYMENT, AGENCY_FEES_SSF, AGENCY_FEES_NON_SSF, expLadenBasicsPayment,expEmptyBasicsPayment,impLadenBasicsPayment,impEmptyBasicsPayment, EXPORT_LADEN_SSF, EXPORT_LADEN_NON_SSF, EXPORT_EMPTY_SSF, EXPORT_EMPTY_NON_SSF, IMPORT_LADEN_SSF, IMPORT_LADEN_NON_SSF, IMPORT_EMPTY_SSF, IMPORT_EMPTY_NON_SSF, AGENCY_CONVEYANCE_SSF, AGENCY_CONVEYANCE_NON_SSF,
						AGENCY_CONVEY_BASIC_PAYMENT, AGENCY_COMMUNICATION_SSF, AGENCY_COMMUNICATION_NON_SSF, AGENCY_COMM_BASIC_PAYMENT, OTHERS_SSF, OTHERS_NON_SSF, OTHERS_BASIC_PAYMENT, active, CURRENCY_CODE, SECTOR_CODE, PORT, VOYAGE, INDEFINITE_DATE, CREATED_BY, NOTICE_PERIOD_TYPE, SLOT_KILL_IMP_BASICS_PAYMENT, SLOT_KILL_EXP_BASICS_PAYMENT, SLOT_KILL_IMPORT_SSF, SLOT_KILL_IMPORT_NON_SSF, SLOT_KILL_EXPORT_SSF, SLOT_KILL_EXPORT_NON_SSF, CORRESPONDENCE_SSF, CORRESPONDENCE_NON_SSF, CORRESPONDENCE_BASIC_PAYMENT, CUSTOMS_CLEARANCE_SSF, CUSTOMS_CLEARANCE_NON_SSF, CUSTOMS_CLEARANCE_BASIC_PAYMENT, CAR_HIRE_SSF, CAR_HIRE_NON_SSF, CAR_HIRE_BASIC_PAYMENT });
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in inserting into the bank table", e);
		}

	}

	@Override
	public AgencyTariffResultBean getPrincipal() {
		
		AgencyTariffResultBean principalList = new AgencyTariffResultBean();
		List lPricipalList = new ArrayList();
		lPricipalList = jdbcTemplate.query(AgencyTariffQueryUtil.getCompanyList, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
		principalList.setPrincipalList(lPricipalList);
		principalList.setMessage("success");
		return principalList;
	}

	@Override
	public AgencyTariffResultBean getMLO() {
		
		AgencyTariffResultBean mloList = new AgencyTariffResultBean();
		List lMloList = new ArrayList();
		lMloList = jdbcTemplate.query(AgencyTariffQueryUtil.getMloList, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
		mloList.setMloList(lMloList);
		mloList.setMessage("success");
		return mloList;
	}

	public List<AgencyTariffBean> getTempPOLList() {
		
		List<AgencyTariffBean> polList = new ArrayList<>();
		polList = jdbcTemplate.query(AgencyTariffQueryUtil.getPOLQuery, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
		return polList;
	}

	public List<AgencyTariffBean> getTempMLOList() {
		
		List<AgencyTariffBean> mloList = new ArrayList<>();
		mloList = jdbcTemplate.query(AgencyTariffQueryUtil.getMloList, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
		return mloList;
	}

	@Override
	public AgencyTariffResultBean getSlot() {
		
		AgencyTariffResultBean slotList = new AgencyTariffResultBean();
		List lSlotList = new ArrayList();
		lSlotList = jdbcTemplate.query(AgencyTariffQueryUtil.getSlotList, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
		slotList.setSlotList(lSlotList);
		slotList.setMessage("success");
		return slotList;
	}

	public List<AgencyTariffBean> getTempSlotList() {
		
		List<AgencyTariffBean> slotList = new ArrayList<>();
		slotList = jdbcTemplate.query(AgencyTariffQueryUtil.getSlotList, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
		return slotList;
	}

	@Override
	public AgencyTariffResultBean copyAgent(String agentId, String copyAgentId,int agencyTariffId) throws CustomException {
		
		AgencyTariffResultBean objagencyTariffResultBean = new AgencyTariffResultBean();
		int limit = 1000;
		int offset = 1000;
	//	jdbcTemplate.update(AgencyTariffQueryUtil.deletePol, copyAgentId);
	//	jdbcTemplate.update(AgencyTariffQueryUtil.deleteMloCodes, copyAgentId);
	//	jdbcTemplate.update(AgencyTariffQueryUtil.deleteSlotCodes, copyAgentId);
	//	jdbcTemplate.update(AgencyTariffQueryUtil.deleteExtraCharges, copyAgentId);
		String agrePeriod="",port="";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(AgencyTariffQueryUtil.GET_AGREE_PERIOD,new Object[]{agencyTariffId});
		for (Map row : rows) {
			 agrePeriod=(String) row.get("AGREEMENT_PERIOD");
			 port=(String) row.get("port");
		}
		jdbcTemplate.update(AgencyTariffQueryUtil.updateMlo, copyAgentId,port);
		
		//String agree = jdbcTemplate.queryForObject(AgencyTariffQueryUtil.GET_AGREE_PERIOD, String.class, agencyTariffId);
int agencyTariffId1=0;

		if ("d".equalsIgnoreCase(agrePeriod)) {
			
			jdbcTemplate.update(AgencyTariffQueryUtil.copyTariffAgree, new Object[] { copyAgentId, agencyTariffId });
			agencyTariffId1=jdbcTemplate.queryForObject(AgencyTariffQueryUtil.GET_AGENCY_TARIFF_ID, Integer.class);
			jdbcTemplate.update(AgencyTariffQueryUtil.COPY_SLOT_MAPPING, new Object[] { copyAgentId, agencyTariffId1,agencyTariffId });
			jdbcTemplate.update(AgencyTariffQueryUtil.COPY_MLO_MAPPING, new Object[] { copyAgentId, agencyTariffId1,agencyTariffId });
			jdbcTemplate.update(AgencyTariffQueryUtil.COPY_EXTRA_CHARGE, new Object[] { copyAgentId, agencyTariffId1,agencyTariffId });
			//jdbcTemplate.update(AgencyTariffQueryUtil.CopyPolCode, new Object[] { copyAgentId, agentId });
		} else {
			jdbcTemplate.update(AgencyTariffQueryUtil.copyTariff, new Object[] { copyAgentId, agencyTariffId });
			agencyTariffId1=jdbcTemplate.queryForObject(AgencyTariffQueryUtil.GET_AGENCY_TARIFF_ID, Integer.class);
			jdbcTemplate.update(AgencyTariffQueryUtil.COPY_MLO_MAPPING, new Object[] { copyAgentId, agencyTariffId1,agencyTariffId });
			jdbcTemplate.update(AgencyTariffQueryUtil.COPY_SLOT_MAPPING, new Object[] { copyAgentId, agencyTariffId1,agencyTariffId});
			jdbcTemplate.update(AgencyTariffQueryUtil.COPY_EXTRA_CHARGE, new Object[] { copyAgentId, agencyTariffId1,agencyTariffId });
			//jdbcTemplate.update(AgencyTariffQueryUtil.CopyPolCode, new Object[] { copyAgentId, agentId });
		}
		objagencyTariffResultBean.setlAgencyTariffBean(getAgencyTariffList(limit, offset));
		objagencyTariffResultBean.setSuccess(true);
		return objagencyTariffResultBean;
	}

	@Override
	public AgencyTariffResultBean getActiveAgentName() {
		
		AgencyTariffResultBean activeAgentNameList = new AgencyTariffResultBean();
		List lAgentName = new ArrayList();
		try {
			lAgentName = jdbcTemplate.query(AgencyTariffQueryUtil.getActiveAgent, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
			activeAgentNameList.setActiveAgentNameList(lAgentName);
			activeAgentNameList.setMessage("success");
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Mlo", e);
		}
		return activeAgentNameList;
	}

	@Override
	public AgencyTariffResultBean getCommonFunctionForList() {
		AgencyTariffResultBean objagencyTariffResultBean = new AgencyTariffResultBean();

		List lAgentName = new ArrayList();
		lAgentName = jdbcTemplate.query(AgencyTariffQueryUtil.getMloQuery1, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
		objagencyTariffResultBean.setAgentNameList(lAgentName);

		List lCurrencyRequest = new ArrayList();
		lCurrencyRequest = jdbcTemplate.query(AgencyTariffQueryUtil.getCurrency, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
		objagencyTariffResultBean.setCurrencyList(lCurrencyRequest);

		List lServiceRequest = new ArrayList();
		lServiceRequest = jdbcTemplate.query(AgencyTariffQueryUtil.getServiceQuery, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
		objagencyTariffResultBean.setServiceList(lServiceRequest);

		List lPricipalList = new ArrayList();
		lPricipalList = jdbcTemplate.query(AgencyTariffQueryUtil.getCompanyList, new BeanPropertyRowMapper<>(AgencyTariffBean.class));
		objagencyTariffResultBean.setPrincipalList(lPricipalList);

		objagencyTariffResultBean.setSuccess(true);
		return objagencyTariffResultBean;
	}

	@Override
	public List<AgencyCommissionBean> getAgencyCommissionList(AgencyCommissionBean commissionBean) {
		List<AgencyCommissionBean> commissionList=new ArrayList<>();
		String whereCondition="";
		String query ="";
		String voyageHub ="";
		String Formcode = "F0292";
		String Exporttype=".xls";
		String ExportName="agencyCommission";
		
		try{
			
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(commissionBean.getFromDate())))	{
				whereCondition =whereCondition+ " and a.sailing_dt::date  >=   to_date('"+commissionBean.getFromDate()+"','dd/mm/yyyy') ";
			}
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(commissionBean.getToDate())) )	{
				whereCondition =whereCondition+ " and a.sailing_dt::date  <=   to_date('"+commissionBean.getToDate()+"','dd/mm/yyyy') ";
			}
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(commissionBean.getAgentCode())))	{
				
				// Split comma
				String[] agentArray = commissionBean.getAgentCode().split(",");

				// Convert array to SQL-compatible string format ('SARGT','SASCT')
				String agentCode = Arrays.stream(agentArray).map(code -> "'" + code.trim() + "'")
						.collect(Collectors.joining(","));
				
				//whereCondition =whereCondition+ " and name_of_agent='"+commissionBean.getAgentCode()+"' "; 
				whereCondition =whereCondition+ " and name_of_agent IN (" + agentCode + ") ";
			}
			
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(commissionBean.getVoyageHub())))	{
				voyageHub =  " and sec_company_code='"+commissionBean.getVoyageHub()+"' ";
			}
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(commissionBean.getPol())))	{
				
				// Split comma
				String[] polArray = commissionBean.getPol().split(",");

				// Convert array to SQL-compatible string format ('SARGT','SASCT')
				String polCode = Arrays.stream(polArray).map(code -> "'" + code.trim() + "'")
						.collect(Collectors.joining(","));
				
				//whereCondition =whereCondition+ " and pol='"+commissionBean.getPol()+"' ";
				//whereCondition =whereCondition+ " and b.port='"+commissionBean.getPol()+"' ";
				whereCondition =whereCondition+ " and b.port IN (" + polCode + ")";
			}
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(commissionBean.getMonthYear()))) 	{
				String monthYear = commissionBean.getMonthYear();
				String[] parts = monthYear.split("-");
				String month = parts[0].toUpperCase();  
				String year = parts[1];
				
				whereCondition =whereCondition+ " and replace(upper(to_char(a.sailing_dt::date,'month')),' ','') ='"+month+"' and  to_char(a.sailing_dt::date,'YYYY')='"+year+"'   ";
			}
			if(!"".equalsIgnoreCase(CommonExcelUtils.checkEmptyString(commissionBean.getSector())))	{

				// Split comma
				String[] sectorArray = commissionBean.getSector().split(",");

				// Convert array to SQL-compatible string format ('SARGT','SASCT')
				String sectorCode = Arrays.stream(sectorArray).map(code -> "'" + code.trim() + "'")
						.collect(Collectors.joining(","));
				
				//whereCondition =whereCondition+ " and pol='"+commissionBean.getPol()+"' ";
				//whereCondition =whereCondition+ " and sector_code='"+commissionBean.getSector()+"' ";
				whereCondition =whereCondition+ " and sector_code IN (" + sectorCode + ") ";
			}
			
			query = " with a as ( "+
			 " select distinct l.voyage_id,pol, "+
			 "  port_sequence, sailing_dt::date sailing_dt ,vessel_name,sector_code  from loading_summary l inner join voyage v on l.voyage_id=v.voyage_id   "+   
			 " inner join vessel_master vm on vm.vessel_code=v.vessel_id inner join sector_master on sector_code=sector_id "+voyageHub+" ),     "+
			 /*" b as ( "+
			 "  select name_of_agent,AT.currency_code,mty_imports,mty_imports_rate,mty_exports,mty_exports_rate,laden_imports,laden_imports_rate,laden_exports,laden_exports_rate , "
			 + "laden_export20_rate ,laden_export40_rate ,laden_export20  ,laden_export40 , "+
			 "   mty_imports*mty_imports_rate as total_mty_imports,mty_exports*mty_exports_rate as total_mty_exports,  "+
			 "  laden_imports*laden_imports_rate as total_laden_imports,case when laden_exports_rate =0 then (laden_export20_rate * laden_export20) + (laden_export40_rate * laden_export40) else laden_exports*laden_exports_rate end as total_laden_exports,  "+
			 "  AC.voyage,AC.port_sequence,AC.port  ,husbandary_fee,communication,conyeyance, other        "+
			 "    from agency_tariff_calc AC inner join agency_tariff AT on AC.port=AT.port and AT.active='Y' "+
			 " ) "+*/
			 " b as ( select name_of_agent, AT.currency_code, mty_imports, "+
			 " case when AC.port in (select port from ex_rate_applicable_ports_for_morrocco) then mty_import_twenty_rate else mty_imports_rate end as mty_imports_rate, mty_exports, "+
			 " case when AC.port in (select port from ex_rate_applicable_ports_for_morrocco) then mty_export_twenty_rate else mty_exports_rate end as mty_exports_rate, laden_imports, "+
			 " case when AC.port in (select port from ex_rate_applicable_ports_for_morrocco) then laden_import_twenty_rate else laden_imports_rate end as laden_imports_rate, laden_exports, "+
			 " case when AC.port in (select port from ex_rate_applicable_ports_for_morrocco) then laden_export_twenty_rate else laden_exports_rate end as laden_exports_rate, "+ 
			 " case when AC.port in (select port from ex_rate_applicable_ports_for_morrocco) then laden_export_twenty_rate else laden_export20_rate end as laden_export20_rate, "+ 
			 " case when AC.port in (select port from ex_rate_applicable_ports_for_morrocco) then laden_export_fourty_rate else laden_export40_rate end as laden_export40_rate, mty_import20, mty_import40, mty_export20, mty_export40, laden_import20,laden_import40, laden_export20, laden_export40, "+    
			 " case when AC.port in (select port from ex_rate_applicable_ports_for_morrocco) then mty_imports*mty_import_twenty_rate else mty_imports*mty_imports_rate end as total_mty_imports, "+
			 " case when AC.port in (select port from ex_rate_applicable_ports_for_morrocco) then mty_exports*mty_export_twenty_rate else mty_exports*mty_exports_rate end as total_mty_exports, "+    
			 " case when AC.port in (select port from ex_rate_applicable_ports_for_morrocco) then laden_imports*laden_import_twenty_rate else laden_imports*laden_imports_rate end as total_laden_imports, "+
			 " case when AC.port in (select port from ex_rate_applicable_ports_for_morrocco) then laden_exports*laden_export_twenty_rate "+ 
			 " else (case when laden_exports_rate =0 then (laden_export20_rate * laden_export20) + (laden_export40_rate * laden_export40) else laden_exports*laden_exports_rate end) end as total_laden_exports, "+    
			 " AC.voyage, AC.port_sequence, AC.port, husbandary_fee, communication, conyeyance, other from agency_tariff_calc AC inner join agency_tariff AT on AC.port=AT.port and AT.active='Y' "+
			 " ) "+
			 " select distinct name_of_agent,vendor_name as agentCode,sector_code sectorCode,vessel_name vesselName,voyage_id voyageId,pol,b.port_sequence,(select to_char(a.sailing_dt::date, 'MON-YY')) as monthYear ,  "+
			 "   to_char(a.sailing_dt,'dd/mm/yyyy') sailingDate ,   "+
			 "  mty_imports emptyImport,laden_imports ladenImport, mty_exports emptyExport,laden_exports ladenExport, "+
			 " coalesce(laden_export20_rate,0) as laden_export20_rate ,coalesce(laden_export40_rate,0) as laden_export40_rate, "+
//			 " coalesce(laden_export20,0) as laden_export20 ,coalesce(laden_export40,0) as laden_export40,"+
			 " coalesce(mty_import20,0) as mty_import20, coalesce(mty_import40,0) as mty_import40, coalesce(mty_export20,0) as mty_export20, coalesce(mty_export40,0) as mty_export40, coalesce(laden_import20,0) as laden_import20,coalesce(laden_import40,0) as laden_import40, coalesce(laden_export20,0) as laden_export20 ,coalesce(laden_export40,0) as laden_export40,"+
			 "   coalesce(mty_imports_rate,0) as mty_imports_rate, coalesce(mty_exports_rate,0) as mty_exports_rate, "+
			 " coalesce(laden_imports_rate,0) as laden_imports_rate, coalesce(laden_exports_rate,0) as laden_exports_rate, "+
			 " coalesce(total_mty_imports,0) as total_mty_imports, coalesce(total_laden_imports,0) as total_laden_imports ,  "+
			 "  coalesce(total_mty_exports,0) as total_mty_exports, coalesce(total_laden_exports,0) as total_laden_exports   , "+
			 " coalesce(total_mty_imports+total_laden_imports,0) as importTotalUSD,  "+
			 "  coalesce(total_mty_exports+total_laden_exports,0) as exportTotalUSD ,husbandary_fee,communication,conyeyance, other    "+
			 " from a,b, vendor_master where a.voyage_id=b.voyage and a.port_sequence=b.port_sequence         "+
			 " and vendor_master.vendor_code=name_of_agent and vendor_master.vendor_active = 'Y' and CASE WHEN vendor_master.acct_head_code = 'VMLH0001' AND pol in (select DISTINCT unnest(string_to_array(port, ',')) from vendor_port_mapping where acct_head_code = (select distinct acct_head_code from vendor_master where vendor_master.acct_head_code = 'VMLH0001')) AND a.sailing_dt::date >= '2025-01-10' and voyage_id not in ('REMA-0001', 'SAPH-0029', 'GHOP-25001') THEN FALSE ELSE TRUE end and CASE WHEN vendor_master.acct_head_code =  'VNOA0002' "
			 + "AND pol in (select DISTINCT unnest(string_to_array(port, ',')) from vendor_port_mapping where acct_head_code = (select distinct acct_head_code from vendor_master where vendor_master.acct_head_code = 'VNOA0002')) AND a.sailing_dt::date < '2025-01-10' THEN FALSE ELSE TRUE END and CASE WHEN vendor_master.acct_head_code = 'VNOA0002' AND pol in (select DISTINCT unnest(string_to_array(port, ',')) from vendor_port_mapping where acct_head_code = (select distinct acct_head_code from vendor_master where vendor_master.acct_head_code = 'VNOA0002')) AND a.sailing_dt::date >= '2025-01-10' and voyage_id in ('REMA-0001', 'SAPH-0029', 'GHOP-25001') THEN FALSE ELSE TRUE END "
			 + "and CASE WHEN vendor_master.acct_head_code = 'VORE0002' AND pol = 'ESALG' AND a.sailing_dt::date >= '2024-09-21' THEN FALSE ELSE TRUE end and CASE WHEN vendor_master.acct_head_code =  'VNOA0001' AND pol = 'ESALG' AND a.sailing_dt::date < '2024-09-21' THEN FALSE ELSE TRUE END  "+whereCondition+" order by voyage_id,b.port_sequence asc ";
			 
			
			System.out.println(query);
			
			
	
			commissionList=jdbcTemplate.query(query,new BeanPropertyRowMapper<>(AgencyCommissionBean.class));
			for(AgencyCommissionBean bean : commissionList) {
				bean.setTotal(bean.getTotal_mty_imports()+bean.getTotal_laden_imports()+bean.getTotal_mty_exports()+bean.getTotal_laden_exports()+bean.getHusbandary_fee()+bean.getCommunication()+bean.getConyeyance()+bean.getOther());;
				
			}
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		}catch(Exception e){
			e.printStackTrace();
		}
		return commissionList;
	}

	@Override
	public List<SelectivityBean> getAgentList() {
		List<SelectivityBean> agentList=new ArrayList<>();
		try{
			agentList=jdbcTemplate.query(AgencyTariffQueryUtil.SELECT_AGENT_LIST,new BeanPropertyRowMapper<>(SelectivityBean.class));
		}catch(Exception e){
			e.printStackTrace();
		}
		return agentList;
	}
	
	@Override
	public List<AgencyCommissionBean> getCompanyList(String agentCode) {
		
		List<AgencyCommissionBean> lAgencyCommissionBean = new ArrayList<>();
		try {
			
			List<String> vendorCodes = Arrays.asList(agentCode.split(","));
			  String joinedCodes = vendorCodes.stream()
                      .map(code -> "'" + code.trim() + "'")
                      .collect(Collectors.joining(","));
			  
			  String Query ="select distinct mh.company_code as id, cm.company_code||'-'||cm.short_name as text from mda_hdr mh inner join company_master cm on cm.company_code = mh.company_code"
			  		+"  where supplier_code in (select distinct acct_head_code from vendor_agent_mapping where vendor_code IN("+joinedCodes+")) and mh.company_code not in ('C0003') order by mh.company_code asc";
	        
	        	List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);
			for (Map row : rows) {
				AgencyCommissionBean bean = new AgencyCommissionBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				lAgencyCommissionBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lAgencyCommissionBean;
	}
	
	@Override
	public List<AgencyCommissionBean> getPortList(String agentCode) {
		
		List<AgencyCommissionBean> lAgencyCommissionBean = new ArrayList<>();
		try {
			

			List<String> vendorCodes = Arrays.asList(agentCode.split(","));
			  String joinedCodes = vendorCodes.stream()
                      .map(code -> "'" + code.trim() + "'")
                      .collect(Collectors.joining(","));
	        
			 String query = "select distinct atc.port as id, atc.port as text from agency_tariff_calc atc inner join agency_tariff at on at.port = atc.port "
			 		+ " inner join vendor_agent_mapping vam on vam.vendor_code = at.name_of_agent where name_of_agent IN("+joinedCodes+") and null_or_empty(atc.port)=false";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
			for (Map row : rows) {
				AgencyCommissionBean bean = new AgencyCommissionBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				lAgencyCommissionBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lAgencyCommissionBean;
	}
	
	//ADDED BY GOKUL
	@Override
	public List<AgencyCommissionBean> getSectorList(String companyCode) {
		
		List<AgencyCommissionBean> lAgencyCommissionBean = new ArrayList<>();
		try {
			List<String> vendorCodes = Arrays.asList(companyCode.split(","));
			  String joinedCodes = vendorCodes.stream()
                    .map(code -> "'" + code.trim() + "'")
                    .collect(Collectors.joining(","));
			  
			String query = "select distinct sector_code as id, sector_code as text  from sector_master where sec_company_code in("+joinedCodes+")";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(query);
			for (Map row : rows) {
				AgencyCommissionBean bean = new AgencyCommissionBean();
				bean.setId((String) row.get("id"));
				bean.setText((String) row.get("text"));
				lAgencyCommissionBean.add(bean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);

		}
		return lAgencyCommissionBean;
	}

//	@Override
//	public void insertFiles(String agencyTariffId, String filename, String path) {
//		try {
////			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource); 	
//			 	jdbcTemplate.update(AgencyTariffQueryUtil.INSERT_FILES, new Object[] { agencyTariffId, filename,path });
//			 
//		}catch (Exception se) {
//			se.printStackTrace();
//			throw se;
//		}
//		
//	}
//
//	@Override
//	public boolean deleteFile(AgencyTariffBean objAgencyTariffBean) {
//		// TODO Auto-generated method stub
//		boolean isdeleted = false;
//
//		try {
//			isdeleted = deleteSavedFiles(objAgencyTariffBean.getAgencyTariffId(),objAgencyTariffBean.getFilename());
//			jdbcTemplate.update(AgencyTariffQueryUtil.delete_Files, String.valueOf(objAgencyTariffBean.getAgencyTariffId()),objAgencyTariffBean.getFilename());
//			
//		} catch (Exception e) {
//			e.printStackTrace();
//			isdeleted= false;
//		}
//		return isdeleted;
//	}
	
//	private boolean deleteSavedFiles(int agencyTariffId, String filename) {
//		boolean result = false;
//		try { 
//			
//		 String filepath = ConfigurationProps.quotationFilesPath+"/"+agencyTariffId+"/"+filename;
//		 File file = new File(filepath);
//		 result = Files.deleteIfExists(file.toPath());
// 
//        } 
//        catch(NoSuchFileException e) 
//        { 
//            System.out.println("No such file/directory exists"); 
//        } 
//        catch(DirectoryNotEmptyException e) 
//        { 
//            System.out.println("Directory is not empty."); 
//        } 
//        catch(IOException e) 
//        { 
//            System.out.println("Invalid permissions."); 
//        } 
//
//        System.out.println("Deletion successful.");
//        
//		if (result) {
//			return true;
//		} else {
//			return false;
//		}
//	}
	
	//END
	
	@Override
	public List<AgencyTariffBean> getAgencyRefreshData() {

		List<AgencyTariffBean> voyageList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String query = " set datestyle to DMY";
			jdbcTemplate.execute(query);

			voyageList = jdbcTemplate.query(AgencyTariffQueryUtil.GET_AGENCY_TARIFF_REFRESH_VOYAGE_LIST, new Object[] {}, new BeanPropertyRowMapper<>(AgencyTariffBean.class));

		} catch (Exception e) {
			e.printStackTrace();

		}
		return voyageList;
	}
	
	@Override
	public List<AgencyTariffBean> getAgencyTPRefreshData() {

		List<AgencyTariffBean> voyageList = new ArrayList<>();
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

			String query = " set datestyle to DMY";
			jdbcTemplate.execute(query);

			voyageList = jdbcTemplate.query(AgencyTariffQueryUtil.GET_AGENCY_TARIFF_REFRESH_TP_VOYAGE_LIST, new Object[] {}, new BeanPropertyRowMapper<>(AgencyTariffBean.class));

		} catch (Exception e) {
			e.printStackTrace();

		}
		return voyageList;
	}
	
}
