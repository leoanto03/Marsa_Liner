package com.feedertech.salesmktg.pricing.customerRateRequest;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.jxls.common.CellData.CellType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.dpa.portnet.PortNetDAO;
import com.feedertech.operations.loading.transSummary.TransModuleMailFormat;
import com.feedertech.salesmktg.pricing.sfsrate.SfsRateService;
import com.feedertech.salesmktg.pricing.sfsrate.SfsRateViolationBean;
import com.feedertech.salesmktg.quotation.QuotationBean;
import com.feedertech.salesmktg.quotation.QuotationDAO;
import com.feedertech.salesmktg.quotation.QuotationPortPairBean;
import com.feedertech.salesmktg.quotation.QuotationResultBean;

@Service
public class CustomerRateReqServiceImpl implements CustomerRateReqService {

	@Autowired
	CustomerRateReqDAO objCustomerRateReqDAO;
	@Autowired
	QuotationDAO objQuotationDAO;

	/** SFS Rate (F3895) -- customer-wise floor enforced on bulk upload. */
	@Autowired
	SfsRateService objSfsRateService;

	@Autowired
	PortNetDAO objPortNetDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}
	 
	
	@Override
	public List<QuotationBean> getCustomerRateReqList(int limit, int offset) throws Exception {
		return objCustomerRateReqDAO.getCustomerRateReqList(limit, offset);
	}

	@Override
	public List<QuotationBean> saveCustomerRateReqHeader(QuotationBean lQuotationBean) throws Exception {
		return objCustomerRateReqDAO.saveCustomerRateReqHeader(lQuotationBean);

	}
	
	@Override
	public List<CommonUtilityBean> getPodPorts(String service, String pol) {

	    return objCustomerRateReqDAO.getPodPorts(service, pol);

	}

	@Override
	public List<QuotationBean> getQuotationSummary(String quotation) {
		return objCustomerRateReqDAO.getQuotationSummary(quotation);
	}

	@Override
	public String getServiceCompanyCode(String service) {
		return objCustomerRateReqDAO.getServiceCompanyCode(service);
	}

	@Override
	public List<QuotationBean> saveQuotationHeader(QuotationBean lQuotationBean) throws Exception {
		return objCustomerRateReqDAO.saveQuotationHeader(lQuotationBean);

	}

	@Override
	public String saveQuotationHeaderBulk(QuotationResultBean lQuotationBean) {
		return objCustomerRateReqDAO.saveQuotationHeaderBulk(lQuotationBean);
	}

	@Override
	public void deleteCustomerRateReq(String quotation) {
		objCustomerRateReqDAO.deleteCustomerRateReq(quotation);

	}

	@Override
	public List<QuotationBean> modifyRateSummary(String quotation) {
		return objCustomerRateReqDAO.modifyRateSummary(quotation);
	}

	@Override
	public List<QuotationBean> updateCustomerRateReqHeader(QuotationBean lQuotationBean) throws Exception {
		return objCustomerRateReqDAO.updateCustomerRateReqHeader(lQuotationBean);
	}

	@Override
	public List<QuotationBean> updateCustomerRateReqHeaderAccept(QuotationBean lTransQuotBean) throws Exception {
		return objCustomerRateReqDAO.updateCustomerRateReqHeaderAccept(lTransQuotBean);
	}


	@Override
	public List<QuotationBean> updateCustomerResponse(QuotationBean lQuotationBean) {
		return objCustomerRateReqDAO.updateCustomerResponse(lQuotationBean);
	}
	
	
	@Override
	public String getOneoffCheckUser(String quotationNo, String quotationType) {
		// TODO Auto-generated method stub
		return objCustomerRateReqDAO.getOneoffCheckUser(quotationNo,quotationType);
	}

	@Override
	public void excellexport(QuotationBean objWholeData, String filepath, String fileNme) {
		
		
		String Formcode = "F0224";
		String Exporttype=".xlsx";
		String ExportName="Customer_rate_request";

		try {
			
			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Report");
			sheet1.setZoom(4, 5);

			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Calibri");
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			org.apache.poi.ss.usermodel.Cell cell;

			// Footer footer = sheet1.getFooter();
			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);

			PrintSetup ps = sheet1.getPrintSetup();

			// sheet1.setAutobreaks(true);

			ps.setFitHeight((short) 1);
			ps.setFitWidth((short) 1);
			ps.setFooterMargin(0);
			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 9);
			ps.setHeaderMargin(0);

			XSSFColor color_blue = getXSSFColor("336699");

			Font font2 = wb.createFont();
			CellStyle style2 = wb.createCellStyle();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial Black");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font2).setColor(color_blue);
			font2.setUnderline(XSSFFont.U_SINGLE);
			style2.setFont(font2);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 48));
			getQuotationReportHeadings(sheet1, wb);

			Row Row = null;
			int rowIndx = 2;
			
			
			List<Map<String, Object>> rows = objCustomerRateReqDAO.excelexport(objWholeData);
			CellStyle cellStyle1 = wb.createCellStyle();
			cellStyle1.setBorderBottom((short) 1);
			cellStyle1.setBorderTop((short) 1);
			cellStyle1.setBorderRight((short) 1);
			cellStyle1.setBorderLeft((short) 1);
 
			CreationHelper createHelper = wb.getCreationHelper();
			short dateFormat = createHelper.createDataFormat().getFormat("dd/mm/yyyy");
			
			CellStyle cellStyle2 = wb.createCellStyle();
			cellStyle2.setBorderBottom((short) 1);
			cellStyle2.setBorderTop((short) 1);
			cellStyle2.setBorderRight((short) 1);
			cellStyle2.setBorderLeft((short) 1);
			cellStyle2.setWrapText(true);
			cellStyle2.setDataFormat(dateFormat);
			
			for (Map rowdb : rows) {
				int colIndx = 0;
				
				Row = sheet1.createRow(rowIndx);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("quotation_no"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mlo_short_name"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("payer_short_name"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("sector"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("vessel"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("voyage"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("pol"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("pod"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("quotation_type"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("terms_of_shipment"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("validfrom"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("validtill"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("of_m20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("of_m40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("of_m45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("of_d20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("of_d40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("of_d45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ref_d20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ref_d40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ref_d45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco_m20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco_m40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco_m45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco_d20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco_d40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco_d45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco51_m20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco51_m40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco51_m45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco51_d20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco51_d40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco51_d45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lumpsum_qty1"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lumpsum_rate1"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lumpsum_qty2"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lumpsum_rate2"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lumpsum_qty3"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lumpsum_rate3"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ows_m20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ows_m40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ows_m45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ows_d20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ows_d40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ows_d45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("rrs_m20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("rrs_m40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("rrs_m45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("rrs_d20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("rrs_d40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("rrs_d45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crs_m20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crs_m40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crs_m45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crs_d20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crs_d40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crs_d45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("flexi_m20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("flexi_m40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("flexi_m45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("flexi_d20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("flexi_d40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("flexi_d45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("odo_m20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("odo_m40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("odo_m45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("odo_d20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("odo_d40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("odo_d45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsd20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsd45"))));
				cell.setCellStyle(cellStyle1);
				
				//BAF
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafd20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafd45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssd20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssd45"))));
				cell.setCellStyle(cellStyle1);
				//EWRS
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrim20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrim40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrim45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrid20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrid40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrid45"))));
				cell.setCellStyle(cellStyle1);
				

				//////CGRS SURCHARGE//////
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsd20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsd45"))));
				cell.setCellStyle(cellStyle1);
				

				//////ECR SURCHARGE//////
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrd20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrd45"))));
				cell.setCellStyle(cellStyle1);
				

				//////TPA SURCHARGE//////
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpam20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpam40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpam45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpad20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpad40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpad45"))));
				cell.setCellStyle(cellStyle1);

				/////EMPTY MONITORING FEE///
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mtmonid20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mtmonid40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mtmonid45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mtmonim20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mtmonim40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mtmonim45"))));
				cell.setCellStyle(cellStyle1);

				/////PHC AT UMMQASR///
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcd45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcm45"))));
				cell.setCellStyle(cellStyle1);

				/////IPA ADDITIONAL STEVEDORING CHARGES///
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ipaascd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ipaascd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ipaascd45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ipaascm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ipaascm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ipaascm45"))));
				cell.setCellStyle(cellStyle1);
				
				///// TANK SURCHARGES///
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tankd20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tankd40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tankd45"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tankm20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tankm40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tankm45"))));
				cell.setCellStyle(cellStyle1);
				
				//ETS charges
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsd20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsd45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsm45"))));
				cell.setCellStyle(cellStyle1);
				//fuel eu
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eud20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eud40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eud45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eum20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eum40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eum45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("remarks"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phc_payer_name"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("email_id"))));
				cell.setCellStyle(cellStyle1);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("short_name"))));
				cell.setCellStyle(cellStyle1);
				
				rowIndx++;
			}
				
			sheet1.setDefaultColumnWidth(20);
			
			String fName = "/"+fileNme+".xlsx";
			String fileName = filepath + fName;

			FileOutputStream fileOut = new FileOutputStream(fileName);

			wb.write(fileOut);
			fileOut.close();
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
			
			/* List<Map<String, Object>> list = objCustomerRateReqDAO.excelexport(objWholeData);
			if (list.size() == 0) {
				  Map<String, Object>  bean = new HashMap<String, Object>();
				list.add(bean);
			}
			if (list.size() > 0) {
				String fName = "/" + fileNme + ".xls";
				String fileName = filepath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();

			 
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("CUSTOMER","PAYER","SECTOR","VESSEL","VOYAGE","POL","POD","QUOTATION TYPE",
								"TERMS OF SHIPMENT","VALID_FROM","VALID_TILL"
							  ,"OF-M20","OF-M40","OF-M45","OF-D20","OF-D40","OF-45","OF-R20","OF-R40","OF-R45"
							  , "IMCO-M20","IMCO-M40","IMCO-M45","IMCO-D20","IMCO-D40","IMCO-D45","IMCO 5.1 / 5.2 M20","IMCO 5.1 / 5.2 M40"," IMCO 5.1 / 5.2 M45",
							  "IMCO 5.1 / 5.2 D20","IMCO 5.1 / 5.2 D40","IMCO 5.1 / 5.2 D45","OOG-QTY1","OOG-CHARGE1","OOG-QTY2","OOG-CHARGE2","OOG-QTY3","OOG-CHARGE3",
							  "OWS-M20","OWS-M40","OWS-M45","OWS-D20","OWS-D40","OWS-45","RRS-M20","RRS-M40","RRS-M45","RRS-D20","RRS-D40","RRS-45",
							  "CRS-M20","CRS-M40","CRS-M45","CRS-D20","CRS-D40","CRS-45","FLEXI-M20","FLEXI-M40","FLEXI-M45","FLEXI-D20","FLEXI-D40",
							  "FLEXI-D45",
							  "ODO-M20","ODO-M40","ODO -M45","ODO -D20","ODO -D40","ODO -D45","REMARKS","PHC PAYER","EMAIL","QUOTATION");
 
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
				 		
					exporter.gridExport(headers, list, "mlo_short_name,payer_short_name,sector,vessel,voyage,pol,pod,quotation_type,terms_of_shipment,validfrom,"
							+ "validtill,of_m20, of_m40, of_m45, " + " of_d20, of_d40, of_d45, ref_d20, ref_d40, ref_d45,imco_m20,imco_m40,imco_m45,"
									+ " imco_d20,imco_d40,imco_d45,imco51_m20, imco51_m40, imco51_m45, imco51_d20, imco51_d40, imco51_d45, lumpsum_qty1,lumpsum_rate1"
									+ ",lumpsum_qty2,lumpsum_rate2,lumpsum_qty3,lumpsum_rate3,ows_m20, ows_m40, ows_m45, ows_d20, ows_d40, ows_d45,"
									+ "rrs_m20,rrs_m40, rrs_m45, rrs_d20, rrs_d40, rrs_d45,crs_m20, crs_m40,crs_m45, crs_d20, crs_d40, crs_d45,"
									+ "flexi_m20, flexi_m40, flexi_m45,  flexi_d20, flexi_d40, flexi_d45,odo_m20,odo_m40, odo_m45, odo_d20,"
									+ " odo_d40, odo_d45,remarks, phc_payer_name,email_id,quotation_no ", os);
				} catch (Exception e) {
				}
			}*/
			
			
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		} 

	}
	
	private void getQuotationReportHeadings(Sheet sheet1, Workbook wb) {
		Row row1 = sheet1.createRow(1);
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String location=userDetails.getCompanyCode();
		
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		
		int index=0;
		
		//70
		
		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOTATION");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CUSTOMER");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PAYER");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("SECTOR");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VESSEL");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VOYAGE");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOTATION TYPE");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TERMS OF SHIPMENT");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID_FROM");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID_TILL");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-R20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-R40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-R45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue(" IMCO 5.1 / 5.2 M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue(" IMCO 5.1 / 5.2 M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue(" IMCO 5.1 / 5.2 M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue(" IMCO 5.1 / 5.2 D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue(" IMCO 5.1 / 5.2 D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue(" IMCO 5.1 / 5.2 D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-QTY1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-CHARGE1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-QTY2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-CHARGE2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-QTY3");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-CHARGE3");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWS-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWS-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWS-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWS-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWS-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWS-45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RRS-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RRS-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RRS-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RRS-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RRS-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RRS-45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRS-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRS-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRS-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRS-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRS-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRS-45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXI-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXI-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXI-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXI-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXI-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXI-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODO-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODO-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODO -M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODO -D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODO -D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODO -D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS -M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS -M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS -M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS -D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS -D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS -D45");
		


		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF -M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF -M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF -M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF -D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF -D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF -D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS-D45");
		
		
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI-D45");

		///////CGRS SURCHARGE////////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CGRS-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CGRS-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CGRS-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CGRS-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CGRS-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CGRS-D45");

		///////ECR SURCHARGE////////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECR-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECR-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECR-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECR-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECR-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECR-D45");

		///////TPA SURCHARGE////////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TPA-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TPA-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TPA-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TPA-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TPA-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TPA-D45");

		////MT CONTAINER MONITORING FEE	(or) MT-HANDLING/////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("MT-HANDLING D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("MT-HANDLING D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("MT-HANDLING D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("MT-HANDLING M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("MT-HANDLING M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("MT-HANDLING M45");

		////PHC AT UMMQASR (or) UMQ PHC/////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC AT UMMQASR D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC AT UMMQASR D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC AT UMMQASR D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC AT UMMQASR M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC AT UMMQASR M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC AT UMMQASR M45");

		////IPA ADDITIONAL STEVEDORING CHARGES (or) IPAASC/////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IPAASC D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IPAASC D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IPAASC D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IPAASC M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IPAASC M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IPAASC M45");
		
		//// TANK SURCHARGES/////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TANK D20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TANK D40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TANK D45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TANK M20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TANK M40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TANK M45");
		
		//ETS charges
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-D20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-D40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-M20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-M40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-M45");
		
		//fuel
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU SURCHARGE-D20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU SURCHARGE-D40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU SURCHARGE-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU SURCHARGE-M20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU SURCHARGE-M40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU SURCHARGE-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("REMARKS");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC PAYER");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EMAIL");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("SUBSLOT");
		
		
	}
	
	private void setHeading(Workbook wb, CellStyle cellStyle) {

		org.apache.poi.ss.usermodel.Font font = wb.createFont();
		
		font.setFontName("Arial");
		font.setBoldweight(org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(CellStyle.ALIGN_LEFT);
		
		cellStyle.setBorderBottom((short) 1);
		cellStyle.setBorderTop((short) 1);
		cellStyle.setBorderRight((short) 1);
		cellStyle.setBorderLeft((short) 1);
		cellStyle.setFont(font);
		cellStyle.setFont(font);

		cellStyle.setFont(font);

		cellStyle.setFont(font);
		cellStyle.setWrapText(false);

	}

	@Override
	public boolean sendMail(QuotationBean lQuotationBean, String status, HttpServletRequest request) {
		boolean result = false;
		int index = 0;
		try {

			Email email = new Email();
			if (status.equals("O")) {
				customerRequest(lQuotationBean, email, request);
				MailUtility.sendMail(email, "");
			} else if (status.equals("W")) {
				updatedRequest(lQuotationBean, email, request);
				MailUtility.sendMail(email, "");
				result = true;
			} else if (status.equals("R")) {
				customerResponse(lQuotationBean, email, request);
				result = true;
			} else if (status.equals("A")) {
				result = customerResponse(lQuotationBean, email, request);
				if (!result) {
					updatedRequest(lQuotationBean, email, request);
					MailUtility.sendMail(email, "");
				}
			} else if (status.equals("D")) {
				customerDubai(lQuotationBean, email, request);
				result = true;
			}

		} catch (Exception e) {
			e.printStackTrace();

		}
		return result;
	}

	public Email customerRequest(QuotationBean lQuotationBean, Email email, HttpServletRequest request) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean result = false;
		int index = 0;
		try {
			String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/app/customerRateRequest/mailview?customerRate="
					+ lQuotationBean.getQuotationNo();

			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");
			sb.append("<div>Dear Pricing,</div><br><br>");

			sb.append("<div> Request created .</div><br><br>");

			sb.append("</body></html>");
			
			lQuotationBean.setCustEmailId(userDetails.getEmail());
			String[] toEmailId = lQuotationBean.getCustEmailId().split(",");
			email.setBodyHtml(sb.toString());

			email.setBodyText("Dear Pricing,\n Request created !" + url);
			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(toEmailId);
			email.setSubject("Customer rate request.");

		} catch (Exception e) {
			e.printStackTrace();
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
		}
		return email;
	}

	private String formatDecimal(Object value) {
	    if (value == null) {
	        return "";
	    }
	    try {
	        double d = Double.parseDouble(value.toString());
	        return String.format("%.2f", d); // always 2 decimals
	    } catch (Exception e) {
	        return value.toString();
	    }
	}
	public Email updatedRequest(QuotationBean lQuotationBean, Email email, HttpServletRequest request) {

		boolean result = false;
		int index = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			boolean isagent=userDetails.isAgent();
			if(isagent)
			{
				lQuotationBean.setCustEmailId(userDetails.getEmail());
				String[] toEmailId ={userDetails.getEmail()};

				for (int e = 0; e < toEmailId.length; e++) {
				System.out.println(toEmailId[e]);
				String subject = "";
				int size = 0;
				String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/app/customerRateRequest/mailview?customerRate="
						+ lQuotationBean.getQuotationNo();

				StringBuffer sb = new StringBuffer();
				sb.append("<html><body>");
				sb.append("<div>Dear Customer,</div><br><br>");

				sb.append("<div> Please check  Customer rate request. " + "</a></div><br><br>");
				sb.append("<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">");
				sb.append("<tr style='background: rgb(211, 190, 214)'>");

				sb.append("<th style=\"border: 1px solid black;\" colspan=2>CRR NUMBER</th>");
				sb.append("<th style=\"border: 1px solid black;\">ISSUE DATE</th>");
				sb.append("<th style=\"border: 1px solid black;\" colspan=2>CUSTOMER</th>");
				sb.append("<th style=\"border: 1px solid black;\">CURRENCY</th>");
				sb.append("<th style=\"border: 1px solid black;\" colspan=2>QUOTATION TYPE</th>");
				sb.append("<th style=\"border: 1px solid black;\" colspan=2>VESSEL</th>");
				sb.append("<th style=\"border: 1px solid black;\" colspan=2>VOYAGE</th>");
				sb.append("</tr>");

				String mlocode = "";
				String issuedate = "";
				String companycode = "";
				List<QuotationBean> list = getQuotationSummary(lQuotationBean.getQuotationNo());
				for (QuotationBean bean : list) {
					mlocode = bean.getMlo();
					sb.append("<tr >");
					sb.append("<td style=\"border: 1px solid black; text-align: center;\" colspan=2><a href=" + url + ">" + checkData(bean.getQuotationNo()) + "</a></td>");
					sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getDataOfIssue()) + "</td>");
					sb.append("<td style=\"border: 1px solid black; text-align: center;\" colspan=2>" + checkData(bean.getMloName()) + "<br>" + checkData(bean.getAddress()) + "</td>");
					sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getCurrencyCode()) + "</td>");
					sb.append("<td style=\"border: 1px solid black; text-align: center;\" colspan=2>" + checkData(bean.getQuotationType().toUpperCase()) + "</td>");
					sb.append("<td style=\"border: 1px solid black; text-align: center;\" colspan=2>" + checkData(bean.getVessel()) + "</td>");
					sb.append("<td style=\"border: 1px solid black; text-align: center;\" colspan=2>" + checkData(bean.getVoyage()) + "</td>");
					sb.append("</tr>");

					for (int i = 0; i < bean.getCharges().size(); i++) {

						QuotationBean chargedetails = (QuotationBean) bean.getCharges().get(i);
						for (int c = 0; c < chargedetails.getChargesDetails().size(); c++) {
							if (c > 0) {
								sb.append("<tr>");
								sb.append("<td colspan=9 style=\"padding-top: 30px;padding-bottom: 10px;\"></td>");
								sb.append("</tr>");
							}
							QuotationBean details = (QuotationBean) chargedetails.getChargesDetails().get(c);

							sb.append("<tr style='border-top: 4px solid black; background: rgb(184, 200, 214)'>");
							sb.append("<th style=\"border: 1px solid black;\">SHIPMENT TERMS</th>");
							sb.append("<th style=\"border: 1px solid black;\">SECTOR</th>");
							sb.append("<th style=\"border: 1px solid black;\">POL</th>");
							sb.append("<th style=\"border: 1px solid black;\">POD</th>");
							sb.append("<th style=\"border: 1px solid black;\">PAYER</th>");
							sb.append("<th style=\"border: 1px solid black; width:100px;\">VALID FROM</th>");
							sb.append("<th style=\"border: 1px solid black;\">VALID TILL</th>");
							sb.append("<th style=\"border: 1px solid black;\">REMARKS</th>");
							if (checkData(toEmailId[e]).toLowerCase().contains("simatech.com")) {
								sb.append("<th style=\"border: 1px solid black;\">ACTION</th>");
							} else {
								sb.append("<th style=\"border: 1px solid black;\"></th>");
							}
							sb.append("</tr>");

							if (!checkData(details.getSectorCode()).isEmpty()) {
								companycode = getServiceCompanyCode(details.getSectorCode());
							} else {
								companycode = "C0001";
							}
							System.out.println("companycode" + companycode);

							if (companycode.equals("C0001")) {
								subject = "Customer :" + checkData(bean.getMloName()) + " Issue Date :" + checkData(bean.getDataOfIssue()) + " Service :"
										+ checkData(details.getSectorName());
							} else {
								subject = " Issue Date :" + checkData(bean.getDataOfIssue()) + " POL :" + checkData(details.getPol()) + " POD :" + checkData(details.getPod());
							}

							issuedate = " Issue Date :" + checkData(bean.getDataOfIssue());
							size = chargedetails.getChargesDetails().size();

							String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
									+ "/app/customerRateRequest/acceptorreject?customerRate=" + lQuotationBean.getQuotationNo() + "&customerStatus=A&portpairid="
									+ details.getQpp_id();
							String url2 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
									+ "/app/customerRateRequest/acceptorreject?customerRate=" + lQuotationBean.getQuotationNo() + "&customerStatus=R&portpairid="
									+ details.getQpp_id();

							sb.append("<tr>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + checkData(details.getTermsofshipment()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + checkData(details.getSectorName()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + checkData(details.getPol()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + checkData(details.getPod()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + checkData(details.getPayerName()) + "" + checkData(details.getAddress()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + checkData(details.getValidFrom()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + checkData(details.getValidTill()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + checkData(details.getRemarks()) + "</td>");
							if (checkData(toEmailId[e]).toLowerCase().contains("simatech.com")) {
								if (checkData(details.getReqStatus()).equals("WAITING")) {
									sb.append("<td style=\"border: 1px solid black;\">");
									sb.append("<a href="
											+ url1
											+ "> <button style=\"background-color: #4CAF50;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
											+ "  display: inline-block;    font-size: 12px;    margin: 9px 32px;    cursor: pointer;\" type=\"button\" >Accept </button></a>");
									sb.append("<a href="
											+ url2
											+ "><button style=\"background-color: #AF4C6C;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
											+ "  display: inline-block;    font-size: 12px;    margin: 9px 32px;    cursor: pointer;\" type=\"button\" > Reject </button></a>");
									sb.append("</td>");
								} else {
									sb.append("<td style=\"border: 1px solid black;\">");
									sb.append(details.getReqStatus());
									sb.append("</td>");
								}
							} else {
								sb.append("<td style=\"border: 1px solid black;\">");
								sb.append("</td>");
							}

							sb.append("</tr>");

							sb.append("<tr  style='background: rgb(230, 206, 221)'>");

							sb.append("<th style=\"border: 1px solid black;\" colspan=3>TYPE OF CHARGES	</th>");
							sb.append("<th style=\"border: 1px solid black;\">M20</th>");
							sb.append("<th style=\"border: 1px solid black;\">M40</th>");
							sb.append("<th style=\"border: 1px solid black;\">M45</th>");
							sb.append("<th style=\"border: 1px solid black; width:120px;\">D20</th>");
							sb.append("<th style=\"border: 1px solid black; width:120px;\">D40</th>");
							sb.append("<th style=\"border: 1px solid black; width:120px;\">D45</th>");
							sb.append("</tr>");

							System.out.println(details.getHandson());

							for (int h = 0; h < details.getHandson().size(); h++) {

								HashMap map = (HashMap) details.getHandson().get(h);
								sb.append("<tr>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"center\" colspan=3>" + map.get("Type") + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("M20")) + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("M40")) + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("M45")) + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("D20")) + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("D40")) + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("D45")) + "</td>");

							}

						}

					}

				}
				String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/app/customerRateRequest/acceptorreject?customerRate="
						+ lQuotationBean.getQuotationNo() + "&customerStatus=A&portpairid=0";
				String url2 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/app/customerRateRequest/acceptorreject?customerRate="
						+ lQuotationBean.getQuotationNo() + "&customerStatus=R&portpairid=0";

				sb.append("</table><br><br><br><br>");
				if (checkData(toEmailId[e]).toLowerCase().contains("simatech.com")) {
					sb.append("<div ><center>");
					sb.append("<a href="
							+ url1
							+ "> <button style=\"background-color: #4CAF50;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
							+ "  display: inline-block;    font-size: 16px;    margin: 4px 2px;    cursor: pointer;\" type=\"button\" >Accept </button></a>");
					sb.append("<a href="
							+ url2
							+ "><button style=\"background-color: #4CAF81;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
							+ "  display: inline-block;    font-size: 16px;    margin: 4px 2px;    cursor: pointer;\" type=\"button\" > Reject </button></a>");

					sb.append("</center></div>");
				}
				sb.append("</body></html>");

				String location = userDetails.getCompanyCode();
				if (size == 1) {
					location = companycode;
				}
				String customeremail = userDetails.getEmail();
				System.out.println(customeremail);
				if (location.equals("C0001")) {
 				} else {
 				}

				email.setBodyHtml(sb.toString());
				if (checkData(customeremail).isEmpty()) {
					customeremail = "support@paragondynamics.in";
				}
				String[] se = new String[2];
				se[0] = toEmailId[e];
				//se[1] = "appsupport@marsaocean.com";
//				se[2] = "appsupport@marsaocean.com";
				
				String from = customeremail;
				email.setFromEmailAddress(from);
				email.setToEmailAddress(se);
				if (size == 1) {
					email.setSubject("Customer Rate Req ." + subject);
				} else {
					email.setSubject("Rate RequestBy :" + userDetails.getUsername() + ".");
					if (location.equals("C0001")) {
						email.setSubject("Customer Rate Req ." + issuedate + ".");
					}
				}
				/*
				 * if(location.equals("C0001")){
				 * email.setSubject("Customer Rate Req ."+issuedate+".");
				 * if(size==1){ email.setSubject("Customer Rate Req ."
				 * +subject); } }else{
				 * email.setSubject("Rate RequestBy :"+userDetails
				 * .getUsername()+"."); if(size==1){
				 * email.setSubject("Rate Request By :"
				 * +userDetails.getUsername()+"." +subject); } }
				 */

				objCustomerRateReqDAO.insertMailLog(email.getSubject(), email.getFromEmailAddress(), lQuotationBean.getCustEmailId());

			}
			}
			else
			{
				lQuotationBean.setCustEmailId(userDetails.getEmail());
				String[] toEmailId = lQuotationBean.getCustEmailId().split(",");

				for (int e = 0; e < toEmailId.length; e++) {
					System.out.println(toEmailId[e]);
					String subject = "";
					int size = 0;
					String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/app/customerRateRequest/mailview?customerRate="
							+ lQuotationBean.getQuotationNo();

					StringBuffer sb = new StringBuffer();
					sb.append("<html><body>");
					sb.append("<div>Dear Customer,</div><br><br>");

					sb.append("<div> Please check  Customer rate request. " + "</a></div><br><br>");
					sb.append("<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">");
					sb.append("<tr style='background: rgb(211, 190, 214)'>");

					sb.append("<th style=\"border: 1px solid black;\" colspan=2>CRR NUMBER</th>");
					sb.append("<th style=\"border: 1px solid black;\">ISSUE DATE</th>");
					sb.append("<th style=\"border: 1px solid black;\" colspan=2>CUSTOMER</th>");
					sb.append("<th style=\"border: 1px solid black;\">CURRENCY</th>");
					sb.append("<th style=\"border: 1px solid black;\">QUOTATION TYPE</th>");
					sb.append("<th style=\"border: 1px solid black;\">VESSEL</th>");
					sb.append("<th style=\"border: 1px solid black;\">VOYAGE</th>");
					sb.append("</tr>");

					String mlocode = "";
					String issuedate = "";
					String companycode = "";
					List<QuotationBean> list = getQuotationSummary(lQuotationBean.getQuotationNo());
					for (QuotationBean bean : list) {
						mlocode = bean.getMlo();
						sb.append("<tr >");
						sb.append("<td style=\"border: 1px solid black; text-align: center;\" colspan=2><a href=" + url + ">" + checkData(bean.getQuotationNo()) + "</a></td>");
						sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getDataOfIssue()) + "</td>");
						sb.append("<td style=\"border: 1px solid black; text-align: center;\" colspan=2>" + checkData(bean.getMloName()) + "<br>" + checkData(bean.getAddress()) + "</td>");
						sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getCurrencyCode()) + "</td>");
						sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getQuotationType().toUpperCase()) + "</td>");
						sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getVessel()) + "</td>");
						sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getVoyage()) + "</td>");
						sb.append("</tr>");

						for (int i = 0; i < bean.getCharges().size(); i++) {

							QuotationBean chargedetails = (QuotationBean) bean.getCharges().get(i);
							for (int c = 0; c < chargedetails.getChargesDetails().size(); c++) {
								if (c > 0) {
									sb.append("<tr>");
									sb.append("<td colspan=9 style=\"padding-top: 30px;padding-bottom: 10px;\"></td>");
									sb.append("</tr>");
								}
								QuotationBean details = (QuotationBean) chargedetails.getChargesDetails().get(c);

								sb.append("<tr style='border-top: 4px solid black; background: rgb(184, 200, 214)'>");
								sb.append("<th style=\"border: 1px solid black;\">SHIPMENT TERMS</th>");
								sb.append("<th style=\"border: 1px solid black;\">SECTOR</th>");
								sb.append("<th style=\"border: 1px solid black; width:50px;\">POL</th>");
								sb.append("<th style=\"border: 1px solid black; width:50px;\">POD</th>");
								sb.append("<th style=\"border: 1px solid black;\">PAYER</th>");
								sb.append("<th style=\"border: 1px solid black; width:100px;\">VALID FROM</th>");
								sb.append("<th style=\"border: 1px solid black;\">VALID TILL</th>");
								sb.append("<th style=\"border: 1px solid black;\">REMARKS</th>");
								if (checkData(toEmailId[e]).toLowerCase().contains("simatech.com")) {
									sb.append("<th style=\"border: 1px solid black;\">ACTION</th>");
								} else {
									sb.append("<th style=\"border: 1px solid black;\"></th>");
								}
								sb.append("</tr>");

								if (!checkData(details.getSectorCode()).isEmpty()) {
									companycode = getServiceCompanyCode(details.getSectorCode());
								} else {
									companycode = "C0001";
								}
								System.out.println("companycode" + companycode);

								if (companycode.equals("C0001")) {
									subject = "Customer :" + checkData(bean.getMloName()) + " Issue Date :" + checkData(bean.getDataOfIssue()) + " Service :"
											+ checkData(details.getSectorName());
								} else {
									subject = " Issue Date :" + checkData(bean.getDataOfIssue()) + " POL :" + checkData(details.getPol()) + " POD :" + checkData(details.getPod());
								}

								issuedate = " Issue Date :" + checkData(bean.getDataOfIssue());
								size = chargedetails.getChargesDetails().size();

								String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
										+ "/app/customerRateRequest/acceptorreject?customerRate=" + lQuotationBean.getQuotationNo() + "&customerStatus=A&portpairid="
										+ details.getQpp_id();
								String url2 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
										+ "/app/customerRateRequest/acceptorreject?customerRate=" + lQuotationBean.getQuotationNo() + "&customerStatus=R&portpairid="
										+ details.getQpp_id();

								sb.append("<tr>");
								sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getTermsofshipment()) + "</td>");
								sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getSectorName()) + "</td>");
								sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getPol()) + "</td>");
								sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getPod()) + "</td>");
								sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getPayerName()) + "" + checkData(details.getAddress()) + "</td>");
								sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getValidFrom()) + "</td>");
								sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getValidTill()) + "</td>");
								sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getRemarks()) + "</td>");
								if (checkData(toEmailId[e]).toLowerCase().contains("simatech.com")) {
									if (checkData(details.getReqStatus()).equals("WAITING")) {
										sb.append("<td style=\"border: 1px solid black;\">");
										sb.append("<a href="
												+ url1
												+ "> <button style=\"background-color: #4CAF50;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
												+ "  display: inline-block;    font-size: 12px;    margin: 9px 32px;    cursor: pointer;\" type=\"button\" >Accept </button></a>");
										sb.append("<a href="
												+ url2
												+ "><button style=\"background-color: #AF4C6C;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
												+ "  display: inline-block;    font-size: 12px;    margin: 9px 32px;    cursor: pointer;\" type=\"button\" > Reject </button></a>");
										sb.append("</td>");
									} else {
										sb.append("<td style=\"border: 1px solid black;\">");
										sb.append(details.getReqStatus());
										sb.append("</td>");
									}
								} else {
									sb.append("<td style=\"border: 1px solid black;\">");
									sb.append("</td>");
								}

								sb.append("</tr>");

								sb.append("<tr  style='background: rgb(230, 206, 221)'>");

								sb.append("<th style=\"border: 1px solid black;\" colspan=3>TYPE OF CHARGES	</th>");
								sb.append("<th style=\"border: 1px solid black; \">M20</th>");
								sb.append("<th style=\"border: 1px solid black; \">M40</th>");
								sb.append("<th style=\"border: 1px solid black; \">M45</th>");
								sb.append("<th style=\"border: 1px solid black; width:120px;\">D20</th>");
								sb.append("<th style=\"border: 1px solid black; width:120px;\">D40</th>");
								sb.append("<th style=\"border: 1px solid black; width:120px;\">D45</th>");
								sb.append("</tr>");

								System.out.println(details.getHandson());

								for (int h = 0; h < details.getHandson().size(); h++) {

									HashMap map = (HashMap) details.getHandson().get(h);
									sb.append("<tr>");
									sb.append("<td style=\"border: 1px solid black; text-align: center;\" colspan=3>" + map.get("Type") + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("M20")) + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("M40")) + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("M45")) + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("D20")) + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("D40")) + "</td>");
									sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("D45")) + "</td>");

								}

							}

						}

					}
					String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/app/customerRateRequest/acceptorreject?customerRate="
							+ lQuotationBean.getQuotationNo() + "&customerStatus=A&portpairid=0";
					String url2 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/app/customerRateRequest/acceptorreject?customerRate="
							+ lQuotationBean.getQuotationNo() + "&customerStatus=R&portpairid=0";

					sb.append("</table><br><br><br><br>");
					if (checkData(toEmailId[e]).toLowerCase().contains("simatech.com")) {
						sb.append("<div ><center>");
						sb.append("<a href="
								+ url1
								+ "> <button style=\"background-color: #4CAF50;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
								+ "  display: inline-block;    font-size: 16px;    margin: 4px 2px;    cursor: pointer;\" type=\"button\" >Accept </button></a>");
						sb.append("<a href="
								+ url2
								+ "><button style=\"background-color: #4CAF81;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
								+ "  display: inline-block;    font-size: 16px;    margin: 4px 2px;    cursor: pointer;\" type=\"button\" > Reject </button></a>");

						sb.append("</center></div>");
					}
					sb.append("</body></html>");

					String location = userDetails.getCompanyCode();
					if (size == 1) {
						location = companycode;
					}
					String customeremail = userDetails.getEmail();
					System.out.println(customeremail);
					if (location.equals("C0001")) {
	 				} else {
	 				}

					email.setBodyHtml(sb.toString());
					if (checkData(customeremail).isEmpty()) {
						customeremail = "support@paragondynamics.in";
					}
					String[] se = new String[2];
					se[0] = toEmailId[e];
//					se[1] = "appsupport@marsaocean.com";
//					se[2] = "appsupport@marsaocean.com";
					
					String from = customeremail;
					email.setFromEmailAddress(from);
					email.setToEmailAddress(se);
					if (size == 1) {
						email.setSubject("Customer Rate Req ." + subject);
					} else {
						email.setSubject("Rate RequestBy :" + userDetails.getUsername() + ".");
						if (location.equals("C0001")) {
							email.setSubject("Customer Rate Req ." + issuedate + ".");
						}
					}
					/*
					 * if(location.equals("C0001")){
					 * email.setSubject("Customer Rate Req ."+issuedate+".");
					 * if(size==1){ email.setSubject("Customer Rate Req ."
					 * +subject); } }else{
					 * email.setSubject("Rate RequestBy :"+userDetails
					 * .getUsername()+"."); if(size==1){
					 * email.setSubject("Rate Request By :"
					 * +userDetails.getUsername()+"." +subject); } }
					 */

					objCustomerRateReqDAO.insertMailLog(email.getSubject(), email.getFromEmailAddress(), lQuotationBean.getCustEmailId());

				}
			}
			String[] toEmailId = lQuotationBean.getCustEmailId().split(",");
			
		} catch (Exception e) {
			e.printStackTrace();
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
		}
		return email;
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	public boolean customerDubai(QuotationBean lQuotationBean, Email email, HttpServletRequest request) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		boolean result = false;
		int index = 0;
		int accept = 0;
		ArrayList charges = new ArrayList();
		try {
			QuotationBean approvedbean = new QuotationBean();
			String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/app/customerRateRequest/mailview?customerRate="
					+ lQuotationBean.getQuotationNo();

			String custResponse = lQuotationBean.getReqStatus().equals("A") ? "ACCEPTED" : "REJECTED";
			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");
			sb.append("<div>Dear All,</div><br><br>");

			sb.append("<div style=\"width:100%\">The following rate request " + custResponse + " by " + userDetails.getUsername() +". </b></div><br><br>");

			sb.append("<div> Note : Please check Below Customer Rate Request Details .  	</a></div><br><br>");

			sb.append("<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">");
			sb.append("<tr style='background: rgb(211, 190, 214)'>");

			sb.append("<th style=\"border: 1px solid black;\" colspan=2>Quotation No</th>");
			sb.append("<th style=\"border: 1px solid black;\">Issue Date</th>");
			sb.append("<th style=\"border: 1px solid black;\">Customer</th>");
			sb.append("<th style=\"border: 1px solid black;\">Currency</th>");
			sb.append("<th style=\"border: 1px solid black;\">Quotation Type</th>");
			sb.append("<th style=\"border: 1px solid black;\">Vessel</th>");
			sb.append("<th style=\"border: 1px solid black;\">Voyage</th>");
			sb.append("</tr>");

			String mlocode = "";
			String customeremails = "";
			List<QuotationBean> list = getQuotationSummary(lQuotationBean.getQuotationNo());

			for (QuotationBean bean : list) {
				approvedbean = bean;
				approvedbean.setOldQuotationNo(lQuotationBean.getQuotationNo());
				bean.setCustEmailId(userDetails.getEmail());
				customeremails = bean.getCustEmailId();
				mlocode = bean.getMlo();
				sb.append("<tr >");
				sb.append("<td style=\"border: 1px solid black;\" colspan=2><a href=" + url + ">" + checkData(bean.getQuotationNo()) + "</a></td>");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getDataOfIssue()) + "</td>");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getMloName()) + "<br>" + checkData(bean.getAddress()) + "</td>");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getCurrencyCode()) + "</td>");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getQuotationType().toUpperCase()) + "</td>");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getVessel()) + "</td>");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getVoyage()) + "</td>");
				sb.append("</tr>");

				for (int i = 0; i < bean.getCharges().size(); i++) {

					QuotationBean chargedetails = (QuotationBean) bean.getCharges().get(i);
					for (int c = 0; c < chargedetails.getChargesDetails().size(); c++) {
						if (c > 0) {
							sb.append("<tr>");
							sb.append("<td colspan=8 style=\"padding-top: 30px;padding-bottom: 10px;\"></td>");
							sb.append("</tr>");
						}
						QuotationBean details = (QuotationBean) chargedetails.getChargesDetails().get(c);
						if (checkData(details.getReqStatus()).equalsIgnoreCase(custResponse)) {

							if (checkData(details.getCreateNewQuot()).isEmpty()) {
								ObjectMapper m = new ObjectMapper();
								Map<String, Object> props = m.convertValue(details, Map.class);
								charges.add(props);
								accept++;
							}

							sb.append("<tr style='border-top: 4px solid black; background: rgb(184, 200, 214)'>");
							sb.append("<th style=\"border: 1px solid black;\">SHIPMENT TERMS</th>");
							sb.append("<th style=\"border: 1px solid black;\">SECTOR</th>");
							sb.append("<th style=\"border: 1px solid black;\">FROM PORT</th>");
							sb.append("<th style=\"border: 1px solid black;\">TO PORT</th>");
							sb.append("<th style=\"border: 1px solid black;\">PAYER</th>");
							sb.append("<th style=\"border: 1px solid black;\">VALID FROM</th>");
							sb.append("<th style=\"border: 1px solid black;\">VALID TILL</th>");
							sb.append("<th style=\"border: 1px solid black;\">REMARKS</th>");
							sb.append("</tr>");

							sb.append("<tr>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getTermsofshipment()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getSectorName()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getPol()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getPod()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getPayerName()) + "" + checkData(details.getAddress()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getValidFrom()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getValidTill()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getRemarks()) + "</td>");
							sb.append("</tr>");

							sb.append("<tr  style='background: rgb(230, 206, 221)'>");

							sb.append("<th style=\"border: 1px solid black;\" colspan=2>TYPE OF CHARGES	</th>");
							sb.append("<th style=\"border: 1px solid black;\">M20</th>");
							sb.append("<th style=\"border: 1px solid black;\">M40</th>");
							sb.append("<th style=\"border: 1px solid black;\">M45</th>");
							sb.append("<th style=\"border: 1px solid black;\">D20</th>");
							sb.append("<th style=\"border: 1px solid black;\">D40</th>");
							sb.append("<th style=\"border: 1px solid black;\">D45</th>");
							sb.append("</tr>");

							System.out.println(details.getHandson());

							for (int h = 0; h < details.getHandson().size(); h++) {

								HashMap map = (HashMap) details.getHandson().get(h);
								sb.append("<tr>");
								sb.append("<td style=\"border: 1px solid black;\" colspan=2>" + map.get("Type") + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("M20") + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("M40") + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("M45") + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("D20") + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("D40") + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("D45") + "</td>");
								sb.append("</tr>");

							}

						}
					}

				}

			}
			sb.append("</table>");

			sb.append("</body></html>");

			String emails = "";

			//UserDetail userDetails = new UserDetail();
			String customer = "";
			try {
				userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			} catch (Exception userex) {
				customer = (String) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			}
			String companyCode = getCustomerRateCompCode(lQuotationBean.getQuotationNo());
			if (checkData(companyCode).equals("C0001")) {
				//emails = "appsupport@marsaocean.com";
				emails = "support@paragondynamics.in";
			} else {

			}
			//removed pricing group ID based on Sujatha request
			//emails = "appsupport@marsaocean.com";
			emails = "support@paragondynamics.in";

		 
			if (!emails.isEmpty() && !checkData(customeremails).isEmpty()) {
				emails = emails + "," + customeremails;
			} else {
				emails = customeremails;
			}
			if (emails.contains(",")) {
				String[] toEmailId = emails.split(",");
				email.setToEmailAddress(toEmailId);
			} else {
				String[] toEmailId = new String[1];
				toEmailId[0] = emails;
				email.setToEmailAddress(toEmailId);
			}
			
			Set<String> emailSet = new HashSet<>();

			String[] existingEmails = email.getToEmailAddress();
			if (existingEmails != null) {
			    emailSet.addAll(Arrays.asList(existingEmails));
			}

			emailSet.add("rashmi@marsaocean.com");
			emailSet.add("rensha@marsaocean.com");
			emailSet.add("makhdoom@marsaocean.com");
			emailSet.add("linton@marsaocean.com");
			emailSet.add("reshmi@marsaocean.com");
			emailSet.add("serina@marsaexpress.com");
			emailSet.add(lQuotationBean.getCustEmailId());

			email.setToEmailAddress(emailSet.toArray(new String[0]));


			email.setBodyHtml(sb.toString());
			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);

			// email.setBccEmailAddress(bccEmail);
			email.setSubject("Rate Filing Status.");
			objCustomerRateReqDAO.insertMailLog(email.getSubject(), email.getFromEmailAddress(), emails);

			if (accept > 0) {
				if (!"".equals(from) && !"".equals(customeremails)) {

					int j = 0;

					MailUtility.sendMail(email, "");
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	public boolean customerResponse(QuotationBean lQuotationBean, Email email, HttpServletRequest request) {

		boolean result = false;
		int index = 0;
		int accept = 0;
		ArrayList charges = new ArrayList();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			boolean isagent=userDetails.isAgent();
			QuotationBean approvedbean = new QuotationBean();
			String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/app/customerRateRequest/mailview?customerRate="
					+ lQuotationBean.getQuotationNo();

			String custResponse = lQuotationBean.getReqStatus().equals("A") ? "ACCEPTED" : "REJECTED";
			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");
			sb.append("<div>Dear All,</div><br><br>");

			sb.append("<div style=\"width:100%\">The following rate request " + custResponse + " by " + userDetails.getUsername() +". </b></div><br><br>");

			sb.append("<div> Note : Please check Below Customer Rate Request Details .  	</a></div><br><br>");

			sb.append("<table style='border-collapse: collapse; border: 1px solid black;   width: 100%;' border=\"1\">");
			sb.append("<tr style='background: rgb(211, 190, 214)'>");

			sb.append("<th style=\"border: 1px solid black;\">CRR NUMBER</th>");
			sb.append("<th style=\"border: 1px solid black;\" colspan=2>CUSTOMER</th>");
			sb.append("<th style=\"border: 1px solid black;\">ISSUE DATE</th>");
			sb.append("<th style=\"border: 1px solid black;\">CURRENCY</th>");
			sb.append("<th style=\"border: 1px solid black;\">QUOTATION TYPE</th>");
			sb.append("<th style=\"border: 1px solid black;\">VESSEL</th>");
			sb.append("<th style=\"border: 1px solid black;\">VOYAGE</th>");
			sb.append("</tr>");

			String mlocode = "";
			String customeremails = "";
			List<QuotationBean> list = getQuotationSummary(lQuotationBean.getQuotationNo());

			for (QuotationBean bean : list) {
				approvedbean = bean;
				approvedbean.setOldQuotationNo(lQuotationBean.getQuotationNo());
				bean.setCustEmailId(userDetails.getEmail());
				customeremails = bean.getCustEmailId();
				mlocode = bean.getMlo();
				sb.append("<tr >");
				sb.append("<td style=\"border: 1px solid black; text-align: center;\"><a href=" + url + ">" + checkData(bean.getQuotationNo()) + "</a></td>");
				sb.append("<td style=\"border: 1px solid black; text-align: center;\" colspan=2>" + checkData(bean.getMloName()) + "<br>" + checkData(bean.getAddress()) + "</td>");
				sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getDataOfIssue()) + "</td>");
				sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getCurrencyCode()) + "</td>");
				sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getQuotationType().toUpperCase()) + "</td>");
				sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getVessel()) + "</td>");
				sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(bean.getVoyage()) + "</td>");
				sb.append("</tr>");

				for (int i = 0; i < bean.getCharges().size(); i++) {

					QuotationBean chargedetails = (QuotationBean) bean.getCharges().get(i);
					for (int c = 0; c < chargedetails.getChargesDetails().size(); c++) {
						if (c > 0) {
							sb.append("<tr>");
							sb.append("<td colspan=8 style=\"padding-top: 30px;padding-bottom: 10px;\"></td>");
							sb.append("</tr>");
						}
						QuotationBean details = (QuotationBean) chargedetails.getChargesDetails().get(c);
						if (checkData(details.getReqStatus()).equalsIgnoreCase(custResponse)) {

							if (checkData(details.getCreateNewQuot()).isEmpty()) {
								ObjectMapper m = new ObjectMapper();
								Map<String, Object> props = m.convertValue(details, Map.class);
								charges.add(props);
								accept++;
							}

							sb.append("<tr style='border-top: 4px solid black; background: rgb(184, 200, 214)'>");
							sb.append("<th style=\"border: 1px solid black;\">SHIPMENT TERMS</th>");
							sb.append("<th style=\"border: 1px solid black;\">SECTOR</th>");
							sb.append("<th style=\"border: 1px solid black;\">POL</th>");
							sb.append("<th style=\"border: 1px solid black;\">POD</th>");
							sb.append("<th style=\"border: 1px solid black;\">PAYER</th>");
							sb.append("<th style=\"border: 1px solid black;\">VALID FROM</th>");
							sb.append("<th style=\"border: 1px solid black;\">VALID TILL</th>");
							sb.append("<th style=\"border: 1px solid black;\">REMARKS</th>");
							sb.append("</tr>");

							sb.append("<tr>");
							sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getTermsofshipment()) + "</td>");
							sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getSectorName()) + "</td>");
							sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getPol()) + "</td>");
							sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getPod()) + "</td>");
							sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getPayerName()) + "" + checkData(details.getAddress()) + "</td>");
							sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getValidFrom()) + "</td>");
							sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getValidTill()) + "</td>");
							sb.append("<td style=\"border: 1px solid black; text-align: center;\">" + checkData(details.getRemarks()) + "</td>");
							sb.append("</tr>");

							sb.append("<tr  style='background: rgb(230, 206, 221)'>");

							sb.append("<th style=\"border: 1px solid black;\" colspan=2>TYPE OF CHARGES	</th>");
							sb.append("<th style=\"border: 1px solid black;\">M20</th>");
							sb.append("<th style=\"border: 1px solid black;\">M40</th>");
							sb.append("<th style=\"border: 1px solid black;\">M45</th>");
							sb.append("<th style=\"border: 1px solid black;\">D20</th>");
							sb.append("<th style=\"border: 1px solid black;\">D40</th>");
							sb.append("<th style=\"border: 1px solid black;\">D45</th>");
							sb.append("</tr>");

							System.out.println(details.getHandson());

							for (int h = 0; h < details.getHandson().size(); h++) {

								HashMap map = (HashMap) details.getHandson().get(h);
								sb.append("<tr>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"center\" colspan=2>" + map.get("Type") + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("M20")) + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("M40")) + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("M45")) + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("D20")) + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("D40")) + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"center\">" + formatDecimal(map.get("D45")) + "</td>");
								sb.append("</tr>");

							}

						}

					}

				}

			}
			sb.append("</table>");

			sb.append("</body></html>");

			String emails = "";
			String companyCode = userDetails.getCompanyCode();
			if (companyCode.equals("C0001")) {
				// emails="appsupport@marsaocean.com";
			} else {
 			}

		 
		   if(isagent)
		   {
				//removed pricing group ID based on Sujatha request
			   //emails ="appsupport@marsaocean.com";
			   emails ="support@paragondynamics.in";
		   }
		   else
		   {
				if (!emails.isEmpty() && !checkData(customeremails).isEmpty()) {
					emails = emails + "," + customeremails;
				} else {
					emails = customeremails;
				}
		   }
			if (emails.contains(",")) {
				String[] toEmailId = emails.split(",");
				email.setToEmailAddress(toEmailId);
			} else {
				String[] toEmailId = new String[1];
				toEmailId[0] = emails;
				email.setToEmailAddress(toEmailId);
			}
			
			Set<String> emailSet = new HashSet<>();

			String[] existingEmails = email.getToEmailAddress();
			if (existingEmails != null) {
			    emailSet.addAll(Arrays.asList(existingEmails));
			}

			emailSet.add("rashmi@marsaocean.com");
			emailSet.add("rensha@marsaocean.com");
			emailSet.add("makhdoom@marsaocean.com");
			emailSet.add("linton@marsaocean.com");
			emailSet.add("reshmi@marsaocean.com");
			emailSet.add("serina@marsaexpress.com");
			emailSet.add(lQuotationBean.getCustEmailId());

			email.setToEmailAddress(emailSet.toArray(new String[0]));

			email.setBodyHtml(sb.toString());
			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);

			// email.setBccEmailAddress(bccEmail);
			email.setSubject("Rate Filing Status.");
			

			if (accept > 0) {
				

					int j = 0;
					if (lQuotationBean.getReqStatus().equals("A")) {
						HashMap chargesDetails = new HashMap();
						chargesDetails.put("chargesDetails", charges);
						ArrayList charg = new ArrayList();
						charg.add(chargesDetails);
						approvedbean.setCharges(charg);
						approvedbean.setCustomerapprovedate(lQuotationBean.getCustomerapprovedate());
						List<QuotationBean> resultlist = saveQuotationHeader(approvedbean);
						String html= resultlist.get(0).getCompareRQ();
						System.out.println(html);
						if(html!=null && !html.isEmpty()){
							rateRequestMail(html);
						}
						/*
						 * QuotationBean qbean=new QuotationBean();
						 * qbean.setQuotationNo
						 * (resultlist.get(0).getQuotationNo());
						 * qbean.setOldQuotationNo
						 * (resultlist.get(0).getOldQuotationNo());
						 * objCustomerRateReqDAO.updateCustomerQy(qbean);
						 */
						result = true;
						lQuotationBean.setNewQuot(resultlist.get(0).getQuotationNo());

					}
					if (!"".equals(from) && !"".equals(customeremails)) {
					MailUtility.sendMail(email, "");
					objCustomerRateReqDAO.insertMailLog(email.getSubject(), email.getFromEmailAddress(), emails);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
		}
		return result;
	}

	@Override
	public void rateRequestMail(String Html) {

		Email email = new Email();
		boolean result = false;
		int index = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");

			sb.append(Html);

			sb.append("</table>");

			sb.append("</body></html>");
			String emails = "appsupport@marsaocean.com ";
			if(userDetails.getCompanyCode().equals("C0003")){
				  emails = "appsupport@marsaocean.com ";
			}
		
			String[] toEmailId = emails.split(",");
			email.setBodyHtml(sb.toString());
			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(toEmailId);
			email.setSubject("Rate Request by  :" + userDetails.getUserId() + "  Below the limit");
			MailUtility.sendMail(email, "");
			objCustomerRateReqDAO.insertMailLog(email.getSubject(), email.getFromEmailAddress(), emails);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	public void OFRateRequestMail(String Html) {

		Email email = new Email();
		boolean result = false;
		int index = 0;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			StringBuffer sb = new StringBuffer();
			sb.append("<html><body>");

			sb.append(Html);

			sb.append("</table>");

			sb.append("</body></html>");
			String emails = "appsupport@marsaocean.com";
			if(userDetails.getCompanyCode().equals("C0003")){
				  emails = "appsupport@marsaocean.com";
				  String useremail=userDetails.getEmail();
					if(!checkData(useremail).isEmpty()){
						emails=emails+","+useremail;
					}
			}
			
			String[] toEmailId = emails.split(",");
			email.setBodyHtml(sb.toString());
			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(toEmailId);
			email.setSubject("OF Rate Comparison");
			MailUtility.sendMail(email, "");			
			objCustomerRateReqDAO.insertMailLog(email.getSubject(), email.getFromEmailAddress(), emails);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	@Override
	public List getDropDownValue() {
		return objCustomerRateReqDAO.getDropDownValue();
	}

	@Override
	public List<QuotationBean> searchQuoation(QuotationBean quotationBean) {
		return objCustomerRateReqDAO.searchQuoation(quotationBean);

	}

	@Override
	public boolean updateCustomerQy(QuotationBean quotationBean) {
		return objCustomerRateReqDAO.updateCustomerQy(quotationBean);

	}

	@Override
	public CustomerRateReqBean checkRateControl(QuotationBean ibean) {
		return objCustomerRateReqDAO.checkRateControl(ibean);
	}

	@Override
	public List<QuotationBean> updateCustomereachportpairResponse(QuotationBean quotationBean) {
		return objCustomerRateReqDAO.updateCustomereachportpairResponse(quotationBean);
	}

	@Override
	public List getPerviousCustomerRateReq(QuotationBean bean) {
		return objCustomerRateReqDAO.getPerviousCustomerRateReq(bean);
	}

	@Override
	public List<CommonUtilityBean> getPort() {
		return objCustomerRateReqDAO.getPort();
	}

	@Override
	public List getServicePort(String service) {
		return objCustomerRateReqDAO.getServicePort(service);
	}

	@Override
	public List<String> getTradeTeamData() {
		return objCustomerRateReqDAO.getTradeTeamData();
	}

	@Override
	public List<QuotationBean> getQuotation(String quotation) {
		return objCustomerRateReqDAO.getQuotation(quotation);
	}

	@Override
	public List<String> getDubaiTeamData() {
		return objCustomerRateReqDAO.getDubaiTeamData();
	}

	@Override
	public List getSector() {
		return objCustomerRateReqDAO.getSector();
	}

	@Override
	public String getCustomerRateCompCode(String rateId) {
		return objCustomerRateReqDAO.getCustomerRateCompCode(rateId);
	}

	@Override
	public List<CommonUtilityBean> getQuotType() {
		return objCustomerRateReqDAO.getQuotType();
	}

	@Override
	public List<QuotationBean> selectQuoation(QuotationBean quotationBean) {
		return objCustomerRateReqDAO.selectQuoation(quotationBean);
	}

	@Override
	public String extendRate(QuotationBean bean) throws Exception {
		return objCustomerRateReqDAO.extendRate(bean);
	}

	@Override
	public String updateExtendCRR(QuotationResultBean lQuotationBean) {
		return objCustomerRateReqDAO.updateExtendCRR(lQuotationBean);
	}

	@Override
	public List<QuotationBean> getPhcPort(String customer) {
		return objCustomerRateReqDAO.getPhcPort(customer);
	}

	@Override
	public String bulkUploadFile(MultipartFile file, HttpServletRequest request) {

		String alertmsg = "";
		ArrayList detailList = new ArrayList();
		String alertMsg = null;
		String quantityAlert = null;
		String userId = "";
		StringBuffer sb = new StringBuffer();
		boolean check = true;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userId = userDetails.getUserId();

			String fileName = file.getOriginalFilename();

			org.apache.poi.ss.usermodel.Workbook wb_xssf; // Declare XSSF
															// workBook
			org.apache.poi.ss.usermodel.Workbook wb_hssf; // Declare HSSF
															// WorkBook
			Sheet sheet = null; // sheet can be used as common for XSSF and HSSF
								// WorkBook
			if (fileName.toUpperCase().endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.toUpperCase().endsWith("XLS")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}
			ArrayList headerList = new ArrayList();
		
			// reading values from xls file
			// iterate row wise
			for (int rowCount = 2; rowCount <= sheet.getLastRowNum(); rowCount++) {
				quantityAlert = "";
				QuotationBean quotHeader = new QuotationBean();
				Row row = sheet.getRow(rowCount);
				if (row == null) {

				} else {
					System.out.println("rowCount--"+rowCount);
					Cell mlo = row.getCell((short) 0);
					Cell pol = row.getCell((short) 5);

					if ((mlo == null || mlo.getCellType() == Cell.CELL_TYPE_BLANK) && (pol == null || pol.getCellType() == Cell.CELL_TYPE_BLANK)) {
					} else {

						if (pol == null) {
							quantityAlert = "POL name is empty. Excel file cannot be uploaded.</li>";
							check = false;

							sb.append("row : " + (rowCount + 1) + " POL name is empty. Excel file cannot be uploaded.");
							sb.append("\r\n");

						} else if (pol.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							quotHeader.setPol(pol.getStringCellValue().trim());

						} else if (pol.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = " POL CELL Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append("row -" + (rowCount + 1) + ": POL CELL Format Should be String.");
							sb.append("\r\n");

						}
						Cell service = row.getCell((short) 2);
						if (service == null) {

						} else if (service.getCellType() == 1) { // CELL TYPES
																	// IS A
																	// STRING
							quotHeader.setSector(service.getStringCellValue().trim());

						} else if (service.getCellType() == 0) { // CELL TYPE IS
																	// NUMERIC
							quantityAlert = " Sector CELL Format Should be String . " + "Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + ": Sector CELL Format Should be String.");
							sb.append("\r\n");
							check = false;
						}

						if (!checkData(quotHeader.getSector()).isEmpty()) {
							String seexisr = objQuotationDAO.getcheckServiceisexists(quotHeader.getSector());

							quotHeader.setSector(seexisr);
							if ("".equals(seexisr)) {
								quantityAlert = quotHeader.getSector() + " Sector is not available ." + " Excel file cannot be uploaded.";

								sb.append("row -" + (rowCount + 1) + " : " + checkData(quotHeader.getSector()) + " Sector is not available.");
								sb.append("\r\n");
								check = false;

							}
						}

						if (!checkData(quotHeader.getSector()).isEmpty()) {
							String seexisr = objQuotationDAO.getcheckportisexists(quotHeader.getSector(), quotHeader.getPol());
							if ("".equals(seexisr)) {
								quantityAlert = "<li> row " + (rowCount + 1) + " : " + quotHeader.getPol() + " POL is not available  under sector " + quotHeader.getSector()
										+ " Excel file cannot be uploaded.";
								check = false;

								sb.append("row -" + (rowCount + 1) + " : " + quotHeader.getPol() + "   add port in sector " + quotHeader.getSector());
								sb.append("\r\n");

							}
						}

						if (checkData(quotHeader.getSector()).isEmpty() && !userDetails.getCompanyCode().equals("C0001")) {
							quantityAlert = " Sector is empty . " + "Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + ": Sector is empty .");
							sb.append("\r\n");
							check = false;
						}
						String polda = objQuotationDAO.getcheckpolpodisexists(quotHeader.getPol());
						if ("".equals(polda)) {
							quantityAlert = "<li> row -" + (rowCount + 1) + " : " + " POL is not available " + "Excel file cannot be uploaded.";

							sb.append("row- " + (rowCount + 1) + " : " + quotHeader.getPol() + "  POL is not available  ");
							sb.append("\r\n");
							check = false;

						}

						
						if (polda != null && !polda.isEmpty() && !polda.equals("")) {
							if (userDetails.isAgent()) {
								boolean statusaccess = objQuotationDAO.checkportaccessexistsforagent(userId, quotHeader.getPol());
								if (!statusaccess) {
									quantityAlert = "<li> row -" + (rowCount + 1) + " : " + " POL port access is not available for your login." + "Excel file cannot be uploaded.";
									sb.append("row- " + (rowCount + 1) + " : " + quotHeader.getPol() + " POL port access is not available for your login. ");
									sb.append("\r\n");
									check = false;
								}
							}	
						}
						Cell pod = row.getCell((short) 6);
						if (pod == null) {
							quantityAlert = "<li> row -" + (rowCount + 1) + " : POD name is empty. Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + " :   POD name is empty  ");
							sb.append("\r\n");

							check = false;

						} else if (pod.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							
							quotHeader.setPod(pod.getStringCellValue().trim());

						} else if (pod.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = "<li> row " + (rowCount + 1) + " POD CELL Format Should be String . " + "Excel file cannot be uploaded.";

							sb.append("row - " + (rowCount + 1) + " : POD CELL Format Should be String ");
							sb.append("\r\n");

							check = false;
						}

						if (!checkData(quotHeader.getSector()).isEmpty()) {
							String seexisr = objQuotationDAO.getcheckportisexists(quotHeader.getSector(), quotHeader.getPod());
							if ("".equals(seexisr)) {
								quantityAlert = "<li> row " + (rowCount + 1) + " : " + quotHeader.getPod() + " add port in sector " + quotHeader.getSector()
										+ " Excel file cannot be uploaded.";
								check = false;

								sb.append("row -" + (rowCount + 1) + " : " + quotHeader.getPod() + " add port in sector " + quotHeader.getSector() + ".");
								sb.append("\r\n");

							}
						}

						String podval = objQuotationDAO.getcheckpolpodisexists(quotHeader.getPod());
						if ("".equals(podval)) {
							quantityAlert = "<li> row- " + (rowCount + 1) + " :  POD is not available " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " :  POD is not available " + "Excel file cannot be uploaded.");
							sb.append("\r\n");

						}

						if (mlo == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " : MLO name is empty. Excel file cannot be uploaded.";
							sb.append(" row -" + (rowCount + 1) + " : MLO name is empty. ");
							sb.append("\r\n");
							check = false;

						} else if (mlo.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							quotHeader.setMloCode(mlo.getStringCellValue().trim());

						} else if (mlo.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = " MLO CELL Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;
						}
						String mloname = quotHeader.getMloCode();
						String mloid = objQuotationDAO.getchecknewmloisexists(quotHeader.getMloCode());
						if ("".equals(mloid)) {
							quantityAlert = "<li> row " + (rowCount + 1) + " : " + quotHeader.getMloCode() + " MLO short name is not available " + "Excel file cannot be uploaded.";

							sb.append(" row -" + (rowCount + 1) + " : " + quotHeader.getMloCode() + "- MLO short name is not available. ");
							sb.append("\r\n");
							check = false;

						} else {
							quotHeader.setMloCode(mloid);

						}

						Cell quottype = row.getCell((short) 7);
						if (quottype == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " : Quotation Type is empty. Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : Quotation Type is empty.");
							sb.append("\r\n");

						} else if (quottype.getCellType() == 1) { // CELL TYPES
																	// IS A
																	// STRING
							quotHeader.setQuotationType(checkData(quottype.getStringCellValue()).toUpperCase().trim());

						} else if (quottype.getCellType() == 0) { // CELL TYPE
																	// IS
																	// NUMERIC
							quantityAlert = "<li> row " + (rowCount + 1) + " :  Quotation Type CELL Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : Quotation Type CELL Format Should be String .");
							sb.append("\r\n");
						}

						Cell termshipment = row.getCell((short) 8);
						if (termshipment == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " : TERM OF SHIPMENT is empty. Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : TERM OF SHIPMENT is empty. ");
							sb.append("\r\n");
						} else if (termshipment.getCellType() == 1) { // CELL
																		// TYPES
																		// IS A
																		// STRING
							quotHeader.setTermsofshipment(termshipment.getStringCellValue().trim());

						} else if (termshipment.getCellType() == 0) { // CELL
																		// TYPE
																		// IS
																		// NUMERIC
							quantityAlert = "<li> row- " + (rowCount + 1) + " : TERM OF SHIPMENT CELL Format Should be String . " + "Excel file cannot be uploaded.";

							sb.append(" row -" + (rowCount + 1) + " : TERM OF SHIPMENT CELL Format Should be String ");
							sb.append("\r\n");

							check = false;
						}
						if (!checkData(quotHeader.getTermsofshipment()).equals("FI/FO") && !checkData(quotHeader.getTermsofshipment()).equals("FIFO")
								&& !checkData(quotHeader.getTermsofshipment()).equals("CY/FO") && !checkData(quotHeader.getTermsofshipment()).equals("FI/CY")
								&& !checkData(quotHeader.getTermsofshipment()).equals("FI/HK") && !checkData(quotHeader.getTermsofshipment()).equals("HK/FO")
								&& !checkData(quotHeader.getTermsofshipment()).equals("HK/CY") && !checkData(quotHeader.getTermsofshipment()).equals("CY/HK")
								&& !checkData(quotHeader.getTermsofshipment()).equals("CY/CY") && !checkData(quotHeader.getTermsofshipment()).equals("FI/TK")
								&& !checkData(quotHeader.getTermsofshipment()).equals("TK/FO") && !checkData(quotHeader.getTermsofshipment()).equals("TK/CY")
								&& !checkData(quotHeader.getTermsofshipment()).equals("HK/TK") && !checkData(quotHeader.getTermsofshipment()).equals("TK/HK")
								&& !checkData(quotHeader.getTermsofshipment()).equals("CY/TK")) {

							quantityAlert = "<li> row- " + (rowCount + 1) + " : TERM OF SHIPMENT Wrong .Please upload correct Shipment Terms . " + "Excel file cannot be uploaded.";

							sb.append(" row -" + (rowCount + 1) + " : TERM OF SHIPMENT Wrong .Please upload correct Shipment Terms ");
							sb.append("\r\n");
						}
						if (checkData(quotHeader.getTermsofshipment()).equals("FI/FO")) {
							quotHeader.setTermsofshipment("FIFO");
						}
						/*
						 * if(!checkData(quotHeader.getQuotationType()).
						 * equalsIgnoreCase("ONEOFF")){ quantityAlert =
						 * "<li> row " + (rowCount + 1) +
						 * " :Quotation Type is not available " +
						 * "Excel file cannot be uploaded."; check = false;
						 * sb.append(" row -" + (rowCount + 1) +
						 * " : Quotation Type should be ONEOFF ");
						 * sb.append("\r\n");
						 * 
						 * }
						 */

						boolean quoboo = objQuotationDAO.getcheckQuotationTypeexists(quotHeader.getQuotationType());
						if (!quoboo) {
							quantityAlert = "<li> row " + (rowCount + 1) + " :Quotation Type is not available " + "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row -" + (rowCount + 1) + " : Quotation Type is not available ");
							sb.append("\r\n");

						}

						Cell payer = row.getCell((short) 1);
						/*if (payer == null  && !userId.equals("E640") && !userId.equals("E557") && !userId.equals("E461") && !userId.equals("E276")) {
							quantityAlert = "<li> row" + (rowCount + 1) + " :Payer is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : Payer is empty. ");
							sb.append("\r\n");

						} else*/ 
						if (payer != null  && payer.getCellType() == 1) {
							// CELL TYPES IS A STRING
							quotHeader.setPayerCode(payer.getStringCellValue().trim());

						}
						else if (payer != null && payer.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quantityAlert = "<li> row" + (rowCount + 1) + " : Payer CELL Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row - " + (rowCount + 1) + " : Payer CELL Format Should be String. ");
							sb.append("\r\n");
						}
						
						  
						if(!checkData(quotHeader.getPayerCode()).isEmpty()){

						String error = objQuotationDAO.getPayerCode(quotHeader.getPayerCode());
						if (!"".equals(error)) {
							quantityAlert = "<li> row" + (rowCount + 1) + quotHeader.getPayerCode() + " : Payer is not available ";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : " + error);
							sb.append("\r\n");

						} else {

							String payercode = objQuotationDAO.getcheckmlopayerexists(quotHeader.getMloCode(), quotHeader.getPayerCode(), quotHeader.getPol(), quotHeader.getPod());
							if ("".equals(payercode)) {
								quantityAlert = "<li> row" + (rowCount + 1) + " : Payer is not available " + "Excel file cannot be uploaded.";
								check = false;

								sb.append(" row -" + (rowCount + 1) + " : " + quotHeader.getPayerCode() + " :Add payer in customer " + mloname);
								sb.append("\r\n");

							} else {

								quotHeader.setPayerCode(payercode);

							}
						}
						
					}
					else if(!userId.equals("E640") && !userId.equals("E1447") && !userId.equals("E557") && !userId.equals("E461") && !userId.equals("E276") && !userId.equals("E792") && !userId.equals("E807") 
							&& !userId.equals("E1139")){
						sb.append(" row -" + (rowCount + 1) + " : Payer is empty. ");
						sb.append("\r\n");
					}
						
						java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
						Cell validfromCell = row.getCell(9);
						if (validfromCell == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " :ValidFrom is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : ValidFrom is empty. ");
							sb.append("\r\n");

						} else if (validfromCell.getCellType() == 1) {
							// CELL TYPES IS A STRING
							quantityAlert = "<li> row" + (rowCount + 1) + " ValidFrom CELL Format Should be (DD/MM/YYYY) . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidFrom CELL Format Should be (DD/MM/YYYY). ");
							sb.append("\r\n");

						} else if (validfromCell.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quotHeader.setValidFrom(formatter.format(validfromCell.getDateCellValue()));

						}
						Cell validToCell = row.getCell(10);
						if (validToCell == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " :ValidTo is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidTo is empty. ");
							sb.append("\r\n");

						} else if (validToCell.getCellType() == 1) {
							// CELL TYPES IS A STRING
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " : ValidTo CELL Format Should be (DD/MM/YYYY) . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidTo CELL Format Should be (DD/MM/YYYY). ");
							sb.append("\r\n");

						} else if (validToCell.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quotHeader.setValidTo(formatter.format(validToCell.getDateCellValue()));

						}
						if (checkData(quotHeader.getValidTo()).isEmpty()) {
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " : ValidTo CELL Format Should be (DD/MM/YYYY) . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : Valid Till is empty. ");
							sb.append("\r\n");
						}
						if (checkData(quotHeader.getValidFrom()).isEmpty()) {
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " : Valid From CELL Format Should be (DD/MM/YYYY) . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : Valid From is empty. ");
							sb.append("\r\n");
						}

						if (!checkData(quotHeader.getValidTo()).isEmpty() && !checkData(quotHeader.getValidFrom()).isEmpty()) {

							SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
							Date date2 = sdf.parse(quotHeader.getValidTo());
							Date date1 = sdf.parse(quotHeader.getValidFrom());

							if (date1.after(date2)) {
								quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " : Valid Till should be greater than the Valid From . "
										+ "Excel file cannot be uploaded.";
								check = false;

								sb.append(" row- " + (rowCount + 1) + " : Valid Till should be greater than the Valid From. ");
								sb.append("\r\n");
							}

						}
						Cell vessel = row.getCell((short) 3);
						if (vessel == null) {
							quotHeader.setVessel("");
						} else if (vessel.getCellType() == 1) {
							quotHeader.setVessel(vessel.getStringCellValue());

						}

						Cell voyage = row.getCell((short) 4);
						if (voyage == null) {
							quotHeader.setVoyage("");
						} else if (voyage.getCellType() == 1) {
							quotHeader.setVoyage(voyage.getStringCellValue());

						}
						boolean existvessel = true;
						if (!checkData(quotHeader.getVoyage()).isEmpty() && !checkData(quotHeader.getVessel()).isEmpty()) {
							existvessel = objPortNetDAO.checkVesselVoyage(quotHeader.getVessel(), quotHeader.getVoyage());
						}

						if (!existvessel && checkData(quotHeader.getQuotationType()).equalsIgnoreCase("ONEOFF")) {
							quantityAlert = quotHeader.getVessel() + " Vessel  or " + quotHeader.getVoyage() + " Voyage Wrong . Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : " + quotHeader.getVessel() + " Vessel  or " + quotHeader.getVoyage() + " Voyage Wrong .");
							sb.append("\r\n");

						}
						if (checkData(quotHeader.getQuotationType()).equalsIgnoreCase("ONEOFF")
								&& (checkData(quotHeader.getVessel()).isEmpty() || checkData(quotHeader.getVoyage()).isEmpty())) {
							quantityAlert = " Add voyage and vessel for ONEOFF Quot Type . Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : " + quotHeader.getVessel() + "Add voyage and vessel for ONEOFF Quot Type.");
							sb.append("\r\n");
						} else if (!checkData(quotHeader.getQuotationType()).equalsIgnoreCase("ONEOFF")) {
							quotHeader.setVessel("");
							quotHeader.setVoyage("");
						}
						List handson = new ArrayList();

						HashMap map = new HashMap();
						map.put("Type", "OF");
						Cell cell = row.getCell(11);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(12);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(13);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}
						cell = row.getCell(14);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}
						cell = row.getCell(15);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(16);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);

						map = new HashMap();
						map.put("Type", "REEFER SURCHARGE");
						cell = row.getCell(17);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}

						cell = row.getCell(18);
						if (cell == null) {

							map.put("D40", "0.0");

						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());

						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}

						cell = row.getCell(19);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);

						map = new HashMap();
						map.put("Type", "IMCO");
						cell = row.getCell(20);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}
						
						cell = row.getCell(21);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						
						cell = row.getCell(22);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}
						
						cell = row.getCell(23);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}
						cell = row.getCell(24);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(25);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						map = new HashMap();
						map.put("Type", "IMCO 5.1 SURCHARGE");
						cell = row.getCell(26);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}
						
						cell = row.getCell(27);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						
						cell = row.getCell(28);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}
						
						cell = row.getCell(29);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}
						cell = row.getCell(30);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(31);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);

						cell = row.getCell(32);
						if (cell == null) {
							quotHeader.setQty1(0.0);
						} else if (cell.getCellType() == 0) {
							quotHeader.setQty1(cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							quotHeader.setQty1(0.0);
						}
						cell = row.getCell(33);
						if (cell == null) {
							quotHeader.setRate1(0.0);
						} else if (cell.getCellType() == 0) {
							quotHeader.setRate1(cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							quotHeader.setRate1(0.0);
						}

						cell = row.getCell(34);
						if (cell == null) {
							quotHeader.setQty2(0.0);
						} else if (cell.getCellType() == 0) {
							quotHeader.setQty2(cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							quotHeader.setQty2(0.0);
						}
						cell = row.getCell(35);
						if (cell == null) {
							quotHeader.setRate2(0.0);
						} else if (cell.getCellType() == 0) {
							quotHeader.setRate2(cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							quotHeader.setRate2(0.0);
						}

						cell = row.getCell(36);
						if (cell == null) {
							quotHeader.setQty3(0.0);
						} else if (cell.getCellType() == 0) {
							quotHeader.setQty3(cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							quotHeader.setQty3(0.0);
						}
						cell = row.getCell(37);
						if (cell == null) {
							quotHeader.setRate3(0.0);
						} else if (cell.getCellType() == 0) {
							quotHeader.setRate3(cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							quotHeader.setRate3(0.0);
						}

						map = new HashMap();
						map.put("Type", "OVERWEIGHT SURCHARGE");
						cell = row.getCell(38);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(39);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(40);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}

						cell = row.getCell(41);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}
						cell = row.getCell(42);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(43);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);

						map = new HashMap();
						map.put("Type", "RATE RESTORATION SURCHARGE");
						cell = row.getCell(44);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(45);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(46);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}

						cell = row.getCell(47);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}
						cell = row.getCell(48);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(49);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);

						map = new HashMap();
						map.put("Type", "COST RECOVERY SURCHARGE");
						cell = row.getCell(50);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(51);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(52);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}

						cell = row.getCell(53);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}
						cell = row.getCell(54);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(55);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}

						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);

						map = new HashMap();
						map.put("Type", "FLEXI SURCHARGE-GENERAL");
						cell = row.getCell(56);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(57);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(58);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}

						cell = row.getCell(59);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}
						cell = row.getCell(60);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(61);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}

						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);

						map = new HashMap();
						map.put("Type", "ONE DOOR OPEN SURCHARGE");
						cell = row.getCell(62);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(63);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(64);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}

						cell = row.getCell(65);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}
						cell = row.getCell(66);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(67);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}

						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);

						Cell remarks = row.getCell((short) 68);
						if (remarks == null) {
							quotHeader.setRemarks("");
						} else if (remarks.getCellType() == 1) {
							quotHeader.setRemarks(remarks.getStringCellValue());

						}
						String location = userDetails.getCompanyCode();
						
						Cell phcpayer = row.getCell((short) 69);
						if (phcpayer == null) {
							quotHeader.setPhcpayer("");
						} else if (phcpayer.getCellType() == 1) {
							quotHeader.setPhcpayer(phcpayer.getStringCellValue());

						}
						if (quotHeader.getTermsofshipment().equals("FIFO") && quotHeader.getPol().contains("PSA")
								&& !location.equals("C0001") && checkData(quotHeader.getPhcpayer()).isEmpty()) {
							quantityAlert = " row -" + (rowCount + 1) + " : PHC payer is empty. ";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : PHC payer is empty. ");
							sb.append("\r\n");
						}else if(!checkData(quotHeader.getPhcpayer()).isEmpty()){

							String error = objQuotationDAO.getPayerCode(quotHeader.getPhcpayer());
							if (!"".equals(error)) {
								quantityAlert = "<li> row" + (rowCount + 1) + quotHeader.getPhcpayer() + " :PHC Payer is not available ";
								check = false;

								sb.append(" row -" + (rowCount + 1) + " : " + error);
								sb.append("\r\n");

							} else{
								String phcpayercode = objQuotationDAO.getPhcPayerCode(quotHeader.getPhcpayer());
								quotHeader.setPhcpayer(phcpayercode);
							}
						}
						
					/*	// For THC JEA PAYER
						Cell thcjeapayer = row.getCell((short) 70);
						if (thcjeapayer == null) {
							quotHeader.setThcjeapayer("");
						} else if (thcjeapayer.getCellType() == 1) {
							quotHeader.setThcjeapayer(thcjeapayer.getStringCellValue());

						}
						
						if (checkData(quotHeader.getThcjeapayer()).isEmpty()) {
							quantityAlert = " row -" + (rowCount + 1) + " : THC JEA payer is empty. ";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : THC JEA payer is empty. ");
							sb.append("\r\n");
						}else if(!checkData(quotHeader.getThcjeapayer()).isEmpty()){

							String error = objQuotationDAO.getPayerCode(quotHeader.getThcjeapayer());
							if (!"".equals(error)) {
								quantityAlert = "<li> row" + (rowCount + 1) + quotHeader.getThcjeapayer() + " :THC JEA payer is not available ";
								check = false;

								sb.append(" row -" + (rowCount + 1) + " : " + error);
								sb.append("\r\n");

							} else{
								String thcjeapayercode = objQuotationDAO.getPhcPayerCode(quotHeader.getThcjeapayer());
								quotHeader.setThcjeapayer(thcjeapayercode);
							}
						}
						
						
						// For THC UQR PAYER
						Cell thcuqrpayer = row.getCell((short) 71);
						if (thcuqrpayer == null) {
							quotHeader.setThcuqrpayer("");
						} else if (thcuqrpayer.getCellType() == 1) {
							quotHeader.setThcuqrpayer(thcuqrpayer.getStringCellValue());

						}
						
						if (checkData(quotHeader.getThcuqrpayer()).isEmpty()) {
							quantityAlert = " row -" + (rowCount + 1) + " : THC UQR payer is empty. ";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : THC UQR payer is empty. ");
							sb.append("\r\n");
						}else if(!checkData(quotHeader.getThcuqrpayer()).isEmpty()){

							String error = objQuotationDAO.getPayerCode(quotHeader.getThcuqrpayer());
							if (!"".equals(error)) {
								quantityAlert = "<li> row" + (rowCount + 1) + quotHeader.getThcuqrpayer() + " :THC UQR payer is not available ";
								check = false;

								sb.append(" row -" + (rowCount + 1) + " : " + error);
								sb.append("\r\n");

							} else{
								String thcuqrpayercode = objQuotationDAO.getPhcPayerCode(quotHeader.getThcuqrpayer());
								quotHeader.setThcuqrpayer(thcuqrpayercode);
							}
						}
						
						// For THC QAHMD PAYER
						Cell thcqahmdpayer = row.getCell((short) 72);
						if (thcqahmdpayer == null) {
							quotHeader.setThcqahmdpayer("");
						} else if (thcqahmdpayer.getCellType() == 1) {
							quotHeader.setThcqahmdpayer(thcqahmdpayer.getStringCellValue());

						}
						
						if (checkData(quotHeader.getThcqahmdpayer()).isEmpty()) {
							quantityAlert = " row -" + (rowCount + 1) + " : THC QAHMD payer is empty. ";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : THC QAHMD payer is empty. ");
							sb.append("\r\n");
						}else if(!checkData(quotHeader.getThcqahmdpayer()).isEmpty()){

							String error = objQuotationDAO.getPayerCode(quotHeader.getThcqahmdpayer());
							if (!"".equals(error)) {
								quantityAlert = "<li> row" + (rowCount + 1) + quotHeader.getThcqahmdpayer() + " :THC QAHMD payer is not available ";
								check = false;

								sb.append(" row -" + (rowCount + 1) + " : " + error);
								sb.append("\r\n");

							} else{
								String thcqahmdpayerCode = objQuotationDAO.getPhcPayerCode(quotHeader.getThcqahmdpayer());
								quotHeader.setThcqahmdpayer(thcqahmdpayerCode);
							}
						}
						*/
						////////////////////////////
						
						map = new HashMap();
						map.put("Type", "BERBERRA THC");
						cell = row.getCell(73);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(74);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(75);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}

						cell = row.getCell(76);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}
						cell = row.getCell(77);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(78);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}

						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "AGENCY FEE INCOME");
						cell = row.getCell(79);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(80);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(81);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}

						cell = row.getCell(82);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}
						cell = row.getCell(83);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(84);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}

						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "TALLY CHARGES");
						cell = row.getCell(85);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(86);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(87);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}

						cell = row.getCell(88);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}
						cell = row.getCell(89);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(90);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}

						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "CLEANING AND INSPECTION");
						cell = row.getCell(91);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(92);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(93);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}

						cell = row.getCell(94);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}
						cell = row.getCell(95);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(96);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}

						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						
						/////////////////////////////
						
//FOR BAF CHARGES
						
						

						map = new HashMap();
						map.put("Type", "BUNKER ADJ. FACTOR");
						cell = row.getCell(97);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(98);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(99);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}

						cell = row.getCell(100);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}
						cell = row.getCell(101);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(102);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}

						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						

						map = new HashMap();
						map.put("Type", "LOW SULPHUR SURCHARGE");
						cell = row.getCell(103);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(104);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(105);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}
						
						cell = row.getCell(106);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}

						cell = row.getCell(107);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(108);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);

						
						
					//		EWRI SURCHARGE //
						

						map = new HashMap();
						map.put("Type", "EWRI SURCHARGE");
						cell = row.getCell(109);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(110);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(111);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}
						
						cell = row.getCell(112);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}

						cell = row.getCell(113);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(114);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}

						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						
						
						
						


						map = new HashMap();
						map.put("Type", "EMERGENCY COST RECOVERY SURCHARGE");
						cell = row.getCell(115);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(116);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(117);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}
						
						cell = row.getCell(118);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}

						cell = row.getCell(119);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(120);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}

						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						
						
						
						//////////CGRS SURCHARGE//////////
						map = new HashMap();
						map.put("Type", "CONGESTION SURCHARGE");
						cell = row.getCell(121);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(122);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(123);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}
						
						cell = row.getCell(124);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}

						cell = row.getCell(125);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(126);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}

						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						
						

						//////////ECR SURCHARGE//////////
						map = new HashMap();
						map.put("Type", "EMERGENCY COST RECOVERY");
						cell = row.getCell(127);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(128);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(129);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}
						
						cell = row.getCell(130);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}

						cell = row.getCell(131);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(132);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}

						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						
						

						//////////TPA SURCHARGE//////////
						map = new HashMap();
						map.put("Type", "Tuticorin Port Additional (Recovery)");
						cell = row.getCell(133);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						}

						cell = row.getCell(134);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						}
						cell = row.getCell(135);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						}
						
						cell = row.getCell(136);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						}

						cell = row.getCell(137);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						}
						cell = row.getCell(138);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						}

						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						
				/////////////////////////////////////
										
							//ETS CHARGE
							
							map = new HashMap();
							map.put("Type", "ETS SURCHARGE");
							
							cell = row.getCell(139);
							if (cell == null) {
								map.put("M20", "0.0");
							} else if (cell.getCellType() == 0) {
								map.put("M20", cell.getNumericCellValue());
							}
							
							cell = row.getCell(140);
							if (cell == null) {
								map.put("M40", "0.0");
							} else if (cell.getCellType() == 0) {
								map.put("M40", cell.getNumericCellValue());
							}
							
							cell = row.getCell(141);
							if (cell == null) {
								map.put("M45", "0.0");
							} else if (cell.getCellType() == 0) {
								map.put("M45", cell.getNumericCellValue());
							}
							
							cell = row.getCell(142);
							if (cell == null) {
								map.put("D20", "0.0");
							} else if (cell.getCellType() == 0) {
								map.put("D20", cell.getNumericCellValue());
							}
							
							cell = row.getCell(143);
							if (cell == null) {
								map.put("D40", "0.0");
							} else if (cell.getCellType() == 0) {
								map.put("D40", cell.getNumericCellValue());
							}
							
							cell = row.getCell(144);
							if (cell == null) {
								map.put("D45", "0.0");
							} else if (cell.getCellType() == 0) {
								map.put("D45", cell.getNumericCellValue());
							}
						
							
							if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
									|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
									|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
								map.put("nilvalues", "NIL");
							} else {
								map.put("nilvalues", "");
							}
							
//							double d20 = (double) map.get("D20");

//							double d20 = map.get("D20") == null?0.0:(double) map.get("D20");
//					        double d40 = map.get("D40") == null?0.0:(double) map.get("D40");
//					        double d45 = map.get("D45") == null?0.0:(double) map.get("D45");
//					        double m20 = map.get("M20") == null?0.0:(double) map.get("M20");
//					        double m40 = map.get("M40") == null?0.0:(double) map.get("M40");
//					        double m45 = map.get("M45") == null?0.0:(double) map.get("M45");
							double d20 = map.get("D20") == null ? 0.0 : Double.parseDouble(map.get("D20").toString());
							double d40 = map.get("D40") == null ? 0.0 : Double.parseDouble(map.get("D40").toString());
							double d45 = map.get("D45") == null ? 0.0 : Double.parseDouble(map.get("D45").toString());
							double m20 = map.get("M20") == null ? 0.0 : Double.parseDouble(map.get("M20").toString());
							double m40 = map.get("M40") == null ? 0.0 : Double.parseDouble(map.get("M40").toString());
							double m45 = map.get("M45") == null ? 0.0 : Double.parseDouble(map.get("M45").toString());
							handson.add(map);
						
						
						if (location.equals("C0001")) {
							Cell emailId = row.getCell(145);
							emailId.setCellValue(userDetails.getEmail());
							if (emailId == null) {
								quantityAlert = "<li> row" + (rowCount + 1) + " :EmailId is empty. " + "Excel file cannot be uploaded.";
								check = false;

								sb.append(" row -" + (rowCount + 1) + " : EmailId is empty. ");
								sb.append("\r\n");

							} else if (emailId.getCellType() == 1) {
								quotHeader.setCustEmailId(emailId.getStringCellValue());
							} else if (emailId.getCellType() == 0) {

								quantityAlert = "<li> row" + (rowCount + 1) + " EmailId CELL  Should be text. " + "Excel file cannot be uploaded.";
								check = false;

								sb.append(" row- " + (rowCount + 1) + " : EmailId CELL Should be text. ");
								sb.append("\r\n");

							}

							if (checkData(quotHeader.getCustEmailId()).isEmpty() && location.equals("C0001")) {
								quantityAlert = "<li> row" + (rowCount + 1) + " :EmailId is empty. " + "Excel file cannot be uploaded.";
								check = false;

								sb.append(" row -" + (rowCount + 1) + " : EmailId is empty. ");
								sb.append("\r\n");
							} 
							else if (!validateEmailcheck(checkData(quotHeader.getCustEmailId())).isEmpty()) {
								quantityAlert = "<li> row" + (rowCount + 1) + " : " + validateEmailcheck(checkData(quotHeader.getCustEmailId())) + " Email id format is wrong. Please seperate using \",\" " + "Excel file cannot be uploaded.";
								check = false;
								sb.append(" row -" + (rowCount + 1) + " Email id format is wrong. Please seperate using \",\" symbol" + "Excel file cannot be uploaded.");
								sb.append("\r\n");
							}else if (!validateEmail(checkData(quotHeader.getCustEmailId())).isEmpty()) {
								
								quantityAlert = "<li> row" + (rowCount + 1) + " : " + validateEmail(checkData(quotHeader.getCustEmailId())) + " Wrong email Format. "
										+ "Excel file cannot be uploaded.";
								check = false;

								sb.append(" row -" + (rowCount + 1) + " : EmailId is empty. ");
								sb.append("\r\n");
							}
						}
						
						
						Cell subslot = row.getCell((short) 140);
						if (subslot == null) {
							quotHeader.setSubslot("");
						} else if (subslot.getCellType() == 1) {
							String subslotName = objQuotationDAO.getSubslotcode(subslot.getStringCellValue());
							quotHeader.setSubslot(subslotName);

						}
						
						if (quotHeader.getSector().equals("SPM") && d20 == 0.0 && d40 == 0.0 && d45 == 0.0 && m20 == 0.0 && m40 == 0.0 && m45 == 0.0) {
                            quantityAlert = "ETS charges is Empty. ETS Surcharge Mandatory for all SPM Sectors. Excel file cannot be uploaded.";
						    sb.append(" row- ").append(rowCount + 1).append(" ETS charges is Empty. ETS Surcharge Mandatory for all SPM Sectors. Excel file cannot be uploaded.") .append("\r\n");
						}
						
						// SFS RATE (F3895): refuse a row filed below the customer's floor.
						List<SfsRateViolationBean> sfsViolations = objSfsRateService.checkFloor(quotHeader.getMloCode(), quotHeader.getPol(),
								checkData(quotHeader.getPod()), checkData(quotHeader.getSector()), quotHeader.getValidFrom(), quotHeader.getValidTo(), handson, rowCount + 1);
						if (!sfsViolations.isEmpty()) {
							check = false;
							quantityAlert = "Rates are below the SFS rate filed for this customer. Excel file cannot be uploaded.";
							for (SfsRateViolationBean sfsViolation : sfsViolations) {
								sb.append("row -").append(rowCount + 1).append(" : ").append(sfsViolation.getReason());
								sb.append("\r\n");
							}
						}

						int ratecount = 0;
						if (!location.equals("C0001")) {
							ratecount = objCustomerRateReqDAO.comparisionRatecustomerCharges(handson, quotHeader.getValidFrom(), quotHeader.getValidTo(), quotHeader.getPol(),
									checkData(quotHeader.getPod()), quotHeader.getMloCode(), checkData(String.valueOf(quotHeader.getSector())));
							if(ratecount == 0){
								quotHeader.setCustEmailId("appsupport@marsaocean.com") ;
							}
						}
						quotHeader.setDataOfIssue(formatter.format(new Date()));
						List detaillist = new ArrayList();
						QuotationBean details = new QuotationBean();
						HashMap map1 = new HashMap();
						map1.put("pol", quotHeader.getPol());
						map1.put("pod", quotHeader.getPod());
						map1.put("service", quotHeader.getSector());
						map1.put("sectorCode", quotHeader.getSector());
						map1.put("payerCode", quotHeader.getPayerCode());
						map1.put("validFrom", quotHeader.getValidFrom());
						map1.put("validTill", quotHeader.getValidTo());
						map1.put("subValidfrom", quotHeader.getValidFrom());
						map1.put("subValidTo", quotHeader.getValidTo());
						map1.put("payer", quotHeader.getPayerCode());
						map1.put("termsofshipment", quotHeader.getTermsofshipment());
						map1.put("remarks", quotHeader.getRemarks());
						map1.put("qty1", quotHeader.getQty1());
						map1.put("rate1", quotHeader.getRate1());
						map1.put("qty2", quotHeader.getQty2());
						map1.put("rate2", quotHeader.getRate2());
						map1.put("qty3", quotHeader.getQty3());
						map1.put("rate3", quotHeader.getRate3());
						map1.put("phcpayer", quotHeader.getPhcpayer());
						map1.put("thcjeapayer", quotHeader.getThcjeapayer());
						map1.put("thcuqrpayer", quotHeader.getThcuqrpayer());
						map1.put("thcqahmdpayer", quotHeader.getThcqahmdpayer());
						map1.put("subslot", quotHeader.getSubslot());
						if (!location.equals("C0001") && ratecount > 0) {
							map1.put("status", "ACCEPTED");
							map1.put("autoapprove", "Y");
							map1.put("reqStatus", "WAITING");
						} else {
							map1.put("status", "WAITING");
							map1.put("autoapprove", "N");
							map1.put("reqStatus", "WAITING");
						}
						;
						map1.put("qpp_id", 1);
						map1.put("handson", handson);
						map1.put("trans", false);
						detaillist.add(map1);
						ArrayList chargesdlist = new ArrayList();
						HashMap mapchardtl = new HashMap();
						mapchardtl.put("chargesDetails", detaillist);
						chargesdlist.add(mapchardtl);

						ArrayList chargeslist = new ArrayList();
						HashMap mapchar = new HashMap();
						mapchar.put("charges", chargesdlist);
						chargeslist.add(mapchar);

						quotHeader.setCharges(chargesdlist);
						quotHeader.setModeofcrr("U");

						headerList.add(quotHeader);
						// System.out.println(quantityAlert);
						if (quantityAlert == null || quantityAlert.isEmpty()) {
							String count = "";

							System.out.println(location);
							if (!location.equals("C0001")) {
								count = objQuotationDAO.SINOldQuotation(quotHeader.getValidFrom(), quotHeader.getRemarks(), quotHeader.getTermsofshipment(), quotHeader.getPol(),
										quotHeader.getPod(), quotHeader.getPayerCode(), quotHeader.getMloCode(), quotHeader.getQuotationType(), null, quotHeader.getVessel(),
										quotHeader.getVoyage(), quotHeader.getSector(), quotHeader.getValidFrom(), quotHeader.getValidTo(), "N", false);

								/*
								 * count=
								 * objQuotationDAO.checkOldQuotation(quotHeader
								 * .getValidFrom
								 * (),quotHeader.getRemarks(),quotHeader
								 * .getTermsofshipment(),
								 * quotHeader.getPol(),quotHeader
								 * .getPod(),quotHeader.getPayerCode(),
								 * quotHeader
								 * .getMloCode(),quotHeader.getQuotationType
								 * (),quotHeader
								 * .getValidTo(),quotHeader.getVessel
								 * (),quotHeader
								 * .getVoyage(),quotHeader.getSector());
								 */
							}
							if (count.isEmpty() && !location.equals("C0001")) {
								List<QuotationBean> crrquot = new ArrayList<>();
								crrquot = objCustomerRateReqDAO.saveCustomerRateReqHeader(quotHeader);
								quotHeader.setOldQuotationNo(crrquot.get(0).getQuotationNo());
								String ratereq = crrquot.get(0).getQuotationNo();
								System.out.println(crrquot.get(0).getQuotationNo());
								sb.append(" row- " + (rowCount + 1) + " : " + ratereq + "  Rate Req created");
								sb.append("\r\n");
								count = objQuotationDAO.SINPayerQuotation(quotHeader.getValidFrom(), quotHeader.getRemarks(), quotHeader.getTermsofshipment(), quotHeader.getPol(),
										quotHeader.getPod(), quotHeader.getPayerCode(), quotHeader.getMloCode(), quotHeader.getQuotationType(), null, quotHeader.getVessel(),
										quotHeader.getVoyage(), quotHeader.getSector(), quotHeader.getValidFrom(), quotHeader.getValidTo(), "N", false);

								if (!count.isEmpty()){
									 if(quotHeader.getQuotationType().equals("ONGOING")){
										 String a1[]=count.split("  ");
											String quotde=a1[0];
											String spq[]=quotde.split("-");
											String htmldata = objQuotationDAO.ofRateComparision(spq[1],Integer.parseInt(spq[0]),quotHeader.getOldQuotationNo(),1);
//											if(htmldata!=null && !htmldata.isEmpty()){
//												System.out.println(htmldata);
//												try{
//												OFRateRequestMail(htmldata);
//											}catch(Exception e){
//												
//											}
//										   }
											count =spq[1]+ " "+ a1[1];
									}
									sb.append(" row- " + (rowCount + 1) + " : " + count );
									sb.append("\r\n");
									sb.append(" ------------------------------------------- ");
								
									
								}
								
							 
								String html= crrquot.get(0).getCompareRQ();
								System.out.println("---html---"+html);
								if(html!=null && !html.isEmpty()){
									try{
									rateRequestMail(html);
}catch(Exception e){
									
								}
								}
								
								if (ratecount > 0) {

									List<QuotationBean> quot = new ArrayList<>();
									quot = objCustomerRateReqDAO.saveQuotationHeader(quotHeader);
									String quotation = quot.get(0).getQuotationNo();
									sb.append(" row- " + (rowCount + 1) + " : " + quotation + "  Quotation created");
									sb.append("\r\n");
									sb.append(" ------------------------------------------- ");
									
								}else{
									Email email = new Email();
									updatedRequest(quotHeader, email, request);
									try{
									MailUtility.sendMail(email, "");
}catch(Exception e){
									
								}
								}
							 

								sb.append("\r\n");
							} else if (count.isEmpty() && location.equals("C0001")) {
								List<QuotationBean> crrquot = new ArrayList<>();
								crrquot = objCustomerRateReqDAO.saveCustomerRateReqHeader(quotHeader);
								quotHeader.setOldQuotationNo(crrquot.get(0).getQuotationNo());
								String ratereq = crrquot.get(0).getQuotationNo();

								String html= crrquot.get(0).getCompareRQ();
								System.out.println("---html---"+html);
								if(html!=null && !html.isEmpty()){
									try{
									rateRequestMail(html);
									}catch(Exception e){
										
									}
								}
								
								sb.append(" row- " + (rowCount + 1) + " : " + ratereq + "  Rate Req created");
								sb.append("\r\n");
								sb.append(" ------------------------------------------- ");
								Email email = new Email();
								updatedRequest(quotHeader, email, request);
								try{
								
								MailUtility.sendMail(email, "");
								
								}catch(Exception e){
									
								}

							} else {
								sb.append(" row- " + (rowCount + 1) + " : " + count);
								sb.append("\r\n");
								sb.append(" ------------------------------------------- ");

								sb.append("\r\n");
							}

						} else {
							sb.append(" ------------------------------------------- ");
							sb.append("\r\n");
						}

					}
				}

			}
			alertMsg = sb.toString();

			DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

			String filepath = ConfigurationProps.slotMessageFilesPath + "/Quotation";
			String path = filepath + "/" + FILE_DATE_FORMAT.format(new Date()) + "_" + file.getOriginalFilename();
			String l_str_file_out = filepath + "/" + FILE_DATE_FORMAT.format(new Date()) + "_bulkuploadresult.txt";
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			FileOutputStream fos = new FileOutputStream(convFile);
			fos.write(file.getBytes());
			fos.close();
			writeExcel(alertMsg, l_str_file_out);

		} catch (Exception e) {
			e.printStackTrace();
			sb.append("\r\n");
			alertMsg = sb.toString() + " Please check error:" + e.getMessage();
		}

		return alertMsg;

	}


	
	@Override
	public String bulkUploadFileNew(MultipartFile file, HttpServletRequest request) {
		String alertmsg = "";
		ArrayList detailList = new ArrayList();
		String alertMsg = null;
		String quantityAlert = null;
		String userId = "";

		boolean check = true;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userId = userDetails.getUserId();

			/*String fileName = file.getOriginalFilename();

			org.apache.poi.ss.usermodel.Workbook wb_xssf; // Declare XSSF
															// workBook
			org.apache.poi.ss.usermodel.Workbook wb_hssf; // Declare HSSF
															// WorkBook
			Sheet sheet = null; // sheet can be used as common for XSSF and HSSF
								// WorkBook
			if (fileName.toUpperCase().endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.toUpperCase().endsWith("XLS")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}*/
			
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			String fileName = file.getOriginalFilename();
			Sheet sheet = null; 
			
			if (fileName.endsWith("xlsx") || fileName.endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls") || fileName.endsWith("XLS")) {

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}
			
			ArrayList headerList = new ArrayList();
			ArrayList headerWOList = new ArrayList();
			ArrayList headerhapSpmStsSamePOLList = new ArrayList();
			StringBuffer sb = new StringBuffer();
			// reading values from xls file
			// iterate row wise
			for (int rowCount = 2; rowCount <= sheet.getLastRowNum(); rowCount++) {
				quantityAlert = "";
				QuotationBean quotHeader = new QuotationBean();
				Row row = sheet.getRow(rowCount);
				if (row == null) {

				} else {
					Cell mlo = row.getCell((short) 0);
					if (mlo != null) {
						if (mlo == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " : MLO name is empty. Excel file cannot be uploaded.";
							sb.append(" row -" + (rowCount + 1) + " : MLO name is empty. Excel file cannot be uploaded.");
							sb.append("\r\n");
							check = false;

						} else if (mlo.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							quotHeader.setMloCode(mlo.getStringCellValue().trim());

						} else if (mlo.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = " MLO CELL Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;
						}

						String mloid = objQuotationDAO.getchecknewmloisexists(quotHeader.getMloCode());
						if ("".equals(mloid)) {
							quantityAlert = "<li> row " + (rowCount + 1) + " :  MLO short name is not available " + "Excel file cannot be uploaded.";

							sb.append(" row -" + (rowCount + 1) + " : MLO short name is not available. ");
							sb.append("\r\n");
							check = false;

						} else {
							quotHeader.setMloCode(mloid);

						}

						Cell payer = row.getCell((short) 1);
						if (payer == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " :Payer is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : Payer is empty. ");
							sb.append("\r\n");

						} else if (payer.getCellType() == 1) {
							// CELL TYPES IS A STRING
							quotHeader.setPayerCode(payer.getStringCellValue().trim());

						} else if (payer.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quantityAlert = "<li> row" + (rowCount + 1) + " : Payer CELL Format Should be String . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row - " + (rowCount + 1) + " : Payer CELL Format Should be String. ");
							sb.append("\r\n");
						}

						String payercode = objQuotationDAO.getcheckmlopayerexists(quotHeader.getMloCode(), quotHeader.getPayerCode(),
								quotHeader.getPol(), quotHeader.getPod());
						if ("".equals(payercode)) {
							quantityAlert = "<li> row" + (rowCount + 1) + " : Payer is not available " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : " + quotHeader.getPayerCode() + " :Add payer under customer "+quotHeader.getMloCode());
							sb.append("\r\n");

						} else {

							quotHeader.setPayerCode(payercode);

						}

						Cell service = row.getCell((short) 2);
						if (service == null) {

						} else if (service.getCellType() == 1) { // CELL TYPES
																	// IS A
																	// STRING
							quotHeader.setSector(service.getStringCellValue().trim());

						} else if (service.getCellType() == 0) { // CELL TYPE IS
																	// NUMERIC
							quantityAlert = " Sector CELL Format Should be String . " + "Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + ": Sector CELL Format Should be String.");
							sb.append("\r\n");
							check = false;
						}

						if (!checkData(quotHeader.getSector()).isEmpty()) {
							String seexisr = objQuotationDAO.getcheckServiceisexists(quotHeader.getSector());

							quotHeader.setSector(seexisr);
							if ("".equals(seexisr)) {
								quantityAlert = quotHeader.getSector() + " Sector is not available ." + " Excel file cannot be uploaded.";

								sb.append("row -" + (rowCount + 1) + " : " + checkData(quotHeader.getSector()) + " Sector is not available.");
								sb.append("\r\n");
								check = false;

							}
						}

						Cell vessel = row.getCell((short) 3);
						if (vessel == null) {
							quotHeader.setVessel("");							 
						} else if (vessel.getCellType() == 1) {
							quotHeader.setVessel(vessel.getStringCellValue());
							 
						}

						Cell voyage = row.getCell((short) 4);
						if (voyage == null) {
							quotHeader.setVoyage("");							 
						} else if (voyage.getCellType() == 1) {
							quotHeader.setVoyage(voyage.getStringCellValue());
							 
						}
						boolean existvessel = true;
						if (!checkData(quotHeader.getVoyage()).isEmpty() && !checkData(quotHeader.getVessel()).isEmpty()) {
							existvessel = objPortNetDAO.checkVesselVoyage(quotHeader.getVessel(), quotHeader.getVoyage());
						}

						if (!existvessel) {
							quantityAlert =  quotHeader.getVessel() + "Vessel  or " + quotHeader.getVoyage() + " Voyage Wrong . Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : "+ quotHeader.getVessel() + "Vessel  or " + quotHeader.getVoyage() + " Voyage Wrong . Excel file cannot be uploaded.");
							sb.append("\r\n");
							 
						}
						
						Cell pol = row.getCell((short) 5);
						if (pol == null) {
							quantityAlert = "POL name is empty. Excel file cannot be uploaded.</li>";
							check = false;

							sb.append("row : " + (rowCount + 1) + " POL name is empty. Excel file cannot be uploaded.");
							sb.append("\r\n");

						} else if (pol.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							quotHeader.setPol(pol.getStringCellValue().trim());

						} else if (pol.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = " POL CELL Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append("row -" + (rowCount + 1) + ": POL CELL Format Should be String.");
							sb.append("\r\n");
						 
						}
						
						String polda = objQuotationDAO.getcheckpolpodisexists(quotHeader.getPol());
						if ("".equals(polda)) {
							quantityAlert = "<li> row -" + (rowCount + 1) + " : " + " POL is not available " + "Excel file cannot be uploaded.";

							sb.append("row- " + (rowCount + 1) + " : " + quotHeader.getPol() + "  POL is not available  ");
							sb.append("\r\n");
							check = false;

						}
						
						if (polda != null && !polda.isEmpty() && !polda.equals("")) {
							if (userDetails.isAgent()) {
								boolean statusaccess = objQuotationDAO.checkportaccessexistsforagent(userId, quotHeader.getPol());
								if (!statusaccess) {
									quantityAlert = "<li> row -" + (rowCount + 1) + " : " + " POL port access is not available for your login." + "Excel file cannot be uploaded.";
									sb.append("row- " + (rowCount + 1) + " : " + quotHeader.getPol() + " POL port access is not available for your login. ");
									sb.append("\r\n");
									check = false;
								}
							}	
						}

						Cell pod = row.getCell((short) 6);
						if (pod == null) {
							quantityAlert = "<li> row -" + (rowCount + 1) + " : POD name is empty. Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + " :   POD name is empty  ");
							sb.append("\r\n");

							check = false;

						} else if (pod.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							quotHeader.setPod(pod.getStringCellValue().trim());

						} else if (pod.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = "<li> row " + (rowCount + 1) + " POD CELL Format Should be String . " + "Excel file cannot be uploaded.";

							sb.append("row - " + (rowCount + 1) + " : POD CELL Format Should be String ");
							sb.append("\r\n");

							check = false;
						}

						String podval = objQuotationDAO.getcheckpolpodisexists(quotHeader.getPod());
						if ("".equals(podval)) {
							quantityAlert = "<li> row- " + (rowCount + 1) + " :  POD is not available " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " :  POD is not available " + "Excel file cannot be uploaded.");
							sb.append("\r\n");

						}

						Cell quottype = row.getCell((short) 7);
						if (quottype == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " : Quotation Type is empty. Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : Quotation Type is empty.");
							sb.append("\r\n");

						} else if (quottype.getCellType() == 1) { // CELL TYPES
																	// IS A
																	// STRING
							quotHeader.setQuotationType(checkData(quottype.getStringCellValue()).toUpperCase().trim());

						} else if (quottype.getCellType() == 0) { // CELL TYPE
																	// IS
																	// NUMERIC
							quantityAlert = "<li> row " + (rowCount + 1) + " :  Quotation Type CELL Format Should be String . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : Quotation Type CELL Format Should be String .");
							sb.append("\r\n");
						}

						
						Cell termshipment = row.getCell((short) 8);
						if (termshipment == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " : TERM OF SHIPMENT is empty. Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : TERM OF SHIPMENT is empty. ");
							sb.append("\r\n");
						} else if (termshipment.getCellType() == 1) { // CELL
																		// TYPES
																		// IS A
																		// STRING
							quotHeader.setTermsofshipment(termshipment.getStringCellValue().trim());

						} else if (termshipment.getCellType() == 0) { // CELL
																		// TYPE
																		// IS
																		// NUMERIC
							quantityAlert = "<li> row- " + (rowCount + 1) + " : TERM OF SHIPMENT CELL Format Should be String . "
									+ "Excel file cannot be uploaded.";

							sb.append(" row -" + (rowCount + 1) + " : TERM OF SHIPMENT CELL Format Should be String ");
							sb.append("\r\n");

							check = false;
						}

						///////////////////////////////
						java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
						Cell validfromCell = row.getCell(9);
						if (validfromCell == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " :ValidFrom is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : ValidFrom is empty. ");
							sb.append("\r\n");

						} else if (validfromCell.getCellType() == 1) {
							// CELL TYPES IS A STRING
							quantityAlert = "<li> row" + (rowCount + 1) + " ValidFrom CELL Format Should be (DD/MM/YYYY) . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidFrom CELL Format Should be (DD/MM/YYYY). ");
							sb.append("\r\n");

						} else if (validfromCell.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quotHeader.setValidFrom(formatter.format(validfromCell.getDateCellValue()));
							System.out.println(formatter.format(validfromCell.getDateCellValue()));

						}

						Cell validToCell = row.getCell(10);
						if (validToCell == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " :ValidTo is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidTo is empty. ");
							sb.append("\r\n");

						} else if (validToCell.getCellType() == 1) {
							// CELL TYPES IS A STRING
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " : ValidTo CELL Format Should be (DD/MM/YYYY) . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidTo CELL Format Should be (DD/MM/YYYY). ");
							sb.append("\r\n");

						} else if (validToCell.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
							Date fromDate = validfromCell.getDateCellValue();
							Date toDate = validToCell.getDateCellValue();
							if(toDate.compareTo(fromDate)>=0){
								quotHeader.setValidTo(formatter.format(validToCell.getDateCellValue()));
							}else {
								check = false;
								sb.append(" row- " + (rowCount + 1) + " : ValidTo CELL Should be Greater Than or Equal to From Date. ");
								sb.append("\r\n");
							}
							

						}
						
						if (checkData(quotHeader.getQuotationType()).equalsIgnoreCase("ONEOFF")
								&& (!checkData(quotHeader.getVessel()).equalsIgnoreCase("")
										|| !checkData(quotHeader.getVoyage()).equalsIgnoreCase(""))) {

							CustomerRateReqBean bean = getSector(quotHeader.getVoyage());
							quotHeader.setSector(bean.getSectorCode());

							if (!quotHeader.getVoyage().isEmpty() && !quotHeader.getPol().isEmpty()) {
								bean = getValidDateRange(quotHeader.getVoyage(), quotHeader.getPol());
								if (bean.getEta() != null && !bean.getEta().isEmpty() && bean.getEtd() != null
										&& !bean.getEtd().isEmpty()) {
									quotHeader.setValidFrom(bean.getEta());
									quotHeader.setValidTo(bean.getEtd());
								} else {
									quotHeader.setValidFrom(formatter.format(validfromCell.getDateCellValue()));
									quotHeader.setValidTo(formatter.format(validToCell.getDateCellValue()));
								}

							}
						}
						
						
						List handson = new ArrayList();

						HashMap map = new HashMap();
						map.put("Type", "OF");
						Cell cell = row.getCell(11);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(12);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(13);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(14);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(15);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(16);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);

						map = new HashMap();
						map.put("Type", "REEFER SURCHARGE");
						cell = row.getCell(17);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-R20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-R20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(18);
						if (cell == null) {

							map.put("D40", "0.0");
						
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-R40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-R40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(19);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {						
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {						
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-R45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-R45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);

						map = new HashMap();
						map.put("Type", "IMCO");
						cell = row.getCell(20);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(21);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(22);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(23);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(24);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(25);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);

						map = new HashMap();
						map.put("Type", "IMCO 5.1 SURCHARGE");
						cell = row.getCell(26);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO 5.1 M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO 5.1 M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(27);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO 5.1 M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO 5.1 M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(28);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO 5.1 M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO 5.1 M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(29);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO 5.1 D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO 5.1 D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(30);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO 5.1 D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO 5.1 D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(31);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO 5.1 M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO 5.1 M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						map = new HashMap();
						

						map = new HashMap();
						map.put("Type", "OUT OF GAUGE CHARGES");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(32);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OOG-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OOG-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(33);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OOG-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OOG-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(34);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OOG-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OOG-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);

//						map = new HashMap();
//						map.put("Type", "CONGESTION RECOVERY SURCHARGE");
//						cell = row.getCell(35);
//						if (cell == null) {
//							map.put("M20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CRS-M20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CRS-M20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(36);
//						if (cell == null) {
//							map.put("M40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CRS-M40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CRS-M40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(37);
//						if (cell == null) {
//							map.put("M45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CRS-M45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CRS-M45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						cell = row.getCell(38);
//						if (cell == null) {
//							map.put("D20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CRS-D20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CRS-D20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(39);
//						if (cell == null) {
//							map.put("D40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CRS-D40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CRS-D20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(40);
//						if (cell == null) {
//							map.put("D45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CRS-D45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CRS-D45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
//							map.put("nilvalues", "NIL");
//						} else {
//							map.put("nilvalues", "");
//						}
//						handson.add(map);


						map = new HashMap();
						map.put("Type", "FLEXI SURCHARGE-GENERAL");
						cell = row.getCell(35);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FLEXICHARGES-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FLEXICHARGES-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(36);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FLEXICHARGES-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FLEXICHARGES-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(37);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FLEXICHARGES-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FLEXICHARGES-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(38);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FLEXICHARGES-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FLEXICHARGES-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(39);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FLEXICHARGES-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FLEXICHARGES-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(40);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FLEXICHARGES-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FLEXICHARGES-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);

//						map = new HashMap();
//						map.put("Type", "ONE DOOR OPEN SURCHARGE");
//
//						cell = row.getCell(47);
//						if (cell == null) {
//							map.put("M20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ONE DOOR-M20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " ONE DOOR-M20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(48);
//						if (cell == null) {
//							map.put("M40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ONE DOOR-M40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " ONE DOOR-M40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(49);
//						if (cell == null) {
//							map.put("M45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ONE DOOR-M45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " ONE DOOR-M45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						cell = row.getCell(50);
//						if (cell == null) {
//							map.put("D20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ONE DOOR-D20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " ONE DOOR-D20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(51);
//						if (cell == null) {
//							map.put("D40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ONE DOOR-D40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " ONE DOOR-D40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(52);
//						if (cell == null) {
//							map.put("D45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ONE DOOR-D45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " ONE DOOR-D45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
//							map.put("nilvalues", "NIL");
//						} else {
//							map.put("nilvalues", "");
//						}
//						handson.add(map);						

						Cell remarks = row.getCell((short) 41);
						if (remarks == null) {
							quotHeader.setRemarks("");
						} else if (remarks.getCellType() == 1) {
							quotHeader.setRemarks(remarks.getStringCellValue());

						}
						

						
						/////////////////////////////////
						
						map = new HashMap();
						map.put("Type", "BERBERRA THC");
						
						cell = row.getCell(42);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BBOTHC-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BBOTHC-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(43);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BBOTHC-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BBOTHC-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(44);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BBOTHC-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BBOTHC-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(45);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BBOTHC-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BBOTHC-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(46);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BBOTHC-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BBOTHC-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(47);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BBOTHC-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BBOTHC-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						

//						map = new HashMap();
//						map.put("Type", "AGENCY FEE INCOME");
//						
//						cell = row.getCell(60);
//						if (cell == null) {
//							map.put("M20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " AGENCYFEE-M20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " AGENCYFEE-M20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(61);
//						if (cell == null) {
//							map.put("M40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " AGENCYFEE-M40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " AGENCYFEE-M40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(62);
//						if (cell == null) {
//							map.put("M45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " AGENCYFEE-M45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " AGENCYFEE-M45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						cell = row.getCell(63);
//						if (cell == null) {
//							map.put("D20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " AGENCYFEE-D20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " AGENCYFEE-D20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(64);
//						if (cell == null) {
//							map.put("D40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " AGENCYFEE-D40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " AGENCYFEE-D40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(65);
//						if (cell == null) {
//							map.put("D45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " AGENCYFEE-D45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " AGENCYFEE-D45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
//							map.put("nilvalues", "NIL");
//						} else {
//							map.put("nilvalues", "");
//						}
//						handson.add(map);
//						
//						map = new HashMap();
//						map.put("Type", "TALLY CHARGES");
//						
//						cell = row.getCell(66);
//						if (cell == null) {
//							map.put("M20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TALLY CHARGES-M20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " TALLY CHARGES-M20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(67);
//						if (cell == null) {
//							map.put("M40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TALLY CHARGES-M40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " TALLY CHARGES-M40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(68);
//						if (cell == null) {
//							map.put("M45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TALLY CHARGES-M45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " TALLY CHARGES-M45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						cell = row.getCell(69);
//						if (cell == null) {
//							map.put("D20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TALLY CHARGES-D20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " TALLY CHARGES-D20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(70);
//						if (cell == null) {
//							map.put("D40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TALLY CHARGES-D40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " TALLY CHARGES-D40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(71);
//						if (cell == null) {
//							map.put("D45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TALLY CHARGES-D45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " TALLY CHARGES-D45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
//							map.put("nilvalues", "NIL");
//						} else {
//							map.put("nilvalues", "");
//						}
//						handson.add(map);
//						
//
//						
//						map = new HashMap();
//						map.put("Type", "CLEANING AND INSPECTION");
//						
//						cell = row.getCell(72);
//						if (cell == null) {
//							map.put("M20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CLEAN&INS-M20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CLEAN&INS-M20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(73);
//						if (cell == null) {
//							map.put("M40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CLEAN&INS-M40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CLEAN&INS-M40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(74);
//						if (cell == null) {
//							map.put("M45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CLEAN&INS-M45 CLEAN&INS-M40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CLEAN&INS-M45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						cell = row.getCell(75);
//						if (cell == null) {
//							map.put("D20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CLEAN&INS-D20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CLEAN&INS-D20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(76);
//						if (cell == null) {
//							map.put("D40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CLEAN&INS-D40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CLEAN&INS-D40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(77);
//						if (cell == null) {
//							map.put("D45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CLEAN&INS-D45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CLEAN&INS-D45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
//							map.put("nilvalues", "NIL");
//						} else {
//							map.put("nilvalues", "");
//						}
//						handson.add(map);
						

						map = new HashMap();
						map.put("Type", "BUNKER ADJ. FACTOR");

						/// Added BAF M20,M40,M45 charges
						cell = row.getCell(48);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BAF-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BAF-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(49);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BAF-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BAF-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(50);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BAF-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BAF-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						/*map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");*/

						cell = row.getCell(51);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BAF-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BAF-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(52);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BAF-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BAF-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(53);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BAF-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BAF-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
												
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						
						
						
						map = new HashMap();
						map.put("Type", "LOW SULPHUR SURCHARGE");
						
						cell = row.getCell(54);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " LSS-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " LSS-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(55);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " LSS-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " LSS-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(56);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " LSS-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " LSS-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(57);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " LSS-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " LSS-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(58);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " LSS-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " LSS-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(59);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " LSS-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " LSS-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
					
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						

						map = new HashMap();
						map.put("Type", "EWRI SURCHARGE");
						cell = row.getCell(60);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " EWRI-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EWRI-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(61);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " EWRI-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EWRI-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(62);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " EWRI-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EWRI-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(63);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " EWRI-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EWRI-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(64);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " EWRI-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EWRI-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(65);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " EWRI-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EWRI-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						

						map = new HashMap();
						map.put("Type", "EMERGENCY COST RECOVERY SURCHARGE");
						
						cell = row.getCell(66);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECRS-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ECRS-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(67);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECRS-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ECRS-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(68);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECRS-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ECRS-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(69);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECRS-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ECRS-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(70);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECRS-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ECRS-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(71);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECRS-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ECRS-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						

						
//						map = new HashMap();
//						map.put("Type", "THC AT NINGBO");
//						
//						cell = row.getCell(102);
//						if (cell == null) {
//							map.put("D20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC NINGBO D20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " THC NINGBO D20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(103);
//						if (cell == null) {
//							map.put("D40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC NINGBO D40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " THC NINGBO D40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						cell = row.getCell(104);
//						if (cell == null) {
//							map.put("D45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC NINGBO D45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " THC NINGBO D45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//
//						cell = row.getCell(105);
//						if (cell == null) {
//							map.put("M20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC NINGBO M20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " THC NINGBO M20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(106);
//						if (cell == null) {
//							map.put("M40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC NINGBO M40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " THC NINGBO M40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						cell = row.getCell(107);
//						if (cell == null) {
//							map.put("M45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC NINGBO M45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " THC NINGBO M45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
//							map.put("nilvalues", "NIL");
//						} else {
//							map.put("nilvalues", "");
//						}
//						handson.add(map);
//						
//
//
//						map = new HashMap();
//						map.put("Type", "THC AT TAO");
//						
//						cell = row.getCell(108);
//						if (cell == null) {
//							map.put("D20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC TAO D20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " THC TAO D20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(109);
//						if (cell == null) {
//							map.put("D40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC TAO D40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " THC TAO D40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						cell = row.getCell(110);
//						if (cell == null) {
//							map.put("D45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC TAO D45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " THC TAO D45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(111);
//						if (cell == null) {
//							map.put("M20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC TAO M20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " THC TAO M20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(112);
//						if (cell == null) {
//							map.put("M40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC TAO M40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " THC TAO M40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						cell = row.getCell(113);
//						if (cell == null) {
//							map.put("M45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC TAO M45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " THC TAO M45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
//							map.put("nilvalues", "NIL");
//						} else {
//							map.put("nilvalues", "");
//						}
//						handson.add(map);
//						
//
//						////////CGRS SURCHARGE/////////
//						map = new HashMap();
//						map.put("Type", "CONGESTION SURCHARGE");
//						
//						cell = row.getCell(114);
//						if (cell == null) {
//							map.put("D20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CGRS D20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CONGESTION SURCHARGE D20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(115);
//						if (cell == null) {
//							map.put("D40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CGRS D40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CONGESTION SURCHARGE D40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						cell = row.getCell(116);
//						if (cell == null) {
//							map.put("D45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CGRS D45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CONGESTION SURCHARGE D45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(117);
//						if (cell == null) {
//							map.put("M20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CGRS M20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CONGESTION SURCHARGE M20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(118);
//						if (cell == null) {
//							map.put("M40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CGRS M40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CONGESTION SURCHARGE M40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						cell = row.getCell(119);
//						if (cell == null) {
//							map.put("M45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CGRS M45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " CONGESTION SURCHARGE M45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
//							map.put("nilvalues", "NIL");
//						} else {
//							map.put("nilvalues", "");
//						}
//						handson.add(map);
//
//						////////ECR SURCHARGE/////////
//						map = new HashMap();
//						map.put("Type", "EMERGENCY COST RECOVERY");
//						
//						cell = row.getCell(120);
//						if (cell == null) {
//							map.put("D20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECR D20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " EMERGENCY COST RECOVERY D20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(121);
//						if (cell == null) {
//							map.put("D40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECR D40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " EMERGENCY COST RECOVERY D40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						cell = row.getCell(122);
//						if (cell == null) {
//							map.put("D45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECR D45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " EMERGENCY COST RECOVERY D45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(123);
//						if (cell == null) {
//							map.put("M20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECR M20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " EMERGENCY COST RECOVERY M20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(124);
//						if (cell == null) {
//							map.put("M40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECR M40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " EMERGENCY COST RECOVERY M40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						cell = row.getCell(125);
//						if (cell == null) {
//							map.put("M45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECR M45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " EMERGENCY COST RECOVERY M45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
//							map.put("nilvalues", "NIL");
//						} else {
//							map.put("nilvalues", "");
//						}
//						handson.add(map);
//
//						////////TPA SURCHARGE/////////
//						map = new HashMap();
//						map.put("Type", "Tuticorin Port Additional (Recovery)");
//						
//						cell = row.getCell(126);
//						if (cell == null) {
//							map.put("D20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TPA D20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " Tuticorin Port Additional (Recovery) D20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(127);
//						if (cell == null) {
//							map.put("D40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TPA D40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " Tuticorin Port Additional (Recovery) D40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						cell = row.getCell(128);
//						if (cell == null) {
//							map.put("D45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("D45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("D45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TPA D45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " Tuticorin Port Additional (Recovery) D45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(129);
//						if (cell == null) {
//							map.put("M20", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M20", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M20", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TPA M20 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " Tuticorin Port Additional (Recovery) M20 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						cell = row.getCell(130);
//						if (cell == null) {
//							map.put("M40", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M40", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M40", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TPA M40 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " Tuticorin Port Additional (Recovery) M40 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//
//						cell = row.getCell(131);
//						if (cell == null) {
//							map.put("M45", "0.0");
//						} else if (cell.getCellType() == 0) {
//							map.put("M45", cell.getNumericCellValue());
//						} else if (cell.getCellType() == 1) {
//							map.put("M45", cell.getStringCellValue());
//						} else {
//							// CELL TYPES IS NOT NUMERIC
//							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TPA M45 : Cell type should be numeric. "
//									+ "Excel file cannot be uploaded.";
//							check = false;
//							sb.append(" row- " + (rowCount + 1) + " Tuticorin Port Additional (Recovery) M45 : Cell type should be numeric. ");
//							sb.append("\r\n");							
//						}
//						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
//								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
//							map.put("nilvalues", "NIL");
//						} else {
//							map.put("nilvalues", "");
//						}
//						handson.add(map);
						
						////////EMPTY MONITORING FEE/////////
						map = new HashMap();
						map.put("Type", "MT CONTAINER MONITORING FEE");
						
						cell = row.getCell(72);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EMPTY MONITORING FEE D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(73);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EMPTY MONITORING FEE D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(74);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EMPTY MONITORING FEE D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(75);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EMPTY MONITORING FEE M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(76);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EMPTY MONITORING FEE M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(77);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EMPTY MONITORING FEE M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						
						////////PHC AT UMMQASR/////////
						map = new HashMap();
						map.put("Type", "PHC AT UMMQASR");
						
						cell = row.getCell(78);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " PHC AT UMMQASR D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(79);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " PHC AT UMMQASR D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(80);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " PHC AT UMMQASR D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(81);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " PHC AT UMMQASR M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(82);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " PHC AT UMMQASR M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(83);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " PHC AT UMMQASR M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						
						////////IPA ADDITIONAL STEVEDORING CHARGES/////////
						map = new HashMap();
						map.put("Type", "IPA ADDITIONAL STEVEDORING CHARGES");
						
						cell = row.getCell(84);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IPAASC D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IPA ADDITIONAL STEVEDORING CHARGES D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(85);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IPAASC D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IPA ADDITIONAL STEVEDORING CHARGES D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(86);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IPAASC D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IPA ADDITIONAL STEVEDORING CHARGES D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(87);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IPAASC M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IPA ADDITIONAL STEVEDORING CHARGES M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(88);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IPAASC M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IPA ADDITIONAL STEVEDORING CHARGES M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(89);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IPAASC M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IPA ADDITIONAL STEVEDORING CHARGES M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						
						
						////////ETS SURCHARGE/////////
						map = new HashMap();
						map.put("Type", "ETS SURCHARGE");
								
						cell = row.getCell(90);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ETS-M20 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ETS-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
								
						
						cell = row.getCell(91);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ETS-M40 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ETS-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(92);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ETS-M45 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ETS-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(93);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ETS-D20 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ETS-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						
						cell = row.getCell(94);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ETS-D40 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ETS-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(95);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ETS-D45 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ETS-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						
//						double d20 = map.get("D20") == null?0.0:(double) map.get("D20");
//				        double d40 = map.get("D40") == null?0.0:(double) map.get("D40");
//				        double d45 = map.get("D45") == null?0.0:(double) map.get("D45");
//				        double m20 = map.get("M20") == null?0.0:(double) map.get("M20");
//				        double m40 = map.get("M40") == null?0.0:(double) map.get("M40");
//				        double m45 = map.get("M45") == null?0.0:(double) map.get("M45");
						map = new HashMap();
						map.put("Type", "FUEL EU");
						
						cell = row.getCell(96);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FUEL_EU-M20 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FUEL_EU-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
								
						
						cell = row.getCell(97);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FUEL_EU-M40 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FUEL_EU-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(98);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FUEL_EU-M45 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FUEL_EU-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(99);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FUEL_EU-D20 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FUEL_EU-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						
						cell = row.getCell(100);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FUEL_EU-D40 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FUEL_EU-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(101);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FUEL_EU-D45 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FUEL_EU-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						double d20 = map.get("D20") == null ? 0.0 : Double.parseDouble(map.get("D20").toString());
						double d40 = map.get("D40") == null ? 0.0 : Double.parseDouble(map.get("D40").toString());
						double d45 = map.get("D45") == null ? 0.0 : Double.parseDouble(map.get("D45").toString());
						double m20 = map.get("M20") == null ? 0.0 : Double.parseDouble(map.get("M20").toString());
						double m40 = map.get("M40") == null ? 0.0 : Double.parseDouble(map.get("M40").toString());
						double m45 = map.get("M45") == null ? 0.0 : Double.parseDouble(map.get("M45").toString());

						
				        
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						
						
						
						String location = userDetails.getCompanyCode();

						if (location.equals("C0001")) {
							Cell emailId = row.getCell(102);
							System.out.println("-----------------");
							System.out.println(emailId);
							System.out.println("-----------------");
							emailId.setCellValue(userDetails.getEmail());
							if (emailId == null) {
								quantityAlert = "<li> row" + (rowCount + 1) + " :EmailId is empty. " + "Excel file cannot be uploaded.";
								check = false;

								sb.append(" row -" + (rowCount + 1) + " : EmailId is empty. ");
								sb.append("\r\n");

							} else if (emailId.getCellType() == 1) {
								quotHeader.setCustEmailId(emailId.getStringCellValue());
							} else if (emailId.getCellType() == 0) {

								quantityAlert = "<li> row" + (rowCount + 1) + " EmailId CELL  Should be text. " + "Excel file cannot be uploaded.";
								check = false;

								sb.append(" row- " + (rowCount + 1) + " : EmailId CELL Should be text. ");
								sb.append("\r\n");

							}

							if (checkData(quotHeader.getCustEmailId()).isEmpty() && location.equals("C0001")) {
								quantityAlert = "<li> row" + (rowCount + 1) + " :EmailId is empty. " + "Excel file cannot be uploaded.";
								check = false;

								sb.append(" row -" + (rowCount + 1) + " : EmailId is empty. ");
								sb.append("\r\n");
							} else if (!validateEmailcheck(checkData(quotHeader.getCustEmailId())).isEmpty()) {
								
								quantityAlert = "<li> row" + (rowCount + 1) + " : " + validateEmailcheck(checkData(quotHeader.getCustEmailId())) + " Email is Worng Format : More Then Email Added , Seperate " + "Excel file cannot be uploaded.";
								check = false;
								sb.append(" row -" + (rowCount + 1) + " Email id format is wrong. Please seperate using \",\" symbol" + "Excel file cannot be uploaded.");
								sb.append("\r\n");
							}else if (!validateEmail(checkData(quotHeader.getCustEmailId())).isEmpty()) {
								
								quantityAlert = "<li> row" + (rowCount + 1) + " : " + validateEmail(checkData(quotHeader.getCustEmailId())) + " Wrong email Format. "
										+ "Excel file cannot be uploaded.";
								check = false;

								sb.append(" row -" + (rowCount + 1) + " : EmailId is empty. ");
								sb.append("\r\n");
							}
						}

						Cell woNo = row.getCell(103);////WO non mandatory////
						if (woNo == null) {
							quotHeader.setWoNo("");
						} else if (woNo.getCellType() == 1) {
							quotHeader.setWoNo(woNo.getStringCellValue());
						} else if (woNo.getCellType() == 0) {
							quotHeader.setWoNo(woNo.getNumericCellValue()+"");
						} else {
							quotHeader.setWoNo("");
						}
						
						
						List<String> allowedSpecialConditions = Arrays.asList( "OOG", "BREAKBULK", "CASHEW", "SPECIAL RATE", "MUNTAJAT CARGO", 
							    "HELIUM TANKS", "LPG TANKS", "T/S", "CAR", "FLEXI GENERAL", "MESSAID CARGO", "T/S HAZ", "T/S REEFER", "OOG SPECIAL", "GWADAR", 
							    "WET BLUE SHIPMENTS", "MIXED IMCO", "REEFER+OOG", "JV TBL", "PALLET WIDE", "QATALUM CARGO", "REEFER SPECIAL RATE", 
							    "T/S ON CUSTOMER ACCOUNT", "BITUTAINER", "BOROUGE",  "T/S REEFER AND IMCO", "ANIMAL FEED", "LUMPSUM", "IKEA BIZ", 
							    "T/S ON CUSTOMER ACCOUNT AND T/S CARGO",  "T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO",  "T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO", 
							    "T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO", "T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO", 
							    "T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO",  "T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL", "T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"
							);
						
						
						Cell specialcondition = row.getCell(104); // SPECIAL CONDITIONS
						String specialConditionValue = "";

						if (specialcondition == null) {
						    specialConditionValue = "";
						} else if (specialcondition.getCellType() == 1) {
						    specialConditionValue = specialcondition.getStringCellValue().trim();
						} else if (specialcondition.getCellType() == 0) {
						    specialConditionValue = String.valueOf(specialcondition.getNumericCellValue()).trim();
						} else {
						    specialConditionValue = "";
						}

						quotHeader.setContainerType(specialConditionValue);

						if (allowedSpecialConditions.contains(specialConditionValue)) {
						    quotHeader.setContainerType(specialConditionValue);
						} else if (specialConditionValue.equals("")) {
						    quotHeader.setContainerType("");
						} else {
						    quantityAlert = "<li> row " + (rowCount + 1) + " : '" + specialConditionValue + "' SPECIAL CONDITIONS not available in the system. Excel file cannot be uploaded.</li>";
						    check = false;
						    sb.append("Row " + (rowCount + 1) + " : SPECIAL CONDITIONS not available in the system. Excel file cannot be uploaded.");
						    sb.append("\r\n");
						}
						
						
						map = new HashMap();
						map.put("Type", "TANK SURCHARGE");
						
						cell = row.getCell(105);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TANK SURCHARGE-M20 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " TANK SURCHARGE-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
								
						
						cell = row.getCell(106);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TANK SURCHARGE-M40 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " TANK SURCHARGE-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(107);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("M45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TANK SURCHARGE-M45 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " TANK SURCHARGE-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(108);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D20", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TANK SURCHARGE-D20 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " TANK SURCHARGE-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						
						cell = row.getCell(109);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D40", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TANK SURCHARGE-D40 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " TANK SURCHARGE-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(110);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else if (cell.getCellType() == 1) {
							map.put("D45", cell.getStringCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TANK SURCHARGE-D45 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " TANK SURCHARGE-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						
				        
						if (checkData(String.valueOf(map.get("M20"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("M40"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("M45"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D20"))).equalsIgnoreCase("NIL")
								|| checkData(String.valueOf(map.get("D40"))).equalsIgnoreCase("NIL") || checkData(String.valueOf(map.get("D45"))).equalsIgnoreCase("NIL")) {
							map.put("nilvalues", "NIL");
						} else {
							map.put("nilvalues", "");
						}
						handson.add(map);
						
						
						
						
						
						if (!checkData(quotHeader.getSector()).isEmpty()) {
							String seexisr = objQuotationDAO.getcheckportisexists(quotHeader.getSector(), quotHeader.getPol());
							if ("".equals(seexisr)) {
								quantityAlert = "<li> row " + (rowCount + 1) + " : " + quotHeader.getPol() + " POL is not available  under sector "
										+ quotHeader.getSector() + " Excel file cannot be uploaded.";
								check = false;

								sb.append("row -" + (rowCount + 1) + " : " + quotHeader.getPol() + " POL is not available  under sector "
										+ quotHeader.getSector());
								sb.append("\r\n");

							}
						}

						if(checkData(quotHeader.getSector()).isEmpty() && !userDetails.getCompanyCode().equals("C0001")){
							quantityAlert = " Sector is empty . " + "Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + ": Sector is empty .");
							sb.append("\r\n");
							check = false;
						}
						
						if (!checkData(quotHeader.getSector()).isEmpty()) {
							String seexisr = objQuotationDAO.getcheckportisexists(quotHeader.getSector(), quotHeader.getPod());
							if ("".equals(seexisr)) {
								quantityAlert = "<li> row " + (rowCount + 1) + " : " + quotHeader.getPod() + " POD is not available  under sector "
										+ quotHeader.getSector() + " Excel file cannot be uploaded.";
								check = false;

								sb.append("row -" + (rowCount + 1) + " : " + quotHeader.getPod() + " POD is not available  under sector "
										+ quotHeader.getSector() + " Excel file cannot be uploaded.");
								sb.append("\r\n");

							}
						}
						
						if(!checkData(quotHeader.getTermsofshipment()).equals("FI/FO") && !checkData(quotHeader.getTermsofshipment()).equals("FIFO") && !checkData(quotHeader.getTermsofshipment()).equals("CY/FO") && !checkData(quotHeader.getTermsofshipment()).equals("FI/CY")
								&& !checkData(quotHeader.getTermsofshipment()).equals("FI/HK") && !checkData(quotHeader.getTermsofshipment()).equals("HK/FO")
								&& !checkData(quotHeader.getTermsofshipment()).equals("HK/CY") && !checkData(quotHeader.getTermsofshipment()).equals("CY/HK") && !checkData(quotHeader.getTermsofshipment()).equals("CY/CY")
							&& !checkData(quotHeader.getTermsofshipment()).equals("FI/TK")  && !checkData(quotHeader.getTermsofshipment()).equals("TK/FO") && !checkData(quotHeader.getTermsofshipment()).equals("TK/CY") 
								&& !checkData(quotHeader.getTermsofshipment()).equals("HK/TK") && !checkData(quotHeader.getTermsofshipment()).equals("TK/HK")
								&& !checkData(quotHeader.getTermsofshipment()).equals("CY/TK")) {

							quantityAlert = "<li> row- " + (rowCount + 1) + " : TERM OF SHIPMENT Wrong .Please upload correct Shipment Terms . " + "Excel file cannot be uploaded.";

							sb.append(" row -" + (rowCount + 1) + " : TERM OF SHIPMENT Wrong .Please upload correct Shipment Terms ");
							sb.append("\r\n");
						}
						if(checkData(quotHeader.getTermsofshipment()).equals("FI/FO")){
							quotHeader.setTermsofshipment("FIFO");
						}
						
						boolean quoboo = objQuotationDAO.getcheckQuotationTypeexists(quotHeader.getQuotationType());
						if (!quoboo) {
							quantityAlert = "<li> row " + (rowCount + 1) + " :Quotation Type is not available " + "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row -" + (rowCount + 1) + " : Quotation Type is not available ");
							sb.append("\r\n");

						}
						
						
						
						if(checkData(quotHeader.getQuotationType()).equalsIgnoreCase("ONEOFF")
								&&  (checkData(quotHeader.getVessel()).isEmpty() ||  checkData(quotHeader.getVoyage()).isEmpty())){
							quantityAlert =   " Add voyage and vessel for ONEOFF Quot Type . Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : "+ quotHeader.getVessel() + "Add voyage and vessel for ONEOFF Quot Type.");
							sb.append("\r\n");
						}
						
						if (quotHeader.getSector().equals("SPM") && d20 == 0.0 && d40 == 0.0 && d45 == 0.0 && m20 == 0.0 && m40 == 0.0 && m45 == 0.0) {
                            quantityAlert = "ETS charges is Empty. ETS Surcharge Mandatory for all SPM Sectors. Excel file cannot be uploaded.";
						    sb.append(" row- ").append(rowCount + 1).append(" ETS charges is Empty. ETS Surcharge Mandatory for all SPM Sectors. Excel file cannot be uploaded.") .append("\r\n");
						}
						
						quotHeader.setDataOfIssue(formatter.format(new Date()));
						List detaillist = new ArrayList();
						QuotationBean details = new QuotationBean();
						HashMap map1 = new HashMap();
						map1.put("pol", quotHeader.getPol());
						map1.put("pod", quotHeader.getPod());
						map1.put("service", quotHeader.getSector());
						map1.put("subValidfroms", quotHeader.getValidFrom());
						map1.put("subValidTos", quotHeader.getValidTo());
						map1.put("subValidfrom", quotHeader.getValidFrom());
						map1.put("subValidTo", quotHeader.getValidTo());
						map1.put("payer", quotHeader.getPayerCode());
						map1.put("termsofshipment", quotHeader.getTermsofshipment());
						map1.put("remarks", quotHeader.getRemarks());
						map1.put("handson", handson);
						map1.put("trans", false);
						detaillist.add(map1);
						ArrayList chargesdlist = new ArrayList();
						HashMap mapchardtl = new HashMap();
						mapchardtl.put("chargesDetails", detaillist);
						chargesdlist.add(mapchardtl);

						ArrayList chargeslist = new ArrayList();
						HashMap mapchar = new HashMap();
						mapchar.put("charges", chargesdlist);
						chargeslist.add(mapchar);

						quotHeader.setCharges(chargesdlist);
						quotHeader.setModeofcrr("UN");
						
						// SFS RATE (F3895): refuse a row filed below the customer's floor.
						List<SfsRateViolationBean> sfsViolations = objSfsRateService.checkFloor(quotHeader.getMloCode(), quotHeader.getPol(),
								checkData(quotHeader.getPod()), checkData(quotHeader.getSector()), quotHeader.getValidFrom(), quotHeader.getValidTo(), handson, rowCount + 1);
						if (!sfsViolations.isEmpty()) {
							check = false;
							quantityAlert = "Rates are below the SFS rate filed for this customer. Excel file cannot be uploaded.";
							for (SfsRateViolationBean sfsViolation : sfsViolations) {
								sb.append("row -").append(rowCount + 1).append(" : ").append(sfsViolation.getReason());
								sb.append("\r\n");
							}
						}

						int ratecount = 0;
						if (!location.equals("C0001")) {
							ratecount = objCustomerRateReqDAO.comparisionRatecustomerCharges(handson, quotHeader.getValidFrom(), quotHeader.getValidTo(), quotHeader.getPol(),
									checkData(quotHeader.getPod()), quotHeader.getMloCode(), checkData(String.valueOf(quotHeader.getSector())));
							if(ratecount == 0){
								quotHeader.setCustEmailId("appsupport@marsaocean.com") ;
							}
						}
						if (!location.equals("C0001") && ratecount > 0) {
							map1.put("status", "ACCEPTED");
							map1.put("autoapprove", "Y");
							map1.put("reqStatus", "WAITING");
						} else {
							map1.put("status", "WAITING");
							map1.put("autoapprove", "N");
							map1.put("reqStatus", "WAITING");
						}
						
						// System.out.println(quantityAlert);
						if (quantityAlert == null || quantityAlert.isEmpty()) {
							String count = "";

							System.out.println(location);
							if (!location.equals("C0001")) {
								count = objQuotationDAO.SINOldQuotation(quotHeader.getValidFrom(), quotHeader.getRemarks(), quotHeader.getTermsofshipment(), quotHeader.getPol(),
										quotHeader.getPod(), quotHeader.getPayerCode(), quotHeader.getMloCode(), quotHeader.getQuotationType(), null, quotHeader.getVessel(),
										quotHeader.getVoyage(), quotHeader.getSector(), quotHeader.getValidFrom(), quotHeader.getValidTo(), "N", false);
							}
							
							if(quotHeader.getWoNo()!=null && !quotHeader.getWoNo().isEmpty()) {
								quotHeader.setLocation(location);
								quotHeader.setText(count+"~"+location+"~"+rowCount+"~"+ratecount);
								headerWOList.add(quotHeader);	
							}else if( quotHeader.getSector()!=null && (quotHeader.getSector().matches("STS|SPM") && quotHeader.getMloCode().equals("C00234")) ){
								quotHeader.setLocation(location);
								quotHeader.setText(count+"~"+location+"~"+rowCount+"~"+ratecount);
								headerhapSpmStsSamePOLList.add(quotHeader);	
							}else {
								headerList.add(quotHeader);
								crrCreate(quotHeader, sb, count, location, rowCount, ratecount, request);
							}
						} else {
							sb.append(" ------------------------------------------- ");
							sb.append("\r\n");
						}

					}
				}

			}
			
			/////iterate and group the port pairs/////
			String wono="";
			for(int j=0;j<headerWOList.size();j++) {
				QuotationBean quotHeader1= (QuotationBean) headerWOList.get(j);
				for(int i=headerWOList.size()-1;i>=0;i--) {
					QuotationBean quotHeader2= (QuotationBean) headerWOList.get(i);
					if(quotHeader1.getWoNo().equals(quotHeader2.getWoNo()) && quotHeader1.getMloCode().equals(quotHeader2.getMloCode()) && quotHeader1.getPayerCode().equals(quotHeader2.getPayerCode()) 
							&& quotHeader1.getQuotationType().equals(quotHeader2.getQuotationType()) && quotHeader1.getSector().equals(quotHeader2.getSector()) 
							&& quotHeader1.getTermsofshipment().equals(quotHeader2.getTermsofshipment()) && i!=j ) {
						HashMap map1 = (HashMap)quotHeader1.getCharges().get(0);
						HashMap map2 = (HashMap)quotHeader2.getCharges().get(0);
						ArrayList chargesDetails = (ArrayList) map1.get("chargesDetails");
						ArrayList chargesDetails2 = (ArrayList) map2.get("chargesDetails");
						for (int k = 0; k < chargesDetails2.size(); k++) {
							HashMap objchargesDetails = (HashMap) chargesDetails2.get(k);
							chargesDetails.add(objchargesDetails);
						}
						headerWOList.remove(i);
					}
				}
			}
			
			for(int j=0;j<headerhapSpmStsSamePOLList.size();j++) {
				QuotationBean quotHeader1= (QuotationBean) headerhapSpmStsSamePOLList.get(j);
				for(int i=headerhapSpmStsSamePOLList.size()-1;i>=0;i--) {
					QuotationBean quotHeader2= (QuotationBean) headerhapSpmStsSamePOLList.get(i);
					if( quotHeader1.getPol().equals(quotHeader2.getPol()) && quotHeader1.getMloCode().equals(quotHeader2.getMloCode()) && quotHeader1.getPayerCode().equals(quotHeader2.getPayerCode()) 
							&& quotHeader1.getQuotationType().equals(quotHeader2.getQuotationType()) && quotHeader1.getSector().equals(quotHeader2.getSector()) 
							&& quotHeader1.getTermsofshipment().equals(quotHeader2.getTermsofshipment()) && i!=j ) {
						HashMap map1 = (HashMap)quotHeader1.getCharges().get(0);
						HashMap map2 = (HashMap)quotHeader2.getCharges().get(0);
						ArrayList chargesDetails = (ArrayList) map1.get("chargesDetails");
						ArrayList chargesDetails2 = (ArrayList) map2.get("chargesDetails");
						for (int k = 0; k < chargesDetails2.size(); k++) {
							HashMap objchargesDetails = (HashMap) chargesDetails2.get(k);
							chargesDetails.add(objchargesDetails);
						}
						headerhapSpmStsSamePOLList.remove(i);
					}
				}
			}
			/////iterate end///
			
			
			////same wo CRR insert/////
			for(int j=0;j<headerWOList.size();j++) {
				QuotationBean quotHeader1= (QuotationBean) headerWOList.get(j);
				crrCreate(quotHeader1, sb, quotHeader1.getText().split("~")[0], quotHeader1.getText().split("~")[1], Integer.parseInt(quotHeader1.getText().split("~")[2]), Integer.parseInt(quotHeader1.getText().split("~")[3]), request);
			}
			
			for(int j=0;j<headerhapSpmStsSamePOLList.size();j++) {
				QuotationBean quotHeader1= (QuotationBean) headerhapSpmStsSamePOLList.get(j);
				crrCreate(quotHeader1, sb, quotHeader1.getText().split("~")[0], quotHeader1.getText().split("~")[1], Integer.parseInt(quotHeader1.getText().split("~")[2]), Integer.parseInt(quotHeader1.getText().split("~")[3]), request);
			}
			
			alertMsg = sb.toString();
			
			DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

			String filepath = ConfigurationProps.slotMessageFilesPath+ "/CRRNewUpload";
			String path = filepath +"/" + FILE_DATE_FORMAT.format(new Date()) + "_" + file.getOriginalFilename();
			String l_str_file_out = filepath + "/" + FILE_DATE_FORMAT.format(new Date()) + "_bulkuploadresultNew.txt";
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			 FileOutputStream fos = new FileOutputStream(convFile);
			 fos.write(file.getBytes());
			 fos.close();
			 writeExcel(alertMsg,l_str_file_out);
			
		} catch (Exception e) {
			e.printStackTrace();
			alertMsg = alertMsg+ " Please check error:"+ e.getMessage();
		}
		
		return alertMsg;
	}
	
	private String validateEmailcheck(String checkData) {
		String emailicheck = "";

		String str = "@#!";
		String specialCharacters = "[" + "-/#!*$%^&'_+={}():;" + "]+";
		Pattern pattern = Pattern.compile(specialCharacters);
		Matcher matcher = pattern.matcher(checkData);
		if (matcher.find()) {
			emailicheck = "Invalid email format: the email address contains disallowed characters.";
		} else {
			emailicheck = "";
		}

		return emailicheck;
	}
	


	public String validateEmail(String email) {
		String emailicheck = "";
		String regex = "^(.+)@(.+)$";
		Pattern pattern = Pattern.compile(regex);
		String[] e = email.split(",");
		for (int i = 0; i < e.length; i++) {
			Matcher matcher = pattern.matcher(email);
			System.out.println(email + " : " + matcher.matches());
			if (matcher.matches() == false) {
				return email;
			}
		}
		return emailicheck;
	}

	private void writeExcel(String alert, String l_str_file_out) {

		FileOutputStream fileOut = null;

		try {
			File file = new File(l_str_file_out);

			// if file doesnt exists, then create it
			if (!file.exists()) {
				file.createNewFile();
			}

			FileWriter fw = new FileWriter(file.getAbsoluteFile());
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write(alert);
			bw.close();

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				// fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}

	@Override
	public String checkpayerinrateReq(String quotation, int qppid) {
		// TODO Auto-generated method stub
		return objCustomerRateReqDAO.checkpayerinrateReq(quotation, qppid);
	}

	@Override
	public boolean sendBulkMail(String rateReq, String emailids, Email email, HttpServletRequest request) {

		boolean result = false;
		int index = 0;
		try {
			List<QuotationBean> list = getQuotationSummary(rateReq);
			String[] toEmailId = emailids.split(",");
			for (int e = 0; e < toEmailId.length; e++) {
				System.out.println(toEmailId[e]);
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String subject = "";
				int size = 0;
				String url = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/app/customerRateRequest/mailview?customerRate=" + rateReq;

				StringBuffer sb = new StringBuffer();
				sb.append("<html><body>");
				sb.append("<div>Dear Customer,</div><br><br>");

				sb.append("<div> Please check  Customer rate request. " + "</a></div><br><br>");
				sb.append("<table style='border-collapse: collapse;border: 1px solid black;    width: 100%;' border=\"1\">");
				sb.append("<tr style='background: rgb(211, 190, 214)'>");

				sb.append("<th style=\"border: 1px solid black;\" colspan=2>Quotation No</th>");
				sb.append("<th style=\"border: 1px solid black;\">Issue Date</th>");
				sb.append("<th style=\"border: 1px solid black;\" colspan=2>Customer</th>");
				sb.append("<th style=\"border: 1px solid black;\">Currency</th>");
				sb.append("<th style=\"border: 1px solid black;\">Quotation Type</th>");
				sb.append("<th style=\"border: 1px solid black;\">Vessel</th>");
				sb.append("<th style=\"border: 1px solid black;\">Voyage</th>");
				sb.append("</tr>");

				String mlocode = "";
				String issuedate = "";
				String companycode = "";

				for (QuotationBean bean : list) {
					mlocode = bean.getMlo();
					sb.append("<tr >");
					sb.append("<td style=\"border: 1px solid black;\" colspan=2><a href=" + url + ">" + checkData(bean.getQuotationNo()) + "</a></td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getDataOfIssue()) + "</td>");
					sb.append("<td style=\"border: 1px solid black;\" colspan=2>" + checkData(bean.getMloName()) + "<br>" + checkData(bean.getAddress()) + "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getCurrencyCode()) + "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getQuotationType().toUpperCase()) + "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getVessel()) + "</td>");
					sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getVoyage()) + "</td>");
					sb.append("</tr>");

					for (int i = 0; i < bean.getCharges().size(); i++) {

						QuotationBean chargedetails = (QuotationBean) bean.getCharges().get(i);
						for (int c = 0; c < chargedetails.getChargesDetails().size(); c++) {
							if (c > 0) {
								sb.append("<tr>");
								sb.append("<td colspan=9 style=\"padding-top: 30px;padding-bottom: 10px;\"></td>");
								sb.append("</tr>");
							}
							QuotationBean details = (QuotationBean) chargedetails.getChargesDetails().get(c);

							sb.append("<tr style='border-top: 4px solid black; background: rgb(184, 200, 214)'>");
							sb.append("<th style=\"border: 1px solid black;\">Shipment Terms</th>");
							sb.append("<th style=\"border: 1px solid black;\">SECTOR</th>");
							sb.append("<th style=\"border: 1px solid black;\">FROM PORT</th>");
							sb.append("<th style=\"border: 1px solid black;\">TO PORT</th>");
							sb.append("<th style=\"border: 1px solid black;\">PAYER</th>");
							sb.append("<th style=\"border: 1px solid black;\">VALID FROM</th>");
							sb.append("<th style=\"border: 1px solid black;\">VALID TILL</th>");
							sb.append("<th style=\"border: 1px solid black;\">REMARKS</th>");
							if (checkData(toEmailId[e]).toLowerCase().contains("simatech.com")) {
								sb.append("<th style=\"border: 1px solid black;\">ACTION</th>");
							} else {
								sb.append("<th style=\"border: 1px solid black;\"></th>");
							}
							sb.append("</tr>");

							if (!checkData(details.getSectorCode()).isEmpty()) {
								companycode = getServiceCompanyCode(details.getSectorCode());
							} else {
								companycode = "C0001";
							}
							System.out.println("companycode" + companycode);

							if (companycode.equals("C0001")) {
								subject = "Customer :" + checkData(bean.getMloName()) + " Issue Date :" + checkData(bean.getDataOfIssue()) + " Service :"
										+ checkData(details.getSectorName());
							} else {
								subject = " Issue Date :" + checkData(bean.getDataOfIssue()) + " POL :" + checkData(details.getPol()) + " POD :" + checkData(details.getPod());
							}

							issuedate = " Issue Date :" + checkData(bean.getDataOfIssue());
							size = chargedetails.getChargesDetails().size();

							String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
									+ "/app/customerRateRequest/acceptorreject?customerRate=" + rateReq + "&customerStatus=A&portpairid=" + details.getQpp_id();
							String url2 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort()
									+ "/app/customerRateRequest/acceptorreject?customerRate=" + rateReq + "&customerStatus=R&portpairid=" + details.getQpp_id();

							sb.append("<tr>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getTermsofshipment()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getSectorName()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getPol()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getPod()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getPayerName()) + "" + checkData(details.getAddress()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getValidFrom()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getValidTill()) + "</td>");
							sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getRemarks()) + "</td>");
							if (checkData(toEmailId[e]).toLowerCase().contains("simatech.com")) {
								if (checkData(details.getReqStatus()).equals("WAITING")) {
									sb.append("<td style=\"border: 1px solid black;\">");
									sb.append("<a href="
											+ url1
											+ "> <button style=\"background-color: #4CAF50;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
											+ "  display: inline-block;    font-size: 12px;    margin: 9px 32px;    cursor: pointer;\" type=\"button\" >Accept </button></a>");
									sb.append("<a href="
											+ url2
											+ "><button style=\"background-color: #AF4C6C;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
											+ "  display: inline-block;    font-size: 12px;    margin: 9px 32px;    cursor: pointer;\" type=\"button\" > Reject </button></a>");
									sb.append("</td>");
								} else {
									sb.append("<td style=\"border: 1px solid black;\">");
									sb.append(details.getReqStatus());
									sb.append("</td>");
								}
							} else {
								sb.append("<td style=\"border: 1px solid black;\">");
								sb.append("</td>");
							}

							sb.append("</tr>");

							sb.append("<tr  style='background: rgb(230, 206, 221)'>");

							sb.append("<th style=\"border: 1px solid black;\" colspan=3>TYPE OF CHARGES	</th>");
							sb.append("<th style=\"border: 1px solid black;\">M20</th>");
							sb.append("<th style=\"border: 1px solid black;\">M40</th>");
							sb.append("<th style=\"border: 1px solid black;\">M45</th>");
							sb.append("<th style=\"border: 1px solid black;\">D20</th>");
							sb.append("<th style=\"border: 1px solid black;\">D40</th>");
							sb.append("<th style=\"border: 1px solid black;\">D45</th>");
							sb.append("</tr>");

							System.out.println(details.getHandson());

							for (int h = 0; h < details.getHandson().size(); h++) {

								HashMap map = (HashMap) details.getHandson().get(h);
								sb.append("<tr>");
								sb.append("<td style=\"border: 1px solid black;\" colspan=3>" + map.get("Type") + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("M20") + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("M40") + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("M45") + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("D20") + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("D40") + "</td>");
								sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("D45") + "</td>");

							}

						}

					}

				}
				String url1 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/app/customerRateRequest/acceptorreject?customerRate="
						+ rateReq + "&customerStatus=A&portpairid=0";
				String url2 = request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/app/customerRateRequest/acceptorreject?customerRate="
						+ rateReq + "&customerStatus=R&portpairid=0";

				sb.append("</table><br><br><br><br>");
				if (checkData(toEmailId[e]).toLowerCase().contains("simatech.com")) {
					sb.append("<div ><center>");
					sb.append("<a href="
							+ url1
							+ "> <button style=\"background-color: #4CAF50;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
							+ "  display: inline-block;    font-size: 16px;    margin: 4px 2px;    cursor: pointer;\" type=\"button\" >Accept </button></a>");
					sb.append("<a href="
							+ url2
							+ "><button style=\"background-color: #4CAF81;    border: none;    color: white;    padding: 15px 32px;    text-align: center;    text-decoration: none;  "
							+ "  display: inline-block;    font-size: 16px;    margin: 4px 2px;    cursor: pointer;\" type=\"button\" > Reject </button></a>");

					sb.append("</center></div>");
				}
				sb.append("</body></html>");

				String location = userDetails.getCompanyCode();
				if (size == 1) {
					location = companycode;
				}
				String customeremail = userDetails.getEmail();
				System.out.println(customeremail);

				email.setBodyHtml(sb.toString());
				if (checkData(customeremail).isEmpty()) {
					customeremail = "support@paragondynamics.in";
				}
				String[] se = new String[1];
				se[0] = toEmailId[e];
				String from = customeremail;
				email.setFromEmailAddress(from);
				email.setToEmailAddress(se);
				if (size == 1) {
					email.setSubject("Customer Rate Req ." + subject);
				} else {
					email.setSubject("Rate RequestBy :" + userDetails.getUsername() + ".");
					if (location.equals("C0001")) {
						email.setSubject("Customer Rate Req ." + issuedate + ".");
					}
				}

				MailUtility.sendMail(email, "");
				objCustomerRateReqDAO.insertMailLog(email.getSubject(), email.getFromEmailAddress(), emailids);

			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			TransModuleMailFormat.sendErrorMailCRR(e.getMessage());
		}
		return result;
	}

	@Override
	public String SINOldQuotation(String quotation, int qppid) {
		// TODO objCustomerRateReqDAO-generated method stub
		return objCustomerRateReqDAO.SINOldQuotation(quotation, qppid);
	}
	
		@Override
	public String SINQuotationPayer(String quotation, int qppid) {
		// TODO objCustomerRateReqDAO-generated method stub
		return objCustomerRateReqDAO.SINQuotationPayer(quotation, qppid);
	}
	@Override
	public QuotationResultBean checkDuplicatQuot(QuotationBean lQuotationBean){
		QuotationResultBean bean=new QuotationResultBean();
		try{
		ArrayList tableData = lQuotationBean.getCharges();
		String alert="";
		for (int i = 0; i < tableData.size(); i++) {
			HashMap map = (HashMap) tableData.get(i);
			ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
			QuotationPortPairBean portpair = new QuotationPortPairBean();
			for (int j = 0; j < chargesDetails.size(); j++) {
				
			
				int k = j;			   
				HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
				ArrayList handsonData = (ArrayList) objchargesDetails.get("handson"); 	 
				if(checkData((String) objchargesDetails.get("autoapprove")).equals("Y")){
					
					String isTrans =(Boolean) objchargesDetails.get("trans")? "Y" : "N";
					alert= objQuotationDAO.SINOldQuotation(checkData((String) objchargesDetails.get("subValidTo")),
				 			checkData(String.valueOf(objchargesDetails.get("remarks"))),
				 			checkData((String) objchargesDetails.get("termsofshipment")),checkData((String) objchargesDetails.get("pol")),
				 					checkData((String) objchargesDetails.get("pod")),checkData((String) objchargesDetails.get("payer"))
				 			,lQuotationBean.getMloCode(),lQuotationBean.getQuotationType(),lQuotationBean.getQuotationNo(),
				 			lQuotationBean.getVessel(),lQuotationBean.getVoyage(),(String) objchargesDetails.get("service"),checkData((String) objchargesDetails.get("subValidfrom")),
				 			checkData((String) objchargesDetails.get("subValidTo")),isTrans,lQuotationBean.isAllinrate());
			 
				
					
				}
			 
				}
			}
		bean.setSuccess(true);
		if(alert!=null && !alert.isEmpty()){
			bean.setSuccess(false);
			bean.setMessage(alert);
		}
		}catch(Exception e){
			bean.setSuccess(false);
			bean.setMessage(e.getMessage());
		}
		return bean;
	
	}
	
	@Override
	public QuotationResultBean checkPayerQuot(QuotationBean lQuotationBean){
		QuotationResultBean bean=new QuotationResultBean();
		try{
		ArrayList tableData = lQuotationBean.getCharges();
		String alert="";
		for (int i = 0; i < tableData.size(); i++) {
			HashMap map = (HashMap) tableData.get(i);
			ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
			QuotationPortPairBean portpair = new QuotationPortPairBean();
			for (int j = 0; j < chargesDetails.size(); j++) {
				
			
				int k = j;			   
				HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
				ArrayList handsonData = (ArrayList) objchargesDetails.get("handson"); 	 
			 
					
					String isTrans =(Boolean) objchargesDetails.get("trans")? "Y" : "N";
					alert= objQuotationDAO.SINPayerQuotation(checkData((String) objchargesDetails.get("subValidTo")),
				 			checkData(String.valueOf(objchargesDetails.get("remarks"))),
				 			checkData((String) objchargesDetails.get("termsofshipment")),checkData((String) objchargesDetails.get("pol")),
				 					checkData((String) objchargesDetails.get("pod")),checkData((String) objchargesDetails.get("payer"))
				 			,lQuotationBean.getMloCode(),lQuotationBean.getQuotationType(),lQuotationBean.getQuotationNo(),
				 			lQuotationBean.getVessel(),lQuotationBean.getVoyage(),(String) objchargesDetails.get("service"),checkData((String) objchargesDetails.get("subValidfrom")),
				 			checkData((String) objchargesDetails.get("subValidTo")),isTrans,lQuotationBean.isAllinrate());
			 
				
					
				 
			 
				}
			}
		bean.setSuccess(true);
		if(alert!=null && !alert.isEmpty()){
			bean.setSuccess(false);
			bean.setMessage(alert);
		}
		}catch(Exception e){
			bean.setSuccess(false);
			bean.setMessage(e.getMessage());
		}
		return bean;
	
	}

	@Override
	public void updateRemarks(List<QuotationBean> list) {
	 objCustomerRateReqDAO.updateRemarks(list);
		
	}
	

	@Override
	public boolean getCustCategory(String customer) {
		return objCustomerRateReqDAO.getCustCategory(customer);
	}


	@Override
	public int getcentralizedmlo(String mloCode) {
		// TODO Auto-generated method stub
		return objCustomerRateReqDAO.getcentralizedmlo(mloCode);
	}


	@Override
	public int getcentralizedUser(String userId) {
		// TODO Auto-generated method stub
		return objCustomerRateReqDAO.getcentralizedUser(userId);
	}
	
	public synchronized void crrCreate (QuotationBean quotHeader,StringBuffer sb,String count,String location,int rowCount,int ratecount, HttpServletRequest request) {
		try {
			if (count.isEmpty() && !location.equals("C0001")) {
				List<QuotationBean> crrquot = new ArrayList<>();
				crrquot = objCustomerRateReqDAO.saveCustomerRateReqHeader(quotHeader);
				quotHeader.setOldQuotationNo(crrquot.get(0).getQuotationNo());
				String ratereq = crrquot.get(0).getQuotationNo();
				System.out.println(crrquot.get(0).getQuotationNo());
				sb.append(" row- " + (rowCount + 1) + " : " + ratereq + "  Rate Req created");
				sb.append("\r\n");
				count = objQuotationDAO.SINPayerQuotation(quotHeader.getValidFrom(), quotHeader.getRemarks(), quotHeader.getTermsofshipment(), quotHeader.getPol(),
						quotHeader.getPod(), quotHeader.getPayerCode(), quotHeader.getMloCode(), quotHeader.getQuotationType(), null, quotHeader.getVessel(),
						quotHeader.getVoyage(), quotHeader.getSector(), quotHeader.getValidFrom(), quotHeader.getValidTo(), "N", false);

				if (!count.isEmpty()) {
					if (quotHeader.getQuotationType().equals("ONGOING")) {
						String a1[] = count.split("  ");
						String quotde = a1[0];
						String spq[] = quotde.split("-");
						String htmldata = objQuotationDAO.ofRateComparision(spq[1], Integer.parseInt(spq[0]), quotHeader.getOldQuotationNo(), 1);
						count = spq[1] + " " + a1[1];
					}
					sb.append(" row- " + (rowCount + 1) + " : " + count);
					sb.append("\r\n");
					sb.append(" ------------------------------------------- ");
				}

				String html = crrquot.get(0).getCompareRQ();
				System.out.println("---html---" + html);
				if (html != null && !html.isEmpty()) {
					try {
						rateRequestMail(html);
					} catch (Exception e) {
						e.printStackTrace();
					}
				}

				if (ratecount > 0) {
					List<QuotationBean> quot = new ArrayList<>();
					quot = objCustomerRateReqDAO.saveQuotationHeader(quotHeader);
					String quotation = quot.get(0).getQuotationNo();
					sb.append(" row- " + (rowCount + 1) + " : " + quotation + "  Quotation created");
					sb.append("\r\n");
					sb.append(" ------------------------------------------- ");
				} else {
					Email email = new Email();
					updatedRequest(quotHeader, email, request);
					try {
						MailUtility.sendMail(email, "");
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
				sb.append("\r\n");
			} else if (count.isEmpty() && location.equals("C0001")) {
				List<QuotationBean> crrquot = new ArrayList<>();
				crrquot = objCustomerRateReqDAO.saveCustomerRateReqHeader(quotHeader);
				quotHeader.setOldQuotationNo(crrquot.get(0).getQuotationNo());
				String ratereq = crrquot.get(0).getQuotationNo();

				String html = crrquot.get(0).getCompareRQ();
				System.out.println("---html---" + html);
				if (html != null && !html.isEmpty()) {
					try {
						rateRequestMail(html);
					} catch (Exception e) {

					}
				}

				sb.append(" row- " + (rowCount + 1) + " : " + ratereq + "  Rate Req created");
				sb.append("\r\n");
				sb.append(" ------------------------------------------- ");
				Email email = new Email();
				updatedRequest(quotHeader, email, request);
				try {
					MailUtility.sendMail(email, "");
				} catch (Exception e) {
					e.printStackTrace();
				}

			} else {
				sb.append(" row- " + (rowCount + 1) + " : " + count);
				sb.append("\r\n");
				sb.append(" ------------------------------------------- ");

				sb.append("\r\n");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
		
	}


	@Override
	public CustomerRateReqBean getValidDateRange(String voyageCode,String pol) {
		// TODO Auto-generated method stub
		return objCustomerRateReqDAO.getValidDateRange(voyageCode,pol);
	}


	@Override
	public CustomerRateReqBean getSector(String voyage) {
		// TODO Auto-generated method stub
		return objCustomerRateReqDAO.getSector(voyage);
	}
	
	@Override
	public QuotationResultBean checkDuplicateCRR(QuotationBean lQuotationBean) {
	    QuotationResultBean bean = new QuotationResultBean();
	    bean.setSuccess(true);
	    try {
	        ArrayList tableData = lQuotationBean.getCharges();
	        for (int i = 0; i < tableData.size(); i++) {
	            HashMap map = (HashMap) tableData.get(i);
	            ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
	            for (int j = 0; j < chargesDetails.size(); j++) {
	                HashMap objDetails = (HashMap) chargesDetails.get(j);
	                
	                // Call the DAO check
	                String alert = objQuotationDAO.checkDuplicateCRR(lQuotationBean, objDetails);
	                
	                if (alert != null && !alert.isEmpty()) {
	                    bean.setSuccess(false);
	                    bean.setMessage(alert);
	                    return bean; // Return immediately on first duplicate found
	                }
	            }
	        }
	    } catch (Exception e) {
	        bean.setSuccess(false);
	        bean.setMessage("Error in duplicate check: " + e.getMessage());
	    }
	    return bean;
	}

}