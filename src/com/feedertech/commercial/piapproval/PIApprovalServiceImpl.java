package com.feedertech.commercial.piapproval;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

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
import com.feedertech.commercial.insurance.InsuranceMasterDao;
import com.feedertech.common.util.ConfigurationProps;

@Service
public class PIApprovalServiceImpl implements PIApprovalService {
@Autowired
PIApprovalDAO piApprovalDAO;

@Autowired
InsuranceMasterDao insuranceMasterDao;

@Autowired
HMApprovalDAO hmApprovalDAO;

@Override
public PIApprovalResultBean getPIApproval(String yearValue) {
	// TODO Auto-generated method stub
	return piApprovalDAO.getPIApproval(yearValue);
}


@Override
public PIApprovalResultBean approvedList(String yearValue) {
	// TODO Auto-generated method stub
	return piApprovalDAO.approvedList(yearValue);
}

@Override
public PIApprovalResultBean getVslPIApproval(String yearValue,String vessel) {
	// TODO Auto-generated method stub
	return piApprovalDAO.getVslPIApproval(yearValue,vessel);
}

@Override
public PIApprovalResultBean approveDetail(PIApproveBeanDto PIApprovalBean) {
	// TODO Auto-generated method stub
	return piApprovalDAO.approveDetail(PIApprovalBean);
}

@Override
public PIApprovalResultBean updateDetail(PIApprovalDtlBean pIApprovalBean) {
	return piApprovalDAO.updateDetail(pIApprovalBean);
}

@Override
public PIApprovalResultBean AprrovePi(PIApproveBeanDto pIApprovalBean) {
	return piApprovalDAO.AprrovePi(pIApprovalBean);
}

@Override
public PIApprovalResultBean sendMail(PIApproveBeanDto pIApprovalBean) {
	return piApprovalDAO.sendMail(pIApprovalBean);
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
		fileName = filePath + "/PI_Approval_" + filePathStr + "_" + dateTime + "." + fileExt;
		File f = new File(fileName);

		if (f.exists()) {
			System.out.println("File existed");
			Random rand = new Random();
			int randNo = rand.nextInt(50);
			fileName = filePath + "/PI_Approval_" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;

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
	List<PIApprovalDtlBean> pilist = new ArrayList<PIApprovalDtlBean>();
	try{
		HashMap<String, String> vesselMap = new HashMap<String, String>();
		vesselMap = hmApprovalDAO.geInsurancevesselList();
		
		
		org.apache.poi.ss.usermodel.Workbook wb_xssf;
		org.apache.poi.ss.usermodel.Workbook wb_hssf;
		
		String fileName = file.getOriginalFilename();
		Sheet sheet = null;
		String filePath = "PI_Approval_"+file.getOriginalFilename();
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
			PIApprovalDtlBean bean = new PIApprovalDtlBean();
			
			Row row = sheet.getRow(rowCount);
			int rownnum = rowCount + 1;
			
			if (row != null) {

				Cell invcoieNO = row.getCell(0);
				
				if (invcoieNO == null) {
					alertMsg = "Invoice No is empty. Excel file cannot be uploaded.";
					return alertMsg;
				}else if (invcoieNO.getCellType() == 1) {
					String invoiceNo = checkNullValue(invcoieNO.getStringCellValue()).trim();
					bean.setInvoiceNo(invoiceNo);
				}else if (invcoieNO.getCellType() == 0) {
					String invoiceNos =  String.valueOf(invcoieNO.getNumericCellValue()) ;
					bean.setInvoiceNo(invoiceNos);
				}else {
					alertMsg = "Invoice No Format is Wrong or empty . Excel file cannot be uploaded.";
					return alertMsg;
				}
				
				
				Cell vesselName = row.getCell(1);
				
				if (vesselName == null) {
					alertMsg = "Vessel Name is empty. Excel file cannot be uploaded.";
					return alertMsg;
				}else if (vesselName.getCellType() == 1) {
					 String vesselNamed = checkNullValue(vesselName.getStringCellValue()).trim();
					 Integer vesselCount = piApprovalDAO.getVesselCount(vesselNamed);
						if(vesselCount > 0){

							bean.setVesselName(vesselNamed);
							String vesselCode=insuranceMasterDao.getVesselName( vesselNamed.toUpperCase().trim());
							bean.setVesselCode(vesselCode); 
							
						}
						else{
							
							alertMsg = rowCount + " Row "+vesselNamed+" vessel Not Present in system . Excel file cannot be uploaded.";
							return alertMsg;
						}
					
				/*	String vessel = checkNullValue(vesselName.getStringCellValue()).trim().toUpperCase();
					if (checkNullValue(vesselMap.get(vessel)).isEmpty()) {
						alertMsg = rowCount + " Row "+vessel+" vessel Premium Not Present in system . Excel file cannot be uploaded.";
						return alertMsg;
					} else {
						bean.setVesselName(vessel);
						String vesselCode=insuranceMasterDao.getVesselName( vessel.toUpperCase().trim());
						bean.setVesselCode(vesselCode);
					}*/
				}else {
					alertMsg = "Vessel Name Format is Wrong or empty . Excel file cannot be uploaded.";
					return alertMsg;
				}
				
				Cell year = row.getCell(2);
				
				if (year == null) {
					alertMsg = "Year is empty. Excel file cannot be uploaded.";
					return alertMsg;
				}else if (year.getCellType() == 1) {
					String yearg = checkNullValue(year.getStringCellValue()).trim();
					Integer insuranceCount = piApprovalDAO.getInsuranceCount(bean.getVesselName(),yearg);
					if(insuranceCount > 0){
						
						bean.setYear(yearg);
					}
					else{
						
						alertMsg = rowCount + " Row "+bean.getVesselName()+" vessel has no Insurance details in system . Excel file cannot be uploaded.";
						return alertMsg;
					}
				}else if (year.getCellType() == 0) {
					String yearg = getDoubleValue(String.valueOf(year.getNumericCellValue()));
					Integer insuranceCount = piApprovalDAO.getInsuranceCount(bean.getVesselName(),yearg);
					if(insuranceCount > 0){
						
						bean.setYear(yearg);
					}
					else{
						
						alertMsg = rowCount + " Row "+bean.getVesselName()+" vessel has no Insurance details in system . Excel file cannot be uploaded.";
						return alertMsg;
					}
				}else {
					alertMsg = "Year Format is Wrong or empty . Excel file cannot be uploaded.";
					return alertMsg;
				}
				
			/*	boolean keyFlag=false;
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
				}*/
				
				Cell Installment = row.getCell(3);
				
				if (Installment == null) {
					alertMsg = "Installment is empty. Excel file cannot be uploaded.";
					return alertMsg;
				}else if (Installment.getCellType() == 1) {
					String quarterg = checkNullValue(Installment.getStringCellValue()).trim();
					bean.setQuarter(quarterg);
				}else if (Installment.getCellType() == 0) {
					String quarterg = getDoubleValue(String.valueOf(Installment.getNumericCellValue()));
					bean.setInstalment(quarterg);
				}else {
					alertMsg = "Installment Format is Wrong or empty . Excel file cannot be uploaded.";
					return alertMsg;
				}
				
				Cell dueDate = row.getCell(4);
				
				if (dueDate == null) {
					alertMsg = "Due Date is empty. Excel file cannot be uploaded.";
					return alertMsg;
				}else if (dueDate.getCellType() == 3) {
					alertMsg = "Due Date is empty. Excel file cannot be uploaded.";
					return alertMsg;
				}
				else if (DateUtil.isCellDateFormatted(dueDate)) {//dueDate.getDateCellValue().toString() != null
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
					alertMsg = "Due Date Format is Wrong or empty . Excel file cannot be uploaded.";
					return alertMsg;
				}
				
				Cell amount = row.getCell(5);
				
				if (amount == null) {
					alertMsg = "Amount is empty. Excel file cannot be uploaded.";
					return alertMsg;
				}else if (amount.getCellType() == 1) {
					bean.setActualAmount(Double.parseDouble(amount.getStringCellValue()));
				}else if (amount.getCellType() == 0) {
					bean.setActualAmount(amount.getNumericCellValue());
					System.out.println(amount.getNumericCellValue());
				}else {
					alertMsg = "Amount Format is Wrong or empty . Excel file cannot be uploaded.";
					return alertMsg;
				}
				
				Cell type = row.getCell(6);

				if (type == null) {
					alertMsg = "Type is empty. Excel file cannot be uploaded.";
					return alertMsg;
				}else if (type.getCellType() == 1) {
					String types = checkNullValue(type.getStringCellValue()).trim();
					bean.setType(types);
				}else {
					alertMsg = "type Format is Wrong or empty . Excel file cannot be uploaded.";
					return alertMsg;
				}
				
				Cell club = row.getCell(7);

				if (club == null) {
					alertMsg = "club is empty. Excel file cannot be uploaded.";
					return alertMsg;
				}else if (club.getCellType() == 1) {
					String clubs = checkNullValue(club.getStringCellValue()).trim();
					if("TT CLUB MUTUAL INSURANCE LTD".equalsIgnoreCase(clubs)){
						bean.setClubCode("TT");
					}else if("THE LONDON P & I CLUB".equalsIgnoreCase(clubs)){
						bean.setClubCode("LC");
					}else if("THE STEAMSHIP MUTUAL UNDERWRITING ASSOCIATION".equalsIgnoreCase(clubs)){
						bean.setClubCode("SSM");
					}
				}else {
					alertMsg = "type Format is Wrong or empty . Excel file cannot be uploaded.";
					return alertMsg;
				}
				
				Cell remarks = row.getCell(8);

				if (remarks == null) {
					bean.setRemarks("-");
				}else if (remarks.getCellType() == 1) {
					String remarksg = checkNullValue(remarks.getStringCellValue()).trim();
					bean.setRemarks(remarksg);
				}else {
					bean.setRemarks("-");
				}
				
				
			/*	Cell quarter = row.getCell(7);

				if (quarter == null) {
					alertMsg = "quarter is empty. Excel file cannot be uploaded.";
					return alertMsg;
				}else if (remarks.getCellType() == 1) {
					String quarte = checkNullValue(quarter.getStringCellValue()).trim();
					bean.setQuarter(quarte);
				}else {
					alertMsg = "quarter Format is Wrong. Excel file cannot be uploaded.";
					return alertMsg;
				}
			 */
				pilist.add(bean);
			} 
			
			
			 
		}
		
		fileWrite(file, filePath, fileExtn);
		if (alertMsg == null || "".equals(alertMsg)) {
			 quantityAlert=piApprovalDAO.insertUploadData(pilist);
			if (quantityAlert.contains("uploaded successfully!")) {
				quantityAlert = quantityAlert;
			} else {
				quantityAlert = alertMsg;
			}
		} else {
			quantityAlert = alertMsg;
		}
	
	}catch (Exception e) {
		e.printStackTrace();
		String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
		quantityAlert =error[0] + "-" + error[1];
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
