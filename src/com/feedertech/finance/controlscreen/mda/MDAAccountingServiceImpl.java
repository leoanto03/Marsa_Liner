package com.feedertech.finance.controlscreen.mda;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingBean;

@Transactional
@Service
public class MDAAccountingServiceImpl implements MDAAccountingService {

	@Autowired
	MDAAccountingDAO objMDAAccountingDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<MDAAccountingBean> getMDAList(MDAAccountingBean objMDAAccountingBean) {
		return objMDAAccountingDAO.getMDAList(objMDAAccountingBean);
	}

	@Override
	public List<MDAAccountingBean> getMdaAgentList() {
		return objMDAAccountingDAO.getMdaAgentList();
	}

	@Override
	public List<MDAAccountingBean> getMDAMonthlyList(String agentCode, int month, int year, String companyCode) {
		return objMDAAccountingDAO.getMDAMonthlyList(agentCode, month, year, companyCode);
	}

	@Override
	public List<MDAAccountingDtlBean> getUnbudgetCostForAgent(String agentCode, int month, int year,String companyCode) {
		return objMDAAccountingDAO.getUnbudgetCostForAgent(agentCode, month, year, companyCode);
	}

	@Override
	public boolean saveMda(MDAAccountingBean objMDAAccountingBean) {
		return objMDAAccountingDAO.saveMda(objMDAAccountingBean);
	}

	@Override
	public boolean saveSubmitMda(MDAAccountingBean objMDAAccountingBean) {
		return objMDAAccountingDAO.saveSubmitMda(objMDAAccountingBean);
	}

	@Override
	public boolean updateMda(MDAAccountingBean objMDAAccountingBean) {
		return objMDAAccountingDAO.updateMda(objMDAAccountingBean);
	}

	@Override
	public boolean updateSubmitMda(MDAAccountingBean objMDAAccountingBean) {
		return objMDAAccountingDAO.updateSubmitMda(objMDAAccountingBean);
	}

	@Override
	public List<MDAAccountingDtlBean> getAgentCollectionList(String agentCode, int month, int year, String companyCode) {
		return objMDAAccountingDAO.getAgentCollectionList(agentCode, month, year, companyCode);
	}
	
	
	@Override
	public List<MDAAccountingDtlBean> getOtherCreditlist(String agentCode, int month, int year, String companyCode) {
		return objMDAAccountingDAO.getOtherCreditlist(agentCode, month, year, companyCode);
	}

	@Override
	public MDAAccountingBean getMDADetails(String agentCode, int month, int year, String companyCode) {
		return objMDAAccountingDAO.getMDADetails(agentCode, month, year, companyCode);
	}
	@Override
	public boolean exportExcelnew(String agentCode, int month, int year, String exportFilesPath, String companyCode) {
		return objMDAAccountingDAO.exportExcelnew(agentCode, month, year,exportFilesPath, companyCode);
	}

	@Override
	public boolean exportExcel(String agentCode, int month, int year, String exportFilesPath, String companyCode) {

		MDAAccountingBean objMDAAccountingBean = new MDAAccountingBean();
		objMDAAccountingBean = getMDADetails(agentCode, month, year, companyCode);

		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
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
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle my_style1 = workbook.createCellStyle();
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
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("MDA");

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			// setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, objMDAAccountingBean, my_style1, my_style2, my_style3);

			for (int i = 0; i < 7; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, exportFilesPath);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 2));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("MDA");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1, int count) {
		try {

			Row row = excelSheet.createRow((short) count);
			row.setHeight((short) 350);

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Description");

			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("TC Amount");

			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("BC Amount");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, MDAAccountingBean objMDAAccountingBean, HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {
		try {

			int count = 1;
			Row row = excelSheet.createRow((short) count++);
			row.setHeight((short) 350);
			Row row1 = excelSheet.createRow((short) count++);

			Cell cell1 = row1.createCell(0);
			cell1.setCellStyle(my_style2);
			cell1.setCellValue("Supplier Name     :  " + objMDAAccountingBean.getSupplierName());

			Cell cell2 = row1.createCell(1);
			cell2.setCellStyle(my_style2);
			cell2.setCellValue("Month     :   " + objMDAAccountingBean.getMonthOfYear());

			Cell cell3 = row1.createCell(2);
			cell3.setCellStyle(my_style2);
			cell3.setCellValue("Company   :   " + "MARSALINER-FDR");

			Row rowOB = excelSheet.createRow((short) count++);
			Cell cellOB1 = rowOB.createCell(0);
			cellOB1.setCellStyle(my_style1);
			cellOB1.setCellValue("Opening Balance");

			Cell cellOB2 = rowOB.createCell(1);
			cellOB2.setCellStyle(my_style1);
			cellOB2.setCellValue("");

			Cell cellOB3 = rowOB.createCell(2);
			cellOB3.setCellStyle(my_style1);
			cellOB3.setCellValue("");

			setExcelHeader(excelSheet, my_style1, count++);

			// set DA rows

			Row rowOPR = excelSheet.createRow((short) count++);

			Cell cellOPR1 = rowOPR.createCell(0);
			cellOPR1.setCellStyle(my_style2);
			cellOPR1.setCellValue(objMDAAccountingBean.getDescription());
			if (objMDAAccountingBean.getMonth() == 5 && objMDAAccountingBean.getYear() == 2018) {
				objMDAAccountingBean.setRemittancesOpenBal(objMDAAccountingBean.getTcAmountOpenBal());
				objMDAAccountingBean.setRemittancesOpenBalbc(objMDAAccountingBean.getBcAmountOpenBal());

			}else if (objMDAAccountingBean.getMonth() == 6 && objMDAAccountingBean.getYear() == 2018 && objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("VMBK0002") ) {
				objMDAAccountingBean.setRemittancesOpenBal(objMDAAccountingBean.getTcAmountOpenBal());
				objMDAAccountingBean.setRemittancesOpenBalbc(objMDAAccountingBean.getBcAmountOpenBal());

			}else if(objMDAAccountingBean.getMonth() == 6 && objMDAAccountingBean.getYear() == 2018 && objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("VSIM0001")){
				objMDAAccountingBean.setRemittancesOpenBal(objMDAAccountingBean.getTcAmountOpenBal());
				objMDAAccountingBean.setRemittancesOpenBalbc(objMDAAccountingBean.getBcAmountOpenBal());

			}
			
			else if (objMDAAccountingBean.getMonth() == 6 && objMDAAccountingBean.getYear() ==2021 && objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("VSIM0005")) {
				objMDAAccountingBean.setRemittancesOpenBalbc(-771373.345);
				objMDAAccountingBean.setRemittancesOpenBal(-771373.345);
			}
			else if(objMDAAccountingBean.getMonth() == 11 && objMDAAccountingBean.getYear() == 2018 &&objMDAAccountingBean.getSupplierCode().equalsIgnoreCase("VALM0002")){
				objMDAAccountingBean.setRemittancesOpenBal(339485.99);
				objMDAAccountingBean.setRemittancesOpenBalbc(92502.95);

			}
			
			Cell cellOPR12 = rowOPR.createCell(0);
			cellOPR12.setCellStyle(my_style2);
			if (objMDAAccountingBean.getRemittancesOpenBal() > 0 && objMDAAccountingBean.getRemittancesOpenBalbc() > 0)
			{
				cellOPR12.setCellValue("Due to Agent");

			}
			else if (objMDAAccountingBean.getRemittancesOpenBal() < 0 && objMDAAccountingBean.getRemittancesOpenBalbc() < 0)
			{
				cellOPR12.setCellValue("Due to Marsa Ocean");
			}
			else
			{
				cellOPR12.setCellValue(objMDAAccountingBean.getDescription());		
			}
			
			
			
			
			
			
			
			Cell cellOPR2 = rowOPR.createCell(1);
			cellOPR2.setCellStyle(my_style2);
			cellOPR2.setCellValue(objMDAAccountingBean.getRemittancesOpenBal());

			Cell cellOPR3 = rowOPR.createCell(2);
			cellOPR3.setCellStyle(my_style2);
			DecimalFormat dFormat = new DecimalFormat("##.###");

			cellOPR3.setCellValue(dFormat.format(objMDAAccountingBean.getRemittancesOpenBalbc()));

			Row rowDA = excelSheet.createRow((short) count++);
			Cell cellDA1 = rowDA.createCell(0);
			cellDA1.setCellStyle(my_style1);
			cellDA1.setCellValue("DA Accounting");

			Cell cellDA2 = rowDA.createCell(1);
			cellDA2.setCellStyle(my_style1);
			cellDA2.setCellValue("");

			Cell cellDA3 = rowDA.createCell(2);
			cellDA3.setCellStyle(my_style1);
			cellDA3.setCellValue("");

			setExcelHeader(excelSheet, my_style1, count++);

			// set DA rows
			double totalda = 0.0;
			double totaldabc = 0.0;

			List<MDAAccountingDtlBean> alDAAccountList = objMDAAccountingBean.getlDAAccountingList();
			for (MDAAccountingDtlBean objMDAAccountingDtlBean : alDAAccountList) {
				Row rowDAR = excelSheet.createRow((short) count++);

				Cell cellDAR1 = rowDAR.createCell(0);
				cellDAR1.setCellStyle(my_style2);
				cellDAR1.setCellValue(objMDAAccountingDtlBean.getDescription());

				Cell cellDAR2 = rowDAR.createCell(1);
				cellDAR2.setCellStyle(my_style2);
				cellDAR2.setCellValue(objMDAAccountingDtlBean.getTcAmount());
				totalda = objMDAAccountingDtlBean.getTcAmount() + totalda;
				Cell cellDAR3 = rowDAR.createCell(2);
				cellDAR3.setCellStyle(my_style2);
				cellDAR3.setCellValue(objMDAAccountingDtlBean.getBcAmount());
				totaldabc = objMDAAccountingDtlBean.getBcAmount() + totaldabc;

			}
			// Row added for Sub Total DA
			Row rowDAST = excelSheet.createRow((short) count++);
			Cell cellDAST1 = rowDAST.createCell(0);
			cellDAST1.setCellStyle(my_style1);
			cellDAST1.setCellValue("Sub Total");

			Cell cellDAST2 = rowDAST.createCell(1);
			cellDAST2.setCellStyle(my_style1);
			cellDAST2.setCellValue(totalda);

			Cell cellDAST3 = rowDAST.createCell(2);
			cellDAST3.setCellStyle(my_style1);
			cellDAST3.setCellValue(totaldabc);

			Row rowOC = excelSheet.createRow((short) count++);
			Cell cellOC1 = rowOC.createCell(0);
			cellOC1.setCellStyle(my_style1);
			cellOC1.setCellValue("Other Cost");

			Cell cellOC2 = rowOC.createCell(1);
			cellOC2.setCellStyle(my_style1);

			Cell cellOC3 = rowOC.createCell(2);
			cellOC3.setCellStyle(my_style1);

			setExcelHeader(excelSheet, my_style1, count++);

			// set OC rows
			List<MDAAccountingDtlBean> alOtherCostList = objMDAAccountingBean.getlOtherCostList();
			double totalocr = 0.0;
			double totalocrbc = 0.0;

			for (MDAAccountingDtlBean objMDAAccountingDtlBean : alOtherCostList) {
				Row rowOCR = excelSheet.createRow((short) count++);

				Cell cellOCR1 = rowOCR.createCell(0);
				cellOCR1.setCellStyle(my_style2);
				cellOCR1.setCellValue(objMDAAccountingDtlBean.getOtherdescription());

				Cell cellOCR2 = rowOCR.createCell(1);
				cellOCR2.setCellStyle(my_style2);
				cellOCR2.setCellValue(objMDAAccountingDtlBean.getOtherTCAmount());
				totalocr = objMDAAccountingDtlBean.getOtherTCAmount() + totalocr;

				Cell cellOCR3 = rowOCR.createCell(2);
				cellOCR3.setCellStyle(my_style2);
				cellOCR3.setCellValue(objMDAAccountingDtlBean.getOtherBCAmount());
				totalocrbc = objMDAAccountingDtlBean.getOtherBCAmount() + totalocrbc;

			}
			// Row added for Sub Total OC
			Row rowOCST = excelSheet.createRow((short) count++);
			Cell cellOCST1 = rowOCST.createCell(0);
			cellOCST1.setCellStyle(my_style1);
			cellOCST1.setCellValue("Sub Total");

			Cell cellOCST2 = rowOCST.createCell(1);
			cellOCST2.setCellStyle(my_style1);
			cellOCST2.setCellValue(totalocr);

			Cell cellOCST3 = rowOCST.createCell(2);
			cellOCST3.setCellStyle(my_style1);
			cellOCST3.setCellValue(totalocrbc);

			Row rowRP = excelSheet.createRow((short) count++);
			Cell cellRP1 = rowRP.createCell(0);
			cellRP1.setCellStyle(my_style1);
			cellRP1.setCellValue("Remittance Paid");

			Cell cellRP2 = rowRP.createCell(1);
			cellRP2.setCellStyle(my_style1);

			Cell cellRP3 = rowRP.createCell(2);
			cellRP3.setCellStyle(my_style1);

			setExcelHeader(excelSheet, my_style1, count++);

			// set RP rows
			List<MDAAccountingDtlBean> alremittancePaid = objMDAAccountingBean.getlRemittancePaidList();
			double totalrp = 0.0;
			double totalrpbc = 0.0;

			for (MDAAccountingDtlBean objMDAAccountingDtlBean : alremittancePaid) {
				Row rowRPR = excelSheet.createRow((short) count++);

				Cell cellOCR1 = rowRPR.createCell(0);
				cellOCR1.setCellStyle(my_style2);
				cellOCR1.setCellValue(objMDAAccountingDtlBean.getRemitPaiddescription());

				Cell cellOCR2 = rowRPR.createCell(1);
				cellOCR2.setCellStyle(my_style2);
				cellOCR2.setCellValue(objMDAAccountingDtlBean.getRemitPaidTCAmount());
				totalrp = objMDAAccountingDtlBean.getRemitPaidTCAmount() + totalrp;

				Cell cellOCR3 = rowRPR.createCell(2);
				cellOCR3.setCellStyle(my_style2);
				cellOCR3.setCellValue(objMDAAccountingDtlBean.getRemitPaidBCAmount());
				totalrpbc = objMDAAccountingDtlBean.getRemitPaidBCAmount() + totalrpbc;

			}
			// Row added for Sub Total RP
			Row rowRPST = excelSheet.createRow((short) count++);
			Cell cellRPST1 = rowRPST.createCell(0);
			cellRPST1.setCellStyle(my_style1);
			cellRPST1.setCellValue("Sub Total");

			Cell cellRPST2 = rowRPST.createCell(1);
			cellRPST2.setCellStyle(my_style1);
			cellRPST2.setCellValue(totalrp);

			Cell cellRPST3 = rowRPST.createCell(2);
			cellRPST3.setCellStyle(my_style1);
			cellRPST3.setCellValue(totalrpbc);

			Row rowFC = excelSheet.createRow((short) count++);
			Cell cellFC1 = rowFC.createCell(0);
			cellFC1.setCellStyle(my_style1);
			cellFC1.setCellValue("FREIGHT COLLECTION MADE");

			Cell cellFC2 = rowFC.createCell(1);
			cellFC2.setCellStyle(my_style1);

			Cell cellFC3 = rowFC.createCell(2);
			cellFC3.setCellStyle(my_style1);

			setExcelHeader(excelSheet, my_style1, count++);

			// set FC rows
			List<MDAAccountingDtlBean> alFreightCollection = objMDAAccountingBean.getlAgentsCollectionMade();
			double totalfcr = 0.0;
			double totalfcrbc = 0.0;

			for (MDAAccountingDtlBean objMDAAccountingDtlBean : alFreightCollection) {
				Row rowFCR = excelSheet.createRow((short) count++);

				Cell cellFCR1 = rowFCR.createCell(0);
				cellFCR1.setCellStyle(my_style2);
				cellFCR1.setCellValue(objMDAAccountingDtlBean.getAgentCollectionDescrption());

				Cell cellFCR2 = rowFCR.createCell(1);
				cellFCR2.setCellStyle(my_style2);
				cellFCR2.setCellValue(objMDAAccountingDtlBean.getAgentTCCollectionAmount());
				totalfcr = objMDAAccountingDtlBean.getAgentTCCollectionAmount() + totalfcr;

				Cell cellFCR3 = rowFCR.createCell(2);
				cellFCR3.setCellStyle(my_style2);
				cellFCR3.setCellValue(objMDAAccountingDtlBean.getAgentBCCollectionAmount());
				totalfcrbc = objMDAAccountingDtlBean.getAgentBCCollectionAmount() + totalfcrbc;

			}
			// Row added for Sub Total FCR
			Row rowFCRST = excelSheet.createRow((short) count++);
			Cell cellFCRST1 = rowFCRST.createCell(0);
			cellFCRST1.setCellStyle(my_style1);
			cellFCRST1.setCellValue("Sub Total");

			Cell cellFCRST2 = rowFCRST.createCell(1);
			cellFCRST2.setCellStyle(my_style1);
			cellFCRST2.setCellValue(totalfcr);

			Cell cellFCRST3 = rowFCRST.createCell(2);
			cellFCRST3.setCellStyle(my_style1);
			cellFCRST3.setCellValue(totalfcrbc);

			Row rowRR = excelSheet.createRow((short) count++);
			Cell cellRR1 = rowRR.createCell(0);
			cellRR1.setCellStyle(my_style1);
			cellRR1.setCellValue("REMITTANCE RECEIVED");

			Cell cellRR2 = rowRR.createCell(1);
			cellRR2.setCellStyle(my_style1);

			Cell cellRR3 = rowRR.createCell(2);
			cellRR3.setCellStyle(my_style1);

			setExcelHeader(excelSheet, my_style1, count++);

			// set RR rows
			List<MDAAccountingDtlBean> alRemittanceReceived = objMDAAccountingBean.getlRemittanceReceivedList();
			double totalrr = 0.0;
			double totalrrbc = 0.0;

			for (MDAAccountingDtlBean objMDAAccountingDtlBean : alRemittanceReceived) {
				Row rowFCR = excelSheet.createRow((short) count++);

				Cell cellFCR1 = rowFCR.createCell(0);
				cellFCR1.setCellStyle(my_style2);
				cellFCR1.setCellValue(objMDAAccountingDtlBean.getRemitReceiveddescription());

				Cell cellFCR2 = rowFCR.createCell(1);
				cellFCR2.setCellStyle(my_style2);
				cellFCR2.setCellValue(objMDAAccountingDtlBean.getRemitReceivedTCAmount());
				totalrr = objMDAAccountingDtlBean.getRemitReceivedTCAmount() + totalrr;

				Cell cellFCR3 = rowFCR.createCell(2);
				cellFCR3.setCellStyle(my_style2);
				cellFCR3.setCellValue(objMDAAccountingDtlBean.getRemitReceivedBCAmount());
				totalrrbc = objMDAAccountingDtlBean.getRemitReceivedBCAmount() + totalrrbc;

			}
			// Row added for Sub Total RR
			Row rowRRST = excelSheet.createRow((short) count++);
			Cell cellRRST1 = rowRRST.createCell(0);
			cellRRST1.setCellStyle(my_style1);
			cellRRST1.setCellValue("Sub Total");

			Cell cellRRST2 = rowRRST.createCell(1);
			cellRRST2.setCellStyle(my_style1);
			cellRRST2.setCellValue(totalrr);

			Cell cellRRST3 = rowRRST.createCell(2);
			cellRRST3.setCellStyle(my_style1);
			cellRRST3.setCellValue(totalrrbc);

			Row rowOCredits = excelSheet.createRow((short) count++);
			Cell celloCredits1 = rowOCredits.createCell(0);
			celloCredits1.setCellStyle(my_style1);
			celloCredits1.setCellValue("OTHER CREDITS");

			Cell celloCredits2 = rowOCredits.createCell(1);
			celloCredits2.setCellStyle(my_style1);

			Cell celloCredits3 = rowOCredits.createCell(2);
			celloCredits3.setCellStyle(my_style1);

			setExcelHeader(excelSheet, my_style1, count++);

			// set RR rows
			List<MDAAccountingDtlBean> alotherCredits = objMDAAccountingBean.getlOtherCreditlist();
			double totaloc = 0.0;
			double totalocbc = 0.0;

			for (MDAAccountingDtlBean objMDAAccountingDtlBean : alotherCredits) {
				Row rowFCR = excelSheet.createRow((short) count++);

				Cell cellFCR1 = rowFCR.createCell(0);
				cellFCR1.setCellStyle(my_style2);
				cellFCR1.setCellValue(objMDAAccountingDtlBean.getOtherCreditsDescrption());

				Cell cellFCR2 = rowFCR.createCell(1);
				cellFCR2.setCellStyle(my_style2);
				cellFCR2.setCellValue(objMDAAccountingDtlBean.getOtherCreditsTCAmount());
				totaloc = objMDAAccountingDtlBean.getOtherCreditsTCAmount() + totaloc;

				Cell cellFCR3 = rowFCR.createCell(2);
				cellFCR3.setCellStyle(my_style2);
				cellFCR3.setCellValue(objMDAAccountingDtlBean.getOtherCreditsBCAmount());
				totalocbc = objMDAAccountingDtlBean.getOtherCreditsBCAmount() + totalocbc;

			}
			// Row added for Sub Total OCS
			Row rowOCSST = excelSheet.createRow((short) count++);
			Cell cellOCSST1 = rowOCSST.createCell(0);
			cellOCSST1.setCellStyle(my_style1);
			cellOCSST1.setCellValue("Sub Total");

			Cell cellOCSST2 = rowOCSST.createCell(1);
			cellOCSST2.setCellStyle(my_style1);
			cellOCSST2.setCellValue(totaloc);

			Cell cellOCSST3 = rowOCSST.createCell(2);
			cellOCSST3.setCellStyle(my_style1);
			cellOCSST3.setCellValue(totalocbc);

			Row rowCB = excelSheet.createRow((short) count++);
			Cell cellCB1 = rowCB.createCell(0);
			cellCB1.setCellStyle(my_style1);
			cellCB1.setCellValue("Closing Balance");

			Cell cellCB2 = rowCB.createCell(1);
			cellCB2.setCellStyle(my_style1);
			cellCB2.setCellValue("");

			Cell cellCB3 = rowCB.createCell(2);
			cellCB3.setCellStyle(my_style1);
			cellCB3.setCellValue("");

			setExcelHeader(excelSheet, my_style1, count++);

			// set DA rows

			Row rowCBR = excelSheet.createRow((short) count++);

			/*Cell cellCBR1 = rowCBR.createCell(0);
			cellCBR1.setCellStyle(my_style2);
			cellCBR1.setCellValue(objMDAAccountingBean.getDescription());
*/
			
			
			
			/*Row rowCBR = excelSheet.createRow((short) count++);
*/
			Cell cellCBR1 = rowCBR.createCell(0);
			cellCBR1.setCellStyle(my_style2);
			double tottcamount = totalda + totalocr + totalrp - totalfcr - totalrr - totaloc + objMDAAccountingBean.getRemittancesOpenBal();
			double totbcamount = totaldabc + totalocrbc + totalrpbc - totalfcrbc - totalrrbc - totalocbc + objMDAAccountingBean.getRemittancesOpenBalbc();
			double totaltcamountabs = 0.0;
			double totalbcamountabs = 0.0;
			if (tottcamount < 0 && totbcamount < 0)
			{
				cellCBR1.setCellValue("Due to Marsa Ocean");
			}
			else if(tottcamount > 0 && totbcamount > 0)
			{
				cellCBR1.setCellValue("Due to agent");
			}
			else
			{
			cellCBR1.setCellValue(objMDAAccountingBean.getDescription());
			}
			
			
			Cell cellCBR2 = rowCBR.createCell(1);
			cellCBR2.setCellStyle(my_style2);
			System.out.println(totalda + totalocr + totalrp - totalfcr - totalrr - totaloc + objMDAAccountingBean.getRemittancesOpenBal());
			System.out.println(totaldabc + totalocrbc + totalrpbc - totalfcrbc - totalrrbc - totalocbc + objMDAAccountingBean.getRemittancesOpenBalbc());
			
			System.out.println("BC Value from Table :: "+objMDAAccountingBean.getClosingBcAmount());
			System.out.println("TC Value from Table :: "+objMDAAccountingBean.getClosingTcAmount());

			cellCBR2.setCellValue(objMDAAccountingBean.getClosingTcAmount());
			//cellCBR2.setCellValue(totalda + totalocr + totalrp - totalfcr - totalrr - totaloc + objMDAAccountingBean.getRemittancesOpenBal());
			//double closingtcamount = totalda + totalocr + totalrp - totalfcr - totalrr - totaloc + objMDAAccountingBean.getRemittancesOpenBal();
			
			Cell cellCBR3 = rowCBR.createCell(2);
			cellCBR3.setCellStyle(my_style2);
			//cellCBR3.setCellValue(totaldabc + totalocrbc + totalrpbc - totalfcrbc - totalrrbc - totalocbc + objMDAAccountingBean.getRemittancesOpenBalbc());
			cellCBR3.setCellValue(objMDAAccountingBean.getClosingBcAmount());

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/MDA.xls";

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
			url = path + "/MDA.xls";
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

	
	@Override
	public void excellexport(List<MDAAccountingDtlBean> rowCollectionsplit, String filepath) {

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
			XSSFSheet excelsheet = workbook.createSheet("FREIGHT COLLECTION MADE");
			
			setExcelMainHeader(excelsheet,mainHeaderStyle);
			setExcelSubHeader(excelsheet,subHeaderStyle);
			setExcelRows(excelsheet, workbook, rowCollectionsplit, subHeaderStyle);
			
			
			
			writeExcel(workbook,filepath);
			
			
			
			
			
			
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
			cell.setCellValue("Voucher No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voucher Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ex-Rate");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TC Amount");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BC Amount");
			
			

			
			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, List<MDAAccountingDtlBean> rowCollectionsplit, XSSFCellStyle subHeaderStyle) {
		

		try {
			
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
			
			double totaltc=0.0;
			double totalbc=0.0;
			
			DecimalFormat df = new DecimalFormat("###.##");
			
			

			for (MDAAccountingDtlBean bean:rowCollectionsplit) {
				int count = 0;
				Row row = excelsheet.createRow((short) rCount);
				
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(bean.getVoucherNo());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(bean.getVoucherDate());

				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(bean.getExRate());
				
			
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(bean.getTcAmount());
				totaltc=bean.getTcAmount()+totaltc;
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style3);
				cell.setCellValue(bean.getBcAmount());
				totalbc=bean.getBcAmount()+totalbc;
				rCount = rCount + 1;
			}
			
			Row rowt = excelsheet.createRow((short) rCount);
			
			Cell cellt = rowt.createCell(2);
			cellt.setCellStyle(my_style3);
			cellt.setCellValue("Total");
			
			cellt = rowt.createCell(3);
			cellt.setCellStyle(my_style3);
			cellt.setCellValue(df.format(totaltc));
			
		    cellt = rowt.createCell(4);
			cellt.setCellStyle(my_style3);
			cellt.setCellValue(df.format(totalbc));

			
			//cell.setCellValue("Total");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void writeExcel(XSSFWorkbook workbook, String filepath ) {
		String fileName = null;
		if (!filepath.equals("Details")) {
			fileName = filepath + "/"  + "Details.xlsx";
		} else {
			fileName = filepath + "/Details.xlsx";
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
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 24));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("FREIGHT COLLECTION MADE");
		
		

	}

	@Override
	public boolean approve(MDAAccountingBean objMDAAccountingBean) {
		return objMDAAccountingDAO.approve(objMDAAccountingBean);
	}

	@Override
	public MDAAccountingResultBean getDropDown() {

		return objMDAAccountingDAO.getDropDown();
	}

	@Override
	public List<MDAAccountingBean> getMDAListAgent(MDAAccountingBean objMDAAccountingBean) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.getMDAListAgent(objMDAAccountingBean);
	}

	@Override
	public List<MDAAccountingBean> getSupplierYear(String agentCode, String companyCode) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.getSupplierYear(agentCode, companyCode);
	}

	@Override
	public List<MDAAccountingBean> getSupplierMonth(String agentCode, String companyCode, String year) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.getSupplierMonth(agentCode, companyCode, year);
	}

	@Override
	public boolean updateClosingBalance(MDAAccountingBean objMDAAccountingBean) {
		return objMDAAccountingDAO.updateClosingBalance(objMDAAccountingBean);
	}
	
	@Override
	public MDAAccountingResultBean approveClaim(MDAAccountingBean objMDAAccountingBean) {
		return objMDAAccountingDAO.approveClaim(objMDAAccountingBean);
	}

	@Override
	public List<MDAAccountingDtlBean> getRemittancePaidList(String agentCode, int month, int year, String companyCode) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.getRemittancePaidList(agentCode, month, year, companyCode);
	}
	
	@Override
	public List<MDAAccountingDtlBean> getlOtherdebitslist(String agentCode, int month, int year,String companyCode) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.getlOtherdebitslist(agentCode, month, year,companyCode);
	}

	@Override
	public List<MDAAccountingDtlBean> getRemittanceReceivedList(String agentCode, int month, int year, String companyCode) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.getRemittanceReceivedList(agentCode, month, year, companyCode);
	}
	
	@Override
	public MDAAccountingResultBean approveAC(MDAAccountingBean objMDAAccountingBean) {
		return objMDAAccountingDAO.approveAC(objMDAAccountingBean);
	}
	
	@Override
	public MDAAccountingResultBean approveOCR(MDAAccountingBean objMDAAccountingBean) {
		return objMDAAccountingDAO.approveOCR(objMDAAccountingBean);
	}
	
	@Override
	public boolean voyageOPR(MDAAccountingBean objMDAAccountingBean) {
		return objMDAAccountingDAO.voyageOPR(objMDAAccountingBean);
	}
	
	
	@Override
	public List<MDAAccountingBean> getMatchTcBc(String agentCode, int month, int year,String companyCode) {
		return objMDAAccountingDAO.getMatchTcBc(agentCode, month, year, companyCode);
	}
	
	@Override
	public boolean getApproveMda(MDAAccountingBean objMDAAccountingBean) {
		return objMDAAccountingDAO.getApproveMda(objMDAAccountingBean);
	}
	
	@Override
	public List<MDAAccountingBean>getSubmitNilMsa(String agentCode, String companyCode) {
		return objMDAAccountingDAO.getSubmitNilMsa(agentCode, companyCode);
	}

	@Override
	public boolean uploadOtherCreditsFiles(MultipartFile[] multiFile) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.uploadOtherCreditsFiles(multiFile);
	}

	@Override
	public boolean approveOD(MDAAccountingBean objMDAAccountingBean) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.approveOD(objMDAAccountingBean);
	}

	@Override
	public boolean rejectOD(String agentCode, int month, int year, String companyCode, String invoiceNo) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.rejectOD(agentCode,month,year,companyCode,invoiceNo);
	}

	@Override
	public List<MDAAccountingBean> getPostPonedList(String agentCode, int mon, int lastyear, String companyCode, int originalmonth, int originalyear) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.getPostPonedList(agentCode,mon,lastyear,companyCode,originalmonth,originalyear);
	}

	@Override
	public List<MDAAccountingDtlBean> getOverDueFreightCollectionList(String agentCode, int month, int year, String companyCode) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.getOverDueFreightCollectionList(agentCode,month,year,companyCode);
	}

	@Override
	public MDAAccountingResultBean approveOCRNew(MDAAccountingBean objMDAAccountingBean) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.approveOCRNew(objMDAAccountingBean);
	}
	
	@Override
	public MDAAccountingBean getvoyageUnallocatedList1(MDAAccountingBean invoiceBean) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.getvoyageUnallocatedList1(invoiceBean);
	}
	
	@Override
	public boolean uploadOtherDebitsFiles(MultipartFile[] multiFile) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.uploadOtherDebitsFiles(multiFile);
	}

	@Override
	public List<MDAAccountingBean> getRejectedDAList(String agentCode, int mon, int lastyear, String companyCode) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.getRejectedDAList(agentCode,mon,lastyear,companyCode);
	}

	@Override
	public List<MDAAccountingDtlBean> getSetOffList(String agentCode, int month, int year, String companyCode) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.getSetOffList(agentCode,month,year,companyCode);
	}
	
	@Override
	public List<MDAAccountingDtlBean> getAgencyMonitoringList(String agentCode, int month, int year) {
		return objMDAAccountingDAO.getAgencyMonitoringList(agentCode, month, year);
	}

	@Override
	public boolean entirePostpone(DisbursementAccountingBean objDAAccountingBean, String userId) {
		// TODO Auto-generated method stub
		return objMDAAccountingDAO.entirePostpone(objDAAccountingBean, userId);	}
	
	
	@Override
	public MDAAccountingResultBean approveOtherCredit(MDAAccountingBean objMDAAccountingBean) {
		return objMDAAccountingDAO.approveOtherCredit(objMDAAccountingBean);
	}
	
//	@Override
//	public List<MDAAccountingBean> getMsaList() throws Exception{
//		// TODO Auto-generated method stub
//		return objMDAAccountingDAO.getMsaList(); 
//	}
	
	@Override
	public MDAAccountingResultBean getMsaList() throws CustomException {
		return objMDAAccountingDAO.getMsaList();
	}
	
	@Override
	public String exportMSAExcel(List<MDAAccountingBean> ob, String path) throws IOException {
		
		
		String Formcode = "F0413";
		String Exporttype=".xls";
		String ExportName="MsaExportedList";
		// TODO Auto-generated method stub
	    String fileName = "";
	    
		try {
			HSSFWorkbook wb = new HSSFWorkbook();
			HSSFCellStyle mainHeaderStyle = wb.createCellStyle();
			mainHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);

			mainHeaderStyle.setFont(font);
			
			/**
			 * Style For Focus on SubHeader
			 */

			HSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			subHeaderStyle.setAlignment(subHeaderStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.ROYAL_BLUE.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
			
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 150);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.WHITE.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			
			HSSFSheet excelsheet = wb.createSheet("MSA");
			setExcelHeaderRow(excelsheet,subHeaderStyle);
			setExcelRow(excelsheet,wb,ob, subHeaderStyle);
			
			
			for (int i = 0; i < 9; i++) {
				excelsheet.autoSizeColumn(i);
			}
			
			writeExcelSheet(wb, path);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return fileName;
	}
	
	private void setExcelHeaderRow(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
				try {
					
					int rowNumber = 0;			
					Row row0 = excelsheet.createRow((short)0);
					row0.setHeight((short) 300);
					subHeaderStyle.setWrapText(true);

				    Cell cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("SL.NO");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("COMPANY");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("PORT");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("AGENT NAME");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("LAST MSA SUBMITTED");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("LAST MSA SUBMITTED DATE");
					
					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("APPROVED DATE");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("CLOSING BALANCE(USD)");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("DUE TO");	
				}
				catch (Exception e) {
					e.printStackTrace();
				}
		
	}
	
	private void setExcelRow(HSSFSheet excelsheet, HSSFWorkbook wb,List<MDAAccountingBean> ob, HSSFCellStyle subHeaderStyle) throws IOException, Exception {
		// TODO Auto-generated method stub
				
				
		try {
			
			HSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(font1);
			//my_style2.setWrapText(true);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			
			
		
			HSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 50);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);			
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			
			
			HSSFCellStyle dateCellStyle1 = wb.createCellStyle();
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 50);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font3.setFontHeightInPoints((short) 10);

			
			dateCellStyle1.setFont(font3);
			//my_style2.setWrapText(true);
			dateCellStyle1.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			dateCellStyle1.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			dateCellStyle1.setBorderRight(HSSFCellStyle.BORDER_THIN);
			dateCellStyle1.setBorderTop(HSSFCellStyle.BORDER_THIN);
			dateCellStyle1.setAlignment(HSSFCellStyle.ALIGN_LEFT);
						
			CreationHelper createHelper = wb.getCreationHelper();
			dateCellStyle1.setDataFormat(createHelper.createDataFormat().getFormat("MMM-yy"));
			
			SimpleDateFormat dt2 = new SimpleDateFormat("MMM-yy");
			
			int rowNumberCount = 1;
			   for (MDAAccountingBean values : ob) {
					
				int count = 0;
				Row row0 = excelsheet.createRow(rowNumberCount++);

			
				Cell cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getSlNo());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getCompanyCode());

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getPortCode());
				
				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getSupplierName());

				Date today = dt2.parse(values.getLastSubmittedMonth());
				cell = row0.createCell(count++);
				cell.setCellStyle(dateCellStyle1);
				cell.setCellValue(today);

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getSubmittedDate());
				
				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getApproveDate());
				
				if(values.getClosingBalance() == null) {
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(0.00);	
				}else {
					cell = row0.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Double.parseDouble(values.getClosingBalance()));
				}
				

				cell = row0.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue(values.getDueToStatus());

			   }

		} catch (Exception e) {
			e.printStackTrace();
		}		
		
	}
			
	private static void writeExcelSheet(HSSFWorkbook myWorkBook, String filePath) {
		String l_str_file_out = filePath + "/MsaExportedList.xls";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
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

	}

	@Override
	public CommonUtilityBean approveAMF(MDAAccountingBean objMDAAccountingBean) {
		return objMDAAccountingDAO.approveAMF(objMDAAccountingBean);
	}
}