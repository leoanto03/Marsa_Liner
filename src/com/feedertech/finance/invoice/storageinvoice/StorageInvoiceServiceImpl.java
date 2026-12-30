package com.feedertech.finance.invoice.storageinvoice;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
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
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.master.user.UserDetail;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.parser.PdfTextExtractor;
@Service
public class StorageInvoiceServiceImpl implements StorageInvoiceService {
	
	@Autowired
	StorageInvoiceDAO StorageInvoiceDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public boolean delete(String subGrpAcctCode) throws Exception {
		return StorageInvoiceDAO.delete(subGrpAcctCode);
	}
	
	@Override
	public List<StorageInvoiceBean> getCountryList() throws Exception {
		return StorageInvoiceDAO.getCountryList();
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
public StorageInvoiceResultBean uploadlistfile(MultipartFile file, String pic,String mloshtname, String activityType) {		
	String alertMsg = "", quantityAlert = "";		
	StringBuffer sb = new StringBuffer();		
	boolean result = false;		
	List<StorageInvoiceBean> membersList = new ArrayList<>();
	StorageInvoiceResultBean resultbean = new StorageInvoiceResultBean();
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
				
			StorageInvoiceBean bean1 = new StorageInvoiceBean();
		
			
			List<StorageInvoiceBean> list1 = new ArrayList<>();		
			for (int rowCount = 1; rowCount <= sheet.getLastRowNum(); rowCount++) {	
				
				String error= "";
				StorageInvoiceBean bean = new StorageInvoiceBean();		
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
								
								error = error + "\n" + "Row" + rowCnt +" " +mloshtname +"Excel Customer is different";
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
							
							String validation = StorageInvoiceDAO.getContainer(containerno.getStringCellValue().trim(),
									String.valueOf(Math.round(disrotation.getNumericCellValue())));	
							
							if(validation.equalsIgnoreCase("NOTVALID"))
							{
								
								error = error + "\n" + "Row" + rowCnt + "   " +containerno.getStringCellValue()+" not a valid container";
								
							}
							
							else{
								String discrotation = String.valueOf(Math.round(disrotation.getNumericCellValue()));
								
								//MISC DUPLICATION CHECK//
								/*String duplicate = StorageInvoiceDAO.getDuplicateContainer(containerno.getStringCellValue(), discrotation , cust1.getStringCellValue());	// duplicate container check
								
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
				result = StorageInvoiceDAO.updateList(membersList,pic,mloshtname, activityType);
				
				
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
	StorageInvoiceDAO.insertFiles(referenceNo,filename,path);
	
}

@Override
public List<StorageInvoiceBean> getReferenceNoList() {
	return StorageInvoiceDAO.getReferenceNoList();
}


@Override
public List<StorageInvoiceBean> getActivityTypeList() {
	return StorageInvoiceDAO.getActivityTypeList();
}

@Override
public StorageInvoiceBean checkFile(String refernceNo, String fileName) {
	return StorageInvoiceDAO.checkFile(refernceNo, fileName);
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
public void excelExport(StorageInvoiceBean storageInvoiceBean, String filepath, String fileNme) {
	
	
	String Formcode = "F3656";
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
		setExcelRows(storageInvoiceBean, excelsheet, workbook, subHeaderStyle);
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

private void setExcelRows(StorageInvoiceBean storageInvoiceBean, XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle) {
	StorageInvoiceBean objBean = new StorageInvoiceBean();
	
	String fromdate = storageInvoiceBean.getFromDate();
	String todate = storageInvoiceBean.getToDate();
	String customer = storageInvoiceBean.getCustomer();
	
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
		
		

		List<StorageInvoiceBean> objrow = StorageInvoiceDAO.generateExcelExport(fromdate, todate, customer);
		for (StorageInvoiceBean rows : objrow) {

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
		fileName = filePath + filePathName + ".xlsx";
	} else {
		fileName = filePath + "MiscInvoiceReport.xlsx";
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
public void exportExcelOutboundCarrier(StorageInvoiceBean storageInvoiceBean, String filepath, String fileNme) {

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
		setExcelRows1(storageInvoiceBean, excelsheet, workbook, subHeaderStyle);
		String fileName = null;
		if (fileNme != null) {
			fileName = fileNme;
		} else {
			fileName = "SummaryOfOutboundCarrier";
		}
		writeExcel1(workbook, filepath, fileName);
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

private void setExcelRows1(StorageInvoiceBean storageInvoiceBean, XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle) {
	StorageInvoiceBean objBean = new StorageInvoiceBean();
	
	String fromdate = storageInvoiceBean.getFrDate();
	String todate = storageInvoiceBean.gettDate();
	String customer = storageInvoiceBean.getCustomerName();
	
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
		
		

		List<StorageInvoiceBean> objrow = StorageInvoiceDAO.excelOutboundCarrier(fromdate, todate, customer);
		for (StorageInvoiceBean rows : objrow) {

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
		fileName = filePath + filePathName + ".xlsx";
	} else {
		fileName = filePath + "SummaryOfOutboundCarrier.xlsx";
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




//aro//

@Override
public StorageInvoiceBean uploadPdfFile(MultipartFile file, String invoice, String rotation, String linecode){
	StorageInvoiceBean successbean = new StorageInvoiceBean();
	List<StorageInvoiceBean> headerDataList = new ArrayList<>();
	//TransSummaryBean TransSummaryBean = new TransSummaryBean();

	PdfReader reader;
	try {
	//InputStream inputStream = new FileInputStream(new File("C:/Users/surya_000/Downloads/41619765.pdf"));
	reader = new PdfReader(file.getInputStream());
	int n = reader.getNumberOfPages();
	/*String invoice = "";
	String rotation = "";
	String linecode = "";*/
	String invoiceDate = "";
	int prevContNoIndex = 0;
	int prevdays = 0;
	
	ArrayList<String> containerNo = new ArrayList<>();
	ArrayList<String> containerType = new ArrayList<>();
	ArrayList<String> chargeNo = new ArrayList<>();
	ArrayList<String> conCategory = new ArrayList<>();
	ArrayList<String> constatus = new ArrayList<>();
	ArrayList<String> rate = new ArrayList<>();
	ArrayList<String> netAmt = new ArrayList<>();
	ArrayList<String> TotalAmt = new ArrayList<>();
	ArrayList<String> Days = new ArrayList<>();
	ArrayList<String> from = new ArrayList<>();
	ArrayList<String> to = new ArrayList<>();
	ArrayList<String> conDetail = new ArrayList<>();
	ArrayList<String> checkDigit = new ArrayList<>();
	ArrayList<String> fullContainerNumber = new ArrayList<>();
	ArrayList<String> qty = new ArrayList<>();
	ArrayList<String> ChargeName = new ArrayList<>();
	
	for (int i = 1; i <= n; i++) {
	String textFromPage = PdfTextExtractor.getTextFromPage(reader, i);
	String regex = "[A-Z]{4}\\d{6,7}\\s";
	Pattern pattern = Pattern.compile(regex);
	Matcher matcher = pattern.matcher(textFromPage);

	if(prevdays == -1) {
		int daysIndex = textFromPage.indexOf("DAYS",0);
		int fromIndex = textFromPage.indexOf("from",0);
		int toIndex = textFromPage.indexOf("to",fromIndex+5);
		int toend = textFromPage.indexOf(" ",toIndex+3);
		String fromdate =  textFromPage.substring(fromIndex+5, toIndex-1);
		String todate =  textFromPage.substring(toIndex+2, toend);					
		String DaysCount =  textFromPage.substring(daysIndex-4, daysIndex+4);
		fromdate= fromdate.replaceAll("\n", "");
		todate= todate.replaceAll("\n", "");
		
		Days.add(DaysCount.trim());
		from.add(fromdate.trim());
		to.add(todate.trim());
	}


	while (matcher.find()) {
		
		
		StorageInvoiceBean storageInvoiceBean = new StorageInvoiceBean();
		containerNo.add(matcher.group().trim());
		
		int startingIndex = matcher.end() + 1;
		int contStart = matcher.start();
		
		int firstNewLineIndex = textFromPage.indexOf('\n', startingIndex);
		int secondNewLineIndex = textFromPage.indexOf('\n', firstNewLineIndex+2);
		int thirdNewLineIndsecondNewLineIndexex = textFromPage.indexOf('\n', secondNewLineIndex+2);
		int conDetIndex = textFromPage.indexOf('-', startingIndex+4);
		String getchargeNumber =  textFromPage.substring(contStart-4, contStart);
		String getcontType =  textFromPage.substring(startingIndex-1, startingIndex+4);
		String getcontDet =  textFromPage.substring(startingIndex+4, conDetIndex);
		//String getOneFullContainerText =  textFromPage.substring(prevContNoIndex, startingIndex+1);
	
			String getAmountext =  textFromPage.substring(startingIndex, firstNewLineIndex);
			String getAmountext1 =  textFromPage.substring(firstNewLineIndex+1, secondNewLineIndex);
			int daysIndex = textFromPage.indexOf("DAYS",startingIndex);
			prevdays  = daysIndex;
			String fromdate ="";
			String todate = "";
			String DaysCount ="";
			if(daysIndex != -1) {						
			int fromIndex = textFromPage.indexOf("from",startingIndex);
			int toIndex = textFromPage.indexOf("to",fromIndex+5);
			int toend = textFromPage.indexOf(" ",toIndex+3);
			fromdate =  textFromPage.substring(fromIndex+5, toIndex-1);
			todate =  textFromPage.substring(toIndex+2, toend);					
			DaysCount =  textFromPage.substring(daysIndex-4, daysIndex+4);
			fromdate= fromdate.replaceAll("\n", "");
			todate= todate.replaceAll("\n", "");
			
			Days.add(DaysCount.trim());
			from.add(fromdate.trim());
			to.add(todate.trim());
			}
			
			
			String arr[] = getAmountext.split(" ");
			String arr1[] = getAmountext1.split(" ");
			int arrLength = arr.length-1;
			
			
			fullContainerNumber.add(matcher.group().trim());
			containerNo.add(matcher.group().trim().substring(0,10));
			checkDigit.add(matcher.group().trim().substring(10,11));
			chargeNo.add(getchargeNumber.trim());
			containerType.add(getcontType.trim());
			conCategory.add(arr[arrLength-6].trim());
			constatus.add(arr[arrLength-5].trim());
			qty.add(arr[arrLength-4].trim());
			rate.add(arr[arrLength-3].trim());
			netAmt.add(arr[arrLength-2].trim());
			TotalAmt.add(getAmountext1.trim());
			
			conDetail.add(getcontDet.trim());
			if(getchargeNumber.trim().equals("511")) {
				ChargeName.add("Storage Charges");
			}
			else if (getchargeNumber.trim().equals("515")) {
				ChargeName.add("Reefer Monitoring Charges");
			}
			
			
		/*	TransSummaryBean.setPort_invoice_no(invoiceNo);
			TransSummaryBean.setRotation_no(rotationNo);
			TransSummaryBean.setInvoiceDate(invoiceDate);
			TransSummaryBean.setContainer_no(matcher.group().trim().substring(0,10)); // container no
			if(matcher.group().trim().length() > 10) {
			TransSummaryBean.setCheck_digit(matcher.group().trim().substring(10,11));
			}
			
			TransSummaryBean.setRate(arr[arrLength-3].trim());
			TransSummaryBean.setNetAmt(arr[arrLength-2].trim());
			
			headerDataList.add(TransSummaryBean);*/
			storageInvoiceBean.setFull_container(matcher.group().trim());
			storageInvoiceBean.setContainer_no(matcher.group().trim().substring(0,10));
			if(matcher.group().trim().length() > 10) 
			{
				storageInvoiceBean.setCheck_digit(matcher.group().trim().substring(10,11));
			}
			storageInvoiceBean.setCharge_no(getchargeNumber.trim());
			storageInvoiceBean.setContainer_type(getcontType.trim());
			storageInvoiceBean.setCon_category(arr[arrLength-6].trim());
			storageInvoiceBean.setCon_status(arr[arrLength-5].trim());
			storageInvoiceBean.setQty(arr[arrLength-4].trim());
			storageInvoiceBean.setRate(arr[arrLength-3].trim());
			storageInvoiceBean.setNet_amount(arr[arrLength-2].trim());
			storageInvoiceBean.setTotal_amount(getAmountext1.trim());
			storageInvoiceBean.setCondetail(getcontDet.trim());
			storageInvoiceBean.setDays(DaysCount);
			storageInvoiceBean.setFromDate(fromdate);
			storageInvoiceBean.setToDate(todate);
			storageInvoiceBean.setInvoice(invoice);
			storageInvoiceBean.setRotation(rotation);
			storageInvoiceBean.setLinecode(linecode);
			headerDataList.add(storageInvoiceBean);
			prevContNoIndex = matcher.start();
	
	}
	

	}
	String filePath = null;

	
	System.out.println("ContainerNo " + Arrays.toString(containerNo.toArray()));
	System.out.println("containerType " + Arrays.toString(containerType.toArray()));
	System.out.println("chargeNo " + Arrays.toString(chargeNo.toArray()));
	System.out.println("conCategory " + Arrays.toString(conCategory.toArray()));
	System.out.println("constatus " + Arrays.toString(constatus.toArray()));
	System.out.println("rate " + Arrays.toString(rate.toArray()));
	System.out.println("netAmt " + Arrays.toString(netAmt.toArray()));
	System.out.println("TotalAmt " + Arrays.toString(TotalAmt.toArray()));
	System.out.println("Days " + Arrays.toString(Days.toArray()));
	System.out.println("from " + Arrays.toString(from.toArray()));
	System.out.println("to " + Arrays.toString(to.toArray()));
	System.out.println("conDetail " + Arrays.toString(conDetail.toArray()));
	System.out.println("fullContainerNumber " + Arrays.toString(fullContainerNumber.toArray()));
	System.out.println("fullContainerNumber " + Arrays.toString(fullContainerNumber.toArray()));
	System.out.println("qty " + Arrays.toString(qty.toArray()));
	System.out.println("ChargeName " + Arrays.toString(ChargeName.toArray()));
	

	reader.close();

	successbean = StorageInvoiceDAO.InsertPdf(headerDataList);
	}
	catch(Exception e) {

	e.printStackTrace();
	}

	return successbean;

	}

//arock//

	
//STORAGEINVOICE start//
	@Override
	public StorageInvoiceBean storagediscr() {
		StorageInvoiceBean rsbean = new StorageInvoiceBean();
		try{
			rsbean = StorageInvoiceDAO.storagediscr();
			//if(!rsbean.isSuccess() ){
				//List<Map<String, Object>> rowsTGX =StorageInvoiceDAO.getTgxTdlCntMoves();
				//List<Map<String, Object>> tdlOnlyList = StorageInvoiceDAO.getStorageInvoiceCMOnlyDetail();
				List<Map<String, Object>> matchListSTORAGEINVOICE = StorageInvoiceDAO.getStorageInvoicematchDetail();
				List<Map<String, Object>> cmOnlyListSTORAGEINVOICE = StorageInvoiceDAO.getStorageInvoiceOnlyList();
				//List<Map<String, Object>> vslMisMatchListTGX = StorageInvoiceDAO.getTgxVslMisMatchList();
				//List<Map<String, Object>> cntrTypMisMatchListTGX = StorageInvoiceDAO.getTgxCntrTypMisMatchList();
				//List<Map<String, Object>> wghtMisMatchListTGX = StorageInvoiceDAO.getTgxWghtMisMatchList();
				List<Map<String, Object>> summarySTORAGEINVOICE = StorageInvoiceDAO.getTgxTdlCntMovesSummary();
				if(cmOnlyListSTORAGEINVOICE==null || cmOnlyListSTORAGEINVOICE.isEmpty() || cmOnlyListSTORAGEINVOICE!=null || !cmOnlyListSTORAGEINVOICE.isEmpty() ){
					excellExportSTORAGEINVOICE(matchListSTORAGEINVOICE,cmOnlyListSTORAGEINVOICE,summarySTORAGEINVOICE,ConfigurationProps.exportFilesPath);
				}
			//}else{
				
			//}
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsbean;
	}
	
	public void excellExportSTORAGEINVOICE(List<Map<String,Object>> matchListSTORAGEINVOICE, List<Map<String,Object>> cmOnlyListSTORAGEINVOICE,	List<Map<String,Object>> summarySTORAGEINVOICE, 
			String exportFilesPath) {
		try {
			// Blank workbook
			// HSSFWorkbook workbook = new HSSFWorkbook();
			
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			/*
			 * HSSFPalette palette = workbook.getCustomPalette();
			 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
			 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
			 */
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Calibri");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			// my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Calibri");
			font1.setColor(HSSFColor.BLUE.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			// my_style2.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			// my_style3.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font fonts = workbook.createFont();

			fonts.setFontName("Calibri");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font6 = workbook.createFont();

			font6.setFontName("Calibri");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLUE.index);
			font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font7 = workbook.createFont();

			font7.setFontName("Calibri");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLUE.index);
			font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			// my_style4.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font2 = workbook.createFont();

			font2.setFontName("Calibri");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			// my_style5.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font3 = workbook.createFont();

			font3.setFontName("Calibri");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			XSSFCellStyle my_style8 = workbook.createCellStyle();
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font8 = workbook.createFont();
			font2.setFontName("Calibri");
			font2.setFontHeight((short) 200);
			font8.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style8.setFont(font8);
			XSSFCellStyle my_style9 = workbook.createCellStyle();
			my_style9.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font9 = workbook.createFont();
			font2.setFontName("Calibri");
			font2.setFontHeight((short) 200);
			font9.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style9.setFont(font9);
			XSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font10 = workbook.createFont();
			font2.setFontName("Calibri");
			font2.setFontHeight((short) 200);
			font9.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style10.setFont(font10);
			XSSFCellStyle my_style11 = workbook.createCellStyle();
			my_style11.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font11 = workbook.createFont();
			font2.setFontName("Calibri");
			font2.setFontHeight((short) 200);
			font11.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style11.setFont(font11);
			XSSFCellStyle my_style12 = workbook.createCellStyle();
			my_style12.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font12 = workbook.createFont();
			font2.setFontName("Calibri");
			font2.setFontHeight((short) 200);
			font12.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style12.setFont(font12);
			// Create a blank sheet
			//XSSFSheet excelSheetTGX = workbook.createSheet("TGX_TDLContainer Moves Check List");
			//XSSFSheet tdlOnlySheetSTORAGEINVOICE = workbook.createSheet("Storage_Invoice_Only_Container List");
			XSSFSheet matchSheetSTORAGEINVOICE = workbook.createSheet("STORAGEINVOICE_Match List");
			XSSFSheet cmOnlySheetSTORAGEINVOICE = workbook.createSheet("STORAGEINVOICE_Container Moves Only List");
			//XSSFSheet vslMsMhSheetTGX = workbook.createSheet("TGX_Vessel Mismatch List");
			//XSSFSheet sizTypMsMhSheetTGX = workbook.createSheet("TGX_Cntr Size Type Mismatch List");
			//XSSFSheet weightMsMhSheetTGX = workbook.createSheet("TGX_Weight Mismatch List");
			XSSFSheet excelSheetSummarySTORAGEINVOICE = workbook.createSheet("STORAGEINVOICESummary");

			// set main header
			setExcelMainHeaderSTORAGEINVOICE(matchSheetSTORAGEINVOICE,cmOnlySheetSTORAGEINVOICE,excelSheetSummarySTORAGEINVOICE, 
					my_style, my_style4);

			// set header
			setExcelHeaderSTORAGEINVOICE(matchSheetSTORAGEINVOICE,cmOnlySheetSTORAGEINVOICE,excelSheetSummarySTORAGEINVOICE, 
					my_style5);

			// set Data
			setExcelRowsSTORAGEINVOICE(workbook, matchSheetSTORAGEINVOICE,cmOnlySheetSTORAGEINVOICE, excelSheetSummarySTORAGEINVOICE, 
					matchListSTORAGEINVOICE,cmOnlyListSTORAGEINVOICE,summarySTORAGEINVOICE,
					my_style2, my_style3, my_style4, my_style5, my_style6,
					my_style7, my_style8,my_style9, my_style10, my_style11);
	
			// export excell
			writeExcelSTORAGEINVOICE(workbook, exportFilesPath,"storagediscrepancycheck");

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}
	
	
	private void setExcelMainHeaderSTORAGEINVOICE(XSSFSheet matchSheetSTORAGEINVOICE,XSSFSheet cmOnlySheetSTORAGEINVOICE,XSSFSheet excelSheetSummarySTORAGEINVOICE,
			XSSFCellStyle my_style
			, XSSFCellStyle my_style4) {
		/*Row row = excelSheetTGX.createRow((short) 0);
		row.setHeight((short) 600);
		excelSheetTGX.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
															
				0, // last row (0-based)
				0, // first column (0-based)
				9 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("TGX_TDL_Container Moves Check List");
		cell.setCellStyle(my_style);
		setMergingStyle(row, my_style, 1, 1);*/
		
		///////second sheet//////
		Row rowshtdl = matchSheetSTORAGEINVOICE.createRow((short) 0);
		rowshtdl.setHeight((short) 600);
		matchSheetSTORAGEINVOICE.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
																
				0, // last row (0-based)
				0, // first column (0-based)
				10 // last column (0-based)
		));

			Cell cellshtdl = rowshtdl.createCell((short) 0);
			cellshtdl.setCellValue("Storage Invoice match List");
			cellshtdl.setCellStyle(my_style);
			setMergingStyle(rowshtdl, my_style, 1, 1);
			
		///////third sheet//////
		Row rowshcm = cmOnlySheetSTORAGEINVOICE.createRow((short) 0);
		rowshcm.setHeight((short) 600);
		cmOnlySheetSTORAGEINVOICE.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				10 // last column (0-based)
				));

		Cell cellshcm = rowshcm.createCell((short) 0);
		cellshcm.setCellValue(" Storage Invoice only List");
		cellshcm.setCellStyle(my_style);
		setMergingStyle(rowshcm, my_style, 1, 1);
					
				///////fourth sheet//////
		/*Row rowshvslsm = vslMsMhSheetTGX.createRow((short) 0);
		rowshvslsm.setHeight((short) 600);
		vslMsMhSheetTGX.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				5 // last column (0-based)
				));

		Cell cellshvslsm = rowshvslsm.createCell((short) 0);
		cellshvslsm.setCellValue("Storage Invoice Vessel Mismatch List");
		cellshvslsm.setCellStyle(my_style);
		setMergingStyle(rowshvslsm, my_style, 1, 1);*/
					
				///////fifth sheet//////
		/*Row rowshcntrsm = sizTypMsMhSheetTGX.createRow((short) 0);
		rowshcntrsm.setHeight((short) 600);
		sizTypMsMhSheetTGX.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				9 // last column (0-based)
				));

		Cell cellcntrsm = rowshcntrsm.createCell((short) 0);
		cellcntrsm.setCellValue("Storage Container Type_Size  Mismatch List");
		cellcntrsm.setCellStyle(my_style);
		setMergingStyle(rowshcntrsm, my_style, 1, 1);*/
					
					
				///////sixth sheet//////
		/*Row rowshwgt = weightMsMhSheetTGX.createRow((short) 0);
		rowshwgt.setHeight((short) 600);
		weightMsMhSheetTGX.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				8 // last column (0-based)
				));

		Cell cellwgt = rowshwgt.createCell((short) 0);
		cellwgt.setCellValue("Storage Container Weight  Mismatch List");
		cellwgt.setCellStyle(my_style);
		setMergingStyle(rowshwgt, my_style, 1, 1);*/
		
		///////summary sheet//////
		Row rowshsm = excelSheetSummarySTORAGEINVOICE.createRow((short) 0);
		rowshsm.setHeight((short) 600);
		excelSheetSummarySTORAGEINVOICE.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
															
				0, // last row (0-based)
				0, // first column (0-based)
				13 // last column (0-based)
		));

		Cell cellshsm = rowshsm.createCell((short) 0);
		cellshsm.setCellValue("Storage_Container Moves Summary");
		cellshsm.setCellStyle(my_style);
		setMergingStyle(rowshsm, my_style, 1, 1);
	}
	
	private void setExcelHeaderSTORAGEINVOICE(XSSFSheet matchSheetSTORAGEINVOICE, XSSFSheet cmOnlySheetSTORAGEINVOICE,XSSFSheet  excelSheetSummarySTORAGEINVOICE, 
			XSSFCellStyle my_style1) {
		try {

			/*Row row1 = excelSheetTGX.createRow((short) 1);
			excelSheetTGX.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
          cell1.setCellStyle(my_style1);
			cell1.setCellValue("Line Code");
			excelSheetTGX.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Customer");
			excelSheetTGX.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL");
			excelSheetTGX.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POD");
			excelSheetTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rotation No.");
			excelSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TDL Container No.");
			excelSheetTGX.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Container Move Rotation");
			excelSheetTGX.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Container No.");
			excelSheetTGX.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Remarks");
			excelSheetTGX.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));*/

			//////tdl alone count.///////////
			/*Row rowshsm = tdlOnlySheetSTORAGEINVOICE.createRow((short) 1);
			tdlOnlySheetSTORAGEINVOICE.createFreezePane(0, 2);
			rowshsm.setHeight((short) 350);

			Cell cellshsm = rowshsm.createCell((short) 0);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Line Code");
			tdlOnlySheetSTORAGEINVOICE.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cellshsm = rowshsm.createCell((short) 1);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Rotation No.");
			tdlOnlySheetSTORAGEINVOICE.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 2);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Container No.");
			tdlOnlySheetSTORAGEINVOICE.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 3);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Customer");
			tdlOnlySheetSTORAGEINVOICE.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 4);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Type");
			tdlOnlySheetSTORAGEINVOICE.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 5);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("POL");
			tdlOnlySheetSTORAGEINVOICE.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 6);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("POD");
			tdlOnlySheetSTORAGEINVOICE.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 7);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("F/E");
			tdlOnlySheetSTORAGEINVOICE.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 8);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Weight");
			tdlOnlySheetSTORAGEINVOICE.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 9);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Voyage");
			tdlOnlySheetSTORAGEINVOICE.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));*/
			
	/////////Storage Invoice match start////////////////
				Row rowshmatch = matchSheetSTORAGEINVOICE.createRow((short) 1);
				matchSheetSTORAGEINVOICE.createFreezePane(0, 2);
				rowshmatch.setHeight((short) 350);

				Cell cellshmatch = rowshmatch.createCell((short) 0);
				cellshmatch.setCellStyle(my_style1);
				cellshmatch.setCellValue("DPW Invoice No");
				matchSheetSTORAGEINVOICE.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshmatch = rowshmatch.createCell((short) 1);
				cellshmatch.setCellStyle(my_style1);
				cellshmatch.setCellValue("Rotation No");
				matchSheetSTORAGEINVOICE.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshmatch = rowshmatch.createCell((short) 2);
				cellshmatch.setCellStyle(my_style1);
				cellshmatch.setCellValue("Invoice Type");
				matchSheetSTORAGEINVOICE.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshmatch = rowshmatch.createCell((short) 3);
				cellshmatch.setCellStyle(my_style1);
				cellshmatch.setCellValue("MLO");
				matchSheetSTORAGEINVOICE.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshmatch = rowshmatch.createCell((short) 4);
				cellshmatch.setCellStyle(my_style1);
				cellshmatch.setCellValue("TDL Container List");
				matchSheetSTORAGEINVOICE.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshmatch = rowshmatch.createCell((short) 5);
				cellshmatch.setCellStyle(my_style1);
				cellshmatch.setCellValue("Invoice Container List");
				matchSheetSTORAGEINVOICE.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshmatch = rowshmatch.createCell((short) 6);
				cellshmatch.setCellStyle(my_style1);
				cellshmatch.setCellValue("Container Type");
				matchSheetSTORAGEINVOICE.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshmatch = rowshmatch.createCell((short) 7);
				cellshmatch.setCellStyle(my_style1);
				cellshmatch.setCellValue("DPW Tariff");
				matchSheetSTORAGEINVOICE.setColumnWidth(8, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshmatch = rowshmatch.createCell((short) 8);
				cellshmatch.setCellStyle(my_style1);
				cellshmatch.setCellValue("Storage days");
				matchSheetSTORAGEINVOICE.setColumnWidth(9, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshmatch = rowshmatch.createCell((short) 9);
				cellshmatch.setCellStyle(my_style1);
				cellshmatch.setCellValue("Total Tariff");
				matchSheetSTORAGEINVOICE.setColumnWidth(10, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshmatch = rowshmatch.createCell((short) 10);
				cellshmatch.setCellStyle(my_style1);
				cellshmatch.setCellValue("Line Code");
				matchSheetSTORAGEINVOICE.setColumnWidth(11, (short) ((30 * 7) / ((double) 1 / 20)));
				
		/////////Storage Invoice match end////////////////
			
			/////////container move count////////////////
			Row rowshcntr = cmOnlySheetSTORAGEINVOICE.createRow((short) 1);
			cmOnlySheetSTORAGEINVOICE.createFreezePane(0, 2);
			rowshcntr.setHeight((short) 350);

			Cell cellshcntr = rowshcntr.createCell((short) 0);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("DPW Invoice No");
			cmOnlySheetSTORAGEINVOICE.setColumnWidth(1, (short) ((40 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 1);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Rotation No");
			cmOnlySheetSTORAGEINVOICE.setColumnWidth(2, (short) ((40 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 2);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Invoice Type");
			cmOnlySheetSTORAGEINVOICE.setColumnWidth(3, (short) ((40 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 3);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("MLO");
			cmOnlySheetSTORAGEINVOICE.setColumnWidth(4, (short) ((40 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 4);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("TDL Container List");
			cmOnlySheetSTORAGEINVOICE.setColumnWidth(5, (short) ((40 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 5);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Invoice Container List");
			cmOnlySheetSTORAGEINVOICE.setColumnWidth(6, (short) ((40 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 6);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Container Type");
			cmOnlySheetSTORAGEINVOICE.setColumnWidth(7, (short) ((40 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 7);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("DPW Tariff");
			cmOnlySheetSTORAGEINVOICE.setColumnWidth(8, (short) ((40 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 8);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Storage days");
			cmOnlySheetSTORAGEINVOICE.setColumnWidth(9, (short) ((40 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 9);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Total Tariff");
			cmOnlySheetSTORAGEINVOICE.setColumnWidth(10, (short) ((40 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 10);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Line Code");
			cmOnlySheetSTORAGEINVOICE.setColumnWidth(11, (short) ((40 * 7) / ((double) 1 / 20)));
			
			////////////////////vessel mismatch//////////
			/*Row rowshvsl = vslMsMhSheetTGX.createRow((short) 1);
			vslMsMhSheetTGX.createFreezePane(0, 2);
			rowshvsl.setHeight((short) 350);

			Cell cellshvsl = rowshvsl.createCell((short) 0);
			cellshvsl.setCellStyle(my_style1);
			cellshvsl.setCellValue("Line Code");
			vslMsMhSheetTGX.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshvsl = rowshvsl.createCell((short) 1);
			cellshvsl.setCellStyle(my_style1);
			cellshvsl.setCellValue("Rotation No.");
			vslMsMhSheetTGX.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshvsl = rowshvsl.createCell((short) 2);
			cellshvsl.setCellStyle(my_style1);
			cellshvsl.setCellValue("Container No.");
			vslMsMhSheetTGX.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshvsl = rowshvsl.createCell((short) 3);
			cellshvsl.setCellStyle(my_style1);
			cellshvsl.setCellValue("Customer");
			vslMsMhSheetTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshvsl = rowshvsl.createCell((short) 4);
			cellshvsl.setCellStyle(my_style1);
			cellshvsl.setCellValue("TDL Vessel");
			vslMsMhSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshvsl = rowshvsl.createCell((short) 5);
			cellshvsl.setCellStyle(my_style1);
			cellshvsl.setCellValue("CM Vessel");
			vslMsMhSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));*/
			
			
			/////////container mismatch/////////
			/*Row rowshcnt = sizTypMsMhSheetTGX.createRow((short) 1);
			sizTypMsMhSheetTGX.createFreezePane(0, 2);
			rowshcnt.setHeight((short) 350);

			Cell cellshcnt = rowshcnt.createCell((short) 0);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("Line Code");
			sizTypMsMhSheetTGX.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cellshcnt = rowshcnt.createCell((short) 1);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("Rotation No.");
			sizTypMsMhSheetTGX.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcnt = rowshcnt.createCell((short) 2);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("Container No.");
			sizTypMsMhSheetTGX.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcnt = rowshcnt.createCell((short) 3);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("Customer");
			sizTypMsMhSheetTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcnt = rowshcnt.createCell((short) 4);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("TDL Type");
			sizTypMsMhSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcnt = rowshcnt.createCell((short) 5);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("CM Type");
			sizTypMsMhSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcnt = rowshcnt.createCell((short) 6);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("TDL Size");
			sizTypMsMhSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcnt = rowshcnt.createCell((short) 7);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("CM Size");
			sizTypMsMhSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcnt = rowshcnt.createCell((short) 8);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("Weight");
			sizTypMsMhSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcnt = rowshcnt.createCell((short) 9);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("Voyage");
			sizTypMsMhSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));*/
			
			////////weight mismatch///////////////////
			/*Row rowshwt = weightMsMhSheetTGX.createRow((short) 1);
			weightMsMhSheetTGX.createFreezePane(0, 2);
			rowshwt.setHeight((short) 350);

			Cell cellshwt = rowshwt.createCell((short) 0);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("Line Code");
			weightMsMhSheetTGX.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cellshwt = rowshwt.createCell((short) 1);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("Rotation No.");
			weightMsMhSheetTGX.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshwt = rowshwt.createCell((short) 2);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("Container No.");
			weightMsMhSheetTGX.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshwt = rowshwt.createCell((short) 3);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("Customer");
			weightMsMhSheetTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshwt = rowshwt.createCell((short) 4);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("TDL Weight");
			weightMsMhSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshwt = rowshwt.createCell((short) 5);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("CM Weight");
			weightMsMhSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshwt = rowshwt.createCell((short) 6);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("Type");
			weightMsMhSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshwt = rowshwt.createCell((short) 7);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("F/E");
			weightMsMhSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshwt = rowshwt.createCell((short) 8);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("Voyage");
			weightMsMhSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));*/
			
			///////summary sheet/////////
			Row rowshsm1 = excelSheetSummarySTORAGEINVOICE.createRow((short) 1);
			excelSheetSummarySTORAGEINVOICE.createFreezePane(0, 2);
			rowshsm1.setHeight((short) 350);
			

			Cell cellshsm1 = rowshsm1.createCell((short) 0);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("DPW Invoice No");
			excelSheetSummarySTORAGEINVOICE.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 1);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Rotation No");
			excelSheetSummarySTORAGEINVOICE.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));


			cellshsm1 = rowshsm1.createCell((short) 2);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Stroage Count");
			excelSheetSummarySTORAGEINVOICE.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 3);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Move Count");
			excelSheetSummarySTORAGEINVOICE.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 4);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Unmatched Count");
			excelSheetSummarySTORAGEINVOICE.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 5);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("MLO");
			excelSheetSummarySTORAGEINVOICE.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 6);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Line Code");
			excelSheetSummarySTORAGEINVOICE.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
			
			/*cellshsm1 = rowshsm1.createCell((short) 5);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Customer");
			excelSheetSummarySTORAGEINVOICE.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 6);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("TDL Discharge");
			excelSheetSummarySTORAGEINVOICE.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 7);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Move Discharge");
			excelSheetSummarySTORAGEINVOICE.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 8);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Discharge Weight");
			excelSheetSummarySTORAGEINVOICE.setColumnWidth(8, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 9);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Load Rotation");
			excelSheetSummarySTORAGEINVOICE.setColumnWidth(9, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 10);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Customer");
			excelSheetSummarySTORAGEINVOICE.setColumnWidth(10, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 11);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("TDL Load");
			excelSheetSummarySTORAGEINVOICE.setColumnWidth(11, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 12);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Move Load");
			excelSheetSummarySTORAGEINVOICE.setColumnWidth(12, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 13);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Load Weight");
			excelSheetSummarySTORAGEINVOICE.setColumnWidth(13, (short) ((30 * 7) / ((double) 1 / 20)));*/
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelRowsSTORAGEINVOICE(XSSFWorkbook workbook, XSSFSheet matchSheetSTORAGEINVOICE, XSSFSheet cmOnlySheetSTORAGEINVOICE, XSSFSheet excelSheetSummarySTORAGEINVOICE,
			List<Map<String,Object>> matchListSTORAGEINVOICE, List<Map<String,Object>> cmOnlyListSTORAGEINVOICE,List<Map<String,Object>>  summarySTORAGEINVOICE,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5,
			XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8, XSSFCellStyle my_style9,XSSFCellStyle my_style10,XSSFCellStyle my_style11) {
		int record = 2, sno = 1;
		try {

			//for (ThcAtUqrBean objLeaseAgreementReportBean1 : SearchList(bean)) {

				/*for (Map row : list) {

					Row row1 = excelSheetTGX.createRow((short) record++);
					row1.setHeight((short) 350);

					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("line_code"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("simcompanyname"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pol"))).trim());

					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pod"))).trim());
					
					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation_number"))).trim());
				
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcontainer_no"))).trim());
					

					cell1 = row1.createCell((short) 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation")).trim())!=null?CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation"))).trim() : "");
					
					cell1 = row1.createCell((short) 7);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("container_no")).trim())!=null ? CommonExcelUtils.checkEmptyString(String.valueOf(row.get("container_no"))).trim() : "");
					

					cell1 = row1.createCell((short) 8);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("remarks"))).trim());

				}*/
				
				record = 2;//////reinitialized
				for (Map row : matchListSTORAGEINVOICE) {

					Row row1 = matchSheetSTORAGEINVOICE.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("storage_invoice_no"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation_no"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("invoicetype"))).trim());

					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("mlo"))).trim());
					
					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcontainer"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("invoicecontainer"))).trim());
					
					cell1 = row1.createCell((short) 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("container_type"))).trim());
					
					cell1 = row1.createCell((short) 7);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("dpwtariff"))).trim());
					
					cell1 = row1.createCell((short) 8);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("noofdays"))).trim());
					
					cell1 = row1.createCell((short) 9);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("totaltariff"))).trim());
					
					cell1 = row1.createCell((short) 10);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("line_code"))).trim());
				}
				
				
				record = 2;//////reinitialized
				for (Map row : cmOnlyListSTORAGEINVOICE) {

					Row row1 = cmOnlySheetSTORAGEINVOICE.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("storage_invoice_no"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation_no"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("invoicetype"))).trim());

					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("mlo"))).trim());
					
					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcontainer"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("invoicecontainer"))).trim());
					
					cell1 = row1.createCell((short) 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("container_type"))).trim());
					
					cell1 = row1.createCell((short) 7);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("dpwtariff"))).trim());
					
					cell1 = row1.createCell((short) 8);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("noofdays"))).trim());
					
					cell1 = row1.createCell((short) 9);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("totaltariff"))).trim());
					
					cell1 = row1.createCell((short) 10);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("line_code"))).trim());
					
					/*cell1 = row1.createCell((short) 7);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("agent_voyage_number"))).trim());*/
					
				}
				
				/*record = 2;//////reinitialized
				for (Map row : vslMisMatchListTGX) {

					Row row1 = vslMsMhSheetTGX.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("line_code"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation_number"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcontainer_no"))).trim());

					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("simcompanyname"))).trim());

					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("vessel_name"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("vessel"))).trim());
					
				}*/
				
				/*record = 2;//////reinitialized
				for (Map row : cntrTypMisMatchListTGX) {

					Row row1 = sizTypMsMhSheetTGX.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("line_code"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("container_no"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation_number"))).trim());
					
					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("simcompanyname"))).trim());

					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cntrtype"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cont_type"))).trim());
					
					cell1 = row1.createCell((short) 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("iso_code"))).trim());
					
					cell1 = row1.createCell((short) 7);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("size"))).trim());
					
					cell1 = row1.createCell((short) 8);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("total_weight"))).trim());
					
					cell1 = row1.createCell((short) 9);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("agent_voyage_number"))).trim());
					
				}*/
				
				/*record = 2;//////reinitialized
				for (Map row : wghtMisMatchListTGX) {

					Row row1 = weightMsMhSheetTGX.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("line_code"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation_number"))).trim());
					
					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("simcompanyname"))).trim());

					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcontainer_no"))).trim());

					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("total_weight"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("weight"))).trim());
					
					cell1 = row1.createCell((short) 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("size"))).trim());
					
					cell1 = row1.createCell((short) 7);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cont_type"))).trim());
					
					cell1 = row1.createCell((short) 8);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("agent_voyage_number"))).trim());
					
				}*/
				
				record = 2;//////reinitialized
				for (Map row : summarySTORAGEINVOICE) {

					Row row1 = excelSheetSummarySTORAGEINVOICE.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("storage_invoice_no"))).trim());
					
					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("surotation"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcount"))).trim());

					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cmcount"))).trim());

					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("unmatchedcnt"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("mlo"))).trim());
					
					cell1 = row1.createCell((short) 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("storageline"))).trim());
					
					/*cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("dischargemlo"))).trim());
					
					cell1 = row1.createCell((short) 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcount"))).trim());
					
					cell1 = row1.createCell((short) 7);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cmcount"))).trim());
					
					cell1 = row1.createCell((short) 8);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("dischargemlo"))).trim());
					
					cell1 = row1.createCell((short) 8);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("dischargeTotalWeight"))).trim());
					
					cell1 = row1.createCell((short) 9);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("curr_rotation"))).trim());
					
					cell1 = row1.createCell((short) 10);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("loadmlo"))).trim());
					
					cell1 = row1.createCell((short) 11);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcount1"))).trim());
					
					cell1 = row1.createCell((short) 12);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cmcount1"))).trim());
					
					cell1 = row1.createCell((short) 13);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("LoadTotalWeight"))).trim());
					*/
								
				}
			//}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void writeExcelSTORAGEINVOICE(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("PayerMaster")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/PayerMaster.xlsx";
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

	
	//STORAGEINVOICE end//
	
	
	//STORAGEINVOICE separte inv discrepancy chk start//
		@Override
		public StorageInvoiceBean sepDiscReport(StorageInvoiceBean storageInvoiceBean) {
			StorageInvoiceBean rsbean = new StorageInvoiceBean();
			try{
				rsbean = StorageInvoiceDAO.sepDiscReport();
				String invoice = storageInvoiceBean.getInvoice1();
				String line = storageInvoiceBean.getLinecode1();
				String rotation = storageInvoiceBean.getRotation1();
						List<Map<String, Object>> matchListSTORAGEINVOICESepInv = StorageInvoiceDAO.getStorageInvoicematchDetailSepInv(invoice, line, rotation );
						List<Map<String, Object>> cmOnlyListSTORAGEINVOICESepInv = StorageInvoiceDAO.getStorageInvoiceOnlyListSepInv(invoice, line, rotation );
						List<Map<String, Object>> summarySTORAGEINVOICESepInv = StorageInvoiceDAO.getSITdlCntMovesSummarySepInv(invoice, line, rotation );
						if(cmOnlyListSTORAGEINVOICESepInv==null || cmOnlyListSTORAGEINVOICESepInv.isEmpty() || cmOnlyListSTORAGEINVOICESepInv!=null || !cmOnlyListSTORAGEINVOICESepInv.isEmpty() ){
							excellExportSTORAGEINVOICESepInv(matchListSTORAGEINVOICESepInv,cmOnlyListSTORAGEINVOICESepInv,summarySTORAGEINVOICESepInv,ConfigurationProps.exportFilesPath);
						}
				}catch(Exception e){
					e.printStackTrace();
				}
				return rsbean;
			}
			
			public void excellExportSTORAGEINVOICESepInv(List<Map<String,Object>> matchListSTORAGEINVOICESepInv, List<Map<String,Object>> cmOnlyListSTORAGEINVOICESepInv,	List<Map<String,Object>> summarySTORAGEINVOICESepInv, 
					String exportFilesPath) {
				try {
					// Blank workbook
					// HSSFWorkbook workbook = new HSSFWorkbook();
					
					XSSFWorkbook workbook = new XSSFWorkbook();
					XSSFCellStyle my_style = workbook.createCellStyle();
					/*
					 * HSSFPalette palette = workbook.getCustomPalette();
					 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
					 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
					 */
					my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
					my_style.setAlignment(my_style.ALIGN_CENTER);
					my_style.setFillForegroundColor(HSSFColor.WHITE.index);
					my_style.setFillPattern(my_style.SOLID_FOREGROUND);
					Font font = workbook.createFont();
					font.setFontHeight((short) 200);
					font.setFontName("Calibri");
					font.setColor(HSSFColor.BLUE.index);
					font.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font.setFontHeightInPoints((short) 15);
					my_style.setFont(font);

					XSSFCellStyle my_style1 = workbook.createCellStyle();
					my_style1.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
					my_style1.setAlignment(my_style.ALIGN_CENTER);
					my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
					my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
					Font font1 = workbook.createFont();
					font1.setFontHeight((short) 200);
					font1.setFontName("Calibri");
					font1.setColor(HSSFColor.BLUE.index);
					font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font1.setFontHeightInPoints((short) 10);
					my_style1.setFont(font1);
					XSSFCellStyle my_style2 = workbook.createCellStyle();
					my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

					XSSFCellStyle my_style3 = workbook.createCellStyle();
					my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					Font fonts = workbook.createFont();

					fonts.setFontName("Calibri");
					fonts.setFontHeight((short) 200);
					fonts.setColor(HSSFColor.RED.index);
					fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
					// font3.setfonts
					fonts.setFontHeightInPoints((short) 12);
					my_style3.setFont(fonts);

					XSSFCellStyle my_style6 = workbook.createCellStyle();
					my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
					Font font6 = workbook.createFont();

					font6.setFontName("Calibri");
					font6.setFontHeight((short) 200);
					font6.setColor(HSSFColor.BLUE.index);
					font6.setBoldweight(Font.BOLDWEIGHT_BOLD);
					// font3.setfonts
					font6.setFontHeightInPoints((short) 12);
					my_style6.setFont(font6);

					XSSFCellStyle my_style7 = workbook.createCellStyle();
					my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
					Font font7 = workbook.createFont();

					font7.setFontName("Calibri");
					font7.setFontHeight((short) 200);
					font7.setColor(HSSFColor.BLUE.index);
					font7.setBoldweight(Font.BOLDWEIGHT_BOLD);
					// font3.setfonts
					font7.setFontHeightInPoints((short) 10);
					my_style7.setFont(font7);

					/**
					 * Style For Focus on differentiate Income or Expenses
					 */
					XSSFCellStyle my_style4 = workbook.createCellStyle();
					my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					Font font2 = workbook.createFont();

					font2.setFontName("Calibri");
					font2.setFontHeight((short) 200);
					font2.setColor(HSSFColor.BLACK.index);
					font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font2.setFontHeightInPoints((short) 10);
					my_style4.setFont(font2);

					/**
					 * Style For Focus on differentiate Income or Expenses
					 */
					XSSFCellStyle my_style5 = workbook.createCellStyle();
					my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					Font font3 = workbook.createFont();

					font3.setFontName("Calibri");
					font3.setFontHeight((short) 200);
					font3.setColor(HSSFColor.BLACK.index);
					font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font3.setFontHeightInPoints((short) 10);
					my_style5.setFont(font3);

					XSSFCellStyle my_style8 = workbook.createCellStyle();
					my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					Font font8 = workbook.createFont();
					font2.setFontName("Calibri");
					font2.setFontHeight((short) 200);
					font8.setColor(HSSFColor.RED.index);
					font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font2.setFontHeightInPoints((short) 10);
					my_style8.setFont(font8);
					XSSFCellStyle my_style9 = workbook.createCellStyle();
					my_style9.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					Font font9 = workbook.createFont();
					font2.setFontName("Calibri");
					font2.setFontHeight((short) 200);
					font9.setColor(HSSFColor.RED.index);
					font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font2.setFontHeightInPoints((short) 10);
					my_style9.setFont(font9);
					XSSFCellStyle my_style10 = workbook.createCellStyle();
					my_style10.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					Font font10 = workbook.createFont();
					font2.setFontName("Calibri");
					font2.setFontHeight((short) 200);
					font9.setColor(HSSFColor.RED.index);
					font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font2.setFontHeightInPoints((short) 10);
					my_style10.setFont(font10);
					XSSFCellStyle my_style11 = workbook.createCellStyle();
					my_style11.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					Font font11 = workbook.createFont();
					font2.setFontName("Calibri");
					font2.setFontHeight((short) 200);
					font11.setColor(HSSFColor.RED.index);
					font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font2.setFontHeightInPoints((short) 10);
					my_style11.setFont(font11);
					XSSFCellStyle my_style12 = workbook.createCellStyle();
					my_style12.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					Font font12 = workbook.createFont();
					font2.setFontName("Calibri");
					font2.setFontHeight((short) 200);
					font12.setColor(HSSFColor.RED.index);
					font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font2.setFontHeightInPoints((short) 10);
					my_style12.setFont(font12);
					XSSFSheet matchSheetSTORAGEINVOICESepInv = workbook.createSheet("SI_Match List_Sep_Inv");
					XSSFSheet cmOnlySheetSTORAGEINVOICESepInv = workbook.createSheet("SI_Cntr Moves Only List_Sep_Inv");
					XSSFSheet excelSheetSummarySTORAGEINVOICESepInv = workbook.createSheet("SI_Summary_Sep_Inv");

					// set main header
					setExcelMainHeaderSTORAGEINVOICESepInv(matchSheetSTORAGEINVOICESepInv,cmOnlySheetSTORAGEINVOICESepInv,excelSheetSummarySTORAGEINVOICESepInv, 
							my_style, my_style4);

					// set header
					setExcelHeaderSTORAGEINVOICESepInv(matchSheetSTORAGEINVOICESepInv,cmOnlySheetSTORAGEINVOICESepInv,excelSheetSummarySTORAGEINVOICESepInv, 
							my_style5);

					// set Data
					setExcelRowsSTORAGEINVOICESepInv(workbook, matchSheetSTORAGEINVOICESepInv,cmOnlySheetSTORAGEINVOICESepInv, excelSheetSummarySTORAGEINVOICESepInv, 
							matchListSTORAGEINVOICESepInv,cmOnlyListSTORAGEINVOICESepInv,summarySTORAGEINVOICESepInv,
							my_style2, my_style3, my_style4, my_style5, my_style6,
							my_style7, my_style8,my_style9, my_style10, my_style11);
			
					// export excell
					writeExcelSTORAGEINVOICESepInv(workbook, exportFilesPath,"sep_inv_storage_discrepancy_check");

				} catch (Exception e) {
					e.printStackTrace();
				} finally {

				}
			}
			
			
			private void setExcelMainHeaderSTORAGEINVOICESepInv(XSSFSheet matchSheetSTORAGEINVOICESepInv,XSSFSheet cmOnlySheetSTORAGEINVOICESepInv,XSSFSheet excelSheetSummarySTORAGEINVOICESepInv,
					XSSFCellStyle my_style
					, XSSFCellStyle my_style4) {
				
				///////second sheet//////
				Row rowshtdl = matchSheetSTORAGEINVOICESepInv.createRow((short) 0);
				rowshtdl.setHeight((short) 600);
				matchSheetSTORAGEINVOICESepInv.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
																		
						0, // last row (0-based)
						0, // first column (0-based)
						10 // last column (0-based)
				));

					Cell cellshtdl = rowshtdl.createCell((short) 0);
					cellshtdl.setCellValue("Storage Separate Invoice match List");
					cellshtdl.setCellStyle(my_style);
					setMergingStyle(rowshtdl, my_style, 1, 1);
					
				///////third sheet//////
				Row rowshcm = cmOnlySheetSTORAGEINVOICESepInv.createRow((short) 0);
				rowshcm.setHeight((short) 600);
				cmOnlySheetSTORAGEINVOICESepInv.addMergedRegion(new CellRangeAddress(0, // first row
																			// (0-based)

						0, // last row (0-based)
						0, // first column (0-based)
						10 // last column (0-based)
						));

				Cell cellshcm = rowshcm.createCell((short) 0);
				cellshcm.setCellValue(" Storage Separate Invoice only List");
				cellshcm.setCellStyle(my_style);
				setMergingStyle(rowshcm, my_style, 1, 1);
								
				///////summary sheet//////
				Row rowshsm = excelSheetSummarySTORAGEINVOICESepInv.createRow((short) 0);
				rowshsm.setHeight((short) 600);
				excelSheetSummarySTORAGEINVOICESepInv.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
																	
						0, // last row (0-based)
						0, // first column (0-based)
						13 // last column (0-based)
				));

				Cell cellshsm = rowshsm.createCell((short) 0);
				cellshsm.setCellValue("Storage_Container Moves Separate Inv Summary");
				cellshsm.setCellStyle(my_style);
				setMergingStyle(rowshsm, my_style, 1, 1);
			}
			
			private void setExcelHeaderSTORAGEINVOICESepInv(XSSFSheet matchSheetSTORAGEINVOICESepInv, XSSFSheet cmOnlySheetSTORAGEINVOICESepInv,XSSFSheet  excelSheetSummarySTORAGEINVOICESepInv, 
					XSSFCellStyle my_style1) {
				try {

					
			/////////Storage Invoice match start////////////////
						Row rowshmatch = matchSheetSTORAGEINVOICESepInv.createRow((short) 1);
						matchSheetSTORAGEINVOICESepInv.createFreezePane(0, 2);
						rowshmatch.setHeight((short) 350);

						Cell cellshmatch = rowshmatch.createCell((short) 0);
						cellshmatch.setCellStyle(my_style1);
						cellshmatch.setCellValue("DPW Invoice No");
						matchSheetSTORAGEINVOICESepInv.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
						
						cellshmatch = rowshmatch.createCell((short) 1);
						cellshmatch.setCellStyle(my_style1);
						cellshmatch.setCellValue("Rotation No");
						matchSheetSTORAGEINVOICESepInv.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
						
						cellshmatch = rowshmatch.createCell((short) 2);
						cellshmatch.setCellStyle(my_style1);
						cellshmatch.setCellValue("Invoice Type");
						matchSheetSTORAGEINVOICESepInv.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
						
						cellshmatch = rowshmatch.createCell((short) 3);
						cellshmatch.setCellStyle(my_style1);
						cellshmatch.setCellValue("MLO");
						matchSheetSTORAGEINVOICESepInv.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
						
						cellshmatch = rowshmatch.createCell((short) 4);
						cellshmatch.setCellStyle(my_style1);
						cellshmatch.setCellValue("TDL Container List");
						matchSheetSTORAGEINVOICESepInv.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
						
						cellshmatch = rowshmatch.createCell((short) 5);
						cellshmatch.setCellStyle(my_style1);
						cellshmatch.setCellValue("Invoice Container List");
						matchSheetSTORAGEINVOICESepInv.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
						
						cellshmatch = rowshmatch.createCell((short) 6);
						cellshmatch.setCellStyle(my_style1);
						cellshmatch.setCellValue("Container Type");
						matchSheetSTORAGEINVOICESepInv.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
						
						cellshmatch = rowshmatch.createCell((short) 7);
						cellshmatch.setCellStyle(my_style1);
						cellshmatch.setCellValue("DPW Tariff");
						matchSheetSTORAGEINVOICESepInv.setColumnWidth(8, (short) ((30 * 7) / ((double) 1 / 20)));
						
						cellshmatch = rowshmatch.createCell((short) 8);
						cellshmatch.setCellStyle(my_style1);
						cellshmatch.setCellValue("Storage days");
						matchSheetSTORAGEINVOICESepInv.setColumnWidth(9, (short) ((30 * 7) / ((double) 1 / 20)));
						
						cellshmatch = rowshmatch.createCell((short) 9);
						cellshmatch.setCellStyle(my_style1);
						cellshmatch.setCellValue("Total Tariff");
						matchSheetSTORAGEINVOICESepInv.setColumnWidth(10, (short) ((30 * 7) / ((double) 1 / 20)));
						
						cellshmatch = rowshmatch.createCell((short) 10);
						cellshmatch.setCellStyle(my_style1);
						cellshmatch.setCellValue("Line Code");
						matchSheetSTORAGEINVOICESepInv.setColumnWidth(11, (short) ((30 * 7) / ((double) 1 / 20)));
						
				/////////Storage Invoice match end////////////////
					
					/////////container move count////////////////
					Row rowshcntr = cmOnlySheetSTORAGEINVOICESepInv.createRow((short) 1);
					cmOnlySheetSTORAGEINVOICESepInv.createFreezePane(0, 2);
					rowshcntr.setHeight((short) 350);

					Cell cellshcntr = rowshcntr.createCell((short) 0);
					cellshcntr.setCellStyle(my_style1);
					cellshcntr.setCellValue("DPW Invoice No");
					cmOnlySheetSTORAGEINVOICESepInv.setColumnWidth(1, (short) ((40 * 7) / ((double) 1 / 20)));
					
					cellshcntr = rowshcntr.createCell((short) 1);
					cellshcntr.setCellStyle(my_style1);
					cellshcntr.setCellValue("Rotation No");
					cmOnlySheetSTORAGEINVOICESepInv.setColumnWidth(2, (short) ((40 * 7) / ((double) 1 / 20)));
					
					cellshcntr = rowshcntr.createCell((short) 2);
					cellshcntr.setCellStyle(my_style1);
					cellshcntr.setCellValue("Invoice Type");
					cmOnlySheetSTORAGEINVOICESepInv.setColumnWidth(3, (short) ((40 * 7) / ((double) 1 / 20)));
					
					cellshcntr = rowshcntr.createCell((short) 3);
					cellshcntr.setCellStyle(my_style1);
					cellshcntr.setCellValue("MLO");
					cmOnlySheetSTORAGEINVOICESepInv.setColumnWidth(4, (short) ((40 * 7) / ((double) 1 / 20)));
					
					cellshcntr = rowshcntr.createCell((short) 4);
					cellshcntr.setCellStyle(my_style1);
					cellshcntr.setCellValue("TDL Container List");
					cmOnlySheetSTORAGEINVOICESepInv.setColumnWidth(5, (short) ((40 * 7) / ((double) 1 / 20)));
					
					cellshcntr = rowshcntr.createCell((short) 5);
					cellshcntr.setCellStyle(my_style1);
					cellshcntr.setCellValue("Invoice Container List");
					cmOnlySheetSTORAGEINVOICESepInv.setColumnWidth(6, (short) ((40 * 7) / ((double) 1 / 20)));
					
					cellshcntr = rowshcntr.createCell((short) 6);
					cellshcntr.setCellStyle(my_style1);
					cellshcntr.setCellValue("Container Type");
					cmOnlySheetSTORAGEINVOICESepInv.setColumnWidth(7, (short) ((40 * 7) / ((double) 1 / 20)));
					
					cellshcntr = rowshcntr.createCell((short) 7);
					cellshcntr.setCellStyle(my_style1);
					cellshcntr.setCellValue("DPW Tariff");
					cmOnlySheetSTORAGEINVOICESepInv.setColumnWidth(8, (short) ((40 * 7) / ((double) 1 / 20)));
					
					cellshcntr = rowshcntr.createCell((short) 8);
					cellshcntr.setCellStyle(my_style1);
					cellshcntr.setCellValue("Storage days");
					cmOnlySheetSTORAGEINVOICESepInv.setColumnWidth(9, (short) ((40 * 7) / ((double) 1 / 20)));
					
					cellshcntr = rowshcntr.createCell((short) 9);
					cellshcntr.setCellStyle(my_style1);
					cellshcntr.setCellValue("Total Tariff");
					cmOnlySheetSTORAGEINVOICESepInv.setColumnWidth(10, (short) ((40 * 7) / ((double) 1 / 20)));
					
					cellshcntr = rowshcntr.createCell((short) 10);
					cellshcntr.setCellStyle(my_style1);
					cellshcntr.setCellValue("Line Code");
					cmOnlySheetSTORAGEINVOICESepInv.setColumnWidth(11, (short) ((40 * 7) / ((double) 1 / 20)));
					
					
					///////summary sheet/////////
					Row rowshsm1 = excelSheetSummarySTORAGEINVOICESepInv.createRow((short) 1);
					excelSheetSummarySTORAGEINVOICESepInv.createFreezePane(0, 2);
					rowshsm1.setHeight((short) 350);
					

					Cell cellshsm1 = rowshsm1.createCell((short) 0);
					cellshsm1.setCellStyle(my_style1);
					cellshsm1.setCellValue("DPW Invoice No");
					excelSheetSummarySTORAGEINVOICESepInv.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));
					
					cellshsm1 = rowshsm1.createCell((short) 1);
					cellshsm1.setCellStyle(my_style1);
					cellshsm1.setCellValue("Rotation No");
					excelSheetSummarySTORAGEINVOICESepInv.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));


					cellshsm1 = rowshsm1.createCell((short) 2);
					cellshsm1.setCellStyle(my_style1);
					cellshsm1.setCellValue("Stroage Count");
					excelSheetSummarySTORAGEINVOICESepInv.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
					
					cellshsm1 = rowshsm1.createCell((short) 3);
					cellshsm1.setCellStyle(my_style1);
					cellshsm1.setCellValue("Move Count");
					excelSheetSummarySTORAGEINVOICESepInv.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
					
					cellshsm1 = rowshsm1.createCell((short) 4);
					cellshsm1.setCellStyle(my_style1);
					cellshsm1.setCellValue("Unmatched Count");
					excelSheetSummarySTORAGEINVOICESepInv.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
					
					cellshsm1 = rowshsm1.createCell((short) 5);
					cellshsm1.setCellStyle(my_style1);
					cellshsm1.setCellValue("MLO");
					excelSheetSummarySTORAGEINVOICESepInv.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
					
					cellshsm1 = rowshsm1.createCell((short) 6);
					cellshsm1.setCellStyle(my_style1);
					cellshsm1.setCellValue("Line Code");
					excelSheetSummarySTORAGEINVOICESepInv.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			
			private void setExcelRowsSTORAGEINVOICESepInv(XSSFWorkbook workbook, XSSFSheet matchSheetSTORAGEINVOICESepInv, XSSFSheet cmOnlySheetSTORAGEINVOICESepInv, XSSFSheet excelSheetSummarySTORAGEINVOICESepInv,
					List<Map<String,Object>> matchListSTORAGEINVOICESepInv, List<Map<String,Object>> cmOnlyListSTORAGEINVOICESepInv,List<Map<String,Object>>  summarySTORAGEINVOICESepInv,
					XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5,
					XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8, XSSFCellStyle my_style9,XSSFCellStyle my_style10,XSSFCellStyle my_style11) {
				int record = 2, sno = 1;
				try {

					record = 2;//////reinitialized
						for (Map row : matchListSTORAGEINVOICESepInv) {

							Row row1 = matchSheetSTORAGEINVOICESepInv.createRow((short) record++);
							row1.setHeight((short) 350);
							
							Cell cell1 = row1.createCell((short) 0);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("storage_invoice_no"))).trim());

							cell1 = row1.createCell((short) 1);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation_no"))).trim());

							cell1 = row1.createCell((short) 2);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("invoicetype"))).trim());

							cell1 = row1.createCell((short) 3);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("mlo"))).trim());
							
							cell1 = row1.createCell((short) 4);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcontainer"))).trim());
							
							cell1 = row1.createCell((short) 5);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("invoicecontainer"))).trim());
							
							cell1 = row1.createCell((short) 6);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("container_type"))).trim());
							
							cell1 = row1.createCell((short) 7);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("dpwtariff"))).trim());
							
							cell1 = row1.createCell((short) 8);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("noofdays"))).trim());
							
							cell1 = row1.createCell((short) 9);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("totaltariff"))).trim());
							
							cell1 = row1.createCell((short) 10);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("line_code"))).trim());
						}
						
						
						record = 2;//////reinitialized
						for (Map row : cmOnlyListSTORAGEINVOICESepInv) {

							Row row1 = cmOnlySheetSTORAGEINVOICESepInv.createRow((short) record++);
							row1.setHeight((short) 350);
							
							Cell cell1 = row1.createCell((short) 0);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("storage_invoice_no"))).trim());

							cell1 = row1.createCell((short) 1);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation_no"))).trim());

							cell1 = row1.createCell((short) 2);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("invoicetype"))).trim());

							cell1 = row1.createCell((short) 3);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("mlo"))).trim());
							
							cell1 = row1.createCell((short) 4);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcontainer"))).trim());
							
							cell1 = row1.createCell((short) 5);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("invoicecontainer"))).trim());
							
							cell1 = row1.createCell((short) 6);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("container_type"))).trim());
							
							cell1 = row1.createCell((short) 7);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("dpwtariff"))).trim());
							
							cell1 = row1.createCell((short) 8);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("noofdays"))).trim());
							
							cell1 = row1.createCell((short) 9);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("totaltariff"))).trim());
							
							cell1 = row1.createCell((short) 10);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("line_code"))).trim());
							
						}
						
						
						
						record = 2;//////reinitialized
						for (Map row : summarySTORAGEINVOICESepInv) {

							Row row1 = excelSheetSummarySTORAGEINVOICESepInv.createRow((short) record++);
							row1.setHeight((short) 350);
							
							Cell cell1 = row1.createCell((short) 0);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("storage_invoice_no"))).trim());
							
							cell1 = row1.createCell((short) 1);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("surotation"))).trim());

							cell1 = row1.createCell((short) 2);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcount"))).trim());

							cell1 = row1.createCell((short) 3);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cmcount"))).trim());

							cell1 = row1.createCell((short) 4);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("unmatchedcnt"))).trim());
							
							cell1 = row1.createCell((short) 5);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("mlo"))).trim());
							
							cell1 = row1.createCell((short) 6);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("storageline"))).trim());
							
															
						}
					//}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			
			private void writeExcelSTORAGEINVOICESepInv(XSSFWorkbook workbook, String filePath, String filePathName) {
				String fileName = null;
				if (!filePathName.equals("PayerMaster")) {
					fileName = filePath + "/" + filePathName + ".xlsx";
				} else {
					fileName = filePath + "/PayerMaster.xlsx";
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
			
			//STORAGEINVOICE separte inv discrepancy chk end//
																																											
			
	public void setMergingStyle(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
		}
	}
	
	
	@Override
	public List<CommonUtilityBean> getrotation() {
		return StorageInvoiceDAO.getrotation();
	}
}
