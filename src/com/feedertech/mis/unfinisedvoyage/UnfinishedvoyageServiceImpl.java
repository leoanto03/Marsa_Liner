package com.feedertech.mis.unfinisedvoyage;


import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFDataFormat;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.finance.controlscreen.tariff.agencytariff.AgencyTariffService;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;
import com.feedertech.salesmktg.swapExcessReport.SwapExcessReportBean;

@Service
public class UnfinishedvoyageServiceImpl implements UnfinishedvoyageService {
	
	@Autowired
	UnfinishedvoyageDAO reportdao;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	private AgencyTariffService agencyTariffService;
	
	@Autowired
	private AgencyTariffDetailService agencyTariffDetailService;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	DataSource dataSource;
	
	@Override
	public UnfinishedvoyageResultBean getrevandcostDetails(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean objResultBean = new UnfinishedvoyageResultBean();
		try {
			objResultBean = reportdao.getrevandcostDetails(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	@Override
	public UnfinishedvoyageResultBean getviewrevDetails(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean objResultBean = new UnfinishedvoyageResultBean();
		try {
			objResultBean = reportdao.getviewrevDetails(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	@Override
	public UnfinishedvoyageResultBean generateviewReportrevenuesummary(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean objResultBean = new UnfinishedvoyageResultBean();
		try {
			objResultBean = reportdao.generateviewReportrevenuesummary(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	@Override
	public UnfinishedvoyageResultBean generateviewReportcostsummary(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean objResultBean = new UnfinishedvoyageResultBean();
		try {
			objResultBean = reportdao.generateviewReportcostsummary(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	@Override
	public UnfinishedvoyageResultBean generateviewincomeDetails(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean objResultBean = new UnfinishedvoyageResultBean();
		try {
			objResultBean = reportdao.generateviewincomeDetails(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	
	@Override
	public UnfinishedvoyageResultBean getviewcostDetails(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean objResultBean = new UnfinishedvoyageResultBean();
		try {
			objResultBean = reportdao.getviewcostDetails(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	@Override
	public UnfinishedvoyageResultBean getviewexpenseDetails(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean objResultBean = new UnfinishedvoyageResultBean();
		try {
			objResultBean = reportdao.getviewexpenseDetails(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	@Override
	public UnfinishedvoyageResultBean getSubReportrevenue(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean objResultBean = new UnfinishedvoyageResultBean();
		try {
			objResultBean = reportdao.getSubReportrevenue(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	@Override
	public UnfinishedvoyageResultBean getSubReportrevenuecomp(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean objResultBean = new UnfinishedvoyageResultBean();
		try {
			objResultBean = reportdao.getSubReportrevenuecomp(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	
	@Override
	public UnfinishedvoyageResultBean getSubReportcost(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean objResultBean = new UnfinishedvoyageResultBean();
		try {
			objResultBean = reportdao.getSubReportcost(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	@Override
	public UnfinishedvoyageResultBean getSubReportcostcomp(UnfinishedvoyageBean bean) {
		// TODO Auto-generated method stub
		UnfinishedvoyageResultBean objResultBean = new UnfinishedvoyageResultBean();
		try {
			objResultBean = reportdao.getSubReportcostcomp(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}
	
	@Override
	public List<UnfinishedvoyageBean> getSubReport(UnfinishedvoyageBean expensesBean) {
		// TODO Auto-generated method stub
		return reportdao.getSubReport(expensesBean);
	}

	@Override
	public List<UnfinishedvoyageBean> getSubReportuf(UnfinishedvoyageBean expensesBean) {
		// TODO Auto-generated method stub
		return reportdao.getSubReportuf(expensesBean);
	}
	
	@Override
	public boolean saverevenue(UnfinishedvoyageResultBean bean) {
		return reportdao.saverevenue(bean);
	}
	
	@Override
	public boolean saverevenuesum(UnfinishedvoyageResultBean bean) {
		return reportdao.saverevenuesum(bean);
	}
	
	@Override
	public boolean savecossum(UnfinishedvoyageResultBean bean) {
		return reportdao.savecossum(bean);
	}
	
	@Override
	public String checkflag(String name,String closedate,String company) {
		return reportdao.checkflag(name,closedate,company);
	}
	
	
	@Override
	public boolean saveincome(UnfinishedvoyageResultBean bean) {
		return reportdao.saveincome(bean);
	}
	
	@Override
	public boolean savecost(UnfinishedvoyageResultBean bean) {
		return reportdao.savecost(bean);
	}
	
	@Override
	public boolean saveexpense(UnfinishedvoyageResultBean bean) {
		return reportdao.saveexpense(bean);
	}
	
	@Override
	public UnfinishedvoyageResultBean barValues(UnfinishedvoyageResultBean dashBrdBean) {
		// TODO Auto-generated method stub
		return reportdao.barValues(dashBrdBean);
	}
	
	@Override
	public UnfinishedvoyageResultBean barValuescost(UnfinishedvoyageResultBean dashBrdBean) {
		// TODO Auto-generated method stub
		return reportdao.barValuescost(dashBrdBean);
	}
	
	@Override
	public UnfinishedvoyageResultBean yearandmonth(UnfinishedvoyageResultBean dashBrdBean) {
		// TODO Auto-generated method stub
		return reportdao.yearandmonth(dashBrdBean);
	}
	
	@Override
	public UnfinishedvoyageResultBean flagcheck(UnfinishedvoyageResultBean dashBrdBean) {
		// TODO Auto-generated method stub
		return reportdao.flagcheck(dashBrdBean);
	}
	
	
	
	@Override
	public UnfinishedvoyageResultBean showContainerTable1(UnfinishedvoyageResultBean dashBrdBean) {
		// TODO Auto-generated method stub
		return reportdao.showContainerTable1(dashBrdBean);
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTable2(UnfinishedvoyageResultBean dashBrdBean) {
		// TODO Auto-generated method stub
		return reportdao.showContainerTable2(dashBrdBean);
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTable3(UnfinishedvoyageResultBean dashBrdBean) {
		// TODO Auto-generated method stub
		return reportdao.showContainerTable3(dashBrdBean);
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTable4(UnfinishedvoyageResultBean dashBrdBean) {
		// TODO Auto-generated method stub
		return reportdao.showContainerTable4(dashBrdBean);
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTablecost1(UnfinishedvoyageResultBean dashBrdBean) {
		// TODO Auto-generated method stub
		return reportdao.showContainerTablecost1(dashBrdBean);
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTablecost2(UnfinishedvoyageResultBean dashBrdBean) {
		// TODO Auto-generated method stub
		return reportdao.showContainerTablecost2(dashBrdBean);
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTablecost3(UnfinishedvoyageResultBean dashBrdBean) {
		// TODO Auto-generated method stub
		return reportdao.showContainerTablecost3(dashBrdBean);
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTablecost4(UnfinishedvoyageResultBean dashBrdBean) {
		// TODO Auto-generated method stub
		return reportdao.showContainerTablecost4(dashBrdBean);
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTablecost5(UnfinishedvoyageResultBean dashBrdBean) {
		// TODO Auto-generated method stub
		return reportdao.showContainerTablecost5(dashBrdBean);
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTablecost6(UnfinishedvoyageResultBean dashBrdBean) {
		// TODO Auto-generated method stub
		return reportdao.showContainerTablecost6(dashBrdBean);
	}
	
	@Override
	public UnfinishedvoyageResultBean showContainerTablecost7(UnfinishedvoyageResultBean dashBrdBean) {
		// TODO Auto-generated method stub
		return reportdao.showContainerTablecost7(dashBrdBean);
	}
	
	
	
	@Override
	public String generateExcelReport(UnfinishedvoyageBean objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		String fileName = "";
		
		
		String Formcode = "F3772";
		String Exporttype=".xlsx";
		String ExportName="Unfinishedvoyage_Report";
		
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
			
			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			
			Sheet sheet1 = wb.createSheet("Unfinished_voyage_Report");
			//setExcelMainHeader(sheet1, mainHeaderStyle, objRequestBean);
			setExcelSubHeaderunif(sheet1,wb,objRequestBean, subHeaderStyle);
			setExcelRows(sheet1, wb, objRequestBean, subHeaderStyle);
			
			Sheet sheet2 = wb.createSheet("Fls_invoice_tdl");
			//setExcelMainHeader(sheet1, mainHeaderStyle, objRequestBean);
			setExcelRows1(sheet2, wb, objRequestBean, subHeaderStyle);
			
			Sheet sheet3 = wb.createSheet("Unfinished_voyage_cost_report");
			setExcelSubHeaderunif(sheet3,wb,objRequestBean, subHeaderStyle);
			setExcelRowscos(sheet3, wb, objRequestBean, subHeaderStyle);
			
			
			
			
			for (int i = 0; i < 28; i++) {
				sheet1.autoSizeColumn(i);
			}
			
			for (int i = 0; i < 60; i++) {
				sheet2.autoSizeColumn(i);
			}
			
			for (int i = 0; i < 60; i++) {
				sheet3.autoSizeColumn(i);
			}
			writeExcel(wb, path, number);
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
	     }  catch (Exception e) {
				e.printStackTrace();
			}
			return fileName;
		}
	
	
	@Override
	public String generateExcelReportComp(UnfinishedvoyageBean objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		String fileName = "";
		
		
		String Formcode = "F3766";
		String Exporttype=".xlsx";
		String ExportName="Completedvoyage_Report";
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
			
			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			
			Sheet sheet1 = wb.createSheet("Income");
			//setExcelMainHeader(sheet1, mainHeaderStyle, objRequestBean);
			setExcelSubHeader(sheet1,wb,objRequestBean, subHeaderStyle);
			setExcelRows12(sheet1, wb, objRequestBean, subHeaderStyle);
			
			Sheet sheet2 = wb.createSheet("Expense");
			//setExcelMainHeader(sheet1, mainHeaderStyle, objRequestBean);
			setExcelSubHeader1(sheet2,wb,objRequestBean, subHeaderStyle);
			setExcelRows121(sheet2, wb, objRequestBean, subHeaderStyle);
			
			
			
			
			
			
			for (int i = 0; i < 28; i++) {
				sheet1.autoSizeColumn(i);
			}
			
			for (int i = 0; i < 28; i++) {
				sheet2.autoSizeColumn(i);
			}
			
			
			writeExcelcomp(wb, path, number);
			
			writeExcelForAttachcomp(wb,path,number,objRequestBean.getTillDate(),objRequestBean.getCompany());
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

			
	     }  catch (Exception e) {
				e.printStackTrace();
			}
			return fileName;
		}
	
	
	@Override
	public String generateExcelReportuf(UnfinishedvoyageBean objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		String fileName = "";
		
		
		String Formcode = "F3772";
		String Exporttype=".xlsx";
		String ExportName="Unfinishedvoyage_Report";
		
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
			
			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			
			Sheet sheet1 = wb.createSheet("Income");
			//setExcelMainHeader(sheet1, mainHeaderStyle, objRequestBean);
			setExcelSubHeaderuf(sheet1,wb,objRequestBean, subHeaderStyle);
			setExcelRows122(sheet1, wb, objRequestBean, subHeaderStyle);
			
			Sheet sheet2 = wb.createSheet("Expense");
			//setExcelMainHeader(sheet1, mainHeaderStyle, objRequestBean);
			setExcelSubHeader1uf(sheet2,wb,objRequestBean, subHeaderStyle);
			setExcelRows12124(sheet2, wb, objRequestBean, subHeaderStyle);
			
			
			
			
			
			
			for (int i = 0; i < 28; i++) {
				sheet1.autoSizeColumn(i);
			}
			
			/*for (int i = 0; i < 28; i++) {
				sheet2.autoSizeColumn(i);
			}*/
			
			
			writeExcel(wb, path, number);
			
			writeExcelForAttachUnfinished(wb,path,number,objRequestBean.getCloseDate(),objRequestBean.getCompany());
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

			
	     }  catch (Exception e) {
				e.printStackTrace();
			}
			return fileName;
		}
	
	
	@Override
	public String generateExcelSummaryReport(UnfinishedvoyageBean objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		String fileName = "";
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
			
			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			subHeaderStyle.setDataFormat(wb.createDataFormat().getFormat("#,###0.000;(#,###0.000)"));
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			
			Sheet sheet1 = wb.createSheet("Unfinished_voyage_Report");
			//setExcelMainHeader(sheet1, mainHeaderStyle, objRequestBean);
			setExcelSubHeaderunif(sheet1,wb,objRequestBean, subHeaderStyle);
			setExcelRows(sheet1, wb, objRequestBean, subHeaderStyle);
			
			Sheet sheet2 = wb.createSheet("Fls_invoice_tdl");
			//setExcelMainHeader(sheet1, mainHeaderStyle, objRequestBean);
			setExcelRows1(sheet2, wb, objRequestBean, subHeaderStyle);
			
			Sheet sheet3 = wb.createSheet("FM_loading_breakup");
			setExcelMainHeader(sheet3, mainHeaderStyle);
			setExcelSubHeader(sheet3, subHeaderStyle);
			setExcelRowsfls(sheet3, wb, objRequestBean, subHeaderStyle);
			
			
			for (int i = 0; i < 28; i++) {
				sheet1.autoSizeColumn(i);
			}
			
			for (int i = 0; i < 60; i++) {
				sheet2.autoSizeColumn(i);
			}
			writeExcelSummary(wb, path, number);
			
	     }  catch (Exception e) {
				e.printStackTrace();
			}
			return fileName;
		}
	
	
	@Override
	public String generateExcelrevenuesummary(UnfinishedvoyageBean objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		String fileName = "";
		
		
		String Formcode = "F3772";
		String Exporttype=".xlsx";
		String ExportName="ROB_Revenue_Report";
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
			
			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			
			XSSFCellStyle subHeaderStyle1 = wb.createCellStyle();
			subHeaderStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle1.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			subHeaderStyle1.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle1.setFillPattern(subHeaderStyle1.SOLID_FOREGROUND);
			Font font11 = wb.createFont();
			font11.setFontHeight((short) 100);
			font11.setFontName("Arial");
			font11.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font11.setColor(HSSFColor.BLACK.index);
			font11.setFontHeightInPoints((short) 10);
			subHeaderStyle1.setFont(font11);
			
	
			Sheet sheet2 = wb.createSheet("Summary");
			//setExcelMainHeader(sheet1, mainHeaderStyle, objRequestBean);
			setExcelRowssum(sheet2, wb, objRequestBean, subHeaderStyle);
			
			Sheet sheet3 = wb.createSheet("FM_loading_breakup");
			setExcelMainHeader1(sheet3, mainHeaderStyle);
			setExcelSubHeader1(sheet3, subHeaderStyle1,objRequestBean);
			setExcelRowsfls1(sheet3, wb, objRequestBean, subHeaderStyle);
			
			
			Sheet sheet4 = wb.createSheet("DF_Working");
			setExcelMainHeadercossumdf(sheet4, mainHeaderStyle);
			setExcelSubHeadercostdf(sheet4, subHeaderStyle,objRequestBean);
			setExcelRowsdf(sheet4, wb, objRequestBean, subHeaderStyle);
			
			
			for (int i = 0; i < 60; i++) {
				sheet2.autoSizeColumn(i);
			}
			
			for (int i = 0; i < 10; i++) {
				sheet4.autoSizeColumn(i);
			}
			writeExcelSummary(wb, path, number);
			
			writeExcelForAttachRevenuesum(wb,path,number,objRequestBean.getCloseDate(),objRequestBean.getCompany());
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

			
	     }  catch (Exception e) {
				e.printStackTrace();
			}
			return fileName;
		}
	
	private void setExcelRowsflssum(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
		// TODO Auto-generated method stub
				//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
		UnfinishedvoyagecostBean bean2 =new UnfinishedvoyagecostBean();
		
	
		
		UnfinishedvoyagecostBean bean3 =new UnfinishedvoyagecostBean();

		
		List<UnfinishedvoyagecostBean> invoicelist=new ArrayList<>();
		bean3.setCloseDate(objRequestBean.getCloseDate());
		bean3.setCompany(objRequestBean.getCompany());
		invoicelist=reportdao.generatecostsheetflssum(bean3);
		
		try {
		
		XSSFCellStyle my_style2 = wb.createCellStyle();
		Font font1 = wb.createFont();
		font1.setFontHeight((short) 50);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font1.setFontHeightInPoints((short) 10);

		
		my_style2.setFont(font1);
		//my_style2.setWrapText(true);
		my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
	
		XSSFCellStyle my_style3 = wb.createCellStyle();
		Font font2 = wb.createFont();
		font2.setFontHeight((short) 150);
		font2.setFontName("Arial");
		font2.setColor(HSSFColor.BLACK.index);
		font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font2.setFontHeightInPoints((short) 10);

		my_style3.setFont(font2);			
		my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		
		XSSFCellStyle my_style4 = wb.createCellStyle();
		my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
		my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
		my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
		Font font3 = wb.createFont();
		font3.setFontHeight((short) 150);
		font3.setFontName("Arial");
		font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font3.setColor(HSSFColor.BLACK.index);
		font3.setFontHeightInPoints((short) 10);
		my_style4.setFont(font3);
		
		XSSFCellStyle my_style8 = wb.createCellStyle();
		Font font7 = wb.createFont();
		font7.setFontHeight((short) 50);
		font7.setFontName("Arial");
		font7.setColor(HSSFColor.BLACK.index);
		font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		font7.setFontHeightInPoints((short) 10);

		
		my_style8.setFont(font7);
		//my_style2.setWrapText(true);
		my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
		my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
		my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
		my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
		my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		//my_style8.setDataFormat(wb.createDataFormat().getFormat("#,##0.00;#,##0.00"));
		my_style8.setDataFormat(wb.createDataFormat().getFormat("#,##0.00;(#,##0.00)"));
		
		
		double number=0.00;
		int rowNumber1=1;
		int rowNumber2=2;
		 Row row0 = sheet1.createRow(rowNumber2);
		 int count = 0;
		 double dfrevenue=0;
		 double dfrevenueaccural=0;
		 int rowNumberCount2 = rowNumber2+1;
		   Row row8 = sheet1.createRow(rowNumberCount2);
			int count7=0;
			  int totalcount=0;
			
			Cell cell7 = row8.createCell(count7++);
			cell7.setCellStyle(my_style4);
			cell7.setCellValue("VOYAGE");
			
			
			 cell7 = row8.createCell(count7++);
			cell7.setCellStyle(my_style4);
			cell7.setCellValue("POL");
			
				 cell7 = row8.createCell(count7++);
				cell7.setCellStyle(my_style4);
				cell7.setCellValue("INVOICE NO");
				
				cell7 = row8.createCell(count7++);
				cell7.setCellStyle(my_style4);
				cell7.setCellValue("INVOICE DATE");
				
				cell7 = row8.createCell(count7++);
				cell7.setCellStyle(my_style4);
				cell7.setCellValue("INVOICE AMOUNT");
				
				cell7 = row8.createCell(count7++);
				cell7.setCellStyle(my_style4);
				cell7.setCellValue("CUSTOMER");
				
				cell7 = row8.createCell(count7++);
				cell7.setCellStyle(my_style4);
				cell7.setCellValue("Commencedate");
				
				cell7 = row8.createCell(count7++);
				cell7.setCellStyle(my_style4);
				cell7.setCellValue("Completiondate");
				
				cell7 = row8.createCell(count7++);
				cell7.setCellStyle(my_style4);
				cell7.setCellValue("Provision amount");
				
				cell7 = row8.createCell(count7++);
				cell7.setCellStyle(my_style4);
				cell7.setCellValue("DF CM Revenue Billed");
				
				cell7 = row8.createCell(count7++);
				cell7.setCellStyle(my_style4);
				cell7.setCellValue("DF CM Revenue Accural");
				
				int rowNumberCount4 = rowNumberCount2+1;
				
				   for (UnfinishedvoyagecostBean values : invoicelist) {
						
					   int count8 = 0;
					 
					   Row row9 = sheet1.createRow(rowNumberCount4++);

					   
					   Cell cell2 = row9.createCell(count8++);
					   cell2.setCellStyle(my_style2);					
					   cell2.setCellValue(values.getVoyage());
					   
					    cell2 = row9.createCell(count8++);
					   cell2.setCellStyle(my_style2);					
					   cell2.setCellValue(values.getInvpol());
					   
					    cell2 = row9.createCell(count8++);
					   cell2.setCellStyle(my_style2);					
					   cell2.setCellValue(values.getInvoiceno());
						
					   Cell  cell6 = row9.createCell(count8++);
					   cell6.setCellStyle(my_style2);
					   cell6.setCellValue(values.getInvoicedt());
						
					   cell6 = row9.createCell(count8++);
					   cell6.setCellStyle(my_style2);
					   cell6.setCellValue(values.getBc_amount());

					   cell6 = row9.createCell(count8++);
					   cell6.setCellStyle(my_style2);
					   cell6.setCellValue(values.getCustomercode());
					   
					   cell6 = row9.createCell(count8++);
					   cell6.setCellStyle(my_style2);
					   cell6.setCellValue(values.getCommencedate());

					   cell6 = row9.createCell(count8++);
					   cell6.setCellStyle(my_style2);
					   cell6.setCellValue(values.getCompletiondate());
					   
					   cell6 = row9.createCell(count8++);
					   cell6.setCellStyle(my_style2);
					   cell6.setCellValue(values.getDfamount());
					   
					   cell6 = row9.createCell(count8++);
					   cell6.setCellStyle(my_style2);
					   cell6.setCellValue(values.getCmrevenuebilled());
					   dfrevenue=dfrevenue+values.getCmrevenuebilled();

					   cell6 = row9.createCell(count8++);
					   cell6.setCellStyle(my_style2);
					   cell6.setCellValue(values.getCmrevenueaccrual());
					   dfrevenueaccural=dfrevenueaccural+values.getCmrevenueaccrual();
				   }
				   
				   Row row3 = sheet1.createRow(rowNumberCount4);	
				   
				   Cell cell2 = row3.createCell(totalcount);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue("Grand Total");
				   
				   cell2 = row3.createCell(totalcount+1);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue("");
				   
				    cell2 = row3.createCell(totalcount+2);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue("");
				   
				   cell2 = row3.createCell(totalcount+3);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue("");
				   
				    cell2 = row3.createCell(totalcount+4);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue("");
				   
				   cell2 = row3.createCell(totalcount+5);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue("");
				   
				   cell2 = row3.createCell(totalcount+6);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue("");
				   
				   cell2 = row3.createCell(totalcount+7);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue("");
				   
				   cell2 = row3.createCell(totalcount+8);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue("");
				   
				   cell2 = row3.createCell(totalcount+9);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(dfrevenue);
				   
				   cell2 = row3.createCell(totalcount+10);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(dfrevenueaccural);
		 
		 
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}
	
	@Override
	public String generateExcelcostsummary(UnfinishedvoyageBean objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		String fileName = "";
		
		
		String Formcode = "F3772";
		String Exporttype=".xlsx";
		String ExportName="ROB_Cost_Report";
		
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
			
			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = wb.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 100);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);
			
	
			Sheet sheet1 = wb.createSheet("ROB COST");
			//setExcelMainHeadercossum(sheet1, mainHeaderStyle);
			setExcelSubHeadercostrobhed(sheet1, subHeaderStyle,objRequestBean);
	        setExcelRowsrobcost(sheet1, wb, objRequestBean, subHeaderStyle);
			
			Sheet sheet2 = wb.createSheet("PORT COST AND AGENCY FEES");
			//setExcelMainHeader(sheet1, mainHeaderStyle, objRequestBean);
			setExcelRowspoandagncos(sheet2, wb, objRequestBean, subHeaderStyle);
			
			Sheet sheet3 = wb.createSheet("ROB LSFO");
			setExcelMainHeadercoslsfo(sheet3, mainHeaderStyle);
			setExcelSubHeadercostlsfo(sheet3, subHeaderStyle,objRequestBean);
			setExcelRowsvlfso(sheet3, wb, objRequestBean, subHeaderStyle);
			
			Sheet sheet4 = wb.createSheet("ROB LSMGO");
			setExcelMainHeadercoslsgo(sheet4, mainHeaderStyle);
			setExcelSubHeadercostlsgo(sheet4, subHeaderStyle,objRequestBean);
			setExcelRowslsmgo(sheet4, wb, objRequestBean, subHeaderStyle);
			
			Sheet sheet5 = wb.createSheet("ROB MGO");
			setExcelMainHeadercosmgo(sheet5, mainHeaderStyle);
			setExcelSubHeadercostmgo(sheet5, subHeaderStyle,objRequestBean);
		setExcelRowsmgo(sheet5, wb, objRequestBean, subHeaderStyle);
			
			Sheet sheet6 = wb.createSheet("ROB FOIL");
			setExcelMainHeadercosvsfo(sheet6, mainHeaderStyle);
			setExcelSubHeadercostvsfo(sheet6, subHeaderStyle,objRequestBean);
			setExcelRowslsfo(sheet6, wb, objRequestBean, subHeaderStyle);
			
			Sheet sheet7 = wb.createSheet("ROB CHIRE");
			setExcelMainHeadercossum(sheet7, mainHeaderStyle);
			setExcelSubHeadercostchire(sheet7, subHeaderStyle,objRequestBean);
			setExcelRowschire(sheet7, wb, objRequestBean, subHeaderStyle);
			
			Sheet sheet8 = wb.createSheet("ROB INSURANCE");
			setExcelMainHeadercossumin(sheet8, mainHeaderStyle);
			setExcelSubHeadercostinsu(sheet8, subHeaderStyle,objRequestBean);
			setExcelRowsinsu(sheet8, wb, objRequestBean, subHeaderStyle);
			
			Sheet sheet9 = wb.createSheet("ROB SLOT COST");
			setExcelMainHeadercossumsl(sheet9, mainHeaderStyle);
			setExcelSubHeadercostslot(sheet9, subHeaderStyle,objRequestBean);
			setExcelRowsslot(sheet9, wb, objRequestBean, subHeaderStyle);
			
			/*Sheet sheet10 = wb.createSheet("ROB DF WORKING");
			setExcelMainHeadercossumdf(sheet10, mainHeaderStyle);
			setExcelSubHeadercostdf(sheet10, subHeaderStyle,objRequestBean);
			setExcelRowsdf(sheet10, wb, objRequestBean, subHeaderStyle);*/
			
			Sheet sheet11 = wb.createSheet("ROB SWAP WORKING");
			setExcelMainHeadercossumswap(sheet11, mainHeaderStyle);
			setExcelSubHeadercostswap(sheet11, subHeaderStyle,objRequestBean);
			setExcelRowsswap(sheet11, wb, objRequestBean, subHeaderStyle);
			
			
			
			for (int i = 0; i < 60; i++) {
				sheet1.autoSizeColumn(i);
			}
			
			for (int i = 0; i < 60; i++) {
				sheet2.autoSizeColumn(i);
			}
			
			for (int i = 0; i < 60; i++) {
				sheet3.autoSizeColumn(i);
			}
			
			for (int i = 0; i < 60; i++) {
				sheet4.autoSizeColumn(i);
			}
			
			
			for (int i = 0; i < 60; i++) {
				sheet5.autoSizeColumn(i);
			}
			
			
			for (int i = 0; i < 60; i++) {
				sheet6.autoSizeColumn(i);
			}
			
			for (int i = 0; i < 60; i++) {
				sheet7.autoSizeColumn(i);
			}
			
			for (int i = 0; i < 60; i++) {
				sheet8.autoSizeColumn(i);
			}
			for (int i = 0; i < 60; i++) {
				sheet9.autoSizeColumn(i);
			}
			/*for (int i = 0; i < 60; i++) {
				sheet10.autoSizeColumn(i);
			}*/
			for (int i = 0; i < 60; i++) {
				sheet11.autoSizeColumn(i);
			}
			writeExcelSummary1(wb, path, number);
			
			writeExcelForAttach(wb,path,number,objRequestBean.getCloseDate(),objRequestBean.getCompany());
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
	     }  catch (Exception e) {
				e.printStackTrace();
			}
			return fileName;
		}
	
	
	
	
	private void setExcelRowschire(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
		// TODO Auto-generated method stub
				//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
				
				UnfinishedvoyagecostBean bean2 =new UnfinishedvoyagecostBean();
				bean2.setCloseDate(objRequestBean.getCloseDate());
				bean2.setCompany(objRequestBean.getCompany());
				List<UnfinishedvoyagecostBean> bean1=new ArrayList<>();
				bean1=reportdao.generatecostchire(bean2);
			
				boolean successFlag = false;
				/*for (UnfinishedvoyagecostBean list : bean3) {
					successFlag = agencyTariffDetailService.refreshDataForAutoApproval(list.getVoyage_id());

				}*/
		try {
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(font1);
			//my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

		
			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);			
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			XSSFCellStyle my_style4 = wb.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
			my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 150);
			font3.setFontName("Arial");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 10);
			my_style4.setFont(font3);
			
			XSSFCellStyle my_style8 = wb.createCellStyle();
			Font font7 = wb.createFont();
			font7.setFontHeight((short) 50);
			font7.setFontName("Arial");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font7.setFontHeightInPoints((short) 10);

			
			my_style8.setFont(font7);
			//my_style2.setWrapText(true);
			my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			
			double number=0.00;
			int rowNumber1=1;
			int rowNumber2=2;
	
			
			int rowNumberCount = 5;
			int sno = 1;
			int totalcount=0;
			double cmrevenubilled=0;
			double cmrevenueaccural=0;
			   for (UnfinishedvoyagecostBean values : bean1) {
					
				   int count2 = 0;
				   Row row2 = sheet1.createRow( rowNumberCount++);

					
				   Cell cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVessel_id());
					
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVoyage_id());
					
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVesseloptr());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getSector());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCommencedate());
				  
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getCharter_cost().doubleValue());
					//cmrevenubilled=cmrevenubilled+values.getCmrevenuebilled().doubleValue();
					
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getCmdays().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCmcharterhire().doubleValue());
				//   cmrevenueaccural=cmrevenueaccural+values.getCmrevenueaccrual().doubleValue();
					
					//rowNumberCount = rowNumberCount + 1;
			   }
			   
			 /*  Row row3 = sheet1.createRow(rowNumberCount);	
			   
			   Cell cell2 = row3.createCell(totalcount);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue("Grand Total");
			   
			   cell2 = row3.createCell(totalcount+1);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(cmrevenubilled);
			   
			    cell2 = row3.createCell(totalcount+2);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(cmrevenueaccural);*/
				
					
					
		} catch (Exception e) {
			e.printStackTrace();
		}		
		
	}
	
	private void setExcelRowsvlfso(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
		// TODO Auto-generated method stub
				//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
				
				UnfinishedvoyagecostBean bean2 =new UnfinishedvoyagecostBean();
				bean2.setCloseDate(objRequestBean.getCloseDate());
				bean2.setCompany(objRequestBean.getCompany());
				bean2.setFlag(objRequestBean.isFlag());
				List<UnfinishedvoyagecostBean> bean1=new ArrayList<>();
				bean1=reportdao.generatecostvlsfo(bean2);
			
				boolean successFlag = false;
				/*for (UnfinishedvoyagecostBean list : bean3) {
					successFlag = agencyTariffDetailService.refreshDataForAutoApproval(list.getVoyage_id());

				}*/
		try {
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(font1);
			//my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
		
			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);			
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			XSSFCellStyle my_style4 = wb.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
			my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 150);
			font3.setFontName("Arial");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 10);
			my_style4.setFont(font3);
			
			XSSFCellStyle my_style8 = wb.createCellStyle();
			Font font7 = wb.createFont();
			font7.setFontHeight((short) 50);
			font7.setFontName("Arial");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font7.setFontHeightInPoints((short) 10);

			
			my_style8.setFont(font7);
			//my_style2.setWrapText(true);
			my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			
			double number=0.00;
			int rowNumber1=1;
			int rowNumber2=2;
	
			
			int rowNumberCount = 6;
			int sno = 1;
			int totalcount=0;
			double cmrevenubilled=0;
			double cmrevenueaccural=0;
			   for (UnfinishedvoyagecostBean values : bean1) {
					
				   int count2 = 0;
				   Row row2 = sheet1.createRow( rowNumberCount++);

					
				   Cell cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVessel_code());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVoyageno());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCommencedate());
					
				
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVesseloptr());
					
					
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getClosingrobq().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getClosingrobusd().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getPurchaseqty().doubleValue());
				  
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getPurchaseusd().doubleValue());
					//cmrevenubilled=cmrevenubilled+values.getCmrevenuebilled().doubleValue();
					
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getRobconsquan().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getRobconsusd().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getClosingbukq().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getClosingbukusd().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getQty1().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getQty2().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getQty3().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getQty4().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getUsd1().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getUsd2().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getUsd3().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getUsd4().doubleValue());
				//   cmrevenueaccural=cmrevenueaccural+values.getCmrevenueaccrual().doubleValue();
					
					//rowNumberCount = rowNumberCount + 1;
			   }
			   
			 /*  Row row3 = sheet1.createRow(rowNumberCount);	
			   
			   Cell cell2 = row3.createCell(totalcount);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue("Grand Total");
			   
			   cell2 = row3.createCell(totalcount+1);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(cmrevenubilled);
			   
			    cell2 = row3.createCell(totalcount+2);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(cmrevenueaccural);*/
				
					
					
		} catch (Exception e) {
			e.printStackTrace();
		}		
		
	}
	
	private void setExcelRowslsmgo(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
		// TODO Auto-generated method stub
				//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
				
				UnfinishedvoyagecostBean bean2 =new UnfinishedvoyagecostBean();
				bean2.setCloseDate(objRequestBean.getCloseDate());
				bean2.setCompany(objRequestBean.getCompany());
				bean2.setFlag(objRequestBean.isFlag());
				List<UnfinishedvoyagecostBean> bean1=new ArrayList<>();
				bean1=reportdao.generatecostlsmgo(bean2);
			
				boolean successFlag = false;
				/*for (UnfinishedvoyagecostBean list : bean3) {
					successFlag = agencyTariffDetailService.refreshDataForAutoApproval(list.getVoyage_id());

				}*/
		try {
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(font1);
			//my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
		
			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);			
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			XSSFCellStyle my_style4 = wb.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
			my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			Font font3 = wb.createFont();
			font3.setFontHeight((short) 150);
			font3.setFontName("Arial");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 10);
			my_style4.setFont(font3);
			
			XSSFCellStyle my_style8 = wb.createCellStyle();
			Font font7 = wb.createFont();
			font7.setFontHeight((short) 50);
			font7.setFontName("Arial");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font7.setFontHeightInPoints((short) 10);

			
			my_style8.setFont(font7);
			//my_style2.setWrapText(true);
			my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			
			double number=0.00;
			int rowNumber1=1;
			int rowNumber2=2;
	
			
			int rowNumberCount = 6;
			int sno = 1;
			int totalcount=0;
			double cmrevenubilled=0;
			double cmrevenueaccural=0;
			   for (UnfinishedvoyagecostBean values : bean1) {
					
				   int count2 = 0;
				   Row row2 = sheet1.createRow( rowNumberCount++);

					
				   Cell cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVessel_code());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVoyageno());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCommencedate());
						   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVesseloptr());
					
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getClosingrobq().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getClosingrobusd().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getPurchaseqty().doubleValue());
				  
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getPurchaseusd().doubleValue());
					//cmrevenubilled=cmrevenubilled+values.getCmrevenuebilled().doubleValue();
					
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getRobconsquan().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getRobconsusd().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getClosingbukq().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getClosingbukusd().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getQty1().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getQty2().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getQty3().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getQty4().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getUsd1().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getUsd2().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getUsd3().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getUsd4().doubleValue());
				//   cmrevenueaccural=cmrevenueaccural+values.getCmrevenueaccrual().doubleValue();
					
					//rowNumberCount = rowNumberCount + 1;
			   }
			   
			 /*  Row row3 = sheet1.createRow(rowNumberCount);	
			   
			   Cell cell2 = row3.createCell(totalcount);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue("Grand Total");
			   
			   cell2 = row3.createCell(totalcount+1);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(cmrevenubilled);
			   
			    cell2 = row3.createCell(totalcount+2);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(cmrevenueaccural);*/
				
					
					
		} catch (Exception e) {
			e.printStackTrace();
		}		
		
	}
	
	
	private void setExcelRowsmgo(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
		// TODO Auto-generated method stub
				//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
				
				UnfinishedvoyagecostBean bean2 =new UnfinishedvoyagecostBean();
				bean2.setCloseDate(objRequestBean.getCloseDate());
				bean2.setCompany(objRequestBean.getCompany());
				bean2.setFlag(objRequestBean.isFlag());
				List<UnfinishedvoyagecostBean> bean1=new ArrayList<>();
				bean1=reportdao.generatecostmgo(bean2);
			
				boolean successFlag = false;
				/*for (UnfinishedvoyagecostBean list : bean3) {
					successFlag = agencyTariffDetailService.refreshDataForAutoApproval(list.getVoyage_id());

				}*/
		try {
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(font1);
			//my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

		
			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);			
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			XSSFCellStyle my_style4 = wb.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
			my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			Font font3 = wb.createFont();
			font3.setFontHeight((short) 150);
			font3.setFontName("Arial");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 10);
			my_style4.setFont(font3);
			
			XSSFCellStyle my_style8 = wb.createCellStyle();
			Font font7 = wb.createFont();
			font7.setFontHeight((short) 50);
			font7.setFontName("Arial");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font7.setFontHeightInPoints((short) 10);

			
			my_style8.setFont(font7);
			//my_style2.setWrapText(true);
			my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			
			double number=0.00;
			int rowNumber1=1;
			int rowNumber2=2;
	
			
			int rowNumberCount = 6;
			int sno = 1;
			int totalcount=0;
			double cmrevenubilled=0;
			double cmrevenueaccural=0;
			   for (UnfinishedvoyagecostBean values : bean1) {
					
				   int count2 = 0;
				   Row row2 = sheet1.createRow( rowNumberCount++);

					
				   Cell cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVessel_code());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVoyageno());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCommencedate());
					
		
				   
		
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVesseloptr());
					
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getClosingrobq().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getClosingrobusd().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getPurchaseqty().doubleValue());
				  
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getPurchaseusd().doubleValue());
					//cmrevenubilled=cmrevenubilled+values.getCmrevenuebilled().doubleValue();
					
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getRobconsquan().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getRobconsusd().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getClosingbukq().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getClosingbukusd().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getQty1().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getQty2().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getQty3().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getQty4().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getUsd1().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getUsd2().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getUsd3().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getUsd4().doubleValue());
				//   cmrevenueaccural=cmrevenueaccural+values.getCmrevenueaccrual().doubleValue();
					
					//rowNumberCount = rowNumberCount + 1;
			   }
			   
			 /*  Row row3 = sheet1.createRow(rowNumberCount);	
			   
			   Cell cell2 = row3.createCell(totalcount);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue("Grand Total");
			   
			   cell2 = row3.createCell(totalcount+1);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(cmrevenubilled);
			   
			    cell2 = row3.createCell(totalcount+2);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(cmrevenueaccural);*/
				
					
					
		} catch (Exception e) {
			e.printStackTrace();
		}		
		
	}
	
	
	private void setExcelRowslsfo(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
		// TODO Auto-generated method stub
				//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
				
				UnfinishedvoyagecostBean bean2 =new UnfinishedvoyagecostBean();
				bean2.setCloseDate(objRequestBean.getCloseDate());
				bean2.setCompany(objRequestBean.getCompany());
				bean2.setFlag(objRequestBean.isFlag());
				List<UnfinishedvoyagecostBean> bean1=new ArrayList<>();
				bean1=reportdao.generatecostlsfo(bean2);
			
				boolean successFlag = false;
				/*for (UnfinishedvoyagecostBean list : bean3) {
					successFlag = agencyTariffDetailService.refreshDataForAutoApproval(list.getVoyage_id());

				}*/
		try {
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(font1);
			//my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
		
			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);			
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			XSSFCellStyle my_style4 = wb.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
			my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 150);
			font3.setFontName("Arial");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 10);
			my_style4.setFont(font3);
			
			XSSFCellStyle my_style8 = wb.createCellStyle();
			Font font7 = wb.createFont();
			font7.setFontHeight((short) 50);
			font7.setFontName("Arial");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font7.setFontHeightInPoints((short) 10);

			
			my_style8.setFont(font7);
			//my_style2.setWrapText(true);
			my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			
			double number=0.00;
			int rowNumber1=1;
			int rowNumber2=2;
	
			
			int rowNumberCount = 6;
			int sno = 1;
			int totalcount=0;
			double cmrevenubilled=0;
			double cmrevenueaccural=0;
			   for (UnfinishedvoyagecostBean values : bean1) {
					
				   int count2 = 0;
				   Row row2 = sheet1.createRow( rowNumberCount++);

					
				   Cell cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVessel_code());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVoyageno());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCommencedate());
					
			
				   
				
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVesseloptr());
					
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getClosingrobq().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getClosingrobusd().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getPurchaseqty().doubleValue());
				  
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getPurchaseusd().doubleValue());
					//cmrevenubilled=cmrevenubilled+values.getCmrevenuebilled().doubleValue();
					
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getRobconsquan().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getRobconsusd().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getClosingbukq().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getClosingbukusd().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getQty1().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getQty2().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getQty3().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getQty4().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getUsd1().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getUsd2().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getUsd3().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getUsd4().doubleValue());
				//   cmrevenueaccural=cmrevenueaccural+values.getCmrevenueaccrual().doubleValue();
					
					//rowNumberCount = rowNumberCount + 1;
			   }
			   
			 /*  Row row3 = sheet1.createRow(rowNumberCount);	
			   
			   Cell cell2 = row3.createCell(totalcount);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue("Grand Total");
			   
			   cell2 = row3.createCell(totalcount+1);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(cmrevenubilled);
			   
			    cell2 = row3.createCell(totalcount+2);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(cmrevenueaccural);*/
				
					
					
		} catch (Exception e) {
			e.printStackTrace();
		}		
		
	}
	
	private void setExcelRowsrobcost(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
		// TODO Auto-generated method stub
				//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
				
				UnfinishedvoyagecostBean bean2 =new UnfinishedvoyagecostBean();
				bean2.setCloseDate(objRequestBean.getCloseDate());
				bean2.setCompany(objRequestBean.getCompany());
				bean2.setFlag(objRequestBean.isFlag());
				List<UnfinishedvoyagecostBean> bean1=new ArrayList<>();
				bean1=reportdao.generatecostrob(bean2);
			
				boolean successFlag = false;
				/*for (UnfinishedvoyagecostBean list : bean3) {
					successFlag = agencyTariffDetailService.refreshDataForAutoApproval(list.getVoyage_id());

				}*/
		try {
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(font1);
			//my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
		
			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);			
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			XSSFCellStyle my_style4 = wb.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
			my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 150);
			font3.setFontName("Arial");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 10);
			my_style4.setFont(font3);
			
			XSSFCellStyle my_style8 = wb.createCellStyle();
			Font font7 = wb.createFont();
			font7.setFontHeight((short) 50);
			font7.setFontName("Arial");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font7.setFontHeightInPoints((short) 10);

			
			my_style8.setFont(font7);
			//my_style2.setWrapText(true);
			my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);	
			my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));


			
			double number=0.00;
			int rowNumber1=1;
			int rowNumber2=2;
	
			
			int rowNumberCount = 1;
			int sno = 1;
			int totalcount=6;
			double chirecost=0;
			double bunkercy=0;
			double insurancost=0;
			double portcost=0;
			double agencycost=0;
			double slotcost=0;
			double sharejv=0;
			double totalcost=0;

			   for (UnfinishedvoyagecostBean values : bean1) {
					
				   int count2 = 0;
				   Row row2 = sheet1.createRow( rowNumberCount++);

					
				   Cell cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVoyage_id());
					
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVesseloptr());
					
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getSector());
				  
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getActivityname());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCommencedate());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCompletiondate());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style8);
				   cell2.setCellValue(values.getCharter_cost().doubleValue());
				   chirecost=chirecost+values.getCharter_cost().doubleValue();
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style8);
				   cell2.setCellValue(values.getBunker_cy().doubleValue());
				   bunkercy=bunkercy+values.getBunker_cy().doubleValue();
				  
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getInsurance_cost().doubleValue());
					   insurancost=insurancost+values.getInsurance_cost().doubleValue();
					   
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getPort_cost().doubleValue());
					   portcost=portcost+values.getPort_cost().doubleValue();

					   
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getSlotcost());
					   slotcost=slotcost+values.getSlotcost();
					   
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getSharejv());
					   sharejv=sharejv+values.getSharejv();

					   
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getAgency_cost().doubleValue());
					   agencycost=agencycost+values.getAgency_cost().doubleValue();

					   
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getTotal_cost().doubleValue());
					   totalcost=totalcost+values.getTotal_cost().doubleValue();

					
					
					//rowNumberCount = rowNumberCount + 1;
			   }
			   
			   Row row3 = sheet1.createRow(rowNumberCount);	
			   
			   Cell cell2 = row3.createCell(0);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue("Total");
			   
			   cell2 = row3.createCell(totalcount);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(chirecost);
			   
			    cell2 = row3.createCell(totalcount+1);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(bunkercy);
			   
			   cell2 = row3.createCell(totalcount+2);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(insurancost);
			   
			   cell2 = row3.createCell(totalcount+3);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(portcost);
			   
			   cell2 = row3.createCell(totalcount+4);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(slotcost);
			   
			   cell2 = row3.createCell(totalcount+5);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(sharejv);
			   
			   cell2 = row3.createCell(totalcount+6);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(agencycost);
			   
			   cell2 = row3.createCell(totalcount+7);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(totalcost);
				
					
					
		} catch (Exception e) {
			e.printStackTrace();
		}		
		
	}
	
	
	
	private void setExcelRowsinsu(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
		// TODO Auto-generated method stub
				//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
				
				UnfinishedvoyagecostBean bean2 =new UnfinishedvoyagecostBean();
				bean2.setCloseDate(objRequestBean.getCloseDate());
				bean2.setCompany(objRequestBean.getCompany());
				List<UnfinishedvoyagecostBean> bean1=new ArrayList<>();
				bean1=reportdao.generatecostinsu(bean2);
			
				boolean successFlag = false;
				/*for (UnfinishedvoyagecostBean list : bean3) {
					successFlag = agencyTariffDetailService.refreshDataForAutoApproval(list.getVoyage_id());

				}*/
		try {
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(font1);
			//my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

		
			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);			
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			XSSFCellStyle my_style4 = wb.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
			my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 150);
			font3.setFontName("Arial");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 10);
			my_style4.setFont(font3);
			
			XSSFCellStyle my_style8 = wb.createCellStyle();
			Font font7 = wb.createFont();
			font7.setFontHeight((short) 50);
			font7.setFontName("Arial");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font7.setFontHeightInPoints((short) 10);

			
			my_style8.setFont(font7);
			//my_style2.setWrapText(true);
			my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			
			double number=0.00;
			int rowNumber1=1;
			int rowNumber2=2;
	
			
			int rowNumberCount = 5;
			int sno = 1;
			int totalcount=0;
			double cmrevenubilled=0;
			double cmrevenueaccural=0;
			   for (UnfinishedvoyagecostBean values : bean1) {
					
				   int count2 = 0;
				   Row row2 = sheet1.createRow( rowNumberCount++);

					
				   Cell cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVessel_id());
					
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVoyage_id());
					
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVesseloptr());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getSector());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCommencedate());
				  
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getInsurance_cost().doubleValue());
					//cmrevenubilled=cmrevenubilled+values.getCmrevenuebilled().doubleValue();
					
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getCmdays().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCminsurance().doubleValue());
				 //  cmrevenueaccural=cmrevenueaccural+values.getCmrevenueaccrual().doubleValue();
					
					//rowNumberCount = rowNumberCount + 1;
			   }
			   
			 /*  Row row3 = sheet1.createRow(rowNumberCount);	
			   
			   Cell cell2 = row3.createCell(totalcount);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue("Grand Total");
			   
			   cell2 = row3.createCell(totalcount+1);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(cmrevenubilled);
			   
			    cell2 = row3.createCell(totalcount+2);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(cmrevenueaccural);*/
				
					
					
		} catch (Exception e) {
			e.printStackTrace();
		}		
		
	}
	
	private void setExcelRowsswap(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
		// TODO Auto-generated method stub
				//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
				
				UnfinishedvoyagecostBean bean2 =new UnfinishedvoyagecostBean();
				bean2.setCloseDate(objRequestBean.getCloseDate());
				bean2.setCompany(objRequestBean.getCompany());
				List<UnfinishedvoyagecostBean> bean1=new ArrayList<>();
				bean1=reportdao.generatecostswap(bean2);
			
				boolean successFlag = false;
				/*for (UnfinishedvoyagecostBean list : bean3) {
					successFlag = agencyTariffDetailService.refreshDataForAutoApproval(list.getVoyage_id());

				}*/
		try {
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(font1);
			//my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
		
			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);			
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			XSSFCellStyle my_style4 = wb.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
			my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 150);
			font3.setFontName("Arial");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 10);
			my_style4.setFont(font3);
			
			XSSFCellStyle my_style8 = wb.createCellStyle();
			Font font7 = wb.createFont();
			font7.setFontHeight((short) 50);
			font7.setFontName("Arial");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font7.setFontHeightInPoints((short) 10);

			
			my_style8.setFont(font7);
			//my_style2.setWrapText(true);
			my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			
			double number=0.00;
			int rowNumber1=1;
			int rowNumber2=2;
	
			
			int rowNumberCount = 4;
			int sno = 1;
			int totalcount=0;
			double cmrevenubilled=0;
			double cmrevenueaccural=0;
			   for (UnfinishedvoyagecostBean values : bean1) {
					
				   int count2 = 0;
				 
				   Row row2 = sheet1.createRow( rowNumberCount++);

					
				   Cell cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(sno++);
					
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVoyage_id());
					
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVesseloptr());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getSector());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getSwapamounts().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCommencedate());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCompletiondate());
				  
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style8);
				   cell2.setCellValue(values.getCmdays().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getTotaldays().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCmrevenue().doubleValue());
			
			   }
			   
			 /*  Row row3 = sheet1.createRow(rowNumberCount);	
			   
			   Cell cell2 = row3.createCell(totalcount);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue("Grand Total");
			   
			   cell2 = row3.createCell(totalcount+1);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(cmrevenubilled);
			   
			    cell2 = row3.createCell(totalcount+2);
			   cell2.setCellStyle(my_style2);
			   cell2.setCellValue(cmrevenueaccural);*/
				
					
					
		} catch (Exception e) {
			e.printStackTrace();
		}		
		
	}
	
	private void setExcelRowsdf(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
		// TODO Auto-generated method stub
				//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
				
				UnfinishedvoyagecostBean bean2 =new UnfinishedvoyagecostBean();
				bean2.setCloseDate(objRequestBean.getCloseDate());
				bean2.setCompany(objRequestBean.getCompany());
				List<UnfinishedvoyagecostBean> bean1=new ArrayList<>();
				bean1=reportdao.generatecostdf(bean2);
			
				boolean successFlag = false;
				/*for (UnfinishedvoyagecostBean list : bean3) {
					successFlag = agencyTariffDetailService.refreshDataForAutoApproval(list.getVoyage_id());

				}*/
		try {
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(font1);
			//my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
		
			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);			
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			XSSFCellStyle my_style4 = wb.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
			my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 150);
			font3.setFontName("Arial");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 10);
			my_style4.setFont(font3);
			
			XSSFCellStyle my_style8 = wb.createCellStyle();
			Font font7 = wb.createFont();
			font7.setFontHeight((short) 50);
			font7.setFontName("Arial");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font7.setFontHeightInPoints((short) 10);

			
			my_style8.setFont(font7);
			my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			
			double number=0.00;
			int rowNumber1=1;
			int rowNumber2=2;
	
			
			int rowNumberCount = 4;
			int sno = 1;
			int totalcount=0;
			double cmrevenubilled=0;
			double cmrevenueaccural=0;
			   for (UnfinishedvoyagecostBean values : bean1) {
					
				   int count2 = 0;
				 
				   Row row2 = sheet1.createRow( rowNumberCount++);

				   Cell cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVoyage_id());
			
				    cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVesseloptr());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getShortname());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getInvoicedt());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getInvoice_no());
				   
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getDfamount().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCommencedate());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCompletiondate());
				  
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style8);
				   cell2.setCellValue(values.getCmdays().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getTotaldays().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCmrevenue().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCmrevenueaccrual().doubleValue());
			
			   }
			   			
					
					
		} catch (Exception e) {
			e.printStackTrace();
		}		
		
	}
	
	
	private void setExcelRowsslot(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
		// TODO Auto-generated method stub
				//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
				
				UnfinishedvoyagecostBean bean2 =new UnfinishedvoyagecostBean();
				bean2.setCloseDate(objRequestBean.getCloseDate());
				bean2.setCompany(objRequestBean.getCompany());
				List<UnfinishedvoyagecostBean> bean1=new ArrayList<>();
				bean1=reportdao.generatecostslot(bean2);
			
				boolean successFlag = false;
				/*for (UnfinishedvoyagecostBean list : bean3) {
					successFlag = agencyTariffDetailService.refreshDataForAutoApproval(list.getVoyage_id());

				}*/
		try {
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(font1);
			//my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

		
			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);			
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			XSSFCellStyle my_style4 = wb.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
			my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 150);
			font3.setFontName("Arial");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 10);
			my_style4.setFont(font3);
			
			XSSFCellStyle my_style8 = wb.createCellStyle();
			Font font7 = wb.createFont();
			font7.setFontHeight((short) 50);
			font7.setFontName("Arial");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font7.setFontHeightInPoints((short) 10);

			
			my_style8.setFont(font7);
			//my_style2.setWrapText(true);
			my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			
			double number=0.00;
			int rowNumber1=1;
			int rowNumber2=2;
	
			
			int rowNumberCount = 4;
			int sno = 1;
			int totalcount=0;
			double cmrevenubilled=0;
			double cmrevenueaccural=0;
			   for (UnfinishedvoyagecostBean values : bean1) {
					
				   int count2 = 0;
				 
				   Row row2 = sheet1.createRow( rowNumberCount++);

				   
				   Cell cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(sno++);
					
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVoyage_id());
					
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVesseloptr());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getSector());
			
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getSlotamount().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCommencedate());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCompletiondate());
				  
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style8);
				   cell2.setCellValue(values.getCmdays().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getTotaldays().doubleValue());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getCmrevenue().doubleValue());
			
			   }
			   			
					
					
		} catch (Exception e) {
			e.printStackTrace();
		}		
		
	}
	
	private void setExcelSubHeadercostlsfo(Sheet sheet3, XSSFCellStyle subHeaderStyle,UnfinishedvoyageBean objRequestBean) {
		try {

			String date=objRequestBean.getCloseDate()+" 23:59";	
			String value="On Board bunker as on "+date;
			
			Row row = sheet3.createRow(4);
			row.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			
			Row row1 = sheet3.createRow(5);
			row1.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			/*for (int i = 0; i < 46; i++) {
				excelsheet.autoSizeColumn(i);
			}*/
			int count = 0;
			Cell cell = row.createCell(count);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");
			sheet3.addMergedRegion(new CellRangeAddress(4, (short) 5, 0, (short) 0));

			cell = row.createCell(1);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ROB voyage");
			sheet3.addMergedRegion(new CellRangeAddress(4, (short) 5, 1, (short) 1));
			
			cell = row.createCell(2);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Commencement date of ROB Voyage");
			sheet3.addMergedRegion(new CellRangeAddress(4, (short) 5, 2, (short) 2));
			
			cell = row.createCell(3);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel Operator");
			sheet3.addMergedRegion(new CellRangeAddress(4, (short) 5, 3, (short) 3));

			cell = row.createCell(4);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Closing Rob for the completed voyage");
			sheet3.addMergedRegion(new CellRangeAddress(4,4, 4,5));

			cell = row.createCell(6);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Purchase");
			sheet3.addMergedRegion(new CellRangeAddress(4,4, 6,7));

			cell = row.createCell(8);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Rob Consumption");
			sheet3.addMergedRegion(new CellRangeAddress(4,4,8,9));

			cell = row.createCell(10);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Closing bunker");
			sheet3.addMergedRegion(new CellRangeAddress(4,4,10,11));
			
			cell = row.createCell(12);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(value);
			sheet3.addMergedRegion(new CellRangeAddress(4,4,12,15));
			
			cell = row.createCell(16);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Purchase rates");
			sheet3.addMergedRegion(new CellRangeAddress(4,4,16,19));

			cell = row1.createCell(4);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY");
			
			cell = row1.createCell(5);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD");
			
			cell = row1.createCell(6);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY");
			
			cell = row1.createCell(7);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD");
			
			cell = row1.createCell(8);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY");
			
			cell = row1.createCell(9);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD");
			
			cell = row1.createCell(10);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY");
			
			cell = row1.createCell(11);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD");

			cell = row1.createCell(12);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY-1");
			
			cell = row1.createCell(13);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY-2");
			
			cell = row1.createCell(14);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY-3");
			
			cell = row1.createCell(15);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY-4");
			
			cell = row1.createCell(16);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD-1");
			
			cell = row1.createCell(17);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD-2");
			
			cell = row1.createCell(18);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD-3");
			
			cell = row1.createCell(19);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD-4");


			

			
			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelSubHeadercostlsgo(Sheet sheet3, XSSFCellStyle subHeaderStyle,UnfinishedvoyageBean objRequestBean) {
		try {

			String date=objRequestBean.getCloseDate()+" 23:59";	
			String value="On Board bunker as on "+date;
			
			Row row = sheet3.createRow(4);
			row.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			
			Row row1 = sheet3.createRow(5);
			row1.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			/*for (int i = 0; i < 46; i++) {
				excelsheet.autoSizeColumn(i);
			}*/
			int count = 0;
			Cell cell = row.createCell(count);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");
			sheet3.addMergedRegion(new CellRangeAddress(4, (short) 5, 0, (short) 0));

			cell = row.createCell(1);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ROB voyage");
			sheet3.addMergedRegion(new CellRangeAddress(4, (short) 5, 1, (short) 1));
			
			cell = row.createCell(2);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Commencement date of ROB Voyage");
			sheet3.addMergedRegion(new CellRangeAddress(4, (short) 5, 2, (short) 2));
			
			cell = row.createCell(3);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel Operator");
			sheet3.addMergedRegion(new CellRangeAddress(4, (short) 5, 3, (short) 3));

			cell = row.createCell(4);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Closing Rob for the completed voyage");
			sheet3.addMergedRegion(new CellRangeAddress(4,4, 4,5));

			cell = row.createCell(6);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Purchase");
			sheet3.addMergedRegion(new CellRangeAddress(4,4, 6,7));

			cell = row.createCell(8);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Rob Consumption");
			sheet3.addMergedRegion(new CellRangeAddress(4,4,8,9));

			cell = row.createCell(10);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Closing bunker");
			sheet3.addMergedRegion(new CellRangeAddress(4,4,10,11));
			
			cell = row.createCell(12);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(value);
			sheet3.addMergedRegion(new CellRangeAddress(4,4,12,15));
			
			cell = row.createCell(16);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Purchase rates");
			sheet3.addMergedRegion(new CellRangeAddress(4,4,16,19));

			cell = row1.createCell(4);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY");
			
			cell = row1.createCell(5);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD");
			
			cell = row1.createCell(6);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY");
			
			cell = row1.createCell(7);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD");
			
			cell = row1.createCell(8);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY");
			
			cell = row1.createCell(9);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD");
			
			cell = row1.createCell(10);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY");
			
			cell = row1.createCell(11);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD");

			cell = row1.createCell(12);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY-1");
			
			cell = row1.createCell(13);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY-2");
			
			cell = row1.createCell(14);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY-3");
			
			cell = row1.createCell(15);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY-4");
			
			cell = row1.createCell(16);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD-1");
			
			cell = row1.createCell(17);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD-2");
			
			cell = row1.createCell(18);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD-3");
			
			cell = row1.createCell(19);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD-4");


			

			
			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelSubHeadercostmgo(Sheet sheet3, XSSFCellStyle subHeaderStyle,UnfinishedvoyageBean objRequestBean) {
		try {

			String date=objRequestBean.getCloseDate()+" 23:59";	
			String value="On Board bunker as on "+date;
			
			Row row = sheet3.createRow(4);
			row.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			
			Row row1 = sheet3.createRow(5);
			row1.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			/*for (int i = 0; i < 46; i++) {
				excelsheet.autoSizeColumn(i);
			}*/
			int count = 0;
			Cell cell = row.createCell(count);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");
			sheet3.addMergedRegion(new CellRangeAddress(4, (short) 5, 0, (short) 0));

			cell = row.createCell(1);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ROB voyage");
			sheet3.addMergedRegion(new CellRangeAddress(4, (short) 5, 1, (short) 1));
			
			cell = row.createCell(2);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Commencement date of ROB Voyage");
			sheet3.addMergedRegion(new CellRangeAddress(4, (short) 5, 2, (short) 2));
			
			cell = row.createCell(3);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel Operator");
			sheet3.addMergedRegion(new CellRangeAddress(4, (short) 5, 3, (short) 3));

			cell = row.createCell(4);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Closing Rob for the completed voyage");
			sheet3.addMergedRegion(new CellRangeAddress(4,4, 4,5));

			cell = row.createCell(6);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Purchase");
			sheet3.addMergedRegion(new CellRangeAddress(4,4, 6,7));

			cell = row.createCell(8);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Rob Consumption");
			sheet3.addMergedRegion(new CellRangeAddress(4,4,8,9));

			cell = row.createCell(10);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Closing bunker");
			sheet3.addMergedRegion(new CellRangeAddress(4,4,10,11));
			
			cell = row.createCell(12);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(value);
			sheet3.addMergedRegion(new CellRangeAddress(4,4,12,15));
			
			cell = row.createCell(16);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Purchase rates");
			sheet3.addMergedRegion(new CellRangeAddress(4,4,16,19));

			cell = row1.createCell(4);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY");
			
			cell = row1.createCell(5);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD");
			
			cell = row1.createCell(6);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY");
			
			cell = row1.createCell(7);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD");
			
			cell = row1.createCell(8);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY");
			
			cell = row1.createCell(9);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD");
			
			cell = row1.createCell(10);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY");
			
			cell = row1.createCell(11);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD");

			cell = row1.createCell(12);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY-1");
			
			cell = row1.createCell(13);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY-2");
			
			cell = row1.createCell(14);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY-3");
			
			cell = row1.createCell(15);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY-4");
			
			cell = row1.createCell(16);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD-1");
			
			cell = row1.createCell(17);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD-2");
			
			cell = row1.createCell(18);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD-3");
			
			cell = row1.createCell(19);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD-4");



			

			
			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelSubHeadercostvsfo(Sheet sheet3, XSSFCellStyle subHeaderStyle,UnfinishedvoyageBean objRequestBean) {
		try {

			String date=objRequestBean.getCloseDate()+" 23:59";	
			String value="On Board bunker as on "+date;
			
			Row row = sheet3.createRow(4);
			row.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			
			Row row1 = sheet3.createRow(5);
			row1.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			/*for (int i = 0; i < 46; i++) {
				excelsheet.autoSizeColumn(i);
			}*/
			int count = 0;
			Cell cell = row.createCell(count);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");
			sheet3.addMergedRegion(new CellRangeAddress(4, (short) 5, 0, (short) 0));

			cell = row.createCell(1);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ROB voyage");
			sheet3.addMergedRegion(new CellRangeAddress(4, (short) 5, 1, (short) 1));
			
			cell = row.createCell(2);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Commencement date of ROB Voyage");
			sheet3.addMergedRegion(new CellRangeAddress(4, (short) 5, 2, (short) 2));
			
			cell = row.createCell(3);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel Operator");
			sheet3.addMergedRegion(new CellRangeAddress(4, (short) 5, 3, (short) 3));

			cell = row.createCell(4);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Closing Rob for the completed voyage");
			sheet3.addMergedRegion(new CellRangeAddress(4,4, 4,5));

			cell = row.createCell(6);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Purchase");
			sheet3.addMergedRegion(new CellRangeAddress(4,4, 6,7));

			cell = row.createCell(8);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Rob Consumption");
			sheet3.addMergedRegion(new CellRangeAddress(4,4,8,9));

			cell = row.createCell(10);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Closing bunker");
			sheet3.addMergedRegion(new CellRangeAddress(4,4,10,11));
			
			cell = row.createCell(12);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue(value);
			sheet3.addMergedRegion(new CellRangeAddress(4,4,12,15));
			
			cell = row.createCell(16);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Purchase rates");
			sheet3.addMergedRegion(new CellRangeAddress(4,4,16,19));

			cell = row1.createCell(4);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY");
			
			cell = row1.createCell(5);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD");
			
			cell = row1.createCell(6);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY");
			
			cell = row1.createCell(7);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD");
			
			cell = row1.createCell(8);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY");
			
			cell = row1.createCell(9);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD");
			
			cell = row1.createCell(10);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY");
			
			cell = row1.createCell(11);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD");

			cell = row1.createCell(12);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY-1");
			
			cell = row1.createCell(13);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY-2");
			
			cell = row1.createCell(14);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY-3");
			
			cell = row1.createCell(15);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("QTY-4");
			
			cell = row1.createCell(16);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD-1");
			
			cell = row1.createCell(17);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD-2");
			
			cell = row1.createCell(18);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD-3");
			
			cell = row1.createCell(19);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("USD-4");


			
			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	private void setExcelSubHeadercostchire(Sheet sheet3, XSSFCellStyle subHeaderStyle,UnfinishedvoyageBean objRequestBean) {
		try {
			int count1 = 0;
			Row row1 = sheet3.createRow(3);
			String date=objRequestBean.getCloseDate()+" 00:00";	
			String closedate=jdbcTemplate.queryForObject("select TO_CHAR((to_timestamp('"+date+"', 'DD/MM/YYYY HH24:MI') + INTERVAL '1 day'), 'DD/MM/YYYY HH24:MI') as current_date1",String.class);
	
			Cell cell1 = row1.createCell(count1+1);
			cell1.setCellStyle(subHeaderStyle);
			sheet3.addMergedRegion(new CellRangeAddress(2, 2, 0, 4));
			cell1.setCellValue("YEAR/ MONTH ENDING");

			cell1 = row1.createCell(count1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(closedate);
			
			
			Row row = sheet3.createRow(4);
			row.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			/*for (int i = 0; i < 46; i++) {
				excelsheet.autoSizeColumn(i);
			}*/
			int count = 0;
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Rob Voyage");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Operator");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sector");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Commence time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Chire day");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Cm days");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CM charterhire");

			

			
			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelSubHeadercostrobhed(Sheet sheet3, XSSFCellStyle subHeaderStyle,UnfinishedvoyageBean objRequestBean) {
		try {
			int count1 = 0;
		/*	Row row1 = sheet3.createRow(3);
			String date=objRequestBean.getCloseDate()+" 23:59";	
			String closedate=jdbcTemplate.queryForObject("select TO_CHAR((to_timestamp('"+date+"', 'DD/MM/YYYY HH24:MI') + INTERVAL '1 day'), 'DD/MM/YYYY HH24:MI') as current_date1",String.class);
	
			Cell cell1 = row1.createCell(count1+1);
			cell1.setCellStyle(subHeaderStyle);
			sheet3.addMergedRegion(new CellRangeAddress(2, 2, 0, 4));
			cell1.setCellValue("YEAR/ MONTH ENDING");

			cell1 = row1.createCell(count1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(closedate);*/
			
			
			Row row = sheet3.createRow(0);
			row.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			/*for (int i = 0; i < 46; i++) {
				excelsheet.autoSizeColumn(i);
			}*/
			int count = 0;
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel Operator");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sector");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Activity");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Commence date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Completion time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Charter hire");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Bunker");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Insurance");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Port Dues");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Slot Frt");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Share of Jv");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Agency Fees");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total Cost");

			
			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelSubHeadercostinsu(Sheet sheet3, XSSFCellStyle subHeaderStyle,UnfinishedvoyageBean objRequestBean) {
		try {
			
			int count1 = 0;
			Row row1 = sheet3.createRow(3);
			
			String date=objRequestBean.getCloseDate()+" 00:00";	
			String closedate=jdbcTemplate.queryForObject("select TO_CHAR((to_timestamp('"+date+"', 'DD/MM/YYYY HH24:MI') + INTERVAL '1 day'), 'DD/MM/YYYY HH24:MI') as current_date1",String.class);
			
			Cell cell1 = row1.createCell(count1+1);
			cell1.setCellStyle(subHeaderStyle);
			sheet3.addMergedRegion(new CellRangeAddress(2, 2, 0, 4));
			cell1.setCellValue("YEAR/ MONTH ENDING");

			cell1 = row1.createCell(count1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(closedate);

			Row row = sheet3.createRow(4);
			row.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			/*for (int i = 0; i < 46; i++) {
				excelsheet.autoSizeColumn(i);
			}*/
			int count = 0;
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Rob Voyage");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Operator");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sector");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Commencement time");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Insurance/day");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Cm days");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CM Insurance");

			

			
			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelSubHeadercostdf(Sheet sheet3, XSSFCellStyle subHeaderStyle,UnfinishedvoyageBean objRequestBean) {
		try {
			
			int count1 = 0;
		/*	Row row1 = sheet3.createRow(3);
			
			String date=objRequestBean.getCloseDate()+" 00:00";	
			String closedate=jdbcTemplate.queryForObject("select TO_CHAR((to_timestamp('"+date+"', 'DD/MM/YYYY HH24:MI') + INTERVAL '1 day'), 'DD/MM/YYYY HH24:MI') as current_date1",String.class);
			
			Cell cell1 = row1.createCell(count1+1);
			cell1.setCellStyle(subHeaderStyle);
			sheet3.addMergedRegion(new CellRangeAddress(2, 2, 0, 4));
			cell1.setCellValue("YEAR/ MONTH ENDING");

			cell1 = row1.createCell(count1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(closedate);*/

			Row row = sheet3.createRow(3);
			row.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			/*for (int i = 0; i < 46; i++) {
				excelsheet.autoSizeColumn(i);
			}*/
			int count = 0;
			
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");
			
			
		    cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VESSEL OPERATOR");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CUSTOMER");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE DATE");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("INVOICE NUMBER");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DF VALUE");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("START DATE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("END DATE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CM DAYS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL RV DAYS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CM REVENUEBILLED");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CM REVENUEACCURALS");

			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelSubHeadercostswap(Sheet sheet3, XSSFCellStyle subHeaderStyle,UnfinishedvoyageBean objRequestBean) {
		try {
			
			int count1 = 0;
		/*	Row row1 = sheet3.createRow(3);
			
			String date=objRequestBean.getCloseDate()+" 00:00";	
			String closedate=jdbcTemplate.queryForObject("select TO_CHAR((to_timestamp('"+date+"', 'DD/MM/YYYY HH24:MI') + INTERVAL '1 day'), 'DD/MM/YYYY HH24:MI') as current_date1",String.class);
			
			Cell cell1 = row1.createCell(count1+1);
			cell1.setCellStyle(subHeaderStyle);
			sheet3.addMergedRegion(new CellRangeAddress(2, 2, 0, 4));
			cell1.setCellValue("YEAR/ MONTH ENDING");

			cell1 = row1.createCell(count1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(closedate);*/

			Row row = sheet3.createRow(3);
			row.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			/*for (int i = 0; i < 46; i++) {
				excelsheet.autoSizeColumn(i);
			}*/
			int count = 0;
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("NO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOYAGE");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OPERATOR");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SECTOR");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MARSALINER SHARE OF COST");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("START DATE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("END DATE");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CM DAYS");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL DAYS");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CM SWAP COST");

			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private void setExcelSubHeadercostslot(Sheet sheet3, XSSFCellStyle subHeaderStyle,UnfinishedvoyageBean objRequestBean) {
		try {
			
			int count1 = 0;
		/*	Row row1 = sheet3.createRow(3);
			
			String date=objRequestBean.getCloseDate()+" 00:00";	
			String closedate=jdbcTemplate.queryForObject("select TO_CHAR((to_timestamp('"+date+"', 'DD/MM/YYYY HH24:MI') + INTERVAL '1 day'), 'DD/MM/YYYY HH24:MI') as current_date1",String.class);
			
			Cell cell1 = row1.createCell(count1+1);
			cell1.setCellStyle(subHeaderStyle);
			sheet3.addMergedRegion(new CellRangeAddress(2, 2, 0, 4));
			cell1.setCellValue("YEAR/ MONTH ENDING");

			cell1 = row1.createCell(count1);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue(closedate);*/

			Row row = sheet3.createRow(3);
			row.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			/*for (int i = 0; i < 46; i++) {
				excelsheet.autoSizeColumn(i);
			}*/
			int count = 0;
			
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("NO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("VOYAGE");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OPERATOR");
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("SECTOR");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MARSALINER SHARE OF COST");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("START DATE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("END DATE");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CM DAYS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL DAYS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CM SLOT COST");

			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private void setExcelMainHeader(Sheet sheet3, XSSFCellStyle mainHeaderstyle) {
		Row row = sheet3.createRow(0);
		sheet3.addMergedRegion(new CellRangeAddress(0, 1, 0, 78));
		Cell cell = row.createCell( 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Freight Manifest");

	}
	
	private void setExcelMainHeader1(Sheet sheet3, XSSFCellStyle mainHeaderstyle) {
		Row row = sheet3.createRow(0);
		sheet3.addMergedRegion(new CellRangeAddress(0, 1, 0, 78));
		Cell cell = row.createCell( 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Freight Manifest");

	}
	
	private void setExcelMainHeadersum(Sheet sheet3, XSSFCellStyle mainHeaderstyle) {
		Row row = sheet3.createRow(0);
		sheet3.addMergedRegion(new CellRangeAddress(0, 1, 0, 10));
		Cell cell = row.createCell( 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("DF voyages");

	}

	
	
	private void setExcelMainHeadercoslsfo(Sheet sheet3, XSSFCellStyle mainHeaderstyle) {
		Row row = sheet3.createRow(0);
		sheet3.addMergedRegion(new CellRangeAddress(0, 1, 0, 19));
		Cell cell = row.createCell( 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("ROB BUNKER CALCULATION - LSFOIL");

	}
	
	
	
	
	private void setExcelMainHeadercoslsgo(Sheet sheet3, XSSFCellStyle mainHeaderstyle) {
		Row row = sheet3.createRow(0);
		sheet3.addMergedRegion(new CellRangeAddress(0, 1, 0, 19));
		Cell cell = row.createCell( 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("ROB BUNKER CALCULATION - LSGOIL");

	}
	
	private void setExcelMainHeadercosmgo(Sheet sheet3, XSSFCellStyle mainHeaderstyle) {
		Row row = sheet3.createRow(0);
		sheet3.addMergedRegion(new CellRangeAddress(0, 1, 0, 19));
		Cell cell = row.createCell( 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("ROB BUNKER CALCULATION - MGOIL");

	}
	
	private void setExcelMainHeadercosvsfo(Sheet sheet3, XSSFCellStyle mainHeaderstyle) {
		Row row = sheet3.createRow(0);
		sheet3.addMergedRegion(new CellRangeAddress(0, 1, 0, 19));
		Cell cell = row.createCell( 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("ROB BUNKER CALCULATION - FGOIL");

	}
	private void setExcelMainHeadercossum(Sheet sheet3, XSSFCellStyle mainHeaderstyle) {
		Row row = sheet3.createRow(0);
		sheet3.addMergedRegion(new CellRangeAddress(0, 1, 0, 7));
		Cell cell = row.createCell( 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("ROB CHIRE HIRE WORKING");

	}
	
	private void setExcelMainHeadercossumin(Sheet sheet3, XSSFCellStyle mainHeaderstyle) {
		Row row = sheet3.createRow(0);
		sheet3.addMergedRegion(new CellRangeAddress(0, 1, 0, 7));
		Cell cell = row.createCell( 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("ROB INSURANCE WORKING");

	}
	
	private void setExcelMainHeadercossumsl(Sheet sheet3, XSSFCellStyle mainHeaderstyle) {
		Row row = sheet3.createRow(0);
		sheet3.addMergedRegion(new CellRangeAddress(0, 1, 0, 9));
		Cell cell = row.createCell( 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("ROB SLOT COST WORKING");

	}
	
	
	
	private void setExcelMainHeadercossumdf(Sheet sheet3, XSSFCellStyle mainHeaderstyle) {
		Row row = sheet3.createRow(0);
		sheet3.addMergedRegion(new CellRangeAddress(0, 1, 0, 11));
		Cell cell = row.createCell( 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("ROB DF WORKING");

	}
	
	private void setExcelMainHeadercossumswap(Sheet sheet3, XSSFCellStyle mainHeaderstyle) {
		Row row = sheet3.createRow(0);
		sheet3.addMergedRegion(new CellRangeAddress(0, 1, 0, 9));
		Cell cell = row.createCell( 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("ROB SWAP WORKING");

	}
	
	private void setExcelSubHeader(Sheet sheet3, XSSFCellStyle subHeaderStyle) {
		try {

			Row row = sheet3.createRow(4);
			row.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			/*for (int i = 0; i < 46; i++) {
				excelsheet.autoSizeColumn(i);
			}*/
			int count = 0;
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Service");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FPOD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Loading No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BL No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice No.");
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice Dt.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("GInv. No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC Inv NO.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Debit Inv NO");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Credit Inv NO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Quotation No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Slot A/C");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sub Slot");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Stack");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Shipment");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI_20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI_40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO51_20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO51_40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("20'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("40'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WEIGHT");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WO No.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Special");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RH40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("DI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("MI40");

			/*
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("FLEXI-20");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("FLEXI-40");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("IM51-20");
			 * 
			 * cell = row.createCell(count++);
			 * cell.setCellStyle(subHeaderStyle); cell.setCellValue("IM51-40");
			 */

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG SL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ocean Freight(USD)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice Amt (USD)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
 			cell.setCellValue("GInv Amt (USD)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC Amt (USD)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Debit Amt (USD)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Credit Amt (USD)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total Amt(USD)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC REV");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("JEA / T/S Cost");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CMB COST");
			
/*			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S FREIGHT TRANSFER");
			*/
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("1 Leg T/S FREIGHT TRANSFER");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("2 Leg T/S FREIGHT INCOME");


			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sailing Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S Leg");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ORIGINAL POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ORIGINAL POD");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ex-Voyage");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice No.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Billing Terms");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Remarks");

			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("UnBilled Invoice Amount");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Unbilled Quotation No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Discharge Date");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD Arrival Date");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer Category");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("First Leg");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Second Leg");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Third Leg");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Fourth Leg");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Final Leg");

			
			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private void setExcelSubHeader1(Sheet sheet3, XSSFCellStyle subHeaderStyle, UnfinishedvoyageBean objRequestBean) {
		try {

			String date=objRequestBean.getCloseDate()+" 23:59";	
			Row row = sheet3.createRow(4);
			row.setHeight( (short) 700);
			subHeaderStyle.setWrapText(true);
			/*for (int i = 0; i < 46; i++) {
				excelsheet.autoSizeColumn(i);
			}*/
			int count = 0;
			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Vessel");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Service");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FPOD");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Loading No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BL No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice No.");
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice Dt.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("GInv. No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC Inv NO.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Debit Inv NO");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Credit Inv NO");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Quotation No.");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Slot A/C");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sub Slot");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Stack");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Shipment");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("M45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("D45");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("OOG40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("RI40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI_20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("FLEXI_40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO51_20");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("IMCO51_40");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("20'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("40'S");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TOTAL TEUS");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("WEIGHT");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ocean Freight(USD)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice Amt (USD)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
 			cell.setCellValue("GInv Amt (USD)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("PHC Amt (USD)");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Debit Amt (USD)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Credit Amt (USD)");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total Amt(USD)");
			
			/*cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("THC REV");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("JEA / T/S Cost");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CMB COST");*/
			

		
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("1 Leg T/S FREIGHT TRANSFER");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("2 Leg T/S FREIGHT INCOME");


			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sailing Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("T/S Leg");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ORIGINAL POL");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("ORIGINAL POD");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Ex-Voyage");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice No.");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Billing Terms");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Remarks");

			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("UnBilled Invoice Amount");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Unbilled Quotation No");

			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD Arrival Date");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Customer Category");
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("First Leg");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Second Leg");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Third Leg");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Fourth Leg");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Final Leg");


			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total Revenue");
			
			String closedate=jdbcTemplate.queryForObject("SELECT to_char(to_date('"+date+"','dd/mm/yyyy hh24:mi'), 'MON') as currentmon;",String.class);
			String closedate1=jdbcTemplate.queryForObject("SELECT to_char((to_date('"+date+"','dd/mm/yyyy hh24:mi') + interval '1 month'), 'MON') AS next_month_name;",String.class);
		

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total Revenue billed in "+closedate+" 2024");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Unbilled Revenue billed in "+closedate1+" 2024");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CM days");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Total days");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CM Revenue Billed");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CM Revenue Accural");

			
			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	private void setExcelRowsfls(Sheet sheet3, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean,
			XSSFCellStyle subHeaderStyle) {
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight( (short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints( (short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			short df = wb.createDataFormat().getFormat("dd/mm/yyyy");
			XSSFCellStyle my_style_dt = wb.createCellStyle();
			my_style_dt.setDataFormat(df);
			Font fontdt = wb.createFont();
			fontdt.setFontHeight( (short) 200);
			fontdt.setFontName("Arial");
			fontdt.setColor(HSSFColor.BLACK.index);
			fontdt.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontdt.setFontHeightInPoints( (short) 10);

			my_style_dt.setFont(fontdt);
			my_style_dt.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style_dt.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));


			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight( (short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints( (short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = wb.createCellStyle();
			Font font3 = wb.createFont();
			font3.setFontHeight( (short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints( (short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			totalStyle.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			totalStyle.setFillPattern(totalStyle.SOLID_FOREGROUND);
			totalStyle.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));


			XSSFCellStyle totalStyle1 = wb.createCellStyle();
			Font font4 = wb.createFont();
			font4.setFontHeight( (short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints( (short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			totalStyle1.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			totalStyle1.setFillPattern(totalStyle1.SOLID_FOREGROUND);
			totalStyle1.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));


			int rCount = 5;
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, stFLEXI20 = 0, stFLEXI40 = 0, tFLEXI20 = 0, tFLEXI40 = 0, stImco20 = 0, tImco20 = 0, stImco40 = 0, tImco40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0,stTotalAmt=0;
			double stThcrev= 0.0,tThcrev= 0.0,stJeacost= 0.0,tJeacost= 0.0,stCmbcost= 0.0,tCmbcost= 0.0,stTsFt= 0.0,tTsFt= 0.0,stFstLeg= 0.0,tFstLeg= 0.0,stSectLeg= 0.0,tSectLeg= 0.0;
			double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0;
			double stweight = 0.0, tWeight = 0.0, stOf = 0.0, tOf = 0.0, stIamt = 0.0, tIamt = 0.0, stPhcAmt = 0.0, tPhcAmt = 0.0, stDbtAmt = 0.0, tDbtAmt = 0.0,stGIamt=0.0,tGIamt=0.0,stCrtAmt = 0.0, tCrtAmt = 0.0,tTotalAmt=0;
			int globalGrandTotal = 0;
			subHeaderStyle.setWrapText(true);
			int count = 0;
		//	System.out.println("FM Excel List Size="+wb.getDynamicConList().size());
			//List<FreightManifestReportBean> freightManifestList = wb.getDynamicConList1();
			UnfinishedvoyagecostBean bean3 =new UnfinishedvoyagecostBean();
			List<UnfinishedvoyagecostBean> freightManifestList=new ArrayList<>();
			bean3.setCloseDate(objRequestBean.getCloseDate());
			freightManifestList=reportdao.generatecostsheet4(bean3);
			
			
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			for (int i = 0; i < freightManifestList.size(); i++) {
				/* oldPod = objBean.getPodId(); */

				if (i == 0) {

					Row row = sheet3.createRow(rCount);
					count = 0;
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getVesselName());
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getVoyage());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSectorName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPolId());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPodId());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFpod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getLoadingNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getBlno());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getInvoiceno());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getInvoicedt());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getGiNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPhcNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getDebitNo());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getCreditNoteNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getQuotationNO());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getMlo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSlotAc());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSubSlotName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getStackCode());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getShipment());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM20());
					stm20 += freightManifestList.get(i).getM20();
					tm20 += freightManifestList.get(i).getM20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM40());
					stm40 += freightManifestList.get(i).getM40();
					tm40 += freightManifestList.get(i).getM40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM45());
					stm45 += freightManifestList.get(i).getM45();
					tm45 += freightManifestList.get(i).getM45();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD20());
					std20 += freightManifestList.get(i).getD20();
					td20 += freightManifestList.get(i).getD20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD40());
					std40 += freightManifestList.get(i).getD40();
					td40 += freightManifestList.get(i).getD40();

					// System.out.println("sub tot" + std40 + "::gt=" + td40);

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD45());
					std45 += freightManifestList.get(i).getD45();
					td45 += freightManifestList.get(i).getD45();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getR20());
					str20 += freightManifestList.get(i).getR20();
					tr20 += freightManifestList.get(i).getR20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getR40());
					str40 += freightManifestList.get(i).getR40();
					tr40 += freightManifestList.get(i).getR40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getOOG201());
					stoog20 += freightManifestList.get(i).getOOG201();
					toog20 += freightManifestList.get(i).getOOG201();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getOOG401());
					stoog40 += freightManifestList.get(i).getOOG401();
					toog40 += freightManifestList.get(i).getOOG401();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getrI20());
					stri20 += freightManifestList.get(i).getrI20();
					tri20 += freightManifestList.get(i).getrI20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getrI40());
					stri40 += freightManifestList.get(i).getrI40();
					tri40 += freightManifestList.get(i).getrI40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getFlexi20());
					stFLEXI20 += freightManifestList.get(i).getFlexi20();
					tFLEXI20 += freightManifestList.get(i).getFlexi20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getFlexi40());
					stFLEXI40 += freightManifestList.get(i).getFlexi40();
					tFLEXI40 += freightManifestList.get(i).getFlexi40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getImco20());
					stImco20 += freightManifestList.get(i).getImco20();
					tImco20 += freightManifestList.get(i).getImco20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getImco40());
					stImco40 += freightManifestList.get(i).getImco40();
					tImco40 += freightManifestList.get(i).getImco40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getTwenty());
					stTotal20 += freightManifestList.get(i).getTwenty();
					tTotal20 += freightManifestList.get(i).getTwenty();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getForty());
					sTotal40 += freightManifestList.get(i).getForty();
					tTotal40 += freightManifestList.get(i).getForty();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getTotalTeus());
					stTotal += freightManifestList.get(i).getTotalTeus();
					tTotal += freightManifestList.get(i).getTotalTeus();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
					stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
					tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getWoNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getSpecial());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue((freightManifestList.get(i).getMh40()));
					stMH40 += freightManifestList.get(i).getMh40();
					tMH40 += freightManifestList.get(i).getMh40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getDh40());
					stDH40 += freightManifestList.get(i).getDh40();
					tDH40 += freightManifestList.get(i).getDh40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getRh40());
					stRH40 += freightManifestList.get(i).getRh40();
					tRH40 += freightManifestList.get(i).getRh40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
					stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
					tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
					stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
					tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getMi20());
					stMI20 += freightManifestList.get(i).getMi20();
					tMI20 += freightManifestList.get(i).getMi20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getMi40());
					stMI40 += freightManifestList.get(i).getMi40();
					tMI40 += freightManifestList.get(i).getMi40();

					/*
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue
					 * (freightManifestList.get(i).getFlexi40()); stFLEXI40 +=
					 * freightManifestList.get(i).getFlexi40(); tFLEXI40 +=
					 * stFLEXI40;
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue(freightManifestList.get(i).getIm20());
					 * stIm51 += freightManifestList.get(i).getIm20(); tIm51 +=
					 * stIm51;
					 * 
					 * cell = row.createCell(count++);
					 * cell.setCellStyle(my_style3);
					 * cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					 * cell.setCellValue(freightManifestList.get(i).getIm40());
					 * stIm40 += freightManifestList.get(i).getIm40(); tIm40 +=
					 * stIm40;
					 */

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
					stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
					toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getOceanFreight()));
					stOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());
					tOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()));
					stIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
					tIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getGiAmt()));
					stGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());
					tGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getPhcAmt()));
					stPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
					tPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getDebitAmt()));
					stDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
					tDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()));
					stCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					tCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					double totalAmt=Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())+Double.parseDouble(freightManifestList.get(i).getGiAmt())+
							Double.parseDouble(freightManifestList.get(i).getPhcAmt())+Double.parseDouble(freightManifestList.get(i).getDebitAmt())-
							Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					cell.setCellValue(totalAmt);
					stTotalAmt += totalAmt;
					tTotalAmt += totalAmt;

					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getThcrev());
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getJeacost()); 
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getCmbcost());
					stCmbcost += freightManifestList.get(i).getCmbcost();
					tCmbcost += freightManifestList.get(i).getCmbcost();
					stJeacost += freightManifestList.get(i).getJeacost();
					tJeacost += freightManifestList.get(i).getJeacost();
					stThcrev += freightManifestList.get(i).getThcrev();
					tThcrev += freightManifestList.get(i).getThcrev();
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getFreightinvoi());
					
					stTsFt += freightManifestList.get(i).getFreightinvoi();
					tTsFt += freightManifestList.get(i).getFreightinvoi();
					 
					
				/*	cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getFirstleg());
					*/
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getSecleg());
					
					/*stFstLeg += freightManifestList.get(i).getFirstleg();
					tFstLeg += freightManifestList.get(i).getFirstleg();*/
					stSectLeg += freightManifestList.get(i).getSecleg();
					tSectLeg += freightManifestList.get(i).getSecleg();
					
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style_dt);
					cell.setCellValue((freightManifestList.get(i).getSailing_dt1()));
					

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getTsFlag());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getOriginalPOL());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getOriginalPOD());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getExvoyage());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getTinvoiceno());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getBillingTerms());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getRemarks());

					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getTotalTeus()==0 && Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt())==0 && 
							Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())>0 ? -Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()):(freightManifestList.get(i).getUnbilledInvoiceAmount()));
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue( (freightManifestList.get(i).getUnbilledQuotatioNo()==null || freightManifestList.get(i).getUnbilledQuotatioNo().isEmpty())? "No Quote": freightManifestList.get(i).getUnbilledQuotatioNo() );
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getDischargedate());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPol_eta());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getMloCategory());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFirst_leg()!=null ? freightManifestList.get(i).getFirst_leg() : 0);
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSecond_leg()!=null ? freightManifestList.get(i).getSecond_leg() : 0);
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getThird_leg()!=null ? freightManifestList.get(i).getThird_leg() : 0);
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFourth_leg()!=null ? freightManifestList.get(i).getFourth_leg() : 0);
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFinal_leg()!=null ? freightManifestList.get(i).getFinal_leg() : 0);
					
				

					rCount = rCount + 1;

				} else {

					if (freightManifestList.get(i).getPodId().equals(freightManifestList.get(i - 1).getPodId())
							&& freightManifestList.get(i).getPolId().equals(freightManifestList.get(i - 1).getPolId())) {

						Row row1 = sheet3.createRow(rCount);
						count = 0;
						Cell cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getVesselName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getVoyage());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSectorName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPolId());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPodId());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFpod());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getLoadingNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getBlno());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getInvoiceno());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getInvoicedt());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getGiNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPhcNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getDebitNo());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getCreditNoteNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getQuotationNO());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getMlo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSlotAc());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSubSlotName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getStackCode());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getShipment());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM20());
						stm20 += freightManifestList.get(i).getM20();
						tm20 += freightManifestList.get(i).getM20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM40());
						stm40 += freightManifestList.get(i).getM40();
						tm40 += freightManifestList.get(i).getM40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM45());
						stm45 += freightManifestList.get(i).getM45();
						tm45 += freightManifestList.get(i).getM45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD20());
						std20 += freightManifestList.get(i).getD20();
						td20 += freightManifestList.get(i).getD20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD40());
						std40 += freightManifestList.get(i).getD40();
						td40 += freightManifestList.get(i).getD40();

						// System.out.println("sub tot" + std40 + "::gt=" +
						// td40);

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD45());
						std45 += freightManifestList.get(i).getD45();
						td45 += freightManifestList.get(i).getD45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getR20());
						str20 += freightManifestList.get(i).getR20();
						tr20 += freightManifestList.get(i).getR20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getR40());
						str40 += freightManifestList.get(i).getR40();
						tr40 += freightManifestList.get(i).getR40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getOOG201());
						stoog20 += freightManifestList.get(i).getOOG201();
						toog20 += freightManifestList.get(i).getOOG201();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getOOG401());
						stoog40 += freightManifestList.get(i).getOOG401();
						toog40 += freightManifestList.get(i).getOOG401();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getrI20());
						stri20 += freightManifestList.get(i).getrI20();
						tri20 += freightManifestList.get(i).getrI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getrI40());
						stri40 += freightManifestList.get(i).getrI40();
						tri40 += freightManifestList.get(i).getrI40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getFlexi20());
						stFLEXI20 += freightManifestList.get(i).getFlexi20();
						tFLEXI20 += freightManifestList.get(i).getFlexi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getFlexi40());
						stFLEXI40 += freightManifestList.get(i).getFlexi40();
						tFLEXI40 += freightManifestList.get(i).getFlexi40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getImco20());
						stImco20 += freightManifestList.get(i).getImco20();
						tImco20 += freightManifestList.get(i).getImco20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getImco40());
						stImco40 += freightManifestList.get(i).getImco40();
						tImco40 += freightManifestList.get(i).getImco40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getTwenty());
						stTotal20 += freightManifestList.get(i).getTwenty();
						tTotal20 += freightManifestList.get(i).getTwenty();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getForty());
						sTotal40 += freightManifestList.get(i).getForty();
						tTotal40 += freightManifestList.get(i).getForty();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getTotalTeus());
						stTotal += freightManifestList.get(i).getTotalTeus();
						tTotal += freightManifestList.get(i).getTotalTeus();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
						stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
						tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getWoNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getSpecial());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getMh40());
						stMH40 += freightManifestList.get(i).getMh40();
						tMH40 += freightManifestList.get(i).getMh40();
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getDh40());
						stDH40 += freightManifestList.get(i).getDh40();
						tDH40 += freightManifestList.get(i).getDh40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getRh40());
						stRH40 += freightManifestList.get(i).getRh40();
						tRH40 += freightManifestList.get(i).getRh40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
						stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
						tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
						;

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
						stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
						tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getMi20());
						stMI20 += freightManifestList.get(i).getMi20();
						tMI20 += freightManifestList.get(i).getMi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getMi40());
						stMI40 += freightManifestList.get(i).getMi40();
						tMI40 += freightManifestList.get(i).getMi40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
						stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
						toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getOceanFreight()));
						stOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());
						tOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()));
						stIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						tIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getGiAmt()));
						stGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());
						tGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getPhcAmt()));
						stPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
						tPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getDebitAmt()));
						stDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						tDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()));
						stCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						tCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						double totalAmt=Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())+Double.parseDouble(freightManifestList.get(i).getGiAmt())+
								Double.parseDouble(freightManifestList.get(i).getPhcAmt())+Double.parseDouble(freightManifestList.get(i).getDebitAmt())-
								Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						cell1.setCellValue(totalAmt);
						stTotalAmt += totalAmt;
						tTotalAmt += totalAmt;
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getThcrev());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getJeacost());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getCmbcost());
						
						stThcrev += freightManifestList.get(i).getThcrev();
						tThcrev += freightManifestList.get(i).getThcrev();
						stJeacost += freightManifestList.get(i).getJeacost();
						tJeacost += freightManifestList.get(i).getJeacost();
						stCmbcost += freightManifestList.get(i).getCmbcost();
						tCmbcost += freightManifestList.get(i).getCmbcost();
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getFreightinvoi());
						
						stTsFt += freightManifestList.get(i).getFreightinvoi();
						tTsFt += freightManifestList.get(i).getFreightinvoi();
						
					/*	cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getFirstleg());
						*/
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getSecleg());
						
					/*	stFstLeg += freightManifestList.get(i).getFirstleg();
						tFstLeg += freightManifestList.get(i).getFirstleg();*/
						stSectLeg += freightManifestList.get(i).getSecleg();
						tSectLeg += freightManifestList.get(i).getSecleg();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style_dt);
						cell1.setCellValue((freightManifestList.get(i).getSailing_dt1()));
						
				
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getTsFlag());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getOriginalPOL());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getOriginalPOD());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getExvoyage());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getTinvoiceno());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getBillingTerms());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getRemarks());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getTotalTeus()==0 && Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt())==0 && 
								Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())>0 ? -Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()):(freightManifestList.get(i).getUnbilledInvoiceAmount()));
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue( (freightManifestList.get(i).getUnbilledQuotatioNo()==null || freightManifestList.get(i).getUnbilledQuotatioNo().isEmpty())? "No Quote": freightManifestList.get(i).getUnbilledQuotatioNo()   );
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getDischargedate());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPol_eta());
						
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getMloCategory());
						
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFirst_leg() != null ? freightManifestList.get(i).getFirst_leg() : 0);
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSecond_leg() != null ? freightManifestList.get(i).getSecond_leg() : 0);
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getThird_leg() != null ? freightManifestList.get(i).getThird_leg() : 0);
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFourth_leg() != null ? freightManifestList.get(i).getFourth_leg() : 0);
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFinal_leg() != null ? freightManifestList.get(i).getFinal_leg() : 0);
						rCount = rCount + 1;
					} else {

						Row row2 = sheet3.createRow(rCount);
						count = 0;
						Cell cell2 = row2.createCell(count++);
						sheet3.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 19));
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue("Sub Total For " + freightManifestList.get(i - 1).getPodId());
						for (int c = count; c <= 19; c++) {
							cell2 = row2.createCell(c);
							cell2.setCellStyle(totalStyle);
							count++;
						}
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm20);
						stm20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm40);
						stm40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue(stm45);
						stm45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std20);
						std20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std40);
						std40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std45);
						std45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str20);
						str20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str40);
						str40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog20);
						stoog20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog40);
						stoog40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri20);
						stri20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri40);
						stri40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI20);
						stFLEXI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI40);
						stFLEXI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stImco20);
						stImco20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stImco40);
						stImco40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal20);
						stTotal20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(sTotal40);
						sTotal40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal);
						stTotal = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stweight);
						stweight = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMH40);
						stMH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDH40);
						stDH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stRH40);
						stRH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI20);
						stDI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI40);
						stDI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI20);
						stMI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI40);
						stMI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoogslotLoss);
						stoogslotLoss = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stOf);
						stOf = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stIamt);
						stIamt = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stGIamt);
						stGIamt = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stPhcAmt);
						stPhcAmt = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDbtAmt);
						stDbtAmt = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stCrtAmt);
						stCrtAmt = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotalAmt);
						stTotalAmt = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stThcrev);
						stThcrev = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stJeacost);
						stJeacost = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stCmbcost);
						stCmbcost = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTsFt);
						stTsFt = 0;
						/*cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFstLeg);
						stFstLeg = 0;*/
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stSectLeg);
						stSectLeg = 0;
						
					
						
					
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");


						rCount = rCount + 1;

						Row row3 = sheet3.createRow(rCount);
						count = 0;
						Cell cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getVesselName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getVoyage());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSectorName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPolId());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPodId());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFpod());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getLoadingNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getBlno());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getInvoiceno());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getInvoicedt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getGiNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPhcNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getDebitNo());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getCreditNoteNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getQuotationNO());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getMlo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSlotAc());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSubSlotName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getStackCode());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getShipment());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM20());
						stm20 += freightManifestList.get(i).getM20();
						tm20 += freightManifestList.get(i).getM20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM40());
						stm40 += freightManifestList.get(i).getM40();
						tm40 += freightManifestList.get(i).getM40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM45());
						stm45 += freightManifestList.get(i).getM45();
						tm45 += freightManifestList.get(i).getM45();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD20());
						std20 += freightManifestList.get(i).getD20();
						td20 += freightManifestList.get(i).getD20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD40());
						std40 += freightManifestList.get(i).getD40();
						td40 += freightManifestList.get(i).getD40();
						// System.out.println("sub tot" + std40 + "::gt=" +
						// td40);
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD45());
						std45 += freightManifestList.get(i).getD45();
						td45 += freightManifestList.get(i).getD45();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getR20());
						str20 += freightManifestList.get(i).getR20();
						tr20 += freightManifestList.get(i).getR20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getR40());
						str40 += freightManifestList.get(i).getR40();
						tr40 += freightManifestList.get(i).getR40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getOOG201());
						stoog20 += freightManifestList.get(i).getOOG201();
						toog20 += freightManifestList.get(i).getOOG201();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getOOG401());
						stoog40 += freightManifestList.get(i).getOOG401();
						toog40 += freightManifestList.get(i).getOOG401();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getrI20());
						stri20 += freightManifestList.get(i).getrI20();
						tri20 += freightManifestList.get(i).getrI20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getrI40());
						stri40 += freightManifestList.get(i).getrI40();
						tri40 += freightManifestList.get(i).getrI40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getFlexi20());
						stFLEXI20 += freightManifestList.get(i).getFlexi20();
						tFLEXI20 += freightManifestList.get(i).getFlexi20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getFlexi40());
						stFLEXI40 += freightManifestList.get(i).getFlexi40();
						tFLEXI40 += freightManifestList.get(i).getFlexi40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getImco20());
						stImco20 += freightManifestList.get(i).getImco20();
						tImco20 += freightManifestList.get(i).getImco20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getImco40());
						stImco40 += freightManifestList.get(i).getImco40();
						tImco40 += freightManifestList.get(i).getImco40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getTwenty());
						stTotal20 += freightManifestList.get(i).getTwenty();
						tTotal20 += freightManifestList.get(i).getTwenty();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getForty());
						sTotal40 += freightManifestList.get(i).getForty();
						tTotal40 += freightManifestList.get(i).getForty();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getTotalTeus());
						stTotal += freightManifestList.get(i).getTotalTeus();
						tTotal += freightManifestList.get(i).getTotalTeus();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
						stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
						tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getWoNo());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getSpecial());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getMh40());
						stMH40 += freightManifestList.get(i).getMh40();
						tMH40 += freightManifestList.get(i).getMh40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getDh40());
						stDH40 += freightManifestList.get(i).getDh40();
						tDH40 += freightManifestList.get(i).getDh40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getRh40());
						stRH40 += freightManifestList.get(i).getRh40();
						tRH40 += freightManifestList.get(i).getRh40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getD120()));
						stDI20 += Integer.parseInt(freightManifestList.get(i).getD120());
						tDI20 += Integer.parseInt(freightManifestList.get(i).getD120());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getD140()));
						stDI40 += Integer.parseInt(freightManifestList.get(i).getD140());
						tDI40 += Integer.parseInt(freightManifestList.get(i).getD140());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getMi20());
						stMI20 += freightManifestList.get(i).getMi20();
						tMI20 += freightManifestList.get(i).getMi20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getMi40());
						stMI40 += freightManifestList.get(i).getMi40();
						tMI40 += freightManifestList.get(i).getMi40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Integer.parseInt(freightManifestList.get(i).getOogSlotAc()));
						stoogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());
						toogslotLoss += Integer.parseInt(freightManifestList.get(i).getOogSlotAc());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getOceanFreight()));
						stOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());
						tOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()));
						stIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						tIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getGiAmt()));
						stGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());
						tGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getPhcAmt()));
						stPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
						tPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getDebitAmt()));
						stDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						tDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()));
						stCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						tCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						double totalAmt=Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())+Double.parseDouble(freightManifestList.get(i).getGiAmt())+
								Double.parseDouble(freightManifestList.get(i).getPhcAmt())+Double.parseDouble(freightManifestList.get(i).getDebitAmt())-
								Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						cell3.setCellValue(totalAmt);
						stTotalAmt += totalAmt;
						tTotalAmt += totalAmt;
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getThcrev());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getJeacost());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getCmbcost());

						stCmbcost += freightManifestList.get(i).getCmbcost();
						tCmbcost += freightManifestList.get(i).getCmbcost();
						stJeacost += freightManifestList.get(i).getJeacost();
						tJeacost += freightManifestList.get(i).getJeacost();
						stThcrev += freightManifestList.get(i).getThcrev();
						tThcrev += freightManifestList.get(i).getThcrev();
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getFreightinvoi());
						
						stTsFt += freightManifestList.get(i).getFreightinvoi();
						 tTsFt += freightManifestList.get(i).getFreightinvoi();
						
							/*cell3 = row3.createCell(count++);
							cell3.setCellStyle(my_style3);
							cell3.setCellValue(freightManifestList.get(i).getFirstleg());
							*/
							
							cell3 = row3.createCell(count++);
							cell3.setCellStyle(my_style3);
							cell3.setCellValue(freightManifestList.get(i).getSecleg());
							
						/*	stFstLeg += freightManifestList.get(i).getFirstleg();
							tFstLeg += freightManifestList.get(i).getFirstleg();*/
							stSectLeg += freightManifestList.get(i).getSecleg();
							tSectLeg += freightManifestList.get(i).getSecleg();
							
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style_dt);
						cell3.setCellValue((freightManifestList.get(i).getSailing_dt1()));

						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getTsFlag());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getOriginalPOL());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getOriginalPOD());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getExvoyage());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getTinvoiceno());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getBillingTerms());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getRemarks());

						
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getTotalTeus()==0 && Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt())==0 && 
								Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())>0 ? -Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()):(freightManifestList.get(i).getUnbilledInvoiceAmount()));
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue( (freightManifestList.get(i).getUnbilledQuotatioNo()==null || freightManifestList.get(i).getUnbilledQuotatioNo().isEmpty())? "No Quote": freightManifestList.get(i).getUnbilledQuotatioNo() );
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getDischargedate());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPol_eta());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getMloCategory());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFirst_leg() != null ? freightManifestList.get(i).getFirst_leg() : 0);

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSecond_leg() != null ? freightManifestList.get(i).getSecond_leg() : 0);

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getThird_leg() != null ? freightManifestList.get(i).getThird_leg() : 0);

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFourth_leg() != null ? freightManifestList.get(i).getFourth_leg() : 0);

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFinal_leg() != null ? freightManifestList.get(i).getFinal_leg() : 0);
						
						rCount = rCount + 1;
					}

				}

				if (i == freightManifestList.size() - 1) {

					Row row4 = sheet3.createRow(rCount);
					count = 0;
					Cell cell4 = row4.createCell(count++);
					sheet3.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 19));
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue("Sub Total For " + freightManifestList.get(i).getPodId());
					for (int c = count; c <= 19; c++) {
						cell4 = row4.createCell(c);
						cell4.setCellStyle(totalStyle);
						count++;
					}
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm20);
					stm20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm40);
					stm40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue(stm45);
					stm45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std20);
					std20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std40);
					std40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std45);
					std45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str20);
					str20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str40);
					str40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog20);
					stoog20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog40);
					stoog40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri20);
					stri20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri40);
					stri40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI20);
					stFLEXI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI40);
					stFLEXI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stImco20);
					stImco20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stImco40);
					stImco40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal20);
					stTotal20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(sTotal40);
					sTotal40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal);
					stTotal = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stweight);
					stweight = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMH40);
					stMH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDH40);
					stDH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stRH40);
					stRH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI20);
					stDI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI40);
					stDI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI20);
					stMI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI40);
					stMI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoogslotLoss);
					stoogslotLoss = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stOf);
					stOf = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stIamt);
					stIamt = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stGIamt);
					stGIamt = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stPhcAmt);
					stPhcAmt = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDbtAmt);
					stDbtAmt = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stCrtAmt);
					stCrtAmt = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotalAmt);
					stTotalAmt = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stThcrev);
					stThcrev = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stJeacost);
					stJeacost = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stCmbcost);
					stCmbcost = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTsFt);
					stTsFt = 0;
					
				/*	cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFstLeg);
					stFstLeg = 0;*/
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stSectLeg);
					stSectLeg = 0;				
					
					
									
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					rCount = rCount + 1;

					Row row5 = sheet3.createRow(rCount);
					count = 0;
					Cell cell5 = row5.createCell(count++);
					sheet3.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 19));
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue("Grand  Total ");
					for (int c = count; c <= 19; c++) {
						cell5 = row5.createCell(c);
						cell5.setCellStyle(totalStyle);
						count++;
					}

				

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm40);

					cell5 = row5.createCell(count++);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue(tm45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td40);
					System.out.println("gt=" + td40);
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tImco20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tImco40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tWeight);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tRH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toogslotLoss);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tOf);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tIamt);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tGIamt);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tPhcAmt);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDbtAmt);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tCrtAmt);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotalAmt);

					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tThcrev);
					
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tJeacost);
					
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tCmbcost);
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTsFt);
					
					/*cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFstLeg);*/
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tSectLeg);
					

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					rCount = rCount + 1;
					
				/*List<CommonUtilityBean> lbean=	wb.getLgeneralinvoiceDetail();
				  Double giCnAmt = 0.0;
				if(lbean!=null && lbean.size()>0){
					for(int g=0;g<lbean.size();g++){
						CommonUtilityBean bean=lbean.get(g);
				
					Row row6 = sheet3.createRow(rCount);
					count = 0;
					if(g==0){
						Cell cell6 = row6.createCell(count++);
						sheet3.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 7));
						cell6.setCellStyle(totalStyle);
						cell6.setCellValue("General Invoice Details ");
						cell6 = row6.createCell(8);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getId());
						
						cell6 = row6.createCell(9);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getVoyage_id());
						
						for(int r=10;r<13;r++){
							cell6 = row6.createCell(r);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue("");
						}
						cell6 = row6.createCell(13);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getCnNo());
						
						cell6 = row6.createCell(15);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getMloName());
						
						for(int r=16;r<=50;r++){
							cell6 = row6.createCell(r);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue("");
						}
						
						
					}else{
						Cell cell6 = row6.createCell(count++);
						sheet3.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 7));
						cell6.setCellStyle(totalStyle);
						cell6.setCellValue("");
						cell6 = row6.createCell(8);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getId());
						
						cell6 = row6.createCell(9);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getVoyage_id());
						
						for(int r=10;r<13;r++){
							cell6 = row6.createCell(r);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue("");
						}
						cell6 = row6.createCell(13);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getCnNo());
						
						cell6 = row6.createCell(15);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getMloName());
						for(int r=16;r<=50;r++){
							cell6 = row6.createCell(r);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue("");
						}
					}
					System.out.println("bean.getId()"+bean.getId());
					count = 51;
					Cell cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style3);
					cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell6.setCellValue(Double.parseDouble(bean.getText()));

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(bean.getCnAmt());
					giCnAmt = giCnAmt+bean.getCnAmt();
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					 

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					 

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(bean.getSubject());
					

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					rCount=rCount+1;
					
					}
					
				}*/
						/*	Row  row6 = sheet3.createRow(rCount);
					count = 0;
					Cell cell6 = row6.createCell(count++);
					sheet3.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 50));
					cell6.setCellStyle(totalStyle);
					cell6.setCellValue("General Invoice Amount ");
					count = 51;
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell6.setCellValue(wb.getGeneralInvAmount());

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(giCnAmt);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(wb.getGeneralInvAmount()+tTotalAmt-giCnAmt);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(tThcrev);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(tJeacost);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(tCmbcost);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue("");

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue("");

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					
					globalGrandTotal = rCount + 2;*/
				}

			}

			//slotCalculationMethodVesselandVoyage(sheet3, wb, wb, globalGrandTotal, subHeaderStyle);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	
	
	private void setExcelRowsfls1(Sheet sheet3, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean,
			XSSFCellStyle subHeaderStyle) {
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight( (short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints( (short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			short df = wb.createDataFormat().getFormat("dd/mm/yyyy");
			XSSFCellStyle my_style_dt = wb.createCellStyle();
			my_style_dt.setDataFormat(df);
			Font fontdt = wb.createFont();
			fontdt.setFontHeight( (short) 200);
			fontdt.setFontName("Arial");
			fontdt.setColor(HSSFColor.BLACK.index);
			fontdt.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontdt.setFontHeightInPoints( (short) 10);

			my_style_dt.setFont(fontdt);
			my_style_dt.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style_dt.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight( (short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints( (short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));


			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = wb.createCellStyle();
			Font font3 = wb.createFont();
			font3.setFontHeight( (short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints( (short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			totalStyle.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			totalStyle.setFillPattern(totalStyle.SOLID_FOREGROUND);
			totalStyle.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));


			XSSFCellStyle totalStyle1 = wb.createCellStyle();
			Font font4 = wb.createFont();
			font4.setFontHeight( (short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints( (short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			totalStyle1.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			totalStyle1.setFillPattern(totalStyle1.SOLID_FOREGROUND);
			totalStyle1.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));


			int rCount = 5;
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, stFLEXI20 = 0, stFLEXI40 = 0, tFLEXI20 = 0, tFLEXI40 = 0, stImco20 = 0, tImco20 = 0, stImco40 = 0, tImco40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0,stTotalAmt=0;
			double stThcrev= 0.0,tThcrev= 0.0,stJeacost= 0.0,tJeacost= 0.0,stCmbcost= 0.0,tCmbcost= 0.0,stTsFt= 0.0,tTsFt= 0.0,stFstLeg= 0.0,tFstLeg= 0.0,stSectLeg= 0.0,tSectLeg= 0.0;
			double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0;
			double stweight = 0.0, tWeight = 0.0, stOf = 0.0, tOf = 0.0, stIamt = 0.0, tIamt = 0.0, stPhcAmt = 0.0, tPhcAmt = 0.0, stDbtAmt = 0.0, tDbtAmt = 0.0,stGIamt=0.0,tGIamt=0.0,stCrtAmt = 0.0, tCrtAmt = 0.0,tTotalAmt=0;
			int globalGrandTotal = 0;
			double totalrevenue=0,totalrevenuebil23=0, totalunandbilled=0, cmrevenubilled=0, cmrevenueaccural=0;
			subHeaderStyle.setWrapText(true);
			int count = 0;
		//	System.out.println("FM Excel List Size="+wb.getDynamicConList().size());
			//List<FreightManifestReportBean> freightManifestList = wb.getDynamicConList1();
			UnfinishedvoyagecostBean bean3 =new UnfinishedvoyagecostBean();
			List<UnfinishedvoyagecostBean> freightManifestList=new ArrayList<>();
			bean3.setCloseDate(objRequestBean.getCloseDate());
			bean3.setCompany(objRequestBean.getCompany());
			freightManifestList=reportdao.generatecostsheet5(bean3);
			
			
			
			
			SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
			for (int i = 0; i < freightManifestList.size(); i++) {
				/* oldPod = objBean.getPodId(); */

				if (i == 0) {

					Row row = sheet3.createRow(rCount);
					count = 0;
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getVesselName());
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getVoyage());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSectorName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPolId());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPodId());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFpod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getLoadingNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getBlno());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getInvoiceno());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getInvoicedt());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getGiNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPhcNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getDebitNo());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getCreditNoteNo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getQuotationNO());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getMlo());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSlotAc());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSubSlotName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getStackCode());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getShipment());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM20());
					stm20 += freightManifestList.get(i).getM20();
					tm20 += freightManifestList.get(i).getM20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM40());
					stm40 += freightManifestList.get(i).getM40();
					tm40 += freightManifestList.get(i).getM40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getM45());
					stm45 += freightManifestList.get(i).getM45();
					tm45 += freightManifestList.get(i).getM45();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD20());
					std20 += freightManifestList.get(i).getD20();
					td20 += freightManifestList.get(i).getD20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD40());
					std40 += freightManifestList.get(i).getD40();
					td40 += freightManifestList.get(i).getD40();

					// System.out.println("sub tot" + std40 + "::gt=" + td40);

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getD45());
					std45 += freightManifestList.get(i).getD45();
					td45 += freightManifestList.get(i).getD45();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getR20());
					str20 += freightManifestList.get(i).getR20();
					tr20 += freightManifestList.get(i).getR20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getR40());
					str40 += freightManifestList.get(i).getR40();
					tr40 += freightManifestList.get(i).getR40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getOOG201());
					stoog20 += freightManifestList.get(i).getOOG201();
					toog20 += freightManifestList.get(i).getOOG201();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getOOG401());
					stoog40 += freightManifestList.get(i).getOOG401();
					toog40 += freightManifestList.get(i).getOOG401();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getrI20());
					stri20 += freightManifestList.get(i).getrI20();
					tri20 += freightManifestList.get(i).getrI20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getrI40());
					stri40 += freightManifestList.get(i).getrI40();
					tri40 += freightManifestList.get(i).getrI40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getFlexi20());
					stFLEXI20 += freightManifestList.get(i).getFlexi20();
					tFLEXI20 += freightManifestList.get(i).getFlexi20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getFlexi40());
					stFLEXI40 += freightManifestList.get(i).getFlexi40();
					tFLEXI40 += freightManifestList.get(i).getFlexi40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getImco20());
					stImco20 += freightManifestList.get(i).getImco20();
					tImco20 += freightManifestList.get(i).getImco20();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getImco40());
					stImco40 += freightManifestList.get(i).getImco40();
					tImco40 += freightManifestList.get(i).getImco40();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getTwenty());
					stTotal20 += freightManifestList.get(i).getTwenty();
					tTotal20 += freightManifestList.get(i).getTwenty();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getForty());
					sTotal40 += freightManifestList.get(i).getForty();
					tTotal40 += freightManifestList.get(i).getForty();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(freightManifestList.get(i).getTotalTeus());
					stTotal += freightManifestList.get(i).getTotalTeus();
					tTotal += freightManifestList.get(i).getTotalTeus();

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
					stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
					tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());


					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getOceanFreight()));
					stOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());
					tOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()));
					stIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
					tIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getGiAmt()));
					stGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());
					tGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getPhcAmt()));
					stPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
					tPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getDebitAmt()));
					stDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
					tDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()));
					stCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					tCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					double totalAmt=Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())+Double.parseDouble(freightManifestList.get(i).getGiAmt())+
							Double.parseDouble(freightManifestList.get(i).getPhcAmt())+Double.parseDouble(freightManifestList.get(i).getDebitAmt())-
							Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
					cell.setCellValue(totalAmt);
					stTotalAmt += totalAmt;
					tTotalAmt += totalAmt;

					
				/*	cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getThcrev());
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getJeacost()); 
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getCmbcost());
					stCmbcost += freightManifestList.get(i).getCmbcost();
					tCmbcost += freightManifestList.get(i).getCmbcost();
					stJeacost += freightManifestList.get(i).getJeacost();
					tJeacost += freightManifestList.get(i).getJeacost();
					stThcrev += freightManifestList.get(i).getThcrev();
					tThcrev += freightManifestList.get(i).getThcrev();*/
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getFreightinvoi());
					
					stTsFt += freightManifestList.get(i).getFreightinvoi();
					tTsFt += freightManifestList.get(i).getFreightinvoi();
					 
					
				/*	cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getFirstleg());
					*/
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellValue(freightManifestList.get(i).getSecleg());
					
					/*stFstLeg += freightManifestList.get(i).getFirstleg();
					tFstLeg += freightManifestList.get(i).getFirstleg();*/
					stSectLeg += freightManifestList.get(i).getSecleg();
					tSectLeg += freightManifestList.get(i).getSecleg();
					
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style_dt);
					cell.setCellValue((freightManifestList.get(i).getSailing_dt1()));
					

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getTsFlag());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getOriginalPOL());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getOriginalPOD());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getExvoyage());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getTinvoiceno());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getBillingTerms());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getRemarks());
					

					
					/*cell = row.createCell(count++);
					cell.setCellStyle(my_style2);

					double cellValue;
					if (freightManifestList.get(i).getTotalTeus() == 0 && Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()) == 0 &&
					        Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()) > 0 &&
					        freightManifestList.get(i).getCastatus().equalsIgnoreCase("1") &&
					        !freightManifestList.get(i).getCastatus().equalsIgnoreCase("CANottobeInvoiced")) {
					    cellValue = -Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
					} else {
					    cellValue = freightManifestList.get(i).getUnbilledInvoiceAmount();
					}

					cell.setCellValue(cellValue);*/
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue((freightManifestList.get(i).getUnbilledInvoiceAmount()));
					
					/*cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getTotalTeus()==0 && Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt())==0 && 
							Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())>0 && !freightManifestList.get(i).getCastatus().equalsIgnoreCase("CANottobeInvoiced") ? -Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()):(freightManifestList.get(i).getUnbilledInvoiceAmount()));*/
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue( (freightManifestList.get(i).getUnbilledQuotatioNo()==null || freightManifestList.get(i).getUnbilledQuotatioNo().isEmpty())? "No Quote": freightManifestList.get(i).getUnbilledQuotatioNo() );

				
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getPol_eta());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getMloCategory());
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFirst_leg()!=null ? freightManifestList.get(i).getFirst_leg() : 0);
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getSecond_leg()!=null ? freightManifestList.get(i).getSecond_leg() : 0);
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getThird_leg()!=null ? freightManifestList.get(i).getThird_leg() : 0);
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFourth_leg()!=null ? freightManifestList.get(i).getFourth_leg() : 0);
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getFinal_leg()!=null ? freightManifestList.get(i).getFinal_leg() : 0);

				
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getTotalrevenue());
					totalrevenue=totalrevenue+freightManifestList.get(i).getTotalrevenue();
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getTotalrevenuethird());
					totalrevenuebil23=totalrevenuebil23+freightManifestList.get(i).getTotalrevenuethird();
					
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getUnandbilledfour());
					totalunandbilled=totalunandbilled+freightManifestList.get(i).getUnandbilledfour();
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getCmdays());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getTotaldays());
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getCmrevenuebilled());
					cmrevenubilled=cmrevenubilled+freightManifestList.get(i).getCmrevenuebilled();
					
					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(freightManifestList.get(i).getCmrevenueaccrual());
					cmrevenueaccural=cmrevenueaccural+freightManifestList.get(i).getCmrevenueaccrual();

					
				

					rCount = rCount + 1;

				} else {

					if (freightManifestList.get(i).getPodId().equals(freightManifestList.get(i - 1).getPodId())
							&& freightManifestList.get(i).getPolId().equals(freightManifestList.get(i - 1).getPolId())) {

						Row row1 = sheet3.createRow(rCount);
						count = 0;
						Cell cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getVesselName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getVoyage());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSectorName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPolId());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPodId());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFpod());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getLoadingNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getBlno());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getInvoiceno());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getInvoicedt());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getGiNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPhcNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getDebitNo());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getCreditNoteNo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getQuotationNO());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getMlo());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSlotAc());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSubSlotName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getStackCode());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getShipment());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM20());
						stm20 += freightManifestList.get(i).getM20();
						tm20 += freightManifestList.get(i).getM20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM40());
						stm40 += freightManifestList.get(i).getM40();
						tm40 += freightManifestList.get(i).getM40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getM45());
						stm45 += freightManifestList.get(i).getM45();
						tm45 += freightManifestList.get(i).getM45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD20());
						std20 += freightManifestList.get(i).getD20();
						td20 += freightManifestList.get(i).getD20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD40());
						std40 += freightManifestList.get(i).getD40();
						td40 += freightManifestList.get(i).getD40();

						// System.out.println("sub tot" + std40 + "::gt=" +
						// td40);

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getD45());
						std45 += freightManifestList.get(i).getD45();
						td45 += freightManifestList.get(i).getD45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getR20());
						str20 += freightManifestList.get(i).getR20();
						tr20 += freightManifestList.get(i).getR20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getR40());
						str40 += freightManifestList.get(i).getR40();
						tr40 += freightManifestList.get(i).getR40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getOOG201());
						stoog20 += freightManifestList.get(i).getOOG201();
						toog20 += freightManifestList.get(i).getOOG201();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getOOG401());
						stoog40 += freightManifestList.get(i).getOOG401();
						toog40 += freightManifestList.get(i).getOOG401();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getrI20());
						stri20 += freightManifestList.get(i).getrI20();
						tri20 += freightManifestList.get(i).getrI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getrI40());
						stri40 += freightManifestList.get(i).getrI40();
						tri40 += freightManifestList.get(i).getrI40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getFlexi20());
						stFLEXI20 += freightManifestList.get(i).getFlexi20();
						tFLEXI20 += freightManifestList.get(i).getFlexi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getFlexi40());
						stFLEXI40 += freightManifestList.get(i).getFlexi40();
						tFLEXI40 += freightManifestList.get(i).getFlexi40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getImco20());
						stImco20 += freightManifestList.get(i).getImco20();
						tImco20 += freightManifestList.get(i).getImco20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getImco40());
						stImco40 += freightManifestList.get(i).getImco40();
						tImco40 += freightManifestList.get(i).getImco40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getTwenty());
						stTotal20 += freightManifestList.get(i).getTwenty();
						tTotal20 += freightManifestList.get(i).getTwenty();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getForty());
						sTotal40 += freightManifestList.get(i).getForty();
						tTotal40 += freightManifestList.get(i).getForty();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(freightManifestList.get(i).getTotalTeus());
						stTotal += freightManifestList.get(i).getTotalTeus();
						tTotal += freightManifestList.get(i).getTotalTeus();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
						stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
						tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getOceanFreight()));
						stOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());
						tOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()));
						stIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						tIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getGiAmt()));
						stGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());
						tGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getPhcAmt()));
						stPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
						tPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getDebitAmt()));
						stDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						tDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()));
						stCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						tCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						double totalAmt=Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())+Double.parseDouble(freightManifestList.get(i).getGiAmt())+
								Double.parseDouble(freightManifestList.get(i).getPhcAmt())+Double.parseDouble(freightManifestList.get(i).getDebitAmt())-
								Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						cell1.setCellValue(totalAmt);
						stTotalAmt += totalAmt;
						tTotalAmt += totalAmt;
						
				/*		cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getThcrev());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getJeacost());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getCmbcost());
						
						stThcrev += freightManifestList.get(i).getThcrev();
						tThcrev += freightManifestList.get(i).getThcrev();
						stJeacost += freightManifestList.get(i).getJeacost();
						tJeacost += freightManifestList.get(i).getJeacost();
						stCmbcost += freightManifestList.get(i).getCmbcost();
						tCmbcost += freightManifestList.get(i).getCmbcost();*/
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getFreightinvoi());
						
						stTsFt += freightManifestList.get(i).getFreightinvoi();
						tTsFt += freightManifestList.get(i).getFreightinvoi();
						
					/*	cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getFirstleg());
						*/
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(freightManifestList.get(i).getSecleg());
						
					/*	stFstLeg += freightManifestList.get(i).getFirstleg();
						tFstLeg += freightManifestList.get(i).getFirstleg();*/
						stSectLeg += freightManifestList.get(i).getSecleg();
						tSectLeg += freightManifestList.get(i).getSecleg();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style_dt);
						cell1.setCellValue((freightManifestList.get(i).getSailing_dt1()));
						
				
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getTsFlag());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getOriginalPOL());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getOriginalPOD());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getExvoyage());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getTinvoiceno());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getBillingTerms());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getRemarks());
						
						
					/*	cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);

						double cellValue;
						if (freightManifestList.get(i).getTotalTeus() == 0 && Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()) == 0 &&
						        Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()) > 0 &&
						        freightManifestList.get(i).getCastatus().equalsIgnoreCase("1") &&
						        !freightManifestList.get(i).getCastatus().equalsIgnoreCase("CANottobeInvoiced")) {
						    cellValue = -Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						} else {
						    cellValue = freightManifestList.get(i).getUnbilledInvoiceAmount();
						}

						cell1.setCellValue(cellValue);
		*/
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue((freightManifestList.get(i).getUnbilledInvoiceAmount()));

						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue( (freightManifestList.get(i).getUnbilledQuotatioNo()==null || freightManifestList.get(i).getUnbilledQuotatioNo().isEmpty())? "No Quote": freightManifestList.get(i).getUnbilledQuotatioNo() );

						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getPol_eta());
						
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getMloCategory());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFirst_leg() != null ? freightManifestList.get(i).getFirst_leg() : 0);
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getSecond_leg() != null ? freightManifestList.get(i).getSecond_leg() : 0);
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getThird_leg() != null ? freightManifestList.get(i).getThird_leg() : 0);
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFourth_leg() != null ? freightManifestList.get(i).getFourth_leg() : 0);
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getFinal_leg() != null ? freightManifestList.get(i).getFinal_leg() : 0);
						
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getTotalrevenue());
						totalrevenue=totalrevenue+freightManifestList.get(i).getTotalrevenue();

						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getTotalrevenuethird());
						totalrevenuebil23=totalrevenuebil23+freightManifestList.get(i).getTotalrevenuethird();

						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getUnandbilledfour());
						totalunandbilled=totalunandbilled+freightManifestList.get(i).getUnandbilledfour();

						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getCmdays());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getTotaldays());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getCmrevenuebilled());
						cmrevenubilled=cmrevenubilled+freightManifestList.get(i).getCmrevenuebilled();

						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(freightManifestList.get(i).getCmrevenueaccrual());
						cmrevenueaccural=cmrevenueaccural+freightManifestList.get(i).getCmrevenueaccrual();
						rCount = rCount + 1;
					} else {

						/*Row row2 = sheet3.createRow(rCount);
						count = 0;
						Cell cell2 = row2.createCell(count++);
						sheet3.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 19));
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue("Sub Total For " + freightManifestList.get(i - 1).getPodId());
						for (int c = count; c <= 19; c++) {
							cell2 = row2.createCell(c);
							cell2.setCellStyle(totalStyle);
							count++;
						}
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm20);
						stm20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm40);
						stm40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue(stm45);
						stm45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std20);
						std20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std40);
						std40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std45);
						std45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str20);
						str20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str40);
						str40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog20);
						stoog20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog40);
						stoog40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri20);
						stri20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri40);
						stri40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI20);
						stFLEXI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI40);
						stFLEXI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stImco20);
						stImco20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stImco40);
						stImco40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal20);
						stTotal20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(sTotal40);
						sTotal40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal);
						stTotal = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stweight);
						stweight = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stOf);
						stOf = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stIamt);
						stIamt = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stGIamt);
						stGIamt = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stPhcAmt);
						stPhcAmt = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDbtAmt);
						stDbtAmt = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stCrtAmt);
						stCrtAmt = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotalAmt);
						stTotalAmt = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stThcrev);
						stThcrev = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stJeacost);
						stJeacost = 0;
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stCmbcost);
						stCmbcost = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTsFt);
						stTsFt = 0;
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFstLeg);
						stFstLeg = 0;
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stSectLeg);
						stSectLeg = 0;
						
					
						
					
						
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue("");
						
						
						


						rCount = rCount + 1;*/

						Row row3 = sheet3.createRow(rCount);
						count = 0;
						Cell cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getVesselName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getVoyage());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSectorName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPolId());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPodId());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFpod());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getLoadingNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getBlno());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getInvoiceno());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getInvoicedt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getGiNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPhcNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getDebitNo());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getCreditNoteNo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getQuotationNO());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getMlo());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSlotAc());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSubSlotName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getStackCode());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getShipment());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM20());
						stm20 += freightManifestList.get(i).getM20();
						tm20 += freightManifestList.get(i).getM20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM40());
						stm40 += freightManifestList.get(i).getM40();
						tm40 += freightManifestList.get(i).getM40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getM45());
						stm45 += freightManifestList.get(i).getM45();
						tm45 += freightManifestList.get(i).getM45();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD20());
						std20 += freightManifestList.get(i).getD20();
						td20 += freightManifestList.get(i).getD20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD40());
						std40 += freightManifestList.get(i).getD40();
						td40 += freightManifestList.get(i).getD40();
						// System.out.println("sub tot" + std40 + "::gt=" +
						// td40);
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getD45());
						std45 += freightManifestList.get(i).getD45();
						td45 += freightManifestList.get(i).getD45();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getR20());
						str20 += freightManifestList.get(i).getR20();
						tr20 += freightManifestList.get(i).getR20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getR40());
						str40 += freightManifestList.get(i).getR40();
						tr40 += freightManifestList.get(i).getR40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getOOG201());
						stoog20 += freightManifestList.get(i).getOOG201();
						toog20 += freightManifestList.get(i).getOOG201();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getOOG401());
						stoog40 += freightManifestList.get(i).getOOG401();
						toog40 += freightManifestList.get(i).getOOG401();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getrI20());
						stri20 += freightManifestList.get(i).getrI20();
						tri20 += freightManifestList.get(i).getrI20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getrI40());
						stri40 += freightManifestList.get(i).getrI40();
						tri40 += freightManifestList.get(i).getrI40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getFlexi20());
						stFLEXI20 += freightManifestList.get(i).getFlexi20();
						tFLEXI20 += freightManifestList.get(i).getFlexi20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getFlexi40());
						stFLEXI40 += freightManifestList.get(i).getFlexi40();
						tFLEXI40 += freightManifestList.get(i).getFlexi40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getImco20());
						stImco20 += freightManifestList.get(i).getImco20();
						tImco20 += freightManifestList.get(i).getImco20();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getImco40());
						stImco40 += freightManifestList.get(i).getImco40();
						tImco40 += freightManifestList.get(i).getImco40();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getTwenty());
						stTotal20 += freightManifestList.get(i).getTwenty();
						tTotal20 += freightManifestList.get(i).getTwenty();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getForty());
						sTotal40 += freightManifestList.get(i).getForty();
						tTotal40 += freightManifestList.get(i).getForty();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(freightManifestList.get(i).getTotalTeus());
						stTotal += freightManifestList.get(i).getTotalTeus();
						tTotal += freightManifestList.get(i).getTotalTeus();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getWeight()));
						stweight += Double.parseDouble(freightManifestList.get(i).getWeight());
						tWeight += Double.parseDouble(freightManifestList.get(i).getWeight());

						
					
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getOceanFreight()));
						stOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());
						tOf += Double.parseDouble(freightManifestList.get(i).getOceanFreight());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()));
						stIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						tIamt += Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getGiAmt()));
						stGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());
						tGIamt += Double.parseDouble(freightManifestList.get(i).getGiAmt());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getPhcAmt()));
						stPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());
						tPhcAmt += Double.parseDouble(freightManifestList.get(i).getPhcAmt());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getDebitAmt()));
						stDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						tDbtAmt += Double.parseDouble(freightManifestList.get(i).getDebitAmt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()));
						stCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						tCrtAmt += Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						double totalAmt=Double.parseDouble(freightManifestList.get(i).getInvoiceAmt())+Double.parseDouble(freightManifestList.get(i).getGiAmt())+
								Double.parseDouble(freightManifestList.get(i).getPhcAmt())+Double.parseDouble(freightManifestList.get(i).getDebitAmt())-
								Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt());
						cell3.setCellValue(totalAmt);
						stTotalAmt += totalAmt;
						tTotalAmt += totalAmt;
						
						/*cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getThcrev());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getJeacost());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getCmbcost());

						stCmbcost += freightManifestList.get(i).getCmbcost();
						tCmbcost += freightManifestList.get(i).getCmbcost();
						stJeacost += freightManifestList.get(i).getJeacost();
						tJeacost += freightManifestList.get(i).getJeacost();
						stThcrev += freightManifestList.get(i).getThcrev();
						tThcrev += freightManifestList.get(i).getThcrev();*/
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellValue(freightManifestList.get(i).getFreightinvoi());
						
						stTsFt += freightManifestList.get(i).getFreightinvoi();
						 tTsFt += freightManifestList.get(i).getFreightinvoi();
						
							/*cell3 = row3.createCell(count++);
							cell3.setCellStyle(my_style3);
							cell3.setCellValue(freightManifestList.get(i).getFirstleg());
							*/
							
							cell3 = row3.createCell(count++);
							cell3.setCellStyle(my_style3);
							cell3.setCellValue(freightManifestList.get(i).getSecleg());
							
						/*	stFstLeg += freightManifestList.get(i).getFirstleg();
							tFstLeg += freightManifestList.get(i).getFirstleg();*/
							stSectLeg += freightManifestList.get(i).getSecleg();
							tSectLeg += freightManifestList.get(i).getSecleg();
							
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style_dt);
						cell3.setCellValue((freightManifestList.get(i).getSailing_dt1()));

						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getTsFlag());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getOriginalPOL());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getOriginalPOD());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getExvoyage());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getTinvoiceno());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getBillingTerms());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getRemarks());

						/*cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);

						double cellValue;
						if (freightManifestList.get(i).getTotalTeus() == 0 && Double.parseDouble(freightManifestList.get(i).getCreditNoteAmt()) == 0 &&
						        Double.parseDouble(freightManifestList.get(i).getInvoiceAmt()) > 0 &&
						        freightManifestList.get(i).getCastatus().equalsIgnoreCase("1") &&
						        !freightManifestList.get(i).getCastatus().equalsIgnoreCase("CANottobeInvoiced")) {
						    cellValue = -Double.parseDouble(freightManifestList.get(i).getInvoiceAmt());
						} else {
						    cellValue = freightManifestList.get(i).getUnbilledInvoiceAmount();
						}

						cell3.setCellValue(cellValue);*/
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue((freightManifestList.get(i).getUnbilledInvoiceAmount()));
						

						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue( (freightManifestList.get(i).getUnbilledQuotatioNo()==null || freightManifestList.get(i).getUnbilledQuotatioNo().isEmpty())? "No Quote": freightManifestList.get(i).getUnbilledQuotatioNo() );

						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getPol_eta());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getMloCategory());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFirst_leg() != null ? freightManifestList.get(i).getFirst_leg() : 0);

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getSecond_leg() != null ? freightManifestList.get(i).getSecond_leg() : 0);

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getThird_leg() != null ? freightManifestList.get(i).getThird_leg() : 0);

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFourth_leg() != null ? freightManifestList.get(i).getFourth_leg() : 0);

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getFinal_leg() != null ? freightManifestList.get(i).getFinal_leg() : 0);
						
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getTotalrevenue());
						totalrevenue=totalrevenue+freightManifestList.get(i).getTotalrevenue();

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getTotalrevenuethird());
						totalrevenuebil23=totalrevenuebil23+freightManifestList.get(i).getTotalrevenuethird();

						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getUnandbilledfour());
						totalunandbilled=totalunandbilled+freightManifestList.get(i).getUnandbilledfour();


						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getCmdays());


						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getTotaldays());
						
					
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getCmrevenuebilled());
						cmrevenubilled=cmrevenubilled+freightManifestList.get(i).getCmrevenuebilled();
						

						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(freightManifestList.get(i).getCmrevenueaccrual());
						cmrevenueaccural=cmrevenueaccural+freightManifestList.get(i).getCmrevenueaccrual();

						rCount = rCount + 1;
					}

				}

				if (i == freightManifestList.size() - 1) {

				/*	Row row4 = sheet3.createRow(rCount);
					count = 0;
					Cell cell4 = row4.createCell(count++);
					sheet3.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 19));
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue("Sub Total For " + freightManifestList.get(i).getPodId());
					for (int c = count; c <= 19; c++) {
						cell4 = row4.createCell(c);
						cell4.setCellStyle(totalStyle);
						count++;
					}
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm20);
					stm20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm40);
					stm40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue(stm45);
					stm45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std20);
					std20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std40);
					std40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std45);
					std45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str20);
					str20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str40);
					str40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog20);
					stoog20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog40);
					stoog40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri20);
					stri20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri40);
					stri40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI20);
					stFLEXI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI40);
					stFLEXI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stImco20);
					stImco20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stImco40);
					stImco40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal20);
					stTotal20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(sTotal40);
					sTotal40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal);
					stTotal = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stweight);
					stweight = 0;		
			
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stOf);
					stOf = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stIamt);
					stIamt = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stGIamt);
					stGIamt = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stPhcAmt);
					stPhcAmt = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDbtAmt);
					stDbtAmt = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stCrtAmt);
					stCrtAmt = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotalAmt);
					stTotalAmt = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stThcrev);
					stThcrev = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stJeacost);
					stJeacost = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stCmbcost);
					stCmbcost = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTsFt);
					stTsFt = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFstLeg);
					stFstLeg = 0;
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stSectLeg);
					stSectLeg = 0;				
					
					
									
					
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue("");
					
					
				
					
					
					
					rCount = rCount + 1;*/

					Row row5 = sheet3.createRow(rCount);
					count = 0;
					Cell cell5 = row5.createCell(count++);
					sheet3.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 19));
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue("Grand  Total ");
					for (int c = count; c <= 19; c++) {
						cell5 = row5.createCell(c);
						cell5.setCellStyle(totalStyle);
						count++;
					}

				

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm40);

					cell5 = row5.createCell(count++);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue(tm45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td40);
					System.out.println("gt=" + td40);
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tImco20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tImco40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tWeight);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tOf);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tIamt);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tGIamt);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tPhcAmt);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDbtAmt);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tCrtAmt);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotalAmt);

					
				/*	cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tThcrev);
					
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tJeacost);
					
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tCmbcost);*/
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTsFt);
					
					/*cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFstLeg);*/
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tSectLeg);
					

					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue(totalrevenue);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue(totalrevenuebil23);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue(totalunandbilled);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue("");
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue(cmrevenubilled);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue(cmrevenueaccural);
					
					rCount = rCount + 1;
					
				/*List<CommonUtilityBean> lbean=	wb.getLgeneralinvoiceDetail();
				  Double giCnAmt = 0.0;
				if(lbean!=null && lbean.size()>0){
					for(int g=0;g<lbean.size();g++){
						CommonUtilityBean bean=lbean.get(g);
				
					Row row6 = sheet3.createRow(rCount);
					count = 0;
					if(g==0){
						Cell cell6 = row6.createCell(count++);
						sheet3.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 7));
						cell6.setCellStyle(totalStyle);
						cell6.setCellValue("General Invoice Details ");
						cell6 = row6.createCell(8);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getId());
						
						cell6 = row6.createCell(9);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getVoyage_id());
						
						for(int r=10;r<13;r++){
							cell6 = row6.createCell(r);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue("");
						}
						cell6 = row6.createCell(13);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getCnNo());
						
						cell6 = row6.createCell(15);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getMloName());
						
						for(int r=16;r<=50;r++){
							cell6 = row6.createCell(r);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue("");
						}
						
						
					}else{
						Cell cell6 = row6.createCell(count++);
						sheet3.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 7));
						cell6.setCellStyle(totalStyle);
						cell6.setCellValue("");
						cell6 = row6.createCell(8);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getId());
						
						cell6 = row6.createCell(9);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getVoyage_id());
						
						for(int r=10;r<13;r++){
							cell6 = row6.createCell(r);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue("");
						}
						cell6 = row6.createCell(13);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getCnNo());
						
						cell6 = row6.createCell(15);					 
						cell6.setCellStyle(my_style2);
						cell6.setCellValue(bean.getMloName());
						for(int r=16;r<=50;r++){
							cell6 = row6.createCell(r);					 
							cell6.setCellStyle(my_style2);
							cell6.setCellValue("");
						}
					}
					System.out.println("bean.getId()"+bean.getId());
					count = 51;
					Cell cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style3);
					cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell6.setCellValue(Double.parseDouble(bean.getText()));

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(bean.getCnAmt());
					giCnAmt = giCnAmt+bean.getCnAmt();
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					 

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					 

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6.setCellValue(bean.getSubject());
					

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(my_style2);
					rCount=rCount+1;
					
					}
					
				}*/
						/*	Row  row6 = sheet3.createRow(rCount);
					count = 0;
					Cell cell6 = row6.createCell(count++);
					sheet3.addMergedRegion(new CellRangeAddress( rCount,  rCount, 0, 50));
					cell6.setCellStyle(totalStyle);
					cell6.setCellValue("General Invoice Amount ");
					count = 51;
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell6.setCellValue(wb.getGeneralInvAmount());

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(giCnAmt);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(wb.getGeneralInvAmount()+tTotalAmt-giCnAmt);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(tThcrev);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(tJeacost);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue(tCmbcost);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue("");

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6.setCellValue("");

					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);	
					
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					cell6 = row6.createCell(count++);
					cell6.setCellStyle(totalStyle1);
					
					globalGrandTotal = rCount + 2;*/
				}

			}

			//slotCalculationMethodVesselandVoyage(sheet3, wb, wb, globalGrandTotal, subHeaderStyle);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	


			private void setExcelRows(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
		// TODO Auto-generated method stub
				//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
				List<UnfinishedvoyageBean> bean=new ArrayList<>();
				bean=reportdao.generateExcelReport(objRequestBean);
				UnfinishedvoyagecostBean bean2 =new UnfinishedvoyagecostBean();
				bean2.setCloseDate(objRequestBean.getCloseDate());
				List<UnfinishedvoyagecostBean> bean1=new ArrayList<>();
				bean1=reportdao.generatecost(bean2);
				List<UnfinishedvoyagecostBean> bean3=new ArrayList<>();
				bean3=reportdao.getvoyage(bean2);
				boolean successFlag = false;
				/*for (UnfinishedvoyagecostBean list : bean3) {
					successFlag = agencyTariffDetailService.refreshDataForAutoApproval(list.getVoyage_id());

				}*/
		try {
			
			XSSFCellStyle my_style2 = wb.createCellStyle();
			Font font1 = wb.createFont();
			font1.setFontHeight((short) 50);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			
			my_style2.setFont(font1);
			//my_style2.setWrapText(true);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
		
			XSSFCellStyle my_style3 = wb.createCellStyle();
			Font font2 = wb.createFont();
			font2.setFontHeight((short) 150);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);			
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			
			XSSFCellStyle my_style4 = wb.createCellStyle();
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
			my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			Font font3 = wb.createFont();
			font3.setFontHeight((short) 150);
			font3.setFontName("Arial");
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setFontHeightInPoints((short) 10);
			my_style4.setFont(font3);
			
			XSSFCellStyle my_style8 = wb.createCellStyle();
			Font font7 = wb.createFont();
			font7.setFontHeight((short) 50);
			font7.setFontName("Arial");
			font7.setColor(HSSFColor.BLACK.index);
			font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font7.setFontHeightInPoints((short) 10);

			
			my_style8.setFont(font7);
			//my_style2.setWrapText(true);
			my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));			
			
			double number=0.00;
			int rowNumber1=1;
			int rowNumber2=2;
			 Row row0 = sheet1.createRow(rowNumber1);
			 int count = 0;
					
				Cell cell = row0.createCell(count++);
				cell.setCellStyle(subHeaderStyle);
				cell.setCellValue("ROB REVENUE APPORTIONMENT");
				
				Row row1 = sheet1.createRow(rowNumber2);
				int count1=0;
						
					Cell cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue("VOYAGE");
					
					cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue("POL");
					
					cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue("POD");
					
					cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue("SAILING DATE");
					
					cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue("REVENUE BILLED");

					
					cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue("POD ARRIVAL DATE");
					
					if(objRequestBean.getMonth().equalsIgnoreCase("1")){
					cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue("No of Days during the month");
					}else{
						cell1 = row1.createCell(count1++);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue("No of Days during the year");
					}
					
					cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue("Total Days");
					
					
					cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue("Total Teus");
					
					if(objRequestBean.getMonth().equalsIgnoreCase("1")){
					cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue("Revenue for the CM");
					}else{
						cell1 = row1.createCell(count1++);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue("Revenue for the CY");
					}
					
					if(objRequestBean.getMonth().equalsIgnoreCase("1")){
					cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue("Unbilled Revenue for the CM");
					}else{
						cell1 = row1.createCell(count1++);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue("Unbilled Revenue for the CY");
					}
					
					if(objRequestBean.getMonth().equalsIgnoreCase("1")){
					cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue("Revenue for the NM");
					}else{
						cell1 = row1.createCell(count1++);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue("Revenue for the NY");
					}
					
					if(objRequestBean.getMonth().equalsIgnoreCase("1")){
					cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue("Unbilled Revenue for the NM");
					}else{
						cell1 = row1.createCell(count1++);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue("Unbilled Revenue for the NY");
					}
	
					cell1 = row1.createCell(count1++);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue("Actual Completed date");
			
			int rowNumberCount = 3;
			int sno = 1;
			   for (UnfinishedvoyageBean values : bean) {
					
				   int count2 = 0;
				   Row row2 = sheet1.createRow( rowNumberCount++);

				   /*Cell cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);					
				   cell2.setCellValue(sno++);*/
					
				   Cell cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVoyage_id());
					
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getPol());

				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getPod());
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getSailing_dt());
				   
				   if(values.getSumrev()!=null){
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style8);
				   cell2.setCellValue(values.getSumrev().doubleValue());
				   }else{
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(number);
				   }
				   
					//cell.setCellValue(((BigDecimal) values.get("tc_amount")).doubleValue());

				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getPod_eta());
				   
				   /*cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getNoofdays());*/
				   
				   if(values.getCy_duration_in_days()!=null){
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style8);
				   cell2.setCellValue(values.getCy_duration_in_days());
				   }else{
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(number);
				   }
				   
				   if(values.getDuration_in_days()!=null){
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style8);
				   cell2.setCellValue(values.getDuration_in_days().doubleValue());
				   }else{
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(number);
					}
				   
				   if(values.getTotaltues()!=null){
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getTotaltues().doubleValue());
					   }
				   else{
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(number);
					}
				   
				   if(values.getSumcyrev()!=null){
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style8);
				   cell2.setCellValue(values.getSumcyrev().doubleValue());
				   }
			   else{
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style8);
				   cell2.setCellValue(number);
				}
				   
				   
				   if(values.getSumcyunbill()!=null){
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getSumcyunbill().doubleValue());
					   }
				   else{
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(number);
					}
				   
				   if(values.getSumnyrev()!=null){
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getSumnyrev().doubleValue());
					   }
				   else{
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(number);
					}
				   
				   if(values.getNyunbill()!=null){
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(values.getNyunbill().doubleValue());
					   }
				   else{
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style8);
					   cell2.setCellValue(number);
					}
				   
				   cell2 = row2.createCell(count2++);
				   cell2.setCellStyle(my_style2);
				   cell2.setCellValue(values.getVoyage_completion_dt());
					
					//rowNumberCount = rowNumberCount + 1;
			   }
			   
			   int rowNumberCount1 = rowNumberCount+1;
			   
			   Row row4 = sheet1.createRow(rowNumberCount1);
				 int count3 = 0;
						
					Cell cell4 = row4.createCell(count3++);
					cell4.setCellStyle(subHeaderStyle);
					cell4.setCellValue("ROB COST APPORTIONMENT");
					
					cell4 = row4.createCell(count3++);
					cell4.setCellStyle(subHeaderStyle);
					cell4.setCellValue("");
					
					int rowNumberCount2 = rowNumberCount1+1;
					
					Row row5 = sheet1.createRow(rowNumberCount2);
					int count5=0;
							
						Cell cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("VOYAGE");
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("POL");
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("POD");
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("POL ARRIVAL DATE");
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("POD ARRIVAL DATE");

						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("Sector");
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("Vessel Operator");
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("Transit Days+ Port stay");
						
						if(objRequestBean.getMonth().equalsIgnoreCase("1")){
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("Days during the CM");
						}else{
							cell5 = row5.createCell(count5++);
							cell5.setCellStyle(my_style4);
							cell5.setCellValue("Days during the CY");
						}
						
						if(objRequestBean.getMonth().equalsIgnoreCase("1")){
							cell5 = row5.createCell(count5++);
							cell5.setCellStyle(my_style4);
							cell5.setCellValue("Days during the NM");
							}else{
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("Days during the NY");
							}
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("ROB @ POL");
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("ROB @ POD");
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("FOIL CONS");
						
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("perday consumption");
						
						if(objRequestBean.getMonth().equalsIgnoreCase("1")){
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("BUNKER CM");
						}else{
							cell5 = row5.createCell(count5++);
							cell5.setCellStyle(my_style4);
							cell5.setCellValue("BUNKER CY");
						}
						
						if(objRequestBean.getMonth().equalsIgnoreCase("1")){
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("BUNKER NM");
						}else{
							cell5 = row5.createCell(count5++);
							cell5.setCellStyle(my_style4);
							cell5.setCellValue("BUNKER NY");
						}
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("PORT COST @ POL");
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("AGF COST @ POL");
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("OTHER COST @POL");
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("INSURANCE");
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("CHIRE");
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("TOTAL COST");
					
						if(objRequestBean.getMonth().equalsIgnoreCase("1")){
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("TOTAL COST CM");
						}else{
							cell5 = row5.createCell(count5++);
							cell5.setCellStyle(my_style4);
							cell5.setCellValue("TOTAL COST CY");
						}
						
						if(objRequestBean.getMonth().equalsIgnoreCase("1")){
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("TOTAL COST NM");
						}else{
							cell5 = row5.createCell(count5++);
							cell5.setCellStyle(my_style4);
							cell5.setCellValue("TOTAL COST NY");
						}
						
						cell5 = row5.createCell(count5++);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("COST PER TEU");
						
						int rowNumberCount4 = rowNumberCount2+1;
						//int sno1 = 1;
						   for (UnfinishedvoyagecostBean values : bean1) {
								
							   int count6 = 0;
							   Row row6 = sheet1.createRow(rowNumberCount4++);

							  /* Cell cell2 = row2.createCell(count2++);
							   cell2.setCellStyle(my_style2);					
							   cell2.setCellValue(sno++);*/
								
							   Cell  cell6 = row6.createCell(count6++);
							   cell6.setCellStyle(my_style2);
							   cell6.setCellValue(values.getVoyage_id());
								
							   cell6 = row6.createCell(count6++);
							   cell6.setCellStyle(my_style2);
							   cell6.setCellValue(values.getPol());

							   cell6 = row6.createCell(count6++);
							   cell6.setCellStyle(my_style2);
							   cell6.setCellValue(values.getPod());
							   
							   cell6 = row6.createCell(count6++);
							   cell6.setCellStyle(my_style2);
							   cell6.setCellValue(values.getPol_arrival_dt());
							   
							   cell6 = row6.createCell(count6++);
							   cell6.setCellStyle(my_style2);
							   cell6.setCellValue(values.getPod_arrival_dt());
							   
							      cell6 = row6.createCell(count6++);
							   cell6.setCellStyle(my_style2);
							   cell6.setCellValue(values.getSector());
							   
							   cell6 = row6.createCell(count6++);
							   cell6.setCellStyle(my_style2);
							   cell6.setCellValue(values.getVesseloptr());
							   
							   if(values.getTransit_and_port_stay()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getTransit_and_port_stay().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(0.0);
							   }
							   
							   if(values.getDuration_cy()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getDuration_cy().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
							   
							   if(values.getDuration_ny()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getDuration_ny().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
							   
							   if(values.getPol_rob()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getPol_rob().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
							   
							   
							   if(values.getPod_rob()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getPod_rob().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
							   
							   if(values.getFoil_consumption()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getFoil_consumption().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
							   
							   if(values.getPerday_consumption()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getPerday_consumption().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
							   
							   if(values.getBunker_cy()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getBunker_cy().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
							   
							   if(values.getBunker_ny()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getBunker_ny().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
							   
							   if(values.getPort_cost()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getPort_cost().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
							   
							   if(values.getAgency_cost()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getAgency_cost().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
							   
							   if(values.getOther_cost()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getOther_cost().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
							   
							   if(values.getInsurance_cost()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getInsurance_cost().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
							   
							   if(values.getCharter_cost()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getCharter_cost().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
							   
							   
							   if(values.getTotal_cost()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getTotal_cost().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
							   
							   if(values.getTotal_cost_cy()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getTotal_cost_cy().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
							   
							   if(values.getTotal_cost_cy()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getTotal_cost_ny().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
							   
							   if(values.getCost_per_tue()!=null){
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(values.getCost_per_tue().doubleValue());
							   }else{
								   cell6 = row6.createCell(count6++);
								   cell6.setCellStyle(my_style8);
								   cell6.setCellValue(number);
							   }
								
								//rowNumberCount = rowNumberCount + 1;
						   }
					
					
					
		} catch (Exception e) {
			e.printStackTrace();
		}		
		
	}
			
			private void setExcelRowssum(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
				// TODO Auto-generated method stub
						//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
						
						UnfinishedvoyagecostBean bean2 =new UnfinishedvoyagecostBean();
						bean2.setCloseDate(objRequestBean.getCloseDate());
						bean2.setCompany(objRequestBean.getCompany());
						bean2.setRevenueflag(objRequestBean.isRevenueflag());
						List<UnfinishedvoyagecostBean> bean1=new ArrayList<>();
						bean1=reportdao.generatecostsum(bean2);
					
						boolean successFlag = false;
						/*for (UnfinishedvoyagecostBean list : bean3) {
							successFlag = agencyTariffDetailService.refreshDataForAutoApproval(list.getVoyage_id());

						}*/
				try {
					
					XSSFCellStyle my_style2 = wb.createCellStyle();
					Font font1 = wb.createFont();
					font1.setFontHeight((short) 50);
					font1.setFontName("Arial");
					font1.setColor(HSSFColor.BLACK.index);
					font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font1.setFontHeightInPoints((short) 10);

					
					my_style2.setFont(font1);
					//my_style2.setWrapText(true);
					my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

				
					XSSFCellStyle my_style3 = wb.createCellStyle();
					Font font2 = wb.createFont();
					font2.setFontHeight((short) 150);
					font2.setFontName("Arial");
					font2.setColor(HSSFColor.BLACK.index);
					font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font2.setFontHeightInPoints((short) 10);

					my_style3.setFont(font2);			
					my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					
					XSSFCellStyle my_style4 = wb.createCellStyle();
					my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
					my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
					my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					Font font3 = wb.createFont();
					font3.setFontHeight((short) 150);
					font3.setFontName("Arial");
					font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font3.setColor(HSSFColor.BLACK.index);
					font3.setFontHeightInPoints((short) 10);
					my_style4.setFont(font3);
					
					XSSFCellStyle my_style8 = wb.createCellStyle();
					Font font7 = wb.createFont();
					font7.setFontHeight((short) 50);
					font7.setFontName("Arial");
					font7.setColor(HSSFColor.BLACK.index);
					font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font7.setFontHeightInPoints((short) 10);

					
					my_style8.setFont(font7);
					//my_style2.setWrapText(true);
					my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					//my_style8.setDataFormat(wb.createDataFormat().getFormat("#,##0.00;#,##0.00"));
					my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					
					
					double number=0.00;
					int rowNumber1=1;
					int rowNumber2=2;
					 Row row0 = sheet1.createRow(rowNumber1);
					 int count = 0;
							
						Cell cell = row0.createCell(count++);
						cell.setCellStyle(subHeaderStyle);
						cell.setCellValue("ROB REVENUE SUMMARY");
						
						Row row1 = sheet1.createRow(rowNumber2);
						int count1=0;
								
							Cell cell1 = row1.createCell(count1++);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue("VOYAGE");
							
							cell1 = row1.createCell(count1++);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue("Sum of CM REVENUE BILLED");
							
							cell1 = row1.createCell(count1++);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue("Sum of CM REVENUE ACCRUAL");
							
							cell1 = row1.createCell(count1++);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue("Sum of DF CM REVENUE BILLED");
							
							cell1 = row1.createCell(count1++);
							cell1.setCellStyle(my_style4);
							cell1.setCellValue("Sum of DF CM REVENUE ACCRUAL");
					
					int rowNumberCount = 3;
					int sno = 1;
					int totalcount=0;
					double cmrevenubilled=0;
					double cmrevenueaccural=0;
					double dfcmrevenubilled=0;
					double dfcmrevenueaccural=0;
					   for (UnfinishedvoyagecostBean values : bean1) {
							
						   int count2 = 0;
						   Row row2 = sheet1.createRow( rowNumberCount++);

							
						   Cell cell2 = row2.createCell(count2++);
						   cell2.setCellStyle(my_style2);
						   cell2.setCellValue(values.getVoyage_id());
							
						  
						   
						  
							   cell2 = row2.createCell(count2++);
							   cell2.setCellStyle(my_style8);
							   cell2.setCellValue(values.getCmrevenuebilled().doubleValue());
							cmrevenubilled=cmrevenubilled+values.getCmrevenuebilled().doubleValue();
							
						   
						   cell2 = row2.createCell(count2++);
						   cell2.setCellStyle(my_style2);
						   cell2.setCellValue(values.getCmrevenueaccrual().doubleValue());
						   cmrevenueaccural=cmrevenueaccural+values.getCmrevenueaccrual().doubleValue();
						   
						   cell2 = row2.createCell(count2++);
						   cell2.setCellStyle(my_style8);
						   cell2.setCellValue(values.getDfcmrevenuebilled());
						dfcmrevenubilled=dfcmrevenubilled+values.getDfcmrevenuebilled().doubleValue();
						
					   
					   cell2 = row2.createCell(count2++);
					   cell2.setCellStyle(my_style2);
					   cell2.setCellValue(values.getDfcmrevenueaccrual());
					dfcmrevenueaccural=dfcmrevenueaccural+values.getDfcmrevenueaccrual().doubleValue();
							
							//rowNumberCount = rowNumberCount + 1;
					   }
					   
					   Row row3 = sheet1.createRow(rowNumberCount);	
					   
					   Cell cell2 = row3.createCell(totalcount);
					   cell2.setCellStyle(my_style2);
					   cell2.setCellValue("Grand Total");
					   
					   cell2 = row3.createCell(totalcount+1);
					   cell2.setCellStyle(my_style2);
					   cell2.setCellValue(cmrevenubilled);
					   
					    cell2 = row3.createCell(totalcount+2);
					   cell2.setCellStyle(my_style2);
					   cell2.setCellValue(cmrevenueaccural);
					   
					   cell2 = row3.createCell(totalcount+3);
					   cell2.setCellStyle(my_style2);
					   cell2.setCellValue(dfcmrevenubilled);
					   
					    cell2 = row3.createCell(totalcount+4);
					   cell2.setCellStyle(my_style2);
					   cell2.setCellValue(dfcmrevenueaccural);
						
							
							
				} catch (Exception e) {
					e.printStackTrace();
				}		
				
			}
			
			
			
			
			
			private void setExcelRowscos(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
				// TODO Auto-generated method stub
						//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
					
						UnfinishedvoyagecostBean bean2 =new UnfinishedvoyagecostBean();
						bean2.setCloseDate(objRequestBean.getCloseDate());
						List<UnfinishedvoyagecostBean> bean1=new ArrayList<>();
						bean1=reportdao.generatecost3shet(bean2);
				try {
					
					XSSFCellStyle my_style2 = wb.createCellStyle();
					Font font1 = wb.createFont();
					font1.setFontHeight((short) 50);
					font1.setFontName("Arial");
					font1.setColor(HSSFColor.BLACK.index);
					font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font1.setFontHeightInPoints((short) 10);

					
					my_style2.setFont(font1);
					//my_style2.setWrapText(true);
					my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
				
					XSSFCellStyle my_style3 = wb.createCellStyle();
					Font font2 = wb.createFont();
					font2.setFontHeight((short) 150);
					font2.setFontName("Arial");
					font2.setColor(HSSFColor.BLACK.index);
					font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font2.setFontHeightInPoints((short) 10);

					my_style3.setFont(font2);			
					my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					
					XSSFCellStyle my_style4 = wb.createCellStyle();
					my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
					my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
					Font font3 = wb.createFont();
					font3.setFontHeight((short) 150);
					font3.setFontName("Arial");
					font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font3.setColor(HSSFColor.BLACK.index);
					font3.setFontHeightInPoints((short) 10);
					my_style4.setFont(font3);
					
					XSSFCellStyle my_style8 = wb.createCellStyle();
					Font font7 = wb.createFont();
					font7.setFontHeight((short) 50);
					font7.setFontName("Arial");
					font7.setColor(HSSFColor.BLACK.index);
					font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font7.setFontHeightInPoints((short) 10);

					
					my_style8.setFont(font7);
					//my_style2.setWrapText(true);
					my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					my_style8.setDataFormat(wb.createDataFormat().getFormat("#,##0.00;#,##0.00"));	
					
					
					double number=0.00;
					int rowNumber1=1;
					int rowNumber2=2;
					 Row row0 = sheet1.createRow(rowNumber1);
					 int count = 0;
							
				
					int rowNumberCount = 3;
				
					   
					   int rowNumberCount1 = rowNumberCount+1;
					   
					   Row row4 = sheet1.createRow(rowNumberCount);
						 int count3 = 0;
								
							Cell cell4 = row4.createCell(count3++);
							cell4.setCellStyle(subHeaderStyle);
							cell4.setCellValue("ROB COST APPORTIONMENT");
							
							cell4 = row4.createCell(count3++);
							cell4.setCellStyle(subHeaderStyle);
							cell4.setCellValue("");
							
							int rowNumberCount2 = rowNumberCount1+1;
							
							Row row5 = sheet1.createRow(rowNumberCount2);
							int count5=0;
									
								Cell cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("VOYAGE");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("POL");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("POD");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("POL ARRIVAL DATE");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("POD ARRIVAL DATE");
								
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("POL SEQUENCE");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("SAILING DATE");

								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("Transit Days+ Port stay");
								
								if(objRequestBean.getMonth().equalsIgnoreCase("1")){
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("Days during the CM");
								}else{
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("Days during the CY");
								}
								
								if(objRequestBean.getMonth().equalsIgnoreCase("1")){
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("Days during the NM");
									}else{
										cell5 = row5.createCell(count5++);
										cell5.setCellStyle(my_style4);
										cell5.setCellValue("Days during the NY");
									}
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("ROB @ EOM");
								
								/*cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("ROB @ POD");*/
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("FOIL CONS");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("perday consumption");
								
								if(objRequestBean.getMonth().equalsIgnoreCase("1")){
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("BUNKER");
								}else{
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("BUNKER");
								}
								
								/*if(objRequestBean.getMonth().equalsIgnoreCase("1")){
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("BUNKER NM");
								}else{
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("BUNKER NY");
								}*/
								
								if(objRequestBean.getMonth().equalsIgnoreCase("1")){
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("PORT COST @ POL CM");
									}else{
										cell5 = row5.createCell(count5++);
										cell5.setCellStyle(my_style4);
										cell5.setCellValue("PORT COST @ POL CY");
									}
								
								if(objRequestBean.getMonth().equalsIgnoreCase("1")){
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("PORT COST @ POL NM");
									}else{
										cell5 = row5.createCell(count5++);
										cell5.setCellStyle(my_style4);
										cell5.setCellValue("PORT COST @ POL NY");
									}
								
						
								if(objRequestBean.getMonth().equalsIgnoreCase("1")){
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("AGF COST @ POL CM");
									}else{
										cell5 = row5.createCell(count5++);
										cell5.setCellStyle(my_style4);
										cell5.setCellValue("AGF COST @ POL CY");
									}
								
								if(objRequestBean.getMonth().equalsIgnoreCase("1")){
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("AGF COST @ POL NM");
									}else{
										cell5 = row5.createCell(count5++);
										cell5.setCellStyle(my_style4);
										cell5.setCellValue("AGF COST @ POL NY");
									}
								
								if(objRequestBean.getMonth().equalsIgnoreCase("1")){
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("OTHER COST @POL CM");
									}else{
										cell5 = row5.createCell(count5++);
										cell5.setCellStyle(my_style4);
										cell5.setCellValue("OTHER COST @POL CY");
									}
								
								if(objRequestBean.getMonth().equalsIgnoreCase("1")){
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("OTHER COST @POL NM");
									}else{
										cell5 = row5.createCell(count5++);
										cell5.setCellStyle(my_style4);
										cell5.setCellValue("OTHER COST @POL NY");
									}
					
								if(objRequestBean.getMonth().equalsIgnoreCase("1")){
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("INSURANCE CM");
									}else{
										cell5 = row5.createCell(count5++);
										cell5.setCellStyle(my_style4);
										cell5.setCellValue("INSURANCE CY");
									}
								
								if(objRequestBean.getMonth().equalsIgnoreCase("1")){
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("INSURANCE NM");
									}else{
										cell5 = row5.createCell(count5++);
										cell5.setCellStyle(my_style4);
										cell5.setCellValue("INSURANCE NY");
									}
								
						
								
								if(objRequestBean.getMonth().equalsIgnoreCase("1")){
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("CHIRE CM");
									}else{
										cell5 = row5.createCell(count5++);
										cell5.setCellStyle(my_style4);
										cell5.setCellValue("CHIRE CY");
									}
								
								if(objRequestBean.getMonth().equalsIgnoreCase("1")){
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("CHIRE NM");
									}else{
										cell5 = row5.createCell(count5++);
										cell5.setCellStyle(my_style4);
										cell5.setCellValue("CHIRE NY");
									}
							
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("TOTAL COST");
							
								if(objRequestBean.getMonth().equalsIgnoreCase("1")){
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("TOTAL COST CM");
								}else{
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("TOTAL COST CY");
								}
								
								if(objRequestBean.getMonth().equalsIgnoreCase("1")){
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("TOTAL COST NM");
								}else{
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("TOTAL COST NY");
								}
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("COST PER TEU");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("OWN/THIRD PARTY VOYAGE");
								
								int rowNumberCount4 = rowNumberCount2+1;
								int sno1 = 1;
								   for (UnfinishedvoyagecostBean values : bean1) {
										
									   int count6 = 0;
									   Row row6 = sheet1.createRow(rowNumberCount4++);

									  
										
									   Cell  cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getVoyage_id());
										
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getPol());

									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getPod());
									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getPol_arrival_dt());
									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getPod_arrival_dt());
									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getPolseq());
									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getSailingdates());
									   
									   if(values.getTransit_and_port_stay()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getTransit_and_port_stay().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(0.0);
									   }
									   
									   if(values.getDuration_cy()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getDuration_cy().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getDuration_ny()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getDuration_ny().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getPol_rob()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getPol_rob().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   
									 /*  if(values.getPod_rob()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getPod_rob().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }*/
									   
									   if(values.getFoil_consumption()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getFoil_consumption().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getPerday_consumption()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getPerday_consumption().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getBunker_cy()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getBunker_cy().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									 /*  if(values.getBunker_ny()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getBunker_ny().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }*/
									   
									   if(values.getPort_costcy()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getPort_costcy().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getPort_costny()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getPort_costny().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getAgency_costcy()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getAgency_costcy().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getAgency_costny()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getAgency_costny().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getOther_costcy()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getOther_costcy().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getOther_costny()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getOther_costny().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getInsurance_costcy()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getInsurance_costcy().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getInsurance_costny()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getInsurance_costny().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getCharter_costcy()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getCharter_costcy().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getCharter_costny()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getCharter_costny().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   
									   if(values.getTotal_cost()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getTotal_cost().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getTotal_cost_cy()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getTotal_cost_cy().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getTotal_cost_cy()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getTotal_cost_ny().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getCost_per_tue()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getCost_per_tue().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getThirdparty());
										
										//rowNumberCount = rowNumberCount + 1;
								   }
							
							
							
				} catch (Exception e) {
					e.printStackTrace();
				}		
				
			}
			
			
			private void setExcelRowspoandagncos(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
				// TODO Auto-generated method stub
						//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
					
						UnfinishedvoyagecostBean bean2 =new UnfinishedvoyagecostBean();
						bean2.setCloseDate(objRequestBean.getCloseDate());
						bean2.setCompany(objRequestBean.getCompany());
						List<UnfinishedvoyagecostBean> bean1=new ArrayList<>();
						bean1=reportdao.generatecostpoandagnshet(bean2);
				try {
					
					XSSFCellStyle my_style2 = wb.createCellStyle();
					Font font1 = wb.createFont();
					font1.setFontHeight((short) 50);
					font1.setFontName("Arial");
					font1.setColor(HSSFColor.BLACK.index);
					font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font1.setFontHeightInPoints((short) 10);

					
					my_style2.setFont(font1);
					//my_style2.setWrapText(true);
					my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

				
					XSSFCellStyle my_style3 = wb.createCellStyle();
					Font font2 = wb.createFont();
					font2.setFontHeight((short) 150);
					font2.setFontName("Arial");
					font2.setColor(HSSFColor.BLACK.index);
					font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font2.setFontHeightInPoints((short) 10);

					my_style3.setFont(font2);			
					my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					
					XSSFCellStyle my_style4 = wb.createCellStyle();
					my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
					my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
					my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					Font font3 = wb.createFont();
					font3.setFontHeight((short) 150);
					font3.setFontName("Arial");
					font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font3.setColor(HSSFColor.BLACK.index);
					font3.setFontHeightInPoints((short) 10);
					my_style4.setFont(font3);
					
					XSSFCellStyle my_style8 = wb.createCellStyle();
					Font font7 = wb.createFont();
					font7.setFontHeight((short) 50);
					font7.setFontName("Arial");
					font7.setColor(HSSFColor.BLACK.index);
					font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font7.setFontHeightInPoints((short) 10);

					
					my_style8.setFont(font7);
					//my_style2.setWrapText(true);
					my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					
					
					double number=0.00;
					int rowNumber1=1;
					int rowNumber2=2;
					 Row row0 = sheet1.createRow(rowNumber1);
					 int count = 0;
							
				
					int rowNumberCount = 3;
				
					   
					   int rowNumberCount1 = rowNumberCount+1;
					   
					   Row row4 = sheet1.createRow(rowNumberCount);
						 int count3 = 0;
								
							Cell cell4 = row4.createCell(count3++);
							cell4.setCellStyle(subHeaderStyle);
							cell4.setCellValue("ROB COST APPORTIONMENT");
							
							cell4 = row4.createCell(count3++);
							cell4.setCellStyle(subHeaderStyle);
							cell4.setCellValue("");
							
							int rowNumberCount2 = rowNumberCount1+1;
							
							Row row5 = sheet1.createRow(rowNumberCount2);
							int count5=0;
									
								Cell cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("VOYAGE");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("VESSEL OPERATOR");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("SECTOR");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("POL");
			
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("POL ARRIVAL DATE");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("POL SAILING DATE");


									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("PORT COST @ POL CM");
									

									

									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("AGF COST @ POL CM");
									
								
																
								int rowNumberCount4 = rowNumberCount2+1;
								int sno1 = 1;
								for (UnfinishedvoyagecostBean values : bean1) {
									
									   int count6 = 0;
									   Row row6 = sheet1.createRow(rowNumberCount4++);

									  /* Cell cell2 = row2.createCell(count2++);
									   cell2.setCellStyle(my_style2);					
									   cell2.setCellValue(sno++);*/
										
									   Cell  cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getVoyage_id());
									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getVesseloptr());
									   
									     cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style2);
										   cell6.setCellValue(values.getSector());
										
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getPol());

									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getPol_arrival_dt());
									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getPod_arrival_dt());
									   
									   
									   if(values.getPort_cost()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getPort_cost().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   if(values.getAgency_cost()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getAgency_cost().doubleValue());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(number);
									   }
									   
									   
										
										//rowNumberCount = rowNumberCount + 1;
								   }
							
							
							
				} catch (Exception e) {
					e.printStackTrace();
				}		
				
			}
			
			
			private void setExcelRows12(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
				// TODO Auto-generated method stub
				UnfinishedvoyageBean bean2 =new UnfinishedvoyageBean();
				bean2.setCloseDate(objRequestBean.getCloseDate());
				bean2.setTillDate(objRequestBean.getTillDate());
				bean2.setMonth(objRequestBean.getMonth());
				bean2.setYear(objRequestBean.getYear());
				bean2.setCompany(objRequestBean.getCompany());
				List<UnfinishedvoyageBean> bean1=new ArrayList<>();
				
						bean1=reportdao.getviewincreportDetails(bean2);
						
						
						
				try {
					
					XSSFCellStyle my_style2 = wb.createCellStyle();
					Font font1 = wb.createFont();
					font1.setFontHeight((short) 50);
					font1.setFontName("Arial");
					font1.setColor(HSSFColor.BLACK.index);
					font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font1.setFontHeightInPoints((short) 10);

					
					my_style2.setFont(font1);
					//my_style2.setWrapText(true);
					my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
				
					XSSFCellStyle my_style3 = wb.createCellStyle();
					Font font2 = wb.createFont();
					font2.setFontHeight((short) 150);
					font2.setFontName("Arial");
					font2.setColor(HSSFColor.BLACK.index);
					font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font2.setFontHeightInPoints((short) 10);

					my_style3.setFont(font2);			
					my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					
					XSSFCellStyle my_style4 = wb.createCellStyle();
					my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
					my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
					my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					Font font3 = wb.createFont();
					font3.setFontHeight((short) 150);
					font3.setFontName("Arial");
					font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font3.setColor(HSSFColor.BLACK.index);
					font3.setFontHeightInPoints((short) 10);
					my_style4.setFont(font3);
					
					XSSFCellStyle my_style8 = wb.createCellStyle();
					Font font7 = wb.createFont();
					font7.setFontHeight((short) 50);
					font7.setFontName("Arial");
					font7.setColor(HSSFColor.BLACK.index);
					font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font7.setFontHeightInPoints((short) 10);

					
					my_style8.setFont(font7);
					//my_style2.setWrapText(true);
					my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					
					
					double number=0.00;
					double total=0.00;
					int rowNumber1=1;
					int rowNumber2=2;
					 Row row0 = sheet1.createRow(rowNumber1);
					 int count = 0;
							
					 int firstRow = 0, firstSgRow = 0;
						int lastRow = 0;
					
					int rowNumberCount = 1;
				
					   
					  //int rowNumberCount1 = rowNumberCount+1;
					   
				
							
							Row row5 = sheet1.createRow(rowNumberCount);
							int count5=0;
									
								Cell cell5 = row5.createCell(0);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("VOYAGE");
								
								
								Cell cell511 = row5.createCell(1);
								cell511.setCellStyle(my_style4);
								cell511.setCellValue("SECTOR");
								
								Cell cell51 = row5.createCell(2);
								cell51.setCellStyle(my_style4);
								cell51.setCellValue("ACCOUNT CODE");
								
								
								Cell cell52 = row5.createCell(3);
								cell52.setCellStyle(my_style4);
								cell52.setCellValue("ACCOUNT NAME");
								
								Cell cell521 = row5.createCell(4);
								cell521.setCellStyle(my_style4);
								cell521.setCellValue("Voucher dt");
								
								Cell cell5211 = row5.createCell(5);
								cell5211.setCellStyle(my_style4);
								cell5211.setCellValue("Voucher no");
								
								Cell cell52111 = row5.createCell(6);
								cell52111.setCellStyle(my_style4);
								cell52111.setCellValue("Description");
								
								Cell cell521113 = row5.createCell(7);
								cell521113.setCellStyle(my_style4);
								cell521113.setCellValue("Payer name");
								
								Cell cell521178 = row5.createCell(8);
								cell521178.setCellStyle(my_style4);
								cell521178.setCellValue("Vessel");
								
								
								Cell cell521189 = row5.createCell(9);
								cell521189.setCellStyle(my_style4);
								cell521189.setCellValue("Voyage");
								
								Cell cell521176 = row5.createCell(10);
								cell521176.setCellStyle(my_style4);
								cell521176.setCellValue("Pol");
						
								Cell cell52114674 = row5.createCell(11);
								cell52114674.setCellStyle(my_style4);
								cell52114674.setCellValue("Pod");
								
								
								cell5 = row5.createCell(12);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("USD DEBIT");
								
								cell5 = row5.createCell(13);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("USD CREDIT");
								
								cell5 = row5.createCell(14);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("BALANCE");
								
								
								
								int rowNumberCount4 = rowNumberCount+1;
								//int sno1 = 1;
								   for (UnfinishedvoyageBean values : bean1) {
										
									   int count6 = 0;
									   Row row6 = sheet1.createRow(rowNumberCount4++);

									  /* Cell cell2 = row2.createCell(count2++);
									   cell2.setCellStyle(my_style2);					
									   cell2.setCellValue(sno++);*/
										
									   Cell  cell6 = row6.createCell(0);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getVoyageId());
									   
									   
									   Cell  cell611 = row6.createCell(1);
									   cell611.setCellStyle(my_style2);
									   cell611.setCellValue(values.getSector());
									   
									   row6.createCell(2).setCellStyle(my_style2);
									   row6.createCell(3).setCellStyle(my_style2);
									   row6.createCell(4).setCellStyle(my_style2);
									   row6.createCell(5).setCellStyle(my_style2);
									   row6.createCell(6).setCellStyle(my_style2);
									   row6.createCell(7).setCellStyle(my_style2);
									   row6.createCell(8).setCellStyle(my_style2);
									   row6.createCell(9).setCellStyle(my_style2);
									   row6.createCell(10).setCellStyle(my_style2);
									   row6.createCell(11).setCellStyle(my_style2);
										
									   cell6 = row6.createCell(12);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getUsdDebit());

									   cell6 = row6.createCell(13);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getUsdCredit());
									   
									   cell6 = row6.createCell(14);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getBalance());
									   total=total+values.getBalance();
									   firstRow = rowNumberCount4;
									   
									  if(values.getSubreportrev1().size() > 0){
										  for (UnfinishedvoyageBean values1 : values.getSubreportrev1()) {
											
											   
											  Row row61 = sheet1.createRow(rowNumberCount4++);
											  firstSgRow = rowNumberCount4;
											 
											  Cell  cell61 = row61.createCell(0);
											  row61.createCell(0).setCellStyle(my_style2);
											  row61.createCell(1).setCellStyle(my_style2);
										
											  
											  cell61 = row61.createCell(2);
											   cell61.setCellStyle(my_style2);
											   cell61.setCellValue(values1.getAccountNo());
											   
											   cell61 = row61.createCell(3);
											   cell61.setCellStyle(my_style2);
											   cell61.setCellValue(values1.getAccountName());
											   
											   cell61 = row61.createCell(12);
											   cell61.setCellStyle(my_style2);
											   cell61.setCellValue(values1.getUsdDebit());

											   cell61 = row61.createCell(13);
											   cell61.setCellStyle(my_style2);
											   cell61.setCellValue(values1.getUsdCredit());
											   
											   cell61 = row61.createCell(14);
											   cell61.setCellStyle(my_style2);
											   cell61.setCellValue(values1.getBalance());
											   total=total+values1.getBalance();
											   String voucher="",voucherdate="",desc="",pay="",vessel="",voyage="",pol="",pod="";
											   Double usdebit=0.0;
										       Double uscredit=0.0;
												if (values1.getSubreportrevin().size() > 0) {
													for (UnfinishedvoyageBean objTrialBalanceTransactionBean : values1.getSubreportrevin()) {
														Row rowah = sheet1.createRow(rowNumberCount4++);
														rowah.setHeight((short) 350);
														Cell cellah0 = rowah.createCell(0);
														rowah.createCell(0).setCellStyle(my_style2);
														rowah.createCell(1).setCellStyle(my_style2);
														rowah.createCell(2).setCellStyle(my_style2);
														rowah.createCell(3).setCellStyle(my_style2);
														   
														cellah0 = rowah.createCell(4);
														cellah0.setCellStyle(my_style2);
														cellah0.setCellValue(objTrialBalanceTransactionBean.getVoucherDate());
														voucher=objTrialBalanceTransactionBean.getVoucherDate();
														cellah0 = rowah.createCell(5);
														cellah0.setCellStyle(my_style2);
														cellah0.setCellValue(objTrialBalanceTransactionBean.getVoucherNo());
														voucherdate=objTrialBalanceTransactionBean.getVoucherDate();

														
														cellah0 = rowah.createCell(6);
														cellah0.setCellStyle(my_style2);
														cellah0.setCellValue(objTrialBalanceTransactionBean.getDescription());
														desc=objTrialBalanceTransactionBean.getDescription();

														cellah0 = rowah.createCell(7);
														cellah0.setCellStyle(my_style2);
														cellah0.setCellValue(objTrialBalanceTransactionBean.getPayerName());
													    pay=objTrialBalanceTransactionBean.getPayerName();
  
														cellah0 = rowah.createCell(8);
														cellah0.setCellStyle(my_style2);
														cellah0.setCellValue(objTrialBalanceTransactionBean.getVesselCode());
														vessel=objTrialBalanceTransactionBean.getVesselCode();

														
														cellah0 = rowah.createCell(9);
														cellah0.setCellStyle(my_style2);
														cellah0.setCellValue(objTrialBalanceTransactionBean.getVoyageId());
														voyage=objTrialBalanceTransactionBean.getVoyageId();

														
														cellah0 = rowah.createCell(10);
														cellah0.setCellStyle(my_style2);
														cellah0.setCellValue(objTrialBalanceTransactionBean.getPol());
														pol=objTrialBalanceTransactionBean.getPol();



														cellah0 = rowah.createCell(11);
														cellah0.setCellStyle(my_style2);
														cellah0.setCellValue(objTrialBalanceTransactionBean.getPod());
														pod=objTrialBalanceTransactionBean.getPod();

														   
														cellah0 = rowah.createCell(12);
														cellah0.setCellStyle(my_style2);
														cellah0.setCellValue(objTrialBalanceTransactionBean.getUsdDebit());
														usdebit=objTrialBalanceTransactionBean.getUsdDebit();

														   
														cellah0 = rowah.createCell(13);
														cellah0.setCellStyle(my_style2);
														cellah0.setCellValue(objTrialBalanceTransactionBean.getUsdCredit());
														uscredit=objTrialBalanceTransactionBean.getUsdDebit();

														   
														cellah0 = rowah.createCell(14);
														cellah0.setCellStyle(my_style2);
														cellah0.setCellValue("");  
													
														   
														   
														   
														
													}
													
													
													Row rowah = sheet1.createRow(rowNumberCount4++);
													rowah.setHeight((short) 350);
													Cell cellah0 = rowah.createCell(0);
													rowah.createCell(0).setCellStyle(my_style2);
													rowah.createCell(1).setCellStyle(my_style2);
													rowah.createCell(2).setCellStyle(my_style2);
													rowah.createCell(3).setCellStyle(my_style2);

													cellah0 = rowah.createCell(4);
													cellah0.setCellStyle(my_style2);
													cellah0.setCellValue(voucher);
													
													cellah0 = rowah.createCell(5);
													cellah0.setCellStyle(my_style2);
													cellah0.setCellValue(voucherdate);
													
													cellah0 = rowah.createCell(6);
													cellah0.setCellStyle(my_style2);
													cellah0.setCellValue(desc);
													
													cellah0 = rowah.createCell(7);
													cellah0.setCellStyle(my_style2);
													cellah0.setCellValue(pay);
													
													cellah0 = rowah.createCell(8);
													cellah0.setCellStyle(my_style2);
													cellah0.setCellValue(vessel);
													
													cellah0 = rowah.createCell(9);
													cellah0.setCellStyle(my_style2);
													cellah0.setCellValue(voyage);
													
													cellah0 = rowah.createCell(10);
													cellah0.setCellStyle(my_style2);
													cellah0.setCellValue(pol);


													cellah0 = rowah.createCell(11);
													cellah0.setCellStyle(my_style2);
													cellah0.setCellValue(pod);
													   
													cellah0 = rowah.createCell(12);
													cellah0.setCellStyle(my_style2);
													cellah0.setCellValue(usdebit);
													   
													cellah0 = rowah.createCell(13);
													cellah0.setCellStyle(my_style2);
													cellah0.setCellValue(uscredit);
													   
													cellah0 = rowah.createCell(14);
													cellah0.setCellStyle(my_style2);
													cellah0.setCellValue("");  
													rowNumberCount4--;
													
	
													
												  
												}
											   
												lastRow = rowNumberCount4;
												sheet1.groupRow(firstSgRow, lastRow);
												sheet1.setRowGroupCollapsed(firstSgRow, true);
											  
										  }
										  
										  
										 
									  }
									  
									  lastRow = rowNumberCount4;
									  sheet1.groupRow(firstRow, lastRow);
									  sheet1.setRowGroupCollapsed(firstRow, true);
										
										//rowNumberCount = rowNumberCount + 1;
								   }
								   
								   Row row64 = sheet1.createRow(rowNumberCount4);

									  /* Cell cell2 = row2.createCell(count2++);
									   cell2.setCellStyle(my_style2);					
									   cell2.setCellValue(sno++);*/
								   
								   Cell  cell6 = row64.createCell(0);
								   cell6.setCellStyle(my_style2);
								   cell6.setCellValue("TOTAL");
										
									cell6 = row64.createCell(14);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(total);
								   
								   /*lastRow = rowNumberCount4;
									  sheet1.groupRow(firstSgRow, lastRow);
									  sheet1.setRowGroupCollapsed(firstSgRow, true);*/
							
							
							
				} catch (Exception e) {
					e.printStackTrace();
				}		
				
			}	
			
			
			
			
			
			
			
			
			
			private void setExcelRows122(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
				// TODO Auto-generated method stub
				UnfinishedvoyageBean bean2 =new UnfinishedvoyageBean();
				bean2.setCloseDate(objRequestBean.getCloseDate());
				bean2.setCompany(objRequestBean.getCompany());
				List<UnfinishedvoyageBean> bean1=new ArrayList<>();
				
						bean1=reportdao.getviewincreportDetailsuf(bean2);
						
						
						
				try {
					
					XSSFCellStyle my_style2 = wb.createCellStyle();
					Font font1 = wb.createFont();
					font1.setFontHeight((short) 50);
					font1.setFontName("Arial");
					font1.setColor(HSSFColor.BLACK.index);
					font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font1.setFontHeightInPoints((short) 10);

					
					my_style2.setFont(font1);
					//my_style2.setWrapText(true);
					my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

				
					XSSFCellStyle my_style3 = wb.createCellStyle();
					Font font2 = wb.createFont();
					font2.setFontHeight((short) 150);
					font2.setFontName("Arial");
					font2.setColor(HSSFColor.BLACK.index);
					font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font2.setFontHeightInPoints((short) 10);

					my_style3.setFont(font2);			
					my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					
					XSSFCellStyle my_style4 = wb.createCellStyle();
					my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
					my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
					my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					Font font3 = wb.createFont();
					font3.setFontHeight((short) 150);
					font3.setFontName("Arial");
					font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font3.setColor(HSSFColor.BLACK.index);
					font3.setFontHeightInPoints((short) 10);
					my_style4.setFont(font3);
					
					XSSFCellStyle my_style8 = wb.createCellStyle();
					Font font7 = wb.createFont();
					font7.setFontHeight((short) 50);
					font7.setFontName("Arial");
					font7.setColor(HSSFColor.BLACK.index);
					font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font7.setFontHeightInPoints((short) 10);

					
					my_style8.setFont(font7);
					//my_style2.setWrapText(true);
					my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					
					
					double number=0.00;
					double total=0.00;
					int rowNumber1=1;
					int rowNumber2=2;
					 Row row0 = sheet1.createRow(rowNumber1);
					 int count = 0;
							
					 int firstRow = 0, firstSgRow = 0;
						int lastRow = 0;
					
					int rowNumberCount = 1;
				
					   
					  //int rowNumberCount1 = rowNumberCount+1;
					   
				
					 String currentGrpCode = "";
					 String prevGrpCode = "";
					 
					 String currentAccountcode = "";
					 String prevAccountcode = "";
					 
					 Boolean checktsl = false;
				
								
								
										Row row5 = sheet1.createRow(rowNumberCount);
										int count5=0;
												
											Cell cell5 = row5.createCell(0);
											cell5.setCellStyle(my_style4);
											cell5.setCellValue("VOYAGE");
											
											
											Cell cell511 = row5.createCell(1);
											cell511.setCellStyle(my_style4);
											cell511.setCellValue("SECTOR");
											
											Cell cell51 = row5.createCell(2);
											cell51.setCellStyle(my_style4);
											cell51.setCellValue("ACCOUNT CODE");
											
											
											Cell cell52 = row5.createCell(3);
											cell52.setCellStyle(my_style4);
											cell52.setCellValue("ACCOUNT NAME");
											
											Cell cell521 = row5.createCell(4);
											cell521.setCellStyle(my_style4);
											cell521.setCellValue("Voucher dt");
											
											Cell cell5211 = row5.createCell(5);
											cell5211.setCellStyle(my_style4);
											cell5211.setCellValue("Voucher no");
											
											Cell cell52111 = row5.createCell(6);
											cell52111.setCellStyle(my_style4);
											cell52111.setCellValue("Description");
											
											Cell cell521113 = row5.createCell(7);
											cell521113.setCellStyle(my_style4);
											cell521113.setCellValue("Payer name");
											
											Cell cell521178 = row5.createCell(8);
											cell521178.setCellStyle(my_style4);
											cell521178.setCellValue("Vessel");
											
											
											Cell cell521189 = row5.createCell(9);
											cell521189.setCellStyle(my_style4);
											cell521189.setCellValue("Voyage");
											
											Cell cell521176 = row5.createCell(10);
											cell521176.setCellStyle(my_style4);
											cell521176.setCellValue("Pol");
									
											Cell cell52114674 = row5.createCell(11);
											cell52114674.setCellStyle(my_style4);
											cell52114674.setCellValue("Pod");
											
											
											cell5 = row5.createCell(12);
											cell5.setCellStyle(my_style4);
											cell5.setCellValue("USD DEBIT");
											
											cell5 = row5.createCell(13);
											cell5.setCellStyle(my_style4);
											cell5.setCellValue("USD CREDIT");
											
											cell5 = row5.createCell(14);
											cell5.setCellStyle(my_style4);
											cell5.setCellValue("BALANCE");
											
											
											
											int rowNumberCount4 = rowNumberCount+1;
											 int lastrow2 = 0;
											   String voucher="",voucherdate="",desc="",pay="",vessel="",voyage="",pol="",pod="";
											   Double usdebit=0.0;
										       Double uscredit=0.0;
											//int sno1 = 1;
											
											   for (UnfinishedvoyageBean values : bean1) {
												   
												   currentGrpCode = values.getVoyageId();
													currentAccountcode = values.getAccountNo();
												   
												   if (prevAccountcode != "" && !currentAccountcode.equalsIgnoreCase(prevAccountcode) && checktsl== true) {
												   //lastRow = rowNumberCount4;
													sheet1.groupRow(firstSgRow, lastrow2);
													sheet1.setRowGroupCollapsed(firstSgRow, true);
												   }
												  
												   if(prevGrpCode !="" && !currentGrpCode.equalsIgnoreCase(prevGrpCode) && checktsl == true) { 
													 // lastRow = rowNumberCount4;
													  sheet1.groupRow(firstRow, lastrow2);
													  sheet1.setRowGroupCollapsed(firstRow, true);
												   }
													
													
												   int count6 = 0;
												   if(values.getSeq().equalsIgnoreCase("+")){
												   Row row6 = sheet1.createRow(rowNumberCount4++);

												  /* Cell cell2 = row2.createCell(count2++);
												   cell2.setCellStyle(my_style2);					
												   cell2.setCellValue(sno++);*/
													
												   Cell  cell6 = row6.createCell(0);
												   cell6.setCellStyle(my_style2);
												   cell6.setCellValue(values.getVoyageId());
												   
												   
												   Cell  cell611 = row6.createCell(1);
												   cell611.setCellStyle(my_style2);
												   cell611.setCellValue(values.getSector());
												   
												   row6.createCell(2).setCellStyle(my_style2);
												   row6.createCell(3).setCellStyle(my_style2);
												   row6.createCell(4).setCellStyle(my_style2);
												   row6.createCell(5).setCellStyle(my_style2);
												   row6.createCell(6).setCellStyle(my_style2);
												   row6.createCell(7).setCellStyle(my_style2);
												   row6.createCell(8).setCellStyle(my_style2);
												   row6.createCell(9).setCellStyle(my_style2);
												   row6.createCell(10).setCellStyle(my_style2);
												   row6.createCell(11).setCellStyle(my_style2);
													
												   cell6 = row6.createCell(12);
												   cell6.setCellStyle(my_style2);
												   cell6.setCellValue(values.getUsdDebit());

												   cell6 = row6.createCell(13);
												   cell6.setCellStyle(my_style2);
												   cell6.setCellValue(values.getUsdCredit());
												   
												   cell6 = row6.createCell(14);
												   cell6.setCellStyle(my_style2);
												   cell6.setCellValue(values.getBalance());
												   total=total+values.getBalance();
												   firstRow = rowNumberCount4;
												   checktsl = false;
									 				}
												   
												/*  if(values.getSubreportrev1uf().size() > 0){
													  for (UnfinishedvoyageBean values1 : values.getSubreportrev1uf()) {*/
														
														  else if(values.getSeq().equalsIgnoreCase("++")){
														   
														  Row row61 = sheet1.createRow(rowNumberCount4++);
														  firstSgRow = rowNumberCount4;
														 
														  Cell  cell61 = row61.createCell(0);
														  row61.createCell(0).setCellStyle(my_style2);
														  row61.createCell(1).setCellStyle(my_style2);
													
														  
														  cell61 = row61.createCell(2);
														   cell61.setCellStyle(my_style2);
														   cell61.setCellValue(values.getAccountNo());
														   
														   cell61 = row61.createCell(3);
														   cell61.setCellStyle(my_style2);
														   cell61.setCellValue(values.getAccountName());
														   
														   cell61 = row61.createCell(12);
														   cell61.setCellStyle(my_style2);
														   cell61.setCellValue(values.getUsdDebit());

														   cell61 = row61.createCell(13);
														   cell61.setCellStyle(my_style2);
														   cell61.setCellValue(values.getUsdCredit());
														   
														   cell61 = row61.createCell(14);
														   cell61.setCellStyle(my_style2);
														   cell61.setCellValue(values.getBalance());
														  }
														  // total=total+values1.getBalance();
													
													       else if(values.getSeq().equalsIgnoreCase("+++")) {
																
																	Row rowah = sheet1.createRow(rowNumberCount4++);
																	rowah.setHeight((short) 350);
																	Cell cellah0 = rowah.createCell(0);
																	rowah.createCell(0).setCellStyle(my_style2);
																	rowah.createCell(1).setCellStyle(my_style2);
																	rowah.createCell(2).setCellStyle(my_style2);
																	rowah.createCell(3).setCellStyle(my_style2);
																	   
																	cellah0 = rowah.createCell(4);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getVoucherDate());
																	voucher=values.getVoucherDate();
																	cellah0 = rowah.createCell(5);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getVoucherNo());
																	voucherdate=values.getVoucherDate();

																	
																	cellah0 = rowah.createCell(6);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getDescription());
																	desc=values.getDescription();

																	cellah0 = rowah.createCell(7);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getPayerName());
																    pay=values.getPayerName();
			  
																	cellah0 = rowah.createCell(8);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getVesselCode());
																	vessel=values.getVesselCode();

																	
																	cellah0 = rowah.createCell(9);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getVoyageId());
																	voyage=values.getVoyageId();

																	
																	cellah0 = rowah.createCell(10);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getPol());
																	pol=values.getPol();



																	cellah0 = rowah.createCell(11);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getPod());
																	pod=values.getPod();

																	   
																	cellah0 = rowah.createCell(12);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getUsdDebit());
																	usdebit=values.getUsdDebit();

																	   
																	cellah0 = rowah.createCell(13);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getUsdCredit());
																	uscredit=values.getUsdDebit();

																	   
																	cellah0 = rowah.createCell(14);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue("");  
																
																	checktsl = true;
																	   
																	   
																	
																}
																

													prevGrpCode = values.getVoyageId();
													prevAccountcode = values.getAccountNo();
													lastrow2 = rowNumberCount4; 
																
													/*			Row rowah = sheet1.createRow(rowNumberCount4++);
																rowah.setHeight((short) 350);
																Cell cellah0 = rowah.createCell(0);
																rowah.createCell(0).setCellStyle(my_style2);
																rowah.createCell(1).setCellStyle(my_style2);
																rowah.createCell(2).setCellStyle(my_style2);
																rowah.createCell(3).setCellStyle(my_style2);

																cellah0 = rowah.createCell(4);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(voucher);
																
																cellah0 = rowah.createCell(5);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(voucherdate);
																
																cellah0 = rowah.createCell(6);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(desc);
																
																cellah0 = rowah.createCell(7);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(pay);
																
																cellah0 = rowah.createCell(8);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(vessel);
																
																cellah0 = rowah.createCell(9);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(voyage);
																
																cellah0 = rowah.createCell(10);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(pol);


																cellah0 = rowah.createCell(11);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(pod);
																   
																cellah0 = rowah.createCell(12);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(usdebit);
																   
																cellah0 = rowah.createCell(13);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(uscredit);
																   
																cellah0 = rowah.createCell(14);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue("");  
																rowNumberCount4--;*/
																
				
															  
														//	}
														   
															
													//  }
													  
															
													 
												  }
											   
												//lastRow = record;
											    sheet1.groupRow(firstSgRow, lastrow2);
												sheet1.setRowGroupCollapsed(firstSgRow, true);
												
												//System.out.println(" firstSgRow : "+firstSgRow + "---- lastrow2 : "+lastrow2); 
											 
												//lastRow = record;
												sheet1.groupRow(firstRow, lastrow2);
												sheet1.setRowGroupCollapsed(firstRow, true);
												
												//System.out.println(" firstRow : "+firstRow + "---- lastrow2 : "+lastrow2);
												  
										
													
													//rowNumberCount = rowNumberCount + 1;
											//   }
											   
											   Row row64 = sheet1.createRow(rowNumberCount4);

												  /* Cell cell2 = row2.createCell(count2++);
												   cell2.setCellStyle(my_style2);					
												   cell2.setCellValue(sno++);*/
											   
											   Cell  cell6 = row64.createCell(0);
											   cell6.setCellStyle(my_style2);
											   cell6.setCellValue("TOTAL");
													
												cell6 = row64.createCell(14);
												   cell6.setCellStyle(my_style2);
												   cell6.setCellValue(total);
									   
									   
							
							
							
				} catch (Exception e) {
					e.printStackTrace();
				}		
				
			}
			
			
			private void setExcelRows12124(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
				// TODO Auto-generated method stub
				UnfinishedvoyageBean bean2 =new UnfinishedvoyageBean();
				bean2.setCloseDate(objRequestBean.getCloseDate());
				bean2.setCompany(objRequestBean.getCompany());
				List<UnfinishedvoyageBean> bean1=new ArrayList<>();
				
						bean1=reportdao.getviewexpreportDetailsuf(bean2);
						
						
						
				try {
					
					XSSFCellStyle my_style2 = wb.createCellStyle();
					Font font1 = wb.createFont();
					font1.setFontHeight((short) 50);
					font1.setFontName("Arial");
					font1.setColor(HSSFColor.BLACK.index);
					font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font1.setFontHeightInPoints((short) 10);

					
					my_style2.setFont(font1);
					//my_style2.setWrapText(true);
					my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

				
					XSSFCellStyle my_style3 = wb.createCellStyle();
					Font font2 = wb.createFont();
					font2.setFontHeight((short) 150);
					font2.setFontName("Arial");
					font2.setColor(HSSFColor.BLACK.index);
					font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font2.setFontHeightInPoints((short) 10);

					my_style3.setFont(font2);			
					my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					
					XSSFCellStyle my_style4 = wb.createCellStyle();
					my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
					my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
					my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					Font font3 = wb.createFont();
					font3.setFontHeight((short) 150);
					font3.setFontName("Arial");
					font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font3.setColor(HSSFColor.BLACK.index);
					font3.setFontHeightInPoints((short) 10);
					my_style4.setFont(font3);
					
					XSSFCellStyle my_style8 = wb.createCellStyle();
					Font font7 = wb.createFont();
					font7.setFontHeight((short) 50);
					font7.setFontName("Arial");
					font7.setColor(HSSFColor.BLACK.index);
					font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font7.setFontHeightInPoints((short) 10);

					
					my_style8.setFont(font7);
					//my_style2.setWrapText(true);
					my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
	
					
					
					double number=0.00;
					double total=0.00;

					int rowNumber1=1;
					int rowNumber2=2;
					 Row row0 = sheet1.createRow(rowNumber1);
					 int count = 0;
							
					 int firstRow = 0, firstSgRow = 0;
						int lastRow = 0;
					
					int rowNumberCount = 1;
				
					   
					 String currentGrpCode = "";
					 String prevGrpCode = "";
					 
					 String currentAccountcode = "";
					 String prevAccountcode = "";
					 
					 Boolean checktsl = false;
				
								
								
										Row row5 = sheet1.createRow(rowNumberCount);
										int count5=0;
												
											Cell cell5 = row5.createCell(0);
											cell5.setCellStyle(my_style4);
											cell5.setCellValue("VOYAGE");
											
											
											Cell cell511 = row5.createCell(1);
											cell511.setCellStyle(my_style4);
											cell511.setCellValue("SECTOR");
											
											Cell cell51 = row5.createCell(2);
											cell51.setCellStyle(my_style4);
											cell51.setCellValue("ACCOUNT CODE");
											
											
											Cell cell52 = row5.createCell(3);
											cell52.setCellStyle(my_style4);
											cell52.setCellValue("ACCOUNT NAME");
											
											Cell cell521 = row5.createCell(4);
											cell521.setCellStyle(my_style4);
											cell521.setCellValue("Voucher dt");
											
											Cell cell5211 = row5.createCell(5);
											cell5211.setCellStyle(my_style4);
											cell5211.setCellValue("Voucher no");
											
											Cell cell52111 = row5.createCell(6);
											cell52111.setCellStyle(my_style4);
											cell52111.setCellValue("Description");
											
											Cell cell521113 = row5.createCell(7);
											cell521113.setCellStyle(my_style4);
											cell521113.setCellValue("Payer name");
											
											Cell cell521178 = row5.createCell(8);
											cell521178.setCellStyle(my_style4);
											cell521178.setCellValue("Vessel");
											
											
											Cell cell521189 = row5.createCell(9);
											cell521189.setCellStyle(my_style4);
											cell521189.setCellValue("Voyage");
											
											Cell cell521176 = row5.createCell(10);
											cell521176.setCellStyle(my_style4);
											cell521176.setCellValue("Pol");
									
											Cell cell52114674 = row5.createCell(11);
											cell52114674.setCellStyle(my_style4);
											cell52114674.setCellValue("Pod");
											
											
											cell5 = row5.createCell(12);
											cell5.setCellStyle(my_style4);
											cell5.setCellValue("USD DEBIT");
											
											cell5 = row5.createCell(13);
											cell5.setCellStyle(my_style4);
											cell5.setCellValue("USD CREDIT");
											
											cell5 = row5.createCell(14);
											cell5.setCellStyle(my_style4);
											cell5.setCellValue("BALANCE");
											
											
											
											int rowNumberCount4 = rowNumberCount+1;
											 int lastrow2 = 0;
											   String voucher="",voucherdate="",desc="",pay="",vessel="",voyage="",pol="",pod="";
											   Double usdebit=0.0;
										       Double uscredit=0.0;
											//int sno1 = 1;
											
											   for (UnfinishedvoyageBean values : bean1) {
												   
												   currentGrpCode = values.getVoyageId();
													currentAccountcode = values.getAccountNo();
												   
												   if (prevAccountcode != "" && !currentAccountcode.equalsIgnoreCase(prevAccountcode) && checktsl== true) {
												   //lastRow = rowNumberCount4;
													sheet1.groupRow(firstSgRow, lastrow2);
													sheet1.setRowGroupCollapsed(firstSgRow, true);
												   }
												  
												   if(prevGrpCode !="" && !currentGrpCode.equalsIgnoreCase(prevGrpCode) && checktsl == true) { 
													 // lastRow = rowNumberCount4;
													  sheet1.groupRow(firstRow, lastrow2);
													  sheet1.setRowGroupCollapsed(firstRow, true);
												   }
													
													
												   int count6 = 0;
												   if(values.getSeq().equalsIgnoreCase("+")){
												   Row row6 = sheet1.createRow(rowNumberCount4++);

												  /* Cell cell2 = row2.createCell(count2++);
												   cell2.setCellStyle(my_style2);					
												   cell2.setCellValue(sno++);*/
													
												   Cell  cell6 = row6.createCell(0);
												   cell6.setCellStyle(my_style2);
												   cell6.setCellValue(values.getVoyageId());
												   
												   
												   Cell  cell611 = row6.createCell(1);
												   cell611.setCellStyle(my_style2);
												   cell611.setCellValue(values.getSector());
												   
												   row6.createCell(2).setCellStyle(my_style2);
												   row6.createCell(3).setCellStyle(my_style2);
												   row6.createCell(4).setCellStyle(my_style2);
												   row6.createCell(5).setCellStyle(my_style2);
												   row6.createCell(6).setCellStyle(my_style2);
												   row6.createCell(7).setCellStyle(my_style2);
												   row6.createCell(8).setCellStyle(my_style2);
												   row6.createCell(9).setCellStyle(my_style2);
												   row6.createCell(10).setCellStyle(my_style2);
												   row6.createCell(11).setCellStyle(my_style2);
													
												   cell6 = row6.createCell(12);
												   cell6.setCellStyle(my_style2);
												   cell6.setCellValue(values.getUsdDebit());

												   cell6 = row6.createCell(13);
												   cell6.setCellStyle(my_style2);
												   cell6.setCellValue(values.getUsdCredit());
												   
												   cell6 = row6.createCell(14);
												   cell6.setCellStyle(my_style2);
												   cell6.setCellValue(values.getBalance());
												   total=total+values.getBalance();
												   firstRow = rowNumberCount4;
												   checktsl = false;
									 				}
												   
												/*  if(values.getSubreportrev1uf().size() > 0){
													  for (UnfinishedvoyageBean values1 : values.getSubreportrev1uf()) {*/
														
														  else if(values.getSeq().equalsIgnoreCase("++")){
														   
														  Row row61 = sheet1.createRow(rowNumberCount4++);
														  firstSgRow = rowNumberCount4;
														 
														  Cell  cell61 = row61.createCell(0);
														  row61.createCell(0).setCellStyle(my_style2);
														  row61.createCell(1).setCellStyle(my_style2);
													
														  
														  cell61 = row61.createCell(2);
														   cell61.setCellStyle(my_style2);
														   cell61.setCellValue(values.getAccountNo());
														   
														   cell61 = row61.createCell(3);
														   cell61.setCellStyle(my_style2);
														   cell61.setCellValue(values.getAccountName());
														   
														   cell61 = row61.createCell(12);
														   cell61.setCellStyle(my_style2);
														   cell61.setCellValue(values.getUsdDebit());

														   cell61 = row61.createCell(13);
														   cell61.setCellStyle(my_style2);
														   cell61.setCellValue(values.getUsdCredit());
														   
														   cell61 = row61.createCell(14);
														   cell61.setCellStyle(my_style2);
														   cell61.setCellValue(values.getBalance());
														  }
														  // total=total+values1.getBalance();
													
													       else if(values.getSeq().equalsIgnoreCase("+++")) {
																
																	Row rowah = sheet1.createRow(rowNumberCount4++);
																	rowah.setHeight((short) 350);
																	Cell cellah0 = rowah.createCell(0);
																	rowah.createCell(0).setCellStyle(my_style2);
																	rowah.createCell(1).setCellStyle(my_style2);
																	rowah.createCell(2).setCellStyle(my_style2);
																	rowah.createCell(3).setCellStyle(my_style2);
																	   
																	cellah0 = rowah.createCell(4);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getVoucherDate());
																	voucher=values.getVoucherDate();
																	cellah0 = rowah.createCell(5);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getVoucherNo());
																	voucherdate=values.getVoucherDate();

																	
																	cellah0 = rowah.createCell(6);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getDescription());
																	desc=values.getDescription();

																	cellah0 = rowah.createCell(7);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getPayerName());
																    pay=values.getPayerName();
			  
																	cellah0 = rowah.createCell(8);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getVesselCode());
																	vessel=values.getVesselCode();

																	
																	cellah0 = rowah.createCell(9);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getVoyageId());
																	voyage=values.getVoyageId();

																	
																	cellah0 = rowah.createCell(10);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getPol());
																	pol=values.getPol();



																	cellah0 = rowah.createCell(11);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getPod());
																	pod=values.getPod();

																	   
																	cellah0 = rowah.createCell(12);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getUsdDebit());
																	usdebit=values.getUsdDebit();

																	   
																	cellah0 = rowah.createCell(13);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue(values.getUsdCredit());
																	uscredit=values.getUsdDebit();

																	   
																	cellah0 = rowah.createCell(14);
																	cellah0.setCellStyle(my_style2);
																	cellah0.setCellValue("");  
																
																	checktsl = true;
																	   
																	   
																	
																}
																

													prevGrpCode = values.getVoyageId();
													prevAccountcode = values.getAccountNo();
													lastrow2 = rowNumberCount4; 
																
													/*			Row rowah = sheet1.createRow(rowNumberCount4++);
																rowah.setHeight((short) 350);
																Cell cellah0 = rowah.createCell(0);
																rowah.createCell(0).setCellStyle(my_style2);
																rowah.createCell(1).setCellStyle(my_style2);
																rowah.createCell(2).setCellStyle(my_style2);
																rowah.createCell(3).setCellStyle(my_style2);

																cellah0 = rowah.createCell(4);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(voucher);
																
																cellah0 = rowah.createCell(5);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(voucherdate);
																
																cellah0 = rowah.createCell(6);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(desc);
																
																cellah0 = rowah.createCell(7);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(pay);
																
																cellah0 = rowah.createCell(8);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(vessel);
																
																cellah0 = rowah.createCell(9);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(voyage);
																
																cellah0 = rowah.createCell(10);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(pol);


																cellah0 = rowah.createCell(11);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(pod);
																   
																cellah0 = rowah.createCell(12);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(usdebit);
																   
																cellah0 = rowah.createCell(13);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue(uscredit);
																   
																cellah0 = rowah.createCell(14);
																cellah0.setCellStyle(my_style2);
																cellah0.setCellValue("");  
																rowNumberCount4--;*/
																
				
															  
														//	}
														   
															
													//  }
													  
															
													 
												  }
											   
												//lastRow = record;
											    sheet1.groupRow(firstSgRow, lastrow2);
												sheet1.setRowGroupCollapsed(firstSgRow, true);
												
												//System.out.println(" firstSgRow : "+firstSgRow + "---- lastrow2 : "+lastrow2); 
											 
												//lastRow = record;
												sheet1.groupRow(firstRow, lastrow2);
												sheet1.setRowGroupCollapsed(firstRow, true);
												
												//System.out.println(" firstRow : "+firstRow + "---- lastrow2 : "+lastrow2);
												  
										
													
													//rowNumberCount = rowNumberCount + 1;
											//   }
						   
						   Row row64 = sheet1.createRow(rowNumberCount4);

							  /* Cell cell2 = row2.createCell(count2++);
							   cell2.setCellStyle(my_style2);					
							   cell2.setCellValue(sno++);*/
						   
						   Cell  cell6 = row64.createCell(0);
						   cell6.setCellStyle(my_style2);
						   cell6.setCellValue("TOTAL");
								
							cell6 = row64.createCell(14);
							   cell6.setCellStyle(my_style2);
							   cell6.setCellValue(total);
							
							
							
				} catch (Exception e) {
					e.printStackTrace();
				}		
				
			}
			
			
			
			
			private void setExcelRows121(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
				// TODO Auto-generated method stub
				UnfinishedvoyageBean bean2 =new UnfinishedvoyageBean();
				bean2.setCloseDate(objRequestBean.getCloseDate());
				bean2.setTillDate(objRequestBean.getTillDate());
				bean2.setMonth(objRequestBean.getMonth());
				bean2.setYear(objRequestBean.getYear());
				bean2.setCompany(objRequestBean.getCompany());
				List<UnfinishedvoyageBean> bean1=new ArrayList<>();
				
						bean1=reportdao.getviewexpreportDetails(bean2);
						
						
						
				try {
					
					XSSFCellStyle my_style2 = wb.createCellStyle();
					Font font1 = wb.createFont();
					font1.setFontHeight((short) 50);
					font1.setFontName("Arial");
					font1.setColor(HSSFColor.BLACK.index);
					font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font1.setFontHeightInPoints((short) 10);

					
					my_style2.setFont(font1);
					//my_style2.setWrapText(true);
					my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

				
					XSSFCellStyle my_style3 = wb.createCellStyle();
					Font font2 = wb.createFont();
					font2.setFontHeight((short) 150);
					font2.setFontName("Arial");
					font2.setColor(HSSFColor.BLACK.index);
					font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font2.setFontHeightInPoints((short) 10);

					my_style3.setFont(font2);			
					my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					
					XSSFCellStyle my_style4 = wb.createCellStyle();
					my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
					my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
					my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					Font font3 = wb.createFont();
					font3.setFontHeight((short) 150);
					font3.setFontName("Arial");
					font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font3.setColor(HSSFColor.BLACK.index);
					font3.setFontHeightInPoints((short) 10);
					my_style4.setFont(font3);
					
					XSSFCellStyle my_style8 = wb.createCellStyle();
					Font font7 = wb.createFont();
					font7.setFontHeight((short) 50);
					font7.setFontName("Arial");
					font7.setColor(HSSFColor.BLACK.index);
					font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font7.setFontHeightInPoints((short) 10);

					
					my_style8.setFont(font7);
					//my_style2.setWrapText(true);
					my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					
					
					double number=0.00;
					double total=0.00;

					int rowNumber1=1;
					int rowNumber2=2;
					 Row row0 = sheet1.createRow(rowNumber1);
					 int count = 0;
							
					 int firstRow = 0, firstSgRow = 0;
						int lastRow = 0;
					
					int rowNumberCount = 1;
				
					   
					  //int rowNumberCount1 = rowNumberCount+1;
					   
				
							
					Row row5 = sheet1.createRow(rowNumberCount);
					int count5=0;
							
						Cell cell5 = row5.createCell(0);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("VOYAGE");
						
						
						Cell cell511 = row5.createCell(1);
						cell511.setCellStyle(my_style4);
						cell511.setCellValue("SECTOR");
						
						Cell cell51 = row5.createCell(2);
						cell51.setCellStyle(my_style4);
						cell51.setCellValue("ACCOUNT CODE");
						
						
						Cell cell52 = row5.createCell(3);
						cell52.setCellStyle(my_style4);
						cell52.setCellValue("ACCOUNT NAME");
						
						Cell cell521 = row5.createCell(4);
						cell521.setCellStyle(my_style4);
						cell521.setCellValue("Voucher dt");
						
						Cell cell5211 = row5.createCell(5);
						cell5211.setCellStyle(my_style4);
						cell5211.setCellValue("Voucher no");
						
						Cell cell52111 = row5.createCell(6);
						cell52111.setCellStyle(my_style4);
						cell52111.setCellValue("Description");
						
						Cell cell521113 = row5.createCell(7);
						cell521113.setCellStyle(my_style4);
						cell521113.setCellValue("Payer name");
						
						Cell cell521178 = row5.createCell(8);
						cell521178.setCellStyle(my_style4);
						cell521178.setCellValue("Vessel");
						
						
						Cell cell521189 = row5.createCell(9);
						cell521189.setCellStyle(my_style4);
						cell521189.setCellValue("Voyage");
						
						Cell cell521176 = row5.createCell(10);
						cell521176.setCellStyle(my_style4);
						cell521176.setCellValue("Pol");
				
						Cell cell52114674 = row5.createCell(11);
						cell52114674.setCellStyle(my_style4);
						cell52114674.setCellValue("Pod");
						
						
						cell5 = row5.createCell(12);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("USD DEBIT");
						
						cell5 = row5.createCell(13);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("USD CREDIT");
						
						cell5 = row5.createCell(14);
						cell5.setCellStyle(my_style4);
						cell5.setCellValue("BALANCE");
						
						
						
						int rowNumberCount4 = rowNumberCount+1;
						//int sno1 = 1;
						   for (UnfinishedvoyageBean values : bean1) {
								
							   int count6 = 0;
							   Row row6 = sheet1.createRow(rowNumberCount4++);

							  /* Cell cell2 = row2.createCell(count2++);
							   cell2.setCellStyle(my_style2);					
							   cell2.setCellValue(sno++);*/
								
							   Cell  cell6 = row6.createCell(0);
							   cell6.setCellStyle(my_style2);
							   cell6.setCellValue(values.getVoyageId());
							   
							   
							   Cell  cell611 = row6.createCell(1);
							   cell611.setCellStyle(my_style2);
							   cell611.setCellValue(values.getSector());
							   
							   row6.createCell(2).setCellStyle(my_style2);
							   row6.createCell(3).setCellStyle(my_style2);
							   row6.createCell(4).setCellStyle(my_style2);
							   row6.createCell(5).setCellStyle(my_style2);
							   row6.createCell(6).setCellStyle(my_style2);
							   row6.createCell(7).setCellStyle(my_style2);
							   row6.createCell(8).setCellStyle(my_style2);
							   row6.createCell(9).setCellStyle(my_style2);
							   row6.createCell(10).setCellStyle(my_style2);
							   row6.createCell(11).setCellStyle(my_style2);
								
							   cell6 = row6.createCell(12);
							   cell6.setCellStyle(my_style2);
							   cell6.setCellValue(values.getUsdDebit());

							   cell6 = row6.createCell(13);
							   cell6.setCellStyle(my_style2);
							   cell6.setCellValue(values.getUsdCredit());
							   
							   cell6 = row6.createCell(14);
							   cell6.setCellStyle(my_style2);
							   cell6.setCellValue(values.getBalance());
							   total=total+values.getBalance();
							   firstRow = rowNumberCount4;
							   
							  if(values.getSubreportrev1().size() > 0){
								  for (UnfinishedvoyageBean values1 : values.getSubreportrev1()) {
									
									   
									  Row row61 = sheet1.createRow(rowNumberCount4++);
									  firstSgRow = rowNumberCount4;
									 
									  Cell  cell61 = row61.createCell(0);
									  row61.createCell(0).setCellStyle(my_style2);
									  row61.createCell(1).setCellStyle(my_style2);
								
									  
									  cell61 = row61.createCell(2);
									   cell61.setCellStyle(my_style2);
									   cell61.setCellValue(values1.getAccountNo());
									   
									   cell61 = row61.createCell(3);
									   cell61.setCellStyle(my_style2);
									   cell61.setCellValue(values1.getAccountName());
									   
									   cell61 = row61.createCell(12);
									   cell61.setCellStyle(my_style2);
									   cell61.setCellValue(values1.getUsdDebit());

									   cell61 = row61.createCell(13);
									   cell61.setCellStyle(my_style2);
									   cell61.setCellValue(values1.getUsdCredit());
									   
									   cell61 = row61.createCell(14);
									   cell61.setCellStyle(my_style2);
									   cell61.setCellValue(values1.getBalance());
									   total=total+values1.getBalance();
									   String voucher="",voucherdate="",desc="",pay="",vessel="",voyage="",pol="",pod="";
									   Double usdebit=0.0;
								       Double uscredit=0.0;
										if (values1.getSubreportrevex().size() > 0) {
											for (UnfinishedvoyageBean objTrialBalanceTransactionBean : values1.getSubreportrevex()) {
												Row rowah = sheet1.createRow(rowNumberCount4++);
												rowah.setHeight((short) 350);
												Cell cellah0 = rowah.createCell(0);
												rowah.createCell(0).setCellStyle(my_style2);
												rowah.createCell(1).setCellStyle(my_style2);
												rowah.createCell(2).setCellStyle(my_style2);
												rowah.createCell(3).setCellStyle(my_style2);
												   
												cellah0 = rowah.createCell(4);
												cellah0.setCellStyle(my_style2);
												cellah0.setCellValue(objTrialBalanceTransactionBean.getVoucherDate());
												
												cellah0 = rowah.createCell(5);
												cellah0.setCellStyle(my_style2);
												cellah0.setCellValue(objTrialBalanceTransactionBean.getVoucherNo());
												
												cellah0 = rowah.createCell(6);
												cellah0.setCellStyle(my_style2);
												cellah0.setCellValue(objTrialBalanceTransactionBean.getDescription());
												
												cellah0 = rowah.createCell(7);
												cellah0.setCellStyle(my_style2);
												cellah0.setCellValue(objTrialBalanceTransactionBean.getPayerName());
												
												cellah0 = rowah.createCell(8);
												cellah0.setCellStyle(my_style2);
												cellah0.setCellValue(objTrialBalanceTransactionBean.getVesselCode());
												
												cellah0 = rowah.createCell(9);
												cellah0.setCellStyle(my_style2);
												cellah0.setCellValue(objTrialBalanceTransactionBean.getVoyageId());
												
												cellah0 = rowah.createCell(10);
												cellah0.setCellStyle(my_style2);
												cellah0.setCellValue(objTrialBalanceTransactionBean.getPol());


												cellah0 = rowah.createCell(11);
												cellah0.setCellStyle(my_style2);
												cellah0.setCellValue(objTrialBalanceTransactionBean.getPod());
												   
												cellah0 = rowah.createCell(12);
												cellah0.setCellStyle(my_style2);
												cellah0.setCellValue(objTrialBalanceTransactionBean.getUsdDebit());
												   
												cellah0 = rowah.createCell(13);
												cellah0.setCellStyle(my_style2);
												cellah0.setCellValue(objTrialBalanceTransactionBean.getUsdCredit());
												   
												cellah0 = rowah.createCell(14);
												cellah0.setCellStyle(my_style2);
												cellah0.setCellValue("");  
											
												   
												   
												   
												
											}
											
											Row rowah = sheet1.createRow(rowNumberCount4++);
											rowah.setHeight((short) 350);
											Cell cellah0 = rowah.createCell(0);
											rowah.createCell(0).setCellStyle(my_style2);
											rowah.createCell(1).setCellStyle(my_style2);
											rowah.createCell(2).setCellStyle(my_style2);
											rowah.createCell(3).setCellStyle(my_style2);

											cellah0 = rowah.createCell(4);
											cellah0.setCellStyle(my_style2);
											cellah0.setCellValue(voucher);
											
											cellah0 = rowah.createCell(5);
											cellah0.setCellStyle(my_style2);
											cellah0.setCellValue(voucherdate);
											
											cellah0 = rowah.createCell(6);
											cellah0.setCellStyle(my_style2);
											cellah0.setCellValue(desc);
											
											cellah0 = rowah.createCell(7);
											cellah0.setCellStyle(my_style2);
											cellah0.setCellValue(pay);
											
											cellah0 = rowah.createCell(8);
											cellah0.setCellStyle(my_style2);
											cellah0.setCellValue(vessel);
											
											cellah0 = rowah.createCell(9);
											cellah0.setCellStyle(my_style2);
											cellah0.setCellValue(voyage);
											
											cellah0 = rowah.createCell(10);
											cellah0.setCellStyle(my_style2);
											cellah0.setCellValue(pol);


											cellah0 = rowah.createCell(11);
											cellah0.setCellStyle(my_style2);
											cellah0.setCellValue(pod);
											   
											cellah0 = rowah.createCell(12);
											cellah0.setCellStyle(my_style2);
											cellah0.setCellValue(usdebit);
											   
											cellah0 = rowah.createCell(13);
											cellah0.setCellStyle(my_style2);
											cellah0.setCellValue(uscredit);
											   
											cellah0 = rowah.createCell(14);
											cellah0.setCellStyle(my_style2);
											cellah0.setCellValue("");  
											rowNumberCount4--;
											
											
										  
										}
									   
										lastRow = rowNumberCount4;
										sheet1.groupRow(firstSgRow, lastRow);
										sheet1.setRowGroupCollapsed(firstSgRow, true);
									  
								  }
								  
								  
								 
							  }
							  
							  lastRow = rowNumberCount4;
							  sheet1.groupRow(firstRow, lastRow);
							  sheet1.setRowGroupCollapsed(firstRow, true);
								
								//rowNumberCount = rowNumberCount + 1;
						   }
						   
						   Row row64 = sheet1.createRow(rowNumberCount4);

							  /* Cell cell2 = row2.createCell(count2++);
							   cell2.setCellStyle(my_style2);					
							   cell2.setCellValue(sno++);*/
						   
						   Cell  cell6 = row64.createCell(0);
						   cell6.setCellStyle(my_style2);
						   cell6.setCellValue("TOTAL");
								
							cell6 = row64.createCell(14);
							   cell6.setCellStyle(my_style2);
							   cell6.setCellValue(total);
							
							
							
				} catch (Exception e) {
					e.printStackTrace();
				}		
				
			}
			
			
			
			private void setExcelRows1(Sheet sheet1, XSSFWorkbook wb, UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) throws IOException, Exception {
				// TODO Auto-generated method stub
						//List<Map<String, Object>> bean = jdbcTemplate.queryForList(StorageInvoiceReportQueryUtil.VIEW_LIST, new Object[] { objRequestBean.getFromDate(), objRequestBean.getToDate()});
				UnfinishedvoyagecostBean bean2 =new UnfinishedvoyagecostBean();
				
				bean2.setCloseDate(objRequestBean.getCloseDate());
				List<UnfinishedvoyagecostBean> bean1=new ArrayList<>();
				bean1=reportdao.generatecostsheet2(bean2);
				
				UnfinishedvoyagecostBean bean3 =new UnfinishedvoyagecostBean();

				
				List<UnfinishedvoyagecostBean> invoicelist=new ArrayList<>();
				bean3.setCloseDate(objRequestBean.getCloseDate());
				invoicelist=reportdao.generatecostsheet3(bean3);
						
				try {
					
					XSSFCellStyle my_style2 = wb.createCellStyle();
					Font font1 = wb.createFont();
					font1.setFontHeight((short) 50);
					font1.setFontName("Arial");
					font1.setColor(HSSFColor.BLACK.index);
					font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font1.setFontHeightInPoints((short) 10);

					
					my_style2.setFont(font1);
					//my_style2.setWrapText(true);
					my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					my_style2.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
				
					XSSFCellStyle my_style3 = wb.createCellStyle();
					Font font2 = wb.createFont();
					font2.setFontHeight((short) 150);
					font2.setFontName("Arial");
					font2.setColor(HSSFColor.BLACK.index);
					font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font2.setFontHeightInPoints((short) 10);

					my_style3.setFont(font2);			
					my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

					
					XSSFCellStyle my_style4 = wb.createCellStyle();
					my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					my_style4.setFillForegroundColor(IndexedColors.SKY_BLUE.getIndex());
					my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
					my_style4.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					Font font3 = wb.createFont();
					font3.setFontHeight((short) 150);
					font3.setFontName("Arial");
					font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font3.setColor(HSSFColor.BLACK.index);
					font3.setFontHeightInPoints((short) 10);
					my_style4.setFont(font3);
					
					XSSFCellStyle my_style8 = wb.createCellStyle();
					Font font7 = wb.createFont();
					font7.setFontHeight((short) 50);
					font7.setFontName("Arial");
					font7.setColor(HSSFColor.BLACK.index);
					font7.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font7.setFontHeightInPoints((short) 10);

					
					my_style8.setFont(font7);
					//my_style2.setWrapText(true);
					my_style8.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style8.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					my_style8.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					
					
					double number=0.00;
					int rowNumber1=0;
					int rowNumber2=1;
					   
					  
					   
					   Row row4 = sheet1.createRow(rowNumber1);
						 int count3 = 0;
								
							Cell cell4 = row4.createCell(count3++);
							cell4.setCellStyle(subHeaderStyle);
							cell4.setCellValue("REVENUE FLS DETAILS");
							
							cell4 = row4.createCell(count3++);
							cell4.setCellStyle(subHeaderStyle);
							cell4.setCellValue("");
							
							
							
							Row row5 = sheet1.createRow(rowNumber2);
							int count5=0;
									
								Cell cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("VOYAGE");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("POL");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("POD");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("FPOD");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("SAILING DATE");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("CUSTOMER");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("STACK");
								
								
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("SLOT");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("BL NO");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
							    cell5.setCellValue("LOADING NO");
									
								 cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("BOOKING DETAIL NO");
								
								
								
								
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("M20");
								
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("M40");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("M45");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("D20");
							
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("D40");
								
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("D45");
								
								cell5 = row5.createCell(count5++);
								cell5.setCellStyle(my_style4);
								cell5.setCellValue("R20");
							
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("R40");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("OOG20");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("OOG40");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("RI20");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("RI40");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("FLEXI 20");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("FLEXI 40");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("IM51 20");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("IM51 40");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("NO OF TUES");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("TOTAL WEIGHT");	
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("MH40");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("DH40");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("RH40");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("DI20");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("DI40");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("MI20");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("MI40");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("ODO 20");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("ODO 40");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("OOGI 20");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("OOGI 40");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("IMCO 20");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("IMCO 40");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("DI 45");
									
									
									
									
									
									
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("TOTAL MOVES");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("APPROVED DATE");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("WONO");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("INVOICETO");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("SHIPMENT");
									
									
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("SPECIAL");

									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("BILLING TERMS");
									
									
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("SUBSLOT");
									
									cell5 = row5.createCell(count5++);
									cell5.setCellStyle(my_style4);
									cell5.setCellValue("REMARKS");
								
								int rowNumber3 = rowNumber2+1;
								//int sno1 = 1;
								   for (UnfinishedvoyagecostBean values : bean1) {
										
									   int count6 = 0;
									   Row row6 = sheet1.createRow(rowNumber3++);

									  /* Cell cell2 = row2.createCell(count2++);
									   cell2.setCellStyle(my_style2);					
									   cell2.setCellValue(sno++);*/
										
									   Cell  cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getVoyage_id());
										
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getPol());

									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getPod());
									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getFpod());
									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style2);
									   cell6.setCellValue(values.getSailingdate());
									   
									   if(values.getMloname()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getMloname());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue("");
									   }
									   
									   if(values.getStack_type()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getStack_type());
									   }
									   else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue("");
									   }
									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style8);
									   cell6.setCellValue(values.getSlotname());
									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style8);
									   cell6.setCellValue(values.getBlno());
									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style8);
									   cell6.setCellValue(values.getLoading_id());
								
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style8);
									   cell6.setCellValue(values.getBook_dtl_id());
									   
						
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getM20());
									   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getM40());
									  
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getM45());
									  
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getD20());
									
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getD40());
									   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getD45());
									  
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getR20());
									  
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getR40());
									   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getOog20());
									   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getOog40());
									  
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getRi20());
									  
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getRi40());
									   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getFlexi_20());
									   
									   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getFlexi_40());
										   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getIm51_20());
										   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getIm51_40());
										   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getNo_of_teus());
									
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getTotal_weight().doubleValue());
										   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getMh40());
									  
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getDh40());
										   
										      cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getRh40());
									   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getDi20());
										   
										   
										    cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getDi40());
										   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getMi20());
									   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getMi40());
										   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getOdo20());
										   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getOdo40());
										   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getOogi20());
										   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getOogi40());
									   
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getImco_20());
									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style8);
									   cell6.setCellValue(values.getImco_40());
									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style8);
									   cell6.setCellValue(values.getDi45());
									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style8);
									   cell6.setCellValue(values.getTotal_moves());
								   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style8);
									   cell6.setCellValue(values.getApprovedt());
									   
									   if(values.getWo_no()!=null){
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style8);
									   cell6.setCellValue(values.getWo_no());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue("");
									   }
								   
									   if(values.getInvoiceto()!=null){
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style8);
									   cell6.setCellValue(values.getInvoiceto());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue("");
									   }
								   
									   if(values.getShipment()!=null){
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style8);
									   cell6.setCellValue(values.getShipment());
									   }else{
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue("");
									   }
									   
									   if(values.getSpecial()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style2);
										   cell6.setCellValue(values.getSpecial());
										   }else{
											   cell6 = row6.createCell(count6++);
											   cell6.setCellStyle(my_style8);
											   cell6.setCellValue("");
										   }
										   
										  
										   
										   if(values.getBilling_terms()!=null){
											   cell6 = row6.createCell(count6++);
											   cell6.setCellStyle(my_style8);
											   cell6.setCellValue(values.getBilling_terms());
										   }else{
											   cell6 = row6.createCell(count6++);
											   cell6.setCellStyle(my_style8);
											   cell6.setCellValue("");
										   }
									   
									  
									   
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style8);
									   cell6.setCellValue(values.getSubslotname());
									   
									   if(values.getRemarks()!=null){
										   cell6 = row6.createCell(count6++);
										   cell6.setCellStyle(my_style8);
										   cell6.setCellValue(values.getRemarks());
									   }
								   else{
									   cell6 = row6.createCell(count6++);
									   cell6.setCellStyle(my_style8);
									   cell6.setCellValue("");
								   }
									   
									  
										//rowNumberCount = rowNumberCount + 1;
								   }
								   
								   int rowNumberCount1 = rowNumber3+1;
								   Row row7 = sheet1.createRow(rowNumberCount1);
								   
								   int count6 = 0;
								   
								   Cell cell77 = row7.createCell(count6++);
								   cell77.setCellStyle(subHeaderStyle);
								   cell77.setCellValue("INVOICE DETAILS");
									
								   cell77 = row7.createCell(count6++);
								   cell77.setCellStyle(subHeaderStyle);
								   cell77.setCellValue("");
								   
								   int rowNumberCount2 = rowNumberCount1+1;
								   Row row8 = sheet1.createRow(rowNumberCount2);
									int count7=0;
											
									
									Cell cell7 = row8.createCell(count7++);
									cell7.setCellStyle(my_style4);
									cell7.setCellValue("VOYAGE");
									
									
									 cell7 = row8.createCell(count7++);
									cell7.setCellStyle(my_style4);
									cell7.setCellValue("POL");
									
										 cell7 = row8.createCell(count7++);
										cell7.setCellStyle(my_style4);
										cell7.setCellValue("INVOICE NO");
										
										cell7 = row8.createCell(count7++);
										cell7.setCellStyle(my_style4);
										cell7.setCellValue("INVOICE DATE");
										
										cell7 = row8.createCell(count7++);
										cell7.setCellStyle(my_style4);
										cell7.setCellValue("INVOICE AMOUNT");
										
										cell7 = row8.createCell(count7++);
										cell7.setCellStyle(my_style4);
										cell7.setCellValue("CUSTOMER");
										
										int rowNumberCount4 = rowNumberCount2+1;
										
										   for (UnfinishedvoyagecostBean values : invoicelist) {
												
											   int count8 = 0;
											   Row row9 = sheet1.createRow(rowNumberCount4++);

											   
											   Cell cell2 = row9.createCell(count8++);
											   cell2.setCellStyle(my_style2);					
											   cell2.setCellValue(values.getVoyage());
											   
											    cell2 = row9.createCell(count8++);
											   cell2.setCellStyle(my_style2);					
											   cell2.setCellValue(values.getInvpol());
											   
											    cell2 = row9.createCell(count8++);
											   cell2.setCellStyle(my_style2);					
											   cell2.setCellValue(values.getInvoiceno());
												
											   Cell  cell6 = row9.createCell(count8++);
											   cell6.setCellStyle(my_style2);
											   cell6.setCellValue(values.getInvoicedt());
												
											   cell6 = row9.createCell(count8++);
											   cell6.setCellStyle(my_style2);
											   cell6.setCellValue(values.getBc_amount());

											   cell6 = row9.createCell(count8++);
											   cell6.setCellStyle(my_style2);
											   cell6.setCellValue(values.getCustomercode());
										   }
										
										
								   
								   
							
							
							
				} catch (Exception e) {
					e.printStackTrace();
				}		
				
			}
			
			
			public String checkNullVal(String value) {
				String val="0";
				try {
					val = value == null || value.equals("null") || value.isEmpty() ? "0" :value;
				} catch (Exception e) {

					return val;
				}

				return val;
			}


			private void setExcelSubHeader(Sheet sheet1,XSSFWorkbook wb,UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) {
		// TODO Auto-generated method stub
				try {
					
					int rowNumber = 0;	
					
					XSSFCellStyle my_style4 = wb.createCellStyle();
					my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
					my_style4.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
					my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
					Font font3 = wb.createFont();
					font3.setFontHeight((short) 150);
					font3.setFontName("Arial");
					font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
					font3.setColor(HSSFColor.BLACK.index);
					font3.setFontHeightInPoints((short) 10);
					my_style4.setFont(font3);
					
					XSSFCellStyle my_style6 = wb.createCellStyle();
					Font font5 = wb.createFont();
					font5.setFontHeight((short) 50);
					font5.setFontName("Arial");
					font5.setColor(HSSFColor.BLACK.index);
					font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);
					font5.setFontHeightInPoints((short) 10);

					
					my_style6.setFont(font5);
					//my_style2.setWrapText(true);
					my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style6.setAlignment(XSSFCellStyle.ALIGN_LEFT);
					my_style6.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
					my_style6.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
					
					Row row0 = sheet1.createRow((short)0);
					row0.setHeight((short) 700);
					subHeaderStyle.setWrapText(true);
					sheet1.addMergedRegion(new CellRangeAddress(0, 0, 0,14));
				    Cell cell = row0.createCell(rowNumber++);
					cell.setCellStyle(my_style4);
					cell.setCellValue("COMPLETED VOYAGES INCOME");

					/*cell = row0.createCell(rowNumber++);
					cell.setCellStyle(my_style6);
					cell.setCellValue(objRequestBean.getCloseDate());*/

					/*cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("TRANACTION DATE");

					cell = row0.createCell(rowNumber++);
					cell.setCellStyle(subHeaderStyle);
					cell.setCellValue("POSTED BY");*/

					
				}
				catch (Exception e) {
					e.printStackTrace();
				}
		
	}
			
			
			
			private void setExcelSubHeaderunif(Sheet sheet1,XSSFWorkbook wb,UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) {
				// TODO Auto-generated method stub
						try {
							
							int rowNumber = 0;	
							
							XSSFCellStyle my_style4 = wb.createCellStyle();
							my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
							my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
							my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
							my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
							my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
							my_style4.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
							my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
							Font font3 = wb.createFont();
							font3.setFontHeight((short) 150);
							font3.setFontName("Arial");
							font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
							font3.setColor(HSSFColor.BLACK.index);
							font3.setFontHeightInPoints((short) 10);
							my_style4.setFont(font3);
							
							XSSFCellStyle my_style6 = wb.createCellStyle();
							Font font5 = wb.createFont();
							font5.setFontHeight((short) 50);
							font5.setFontName("Arial");
							font5.setColor(HSSFColor.BLACK.index);
							font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);
							font5.setFontHeightInPoints((short) 10);

							
							my_style6.setFont(font5);
							//my_style2.setWrapText(true);
							my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
							my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
							my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
							my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
							my_style6.setAlignment(XSSFCellStyle.ALIGN_LEFT);
							my_style6.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
							my_style6.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
							
							Row row0 = sheet1.createRow((short)0);
							row0.setHeight((short) 700);
							subHeaderStyle.setWrapText(true);

						    Cell cell = row0.createCell(rowNumber++);
							cell.setCellStyle(my_style4);
							cell.setCellValue("CLOSING DATE");

							cell = row0.createCell(rowNumber++);
							cell.setCellStyle(my_style6);
							cell.setCellValue(objRequestBean.getCloseDate());

							/*cell = row0.createCell(rowNumber++);
							cell.setCellStyle(subHeaderStyle);
							cell.setCellValue("TRANACTION DATE");

							cell = row0.createCell(rowNumber++);
							cell.setCellStyle(subHeaderStyle);
							cell.setCellValue("POSTED BY");*/

							
						}
						catch (Exception e) {
							e.printStackTrace();
						}
				
			}
			
			
			
			private void setExcelSubHeaderuf(Sheet sheet1,XSSFWorkbook wb,UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) {
				// TODO Auto-generated method stub
						try {
							
							int rowNumber = 0;	
							
							XSSFCellStyle my_style4 = wb.createCellStyle();
							my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
							my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
							my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
							my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
							my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
							my_style4.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
							my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
							Font font3 = wb.createFont();
							font3.setFontHeight((short) 150);
							font3.setFontName("Arial");
							font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
							font3.setColor(HSSFColor.BLACK.index);
							font3.setFontHeightInPoints((short) 10);
							my_style4.setFont(font3);
							
							XSSFCellStyle my_style6 = wb.createCellStyle();
							Font font5 = wb.createFont();
							font5.setFontHeight((short) 50);
							font5.setFontName("Arial");
							font5.setColor(HSSFColor.BLACK.index);
							font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);
							font5.setFontHeightInPoints((short) 10);

							
							my_style6.setFont(font5);
							//my_style2.setWrapText(true);
							my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
							my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
							my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
							my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
							my_style6.setAlignment(XSSFCellStyle.ALIGN_LEFT);
							my_style6.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
							my_style6.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
							
							Row row0 = sheet1.createRow((short)0);
							row0.setHeight((short) 700);
							subHeaderStyle.setWrapText(true);
							sheet1.addMergedRegion(new CellRangeAddress(0, 0, 0,14));
						    Cell cell = row0.createCell(rowNumber++);
							cell.setCellStyle(my_style4);
							cell.setCellValue("UNFINISHED VOYAGES INCOME");

							/*cell = row0.createCell(rowNumber++);
							cell.setCellStyle(my_style6);
							cell.setCellValue(objRequestBean.getCloseDate());*/

							/*cell = row0.createCell(rowNumber++);
							cell.setCellStyle(subHeaderStyle);
							cell.setCellValue("TRANACTION DATE");

							cell = row0.createCell(rowNumber++);
							cell.setCellStyle(subHeaderStyle);
							cell.setCellValue("POSTED BY");*/

							
						}
						catch (Exception e) {
							e.printStackTrace();
						}
				
			}
			
			
			
			private void setExcelSubHeader1(Sheet sheet1,XSSFWorkbook wb,UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) {
				// TODO Auto-generated method stub
						try {
							
							int rowNumber = 0;	
							
							XSSFCellStyle my_style4 = wb.createCellStyle();
							my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
							my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
							my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
							my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
							my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
							my_style4.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
							my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
							Font font3 = wb.createFont();
							font3.setFontHeight((short) 150);
							font3.setFontName("Arial");
							font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
							font3.setColor(HSSFColor.BLACK.index);
							font3.setFontHeightInPoints((short) 10);
							my_style4.setFont(font3);
							
							XSSFCellStyle my_style6 = wb.createCellStyle();
							Font font5 = wb.createFont();
							font5.setFontHeight((short) 50);
							font5.setFontName("Arial");
							font5.setColor(HSSFColor.BLACK.index);
							font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);
							font5.setFontHeightInPoints((short) 10);

							
							my_style6.setFont(font5);
							//my_style2.setWrapText(true);
							my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
							my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
							my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
							my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
							my_style6.setAlignment(XSSFCellStyle.ALIGN_LEFT);
							my_style6.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
							my_style6.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
							
							Row row0 = sheet1.createRow((short)0);
							row0.setHeight((short) 700);
							subHeaderStyle.setWrapText(true);
							sheet1.addMergedRegion(new CellRangeAddress(0, 0, 0,14));
						    Cell cell = row0.createCell(rowNumber++);
							cell.setCellStyle(my_style4);
							cell.setCellValue("COMPLETED VOYAGES EXPENSE");

							/*cell = row0.createCell(rowNumber++);
							cell.setCellStyle(my_style6);
							cell.setCellValue(objRequestBean.getCloseDate());*/

							/*cell = row0.createCell(rowNumber++);
							cell.setCellStyle(subHeaderStyle);
							cell.setCellValue("TRANACTION DATE");

							cell = row0.createCell(rowNumber++);
							cell.setCellStyle(subHeaderStyle);
							cell.setCellValue("POSTED BY");*/

							
						}
						catch (Exception e) {
							e.printStackTrace();
						}
				
			}
			
			
			private void setExcelSubHeader1uf(Sheet sheet1,XSSFWorkbook wb,UnfinishedvoyageBean objRequestBean, XSSFCellStyle subHeaderStyle) {
				// TODO Auto-generated method stub
						try {
							
							int rowNumber = 0;	
							
							XSSFCellStyle my_style4 = wb.createCellStyle();
							my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
							my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
							my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
							my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
							my_style4.setAlignment(XSSFCellStyle.ALIGN_CENTER);
							my_style4.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
							my_style4.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
							Font font3 = wb.createFont();
							font3.setFontHeight((short) 150);
							font3.setFontName("Arial");
							font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
							font3.setColor(HSSFColor.BLACK.index);
							font3.setFontHeightInPoints((short) 10);
							my_style4.setFont(font3);
							
							XSSFCellStyle my_style6 = wb.createCellStyle();
							Font font5 = wb.createFont();
							font5.setFontHeight((short) 50);
							font5.setFontName("Arial");
							font5.setColor(HSSFColor.BLACK.index);
							font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);
							font5.setFontHeightInPoints((short) 10);

							
							my_style6.setFont(font5);
							//my_style2.setWrapText(true);
							my_style6.setBorderBottom(XSSFCellStyle.BORDER_THIN);
							my_style6.setBorderLeft(XSSFCellStyle.BORDER_THIN);
							my_style6.setBorderRight(XSSFCellStyle.BORDER_THIN);
							my_style6.setBorderTop(XSSFCellStyle.BORDER_THIN);
							my_style6.setAlignment(XSSFCellStyle.ALIGN_LEFT);
							my_style6.setFillForegroundColor(IndexedColors.YELLOW.getIndex());
							my_style6.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
							
							Row row0 = sheet1.createRow((short)0);
							row0.setHeight((short) 700);
							subHeaderStyle.setWrapText(true);
							sheet1.addMergedRegion(new CellRangeAddress(0, 0, 0,12));
						    Cell cell = row0.createCell(rowNumber++);
							cell.setCellStyle(my_style4);
							cell.setCellValue("UNFINISHED VOYAGES EXPENSE");

							/*cell = row0.createCell(rowNumber++);
							cell.setCellStyle(my_style6);
							cell.setCellValue(objRequestBean.getCloseDate());*/

							/*cell = row0.createCell(rowNumber++);
							cell.setCellStyle(subHeaderStyle);
							cell.setCellValue("TRANACTION DATE");

							cell = row0.createCell(rowNumber++);
							cell.setCellStyle(subHeaderStyle);
							cell.setCellValue("POSTED BY");*/

							
						}
						catch (Exception e) {
							e.printStackTrace();
						}
				
			}


			/*private void setExcelMainHeader(Sheet sheet1, XSSFCellStyle mainHeaderStyle, CompdatewieslistBean objRequestBean) throws ParseException {
				
		// TODO Auto-generated method stub
				Row row = sheet1.createRow(0);
				sheet1.addMergedRegion(new CellRangeAddress(0, 1, 0, 18));
				Cell cell = row.createCell((short) 0);
				cell.setCellStyle(mainHeaderStyle);
			//	cell.setCellValue(" MARSALINER - STORAGE INVOICE REPORT " + " ( " + objRequestBean.getFromDate() + " TO " + objRequestBean.getToDate() + " ) ");
				
				Row row2 = sheet1.createRow(2);
				String fromdate = objRequestBean.getFromDate();
				Cell cell1 = row2.createCell((short) 3);
				cell1.setCellStyle(mainHeaderStyle);
				cell1.setCellValue(fromdate);

				Row row3 = sheet1.createRow(3);
				String todate = objRequestBean.getToDate();
				Cell cell2 = row3.createCell((short) 6);
				cell2.setCellStyle(mainHeaderStyle);
				cell2.setCellValue(todate);
		
	}*/
			
			
			
				private static void writeExcel(XSSFWorkbook myWorkBook, String filePath, String number) {
				//String l_str_file_out = "C:\\GeneratedExcelfiles\\MISreports" +File.separator +"BunkerReport" + number + ".xlsx";
				String l_str_file_out = filePath  +File.separator + "/Unfinishedvoyage_Report" + number + ".xlsx";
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
				
				private static void writeExcelcomp(XSSFWorkbook myWorkBook, String filePath, String number) {
					//String l_str_file_out = "C:\\GeneratedExcelfiles\\MISreports" +File.separator +"BunkerReport" + number + ".xlsx";
					String l_str_file_out = filePath  +File.separator + "/Completedvoyage_Report" + number + ".xlsx";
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
				
				
				
				
				private static void writeExcelSummary(XSSFWorkbook myWorkBook, String filePath, String number) {
					//String l_str_file_out = "C:\\GeneratedExcelfiles\\MISreports" +File.separator +"BunkerReport" + number + ".xlsx";
					String l_str_file_out = filePath  +File.separator + "/ROB_Revenue_Report" + number + ".xlsx";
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
				
				
				private static void writeExcelSummary1(XSSFWorkbook myWorkBook, String filePath, String number) {
					//String l_str_file_out = "C:\\GeneratedExcelfiles\\MISreports" +File.separator +"BunkerReport" + number + ".xlsx";
					String l_str_file_out = filePath  +File.separator + "/ROB_Cost_Report" + number + ".xlsx";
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
				
				private void writeExcelForAttach(XSSFWorkbook wb, String path,String number,String closedate,String company) throws Exception {
					// TODO Auto-generated method stub
					try {
						String filepath = path + "/ROB_Cost_Report" + number + ".xlsx";
					String name="ROB_Cost_Report";
						reportdao.deleteFiles(name,company);
						
					} catch (Exception e) {
						e.printStackTrace();
					}
					

					
					reportdao.insertFiles(number,"ROB_Cost_Report" + number + ".xlsx",path,closedate,company);
					

				}
				
				private void writeExcelForAttachRevenuesum(XSSFWorkbook wb, String path,String number,String closedate,String company) throws Exception {
					// TODO Auto-generated method stub
					try {
						String filepath = path + "/ROB_Revenue_Report" + number + ".xlsx";
						String name="ROB_Revenue_Report";
						reportdao.deleteFiles(name,company);
						
					} catch (Exception e) {
						e.printStackTrace();
					}
					

					
					reportdao.insertFiles(number,"ROB_Revenue_Report" + number + ".xlsx",path,closedate,company);
					

				}
				
				private void writeExcelForAttachUnfinished(XSSFWorkbook wb, String path,String number,String closedate,String company) throws Exception {
					// TODO Auto-generated method stub
					try {
						String filepath = path + "/Unfinishedvoyage_Report" + number + ".xlsx";
						String name="Unfinishedvoyage_Report";
						reportdao.deleteFiles(name,company);
						
					} catch (Exception e) {
						e.printStackTrace();
					}
					

					
					reportdao.insertFiles(number,"Unfinishedvoyage_Report" + number + ".xlsx",path,closedate,company);
					

				}
				
				private void writeExcelForAttachcomp(XSSFWorkbook wb, String path,String number,String closedate,String company) throws Exception {
					// TODO Auto-generated method stub
					try {
						String filepath = path + "/Completedvoyage_Report" + number + ".xlsx";
						String name="Completedvoyage_Report";
						reportdao.deleteFiles(name,company);
						
					} catch (Exception e) {
						e.printStackTrace();
					}
					

					
					reportdao.insertFiles(number,"Completedvoyage_Report" + number + ".xlsx",path,closedate,company);
					

				}

				
								
}

