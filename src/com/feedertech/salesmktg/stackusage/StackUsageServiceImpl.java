package com.feedertech.salesmktg.stackusage;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.apache.commons.beanutils.BeanUtils;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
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
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.transDischargeLoad.CAransDischargeLoadDtlBean;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeLoadBean;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeLoadDAO;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeLoadDtlBean;
import com.feedertech.operations.loading.transDischargeLoad.TransDischargeUploadAlertBean;
import com.feedertech.operations.loading.transSummary.TransSummaryBean;
import com.feedertech.operations.loading.transSummary.TransSummaryDAO;

import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

@Service
public class StackUsageServiceImpl implements StackUsageService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(StackCostServiceImpl.class);
	@Autowired
	StackUsageDAO objStackCostDAO;

	@Autowired
	TransSummaryDAO objTransSummaryDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	TransDischargeLoadDAO objTransDischargeLoadDAO;
	
	@Override
	public List<StackUsageBean> viewData(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return objStackCostDAO.viewData(limit, offset);
	}

	@Override
	public boolean save(StackUsageBean bean, String userId) throws Exception {
		// TODO Auto-generated method stub
		return objStackCostDAO.addStackUsage(bean, userId);
	}

	@Override
	public List<StackUsageBean> getcustomerList() {
		// TODO Auto-generated method stub
		return objStackCostDAO.getCustomerList();
	}

	@Override
	public StackUsageBean editStackUsage(String stackUsageId) {
		// TODO Auto-generated method stub
		return objStackCostDAO.editStackUsage(stackUsageId);
	}

	@Override
	public boolean update(StackUsageBean bean, String userId) {
		// TODO Auto-generated method stub
		return objStackCostDAO.updateStackUsage(bean, userId);
	}

	@Override
	public boolean delete(String stackUsageId) {
		// TODO Auto-generated method stub
		return objStackCostDAO.delete(stackUsageId);
	}

	@Override
	public List<StackUsageBean> getStackData(String stackusageId) throws Exception {
		return objStackCostDAO.getStackData(stackusageId);
	}
	
	
	

	@Override
	public List<StackUsageBean> getContainerDetailsdelete(String stackusageId) throws Exception {
		return objStackCostDAO.getContainerDetailsdelete(stackusageId);
	}
	
	@Override
	public List<StackUsageBean> getApprovalStackData(String stackusageId) throws Exception{
		return objStackCostDAO.getApprovalStackData(stackusageId);
	}
	@Override
	public void excellexport(StackUsageBean bean, String filepath) {
		String Formcode = "F3484";
		String Exporttype=".xls";
		String ExportName="stackutilization";
		
		
		try {
			List<StackUtilizationReportBean> list = objStackCostDAO.stackUtilization(bean);
			if (list.size() == 0) {
				StackUtilizationReportBean lbean = new StackUtilizationReportBean();
				list.add(lbean);
			}
			if (list.size() > 0) {
				String fName = "/" + bean.getFilename() + ".xls";
				String fileName = filepath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);				
				workbook.write();
				workbook.close();

				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("Vessel", "Voyage", "Sector", "EX Voyage", "Customer", "Invoice No", "Invoice Date", "POL", "POD", "FPOD", "M20", "M40",
							"M45", "D20", "D40", "D45", "R20", "R40", "OOG20", "OOG40", "RI20", "RI40", "IMCO 20", "IMCO 40 ", "EMPTY 20", "EMPTY 40", "LADEN 20", "LADEN 40",
							"TOTAL TUES", "TOTAL MOVES", "TC AMOUNT", "BC AMOUNT");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list, "vessel,voyage,sector,exvoyage,customer,stack_invoice_no,invoice_dt,pol,pod,fpod," + "m20, m40 ,m45,"
							+ "	d20,d40,d45,r20,r40,oog20,oog40," + "	ri20,ri40,imco_20,imco_40,empty_20,empty_40,laden_20,laden_40,total_teus,total_moves,tc_amount,bc_amount",
							os);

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
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public void stackvsinvoiceexcel(StackUsageBean bean, String filepath) {

		String Formcode = "F3485";
		String Exporttype=".xls";
		String ExportName="StackvsinvoiceCtrl";
		
		try {
			List<StackVsInvoiceBean> list = objStackCostDAO.stackVsInvoice(bean);
			if (list.size() > 0) {
				String fName = "/" + bean.getFilename() + ".xls";
				String fileName = filepath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();

				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("VOYAGE", "CUSTOMER", "POL", "POD", "FPOD", "SAILING DT", "STACK INVOICE NO", "STACK EMPTY 20", "STACK EMPTY 40",
							"STACK LADEN 20", "STACK LADEN 40", "STACK TOT TEUS", "STACK TC AMOUNT", "STACK BC AMOUNT", "SINGLE INVOICE NO", "INVOICE EMPTY 20", "INVOICE EMPTY 40",
							"INVOICE LADEN 20", "INVOICE LADEN 40", "INVOICE TOT TEUS", "INVOICE TC AMOUNT", "INVOICE BC AMOUNT");
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();

					exporter.gridExport(headers, list,
							"voyage,customer,pol,pod,fpod,sailingDt,stackinvoiceno,stackempty20,stackempty40,stackladen20,"
									+ "stackladen40, stackTotalTeus ,stacktcAmount,stackbcAmount,"
									+ "	invoiceno,loadempty20,loadempty40,loadladen20,loadladen40,invoiceTotalTeus,invoicetcamount,invoicebcamount",
							os);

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
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public List<StackUsageBean> search(StackUsageBean bean) {
		// TODO Auto-generated method stub
		return objStackCostDAO.search(bean);
	}

	@Override
	public boolean closestack(List<StackUsageBean> bean) {
		// TODO Auto-generated method stub
		return objStackCostDAO.closestack(bean);
	}

	@Override
	public List<StackUsageBean> editCurrvoyage(String stackusageid) {
		// TODO Auto-generated method stub
		return objStackCostDAO.editCurrvoyage(stackusageid);
	}

	@Override
	public boolean updateCurrDetails(List<StackUsageBean> lbean) {
		// TODO Auto-generated method stub
		return objStackCostDAO.updateCurrDetails(lbean);
	}

	@Override
	public boolean approveDetails(List<StackUsageBean> lbean) {
		// TODO Auto-generated method stub
		return objStackCostDAO.approveDetails(lbean);
	}

	@Override
	public boolean updateconLoad(StackUsageBean bean) {
		return objStackCostDAO.updateconLoad(bean);
	}

	@Override
	public void excelcontainerdetail(String objWholeData, String filepath, String fileNme) {
		// TODO Auto-generated method stub

		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("StackUsage-Container Details");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "StackUsage";
			}
			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 12));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Stack Usage - Container Details");

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Container No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Check Digit");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Discharge Voyage");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Discharge Rotation ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Load Voyage");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Load Rotation");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Origin Port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Load Port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POT1");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POT2");


			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Destination Port");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Designation");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("UNNO");


		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, String objWholeData, XSSFCellStyle subHeaderStyle) throws Exception {
		List<StackUsageBean> lcontainerBean = objStackCostDAO.getStackData(objWholeData);

		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle merge_style = workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 5;

			for (int i = 0; i < lcontainerBean.size(); i++) {
				int count = 0;
				Row row = excelsheet.createRow((short) rCount);

				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getContainerNo());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCheckdigit());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getVoyage());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getRotationNo());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCurrvoyage());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getLoadrotationno());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getOriginport());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getLoadport());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getPot1());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getPot2());


				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getDisport());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getDesignation());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getOog());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getImco());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getUnno());


				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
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
	
	

	@Override
	public String uploadFile(MultipartFile file, String objWholeData) {
		String alertMsg = "", quantityAlert = "";
		StringBuffer sb = new StringBuffer();

		
		try {
			// List<StackUsageBean> lcontainerBean =
			// objStackCostDAO.getStackData(objWholeData);
			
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
			
			String check_shipmentterm = objStackCostDAO.checkshipmentTerm(objWholeData);
			
			if(check_shipmentterm.equals("FICY") || check_shipmentterm.equals("STACKUSAGE")){
				
				StackUsageBean bean1 = new StackUsageBean();
				List<StackUsageBean> list1 = new ArrayList<>();
				for (int rowCount = 5; rowCount <= sheet.getLastRowNum(); rowCount++) {
					StackUsageBean bean = new StackUsageBean();
					Row row = sheet.getRow(rowCount);
					if (row != null) {

						
						String conatinerNo ="";
						Cell conatinerNo1 = row.getCell(0);
						
						if(conatinerNo1 != null){
							
							if(conatinerNo1.getCellType()==1){
								conatinerNo = checkNullValue(conatinerNo1.getStringCellValue()).trim();
							}
							if(conatinerNo1.getCellType()==0){
								conatinerNo = checkNullValue(String.valueOf((long)conatinerNo1.getNumericCellValue())).trim();
							}
							bean.setContainerNo(conatinerNo);

							
							
							String cn ="";
							Cell checkdigit = row.getCell(1);
							
							if(checkdigit.getCellType()==1){
								cn = checkNullValue(checkdigit.getStringCellValue()).trim();
							}
							if(checkdigit.getCellType()==0){
								cn = checkNullValue(String.valueOf((long)checkdigit.getNumericCellValue())).trim();
							}
							bean.setCheckdigit(cn);


							
							
							String voyage ="";
							Cell quarter = row.getCell(2);
							
							if(quarter.getCellType()==1){
								voyage = checkNullValue(quarter.getStringCellValue()).trim();
							}
							if(quarter.getCellType()==0){
								voyage = checkNullValue(String.valueOf((long)quarter.getNumericCellValue())).trim();
							}
							bean.setVoyage(voyage);
							


							String rotationNo ="";
							Cell c4 = row.getCell(3);
							
							if(c4.getCellType()==1){
								rotationNo = checkNullValue(c4.getStringCellValue()).trim();
							}
							if(c4.getCellType()==0){
								rotationNo = checkNullValue(String.valueOf((long)c4.getNumericCellValue())).trim();
							}
							bean.setRotationNo(rotationNo);
							
							bean.setStackUsageId(objWholeData);

							
							
							
							String currvoyage ="";
							Cell c5 = row.getCell(4);
							
							if(c5.getCellType()==1){
								currvoyage = checkNullValue(c5.getStringCellValue()).trim();
							}
							if(c5.getCellType()==0){
								currvoyage = checkNullValue(String.valueOf((long)c5.getNumericCellValue())).trim();
							}
							bean.setCurrvoyage(currvoyage);

							
							
							
							String loadrotationno ="";
							Cell c6 = row.getCell(5);
							if(c6.getCellType()==1){
								  loadrotationno = checkNullValue(c6.getStringCellValue()).trim();
							}
							if(c6.getCellType()==0){
								  loadrotationno = checkNullValue(String.valueOf((long)c6.getNumericCellValue())).trim();
							}
							
							bean.setLoadrotationno(loadrotationno);
							
							bean.setCurrrotation(loadrotationno);


							String originport ="";
							Cell c7 = row.getCell(6);

							if(c7.getCellType()==1){
								originport = checkNullValue(c7.getStringCellValue()).trim();
							}
							if(c7.getCellType()==0){
								originport = checkNullValue(String.valueOf((long)c7.getNumericCellValue())).trim();
							}
							bean.setOriginport(originport);
							
							
							
							String loadport ="";
		                    Cell c8 = row.getCell(7);
							
							if(c8.getCellType()==1){
								originport = checkNullValue(c8.getStringCellValue()).trim();
							}
							if(c8.getCellType()==0){
								originport = checkNullValue(String.valueOf((long)c8.getNumericCellValue())).trim();
							}
							bean.setLoadport(loadport);
							
							
							String pot1 ="";		
		                    Cell c9 = row.getCell(8);		
							
		                    if(c9 != null){
								if(c9.getCellType()==1){		
									pot1 = checkNullValue(c9.getStringCellValue()).trim();		
								}		
								if(c9.getCellType()==0){		
									pot1 = checkNullValue(String.valueOf((long)c9.getNumericCellValue())).trim();		
								}
		                    }
							bean.setPot1(pot1);	
							
							
							String pot2 ="";		
		                    Cell c10 = row.getCell(9);		
		                    if(c10 != null){	
								if(c10.getCellType()==1){		
									pot2 = checkNullValue(c10.getStringCellValue()).trim();		
								}		
								if(c10.getCellType()==0){		
									pot2 = checkNullValue(String.valueOf((long)c10.getNumericCellValue())).trim();		
								}	
		                    }
							bean.setPot2(pot2);	
									
									
							String disport ="";		
							Cell c11 = row.getCell(10);		
									
							if(c11.getCellType()==1){		
								disport = checkNullValue(c11.getStringCellValue()).trim();		
							}		
							if(c11.getCellType()==0){		
								disport = checkNullValue(String.valueOf((long)c11.getNumericCellValue())).trim();		
							}		
							bean.setDisport(disport);		
									
									
							String designation ="";		
							Cell c12 = row.getCell(11);		
									
							if(c12.getCellType()==1){		
								designation = checkNullValue(c12.getStringCellValue()).trim();		
							}		
							if(c12.getCellType()==0){		
								designation = checkNullValue(String.valueOf((long)c12.getNumericCellValue())).trim();		
							}		
							bean.setDesignation(designation);	


							list1.add(bean);

							bean.setList(list1);
							bean.setStackUsageId(objWholeData);
							
							
							UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
							String userId = userDetails.getUserId();
							
								boolean result = objStackCostDAO.updateuploadLoad(bean);
						}
						
						
							
					}
				}
			}else{
				quantityAlert="System will not allow to update for this Shipment Term  - " + check_shipmentterm;
			}
			
			
			
		if (quantityAlert == null || quantityAlert.isEmpty()) {
			 TransSummaryBean sbean = new TransSummaryBean();
//				sbean.setShipmentterms("STACKUSAGE");
//				List<TransSummaryBean> list = new ArrayList<>();
//				list = objTransSummaryDAO.getTransSummary(sbean);
//				objTransSummaryDAO.insertStackUsage(list, sbean);
			quantityAlert="Excel file uploaded successfully";
			sb.append("\r\n");
		} else {
			sb.append(" ------------------------------------------- ");
			sb.append("\r\n");
		}
			
			System.out.println("----------------------File Upload------------------------------------------");

		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			quantityAlert = error[0] + "-" + error[1];
		}

		return quantityAlert;
	}
	
	
	

	@Override
	public String uploadlistfile(MultipartFile file) {
		String alertMsg = "", quantityAlert = "";
		StringBuffer sb = new StringBuffer();
		boolean result = false;
		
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
			
			
			
			
				
				StackUsageBean bean1 = new StackUsageBean();
				List<StackUsageBean> list1 = new ArrayList<>();
				for (int rowCount = 5; rowCount <= sheet.getLastRowNum(); rowCount++) {
					StackUsageBean bean = new StackUsageBean();
					Row row = sheet.getRow(rowCount);
					if (row != null) {
						
						String conatinerNo ="";
						Cell conatinerNo1 = row.getCell(0);
						
						if(conatinerNo1 != null){
							if(conatinerNo1.getCellType()==1){
								conatinerNo = checkNullValue(conatinerNo1.getStringCellValue()).trim();
							}
							if(conatinerNo1.getCellType()==0){
								conatinerNo = checkNullValue(String.valueOf((long)conatinerNo1.getNumericCellValue())).trim();
							}
							bean.setContainerNo(conatinerNo);
							
							String check_shipmentterm = objStackCostDAO.getstackusageId(bean.getContainerNo());
							
							if (bean.getContainerNo() != null && !bean.getContainerNo().trim().isEmpty()) {
								System.out.println("bean.getContainerNo() :" +bean.getContainerNo());
								System.out.println("conatinerNo1 :" +conatinerNo1);
								System.out.println("conatinerNo :" +conatinerNo);
							if(check_shipmentterm.equals("FICY") || check_shipmentterm.equals("STACKUSAGE")){
									
								
								String cn ="";
								Cell checkdigit = row.getCell(1);
								
								if(checkdigit.getCellType()==1){
									cn = checkNullValue(checkdigit.getStringCellValue()).trim();
								}
								if(checkdigit.getCellType()==0){
									cn = checkNullValue(String.valueOf((long)checkdigit.getNumericCellValue())).trim();
								}
								bean.setCheckdigit(cn);


								
								
								String voyage ="";
								Cell quarter = row.getCell(2);
								
								if(quarter.getCellType()==1){
									voyage = checkNullValue(quarter.getStringCellValue()).trim();
								}
								if(quarter.getCellType()==0){
									voyage = checkNullValue(String.valueOf((long)quarter.getNumericCellValue())).trim();
								}
								bean.setVoyage(voyage);
								


								String rotationNo ="";
								Cell c4 = row.getCell(3);
								
								if(c4.getCellType()==1){
									rotationNo = checkNullValue(c4.getStringCellValue()).trim();
								}
								if(c4.getCellType()==0){
									rotationNo = checkNullValue(String.valueOf((long)c4.getNumericCellValue())).trim();
								}
								bean.setRotationNo(rotationNo);
								
								

								
								
								
								String currvoyage ="";
								Cell c5 = row.getCell(4);
								
								if(c5.getCellType()==1){
									currvoyage = checkNullValue(c5.getStringCellValue()).trim();
								}
								if(c5.getCellType()==0){
									currvoyage = checkNullValue(String.valueOf((long)c5.getNumericCellValue())).trim();
								}
								bean.setCurrvoyage(currvoyage);

								
								
								
								String loadrotationno ="";
								Cell c6 = row.getCell(5);
								if(c6.getCellType()==1){
									  loadrotationno = checkNullValue(c6.getStringCellValue()).trim();
								}
								if(c6.getCellType()==0){
									  loadrotationno = checkNullValue(String.valueOf((long)c6.getNumericCellValue())).trim();
								}
								
								bean.setLoadrotationno(loadrotationno);
								
								bean.setCurrrotation(loadrotationno);


								String originport ="";
								Cell c7 = row.getCell(6);

								if(c7.getCellType()==1){
									originport = checkNullValue(c7.getStringCellValue()).trim();
								}
								if(c7.getCellType()==0){
									originport = checkNullValue(String.valueOf((long)c7.getNumericCellValue())).trim();
								}
								bean.setOriginport(originport);
								
								
								
								String loadport ="";
			                    Cell c8 = row.getCell(7);
								
								if(c8.getCellType()==1){
									loadport = checkNullValue(c8.getStringCellValue()).trim();
								}
								if(c8.getCellType()==0){
									loadport = checkNullValue(String.valueOf((long)c8.getNumericCellValue())).trim();
								}
								bean.setLoadport(loadport);
								
								
								String pot1 ="";
			                    Cell c9 = row.getCell(8);
								if(c9!=null){
								if(c9.getCellType()==1){
									pot1 = checkNullValue(c9.getStringCellValue()).trim();
								}
								if(c9.getCellType()==0){
									pot1 = checkNullValue(String.valueOf((long)c9.getNumericCellValue())).trim();
								}
								bean.setPot1(pot1);
							}
								
								String pot2 ="";
			                    Cell c10 = row.getCell(9);
			                    if(c10!=null){
								if(c10.getCellType()==1){
									pot2 = checkNullValue(c8.getStringCellValue()).trim();
								}
								if(c10.getCellType()==0){
									pot2 = checkNullValue(String.valueOf((long)c10.getNumericCellValue())).trim();
								}
								bean.setPot2(pot2);
			                    }
								
								String disport ="";
								Cell c11 = row.getCell(10);
								
								if(c11.getCellType()==1){
									disport = checkNullValue(c11.getStringCellValue()).trim();
								}
								if(c11.getCellType()==0){
									disport = checkNullValue(String.valueOf((long)c11.getNumericCellValue())).trim();
								}
								bean.setDisport(disport);
								
								
								String designation ="";
								Cell c12 = row.getCell(11);
								
								if(c12.getCellType()==1){
									designation = checkNullValue(c12.getStringCellValue()).trim();
								}
								if(c12.getCellType()==0){
									designation = checkNullValue(String.valueOf((long)c12.getNumericCellValue())).trim();
								}
								bean.setDesignation(designation);


								list1.add(bean);

								bean.setList(list1);
								
								
								
								UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
								String userId = userDetails.getUserId();
								result = objStackCostDAO.updateList(bean);
								if(!result){
									quantityAlert=bean.getPot1()+"-POT1 Should not empty please check.";
										if(bean.getContainerNo()==null && bean.getContainerNo().equalsIgnoreCase(""))
										{
											quantityAlert=conatinerNo+"-Container No is not avaliable";
										}
								}
							}
						}else{
								quantityAlert="System will not allow to update for this Shipment Term  - " + check_shipmentterm;
							}

							
							
							
						}
					}
				}
			
			if(result){
				quantityAlert="Excel file uploaded successfully";
			}
			System.out.println("----------------------File Upload------------------------------------------");

		} catch (Exception e) {
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			quantityAlert = error[0] + "-" + error[1];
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

	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}
	@Override
	public String sendMail(String stackusage,String reason){
		return objStackCostDAO.sendMail(stackusage, reason);
	}

	@Override
	public boolean reverseapproveDetails(List<StackUsageBean> getlStackUsageBean) {
		return objStackCostDAO.reverseapproveDetails(getlStackUsageBean);
	}

	@Transactional
	@Override
	public StackUsageResultBean autoapproval() {
		StackUsageResultBean rsbean = new StackUsageResultBean();
		try{
			rsbean = objStackCostDAO.autoapproval();
			if(!rsbean.isSuccess() ){
				List<Map<String, Object>> rows = objStackCostDAO.getTdlCntMoves();
				List<Map<String, Object>> tdlOnlyList = objStackCostDAO.getTdlOnlyList();
				List<Map<String, Object>> cmOnlyList = objStackCostDAO.getCmOnlyList();
				List<Map<String, Object>> vslMisMatchList = objStackCostDAO.getVslMisMatchList();
				List<Map<String, Object>> cntrTypMisMatchList = objStackCostDAO.getCntrTypMisMatchList();
				List<Map<String, Object>> wghtMisMatchList = objStackCostDAO.getWghtMisMatchList();
				List<Map<String, Object>> summary = objStackCostDAO.getTdlCntMovesSummary();
				List<Map<String, Object>> loadrows = objStackCostDAO.getLoadTdlCntMoves();
				List<Map<String, Object>> loadtdlOnlyList = objStackCostDAO.getLoadTdlOnlyList();
				List<Map<String, Object>> loadcmOnlyList = objStackCostDAO.getLoadCmOnlyList();
				List<Map<String, Object>> loadvslMisMatchList = objStackCostDAO.getLoadVslMisMatchList();
				List<Map<String, Object>> loadcntrTypMisMatchList = objStackCostDAO.getLoadCntrTypMisMatchList();
				List<Map<String, Object>> loadwghtMisMatchList = objStackCostDAO.getLoadWghtMisMatchList();
				List<Map<String, Object>> loadsummary = objStackCostDAO.getLoadTdlCntMovesSummary();
				if(rows!=null && !rows.isEmpty() || loadrows!=null && !loadrows.isEmpty()){
					excellExport(rows,tdlOnlyList,cmOnlyList,vslMisMatchList,cntrTypMisMatchList,wghtMisMatchList,summary,
							loadrows,loadtdlOnlyList,loadcmOnlyList,loadvslMisMatchList,loadcntrTypMisMatchList,loadwghtMisMatchList,
							loadsummary,ConfigurationProps.exportFilesPath);
				}
			}else{
				
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsbean;
	}
	
	
	
	@Override
	public StackUsageBean getCATDLHDR(String stackusage) {
		// TODO Auto-generated method stub
		return objStackCostDAO.getCATDLHDR(stackusage);
	}
	
	@Override
	public List<TransDischargeLoadDtlBean> getCATDLList(String stackusage) {
		 List<TransDischargeLoadDtlBean> list = new  ArrayList<>();
		try{
			list =	objStackCostDAO.getCATDLList(stackusage);
			for(TransDischargeLoadDtlBean obj :list){
				obj.setSelect(true);
				CAransDischargeLoadDtlBean sb = new CAransDischargeLoadDtlBean();
				List<CAransDischargeLoadDtlBean> list2 = new  ArrayList<>();
				BeanUtils.copyProperties(sb, obj);
				list2.add(sb);
				obj.setSubTdlCaList(list2);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return list;
	}
	
	@Override
	public StackUsageResultBean stckCorrectionRequest( StackUsageResultBean rsltBean) {
		StackUsageResultBean rb = new StackUsageResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		rb.setSuccess(false);
		try{
			StackUsageResultBean rbTmp = new StackUsageResultBean();
			rbTmp.setStackUsageHdr(rsltBean.getStackUsageHdr());
			List<TransDischargeLoadDtlBean> tmplist = new ArrayList<>();
			for(TransDischargeLoadDtlBean obj :rsltBean.getTdlCaList()){
				TransDischargeLoadDtlBean dst = new TransDischargeLoadDtlBean();
				if(obj.getSubTdlCaList().size()>0){
					BeanUtils.copyProperties(dst, obj.getSubTdlCaList().get(0));
					tmplist.add(dst);	
				}
			}
			rbTmp.setTdlCaList(tmplist);
			rb = objStackCostDAO.stckCorrectionRequest(rbTmp);
			if(rb.isSuccess()){
				////mail sending////
				correctionReqMail(rsltBean,userDetails);
				rb.setSuccess(true);
			}else{
				rb.setSuccess(false);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return rb;
	}
	
	@Override
	public StackUsageResultBean viewStCorrectionApprove( String stackusageId) {
		StackUsageResultBean rb = new StackUsageResultBean();
		try{
			rb = objStackCostDAO.viewStCorrectionApprove(stackusageId);
			rb.setSuccess(true);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rb;
	}
	
	@Override
	public StackUsageResultBean stckCorrectionApprove( StackUsageResultBean rsltBean) {
		StackUsageResultBean rb = new StackUsageResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try{
			Boolean response =false;
			List<String> tdlLoadIdforSTACK = null;
//			rb = objStackCostDAO.stckCorrectionApprove(rsltBean);
			
			///////OLD TDL REV Update//////
			response = objStackCostDAO.oldTdlRev(rsltBean,userDetails);
			
			///////OLD STACKUSAGE REV Update//////
			response = objStackCostDAO.oldStackRev(rsltBean,userDetails);
			
			//////////////////old unique table update///////////
			////////new stack invoice table has to be allowed for invoicing/////stack_usage_inv_cntr
		
			/////--- unique constraint stack invoice table has to be updated with CA no.....stack_usage_inv_cntr_dtl
			//////////////
			
			///////NEW TDL INSERT//////
			TransDischargeUploadAlertBean transDish = new TransDischargeUploadAlertBean();
			TransDischargeLoadBean bean = new TransDischargeLoadBean();
			bean.setFilename("CA for "+rsltBean.getStackUsageHdr().getStackUsageId() );
			bean.setFilepath(rsltBean.getStackUsageHdr().getCaNo());
			transDish = objTransDischargeLoadDAO.TSuploadFile(bean, (ArrayList) rsltBean.getTdlCaList(), userDetails.getUserId(),"CA" );
			tdlLoadIdforSTACK = transDish.getTransDisID();
			///////NEW STACK USAGE INSERT//////
			TransSummaryBean sbean = new TransSummaryBean();
			TransDischargeUploadAlertBean transDishforstack = new TransDischargeUploadAlertBean();
			sbean.setShipmentterms("STACKUSAGE");
			List<TransSummaryBean> list = new ArrayList<>();
			list = objTransSummaryDAO.getTransSummary(sbean,tdlLoadIdforSTACK);
			transDishforstack = objTransSummaryDAO.insertStackUsage(list, sbean);
			
			///////CA UPDATE STATUS//////
			rb = objStackCostDAO.stckCorrectionApprove(rsltBean,userDetails);
			
			rb.setSuccess(true);
			if(rb.isSuccess()){
				////mail sending////
				correctionApprvMail(rsltBean,userDetails);
				rb.setSuccess(true);
			}else{
				rb.setSuccess(false);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return rb;
	}
	
	@Override
	public StackUsageResultBean stckCorrectionReject( StackUsageResultBean rsltBean) {
		StackUsageResultBean rb = new StackUsageResultBean();
		try{
			rb = objStackCostDAO.stckCorrectionReject(rsltBean);
			if(rb.isSuccess()){
				////mail sending////
				rb.setSuccess(true);
			}else{
				rb.setSuccess(false);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return rb;
	}
	
private void correctionReqMail(StackUsageResultBean rsBean, UserDetail userDetails) {
		
		final Email email = new Email();
		String emailids1 = null;
		String from = "appsupport@marsaocean.com";
		String to[]={"appsupport@marsaocean.com,leo@paragondynamics.in","support@paragondynamics.in"};
		String cc[]={"marsafeeders@gmail.com"};
		email.setFromEmailAddress(from);
		email.setToEmailAddress(to);
		email.setCcEmailAddress(cc);
		StringBuffer sbap = new StringBuffer();
		sbap.append("<html><body >");
		sbap.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
				+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>" + "The Correction Requested by " + userDetails.getUserId() + "-" + userDetails.getUsername()
				+ " for the following's  ,</b></FONT></td></tr></TABLE><br> ");

		sbap.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
				+ "<TR style='background-color: green;'>"
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Stack Usage No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>MLO</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD>"
				+ "</tr>");

		boolean qflag = false;

//		for (int i = 0; i < objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean().size(); i++) {
//			LoadingSummaryCorrectionBean lsq1 = objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean().get(i);
//			if (lsq1.isDefaultcheckBoxId() && lsq1.getReference().equals("C")) {
				qflag = true;
				sbap.append("<tr>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rsBean.getStackUsageHdr().getStackUsageId() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rsBean.getStackUsageHdr().getMlo() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rsBean.getStackUsageHdr().getVoyage() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rsBean.getStackUsageHdr().getPol() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" +  rsBean.getStackUsageHdr().getPod() + "</font></TD>");
				sbap.append("</tr>");
//			}
//
//		}
		sbap.append("</table></body></html>");
		email.setBodyHtml(sbap.toString());
		email.setSubject("Stack Correction Requested for the Below Records");
		try {
			if (qflag) {

				new Thread(new Runnable() {
					@Override
					public void run() {

						try {
							MailUtility.sendMail(email, "");
						} catch (Exception e) {

							e.printStackTrace();
						}

					}
				}).start();

			}
		} catch (Exception e) {
		}

	}

	private void correctionApprvMail(StackUsageResultBean rsBean, UserDetail userDetails) {
		
		final Email email = new Email();
		String emailids1 = null;
		String from = "appsupport@marsaocean.com";
		String to[]={"appsupport@marsaocean.com,leo@paragondynamics.in","support@paragondynamics.in"};
		String cc[]={"marsafeeders@gmail.com"};
		email.setFromEmailAddress(from);
		email.setToEmailAddress(to);
		email.setCcEmailAddress(cc);
		StringBuffer sbap = new StringBuffer();
		sbap.append("<html><body >");
		sbap.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
				+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>" + "The Correction Approved by " + userDetails.getUserId() + "-" + userDetails.getUsername()
				+ " for the following's  ,</b></FONT></td></tr></TABLE><br> ");

		sbap.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
				+ "<TR style='background-color: green;'>"
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Correction Request No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Stack Usage No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>MLO</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>VOYAGE</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POL</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>POD</b></font></TD>"
				+ "</tr>");

		boolean qflag = false;

//		for (int i = 0; i < objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean().size(); i++) {
//			LoadingSummaryCorrectionBean lsq1 = objLoadingSummaryDTOBean.getListLoadingSummaryCorrectionBean().get(i);
//			if (lsq1.isDefaultcheckBoxId() && lsq1.getReference().equals("C")) {
				qflag = true;
				sbap.append("<tr>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rsBean.getStackUsageHdr().getCaNo() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rsBean.getStackUsageHdr().getStackUsageId() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rsBean.getStackUsageHdr().getMlo() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rsBean.getStackUsageHdr().getVoyage() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + rsBean.getStackUsageHdr().getPol() + "</font></TD>");
				sbap.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" +  rsBean.getStackUsageHdr().getPod() + "</font></TD>");
				sbap.append("</tr>");
//			}
//
//		}
		sbap.append("</table></body></html>");
		email.setBodyHtml(sbap.toString());
		email.setSubject("Stack Correction Approved for the Below Records");
		try {
			if (qflag) {

				new Thread(new Runnable() {
					@Override
					public void run() {

						try {
							MailUtility.sendMail(email, "");
						} catch (Exception e) {

							e.printStackTrace();
						}

					}
				}).start();

			}
		} catch (Exception e) {
		}

	}
	
	public void excellExport(List<Map<String,Object>>  errorList,List<Map<String,Object>> tdlOnlyList,List<Map<String,Object>> cmOnlyList,List<Map<String,Object>> vslMisMatchList,List<Map<String,Object>> cntrTypMisMatchList,List<Map<String,Object>> wghtMisMatchList,List<Map<String,Object>> summary,
							
							 List<Map<String,Object>> loaderrorList,List<Map<String,Object>> loadtdlOnlyList,List<Map<String,Object>> loadcmOnlyList,List<Map<String,Object>> loadvslMisMatchList,List<Map<String,Object>> loadcntrTypMisMatchList,List<Map<String,Object>> loadwghtMisMatchList,
							 List<Map<String,Object>> loadsummary, String exportFilesPath) {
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
			font.setFontName("Arial");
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
			font1.setFontName("Arial");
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

			fonts.setFontName("Arial");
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

			font6.setFontName("Arial");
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

			font7.setFontName("Arial");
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

			font2.setFontName("Arial");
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

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			XSSFCellStyle my_style8 = workbook.createCellStyle();
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font8 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font8.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style8.setFont(font8);
			XSSFCellStyle my_style9 = workbook.createCellStyle();
			my_style9.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font9 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font9.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style9.setFont(font9);
			XSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font10 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font9.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style10.setFont(font10);
			XSSFCellStyle my_style11 = workbook.createCellStyle();
			my_style11.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font11 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font11.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style11.setFont(font11);
			XSSFCellStyle my_style12 = workbook.createCellStyle();
			my_style12.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font12 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font12.setColor(HSSFColor.RED.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style12.setFont(font12);
			// Create a blank sheet
			XSSFSheet excelSheet = workbook.createSheet("TDL_Stack_Container Moves Check List");
			XSSFSheet tdlOnlySheet = workbook.createSheet("TDL_Only_Container List");
			XSSFSheet cmOnlySheet = workbook.createSheet("Container Moves Only List");
			XSSFSheet vslMsMhSheet = workbook.createSheet("Vessel Mismatch List");
			XSSFSheet sizTypMsMhSheet = workbook.createSheet("Cntr Size Type Mismatch List");
			XSSFSheet weightMsMhSheet = workbook.createSheet("Weight Mismatch List");
			XSSFSheet excelSheetSummary = workbook.createSheet("TDL_Stack_Container Moves Summary");
			
			XSSFSheet excelSheetLoad = workbook.createSheet("Load_TDL Stack Cntr_MV Check List");
			XSSFSheet tdlOnlySheetLoad = workbook.createSheet("TDL Load Only Cntr List");
			XSSFSheet cmOnlySheetLoad = workbook.createSheet("Load Cntr MV Only List");
			XSSFSheet vslMsMhSheetLoad = workbook.createSheet("load Vsl Mismat List");
			XSSFSheet sizTypMsMhSheetLoad = workbook.createSheet("Cntr_loadSzTy Mismat List");
			XSSFSheet weightMsMhSheetLoad = workbook.createSheet("Wt_load MismatList");
			XSSFSheet excelSheetSummaryLoad = workbook.createSheet("TDLStackloadCntr MV Summary");
			

			// set main header
			setExcelMainHeader(excelSheet,tdlOnlySheet,cmOnlySheet,vslMsMhSheet,sizTypMsMhSheet,weightMsMhSheet,excelSheetSummary,
					excelSheetLoad,tdlOnlySheetLoad,cmOnlySheetLoad,vslMsMhSheetLoad,sizTypMsMhSheetLoad,weightMsMhSheetLoad,excelSheetSummaryLoad, my_style, my_style4);

			// set header
			setExcelHeader(excelSheet,tdlOnlySheet,cmOnlySheet,vslMsMhSheet,sizTypMsMhSheet,weightMsMhSheet,excelSheetSummary,
					excelSheetLoad,tdlOnlySheetLoad,cmOnlySheetLoad,vslMsMhSheetLoad,sizTypMsMhSheetLoad,weightMsMhSheetLoad,excelSheetSummaryLoad,my_style5);

			// set Data
			setExcelRows(workbook, excelSheet,tdlOnlySheet,cmOnlySheet,vslMsMhSheet,sizTypMsMhSheet,weightMsMhSheet,excelSheetSummary,excelSheetLoad,tdlOnlySheetLoad,cmOnlySheetLoad,vslMsMhSheetLoad,sizTypMsMhSheetLoad,weightMsMhSheetLoad,excelSheetSummaryLoad, errorList,tdlOnlyList,cmOnlyList,vslMisMatchList,cntrTypMisMatchList,wghtMisMatchList,summary,
					loaderrorList,loadtdlOnlyList,loadcmOnlyList,loadvslMisMatchList,loadcntrTypMisMatchList,loadwghtMisMatchList,summary,
					my_style2, my_style3, my_style4, my_style5, my_style6,
					my_style7, my_style8,my_style9, my_style10, my_style11);
	
			// export excell
			writeExcel(workbook, exportFilesPath,"autoapprovalcheck");

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}
	
	
	private void setExcelMainHeader(XSSFSheet excelSheet,XSSFSheet tdlOnlySheet,XSSFSheet cmOnlySheet,XSSFSheet vslMsMhSheet,XSSFSheet sizTypMsMhSheet,XSSFSheet weightMsMhSheet,
			XSSFSheet excelSheetSummary, XSSFSheet excelSheetLoad,XSSFSheet tdlOnlySheetLoad,XSSFSheet cmOnlySheetLoad,XSSFSheet vslMsMhSheetLoad,XSSFSheet sizTypMsMhSheetLoad,XSSFSheet weightMsMhSheetLoad,
			XSSFSheet excelSheetSummaryLoad,XSSFCellStyle my_style
			, XSSFCellStyle my_style4) {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 600);
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
															
				0, // last row (0-based)
				0, // first column (0-based)
				9 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("TDL_Stack_Container Moves Check List");
		cell.setCellStyle(my_style);
		setMergingStyle(row, my_style, 1, 1);
		
		///////second sheet//////
		Row rowshtdl = tdlOnlySheet.createRow((short) 0);
		rowshtdl.setHeight((short) 600);
		tdlOnlySheet.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
																
				0, // last row (0-based)
				0, // first column (0-based)
				8 // last column (0-based)
		));

			Cell cellshtdl = rowshtdl.createCell((short) 0);
			cellshtdl.setCellValue("TDL  Summary");
			cellshtdl.setCellStyle(my_style);
			setMergingStyle(rowshtdl, my_style, 1, 1);
			
		///////third sheet//////
		Row rowshcm = cmOnlySheet.createRow((short) 0);
		rowshcm.setHeight((short) 600);
		cmOnlySheet.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				6 // last column (0-based)
				));

		Cell cellshcm = rowshcm.createCell((short) 0);
		cellshcm.setCellValue(" Container Moves Summary");
		cellshcm.setCellStyle(my_style);
		setMergingStyle(rowshcm, my_style, 1, 1);
					
				///////fourth sheet//////
		Row rowshvslsm = vslMsMhSheet.createRow((short) 0);
		rowshvslsm.setHeight((short) 600);
		vslMsMhSheet.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				5 // last column (0-based)
				));

		Cell cellshvslsm = rowshvslsm.createCell((short) 0);
		cellshvslsm.setCellValue("Vessel Mismatch List");
		cellshvslsm.setCellStyle(my_style);
		setMergingStyle(rowshvslsm, my_style, 1, 1);
					
				///////fifth sheet//////
		Row rowshcntrsm = sizTypMsMhSheet.createRow((short) 0);
		rowshcntrsm.setHeight((short) 600);
		sizTypMsMhSheet.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				8 // last column (0-based)
				));

		Cell cellcntrsm = rowshcntrsm.createCell((short) 0);
		cellcntrsm.setCellValue("Container Type_Size  Mismatch List");
		cellcntrsm.setCellStyle(my_style);
		setMergingStyle(rowshcntrsm, my_style, 1, 1);
					
					
				///////sixth sheet//////
		Row rowshwgt = weightMsMhSheet.createRow((short) 0);
		rowshwgt.setHeight((short) 600);
		weightMsMhSheet.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				7 // last column (0-based)
				));

		Cell cellwgt = rowshwgt.createCell((short) 0);
		cellwgt.setCellValue("Container Weight  Mismatch List");
		cellwgt.setCellStyle(my_style);
		setMergingStyle(rowshwgt, my_style, 1, 1);
		
		///////summary sheet//////
		Row rowshsm = excelSheetSummary.createRow((short) 0);
		rowshsm.setHeight((short) 600);
		excelSheetSummary.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
															
				0, // last row (0-based)
				0, // first column (0-based)
				5 // last column (0-based)
		));

		Cell cellshsm = rowshsm.createCell((short) 0);
		cellshsm.setCellValue("TDL_Stack_Container Moves Summary");
		cellshsm.setCellStyle(my_style);
		setMergingStyle(rowshsm, my_style, 1, 1);
		
		///Load//
		
		Row loadrow = excelSheetLoad.createRow((short) 0);
		loadrow.setHeight((short) 600);
		excelSheetLoad.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
															
				0, // last row (0-based)
				0, // first column (0-based)
				9 // last column (0-based)
		));

		Cell cellload1 = loadrow.createCell((short) 0);
		cellload1.setCellValue("LOAD_TDL_Stack_Container Moves Check List");
		cellload1.setCellStyle(my_style);
		setMergingStyle(loadrow, my_style, 1, 1);
		
		///////second sheet//////
		Row loadrowshtdl = tdlOnlySheetLoad.createRow((short) 0);
		loadrowshtdl.setHeight((short) 600);
		tdlOnlySheetLoad.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
																
				0, // last row (0-based)
				0, // first column (0-based)
				8 // last column (0-based)
		));

			Cell loadcellshtdl = loadrowshtdl.createCell((short) 0);
			loadcellshtdl.setCellValue("LOAD TDL  Summary");
			loadcellshtdl.setCellStyle(my_style);
			setMergingStyle(loadrowshtdl, my_style, 1, 1);
			
		///////third sheet//////
		Row loadrowshcm = cmOnlySheetLoad.createRow((short) 0);
		loadrowshcm.setHeight((short) 600);
		cmOnlySheetLoad.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				6 // last column (0-based)
				));

		Cell loadcellshcm = loadrowshcm.createCell((short) 0);
		loadcellshcm.setCellValue(" Load Container Moves Summary");
		loadcellshcm.setCellStyle(my_style);
		setMergingStyle(loadrowshcm, my_style, 1, 1);
					
				///////fourth sheet//////
		Row loadrowshvslsm = vslMsMhSheetLoad.createRow((short) 0);
		loadrowshvslsm.setHeight((short) 600);
		vslMsMhSheetLoad.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				5 // last column (0-based)
				));

		Cell loadcellshvslsm = loadrowshvslsm.createCell((short) 0);
		loadcellshvslsm.setCellValue("Load Vessel Mismatch List");
		loadcellshvslsm.setCellStyle(my_style);
		setMergingStyle(loadrowshvslsm, my_style, 1, 1);
					
				///////fifth sheet//////
		Row loadrowshcntrsm = sizTypMsMhSheetLoad.createRow((short) 0);
		loadrowshcntrsm.setHeight((short) 600);
		sizTypMsMhSheetLoad.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				8 // last column (0-based)
				));

		Cell loadcellcntrsm = loadrowshcntrsm.createCell((short) 0);
		loadcellcntrsm.setCellValue("Load Container Type_Size  Mismatch List");
		loadcellcntrsm.setCellStyle(my_style);
		setMergingStyle(loadrowshcntrsm, my_style, 1, 1);
					
					
				///////sixth sheet//////
		Row loadrowshwgt = weightMsMhSheetLoad.createRow((short) 0);
		loadrowshwgt.setHeight((short) 600);
		weightMsMhSheetLoad.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				7 // last column (0-based)
				));

		Cell loadcellwgt = loadrowshwgt.createCell((short) 0);
		loadcellwgt.setCellValue("Load Container Weight  Mismatch List");
		loadcellwgt.setCellStyle(my_style);
		setMergingStyle(loadrowshwgt, my_style, 1, 1);
		
		///////summary sheet//////
		Row loadrowshsm = excelSheetSummaryLoad.createRow((short) 0);
		loadrowshsm.setHeight((short) 600);
		excelSheetSummaryLoad.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
															
				0, // last row (0-based)
				0, // first column (0-based)
				5 // last column (0-based)
		));

		Cell loadcellshsm = loadrowshsm.createCell((short) 0);
		loadcellshsm.setCellValue("TDL_Stack_Container Moves Summary");
		loadcellshsm.setCellStyle(my_style);
		setMergingStyle(loadrowshsm, my_style, 1, 1);

		///Load end//
		
	}
	
	private void setExcelHeader(XSSFSheet excelSheet,XSSFSheet tdlOnlySheet,XSSFSheet cmOnlySheet,XSSFSheet vslMsMhSheet,XSSFSheet sizTypMsMhSheet,XSSFSheet weightMsMhSheet,XSSFSheet  excelSheetSummary,
			XSSFSheet excelSheetLoad,XSSFSheet tdlOnlySheetLoad,XSSFSheet cmOnlySheetLoad,XSSFSheet vslMsMhSheetLoad,XSSFSheet sizTypMsMhSheetLoad,XSSFSheet weightMsMhSheetLoad,XSSFSheet  excelSheetSummaryLoad,XSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 1);
			excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);
            cell1.setCellStyle(my_style1);
			cell1.setCellValue("Stack Usage ID");
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Customer");
			excelSheet.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL");
			excelSheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POD");
			excelSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Rotation No.");
			excelSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TDL Container No.");
			excelSheet.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Container Move Rotation");
			excelSheet.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Container No.");
			excelSheet.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Remarks");
			excelSheet.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));

			//////tdl alone count.///////////
			Row rowshsm = tdlOnlySheet.createRow((short) 1);
			tdlOnlySheet.createFreezePane(0, 2);
			rowshsm.setHeight((short) 350);

			Cell cellshsm = rowshsm.createCell((short) 0);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Stack Usage ID");
			tdlOnlySheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cellshsm = rowshsm.createCell((short) 1);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Rotation No.");
			tdlOnlySheet.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 2);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Container No.");
			tdlOnlySheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 3);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Customer");
			tdlOnlySheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 4);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Type");
			tdlOnlySheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 5);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("POL");
			tdlOnlySheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 6);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("POD");
			tdlOnlySheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 7);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("F/E");
			tdlOnlySheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 8);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Weight");
			tdlOnlySheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			/////////container move count////////////////
			Row rowshcntr = cmOnlySheet.createRow((short) 1);
			cmOnlySheet.createFreezePane(0, 2);
			rowshcntr.setHeight((short) 350);

			Cell cellshcntr = rowshcntr.createCell((short) 0);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Rotation No.");
			cmOnlySheet.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 1);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Container No.");
			cmOnlySheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 2);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Type");
			cmOnlySheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 3);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("POL");
			cmOnlySheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 4);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("POD");
			cmOnlySheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 5);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("F/E");
			cmOnlySheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 6);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Weight");
			cmOnlySheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			////////////////////vessel mismatch//////////
			Row rowshvsl = vslMsMhSheet.createRow((short) 1);
			vslMsMhSheet.createFreezePane(0, 2);
			rowshvsl.setHeight((short) 350);

			Cell cellshvsl = rowshvsl.createCell((short) 0);
			cellshvsl.setCellStyle(my_style1);
			cellshvsl.setCellValue("Stack Usage ID");
			vslMsMhSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));

			cellshvsl = rowshvsl.createCell((short) 1);
			cellshvsl.setCellStyle(my_style1);
			cellshvsl.setCellValue("Rotation No.");
			vslMsMhSheet.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshvsl = rowshvsl.createCell((short) 2);
			cellshvsl.setCellStyle(my_style1);
			cellshvsl.setCellValue("Container No.");
			vslMsMhSheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshvsl = rowshvsl.createCell((short) 3);
			cellshvsl.setCellStyle(my_style1);
			cellshvsl.setCellValue("Customer");
			vslMsMhSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshvsl = rowshvsl.createCell((short) 4);
			cellshvsl.setCellStyle(my_style1);
			cellshvsl.setCellValue("TDL Vessel");
			vslMsMhSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshvsl = rowshvsl.createCell((short) 5);
			cellshvsl.setCellStyle(my_style1);
			cellshvsl.setCellValue("CM Vessel");
			vslMsMhSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			/////////container mismatch/////////
			Row rowshcnt = sizTypMsMhSheet.createRow((short) 1);
			sizTypMsMhSheet.createFreezePane(0, 2);
			rowshcnt.setHeight((short) 350);

			Cell cellshcnt = rowshcnt.createCell((short) 0);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("Stack Usage ID");
			sizTypMsMhSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cellshcnt = rowshcnt.createCell((short) 1);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("Rotation No.");
			sizTypMsMhSheet.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcnt = rowshcnt.createCell((short) 2);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("Container No.");
			sizTypMsMhSheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcnt = rowshcnt.createCell((short) 3);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("Customer");
			sizTypMsMhSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcnt = rowshcnt.createCell((short) 4);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("TDL Type");
			sizTypMsMhSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcnt = rowshcnt.createCell((short) 5);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("CM Type");
			sizTypMsMhSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcnt = rowshcnt.createCell((short) 6);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("TDL Size");
			sizTypMsMhSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcnt = rowshcnt.createCell((short) 7);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("CM Size");
			sizTypMsMhSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcnt = rowshcnt.createCell((short) 8);
			cellshcnt.setCellStyle(my_style1);
			cellshcnt.setCellValue("Weight");
			sizTypMsMhSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			////////weight mismatch///////////////////
			Row rowshwt = weightMsMhSheet.createRow((short) 1);
			weightMsMhSheet.createFreezePane(0, 2);
			rowshwt.setHeight((short) 350);

			Cell cellshwt = rowshwt.createCell((short) 0);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("Stack Usage ID");
			weightMsMhSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cellshwt = rowshwt.createCell((short) 1);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("Rotation No.");
			weightMsMhSheet.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshwt = rowshwt.createCell((short) 2);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("Container No.");
			weightMsMhSheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshwt = rowshwt.createCell((short) 3);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("Customer");
			weightMsMhSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshwt = rowshwt.createCell((short) 4);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("TDL Weight");
			weightMsMhSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshwt = rowshwt.createCell((short) 5);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("CM Weight");
			weightMsMhSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshwt = rowshwt.createCell((short) 6);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("Type");
			weightMsMhSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshwt = rowshwt.createCell((short) 7);
			cellshwt.setCellStyle(my_style1);
			cellshwt.setCellValue("F/E");
			weightMsMhSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			///////summary sheet/////////
			Row rowshsm1 = excelSheetSummary.createRow((short) 1);
			excelSheetSummary.createFreezePane(0, 2);
			rowshsm1.setHeight((short) 350);

			Cell cellshsm1 = rowshsm1.createCell((short) 0);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Stack Usage ID");
			excelSheetSummary.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cellshsm1 = rowshsm1.createCell((short) 1);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("TDL Container Count");
			excelSheetSummary.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 2);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Container Move Count");
			excelSheetSummary.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 3);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Unmatched Count");
			excelSheetSummary.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 4);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Discharge Dt");
			excelSheetSummary.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 5);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Customer");
			excelSheetSummary.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			//Load//
			
			Row rowa1 = excelSheetLoad.createRow((short) 1);
			excelSheetLoad.createFreezePane(0, 2);
			rowa1.setHeight((short) 350);

			Cell cella1 = rowa1.createCell((short) 0);
			cella1.setCellStyle(my_style1);
			cella1.setCellValue("Stack Usage ID");
			excelSheetLoad.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cella1 = rowa1.createCell((short) 1);
			cella1.setCellStyle(my_style1);
			cella1.setCellValue("Customer");
			excelSheetLoad.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cella1 = rowa1.createCell((short) 2);
			cella1.setCellStyle(my_style1);
			cella1.setCellValue("POL");
			excelSheetLoad.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cella1 = rowa1.createCell((short) 3);
			cella1.setCellStyle(my_style1);
			cella1.setCellValue("POD");
			excelSheetLoad.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cella1 = rowa1.createCell((short) 4);
			cella1.setCellStyle(my_style1);
			cella1.setCellValue("Load Rotation No.");
			excelSheetLoad.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cella1 = rowa1.createCell((short) 5);
			cella1.setCellStyle(my_style1);
			cella1.setCellValue("TDL Container No.");
			excelSheetLoad.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cella1 = rowa1.createCell((short) 6);
			cella1.setCellStyle(my_style1);
			cella1.setCellValue("Container Move Rotation");
			excelSheetLoad.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
		
			cella1 = rowa1.createCell((short) 7);
			cella1.setCellStyle(my_style1);
			cella1.setCellValue("Container No.");
			excelSheetLoad.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cella1 = rowa1.createCell((short) 8);
			cella1.setCellStyle(my_style1);
			cella1.setCellValue("Remarks");
			excelSheetLoad.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));

			//////tdl alone count.///////////
			Row rowb1 = tdlOnlySheetLoad.createRow((short) 1);
			tdlOnlySheetLoad.createFreezePane(0, 2);
			rowb1.setHeight((short) 350);

			Cell cellb = rowb1.createCell((short) 0);
			cellb.setCellStyle(my_style1);
			cellb.setCellValue("Stack Usage ID");
			tdlOnlySheetLoad.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cellb = rowb1.createCell((short) 1);
			cellb.setCellStyle(my_style1);
			cellb.setCellValue("LoadRotation No.");
			tdlOnlySheetLoad.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellb = rowb1.createCell((short) 2);
			cellb.setCellStyle(my_style1);
			cellb.setCellValue("Container No.");
			tdlOnlySheetLoad.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellb = rowb1.createCell((short) 3);
			cellb.setCellStyle(my_style1);
			cellb.setCellValue("Customer");
			tdlOnlySheetLoad.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellb = rowb1.createCell((short) 4);
			cellb.setCellStyle(my_style1);
			cellb.setCellValue("Type");
			tdlOnlySheetLoad.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellb = rowb1.createCell((short) 5);
			cellb.setCellStyle(my_style1);
			cellb.setCellValue("POL");
			tdlOnlySheetLoad.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellb = rowb1.createCell((short) 6);
			cellb.setCellStyle(my_style1);
			cellb.setCellValue("POD");
			tdlOnlySheetLoad.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellb = rowb1.createCell((short) 7);
			cellb.setCellStyle(my_style1);
			cellb.setCellValue("F/E");
			tdlOnlySheetLoad.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellb = rowb1.createCell((short) 8);
			cellb.setCellStyle(my_style1);
			cellb.setCellValue("Weight");
			tdlOnlySheetLoad.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			/////////container move count////////////////
			Row rowc1 = cmOnlySheetLoad.createRow((short) 1);
			cmOnlySheetLoad.createFreezePane(0, 2);
			rowc1.setHeight((short) 350);

			Cell cellc1 = rowc1.createCell((short) 0);
			cellc1.setCellStyle(my_style1);
			cellc1.setCellValue("Load Rotation No.");
			cmOnlySheetLoad.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellc1 = rowc1.createCell((short) 1);
			cellc1.setCellStyle(my_style1);
			cellc1.setCellValue("Container No.");
			cmOnlySheetLoad.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellc1 = rowc1.createCell((short) 2);
			cellc1.setCellStyle(my_style1);
			cellc1.setCellValue("Type");
			cmOnlySheetLoad.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellc1 = rowc1.createCell((short) 3);
			cellc1.setCellStyle(my_style1);
			cellc1.setCellValue("POL");
			cmOnlySheetLoad.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellc1 = rowc1.createCell((short) 4);
			cellc1.setCellStyle(my_style1);
			cellc1.setCellValue("POD");
			cmOnlySheetLoad.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellc1 = rowc1.createCell((short) 5);
			cellc1.setCellStyle(my_style1);
			cellc1.setCellValue("F/E");
			cmOnlySheetLoad.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellc1 = rowc1.createCell((short) 6);
			cellc1.setCellStyle(my_style1);
			cellc1.setCellValue("Weight");
			cmOnlySheetLoad.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			////////////////////vessel mismatch//////////
			Row rowd1 = vslMsMhSheetLoad.createRow((short) 1);
			vslMsMhSheetLoad.createFreezePane(0, 2);
			rowd1.setHeight((short) 350);

			Cell celld1 = rowd1.createCell((short) 0);
			celld1.setCellStyle(my_style1);
			celld1.setCellValue("Stack Usage ID");
			vslMsMhSheetLoad.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));

			celld1 = rowd1.createCell((short) 1);
			celld1.setCellStyle(my_style1);
			celld1.setCellValue("Rotation No.");
			vslMsMhSheetLoad.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			celld1 = rowd1.createCell((short) 2);
			celld1.setCellStyle(my_style1);
			celld1.setCellValue("Container No.");
			vslMsMhSheetLoad.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			celld1 = rowd1.createCell((short) 3);
			celld1.setCellStyle(my_style1);
			celld1.setCellValue("Customer");
			vslMsMhSheetLoad.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			celld1 = rowd1.createCell((short) 4);
			celld1.setCellStyle(my_style1);
			celld1.setCellValue("TDL Vessel");
			vslMsMhSheetLoad.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			celld1 = rowd1.createCell((short) 5);
			celld1.setCellStyle(my_style1);
			celld1.setCellValue("CM Vessel");
			vslMsMhSheetLoad.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			/////////container mismatch/////////
			Row rowe1 = sizTypMsMhSheetLoad.createRow((short) 1);
			sizTypMsMhSheetLoad.createFreezePane(0, 2);
			rowe1.setHeight((short) 350);

			Cell celle1 = rowe1.createCell((short) 0);
			celle1.setCellStyle(my_style1);
			celle1.setCellValue("Stack Usage ID");
			sizTypMsMhSheetLoad.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			celle1 = rowe1.createCell((short) 1);
			celle1.setCellStyle(my_style1);
			celle1.setCellValue("Rotation No.");
			sizTypMsMhSheetLoad.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			celle1 = rowe1.createCell((short) 2);
			celle1.setCellStyle(my_style1);
			celle1.setCellValue("Container No.");
			sizTypMsMhSheetLoad.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			celle1 = rowe1.createCell((short) 3);
			celle1.setCellStyle(my_style1);
			celle1.setCellValue("Customer");
			sizTypMsMhSheetLoad.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			celle1 = rowe1.createCell((short) 4);
			celle1.setCellStyle(my_style1);
			celle1.setCellValue("TDL Type");
			sizTypMsMhSheetLoad.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			celle1 = rowe1.createCell((short) 5);
			celle1.setCellStyle(my_style1);
			celle1.setCellValue("CM Type");
			sizTypMsMhSheetLoad.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			celle1 = rowe1.createCell((short) 6);
			celle1.setCellStyle(my_style1);
			celle1.setCellValue("TDL Size");
			sizTypMsMhSheetLoad.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			celle1 = rowe1.createCell((short) 7);
			celle1.setCellStyle(my_style1);
			celle1.setCellValue("CM Size");
			sizTypMsMhSheetLoad.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			celle1 = rowe1.createCell((short) 8);
			celle1.setCellStyle(my_style1);
			celle1.setCellValue("Weight");
			sizTypMsMhSheetLoad.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			////////weight mismatch///////////////////
			Row rowf1 = weightMsMhSheetLoad.createRow((short) 1);
			weightMsMhSheetLoad.createFreezePane(0, 2);
			rowf1.setHeight((short) 350);

			Cell cellf1 = rowf1.createCell((short) 0);
			cellf1.setCellStyle(my_style1);
			cellf1.setCellValue("Stack Usage ID");
			weightMsMhSheetLoad.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cellf1 = rowf1.createCell((short) 1);
			cellf1.setCellStyle(my_style1);
			cellf1.setCellValue("Rotation No.");
			weightMsMhSheetLoad.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellf1 = rowf1.createCell((short) 2);
			cellf1.setCellStyle(my_style1);
			cellf1.setCellValue("Container No.");
			weightMsMhSheetLoad.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellf1 = rowf1.createCell((short) 3);
			cellf1.setCellStyle(my_style1);
			cellf1.setCellValue("Customer");
			weightMsMhSheetLoad.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellf1 = rowf1.createCell((short) 4);
			cellf1.setCellStyle(my_style1);
			cellf1.setCellValue("TDL Weight");
			weightMsMhSheetLoad.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellf1 = rowf1.createCell((short) 5);
			cellf1.setCellStyle(my_style1);
			cellf1.setCellValue("CM Weight");
			weightMsMhSheetLoad.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellf1 = rowf1.createCell((short) 6);
			cellf1.setCellStyle(my_style1);
			cellf1.setCellValue("Type");
			weightMsMhSheetLoad.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellf1 = rowf1.createCell((short) 7);
			cellf1.setCellStyle(my_style1);
			cellf1.setCellValue("F/E");
			weightMsMhSheetLoad.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			///////summary sheet/////////
			Row rowg1 = excelSheetSummaryLoad.createRow((short) 1);
			excelSheetSummaryLoad.createFreezePane(0, 2);
			rowg1.setHeight((short) 350);

			Cell cellg1 = rowg1.createCell((short) 0);
			cellg1.setCellStyle(my_style1);
			cellg1.setCellValue("Stack Usage ID");
			excelSheetSummaryLoad.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cellg1 = rowg1.createCell((short) 1);
			cellg1.setCellStyle(my_style1);
			cellg1.setCellValue("TDL Container Count");
			excelSheetSummaryLoad.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellg1 = rowg1.createCell((short) 2);
			cellg1.setCellStyle(my_style1);
			cellg1.setCellValue("Container Move Count");
			excelSheetSummaryLoad.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellg1 = rowg1.createCell((short) 3);
			cellg1.setCellStyle(my_style1);
			cellg1.setCellValue("Unmatched Count");
			excelSheetSummaryLoad.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellg1 = rowg1.createCell((short) 4);
			cellg1.setCellStyle(my_style1);
			cellg1.setCellValue("Discharge Dt");
			excelSheetSummaryLoad.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellg1 = rowg1.createCell((short) 5);
			cellg1.setCellStyle(my_style1);
			cellg1.setCellValue("Customer");
			excelSheetSummaryLoad.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));

			
			//Load end//
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, XSSFSheet tdlOnlySheet, XSSFSheet cmOnlySheet, XSSFSheet vslMsMhSheet, XSSFSheet sizTypMsMhSheet, 
			XSSFSheet weightMsMhSheet,XSSFSheet excelSheetSummary,XSSFSheet excelSheetLoad, XSSFSheet tdlOnlySheetLoad, XSSFSheet cmOnlySheetLoad, XSSFSheet vslMsMhSheetLoad, XSSFSheet sizTypMsMhSheetLoad, 
			XSSFSheet weightMsMhSheetLoad,XSSFSheet excelSheetSummaryLoad,
			List<Map<String,Object>>  list,List<Map<String,Object>> tdlOnlyList,
			List<Map<String,Object>> cmOnlyList,List<Map<String,Object>> vslMisMatchList,List<Map<String,Object>> cntrTypMisMatchList,List<Map<String,Object>> wghtMisMatchList,
			List<Map<String,Object>>  summary
			,List<Map<String,Object>>  loadlist,List<Map<String,Object>> loadtdlOnlyList,
			List<Map<String,Object>> loadcmOnlyList,List<Map<String,Object>> loadvslMisMatchList,List<Map<String,Object>> loadcntrTypMisMatchList,List<Map<String,Object>> loadwghtMisMatchList,
			List<Map<String,Object>>  loadsummary,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5,
			XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8, XSSFCellStyle my_style9,XSSFCellStyle my_style10,XSSFCellStyle my_style11) {
		int record = 2, sno = 1;
		try {

			//for (ThcAtUqrBean objLeaseAgreementReportBean1 : SearchList(bean)) {

				for (Map row : list) {

					Row row1 = excelSheet.createRow((short) record++);
					row1.setHeight((short) 350);

					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("stack_usage_id"))).trim());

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

				}
				
				record = 2;//////reinitialized
				for (Map row : tdlOnlyList) {

					Row row1 = tdlOnlySheet.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("stack_usage_id"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation_number"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcontainer_no"))).trim());

					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("customer"))).trim());
					
					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("iso_code"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POL"))).trim());
					
					cell1 = row1.createCell((short) 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD"))).trim());
				
					cell1 = row1.createCell((short) 7);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cntrtype"))).trim());
					
					cell1 = row1.createCell((short) 8);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("total_weight"))).trim());
				}
				
				
				record = 2;//////reinitialized
				for (Map row : cmOnlyList) {

					Row row1 = cmOnlySheet.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("container_no"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("size"))).trim());

					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pol"))).trim());
					
					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pod"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cont_type"))).trim());
					
					cell1 = row1.createCell((short) 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("weight"))).trim());
					
				}
				
				record = 2;//////reinitialized
				for (Map row : vslMisMatchList) {

					Row row1 = vslMsMhSheet.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("stack_usage_id"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation_no"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcontainer_no"))).trim());

					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("customer"))).trim());

					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("vessel_name"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("vessel"))).trim());
					
				}
				
				record = 2;//////reinitialized
				for (Map row : cntrTypMisMatchList) {

					Row row1 = sizTypMsMhSheet.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("stack_usage_id"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("container_no"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation_number"))).trim());
					
					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("customer"))).trim());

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
					
				}
				
				record = 2;//////reinitialized
				for (Map row : wghtMisMatchList) {

					Row row1 = weightMsMhSheet.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("stack_usage_id"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation_number"))).trim());
					
					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("customer"))).trim());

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
					
				}
				
				record = 2;//////reinitialized
				for (Map row : summary) {

					Row row1 = excelSheetSummary.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("stack_usage_id"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcount"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cmcount"))).trim());

					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("unmatchedcnt"))).trim());
					
					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("discharge_dt"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("mlo"))).trim());
					
				}
				
				//Load
				for (Map row : loadlist) {

					Row row1 = excelSheetLoad.createRow((short) record++);
					row1.setHeight((short) 350);

					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("stack_usage_id"))).trim());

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
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("curr_rotation"))).trim());
				
					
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

				}
				
				record = 2;//////reinitialized
				for (Map row : loadtdlOnlyList) {

					Row row1 = tdlOnlySheetLoad.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("stack_usage_id"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("curr_rotation"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcontainer_no"))).trim());

					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("customer"))).trim());
					
					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("iso_code"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POL"))).trim());
					
					cell1 = row1.createCell((short) 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD"))).trim());
				
					cell1 = row1.createCell((short) 7);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cntrtype"))).trim());
					
					cell1 = row1.createCell((short) 8);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("total_weight"))).trim());
				}
				
				
				record = 2;//////reinitialized
				for (Map row : loadcmOnlyList) {

					Row row1 = cmOnlySheetLoad.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("container_no"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("size"))).trim());

					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pol"))).trim());
					
					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pod"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cont_type"))).trim());
					
					cell1 = row1.createCell((short) 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("weight"))).trim());
					
				}
				
				record = 2;//////reinitialized
				for (Map row : loadvslMisMatchList) {

					Row row1 = vslMsMhSheetLoad.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("stack_usage_id"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("curr_rotation"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcontainer_no"))).trim());

					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("customer"))).trim());

					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("vessel_name"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("vessel"))).trim());
					
				}
				
				record = 2;//////reinitialized
				for (Map row : loadcntrTypMisMatchList) {

					Row row1 = sizTypMsMhSheetLoad.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("stack_usage_id"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("container_no"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("curr_rotation"))).trim());
					
					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("customer"))).trim());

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
					
				}
				
				record = 2;//////reinitialized
				for (Map row : loadwghtMisMatchList) {

					Row row1 = weightMsMhSheetLoad.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("stack_usage_id"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("curr_rotation"))).trim());
					
					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("customer"))).trim());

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
					
				}
				
				record = 2;//////reinitialized
				for (Map row : loadsummary) {

					Row row1 = excelSheetSummaryLoad.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("stack_usage_id"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcount"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cmcount"))).trim());

					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("unmatchedcnt"))).trim());
					
					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("discharge_dt"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("mlo"))).trim());
					
				}

								
				//Load ENd//
					
			//}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setMergingStyle(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
		}
	}
	
	@Override
	public StackUsageResultBean deleteContainerInStackUsage(List<StackUsageBean> bean) {
		// TODO Auto-generated method stub
		return objStackCostDAO.deleteContainerInStackUsage(bean);
	}
	
	@Override
	public List<StackUsageBean> getPortNameList() {
		return objStackCostDAO.getPortNameList();
	}
	
	
	//TGX start//
	@Override
	public StackUsageResultBean tgxdiscr() {
		StackUsageResultBean rsbean = new StackUsageResultBean();
		try{
			rsbean = objStackCostDAO.tgxdiscr();
			//if(!rsbean.isSuccess() ){
				List<Map<String, Object>> rowsTGX = objStackCostDAO.getTgxTdlCntMoves();
				List<Map<String, Object>> tdlOnlyList = objStackCostDAO.getTgxTdlOnlyList();
				List<Map<String, Object>> cmOnlyListTGX = objStackCostDAO.getTgxCmOnlyList();
				List<Map<String, Object>> vslMisMatchListTGX = objStackCostDAO.getTgxVslMisMatchList();
				List<Map<String, Object>> cntrTypMisMatchListTGX = objStackCostDAO.getTgxCntrTypMisMatchList();
				List<Map<String, Object>> wghtMisMatchListTGX = objStackCostDAO.getTgxWghtMisMatchList();
				List<Map<String, Object>> summaryTGX = objStackCostDAO.getTgxTdlCntMovesSummary();
				if(rowsTGX!=null && !rowsTGX.isEmpty() ){
					excellExportTGX(rowsTGX,tdlOnlyList,cmOnlyListTGX,vslMisMatchListTGX,cntrTypMisMatchListTGX,wghtMisMatchListTGX,
							summaryTGX,
							ConfigurationProps.exportFilesPath);
				}
			//}else{
				
			//}
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsbean;
	}
	
	public void excellExportTGX(List<Map<String,Object>>  errorListTGX,List<Map<String,Object>> tdlOnlyListTGX,List<Map<String,Object>> cmOnlyListTGX,List<Map<String,Object>> vslMisMatchListTGX,List<Map<String,Object>> cntrTypMisMatchListTGX,List<Map<String,Object>> wghtMisMatchListTGX,
			List<Map<String,Object>> summaryTGX, 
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
			XSSFSheet excelSheetTGX = workbook.createSheet("TGX_TDLContainer Moves Check List");
			XSSFSheet tdlOnlySheetTGX = workbook.createSheet("TGX_TDL_Only_Container List");
			XSSFSheet cmOnlySheetTGX = workbook.createSheet("TGX_Container Moves Only List");
			XSSFSheet vslMsMhSheetTGX = workbook.createSheet("TGX_Vessel Mismatch List");
			XSSFSheet sizTypMsMhSheetTGX = workbook.createSheet("TGX_Cntr Size Type Mismatch List");
			XSSFSheet weightMsMhSheetTGX = workbook.createSheet("TGX_Weight Mismatch List");
			XSSFSheet excelSheetSummaryTGX = workbook.createSheet("TDL_TGX_Container Moves summary");

			// set main header
			setExcelMainHeaderTGX(excelSheetTGX,tdlOnlySheetTGX,cmOnlySheetTGX,vslMsMhSheetTGX,sizTypMsMhSheetTGX,weightMsMhSheetTGX,
					excelSheetSummaryTGX, 
					my_style, my_style4);

			// set header
			setExcelHeaderTGX(excelSheetTGX,tdlOnlySheetTGX,cmOnlySheetTGX,vslMsMhSheetTGX,sizTypMsMhSheetTGX,weightMsMhSheetTGX,
					excelSheetSummaryTGX, 
					my_style5);

			// set Data
			setExcelRowsTGX(workbook, excelSheetTGX,tdlOnlySheetTGX,cmOnlySheetTGX,vslMsMhSheetTGX,sizTypMsMhSheetTGX,weightMsMhSheetTGX,
					excelSheetSummaryTGX, 
					errorListTGX,tdlOnlyListTGX,cmOnlyListTGX,vslMisMatchListTGX,cntrTypMisMatchListTGX,wghtMisMatchListTGX,
					summaryTGX,
					my_style2, my_style3, my_style4, my_style5, my_style6,
					my_style7, my_style8,my_style9, my_style10, my_style11);
	
			// export excell
			writeExcelTGX(workbook, exportFilesPath,"tgxdiscrepancycheck");

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}
	
	
	private void setExcelMainHeaderTGX(XSSFSheet excelSheetTGX,XSSFSheet tdlOnlySheetTGX,XSSFSheet cmOnlySheetTGX,XSSFSheet vslMsMhSheetTGX,XSSFSheet sizTypMsMhSheetTGX,XSSFSheet weightMsMhSheetTGX,
			XSSFSheet excelSheetSummaryTGX,
			XSSFCellStyle my_style
			, XSSFCellStyle my_style4) {
		Row row = excelSheetTGX.createRow((short) 0);
		row.setHeight((short) 600);
		excelSheetTGX.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
															
				0, // last row (0-based)
				0, // first column (0-based)
				9 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("TGX_TDL_Container Moves Check List");
		cell.setCellStyle(my_style);
		setMergingStyle(row, my_style, 1, 1);
		
		///////second sheet//////
		Row rowshtdl = tdlOnlySheetTGX.createRow((short) 0);
		rowshtdl.setHeight((short) 600);
		tdlOnlySheetTGX.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
																
				0, // last row (0-based)
				0, // first column (0-based)
				9 // last column (0-based)
		));

			Cell cellshtdl = rowshtdl.createCell((short) 0);
			cellshtdl.setCellValue("TGX TDL Summary");
			cellshtdl.setCellStyle(my_style);
			setMergingStyle(rowshtdl, my_style, 1, 1);
			
		///////third sheet//////
		Row rowshcm = cmOnlySheetTGX.createRow((short) 0);
		rowshcm.setHeight((short) 600);
		cmOnlySheetTGX.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				6 // last column (0-based)
				));

		Cell cellshcm = rowshcm.createCell((short) 0);
		cellshcm.setCellValue(" TGX Container Moves Summary");
		cellshcm.setCellStyle(my_style);
		setMergingStyle(rowshcm, my_style, 1, 1);
					
				///////fourth sheet//////
		Row rowshvslsm = vslMsMhSheetTGX.createRow((short) 0);
		rowshvslsm.setHeight((short) 600);
		vslMsMhSheetTGX.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				5 // last column (0-based)
				));

		Cell cellshvslsm = rowshvslsm.createCell((short) 0);
		cellshvslsm.setCellValue("TGX Vessel Mismatch List");
		cellshvslsm.setCellStyle(my_style);
		setMergingStyle(rowshvslsm, my_style, 1, 1);
					
				///////fifth sheet//////
		Row rowshcntrsm = sizTypMsMhSheetTGX.createRow((short) 0);
		rowshcntrsm.setHeight((short) 600);
		sizTypMsMhSheetTGX.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				9 // last column (0-based)
				));

		Cell cellcntrsm = rowshcntrsm.createCell((short) 0);
		cellcntrsm.setCellValue("TGX Container Type_Size  Mismatch List");
		cellcntrsm.setCellStyle(my_style);
		setMergingStyle(rowshcntrsm, my_style, 1, 1);
					
					
				///////sixth sheet//////
		Row rowshwgt = weightMsMhSheetTGX.createRow((short) 0);
		rowshwgt.setHeight((short) 600);
		weightMsMhSheetTGX.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)

				0, // last row (0-based)
				0, // first column (0-based)
				8 // last column (0-based)
				));

		Cell cellwgt = rowshwgt.createCell((short) 0);
		cellwgt.setCellValue("TGX Container Weight  Mismatch List");
		cellwgt.setCellStyle(my_style);
		setMergingStyle(rowshwgt, my_style, 1, 1);
		
		///////summary sheet//////
		Row rowshsm = excelSheetSummaryTGX.createRow((short) 0);
		rowshsm.setHeight((short) 600);
		excelSheetSummaryTGX.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
															
				0, // last row (0-based)
				0, // first column (0-based)
				13 // last column (0-based)
		));

		Cell cellshsm = rowshsm.createCell((short) 0);
		cellshsm.setCellValue("TDL_TGX_Container Moves Summary");
		cellshsm.setCellStyle(my_style);
		setMergingStyle(rowshsm, my_style, 1, 1);
	}
	
	private void setExcelHeaderTGX(XSSFSheet excelSheetTGX,XSSFSheet tdlOnlySheetTGX,XSSFSheet cmOnlySheetTGX,XSSFSheet vslMsMhSheetTGX,XSSFSheet sizTypMsMhSheetTGX,XSSFSheet weightMsMhSheetTGX,
			XSSFSheet  excelSheetSummaryTGX, 
			XSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheetTGX.createRow((short) 1);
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
			excelSheetTGX.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));

			//////tdl alone count.///////////
			Row rowshsm = tdlOnlySheetTGX.createRow((short) 1);
			tdlOnlySheetTGX.createFreezePane(0, 2);
			rowshsm.setHeight((short) 350);

			Cell cellshsm = rowshsm.createCell((short) 0);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Line Code");
			tdlOnlySheetTGX.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cellshsm = rowshsm.createCell((short) 1);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Rotation No.");
			tdlOnlySheetTGX.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 2);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Container No.");
			tdlOnlySheetTGX.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 3);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Customer");
			tdlOnlySheetTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 4);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Type");
			tdlOnlySheetTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 5);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("POL");
			tdlOnlySheetTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 6);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("POD");
			tdlOnlySheetTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 7);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("F/E");
			tdlOnlySheetTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 8);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Weight");
			tdlOnlySheetTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm = rowshsm.createCell((short) 9);
			cellshsm.setCellStyle(my_style1);
			cellshsm.setCellValue("Voyage");
			tdlOnlySheetTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			/////////container move count////////////////
			Row rowshcntr = cmOnlySheetTGX.createRow((short) 1);
			cmOnlySheetTGX.createFreezePane(0, 2);
			rowshcntr.setHeight((short) 350);

			Cell cellshcntr = rowshcntr.createCell((short) 0);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Rotation No.");
			cmOnlySheetTGX.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 1);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Container No.");
			cmOnlySheetTGX.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 2);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Type");
			cmOnlySheetTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 3);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("POL");
			cmOnlySheetTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 4);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("POD");
			cmOnlySheetTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 5);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("F/E");
			cmOnlySheetTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshcntr = rowshcntr.createCell((short) 6);
			cellshcntr.setCellStyle(my_style1);
			cellshcntr.setCellValue("Weight");
			cmOnlySheetTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			////////////////////vessel mismatch//////////
			Row rowshvsl = vslMsMhSheetTGX.createRow((short) 1);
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
			vslMsMhSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			/////////container mismatch/////////
			Row rowshcnt = sizTypMsMhSheetTGX.createRow((short) 1);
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
			sizTypMsMhSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			////////weight mismatch///////////////////
			Row rowshwt = weightMsMhSheetTGX.createRow((short) 1);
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
			weightMsMhSheetTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			///////summary sheet/////////
			Row rowshsm1 = excelSheetSummaryTGX.createRow((short) 1);
			excelSheetSummaryTGX.createFreezePane(0, 2);
			rowshsm1.setHeight((short) 350);

			Cell cellshsm1 = rowshsm1.createCell((short) 0);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Line Code");
			excelSheetSummaryTGX.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


			cellshsm1 = rowshsm1.createCell((short) 1);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Voyage");
			excelSheetSummaryTGX.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 2);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Discharge Rotation");
			excelSheetSummaryTGX.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 3);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Berth Date");
			excelSheetSummaryTGX.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 4);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Sail Date");
			excelSheetSummaryTGX.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 5);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Customer");
			excelSheetSummaryTGX.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 6);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("TDL Discharge");
			excelSheetSummaryTGX.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 7);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Move Discharge");
			excelSheetSummaryTGX.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 8);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Discharge Weight");
			excelSheetSummaryTGX.setColumnWidth(8, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 9);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Load Rotation");
			excelSheetSummaryTGX.setColumnWidth(9, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 10);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Customer");
			excelSheetSummaryTGX.setColumnWidth(10, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 11);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("TDL Load");
			excelSheetSummaryTGX.setColumnWidth(11, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 12);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Move Load");
			excelSheetSummaryTGX.setColumnWidth(12, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cellshsm1 = rowshsm1.createCell((short) 13);
			cellshsm1.setCellStyle(my_style1);
			cellshsm1.setCellValue("Load Weight");
			excelSheetSummaryTGX.setColumnWidth(13, (short) ((30 * 7) / ((double) 1 / 20)));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelRowsTGX(XSSFWorkbook workbook, XSSFSheet excelSheetTGX, XSSFSheet tdlOnlySheetTGX, XSSFSheet cmOnlySheetTGX, XSSFSheet vslMsMhSheetTGX, XSSFSheet sizTypMsMhSheetTGX, 
			XSSFSheet weightMsMhSheetTGX,
			XSSFSheet excelSheetSummaryTGX,
			List<Map<String,Object>>  list,List<Map<String,Object>> tdlOnlyListTGX,
			List<Map<String,Object>> cmOnlyListTGX,List<Map<String,Object>> vslMisMatchListTGX,List<Map<String,Object>> cntrTypMisMatchListTGX,List<Map<String,Object>> wghtMisMatchListTGX,
			List<Map<String,Object>>  summaryTGX,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5,
			XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8, XSSFCellStyle my_style9,XSSFCellStyle my_style10,XSSFCellStyle my_style11) {
		int record = 2, sno = 1;
		try {

			//for (ThcAtUqrBean objLeaseAgreementReportBean1 : SearchList(bean)) {

				for (Map row : list) {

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

				}
				
				record = 2;//////reinitialized
				for (Map row : tdlOnlyListTGX) {

					Row row1 = tdlOnlySheetTGX.createRow((short) record++);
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
					
					cell1.setCellStyle(my_style4);
					cell1 = row1.createCell((short) 4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("iso_code"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POL"))).trim());
					
					cell1 = row1.createCell((short) 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD"))).trim());
				
					cell1 = row1.createCell((short) 7);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cntrtype"))).trim());
					
					cell1 = row1.createCell((short) 8);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("total_weight"))).trim());
					
					cell1 = row1.createCell((short) 9);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("agent_voyage_number"))).trim());
				}
				
				
				record = 2;//////reinitialized
				for (Map row : cmOnlyListTGX) {

					Row row1 = cmOnlySheetTGX.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("container_no"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("size"))).trim());

					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pol"))).trim());
					
					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pod"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cont_type"))).trim());
					
					cell1 = row1.createCell((short) 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("weight"))).trim());
					
					cell1 = row1.createCell((short) 7);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("agent_voyage_number"))).trim());
					
				}
				
				record = 2;//////reinitialized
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
					
				}
				
				record = 2;//////reinitialized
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
					
				}
				
				record = 2;//////reinitialized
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
					
				}
				
				record = 2;//////reinitialized
				for (Map row : summaryTGX) {

					Row row1 = excelSheetSummaryTGX.createRow((short) record++);
					row1.setHeight((short) 350);
					
					Cell cell1 = row1.createCell((short) 0);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("dischargeLine"))).trim());

					cell1 = row1.createCell((short) 1);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("dischargeexvoyage"))).trim());

					cell1 = row1.createCell((short) 2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation_number"))).trim());

					cell1 = row1.createCell((short) 3);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("berthed"))).trim());
					
					cell1 = row1.createCell((short) 4);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("sailed"))).trim());
					
					cell1 = row1.createCell((short) 5);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("dischargemlo"))).trim());
					
					cell1 = row1.createCell((short) 6);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcount"))).trim());
					
					cell1 = row1.createCell((short) 7);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cmcount"))).trim());
					
					/*cell1 = row1.createCell((short) 8);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("dischargemlo"))).trim());*/
					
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
					
								
				}
			//}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void writeExcelTGX(XSSFWorkbook workbook, String filePath, String filePathName) {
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

	
	//TGX end//
	
	//TASS start//
		@Override
		public StackUsageResultBean tassdiscr() {
			StackUsageResultBean rsbean = new StackUsageResultBean();
			try{
				rsbean = objStackCostDAO.tassdiscr();
				//if(!rsbean.isSuccess() ){
					List<Map<String, Object>> rowsTASS = objStackCostDAO.getTassTdlCntMoves();
					List<Map<String, Object>> tdlOnlyList = objStackCostDAO.getTassTdlOnlyList();
					List<Map<String, Object>> cmOnlyListTASS = objStackCostDAO.getTassCmOnlyList();
					List<Map<String, Object>> vslMisMatchListTASS = objStackCostDAO.getTassVslMisMatchList();
					List<Map<String, Object>> cntrTypMisMatchListTASS = objStackCostDAO.getTassCntrTypMisMatchList();
					List<Map<String, Object>> wghtMisMatchListTASS = objStackCostDAO.getTassWghtMisMatchList();
					List<Map<String, Object>> summaryTASS = objStackCostDAO.getTassTdlCntMovesSummary();
					if(rowsTASS!=null && !rowsTASS.isEmpty() ){
						excellExportTASS(rowsTASS,tdlOnlyList,cmOnlyListTASS,vslMisMatchListTASS,cntrTypMisMatchListTASS,wghtMisMatchListTASS,
								summaryTASS,
								ConfigurationProps.exportFilesPath);
					}
				//}else{
					
				//}
			}catch(Exception e){
				e.printStackTrace();
			}
			return rsbean;
		}
		
		public void excellExportTASS(List<Map<String,Object>>  errorListTASS,List<Map<String,Object>> tdlOnlyListTASS,List<Map<String,Object>> cmOnlyListTASS,List<Map<String,Object>> vslMisMatchListTASS,List<Map<String,Object>> cntrTypMisMatchListTASS,List<Map<String,Object>> wghtMisMatchListTASS,
				List<Map<String,Object>> summaryTASS, 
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
				XSSFSheet excelSheetTASS = workbook.createSheet("TASS_TDLContainer Moves Check List");
				XSSFSheet tdlOnlySheetTASS = workbook.createSheet("TASS_TDL_Only_Container List");
				XSSFSheet cmOnlySheetTASS = workbook.createSheet("TASS_Container Moves Only List");
				XSSFSheet vslMsMhSheetTASS = workbook.createSheet("TASS_Vessel Mismatch List");
				XSSFSheet sizTypMsMhSheetTASS = workbook.createSheet("TASS_Cntr Size Type Mismatch List");
				XSSFSheet weightMsMhSheetTASS = workbook.createSheet("TASS_Weight Mismatch List");
				XSSFSheet excelSheetSummaryTASS = workbook.createSheet("TDL_TASS_Container Moves summary");

				// set main header
				setExcelMainHeaderTASS(excelSheetTASS,tdlOnlySheetTASS,cmOnlySheetTASS,vslMsMhSheetTASS,sizTypMsMhSheetTASS,weightMsMhSheetTASS,
						excelSheetSummaryTASS, 
						my_style, my_style4);

				// set header
				setExcelHeaderTASS(excelSheetTASS,tdlOnlySheetTASS,cmOnlySheetTASS,vslMsMhSheetTASS,sizTypMsMhSheetTASS,weightMsMhSheetTASS,
						excelSheetSummaryTASS, 
						my_style5);

				// set Data
				setExcelRowsTASS(workbook, excelSheetTASS,tdlOnlySheetTASS,cmOnlySheetTASS,vslMsMhSheetTASS,sizTypMsMhSheetTASS,weightMsMhSheetTASS,
						excelSheetSummaryTASS, 
						errorListTASS,tdlOnlyListTASS,cmOnlyListTASS,vslMisMatchListTASS,cntrTypMisMatchListTASS,wghtMisMatchListTASS,
						summaryTASS,
						my_style2, my_style3, my_style4, my_style5, my_style6,
						my_style7, my_style8,my_style9, my_style10, my_style11);
		
				// export excell
				writeExcelTASS(workbook, exportFilesPath,"tassdiscrepancycheck");

			} catch (Exception e) {
				e.printStackTrace();
			} finally {

			}
		}
		
		
		private void setExcelMainHeaderTASS(XSSFSheet excelSheetTASS,XSSFSheet tdlOnlySheetTASS,XSSFSheet cmOnlySheetTASS,XSSFSheet vslMsMhSheetTASS,XSSFSheet sizTypMsMhSheetTASS,XSSFSheet weightMsMhSheetTASS,
				XSSFSheet excelSheetSummaryTASS,
				XSSFCellStyle my_style
				, XSSFCellStyle my_style4) {
			Row row = excelSheetTASS.createRow((short) 0);
			row.setHeight((short) 600);
			excelSheetTASS.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
																
					0, // last row (0-based)
					0, // first column (0-based)
					9 // last column (0-based)
			));

			Cell cell = row.createCell((short) 0);
			cell.setCellValue("TASS_TDL_Container Moves Check List");
			cell.setCellStyle(my_style);
			setMergingStyle(row, my_style, 1, 1);
			
			///////second sheet//////
			Row rowshtdl = tdlOnlySheetTASS.createRow((short) 0);
			rowshtdl.setHeight((short) 600);
			tdlOnlySheetTASS.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
																	
					0, // last row (0-based)
					0, // first column (0-based)
					9 // last column (0-based)
			));

				Cell cellshtdl = rowshtdl.createCell((short) 0);
				cellshtdl.setCellValue("TASS TDL Summary");
				cellshtdl.setCellStyle(my_style);
				setMergingStyle(rowshtdl, my_style, 1, 1);
				
			///////third sheet//////
			Row rowshcm = cmOnlySheetTASS.createRow((short) 0);
			rowshcm.setHeight((short) 600);
			cmOnlySheetTASS.addMergedRegion(new CellRangeAddress(0, // first row
																		// (0-based)

					0, // last row (0-based)
					0, // first column (0-based)
					6 // last column (0-based)
					));

			Cell cellshcm = rowshcm.createCell((short) 0);
			cellshcm.setCellValue(" TASS Container Moves Summary");
			cellshcm.setCellStyle(my_style);
			setMergingStyle(rowshcm, my_style, 1, 1);
						
					///////fourth sheet//////
			Row rowshvslsm = vslMsMhSheetTASS.createRow((short) 0);
			rowshvslsm.setHeight((short) 600);
			vslMsMhSheetTASS.addMergedRegion(new CellRangeAddress(0, // first row
																		// (0-based)

					0, // last row (0-based)
					0, // first column (0-based)
					5 // last column (0-based)
					));

			Cell cellshvslsm = rowshvslsm.createCell((short) 0);
			cellshvslsm.setCellValue("TASS Vessel Mismatch List");
			cellshvslsm.setCellStyle(my_style);
			setMergingStyle(rowshvslsm, my_style, 1, 1);
						
					///////fifth sheet//////
			Row rowshcntrsm = sizTypMsMhSheetTASS.createRow((short) 0);
			rowshcntrsm.setHeight((short) 600);
			sizTypMsMhSheetTASS.addMergedRegion(new CellRangeAddress(0, // first row
																		// (0-based)

					0, // last row (0-based)
					0, // first column (0-based)
					9 // last column (0-based)
					));

			Cell cellcntrsm = rowshcntrsm.createCell((short) 0);
			cellcntrsm.setCellValue("TASS Container Type_Size  Mismatch List");
			cellcntrsm.setCellStyle(my_style);
			setMergingStyle(rowshcntrsm, my_style, 1, 1);
						
						
					///////sixth sheet//////
			Row rowshwgt = weightMsMhSheetTASS.createRow((short) 0);
			rowshwgt.setHeight((short) 600);
			weightMsMhSheetTASS.addMergedRegion(new CellRangeAddress(0, // first row
																		// (0-based)

					0, // last row (0-based)
					0, // first column (0-based)
					8 // last column (0-based)
					));

			Cell cellwgt = rowshwgt.createCell((short) 0);
			cellwgt.setCellValue("TASS Container Weight  Mismatch List");
			cellwgt.setCellStyle(my_style);
			setMergingStyle(rowshwgt, my_style, 1, 1);
			
			///////summary sheet//////
			Row rowshsm = excelSheetSummaryTASS.createRow((short) 0);
			rowshsm.setHeight((short) 600);
			excelSheetSummaryTASS.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
																
					0, // last row (0-based)
					0, // first column (0-based)
					13 // last column (0-based)
			));

			Cell cellshsm = rowshsm.createCell((short) 0);
			cellshsm.setCellValue("TDL_TASS_Container Moves Summary");
			cellshsm.setCellStyle(my_style);
			setMergingStyle(rowshsm, my_style, 1, 1);
		}
		
		private void setExcelHeaderTASS(XSSFSheet excelSheetTASS,XSSFSheet tdlOnlySheetTASS,XSSFSheet cmOnlySheetTASS,XSSFSheet vslMsMhSheetTASS,XSSFSheet sizTypMsMhSheetTASS,XSSFSheet weightMsMhSheetTASS,
				XSSFSheet  excelSheetSummaryTASS, 
				XSSFCellStyle my_style1) {
			try {

				Row row1 = excelSheetTASS.createRow((short) 1);
				excelSheetTASS.createFreezePane(0, 2);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
	            cell1.setCellStyle(my_style1);
				cell1.setCellValue("Line Code");
				excelSheetTASS.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Customer");
				excelSheetTASS.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("POL");
				excelSheetTASS.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("POD");
				excelSheetTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Rotation No.");
				excelSheetTASS.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("TDL Container No.");
				excelSheetTASS.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
			
				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Container Move Rotation");
				excelSheetTASS.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
			
				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Container No.");
				excelSheetTASS.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Remarks");
				excelSheetTASS.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));

				//////tdl alone count.///////////
				Row rowshsm = tdlOnlySheetTASS.createRow((short) 1);
				tdlOnlySheetTASS.createFreezePane(0, 2);
				rowshsm.setHeight((short) 350);

				Cell cellshsm = rowshsm.createCell((short) 0);
				cellshsm.setCellStyle(my_style1);
				cellshsm.setCellValue("Line Code");
				tdlOnlySheetTASS.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


				cellshsm = rowshsm.createCell((short) 1);
				cellshsm.setCellStyle(my_style1);
				cellshsm.setCellValue("Rotation No.");
				tdlOnlySheetTASS.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm = rowshsm.createCell((short) 2);
				cellshsm.setCellStyle(my_style1);
				cellshsm.setCellValue("Container No.");
				tdlOnlySheetTASS.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm = rowshsm.createCell((short) 3);
				cellshsm.setCellStyle(my_style1);
				cellshsm.setCellValue("Customer");
				tdlOnlySheetTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm = rowshsm.createCell((short) 4);
				cellshsm.setCellStyle(my_style1);
				cellshsm.setCellValue("Type");
				tdlOnlySheetTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm = rowshsm.createCell((short) 5);
				cellshsm.setCellStyle(my_style1);
				cellshsm.setCellValue("POL");
				tdlOnlySheetTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm = rowshsm.createCell((short) 6);
				cellshsm.setCellStyle(my_style1);
				cellshsm.setCellValue("POD");
				tdlOnlySheetTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm = rowshsm.createCell((short) 7);
				cellshsm.setCellStyle(my_style1);
				cellshsm.setCellValue("F/E");
				tdlOnlySheetTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm = rowshsm.createCell((short) 8);
				cellshsm.setCellStyle(my_style1);
				cellshsm.setCellValue("Weight");
				tdlOnlySheetTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm = rowshsm.createCell((short) 9);
				cellshsm.setCellStyle(my_style1);
				cellshsm.setCellValue("Voyage");
				tdlOnlySheetTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				/////////container move count////////////////
				Row rowshcntr = cmOnlySheetTASS.createRow((short) 1);
				cmOnlySheetTASS.createFreezePane(0, 2);
				rowshcntr.setHeight((short) 350);

				Cell cellshcntr = rowshcntr.createCell((short) 0);
				cellshcntr.setCellStyle(my_style1);
				cellshcntr.setCellValue("Rotation No.");
				cmOnlySheetTASS.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshcntr = rowshcntr.createCell((short) 1);
				cellshcntr.setCellStyle(my_style1);
				cellshcntr.setCellValue("Container No.");
				cmOnlySheetTASS.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshcntr = rowshcntr.createCell((short) 2);
				cellshcntr.setCellStyle(my_style1);
				cellshcntr.setCellValue("Type");
				cmOnlySheetTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshcntr = rowshcntr.createCell((short) 3);
				cellshcntr.setCellStyle(my_style1);
				cellshcntr.setCellValue("POL");
				cmOnlySheetTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshcntr = rowshcntr.createCell((short) 4);
				cellshcntr.setCellStyle(my_style1);
				cellshcntr.setCellValue("POD");
				cmOnlySheetTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshcntr = rowshcntr.createCell((short) 5);
				cellshcntr.setCellStyle(my_style1);
				cellshcntr.setCellValue("F/E");
				cmOnlySheetTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshcntr = rowshcntr.createCell((short) 6);
				cellshcntr.setCellStyle(my_style1);
				cellshcntr.setCellValue("Weight");
				cmOnlySheetTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				////////////////////vessel mismatch//////////
				Row rowshvsl = vslMsMhSheetTASS.createRow((short) 1);
				vslMsMhSheetTASS.createFreezePane(0, 2);
				rowshvsl.setHeight((short) 350);

				Cell cellshvsl = rowshvsl.createCell((short) 0);
				cellshvsl.setCellStyle(my_style1);
				cellshvsl.setCellValue("Line Code");
				vslMsMhSheetTASS.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));

				cellshvsl = rowshvsl.createCell((short) 1);
				cellshvsl.setCellStyle(my_style1);
				cellshvsl.setCellValue("Rotation No.");
				vslMsMhSheetTASS.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshvsl = rowshvsl.createCell((short) 2);
				cellshvsl.setCellStyle(my_style1);
				cellshvsl.setCellValue("Container No.");
				vslMsMhSheetTASS.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshvsl = rowshvsl.createCell((short) 3);
				cellshvsl.setCellStyle(my_style1);
				cellshvsl.setCellValue("Customer");
				vslMsMhSheetTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshvsl = rowshvsl.createCell((short) 4);
				cellshvsl.setCellStyle(my_style1);
				cellshvsl.setCellValue("TDL Vessel");
				vslMsMhSheetTASS.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshvsl = rowshvsl.createCell((short) 5);
				cellshvsl.setCellStyle(my_style1);
				cellshvsl.setCellValue("CM Vessel");
				vslMsMhSheetTASS.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
				
				
				/////////container mismatch/////////
				Row rowshcnt = sizTypMsMhSheetTASS.createRow((short) 1);
				sizTypMsMhSheetTASS.createFreezePane(0, 2);
				rowshcnt.setHeight((short) 350);

				Cell cellshcnt = rowshcnt.createCell((short) 0);
				cellshcnt.setCellStyle(my_style1);
				cellshcnt.setCellValue("Line Code");
				sizTypMsMhSheetTASS.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


				cellshcnt = rowshcnt.createCell((short) 1);
				cellshcnt.setCellStyle(my_style1);
				cellshcnt.setCellValue("Rotation No.");
				sizTypMsMhSheetTASS.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshcnt = rowshcnt.createCell((short) 2);
				cellshcnt.setCellStyle(my_style1);
				cellshcnt.setCellValue("Container No.");
				sizTypMsMhSheetTASS.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshcnt = rowshcnt.createCell((short) 3);
				cellshcnt.setCellStyle(my_style1);
				cellshcnt.setCellValue("Customer");
				sizTypMsMhSheetTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshcnt = rowshcnt.createCell((short) 4);
				cellshcnt.setCellStyle(my_style1);
				cellshcnt.setCellValue("TDL Type");
				sizTypMsMhSheetTASS.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshcnt = rowshcnt.createCell((short) 5);
				cellshcnt.setCellStyle(my_style1);
				cellshcnt.setCellValue("CM Type");
				sizTypMsMhSheetTASS.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshcnt = rowshcnt.createCell((short) 6);
				cellshcnt.setCellStyle(my_style1);
				cellshcnt.setCellValue("TDL Size");
				sizTypMsMhSheetTASS.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshcnt = rowshcnt.createCell((short) 7);
				cellshcnt.setCellStyle(my_style1);
				cellshcnt.setCellValue("CM Size");
				sizTypMsMhSheetTASS.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshcnt = rowshcnt.createCell((short) 8);
				cellshcnt.setCellStyle(my_style1);
				cellshcnt.setCellValue("Weight");
				sizTypMsMhSheetTASS.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshcnt = rowshcnt.createCell((short) 9);
				cellshcnt.setCellStyle(my_style1);
				cellshcnt.setCellValue("Voyage");
				sizTypMsMhSheetTASS.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
				
				////////weight mismatch///////////////////
				Row rowshwt = weightMsMhSheetTASS.createRow((short) 1);
				weightMsMhSheetTASS.createFreezePane(0, 2);
				rowshwt.setHeight((short) 350);

				Cell cellshwt = rowshwt.createCell((short) 0);
				cellshwt.setCellStyle(my_style1);
				cellshwt.setCellValue("Line Code");
				weightMsMhSheetTASS.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


				cellshwt = rowshwt.createCell((short) 1);
				cellshwt.setCellStyle(my_style1);
				cellshwt.setCellValue("Rotation No.");
				weightMsMhSheetTASS.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshwt = rowshwt.createCell((short) 2);
				cellshwt.setCellStyle(my_style1);
				cellshwt.setCellValue("Container No.");
				weightMsMhSheetTASS.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshwt = rowshwt.createCell((short) 3);
				cellshwt.setCellStyle(my_style1);
				cellshwt.setCellValue("Customer");
				weightMsMhSheetTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshwt = rowshwt.createCell((short) 4);
				cellshwt.setCellStyle(my_style1);
				cellshwt.setCellValue("TDL Weight");
				weightMsMhSheetTASS.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshwt = rowshwt.createCell((short) 5);
				cellshwt.setCellStyle(my_style1);
				cellshwt.setCellValue("CM Weight");
				weightMsMhSheetTASS.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshwt = rowshwt.createCell((short) 6);
				cellshwt.setCellStyle(my_style1);
				cellshwt.setCellValue("Type");
				weightMsMhSheetTASS.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshwt = rowshwt.createCell((short) 7);
				cellshwt.setCellStyle(my_style1);
				cellshwt.setCellValue("F/E");
				weightMsMhSheetTASS.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshwt = rowshwt.createCell((short) 8);
				cellshwt.setCellStyle(my_style1);
				cellshwt.setCellValue("Voyage");
				weightMsMhSheetTASS.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
				
				///////summary sheet/////////
				Row rowshsm1 = excelSheetSummaryTASS.createRow((short) 1);
				excelSheetSummaryTASS.createFreezePane(0, 2);
				rowshsm1.setHeight((short) 350);

				Cell cellshsm1 = rowshsm1.createCell((short) 0);
				cellshsm1.setCellStyle(my_style1);
				cellshsm1.setCellValue("Line Code");
				excelSheetSummaryTASS.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));


				cellshsm1 = rowshsm1.createCell((short) 1);
				cellshsm1.setCellStyle(my_style1);
				cellshsm1.setCellValue("Voyage");
				excelSheetSummaryTASS.setColumnWidth(1, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm1 = rowshsm1.createCell((short) 2);
				cellshsm1.setCellStyle(my_style1);
				cellshsm1.setCellValue("Discharge Rotation");
				excelSheetSummaryTASS.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm1 = rowshsm1.createCell((short) 3);
				cellshsm1.setCellStyle(my_style1);
				cellshsm1.setCellValue("Berth Date");
				excelSheetSummaryTASS.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm1 = rowshsm1.createCell((short) 4);
				cellshsm1.setCellStyle(my_style1);
				cellshsm1.setCellValue("Sail Date");
				excelSheetSummaryTASS.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm1 = rowshsm1.createCell((short) 5);
				cellshsm1.setCellStyle(my_style1);
				cellshsm1.setCellValue("Customer");
				excelSheetSummaryTASS.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm1 = rowshsm1.createCell((short) 6);
				cellshsm1.setCellStyle(my_style1);
				cellshsm1.setCellValue("TDL Discharge");
				excelSheetSummaryTASS.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm1 = rowshsm1.createCell((short) 7);
				cellshsm1.setCellStyle(my_style1);
				cellshsm1.setCellValue("Move Discharge");
				excelSheetSummaryTASS.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm1 = rowshsm1.createCell((short) 8);
				cellshsm1.setCellStyle(my_style1);
				cellshsm1.setCellValue("Discharge Weight");
				excelSheetSummaryTASS.setColumnWidth(8, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm1 = rowshsm1.createCell((short) 9);
				cellshsm1.setCellStyle(my_style1);
				cellshsm1.setCellValue("Load Rotation");
				excelSheetSummaryTASS.setColumnWidth(9, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm1 = rowshsm1.createCell((short) 10);
				cellshsm1.setCellStyle(my_style1);
				cellshsm1.setCellValue("Customer");
				excelSheetSummaryTASS.setColumnWidth(10, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm1 = rowshsm1.createCell((short) 11);
				cellshsm1.setCellStyle(my_style1);
				cellshsm1.setCellValue("TDL Load");
				excelSheetSummaryTASS.setColumnWidth(11, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm1 = rowshsm1.createCell((short) 12);
				cellshsm1.setCellStyle(my_style1);
				cellshsm1.setCellValue("Move Load");
				excelSheetSummaryTASS.setColumnWidth(12, (short) ((30 * 7) / ((double) 1 / 20)));
				
				cellshsm1 = rowshsm1.createCell((short) 13);
				cellshsm1.setCellStyle(my_style1);
				cellshsm1.setCellValue("Load Weight");
				excelSheetSummaryTASS.setColumnWidth(13, (short) ((30 * 7) / ((double) 1 / 20)));
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		private void setExcelRowsTASS(XSSFWorkbook workbook, XSSFSheet excelSheetTASS, XSSFSheet tdlOnlySheetTASS, XSSFSheet cmOnlySheetTASS, XSSFSheet vslMsMhSheetTASS, XSSFSheet sizTypMsMhSheetTASS, 
				XSSFSheet weightMsMhSheetTASS,
				XSSFSheet excelSheetSummaryTASS,
				List<Map<String,Object>>  list,List<Map<String,Object>> tdlOnlyListTASS,
				List<Map<String,Object>> cmOnlyListTASS,List<Map<String,Object>> vslMisMatchListTASS,List<Map<String,Object>> cntrTypMisMatchListTASS,List<Map<String,Object>> wghtMisMatchListTASS,
				List<Map<String,Object>>  summaryTASS,
				XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5,
				XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8, XSSFCellStyle my_style9,XSSFCellStyle my_style10,XSSFCellStyle my_style11) {
			int record = 2, sno = 1;
			try {

				//for (ThcAtUqrBean objLeaseAgreementReportBean1 : SearchList(bean)) {

					for (Map row : list) {

						Row row1 = excelSheetTASS.createRow((short) record++);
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

					}
					
					record = 2;//////reinitialized
					for (Map row : tdlOnlyListTASS) {

						Row row1 = tdlOnlySheetTASS.createRow((short) record++);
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
						
						cell1.setCellStyle(my_style4);
						cell1 = row1.createCell((short) 4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("iso_code"))).trim());
						
						cell1 = row1.createCell((short) 5);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POL"))).trim());
						
						cell1 = row1.createCell((short) 6);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("POD"))).trim());
					
						cell1 = row1.createCell((short) 7);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cntrtype"))).trim());
						
						cell1 = row1.createCell((short) 8);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("total_weight"))).trim());
						
						cell1 = row1.createCell((short) 9);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("agent_voyage_number"))).trim());
					}
					
					
					record = 2;//////reinitialized
					for (Map row : cmOnlyListTASS) {

						Row row1 = cmOnlySheetTASS.createRow((short) record++);
						row1.setHeight((short) 350);
						
						Cell cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation"))).trim());

						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("container_no"))).trim());

						cell1 = row1.createCell((short) 2);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("size"))).trim());

						cell1 = row1.createCell((short) 3);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pol"))).trim());
						
						cell1 = row1.createCell((short) 4);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("pod"))).trim());
						
						cell1 = row1.createCell((short) 5);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cont_type"))).trim());
						
						cell1 = row1.createCell((short) 6);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("weight"))).trim());
						
						cell1 = row1.createCell((short) 7);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("agent_voyage_number"))).trim());
						
					}
					
					record = 2;//////reinitialized
					for (Map row : vslMisMatchListTASS) {

						Row row1 = vslMsMhSheetTASS.createRow((short) record++);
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
						
					}
					
					record = 2;//////reinitialized
					for (Map row : cntrTypMisMatchListTASS) {

						Row row1 = sizTypMsMhSheetTASS.createRow((short) record++);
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
						
					}
					
					record = 2;//////reinitialized
					for (Map row : wghtMisMatchListTASS) {

						Row row1 = weightMsMhSheetTASS.createRow((short) record++);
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
						
					}
					
					record = 2;//////reinitialized
					for (Map row : summaryTASS) {

						Row row1 = excelSheetSummaryTASS.createRow((short) record++);
						row1.setHeight((short) 350);
						
						Cell cell1 = row1.createCell((short) 0);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("dischargeLine"))).trim());

						cell1 = row1.createCell((short) 1);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("dischargeexvoyage"))).trim());

						cell1 = row1.createCell((short) 2);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("rotation_number"))).trim());

						cell1 = row1.createCell((short) 3);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("berthed"))).trim());
						
						cell1 = row1.createCell((short) 4);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("sailed"))).trim());
						
						cell1 = row1.createCell((short) 5);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("dischargemlo"))).trim());
						
						cell1 = row1.createCell((short) 6);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("tdlcount"))).trim());
						
						cell1 = row1.createCell((short) 7);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("cmcount"))).trim());
						
						/*cell1 = row1.createCell((short) 8);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(CommonExcelUtils.checkEmptyString(String.valueOf(row.get("dischargemlo"))).trim());*/
						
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
						
									
					}
				//}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
		private void writeExcelTASS(XSSFWorkbook workbook, String filePath, String filePathName) {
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

		
		//TASS end//
}
