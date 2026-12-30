package com.feedertech.operation.report.transcontainerReport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;

import jxl.write.WritableWorkbook;
import jxl.write.WriteException;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogService;
import com.feedertech.common.model.CommonUtilityBean;

@Transactional
@Service
public class TransContainerDetailsServiceImpl implements TransContainerDetailsService {

	@Autowired
	TransContainerDetailsDAO objTransContainerDetailsDAO;

	@Autowired
	ExportLogService exportLogService;

	@Override
	public List<CommonUtilityBean> getVessel() {
		return objTransContainerDetailsDAO.getVessel();
	}

	@Override
	public List<CommonUtilityBean> getVoyage(String vessel) {
		return objTransContainerDetailsDAO.getVoyage(vessel);
	}

	@Override
	public List<CommonUtilityBean> getVoyagePort(String voyage) {
		return objTransContainerDetailsDAO.getVoyagePort(voyage);
	}

	@Override
	public List<TransContainerDetailsBean> getData(TransContainerDetailsBean bean) {
		return objTransContainerDetailsDAO.getData(bean);
	}
	@Override
	public void getTransVolumeReport(TransContainerDetailsBean details, String filepath, String fileNme) {
		
		
		String Formcode = "F3494";
		String Exporttype=".xls";
		String ExportName="T/S volume report";

	
		try {
			List<TransVolumeReportBean> list=objTransContainerDetailsDAO.getTransVolumeReport(details);
			if (list.size() == 0) {
				TransVolumeReportBean lbean=new TransVolumeReportBean();
				list.add(lbean);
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
					List<String> headers = Arrays.asList("VESSEL","VOYAGE","EX-VOYAGE","SECTOR","SAILINGDATE","CUSTOMER","STACK","ROTATION","ORIGIN PORT","ORIGIN PORT ISO CODE","POT","POT ISO CODE","DEST PORT",
							"DEST PORT ISO CODE","SLOT","SUBSLOT","M20","M40","M45","D20","D40","D45","R20","R40",
							"OOG20","OOG40","RI20","RI40","MH40","DH40","RH40","DI20","DI40","MI20","MI40","FLEXI_20","FLEXI_40",
							"IMCO51_20","IMCO51_40","SLOTLOSS","TOT_20S","TOT_40S","TOTALTEUS","TOTAL_DRY","TOTAL_RFS","TOTAL_MTYS",
							"TOTAL_OOG","TOTAL_IMCO","WEIGHT", "REMARKS","INCHARGE","INVOICE_TO","SHIPMENT","SPECIAL","BILLING_TERMS","WO_NO"

							 );
					
					
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "vessel,voyage,exvoyage,sector,sailing_dt,customer,stack,rotation,origin_port,origin_port_iso_code,pol,polIsoCode,pod,podIsoCode,"
							+ "slot,"
							+ "	subslot,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,ri20,"
							+ "	ri40,mh40,dh40,rh40,di20,di40,mi20,mi40,flexi_20,flexi_40,imco_20,"
							+ "imco_40,slot_loss,tot_20s,tot_40s,no_of_teus,total_dry,total_rfs,total_mtys,total_oog,total_imco,total_weight,remarks"
							+ ",incharge,invoice_to,shipment,special,billing_terms,wo_no", os);
					
					 
					 
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportLogService.InsertExportLog(exportLogBean);
				} catch (Exception e) {
				}
			}
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (IOException e1) {
			e1.printStackTrace();
		} catch (WriteException e1) {
			e1.printStackTrace();
		}

		
	}
	
	@Override
	public void excellexport(TransContainerDetailsResultBean objWholeData, String filepath, String fileNme) {
		String Formcode = "F0351";
		String Exporttype = ".xlsx";
		String ExportName = "TransContainerDetails";
		try {

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);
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
			XSSFSheet excelsheet = workbook.createSheet("TransContainerDetails");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "TransContainerDetails";
			}
			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 7));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("TransContainerDetails");

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Rotation");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Discharge Dt");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Container No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ex-Voyage");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("No Of Days");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, TransContainerDetailsResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
		List<TransContainerDetailsBean> lcontainerBean = objWholeData.getlTransContainerDetailsBean();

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
				Row row = excelsheet.createRow((short) rCount);
				Cell cell = row.createCell(0);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getRotation());

				cell = row.createCell(1);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getPod());

				cell = row.createCell(2);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getDischargeDT());

				cell = row.createCell(3);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getContainerNo());
				cell = row.createCell(4);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCustomer());

				cell = row.createCell(5);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getActualVoyage());

				cell = row.createCell(6);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getExvoyage());

				cell = row.createCell(7);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getNoofday());

				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("TransContainerDetails")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/TransContainerDetails.xlsx";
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
	public List<TransContainerDetailsBean> getTransTrace(TransContainerDetailsBean bean) {
		// TODO Auto-generated method stub
		return objTransContainerDetailsDAO.getTransTrace(bean);
	}

}
