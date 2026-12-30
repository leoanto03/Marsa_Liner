package com.feedertech.finance.invoice.miscinvoicerequest;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.master.user.UserDetail;
@Service
public class MiscInvoiceRequestServiceImpl implements MiscInvoiceRequestService {
	
	@Autowired
	MiscInvoiceRequestDAO MiscInvoiceRequestDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public boolean delete(String subGrpAcctCode) throws Exception {
		return MiscInvoiceRequestDAO.delete(subGrpAcctCode);
	}
	
	@Override
	public List<MiscInvoiceRequestBean> getCountryList() throws Exception {
		return MiscInvoiceRequestDAO.getCountryList();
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
public MiscInvoiceRequestResultBean uploadlistfile(MultipartFile file, String pic,String mloshtname, String activityType) {		
	String alertMsg = "", quantityAlert = "";		
	StringBuffer sb = new StringBuffer();		
	boolean result = false;		
	List<MiscInvoiceRequestBean> membersList = new ArrayList<>();
	MiscInvoiceRequestResultBean resultbean = new MiscInvoiceRequestResultBean();
/*	String filepath = ConfigurationProps.slotMessageFilesPath+ "/TransDischargeLoad";
	DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");*/
	String path = "";
	
	Integer rowCnt=0;
	List<String> errorList = new ArrayList<>();
	try {	
		
	 	String fileName = file.getOriginalFilename();		
		org.apache.poi.ss.usermodel.Workbook wb_xssf; // Declare XSSF		
		// workBook		
		org.apache.poi.ss.usermodel.Workbook wb_hssf; // Declare HSSF		
		// WorkBook		
		Sheet sheet = null; // sheet can be used as common for XSSF and HSSF		
		// WorkBook		
		if (fileName.endsWith("xlsx")) {		
			wb_xssf = new XSSFWorkbook(file.getInputStream());		
			sheet = wb_xssf.getSheetAt(0);		
		}		
		if (fileName.endsWith("xls")) {		
			// 97 to 2003 format use HSSF class		
			POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());		
			wb_hssf = new HSSFWorkbook(fs);		
			sheet = wb_hssf.getSheetAt(0);		
		}		
				
			MiscInvoiceRequestBean bean1 = new MiscInvoiceRequestBean();
		
			
			List<MiscInvoiceRequestBean> list1 = new ArrayList<>();		
			for (int rowCount = 1; rowCount <= sheet.getLastRowNum(); rowCount++) {	
				
				String error= "";
				MiscInvoiceRequestBean bean = new MiscInvoiceRequestBean();		
				Row row = sheet.getRow(rowCount);		
				if (row != null) {		
										
					Cell cust1 = row.getCell(0);		
					if(cust1 == null || cust1.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " MLO  should not be empty";
						System.out.println(error);
						
					}
					else {
	
						String str1=cust1.getStringCellValue().trim().toUpperCase();
						if(str1.equals(mloshtname))
						{
	            		bean.setCustomerCode(cust1.getStringCellValue().trim());
						}
							else{
								
								error = error + "\n" + "Row" + rowCnt +" " +mloshtname +" Excel Customer is different in selected customer";
							}
												
					}
								
					Cell containerno = row.getCell(1);		
					if(containerno == null || containerno.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " Container No  should not be empty";
						System.out.println(error);
						
					}
					else if (containerno.getCellType() == 1 || containerno.getCellType() == 2) {
						bean.setContainerNo(checkData(containerno.getStringCellValue().trim()));
					} else if (containerno.getCellType() == 0) {
						bean.setContainerNo(checkData(String.valueOf(Math.round(containerno.getNumericCellValue()))));
					} else if (containerno.getCellType() == 3 || containerno.getCellType() == 4 || containerno.getCellType() == 5) {
						bean.setContainerNo("");
					}
											
					
					Cell size = row.getCell(2);		
					if(size == null || size.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " size  should not be empty";
						System.out.println(error);
						
					}else if (size.getCellType() == 1 || size.getCellType() == 2) {
							bean.setSize(checkData(size.getStringCellValue().trim()));
						} else if (size.getCellType() == 0) {
							bean.setSize(checkData(String.valueOf(Math.round(size.getNumericCellValue()))));
						} else if (size.getCellType() == 3 || size.getCellType() == 4 || size.getCellType() == 5) {
							bean.setSize("");
						}
						
					
					
					Cell pol = row.getCell(3);		
					if(pol == null || pol.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " pol  should not be empty";
						System.out.println(error);
						
					}
					else if (pol.getCellType() == 1 || pol.getCellType() == 2) {
						bean.setPol(checkData(pol.getStringCellValue().trim()));
					} else if (pol.getCellType() == 0) {
						bean.setPol(checkData(String.valueOf(Math.round(pol.getNumericCellValue()))));
					} else if (pol.getCellType() == 3 || pol.getCellType() == 4 || pol.getCellType() == 5) {
						bean.setPol("");
					}
					
					
					Cell pot = row.getCell(4);		
					if(pot == null || pot.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " pot  should not be empty";
						System.out.println(error);
						
					}else if (pot.getCellType() == 1 || pot.getCellType() == 2) {
						bean.setPot(checkData(pot.getStringCellValue().trim()));
					} else if (pot.getCellType() == 0) {
						bean.setPot(checkData(String.valueOf(Math.round(pot.getNumericCellValue()))));
					} else if (pot.getCellType() == 3 || pot.getCellType() == 4 || pot.getCellType() == 5) {
						bean.setPot("");
					}
										
					
					Cell pod = row.getCell(5);		
					if(pod == null || pod.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " pod  should not be empty";
						System.out.println(error);
						
					}else if (pod.getCellType() == 1 || pod.getCellType() == 2) {
						bean.setPod(checkData(pod.getStringCellValue().trim()));
					} else if (pod.getCellType() == 0) {
						bean.setPod(checkData(String.valueOf(Math.round(pod.getNumericCellValue()))));
					} else if (pod.getCellType() == 3 || pod.getCellType() == 4 || pod.getCellType() == 5) {
						bean.setPod("");
					}
					
					Cell disrotation = row.getCell(6);		
					if(disrotation == null || disrotation.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " pod  should not be empty";
						System.out.println(error);
						
					}else if (disrotation.getCellType() == 1 || disrotation.getCellType() == 2) {
						bean.setDisc_rotation(checkData(disrotation.getStringCellValue().trim()));
					} else if (disrotation.getCellType() == 0) {
						bean.setDisc_rotation(checkData(String.valueOf(Math.round(disrotation.getNumericCellValue()))));
					} else if (disrotation.getCellType() == 3 || disrotation.getCellType() == 4 || disrotation.getCellType() == 5) {
						bean.setDisc_rotation("");
					}
					
					
					Cell loadrotation = row.getCell(7);		
					if(loadrotation == null || loadrotation.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " loadrotation  should not be empty";
						System.out.println(error);
						
					}else if (loadrotation.getCellType() == 1 || loadrotation.getCellType() == 2) {
						bean.setLoad_rotation(checkData(loadrotation.getStringCellValue().trim()));
					} else if (loadrotation.getCellType() == 0) {
						bean.setLoad_rotation(checkData(String.valueOf(Math.round(loadrotation.getNumericCellValue()))));
					} else if (loadrotation.getCellType() == 3 || loadrotation.getCellType() == 4 || loadrotation.getCellType() == 5) {
						bean.setLoad_rotation("");
					}
					
					Cell imco = row.getCell(8);		
					if(imco == null || imco.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setImco("");
						
					}else if (imco.getCellType() == 1 || imco.getCellType() == 2) {
						bean.setImco(checkData(imco.getStringCellValue().trim()));
					} else if (imco.getCellType() == 0) {
						bean.setImco(checkData(String.valueOf(Math.round(imco.getNumericCellValue()))));
					} else if (imco.getCellType() == 3 || imco.getCellType() == 4 || imco.getCellType() == 5) {
						bean.setImco("");
					}
					
					
					
					Cell unno = row.getCell(9);		
					if(unno == null || unno.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setUnno("");
						
					}else if (unno.getCellType() == 1 || unno.getCellType() == 2) {
						bean.setUnno(checkData(unno.getStringCellValue().trim()));
					} else if (unno.getCellType() == 0) {
						bean.setUnno(checkData(String.valueOf(Math.round(unno.getNumericCellValue()))));
					} else if (unno.getCellType() == 3 || unno.getCellType() == 4 || unno.getCellType() == 5) {
						bean.setUnno("");
					}
					
					
					Cell oog = row.getCell(10);		
					if(oog == null || oog.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setOog("");
						
					}else if (oog.getCellType() == 1 || oog.getCellType() == 2) {
						bean.setOog(checkData(oog.getStringCellValue().trim()));
					} else if (oog.getCellType() == 0) {
						bean.setOog(checkData(String.valueOf(Math.round(oog.getNumericCellValue()))));
					} else if (oog.getCellType() == 3 || oog.getCellType() == 4 || oog.getCellType() == 5) {
						bean.setOog("");
					}
					
					
					Cell temp = row.getCell(11);		
					if(temp == null || temp.getCellType() == Cell.CELL_TYPE_BLANK) {
						bean.setTemp("");
						
					}else if (temp.getCellType() == 1 || temp.getCellType() == 2) {
						bean.setTemp(checkData(temp.getStringCellValue().trim()));
					} else if (temp.getCellType() == 0) {
						bean.setTemp(checkData(String.valueOf(Math.round(temp.getNumericCellValue()))));
					} else if (temp.getCellType() == 3 || temp.getCellType() == 4 || temp.getCellType() == 5) {
						bean.setTemp("");
					}
					
					
					/*Cell activitytype = row.getCell(12);		
					if(activitytype == null || activitytype.getCellType() == Cell.CELL_TYPE_BLANK) {
						error = error + "\n" + "Row" + rowCnt + " loadrotation  should not be empty";
						System.out.println(error);
						
					}*/
					
					//else {
					/*String Activity_Type[]= {"ITT REQUEST", "DATA AMMENDMENT", "OUT OF LIST", "POD CHANGE", "STACK CHANGE",  
						"MISC SERVICE REQUEST", "LOAD/DISH DELETION","BULK TRANSFER","MECCRC REPAIR", "REFER REPAIRS"};
						
					int length = Activity_Type.length;
					boolean flag = false;
					
					for(int i=0; i<length; i++){	
						
						String activityType = activitytype.getStringCellValue().trim().toUpperCase();
						String actType = Activity_Type[i];
						
						if(actType.equals(activityType)){
							flag = true;
												
						}
						}*/
					
							
							
					//if(flag==true){
						    System.out.println("row " + rowCnt + " " + bean.getContainerNo() + " " + bean.getCustomerCode() + " "
						+ bean.getSize() + " " + bean.getPol() + " " + bean.getPot() + " " + bean.getPod()+ " " 
						+ String.valueOf(Math.round(disrotation.getNumericCellValue())) + " " + String.valueOf(Math.round(loadrotation.getNumericCellValue())) + " " + activityType);
							
							String validation = MiscInvoiceRequestDAO.getContainer(containerno.getStringCellValue().trim(),
									String.valueOf(Math.round(disrotation.getNumericCellValue())));	
							
							if(validation.equalsIgnoreCase("NOTVALID"))
							{
								
								error = error + "\n" + "Row" + rowCnt + "   " +containerno.getStringCellValue()+" not a valid container";
								
							}
							
							else{
								String discrotation = String.valueOf(Math.round(disrotation.getNumericCellValue()));
								
								//MISC DUPLICATION CHECK//
								/*String duplicate = MiscInvoiceRequestDAO.getDuplicateContainer(containerno.getStringCellValue(), discrotation , cust1.getStringCellValue());	// duplicate container check
								
								if(duplicate.equalsIgnoreCase("NOTVALID")){
									
									error = error + "\n" + "Row" + rowCnt +" " +containerno.getStringCellValue()+" Container Already Exists";
																		
								}else{
									
									//bean.setActivity_type(activitytype.getStringCellValue().trim());
									
								}*/
								//MISC DUPLICATION CHECK//
							}
					/*}else{
						error = error + "\n" + "Row" + rowCnt + " " +activitytype.getStringCellValue()+" not a valid Activity Type";

					}*/
							
							
						//}	
						
					
				 	UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
					String userId = userDetails.getUserId();	
							
					membersList.add(bean);
					
					if (!error.equalsIgnoreCase("")) {
						errorList.add(error);
					}										   				   
					
			}	
				rowCnt++;
			
			}if (errorList.size() == 0) {
				result = MiscInvoiceRequestDAO.updateList(membersList,pic,mloshtname, activityType);
				
				
			} 	if (errorList.size() > 0) {
				
				result=false;
				List<String> answer = new ArrayList<>();

				for (String str : errorList)
					for (String s : str.split("\n")) {
						if (!s.isEmpty()) {
							answer.add(s);
						}

					}
			
				resultbean.setErrorList(answer);							
			} 				
			   resultbean.setSuccess(result);
			
	}catch (Exception e) {		
		e.printStackTrace();		
			
	}		
	return 	resultbean;		
}

@Override
public void insertFiles(String referenceNo, String filename, String path) {
	MiscInvoiceRequestDAO.insertFiles(referenceNo,filename,path);
	
}

@Override
public List<MiscInvoiceRequestBean> getReferenceNoList() {
	return MiscInvoiceRequestDAO.getReferenceNoList();
}


@Override
public List<MiscInvoiceRequestBean> getActivityTypeList() {
	return MiscInvoiceRequestDAO.getActivityTypeList();
}

@Override
public MiscInvoiceRequestBean checkFile(String refernceNo, String fileName) {
	return MiscInvoiceRequestDAO.checkFile(refernceNo, fileName);
}

public String checkData(String value) {
	try {
		final String STRIPPED_CHARS = " \t\u00A0\u1680\u180e\u2000\u200a\u202f\u205f\u3000";
		value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : StringUtils.strip(value, STRIPPED_CHARS).trim();
	} catch (Exception e) {

		return "";
	}

	return value;
}

public int checkIntData(String value) {
	int data=0;
	try {
		data = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? 0 : Integer.parseInt(value.trim());
	} catch (Exception e) {

		return 0;
	}

	return data;
}


@Override
public void excelExport(MiscInvoiceRequestBean miscInvoiceRequestBean, String filepath, String fileNme) {
	String Formcode = "F3619";
	String Exporttype=".xlsx";
	String ExportName="MiscInvoiceReport";
	
	try {
		// Create HSSFWork Book
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
		mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
		mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
		mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

		XSSFFont font = workbook.createFont();

		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
		font.setColor(HSSFColor.BLACK.index);
		font.setFontHeightInPoints((short) 15);

		mainHeaderStyle.setFont(font);

		/**
		 * Style For Focus on SubHeader
		 */

		XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
		subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		XSSFFont font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
		font1.setColor(HSSFColor.BLACK.index);
		font1.setFontHeightInPoints((short) 10);
		subHeaderStyle.setFont(font1);

		// Create a blank sheet
		XSSFSheet excelsheet = workbook.createSheet("MiscInvoiceReport");
		setExcelMainHeader(excelsheet, mainHeaderStyle);
		setExcelSubHeader(excelsheet, subHeaderStyle);
		setExcelRows(miscInvoiceRequestBean, excelsheet, workbook, subHeaderStyle);
		String fileName = null;
		if (fileNme != null) {
			fileName = fileNme;
		} else {
			fileName = "MiscInvoiceReport";
		}
		writeExcel(workbook, filepath, fileName);
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);

	} catch (Exception e) {
		e.printStackTrace();
	}

}

private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
	Row row = excelsheet.createRow(0);
	excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 15));
	Cell cell = row.createCell((short) 0);
	cell.setCellStyle(mainHeaderstyle);
	cell.setCellValue("Misc Invoice Report");

}

private void setExcelRows(MiscInvoiceRequestBean miscInvoiceRequestBean, XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle) {
	MiscInvoiceRequestBean objBean = new MiscInvoiceRequestBean();
	
	String fromdate = miscInvoiceRequestBean.getFromDate();
	String todate = miscInvoiceRequestBean.getToDate();
	String customer = miscInvoiceRequestBean.getCustomer();
	
	try {
		
		XSSFCellStyle my_style2 = workbook.createCellStyle();
		XSSFFont font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints((short) 10);

		my_style2.setFont(font1);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		XSSFCellStyle merge_style = workbook.createCellStyle();
		XSSFFont fontmerge = workbook.createFont();
		fontmerge.setFontHeight((short) 200);
		fontmerge.setFontName("Arial");
		fontmerge.setColor(HSSFColor.BLACK.index);
		fontmerge.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
		fontmerge.setFontHeightInPoints((short) 10);
		my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
		merge_style.setFont(fontmerge);

		my_style2.setFont(font1);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		
		XSSFCellStyle my_style3 = workbook.createCellStyle();
		XSSFFont font2 = workbook.createFont();
		font2.setFontHeight((short) 200);
		font2.setFontName("Arial");
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
		font2.setFontHeightInPoints((short) 10);

		my_style3.setFont(font2);
		my_style3.setWrapText(true);
		my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

		XSSFCellStyle my_style4 = workbook.createCellStyle();
		XSSFFont font5 = workbook.createFont();
		font5.setFontHeight((short) 200);
		font5.setFontName("Arial");
		font5.setColor(HSSFColor.BLACK.index);
		font5.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);

		font5.setFontHeightInPoints((short) 10);
		my_style4.setFont(font5);
		my_style4.setWrapText(true);
		my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		my_style4.setFillBackgroundColor(IndexedColors.RED.getIndex());
		my_style4.setFillPattern(CellStyle.ALIGN_FILL);
		
		XSSFCellStyle totalStyle = workbook.createCellStyle();
		XSSFFont font3 = workbook.createFont();
		font3.setFontHeight((short) 200);
		font3.setFontName("Arial");
		font3.setColor(HSSFColor.BLACK.index);
		font3.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
		font3.setFontHeightInPoints((short) 10);

		totalStyle.setFont(font3);
		totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
		totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		XSSFCellStyle totalStyle1 = workbook.createCellStyle();
		XSSFFont font4 = workbook.createFont();
		font4.setFontHeight((short) 200);
		font4.setFontName("Arial");
		font4.setColor(HSSFColor.BLACK.index);
		font4.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
		font4.setFontHeightInPoints((short) 10);

		totalStyle1.setFont(font4);
		totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

		int rCount = 5;
		
		

		List<MiscInvoiceRequestBean> objrow = MiscInvoiceRequestDAO.generateExcelExport(fromdate, todate, customer);
		for (MiscInvoiceRequestBean rows : objrow) {

			Row row = excelsheet.createRow((short) rCount);
			
			for(int i=0; i<14; i++){
				excelsheet.autoSizeColumn(i);
			}
			
			int count = 0;
			
			Cell cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue((String.valueOf(rows.getRefernceNo())));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getPic()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getActivityName()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getCustomerCode()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getCustomer()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getContainerNo()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getDisc_rotation()));
						
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue((String.valueOf(rows.getSize())));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getDate()));
						
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getPol()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getPod()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getPot()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getImco()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getUnno()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getOog()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getTemp()));	
						
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getLoad_rotation()));
			
			rCount = rCount + 1;
		}

	} catch (Exception e) {
		e.printStackTrace();
	}
}

private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
	try {
		int count = 0;
		Row row = excelsheet.createRow((short) 4);
		row.setHeight((short) 1000);
		subHeaderStyle.setWrapText(true);

		Cell cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("REFERENCE NO");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("PIC");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("ACTIVITY TYPE");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("CUSTOMER SHORT NAME");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("CUSTOMER");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue( "CONTAINER NO");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("DISC ROTATION");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("SIZE");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("DATE");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POL");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POD");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POT");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("IMCO");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("UNNO");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("OOG");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("TEMP");
	
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("LOAD ROTATION");
		

	} catch (Exception e) {
		e.printStackTrace();
	}
}



private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
	String fileName = null;
	if (!filePathName.equals("MiscInvoiceReport")) {
		//fileName = filePath +"/" + filePathName + ".xlsx";
		fileName = filePath + filePathName + ".xlsx";
	} else {
		//fileName = filePath +"/" + "MiscInvoiceReport.xlsx";
		fileName = filePath  + "MiscInvoiceReport.xlsx";
	}

	System.out.println("file name");
	System.out.println(fileName);
	FileOutputStream fileOut = null;
	try {
		fileOut = new FileOutputStream(fileName);
		System.out.println(fileName);
		workbook.write(fileOut);
	} catch (IOException e) {
		e.printStackTrace();
	} finally {
		try {
			fileOut.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}



@Override
public void exportExcelOutboundCarrier(MiscInvoiceRequestBean miscInvoiceRequestBean, String filepath, String fileNme) {

	String Formcode = "F3619";
	String Exporttype=".xls";
	String ExportName="SummaryOfOutboundCarrier";
	
	try {
		// Create HSSFWork Book
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
		mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
		mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
		mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		mainHeaderStyle.setFillBackgroundColor(IndexedColors.LIGHT_BLUE.getIndex());
		mainHeaderStyle.setFillForegroundColor(HSSFColor.SKY_BLUE.index);
		mainHeaderStyle.setFillPattern(mainHeaderStyle.SOLID_FOREGROUND);
		mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

		XSSFFont font = workbook.createFont();

		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
		font.setColor(HSSFColor.BLACK.index);
		font.setFontHeightInPoints((short) 15);

		mainHeaderStyle.setFont(font);

		/**
		 * Style For Focus on SubHeader
		 */

		XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
		subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		subHeaderStyle.setFillBackgroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
		subHeaderStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);

		XSSFFont font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
		font1.setColor(HSSFColor.BLACK.index);
		font1.setFontHeightInPoints((short) 10);
		subHeaderStyle.setFont(font1);

		// Create a blank sheet
		XSSFSheet excelsheet = workbook.createSheet("MiscInvoiceReport");
		setExcelMainHeader1(excelsheet, mainHeaderStyle);
		setExcelSubHeader1(excelsheet, subHeaderStyle);
		setExcelRows1(miscInvoiceRequestBean, excelsheet, workbook, subHeaderStyle);
		String fileName = null;
		if (fileNme != null) {
			fileName = fileNme;
		} else {
			fileName = "SummaryOfOutboundCarrier";
		}
		writeExcel1(workbook, filepath, fileName);
		
		ExportLogBean exportLogBean = new ExportLogBean();
		exportLogBean.setFormcode(Formcode);
		exportLogBean.setExporttype(Exporttype);
		exportLogBean.setExportName(ExportName);
		exportdao.InsertExportLog(exportLogBean);
	} catch (Exception e) {
		e.printStackTrace();
	}

}

private void setExcelMainHeader1(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
	Row row = excelsheet.createRow(0);
	excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 9));
	Cell cell = row.createCell((short) 0);
	cell.setCellStyle(mainHeaderstyle);
	cell.setCellValue("Summary Of Outbound Carrier");

}

private void setExcelRows1(MiscInvoiceRequestBean miscInvoiceRequestBean, XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle) {
	MiscInvoiceRequestBean objBean = new MiscInvoiceRequestBean();
	
	String fromdate = miscInvoiceRequestBean.getFrDate();
	String todate = miscInvoiceRequestBean.gettDate();
	String customer = miscInvoiceRequestBean.getCustomerName();
	
	try {
		
		XSSFCellStyle my_style2 = workbook.createCellStyle();
		XSSFFont font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints((short) 10);

		my_style2.setFont(font1);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		
		XSSFCellStyle my_style3 = workbook.createCellStyle();
		XSSFFont font2 = workbook.createFont();
		font2.setFontHeight((short) 200);
		font2.setFontName("Arial");
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
		font2.setFontHeightInPoints((short) 10);

		my_style3.setFont(font2);
		my_style3.setWrapText(true);
		my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		
		XSSFCellStyle my_style4 = workbook.createCellStyle();
		XSSFFont font5 = workbook.createFont();
		font5.setFontHeight((short) 200);
		font5.setFontName("Arial");
		font5.setColor(HSSFColor.BLACK.index);
		font5.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);

		font5.setFontHeightInPoints((short) 10);
		my_style4.setFont(font5);
		my_style4.setWrapText(true);
		my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		my_style4.setFillBackgroundColor(IndexedColors.RED.getIndex());
		my_style4.setFillPattern(CellStyle.ALIGN_FILL);
		

		XSSFCellStyle merge_style = workbook.createCellStyle();
		XSSFFont fontmerge = workbook.createFont();
		fontmerge.setFontHeight((short) 200);
		fontmerge.setFontName("Arial");
		fontmerge.setColor(HSSFColor.BLACK.index);
		fontmerge.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
		fontmerge.setFontHeightInPoints((short) 10);
		my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
		merge_style.setFont(fontmerge);

		my_style2.setFont(font1);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		
		

		
		XSSFCellStyle totalStyle = workbook.createCellStyle();
		XSSFFont font3 = workbook.createFont();
		font3.setFontHeight((short) 200);
		font3.setFontName("Arial");
		font3.setColor(HSSFColor.BLACK.index);
		font3.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
		font3.setFontHeightInPoints((short) 10);

		totalStyle.setFont(font3);
		totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
		totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		XSSFCellStyle totalStyle1 = workbook.createCellStyle();
		XSSFFont font4 = workbook.createFont();
		font4.setFontHeight((short) 200);
		font4.setFontName("Arial");
		font4.setColor(HSSFColor.BLACK.index);
		font4.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
		font4.setFontHeightInPoints((short) 10);

		totalStyle1.setFont(font4);
		totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
		totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

		int rCount = 4;
		
		

		List<MiscInvoiceRequestBean> objrow = MiscInvoiceRequestDAO.excelOutboundCarrier(fromdate, todate, customer);
		for (MiscInvoiceRequestBean rows : objrow) {

			Row row = excelsheet.createRow((short) rCount);
			
			for(int i=0; i<14; i++){
				excelsheet.autoSizeColumn(i);
			}
			
			int count = 0;
			
			Cell cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getCustomer()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getContainerNo()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getDisc_rotation()));
						
			cell = row.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue((String.valueOf(rows.getSize())));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getDischargeDt()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getPol()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getPod()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getPot1()));
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style3);
			cell.setCellValue(String.valueOf(rows.getNoOfOutBount()));
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(String.valueOf(rows.getLoad_rotation()));
			
			
			
						
			
			
			rCount = rCount + 1;
		}

	} catch (Exception e) {
		e.printStackTrace();
	}
}

private void setExcelSubHeader1(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
	try {
		int count = 0;
		Row row = excelsheet.createRow((short) 3);
		row.setHeight((short) 1000);
		subHeaderStyle.setWrapText(true);
		
		Cell cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("CUSTOMER");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue( "CONTAINER NO");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("DISC ROTATION");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("SIZE");

	    cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("DISCHARGE DATE");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POL");

		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POD");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("POT");
		
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("NO OF TIMES OUTBOUND CARRIER CHANGED");
		
		cell = row.createCell(count++);
		cell.setCellStyle(subHeaderStyle);
		cell.setCellValue("FINAL OUTBOUND LOAD ROTATION");
		
		

	} catch (Exception e) {
		e.printStackTrace();
	}
}



private void writeExcel1(XSSFWorkbook workbook, String filePath, String filePathName) {
	String fileName = null;
	if (!filePathName.equals("SummaryOfOutboundCarrier")) {
		//fileName = filePath +"/" + filePathName + ".xlsx";
		fileName = filePath  + filePathName + ".xlsx";
	} else {
		//fileName = filePath +"/" + "SummaryOfOutboundCarrier.xlsx";
		fileName = filePath  + "SummaryOfOutboundCarrier.xlsx";
	}

	System.out.println("file name");
	System.out.println(fileName);
	FileOutputStream fileOut = null;
	try {
		fileOut = new FileOutputStream(fileName);
		System.out.println(fileName);
		workbook.write(fileOut);
	} catch (IOException e) {
		e.printStackTrace();
	} finally {
		try {
			fileOut.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}




	
																																											
																																											
}
