package com.feedertech.finance.controlscreen.customer;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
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

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.CustomerMasterBean;
import com.feedertech.common.model.CustomerMasterResultBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.InvoiceBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.bkgrequest.BookingRequestHeader;
import com.feedertech.salesmktg.quotation.QuotationBean;

@Service
public class CustomerMasterServiceImpl implements CustomerMasterService {
	@Autowired
	CustomerMasterDAO objCustomerMasterDAO;

	@Override
	public List<CustomerMasterBean> getCustomerList(int limit, int offset) throws Exception {
		return objCustomerMasterDAO.getCustomerList(limit, offset);

	}

	@Override
	public List<SelectivityBean> getCustomerShortNames() throws Exception {
		return objCustomerMasterDAO.getCustomerShortNames();
	}

	@Override
	public List<SelectivityBean> getCountryList() throws Exception {
		return objCustomerMasterDAO.getCountryList();
	}

	@Override
	public List<SelectivityBean> getCustomerTypeList() throws Exception {
		return objCustomerMasterDAO.getCustomerTypeList();
	}

	@Override
	public List<SelectivityBean> getPaymentCenterList() throws Exception {
		return objCustomerMasterDAO.getPaymentCenterList();
	}

	@Override
	public List<SelectivityBean> getCurrencyList() throws Exception {
		return objCustomerMasterDAO.getCurrencyList();
	}

	@Override
	public List<SelectivityBean> getPortList() throws Exception {
		return objCustomerMasterDAO.getPortList();
	}
	
	@Override
	public List<SelectivityBean> getcountrybasedport(String port) throws Exception {
		return objCustomerMasterDAO.getcountrybasedport(port);
	}

	@Override
	public List<SelectivityBean> getPayerList() throws Exception {
		return objCustomerMasterDAO.getPayerList();
	}

	@Override
	public boolean checkCustomerExist(CustomMasterBean customerMasterBean) throws Exception {
		return objCustomerMasterDAO.checkCustomerExist(customerMasterBean);
	}

	
	@Override
	@Transactional
	public boolean saveCustomer(CustomMasterBean customerMasterBean,String userId) throws Exception {
		return objCustomerMasterDAO.saveCustomer(customerMasterBean,userId);
	}
	
	@Override
	@Transactional
	public boolean updateCustomerCredtCont(CustomMasterBean customerMasterBean,String userId) throws Exception {
		return objCustomerMasterDAO.updateCustomerCredtCont(customerMasterBean,userId);
	}

	@Override
	public Double getCurrency(String currencyCode) throws Exception {

		return objCustomerMasterDAO.getCurrency(currencyCode);
	}

	@Override
	public boolean deleteCustomer(String customerCode) throws Exception {

		return objCustomerMasterDAO.deleteCustomer(customerCode);
	}

	@Override
	public CustomMasterBean editCustomer(String customerCode) throws Exception {

		return objCustomerMasterDAO.editCustomer(customerCode);
	}

	@Override
	public CustomMasterBean viewCustomer(String customerCode) throws Exception {
		return objCustomerMasterDAO.viewCustomer(customerCode);
	}
	
	@Override
	public CustomMasterBean viewCustomerWithPayerName(String customerCode) throws Exception {
		return objCustomerMasterDAO.viewCustomerWithPayerName(customerCode);
	}

	@Override
	public boolean saveCustomCommDetail(CustomerMasterCommDetail customerMasterCommDetail,String userId) throws Exception {
		return objCustomerMasterDAO.saveCustomerCommDetail(customerMasterCommDetail,userId);
	}

	@Override
	public CustomMasterBean getCustomCommDetail(String mloCode) throws Exception {

		return objCustomerMasterDAO.getCustomCommDetail(mloCode);
	}

	@Override
	@Transactional
	public boolean updateCustomerCommDetail(CustomerMasterCommDetail customerMasterCommDetail,String userId) throws Exception {
		return objCustomerMasterDAO.updateCustomerCommDetail(customerMasterCommDetail,userId);
	}

	@Override
	public boolean deleteCustomerComm(String customCommId, String customId) throws Exception {
		return objCustomerMasterDAO.deleteCustomerComm(customCommId, customId);
	}

	@Override
	public List<SelectivityBean> getReferralList() throws Exception {
		return objCustomerMasterDAO.getReferralList();
	}

	@Override
	public String getMloCode(String mloShortName) throws Exception {
		return objCustomerMasterDAO.getMloCode(mloShortName);
	}

	@Override
	public boolean checkCustomerNameExist(CustomMasterBean customerMasterBean) throws CustomException {
		return objCustomerMasterDAO.checkCustomerNameExist(customerMasterBean);
	}
	
	@Override
	public void insertFiles(String code, String filename, String path) {
		objCustomerMasterDAO.insertFiles(code,filename,path);
		
	}
	
	@Override
	public boolean delete(CustomMasterBean objcustomer) {
		// TODO Auto-generated method stub
		return objCustomerMasterDAO.delete(objcustomer);
	}

	@Override
	public void excellexport(String filepath, String fileNme) {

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
			XSSFSheet excelsheet = workbook.createSheet("CustomerMaster");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, subHeaderStyle);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "CustomerMaster";
			}
			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 59));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Customer Master ");

	}
	
	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle) {
		CustomMasterBean objBean = new CustomMasterBean();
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

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);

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

			List<Map<String, Object>> objrow = objCustomerMasterDAO.generateExcelExport();
			for (Map rows : objrow) {

				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("customerCode"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("customerName"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("address"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("address1"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rows.get("countryName"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("telOfficeNum"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("faxNo"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("telexNum"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("email"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rows.get("crLimit"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("currency"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rows.get("exchangeRate"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("teleNumber"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("faxNum"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("customerType"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("active"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("shareOfRVC"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("slotSwap"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("costRevenueSpaceShare"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("deadFreight"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("emailBooking"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("emailPricing"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("emailOperations"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("emailFinance"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("bookingCntctPrsn"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("pricingCntctPrsn"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("operationsCntctPrsn"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("financeCntctPrsn"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("bookingCntctPrsnEmail"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("pricingCntctPrsnEmail"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("operationsCntctPrsnEmail"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("financeCntctPrsnEmail"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("customerShortName"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("createdBy"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("createdDate"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("empName"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("modifiedDate"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("blRelated"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("typeOfCustGrp"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("city"))));
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("companyTypeGrp"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("area"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("attachFileGroup"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("categoryWise"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("depositAmt"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("controllingAgent"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("slotOperator"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("subSlot"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("creditBlkStatus"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("creditCustType"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("typeofCustomer"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("paymentCenter"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("isVesselGrp"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("customer_category"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("relatedParty"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rows.get("creditLimitAmt"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToZero(String.valueOf(rows.get("creditLimitDays"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("file"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("legalapprove"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(rows.get("remarks"))));
				
				
				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 1000);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer Code");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer Name");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue( "Customer Address");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Address 1");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Country Name");


			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TelOffice Number");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Fax Number");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Telex Num");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Email ");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Credit Limit");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Currency ");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Exchange Rate");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Telephone Number");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Fax Number");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer Type");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("isActive");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ShareOfRVC");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("slotSwap");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CostRevenueSpaceShare");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DeadFreight");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Email Booking");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Email Pricing");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Email Operations");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Email Finance");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Booking Contact Person");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("	Pricing Contact Person");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Operations Contct Person");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Finance Contact Person");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Booking Contact Person Email");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pricing Contact Person Email");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Operations Contct Person Email");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Finance Contact Person Email");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer Short Name");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Created By");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Created Date");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);

			cell.setCellValue("Modified By");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Modified Date");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BL Related ");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("	Type Of CustGrp");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("City");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Company Type Group");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Area) ");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Attach File Group");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CategoryWise ");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Deposit Amount ");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Controlling Agent");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("	Slot Operator");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sub Slot");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CreditBlkStatus");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Credit Customer Type");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Type of Customer");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payment Center");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IsVesselGrp");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer Category");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Related Party");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Credit Limit Amount");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Credit Limit Days");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("File Attachment");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Approved By Legal");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Remarks");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("CustomerMaster")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/CustomerMaster.xlsx";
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
	public boolean checkRights() throws Exception {
		return objCustomerMasterDAO.checkRights();
	}

	@Override
	public CustomerMasterResultBean getCustCatHistory(String custCode) throws Exception {
		// TODO Auto-generated method stub
		return objCustomerMasterDAO.getCustCatHistory(custCode);
	}

	@Override
	public CustomerMasterResultBean getCustRank(String custCode) throws Exception {
		// TODO Auto-generated method stub
		return objCustomerMasterDAO.getCustRank(custCode);
	}
	/*@Override
	public CustomMasterBean getCategory(String mloCode) throws Exception{
		// TODO Auto-generated method stub
		return objCustomerMasterDAO.getCategory(mloCode);
	}

	@Override
	public CustomerMasterResultBean saveCustomerCategory(CustomerMasterCategoryDtlBean customerMasterCategory) throws Exception {
		// TODO Auto-generated method stub
		return objCustomerMasterDAO.saveCustomerCategory(customerMasterCategory);
	}

	@Override
	public boolean updateCategory(CustomerMasterCategoryDtlBean customerMasterCategory) throws Exception{
		// TODO Auto-generated method stub
		return objCustomerMasterDAO.updateCategory(customerMasterCategory);
	}*/

	@Override
	public CustomMasterBean viewCustomerCP(String customerCode) {
		// TODO Auto-generated method stub
		return objCustomerMasterDAO.viewCustomerCP(customerCode);
	}

	@Override
	public void insertFilesCCA(String code, String originalFilename, String filepath, String passkey) {
		// TODO Auto-generated method stub
		objCustomerMasterDAO.insertFilesCCA(code,originalFilename,filepath,passkey);
	}
	
	/*@Override
	public boolean deleteCategory(String mloCode) throws Exception {
		// TODO Auto-generated method stub
		return objCustomerMasterDAO.deleteCategory(mloCode);
	}*/
	
	@Override
	public List<QuotationBean> getCrrListForCustomerProfile(String customerCode, String userId) {
		return objCustomerMasterDAO.getCrrListForCustomerProfile( customerCode, userId);

	}
	
	@Override
	public List<BookingRequestHeader> getBookingRequestListForCustomerProfile( String userId, String customerCode) throws Exception {
	    return objCustomerMasterDAO.getBookingRequestListForCustomerProfile( userId, customerCode);
	}
	
	@Override
	public List<InvoiceBean> getInvoiceListForCustomerProfile(String customerCode, String userId) throws CustomException {
	    try {
	        UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
	        String polStr = userDetails.getUserPortStr();
	        
	        if (userDetails.isAgent() && polStr != null) {
	            polStr = polStr.replace("'", "").replace(" ", "");
	        }
	        
	        return objCustomerMasterDAO.getInvoiceListForCustomerProfile(customerCode, userId, userDetails.isAgent(), polStr);
	        
	    } catch (Exception e) {
	        e.printStackTrace();
	        throw new CustomException("Error fetching customer profile invoice logs.");
	    }
	}
	
	@Override
	public List<QuotationBean> getQuoteListByCustomerProfile(String customerCode, String userId) {
		return objCustomerMasterDAO.getQuoteListByCustomerProfile( customerCode, userId);

	}

}
