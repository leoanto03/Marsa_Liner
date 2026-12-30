package com.feedertech.salesmktg.reports.salesReport;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.ConfigurationProps;


@Service
public class SalesRptServiceImpl implements SalesRptService {

	@Autowired
	SalesRptDAO salesRptDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public SalesRptResultBean getDefaultPortList() {

		return salesRptDAO.getDefaultPortList();

	}
	
	@Override
	public SalesRptResultBean getDefaultSectorList() {

		return salesRptDAO.getDefaultSectorList();

	}	

	@Override
	public String exportToExcel(String sFilePath, SalesRptBean salesRptBean) {
		String number = "";
		
		String Formcode = "F0337";
		String Exporttype=".zip";
		String ExportName="SalesReport";
		try {
			ResultSet rs = salesRptDAO.getSalesRptRs(salesRptBean);

			int numColumns = rs.getMetaData().getColumnCount();

			SXSSFWorkbook wb = new SXSSFWorkbook();
			wb.setCompressTempFiles(true);

			SXSSFSheet sh = (SXSSFSheet) wb.createSheet("Sheet 1");
			sh.setRandomAccessWindowSize(100);// keep 100 rows in memory,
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
			DateFormat dt2 = new SimpleDateFormat("MMM-yyyy");

			ResultSetMetaData rsmd = rs.getMetaData();

			for (int x = 0, j = 1; x < numColumns; x++, j++) {
				Cell cell = heading.createCell(x);
				cell.setCellValue(rsmd.getColumnLabel(j).toUpperCase());
//				System.out.println("print column names");
//				System.out.println(rsmd.getColumnLabel(j));
				
			}

			int rowNumber = 1;
			
			CreationHelper createHelper = wb.getCreationHelper();
			CellStyle dateCellStyle2 = wb.createCellStyle();
			dateCellStyle2.setDataFormat(
				    createHelper.createDataFormat().getFormat("dd-mmm-yy"));
			
			CellStyle dateCellStyle3 = wb.createCellStyle();
			dateCellStyle3.setDataFormat(
				    createHelper.createDataFormat().getFormat("MMM-YY"));

			while (rs.next()) {

				row = sh.createRow(rowNumber);
				
				for (int y = 0, j = 1; y < (numColumns); y++, j++) {
					if (j >= 18 && j <= 49) {
						row.createCell(y).setCellValue(rs.getInt(j));
					}else if (j == 50) {
						row.createCell(y).setCellValue(rs.getDouble(j));
					} else if (j == 5) {
						Date today = dt1.parse(rs.getString(j));
						Cell dateCell = row.createCell(y);
						dateCell.setCellStyle(dateCellStyle2);
						dateCell.setCellValue(today);
					}else if (j == 64) {
						Date today = dt1.parse(rs.getString(j));
						Cell dateCell = row.createCell(y);
						dateCell.setCellStyle(dateCellStyle2);
						dateCell.setCellValue(today);
					}else if (j == 15) {
						Date today = dt2.parse(rs.getString(j));
						Cell dateCell = row.createCell(y);
						dateCell.setCellStyle(dateCellStyle3);
						dateCell.setCellValue(today);
//						row.createCell(y).setCellValue(rs.getString(j));
					}else if ( j == 65 || j == 66 || j == 67 || j == 68 || j == 69 || j == 70 ) {
						row.createCell(y).setCellValue(rs.getInt(j));
					} else {
						row.createCell(y).setCellValue(rs.getString(j));
					}

				}

				rowNumber++;
			}
			
			sFilePath = ConfigurationProps.salesFilePath;
			//sFilePath = "F:\\uploads\\";
//	sFilePath = "/home/paragon/TG/";
	
			Random r = new Random();
			number = String.valueOf(r.nextInt()).substring(1, 3);

			//System.out.println(sFilePath + "SalesReport" + number + ".xlsx");
			FileOutputStream out = new FileOutputStream(sFilePath + "SalesReport" + number + ".xlsx");
			wb.write(out);
			out.close();

			String fileName ="SalesReport" + number + ".xlsx";
			compressFileNew(sFilePath + "SalesReport" + number + ".xlsx", sFilePath + "SalesReport" + number + ".zip",fileName);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (Exception e) {
			e.printStackTrace();

		}

		return "SalesReport" + number;
	}

	
	public static void compressFileNew(String filename, String outfilename, String fileName) {

		try {

			 FileInputStream in = new FileInputStream(filename);
		        // out put file 
		        ZipOutputStream out =new ZipOutputStream(new FileOutputStream(outfilename));
		         // name of file in zip folder 
		        out.putNextEntry(new ZipEntry(fileName)); 

		        byte[] b = new byte[1024];

		        int count;

		        // writing files to new zippedtxt file
		        while ((count = in.read(b)) > 0) {
		            System.out.println();

		         out.write(b, 0, count);
		        }
		        out.close();
		        in.close();

			File file = new File(filename);
			file.delete();

		} catch (Exception e) {
			System.out.println("Exception occurred: " + e);
			e.printStackTrace();			
		}

	}
	
	
	public static void compressFile(String filename, String outfilename) {

		try {

			byte[] buf = new byte[102400]; // read buffer

			int retval; // return value

			// set up input stream
			FileInputStream is = new FileInputStream(filename);

			// set up output stream
			FileOutputStream os = new FileOutputStream(outfilename);
			// wrap output stream in ZipOutputStream
			ZipOutputStream zos = new ZipOutputStream(os);

			// set entry field in zipfile; do this once for each
			// file you're compressing
			zos.putNextEntry(new ZipEntry(filename));

			// read the input file in and write it to the zipfile
			do {
				// read file in from input stream
				retval = is.read(buf, 0, 102400);

				// -1 indicates end of file
				if (retval != -1) {
					// write buffer to output stream
					zos.write(buf, 0, retval);
				}

			} while (retval != -1);
			// close this ZipEntry
			zos.closeEntry();

			// close input stream
			is.close();
			// close output stream
			zos.close();

			File file = new File(filename);
			file.delete();

		} catch (Exception e) {
			System.out.println("Exception occurred: " + e);
		}

	}

	@Override
	public SalesRptResultBean getVoyagePortList(String voyageCode, boolean agent, String userPortStr) {
		// TODO Auto-generated method stub
		return salesRptDAO.getVoyagePortList(voyageCode, agent, userPortStr);
	}

}
