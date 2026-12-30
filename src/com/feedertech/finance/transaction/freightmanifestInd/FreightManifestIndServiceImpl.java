package com.feedertech.finance.transaction.freightmanifestInd;

import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.ConfigurationProps;

@Service
public class FreightManifestIndServiceImpl implements FreightManifestIndService {

	@Autowired
	FreightManifestIndDAO FMIDao;

	@Override
	public FreightReportIndResultBean viewExcelReport(FreightReportIndBean bean) {
		// TODO Auto-generated method stub
		FreightReportIndResultBean rBean = new FreightReportIndResultBean();

		try {
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();

			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Consolas");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			String[] companysplit = bean.getCompanyCode().split(",");

			for (int i = 0; i < companysplit.length; i++) {

				rBean = FMIDao.viewExcelReport(bean, companysplit[i]);

				// Create a blank sheet
				XSSFSheet excelSheet = workbook.createSheet(companysplit[i]);

				// set main header
				setExcelMainHeader(excelSheet, my_style, bean);

				// set header
//			setExcelHeader(excelSheet, my_style2);

				// set Data
				setExcelRows(workbook, excelSheet, rBean);

				for (int j = 0; j < 95; j++) {
					excelSheet.autoSizeColumn(j);
				}

			}

			// export excell
			writeExcel(workbook, ConfigurationProps.exportFilesPath, "FreightManifestIndPorts.xlsx");

		} catch (Exception e) {
			e.printStackTrace();
		}
		return rBean;
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filename) {
		String l_str_file_out = filePath + "/" + filename;
		FileOutputStream fileOut = null;

		// Create Path object
//		Path outFilePath = Paths.get(l_str_file_out);
//
//		// Delete if exists
//		try {
//			Files.deleteIfExists(outFilePath);
//			System.out.println("Deleted existing file if it existed: " + outFilePath);
//		} catch (IOException e) {
//			System.err.println("Failed to delete existing file: " + outFilePath);
//			e.printStackTrace();
//		}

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

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, FreightReportIndResultBean rBean) {
		// TODO Auto-generated method stub

		XSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style2.setFillBackgroundColor(IndexedColors.LEMON_CHIFFON.getIndex());
		my_style2.setFillForegroundColor(HSSFColor.LEMON_CHIFFON.index);
		my_style2.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);

		Font fonts = workbook.createFont();
		fonts.setFontName("Consolas");
		fonts.setFontHeight((short) 150);
		fonts.setBoldweight(Font.BOLDWEIGHT_BOLD);
		fonts.setColor(HSSFColor.BLACK.index);
		fonts.setFontHeightInPoints((short) 14);
		my_style2.setFont(fonts);

		XSSFCellStyle my_styletxt = workbook.createCellStyle();
		my_styletxt.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_styletxt.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_styletxt.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_styletxt.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_styletxt.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		Font fonts1 = workbook.createFont();
		fonts1.setFontName("Consolas");
		fonts1.setFontHeight((short) 150);
		fonts1.setColor(HSSFColor.BLACK.index);
		fonts1.setFontHeightInPoints((short) 11);
		my_styletxt.setFont(fonts1);

		XSSFCellStyle my_stylenum = workbook.createCellStyle();
		my_stylenum.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_stylenum.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_stylenum.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_stylenum.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_stylenum.setAlignment(XSSFCellStyle.ALIGN_LEFT);

		Font fontsnum = workbook.createFont();
		fontsnum.setFontName("Consolas");
		fontsnum.setFontHeight((short) 150);
		fontsnum.setColor(HSSFColor.BLACK.index);
		fontsnum.setFontHeightInPoints((short) 11);
		my_stylenum.setFont(fontsnum);

		int rCount = 3;

		try {

			if (rBean.getLfreightReportInd().size() > 0) {
				// Get fields for header
				Object firstBean = rBean.getLfreightReportInd().get(0);
				Field[] fields = firstBean.getClass().getDeclaredFields();

				// Create header row
				Row headerRow = excelSheet.createRow(2);
				int cellcount = 0;
				for (int i = 0; i < fields.length; i++) {

					if (fields[i].getName().equalsIgnoreCase("fromDate")
							|| fields[i].getName().equalsIgnoreCase("toDate")
							|| fields[i].getName().equalsIgnoreCase("companyCode")) {
						continue;
					} else {
						fields[i].setAccessible(true);
						Cell cell = headerRow.createCell(cellcount++);
						cell.setCellValue(fields[i].getName().toUpperCase());
						cell.setCellStyle(my_style2);
					}
				}

				for (int j = 0; j < rBean.getLfreightReportInd().size(); j++) {

					Row row = excelSheet.createRow(rCount);
					int count = 0;

					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getCompany());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getVesselid());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getVesselname());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getVoyage());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getLoadingno());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getSailingdate());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getSailingdate1());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getPol());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getFpod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getPod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getMlo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getSlotac());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getSubslotname());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getStackcode());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getSpecial());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getBillingterms());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getM20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getM40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getM45());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getD20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getD40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getD45());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getR20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getR40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getRi20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getRi40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getOog20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getOog40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getFlexi20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getFlexi40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getImco20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getImco40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getTwenty());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getForty());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getTotalteus());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getWeight());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getMh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getDh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getRh40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getD120());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getD140());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getPolseq());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getRemarks());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getTsflag());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getSectorname());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getOogslotac());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getMi20());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getMi40());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getBlno());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getInvoiceno());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getInvoicedt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getInvoiceamt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getQuotationno());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getPhcno());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getPhcinvdate());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getPhcamt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getDebitno());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getDebitamt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getOceanfreight());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getShipment());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getCreditnoteno());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getCreditnoteamt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getGiamt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getGino());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getExvoyage());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getTinvoiceno());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getTinvdate());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getThcrev());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getCmbcost());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getJeacost());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getFreightinvoi());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getFirstleg());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getSecleg());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getDischargedate());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getMlocategory());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getWono());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getInvamt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getPrvloading());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getBilldes());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getIsinvca());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getPrquotno());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getUnbilledinvoiceamount());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getUnbilledquotationo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getFirstleg1());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getSecondleg());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getThirdleg());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getFourthleg());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getFinalleg());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getOriginalpol());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getOriginalpod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_stylenum);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getTotalamt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_styletxt);
					cell.setCellValue(rBean.getLfreightReportInd().get(j).getCastatus());
					
					rCount = rCount + 1;

				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

//	private void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style2) {
//		int colcount = 0;
//		try {
//
//			Row row1 = excelSheet.createRow(1);
//
//			Cell cell1 = row1.createCell(colcount++);
//			cell1.setCellStyle(my_style2);
//			cell1.setCellValue("Quotation No");
//
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//
//	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style, FreightReportIndBean bean) {
		// TODO Auto-generated method stub

		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 400);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 90));

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Freight Manifest - Indian Ports " + bean.getFromDate() + " : " + bean.getToDate());
		cell.setCellStyle(my_style);

	}

}
