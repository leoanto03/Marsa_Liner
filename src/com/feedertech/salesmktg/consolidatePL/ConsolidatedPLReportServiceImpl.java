package com.feedertech.salesmktg.consolidatePL;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.reports.finance.profitandloss.ProfitAndLossBean;
import com.feedertech.reports.finance.profitandloss.ProfitLossResultBean;

@Service
public class ConsolidatedPLReportServiceImpl implements ConsolidatedPLReportService {

	@Autowired
	ConsolidatedPLReportDAO consolidatedPlDao;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public ConsolidatedPLResultBean getDropDown() {

		return consolidatedPlDao.getDropDown();
	}

	public ConsolidatedPLReportBean getProfitLossReportList(String month, String year) {
		ConsolidatedPLReportBean conPlReport = new ConsolidatedPLReportBean();
		try {
			Map<String, ProfitAndLossBean> dubaiFeederMap = consolidatedPlDao.getProfitLossReportList("C0001", month, year, "feeder");
			ProfitLossResultBean dubaiFeederResult = generateProfitAndLost(dubaiFeederMap);
			Map<String, ProfitAndLossBean> dubaiOwnerMap = consolidatedPlDao.getProfitLossReportList("C0002", month, year, "feeder");
			ProfitLossResultBean dubaiOwnerResult = generateProfitAndLost(dubaiOwnerMap);
			Map<String, ProfitAndLossBean> sinFeederMap = consolidatedPlDao.getProfitLossReportList("C0003", month, year, "feeder");
			ProfitLossResultBean sinFeederResult = generateProfitAndLost(sinFeederMap);
			Map<String, ProfitAndLossBean> iwcsFeederMap = consolidatedPlDao.getProfitLossReportList("C0018", month, year, "coastal");
			ProfitLossResultBean iwcsFeederResult = generateProfitAndLost(iwcsFeederMap);
			//Map<String, ProfitAndLossBean> iwcsOwnerMap = consolidatedPlDao.getProfitLossReportList("C0002", month, year, "coastal");
			ProfitLossResultBean iwcsOwnerResult = new ProfitLossResultBean();

			// Dubai - Feeder
			conPlReport.setDubaiRevenue(dubaiFeederResult.getdSalesRevenueTotal());
			conPlReport.setDubaiCosts(dubaiFeederResult.getdCostOfSalesTotal());
			conPlReport.setDubaiAE(dubaiFeederResult.getdAdminExpense());
			conPlReport.setDubaiEBITDA(dubaiFeederResult.getdEbitda());
			conPlReport.setDubaiDepreciation(dubaiFeederResult.getDepreciation());
			conPlReport.setDubaiInterests(dubaiFeederResult.getInterest());
			conPlReport.setDubaiNetResult(dubaiFeederResult.getNetResult());

			// Dubai - Owner
			conPlReport.setDubaiOwnerRevenue(dubaiOwnerResult.getdSalesRevenueTotal());
			conPlReport.setDubaiOwnerCosts(dubaiOwnerResult.getdCostOfSalesTotal());
			conPlReport.setDubaiOwnerAE(dubaiOwnerResult.getdAdminExpense());
			conPlReport.setDubaiOwnerEBITDA(dubaiOwnerResult.getdEbitda());
			conPlReport.setDubaiOwnerDepreciation(dubaiOwnerResult.getDepreciation());
			conPlReport.setDubaiOwnerInterests(dubaiOwnerResult.getInterest());
			conPlReport.setDubaiOwnerNetResult(dubaiOwnerResult.getNetResult());

			// Singapore - Feeder
			conPlReport.setSinRevenue(sinFeederResult.getdSalesRevenueTotal());
			conPlReport.setSinCosts(sinFeederResult.getdCostOfSalesTotal());
			conPlReport.setSinAE(sinFeederResult.getdAdminExpense());
			conPlReport.setSinEBITDA(sinFeederResult.getdEbitda());
			conPlReport.setSinDepreciation(sinFeederResult.getDepreciation());
			conPlReport.setSinInterests(sinFeederResult.getInterest());
			conPlReport.setSinNetResult(sinFeederResult.getNetResult());

			// IWCS - Feeder
			conPlReport.setIwcsRevenue(iwcsFeederResult.getdSalesRevenueTotal());
			conPlReport.setIwcsCosts(iwcsFeederResult.getdCostOfSalesTotal());
			conPlReport.setIwcsAE(iwcsFeederResult.getdAdminExpense());
			conPlReport.setIwcsEBITDA(iwcsFeederResult.getdEbitda());
			conPlReport.setIwcsDepreciation(iwcsFeederResult.getDepreciation());
			conPlReport.setIwcsInterests(iwcsFeederResult.getInterest());
			conPlReport.setIwcsNetResult(iwcsFeederResult.getNetResult());

			// IWCS - Owner
			conPlReport.setIwcsOwnerRevenue(iwcsOwnerResult.getdSalesRevenueTotal());
			conPlReport.setIwcsOwnerCosts(iwcsOwnerResult.getdCostOfSalesTotal());
			conPlReport.setIwcsOwnerAE(iwcsOwnerResult.getdAdminExpense());
			conPlReport.setIwcsOwnerEBITDA(iwcsOwnerResult.getdEbitda());
			conPlReport.setIwcsOwnerDepreciation(iwcsOwnerResult.getDepreciation());
			conPlReport.setIwcsOwnerInterests(iwcsOwnerResult.getInterest());
			conPlReport.setIwcsOwnerNetResult(iwcsOwnerResult.getNetResult());

			conPlReport.setTotalRevenue(conPlReport.getDubaiRevenue() + conPlReport.getIwsRevenue() + conPlReport.getSinRevenue() + conPlReport.getIwcsRevenue());
			conPlReport.setTotalCosts(conPlReport.getDubaiCosts() + conPlReport.getIwsCosts() + conPlReport.getSinCosts() + conPlReport.getIwcsCosts());
			conPlReport.setTotalAE(conPlReport.getDubaiAE() + conPlReport.getIwsAE() + conPlReport.getSinAE() + conPlReport.getIwcsAE());
			conPlReport.setTotalEBITDA(conPlReport.getDubaiEBITDA() + conPlReport.getIwsEBITDA() + conPlReport.getSinEBITDA() + conPlReport.getIwcsEBITDA());
			conPlReport.setTotalDepreciation(conPlReport.getDubaiDepreciation() + conPlReport.getIwsDepreciation() + conPlReport.getSinDepreciation()
					+ conPlReport.getIwcsDepreciation());
			conPlReport.setTotalInterests(conPlReport.getDubaiInterests() + conPlReport.getIwsInterests() + conPlReport.getSinInterests() + conPlReport.getIwcsInterests());
			conPlReport.setTotalNetResult(conPlReport.getDubaiNetResult() + conPlReport.getIwsNetResult() + conPlReport.getSinNetResult() + conPlReport.getIwcsNetResult());

			conPlReport.setTotalOwnerRevenue(conPlReport.getDubaiOwnerRevenue() + conPlReport.getIwsOwnerRevenue() + conPlReport.getSinOwnerRevenue()
					+ conPlReport.getIwcsOwnerRevenue());
			conPlReport.setTotalOwnerCosts(conPlReport.getDubaiOwnerCosts() + conPlReport.getIwsOwnerCosts() + conPlReport.getSinOwnerCosts() + conPlReport.getIwcsOwnerCosts());
			conPlReport.setTotalOwnerAE(conPlReport.getDubaiOwnerAE() + conPlReport.getIwsOwnerAE() + conPlReport.getSinOwnerAE() + conPlReport.getIwcsOwnerAE());
			conPlReport.setTotalOwnerEBITDA(conPlReport.getDubaiOwnerEBITDA() + conPlReport.getIwsOwnerEBITDA() + conPlReport.getSinOwnerEBITDA()
					+ conPlReport.getIwcsOwnerEBITDA());
			conPlReport.setTotalOwnerDepreciation(conPlReport.getDubaiOwnerDepreciation() + conPlReport.getIwsOwnerDepreciation() + conPlReport.getSinOwnerDepreciation()
					+ conPlReport.getIwcsOwnerDepreciation());
			conPlReport.setTotalOwnerInterests(conPlReport.getDubaiOwnerInterests() + conPlReport.getIwsOwnerInterests() + conPlReport.getSinOwnerInterests()
					+ conPlReport.getIwcsOwnerInterests());
			conPlReport.setTotalOwnerNetResult(conPlReport.getDubaiOwnerNetResult() + conPlReport.getIwsOwnerNetResult() + conPlReport.getSinOwnerNetResult()
					+ conPlReport.getIwcsOwnerNetResult());

		} catch (Exception ex) {

		}
		return conPlReport;
	}

	private ProfitLossResultBean generateProfitAndLost(Map<String, ProfitAndLossBean> map) {
		ProfitLossResultBean plRBean = new ProfitLossResultBean();
		double dSalesRevenueTotal = 0.0;
		double dCostOfSales = 0.0;
		double dAdminExpense = 0.0;
		double depreciationAmt = 0.0;
		double aeDepreciationAmt = 0.0;
		double dFinanceCost = 0.0;
		double interestCost = 0.0;
		double netResult = 0.0;
		double dOtherIncome = 0.0;
		double dotherExpense = 0.0;
		double costTotalAmt = 0.0;
		double ebitda = 0.0;
		for (String key : map.keySet()) {
			ProfitAndLossBean plBean = map.get(key);
			if (key.startsWith("40")) {
				dSalesRevenueTotal += plBean.getGroupAmount();
			}
			if (key.startsWith("50")) {
				dCostOfSales += plBean.getGroupAmount();
				List<ProfitAndLossBean> lAhlist = plBean.getlAccountHeadLevelList();
				for (ProfitAndLossBean objAhlist : lAhlist) {
					if (objAhlist.getAccountHeadCode().equals("50050001") || objAhlist.getAccountHeadCode().equals("50050004")) {
						depreciationAmt += objAhlist.getAmount();
					}
				}
			}
			if (key.startsWith("60")) {
				dAdminExpense += plBean.getGroupAmount();
				List<ProfitAndLossBean> lAhlist = plBean.getlAccountHeadLevelList();
				for (ProfitAndLossBean objAhlist : lAhlist) {
					if (objAhlist.getAccountHeadCode().equals("60140001") || objAhlist.getAccountHeadCode().equals("60140002") || objAhlist.getAccountHeadCode().equals("60140003")
							|| objAhlist.getAccountHeadCode().equals("60140004") || objAhlist.getAccountHeadCode().equals("60140005")
							|| objAhlist.getAccountHeadCode().equals("60140006") || objAhlist.getAccountHeadCode().equals("60140007")
							|| objAhlist.getAccountHeadCode().equals("60140008")) {
						depreciationAmt += objAhlist.getAmount();
					}
					if (objAhlist.getAccountHeadCode().startsWith("6014")) {
						aeDepreciationAmt += objAhlist.getAmount();
					}
				}
			}
			if (key.startsWith("70")) {
				dOtherIncome += plBean.getGroupAmount();
			}
			if (key.startsWith("80")) {
				dotherExpense += plBean.getGroupAmount();
			}
			if (key.startsWith("90")) {
				dFinanceCost += plBean.getGroupAmount();
				List<ProfitAndLossBean> lAhlist = plBean.getlAccountHeadLevelList();
				for (ProfitAndLossBean objAhlist : lAhlist) {
					if (objAhlist.getAccountHeadCode().equals("90000001")) {
						interestCost = objAhlist.getAmount();
					}
				}
			}
		}
		netResult = dSalesRevenueTotal + dCostOfSales + dOtherIncome + dAdminExpense + dotherExpense + dFinanceCost;
		dAdminExpense = dAdminExpense - aeDepreciationAmt;
		costTotalAmt = netResult - dSalesRevenueTotal - dAdminExpense - depreciationAmt - interestCost;
		ebitda = dSalesRevenueTotal + costTotalAmt + dAdminExpense;
		plRBean.setdSalesRevenueTotal(dSalesRevenueTotal);
		plRBean.setdCostOfSalesTotal(costTotalAmt);
		plRBean.setdAdminExpense(dAdminExpense);
		plRBean.setdEbitda(ebitda);
		plRBean.setDepreciation(depreciationAmt);
		plRBean.setInterest(interestCost);
		plRBean.setNetResult(netResult);
		return plRBean;
	}

	@Override
	public ConsolidatedPLResultBean exportConsolidatedPLReport(String sFilePath, ConsolidatedPLReportBean conPlBan) {

		ConsolidatedPLResultBean resultBean = new ConsolidatedPLResultBean();

		List<String> monthList = conPlBan.getMonthList();
		List<String> yearList = conPlBan.getYearList();
		
		
		String Formcode = "F3546";
		String Exporttype=".xls";
		String ExportName="ConsolidatedProfitAndLoss";

		try {
			NumberFormat nf = NumberFormat.getNumberInstance(Locale.US);
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle finanStmtHdrStyle = createFinancialStmtHdrStyle(workbook);
			HSSFCellStyle regionStyle = createRegioinHdrStyle(workbook);
			HSSFCellStyle yearMonthStyle = createYearMonthHdrStyle(workbook);
			HSSFCellStyle tblTypeStyle = createTblTypeStyle(workbook);
			HSSFCellStyle tblHdrStyle = createTblHdrStyle(workbook);
			HSSFCellStyle dataLeftStyle = createDataLeftStyle(workbook);
			HSSFCellStyle dataRightStyle = createDataRightStyle(workbook);
			HSSFCellStyle dataGrayLeftStyle = createDataGrayLeftStyle(workbook);
			HSSFCellStyle dataGrayRightStyle = createDataGrayRightStyle(workbook);
			HSSFCellStyle dataBlackLeftStyle = createDataBlackLeftStyle(workbook);
			HSSFCellStyle dataBlackRightStyle = createDataBlackRightStyle(workbook);

			HSSFSheet excelSheet = workbook.createSheet("Consolidated Profit and Loss");
			excelSheet.setDisplayGridlines(false);
			short rowIndex = 1;
			for (int rownum = 0; rownum <= 110; rownum++) {
				excelSheet.createRow(rownum);
			}

			createFinancialHdrCell(excelSheet, finanStmtHdrStyle, rowIndex++);
			createRegionHdrCell(excelSheet, regionStyle, rowIndex++);
			short colIndex = 0;

			for (String year : yearList) {
				for (String month : monthList) {
					ConsolidatedPLReportBean report = getProfitLossReportList(month, year);
					rowIndex = 5;
					createYearMonthHdrCell(excelSheet, yearMonthStyle, rowIndex, colIndex++, getMonthName(month).toUpperCase() + " " + year.toUpperCase() + "");
					rowIndex = 7;
					createTblHdrCell(excelSheet, tblTypeStyle, rowIndex, colIndex, "FEEDERS");
					for (int i = 0; i < 6; i++) {
						rowIndex = 9;
						if (i == 0) {
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "USD '000");
							createDataCell(excelSheet, dataGrayLeftStyle, rowIndex++, colIndex, "Revenues");
							createDataCell(excelSheet, dataGrayLeftStyle, rowIndex++, colIndex, "Costs");
							createDataCell(excelSheet, dataGrayLeftStyle, rowIndex++, colIndex, "Administrative Expenses");
							createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "EBITDA");
							createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Depreciation");
							createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Interests");
							createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "Net Result");
						} else if (i == 1) {
							colIndex++;
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "Dubai");
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiRevenue())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiCosts())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiAE())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiEBITDA())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiDepreciation())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiInterests())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiNetResult())));
						} else if (i == 2) {
							colIndex++;
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "IWS");
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsRevenue())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsCosts())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsAE())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsEBITDA())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsDepreciation())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsInterests())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsNetResult())));
						} else if (i == 3) {
							colIndex++;
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "Singapore");
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinRevenue())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinCosts())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinAE())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinEBITDA())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinDepreciation())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinInterests())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinNetResult())));
						} else if (i == 4) {
							colIndex++;
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "IWCS");
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsRevenue())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsCosts())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsAE())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsEBITDA())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsDepreciation())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsInterests())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsNetResult())));
						} else if (i == 5) {
							colIndex++;
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "Total");
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalRevenue())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalCosts())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalAE())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalEBITDA())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalDepreciation())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalInterests())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalNetResult())));
						}
					}

					rowIndex++;
					colIndex = (short) (colIndex - 5);
					createTblHdrCell(excelSheet, tblTypeStyle, rowIndex++, colIndex, "OWNERS");
					for (int i = 0; i < 6; i++) {
						rowIndex = 20;
						if (i == 0) {
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "USD '000");
							createDataCell(excelSheet, dataGrayLeftStyle, rowIndex++, colIndex, "Revenues");
							createDataCell(excelSheet, dataGrayLeftStyle, rowIndex++, colIndex, "Costs");
							createDataCell(excelSheet, dataGrayLeftStyle, rowIndex++, colIndex, "Administrative Expenses");
							createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "EBITDA");
							createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Depreciation");
							createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Interests");
							createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "Net Result");
						} else if (i == 1) {
							colIndex++;
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "Dubai");
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiOwnerRevenue())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiOwnerCosts())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiOwnerAE())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiOwnerEBITDA())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiOwnerDepreciation())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiOwnerInterests())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiOwnerNetResult())));
						} else if (i == 2) {
							colIndex++;
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "IWS");
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsOwnerRevenue())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsOwnerCosts())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsOwnerAE())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsOwnerEBITDA())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsOwnerDepreciation())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsOwnerInterests())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsOwnerNetResult())));
						} else if (i == 3) {
							colIndex++;
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "Singapore");
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinOwnerRevenue())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinOwnerCosts())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinOwnerAE())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinOwnerEBITDA())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinOwnerDepreciation())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinOwnerInterests())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinOwnerNetResult())));
						} else if (i == 4) {
							colIndex++;
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "IWCS");
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsOwnerRevenue())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsOwnerCosts())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsOwnerAE())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsOwnerEBITDA())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsOwnerDepreciation())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsOwnerInterests())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsOwnerNetResult())));
						} else if (i == 5) {
							colIndex++;
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "Total");
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalOwnerRevenue())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalOwnerCosts())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalOwnerAE())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalOwnerEBITDA())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalOwnerDepreciation())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalOwnerInterests())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalOwnerNetResult())));
						}
					}

					rowIndex++;
					colIndex = (short) (colIndex - 5);
					createTblHdrCell(excelSheet, tblTypeStyle, rowIndex++, colIndex, "CONSOLIDATED");
					for (int i = 0; i < 6; i++) {
						rowIndex = 31;
						if (i == 0) {
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "USD '000");
							createDataCell(excelSheet, dataGrayLeftStyle, rowIndex++, colIndex, "Revenues");
							createDataCell(excelSheet, dataGrayLeftStyle, rowIndex++, colIndex, "Costs");
							createDataCell(excelSheet, dataGrayLeftStyle, rowIndex++, colIndex, "Administrative Expenses");
							createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "EBITDA");
							createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Depreciation");
							createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Interests");
							createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "Net Result");
						} else if (i == 1) {
							colIndex++;
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "Dubai");
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiRevenue() + report.getDubaiOwnerRevenue())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiCosts() + report.getDubaiOwnerCosts())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiAE() + report.getDubaiOwnerAE())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiEBITDA() + report.getDubaiOwnerEBITDA())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex,
									nf.format(Math.round(report.getDubaiDepreciation() + report.getDubaiOwnerDepreciation())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getDubaiInterests() + report.getDubaiOwnerInterests())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex,
									nf.format(Math.round(report.getDubaiNetResult() + report.getDubaiOwnerNetResult())));
						} else if (i == 2) {
							colIndex++;
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "IWS");
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsRevenue() + report.getIwsOwnerRevenue())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsCosts() + report.getIwsOwnerCosts())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsAE() + report.getIwsOwnerAE())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsEBITDA() + report.getIwsOwnerEBITDA())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsDepreciation() + report.getIwsOwnerDepreciation())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsInterests() + report.getIwsOwnerInterests())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwsNetResult() + report.getIwsOwnerNetResult())));
						} else if (i == 3) {
							colIndex++;
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "Singapore");
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinRevenue() + report.getSinOwnerRevenue())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinCosts() + report.getSinOwnerCosts())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinAE() + report.getSinOwnerAE())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinEBITDA() + report.getSinOwnerEBITDA())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinDepreciation() + report.getSinOwnerDepreciation())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinInterests() + report.getSinOwnerInterests())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getSinNetResult() + report.getSinOwnerNetResult())));
						} else if (i == 4) {
							colIndex++;
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "IWCS");
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsRevenue() + report.getIwcsOwnerRevenue())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsCosts() + report.getIwcsOwnerCosts())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsAE() + report.getIwcsOwnerAE())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsEBITDA() + report.getIwcsOwnerEBITDA())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex,
									nf.format(Math.round(report.getIwcsDepreciation() + report.getIwcsOwnerDepreciation())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsInterests() + report.getIwcsOwnerInterests())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getIwcsNetResult() + report.getIwcsOwnerNetResult())));
						} else if (i == 5) {
							colIndex++;
							createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "Total");
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalRevenue() + report.getTotalOwnerRevenue())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalCosts() + report.getTotalOwnerCosts())));
							createDataCell(excelSheet, dataGrayRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalAE() + report.getTotalOwnerAE())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalEBITDA() + report.getTotalOwnerEBITDA())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex,
									nf.format(Math.round(report.getTotalDepreciation() + report.getTotalOwnerDepreciation())));
							createDataCell(excelSheet, dataRightStyle, rowIndex++, colIndex, nf.format(Math.round(report.getTotalInterests() + report.getTotalOwnerInterests())));
							createDataCell(excelSheet, dataBlackRightStyle, rowIndex++, colIndex,
									nf.format(Math.round(report.getTotalNetResult() + report.getTotalOwnerNetResult())));
						}
					}
					colIndex++;
				}
			}

			constructAssetsEqualLiabilities(excelSheet, tblTypeStyle, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle);
			Row row = excelSheet.getRow(12);
			for (int colindex = 0; colindex < row.getLastCellNum(); colindex++) {
				excelSheet.autoSizeColumn(colindex);
			}
			// export excell
			writeExcel(workbook, sFilePath);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
		return resultBean;
	}

	private void constructAssetsEqualLiabilities(HSSFSheet excelSheet, HSSFCellStyle tblTypeStyle, HSSFCellStyle tblHdrStyle, HSSFCellStyle dataGrayLeftStyle,
			HSSFCellStyle dataBlackLeftStyle, HSSFCellStyle dataLeftStyle) {
		short rowIndex = 44;
		short colIndex = 1;
		createTblHdrCell(excelSheet, tblTypeStyle, rowIndex, colIndex, "FEEDERS");
		rowIndex++;
		for (int i = 0; i < 6; i++) {
			rowIndex = 46;
			if (i == 0) {
				constructUsdAssets(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			} else if (i == 1) {
				colIndex++;
				constructDubai(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			} else if (i == 2) {
				colIndex++;
				constructIws(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			} else if (i == 3) {
				colIndex++;
				constructSin(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			} else if (i == 4) {
				colIndex++;
				constructIwcs(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			} else if (i == 5) {
				colIndex++;
				constructTotal(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			}
		}
		rowIndex = 65;
		colIndex = (short) (colIndex - 5);
		createTblHdrCell(excelSheet, tblTypeStyle, rowIndex, colIndex, "OWNERS");
		for (int i = 0; i < 6; i++) {
			rowIndex = 67;
			if (i == 0) {
				constructUsdAssets(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			} else if (i == 1) {
				colIndex++;
				constructDubai(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			} else if (i == 2) {
				colIndex++;
				constructIws(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			} else if (i == 3) {
				colIndex++;
				constructSin(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			} else if (i == 4) {
				colIndex++;
				constructIwcs(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			} else if (i == 5) {
				colIndex++;
				constructTotal(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			}
		}
		rowIndex = 86;
		colIndex = (short) (colIndex - 5);
		createTblHdrCell(excelSheet, tblTypeStyle, rowIndex, colIndex, "CONSOLIDATED");
		for (int i = 0; i < 6; i++) {
			rowIndex = 88;
			if (i == 0) {
				constructUsdAssets(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			} else if (i == 1) {
				colIndex++;
				constructDubai(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			} else if (i == 2) {
				colIndex++;
				constructIws(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			} else if (i == 3) {
				colIndex++;
				constructSin(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			} else if (i == 4) {
				colIndex++;
				constructIwcs(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			} else if (i == 5) {
				colIndex++;
				constructTotal(excelSheet, tblHdrStyle, dataGrayLeftStyle, dataBlackLeftStyle, dataLeftStyle, rowIndex, colIndex);
			}
		}
	}

	private void constructUsdAssets(HSSFSheet excelSheet, HSSFCellStyle tblHdrStyle, HSSFCellStyle dataGrayLeftStyle, HSSFCellStyle dataBlackLeftStyle,
			HSSFCellStyle dataLeftStyle, short rowIndex, short colIndex) {
		createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "USD '000");
		createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "ASSETS");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Vessels and Equipment");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Inventories");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Trade Accounts Receivables");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Accounts Receivables from Related Parties");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Other Accounts Receivables");
		createDataCell(excelSheet, dataGrayLeftStyle, rowIndex++, colIndex, "Bank Balance");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Other Assets");
		createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "EQUITY AND LIABILITES");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Share Capital and Statutory Reserves");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Retained Earnings");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Current Period Earnings");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Partner's Account");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Bank Loan");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Trade Accounts Payable");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Trade Accouns Payable to Related Parties");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "Other Payable and Accruals");
	}

	private void constructDubai(HSSFSheet excelSheet, HSSFCellStyle tblHdrStyle, HSSFCellStyle dataGrayLeftStyle, HSSFCellStyle dataBlackLeftStyle, HSSFCellStyle dataLeftStyle,
			short rowIndex, short colIndex) {
		createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "Dubai");
		createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataGrayLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
	}

	private void constructIws(HSSFSheet excelSheet, HSSFCellStyle tblHdrStyle, HSSFCellStyle dataGrayLeftStyle, HSSFCellStyle dataBlackLeftStyle, HSSFCellStyle dataLeftStyle,
			short rowIndex, short colIndex) {
		createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "IWS");
		createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataGrayLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
	}

	private void constructSin(HSSFSheet excelSheet, HSSFCellStyle tblHdrStyle, HSSFCellStyle dataGrayLeftStyle, HSSFCellStyle dataBlackLeftStyle, HSSFCellStyle dataLeftStyle,
			short rowIndex, short colIndex) {
		createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "Singapore");
		createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataGrayLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
	}

	private void constructIwcs(HSSFSheet excelSheet, HSSFCellStyle tblHdrStyle, HSSFCellStyle dataGrayLeftStyle, HSSFCellStyle dataBlackLeftStyle, HSSFCellStyle dataLeftStyle,
			short rowIndex, short colIndex) {
		createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "IWCS");
		createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataGrayLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
	}

	private void constructTotal(HSSFSheet excelSheet, HSSFCellStyle tblHdrStyle, HSSFCellStyle dataGrayLeftStyle, HSSFCellStyle dataBlackLeftStyle, HSSFCellStyle dataLeftStyle,
			short rowIndex, short colIndex) {
		createDataCell(excelSheet, tblHdrStyle, rowIndex++, colIndex, "Total");
		createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataGrayLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataBlackLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
		createDataCell(excelSheet, dataLeftStyle, rowIndex++, colIndex, "");
	}

	public void createFinancialHdrCell(HSSFSheet excelSheet, HSSFCellStyle hdrStyle, short rowIndex) {
		Row row = excelSheet.getRow(rowIndex);
		short colIndex = 0;
		excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, colIndex + 1, colIndex + 15));
		Cell cell = row.createCell(colIndex + 1);
		cell.setCellValue("FINANCIAL STATEMENTS");
		cell.setCellStyle(hdrStyle);
	}

	public void createRegionHdrCell(HSSFSheet excelSheet, HSSFCellStyle regionStyle, short rowIndex) {
		Row row = excelSheet.getRow(rowIndex);
		short colIndex = 0;
		excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, colIndex + 1, colIndex + 15));
		Cell cell = row.createCell(colIndex + 1);
		cell.setCellValue("Dubai + IWS + Singapore + IWCS");
		cell.setCellStyle(regionStyle);
	}

	public void createYearMonthHdrCell(HSSFSheet excelSheet, HSSFCellStyle yearMonthStyle, short rowIndex, short colIndex, String value) {
		Row row = excelSheet.getRow(rowIndex);
		excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, colIndex + 1, colIndex + 6));
		Cell cell = row.createCell(colIndex + 1);
		cell.setCellValue(value);
		cell.setCellStyle(yearMonthStyle);
	}

	public void createTblHdrCell(HSSFSheet excelSheet, HSSFCellStyle tblHdrStyle, short rowIndex, short colIndex, String value) {
		Row row = excelSheet.getRow(rowIndex);
		excelSheet.addMergedRegion(new CellRangeAddress(rowIndex, rowIndex, colIndex + 1, colIndex + 6));
		Cell cell = row.createCell(colIndex);
		cell.setCellValue(value);
		cell.setCellStyle(tblHdrStyle);
	}

	public void createDataCell(HSSFSheet excelSheet, HSSFCellStyle dataStyle, short rowIndex, short colIndex, String value) {
		Row row = excelSheet.getRow(rowIndex);
		Cell cell = row.createCell(colIndex);
		cell.setCellValue(value);
		cell.setCellStyle(dataStyle);
	}

	private HSSFCellStyle createFinancialStmtHdrStyle(HSSFWorkbook workbook) {
		HSSFCellStyle style = workbook.createCellStyle();
		style.setAlignment(style.ALIGN_LEFT);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 14);
		style.setFont(font);
		return style;
	}

	private HSSFCellStyle createRegioinHdrStyle(HSSFWorkbook workbook) {
		HSSFCellStyle style = workbook.createCellStyle();
		style.setAlignment(style.ALIGN_LEFT);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setItalic(true);
		font.setFontHeightInPoints((short) 10);
		style.setFont(font);
		return style;
	}

	private HSSFCellStyle createYearMonthHdrStyle(HSSFWorkbook workbook) {
		HSSFCellStyle style = workbook.createCellStyle();
		style.setAlignment(style.ALIGN_LEFT);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 18);
		style.setFont(font);
		return style;
	}

	private HSSFCellStyle createTblTypeStyle(HSSFWorkbook workbook) {
		HSSFCellStyle style = workbook.createCellStyle();
		style.setAlignment(style.ALIGN_LEFT);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font.setFontHeightInPoints((short) 10);
		style.setFont(font);
		return style;
	}

	private HSSFCellStyle createTblHdrStyle(HSSFWorkbook workbook) {
		HSSFCellStyle style = workbook.createCellStyle();
		style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style.setAlignment(style.ALIGN_CENTER);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setFontHeightInPoints((short) 10);
		style.setFont(font);
		return style;
	}

	private HSSFCellStyle createDataLeftStyle(HSSFWorkbook workbook) {
		HSSFCellStyle style = workbook.createCellStyle();
		style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style.setAlignment(style.ALIGN_LEFT);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setFontHeightInPoints((short) 10);
		style.setFont(font);
		return style;
	}

	private HSSFCellStyle createDataRightStyle(HSSFWorkbook workbook) {
		HSSFCellStyle style = workbook.createCellStyle();
		style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style.setAlignment(style.ALIGN_RIGHT);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setFontHeightInPoints((short) 10);
		style.setFont(font);
		return style;
	}

	private HSSFCellStyle createDataGrayLeftStyle(HSSFWorkbook workbook) {
		HSSFCellStyle style = workbook.createCellStyle();
		style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style.setAlignment(style.ALIGN_LEFT);
		HSSFPalette palette = workbook.getCustomPalette();
		HSSFColor myColor = palette.findSimilarColor(216, 216, 216);
		short palIndex = myColor.getIndex();
		style.setFillForegroundColor(palIndex);
		style.setFillPattern(style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setFontHeightInPoints((short) 10);
		style.setFont(font);
		return style;
	}

	private HSSFCellStyle createDataGrayRightStyle(HSSFWorkbook workbook) {
		HSSFCellStyle style = workbook.createCellStyle();
		style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style.setAlignment(style.ALIGN_RIGHT);
		HSSFPalette palette = workbook.getCustomPalette();
		HSSFColor myColor = palette.findSimilarColor(216, 216, 216);
		short palIndex = myColor.getIndex();
		style.setFillForegroundColor(palIndex);
		style.setFillPattern(style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setFontHeightInPoints((short) 10);
		style.setFont(font);
		return style;
	}

	private HSSFCellStyle createDataBlackLeftStyle(HSSFWorkbook workbook) {
		HSSFCellStyle style = workbook.createCellStyle();
		style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style.setAlignment(style.ALIGN_LEFT);
		HSSFPalette palette = workbook.getCustomPalette();
		HSSFColor myColor = palette.findSimilarColor(0, 0, 0);
		short palIndex = myColor.getIndex();
		style.setFillForegroundColor(palIndex);
		style.setFillPattern(style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.WHITE.index);
		font.setFontHeightInPoints((short) 10);
		style.setFont(font);
		return style;
	}

	private HSSFCellStyle createDataBlackRightStyle(HSSFWorkbook workbook) {
		HSSFCellStyle style = workbook.createCellStyle();
		style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		style.setBorderRight(HSSFCellStyle.BORDER_THIN);
		style.setBorderTop(HSSFCellStyle.BORDER_THIN);
		style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		style.setAlignment(style.ALIGN_RIGHT);
		HSSFPalette palette = workbook.getCustomPalette();
		HSSFColor myColor = palette.findSimilarColor(0, 0, 0);
		short palIndex = myColor.getIndex();
		style.setFillForegroundColor(palIndex);
		style.setFillPattern(style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.WHITE.index);
		font.setFontHeightInPoints((short) 10);
		style.setFont(font);
		return style;
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/ConsolidatedProfitAndLoss.xls";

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
			url = path + "/ConsolidatedProfitAndLoss.xls";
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

	private String getMonthName(String mon) {
		String monthName = "";
		switch (mon) {
		case "01":
			monthName = "January";
			break;
		case "02":
			monthName = "February";
			break;
		case "03":
			monthName = "March";
			break;
		case "04":
			monthName = "April";
			break;
		case "05":
			monthName = "May";
			break;
		case "06":
			monthName = "June";
			break;
		case "07":
			monthName = "July";
			break;
		case "08":
			monthName = "August";
			break;
		case "09":
			monthName = "September";
			break;
		case "10":
			monthName = "October";
			break;
		case "11":
			monthName = "November";
			break;
		case "12":
			monthName = "December";
			break;
		}
		return monthName;
	}

}
