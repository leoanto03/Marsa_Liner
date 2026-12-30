package com.feedertech.finance.transaction.approvals.agentCorrection;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.CellRangeAddress;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.master.user.UserMasterBean;
import com.feedertech.reports.finance.receivableAgewise.ReceivableAgewiseDao;

@Service
public class AgentCorrectionServiceImpl implements AgentCorrectionService {

	@Autowired
	private AgentCorrectionDAO objSoaCustomerDAO;

	@Autowired
	ReceivableAgewiseDao objReceivableAgewiseDao;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<AgentCorrectionBean> getList() {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.getList();
	}
	@Override
	public List<AgentCorrectionBean> getList1(AgentCorrectionBean agentCorrectionBean) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.getList1(agentCorrectionBean);
	}
	
	@Override
	public List<UserMasterBean> getUserList(String department,String claimId) throws Exception {
		return objSoaCustomerDAO.getUserList(department,claimId);
	}
	
	@Override
	public List<UserMasterBean> getUserList1(String department) throws Exception {
		return objSoaCustomerDAO.getUserList1(department);
	}
	
	@Override
	public List<SelectivityBean> getAccountListDrpDwn() throws Exception {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.getAccountListDrpDwn();
	}
	
	@Override
	public List<SelectivityBean> getSubAccountListDrpDwn() throws Exception {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.getSubAccountListDrpDwn();
	}
	
	@Override
	public List<SelectivityBean> getCompanyList() {
		return objSoaCustomerDAO.getCompanyList();
	}
	
	@Override
	public List<SelectivityBean> departmentList() {
		return objSoaCustomerDAO.departmentList();
	}
	
	@Override
	public List<SelectivityBean> departmentList1() {
		return objSoaCustomerDAO.departmentList1();
	}
	
	@Override
	public List<SelectivityBean> getEmpDtl(String empId, String department) {
		return objSoaCustomerDAO.getEmpDtl(empId,department);
	}


	@Override
	public List<SelectivityBean> agentList() {
		return objSoaCustomerDAO.agentList();
	}

	@Override
	public List<SelectivityBean> agentList1() {
		return objSoaCustomerDAO.agentList1();
	}
	
	@Override
	public AgentCorrectionResultBean getUserDetail(String mail) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.getUserDetail(mail);
	}
	
	@Override
	public AgentCorrectionResultBean getUserDetaill(String mail, String level) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.getUserDetaill(mail, level);
	}
	
	@Override
	public List<PurchaseInvoiceListBean> getSupplierCur(String supplierCode) throws Exception {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.getSupplierCur(supplierCode);
	}
	
	/*@Override
	public List<AgentCorrectionBean> getPort(String supplierCode,String voyageCode) {
		return objSoaCustomerDAO.getPort(supplierCode,voyageCode);
	}*/
	
	@Override
	public List<AgentCorrectionBean> getPort() {
		return objSoaCustomerDAO.getPort();
	}
	
	@Override
	public AgentCorrectionResultBean save(AgentCorrectionBean agentCorrectionBean,HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.save(agentCorrectionBean,request);
	}
	


	@Override
	public AgentCorrectionResultBean sendMail(AgentCorrectionBean agentCorrectionBean,HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.sendMail(agentCorrectionBean,request);
	}
	
	@Override
	public AgentCorrectionResultBean sendMaill1(AgentCorrectionBean agentCorrectionBean,HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.sendMaill1(agentCorrectionBean,request);
	}
	
	
	@Override
	public AgentCorrectionResultBean sendMaill2(AgentCorrectionBean agentCorrectionBean,HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.sendMaill2(agentCorrectionBean,request);
	}
	
	
	@Override
	public AgentCorrectionResultBean view(Integer agentCorrectionId) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.view(agentCorrectionId);
	}
	
	



	@Override
	public void updateFiles(String truckId, List<String> filename, String path, List<String> filepaths) {
		// TODO Auto-generated method stub
		objSoaCustomerDAO.updateFiles(truckId, filename, path, filepaths);
		
	}
	
	
	
	@Override
	public void updateFilesl1(String truckId, List<String> filename, String path, List<String> filepaths) {
		// TODO Auto-generated method stub
		objSoaCustomerDAO.updateFilesl1(truckId, filename, path, filepaths);
		
	}
	
	@Override
	public void updateFilesl2(String truckId, List<String> filename, String path, List<String> filepaths) {
		// TODO Auto-generated method stub
		objSoaCustomerDAO.updateFilesl2(truckId, filename, path, filepaths);
		
	}
	


	@Override
	public boolean update(AgentCorrectionBean objSOACustomerBean) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.update(objSOACustomerBean);
	}
	
	@Override
	public boolean updatelevel1(AgentCorrectionBean objSOACustomerBean) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.updatelevel1(objSOACustomerBean);
	}
	
	@Override
	public boolean updatelevel2(AgentCorrectionBean objSOACustomerBean) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.updatelevel2(objSOACustomerBean);
	}

	@Override
	public AgentCorrectionResultBean approveLevel1(Integer agentCorrectionId, HttpServletRequest request) {

		return objSoaCustomerDAO.approveLevel1(agentCorrectionId,request);
	}
	
	@Override
	public AgentCorrectionResultBean rejectLevel1(Integer agentCorrectionId, HttpServletRequest request) {

		return objSoaCustomerDAO.rejectLevel1(agentCorrectionId,request);
	}
	
	
	@Override
	public AgentCorrectionResultBean approveLevel2(Integer agentCorrectionId, HttpServletRequest request) {

		return objSoaCustomerDAO.approveLevel2(agentCorrectionId,request);
	}
	
	@Override
	public AgentCorrectionResultBean rejectLevel2(Integer agentCorrectionId, HttpServletRequest request) {

		return objSoaCustomerDAO.rejectLevel2(agentCorrectionId,request);
	}
	
	
	@Override
	public AgentCorrectionResultBean getApproverName(Integer agentCorrectionId) {

		return objSoaCustomerDAO.getApproverName(agentCorrectionId);
	}
	
	
	@Override
	public AgentCorrectionResultBean insertFiles(Integer agentCorrectionId, String filepath) {
		
		return objSoaCustomerDAO.insertFiles(agentCorrectionId,filepath);

		
	}
	
	
	@Override
	public AgentCorrectionResultBean getmax() {
		
		return objSoaCustomerDAO.getmax();

		
	}
	
	
	@Override
	public AgentCorrectionResultBean insertFilescorrection(String id, List<String> filename, String path) {
		
		return objSoaCustomerDAO.insertFilescorrection(id, filename, path);
		// TODO Auto-generated method stub
		
	}


	@Override
	public AgentCorrectionResultBean updateAC(AgentCorrectionBean objChequeDepositCollectionBean) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.updateAC(objChequeDepositCollectionBean);
	}


	@Override
	public AgentCorrectionResultBean approveLevelManual(AgentCorrectionBean agentCorrectionBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.approveLevelManual(agentCorrectionBean, request);
	}

	@Override
	public AgentCorrectionResultBean rejectLevelManual(AgentCorrectionBean agentCorrectionBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.rejectLevelManual(agentCorrectionBean, request);
	}


	@Override
	public AgentCorrectionResultBean approveLevel2(AgentCorrectionBean agentCorrectionBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.approveLevel2(agentCorrectionBean,request);
	}


	@Override
	public AgentCorrectionResultBean rejectLevel2(AgentCorrectionBean agentCorrectionBean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.rejectLevel2(agentCorrectionBean,request);
	}


	@Override
	public boolean excellExport(AgentCorrectionResultBean objAgentCorrectionResultBean, AgentCorrectionBean objAgentCorrectionBean,
			String pdfFile) throws Exception {
		// TODO Auto-generated method stub
		List<AgentCorrectionBean> bookingList  = new ArrayList<>();
		
//		pdfFile = "/home/sangeetha/Music/Test";

	bookingList = objSoaCustomerDAO.getList1(objAgentCorrectionBean);
	
	
	String Formcode = "F3554";
	String Exporttype=".xlsx";
	String ExportName="Claims for Unbudgeted cost List";




try {
// Blank workbook
	XSSFWorkbook workbook = new XSSFWorkbook();
	XSSFCellStyle my_style = workbook.createCellStyle();
my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
my_style.setAlignment(my_style.ALIGN_CENTER);
my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
my_style.setFillPattern(my_style.SOLID_FOREGROUND);
Font font = workbook.createFont();
font.setFontHeight((short) 200);
font.setFontName("Arial");
font.setColor(HSSFColor.YELLOW.index);
// font.setBoldweight(Font.BOLDWEIGHT_BOLD);
font.setFontHeightInPoints((short) 15);
my_style.setFont(font);
XSSFCellStyle my_style1 = workbook.createCellStyle();
my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
my_style1.setAlignment(my_style.ALIGN_CENTER);
my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
Font font1 = workbook.createFont();
font1.setFontHeight((short) 200);
font1.setFontName("Arial");
font1.setColor(HSSFColor.BLACK.index);
font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
font1.setFontHeightInPoints((short) 10);
my_style1.setFont(font1);
XSSFCellStyle my_style2 = workbook.createCellStyle();
my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

XSSFCellStyle my_style3 = workbook.createCellStyle();
my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
// Create a blank sheet
XSSFSheet excelSheet = workbook.createSheet("Claims for Unbudgeted cost List");

// set main header
setExcelMainHeader(excelSheet, my_style);

// set header
setExcelHeader(excelSheet, my_style1);

// set Data
setExcelRows(excelSheet, bookingList, my_style1, my_style2, my_style3);

/*for (int i = 0; i < 14; i++) {
excelSheet.autoSizeColumn(i);
}*/

// export excell
String sFileUrl = writeExcel(workbook, pdfFile);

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
	
	public void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 23));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Claims for Unbudgeted cost List");
		cell.setCellStyle(my_style);
	}
	
	public void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1) {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

		Row row = excelSheet.createRow((short) 2);
		row.setHeight((short) 350);

		Cell cell0 = row.createCell(0);
		cell0.setCellStyle(my_style1);
		cell0.setCellValue("Claim No.");
		
		Cell cell24 = row.createCell(1);
		cell24.setCellStyle(my_style1);
		cell24.setCellValue("Agent Claim");
		
		Cell cell1 = row.createCell(2);
		cell1.setCellStyle(my_style1);
		cell1.setCellValue("Claimed Date");
		
		Cell cell25 = row.createCell(3);
		cell25.setCellStyle(my_style1);
		cell25.setCellValue("Redirected Date");

		Cell cell2 = row.createCell(4);
		cell2.setCellStyle(my_style1);
		cell2.setCellValue("Agent");

		Cell cell3 = row.createCell(5);
		cell3.setCellStyle(my_style1);
		cell3.setCellValue("MSA Month");

		Cell cell4 = row.createCell(6);
		cell4.setCellStyle(my_style1);
		cell4.setCellValue("Department");

		Cell cell5 = row.createCell(7);
		cell5.setCellStyle(my_style1);
		cell5.setCellValue("To be Approved by");

		Cell cell6 = row.createCell(8);
		cell6.setCellStyle(my_style1);
		cell6.setCellValue("Vessel");

		Cell cell7 = row.createCell(9);
		cell7.setCellStyle(my_style1);
		cell7.setCellValue("Voyage");

		Cell cell8 = row.createCell(10);
		cell8.setCellStyle(my_style1);
		cell8.setCellValue("Claim Reason");

		Cell cell9 = row.createCell(11);
		cell9.setCellStyle(my_style1);
		cell9.setCellValue("Nature of Expenses");
		
		Cell cell10 = row.createCell(12);
		cell10.setCellStyle(my_style1);
		cell10.setCellValue("Currency");

		Cell cell11 = row.createCell(13);
		cell11.setCellStyle(my_style1);
		cell11.setCellValue("Exchange Rate");

		Cell cell12 = row.createCell(14);
		cell12.setCellStyle(my_style1);
		cell12.setCellValue("TC Amount");
		
		Cell cell13 = row.createCell(15);
		cell13.setCellStyle(my_style1);
		cell13.setCellValue("BC Amount");
		
		Cell cell14 = row.createCell(16);
		cell14.setCellStyle(my_style1);
		cell14.setCellValue("Level 1 Approval");
		Cell cell15 = row.createCell(17);
		cell15.setCellStyle(my_style1);
		cell15.setCellValue("Level 2 Approval");
		Cell cell16 = row.createCell(18);
		cell16.setCellStyle(my_style1);
		cell16.setCellValue("Cost Under");
		Cell cell17 = row.createCell(19);
		cell17.setCellStyle(my_style1);
		cell17.setCellValue("Status");
		Cell cell18 = row.createCell(20);
		cell18.setCellStyle(my_style1);
		cell18.setCellValue("Submitted Date");

		
		/*Cell cell19 = row.createCell(20);
		cell19.setCellStyle(my_style1);
		cell19.setCellValue("Agent - Claim");*/
		
		Cell cell20 = row.createCell(21);
		cell20.setCellStyle(my_style1);
		cell20.setCellValue("Level 1 Approver");

		
		Cell cell21 = row.createCell(22);
		cell21.setCellStyle(my_style1);
		cell21.setCellValue("Level 2 Approver");
		
		Cell cell22 = row.createCell(23);
		cell22.setCellStyle(my_style1);
		cell22.setCellValue("Level 1 Comment's");

		
		Cell cell23 = row.createCell(24);
		cell23.setCellStyle(my_style1);
		cell23.setCellValue("Level 2 Comment's");



		} catch (Exception e) {
		e.printStackTrace();
		}
			}
	
	
	private void setExcelRows(XSSFSheet excelSheet, List<AgentCorrectionBean> bookingList, XSSFCellStyle my_style1,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3) {
		int record = 3, sno = 1;
		
		try {
			int serial = 1;
		for (AgentCorrectionBean objAgentCorrectionBean : bookingList) {
		Row row = excelSheet.createRow((short) record++);
		row.setHeight((short) 350);
		/*for (int i = 0; i < 12; i++) {
		excelSheet.autoSizeColumn(i);
		}*/
		
		Cell cell0 = row.createCell(0);
		cell0.setCellStyle(my_style2);
		cell0.setCellValue(checkNullValue(objAgentCorrectionBean.getClaimId()));
		
		Cell cell24 = row.createCell(1);
		cell24.setCellStyle(my_style2);
		cell24.setCellValue(checkNullValue(objAgentCorrectionBean.getAgentclaim()));

		Cell cell1 = row.createCell(2);
		cell1.setCellStyle(my_style2);
		cell1.setCellValue(checkNullValue(objAgentCorrectionBean.getCreatedDate()));
		
		Cell cell25 = row.createCell(3);
		cell25.setCellStyle(my_style2);
		cell25.setCellValue(checkNullValue(objAgentCorrectionBean.getRedirectedDate()));

		Cell cell2 = row.createCell(4);
		cell2.setCellStyle(my_style2);
		cell2.setCellValue(checkNullValue(objAgentCorrectionBean.getAgent()));

		Cell cell3 = row.createCell(5);
		cell3.setCellStyle(my_style2);
		cell3.setCellValue(checkNullValue(objAgentCorrectionBean.getMsa()));

		Cell cell4 = row.createCell(6);
		cell4.setCellStyle(my_style2);
		cell4.setCellValue(checkNullValue(objAgentCorrectionBean.getDepartment()));

		Cell cell5 = row.createCell(7);
		cell5.setCellStyle(my_style2);
		cell5.setCellValue(checkNullValue(objAgentCorrectionBean.getApprovedBy()));

		Cell cell6 = row.createCell(8);
		cell6.setCellStyle(my_style2);
		cell6.setCellValue((objAgentCorrectionBean.getVesselName()));

		Cell cell7 = row.createCell(9);
		cell7.setCellStyle(my_style2);
		cell7.setCellValue((objAgentCorrectionBean.getVoyageName()));
		
		Cell cell8 = row.createCell(10);
		cell8.setCellStyle(my_style2);
		cell8.setCellValue(checkNullValue(objAgentCorrectionBean.getClaimReason()));

		Cell cell9 = row.createCell(11);
		cell9.setCellStyle(my_style2);
		cell9.setCellValue(checkNullValue(objAgentCorrectionBean.getNatureOfExpenses()));

		Cell cell10 = row.createCell(12);
		cell10.setCellStyle(my_style2);
		cell10.setCellValue(checkNullValue(objAgentCorrectionBean.getCurrencyCode()));

		Cell cell11 = row.createCell(13);
		cell11.setCellStyle(my_style2);
		cell11.setCellValue(checkNullValue(objAgentCorrectionBean.getExchangeRate()));

		Cell cell12 = row.createCell(14);
		cell12.setCellStyle(my_style2);
		cell12.setCellValue(checkNullValue(objAgentCorrectionBean.getTcAmount()));

		Cell cell13 = row.createCell(15);
		cell13.setCellStyle(my_style2);
		cell13.setCellValue(checkNullValue(objAgentCorrectionBean.getBcAmount()));
		
		Cell cell14 = row.createCell(16);
		cell14.setCellStyle(my_style2);
		cell14.setCellValue(checkNullValue(objAgentCorrectionBean.getLevel1()));
		Cell cell15 = row.createCell(17);
		cell15.setCellStyle(my_style2);
		cell15.setCellValue(checkNullValue(objAgentCorrectionBean.getLevel2()));
		Cell cell16 = row.createCell(18);
		cell16.setCellStyle(my_style2);
		cell16.setCellValue(checkNullValue(objAgentCorrectionBean.getCostto()));
		Cell cell17 = row.createCell(19);
		cell17.setCellStyle(my_style2);
		cell17.setCellValue(checkNullValue(objAgentCorrectionBean.getStatus()));
		
		Cell cell18 = row.createCell(20);
		cell18.setCellStyle(my_style2);
		cell18.setCellValue(checkNullValue(objAgentCorrectionBean.getSubmittedDate()));
		
		
		/*Cell cell19 = row.createCell(20);
		cell19.setCellStyle(my_style2);
		cell19.setCellValue(checkNullValue(objAgentCorrectionBean.getAgentclaim()));*/
		
		
		Cell cell20 = row.createCell(21);
		cell20.setCellStyle(my_style2);
		cell20.setCellValue(checkNullValue(objAgentCorrectionBean.getLevel1app()));
		
		
		Cell cell21 = row.createCell(22);
		cell21.setCellStyle(my_style2);
		cell21.setCellValue(checkNullValue(objAgentCorrectionBean.getLevel2app()));
		

		Cell cell22 = row.createCell(23);
		cell22.setCellStyle(my_style2);
		cell22.setCellValue(checkNullValue(objAgentCorrectionBean.getAppr1remarks()));
		
		

		Cell cell23 = row.createCell(24);
		cell23.setCellStyle(my_style2);
		cell23.setCellValue(checkNullValue(objAgentCorrectionBean.getAppr2remarks()));
		
		
		serial++;

		/*Cell cell7 = row.createCell(7);
		cell7.setCellStyle(my_style2);
		cell7.setCellValue((objBookingReportBean.getCreditAmount()));


		Cell cell8 = row.createCell(8);
		cell8.setCellStyle(my_style2);
		cell8.setCellValue(checkNullValue(objBookingReportBean.getNarration()));
*/

		}} catch (Exception e) {
		e.printStackTrace();
		}
		}
	
	private String writeExcel(XSSFWorkbook workbook, String pdfFile) {

		/*String sOutFile = pdfFile + "/BookingReport.xls";

		File dirCreatory = new File(pdfFile);
		if (!dirCreatory.exists()) {
		dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		System.out.println("filepath" + sOutFile);
		try {
		fileOut = new FileOutputStream(sOutFile);
		workbook.write(fileOut);
		url = pdfFile + "/BookingReport.xls";
		} catch (IOException e) {
		e.printStackTrace();
		} finally {
		try {
		fileOut.close();
		} catch (Exception e) {
		e.printStackTrace();
		}
		}
		return url;*/
			String l_str_file_out = pdfFile + "/ClaimsforunbudgetedcostList.xlsx";
			FileOutputStream fileOut = null;
			System.out.println("filepath" + l_str_file_out);
			try {
				File file = new File(l_str_file_out);

				if (file.delete()) {
					System.out.println(file.getName() + " is deleted");
				} else {
					System.out.println("delete failed");
				}

				fileOut = new FileOutputStream(l_str_file_out);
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
			return "ClaimsforunbudgetedcostList.xlsx";
		}
	
	private String checkNullValue(String value) {

		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}
	
	private Double checkNullValue(Double value) {

		Double t = 0.0;
		try {
			if (value == null ) {
				value = 0.0;
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}


	@Override
	public List getMailList(String department) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.getMailList(department);
	}
	@Override
	public String getDepMailId(String agentCorrectionId) {
		// TODO Auto-generated method stub
		return objSoaCustomerDAO.getDepMailId(agentCorrectionId);
	}

	@Override
	public List<SelectivityBean> getAgentList(String companyCode) {
		return objSoaCustomerDAO.getAgentList(companyCode);
	}
	
	@Override
	public List<AgentCorrectionBean> getFinanceUserList() throws CustomException {
		return objSoaCustomerDAO.getFinanceUserList();
	}

	@Override
	public void claimFilesDeleteExists(int agentCorrctionId) {
		objSoaCustomerDAO.claimFilesDeleteExists(agentCorrctionId);
	}
	
	@Override
	public List<SelectivityBean> getVesselList(String companyCode) {
		return objSoaCustomerDAO.getVesselList(companyCode);
	}
	
	@Override
	public List<AgentCorrectionBean> filterSearchText(String searchText) {
		return objSoaCustomerDAO.filterSearchText(searchText);
	}
	
	@Override
	public void deleteClaim(String agentCorrectionId) {
		objSoaCustomerDAO.deleteClaim(agentCorrectionId);
	}
	       
	}
