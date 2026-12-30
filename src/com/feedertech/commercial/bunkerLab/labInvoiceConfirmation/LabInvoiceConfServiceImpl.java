package com.feedertech.commercial.bunkerLab.labInvoiceConfirmation;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CustomException;

@Service
public class LabInvoiceConfServiceImpl implements LabInvoiceConfService {
	
	@Autowired
	LabInvoiceConfDAO labInvoiceConfDAO ;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<LabInvoiceConfBean> getTenderList() throws Exception {
		// TODO Auto-generated method stub
		return labInvoiceConfDAO.getTenderList();
	}

	@Override
	public boolean saveremarks(LabInvoiceConfResultBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		// TODO Auto-generated method stub
		return labInvoiceConfDAO.saveremarks(objSOACustomerBean,request,response);
	}

	@Override
	public List<LabInvoiceConfBean> getTenderList1(LabInvoiceConfBean labInvoiceConfBean) throws Exception {
		// TODO Auto-generated method stub
		return labInvoiceConfDAO.getTenderList1(labInvoiceConfBean);
	}

	@Override
	public LabInvoiceConfBean addTender(LabInvoiceConfBean labInvoiceConfBean, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return labInvoiceConfDAO.addTender(labInvoiceConfBean,userId);
	}

	@Override
	public LabInvoiceConfResultBean getTenderCalendar(String bunkerCode) {
		// TODO Auto-generated method stub
		return labInvoiceConfDAO.getTenderCalendar(bunkerCode);
	}

	@Override
	public LabInvoiceConfResultBean getTender(String tenderCalendarId) {
		// TODO Auto-generated method stub
		return labInvoiceConfDAO.getTender(tenderCalendarId);
	}

	@Override
	public LabInvoiceConfBean updateTenderCalendar(LabInvoiceConfBean LabInvoiceConfBean, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return labInvoiceConfDAO.updateTenderCalendar(LabInvoiceConfBean,userId);
	}

	@Override
	public LabInvoiceConfBean deleteTenderCalendar(String tenderCalendarId) {
		// TODO Auto-generated method stub
		return labInvoiceConfDAO.deleteTenderCalendar(tenderCalendarId);
	}

	@Override
	public List<CommonUtilityBean> getSurveyor(String port) {
		// TODO Auto-generated method stub
		return labInvoiceConfDAO.getSurveyor(port);
	}

	@Override
	public List<CommonUtilityBean> getVendorFee(String vendor, String type) {
		// TODO Auto-generated method stub
		return labInvoiceConfDAO.getVendorFee(vendor,type);
	}

	@Override
	public List<CommonUtilityBean> getSector(String vessel) {
		// TODO Auto-generated method stub
		return labInvoiceConfDAO.getSector(vessel);
	}

	@Override
	public void insertFiles(String vendorNo, String filename, String path) {
		// TODO Auto-generated method stub
		labInvoiceConfDAO.insertFiles(vendorNo,filename,path);
	}

	
	@Override
	public LabInvoiceConfResultBean getSupplierList() throws CustomException {
		// TODO Auto-generated method stub
		LabInvoiceConfResultBean resultbean = labInvoiceConfDAO.getSupplierList();
		
		return resultbean;
	}

	
	/*@Override
	public String excellexport(LabInvoiceConfBean objWholeData, String filepath, String fileNme) throws IOException {
		// TODO Auto-generated method stub
		return labInvoiceConfDAO.excellexport(objWholeData , filepath );
	}*/
	
	@Override
	public void excellexport(LabInvoiceConfResultBean objWholeData, String exportFilesPath, String fileNme) {
		
		
		String Formcode = "F3703";
		String Exporttype=".xlsx";
		String ExportName="LabInvoiceConfirmation";
		
		try {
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
			
			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 150);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			
			XSSFSheet excelsheet = workbook.createSheet("Lab Invoice Confirmation");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "LabInvoiceConfirmation";
			}
			writeExcel(workbook, exportFilesPath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
		private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
			try {
				int count = 0;
				Row row = excelsheet.createRow((short) 3);
				row.setHeight((short) 700);
				subHeaderStyle.setWrapText(true);

				Cell cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Survey Code");

				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Invoice No");

				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Vessel");

				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Voyage");

				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Port");

				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Vendor Date");

				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Vendor");

				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Lab Analysis Type");

				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Vendor Fee");

				cell = row.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("Bunker Confirmation Date");

			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	
	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, LabInvoiceConfResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
		List<LabInvoiceConfBean> bean = objWholeData.getlLabInvoiceConfBeanExcel();
		try {
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			// my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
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

			int rCount = 5;
			for (int i = 0; i < bean.size(); i++) {
				int count = 0;
				Row row = excelsheet.createRow((short) rCount);
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.get(i).getBunkerCode());
				System.out.println( bean.get(i).getBunkerCode());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.get(i).getInv());
				System.out.println( bean.get(i).getInv());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.get(i).getVessel());
				System.out.println( bean.get(i).getVessel());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.get(i).getVoyage());
				System.out.println( bean.get(i).getVoyage());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.get(i).getPort());
				System.out.println(bean.get(i).getPort());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.get(i).getVendorDate());
				System.out.println( bean.get(i).getVendorDate());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.get(i).getVendor());
				System.out.println( bean.get(i).getVendor());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.get(i).getType());
				System.out.println( bean.get(i).getType());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.get(i).getVendorFee());
				System.out.println( bean.get(i).getVendorFee());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(bean.get(i).getBunkerconfNumber());
				System.out.println( bean.get(i).getBunkerconfNumber());

				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("LabInvoiceConfirmation")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/LabInvoiceConfirmation.xlsx";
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
	
	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 12));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Lab Invoice Confirmation");

	}

	
	
	
	}
