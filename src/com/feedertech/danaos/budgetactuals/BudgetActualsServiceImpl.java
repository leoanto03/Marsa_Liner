package com.feedertech.danaos.budgetactuals;

import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;
import com.feedertech.danaos.budgetallocation.BudgetAllocationBean;
import com.feedertech.danaos.budgetallocation.BudgetAllocationDtlBean;

@Service
public class BudgetActualsServiceImpl implements BudgetActualsService {
	@Autowired
	BudgetActualsDAO budgetActualsDAO;

	@Override
	public List<BudgetActualsBean> getBudgetActualsList() throws CustomException {
		return budgetActualsDAO.getBudgetActualsList();
	}

	@Override
	public BudgetActualsBean getBudgetAllocationDetails(BudgetActualsBean objBudgetActualsBean) throws CustomException {
		return budgetActualsDAO.getBudgetAllocationDetails(objBudgetActualsBean);
	}

	@Override
	public List<BudgetActualsBean> getVesselList() {
		return budgetActualsDAO.getVesselList();
	}
	
	@Override
	public BudgetAllocationBean getBudgetActuals(BudgetAllocationBean budgetAllocationBean) throws CustomException {
		return budgetActualsDAO.getBudgetActuals(budgetAllocationBean);
	}


	@Override
	public String excelExport(BudgetActualsBean objBudgetActualsBean, String filePath) throws Exception {

		List<BudgetActualsBean> list = new ArrayList<BudgetActualsBean>();

		int objindx1 = 0, objindx3 = 0;
		String msg = "";

		list = budgetActualsDAO.getVesselName(objBudgetActualsBean);
		if (list.size() > 0) {
			BudgetActualsBean budgetActualsBean = list.get(objindx1);

			XSSFWorkbook workbook = new XSSFWorkbook();

			XSSFCellStyle my_style = workbook.createCellStyle();
			XSSFSheet sheet1 = workbook.createSheet("Budget vs Actuals");

			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();

			Font font1 = workbook.createFont();

			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);

			XSSFCellStyle my_style2 = workbook.createCellStyle();

			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(my_style.ALIGN_LEFT);

			ResultSet resultSet = null;

			Row rowheader1 = sheet1.createRow((short) 1);

			org.apache.poi.ss.usermodel.Cell cell;

			cell = rowheader1.createCell(0);
			cell.setCellValue("Budget Status as of Date:");
			cell.setCellStyle(my_style1);

			cell = rowheader1.createCell(1);
			cell.setCellValue(budgetActualsBean.getToDate());

			Row rowheader2 = sheet1.createRow(3);

			cell = rowheader2.createCell(0);
			cell.setCellValue("Vessel");
			cell.setCellStyle(my_style1);

			cell = rowheader2.createCell(1);
			cell.setCellValue(budgetActualsBean.getVesselName());

			List<BudgetActualsDtlBean> budgetAmountList = budgetActualsDAO.getAllocatedAmount(objBudgetActualsBean);

			int count = budgetActualsDAO.getAllocatedCount(objBudgetActualsBean);
			for (int r = 6; r < count * 10; r++) {
				int crow = r;

				BudgetActualsDtlBean budgetActualsDtlBean = budgetAmountList.get(objindx3);

				Row rowheader3 = sheet1.createRow(crow++);

				cell = rowheader3.createCell(0);
				cell.setCellValue("Department");
				cell.setCellStyle(my_style1);

				cell = rowheader3.createCell(1);
				cell.setCellValue(budgetActualsDtlBean.getDepartmentName());

				Row rowheader4 = sheet1.createRow(crow++);

				cell = rowheader4.createCell(0);
				cell.setCellValue("budget code");
				cell.setCellStyle(my_style1);

				cell = rowheader4.createCell(1);
				cell.setCellValue(budgetActualsDtlBean.getBudgetCode());

				Row rowheader41 = sheet1.createRow(crow++);

				cell = rowheader41.createCell(0);
				cell.setCellValue("budget description");
				cell.setCellStyle(my_style1);

				cell = rowheader41.createCell(1);
				cell.setCellValue(budgetActualsDtlBean.getBudgetDesc());

				Row rowheader5 = sheet1.createRow(crow++);

				cell = rowheader5.createCell(3);
				cell.setCellValue("Allocated");
				cell.setCellStyle(my_style1);

				cell = rowheader5.createCell(4);
				cell.setCellValue("Invoices/P.O.");
				cell.setCellStyle(my_style1);

				cell = rowheader5.createCell(5);
				cell.setCellValue("Open Requisitions");
				cell.setCellStyle(my_style1);

				cell = rowheader5.createCell(6);
				cell.setCellValue("Total Spent");
				cell.setCellStyle(my_style1);

				cell = rowheader5.createCell(7);
				cell.setCellValue("Pct");
				cell.setCellStyle(my_style1);

				cell = rowheader5.createCell(8);
				cell.setCellValue("Remaining");
				cell.setCellStyle(my_style1);

				int i = 0, objindx = 0;

				for (i = crow++; i < (crow + 4); i++) {
					BudgetActualsDtlBean budgetActualsDtlBean1 = budgetAmountList.get(objindx);
					Row rowheader6 = sheet1.createRow(i);

					cell = rowheader6.createCell(2);
					cell.setCellValue(budgetActualsDtlBean1.getTerms());
					cell.setCellStyle(my_style1);

					cell = rowheader6.createCell(3);
					cell.setCellValue(budgetActualsDtlBean1.getAllocatedAmount());
					cell.setCellStyle(my_style2);

					cell = rowheader6.createCell(4);
					cell.setCellValue(budgetActualsDtlBean1.getInvoiceLpoAmount());
					cell.setCellStyle(my_style2);

					cell = rowheader6.createCell(5);
					cell.setCellValue(budgetActualsDtlBean1.getOpeningAmount());
					cell.setCellStyle(my_style2);

					cell = rowheader6.createCell(6);
					cell.setCellValue(budgetActualsDtlBean1.getTotalSpendAmount());
					cell.setCellStyle(my_style2);

					cell = rowheader6.createCell(7);
					cell.setCellValue(budgetActualsDtlBean1.getPctAmount());
					cell.setCellStyle(my_style2);

					cell = rowheader6.createCell(8);
					cell.setCellValue(budgetActualsDtlBean1.getBalanceAmount());
					cell.setCellStyle(my_style2);

					objindx++;
				}

				r = i++;
			}
			writeExcel(workbook, filePath);
			msg = "1";
		} else {
			msg = "0";
		}
		return msg;

	}
	@Override
	public String budgetActualsExcelExport(BudgetAllocationBean budgetAllocationBean, String filePath) throws CustomException, IOException {
		 
		String msg = "";
		XSSFWorkbook workbook = new XSSFWorkbook();

		XSSFCellStyle my_style = workbook.createCellStyle();
		XSSFSheet sheet1 = workbook.createSheet("Sheet1");

		my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
		Font font = workbook.createFont();

		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.BLACK.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);

		XSSFCellStyle my_style1 = workbook.createCellStyle();

		Font font1 = workbook.createFont();

		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		XSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(my_style.ALIGN_LEFT);

		
		XSSFCellStyle txtAlignRight = workbook.createCellStyle();
		Font font2 = workbook.createFont();
		font2.setFontHeight( (short) 200);
		font2.setFontName("Arial");
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font2.setFontHeightInPoints( (short) 10);

		txtAlignRight.setFont(font2);
		txtAlignRight.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		txtAlignRight.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		txtAlignRight.setBorderRight(XSSFCellStyle.BORDER_THIN);
		txtAlignRight.setBorderTop(XSSFCellStyle.BORDER_THIN);
		txtAlignRight.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		txtAlignRight.setFillForegroundColor(HSSFColor.WHITE.index);
		txtAlignRight.setFillPattern(txtAlignRight.SOLID_FOREGROUND);
		
		
		XSSFCellStyle totalStyle = workbook.createCellStyle();
		Font font3 = workbook.createFont();
		font3.setFontHeight( (short) 200);
		font3.setFontName("Arial");
		font3.setColor(HSSFColor.BLACK.index);
		font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font3.setFontHeightInPoints( (short) 10);
		totalStyle.setFont(font3);
		totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
		totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
		totalStyle.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		totalStyle.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
		totalStyle.setFillPattern(totalStyle.SOLID_FOREGROUND);
		
		
		XSSFCellStyle totalStyleLeft = workbook.createCellStyle();
	
		totalStyleLeft.setFont(font3);
		totalStyleLeft.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		totalStyleLeft.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		totalStyleLeft.setBorderRight(XSSFCellStyle.BORDER_THIN);
		totalStyleLeft.setBorderTop(XSSFCellStyle.BORDER_THIN);
		totalStyleLeft.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		totalStyleLeft.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
		totalStyleLeft.setFillPattern(totalStyle.SOLID_FOREGROUND);
		
		XSSFCellStyle headerStyle = workbook.createCellStyle();
		headerStyle.setFont(font3);
		headerStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		headerStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		headerStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
		headerStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
		headerStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		headerStyle.setFillForegroundColor(HSSFColor.LAVENDER.index);
		headerStyle.setFillPattern(headerStyle.SOLID_FOREGROUND);
		
		XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
		subHeaderStyle.setFont(font3);
		subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
		subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		subHeaderStyle.setFillForegroundColor(HSSFColor.LIGHT_TURQUOISE.index);
		subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);

			int c=0,crow=0;

			Row row = sheet1.createRow(crow++);
			Cell cell = row.createCell(c++);
			cell.setCellValue("Account Code");
			cell.setCellStyle(headerStyle);

			cell = row.createCell(c++);
			cell.setCellValue("Account Description");
			cell.setCellStyle(headerStyle);
			
			cell = row.createCell(c++);
			cell.setCellValue("Actual");
			cell.setCellStyle(headerStyle);
 
			cell = row.createCell(c++);
			cell.setCellValue("Budget");
			cell.setCellStyle(headerStyle);

			cell = row.createCell(c++);
			cell.setCellValue("Variance");
			cell.setCellStyle(headerStyle);

			cell = row.createCell(c++);
			cell.setCellValue("Variance %");
			cell.setCellStyle(headerStyle);

			int r=1,c1=0;
			DecimalFormat df = new DecimalFormat("##.00");
			double actualTotal=0,budgetTotal=0,actualGt=0,budgetGt=0; 
			
			budgetAllocationBean.setFromDate(budgetAllocationBean.getFromDate());
			budgetAllocationBean.setToDate(budgetAllocationBean.getToDate());
			for(String vesselName: budgetAllocationBean.getVesselCodeList()){
					budgetAllocationBean.setVesselName(vesselName);
					System.out.println("vesselName : "+vesselName);
					BudgetAllocationBean  budgetActObj = budgetActualsDAO.getBudgetActualsExcelData(budgetAllocationBean);
					actualTotal=0;budgetTotal=0;
					
					Row rowheader = sheet1.createRow(r++);
					cell = rowheader.createCell(0);
					cell.setCellValue(vesselName);
					cell.setCellStyle(subHeaderStyle);

					cell = rowheader.createCell(1);
					cell.setCellValue(budgetActObj.getVesselCode());
					cell.setCellStyle(subHeaderStyle);
					
					cell = rowheader.createCell(2);
					cell.setCellValue("");
					cell.setCellStyle(subHeaderStyle);
					
					cell = rowheader.createCell(3);
					cell.setCellValue("");
					cell.setCellStyle(subHeaderStyle);
					
					cell = rowheader.createCell(4);
					cell.setCellValue("");
					cell.setCellStyle(subHeaderStyle);
					
					cell = rowheader.createCell(5);
					cell.setCellValue("");
					cell.setCellStyle(subHeaderStyle);
					
					for(BudgetAllocationDtlBean objDtl:budgetActObj.getBudgetAllocationDtlBeanList()){
							c1=0;
							Row rowDtl = sheet1.createRow(r++);
							cell = rowDtl.createCell(c1++);
							cell.setCellValue(objDtl.getAcctHeadCode());
							cell.setCellStyle(my_style2);
		
							cell = rowDtl.createCell(c1++);
							cell.setCellValue(objDtl.getBudgetDesc());
							cell.setCellStyle(my_style2);
		
							cell = rowDtl.createCell(c1++);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(Double.parseDouble(df.format(objDtl.getActualAmt())));
							cell.setCellStyle(txtAlignRight);
							actualTotal+=objDtl.getActualAmt();
							
							cell = rowDtl.createCell(c1++);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(Double.parseDouble(df.format(objDtl.getAllocatedAmount())));
							cell.setCellStyle(txtAlignRight);
							budgetTotal+=objDtl.getAllocatedAmount();
							
							cell = rowDtl.createCell(c1++);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							cell.setCellValue(Double.parseDouble(df.format(objDtl.getActualAmt()-objDtl.getAllocatedAmount())));
							cell.setCellStyle(txtAlignRight);
							
						
							cell = rowDtl.createCell(c1++);
							cell.setCellType(Cell.CELL_TYPE_NUMERIC);
							if(objDtl.getAllocatedAmount()!=0){
								cell.setCellValue(Double.parseDouble(df.format(((objDtl.getActualAmt()-objDtl.getAllocatedAmount())/objDtl.getAllocatedAmount())*100)));
							}else{
								cell.setCellValue(Double.parseDouble(df.format(((objDtl.getActualAmt()-objDtl.getAllocatedAmount())/1)*100)));
							}
							
							cell.setCellStyle(txtAlignRight);
						}
						c1=0;
						Row rowDtl = sheet1.createRow(r++);
						cell = rowDtl.createCell(c1++);
						cell.setCellValue("Total For "+vesselName);
						cell.setCellStyle(totalStyleLeft);
	
						cell = rowDtl.createCell(c1++);
						cell.setCellValue("");
						cell.setCellStyle(totalStyleLeft);
	
						cell = rowDtl.createCell(c1++);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(df.format(actualTotal));
						cell.setCellStyle(totalStyle);
						actualGt+=actualTotal;
						
						cell = rowDtl.createCell(c1++);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellStyle(totalStyle);
						cell.setCellValue(df.format(budgetTotal));
						
						budgetGt+=budgetTotal;
						
						cell = rowDtl.createCell(c1++);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell.setCellValue(df.format(actualTotal-budgetTotal));
						cell.setCellStyle(totalStyle);
						
												
						cell = rowDtl.createCell(c1++);
						cell.setCellType(Cell.CELL_TYPE_NUMERIC);
						if(budgetTotal!=0){
							cell.setCellValue(df.format(((actualTotal-budgetTotal)/budgetTotal)*100));
						}else{
							cell.setCellValue(df.format(((actualTotal-budgetTotal)/1)*100));
						}
						cell.setCellStyle(totalStyle);
					}
			c1=0;
			Row rowDtl = sheet1.createRow(r++);
			cell = rowDtl.createCell(c1++);
			cell.setCellValue("Grand Total ");
			cell.setCellStyle(totalStyleLeft);

			cell = rowDtl.createCell(c1++);
			cell.setCellValue("");
			cell.setCellStyle(totalStyleLeft);

			cell = rowDtl.createCell(c1++);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(df.format(actualGt));
			cell.setCellStyle(totalStyle);
			
			cell = rowDtl.createCell(c1++);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellStyle(totalStyle);
			cell.setCellValue(df.format(budgetGt));
			
			
			cell = rowDtl.createCell(c1++);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			cell.setCellValue(df.format(actualGt-budgetGt));
			cell.setCellStyle(totalStyle);
			
			
			cell = rowDtl.createCell(c1++);
			cell.setCellType(Cell.CELL_TYPE_NUMERIC);
			if(budgetGt!=0){
				cell.setCellValue(df.format(((actualGt-budgetGt)/budgetGt)*100));
			}else{
				cell.setCellValue(df.format(((actualGt-budgetGt)/budgetGt)*100));
			}
			cell.setCellStyle(totalStyle);
			for (int i=0; i<200; i++){
				sheet1.autoSizeColumn(i);
				}
			
			writeExcel(workbook, filePath);
			msg = "1";
		
		return msg;

	}
	private void writeExcel(XSSFWorkbook myWorkBook, String filePath) throws IOException {
		String l_str_file_out = filePath;
		FileOutputStream fileOut = null;
		// System.out.println("filepath" + l_str_file_out);

		fileOut = new FileOutputStream(l_str_file_out);
		myWorkBook.write(fileOut);

		fileOut.close();

	}



}
