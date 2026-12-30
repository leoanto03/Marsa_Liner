package com.feedertech.operations.vesselreport.noonReport;

import java.io.FileOutputStream;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Random;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;

@Transactional
@Service
public class NoonReportServiceImpl implements NoonReportService {

	@Autowired
	NoonReportDao noonReportDao;

	@Autowired
	CommonUtilityDAO commonDao;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public NoonReportResultBean getNoonReportList(NoonReportBean bean, boolean isAgent, String userPort) {
		NoonReportResultBean resultBean = noonReportDao.getNoonReportList(bean, isAgent, userPort);
		return resultBean;
	}
	
	@Override
	public NoonReportBean geteditNoonReport(String noonid) {
		NoonReportBean bean = noonReportDao.geteditNoonReport(noonid);
		return bean;
	}


	@Override
	public String exportToExcel(String sFilePath) {
		String number = "";
		
		String Formcode = "F3668";
		String Exporttype=".xlsx";
		String ExportName="NoonReport";
		try {
			ResultSet rs = noonReportDao.getNoonRptRs();

			int numColumns = rs.getMetaData().getColumnCount();

			SXSSFWorkbook wb = new SXSSFWorkbook();
			wb.setCompressTempFiles(true);

			SXSSFSheet sh = (SXSSFSheet) wb.createSheet("Sheet 1");
			sh.setRandomAccessWindowSize(100);// keep 100 rows in memory,
			

			CellStyle my_style = wb.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
												// exceeding
			Row row = null; // rows will be flushed to disk
			Row heading = sh.createRow(0);

			CellStyle dateCellStyle = wb.createCellStyle();
			DataFormat dataFormat = wb.createDataFormat();
			short format = dataFormat.getFormat("dd-mmm-yy");
			dateCellStyle.setDataFormat(format);
			
			CellStyle dateCellStyle1 = wb.createCellStyle();
			DataFormat dataFormat1 = wb.createDataFormat();
			short format1 = dataFormat1.getFormat("mmm-yy");
			dateCellStyle1.setDataFormat(format1);
			
			
			DateFormat dt1 = new SimpleDateFormat("dd MMM yyyy");
			DateFormat dt2 = new SimpleDateFormat("dd-MMM-yy");

			ResultSetMetaData rsmd = rs.getMetaData();

			for (int x = 0, j = 1; x < numColumns; x++, j++) {
				Cell cell = heading.createCell(x);
				cell.setCellValue(rsmd.getColumnLabel(j).toUpperCase());
				cell.setCellStyle(my_style);
				System.out.println("print column names");
				System.out.println(rsmd.getColumnLabel(j));
				
			}

			int rowNumber = 1;
			
			CreationHelper createHelper = wb.getCreationHelper();
			CellStyle dateCellStyle2 = wb.createCellStyle();
			dateCellStyle2.setDataFormat(
				    createHelper.createDataFormat().getFormat("dd-mmm-yy"));
			
			CellStyle dateCellStyle3 = wb.createCellStyle();
			dateCellStyle3.setDataFormat(
				    createHelper.createDataFormat().getFormat("mmm-yy"));

			while (rs.next()) {

				row = sh.createRow(rowNumber);
				
				for (int y = 0, j = 1; y < (numColumns); y++, j++) {
					if (j >= 20 && j <= 0) {
						row.createCell(y).setCellValue(rs.getString(j));
					}else if (j > 20) {
						row.createCell(y).setCellValue(rs.getDouble(j));
					} else {
						row.createCell(y).setCellValue(rs.getString(j));
					}

				}

				rowNumber++;
			}
			
			//sFilePath = "/home/paragon-anandan/Downloads/Anandh/salerpt/";
	
			Random r = new Random();
			number = String.valueOf(r.nextInt()).substring(1, 3);

			//System.out.println(sFilePath + "SalesReport" + number + ".xlsx");
			FileOutputStream out = new FileOutputStream(sFilePath + "/NoonReport.xlsx");
			wb.write(out);
			out.close();
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();

		}

		return "NoonReport";
	}

	
}
