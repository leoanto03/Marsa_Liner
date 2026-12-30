package com.feedertech.finance.controlscreen.payer;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.PayerCustomMasterBean;
import com.feedertech.common.model.PayerMasterBean;
import com.feedertech.common.model.PayerMasterResultBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Service
public class PayerMasterServiceImpl implements PayerMasterService {
	@Autowired
	PayerMasterDAO objCustomerMasterDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<PayerMasterBean> getCustomerList(int limit, int offset) throws Exception {
		return objCustomerMasterDAO.getCustomerList(limit, offset);

	}
	
	@Override
	public List<PayerCustomMasterBean> getExcelDetails() throws CustomException {
		// TODO Auto-generated method stub
		return objCustomerMasterDAO.getExcelDetails();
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
	public List<SelectivityBean> getListCountryCodeList() throws Exception {
		// TODO Auto-generated method stub
		return objCustomerMasterDAO.getListCountryCodeList();
	}

	@Override
	public List<SelectivityBean> getLocationList() throws Exception {
		return objCustomerMasterDAO.getLocationList();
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
	public List<SelectivityBean> getPayerList() throws Exception {
		return objCustomerMasterDAO.getPayerList();
	}

	@Override
	public boolean checkCustomerExist(PayerCustomMasterBean customerMasterBean) throws Exception {
		return objCustomerMasterDAO.checkCustomerExist(customerMasterBean);
	}

	@Override
	public boolean saveCustomer(PayerCustomMasterBean customerMasterBean) throws Exception {
		return objCustomerMasterDAO.saveCustomer(customerMasterBean);
		
	}
	
	@Override
	@Transactional
	public boolean updatePayerCredtCont(PayerCustomMasterBean customerMasterBean,String userId) throws Exception {
		return objCustomerMasterDAO.updatePayerCredtCont(customerMasterBean,userId);
	}
	
	@Override
	public boolean updatePayerFinanceDtl(PayerCustomMasterBean customerMasterBean) throws Exception {
		return objCustomerMasterDAO.updatePayerFinanceDtl(customerMasterBean);

	}

	@Override
	public Double getCurrency(String currencyCode) throws Exception {
		return objCustomerMasterDAO.getCurrency(currencyCode);
	}

	@Override
	public HashMap<Boolean,String> deleteCustomer(String customerCode) throws Exception {
		return objCustomerMasterDAO.deleteCustomer(customerCode);
	}

	@Override
	public PayerCustomMasterBean editCustomer(String customerCode) throws Exception {
		return objCustomerMasterDAO.editCustomer(customerCode);
	}

	@Override
	public PayerCustomMasterBean viewCustomer(String customerCode) throws Exception {
		return objCustomerMasterDAO.viewCustomer(customerCode);
	}

	@Override
	public String getMloCode(String mloShortName) throws Exception {
		return objCustomerMasterDAO.getMloCode(mloShortName);
	}

	@Override
	public boolean checkCustomerNameExist(PayerCustomMasterBean customerMasterBean) throws CustomException {
		return objCustomerMasterDAO.checkCustomerNameExist(customerMasterBean);
	}

	@Override
	public List<CustomMasterBean> getrelatedCustomer(String customerCode) throws CustomException {
		// TODO Auto-generated method stub
		return objCustomerMasterDAO.getRelatedCustomers(customerCode);
	}
	
	@Override
	public void insertFiles(String code, String filename, String path) {
		objCustomerMasterDAO.insertFiles(code,filename,path);
		
	}
	
	@Override
	public boolean delete(PayerCustomMasterBean objcustomer) {
		// TODO Auto-generated method stub
		return objCustomerMasterDAO.delete(objcustomer);
	}

	@Override
	public void excellexport(PayerMasterResultBean objWholeData, String filepath, String fileNme) {
		
		
		String Formcode = "F0288";
		String Exporttype=".xlsx";
		String ExportName="PayerMaster";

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
			XSSFSheet excelsheet = workbook.createSheet("PayerMaster");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, objWholeData, subHeaderStyle);
			
			for (int i = 0; i < 40; i++) {
				excelsheet.autoSizeColumn(i);
			}
			
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "PayerMaster";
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

	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);
			
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer Code");
			
             cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer Name");
			
			 cell = row.createCell(count++);
		    cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer Account Head Code");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer ShortName ");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Address");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Address1");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Area");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Tel Office No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Country Name");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Telex No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Fax No");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Cr-Limit(USD)");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Email");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Exchange Rate");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Currency*");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Created Date");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Created By");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sales Person");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Booking Contact Person Email");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Booking Contact Person");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pricing/Sales Contact Person Email");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Pricing/Sales Contact Person");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Operations Contact Person");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Operations Contact Person Email");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Finance Contact Person");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Finance Contact Person Email");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Tel Number");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Fax Num");
			cell = row.createCell(count++);
		/*	cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Type");
			cell = row.createCell(count++);*/
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer Category");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payment Center 	");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Credit Payer Type");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Active");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Type Of Payer");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Slot Operator");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Company Type");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Email");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Controlling Agent");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BL Related");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Is Vessel Operator?");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("City");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Attached File Format?");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Type of Payer");
			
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

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, PayerMasterResultBean objWholeData, XSSFCellStyle subHeaderStyle) {
		List<PayerCustomMasterBean> lcontainerBean = objWholeData.getlPortMasterBeanExcel();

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

//			my_style2.setFont(font1);
//			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
//			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
//			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
//			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
//			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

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
				int count = 0;
				Row row = excelsheet.createRow((short) rCount);
				
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCustomerCode());
				
				 cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCustomerName());
				

				 cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getAcctCode());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCustomerShortName());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getAddress());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getAddress1());
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getArea());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getTelOfficeNum());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCountryName());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getTelexNum());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getFaxNo());;

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCreditLimitAmt());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getEmail());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getExchangeRate());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCurrency());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCreatedDate());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCreatedBy());
								
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getSalesPerson());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getBookingCntctPrsnEmail());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getBookingCntctPrsn());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getPricingCntctPrsnEmail());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getPricingCntctPrsn());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getOperationsCntctPrsn());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getOperationsCntctPrsnEmail());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getFinanceCntctPrsn());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getFinanceCntctPrsnEmail());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getTeleNumber());
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getFaxNum());
				cell = row.createCell(count++);
				//type
				/*cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCategoryWise());
              	cell = row.createCell(count++);*/
              	//type
              	
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getCategoryWise());
			  	cell = row.createCell(count++);
			  	
              	
				cell.setCellStyle(my_style2);
				cell.setCellValue(lcontainerBean.get(i).getPaymentCenter());
			  	cell = row.createCell(count++);
			  	
					cell.setCellStyle(my_style2);
					cell.setCellValue(lcontainerBean.get(i).getCreditCustType());
				  	cell = row.createCell(count++);
			
					cell.setCellStyle(my_style2);
					cell.setCellValue(lcontainerBean.get(i).getActive());
				  	cell = row.createCell(count++);
				  	
				  	cell.setCellStyle(my_style2);
					cell.setCellValue(lcontainerBean.get(i).getTypeofCustomer());
				  	cell = row.createCell(count++);
				  	
				  	cell.setCellStyle(my_style2);
					cell.setCellValue(lcontainerBean.get(i).getSlotOperator());
					cell = row.createCell(count++);
					
					cell.setCellStyle(my_style2);
					cell.setCellValue(lcontainerBean.get(i).getCompanyTypeGrp());
					cell = row.createCell(count++);
					
					
					cell.setCellStyle(my_style2);
					cell.setCellValue(lcontainerBean.get(i).getEmail());
					cell = row.createCell(count++);
					
					cell.setCellStyle(my_style2);
					cell.setCellValue(lcontainerBean.get(i).getControllingAgent());
					cell = row.createCell(count++);
					
					cell.setCellStyle(my_style2);
					cell.setCellValue(lcontainerBean.get(i).getBlRelated());
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(lcontainerBean.get(i).getIsVesselGrp());
					cell = row.createCell(count++);
					
					cell.setCellStyle(my_style2);
					cell.setCellValue(lcontainerBean.get(i).getCity());
					cell = row.createCell(count++);
					
					cell.setCellStyle(my_style2);
					cell.setCellValue(lcontainerBean.get(i).getAttachFileGroup());
					cell = row.createCell(count++);

					if(lcontainerBean.get(i).getTypeOfCustGrp() != null && lcontainerBean.get(i).getTypeOfCustGrp() != "") {
					if(lcontainerBean.get(i).getTypeOfCustGrp().equals("C")) {
						
					cell.setCellStyle(my_style2);
					cell.setCellValue("Credit");
					cell = row.createCell(count++);
					
					}else if(lcontainerBean.get(i).getTypeOfCustGrp().equals("P")) {
						
						cell.setCellStyle(my_style2);
						cell.setCellValue("Prior Loading");
						cell = row.createCell(count++);
						
					}else if(lcontainerBean.get(i).getTypeOfCustGrp().equals("D")) {
						
						cell.setCellStyle(my_style2);
						cell.setCellValue("Deposit Cheque");
						cell = row.createCell(count++);
						
					}
					}else {
						
						cell.setCellStyle(my_style2);
						cell.setCellValue(" ");
						cell = row.createCell(count++);
					}
					
					cell.setCellStyle(my_style2);
					cell.setCellValue(lcontainerBean.get(i).getFileAttachment());
					cell = row.createCell(count++);
					
					cell.setCellStyle(my_style2);
					cell.setCellValue(lcontainerBean.get(i).getLegalapprove());
					cell = row.createCell(count++);
					
					cell.setCellStyle(my_style2);
					cell.setCellValue(lcontainerBean.get(i).getRemarks());
					cell = row.createCell(count++);
					
					
				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("PayerMaster")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/PayerMaster.xlsx";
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

	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 42));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Payer Master");

	}
	
	@Override
	public PayerCustomMasterBean viewCustomerCP(String customerCode) {
		// TODO Auto-generated method stub
		return objCustomerMasterDAO.viewCustomerCP(customerCode);
	}




}
