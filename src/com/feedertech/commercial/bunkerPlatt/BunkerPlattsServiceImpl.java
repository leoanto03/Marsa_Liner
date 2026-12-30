package com.feedertech.commercial.bunkerPlatt;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.dashboardscreen.ChartBean;
import com.feedertech.master.user.UserDetail;
import com.itextpdf.text.pdf.PdfReader;
import com.itextpdf.text.pdf.parser.PdfTextExtractor;
@Service
public class BunkerPlattsServiceImpl implements BunkerPlattsService{
	@Autowired
	BunkerPlattsDAO BunkerPlattsDAO;

	@Override
	public BunkerPlattsResultBean getListME(BunkerPlatts bean)  throws CustomException{
		// TODO Auto-generated method stub
		return BunkerPlattsDAO.getListME(bean);
	}
	@Override
	public BunkerPlattsResultBean getListAP(BunkerPlatts bean)  throws CustomException{
		// TODO Auto-generated method stub
		return BunkerPlattsDAO.getListAP(bean);
	}
	@Override
	public BunkerPlattsResultBean getListEurope(BunkerPlatts bean)  throws CustomException{
		// TODO Auto-generated method stub
		return BunkerPlattsDAO.getListEurope(bean);
	}
	@Override
	public BunkerPlattsResultBean getListAmerica(BunkerPlatts bean)  throws CustomException{
		// TODO Auto-generated method stub
		return BunkerPlattsDAO.getListAmerica(bean);
	}
	
	@Override
	public BunkerPlattsResultBean getTenderList(BunkerPlatts bean)  throws CustomException{
		// TODO Auto-generated method stub
		return BunkerPlattsDAO.getTenderList(bean);
	}

	@Override
	public BunkerPlatts addTender(List<BunkerPlatts> BunkerPlatts, String userId)  throws CustomException  {
		// TODO Auto-generated method stub
		return BunkerPlattsDAO.addTender(BunkerPlatts,userId);
	}

	@Override
	public BunkerPlatts addSpecialCal(List<BunkerPlatts> BunkerPlatts, String userId)  throws CustomException  {
		// TODO Auto-generated method stub
		return BunkerPlattsDAO.addSpecialCal(BunkerPlatts,userId);
	}

	@Override
	public BunkerPlattsResultBean getTenderCalendar(String tenderCalendarId) {
		// TODO Auto-generated method stub
		return BunkerPlattsDAO.getTenderCalendar(tenderCalendarId);
	}

	@Override
	public BunkerPlattsResultBean getSpecialCalValues(String portCode) {
		// TODO Auto-generated method stub
		return BunkerPlattsDAO.getSpecialCalValues(portCode);
	}

	@Override
	public BunkerPlatts updateTenderCalendar(BunkerPlatts BunkerPlatts, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return BunkerPlattsDAO.updateTenderCalendar(BunkerPlatts,userId);
	}

	@Override
	public boolean deleteTenderCalendar(String tenderCalendarId) {
		// TODO Auto-generated method stub
		return BunkerPlattsDAO.deleteTenderCalendar(tenderCalendarId);
	}
	
	@Override
	public String generateExcelReportNew(BunkerPlatts objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		return BunkerPlattsDAO.generateExcelReportNew(objRequestBean, path, number);
	}
	
	@Override
	public String generateExcelReportRegional(BunkerPlatts objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		return BunkerPlattsDAO.generateExcelReportRegional(objRequestBean, path, number);
	}

	@Override
	public void insertFiles(String dbCode,String filename, String path) {
		BunkerPlattsDAO.insertFiles(dbCode,filename,path);
		
	}

	@Override
	public ChartBean getBunkerPlattsQtyValues( String daysandweeks ) {
		ChartBean chartBean = new ChartBean();
		try {
			chartBean = BunkerPlattsDAO.getBunkerPlattsQtyValues(daysandweeks);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return chartBean;
	}


	@Override
	public ChartBean getBunkerPlattsGraphValues(BunkerPlatts objRequestBean) {
		ChartBean chartBean = new ChartBean();
		try {
			chartBean = BunkerPlattsDAO.getBunkerPlattsGraphValues(objRequestBean);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return chartBean;
	}


	@Override
	public ChartBean getBunkerPlattsGraphValuesBunkerWise(BunkerPlatts objRequestBean) {
		ChartBean chartBean = new ChartBean();
		try {
			chartBean = BunkerPlattsDAO.getBunkerPlattsGraphValuesBunkerWise(objRequestBean);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return chartBean;
	}


	@Override
	public ChartBean getBunkerPlattsGraphValuesYearly(BunkerPlatts objRequestBean) {
		ChartBean chartBean = new ChartBean();
		try {
			chartBean = BunkerPlattsDAO.getBunkerPlattsGraphValuesYearly(objRequestBean);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return chartBean;
	}


	@Override
	public ChartBean getBunkerPlattsGraphValuesYearlyPort(BunkerPlatts objRequestBean) {
		ChartBean chartBean = new ChartBean();
		try {
			chartBean = BunkerPlattsDAO.getBunkerPlattsGraphValuesYearlyPort(objRequestBean);
		} catch (ParseException e) {
			e.printStackTrace();
		}
		return chartBean;
	}
		
	//upload
	@Override
	public String uploadFile(MultipartFile file) throws CustomException, IOException, Exception {
		return redExcelData(file.getInputStream(), file.getOriginalFilename(), file);
	}
	

	@Override
	public String redExcelData(InputStream fileobj, String fileName, MultipartFile file) throws Exception{

		ArrayList<BunkerPlattesFileUploadBean> BunkerList = new ArrayList<>();
		String alertMsg = "";
		String quantityAlert = "";
		//BunkerPlattesFileUploadBean objFileUploadBean = new BunkerPlattesFileUploadBean();
		BunkerPlattesFileUploadBean objFileUploadBean2 = new BunkerPlattesFileUploadBean();
		boolean check = true;
		boolean psa = true;
		try {
			String filePath = "";
			InputStream myxls = fileobj;
			String fileExtn = GetFileExtension(fileName);
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			Sheet sheet = null;
			Sheet sheet1 = null;
			Sheet sheet2 = null;
			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(myxls);
				sheet = wb_xssf.getSheetAt(0);
				sheet1 = wb_xssf.getSheetAt(1); }
			
			if (fileExtn.equalsIgnoreCase("xls")) {
				POIFSFileSystem fs = new POIFSFileSystem(myxls);
				wb_hssf = new HSSFWorkbook(fs);
				sheet = wb_hssf.getSheetAt(0);
				sheet1 = wb_hssf.getSheetAt(1);
			}
			//List  polList = BunkerPlattsDAO.getPort(objFileUploadBean.getPort());
			
			
			
			
			
			
			
			Row row = sheet.getRow(0);

			
			if (check) {
				Row row2 = sheet.getRow(0);
				if (row2 == null) {
					quantityAlert = "Port name is empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell port = row2.getCell((short) 1);
					if (port == null) {
						quantityAlert = "Port name is empty. " + "Excel file cannot be uploaded.";
						check = false;
					} else {

						if (BunkerPlattsDAO.checkPort(port.getStringCellValue().trim()) == 0) {
							quantityAlert += port.getStringCellValue() + " : Port code are not available or wrong ";
							check = false;
						} else {
							objFileUploadBean2.setPort(port.getStringCellValue().trim());
							
							/*if(!polList.contains(port.getStringCellValue().trim())){
								quantityAlert += port.getStringCellValue() + " : Port Not present in voyage or system . " + "Excel file cannot be uploaded.";
								check = false;
							}*/
						}
					}
					if (objFileUploadBean2.getPort() == "") {
						quantityAlert = "Port name is empty. " + "Excel file cannot be uploaded.";
						check = false;
					}
					else {
						check = true;
						
					}
				}
			}
			
			
			List<String> bunkerplattsNoList=new ArrayList<>();
			if (check) {
				boolean flag = true;
				int i = 5;
				loop1: while (flag) {

					Row rowNext = sheet.getRow(i);

					if (rowNext == null) {
						flag = false;
						// System.out.println("containerNo111=");
					} else if ((rowNext.getCell((short) 1) == null || rowNext.getCell((short) 1).getCellType() == 3)
							&& (rowNext.getCell((short) 3) == null || rowNext.getCell((short) 3).getCellType() == 3)
							&& (rowNext.getCell((short) 4) == null || rowNext.getCell((short) 4).getCellType() == 3)
							&& (rowNext.getCell((short) 6) == null || rowNext.getCell((short) 6).getCellType() == 3)
							&& (rowNext.getCell((short) 14) == null || rowNext.getCell((short) 14).getCellType() == 3)) 
					{

						break loop1;

					} else {
						//BunkerPlattesFileUploadBean objFileUploadBean2 = new BunkerPlattesFileUploadBean();

						Cell Date = rowNext.getCell((short) 0); // 2cell
						
						if (Date == null || Date.getCellType() == 3) {
							objFileUploadBean2.setDate(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(Date));
						} else if (Date.getCellType() == 0) {
							
							
							
							
							Date javaDate= DateUtil.getJavaDate(Date.getNumericCellValue());
							objFileUploadBean2.setDate(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(javaDate));

						} else if (Date.getCellType() == 1) {
							DataFormatter formatter = new DataFormatter();
							String val = formatter.formatCellValue(Date);
							

							try {
								objFileUploadBean2.setDate(val);
							} catch (Exception e) {
								quantityAlert = " Date is empty " + "Excel file cannot be uploaded";
								break loop1;
							}

						} else if (Date.getCellType() == 4 || Date.getCellType() == 5) {
							DataFormatter formatter = new DataFormatter();
							String val = formatter.formatCellValue(Date);
							objFileUploadBean2.setDate(val);

						} else {
							quantityAlert = "Date is empty. " + "Excel file cannot be uploaded";
							break loop1;
						}
						Cell VLSFO = rowNext.getCell((short) 1);

						if (VLSFO == null) {
							objFileUploadBean2.setLowsulphur("");
							quantityAlert = "Vlsfo should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (VLSFO.getCellType() == 0) {
							objFileUploadBean2.setLowsulphur(String.valueOf(VLSFO.getNumericCellValue()));

						} else if (VLSFO.getCellType() == 3 || VLSFO.getCellType() == 4 || VLSFO.getCellType() == 5) {
							objFileUploadBean2.setLowsulphur("0");
							quantityAlert = "Vlsfo should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;

						} else if (VLSFO.getCellType() == 1) {
							objFileUploadBean2.setLowsulphur(VLSFO.getStringCellValue().trim());

						} else if (objFileUploadBean2.getLowsulphur().equalsIgnoreCase("")) {
							quantityAlert = "Vlsfo should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Vlsfo should be in Alpha numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}

						
						
						Cell HSFO = rowNext.getCell((short) 2);
						if (HSFO == null) {
							objFileUploadBean2.setHighsulphur("");
							quantityAlert = "Hsfo should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (HSFO.getCellType() == 0) {
							objFileUploadBean2.setHighsulphur(String.valueOf(HSFO.getNumericCellValue()));

						} else if (HSFO.getCellType() == 3 || HSFO.getCellType() == 4 || HSFO.getCellType() == 5) {
							objFileUploadBean2.setHighsulphur("0");
							quantityAlert = "Hsfo should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;

						} else if (HSFO.getCellType() == 1) {
							objFileUploadBean2.setHighsulphur(HSFO.getStringCellValue().trim());

						} else if (objFileUploadBean2.getHighsulphur().equalsIgnoreCase("")) {
							quantityAlert = "Hsfo should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Hsfo should be in Alpha numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}
						
						
						
						
						
						Cell LSMGO = rowNext.getCell((short) 3);
						
						if (LSMGO == null) {
							objFileUploadBean2.setLsmgo("");
							quantityAlert = "LSMGO should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} 
						
						else if (LSMGO.getCellType() == 0) {
							objFileUploadBean2.setLsmgo(String.valueOf(LSMGO.getNumericCellValue()));							

						} else if (LSMGO.getCellType() == 3 || LSMGO.getCellType() == 4 || LSMGO.getCellType() == 5) {
							objFileUploadBean2.setLsmgo("0");
							quantityAlert = "LSMGO should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;

						} else if (LSMGO.getCellType() == 1) {
							objFileUploadBean2.setLsmgo(LSMGO.getStringCellValue().trim());

						} else if (objFileUploadBean2.getLsmgo().equalsIgnoreCase("")) {
							quantityAlert = "LSMGO should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "LSMGO should be in Alpha numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell MGO = rowNext.getCell((short) 4);
						
						if (MGO == null) {
							objFileUploadBean2.setMgohighsulphur("");
							quantityAlert = "MGO should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (LSMGO.getCellType() == 1) {
							objFileUploadBean2.setMgohighsulphur(String.valueOf(MGO.getNumericCellValue()));

						}
						else if (MGO.getCellType() == 0) {
							objFileUploadBean2.setMgohighsulphur(String.valueOf(MGO.getNumericCellValue()));	
							}
						else if (MGO.getCellType() == 3 || MGO.getCellType() == 4 || MGO.getCellType() == 5) {
							objFileUploadBean2.setMgohighsulphur("0");
							quantityAlert = "MGO should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;

						} else if (MGO.getCellType() == 1) {
							objFileUploadBean2.setMgohighsulphur(MGO.getStringCellValue().trim());

						} else if (objFileUploadBean2.getMgohighsulphur().equalsIgnoreCase("")) {
							quantityAlert = "MGO should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "MGO should be in Alpha numeric. " + "Excel file cannot be uploaded";
							break loop1;}	
						
						
						Cell MGO5 = rowNext.getCell((short) 5);						
						
						if (MGO5 == null) {
							objFileUploadBean2.setMgo5("");
							quantityAlert = "MGO5 should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (MGO5.getCellType() == 0) {
							objFileUploadBean2.setMgo5(String.valueOf(MGO5.getNumericCellValue()));

						} else if (MGO5.getCellType() == 3 || MGO5.getCellType() == 4 || MGO5.getCellType() == 5) {
							objFileUploadBean2.setMgo5("0");
							quantityAlert = "MGO5 should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;

						} else if (VLSFO.getCellType() == 1) {
							objFileUploadBean2.setMgo5(MGO5.getStringCellValue().trim());

						} else if (objFileUploadBean2.getMgo5().equalsIgnoreCase("")) {
							quantityAlert = "MGO5 should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "MGO5 should be in Alpha numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}	
						

						BunkerList.add(objFileUploadBean2);
						
						if (quantityAlert == null || "".equals(quantityAlert)) {
							 fileWrite(file, filePath, fileExtn);
						 	alertMsg = BunkerPlattsDAO.uploadFile(BunkerList, objFileUploadBean2);
							if (alertMsg.contains("uploaded successfully!")) {
								alertMsg = alertMsg;
							} else {
								alertMsg = quantityAlert;
							}
						} else {
							alertMsg = quantityAlert;
						}
						
					}
					i++;					
					
				}
				
			} else {
				alertMsg = quantityAlert;
			}
			
			
			
		  /*psa port*/
			
			
			
			//Row row = sheet.getRow(0);
             Row row11 = sheet1.getRow(0);
			
			System.out.println(row11);

			Row psaROW = sheet1.getRow(0);
			
			System.out.println(psaROW);
			if (psa) {
				Row row2 = sheet1.getRow(0);
				if (row2 == null) {
					quantityAlert = "Port name is empty. Excel file cannot be uploaded.";
					psa = false;

				} else {
					Cell port = row2.getCell((short) 1);
					if (port == null) {
						quantityAlert = "Port name is empty. " + "Excel file cannot be uploaded.";
						check = false;
					} else {

						if (BunkerPlattsDAO.checkPort(port.getStringCellValue().trim()) == 0) {
							quantityAlert += port.getStringCellValue() + " : Port code are not available or wrong ";
							psa = false;
						} else {
							objFileUploadBean2.setPort(port.getStringCellValue().trim());
							
							/*if(!polList.contains(port.getStringCellValue().trim())){
								quantityAlert += port.getStringCellValue() + " : Port Not present in voyage or system . " + "Excel file cannot be uploaded.";
								check = false;
							}*/
						}
					}
					if (objFileUploadBean2.getPort() == "") {
						quantityAlert = "Port name is empty. " + "Excel file cannot be uploaded.";
						psa = false;
					}
					else {
						psa = true;
						
					}
				}
			}
			
			
			List<String> bunkerplattsNoList1=new ArrayList<>();
			if (psa) {
				boolean flagpsa = true;
				int i = 5;
				loop1: while (flagpsa) {

					Row rowNext = sheet1.getRow(i);

					if (rowNext == null) {
						flagpsa = false;
						// System.out.println("containerNo111=");
					} else if ((rowNext.getCell((short) 1) == null || rowNext.getCell((short) 1).getCellType() == 3)
							&& (rowNext.getCell((short) 3) == null || rowNext.getCell((short) 3).getCellType() == 3)
							&& (rowNext.getCell((short) 4) == null || rowNext.getCell((short) 4).getCellType() == 3)
							&& (rowNext.getCell((short) 6) == null || rowNext.getCell((short) 6).getCellType() == 3)
							&& (rowNext.getCell((short) 14) == null || rowNext.getCell((short) 14).getCellType() == 3)) 
					{

						break loop1;

					} else {
						//BunkerPlattesFileUploadBean objFileUploadBean2 = new BunkerPlattesFileUploadBean();

						Cell Date = rowNext.getCell((short) 0); // 2cell
						
						if (Date == null || Date.getCellType() == 3) {
							objFileUploadBean2.setDate(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(Date));
						} else if (Date.getCellType() == 0) {
							
							
							
							
							Date javaDate= DateUtil.getJavaDate(Date.getNumericCellValue());
							objFileUploadBean2.setDate(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(javaDate));

						} else if (Date.getCellType() == 1) {
							DataFormatter formatter = new DataFormatter();
							String val = formatter.formatCellValue(Date);
							

							try {
								objFileUploadBean2.setDate(val);
							} catch (Exception e) {
								quantityAlert = " Date is empty " + "Excel file cannot be uploaded";
								break loop1;
							}

						} else if (Date.getCellType() == 4 || Date.getCellType() == 5) {
							DataFormatter formatter = new DataFormatter();
							String val = formatter.formatCellValue(Date);
							objFileUploadBean2.setDate(val);

						} else {
							quantityAlert = "Date is empty. " + "Excel file cannot be uploaded";
							break loop1;
						}
						Cell VLSFO = rowNext.getCell((short) 1);

						if (VLSFO == null) {
							objFileUploadBean2.setLowsulphur("");
							quantityAlert = "Vlsfo should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (VLSFO.getCellType() == 0) {
							objFileUploadBean2.setLowsulphur(String.valueOf(VLSFO.getNumericCellValue()));

						} else if (VLSFO.getCellType() == 3 || VLSFO.getCellType() == 4 || VLSFO.getCellType() == 5) {
							objFileUploadBean2.setLowsulphur("0");
							quantityAlert = "Vlsfo should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;

						} else if (VLSFO.getCellType() == 1) {
							objFileUploadBean2.setLowsulphur(VLSFO.getStringCellValue().trim());

						} else if (objFileUploadBean2.getLowsulphur().equalsIgnoreCase("")) {
							quantityAlert = "Vlsfo should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Vlsfo should be in Alpha numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}

						
						
						
						
						Cell HSFO = rowNext.getCell((short) 2);
						if (HSFO == null) {
							objFileUploadBean2.setHighsulphur("");
							quantityAlert = "Hsfo should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (HSFO.getCellType() == 0) {
							objFileUploadBean2.setHighsulphur(String.valueOf(HSFO.getNumericCellValue()));

						} else if (HSFO.getCellType() == 3 || HSFO.getCellType() == 4 || HSFO.getCellType() == 5) {
							objFileUploadBean2.setHighsulphur("0");
							quantityAlert = "Hsfo should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;

						} else if (HSFO.getCellType() == 1) {
							objFileUploadBean2.setHighsulphur(HSFO.getStringCellValue().trim());

						} else if (objFileUploadBean2.getHighsulphur().equalsIgnoreCase("")) {
							quantityAlert = "Hsfo should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Hsfo should be in Alpha numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}
						
						
						
						
						
						Cell LSMGO = rowNext.getCell((short) 3);
						
						if (LSMGO == null) {
							objFileUploadBean2.setLsmgo("");
							quantityAlert = "LSMGO should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} 
						
						else if (LSMGO.getCellType() == 0) {
							objFileUploadBean2.setLsmgo(String.valueOf(LSMGO.getNumericCellValue()));							

						} else if (LSMGO.getCellType() == 3 || LSMGO.getCellType() == 4 || LSMGO.getCellType() == 5) {
							objFileUploadBean2.setLsmgo("0");
							quantityAlert = "LSMGO should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;

						} else if (LSMGO.getCellType() == 1) {
							objFileUploadBean2.setLsmgo(LSMGO.getStringCellValue().trim());

						} else if (objFileUploadBean2.getLsmgo().equalsIgnoreCase("")) {
							quantityAlert = "LSMGO should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "LSMGO should be in Alpha numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}

						
						
						
						Cell HSMGO = rowNext.getCell((short) 4);
						
						if (HSMGO == null) {
							objFileUploadBean2.setMgohighsulphur("");
							quantityAlert = "HSMGO should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (LSMGO.getCellType() == 1) {
							objFileUploadBean2.setMgohighsulphur(String.valueOf(HSMGO.getNumericCellValue()));

						}
						else if (HSMGO.getCellType() == 0) {
							objFileUploadBean2.setMgohighsulphur(String.valueOf(HSMGO.getNumericCellValue()));	
							}
						else if (HSMGO.getCellType() == 3 || HSMGO.getCellType() == 4 || HSMGO.getCellType() == 5) {
							objFileUploadBean2.setMgohighsulphur("0");
							quantityAlert = "HSMGO should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;

						} else if (HSMGO.getCellType() == 1) {
							objFileUploadBean2.setMgohighsulphur(HSMGO.getStringCellValue().trim());

						} else if (objFileUploadBean2.getMgohighsulphur().equalsIgnoreCase("")) {
							quantityAlert = "HSMGO should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "HSMGO should be in Alpha numeric. " + "Excel file cannot be uploaded";
							break loop1;}	
						
						
						/*Cell MGO5 = rowNext.getCell((short) 5);						
						
						if (MGO5 == null) {
							objFileUploadBean2.setMgo5("");
							quantityAlert = "MGO5 should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (MGO5.getCellType() == 0) {
							objFileUploadBean2.setMgo5(String.valueOf(MGO5.getNumericCellValue()));

						} else if (MGO5.getCellType() == 3 || MGO5.getCellType() == 4 || MGO5.getCellType() == 5) {
							objFileUploadBean2.setMgo5("0");
							quantityAlert = "MGO5 should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;

						} else if (VLSFO.getCellType() == 1) {
							objFileUploadBean2.setMgo5(MGO5.getStringCellValue().trim());

						} else if (objFileUploadBean2.getMgo5().equalsIgnoreCase("")) {
							quantityAlert = "MGO5 should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "MGO5 should be in Alpha numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}*/	
						

						Cell GOPPM = rowNext.getCell((short) 5);
												
						if (GOPPM == null) {
							objFileUploadBean2.setGoppmsulphur("");
							quantityAlert = "Goppm should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (GOPPM.getCellType() == 1) {
							objFileUploadBean2.setGoppmsulphur(String.valueOf(GOPPM.getNumericCellValue()));

						}
						else if (GOPPM.getCellType() == 3 || GOPPM.getCellType() == 4 || GOPPM.getCellType() == 5) {
							objFileUploadBean2.setGoppmsulphur("0");
							quantityAlert = "Goppm should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;

						} 
						else if (GOPPM.getCellType() == 0) {
							objFileUploadBean2.setHighsulphur(String.valueOf(GOPPM.getNumericCellValue()));	
							}else if (GOPPM.getCellType() == 1) {
							objFileUploadBean2.setGoppmsulphur(GOPPM.getStringCellValue().trim());

						} else if (objFileUploadBean2.getGoppmsulphur().equalsIgnoreCase("")) {
							quantityAlert = "Goppm should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Goppm should be in Alpha numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}
						
						
                            Cell MOPS = rowNext.getCell((short) 6);
						
						if (MOPS == null) {
							objFileUploadBean2.setMopssulphur("");
							quantityAlert = "MOPS should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (MOPS.getCellType() == 1) {
							objFileUploadBean2.setMopssulphur(String.valueOf(MOPS.getNumericCellValue()));

						} 
						else if (MOPS.getCellType() == 0) {
							objFileUploadBean2.setHighsulphur(String.valueOf(MOPS.getNumericCellValue()));	
							}else if (MOPS.getCellType() == 3 || MOPS.getCellType() == 4 || MOPS.getCellType() == 5) {
							objFileUploadBean2.setMopssulphur("0");
							quantityAlert = "MOPS should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;

						} else if (MOPS.getCellType() == 1) {
							objFileUploadBean2.setMopssulphur(MOPS.getStringCellValue().trim());

						} else if (objFileUploadBean2.getMopssulphur().equalsIgnoreCase("")) {
							quantityAlert = "MOPS should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "MOPS should be in Alpha numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}
						







						

						BunkerList.add(objFileUploadBean2);
						
						if (quantityAlert == null || "".equals(quantityAlert)) {
							 fileWrite(file, filePath, fileExtn);
						 	alertMsg = BunkerPlattsDAO.uploadpsaportFile(BunkerList, objFileUploadBean2);
							if (alertMsg.contains("uploaded successfully!")) {
								alertMsg = alertMsg;
							} else {
								alertMsg = quantityAlert;
							}
						} else {
							alertMsg = quantityAlert;
						}
						
					}
					i++;					
					
				}
				
			} else {
				alertMsg = quantityAlert;
			}
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			
			

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

		return alertMsg;
	}
	
	

	
	@Override
	public String uploadFileNew(MultipartFile file) throws CustomException, IOException, Exception {
		return redExcelDataNew(file.getInputStream(), file.getOriginalFilename(), file);
	}
	

	@Override
	public String redExcelDataNew(InputStream fileobj, String fileName, MultipartFile file) throws Exception{

		ArrayList<BunkerPlattesFileUploadBean> BunkerList = new ArrayList<>();
		String alertMsg = "";
		String quantityAlert = "";
		List<BunkerPlattesFileUploadBean> orginalObj = new ArrayList<>();
		boolean check = true;
		BunkerPlatts bean = new BunkerPlatts();
		try {
			String portmain = null;
			String descriptionmain = null;
			Double vlso = null;
			Double hsfo = null;
			Double lmgo = null;
			Double mgo = null;
			int countofLoop = 0;
			String filePath = "";
			InputStream myxls = fileobj;
			String fileExtn = GetFileExtension(fileName);
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			Sheet sheet = null;
			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(myxls);
				sheet = wb_xssf.getSheetAt(0);
			}
			
			if (fileExtn.equalsIgnoreCase("xls")) {
				POIFSFileSystem fs = new POIFSFileSystem(myxls);
				wb_hssf = new HSSFWorkbook(fs);
				sheet = wb_hssf.getSheetAt(0);
			}

			for (int rowCount = 2; rowCount <= sheet.getLastRowNum(); rowCount++) {
				BunkerPlattesFileUploadBean objFileUploadBean2 = new BunkerPlattesFileUploadBean();
				Row row = sheet.getRow(rowCount);
				if (row == null) {

				} else {
					Cell port = row.getCell((short) 0);
					if (port == null) {
						quantityAlert = "<li> row " + (rowCount + 1) + " : Port name is empty. Excel file cannot be uploaded.";
						check = false;
					} else if (port.getCellType() == 0 || port.getCellType() == 3 || port.getCellType() == 4 || port.getCellType() == 5) { // CELL TYPE IS NOT NUMERIC
						quantityAlert = " Port Cell Format Should be String . " + "Excel file cannot be uploaded.";
						check = false;
					} else if (BunkerPlattsDAO.checkPort(port.getStringCellValue().trim()) == 0) {
						quantityAlert += port.getStringCellValue() + " : Port code are not available or wrong ";
						check = false;
					} else {
						portmain = port.getStringCellValue().trim();
						objFileUploadBean2.setPort(port.getStringCellValue().trim());						
					}

					///////////////////////////////
					java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
					Cell validfromCell = row.getCell(4);
					if (validfromCell == null) {
						quantityAlert = "<li> row" + (rowCount + 1) + " :Date is empty. " + "Excel file cannot be uploaded.";
						check = false;
					} else if (validfromCell.getCellType() == 1) {
						// CELL TYPES IS A STRING
						quantityAlert = "<li> row" + (rowCount + 1) + " Date Cell Format Should be (DD/MM/YYYY) . "
								+ "Excel file cannot be uploaded.";
						check = false;

					} else if (validfromCell.getCellType() == 0) {
						// CELL TYPE IS NUMERIC
						objFileUploadBean2.setDate(formatter.format(validfromCell.getDateCellValue()));
					}					
					int checkCount = BunkerPlattsDAO.checkPortandDate(objFileUploadBean2.getPort(), objFileUploadBean2.getDate());

					if (checkCount==0) {
					Cell description = row.getCell((short) 1);
					if (description == null) {
						quantityAlert = "<li> row " + (rowCount + 1) + " : Description is empty. Excel file cannot be uploaded.";
						check = false;
					} else if (description.getCellType() == 0 || port.getCellType() == 3 || port.getCellType() == 4 || port.getCellType() == 5) { // CELL TYPE IS NOT NUMERIC
						quantityAlert = " Description Cell Format Should be String . " + "Excel file cannot be uploaded.";
						check = false;
					} else if (description.getCellType() == 1) {
						String descriptionDetails = description.getStringCellValue().trim();
						descriptionmain = descriptionDetails;
						Cell original = row.getCell((short) 6);
						if (descriptionDetails.contains("380")) {
							if (original == null) {
								quantityAlert = "Original should Not be in Empty. " + "Excel file cannot be uploaded";
								check = false;
							} else if (original.getCellType() == 3 || original.getCellType() == 4 || original.getCellType() == 5) {
								quantityAlert = "Original should Not be in Empty. " + "Excel file cannot be uploaded";
								check = false;
							} else if (original.getCellType() == 1) {
								quantityAlert = "Original should Not be in String. " + "Excel file cannot be uploaded";
								check = false;
							} else if (original.getCellType() == 0) {
								countofLoop += 1;
								hsfo = original.getNumericCellValue();
								objFileUploadBean2.setHSFORate(original.getNumericCellValue());
							}  else {
								quantityAlert = "Original should be in numeric. " + "Excel file cannot be uploaded";
							}
						} else if (descriptionDetails.contains("0.1%")) {
							if (original == null) {
								quantityAlert = "Original should Not be in Empty. " + "Excel file cannot be uploaded";
								check = false;
							} else if (original.getCellType() == 3 || original.getCellType() == 4 || original.getCellType() == 5) {
								quantityAlert = "Original should Not be in Empty. " + "Excel file cannot be uploaded";
								check = false;
							} else if (original.getCellType() == 1) {
								quantityAlert = "Original should Not be in String. " + "Excel file cannot be uploaded";
								check = false;
							} else if (original.getCellType() == 0) {
								countofLoop += 1;
								lmgo = original.getNumericCellValue();
								objFileUploadBean2.setLSMGORate(original.getNumericCellValue());
							} else {
								quantityAlert = "Original should be in numeric. " + "Excel file cannot be uploaded";
							}							
						} else if (descriptionDetails.contains("Marine Fuel 0.5%")) {
							if (original == null) {
								quantityAlert = "Original should Not be in Empty. " + "Excel file cannot be uploaded";
								check = false;
							} else if (original.getCellType() == 3 || original.getCellType() == 4 || original.getCellType() == 5) {
								quantityAlert = "Original should Not be in Empty. " + "Excel file cannot be uploaded";
								check = false;
							} else if (original.getCellType() == 1) {
								quantityAlert = "Original should Not be in String. " + "Excel file cannot be uploaded";
								check = false;
							} else if (original.getCellType() == 0) {
								countofLoop += 1;
								vlso = original.getNumericCellValue();
								objFileUploadBean2.setVLSFORate(original.getNumericCellValue());
							} else {
								quantityAlert = "Original should be in numeric. " + "Excel file cannot be uploaded";
							}							
						} else if (descriptionDetails.contains("Marine Gasoil 0.5%")) {
							if (original == null) {
								quantityAlert = "Original should Not be in Empty. " + "Excel file cannot be uploaded";
								check = false;
							} else if (original.getCellType() == 3 || original.getCellType() == 4 || original.getCellType() == 5) {
								quantityAlert = "Original should Not be in Empty. " + "Excel file cannot be uploaded";
								check = false;
							} else if (original.getCellType() == 1) {
								quantityAlert = "Original should Not be in String. " + "Excel file cannot be uploaded";
								check = false;
							} else if (original.getCellType() == 0) {
								countofLoop += 1;
								mgo = original.getNumericCellValue();
								objFileUploadBean2.setMGORate(original.getNumericCellValue());
							} else {
								quantityAlert = "Original should be in numeric. " + "Excel file cannot be uploaded";
							}							
						} else {
							quantityAlert +="<li> row " + (rowCount + 1) + " :  Description is not matching";
							check = false;							
						}
					} else {
						quantityAlert = "<li> row " + (rowCount + 1) + " : Description is empty. Excel file cannot be uploaded.";
						check = false;						
					}
				} else {
					quantityAlert = "<li> row " + (rowCount + 1) + " : Data already available for port and date. Excel file cannot be uploaded.";
					check = false;						
				}
				}
				
				if (portmain != null && countofLoop==4 && hsfo != null && lmgo != null && vlso != null && mgo != null) {
					objFileUploadBean2.setPort(portmain);
					objFileUploadBean2.setHSFORate(hsfo);
					objFileUploadBean2.setLSMGORate(lmgo);
					objFileUploadBean2.setVLSFORate(vlso);
					objFileUploadBean2.setMGORate(mgo);
					orginalObj.add(objFileUploadBean2);
					portmain = null; countofLoop = 0; hsfo = null; lmgo = null; vlso= null; mgo = null;
				}
			}
			if (check) {
				if (quantityAlert == null || quantityAlert.isEmpty()) {
					bean = BunkerPlattsDAO.addTenderNew(orginalObj);
					if (bean.isSuccess()) {
						quantityAlert = "uploaded successfully!";
					} else {
						quantityAlert = "Not Saved!";						
					}
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			quantityAlert = quantityAlert+ " Please check error:"+ e.getMessage();
			throw e;
		}

		return quantityAlert;
	}

	@SuppressWarnings("unchecked")		
	@Override	
	public String bulkUploadCSVFile(MultipartFile file) throws CustomException, IOException, Exception {
		BunkerPlattsResultBean objTransDischargeLoadResultBean = new BunkerPlattsResultBean();
		List<BunkerPlattesFileUploadBean> orginalObj = new ArrayList<>();
		String quantityAlert = "";
		boolean check = true;
		int rowCount = 1;
		int countofLoop = 0;

		InputStream in;
		BunkerPlatts bean = new BunkerPlatts();
		try {
			String portmain = null;
			String descriptionmain = null;
			Double vlso = null;
			Double hsfo = null;
			Double lmgo = null;
			Double mgo = null;
			in = file.getInputStream();

			DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

			String filepath = ConfigurationProps.slotMessageFilesPath+ "/TransDischargeLoad";
			String path = filepath +"/" + FILE_DATE_FORMAT.format(new Date()) + "_" + file.getOriginalFilename();
			DateFormat FILE_Date_Mail = new SimpleDateFormat("dd-MM-yyyy");
			String dtfmt = FILE_Date_Mail.format(new Date());
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();



			BufferedReader reader = new BufferedReader(new InputStreamReader(in));
			String line;
			List list=new ArrayList();
			HashMap mMap = new HashMap();
			while ((line = reader.readLine()) != null) {
				BunkerPlattesFileUploadBean objFileUploadBean2 = new BunkerPlattesFileUploadBean();
				
				//System.out.println(line);
				
				String [] larr=line.replaceAll("\"\"", "").replaceAll("\"", "").split(",", -1);
			
				if(larr.length==9) {
					if (!larr[0].toUpperCase().equalsIgnoreCase("PORT") && !larr[1].toUpperCase().equalsIgnoreCase("DESCRIPTION") && !larr[2].toUpperCase().equalsIgnoreCase("SYMBOL")
							&& !larr[0].toUpperCase().equalsIgnoreCase("BATE") && !larr[0].toUpperCase().equalsIgnoreCase("DATE") && !larr[0].toUpperCase().equalsIgnoreCase("VALUE")
							&& !larr[0].toUpperCase().equalsIgnoreCase("AS OF") && !larr[0].toUpperCase().equalsIgnoreCase("UPDATE")) {
					if (larr[0] == null || larr[0] == "" || larr[0].isEmpty()) {
						quantityAlert = "<li> row " + (rowCount + 1) + " : Port name is empty. CSV file cannot be uploaded.";
						check = false;
						break;
					} else {
						try {
							if (BunkerPlattsDAO.checkPort(larr[0].trim()) == 0) {
								quantityAlert += larr[0] + " : Port code are not available or wrong ";
								check = false;
								break;
							} else {
								portmain = larr[0].trim();
								objFileUploadBean2.setPort(larr[0].trim());						
							}
						} catch (Exception e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
				
					///////////////////////////////
					java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
					String validfromCell = larr[4].trim();
					if (validfromCell == null || validfromCell == "" || validfromCell.isEmpty()) {
						quantityAlert = "<li> row" + (rowCount + 1) + " :Date is empty. " + "CSV file cannot be uploaded.";
						check = false;
						break;
					} else if (validfromCell != null && !validfromCell.isEmpty()) {
						// CELL TYPE IS NUMERIC
			            DateFormat destDf = new SimpleDateFormat("dd-MMMMM-yyyy HH:mm");
			            Date date = destDf.parse(validfromCell);
			            DateFormat srcDf = new SimpleDateFormat("dd/MM/yyyy");
			            validfromCell = srcDf.format(date);
						objFileUploadBean2.setDate(validfromCell);
					}					
					int checkCount = 0;
					try {
						checkCount = BunkerPlattsDAO.checkPortandDate(objFileUploadBean2.getPort(), objFileUploadBean2.getDate());
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

					if (checkCount==0) {
					String description = larr[1].trim();
					if (description == null || description == "" || description.isEmpty()) {
						quantityAlert = "<li> row " + (rowCount + 1) + " : Description is empty. CSV file cannot be uploaded.";
						check = false;
						break;
					} else if (description != null && !description.isEmpty()) {
						String descriptionDetails = description;
						descriptionmain = descriptionDetails;
						Integer original = Integer.parseInt(larr[6]);
						if (descriptionDetails.contains("380")) {
							if (original == null) {
								quantityAlert = "Original should Not be in Empty. " + "CSV file cannot be uploaded";
								check = false;
								break;
							} else if (original != null) {
								countofLoop += 1;
								hsfo = (double) Integer.parseInt(larr[6]);
								objFileUploadBean2.setHSFORate((double) Integer.parseInt(larr[6]));
							}  else {
								quantityAlert = "Original should be in numeric. " + "CSV file cannot be uploaded";
								break;
							}
						} else if (descriptionDetails.contains("0.1%")) {
							if (original == null) {
								quantityAlert = "Original should Not be in Empty. " + "CSV file cannot be uploaded";
								check = false;
								break;
							} else if (original != null) {
								countofLoop += 1;
								lmgo = (double) Integer.parseInt(larr[6]);
								objFileUploadBean2.setLSMGORate((double) Integer.parseInt(larr[6]));
							} else {
								quantityAlert = "Original should be in numeric. " + "CSV file cannot be uploaded";
								break;
							}							
						} else if (descriptionDetails.contains("Marine Fuel 0.5%")) {
							if (original == null) {
								quantityAlert = "Original should Not be in Empty. " + "CSV file cannot be uploaded";
								check = false;
								break;
							} else if (original != null) {
								countofLoop += 1;
								vlso = (double) Integer.parseInt(larr[6]);
								objFileUploadBean2.setVLSFORate((double) Integer.parseInt(larr[6]));
							} else {
								quantityAlert = "Original should be in numeric. " + "CSV file cannot be uploaded";
								break;
							}							
						} else if (descriptionDetails.contains("Marine Gasoil 0.5%")) {
							if (original == null) {
								quantityAlert = "Original should Not be in Empty. " + "CSV file cannot be uploaded";
								check = false;
								break;
							} else if (original != null) {
								countofLoop += 1;
								mgo = (double) Integer.parseInt(larr[6]);
								objFileUploadBean2.setMGORate((double) Integer.parseInt(larr[6]));
							} else {
								quantityAlert = "Original should be in numeric. " + "CSV file cannot be uploaded";
								break;
							}							
						} else {
							quantityAlert +="<li> row " + (rowCount + 1) + " :  Description is not matching. CSV file cannot be uploaded.";
							check = false;							
						}
					} else {
						quantityAlert = "<li> row " + (rowCount + 1) + " : Description is empty. CSV file cannot be uploaded.";
						check = false;	
						break;					
					}
				} else {
					quantityAlert = "<li> row " + (rowCount + 1) + " : Data already available for port and date. Excel file cannot be uploaded.";
					check = false;		
					break;				
				}
				
				if (portmain != null && countofLoop==4 && hsfo != null && lmgo != null && vlso != null && mgo != null) {
					objFileUploadBean2.setPort(portmain);
					objFileUploadBean2.setHSFORate(hsfo);
					objFileUploadBean2.setLSMGORate(lmgo);
					objFileUploadBean2.setVLSFORate(vlso);
					objFileUploadBean2.setMGORate(mgo);
					orginalObj.add(objFileUploadBean2);
					portmain = null; countofLoop = 0; hsfo = null; lmgo = null; vlso= null; mgo = null;
				}
					rowCount++;
				}
				}
				
			}

			if (check) {
				if (quantityAlert == null || quantityAlert.isEmpty()) {
					bean = BunkerPlattsDAO.addTenderNew(orginalObj);
					if (bean.isSuccess()) {
						quantityAlert = "uploaded successfully!";
					} else {
						quantityAlert = "Not Saved!";						
					}
				}
			}
			

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// TODO Auto-generated method stub
		return quantityAlert;
	}		
		
	
	private String fileWrite(MultipartFile file, String filePathStr, String fileExt) {
		String fileName = "";
		FileOutputStream out = null;
		try {
			String contentType = file.getContentType();
			fileName = file.getOriginalFilename();
			int fileSize = (int) file.getSize();
			byte[] fileData = file.getBytes();

			String dateTime = new SimpleDateFormat("dd-MM-yyyy HHmmss").format(Calendar.getInstance().getTime());

			String filePath = ConfigurationProps.slotMessageFilesPath;
			fileName = filePath + "/SlotMessage_" + filePathStr + "_" + dateTime + "." + fileExt;
			File f = new File(fileName);

			if (f.exists()) {
				System.out.println("File existed");
				Random rand = new Random();
				int randNo = rand.nextInt(50);
				fileName = filePath + "/SlotMessage_" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;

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
	
		
	
	private String GetFileExtension(String fname2) {
			String fileName = fname2;
			String ext = "";
			int mid = fileName.lastIndexOf(".");
			ext = fileName.substring(mid + 1, fileName.length());
			return ext;
		}

	@Override
	public BunkerPlattsResultBean getviewVlsfoMgoList(BunkerPlatts objBean)  throws SQLException {
		// TODO Auto-generated method stub
		return BunkerPlattsDAO.getviewVlsfoMgoList(objBean);
	}

	@Override
	public String generateExcelReport(BunkerPlatts objRequestBean, String exportFilesPath, String number) {
		// TODO Auto-generated method stub
		String fileName = "";
		try {
			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = wb.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderStyle.setVerticalAlignment((XSSFCellStyle.ALIGN_CENTER));
			mainHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderStyle.setFillForegroundColor(HSSFColor.LIGHT_ORANGE.index);
			mainHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);
			
			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setVerticalAlignment((XSSFCellStyle.ALIGN_CENTER));
			subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subHeaderStyle.setFillForegroundColor(HSSFColor.SEA_GREEN.index);
			subHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			
			BunkerPlattsResultBean rbean = BunkerPlattsDAO.getviewVlsfoMgoList(objRequestBean);
			
			if (objRequestBean.getBunkerType().equalsIgnoreCase("VLSFO")) {
				Sheet sheet1 = wb.createSheet("Bunker - VLSFO");
				setExcelMainHeadervlsfo(sheet1, mainHeaderStyle, objRequestBean);
				setExcelRowsvlsfo(sheet1, wb, objRequestBean, subHeaderStyle,rbean);
				setExcelSubHeadervlsfo(sheet1, subHeaderStyle,rbean);
				fileName = writeExcelvlsfo(wb, exportFilesPath, number);
				
				for (int i = 0; i < 14; i++) {
					sheet1.autoSizeColumn(i);
				}
				
			} else if (objRequestBean.getBunkerType().equalsIgnoreCase("LSMGO")) {
				Sheet sheet1 = wb.createSheet("Bunker - LSMGO");
				setExcelMainHeaderlsmgo(sheet1, mainHeaderStyle, objRequestBean);
				setExcelSubHeaderlsmgo(sheet1, subHeaderStyle,rbean);
				setExcelRowslsmgo(sheet1, wb, objRequestBean, subHeaderStyle,rbean);
				fileName = writeExcellsmgo(wb, exportFilesPath, number);
				
				for (int i = 0; i < 14; i++) {
					sheet1.autoSizeColumn(i);
				}
				
			}
			
			
	     }  catch (Exception e) {
				e.printStackTrace();
			}
			return fileName;
	}

	private void setExcelRowslsmgo(Sheet sheet1, XSSFWorkbook wb, BunkerPlatts objRequestBean, XSSFCellStyle subHeaderStyle, BunkerPlattsResultBean rbean) {
		// TODO Auto-generated method stub
		try {

			XSSFCellStyle my_style2 = wb.createCellStyle();
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Microsoft YaHei");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			// my_style2.setWrapText(true);
			

			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			int rowNumberCount = 4;

			for (int i = 0; i < rbean.getSearchlist().size(); i++) {

				String stringset = rbean.getSearchlist().get(i).toString();
				String[] arrayset = stringset.split(",");

				Row row0 = sheet1.createRow((short) rowNumberCount);
				int count = 0;
				for (String iertset : arrayset) {
					String[] subarrayset = iertset.split("=");

					if(!subarrayset[0].trim().equalsIgnoreCase("orderdate")) {
					Cell cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(subarrayset[1].replaceAll("}", ""));
					}
				}
				rowNumberCount = rowNumberCount + 1;
			}

			Row row0 = sheet1.createRow((short) rowNumberCount++);
			int count = 0;

			Cell cell = row0.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Average");

			for (int j = 0; j < rbean.getAvglist().size(); j++) {

				String stringset = rbean.getAvglist().get(j).toString();
				String[] arrayset = stringset.split(",");

				for (String iertset : arrayset) {
					String[] subarrayset = iertset.split("=");

					Pattern pattern = Pattern.compile("^[0-9]+(\\.[0-9]+)?$");
					Matcher matcher = pattern.matcher(subarrayset[1].replaceAll("}", "").trim());

					if(matcher.matches()) {
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellValue(subarrayset[1].replaceAll("\\.\\d+}|\\}", ""));
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelSubHeaderlsmgo(Sheet sheet1, XSSFCellStyle subHeaderStyle, BunkerPlattsResultBean rbean) {
		// TODO Auto-generated method stub
		
		try {

			int rowNumber = 0;
			Row row0 = sheet1.createRow((short) 3);
			row0.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("From Date");

			for (int i = 0; i < rbean.getHeaderList().size(); i++) {

				cell = row0.createCell(rowNumber++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue(rbean.getHeaderList().get(i).getPort());

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelSubHeadervlsfo(Sheet sheet1, XSSFCellStyle subHeaderStyle, BunkerPlattsResultBean rbean) {
		// TODO Auto-generated method stub
		try {
			
			int rowNumber = 0;			
			Row row0 = sheet1.createRow((short)3);
			row0.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

		    Cell cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("From Date");

			for(int i=0;i<rbean.getHeaderList().size();i++) {
				
			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(rbean.getHeaderList().get(i).getPort());
			
			}

			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRowsvlsfo(Sheet sheet1, XSSFWorkbook wb, BunkerPlatts objRequestBean, XSSFCellStyle subHeaderStyle, BunkerPlattsResultBean rbean) throws SQLException {
		// TODO Auto-generated method stub
		try {
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Microsoft YaHei");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);

			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);			
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
						
			int rowNumberCount = 4;
	  		
			   for (int i=0;i<rbean.getSearchlist().size();i++) {
				   
				   String stringset = rbean.getSearchlist().get(i).toString();
				   String [] arrayset = stringset.split(",");
				   
					Row row0 = sheet1.createRow((short) rowNumberCount);
					int count = 0;
					for (String iertset : arrayset) {
						String[] subarrayset = iertset.split("=");
						
						if(!subarrayset[0].trim().equalsIgnoreCase("orderdate")) {
						Cell cell = row0.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(subarrayset[1].replaceAll("}", ""));
						}
				   }
					rowNumberCount = rowNumberCount + 1;
			   }

				Row row0 = sheet1.createRow((short) rowNumberCount++);
				int count = 0;

				Cell cell = row0.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Average");

				for (int j = 0; j < rbean.getAvglist().size(); j++) {

					String stringset = rbean.getAvglist().get(j).toString();
					String[] arrayset = stringset.split(",");

					for (String iertset : arrayset) {
						String[] subarrayset = iertset.split("=");
						
						Pattern pattern = Pattern.compile("^[0-9]+(\\.[0-9]+)?$");
						Matcher matcher = pattern.matcher(subarrayset[1].replaceAll("}", "").trim());

						if(matcher.matches()) {
						cell = row0.createCell(count++);
						cell.setCellStyle(my_style3);
						cell.setCellValue(subarrayset[1].replaceAll("\\.\\d+}|\\}", ""));
						}
					}
				}
			   
			   
		} catch (Exception e) {
			e.printStackTrace();
		}		
	}

	private void setExcelMainHeaderlsmgo(Sheet sheet1, XSSFCellStyle mainHeaderStyle, BunkerPlatts objRequestBean) {
		// TODO Auto-generated method stub
		Row row = sheet1.createRow(0);
		sheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, 10));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderStyle);
		cell.setCellValue(" Bunker Platts LSMGO " + " ( " + objRequestBean.getFromdate() + "  -  " + objRequestBean.getToDate() + " ) ");
	}

	private void setExcelMainHeadervlsfo(Sheet sheet1, XSSFCellStyle mainHeaderStyle, BunkerPlatts objRequestBean) {
		// TODO Auto-generated method stub
		Row row = sheet1.createRow(0);
		sheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, 10));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderStyle);
		cell.setCellValue(" Bunker Platts VLSFO " + " ( " + objRequestBean.getFromdatevlsfo() + "  -  " + objRequestBean.getToDatevlsfo() + " ) ");
	}

	private String writeExcelvlsfo(XSSFWorkbook wb, String exportFilesPath, String number) {
		// TODO Auto-generated method stub
		String filename = "Bunker_Platts_VLSFO_" + number + ".xlsx";

		String l_str_file_out = exportFilesPath + File.separator + "/" + filename;
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			wb.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return filename;
	}
	
	private String writeExcellsmgo(XSSFWorkbook wb, String exportFilesPath, String number) {
		// TODO Auto-generated method stub
		String filename = "Bunker_Platts_LSMGO_" + number + ".xlsx";

		String l_str_file_out = exportFilesPath + File.separator + "/" + filename;
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			wb.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return filename;
	}

	@Override
	public BunkerPlattsResultBean uploadPdfFile(MultipartFile file) {
		// TODO Auto-generated method stub
		BunkerPlattsResultBean successbean = new BunkerPlattsResultBean();
		List<BunkerPlattesFileUploadBean> headerDataList = new ArrayList<>();
		List<String> stringsplit = new ArrayList<>();
		List<String> stringsplit2 = new ArrayList<>();
		List<String> stringsplit3 = new ArrayList<>();
		List<String> stringsplit4 = new ArrayList<>();
		List<String> stringsplit5 = new ArrayList<>();
		List<String> stringsplit6 = new ArrayList<>();
		String datetext =  "";
		String oldPortAbb = "";

		PdfReader reader;
		try {           
			reader = new PdfReader(file.getInputStream());
			int n = reader.getNumberOfPages();
			String textFromPage = "";
			String textFromPage2 = "";
			String textFromPage3 = "";
			String textFromPage4 = "";
			String textFromPage5 = "";
			String textFromPage6 = "";
			ArrayList<String> mainlist = new ArrayList<>();
			for (int j = 1; j <= n;j++) {
				
				if(j == 1) {
				textFromPage = PdfTextExtractor.getTextFromPage(reader, j);
				System.out.println(textFromPage);
				System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");
				
				String patterndate = "\\w+\\s+\\d{1,2},\\s+\\d{4}";

		        Pattern compiledPattern = Pattern.compile(patterndate);
		        Matcher matcherdate = compiledPattern.matcher(textFromPage);
		        
		        if(matcherdate.find()) {
					datetext = matcherdate.group().trim();
					DateFormat destDf = new SimpleDateFormat("MMMMM d, yyyy");
					Date date = destDf.parse(datetext);
					DateFormat srcDf = new SimpleDateFormat("dd/MM/yyyy");
					datetext = srcDf.format(date);
					}
				
		        String regex =  "\\b(\\S+\\s+\\S+)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b";//"(?<=NANA\\s)|((?:\\S+\\s*)+\\s*-?\\d+\\.\\d+\\s*\\+?-?\\d+\\.\\d+\\s*)";

		        Pattern pattern = Pattern.compile(regex);
		        Matcher matcher = pattern.matcher(textFromPage);

		        while (matcher.find()) {
		            String segment = matcher.group().trim();
		            System.out.println(segment);
		            stringsplit.add(segment);
		        }
				
				
				for (int i=0;i<stringsplit.size();i++) {
					
					BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
				
						System.out.println("\n Matches");
						System.out.println(stringsplit.get(i).trim());
						
						// Extract the string containing numbers with 3 decimal
						// points
						Pattern decimalPattern = Pattern.compile("\\b\\d{1,3}\\.\\d{3}\\b");
						Matcher decimalMatcher = decimalPattern.matcher(stringsplit.get(i).trim());
						if(decimalMatcher.find()) {
							System.out.println(decimalMatcher.toString());
							int matchStart = decimalMatcher.start();
				            
							int codeind = 0;
							int codeport = 0;
							int matchStartMinus = 0;
							if (matchStart > 0) {
					            codeind = matchStart - 8;
					            if (codeind != 0) {
					            	codeport = codeind - 1;
					            }
					            matchStartMinus = matchStart-1;
							}

				            String portAbb = stringsplit.get(i).substring(codeind, matchStartMinus);
				            try {
				            String port = stringsplit.get(i).substring(0, codeport);
				            } catch (StringIndexOutOfBoundsException e) {
				            	e.printStackTrace();
					            String port = stringsplit.get(i).substring(0, codeport);
				            }

				            System.out.println("Non-number segment: " + portAbb);
				            if(oldPortAbb.equalsIgnoreCase("AMFMN00")) {
				            	break;
				            }else {
				            bean.setPortabb(portAbb);
				            oldPortAbb = bean.getPortabb();
				            }
//				            System.out.println("Number segment: " + port);
//				            bean.setPort(port);
				            
							String decimalString = decimalMatcher.group();
							System.out.println("Decimal String: " + decimalString);
							bean.setRates(Double.parseDouble(decimalString));
						}

					bean.setDate(datetext);
					bean.setPageno(j);
					headerDataList.add(bean);

				}
			} else
				if(j == 2) {
				
				textFromPage2 = PdfTextExtractor.getTextFromPage(reader, j);
				System.out.println(textFromPage2);
				System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");

  
			    Pattern decimalPattern = Pattern.compile("\\b\\d{1,4}\\.\\d{2}\\b|\\b\\d{1,4}\\.\\d{3}\\b");
				Matcher decimalMatcher = decimalPattern.matcher(textFromPage2);
				
			        while (decimalMatcher.find()) {
			        	BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
			        	int startcount = decimalMatcher.end();
			        	int endcount = decimalMatcher.start()-1;
			        	
			        	if(textFromPage2.substring(startcount).startsWith("–") || textFromPage2.substring(endcount).startsWith("–") || textFromPage2.substring(startcount).startsWith("-") || textFromPage2.substring(endcount).startsWith("-") || textFromPage2.substring(endcount).startsWith("+") || textFromPage2.substring(decimalMatcher.start()).startsWith("0")) {
			        		
			        	}else {
			        		System.out.println("\n"+decimalMatcher.toString());
			        		String fuelName = textFromPage2.substring(decimalMatcher.start()-8,decimalMatcher.start()-1);

				        	 String rateValue = decimalMatcher.group();
				        	 
			        		Pattern patterncap = Pattern.compile("[A-Z]+\\d+$");
					        Matcher matchercap = patterncap.matcher(fuelName);
					        
					        if(matchercap.matches()) {
					        	 System.out.println("Fuel Name: " + fuelName);
						            System.out.println("Rate Value1: " + rateValue);
						            bean.setPortabb(fuelName);
						            bean.setRates(Double.parseDouble(rateValue));
					        }else {
					            fuelName = textFromPage2.substring(decimalMatcher.start()-22,decimalMatcher.start()-15);
					            
					            matchercap = patterncap.matcher(fuelName);
					            
					            if(matchercap.matches()) {
						        	 System.out.println("Fuel Name: " + fuelName);
							            System.out.println("Rate Value22: " + rateValue);
							            bean.setPortabb(fuelName);
							            bean.setRates(Double.parseDouble(rateValue));
						        }else {
						            fuelName = textFromPage2.substring(decimalMatcher.start()-9,decimalMatcher.start()-2);
						            
						            matchercap = patterncap.matcher(fuelName);
						            
						            if(matchercap.matches()) {
							        	 System.out.println("Fuel Name: " + fuelName);
								            System.out.println("Rate Value333: " + rateValue);
						             bean.setPortabb(fuelName);
						             bean.setRates(Double.parseDouble(rateValue));
							        }else {
							            fuelName = textFromPage2.substring(decimalMatcher.start()-24,decimalMatcher.start()-17);
							            
							            matchercap = patterncap.matcher(fuelName);
							            
							            if(matchercap.matches()) {
							            bean.setPortabb(fuelName);
							            bean.setRates(Double.parseDouble(rateValue));
							            System.out.println("Fuel Name: " + fuelName);
							            System.out.println("Rate Value4444: " + rateValue);
							            } else {
								            fuelName = textFromPage2.substring(decimalMatcher.start()-23,decimalMatcher.start()-17);
								            
								            matchercap = patterncap.matcher(fuelName);
								            
								            if(matchercap.matches()) {
								            bean.setPortabb(fuelName);
								            bean.setRates(Double.parseDouble(rateValue));
								            System.out.println("Fuel Name: " + fuelName);
								            System.out.println("Rate Value55555: " + rateValue);
								            } 
								        }
							        }
						        }
					        }
			        	}
			        	if(bean.getPortabb() != null && bean.getPortabb() != "" && !bean.getPortabb().isEmpty()) {
							bean.setDate(datetext);
							bean.setPageno(j);
							headerDataList.add(bean);
			        	}
			            System.out.println("----------------------");
			        }
			        
			} else if(j == 3) {
				
				textFromPage3 = PdfTextExtractor.getTextFromPage(reader, j);
				System.out.println(textFromPage3);
				System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");
				
		        //String regex =  "\\b(\\S+\\s+\\S+)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b";//"(?<=NANA\\s)|((?:\\S+\\s*)+\\s*-?\\d+\\.\\d+\\s*\\+?-?\\d+\\.\\d+\\s*)";
		        String regex = "\\b(\\S+(?:\\s+\\S+)?)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b"; //to allow single white space

		        Pattern pattern = Pattern.compile(regex);
		        Matcher matcher = pattern.matcher(textFromPage3);

		        while (matcher.find()) {
		            String segment = matcher.group().trim();
		            System.out.println(segment);
		            stringsplit3.add(segment);
		        }
				
				
				for (int i=0;i<stringsplit3.size();i++) {
					
					BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
				
						System.out.println("\n Matches");
						System.out.println(stringsplit3.get(i).trim());
											
						// Extract the string containing numbers with 3 decimal
						// points
						Pattern decimalPattern = Pattern.compile("\\b\\d{1,4}\\.\\d{3}\\b");
						Matcher decimalMatcher = decimalPattern.matcher(stringsplit3.get(i).trim().replaceAll("–","-"));
						if(decimalMatcher.find()) {
							String textcheck = stringsplit3.get(i).replaceAll("–","-");
							int matchStart = decimalMatcher.start();
				            
				            int codeind = matchStart - 9;

				            String portAbb = textcheck.substring(codeind, matchStart-2);
				           // String port = stringsplit3.get(i).substring(0, codeport);

				            System.out.println("Non-number segment: " + portAbb);

							Pattern patterncap = Pattern.compile("[A-Z]+\\d+$");
					        Matcher matchercap = patterncap.matcher(portAbb);
					        
					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	
								codeind = matchStart - 15;
								int codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
						        
						        if(matchercap.matches()) {
					            bean.setPortabb(portAbb);
								System.out.println("Non-number segment else : " + portAbb);
						        } else {
						        	
									codeind = matchStart - 15;
									codeport = codeind - 8;
									
									portAbb = textcheck.substring(codeport, codeind);

							        matchercap = patterncap.matcher(portAbb);
							        
							        if(matchercap.matches()) {
						            bean.setPortabb(portAbb);
									System.out.println("Non-number segment else2 : " + portAbb);
							        } else {
							        	
										codeind = matchStart - 16;
										codeport = codeind - 7;

										portAbb = textcheck.substring(codeport, codeind);
										
										 matchercap = patterncap.matcher(portAbb);
									        
									        if(matchercap.matches()) {
								            bean.setPortabb(portAbb);
											System.out.println("Non-number segment else3 : " + portAbb);
									        } else {
									        	
												codeind = matchStart - 17;
												codeport = codeind - 7;
												
												portAbb = textcheck.substring(codeport, codeind);
												
										System.out.println("Non-number segment else4 : " + portAbb);
										bean.setPortabb(portAbb);

									        }
							        }
						        }

					        }
				            
				         //   System.out.println("Number segment: " + port);
//				            bean.setPort("-");
				            
							String decimalString = decimalMatcher.group();
							System.out.println("Decimal String: " + decimalString);
							bean.setRates(Double.parseDouble(decimalString));
						}
				           

					bean.setDate(datetext);
					bean.setPageno(j);
					headerDataList.add(bean);

				}
			}
			 else if(j == 4) {
					
					textFromPage4 = PdfTextExtractor.getTextFromPage(reader, j);
					System.out.println(textFromPage4);
					System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");
					
			        String regex =  "\\b(\\S+\\s+\\S+)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b";//"(?<=NANA\\s)|((?:\\S+\\s*)+\\s*-?\\d+\\.\\d+\\s*\\+?-?\\d+\\.\\d+\\s*)";

			        Pattern pattern = Pattern.compile(regex);
			        Matcher matcher = pattern.matcher(textFromPage4);

			        while (matcher.find()) {
			            String segment = matcher.group().trim();
			            System.out.println(segment);
			            stringsplit4.add(segment);
			        }
					
					
					for (int i=0;i<stringsplit4.size();i++) {
						
						BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
					
							System.out.println("\n Matches");
							System.out.println(stringsplit4.get(i).trim());
												
							// Extract the string containing numbers with 3 decimal
							// points
							Pattern decimalPattern = Pattern.compile("\\b\\d{1,4}\\.\\d{3}\\b");
							Matcher decimalMatcher = decimalPattern.matcher(stringsplit4.get(i).trim().replaceAll("–","-"));
							if(decimalMatcher.find()) {
								String textcheck = stringsplit4.get(i).replaceAll("–","-");
								int matchStart = decimalMatcher.start();
					            
					            int codeind = matchStart - 9;

					            String portAbb = textcheck.substring(codeind, matchStart-2);
					           // String port = stringsplit3.get(i).substring(0, codeport);

					            System.out.println("Non-number segment: " + portAbb);

								Pattern patterncap = Pattern.compile("[A-Z]+\\d+$");
						        Matcher matchercap = patterncap.matcher(portAbb);

						        if(matchercap.matches()) {
					            bean.setPortabb(portAbb);
						        } else {
						        	codeind = matchStart - 12;
									int codeport = codeind - 7;

									portAbb = textcheck.substring(codeport, codeind);

							        matchercap = patterncap.matcher(portAbb);
							        
						        if(matchercap.matches()) {
					            bean.setPortabb(portAbb);
						        } else {
						        	codeind = matchStart - 13;
									codeport = codeind - 7;

									portAbb = textcheck.substring(codeport, codeind);

							        matchercap = patterncap.matcher(portAbb);
						        if(matchercap.matches()) {
					            bean.setPortabb(portAbb);
						        } else {
						        	
									codeind = matchStart - 15;
									codeport = codeind - 7;

									portAbb = textcheck.substring(codeport, codeind);

							        matchercap = patterncap.matcher(portAbb);
							        
							        if(matchercap.matches()) {
						            bean.setPortabb(portAbb);
									System.out.println("Non-number segment else : " + portAbb);
							        } else {
							        	
										codeind = matchStart - 15;
										codeport = codeind - 8;
										
										portAbb = textcheck.substring(codeport, codeind);

								        matchercap = patterncap.matcher(portAbb);
								        
								        if(matchercap.matches()) {
							            bean.setPortabb(portAbb);
										System.out.println("Non-number segment else2 : " + portAbb);
								        } else {
								        	
											codeind = matchStart - 16;
											codeport = codeind - 7;

											portAbb = textcheck.substring(codeport, codeind);
											
											 matchercap = patterncap.matcher(portAbb);
										        
										        if(matchercap.matches()) {
									            bean.setPortabb(portAbb);
												System.out.println("Non-number segment else3 : " + portAbb);
										        } else {
										        	
													codeind = matchStart - 17;
													codeport = codeind - 7;
													
													portAbb = textcheck.substring(codeport, codeind);
													
											System.out.println("Non-number segment else4 : " + portAbb);
											bean.setPortabb(portAbb);

										        }
								        }
							        }

						        }

					        }

					        }
					            
					         //   System.out.println("Number segment: " + port);
//					            bean.setPort("-");
					            
								String decimalString = decimalMatcher.group();
								System.out.println("Decimal String: " + decimalString);
								bean.setRates(Double.parseDouble(decimalString));
							}
					           

						bean.setDate(datetext);
						bean.setPageno(j);
						headerDataList.add(bean);

					}
				} else if(j == 5) {
					
					textFromPage5 = PdfTextExtractor.getTextFromPage(reader, j);
					System.out.println(textFromPage5);
					System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");
			      			        
			        Pattern pattern = Pattern.compile("([A-Z]{3,6}\\d{2})\\s+(\\d{3,4}\\.\\d{3})");

			        Matcher matcher = pattern.matcher(textFromPage5);

			        while (matcher.find()) {
			            String portAbb = matcher.group(1);
			            String rateStr = matcher.group(2);

			            BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
			            bean.setPortabb(portAbb);
			            bean.setRates(Double.parseDouble(rateStr));
			            bean.setDate(datetext);
			            bean.setPageno(j);

			            headerDataList.add(bean);

			            System.out.println("Port: " + portAbb + " | Rate: " + rateStr);
			        }
					
				} else if(j == 6) {
					
					textFromPage6 = PdfTextExtractor.getTextFromPage(reader, j);
					System.out.println(textFromPage6);
					System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");
					
			        String regex =  "\\b(\\S+\\s+\\S+)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b";//"(?<=NANA\\s)|((?:\\S+\\s*)+\\s*-?\\d+\\.\\d+\\s*\\+?-?\\d+\\.\\d+\\s*)";

			        Pattern pattern = Pattern.compile(regex);
			        Matcher matcher = pattern.matcher(textFromPage6);

			        while (matcher.find()) {
			            String segment = matcher.group().trim();
			            System.out.println(segment);
			            stringsplit6.add(segment);
			        }
					
					
					for (int i=0;i<stringsplit6.size();i++) {
						
						BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
					
							System.out.println("\n Matches");
							System.out.println(stringsplit6.get(i).trim());
												
							// Extract the string containing numbers with 3 decimal
							// points
							Pattern decimalPattern = Pattern.compile("\\b\\d{1,4}\\.\\d{3}\\b");
							Matcher decimalMatcher = decimalPattern.matcher(stringsplit6.get(i).trim().replaceAll("–","-"));
							if(decimalMatcher.find()) {
								String textcheck = stringsplit6.get(i).replaceAll("–","-");
								int matchStart = decimalMatcher.start();
					            
					            int codeind = matchStart - 9;

					            String portAbb = textcheck.substring(codeind, matchStart-2);
					           // String port = stringsplit3.get(i).substring(0, codeport);

					            System.out.println("Non-number segment: " + portAbb);

								Pattern patterncap = Pattern.compile("[A-Z]+\\d+$");
						        Matcher matchercap = patterncap.matcher(portAbb);

						        if(matchercap.matches()) {
					            bean.setPortabb(portAbb);
						        } else {
						        	codeind = matchStart - 12;
									int codeport = codeind - 7;

									portAbb = textcheck.substring(codeport, codeind);

							        matchercap = patterncap.matcher(portAbb);

						        if(matchercap.matches()) {
					            bean.setPortabb(portAbb);
						        } else {
						        	codeind = matchStart - 13;
									codeport = codeind - 7;

									portAbb = textcheck.substring(codeport, codeind);

							        matchercap = patterncap.matcher(portAbb);
						        
						        if(matchercap.matches()) {
					            bean.setPortabb(portAbb);
						        } else {
						        	
									codeind = matchStart - 15;
									codeport = codeind - 7;

									portAbb = textcheck.substring(codeport, codeind);

							        matchercap = patterncap.matcher(portAbb);
							        
							        if(matchercap.matches()) {
						            bean.setPortabb(portAbb);
									System.out.println("Non-number segment else : " + portAbb);
							        } else {
							        	
										codeind = matchStart - 15;
										codeport = codeind - 8;
										
										portAbb = textcheck.substring(codeport, codeind);

								        matchercap = patterncap.matcher(portAbb);
								        
								        if(matchercap.matches()) {
							            bean.setPortabb(portAbb);
										System.out.println("Non-number segment else2 : " + portAbb);
								        } else {
								        	
											codeind = matchStart - 16;
											codeport = codeind - 7;

											portAbb = textcheck.substring(codeport, codeind);
											
											 matchercap = patterncap.matcher(portAbb);
										        
										        if(matchercap.matches()) {
									            bean.setPortabb(portAbb);
												System.out.println("Non-number segment else3 : " + portAbb);
										        } else {
										        	
													codeind = matchStart - 17;
													codeport = codeind - 7;
													
													portAbb = textcheck.substring(codeport, codeind);
													
											System.out.println("Non-number segment else4 : " + portAbb);
											bean.setPortabb(portAbb);

										        }
								        }
							        }

						        }
							}
							}
					         //   System.out.println("Number segment: " + port);
//					            bean.setPort("-");
					            
								String decimalString = decimalMatcher.group();
								System.out.println("Decimal String: " + decimalString);
								bean.setRates(Double.parseDouble(decimalString));
							}
					           

						bean.setDate(datetext);
						bean.setPageno(j);
						headerDataList.add(bean);

					}
				}
			}
			reader.close();
			
			textFromPage = textFromPage +" /nextpage/ "+ textFromPage2 +" /nextpage/ "+ textFromPage3 +" /nextpage/ "+ textFromPage4 +" /nextpage/ "+ textFromPage5 +" /nextpage/ "+ textFromPage6;

			successbean = BunkerPlattsDAO.InsertPdfRate(headerDataList,textFromPage,"uploadScreen");
		}
		catch(Exception e) {  

			e.printStackTrace();
		}

		return successbean;
	}
	

	@Override
	public BunkerPlattsResultBean reuploadpdffile(MultipartFile file) {
		// TODO Auto-generated method stub
		BunkerPlattsResultBean successbean = new BunkerPlattsResultBean();
		List<BunkerPlattesFileUploadBean> headerDataList = new ArrayList<>();
		List<String> stringsplit = new ArrayList<>();
		List<String> stringsplit2 = new ArrayList<>();
		List<String> stringsplit3 = new ArrayList<>();
		List<String> stringsplit4 = new ArrayList<>();
		List<String> stringsplit5 = new ArrayList<>();
		List<String> stringsplit6 = new ArrayList<>();
		String datetext =  "";
		String oldPortAbb = "";

		PdfReader reader;
		try {           
			reader = new PdfReader(file.getInputStream());
			int n = reader.getNumberOfPages();
			String textFromPage = "";
			String textFromPage2 = "";
			String textFromPage3 = "";
			String textFromPage4 = "";
			String textFromPage5 = "";
			String textFromPage6 = "";
			ArrayList<String> mainlist = new ArrayList<>();
			for (int j = 1; j <= n;j++) {
				
				if(j == 1) {
				textFromPage = PdfTextExtractor.getTextFromPage(reader, j);
				System.out.println(textFromPage);
				System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");
				
				String patterndate = "\\w+\\s+\\d{1,2},\\s+\\d{4}";

		        Pattern compiledPattern = Pattern.compile(patterndate);
		        Matcher matcherdate = compiledPattern.matcher(textFromPage);
		        
		        if(matcherdate.find()) {
					datetext = matcherdate.group().trim();
					DateFormat destDf = new SimpleDateFormat("MMMMM d, yyyy");
					Date date = destDf.parse(datetext);
					DateFormat srcDf = new SimpleDateFormat("dd/MM/yyyy");
					datetext = srcDf.format(date);
					}
				
		        String regex =  "\\b(\\S+\\s+\\S+)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b";//"(?<=NANA\\s)|((?:\\S+\\s*)+\\s*-?\\d+\\.\\d+\\s*\\+?-?\\d+\\.\\d+\\s*)";

		        Pattern pattern = Pattern.compile(regex);
		        Matcher matcher = pattern.matcher(textFromPage);

		        while (matcher.find()) {
		            String segment = matcher.group().trim();
		            System.out.println(segment);
		            stringsplit.add(segment);
		        }
				
				
				for (int i=0;i<stringsplit.size();i++) {
					
					BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
				
						System.out.println("\n Matches");
						System.out.println(stringsplit.get(i).trim());
						
						// Extract the string containing numbers with 3 decimal
						// points
						Pattern decimalPattern = Pattern.compile("\\b\\d{1,3}\\.\\d{3}\\b");
						Matcher decimalMatcher = decimalPattern.matcher(stringsplit.get(i).trim());
						if(decimalMatcher.find()) {
							System.out.println(decimalMatcher.toString());
							int matchStart = decimalMatcher.start();
				            
							int codeind = 0;
							int codeport = 0;
							int matchStartMinus = 0;
							if (matchStart > 0) {
					            codeind = matchStart - 8;
					            if (codeind != 0) {
					            	codeport = codeind - 1;
					            }
					            matchStartMinus = matchStart-1;
							}

				            String portAbb = stringsplit.get(i).substring(codeind, matchStartMinus);
				            try {
				            String port = stringsplit.get(i).substring(0, codeport);
				            } catch (StringIndexOutOfBoundsException e) {
				            	e.printStackTrace();
					            String port = stringsplit.get(i).substring(0, codeport);
				            }

				            System.out.println("Non-number segment: " + portAbb);
				            if(oldPortAbb.equalsIgnoreCase("AMFMN00")) {
				            	break;
				            }else {
				            bean.setPortabb(portAbb);
				            oldPortAbb = bean.getPortabb();
				            }
//				            System.out.println("Number segment: " + port);
//				            bean.setPort(port);
				            
							String decimalString = decimalMatcher.group();
							System.out.println("Decimal String: " + decimalString);
							bean.setRates(Double.parseDouble(decimalString));
						}

					bean.setDate(datetext);
					bean.setPageno(j);
					headerDataList.add(bean);

				}
			} else
				if(j == 2) {
				
				textFromPage2 = PdfTextExtractor.getTextFromPage(reader, j);
				System.out.println(textFromPage2);
				System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");

  
			    Pattern decimalPattern = Pattern.compile("\\b\\d{1,4}\\.\\d{2}\\b|\\b\\d{1,4}\\.\\d{3}\\b");
				Matcher decimalMatcher = decimalPattern.matcher(textFromPage2);
				
			        while (decimalMatcher.find()) {
			        	BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
			        	int startcount = decimalMatcher.end();
			        	int endcount = decimalMatcher.start()-1;
			        	
			        	if(textFromPage2.substring(startcount).startsWith("–") || textFromPage2.substring(endcount).startsWith("–") || textFromPage2.substring(startcount).startsWith("-") || textFromPage2.substring(endcount).startsWith("-") || textFromPage2.substring(endcount).startsWith("+") || textFromPage2.substring(decimalMatcher.start()).startsWith("0")) {
			        		
			        	}else {
			        		System.out.println("\n"+decimalMatcher.toString());
			        		String fuelName = textFromPage2.substring(decimalMatcher.start()-8,decimalMatcher.start()-1);

				        	 String rateValue = decimalMatcher.group();
				        	 
			        		Pattern patterncap = Pattern.compile("[A-Z]+\\d+$");
					        Matcher matchercap = patterncap.matcher(fuelName);
					        
					        if(matchercap.matches()) {
					        	 System.out.println("Fuel Name: " + fuelName);
						            System.out.println("Rate Value1: " + rateValue);
						            bean.setPortabb(fuelName);
						            bean.setRates(Double.parseDouble(rateValue));
					        }else {
					            fuelName = textFromPage2.substring(decimalMatcher.start()-22,decimalMatcher.start()-15);
					            
					            matchercap = patterncap.matcher(fuelName);
					            
					            if(matchercap.matches()) {
						        	 System.out.println("Fuel Name: " + fuelName);
							            System.out.println("Rate Value22: " + rateValue);
							            bean.setPortabb(fuelName);
							            bean.setRates(Double.parseDouble(rateValue));
						        }else {
						            fuelName = textFromPage2.substring(decimalMatcher.start()-9,decimalMatcher.start()-2);
						            
						            matchercap = patterncap.matcher(fuelName);
						            
						            if(matchercap.matches()) {
							        	 System.out.println("Fuel Name: " + fuelName);
								            System.out.println("Rate Value333: " + rateValue);
						             bean.setPortabb(fuelName);
						             bean.setRates(Double.parseDouble(rateValue));
							        }else {
							            fuelName = textFromPage2.substring(decimalMatcher.start()-24,decimalMatcher.start()-17);
							            
							            matchercap = patterncap.matcher(fuelName);
							            
							            if(matchercap.matches()) {
							            bean.setPortabb(fuelName);
							            bean.setRates(Double.parseDouble(rateValue));
							            System.out.println("Fuel Name: " + fuelName);
							            System.out.println("Rate Value4444: " + rateValue);
							            } else {
								            fuelName = textFromPage2.substring(decimalMatcher.start()-23,decimalMatcher.start()-17);
								            
								            matchercap = patterncap.matcher(fuelName);
								            
								            if(matchercap.matches()) {
								            bean.setPortabb(fuelName);
								            bean.setRates(Double.parseDouble(rateValue));
								            System.out.println("Fuel Name: " + fuelName);
								            System.out.println("Rate Value55555: " + rateValue);
								            } 
								        }
							        }
						        }
					        }
			        	}
			        	if(bean.getPortabb() != null && bean.getPortabb() != "" && !bean.getPortabb().isEmpty()) {
							bean.setDate(datetext);
							bean.setPageno(j);
							headerDataList.add(bean);
			        	}
			            System.out.println("----------------------");
			        }
			        
			} else if(j == 3) {
				
				textFromPage3 = PdfTextExtractor.getTextFromPage(reader, j);
				System.out.println(textFromPage3);
				System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");
				
		        //String regex =  "\\b(\\S+\\s+\\S+)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b";//"(?<=NANA\\s)|((?:\\S+\\s*)+\\s*-?\\d+\\.\\d+\\s*\\+?-?\\d+\\.\\d+\\s*)";
		        String regex = "\\b(\\S+(?:\\s+\\S+)?)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b"; //to allow single white space
		        
		        Pattern pattern = Pattern.compile(regex);
		        Matcher matcher = pattern.matcher(textFromPage3);

		        while (matcher.find()) {
		            String segment = matcher.group().trim();
		            System.out.println(segment);
		            stringsplit3.add(segment);
		        }
				
				
				for (int i=0;i<stringsplit3.size();i++) {
					
					BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
				
						System.out.println("\n Matches");
						System.out.println(stringsplit3.get(i).trim());
											
						// Extract the string containing numbers with 3 decimal
						// points
						Pattern decimalPattern = Pattern.compile("\\b\\d{1,4}\\.\\d{3}\\b");
						Matcher decimalMatcher = decimalPattern.matcher(stringsplit3.get(i).trim().replaceAll("–","-"));
						if(decimalMatcher.find()) {
							String textcheck = stringsplit3.get(i).replaceAll("–","-");
							int matchStart = decimalMatcher.start();
				            
				            int codeind = matchStart - 9;

				            String portAbb = textcheck.substring(codeind, matchStart-2);
				           // String port = stringsplit3.get(i).substring(0, codeport);

				            System.out.println("Non-number segment: " + portAbb);

							Pattern patterncap = Pattern.compile("[A-Z]+\\d+$");
					        Matcher matchercap = patterncap.matcher(portAbb);
					        
					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	
								codeind = matchStart - 15;
								int codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
						        
						        if(matchercap.matches()) {
					            bean.setPortabb(portAbb);
								System.out.println("Non-number segment else : " + portAbb);
						        } else {
						        	
									codeind = matchStart - 15;
									codeport = codeind - 8;
									
									portAbb = textcheck.substring(codeport, codeind);

							        matchercap = patterncap.matcher(portAbb);
							        
							        if(matchercap.matches()) {
						            bean.setPortabb(portAbb);
									System.out.println("Non-number segment else2 : " + portAbb);
							        } else {
							        	
										codeind = matchStart - 16;
										codeport = codeind - 7;

										portAbb = textcheck.substring(codeport, codeind);
										
										 matchercap = patterncap.matcher(portAbb);
									        
									        if(matchercap.matches()) {
								            bean.setPortabb(portAbb);
											System.out.println("Non-number segment else3 : " + portAbb);
									        } else {
									        	
												codeind = matchStart - 17;
												codeport = codeind - 7;
												
												portAbb = textcheck.substring(codeport, codeind);
												
										System.out.println("Non-number segment else4 : " + portAbb);
										bean.setPortabb(portAbb);

									        }
							        }
						        }

					        }
				            
				         //   System.out.println("Number segment: " + port);
//				            bean.setPort("-");
				            
							String decimalString = decimalMatcher.group();
							System.out.println("Decimal String: " + decimalString);
							bean.setRates(Double.parseDouble(decimalString));
						}
				           

					bean.setDate(datetext);
					bean.setPageno(j);
					headerDataList.add(bean);

				}
			} else if(j == 4) {
				
				textFromPage4 = PdfTextExtractor.getTextFromPage(reader, j);
				System.out.println(textFromPage4);
				System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");
				
		        String regex =  "\\b(\\S+\\s+\\S+)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b";//"(?<=NANA\\s)|((?:\\S+\\s*)+\\s*-?\\d+\\.\\d+\\s*\\+?-?\\d+\\.\\d+\\s*)";

		        Pattern pattern = Pattern.compile(regex);
		        Matcher matcher = pattern.matcher(textFromPage4);

		        while (matcher.find()) {
		            String segment = matcher.group().trim();
		            System.out.println(segment);
		            stringsplit4.add(segment);
		        }
				
				
				for (int i=0;i<stringsplit4.size();i++) {
					
					BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
				
						System.out.println("\n Matches");
						System.out.println(stringsplit4.get(i).trim());
											
						// Extract the string containing numbers with 3 decimal
						// points
						Pattern decimalPattern = Pattern.compile("\\b\\d{1,4}\\.\\d{3}\\b");
						Matcher decimalMatcher = decimalPattern.matcher(stringsplit4.get(i).trim().replaceAll("–","-"));
						if(decimalMatcher.find()) {
							String textcheck = stringsplit4.get(i).replaceAll("–","-");
							int matchStart = decimalMatcher.start();
				            
				            int codeind = matchStart - 9;

				            String portAbb = textcheck.substring(codeind, matchStart-2);
				           // String port = stringsplit3.get(i).substring(0, codeport);

				            System.out.println("Non-number segment: " + portAbb);

							Pattern patterncap = Pattern.compile("[A-Z]+\\d+$");
					        Matcher matchercap = patterncap.matcher(portAbb);

					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	codeind = matchStart - 12;
								int codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
						        
					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	codeind = matchStart - 13;
								codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	
								codeind = matchStart - 15;
								codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
						        
						        if(matchercap.matches()) {
					            bean.setPortabb(portAbb);
								System.out.println("Non-number segment else : " + portAbb);
						        } else {
						        	
									codeind = matchStart - 15;
									codeport = codeind - 8;
									
									portAbb = textcheck.substring(codeport, codeind);

							        matchercap = patterncap.matcher(portAbb);
							        
							        if(matchercap.matches()) {
						            bean.setPortabb(portAbb);
									System.out.println("Non-number segment else2 : " + portAbb);
							        } else {
							        	
										codeind = matchStart - 16;
										codeport = codeind - 7;

										portAbb = textcheck.substring(codeport, codeind);
										
										 matchercap = patterncap.matcher(portAbb);
									        
									        if(matchercap.matches()) {
								            bean.setPortabb(portAbb);
											System.out.println("Non-number segment else3 : " + portAbb);
									        } else {
									        	
												codeind = matchStart - 17;
												codeport = codeind - 7;
												
												portAbb = textcheck.substring(codeport, codeind);
												
										System.out.println("Non-number segment else4 : " + portAbb);
										bean.setPortabb(portAbb);

									        }
							        }
						        }

					        }

				        }

				        }
				            
				         //   System.out.println("Number segment: " + port);
//				            bean.setPort("-");
				            
							String decimalString = decimalMatcher.group();
							System.out.println("Decimal String: " + decimalString);
							bean.setRates(Double.parseDouble(decimalString));
						}
				           

					bean.setDate(datetext);
					bean.setPageno(j);
					headerDataList.add(bean);

				}
			} else if(j == 5) {
				
				textFromPage5 = PdfTextExtractor.getTextFromPage(reader, j);
				System.out.println(textFromPage5);
				System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");
				
		        String regex =  "\\b(\\S+\\s+\\S+)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b";//"(?<=NANA\\s)|((?:\\S+\\s*)+\\s*-?\\d+\\.\\d+\\s*\\+?-?\\d+\\.\\d+\\s*)";

		        Pattern pattern = Pattern.compile(regex);
		        Matcher matcher = pattern.matcher(textFromPage5);

		        while (matcher.find()) {
		            String segment = matcher.group().trim();
		            System.out.println(segment);
		            stringsplit5.add(segment);
		        }
				
				
				for (int i=0;i<stringsplit5.size();i++) {
					
					BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
				
						System.out.println("\n Matches");
						System.out.println(stringsplit5.get(i).trim());
											
						// Extract the string containing numbers with 3 decimal
						// points
						Pattern decimalPattern = Pattern.compile("\\b\\d{1,4}\\.\\d{3}\\b");
						Matcher decimalMatcher = decimalPattern.matcher(stringsplit5.get(i).trim().replaceAll("–","-"));
						if(decimalMatcher.find()) {
							String textcheck = stringsplit5.get(i).replaceAll("–","-");
							int matchStart = decimalMatcher.start();
				            
				            int codeind = matchStart - 9;

				            String portAbb = textcheck.substring(codeind, matchStart-2);
				           // String port = stringsplit3.get(i).substring(0, codeport);

				            System.out.println("Non-number segment: " + portAbb);

							Pattern patterncap = Pattern.compile("[A-Z]+\\d+$");
					        Matcher matchercap = patterncap.matcher(portAbb);

					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	codeind = matchStart - 12;
								int codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);

					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	codeind = matchStart - 13;
								codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
					        
					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	
								codeind = matchStart - 15;
								codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
						        
						        if(matchercap.matches()) {
					            bean.setPortabb(portAbb);
								System.out.println("Non-number segment else : " + portAbb);
						        } else {
						        	
									codeind = matchStart - 15;
									codeport = codeind - 8;
									
									portAbb = textcheck.substring(codeport, codeind);

							        matchercap = patterncap.matcher(portAbb);
							        
							        if(matchercap.matches()) {
						            bean.setPortabb(portAbb);
									System.out.println("Non-number segment else2 : " + portAbb);
							        } else {
							        	
										codeind = matchStart - 16;
										codeport = codeind - 7;

										portAbb = textcheck.substring(codeport, codeind);
										
										 matchercap = patterncap.matcher(portAbb);
									        
									        if(matchercap.matches()) {
								            bean.setPortabb(portAbb);
											System.out.println("Non-number segment else3 : " + portAbb);
									        } else {
									        	
												codeind = matchStart - 17;
												codeport = codeind - 7;
												
												portAbb = textcheck.substring(codeport, codeind);
												
										System.out.println("Non-number segment else4 : " + portAbb);
										bean.setPortabb(portAbb);

									        }
							        }
						        }

					        }
						}
						}
				         //   System.out.println("Number segment: " + port);
//				            bean.setPort("-");
				            
							String decimalString = decimalMatcher.group();
							System.out.println("Decimal String: " + decimalString);
							bean.setRates(Double.parseDouble(decimalString));
						}
				           

					bean.setDate(datetext);
					bean.setPageno(j);
					headerDataList.add(bean);

				}
			} else if(j == 6) {
				
				textFromPage6 = PdfTextExtractor.getTextFromPage(reader, j);
				System.out.println(textFromPage6);
				System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");
				
		        String regex =  "\\b(\\S+\\s+\\S+)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b";//"(?<=NANA\\s)|((?:\\S+\\s*)+\\s*-?\\d+\\.\\d+\\s*\\+?-?\\d+\\.\\d+\\s*)";

		        Pattern pattern = Pattern.compile(regex);
		        Matcher matcher = pattern.matcher(textFromPage6);

		        while (matcher.find()) {
		            String segment = matcher.group().trim();
		            System.out.println(segment);
		            stringsplit6.add(segment);
		        }
				
				
				for (int i=0;i<stringsplit6.size();i++) {
					
					BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
				
						System.out.println("\n Matches");
						System.out.println(stringsplit6.get(i).trim());
											
						// Extract the string containing numbers with 3 decimal
						// points
						Pattern decimalPattern = Pattern.compile("\\b\\d{1,4}\\.\\d{3}\\b");
						Matcher decimalMatcher = decimalPattern.matcher(stringsplit6.get(i).trim().replaceAll("–","-"));
						if(decimalMatcher.find()) {
							String textcheck = stringsplit6.get(i).replaceAll("–","-");
							int matchStart = decimalMatcher.start();
				            
				            int codeind = matchStart - 9;

				            String portAbb = textcheck.substring(codeind, matchStart-2);
				           // String port = stringsplit3.get(i).substring(0, codeport);

				            System.out.println("Non-number segment: " + portAbb);

							Pattern patterncap = Pattern.compile("[A-Z]+\\d+$");
					        Matcher matchercap = patterncap.matcher(portAbb);

					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	codeind = matchStart - 12;
								int codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);

					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	codeind = matchStart - 13;
								codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
					        
					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	
								codeind = matchStart - 15;
								codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
						        
						        if(matchercap.matches()) {
					            bean.setPortabb(portAbb);
								System.out.println("Non-number segment else : " + portAbb);
						        } else {
						        	
									codeind = matchStart - 15;
									codeport = codeind - 8;
									
									portAbb = textcheck.substring(codeport, codeind);

							        matchercap = patterncap.matcher(portAbb);
							        
							        if(matchercap.matches()) {
						            bean.setPortabb(portAbb);
									System.out.println("Non-number segment else2 : " + portAbb);
							        } else {
							        	
										codeind = matchStart - 16;
										codeport = codeind - 7;

										portAbb = textcheck.substring(codeport, codeind);
										
										 matchercap = patterncap.matcher(portAbb);
									        
									        if(matchercap.matches()) {
								            bean.setPortabb(portAbb);
											System.out.println("Non-number segment else3 : " + portAbb);
									        } else {
									        	
												codeind = matchStart - 17;
												codeport = codeind - 7;
												
												portAbb = textcheck.substring(codeport, codeind);
												
										System.out.println("Non-number segment else4 : " + portAbb);
										bean.setPortabb(portAbb);

									        }
							        }
						        }

					        }
						}
						}
				         //   System.out.println("Number segment: " + port);
//				            bean.setPort("-");
				            
							String decimalString = decimalMatcher.group();
							System.out.println("Decimal String: " + decimalString);
							bean.setRates(Double.parseDouble(decimalString));
						}
				           

					bean.setDate(datetext);
					bean.setPageno(j);
					headerDataList.add(bean);

				}
			}
			}
			reader.close();
			
			textFromPage = textFromPage +" /nextpage/ "+ textFromPage2 +" /nextpage/ "+ textFromPage3;

			successbean = BunkerPlattsDAO.reInsertPdfRate(headerDataList,textFromPage,"uploadScreen");
		}
		catch(Exception e) {  

			e.printStackTrace();
		}

		return successbean;
	}

	@Override
	public void uploadMailPdfFile(String attachmentFilePath, String name) {
		// TODO Auto-generated method stub
		BunkerPlattsResultBean successbean = new BunkerPlattsResultBean();
		List<BunkerPlattesFileUploadBean> headerDataList = new ArrayList<>();
		List<String> stringsplit = new ArrayList<>();
		List<String> stringsplit2 = new ArrayList<>();
		List<String> stringsplit3 = new ArrayList<>();
		List<String> stringsplit4 = new ArrayList<>();
		List<String> stringsplit5 = new ArrayList<>();
		List<String> stringsplit6 = new ArrayList<>();
		String datetext =  "";
		String oldPortAbb = "";

		PdfReader reader;
		try {           
			String filePath = attachmentFilePath+"/"+name;
			reader = new PdfReader(filePath);
			int n = reader.getNumberOfPages();
			String textFromPage = "";
			String textFromPage2 = "";
			String textFromPage3 = "";
			String textFromPage4 = "";
			String textFromPage5 = "";
			String textFromPage6 = "";
			ArrayList<String> mainlist = new ArrayList<>();
			for (int j = 1; j <= n;j++) {
				
				if(j == 1) {
				textFromPage = PdfTextExtractor.getTextFromPage(reader, j);
				System.out.println(textFromPage);
				System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");
				
				String patterndate = "\\w+\\s+\\d{1,2},\\s+\\d{4}";

		        Pattern compiledPattern = Pattern.compile(patterndate);
		        Matcher matcherdate = compiledPattern.matcher(textFromPage);
		        
		        if(matcherdate.find()) {
					datetext = matcherdate.group().trim();
					DateFormat destDf = new SimpleDateFormat("MMMMM d, yyyy");
					Date date = destDf.parse(datetext);
					DateFormat srcDf = new SimpleDateFormat("dd/MM/yyyy");
					datetext = srcDf.format(date);
					}
				
		        String regex =  "\\b(\\S+\\s+\\S+)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b";//"(?<=NANA\\s)|((?:\\S+\\s*)+\\s*-?\\d+\\.\\d+\\s*\\+?-?\\d+\\.\\d+\\s*)";

		        Pattern pattern = Pattern.compile(regex);
		        Matcher matcher = pattern.matcher(textFromPage);

		        while (matcher.find()) {
		            String segment = matcher.group().trim();
		            System.out.println(segment);
		            stringsplit.add(segment);
		        }
				
				
				for (int i=0;i<stringsplit.size();i++) {
					
					BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
				
						System.out.println("\n Matches");
						System.out.println(stringsplit.get(i).trim());
						
						// Extract the string containing numbers with 3 decimal
						// points
						Pattern decimalPattern = Pattern.compile("\\b\\d{1,3}\\.\\d{3}\\b");
						Matcher decimalMatcher = decimalPattern.matcher(stringsplit.get(i).trim());
						if(decimalMatcher.find()) {
							System.out.println(decimalMatcher.toString());
							int matchStart = decimalMatcher.start();
				            
							int codeind = 0;
							int codeport = 0;
							int matchStartMinus = 0;
							if (matchStart > 0) {
					            codeind = matchStart - 8;
					            if (codeind != 0) {
					            	codeport = codeind - 1;
					            }
					            matchStartMinus = matchStart-1;
							}

				            String portAbb = stringsplit.get(i).substring(codeind, matchStartMinus);
				            try {
				            String port = stringsplit.get(i).substring(0, codeport);
				            } catch (StringIndexOutOfBoundsException e) {
				            	e.printStackTrace();
					            String port = stringsplit.get(i).substring(0, codeport);
				            }

				            System.out.println("Non-number segment: " + portAbb);
				            if(oldPortAbb.equalsIgnoreCase("AMFMN00")) {
				            	break;
				            }else {
				            bean.setPortabb(portAbb);
				            oldPortAbb = bean.getPortabb();
				            }
//				            System.out.println("Number segment: " + port);
//				            bean.setPort(port);
				            
							String decimalString = decimalMatcher.group();
							System.out.println("Decimal String: " + decimalString);
							bean.setRates(Double.parseDouble(decimalString));
						}

					bean.setDate(datetext);
					bean.setPageno(j);
					headerDataList.add(bean);

				}
			} else
				if(j == 2) {
				
				textFromPage2 = PdfTextExtractor.getTextFromPage(reader, j);
				System.out.println(textFromPage2);
				System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");

  
			    Pattern decimalPattern = Pattern.compile("\\b\\d{1,4}\\.\\d{2}\\b|\\b\\d{1,4}\\.\\d{3}\\b");
				Matcher decimalMatcher = decimalPattern.matcher(textFromPage2);
				
			        while (decimalMatcher.find()) {
			        	BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
			        	int startcount = decimalMatcher.end();
			        	int endcount = decimalMatcher.start()-1;
			        	
			        	if(textFromPage2.substring(startcount).startsWith("–") || textFromPage2.substring(endcount).startsWith("–") || textFromPage2.substring(startcount).startsWith("-") || textFromPage2.substring(endcount).startsWith("-") || textFromPage2.substring(endcount).startsWith("+") || textFromPage2.substring(decimalMatcher.start()).startsWith("0")) {
			        		
			        	}else {
			        		System.out.println("\n"+decimalMatcher.toString());
			        		String fuelName = textFromPage2.substring(decimalMatcher.start()-8,decimalMatcher.start()-1);

				        	 String rateValue = decimalMatcher.group();
				        	 
			        		Pattern patterncap = Pattern.compile("[A-Z]+\\d+$");
					        Matcher matchercap = patterncap.matcher(fuelName);
					        
					        if(matchercap.matches()) {
					        	 System.out.println("Fuel Name: " + fuelName);
						            System.out.println("Rate Value1: " + rateValue);
						            bean.setPortabb(fuelName);
						            bean.setRates(Double.parseDouble(rateValue));
					        }else {
					            fuelName = textFromPage2.substring(decimalMatcher.start()-22,decimalMatcher.start()-15);
					            
					            matchercap = patterncap.matcher(fuelName);
					            
					            if(matchercap.matches()) {
						        	 System.out.println("Fuel Name: " + fuelName);
							            System.out.println("Rate Value22: " + rateValue);
							            bean.setPortabb(fuelName);
							            bean.setRates(Double.parseDouble(rateValue));
						        }else {
						            fuelName = textFromPage2.substring(decimalMatcher.start()-9,decimalMatcher.start()-2);
						            
						            matchercap = patterncap.matcher(fuelName);
						            
						            if(matchercap.matches()) {
							        	 System.out.println("Fuel Name: " + fuelName);
								            System.out.println("Rate Value333: " + rateValue);
						             bean.setPortabb(fuelName);
						             bean.setRates(Double.parseDouble(rateValue));
							        }else {
							            fuelName = textFromPage2.substring(decimalMatcher.start()-24,decimalMatcher.start()-17);
							            
							            matchercap = patterncap.matcher(fuelName);
							            
							            if(matchercap.matches()) {
							            bean.setPortabb(fuelName);
							            bean.setRates(Double.parseDouble(rateValue));
							            System.out.println("Fuel Name: " + fuelName);
							            System.out.println("Rate Value4444: " + rateValue);
							            } else {
								            fuelName = textFromPage2.substring(decimalMatcher.start()-23,decimalMatcher.start()-17);
								            
								            matchercap = patterncap.matcher(fuelName);
								            
								            if(matchercap.matches()) {
								            bean.setPortabb(fuelName);
								            bean.setRates(Double.parseDouble(rateValue));
								            System.out.println("Fuel Name: " + fuelName);
								            System.out.println("Rate Value55555: " + rateValue);
								            } 
								        }
							        }
						        }
					        }
			        	}
			        	if(bean.getPortabb() != null && bean.getPortabb() != "" && !bean.getPortabb().isEmpty()) {
							bean.setDate(datetext);
							bean.setPageno(j);
							headerDataList.add(bean);
			        	}
			            System.out.println("----------------------");
			        }
			        
			} else if(j == 3) {
				
				textFromPage3 = PdfTextExtractor.getTextFromPage(reader, j);
				System.out.println(textFromPage3);
				System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");
				
		        //String regex =  "\\b(\\S+\\s+\\S+)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b";//"(?<=NANA\\s)|((?:\\S+\\s*)+\\s*-?\\d+\\.\\d+\\s*\\+?-?\\d+\\.\\d+\\s*)";
		        String regex = "\\b(\\S+(?:\\s+\\S+)?)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b"; //to allow single white space
		        
		        Pattern pattern = Pattern.compile(regex);
		        Matcher matcher = pattern.matcher(textFromPage3);

		        while (matcher.find()) {
		            String segment = matcher.group().trim();
		            System.out.println(segment);
		            stringsplit3.add(segment);
		        }
				
				
				for (int i=0;i<stringsplit3.size();i++) {
					
					BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
				
						System.out.println("\n Matches");
						System.out.println(stringsplit3.get(i).trim());
											
						// Extract the string containing numbers with 3 decimal
						// points
						Pattern decimalPattern = Pattern.compile("\\b\\d{1,4}\\.\\d{3}\\b");
						Matcher decimalMatcher = decimalPattern.matcher(stringsplit3.get(i).trim().replaceAll("–","-"));
						if(decimalMatcher.find()) {
							String textcheck = stringsplit3.get(i).replaceAll("–","-");
							int matchStart = decimalMatcher.start();
				            
				            int codeind = matchStart - 9;

				            String portAbb = textcheck.substring(codeind, matchStart-2);
				           // String port = stringsplit3.get(i).substring(0, codeport);

				            System.out.println("Non-number segment: " + portAbb);

							Pattern patterncap = Pattern.compile("[A-Z]+\\d+$");
					        Matcher matchercap = patterncap.matcher(portAbb);
					        
					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {

								codeind = matchStart - 15;
								int codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
						        
						        if(matchercap.matches()) {
					            bean.setPortabb(portAbb);
								System.out.println("Non-number segment else : " + portAbb);
						        } else {

									codeind = matchStart - 15;
									codeport = codeind - 8;
									
									portAbb = textcheck.substring(codeport, codeind);

							        matchercap = patterncap.matcher(portAbb);
							        
							        if(matchercap.matches()) {
						            bean.setPortabb(portAbb);
									System.out.println("Non-number segment else2 : " + portAbb);
							        } else {
							        	
										codeind = matchStart - 16;
										codeport = codeind - 7;

										portAbb = textcheck.substring(codeport, codeind);
										
										 matchercap = patterncap.matcher(portAbb);
									        
									        if(matchercap.matches()) {
								            bean.setPortabb(portAbb);
											System.out.println("Non-number segment else3 : " + portAbb);
									        } else {
									        	
												codeind = matchStart - 17;
												codeport = codeind - 7;
												
												portAbb = textcheck.substring(codeport, codeind);
												
										System.out.println("Non-number segment else4 : " + portAbb);
										bean.setPortabb(portAbb);

									        }
							        }
						        }

					        }
				            
				         //   System.out.println("Number segment: " + port);
//				            bean.setPort("-");
				            
							String decimalString = decimalMatcher.group();
							System.out.println("Decimal String: " + decimalString);
							bean.setRates(Double.parseDouble(decimalString));
						}
				           

					bean.setDate(datetext);
					bean.setPageno(j);
					headerDataList.add(bean);

				}
			} else if(j == 4) {
				
				textFromPage4 = PdfTextExtractor.getTextFromPage(reader, j);
				System.out.println(textFromPage4);
				System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");
				
		        String regex =  "\\b(\\S+\\s+\\S+)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b";//"(?<=NANA\\s)|((?:\\S+\\s*)+\\s*-?\\d+\\.\\d+\\s*\\+?-?\\d+\\.\\d+\\s*)";

		        Pattern pattern = Pattern.compile(regex);
		        Matcher matcher = pattern.matcher(textFromPage4);

		        while (matcher.find()) {
		            String segment = matcher.group().trim();
		            System.out.println(segment);
		            stringsplit4.add(segment);
		        }
				
				
				for (int i=0;i<stringsplit4.size();i++) {
					
					BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
				
						System.out.println("\n Matches");
						System.out.println(stringsplit4.get(i).trim());
											
						// Extract the string containing numbers with 3 decimal
						// points
						Pattern decimalPattern = Pattern.compile("\\b\\d{1,4}\\.\\d{3}\\b");
						Matcher decimalMatcher = decimalPattern.matcher(stringsplit4.get(i).trim().replaceAll("–","-"));
						if(decimalMatcher.find()) {
							String textcheck = stringsplit4.get(i).replaceAll("–","-");
							int matchStart = decimalMatcher.start();
				            
				            int codeind = matchStart - 9;

				            String portAbb = textcheck.substring(codeind, matchStart-2);
				           // String port = stringsplit3.get(i).substring(0, codeport);

				            System.out.println("Non-number segment: " + portAbb);

							Pattern patterncap = Pattern.compile("[A-Z]+\\d+$");
					        Matcher matchercap = patterncap.matcher(portAbb);

					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	codeind = matchStart - 12;
								int codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
						        
					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	codeind = matchStart - 13;
								codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	
								codeind = matchStart - 15;
								codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
						        
						        if(matchercap.matches()) {
					            bean.setPortabb(portAbb);
								System.out.println("Non-number segment else : " + portAbb);
						        } else {
						        	
									codeind = matchStart - 15;
									codeport = codeind - 8;
									
									portAbb = textcheck.substring(codeport, codeind);

							        matchercap = patterncap.matcher(portAbb);
							        
							        if(matchercap.matches()) {
						            bean.setPortabb(portAbb);
									System.out.println("Non-number segment else2 : " + portAbb);
							        } else {
							        	
										codeind = matchStart - 16;
										codeport = codeind - 7;

										portAbb = textcheck.substring(codeport, codeind);
										
										 matchercap = patterncap.matcher(portAbb);
									        
									        if(matchercap.matches()) {
								            bean.setPortabb(portAbb);
											System.out.println("Non-number segment else3 : " + portAbb);
									        } else {
									        	
												codeind = matchStart - 17;
												codeport = codeind - 7;
												
												portAbb = textcheck.substring(codeport, codeind);
												
										System.out.println("Non-number segment else4 : " + portAbb);
										bean.setPortabb(portAbb);

									        }
							        }
						        }

					        }

				        }

				        }
				            
				         //   System.out.println("Number segment: " + port);
//				            bean.setPort("-");
				            
							String decimalString = decimalMatcher.group();
							System.out.println("Decimal String: " + decimalString);
							bean.setRates(Double.parseDouble(decimalString));
						}
				           

					bean.setDate(datetext);
					bean.setPageno(j);
					headerDataList.add(bean);

				}
			} else if(j == 5) {
				
				textFromPage5 = PdfTextExtractor.getTextFromPage(reader, j);
				System.out.println(textFromPage5);
				System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");
				
		        String regex =  "\\b(\\S+\\s+\\S+)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b";//"(?<=NANA\\s)|((?:\\S+\\s*)+\\s*-?\\d+\\.\\d+\\s*\\+?-?\\d+\\.\\d+\\s*)";

		        Pattern pattern = Pattern.compile(regex);
		        Matcher matcher = pattern.matcher(textFromPage5);

		        while (matcher.find()) {
		            String segment = matcher.group().trim();
		            System.out.println(segment);
		            stringsplit5.add(segment);
		        }
				
				
				for (int i=0;i<stringsplit5.size();i++) {
					
					BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
				
						System.out.println("\n Matches");
						System.out.println(stringsplit5.get(i).trim());
											
						// Extract the string containing numbers with 3 decimal
						// points
						Pattern decimalPattern = Pattern.compile("\\b\\d{1,4}\\.\\d{3}\\b");
						Matcher decimalMatcher = decimalPattern.matcher(stringsplit5.get(i).trim().replaceAll("–","-"));
						if(decimalMatcher.find()) {
							String textcheck = stringsplit5.get(i).replaceAll("–","-");
							int matchStart = decimalMatcher.start();
				            
				            int codeind = matchStart - 9;

				            String portAbb = textcheck.substring(codeind, matchStart-2);
				           // String port = stringsplit3.get(i).substring(0, codeport);

				            System.out.println("Non-number segment: " + portAbb);

							Pattern patterncap = Pattern.compile("[A-Z]+\\d+$");
					        Matcher matchercap = patterncap.matcher(portAbb);

					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	codeind = matchStart - 12;
								int codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);

					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	codeind = matchStart - 13;
								codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
					        
					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	
								codeind = matchStart - 15;
								codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
						        
						        if(matchercap.matches()) {
					            bean.setPortabb(portAbb);
								System.out.println("Non-number segment else : " + portAbb);
						        } else {
						        	
									codeind = matchStart - 15;
									codeport = codeind - 8;
									
									portAbb = textcheck.substring(codeport, codeind);

							        matchercap = patterncap.matcher(portAbb);
							        
							        if(matchercap.matches()) {
						            bean.setPortabb(portAbb);
									System.out.println("Non-number segment else2 : " + portAbb);
							        } else {
							        	
										codeind = matchStart - 16;
										codeport = codeind - 7;

										portAbb = textcheck.substring(codeport, codeind);
										
										 matchercap = patterncap.matcher(portAbb);
									        
									        if(matchercap.matches()) {
								            bean.setPortabb(portAbb);
											System.out.println("Non-number segment else3 : " + portAbb);
									        } else {
									        	
												codeind = matchStart - 17;
												codeport = codeind - 7;
												
												portAbb = textcheck.substring(codeport, codeind);
												
										System.out.println("Non-number segment else4 : " + portAbb);
										bean.setPortabb(portAbb);

									        }
							        }
						        }

					        }
						}
						}
				         //   System.out.println("Number segment: " + port);
//				            bean.setPort("-");
				            
							String decimalString = decimalMatcher.group();
							System.out.println("Decimal String: " + decimalString);
							bean.setRates(Double.parseDouble(decimalString));
						}
				           

					bean.setDate(datetext);
					bean.setPageno(j);
					headerDataList.add(bean);

				}
			} else if(j == 6) {
				
				textFromPage6 = PdfTextExtractor.getTextFromPage(reader, j);
				System.out.println(textFromPage6);
				System.out.println("\n<<<<<<---------------------PAGE - "+ j +"----------------------------->>>>>>");
				
		        String regex =  "\\b(\\S+\\s+\\S+)\\s+([-+]?\\d+\\.\\d+)\\s+([-+]?\\d+\\.\\d+)\\b";//"(?<=NANA\\s)|((?:\\S+\\s*)+\\s*-?\\d+\\.\\d+\\s*\\+?-?\\d+\\.\\d+\\s*)";

		        Pattern pattern = Pattern.compile(regex);
		        Matcher matcher = pattern.matcher(textFromPage6);

		        while (matcher.find()) {
		            String segment = matcher.group().trim();
		            System.out.println(segment);
		            stringsplit6.add(segment);
		        }
				
				
				for (int i=0;i<stringsplit6.size();i++) {
					
					BunkerPlattesFileUploadBean bean = new BunkerPlattesFileUploadBean();
				
						System.out.println("\n Matches");
						System.out.println(stringsplit6.get(i).trim());
											
						// Extract the string containing numbers with 3 decimal
						// points
						Pattern decimalPattern = Pattern.compile("\\b\\d{1,4}\\.\\d{3}\\b");
						Matcher decimalMatcher = decimalPattern.matcher(stringsplit6.get(i).trim().replaceAll("–","-"));
						if(decimalMatcher.find()) {
							String textcheck = stringsplit6.get(i).replaceAll("–","-");
							int matchStart = decimalMatcher.start();
				            
				            int codeind = matchStart - 9;

				            String portAbb = textcheck.substring(codeind, matchStart-2);
				           // String port = stringsplit3.get(i).substring(0, codeport);

				            System.out.println("Non-number segment: " + portAbb);

							Pattern patterncap = Pattern.compile("[A-Z]+\\d+$");
					        Matcher matchercap = patterncap.matcher(portAbb);

					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	codeind = matchStart - 12;
								int codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);

					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	codeind = matchStart - 13;
								codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
					        
					        if(matchercap.matches()) {
				            bean.setPortabb(portAbb);
					        } else {
					        	
								codeind = matchStart - 15;
								codeport = codeind - 7;

								portAbb = textcheck.substring(codeport, codeind);

						        matchercap = patterncap.matcher(portAbb);
						        
						        if(matchercap.matches()) {
					            bean.setPortabb(portAbb);
								System.out.println("Non-number segment else : " + portAbb);
						        } else {
						        	
									codeind = matchStart - 15;
									codeport = codeind - 8;
									
									portAbb = textcheck.substring(codeport, codeind);

							        matchercap = patterncap.matcher(portAbb);
							        
							        if(matchercap.matches()) {
						            bean.setPortabb(portAbb);
									System.out.println("Non-number segment else2 : " + portAbb);
							        } else {
							        	
										codeind = matchStart - 16;
										codeport = codeind - 7;

										portAbb = textcheck.substring(codeport, codeind);
										
										 matchercap = patterncap.matcher(portAbb);
									        
									        if(matchercap.matches()) {
								            bean.setPortabb(portAbb);
											System.out.println("Non-number segment else3 : " + portAbb);
									        } else {
									        	
												codeind = matchStart - 17;
												codeport = codeind - 7;
												
												portAbb = textcheck.substring(codeport, codeind);
												
										System.out.println("Non-number segment else4 : " + portAbb);
										bean.setPortabb(portAbb);

									        }
							        }
						        }

					        }
						}
						}
				         //   System.out.println("Number segment: " + port);
//				            bean.setPort("-");
				            
							String decimalString = decimalMatcher.group();
							System.out.println("Decimal String: " + decimalString);
							bean.setRates(Double.parseDouble(decimalString));
						}
				           

					bean.setDate(datetext);
					bean.setPageno(j);
					headerDataList.add(bean);

				}
			}
			}
			reader.close();
			
			textFromPage = textFromPage +" /nextpage/ "+ textFromPage2 +" /nextpage/ "+ textFromPage3 +" /nextpage/ "+ textFromPage4 +" /nextpage/ "+ textFromPage5 +" /nextpage/ "+ textFromPage6;

			successbean = BunkerPlattsDAO.InsertPdfRate(headerDataList,textFromPage,"Scheduler");
		}
		catch(Exception e) {  

			e.printStackTrace();
		}
	}
		
	}
	
	
	

