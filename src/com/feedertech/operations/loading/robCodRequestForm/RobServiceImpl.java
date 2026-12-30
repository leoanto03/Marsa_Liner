package com.feedertech.operations.loading.robCodRequestForm;

import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RobServiceImpl implements RobService {

	@Autowired
	RobDAO objDistanceDAO;

	@Override
	public List<RobBean> getRobList(int limit, int offset) throws Exception {
		return objDistanceDAO.getRobList(limit, offset);
	}

	/* @Override
	public RobResultBean getPort() {
		return objDistanceDAO.getPort();
	}
*/
	@Override
	public RobResultBean addDistance(RobBean objDistanceBean) throws Exception {
		return objDistanceDAO.addDistance(objDistanceBean);
	}

	@Override
	public RobBean getrobValues(String robNo) throws Exception {
		return objDistanceDAO.getrobValues(robNo);
	}

	@Override
	public RobResultBean updateRob(RobBean objBean) throws Exception {
		return objDistanceDAO.updateRob(objBean);
	}

	@Override
	public boolean deleteRob(String dNo) throws Exception {
		return objDistanceDAO.deleteRob(dNo);
	}

	@Override
	public void insertFiles(String robId, String originalFilename, String filepath) {
		// TODO Auto-generated method stub
		objDistanceDAO.insertFiles(robId, originalFilename, filepath);
	}


	@Override
	public RobResultBean getdropdown() throws Exception {
		
		return objDistanceDAO.getdropdown();
	}
	

@Override
	public List<RobReportBean> requestForCorrection( RobReportBean obj) throws SQLException {
		return objDistanceDAO.requestForCorrection(obj);
	}

@Override
public void excellexport(RobResultBean objWholeData, String filepath, RobReportBean objValues) 
{
	try
	{
	XSSFWorkbook workbook = new XSSFWorkbook();

	/**
	 * Style For Focus on Header
	 */
	XSSFColor objColr1=new XSSFColor(new java.awt.Color(66,165,245));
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
	XSSFColor objColr=new XSSFColor(new java.awt.Color(66, 165, 245));
	XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
	subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
	subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
	subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
	subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
	subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
	subHeaderStyle.setFillForegroundColor(objColr);
	subHeaderStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);

	Font font1 = workbook.createFont();
	font1.setFontHeight((short) 200);
	font1.setFontName("Arial");
	font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
	font1.setColor(HSSFColor.BLACK.index);
	font1.setFontHeightInPoints((short) 10);
	subHeaderStyle.setFont(font1);

	// Create a blank sheet
	XSSFSheet excelsheet = workbook.createSheet("ROB Report");
	setExcelMainHeader1(excelsheet, mainHeaderStyle);
	String fileName = "";
	
		setExcelSubHeaders(excelsheet, subHeaderStyle);
		objWholeData.setLforexcel(objDistanceDAO.requestForCorrection(objValues));
		setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);
		for (int i = 0; i < 53; i++) {
			excelsheet.autoSizeColumn(i);
	
		fileName = "ROBReport";
	}
	

//	String fileName = objWholeData != null ? "CorrectionAdviceDetail" : "CorrectionAdvice";
	

	writeExcel1(workbook, filepath, fileName);
} catch (Exception e) {
	e.printStackTrace();
}


	
}

private void setExcelMainHeader1(XSSFSheet excelsheet, XSSFCellStyle mainHeaderStyle) {
	Row row = excelsheet.createRow(0);
	excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 22));
	Cell cell = row.createCell(0);
	cell.setCellStyle(mainHeaderStyle);
	cell.setCellValue("ROB Report");
	
}

private void setExcelSubHeaders(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
	int count = 0;
	Row row = excelsheet.createRow(4);
	row.setHeight((short) 700);
	subHeaderStyle.setWrapText(true);

	Cell cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("ROB/COD Code");

	
	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Vessel ");

	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Voyage");

	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Mlo");

	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Pol");

	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Pod");
	
	
	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Slot");
	
	
	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Sailing Date");
	
	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Payer");
	
	
	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Unit 20");

	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue(" Unit 40");


	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("ROB Cost ");

	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("COD Fee ");

	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Empty/Laden ");

	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Chargeable To ");

	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("ROB Reason ");

	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Approver Comments ");

	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Created By ");

	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Created Date ");

	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Status ");
	
	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Approved or Rejected By ");
	
	cell = row.createCell(count++);
	cell.setCellStyle(subHeaderStyle);
	cell.setCellValue("Approved or Rejected Date ");
	
	
	
}
private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, RobResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
	List<RobReportBean> lcontainerBean = objWholeData.getLforexcel();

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

		XSSFColor objColr=new XSSFColor(new java.awt.Color(182, 198, 202));
		my_style2.setFont(font1);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		my_style2.setFillForegroundColor(objColr);
		my_style2.setFillPattern(CellStyle.SOLID_FOREGROUND);
		
		XSSFCellStyle sub_my_style2 = workbook.createCellStyle();
		sub_my_style2.setFont(font1);
		sub_my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		sub_my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		sub_my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		sub_my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		sub_my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		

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
		my_style3.setFillForegroundColor(objColr);
		my_style3.setFillPattern(CellStyle.SOLID_FOREGROUND);
		
		XSSFCellStyle sub_my_style3 = workbook.createCellStyle();
		sub_my_style3.setFont(font2);
		sub_my_style3.setWrapText(true);
		sub_my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		sub_my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		sub_my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
		sub_my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
		sub_my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
		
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

		int rCount = 5;
		int firstSubRow=0,lastRow=0,tempfirstSubRow=0;

		for (int i = 0; i < lcontainerBean.size(); i++) {
			Row row = excelsheet.createRow(rCount++);
			int count = 0;
			Cell cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getRobCode());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getVessel());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getVoyage());

			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getMloName());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getPol());

			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getPod());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getSlotName());

			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getSailingDate());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getPayerName());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getUnit20());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getUnit40());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getRobCost());
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getCodFee());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getEmptyLaden());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getCharge());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getRobReason());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getComments());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getCreatedBy());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getCreatedDate());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getTrade());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getApprovedBy());
			
			cell = row.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(lcontainerBean.get(i).getApprovedDate());
			
			my_style2.setWrapText(false);
			
			firstSubRow =rCount;
//			if(lcontainerBean.get(i).getSubCorrectionReqList().size() > 0){}
			
		}

	} catch (Exception e) {
		e.printStackTrace();
	}
}

private void writeExcel1(XSSFWorkbook workbook, String filePath, String filePathName) {
	String fileName = null;
	fileName = filePath +"/"+ filePathName + ".xlsx";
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
	public boolean update_robInvoice(String robNo,String  invoiceNo){
		return objDistanceDAO.update_robInvoice(robNo, invoiceNo);
	}

	@Override
	public RobResultBean getVoyagePortList(String vesselCode, boolean isAgent, String portList) {
		return objDistanceDAO.getVoyagePortList(vesselCode, isAgent, portList);

	}


}
