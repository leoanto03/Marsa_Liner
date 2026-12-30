package com.feedertech.commercial.insurance.clapproval;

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
import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.util.ConfigurationProps;

@Service
public class ClApprovalServiceImpl implements ClApprovalService {
	
	@Autowired
	ClApprovalDao lohApprovalDao;
	
	@Autowired
	HMApprovalDAO hmApprovalDAO;
	
	@Override
	public ClApprovalResultBean getClList(String year, String ownerType,String vessel) {
		return lohApprovalDao.getClList(year, ownerType,vessel);
	}
	
	@Override
	public ClApprovalResultBean getClFullList(String year, String vessel) {
		return lohApprovalDao.getClFullList(year, vessel);
	}
	
	@Override
	public ClApprovalResultBean ApprovedList(String year,String vessel) {
		return lohApprovalDao.ApprovedList(year, vessel);
	}
	
	@Override
	public ClApprovalResultBean ApprovedListWithFilter(String year,String vessel,String fromDate,String toDate) {
		return lohApprovalDao.ApprovedListWithFilter(year, vessel,fromDate,toDate);
	}
	
	@Override
	public ClApprovalResultBean getClPeriodList(String year, int period) {
		return lohApprovalDao.getClPeriodList(year, period);
	}
	
	@Override
	public ClApprovalResultBean getClVslPeriodList(String year, int period,String Vessel) {
		return lohApprovalDao.getClVslPeriodList(year, period,Vessel);
	}
	
	@Override
	public ClApprovalResultBean saveClDetailList(ClApproval lohApproval) {
		return lohApprovalDao.saveClDetailList(lohApproval);
	}
	
	@Override
	public ClApprovalResultBean saveClDetailNewScreen(ClApproval lohApproval) {
		return lohApprovalDao.saveClDetailNewScreen(lohApproval);
	}

	@Override
	public void insertFiles(String insuranceNo, String filename, String path) {
		lohApprovalDao.insertFiles(insuranceNo,filename,path);
		
	}
	
	@Override
	public ClApprovalResultBean editClDetailList(ClApproval lohApproval) {
		return lohApprovalDao.editClDetailList(lohApproval);
	}
	
	@Override
	public ClApprovalResultBean approveClDetailList(ClApprovalResultBean resultBean) {
		return lohApprovalDao.approveClDetailList(resultBean);
	}
	
	@Override
	public ClApprovalDtl sendMail(ClApprovalDtl lohApprovalDtl) {
		return lohApprovalDao.sendMail(lohApprovalDtl);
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
			fileName = filePath + "/CL_Approval_" + filePathStr + "_" + dateTime + "." + fileExt;
			File f = new File(fileName);

			if (f.exists()) {
				System.out.println("File existed");
				Random rand = new Random();
				int randNo = rand.nextInt(50);
				fileName = filePath + "/CL_Approval_" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;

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
	
	@Override
	public String uploadFile(MultipartFile file) {
		String alertMsg ="",quantityAlert="";
		List<ClApprovalDtl> hmlist = new ArrayList<>();
		try{
			HashMap<String, String> vesselMap = new HashMap<>();
			vesselMap = hmApprovalDAO.geInsurancevesselList();
			
			
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			
			String fileName = file.getOriginalFilename();
			Sheet sheet = null;
			StringBuffer sb = new StringBuffer();
			
			System.out.println(fileName);
			String filePath = "CL_Approval_"+file.getOriginalFilename();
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
				ClApprovalDtl bean = new ClApprovalDtl();
				Row row = sheet.getRow(rowCount);
				if (row != null) {

					Cell invcoieNO = row.getCell(0);
					
					if (invcoieNO == null) {
						alertMsg = "Invoice No is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (invcoieNO.getCellType() == 1) {
						String invoiceNo = checkNullValue(invcoieNO.getStringCellValue()).trim();
						bean.setInvoiceNo(invoiceNo);
					}
					else if (invcoieNO.getCellType() == 0) {
						Double No = invcoieNO.getNumericCellValue();
						String invoiceNo = No.intValue()+"";
						bean.setInvoiceNo(invoiceNo);
					}
					else {
						alertMsg = "Invoice No Format is Wrong or empty. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					Cell vesselName = row.getCell(1);
					
					if (vesselName == null) {
						alertMsg = "Vessel Name is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (vesselName.getCellType() == 1) {
						 String vesselNamed = checkNullValue(vesselName.getStringCellValue()).trim();
						Integer vesselCount = lohApprovalDao.getVesselCount(vesselNamed);

						if(vesselCount > 0){
							
							bean.setVesselName(vesselNamed);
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
						}*/
					}else {
						alertMsg = "Vessel Name Format is Wrong or empty. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					Cell year = row.getCell(2);
					
					if (year == null) {
						alertMsg = "Year is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (year.getCellType() == 1) {
						String yearg = checkNullValue(year.getStringCellValue()).trim();
						Integer insuranceCount = lohApprovalDao.getInsuranceCount(bean.getVesselName(),yearg);
						
						if(insuranceCount > 0){
							
							bean.setYear(yearg);
						}
						else{
							
							alertMsg = rowCount + " Row "+bean.getVesselName()+" vessel has no Insurance details in system . Excel file cannot be uploaded.";
							return alertMsg;
						}
					}else if (year.getCellType() == 0) {
						String yearg = getDoubleValue(String.valueOf(year.getNumericCellValue()));
						
						Integer insuranceCount = lohApprovalDao.getInsuranceCount(bean.getVesselName(),yearg);
						
						if(insuranceCount > 0){
							
							bean.setYear(yearg);
						}
						else{
							
							alertMsg = rowCount + " Row "+bean.getVesselName()+" vessel has no Insurance details in system . Excel file cannot be uploaded.";
							return alertMsg;
						}

					}else {
						alertMsg = "Year Format is Wrong or empty. Excel file cannot be uploaded.";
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
					
					Cell quarter = row.getCell(3);
					
					if (quarter == null) {
						alertMsg = "Type is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (quarter.getCellType() == 1) {
						String quarterg = checkNullValue(quarter.getStringCellValue()).trim();
						bean.setQuarter(quarterg);
					}else if (quarter.getCellType() == 0) {
						String quarterg = getDoubleValue(String.valueOf(quarter.getNumericCellValue()));
						bean.setQuarter(quarterg);
					}else {
						alertMsg = "Type Format is Wrong or empty. Excel file cannot be uploaded.";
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
						bean.setClDate(dueDated);
						System.out.println(dueDated);
					}else {
						alertMsg = "Due Date Format is Wrong or empty. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					Cell amount = row.getCell(5);
					
					if (amount == null) {
						alertMsg = "Amount is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (amount.getCellType() == 1) {
						bean.setPamount(Double.parseDouble(amount.getStringCellValue()));
					}else if (amount.getCellType() == 0) {
						bean.setPamount(amount.getNumericCellValue());
					}else {
						alertMsg = "Amount Format is Wrong or empty. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					Cell remarks = row.getCell(6);

//					if (remarks == null) {
//						alertMsg = "Remarks is empty. Excel file cannot be uploaded.";
//						return alertMsg;
//					}
					if (remarks.getCellType() == 1 || remarks.getCellType() == 3) {
						String remarksg = checkNullValue(remarks.getStringCellValue()).trim();
						bean.setRemarks(remarksg);
					}
					else if (remarks.getCellType() == 0) {
						Double re = remarks.getNumericCellValue();
						String remarksg = String.valueOf(re);
						bean.setRemarks(remarksg);
					}
					else {
						alertMsg = "Remarks Format is Wrong or empty. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					Cell installment = row.getCell(7);
					if (installment == null) {
						alertMsg = "installment is empty. Excel file cannot be uploaded.";
						return alertMsg;
					}else if (installment.getCellType() == 1) {
						String install = checkNullValue(installment.getStringCellValue()).trim();
						bean.setInstalment(install);
					}else if (installment.getCellType() == 0) {
						Double In = installment.getNumericCellValue();
						String install = String.valueOf(In);
						bean.setInstalment(install);
					}else {
						alertMsg = "installment Format is Wrong or empty. Excel file cannot be uploaded.";
						return alertMsg;
					}
					
					hmlist.add(bean);
				} 
			}
			
			if (alertMsg == null || "".equals(alertMsg)) {
				   fileWrite(file, filePath, fileExtn);
				 quantityAlert=lohApprovalDao.insertUploadData(hmlist);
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

	@Override
	public	CommonUtilityResultBean getCLVessel(){
		return lohApprovalDao.getCLVessel();
	}

	@Override
	public boolean deleteStmt(String clApprovalDtlId) {
		// TODO Auto-generated method stub
		return lohApprovalDao.deleteStmt(clApprovalDtlId);
	}
	
}
