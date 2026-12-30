package com.feedertech.operations.transhipment.tariffs;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class TariffsServiceImpl implements TariffsService{
	
	@Autowired
	TariffsDAO objTariffsDAO;

	@Override
	public List<TariffsBean> getlist(int limit, int offset) {
		// TODO Auto-generated method stub
		 return objTariffsDAO.getlist(limit,offset);
	}

	@Override
	public TariffsResultBean add(TariffsBean tariffData) throws Exception {
		// TODO Auto-generated method stub
		return objTariffsDAO.add(tariffData);
	}

	@Override
	public TariffsBean update(TariffsBean tariffData) {
		// TODO Auto-generated method stub 
		return objTariffsDAO.update(tariffData);
	}

	@Override
	public TariffsBean getEdit(String tariffData) {
		// TODO Auto-generated method stub
		return objTariffsDAO.getEdit(tariffData);
	}

	@Override
	public boolean delete(String tariffData) {
		// TODO Auto-generated method stub
		return objTariffsDAO.delete(tariffData);
	}

	@Override
	public List getPort() throws CustomException {
		// TODO Auto-generated method stub
	     return objTariffsDAO.getPort();
	}

	/*@Override
	public void excellexport(String filespath, String fileNme) {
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

					XSSFFont font = workbook.createFont();

					font.setFontHeight((short) 200);
					font.setFontName("Arial");
					font.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
					font.setColor(HSSFColor.BLACK.index);
					font.setFontHeightInPoints((short) 15);

					mainHeaderStyle.setFont(font);

					*//**
					 * Style For Focus on SubHeader
					 *//*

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
					XSSFSheet excelsheet = workbook.createSheet("Tariffs");
					setExcelMainHeader(excelsheet, mainHeaderStyle);
					setExcelSubHeader(excelsheet, subHeaderStyle);
					setExcelRows(excelsheet, workbook, subHeaderStyle);
					String fileName = null;
					if (fileNme != null) {
						fileName = fileNme;
					} else {
						fileName = "TARIFFS_GFS";
					}
					writeExcel(workbook, filespath, fileName);
				} catch (Exception e) {
					e.printStackTrace();
				}

			}
			
			private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
				Row row = excelsheet.createRow(0);
				excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0,39));
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(mainHeaderstyle);
				cell.setCellValue("MARSALINER TARIFFS");

			}
			
			private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle) {
				TariffsBean objBean = new TariffsBean();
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

					List<Map<String, Object>> objrow = objTariffsDAO.generateExcelExport();
					for (Map rows : objrow) {

						Row row = excelsheet.createRow((short) rCount);
						int count = 0;
						Cell cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue((String.valueOf(rows.get("costId"))));
						
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue((String.valueOf(rows.get("port"))));
						
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(rows.get("M20")));
					
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(rows.get("M40")));
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(rows.get("M45")));
						
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue((String.valueOf(rows.get("D20"))));
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(rows.get("D40")));
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(rows.get("D45")));
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(rows.get("R20")));
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(rows.get("R40")));

						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(rows.get("OOGR20")));
						
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(rows.get("OOGR40")));
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(rows.get("imco_20")));
					
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(rows.get("imco_40")));
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(rows.get("flexi_20")));
						
						
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue((String.valueOf(rows.get("flexi_40"))));
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(rows.get("DI20")));
						
						cell = row.createCell(count++);
						cell.setCellStyle(my_style2);
						cell.setCellValue(String.valueOf(rows.get("DI40")));					
						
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
					cell.setCellValue("COST ID");

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue( "PORT");
					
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
					cell.setCellValue("D20");
					
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("D40");
					
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("D45");
					
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("R20");
					
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("R40");
					
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("OOGR20");
					
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("OOGR40");
					
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("IMCO20");
					
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("IMCO40");
					
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("FLEXI20");
					
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("FLEXI40");

					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue( "DI20");
					
					cell = row.createCell(count++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("DI40");							

				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			

			private void writeExcel(XSSFWorkbook workbook, String filesPath, String filePathName) {
				String fileName = null;
				if (!filePathName.equals("tariffs")) {
					fileName = filesPath + "/" + filePathName + ".xlsx";
				} else {
					fileName = filesPath + "/" + "tariffs.xlsx";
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
*/
	

}
