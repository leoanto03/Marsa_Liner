package com.feedertech.operation.voyage.offHireClaimReport;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimatesAfterCorrection.EstimatesAfterCorrectionBean;
import com.feedertech.operations.voyage.reStowCostbudgetApprove.ReStowCostbudgetApproveBean;
import com.feedertech.operations.voyage.reStowCostbudgetApprove.ReStowCostbudgetApproveResultBean;

import jxl.write.WritableWorkbook;


@Controller
@RequestMapping(value = "app/offHireClaimReport")
public class offHireClaimReportController {
	
	@Autowired
	private offHireClaimReportService offHireClaimReportService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getVesselList")
	public @ResponseBody offHireClaimReportResultBean getVesselList() throws CustomException {
		offHireClaimReportResultBean objBean = null;
		try {
			objBean = offHireClaimReportService.getVesselList();
		} catch (Exception e) {
			throw new CustomException();
		}
		return objBean;
	}

	@RequestMapping("/getVoyageList")
	public @ResponseBody offHireClaimReportResultBean getVoyageList(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		offHireClaimReportResultBean offHireClaimReportResultBean = new offHireClaimReportResultBean();
		try {
			offHireClaimReportResultBean.setGetVoyageList(offHireClaimReportService.getVoyageList(vesselCode));
			offHireClaimReportResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		return offHireClaimReportResultBean;
	}

	@RequestMapping("/getPortList")
	public @ResponseBody offHireClaimReportResultBean getPortList(@RequestParam("voyageCode") String voyageCode) throws CustomException {
		offHireClaimReportResultBean offHireClaimReportResultBean = new offHireClaimReportResultBean();
		try {
			offHireClaimReportResultBean.setGetPortList(offHireClaimReportService.getPortList(voyageCode));
			offHireClaimReportResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();

		}
		return offHireClaimReportResultBean;
	}
	
	@RequestMapping("/getoffhireList")
	public @ResponseBody offHireClaimReportResultBean getoffhireList(
	        @RequestParam("voyageCode") String voyageCode,
	        @RequestParam("portCode") String portCode) throws CustomException {
		offHireClaimReportResultBean offHireClaimReportResultBean = new offHireClaimReportResultBean();
		try {
			offHireClaimReportResultBean.setGetoffhireList(offHireClaimReportService.getoffhireList(voyageCode,portCode));
			offHireClaimReportResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();

		}
		return offHireClaimReportResultBean;
	}
	
	@RequestMapping("/getVoyagePortDetails")
	public @ResponseBody offHireClaimReportResultBean getVoyagePortDetails(
	        @RequestParam("voyageCode") String voyageCode,
	        @RequestParam("portCode") String portCode, @RequestParam("offHireNo") String offHireNo) throws CustomException {

	    offHireClaimReportResultBean resultBean = new offHireClaimReportResultBean();

	    try {
	    	offHireClaimReportBean VoyagePortDetails = offHireClaimReportService.getVoyagePortDetails(voyageCode, portCode,offHireNo);
	        resultBean.setVoyagePortDetails(VoyagePortDetails);
	        resultBean.setSuccess(true);
	    } catch (Exception e) {
	        throw new CustomException();
	    }

	    return resultBean;
	}
	
	@RequestMapping(value = "/save", method = RequestMethod.POST, consumes = { "multipart/form-data" })
	public @ResponseBody offHireClaimReportResultBean addOffHireClaimReport(@RequestPart("offHireClaimReportBean") offHireClaimReportBean objOffHireClaimReportBean,@RequestPart(value = "file", required = false) MultipartFile[] files,
			HttpServletRequest request) throws CustomException {
		offHireClaimReportResultBean resultBean = new offHireClaimReportResultBean();
		try {
			resultBean = offHireClaimReportService.addOffHireClaimReport(objOffHireClaimReportBean,files, request);
		} catch (Exception e) {
			throw new CustomException();
		}
		return resultBean;
	}
	
	@RequestMapping("/list")
	public @ResponseBody offHireClaimReportResultBean getClaimList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		offHireClaimReportResultBean objOffHireClaimReportResultBean = new offHireClaimReportResultBean();
		if (offset < 5000) {
			try {
				objOffHireClaimReportResultBean.setlOffHireClaimReportBean(offHireClaimReportService.getClaimList(limit, offset));
				objOffHireClaimReportResultBean.setSuccess(true);
			} catch (Exception e) {
				throw new CustomException();
			} finally {
				try {
					auditLogDao.auditLogForInsertList("","F3842","","LIST");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
		}
		return objOffHireClaimReportResultBean;
	}
	
	@RequestMapping("/edit")
	public @ResponseBody offHireClaimReportBean editClaim(@RequestBody String claimNo) throws Exception {
		try {
			return offHireClaimReportService.editClaim(claimNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}
	
	@RequestMapping(value = "/update", method = RequestMethod.POST, consumes = { "multipart/form-data" })
	public @ResponseBody offHireClaimReportResultBean update(@RequestPart("offHireClaimReportBean") offHireClaimReportBean objOffHireClaimReportBean,@RequestPart(value = "file", required = false) MultipartFile[] files) {
		boolean isSuccess = false;
		offHireClaimReportResultBean objOffHireClaimReportResultBean = new offHireClaimReportResultBean();
		try {

			objOffHireClaimReportResultBean = offHireClaimReportService.update(objOffHireClaimReportBean,files);
			objOffHireClaimReportResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
            e.printStackTrace();
		}

		return objOffHireClaimReportResultBean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean delete(@RequestParam ("claimNo") String claimNo) throws Exception {
		boolean isDeleted = false;
		isDeleted = offHireClaimReportService.delete(claimNo);
		return isDeleted;
	}
	
	
	 @RequestMapping(value = "/offHireClaimExportExcel")
		public @ResponseBody offHireClaimReportResultBean offHireClaimExportExcel(@RequestBody offHireClaimReportBean objOffHireClaimReportBean, 
				HttpServletRequest request, HttpServletResponse response) throws Exception {
		 offHireClaimReportResultBean objOffHireClaimReportResultBean = new offHireClaimReportResultBean();
		 List<offHireClaimReportBean> list = new ArrayList<>();
		 String exportFilesPath=ConfigurationProps.exportFilesPath;
			try {
				
				list = offHireClaimReportService.getList(objOffHireClaimReportBean);
				
				if (list.size() > 0) {
					
					XSSFWorkbook workbook = new XSSFWorkbook();
					XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
					
					mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
					mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
					mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					mainHeaderStyle.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
					mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					mainHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
					mainHeaderStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
					mainHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
					Font font = workbook.createFont();
					font.setFontHeight((short) 200);
					font.setFontName("Bookman Old Style");
					font.setColor(HSSFColor.BLACK.index);
					font.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font.setFontHeightInPoints((short) 15);
					mainHeaderStyle.setFont(font);

					XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
					subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
					subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
					subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					subHeaderStyle.setVerticalAlignment(XSSFCellStyle.VERTICAL_CENTER);
					subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
					subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
					subHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
					Font font1 = workbook.createFont();
					font1.setFontHeight((short) 200);
					font1.setFontName("Bookman Old Style");
					font1.setColor(HSSFColor.BLACK.index);
					font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font1.setFontHeightInPoints((short) 10);
					subHeaderStyle.setFont(font1);

					XSSFCellStyle my_style2 = workbook.createCellStyle();
					my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					DataFormat format = workbook.createDataFormat();
					my_style2.setDataFormat(format.getFormat("0.00")); 
					
					XSSFCellStyle my_style3 = workbook.createCellStyle();
					my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
					DataFormat format1 = workbook.createDataFormat();
					my_style3.setDataFormat(format.getFormat("$#,##0.00")); 
					
					/*
					 * Font font3 = workbook.createFont();
					 * 
					 * font3.setFontName("Calibri"); font3.setColor(HSSFColor.RED.index);
					 * font3.setFontHeightInPoints((short) 11); my_style3.setFont(font3);
					 */
					
					XSSFCellStyle my_style4 = workbook.createCellStyle();
					my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);

					DataFormat format11 = workbook.createDataFormat();
					my_style4.setDataFormat(format11.getFormat("0.00")); 
					Font font2 = workbook.createFont();

					font2.setFontName("Calibri");
					font2.setColor(HSSFColor.BLACK.index);
					font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font2.setFontHeightInPoints((short) 10);
					my_style4.setFont(font2);

					// Create a blank sheet
					XSSFSheet excelSheet = workbook.createSheet("VESSEL TECHNICAL INCIDENT SUMMARY");
					
					// set main header
					setExcelMainHeader(excelSheet, mainHeaderStyle, subHeaderStyle);
					
					// set sub header
					setExcelHeader(excelSheet, subHeaderStyle);
					
					// set Data
					setExcelRows(workbook, excelSheet,list ,my_style2, my_style3, my_style4);
					
					writeExcel(workbook, exportFilesPath);
					
				}

				objOffHireClaimReportResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				e.printStackTrace();
				objOffHireClaimReportResultBean.setSuccess(false);
				throw new CustomException();
				
			} finally {
				try {
					auditLogDao.auditLogForInsertList("","F3842","","EXPORT EXCEL");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}
			return objOffHireClaimReportResultBean;
		}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle mainHeaderStyle, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
		
		int record = 3, sno = 1;

		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, // last row (0-based)
				0, // first column (0-based)
				16  // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("VESSEL TECHNICAL INCIDENT SUMMARY REPORT" );
		cell.setCellStyle(mainHeaderStyle);
		Row row1 = excelSheet.createRow((short) 2);
		
	}
	
	
	private void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub

		try {
			Row row1 = excelSheet.createRow((short) 2);
			row1.setHeight((short) 350);
			
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("VSL / VOYAGE");
			
			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("VSL ISSUE");
			
			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("PORT");
			
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("SERVICE NAME");
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("STOPPAGE");
			
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("OFF HIRE FROM");
			
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("OFF HIRE TO");
			
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("TOTAL OFF HIRE AMT");
			
			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("BERTHING DELAY DUE TO STOPPGE");
			
			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("SCHEDULE IMPACT");
			
			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("SPEED  UP COST FOR  RECOVERY");
			
			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("TTL COST IN USD");
			
			cell1 = row1.createCell((short) 12);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("AMT APPROVED BY OWNERS");
			
			cell1 = row1.createCell((short) 13);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("AMT DIFFERENCE");
			
			cell1 = row1.createCell((short) 14);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("OWNERS APPROVED SPEED UP");
		
			cell1 = row1.createCell((short) 15);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("REMARKS");
			
			cell1 = row1.createCell((short) 16);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("CREATED BY");
			
			for (int i = 0; i < 17; i++) {
				excelSheet.autoSizeColumn(i);
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	

	private void writeExcel(XSSFWorkbook workbook, String exportFilesPath) {
		String l_str_file_out = exportFilesPath + File.separator  +"VESSEL_TECHNICAL_INCIDENT_SUMMARY_REPORT.xls";
		 
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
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

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, List<offHireClaimReportBean> list,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4) {
		// TODO Auto-generated method stub
		try {

			int i = 0, rCount = 3, j = 0, k = 0, l = 0, x = 0;

			for (i = 0; i < list.size(); i++) {

				Row row = excelSheet.createRow((short) rCount);
				int count = 0;

				Cell cell = row.createCell(count++);
				if (String.valueOf(list.get(i).getVoyageCode()) != "null") {
					cell.setCellStyle(my_style2);
					cell.setCellValue(String.valueOf(list.get(i).getVoyageCode()));
				} else {
					cell.setCellStyle(my_style2);
					cell.setCellValue("");
				}

				cell = row.createCell(count++);
				if (String.valueOf(list.get(i).getVesselIssue()) != "null") {
					cell.setCellStyle(my_style2);
					cell.setCellValue(String.valueOf(list.get(i).getVesselIssue()));
				} else {
					cell.setCellStyle(my_style2);
					cell.setCellValue("");
				}
				
				
				cell = row.createCell(count++);
				if (String.valueOf(list.get(i).getPortCode()) != "null") {
					cell.setCellStyle(my_style2);
					cell.setCellValue(String.valueOf(list.get(i).getPortCode()));
				} else {
					cell.setCellStyle(my_style2);
					cell.setCellValue("");
				}
				
				cell = row.createCell(count++);
				if (String.valueOf(list.get(i).getSectorCode()) != "null") {
					cell.setCellStyle(my_style2);
					cell.setCellValue(String.valueOf(list.get(i).getSectorCode()));
				} else {
					cell.setCellStyle(my_style2);
					cell.setCellValue("");
				}
				
				
				cell = row.createCell(count++);
				if (String.valueOf(list.get(i).getValidFrom()) != "null" || String.valueOf(list.get(i).getValidTo()) != "null") {
				cell.setCellStyle(my_style2);
				cell.setCellFormula("(G" + (rCount+1) + "-F" + (rCount+1) + ")*24");
				}else {
					cell.setCellStyle(my_style2);
					cell.setCellValue("");
				}
				
				cell = row.createCell(count++);
				if (String.valueOf(list.get(i).getValidFrom()) != "null") {
					cell.setCellStyle(my_style2);
					cell.setCellValue(String.valueOf(list.get(i).getValidFrom()));
				} else {
					cell.setCellStyle(my_style2);
					cell.setCellValue("");
				}
				
				cell = row.createCell(count++);
				if (String.valueOf(list.get(i).getValidTo()) != "null") {
					cell.setCellStyle(my_style2);
					cell.setCellValue(String.valueOf(list.get(i).getValidTo()));
				} else {
					cell.setCellStyle(my_style2);
					cell.setCellValue("");
				}
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(Double.parseDouble(list.get(i).getTotaloffHireAmt()));
				
				cell = row.createCell(count++);
				if (String.valueOf(list.get(i).getBerthingDelay()) != "null") {
					cell.setCellStyle(my_style2);
					cell.setCellValue(String.valueOf(list.get(i).getBerthingDelay()));
				} else {
					cell.setCellStyle(my_style2);
					cell.setCellValue("");
				}
				
				
				cell = row.createCell(count++);
				if (String.valueOf(list.get(i).getStoppage()) != "null") {
					cell.setCellStyle(my_style2);
					cell.setCellValue(String.valueOf(list.get(i).getStoppage()));
				} else {
					cell.setCellStyle(my_style2);
					cell.setCellValue("");
				}
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(Double.parseDouble(list.get(i).getCostForRecovery()));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellFormula("H" + (rCount+1) + "+K" + (rCount+1));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellFormula("H" + (rCount+1));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellFormula("IF(OR(L" + (rCount+1)  + "=\"\", M" + (rCount+1) + "=\"\"), \"-\", L" + (rCount+1) + "-M" + (rCount+1) + ")");

				cell = row.createCell(count++);
				if (String.valueOf(list.get(i).getOwnerApproved()) != "null") {
					cell.setCellStyle(my_style2);
					cell.setCellValue(String.valueOf(list.get(i).getOwnerApproved()));
				} else {
					cell.setCellStyle(my_style2);
					cell.setCellValue("");
				}
				
				cell = row.createCell(count++);
				if (String.valueOf(list.get(i).getRemarks()) != "null") {
					cell.setCellStyle(my_style2);
					cell.setCellValue(String.valueOf(list.get(i).getRemarks()));
				} else {
					cell.setCellStyle(my_style2);
					cell.setCellValue("");
				}
				
				cell = row.createCell(count++);
				if (String.valueOf(list.get(i).getCreatedBy()) != "null") {
					cell.setCellStyle(my_style2);
					cell.setCellValue(String.valueOf(list.get(i).getCreatedBy()));
				} else {
					cell.setCellStyle(my_style2);
					cell.setCellValue("");
				}
				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}
