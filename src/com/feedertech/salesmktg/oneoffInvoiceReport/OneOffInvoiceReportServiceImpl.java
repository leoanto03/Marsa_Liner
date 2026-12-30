package com.feedertech.salesmktg.oneoffInvoiceReport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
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

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.finance.transaction.freightmanifest.FreightManifestBean;
import com.feedertech.operations.StackcaReport.StackcaReportResultBean;

@Service
public class OneOffInvoiceReportServiceImpl implements OneOffInvoiceReportService {

	@Autowired
	OneOffInvoiceReportDAO oneoffinvdao;

	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public List<OneOffInvoiceReportBean> getExceldetail(OneOffInvoiceReportBean bean) {
		// TODO Auto-generated method stub
		return oneoffinvdao.getExceldetail(bean);
	}

	@Override
	public void exportAsExcel(String exportPath, OneOffInvoiceReportBean reffbean) {
		StackcaReportResultBean res = new StackcaReportResultBean();

		XSSFWorkbook workbook = new XSSFWorkbook();
		System.out.println(new Date());

		String Formcode = "F3613";
		String Exporttype = ".xlsx";
		String ExportName = "OneOffInvReport";
		try {
			List<Map<String, Object>> row = oneoffinvdao.getExceldetailMap(reffbean);

			FreightManifestBean freightManifestBean = new FreightManifestBean();

			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.WHITE.index);
			font1.setFontHeightInPoints((short) 10);

			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Comic Sans MS");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 10);

			XSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);

			XSSFCellStyle my_style13 = workbook.createCellStyle();
			my_style13.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style13.setAlignment(my_style13.ALIGN_CENTER);
			HSSFWorkbook hwb = new HSSFWorkbook();
			HSSFPalette palette = hwb.getCustomPalette();

			HSSFColor myColor = palette.findSimilarColor(0, 153, 153);

			short palIndex = myColor.getIndex();

			my_style13.setFillForegroundColor(palIndex);
			my_style13.setFillPattern(my_style13.SOLID_FOREGROUND);

			XSSFCellStyle styAlgnLft = workbook.createCellStyle();
			styAlgnLft.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setAlignment(styAlgnLft.ALIGN_LEFT);

			XSSFCellStyle styAlgnRht = workbook.createCellStyle();
			styAlgnRht.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setAlignment(styAlgnRht.ALIGN_RIGHT);
			styAlgnRht.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			/////////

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

			/////////

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style1.setFont(font1);

			XSSFCellStyle my_style11 = workbook.createCellStyle();
			my_style11.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style11.setAlignment(my_style.ALIGN_CENTER);
			my_style11.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			my_style11.setFillPattern(my_style.SOLID_FOREGROUND);

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
			subHeaderStyle.setFont(font3);

			XSSFCellStyle my_style12 = workbook.createCellStyle();
			my_style12.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style12.setAlignment(my_style.ALIGN_CENTER);
			my_style12.setFillForegroundColor(HSSFColor.TAN.index);
			my_style12.setFillPattern(my_style.SOLID_FOREGROUND);

			XSSFCellStyle my_style_sub = workbook.createCellStyle();
			my_style_sub.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style_sub.setAlignment(my_style.ALIGN_LEFT);
			my_style_sub.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			my_style_sub.setFillPattern(my_style.SOLID_FOREGROUND);

			XSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style10.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style10.setFillForegroundColor(HSSFColor.CORAL.index);
			my_style10.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style10.setFillPattern(my_style.SOLID_FOREGROUND);

			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style22 = workbook.createCellStyle();
			my_style22.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style22.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_style22.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style22.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style22.setFillForegroundColor(HSSFColor.GREEN.index);

			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style5.setFont(font2);

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			int record1 = 0;

			XSSFSheet excelSheet1 = workbook.createSheet("OneOffInvReport");
			int gstHeaderSize = 10;

			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			Row rowSGST = excelSheet1.createRow(record1++);
			rowSGST.setHeight((short) 350);
			setExcelMainHeader1(excelSheet1, my_style, gstHeaderSize, "One Off Invoice Report");

			setExcelHeader2(excelSheet1, my_style13, row);
			setListValues(excelSheet1, styAlgnLft, my_style1, my_style11, my_style12, styAlgnRht, row, my_style_sub, subHeaderStyle, my_style2, my_style3, totalStyle, totalStyle1,
					freightManifestBean);

			for (int i = 0; i < 20; i++) {
				excelSheet1.autoSizeColumn(i);
			}

			String sFileUrl = writeExcel1(workbook, exportPath, "OneOffInvoiceReport.xlsx");
			res.setSuccess(true);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
//		return res;
	}

	private void setExcelMainHeader1(XSSFSheet excelSheet, XSSFCellStyle my_style, Integer size, String header) {

		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 100);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 2, 0, 24));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(header);
		cell.setCellStyle(my_style);

	}

	private void setExcelHeader2(XSSFSheet excelSheet, XSSFCellStyle my_style1, List<Map<String, Object>> reportHeader) {
		try {
			Row row = excelSheet.createRow((short) 5);
			row.setHeight((short) 350);
//			for (int i = 0; i < 20; i++) {
//				excelSheet.autoSizeColumn(i);
//			}
			int j = 0;
//			for (Map<String, Object> map : reportHeader) {
//				for (Map.Entry<String, Object> entry : map.entrySet()) {
//					Cell cell = row.createCell(j);
//					cell.setCellStyle(my_style1);
//					cell.setCellValue(entry.getKey().toUpperCase());
//					excelSheet.autoSizeColumn(j);
//					j++;
//				}
//				break;
//			}
			
			for (String key : reportHeader.get(0).keySet()) {
	            Cell cell = row.createCell(j);
	            cell.setCellValue(key);
	            cell.setCellStyle(my_style1);
	            j++;
	        }
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setListValues(XSSFSheet excelSheet, XSSFCellStyle alignLeft, XSSFCellStyle my_style1, XSSFCellStyle my_style11, XSSFCellStyle my_style12, XSSFCellStyle alignRight,
			List<Map<String, Object>> reportHeader, XSSFCellStyle my_style_sub, XSSFCellStyle subHeaderStyle, XSSFCellStyle my_style2, XSSFCellStyle my_style3,
			XSSFCellStyle totalStyle, XSSFCellStyle totalStyle1, FreightManifestBean freightManifestBean) {

		try {
			int record = 6;
			String pod = "";
			int j = 0;
//			HashMap<String, String> tmpMap = new HashMap();
//			HashMap<String, String> finalMap = new HashMap();
//			Map<String, Object> mapfin = new HashMap<>();
			for (Map<String, Object> map : reportHeader) {
//				mapfin = map;
				Row row = excelSheet.createRow((short) record);
//				int k = 0;
//				int m = 0;
				 j = 0;
				for (String key : map.keySet()) {
		                Cell cell = row.createCell(j);
		                Object value = map.get(key);
		                if (value instanceof String) {
		                    cell.setCellValue((String) value);
		                } else if (value instanceof Integer) {
		                    cell.setCellValue((Integer) value);
		                } else if (value instanceof Double) {
		                    cell.setCellValue((Double) value);
		                } else if (value instanceof Boolean) {
		                    cell.setCellValue((Boolean) value);
		                } else {
		                    cell.setCellValue(value.toString());
		                }
		                
		                if (j<287) {
							cell.setCellStyle(my_style11);
						} else {
							cell.setCellStyle(my_style12);
						}
		                j++;
		        }
				 record++;
//				for (Map.Entry<String, Object> entry : map.entrySet()) {
//					if (entry.getKey().toUpperCase().equalsIgnoreCase("quotation_no")) {
//						color1 = true;
//						k = j + 72;
//					}
//					if (j > k) {
//						color1 = false;
//					}
//
//					if (entry.getKey().toUpperCase().equalsIgnoreCase("bl")) {
//						color2 = true;
//						m = j + 26;
//					}
//					if (j > m) {
//						color2 = false;
//					}
//
//					if (entry.getValue() != null) {
//						Cell cell = row.createCell(j);
//
//						if (color1) {
//							cell.setCellStyle(my_style11);
//						} else if (color2) {
//							cell.setCellStyle(my_style12);
//						} else {
//							cell.setCellStyle(alignLeft);
//						}
//						cell.setCellValue(entry.getValue().toString());
//						if (CommonExcelUtils.isNumeric(entry.getValue().toString())) {
//							if (tmpMap.containsKey(entry.getKey())) {
//								tmpMap.put(entry.getKey(), (Double.parseDouble(tmpMap.get(entry.getKey()).toString()) + Double.parseDouble(entry.getValue().toString())) + "");
//							} else {
//								tmpMap.put(entry.getKey(), entry.getValue().toString());
//							}
//
//							if (finalMap.containsKey(entry.getKey())) {
//								finalMap.put(entry.getKey(), (Double.parseDouble(finalMap.get(entry.getKey()).toString()) + Double.parseDouble(entry.getValue().toString())) + "");
//							} else {
//								finalMap.put(entry.getKey(), entry.getValue().toString());
//							}
//						} else if (CommonExcelUtils.isInteger(entry.getValue().toString())) {
//							if (tmpMap.containsKey(entry.getKey())) {
//								tmpMap.put(entry.getKey(), (Integer.parseInt(tmpMap.get(entry.getKey()).toString()) + Integer.parseInt(entry.getValue().toString())) + "");
//							} else {
//								tmpMap.put(entry.getKey(), entry.getValue().toString());
//							}
//
//							if (finalMap.containsKey(entry.getKey())) {
//								finalMap.put(entry.getKey(), (Double.parseDouble(finalMap.get(entry.getKey()).toString()) + Double.parseDouble(entry.getValue().toString())) + "");
//							} else {
//								finalMap.put(entry.getKey(), entry.getValue().toString());
//							}
//						}
//						excelSheet.autoSizeColumn(j);
//						j++;
//
//					} else {
//						Cell cell = row.createCell(j);
//
//						if (color1) {
//							cell.setCellStyle(my_style11);
//						} else if (color2) {
//							cell.setCellStyle(my_style12);
//						} else {
//							cell.setCellStyle(alignLeft);
//						}
//						cell.setCellValue("-");
//						excelSheet.autoSizeColumn(j);
//						j++;
//					}
//				}
//				record = record + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel1(XSSFWorkbook myWorkBook, String path, String fileName) {

		Date currentDate = new Date();

		String sOutFile = path + "/" + fileName;
		// String sOutFile = path + "Query.xls";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url = sOutFile;
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
				System.out.println(new Date());
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		System.out.println(url);
		return url;
	}
}
