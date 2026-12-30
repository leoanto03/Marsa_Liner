package com.feedertech.operation.report.auditInventory;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Color;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.tsslotMessage.TsSlotMessageDAO;
import com.feedertech.salesmktg.quotation.QuotationDAO;

import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@Transactional
@Service
public class AuditInventoryUploadServiceImpl implements AuditInventoryUploadService {

	@Autowired
	AuditInventoryUploadDAO objAuditInventoryUploadDAO;
	@Autowired
	TsSlotMessageDAO objTsSlotMessageDAO;
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	QuotationDAO quotationDAO;
	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}
	@Override
	public String uploadFile(MultipartFile file, String filepath) {
		String alert = "";
		try {
			
			//Workbook wb = WorkbookFactory.create(file.getInputStream());
			//int numberofsheet = wb.getNumberOfSheets();
		
		
			InputStream myxls = file.getInputStream();
			String fileExtn = GetFileExtension(file.getOriginalFilename());
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			Sheet sheet = null; // sheet can be used as common for XSSF and HSSF
			// WorkBook
			 
			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(myxls);
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(myxls);
				wb_xssf = new HSSFWorkbook(fs);

				sheet = wb_xssf.getSheetAt(0);
			}

			 
			//for (int i = 0; i < numberofsheet; i++) {
				 
				List<AuditInventoryUploadBean> list = new ArrayList<>();
				for (int rowCount = 1; rowCount <= sheet.getLastRowNum(); rowCount++) {
					int rownume=rowCount+1;
					AuditInventoryUploadBean bean=new AuditInventoryUploadBean();
					Row row = sheet.getRow(rowCount);
				 	String pol = "", pod = "", mlo = "", exvoyage = "", d20 = "0", d40 = "0", m20 = "0", m40 = "0", voyageno = "",ship="";
				 	if (row == null) {
				 		
				 	}
				 	else if ((row.getCell((short) 2) == null || row.getCell((short) 2).getCellType() == Cell.CELL_TYPE_BLANK) 
							&& (row.getCell((short) 0) == null || row.getCell((short) 0).getCellType() == Cell.CELL_TYPE_BLANK)  
							&& (row.getCell((short) 1) == null || row.getCell((short) 1).getCellType() == Cell.CELL_TYPE_BLANK)  ) {
						 
					}
				 	else {
				 	
						Cell disccell = row.getCell((short) 0);
						if (disccell == null) {
						} else if (disccell.getCellType() == 1) {
							bean.setDischarge_load(checkData(disccell.getStringCellValue()).trim());
						}else if (disccell.getCellType() == 0) {
							bean.setDischarge_load(checkStringToDouble(disccell.getNumericCellValue()).trim());
						}
						
						Cell uaecell = row.getCell((short) 1);
						if (uaecell == null) {
						} else if (uaecell.getCellType() == 1) {
							bean.setUaeport(checkData(uaecell.getStringCellValue()).trim());
						}else if (uaecell.getCellType() == 0) {
							alert = "Row : "+rownume +" #    :  UAE shouble be text    in system  ";
							 return  alert;
						}
						Cell origincell = row.getCell((short) 2);
						if (origincell == null) {
						} else if (origincell.getCellType() == 1) {
							bean.setOriginport(checkData(origincell.getStringCellValue()).trim());
						}else if (origincell.getCellType() == 0) {
							alert = "Row : "+rownume +" #    :  Origin port shouble be text  in system  ";
							 return  alert;
						}
						if(!checkData(bean.getUaeport()).isEmpty() && !checkData(bean.getDischarge_load()).isEmpty() 
				 				&&   !checkData(bean.getOriginport()).isEmpty() ){
						if (objTsSlotMessageDAO.checkPort(checkData(bean.getUaeport()).trim()) == 0) {
							alert = "Row : "+rownume +" # " +bean.getUaeport() + " : UAE Port not available  in system  ";
							 return  alert;
						}  
						

						if (objTsSlotMessageDAO.checkPort(checkData(bean.getOriginport()).trim()) == 0) {
							alert = "Row : "+rownume +" # " +bean.getOriginport() + " : ORIGIN Port not available  in system  ";
							 return  alert;
						}  
						Cell finalcell = row.getCell((short) 3);
						if (finalcell == null) {
						} else if (finalcell.getCellType() == 1) {
							bean.setFinalport(checkData(finalcell.getStringCellValue()).trim());
						}else if (finalcell.getCellType() == 0) {
							alert = "Row : "+rownume +" #    : Final port shouble be text  in system  ";
							 return  alert;
						}
						
						if (objTsSlotMessageDAO.checkPort(checkData(bean.getFinalport()).trim()) == 0) {
							alert = "Row : "+rownume +" # " +bean.getFinalport() + " : FINAL Port not available  in system  ";
							 return  alert;
						}  
						Cell dischaVessecell = row.getCell((short) 4);
						if (dischaVessecell == null) {
						} else if (dischaVessecell.getCellType() == 1) {
							bean.setDischargeVessel(checkData(dischaVessecell.getStringCellValue()).trim());
						}else if (dischaVessecell.getCellType() == 0) {
							alert = "Row : "+rownume +" #    : Dis Vessel shouble be text  in system  ";
							 return  alert;
						}
						
						Cell dismoncell = row.getCell((short) 5);
						if (dismoncell == null) {
						} else if (dismoncell.getCellType() == 1) {
							bean.setDischarmonth(checkData(dismoncell.getStringCellValue()).trim());
						}else if (dismoncell.getCellType() == 0) {
							bean.setDischarmonth("");
						}
						
						Cell disdateCell = row.getCell((short) 6);
						if (disdateCell == null) {
						} else if (disdateCell.getCellType() == 1) {
							bean.setDischarDate(checkData(disdateCell.getStringCellValue()).trim());
						}else if (disdateCell.getCellType() == 0) {
							bean.setDischarDate("");
						}
						
						Cell custcell = row.getCell((short) 7);
						if (custcell == null) {
						} else if (custcell.getCellType() == 1) {
							bean.setCustomer(checkData(custcell.getStringCellValue()).trim());
						}else if (custcell.getCellType() == 0) {
							alert = "Row : "+rownume +" #    : Customer shouble be text  in system  ";
							 return  alert;
						}
						String mloid = quotationDAO.getcheckmloisexists(bean.getCustomer());
						if ("".equals(mloid)) {

							alert = "Row : "+rownume +" #  Customer is not available ";
							return alert;

						} else {
							bean.setCustomer(mloid);

						}
						Cell shipcell = row.getCell((short) 8);
						if (shipcell == null) {
						} else if (shipcell.getCellType() == 1) {
							bean.setShipmentTerms(checkData(shipcell.getStringCellValue()).trim());
						}else if (shipcell.getCellType() == 0) {
							alert = "Row : "+rownume +" #    : Shipment Terms shouble be text  in system  ";
							 return  alert;
						}
						
						if(!checkData(bean.getShipmentTerms()).equals("TBL") && !checkData(bean.getShipmentTerms()).equals("CYFO")
								&& !checkData(bean.getShipmentTerms()).equals("FICY") &&   !checkData(bean.getShipmentTerms()).equals("STACKUSAGE")){
							alert = "Row : "+rownume +" # " +bean.getShipmentTerms() + " : Shipement Terms should be TBL,CYFO,FICY and STACKUSAGE   ";
							 return  alert;
						}
						
						Cell breackdowncell = row.getCell((short) 9);
						if (breackdowncell == null) {
						} else if (breackdowncell.getCellType() == 1) {
							bean.setBreakdown(checkData(breackdowncell.getStringCellValue()).trim());
						}else if (breackdowncell.getCellType() == 0) {
							bean.setBreakdown("");
						}
						
						Cell laden20cell = row.getCell((short) 10);
						if (laden20cell == null) {
						} else if (laden20cell.getCellType() == 1) {
							bean.setLaden20(checkIntegerData(laden20cell.getStringCellValue()));
						}else if (laden20cell.getCellType() == 0) { 
							bean.setLaden20((int) laden20cell.getNumericCellValue());
						}
						
						
						
						Cell laden40cell = row.getCell((short) 11);
						if (laden40cell == null) {
						} else if (laden40cell.getCellType() == 1) {
							bean.setLaden40(checkIntegerData(laden40cell.getStringCellValue()));
						}else if (laden40cell.getCellType() == 0) { 
							bean.setLaden40((int) laden40cell.getNumericCellValue());
						}
						
						Cell empty20cell = row.getCell((short) 12);
						if (empty20cell == null) {
						} else if (empty20cell.getCellType() == 1) {
							bean.setEmpty20(checkIntegerData(empty20cell.getStringCellValue()));
						}else if (empty20cell.getCellType() == 0) { 
							bean.setEmpty40((int) empty20cell.getNumericCellValue());
						}
						
						
						Cell empty40cell = row.getCell((short) 13);
						if (empty40cell == null) {
						} else if (empty40cell.getCellType() == 1) {
							bean.setEmpty40(checkIntegerData(empty40cell.getStringCellValue()));
						}else if (empty40cell.getCellType() == 0) { 
							bean.setEmpty40((int) empty40cell.getNumericCellValue());
						}
						
						
						Cell totalmovescell = row.getCell((short) 14);
						if (totalmovescell == null) {
						} else if (totalmovescell.getCellType() == 1) {
							bean.setTotalmoves(checkIntegerData(totalmovescell.getStringCellValue()));
						}else if (totalmovescell.getCellType() == 0) { 
							bean.setTotalmoves((int) totalmovescell.getNumericCellValue());
						}
						
						Cell totalteuscell = row.getCell((short) 15);
						if (totalteuscell == null) {
						} else if (totalteuscell.getCellType() == 1) {
							bean.setTotalteus(checkIntegerData(totalteuscell.getStringCellValue()));
						}else if (totalteuscell.getCellType() == 0) { 
							bean.setTotalteus((int) totalteuscell.getNumericCellValue());
						}
						
				 
						Cell connrotcell = row.getCell((short) 16);
						if (connrotcell == null) {
						} else if (connrotcell.getCellType() == 1) {
							bean.setConnrotation(checkData(connrotcell.getStringCellValue()));
						}else if (connrotcell.getCellType() == 0) { 
							bean.setConnrotation(checkStringToDouble(connrotcell.getNumericCellValue()));
						}
						
						Cell connVslcell = row.getCell((short) 17);
						if (connVslcell == null) {
						} else if (connVslcell.getCellType() == 1) {
							bean.setConnvoyage(checkData(connVslcell.getStringCellValue()));
						}else if (connVslcell.getCellType() == 0) { 
							bean.setConnvoyage(checkStringToDouble(connVslcell.getNumericCellValue()));
						}
						if(checkData(bean.getShipmentTerms()).equals("TBL") ||  checkData(bean.getShipmentTerms()).equals("CYFO")){
							int count=objAuditInventoryUploadDAO.getVoyage(bean.getConnvoyage());
							if(count==0){
								alert = "Row : "+rownume +" # " +bean.getConnvoyage() + " : voyage not available in system  ";
								 return  alert;
							}
						
						}
								
						
						Cell connMCell = row.getCell((short) 18);
						if (connMCell == null) {
						} else if (connMCell.getCellType() == 1) {
							bean.setConnmonth(checkData(connMCell.getStringCellValue()));
						}else if (connMCell.getCellType() == 0) { 
							bean.setConnmonth(checkStringToDouble(connMCell.getNumericCellValue()));
						}
						 
						
						Cell conndateCell = row.getCell((short) 19);
						if (conndateCell == null) {
						} else if (conndateCell.getCellType() == 1) {
							bean.setConnDate(checkData(conndateCell.getStringCellValue()));
						}else if (conndateCell.getCellType() == 0) { 
							bean.setConnDate(checkStringToDouble(conndateCell.getNumericCellValue()));
						}
						
						
						
						
						Cell timeCell = row.getCell((short) 20);
						if (timeCell == null) {
						} else if (timeCell.getCellType() == 1) {
							bean.setTime(checkData(timeCell.getStringCellValue()));
						}else if (timeCell.getCellType() == 0) { 
							bean.setTime(checkStringToDouble(timeCell.getNumericCellValue()));
						}
						 
						Cell sailCell = row.getCell((short) 21);
						if (sailCell == null) {
						} else if (sailCell.getCellType() == 1) {
							bean.setSailingport(checkData(sailCell.getStringCellValue()));
						}else if (sailCell.getCellType() == 0) { 
							bean.setSailingport(checkStringToDouble(sailCell.getNumericCellValue()));
						}
						
						Cell etapodCell = row.getCell((short) 22);
						if (etapodCell == null) {
						} else if (etapodCell.getCellType() == 1) {
							bean.setEtapod(checkData(etapodCell.getStringCellValue()));
						}else if (etapodCell.getCellType() == 0) { 
							bean.setEtapod(checkStringToDouble(etapodCell.getNumericCellValue()));
						}
						
						Cell DWELLINGCell = row.getCell((short) 23);
						if (DWELLINGCell == null) {
						} else if (DWELLINGCell.getCellType() == 1) {
							bean.setDwelling_time(checkData(DWELLINGCell.getStringCellValue()));
						}else if (DWELLINGCell.getCellType() == 0) { 
							bean.setDwelling_time(checkStringToDouble(DWELLINGCell.getNumericCellValue()));
						}
						 
						Cell ageningDate = row.getCell((short) 24);
						if (ageningDate == null) {
						} else if (ageningDate.getCellType() == 1) {
							bean.setAgeing_days(checkData(ageningDate.getStringCellValue()));
						}else if (ageningDate.getCellType() == 0) { 
							bean.setAgeing_days(checkStringToDouble(ageningDate.getNumericCellValue()));
						}
						
						Cell finaldaystorage = row.getCell((short) 25);
						if (finaldaystorage == null) {
						} else if (finaldaystorage.getCellType() == 1) {
							bean.setFinal_day_storage(checkData(finaldaystorage.getStringCellValue()));
						}else if (finaldaystorage.getCellType() == 0) { 
							bean.setFinal_day_storage(checkStringToDouble(finaldaystorage.getNumericCellValue()));
						}
						
						Cell remarks = row.getCell((short) 26);
						if (remarks == null) {
						} else if (remarks.getCellType() == 1) {
							bean.setRemarks(checkData(remarks.getStringCellValue()));
						}else if (remarks.getCellType() == 0) { 
							bean.setRemarks(checkStringToDouble(remarks.getNumericCellValue()));
						}

						Cell loadsubmit = row.getCell((short) 27);
						if (loadsubmit == null) {
						} else if (loadsubmit.getCellType() == 1) {
							bean.setLoad_submit(checkData(loadsubmit.getStringCellValue()));
						}else if (loadsubmit.getCellType() == 0) { 
							bean.setLoad_submit(checkStringToDouble(loadsubmit.getNumericCellValue()));
						}
						Cell remarks1 = row.getCell((short) 28);
						if (remarks1 == null) {
						} else if (remarks1.getCellType() == 1) {
							bean.setRemarks1(checkData(remarks1.getStringCellValue()));
						}else if (remarks1.getCellType() == 0) { 
							bean.setRemarks1(checkStringToDouble(remarks1.getNumericCellValue()));
						}

						list.add(bean);
				 	}
					}
					/*int count = objAuditInventoryUploadDAO.checkTransEntry(pol, pod, mlo, exvoyage, d20, d40, m20, m40, voyageno,ship);
					if (count >  0) {
						list.add(rowCount);
						 sheet.removeRow(row);
					}*/

				}
				for (int j = list.size() - 1; j >= 0; j--) {
					//removeRow(sheet, j);
					 
				}
				
			//}
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

			String fileupload = ConfigurationProps.slotMessageFilesPath+ "/YardAuditInventory";
			String path = fileupload +"/" + FILE_DATE_FORMAT.format(new Date()) +"_"+userId+ "_" + file.getOriginalFilename();
			objAuditInventoryUploadDAO.insert(list,file.getOriginalFilename(),path) ;
			
			File checkfile = new File(fileupload);
			if (!checkfile.exists())
				checkfile.mkdir();

			 File convFile = new File(path);

			 FileOutputStream fos = new FileOutputStream(convFile);
			 fos.write(file.getBytes());
			 fos.close();
			
			
			

		} catch (Exception e) {
			e.printStackTrace();
			alert= "unable to upload data "+e.getMessage();
		}
		return alert;
	}
	
	@Override
	public String uploadFileCont(MultipartFile file, String filepath) {
		String alert = "";
		try {
			
			//Workbook wb = WorkbookFactory.create(file.getInputStream());
			//int numberofsheet = wb.getNumberOfSheets();
		
			 
			InputStream myxls = file.getInputStream();
			String fileExtn = GetFileExtension(file.getOriginalFilename());
			org.apache.poi.ss.usermodel.Workbook wb_xssf=null;
			Sheet sheet = null; // sheet can be used as common for XSSF and HSSF
			// WorkBook
			XSSFCellStyle style1 = null;
			
			XSSFCellStyle	style2=null;
			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(myxls);
				sheet = wb_xssf.getSheetAt(0);
			
				style1 = (XSSFCellStyle) wb_xssf.createCellStyle();
				XSSFFont headerFont1 = (XSSFFont) wb_xssf.createFont();
				headerFont1.setBold(true);
				style1.setFillForegroundColor(IndexedColors.DARK_RED.getIndex());
				style1.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
				style1.setFont(headerFont1);
				style2 = (XSSFCellStyle) wb_xssf.createCellStyle();
					XSSFFont headerFont2 = (XSSFFont) wb_xssf.createFont();
					headerFont2.setBold(true);
					style2.setFillForegroundColor(IndexedColors.DARK_GREEN.getIndex());
					style2.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
					style2.setFont(headerFont2);
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {				 
				POIFSFileSystem fs = new POIFSFileSystem(myxls);
				wb_xssf = new HSSFWorkbook(fs);
				style1 = (XSSFCellStyle) wb_xssf.createCellStyle();
				XSSFFont headerFont1 = (XSSFFont) wb_xssf.createFont();
				headerFont1.setBold(true);
				style1.setFillForegroundColor(IndexedColors.DARK_RED.getIndex());
				style1.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
				style1.setFont(headerFont1);
				style2 = (XSSFCellStyle) wb_xssf.createCellStyle();
					XSSFFont headerFont2 = (XSSFFont) wb_xssf.createFont();
					headerFont2.setBold(true);
					style2.setFillForegroundColor(IndexedColors.DARK_GREEN.getIndex());
					style2.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
					style2.setFont(headerFont2);
				sheet = wb_xssf.getSheetAt(0);
				
				 
				
			}
			
		
			java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/M/yyyy HH:mm");


				List<AuditInventoryContBean> list = new ArrayList<>();
				for (int rowCount = 1; rowCount <= sheet.getLastRowNum(); rowCount++) {
					int rownume=rowCount+1;
					AuditInventoryContBean bean=new AuditInventoryContBean();
					Row row = sheet.getRow(rowCount);

				 	if (row == null) {
				 		
				 	}
				 	else if ((row.getCell((short) 2) == null || row.getCell((short) 2).getCellType() == Cell.CELL_TYPE_BLANK) 
							&& (row.getCell((short) 0) == null || row.getCell((short) 0).getCellType() == Cell.CELL_TYPE_BLANK)  
							&& (row.getCell((short) 1) == null || row.getCell((short) 1).getCellType() == Cell.CELL_TYPE_BLANK)  ) {
						 
					}
					
				 
				 	else {
				 	
						Cell port_Code = row.getCell((short) 0);
						if (port_Code == null) {
						} else if (port_Code.getCellType() == 1) {
							bean.setPort_Code(checkData(port_Code.getStringCellValue()).trim());
						}else if (port_Code.getCellType() == 0) {
							bean.setPort_Code(checkStringToDouble(port_Code.getNumericCellValue()).trim());
						}
						
						Cell terminal_Id = row.getCell((short) 1);
						if (terminal_Id == null) {
						} else if (terminal_Id.getCellType() == 1) {
							bean.setTerminal_Id(checkData(terminal_Id.getStringCellValue()).trim());
						}else if (terminal_Id.getCellType() == 0) {
							bean.setTerminal_Id(checkData(String.valueOf(terminal_Id.getNumericCellValue())).trim());
						}
						Cell agent_Code = row.getCell((short) 2);
						if (agent_Code == null) {
						} else if (agent_Code.getCellType() == 1) {
							bean.setAgent_Code(checkData(agent_Code.getStringCellValue()).trim());
						}else if (agent_Code.getCellType() == 0) {
							bean.setAgent_Code(checkData(String.valueOf(agent_Code.getNumericCellValue())).trim());
						}
					 

					 
						Cell line_Code = row.getCell((short) 3);
						if (line_Code == null) {
						} else if (line_Code.getCellType() == 1) {
							bean.setLine_Code(checkData(line_Code.getStringCellValue()).trim());
						}else if (line_Code.getCellType() == 0) {
							bean.setLine_Code(checkData(String.valueOf(line_Code.getNumericCellValue())).trim());
						}
					 
						Cell container_No = row.getCell((short) 4);
						if (container_No == null) {
						} else if (container_No.getCellType() == 1) {
							bean.setContainer_No(checkData(container_No.getStringCellValue()).trim());
						}else if (container_No.getCellType() == 0) {
							bean.setContainer_No(checkData(String.valueOf(container_No.getNumericCellValue())).trim());
						}
						
						Cell iso_Code = row.getCell((short) 5);
						if (iso_Code == null) {
						} else if (iso_Code.getCellType() == 1) {
							bean.setIso_Code(checkData(iso_Code.getStringCellValue()).trim());
						}else if (iso_Code.getCellType() == 0) {
							bean.setIso_Code(checkData(String.valueOf(iso_Code.getNumericCellValue())).trim());
						}
						
						Cell designation = row.getCell((short) 6);
						if (designation == null) {
						} else if (designation.getCellType() == 1) {
							bean.setDesignation(checkData(designation.getStringCellValue()).trim());
						}else if (designation.getCellType() == 0) {
							bean.setDesignation(checkData(String.valueOf(designation.getNumericCellValue())).trim()); 
						}
						
						Cell category = row.getCell((short) 7);
						if (category == null) {
						} else if (category.getCellType() == 1) {
							bean.setCategory(checkData(category.getStringCellValue()).trim());
						}else if (category.getCellType() == 0) {
							bean.setCategory(checkData(String.valueOf(category.getNumericCellValue())).trim());
						}
						Cell category_Status = row.getCell((short) 8);
						if (category_Status == null) {
						} else if (category_Status.getCellType() == 1) {
							bean.setCategory_Status(checkData(category_Status.getStringCellValue()).trim());
						}else if (category_Status.getCellType() == 0) {
							bean.setCategory_Status(checkData(String.valueOf(category_Status.getNumericCellValue())).trim());
						}
						
						 
						Cell discharge_Date = row.getCell((short) 9);
						if (discharge_Date == null) {
						} else if (discharge_Date.getCellType() == 1) {
							bean.setDischarge_Date(checkData(discharge_Date.getStringCellValue()).trim());
						}else if (discharge_Date.getCellType() == 0) {
							bean.setDischarge_Date(formatter.format(discharge_Date.getDateCellValue()));
						 
						}
						
						Cell discharge_Rotation = row.getCell((short) 10);
						if (discharge_Rotation == null) {
						} else if (discharge_Rotation.getCellType() == 1) {
							bean.setDischarge_Rotation(checkData(discharge_Rotation.getStringCellValue()));
						}else if (discharge_Rotation.getCellType() == 0) { 
							bean.setDischarge_Rotation(checkData(String.valueOf(discharge_Rotation.getNumericCellValue())).trim());
						}
						
						
						
						Cell vessel_Name = row.getCell((short) 11);
						if (vessel_Name == null) {
						} else if (vessel_Name.getCellType() == 1) {
							bean.setVessel_Name(checkData(vessel_Name.getStringCellValue()));
						}else if (vessel_Name.getCellType() == 0) { 
							bean.setVessel_Name(checkData(String.valueOf(vessel_Name.getNumericCellValue())).trim());
						}
					
						Cell voyage_No = row.getCell((short) 12);
						if (voyage_No == null) {
						} else if (voyage_No.getCellType() == 1) {
							bean.setVoyage_No(checkData(voyage_No.getStringCellValue()));
						}else if (voyage_No.getCellType() == 0) { 
							bean.setVoyage_No(checkData(String.valueOf(voyage_No.getNumericCellValue())).trim());
						}
						
						Cell stop_Flag = row.getCell((short) 16);
						if (stop_Flag == null) {
						} else if (stop_Flag.getCellType() == 1) {
							bean.setStop_Flag(checkData(stop_Flag.getStringCellValue()));
						}else if (stop_Flag.getCellType() == 0) { 
							bean.setStop_Flag(checkData(String.valueOf(stop_Flag.getNumericCellValue())).trim());
						}
						
						Cell vgm_Weight = row.getCell((short) 41);
						if (vgm_Weight == null) {
						} else if (vgm_Weight.getCellType() == 1) {
							bean.setVgm_Weight(checkData(vgm_Weight.getStringCellValue()));
						}else if (vgm_Weight.getCellType() == 0) { 
							bean.setVgm_Weight(checkData(String.valueOf(vgm_Weight.getNumericCellValue())).trim());
						}
						
						Cell inspection_Status = row.getCell((short) 40);
						if (inspection_Status == null) {
						} else if (inspection_Status.getCellType() == 1) {
							bean.setInspection_Status(checkData(inspection_Status.getStringCellValue()));
						}else if (inspection_Status.getCellType() == 0) { 
							bean.setInspection_Status(checkData(String.valueOf(inspection_Status.getNumericCellValue())).trim());
						}
						
						Cell heavy_Duty_Flag = row.getCell((short) 39);
						if (heavy_Duty_Flag == null) {
						} else if (heavy_Duty_Flag.getCellType() == 1) {
							bean.setHeavy_Duty_Flag(checkData(heavy_Duty_Flag.getStringCellValue()));
						}else if (heavy_Duty_Flag.getCellType() == 0) { 
							bean.setHeavy_Duty_Flag(checkData(String.valueOf(heavy_Duty_Flag.getNumericCellValue())).trim());
						}
						
						Cell plan_Load_Rotation = row.getCell((short) 38);
						if (plan_Load_Rotation == null) {
						} else if (plan_Load_Rotation.getCellType() == 1) {
							bean.setPlan_Load_Rotation(checkData(plan_Load_Rotation.getStringCellValue()));
						}else if (plan_Load_Rotation.getCellType() == 0) { 
							bean.setPlan_Load_Rotation(checkData(String.valueOf(plan_Load_Rotation.getNumericCellValue())).trim());
						}
						
						Cell imdg_PageNo = row.getCell((short) 37);
						if (imdg_PageNo == null) {
						} else if (imdg_PageNo.getCellType() == 1) {
							bean.setImdg_PageNo(checkData(imdg_PageNo.getStringCellValue()));
						}else if (imdg_PageNo.getCellType() == 0) { 
							bean.setImdg_PageNo(checkData(String.valueOf(imdg_PageNo.getNumericCellValue())).trim());
						}
						
						Cell un_No = row.getCell((short) 36);
						if (un_No == null) {
						} else if (un_No.getCellType() == 1) {
							bean.setUn_No(checkData(un_No.getStringCellValue()));
						}else if (un_No.getCellType() == 0) { 
							bean.setUn_No(checkData(String.valueOf(un_No.getNumericCellValue())).trim());
						}
						Cell imco = row.getCell((short) 35);
						if (imco == null) {
						} else if (imco.getCellType() == 1) {
							bean.setImco(checkData(imco.getStringCellValue()));
						}else if (imco.getCellType() == 0) { 
							bean.setImco(checkData(String.valueOf(imco.getNumericCellValue())).trim());
						}
						
						Cell out_Of_Gaug = row.getCell((short) 34);
						if (out_Of_Gaug == null) {
						} else if (out_Of_Gaug.getCellType() == 1) {
							bean.setOut_Of_Gaug(checkData(out_Of_Gaug.getStringCellValue()));
						}else if (out_Of_Gaug.getCellType() == 0) { 
							bean.setOut_Of_Gaug(checkData(String.valueOf(out_Of_Gaug.getNumericCellValue())).trim());
						}
						
						Cell contr_Weight = row.getCell((short) 33);
						if (contr_Weight == null) {
						} else if (contr_Weight.getCellType() == 1) {
							bean.setContr_Weight(checkData(contr_Weight.getStringCellValue()));
						}else if (contr_Weight.getCellType() == 0) { 
							bean.setContr_Weight(checkData(String.valueOf(contr_Weight.getNumericCellValue())).trim());
						}
						
						Cell seal_No = row.getCell((short) 32);
						if (seal_No == null) {
						} else if (seal_No.getCellType() == 1) {
							bean.setSeal_No(checkData(seal_No.getStringCellValue()));
						}else if (seal_No.getCellType() == 0) { 
							bean.setSeal_No(checkData(String.valueOf(seal_No.getNumericCellValue())).trim());
						}
						
						Cell agent_Bkg_RefNo = row.getCell((short) 31);
						if (agent_Bkg_RefNo == null) {
						} else if (agent_Bkg_RefNo.getCellType() == 1) {
							bean.setAgent_Bkg_RefNo(checkData(agent_Bkg_RefNo.getStringCellValue()));
						}else if (agent_Bkg_RefNo.getCellType() == 0) { 
							bean.setAgent_Bkg_RefNo(checkData(String.valueOf(agent_Bkg_RefNo.getNumericCellValue())).trim());
						}
						Cell doc_No = row.getCell((short) 30);
						if (doc_No == null) {
						} else if (doc_No.getCellType() == 1) {
							bean.setDoc_No(checkData(doc_No.getStringCellValue()));
						}else if (doc_No.getCellType() == 0) { 
							bean.setDoc_No(checkData(String.valueOf(doc_No.getNumericCellValue())).trim());
						}
						Cell doc_Type = row.getCell((short) 29);
						if (doc_Type == null) {
						} else if (doc_Type.getCellType() == 1) {
							bean.setDoc_Type(checkData(doc_Type.getStringCellValue()));
						}else if (doc_Type.getCellType() == 0) { 
							bean.setDoc_Type(checkData(String.valueOf(doc_Type.getNumericCellValue())).trim());
						}
						
						Cell out_Of_List = row.getCell((short) 28);
						if (out_Of_List == null) {
						} else if (out_Of_List.getCellType() == 1) {
							bean.setOut_Of_List(checkData(out_Of_List.getStringCellValue()));
						}else if (out_Of_List.getCellType() == 0) { 
							bean.setOut_Of_List(checkData(String.valueOf(out_Of_List.getNumericCellValue())).trim());
						}
						Cell leakg = row.getCell((short) 27);
						if (leakg == null) {
						} else if (leakg.getCellType() == 1) {
							bean.setLeakg(checkData(leakg.getStringCellValue()));
						}else if (leakg.getCellType() == 0) { 
							bean.setLeakg(checkData(String.valueOf(leakg.getNumericCellValue())).trim());
						}
						
						Cell consg = row.getCell((short) 26);
						if (consg == null) {
						} else if (consg.getCellType() == 1) {
							bean.setConsg(checkData(consg.getStringCellValue()));
						}else if (consg.getCellType() == 0) { 
							bean.setConsg(checkData(String.valueOf(consg.getNumericCellValue())).trim());
						}
						
						Cell reefer = row.getCell((short) 25);
						if (reefer == null) {
						} else if (reefer.getCellType() == 1) {
							bean.setReefer(checkData(reefer.getStringCellValue()));
						}else if (reefer.getCellType() == 0) { 
							bean.setReefer(checkData(String.valueOf(reefer.getNumericCellValue())).trim());
						}
						Cell status = row.getCell((short) 24);
						if (status == null) {
						} else if (status.getCellType() == 1) {
							bean.setStatus(checkData(status.getStringCellValue()));
						}else if (status.getCellType() == 0) { 
							bean.setStatus(checkData(String.valueOf(status.getNumericCellValue())).trim());
						}
						
						Cell discharge_Destination_Port = row.getCell((short) 23);
						if (discharge_Destination_Port == null) {
						} else if (discharge_Destination_Port.getCellType() == 1) {
							bean.setDischarge_Destination_Port(checkData(discharge_Destination_Port.getStringCellValue()));
						}else if (discharge_Destination_Port.getCellType() == 0) { 
							bean.setDischarge_Destination_Port(checkData(String.valueOf(discharge_Destination_Port.getNumericCellValue())).trim());
						}
						
						Cell load_Voyage_No = row.getCell((short) 22);
						if (load_Voyage_No == null) {
						} else if (load_Voyage_No.getCellType() == 1) {
							bean.setLoad_Voyage_No(checkData(load_Voyage_No.getStringCellValue()));
						}else if (load_Voyage_No.getCellType() == 0) { 
							bean.setLoad_Voyage_No(checkData(String.valueOf(load_Voyage_No.getNumericCellValue())).trim());
						}
						
						Cell load_Vessel = row.getCell((short) 21);
						if (load_Vessel == null) {
						} else if (load_Vessel.getCellType() == 1) {
							bean.setLoad_Vessel(checkData(load_Vessel.getStringCellValue()));
						}else if (load_Vessel.getCellType() == 0) { 
							bean.setLoad_Vessel(checkData(String.valueOf(load_Vessel.getNumericCellValue())).trim());
						}
						
						Cell load_Rotation = row.getCell((short) 20);
						if (load_Rotation == null) {
						} else if (load_Rotation.getCellType() == 1) {
							bean.setLoad_Rotation(checkData(load_Rotation.getStringCellValue()));
						}else if (load_Rotation.getCellType() == 0) { 
							bean.setLoad_Rotation(checkData(String.valueOf(load_Rotation.getNumericCellValue())).trim());
						}
						Cell damage_Reason = row.getCell((short) 19);
						if (damage_Reason == null) {
						} else if (damage_Reason.getCellType() == 1) {
							bean.setDamage_Reason(checkData(damage_Reason.getStringCellValue()));
						}else if (damage_Reason.getCellType() == 0) { 
							bean.setDamage_Reason(checkData(String.valueOf(damage_Reason.getNumericCellValue())).trim());
						}
						
						Cell damaged = row.getCell((short) 18);
						if (damaged == null) {
						} else if (damaged.getCellType() == 1) {
							bean.setDamaged(checkData(damaged.getStringCellValue()));
						}else if (damaged.getCellType() == 0) { 
							bean.setDamaged(checkData(String.valueOf(damaged.getNumericCellValue())).trim());
						}
						
						Cell stop_Reason = row.getCell((short) 17);
						if (stop_Reason == null) {
						} else if (stop_Reason.getCellType() == 1) {
							bean.setStop_Reason(checkData(stop_Reason.getStringCellValue()));
						}else if (stop_Reason.getCellType() == 0) { 
							bean.setStop_Reason(checkData(String.valueOf(stop_Reason.getNumericCellValue())).trim());
						}
						Cell days_Stored = row.getCell((short) 15);
						if (days_Stored == null) {
						} else if (days_Stored.getCellType() == 1) {
							bean.setDays_Stored(checkData(days_Stored.getStringCellValue()));
						}else if (days_Stored.getCellType() == 0) { 
							bean.setDays_Stored(checkData(String.valueOf(days_Stored.getNumericCellValue())).trim());
						}
						
						Cell current_Location = row.getCell((short) 14);
						if (current_Location == null) {
						} else if (current_Location.getCellType() == 1) {
							bean.setCurrent_Location(checkData(current_Location.getStringCellValue()));
						}else if (current_Location.getCellType() == 0) { 
							bean.setCurrent_Location(checkData(String.valueOf(current_Location.getNumericCellValue())).trim());
						}
						
						
						Cell return_Date = row.getCell((short) 13);
						if (return_Date == null) {
						} else if (return_Date.getCellType() == 1) {
							bean.setReturn_Date(checkData(return_Date.getStringCellValue()));
						}else if (return_Date.getCellType() == 0) { 
							bean.setReturn_Date(checkData(String.valueOf(return_Date.getNumericCellValue())).trim());
						}
					 

						list.add(bean);
						int count = objAuditInventoryUploadDAO.checkContainerPending(bean.getContainer_No());
						//Sheet sheet1 = wb.getSheetAt(0); 
						//Row row1=sheet1.getRow(rowCount);
						if (count >  0) {
							sheet.removeRow(row);
							/*CellStyle cellStyle3 = wb_xssf.createCellStyle();
					        cellStyle3.setFillForegroundColor(IndexedColors.GREEN.getIndex());
					        cellStyle3.setFillPattern(CellStyle.SOLID_FOREGROUND);
							for(int i=0;i<42;i++){
								Cell cell = row.getCell((short) i);
								
								if(cell!=null){
									cell.setCellStyle(cellStyle3);
								}else{
									cell=row.createCell(i);
									cell.setCellStyle(cellStyle3);
								}
								
							}
							Cell cell=row.createCell(43);
							cell.setCellStyle(cellStyle3);
							cell.setCellValue("MATCHING");*/
					             
					       					 
							 
						} else{ 
							CellStyle cellStyle3 = wb_xssf.createCellStyle();
					        cellStyle3.setFillForegroundColor(IndexedColors.LIGHT_ORANGE.getIndex());
					        cellStyle3.setFillPattern(CellStyle.SOLID_FOREGROUND);
							for(int i=0;i<42;i++){
								Cell cell = row.getCell((short) i);
							
								if(cell!=null){
									cell.setCellStyle(cellStyle3);
								}else{
									cell=row.createCell(i);
									cell.setCellStyle(cellStyle3);
								}
								
							}
							/*Cell cell=row.createCell(43);
							cell.setCellStyle(cellStyle3);
							cell.setCellValue("PENDING");*/
						}
					}
				 
					}
					

				
				for (int j = list.size() - 1; j >= 0; j--) {
					//removeRow(sheet, j);
					 
				}
				
			//}
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			
			DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

			String fileupload = ConfigurationProps.slotMessageFilesPath+ "/YardAuditInventory";
			String path = fileupload +"/" + FILE_DATE_FORMAT.format(new Date()) +"_"+userId+ "_" + file.getOriginalFilename();
			alert=	objAuditInventoryUploadDAO.insertConta(list,file.getOriginalFilename(),path) ;
			
			File checkfile = new File(fileupload);
			if (!checkfile.exists())
				checkfile.mkdir();

			 File convFile = new File(path);

			 FileOutputStream fos = new FileOutputStream(convFile);
			 fos.write(file.getBytes());
			 fos.close();
			
			 File outWB = new File(filepath);
			 FileOutputStream fos1 = new FileOutputStream(outWB);
			 wb_xssf.write(fos1);
			 fos1.close();
			 
			System.out.println(outWB);

		} catch (Exception e) {
			e.printStackTrace();
			alert= "unable to upload data "+e.getMessage();
		}
		return alert;
	}
	private static String renderColor(Color color) {
	       if(color instanceof HSSFColor) {
	          return ((HSSFColor)color).getHexString();
	       } else if(color instanceof XSSFColor) {
	          return ((XSSFColor)color).getARGBHex();
	       } else {
	          return "(none)";
	       }
	    }
	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value.trim();
		} catch (Exception e) {

			return "";
		}

		return value;
	}
	
	@Override
	public void excellexport(AuditInventoryUploadBean objWholeData, String filepath, String fileNme) {
		String Formcode = "F3433";
		String Exporttype = ".XLS";
		String ExportName = "DISCREPANCYLIST";
	
		try {
			List<AuditInventoryUploadBean> list=new ArrayList<>();
			if(objWholeData.getType().equals("search")){
				 list=objAuditInventoryUploadDAO.searchData(objWholeData);
			}else if(objWholeData.getType().equals("matching")){
				 list=objAuditInventoryUploadDAO.availableData(objWholeData);
			}else if(objWholeData.getType().equals("pending")){
				 list=objAuditInventoryUploadDAO.pendingData(objWholeData);
			}
			
			if (list.size() == 0) {
				AuditInventoryUploadBean bean=new AuditInventoryUploadBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fName = "/"+fileNme+".xls";
				String fileName = filepath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				
				 

				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("ROT NO","UAE T/S PORT","ORIGIN PORT","FINAL DEST","PRE-CARRIER VESSEL & VOY","MONTH","ARRD @T/S PORT","TBL MLO","SHIPMENT TERMS","BREAK DOWN","20'","40'","20'MT","40'MT","TTL MOVES",
							"TTL TEUS","RTN #","CONNECTING VSL","MONTH","ETA T/S PORT","Time","SAILED T/S PORT",
							"ETA POD","DWELLING TIME","AGEING DAYS","FINAL DAY OF STORAGE","REMARKS","LOAD SUBMIT","REMARKS","LOAD VOYAGE","LOAD DATE","DAYS");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "dischargerotation, uaeport, originport, finalport,dischargeVessel, discharmonth, "
	+ "            discharDate, customer, shipmentTerms, breakdown, laden20, laden40, "
	+ "            empty20, empty40, totalmoves, totalteus, connrotation,  "
	+ "            connvoyage, connmonth,connDate,   time, "
	+ "            sailingport, etapod, dwelling_time, ageing_days, final_day_storage, "
	+ "            remarks, load_submit, remarks1,currvoyage,loaddate,feedays", os);
				} catch (Exception e) {
				}
			}
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}

		
	}
	
	@Override
	public void contexcelexport(AuditInventoryContBean objWholeData, String exportFilesPath, String filename){
		String Formcode = "F3433";
		String Exporttype = ".XLS";
		String ExportName = "YAI";
		
		try {
			List<AuditInventoryContBean> list=new ArrayList<>();
			 
				 list=objAuditInventoryUploadDAO.searchcont(objWholeData);
			 
			
			if (list.size() == 0) {
				AuditInventoryContBean bean=new AuditInventoryContBean();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fName = "/"+filename+".xls";
				String fileName = exportFilesPath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
				
			

				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Port Code","Terminal Id","Agent Code","Line Code","Container No","ISO Code","Designation",
							"Category","Category Status","Discharge Date","Discharge Rotation","Vessel Name","Voyage No","Return Date","Current Location",
							"Days Stored","Stop Flag","Stop Reason","Damaged","Damage Reason","Load Rotation","Load Vessel",
							"Load Voyage No","Discharge Destination Port","Status","Reefer","Consg","Leakg","Out Of List",
							"Doc Type","Doc No","Agent Bkg RefNo","Seal No","Contr Weight","Out Of Gaug","Imco","Un No","Imdg PageNo",
							"Plan","Load Rotation","Heavy Duty Flag","Inspection Status","VGM Weight" ,"LOAD VOYAGE","LOAD DATE","DAYS");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "port_Code,terminal_Id,agent_Code,line_Code,container_No, iso_Code, designation,	category," 
+"category_Status,discharge_Date, discharge_Rotation, vessel_Name,voyage_No, return_Date, "
+"current_Location, days_Stored,stop_Flag,stop_Reason, damaged,damage_Reason,load_Rotation,"	
+"load_Vessel,load_Voyage_No, discharge_Destination_Port,status,reefer,consg,leakg,out_Of_List,"
+"doc_Type,doc_No,agent_Bkg_RefNo,seal_No,contr_Weight,out_Of_Gaug,imco,un_No,imdg_PageNo,plan,plan_Load_Rotation,"
+"heavy_Duty_Flag,inspection_Status,vgm_Weight,currvoyage,loaddate,feedays", os);
				} catch (Exception e) {
				}
			}
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}

		
	}
	public String checkStringToDouble(Double val) {
		String value="";
		try {
			value=String.valueOf(val);
		} catch (Exception e) {

			return "";
		}

		return value;
	}
	
	public int checkIntegerData(String value) {
		int val=0;
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value.trim();
			val=Integer.parseInt(value);
		} catch (Exception e) {

			return val;
		}

		return val;
	}

	public static void removeRow(Sheet sheet, int rowIndex) {
		int lastRowNum = sheet.getLastRowNum();
		if (rowIndex >= 0 && rowIndex < lastRowNum) {
			sheet.shiftRows(rowIndex + 1, lastRowNum, -1);
		}
		if (rowIndex == lastRowNum) {
			Row removingRow = sheet.getRow(rowIndex);
			if (removingRow != null) {
				sheet.removeRow(removingRow);
			}
		}
	}
	@Override
	public List<AuditInventoryUploadBean> search(AuditInventoryUploadBean objWholeData) {
		// TODO Auto-generated method stub
		return objAuditInventoryUploadDAO.searchData(objWholeData);
	}
	@Override
	public String bulkDelete(List<AuditInventoryUploadBean> list) {
		// TODO Auto-generated method stub
		return objAuditInventoryUploadDAO.bulkDelete(list);
	}
	@Override
	public List<AuditInventoryContBean> searchcont(AuditInventoryContBean objWholeData) {
		return objAuditInventoryUploadDAO.searchcont(objWholeData);
	}
}
