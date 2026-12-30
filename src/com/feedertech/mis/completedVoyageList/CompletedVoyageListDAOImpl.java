package com.feedertech.mis.completedVoyageList;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;

@Repository
public class CompletedVoyageListDAOImpl implements CompletedVoyageListDAO {

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<SelectivityBean> getCompanyList() {
		List<SelectivityBean> companyList = new ArrayList<>();
		try {
			companyList = jdbcTemplate.query(CompletedVoyageListQueryUtil.GET_COMPANY_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return companyList;
	}

	@Override
	public CompletedVoyageListResultBean getViewDetails(CompletedVoyageListBean bean) {
		CompletedVoyageListResultBean objCompletedVoyageListResultBean = new CompletedVoyageListResultBean();
		List<CompletedVoyageListBean> beanList = new ArrayList<>();
		List<CompletedVoyageListBean> beanListNew = new ArrayList<>();
		try {
			jdbcTemplate.execute("Set Datestyle to DMY");
			beanList = jdbcTemplate.query(CompletedVoyageListQueryUtil.GET_COMPLETED_VOYAGE_LIST_OWN, new Object[] { bean.getFromDate(), bean.getToDate(), bean.getCompanyCode() },
					new BeanPropertyRowMapper<>(CompletedVoyageListBean.class));
			beanListNew = jdbcTemplate.query(CompletedVoyageListQueryUtil.GET_COMPLETED_VOYAGE_LIST_THIRD_PARTY,
					new Object[] { bean.getFromDate(), bean.getToDate(), bean.getCompanyCode() }, new BeanPropertyRowMapper<>(CompletedVoyageListBean.class));
			objCompletedVoyageListResultBean.setListBean(beanList);
			objCompletedVoyageListResultBean.setListBeanNew(beanListNew);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCompletedVoyageListResultBean;
	}

	@Override
	public boolean exportCompletedVoyageListExcel(String fromDt, String toDt, String companyCode, String exportFilesPath) {
		
		
		String Formcode = "F3795";
		String Exporttype=".xls";
		String ExportName="CompletedVoyageListExcelExport";
		
		try {

			XSSFWorkbook wb = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = wb.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font = wb.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);
			mainHeaderStyle.setFont(font);

			XSSFCellStyle mainHeaderStyle1 = wb.createCellStyle();
			mainHeaderStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 15);
			mainHeaderStyle1.setFont(font1);

			XSSFCellStyle mainHeaderStyle2 = wb.createCellStyle();
			mainHeaderStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 15);
			mainHeaderStyle2.setFont(font2);

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 150);
			font3.setFontName("Arial");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font3);

			XSSFCellStyle subHeaderStyle1 = wb.createCellStyle();
			subHeaderStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			Font font4 = wb.createFont();
			font4.setFontHeight((short) 150);
			font4.setFontName("Arial");
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setColor(HSSFColor.BLACK.index);
			font4.setFontHeightInPoints((short) 10);
			subHeaderStyle1.setFont(font4);

			Sheet sheet1 = wb.createSheet("COMPLETED VOYAGE LIST - OWN");
			setExcelSubHeader(sheet1, fromDt, toDt, companyCode, subHeaderStyle, subHeaderStyle1);
			setExcelRows(sheet1, wb, fromDt, toDt, companyCode, subHeaderStyle);

			Sheet sheet2 = wb.createSheet("COMPLETED VOYAGE LIST - THIRD PARTY");
			setExcelSubHeaderNew(sheet2, fromDt, toDt, companyCode, subHeaderStyle, subHeaderStyle1);
			setExcelRowsNew(sheet2, wb, fromDt, toDt, companyCode, subHeaderStyle);

			for (int i = 0; i < 9; i++) {
				sheet1.autoSizeColumn(i);
			}

			for (int i = 0; i < 9; i++) {
				sheet2.autoSizeColumn(i);
			}

			String sFileUrl = writeExcel(wb, exportFilesPath);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return true;
	}

	private void setExcelSubHeader(Sheet sheet1, String fromDt, String toDt, String companyCode, XSSFCellStyle subHeaderStyle, XSSFCellStyle subHeaderStyle1) {

		try {

			int rowNumber = 0;
			Row row0 = sheet1.createRow((short) 0);
			row0.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			subHeaderStyle1.setWrapText(true);

			Cell cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VESSEL NAME");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOYAGE CODE");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VESSEL OPERATOR");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SECTOR CODE");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ACTIVITY NAME");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("COMPLETION DATE");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOYAGE STATUS");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle1);
			cell.setCellValue("RVC STATUS");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle1);
			cell.setCellValue("ESTIMATE APPROVAL STATUS");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRowsNew(Sheet sheet1, XSSFWorkbook wb, String fromDt, String toDt, String companyCode, XSSFCellStyle subHeaderStyle) {

		List<CompletedVoyageListBean> bean = new ArrayList<>();
		bean = getCompletedVoyageListDetailsThirdParty(fromDt, toDt, companyCode);

		try {

			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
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

			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 50);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style3.setFont(font2);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rowNumberCount = 1;
			for (CompletedVoyageListBean values : bean) {

				int count = 0;
				Row row0 = sheet1.createRow(rowNumberCount++);

				Cell cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVesselName());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVoyageCode());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVesselOptr());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getSectorCode());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getActivityName());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getCompletionDate());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVoyageStatus());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(values.getRvcStatus());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(values.getEstimateApprovalStatus());

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelSubHeaderNew(Sheet sheet1, String fromDt, String toDt, String companyCode, XSSFCellStyle subHeaderStyle, XSSFCellStyle subHeaderStyle1) {

		try {

			int rowNumber = 0;
			Row row0 = sheet1.createRow((short) 0);
			row0.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			subHeaderStyle1.setWrapText(true);

			Cell cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VESSEL NAME");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOYAGE CODE");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VESSEL OPERATOR");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SECTOR CODE");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ACTIVITY NAME");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("COMPLETION DATE");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOYAGE STATUS");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle1);
			cell.setCellValue("RVC STATUS");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle1);
			cell.setCellValue("ESTIMATE APPROVAL STATUS");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(Sheet sheet1, XSSFWorkbook wb, String fromDt, String toDt, String companyCode, XSSFCellStyle subHeaderStyle) {

		List<CompletedVoyageListBean> bean = new ArrayList<>();
		bean = getCompletedVoyageListDetailsOwn(fromDt, toDt, companyCode);

		try {

			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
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

			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 50);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style3.setFont(font2);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rowNumberCount = 1;
			for (CompletedVoyageListBean values : bean) {

				int count = 0;
				Row row0 = sheet1.createRow(rowNumberCount++);

				Cell cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVesselName());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVoyageCode());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVesselOptr());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getSectorCode());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getActivityName());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getCompletionDate());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVoyageStatus());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(values.getRvcStatus());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(values.getEstimateApprovalStatus());

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private List<CompletedVoyageListBean> getCompletedVoyageListDetailsOwn(String fromDt, String toDt, String companyCode) {
		List<CompletedVoyageListBean> listbean = new ArrayList<>();
		try {
			jdbcTemplate.execute("Set Datestyle to DMY");
			listbean = jdbcTemplate.query(CompletedVoyageListQueryUtil.GET_COMPLETED_VOYAGE_LIST_OWN, new Object[] { fromDt, toDt, companyCode },
					new BeanPropertyRowMapper<>(CompletedVoyageListBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listbean;
	}

	private List<CompletedVoyageListBean> getCompletedVoyageListDetailsThirdParty(String fromDt, String toDt, String companyCode) {
		List<CompletedVoyageListBean> listbean = new ArrayList<>();
		try {
			jdbcTemplate.execute("Set Datestyle to DMY");
			listbean = jdbcTemplate.query(CompletedVoyageListQueryUtil.GET_COMPLETED_VOYAGE_LIST_THIRD_PARTY, new Object[] { fromDt, toDt, companyCode },
					new BeanPropertyRowMapper<>(CompletedVoyageListBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listbean;
	}

	private String writeExcel(XSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/CompletedVoyageListExcelExport.xls";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url = path + "/CompletedVoyageListExcelExport.xls";
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
		return url;
	}

}
