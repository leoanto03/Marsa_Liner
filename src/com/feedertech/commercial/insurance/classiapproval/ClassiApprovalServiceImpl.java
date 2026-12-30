package com.feedertech.commercial.insurance.classiapproval;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.commercial.HMApproval.HMApprovalDAO;
import com.feedertech.common.util.ConfigurationProps;

@Service
public class ClassiApprovalServiceImpl implements ClassiApprovalService {
	
	@Autowired
	ClassiApprovalDao classApprovalDao;
	
	@Autowired
	HMApprovalDAO hmApprovalDAO;
	
	@Override
	public ClassiApprovalResultBean getClassiApprovalList(String year, String ownerType) {
		return classApprovalDao.getClassiApprovalList(year, ownerType);
	}
	
	@Override
	public ClassiApprovalResultBean getClassiPeriodList(String year, int period) {
		return classApprovalDao.getClassiPeriodList(year, period);
	}
	
	@Override
	public ClassiApprovalResultBean getClassBasedOnVslPeriod(String year, int period, String vessel) {
		return classApprovalDao.getClassBasedOnVslPeriod(year, period, vessel);
	}
	
	@Override
	public ClassiApprovalResultBean saveClassPeriodList(classApprovalDtlBean objClassApprovalDtlBean) {
		return classApprovalDao.saveClassPeriodList(  objClassApprovalDtlBean);
	}
	
	@Override
	public ClassiApprovalResultBean saveClass12Approval(classApprovalDtlBean objClassApprovalDtlBean) {
		return classApprovalDao.saveClass12Approval(  objClassApprovalDtlBean);
	}
	
	@Override
	public ClassiApprovalResultBean saveClass3Approval(classApprovalDtlBean objClassApprovalDtlBean) {
		return classApprovalDao.saveClass3Approval(  objClassApprovalDtlBean);
	}
	
	@Override
	public ClassiApprovalResultBean approveClassPeriodList(ClassiApprovalResultBean resultBean) {
		return classApprovalDao.approveClassPeriodList(resultBean);
	}
	
	@Override
	public ClassiApproval sendMail(ClassiApproval hmApproval) {
		return classApprovalDao.sendMail(hmApproval);
	}
	
	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}
	
	private String fileWrite(MultipartFile file, String filePathStr, String fileExt) {
		String fileName = "";
		FileOutputStream out = null;
		try {
			String contentType = file.getContentType();
			fileName = file.getOriginalFilename();
			int fileSize = (int) file.getSize();
			byte[] fileData = file.getBytes();

			String dateTime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(Calendar.getInstance().getTime());

			String filePath = ConfigurationProps.slotMessageFilesPath;
			fileName = filePath + "/class123_Approval_" + filePathStr + "_" + dateTime + "." + fileExt;
			File f = new File(fileName);

			if (f.exists()) {
				System.out.println("File existed");
				Random rand = new Random();
				int randNo = rand.nextInt(50);
				fileName = filePath + "/class123_Approval_" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;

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

		return fileName;
	}
	
	 public static Object getKeyFromValue(Map hm, Object value) {
		    for (Object o : hm.keySet()) {
		      if (hm.get(o).equals(value)) {
		        return o;
		      }
		    }
		    return "";
		  }
	 
	 
	
	 
	@Override
	public String uploadFile(MultipartFile file) {
		String alertMsg ="",quantityAlert="";
		List<classApprovalDtlBean> hmlist = new ArrayList<classApprovalDtlBean>();
		try{
			HashMap<String, String> vesselMap = new HashMap<String, String>();
			vesselMap = hmApprovalDAO.geInsurancevesselList();
			
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			
			String fileName = file.getOriginalFilename();
			Sheet sheet = null;
			String filePath = "class123_Approval_"+file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			System.out.println(fileName);
			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}
			
			
			
			for (int rowCount = 1 ; rowCount <= sheet.getLastRowNum(); rowCount++) {
				classApprovalDtlBean bean = new classApprovalDtlBean();
				Row row = sheet.getRow(rowCount);
				if (row != null) {

					Cell invcoieNO = row.getCell(0);
					
					if (invcoieNO == null) {
						alertMsg = "Invoice No is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (invcoieNO.getCellType() == 1) {
						String invoiceNo = checkNullValue(invcoieNO.getStringCellValue()).trim();
						bean.setInvoiceNo(invoiceNo);
					}else {
						alertMsg = "Invoice No Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					
					Cell vesselName = row.getCell(1);
					
					if (vesselName == null) {
						alertMsg = "Vessel Name is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (vesselName.getCellType() == 1) {
						/*String vesselNamed = checkNullValue(vesselName.getStringCellValue()).trim();
						bean.setVesselName(vesselNamed);*/
						String vessel = checkNullValue(vesselName.getStringCellValue()).trim().toUpperCase();
						if (checkNullValue(vesselMap.get(vessel)).isEmpty()) {
							alertMsg = rowCount + " Row "+vessel+" vessel Premium Not Present in system . Excel file cannot be uploaded.";
							return alertMsg;
						} else {
							bean.setVesselName(vessel);
						}
					}else {
						alertMsg = "Vessel Name Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					Cell year = row.getCell(2);
					
					if (year == null) {
						alertMsg = "Year is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (year.getCellType() == 1) {
						String yearg = checkNullValue(year.getStringCellValue()).trim();
						bean.setYear(yearg);
					}else if (year.getCellType() == 0) {
						String yearg = getDoubleValue(String.valueOf(year.getNumericCellValue()));
						bean.setYear(yearg);
					}else {
						alertMsg = "Year Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					boolean keyFlag=false;
					Set keys = vesselMap.keySet();

					  loop: for (Iterator i = keys.iterator(); i.hasNext(); ) {
					       String key = (String) i.next();
					       String value = vesselMap.get(key);
					       System.out.println(key + " = " + value);
					       if(key.equalsIgnoreCase(bean.getVesselName()) && (value.equalsIgnoreCase(bean.getYear()))){
					    	    keyFlag=true;
					    	   break loop;
					       }
					   }
					if(keyFlag ==false){
						alertMsg = rowCount + " Row - "+bean.getVesselName()+" - "+bean.getYear()+"Premium not present. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					Cell quarter = row.getCell(3);
					
					if (quarter == null) {
						alertMsg = "Quarter is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (quarter.getCellType() == 1) {
						String quarterg = checkNullValue(quarter.getStringCellValue()).trim();
						bean.setQuarter(quarterg);
					}else if (quarter.getCellType() == 0) {
						String quarterg = getDoubleValue(String.valueOf(quarter.getNumericCellValue()));
						bean.setQuarter(quarterg);
					}else {
						alertMsg = "Quarter Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					Cell dueDate = row.getCell(4);
					
					if (dueDate == null) {
						alertMsg = "Due Date is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (DateUtil.isCellDateFormatted(dueDate)) {//dueDate.getDateCellValue().toString() != null
							String dueDated = "";
							String dateStr = dueDate.getDateCellValue().toString();
						 	
						 	DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy");
							Date date = formatter.parse(dateStr);
							System.out.println(date);        

							Calendar cal = Calendar.getInstance();
							cal.setTime(date);
							dueDated = cal.get(Calendar.DATE) + "/" + (cal.get(Calendar.MONTH) + 1) + "/" +         cal.get(Calendar.YEAR);
						 	
						 	//dueDated = dueDate.getDateCellValue().toString();
						bean.setDueDate(dueDated);
						System.out.println(dueDated);
					}else {
						alertMsg = "Due Date Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					Cell amount = row.getCell(5);
					
					if (amount == null) {
						alertMsg = "Amount is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (amount.getCellType() == 1) {
						String amountg = checkNullValue(amount.getStringCellValue()).trim();
						bean.setClassamountI(Double.parseDouble(amountg));
						System.out.println(amount.getStringCellValue() + amountg);
					}else if (amount.getCellType() == 0) {
						bean.setClassamountI(amount.getNumericCellValue());
					}else {
						alertMsg = "Amount Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
Cell clasamt2 = row.getCell(6);
					
					if (clasamt2 == null) {
						alertMsg = "Class Amount II is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (clasamt2.getCellType() == 1) {
						String amountg = checkNullValue(clasamt2.getStringCellValue()).trim();
						bean.setClassamountII(Double.parseDouble(amountg));
						System.out.println(clasamt2.getStringCellValue() + amountg);
					}else if (clasamt2.getCellType() == 0) {
						bean.setClassamountII(clasamt2.getNumericCellValue());
					}else {
						alertMsg = "Class Amount II is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					Cell remarks = row.getCell(7);

					if (remarks == null) {
						alertMsg = "Remarks is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (remarks.getCellType() == 1) {
						String remarksg = checkNullValue(remarks.getStringCellValue()).trim();
						bean.setRemarks(remarksg);
					}else {
						alertMsg = "Remarks Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					hmlist.add(bean);
				} 
				
			}
			
			if (alertMsg == null || "".equals(alertMsg)) {
				   fileWrite(file, filePath, fileExtn);
				// quantityAlert=classApprovalDao.insertUploadData(hmlist);
				if (quantityAlert.contains("uploaded successfully!")) {
					quantityAlert = quantityAlert;
				} else {
					quantityAlert = alertMsg;
				}
			} else {
				quantityAlert = alertMsg;
			}
			
			//classApprovalDao.insertUploadData(hmlist);
		}catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			alertMsg =error[0] + "-" + error[1];
		}
		
		return quantityAlert;
	}
	
	private String checkNullValue(String value) {
		try {

			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			value = "";
			return value;

		}
		return value;
	}
	
	
	private String getDoubleValue(String text) {
		String decimalPlaces = "";
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces);
			} else {
				decimalPlaces = text;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;

	}
	
}
