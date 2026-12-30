package com.feedertech.master.service;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Timestamp;
import java.sql.Types;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

import javax.sql.DataSource;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.Integration.GFSVoyageIntegrationDAO;
import com.feedertech.master.port.PortMasterMsgUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class ServiceMasterDAOImpl implements ServiceMasterDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(ServiceMasterDAOImpl.class);

	@Autowired
	DataSource dataSource;

	@Autowired
	NamedParameterJdbcTemplate namedParameterJdbcTemplate;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;
	
	

	
	@Override
	public List<ServiceMasterBean> getServiceMasterList() {
		List<ServiceMasterBean> lServiceMasterBean = new ArrayList<>();

		try {

			lServiceMasterBean = jdbcTemplate.query(ServiceMasterQueryUtil.sViewServiceMasterDetails, new BeanPropertyRowMapper<>(
					ServiceMasterBean.class));
			
			try {
				ServiceMasterBean beanLog = new ServiceMasterBean();
				auditLogDao.auditLogForInsertList(beanLog, "", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lServiceMasterBean;
	}

	@Override
	public ServiceMasterResultBean getCompanyLocation() {

		ServiceMasterResultBean objResultBean = new ServiceMasterResultBean();
		List<ServiceMasterBean> objCompanyLst = new ArrayList<>();
		List<ServiceMasterTableDetail> objPortTransmit = new ArrayList<>();
		try {
			objCompanyLst = jdbcTemplate.query(ServiceMasterQueryUtil.sCompanyLocationDropDown, new BeanPropertyRowMapper<>(
					ServiceMasterBean.class));
			objResultBean.setObjCompanyInfo(objCompanyLst);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSector", e);
		}

		try {
			objPortTransmit = jdbcTemplate.query(ServiceMasterQueryUtil.sPortDropDown, new BeanPropertyRowMapper<>(
					ServiceMasterTableDetail.class));
			objResultBean.setObjPortTransmitInfo(objPortTransmit);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSector", e);
		}

		return objResultBean;
	}

	@Override
	public ServiceMasterResultBean getportforEdit(String sectorCode) {

		ServiceMasterResultBean objResultBean = new ServiceMasterResultBean();
		List<ServiceMasterTableDetail> objPortTransmit = new ArrayList<>();
				try {
			objPortTransmit = jdbcTemplate.query(ServiceMasterQueryUtil.sPortDropDownforEdit, new Object[] { sectorCode }, new BeanPropertyRowMapper<>(
					ServiceMasterTableDetail.class));
			objResultBean.setObjPortTransmitInfo(objPortTransmit);

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getSector", e);
		}

		return objResultBean;
	}

	@SuppressWarnings("deprecation")
	@Override
	public ServiceMasterBean addServiceMaster(ServiceMasterResultBean objServiceMasterResultBean,String userId) throws Exception {
		ServiceMasterBean res = new ServiceMasterBean();
		// TODO Auto-generated method stub
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		List<ServiceMasterTableDetail> objDetailData = objServiceMasterResultBean.getObjPortTransmitInfo();
		ServiceMasterBean objHeaderData = objServiceMasterResultBean.getCompanyInfoHeader();
		String sectorCode = objHeaderData.getSectorCode().trim().toUpperCase();
		String commenceDate = objHeaderData.getCommenceDate();
		String completionDate = objHeaderData.getCompletionDate();
		
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		java.sql.Timestamp timeStampDate2 = null;
		java.sql.Timestamp timeStampDate3=null;
		if (commenceDate != "") {
			Date date = formatter.parse(commenceDate);
			timeStampDate2 = new Timestamp(date.getTime());

		}
		if (completionDate != "") {
			Date date2 = formatter.parse(completionDate);
			timeStampDate3 = new Timestamp(date2.getTime());

		}
		try {
			String message = "";
					for(int i = 0; i < objDetailData.size(); i++){
						for(int l = i+1; l < objDetailData.size(); l++){
							if(objDetailData.get(i).getPortCode().equals(objDetailData.get(l).getPortCode()) &&
									objDetailData.get(i).getTranshipmentHub().equals(objDetailData.get(l).getTranshipmentHub()) &&
									objDetailData.get(i).getLegDescription().equals(objDetailData.get(l).getLegDescription()))
								message += (i+1) + " and " +(l+1)+" Line's has repeation of port,hub and description combination.<br>";
						}
					}
					res.setSuccess(isSuccess);
					res.setMessage(message);

			if(message.equals("")){
			Map<String, Object> hashMap = new HashMap<>();

			hashMap.put("sectorCode", objHeaderData.getSectorCode().trim().toUpperCase());
			hashMap.put("sectorName", objHeaderData.getSectorName().trim().toUpperCase());
			hashMap.put("sectorSlnoNumber", generateSerialNumber());
			hashMap.put("operationSince", objHeaderData.getOperationSince());
			hashMap.put("eqmtCntrlEnable", objHeaderData.getEqmtCntrlEnable());
			hashMap.put("createdBy", userId);
			hashMap.put("isActive", objHeaderData.getIsActive());
			hashMap.put("timeStampcommenceDate", timeStampDate2);
			hashMap.put("timeStampcompletionDate", timeStampDate3);
			hashMap.put("companyCode", objHeaderData.getCompanyCode());
			hashMap.put("malaysiaSector", objHeaderData.getMalaysia_sector());

			int i = jdbcTemplate.queryForInt(ServiceMasterQueryUtil.sCheckServiceCodeAdd, new Object[] { objHeaderData.getSectorName() });

			if (i == 0) {

				namedParameterJdbcTemplate.update(ServiceMasterQueryUtil.sAddServiceMaster, hashMap);
				UserLog userLog = userlogDao.userLogForInsert(objHeaderData, objHeaderData.getSectorCode().trim().toUpperCase(), userDetails.getUserId());
				auditLogDao.auditLogForInsert(objHeaderData, userLog, null);
				isSuccess = true;
			}else{
				message ="Service Master already exists";
			}
			if(isSuccess){
				for (i = 0; i < objDetailData.size(); i++) {
					if(CommonExcelUtils.isEmpty(objDetailData.get(i).getPortCode()))
						continue;
					int sno = i + 1;
					String toPort = null;
					if (sno < objDetailData.size()) {
						toPort = (objDetailData.get(i + 1)).getPortCode();
					}

					Map<String, Object> hashMapDetail = new HashMap<>();

					hashMapDetail.put("sectorCode", sectorCode);
					hashMapDetail.put("portCode", objDetailData.get(i).getPortCode());
					hashMapDetail.put("transhipmentHub", objDetailData.get(i).getTranshipmentHub());
					hashMapDetail.put("legDescription", objDetailData.get(i).getLegDescription());
					hashMapDetail.put("sno", sno);
					hashMapDetail.put("toPort", toPort);
					hashMapDetail.put("berthHour", objDetailData.get(i).getBerthHour());
					hashMapDetail.put("berthMin", objDetailData.get(i).getBerthMin());
					hashMapDetail.put("stayHour", objDetailData.get(i).getStayHour());
					hashMapDetail.put("stayMin", objDetailData.get(i).getStayMin());
					hashMapDetail.put("steamingHour", objDetailData.get(i).getSteamingHour());
					hashMapDetail.put("steamingMin", objDetailData.get(i).getSteamingMin());
					hashMapDetail.put("distance", objDetailData.get(i).getDistance());
					hashMapDetail.put("speed", objDetailData.get(i).getSpeed());
					hashMapDetail.put("out", objDetailData.get(i).getOutValue());
					hashMapDetail.put("zone", objDetailData.get(i).getZoneValue());
					hashMapDetail.put("windowday", objDetailData.get(i).getWindowDay());
					hashMapDetail.put("windowtoday", objDetailData.get(i).getWindowToDay());
					hashMapDetail.put("windowfromdate", objDetailData.get(i).getFromDate() );
					hashMapDetail.put("windowtodate", objDetailData.get(i).getToDate());
					
					int j = jdbcTemplate
							.queryForInt(ServiceMasterQueryUtil.sCheckServiceMasterDetail, new Object[] { sectorCode,
									objDetailData.get(i).getPortCode(), objDetailData.get(i).getTranshipmentHub(),
									objDetailData.get(i).getLegDescription() });
					if (j == 0) {

						namedParameterJdbcTemplate.update(ServiceMasterQueryUtil.sAddServiceMasterDeatil, hashMapDetail);
						UserLog userLog = userlogDao.userLogForInsert(objDetailData.get(i), sectorCode, userDetails.getUserId());
						auditLogDao.auditLogForInsert(objDetailData.get(i), userLog, null);
						isSuccess = true;
					}
			} 
				
				
			}
			res.setSuccess(isSuccess);
			res.setMessage(message);

		}
		}catch (DataAccessException e) {
			//LOGGER.error("Error in addServiceMaster", e);
			throw new CustomException(ServiceMasterMsgUtil.ERROR_LIST);
		}

		try {
			
		
		}catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in addServiceMasterDetail", e);
			throw new CustomException(ServiceMasterMsgUtil.ERROR_LIST);
		}

		return res;
	}

	public int generateSerialNumber() throws CustomException {
		int serialNumber;

		try {

			Map slNumber = jdbcTemplate.queryForMap(ServiceMasterQueryUtil.sGetSerialNo);

			serialNumber = Integer.parseInt(slNumber.get("sectorSlnoNumber").toString());

		} catch (DataAccessException e) {
			//LOGGER.error("Error in Service Master", e);
			throw new CustomException(ServiceMasterMsgUtil.ERROR_LIST);
		}

		return serialNumber;
	}

	@Override
	public ServiceMasterResultBean editServiceMaster(String sectorCode) throws Exception {
		ServiceMasterResultBean objServiceMasterResultBean = new ServiceMasterResultBean();
		List<ServiceMasterTableDetail> objDetailData = new ArrayList<>();
		ServiceMasterBean objHeaderData = new ServiceMasterBean();
		try {

			int[] types = new int[] { Types.VARCHAR };
			Object[] params = new Object[] { sectorCode };
			Map row = jdbcTemplate.queryForMap(ServiceMasterQueryUtil.sEditServiceMaster, params, types);

			objHeaderData.setSectorCode((String) row.get("sectorCode"));
			objHeaderData.setSectorName((String) row.get("sectorName"));
			objHeaderData.setSectorSlnoNumber((long) row.get("sectorSlnoNumber"));
			objHeaderData.setOperationSince((String) row.get("operationSince"));
			objHeaderData.setEqmtCntrlEnable((String) row.get("eqmtCntrlEnable"));
			objHeaderData.setIsActive((String) row.get("isActive"));
			objHeaderData.setCommenceDate((String) row.get("commenceDate"));
			objHeaderData.setCompletionDate((String) row.get("completionDate"));
			objHeaderData.setCompanyCode((String) row.get("companyCode"));
			
			objHeaderData.setModifiedBy((String) row.get("modifiedBy"));
			objHeaderData.setCreatedDate((String) row.get("createdDate"));
			objHeaderData.setModifiedDate((String) row.get("modifiedDate"));
			objHeaderData.setCreatedBy((String) row.get("createdBy"));
			objHeaderData.setMalaysia_sector((String) row.get("malaysia_sector"));

			// detail
			 objDetailData = jdbcTemplate.query(ServiceMasterQueryUtil.sEditServiceMasterDetail, params,new BeanPropertyRowMapper<>(ServiceMasterTableDetail.class));
			objHeaderData.setisEdit(true);
			objServiceMasterResultBean.setObjPortTransmitInfo(objDetailData);
			objServiceMasterResultBean.setCompanyInfoHeader(objHeaderData);
		} catch (DataAccessException e) {
			//LOGGER.error("Error in EDIT Port", e);
			throw new CustomException("Error in EDIT Port");
		}

		return objServiceMasterResultBean;
	}
	@SuppressWarnings({ "rawtypes", "deprecation", "unchecked" })
	@Override
	public ServiceMasterBean updateServiceMaster(ServiceMasterResultBean objServiceMasterResultBean,String userId) throws CustomException, Exception {
		ServiceMasterBean result = new ServiceMasterBean();
		// TODO Auto-generated method stub
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean isSuccess = false;
		String message = "";
		List<ServiceMasterTableDetail> objDetailData = objServiceMasterResultBean.getObjPortTransmitInfo();
		ServiceMasterBean objHeaderData = objServiceMasterResultBean.getCompanyInfoHeader();
		
		String sectorCode = objHeaderData.getSectorCode().trim().toUpperCase();
		ServiceMasterResultBean oldService = editServiceMaster(sectorCode);
		ServiceMasterBean oldHeader = oldService.getCompanyInfoHeader();
		List<ServiceMasterTableDetail> oldDetail = oldService.getObjPortTransmitInfo();
		String commenceDate = objHeaderData.getCommenceDate();
		String completionDate = objHeaderData.getCompletionDate();
		DateFormat formatter;
		formatter = new SimpleDateFormat("dd/MM/yyyy");
		java.sql.Timestamp timeStampDate2 = null;
		java.sql.Timestamp timeStampDate3=null;
		if (commenceDate != null && !commenceDate.isEmpty()) {
			Date date = formatter.parse(commenceDate);
			timeStampDate2 = new Timestamp(date.getTime());

		}
		if (completionDate != null && !completionDate.isEmpty()) {
			Date date2 = formatter.parse(completionDate);
			timeStampDate3 = new Timestamp(date2.getTime());

		}

		try {

			
			Map<String, Object> hashMap = new HashMap<>();

			hashMap.put("sectorCode", objHeaderData.getSectorCode().trim().toUpperCase());
			hashMap.put("sectorName", objHeaderData.getSectorName().trim().toUpperCase());
			hashMap.put("sectorSlnoNumber", generateSerialNumber());
			hashMap.put("operationSince", objHeaderData.getOperationSince());
			hashMap.put("eqmtCntrlEnable", objHeaderData.getEqmtCntrlEnable());
			hashMap.put("modifiedBy", userId);
			hashMap.put("isActive", objHeaderData.getIsActive());
			hashMap.put("timeStampcommenceDate", timeStampDate2);
			hashMap.put("timeStampcompletionDate", timeStampDate3);
			hashMap.put("companyCode", objHeaderData.getCompanyCode());
			hashMap.put("malaysiaSector", objHeaderData.getMalaysia_sector());

			int i = jdbcTemplate.queryForInt(ServiceMasterQueryUtil.sCheckServiceCodeUpdate,
					new Object[] { sectorCode, objHeaderData.getSectorName() });

			if (i == 0) {

				namedParameterJdbcTemplate.update(ServiceMasterQueryUtil.sUpdateServiceMaster, hashMap);
				UserLog userLog = userlogDao.userLogForUpdate(oldHeader, objHeaderData, sectorCode, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(oldHeader, objHeaderData, userLog, null);
				isSuccess = true;
				
				
				
			}else{
				message ="Service Master already exists";
				isSuccess = false;
			}

		} catch (DataAccessException e) {
			//LOGGER.error("Error in addServiceMaster", e);
			throw new CustomException(ServiceMasterMsgUtil.ERROR_LIST);
		}
		int j = jdbcTemplate.queryForInt(ServiceMasterQueryUtil.sCheckServiceDetail, new Object[] { sectorCode });
		try {

			 if (isSuccess) { 
			jdbcTemplate.update(ServiceMasterQueryUtil.sDeleteServiceMasterDetail, sectorCode);
			
			for (int i = 0; i < objDetailData.size(); i++) {
				String portCode = (objDetailData.get(i)).getPortCode();
				if(CommonExcelUtils.isEmpty(portCode))
				continue;
				String transhipmentHub = (objDetailData.get(i)).getTranshipmentHub();
				String legDescription = (objDetailData.get(i)).getLegDescription();
				long slNo = (objDetailData.get(i)).getSlNo();
				int sno = i + 1;
				String toPort = null;
				if (sno < objDetailData.size()) {
					toPort = (objDetailData.get(i + 1)).getPortCode();
				}
			
					
				Map parameters = new HashMap();
				parameters.put("sectorCode", sectorCode);
				parameters.put("portCode", portCode);
				parameters.put("transhipmentHub", transhipmentHub);
				parameters.put("legDescription", legDescription);
				parameters.put("sno", sno);
				parameters.put("toPort", toPort);
				parameters.put("berthHour", objDetailData.get(i).getBerthHour());
				parameters.put("berthMin", objDetailData.get(i).getBerthMin());
				parameters.put("stayHour", objDetailData.get(i).getStayHour());
				parameters.put("stayMin", objDetailData.get(i).getStayMin());
				parameters.put("steamingHour", objDetailData.get(i).getSteamingHour());
				parameters.put("steamingMin", objDetailData.get(i).getSteamingMin());
				parameters.put("distance", objDetailData.get(i).getDistance());
				parameters.put("speed", objDetailData.get(i).getSpeed());
				parameters.put("out", objDetailData.get(i).getOutValue());
				parameters.put("zone", objDetailData.get(i).getZoneValue());
				parameters.put("windowday", objDetailData.get(i).getWindowDay());
				parameters.put("windowtoday", objDetailData.get(i).getWindowToDay());
				parameters.put("windowfromdate", objDetailData.get(i).getFromDate() );
				parameters.put("windowtodate", objDetailData.get(i).getToDate());

				int k = jdbcTemplate.queryForInt(ServiceMasterQueryUtil.sCheckServiceMasterDetail, new Object[] { sectorCode, portCode,
						transhipmentHub, legDescription });
				if (k == 0) {

					namedParameterJdbcTemplate.update(ServiceMasterQueryUtil.sAddServiceMasterDeatil, parameters);
					UserLog userLog = userlogDao.userLogForInsert(objDetailData.get(i), sectorCode, userDetails.getUserId());
					auditLogDao.auditLogForInsert(objDetailData.get(i), userLog, null);
					isSuccess = true;
				}
				

			}
			
			for(int i = 0; i < objDetailData.size(); i++){
				for(int l = i+1; l < objDetailData.size(); l++){
					if(objDetailData.get(i).getPortCode().equals(objDetailData.get(l).getPortCode()) &&
							objDetailData.get(i).getTranshipmentHub().equals(objDetailData.get(l).getTranshipmentHub()) &&
							objDetailData.get(i).getLegDescription().equals(objDetailData.get(l).getLegDescription()))
						message += (i+1) + " and " +(l+1)+" Line's has repeation of port,hub and description combination.<br>";
				}
			}
			
			 } 
			 result.setSuccess(isSuccess);
				result.setMessage(message);
		} catch (DataAccessException e) {
			e.printStackTrace();
			//LOGGER.error("Error in addServiceMasterDetail", e);
			throw new CustomException(ServiceMasterMsgUtil.ERROR_UPDATE_SERVICE);
		}

		return result;
	}

	@Override
	public boolean deleteServiceMaster(String sectorCode) throws CustomException, Exception {
		boolean isDeleted = false;
		ServiceMasterResultBean oldService = editServiceMaster(sectorCode);
		ServiceMasterBean oldHeader = oldService.getCompanyInfoHeader();
		List<ServiceMasterTableDetail> oldDetail = oldService.getObjPortTransmitInfo();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			int id = jdbcTemplate.queryForObject(ServiceMasterQueryUtil.CHECK_FOREIGN_KEY,new Object[]{sectorCode,sectorCode}, Integer.class);
			if(id==0){
			
			int rowServiceDetail = jdbcTemplate.update(ServiceMasterQueryUtil.sDeleteServiceMasterDetail, sectorCode);
			int rowServiceHeader = jdbcTemplate.update(ServiceMasterQueryUtil.sDeleteServiceMaster, sectorCode);
			UserLog userLog = userlogDao.userLogForDelete(oldHeader, sectorCode, userDetails.getUserId());
			auditLogDao.auditLogForDelete(oldHeader, userLog, null);
			for (int i = 0; i < oldDetail.size(); i++) {
				UserLog userLog1 = userlogDao.userLogForDelete(oldDetail.get(i), sectorCode, userDetails.getUserId());
				auditLogDao.auditLogForDelete(oldHeader, userLog1, null);
			}
			
			isDeleted = true;
			
			}
			
		} catch (DataAccessException e) {
			//LOGGER.error("Error in Delete ServiceMaster", e);
			throw new CustomException(ServiceMasterMsgUtil.ERROR_DELETE_SERVICE);
		}

		return isDeleted;
	}

	@Override
	public List getService() throws Exception {
		List lServiceMasterBean = new ArrayList();
		try {

			List<Map<String, Object>> rows = jdbcTemplate.queryForList(ServiceMasterQueryUtil.sServiceDropDown);

			for (Map row : rows) {
				ServiceMasterBean bean = new ServiceMasterBean();
				bean.setSectorCode((String) row.get("sectorCode"));
				bean.setSectorName((String) row.get("sectorName"));
				lServiceMasterBean.add(bean);
			}
			

		} catch (DataAccessException e) {
			//LOGGER.error("Error in getPort", e);
		}
		return lServiceMasterBean;
	}
	
	@Override
	public synchronized String uploadFile(MultipartFile file,String sector) {

	    ArrayList<ServiceMasterBean> lServiceMasterBean = new ArrayList<>();
	    ServiceMasterBean objServiceMasterBean = null;
	    String fileName = file.getOriginalFilename();
	    Iterator<Row> rowIterator = null;
	    String datestring = "";
 	    String message = "";
	    Workbook workbook = null;
	    try {
	    	String filePath = ""; 
			String fileExtn = GetFileExtension(fileName);
	        if (fileName.endsWith("xls")) {
	            workbook = new HSSFWorkbook(file.getInputStream());
	            HSSFSheet sheet = (HSSFSheet) workbook.getSheetAt(0);
	            rowIterator = sheet.iterator();
	        } else if (fileName.endsWith("xlsx")) {
	            workbook = new XSSFWorkbook(file.getInputStream());
	            XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);
	            rowIterator = sheet.iterator();
	        } else {
	            System.out.println("Not a valid file format");
	        }

	        int rowCnt = 0;
	        FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();

	        loop1: while (rowIterator.hasNext()) {
	            Row row = rowIterator.next(); 
	            
	            rowCnt += 1;
	            if (rowCnt > 2) {
	                Iterator<Cell> cellIterator = row.iterator();
	                String sDateCheck = "";
	                objServiceMasterBean = new ServiceMasterBean();
	                boolean isRowEmpty = true; // Flag to track if the row is empty
	                while (cellIterator.hasNext()) {
	                    Cell cell = cellIterator.next();
	                    
	                    if (cell.getCellType() == Cell.CELL_TYPE_FORMULA) {
	                        message = "Formulas are not accepted.";
	                        break loop1; // Stop the loop if a formula cell is encountered
	                    }

	                    switch (cell.getCellType()) {
	                        case Cell.CELL_TYPE_STRING:
	                            if (cell.getColumnIndex() == 0) {
	                                if (cell.getStringCellValue().trim().isEmpty()) {
	                                	message = "Port name should not be empty.";
	                                    break loop1; // Stop the loop if the first cell is empty
	                                }else{
	                                	objServiceMasterBean.setPort(cell.getStringCellValue().trim());
	                                }
	                            } else if (cell.getColumnIndex() == 1) {
	                                Date javaDate = null;
	                                if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC) {
	                                    javaDate = cell.getDateCellValue();
	                                } else if (cell.getCellType() == Cell.CELL_TYPE_STRING) {
	                                    String dateString = cell.getStringCellValue().trim();
	                                    try {
	                                        javaDate = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").parse(dateString);
	                                    } catch (ParseException e) {
	                                        e.printStackTrace();
	                                        message = "Please check the Arrived date format.";
	                                        break loop1;
	                                    }
	                                }

	                                if (javaDate != null) {
	                                    objServiceMasterBean.setArrived(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));
	                                    isRowEmpty = false;
	                                }
	                            } else if (cell.getColumnIndex() == 2) {
	                                objServiceMasterBean.setPilotInHrs(cell.getStringCellValue().trim());
	                                isRowEmpty = false;
	                            } else if (cell.getColumnIndex() == 3) {
	                                Date javaDate = null;
	                                if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC) {
	                                    javaDate = cell.getDateCellValue();
	                                } else if (cell.getCellType() == Cell.CELL_TYPE_STRING) {
	                                    String dateString = cell.getStringCellValue().trim();
	                                    try {
	                                        javaDate = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").parse(dateString);
	                                    } catch (ParseException e) {
	                                        e.printStackTrace();
	                                        message = "Please check the Berthed date format.";
	                                        break loop1;
	                                    }
	                                }

	                                if (javaDate != null) {
	                                    objServiceMasterBean.setBerthed(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));
	                                    isRowEmpty = false;
	                                }
	                            } else if (cell.getColumnIndex() == 4) {
	                                Date javaDate = null;
	                                if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC) {
	                                    javaDate = cell.getDateCellValue();
	                                } else if (cell.getCellType() == Cell.CELL_TYPE_STRING) {
	                                    String dateString = cell.getStringCellValue().trim();
	                                    try {
	                                        javaDate = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").parse(dateString);
	                                    } catch (ParseException e) {
	                                        e.printStackTrace();
	                                        message = "Please check the Unberthed date format.";
	                                        break loop1;
	                                    }
	                                }

	                                if (javaDate != null) {
	                                    objServiceMasterBean.setUnBerthed(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));
	                                    isRowEmpty = false;
	                                }
	                            } else if (cell.getColumnIndex() == 5) {
	                                objServiceMasterBean.setPilotOutHrs(cell.getStringCellValue().trim());
	                                isRowEmpty = false;
	                            } else if (cell.getColumnIndex() == 6) {
	                                Date javaDate = null;
	                                if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC) {
	                                    javaDate = cell.getDateCellValue();
	                                } else if (cell.getCellType() == Cell.CELL_TYPE_STRING) {
	                                    String dateString = cell.getStringCellValue().trim();
	                                    try {
	                                        javaDate = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").parse(dateString);
	                                    } catch (ParseException e) {
	                                        e.printStackTrace();
	                                        message = "Please check the ETA/Sailed date format.";
	                                        break loop1;
	                                    }
	                                }

	                                if (javaDate != null) {
	                                    objServiceMasterBean.setETA_sailed(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));
	                                    isRowEmpty = false;
	                                }
	                            } else if (cell.getColumnIndex() == 7) {
	                                objServiceMasterBean.setBuffer(cell.getStringCellValue().trim());
	                                isRowEmpty = false;
	                            } else if (cell.getColumnIndex() == 8) {
	                                objServiceMasterBean.setWindowHrs(cell.getStringCellValue().trim());
	                                isRowEmpty = false;
	                            } else if (cell.getColumnIndex() == 9) {
	                                objServiceMasterBean.setPortStay(cell.getStringCellValue().trim());
	                                isRowEmpty = false;
	                            } else if (cell.getColumnIndex() == 10) {
	                                objServiceMasterBean.setDistance(cell.getStringCellValue().trim());
	                                isRowEmpty = false;
	                            } else if (cell.getColumnIndex() == 11) {
	                                objServiceMasterBean.setSpeed(cell.getStringCellValue().trim());
	                                isRowEmpty = false;
	                            } else if (cell.getColumnIndex() == 12) {
	                                objServiceMasterBean.setSteamingHrs(cell.getStringCellValue().trim());
	                                isRowEmpty = false;
	                            } else if (cell.getColumnIndex() == 13) {
	                                objServiceMasterBean.setMoves(cell.getStringCellValue().trim());
	                                isRowEmpty = false;
	                            }
	                            break;
	                        case Cell.CELL_TYPE_NUMERIC:
	                            if (cell.getColumnIndex() == 0) {
	                                objServiceMasterBean.setPort(String.valueOf((int) cell.getNumericCellValue()));
	                            } else if (cell.getColumnIndex() == 1) {
	                            	Date javaDate = null;
	                            	 javaDate = cell.getDateCellValue();
	                            	 if (javaDate != null) {
		                                    objServiceMasterBean.setArrived(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));
		                                    isRowEmpty = false;
		                                }
 	                            } else if (cell.getColumnIndex() == 2) {
	                                objServiceMasterBean.setPilotInHrs(String.valueOf((int) cell.getNumericCellValue()));
	                                isRowEmpty = false;
	                            } else if (cell.getColumnIndex() == 3) {
	                            	Date javaDate = null;
	                            	 javaDate = cell.getDateCellValue();
	                            	 if (javaDate != null) {
		                                    objServiceMasterBean.setBerthed(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));
		                                    isRowEmpty = false;
		                                }
	                               
	                            } else if (cell.getColumnIndex() == 4) {
	                            	Date javaDate = null;
	                            	 javaDate = cell.getDateCellValue();
	                            	 if (javaDate != null) {
		                                    objServiceMasterBean.setUnBerthed(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));
		                                    isRowEmpty = false;
		                                } 
	                            } else if (cell.getColumnIndex() == 5) {
	                                objServiceMasterBean.setPilotOutHrs(String.valueOf((int) cell.getNumericCellValue()));
	                                isRowEmpty = false;
	                            } else if (cell.getColumnIndex() == 6) {
	                            	Date javaDate = null;
	                            	 javaDate = cell.getDateCellValue();
	                            	 if (javaDate != null) {
		                                    objServiceMasterBean.setETA_sailed(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));
		                                    isRowEmpty = false;
		                                }  
	                            } else if (cell.getColumnIndex() == 7) {
	                                objServiceMasterBean.setBuffer(String.valueOf((int) cell.getNumericCellValue()));
	                                isRowEmpty = false;
	                            } else if (cell.getColumnIndex() == 8) {
	                                objServiceMasterBean.setWindowHrs(String.valueOf((int) cell.getNumericCellValue()));
	                                isRowEmpty = false;
	                            } else if (cell.getColumnIndex() == 9) {
	                                objServiceMasterBean.setPortStay(String.valueOf((int) cell.getNumericCellValue()));
	                                isRowEmpty = false;
	                            } else if (cell.getColumnIndex() == 10) {
	                                objServiceMasterBean.setDistance(String.valueOf((int) cell.getNumericCellValue()));
	                                isRowEmpty = false;
	                            } else if (cell.getColumnIndex() == 11) {
	                                objServiceMasterBean.setSpeed(String.valueOf((int) cell.getNumericCellValue()));
	                                isRowEmpty = false;
	                            } else if (cell.getColumnIndex() == 12) {
	                                objServiceMasterBean.setSteamingHrs(String.valueOf((int) cell.getNumericCellValue()));
	                                isRowEmpty = false;
	                            } else if (cell.getColumnIndex() == 13) {
	                                objServiceMasterBean.setMoves(String.valueOf((int) cell.getNumericCellValue()));
	                                isRowEmpty = false;
	                            }
	                            break;
	                        case Cell.CELL_TYPE_BLANK:
	                            if (cell.getColumnIndex() == 0) {
	                                objServiceMasterBean.setPort("");
	                            } else if (cell.getColumnIndex() == 1) {
	                                objServiceMasterBean.setArrived("");
	                            } else if (cell.getColumnIndex() == 2) {
	                                objServiceMasterBean.setPilotInHrs("");
	                            } else if (cell.getColumnIndex() == 3) {
	                                objServiceMasterBean.setBerthed("");
	                            } else if (cell.getColumnIndex() == 4) {
	                                objServiceMasterBean.setUnBerthed("");
	                            } else if (cell.getColumnIndex() == 5) {
	                                objServiceMasterBean.setPilotOutHrs("");
	                            } else if (cell.getColumnIndex() == 6) {
	                                objServiceMasterBean.setETA_sailed("");
	                            } else if (cell.getColumnIndex() == 7) {
	                                objServiceMasterBean.setBuffer("");
	                            } else if (cell.getColumnIndex() == 8) {
	                                objServiceMasterBean.setWindowHrs("");
	                            } else if (cell.getColumnIndex() == 9) {
	                                objServiceMasterBean.setPortStay("");
	                            } else if (cell.getColumnIndex() == 10) {
	                                objServiceMasterBean.setDistance("");
	                            } else if (cell.getColumnIndex() == 11) {
	                                objServiceMasterBean.setSpeed("");
	                            } else if (cell.getColumnIndex() == 12) {
	                                objServiceMasterBean.setSteamingHrs("");
	                            } else if (cell.getColumnIndex() == 13) {
	                                objServiceMasterBean.setMoves("");
	                            }
	                            break;
	                    }
	                }
	                if (!isRowEmpty) {
	                    lServiceMasterBean.add(objServiceMasterBean);
	                } else {
	                    break loop1; // Stop the loop if the entire row is empty
	                }
	            }
	        }
	        if(lServiceMasterBean.size() !=0){
	        	 filePath = "proformaShedule" + "_" + lServiceMasterBean.size();
	 	        String filePath1 = fileWrite(file, filePath, fileExtn);
	 	        lServiceMasterBean.get(0).setFilePath(filePath1);
	 	        message =  exportDataToDB(lServiceMasterBean,sector);
	        } 
	    } catch (Exception e) {
	    	message = "File Upload failed";
	        e.printStackTrace();
	    }
		return message;
	}
	
	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}


	private String exportDataToDB(ArrayList<ServiceMasterBean> lServiceMasterBean,String sector ){ 
		String message = "";
		try {
			
			boolean hasNonEmptyPort = true;
			for (ServiceMasterBean objAgencyTariffBean : lServiceMasterBean) { 
			    String port = objAgencyTariffBean.getPort(); 
			    if (port == null || port == "") {
			        hasNonEmptyPort = false;
			        break;
			    }
			    if(hasNonEmptyPort){ 
			    	int portCodeCount =  jdbcTemplate.queryForObject(ServiceMasterQueryUtil.CheckPort, new Object[]{port},Integer.class);
			    
			    	if(portCodeCount!=0){
			    		hasNonEmptyPort = true;
			       }else{
			    	   hasNonEmptyPort = false; 
			    	   message = "Provided Port( "+port+" ) does not match with system. Kindly verify! ";
			    	   break;
			       } 
			    }
			}
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String created_by = userDetails.getUserId();
			if(hasNonEmptyPort){
				int sequenceId = 1; 
				String uniqueId = jdbcTemplate.queryForObject(ServiceMasterQueryUtil.get_uniqueID, String.class);
				for (ServiceMasterBean objAgencyTariffBean : lServiceMasterBean) {
					int moves = 0;
					int pilotIn = 0;
					int pilotOut = 0;
					int steamingHrs = 0; 
	  				String port = objAgencyTariffBean.getPort();
					String arrived = objAgencyTariffBean.getArrived();
					if(objAgencyTariffBean.getPilotInHrs() == null || objAgencyTariffBean.getPilotInHrs() == ""){
						 moves = 0;
					}else{
					 pilotIn = Integer.parseInt( objAgencyTariffBean.getPilotInHrs());
					}
					String berthed = objAgencyTariffBean.getBerthed();
					String unberthed = objAgencyTariffBean.getUnBerthed();
					if(objAgencyTariffBean.getPilotOutHrs() == null || objAgencyTariffBean.getPilotOutHrs() == ""){
						 moves = 0;
					}else{
					 pilotOut = Integer.parseInt( objAgencyTariffBean.getPilotOutHrs());
					}
					String eta = objAgencyTariffBean.getETA_sailed();
					String buffer = objAgencyTariffBean.getBuffer();
					String windowHrs = objAgencyTariffBean.getWindowHrs();
					String portStay = objAgencyTariffBean.getPortStay();
					String distance = objAgencyTariffBean.getDistance();
					String speed = objAgencyTariffBean.getSpeed();
					if(objAgencyTariffBean.getSteamingHrs() == null || objAgencyTariffBean.getSteamingHrs() == ""){
						 moves = 0;
					}else{
					 steamingHrs = Integer.parseInt(objAgencyTariffBean.getSteamingHrs());
					}
					if(objAgencyTariffBean.getMoves() == null || objAgencyTariffBean.getMoves() == ""){
						 moves = 0;
					}else{
					   moves = Integer.parseInt( objAgencyTariffBean.getMoves());
					} 
	 				jdbcTemplate.update(ServiceMasterQueryUtil.performaSchedule, new Object[] {sector,port, arrived, pilotIn, berthed, unberthed, pilotOut, eta, buffer, windowHrs, portStay, distance, speed,steamingHrs,moves,created_by,uniqueId,sequenceId});
	 				sequenceId +=1;
				}
				int insertCount  = lServiceMasterBean.size();
 				jdbcTemplate.update(ServiceMasterQueryUtil.performaScheduleUploadFile, new Object[] {uniqueId,insertCount,lServiceMasterBean.get(0).getFilePath(),created_by});

				message = "File Uploaded successfully";
			}else{
				if(message != ""){
					
				}else{
				 message = "Port should not be empty."; 
				}
			} 
		} catch (DataAccessException e) {
			e.printStackTrace();
			message = "File Uploaded failed";
		}
		
		return message;
 }
	
	private String fileWrite(MultipartFile file, String filePathStr, String fileExt) {
		String fileName = "";
		String serverfileName = "";
		FileOutputStream out = null;
		try {
			String contentType = file.getContentType();
			fileName = file.getOriginalFilename();
			int fileSize = (int) file.getSize();
			byte[] fileData = file.getBytes();

			String dateTime = new SimpleDateFormat("dd-MM-yyyy HHmmss").format(Calendar.getInstance().getTime());

			String filePath = ConfigurationProps.uploadPath;
			String serverfilePath = ConfigurationProps.viewLibraryFiles;
			fileName = filePath + "proforma_schedule/" + filePathStr + "_" + dateTime + "." + fileExt;
			serverfileName = serverfilePath + "/proforma_schedule/" + filePathStr + "_" + dateTime + "." + fileExt;
			File f = new File(fileName);

			if (f.exists()) {
				System.out.println("File existed");
				Random rand = new Random();
				int randNo = rand.nextInt(50);
				fileName = filePath + "proforma_schedule/" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;
				serverfileName = serverfilePath + "/proforma_schedule/" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;
			} else {
				System.out.println("File not found!");
			}
			out = new FileOutputStream(fileName, false);
			out.write(fileData);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (out != null) {
				try {
					out.close();
				} catch (IOException ioe) {
					ioe.printStackTrace();
				}
			}
		}

		return serverfileName;
	}

	@Override
	public List<ServiceMasterBean> getproformaSchedule() {
		ServiceMasterBean bean = new ServiceMasterBean();
		List<ServiceMasterBean> lServiceMasterBean = new ArrayList<>();
		List<ServiceMasterBean> listbean = new ArrayList<>();
		String expireMsg;
		int i =0;
		try {
			expireMsg = jdbcTemplate.queryForObject( ServiceMasterQueryUtil.EXPIRE_MESSAGE,
			         String.class);
			lServiceMasterBean = jdbcTemplate.query(ServiceMasterQueryUtil.proformaScheduleList, new BeanPropertyRowMapper<>(
					ServiceMasterBean.class));
			
			for(i=0;i<lServiceMasterBean.size();i++) {
				listbean = jdbcTemplate.query(ServiceMasterQueryUtil.proformaSchedulefiles, new Object[] { lServiceMasterBean.get(i).getId() },
						new BeanPropertyRowMapper<>(ServiceMasterBean.class)); 
				
				lServiceMasterBean.get(i).setFiles(listbean);
			} 
			lServiceMasterBean.get(0).setMessage(expireMsg);

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return lServiceMasterBean;
	}

	@Override
	public boolean deleteproformaSchedule(String sectorCode) {
		boolean isDeleted = false;
 		try {
 			
			//int filepathDetail = jdbcTemplate.update(ServiceMasterQueryUtil.deleteUploadFilePath, sectorCode);
			//if(filepathDetail !=0){
			int Header = jdbcTemplate.update(ServiceMasterQueryUtil.deleteHeader, sectorCode);
			int Header1 = jdbcTemplate.update(ServiceMasterQueryUtil.deletesavedHeader, sectorCode);
			if(Header != 0){
			isDeleted = true;
			 }
			 
		} catch (DataAccessException e) {
 			e.printStackTrace();
		}

		return isDeleted;
	}

	@Override
	public ServiceMasterResultBean search(String id) {
		ServiceMasterResultBean resultBean = new ServiceMasterResultBean();
		List<ServiceMasterBean> searchList = new ArrayList<>();
		try {
 			String query = ""; 
			query += ServiceMasterQueryUtil.GET_PROFORMA_SCHDULE;
//			System.out.println(query);
			searchList = jdbcTemplate.query(query,new Object[]{id}, new BeanPropertyRowMapper<>(ServiceMasterBean.class));
			resultBean.setSearchList(searchList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return resultBean;
	}

	@Override
	public ServiceMasterBean getCalculationValues(String id) {
		ServiceMasterResultBean resultBean = new ServiceMasterResultBean();
		ServiceMasterBean bean = new ServiceMasterBean();
		List<ServiceMasterBean> searchList = new ArrayList<>();
		try {
 			String query = ""; 
			query += ServiceMasterQueryUtil.GET_CALCULATION_PROFORMA_SCHDULE;
			System.out.println(query);
			bean = jdbcTemplate.queryForObject(query,new Object[]{id}, new BeanPropertyRowMapper<>(ServiceMasterBean.class));
			resultBean.setSearchList(searchList);
			resultBean.setMessage("success");
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
			e.printStackTrace();
			resultBean.setMessage("failure");
		}
		return bean;
	}

	@Override
	public String saveproformaSchedule(String id, String validfrom, String validtill, Integer versionNo) {
	    String message = "";
	    String query = "select count(*) from saved_proforma_schedule where unique_id ='" + id + "'";

	    try {
	        UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

	        Integer value = jdbcTemplate.queryForObject(query, Integer.class);

	        if (value == 0) {
	        	String sectorQuery = "SELECT DISTINCT sector_code FROM sector_proforma_schedule WHERE unique_id = ?";
	            String sector = jdbcTemplate.queryForObject(sectorQuery, String.class, id);

	            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
	            Date validFromDate = dateFormat.parse(validfrom);
	            Date validTillDate = dateFormat.parse(validtill);

	            java.sql.Timestamp validFromTimestamp = new java.sql.Timestamp(validFromDate.getTime());
	            java.sql.Timestamp validTillTimestamp = new java.sql.Timestamp(validTillDate.getTime());

	            String overlapQuery = "SELECT COUNT(*) FROM saved_proforma_schedule WHERE sector_code = ? " +
	                    "AND ((valid_from <= ? AND valid_till >= ?) OR " +
	                    "(valid_from <= ? AND valid_till >= ?))";

	            Integer overlapCount = jdbcTemplate.queryForObject(overlapQuery, Integer.class, sector, validTillTimestamp, validFromTimestamp, validFromTimestamp, validTillTimestamp);
	            if (overlapCount == 0) {
	                String query1 = "SELECT sector_code as sectorName, MIN(arrived) as arrived,MAX(eta_sailed) as "
	                        + "ETA_sailed,um.emp_name  createdBy ,created_dt as createdDate,unique_id id "
	                        + "FROM sector_proforma_schedule sp left join employee_master um on emp_id = sp.created_by  where unique_id = '" + id + "' "
	                        + "group by um.emp_name ,sector_code,unique_id,created_dt";

	                ServiceMasterBean bean = jdbcTemplate.queryForObject(query1, new BeanPropertyRowMapper<>(ServiceMasterBean.class));
	                int saved = jdbcTemplate.update(ServiceMasterQueryUtil.save_proforma_schedule, new Object[]{bean.getId(), bean.getSectorName(), bean.getArrived(), bean.getETA_sailed(), bean.getCreatedBy(),
	                        bean.getCreatedDate(), userDetails.getUserId(), validfrom, validtill,versionNo});
	                if (saved != 0) {
	                    message = "Saved Successfully";
	                }
	            } else {
	             //   message = "Date range overlaps with existing record for the same sector!";
	                
	                String query2 = "SELECT unique_id FROM saved_proforma_schedule WHERE sector_code = ? AND ((valid_from <= ? AND valid_till >= ?) OR (valid_from <= ? AND valid_till >= ?))";
	                String uniqueid = jdbcTemplate.queryForObject(query2, String.class, sector, validTillTimestamp, validFromTimestamp, validFromTimestamp, validTillTimestamp);

	                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
	                DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
	            	LocalDate validfromdate = LocalDate.parse(validfrom, formatter);
	            	validfromdate = validfromdate.minusDays(1);
	            	String validtillMinusOneDay = validfromdate.format(outputFormatter);
	            	int update = jdbcTemplate.update(ServiceMasterQueryUtil.save_proforma_update, new Object[]{validtillMinusOneDay ,uniqueid});
	            	
	            	System.out.print(validtillMinusOneDay);
	            	
	            	 String query1 = "SELECT sector_code as sectorName, MIN(arrived) as arrived,MAX(eta_sailed) as "
		                        + "ETA_sailed,um.emp_name  createdBy ,created_dt as createdDate,unique_id id "
		                        + "FROM sector_proforma_schedule sp left join employee_master um on emp_id = sp.created_by  where unique_id = '" + id + "' "
		                        + "group by um.emp_name ,sector_code,unique_id,created_dt";

		                ServiceMasterBean bean = jdbcTemplate.queryForObject(query1, new BeanPropertyRowMapper<>(ServiceMasterBean.class));
		                int saved = jdbcTemplate.update(ServiceMasterQueryUtil.save_proforma_schedule, new Object[]{bean.getId(), bean.getSectorName(), bean.getArrived(), bean.getETA_sailed(), bean.getCreatedBy(),
		                        bean.getCreatedDate(), userDetails.getUserId(), validfrom, validtill,versionNo});
		                if (saved != 0) {
		                    message = "Updated Successfully";
		                }
	            }
	        } else {
	            message = "Data Already Saved!";
	        }

	    } catch (DataAccessException e) {
	        e.printStackTrace();
	    } catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	    return message;
	}

	@Override
	public boolean uploadfileNew(ServiceMasterBean bean, String sector, String id) {
		Boolean response =false;
		try {
//			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			jdbcTemplate.update (ServiceMasterQueryUtil.UPDATE_FILE_PATH, bean.getFilePath(), id);
			response = true;
		} catch (Exception e) {
			//LOGGER.error("Error in ", e);
		}
		return response;
	}

	@Override
	public void insertFiles(String id, String filename, String path) { 
		try {
//			    jdbcTemplate.update(ServiceMasterQueryUtil.Delete_exsiting_file, new Object[] { id }); 
 			 	jdbcTemplate.update(ServiceMasterQueryUtil.INSERT_FILES, new Object[] { id, filename,path });  
		}catch (Exception se) {
			se.printStackTrace();
			throw se;
		}
		
	}

	 

}