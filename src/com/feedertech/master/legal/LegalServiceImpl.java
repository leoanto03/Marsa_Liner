package com.feedertech.master.legal;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.io.File;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;


@Service
public class LegalServiceImpl implements LegalService {

	@Autowired
	LegalDao legalDao;
	
	public LegalResultBean getBlDetails(LegalBean bean) {
		return legalDao.getBlDetails(bean);
	}

	public List<SelectivityBean> getVoyageDropDown(String blNo, String vessel) {
		return legalDao.getVoyageDropDown(blNo, vessel);
	}

	public LegalResultBean getDetails(LegalBean bean) {
		return legalDao.getDetails(bean);
	}
	
	public List<SelectivityBean> claimTypeDropDown() {
		return legalDao.claimTypeDropDown();
	}

	public List<SelectivityBean> getTerminalList() {
		return legalDao.getTerminalList();
	}
	
	public LegalResultBean saveTariff(LegalTariffBean bean) {
		return legalDao.saveTariff(bean);
	}
	
	public LegalResultBean saveDocumentType(LegalTariffBean bean) {
		return legalDao.saveDocumentType(bean);
	}

	public LegalResultBean updateTariff(LegalTariffBean bean) {
		return legalDao.updateTariff(bean);
	}
	
	public LegalResultBean updateDocumentType(LegalTariffBean bean) {
		return legalDao.updateDocumentType(bean);
	}
	
	public LegalResultBean save(LegalBean bean, List<MultipartFile> fileList) {
		return legalDao.save(bean, fileList);
	}
	
	public LegalResultBean update(LegalBean bean, List<MultipartFile> fileList) {
		return legalDao.update(bean, fileList);
	}
	
	public LegalResultBean edit(String legalClaimId) {
		return legalDao.edit(legalClaimId);
	}
	
	public LegalResultBean deleteDocumentType(String legalClaimId) {
		return legalDao.deleteDocumentType(legalClaimId);
	}
	
	public LegalResultBean zipCovert(String legalClaimId) throws IOException {
		return legalDao.zipCovert(legalClaimId);
	}
	
	@Override
	public List<LegalBean> list(LegalBean bean) {
		return legalDao.list(bean);
	}
	
	@Override
	public List<LegalBean> evidenceReadinessTrackerList(LegalBean bean) {
		return legalDao.evidenceReadinessTrackerList(bean);
	}
	
	@Override
	public List<LegalTariffBean> tariffList(LegalTariffBean bean) {
		return legalDao.tariffList(bean);
	}
	
	@Override
	public List<LegalTariffBean> documentTypeList(LegalTariffBean bean) {
		return legalDao.documentTypeList(bean);
	}
	
	public LegalTariffBean editTariff(String lctcCode) {
		return legalDao.editTariff(lctcCode);
	}
	
	public LegalTariffBean editdocumentType(String lctcCode) {
		return legalDao.editdocumentType(lctcCode);
	}

	public LegalContainerBean getContainerCost(String containerType, String claimType, String stcDate, String terminal, String agent) {
		return legalDao.getContainerCost(containerType, claimType, stcDate, terminal, agent);
	}
	
	@Override
	public List<SelectivityBean> getBlList(String blNo) {
		return legalDao.getBlList(blNo);
	}

	@Override
	public List<SelectivityBean> getlegalStageList() {
		return legalDao.getlegalStageList();
	}

	@Override
	public LegalResultBean getBlDetailsfromcd(String claimingcode) {
		return legalDao.getBlDetailsfromcd(claimingcode);
	}
	
	@Override
	public boolean exportExcel(String sFilePath, LegalBean legalBean) throws Exception {
	    
	    List<LegalBean> list = legalDao.getExcelReportList();

	    try {
	        XSSFWorkbook workbook = new XSSFWorkbook();
	        
	        XSSFCellStyle my_style = workbook.createCellStyle();
	        my_style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
	        my_style.setFillForegroundColor(HSSFColor.YELLOW.index); 
	        my_style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
	        my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	        my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	        my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	        my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	        Font font = workbook.createFont();
	        font.setBoldweight(Font.BOLDWEIGHT_BOLD);
	        font.setFontHeightInPoints((short) 15);
	        font.setColor(HSSFColor.BLACK.index); 
	        my_style.setFont(font);

	        XSSFCellStyle my_style1 = workbook.createCellStyle();
	        my_style1.setAlignment(HSSFCellStyle.ALIGN_CENTER);
	        my_style1.setFillForegroundColor(HSSFColor.BLUE_GREY.index); 
	        my_style1.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
	        my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	        my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	        my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	        my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);

	        Font font1 = workbook.createFont();
	        font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
	        font1.setFontHeightInPoints((short) 10);
	        font1.setColor(HSSFColor.WHITE.index); 
	        my_style1.setFont(font1);

	        XSSFCellStyle my_style2 = workbook.createCellStyle();
	        my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	        my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
	        my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
	        my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	        my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
	        
	        XSSFCellStyle wrapStyle = workbook.createCellStyle();
	        wrapStyle.setWrapText(true);
	        wrapStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	        wrapStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
	        wrapStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
	        wrapStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);

	        // Create Sheet
	        XSSFSheet excelSheet = workbook.createSheet("Legal Claims Report");

	        setExcelMainHeaderISR(excelSheet, my_style);

	        setExcelHeaderISR(excelSheet, my_style1);

	        for(int i=0; i<7; i++) {
	            excelSheet.autoSizeColumn(i);
	        }

	        setExcelRowsBudgetISR(excelSheet, list, my_style1, my_style2, wrapStyle);
	        
	        excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 7));
	        
	        for (int i = 0; i < 8; i++) {
	            excelSheet.autoSizeColumn(i);
	        }
	        
	        writeExcelISR(workbook, sFilePath);

	    } catch (Exception e) {
	        e.printStackTrace();
	        return false;
	    }
	    return true;
	}

	public void setExcelMainHeaderISR(XSSFSheet excelSheet, XSSFCellStyle my_style) {
	    Row row = excelSheet.createRow(0);
	    Cell cell = row.createCell(0);
	    cell.setCellValue("Legal Claims Detail Report");
	    cell.setCellStyle(my_style);
	}

	public int setExcelHeaderISR(XSSFSheet excelSheet, XSSFCellStyle my_style1) {
	    Row row1 = excelSheet.createRow(2);
	    row1.setHeight((short) 350);

	    String[] headers = {"Sl.No", "Claim Code", "BL No", "POL", "POD", "Claim Type", "Incident Date", "Legal Stage"};
	    for (int i = 0; i < headers.length; i++) {
	        Cell cell = row1.createCell(i);
	        cell.setCellStyle(my_style1);
	        cell.setCellValue(headers[i]);
	    }
	    return headers.length;
	}

	public void setExcelRowsBudgetISR(XSSFSheet excelSheet, List<LegalBean> list,
	        XSSFCellStyle my_style1, XSSFCellStyle my_style2, XSSFCellStyle wrapStyle) {
	    int record = 3, slno = 1;
	    try {
	        for (LegalBean obj : list) {
	            Row row = excelSheet.createRow(record++);
	            int count = 0;
	            
	            row.createCell(count++).setCellValue(slno++);
	            row.createCell(count++).setCellValue(obj.getClaimCode()); 
	            row.createCell(count++).setCellValue(obj.getBlNo());     
	            row.createCell(count++).setCellValue(obj.getPol());      
	            row.createCell(count++).setCellValue(obj.getPod());      
	            row.createCell(count++).setCellValue(obj.getClaimType());
	            row.createCell(count++).setCellValue(obj.getIncidentDate());
	            row.createCell(count++).setCellValue(obj.getLegalStage()); 
	            
	            for(int j=0; j<8; j++) {
	                if(row.getCell(j) != null) row.getCell(j).setCellStyle(my_style2);
	            }
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	private String writeExcelISR(XSSFWorkbook workbook, String path) {
	    String sOutFile = path + "/LegalClaimsReport.xlsx";
	    File dirCreatory = new File(path);
	    if (!dirCreatory.exists()) dirCreatory.mkdir();

	    try (FileOutputStream fileOut = new FileOutputStream(sOutFile)) {
	        workbook.write(fileOut);
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	    return sOutFile;
	}

	@Override
	public LegalResultBean getBlDetailsByBlNo(String blNo, String containerNo) {
		// TODO Auto-generated method stub
		return legalDao.getBlDetailsByBlNo(blNo, containerNo);
		}
	
	@Override
	public List<SelectivityBean> getAgentList() {
		return legalDao.getAgentList();
	}

	@Override
	public List<SelectivityBean> getCurrencyList() {
		return legalDao.getCurrencyList();
	}

	@Override
	public List<SelectivityBean> getContainerTypeList() {
		return legalDao.getContainerTypeList();
	}

	// Item 12: lookup container info (type, owner) by container number
	@Override
	public LegalContainerBean getContainerInfo(String containerNo) {
		return legalDao.getContainerInfo(containerNo);
	}

	// Item 10 (Option A): Insurance policy dropdown + deductible lookup
	@Override
	public List<SelectivityBean> getInsurancePolicyList() {
		return legalDao.getInsurancePolicyList();
	}

	@Override
	public Double getDeductibleByPolicyAndClaimType(String policyNumber, String claimType) {
		return legalDao.getDeductibleByPolicyAndClaimType(policyNumber, claimType);
	}

	// Manager approval routing (2026-05-08)
	@Override
	public List<SelectivityBean> getEmployeeList() {
		return legalDao.getEmployeeList();
	}

	@Override
	public LegalResultBean approveClaim(String claimCode, String remarks) {
		return legalDao.approveClaim(claimCode, remarks);
	}

	@Override
	public LegalResultBean rejectClaim(String claimCode, String remarks) {
		return legalDao.rejectClaim(claimCode, remarks);
	}


}
