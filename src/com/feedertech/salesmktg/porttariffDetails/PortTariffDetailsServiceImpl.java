package com.feedertech.salesmktg.porttariffDetails;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Transactional
@Service
public class PortTariffDetailsServiceImpl implements PortTariffDetailsService {

	@Autowired
	PortTariffDetailsDAO objPortTariffDAO;

	@Override
	public List<PortTariffDetailsBean> getVessel(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return objPortTariffDAO.getVessel(formCode, userDetails.getUserId());
	}

	@Override
	public List<PortTariffDetailsBean> getVoyage(String vessel) {
		return objPortTariffDAO.getVoyage(vessel);
	}
	
	@Override
	public  PortTariffDetailsBean  getportCostAmt(String port, String vesselID) {
		return objPortTariffDAO.getportCostAmt(  port,   vesselID);
	}

	@Override
	public List<PortTariffDetailsBean> getPort(String voyage) {
		return objPortTariffDAO.getPort(voyage);
	}
	
	@Override
	public List<PortTariffDetailsBean> getVesselNew(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return objPortTariffDAO.getVesselNew(formCode, userDetails.getUserId());
	}

	@Override
	public List<PortTariffDetailsBean> getVoyageNew(String vessel) {
		return objPortTariffDAO.getVoyageNew(vessel);
	}

	@Override
	public List<PortTariffDetailsBean> getPortNew(String voyage) {
		return objPortTariffDAO.getPortNew(voyage);
	}

	@Override
	public List<PortTariffDetailsBean> getPortSeq(String voyage, String port) {
		return objPortTariffDAO.getPortSeq(voyage, port);
	}

	@Override
	public List<PortTariffDetailsBean> getDetails(PortTariffDetailsBean bean) {
		return objPortTariffDAO.getDetails(bean);
	}
	
	@Override
	public List<PortTariffDetailsBean> getDetailsNew(PortTariffDetailsBean bean) {
		return objPortTariffDAO.getDetailsNew(bean);
	}

	@Override
	public List testCalculation(PortTariffDetailsBean bean) {
		return objPortTariffDAO.testCalculation(bean);

	}

	@Override
	public ArrayList<CalcTariffBean> doSearch(PortTariffDetailsBean bean) {
		return objPortTariffDAO.doSearch(bean);

	}
	
	@Override
	public ArrayList<CalcTariffBean> searchPortTariffCalcNew(PortTariffDetailsBean bean) {
		return objPortTariffDAO.searchPortTariffCalcNew(bean);

	}

	@Override
	public boolean insertPortTariff(PortTariffDetailsBean bean) {
		return objPortTariffDAO.insertPortTariff(bean);
	}
	
	@Override
	public boolean insertPortTariffCalc(PortTariffDetailsBean bean) {
		return objPortTariffDAO.insertPortTariffCalc(bean);
	}

	@Override
	public List<PortTariffDetailsBean> editDetails(String code) {
		return objPortTariffDAO.editDetails(code);
	}

	@Override
	public List<PortTariffDetailsBean> editDetails1(PortTariffDetailsBean obj){
	return objPortTariffDAO.editDetails1(obj);
	}
	@Override
	public List<PortTariffDetailsBean> editDetailsNew(String code) {
		return objPortTariffDAO.editDetailsNew(code);
	}
	
	@Override
	public void deletePortTariff(String code) {
		objPortTariffDAO.deletePortTariff(code);
	}
	
	@Override
	public void deletePortTariffNew(String code) {
		objPortTariffDAO.deletePortTariffNew(code);
	}

	@Override
	public boolean updatePortTariff(PortTariffDetailsBean bean) {
		return objPortTariffDAO.updatePortTariff(bean);
	}
	
	@Override
	public boolean updatePortTariffCalc(PortTariffDetailsBean bean) {
		return objPortTariffDAO.updatePortTariffCalc(bean);
	}

	@Override
	public List<PortTariffDetailsBean> getPortDetails(PortTariffDetailsBean bean) {

		return objPortTariffDAO.getPortDetails(bean);
	}

	@Override
	public List<PortTariffDetailsBean> getPortDetailsOld(PortTariffDetailsBean bean) {

		return objPortTariffDAO.getPortDetailsOld(bean);
	}

	@Override
	public List getNewPorttariff(PortTariffDetailsBean bean) {
		return objPortTariffDAO.getNewPorttariff(bean);
	}

	@Override
	public void portTariffExcelExport(String path, String voyage, String vessel) throws CustomException {

		// Blank workbook
		HSSFWorkbook workbook = new HSSFWorkbook();
		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.MAROON.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.YELLOW.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		HSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_CENTER);
		my_style1.setFillForegroundColor(HSSFColor.AQUA.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style1.setWrapText(true);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		HSSFCellStyle my_stylehead = workbook.createCellStyle();
		my_stylehead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_stylehead.setAlignment(my_style.ALIGN_CENTER);
		my_stylehead.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_stylehead.setFillPattern(my_style.SOLID_FOREGROUND);
		my_stylehead.setWrapText(true);
		Font fonthea = workbook.createFont();
		fonthea.setFontHeight((short) 200);
		fonthea.setFontName("Arial");
		fonthea.setColor(HSSFColor.BLACK.index);
		fonthea.setBoldweight(Font.BOLDWEIGHT_BOLD);
		fonthea.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		HSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style2.setWrapText(true);

		HSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style3.setWrapText(true);

		HSSFCellStyle my_style4 = workbook.createCellStyle();
		my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style4.setAlignment(my_style.ALIGN_CENTER);
		my_style4.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style4.setWrapText(true);

		HSSFCellStyle my_style5 = workbook.createCellStyle();
		my_style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style5.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style5.setAlignment(my_style.ALIGN_CENTER);
		my_style5.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style5.setWrapText(true);

		// Create a blank sheet
		/*
		 * HSSFSheet excelSheet = workbook.createSheet("Voyage Details");
		 * 
		 * int record = 3, sno = 1;
		 * 
		 * Row row = excelSheet.createRow((short) 0);
		 * 
		 * excelSheet.addMergedRegion(new CellRangeAddress(0, // first row //
		 * (0-based) 1, // last row (0-based) 0, // first column (0-based) 18 //
		 * last column (0-based) )); Cell cell = row.createCell((short) 0);
		 * cell.setCellValue("Port Tariff"); cell.setCellStyle(my_style);
		 */

		/*
		 * for (int i = 0; i < 18; i++) { excelSheet.autoSizeColumn(i); }
		 */

		List<PortTariffDetailsBean> list = objPortTariffDAO.getExcelPortDetails(vessel, voyage);
		for (PortTariffDetailsBean bean : list) {
			int record = 3, sno = 1;
			HSSFSheet excelSheet = workbook.createSheet(bean.getPortseq() + "-" + bean.getPortCode());
			excelSheet.setColumnWidth(0, 1000);
			excelSheet.setColumnWidth(1, 7500);
			excelSheet.setColumnWidth(2, 7500);
			excelSheet.setColumnWidth(3, 5500);
			excelSheet.setColumnWidth(4, 5500);
			excelSheet.setColumnWidth(5, 5500);
			excelSheet.setColumnWidth(6, 5500);
			Row row = excelSheet.createRow((short) 0);

			excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
																// (0-based)
					1, // last row (0-based)
					0, // first column (0-based)
					9 // last column (0-based)
					));
			Cell cell = row.createCell((short) 0);
			cell.setCellValue(bean.getPortCode());
			cell.setCellStyle(my_style);

			String slabdda = objPortTariffDAO.getExcelHeading(bean.getPortCode());
			String slab[] = slabdda.split(",");

			HashSet lhm = new HashSet();
			for (int i = 0; i < slab.length; i++) {
				lhm.add(slab[i]);
			}
			System.out.println(bean.getPortCode() + "---" + lhm);

			Row rowv = excelSheet.createRow((short) record++);
			Cell cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("VESSEL");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(vessel);

			cellv = rowv.createCell((short) 3);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("VOYAGE");

			cellv = rowv.createCell((short) 4);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(voyage);

			Row row1 = excelSheet.createRow((short) record++);
			HashMap map = new HashMap();
			for (Object temp : lhm) {
				if (!isNumeric(String.valueOf(temp))) {
					System.out.println("sno" + sno);
					String data = "";
					if (sno > 4) {
						System.out.println("else" + sno);
						sno = 1;
						row1 = excelSheet.createRow((short) record++);
					}

					if (sno == 1) {
						data = "C";
					}
					if (sno == 3) {
						data = "E";
					}

					Cell cell1 = row1.createCell((short) sno++);

					cell1.setCellStyle(my_stylehead);
					cell1.setCellValue(String.valueOf(temp));

					Cell cell2 = row1.createCell((short) sno++);

					cell2.setCellStyle(my_style2);
					cell2.setCellValue(getSlabonvalues(bean, String.valueOf(temp), bean.getPortCode()));
					System.out.println(getSlabonvalues(bean, String.valueOf(temp), bean.getPortCode()));
					map.put(String.valueOf(temp), data + record);

				}

				System.out.println(map);
			}
			List listDetails = new ArrayList();
			if (bean.getPortCode().trim().equals("SHB") || bean.getPortCode().trim().equals("SHK")) {
				// listDetails = objPortTariffDAO.getSHBSHKPorttariffExcel(bean,
				// map);
			} else if (bean.getPortCode().trim().equals("SOHAR")) {
				// listDetails = objPortTariffDAO.getSOHARPorttariff(bean);
			} else {
				// listDetails = objPortTariffDAO.getNewPorttariffExcel(bean,
				// map);
			}
			System.out.println(listDetails);
			String ServiceCalculation = "0";
			String TotalCalculation = "0";
			String ServiceCalculationUSD = "0";
			String TotalCalculationUSD = "0";

			// record = record + 2;
			record++;
			setExcelHeader(excelSheet, my_style1, record++);

			for (int i = 0; i < listDetails.size(); i++) {

				List details = (List) listDetails.get(i);
				for (int j = 1; j < details.size() - 4; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;
					System.out.println(" details.get(j)" + details.get(j));
					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 3)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						System.out.println("String.valueOf(lsubdetails.get(lsubdetails.size() - 1))"
								+ String.valueOf(lsubdetails.get(lsubdetails.size() - 1)));
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						TotalCalculation = TotalCalculation + "+G" + record;
						if (bean.getPortCode().equals("JAL") || bean.getPortCode().equals("JEB") || bean.getPortCode().equals("JA3")) {
							cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
						} else {
							cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
						}
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;
						if (bean.getPortCode().equals("JAL") || bean.getPortCode().equals("JEB") || bean.getPortCode().equals("JA3")) {
							cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
						} else {
							cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
						}
					}

				}

			}

			Row row2 = excelSheet.createRow((short) record++);
			sno = 1;

			Cell cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue(String.valueOf("SERVICE TAX"));

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			if (bean.getPortCode().equals("JAL") || bean.getPortCode().equals("JEB") || bean.getPortCode().equals("JA3")) {

				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",0)");

			} else if (bean.getPortCode().equals("DMM") || bean.getPortCode().equals("JUB")) {

				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");

			} else if (bean.getPortCode().equals("BAH")) {
				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");

			} else {
				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");

			}

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			if (bean.getPortCode().equals("JAL") || bean.getPortCode().equals("JEB") || bean.getPortCode().equals("JA3")) {
				String setdata = "G" + record + "/" + 3.67;
				cell1.setCellFormula("round(" + setdata + ",0)");

			} else if (bean.getPortCode().equals("DMM") || bean.getPortCode().equals("JUB")) {

				String setdata = "G" + record + "/" + 3.75;
				cell1.setCellFormula("round(" + setdata + ",2)");

			} else if (bean.getPortCode().equals("BAH")) {
				cell1.setCellFormula("round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

			} else {
				cell1.setCellFormula("round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

			}

			TotalCalculation = TotalCalculation + "+G" + record;
			TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

			Row row3 = excelSheet.createRow((short) record++);
			sno = 1;

			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue(String.valueOf("TOTAL"));

			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			if (bean.getPortCode().equals("JAL") || bean.getPortCode().equals("JEB") || bean.getPortCode().equals("JA3")) {

				cell1.setCellFormula("round(" + TotalCalculation + ",0)");

			} else if (bean.getPortCode().equals("DMM") || bean.getPortCode().equals("JUB")) {

				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			} else if (bean.getPortCode().equals("BAH")) {
				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			} else {
				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			}

			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			if (bean.getPortCode().equals("JAL") || bean.getPortCode().equals("JEB") || bean.getPortCode().equals("JA3")) {
				String data = "G" + record + "/" + 3.67;
				cell1.setCellFormula("round(" + data + ",0)");

			} else if (bean.getPortCode().equals("DMM") || bean.getPortCode().equals("JUB")) {

				String data = "G" + record + "/" + 3.75;
				cell1.setCellFormula("round(" + data + ",2)");

			} else if (bean.getPortCode().equals("BAH")) {
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",2)");

			} else {
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",2)");

			}

		}
		String fileName = "";
		fileName =  writeExcel(workbook, path, voyage);

	}

//	private static void writeExcel(HSSFWorkbook myWorkBook, String filePath, String voyage) {
//		String l_str_file_out = filePath + "/PortTariffDetails.xls";
//		FileOutputStream fileOut = null;
//		System.out.println("filepath" + l_str_file_out);
//		try {
//			fileOut = new FileOutputStream(l_str_file_out);
//			myWorkBook.write(fileOut);
//		} catch (IOException e) {
//			e.printStackTrace();
//		} finally {
//			try {
//				fileOut.close();
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//
//		}
//
//	}
	
	private String writeExcel(HSSFWorkbook myWorkBook, String filePath, String voyage) {
		//filePath="D:/Ubir";
		String l_str_file_out = filePath + "/PortTariffDetails-"+voyage+".xls";
		String fileName = "PortTariffDetails-"+voyage+".xls";
		FileOutputStream fileOut = null;

		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return fileName;
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1, int record) {
		try {

			Row row1 = excelSheet.createRow((short) record);
			row1.setHeight((short) 350);
			Cell cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("");

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Currency");

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Ex Rate");

			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Local");

			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("USD");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static boolean isNumeric(String str) {
		try {
			double d = Double.parseDouble(str);
		} catch (NumberFormatException nfe) {
			return false;
		}
		return true;
	}

	public double getSlabonvalues(PortTariffDetailsBean bean, String slabon, String portcode) {
		double chargeonvalue = 0.0;

		String chargeon = slabon.trim();
		if (chargeon.equals("NA")) {
			// chargeonvalue = "'Voyage Details'.B"+;

		} else if (chargeon.equals("GRT")) {
			chargeonvalue = bean.getGRT();
		} else if (chargeon.equals("NRT")) {
			chargeonvalue = bean.getNRT();
		} else if (chargeon.equals("ASSIST")) {
			chargeonvalue = bean.getASSIST();
		} else if (chargeon.equals("NOCALL")) {
			chargeonvalue = bean.getNOCALL();
		} else if (chargeon.equals("TUGHRS")) {
			if (portcode.equals("KHF")) {
				chargeonvalue = bean.getTUGHRS();
			} else {
				chargeonvalue = Math.round(bean.getTUGHRS());
			}

		} else if (chargeon.equals("BERTHHRS")) {
			chargeonvalue = bean.getBERTHHRS();
		} else if (chargeon.equals("ANCHHRS")) {
			chargeonvalue = bean.getANCHHRS();
		} else if (chargeon.equals("TCALL")) {
			chargeonvalue = bean.getTCALL();
		} else if (chargeon.equals("LOA")) {
			double loa = isNumeric(bean.getLOA()) ? Double.parseDouble(bean.getLOA()) : 100;
			if (bean.getLOA().length() >= 6) {
				loa = Double.parseDouble(bean.getLOA().substring(0, 6));
			}
			chargeonvalue = loa;
		} else if (chargeon.equals("OTHRS")) {
			chargeonvalue = Math.round(bean.getOTHRS());
		} else if (chargeon.equals("GRANEHRS")) {
			chargeonvalue = bean.getGRANEHRS();
		} else if (chargeon.equals("DISTONS")) {
			chargeonvalue = bean.getDISTONS();
		} else if (chargeon.equals("LOADTONS")) {
			chargeonvalue = bean.getLOADTONS();
		} else if (chargeon.equals("PILOTAGE")) {
			chargeonvalue = bean.getPILOTAGE();
		} else if (chargeon.equals("UNBERTH")) {
			chargeonvalue = bean.getUNBERTH();
		} else if (chargeon.equals("HATCHCOVER")) {
			chargeonvalue = bean.getHATCHCOVER();
		} else if (chargeon.equals("GEARBOX")) {
			chargeonvalue = Math.round(bean.getGEARBOX());
		} else if (chargeon.equals("UNITS")) {
			chargeonvalue = bean.getUNITS();
		} else if (chargeon.equals("REGTONNAGE")) {
			chargeonvalue = Double.parseDouble(bean.getRegtonnage());
		} else if (chargeon.equals("NOHRS")) {
			if (portcode.trim().equals("COK")) {
				chargeonvalue = Math.round(Math.ceil(bean.getNOHRS()));
			} else if (portcode.trim().equals("VIZAG")) {
				chargeonvalue = Math.round(Math.ceil(bean.getNOHRS())) + 24;
			} 
			else if (portcode.trim().equals("SAGT")) {
				chargeonvalue = Math.ceil(bean.getNOHRS());
			} 
			
			 else if (portcode.trim().equals("JCT")) {
					chargeonvalue = Math.ceil(bean.getNOHRS());
				}
			
			
			
			else {
				chargeonvalue = bean.getNOHRS();
			}
		} else if (chargeon.equals("NODAY")) {

			/*
			 * if (portcode.trim().equals("DMM") ||
			 * portcode.trim().equals("JUB")) { chargeonvalue =
			 * Math.round(bean.getNODAY() / 24) + 1; } else {
			 */
			// chargeonvalue = Math.round(Math.ceil(bean.getNODAY() / 24));

			if (portcode.trim().equals("BAH")) {
				chargeonvalue = Math.round(Math.ceil(bean.getNODAY() / 24));
			} else if (portcode.trim().equals("DMM") || portcode.trim().equals("JUB")) {
				chargeonvalue = Math.round(Math.ceil(bean.getNODAY() / 24));
				chargeonvalue = chargeonvalue > 1 ? chargeonvalue + 1 : chargeonvalue;
			}else {
				chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
			}
			/* } */

		} else if (chargeon.equals("NOMOVES")) {
			chargeonvalue = bean.getNOMOVES();
		}// ADDED BY SUGAND
		
		 else if (chargeon.equals("LASHEMPTYCONT")) {

				chargeonvalue = Double.valueOf(bean.getLashingUnlashingEmptyCont());
			}
		
		 else if (chargeon.equals("LASHFULLCONT")) {

				chargeonvalue = Double.valueOf(bean.getLashingUnlashingFullCont());
			}
		
		
		// END 
		
		else {
			chargeonvalue = 0;
		}
		return chargeonvalue;
	}

	@Override
	public PortTariffDetailsResultBean saveEstimate(CalcTariffBean   code) { 
		return objPortTariffDAO.saveEstimate(code);
	}

	@Override
	public boolean  refreshdata(List<PortTariffDetailsBean> objlist,String vessel,String voyage) {
		return objPortTariffDAO.refreshdata(objlist,vessel,voyage);
	}
	
	@Override
	public boolean  savePortCostRefreshdetails(List<PortTariffDetailsBean> objlist) {
		return objPortTariffDAO.savePortCostRefreshdetails(objlist);
	}
	
	@Override
	public List<PortTariffDetailsBean> getVoyageCompletedLast15Days() {
		return objPortTariffDAO.getVoyageCompletedLast15Days();
	}
	
	
	@Override
	public List<CalcTariffBean> thcCalc(String vessel, String voyage) {
		return objPortTariffDAO.thcCalc(vessel,voyage);

	}
	
	@Override
	public PortTariffDetailsResultBean saveEstimateTHC(CalcTariffBean   code) { 
		return objPortTariffDAO.saveEstimateTHC(code);
	}
	
	@Override
	public List<CalcTariffBean> otherCostCalc(String vessel, String voyage) {
		return objPortTariffDAO.otherCostCalc(vessel,voyage);

	}
	
	@Override
	public PortTariffDetailsResultBean saveEstimateOtherCost(CalcTariffBean  code) { 
		return objPortTariffDAO.saveEstimateOtherCost(code);
	}
	
	
	@Override
	public PortTariffDetailsResultBean checkShiftBooking(CalcTariffBean   code,String approveFrom) throws CustomException {
		
		return objPortTariffDAO.checkShiftBooking(code,approveFrom);
	}
}
