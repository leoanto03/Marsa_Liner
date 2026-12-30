package com.feedertech.commercial.EWApproval;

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

import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.util.ConfigurationProps;

@Service
public class EWApprovalServiceImpl implements EWApprovalService {
	@Autowired
	EWApprovalDAO hmApprovalDAO;

	@Override
	public EWApprovalResultBean getHMApprovalList(String selYear,String selVessel) {
		return hmApprovalDAO.getHMApprovalList(selYear, selVessel);
	}
	
	@Override
	public EWApprovalResultBean getVesselQtrAmt(String selYear,String vessel) {
		return hmApprovalDAO.getVesselQtrAmt(selYear,vessel);
	}

	@Override
	public EWApprovalResultBean saveHMDetail(EWApproval hmApproval) {
		// TODO Auto-generated method stub
		return hmApprovalDAO.saveHMDetail(hmApproval);
	}

	@Override
	public EWApprovalResultBean update(EWApprovalDtlBean hmApproval) {
		return hmApprovalDAO.update(hmApproval);
	}

	@Override
	public EWApprovalResultBean AprroveWarRisk(EWApproval hmApproval) {
		return hmApprovalDAO.AprroveWarRisk(hmApproval);
	}

	@Override
	public EWApprovalResultBean sendMail(EWApprovalDtlBean hmApproval) {
		return hmApprovalDAO.sendMail(hmApproval);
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
			fileName = filePath + "/Hm_Approval_" + filePathStr + "_" + dateTime + "." + fileExt;
			File f = new File(fileName);

			if (f.exists()) {
				System.out.println("File existed");
				Random rand = new Random();
				int randNo = rand.nextInt(50);
				fileName = filePath + "/Hm_Approval_" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;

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
	
	@Override
	public String uploadFile(MultipartFile file) {
		String alertMsg ="",quantityAlert="";
		List<EWApprovalDtlBean> hmlist = new ArrayList<EWApprovalDtlBean>();
		try{
			HashMap<String, String> vesselMap = new HashMap<String, String>();
			vesselMap = hmApprovalDAO.geInsurancevesselList();
			
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			
			String fileName = file.getOriginalFilename();
			Sheet sheet = null;
			String filePath = "HM_Approval_"+file.getOriginalFilename();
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
				EWApprovalDtlBean bean = new EWApprovalDtlBean();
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
						String vessel = checkNullValue(vesselName.getStringCellValue()).trim().toUpperCase();
						/*if (checkNullValue(vesselMap.get(vessel)).isEmpty()) {
							alertMsg = rowCount + " Row "+vessel+" vessel  Not Present in system . Excel file cannot be uploaded.";
							return alertMsg;
						} else {*/
							bean.setVesselName(vessel);
						//}
					/*	String vesselNamed = checkNullValue(vesselName.getStringCellValue()).trim();
						bean.setVesselName(vesselNamed);*/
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
				/*	if(keyFlag ==false){
						alertMsg = rowCount + " Row - "+bean.getVesselName()+" - "+bean.getYear()+"Premium not present. Excel file cannot be uploaded.";
						return alertMsg;
					}*/
				/*	boolean keyFlag = vesselMap.containsKey(bean.getVesselName());
					boolean keyFlag1 = vesselMap.containsValue(bean.getYear());
					if(keyFlag != true && keyFlag1 != true){
						alertMsg = rowCount + " Row - "+bean.getVesselName()+" - "+bean.getYear()+"Premium not present. Excel file cannot be uploaded.";
						return alertMsg;
					} */
					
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
						bean.setActualAmount(Double.parseDouble(amountg));
						System.out.println(amount.getStringCellValue() + amountg);
					}else if (amount.getCellType() == 0) {
						bean.setActualAmount(Double.parseDouble(String.valueOf(amount.getNumericCellValue())));
						System.out.println(Double.parseDouble(String.valueOf(amount.getNumericCellValue())));
					}else {
						alertMsg = "Amount Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					Cell remarks = row.getCell(6);

					if (remarks == null) {
						bean.setRemarks("-");
					}else if (remarks.getCellType() == 1) {
						String remarksg = checkNullValue(remarks.getStringCellValue()).trim();
						bean.setRemarks(remarksg);
					}else {
						bean.setRemarks("-");
					}
					
					Cell type = row.getCell(7);
					
					if (type == null) {
						alertMsg = "Type is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (type.getCellType() == 1) {
						String typeg = checkNullValue(type.getStringCellValue()).trim();
						bean.setInsType(typeg);
					}else {
						alertMsg = "Type Format is Wrong. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					/*if(!vesselMap.containsKey(hmApprovalDAO.getVesselCode(bean.getVesselName())) && !vesselMap.containsValue(bean.getYear()) ){
						 alertMsg = rowCount + "Row  Premium not exist. Excel file cannot be uploaded.";
							return alertMsg;
					 }
					
					boolean amountCheck=false;
					amountCheck = hmApprovalDAO.checkAmount(bean);
					if(amountCheck == false){
						 alertMsg =rowCount + " Already premium paid for sub vessel and year. Excel file cannot be uploaded.";
							return alertMsg;
					 }*/
					 
					
					
					hmlist.add(bean);
				} 
			}
			  fileWrite(file, filePath, fileExtn);
			if (alertMsg == null || "".equals(alertMsg)) {
				 quantityAlert=hmApprovalDAO.insertUploadData(hmlist);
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

	@Override
	public	CommonUtilityResultBean getCLVessel(){
		return hmApprovalDAO.getCLVessel();
	}
	
	@Override
	public EWApprovalResultBean ApprovedList(String year,String vessel) {
		return hmApprovalDAO.ApprovedList(year, vessel);
	}
}
