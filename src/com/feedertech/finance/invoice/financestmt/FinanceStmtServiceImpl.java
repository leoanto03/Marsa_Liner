package com.feedertech.finance.invoice.financestmt;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFClientAnchor;
import org.apache.poi.hssf.usermodel.HSSFPatriarch;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.hssf.util.HSSFRegionUtil;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.reports.finance.balanceSheet.BalanceSheetDao;
import com.feedertech.reports.finance.profitandloss.ProfitAndLossDAO;

@Service
public class FinanceStmtServiceImpl implements FinanceStmtService {

	@Autowired
	FinanceStmtDao objFinanceStmtDao;
	@Autowired
	ProfitAndLossDAO objProfitAndLossDao;
	@Autowired
	BalanceSheetDao objBalanceSheetDao;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	AuditLogDAO auditLogDao;

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") || value.trim().isEmpty() ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public String generateExcelFile(FinanceStmtBean bean) {
		String filename = "";
		
		String Formcode = "F3513";
		String Exporttype=".xls";
		String ExportName="CashBankFlow";
		try {
			
			
			
			HSSFWorkbook wb = new HSSFWorkbook();
			HSSFSheet index = wb.createSheet("Index");
			HSSFSheet pl = wb.createSheet("P&L");
			HSSFSheet plschdle = wb.createSheet("P&L SCHDLE");
			HSSFSheet bs = wb.createSheet("B.S");
			HSSFSheet bschdle = wb.createSheet("B.SCHDLE");
			HSSFSheet cashflow = wb.createSheet("Cash Flow");
		 
			/*
			 * HSSFSheet fin = wb.createSheet("Fin - 2016"); HSSFSheet thconsol
			 * = wb.createSheet("TB-CONSOL"); HSSFSheet fasset =
			 * wb.createSheet("F.ASSET"); HSSFSheet rltdpty =
			 * wb.createSheet("Rltd Pty"); HSSFSheet inventory =
			 * wb.createSheet("Inventory"); HSSFSheet cashbank =
			 * wb.createSheet("Cash & Bank"); HSSFSheet loansadv =
			 * wb.createSheet("Loans & Adv"); HSSFSheet deposits =
			 * wb.createSheet("Deposits"); HSSFSheet otherrec =
			 * wb.createSheet("Other Receivables"); HSSFSheet prepay =
			 * wb.createSheet("Prepaymnts"); HSSFSheet trdebtors =
			 * wb.createSheet("Tr.Debtors"); HSSFSheet loan =
			 * wb.createSheet("Loan"); HSSFSheet jvpartner =
			 * wb.createSheet("JV Partner's ac."); HSSFSheet accruedex =
			 * wb.createSheet("Accrued Exp"); HSSFSheet otherpayable =
			 * wb.createSheet("Other payable"); HSSFSheet tcreaditors =
			 * wb.createSheet("TCreditors"); HSSFSheet sharecapital =
			 * wb.createSheet("Share Capital"); HSSFSheet scapital =
			 * wb.createSheet("Scapital");
			 */
			HSSFSheet relatedparty = wb.createSheet("RelatedParty");
			relatedparty.setColumnWidth(0, 20 * 256);
		 
			String financeyear = bean.getFinanceyear();
			 
			if (checkData(financeyear).isEmpty()) {
				financeyear = String.valueOf(Calendar.getInstance().get(Calendar.YEAR));
				bean.setFinanceyear(financeyear);
			}
		 
			Map<String, FinanceStmtBean> hmProfitLossMap = objFinanceStmtDao.getProfitLossReportList(bean);
			List<FinanceStmtBean> lrealtedparty = objFinanceStmtDao.getRelatedParty(bean);
			exportIndexData(wb, bean.getToDate(), index,wb.createCellStyle(), "");
		 
			exportBSScheduleExcel(wb, bschdle, bean, hmProfitLossMap);
			exportBSExcel(wb, bs, bean, hmProfitLossMap);
			exportPLScheduleExcel(wb, plschdle, bean, hmProfitLossMap);
			exportPLExcel(wb, pl, bean, hmProfitLossMap);
			exportRelatedPartyExcel(wb, relatedparty, bean, lrealtedparty);
			exportCashFlowExcel(wb, cashflow, bean, hmProfitLossMap);

			writeExcel(wb, ConfigurationProps.exportFilesPath, bean.getFilename());

			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
			try {
				FinanceStmtBean beanLog = new FinanceStmtBean();
				auditLogDao.auditLogForInsertList(beanLog,"F3513","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return filename;
	}

	public boolean exportCashFlowExcel(HSSFWorkbook workbook, HSSFSheet excelSheet, FinanceStmtBean objFinanceStmtBean, Map<String, FinanceStmtBean> hmcashflowMap) {

		try {
			// Blank workbook
			HSSFCellStyle my_style = workbook.createCellStyle();
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			HSSFCellStyle my_style3 = workbook.createCellStyle();
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			HSSFCellStyle my_style5 = workbook.createCellStyle();

			createStyle(workbook, my_style, my_style1, my_style2, my_style3, my_style4, my_style5);

			// Create a blank sheet

			// set main header
			setExcelMainHeader(workbook, objFinanceStmtBean.getToDate(), excelSheet, my_style, "Cash Bank Flow");

			// set header
			// setExcelHeader(excelSheet, my_style1);

			// set Data

			int record = 3, sno = 1;
			int firstRow = 0, firstSgRow = 0, firstAhRow = 0;
			int lastRow = 0;

			int counter = 13;
			try {

				Iterator<Entry<String, FinanceStmtBean>> it = hmcashflowMap.entrySet().iterator();

				// Row 2 Empty row
				Row row2 = excelSheet.createRow((short) counter++);
				row2.setHeight((short) 350);

				// Row 3
				Row row3 = excelSheet.createRow((short) counter++);
				row3.setHeight((short) 350);
				Cell cell30 = row3.createCell(0);
	
				cell30.setCellStyle(my_style);
				cell30.setCellValue("");
				Cell cell31 = row3.createCell(1);
				cell31.setCellStyle(my_style);
				cell31.setCellValue(objFinanceStmtBean.getToDate());

				Row row1 = excelSheet.createRow((short) counter++);
				row1.setHeight((short) 350);

				Cell cell10 = row1.createCell(0);
				cell10.setCellStyle(my_style);
				cell10.setCellValue("Profit for the year on ordinary activities");

				Cell cell11 = row1.createCell(1);
				cell11.setCellStyle(my_style);
				double dProfitLosscost = 0.0;
				it = hmcashflowMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ((hmRow.getKey()).startsWith("40") || (hmRow.getKey()).startsWith("50") || (hmRow.getKey()).startsWith("70") || (hmRow.getKey()).startsWith("60")
							|| (hmRow.getKey()).startsWith("80") || (hmRow.getKey()).startsWith("90")) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						dProfitLosscost += objVesselEquipBean.getCurrentgroupAmount();

					}

				}
				cell11.setCellValue(dProfitLosscost);

				row1 = excelSheet.createRow((short) counter++);
				Row row4 = excelSheet.createRow((short) counter++);
				row4.setHeight((short) 350);

				Cell cell40 = row4.createCell(0);
				cell40.setCellStyle(my_style);
				cell40.setCellValue("DEPRECIATION");

				Cell cell41 = row4.createCell(1);
				cell41.setCellStyle(my_style);
				double dDepreciation = 0.0, dFinanceCost = 0.0;
				it = hmcashflowMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ((hmRow.getKey()).startsWith("50")) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();

						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
						for (FinanceStmtBean objAhlist : lAhlist) {
							if (objAhlist.getAccountHeadName().startsWith("DEPRECIATION")) {

								dDepreciation += objVesselEquipBean.getCurrentAmount();

							}
						}

					}

				}
				cell41.setCellValue(dDepreciation);

				Row row5 = excelSheet.createRow((short) counter++);
				row5.setHeight((short) 350);

				Cell cell50 = row5.createCell(0);
				cell50.setCellStyle(my_style);
				cell50.setCellValue("Finance Costs");

				Cell cell51 = row5.createCell(1);
				cell51.setCellStyle(my_style);

				it = hmcashflowMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ((hmRow.getKey()).startsWith("90")) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						dFinanceCost += objVesselEquipBean.getCurrentgroupAmount();

					}

				}
				double cAccReceivableTotal = 0.0, pAccReceivableTotal = 0.0;
				cell51.setCellValue(dFinanceCost);

				Row row6 = excelSheet.createRow((short) counter++);

				row6 = excelSheet.createRow((short) counter++);
				row6.setHeight((short) 350);

				Cell cell60 = row6.createCell(0);
				cell60.setCellStyle(my_style3);
				cell60.setCellValue("Net Operating Profit before Working Capital Changes");

				Cell cell61 = row6.createCell(1);
				cell61.setCellStyle(my_style3);
				cell61.setCellValue(dFinanceCost + dDepreciation + dProfitLosscost);

				Row row7 = excelSheet.createRow((short) counter++);

				double cInventoryTotal = 0.0, pInventoryTotal = 0.0;
				Row row8 = excelSheet.createRow((short) counter++);
				Cell cel80 = row8.createCell(0);
				cel80.setCellStyle(my_style);
				cel80.setCellValue("Inventories");

				Cell cell81 = row8.createCell(1);
				cell81.setCellStyle(my_style);

				it = hmcashflowMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ("1005".equals(hmRow.getKey())) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						cInventoryTotal += objVesselEquipBean.getCurrentgroupAmount();
						pInventoryTotal += objVesselEquipBean.getPreviousgroupAmount();
						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();

					}

				}
				cell81.setCellValue(pInventoryTotal - cInventoryTotal);

				Row row9 = excelSheet.createRow((short) counter++);
				row9.setHeight((short) 350);

				Cell cell90 = row9.createCell(0);
				cell90.setCellStyle(my_style);
				cell90.setCellValue("Trade receivable");

				Cell cell91 = row9.createCell(1);
				cell91.setCellStyle(my_style);

				it = hmcashflowMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ("1004".equals(hmRow.getKey()) || "1006".equals(hmRow.getKey()) || "1007".equals(hmRow.getKey()) || "1008".equals(hmRow.getKey())
							|| "1009".equals(hmRow.getKey()) || "1010".equals(hmRow.getKey()) || "1012".equals(hmRow.getKey())) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						cAccReceivableTotal += objVesselEquipBean.getCurrentgroupAmount();
						pAccReceivableTotal += objVesselEquipBean.getPreviousgroupAmount();

					}

				}
				cell91.setCellValue(pAccReceivableTotal - cAccReceivableTotal);
				

				 row9 = excelSheet.createRow((short) counter++);
				row9.setHeight((short) 350);
				
				 cell90 = row9.createCell(0);
				cell90.setCellStyle(my_style);
				cell90.setCellValue("Due from related parties ");

				  cell91 = row9.createCell(1);
				cell91.setCellStyle(my_style);
				cell91.setCellValue(0);
				
				double cAccountPayable = 0.0;
				double pAccountPayable = 0.0;
				Row row32 = excelSheet.createRow((short) counter++);
				row32.setHeight((short) 350);

				Cell cell320 = row32.createCell(0);
				cell320.setCellStyle(my_style);
				cell320.setCellValue("Trade payables");

				Cell cell321 = row32.createCell(1);
				cell321.setCellStyle(my_style);

				it = hmcashflowMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ("2001".equals(hmRow.getKey()) || "2002".equals(hmRow.getKey()) || "2003".equals(hmRow.getKey()) || "2004".equals(hmRow.getKey())
							|| "2005".equals(hmRow.getKey())) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();

						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
						for (FinanceStmtBean objAhlist : lAhlist) {

							cAccountPayable += objAhlist.getCurrentAmount();
							pAccountPayable += objAhlist.getPreviousAmount();
						}

					}

					if ("2006".equals(hmRow.getKey()) || "2007".equals(hmRow.getKey()) || "2008".equals(hmRow.getKey())) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();

						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
						for (FinanceStmtBean objAhlist : lAhlist) {
							if ("20060002".equals(objAhlist.getAccountHeadCode()) || "20060003".equals(objAhlist.getAccountHeadCode())
									|| "20060004".equals(objAhlist.getAccountHeadCode()) || "20060005".equals(objAhlist.getAccountHeadCode())
									|| "20060006".equals(objAhlist.getAccountHeadCode()) || "20070001".equals(objAhlist.getAccountHeadCode())
									|| "20080001".equals(objAhlist.getAccountHeadCode())) {

								cAccountPayable += objAhlist.getCurrentAmount();
								pAccountPayable += objAhlist.getPreviousAmount();
							}
						}

					}
				}

				cell321.setCellValue(pAccountPayable - cAccountPayable);
				 row9 = excelSheet.createRow((short) counter++);
					row9.setHeight((short) 350);
					
					 cell90 = row9.createCell(0);
					cell90.setCellStyle(my_style);
					cell90.setCellValue("Employees terminal benefits");

					  cell91 = row9.createCell(1);
					cell91.setCellStyle(my_style);
					cell91.setCellValue(0);
				double cCashbankTotal = 0.0, pCashbankTotal = 0.0;

				Row row10 = excelSheet.createRow((short) counter++);
				row10.setHeight((short) 350);

				Cell cell100 = row10.createCell(0);
				cell100.setCellStyle(my_style);
				cell100.setCellValue("Bank Balances and Cash ");

				Cell cell101 = row10.createCell(1);
				cell101.setCellStyle(my_style);

				it = hmcashflowMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ("1002".equals(hmRow.getKey()) || "1003".equals(hmRow.getKey())) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						cCashbankTotal += objVesselEquipBean.getCurrentgroupAmount();
						pCashbankTotal += objVesselEquipBean.getPreviousgroupAmount();

					}

				}
				cell101.setCellValue(pCashbankTotal - cCashbankTotal);

				Row row11 = excelSheet.createRow((short) counter++);
				row11.setHeight((short) 350);
				Cell cell110 = row11.createCell(0);
				cell110.setCellStyle(my_style3);
				cell110.setCellValue("Net Cash Inflow from Operating Activities ");

				Cell cell111 = row11.createCell(1);
				cell111.setCellStyle(my_style3);
				cell111.setCellValue((pInventoryTotal - cInventoryTotal) + (pAccReceivableTotal - cAccReceivableTotal) + (pAccountPayable - cAccountPayable)
						+ (pCashbankTotal - cCashbankTotal)+dProfitLosscost);

				 
				Row row12 = excelSheet.createRow((short) counter++);
				 row9 = excelSheet.createRow((short) counter++);
					row9.setHeight((short) 350);
					
					 cell90 = row9.createCell(0);
					cell90.setCellStyle(my_style);
					cell90.setCellValue("Sale/Purchase of fixed assets");

					  cell91 = row9.createCell(1);
					cell91.setCellStyle(my_style);
					cell91.setCellValue(0);
				double pinvestments=0.0,cinvestments=0.0;
				row12 = excelSheet.createRow((short) counter++);
				Cell cell120 = row12.createCell(0);
				cell120.setCellStyle(my_style);
				cell120.setCellValue("Investments");

				Cell cell121 = row12.createCell(1);
				cell121.setCellStyle(my_style);

				it = hmcashflowMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 
					if ("1011".equals(hmRow.getKey())) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						cinvestments += objVesselEquipBean.getCurrentgroupAmount();
						pinvestments += objVesselEquipBean.getPreviousgroupAmount();

					}

				}
				cell121.setCellValue(pinvestments - cinvestments);
				
				
				

				Row row13 = excelSheet.createRow((short) counter++);
				row13.setHeight((short) 350);
				Cell cell130 = row13.createCell(0);
				cell130.setCellStyle(my_style3);
				cell130.setCellValue("Net Cash Inflow From Investing Activities ");

				Cell cell131 = row13.createCell(1);
				cell131.setCellStyle(my_style2);
				cell131.setCellValue((pinvestments - cinvestments));

				Row row14 = excelSheet.createRow((short) counter++);
				Row row15 = excelSheet.createRow((short) counter++);

				Row row16 = excelSheet.createRow((short) counter++);
				row16.setHeight((short) 350);
				Cell cell160 = row16.createCell(0);
				cell160.setCellStyle(my_style);
				cell160.setCellValue("Cash flow from financing activities ");

				Cell cell161 = row16.createCell(1);
				cell161.setCellStyle(my_style);
				cell161.setCellValue("");

				Row row17 = excelSheet.createRow((short) counter++);
				row17.setHeight((short) 350);

				Cell cell170 = row17.createCell(0);
				cell170.setCellStyle(my_style);
				cell170.setCellValue("Finance Costs");

				Cell cell171 = row17.createCell(1);
				cell171.setCellStyle(my_style);
				cell171.setCellValue(-dFinanceCost);

				Row row18 = excelSheet.createRow((short) counter++);

				Cell cell180 = row18.createCell(0);
				cell180.setCellStyle(my_style);
				cell180.setCellValue("Shareholders Account");

				Cell cell181 = row18.createCell(1);
				cell181.setCellStyle(my_style);

				it = hmcashflowMap.entrySet().iterator();
				double cShareholderAccount = 0.0, pShareholderAccount = 0.0;
				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ("3001".equals(hmRow.getKey())) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();

						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
						for (FinanceStmtBean objAhlist : lAhlist) {
							if ("30010004".equals(objAhlist.getAccountHeadCode())) {

								cShareholderAccount += objAhlist.getCurrentAmount();
								pShareholderAccount += objAhlist.getPreviousAmount();
							}
						}

					}

				}

				cell181.setCellValue(pShareholderAccount - cShareholderAccount);

				 row9 = excelSheet.createRow((short) counter++);
					row9.setHeight((short) 350);
					
					 cell90 = row9.createCell(0);
					cell90.setCellStyle(my_style);
					cell90.setCellValue("Loans");

					  cell91 = row9.createCell(1);
					cell91.setCellStyle(my_style);
					cell91.setCellValue(0);
				Row row19 = excelSheet.createRow((short) counter++);
				Cell cell190 = row19.createCell(0);
				cell190.setCellStyle(my_style3);
				cell190.setCellValue("Net Cash (Used in) financing activities");

				Cell cell191 = row19.createCell(1);
				cell191.setCellStyle(my_style2);
				cell191.setCellValue(pShareholderAccount - cShareholderAccount - dFinanceCost);

				row19 = excelSheet.createRow((short) counter++);

				row19 = excelSheet.createRow((short) counter++);
				cell190 = row19.createCell(0);
				cell190.setCellStyle(my_style3);
				cell190.setCellValue("Net Increase in cash and cash equivalents");

				cell191 = row19.createCell(1);
				cell191.setCellStyle(my_style2);
				cell191.setCellValue((pInventoryTotal - cInventoryTotal) + (pAccReceivableTotal - cAccReceivableTotal) + (pAccountPayable - cAccountPayable)
						+ (pCashbankTotal - cCashbankTotal)+dProfitLosscost+(pinvestments - cinvestments) + pShareholderAccount - cShareholderAccount - dFinanceCost);

				Row row20 = excelSheet.createRow((short) counter++);
				double ccashbankcost=0.0,pcashbankcost=0.0;
				row20 = excelSheet.createRow((short) counter++);
				Cell cell200 = row20.createCell(0);
				cell200.setCellStyle(my_style3);
				cell200.setCellValue("Cash and bank at the beginning of the year");

				Cell cell201 = row20.createCell(1);
				cell201.setCellStyle(my_style2);

				it = hmcashflowMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ("1002".equals(hmRow.getKey()) || "1003".equals(hmRow.getKey())) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						ccashbankcost += objVesselEquipBean.getCurrentgroupAmount();
						pcashbankcost += objVesselEquipBean.getPreviousgroupAmount();
					}

				}
				cell201.setCellValue(pcashbankcost);

				Row row21 = excelSheet.createRow((short) counter++);
				row21.setHeight((short) 350);

				Cell cell210 = row21.createCell(0);
				cell210.setCellStyle(my_style3);
				cell210.setCellValue("Cash and cash equivalents for the year ");

				Cell cell211 = row21.createCell(1);
				cell211.setCellStyle(my_style2);
				cell211.setCellValue((pInventoryTotal - cInventoryTotal) + (pAccReceivableTotal - cAccReceivableTotal) + (pAccountPayable - cAccountPayable)
						+ (pCashbankTotal - cCashbankTotal)+dProfitLosscost+(pinvestments - cinvestments) + pShareholderAccount - cShareholderAccount - dFinanceCost+pcashbankcost);

				Row row22 = excelSheet.createRow((short) counter++);
				

				Row row23 = excelSheet.createRow((short) counter++);
				row23.setHeight((short) 350);

				Cell cell230 = row23.createCell(0);
				cell230.setCellStyle(my_style3);
				cell230.setCellValue("Cash and Cash Equivalents  "+objFinanceStmtBean.getToDate());

				Cell cell231 = row23.createCell(1);
				cell231.setCellStyle(my_style2);
				cell231.setCellValue(ccashbankcost);

			} catch (Exception e) {
				e.printStackTrace();
			}

			for (int i = 0; i < 7; i++) {
				excelSheet.autoSizeColumn(i);
			}
		 	excelSheet.setColumnWidth(0, 1000*25);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;

	}

	public boolean exportBSExcel(HSSFWorkbook workbook, HSSFSheet excelSheet, FinanceStmtBean objFinanceStmtBean, Map<String, FinanceStmtBean> hmBalanceSheetMap) {
		try {
			// Blank workbook
			HSSFCellStyle my_style = workbook.createCellStyle();
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			HSSFCellStyle my_style3 = workbook.createCellStyle();
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			HSSFCellStyle my_style5 = workbook.createCellStyle();

			createStyle(workbook, my_style, my_style1, my_style2, my_style3, my_style4, my_style5);
			int counter = 13;
			// Create a blank sheet

			// set main header
			setExcelMainHeader(workbook, objFinanceStmtBean.getFromDate(), excelSheet, my_style, "Balance Sheet");

			// set header
			// setExcelHeader(excelSheet, my_style1);

			// set Data
			String[] fromdate=objFinanceStmtBean.getFromDate().split("/");
			String[] todate=objFinanceStmtBean.getToDate().split("/");
			
			String previousFromdate=fromdate[0]+"/"+fromdate[1]+"/"+String.valueOf(Integer.parseInt(objFinanceStmtBean.getFinanceyear())-1);
			String previoustodate=todate[0]+"/"+todate[1]+"/"+String.valueOf(Integer.parseInt(objFinanceStmtBean.getFinanceyear())-1);
			
			Iterator<Entry<String, FinanceStmtBean>> it = hmBalanceSheetMap.entrySet().iterator();

			// Row 2
			Row row2 = excelSheet.createRow((short) counter++);
			row2.setHeight((short) 350);
			Cell cell20 = row2.createCell(0);
			cell20.setCellStyle(my_style);
			cell20.setCellValue("ASSET");

			Cell cell21 = row2.createCell(1);
			cell21.setCellStyle(my_style);
			cell21.setCellValue(objFinanceStmtBean.getToDate());

			Cell cell22 = row2.createCell(2);
			cell22.setCellStyle(my_style);
			cell22.setCellValue(previoustodate);

			// Row 3
			Row row3 = excelSheet.createRow((short) counter++);
			row3.setHeight((short) 350);
			Cell cell30 = row3.createCell(0);
			cell30.setCellStyle(my_style);
			cell30.setCellValue("Non-Current Assets");
			Cell cell31 = row3.createCell(1);
			cell31.setCellStyle(my_style);
			cell31 = row3.createCell(2);
			cell31.setCellStyle(my_style);

			// Row 4
			Row row4 = excelSheet.createRow((short) counter++);
			row4.setHeight((short) 350);
			Cell cell40 = row4.createCell(0);
			cell40.setCellStyle(my_style3);
			cell40.setCellValue("Vessels and Equipment - ( A )");

			Cell cell41 = row4.createCell(1);
			cell41.setCellStyle(my_style2);

			Cell cell42 = row4.createCell(2);
			cell42.setCellStyle(my_style2);

			// Row for Vessels and Equipment

			double cVesselEquipmentTotal = 0.0, cInvestmentTotal = 0.0, cInventoryTotal = 0.0, cAccReceivableTotal = 0.0, cCashbankTotal = 0.0;
			double pVesselEquipmentTotal = 0.0, pInvestmentTotal = 0.0, pInventoryTotal = 0.0, pAccReceivableTotal = 0.0, pCashbankTotal = 0.0;
			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("1000".equals(hmRow.getKey()) || "1001".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();
					cVesselEquipmentTotal += objVesselEquipBean.getCurrentgroupAmount();
					pVesselEquipmentTotal += objVesselEquipBean.getPreviousgroupAmount();

				}

			}
			cell41.setCellValue(cVesselEquipmentTotal);
			cell42.setCellValue(pVesselEquipmentTotal);
			// Row for investments
			Row row5 = excelSheet.createRow((short) counter++);
			row5.setHeight((short) 350);

			Cell cell50 = row5.createCell(0);
			cell50.setCellStyle(my_style3);
			cell50.setCellValue("Investment - ( B )");

			Cell cell51 = row5.createCell(1);
			cell51.setCellStyle(my_style2);

			Cell cell52 = row5.createCell(2);
			cell52.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("1011".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();
					cInvestmentTotal += objVesselEquipBean.getCurrentgroupAmount();
					pInvestmentTotal += objVesselEquipBean.getPreviousgroupAmount();
					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();

				}

			}
			cell51.setCellValue(cInvestmentTotal);
			cell52.setCellValue(pInvestmentTotal);

			// Total row for non - current asset

			Row row6 = excelSheet.createRow((short) counter++);
			row6.setHeight((short) 350);
			Cell cell60 = row6.createCell(0);
			cell60.setCellStyle(my_style);
			cell60.setCellValue("TOTAL C= A+B");

			Cell cell61 = row6.createCell(1);
			cell61.setCellStyle(my_style);
			cell61.setCellValue(cInvestmentTotal + cVesselEquipmentTotal);

			Cell cell62 = row6.createCell(2);
			cell62.setCellStyle(my_style);
			cell62.setCellValue(pInvestmentTotal + pVesselEquipmentTotal);

			// Empty row
			Row row7 = excelSheet.createRow((short) counter++);
			row7.setHeight((short) 350);

			// Current asset row heading
			Row row8 = excelSheet.createRow((short) counter++);
			row8.setHeight((short) 350);
			Cell cell80 = row8.createCell(0);
			cell80.setCellStyle(my_style);
			cell80.setCellValue("Current Assets");
			Cell cell81 = row8.createCell(1);
			cell81.setCellStyle(my_style);

			// Row for Inventory
			Row row9 = excelSheet.createRow((short) counter++);
			row9.setHeight((short) 350);

			Cell cell90 = row9.createCell(0);
			cell90.setCellStyle(my_style3);
			cell90.setCellValue("Inventories - ( D )");

			Cell cell91 = row9.createCell(1);
			cell91.setCellStyle(my_style2);

			Cell cell92 = row9.createCell(2);
			cell92.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("1005".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();
					cInventoryTotal += objVesselEquipBean.getCurrentgroupAmount();
					pInventoryTotal += objVesselEquipBean.getPreviousgroupAmount();

				}

			}
			cell91.setCellValue(cInventoryTotal);
			cell92.setCellValue(pInventoryTotal);

			//

			// Row for Accounts Receivables and Prepayments
			Row row10 = excelSheet.createRow((short) counter++);
			row10.setHeight((short) 350);

			Cell cell100 = row10.createCell(0);
			cell100.setCellStyle(my_style3);
			cell100.setCellValue("Accounts Receivables and Prepayments - ( E )");

			Cell cell101 = row10.createCell(1);
			cell101.setCellStyle(my_style2);

			Cell cell102 = row10.createCell(2);
			cell102.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("1004".equals(hmRow.getKey()) || "1006".equals(hmRow.getKey()) || "1007".equals(hmRow.getKey()) || "1008".equals(hmRow.getKey())
						|| "1009".equals(hmRow.getKey()) || "1010".equals(hmRow.getKey()) || "1012".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();
					cAccReceivableTotal += objVesselEquipBean.getCurrentgroupAmount();
					pAccReceivableTotal += objVesselEquipBean.getPreviousgroupAmount();

				}

			}
			cell101.setCellValue(cAccReceivableTotal);
			cell102.setCellValue(pAccReceivableTotal);

			// Row for Bank Balances and Cash - ( F )
			Row row11 = excelSheet.createRow((short) counter++);
			row11.setHeight((short) 350);

			Cell cell110 = row11.createCell(0);
			cell110.setCellStyle(my_style3);
			cell110.setCellValue("Bank Balances and Cash - ( F )");

			Cell cell111 = row11.createCell(1);
			cell111.setCellStyle(my_style2);

			Cell cell112 = row11.createCell(2);
			cell112.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("1002".equals(hmRow.getKey()) || "1003".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();
					cCashbankTotal += objVesselEquipBean.getCurrentgroupAmount();
					pCashbankTotal += objVesselEquipBean.getPreviousgroupAmount();

				}

			}
			cell111.setCellValue(cCashbankTotal);
			cell112.setCellValue(pCashbankTotal);

			// total for current asset

			// Total row for non - current asset

			Row row12 = excelSheet.createRow((short) counter++);
			row12.setHeight((short) 350);
			Cell cell120 = row12.createCell(0);
			cell120.setCellStyle(my_style);
			cell120.setCellValue("TOTAL G= D+E+F");

			Cell cell121 = row12.createCell(1);
			cell121.setCellStyle(my_style);
			cell121.setCellValue(cInventoryTotal + cAccReceivableTotal + cCashbankTotal);

			Cell cell122 = row12.createCell(2);
			cell122.setCellStyle(my_style);
			cell122.setCellValue(pInventoryTotal + pAccReceivableTotal + pCashbankTotal);

			// Empty row
			Row row13 = excelSheet.createRow((short) counter++);
			row13.setHeight((short) 350);

			Row row14 = excelSheet.createRow((short) counter++);
			row14.setHeight((short) 350);
			Cell cell140 = row14.createCell(0);
			cell140.setCellStyle(my_style);
			cell140.setCellValue("TOTAL ASSET (C+G)");

			Cell cell141 = row14.createCell(1);
			cell141.setCellStyle(my_style);
			cell141.setCellValue(cInventoryTotal + cAccReceivableTotal + cCashbankTotal + cVesselEquipmentTotal + cInvestmentTotal);

			Cell cell142 = row14.createCell(2);
			cell142.setCellStyle(my_style);
			cell142.setCellValue(pInventoryTotal + pAccReceivableTotal + pCashbankTotal + pVesselEquipmentTotal + pInvestmentTotal);

			// Empty row
			Row row15 = excelSheet.createRow((short) counter++);
			row15.setHeight((short) 350);

			// EQUITY AND LIABLITY

			Row row16 = excelSheet.createRow((short) counter++);
			row16.setHeight((short) 350);
			Cell cell160 = row16.createCell(0);
			cell160.setCellStyle(my_style);
			cell160.setCellValue("EQUITY AND LIABLITY");

			Cell cell161 = row16.createCell(1);
			cell161.setCellStyle(my_style);

			Cell cell162 = row16.createCell(2);
			cell162.setCellStyle(my_style);

			Row row17 = excelSheet.createRow((short) counter++);
			row17.setHeight((short) 350);
			Cell cell170 = row17.createCell(0);
			cell170.setCellStyle(my_style);
			cell170.setCellValue("Equity");

			Cell cell171 = row17.createCell(1);
			cell171.setCellStyle(my_style);

			Cell cell172 = row17.createCell(2);
			cell172.setCellStyle(my_style);

			// Equity and Liablity side
			// Row for Share Capital - ( A )
			double cShareCapital = 0.0, cStatReserve = 0.0, cRetainedEarning = 0.0, cPartnerAccount = 0.0, cShareholderAccount = 0.0;
			double pShareCapital = 0.0, pStatReserve = 0.0, pRetainedEarning = 0.0, pPartnerAccount = 0.0, pShareholderAccount = 0.0;
			Row row18 = excelSheet.createRow((short) counter++);
			row18.setHeight((short) 350);

			Cell cell180 = row18.createCell(0);
			cell180.setCellStyle(my_style3);
			cell180.setCellValue("Share Capital - ( A )");

			Cell cell181 = row18.createCell(1);
			cell181.setCellStyle(my_style2);

			Cell cell182 = row18.createCell(2);
			cell182.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("3000".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						if ("30000001".equals(objAhlist.getAccountHeadCode())) {

							cShareCapital += objAhlist.getCurrentAmount();
							pShareCapital += objAhlist.getPreviousAmount();
						}
					}

				}

			}
			cell181.setCellValue(-cShareCapital);
			cell182.setCellValue(-pShareCapital);
			// Statutory Reserve - ( B ) side

			Row row19 = excelSheet.createRow((short) counter++);
			row19.setHeight((short) 350);

			Cell cell190 = row19.createCell(0);
			cell190.setCellStyle(my_style3);
			cell190.setCellValue("Statutory Reserve - ( B )");

			Cell cell191 = row19.createCell(1);
			cell191.setCellStyle(my_style2);

			Cell cell192 = row19.createCell(2);
			cell192.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("3000".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						if ("30000003".equals(objAhlist.getAccountHeadCode())) {
							cStatReserve += objAhlist.getCurrentAmount();
							pStatReserve += objAhlist.getPreviousAmount();
						}
					}

				}

			}
			cell191.setCellValue(-cStatReserve);
			cell192.setCellValue(-pStatReserve);

			// Retained Earnings - ( C ) side

			Row row20 = excelSheet.createRow((short) counter++);
			row20.setHeight((short) 350);

			Cell cell200 = row20.createCell(0);
			cell200.setCellStyle(my_style3);
			cell200.setCellValue("Retained Earnings - ( C )");

			Cell cell201 = row20.createCell(1);
			cell201.setCellStyle(my_style2);

			Cell cell202 = row20.createCell(2);
			cell202.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("3000".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						if ("30000003".equals(objAhlist.getAccountHeadCode()) || "30000004".equals(objAhlist.getAccountHeadCode())) {

							cRetainedEarning += objAhlist.getCurrentAmount();
							pRetainedEarning += objAhlist.getPreviousAmount();
						}
					}

				}

			}
			cell201.setCellValue(-cRetainedEarning);
			cell202.setCellValue(-pRetainedEarning);

			// Partners Account - ( D ) side

			Row row21 = excelSheet.createRow((short) counter++);
			row21.setHeight((short) 350);

			Cell cell210 = row21.createCell(0);
			cell210.setCellStyle(my_style3);
			cell210.setCellValue("Partners Account - ( D )");

			Cell cell211 = row21.createCell(1);
			cell211.setCellStyle(my_style2);
			Cell cell212 = row21.createCell(2);
			cell212.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("3001".equals(hmRow.getKey()) || "3000".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						if ("30010001".equals(objAhlist.getAccountHeadCode()) || "30010002".equals(objAhlist.getAccountHeadCode())
								|| "30000003".equals(objAhlist.getAccountHeadCode())) {

							cPartnerAccount += objAhlist.getCurrentAmount();
							pPartnerAccount += objAhlist.getPreviousAmount();
						}
					}

				}

			}
			cell211.setCellValue(-cPartnerAccount);
			cell211.setCellValue(-pPartnerAccount);
			// Partners Account - ( D ) side

			Row row22 = excelSheet.createRow((short) counter++);
			row22.setHeight((short) 350);

			Cell cell220 = row22.createCell(0);
			cell220.setCellStyle(my_style3);
			cell220.setCellValue("Shareholders Account - ( E )");

			Cell cell221 = row22.createCell(1);
			cell221.setCellStyle(my_style2);

			Cell cell222 = row22.createCell(2);
			cell222.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("3001".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						if ("30010004".equals(objAhlist.getAccountHeadCode())) {

							cShareholderAccount += objAhlist.getCurrentAmount();
							pShareholderAccount += objAhlist.getPreviousAmount();
						}
					}

				}

			}

			cell221.setCellValue(-cShareholderAccount);
			cell222.setCellValue(-pShareholderAccount);
			// Empty row
			Row row23 = excelSheet.createRow((short) counter++);
			row23.setHeight((short) 350);

			Row row24 = excelSheet.createRow((short) counter++);
			row24.setHeight((short) 350);
			Cell cell240 = row24.createCell(0);
			cell240.setCellStyle(my_style);
			cell240.setCellValue("TOTAL EQUITY F = (A+B+C+D+E)");

			Cell cell241 = row24.createCell(1);
			cell241.setCellStyle(my_style);
			cell241.setCellValue(-cShareCapital - cStatReserve - cRetainedEarning - cPartnerAccount - cShareholderAccount);

			Cell cell242 = row24.createCell(2);
			cell242.setCellStyle(my_style);
			cell242.setCellValue(-pShareCapital - pStatReserve - pRetainedEarning - pPartnerAccount - pShareholderAccount);

			// Empty row
			Row row25 = excelSheet.createRow((short) counter++);
			row25.setHeight((short) 350);

			Row row26 = excelSheet.createRow((short) counter++);
			row26.setHeight((short) 350);
			Cell cell260 = row26.createCell(0);
			cell260.setCellStyle(my_style);
			cell260.setCellValue("Non-Current Liablities");

			Cell cell261 = row26.createCell(1);
			cell261.setCellStyle(my_style);

			Cell cell262 = row26.createCell(2);
			cell262.setCellStyle(my_style);

			// Loan Facility From Bank - ( G) side
			double cLoanFacility = 0.0, cEmployeeBenefit = 0.0;
			double pLoanFacility = 0.0, pEmployeeBenefit = 0.0;
			Row row27 = excelSheet.createRow((short) counter++);
			row27.setHeight((short) 350);

			Cell cell270 = row27.createCell(0);
			cell270.setCellStyle(my_style3);
			cell270.setCellValue("Loan Facility From Bank - ( G)");

			Cell cell271 = row27.createCell(1);
			cell271.setCellStyle(my_style2);

			Cell cell272 = row27.createCell(2);
			cell272.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("2000".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						if ("20000001".equals(objAhlist.getAccountHeadCode())) {

							cLoanFacility += objAhlist.getCurrentAmount();
							pLoanFacility += objAhlist.getPreviousAmount();
						}
					}

				}

			}

			cell271.setCellValue(-cLoanFacility);
			cell272.setCellValue(-pLoanFacility);

			Row row28 = excelSheet.createRow((short) counter++);
			row28.setHeight((short) 350);

			Cell cell280 = row28.createCell(0);
			cell280.setCellStyle(my_style3);
			cell280.setCellValue("Employees End of Service Benefit - ( H )");

			Cell cell281 = row28.createCell(1);
			cell281.setCellStyle(my_style2);

			Cell cell282 = row28.createCell(2);
			cell282.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("2006".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						if ("20060001".equals(objAhlist.getAccountHeadCode())) {

							cEmployeeBenefit += objAhlist.getCurrentAmount();
							pEmployeeBenefit += objAhlist.getPreviousAmount();
						}
					}

				}

			}

			cell281.setCellValue(-cEmployeeBenefit);
			cell282.setCellValue(-pEmployeeBenefit);

			Row row29 = excelSheet.createRow((short) counter++);
			row29.setHeight((short) 350);
			Cell cell290 = row29.createCell(0);
			cell290.setCellStyle(my_style);
			cell290.setCellValue("NON CURRENT LIABLITIES I = (G + H)");

			Cell cell291 = row29.createCell(1);
			cell291.setCellStyle(my_style);
			cell291.setCellValue(-cLoanFacility - cEmployeeBenefit);

			Cell cell292 = row29.createCell(2);
			cell292.setCellStyle(my_style);
			cell292.setCellValue(-pLoanFacility - pEmployeeBenefit);

			// Empty row
			Row row30 = excelSheet.createRow((short) counter++);
			row30.setHeight((short) 350);

			Row row31 = excelSheet.createRow((short) counter++);
			row31.setHeight((short) 350);
			Cell cell310 = row31.createCell(0);
			cell310.setCellStyle(my_style);
			cell310.setCellValue("Current Liablities");

			Cell cell311 = row31.createCell(1);
			cell311.setCellStyle(my_style);

			Cell cell312 = row31.createCell(2);
			cell312.setCellStyle(my_style);

			// Loan Facility From Bank - ( G) side
			double cAccountPayable = 0.0;
			double pAccountPayable = 0.0;
			Row row32 = excelSheet.createRow((short) counter++);
			row32.setHeight((short) 350);

			Cell cell320 = row32.createCell(0);
			cell320.setCellStyle(my_style3);
			cell320.setCellValue("Accounts Payable and Accruals - J");

			Cell cell321 = row32.createCell(1);
			cell321.setCellStyle(my_style2);

			Cell cell322 = row32.createCell(2);
			cell322.setCellStyle(my_style2);
			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("2001".equals(hmRow.getKey()) || "2002".equals(hmRow.getKey()) || "2003".equals(hmRow.getKey()) || "2004".equals(hmRow.getKey())
						|| "2005".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {

						cAccountPayable += objAhlist.getCurrentAmount();
						pAccountPayable += objAhlist.getPreviousAmount();
					}

				}

				if ("2006".equals(hmRow.getKey()) || "2007".equals(hmRow.getKey()) || "2008".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						if ("20060002".equals(objAhlist.getAccountHeadCode()) || "20060003".equals(objAhlist.getAccountHeadCode())
								|| "20060004".equals(objAhlist.getAccountHeadCode()) || "20060005".equals(objAhlist.getAccountHeadCode())
								|| "20060006".equals(objAhlist.getAccountHeadCode()) || "20070001".equals(objAhlist.getAccountHeadCode())
								|| objAhlist.getAccountHeadCode().startsWith("2008"))  {

							cAccountPayable += objAhlist.getCurrentAmount();
							pAccountPayable += objAhlist.getPreviousAmount();
						}
					}

				}
			}

			cell321.setCellValue(-cAccountPayable);

			cell322.setCellValue(-pAccountPayable);

			Row row33 = excelSheet.createRow((short) counter++);
			row33.setHeight((short) 350);
			Cell cell330 = row33.createCell(0);
			cell330.setCellStyle(my_style);
			cell330.setCellValue("Total K = J ");

			Cell cell331 = row33.createCell(1);
			cell331.setCellStyle(my_style);
			cell331.setCellValue(-cAccountPayable);

			Cell cell332 = row33.createCell(2);
			cell332.setCellStyle(my_style);
			cell332.setCellValue(-pAccountPayable);

			// Empty row
			Row row34 = excelSheet.createRow((short) counter++);
			row34.setHeight((short) 350);

			Row row35 = excelSheet.createRow((short) counter++);
			row35.setHeight((short) 350);
			Cell cell350 = row35.createCell(0);
			cell350.setCellStyle(my_style);
			cell350.setCellValue("Total Liablity L = (I + K) ");

			Cell cell351 = row35.createCell(1);
			cell351.setCellStyle(my_style);
			cell351.setCellValue(-cLoanFacility - cEmployeeBenefit - cAccountPayable);

			Cell cell352 = row35.createCell(2);
			cell352.setCellStyle(my_style);
			cell352.setCellValue(-pLoanFacility - pEmployeeBenefit - pAccountPayable);

			// Empty row
			Row row36 = excelSheet.createRow((short) counter++);
			row36.setHeight((short) 350);

			Row row37 = excelSheet.createRow((short) counter++);
			row37.setHeight((short) 350);
			Cell cell370 = row37.createCell(0);
			cell370.setCellStyle(my_style);
			cell370.setCellValue("TOTAL EQUITY AND LIABILITIES : ( F + L ) ");

			Cell cell371 = row37.createCell(1);
			cell371.setCellStyle(my_style);
			cell371.setCellValue(-cLoanFacility - cEmployeeBenefit - cAccountPayable - cShareCapital - cStatReserve - cRetainedEarning - cPartnerAccount - cShareholderAccount);
			Cell cell372 = row37.createCell(2);
			cell372.setCellStyle(my_style);
			cell372.setCellValue(-pLoanFacility - pEmployeeBenefit - pAccountPayable - pShareCapital - pStatReserve - pRetainedEarning - pPartnerAccount - pShareholderAccount);

			for (int i = 0; i < 3; i++) {
				excelSheet.autoSizeColumn(i);
			}
			excelSheet.setColumnWidth(0, 1000*25);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;

	}

	public boolean exportBSScheduleExcel(HSSFWorkbook workbook, HSSFSheet excelSheet, FinanceStmtBean objFinanceStmtBean, Map<String, FinanceStmtBean> hmBalanceSheetMap) {
		try {
			// Blank workbook
			HSSFCellStyle my_style = workbook.createCellStyle();
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			HSSFCellStyle my_style3 = workbook.createCellStyle();
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			HSSFCellStyle my_style5 = workbook.createCellStyle();

			createStyle(workbook, my_style, my_style1, my_style2, my_style3, my_style4, my_style5);
			int counter = 13;
			// Create a blank sheet

			// set main header
			setExcelMainHeader(workbook, objFinanceStmtBean.getFromDate(), excelSheet, my_style, "Balance Sheet");

			// set header
			// setExcelHeader(excelSheet, my_style1);

			// set Data
			String[] fromdate=objFinanceStmtBean.getFromDate().split("/");
			String[] todate=objFinanceStmtBean.getToDate().split("/");
			
			String previousFromdate=fromdate[0]+"/"+fromdate[1]+"/"+String.valueOf(Integer.parseInt(objFinanceStmtBean.getFinanceyear())-1);
			String previoustodate=todate[0]+"/"+todate[1]+"/"+String.valueOf(Integer.parseInt(objFinanceStmtBean.getFinanceyear())-1);
			
			Iterator<Entry<String, FinanceStmtBean>> it = hmBalanceSheetMap.entrySet().iterator();

			// Row 2
			Row row2 = excelSheet.createRow((short) counter++);
			row2.setHeight((short) 350);
			Cell cell20 = row2.createCell(0);
			cell20.setCellStyle(my_style);
			cell20.setCellValue("ASSET");

			Cell cell21 = row2.createCell(1);
			cell21.setCellStyle(my_style);
			cell21.setCellValue(objFinanceStmtBean.getToDate());

			Cell cell22 = row2.createCell(2);
			cell22.setCellStyle(my_style);
			cell22.setCellValue(previoustodate);

			// Row 3
			Row row3 = excelSheet.createRow((short) counter++);
			row3.setHeight((short) 350);
			Cell cell30 = row3.createCell(0);
			cell30.setCellStyle(my_style);
			cell30.setCellValue("Non-Current Assets");
			Cell cell31 = row3.createCell(1);
			cell31.setCellStyle(my_style);
			cell31 = row3.createCell(2);
			cell31.setCellStyle(my_style);

			// Row 4
			Row row4 = excelSheet.createRow((short) counter++);
			row4.setHeight((short) 350);
			Cell cell40 = row4.createCell(0);
			cell40.setCellStyle(my_style3);
			cell40.setCellValue("Vessels and Equipment - ( A )");

			Cell cell41 = row4.createCell(1);
			cell41.setCellStyle(my_style2);

			Cell cell42 = row4.createCell(2);
			cell42.setCellStyle(my_style2);

			// Row for Vessels and Equipment

			double cVesselEquipmentTotal = 0.0, cInvestmentTotal = 0.0, cInventoryTotal = 0.0, cAccReceivableTotal = 0.0, cCashbankTotal = 0.0;
			double pVesselEquipmentTotal = 0.0, pInvestmentTotal = 0.0, pInventoryTotal = 0.0, pAccReceivableTotal = 0.0, pCashbankTotal = 0.0;
			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("1000".equals(hmRow.getKey()) || "1001".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();
					cVesselEquipmentTotal += objVesselEquipBean.getCurrentgroupAmount();
					pVesselEquipmentTotal += objVesselEquipBean.getPreviousgroupAmount();
					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						Row rowAH = excelSheet.createRow((short) counter++);
						rowAH.setHeight((short) 350);
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						Cell cellAH0 = rowAH.createCell(0);
						cellAH0.setCellStyle(my_style4);
						cellAH0.setCellValue(sAcctCodeName);

						Cell cellAH1 = rowAH.createCell(1);
						cellAH1.setCellStyle(my_style5);
						cellAH1.setCellValue(objAhlist.getCurrentAmount());

						Cell cellAH2 = rowAH.createCell(2);
						cellAH2.setCellStyle(my_style5);
						cellAH2.setCellValue(objAhlist.getPreviousAmount());
					}

				}

			}
			cell41.setCellValue(cVesselEquipmentTotal);
			cell42.setCellValue(pVesselEquipmentTotal);
			// Row for investments
			Row row5 = excelSheet.createRow((short) counter++);
			row5.setHeight((short) 350);

			Cell cell50 = row5.createCell(0);
			cell50.setCellStyle(my_style3);
			cell50.setCellValue("Investment - ( B )");

			Cell cell51 = row5.createCell(1);
			cell51.setCellStyle(my_style2);

			Cell cell52 = row5.createCell(2);
			cell52.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("1011".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();
					cInvestmentTotal += objVesselEquipBean.getCurrentgroupAmount();
					pInvestmentTotal += objVesselEquipBean.getPreviousgroupAmount();
					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						Row rowAH = excelSheet.createRow((short) counter++);
						rowAH.setHeight((short) 350);
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						Cell cellAH0 = rowAH.createCell(0);
						cellAH0.setCellStyle(my_style4);
						cellAH0.setCellValue(sAcctCodeName);

						Cell cellAH1 = rowAH.createCell(1);
						cellAH1.setCellStyle(my_style5);
						cellAH1.setCellValue(objAhlist.getCurrentAmount());

						Cell cellAH2 = rowAH.createCell(2);
						cellAH2.setCellStyle(my_style5);
						cellAH2.setCellValue(objAhlist.getPreviousAmount());
					}

				}

			}
			cell51.setCellValue(cInvestmentTotal);
			cell52.setCellValue(pInvestmentTotal);

			// Total row for non - current asset

			Row row6 = excelSheet.createRow((short) counter++);
			row6.setHeight((short) 350);
			Cell cell60 = row6.createCell(0);
			cell60.setCellStyle(my_style);
			cell60.setCellValue("TOTAL C= A+B");

			Cell cell61 = row6.createCell(1);
			cell61.setCellStyle(my_style);
			cell61.setCellValue(cInvestmentTotal + cVesselEquipmentTotal);

			Cell cell62 = row6.createCell(2);
			cell62.setCellStyle(my_style);
			cell62.setCellValue(pInvestmentTotal + pVesselEquipmentTotal);

			// Empty row
			Row row7 = excelSheet.createRow((short) counter++);
			row7.setHeight((short) 350);

			// Current asset row heading
			Row row8 = excelSheet.createRow((short) counter++);
			row8.setHeight((short) 350);
			Cell cell80 = row8.createCell(0);
			cell80.setCellStyle(my_style);
			cell80.setCellValue("Current Assets");
			Cell cell81 = row8.createCell(1);
			cell81.setCellStyle(my_style);

			// Row for Inventory
			Row row9 = excelSheet.createRow((short) counter++);
			row9.setHeight((short) 350);

			Cell cell90 = row9.createCell(0);
			cell90.setCellStyle(my_style3);
			cell90.setCellValue("Inventories - ( D )");

			Cell cell91 = row9.createCell(1);
			cell91.setCellStyle(my_style2);

			Cell cell92 = row9.createCell(2);
			cell92.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("1005".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();
					cInventoryTotal += objVesselEquipBean.getCurrentgroupAmount();
					pInventoryTotal += objVesselEquipBean.getPreviousgroupAmount();
					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						Row rowAH = excelSheet.createRow((short) counter++);
						rowAH.setHeight((short) 350);
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						Cell cellAH0 = rowAH.createCell(0);
						cellAH0.setCellStyle(my_style4);
						cellAH0.setCellValue(sAcctCodeName);

						Cell cellAH1 = rowAH.createCell(1);
						cellAH1.setCellStyle(my_style5);
						cellAH1.setCellValue(objAhlist.getCurrentAmount());

						Cell cellAH2 = rowAH.createCell(2);
						cellAH2.setCellStyle(my_style5);
						cellAH2.setCellValue(objAhlist.getPreviousAmount());
					}

				}

			}
			cell91.setCellValue(cInventoryTotal);
			cell92.setCellValue(pInventoryTotal);

			//

			// Row for Accounts Receivables and Prepayments
			Row row10 = excelSheet.createRow((short) counter++);
			row10.setHeight((short) 350);

			Cell cell100 = row10.createCell(0);
			cell100.setCellStyle(my_style3);
			cell100.setCellValue("Accounts Receivables and Prepayments - ( E )");

			Cell cell101 = row10.createCell(1);
			cell101.setCellStyle(my_style2);

			Cell cell102 = row10.createCell(2);
			cell102.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("1004".equals(hmRow.getKey()) || "1006".equals(hmRow.getKey()) || "1007".equals(hmRow.getKey()) || "1008".equals(hmRow.getKey())
						|| "1009".equals(hmRow.getKey()) || "1010".equals(hmRow.getKey()) || "1012".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();
					cAccReceivableTotal += objVesselEquipBean.getCurrentgroupAmount();
					pAccReceivableTotal += objVesselEquipBean.getPreviousgroupAmount();
					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						Row rowAH = excelSheet.createRow((short) counter++);
						rowAH.setHeight((short) 350);
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						Cell cellAH0 = rowAH.createCell(0);
						cellAH0.setCellStyle(my_style4);
						cellAH0.setCellValue(sAcctCodeName);

						Cell cellAH1 = rowAH.createCell(1);
						cellAH1.setCellStyle(my_style5);
						cellAH1.setCellValue(objAhlist.getPreviousAmount());

						Cell cellAH2 = rowAH.createCell(2);
						cellAH2.setCellStyle(my_style5);
						cellAH2.setCellValue(objAhlist.getCurrentAmount());
					}

				}

			}
			cell101.setCellValue(cAccReceivableTotal);
			cell102.setCellValue(pAccReceivableTotal);

			// Row for Bank Balances and Cash - ( F )
			Row row11 = excelSheet.createRow((short) counter++);
			row11.setHeight((short) 350);

			Cell cell110 = row11.createCell(0);
			cell110.setCellStyle(my_style3);
			cell110.setCellValue("Bank Balances and Cash - ( F )");

			Cell cell111 = row11.createCell(1);
			cell111.setCellStyle(my_style2);

			Cell cell112 = row11.createCell(2);
			cell112.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("1002".equals(hmRow.getKey()) || "1003".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();
					cCashbankTotal += objVesselEquipBean.getCurrentgroupAmount();
					pCashbankTotal += objVesselEquipBean.getPreviousgroupAmount();
					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						Row rowAH = excelSheet.createRow((short) counter++);
						rowAH.setHeight((short) 350);
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						Cell cellAH0 = rowAH.createCell(0);
						cellAH0.setCellStyle(my_style4);
						cellAH0.setCellValue(sAcctCodeName);

						Cell cellAH1 = rowAH.createCell(1);
						cellAH1.setCellStyle(my_style5);
						cellAH1.setCellValue(objAhlist.getCurrentAmount());

						Cell cellAH2 = rowAH.createCell(2);
						cellAH2.setCellStyle(my_style5);
						cellAH2.setCellValue(objAhlist.getPreviousAmount());
					}

				}

			}
			cell111.setCellValue(cCashbankTotal);
			cell112.setCellValue(pCashbankTotal);

			// total for current asset

			// Total row for non - current asset

			Row row12 = excelSheet.createRow((short) counter++);
			row12.setHeight((short) 350);
			Cell cell120 = row12.createCell(0);
			cell120.setCellStyle(my_style);
			cell120.setCellValue("TOTAL G= D+E+F");

			Cell cell121 = row12.createCell(1);
			cell121.setCellStyle(my_style);
			cell121.setCellValue(cInventoryTotal + cAccReceivableTotal + cCashbankTotal);

			Cell cell122 = row12.createCell(2);
			cell122.setCellStyle(my_style);
			cell122.setCellValue(pInventoryTotal + pAccReceivableTotal + pCashbankTotal);

			// Empty row
			Row row13 = excelSheet.createRow((short) counter++);
			row13.setHeight((short) 350);

			Row row14 = excelSheet.createRow((short) counter++);
			row14.setHeight((short) 350);
			Cell cell140 = row14.createCell(0);
			cell140.setCellStyle(my_style);
			cell140.setCellValue("TOTAL ASSET (C+G)");

			Cell cell141 = row14.createCell(1);
			cell141.setCellStyle(my_style);
			cell141.setCellValue(cInventoryTotal + cAccReceivableTotal + cCashbankTotal + cVesselEquipmentTotal + cInvestmentTotal);

			Cell cell142 = row14.createCell(2);
			cell142.setCellStyle(my_style);
			cell142.setCellValue(pInventoryTotal + pAccReceivableTotal + pCashbankTotal + pVesselEquipmentTotal + pInvestmentTotal);

			// Empty row
			Row row15 = excelSheet.createRow((short) counter++);
			row15.setHeight((short) 350);

			// EQUITY AND LIABLITY

			Row row16 = excelSheet.createRow((short) counter++);
			row16.setHeight((short) 350);
			Cell cell160 = row16.createCell(0);
			cell160.setCellStyle(my_style);
			cell160.setCellValue("EQUITY AND LIABLITY");

			Cell cell161 = row16.createCell(1);
			cell161.setCellStyle(my_style);

			Cell cell162 = row16.createCell(2);
			cell162.setCellStyle(my_style);

			Row row17 = excelSheet.createRow((short) counter++);
			row17.setHeight((short) 350);
			Cell cell170 = row17.createCell(0);
			cell170.setCellStyle(my_style);
			cell170.setCellValue("Equity");

			Cell cell171 = row17.createCell(1);
			cell171.setCellStyle(my_style);

			Cell cell172 = row17.createCell(2);
			cell172.setCellStyle(my_style);

			// Equity and Liablity side
			// Row for Share Capital - ( A )
			double cShareCapital = 0.0, cStatReserve = 0.0, cRetainedEarning = 0.0, cPartnerAccount = 0.0, cShareholderAccount = 0.0;
			double pShareCapital = 0.0, pStatReserve = 0.0, pRetainedEarning = 0.0, pPartnerAccount = 0.0, pShareholderAccount = 0.0;
			Row row18 = excelSheet.createRow((short) counter++);
			row18.setHeight((short) 350);

			Cell cell180 = row18.createCell(0);
			cell180.setCellStyle(my_style3);
			cell180.setCellValue("Share Capital - ( A )");

			Cell cell181 = row18.createCell(1);
			cell181.setCellStyle(my_style2);

			Cell cell182 = row18.createCell(2);
			cell182.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("3000".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						if ("30000001".equals(objAhlist.getAccountHeadCode())) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(-objAhlist.getCurrentAmount());
							Cell cellAH2 = rowAH.createCell(2);
							cellAH2.setCellStyle(my_style5);
							cellAH2.setCellValue(-objAhlist.getPreviousAmount());
							cShareCapital += objAhlist.getCurrentAmount();
							pShareCapital += objAhlist.getPreviousAmount();
						}
					}

				}

			}
			cell181.setCellValue(-cShareCapital);
			cell182.setCellValue(-pShareCapital);
			// Statutory Reserve - ( B ) side

			Row row19 = excelSheet.createRow((short) counter++);
			row19.setHeight((short) 350);

			Cell cell190 = row19.createCell(0);
			cell190.setCellStyle(my_style3);
			cell190.setCellValue("Statutory Reserve - ( B )");

			Cell cell191 = row19.createCell(1);
			cell191.setCellStyle(my_style2);

			Cell cell192 = row19.createCell(2);
			cell192.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("3000".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						if ("30000003".equals(objAhlist.getAccountHeadCode())) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(-objAhlist.getCurrentAmount());

							Cell cellAH2 = rowAH.createCell(2);
							cellAH2.setCellStyle(my_style5);
							cellAH2.setCellValue(-objAhlist.getPreviousAmount());
							cStatReserve += objAhlist.getCurrentAmount();
							pStatReserve += objAhlist.getPreviousAmount();
						}
					}

				}

			}
			cell191.setCellValue(-cStatReserve);
			cell192.setCellValue(-pStatReserve);

			// Retained Earnings - ( C ) side

			Row row20 = excelSheet.createRow((short) counter++);
			row20.setHeight((short) 350);

			Cell cell200 = row20.createCell(0);
			cell200.setCellStyle(my_style3);
			cell200.setCellValue("Retained Earnings - ( C )");

			Cell cell201 = row20.createCell(1);
			cell201.setCellStyle(my_style2);

			Cell cell202 = row20.createCell(2);
			cell202.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("3000".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						if ("30000003".equals(objAhlist.getAccountHeadCode()) || "30000004".equals(objAhlist.getAccountHeadCode())) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(-objAhlist.getCurrentAmount());

							Cell cellAH2 = rowAH.createCell(2);
							cellAH2.setCellStyle(my_style5);
							cellAH2.setCellValue(-objAhlist.getPreviousAmount());
							cRetainedEarning += objAhlist.getCurrentAmount();
							pRetainedEarning += objAhlist.getPreviousAmount();
						}
					}

				}

			}
			cell201.setCellValue(-cRetainedEarning);
			cell202.setCellValue(-pRetainedEarning);

			// Partners Account - ( D ) side

			Row row21 = excelSheet.createRow((short) counter++);
			row21.setHeight((short) 350);

			Cell cell210 = row21.createCell(0);
			cell210.setCellStyle(my_style3);
			cell210.setCellValue("Partners Account - ( D )");

			Cell cell211 = row21.createCell(1);
			cell211.setCellStyle(my_style2);
			Cell cell212 = row21.createCell(2);
			cell212.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("3001".equals(hmRow.getKey()) || "3000".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						if ("30010001".equals(objAhlist.getAccountHeadCode()) || "30010002".equals(objAhlist.getAccountHeadCode())
								|| "30000003".equals(objAhlist.getAccountHeadCode())) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(-objAhlist.getCurrentAmount());
							Cell cellAH2 = rowAH.createCell(2);
							cellAH2.setCellStyle(my_style5);
							cellAH2.setCellValue(-objAhlist.getPreviousAmount());
							cPartnerAccount += objAhlist.getCurrentAmount();
							pPartnerAccount += objAhlist.getPreviousAmount();
						}
					}

				}

			}
			cell211.setCellValue(-cPartnerAccount);
			cell211.setCellValue(-pPartnerAccount);
			// Partners Account - ( D ) side

			Row row22 = excelSheet.createRow((short) counter++);
			row22.setHeight((short) 350);

			Cell cell220 = row22.createCell(0);
			cell220.setCellStyle(my_style3);
			cell220.setCellValue("Shareholders Account - ( E )");

			Cell cell221 = row22.createCell(1);
			cell221.setCellStyle(my_style2);

			Cell cell222 = row22.createCell(2);
			cell222.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("3001".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						if ("30010004".equals(objAhlist.getAccountHeadCode())) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(-objAhlist.getCurrentAmount());

							Cell cellAH2 = rowAH.createCell(2);
							cellAH2.setCellStyle(my_style5);
							cellAH2.setCellValue(-objAhlist.getPreviousAmount());

							cShareholderAccount += objAhlist.getCurrentAmount();
							pShareholderAccount += objAhlist.getPreviousAmount();
						}
					}

				}

			}

			cell221.setCellValue(-cShareholderAccount);
			cell222.setCellValue(-pShareholderAccount);
			// Empty row
			Row row23 = excelSheet.createRow((short) counter++);
			row23.setHeight((short) 350);

			Row row24 = excelSheet.createRow((short) counter++);
			row24.setHeight((short) 350);
			Cell cell240 = row24.createCell(0);
			cell240.setCellStyle(my_style);
			cell240.setCellValue("TOTAL EQUITY F = (A+B+C+D+E)");

			Cell cell241 = row24.createCell(1);
			cell241.setCellStyle(my_style);
			cell241.setCellValue(-cShareCapital - cStatReserve - cRetainedEarning - cPartnerAccount - cShareholderAccount);

			Cell cell242 = row24.createCell(2);
			cell242.setCellStyle(my_style);
			cell242.setCellValue(-pShareCapital - pStatReserve - pRetainedEarning - pPartnerAccount - pShareholderAccount);

			// Empty row
			Row row25 = excelSheet.createRow((short) counter++);
			row25.setHeight((short) 350);

			Row row26 = excelSheet.createRow((short) counter++);
			row26.setHeight((short) 350);
			Cell cell260 = row26.createCell(0);
			cell260.setCellStyle(my_style);
			cell260.setCellValue("Non-Current Liablities");

			Cell cell261 = row26.createCell(1);
			cell261.setCellStyle(my_style);
			Cell cell262 = row26.createCell(2);
			cell262.setCellStyle(my_style);

			// Loan Facility From Bank - ( G) side
			double cLoanFacility = 0.0, cEmployeeBenefit = 0.0;
			double pLoanFacility = 0.0, pEmployeeBenefit = 0.0;
			Row row27 = excelSheet.createRow((short) counter++);
			row27.setHeight((short) 350);

			Cell cell270 = row27.createCell(0);
			cell270.setCellStyle(my_style3);
			cell270.setCellValue("Loan Facility From Bank - ( G)");

			Cell cell271 = row27.createCell(1);
			cell271.setCellStyle(my_style2);

			Cell cell272 = row27.createCell(2);
			cell272.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("2000".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						if ("20000001".equals(objAhlist.getAccountHeadCode())) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(-objAhlist.getCurrentAmount());

							Cell cellAH2 = rowAH.createCell(2);
							cellAH2.setCellStyle(my_style5);
							cellAH2.setCellValue(-objAhlist.getPreviousAmount());
							cLoanFacility += objAhlist.getCurrentAmount();
							pLoanFacility += objAhlist.getPreviousAmount();
						}
					}

				}

			}

			cell271.setCellValue(-cLoanFacility);
			cell272.setCellValue(-pLoanFacility);

			Row row28 = excelSheet.createRow((short) counter++);
			row28.setHeight((short) 350);

			Cell cell280 = row28.createCell(0);
			cell280.setCellStyle(my_style3);
			cell280.setCellValue("Employees End of Service Benefit - ( H )");

			Cell cell281 = row28.createCell(1);
			cell281.setCellStyle(my_style2);

			Cell cell282 = row28.createCell(2);
			cell282.setCellStyle(my_style2);

			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("2006".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						if ("20060001".equals(objAhlist.getAccountHeadCode())) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(-objAhlist.getCurrentAmount());
							Cell cellAH2 = rowAH.createCell(1);
							cellAH2.setCellStyle(my_style5);
							cellAH2.setCellValue(-objAhlist.getPreviousAmount());
							cEmployeeBenefit += objAhlist.getCurrentAmount();
							pEmployeeBenefit += objAhlist.getPreviousAmount();
						}
					}

				}

			}

			cell281.setCellValue(-cEmployeeBenefit);
			cell282.setCellValue(-pEmployeeBenefit);

			Row row29 = excelSheet.createRow((short) counter++);
			row29.setHeight((short) 350);
			Cell cell290 = row29.createCell(0);
			cell290.setCellStyle(my_style);
			cell290.setCellValue("NON CURRENT LIABLITIES I = (G + H)");

			Cell cell291 = row29.createCell(1);
			cell291.setCellStyle(my_style);
			cell291.setCellValue(-cLoanFacility - cEmployeeBenefit);

			Cell cell292 = row29.createCell(2);
			cell292.setCellStyle(my_style);
			cell292.setCellValue(-pLoanFacility - pEmployeeBenefit);

			// Empty row
			Row row30 = excelSheet.createRow((short) counter++);
			row30.setHeight((short) 350);

			Row row31 = excelSheet.createRow((short) counter++);
			row31.setHeight((short) 350);
			Cell cell310 = row31.createCell(0);
			cell310.setCellStyle(my_style);
			cell310.setCellValue("Current Liablities");

			Cell cell311 = row31.createCell(1);
			cell311.setCellStyle(my_style);

			Cell cell312 = row31.createCell(2);
			cell312.setCellStyle(my_style);

			// Loan Facility From Bank - ( G) side
			double cAccountPayable = 0.0;
			double pAccountPayable = 0.0;
			Row row32 = excelSheet.createRow((short) counter++);
			row32.setHeight((short) 350);

			Cell cell320 = row32.createCell(0);
			cell320.setCellStyle(my_style3);
			cell320.setCellValue("Accounts Payable and Accruals - J");

			Cell cell321 = row32.createCell(1);
			cell321.setCellStyle(my_style2);

			Cell cell322 = row32.createCell(2);
			cell322.setCellStyle(my_style2);
			it = hmBalanceSheetMap.entrySet().iterator();

			while (it.hasNext()) {
				@SuppressWarnings("unchecked")
				Map.Entry<String, FinanceStmtBean> hmRow = it.next();
				 

				if ("2001".equals(hmRow.getKey()) || "2002".equals(hmRow.getKey()) || "2003".equals(hmRow.getKey()) || "2004".equals(hmRow.getKey())
						|| "2005".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						Row rowAH = excelSheet.createRow((short) counter++);
						rowAH.setHeight((short) 350);
						String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						Cell cellAH0 = rowAH.createCell(0);
						cellAH0.setCellStyle(my_style4);
						cellAH0.setCellValue(sAcctCodeName);

						Cell cellAH1 = rowAH.createCell(1);
						cellAH1.setCellStyle(my_style5);
						cellAH1.setCellValue(-objAhlist.getCurrentAmount());

						Cell cellAH2 = rowAH.createCell(2);
						cellAH2.setCellStyle(my_style5);
						cellAH2.setCellValue(-objAhlist.getPreviousAmount());
						cAccountPayable += objAhlist.getCurrentAmount();
						pAccountPayable += objAhlist.getPreviousAmount();
					}

				}

				if ("2006".equals(hmRow.getKey()) || "2007".equals(hmRow.getKey()) || "2008".equals(hmRow.getKey())) {
					FinanceStmtBean objVesselEquipBean = hmRow.getValue();

					List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
					for (FinanceStmtBean objAhlist : lAhlist) {
						if ("20060002".equals(objAhlist.getAccountHeadCode()) || "20060003".equals(objAhlist.getAccountHeadCode())
								|| "20060004".equals(objAhlist.getAccountHeadCode()) || "20060005".equals(objAhlist.getAccountHeadCode())
								|| "20060006".equals(objAhlist.getAccountHeadCode()) || "20070001".equals(objAhlist.getAccountHeadCode())
								|| "20080001".equals(objAhlist.getAccountHeadCode())) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(-objAhlist.getCurrentAmount());

							Cell cellAH2 = rowAH.createCell(2);
							cellAH2.setCellStyle(my_style5);
							cellAH2.setCellValue(-objAhlist.getPreviousAmount());
							cAccountPayable += objAhlist.getCurrentAmount();
							pAccountPayable += objAhlist.getCurrentAmount();
						}
					}

				}
			}

			cell321.setCellValue(-cAccountPayable);

			cell322.setCellValue(-pAccountPayable);

			Row row33 = excelSheet.createRow((short) counter++);
			row33.setHeight((short) 350);
			Cell cell330 = row33.createCell(0);
			cell330.setCellStyle(my_style);
			cell330.setCellValue("Total K = J ");

			Cell cell331 = row33.createCell(1);
			cell331.setCellStyle(my_style);
			cell331.setCellValue(-cAccountPayable);

			Cell cell332 = row33.createCell(2);
			cell332.setCellStyle(my_style);
			cell332.setCellValue(-pAccountPayable);

			// Empty row
			Row row34 = excelSheet.createRow((short) counter++);
			row34.setHeight((short) 350);

			Row row35 = excelSheet.createRow((short) counter++);
			row35.setHeight((short) 350);
			Cell cell350 = row35.createCell(0);
			cell350.setCellStyle(my_style);
			cell350.setCellValue("Total Liablity L = (I + K) ");

			Cell cell351 = row35.createCell(1);
			cell351.setCellStyle(my_style);
			cell351.setCellValue(-cLoanFacility - cEmployeeBenefit - cAccountPayable);

			Cell cell352 = row35.createCell(2);
			cell352.setCellStyle(my_style);
			cell352.setCellValue(-pLoanFacility - pEmployeeBenefit - pAccountPayable);

			// Empty row
			Row row36 = excelSheet.createRow((short) counter++);
			row36.setHeight((short) 350);

			Row row37 = excelSheet.createRow((short) counter++);
			row37.setHeight((short) 350);
			Cell cell370 = row37.createCell(0);
			cell370.setCellStyle(my_style);
			cell370.setCellValue("TOTAL EQUITY AND LIABILITIES : ( F + L ) ");

			Cell cell371 = row37.createCell(1);
			cell371.setCellStyle(my_style);
			cell371.setCellValue(-cLoanFacility - cEmployeeBenefit - cAccountPayable - cShareCapital - cStatReserve - cRetainedEarning - cPartnerAccount - cShareholderAccount);
			Cell cell372 = row37.createCell(2);
			cell372.setCellStyle(my_style);
			cell372.setCellValue(-pLoanFacility - pEmployeeBenefit - pAccountPayable - pShareCapital - pStatReserve - pRetainedEarning - pPartnerAccount - pShareholderAccount);

			for (int i = 0; i < 3; i++) {
				excelSheet.autoSizeColumn(i);
			}
			excelSheet.setColumnWidth(0, 1000*25);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;

	}

	public boolean exportPLExcel(HSSFWorkbook workbook, HSSFSheet excelSheet, FinanceStmtBean objFinanceStmtBean, Map<String, FinanceStmtBean> hmProfitLossMap) {

		try {
			// Blank workbook
			HSSFCellStyle my_style = workbook.createCellStyle();
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			HSSFCellStyle my_style3 = workbook.createCellStyle();
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			HSSFCellStyle my_style5 = workbook.createCellStyle();

			createStyle(workbook, my_style, my_style1, my_style2, my_style3, my_style4, my_style5);

			// Create a blank sheet

			// set main header
			setExcelMainHeader(workbook, objFinanceStmtBean.getToDate(), excelSheet, my_style, "Profit and Loss");

			// set header
			// setExcelHeader(excelSheet, my_style1);

			// set Data
			String[] fromdate=objFinanceStmtBean.getFromDate().split("/");
			String[] todate=objFinanceStmtBean.getToDate().split("/");
			
			String previousFromdate=fromdate[0]+"/"+fromdate[1]+"/"+String.valueOf(Integer.parseInt(objFinanceStmtBean.getFinanceyear())-1);
			String previoustodate=todate[0]+"/"+todate[1]+"/"+String.valueOf(Integer.parseInt(objFinanceStmtBean.getFinanceyear())-1);
			
			int record = 3, sno = 1;
			int firstRow = 0, firstSgRow = 0, firstAhRow = 0;
			int lastRow = 0;

			int counter = 13;
			try {

				Iterator<Entry<String, FinanceStmtBean>> it = hmProfitLossMap.entrySet().iterator();

				// Row 2 Empty row
				Row row2 = excelSheet.createRow((short) counter++);
				row2.setHeight((short) 350);

				// Row 3
				Row row3 = excelSheet.createRow((short) counter++);
				row3.setHeight((short) 350);
				Cell cell30 = row3.createCell(0);
				cell30.setCellStyle(my_style);
				cell30.setCellValue("Particulars");
				Cell cell31 = row3.createCell(1);
				cell31.setCellStyle(my_style);
				cell31.setCellValue(objFinanceStmtBean.getToDate());

				Cell cell32 = row3.createCell(2);
				cell32.setCellStyle(my_style);
				cell32.setCellValue(previoustodate);

				// Row 4 Empty row
				Row row4 = excelSheet.createRow((short) counter++);
				row4.setHeight((short) 350);

				// Row for Sales (Revenue) - ( A )
				Row row5 = excelSheet.createRow((short) counter++);
				row5.setHeight((short) 350);

				Cell cell50 = row5.createCell(0);
				cell50.setCellStyle(my_style3);
				cell50.setCellValue("Sales (Revenue)");

				Cell cell51 = row5.createCell(1);
				cell51.setCellStyle(my_style2);

				it = hmProfitLossMap.entrySet().iterator();
				double dSalesRevenueTotal = 0.0, dCostOfSales = 0.0;
				double pSalesRevenueTotal = 0.0, pCostOfSales = 0.0;
				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ((hmRow.getKey()).startsWith("40")) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						dSalesRevenueTotal += objVesselEquipBean.getCurrentgroupAmount();
						pSalesRevenueTotal += objVesselEquipBean.getPreviousgroupAmount();
						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
						for (FinanceStmtBean objAhlist : lAhlist) {

							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						}

					}

				}
				cell51.setCellValue(dSalesRevenueTotal);

				cell51 = row5.createCell(2);
				cell51.setCellStyle(my_style2);
				cell51.setCellValue(pSalesRevenueTotal);

				// Row 6 Empty row
				Row row6 = excelSheet.createRow((short) counter++);
				row6.setHeight((short) 350);

				// Row for Cost of Sales - ( B )
				Row row7 = excelSheet.createRow((short) counter++);
				row7.setHeight((short) 350);

				Cell cell70 = row7.createCell(0);
				cell70.setCellStyle(my_style3);
				cell70.setCellValue("Cost of Sales ");

				Cell cell71 = row7.createCell(1);
				cell71.setCellStyle(my_style2);

				it = hmProfitLossMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ((hmRow.getKey()).startsWith("50")) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						dCostOfSales += objVesselEquipBean.getCurrentgroupAmount();
						pCostOfSales += objVesselEquipBean.getPreviousgroupAmount();
						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
						for (FinanceStmtBean objAhlist : lAhlist) {

							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						}

					}

				}
				cell71.setCellValue(dCostOfSales);

				cell71 = row7.createCell(2);
				cell71.setCellStyle(my_style2);
				cell71.setCellValue(pCostOfSales);
				// Row 8 Empty row
				Row row8 = excelSheet.createRow((short) counter++);
				row8.setHeight((short) 350);

				// Total row for non - current asset

				Row row9 = excelSheet.createRow((short) counter++);
				row9.setHeight((short) 350);
				Cell cell90 = row9.createCell(0);
				cell90.setCellStyle(my_style);
				cell90.setCellValue("Gross Profit  ");

				Cell cell91 = row9.createCell(1);
				cell91.setCellStyle(my_style);
				cell91.setCellValue(dSalesRevenueTotal + dCostOfSales);

				cell91 = row9.createCell(2);
				cell91.setCellStyle(my_style);
				cell91.setCellValue(pSalesRevenueTotal + pCostOfSales);

				// Row 10 Empty row
				Row row10 = excelSheet.createRow((short) counter++);
				row10.setHeight((short) 350);

				// Row for Other Income - D
				Row row11 = excelSheet.createRow((short) counter++);
				row11.setHeight((short) 350);

				Cell cell110 = row11.createCell(0);
				cell110.setCellStyle(my_style3);
				cell110.setCellValue("Other Income ");

				Cell cell111 = row11.createCell(1);
				cell111.setCellStyle(my_style2);

				Cell cell112 = row11.createCell(2);
				cell112.setCellStyle(my_style2);
				it = hmProfitLossMap.entrySet().iterator();
				double dOtherIncome = 0.0, dAdminExpense = 0.0, dotherExpense = 0.0, dFinanceCost = 0.0;
				double pOtherIncome = 0.0, pAdminExpense = 0.0, potherExpense = 0.0, pFinanceCost = 0.0;
				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ((hmRow.getKey()).startsWith("70")) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						dOtherIncome += objVesselEquipBean.getCurrentgroupAmount();
						pOtherIncome += objVesselEquipBean.getPreviousgroupAmount();
						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
						for (FinanceStmtBean objAhlist : lAhlist) {

							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						}

					}

				}
				cell111.setCellValue(dOtherIncome);
				cell112.setCellValue(pOtherIncome);
				// Row 12 Empty row
				Row row12 = excelSheet.createRow((short) counter++);
				row12.setHeight((short) 350);

				// Row for Administrative Expenses - E
				Row row13 = excelSheet.createRow((short) counter++);
				row13.setHeight((short) 350);

				Cell cell130 = row13.createCell(0);
				cell130.setCellStyle(my_style3);
				cell130.setCellValue("Administrative Expenses  ");

				Cell cell131 = row13.createCell(1);
				cell131.setCellStyle(my_style2);

				it = hmProfitLossMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ((hmRow.getKey()).startsWith("60")) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						dAdminExpense += objVesselEquipBean.getCurrentgroupAmount();
						pAdminExpense += objVesselEquipBean.getPreviousgroupAmount();
						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
						for (FinanceStmtBean objAhlist : lAhlist) {

							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						}

					}

				}
				cell131.setCellValue(dAdminExpense);

				cell131 = row13.createCell(2);
				cell131.setCellStyle(my_style2);
				cell131.setCellValue(pAdminExpense);
				// Empty row
				Row row14 = excelSheet.createRow((short) counter++);
				row14.setHeight((short) 350);

				Row row15 = excelSheet.createRow((short) counter++);
				row15.setHeight((short) 350);

				Cell cell150 = row15.createCell(0);
				cell150.setCellStyle(my_style3);
				cell150.setCellValue("Other Expenses  ");

				Cell cell151 = row15.createCell(1);
				cell151.setCellStyle(my_style2);

				it = hmProfitLossMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ((hmRow.getKey()).startsWith("80")) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						dotherExpense += objVesselEquipBean.getCurrentgroupAmount();
						potherExpense += objVesselEquipBean.getPreviousgroupAmount();
						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
						for (FinanceStmtBean objAhlist : lAhlist) {

							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						}
					}

				}

				cell151.setCellValue(dotherExpense);
				cell151 = row15.createCell(2);
				cell151.setCellStyle(my_style2);
				cell151.setCellValue(potherExpense);
				Row rowempty = excelSheet.createRow((short) counter++);
				rowempty.setHeight((short) 350);

				// Finance Costs - G

				Row row16 = excelSheet.createRow((short) counter++);
				row16.setHeight((short) 350);

				Cell cell160 = row16.createCell(0);
				cell160.setCellStyle(my_style3);
				cell160.setCellValue("Finance Costs  ");

				Cell cell161 = row16.createCell(1);
				cell161.setCellStyle(my_style2);

				it = hmProfitLossMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ((hmRow.getKey()).startsWith("90")) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						dFinanceCost += objVesselEquipBean.getCurrentgroupAmount();
						pFinanceCost += objVesselEquipBean.getPreviousgroupAmount();
						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
						for (FinanceStmtBean objAhlist : lAhlist) {

							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

						}

					}

				}
				cell161.setCellValue(dFinanceCost);

				cell161 = row16.createCell(2);
				cell161.setCellStyle(my_style2);
				cell161.setCellValue(pFinanceCost);
				// Empty row
				Row row17 = excelSheet.createRow((short) counter++);
				row17.setHeight((short) 350);

				Row row18 = excelSheet.createRow((short) counter++);
				row18.setHeight((short) 350);
				Cell cell180 = row18.createCell(0);
				cell180.setCellStyle(my_style);
				cell180.setCellValue("PROFIT OF THE YEAR   ");

				Cell cell181 = row18.createCell(1);
				cell181.setCellStyle(my_style);
				cell181.setCellValue(dSalesRevenueTotal + dCostOfSales + dOtherIncome + dAdminExpense + dotherExpense + dFinanceCost);

				cell181 = row18.createCell(2);
				cell181.setCellStyle(my_style);
				cell181.setCellValue(pSalesRevenueTotal + pCostOfSales + pOtherIncome + pAdminExpense + potherExpense + pFinanceCost);
				
				
				for (int i=0; i<10; i++){
					   excelSheet.autoSizeColumn(i);
					}
			} catch (Exception e) {
				e.printStackTrace();
			}

			for (int i = 0; i < 7; i++) {
				excelSheet.autoSizeColumn(i);
			}
			excelSheet.setColumnWidth(0, 1000*25);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;

	}

	public boolean exportRelatedPartyExcel(HSSFWorkbook workbook, HSSFSheet excelSheet, FinanceStmtBean objFinanceStmtBean, List<FinanceStmtBean> lFinanceStmtBean) {
		try {
			// Blank workbook
			HSSFCellStyle my_style = workbook.createCellStyle();
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			HSSFCellStyle my_style3 = workbook.createCellStyle();
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			HSSFCellStyle my_style5 = workbook.createCellStyle();

			createStyle(workbook, my_style, my_style1, my_style2, my_style3, my_style4, my_style5);

			// Create a blank sheet

			// set main header
			setExcelRelatedHeader(workbook, objFinanceStmtBean.getToDate(), excelSheet, my_style, "");

			// set header
			// setExcelHeader(excelSheet, my_style1);

			// set Data

			int record = 3, sno = 1;
			int firstRow = 0, firstSgRow = 0, firstAhRow = 0;
			int lastRow = 0;

			int counter = 13;
			try {

				Row row2 = excelSheet.createRow((short) counter++);
				row2.setHeight((short) 350);

				// Row 3
				Row row3 = excelSheet.createRow((short) counter++);
				row3.setHeight((short) 350);
				Cell cell30 = row3.createCell(0);
				cell30.setCellStyle(my_style);
				cell30.setCellValue("Description");

				Cell cell32 = row3.createCell(1);
				cell32.setCellStyle(my_style);
				cell32.setCellValue("Ctrl Acc.");

				Cell cell33 = row3.createCell(2);
				cell33.setCellStyle(my_style);
				cell33.setCellValue("A/C HEAD");

				Cell cell34 = row3.createCell(3);
				cell34.setCellStyle(my_style);
				cell34.setCellValue("Total");

				Row row4 = excelSheet.createRow((short) counter++);
				row4.setHeight((short) 350);

				if (lFinanceStmtBean != null && lFinanceStmtBean.size() > 0) {
					for (FinanceStmtBean bean : lFinanceStmtBean) {
						Row row5 = excelSheet.createRow((short) counter++);
						row5.setHeight((short) 350);

						Cell cell50 = row5.createCell(0);
						cell50.setCellStyle(my_style1);
						cell50.setCellValue(bean.getCustname());
						Cell cell51 = row5.createCell(1);
						cell51.setCellStyle(my_style2);
						cell51.setCellValue("");

						cell51 = row5.createCell(2);
						cell51.setCellStyle(my_style2);
						cell51.setCellValue("");
						Cell cell53 = row5.createCell(3);
						cell53.setCellStyle(my_style2);

						double amount = 0.0;
						for (FinanceStmtBean account : bean.getlAccountHeadLevelList()) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue("");

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style4);
							cellAH1.setCellValue(account.getSubGroupCode());

							Cell cellAH2 = rowAH.createCell(2);
							cellAH2.setCellStyle(my_style4);
							cellAH2.setCellValue(account.getAccountHeadName());

							Cell cellAH3 = rowAH.createCell(3);
							cellAH3.setCellStyle(my_style5);
							cellAH3.setCellValue(account.getAmount());
							
							Cell cellAH4 = rowAH.createCell(4);
							cellAH4.setCellStyle(my_style5);
							cellAH4.setCellValue(account.getCompanytype());
							
							

							amount = amount + account.getAmount();
						}
						cell53.setCellValue(amount);
					}
				}

				for (int i = 0; i < 7; i++) {
					excelSheet.autoSizeColumn(i);
				}
				excelSheet.setColumnWidth(0, 1000*25);
			} catch (Exception e) {
				e.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;

	}

	public boolean exportPLScheduleExcel(HSSFWorkbook workbook, HSSFSheet excelSheet, FinanceStmtBean objFinanceStmtBean, Map<String, FinanceStmtBean> hmProfitLossMap) {

		try {
			// Blank workbook
			HSSFCellStyle my_style = workbook.createCellStyle();
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			HSSFCellStyle my_style3 = workbook.createCellStyle();
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			HSSFCellStyle my_style5 = workbook.createCellStyle();

			createStyle(workbook, my_style, my_style1, my_style2, my_style3, my_style4, my_style5);

			// Create a blank sheet

			// set main header
			setExcelMainHeader(workbook, objFinanceStmtBean.getToDate(), excelSheet, my_style, "Profit and Loss");

			// set header
			// setExcelHeader(excelSheet, my_style1);

			// set Data

			int record = 3, sno = 1;
			int firstRow = 0, firstSgRow = 0, firstAhRow = 0;
			int lastRow = 0;

			int counter = 13;
			try {
				String[] fromdate=objFinanceStmtBean.getFromDate().split("/");
				String[] todate=objFinanceStmtBean.getToDate().split("/");
				
				String previousFromdate=fromdate[0]+"/"+fromdate[1]+"/"+String.valueOf(Integer.parseInt(objFinanceStmtBean.getFinanceyear())-1);
				String previoustodate=todate[0]+"/"+todate[1]+"/"+String.valueOf(Integer.parseInt(objFinanceStmtBean.getFinanceyear())-1);
				
				Iterator<Entry<String, FinanceStmtBean>> it = hmProfitLossMap.entrySet().iterator();

				// Row 2 Empty row
				Row row2 = excelSheet.createRow((short) counter++);
				row2.setHeight((short) 350);

				// Row 3
				Row row3 = excelSheet.createRow((short) counter++);
				row3.setHeight((short) 350);
				Cell cell30 = row3.createCell(0);
				cell30.setCellStyle(my_style);
				cell30.setCellValue("Particulars");
				Cell cell31 = row3.createCell(1);
				cell31.setCellStyle(my_style);
				cell31.setCellValue(objFinanceStmtBean.getToDate());

				Cell cell32 = row3.createCell(2);
				cell32.setCellStyle(my_style);
				cell32.setCellValue(previoustodate);

				// Row 4 Empty row
				Row row4 = excelSheet.createRow((short) counter++);
				row4.setHeight((short) 350);

				// Row for Sales (Revenue) - ( A )
				Row row5 = excelSheet.createRow((short) counter++);
				row5.setHeight((short) 350);

				Cell cell50 = row5.createCell(0);
				cell50.setCellStyle(my_style3);
				cell50.setCellValue("Sales (Revenue) - ( A )");

				Cell cell51 = row5.createCell(1);
				cell51.setCellStyle(my_style2);

				it = hmProfitLossMap.entrySet().iterator();
				double dSalesRevenueTotal = 0.0, dCostOfSales = 0.0;
				double pSalesRevenueTotal = 0.0, pCostOfSales = 0.0;
				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ((hmRow.getKey()).startsWith("40")) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						dSalesRevenueTotal += objVesselEquipBean.getCurrentgroupAmount();
						pSalesRevenueTotal += objVesselEquipBean.getPreviousgroupAmount();
						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
						for (FinanceStmtBean objAhlist : lAhlist) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(objAhlist.getCurrentAmount());

							Cell cellAH2 = rowAH.createCell(2);
							cellAH2.setCellStyle(my_style5);
							cellAH2.setCellValue(objAhlist.getPreviousAmount());
						}

					}

				}
				cell51.setCellValue(dSalesRevenueTotal);

				cell51 = row5.createCell(2);
				cell51.setCellStyle(my_style2);
				cell51.setCellValue(pSalesRevenueTotal);

				// Row 6 Empty row
				Row row6 = excelSheet.createRow((short) counter++);
				row6.setHeight((short) 350);

				// Row for Cost of Sales - ( B )
				Row row7 = excelSheet.createRow((short) counter++);
				row7.setHeight((short) 350);

				Cell cell70 = row7.createCell(0);
				cell70.setCellStyle(my_style3);
				cell70.setCellValue("Cost of Sales - ( B )");

				Cell cell71 = row7.createCell(1);
				cell71.setCellStyle(my_style2);

				it = hmProfitLossMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ((hmRow.getKey()).startsWith("50")) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						dCostOfSales += objVesselEquipBean.getCurrentgroupAmount();
						pCostOfSales += objVesselEquipBean.getPreviousgroupAmount();
						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
						for (FinanceStmtBean objAhlist : lAhlist) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(objAhlist.getCurrentAmount());

							Cell cellAH2 = rowAH.createCell(2);
							cellAH2.setCellStyle(my_style5);
							cellAH2.setCellValue(objAhlist.getPreviousAmount());
						}

					}

				}
				cell71.setCellValue(dCostOfSales);

				cell71 = row7.createCell(2);
				cell71.setCellStyle(my_style2);
				cell71.setCellValue(pCostOfSales);
				// Row 8 Empty row
				Row row8 = excelSheet.createRow((short) counter++);
				row8.setHeight((short) 350);

				// Total row for non - current asset

				Row row9 = excelSheet.createRow((short) counter++);
				row9.setHeight((short) 350);
				Cell cell90 = row9.createCell(0);
				cell90.setCellStyle(my_style);
				cell90.setCellValue("Gross Profit : C = ( A + B )");

				Cell cell91 = row9.createCell(1);
				cell91.setCellStyle(my_style);
				cell91.setCellValue(dSalesRevenueTotal + dCostOfSales);

				cell91 = row9.createCell(2);
				cell91.setCellStyle(my_style);
				cell91.setCellValue(pSalesRevenueTotal + pCostOfSales);

				// Row 10 Empty row
				Row row10 = excelSheet.createRow((short) counter++);
				row10.setHeight((short) 350);

				// Row for Other Income - D
				Row row11 = excelSheet.createRow((short) counter++);
				row11.setHeight((short) 350);

				Cell cell110 = row11.createCell(0);
				cell110.setCellStyle(my_style3);
				cell110.setCellValue("Other Income - D");

				Cell cell111 = row11.createCell(1);
				cell111.setCellStyle(my_style2);

				Cell cell112 = row11.createCell(2);
				cell112.setCellStyle(my_style2);
				it = hmProfitLossMap.entrySet().iterator();
				double dOtherIncome = 0.0, dAdminExpense = 0.0, dotherExpense = 0.0, dFinanceCost = 0.0;
				double pOtherIncome = 0.0, pAdminExpense = 0.0, potherExpense = 0.0, pFinanceCost = 0.0;
				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ((hmRow.getKey()).startsWith("70")) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						dOtherIncome += objVesselEquipBean.getCurrentgroupAmount();
						pOtherIncome += objVesselEquipBean.getPreviousgroupAmount();
						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
						for (FinanceStmtBean objAhlist : lAhlist) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(objAhlist.getCurrentAmount());

							cellAH1 = rowAH.createCell(2);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(objAhlist.getPreviousAmount());
						}

					}

				}
				cell111.setCellValue(dOtherIncome);
				cell112.setCellValue(pOtherIncome);
				// Row 12 Empty row
				Row row12 = excelSheet.createRow((short) counter++);
				row12.setHeight((short) 350);

				// Row for Administrative Expenses - E
				Row row13 = excelSheet.createRow((short) counter++);
				row13.setHeight((short) 350);

				Cell cell130 = row13.createCell(0);
				cell130.setCellStyle(my_style3);
				cell130.setCellValue("Administrative Expenses - E");

				Cell cell131 = row13.createCell(1);
				cell131.setCellStyle(my_style2);

				it = hmProfitLossMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ((hmRow.getKey()).startsWith("60")) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						dAdminExpense += objVesselEquipBean.getCurrentgroupAmount();
						pAdminExpense += objVesselEquipBean.getPreviousgroupAmount();
						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
						for (FinanceStmtBean objAhlist : lAhlist) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(objAhlist.getCurrentAmount());
							cellAH1 = rowAH.createCell(2);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(objAhlist.getPreviousAmount());
						}

					}

				}
				cell131.setCellValue(dAdminExpense);

				cell131 = row13.createCell(2);
				cell131.setCellStyle(my_style2);
				cell131.setCellValue(pAdminExpense);
				// Empty row
				Row row14 = excelSheet.createRow((short) counter++);
				row14.setHeight((short) 350);

				Row row15 = excelSheet.createRow((short) counter++);
				row15.setHeight((short) 350);

				Cell cell150 = row15.createCell(0);
				cell150.setCellStyle(my_style3);
				cell150.setCellValue("Other Expenses - F");

				Cell cell151 = row15.createCell(1);
				cell151.setCellStyle(my_style2);

				it = hmProfitLossMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					

					if ((hmRow.getKey()).startsWith("80")) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						dotherExpense += objVesselEquipBean.getCurrentgroupAmount();
						potherExpense += objVesselEquipBean.getPreviousgroupAmount();
						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
						for (FinanceStmtBean objAhlist : lAhlist) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(objAhlist.getCurrentAmount());

							cellAH1 = rowAH.createCell(2);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(objAhlist.getPreviousAmount());
						}
					}

				}

				cell151.setCellValue(dotherExpense);
				cell151 = row15.createCell(2);
				cell151.setCellStyle(my_style2);
				cell151.setCellValue(potherExpense);
				Row rowempty = excelSheet.createRow((short) counter++);
				rowempty.setHeight((short) 350);

				// Finance Costs - G

				Row row16 = excelSheet.createRow((short) counter++);
				row16.setHeight((short) 350);

				Cell cell160 = row16.createCell(0);
				cell160.setCellStyle(my_style3);
				cell160.setCellValue("Finance Costs - G");

				Cell cell161 = row16.createCell(1);
				cell161.setCellStyle(my_style2);

				it = hmProfitLossMap.entrySet().iterator();

				while (it.hasNext()) {
					@SuppressWarnings("unchecked")
					Map.Entry<String, FinanceStmtBean> hmRow = it.next();
					 

					if ((hmRow.getKey()).startsWith("90")) {
						FinanceStmtBean objVesselEquipBean = hmRow.getValue();
						dFinanceCost += objVesselEquipBean.getCurrentgroupAmount();
						pFinanceCost += objVesselEquipBean.getPreviousgroupAmount();
						List<FinanceStmtBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
						for (FinanceStmtBean objAhlist : lAhlist) {
							Row rowAH = excelSheet.createRow((short) counter++);
							rowAH.setHeight((short) 350);
							String sAcctCodeName = objAhlist.getAccountHeadCode() + " - " + objAhlist.getAccountHeadName();

							Cell cellAH0 = rowAH.createCell(0);
							cellAH0.setCellStyle(my_style4);
							cellAH0.setCellValue(sAcctCodeName);

							Cell cellAH1 = rowAH.createCell(1);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(objAhlist.getCurrentAmount());

							cellAH1 = rowAH.createCell(2);
							cellAH1.setCellStyle(my_style5);
							cellAH1.setCellValue(objAhlist.getPreviousAmount());
						}

					}

				}
				cell161.setCellValue(dFinanceCost);

				cell161 = row16.createCell(2);
				cell161.setCellStyle(my_style2);
				cell161.setCellValue(pFinanceCost);
				// Empty row
				Row row17 = excelSheet.createRow((short) counter++);
				row17.setHeight((short) 350);

				Row row18 = excelSheet.createRow((short) counter++);
				row18.setHeight((short) 350);
				Cell cell180 = row18.createCell(0);
				cell180.setCellStyle(my_style);
				cell180.setCellValue("PROFIT OF THE YEAR H =( C+D+E+F+G ) ");

				Cell cell181 = row18.createCell(1);
				cell181.setCellStyle(my_style);
				cell181.setCellValue(dSalesRevenueTotal + dCostOfSales + dOtherIncome + dAdminExpense + dotherExpense + dFinanceCost);

				cell181 = row18.createCell(2);
				cell181.setCellStyle(my_style);
				cell181.setCellValue(pSalesRevenueTotal + pCostOfSales + pOtherIncome + pAdminExpense + potherExpense + pFinanceCost);
			} catch (Exception e) {
				e.printStackTrace();
			}

			for (int i = 0; i < 7; i++) {
				excelSheet.autoSizeColumn(i);
			}
			excelSheet.setColumnWidth(0, 1000*25);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;

	}

	public void setExcelMainHeader(HSSFWorkbook workbook, String date, HSSFSheet excelSheet, HSSFCellStyle my_style1, String name) {
	 
		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.BLACK.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 10);
		my_style.setFont(font);
	 
		try {
			 
			//FileOutputStream fos=new FileOutputStream("C:/vijitha/BackUpexcel/ffdfsd.xls");
		 
			FileInputStream fis=new FileInputStream(ConfigurationProps.exportFilesPath +
		   File.separator + "voyage-logo.png");
			ByteArrayOutputStream img_bytes=new ByteArrayOutputStream();
			int b;
			while((b=fis.read())!=-1)
			img_bytes.write(b);
			fis.close();
			int colnew = 1; // last col
			int rownew = 5; // last row
			// This will embed the picture from (1,1) cell to (10,10) cell of excel sheet.
			HSSFClientAnchor anchor = new HSSFClientAnchor(0,0,0,0,(short)0,0,(short)colnew,rownew);
			int index=workbook.addPicture(img_bytes.toByteArray(),HSSFWorkbook.PICTURE_TYPE_JPEG);
			
			HSSFPatriarch patriarch=excelSheet.createDrawingPatriarch();
			patriarch.createPicture(anchor,index);
			anchor.setAnchorType(2);
		
			//workbook.write(fos);
			 
		///	fos.close();
			 
			} catch(IOException ioe) {
			ioe.printStackTrace();
			}
		Row row = excelSheet.createRow((short) 7);
		CellRangeAddress region = new CellRangeAddress(7, 8, 0, 2);

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("MARSALINER ");
		cell.setCellStyle(my_style);
		excelSheet.addMergedRegion(region);
		HSSFRegionUtil.setBorderTop(CellStyle.BORDER_MEDIUM, region, excelSheet, workbook);
		HSSFRegionUtil.setBorderLeft(CellStyle.BORDER_MEDIUM, region, excelSheet, workbook);
		HSSFRegionUtil.setBorderRight(CellStyle.BORDER_MEDIUM, region, excelSheet, workbook);
		HSSFRegionUtil.setBorderBottom(CellStyle.BORDER_MEDIUM, region, excelSheet, workbook);

		CellRangeAddress region1 = new CellRangeAddress(9, 10, 0, 2);
		row = excelSheet.createRow((short) 9);

		cell = row.createCell((short) 0);
		cell.setCellValue("UNAUDITED COMBINED  PROFIT AND LOSS STATEMENT AS AT " + date);
		cell.setCellStyle(my_style);
		excelSheet.addMergedRegion(region1);
		HSSFRegionUtil.setBorderTop(CellStyle.BORDER_MEDIUM, region1, excelSheet, workbook);
		HSSFRegionUtil.setBorderLeft(CellStyle.BORDER_MEDIUM, region1, excelSheet, workbook);
		HSSFRegionUtil.setBorderRight(CellStyle.BORDER_MEDIUM, region1, excelSheet, workbook);
		HSSFRegionUtil.setBorderBottom(CellStyle.BORDER_MEDIUM, region1, excelSheet, workbook);

	}
	
	
	public void exportIndexData(HSSFWorkbook workbook, String date, HSSFSheet excelSheet, HSSFCellStyle my_style1, String name) {
	 
		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.BLACK.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 10);
		my_style.setFont(font);
		
		
		HSSFCellStyle my_style2= workbook.createCellStyle();
		my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style2.setAlignment(my_style.ALIGN_LEFT);
		my_style2.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style2.setFillPattern(my_style.SOLID_FOREGROUND);		 
		 
		my_style2.setFont(font);
	 
		try {
		 
			FileInputStream fis=new FileInputStream(ConfigurationProps.exportFilesPath +
		   File.separator + "voyage-logo.png");
			ByteArrayOutputStream img_bytes=new ByteArrayOutputStream();
			int b;
			while((b=fis.read())!=-1)
			img_bytes.write(b);
			fis.close();
			int colnew = 1;  
			int rownew = 5; 		 
			HSSFClientAnchor anchor = new HSSFClientAnchor(0,0,0,0,(short)0,0,(short)colnew,rownew);
			int index=workbook.addPicture(img_bytes.toByteArray(),HSSFWorkbook.PICTURE_TYPE_JPEG);
			
			HSSFPatriarch patriarch=excelSheet.createDrawingPatriarch();
			patriarch.createPicture(anchor,index);
			anchor.setAnchorType(2);
		 
			} catch(IOException ioe) {
			ioe.printStackTrace();
			}
		Row row = excelSheet.createRow((short) 7);
		CellRangeAddress region = new CellRangeAddress(7, 8, 0, 2);

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("MARSALINER");
		cell.setCellStyle(my_style);
		excelSheet.addMergedRegion(region);
		HSSFRegionUtil.setBorderTop(CellStyle.BORDER_MEDIUM, region, excelSheet, workbook);
		HSSFRegionUtil.setBorderLeft(CellStyle.BORDER_MEDIUM, region, excelSheet, workbook);
		HSSFRegionUtil.setBorderRight(CellStyle.BORDER_MEDIUM, region, excelSheet, workbook);
		HSSFRegionUtil.setBorderBottom(CellStyle.BORDER_MEDIUM, region, excelSheet, workbook);

		CellRangeAddress region1 = new CellRangeAddress(9, 10, 0, 2);
		row = excelSheet.createRow((short) 9);

		cell = row.createCell((short) 0);
		cell.setCellValue("UNAUDITED COMBINED  PROFIT AND LOSS STATEMENT AS AT " + date);
		cell.setCellStyle(my_style);
		excelSheet.addMergedRegion(region1);
		HSSFRegionUtil.setBorderTop(CellStyle.BORDER_MEDIUM, region1, excelSheet, workbook);
		HSSFRegionUtil.setBorderLeft(CellStyle.BORDER_MEDIUM, region1, excelSheet, workbook);
		HSSFRegionUtil.setBorderRight(CellStyle.BORDER_MEDIUM, region1, excelSheet, workbook);
		HSSFRegionUtil.setBorderBottom(CellStyle.BORDER_MEDIUM, region1, excelSheet, workbook);
		
		CellRangeAddress region3 = new CellRangeAddress(13, 14, 0, 2);
		row = excelSheet.createRow((short) 13);

		cell = row.createCell((short) 0);
		cell.setCellValue("1)Profit and Loss Account ");
		cell.setCellStyle(my_style2);
		excelSheet.addMergedRegion(region3);
	 
		
		
		CellRangeAddress region4 = new CellRangeAddress(15, 16, 0, 2);
		row = excelSheet.createRow((short) 15);

		cell = row.createCell((short) 0);
		cell.setCellValue("2) Profit and Loss Account Schedule ");
		cell.setCellStyle(my_style2);
		excelSheet.addMergedRegion(region4);
	/*	HSSFRegionUtil.setBorderTop(CellStyle.BORDER_MEDIUM, region4, excelSheet, workbook);
		HSSFRegionUtil.setBorderLeft(CellStyle.BORDER_MEDIUM, region4, excelSheet, workbook);
		HSSFRegionUtil.setBorderRight(CellStyle.BORDER_MEDIUM, region4, excelSheet, workbook);
		HSSFRegionUtil.setBorderBottom(CellStyle.BORDER_THIN, region4, excelSheet, workbook);*/
		
		
		CellRangeAddress region5 = new CellRangeAddress(17, 18, 0, 2);
		row = excelSheet.createRow((short) 17);

		cell = row.createCell((short) 0);
		cell.setCellValue("3) Balance Sheet ");
		cell.setCellStyle(my_style2);
		excelSheet.addMergedRegion(region5);
	/*	HSSFRegionUtil.setBorderTop(CellStyle.BORDER_MEDIUM, region5, excelSheet, workbook);
		HSSFRegionUtil.setBorderLeft(CellStyle.BORDER_MEDIUM, region5, excelSheet, workbook);
		HSSFRegionUtil.setBorderRight(CellStyle.BORDER_MEDIUM, region5, excelSheet, workbook);
		HSSFRegionUtil.setBorderBottom(CellStyle.BORDER_THIN, region5, excelSheet, workbook);*/
		
		CellRangeAddress region6 = new CellRangeAddress(19, 20, 0, 2);
		row = excelSheet.createRow((short) 19);

		cell = row.createCell((short) 0);
		cell.setCellValue("4) Schedule to Balance Sheet ");
		cell.setCellStyle(my_style2);
		excelSheet.addMergedRegion(region6);
		CellRangeAddress region7 = new CellRangeAddress(13, 30, 0, 2);
		excelSheet.addMergedRegion(region7);
 		HSSFRegionUtil.setBorderTop(CellStyle.BORDER_MEDIUM, region7, excelSheet, workbook);
		HSSFRegionUtil.setBorderLeft(CellStyle.BORDER_MEDIUM, region7, excelSheet, workbook);
		HSSFRegionUtil.setBorderRight(CellStyle.BORDER_MEDIUM, region7, excelSheet, workbook);
		HSSFRegionUtil.setBorderBottom(CellStyle.BORDER_MEDIUM, region7, excelSheet, workbook);
		 
		
		 
		
		
		excelSheet.setColumnWidth(0, 1000*25);

	}

	public void setExcelRelatedHeader(HSSFWorkbook workbook, String date, HSSFSheet excelSheet, HSSFCellStyle my_style1, String name) {
		// Row row = excelSheet.createRow((short) 0);
		// excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 2));
		// Cell cell = row.createCell((short) 0);
		// cell.setCellValue(name);
		// cell.setCellStyle(my_style);
		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.BLACK.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 10);
		my_style.setFont(font);
	 
		try {
			 
			FileInputStream fis=new FileInputStream(ConfigurationProps.exportFilesPath +
		   File.separator + "voyage-logo.png");
			ByteArrayOutputStream img_bytes=new ByteArrayOutputStream();
			int b;
			while((b=fis.read())!=-1)
			img_bytes.write(b);
			fis.close();
			int colnew = 1;  
			int rownew = 5; 		 
			HSSFClientAnchor anchor = new HSSFClientAnchor(0,0,0,0,(short)0,0,(short)colnew,rownew);
			int index=workbook.addPicture(img_bytes.toByteArray(),HSSFWorkbook.PICTURE_TYPE_JPEG);
			
			HSSFPatriarch patriarch=excelSheet.createDrawingPatriarch();
			patriarch.createPicture(anchor,index);
			anchor.setAnchorType(2);
		 
			} catch(IOException ioe) {
			ioe.printStackTrace();
			}
		Row row = excelSheet.createRow((short) 7);
		CellRangeAddress region = new CellRangeAddress(7, 8, 0, 3);

		Cell cell = row.createCell((short) 0);
		cell.setCellValue("M/s Marsa");
		cell.setCellStyle(my_style);
		excelSheet.addMergedRegion(region);
		HSSFRegionUtil.setBorderTop(CellStyle.BORDER_MEDIUM, region, excelSheet, workbook);
		HSSFRegionUtil.setBorderLeft(CellStyle.BORDER_MEDIUM, region, excelSheet, workbook);
		HSSFRegionUtil.setBorderRight(CellStyle.BORDER_MEDIUM, region, excelSheet, workbook);
		HSSFRegionUtil.setBorderBottom(CellStyle.BORDER_MEDIUM, region, excelSheet, workbook);

		CellRangeAddress region1 = new CellRangeAddress(9, 10, 0, 3);
		row = excelSheet.createRow((short) 9);

		cell = row.createCell((short) 0);
		cell.setCellValue("GROUPING OF RELATED PARTY AS AT " + date);
		cell.setCellStyle(my_style);
		excelSheet.addMergedRegion(region1);
		HSSFRegionUtil.setBorderTop(CellStyle.BORDER_MEDIUM, region1, excelSheet, workbook);
		HSSFRegionUtil.setBorderLeft(CellStyle.BORDER_MEDIUM, region1, excelSheet, workbook);
		HSSFRegionUtil.setBorderRight(CellStyle.BORDER_MEDIUM, region1, excelSheet, workbook);
		HSSFRegionUtil.setBorderBottom(CellStyle.BORDER_MEDIUM, region1, excelSheet, workbook);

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

	private String writeExcel(HSSFWorkbook myWorkBook, String path, String filename) {

		String sOutFile = path + "/" + filename + ".xls";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";

		FileOutputStream fileOut = null;
		 
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url = path + "/" + filename + ".xls";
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

	public void createStyle(HSSFWorkbook workbook, HSSFCellStyle my_style, HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3, HSSFCellStyle my_style4,
			HSSFCellStyle my_style5) {

		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.BLACK.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 10);
		my_style.setFont(font);
		my_style.setWrapText(true);

		my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_LEFT);
		my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);
		my_style1.setWrapText(true);

		my_style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style2.setAlignment(my_style.ALIGN_RIGHT);
		my_style2.setFillForegroundColor(HSSFColor.YELLOW.index);
		my_style2.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font2 = workbook.createFont();
		font2.setFontHeight((short) 200);
		font2.setFontName("Arial");
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font2.setFontHeightInPoints((short) 10);
		my_style2.setFont(font2);
		my_style1.setWrapText(true);

		my_style3.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style3.setAlignment(my_style.ALIGN_CENTER);
		my_style3.setFillForegroundColor(HSSFColor.YELLOW.index);
		my_style3.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font3 = workbook.createFont();
		font3.setFontHeight((short) 200);
		font3.setFontName("Arial");
		font3.setColor(HSSFColor.BLACK.index);
		font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font3.setFontHeightInPoints((short) 10);
		my_style3.setFont(font3);
		my_style1.setWrapText(true);

		my_style4.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style4.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style4.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style4.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style4.setAlignment(my_style.ALIGN_LEFT);
		my_style4.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font4 = workbook.createFont();
		font4.setFontHeight((short) 200);
		font4.setFontName("Arial");
		font4.setColor(HSSFColor.BLACK.index);
		font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font4.setFontHeightInPoints((short) 10);
		my_style4.setFont(font4);
		my_style4.setWrapText(true);

		my_style5.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style5.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style5.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style5.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style5.setAlignment(my_style.ALIGN_RIGHT);
		my_style5.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font5 = workbook.createFont();
		font5.setFontHeight((short) 200);
		font5.setFontName("Arial");
		font5.setColor(HSSFColor.BLACK.index);
		font5.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font5.setFontHeightInPoints((short) 10);
		my_style5.setFont(font5);
		my_style5.setWrapText(true);

	}
}
