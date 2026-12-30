package com.feedertech.operations.vesselapproval;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Types;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFHeader;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Header;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.RegionUtil;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFPrintSetup;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BatchPreparedStatementSetter;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.commercial.bunkerRate.BunkerRateQueryUtil;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.GeneralLedgerProcedureBean;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.controlscreen.charterhiremaster.CharterHireMasterQueryUtil;
import com.feedertech.finance.controlscreen.customer.CustomerMasterQueryUtil;
import com.feedertech.finance.creditnote.CreditNoteQueryUtil;
import com.feedertech.finance.invoice.generalInvoice.GeneralInvoiceQueryUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDetailBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceQueryUtil;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceResultBean;
import com.feedertech.finance.transaction.approvals.charterOutApproval.CharterOutApprovalQueryUtil;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.vessel.VesselMasterMsgUtil;

@Repository
public class VesselApprovalDAOImpl implements VesselApprovalDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselApprovalDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	DecimalFormat df = new DecimalFormat("#.##");
	@Override
	public List<VesselMasterBean> getVesselApprovalList(int limit, int offset) throws Exception {
		List<VesselMasterBean> lVesselApprovalBean = new ArrayList<>();
		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_VESSELAPPROVAL_LIST);
			for (Map<String, Object> row : lRows) {
				VesselMasterBean vesselApprovalBean = new VesselMasterBean();
				vesselApprovalBean.setVesselApprovalId(( Long.parseLong(row.get("VESSEL_APPROVAL_ID").toString())) );
				vesselApprovalBean.setVesselName((String) row.get("VESSEL_NAME"));
				vesselApprovalBean.setStatus((String) row.get("STATUS"));
				if (vesselApprovalBean.getStatus().equalsIgnoreCase("D")) {
					vesselApprovalBean.setStatusName("Draft");
				} else if (vesselApprovalBean.getStatus().equalsIgnoreCase("A")) {
					vesselApprovalBean.setStatusName("Approved");
				} else if (vesselApprovalBean.getStatus().equalsIgnoreCase("RA")) {
					vesselApprovalBean.setStatusName("Request Approval");
				} else if (vesselApprovalBean.getStatus().equalsIgnoreCase("P")) {
					vesselApprovalBean.setStatusName("Approved");
				} else if (vesselApprovalBean.getStatus().equalsIgnoreCase("C")) {
					vesselApprovalBean.setStatusName("Cancelled");
				}
				lVesselApprovalBean.add(vesselApprovalBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		try {
			auditLogDao.auditLogForInsertList("","F0234","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lVesselApprovalBean;
	}

	@Override
	public List<VesselMasterBean> getVesselApprovalPostList(int limit, int offset,String type) throws Exception {
		List<VesselMasterBean> lVesselApprovalBean = new ArrayList<>();
		try {
			String wrndtn = "";
			if(type.equals("O") ){
				wrndtn = " and redelivered = 'N' ";
			}else{
				wrndtn = " and redelivered = 'Y' "; 
			}
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_VESSELAPPROVAL_POST_FIXTURE_LIST+wrndtn+" order by VESSEL_APPROVAL_ID desc ");
			for (Map<String, Object> row : lRows) {
				VesselMasterBean vesselApprovalBean = new VesselMasterBean();
				vesselApprovalBean.setVesselApprovalId((Long) row.get("VESSEL_APPROVAL_ID"));
				//vesselApprovalBean.setVesselApprovalId(((BigDecimal) row.get("VESSEL_APPROVAL_ID")).longValueExact());
				vesselApprovalBean.setVesselName((String) row.get("VESSEL_NAME"));
				vesselApprovalBean.setStatus((String) row.get("STATUS"));
				if (vesselApprovalBean.getStatus().equalsIgnoreCase("D")) {
					vesselApprovalBean.setStatusName("Draft");
				} else if (vesselApprovalBean.getStatus().equalsIgnoreCase("A")) {
					vesselApprovalBean.setStatusName("Approved");
				} else if (vesselApprovalBean.getStatus().equalsIgnoreCase("RA")) {
					vesselApprovalBean.setStatusName("Request Approval");
				} else if (vesselApprovalBean.getStatus().equalsIgnoreCase("P")) {
					vesselApprovalBean.setStatusName("OP Approve Pending");
				}
				if( row.get("redelivered").toString().equals("Y") ){
					vesselApprovalBean.setRedelivered(true);
				}else{
					vesselApprovalBean.setRedelivered(false);
				}
				lVesselApprovalBean.add(vesselApprovalBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
		try {
			auditLogDao.auditLogForInsertList("","F3617","","LIST");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return lVesselApprovalBean;
	}

	@Override
	public boolean updateVesselMasterBean(VesselMasterBean objVesselMasterBean) throws Exception {
		boolean isAdded = false;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		int i = 0;
		int j = 0;
		int l=0;
		try {
			i = jdbcTemplate.update(VesselApprovalQueryUtil.UPDATE_VESSEL_MASTER, new Object[] { 
		            objVesselMasterBean.getBreadth(), objVesselMasterBean.getBuilt(), objVesselMasterBean.getCallSign(), // 1-3
		            objVesselMasterBean.getCls(), objVesselMasterBean.getCraneCapacity(), objVesselMasterBean.getDwt(), // 4-6
		            objVesselMasterBean.getEffectiveTeus(), objVesselMasterBean.getFlagOfficialNumber(), // 7-8
		            objVesselMasterBean.getFomeCons8Kts(), objVesselMasterBean.getFomeCons9Kts(), // 9-10
		            objVesselMasterBean.getFomeCons10Kts(), objVesselMasterBean.getFomeCons11Kts(), // 11-12
		            objVesselMasterBean.getFomeCons12Kts(), objVesselMasterBean.getFomeCons13Kts(), // 13-14
		            objVesselMasterBean.getFomeCons14Kts(), objVesselMasterBean.getFomeCons15Kts(), // 15-16
		            objVesselMasterBean.getFomeCons16Kts(), objVesselMasterBean.getFomeCons17Kts(), // 17-18
		            objVesselMasterBean.getFomeCons18Kts(), objVesselMasterBean.getFoPortCons8Kts(), // 19-20
		            objVesselMasterBean.getFoPortCons9Kts(), objVesselMasterBean.getFoPortCons10Kts(), // 21-22
		            objVesselMasterBean.getFoPortCons11Kts(), objVesselMasterBean.getFoPortCons12Kts(), // 23-24
		            objVesselMasterBean.getFoPortCons13Kts(), objVesselMasterBean.getFoPortCons14Kts(), // 25-26
		            objVesselMasterBean.getFoPortCons15Kts(), objVesselMasterBean.getFoPortCons16Kts(), // 27-28
		            objVesselMasterBean.getFoPortCons17Kts(), objVesselMasterBean.getFoPortCons18Kts(), // 29-30
		            objVesselMasterBean.getFoType(), objVesselMasterBean.getFuelOilCst(), // 31-32
		            objVesselMasterBean.getFreshWaterCapacity(), objVesselMasterBean.getGearedString(), // 33-34
		            objVesselMasterBean.getGrtNrt(), objVesselMasterBean.getHighCubeLoad(), // 35-36
		            objVesselMasterBean.getImoNumber(), objVesselMasterBean.getLoaLbpM(), // 37-38
		            objVesselMasterBean.getMgoConsPort(), objVesselMasterBean.getMgoConsSea(), // 39-40
		            objVesselMasterBean.getNominalTeus(), objVesselMasterBean.getNoOfCrew(), // 41-42
		            objVesselMasterBean.getNoOfCranes(), objVesselMasterBean.getOwner(), // 43-44
		            objVesselMasterBean.getPerAuxConsSea(), objVesselMasterBean.getPerReeferConsPort(), // 45-46
		            objVesselMasterBean.getPerReeferConsSea(), objVesselMasterBean.getPortConsIdling(), // 47-48
		            objVesselMasterBean.getPortConsWithoutCranes(), objVesselMasterBean.getPortConsWithCranes(), // 49-50
		            objVesselMasterBean.getReeferCapacity(), objVesselMasterBean.getRegistry(), // 51-52
		            objVesselMasterBean.getSatcNo(), objVesselMasterBean.getStatus(), // 53-54
		            objVesselMasterBean.getSummerDwtDraft(), objVesselMasterBean.getSwlOfCapacity(), // 55-56
		            objVesselMasterBean.getVesselCode().trim().toUpperCase(), objVesselMasterBean.getVesselSpeed(), // 57-58
		            objVesselMasterBean.getMobNo(), objVesselMasterBean.getNetRegdTonnage(), // 59-60
		            objVesselMasterBean.getIsFlag(), objVesselMasterBean.getCompany(), // 61-62
		            userDetails.getUserId(), userDetails.getUserId(), // 63-64
		            objVesselMasterBean.getVesselApprovalId() // 65
		        });
			
			 if ("A".equalsIgnoreCase(objVesselMasterBean.getStatus())) {
			
			 l = jdbcTemplate.update(VesselApprovalQueryUtil.INSERT_VESSEL_MASTER, new Object[] {
			            objVesselMasterBean.getVesselCode().trim().toUpperCase(), objVesselMasterBean.getVesselName().trim().toUpperCase(), // 1-2
			            objVesselMasterBean.getOwner(), objVesselMasterBean.getImoNumber(), objVesselMasterBean.getFlagOfficialNumber(), // 3-5
			            objVesselMasterBean.getCallSign(), objVesselMasterBean.getBuilt(), objVesselMasterBean.getLoaLbpM(), // 6-8
			            0.0, objVesselMasterBean.getGrtNrt(), objVesselMasterBean.getNetRegdTonnage(), // 9-11
			            objVesselMasterBean.getSummerDwtDraft(), objVesselMasterBean.getNoOfCrew(), // 12-13
			            objVesselMasterBean.getFreshWaterCapacity(), 0, // 14-15
			            objVesselMasterBean.getFoType(), objVesselMasterBean.getFuelOilCst(), // 16-17
			            0, 0, 0, 0, 0, 0, // 18-23
			            userDetails.getUserId(), // 24 (CREATED_BY)
			            objVesselMasterBean.getCraneCapacity(), objVesselMasterBean.getReeferCapacity(), 0, // 26-28
			            objVesselMasterBean.getHighCubeLoad(), 0, objVesselMasterBean.getNoOfCranes(), // 29-31
			            0, 0, "Y", // 32-34
			            objVesselMasterBean.getGearedString(), "Y", objVesselMasterBean.getIsFlag(), // 35-37
			            objVesselMasterBean.getCls(), objVesselMasterBean.getSummerDwtDraft(), objVesselMasterBean.getDwt(), // 38-40
			            objVesselMasterBean.getRegistry(), objVesselMasterBean.getNominalTeus(), objVesselMasterBean.getSatcNo(), // 41-43
			            objVesselMasterBean.getFomeCons8Kts(), objVesselMasterBean.getFomeCons9Kts(), // 44-45
			            objVesselMasterBean.getFomeCons10Kts(), objVesselMasterBean.getFomeCons11Kts(), // 46-47
			            objVesselMasterBean.getFomeCons12Kts(), objVesselMasterBean.getFomeCons13Kts(), // 48-49
			            objVesselMasterBean.getFomeCons14Kts(), objVesselMasterBean.getFomeCons15Kts(), // 50-51
			            objVesselMasterBean.getFomeCons16Kts(), objVesselMasterBean.getFomeCons17Kts(), // 52-53
			            objVesselMasterBean.getFomeCons18Kts(), // 54
			            objVesselMasterBean.getFoPortCons8Kts(), objVesselMasterBean.getFoPortCons9Kts(), // 55-56
			            objVesselMasterBean.getFoPortCons10Kts(), objVesselMasterBean.getFoPortCons11Kts(), // 57-58
			            objVesselMasterBean.getFoPortCons12Kts(), objVesselMasterBean.getFoPortCons13Kts(), // 59-60
			            objVesselMasterBean.getFoPortCons14Kts(), objVesselMasterBean.getFoPortCons15Kts(), // 61-62
			            objVesselMasterBean.getFoPortCons16Kts(), objVesselMasterBean.getFoPortCons17Kts(), // 63-64
			            objVesselMasterBean.getFoPortCons18Kts(), // 65
			            objVesselMasterBean.getPerAuxConsSea(), objVesselMasterBean.getPortConsWithCranes(), // 66-67
			            objVesselMasterBean.getPortConsWithoutCranes(), // 68
			            objVesselMasterBean.getPerReeferConsSea(), objVesselMasterBean.getPerReeferConsPort(), // 69-70
			            objVesselMasterBean.getMobNo(), "A", null, null, null, null, null // 71-77 (76 ? marks)
			        });
			 
			 
			
			
			// Insertion of vessel Master By kathir
			
			//if(objVesselMasterBean.getIsFlag().matches("U|R|0")){
				String OPStatus = "A";
				String VesMainCode = "";
				j = jdbcTemplate.update(VesselApprovalQueryUtil.VESSEL_OPERATION_STATUS,
						new Object[] { OPStatus, VesMainCode,userDetails.getUserId(), objVesselMasterBean.getVesselApprovalId() });
			 }

				List<Map<String, Object>>  rows1= jdbcTemplate.queryForList(VesselApprovalQueryUtil.checkVesselCodeInVslMaster, new Object[] { objVesselMasterBean.getVesselCode().trim().toUpperCase(),objVesselMasterBean.getVesselName().trim().toUpperCase() });
				int checkVesselCode=0;
				
				for (Map row : rows1) {
					checkVesselCode =Integer.parseInt(String.valueOf(row.get("cnt")));
				}
				
				if(checkVesselCode > 0){
			int	k = jdbcTemplate.update(VesselApprovalQueryUtil.UPDATE_VESSEL_MASTER_CODE,new Object[]{objVesselMasterBean.getVesselCode().trim().toUpperCase(),objVesselMasterBean.getVesselApprovalId()});
			int	h = jdbcTemplate.update(VesselApprovalQueryUtil.UPDATE_VESSEL_MASTER_FLAG,new Object[]{objVesselMasterBean.getIsFlag(),objVesselMasterBean.getVesselCode().trim().toUpperCase()});

				}
			 
			if (i > 0) {
				isAdded = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in addVesselMaster", e);
		}
		return isAdded;
	}

	@Override
	public void updateVesselMasterCHCode(String charterHireCode,String newCharterHireCode, Long vesselApprovalId) {
		try {
			String newChCode="";
			String chCode = jdbcTemplate.queryForObject(VesselApprovalQueryUtil.Get_CH_CODE, new Object[] {   vesselApprovalId }, String.class);
			
			if("".equalsIgnoreCase(checkNullString(chCode))){
				newChCode = newCharterHireCode;
			}else{
				newChCode =chCode+","+newCharterHireCode;
			}
			
			jdbcTemplate.update(VesselApprovalQueryUtil.UPDATE_VESSEL_MASTER_CH_CODE, new Object[] { newChCode, vesselApprovalId });
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addVesselMaster", e);
		}
	}

	@Override
	public VesselMasterBean getVesselMasterBean(Long vesselApprovalId) throws CustomException {
		VesselMasterBean objVesselMasterBean = new VesselMasterBean();
		List<Map<String, Object>> lRows=null;
		try {
			String vesselcode = jdbcTemplate.queryForObject(VesselApprovalQueryUtil.getvesselcode, new Object[] {   vesselApprovalId }, String.class);
			int checkcount  = jdbcTemplate.queryForInt(VesselApprovalQueryUtil.getvesselcount, new Object[] {vesselcode });
			 if(checkcount>1) {
				 lRows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.NEW_VESSEL_DETAILS, new Object[] { vesselcode });
			 }else {
				 lRows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_VESSEL_MASTER, new Object[] { vesselApprovalId });
			 }
			
			
			
			for (Map<String, Object> row : lRows) {
				objVesselMasterBean.setBreadth((BigDecimal) row.get("BREADTH"));
				objVesselMasterBean.setBuilt(StringUtils.trimToEmpty((String) row.get("BUILT")));
				objVesselMasterBean.setCallSign(StringUtils.trimToEmpty((String) row.get("CALL_SIGN")));
				objVesselMasterBean.setCharterHireCode(StringUtils.trimToEmpty((String) row.get("CHARTER_HIRE_CODE")));
				objVesselMasterBean.setCls(StringUtils.trimToEmpty((String) row.get("CLS")));
				objVesselMasterBean.setCraneCapacity(BigDecimal.valueOf((Integer) row.get("CRANE_CAPACITY")));
				objVesselMasterBean.setDwt(StringUtils.trimToEmpty((String) row.get("DWT")));
				objVesselMasterBean.setEffectiveTeus((BigDecimal) row.get("EFFECTIVE_TEUS"));
				objVesselMasterBean.setFlagOfficialNumber(StringUtils.trimToEmpty((String) row.get("FLAG_OFFICIAL_NUMBER")));

				objVesselMasterBean.setFomeCons8Kts(StringUtils.trimToEmpty((String) row.get("FO_ME_CONS_8_KTS")));
			    objVesselMasterBean.setFomeCons9Kts(StringUtils.trimToEmpty((String) row.get("FO_ME_CONS_9_KTS")));
			    objVesselMasterBean.setFomeCons10Kts(StringUtils.trimToEmpty((String) row.get("FO_ME_CONS_10_KTS")));
			    objVesselMasterBean.setFomeCons11Kts(StringUtils.trimToEmpty((String) row.get("FO_ME_CONS_11_KTS")));

				objVesselMasterBean.setFomeCons12Kts(StringUtils.trimToEmpty((String) row.get("FO_ME_CONS_12_KTS")));
				objVesselMasterBean.setFomeCons13Kts(StringUtils.trimToEmpty((String) row.get("FO_ME_CONS_13_KTS")));
				objVesselMasterBean.setFomeCons14Kts(StringUtils.trimToEmpty((String) row.get("FO_ME_CONS_14_KTS")));
				objVesselMasterBean.setFomeCons15Kts(StringUtils.trimToEmpty((String) row.get("FO_ME_CONS_15_KTS")));
				objVesselMasterBean.setFomeCons16Kts(StringUtils.trimToEmpty((String) row.get("FO_ME_CONS_16_KTS")));
				objVesselMasterBean.setFomeCons17Kts(StringUtils.trimToEmpty((String) row.get("FO_ME_CONS_17_KTS")));
				
				objVesselMasterBean.setFomeCons18Kts(StringUtils.trimToEmpty((String) row.get("FO_ME_CONS_18_KTS")));
			    objVesselMasterBean.setFoPortCons8Kts(StringUtils.trimToEmpty((String) row.get("FO_PORT_CONS_8_KTS")));
			    objVesselMasterBean.setFoPortCons9Kts(StringUtils.trimToEmpty((String) row.get("FO_PORT_CONS_9_KTS")));
			    objVesselMasterBean.setFoPortCons10Kts(StringUtils.trimToEmpty((String) row.get("FO_PORT_CONS_10_KTS")));
			    objVesselMasterBean.setFoPortCons11Kts(StringUtils.trimToEmpty((String) row.get("FO_PORT_CONS_11_KTS")));
			    objVesselMasterBean.setFoPortCons12Kts(StringUtils.trimToEmpty((String) row.get("FO_PORT_CONS_12_KTS")));
			    objVesselMasterBean.setFoPortCons13Kts(StringUtils.trimToEmpty((String) row.get("FO_PORT_CONS_13_KTS")));
			    objVesselMasterBean.setFoPortCons14Kts(StringUtils.trimToEmpty((String) row.get("FO_PORT_CONS_14_KTS")));
			    objVesselMasterBean.setFoPortCons15Kts(StringUtils.trimToEmpty((String) row.get("FO_PORT_CONS_15_KTS")));
			    objVesselMasterBean.setFoPortCons16Kts(StringUtils.trimToEmpty((String) row.get("FO_PORT_CONS_16_KTS")));
			    objVesselMasterBean.setFoPortCons17Kts(StringUtils.trimToEmpty((String) row.get("FO_PORT_CONS_17_KTS")));
			    objVesselMasterBean.setFoPortCons18Kts(StringUtils.trimToEmpty((String) row.get("FO_PORT_CONS_18_KTS")));
				
				objVesselMasterBean.setFoType(StringUtils.trimToEmpty((String) row.get("FO_TYPE")));
				objVesselMasterBean.setFuelOilCst(StringUtils.trimToEmpty((String) row.get("fuel_oil_cst")));
				objVesselMasterBean.setFreshWaterCapacity(BigDecimal.valueOf((Long)  row.get("FRESH_WATER_CAPACITY")));
				objVesselMasterBean.setGearedString(StringUtils.trimToEmpty((String) row.get("GEARED")));
				objVesselMasterBean.setGrtNrt((BigDecimal) row.get("GRT_NRT"));
				objVesselMasterBean.setNetRegdTonnage((BigDecimal) row.get("NET_REG_TON"));
				objVesselMasterBean.setHighCubeLoad(StringUtils.trimToEmpty((String) row.get("HIGH_CUBE_LOAD")));
				objVesselMasterBean.setImoNumber(StringUtils.trimToEmpty((String) row.get("IMO_NUMBER")));
				objVesselMasterBean.setLoaLbpM(StringUtils.trimToEmpty((String) row.get("LOA_LBP_M")));
				objVesselMasterBean.setMgoConsPort(StringUtils.trimToEmpty((String) row.get("MGO_CONS_PORT")));
				objVesselMasterBean.setMgoConsSea(StringUtils.trimToEmpty((String) row.get("MGO_CONS_SEA")));
				objVesselMasterBean.setNominalTeus(StringUtils.trimToEmpty((String) row.get("NOMINAL_TEUS")));
				objVesselMasterBean.setNoOfCrew(BigDecimal.valueOf((Long) row.get("NO_OF_CREW")));
				objVesselMasterBean.setNoOfCranes(BigDecimal.valueOf((Long) row.get("NO_OF_CRANES")));
				objVesselMasterBean.setOwner(StringUtils.trimToEmpty((String) row.get("OWNR")));
				objVesselMasterBean.setOwnerShortName(StringUtils.trimToEmpty((String) row.get("vendorshortname")));
				objVesselMasterBean.setPerAuxConsSea(StringUtils.trimToEmpty((String) row.get("PER_AUX_CONS_SEA")));
				objVesselMasterBean.setPerReeferConsPort(StringUtils.trimToEmpty((String) row.get("PER_REEFER_CONS_PORT")));
				objVesselMasterBean.setPerReeferConsSea(StringUtils.trimToEmpty((String) row.get("PER_REEFER_CONS_SEA")));
				objVesselMasterBean.setPortConsIdling(StringUtils.trimToEmpty((String) row.get("PORT_CONS_IDLING")));
				objVesselMasterBean.setPortConsWithCranes(StringUtils.trimToEmpty((String) row.get("PORT_CONS_WITH_CRANES")));
				objVesselMasterBean.setPortConsWithoutCranes(StringUtils.trimToEmpty((String) row.get("PORT_CONS_WITHOUT_CRANES")));
				objVesselMasterBean.setReeferCapacity(BigDecimal.valueOf((Long) row.get("REEFER_CAPACITY")));
				objVesselMasterBean.setRegistry(StringUtils.trimToEmpty((String) row.get("REGISTRY")));
				objVesselMasterBean.setSatcNo(StringUtils.trimToEmpty((String) row.get("SATC_NO")));
				objVesselMasterBean.setSummerDwtDraft(StringUtils.trimToEmpty((String) row.get("SUMMER_DWT_DRAFT")));
				objVesselMasterBean.setSwlOfCapacity(StringUtils.trimToEmpty((String) row.get("SWL_OF_CAPACITY")));
				objVesselMasterBean.setVesselCode(StringUtils.trimToEmpty((String) row.get("VESSEL_CODE")));
				objVesselMasterBean.setVesselMainCode(StringUtils.trimToEmpty((String) row.get("VESSEL_MASTER_CODE")));
				objVesselMasterBean.setVesselName(StringUtils.trimToEmpty((String) row.get("VESSEL_NAME")));
				objVesselMasterBean.setVesselSpeed(StringUtils.trimToEmpty((String) row.get("VESSEL_SPEED")));
				objVesselMasterBean.setMobNo(StringUtils.trimToEmpty((String) row.get("MOBILE_NUMBER")));
				objVesselMasterBean.setStatus(StringUtils.trimToEmpty((String) row.get("STATUS")));
				objVesselMasterBean.setIsFlag(StringUtils.trimToEmpty((String) row.get("FLAG")));
				objVesselMasterBean.setBunkerDescription(StringUtils.trimToEmpty((String) row.get("BUNKER_DESCRIPTION")));
				
				objVesselMasterBean.setServiceSpeed(StringUtils.trimToEmpty((String) row.get("serviceSpeed")));
				objVesselMasterBean.setMaxBunkerCapacity(StringUtils.trimToEmpty((String) row.get("maxBunkerCapacity")));
				objVesselMasterBean.setTradingLimits(StringUtils.trimToEmpty((String) row.get("tradingLimits")));
				objVesselMasterBean.setInsuredValue(StringUtils.trimToEmpty((String) row.get("insuredValue")));
				objVesselMasterBean.setOwnersPIClub(StringUtils.trimToEmpty((String) row.get("ownersPIClub")));
				objVesselMasterBean.setCharterersPIClub(StringUtils.trimToEmpty((String) row.get("charterersPIClub")));
				
				objVesselMasterBean.setBunkerPriceDelivery((BigDecimal) row.get("bunkerPriceDelivery"));
				objVesselMasterBean.setBunkerPriceRedelivery((BigDecimal) row.get("bunkerPriceRedelivery"));
				objVesselMasterBean.setPlaceOfDelivery(StringUtils.trimToEmpty((String) row.get("placeOfDelivery")));
				objVesselMasterBean.setEarliestDateDelivery(StringUtils.trimToEmpty((String) row.get("earliestDateDelivery")));
				objVesselMasterBean.setLatestDateDelivery(StringUtils.trimToEmpty((String) row.get("latestDateDelivery")));
				objVesselMasterBean.setPlaceOfRedelivery(StringUtils.trimToEmpty((String) row.get("placeOfRedelivery")));
				objVesselMasterBean.setPeriodOfCharter(StringUtils.trimToEmpty((String) row.get("periodOfCharter")));
				objVesselMasterBean.setRateOfHire(StringUtils.trimToEmpty((String) row.get("rateOfHire")));
				objVesselMasterBean.setGeneralAverage(StringUtils.trimToEmpty((String) row.get("generalAverage")));
				objVesselMasterBean.setLawArbitration(StringUtils.trimToEmpty((String) row.get("lawArbitration")));
				objVesselMasterBean.setBrokerageCommision(StringUtils.trimToEmpty((String) row.get("brokerageCommision")));
				
				objVesselMasterBean.setShipbroker(StringUtils.trimToEmpty((String) row.get("shipbroker")));
				objVesselMasterBean.setAgreementPlace(StringUtils.trimToEmpty((String) row.get("agreementPlace")));
				objVesselMasterBean.setAgreementDate(StringUtils.trimToEmpty((String) row.get("agreementDate")));
				if (objVesselMasterBean.getStatus().equalsIgnoreCase("RA")) {
					objVesselMasterBean.setStatusName("Request Approval");
				} else if (objVesselMasterBean.getStatus().equalsIgnoreCase("D")) {
					objVesselMasterBean.setStatusName("Draft");
				} else if (objVesselMasterBean.getStatus().equalsIgnoreCase("A")) {
					objVesselMasterBean.setStatusName("Approved");
				}
				objVesselMasterBean.setVesselRequestId((Long) row.get("VESSEL_REQUEST_ID"));
				objVesselMasterBean.setVesselApprovalId( Long.parseLong(row.get("VESSEL_APPROVAL_ID").toString()));
			}
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in getVessel List", e);
			throw new CustomException(VesselMasterMsgUtil.ERROR_LIST);
		}
		return objVesselMasterBean;
	}

	@Override
	public List<VAInsuranceBean> getVAInsuranceBeanList(Long vesselApprovalId,String tabNo) {
		List<VAInsuranceBean> lVAInsuranceBeanList = new ArrayList<>();

		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_VAINSURANCEBEAN_LIST,
					new Object[] { vesselApprovalId,tabNo,vesselApprovalId,vesselApprovalId,vesselApprovalId,tabNo });
			System.out.println(vesselApprovalId +" / "+tabNo);
			for (Map<String, Object> row : lRows) {
				VAInsuranceBean objVAInsuranceBean = new VAInsuranceBean();
				objVAInsuranceBean.setInsuranceId((Long) row.get("INSURANCE_ID"));
				objVAInsuranceBean.setVesselApprovalId((Long) row.get("VESSEL_APPROVAL_ID"));
				objVAInsuranceBean.setInsuranceType((String) row.get("TYPE"));
				objVAInsuranceBean.setPeriodFrom((String) row.get("PERIOD_FROM"));
				objVAInsuranceBean.setPeriodTo((String) row.get("PERIOD_TO"));
				objVAInsuranceBean.setAmount(Double.valueOf(row.get("AMOUNT").toString()));
				objVAInsuranceBean.setInvoiceNo((String) row.get("INVOICE_NO"));
				objVAInsuranceBean.setAllocationTypeCode((String) row.get("ALLOCATION_TYPE_CODE"));
				objVAInsuranceBean.setRemarks((String) row.get("REMARKS"));
				objVAInsuranceBean.setStatus("U");
				objVAInsuranceBean.setTabNo((String) row.get("tab_no"));
				lVAInsuranceBeanList.add(objVAInsuranceBean);
			}
		} catch (DataAccessException ae) {
			//LOGGER.error("Error in get VA Insurance Master List", ae);

		}
		return lVAInsuranceBeanList;
	}
	
	
	
	@Override
	public boolean insertVAInsuranceBean(final List<VAInsuranceBean> lVAInsuranceBean, Long vesselApprovalId) throws Exception  {
		int iCounter = 0;
		boolean isSuccess = false;
		try {
			int listSize = lVAInsuranceBean.size();
			try{
				for(int i=0;i<lVAInsuranceBean.size();i++){
					VAInsuranceBean objVAInsuranceBean = lVAInsuranceBean.get(i);
				 
				int j = jdbcTemplate.update(VesselApprovalQueryUtil.INSERT_VAINSURANCEBEAN,
						new Object[] { objVAInsuranceBean.getVesselApprovalId(),  objVAInsuranceBean.getInsuranceType(),
						 objVAInsuranceBean.getPeriodFrom(),objVAInsuranceBean.getPeriodTo(),
						 objVAInsuranceBean.getAmount(),  objVAInsuranceBean.getInvoiceNo(),
						 objVAInsuranceBean.getAllocationTypeCode(), objVAInsuranceBean.getRemarks(),objVAInsuranceBean.getTabNo() });
				
				if(j>0){
					isSuccess = true; 
				}
				iCounter++;
			}
			}catch(DuplicateKeyException de){
				isSuccess=false;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}
		return isSuccess;
	}
	
	
	
	@Override
	public boolean updateVAInsuranceBean(final List<VAInsuranceBean> lVAInsuranceBean ) throws Exception  {
		int iCounter = 0;
		boolean isSuccess = false;
		try {
			int listSize = lVAInsuranceBean.size();
			try{
				for(int i=0;i<lVAInsuranceBean.size();i++){
					VAInsuranceBean objVAInsuranceBean = lVAInsuranceBean.get(i);
				 
				int j = jdbcTemplate.update(VesselApprovalQueryUtil.UPDATE_VAINSURANCEBEAN,
						new Object[] { objVAInsuranceBean.getInsuranceType(),  objVAInsuranceBean.getPeriodFrom(),
						 objVAInsuranceBean.getPeriodTo(),objVAInsuranceBean.getAmount(),
						 objVAInsuranceBean.getInvoiceNo(),  objVAInsuranceBean.getAllocationTypeCode(),
						 objVAInsuranceBean.getRemarks(), objVAInsuranceBean.getTabNo(),objVAInsuranceBean.getInsuranceId() });
				
				if(j>0){
					isSuccess = true; 
				}
				iCounter++;
			}
			}catch(DuplicateKeyException de){
				isSuccess=false;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}
		return isSuccess;
	}

	/*@Override
	public boolean insertVAInsuranceBean(final List<VAInsuranceBean> lVAInsuranceBean, Long vesselApprovalId) throws Exception {

		boolean isSuccess = false;

		try {
			jdbcTemplate.batchUpdate(VesselApprovalQueryUtil.INSERT_VAINSURANCEBEAN, new BatchPreparedStatementSetter() {
				@Override
				public void setValues(PreparedStatement ps, int i) throws SQLException {
					VAInsuranceBean objVAInsuranceBean = lVAInsuranceBean.get(i);
					ps.setLong(1, objVAInsuranceBean.getVesselApprovalId());
					ps.setString(2, objVAInsuranceBean.getInsuranceType());
					ps.setString(3,  objVAInsuranceBean.getPeriodFrom());
					ps.setString(4,  objVAInsuranceBean.getPeriodTo());
					ps.setDouble(5, objVAInsuranceBean.getAmount());
					ps.setString(6, objVAInsuranceBean.getInvoiceNo());
					ps.setString(7, objVAInsuranceBean.getAllocationTypeCode());
					ps.setString(8, objVAInsuranceBean.getRemarks());
					ps.setString(9, objVAInsuranceBean.getTabNo());
				}

				@Override
				public int getBatchSize() {
					return lVAInsuranceBean.size();
				}
			});
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;
	}
 
 
 @Override
	public boolean updateVAInsuranceBean(final List<VAInsuranceBean> lVAInsuranceBean) throws Exception {

		boolean isSuccess = false;

		try {
			jdbcTemplate.batchUpdate(VesselApprovalQueryUtil.UPDATE_VAINSURANCEBEAN, new BatchPreparedStatementSetter() {
				@Override
				public void setValues(PreparedStatement ps, int i) throws SQLException {
					VAInsuranceBean objVAInsuranceBean = lVAInsuranceBean.get(i);
					ps.setString(1, objVAInsuranceBean.getInsuranceType());
					ps.setString(2,  objVAInsuranceBean.getPeriodFrom());
					ps.setString(3,  objVAInsuranceBean.getPeriodTo());
					ps.setDouble(4, objVAInsuranceBean.getAmount());
					ps.setString(5, objVAInsuranceBean.getInvoiceNo());
					ps.setString(6, objVAInsuranceBean.getAllocationTypeCode());
					ps.setString(7, objVAInsuranceBean.getRemarks());
					ps.setString(8, objVAInsuranceBean.getTabNo());
					ps.setLong(9, objVAInsuranceBean.getInsuranceId());
				}

				@Override
				public int getBatchSize() {
					return lVAInsuranceBean.size();
				}
			});
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;
	}*/

	@Override
	public boolean deleteVAInsuranceBean(Set<Long> insIdSet) {
		boolean isSuccess = false;
		try {
			Map<String, Object> namedParameters = new HashMap<>();
			namedParameters.put("insIdSet", insIdSet);
			int isAffected = namedParameterJdbcTemplate.update(VesselApprovalQueryUtil.DELETE_VAINSURANCEBEAN, namedParameters);
			if (isAffected > 0) {
				isSuccess = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;
	}

	@Override
	public VACharterHireHDRBean getCharterHireHDRBean(String charterHireCode) {

		VACharterHireHDRBean charterHireHDRBean = new VACharterHireHDRBean();
		String offHireDate = "31/12/2999";

		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_CHARTER_HIRE_HDR,
					new Object[] { charterHireCode });
			for (Map<String, Object> row : lRows) {
				charterHireHDRBean.setAddComm((String) row.get("ADD_COMM"));
				charterHireHDRBean.setBunkerRemarks((String) row.get("BUNKER_REMARKS"));
				charterHireHDRBean.setChartererCode((String) row.get("CHARTERER_CODE"));
				charterHireHDRBean.setCharterFromDate((String) row.get("CHARTER_FROM_DATE"));
				charterHireHDRBean.setCharterHireCode((String) row.get("CHARTER_HIRE_CODE"));
				charterHireHDRBean.setCharterPeriodMaxCount(Integer.valueOf(row.get("CHARTER_PERIOD_MAX_COUNT").toString()));
				charterHireHDRBean.setCharterPeriodMaxType((String) row.get("CHARTER_PERIOD_MAX_TYPE"));
				charterHireHDRBean.setCharterPeriodMinCount(Integer.valueOf(row.get("CHARTER_PERIOD_MIN_COUNT").toString()));
				charterHireHDRBean.setCharterPeriodMinType((String) row.get("CHARTER_PERIOD_MIN_TYPE"));
				charterHireHDRBean.setCharterToDate((String) row.get("CHARTER_TO_DATE"));
				charterHireHDRBean.setCurrencyCode((String) row.get("CURRENCY_CODE"));
				charterHireHDRBean.setExchangeRate(Double.valueOf(row.get("EXCHANGE_RATE").toString()));
				charterHireHDRBean.setGeneralRemarks((String) row.get("GENERAL_REMARKS"));
				charterHireHDRBean.setCommunication(Double.valueOf(row.get("COMMUNICATION").toString()));
				charterHireHDRBean.setLashin(Double.valueOf(row.get("LASHIN").toString()));
				charterHireHDRBean.setRepOrVictual((String) row.get("REP_OR_VICTUAL"));
				charterHireHDRBean.setOffHireDate((String) row.get("OFF_HIRE_DATE"));
				charterHireHDRBean.setOffHireHfoPrice(Double.valueOf(row.get("OFF_HIRE_HFO_PRICE").toString()));
				charterHireHDRBean.setOffHireHfoQty(Double.valueOf(row.get("OFF_HIRE_HFO_QTY").toString()));
				charterHireHDRBean.setOffHireMgoPrice(Double.valueOf(row.get("OFF_HIRE_MGO_PRICE").toString()));
				charterHireHDRBean.setOffHireMgoQty(Double.valueOf(row.get("OFF_HIRE_MGO_QTY").toString()));
				charterHireHDRBean.setOnHireDate((String) row.get("ON_HIRE_DATE"));
				charterHireHDRBean.setOnHireHfoPrice(Double.valueOf(row.get("ON_HIRE_HFO_PRICE").toString()));
				charterHireHDRBean.setOnHireHfoQty(Double.valueOf(row.get("ON_HIRE_HFO_QTY").toString()));
				charterHireHDRBean.setOnHireMgoPrice(Double.valueOf(row.get("ON_HIRE_MGO_PRICE").toString()));
				charterHireHDRBean.setOnHireMgoQty(Double.valueOf(row.get("ON_HIRE_MGO_QTY").toString()));
				charterHireHDRBean.setOwner((String) row.get("OWNR"));
				charterHireHDRBean.setOwnerBankDetails((String) row.get("OWNR_BANK_DETAILS"));
				charterHireHDRBean.setVesselMainCode((String) row.get("VESSEL_CODE"));
				charterHireHDRBean.setVesselName((String) row.get("Vessel_Name"));
				charterHireHDRBean.setCharterLiability(Double.valueOf(row.get("CHARTER_LIABILITY").toString()));
				charterHireHDRBean.setTabNo(CommonUtil.returnEmptyForNull(row.get("TAB_NO").toString()));
				charterHireHDRBean.setLaycanDate((String) row.get("LAYCAN_DATE"));
				charterHireHDRBean.setAddCommBox(Double.valueOf(row.get("add_commision").toString()));
				/*
				 * if (charterHireHDRBean.getOffHireDate().equalsIgnoreCase(
				 * offHireDate )) { charterHireHDRBean.setOffHireDate(""); }
				 */
			}

		} catch (Exception ae) {
			ae.printStackTrace();

		}
		return charterHireHDRBean;
	}

	@Override
	@Transactional
	public String insertCharterHireHDRBean(VACharterHireHDRBean charterHireHDRBean) throws Exception {

		String charterHireCode = StringUtils.EMPTY;
		String offHireDate = "2999-12-31";

		try {

			charterHireCode = jdbcTemplate.queryForObject(VesselApprovalQueryUtil.GET_AUTO_GENERATE_NUMBER, String.class);
			if (StringUtils.isNotEmpty(charterHireHDRBean.getOffHireDate())) {
				offHireDate = charterHireHDRBean.getOffHireDate();
			}
			System.out.println("off date" + charterHireHDRBean.getOffHireDate());
			System.out.println("on date" + charterHireHDRBean.getOffHireDate());
			System.out.println("charter from date" + charterHireHDRBean.getCharterFromDate());
			System.out.println("charter to date" + charterHireHDRBean.getCharterToDate());
			String datevalue = "";
		if (charterHireHDRBean.getCharterFromDate() != null && !charterHireHDRBean.getCharterFromDate().trim().isEmpty()) {
				datevalue = datevalue + "  ,"+CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getCharterFromDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT)+"";
			} else {
				datevalue = datevalue + "  ,null";
			}
			if (charterHireHDRBean.getCharterToDate() != null && !charterHireHDRBean.getCharterToDate().trim().isEmpty()) {
				datevalue = datevalue + "  ,"+CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getCharterToDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT)+" ";
			} else {
				datevalue = datevalue + "  ,null";
			}
			if (charterHireHDRBean.getOffHireDate() != null && !charterHireHDRBean.getOffHireDate().trim().isEmpty()) {
				datevalue = datevalue + "  ,"+CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getOffHireDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT)+"";
			} else {
				datevalue = datevalue + "  ,null";
			}
			
			if (charterHireHDRBean.getLaycanDate() != null && !charterHireHDRBean.getLaycanDate().trim().isEmpty()) {
				datevalue = datevalue + "  ,LAYCAN_DATE   = '"+CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getLaycanDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT)+"'  ";
			}else {
				datevalue = datevalue + "  ,null";
			}
			datevalue = datevalue + "	  )";
			System.out.println("query: " + datevalue);

			
			
			jdbcTemplate.update(
					VesselApprovalQueryUtil.INSERT_CHARTER_HIRE_HDR + datevalue,
					new Object[] { charterHireHDRBean.getAddComm(), charterHireHDRBean.getBunkerRemarks(), charterHireHDRBean.getVesselApprovalId(),
							charterHireHDRBean.getChartererCode(), charterHireCode, charterHireHDRBean.getCharterPeriodMinType(),
							charterHireHDRBean.getCharterPeriodMinCount(), charterHireHDRBean.getCharterPeriodMaxType(),
							charterHireHDRBean.getCharterPeriodMaxCount(), charterHireHDRBean.getCurrencyCode(),
							charterHireHDRBean.getExchangeRate(), charterHireHDRBean.getGeneralRemarks(), charterHireHDRBean.getOffHireHfoQty(),
							charterHireHDRBean.getOffHireMgoQty(), charterHireHDRBean.getOffHireHfoPrice(), charterHireHDRBean.getOffHireMgoPrice(),
							CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getOnHireDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT), charterHireHDRBean.getOnHireHfoQty(), charterHireHDRBean.getOnHireMgoQty(),
							charterHireHDRBean.getOnHireHfoPrice(), charterHireHDRBean.getOnHireMgoPrice(), charterHireHDRBean.getOwner(),
							charterHireHDRBean.getOwnerBankDetails(), charterHireHDRBean.getVesselMainCode(),
							charterHireHDRBean.getCharterLiability(), charterHireHDRBean.getCommunication(), charterHireHDRBean.getLashin(),
							charterHireHDRBean.getRepOrVictual()  });

			if (StringUtils.isNotEmpty(charterHireCode)) {
				updateVesselMasterCHCode(charterHireCode, charterHireCode,charterHireHDRBean.getVesselApprovalId());
				List<VACharterHireDTLBean> saveList = new ArrayList<>();
				for (VACharterHireDTLBean chaterHireDTLBean : charterHireHDRBean.getlChaterHireDTLBean()) {
					if (StringUtils.trimToEmpty(chaterHireDTLBean.getStatus()).equalsIgnoreCase("I")) {
						saveList.add(chaterHireDTLBean);
					}
				}
				if (saveList.size() > 0) {
					insertCharterHireDTLBean(saveList, charterHireCode);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return charterHireCode;
	}

	@Override
	public boolean updateCharterHireHDRBean(VACharterHireHDRBean charterHireHDRBean) throws Exception {

		boolean isSuccess = false;
		String offHireDate = "2999-12-31";

		try {
						
			if (StringUtils.isNotEmpty(charterHireHDRBean.getOffHireDate())) {
				offHireDate = charterHireHDRBean.getOffHireDate();
			}
			String datevalue = "";
			if (charterHireHDRBean.getCharterFromDate() != null && !charterHireHDRBean.getCharterFromDate().trim().isEmpty()) {
				datevalue = datevalue + "  ,CHARTER_FROM_DATE  = '"+CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getCharterFromDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT)+"' ";
			}
			if (charterHireHDRBean.getCharterToDate() != null && !charterHireHDRBean.getCharterToDate().trim().isEmpty()) {
				datevalue = datevalue + " , CHARTER_TO_DATE    = '"+CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getCharterToDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT)+"'";
			}
			if (charterHireHDRBean.getOffHireDate() != null && !charterHireHDRBean.getOffHireDate().trim().isEmpty()) {
				datevalue = datevalue + "  ,OFF_HIRE_DATE   = '"+CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getOffHireDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT)+"'  ";
			}
			 
			if (charterHireHDRBean.getLaycanDate() != null && !charterHireHDRBean.getLaycanDate().trim().isEmpty()) {
				datevalue = datevalue + "  ,LAYCAN_DATE   = '"+CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getLaycanDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT)+"'  ";
			}
			datevalue = datevalue + "  WHERE CHARTER_HIRE_CODE = ?";
			
			 
			
			int rAffected = jdbcTemplate.update(
					VesselApprovalQueryUtil.UPDATE_CHARTER_HIRE_HDR,
					new Object[] { charterHireHDRBean.getAddComm(), charterHireHDRBean.getBunkerRemarks(), charterHireHDRBean.getChartererCode(),
							charterHireHDRBean.getCharterPeriodMinType(), charterHireHDRBean.getCharterPeriodMinCount(),
							charterHireHDRBean.getCharterPeriodMaxType(), charterHireHDRBean.getCharterPeriodMaxCount(),
							charterHireHDRBean.getCurrencyCode(), charterHireHDRBean.getExchangeRate(), charterHireHDRBean.getGeneralRemarks(),
							charterHireHDRBean.getOffHireHfoQty(), charterHireHDRBean.getOffHireMgoQty(), charterHireHDRBean.getOffHireHfoPrice(),
							charterHireHDRBean.getOffHireMgoPrice(), CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getOnHireDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT), charterHireHDRBean.getOnHireHfoQty(),
							charterHireHDRBean.getOnHireMgoQty(), charterHireHDRBean.getOnHireHfoPrice(), charterHireHDRBean.getOnHireMgoPrice(),
							charterHireHDRBean.getOwner(), charterHireHDRBean.getOwnerBankDetails(), charterHireHDRBean.getCharterLiability(),
							charterHireHDRBean.getCommunication(), charterHireHDRBean.getLashin(), charterHireHDRBean.getRepOrVictual(), charterHireHDRBean.getTabNo(),
							CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getCharterFromDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT),
							  CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getCharterToDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT),
							   CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getOffHireDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT),
							   CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getLaycanDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT),
							   charterHireHDRBean.getAddCommBox(),charterHireHDRBean.getCharterHireCode() });
			if (rAffected > 0) {
				isSuccess = true;
				if (isSuccess) {
					List<VACharterHireDTLBean> saveList = new ArrayList<>();
					List<VACharterHireDTLBean> updateList = new ArrayList<>();
					Set<Integer> slNoSet = new HashSet<>();
					for (VACharterHireDTLBean chaterHireDTLBean : charterHireHDRBean.getlChaterHireDTLBean()) {
						if (StringUtils.trimToEmpty(chaterHireDTLBean.getStatus()).equalsIgnoreCase("I")) {
							saveList.add(chaterHireDTLBean);
						} else if (StringUtils.trimToEmpty(chaterHireDTLBean.getStatus()).equalsIgnoreCase("D")) {
							slNoSet.add(chaterHireDTLBean.getSrNo());
						} else {
							updateList.add(chaterHireDTLBean);
						}
					}

					System.out.println("charterHireHDRBean.getCharterHireCode()");
					System.out.println(charterHireHDRBean.getCharterHireCode());

					if (saveList.size() > 0) {
						insertCharterHireDTLBean(saveList, charterHireHDRBean.getCharterHireCode());
					}

					if (updateList.size() > 0) {
						updateCharterHireDTLBean(updateList);
					}

					if (slNoSet.size() > 0) {
						deleteCharterHireDTLBean(slNoSet, charterHireHDRBean.getCharterHireCode());
					}
				}
				return isSuccess;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;
	}

	@Override
	public List<VACharterHireDTLBean> getCharterHireDTLBean(String charterHireCode) {
		List<VACharterHireDTLBean> charterHireDTLBeanList = new ArrayList<>();

		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_CHARTER_HIRE_DTL,
					new Object[] { charterHireCode });
			for (Map<String, Object> row : lRows) {
				VACharterHireDTLBean charterHireDTLBean = new VACharterHireDTLBean();
				charterHireDTLBean.setCharterHireCode((String) row.get("CHARTER_HIRE_CODE"));
				charterHireDTLBean.setCharterHireAmount(Double.valueOf(row.get("CHARTER_HIRE_AMOUNT").toString()));
				charterHireDTLBean.setOwnersExpenses(Double.valueOf(row.get("OWNERS_EXPENSES").toString()));
				charterHireDTLBean.setFromDate((String) row.get("FROM_DATE"));
				charterHireDTLBean.setJvCharterHireAmount(Double.valueOf(row.get("JV_CHARTER_HIRE_AMOUNT").toString()));
				charterHireDTLBean.setSrNo(((Long) row.get("SR_NO")).intValue());
				charterHireDTLBean.setCevll(Double.valueOf(row.get("cevll").toString()));
				charterHireDTLBean.setCommunication(Double.valueOf(row.get("communication").toString()));
				charterHireDTLBean.setEntertainment(Double.valueOf(row.get("entertainment").toString()));
				charterHireDTLBean.setLashing(Double.valueOf(row.get("lashing").toString()));
				charterHireDTLBean.setVictualing(Double.valueOf(row.get("victualing").toString()));
				charterHireDTLBean.setOthers(Double.valueOf(row.get("others").toString()));
				charterHireDTLBean.setToDate((String) row.get("TO_DATE"));
				charterHireDTLBean.setStatus("U");
				charterHireDTLBean.setTabNo((String) row.get("tab_no"));
				charterHireDTLBean.setAddComm(Double.valueOf( row.get("addComm").toString()));
				charterHireDTLBean.setComEvr(Double.valueOf( row.get("comevr").toString()));
				charterHireDTLBean.setComEvrLash(Double.valueOf( row.get("comevrlash").toString()));
				charterHireDTLBeanList.add(charterHireDTLBean);
			}
		} catch (Exception ae) {
			ae.printStackTrace();

		}
		return charterHireDTLBeanList;
	}

	public boolean insertCharterHireDTLBean(final List<VACharterHireDTLBean> lCharterHireDTLBean, final String charterHireCode) throws Exception {

		boolean isSuccess = false;

		try {
			jdbcTemplate.batchUpdate(VesselApprovalQueryUtil.INSERT_CHARTER_HIRE_DTL, new BatchPreparedStatementSetter() {
				@Override
				public void setValues(PreparedStatement ps, int i) throws SQLException {
					VACharterHireDTLBean objCharterHireDTLBean = lCharterHireDTLBean.get(i);
					ps.setString(1, charterHireCode);
					ps.setTimestamp(2, CommonUtil.stringToSqlDateTimestamp(objCharterHireDTLBean.getFromDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT_HH));
					ps.setTimestamp(3, CommonUtil.stringToSqlDateTimestamp(objCharterHireDTLBean.getToDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT_HH));
					ps.setDouble(4, objCharterHireDTLBean.getCharterHireAmount());
					ps.setDouble(5, objCharterHireDTLBean.getJvCharterHireAmount());
					ps.setDouble(6, objCharterHireDTLBean.getOwnersExpenses());
					ps.setDouble(7, objCharterHireDTLBean.getCevll());
					ps.setString(8, objCharterHireDTLBean.getTabNo());
					ps.setDouble(9, objCharterHireDTLBean.getCommunication());
					ps.setDouble(10, objCharterHireDTLBean.getEntertainment());
					ps.setDouble(11, objCharterHireDTLBean.getLashing());
					ps.setDouble(12, objCharterHireDTLBean.getVictualing());
					ps.setDouble(13, objCharterHireDTLBean.getOthers());
					ps.setDouble(14, objCharterHireDTLBean.getAddComm());
					ps.setDouble(15, objCharterHireDTLBean.getComEvr() );
					ps.setDouble(16, objCharterHireDTLBean.getComEvrLash());
				}

				@Override
				public int getBatchSize() {
					return lCharterHireDTLBean.size();
				}
			});
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;
	}

	public boolean updateCharterHireDTLBean(final List<VACharterHireDTLBean> lCharterHireDTLBean) throws Exception {

		boolean isSuccess = false;

		try {
			jdbcTemplate.batchUpdate(VesselApprovalQueryUtil.UPDATE_CHARTER_HIRE_DTL, new BatchPreparedStatementSetter() {
				@Override
				public void setValues(PreparedStatement ps, int i) throws SQLException {
					VACharterHireDTLBean objCharterHireDTLBean = lCharterHireDTLBean.get(i);
					//ps.setString(1, objCharterHireDTLBean.getFromDate());
					//ps.setString(2, objCharterHireDTLBean.getToDate());
					ps.setTimestamp(1, CommonUtil.stringToSqlDateTimestamp(objCharterHireDTLBean.getFromDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT_HH));
					ps.setTimestamp(2, CommonUtil.stringToSqlDateTimestamp(objCharterHireDTLBean.getToDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT_HH));
					ps.setDouble(3, objCharterHireDTLBean.getCharterHireAmount());
					ps.setDouble(4, objCharterHireDTLBean.getJvCharterHireAmount());
					ps.setDouble(5, objCharterHireDTLBean.getOwnersExpenses());
					ps.setDouble(6, objCharterHireDTLBean.getCevll());
					ps.setString(7, objCharterHireDTLBean.getTabNo());
					ps.setDouble(8, objCharterHireDTLBean.getCommunication());
					ps.setDouble(9, objCharterHireDTLBean.getEntertainment());
					ps.setDouble(10, objCharterHireDTLBean.getLashing());
					ps.setDouble(11, objCharterHireDTLBean.getVictualing());
					ps.setDouble(12, objCharterHireDTLBean.getOthers());
					ps.setDouble(13, objCharterHireDTLBean.getAddComm());
					ps.setDouble(14, objCharterHireDTLBean.getComEvr() );
					ps.setDouble(15, objCharterHireDTLBean.getComEvrLash());
					ps.setString(16, objCharterHireDTLBean.getCharterHireCode());
					ps.setInt(17, objCharterHireDTLBean.getSrNo());
				}

				@Override
				public int getBatchSize() {
					return lCharterHireDTLBean.size();
				}
			});
			isSuccess = true;
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;
	}

	public boolean deleteCharterHireDTLBean(Set<Integer> srNo, String charterHireCode) {
		boolean isSuccess = false;
		try {
			Map<String, Object> namedParameters = new HashMap<>();
			namedParameters.put("srNoSet", srNo);
			namedParameters.put("charterHireCode", charterHireCode);
			int isAffected = namedParameterJdbcTemplate.update(VesselApprovalQueryUtil.DELETE_CHARTER_HIRE_DTL, namedParameters);
			if (isAffected > 0) {
				isSuccess = true;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return isSuccess;
	}

	@Override
	public List<SelectivityBean> getCharterList() {
		List<SelectivityBean> alResultCharterList = new ArrayList<>();
		SelectivityBean objSelectivityBean = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CharterHireMasterQueryUtil.sGetCharterList);
			for (Map<String, Object> row : rows) {
				objSelectivityBean = new SelectivityBean();
				objSelectivityBean.setId(String.valueOf(row.get("id")));
				objSelectivityBean.setText(String.valueOf(row.get("text")));
				alResultCharterList.add(objSelectivityBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCharterList", e);
		}
		return alResultCharterList;
	}

	@Override
	public List<SelectivityBean> getCurrencyList() {
		List<SelectivityBean> alResultCurrencyList = new ArrayList<>();
		SelectivityBean objSelectivityBean = null;
		try {
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(CharterHireMasterQueryUtil.sGetCurrencyList);
			for (Map<String, Object> row : rows) {
				objSelectivityBean = new SelectivityBean();
				objSelectivityBean.setId(String.valueOf(row.get("id")));
				objSelectivityBean.setText(String.valueOf(row.get("text")));
				alResultCurrencyList.add(objSelectivityBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCurrencyList", e);
		}
		return alResultCurrencyList;
	}

	@Override
	public List<VACharterHireStmtBean> getCharterHireStmtBean(String charterHireCode) {
		List<VACharterHireStmtBean> alVACharterHireStmtBean = new ArrayList<>();
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			
			String query1 = "  with a as (  "
					+" select  case when approved_status is not null  then 'Approved' when approved_status is  null  then 'Not Approved' end as approvedstatus,charter_no srno ,a.charterhire_code charterhire_code,charterStmtCode,     "
					+" 	  to_char(charter_From_Period,'dd/mm/yyyy hh24:mi') charter_From_Period,to_char(charter_To_Period,'dd/mm/yyyy hh24:mi') charter_To_Period,     "  
					+" 	   round(coalesce(charter_Amount,'0')::numeric,2) charter_Amount ,round(coalesce(Comm_Lash,'0')::numeric,2) Comm_Lash ,round( (coalesce(other,'0')::numeric+(select null_or_empty(sum(null_or_empty(amount,0)::numeric),0) from charterhire_statement_dtl csd where csd.charterstmtcode =a.charterstmtcode) )::numeric,2) other ,   "
					+" 	 	round(coalesce(Gross_amount,'0')::numeric,2) Gross_amount,       "
					+" 	   round(coalesce(a.add_comm,'0')::numeric,2) add_comm ,round(coalesce(survey,'0')::numeric,2)  survey,round(coalesce(offhire_bunker,'0')::numeric,2) offhire_bunker,       "
					+" 	   round(coalesce(misc_agency,'0')::numeric,2) misc_agency ,round(coalesce(net_amount,'0')::numeric,2) net_amount,round(coalesce(remitted_amount,'0')::numeric,2) remitted_amount,    "  
					+" 	     to_char(remitted_date,'dd/mm/yyyy hh24:mi') remitted_date,split, ( null_or_empty(OTHERS_USED,'0' ) ::numeric+(select null_or_empty(sum(null_or_empty(owner_amount,'0')::numeric),0) from charterhire_statement_sub_dtl csd where csd.charterstmtcode =a.charterstmtcode) )::text  othersUsed,days, coalesce(a.tab_no,'') tab_no  ,      "
					+" 	  	c.vessel_approval_id,c.vessel_code,c.vessel_name,c.flag,b.charterer_code as chartererName,   "
					+" 	  on_hire_hfo_qty, on_hire_hfo_price,on_hire_mgo_qty,on_hire_mgo_price,  "
						  +" 	   round(coalesce(a.communication,'0')::numeric,2) communicationS, round(coalesce(entertainment,'0')::numeric,2) entertainmentS,   "
					+" 	  round(coalesce(lashing,'0')::numeric,2) lashingS, round(coalesce(victualing,'0')::numeric,2) victualingS,nullif(to_char(approved_dt,'dd/mm/yyyy'),'') approved_dt,a.formulate,    "
					+" 	  round(coalesce(cscomevr,'0')::numeric,2) csComEvr,round(coalesce(csComEvrLash,'0')::numeric,2) csComEvrLash    from charterhire_statement a inner join vessel_approval_chrtrhire_hdr  b on a.charterhire_code=b.charter_hire_code      "
					+" 	  inner join vessel_approval c on c.charter_hire_code like '%' || '"+charterHireCode+"' || '%'       "
					+" 	  where a.charterhire_code = '"+charterHireCode+"' and net_amount<>'0' order by cast(CHARTERSTMTCODE as INT ) asc  "
				+" 	) ,getpin as  "
				+" 	( "
				+" 	 select (select vessel_code from vessel_approval_chrtrhire_hdr  where charter_hire_code ='"+charterHireCode+"') vessel_code1 , "
				+" 	 voucher_no payment_order_no,to_char(voucher_dt,'dd/mm/yyyy') payment_order_dt,bc_amount pay_amountusd from cashbank_pay_hdr where voucher_no in ( "
				+" 	select voucher_no from cashbank_pay_dtl where allocated_bill in ( "
				+" 	select payment_order_no from payment_order where pur_inv_no in ( "
				+" 	select distinct purchase_inv_no from purchase_invoice_dtl where act_name='10070004' and vessel in ( "
				+" 	select vessel_code from vessel_approval_chrtrhire_hdr  where charter_hire_code ='"+charterHireCode+"'))) "
				 + "  and   voucher_no not in (select distinct voucher_no from ( "
				 + " select * from cashbank_pay_hdr where voucher_no  in (select actual_voucher_no from cashbank_pay_hdr where nullif(actual_voucher_no,'') is not null) "
		 + " union "
		 + " select * from cashbank_pay_hdr where nullif(actual_voucher_no,'') is not null  and nullif(actual_voucher_no,'')  in (select  voucher_no from cashbank_pay_hdr )) t "
   					+ "  )) "
				+" 	) ,filterbasedonDate as ( "
				+" 	select a.*,a.vessel_code vessel_code1,coalesce((select payment_order_no from getpin b where a.vessel_code=b.vessel_code1 and net_amount=pay_amountusd and  "
				+ " payment_order_dt::date >=charter_From_Period::date   and payment_order_dt::date<=charter_to_Period::date order by payment_order_no limit 1 ),"
				+ " (select payment_order_no from getpin b where a.vessel_code=b.vessel_code1 and net_amount=pay_amountusd and payment_order_dt::date >=charter_From_Period::date+ (interval '3 day')  and payment_order_dt::date<=charter_to_Period::date+ (interval '3 day') order by payment_order_no limit 1 )) payment_order_no ,"
				+ " coalesce((select payment_order_dt from getpin b where a.vessel_code=b.vessel_code1 and net_amount=pay_amountusd and payment_order_dt::date >=charter_From_Period::date   and payment_order_dt::date<=charter_to_Period::date order by payment_order_no limit 1 ),"
				+ " (select payment_order_dt from getpin b where a.vessel_code=b.vessel_code1 and net_amount=pay_amountusd and payment_order_dt::date >=charter_From_Period::date+ (interval '3 day')  and payment_order_dt::date<=charter_to_Period::date+ (interval '3 day') order by payment_order_no limit 1 )) payment_order_dt,"
				+ " coalesce((select pay_amountusd from getpin b where a.vessel_code=b.vessel_code1 and net_amount=pay_amountusd and payment_order_dt::date >=charter_From_Period::date   and payment_order_dt::date<=charter_to_Period::date order by payment_order_no limit 1 ),"
				+ " (select pay_amountusd from getpin b where a.vessel_code=b.vessel_code1 and net_amount=pay_amountusd and payment_order_dt::date >=charter_From_Period::date+ (interval '3 day')  and payment_order_dt::date<=charter_to_Period::date+ (interval '3 day') order by payment_order_no limit 1 )) pay_amountusd "
				+ " from a a where approvedstatus='Approved' order by srno asc "
				+" 	 ) ,getremaingData as ( "
				+" 	 select a.*,''::text vessel_code1,''::text  payment_order_no ,''::text payment_order_dt,'0'::numeric as pay_amountusd from a where a.charterstmtcode not in (select charterstmtcode from filterbasedonDate) "
				+" 	 )select * from ( "
				
+" SELECT a.srno,a.charterhire_code,charterstmtcode,charter_from_period,charter_to_period,charter_amount,comm_lash, "
+" other,gross_amount,add_comm,survey,offhire_bunker,misc_agency,net_amount,remitted_amount,remitted_date,split,othersused,days,tab_no,vessel_approval_id,vessel_code, "
			+" 	vessel_name,flag,charterername,on_hire_hfo_qty,on_hire_hfo_price,on_hire_mgo_qty,on_hire_mgo_price,communications,entertainments,lashings,victualings,approved_dt,formulate, "
			+" 	vessel_code1,string_agg( payment_order_no,',') payment_order_no,string_agg( payment_order_dt,',') payment_order_dt,string_agg( coalesce(pay_amountusd,0)::text,',') pay_amountusd ,csComEvr,csComEvrLash "
			+ " FROM filterbasedonDate a group by a.srno,a.charterhire_code,charterstmtcode,charter_from_period,charter_to_period,charter_amount,comm_lash, "
			+" 	other,gross_amount,add_comm,survey,offhire_bunker,misc_agency,net_amount,remitted_amount,remitted_date,split,othersused,days,tab_no,vessel_approval_id,vessel_code, "
			+" 	vessel_name,flag,charterername,on_hire_hfo_qty,on_hire_hfo_price,on_hire_mgo_qty,on_hire_mgo_price,communications,entertainments,lashings,victualings,approved_dt,formulate, "
			+" 	vessel_code1,csComEvr,csComEvrLash  "
				
	 	+" UNION "
				
	 	+ " SELECT a.srno,a.charterhire_code,charterstmtcode,charter_from_period,charter_to_period,charter_amount,comm_lash,"
						+ " other,gross_amount,add_comm,survey,offhire_bunker,misc_agency,net_amount,remitted_amount,remitted_date,split,othersused,days,tab_no,vessel_approval_id,vessel_code,"
						+ " 	vessel_name,flag,charterername,on_hire_hfo_qty,on_hire_hfo_price,on_hire_mgo_qty,on_hire_mgo_price,communications,entertainments,lashings,victualings,approved_dt,formulate,"
						+ " 	vessel_code1,string_agg( payment_order_no,',') payment_order_no,string_agg( payment_order_dt,',') payment_order_dt,string_agg( coalesce(pay_amountusd,0)::text,','),csComEvr,csComEvrLash "
						+ "   FROM getremaingData a group by a.srno,a.charterhire_code,charterstmtcode,charter_from_period,charter_to_period,charter_amount,comm_lash,"
						+ " 	other,gross_amount,add_comm,survey,offhire_bunker,misc_agency,net_amount,remitted_amount,remitted_date,split,othersused,days,tab_no,vessel_approval_id,vessel_code,"
						+ " 	vessel_name,flag,charterername,on_hire_hfo_qty,on_hire_hfo_price,on_hire_mgo_qty,on_hire_mgo_price,communications,entertainments,lashings,victualings,approved_dt,formulate,"
						+ " vessel_code1,csComEvr,csComEvrLash  "
							 
							 + ") t  order by SUBSTRING(srno FROM '([0-9]+)')::BIGINT asc,charter_from_period::timestamp  ";

			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(query1);

/*			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_CHARTER_HIRE_Stmt,new Object[] { charterHireCode,charterHireCode,charterHireCode,charterHireCode });
*/			for (Map<String, Object> row : lRows) {
				VACharterHireStmtBean objVACharterHireStmtBean = new VACharterHireStmtBean();
				
				Double grossAmount= Double.valueOf(row.get("charter_Amount").toString())+Double.valueOf(row.get("communicationS").toString())+
						Double.valueOf(row.get("entertainmentS").toString())+Double.valueOf(row.get("lashingS").toString())+
						Double.valueOf(row.get("victualingS").toString())+Double.valueOf(row.get("other").toString());
				Double minusAmount= Double.valueOf(row.get("add_comm").toString())+Double.valueOf(row.get("offhire_bunker").toString())+
						Double.valueOf(row.get("misc_agency").toString())+Double.valueOf(row.get("survey").toString());
				//objVACharterHireStmtBean.setSrno(row.get("srno")==null || row.get("srno").toString()==null ? "1" : row.get("srno"));
				objVACharterHireStmtBean.setSrno((String) row.get("srno"));				
//				objVACharterHireStmtBean.setSrno(1);
				objVACharterHireStmtBean.setCharterHireCode((String) row.get("charterhire_code"));
				objVACharterHireStmtBean.setCharterHireStmtCode((String) row.get("charterStmtCode"));
				objVACharterHireStmtBean.setCharter_From_Period((String) row.get("charter_From_Period"));
				objVACharterHireStmtBean.setCharter_To_Period((String) row.get("charter_To_Period"));
				objVACharterHireStmtBean.setCharter_Amount(Double.valueOf(row.get("charter_Amount").toString()));
				objVACharterHireStmtBean.setComm_Lash(Double.valueOf(row.get("Comm_Lash").toString()));
				objVACharterHireStmtBean.setOther(Double.valueOf(row.get("other").toString()));
				objVACharterHireStmtBean.setOthersUsed((row.get("othersUsed").toString()));
				objVACharterHireStmtBean.setGross_amount(CommonExcelUtils.truncateDecimal(grossAmount).doubleValue());
				objVACharterHireStmtBean.setAdd_comm(Double.valueOf(row.get("add_comm").toString()));
				objVACharterHireStmtBean.setSurvey(Double.valueOf(row.get("survey").toString()));
				objVACharterHireStmtBean.setOffhire_bunker(Double.valueOf(row.get("offhire_bunker").toString()));
				objVACharterHireStmtBean.setMisc_agency(Double.valueOf(row.get("misc_agency").toString()));
				objVACharterHireStmtBean.setNet_amount(CommonExcelUtils.truncateDecimal(grossAmount-minusAmount).doubleValue());
				/*objVACharterHireStmtBean.setRemitted_amount(Double.valueOf(row.get("pay_amountusd").toString()));*/
				objVACharterHireStmtBean.setRemitted_amount(row.get("pay_amountusd").toString());
				objVACharterHireStmtBean.setRemitted_date(CommonUtil.returnEmptyForNull((String)row.get("payment_order_no")) +" / "+CommonUtil.returnEmptyForNull((String)row.get("payment_order_dt")));
				objVACharterHireStmtBean.setTabNo(CommonUtil.returnEmptyForNull((String) row.get("tab_no")));
				objVACharterHireStmtBean.setDays(Double.parseDouble((String.valueOf(row.get("days")))));
				objVACharterHireStmtBean.setVesselApprovalId(Integer.parseInt((String.valueOf(row.get("vessel_approval_id")))));
				objVACharterHireStmtBean.setVesselcode(CommonUtil.returnEmptyForNull((String) row.get("vessel_code")));
				objVACharterHireStmtBean.setVesselName(CommonUtil.returnEmptyForNull((String) row.get("vessel_name")));
				objVACharterHireStmtBean.setFlag(CommonUtil.returnEmptyForNull((String) row.get("flag"))); 
				objVACharterHireStmtBean.setChartererName(CommonUtil.returnEmptyForNull((String) row.get("chartererName"))); 
				
				objVACharterHireStmtBean.setCommunicationS(Double.valueOf(row.get("communicationS").toString()));
				objVACharterHireStmtBean.setEntertainmentS(Double.valueOf(row.get("entertainmentS").toString()));
				objVACharterHireStmtBean.setLashingS(Double.valueOf(row.get("lashingS").toString()));
				objVACharterHireStmtBean.setVictualingS(Double.valueOf(row.get("victualingS").toString()));
				objVACharterHireStmtBean.setVoucherNo(CommonUtil.returnEmptyForNull((String)row.get("payment_order_no")));
				objVACharterHireStmtBean.setRemittanceDate(CommonUtil.returnEmptyForNull((String)row.get("approved_dt")));
				objVACharterHireStmtBean.setFormulateCheck(CommonUtil.returnEmptyForNull((String)row.get("formulate")));
				
				objVACharterHireStmtBean.setCsComEvr(Double.valueOf(row.get("csComEvr").toString()));
				objVACharterHireStmtBean.setCsComEvrLash(Double.valueOf(row.get("csComEvrLash").toString()));
				alVACharterHireStmtBean.add(objVACharterHireStmtBean);
			}
			
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get getCharterHireStmtBean", e);
		}
		return alVACharterHireStmtBean;
	}

	@Override
	public boolean updateCharterHireStmtBean(VACharterHireStmtBean objVACharterHireStmtBean) {
		boolean isSuccess = false;
		int i = 0;
		try {
			UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			
			i = jdbcTemplate.update(
					VesselApprovalQueryUtil.UPDATE_VESSEL_CHARTER_STMT_DET,
					new Object[] { objVACharterHireStmtBean.getCharter_Amount(), objVACharterHireStmtBean.getComm_Lash(),
							objVACharterHireStmtBean.getOther(), objVACharterHireStmtBean.getGross_amount(), objVACharterHireStmtBean.getAdd_comm(),
							objVACharterHireStmtBean.getSurvey(), objVACharterHireStmtBean.getOffhire_bunker(),
							objVACharterHireStmtBean.getMisc_agency(), objVACharterHireStmtBean.getNet_amount(),
							objVACharterHireStmtBean.getRemitted_amount(),
							objVACharterHireStmtBean.getTabNo(),objVACharterHireStmtBean.getCharter_From_Period(),objVACharterHireStmtBean.getCharter_To_Period(),
							objVACharterHireStmtBean.getCommunicationS(),objVACharterHireStmtBean.getEntertainmentS(),objVACharterHireStmtBean.getVictualingS(),objVACharterHireStmtBean.getLashingS(),
							objVACharterHireStmtBean.getFormulateCheck(),objVACharterHireStmtBean.getCharter_To_Period(),objVACharterHireStmtBean.getCharter_From_Period(),objVACharterHireStmtBean.getCharterHireCode(), objVACharterHireStmtBean.getCharterHireStmtCode() });

			if (i > 0) {
				isSuccess = true;
			}
			
			UserLog userLog = userlogDao.userLogForUpdate(new VACharterHireStmtBean(), objVACharterHireStmtBean, objVACharterHireStmtBean.getCharterHireStmtCode(), userDetail.getUserId());

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addcharter statemt", e);
		}
		return isSuccess;
	}

	@Override
	public VesselApprovalResultBean saveCharterHireStmtBean(VACharterHireStmtBean objVACharterHireStmtBean) {
		boolean isSuccess = false;
		VesselApprovalResultBean resultBean = new VesselApprovalResultBean();
		int i = 0;
		resultBean.setSuccess(false);
		try {
			String query = " set datestyle to DMY" ;
			jdbcTemplate.execute(query);
			String splitId =   "";
		if(objVACharterHireStmtBean.getSplit()!=null && objVACharterHireStmtBean.getSplit().equalsIgnoreCase("true")){
			try{
				splitId =   jdbcTemplate.queryForObject(VesselApprovalQueryUtil.GET_SPLIT_ID_old, new Object[] { objVACharterHireStmtBean.getCharterHireCode(),objVACharterHireStmtBean.getCharter_From_Period() }, String.class);
			}catch (Exception e){
				e.printStackTrace();
			}
		}
			if(splitId!=null && splitId.isEmpty()){
				splitId = null;
			}
			objVACharterHireStmtBean.setCharterHireStmtCode(jdbcTemplate.queryForObject(VesselApprovalQueryUtil.GET_MAX_CHARTERSTMT, new Object[] {  }, String.class));

			i = jdbcTemplate.update(
					VesselApprovalQueryUtil.INSERT_VESSEL_CHARTER_STMT_DET,
					new Object[] { objVACharterHireStmtBean.getCharterHireCode(),objVACharterHireStmtBean.getCharterHireStmtCode(),objVACharterHireStmtBean.getCharter_Amount(), objVACharterHireStmtBean.getComm_Lash(),
							objVACharterHireStmtBean.getOther(), objVACharterHireStmtBean.getGross_amount(), objVACharterHireStmtBean.getAdd_comm(),
							objVACharterHireStmtBean.getSurvey(), objVACharterHireStmtBean.getOffhire_bunker(),
							objVACharterHireStmtBean.getMisc_agency(), objVACharterHireStmtBean.getNet_amount(),
							objVACharterHireStmtBean.getRemitted_amount(),
							objVACharterHireStmtBean.getTabNo(),objVACharterHireStmtBean.getCharter_From_Period(),objVACharterHireStmtBean.getCharter_To_Period(),
							objVACharterHireStmtBean.getCommunicationS(),objVACharterHireStmtBean.getEntertainmentS(),objVACharterHireStmtBean.getVictualingS(),
							objVACharterHireStmtBean.getLashingS(),objVACharterHireStmtBean.getCharter_To_Period(),objVACharterHireStmtBean.getCharter_From_Period(),
							objVACharterHireStmtBean.getVesselcode(),objVACharterHireStmtBean.getFormulateCheck(),splitId });

			if (i > 0) {
				isSuccess = true;
				resultBean.setSuccess(true);
				resultBean.setObjCharterHireStmtBean(objVACharterHireStmtBean);
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in addVesselMaster", e);
		}
		return resultBean;
	}
	
	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}

	@Override
	public boolean approveMailToBilling(VACharterHireDTLBean objVACharterHireDTLBean) throws Exception {
		boolean isSuccess = false;
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			
			System.out.println("** :" +objVACharterHireDTLBean.getVessel());
			
			//String vesselName =   jdbcTemplate.queryForObject(CharterHireMasterQueryUtil.getVesselName, new Object[] { objVACharterHireDTLBean.getCharterHireCode() }, String.class);
			
			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();

			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userDetail.getUserId() },
					new BeanPropertyRowMapper<>(BunkerRateEmployeeBean.class));

			Email email = new Email();
			String fromEmailId = objEmployeeBean.getEmployeeEmailId();
			String toMailIds = "appsupport@marsaocean.com";
 			String[] toMailAddress = getMailIdSeparate(toMailIds);
			email.setFromEmailAddress(fromEmailId);
			System.out.println("fromEmailId :" + fromEmailId);
			email.setToEmailAddress(toMailAddress);
			String toCCMailIds = "appsupport@marsaocean.com";
 			String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
			email.setCcEmailAddress(ccEmailAddress);

			StringBuffer sb = new StringBuffer();
			String path = "";

			sb.append("<html><body>");
			sb.append("<div>Dear " + " All " + ",</div>Good day<br><br>");

			sb.append("<div style=\"width:100%\">" + CommonUtil.returnEmptyForNull(objVACharterHireDTLBean.getVessel())
					+ " fixed under below terms  " + "</b> </div><br>");

			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"

			+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Charter From Date</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Charter To Date</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Charter Hire Amount</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">JV Charter Hire Amount</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Cevll</th></thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";

			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objVACharterHireDTLBean.getFromDate() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
					+ CommonUtil.returnEmptyForNull(objVACharterHireDTLBean.getToDate()) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + Double.valueOf(df.format(objVACharterHireDTLBean.getCharterHireAmount()))	+ "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + Double.valueOf(df.format(objVACharterHireDTLBean.getJvCharterHireAmount())) + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: right;color: #000;\">" + Double.valueOf(df.format(objVACharterHireDTLBean.getCevll())) + "</td>";
			sTrHtml += "</tr> ";

			trTag = trTag + sTrHtml;
			sb.append(trTag);

			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html>");

			sb.append("<p style=\"width:100%;padding:20px 0 0 0;font-size: 10.0pt;color:#000;\">Best Regards</p>");

			sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName())
					+ "<br>" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:15px 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:0 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "</p>");
			sb.append("<p style=\"wdth:50%;padding:5px 0 0 0;color:#000;\">" + "T: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "<br>F: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "<br>Email: "
					+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()) + "</p>");

			email.setBodyHtml(sb.toString());
			email.setSubject(CommonUtil.returnEmptyForNull(objVACharterHireDTLBean.getVessel()) + " - Charter Hire");

			MailUtility.sendMail(email, path);
			isSuccess = true;

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get approveMailToBilling", e);
		}
		return isSuccess;
	}

	@Override
	public List<SelectivityBean> getCharterNameList() {
		List<SelectivityBean> alResultCharterList = new ArrayList<>();
		try {
			alResultCharterList = jdbcTemplate.query(CharterHireMasterQueryUtil.getCharterNameList, new BeanPropertyRowMapper<>(
					SelectivityBean.class));

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getCharterList", e);
		}
		return alResultCharterList;
	}

	@Override
	public boolean addCharterName(String charterName) {
		boolean isSuccess = false;
		try {
			int psCount = jdbcTemplate.queryForObject(CharterHireMasterQueryUtil.GET_CHARTER_NAME_COUNT, new Object[] { charterName }, Integer.class);
			if (psCount == 0) {
				int ps = jdbcTemplate.update(CharterHireMasterQueryUtil.INSERT_CHARTER_NAME, new Object[] { charterName });
				if (ps > 0)
					isSuccess = true;
				else
					isSuccess = false;
			} else {
				isSuccess = false;
			}
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Add Charter Name", e);
		}
		return isSuccess;
	}
	
	@Override
	public String generateCharterHireReport(VACharterHireStmtBean objVACharterHireStmtBean,String path) {
		String fileName="";
		try {
			String row =objVACharterHireStmtBean.getSrno();
			List<VACharterHireStmtBean> alVACharterHireStmtBean = new ArrayList<>();

			alVACharterHireStmtBean = jdbcTemplate.query(VesselApprovalQueryUtil.GET_CHARTER_HIRE_Stmt_Report,
						new Object[] { objVACharterHireStmtBean.getCharterHireStmtCode() }, new BeanPropertyRowMapper<>(VACharterHireStmtBean.class));

			  fileName =	createCharterHireReport(alVACharterHireStmtBean, path,row,  objVACharterHireStmtBean.getCharterHireStmtCode(),objVACharterHireStmtBean.getSrno());
				System.out.println("ResultSet" + alVACharterHireStmtBean.size());
			 
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in addVesselMaster", e);
		}finally{
			
		}
		return fileName;
	}
	
	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}

	public String checkNullString(String value) {
		try {
			value = value == null || value.equalsIgnoreCase("null") ? "" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}
	
 
	
	
	private String createCharterHireReport(List<VACharterHireStmtBean> alVACharterHireStmtBean, String path, String rowNum,  
			String stmtCode,String slNo) {
		String fileName="";
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			Sheet sheet = wb.createSheet("Charter Hire statement");
			
			
			
//			XSSFColor color_red = getXSSFColor("FF0000");
			XSSFColor color_blue = getXSSFColor("336699");
			XSSFColor color_black = getXSSFColor("000000");

			sheet.setZoom(4, 5);
			sheet.setDisplayGridlines(false);

			Font calibri9 = wb.createFont();
			calibri9 = wb.createFont();
			calibri9.setColor(IndexedColors.BLACK.getIndex());
			calibri9.setFontName("Calibri");
			calibri9.setFontHeightInPoints((short) 9);
			
			Font calibri10 = wb.createFont();
			calibri10 = wb.createFont();
			calibri10.setColor(IndexedColors.BLACK.getIndex());
			calibri10.setFontName("Calibri");
			calibri10.setFontHeightInPoints((short) 10);
			
			Font calibri10Bold = wb.createFont();
			calibri10Bold = wb.createFont();
			calibri10Bold.setColor(IndexedColors.BLACK.getIndex());
			calibri10Bold.setFontName("Calibri");
			calibri10Bold.setFontHeightInPoints((short) 10);
			calibri10Bold.setBoldweight(Font.BOLDWEIGHT_BOLD);
			
			Font calibri10BoldUdl = wb.createFont();
			calibri10BoldUdl = wb.createFont();
			calibri10BoldUdl.setColor(IndexedColors.BLACK.getIndex());
			calibri10BoldUdl.setFontName("Calibri");
			calibri10BoldUdl.setFontHeightInPoints((short) 10);
			calibri10BoldUdl.setBoldweight(Font.BOLDWEIGHT_BOLD);
			calibri10BoldUdl.setUnderline(XSSFFont.U_SINGLE);
			
			Font calibri11 = wb.createFont();
			calibri11 = wb.createFont();
			calibri11.setColor(IndexedColors.BLACK.getIndex());
			calibri11.setFontName("Calibri");
			calibri11.setFontHeightInPoints((short) 11);
			
			Font calibri11Bold = wb.createFont();
			calibri11Bold = wb.createFont();
			calibri11Bold.setColor(IndexedColors.BLACK.getIndex());
			calibri11Bold.setFontName("Calibri");
			calibri11Bold.setFontHeightInPoints((short) 11);
			calibri11Bold.setBoldweight(Font.BOLDWEIGHT_BOLD);
			
			Font calibri11ItalicUdl = wb.createFont();
			calibri11ItalicUdl = wb.createFont();
			calibri11ItalicUdl.setColor(IndexedColors.BLACK.getIndex());
			calibri11ItalicUdl.setFontName("Calibri");
			calibri11ItalicUdl.setFontHeightInPoints((short) 11);
			calibri11ItalicUdl.setItalic(true);
			calibri11ItalicUdl.setUnderline(XSSFFont.U_SINGLE);
			
			Font calibri12Bold = wb.createFont();
			calibri12Bold = wb.createFont();
			calibri12Bold.setColor(IndexedColors.BLACK.getIndex());
			calibri12Bold.setFontName("Calibri");
			calibri12Bold.setFontHeightInPoints((short) 12);
			calibri12Bold.setBoldweight(Font.BOLDWEIGHT_BOLD);
			
			XSSFCellStyle calibri9baseStyl = wb.createCellStyle();
			calibri9baseStyl.setFont(calibri9);
			
			XSSFCellStyle calibri9leftalignStyl = wb.createCellStyle();
			calibri9leftalignStyl.setFont(calibri9);
			calibri9leftalignStyl.setAlignment(CellStyle.ALIGN_LEFT);
			
			XSSFCellStyle calibri10baseStyl = wb.createCellStyle();
			calibri10baseStyl.setFont(calibri10);
			
			XSSFCellStyle calibri10leftalignStyl = wb.createCellStyle();
			calibri10leftalignStyl.setFont(calibri10);
			calibri10leftalignStyl.setAlignment(CellStyle.ALIGN_LEFT);
			
			XSSFCellStyle calibri10BldUndlStyl = wb.createCellStyle();
			calibri10BldUndlStyl.setFont(calibri10BoldUdl);
			
			XSSFCellStyle calibri10BldStyl = wb.createCellStyle();
			calibri10BldStyl.setFont(calibri10Bold);
			
			XSSFCellStyle calibri10centrStyl = wb.createCellStyle();
			calibri10centrStyl.setFont(calibri10);
			calibri10centrStyl.setAlignment(CellStyle.ALIGN_CENTER);
			
			XSSFCellStyle calibri11basecenterStyl = wb.createCellStyle();
			calibri11basecenterStyl.setFont(calibri11);
			calibri11basecenterStyl.setAlignment(CellStyle.ALIGN_CENTER);
			
			XSSFCellStyle calibri11baserightStyl = wb.createCellStyle();
			calibri11baserightStyl.setFont(calibri11);
			calibri11baserightStyl.setAlignment(CellStyle.ALIGN_RIGHT);
			
			XSSFCellStyle calibri11itlicUdlStyl = wb.createCellStyle();
			calibri11itlicUdlStyl.setFont(calibri11ItalicUdl);
			calibri11itlicUdlStyl.setAlignment(CellStyle.ALIGN_CENTER);

			
			XSSFCellStyle calibri11Boldstyl = wb.createCellStyle();
			calibri11Boldstyl.setFont(calibri11Bold);
			
			XSSFCellStyle calibri11Boldbgclrstyl = wb.createCellStyle();
			calibri11Boldbgclrstyl.setFont(calibri11Bold);
			calibri11Boldbgclrstyl.setFillForegroundColor(IndexedColors.GREY_50_PERCENT.getIndex());
			calibri11Boldbgclrstyl.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			calibri11Boldbgclrstyl.setAlignment(CellStyle.ALIGN_RIGHT);
			
			XSSFCellStyle calibri12BoldStyl = wb.createCellStyle();
			calibri12BoldStyl.setFont(calibri12Bold);
			calibri12BoldStyl.setAlignment(CellStyle.ALIGN_CENTER);
			
			
			
			
//			Font font4 = wb.createFont();
//			font4.setFontHeight((short) 200);
//			font4.setFontName("Arial Black");
//			font4.setColor(IndexedColors.BLACK.getIndex());
//			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
//			((XSSFFont) font4).setColor(color_black);
//			XSSFCellStyle style4 = wb.createCellStyle();
//			style4.setFillPattern(CellStyle.SOLID_FOREGROUND);
//			// font4.setUnderline(XSSFFont.U_SINGLE);
//			style4.setWrapText(true);
//			style4.setFont(font4);
//			style4.setAlignment(CellStyle.ALIGN_CENTER);
//
//			Font font5 = wb.createFont();
//			XSSFCellStyle style5 = wb.createCellStyle();
//			font5.setFontHeight((short) 200);
//			font5.setFontName("Arial Black");
//			font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
//			((XSSFFont) font5).setColor(color_blue);
//			style5.setWrapText(true);
//			style5.setFont(font5);
//			style5.setAlignment(CellStyle.ALIGN_CENTER);
//
//			XSSFCellStyle style6 = wb.createCellStyle();
//			style6.setFillForegroundColor(IndexedColors.WHITE.getIndex());
////			font6.setColor(IndexedColors.BLACK.getIndex());
//			style6.setFillPattern(CellStyle.SOLID_FOREGROUND);
////			font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
//			style6.setAlignment(CellStyle.ALIGN_CENTER);
//			style6.setWrapText(true);
//			style6.setFont(font5);
//
//			XSSFCellStyle stylenormalleftalign = wb.createCellStyle();
//			Font font6 = wb.createFont();
//			font6 = wb.createFont();
//			font6.setColor(IndexedColors.BLACK.getIndex());
//			stylenormalleftalign.setFillForegroundColor(IndexedColors.WHITE.getIndex());
//			stylenormalleftalign.setFillPattern(CellStyle.SOLID_FOREGROUND);
//			stylenormalleftalign.setAlignment(CellStyle.ALIGN_LEFT);
//			stylenormalleftalign.setWrapText(true);
//			stylenormalleftalign.setFont(font6);
//			
//			XSSFCellStyle style7 = wb.createCellStyle();
//			Font font7 = wb.createFont();
//			style7.setFillForegroundColor(IndexedColors.WHITE.getIndex());
//			font7.setColor(IndexedColors.BLACK.getIndex());
//			style7.setFillPattern(CellStyle.SOLID_FOREGROUND);
//			style7.setAlignment(CellStyle.ALIGN_CENTER);
//			style7.setWrapText(true);
//			font7.setFontHeightInPoints((short) 14);
//			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
////			((XSSFFont) font7).setColor(color_blue);
//			font7.setUnderline(XSSFFont.U_SINGLE);
//			style7.setFont(font7);


			Row row = sheet.createRow((short) 0);

			String datequery = "select to_char(charter_From_Period,'dd/mm/yyyy') as datee from charterhire_statement where charterStmtCode::int= " + stmtCode;
			List<Map<String, Object>> ro = jdbcTemplate.queryForList(datequery);
			String date = "";

			for (Map<String, Object> values : ro) {
				date = values.get("datee").toString();
			}

//			String split = "";
			int rowCount = 0;
			for (VACharterHireStmtBean objValue : alVACharterHireStmtBean) {

				String ownVessels[] = { "SIMA PERFECT", "SIMA PRESTIGE", "SIMA PRIDE", "CAPT. KATTELMANN", "SIMA SADAF", "SIMA SAPPHIRE", "SIMA SAHBA", "SIMA GENESIS",
						"SIMA GISELLE", "RUBY" };
				String Address1 = "";
				String Address2 = "";
				String Address3 = "";
				String billto = "";
				String vesselName = jdbcTemplate.queryForObject(CharterHireMasterQueryUtil.getVesselName, new Object[] { objValue.getCharterHireCode() }, String.class);

				if (Arrays.asList(ownVessels).contains(vesselName.toUpperCase())) {

					Address2 = " 79 Anson Road #10-05 Singapore 079906, Contact no.: (65) 6223 3859 ";
					Address3 = " Correspondence Address: P.O. Box 23743, Dubai, U.A.E. Tel: 397 6222 Fax 397 6600 ";

					if ("SIMA PERFECT".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Perfect Navigation Pte.ltd ";
						billto = " Cosco ";
					} else if ("SIMA PRESTIGE".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Prime Navigation Pte.ltd ";
						billto = "  ";
					} else if ("SIMA PRIDE".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Pride Navigation Pte.ltd ";
						billto = " Marsa Liner Shipping LLC ";
					} else if ("CAPT. KATTELMANN".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Sapphire Navigation Pte.ltd ";
						billto = " Adnatco ";
					} else if ("SIMA SADAF".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Greatlakes Navigation Pte.ltd ";
						billto = " MOL  ";
					} else if ("SIMA SAPPHIRE".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Sapphire Navigation Pte.ltd ";
						billto = "  ";
					} else if ("SIMA SAHBA".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Greatlakes Navigation Pte.ltd ";
						billto = " Adnatco ";
					} else if ("SIMA GENESIS".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Genesis Navigation Pte.ltd ";
						billto = " Marsa Shipping pte. Ltd ";
					} else if ("SIMA GISELLE".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Giselle Navigation Pte.ltd ";
						billto = " Marsa Shipping pte. Ltd ";
					} else if ("RUBY".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Marsa Shipping pte. Ltd ";
						billto = " Marsa Liner Shipping LLC ";
					}

				} else {
					Address1 = " Marsa Liner Shipping LLC ";
					Address2 = " P.O. Box 5216,  Panama City, Panama. ";
					Address3 = " Correspondence Address:  P.O. Box 23743, Dubai, U.A.E.  Tel: +971 4 366 3838  Fax: +971 4 452 2249 ";
				}

				row = sheet.createRow((short) rowCount);

				Cell cell = row.createCell((short) 0);
				cell.setCellValue("");
//				cell.setCellStyle(style6);

				cell = row.createCell((short) 1);
				cell.setCellValue("");
//				cell.setCellStyle(style6);
				

				row = sheet.createRow((short) ++rowCount);
				cell = row.createCell((short) 1);
				cell.setCellValue("");
//				cell.setCellStyle(style6);

				cell = row.createCell((short) 1);
				cell.setCellValue("Date : "+date);
				cell.setCellStyle(calibri10leftalignStyl);

//				cell = row.createCell((short) 2);
//				cell.setCellValue("");
//				cell.setCellStyle(style7);

				row = sheet.createRow((short) ++rowCount);
				cell = row.createCell((short) 1);
				cell.setCellValue("");
				cell.setCellStyle(calibri10leftalignStyl);

				cell = row.createCell((short) 1);
				cell.setCellValue("Charter Hire No : "+rowNum);
				cell.setCellStyle(calibri10leftalignStyl);

				row = sheet.createRow((short) ++rowCount);
				cell = row.createCell((short) 1);
				cell.setCellValue("");
				cell.setCellStyle(calibri10leftalignStyl);

				cell = row.createCell((short) 1);
				cell.setCellValue("");
				cell.setCellStyle(calibri10leftalignStyl);

				row = sheet.createRow((short) ++rowCount);
				cell = row.createCell((short) 1);
				cell.setCellValue("");
				cell.setCellStyle(calibri10leftalignStyl);

				cell = row.createCell((short) 1);
				cell.setCellValue("CHARTER HIRE STATEMENT");
				cell.setCellStyle(calibri12BoldStyl);
				
				row = sheet.createRow((short) ++rowCount);

				cell = row.createCell((short) 1);
				cell.setCellValue("Vessel Name : " + vesselName);
				cell.setCellStyle(calibri11itlicUdlStyl);
				

				if (Arrays.asList(ownVessels).contains(vesselName.toUpperCase())) {

					row = sheet.createRow((short) ++rowCount);

					cell = row.createCell((short) 1);
					cell.setCellValue("");
					cell.setCellStyle(calibri10baseStyl);

					cell = row.createCell((short) 1);
					cell.setCellValue("BILL TO : " + billto);
					cell.setCellStyle(calibri10baseStyl);
					
				}

				List<Map<String, Object>> rows = null;
				String splitCharterNo = "";
//				split = jdbcTemplate.queryForObject(VesselApprovalQueryUtil.sCheckSplit, new Object[] { stmtCode }, String.class);
//				if ("".equalsIgnoreCase(checkNullString(split)) || checkNullString(split).isEmpty()) {
//					rows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sgetPeriodValuesNoSPlit, new Object[] { stmtCode });
//				} else {
//					rows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sgetPeriodValuesSPlit, new Object[] { split });
//				}
				splitCharterNo = jdbcTemplate.queryForObject(CharterHireMasterQueryUtil.get_split_chrt_no, new Object[] { objValue.getCharterHireCode(),stmtCode }, String.class);

				rows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sgetPeriodValuesSPlit_new, new Object[] { objValue.getCharterHireCode(),splitCharterNo });

				String othersUsed = "";
				
//				row = sheet.createRow((short) 9);
//				cell = row.createCell((short) 6);
//				cell.setCellStyle(calibri11Boldstyl);
//				cell.setCellValue("Total in USD ");
				
				rowCount = 9;
				Row row4 = sheet.createRow((short) rowCount++);

				cell = row4.createCell((short) 0);
				cell.setCellStyle(calibri10BldStyl);
				cell.setCellValue("  A ");

				cell = row4.createCell((short) 1);
				cell.setCellStyle(calibri10BldUndlStyl);
				cell.setCellValue("PERIOD ");

				cell = row4.createCell((short) 6);
				cell.setCellStyle(calibri11Boldbgclrstyl);
				cell.setCellValue("Total in USD ");

				int i = rowCount++;
				for (Map<String, Object> values : rows) {

					othersUsed = othersUsed + "," + values.get("othersUsed").toString().trim();

					Row row5 = sheet.createRow((short) ++i);

					cell = row5.createCell((short) 1);
					cell.setCellValue("From ");

					cell = row5.createCell((short) 2);
					cell.setCellValue(values.get("charter_From_Period").toString());

					Row row6 = sheet.createRow((short) ++i);

					cell = row6.createCell((short) 1);
					cell.setCellValue("To ");

					cell = row6.createCell((short) 2);
					cell.setCellValue(values.get("charter_To_Period").toString());

					Row row7 = sheet.createRow((short) ++i);

					cell = row7.createCell((short) 1);
					cell.setCellValue("i.e ");

					cell = row7.createCell((short) 2);
					cell.setCellValue(values.get("days").toString() + " Days * ");

					cell = row7.createCell((short) 3);
					cell.setCellValue(" USD " +  (CommonUtil.round(convertStringToDouble(String.valueOf(values.get("chartAmt"))),2) ));

					cell = row7.createCell((short) 6);
					cell.setCellValue( (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("CHARTER_AMOUNT"))),2)));
					cell.setCellStyle(calibri11baserightStyl);
					++i;

				}

				Row row8 = sheet.createRow((short) ++i);

				rows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sget_com_amt, new Object[] { objValue.getCharterHireCode(),splitCharterNo });
				
				cell = row8.createCell((short) 0);
				cell.setCellStyle(calibri10BldStyl);
				cell.setCellValue("  B ");

				cell = row8.createCell((short) 1);
				cell.setCellStyle(calibri10BldUndlStyl);
				cell.setCellValue("ADDRESS COMMISSION ");

				cell = row8.createCell((short) 6);
				for (Map<String, Object> values : rows) {
					cell.setCellValue( (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("add_comm"))),2))*-1);
					cell.setCellStyle(calibri11baserightStyl);
				}
				
				Row row9 = sheet.createRow((short) ++i);
				
				cell = row9.createCell((short) 0);
				cell.setCellStyle(calibri10BldStyl);
				cell.setCellValue("  C ");

				cell = row9.createCell((short) 1);
				cell.setCellStyle(calibri10BldUndlStyl);
				cell.setCellValue("CHARTERER'S EXPENSE");
				
				List<Map<String, Object>> rows4 = null;

				rows4 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetCommLashingWithSplit_new, new Object[] { objValue.getCharterHireCode(),splitCharterNo });
				int slno = 0;
				for (Map<String, Object> values : rows4) {
					++slno;
					if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("communication")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 1);
						cell.setCellValue("Communication");

						cell = row9.createCell((short) 6);
						cell.setCellValue(  (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("communication"))),2)));
						cell.setCellStyle(calibri11baserightStyl);

					} if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("entertainment")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 1);
						cell.setCellValue("EVR");

						cell = row9.createCell((short) 6);
						cell.setCellValue( (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("entertainment"))),2)));
						cell.setCellStyle(calibri11baserightStyl);

					} if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("victualing")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 1);
						cell.setCellValue(" Victualling ");

						cell = row9.createCell((short) 6);
						cell.setCellValue(  (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("victualing"))),2)));
						cell.setCellStyle(calibri11baserightStyl);

					} if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("lashing")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 1);
						cell.setCellValue("Lashing Expense");

						cell = row9.createCell((short) 6);
						cell.setCellValue( (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("lashing"))),2)));
						cell.setCellStyle(calibri11baserightStyl);

					} if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("ls1")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 1);
						cell.setCellValue("Comm/EVR");

						cell = row9.createCell((short) 6);
						cell.setCellValue(  (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("ls1"))),2)));
						cell.setCellStyle(calibri11baserightStyl);

					} if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("ls2")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 1);
						cell.setCellValue("Comm/EVR/Lashing");

						cell = row9.createCell((short) 6);
						cell.setCellValue( df.format(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("ls2"))),2)));
						cell.setCellStyle(calibri11baserightStyl);
					}if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("survey")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 1);
						cell.setCellValue("Survey");

						cell = row9.createCell((short) 6);
						cell.setCellValue(  (CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("survey")))));
						cell.setCellStyle(calibri11baserightStyl);

					}if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("offhire_bunker")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 1);
						cell.setCellValue("Bunker(DEL/REDEL)");

						cell = row9.createCell((short) 6);
						cell.setCellValue(  CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("offhire_bunker"))),2));
						cell.setCellStyle(calibri11baserightStyl);

					}if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("misc_agency")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 1);
						cell.setCellValue("Misc. Agency");

						cell = row9.createCell((short) 6);
						cell.setCellValue(  CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("misc_agency"))),2));
						cell.setCellStyle(calibri11baserightStyl);

					}
				}
				
				rows4 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.get_other_expense_dtl, new Object[] { objValue.getCharterHireCode(),splitCharterNo });
				String subheading = ""; 
				Double othgrpTotal =0.0;
				if(rows4!=null && rows4.size()>0){
					for (Map<String, Object> values : rows4) {
						if(!subheading.equals(String.valueOf(values.get("expenses")).split("-")[0])){
							if(othgrpTotal!=0){
								Row prerw = sheet.getRow(i);
								cell = row9.createCell((short) 6);
								cell.setCellValue( CommonUtil.round(othgrpTotal,2));
								cell.setCellStyle(calibri11baserightStyl);
								othgrpTotal =0.0;
							}
							
							row9 = sheet.createRow((short) ++i);
							subheading = String.valueOf(values.get("expenses")).split("-")[0];
							cell = row9.createCell((short) 1);
							cell.setCellValue(subheading);
							cell.setCellStyle(calibri11Boldstyl);
							/////subdetails
							row9 = sheet.createRow((short) ++i);
							cell = row9.createCell((short) 1);
							cell.setCellValue(String.valueOf(values.get("expenses")));
							
							cell = row9.createCell((short) 5);
							cell.setCellValue(  CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("amount"))),2));
							othgrpTotal = othgrpTotal+CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("amount")));
							
						}else{
							row9 = sheet.createRow((short) ++i);
							cell = row9.createCell((short) 1);
							cell.setCellValue(String.valueOf(values.get("expenses")));
							
							cell = row9.createCell((short) 5);
							cell.setCellValue(  CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("amount"))),2));
							othgrpTotal = othgrpTotal+CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("amount")));
						}
					}
					cell = row9.createCell((short) 6);
					cell.setCellValue(  (CommonUtil.round(othgrpTotal,2)));
					cell.setCellStyle(calibri11baserightStyl);
					othgrpTotal = 0.0;
				}
				
				/////owner other charges////
				Row row91 = sheet.createRow((short) ++i);
				row91.setHeightInPoints((short) 18);
				cell = row91.createCell((short) 0);
				cell.setCellStyle(calibri10BldStyl);
				cell.setCellValue("  D ");

				cell = row91.createCell((short) 1);
				cell.setCellStyle(calibri10BldUndlStyl);
				cell.setCellValue("OWNER EXPENSE");
				rows4 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.get_owner_other_expense_dtl, new Object[] { objValue.getCharterHireCode(),splitCharterNo });
				subheading = ""; 
				othgrpTotal =0.0;
				if(rows4!=null && rows4.size()>0){
					for (Map<String, Object> values : rows4) {
						if(!subheading.equals(String.valueOf(values.get("owner_expenses")).split("-")[0])){
							if(othgrpTotal!=0){
								Row prerw = sheet.getRow(i);
								cell = row9.createCell((short) 6);
								cell.setCellValue( (CommonUtil.round(othgrpTotal,2))*-1);
								cell.setCellStyle(calibri11baserightStyl);
								othgrpTotal =0.0;
							}
							
							row9 = sheet.createRow((short) ++i);
							subheading = String.valueOf(values.get("owner_expenses")).split("-")[0];
							cell = row9.createCell((short) 1);
							cell.setCellValue(subheading);
							cell.setCellStyle(calibri11Boldstyl);
							/////subdetails
							row9 = sheet.createRow((short) ++i);
							cell = row9.createCell((short) 1);
							cell.setCellValue(String.valueOf(values.get("owner_expenses")));
							
							cell = row9.createCell((short) 5);
							cell.setCellValue( (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("owner_amount"))),2))*-1);
							othgrpTotal = othgrpTotal+CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("owner_amount"))),2);
							
						}else{
							row9 = sheet.createRow((short) ++i);
							cell = row9.createCell((short) 1);
							cell.setCellValue(String.valueOf(values.get("owner_expenses")));
							
							cell = row9.createCell((short) 5);
							cell.setCellValue(  (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("owner_amount"))),2))*-1);
							othgrpTotal = othgrpTotal+CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("owner_amount"))),2);
						}
					}
					cell = row9.createCell((short) 6);
					cell.setCellValue(  (CommonUtil.round(othgrpTotal,2))*-1);
					cell.setCellStyle(calibri11baserightStyl);
					othgrpTotal = 0.0;
				}
				
				String join = "";
				if (othersUsed.matches(",|,,")) {
					othersUsed = "0";
				}

				if (othersUsed.replaceFirst("^,", "").contains(",")) {
					ArrayList<String> strList = new ArrayList<>();
					for (String k : othersUsed.replaceFirst("^,", "").split(","))
						strList.add("'" + k + "'");
					StringBuilder result = new StringBuilder();
					for (String val : strList) {
						result.append(val);
						result.append(",");
					}
					join = result.substring(0, result.length() - 1);
				} else {
					join = othersUsed.replaceFirst("^,", "").trim();
				}

				if ("".equalsIgnoreCase(join)) {
					join = "'0'";
				}

				String sgetOtherUsedDet = "select insurance_id,type,amount from VESSEL_APPROVAL_INSURANCE where insurance_id in (" + join + ") ";
				System.out.println("query : " + sgetOtherUsedDet);
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(sgetOtherUsedDet);

				for (Map<String, Object> values : rows1) {

					Row row10 = sheet.createRow((short) ++i);

					++slno;
					cell = row10.createCell((short) 0);
					cell.setCellValue(slno);

					cell = row10.createCell((short) 1);
					cell.setCellValue(values.get("type").toString());

					cell = row10.createCell((short) 6);
					cell.setCellValue(  (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("amount"))),2)));
					cell.setCellStyle(calibri11baserightStyl);
				}

				double foTotal = 0.0;
				double goTotal = 0.0;
				double others = 0.0;
				if (rowNum != null  && rowNum.equals("1") ) {

					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.getBunkerValues, new Object[] { objValue.getCharterHireCode() });

					Row row20 = sheet.createRow((short) ++i);
					cell = row20.createCell((short) 1);
					cell.setCellValue("On-hire Bunker");

					for (Map<String, Object> values : rows2) {
						Row row18 = sheet.createRow((short) ++i);

						cell = row18.createCell((short) 2);
						cell.setCellValue(" FO : " + String.valueOf(values.get("fo_qty")) + " mt * USD " + String.valueOf(values.get("fo_price")));

						cell = row18.createCell((short) 6);
						cell.setCellValue(  (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("fo_total"))),2)));
						cell.setCellStyle(calibri11baserightStyl);
						foTotal = CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("fo_total")));

						Row row19 = sheet.createRow((short) ++i);
						cell = row19.createCell((short) 2);
						cell.setCellValue(" GO : " + String.valueOf(values.get("go_qty")) + " mt * USD " + String.valueOf(values.get("go_price")));

						cell = row19.createCell((short) 6);
						cell.setCellValue(  (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("go_total"))),2)));
						cell.setCellStyle(calibri11baserightStyl);
						goTotal = CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("go_total")));
					}
					++i;
				} else {
					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.getOtherValue, new Object[] { stmtCode });

					Row row20 = sheet.createRow((short) ++i);
					cell = row20.createCell((short) 1);
					cell.setCellValue("Others");

					for (Map<String, Object> values : rows2) {

						cell = row20.createCell((short) 6);
						cell.setCellValue(  (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("other"))),2)));
						cell.setCellStyle(calibri11baserightStyl);
						others = CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("other")));

					}
					++i;

				}
				Integer tmpfinalrowcount = i;
				++i;
				Integer totalcellvalueCount = i+1;
				Row row13 = sheet.createRow((short) ++i);
				cell = row13.createCell((short) 1);
				cell.setCellStyle(calibri10BldStyl);
				cell.setCellValue("Nett Due To Owners ");

				List<Map<String, Object>> rows3 = null;

//				if ("".equalsIgnoreCase(checkNullString(split)) || checkNullString(split).isEmpty()) {
//				rows3 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetTotal, new Object[] { stmtCode ,stmtCode,stmtCode,stmtCode,stmtCode});
//				} else {
					rows3 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetTotalWithSplit_new, new Object[] {  objValue.getCharterHireCode(),splitCharterNo   });
//				}

				double total = 0.0;

				for (Map<String, Object> values : rows3) {

					if (rowNum  != null  && rowNum.equals("1")) {
						total = CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("total"))),2);// +foTotal+goTotal;
					} else {
						total = CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("total"))),2);// +others;
					}

					cell = row13.createCell((short) 6);
					cell.setCellValue(  (CommonUtil.round(total,2)));
					cell.setCellStyle(calibri11Boldbgclrstyl);

				}

				++i;
				Row rowbnk = sheet.createRow((short) ++i);
				cell = rowbnk.createCell((short) 1);
				cell.setCellValue("Owners Banking Details:");
				cell.setCellStyle(calibri10baseStyl);
				
				Integer Bankcount = i+1;
				
				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetbankDet, new Object[] { stmtCode });
				for (Map<String, Object> values : rows5) {

//					Row row16 = sheet.createRow((short) ++i);
//					cell = row16.createCell((short) 0);
//					cell.setCellValue("Bank Details :");
//					cell.setCellStyle(style6);
					sheet.addMergedRegion(new CellRangeAddress(i, (short) i, 0, (short) 6));

//					cell = row16.createCell((short) 1);
					
					String Bank_details = "";
					Bank_details = values.get("OWNR_BANK_DETAILS").toString().replaceAll("\\s\\s\\s+", ",").trim();
					System.out.println(Bank_details);

					StringBuilder sb = new StringBuilder();
					if (Bank_details.contains(",")) {
						// StringTokenizer stringTokenizer = new
						// StringTokenizer(Bank_details, ",");
						String[] bankDt = Bank_details.split("\\n");

						for (String dt : bankDt) {
							Row row17 = sheet.createRow((short) ++i);

							cell = row17.createCell((short) 1);
							cell.setCellValue(dt + " ,");
							cell.setCellStyle(calibri10baseStyl);

//							cell = row17.createCell((short) 1);
//							cell.setCellValue("");
//							cell.setCellStyle(style6);
							// row17.setHeight((short) 1000);
//							sheet.addMergedRegion(new CellRangeAddress(i, (short) i, 1, (short) 6));
						}
					} else {
						Row row17 = sheet.createRow((short) ++i);

						cell = row17.createCell((short) 0);
						cell.setCellValue("");
						cell.setCellStyle(calibri10baseStyl);

						cell = row17.createCell((short) 1);
						cell.setCellValue(Bank_details);
						cell.setCellStyle(calibri10baseStyl);
						row17.setHeight((short) 1000);
						sheet.addMergedRegion(new CellRangeAddress(i, (short) i, 1, (short) 6));
					}
				}

				/////outer border///
				CellRangeAddress region = new CellRangeAddress(0, Bankcount+9, 0, 7);
				RegionUtil.setBorderBottom(2, region, sheet, wb);
				RegionUtil.setBorderTop(2, region, sheet, wb);
				RegionUtil.setBorderLeft(2, region, sheet, wb);
				RegionUtil.setBorderRight(2, region, sheet, wb);
				
				CellRangeAddress region1 = new CellRangeAddress(Bankcount, Bankcount+7, 1, 6);
				RegionUtil.setBorderBottom(1, region1, sheet, wb);
				RegionUtil.setBorderTop(1, region1, sheet, wb);
				RegionUtil.setBorderLeft(1, region1, sheet, wb);
				RegionUtil.setBorderRight(1, region1, sheet, wb);
				
				CellRangeAddress amtreg1 = new CellRangeAddress(9, 9, 6, 6);
				CellRangeAddress amtreg = new CellRangeAddress(10, tmpfinalrowcount, 6, 6);
				CellRangeAddress amtregtot = new CellRangeAddress(totalcellvalueCount, totalcellvalueCount, 6, 6);
				RegionUtil.setBorderBottom(1, amtreg, sheet, wb);
				RegionUtil.setBorderTop(1, amtreg, sheet, wb);
				RegionUtil.setBorderLeft(1, amtreg, sheet, wb);
				RegionUtil.setBorderRight(1, amtreg, sheet, wb);
				
				RegionUtil.setBorderBottom(1, amtreg1, sheet, wb);
				RegionUtil.setBorderTop(1, amtreg1, sheet, wb);
				RegionUtil.setBorderLeft(1, amtreg1, sheet, wb);
				RegionUtil.setBorderRight(1, amtreg1, sheet, wb);
				
				RegionUtil.setBorderBottom(1, amtregtot, sheet, wb);
				RegionUtil.setBorderTop(1, amtregtot, sheet, wb);
				RegionUtil.setBorderLeft(1, amtregtot, sheet, wb);
				RegionUtil.setBorderRight(1, amtregtot, sheet, wb);
				
				sheet.addMergedRegion(new CellRangeAddress(0, (short) 0, 1, (short) 6));
				sheet.addMergedRegion(new CellRangeAddress(1, (short) 1, 3,  (short) 6));
				sheet.addMergedRegion(new CellRangeAddress(4, (short) 4, 1, (short) 7));
				sheet.addMergedRegion(new CellRangeAddress(5, (short) 5, 1, (short) 7));
				sheet.addMergedRegion(new CellRangeAddress(6, (short) 6, 1, (short) 6));
//				sheet.addMergedRegion(new CellRangeAddress(6, (short) 6, 1, (short) 6));
				
				sheet.setMargin(Sheet.TopMargin, 1.52 /* inches */ );
				sheet.setMargin(Sheet.HeaderMargin, 0.51 /* inches */ );
				sheet.setMargin(Sheet.LeftMargin, 1.10 /* inches */ );
				sheet.setMargin(Sheet.RightMargin, 0.51 /* inches */ );
				sheet.setMargin(Sheet.BottomMargin, 0.28 /* inches */ );
				sheet.setMargin(Sheet.FooterMargin, 0.28 /* inches */ );
				
				sheet.setFitToPage(true);
				PrintSetup ps = sheet.getPrintSetup();
				ps.setFitHeight((short)0);
				ps.setFitWidth((short)1);
				Header header = sheet.getHeader();
				header.setCenter(HSSFHeader.font("Calibri", "Bold") +
	                    HSSFHeader.fontSize((short) 16) + "Marsa Liner Shipping LLC \n P.O. Box 23174, Business Bay, Dubai UAE");
				
				sheet.getPrintSetup().setPaperSize(XSSFPrintSetup.A4_PAPERSIZE);
				/*
				 * for (int colIndex = 0; colIndex < 100; colIndex++) {
				 * sheet.autoSizeColumn(colIndex); }
				 */
				for (int colIndex = 0; colIndex < 100; colIndex++) {
					if(colIndex!=1){
						sheet.autoSizeColumn(colIndex);						
					}
				}
				fileName = writeExcel(wb, path, slNo);
			}
		}catch(Exception e){
		e.printStackTrace();
	}
		return fileName;
	}

	private static String  writeExcelCharterSoa (XSSFWorkbook myWorkBook, String filePath ) {

		Random r = new Random();
		String num = String.valueOf(r.nextInt()).substring(1, 3);
		
		String l_str_file_out = filePath+File.separator + "ChaterHire-SOA" + num + ".xlsx";
		// String l_str_file_out = "D:\\GeneratedExcelfiles\\MISreports" + "/ChaterHire-SOA" + num + ".xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
return  "ChaterHire-SOA" + num + ".xlsx";
	}
	private static String  writeExcel(XSSFWorkbook myWorkBook, String filePath,String slNo ) {
		//String l_str_file_out = filePath + "/ChaterHire" + number + ".xlsx";

		Random r = new Random();
		String num = String.valueOf(r.nextInt()).substring(1, 3);
		
		 String l_str_file_out = filePath+File.separator +"ChaterHire" + slNo + ".xlsx";
		 // String l_str_file_out = "E:\\GeneratedExcelfiles\\MISreports" + "/ChaterHire" + slNo + ".xlsx";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
return  "ChaterHire" + slNo + ".xlsx";
	}
	
	@Override
	public boolean sendMailCharter(VACharterHireStmtBean objVACharterHireStmtBean,String path) throws Exception {
		boolean isSuccess = false;
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		UserDetail userDetail = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			BunkerRateEmployeeBean objEmployeeBean = new BunkerRateEmployeeBean();

			objEmployeeBean = jdbcTemplate.queryForObject(BunkerRateQueryUtil.GET_EMPLOYEE_DETAILS_FOR_MAIL, new Object[] { userDetail.getUserId() },
					new BeanPropertyRowMapper<>(BunkerRateEmployeeBean.class));
			
			String vesselCompanyCode   = jdbcTemplate.queryForObject(VesselApprovalQueryUtil.sgetvesselCompanyCode, new Object[] { objVACharterHireStmtBean.getVesselcode().toUpperCase() }, String.class);

			Email email = new Email();
			String fromEmailId = objEmployeeBean.getEmployeeEmailId();
			
			if("".equalsIgnoreCase(checkNullString(vesselCompanyCode))){
				vesselCompanyCode="C0001";
			}
			 String toMailIds="";
			 if("C0001".equalsIgnoreCase(vesselCompanyCode)){
				 	toMailIds= "appsupport@marsaocean.com";
				}else if("C0003".equalsIgnoreCase(vesselCompanyCode)){
					toMailIds= "appsupport@marsaocean.com";
				}
			 String[] toMailAddress =getMailIdSeparate(toMailIds);
				//String[] toMailAddress = getMailIdSeparate(toMailIds);
				email.setFromEmailAddress(fromEmailId);
				System.out.println("fromEmailId :" + fromEmailId);
				email.setToEmailAddress(toMailAddress);
				String toCCMailIds = "appsupport@marsaocean.com";
			//	 String toCCMailIds ="appsupport@marsaocean.com";
				String[] ccEmailAddress = getMailIdSeparate(toCCMailIds);
				 email.setCcEmailAddress(ccEmailAddress);
			
//			 Date date = new Date();
//			    SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yy");
//			    String strDate = sdf.format(date);
//			    System.out.println("formatted date in mm/dd/yy : " + strDate);
//			    sdf = new SimpleDateFormat("dd/MM/yyyy");
//			    strDate = sdf.format(date);
//			    System.out.println("formatted date in dd/MM/yyyy : " + strDate);
			 
			 String datequery = "select to_char(charter_From_Period,'dd/mm/yyyy') as datee from charterhire_statement where charterStmtCode::int= "+objVACharterHireStmtBean.getCharterHireStmtCode();
			 List<Map<String, Object>> ro = jdbcTemplate.queryForList(datequery);
				String date ="";
				
				for (Map<String, Object> values : ro) {
					date=values.get("datee").toString();
				}
				
				 String datequery1 = "select to_char(charter_To_Period,'dd/mm/yyyy') as dateeTo from charterhire_statement where charterStmtCode::int= "+objVACharterHireStmtBean.getCharterHireStmtCode();
				 List<Map<String, Object>> ro1 = jdbcTemplate.queryForList(datequery1);
					String dateTo ="";
					
					for (Map<String, Object> values1 : ro1) {
						dateTo=values1.get("dateeTo").toString();
					}
				
				String split = jdbcTemplate.queryForObject(VesselApprovalQueryUtil.sCheckSplit, new Object[] { objVACharterHireStmtBean.getCharterHireStmtCode() }, String.class);
				String total ="";
				Double totalAmount=0.00;
			    
			    List<Map<String, Object>> rows3 = null;

//				if ("".equalsIgnoreCase(checkNullString(split)) || checkNullString(split).isEmpty()) {
//					rows3 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetTotal, new Object[] { objVACharterHireStmtBean.getCharterHireStmtCode() });
//				} else {
//					rows3 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetTotalWithSplit, new Object[] { split });
//				} 
				rows3 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetTotalWithSplit_new, new Object[] {  objVACharterHireStmtBean.getCharterHireCode(),objVACharterHireStmtBean.getSrno()+"" });
			
				for (Map<String, Object> values : rows3) {
					  total =  df.format(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("total"))));
					   totalAmount=VesselApprovalQueryUtil.convertStringToDouble(String.valueOf(values.get("total")));
				}

				String row =objVACharterHireStmtBean.getSrno();
				List<VACharterHireStmtBean> alVACharterHireStmtBean = new ArrayList<>();
				alVACharterHireStmtBean = jdbcTemplate.query(VesselApprovalQueryUtil.GET_CHARTER_HIRE_Stmt_Report,
						new Object[] { objVACharterHireStmtBean.getCharterHireStmtCode() }, new BeanPropertyRowMapper<>(VACharterHireStmtBean.class));
		

			StringBuffer sb = new StringBuffer();
			 

			Random r = new Random();
			String number = String.valueOf(r.nextInt()).substring(1, 3);
			objVACharterHireStmtBean.setNumber(number);
			
			for (VACharterHireStmtBean objValue : alVACharterHireStmtBean) {
			sb.append("<html><body>");
			sb.append("<div>Dear " + " Accounts Team" + ",</div><br><br>");

			sb.append("<div style=\"width:100%\">" 
					+ " Please find attached Charter Hire Statement for the below mentioned vessel. Kindly process for payment & confirm. " + "</b> </div><br>");

			sb.append("<table align='center' border='0' style=\"width:100%;border: 1px solid #000;\">");
			sb.append("<thead style=\"border: 1px solid #000;background:#19a9d5;color: #fff;font-size: 12px;\">" + "<tr>"

			+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Vessel</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Due Date</th>"
					+ "<th style=\"padding: 10px; background-color: #19a9d5;\">Amount</th></tr></thead>");

			sb.append("<tbody style=\"background: #efeded;\">");
			String trTag = "";

			String sTrHtml = "<tr>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + objValue.getVessel() + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">"
					+ date + "</td>";
			sTrHtml += "<td style=\"padding: 6px;font-size: 14px;text-align: left;color: #000;\">" + total
					+ "</td>";
			sTrHtml += "</tr> ";

			trTag = trTag + sTrHtml;
			sb.append(trTag);

			sb.append("</tbody>");
			sb.append("</table>");
			sb.append("</body>");

			sb.append("</table></body></html>");

			sb.append("<p style=\"width:100%;padding:20px 0 0 0;font-size: 10.0pt;color:#000;\">Best Regards,</p>");
			
			if(userDetail.getUserId().matches("E006") || userDetail.getUserId().equals("M001")){
				sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName())
				+ "<br>" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "</p>");
				
				sb.append("<p style=\"wdth:50%;padding:15px 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
				+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "</p>");
				
				sb.append("<p style=\"wdth:50%;padding:0 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\"> BUILDING NO.4, THIRD FLOOR, BAY SQUARE, BUSINESS BAY, DUBAI - UAE</p>");
				sb.append("<p style=\"wdth:50%;padding:5px 0 0 0;color:#000;\">" 
						    + "DID   : +9714 2105222"
						+ "<br>T     : +9714 2105105 "
						+ "<br>F     : +9714 2105106 "
						+ "<br>M     : +97150 5528454  "
						+ "<br>Email :"+userDetail.getEmail()+"  </p>");
			}else if(userDetail.getUserId().matches("E671")){
				sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName())
				+ "<br> </p>");
				
				sb.append("<p style=\"wdth:50%;padding:15px 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
				+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "</p>");
				
				sb.append("<p style=\"wdth:50%;padding:0 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\"> BUILDING NO.4, THIRD FLOOR, BAY SQUARE, BUSINESS BAY, DUBAI - UAE</p>");
				sb.append("<p style=\"wdth:50%;padding:5px 0 0 0;color:#000;\">" 
//						    + "DID   : +9714 2105222"
//						+ "<br>T     : +9714 3663838,EXT:202 "
//						+ "<br>F     : +9714 4522249 "
//						+ "<br>M     : +97150 5593115  "
//						+ "<br>Email :"+userDetail.getEmail()+" "
								+ " </p>");
			} else{
				sb.append("<p style=\"wdth:50%;padding:10px 0 0 0;color:#000;\">" + CommonUtil.returnEmptyForNull(objEmployeeBean.getEmployeeName())
				+ "<br>" + CommonUtil.returnEmptyForNull(objEmployeeBean.getDesignationName()) + "</p>");
				
				sb.append("<p style=\"wdth:50%;padding:15px 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
				+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyName()) + "</p>");
				
				sb.append("<p style=\"wdth:50%;padding:0 0 0 0;font-size: 10.0pt;font-weight:bold;color:#000;\">"
						+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyAddress()) + "</p>");
				sb.append("<p style=\"wdth:50%;padding:5px 0 0 0;color:#000;\">" + "T: "
						+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyPhone()) + "<br>F: "
						+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyFax()) + "<br>Email: "
						+ CommonUtil.returnEmptyForNull(objEmployeeBean.getCompanyEmailId()) + "</p>");
			}

			email.setBodyHtml(sb.toString());
			email.setSubject(CommonUtil.returnEmptyForNull(objValue.getVessel()) +" - " +objVACharterHireStmtBean.getSrno()+ " -  Charter Hire Approval  ");


				String fileName = createCharterHireReport(alVACharterHireStmtBean, path,row, objVACharterHireStmtBean.getCharterHireStmtCode(),objVACharterHireStmtBean.getSrno() );
				System.out.println("ResultSet" + alVACharterHireStmtBean.size());
				//String fullpath ="E:\\GeneratedExcelfiles\\MISreports" +File.separator +"ChaterHire14.xlsx";
				String fullpath = path + File.separator + fileName ;
				List<String> multipleFiles = new ArrayList<>();
				multipleFiles.add(fullpath);
				multipleFiles.addAll( jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_ATTACHED_FILES_CHARTER,String.class,objVACharterHireStmtBean.getCharterHireCode(),objVACharterHireStmtBean.getSrno()+"") );
//				MailUtility.sendMail(email, fullpath);
				email.setBodyText(sb.toString());
				MailUtility.sendMailMultipleAttachments(email, multipleFiles);
				isSuccess = true;
				if(isSuccess){
					isSuccess = addPurchaseInvoiceDraftPINCA(alVACharterHireStmtBean,objVACharterHireStmtBean,date,dateTo,totalAmount,objVACharterHireStmtBean.getCharterHireStmtCode(),objVACharterHireStmtBean.getSrno(),objVACharterHireStmtBean.getVesselcode(),vesselCompanyCode,objValue.getVessel());
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error in Get approveMailToBilling", e);
		}
		return isSuccess;
	}
	private boolean addPurchaseInvoiceDraftPINCA(List<VACharterHireStmtBean> alVACharterHireStmtBean, VACharterHireStmtBean objVACharterHireStmtBean,String date,String dateTo,Double totalAmount,String stmtCode,String slNo,String vesselcode,String vesselCompanyCode,String vslName) throws CustomException {
		// TODO Auto-generated method stub
		
		PurchaseInvoiceResultBean objResultBean = new PurchaseInvoiceResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		String userId = userDetails.getUserId();
       try{
    	   System.out.println("Ch code" +objVACharterHireStmtBean.getCharterHireCode());
    	   System.out.println("Ch Name" +objVACharterHireStmtBean.getChartererName());
    	   System.out.println("Statment code" +objVACharterHireStmtBean.getCharterHireStmtCode());
    	   System.out.println("Vessel Name" +objVACharterHireStmtBean.getVesselName());
    	   System.out.println("Amount" +totalAmount);
    	   
    		System.out.println("Query===>select count (*) from purchase_invoice_hdr_tempCHA where charter_hirecode=? and charter_name = ? and vessel_name =? and days=? and TC_AMOUNT=?") ;


    	     Integer count= jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_COUNT,new Object[] {objVACharterHireStmtBean.getCharterHireCode(),objVACharterHireStmtBean.getChartererName(),objVACharterHireStmtBean.getVesselName(),totalAmount,objVACharterHireStmtBean.getCharterHireStmtCode()},Integer.class);
    	 
    	   if(count==0) {
			
    	  
			PurchaseInvoiceListBean objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
			String purchaseDraftNo  =jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_DRAFT_NUMBER_CA_DRAFT_PIN, String.class);
			
			String sRefNo = getRefernceNo(vesselCompanyCode, purchaseDraftNo);
		    objPurchaseInvoiceListBean.setRefNo(sRefNo);
			objPurchaseInvoiceListBean.setPurchaseDraftNo(purchaseDraftNo);
			objPurchaseInvoiceListBean.setDueDate(date);
			objPurchaseInvoiceListBean.setSupplier(null);
			objPurchaseInvoiceListBean.setCurrency("USD");
			objPurchaseInvoiceListBean.setExchangeRate(1);
			objPurchaseInvoiceListBean.setTcAmount(totalAmount);
			objPurchaseInvoiceListBean.setBcAmount(totalAmount);
			objPurchaseInvoiceListBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objPurchaseInvoiceListBean.setSubGrpCode(AccountsConstants.TRADE_CREDITORS_SG);	
			objPurchaseInvoiceListBean.setDescription(slNo+"-CHIRE:"+vslName+"-"+date+"-"+dateTo+"@"+alVACharterHireStmtBean.indexOf(objVACharterHireStmtBean.getCharterAmt()));
			objPurchaseInvoiceListBean.setCompany(vesselCompanyCode);
			objPurchaseInvoiceListBean.setPartyInvoiceNo(vesselcode+"/CH-"+slNo);
			objPurchaseInvoiceListBean.setPartyInvoiceDate(date);
			int iTemp=0;
			
			
			
	    		 iTemp = jdbcTemplate.update(
				PurchaseInvoiceQueryUtil.sAddPurchaseInvoice_draft_CA_PIN,
				new Object[] { purchaseDraftNo,null,
						objPurchaseInvoiceListBean.getSupplier(), objPurchaseInvoiceListBean.getDueDate(),
						objPurchaseInvoiceListBean.getCurrency(), objPurchaseInvoiceListBean.getExchangeRate(), userId,
						objPurchaseInvoiceListBean.getPartyInvoiceNo(),objPurchaseInvoiceListBean.getPartyInvoiceDate(),
						objPurchaseInvoiceListBean.getBcAmount(), objPurchaseInvoiceListBean.getTcAmount(),
						objPurchaseInvoiceListBean.getCompany(), objPurchaseInvoiceListBean.getDescription(),
						AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, sRefNo, "D",objVACharterHireStmtBean.getCharterHireCode(),objVACharterHireStmtBean.getChartererName(),objVACharterHireStmtBean.getCharterHireStmtCode(),objVACharterHireStmtBean.getVesselName(),objVACharterHireStmtBean.getDays(),objVACharterHireStmtBean.getCharterAmt()});
	    	  
				
		     if (iTemp > 0) {
					savePurchaseInvoiceDetailPINCA(objPurchaseInvoiceListBean,userId,alVACharterHireStmtBean,objVACharterHireStmtBean,stmtCode,slNo,vesselcode,vesselCompanyCode,vslName,date,dateTo);

				}
	    	   }
	    	  
	    	   
			} catch (Exception e) {
				System.out.println(e);
			//	//LOGGER.error("Error in Add Account Head Master", e);
				throw new CustomException("Error in Add Danaos PIN");
			}

			return true;

		}

	public boolean savePurchaseInvoiceDetailPINCA(PurchaseInvoiceListBean objPurchaseInvoiceListBean, String userId,List<VACharterHireStmtBean> alVACharterHireStmtBean,VACharterHireStmtBean objVACharterHireStmtBean,String stmtCode,String slNo,String vesselcode,String vesselCompanyCode,String vslName,String date,String dateTo) {

		// code added for inter-company transaction
		int iCounter = 0;
		String acctHead = "";
		boolean isSuccess = false;
		try {
//			List<PurchaseInvoiceDetailBean> alDetailList = objPurchaseInvoiceListBean.getPurchaseInvoiceDetail();
//			try{
//			for (PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean : alDetailList) {
//				if(!objPurchaseInvoiceDetailBean.getAccountHeadCode().equals("")){
//					objPurchaseInvoiceDetailBean.setSubGrpCode(objPurchaseInvoiceDetailBean.getAccountHeadCode().substring(0, 4)); 
//					acctHead = objPurchaseInvoiceDetailBean.getSubGrpCode();
//				}
//				if (objPurchaseInvoiceDetailBean.getShortDetail() == null || objPurchaseInvoiceDetailBean.getShortDetail().equalsIgnoreCase("")) {
//					objPurchaseInvoiceDetailBean.setShortDetail("TEST");
//				}
//
		//	VACharterHireStmtBean resulttset= getCHReportDtl(alVACharterHireStmtBean,stmtCode,slNo);	
			for (VACharterHireStmtBean objPurchaseInvoiceDetailBean1 : alVACharterHireStmtBean) {
				
			
	        PurchaseInvoiceDetailBean  objPurchaseInvoiceDetailBean = new PurchaseInvoiceDetailBean();
			objPurchaseInvoiceDetailBean.setFromDate(objPurchaseInvoiceDetailBean1.getCharter_From_Period());
			objPurchaseInvoiceDetailBean.setToDate(objPurchaseInvoiceDetailBean1.getCharter_To_Period());
			objPurchaseInvoiceDetailBean.setExchangeRate(1);
			objPurchaseInvoiceDetailBean.setCurrency("USD");
			objPurchaseInvoiceDetailBean.setCompanyCode(vesselCompanyCode);
			objPurchaseInvoiceDetailBean.setShortDetail(slNo+"-CHIRE:"+vslName+"-"+date+"-"+dateTo+"@"+objPurchaseInvoiceDetailBean1.getCharterAmt());

			//objPurchaseInvoiceDetailBean.setShortDetail(vesselcode+"/CH-"+slNo+" "+objPurchaseInvoiceDetailBean1.getDays()+"D * USD"+objPurchaseInvoiceDetailBean1.getCharterAmt());
			objPurchaseInvoiceDetailBean.setVesselCode(vesselcode);
				objPurchaseInvoiceDetailBean.setSiNo(1);
				objPurchaseInvoiceDetailBean.setAccountHeadCode("10070004");
				objPurchaseInvoiceDetailBean.setSubGrpCode("1007");
				objPurchaseInvoiceDetailBean.setSubAccountCode(null);
				objPurchaseInvoiceDetailBean.setCompanyCode(vesselCompanyCode);
				objPurchaseInvoiceDetailBean.setTcAmount(objPurchaseInvoiceDetailBean1.getCharter_Amount());
				objPurchaseInvoiceDetailBean.setBcAmount(objPurchaseInvoiceDetailBean1.getCharter_Amount());
				isSuccess =  savePurchaseInvoiceDetailSeparteCHA(objPurchaseInvoiceDetailBean,userId,objPurchaseInvoiceListBean.getPurchaseDraftNo()); 
				
		
				objPurchaseInvoiceDetailBean.setSiNo(2);
				objPurchaseInvoiceDetailBean.setAccountHeadCode("50110006");
				objPurchaseInvoiceDetailBean.setSubGrpCode("5011");
				objPurchaseInvoiceDetailBean.setSubAccountCode(null);
				objPurchaseInvoiceDetailBean.setCompanyCode(vesselCompanyCode);

				objPurchaseInvoiceDetailBean.setTcAmount(objPurchaseInvoiceListBean.getBcAmount()-(objPurchaseInvoiceDetailBean1.getCharter_Amount()-objPurchaseInvoiceDetailBean1.getAdd_comm()));
				objPurchaseInvoiceDetailBean.setBcAmount(objPurchaseInvoiceListBean.getBcAmount()-(objPurchaseInvoiceDetailBean1.getCharter_Amount()-objPurchaseInvoiceDetailBean1.getAdd_comm()));
				isSuccess =  savePurchaseInvoiceDetailSeparteCHA(objPurchaseInvoiceDetailBean,userId,objPurchaseInvoiceListBean.getPurchaseDraftNo()); 

			
				objPurchaseInvoiceDetailBean.setSiNo(3);

				objPurchaseInvoiceDetailBean.setAccountHeadCode("40040002");
				objPurchaseInvoiceDetailBean.setSubGrpCode("4004");
				objPurchaseInvoiceDetailBean.setSubAccountCode(null);
				objPurchaseInvoiceDetailBean.setCompanyCode(vesselCompanyCode);

				objPurchaseInvoiceDetailBean.setTcAmount(-objPurchaseInvoiceDetailBean1.getAdd_comm());
				objPurchaseInvoiceDetailBean.setBcAmount(-objPurchaseInvoiceDetailBean1.getAdd_comm());
				
				isSuccess =  savePurchaseInvoiceDetailSeparteCHA(objPurchaseInvoiceDetailBean,userId,objPurchaseInvoiceListBean.getPurchaseDraftNo()); 

				
			}
                       System.out.println(objPurchaseInvoiceListBean.getPurchaseDraftNo());
                       
				
				
//			if(iPinDtl>0){
//					isSuccess = true; 
					
//					UserLog userLog = userlogDao.userLogForInsert(objPurchaseInvoiceDetailBean, objPurchaseInvoiceListBean.getPurchaseDraftNo(), userId);
//					auditLogDao.auditLogForInsert(objPurchaseInvoiceDetailBean, userLog, null);
//				}
					 					 
				iCounter++;
		
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in ", e);
		}
		return isSuccess;
	}
	
	@Override
	public String CharterHireSOAReport(String charterCode, String path) {
      String fileName="";

       try{
 		

			XSSFWorkbook wb = new XSSFWorkbook();
			Sheet sheet = wb.createSheet("Charter Hire statement");
			
			
			
//			XSSFColor color_red = getXSSFColor("FF0000");
			XSSFColor color_blue = getXSSFColor("336699");
			XSSFColor color_black = getXSSFColor("000000");

			sheet.setZoom(4, 5);
			sheet.setDisplayGridlines(false);

			Font calibri9 = wb.createFont();
			calibri9 = wb.createFont();
			calibri9.setColor(IndexedColors.BLACK.getIndex());
			calibri9.setFontName("Calibri");
			calibri9.setFontHeightInPoints((short) 9);
			
			Font calibri10 = wb.createFont();
			calibri10 = wb.createFont();
			calibri10.setColor(IndexedColors.BLACK.getIndex());
			calibri10.setFontName("Calibri");
			calibri10.setFontHeightInPoints((short) 10);
			
			Font calibri10Bold = wb.createFont();
			calibri10Bold = wb.createFont();
			calibri10Bold.setColor(IndexedColors.BLACK.getIndex());
			calibri10Bold.setFontName("Calibri");
			calibri10Bold.setFontHeightInPoints((short) 10);
			calibri10Bold.setBoldweight(Font.BOLDWEIGHT_BOLD);
			
			Font calibri10BoldUdl = wb.createFont();
			calibri10BoldUdl = wb.createFont();
			calibri10BoldUdl.setColor(IndexedColors.BLACK.getIndex());
			calibri10BoldUdl.setFontName("Calibri");
			calibri10BoldUdl.setFontHeightInPoints((short) 10);
			calibri10BoldUdl.setBoldweight(Font.BOLDWEIGHT_BOLD);
			calibri10BoldUdl.setUnderline(XSSFFont.U_SINGLE);
			
			Font calibri11 = wb.createFont();
			calibri11 = wb.createFont();
			calibri11.setColor(IndexedColors.BLACK.getIndex());
			calibri11.setFontName("Calibri");
			calibri11.setFontHeightInPoints((short) 11);
			
			Font calibri11Bold = wb.createFont();
			calibri11Bold = wb.createFont();
			calibri11Bold.setColor(IndexedColors.BLACK.getIndex());
			calibri11Bold.setFontName("Calibri");
			calibri11Bold.setFontHeightInPoints((short) 11);
			calibri11Bold.setBoldweight(Font.BOLDWEIGHT_BOLD);
			
			Font calibri11ItalicUdl = wb.createFont();
			calibri11ItalicUdl = wb.createFont();
			calibri11ItalicUdl.setColor(IndexedColors.BLACK.getIndex());
			calibri11ItalicUdl.setFontName("Calibri");
			calibri11ItalicUdl.setFontHeightInPoints((short) 11);
			calibri11ItalicUdl.setItalic(true);
			calibri11ItalicUdl.setUnderline(XSSFFont.U_SINGLE);
			
			Font calibri12Bold = wb.createFont();
			calibri12Bold = wb.createFont();
			calibri12Bold.setColor(IndexedColors.BLACK.getIndex());
			calibri12Bold.setFontName("Calibri");
			calibri12Bold.setFontHeightInPoints((short) 12);
			calibri12Bold.setBoldweight(Font.BOLDWEIGHT_BOLD);
			
			XSSFCellStyle calibri9baseStyl = wb.createCellStyle();
			calibri9baseStyl.setFont(calibri9);
			
			XSSFCellStyle calibri9leftalignStyl = wb.createCellStyle();
			calibri9leftalignStyl.setFont(calibri9);
			calibri9leftalignStyl.setAlignment(CellStyle.ALIGN_LEFT);
			
			XSSFCellStyle calibri10baseStyl = wb.createCellStyle();
			calibri10baseStyl.setFont(calibri10);
			
			XSSFCellStyle calibri10leftalignStyl = wb.createCellStyle();
			calibri10leftalignStyl.setFont(calibri10);
			calibri10leftalignStyl.setAlignment(CellStyle.ALIGN_LEFT);
			
			XSSFCellStyle calibri10btmbrdrStyl = wb.createCellStyle();
			calibri10btmbrdrStyl.setFont(calibri10);
			calibri10btmbrdrStyl.setBorderBottom(HSSFCellStyle.BORDER_THICK);
			calibri10btmbrdrStyl.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			
			XSSFCellStyle calibri10BldUndlStyl = wb.createCellStyle();
			calibri10BldUndlStyl.setFont(calibri10BoldUdl);
			
			XSSFCellStyle calibri10BldStyl = wb.createCellStyle();
			calibri10BldStyl.setFont(calibri10Bold);
			
			XSSFCellStyle calibri10centrStyl = wb.createCellStyle();
			calibri10centrStyl.setFont(calibri10);
			calibri10centrStyl.setAlignment(CellStyle.ALIGN_CENTER);
			
			XSSFCellStyle calibri11basecenterStyl = wb.createCellStyle();
			calibri11basecenterStyl.setFont(calibri11);
			calibri11basecenterStyl.setAlignment(CellStyle.ALIGN_CENTER);
			
			XSSFCellStyle calibri11baserightStyl = wb.createCellStyle();
			calibri11baserightStyl.setFont(calibri11);
			calibri11baserightStyl.setAlignment(CellStyle.ALIGN_RIGHT);
			
			XSSFCellStyle calibri11itlicUdlStyl = wb.createCellStyle();
			calibri11itlicUdlStyl.setFont(calibri11ItalicUdl);
			calibri11itlicUdlStyl.setAlignment(CellStyle.ALIGN_CENTER);

			
			XSSFCellStyle calibri11Boldstyl = wb.createCellStyle();
			calibri11Boldstyl.setFont(calibri11Bold);
			
			XSSFCellStyle calibri11Boldbgclrstyl = wb.createCellStyle();
			calibri11Boldbgclrstyl.setFont(calibri11Bold);
			calibri11Boldbgclrstyl.setFillForegroundColor(IndexedColors.GREY_50_PERCENT.getIndex());
			calibri11Boldbgclrstyl.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			calibri11Boldbgclrstyl.setAlignment(CellStyle.ALIGN_RIGHT);
			
			XSSFCellStyle calibri11Boldbgclr25styl = wb.createCellStyle();
			calibri11Boldbgclr25styl.setFont(calibri11Bold);
			calibri11Boldbgclr25styl.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
			calibri11Boldbgclr25styl.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			calibri11Boldbgclr25styl.setAlignment(CellStyle.ALIGN_RIGHT);
			
			XSSFCellStyle calibri11Boldbgclrcntrstyl = wb.createCellStyle();
			calibri11Boldbgclrcntrstyl.setFont(calibri11Bold);
			calibri11Boldbgclrcntrstyl.setFillForegroundColor(IndexedColors.GREY_50_PERCENT.getIndex());
			calibri11Boldbgclrcntrstyl.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			calibri11Boldbgclrcntrstyl.setAlignment(CellStyle.ALIGN_CENTER);
			
			XSSFCellStyle calibri12BoldStyl = wb.createCellStyle();
			calibri12BoldStyl.setFont(calibri12Bold);
			calibri12BoldStyl.setAlignment(CellStyle.ALIGN_CENTER);
			
			Row row = sheet.createRow((short) 0);

			int rowCount = 0;
			int srno = 1;

				String ownVessels[] = { "SIMA PERFECT", "SIMA PRESTIGE", "SIMA PRIDE", "CAPT. KATTELMANN", "SIMA SADAF", "SIMA SAPPHIRE", "SIMA SAHBA", "SIMA GENESIS",
						"SIMA GISELLE", "RUBY" };
				String Address1 = "";
				String Address2 = "";
				String Address3 = "";
				String billto = "";
				String vesselName = jdbcTemplate.queryForObject(CharterHireMasterQueryUtil.getVesselName, new Object[] { charterCode }, String.class);

				if (Arrays.asList(ownVessels).contains(vesselName.toUpperCase())) {

					Address2 = " 79 Anson Road #10-05 Singapore 079906, Contact no.: (65) 6223 3859 ";
					Address3 = " Correspondence Address: P.O. Box 23743, Dubai, U.A.E. Tel: 397 6222 Fax 397 6600 ";

					if ("SIMA PERFECT".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Perfect Navigation Pte.ltd ";
						billto = " Cosco ";
					} else if ("SIMA PRESTIGE".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Prime Navigation Pte.ltd ";
						billto = "  ";
					} else if ("SIMA PRIDE".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Pride Navigation Pte.ltd ";
						billto = " Marsa Liner Shipping LLC ";
					} else if ("CAPT. KATTELMANN".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Sapphire Navigation Pte.ltd ";
						billto = " Adnatco ";
					} else if ("SIMA SADAF".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Greatlakes Navigation Pte.ltd ";
						billto = " MOL  ";
					} else if ("SIMA SAPPHIRE".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Sapphire Navigation Pte.ltd ";
						billto = "  ";
					} else if ("SIMA SAHBA".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Greatlakes Navigation Pte.ltd ";
						billto = " Adnatco ";
					} else if ("SIMA GENESIS".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Genesis Navigation Pte.ltd ";
						billto = " Marsa Shipping pte. Ltd ";
					} else if ("SIMA GISELLE".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Giselle Navigation Pte.ltd ";
						billto = " Marsa Shipping pte. Ltd ";
					} else if ("RUBY".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Marsa Shipping pte. Ltd ";
						billto = " Marsa Liner Shipping LLC ";
					}

				} else {
					Address1 = " Marsa Liner Shipping LLC ";
					Address2 = " P.O. Box 5216,  Panama City, Panama. ";
					Address3 = " Correspondence Address:  P.O. Box 23743, Dubai, U.A.E.  Tel: +971 4 366 3838  Fax: +971 4 452 2249 ";
				}

//				row = sheet.createRow((short) ++rowCount);
				Cell  cell = row.createCell((short) 1);
				cell.setCellValue("");
//				cell.setCellStyle(style6);

				cell = row.createCell((short) 10);
				cell.setCellValue("Date : ");
				cell.setCellStyle(calibri10leftalignStyl);

				row = sheet.createRow((short) ++rowCount);
				cell = row.createCell((short) 1);
				cell.setCellValue("");
				cell.setCellStyle(calibri10leftalignStyl);

				cell = row.createCell((short) 1);
				cell.setCellValue("");
				cell.setCellStyle(calibri10leftalignStyl);

				row = sheet.createRow((short) ++rowCount);
				cell = row.createCell((short) 3);
				cell.setCellValue(  vesselName.toUpperCase() );
				cell.setCellStyle(calibri11Boldbgclrcntrstyl);
				
				row = sheet.createRow((short) ++rowCount);
				cell = row.createCell((short) 0);
				cell.setCellValue("Delivery :");
				cell.setCellStyle(calibri11Boldstyl);
				
				row = sheet.createRow((short) ++rowCount);
				cell = row.createCell((short) 0);
				cell.setCellValue("Redelivery :");
				cell.setCellStyle(calibri11Boldstyl);
				
				row = sheet.createRow((short) ++rowCount);
				cell = row.createCell((short) 0);
				cell.setCellValue("Period :");
				cell.setCellStyle(calibri11Boldstyl);

				row = sheet.createRow((short) ++rowCount+2);
				cell = row.createCell((short) 0);
				cell.setCellValue("Statement of Account");
				cell.setCellStyle(calibri11basecenterStyl);
				
				List<Map<String, Object>> rows = null;
				//rows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetCharterSoaPeriod_new, new Object[] {charterCode });
				rows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetCharterSoaPeriod_new_dubai_visit, new Object[] {charterCode });
				String othersUsed = "";
				
				rowCount = 9;
				Row row4 = sheet.createRow((short) rowCount++);

				cell = row4.createCell((short) 0);
				cell.setCellStyle(calibri11Boldbgclrcntrstyl);
				cell.setCellValue("Sr No.");

				cell = row4.createCell((short) 1);
				cell.setCellStyle(calibri11Boldbgclrcntrstyl);
				cell.setCellValue("Description ");

				cell = row4.createCell((short) 9);
				cell.setCellStyle(calibri11Boldbgclrcntrstyl);
				cell.setCellValue("Amount Due to Charterers");
				
				cell = row4.createCell((short) 10);
				cell.setCellStyle(calibri11Boldbgclrcntrstyl);
				cell.setCellValue("Amount Due to Owners");

				row4 = sheet.createRow((short) rowCount++);
				cell = row4.createCell((short) 0);
				cell.setCellStyle(calibri10BldUndlStyl);
				cell.setCellValue(srno);
				srno++;
				cell = row4.createCell((short) 1);
				cell.setCellStyle(calibri10BldUndlStyl);
				cell.setCellValue("Charter Hire ");

				Double charterExp =0.0;
				
				int i = rowCount++;
				for (Map<String, Object> values : rows) {

//					othersUsed = othersUsed + "," + values.get("othersUsed").toString().trim();

					Row row5 = sheet.createRow((short) ++i);

					cell = row5.createCell((short) 1);
					cell.setCellValue("From ");
					cell.setCellStyle(calibri10BldStyl);

					cell = row5.createCell((short) 2);
					cell.setCellValue(values.get("charter_from_periodvd").toString());

					Row row6 = sheet.createRow((short) ++i);

					cell = row6.createCell((short) 1);
					cell.setCellValue("To ");
					cell.setCellStyle(calibri10BldStyl);

					cell = row6.createCell((short) 2);
					cell.setCellValue(values.get("charter_to_periodvd").toString());

					Row row7 = sheet.createRow((short) ++i);

					cell = row7.createCell((short) 1);
					cell.setCellValue("i.e ");

					cell = row7.createCell((short) 2);
					cell.setCellValue(values.get("days").toString() + " Days * ");
					cell.setCellStyle(calibri10BldStyl);
					
					cell = row7.createCell((short) 3);
					cell.setCellValue(" USD " +  (CommonUtil.round(convertStringToDouble(String.valueOf(values.get("charter_hire_amount"))),2) ));
					cell.setCellStyle(calibri10BldStyl);
					
					cell = row7.createCell((short) 10);
					cell.setCellValue( (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("charteramt"))),2)));
					charterExp = charterExp + CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("charteramt"))),2);
					cell.setCellStyle(calibri11baserightStyl);
					++i;

				}

				Row row8 = sheet.createRow((short) ++i);
				Double owneExp =0.0;
				rows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sget_com_amt_soa_new, new Object[] { charterCode });
				
				cell = row8.createCell((short) 0);
				cell.setCellStyle(calibri10BldStyl);
				cell.setCellValue(srno);srno++;

				cell = row8.createCell((short) 1);
				cell.setCellStyle(calibri10BldUndlStyl);
				cell.setCellValue("Address Cimmision 2.5%");
				cell = row8.createCell((short) 9);
				for (Map<String, Object> values : rows) {
					owneExp = CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("add_comm"))),2);
					cell.setCellValue( (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("add_comm"))),2)));
					cell.setCellStyle(calibri11baserightStyl);
				}
				
//				Row row9 = sheet.createRow((short) ++i);
//				cell = row9.createCell((short) 0);
//				cell.setCellStyle(calibri10BldStyl);
//				cell.setCellValue("  3 ");
//				
//				cell = row9.createCell((short) 1);
//				cell.setCellStyle(calibri10BldUndlStyl);
//				cell.setCellValue("Bunkers");
				
				Row row9 = sheet.createRow((short) ++i);
				cell = row9.createCell((short) 0);
				cell.setCellStyle(calibri10BldStyl);
				cell.setCellValue(srno);srno++;

				cell = row9.createCell((short) 1);
				cell.setCellStyle(calibri10BldUndlStyl);
				cell.setCellValue("Charterer's Expense");
				
				List<Map<String, Object>> rows4 = null;

				rows4 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetCommLashing_soa_new, new Object[] { charterCode });
				int slno = 0;
				for (Map<String, Object> values : rows4) {
					++slno;
					if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("communication")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 2);
						cell.setCellValue("Communication");

						cell = row9.createCell((short) 10);
						cell.setCellValue(  (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("communication"))),2)));
						charterExp = charterExp + CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("communication"))),2);
						cell.setCellStyle(calibri11baserightStyl);

					} if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("entertainment")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 2);
						cell.setCellValue("EVR");

						cell = row9.createCell((short) 10);
						cell.setCellValue( (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("entertainment"))),2)));
						charterExp = charterExp + CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("entertainment"))),2);
						cell.setCellStyle(calibri11baserightStyl);

					} if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("victualing")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 2);
						cell.setCellValue(" Victualling ");

						cell = row9.createCell((short) 10);
						cell.setCellValue(  (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("victualing"))),2)));
						charterExp = charterExp + CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("victualing"))),2);
						cell.setCellStyle(calibri11baserightStyl);

					} if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("lashing")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 2);
						cell.setCellValue("Lashing Expense");

						cell = row9.createCell((short) 10);
						cell.setCellValue( df.format(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("lashing"))),2)));
						charterExp = charterExp + CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("lashing"))),2);
						cell.setCellStyle(calibri11baserightStyl);

					} if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("ls1")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 2);
						cell.setCellValue("Comm/EVR");

						cell = row9.createCell((short) 10);
						cell.setCellValue(  (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("ls1"))),2)));
						charterExp = charterExp + CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("ls1"))),2);
						cell.setCellStyle(calibri11baserightStyl);

					} if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("ls2")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 2);
						cell.setCellValue("Comm/EVR/Lashing");

						cell = row9.createCell((short) 10);
						cell.setCellValue( (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("ls2"))),2)));
						charterExp = charterExp + CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("ls2"))),2);
						cell.setCellStyle(calibri11baserightStyl);
					}if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("survey")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 2);
						cell.setCellValue("Survey");

						cell = row9.createCell((short) 10);
						cell.setCellValue(  (CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("survey")))));
						charterExp = charterExp + CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("survey"))),2);
						cell.setCellStyle(calibri11baserightStyl);

					}if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("offhire_bunker")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 2);
						cell.setCellValue("Bunker(DEL/REDEL)");

						cell = row9.createCell((short) 10);
						cell.setCellValue(  CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("offhire_bunker"))),2));
						charterExp = charterExp + CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("offhire_bunker"))),2);
						cell.setCellStyle(calibri11baserightStyl);

					}if(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("misc_agency")))!=0){
						row9 = sheet.createRow((short) ++i);
						cell = row9.createCell((short) 0);
						cell.setCellValue("");

						cell = row9.createCell((short) 2);
						cell.setCellValue("Misc. Agency");

						cell = row9.createCell((short) 10);
						cell.setCellValue(  CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("misc_agency"))),2));
						charterExp = charterExp + CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("misc_agency"))),2);
						cell.setCellStyle(calibri11baserightStyl);

					}
				}
				
				rows4 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.get_other_expense_dtl_soa, new Object[] { charterCode });
				String subheading = ""; 
				Double othgrpTotal =0.0;
				if(rows4!=null && rows4.size()>0){
					for (Map<String, Object> values : rows4) {
						if(!subheading.equals(String.valueOf(values.get("expenses")).split("-")[0])){
							if(othgrpTotal!=0){
								Row prerw = sheet.getRow(i);
								cell = row9.createCell((short) 8);
								cell.setCellStyle(calibri10btmbrdrStyl);
								
								cell = row9.createCell((short) 10);
								cell.setCellValue( CommonUtil.round(othgrpTotal,2));
								charterExp = charterExp + CommonUtil.round(othgrpTotal,2);
								cell.setCellStyle(calibri11baserightStyl);
								othgrpTotal =0.0;
							}
							
							row9 = sheet.createRow((short) ++i);
							subheading = String.valueOf(values.get("expenses")).split("-")[0];
							cell = row9.createCell((short) 2);
							cell.setCellValue(subheading);
							cell.setCellStyle(calibri11Boldstyl);
							/////subdetails
							row9 = sheet.createRow((short) ++i);
							cell = row9.createCell((short) 3);
							cell.setCellValue(String.valueOf(values.get("expenses")));
							
							cell = row9.createCell((short) 8);
							cell.setCellValue(  CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("amount"))),2));
							othgrpTotal = othgrpTotal+CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("amount")));
							
						}else{
							row9 = sheet.createRow((short) ++i);
							cell = row9.createCell((short) 3);
							cell.setCellValue(String.valueOf(values.get("expenses")));
							
							cell = row9.createCell((short) 8);
							cell.setCellValue(  CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("amount"))),2));
							othgrpTotal = othgrpTotal+CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("amount")));
						}
					}
					cell = row9.createCell((short) 10);
					cell.setCellValue(  (CommonUtil.round(othgrpTotal,2)));
					charterExp = charterExp + CommonUtil.round(othgrpTotal,2);
					cell.setCellStyle(calibri11baserightStyl);
					othgrpTotal = 0.0;
				}
				
				/////owner other charges////
				Row row91 = sheet.createRow((short) ++i);
				row91.setHeightInPoints((short) 18);
				cell = row91.createCell((short) 0);
				cell.setCellStyle(calibri10BldStyl);
				cell.setCellValue(srno);srno++;

				cell = row91.createCell((short) 1);
				cell.setCellStyle(calibri10BldUndlStyl);
				cell.setCellValue("Owner Expense");
				rows4 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.get_owner_other_expense_dtl_soa, new Object[] { charterCode });
				subheading = ""; 
				othgrpTotal =0.0;
				if(rows4!=null && rows4.size()>0){
					for (Map<String, Object> values : rows4) {
						if(!subheading.equals(String.valueOf(values.get("owner_expenses")).split("-")[0])){
							if(othgrpTotal!=0){
								cell = row9.createCell((short) 8);
								cell.setCellStyle(calibri10btmbrdrStyl);
								
								cell = row9.createCell((short) 9);
								cell.setCellValue( (CommonUtil.round(othgrpTotal,2)));
								cell.setCellStyle(calibri11baserightStyl);
								othgrpTotal =0.0;
							}
							
							row9 = sheet.createRow((short) ++i);
							subheading = String.valueOf(values.get("owner_expenses")).split("-")[0];
							cell = row9.createCell((short) 2);
							cell.setCellValue(subheading);
							cell.setCellStyle(calibri11Boldstyl);
							/////subdetails
							row9 = sheet.createRow((short) ++i);
							cell = row9.createCell((short) 3);
							cell.setCellValue(String.valueOf(values.get("owner_expenses")));
							
							cell = row9.createCell((short) 8);

							//cell.setCellValue( (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("owner_amount"))),2)));
							cell.setCellValue(  (Math.abs(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("owner_amount"))),2)))*-1);
							othgrpTotal = othgrpTotal+CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("owner_amount"))),2);
							owneExp = owneExp+CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("owner_amount"))),2);
							
						}else{
							row9 = sheet.createRow((short) ++i);
							cell = row9.createCell((short) 3);
							cell.setCellValue(String.valueOf(values.get("owner_expenses")));
							
							cell = row9.createCell((short) 8);
							//cell.setCellValue(  (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("owner_amount"))),2)));
							cell.setCellValue(  (Math.abs(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("owner_amount"))),2)))*-1);
							othgrpTotal = othgrpTotal+CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("owner_amount"))),2);
							owneExp = owneExp+CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("owner_amount"))),2);
						}
					}
					cell = row9.createCell((short) 9);
					cell.setCellValue(  (CommonUtil.round(othgrpTotal,2)));
					cell.setCellStyle(calibri11baserightStyl);
					othgrpTotal = 0.0;
				}
				
				String join = "";
				if (othersUsed.matches(",|,,")) {
					othersUsed = "0";
				}

				if (othersUsed.replaceFirst("^,", "").contains(",")) {
					ArrayList<String> strList = new ArrayList<>();
					for (String k : othersUsed.replaceFirst("^,", "").split(","))
						strList.add("'" + k + "'");
					StringBuilder result = new StringBuilder();
					for (String val : strList) {
						result.append(val);
						result.append(",");
					}
					join = result.substring(0, result.length() - 1);
				} else {
					join = othersUsed.replaceFirst("^,", "").trim();
				}

				if ("".equalsIgnoreCase(join)) {
					join = "'0'";
				}

				String sgetOtherUsedDet = "select insurance_id,type,amount from VESSEL_APPROVAL_INSURANCE where insurance_id in (" + join + ") ";
				System.out.println("query : " + sgetOtherUsedDet);
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(sgetOtherUsedDet);

				for (Map<String, Object> values : rows1) {

					Row row10 = sheet.createRow((short) ++i);

					++slno;
					cell = row10.createCell((short) 0);
					cell.setCellValue(slno);

					cell = row10.createCell((short) 1);
					cell.setCellValue(values.get("type").toString());

					cell = row10.createCell((short) 10);
					cell.setCellValue(  (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("amount"))),2)));
					charterExp = charterExp + CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("amount"))),2);
					cell.setCellStyle(calibri11baserightStyl);
				}

				double foTotal = 0.0;
				double goTotal = 0.0;
				double others = 0.0;
				
				
			/////Remittance charges////
							Row rowremt = sheet.createRow((short) ++i);
							rowremt.setHeightInPoints((short) 18);
							cell = rowremt.createCell((short) 0);
							cell.setCellStyle(calibri10BldStyl);
							cell.setCellValue(srno);srno++;

							cell = rowremt.createCell((short) 1);
							cell.setCellStyle(calibri10BldUndlStyl);
							cell.setCellValue("Remittance");
							//rows4 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.get_remittance_dtl_soa, new Object[] { charterCode });
							rows4 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.get_remittance_dtl_soa_with_CN_CHDATE, new Object[] { charterCode, charterCode, charterCode });
							if(rows4!=null && rows4.size()>0){
								for (Map<String, Object> values : rows4) {
									owneExp = owneExp+CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("remitamt"))),2);
									cell = rowremt.createCell((short) 9);
									cell.setCellValue(  (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("remitamt"))),2)));
								}
							}
							
				
				Integer tmpfinalrowcount = i;
				++i;
				
				List<Map<String, Object>> rows3 = null;
				double total = 0.0;
				rows3 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetTotalWithSoa_new, new Object[] {  charterCode });
				for (Map<String, Object> values : rows3) {
					total = CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("total"))),2);// +others;
				}
				
				Row row15 = sheet.createRow((short) i);
				cell = row15.createCell((short) 9);
				cell.setCellValue(  (CommonUtil.round(owneExp,2)));
				cell.setCellStyle(calibri11Boldbgclr25styl);
				
				cell = row15.createCell((short) 10);
				cell.setCellValue(  (CommonUtil.round(charterExp,2)));
				cell.setCellStyle(calibri11Boldbgclr25styl);
				
				Integer totalcellvalueCount = i+1;
				Row row13 = sheet.createRow((short) ++i+1);
				cell = row13.createCell((short) 1);
				cell.setCellStyle(calibri10BldStyl);
				cell.setCellValue("Balance due to/ (by) Owners ");

				
				

				for (Map<String, Object> values : rows3) {
					cell = row13.createCell((short) 10);
					cell.setCellValue(   (CommonUtil.round(owneExp,2)) - (CommonUtil.round(charterExp,2)));
					cell.setCellStyle(calibri11Boldbgclrstyl);
				}

				++i;

//				Row det = sheet.createRow((short) ++i+1);
//				cell = det.createCell((short) 1);
//				cell.setCellValue("EWRI - as per Recap");
//				cell.setCellStyle(calibri10baseStyl);
//				
//				det = sheet.createRow((short) ++i);
//				cell = det.createCell((short) 1);
//				cell.setCellValue("-Owners advise Extra War Risk Premium will be around usd 11,000 based on below points.");
//				cell.setCellStyle(calibri10baseStyl);
//				
//				det = sheet.createRow((short) ++i);
//				cell = det.createCell((short) 1);
//				cell.setCellValue("1.      Vessel will be on weekly service to JEBEL ALI – UMMQASAR – JEBEL ALI hence there will be Minimum 4 calls to UMQ in a month.	");
//				cell.setCellStyle(calibri10baseStyl);
//				
//				det = sheet.createRow((short) ++i);
//				cell = det.createCell((short) 1);
//				cell.setCellValue("2.      Total stay at UMQ waters will be 48 – 72 hours including maneuvering and cargo operations.");
//				cell.setCellStyle(calibri10baseStyl);
				/////outer border///
//				CellRangeAddress region = new CellRangeAddress(0, Bankcount+9, 0, 7);
//				RegionUtil.setBorderBottom(2, region, sheet, wb);
//				RegionUtil.setBorderTop(2, region, sheet, wb);
//				RegionUtil.setBorderLeft(2, region, sheet, wb);
//				RegionUtil.setBorderRight(2, region, sheet, wb);
				
//				CellRangeAddress region1 = new CellRangeAddress(Bankcount, Bankcount+7, 1, 6);
//				RegionUtil.setBorderBottom(1, region1, sheet, wb);
//				RegionUtil.setBorderTop(1, region1, sheet, wb);
//				RegionUtil.setBorderLeft(1, region1, sheet, wb);
//				RegionUtil.setBorderRight(1, region1, sheet, wb);
				
				CellRangeAddress amtreg = new CellRangeAddress(10, tmpfinalrowcount, 9, 10);
				RegionUtil.setBorderBottom(1, amtreg, sheet, wb);
				RegionUtil.setBorderTop(1, amtreg, sheet, wb);
				RegionUtil.setBorderLeft(1, amtreg, sheet, wb);
				RegionUtil.setBorderRight(1, amtreg, sheet, wb);
				
				CellRangeAddress amtreg1 = new CellRangeAddress(9, 9, 0, 10);
				RegionUtil.setBorderBottom(1, amtreg1, sheet, wb);
				RegionUtil.setBorderTop(1, amtreg1, sheet, wb);
				RegionUtil.setBorderLeft(1, amtreg1, sheet, wb);
				RegionUtil.setBorderRight(1, amtreg1, sheet, wb);

				amtreg1 = new CellRangeAddress(10, tmpfinalrowcount, 1, 8);
				RegionUtil.setBorderBottom(1, amtreg1, sheet, wb);
				RegionUtil.setBorderTop(1, amtreg1, sheet, wb);
				RegionUtil.setBorderLeft(1, amtreg1, sheet, wb);
				RegionUtil.setBorderRight(1, amtreg1, sheet, wb);
				
				CellRangeAddress amtregtot = new CellRangeAddress(totalcellvalueCount+1, totalcellvalueCount+1, 10, 10);
				RegionUtil.setBorderBottom(1, amtregtot, sheet, wb);
				RegionUtil.setBorderTop(1, amtregtot, sheet, wb);
				RegionUtil.setBorderLeft(1, amtregtot, sheet, wb);
				RegionUtil.setBorderRight(1, amtregtot, sheet, wb);
				
				amtregtot = new CellRangeAddress(totalcellvalueCount-1, totalcellvalueCount-1, 9, 10);
				RegionUtil.setBorderBottom(1, amtregtot, sheet, wb);
				RegionUtil.setBorderTop(1, amtregtot, sheet, wb);
				RegionUtil.setBorderLeft(1, amtregtot, sheet, wb);
				RegionUtil.setBorderRight(1, amtregtot, sheet, wb);
				
				amtreg1 = new CellRangeAddress(9, tmpfinalrowcount, 0, 0);
				RegionUtil.setBorderBottom(1, amtreg1, sheet, wb);
				RegionUtil.setBorderTop(1, amtreg1, sheet, wb);
				RegionUtil.setBorderLeft(1, amtreg1, sheet, wb);
				RegionUtil.setBorderRight(1, amtreg1, sheet, wb);
				
				amtreg1 = new CellRangeAddress(9, tmpfinalrowcount, 9, 9);
				RegionUtil.setBorderBottom(1, amtreg1, sheet, wb);
				RegionUtil.setBorderTop(1, amtreg1, sheet, wb);
				RegionUtil.setBorderLeft(1, amtreg1, sheet, wb);
				RegionUtil.setBorderRight(1, amtreg1, sheet, wb);
				
				sheet.addMergedRegion(new CellRangeAddress(2, (short) 2, 3, (short) 8));
				sheet.addMergedRegion(new CellRangeAddress(8, (short) 8, 0, (short) 10));
				sheet.addMergedRegion(new CellRangeAddress(9, (short) 9, 1, (short) 8));
//				sheet.addMergedRegion(new CellRangeAddress(6, (short) 6, 1, (short) 6));
				
				sheet.setMargin(Sheet.TopMargin, 1.52 /* inches */ );
				sheet.setMargin(Sheet.HeaderMargin, 0.51 /* inches */ );
				sheet.setMargin(Sheet.LeftMargin, 0.80 /* inches */ );
				sheet.setMargin(Sheet.RightMargin, 0.51 /* inches */ );
				sheet.setMargin(Sheet.BottomMargin, 0.28 /* inches */ );
				sheet.setMargin(Sheet.FooterMargin, 0.28 /* inches */ );
				
				sheet.setFitToPage(true);
				PrintSetup ps = sheet.getPrintSetup();
				ps.setFitHeight((short)0);
				ps.setFitWidth((short)1);
				Header header = sheet.getHeader();
				header.setCenter(HSSFHeader.font("Calibri", "Bold") +
	                    HSSFHeader.fontSize((short) 16) + "Marsa Liner Shipping LLC \n P.O. Box 23174, Business Bay, Dubai UAE");
				
				sheet.getPrintSetup().setPaperSize(XSSFPrintSetup.A4_PAPERSIZE);
				/*
				 * for (int colIndex = 0; colIndex < 100; colIndex++) {
				 * sheet.autoSizeColumn(colIndex); }
				 */
				for (int colIndex = 0; colIndex < 100; colIndex++) {
					if(colIndex!=1){
//						sheet.autoSizeColumn(colIndex);						
					}
				}
//				fileName = writeExcel(wb, path, 0);
		
			

			for (int colIndex = 0; colIndex < 100; colIndex++) {
				sheet.autoSizeColumn(colIndex);
			}
			fileName = writeExcelCharterSoa(wb, path );
		}catch(Exception e){
			e.printStackTrace();
		}
			
		return fileName;
	}


public static double convertStringToDouble(String s) {
	if (s == null || "null".equalsIgnoreCase(s)) {
		return 0;
	} else if (s.trim().length() <= 0) {
		return 0;
	} else {
		return Double.parseDouble(s);
	}
}
	
	 

	@Override
	public List<VACharterHireHDRBean> getVACharterHireCodes(Long vesselApprovalId) {
		List<VACharterHireHDRBean> alList = new ArrayList<>();
		try{
			alList = jdbcTemplate.query(VesselApprovalQueryUtil.GET_CHARTER_HIRE_CODE_FROM_VACH_HDR, new Object[] {vesselApprovalId},
					new BeanPropertyRowMapper<>(VACharterHireHDRBean.class));
			
		}catch(DataAccessException ae){
			ae.printStackTrace();
		}
		return alList;
	}

	@Override
	 
	public String insertCharterHireMultipleHDRBean(VACharterHireHDRBean charterHireHDRBean, String oldCharterHireCode) {

		String charterHireCode = StringUtils.EMPTY;
		String offHireDate = "2999-12-31";

		try {

			charterHireCode = jdbcTemplate.queryForObject(VesselApprovalQueryUtil.AUTO_GEN_NO_CH_CODE_FOR_PG, String.class);
			System.out.println("charterHireCode:::::::::::::::::"+charterHireCode);
			if (StringUtils.isNotEmpty(charterHireHDRBean.getOffHireDate())) {
				offHireDate = charterHireHDRBean.getOffHireDate();
			}
			System.out.println("off date" + charterHireHDRBean.getOffHireDate());
			System.out.println("on date" + charterHireHDRBean.getOffHireDate());
			System.out.println("charter from date" + charterHireHDRBean.getCharterFromDate());
			System.out.println("charter to date" + charterHireHDRBean.getCharterToDate());
			
			jdbcTemplate.update(
					VesselApprovalQueryUtil.INSERT_CHARTER_HIRE_MULTIPLE_HDR,
					new Object[] { charterHireHDRBean.getAddComm(), charterHireHDRBean.getBunkerRemarks(), charterHireHDRBean.getVesselApprovalId(),
							charterHireHDRBean.getChartererCode(), charterHireCode, charterHireHDRBean.getCharterPeriodMinType(),
							charterHireHDRBean.getCharterPeriodMinCount(), charterHireHDRBean.getCharterPeriodMaxType(),
							charterHireHDRBean.getCharterPeriodMaxCount(), charterHireHDRBean.getCurrencyCode(),
							charterHireHDRBean.getExchangeRate(), charterHireHDRBean.getGeneralRemarks(), charterHireHDRBean.getOffHireHfoQty(),
							charterHireHDRBean.getOffHireMgoQty(), charterHireHDRBean.getOffHireHfoPrice(), charterHireHDRBean.getOffHireMgoPrice(),
							CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getOnHireDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT), charterHireHDRBean.getOnHireHfoQty(), charterHireHDRBean.getOnHireMgoQty(),
							charterHireHDRBean.getOnHireHfoPrice(), charterHireHDRBean.getOnHireMgoPrice(), charterHireHDRBean.getOwner(),
							charterHireHDRBean.getOwnerBankDetails(), charterHireHDRBean.getVesselMainCode(),
							charterHireHDRBean.getCharterLiability(), charterHireHDRBean.getCommunication(), charterHireHDRBean.getLashin(),
							charterHireHDRBean.getRepOrVictual(),charterHireHDRBean.getTabNo(),CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getCharterFromDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT),
							CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getCharterToDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT),
							CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getOffHireDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT),
							CommonUtil.stringToSqlDateTimestamp(charterHireHDRBean.getLaycanDate(),CommonUtil.DISPLAY_DATE_TIME_FORMAT),charterHireHDRBean.getAddCommBox()});

			if (StringUtils.isNotEmpty(charterHireCode)) {
				updateVesselMasterCHCode(oldCharterHireCode,charterHireCode, charterHireHDRBean.getVesselApprovalId());
				List<VACharterHireDTLBean> saveList = new ArrayList<>();
				for (VACharterHireDTLBean chaterHireDTLBean : charterHireHDRBean.getlChaterHireDTLBean()) {
					chaterHireDTLBean.setTitle(charterHireHDRBean.getTitle());
					if (StringUtils.trimToEmpty(chaterHireDTLBean.getStatus()).equalsIgnoreCase("I")) {
						saveList.add(chaterHireDTLBean);
					}
				}
				if (saveList.size() > 0) {
					insertCharterHireDTLBean(saveList, charterHireCode);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return charterHireCode;
	}

	@Override
	public VACharterHireStmtBean getCharterHireStmtDynamicBean(String charterHireCode) {
		VACharterHireStmtBean objStmtBean = new VACharterHireStmtBean();
		List<VACharterHireStmtBean> alVACharterHireStmtBean = new ArrayList<>();

		try {
			List<Map<String, Object>> lRows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_CHARTER_HIRE_Stmt,
					new Object[] { charterHireCode });
			for (Map<String, Object> row : lRows) {
				VACharterHireStmtBean objVACharterHireStmtBean = new VACharterHireStmtBean();
				objVACharterHireStmtBean.setSrno((String)row.get("srno"));
				objVACharterHireStmtBean.setCharterHireCode((String) row.get("charterhire_code"));
				objVACharterHireStmtBean.setCharterHireStmtCode((String) row.get("charterStmtCode"));
				objVACharterHireStmtBean.setCharter_From_Period((String) row.get("charter_From_Period"));
				objVACharterHireStmtBean.setCharter_To_Period((String) row.get("charter_To_Period"));
				objVACharterHireStmtBean.setCharter_Amount(Double.valueOf(row.get("charter_Amount").toString()));
				objVACharterHireStmtBean.setComm_Lash(Double.valueOf(row.get("Comm_Lash").toString()));
				objVACharterHireStmtBean.setOther(Double.valueOf(row.get("other").toString()));
				objVACharterHireStmtBean.setGross_amount(Double.valueOf(row.get("Gross_amount").toString()));
				objVACharterHireStmtBean.setAdd_comm(Double.valueOf(row.get("add_comm").toString()));
				objVACharterHireStmtBean.setSurvey(Double.valueOf(row.get("survey").toString()));
				objVACharterHireStmtBean.setOffhire_bunker(Double.valueOf(row.get("offhire_bunker").toString()));
				objVACharterHireStmtBean.setMisc_agency(Double.valueOf(row.get("misc_agency").toString()));
				objVACharterHireStmtBean.setNet_amount(Double.valueOf(row.get("net_amount").toString()));
				objVACharterHireStmtBean.setRemitted_amount(row.get("remitted_amount").toString());
				objVACharterHireStmtBean.setRemitted_date((String) row.get("remitted_date"));
				alVACharterHireStmtBean.add(objVACharterHireStmtBean);
			}
			objStmtBean.setCharterHireCode(charterHireCode);
			objStmtBean.setlCharterHireStmtBean(alVACharterHireStmtBean);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Get Charter Hire Stmt Bean", e);
		}
		return objStmtBean;
	}
	
	
	@Override
	@Transactional
	public boolean saveCustomer(CustomMasterBean customerMasterBean,String userId)   {
		boolean issucces = false;
	 try{
		if (customerMasterBean.getCustomerCode() == null || customerMasterBean.getCustomerCode() == "") {
			
				int value = 0;
				String getCustomerCodeAutoIncrement = "";
//				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
				getCustomerCodeAutoIncrement = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.GENERATE_CUSTOMER_CODE, new Object[] { "C","C" },
						String.class);
				getCustomerCodeAutoIncrement = "C" + getCustomerCodeAutoIncrement;
				Object[] paramsCountry = new Object[] { customerMasterBean.getCountryName() };
				int[] typesCountry = new int[] { Types.VARCHAR };
				String countryName = "";
				try {
					countryName = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.GET_COUNTRY_NAME, paramsCountry, typesCountry, String.class);
				} catch (EmptyResultDataAccessException ex) {
					countryName = "";
				}

				String mloType = "";
				String slotOp = customerMasterBean.getSlotOperator().equalsIgnoreCase("Y") ? customerMasterBean.getSlotOperator() : "N";
				String subSlot = customerMasterBean.getSubSlot().equalsIgnoreCase("Y") ? customerMasterBean.getSubSlot() : "N";
				String category = null;
				String companyType = null;
				String typeOfCustomer = null;
				double depositAmt = 0.0;
				double creditAmt = 0.0;
				Integer creditDays = 0;
				if (customerMasterBean.getCompanyTypeGrp() != null) {
					category = customerMasterBean.getCompanyTypeGrp().equalsIgnoreCase("NVOCC") ? customerMasterBean.getCategoryWise() : "";
					companyType = !customerMasterBean.getCompanyTypeGrp().isEmpty() ? customerMasterBean.getCompanyTypeGrp() : "";
				} else {
					category = "";
					companyType = "";
				}
				if (customerMasterBean.getTypeOfCustGrp() != null) {
					typeOfCustomer = !customerMasterBean.getTypeOfCustGrp().isEmpty() ? customerMasterBean.getTypeOfCustGrp() : "";
					depositAmt = customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("D") ? customerMasterBean.getDepositAmt() : 0.0;
				} else {
					typeOfCustomer = "";
				}
				if (customerMasterBean.getTypeOfCustGrp() != null) {
					creditAmt = customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("C") ? Double.valueOf(customerMasterBean.getCreditLimitAmt())
							: 0.0;
					creditDays = customerMasterBean.getTypeOfCustGrp().equalsIgnoreCase("C") ? Integer.valueOf(customerMasterBean
							.getCreditLimitDays()) : 0;
				}
				String countryForInvoice = customerMasterBean.getPaymentCenter().toUpperCase().equalsIgnoreCase("01") ? "C0001" : customerMasterBean
						.getPaymentCenter();
				if (customerMasterBean.isShipper()) {
					if (mloType.equals(""))
						mloType = "S";
				}
				if (customerMasterBean.isConsignee()) {
					if (mloType.equals(""))
						mloType = "C";
					else
						mloType = mloType + "," + "C";
				}
				if (customerMasterBean.isNotifyParty()) {
					if (mloType.equals(""))
						mloType = "NP";
					else
						mloType = mloType + "," + "NP";
				}
				if (customerMasterBean.isAgreementParty()) {
					if (mloType.equals(""))
						mloType = "AP";
					else
						mloType = mloType + "," + "AP";
				}
				if (customerMasterBean.isjVPartner()) {
					if (mloType.equals(""))
						mloType = "JP";
					else
						mloType = mloType + "," + "JP";
				}

				 
				String Str = customerMasterBean.getCustomerShortName();
				String Str1 = customerMasterBean.getCustomerName();
				customerMasterBean.setCustomerCode(getCustomerCodeAutoIncrement);
				String cusName = Str1.trim();
				String accountheadtype = "C" + (CommonExcelUtils.getOnlyStrings(customerMasterBean.getCustomerName()));
				String acct_head_code = jdbcTemplate.queryForObject(CustomerMasterQueryUtil.CHECK_CUSTOMER_ACCT_HEAD,
						new Object[] { accountheadtype,accountheadtype }, String.class);
				acct_head_code = accountheadtype + acct_head_code;
				System.out.println("acct_head_code=" + acct_head_code);
				int[] types = new int[] { Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.DOUBLE, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR,
						Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.VARCHAR, Types.DOUBLE, Types.DOUBLE , Types.VARCHAR , Types.VARCHAR , Types.VARCHAR};
				Object[] params = new Object[] { getCustomerCodeAutoIncrement, cusName, customerMasterBean.getAddress(),
						customerMasterBean.getAddress1() + countryName, customerMasterBean.getCountryName(), customerMasterBean.getTelOfficeNum(),
						customerMasterBean.getFaxNo(), customerMasterBean.getTelexNum(), customerMasterBean.getEmail(),
						customerMasterBean.getCrLimit(), customerMasterBean.getCurrency(), customerMasterBean.getExchangeRate(),
						customerMasterBean.getTeleNumber(), customerMasterBean.getFaxNum(), mloType, customerMasterBean.getActive(),
						customerMasterBean.getShareOfRVC(), customerMasterBean.getSlotSwap(), customerMasterBean.getCostRevenueSpaceShare(),
						customerMasterBean.getDeadFreight(), customerMasterBean.getEmailBooking(), customerMasterBean.getEmailPricing(),
						customerMasterBean.getEmailOperations(), customerMasterBean.getEmailFinance(), customerMasterBean.getBookingCntctPrsn(),
						customerMasterBean.getPricingCntctPrsn(), customerMasterBean.getOperationsCntctPrsn(),
						customerMasterBean.getFinanceCntctPrsn(), customerMasterBean.getBookingCntctPrsnEmail(),
						customerMasterBean.getPricingCntctPrsnEmail(), customerMasterBean.getOperationsCntctPrsnEmail(),
						customerMasterBean.getFinanceCntctPrsnEmail(), Str, userId, acct_head_code, customerMasterBean.getBlRelated(),
						typeOfCustomer, customerMasterBean.getCity(), companyType, customerMasterBean.getArea(),
						customerMasterBean.getAttachFileGroup(), category, depositAmt, customerMasterBean.getControllingAgent(), slotOp,
						customerMasterBean.getCreditCustType(), customerMasterBean.getTypeofCustomer(), countryForInvoice,
						customerMasterBean.getIsVesselGrp(), customerMasterBean.getCustomer_category(), customerMasterBean.getRelatedParty(),
						subSlot, creditAmt, creditDays , customerMasterBean.getFinanceAttn(),customerMasterBean.getInvoiceEmailId(),customerMasterBean.getIsCharter()};

				value = jdbcTemplate.update(VesselApprovalQueryUtil.INSERT_CUSTOMER, params, types);
			 
						if (value != 0) {
					
					issucces = true;
					UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				 	 UserLog userLog = userlogDao.userLogForInsert(customerMasterBean, getCustomerCodeAutoIncrement, userDetails.getUserId());
					auditLogDao.auditLogForInsert(customerMasterBean, userLog, null);  
				}
		}  
		 } catch (Exception ae) {
			//LOGGER.error("Error in saveCustomer", ae);
		} 
		return issucces;
	}

	@Override
	public boolean generateStmtInvoice(VACharterHireStmtBean objVACharterHireStmtBean) {
		 VACharterHireDTlBeanDto objGeneralInvoiceBean = new  VACharterHireDTlBeanDto();
		int checkSPlit = 0;
		 boolean isSuccess = false;
		 Double onhireFoPrice=0.0;
		 Double onhiregoPrice=0.0;
		 Double totalAmt=0.0;
		 
		 UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			
			jdbcTemplate.update(VesselApprovalQueryUtil.Update_CharterHireStmtApproveDt,new Object[]{objVACharterHireStmtBean.getCharterHireStmtCode()});
			
				if( objVACharterHireStmtBean.getSrno() != null  && objVACharterHireStmtBean.getSrno().equals("1")){
					 List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.get_on_hire_price, new Object[] {objVACharterHireStmtBean.getCharterHireCode()});
						for (Map<String, Object> row : rows2) {
					 onhireFoPrice= Double.valueOf(row.get("on_hire_fo_price").toString());
					 onhiregoPrice = Double.valueOf(row.get("on_hire_go_price").toString());
						}
			}
		
		 List<Map<String, Object>> drows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_SPlit_Count, new Object[] {objVACharterHireStmtBean.getCharterHireCode(),objVACharterHireStmtBean.getTabNo(),objVACharterHireStmtBean.getCharterHireStmtCode()});
			for (Map drow : drows) {
				checkSPlit = Integer.parseInt(String.valueOf(drow.get("count")));
			}
			String splitCharterNo = jdbcTemplate.queryForObject(CharterHireMasterQueryUtil.get_split_chrt_no, new Object[] { objVACharterHireStmtBean.getCharterHireCode() ,objVACharterHireStmtBean.getCharterHireStmtCode() }, String.class);
			List<Map<String, Object>> rows1 =null;
//			if (checkSPlit > 0) {
			  rows1 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_Invoice_data_with_split, new Object[] {objVACharterHireStmtBean.getCharterHireCode(),	splitCharterNo ,objVACharterHireStmtBean.getTabNo() });
//			} else 	if (checkSPlit <= 0) {
//				rows1 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_Invoice_data, new Object[] {objVACharterHireStmtBean.getCharterHireCode(),objVACharterHireStmtBean.getTabNo(),objVACharterHireStmtBean.getCharterHireStmtCode()});
//			}
			
	  
	 
			for (Map<String, Object> row : rows1) {
				objGeneralInvoiceBean.setCharterHireStmtCode(Integer.parseInt(objVACharterHireStmtBean.getCharterHireStmtCode()));
				objGeneralInvoiceBean.setCharterHireCode(objVACharterHireStmtBean.getCharterHireCode());
				objGeneralInvoiceBean.setCharter_from_period((String) row.get("charter_from_period"));
				objGeneralInvoiceBean.setCharter_to_period((String) row.get("charter_to_period"));
				objGeneralInvoiceBean.setCharter_amount(Double.valueOf(row.get("charter_Amount").toString()));
				objGeneralInvoiceBean.setCommunication(Double.valueOf(row.get("communication").toString()));
				objGeneralInvoiceBean.setOther(Double.valueOf(row.get("other").toString()));
				objGeneralInvoiceBean.setEntertainment(Double.valueOf(row.get("entertainment").toString()));
				objGeneralInvoiceBean.setAdd_comm(Double.valueOf(row.get("add_comm").toString()));
				objGeneralInvoiceBean.setOffhire_bunker(Double.valueOf(row.get("offhire_bunker").toString()));
				objGeneralInvoiceBean.setLashing(Double.valueOf(row.get("lashing").toString()));
				objGeneralInvoiceBean.setVictualing(Double.valueOf(row.get("victualing").toString()));
				totalAmt = totalAmt+(onhireFoPrice +onhiregoPrice +Double.valueOf(row.get("charter_Amount").toString())+Double.valueOf(row.get("communication").toString())+
						Double.valueOf(row.get("other").toString())+Double.valueOf(row.get("lashing").toString())+Double.valueOf(row.get("victualing").toString())
						 -Double.valueOf(row.get("add_comm").toString())+Double.valueOf(row.get("dtlamt").toString())+Double.valueOf(row.get("csComEvr").toString())+Double.valueOf(row.get("csComEvrLash").toString()) )   ;
						
			}
			
		 
			objGeneralInvoiceBean.setBlRelated("N");
			objGeneralInvoiceBean.setInvoiceDate(objVACharterHireStmtBean.getCharter_From_Period());
			objGeneralInvoiceBean.setSubject(objVACharterHireStmtBean.getTabNo()+" / "+objVACharterHireStmtBean.getVesselName()+"/ CHARTER HIRE STMT "+objVACharterHireStmtBean.getSrno()+ " / "+objVACharterHireStmtBean.getCharter_From_Period() +"-"+objVACharterHireStmtBean.getCharter_To_Period());
			objGeneralInvoiceBean.setCurrencyCode("USD");
			objGeneralInvoiceBean.setExchangeRate("1");
			objGeneralInvoiceBean.setPartyInvNo(objVACharterHireStmtBean.getVesselName()+"-STMT "+objVACharterHireStmtBean.getSrno() );
			objGeneralInvoiceBean.setVesselName(objVACharterHireStmtBean.getVesselName());
			objGeneralInvoiceBean.setVesselCode(objVACharterHireStmtBean.getVesselcode());
			objGeneralInvoiceBean.setTotalBCamount(totalAmt);
			objGeneralInvoiceBean.setTotalTCamount(totalAmt);
			objGeneralInvoiceBean.setCompanyCode(AccountsConstants.OWNERS_COMPANY_CODE);
			
			
		
		if("O".equalsIgnoreCase(objVACharterHireStmtBean.getFlag()) || "S".equalsIgnoreCase(objVACharterHireStmtBean.getFlag())){
			
			String sLocation = getLocationForGeneralInvoice(AccountsConstants.OWNERS_COMPANY_CODE);
		//	String sInvoiceNo = generateGeneralInvoiceNo(sLocation);
			String sInvoiceNo = jdbcTemplate.queryForObject(CharterOutApprovalQueryUtil.GET_INVOICE_NO, String.class);
			objGeneralInvoiceBean.setInvoiceNo(sInvoiceNo);
			
			if("SIMATECH".equalsIgnoreCase(objVACharterHireStmtBean.getChartererName())){
				
				objGeneralInvoiceBean.setCustomerName(AccountsConstants.Simatech_Customer_Code);
				objGeneralInvoiceBean.setAccountHeadHdr(AccountsConstants.Managing_Company_Charter_Hire_AH);
				objGeneralInvoiceBean.setSubGrouphdr(AccountsConstants.Managing_Company_Charter_Hire_SG);
			 
				
				jdbcTemplate.update(CharterOutApprovalQueryUtil.SAVE_INVOICE_HDR,
						new Object[] { objGeneralInvoiceBean.getInvoiceNo(), objGeneralInvoiceBean.getInvoiceDate(), objGeneralInvoiceBean.getBlRelated(),
								objGeneralInvoiceBean.getCustomerName(), objGeneralInvoiceBean.getSubject(), objGeneralInvoiceBean.getCurrencyCode(),
								Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()), objGeneralInvoiceBean.getVoyage(),
								objGeneralInvoiceBean.getServiceName(), objGeneralInvoiceBean.getUnit20(), objGeneralInvoiceBean.getUnit40(),
								objGeneralInvoiceBean.getTotalBCamount(), objGeneralInvoiceBean.getTotalTCamount(), objGeneralInvoiceBean.getMloName(),
								objGeneralInvoiceBean.getVesselName(), objGeneralInvoiceBean.getPol(), objGeneralInvoiceBean.getPod(),
								objGeneralInvoiceBean.getCompanyCode(), objGeneralInvoiceBean.getBl(), userId, objGeneralInvoiceBean.getAccountHeadHdr(),
								objGeneralInvoiceBean.getSubGrouphdr() });
				
				
				/*UserLog userLog = userlogDao.userLogForInsert(objGeneralInvoiceBean, objGeneralInvoiceBean.getInvoiceNo(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objGeneralInvoiceBean, userLog, null);*/
 
				
			}else{
				
				List<Map<String, Object>> lRows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_CHARTER_CODE,
						new Object[] { objVACharterHireStmtBean.getChartererName() });
				for (Map<String, Object> row : lRows) {
					objGeneralInvoiceBean.setCustomerName(row.get("mlo_code").toString());
					
			} 
				
				objGeneralInvoiceBean.setAccountHeadHdr(AccountsConstants.TRADE_DEBTORS_AH);
				objGeneralInvoiceBean.setSubGrouphdr(AccountsConstants.TRADE_DEBTORS_SG);
			 
				
				jdbcTemplate.update(CharterOutApprovalQueryUtil.SAVE_INVOICE_HDR,
						new Object[] { objGeneralInvoiceBean.getInvoiceNo(), objGeneralInvoiceBean.getInvoiceDate(), objGeneralInvoiceBean.getBlRelated(),
								objGeneralInvoiceBean.getCustomerName(), objGeneralInvoiceBean.getSubject(), objGeneralInvoiceBean.getCurrencyCode(),
								Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()), objGeneralInvoiceBean.getVoyage(),
								objGeneralInvoiceBean.getServiceName(), objGeneralInvoiceBean.getUnit20(), objGeneralInvoiceBean.getUnit40(),
								objGeneralInvoiceBean.getTotalBCamount(), objGeneralInvoiceBean.getTotalTCamount(), objGeneralInvoiceBean.getMloName(),
								objGeneralInvoiceBean.getVesselName(), objGeneralInvoiceBean.getPol(), objGeneralInvoiceBean.getPod(),
								objGeneralInvoiceBean.getCompanyCode(), objGeneralInvoiceBean.getBl(), userId, objGeneralInvoiceBean.getAccountHeadHdr(),
								objGeneralInvoiceBean.getSubGrouphdr() });
				
				
				/*UserLog userLog = userlogDao.userLogForInsert(objGeneralInvoiceBean, objGeneralInvoiceBean.getInvoiceNo(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objGeneralInvoiceBean, userLog, null);*/

			}

				isSuccess = saveGeneralInvoiceCreditHeaderProcedureCall(objGeneralInvoiceBean);
				
				//charter amt
				objGeneralInvoiceBean.setTotalTCamount(objGeneralInvoiceBean.getCharter_amount());
				objGeneralInvoiceBean.setTotalBCamount(objGeneralInvoiceBean.getCharter_amount());
				if("SIMATECH".equalsIgnoreCase(objVACharterHireStmtBean.getChartererName())){
				objGeneralInvoiceBean.setAccountHeadDtl("40030001");
				objGeneralInvoiceBean.setSubGroupdtl("4003");
				}else{
					objGeneralInvoiceBean.setAccountHeadDtl("40030002");
					objGeneralInvoiceBean.setSubGroupdtl("4003");
				}
				
				isSuccess = saveGeneralInvoiceDetails(sInvoiceNo, objGeneralInvoiceBean);
				
				//Communictaion amt
				objGeneralInvoiceBean.setTotalTCamount(objGeneralInvoiceBean.getCommunication());
				objGeneralInvoiceBean.setTotalBCamount(objGeneralInvoiceBean.getCommunication());
				objGeneralInvoiceBean.setAccountHeadDtl("50100001");
				objGeneralInvoiceBean.setSubGroupdtl("5010");
				
				isSuccess = saveGeneralInvoiceDetails(sInvoiceNo, objGeneralInvoiceBean);
				
				//enter amt
				objGeneralInvoiceBean.setTotalTCamount(objGeneralInvoiceBean.getEntertainment());
				objGeneralInvoiceBean.setTotalBCamount(objGeneralInvoiceBean.getEntertainment());
				objGeneralInvoiceBean.setAccountHeadDtl("50100003");
				objGeneralInvoiceBean.setSubGroupdtl("5010");
			 
				isSuccess = saveGeneralInvoiceDetails(sInvoiceNo, objGeneralInvoiceBean);
				
				
				//lashing amt
				objGeneralInvoiceBean.setTotalTCamount(objGeneralInvoiceBean.getLashing());
				objGeneralInvoiceBean.setTotalBCamount(objGeneralInvoiceBean.getLashing());
				objGeneralInvoiceBean.setAccountHeadDtl("50030002");
				objGeneralInvoiceBean.setSubGroupdtl("5003");
				
				isSuccess = saveGeneralInvoiceDetails(sInvoiceNo, objGeneralInvoiceBean);
				
				//victualing amt
				objGeneralInvoiceBean.setTotalTCamount(Double.parseDouble("-"+objGeneralInvoiceBean.getAdd_comm()));
				objGeneralInvoiceBean.setTotalBCamount(Double.parseDouble("-"+objGeneralInvoiceBean.getAdd_comm()));
				objGeneralInvoiceBean.setAccountHeadDtl("50100006");
				objGeneralInvoiceBean.setSubGroupdtl("5010");
				
				isSuccess = saveGeneralInvoiceDetails(sInvoiceNo, objGeneralInvoiceBean);
				
				//victualing amt
				/*objGeneralInvoiceBean.setTotalTCamount(objGeneralInvoiceBean.getVictualing());
				objGeneralInvoiceBean.setTotalBCamount(objGeneralInvoiceBean.getVictualing());
				objGeneralInvoiceBean.setAccountHeadDtl("");
				objGeneralInvoiceBean.setSubGroupdtl("");
				
				isSuccess = saveGeneralInvoiceDetails(sInvoiceNo, objGeneralInvoiceBean);*/
				
				if(objVACharterHireStmtBean.getSrno()  != null  && objVACharterHireStmtBean.getSrno().equals("1")){
				//fo onhire amt
				objGeneralInvoiceBean.setTotalTCamount(objGeneralInvoiceBean.getOn_hire_fo_price());
				objGeneralInvoiceBean.setTotalBCamount(objGeneralInvoiceBean.getOn_hire_fo_price());
				objGeneralInvoiceBean.setAccountHeadDtl("50020001");
				objGeneralInvoiceBean.setSubGroupdtl("5002");
				
				isSuccess = saveGeneralInvoiceDetails(sInvoiceNo, objGeneralInvoiceBean);
				
				
				//go onhire amt
				objGeneralInvoiceBean.setTotalTCamount(objGeneralInvoiceBean.getOn_hire_go_price());
				objGeneralInvoiceBean.setTotalBCamount(objGeneralInvoiceBean.getOn_hire_go_price());
				objGeneralInvoiceBean.setAccountHeadDtl("50020002");
				objGeneralInvoiceBean.setSubGroupdtl("5002");
				
				isSuccess = saveGeneralInvoiceDetails(sInvoiceNo, objGeneralInvoiceBean);
				
				
				}
				
				int count = jdbcTemplate.update(VesselApprovalQueryUtil.SAVE_charter_remitted_records_new,
						new Object[] {  sInvoiceNo, objGeneralInvoiceBean.getVesselName(),   objGeneralInvoiceBean.getCharterHireCode(),splitCharterNo});
				int count1 = jdbcTemplate.update(VesselApprovalQueryUtil.SAVE_APPROVED_STATUS_NEW,
						new Object[] { "Approved",objGeneralInvoiceBean.getCharterHireCode(),splitCharterNo });
			 
		 
		}
		else  if("C".equalsIgnoreCase(objVACharterHireStmtBean.getFlag())){
			
			int iTemp =0;
			
				objGeneralInvoiceBean.setInvoiceDate(objVACharterHireStmtBean.getCharter_From_Period());
			
			objGeneralInvoiceBean.setSubject(objVACharterHireStmtBean.getTabNo()+" / "+objVACharterHireStmtBean.getVesselName()+"/ CHARTER HIRE STMT "+objVACharterHireStmtBean.getSrno());
			objGeneralInvoiceBean.setCurrencyCode("USD");
			objGeneralInvoiceBean.setExchangeRate("1");
			objGeneralInvoiceBean.setVesselName(objVACharterHireStmtBean.getVesselName());
			objGeneralInvoiceBean.setVesselCode(objVACharterHireStmtBean.getVesselcode());
			objGeneralInvoiceBean.setTotalBCamount(objVACharterHireStmtBean.getNet_amount());
			objGeneralInvoiceBean.setTotalTCamount(objVACharterHireStmtBean.getNet_amount());
			objGeneralInvoiceBean.setCompanyCode(AccountsConstants.Feeders_COMPANY_CODE);
			
			
			String 	vesselOwner = "";
			String 	vesselOwnerCode = "";
			List<Map<String, Object>> rows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_VESSEL_BY_CHARTER_CODE, new Object[] { objVACharterHireStmtBean.getCharterHireCode() });
			for (Map row : rows) {
				vesselOwner = (String) row.get("company_name");
				vesselOwnerCode = (String) row.get("acct_head_code");
			}
			
			String purchaseInvId="";
			String sRefNo="";
			try {
				  purchaseInvId = getPurchaseId(AccountsConstants.Feeders_COMPANY_CODE);
			} catch (CustomException e) {
				e.printStackTrace();
			}
			
			objGeneralInvoiceBean.setInvoiceNo(purchaseInvId);
				
				try {
					sRefNo = getRefernceNo(AccountsConstants.Feeders_COMPANY_CODE, purchaseInvId);
				} catch (CustomException e) {
					e.printStackTrace();
				}
				
				iTemp =1;
				/*  iTemp = jdbcTemplate.update(
						PurchaseInvoiceQueryUtil.sAddPurchaseInvoice,
						new Object[] { purchaseInvId, objGeneralInvoiceBean.getInvoiceDate(), null,
								vesselOwnerCode, objGeneralInvoiceBean.getInvoiceDate(),
								objGeneralInvoiceBean.getCurrencyCode(), Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()), userId,
								objGeneralInvoiceBean.getPartyInvNo(), objGeneralInvoiceBean.getInvoiceDate(),
								objGeneralInvoiceBean.getTotalBCamount() , objGeneralInvoiceBean.getTotalTCamount(),
								objGeneralInvoiceBean.getCompanyCode(), objGeneralInvoiceBean.getSubject(),
								AccountsConstants.TRADE_CREDITORS_AH, AccountsConstants.TRADE_CREDITORS_SG, sRefNo });*/
			
			if (iTemp > 0) {
				//isSuccess = savePurchaseInvoiceCreditHeaderProcedureCall(vesselOwnerCode,sRefNo,objGeneralInvoiceBean);
				 
				//charter amt
				objGeneralInvoiceBean.setTotalTCamount(objGeneralInvoiceBean.getCharter_amount());
				objGeneralInvoiceBean.setTotalBCamount(objGeneralInvoiceBean.getCharter_amount());
				objGeneralInvoiceBean.setSlNo(1);
				if("SIMATECH".equalsIgnoreCase(objVACharterHireStmtBean.getChartererName())){
				objGeneralInvoiceBean.setAccountHeadDtl("50000001");
				objGeneralInvoiceBean.setSubGroupdtl("5000");
				}else{
					objGeneralInvoiceBean.setAccountHeadDtl("50000002");
					objGeneralInvoiceBean.setSubGroupdtl("5000");
				}
				
				//isSuccess = savePurchaseInvoiceDetail(objGeneralInvoiceBean,userId,sRefNo); 
				
				//Communictaion amt
				objGeneralInvoiceBean.setTotalTCamount(objGeneralInvoiceBean.getCommunication());
				objGeneralInvoiceBean.setTotalBCamount(objGeneralInvoiceBean.getCommunication());
				objGeneralInvoiceBean.setSlNo(2);
				objGeneralInvoiceBean.setAccountHeadDtl("50100001");
				objGeneralInvoiceBean.setSubGroupdtl("5010");
				
				//isSuccess =  savePurchaseInvoiceDetail(objGeneralInvoiceBean,userId,sRefNo); 
				
				//enter amt
				objGeneralInvoiceBean.setTotalTCamount(objGeneralInvoiceBean.getEntertainment());
				objGeneralInvoiceBean.setTotalBCamount(objGeneralInvoiceBean.getEntertainment());
				objGeneralInvoiceBean.setSlNo(3);
				objGeneralInvoiceBean.setAccountHeadDtl("50100003");
				objGeneralInvoiceBean.setSubGroupdtl("5010");
			 
			//	isSuccess =  savePurchaseInvoiceDetail(objGeneralInvoiceBean,userId,sRefNo); 
				
				
				//lashing amt
				objGeneralInvoiceBean.setTotalTCamount(objGeneralInvoiceBean.getLashing());
				objGeneralInvoiceBean.setTotalBCamount(objGeneralInvoiceBean.getLashing());
				objGeneralInvoiceBean.setAccountHeadDtl("50030002");
				objGeneralInvoiceBean.setSubGroupdtl("5003");
				objGeneralInvoiceBean.setSlNo(4);
				
				//isSuccess =  savePurchaseInvoiceDetail(objGeneralInvoiceBean,userId,sRefNo); 
				
				//add commission
				objGeneralInvoiceBean.setTotalTCamount(Double.parseDouble("-"+objGeneralInvoiceBean.getAdd_comm()));
				objGeneralInvoiceBean.setTotalBCamount(Double.parseDouble("-"+objGeneralInvoiceBean.getAdd_comm()));
				objGeneralInvoiceBean.setAccountHeadDtl("50100006");
				objGeneralInvoiceBean.setSubGroupdtl("5010");
				objGeneralInvoiceBean.setSlNo(5);
				
				//isSuccess = savePurchaseInvoiceDetail(objGeneralInvoiceBean,userId,sRefNo); 
				
				// victualing amt
				 objGeneralInvoiceBean.setTotalTCamount(objGeneralInvoiceBean.getVictualing());
				objGeneralInvoiceBean.setTotalBCamount(objGeneralInvoiceBean.getVictualing());
				objGeneralInvoiceBean.setAccountHeadDtl("50040013");
				objGeneralInvoiceBean.setSubGroupdtl("5004");
				objGeneralInvoiceBean.setSlNo(6);
				//isSuccess = savePurchaseInvoiceDetail(objGeneralInvoiceBean,userId,sRefNo); 
				
			//	if(1 == objVACharterHireStmtBean.getSrno()){
				//fo onhire amt
				objGeneralInvoiceBean.setTotalTCamount(objGeneralInvoiceBean.getOn_hire_fo_price());
				objGeneralInvoiceBean.setTotalBCamount(objGeneralInvoiceBean.getOn_hire_fo_price());
				objGeneralInvoiceBean.setAccountHeadDtl("50020001");
				objGeneralInvoiceBean.setSubGroupdtl("5002");
				objGeneralInvoiceBean.setSlNo(7);
				
				//isSuccess = savePurchaseInvoiceDetail(objGeneralInvoiceBean,userId,sRefNo); 
				
				
				//go onhire amt
				objGeneralInvoiceBean.setTotalTCamount(objGeneralInvoiceBean.getOn_hire_go_price());
				objGeneralInvoiceBean.setTotalBCamount(objGeneralInvoiceBean.getOn_hire_go_price());
				objGeneralInvoiceBean.setAccountHeadDtl("50020002");
				objGeneralInvoiceBean.setSubGroupdtl("5002");
				objGeneralInvoiceBean.setSlNo(8);
				
				//isSuccess =  savePurchaseInvoiceDetail(objGeneralInvoiceBean,userId,sRefNo); 
			//	}
				purchaseInvId="-";
				int count = jdbcTemplate.update(VesselApprovalQueryUtil.SAVE_charter_remitted_records_new,
						new Object[] {  purchaseInvId, objGeneralInvoiceBean.getVesselName(),   objGeneralInvoiceBean.getCharterHireCode(),splitCharterNo});
				int count1 = jdbcTemplate.update(VesselApprovalQueryUtil.SAVE_APPROVED_STATUS_NEW,
						new Object[] { "Approved",objGeneralInvoiceBean.getCharterHireCode(),splitCharterNo });

				String splitup="";
//				splitup=jdbcTemplate.queryForObject(VesselApprovalQueryUtil.Split_Up_Chk,new Object [] {Integer.toString(objGeneralInvoiceBean.getCharterHireStmtCode())}, String.class);				
				
//				int count2 = jdbcTemplate.update(VesselApprovalQueryUtil.SAVE_SPLITUP_STATUS,
//						new Object[] { "Approved",splitup});
//				 UserLog userLog = userlogDao.userLogForInsert(objGeneralInvoiceBean, purchaseInvId, userId);
//				 auditLogDao.auditLogForInsert(objGeneralInvoiceBean, userLog, null);
				 isSuccess=true;
			}
			
		}
		
		
		return isSuccess;
	}
	
	
	 

	private boolean savePurchaseInvoiceDetail(VACharterHireDTlBeanDto objGeneralInvoiceBean, String userId,String sRefNo) {
	  boolean isSuccess =false;
				try {
  double totalBCamount =0.0;
  double totalTCamount =0.0;
  
  if(objGeneralInvoiceBean.getTotalBCamount()  == null ){
	  totalBCamount=0;
  }else{
	  totalBCamount= objGeneralInvoiceBean.getTotalBCamount() ;
  }
  
  if(objGeneralInvoiceBean.getTotalTCamount() == null ){
	  totalTCamount=0;
  }else{
	  totalTCamount= objGeneralInvoiceBean.getTotalTCamount() ;
  }


						int iPinDtl = jdbcTemplate.update(PurchaseInvoiceQueryUtil.SAVE_PURCHASE_INVOICE_DTL,
								new Object[] { objGeneralInvoiceBean.getInvoiceNo(), objGeneralInvoiceBean.getAccountHeadDtl(),
								objGeneralInvoiceBean.getPartyInvNo(), objGeneralInvoiceBean.getCurrencyCode(),
								Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()), totalBCamount ,
								totalTCamount, null,
								objGeneralInvoiceBean.getVesselCode(), null,
										null,objGeneralInvoiceBean.getSubGroupdtl(),
										objGeneralInvoiceBean.getSlNo(),null, //objPurchaseInvoiceDetailBean.getSubAccountCode(),
										null, null,
										null, null,
										null, null,
										null, objGeneralInvoiceBean.getCompanyCode(),
										null,null,
										null, null,
										sRefNo,null,objGeneralInvoiceBean.getCharter_from_period(),objGeneralInvoiceBean.getCharter_to_period(), null, totalBCamount * 3.6725});
						
						if(iPinDtl>0){
							isSuccess = true; 
							
						 	UserLog userLog = userlogDao.userLogForInsert(objGeneralInvoiceBean, objGeneralInvoiceBean.getInvoiceNo(), userId);
							auditLogDao.auditLogForInsert(objGeneralInvoiceBean, userLog, null); 
						}
					}
					  catch (Exception e) {
						e.printStackTrace();
					}	 
						 
					return isSuccess;
	}
	
	 


	private boolean savePurchaseInvoiceCreditHeaderProcedureCall(String vesselOwnerCode,String sRefNo,VACharterHireDTlBeanDto objGeneralInvoiceBean) {
		boolean isSuccess = false;
		Connection conn = null;
		try {
			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(AccountsConstants.TRADE_CREDITORS_AH);
			objGeneralLedgerProcedureBean.setSubGroupCode(AccountsConstants.TRADE_CREDITORS_SG);			
			objGeneralLedgerProcedureBean.setTransactionNo(objGeneralInvoiceBean.getInvoiceNo());
			
			objGeneralLedgerProcedureBean.setCurrencyCode(objGeneralInvoiceBean.getCurrencyCode());
			objGeneralLedgerProcedureBean.setExchangeRate(Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()));			
			objGeneralLedgerProcedureBean.setBcAmount(objGeneralInvoiceBean.getTotalBCamount());
			objGeneralLedgerProcedureBean.setTcAmount(objGeneralInvoiceBean.getTotalTCamount());
			
			objGeneralLedgerProcedureBean.setLedgerDate(objGeneralInvoiceBean.getInvoiceDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objGeneralInvoiceBean.getCompanyCode());
			objGeneralLedgerProcedureBean.setSubAccountCode(vesselOwnerCode);
			objGeneralLedgerProcedureBean.setNarration(objGeneralInvoiceBean.getSubject());
			objGeneralLedgerProcedureBean.setPartyInvoiceDate(objGeneralInvoiceBean.getInvoiceDate());
			objGeneralLedgerProcedureBean.setPartyInvoiceNo(objGeneralInvoiceBean.getPartyInvNo());
			objGeneralLedgerProcedureBean.setRefNo(sRefNo);
			System.out.println("LEDGERdATE::::::::::::::::"+objGeneralInvoiceBean.getInvoiceDate());
			System.out.println("LEDGERdATE:::::STRINGTODATE:::::::::::"+CommonUtil.stringToSqlDate(objGeneralInvoiceBean.getInvoiceDate(),CommonUtil.DISPLAY_DATE_FORMAT1));
			
			int val = jdbcTemplate.update(PurchaseInvoiceQueryUtil.deleteGLCreditIfExits, objGeneralLedgerProcedureBean.getTransactionNo());
			
			jdbcTemplate.queryForList(PurchaseInvoiceQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
					objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
					objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(),0,objGeneralLedgerProcedureBean.getTcAmount(),
					0, objGeneralLedgerProcedureBean.getBcAmount(),"INSERT", 
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
					objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
					objGeneralLedgerProcedureBean.getNarration(),objGeneralLedgerProcedureBean.getPartyInvoiceNo(),
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getPartyInvoiceDate(),CommonUtil.DISPLAY_DATE_FORMAT1),
					objGeneralLedgerProcedureBean.getRefNo()});
			
			  isSuccess = true;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
			isSuccess = false;
		} finally {
			if (conn != null)
				try {
					conn.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}
		}

		return isSuccess;
	}

	
	public boolean saveGeneralInvoiceDetails(String sInvoiceNo, VACharterHireDTlBeanDto objGeneralInvoiceBean) {
		boolean isSuccess = false;
		try {
			int slNo = 1;
				int iGiDtl = jdbcTemplate.update(CharterOutApprovalQueryUtil.SAVE_INVOICE_DTL,
						new Object[] { sInvoiceNo, slNo, objGeneralInvoiceBean.getAccountHeadDtl(), objGeneralInvoiceBean.getSubject(),
						objGeneralInvoiceBean.getTotalBCamount(), objGeneralInvoiceBean.getTotalTCamount(),
						null, objGeneralInvoiceBean.getVesselCode(),
						null, null,null, null,null,null,null,null,null, null,null, null,
						null, null,null

				});
				if (iGiDtl > 0){
					isSuccess = true;
					/*UserLog userLog = userlogDao.userLogForInsert(objGeneralInvoiceBean, sInvoiceNo, userDetails.getUserId());
					auditLogDao.auditLogForInsert(objGeneralInvoiceBean, userLog, null);*/
				}
				else
					isSuccess = false;
				slNo++;

		} catch (Exception e) {
			e.printStackTrace();

		}
		return isSuccess;
	}
	
	
	public String getLocationForGeneralInvoice(String sCompanyCode) {
		String sLocation = "";
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.GET_GENERAL_INV_LOCATION, new Object[] { sCompanyCode });
		for (Map row : rows) {
			sLocation = (String) row.get("LOCATION");
		}
		return sLocation;
	}
	
	public String getRefernceNo(String sCompanyCode, String sInvoiceNo) throws CustomException {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
//		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = sInvoiceNo;
		}

		return refno;
	}
	
	 
		public String getPurchaseId(  String Location) throws CustomException {
			String invoiceNo = "";
			String  fullYear = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.getYear, String.class);
			String LocationName = "select country from company_master where company_code  ='"+ Location + "'";
			Location = jdbcTemplate.queryForObject(LocationName, String.class);
			String sLocnName = Location.substring(0, 2);
			String sPINstartingNo = "", sPINLocn="", sPINLocnLike="";
			if (!sLocnName.equalsIgnoreCase("DU")) {
				String sIndex = sLocnName + "PIN" + fullYear.substring(2);
				String sIndexWithPer = sLocnName + "PIN" + fullYear.substring(2) + "%";
				int sindexLength = sIndex.length() + 1;
				sPINstartingNo = sLocnName + "PIN" + fullYear.substring(2);
				sPINLocn = sLocnName+"PIN";
				sPINLocnLike = sLocnName+"PIN" + fullYear.substring(2)+"%";
				invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GENERATE_PURCHASE_INVOICE_NO, 
						new Object[] {sPINstartingNo, sPINLocn, sPINLocnLike }, String.class);
			} else {
				String sIndex = "PIN" + fullYear.substring(2);
				String sIndexWithPer = "PIN" + fullYear.substring(2) + "%";
				int sindexLength = sIndex.length() + 1;
				sPINstartingNo = "PIN" + fullYear.substring(2);
				sPINLocn = "PIN";
				sPINLocnLike = "PIN" + fullYear.substring(2)+"%";
				
				invoiceNo = jdbcTemplate.queryForObject(PurchaseInvoiceQueryUtil.GENERATE_PURCHASE_INVOICE_NO_DUBAI, 
						new Object[] {sPINstartingNo, sPINLocn, sPINLocnLike }, String.class);
			}

			return invoiceNo;
		}
	
	
	public String generateGeneralInvoiceNo(String sLocation) {

		String sInvoiceNo = "";
		String sCurrentYear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
		sLocation = sLocation.substring(0, 2);
		String sGITerm,sStatingNo;
		int sGITermLength=0;
	 
			sCurrentYear = sCurrentYear.substring(2);
			sGITerm =  "OGI" + sCurrentYear;
			sStatingNo = "OGI" +sCurrentYear+"00001";
			sGITermLength = (sGITerm.length() + 1);
	 
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(GeneralInvoiceQueryUtil.GET_GENERAL_INVOICE_NO_FOR_OWNERS,
				new Object[] { sStatingNo,sGITermLength,sGITerm, sGITermLength, sGITerm + '%' });
		for (Map row : rows) {
			sInvoiceNo = (String) row.get("INVOICE_NO");
		}

		return sInvoiceNo;
	}
	
	

	

	private boolean saveGeneralInvoiceCreditHeaderProcedureCall(VACharterHireDTlBeanDto objGeneralInvoiceBean) {
		boolean isSuccess = false;
		try {

			GeneralLedgerProcedureBean objGeneralLedgerProcedureBean = new GeneralLedgerProcedureBean();
			objGeneralLedgerProcedureBean.setAccountHeadCode(objGeneralInvoiceBean.getAccountHeadHdr());
			objGeneralLedgerProcedureBean.setSubGroupCode(objGeneralInvoiceBean.getSubGrouphdr()); 
			objGeneralLedgerProcedureBean.setTransactionNo(objGeneralInvoiceBean.getInvoiceNo());
			objGeneralLedgerProcedureBean.setCurrencyCode(objGeneralInvoiceBean.getCurrencyCode());
			objGeneralLedgerProcedureBean.setExchangeRate(Double.parseDouble(objGeneralInvoiceBean.getExchangeRate()));
			objGeneralLedgerProcedureBean.setBcAmount(objGeneralInvoiceBean.getTotalBCamount());
			objGeneralLedgerProcedureBean.setTcAmount(objGeneralInvoiceBean.getTotalTCamount());
			objGeneralLedgerProcedureBean.setLedgerDate(objGeneralInvoiceBean.getInvoiceDate());
			objGeneralLedgerProcedureBean.setCompanyCode(objGeneralInvoiceBean.getCompanyCode());
			objGeneralLedgerProcedureBean.setSubAccountCode(objGeneralInvoiceBean.getMloName());

			jdbcTemplate.queryForList(CreditNoteQueryUtil.CALL_HEADER_GENERAL_LEDGER_FUNCTION, new Object[]{
					objGeneralLedgerProcedureBean.getAccountHeadCode(), objGeneralLedgerProcedureBean.getSubGroupCode(),
					objGeneralLedgerProcedureBean.getTransactionNo(),objGeneralLedgerProcedureBean.getCurrencyCode(),
					objGeneralLedgerProcedureBean.getExchangeRate(),objGeneralLedgerProcedureBean.getTcAmount(),0,
					objGeneralLedgerProcedureBean.getBcAmount(), 0,"INSERT", 
					CommonUtil.stringToSqlDate(objGeneralLedgerProcedureBean.getLedgerDate(),CommonUtil.DISPLAY_DATE_FORMAT1),0,
					objGeneralLedgerProcedureBean.getCompanyCode(),objGeneralLedgerProcedureBean.getSubAccountCode(),
					null,null,null,null});
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in save the Header Records in General Ledger!", e);
		} finally {
			
		}

		return isSuccess;
	}
	
	@Override
	public boolean deleteStmt(String charterHireCode,String charterHireStmtCode) {
		boolean isSuccess = false;
		try {
			jdbcTemplate.update("delete from charterhire_statement_sub_dtl  where charterstmtcode =? ",new Object[] {charterHireStmtCode});
			jdbcTemplate.update("delete from charterhire_statement_dtl    where charterstmtcode =?",new Object[] {charterHireStmtCode});
			
					
					List<Map<String, Object>> rows1 = jdbcTemplate.queryForList("select file_path||'/'||file_name as fileName from charterhire_statement_files      where charterstmtcode =?",new Object[]{charterHireStmtCode});

					for(Map<String, Object> rs1:rows1){
						 File file = new File(String.valueOf(rs1.get("fileName"))); 
					        if(file.delete()) 
					        { 
//					            System.out.println("File deleted successfully"); 
					        }
					}
					jdbcTemplate.update("delete from charterhire_statement_files    where charterstmtcode =?",new Object[] {charterHireStmtCode});
					jdbcTemplate.update(VesselApprovalQueryUtil.DELETE_CHARTER_STMT,new Object[] {charterHireCode,charterHireStmtCode});
				        isSuccess=true;
		}catch(Exception e){
			e.printStackTrace();
		}
		return isSuccess;
		}
	
	
	private VACharterHireStmtBean getCHReportDtl(List<VACharterHireStmtBean> alVACharterHireStmtBean,String stmtCode,int slNo) {
		String fileName="";
		//VACharterHireStmtBean resultobj = new VACharterHireStmtBean();
		VACharterHireStmtBean objGeneralInvoiceBean = new  VACharterHireStmtBean();


		try{

       String datequery = "select to_char(charter_From_Period,'dd/mm/yyyy') as datee,to_char(charter_To_Period,'dd/mm/yyyy') as dateToe from charterhire_statement where charterStmtCode::int= "+stmtCode;
		List<Map<String, Object>> ro = jdbcTemplate.queryForList(datequery);
		String date ="";
		String dateTo ="";

		
		for (Map<String, Object> values : ro) {
			date=values.get("datee").toString();
			dateTo=values.get("dateToe").toString();
		}
		
		


		String split = "";
		int rowCount=0;
		for (VACharterHireStmtBean objValue : alVACharterHireStmtBean) {
			
			String ownVessels[] = {  "SIMA PERFECT",  "SIMA PRESTIGE", "SIMA PRIDE", "CAPT. KATTELMANN", "SIMA SADAF" ,"SIMA SAPPHIRE","SIMA SAHBA","SIMA GENESIS","SIMA GISELLE","RUBY"};
			String Address1="";
			String Address2="";
			String Address3="";
			String billto="";
		String vesselName =   jdbcTemplate.queryForObject(CharterHireMasterQueryUtil.getVesselName, new Object[] { objValue.getCharterHireCode() }, String.class);

		if(Arrays.asList(ownVessels).contains(vesselName.toUpperCase())){
			
			Address2= " 79 Anson Road #10-05 Singapore 079906, Contact no.: (65) 6223 3859 ";
			Address3= " Correspondence Address: P.O. Box 23743, Dubai, U.A.E. Tel: 397 6222 Fax 397 6600 " ;
			
			if("SIMA PERFECT".equalsIgnoreCase(vesselName.toUpperCase())){
				Address1 = " Perfect Navigation Pte.ltd ";
				billto =" Cosco " ;
			} else if("SIMA PRESTIGE".equalsIgnoreCase(vesselName.toUpperCase())){
				Address1 = " Prime Navigation Pte.ltd ";
				billto ="  " ;
			}  else if("SIMA PRIDE".equalsIgnoreCase(vesselName.toUpperCase())){
				Address1 = " Pride Navigation Pte.ltd ";
				billto =" Marsa Liner Shipping LLC " ;
			}  else if("CAPT. KATTELMANN".equalsIgnoreCase(vesselName.toUpperCase())){
				Address1 = " Sapphire Navigation Pte.ltd ";
				billto =" Adnatco " ;
			}  else if("SIMA SADAF".equalsIgnoreCase(vesselName.toUpperCase())){
				Address1 = " Greatlakes Navigation Pte.ltd ";
				billto =" MOL  " ;
			}  else if("SIMA SAPPHIRE".equalsIgnoreCase(vesselName.toUpperCase())){
				Address1 = " Sapphire Navigation Pte.ltd ";
				billto ="  " ;
			} else if("SIMA SAHBA".equalsIgnoreCase(vesselName.toUpperCase())){
				Address1 = " Greatlakes Navigation Pte.ltd ";
				billto =" Adnatco " ;
			}   else if("SIMA GENESIS".equalsIgnoreCase(vesselName.toUpperCase())){
				Address1 = " Genesis Navigation Pte.ltd ";
				billto =" Marsa Shipping pte. Ltd " ;
			}else if("SIMA GISELLE".equalsIgnoreCase(vesselName.toUpperCase())){
				Address1 = " Giselle Navigation Pte.ltd ";
				billto =" Marsa Shipping pte. Ltd " ;
			}else if("RUBY".equalsIgnoreCase(vesselName.toUpperCase())){
				Address1 = " Marsa Shipping pte. Ltd ";
				billto =" Marsa Liner Shipping LLC " ;
			}
			
		}else{
			Address1 = " SIMATECH MARINE SA ";
			Address2 = " P.O. Box 5216,  Panama City, Panama. " ;
			Address3 = " Correspondence Address:  P.O. Box 23743, Dubai, U.A.E.  Tel: +971 4 366 3838  Fax: +971 4 452 2249 ";
		}
		
	
		objValue.setVesselName(vesselName);
	

			List<Map<String, Object>> rows = null;

			split = jdbcTemplate.queryForObject(VesselApprovalQueryUtil.sCheckSplit, new Object[] { stmtCode }, String.class);

			if ("".equalsIgnoreCase(checkNullString(split)) || checkNullString(split).isEmpty()) {
				rows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sgetPeriodValuesNoSPlit, new Object[] { stmtCode });
			} else {
				rows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sgetPeriodValuesSPlit, new Object[] { split });
			}

			for (Map<String, Object> values : rows) {
				
				objValue.setCharter_From_Period(date);

				objValue.setCharter_To_Period(dateTo);
				
				
				objValue.setCharter_Amount(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("CHARTER_AMOUNT"))));



			}

		

	
			
			List<Map<String, Object>> rows4 = null;

			if ("".equalsIgnoreCase(checkNullString(split)) || checkNullString(split).isEmpty()) {
				rows4 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetCommLashing, new Object[] { stmtCode });
			} else {
				rows4 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetCommLashingWithSplit, new Object[] { split });
			}
			int slno = 0;
			for (Map<String, Object> values : rows4) {
				++slno;
		
				objValue.setComm_Lash(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("COMM_LASH"))));

			}


				List<Map<String, Object>> rows2 =   jdbcTemplate.queryForList(VesselApprovalQueryUtil.getOtherValue, new Object[] { stmtCode });

				
				for (Map<String, Object> values : rows2) {
					objValue.setOther(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("other"))));
				
					 
				}
			
			


			List<Map<String, Object>> rows21 = null;

			if ("".equalsIgnoreCase(checkNullString(split)) || checkNullString(split).isEmpty()) {
				rows21 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetAddComm, new Object[] { stmtCode });
			} else {
				rows21 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetAddCommWithSplit, new Object[] { split });
			}

			for (Map<String, Object> values : rows21) {
				objValue.setAdd_comm(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("add_comm"))));
		
			}
			


			List<Map<String, Object>> rows3 = null;
			 
			if ("".equalsIgnoreCase(checkNullString(split)) || checkNullString(split).isEmpty()) {
				rows3 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetTotal, new Object[] { stmtCode });
			} else {
				rows3 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetTotalWithSplit, new Object[] { split });
			} 
			
			double total=0.0;
			
			for (Map<String, Object> values : rows3) {
			
					total=CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("total")));//+foTotal+goTotal;
				
		         }
			objValue.setNet_amount(total);
			
		
			
	
		}
	}catch(Exception e){
		e.printStackTrace();
	}
		return objGeneralInvoiceBean;
	}
	
	private boolean savePurchaseInvoiceDetailSeparteCHA(PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean, String userId,String invoiceNo) {
		  boolean isSuccess =false;
					try {
	  double totalBCamount =0.0;
	  double totalTCamount =0.0;
	  
	  int iPinDtl = jdbcTemplate.update(PurchaseInvoiceQueryUtil.SAVE_PURCHASE_INVOICE_DTL_TEMP_CA_PIN,
				new Object[] {invoiceNo, objPurchaseInvoiceDetailBean.getAccountHeadCode(),
						objPurchaseInvoiceDetailBean.getShortDetail(), objPurchaseInvoiceDetailBean.getCurrency(),
						objPurchaseInvoiceDetailBean.getExchangeRate(), objPurchaseInvoiceDetailBean.getBcAmount(),
						objPurchaseInvoiceDetailBean.getTcAmount(),// objPurchaseInvoiceDetailBean.getDepartmentCode(),
						null,objPurchaseInvoiceDetailBean.getVesselCode(), objPurchaseInvoiceDetailBean.getVoyageCode(),
						objPurchaseInvoiceDetailBean.getSectorCode(), objPurchaseInvoiceDetailBean.getSubGrpCode(),
						objPurchaseInvoiceDetailBean.getSiNo(), objPurchaseInvoiceDetailBean.getSubAccountCode(),null,null,null,null,null,null,objPurchaseInvoiceDetailBean.getCompanyCode(),null,null,null,null,null,null,null,
//						objPurchaseInvoiceDetailBean.getEmployeeCode(), objPurchaseInvoiceDetailBean.getPortCode(),
//						objPurchaseInvoiceDetailBean.getAgentCode(), objPurchaseInvoiceDetailBean.getCountryCode(),
//						objPurchaseInvoiceDetailBean.getCustomerCode(), objPurchaseInvoiceDetailBean.getSupplierCode(),
//						objPurchaseInvoiceDetailBean.getDesignationCode(), objPurchaseInvoiceDetailBean.getCompanyCode(),
//						objPurchaseInvoiceDetailBean.getCostCenter(), objPurchaseInvoiceDetailBean.getQuantityGO(),
//						objPurchaseInvoiceDetailBean.getQuantityFO(), objPurchaseInvoiceDetailBean.getPortSequence(),
//						objPurchaseInvoiceListBean.getRefNo(),objPurchaseInvoiceDetailBean.getAssetCode(),
						objPurchaseInvoiceDetailBean.getFromDate(),objPurchaseInvoiceDetailBean.getToDate()});
		
							if(iPinDtl>0){
								isSuccess = true; 
								
							 	UserLog userLog = userlogDao.userLogForInsert(objPurchaseInvoiceDetailBean, invoiceNo, userId);
								auditLogDao.auditLogForInsert(objPurchaseInvoiceDetailBean, userLog, null); 
							}
						}
						  catch (Exception e) {
							e.printStackTrace();
						}	 
							 
						return isSuccess;
		}
	
	@Override
	public VesselApprovalResultBean updateCharterHireStmtBeanRdlvry(VesselMasterBean objVesselMasterBean){
		VesselApprovalResultBean rsbean = new VesselApprovalResultBean();
		rsbean.setSuccess(false);
		try{
			String status = "";
			if(objVesselMasterBean.getRedelivered()){
				status = "Y";
				jdbcTemplate.update(VesselApprovalQueryUtil.UPDATE_VSL_APPRVL_RDLVRY,
						new Object[] {status,objVesselMasterBean.getRedeliveredDate() ,objVesselMasterBean.getVesselApprovalId() });
			}else{
				status = "N";
				jdbcTemplate.update(VesselApprovalQueryUtil.UPDATE_VSL_APPRVL_RDLVRY_rtbck,
						new Object[] {status,objVesselMasterBean.getReturnBackDate() ,objVesselMasterBean.getVesselApprovalId() });
			}
			rsbean.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsbean;
	}

	@Override
	public boolean updateVesselDetailBean(VesselMasterBean objVesselMasterBean) throws Exception {		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String modifiedby = userDetails.getUserId();
		boolean isSuccess = false;		
		int i=0;
		try {
			if (objVesselMasterBean.getIsFlag().equalsIgnoreCase("Owned - MARSALINER")) {
				objVesselMasterBean.setIsFlag("S");
			}
			if (objVesselMasterBean.getIsFlag().equalsIgnoreCase("Owned - Chartered out")) {
				objVesselMasterBean.setIsFlag("O");
			}

			if (objVesselMasterBean.getIsFlag().equalsIgnoreCase("Chartered - MARSALINER")) {
				objVesselMasterBean.setIsFlag("C");
			}
			
			if (objVesselMasterBean.getIsFlag().equalsIgnoreCase("Chartered - JV")) {
				objVesselMasterBean.setIsFlag("J");
			}

			if (objVesselMasterBean.getIsFlag().equalsIgnoreCase("Third Party")) {
				objVesselMasterBean.setIsFlag("T");
			}

			if (objVesselMasterBean.getIsFlag().equalsIgnoreCase("Owners Trading")) {
				objVesselMasterBean.setIsFlag("R");
			}

			if (objVesselMasterBean.getIsFlag().equalsIgnoreCase("Owners - ThirdParty")) {
				objVesselMasterBean.setIsFlag("U");
			}

			i = jdbcTemplate.update(VesselApprovalQueryUtil.UPDATE_VESSEL_DETAIL_APPPRVL,
					new Object[] { objVesselMasterBean.getBreadth(), objVesselMasterBean.getBuilt(), objVesselMasterBean.getCallSign(), objVesselMasterBean.getCls(),
							objVesselMasterBean.getCraneCapacity(), objVesselMasterBean.getDwt(), objVesselMasterBean.getEffectiveTeus(),
							objVesselMasterBean.getFlagOfficialNumber(),
							objVesselMasterBean.getFomeCons8Kts(), objVesselMasterBean.getFomeCons9Kts(), 
							objVesselMasterBean.getFomeCons10Kts(), objVesselMasterBean.getFomeCons11Kts(),
							objVesselMasterBean.getFomeCons12Kts(), objVesselMasterBean.getFomeCons13Kts(),
							objVesselMasterBean.getFomeCons14Kts(), objVesselMasterBean.getFomeCons15Kts(), objVesselMasterBean.getFomeCons16Kts(),
							objVesselMasterBean.getFomeCons17Kts(), 
							objVesselMasterBean.getFomeCons18Kts(), objVesselMasterBean.getFoPortCons8Kts(), objVesselMasterBean.getFoPortCons9Kts(),
			                objVesselMasterBean.getFoPortCons10Kts(), objVesselMasterBean.getFoPortCons11Kts(), objVesselMasterBean.getFoPortCons12Kts(),
			                objVesselMasterBean.getFoPortCons13Kts(), objVesselMasterBean.getFoPortCons14Kts(), objVesselMasterBean.getFoPortCons15Kts(),
			                objVesselMasterBean.getFoPortCons16Kts(), objVesselMasterBean.getFoPortCons17Kts(), objVesselMasterBean.getFoPortCons18Kts(),
							objVesselMasterBean.getFoType(), objVesselMasterBean.getFuelOilCst(), objVesselMasterBean.getFreshWaterCapacity(),
							objVesselMasterBean.getGearedString(), objVesselMasterBean.getGrtNrt(), objVesselMasterBean.getHighCubeLoad(), objVesselMasterBean.getImoNumber(),
							objVesselMasterBean.getLoaLbpM(), objVesselMasterBean.getMgoConsPort(), objVesselMasterBean.getMgoConsSea(), objVesselMasterBean.getNominalTeus(),
							objVesselMasterBean.getNoOfCrew(), objVesselMasterBean.getNoOfCranes(), objVesselMasterBean.getOwner(), objVesselMasterBean.getPerAuxConsSea(),
							objVesselMasterBean.getPerReeferConsPort(), objVesselMasterBean.getPerReeferConsSea(), objVesselMasterBean.getPortConsIdling(),
							objVesselMasterBean.getPortConsWithoutCranes(), objVesselMasterBean.getPortConsWithCranes(), objVesselMasterBean.getReeferCapacity(),
							objVesselMasterBean.getRegistry(), objVesselMasterBean.getSatcNo(), objVesselMasterBean.getStatus(), objVesselMasterBean.getSummerDwtDraft(),
							objVesselMasterBean.getSwlOfCapacity(), objVesselMasterBean.getVesselSpeed(), objVesselMasterBean.getMobNo(), objVesselMasterBean.getNetRegdTonnage(),
							objVesselMasterBean.getIsFlag(), objVesselMasterBean.getCompany(),userDetails.getUserId(),
							objVesselMasterBean.getServiceSpeed(),objVesselMasterBean.getMaxBunkerCapacity(),objVesselMasterBean.getTradingLimits(),
							objVesselMasterBean.getInsuredValue(),objVesselMasterBean.getOwnersPIClub(),objVesselMasterBean.getCharterersPIClub(),
							objVesselMasterBean.getShipbroker(),objVesselMasterBean.getAgreementPlace(),objVesselMasterBean.getAgreementDate(),		
							objVesselMasterBean.getBunkerPriceDelivery(),
							objVesselMasterBean.getBunkerPriceRedelivery(),

							objVesselMasterBean.getPlaceOfDelivery(),
							objVesselMasterBean.getPlaceOfRedelivery(),

							objVesselMasterBean.getEarliestDateDelivery(),
							objVesselMasterBean.getLatestDateDelivery(),

							objVesselMasterBean.getPeriodOfCharter(),
							objVesselMasterBean.getRateOfHire(),
							objVesselMasterBean.getGeneralAverage(),
							objVesselMasterBean.getLawArbitration(),
							objVesselMasterBean.getBrokerageCommision(),
							objVesselMasterBean.getVesselApprovalId() });
			
			i = jdbcTemplate.update(VesselApprovalQueryUtil.UPDATE_VESSEL_MASTER_EDIT,
					new Object[] { 
							
							objVesselMasterBean.getIsFlag(),objVesselMasterBean.getImoNumber(),objVesselMasterBean.getBuilt(),objVesselMasterBean.getGrtNrt(),objVesselMasterBean.getNoOfCrew(),
							objVesselMasterBean.getFoType(),objVesselMasterBean.getFuelOilCst(),objVesselMasterBean.getCraneCapacity(),objVesselMasterBean.getDwt(),objVesselMasterBean.getRegistry(),objVesselMasterBean.getNominalTeus(),
							objVesselMasterBean.getSatcNo(),objVesselMasterBean.getNetRegdTonnage(),objVesselMasterBean.getPerAuxConsSea(),objVesselMasterBean.getLoaLbpM(),objVesselMasterBean.getFlagOfficialNumber(),
							objVesselMasterBean.getFreshWaterCapacity(),objVesselMasterBean.getGearedString(),objVesselMasterBean.getCallSign(),
							objVesselMasterBean.getFomeCons8Kts(), objVesselMasterBean.getFomeCons9Kts(), objVesselMasterBean.getFomeCons10Kts(), objVesselMasterBean.getFomeCons11Kts(),
							objVesselMasterBean.getFomeCons12Kts(),
							objVesselMasterBean.getFomeCons13Kts(),objVesselMasterBean.getFomeCons14Kts(),objVesselMasterBean.getFomeCons15Kts(),objVesselMasterBean.getFomeCons16Kts(),
							objVesselMasterBean.getFomeCons17Kts(),
							objVesselMasterBean.getFomeCons18Kts(), objVesselMasterBean.getFoPortCons8Kts(), objVesselMasterBean.getFoPortCons9Kts(),
			                objVesselMasterBean.getFoPortCons10Kts(), objVesselMasterBean.getFoPortCons11Kts(), objVesselMasterBean.getFoPortCons12Kts(),
			                objVesselMasterBean.getFoPortCons13Kts(), objVesselMasterBean.getFoPortCons14Kts(), objVesselMasterBean.getFoPortCons15Kts(),
			                objVesselMasterBean.getFoPortCons16Kts(), objVesselMasterBean.getFoPortCons17Kts(), objVesselMasterBean.getFoPortCons18Kts(),
							objVesselMasterBean.getNoOfCranes(),objVesselMasterBean.getPortConsWithCranes(),objVesselMasterBean.getPortConsWithoutCranes(),
							objVesselMasterBean.getHighCubeLoad(),objVesselMasterBean.getPerReeferConsSea(),objVesselMasterBean.getPerReeferConsPort(),objVesselMasterBean.getMobNo(),objVesselMasterBean.getEffectiveTeus(),
							userDetails.getUserId(),objVesselMasterBean.getVesselCode()});
			
			
			if (i > 0) {
				isSuccess = true;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public List<VAInsuranceBean> getInsuranceList(int limit, int offset) throws CustomException {
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			List<VAInsuranceBean> lEmpmasterBean = jdbcTemplate.query(VesselApprovalQueryUtil.get_insurance_details, new BeanPropertyRowMapper<>(
					VAInsuranceBean.class));
			return lEmpmasterBean;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
		}
	}

	@Override
	public VesselApprovalResultBean vesselCodeModify(VesselMasterBean objVesselMasterBean) {
		VesselApprovalResultBean rsbean = new VesselApprovalResultBean();

		int i = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			i = jdbcTemplate.update(VesselApprovalQueryUtil.UPDATE_VESSEL_MASTER, new Object[] { 
		            objVesselMasterBean.getBreadth(), objVesselMasterBean.getBuilt(), objVesselMasterBean.getCallSign(), // 1-3
		            objVesselMasterBean.getCls(), objVesselMasterBean.getCraneCapacity(), objVesselMasterBean.getDwt(), // 4-6
		            objVesselMasterBean.getEffectiveTeus(), objVesselMasterBean.getFlagOfficialNumber(), // 7-8
		            objVesselMasterBean.getFomeCons8Kts(), objVesselMasterBean.getFomeCons9Kts(), // 9-10
		            objVesselMasterBean.getFomeCons10Kts(), objVesselMasterBean.getFomeCons11Kts(), // 11-12
		            objVesselMasterBean.getFomeCons12Kts(), objVesselMasterBean.getFomeCons13Kts(), // 13-14
		            objVesselMasterBean.getFomeCons14Kts(), objVesselMasterBean.getFomeCons15Kts(), // 15-16
		            objVesselMasterBean.getFomeCons16Kts(), objVesselMasterBean.getFomeCons17Kts(), // 17-18
		            objVesselMasterBean.getFomeCons18Kts(), objVesselMasterBean.getFoPortCons8Kts(), // 19-20
		            objVesselMasterBean.getFoPortCons9Kts(), objVesselMasterBean.getFoPortCons10Kts(), // 21-22
		            objVesselMasterBean.getFoPortCons11Kts(), objVesselMasterBean.getFoPortCons12Kts(), // 23-24
		            objVesselMasterBean.getFoPortCons13Kts(), objVesselMasterBean.getFoPortCons14Kts(), // 25-26
		            objVesselMasterBean.getFoPortCons15Kts(), objVesselMasterBean.getFoPortCons16Kts(), // 27-28
		            objVesselMasterBean.getFoPortCons17Kts(), objVesselMasterBean.getFoPortCons18Kts(), // 29-30
		            objVesselMasterBean.getFoType(), objVesselMasterBean.getFuelOilCst(), // 31-32
		            objVesselMasterBean.getFreshWaterCapacity(), objVesselMasterBean.getGearedString(), // 33-34
		            objVesselMasterBean.getGrtNrt(), objVesselMasterBean.getHighCubeLoad(), // 35-36
		            objVesselMasterBean.getImoNumber(), objVesselMasterBean.getLoaLbpM(), // 37-38
		            objVesselMasterBean.getMgoConsPort(), objVesselMasterBean.getMgoConsSea(), // 39-40
		            objVesselMasterBean.getNominalTeus(), objVesselMasterBean.getNoOfCrew(), // 41-42
		            objVesselMasterBean.getNoOfCranes(), objVesselMasterBean.getOwner(), // 43-44
		            objVesselMasterBean.getPerAuxConsSea(), objVesselMasterBean.getPerReeferConsPort(), // 45-46
		            objVesselMasterBean.getPerReeferConsSea(), objVesselMasterBean.getPortConsIdling(), // 47-48
		            objVesselMasterBean.getPortConsWithoutCranes(), objVesselMasterBean.getPortConsWithCranes(), // 49-50
		            objVesselMasterBean.getReeferCapacity(), objVesselMasterBean.getRegistry(), // 51-52
		            objVesselMasterBean.getSatcNo(), objVesselMasterBean.getStatus(), // 53-54
		            objVesselMasterBean.getSummerDwtDraft(), objVesselMasterBean.getSwlOfCapacity(), // 55-56
		            objVesselMasterBean.getVesselCode().trim().toUpperCase(), objVesselMasterBean.getVesselSpeed(), // 57-58
		            objVesselMasterBean.getMobNo(), objVesselMasterBean.getNetRegdTonnage(), // 59-60
		            objVesselMasterBean.getIsFlag(), objVesselMasterBean.getCompany(), // 61-62
		            userDetails.getUserId(), userDetails.getUserId(), // 63-64
		            objVesselMasterBean.getVesselApprovalId() // 65
		        });
			
			int	k = jdbcTemplate.update(VesselApprovalQueryUtil.UPDATE_VESSEL_MASTER_CODE,new Object[]{objVesselMasterBean.getVesselCode().trim().toUpperCase(),objVesselMasterBean.getVesselApprovalId()});
			if (i > 0) {
				rsbean.setSuccess(true);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return rsbean;
	}

	
	
	@Override
	public boolean getVessel(VesselMasterBean objVesselMasterBean) {
		boolean isAdded = false;
		
		try {
			isAdded = jdbcTemplate.queryForObject(VesselApprovalQueryUtil.checkveselname,
					new Object[] { objVesselMasterBean.getVesselName().trim().toUpperCase(), objVesselMasterBean.getVesselCode().trim().toUpperCase() },Boolean.class);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return isAdded;
	}
	

	
	@Override
	public VesselApprovalPrintBean getPrintDetails(String charterHireNo, Integer rowNo) {
		VesselApprovalPrintBean wholeBean = new VesselApprovalPrintBean();
		
		try {
			List<VACharterHireStmtBean> alVACharterHireStmtBean = new ArrayList<>();
			alVACharterHireStmtBean = jdbcTemplate.query(VesselApprovalQueryUtil.GET_CHARTER_HIRE_Stmt_Report,
					new Object[] { charterHireNo }, new BeanPropertyRowMapper<>(VACharterHireStmtBean.class));
			
			String datequery = "select to_char(charter_From_Period,'dd/mm/yyyy') as datee from charterhire_statement where charterStmtCode::int= " + charterHireNo;
			List<Map<String, Object>> ro = jdbcTemplate.queryForList(datequery);
			String date = "";

			for (Map<String, Object> values : ro) {
				date = values.get("datee").toString();
				
			}
			wholeBean.setDate(date);

//			String split = "";
			int rowCount = 0;
			for (VACharterHireStmtBean objValue : alVACharterHireStmtBean) {

				String ownVessels[] = { "SIMA PERFECT", "SIMA PRESTIGE", "SIMA PRIDE", "CAPT. KATTELMANN", "SIMA SADAF", "SIMA SAPPHIRE", "SIMA SAHBA", "SIMA GENESIS",
						"SIMA GISELLE", "RUBY" };
				String Address1 = "";
				String Address2 = "";
				String Address3 = "";
				String billto = "";
				String vesselName = jdbcTemplate.queryForObject(CharterHireMasterQueryUtil.getVesselName, new Object[] { objValue.getCharterHireCode() }, String.class);

				wholeBean.setVesselName(vesselName);
				if (Arrays.asList(ownVessels).contains(vesselName.toUpperCase())) {

					Address2 = " 79 Anson Road #10-05 Singapore 079906, Contact no.: (65) 6223 3859 ";
					Address3 = " Correspondence Address: P.O. Box 23743, Dubai, U.A.E. Tel: 397 6222 Fax 397 6600 ";

					if ("SIMA PERFECT".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Perfect Navigation Pte.ltd ";
						billto = " Cosco ";
					} else if ("SIMA PRESTIGE".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Prime Navigation Pte.ltd ";
						billto = "  ";
					} else if ("SIMA PRIDE".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Pride Navigation Pte.ltd ";
						billto = " Marsa Liner Shipping LLC ";
					} else if ("CAPT. KATTELMANN".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Sapphire Navigation Pte.ltd ";
						billto = " Adnatco ";
					} else if ("SIMA SADAF".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Greatlakes Navigation Pte.ltd ";
						billto = " MOL  ";
					} else if ("SIMA SAPPHIRE".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Sapphire Navigation Pte.ltd ";
						billto = "  ";
					} else if ("SIMA SAHBA".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Greatlakes Navigation Pte.ltd ";
						billto = " Adnatco ";
					} else if ("SIMA GENESIS".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Genesis Navigation Pte.ltd ";
						billto = " Marsa Shipping pte. Ltd ";
					} else if ("SIMA GISELLE".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Giselle Navigation Pte.ltd ";
						billto = " Marsa Shipping pte. Ltd ";
					} else if ("RUBY".equalsIgnoreCase(vesselName.toUpperCase())) {
						Address1 = " Marsa Shipping pte. Ltd ";
						billto = " Marsa Liner Shipping LLC ";
					}

				} else {
					Address1 = " Marsa Liner Shipping LLC ";
					Address2 = " P.O. Box 5216,  Panama City, Panama. ";
					Address3 = " Correspondence Address:  P.O. Box 23743, Dubai, U.A.E.  Tel: +971 4 366 3838  Fax: +971 4 452 2249 ";
				}
				wholeBean.setAddress1(Address1);
				wholeBean.setAddress2(Address2);
				wholeBean.setAddress3(Address3);

				if (Arrays.asList(ownVessels).contains(vesselName.toUpperCase())) {
					wholeBean.setBillto(billto);
				}

				wholeBean.setSrNo(rowNo);
				
				List<Map<String, Object>> rows = null;
				String splitCharterNo = "";

				splitCharterNo = jdbcTemplate.queryForObject(CharterHireMasterQueryUtil.get_split_chrt_no, new Object[] { objValue.getCharterHireCode(), charterHireNo }, String.class);

				rows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sgetPeriodValuesSPlit_new, new Object[] { objValue.getCharterHireCode(),splitCharterNo });

				String othersUsed = "";

				int i = rowCount++;
				for (Map<String, Object> values : rows) {
					othersUsed = othersUsed + "," + values.get("othersUsed").toString().trim();
					wholeBean.setFromDate(values.get("charter_From_Period").toString());
					wholeBean.setToDate(values.get("charter_To_Period").toString());
					wholeBean.setDays(values.get("days").toString());
					wholeBean.setPerDayUSD(CommonUtil.round(convertStringToDouble(String.valueOf(values.get("chartAmt"))),2));
					wholeBean.setCharterAmount(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("CHARTER_AMOUNT"))),2));
				}


				rows = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sget_com_amt, new Object[] { objValue.getCharterHireCode(),splitCharterNo });
				
				for (Map<String, Object> values : rows) {
					double addComm = (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("add_comm"))),2))*-1;
					wholeBean.setAddCommission(addComm);
				}				

				List<Map<String, Object>> rows4 = null;

				rows4 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetCommLashingWithSplit_new, new Object[] { objValue.getCharterHireCode(),splitCharterNo });
				int slno = 0;
				for (Map<String, Object> values : rows4) {
					wholeBean.setCommunication(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("communication"))),2));
					wholeBean.setEntertainment(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("entertainment"))),2));
					wholeBean.setVictualing(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("victualing"))),2));
					wholeBean.setLashing(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("lashing"))),2));
					wholeBean.setLs1(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("ls1"))),2));
					wholeBean.setLs2(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("ls2"))),2));
					wholeBean.setSurvey(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("survey"))),2));
					wholeBean.setOffhireBunker(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("offhire_bunker"))),2));
					wholeBean.setMiscAgency(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("misc_agency"))),2));
				}
				
				rows4 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.get_other_expense_dtl, new Object[] { objValue.getCharterHireCode(),splitCharterNo });
				String subheading = ""; 
				Double othgrpTotal =0.0;
				List<VesselApprovalPrintBean> listOtherExpBean = new ArrayList<>();
				if(rows4!=null && rows4.size()>0){
					for (Map<String, Object> values : rows4) {
						VesselApprovalPrintBean wholeBeanInner = new VesselApprovalPrintBean();
						if(!subheading.equals(String.valueOf(values.get("expenses")).split("-")[0])){
							wholeBeanInner.setOtherExpensesTypePart(String.valueOf(values.get("expenses")).split("-")[0]);
							wholeBeanInner.setOtherExpensesType(String.valueOf(values.get("expenses")));
							
							wholeBeanInner.setOtherExpensesAmountPart(0.0);
							wholeBeanInner.setOtherExpensesAmount(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("amount"))),2));
						}else{
							wholeBeanInner.setOtherExpensesType(String.valueOf(values.get("expenses")));
							
							wholeBeanInner.setOtherExpensesAmount(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("amount"))),2));
						}
						listOtherExpBean.add(wholeBeanInner);
					}
				}
				wholeBean.setOtherExpensesList(listOtherExpBean);

				rows4 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.get_owner_other_expense_dtl, new Object[] { objValue.getCharterHireCode(),splitCharterNo });
				subheading = ""; 
				othgrpTotal =0.0;
				List<VesselApprovalPrintBean> listOwnerExpBean = new ArrayList<>();
				if(rows4!=null && rows4.size()>0){
					for (Map<String, Object> values : rows4) {
						VesselApprovalPrintBean wholeBeanInner = new VesselApprovalPrintBean();
						if(!subheading.equals(String.valueOf(values.get("owner_expenses")).split("-")[0])){
							wholeBeanInner.setOtherExpensesTypePart(String.valueOf(values.get("owner_expenses")).split("-")[0]);
							wholeBeanInner.setOtherExpensesType(String.valueOf(values.get("owner_expenses")));
							
							wholeBeanInner.setOtherExpensesAmountPart(0.0);
							wholeBeanInner.setOtherExpensesAmount((CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("owner_amount"))),2))*-1);
							
						}else{
							wholeBeanInner.setOtherExpensesType(String.valueOf(values.get("owner_expenses")));
							
							wholeBeanInner.setOtherExpensesAmount((CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("owner_amount"))),2))*-1);
						}
						listOwnerExpBean.add(wholeBeanInner);
					}
				}
				wholeBean.setOwnerExpensesList(listOwnerExpBean);
				
				String join = "";
				if (othersUsed.matches(",|,,")) {
					othersUsed = "0";
				}

				if (othersUsed.replaceFirst("^,", "").contains(",")) {
					ArrayList<String> strList = new ArrayList<>();
					for (String k : othersUsed.replaceFirst("^,", "").split(","))
						strList.add("'" + k + "'");
					StringBuilder result = new StringBuilder();
					for (String val : strList) {
						result.append(val);
						result.append(",");
					}
					join = result.substring(0, result.length() - 1);
				} else {
					join = othersUsed.replaceFirst("^,", "").trim();
				}

				if ("".equalsIgnoreCase(join)) {
					join = "'0'";
				}

				String sgetOtherUsedDet = "select insurance_id,type,amount from VESSEL_APPROVAL_INSURANCE where insurance_id in (" + join + ") ";
				System.out.println("query : " + sgetOtherUsedDet);
				List<Map<String, Object>> rows1 = jdbcTemplate.queryForList(sgetOtherUsedDet);

				for (Map<String, Object> values : rows1) {
					wholeBean.setInsuranceType(values.get("type").toString());
					wholeBean.setInsuranceTotal(CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("amount"))),2));
				}

				double foTotal = 0.0;
				double goTotal = 0.0;
				double others = 0.0;
				if (objValue.getSrno() != null  && objValue.getSrno().equals("1") ) {

					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.getBunkerValues, new Object[] { objValue.getCharterHireCode() });

					for (Map<String, Object> values : rows2) {

						String fovalues = " FO : " + String.valueOf(values.get("fo_qty")) + " mt * USD " + String.valueOf(values.get("fo_price"));

						double foTotalVal = (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("fo_total"))),2));
						wholeBean.setFoType(fovalues);
						wholeBean.setFoTotal(foTotal);
						foTotal = CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("fo_total")));

						String govalues = " GO : " + String.valueOf(values.get("go_qty")) + " mt * USD " + String.valueOf(values.get("go_price"));

						double goTotalVal = (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("go_total"))),2));
						wholeBean.setGoType(govalues);
						wholeBean.setGoTotal(goTotalVal);
						goTotal = CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("go_total")));
					}
					++i;
				} else {
					List<Map<String, Object>> rows2 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.getOtherValue, new Object[] { charterHireNo });

					for (Map<String, Object> values : rows2) {

						others = (CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("other"))),2));
						wholeBean.setOtherType("Others");
						wholeBean.setOther(others);

					}
					++i;

				}
				Integer tmpfinalrowcount = i;
				++i;
				Integer totalcellvalueCount = i+1;

				List<Map<String, Object>> rows3 = null;

//				if ("".equalsIgnoreCase(checkNullString(split)) || checkNullString(split).isEmpty()) {
//				rows3 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetTotal, new Object[] { stmtCode ,stmtCode,stmtCode,stmtCode,stmtCode});
//				} else {
					rows3 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetTotalWithSplit_new, new Object[] {  objValue.getCharterHireCode(),splitCharterNo   });
//				}

				double total = 0.0;

				for (Map<String, Object> values : rows3) {
					if (objValue.getSrno()  != null  && objValue.getSrno().equals("1")) {
						total = CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("total"))),2);// +foTotal+goTotal;
					} else {
						total = CommonUtil.round(CommonExcelUtils.convertStringToDouble(String.valueOf(values.get("total"))),2);// +others;
					}

					double totalOut = (CommonUtil.round(total,2));

				}
				wholeBean.setTotal(total);
				
				Integer Bankcount = i+1;
				
				List<Map<String, Object>> rows5 = jdbcTemplate.queryForList(VesselApprovalQueryUtil.sGetbankDet, new Object[] { charterHireNo });
				for (Map<String, Object> values : rows5) {
					
					String Bank_details = "";
					Bank_details = values.get("OWNR_BANK_DETAILS").toString().replaceAll("\\s\\s\\s+", ",").trim();
					System.out.println(Bank_details);

					StringBuilder sb = new StringBuilder();
					if (Bank_details.contains(",")) {
						String[] bankDt = Bank_details.split("\\n");
						wholeBean.setBankDetailList(bankDt);

						for (String dt : bankDt) {
							String inte = dt;
						}
					} else {
						String bankDetail = Bank_details;
					}
					wholeBean.setBankDetails(Bank_details);
				}
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}

		return wholeBean;
	}

}

