package com.feedertech.reports.finance.profitandloss;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.master.user.UserDetail;

@Service
public class ProfitAndLossServiceimpl implements ProfitAndLossService {

	@Autowired
	ProfitAndLossDAO objProfitAndLossDao;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Override
	public List<SelectivityBean> getCompanyList() {
		return objProfitAndLossDao.getCompanyList();
	}

	@Override
	public List<ProfitAndLossBean> generatePLReport(ProfitAndLossBean objProfitAndLossBean) {
		return objProfitAndLossDao.generatePLReport(objProfitAndLossBean);
	}

	@Override
	public List<ProfitAndLossBean> generatePLReportDtl(ProfitAndLossBean objProfitAndLossBean) {
		return objProfitAndLossDao.generatePLReportDtl(objProfitAndLossBean);
	}

	@Override
	public List<ProfitAndLossBean> generatePLReportAHDtl(ProfitAndLossBean objProfitAndLossBean) {
		return objProfitAndLossDao.generatePLReportAHDtl(objProfitAndLossBean);
	}

	@Override
	public ProfitLossResultBean generatePLReportNew(ProfitAndLossBean objProfitAndLossBean) {
		Map<String,ProfitAndLossBean> hmProfitLossMap = objProfitAndLossDao.getProfitLossReportList(objProfitAndLossBean);
		
		ProfitLossResultBean objProfitLossResultBean = new ProfitLossResultBean();
		
		Iterator<Entry<String, ProfitAndLossBean>> it = hmProfitLossMap.entrySet().iterator();
		
		it = hmProfitLossMap.entrySet().iterator();
		double dSalesRevenueTotal=0.0;	
		List<ProfitAndLossBean> lSalesRevenueList = new ArrayList<>();
		while (it.hasNext()) {
	        @SuppressWarnings("unchecked")
			Map.Entry<String, ProfitAndLossBean> hmRow = it.next();
	        //System.out.println(hmRow.getKey() + " = " + hmRow.getValue());
	        
	        if((hmRow.getKey()).startsWith("40")){
	        	ProfitAndLossBean objSalesRevenue =  hmRow.getValue();
	        	dSalesRevenueTotal += objSalesRevenue.getGroupAmount();
	        	
	        	List<ProfitAndLossBean> lAhlist = objSalesRevenue.getlAccountHeadLevelList();
	        	for(ProfitAndLossBean objAhlist :lAhlist){
	        		ProfitAndLossBean objProfitAndLossBeanTemp = new ProfitAndLossBean();
	        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
	        		objProfitAndLossBeanTemp.setAccountHeadName(sAcctCodeName);
	        		objProfitAndLossBeanTemp.setAmount(objAhlist.getAmount());
	        		lSalesRevenueList.add(objProfitAndLossBeanTemp);
	        	}
	        	
	        }
	        
	    }
		objProfitLossResultBean.setlSalesRevenue(lSalesRevenueList);
    	objProfitLossResultBean.setdSalesRevenueTotal(dSalesRevenueTotal);
    	
    	
    	it = hmProfitLossMap.entrySet().iterator();
		double dCostOfSalesTotal=0.0;	
		List<ProfitAndLossBean> lCostOfSalesList = new ArrayList<>();
		while (it.hasNext()) {
	        @SuppressWarnings("unchecked")
			Map.Entry<String, ProfitAndLossBean> hmRow = it.next();
	        //System.out.println(hmRow.getKey() + " = " + hmRow.getValue());
	        
	        if((hmRow.getKey()).startsWith("50")){
	        	ProfitAndLossBean objCostOfSales =  hmRow.getValue();
	        	dCostOfSalesTotal += objCostOfSales.getGroupAmount();
	        	
	        	List<ProfitAndLossBean> lAhlist = objCostOfSales.getlAccountHeadLevelList();
	        	for(ProfitAndLossBean objAhlist :lAhlist){
	        		ProfitAndLossBean objProfitAndLossBeanTemp = new ProfitAndLossBean();
	        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
	        		objProfitAndLossBeanTemp.setAccountHeadName(sAcctCodeName);
	        		objProfitAndLossBeanTemp.setAmount(objAhlist.getAmount());
	        		lCostOfSalesList.add(objProfitAndLossBeanTemp);
	        	}
	        	
	        }
	        
	    }
		objProfitLossResultBean.setlCostOfSales(lCostOfSalesList);
    	objProfitLossResultBean.setdCostOfSalesTotal(dCostOfSalesTotal);
    	
    	it = hmProfitLossMap.entrySet().iterator();
		double dOtherIncome=0.0;	
		List<ProfitAndLossBean> lOtherIncomeList = new ArrayList<>();
		while (it.hasNext()) {
	        @SuppressWarnings("unchecked")
			Map.Entry<String, ProfitAndLossBean> hmRow = it.next();
	        //System.out.println(hmRow.getKey() + " = " + hmRow.getValue());
	        
	        if((hmRow.getKey()).startsWith("70")){
	        	ProfitAndLossBean objCostOfSales =  hmRow.getValue();
	        	dOtherIncome += objCostOfSales.getGroupAmount();
	        	
	        	List<ProfitAndLossBean> lAhlist = objCostOfSales.getlAccountHeadLevelList();
	        	for(ProfitAndLossBean objAhlist :lAhlist){
	        		ProfitAndLossBean objProfitAndLossBeanTemp = new ProfitAndLossBean();
	        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
	        		objProfitAndLossBeanTemp.setAccountHeadName(sAcctCodeName);
	        		objProfitAndLossBeanTemp.setAmount(objAhlist.getAmount());
	        		lOtherIncomeList.add(objProfitAndLossBeanTemp);
	        	}
	        	
	        }
	        
	    }
		objProfitLossResultBean.setlOtherIncome(lOtherIncomeList);
    	objProfitLossResultBean.setdOtherIncome(dOtherIncome);
    	
    	it = hmProfitLossMap.entrySet().iterator();
		double dAdminExpense=0.0;	
		List<ProfitAndLossBean> lAdminExpenseList = new ArrayList<>();
		while (it.hasNext()) {
	        @SuppressWarnings("unchecked")
			Map.Entry<String, ProfitAndLossBean> hmRow = it.next();
	        //System.out.println(hmRow.getKey() + " = " + hmRow.getValue());
	        
	        if((hmRow.getKey()).startsWith("60")){
	        	ProfitAndLossBean objCostOfSales =  hmRow.getValue();
	        	dAdminExpense += objCostOfSales.getGroupAmount();
	        	
	        	List<ProfitAndLossBean> lAhlist = objCostOfSales.getlAccountHeadLevelList();
	        	for(ProfitAndLossBean objAhlist :lAhlist){
	        		ProfitAndLossBean objProfitAndLossBeanTemp = new ProfitAndLossBean();
	        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
	        		objProfitAndLossBeanTemp.setAccountHeadName(sAcctCodeName);
	        		objProfitAndLossBeanTemp.setAmount(objAhlist.getAmount());
	        		lAdminExpenseList.add(objProfitAndLossBeanTemp);
	        	}
	        	
	        }
	        
	    }
		objProfitLossResultBean.setlAdminExpense(lAdminExpenseList);
    	objProfitLossResultBean.setdAdminExpense(dAdminExpense);
    	
    	it = hmProfitLossMap.entrySet().iterator();
		double dOtherExpense=0.0;	
		List<ProfitAndLossBean> lOtherExpenseList = new ArrayList<>();
		while (it.hasNext()) {
	        @SuppressWarnings("unchecked")
			Map.Entry<String, ProfitAndLossBean> hmRow = it.next();
	        //System.out.println(hmRow.getKey() + " = " + hmRow.getValue());
	        
	        if((hmRow.getKey()).startsWith("80")){
	        	ProfitAndLossBean objCostOfSales =  hmRow.getValue();
	        	dOtherExpense += objCostOfSales.getGroupAmount();
	        	
	        	List<ProfitAndLossBean> lAhlist = objCostOfSales.getlAccountHeadLevelList();
	        	for(ProfitAndLossBean objAhlist :lAhlist){
	        		ProfitAndLossBean objProfitAndLossBeanTemp = new ProfitAndLossBean();
	        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
	        		objProfitAndLossBeanTemp.setAccountHeadName(sAcctCodeName);
	        		objProfitAndLossBeanTemp.setAmount(objAhlist.getAmount());
	        		lOtherExpenseList.add(objProfitAndLossBeanTemp);
	        	}
	        	
	        }
	        
	    }
		objProfitLossResultBean.setlOtherExpense(lOtherExpenseList);
    	objProfitLossResultBean.setdOtherExpense(dOtherExpense);
    	
    	it = hmProfitLossMap.entrySet().iterator();
		double dFinanceCost=0.0;	
		List<ProfitAndLossBean> lFinanceCostList = new ArrayList<>();
		while (it.hasNext()) {
	        @SuppressWarnings("unchecked")
			Map.Entry<String, ProfitAndLossBean> hmRow = it.next();
	        //System.out.println(hmRow.getKey() + " = " + hmRow.getValue());
	        
	        if((hmRow.getKey()).startsWith("90")){
	        	ProfitAndLossBean objCostOfSales =  hmRow.getValue();
	        	dFinanceCost += objCostOfSales.getGroupAmount();
	        	
	        	List<ProfitAndLossBean> lAhlist = objCostOfSales.getlAccountHeadLevelList();
	        	for(ProfitAndLossBean objAhlist :lAhlist){
	        		ProfitAndLossBean objProfitAndLossBeanTemp = new ProfitAndLossBean();
	        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
	        		objProfitAndLossBeanTemp.setAccountHeadName(sAcctCodeName);
	        		objProfitAndLossBeanTemp.setAmount(objAhlist.getAmount());
	        		lFinanceCostList.add(objProfitAndLossBeanTemp);
	        	}
	        	
	        }
	        
	    }
		objProfitLossResultBean.setlFinanceCost(lFinanceCostList);
    	objProfitLossResultBean.setdFinanceCost(dFinanceCost);

		return objProfitLossResultBean;
	}

	@Override
	public ProfitLossResultBean generatePLReportNewAed(ProfitAndLossBean objProfitAndLossBean) {
		Map<String,ProfitAndLossBean> hmProfitLossMap = objProfitAndLossDao.getProfitLossReportListAed(objProfitAndLossBean);

		ProfitLossResultBean objProfitLossResultBean = new ProfitLossResultBean();

		Iterator<Entry<String, ProfitAndLossBean>> it = hmProfitLossMap.entrySet().iterator();

		it = hmProfitLossMap.entrySet().iterator();
		double dSalesRevenueTotal=0.0;
		List<ProfitAndLossBean> lSalesRevenueList = new ArrayList<>();
		while (it.hasNext()) {
	        @SuppressWarnings("unchecked")
			Map.Entry<String, ProfitAndLossBean> hmRow = it.next();

	        if((hmRow.getKey()).startsWith("40")){
	        	ProfitAndLossBean objSalesRevenue =  hmRow.getValue();
	        	dSalesRevenueTotal += objSalesRevenue.getGroupAmount();

	        	List<ProfitAndLossBean> lAhlist = objSalesRevenue.getlAccountHeadLevelList();
	        	for(ProfitAndLossBean objAhlist :lAhlist){
	        		ProfitAndLossBean objProfitAndLossBeanTemp = new ProfitAndLossBean();
	        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
	        		objProfitAndLossBeanTemp.setAccountHeadName(sAcctCodeName);
	        		objProfitAndLossBeanTemp.setAmount(objAhlist.getAmount());
	        		lSalesRevenueList.add(objProfitAndLossBeanTemp);
	        	}

	        }

	    }
		objProfitLossResultBean.setlSalesRevenue(lSalesRevenueList);
    	objProfitLossResultBean.setdSalesRevenueTotal(dSalesRevenueTotal);


    	it = hmProfitLossMap.entrySet().iterator();
		double dCostOfSalesTotal=0.0;
		List<ProfitAndLossBean> lCostOfSalesList = new ArrayList<>();
		while (it.hasNext()) {
	        @SuppressWarnings("unchecked")
			Map.Entry<String, ProfitAndLossBean> hmRow = it.next();

	        if((hmRow.getKey()).startsWith("50")){
	        	ProfitAndLossBean objCostOfSales =  hmRow.getValue();
	        	dCostOfSalesTotal += objCostOfSales.getGroupAmount();

	        	List<ProfitAndLossBean> lAhlist = objCostOfSales.getlAccountHeadLevelList();
	        	for(ProfitAndLossBean objAhlist :lAhlist){
	        		ProfitAndLossBean objProfitAndLossBeanTemp = new ProfitAndLossBean();
	        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
	        		objProfitAndLossBeanTemp.setAccountHeadName(sAcctCodeName);
	        		objProfitAndLossBeanTemp.setAmount(objAhlist.getAmount());
	        		lCostOfSalesList.add(objProfitAndLossBeanTemp);
	        	}

	        }

	    }
		objProfitLossResultBean.setlCostOfSales(lCostOfSalesList);
    	objProfitLossResultBean.setdCostOfSalesTotal(dCostOfSalesTotal);

    	it = hmProfitLossMap.entrySet().iterator();
		double dOtherIncome=0.0;
		List<ProfitAndLossBean> lOtherIncomeList = new ArrayList<>();
		while (it.hasNext()) {
	        @SuppressWarnings("unchecked")
			Map.Entry<String, ProfitAndLossBean> hmRow = it.next();

	        if((hmRow.getKey()).startsWith("70")){
	        	ProfitAndLossBean objCostOfSales =  hmRow.getValue();
	        	dOtherIncome += objCostOfSales.getGroupAmount();

	        	List<ProfitAndLossBean> lAhlist = objCostOfSales.getlAccountHeadLevelList();
	        	for(ProfitAndLossBean objAhlist :lAhlist){
	        		ProfitAndLossBean objProfitAndLossBeanTemp = new ProfitAndLossBean();
	        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
	        		objProfitAndLossBeanTemp.setAccountHeadName(sAcctCodeName);
	        		objProfitAndLossBeanTemp.setAmount(objAhlist.getAmount());
	        		lOtherIncomeList.add(objProfitAndLossBeanTemp);
	        	}

	        }

	    }
		objProfitLossResultBean.setlOtherIncome(lOtherIncomeList);
    	objProfitLossResultBean.setdOtherIncome(dOtherIncome);

    	it = hmProfitLossMap.entrySet().iterator();
		double dAdminExpense=0.0;
		List<ProfitAndLossBean> lAdminExpenseList = new ArrayList<>();
		while (it.hasNext()) {
	        @SuppressWarnings("unchecked")
			Map.Entry<String, ProfitAndLossBean> hmRow = it.next();

	        if((hmRow.getKey()).startsWith("60")){
	        	ProfitAndLossBean objCostOfSales =  hmRow.getValue();
	        	dAdminExpense += objCostOfSales.getGroupAmount();

	        	List<ProfitAndLossBean> lAhlist = objCostOfSales.getlAccountHeadLevelList();
	        	for(ProfitAndLossBean objAhlist :lAhlist){
	        		ProfitAndLossBean objProfitAndLossBeanTemp = new ProfitAndLossBean();
	        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
	        		objProfitAndLossBeanTemp.setAccountHeadName(sAcctCodeName);
	        		objProfitAndLossBeanTemp.setAmount(objAhlist.getAmount());
	        		lAdminExpenseList.add(objProfitAndLossBeanTemp);
	        	}

	        }

	    }
		objProfitLossResultBean.setlAdminExpense(lAdminExpenseList);
    	objProfitLossResultBean.setdAdminExpense(dAdminExpense);

    	it = hmProfitLossMap.entrySet().iterator();
		double dOtherExpense=0.0;
		List<ProfitAndLossBean> lOtherExpenseList = new ArrayList<>();
		while (it.hasNext()) {
	        @SuppressWarnings("unchecked")
			Map.Entry<String, ProfitAndLossBean> hmRow = it.next();

	        if((hmRow.getKey()).startsWith("80")){
	        	ProfitAndLossBean objCostOfSales =  hmRow.getValue();
	        	dOtherExpense += objCostOfSales.getGroupAmount();

	        	List<ProfitAndLossBean> lAhlist = objCostOfSales.getlAccountHeadLevelList();
	        	for(ProfitAndLossBean objAhlist :lAhlist){
	        		ProfitAndLossBean objProfitAndLossBeanTemp = new ProfitAndLossBean();
	        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
	        		objProfitAndLossBeanTemp.setAccountHeadName(sAcctCodeName);
	        		objProfitAndLossBeanTemp.setAmount(objAhlist.getAmount());
	        		lOtherExpenseList.add(objProfitAndLossBeanTemp);
	        	}

	        }

	    }
		objProfitLossResultBean.setlOtherExpense(lOtherExpenseList);
    	objProfitLossResultBean.setdOtherExpense(dOtherExpense);

    	it = hmProfitLossMap.entrySet().iterator();
		double dFinanceCost=0.0;
		List<ProfitAndLossBean> lFinanceCostList = new ArrayList<>();
		while (it.hasNext()) {
	        @SuppressWarnings("unchecked")
			Map.Entry<String, ProfitAndLossBean> hmRow = it.next();

	        if((hmRow.getKey()).startsWith("90")){
	        	ProfitAndLossBean objCostOfSales =  hmRow.getValue();
	        	dFinanceCost += objCostOfSales.getGroupAmount();

	        	List<ProfitAndLossBean> lAhlist = objCostOfSales.getlAccountHeadLevelList();
	        	for(ProfitAndLossBean objAhlist :lAhlist){
	        		ProfitAndLossBean objProfitAndLossBeanTemp = new ProfitAndLossBean();
	        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
	        		objProfitAndLossBeanTemp.setAccountHeadName(sAcctCodeName);
	        		objProfitAndLossBeanTemp.setAmount(objAhlist.getAmount());
	        		lFinanceCostList.add(objProfitAndLossBeanTemp);
	        	}

	        }

	    }
		objProfitLossResultBean.setlFinanceCost(lFinanceCostList);
    	objProfitLossResultBean.setdFinanceCost(dFinanceCost);

		return objProfitLossResultBean;
	}

	@Override
	public boolean exportPLExcel(String sFilePath, ProfitAndLossBean objProfitAndLossBean) {

		Map<String,ProfitAndLossBean> hmProfitLossMap = objProfitAndLossDao.getProfitLossReportList(objProfitAndLossBean);
		
		List<ProfitAndLossBean> PLreportspl = objProfitAndLossDao.getReportPL(objProfitAndLossBean);
		String Formcode = "F0020";
		String Exporttype=".xls";
		String ExportName="ProfitAndLoss";
		
		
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
			HSSFCellStyle my_style2 = workbook.createCellStyle();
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

			HSSFCellStyle my_style3 = workbook.createCellStyle();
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
			
			HSSFCellStyle my_style4 = workbook.createCellStyle();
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
			
			HSSFCellStyle my_style5 = workbook.createCellStyle();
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
            DataFormat format = workbook.createDataFormat();
   // Clone my_style3 and add number formatting
            HSSFCellStyle numberStyle = workbook.createCellStyle();
            numberStyle.cloneStyleFrom(my_style3); // Copy existing style
            numberStyle.setDataFormat(format.getFormat("#,##0.00"));
            
            HSSFCellStyle mainNumberFormat = workbook.createCellStyle();
            mainNumberFormat.cloneStyleFrom(my_style); // Copy existing style
            mainNumberFormat.setDataFormat(format.getFormat("#,##0.00"));

            // Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Profit and Loss");

            HSSFSheet excelSheet2 = workbook.createSheet("Protected Sheet");
			
			excelSheet2.protectSheet("password");
			
			workbook.setSheetHidden(workbook.getSheetIndex(excelSheet2), HSSFWorkbook.SHEET_STATE_HIDDEN);
			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			//setExcelHeader(excelSheet, my_style1);
			 setExcelHeader1(excelSheet, excelSheet2, my_style1, objProfitAndLossBean);
			// set Data
			setExcelRows(excelSheet, hmProfitLossMap,mainNumberFormat,my_style1, numberStyle, numberStyle,my_style4,numberStyle,PLreportspl,objProfitAndLossBean);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			for (int i = 0; i < 15; i++) {
				excelSheet2.autoSizeColumn(i);
			}
			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			try {
				ProfitAndLossBean beanLog = new ProfitAndLossBean();
				auditLogDao.auditLogForInsertList(beanLog,"F0020","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	private void setExcelHeader1(HSSFSheet excelSheet, HSSFSheet excelSheet2, HSSFCellStyle my_style1, ProfitAndLossBean objProfitAndLossBean) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);
			String companyCodes[] = objProfitAndLossBean.getCompany().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}

			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
			// Third Sheet

			Row row1 = excelSheet2.createRow((short) 2);
			row1.setHeight((short) 350);

			Cell cellOne = row1.createCell(2);
			cellOne.setCellStyle(my_style1);
			cellOne.setCellValue("FROM DATE");

			Cell cellTwo = row1.createCell(3);
			cellTwo.setCellStyle(my_style1);
			cellTwo.setCellValue(objProfitAndLossBean.getFromDate().trim());

			Row row2 = excelSheet2.createRow((short) 3);
			row2.setHeight((short) 350);

			Cell cellThree = row2.createCell(2);
			cellThree.setCellStyle(my_style1);
			cellThree.setCellValue("TO DATE");

			Cell cellFour = row2.createCell(3);
			cellFour.setCellStyle(my_style1);
			cellFour.setCellValue(objProfitAndLossBean.getToDate().trim());

			Row row3 = excelSheet2.createRow((short) 4);
			row3.setHeight((short) 350);

			Cell cellFive = row3.createCell(2);
			cellFive.setCellStyle(my_style1);
			cellFive.setCellValue("COMPANY");

			Cell cellSix = row3.createCell(3);
			cellSix.setCellStyle(my_style1);
			cellSix.setCellValue(companyName.trim());

			Row row4 = excelSheet2.createRow((short) 5);
			row4.setHeight((short) 350);

			Cell cellSeven = row4.createCell(2);
			cellSeven.setCellStyle(my_style1);
			cellSeven.setCellValue("DOWNLOADED USER");

			Cell cellEight = row4.createCell(3);
			cellEight.setCellStyle(my_style1);
			cellEight.setCellValue(userDetails.getUserId().trim() + "-" + userDetails.getUsername().trim());

			Row row5 = excelSheet2.createRow((short) 6);
			row5.setHeight((short) 350);

			Cell cellNine = row5.createCell(2);
			cellNine.setCellStyle(my_style1);
			cellNine.setCellValue("EXPORTED TIME");

			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
			LocalDateTime now = LocalDateTime.now();

			Cell cellTen = row5.createCell(3);
			cellTen.setCellStyle(my_style1);
			cellTen.setCellValue(dtf.format(now));
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 1));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Profit and Loss");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Sl #");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Group Head");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Sub Group Account");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Account head");

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Debit");

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Credit");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, Map<String, ProfitAndLossBean> hmProfitLossMap, HSSFCellStyle my_style,HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3, HSSFCellStyle my_style4,HSSFCellStyle my_style5,List<ProfitAndLossBean> PLreportspl, ProfitAndLossBean objProfitAndLossBean) {
		int record = 3, sno = 1;
		int firstRow = 0, firstSgRow = 0, firstAhRow = 0;
		int lastRow = 0;
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String companyList = objProfitAndLossBean.getCompany();
			Iterator<Entry<String, ProfitAndLossBean>> it = hmProfitLossMap.entrySet().iterator();
			
			String companyCodes[] = objProfitAndLossBean.getCompany().split(",");
			String compCode = "";
			if (companyCodes.length > 1) {
				for (int i = 0; i < companyCodes.length; i++) {
					if (compCode == "") {
						compCode = "'" + companyCodes[i] + "'";
					} else {
						compCode += "," + "'" + companyCodes[i] + "'";
					}
				}
			} else {
				for (int i = 0; i < companyCodes.length; i++) {
					compCode = "'" + companyCodes[i] + "'";
				}
			}
			
			String companyName = jdbcTemplate.queryForObject(
					"select string_agg(company_code||'-'||short_name,',') as companyName from company_master where company_code in (" + compCode.trim() + ") ", String.class);
			// Row 2 Empty row
			Row row2 = excelSheet.createRow((short) 2);
			row2.setHeight((short) 350);
			
			
			// Row 3
			Row row3 = excelSheet.createRow((short) 3);
			row3.setHeight((short) 350);
			Cell cell30 = row3.createCell(0);
			cell30.setCellStyle(my_style);
			cell30.setCellValue("Particulars");
			Cell cell31 = row3.createCell(1);
			cell31.setCellStyle(my_style);
			Cell cell32 = row3.createCell(2);
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				cell32.setCellStyle(my_style);
			}
			
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				cell31.setCellValue("Amount(MYR)");
				cell32.setCellValue("Amount(USD)");
			}else{
				cell31.setCellValue("Amount(USD)");	
			}
			
			/*Cell cell32 = row3.createCell(2);
			cell32.setCellStyle(my_style);
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029")) {
				cell31.setCellValue("Converted Amount(USD)");
			}*/
			
			
			// Row 4 Empty row
			Row row4 = excelSheet.createRow((short) 4);
			row4.setHeight((short) 350);
			
			
			// Row for Sales (Revenue) - ( A )
			Row row5 = excelSheet.createRow((short) 5);
			row5.setHeight((short) 350);
			
			Cell cell50 = row5.createCell(0);
			cell50.setCellStyle(my_style3);
			cell50.setCellValue("Sales (Revenue) - ( A )");
			
			Cell cell51 = row5.createCell(1);
			cell51.setCellStyle(my_style2);
			
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029")) {
			Cell cell52 = row5.createCell(2);
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				cell52.setCellStyle(my_style2);
			}
			int counter=6;
			it = hmProfitLossMap.entrySet().iterator();
			double dSalesRevenueTotal=0.0,dCostOfSales=0.0,dSalesRevenueTotal1=0.0,dCostOfSales1=0.0;		
			while (it.hasNext()) {
		        @SuppressWarnings("unchecked")
				Map.Entry<String, ProfitAndLossBean> hmRow = it.next();
		        //System.out.println(hmRow.getKey() + " = " + hmRow.getValue());
		        
		        if((hmRow.getKey()).startsWith("40")){
		        	ProfitAndLossBean objVesselEquipBean =  hmRow.getValue();
		        	dSalesRevenueTotal += objVesselEquipBean.getGroupAmount();
		        	
		        	//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
		        	//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
		        	if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
		        		dSalesRevenueTotal1 += objVesselEquipBean.getGroupAmount1();
		        	}
		        	System.out.println("dSalesRevenueTotal - " + dSalesRevenueTotal);
		        	System.out.println("dSalesRevenueTotal1 - " + dSalesRevenueTotal1);

		        	List<ProfitAndLossBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
		        	for(ProfitAndLossBean objAhlist :lAhlist){
		        		Row rowAH = excelSheet.createRow((short) counter++);
		        		rowAH.setHeight((short) 350);
		        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
		        		
		        		Cell cellAH0 = rowAH.createCell(0);
		        		cellAH0.setCellStyle(my_style4);
		        		cellAH0.setCellValue(sAcctCodeName);
		        		
		        		Cell cellAH1 = rowAH.createCell(1);
		        		cellAH1.setCellStyle(my_style5);
		        		cellAH1.setCellValue(objAhlist.getAmount());
		        		//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
		        		//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
		        		if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
			        		Cell cellAH2 = rowAH.createCell(2);
			        		cellAH2.setCellStyle(my_style5);
			        		cellAH2.setCellValue(objAhlist.getAmount1());
		        		}
		        	}
		        	
		        }
		        
		    }
			cell51.setCellValue(dSalesRevenueTotal);
			//System.out.print("dSalesRevenueTotal: " +dSalesRevenueTotal);
			System.out.print("dSalesRevenueTotal1: " +dSalesRevenueTotal1);
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				cell52.setCellValue(dSalesRevenueTotal1);
				
			}
			
			// Row 6 Empty row
			Row row6 = excelSheet.createRow((short) counter++);
			row6.setHeight((short) 350);
			
			double depreciationAmt = 0,depreciationAmt1 =0;
			// Row for Cost of Sales - ( B )
			Row row7 = excelSheet.createRow((short) counter++);
			row7.setHeight((short) 350);
			
			Cell cell70 = row7.createCell(0);
			cell70.setCellStyle(my_style3);
			cell70.setCellValue("Cost of Sales - ( B )");
			
			Cell cell71 = row7.createCell(1);
			cell71.setCellStyle(my_style2);
			
			Cell cell72 = row7.createCell(2);
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				cell72.setCellStyle(my_style2);
			}
			
			it = hmProfitLossMap.entrySet().iterator();
			
			while (it.hasNext()) {
		        @SuppressWarnings("unchecked")
				Map.Entry<String, ProfitAndLossBean> hmRow = it.next();
		        //System.out.println(hmRow.getKey() + " = " + hmRow.getValue());
		        
		        if((hmRow.getKey()).startsWith("50")){
		        	ProfitAndLossBean objVesselEquipBean =  hmRow.getValue();
		        	dCostOfSales += objVesselEquipBean.getGroupAmount();
		        	
		        	//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
		        	//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
		        	if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
		        		dCostOfSales1 += objVesselEquipBean.getGroupAmount1();
		        	}
		        	List<ProfitAndLossBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
		        	for(ProfitAndLossBean objAhlist :lAhlist){
		        		Row rowAH = excelSheet.createRow((short) counter++);
		        		rowAH.setHeight((short) 350);
		        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
		        		
		        		Cell cellAH0 = rowAH.createCell(0);
		        		cellAH0.setCellStyle(my_style4);
		        		cellAH0.setCellValue(sAcctCodeName);
		        		
		        		Cell cellAH1 = rowAH.createCell(1);
		        		cellAH1.setCellStyle(my_style5);
		        		cellAH1.setCellValue(objAhlist.getAmount());
		        		
		        		//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
		        		//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
		        		if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
			        		Cell cellAH2 = rowAH.createCell(2);
			        		cellAH2.setCellStyle(my_style5);
			        		cellAH2.setCellValue(objAhlist.getAmount1());
		        		}
		        		
		        		if(objAhlist.getAccountHeadCode().equals("50050001") || objAhlist.getAccountHeadCode().equals("50050004")){
		        			depreciationAmt += objAhlist.getAmount();
		        		}
		        		//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
		        		//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
		        		if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
		        			if(objAhlist.getAccountHeadCode().equals("50050001") || objAhlist.getAccountHeadCode().equals("50050004")){
			        			depreciationAmt1 += objAhlist.getAmount1();
			        		}
		        		}
		        		
		        	}
		        	
		        }
		        
		    }
			cell71.setCellValue(dCostOfSales);
			
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				cell72.setCellValue(dCostOfSales1);
			}
			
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
			cell91.setCellValue(dSalesRevenueTotal+dCostOfSales);
			
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				Cell cell92 = row9.createCell(2);
				cell92.setCellStyle(my_style);
				cell92.setCellValue(dSalesRevenueTotal1+dCostOfSales1);
			}
			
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
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				cell112.setCellStyle(my_style2);
			}
			
			it = hmProfitLossMap.entrySet().iterator();
			double dOtherIncome=0.0,dAdminExpense=0.0,dotherExpense=0.0,dFinanceCost=0.0;
			double dOtherIncome1=0.0,dAdminExpense1=0.0,dotherExpense1=0.0,dFinanceCost1=0.0;
			while (it.hasNext()) {
		        @SuppressWarnings("unchecked")
				Map.Entry<String, ProfitAndLossBean> hmRow = it.next();
		        //System.out.println(hmRow.getKey() + " = " + hmRow.getValue());
		        
		        if((hmRow.getKey()).startsWith("70")){
		        	ProfitAndLossBean objVesselEquipBean =  hmRow.getValue();
		        	dOtherIncome += objVesselEquipBean.getGroupAmount();
		        	//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
		        	//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
		        	if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
		        		dOtherIncome1 += objVesselEquipBean.getGroupAmount1();
		        	}
		        	List<ProfitAndLossBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
		        	for(ProfitAndLossBean objAhlist :lAhlist){
		        		Row rowAH = excelSheet.createRow((short) counter++);
		        		rowAH.setHeight((short) 350);
		        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
		        		
		        		Cell cellAH0 = rowAH.createCell(0);
		        		cellAH0.setCellStyle(my_style4);
		        		cellAH0.setCellValue(sAcctCodeName);
		        		
		        		Cell cellAH1 = rowAH.createCell(1);
		        		cellAH1.setCellStyle(my_style5);
		        		cellAH1.setCellValue(objAhlist.getAmount());
		        		
		        		//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
		        		//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
		        		if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
			        		Cell cellAH2 = rowAH.createCell(2);
			        		cellAH2.setCellStyle(my_style5);
			        		cellAH2.setCellValue(objAhlist.getAmount1());
		        		}
		        	}
		        	
		        }
		        
		    }
			cell111.setCellValue(dOtherIncome);
			
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				cell112.setCellValue(dOtherIncome1);
			}
			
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
			
			Cell cell132 = row13.createCell(2);
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				cell132.setCellStyle(my_style2);
			}
			
			it = hmProfitLossMap.entrySet().iterator();
			double aeDepreciationAmt = 0, aeDepreciationAmt1 = 0;
			while (it.hasNext()) {
		        @SuppressWarnings("unchecked")
				Map.Entry<String, ProfitAndLossBean> hmRow = it.next();
		        //System.out.println(hmRow.getKey() + " = " + hmRow.getValue());
		        
		        if((hmRow.getKey()).startsWith("60")){
		        	ProfitAndLossBean objVesselEquipBean =  hmRow.getValue();
		        	dAdminExpense += objVesselEquipBean.getGroupAmount();
		        	
		        	//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
		        	//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
		        	if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
		        		dAdminExpense1 += objVesselEquipBean.getGroupAmount1();
		        	}
		        	List<ProfitAndLossBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
		        	for(ProfitAndLossBean objAhlist :lAhlist){
		        		Row rowAH = excelSheet.createRow((short) counter++);
		        		rowAH.setHeight((short) 350);
		        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
		        		
		        		Cell cellAH0 = rowAH.createCell(0);
		        		cellAH0.setCellStyle(my_style4);
		        		cellAH0.setCellValue(sAcctCodeName);
		        		
		        		Cell cellAH1 = rowAH.createCell(1);
		        		cellAH1.setCellStyle(my_style5);
		        		cellAH1.setCellValue(objAhlist.getAmount());
		        		
		        		//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
		        		//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
		        		if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
			        		Cell cellAH2 = rowAH.createCell(2);
			        		cellAH2.setCellStyle(my_style5);
			        		cellAH2.setCellValue(objAhlist.getAmount1());
		        		}
		        		if(objAhlist.getAccountHeadCode().equals("60140001") || objAhlist.getAccountHeadCode().equals("60140002") || objAhlist.getAccountHeadCode().equals("60140003") || objAhlist.getAccountHeadCode().equals("60140004") || objAhlist.getAccountHeadCode().equals("60140005") || objAhlist.getAccountHeadCode().equals("60140006") || objAhlist.getAccountHeadCode().equals("60140007") || objAhlist.getAccountHeadCode().equals("60140008")){
		        			depreciationAmt += objAhlist.getAmount();
		        		}
		        		if(objAhlist.getAccountHeadCode().startsWith("6014")){
		        			aeDepreciationAmt += objAhlist.getAmount();
		        		}
		        		
		        		//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
		        		//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
		        		if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
			        		if(objAhlist.getAccountHeadCode().equals("60140001") || objAhlist.getAccountHeadCode().equals("60140002") || objAhlist.getAccountHeadCode().equals("60140003") || objAhlist.getAccountHeadCode().equals("60140004") || objAhlist.getAccountHeadCode().equals("60140005") || objAhlist.getAccountHeadCode().equals("60140006") || objAhlist.getAccountHeadCode().equals("60140007") || objAhlist.getAccountHeadCode().equals("60140008")){
			        			depreciationAmt1 += objAhlist.getAmount1();
			        		}
		        		}
		        		//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
		        		//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
		        		if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
			        		if(objAhlist.getAccountHeadCode().startsWith("6014")){
			        			aeDepreciationAmt1 += objAhlist.getAmount1();;
			        		}
		        		}
		        	}
		        	
		        }
		        
		    }
			cell131.setCellValue(dAdminExpense);
			
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				cell132.setCellValue(dAdminExpense1);	
			}
						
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
			
			Cell cell152 = row15.createCell(2);
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				cell152.setCellStyle(my_style2);
			}
					
			it = hmProfitLossMap.entrySet().iterator();
			
			while (it.hasNext()) {
		        @SuppressWarnings("unchecked")
				Map.Entry<String, ProfitAndLossBean> hmRow = it.next();
		        //System.out.println(hmRow.getKey() + " = " + hmRow.getValue());
		        
		        if((hmRow.getKey()).startsWith("80")){
		        	ProfitAndLossBean objVesselEquipBean =  hmRow.getValue();
		        	dotherExpense += objVesselEquipBean.getGroupAmount();

		        	//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
		        	//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
		        	if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
		        		dotherExpense1 += objVesselEquipBean.getGroupAmount1();
		        	}
		        	List<ProfitAndLossBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
		        	for(ProfitAndLossBean objAhlist :lAhlist){
		        		Row rowAH = excelSheet.createRow((short) counter++);
		        		rowAH.setHeight((short) 350);
		        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
		        		
		        		Cell cellAH0 = rowAH.createCell(0);
		        		cellAH0.setCellStyle(my_style4);
		        		cellAH0.setCellValue(sAcctCodeName);
		        		
		        		Cell cellAH1 = rowAH.createCell(1);
		        		cellAH1.setCellStyle(my_style5);
		        		cellAH1.setCellValue(objAhlist.getAmount());
		        		
		        		//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
		        		//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
		        		if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
			        		Cell cellAH2 = rowAH.createCell(2);
			        		cellAH2.setCellStyle(my_style5);
			        		cellAH2.setCellValue(objAhlist.getAmount1());
		        		}
		        		}
	        	}
		        	
	        }
		        
			cell151.setCellValue(dotherExpense);
			
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				cell152.setCellValue(dotherExpense1);
			}
			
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
			
			Cell cell162 = row16.createCell(2);
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				cell162.setCellStyle(my_style2);
			}
					
			it = hmProfitLossMap.entrySet().iterator();
			
			double interestCost = 0, interestCost1 = 0;
			while (it.hasNext()) {
		        @SuppressWarnings("unchecked")
				Map.Entry<String, ProfitAndLossBean> hmRow = it.next();
		        //System.out.println(hmRow.getKey() + " = " + hmRow.getValue());
		        
		        if((hmRow.getKey()).startsWith("90")){
		        	ProfitAndLossBean objVesselEquipBean =  hmRow.getValue();
		        	dFinanceCost += objVesselEquipBean.getGroupAmount();
		        	
		        	//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
		        	//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
		        	if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
		        		dFinanceCost1 += objVesselEquipBean.getGroupAmount1();
		        	}
		        	List<ProfitAndLossBean> lAhlist = objVesselEquipBean.getlAccountHeadLevelList();
		        	for(ProfitAndLossBean objAhlist :lAhlist){
		        		Row rowAH = excelSheet.createRow((short) counter++);
		        		rowAH.setHeight((short) 350);
		        		String sAcctCodeName= objAhlist.getAccountHeadCode() + " - "+objAhlist.getAccountHeadName();
		        		
		        		Cell cellAH0 = rowAH.createCell(0);
		        		cellAH0.setCellStyle(my_style4);
		        		cellAH0.setCellValue(sAcctCodeName);
		        		
		        		Cell cellAH1 = rowAH.createCell(1);
		        		cellAH1.setCellStyle(my_style5);
		        		cellAH1.setCellValue(objAhlist.getAmount());
		        		
		        		//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
		        		//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
		        		if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
			        		Cell cellAH2 = rowAH.createCell(2);
			        		cellAH2.setCellStyle(my_style5);
			        		cellAH2.setCellValue(objAhlist.getAmount1());
		        		}
		        		
		        		if(objAhlist.getAccountHeadCode().equals("90000001")){
		        			interestCost = objAhlist.getAmount();
		        		}
		        		//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
		        		//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
		        		if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
		        			if(objAhlist.getAccountHeadCode().equals("90000001")){
			        			interestCost1 = objAhlist.getAmount1();
			        		}
		        		}
		        	}
		        	
		        }
		        
		    }
			cell161.setCellValue(dFinanceCost);
			
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				cell162.setCellValue(dFinanceCost1);
			}
			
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
			cell181.setCellValue(dSalesRevenueTotal+dCostOfSales+dOtherIncome+dAdminExpense+dotherExpense+dFinanceCost);
			
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				Cell cell182 = row18.createCell(2);
				cell182.setCellStyle(my_style);
				cell182.setCellValue(dSalesRevenueTotal1+dCostOfSales1+dOtherIncome1+dAdminExpense1+dotherExpense1+dFinanceCost1);
			}
			
			int checkgroup=5;
			int checkgroup1=5;
			
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				System.out.println("objProfitAndLossBean.getCompany()" +objProfitAndLossBean.getCompany());
				Row myrRow = excelSheet.getRow(checkgroup1);
				Cell myrCell = myrRow.createCell(5);
				myrCell.setCellStyle(my_style3);
				myrCell.setCellValue("");
				Cell mCell = myrRow.createCell(6);
				mCell.setCellStyle(my_style3);
				mCell.setCellValue("MYR");
				Cell pCell = myrRow.createCell(7);
				pCell.setCellStyle(my_style3);
				pCell.setCellValue("MYR k");
			
				Row usdRow = excelSheet.getRow(checkgroup);
				Cell nCell = usdRow.createCell(8);
				nCell.setCellStyle(my_style3);
				nCell.setCellValue("USD");
				Cell vCell = usdRow.createCell(9);
				vCell.setCellStyle(my_style3);
				vCell.setCellValue("USD k");

			}
			else {
				Row usdRow = excelSheet.getRow(checkgroup);
				Cell usdCell = usdRow.createCell(5);
				usdCell.setCellStyle(my_style3);
				usdCell.setCellValue("");
				Cell nCell = usdRow.createCell(6);
				nCell.setCellStyle(my_style3);
				nCell.setCellValue("USD");
				Cell vCell = usdRow.createCell(7);
				vCell.setCellStyle(my_style3);
				vCell.setCellValue("USD k");
				checkgroup++;
			}
					
			checkgroup++;
			
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				checkgroup1++;
			}

			
			NumberFormat nf = NumberFormat.getNumberInstance(Locale.US);
			DecimalFormat d = new DecimalFormat("#");
			
			for (ProfitAndLossBean result : PLreportspl) {
				

					
				Row usdRow6 = excelSheet.getRow(checkgroup);
				
		        	Cell cell12 = usdRow6.createCell(5);
					cell12.setCellStyle(my_style4);
					cell12.setCellValue(result.getGroupname());
					
					Cell cell123 = usdRow6.createCell(6);
					cell123.setCellStyle(my_style4);
					cell123.setCellValue(result.getAmount());
					
					Cell cell1234 = usdRow6.createCell(7);
					cell1234.setCellStyle(my_style4);
					cell1234.setCellValue(nf.format(Math.round(result.getAmount()/1000)));
                    checkgroup++;
				}
			
			//if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033")) {
			//if (companyList != null && (Arrays.asList(companyList.split(",")).contains("C0029") || Arrays.asList(companyList.split(",")).contains("C0033"))) {
			if(objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0033") || objProfitAndLossBean.getCompany().equalsIgnoreCase("C0029,C0033")) {
				for (ProfitAndLossBean result1 : PLreportspl) {
					
	
					
					Row usdRow6 = excelSheet.getRow(checkgroup1);
					
			        	/*Cell cell13 = usdRow6.createCell(8);
			        	cell13.setCellStyle(my_style4);
			        	cell13.setCellValue(result1.getGroupname());*/
						
						Cell cell133 = usdRow6.createCell(8);
						cell133.setCellStyle(my_style4);
						cell133.setCellValue(result1.getAmount1());
						
						Cell cell1334 = usdRow6.createCell(9);
						cell1334.setCellStyle(my_style4);
						cell1334.setCellValue(nf.format(Math.round(result1.getAmount1()/1000)));
	                    checkgroup1++;
					}
			}
		
			// ADDITIONAL CHANGES
			
						counter = counter + 2;

						Row row21 = excelSheet.createRow((short) counter++);
						row21.setHeight((short) 350);

						Cell cellOne = row21.createCell(2);
						cellOne.setCellStyle(my_style1);
						cellOne.setCellValue("FROM DATE");

						Cell cellTwo = row21.createCell(3);
						cellTwo.setCellStyle(my_style1);
						cellTwo.setCellValue(objProfitAndLossBean.getFromDate().trim());

						Row row22 = excelSheet.createRow((short) counter++);
						row22.setHeight((short) 350);

						Cell cellThree = row22.createCell(2);
						cellThree.setCellStyle(my_style1);
						cellThree.setCellValue("TO DATE");

						Cell cellFour = row22.createCell(3);
						cellFour.setCellStyle(my_style1);
						cellFour.setCellValue(objProfitAndLossBean.getToDate().trim());

						Row row23 = excelSheet.createRow((short) counter++);
						row23.setHeight((short) 350);

						Cell cellFive = row23.createCell(2);
						cellFive.setCellStyle(my_style1);
						cellFive.setCellValue("COMPANY");

						Cell cellSix = row23.createCell(3);
						cellSix.setCellStyle(my_style1);
						cellSix.setCellValue(companyName.trim());
						
						Row row24 = excelSheet.createRow((short) record++);
						row24.setHeight((short) 350);

						Cell cellSeven = row24.createCell(2);
						cellSeven.setCellStyle(my_style1);
						cellSeven.setCellValue("DATE TAKEN");

						DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
						LocalDateTime now = LocalDateTime.now();

						Cell cellEight = row24.createCell(3);
						cellEight.setCellStyle(my_style1);
						cellEight.setCellValue(dtf.format(now));
						
						
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/ProfitAndLoss.xls";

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
			url = path + "/ProfitAndLoss.xls";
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
	public String exportExcelVoyage(String sFilePath, ProfitAndLossBean bean) 
	{
	     String timeStamp = new java.text.SimpleDateFormat("dd_MMM_yyyy_HH_mm").format(new java.util.Date());
	        // FINAL file name
	      
		String Formcode = "F0020";
		String Exporttype=".xls";
		String ExportName="ProfitAndLoss-Voyage"+ "-" + timeStamp + Exporttype;
		
		HSSFWorkbook workbook = new HSSFWorkbook();
		 
		HSSFSheet plVoyage = workbook.createSheet("P&L Voyage");
		HSSFSheet voyProfReport = workbook.createSheet("Voyage Profitability Report");
		
	try {
		
//		Design for plVoyage
		setpandlVoyageTopHead(workbook,plVoyage,bean);
		setpandlVoyageValues(workbook,plVoyage,bean);

//		Design for voyProfReport
		setvoyProfReportTopHead(workbook,voyProfReport,bean);
        List<ProfitAndLossBean> voyProfRes = objProfitAndLossDao.exportExcelVoyage(bean);
		setVoyProfReportValues(workbook, voyProfReport, bean,voyProfRes);
		setVoyProfReportFooter(workbook, voyProfReport, bean ,voyProfRes);

//		zzz
		FileOutputStream fileOut = new FileOutputStream(sFilePath+"/"+ExportName);
		
        workbook.write(fileOut);
        fileOut.close();
	}catch (Exception e) 
	{
		e.printStackTrace();
		return e.getMessage();
		
	}
	

		
		return ExportName;
	}
	
	private void setpandlVoyageTopHead(HSSFWorkbook workbook, HSSFSheet plVoyage,ProfitAndLossBean bean) {
	    try {
	        // Create white style for clearing cells (except first column)
	        HSSFCellStyle whiteStyle = workbook.createCellStyle();
	        whiteStyle.setFillForegroundColor(HSSFColor.WHITE.index);
	        whiteStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
	        whiteStyle.setBorderTop(HSSFCellStyle.BORDER_NONE);
	        whiteStyle.setBorderBottom(HSSFCellStyle.BORDER_NONE);
	        whiteStyle.setBorderLeft(HSSFCellStyle.BORDER_NONE);
	        whiteStyle.setBorderRight(HSSFCellStyle.BORDER_NONE);

	        // Clear rows 0-4, skipping first column
	        for (int rowIndex = 0; rowIndex <= 4; rowIndex++) {
	            Row row = plVoyage.getRow(rowIndex) != null ? plVoyage.getRow(rowIndex) : plVoyage.createRow(rowIndex);
	            for (int colIndex = 1; colIndex < 29; colIndex++) {
	                Cell cell = row.getCell(colIndex) != null ? row.getCell(colIndex) : row.createCell(colIndex);
	                cell.setCellStyle(whiteStyle);
	                cell.setCellValue("");
	            }
	        }

	        // Title style
	        HSSFFont titleFont = workbook.createFont();
	        titleFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
	        titleFont.setFontHeightInPoints((short) 14);

	        HSSFCellStyle titleStyle = workbook.createCellStyle();
	        titleStyle.setFont(titleFont);
	        titleStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
	        titleStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
	     // Merge title and company cells across B..H (1..7)
	        plVoyage.addMergedRegion(new CellRangeAddress(0, 0, 1, 2));
	        plVoyage.addMergedRegion(new CellRangeAddress(1, 1, 1, 2));
	        for (int col = 1; col <= 2; col++) {
	            plVoyage.setColumnWidth(col, 7000);
	        }

	        // Row 0: Main title
	        Row row0 = plVoyage.getRow(0);
	        row0.setHeightInPoints(24);
	        Cell titleCell = row0.createCell(1); // Column B
	        titleCell.setCellValue("Voyage P&L");
	        titleCell.setCellStyle(titleStyle);

	        // Row 1: Company name
	        HSSFFont companyFont = workbook.createFont();
	        companyFont.setColor(HSSFColor.RED.index);
	        companyFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
	        companyFont.setFontHeightInPoints((short) 12);

	        HSSFCellStyle companyStyle = workbook.createCellStyle();
	        companyStyle.setFont(companyFont);
	        companyStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
	        companyStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);

	        Row row1 = plVoyage.getRow(1);
	        row1.setHeightInPoints(18);
	        Cell companyCell = row1.createCell(1); // Column B
	        companyCell.setCellValue("MARSALINER");
	        companyCell.setCellStyle(companyStyle);
	        
	      

	    

	        // Row 2: Empty (for spacing)
	        Row row2 = plVoyage.getRow(2);
	        row2.setHeightInPoints(12);
	        // Smaller height for spacing row

	        // Row 3: USD label
	        HSSFFont usdFont = workbook.createFont();
	        usdFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
	        usdFont.setFontHeightInPoints((short) 11);
	        
	        HSSFCellStyle usdStyle = workbook.createCellStyle();
	        usdStyle.setFont(usdFont);
	        usdStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
	        usdStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
	        
	        Row row3 = plVoyage.getRow(3);
	        row3.setHeightInPoints(18);
	        Cell usdCell = row3.createCell(2); 
	        usdCell.setCellValue("USD");
	        usdCell.setCellStyle(usdStyle);

	        HSSFFont noteFont = workbook.createFont();
	        noteFont.setColor(HSSFColor.ORANGE.index);
	        noteFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
	        noteFont.setFontHeightInPoints((short) 10);

	        HSSFCellStyle noteStyle = workbook.createCellStyle();
	        noteStyle.setFont(noteFont);
	        noteStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
	        noteStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

//	        Cell noteCell = row0.createCell(6); 
//	        //noteCell.setCellValue("Note: Pls incorporate from 1st Voyage effective from 1 Nov'24");
//	        noteCell.setCellStyle(noteStyle);
	        Cell dateCell = row1.createCell(3); // Column C
	        dateCell.setCellValue(bean.getFromDate() + "  to  " + bean.getToDate());
	        dateCell.setCellStyle(noteStyle);
	        
	        // Merge C..F so the text doesn't hide
	        plVoyage.addMergedRegion(new CellRangeAddress(1, 1, 3, 4));

	        HSSFCellStyle boldHeaderStyle = workbook.createCellStyle();
	        HSSFFont headerFont = workbook.createFont();
	        headerFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
	        boldHeaderStyle.setFont(headerFont);
	        boldHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
	        boldHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	        boldHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	        boldHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
	        boldHeaderStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
	        boldHeaderStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
	        boldHeaderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
	        boldHeaderStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
	        boldHeaderStyle.setWrapText(true);

	        Row row4 = plVoyage.getRow(4);
	        row4.setHeightInPoints(38);
	       

	        HSSFCellStyle normalHeaderStyle = workbook.createCellStyle();
	        HSSFFont normalFont = workbook.createFont();
	        normalHeaderStyle.setFont(normalFont);
	        normalHeaderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
	        normalHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
	        normalHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	        normalHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	        normalHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
	        normalHeaderStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
	        normalHeaderStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
	        normalHeaderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
	        normalHeaderStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
	        normalHeaderStyle.setWrapText(true);

	        String[] headers = {
	            "S#", "VESSEL", "SERVICE", "VOYAGE", "ROUTE", 
	            "START DATE", "END DATE", "Freights", "Intermediate Transport", 
	            "Hire Revenue", "Bunker Revenue", "Port Revenues", "Other Revenues", 
	            "Total Revenue", "Wages & Salaries", "Hire Expenses", "Bunker Expenses", 
	            "Port Expense", "Canal and Transits", "Stevedore", "Survey", 
	            "Freights & T/S", "Intermediate Transport", "Insurance", 
	            "Cargo Operations Expenses", "Other Expenses", "Total Costs", "P&L"
	        };

	        // List of headers that should be normal (not bold)
	        Set<String> normalHeaders = new HashSet<>(Arrays.asList(
	            "Freights", "Intermediate Transport", "Hire Revenue", "Bunker Revenue", 
	            "Port Revenues", "Other Revenues", "Wages & Salaries", "Hire Expenses", 
	            "Bunker Expenses", "Port Expense", "Canal and Transits", "Stevedore", 
	            "Survey", "Freights & T/S", "Intermediate Transport", "Insurance", 
	            "Cargo Operations Expenses", "Other Expenses"
	        ));

	        // Write headers starting from column B (index 1)
	        for (int i = 0; i < headers.length; i++) {
	            Cell cell = row4.createCell(i + 1);
	            cell.setCellValue(headers[i]);
	            
	            // Apply appropriate style based on header text
	            if (normalHeaders.contains(headers[i])) {
	                cell.setCellStyle(normalHeaderStyle);
	            } else {
	                cell.setCellStyle(boldHeaderStyle);
	            }
	            
	            switch(i) {
	                case 0:  plVoyage.setColumnWidth(i+1, 1200); break;  
	                case 1:  plVoyage.setColumnWidth(i+1, 4500); break;  
	                case 4:  plVoyage.setColumnWidth(i+1, 8500); break;  
	                case 5:  
	                case 6:  plVoyage.setColumnWidth(i+1, 3500); break;  
	                default: plVoyage.setColumnWidth(i+1, 4000);  
	            }
	        }

	        plVoyage.setColumnWidth(0, 860);
	        plVoyage.createFreezePane(1, 5); 

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
	
	private void setpandlVoyageValues(HSSFWorkbook workbook, HSSFSheet plVoyage, ProfitAndLossBean bean) {
	    try {
	        List<ProfitAndLossBean> pandlVoyageRes = objProfitAndLossDao.exportExcelVoyage(bean);
	        
	        int startRow = 6; // 0-based index (row 5 in Excel)
	        int slNoCol = 1;  // 0-based index (column B)
	        int startCol = 2; // 0-based index (column C)
	        
	        // Create style for numeric values (right-aligned)
	        HSSFCellStyle numericStyle = workbook.createCellStyle();
	        numericStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
	        
	        // Create style for date fields (light blue color)
	        HSSFCellStyle dateStyle = workbook.createCellStyle();
	        HSSFFont lightBlueFont = workbook.createFont();
	        lightBlueFont.setColor((short) 0x1E);
	        dateStyle.setFont(lightBlueFont);
	        
	        for (int i = 0; i < pandlVoyageRes.size(); i++) {
	        	ProfitAndLossBean voyageBean = pandlVoyageRes.get(i);
	            HSSFRow row = plVoyage.getRow(startRow + i);
	            if (row == null) {
	                row = plVoyage.createRow(startRow + i);
	            }
	            
	            // Set serial number in column B
	            HSSFCell slNoCell = row.createCell(slNoCol);
	            slNoCell.setCellValue(i + 1);
	            
	            // Set values starting from column C
	            int colIndex = startCol;
	            
//	            row.createCell(colIndex++).setCellValue(voyageBean.getInvoiceNo());
	            row.createCell(colIndex++).setCellValue(voyageBean.getVesselCode());
	            row.createCell(colIndex++).setCellValue(voyageBean.getSectorCode());
	            row.createCell(colIndex++).setCellValue(voyageBean.getVoyageCode());
	            row.createCell(colIndex++).setCellValue(voyageBean.getPortCall());
	            
	            // Set start date with light blue color
	            HSSFCell startDateCell = row.createCell(colIndex++);
	            startDateCell.setCellValue(voyageBean.getStartDt());
	            startDateCell.setCellStyle(dateStyle);
	            
	            // Set end date with light blue color
	            HSSFCell endDateCell = row.createCell(colIndex++);
	            endDateCell.setCellValue(voyageBean.getEndDt());
	            endDateCell.setCellStyle(dateStyle);
	            
	            // Set numeric values with right alignment
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getFreights(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getIntermediateTrans(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getHireRev(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getBunkerRev(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getPortRev(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getOtherRev(), numericStyle);
	            
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getTotalRevenue(), numericStyle);
	            
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getWagesSalaries(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getHireExp(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getBunkerExp(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getPortExp(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getCanalandTrans(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getStevedore(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getSurvey(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getFreightTs(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getIntermediateTransTwo(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getInsurance(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getCargoOperationExp(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getOtherExp(), numericStyle);
	            
	            setNumericCellValue(row.createCell(colIndex++), voyageBean.getTotalExpenses(), numericStyle);
	            setNumericCellValue(row.createCell(colIndex), voyageBean.getNetProfitLoss(), numericStyle);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	
//	voyProfReport Section
	
	private void setvoyProfReportTopHead(HSSFWorkbook workbook, HSSFSheet voyProfReport, ProfitAndLossBean bean) {
		try {

		    /* =====================================================
		       HEADER STYLE
		       ===================================================== */
		    HSSFFont headerFont = workbook.createFont();
		    headerFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);

		    HSSFCellStyle boldHeaderStyle = workbook.createCellStyle();
		    boldHeaderStyle.setFont(headerFont);
		    boldHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		    boldHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		    boldHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		    boldHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		    boldHeaderStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		    boldHeaderStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		    boldHeaderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		    boldHeaderStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		    boldHeaderStyle.setWrapText(true);

		    /* =====================================================
		       HEADER ROW (ROW 0)
		       ===================================================== */
		    String[] headers = {
		        "Sl.No", "Voucher No", "Voucher Dt","Vessel","Voyage","Customer",
		        "Supplier", "Chargehead", "Metrics",
		        "Income (USD)", "Income (AED)",
		        "Expense (USD)", "Expense (AED)"
		    };

		    Row headerRow = voyProfReport.createRow(0);
		    headerRow.setHeightInPoints(38);

		    for (int i = 0; i < headers.length; i++) {
		        Cell cell = headerRow.createCell(i);
		        cell.setCellValue(headers[i]);
		        cell.setCellStyle(boldHeaderStyle);
		    }

		    /* =====================================================
		       COLUMN WIDTHS (FINAL)
		       ===================================================== */
		    int col = 0;
		    voyProfReport.setColumnWidth(col++, 1600);   // Sl.No
		    voyProfReport.setColumnWidth(col++, 4200);   // Voucher No
		    voyProfReport.setColumnWidth(col++, 4200);   // Voucher Dt
		    voyProfReport.setColumnWidth(col++, 4200);   // Vessel
		    voyProfReport.setColumnWidth(col++, 4200);   // Voyage
		    voyProfReport.setColumnWidth(col++, 10000);  // Customer
		    voyProfReport.setColumnWidth(col++, 7000);   // Supplier
		    voyProfReport.setColumnWidth(col++, 10500);   // Chargehead
		    voyProfReport.setColumnWidth(col++, 5200);   // Metrics
		    voyProfReport.setColumnWidth(col++, 4200);   // Income USD
		    voyProfReport.setColumnWidth(col++, 4200);   // Income AED
		    voyProfReport.setColumnWidth(col++, 4200);   // Expense USD
		    voyProfReport.setColumnWidth(col++, 4200);   // Expense AED

		    /* =====================================================
		       VESSEL / VOYAGE ROW (ROW 1)
		       ===================================================== */
		    HSSFFont infoFont = workbook.createFont();
		    infoFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);

		    HSSFCellStyle infoStyle = workbook.createCellStyle();
		    infoStyle.setFont(infoFont);
		    infoStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		    infoStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);

		    Row infoRow = voyProfReport.createRow(1);
		    infoRow.setHeightInPoints(22);

		    infoRow.createCell(0)
		           .setCellValue("VESSEL NAME : FOLK JAZAN     VOYAGE : 2546WE");

		    voyProfReport.addMergedRegion(new CellRangeAddress(1, 1, 0, 12));
		    applyStyleToMergedRow(voyProfReport, infoRow, 0, 9, infoStyle);

		    voyProfReport.createFreezePane(0, 2);

		  


		} catch (Exception e) {
		    e.printStackTrace();
		}
	}

	public void setVoyProfReportValues(HSSFWorkbook workbook,HSSFSheet voyProfReport,ProfitAndLossBean bean, List<ProfitAndLossBean> voyProfRes) {
		
	    try {

	        int startRow = 2; // after header (row 0) + vessel/voyage (row 1)
	        int slNoCol = 0;  // Column A
	        int startCol = 1; // Column B

	        /* ================= STYLES ================= */

	        // Numeric style (right aligned, 2 decimals)
	        DataFormat format = workbook.createDataFormat();
	        HSSFCellStyle numericStyle = workbook.createCellStyle();
	        numericStyle.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
	        numericStyle.setDataFormat(format.getFormat("#,##0.00"));

	        // Date style (light blue text)
	        HSSFCellStyle dateStyle = workbook.createCellStyle();
	        HSSFFont dateFont = workbook.createFont();
	        dateFont.setColor((short) 0x1E);
	        dateStyle.setFont(dateFont);

	        /* ================= DATA LOOP ================= */

	        for (int i = 0; i < voyProfRes.size(); i++) {

	            ProfitAndLossBean p = voyProfRes.get(i);
	            
	            

	            HSSFRow row = voyProfReport.getRow(startRow + i);
	            if (row == null) {
	                row = voyProfReport.createRow(startRow + i);
	            }

	            int colIndex = startCol;

	            // Sl.No
	            row.createCell(slNoCol).setCellValue(i + 1);

	            // Particulars
	            row.createCell(colIndex++).setCellValue(p.getParticulars());

	            // Ledger Date
	            HSSFCell ledgerDateCell = row.createCell(colIndex++);
	            ledgerDateCell.setCellValue(p.getLedgerdate());
	            ledgerDateCell.setCellStyle(dateStyle);
	            
	            // Vessel
	            row.createCell(colIndex++).setCellValue(p.getVesselCode());
	            
	            // Voyage
	            row.createCell(colIndex++).setCellValue(p.getVoyageCode());

	            // Customer
	            row.createCell(colIndex++).setCellValue(p.getCustomer());

	            // Supplier
	            row.createCell(colIndex++).setCellValue(p.getSupplier());

	            // Charge Head
	            row.createCell(colIndex++).setCellValue(p.getAccounthead());

	            // Metrics (Sub Group)
	            row.createCell(colIndex++).setCellValue(p.getSubGroupName());

	            // Income USD
	            setNumericCellValue(row.createCell(colIndex++), p.getIncomeusd(), numericStyle);

	            // Income AED
	            setNumericCellValue(row.createCell(colIndex++), p.getIncomeaed(), numericStyle);

	            // Expense USD
	            setNumericCellValue(row.createCell(colIndex++), p.getExpenseusd(), numericStyle);

	            // Expense AED
	            setNumericCellValue(row.createCell(colIndex), p.getExpenseaed(), numericStyle);
	        }

	    } catch (Exception e) {
	    	System.err.println("Exception occurred here");
	    	e.printStackTrace(System.err);
	    }
	}

	private void setVoyProfReportFooter(HSSFWorkbook workbook, HSSFSheet voyProfReport, ProfitAndLossBean bean,List<ProfitAndLossBean> voyProfRes){
		
		 // ===== DYNAMIC COLUMN DETECTION =====
	    int COL_INCOME_USD  = findColumnIndexByHeader(voyProfReport, "Income (USD)");
	    int COL_INCOME_AED  = findColumnIndexByHeader(voyProfReport, "Income (AED)");
	    int COL_EXPENSE_USD = findColumnIndexByHeader(voyProfReport, "Expense (USD)");
	    int COL_EXPENSE_AED = findColumnIndexByHeader(voyProfReport, "Expense (AED)");
		
	    if (COL_INCOME_USD == -1 || COL_EXPENSE_AED == -1) {
	        throw new RuntimeException("Income/Expense columns not found in header");
	    }
	    
	    int LAST_TEXT_COL = COL_INCOME_USD - 1;
	    
	    /* =========================
	       CALCULATIONS
	       ========================= */
	    double totalIncomeUsd = voyProfRes.stream()
	            .mapToDouble(p -> p.getIncomeusd())
	            .sum();

	    double totalIncomeAed = voyProfRes.stream()
	            .mapToDouble(p -> p.getIncomeaed())
	            .sum();

	    double totalExpenseUsd = voyProfRes.stream()
	            .mapToDouble(p -> p.getExpenseusd())
	            .sum();

	    double totalExpenseAed = voyProfRes.stream()
	            .mapToDouble(p -> p.getExpenseaed())
	            .sum();

	    double netProfitIncomeUsd = totalIncomeUsd;
	    double netProfitIncomeAed = totalIncomeAed;	    
	    double netProfitExpenseUsd = totalExpenseUsd;	    
	    double netProfitExpenseAed = totalExpenseAed;
	    
	    /* =========================
	       STYLES
	       ========================= */
	    HSSFFont footerFont = workbook.createFont();
	    footerFont.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);

	    HSSFCellStyle footerStyle = workbook.createCellStyle();
	    footerStyle.setFont(footerFont);
	    footerStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
	    footerStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
	    footerStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
	    footerStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
	    footerStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
	    footerStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);

	    /* =====================================================
	       VOYAGE DETAIL STYLES
	       ===================================================== */
	    HSSFCellStyle detailLabelStyle = workbook.createCellStyle();
	    detailLabelStyle.setFont(footerFont);
	    detailLabelStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);

	    HSSFCellStyle detailValueStyle = workbook.createCellStyle();
	    detailValueStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);

	    /* =========================
	       4️⃣ TOTAL ROW
	       ========================= */

	    int record = voyProfReport.getLastRowNum() + 1;
	    Row totalRow = voyProfReport.createRow(record++);
	    totalRow.createCell(0).setCellValue("TOTAL");

	    voyProfReport.addMergedRegion(
	        new CellRangeAddress(totalRow.getRowNum(), totalRow.getRowNum(), 0, LAST_TEXT_COL));
	    applyStyleToMergedRow(voyProfReport, totalRow, 0, LAST_TEXT_COL, footerStyle);

	    setNumericCellValue(totalRow.createCell(COL_INCOME_USD),  totalIncomeUsd,  footerStyle);
	    setNumericCellValue(totalRow.createCell(COL_INCOME_AED),  totalIncomeAed,  footerStyle);
	    setNumericCellValue(totalRow.createCell(COL_EXPENSE_USD), totalExpenseUsd, footerStyle);
	    setNumericCellValue(totalRow.createCell(COL_EXPENSE_AED), totalExpenseAed, footerStyle);

	    /* =========================
	       NET PROFIT / LOSS ROW
	       ========================= */
	    Row netPLRow = voyProfReport.createRow(record++);
	    netPLRow.createCell(0).setCellValue("NET PROFIT / LOSS");

	    voyProfReport.addMergedRegion(
	        new CellRangeAddress(netPLRow.getRowNum(), netPLRow.getRowNum(), 0, LAST_TEXT_COL));
	    applyStyleToMergedRow(voyProfReport, netPLRow, 0, LAST_TEXT_COL, footerStyle);

	    setNumericCellValue(netPLRow.createCell(COL_INCOME_USD), netProfitIncomeUsd, footerStyle);
	    setNumericCellValue(netPLRow.createCell(COL_INCOME_AED), netProfitIncomeAed, footerStyle);
	    setNumericCellValue(netPLRow.createCell(COL_EXPENSE_USD), netProfitExpenseUsd, footerStyle);
	    setNumericCellValue(netPLRow.createCell(COL_EXPENSE_AED), netProfitExpenseAed, footerStyle);

	    /* =========================
	       VOYAGE DETAILS BLOCK
	       ========================= */
	    record++; // blank line before details

	    Map<String,String> result = objProfitAndLossDao.getVoyageDetails(bean.getVesselCode(),bean.getVoyageCode(),bean.getFromDate(),bean.getToDate());
	    
	    String voyageRoute       = result.get("Voyage Route");
	    String sailingDate       = result.get("Sailing Date");
	    String totalTeus         = result.get("Total TEUs Loaded");
	    String voyageTotalDays   = result.get("Voyage Total Days");
	    String bunkerConsumption = result.get("Bunker Consumption");
	    String remarks           = result.get("Remarks");

	    createDetailRow(voyProfReport, record++, "VOYAGE DETAILS :", "", detailLabelStyle, detailValueStyle);
	    createDetailRow(voyProfReport, record++, "Voyage Route :", voyageRoute, detailLabelStyle, detailValueStyle);
	    createDetailRow(voyProfReport, record++, "Sailing Date :", sailingDate, detailLabelStyle, detailValueStyle);
	    createDetailRow(voyProfReport, record++, "Voyage Total Days :", voyageTotalDays, detailLabelStyle, detailValueStyle);
	    createDetailRow(voyProfReport, record++, "Total TEUs Loaded :", totalTeus, detailLabelStyle, detailValueStyle);
	    createDetailRow(voyProfReport, record++, "Bunker Consumption :", bunkerConsumption, detailLabelStyle, detailValueStyle);
	    createDetailRow(voyProfReport, record++, "Remarks :", remarks, detailLabelStyle, detailValueStyle);
	}
	
	private void setNumericCellValue(Cell cell, double value, CellStyle style) {
	    if (cell == null) return;

	    double rounded = Math.round(value * 100.0) / 100.0;
	    cell.setCellValue(rounded);

	    if (style != null) cell.setCellStyle(style);
	}



	private void applyStyleToMergedRow(Sheet sheet, Row row, int fromCol, int toCol, CellStyle style) {
	    for (int col = fromCol; col <= toCol; col++) {
	        Cell cell = row.getCell(col);
	        if (cell == null) cell = row.createCell(col);
	        cell.setCellStyle(style);
	    }
	}

	private void createDetailRow(
	        Sheet sheet, int rowNum,
	        String label, String value,
	        CellStyle labelStyle, CellStyle valueStyle) {

	    Row row = sheet.createRow(rowNum);
	    row.setHeightInPoints(20);

	    row.createCell(0).setCellValue(label);
	    sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, 0, 2));
	    applyStyleToMergedRow(sheet, row, 0, 2, labelStyle);

	    row.createCell(3).setCellValue(value);
	    sheet.addMergedRegion(new CellRangeAddress(rowNum, rowNum, 3, 9));
	    applyStyleToMergedRow(sheet, row, 3, 9, valueStyle);
	}

	private int findColumnIndexByHeader(Sheet sheet, String headerName) {
	    Row headerRow = sheet.getRow(0);
	    if (headerRow == null) return -1;

	    for (int i = 0; i < headerRow.getLastCellNum(); i++) {
	        Cell cell = headerRow.getCell(i);
	        if (cell != null &&
	            headerName.equalsIgnoreCase(cell.getStringCellValue().trim())) {
	            return i;
	        }
	    }
	    return -1;
	}



}
