package com.feedertech.master.port;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFSheet;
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
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.google.common.base.Optional;

@Service
public class PortMasterServiceImpl implements PortMasterService {

	@Autowired
	PortMasterDAO objPortMasterDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<PortMasterBean> getPortMasterList() throws Exception {
		return objPortMasterDAO.getPortMasterList();
	}

	@Override
	@Transactional
	public boolean addPortMasterInfo(PortMasterBean ObjPortMasterDto, String userId) throws CustomException {
		return objPortMasterDAO.addPortMasterInfo(ObjPortMasterDto, userId);
	}

	@Override
	@Transactional
	public boolean updatePortMasterInfo(PortMasterBean ObjPortMasterDto, String userId) throws CustomException {
		return objPortMasterDAO.updatePortMasterInfo(ObjPortMasterDto, userId);
	}

	@Override
	public PortMasterResultBean getCountryInfo() throws Exception {
		return objPortMasterDAO.getCountryInfo();
	}

	@Override
	public boolean addDocksInfo(String docksName) throws CustomException {

		return objPortMasterDAO.addDocksInfo(docksName);
	}

	@Override
	public boolean deleteDockeInfo(String docksId) throws CustomException {

		return objPortMasterDAO.deleteDockeInfo(docksId);
	}

	@Override
	public boolean addBerthsInfo(String berthsName) throws CustomException {

		return objPortMasterDAO.addBerthsInfo(berthsName);
	}

	@Override
	public boolean deleteBrethsInfo(String berthsId) throws CustomException {

		return objPortMasterDAO.deleteBrethsInfo(berthsId);
	}

	@Override
	public PortMasterResultBean getDocksInfo() throws Exception {
		return objPortMasterDAO.getDocksInfo();
	}

	@Override
	public PortMasterResultBean getBerthsInfo() throws Exception {
		return objPortMasterDAO.getBerthsInfo();
	}

	@Override
	@Transactional
	public boolean deletePortMasterInfo(String objPortMasterId) throws Exception {
		return objPortMasterDAO.deletePortMasterInfo(objPortMasterId);
	}

	@Override
	public PortMasterBean getPortMasterInfo(String objPortMasterId) throws Exception {

		return objPortMasterDAO.getPortMasterInfo(objPortMasterId);
	}

	@Override
	public List getPort() throws Exception {
		return objPortMasterDAO.getPort();
	}

	@Override
	public List getPortTerminal() throws Exception {
		return objPortMasterDAO.getPortTerminal();
	}

	@Override
	public List<PortMasterBean> getPortMasterListExcel() throws CustomException {
		// TODO Auto-generated method stub
		return objPortMasterDAO.getPortMasterListExcel();
	}

	@Override
	public void excellexport(PortMasterResultBean objWholeData, String filepath, String fileNme) {
		
		
		String Formcode = "F0039";
		String Exporttype=".xlsx";
		String ExportName="port master";

		try {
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
			XSSFSheet excelsheet = workbook.createSheet("PortMaster");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "PortMaster";
			}
			writeExcel(workbook, filepath, fileName);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, PortMasterResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
		List<PortMasterBean> lcontainerBean = objWholeData.getObjPortMasterExcel();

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
				int count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getPortCode());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getPortName());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getPortType());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getDocksName());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getRtg());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getRmqc());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getRmgc());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getNoOfCranes());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getPortStatus());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getBreachName());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getQgc());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getReferPoints());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getReachStack());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				//cell.setCellValue((lcontainerBean.get(i).getTransFreeDays());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getIcd());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getEmptyHandlers());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCountryName());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getWebsiteAddress());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getPortEmail());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getPortIsoCode());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getEmpName());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getModifiedDate());
				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 20));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("PortMaster");

	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port Code ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port Name");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port Type");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Docks");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RTG");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RMQC");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RMGC");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("No.of Cranes");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Active");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Berths");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QGC");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Refer Points");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Reach Stack");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Transhipment Free days");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ICD / Rail");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Empty Handlers");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Country Name");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Website Address");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port Email");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port ISO Code");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Modified By");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Modified Date");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("PortMaster")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/PortMaster.xlsx";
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
	public PortMasterBean getmulport(String objPortMasterId) throws Exception {
		// TODO Auto-generated method stub
		return objPortMasterDAO.getmulport(objPortMasterId);
	}

	@Override
	public PortMasterResultBean queryMasterInfo(PortMasterBean bean, String userId) {
	
		return objPortMasterDAO.queryMasterInfo(bean, userId);
	}

	@Override
	public PortMasterResultBean exportQueryEditor(String exportFilesPath, PortMasterBean objWholeData) {
		
		
		String Formcode = "F3626";
		String Exporttype=".xls";
		String ExportName="Query";

		PortMasterResultBean res = new PortMasterResultBean();

		HSSFWorkbook workbook = new HSSFWorkbook();
		UserDetail userDetails = (UserDetail) SecurityContextHolder
				.getContext().getAuthentication().getPrincipal();
		/*DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		LocalDate localDate = LocalDate.now();
		System.out.println(dtf.format(localDate));*/

		try{
			List<Map<String, Object>> row = objPortMasterDAO.list(objWholeData);
			
	        String path=ConfigurationProps.exportFilesPath;
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			
			HSSFCellStyle my_style13 = workbook.createCellStyle();
			my_style13.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style13.setAlignment(my_style13.ALIGN_CENTER);		
			HSSFWorkbook hwb = new HSSFWorkbook();
			HSSFPalette palette = hwb.getCustomPalette();

			HSSFColor myColor = palette.findSimilarColor(0, 153, 153);

			short palIndex = myColor.getIndex();

			my_style13.setFillForegroundColor(palIndex);		
			my_style13.setFillPattern(my_style13.SOLID_FOREGROUND);
			
			HSSFCellStyle styAlgnLft = workbook.createCellStyle();
			styAlgnLft.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setAlignment(styAlgnLft.ALIGN_LEFT);
			
			HSSFCellStyle styAlgnRht = workbook.createCellStyle();
			styAlgnRht.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setAlignment(styAlgnRht.ALIGN_RIGHT);
			styAlgnRht.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			
			
			

			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			
			
			HSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style10.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style10.setFillForegroundColor(HSSFColor.CORAL.index);
			my_style10.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style10.setFillPattern(my_style.SOLID_FOREGROUND);
			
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
			my_style1.setFont(font1);
			
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			

			HSSFCellStyle my_style22 = workbook.createCellStyle();
			my_style22.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style22.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_style22.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style22.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style22.setFillForegroundColor(HSSFColor.GREEN.index);
			
			HSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style5.setFont(font2);
			
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			int record1=0;
			
			HSSFSheet excelSheet1 = workbook.createSheet("Query");
		int gstHeaderSize=10;
		
			
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			 
			Row rowSGST = excelSheet1.createRow(record1++);
			rowSGST.setHeight((short) 350);
			setExcelMainHeader1(excelSheet1, my_style,gstHeaderSize,"Query Runner");
			
			setExcelHeader2(excelSheet1, my_style13, row);
			setListValues(excelSheet1, styAlgnLft,styAlgnRht, row);
			
			
			
			for (int i = 0; i < 20; i++) {
				excelSheet1.autoSizeColumn(i);
			}
			
			
			
			HSSFCellStyle new_sheet_space = workbook.createCellStyle();
			HSSFCellStyle old_sheet_space = workbook.createCellStyle();
			Cell newcell;
			
			
			HSSFFont fonts = workbook.createFont();
			fonts.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
			
			
			System.out.println("path"+path);
			
			String sFileUrl = writeExcel1(workbook, path,"Query");
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			res.setSuccess(true);
		
			}catch(Exception e){
				e.printStackTrace();
			}
			return res;
		
		
	}

	private String writeExcel1(HSSFWorkbook workbook, String path, String fileName) {



        Date currentDate = new Date();
        
    	String sOutFile = path + "/Query.xls";
		//String sOutFile = path + "Query.xls";
		
		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(sOutFile);
			workbook.write(fileOut);
			url =sOutFile;
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		System.out.println(url);
		return url;
	
	}

	private void setListValues(HSSFSheet excelSheet1, HSSFCellStyle styAlgnLft, HSSFCellStyle styAlgnRht, List<Map<String, Object>> reportHeader) {

		try {
			int record=6;
			
			
			int j;
for (Map<String, Object> map : reportHeader) {
	Row row = excelSheet1.createRow((short) record);
	j=0;
            	
                for (Map.Entry<String, Object> entry : map.entrySet()) {
            
                	Optional<Object> value=Optional.fromNullable(entry.getValue());
                	//System.out.println("is present" +value.isPresent());

                    if(value.isPresent()){
                    	Cell cell = row.createCell(j);
                    	cell.setCellStyle(styAlgnLft);
                    	cell.setCellValue(entry.getValue().toString());
                    	excelSheet1.autoSizeColumn(j);
                    	j++;

                    }
                    else{
                    	Cell cell = row.createCell(j);
                    	cell.setCellStyle(styAlgnLft);
                    	cell.setCellValue("-");
                    	excelSheet1.autoSizeColumn(j);
                    	
						
						j++;

                    }
					
                    
                    
                    
                }
                
                record = record + 1;
                
            }
			
	
		} catch (Exception e) {
			e.printStackTrace();
		}
	
		
	}

	private void setExcelHeader2(HSSFSheet excelSheet1, HSSFCellStyle my_style13, List<Map<String, Object>> reportHeader) {

		try {

			Row row = excelSheet1.createRow((short) 5);
			row.setHeight((short) 350);

			for (int i = 0; i < 20; i++) {
				excelSheet1.autoSizeColumn(i);
			}

			
			int j=0;
			for (Map<String, Object> map : reportHeader) {
            	
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                
                    
                    Cell cell = row.createCell(j);
					cell.setCellStyle(my_style13);
					if(entry.getKey() != null || entry.getKey()!="") {
						cell.setCellValue(entry.getKey());
					}
					
					else {
						cell.setCellValue("-");
					}
					
					excelSheet1.autoSizeColumn(j);
                    
                    j++;
                    
                }
                
                break;
                
            }

		} catch (Exception e) {
			e.printStackTrace();
		}
	
		
	}

	private void setExcelMainHeader1(HSSFSheet excelSheet1, HSSFCellStyle my_style, int gstHeaderSize, String header) {

		
		Row row = excelSheet1.createRow((short) 0);
		row.setHeight((short)100);
		excelSheet1.addMergedRegion(new CellRangeAddress(0, 2, 0, 24));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(header);
		cell.setCellStyle(my_style);
		 
	
		
	}
	
	@Override
	public PortMasterResultBean getOnloadVal() {
		return objPortMasterDAO.getOnloadVal();
	}
	
	@Override
	public PortMasterResultBean gettableList(String schematype, String tabletype) {
		return objPortMasterDAO.gettableList(  schematype,   tabletype);
	}
	
	@Override
	public PortMasterResultBean getdbscript( PortMasterBean bean) {
		return objPortMasterDAO.getdbscript(bean);
	}

	@Override
	public PortMasterResultBean searchDbObject(String searchText) {
		return objPortMasterDAO.searchDbObject(searchText);
	}

	@Override
	public PortMasterResultBean generateInsertScript(PortMasterBean bean) {
		return objPortMasterDAO.generateInsertScript(bean);
	}

}
