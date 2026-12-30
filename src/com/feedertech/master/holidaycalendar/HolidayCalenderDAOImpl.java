package com.feedertech.master.holidaycalendar;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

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
import com.feedertech.common.util.CodeStandardMsgUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Repository
public class HolidayCalenderDAOImpl implements HolidayCalenderDAO {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BunkerTypeDAOImpl.class);

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	UserLogDAO userlogDao;

	@Override
	public List<HolidayCalenderBean> getHolidayList() throws CustomException {

		List<HolidayCalenderBean> bunkerList = new ArrayList<>();
		String query;
		try { 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			if(userDetails.isAgent()){
				  query = "select holiday_id as holidayId,to_char(fromdate,'DD/MM/YYYY') as fromDate,to_char(todate, 'DD/MM/YYYY') as toDate,hc.port as port,description as description,active_flag as activeFlag,office_function as officeFunction, option as option,em.emp_name  as modifiedBy,to_char(modified_date,'DD/MM/YYYY') modifiedDate from holiday_calendar hc left join employee_master em on em.emp_id = hc.modified_by   where hc.port in ("+userDetails.getUserPortStr()+") order by fromdate::date desc ";
 			}else{
				  query = "select holiday_id as holidayId,to_char(fromdate,'DD/MM/YYYY') as fromDate,to_char(todate, 'DD/MM/YYYY') as toDate,hc.port as port,description as description,active_flag as activeFlag,office_function as officeFunction, option as option,em.emp_name  as modifiedBy,to_char(modified_date,'DD/MM/YYYY') modifiedDate from holiday_calendar hc left join employee_master em on em.emp_id = hc.modified_by order by fromdate::date desc  ";
 			}
			bunkerList = jdbcTemplate.query(query, new BeanPropertyRowMapper<>(HolidayCalenderBean.class));

		} catch (DataAccessException e) {
			e.printStackTrace();
		}
		return bunkerList;
	}

	@Override
	public boolean addHoliday(HolidayCalenderBean bean) throws CustomException {

		boolean success = false;
		int value;
		String getholidaycalendar;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

 			getholidaycalendar = jdbcTemplate.queryForObject(HolidayCalenderQueryUtil.GET_ID,
					String.class);
 			Object[] params = new Object[] {getholidaycalendar,bean.getFromDate(), bean.getToDate(),bean.getPort(),bean.getDescription(),userDetails.getUserId(),bean.getActiveFlag(),bean.getOfficeFunction(),bean.getOption() };

			value = jdbcTemplate.update(HolidayCalenderQueryUtil.ADDHOLIDAY, params);
 			System.out.println("holidayId"+getholidaycalendar);
			bean.setBunkerId(getholidaycalendar);
			if(value != 0){
				success = true;	
 				UserLog userLog = userlogDao.userLogForInsert(bean, getholidaycalendar, userDetails.getUserId());
				auditLogDao.auditLogForInsert(bean, userLog, null);
			} 
		} catch (Exception e) {
			 e.printStackTrace(); 
		}

		return success;
	}

	@Override
	public boolean updateHoliday(HolidayCalenderBean bean) throws CustomException {

		boolean success = false;
		int value;
 		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			
 			String HolidayId = bean.getHolidayId();
 			HolidayCalenderBean objportyBeanOld = getHolidayValues(HolidayId); 
			Object[] params = new Object[] {bean.getFromDate(), bean.getToDate(),bean.getPort(),bean.getDescription(),userDetails.getUserId(),bean.getActiveFlag(),bean.getOfficeFunction(),bean.getOption(),HolidayId };
			value = jdbcTemplate.update(HolidayCalenderQueryUtil.UPDATE_HOLIDAY_DETAILS, params); 

			if (value != 0) {
				success = true;
				UserLog userLog = userlogDao.userLogForUpdate(objportyBeanOld, bean, HolidayId, userDetails.getUserId());
				auditLogDao.auditLogForUpdate(objportyBeanOld, bean, userLog, null);
 			}
		} catch (Exception e) {
			e.printStackTrace();

		}

		return success;
	}

  
	@Override
	public boolean deleteHoliday(String holidayId) throws CustomException {

		boolean issucces = false;
		int value = 0;
		try {
			HolidayCalenderBean objportyBean = getHolidayValues(holidayId);
 			value = jdbcTemplate.update(HolidayCalenderQueryUtil.DELETE_HOLIDAY_DATA, holidayId);
	
			if (value != 0) {
				issucces = true; 
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal(); 
				UserLog userLog = userlogDao.userLogForDelete(objportyBean, holidayId, userDetails.getUserId());
				auditLogDao.auditLogForDelete(objportyBean, userLog, null);
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
 			throw new CustomException(CodeStandardMsgUtil.ERROR_ADD);
 			
		}
		return issucces;
	} 
	
	public HolidayCalenderBean getHolidayValues(String holidayId) throws CustomException {
		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			HolidayCalenderBean obj = jdbcTemplate.queryForObject(HolidayCalenderQueryUtil.GET_HOLIDAY_VALUE, new Object[] { holidayId },
					new BeanPropertyRowMapper<>(HolidayCalenderBean.class));
			return obj;
		} catch (DataAccessException e) {
			//LOGGER.error("Error in List", e);
			throw new CustomException("Error in getting obj");
		}
	}

	@Override
	public HolidayCalenderResultBean getHolidayValues() {
		HolidayCalenderResultBean rb = new HolidayCalenderResultBean();
		List<HolidayCalenderBean> holidaylist = new ArrayList<>();
		String holidayMessage;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			holidayMessage = jdbcTemplate.queryForObject( HolidayCalenderQueryUtil.SELECT_HOLIDAY_MESSAGE,
					         String.class);
			holidaylist = jdbcTemplate.query( HolidayCalenderQueryUtil.SELECT_HOLIDAY_LIST,
					new BeanPropertyRowMapper<>(
							HolidayCalenderBean.class));
			if(holidaylist != null && holidaylist.size() >0){
				HolidayCalenderBean.addColorAndDurationForDriver(holidaylist,false);
			}
			rb.setHolidayMessage(holidayMessage);
			rb.setHolidayList(holidaylist);
		} catch (DataAccessException e) {
		  e.printStackTrace();
		}
		return rb;
	}

 
	
	@Override
	public synchronized String uploadHolidayDetails(MultipartFile file) {

	    ArrayList<HolidayCalenderBean> lholidayCalenderBean = new ArrayList<>();
	    HolidayCalenderBean objHolidayCalenderBean = null;
	    String fileName = file.getOriginalFilename();
	    Iterator<Row> rowIterator = null;
  	    String message = "";
	    Workbook workbook = null;
	    try {
 			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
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
	        String[] portlist = userDetails.getUserPortList();
	        int rowCnt = 0; 
	        if(userDetails.isAgent()){
	        	 loop1: while (rowIterator.hasNext()) {
	 	            Row row = rowIterator.next();  
	 	            rowCnt += 1;
	 	            if (rowCnt > 2) {
	 	                Iterator<Cell> cellIterator = row.iterator();
 	 	                objHolidayCalenderBean = new HolidayCalenderBean();
	 	                boolean isRowEmpty = true; // Flag to track if the row is empty
	 	                while (cellIterator.hasNext()) {
	 	                    Cell cell = cellIterator.next();

	 	                    switch (cell.getCellType()) {
	 	                        case Cell.CELL_TYPE_STRING:
	 	                            if (cell.getColumnIndex() == 0) {
	 	                                if (cell.getCellType() == Cell.CELL_TYPE_BLANK) {
	 	                                	message = "From Date should not be empty.";
	 	                                    break loop1; 
	 	                                }else{
	 	                                	Date javaDate = null;
	 		                                if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC) {
	 		                                    javaDate = cell.getDateCellValue();
	 		                                } else if (cell.getCellType() == Cell.CELL_TYPE_STRING) {
	 		                                    String dateString = cell.getStringCellValue().trim();
	 		                                    try {
	 		                                        javaDate = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").parse(dateString);
	 		                                    } catch (ParseException e) {
	 		                                        e.printStackTrace();
	 		                                        message = "Please check the From date format.";
	 		                                        break loop1;
	 		                                    }
	 		                                }

	 		                                if (javaDate != null) {
	 		                                	objHolidayCalenderBean.setFromDate(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));
	 		                                    isRowEmpty = false;
	 		                                }
	 	                                }
	 	                            } else if (cell.getColumnIndex() == 1) {
	 	                            	 if (cell.getCellType() == Cell.CELL_TYPE_BLANK) {
	 		                                	message = "To date should not be empty.";
	 		                                    break loop1; 
	 		                                }else{
	 	                                Date javaDate = null;
	 	                                if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC) {
	 	                                    javaDate = cell.getDateCellValue();
	 	                                } else if (cell.getCellType() == Cell.CELL_TYPE_STRING) {
	 	                                    String dateString = cell.getStringCellValue().trim();
	 	                                    try {
	 	                                        javaDate = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").parse(dateString);
	 	                                    } catch (ParseException e) {
	 	                                        e.printStackTrace();
	 	                                        message = "Please check the To date format.";
	 	                                        break loop1;
	 	                                    }
	 	                                }

	 	                                if (javaDate != null) {
	 	                                	objHolidayCalenderBean.setToDate(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));
	 	                                    isRowEmpty = false;
	 	                                }
	 	                            }
	 	                            } else if (cell.getColumnIndex() == 2) {
	 	                               if (cell.getStringCellValue().trim().isEmpty()) {
	 	                                  message = "Port name should not be empty.";
	 	                                  break loop1;
	 	                              } else {
	 	                                  String cellPort = cell.getStringCellValue().trim();
	 	                                  boolean isValidPort = false; 
	 	                                  // Check if the cellPort exists in the portlist
	 	                                  for (String userPort : portlist) {
	 	                                      if (userPort.equals(cellPort)) {
	 	                                          isValidPort = true;
	 	                                          break;
	 	                                      }
	 	                                  } 
	 	                                  if (isValidPort) {
	 	                                      objHolidayCalenderBean.setPort(cellPort);
	 	                                      isRowEmpty = false;
	 	                                  } else {
	 	                                      message = "Access not available for the port : " + cellPort;
	 	                                      break loop1;
	 	                                  }
	 	                              }
	 	                          } else if (cell.getColumnIndex() == 3) {
	 	                            	if (cell.getStringCellValue().trim().isEmpty()) {
	 	                                	message = "Port Functioning should not be empty.";
	 	                                    break loop1;  
	 	                                }else{
	 	                                	objHolidayCalenderBean.setActiveFlag(cell.getStringCellValue().trim());
	 		                                isRowEmpty = false;
	 	                                }
	 	                            } else if (cell.getColumnIndex() == 4) {
	 	                            	if (cell.getStringCellValue().trim().isEmpty()) {
	 	                                	message = "Office Funtioning should not be empty.";
	 	                                    break loop1;  
	 	                                }else{
	 	                                	objHolidayCalenderBean.setOfficeFunction(cell.getStringCellValue().trim());
	 		                                isRowEmpty = false;
	 	                                }
	 	                            } else if (cell.getColumnIndex() == 5) {
	 	                            	if (cell.getStringCellValue().trim() == null ||cell.getStringCellValue().trim().isEmpty()) {
	 	                                	message = "Description should not be empty.";
	 	                                    break loop1;  
	 	                                }else{
	 	                                	objHolidayCalenderBean.setDescription(cell.getStringCellValue().trim());
	 		                                isRowEmpty = false;
	 	                                }
	 	                            }
	 	                            break; 
	 	                       case Cell.CELL_TYPE_NUMERIC:
		                             if (cell.getColumnIndex() == 0) {
		                            	Date javaDate = null;
		                            	 javaDate = cell.getDateCellValue();
		                            	 if (javaDate != null) {
		                            		 objHolidayCalenderBean.setFromDate(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));
			                                    isRowEmpty = false;
			                                }
	 	                            } else if (cell.getColumnIndex() == 1) {
		                            	Date javaDate = null;
		                            	 javaDate = cell.getDateCellValue();
		                            	 if (javaDate != null) {
		                            		 objHolidayCalenderBean.setToDate(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));
			                                    isRowEmpty = false;
			                                }
		                               
		                            }   
		                            break;
	 	                      case Cell.CELL_TYPE_BLANK:
		                            if (cell.getColumnIndex() == 2) {
		                            	message = "Port should not be empty.";
 	                                    break loop1; 
		                            } else if (cell.getColumnIndex() == 3) {
		                            	message = "Port Functioning should not be empty.";
 	                                    break loop1; 
		                            } else if (cell.getColumnIndex() == 4) {
		                            	message = "Office Funtioning should not be empty.";
 	                                    break loop1; 
		                            } else if (cell.getColumnIndex() == 5) {
		                            	message = "Description should not be empty.";
 	                                    break loop1; 
		                            }
		                            break;
	 	                    }
	 	                }
	 	                if (!isRowEmpty) {
	 	                	lholidayCalenderBean.add(objHolidayCalenderBean);
	 	                } else {
	 	                    break loop1; // Stop the loop if the entire row is empty
	 	                }
	 	            }
	 	         }
	        }else{
	        loop1: while (rowIterator.hasNext()) {
	            Row row = rowIterator.next();  
	            rowCnt += 1;
	            if (rowCnt > 2) {
	                Iterator<Cell> cellIterator = row.iterator();
	                objHolidayCalenderBean = new HolidayCalenderBean();
	                boolean isRowEmpty = true; // Flag to track if the row is empty
	                while (cellIterator.hasNext()) {
	                    Cell cell = cellIterator.next();

	                    switch (cell.getCellType()) {
	                        case Cell.CELL_TYPE_STRING:
	                            if (cell.getColumnIndex() == 0) {
	                                if (cell.getCellType() == Cell.CELL_TYPE_BLANK) {
	                                	message = "From date should not be empty.";
	                                    break loop1; // Stop the loop if the first cell is empty
	                                }else{
	                                	Date javaDate = null;
		                                if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC) {
		                                    javaDate = cell.getDateCellValue();
		                                } else if (cell.getCellType() == Cell.CELL_TYPE_STRING) {
		                                    String dateString = cell.getStringCellValue().trim();
		                                    try {
		                                        javaDate = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").parse(dateString);
		                                    } catch (ParseException e) {
		                                        e.printStackTrace();
		                                        message = "Please check the From date format.";
		                                        break loop1;
		                                    }
		                                }

		                                if (javaDate != null) {
		                                	objHolidayCalenderBean.setFromDate(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));
		                                    isRowEmpty = false;
		                                }
	                                }
	                            } else if (cell.getColumnIndex() == 1) {
	                            	 if (cell.getCellType() == Cell.CELL_TYPE_BLANK) {
		                                	message = "To Date should not be empty.";
		                                    break loop1;  
		                                }else{
	                                Date javaDate = null;
	                                if (cell.getCellType() == Cell.CELL_TYPE_NUMERIC) {
	                                    javaDate = cell.getDateCellValue();
	                                } else if (cell.getCellType() == Cell.CELL_TYPE_STRING) {
	                                    String dateString = cell.getStringCellValue().trim();
	                                    try {
	                                        javaDate = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").parse(dateString);
	                                    } catch (ParseException e) {
	                                        e.printStackTrace();
	                                        message = "Please check the To date format.";
	                                        break loop1;
	                                    }
	                                }

	                                if (javaDate != null) {
	                                	objHolidayCalenderBean.setToDate(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));
	                                    isRowEmpty = false;
	                                }
	                            }
	                            } else if (cell.getColumnIndex() == 2) {
	                            	 if (cell.getStringCellValue().trim().isEmpty()) {
		                                	message = "Port should not be empty.";
		                                    break loop1; 
		                                }else{
		                                	objHolidayCalenderBean.setPort(cell.getStringCellValue().trim());
			                                isRowEmpty = false;
		                                }
	                            	 
	                            } else if (cell.getColumnIndex() == 3) {
	                            	if (cell.getStringCellValue().trim().isEmpty()) {
	                                	message = "Port Functioning should not be empty.";
	                                    break loop1; 
	                                }else{
	                                	objHolidayCalenderBean.setActiveFlag(cell.getStringCellValue().trim());
		                                isRowEmpty = false;
	                                }
	                            }  else if (cell.getColumnIndex() == 4) {
 	                            	if (cell.getStringCellValue().trim().isEmpty()) {
 	                                	message = "Office Funtioning should not be empty.";
 	                                    break loop1;  
 	                                }else{
 	                                	objHolidayCalenderBean.setOfficeFunction(cell.getStringCellValue().trim());
 		                                isRowEmpty = false;
 	                                }
 	                            } else if (cell.getColumnIndex() == 5) {
 	                            	if (cell.getStringCellValue().trim().isEmpty()) {
 	                                	message = "Description should not be empty.";
 	                                    break loop1;  
 	                                }else{
 	                                	objHolidayCalenderBean.setDescription(cell.getStringCellValue().trim());
 		                                isRowEmpty = false;
 	                                }
 	                            }
	                            break; 
	                        case Cell.CELL_TYPE_NUMERIC:
	                             if (cell.getColumnIndex() == 0) {
	                            	Date javaDate = null;
	                            	 javaDate = cell.getDateCellValue();
	                            	 if (javaDate != null) {
	                            		 objHolidayCalenderBean.setFromDate(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));
		                                    isRowEmpty = false;
		                                }
 	                            } else if (cell.getColumnIndex() == 1) {
	                            	Date javaDate = null;
	                            	 javaDate = cell.getDateCellValue();
	                            	 if (javaDate != null) {
	                            		 objHolidayCalenderBean.setToDate(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));
		                                    isRowEmpty = false;
		                                }
	                               
	                            }   
	                            break;
	                        case Cell.CELL_TYPE_BLANK:
	                            if (cell.getColumnIndex() == 2) {
	                            	message = "Port should not be empty.";
	                                    break loop1; 
	                            } else if (cell.getColumnIndex() == 3) {
	                            	message = "Port Functioning should not be empty.";
	                                    break loop1; 
	                            } else if (cell.getColumnIndex() == 4) {
	                            	message = "Office Funtioning should not be empty.";
	                                    break loop1; 
	                            } else if (cell.getColumnIndex() == 5) {
	                            	message = "Description should not be empty.";
	                                    break loop1; 
	                            }
	                            break;
	                    }
	                }
	                if (!isRowEmpty) {
	                	lholidayCalenderBean.add(objHolidayCalenderBean);
	                } else {
	                    break loop1; // Stop the loop if the entire row is empty
	                }
	            }
	         }
	        }
	        filePath = "holidayCalendar" + "_" + lholidayCalenderBean.size();
	        String filePath1 = fileWrite(file, filePath, fileExtn);
	        if(lholidayCalenderBean.size() != 0){
	        	lholidayCalenderBean.get(0).setFilePath(filePath1);
		        message =  exportDataToDB(lholidayCalenderBean);
	        } 
	    } catch (Exception e) {
	    	message = "File Uplaod failed";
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
	
	
	private String exportDataToDB(ArrayList<HolidayCalenderBean> lHolidayCalenderBean) {
	    String message = "";
	    try {
	        UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	        String created_by = userDetails.getUserId();

	        // Flag to keep track if all dates meet the condition
	        boolean allDatesValid = true;

	        for (HolidayCalenderBean objHolidayCalenderBean : lHolidayCalenderBean) {
	            String fromDate = objHolidayCalenderBean.getFromDate();
	            String toDate = objHolidayCalenderBean.getToDate();

	            // Check if "to date" is greater than or equal to "from date"
	            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
	            Date from = sdf.parse(fromDate);
	            Date to = sdf.parse(toDate);

	            if (to.compareTo(from) < 0) {
	                allDatesValid = false;
	                break; // Break out of the loop
	            }
	        }

	        if (!allDatesValid) {
	            message = "To date must be greater than or equal to from date for all entries.";
	            return message; // Return the error message
	        }

	        // If all dates are valid, proceed with further processing
	        for (HolidayCalenderBean objHolidayCalenderBean : lHolidayCalenderBean) {
	            String uniqueId = jdbcTemplate.queryForObject(HolidayCalenderQueryUtil.GET_ID, String.class);
	            String fromDate = objHolidayCalenderBean.getFromDate();
	            String toDate = objHolidayCalenderBean.getToDate();
	            String port = objHolidayCalenderBean.getPort();
	            String portFunctioning = objHolidayCalenderBean.getActiveFlag();
	            String officeFunctioning = objHolidayCalenderBean.getOfficeFunction();
	            String description = objHolidayCalenderBean.getDescription();

	            jdbcTemplate.update(HolidayCalenderQueryUtil.HOLIDAY_DETAILS_UPLOAD, new Object[] { uniqueId, fromDate, toDate, port, description, portFunctioning, officeFunctioning, created_by });
	        }

	        int insertCount = lHolidayCalenderBean.size();
	        jdbcTemplate.update(HolidayCalenderQueryUtil.HOLIDAY_DETAILS_UPLOAD_FILE, new Object[] { insertCount, lHolidayCalenderBean.get(0).getFilePath(), created_by });
	        message = "File Uploaded successfully";
	    } catch (DataAccessException | ParseException e) {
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
			fileName = filePath + "holiday_details/" + filePathStr + "_" + dateTime + "." + fileExt;
			serverfileName = serverfilePath + "/holiday_details/" + filePathStr + "_" + dateTime + "." + fileExt;
			File f = new File(fileName);

			if (f.exists()) {
				System.out.println("File existed");
				Random rand = new Random();
				int randNo = rand.nextInt(50);
				fileName = filePath + "holiday_details/" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;
				serverfileName = serverfilePath + "/holiday_details/" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;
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
	
}


