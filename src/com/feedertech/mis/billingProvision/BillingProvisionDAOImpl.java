package com.feedertech.mis.billingProvision;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.finance.controlscreen.vendorPortMapping.VendorPortMappingService;
import com.feedertech.finance.jvoucher.JournalVoucherBean;
import com.feedertech.finance.jvoucher.JournalVoucherDTO;
import com.feedertech.finance.jvoucher.JournalVoucherQueryUtil;
import com.feedertech.finance.transaction.cashbankpayment.CashBankPaymentQueryUtil;
import com.feedertech.master.user.UserDetail;

@Repository
public class BillingProvisionDAOImpl implements BillingProvisionDAO {

	@Autowired
	DataSource dataSource;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	private VendorPortMappingService vendorPortMappingService;

	@Override
	public List<SelectivityBean> getCompanyList() {
		List<SelectivityBean> companyList = new ArrayList<>();
		try {
			companyList = jdbcTemplate.query(BillingProvisionQueryUtil.GET_COMPANY_LIST, new BeanPropertyRowMapper<>(SelectivityBean.class));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return companyList;
	}

	@Override
	public BillingProvisionResultBean getViewDetails(BillingProvisionBean bean) {
		BillingProvisionResultBean objBillingProvisionResultBean = new BillingProvisionResultBean();
		List<BillingProvisionBean> beanList = new ArrayList<>();
		List<BillingProvisionBean> beanListNew = new ArrayList<>();
		Double ownTotal = 0.0, tpTotal = 0.0;
		try {
			jdbcTemplate.execute("Set Datestyle to DMY");
			beanList = jdbcTemplate.query(BillingProvisionQueryUtil.GET_BILLING_PROVISION_LIST_OWN, new Object[] { bean.getTillDate(), bean.getCompanyCode() },
					new BeanPropertyRowMapper<>(BillingProvisionBean.class));
			beanListNew = jdbcTemplate.query(BillingProvisionQueryUtil.GET_BILLING_PROVISION_LIST_THIRD_PARTY, new Object[] { bean.getTillDate(), bean.getCompanyCode() },
					new BeanPropertyRowMapper<>(BillingProvisionBean.class));
			ownTotal = jdbcTemplate.queryForObject(BillingProvisionQueryUtil.GET_BILLING_PROVISION_LIST_TOTAL, new Object[] { bean.getTillDate(), bean.getCompanyCode() },
					Double.class);
			tpTotal = jdbcTemplate.queryForObject(BillingProvisionQueryUtil.GET_BILLING_PROVISION_LIST_TOTAL_THIRD_PARTY,
					new Object[] { bean.getTillDate(), bean.getCompanyCode() }, Double.class);
			objBillingProvisionResultBean.setListBean(beanList);
			objBillingProvisionResultBean.setListBeanNew(beanListNew);
			objBillingProvisionResultBean.setTotalProvisionAmountOwn(ownTotal);
			objBillingProvisionResultBean.setTotalProvisionAmountTp(tpTotal);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBillingProvisionResultBean;
	}

	@Override
	public String exportBillingProvisionExcel(String tillDate, String companyCode, String exportFilesPath, boolean excelFlag) {
		String fileName = "";
		
		
		String Formcode = "F3796";
		String Exporttype=".xlsx";
		String ExportName="BillingProvisionExcelExport";
		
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

			Sheet sheet1 = wb.createSheet("OWN VOYAGE LIST");
			setExcelSubHeader(sheet1, tillDate, companyCode, subHeaderStyle, subHeaderStyle1);
			setExcelRows(sheet1, wb, tillDate, companyCode, subHeaderStyle, excelFlag);

			Sheet sheet2 = wb.createSheet("THIRD PARTY VOYAGE LIST");
			setExcelSubHeaderNew(sheet2, tillDate, companyCode, subHeaderStyle, subHeaderStyle1);
			setExcelRowsNew(sheet2, wb, tillDate, companyCode, subHeaderStyle, excelFlag);

			for (int i = 0; i < 9; i++) {
				sheet1.autoSizeColumn(i);
			}

			for (int i = 0; i < 9; i++) {
				sheet2.autoSizeColumn(i);
			}

			fileName = writeExcel(wb, exportFilesPath, tillDate);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return fileName;
	}

	private void setExcelSubHeader(Sheet sheet1, String tillDate, String companyCode, XSSFCellStyle subHeaderStyle, XSSFCellStyle subHeaderStyle1) {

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
			cell.setCellValue("SECTOR CODE");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BL NO");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CUSTOMER");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle1);
			cell.setCellValue("TOTAL TEUS");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle1);
			cell.setCellValue("PROVISION AMOUNT");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRowsNew(Sheet sheet2, XSSFWorkbook wb, String tillDate, String companyCode, XSSFCellStyle subHeaderStyle, boolean excelFlag) {

		List<BillingProvisionBean> bean = new ArrayList<>();
		bean = getBillingProvisionDetailsThirdParty(tillDate, companyCode, excelFlag);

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
			for (BillingProvisionBean values : bean) {

				int count = 0;
				Row row0 = sheet2.createRow(rowNumberCount++);

				Cell cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVesselName());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getVoyageCode());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getSectorCode());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getBlNo());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getPortCode());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getPodCode());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getCustomerName());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(values.getTotalTues());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(values.getProvisionAmount());

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelSubHeaderNew(Sheet sheet2, String tillDate, String companyCode, XSSFCellStyle subHeaderStyle, XSSFCellStyle subHeaderStyle1) {

		try {

			int rowNumber = 0;
			Row row0 = sheet2.createRow((short) 0);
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
			cell.setCellValue("SECTOR CODE");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BL NO");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CUSTOMER");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle1);
			cell.setCellValue("TOTAL TEUS");

			cell = row0.createCell(rowNumber++);
			cell.setCellStyle(subHeaderStyle1);
			cell.setCellValue("PROVISION AMOUNT");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(Sheet sheet1, XSSFWorkbook wb, String tillDate, String companyCode, XSSFCellStyle subHeaderStyle, boolean excelFlag) {

		List<BillingProvisionBean> bean = new ArrayList<>();
		bean = getBillingProvisionDetailsOwn(tillDate, companyCode, excelFlag);
		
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
			for (BillingProvisionBean values : bean) {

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
				cell.setCellValue(values.getSectorCode());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getBlNo());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getPortCode());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getPodCode());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getCustomerName());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(values.getTotalTues());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(values.getProvisionAmount());

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private List<BillingProvisionBean> getBillingProvisionDetailsOwn(String tillDate, String companyCode, boolean excelFlag) {
		List<BillingProvisionBean> listbean = new ArrayList<>();
		try {
			jdbcTemplate.execute("Set Datestyle to DMY");
			if(excelFlag) {
				listbean = jdbcTemplate.query(BillingProvisionQueryUtil.GET_BILLING_PROVISION_OWN_APPROVE_LIST, new Object[] { tillDate, companyCode },
						new BeanPropertyRowMapper<>(BillingProvisionBean.class));
			} else {
				listbean = jdbcTemplate.query(BillingProvisionQueryUtil.GET_BILLING_PROVISION_LIST_OWN, new Object[] { tillDate, companyCode },
						new BeanPropertyRowMapper<>(BillingProvisionBean.class));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listbean;
	}

	private List<BillingProvisionBean> getBillingProvisionDetailsThirdParty(String tillDate, String companyCode, boolean excelFlag) {
		List<BillingProvisionBean> listbean = new ArrayList<>();
		try {
			jdbcTemplate.execute("Set Datestyle to DMY");
			if(excelFlag) {
				listbean = jdbcTemplate.query(BillingProvisionQueryUtil.GET_BILLING_PROVISION_OWN_THIRD_PARTY_LIST, new Object[] { tillDate, companyCode },
						new BeanPropertyRowMapper<>(BillingProvisionBean.class));	
			} else {
				listbean = jdbcTemplate.query(BillingProvisionQueryUtil.GET_BILLING_PROVISION_LIST_THIRD_PARTY, new Object[] { tillDate, companyCode },
						new BeanPropertyRowMapper<>(BillingProvisionBean.class));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return listbean;
	}

	private String writeExcel(XSSFWorkbook myWorkBook, String path, String tillDate) {
		
		String[] parts = tillDate.split("/");
		String month = parts[1], year = parts[2], fileName = "";

		String sOutFile = path + "/BillingProvisionExcelExport-" + month + "-" + year + ".xlsx";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
			fileOut = new FileOutputStream(sOutFile);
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
		fileName = "BillingProvisionExcelExport-" + month + "-" + year + ".xlsx";
		return fileName;
	}

	@Override
	@Transactional
	public BillingProvisionResultBean approveProvision(BillingProvisionBean objBillingProvisionBean) {
		BillingProvisionResultBean BillingProvisionResultBean = new BillingProvisionResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			List<BillingProvisionBean> ownVoyageList = objBillingProvisionBean.getOwnVoyageList();
			List<BillingProvisionBean> tpVoyageList = objBillingProvisionBean.getTpVoyageList();
			if (ownVoyageList == null) {
				ownVoyageList = new ArrayList<>();
				objBillingProvisionBean.setOwnVoyageList(ownVoyageList);
			}
			if (tpVoyageList == null) {
				tpVoyageList = new ArrayList<>();
				objBillingProvisionBean.setTpVoyageList(tpVoyageList);
			}
			String journalNumber = "", sRefNo = "";
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			int month = 0, year = 0;
			try {
				LocalDate localDate = LocalDate.parse(objBillingProvisionBean.getBillApprovedDate(), formatter);
				month = localDate.getMonthValue();
				year = localDate.getYear();
			} catch (DateTimeParseException e) {
				System.out.println("Error: " + e.getMessage());
			}
			journalNumber = generateJournalNumber_New(objBillingProvisionBean.getCompanyCode(), objBillingProvisionBean.getBillApprovedDate());
			sRefNo = getRefernce(objBillingProvisionBean.getCompanyCode(), journalNumber, String.valueOf(year).substring(2));
			jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_HEADER, new Object[] { journalNumber, objBillingProvisionBean.getBillApprovedDate(),
					"Billing Provision Of - " + month + "- " + year, "M001", objBillingProvisionBean.getCompanyCode(), sRefNo, userDetails.getUserId() });
			if (!journalNumber.equalsIgnoreCase("")) {
				String destinationPath = ConfigurationProps.exportFilesPath;
				String originalDestinationPath = ConfigurationProps.quotationFilesPath + "/" + journalNumber;
				File destDir = new File(destinationPath);
				if (!destDir.exists() && !destDir.mkdirs()) {
					throw new IOException("Failed to create directory: " + destinationPath);
				}
				File journalDir = new File(originalDestinationPath);
				if (!journalDir.exists() && !journalDir.mkdirs()) {
					throw new IOException("Failed to create directory: " + originalDestinationPath);
				}
				File originalFile = new File(destinationPath + "/" + objBillingProvisionBean.getFileName());
				File destinationFile = new File(originalDestinationPath + "/" + objBillingProvisionBean.getFileName());
				copyFile(originalFile, destinationFile);
				vendorPortMappingService.insertFiles(journalNumber, objBillingProvisionBean.getFileName(),
						originalDestinationPath);
			}
			int iJvDtlCount = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) + 1 from billing_provision ", new Object[] {}, Integer.class);
			int sl_no = 1;
			for (BillingProvisionBean objBillingProvisionBeanNew : ownVoyageList) {
				String arr[] = objBillingProvisionBeanNew.getVoyageCode().split("-");
				String vesselCode = arr[0];
				String arr1[] = objBillingProvisionBeanNew.getPortCode().split("-");
				String portSeq = arr1[0];
				String portCode = arr1[1];
				String arr2[] = objBillingProvisionBeanNew.getPodCode().split("-");
				String podSeq = arr2[0];
				String podCode = arr2[1];
				/*int iJvDtlCount = 1, sl_no = 0;
				sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from JOURNALVOUCHER_DTL where journal_no = ? ", new Object[] { journalNumber }, Integer.class);
				iJvDtlCount = 1 + sl_no;*/
				String remarks = "Billing Provision For The Month of - " + month + "-" + year + "-" + objBillingProvisionBeanNew.getVoyageCode();
				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "10090018", "USD", 1.000, objBillingProvisionBeanNew.getActualAmount(), 0, remarks, null,
								objBillingProvisionBeanNew.getVoyageCode(), vesselCode, objBillingProvisionBeanNew.getSectorCode(), "1009",
								objBillingProvisionBeanNew.getActualAmount(), 0, sl_no, null, null, portCode, null, null, null, null, null,
								objBillingProvisionBean.getCompanyCode(), null, null, null, portSeq, sRefNo, null, null, null });
				sl_no++;
				jdbcTemplate.update(BillingProvisionQueryUtil.SAVE_BILLING_PROVISION,
						new Object[] { iJvDtlCount, objBillingProvisionBeanNew.getVoyageCode(), portCode, portSeq, podCode, podSeq, objBillingProvisionBeanNew.getBlNo(),
								objBillingProvisionBeanNew.getLoadingId(), objBillingProvisionBeanNew.getTotalTues(), objBillingProvisionBeanNew.getProvisionAmount(),
								objBillingProvisionBeanNew.getActualAmount(), journalNumber, "S", objBillingProvisionBean.getBillApprovedDate(), userDetails.getUserId() });
				iJvDtlCount++;
				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "40000011", "USD", 1.000, 0, objBillingProvisionBeanNew.getActualAmount(), remarks, null,
								objBillingProvisionBeanNew.getVoyageCode(), vesselCode, objBillingProvisionBeanNew.getSectorCode(), "4000", 0,
								objBillingProvisionBeanNew.getActualAmount(), sl_no, null, null, portCode, null, null, null, null, null,
								objBillingProvisionBean.getCompanyCode(), null, null, null, portSeq, sRefNo, null, null, null });
				sl_no++;
			}
			for (BillingProvisionBean objBillingProvisionBeanNew : tpVoyageList) {
				String arr[] = objBillingProvisionBeanNew.getVoyageCode().split("-");
				String vesselCode = arr[0];
				String arr1[] = objBillingProvisionBeanNew.getPortCode().split("-");
				String portSeq = arr1[0];
				String portCode = arr1[1];
				String arr2[] = objBillingProvisionBeanNew.getPodCode().split("-");
				String podSeq = arr2[0];
				String podCode = arr2[1];
				/*int iJvDtlCount = 1, sl_no = 0;
				sl_no = jdbcTemplate.queryForObject("select coalesce(max(sl_no),0) from JOURNALVOUCHER_DTL where journal_no = ? ", new Object[] { journalNumber }, Integer.class);
				iJvDtlCount = 1 + sl_no;*/
				String remarks = "Billing Provision For The Month of - " + month + "-" + year + "-" + objBillingProvisionBeanNew.getVoyageCode();
				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "10090018", "USD", 1.000, objBillingProvisionBeanNew.getActualAmount(), 0, remarks, null,
								objBillingProvisionBeanNew.getVoyageCode(), vesselCode, objBillingProvisionBeanNew.getSectorCode(), "1009",
								objBillingProvisionBeanNew.getActualAmount(), 0, sl_no, null, null, portCode, null, null, null, null, null,
								objBillingProvisionBean.getCompanyCode(), null, null, null, portSeq, sRefNo, null, null, null });
				sl_no++;
				jdbcTemplate.update(BillingProvisionQueryUtil.SAVE_BILLING_PROVISION,
						new Object[] { iJvDtlCount, objBillingProvisionBeanNew.getVoyageCode(), portCode, portSeq, podCode, podSeq, objBillingProvisionBeanNew.getBlNo(),
								objBillingProvisionBeanNew.getLoadingId(), objBillingProvisionBeanNew.getTotalTues(), objBillingProvisionBeanNew.getProvisionAmount(),
								objBillingProvisionBeanNew.getActualAmount(), journalNumber, "T", objBillingProvisionBean.getBillApprovedDate(), userDetails.getUserId() });
				iJvDtlCount++;
				jdbcTemplate.update(EstimatesQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, "40000011", "USD", 1.000, 0, objBillingProvisionBeanNew.getActualAmount(), remarks, null,
								objBillingProvisionBeanNew.getVoyageCode(), vesselCode, objBillingProvisionBeanNew.getSectorCode(), "4000", 0,
								objBillingProvisionBeanNew.getActualAmount(), sl_no, null, null, portCode, null, null, null, null, null,
								objBillingProvisionBean.getCompanyCode(), null, null, null, portSeq, sRefNo, null, null, null });
				sl_no++;
			}
			List<BillingProvisionBean> listBean = new ArrayList<>();
			listBean = jdbcTemplate.query(BillingProvisionQueryUtil.GET_BILLING_PROVISION_POSTED_JV_LIST, new Object[] {}, new BeanPropertyRowMapper<>(BillingProvisionBean.class));
			for (BillingProvisionBean objBillingProvisionBeanNew : listBean) {
				String nextdate = jdbcTemplate.queryForObject(
						"SELECT TO_CHAR('" + objBillingProvisionBean.getBillApprovedDate() + "'::date + INTERVAL '1 day','DD/MM/YYYY') AS month_name", String.class);
				String newJournalNo = reverseJVVoucher(objBillingProvisionBeanNew, nextdate);
				if (!newJournalNo.equalsIgnoreCase("")) {
					jdbcTemplate.update(BillingProvisionQueryUtil.UPDATE_REVERSED_JV_NO, new Object[] { newJournalNo.trim(), objBillingProvisionBeanNew.getJournalNo() });
					BillingProvisionResultBean.setSuccess(true);
				} else {
					BillingProvisionResultBean.setSuccess(false);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			BillingProvisionResultBean.setSuccess(false);
		}
		return BillingProvisionResultBean;
	}

	public static void copyFile(File sourceFile, File destinationFile) throws IOException {
		// Create InputStream and OutputStream
		try (InputStream in = new FileInputStream(sourceFile);
				OutputStream out = new FileOutputStream(destinationFile)) {

			byte[] buffer = new byte[4096]; // Buffer size
			int bytesRead;

			// Read from the source file and write to the destination file
			while ((bytesRead = in.read(buffer)) != -1) {
				out.write(buffer, 0, bytesRead);
			}
			System.out.println("File copied successfully.");
		}
	}

	public String generateJournalNumber_New(String sCompanyCode, String receiptDate) throws ParseException {

		String sLocnName = "";
		List<Map<String, Object>> locnNameRows = jdbcTemplate.queryForList(CashBankPaymentQueryUtil.GET_LOCATION_WITH_COMPANY_ID, new Object[] { sCompanyCode });
		for (Map row : locnNameRows) {
			sLocnName = (String) row.get("location");
		}
		sLocnName = sLocnName.substring(0, 2);

		String journalNo = "";
		String sJVYearWithLike = "", sJVYear = "", sJVLocn = "", sJVstartingNo = "";
		try {
			DateFormat formatter;
			formatter = new SimpleDateFormat("dd/MM/yyyy");
			Date date = formatter.parse(receiptDate);
			SimpleDateFormat df = new SimpleDateFormat("yyyy");
			String receiptDateyear = df.format(date);
			String recDate = receiptDateyear.substring(2);

			if (!sLocnName.equalsIgnoreCase("DU")) {
				if (sLocnName.equalsIgnoreCase("SI")) {
					sJVYearWithLike = "GSIJV" + recDate + "%";
					sJVLocn = "GSIJV";
					sJVYear = "GSIJV" + recDate;
					sJVstartingNo = "GSIJV" + recDate + "00001";

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN, new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				} else if (sLocnName.equalsIgnoreCase("CH")) {
					sJVYearWithLike = "GCHJV" + recDate + "%";
					sJVLocn = "GCHJV";
					sJVYear = "GCHJV" + recDate;
					sJVstartingNo = "GCHJV" + recDate + "00001";

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_CHINA, new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				} else if (sLocnName.equalsIgnoreCase("MA")) {
					sJVYearWithLike = "GMAJV" + recDate + "%";
					sJVLocn = "GMAJV";
					sJVYear = "GMAJV" + recDate;
					sJVstartingNo = "GMAJV" + recDate + "00001";

					List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_SIN_MALAYSIA,
							new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
					for (Map row : rows) {
						journalNo = (String) row.get("JOURNAL_NO");
					}
				}

			} else {
				sJVYearWithLike = "MJV" + recDate + "%";
				sJVYear = "MJV" + recDate;
				sJVLocn = "MJV";
				sJVstartingNo = "MJV" + recDate + "00001";
				List<Map<String, Object>> rows = jdbcTemplate.queryForList(JournalVoucherQueryUtil.AUTO_GEN_PG_JOURNAL_NO_NEW,
						new Object[] { sJVstartingNo, sJVLocn, sJVYearWithLike });
				for (Map row : rows) {
					journalNo = (String) row.get("JOURNAL_NO");
				}
			}

		} catch (DataAccessException e) {
		}
		return journalNo;
	}

	public String getRefernce(String sCompanyCode, String journalNumber, String year) throws CustomException {
		String refno = "";
		String ref = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			ref = "FJV" + year;
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER_JV, new Object[] { ref, ref + "%" }, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			ref = "OJV" + year;
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS_JV, new Object[] { ref, ref + "%" }, String.class);
		} else {
			refno = journalNumber;
		}

		return refno;
	}

	@Override
	public BillingProvisionResultBean viewReportApprove(BillingProvisionBean bean) {
		BillingProvisionResultBean objBillingProvisionResultBean = new BillingProvisionResultBean();
		List<BillingProvisionBean> beanList = new ArrayList<>();
		List<BillingProvisionBean> beanListNew = new ArrayList<>();
		Double ownTotal = 0.0, tpTotal = 0.0;
		try {
			jdbcTemplate.execute("Set Datestyle to DMY");
			beanList = jdbcTemplate.query(BillingProvisionQueryUtil.GET_BILLING_PROVISION_LIST_OWN_APPROVE, new Object[] { bean.getTillDate(), bean.getCompanyCode() },
					new BeanPropertyRowMapper<>(BillingProvisionBean.class));
			beanListNew = jdbcTemplate.query(BillingProvisionQueryUtil.GET_BILLING_PROVISION_LIST_THIRD_PARTY_APPROVE, new Object[] { bean.getTillDate(), bean.getCompanyCode() },
					new BeanPropertyRowMapper<>(BillingProvisionBean.class));
			ownTotal = jdbcTemplate.queryForObject(BillingProvisionQueryUtil.GET_BILLING_PROVISION_LIST_TOTAL_APPROVE, new Object[] { bean.getTillDate(), bean.getCompanyCode() },
					Double.class);
			tpTotal = jdbcTemplate.queryForObject(BillingProvisionQueryUtil.GET_BILLING_PROVISION_LIST_TOTAL_THIRD_PARTY_APPROVE,
					new Object[] { bean.getTillDate(), bean.getCompanyCode() }, Double.class);
			objBillingProvisionResultBean.setListBean(beanList);
			objBillingProvisionResultBean.setListBeanNew(beanListNew);
			objBillingProvisionResultBean.setTotalProvisionAmountOwn(ownTotal);
			objBillingProvisionResultBean.setTotalProvisionAmountTp(tpTotal);
			String fileName = exportBillingProvisionExcel(bean.getTillDate(), bean.getCompanyCode(), ConfigurationProps.exportFilesPath, true);
			objBillingProvisionResultBean.setFileName(fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objBillingProvisionResultBean;
	}
	
	private String reverseJVVoucher(BillingProvisionBean objBillingProvisionBeanNew, String nextdate) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String journalNumber = "";
		try {
			JournalVoucherDTO objJournalVoucher = new JournalVoucherDTO();
			objJournalVoucher = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_HDR_ON_EDIT, new Object[] { objBillingProvisionBeanNew.getJournalNo() },
					new BeanPropertyRowMapper<>(JournalVoucherDTO.class));
			List<JournalVoucherBean> lDtlList = new ArrayList<>();
			lDtlList = jdbcTemplate.query(JournalVoucherQueryUtil.GET_JOURNAL_VOUCHER_DTL_ON_EDIT, new Object[] { objBillingProvisionBeanNew.getJournalNo() },
					new BeanPropertyRowMapper<>(JournalVoucherBean.class));
			journalNumber = generateJournalNumber_New(lDtlList.get(0).getCompanyCode(), nextdate);
			String sRefNo = getRefernceNo(lDtlList.get(0).getCompanyCode(), journalNumber);
			objJournalVoucher.setRefNo(sRefNo);
			jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_HEADER,
					new Object[] { journalNumber, nextdate, "BILLING PROVISION" + "_REVERSE FOR " + objBillingProvisionBeanNew.getJournalNo(), userId,
							objBillingProvisionBeanNew.getCompanyCode(), sRefNo });
			int iJvDtlCount = 1;
			for (JournalVoucherBean objJournalVoucherBean : lDtlList) {
				jdbcTemplate.update(JournalVoucherQueryUtil.ADD_JOURNAL_VOUCHER_DTL,
						new Object[] { journalNumber, objJournalVoucherBean.getAccountCode(), objJournalVoucherBean.getCurrency(), objJournalVoucherBean.getExchangeRate(),
								-objJournalVoucherBean.getTcDebitAmount(), -objJournalVoucherBean.getTcCreditAmount(),
								"BILLING PROVISION" + "_REVERSE FOR " + objBillingProvisionBeanNew.getJournalNo(), objJournalVoucherBean.getDepartmentCode(),
								objJournalVoucherBean.getVoyageCode(), objJournalVoucherBean.getVesselCode(), objJournalVoucherBean.getSectorCode(),
								objJournalVoucherBean.getAccountCode().substring(0, 4), -objJournalVoucherBean.getBcDebitAmount(), -objJournalVoucherBean.getBcCreditAmount(),
								iJvDtlCount, objJournalVoucherBean.getSubAccountCode(), objJournalVoucherBean.getEmployeeCode(), objJournalVoucherBean.getPortCode(),
								objJournalVoucherBean.getAgentCode(), objJournalVoucherBean.getCountryCode(), objJournalVoucherBean.getCustomerCode(),
								objJournalVoucherBean.getSupplierCode(), objJournalVoucherBean.getDesignationCode(), objJournalVoucherBean.getCompanyCode(),
								objJournalVoucherBean.getCostCenter(), objJournalVoucherBean.getQuantityGO(), objJournalVoucherBean.getQuantityFO(),
								objJournalVoucherBean.getPortSequence(), objJournalVoucher.getRefNo(), objJournalVoucherBean.getAssetCode(), objJournalVoucherBean.getJvType() });

				iJvDtlCount++;
			}
			jdbcTemplate.update(JournalVoucherQueryUtil.UPDATE_JVNO_JV_HDR, new Object[] { journalNumber, objBillingProvisionBeanNew.getJournalNo() });
		} catch (Exception e) {
			e.printStackTrace();
		}
		return journalNumber;
	}
	
	public String getRefernceNo(String sCompanyCode, String journalNumber) throws CustomException {
		String refno = "";
		List<String> lOwnersCompany = new ArrayList<>();
		List<Map<String, Object>> rows = jdbcTemplate.queryForList(CommonUtilityQueryUtil.GET_OWNERS_COMPANY);
		for (Map row : rows) {
			lOwnersCompany.add((String) row.get("COMPANY_CODE"));
		}
		if ("C0001".equalsIgnoreCase(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_FEEDER, String.class);
		} else if (lOwnersCompany.contains(sCompanyCode)) {
			refno = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.GET_REF_NO_OWNERS, String.class);
		} else {
			refno = journalNumber;
		}
		return refno;
	}

}
