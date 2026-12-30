package com.feedertech.salesmktg.stackcost;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.operations.transhipment.portCost.TSPortCostBean;

@Service
public class StackCostServiceImpl implements StackCostService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(StackCostServiceImpl.class);
	@Autowired
	StackCostDAO objStackCostDAO;

	@Override
	public List<StackCostBean> viewData(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return objStackCostDAO.viewData(limit, offset);
	}

	@Override
	public StackCostResultBean save(StackCostBean bean, String userId) throws Exception {
		// TODO Auto-generated method stub
		return objStackCostDAO.addStackCost(bean, userId);
	}

	@Override
	public List<StackCostBean> getcustomerList() {
		// TODO Auto-generated method stub
		return objStackCostDAO.getCustomerList();
	}

	@Override
	public StackCostBean editStackCost(String stackCostId) {
		// TODO Auto-generated method stub
		return objStackCostDAO.editStackCost(stackCostId);
	}

	@Override
	public boolean update(StackCostBean bean, String userId) {
		// TODO Auto-generated method stub
		return objStackCostDAO.updateStackCost(bean, userId);
	}

	@Override
	public StackCostResultBean delete(String stackCostId) {
		// TODO Auto-generated method stub
		return objStackCostDAO.delete(stackCostId);
	}
	
	
	@Override
	public void excellexport(String filepath, String fileNme) {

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
			XSSFSheet excelsheet = workbook.createSheet("CustomerMaster");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "STACK_COST_GFS";
			}
			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0,39));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("MARSALINER STACK COST");

	}
	
	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle) {
		TSPortCostBean objBean = new TSPortCostBean();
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

			List<Map<String, Object>> objrow = objStackCostDAO.generateExcelExport();
			for (Map rows : objrow) {

				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("stackcostid"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("customer"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("fromdate")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("todate")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("payer")));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("activitytype")));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("d20")));
			
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("d40")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("d45")));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("m20"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("m40")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("m45")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("r20")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("r40")));

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("OOG20")));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("OOG40")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("imco20")));
			
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("imco40")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("imco5120")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("imco5140"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("createddate")));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(String.valueOf(rows.get("createdby")));
				
				
				
				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 3);
			row.setHeight((short) 1000);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("STACK COST ID");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CUSTOMER");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FROM DATE");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TO DATE");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PAYER");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ACTIVITY TYPE");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO40");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO5.1_20");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO5.1_40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue( "CREATED DT");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CREATED BY");
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("STACK_COST_GFS")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/" + "STACK_COST_GFS.xlsx";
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

	@Transactional
	@Override
	public boolean deactivate(StackCostBean bean, String userId) {
		// TODO Auto-generated method stub
		return objStackCostDAO.deactivate(bean,userId);
	}

	@Override
	public void sendMail(StackCostBean bean, String userId) throws Exception {
		// TODO Auto-generated method stub
		Email email = new Email();
		String dateTime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(Calendar.getInstance().getTime());
		String from = "appsupport@marsaocean.com";
		List<StackCostBean> empDetails = objStackCostDAO.getMailId(userId);
		String emailids1 = empDetails.get(0).getEmailId();
		String[] ccMail = { "support@paragondynamics.in" };		
	    String[] to = getmailseparate(emailids1);
		
		email.setFromEmailAddress(from);
		email.setToEmailAddress(to);
		email.setCcEmailAddress(ccMail);
		
		StringBuffer sbq = new StringBuffer();
		String path = "";
		
		sbq.append("<html><body>");
		sbq.append("<div>Dear Team,</div><br><br>");
		sbq.append("<div style=\"width:100%\"> The Stack Cost has been deactivated details on the below: </div><br><br>");
		sbq.append(
				"<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%' >"
						+ "<TR style='background-color: green;'>"
						+ "<TD align='center' width='5%' height='22' ><FONT face=Verdana size=2><b>Stack Cost Id</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Customer</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Payer</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Valid From</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Valid To Confirmation No</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>D20</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>D40</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>D45</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>M20</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>M40</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>M45</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>R20</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>R40</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>RI20</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>RI40</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>OOG20</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>OOG40</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>IMCO20</font></td>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>IMCO40</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>IMCO5120</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>IMCO5140</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Deactivated By</b></font></TD>"
						+ "<TD align='center'  width='10%' height='22' ><FONT face=Verdana size=2><b>Deactivated Date</b></font></TD>"
						+ "</TR>");
		
		StackCostBean stackDetails = objStackCostDAO.editStackCost(bean.getStackCostId());
		List<StackCostBean> StackDet = new ArrayList<>();
		
		StackDet.add(stackDetails);
		String mlo = objStackCostDAO.getText(StackDet.get(0).getMlo());
		String payer = objStackCostDAO.getText(StackDet.get(0).getPayer()) ;
		
		for(StackCostBean objBean : StackDet ) {
			sbq.append("<TR><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
					+ objBean.getStackCostId()
					+ "</font></TD><TD align='center'  width='15%' height='22'> <FONT face=Verdana size=2>"
					+ mlo
					+ "</font></TD><TD align='center'  width='15%' height='22'> <FONT face=Verdana size=2>"
					+ payer
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
					+ objBean.getValidfrom()
					+ "</font></TD><TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>"
					+ objBean.getValidto()
					
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ objBean.getD20()
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ objBean.getD40()
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ objBean.getD45()
					
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ objBean.getM20()
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ objBean.getM40()
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ objBean.getM45()
					
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ objBean.getR20()
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ objBean.getR40()
					
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ objBean.getRi20()
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ objBean.getRi40()
					
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ objBean.getOog20()
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ objBean.getOog40()
					
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ objBean.getImco20()
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ objBean.getImco40()
					
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ objBean.getImco5120()
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ objBean.getImco5140()
					
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ empDetails.get(0).getCreatedBy()
					+ "</font></TD><TD align='center'  width='10%' height='15'> <FONT face=Verdana size=2>"
					+ dateTime
					
					 + "</font></TD></TR>");
			
		}

		sbq.append("</TABLE></body></html>");
		email.setBodyHtml(sbq.toString());
		email.setSubject( bean.getStackCostId() + "  Stack Cost deactivated  " + " by " + empDetails.get(0).getCreatedBy() + " on " +  dateTime);

		MailUtility.sendMail(email, path);
	}
	
	private String[] getmailseparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}
	
	
}
