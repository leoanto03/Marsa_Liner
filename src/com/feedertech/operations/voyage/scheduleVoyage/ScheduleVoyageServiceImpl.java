package com.feedertech.operations.voyage.scheduleVoyage;

import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.stream.Collectors;

import javax.imageio.ImageIO;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.servlet.http.HttpServletRequest;

import org.apache.commons.io.IOUtils;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFClientAnchor;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFPatriarch;
import org.apache.poi.hssf.usermodel.HSSFPicture;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.format.CellDateFormatter;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Picture;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.util.RegionUtil;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.mis.balanceToLoadReport.BalanceToLoadReportResultBean;
import com.google.common.base.CharMatcher;

@Service
public class ScheduleVoyageServiceImpl implements ScheduleVoyageService {

	@Autowired
	private ScheduleVoyageDAO scheduleVoyageDAO;

	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Override
	public List<VoyageScheduleDtlBean> getScheduleVoyageList(String voyageId, String formCode) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return scheduleVoyageDAO.getScheduleVoyageList(voyageId, formCode, userDetails.getUserId());
	}
	
	
	@Override
	public List<SelectivityBean> getCycleList( String serviceList) throws Exception {
	    // Logic to handle user details if needed...
	    return scheduleVoyageDAO.getCycleList(serviceList);
	}
	
	
	@Override
	public List<VoyageScheduleDtlBean> getScheduleVoyageSearch(ScheduleVoyageResultBean scheduleVoyageResultBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return scheduleVoyageDAO.getScheduleVoyageSearch(scheduleVoyageResultBean, userDetails.getUserId());
	}
	

	@Override
	public List<VesselScheduleBean> getVesselList(String formCode) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return scheduleVoyageDAO.getVesselList(formCode, userDetails.getUserId());
	}

	@Override
	public List<VesselScheduleBean> getVesselListforIMR(String cycleCode) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return scheduleVoyageDAO.getVesselListforIMR(cycleCode, userDetails.getUserId());
	}
	
	@Override
	public List<VesselScheduleBean> getVessel(String formCode,String sectorId) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return scheduleVoyageDAO.getVessel(formCode, userDetails.getUserId(),sectorId);
	}
	
	@Override
	public List<SelectivityBean> getSectorList(String vesselCode, String companyCode) throws Exception {
		return scheduleVoyageDAO.getSectorList(vesselCode, companyCode);
	}

	@Override
	public List<VoyageScheduleDtlBean> getPortList(String sectorId) throws Exception {
		return scheduleVoyageDAO.getPortList(sectorId);
	}
	
	@Override
	public List<VoyageScheduleDtlBean> getPortList1(List<String> serviceCodes) throws Exception {
		return scheduleVoyageDAO.getPortList1(serviceCodes);
	}
	
	@Override
	public List<VoyageScheduleDtlBean> schedulemail(ScheduleVoyageResultBean scheduleVoyageResultBean,HttpServletRequest request) throws Exception {
		return scheduleVoyageDAO.schedulemail(scheduleVoyageResultBean,request);
	}

	@Override
	public void excelExport(ScheduleVoyageResultBean scheduleVoyageResultBean, String path,String imagePath) throws Exception {
		FileInputStream fileInput = new FileInputStream(path+"/scheduleVoyage.xls"); 
	       BufferedInputStream bufferInput = new BufferedInputStream(fileInput);            
	        POIFSFileSystem poiFileSystem = new POIFSFileSystem(bufferInput);  
		HSSFWorkbook workbook = new HSSFWorkbook();

		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style.setWrapText(true);
		Font font = workbook.createFont();
		font.setFontHeight((short) 350);
		font.setFontName("Arial");
		font.setColor(HSSFColor.GREEN.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 17);
		my_style.setFont(font);

		HSSFCellStyle style = workbook.createCellStyle();
		style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style.setBottomBorderColor(IndexedColors.BLACK.getIndex());
		style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		style.setAlignment(style.ALIGN_CENTER);
		style.setLocked(true);
		my_style.setWrapText(true);
		style.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
		style.setFillPattern(style.SOLID_FOREGROUND);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 300);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight((short) 25);
		font1.setFontHeightInPoints((short) 10);
		style.setFont(font1);
		
		
		
		HSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style2.setLocked(true);
		my_style.setWrapText(true);
		Font innerFont = workbook.createFont();
		innerFont.setFontHeight((short) 200);
		innerFont.setFontName("Arial");
		innerFont.setColor(HSSFColor.BLACK.index);
		innerFont.setFontHeightInPoints((short) 10);
		my_style2.setFont(innerFont);


		
		
		HSSFCellStyle my_style3 = (HSSFCellStyle) workbook.createCellStyle();

		// --- BORDER STYLE ---
		// First, define the style of the border (e.g., thin, thick)
		my_style3.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);

		// --- BORDER COLOR ---
		// Now, apply a color to the borders you just defined.
		// The object name for the darker green border is HSSFColor.GREEN.index
		my_style3.setTopBorderColor(HSSFColor.GREEN.index);
		my_style3.setBottomBorderColor(HSSFColor.GREEN.index);
		my_style3.setLeftBorderColor(HSSFColor.GREEN.index);
		my_style3.setRightBorderColor(HSSFColor.GREEN.index);

		// --- FILL COLOR ---
		// The object name for the light green background is HSSFColor.LIGHT_GREEN.index
		my_style3.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
		my_style3.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		// --- FONT STYLE ---
		// The object name for the dark blue text is HSSFColor.DARK_BLUE.index
		Font imageFont = workbook.createFont();
		imageFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
		imageFont.setColor(HSSFColor.DARK_BLUE.index);
		imageFont.setFontHeightInPoints((short) 12);
		imageFont.setFontName("Arial");
		my_style3.setFont(imageFont);

		// --- ALIGNMENT ---
		my_style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		
		HSSFCellStyle approvedStyle = workbook.createCellStyle();
		approvedStyle.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		approvedStyle.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		approvedStyle.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		approvedStyle.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setWrapText(true);
		approvedStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
		approvedStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		Font apFont = workbook.createFont();
		apFont.setFontHeight((short) 200);
		apFont.setFontName("Arial");
		apFont.setColor(HSSFColor.BLUE.index);
		apFont.setFontHeightInPoints((short) 10);
		approvedStyle.setFont(apFont);
		approvedStyle.setLocked(true);
		// Create a blank sheet
		HSSFSheet excelSheet = workbook.createSheet("scheduleVoyage");
		//excelSheet.protectSheet("556UUUTTTT");
		// set header
		
		String serviceCode= scheduleVoyageResultBean.getVesselScheduleList().getServiceCode();
		if ("IMR".equalsIgnoreCase(serviceCode)) {
		setExcelHeader(excelSheet, style);

		setExcelRows(excelSheet, scheduleVoyageResultBean, my_style2, my_style3,approvedStyle);

		setExcelMainHeader(excelSheet, my_style, scheduleVoyageResultBean,imagePath);
		
		}
		else {
			
			setExcelHeaderNormal(excelSheet, style);

			setExcelRowsNormal(excelSheet, scheduleVoyageResultBean, my_style2, my_style3,approvedStyle);

			setExcelMainHeaderNormal(excelSheet, my_style, scheduleVoyageResultBean,imagePath);
			
}
		
		
		excelSheet.setColumnWidth(0, 25 * 256);  // Column A
		excelSheet.setColumnWidth(8, 25 * 256);  
		
		for (int i = 0; i < 20; i++) {
			// 🔴 MODIFIED: Include column 1 in auto-sizing
			if (i != 0 && i != 8) { // Removed '|| i != 0' as 0 should also be auto-sized or explicitly set
			    excelSheet.setColumnWidth(i, 20 * 256);
			}
		}
	
		writeExcel(workbook, path);
	}
	@Override
	public List<String> toList(String csv) {
	    return Arrays.stream(csv.split(","))
	            .map(s -> s.replace("'", "").trim())
	            .filter(s -> !s.isEmpty())
	            .collect(Collectors.toList());
	}

	
	 
	///////////////////////////////////////////EXPORT EXCEL IMR//////////////////////////////////////////////////////////////
	@Override
	public void excelExportIMR(ScheduleVoyageResultBean scheduleVoyageResultBean, String path, String imagePath) throws Exception {

	    if (scheduleVoyageResultBean == null) {
	        return;
	    }


	    HSSFWorkbook workbook = new HSSFWorkbook();

	    HSSFCellStyle my_style = workbook.createCellStyle();
	    my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	    my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	    my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	    my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	    my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	    my_style.setAlignment(my_style.ALIGN_CENTER);
	    my_style.setFillForegroundColor(HSSFColor.WHITE.index);
	    my_style.setFillPattern(my_style.SOLID_FOREGROUND);
	    my_style.setWrapText(true);

	    Font font = workbook.createFont();
	    font.setFontHeight((short) 350);
	    font.setFontName("Arial");
	    font.setColor(HSSFColor.GREEN.index);
	    font.setBoldweight(Font.BOLDWEIGHT_BOLD);
	    font.setFontHeightInPoints((short) 17);
	    my_style.setFont(font);

	    HSSFCellStyle style = workbook.createCellStyle();
	    style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	    style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	    style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	    style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	    style.setBottomBorderColor(IndexedColors.BLACK.getIndex());
	    style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	    style.setAlignment(style.ALIGN_CENTER);
	    style.setLocked(true);
	    style.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
	    style.setFillPattern(style.SOLID_FOREGROUND);

	    Font font1 = workbook.createFont();
	    font1.setFontHeight((short) 300);
	    font1.setFontName("Arial");
	    font1.setColor(HSSFColor.BLACK.index);
	    font1.setBoldweight((short) 25);
	    font1.setFontHeightInPoints((short) 10);
	    style.setFont(font1);

	    HSSFCellStyle my_style2 = workbook.createCellStyle();
	    my_style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	    my_style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	    my_style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	    my_style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	    my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
	    my_style2.setLocked(true);

	    Font innerFont = workbook.createFont();
	    innerFont.setFontHeight((short) 200);
	    innerFont.setFontName("Arial");
	    innerFont.setColor(HSSFColor.BLACK.index);
	    innerFont.setFontHeightInPoints((short) 10);
	    my_style2.setFont(innerFont);

	    HSSFCellStyle cycleStyle = workbook.createCellStyle();
	    cycleStyle.cloneStyleFrom(my_style2);
	    cycleStyle.setRotation((short) 90);
	    cycleStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
	    cycleStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
	    cycleStyle.setWrapText(true);
	    cycleStyle.setLocked(true);

	    HSSFCellStyle my_style3 = workbook.createCellStyle();
	    my_style3.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	    my_style3.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	    my_style3.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	    my_style3.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);

	    my_style3.setTopBorderColor(HSSFColor.GREEN.index);
	    my_style3.setBottomBorderColor(HSSFColor.GREEN.index);
	    my_style3.setLeftBorderColor(HSSFColor.GREEN.index);
	    my_style3.setRightBorderColor(HSSFColor.GREEN.index);

	    my_style3.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
	    my_style3.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

	    Font imageFont = workbook.createFont();
	    imageFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
	    imageFont.setColor(HSSFColor.DARK_BLUE.index);
	    imageFont.setFontHeightInPoints((short) 12);
	    imageFont.setFontName("Arial");
	    my_style3.setFont(imageFont);

	    my_style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);

	    HSSFCellStyle approvedStyle = workbook.createCellStyle();
	    approvedStyle.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	    approvedStyle.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	    approvedStyle.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	    approvedStyle.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	    approvedStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
	    approvedStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);

	    Font apFont = workbook.createFont();
	    apFont.setFontHeight((short) 200);
	    apFont.setFontName("Arial");
	    apFont.setColor(HSSFColor.BLUE.index);
	    apFont.setFontHeightInPoints((short) 10);
	    approvedStyle.setFont(apFont);
	    approvedStyle.setLocked(true);

	    List<VoyageScheduleDtlBean> voyageScheduleDtlList = scheduleVoyageResultBean.getVoyageScheduleDtlList();

	    if (voyageScheduleDtlList == null || voyageScheduleDtlList.isEmpty()) {
	        return;
	    }

	    String serviceCode = voyageScheduleDtlList.get(0).getServiceCode();
	    if (serviceCode == null || serviceCode.trim().isEmpty()) {
	        serviceCode = "IMR";
	    }

	    if (scheduleVoyageResultBean.getVesselScheduleList() == null) {
	        VesselScheduleBean vesselBean = new VesselScheduleBean();
	        vesselBean.setServiceCode(serviceCode);

	        vesselBean.setVesselCode(voyageScheduleDtlList.get(0).getVesselCode());
	        vesselBean.setVesselName(voyageScheduleDtlList.get(0).getVesselName());

	        scheduleVoyageResultBean.setVesselScheduleList(vesselBean);
	    }

	    HSSFSheet excelSheet = workbook.createSheet("scheduleVoyage");


	        setExcelHeaderNew(excelSheet, style);
	        setExcelRowsNewIMR(excelSheet, scheduleVoyageResultBean, my_style2, my_style3, approvedStyle, cycleStyle);
	        setExcelMainHeaderNew(excelSheet, my_style, scheduleVoyageResultBean, imagePath, serviceCode);


	    excelSheet.setColumnWidth(0, 25 * 256);
	    excelSheet.setColumnWidth(8, 25 * 256);

	    for (int i = 0; i < 20; i++) {
	        if (i != 0 && i != 8) {
	            excelSheet.setColumnWidth(i, 20 * 256);
	        }
	    }

	    writeExcelIMR(workbook, path);
	}
	///////////////////////////////////////////EXPORT EXCEL IMR//////////////////////////////////////////////////////////////\

	
	
	
	
	@Override
	public void exportExcelNew(String vesselCode,String serviceCode, String path,String imagePath) throws Exception {
		FileInputStream fileInput = new FileInputStream(path+"/scheduleVoyage.xls"); 
		String flag="";
		String speed="14";
		
		List<String> vesselCodes = toList(vesselCode);
		List<String> serviceCodes = toList(serviceCode);

		
		ScheduleVoyageResultBean scheduleVoyageResultBean = new ScheduleVoyageResultBean();
		List<VoyageScheduleDtlBean> portList = new ArrayList<>();
		List<VoyageScheduleDtlBean> voyageScheduleDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> actualVoyageScheduleDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> planPortList = null;
		int voyageScheduleDtlLength = 0;
		String lastActualVoyageId = "";
		String lastActualEts = "";
		String actulaVoyageIds="";
		List<EmployeeBean> agentList = new ArrayList<>();
		
		
        
    	portList = getPortList1(serviceCodes);
		planPortList = getVoyagePortList1(vesselCodes, serviceCodes);
		scheduleVoyageResultBean.setPortList(portList);
		scheduleVoyageResultBean.setPlanPortList(planPortList);
		actualVoyageScheduleDtlList =getActualVoyageDtlList1(vesselCodes, serviceCodes,flag);
		if (actualVoyageScheduleDtlList.size() > 0) {
			lastActualVoyageId = actualVoyageScheduleDtlList.get(actualVoyageScheduleDtlList.size() - 1).getVoyageId();
			lastActualEts = actualVoyageScheduleDtlList.get(actualVoyageScheduleDtlList.size() - 1).getEts();
		}
		for(VoyageScheduleDtlBean objOfActualVoyage : actualVoyageScheduleDtlList){
				actulaVoyageIds+="'"+objOfActualVoyage.getVesselCode().trim().concat(objOfActualVoyage.getVoyageId().trim())+"',";
		}
		if(!actulaVoyageIds.isEmpty())
			actulaVoyageIds=actulaVoyageIds.substring(0,actulaVoyageIds.lastIndexOf(","));
		
		voyageScheduleDtlList = getVoyageScheduleDtlList1(vesselCodes, serviceCodes, portList, speed,
				actualVoyageScheduleDtlList.size(), lastActualVoyageId, lastActualEts,flag,actulaVoyageIds);
		voyageScheduleDtlLength = getVoyageDtlLength1(vesselCodes, serviceCodes);
		agentList = getAgentList1(portList, vesselCodes, serviceCodes);
		scheduleVoyageResultBean.setVoyageScheduleDtlList(voyageScheduleDtlList);
		scheduleVoyageResultBean.setActualVoyageScheduleDtlList(actualVoyageScheduleDtlList);
		scheduleVoyageResultBean.setAgentList(agentList);

		scheduleVoyageResultBean.setVoyageDtlLength(voyageScheduleDtlLength);
		scheduleVoyageResultBean.setActualVoyageLength(actualVoyageScheduleDtlList.size());
		scheduleVoyageResultBean.setTerminalList(getTerminalList());
		
	       BufferedInputStream bufferInput = new BufferedInputStream(fileInput);            
	        POIFSFileSystem poiFileSystem = new POIFSFileSystem(bufferInput);  
		HSSFWorkbook workbook = new HSSFWorkbook();

		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style.setWrapText(true);
		Font font = workbook.createFont();
		font.setFontHeight((short) 350);
		font.setFontName("Arial");
		font.setColor(HSSFColor.GREEN.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 17);
		my_style.setFont(font);

		HSSFCellStyle style = workbook.createCellStyle();
		style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style.setBottomBorderColor(IndexedColors.BLACK.getIndex());
		style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		style.setAlignment(style.ALIGN_CENTER);
		style.setLocked(true);
		my_style.setWrapText(true);
		style.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
		style.setFillPattern(style.SOLID_FOREGROUND);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 300);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight((short) 25);
		font1.setFontHeightInPoints((short) 10);
		style.setFont(font1);
		
		
		
		HSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style2.setLocked(true);
		my_style.setWrapText(true);
		Font innerFont = workbook.createFont();
		innerFont.setFontHeight((short) 200);
		innerFont.setFontName("Arial");
		innerFont.setColor(HSSFColor.BLACK.index);
		innerFont.setFontHeightInPoints((short) 10);
		my_style2.setFont(innerFont);
		
		HSSFCellStyle cycleStyle = workbook.createCellStyle();
		cycleStyle.cloneStyleFrom(my_style2);

		cycleStyle.setRotation((short) 90);  // vertical text
		cycleStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		cycleStyle.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		cycleStyle.setWrapText(true);
		cycleStyle.setLocked(true);



		
		
		HSSFCellStyle my_style3 = (HSSFCellStyle) workbook.createCellStyle();

		// --- BORDER STYLE ---
		// First, define the style of the border (e.g., thin, thick)
		my_style3.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);

		// --- BORDER COLOR ---
		// Now, apply a color to the borders you just defined.
		// The object name for the darker green border is HSSFColor.GREEN.index
		my_style3.setTopBorderColor(HSSFColor.GREEN.index);
		my_style3.setBottomBorderColor(HSSFColor.GREEN.index);
		my_style3.setLeftBorderColor(HSSFColor.GREEN.index);
		my_style3.setRightBorderColor(HSSFColor.GREEN.index);

		// --- FILL COLOR ---
		// The object name for the light green background is HSSFColor.LIGHT_GREEN.index
		my_style3.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
		my_style3.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		// --- FONT STYLE ---
		// The object name for the dark blue text is HSSFColor.DARK_BLUE.index
		Font imageFont = workbook.createFont();
		imageFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
		imageFont.setColor(HSSFColor.DARK_BLUE.index);
		imageFont.setFontHeightInPoints((short) 12);
		imageFont.setFontName("Arial");
		my_style3.setFont(imageFont);

		// --- ALIGNMENT ---
		my_style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		
		HSSFCellStyle approvedStyle = workbook.createCellStyle();
		approvedStyle.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		approvedStyle.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		approvedStyle.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		approvedStyle.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setWrapText(true);
		approvedStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
		approvedStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		Font apFont = workbook.createFont();
		apFont.setFontHeight((short) 200);
		apFont.setFontName("Arial");
		apFont.setColor(HSSFColor.BLUE.index);
		apFont.setFontHeightInPoints((short) 10);
		approvedStyle.setFont(apFont);
		approvedStyle.setLocked(true);
		// Create a blank sheet
		HSSFSheet excelSheet = workbook.createSheet("scheduleVoyage");
		//excelSheet.protectSheet("556UUUTTTT");
		// set header
		setExcelHeaderNew(excelSheet, style);

		setExcelRowsNew(excelSheet, scheduleVoyageResultBean, my_style2, my_style3,approvedStyle,cycleStyle);
		String serviceNo= serviceCodes.get(0).trim();
		setExcelMainHeaderNew(excelSheet, my_style, scheduleVoyageResultBean,imagePath,serviceNo);
		
		
		excelSheet.setColumnWidth(0, 25 * 256);  // Column A
		excelSheet.setColumnWidth(8, 25 * 256);  
		
		for (int i = 0; i < 20; i++) {
			// 🔴 MODIFIED: Include column 1 in auto-sizing
			if (i != 0 && i != 8) { // Removed '|| i != 0' as 0 should also be auto-sized or explicitly set
			    excelSheet.setColumnWidth(i, 20 * 256);
			}
		}
	
		writeExcel(workbook, path);
	}



	@Override
	public void exportExcelNew1(String vesselCode,String serviceCode, String path,String imagePath) throws Exception {

		FileInputStream fileInput = new FileInputStream(path+"/scheduleVoyage.xls"); 
		String flag="";
		String speed="14";
		
		List<String> vesselCodes = toList(vesselCode);
		List<String> serviceCodes = toList(serviceCode);

		
		ScheduleVoyageResultBean scheduleVoyageResultBean = new ScheduleVoyageResultBean();
		List<VoyageScheduleDtlBean> portList = new ArrayList<>();
		List<VoyageScheduleDtlBean> voyageScheduleDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> actualVoyageScheduleDtlList = new ArrayList<>();
		List<VoyageScheduleDtlBean> planPortList = null;
		int voyageScheduleDtlLength = 0;
		String lastActualVoyageId = "";
		String lastActualEts = "";
		String actulaVoyageIds="";
		List<EmployeeBean> agentList = new ArrayList<>();
		
		
        
    	portList = getPortList1(serviceCodes);
		planPortList = getVoyagePortList1(vesselCodes, serviceCodes);
		scheduleVoyageResultBean.setPortList(portList);
		scheduleVoyageResultBean.setPlanPortList(planPortList);
		actualVoyageScheduleDtlList =getActualVoyageDtlList1(vesselCodes, serviceCodes,flag);
		if (actualVoyageScheduleDtlList.size() > 0) {
			lastActualVoyageId = actualVoyageScheduleDtlList.get(actualVoyageScheduleDtlList.size() - 1).getVoyageId();
			lastActualEts = actualVoyageScheduleDtlList.get(actualVoyageScheduleDtlList.size() - 1).getEts();
		}
		for(VoyageScheduleDtlBean objOfActualVoyage : actualVoyageScheduleDtlList){
				actulaVoyageIds+="'"+objOfActualVoyage.getVesselCode().trim().concat(objOfActualVoyage.getVoyageId().trim())+"',";
		}
		if(!actulaVoyageIds.isEmpty())
			actulaVoyageIds=actulaVoyageIds.substring(0,actulaVoyageIds.lastIndexOf(","));
		
		voyageScheduleDtlList = getVoyageScheduleDtlListNonImr(vesselCodes, serviceCodes, portList, speed,
				actualVoyageScheduleDtlList.size(), lastActualVoyageId, lastActualEts,flag,actulaVoyageIds);
		voyageScheduleDtlLength = getVoyageDtlLength1(vesselCodes, serviceCodes);
		agentList = getAgentList1(portList, vesselCodes, serviceCodes);
		scheduleVoyageResultBean.setVoyageScheduleDtlList(voyageScheduleDtlList);
		scheduleVoyageResultBean.setActualVoyageScheduleDtlList(actualVoyageScheduleDtlList);
		scheduleVoyageResultBean.setAgentList(agentList);

		scheduleVoyageResultBean.setVoyageDtlLength(voyageScheduleDtlLength);
		scheduleVoyageResultBean.setActualVoyageLength(actualVoyageScheduleDtlList.size());
		scheduleVoyageResultBean.setTerminalList(getTerminalList());
		
	       BufferedInputStream bufferInput = new BufferedInputStream(fileInput);            
	        POIFSFileSystem poiFileSystem = new POIFSFileSystem(bufferInput);  
		HSSFWorkbook workbook = new HSSFWorkbook();

		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.WHITE.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style.setWrapText(true);
		Font font = workbook.createFont();
		font.setFontHeight((short) 350);
		font.setFontName("Arial");
		font.setColor(HSSFColor.GREEN.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 17);
		my_style.setFont(font);

		HSSFCellStyle style = workbook.createCellStyle();
		style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style.setBottomBorderColor(IndexedColors.BLACK.getIndex());
		style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		style.setAlignment(style.ALIGN_CENTER);
		style.setLocked(true);
		my_style.setWrapText(true);
		style.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
		style.setFillPattern(style.SOLID_FOREGROUND);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 300);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight((short) 25);
		font1.setFontHeightInPoints((short) 10);
		style.setFont(font1);
		
		
		
		HSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style2.setLocked(true);
		my_style.setWrapText(true);
		Font innerFont = workbook.createFont();
		innerFont.setFontHeight((short) 200);
		innerFont.setFontName("Arial");
		innerFont.setColor(HSSFColor.BLACK.index);
		innerFont.setFontHeightInPoints((short) 10);
		my_style2.setFont(innerFont);


		
		
		HSSFCellStyle my_style3 = (HSSFCellStyle) workbook.createCellStyle();

		// --- BORDER STYLE ---
		// First, define the style of the border (e.g., thin, thick)
		my_style3.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);

		// --- BORDER COLOR ---
		// Now, apply a color to the borders you just defined.
		// The object name for the darker green border is HSSFColor.GREEN.index
		my_style3.setTopBorderColor(HSSFColor.GREEN.index);
		my_style3.setBottomBorderColor(HSSFColor.GREEN.index);
		my_style3.setLeftBorderColor(HSSFColor.GREEN.index);
		my_style3.setRightBorderColor(HSSFColor.GREEN.index);

		// --- FILL COLOR ---
		// The object name for the light green background is HSSFColor.LIGHT_GREEN.index
		my_style3.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
		my_style3.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

		// --- FONT STYLE ---
		// The object name for the dark blue text is HSSFColor.DARK_BLUE.index
		Font imageFont = workbook.createFont();
		imageFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
		imageFont.setColor(HSSFColor.DARK_BLUE.index);
		imageFont.setFontHeightInPoints((short) 12);
		imageFont.setFontName("Arial");
		my_style3.setFont(imageFont);

		// --- ALIGNMENT ---
		my_style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		
		HSSFCellStyle approvedStyle = workbook.createCellStyle();
		approvedStyle.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		approvedStyle.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		approvedStyle.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		approvedStyle.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setWrapText(true);
		approvedStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
		approvedStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		Font apFont = workbook.createFont();
		apFont.setFontHeight((short) 200);
		apFont.setFontName("Arial");
		apFont.setColor(HSSFColor.BLUE.index);
		apFont.setFontHeightInPoints((short) 10);
		approvedStyle.setFont(apFont);
		approvedStyle.setLocked(true);
		// Create a blank sheet
		HSSFSheet excelSheet = workbook.createSheet("scheduleVoyage");
		//excelSheet.protectSheet("556UUUTTTT");
		// set header
		String serviceNo= serviceCodes.get(0).trim();
		setExcelHeaderNew1(excelSheet, style);

		setExcelRowsNew1(excelSheet, scheduleVoyageResultBean, my_style2, my_style3,approvedStyle,serviceNo);
		
		setExcelMainHeaderNew1(excelSheet, my_style, scheduleVoyageResultBean,imagePath,serviceNo);
		
		
		excelSheet.setColumnWidth(0, 25 * 256);  // Column A
		excelSheet.setColumnWidth(8, 25 * 256);  
		
		for (int i = 0; i < 20; i++) {
			// 🔴 MODIFIED: Include column 1 in auto-sizing
			if (i != 0 && i != 8) { // Removed '|| i != 0' as 0 should also be auto-sized or explicitly set
			    excelSheet.setColumnWidth(i, 20 * 256);
			}
		}
	
		writeExcel(workbook, path);
		
	}
	
	
	public void setExcelMainHeaderNormal(HSSFSheet excelSheet, HSSFCellStyle my_style, ScheduleVoyageResultBean scheduleVoyageResultBean,String imagePath) throws Exception {
//		Row row = excelSheet.createRow((short) 0);
//		VesselScheduleBean vesselScheduleBean = scheduleVoyageResultBean.getVesselScheduleList();
//		String vesselName = scheduleVoyageDAO.getVesselName(vesselScheduleBean.getVesselCode());
//		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
//															// (0-based)
//				2, // last row (0-based)
//				0, // first column (0-based)
//				6 // last column (0-based)
//				));
//		Cell cell = row.createCell((short) 0);
//		cell.setCellValue(vesselName+" -VESSEL SCHEDULE- (" + vesselScheduleBean.getServiceCode() + ")");
//		cell.setCellStyle(my_style);
		
		
	    HSSFWorkbook workbook = excelSheet.getWorkbook();

	    // --- DEFINE CUSTOM DARK BLUE COLOR TO MATCH THE IMAGE ---
	    // The default DARK_BLUE might not be the exact shade. Let's define it.
	    HSSFPalette palette = workbook.getCustomPalette();
	    // RGB values for a standard dark blue, often seen in logos. Adjust if needed.
	    palette.setColorAtIndex(HSSFColor.LAVENDER.index, (byte) 0, (byte) 32, (byte) 96);
	    short darkBlueColorIndex = HSSFColor.LAVENDER.index;

	    // --- CREATE CELL STYLES ---

	    // Style for the main header area (white background)
	    HSSFCellStyle headerStyle = workbook.createCellStyle();
	    headerStyle.setFillForegroundColor(HSSFColor.WHITE.index);
	    headerStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
	    headerStyle.setAlignment(CellStyle.ALIGN_CENTER);
	    headerStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);

	    // Font for the header text
	    HSSFFont headerFont = workbook.createFont();
	    headerFont.setFontName("Arial");
	    headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
	    headerFont.setColor(darkBlueColorIndex); // Use our custom dark blue color
	    headerFont.setFontHeightInPoints((short) 16);
	    headerStyle.setFont(headerFont);

	    // 2. Set up row heights to create space
	    for (int i = 0; i < 3; i++) {
	        Row row = excelSheet.createRow(i);
	        row.setHeightInPoints(15);
	    }
	    
	    // --- MERGE CELLS FOR THE ENTIRE HEADER AND APPLY STYLE ---
	    // We merge first, then apply the style to the top-left cell of the merged region.
//	    CellRangeAddress headerArea = new CellRangeAddress(0, 2, 1, 7); // A1 to H3
//	    excelSheet.addMergedRegion(headerArea);
	    
	    CellRangeAddress mergeLogo = new CellRangeAddress(0, 2, 0, 0);
	    excelSheet.addMergedRegion(mergeLogo);

	    // Merge B1:H3 (for main title)
	    CellRangeAddress mergeTitle = new CellRangeAddress(0, 2, 1, 6);
	    excelSheet.addMergedRegion(mergeTitle);
	    
	 // Merge B1:H3 (for main title)
	    CellRangeAddress mergeLogoRight = new CellRangeAddress(0, 2, 8, 8);
	    excelSheet.addMergedRegion(mergeLogoRight);

	    // Apply the style and text to the top-left cell of the merged region
	    Cell titleCell = excelSheet.getRow(0).createCell(1);
	    String serviceCode = scheduleVoyageResultBean.getVesselScheduleList().getServiceCode();
	    String vesselCode = scheduleVoyageResultBean.getVesselScheduleList().getVesselCode();
	    String VesselName = scheduleVoyageResultBean.getVesselScheduleList().getVesselName();
	    titleCell.setCellValue(VesselName +"- VESSEL SCHEDULE - " + serviceCode + " SERVICE");
	    titleCell.setCellStyle(headerStyle);


	    // --- ADD BORDERS ONLY TO THE TOP AND BOTTOM ---
//	    RegionUtil.setBorderTop(CellStyle.BORDER_THIN, mergeTitle, excelSheet, workbook);
//	    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, mergeTitle, excelSheet, workbook);
//	    // Set border color to black
//	    RegionUtil.setTopBorderColor(HSSFColor.BLACK.index, mergeTitle, excelSheet, workbook);
//	    RegionUtil.setBottomBorderColor(HSSFColor.BLACK.index, mergeTitle, excelSheet, workbook);


	    // 3. Place the logos (requires transparent PNG for best results)
	    try (InputStream logoStream = new FileInputStream(imagePath + File.separator + "marsalogo.png")) {
	        byte[] imageBytes = IOUtils.toByteArray(logoStream);
	        int pictureIdx = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_PNG);
	        Drawing drawing = excelSheet.createDrawingPatriarch();
	        CreationHelper helper = workbook.getCreationHelper();

	        // Define a precise boundary for the LEFT logo (A1:B3)
	        ClientAnchor anchorLeft = helper.createClientAnchor();
	        anchorLeft.setCol1(0); anchorLeft.setRow1(0);
	        anchorLeft.setCol2(1); anchorLeft.setRow2(3);

	        // Define a precise boundary for the RIGHT logo (G1:H3)
	        ClientAnchor anchorRight = helper.createClientAnchor();
	        anchorRight.setCol1(8); anchorRight.setRow1(0);
	        anchorRight.setCol2(9); anchorRight.setRow2(3);

	        // Create the pictures
	        drawing.createPicture(anchorLeft, pictureIdx);
	        drawing.createPicture(anchorRight, pictureIdx);


	    } catch (Exception e) {
	        System.err.println("Error adding logo to the Excel sheet: " + e.getMessage());
	        // Optionally re-throw or handle the exception as needed
	        throw e;
	    }
	}
	

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style, ScheduleVoyageResultBean scheduleVoyageResultBean,String imagePath) throws Exception {
//		Row row = excelSheet.createRow((short) 0);
//		VesselScheduleBean vesselScheduleBean = scheduleVoyageResultBean.getVesselScheduleList();
//		String vesselName = scheduleVoyageDAO.getVesselName(vesselScheduleBean.getVesselCode());
//		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
//															// (0-based)
//				2, // last row (0-based)
//				0, // first column (0-based)
//				6 // last column (0-based)
//				));
//		Cell cell = row.createCell((short) 0);
//		cell.setCellValue(vesselName+" -VESSEL SCHEDULE- (" + vesselScheduleBean.getServiceCode() + ")");
//		cell.setCellStyle(my_style);
		
		
	    HSSFWorkbook workbook = excelSheet.getWorkbook();

	    // --- DEFINE CUSTOM DARK BLUE COLOR TO MATCH THE IMAGE ---
	    // The default DARK_BLUE might not be the exact shade. Let's define it.
	    HSSFPalette palette = workbook.getCustomPalette();
	    // RGB values for a standard dark blue, often seen in logos. Adjust if needed.
	    palette.setColorAtIndex(HSSFColor.LAVENDER.index, (byte) 0, (byte) 32, (byte) 96);
	    short darkBlueColorIndex = HSSFColor.LAVENDER.index;

	    // --- CREATE CELL STYLES ---

	    // Style for the main header area (white background)
	    HSSFCellStyle headerStyle = workbook.createCellStyle();
	    headerStyle.setFillForegroundColor(HSSFColor.WHITE.index);
	    headerStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
	    headerStyle.setAlignment(CellStyle.ALIGN_CENTER);
	    headerStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);

	    // Font for the header text
	    HSSFFont headerFont = workbook.createFont();
	    headerFont.setFontName("Arial");
	    headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
	    headerFont.setColor(darkBlueColorIndex); // Use our custom dark blue color
	    headerFont.setFontHeightInPoints((short) 16);
	    headerStyle.setFont(headerFont);

	    // 2. Set up row heights to create space
	    for (int i = 0; i < 3; i++) {
	        Row row = excelSheet.createRow(i);
	        row.setHeightInPoints(15);
	    }
	    
	    // --- MERGE CELLS FOR THE ENTIRE HEADER AND APPLY STYLE ---
	    // We merge first, then apply the style to the top-left cell of the merged region.
//	    CellRangeAddress headerArea = new CellRangeAddress(0, 2, 1, 7); // A1 to H3
//	    excelSheet.addMergedRegion(headerArea);
	    
	    CellRangeAddress mergeLogo = new CellRangeAddress(0, 2, 0, 0);
	    excelSheet.addMergedRegion(mergeLogo);

	    // Merge B1:H3 (for main title)
	    CellRangeAddress mergeTitle = new CellRangeAddress(0, 2, 1, 7);
	    excelSheet.addMergedRegion(mergeTitle);
	    
	 // Merge B1:H3 (for main title)
	    CellRangeAddress mergeLogoRight = new CellRangeAddress(0, 2, 9, 9);
	    excelSheet.addMergedRegion(mergeLogoRight);

	    // Apply the style and text to the top-left cell of the merged region
	    Cell titleCell = excelSheet.getRow(0).createCell(1);
	    String serviceCode = scheduleVoyageResultBean.getVesselScheduleList().getServiceCode();
	    String vesselCode = scheduleVoyageResultBean.getVesselScheduleList().getVesselCode();
	    String VesselName = scheduleVoyageResultBean.getVesselScheduleList().getVesselName();
	    titleCell.setCellValue(VesselName +"- VESSEL SCHEDULE - " + serviceCode + " SERVICE");
	    titleCell.setCellStyle(headerStyle);


	    // --- ADD BORDERS ONLY TO THE TOP AND BOTTOM ---
//	    RegionUtil.setBorderTop(CellStyle.BORDER_THIN, mergeTitle, excelSheet, workbook);
//	    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, mergeTitle, excelSheet, workbook);
//	    // Set border color to black
//	    RegionUtil.setTopBorderColor(HSSFColor.BLACK.index, mergeTitle, excelSheet, workbook);
//	    RegionUtil.setBottomBorderColor(HSSFColor.BLACK.index, mergeTitle, excelSheet, workbook);


	    // 3. Place the logos (requires transparent PNG for best results)
	    try (InputStream logoStream = new FileInputStream(imagePath + File.separator + "marsalogo.png")) {
	        byte[] imageBytes = IOUtils.toByteArray(logoStream);
	        int pictureIdx = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_PNG);
	        Drawing drawing = excelSheet.createDrawingPatriarch();
	        CreationHelper helper = workbook.getCreationHelper();

	        // Define a precise boundary for the LEFT logo (A1:B3)
	        ClientAnchor anchorLeft = helper.createClientAnchor();
	        anchorLeft.setCol1(0); anchorLeft.setRow1(0);
	        anchorLeft.setCol2(1); anchorLeft.setRow2(3);

	        // Define a precise boundary for the RIGHT logo (G1:H3)
	        ClientAnchor anchorRight = helper.createClientAnchor();
	        anchorRight.setCol1(8); anchorRight.setRow1(0);
	        anchorRight.setCol2(9); anchorRight.setRow2(3);

	        // Create the pictures
	        drawing.createPicture(anchorLeft, pictureIdx);
	        drawing.createPicture(anchorRight, pictureIdx);


	    } catch (Exception e) {
	        System.err.println("Error adding logo to the Excel sheet: " + e.getMessage());
	        // Optionally re-throw or handle the exception as needed
	        throw e;
	    }
	}
	
	
	
	

	public void setExcelMainHeaderNew(HSSFSheet excelSheet, HSSFCellStyle my_style, ScheduleVoyageResultBean scheduleVoyageResultBean,String imagePath, String serviceNo) throws Exception {
//		Row row = excelSheet.createRow((short) 0);
//		VesselScheduleBean vesselScheduleBean = scheduleVoyageResultBean.getVesselScheduleList();
//		String vesselName = scheduleVoyageDAO.getVesselName(vesselScheduleBean.getVesselCode());
//		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
//															// (0-based)
//				2, // last row (0-based)
//				0, // first column (0-based)
//				6 // last column (0-based)
//				));
//		Cell cell = row.createCell((short) 0);
//		cell.setCellValue(vesselName+" -VESSEL SCHEDULE- (" + vesselScheduleBean.getServiceCode() + ")");
//		cell.setCellStyle(my_style);
		
		
	    HSSFWorkbook workbook = excelSheet.getWorkbook();

	    // --- DEFINE CUSTOM DARK BLUE COLOR TO MATCH THE IMAGE ---
	    // The default DARK_BLUE might not be the exact shade. Let's define it.
	    HSSFPalette palette = workbook.getCustomPalette();
	    // RGB values for a standard dark blue, often seen in logos. Adjust if needed.
	    palette.setColorAtIndex(HSSFColor.LAVENDER.index, (byte) 0, (byte) 32, (byte) 96);
	    short darkBlueColorIndex = HSSFColor.LAVENDER.index;

	    // --- CREATE CELL STYLES ---

	    // Style for the main header area (white background)
	    HSSFCellStyle headerStyle = workbook.createCellStyle();
	    headerStyle.setFillForegroundColor(HSSFColor.WHITE.index);
	    headerStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
	    headerStyle.setAlignment(CellStyle.ALIGN_CENTER);
	    headerStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);

	    // Font for the header text
	    HSSFFont headerFont = workbook.createFont();
	    headerFont.setFontName("Arial");
	    headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
	    headerFont.setColor(darkBlueColorIndex); // Use our custom dark blue color
	    headerFont.setFontHeightInPoints((short) 16);
	    headerStyle.setFont(headerFont);

	    // 2. Set up row heights to create space
	    for (int i = 0; i < 3; i++) {
	        Row row = excelSheet.createRow(i);
	        row.setHeightInPoints(15);
	    }
	    
	    // --- MERGE CELLS FOR THE ENTIRE HEADER AND APPLY STYLE ---
	    // We merge first, then apply the style to the top-left cell of the merged region.
//	    CellRangeAddress headerArea = new CellRangeAddress(0, 2, 1, 7); // A1 to H3
//	    excelSheet.addMergedRegion(headerArea);
	    
	    CellRangeAddress mergeLogo = new CellRangeAddress(0, 2, 0, 0);
	    excelSheet.addMergedRegion(mergeLogo);

	    // Merge B1:H3 (for main title)
	    CellRangeAddress mergeTitle = new CellRangeAddress(0, 2, 1, 10);
	    excelSheet.addMergedRegion(mergeTitle);
	    
	 // Merge B1:H3 (for main title)
	    CellRangeAddress mergeLogoRight = new CellRangeAddress(0, 2, 11, 11);
	    excelSheet.addMergedRegion(mergeLogoRight);

	    // Apply the style and text to the top-left cell of the merged region
	    Cell titleCell = excelSheet.getRow(0).createCell(1);
//	    String serviceCode = scheduleVoyageResultBean.getVesselScheduleList().getServiceCode();
//	    String vesselCode = scheduleVoyageResultBean.getVesselScheduleList().getVesselCode();
//	    String VesselName = scheduleVoyageResultBean.getVesselScheduleList().getVesselName();
	    titleCell.setCellValue(" VESSEL SCHEDULE- " + serviceNo + " SERVICE");
	    titleCell.setCellStyle(headerStyle);

	    // --- ADD BORDERS ONLY TO THE TOP AND BOTTOM ---
//	    RegionUtil.setBorderTop(CellStyle.BORDER_THIN, mergeTitle, excelSheet, workbook);
//	    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, mergeTitle, excelSheet, workbook);
//	    // Set border color to black
//	    RegionUtil.setTopBorderColor(HSSFColor.BLACK.index, mergeTitle, excelSheet, workbook);
//	    RegionUtil.setBottomBorderColor(HSSFColor.BLACK.index, mergeTitle, excelSheet, workbook);


	    // 3. Place the logos (requires transparent PNG for best results)
	    try (InputStream logoStream = new FileInputStream(imagePath + File.separator + "marsalogo.png")) {
	        byte[] imageBytes = IOUtils.toByteArray(logoStream);
	        int pictureIdx = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_PNG);
	        Drawing drawing = excelSheet.createDrawingPatriarch();
	        CreationHelper helper = workbook.getCreationHelper();

	        // Define a precise boundary for the LEFT logo (A1:B3)
	        ClientAnchor anchorLeft = helper.createClientAnchor();
	        anchorLeft.setCol1(0); anchorLeft.setRow1(0);
	        anchorLeft.setCol2(1); anchorLeft.setRow2(3);

	        // Define a precise boundary for the RIGHT logo (G1:H3)
	        ClientAnchor anchorRight = helper.createClientAnchor();
	        anchorRight.setCol1(11); anchorRight.setRow1(0);
	        anchorRight.setCol2(12); anchorRight.setRow2(3);

	        // Create the pictures
	        drawing.createPicture(anchorLeft, pictureIdx);
	        drawing.createPicture(anchorRight, pictureIdx);


	    } catch (Exception e) {
	        System.err.println("Error adding logo to the Excel sheet: " + e.getMessage());
	        // Optionally re-throw or handle the exception as needed
	        throw e;
	    }
	}
	


	public void setExcelMainHeaderNew1(HSSFSheet excelSheet, HSSFCellStyle my_style, ScheduleVoyageResultBean scheduleVoyageResultBean,String imagePath, String serviceNo) throws Exception {
		

//		Row row = excelSheet.createRow((short) 0);
//		VesselScheduleBean vesselScheduleBean = scheduleVoyageResultBean.getVesselScheduleList();
//		String vesselName = scheduleVoyageDAO.getVesselName(vesselScheduleBean.getVesselCode());
//		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
//															// (0-based)
//				2, // last row (0-based)
//				0, // first column (0-based)
//				6 // last column (0-based)
//				));
//		Cell cell = row.createCell((short) 0);
//		cell.setCellValue(vesselName+" -VESSEL SCHEDULE- (" + vesselScheduleBean.getServiceCode() + ")");
//		cell.setCellStyle(my_style);
		
		
	    HSSFWorkbook workbook = excelSheet.getWorkbook();

	    // --- DEFINE CUSTOM DARK BLUE COLOR TO MATCH THE IMAGE ---
	    // The default DARK_BLUE might not be the exact shade. Let's define it.
	    HSSFPalette palette = workbook.getCustomPalette();
	    // RGB values for a standard dark blue, often seen in logos. Adjust if needed.
	    palette.setColorAtIndex(HSSFColor.LAVENDER.index, (byte) 0, (byte) 32, (byte) 96);
	    short darkBlueColorIndex = HSSFColor.LAVENDER.index;

	    // --- CREATE CELL STYLES ---

	    // Style for the main header area (white background)
	    HSSFCellStyle headerStyle = workbook.createCellStyle();
	    headerStyle.setFillForegroundColor(HSSFColor.WHITE.index);
	    headerStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
	    headerStyle.setAlignment(CellStyle.ALIGN_CENTER);
	    headerStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);

	    // Font for the header text
	    HSSFFont headerFont = workbook.createFont();
	    headerFont.setFontName("Arial");
	    headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
	    headerFont.setColor(darkBlueColorIndex); // Use our custom dark blue color
	    headerFont.setFontHeightInPoints((short) 16);
	    headerStyle.setFont(headerFont);

	    // 2. Set up row heights to create space
	    for (int i = 0; i < 3; i++) {
	        Row row = excelSheet.createRow(i);
	        row.setHeightInPoints(15);
	    }
	    
	    // --- MERGE CELLS FOR THE ENTIRE HEADER AND APPLY STYLE ---
	    // We merge first, then apply the style to the top-left cell of the merged region.
//	    CellRangeAddress headerArea = new CellRangeAddress(0, 2, 1, 7); // A1 to H3
//	    excelSheet.addMergedRegion(headerArea);
	    
	    CellRangeAddress mergeLogo = new CellRangeAddress(0, 2, 0, 0);
	    excelSheet.addMergedRegion(mergeLogo);

	    // Merge B1:H3 (for main title)
	    CellRangeAddress mergeTitle = new CellRangeAddress(0, 2, 1, 7);
	    excelSheet.addMergedRegion(mergeTitle);
	    
	 // Merge B1:H3 (for main title)
	    CellRangeAddress mergeLogoRight = new CellRangeAddress(0, 2, 8, 8);
	    excelSheet.addMergedRegion(mergeLogoRight);

	    // Apply the style and text to the top-left cell of the merged region
	    Cell titleCell = excelSheet.getRow(0).createCell(1);
//	    String serviceCode = scheduleVoyageResultBean.getVesselScheduleList().getServiceCode();
//	    String vesselCode = scheduleVoyageResultBean.getVesselScheduleList().getVesselCode();
//	    String VesselName = scheduleVoyageResultBean.getVesselScheduleList().getVesselName();
	    titleCell.setCellValue(" VESSEL SCHEDULE- " + serviceNo + " SERVICE");
	    titleCell.setCellStyle(headerStyle);

	    // --- ADD BORDERS ONLY TO THE TOP AND BOTTOM ---
//	    RegionUtil.setBorderTop(CellStyle.BORDER_THIN, mergeTitle, excelSheet, workbook);
//	    RegionUtil.setBorderBottom(CellStyle.BORDER_THIN, mergeTitle, excelSheet, workbook);
//	    // Set border color to black
//	    RegionUtil.setTopBorderColor(HSSFColor.BLACK.index, mergeTitle, excelSheet, workbook);
//	    RegionUtil.setBottomBorderColor(HSSFColor.BLACK.index, mergeTitle, excelSheet, workbook);


	    // 3. Place the logos (requires transparent PNG for best results)
	    try (InputStream logoStream = new FileInputStream(imagePath + File.separator + "marsalogo.png")) {
	        byte[] imageBytes = IOUtils.toByteArray(logoStream);
	        int pictureIdx = workbook.addPicture(imageBytes, Workbook.PICTURE_TYPE_PNG);
	        Drawing drawing = excelSheet.createDrawingPatriarch();
	        CreationHelper helper = workbook.getCreationHelper();

	        // Define a precise boundary for the LEFT logo (A1:B3)
	        ClientAnchor anchorLeft = helper.createClientAnchor();
	        anchorLeft.setCol1(0); anchorLeft.setRow1(0);
	        anchorLeft.setCol2(1); anchorLeft.setRow2(3);

	        // Define a precise boundary for the RIGHT logo (G1:H3)
	        ClientAnchor anchorRight = helper.createClientAnchor();
	        anchorRight.setCol1(8); anchorRight.setRow1(0);
	        anchorRight.setCol2(9); anchorRight.setRow2(3);

	        // Create the pictures
	        drawing.createPicture(anchorLeft, pictureIdx);
	        drawing.createPicture(anchorRight, pictureIdx);


	    } catch (Exception e) {
	        System.err.println("Error adding logo to the Excel sheet: " + e.getMessage());
	        // Optionally re-throw or handle the exception as needed
	        throw e;
	    }
		
	}


	public void setExcelFodder(HSSFSheet excelSheet, HSSFCellStyle my_style, int lastRowNo) {

		Row row = excelSheet.createRow((short) lastRowNo);

		excelSheet.addMergedRegion(new CellRangeAddress(lastRowNo, // first row
				// (0-based)
				lastRowNo + 1, // last row (0-based)
				0, // first column (0-based)
				9 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("*** VESSEL SCHEDULE SUBJECT TO CHANGE ***");
		cell.setCellStyle(my_style);
	}
	
	public void setExcelFodderNormal(HSSFSheet excelSheet, HSSFCellStyle my_style, int lastRowNo) {

		Row row = excelSheet.createRow((short) lastRowNo);

		excelSheet.addMergedRegion(new CellRangeAddress(lastRowNo, // first row
				// (0-based)
				lastRowNo + 1, // last row (0-based)
				0, // first column (0-based)
				8 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("*** VESSEL SCHEDULE SUBJECT TO CHANGE ***");
		cell.setCellStyle(my_style);
	}
	
	public void setExcelFodderNew(HSSFSheet excelSheet, HSSFCellStyle my_style, int lastRowNo) {

		Row row = excelSheet.createRow((short) lastRowNo);

		excelSheet.addMergedRegion(new CellRangeAddress(lastRowNo, // first row
				// (0-based)
				lastRowNo + 1, // last row (0-based)
				0, // first column (0-based)
				11 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("*** VESSEL SCHEDULE SUBJECT TO CHANGE ***");
		cell.setCellStyle(my_style);
	}

	
	
	public void setExcelHeaderNormal(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row headerRow = excelSheet.createRow((short) 3);
			headerRow.setHeight((short) 400);
			
			

			Cell headerCell = headerRow.createCell((short) 0);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("           Service           ");

			headerCell = headerRow.createCell((short) 1);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("           Voyage           ");

//			headerCell = headerRow.createCell((short) 2);
//			headerCell.setCellStyle(my_style1);
//			headerCell.setCellValue("Voyage");

			headerCell = headerRow.createCell((short) 2);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Port");
			
			headerCell = headerRow.createCell((short) 3);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Terminal");
			
			headerCell = headerRow.createCell((short) 4);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ETA/ Arrival");

			headerCell = headerRow.createCell((short) 5);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ETB/ Berthing");

			headerCell = headerRow.createCell((short) 6);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ETD/ Sailing");
			
			headerCell = headerRow.createCell((short) 7);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Rotation");
			
			headerCell = headerRow.createCell((short) 8);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Remarks");
			//excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 0, 1));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {
			
			Row headerRow = excelSheet.createRow((short) 3);
			headerRow.setHeight((short) 400);
			
			

			Cell headerCell = headerRow.createCell((short) 0);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("           Service           ");

			headerCell = headerRow.createCell((short) 1);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("           Voyage           ");

//			headerCell = headerRow.createCell((short) 2);
//			headerCell.setCellStyle(my_style1);
//			headerCell.setCellValue("Voyage");

			headerCell = headerRow.createCell((short) 2);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Port");
			
			headerCell = headerRow.createCell((short) 3);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Terminal");
			

			headerCell = headerRow.createCell((short) 4);
			
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("     Bound    ");
			
			headerCell = headerRow.createCell((short) 5);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ETA/ Arrival");

			headerCell = headerRow.createCell((short) 6);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ETB/ Berthing");

			headerCell = headerRow.createCell((short) 7);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ETD/ Sailing");
			
			headerCell = headerRow.createCell((short) 8);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Rotation");
			
			headerCell = headerRow.createCell((short) 9);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Remarks");
			//excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 0, 1));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	public void setExcelHeaderNew(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row headerRow = excelSheet.createRow((short) 3);
			headerRow.setHeight((short) 400);
			
			
			
			Cell headerCell = headerRow.createCell((short) 0);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("           Cycle           ");

		    headerCell = headerRow.createCell((short) 1);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("           Service           ");

			headerCell = headerRow.createCell((short) 2);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("           Vessel           ");
			
			

			headerCell = headerRow.createCell((short) 3);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("           Voyage           ");

//			headerCell = headerRow.createCell((short) 2);
//			headerCell.setCellStyle(my_style1);
//			headerCell.setCellValue("Voyage");

			headerCell = headerRow.createCell((short) 4);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Port");
			
			headerCell = headerRow.createCell((short) 5);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Terminal");
			
			headerCell = headerRow.createCell((short) 6);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("     Bound    ");
			
			headerCell = headerRow.createCell((short) 7);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ETA/ Arrival");

			headerCell = headerRow.createCell((short) 8);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ETB/ Berthing");

			headerCell = headerRow.createCell((short) 9);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ETD/ Sailing");
			
			headerCell = headerRow.createCell((short) 10);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Rotation");
			
			headerCell = headerRow.createCell((short) 11);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Remarks");
			//excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 0, 1));

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	

	public void setExcelHeaderNew1(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		

		try {

			Row headerRow = excelSheet.createRow((short) 3);
			headerRow.setHeight((short) 400);
			
			

			Cell headerCell = headerRow.createCell((short) 0);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("           Service           ");

//			headerCell = headerRow.createCell((short) 1);
//			headerCell.setCellStyle(my_style1);
//			headerCell.setCellValue("           Vessel           ");
//			
			

			headerCell = headerRow.createCell((short) 1);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("           Voyage           ");

//			headerCell = headerRow.createCell((short) 2);
//			headerCell.setCellStyle(my_style1);
//			headerCell.setCellValue("Voyage");

			headerCell = headerRow.createCell((short) 2);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Port");
			

			
			headerCell = headerRow.createCell((short) 3);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("     Bound    ");
			
			headerCell = headerRow.createCell((short) 4);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ETA/ Arrival");

			headerCell = headerRow.createCell((short) 5);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ETB/ Berthing");

			headerCell = headerRow.createCell((short) 6);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("ETD/ Sailing");
			
			headerCell = headerRow.createCell((short) 7);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Rotation");
			
			headerCell = headerRow.createCell((short) 8);
			headerCell.setCellStyle(my_style1);
			headerCell.setCellValue("Remarks");
			//excelSheet.addMergedRegion(new CellRangeAddress(3, 3, 0, 1));

		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}



	private static void writeExcel(HSSFWorkbook myWorkBook, String path) {
		String filePath = path + "/scheduleVoyage.xls";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + filePath);
		try {
			fileOut = new FileOutputStream(filePath);
		//	myWorkBook.writeProtectWorkbook(Biff8EncryptionKey.getCurrentUserPassword(), "");		 
			//myWorkBook.isWriteProtected();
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
	
	
	private static void writeExcelIMR(HSSFWorkbook myWorkBook, String path) {
		String filePath = path + "/scheduleVoyageIMR.xls";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + filePath);
		try {
			fileOut = new FileOutputStream(filePath);
		//	myWorkBook.writeProtectWorkbook(Biff8EncryptionKey.getCurrentUserPassword(), "");		 
			//myWorkBook.isWriteProtected();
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
	
	
	
	public void setExcelRowsNormal(HSSFSheet excelSheet, ScheduleVoyageResultBean scheduleVoyageResultBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3
			, HSSFCellStyle apStyle) {
		int rowCount = 4;
		int prevRowCount = 4;
		String voyageId = "";
	

		
		try {
		    //  Biff8EncryptionKey.setCurrentUserPassword("12fga232vhe12132dae214312421"); 
		    List<VoyageScheduleDtlBean> voyageScheduleDtlList = scheduleVoyageResultBean.getVoyageScheduleDtlList();

		    String prevVoyageId = "";
		    String prevLeg = ""; // Track previous leg value
		    //int prevLegStartRow = 0;
		    int prevLegStartRow = rowCount;// Track starting row for current leg group
		    
		    for (VoyageScheduleDtlBean objDtlList : voyageScheduleDtlList) {
		        HSSFCellStyle style;
		        if(!CommonUtil.returnEmptyForNull(objDtlList.getVoyageFlag()).isEmpty() && 
		           objDtlList.getVoyageFlag().equalsIgnoreCase("actualVoyage")) {
		            style = apStyle;
		        } else {
		            style = my_style2;
		        }
		        style.setLocked(true);
		        style.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
		        style.setBorderBottom((short)5);
		        style.setBorderTop((short)5);
		        style.setTopBorderColor(IndexedColors.BLACK.getIndex());

		        Row row1 = excelSheet.createRow(rowCount);
		        row1.setHeight((short) 350);

		        String leg = "";
		        if ("JJS".equals(scheduleVoyageResultBean.getVesselScheduleList().getServiceCode())) {
		            leg = (objDtlList.getLeg() != null && !objDtlList.getLeg().isEmpty()) ? 
		                   ((objDtlList.getLeg().charAt(0) == '0') ? "" : objDtlList.getLeg().charAt(0) + "") : "";
		        }

		        String voyNoo = CharMatcher.inRange('0', '9').retainFrom(objDtlList.getVoyageId());
		        if(objDtlList.getVesselCode().contains("BUXC") && Integer.parseInt(voyNoo) >= 2 && leg.matches("S|E")){
		            objDtlList.setVoyageId("2" + objDtlList.getVoyageId().substring(1));
		        }

		        // --- Column 0 ---
		        Cell cell0 = row1.createCell(0);
		        cell0.setCellStyle(style);
		        cell0.setCellValue(scheduleVoyageResultBean.getVesselScheduleList().getServiceCode());
		        
		        String CombinedValue = objDtlList.getVesselCode()+objDtlList.getVoyageId();
		        
		        // --- Column 1 (VesselName + VesselCode + VoyageId + leg) ---
		        Cell cell1 = row1.createCell(1);
		        style.setWrapText(true);
		        cell1.setCellStyle(style);
		        cell1.setCellValue(CombinedValue);

		        // --- Other columns ---
		        SimpleDateFormat existFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		        SimpleDateFormat sformat = new SimpleDateFormat("E dd/MM/yyyy HH:mm");
		        Date eta = existFormat.parse(objDtlList.getEta());
		        Date etb = existFormat.parse(objDtlList.getEtb());
		        Date ets = existFormat.parse(objDtlList.getEts());

		        Cell cell2 = row1.createCell(2);
		        cell2.setCellStyle(style);
		        cell2.setCellValue(objDtlList.getPol());

		        Cell cell3 = row1.createCell(3);
		        cell3.setCellStyle(style);
		        cell3.setCellValue(objDtlList.getStartPort()); 
		       
		     // --- Column 3 (ETA) ---
		        Cell cell4 = row1.createCell(4);
		        cell4.setCellStyle(style);
		        cell4.setCellValue(sformat.format(eta));

		        // --- Column 4 (ETB) ---
		        Cell cell5 = row1.createCell(5);
		        cell5.setCellStyle(style);
		        cell5.setCellValue(sformat.format(etb));

		        // --- Column 5 (ETS) ---
		        Cell cell6 = row1.createCell(6);
		        cell6.setCellStyle(style);
		        cell6.setCellValue(sformat.format(ets));

		        // --- Column 6 (Rotation) ---
		        Cell cell7 = row1.createCell(7);
		        cell7.setCellStyle(style);
		        cell7.setCellValue(objDtlList.getRotationNo());

		        // --- Column 7 (Remarks) ---
		        Cell cell8 = row1.createCell(8);
		        cell8.setCellStyle(style);
		        cell8.setCellValue(objDtlList.getRemark());
		        
		        // --- Merge logic for Column 0 and Column 1 ---
		        String currentVoyageId = objDtlList.getVoyageId() + leg;
		        if (!prevVoyageId.isEmpty() && !prevVoyageId.equals(currentVoyageId)) {
		            excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 0, 0)); // col 0
		            excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 1, 1)); // col 1
		            prevRowCount = rowCount;
		        }
		        prevVoyageId = currentVoyageId;

		        rowCount++;
		    }

		    // Merge the last set for columns 0 and 1
		    if (!prevVoyageId.isEmpty()) {
		        excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 0, 0));
		        excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 1, 1));
		    }
		    

		    setExcelFodderNormal(excelSheet, my_style3, rowCount);
		} catch (Exception e) {
		    e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, ScheduleVoyageResultBean scheduleVoyageResultBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3
			, HSSFCellStyle apStyle) {
		int rowCount = 4;
		int prevRowCount = 4;
		String voyageId = "";
	

		
		try {
		    //  Biff8EncryptionKey.setCurrentUserPassword("12fga232vhe12132dae214312421"); 
		    List<VoyageScheduleDtlBean> voyageScheduleDtlList = scheduleVoyageResultBean.getVoyageScheduleDtlList();

		    String prevVoyageId = "";
		    String prevLeg = ""; // Track previous leg value
		    //int prevLegStartRow = 0;
		    int prevLegStartRow = rowCount;// Track starting row for current leg group
		    
		    for (VoyageScheduleDtlBean objDtlList : voyageScheduleDtlList) {
		        HSSFCellStyle style;
		        if(!CommonUtil.returnEmptyForNull(objDtlList.getVoyageFlag()).isEmpty() && 
		           objDtlList.getVoyageFlag().equalsIgnoreCase("actualVoyage")) {
		            style = apStyle;
		        } else {
		            style = my_style2;
		        }
		        style.setLocked(true);
		        style.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
		        style.setBorderBottom((short)5);
		        style.setBorderTop((short)5);
		        style.setTopBorderColor(IndexedColors.BLACK.getIndex());

		        Row row1 = excelSheet.createRow(rowCount);
		        row1.setHeight((short) 350);

		        String leg = "";
		        if ("JJS".equals(scheduleVoyageResultBean.getVesselScheduleList().getServiceCode())) {
		            leg = (objDtlList.getLeg() != null && !objDtlList.getLeg().isEmpty()) ? 
		                   ((objDtlList.getLeg().charAt(0) == '0') ? "" : objDtlList.getLeg().charAt(0) + "") : "";
		        }

		        String voyNoo = CharMatcher.inRange('0', '9').retainFrom(objDtlList.getVoyageId());
		        if(objDtlList.getVesselCode().contains("BUXC") && Integer.parseInt(voyNoo) >= 2 && leg.matches("S|E")){
		            objDtlList.setVoyageId("2" + objDtlList.getVoyageId().substring(1));
		        }

		        // --- Column 0 ---
		        Cell cell0 = row1.createCell(0);
		        cell0.setCellStyle(style);
		        cell0.setCellValue(scheduleVoyageResultBean.getVesselScheduleList().getServiceCode());
	        String CombinedValue = objDtlList.getVesselCode()+objDtlList.getVoyageId();
	
		        
		        // --- Column 1 (VesselName + VesselCode + VoyageId + leg) ---
		        Cell cell1 = row1.createCell(1);
		        style.setWrapText(true);
		        cell1.setCellStyle(style);
		        cell1.setCellValue(CombinedValue);

		        // --- Other columns ---
		        SimpleDateFormat existFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		        SimpleDateFormat sformat = new SimpleDateFormat("E dd/MM/yyyy HH:mm");
		        
//		        SimpleDateFormat existFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//		        SimpleDateFormat sformat = new SimpleDateFormat("E dd/MM/yyyy HH:mm");
		        Date eta = existFormat.parse(objDtlList.getEta());
		        Date etb = existFormat.parse(objDtlList.getEtb());
		        Date ets = existFormat.parse(objDtlList.getEts());

		        Cell cell2 = row1.createCell(2);
		        cell2.setCellStyle(style);
		        cell2.setCellValue(objDtlList.getPol());
		        
		        Cell cell3 = row1.createCell(3);
		        cell3.setCellStyle(style);
		        cell3.setCellValue(objDtlList.getStartPort());

		        // --- Column 3 (Leg) - Handle unique continuous values ---
		        Cell cell4 = row1.createCell(4);
		        cell4.setCellStyle(style);
		        
		        String currentLeg = objDtlList.getLeg();
		        
		        if (currentLeg == null || currentLeg.equals("0")) {
		            currentLeg = "";
		        }
		        
		        
		        // Check if leg value changed from previous row
		        if (!prevLeg.equals(currentLeg)) {
		            // If previous leg exists and we have multiple rows with same leg, merge them
		            if (prevLegStartRow < rowCount - 1) {
		                excelSheet.addMergedRegion(new CellRangeAddress(prevLegStartRow, rowCount - 1, 4, 4));
		            }
		            
		            // Set the new leg value and show it
		           // cell3.setCellValue(currentLeg);
		            cell4.setCellValue(currentLeg.isEmpty() ? " " : currentLeg);
		            prevLegStartRow = rowCount; // Start new group from current row
		        } else {
		            // Same leg as previous row, leave cell empty (will be merged later)
		            //cell3.setCellValue("");
		        	if (rowCount == prevLegStartRow)
		        	    cell4.setCellValue(currentLeg.isEmpty() ? " " : currentLeg);
		        	else
		        	    cell4.setCellValue("");
		        }
		        prevLeg = currentLeg;
		        //isFirstRow = false;

		        Cell cell5 = row1.createCell(5);
		        cell5.setCellStyle(style);
		        cell5.setCellValue(sformat.format(eta));

		        // --- Column 4 (ETB) ---
		        Cell cell6 = row1.createCell(6);
		        cell6.setCellStyle(style);
		        cell6.setCellValue(sformat.format(etb));

		        // --- Column 5 (ETS) ---
		        Cell cell7 = row1.createCell(7);
		        cell7.setCellStyle(style);
		        cell7.setCellValue(sformat.format(ets));

		        // --- Column 6 (Rotation) ---
		        Cell cell8 = row1.createCell(8);
		        cell8.setCellStyle(style);
		        cell8.setCellValue(objDtlList.getRotationNo());

		        // --- Column 7 (Remarks) ---
		        Cell cell9 = row1.createCell(9);
		        cell9.setCellStyle(style);
		        cell9.setCellValue(objDtlList.getRemark());
		        
		        // --- Merge logic for Column 0 and Column 1 ---
		        String currentVoyageId = objDtlList.getVoyageId() + leg;
		        if (!prevVoyageId.isEmpty() && !prevVoyageId.equals(currentVoyageId)) {
		            excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 0, 0)); // col 0
		            excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 1, 1)); // col 1
		            prevRowCount = rowCount;
		        }
		        prevVoyageId = currentVoyageId;

		        rowCount++;
		    }

		    // Merge the last set for columns 0 and 1
		    if (!prevVoyageId.isEmpty()) {
		        excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 0, 0));
		        excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 1, 1));
		    }
		    
		    // Merge the last leg group for column 3
		    if (prevLegStartRow < rowCount - 1) {
		        excelSheet.addMergedRegion(new CellRangeAddress(prevLegStartRow, rowCount - 1, 4, 4));
		    }
		    
		    setExcelFodder(excelSheet, my_style3, rowCount);
		} catch (Exception e) {
		    e.printStackTrace();
		}
	}
	
	
	////////////////////////////////////////////////SET EXCEL ROWS IMR////////////////////////////////////////////////////

	public void setExcelRowsNewIMR(HSSFSheet excelSheet, ScheduleVoyageResultBean scheduleVoyageResultBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3
			, HSSFCellStyle apStyle, HSSFCellStyle cycleStyle) {
		int rowCount = 4;
		int prevRowCount = 4;
		String voyageId = "";
	

		
		try {
		    //  Biff8EncryptionKey.setCurrentUserPassword("12fga232vhe12132dae214312421"); 
		    List<VoyageScheduleDtlBean> voyageScheduleDtlList = scheduleVoyageResultBean.getVoyageScheduleDtlList();

		    String prevCycle = "";
		    int prevCycleStartRow = rowCount;
		    
		    String prevVoyageId = "";
		    String prevLeg = ""; // Track previous leg value
		    //int prevLegStartRow = 0;
		    int prevLegStartRow = rowCount;// Track starting row for current leg group
		    
		 // Custom vessel order mapping per cycle
		 /*   Map<String, List<String>> cycleVesselOrder = new HashMap<>();

		    cycleVesselOrder.put("CYCLE - 16", Arrays.asList(
		            "STAR BLESSING",
		            "MARSALINER IVY",
		            "GUO FU MIN QIANG",
		            "CUL KLNAG"
		    ));

		    cycleVesselOrder.put("CYCLE - 17", Arrays.asList(
		            "STAR BLESSING",
		            "FOLK JAZAN",
		            "MARSALINER IVY",
		            "CUL KLNAG",
		            "KR TASMAN"
		    ));

		    cycleVesselOrder.put("CYCLE - 18", Arrays.asList(
		            "STAR BLESSING",
		            "FOLK JAZAN",
		            "MARSALINER IVY",
		            "KR TASMAN"
		    ));*/


		    // Sort list based on Cycle and Vessel custom order
		   /* voyageScheduleDtlList.sort((o1, o2) -> {

		        String cycle1 = o1.getCycle();
		        String cycle2 = o2.getCycle();

		        // 1️⃣ First sort by cycle
		        int cycleCompare = cycle1.compareTo(cycle2);
		        if (cycleCompare != 0) {
		            return cycleCompare;
		        }

		        // 2️⃣ Then sort by custom vessel order inside that cycle
		        List<String> vesselOrder = cycleVesselOrder.get(cycle1);

		        if (vesselOrder != null) {
		            int index1 = vesselOrder.indexOf(o1.getVesselName());
		            int index2 = vesselOrder.indexOf(o2.getVesselName());

		            // If vessel not found in list, push to bottom
		            if (index1 == -1) index1 = Integer.MAX_VALUE;
		            if (index2 == -1) index2 = Integer.MAX_VALUE;

		            return Integer.compare(index1, index2);
		        }

		        // Default fallback
		        return o1.getVesselName().compareTo(o2.getVesselName());
		    });*/
		    
		    for (VoyageScheduleDtlBean objDtlList : voyageScheduleDtlList) {
		        HSSFCellStyle style;
		        if(!CommonUtil.returnEmptyForNull(objDtlList.getVoyageFlag()).isEmpty() && 
		           objDtlList.getVoyageFlag().equalsIgnoreCase("actualVoyage")) {
		            style = apStyle;
		        } else {
		            style = my_style2;
		        }
		        style.setLocked(true);
		        style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		        style.setBorderBottom((short)5);
		        style.setBorderTop((short)5);
		        style.setTopBorderColor(IndexedColors.BLACK.getIndex());

		        Row row1 = excelSheet.createRow(rowCount);
		        row1.setHeight((short) 350);

		        String leg = "";
//		        if ("JJS".equals(scheduleVoyageResultBean.getVesselScheduleList().getServiceCode())) {
//		            leg = (objDtlList.getLeg() != null && !objDtlList.getLeg().isEmpty()) ? 
//		                   ((objDtlList.getLeg().charAt(0) == '0') ? "" : objDtlList.getLeg().charAt(0) + "") : "";
//		        }
//
//		        String voyNoo = CharMatcher.inRange('0', '9').retainFrom(objDtlList.getVoyageId());
//		        if(objDtlList.getVesselCode().contains("BUXC") && Integer.parseInt(voyNoo) >= 2 && leg.matches("S|E")){
//		            objDtlList.setVoyageId("2" + objDtlList.getVoyageId().substring(1));
//		        }

		        
		        Cell cell0 = row1.createCell(0);
		        cell0.setCellStyle(cycleStyle);
		      cell0.setCellValue(objDtlList.getCycle());
		        
		        // --- Column 0 ---
		        Cell cell1 = row1.createCell(1);
		        cell1.setCellStyle(style);
		        cell1.setCellValue(objDtlList.getServiceCode());
		      
		      // --- Column 1 ---
		        Cell cell2 = row1.createCell(2);
		        cell2.setCellStyle(style);
		        cell2.setCellValue(objDtlList.getVesselName());
		        
		        String CombinedValue = objDtlList.getVesselCode()+objDtlList.getVoyageId();
		        
		        // --- Column 2 (VesselName + VesselCode + VoyageId + leg) ---
		        Cell cell3 = row1.createCell(3);
		        style.setWrapText(true);
		        cell3.setCellStyle(style);
		        cell3.setCellValue(CombinedValue);

		        // --- Other columns ---
//		        SimpleDateFormat existFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
//		        SimpleDateFormat sformat = new SimpleDateFormat("E dd/MM/yyyy HH:mm");
//		        SimpleDateFormat existFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		        SimpleDateFormat existFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");


		     // Output format
		     SimpleDateFormat sformat = new SimpleDateFormat("E dd/MM/yyyy HH:mm");
		        Date eta = existFormat.parse(objDtlList.getEta());
		        Date etb = existFormat.parse(objDtlList.getEtb());
		        Date ets = existFormat.parse(objDtlList.getEts());
		        
//		        
//		     // 2. Initialize Calendar with ETA
//		        Calendar cal = Calendar.getInstance();
//		        cal.setTime(eta);
//
//		        // --- CALCULATE ETB (ETA + Berthing Time) ---
//		        // Get values from your object (handle nulls by defaulting to 0)
//		        int berthHour = objDtlList.getBerthingHour() != null  ? Integer.parseInt(objDtlList.getBerthingHour()) : 0;
//
//		int berthMin = objDtlList.getBerthingMin() != null ? Integer.parseInt(objDtlList.getBerthingMin())  : 0;
//
//
//		        // Add Berthing Time to ETA
//		        cal.add(Calendar.HOUR_OF_DAY, berthHour);
//		        cal.add(Calendar.MINUTE, berthMin);
//		        
//		        // Get the calculated ETB
//		        Date etb = cal.getTime();
//
//
//		        int portHour = objDtlList.getPortHour() != null ? Integer.parseInt(objDtlList.getPortHour()) : 0;
//		        int portMin = objDtlList.getPortMin() != null ? Integer.parseInt(objDtlList.getPortMin()) : 0;
//
//		        cal.add(Calendar.HOUR_OF_DAY, portHour);
//		        cal.add(Calendar.MINUTE, portMin);
//
//		        // Get the calculated ETS
//		        Date ets = cal.getTime();


//		        Cell cell4 = row1.createCell(4);
//		        cell4.setCellStyle(style);
//		        cell4.setCellValue(objDtlList.getStartPort());
		        
		     // --- Column 4 (Port ISO - NEW COLUMN) ---
		        Cell cell4 = row1.createCell(4);
		        cell4.setCellStyle(style);
		        cell4.setCellValue(objDtlList.getPortiso());

		        // --- Column 5 (Start Port) ---
		        Cell cell5StartPort = row1.createCell(5);
		        cell5StartPort.setCellStyle(style);
		        cell5StartPort.setCellValue(objDtlList.getStartPort());

		        // --- Column 4 (Leg) - Handle unique continuous values ---
		        Cell cell5 = row1.createCell(6);
		        cell5.setCellStyle(style);
		        
		        String currentLeg = objDtlList.getLeg();
		        
		        if (currentLeg == null || currentLeg.equals("0")) {
		            currentLeg = "";
		        }
		        
		        
		        // Check if leg value changed from previous row
		        if (!prevLeg.equals(currentLeg)) {
		            // If previous leg exists and we have multiple rows with same leg, merge them
		            if (prevLegStartRow < rowCount - 1) {
		                excelSheet.addMergedRegion(new CellRangeAddress(prevLegStartRow, rowCount - 1, 6, 6));
		            }
		            
		            // Set the new leg value and show it
		           // cell4.setCellValue(currentLeg);
		            cell5.setCellValue(currentLeg.isEmpty() ? " " : currentLeg);
		            prevLegStartRow = rowCount; // Start new group from current row
		        } else {
		            // Same leg as previous row, leave cell empty (will be merged later)
		            //cell4.setCellValue("");
		        	if (rowCount == prevLegStartRow)
		        	    cell5.setCellValue(currentLeg.isEmpty() ? " " : currentLeg);
		        	else
		        	    cell5.setCellValue("");
		        }
		        prevLeg = currentLeg;
		        //isFirstRow = false;

		        Cell cell6 = row1.createCell(7);
		        cell6.setCellStyle(style);
		        cell6.setCellValue(sformat.format(eta));

		        // --- Column 5 (ETB) ---
		        Cell cell7 = row1.createCell(8);
		        cell7.setCellStyle(style);
		        cell7.setCellValue(sformat.format(etb));

		        // --- Column 6 (ETS) ---
		        Cell cell8 = row1.createCell(9);
		        cell8.setCellStyle(style);
		        cell8.setCellValue(sformat.format(ets));

		        // --- Column 7 (Rotation) ---
		        Cell cell9 = row1.createCell(10);
		        cell9.setCellStyle(style);
		        cell9.setCellValue(objDtlList.getRotationNo());

		        // --- Column 8 (Remarks) ---
		        Cell cell10 = row1.createCell(11);
		        cell10.setCellStyle(style);
		        cell10.setCellValue(objDtlList.getRemark());
		        
//		        // --- Merge logic for Column 0 and Column 1 ---
		        
		        String currentCycle = objDtlList.getCycle();

		        if (!prevCycle.isEmpty() && !prevCycle.equals(currentCycle)) {
		            excelSheet.addMergedRegion(
		                new CellRangeAddress(prevCycleStartRow, rowCount - 1, 0, 0)
		            );
		            prevCycleStartRow = rowCount;
		        }

		        prevCycle = currentCycle;

		        
		        String currentVoyageId = objDtlList.getVesselCode() + objDtlList.getVoyageId();
		        if (!prevVoyageId.isEmpty() && !prevVoyageId.equals(currentVoyageId)) {		        	
		            excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 1, 1)); // col1
		            excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 2, 2)); // col2
		            excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 3, 3));
		            prevRowCount = rowCount;
		        }
		        prevVoyageId = currentVoyageId;

		        rowCount++;
		    }



//		    // Merge the last set for columns 0 and 1
		    
		    if (!prevCycle.isEmpty() && rowCount - 1 > prevCycleStartRow) {
		        excelSheet.addMergedRegion(new CellRangeAddress(prevCycleStartRow, rowCount - 1, 0, 0));
		    }

		    // 2. Final Merge for Service, Vessel, Voyage (Columns 1, 2, 3)
		    if (!prevVoyageId.isEmpty() && rowCount - 1 > prevRowCount) {
		        excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 1, 1));
		        excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 2, 2));
		        excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 3, 3));
		    }
		    
		    // Merge the last leg group for column 5
		    if (prevLegStartRow < rowCount - 1) {
		        excelSheet.addMergedRegion(new CellRangeAddress(prevLegStartRow, rowCount - 1, 6, 6));
		    }
		    
		    setExcelFodderNew(excelSheet, my_style3, rowCount);
		} catch (Exception e) {
		    e.printStackTrace();
		}
	}
	
	
	////////////////////////////////////////////////SET EXCEL ROWS IMR////////////////////////////////////////////////////
	
	
	
	public void setExcelRowsNew(HSSFSheet excelSheet, ScheduleVoyageResultBean scheduleVoyageResultBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3
			, HSSFCellStyle apStyle, HSSFCellStyle cycleStyle) {
		int rowCount = 4;
		int prevRowCount = 4;
		String voyageId = "";
	

		
		try {
		    //  Biff8EncryptionKey.setCurrentUserPassword("12fga232vhe12132dae214312421"); 
		    List<VoyageScheduleDtlBean> voyageScheduleDtlList = scheduleVoyageResultBean.getVoyageScheduleDtlList();

		    String prevCycle = "";
		    int prevCycleStartRow = rowCount;
		    
		    String prevVoyageId = "";
		    String prevLeg = ""; // Track previous leg value
		    //int prevLegStartRow = 0;
		    int prevLegStartRow = rowCount;// Track starting row for current leg group
		    
		 // Custom vessel order mapping per cycle
		    Map<String, List<String>> cycleVesselOrder = new HashMap<>();

		    cycleVesselOrder.put("CYCLE - 16", Arrays.asList(
		            "STAR BLESSING",
		            "MARSALINER IVY",
		            "GUO FU MIN QIANG",
		            "CUL KLNAG"
		    ));

		    cycleVesselOrder.put("CYCLE - 17", Arrays.asList(
		            "STAR BLESSING",
		            "FOLK JAZAN",
		            "MARSALINER IVY",
		            "CUL KLNAG",
		            "KR TASMAN"
		    ));

		    cycleVesselOrder.put("CYCLE - 18", Arrays.asList(
		            "STAR BLESSING",
		            "FOLK JAZAN",
		            "MARSALINER IVY",
		            "KR TASMAN"
		    ));


		    // Sort list based on Cycle and Vessel custom order
		    voyageScheduleDtlList.sort((o1, o2) -> {

		        String cycle1 = o1.getCycle();
		        String cycle2 = o2.getCycle();

		        // 1️⃣ First sort by cycle
		        int cycleCompare = cycle1.compareTo(cycle2);
		        if (cycleCompare != 0) {
		            return cycleCompare;
		        }

		        // 2️⃣ Then sort by custom vessel order inside that cycle
		        List<String> vesselOrder = cycleVesselOrder.get(cycle1);

		        if (vesselOrder != null) {
		            int index1 = vesselOrder.indexOf(o1.getVesselName());
		            int index2 = vesselOrder.indexOf(o2.getVesselName());

		            // If vessel not found in list, push to bottom
		            if (index1 == -1) index1 = Integer.MAX_VALUE;
		            if (index2 == -1) index2 = Integer.MAX_VALUE;

		            return Integer.compare(index1, index2);
		        }

		        // Default fallback
		        return o1.getVesselName().compareTo(o2.getVesselName());
		    });
		    
		    for (VoyageScheduleDtlBean objDtlList : voyageScheduleDtlList) {
		        HSSFCellStyle style;
		        if(!CommonUtil.returnEmptyForNull(objDtlList.getVoyageFlag()).isEmpty() && 
		           objDtlList.getVoyageFlag().equalsIgnoreCase("actualVoyage")) {
		            style = apStyle;
		        } else {
		            style = my_style2;
		        }
		        style.setLocked(true);
		        style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
		        style.setBorderBottom((short)5);
		        style.setBorderTop((short)5);
		        style.setTopBorderColor(IndexedColors.BLACK.getIndex());

		        Row row1 = excelSheet.createRow(rowCount);
		        row1.setHeight((short) 350);

		        String leg = "";
//		        if ("JJS".equals(scheduleVoyageResultBean.getVesselScheduleList().getServiceCode())) {
//		            leg = (objDtlList.getLeg() != null && !objDtlList.getLeg().isEmpty()) ? 
//		                   ((objDtlList.getLeg().charAt(0) == '0') ? "" : objDtlList.getLeg().charAt(0) + "") : "";
//		        }
//
//		        String voyNoo = CharMatcher.inRange('0', '9').retainFrom(objDtlList.getVoyageId());
//		        if(objDtlList.getVesselCode().contains("BUXC") && Integer.parseInt(voyNoo) >= 2 && leg.matches("S|E")){
//		            objDtlList.setVoyageId("2" + objDtlList.getVoyageId().substring(1));
//		        }

		        
		        Cell cell0 = row1.createCell(0);
		        cell0.setCellStyle(cycleStyle);
		      cell0.setCellValue(objDtlList.getCycle());
		        
		        // --- Column 0 ---
		        Cell cell1 = row1.createCell(1);
		        cell1.setCellStyle(style);
		        cell1.setCellValue(objDtlList.getServiceCode());
		      
		      // --- Column 1 ---
		        Cell cell2 = row1.createCell(2);
		        cell2.setCellStyle(style);
		        cell2.setCellValue(objDtlList.getVesselName());
		        
		        String CombinedValue = objDtlList.getVesselCode()+objDtlList.getVoyageId();
		        
		        // --- Column 2 (VesselName + VesselCode + VoyageId + leg) ---
		        Cell cell3 = row1.createCell(3);
		        style.setWrapText(true);
		        cell3.setCellStyle(style);
		        cell3.setCellValue(CombinedValue);

		        // --- Other columns ---
//		        SimpleDateFormat existFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
//		        SimpleDateFormat sformat = new SimpleDateFormat("E dd/MM/yyyy HH:mm");
//		        SimpleDateFormat existFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
		        SimpleDateFormat existFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");


		     // Output format
		     SimpleDateFormat sformat = new SimpleDateFormat("E dd/MM/yyyy HH:mm");
		        Date eta = existFormat.parse(objDtlList.getEta());
		        Date etb = existFormat.parse(objDtlList.getEtb());
		        Date ets = existFormat.parse(objDtlList.getEts());
		        
//		        
//		     // 2. Initialize Calendar with ETA
//		        Calendar cal = Calendar.getInstance();
//		        cal.setTime(eta);
//
//		        // --- CALCULATE ETB (ETA + Berthing Time) ---
//		        // Get values from your object (handle nulls by defaulting to 0)
//		        int berthHour = objDtlList.getBerthingHour() != null  ? Integer.parseInt(objDtlList.getBerthingHour()) : 0;
//
//		int berthMin = objDtlList.getBerthingMin() != null ? Integer.parseInt(objDtlList.getBerthingMin())  : 0;
//
//
//		        // Add Berthing Time to ETA
//		        cal.add(Calendar.HOUR_OF_DAY, berthHour);
//		        cal.add(Calendar.MINUTE, berthMin);
//		        
//		        // Get the calculated ETB
//		        Date etb = cal.getTime();
//
//
//		        int portHour = objDtlList.getPortHour() != null ? Integer.parseInt(objDtlList.getPortHour()) : 0;
//		        int portMin = objDtlList.getPortMin() != null ? Integer.parseInt(objDtlList.getPortMin()) : 0;
//
//		        cal.add(Calendar.HOUR_OF_DAY, portHour);
//		        cal.add(Calendar.MINUTE, portMin);
//
//		        // Get the calculated ETS
//		        Date ets = cal.getTime();


//		        Cell cell4 = row1.createCell(4);
//		        cell4.setCellStyle(style);
//		        cell4.setCellValue(objDtlList.getStartPort());
		        
		     // --- Column 4 (Port ISO - NEW COLUMN) ---
		        Cell cell4 = row1.createCell(4);
		        cell4.setCellStyle(style);
		        cell4.setCellValue(objDtlList.getPortiso());

		        // --- Column 5 (Start Port) ---
		        Cell cell5StartPort = row1.createCell(5);
		        cell5StartPort.setCellStyle(style);
		        cell5StartPort.setCellValue(objDtlList.getStartPort());

		        // --- Column 4 (Leg) - Handle unique continuous values ---
		        Cell cell5 = row1.createCell(6);
		        cell5.setCellStyle(style);
		        
		        String currentLeg = objDtlList.getLeg();
		        
		        if (currentLeg == null || currentLeg.equals("0")) {
		            currentLeg = "";
		        }
		        
		        
		        // Check if leg value changed from previous row
		        if (!prevLeg.equals(currentLeg)) {
		            // If previous leg exists and we have multiple rows with same leg, merge them
		            if (prevLegStartRow < rowCount - 1) {
		                excelSheet.addMergedRegion(new CellRangeAddress(prevLegStartRow, rowCount - 1, 6, 6));
		            }
		            
		            // Set the new leg value and show it
		           // cell4.setCellValue(currentLeg);
		            cell5.setCellValue(currentLeg.isEmpty() ? " " : currentLeg);
		            prevLegStartRow = rowCount; // Start new group from current row
		        } else {
		            // Same leg as previous row, leave cell empty (will be merged later)
		            //cell4.setCellValue("");
		        	if (rowCount == prevLegStartRow)
		        	    cell5.setCellValue(currentLeg.isEmpty() ? " " : currentLeg);
		        	else
		        	    cell5.setCellValue("");
		        }
		        prevLeg = currentLeg;
		        //isFirstRow = false;

		        Cell cell6 = row1.createCell(7);
		        cell6.setCellStyle(style);
		        cell6.setCellValue(sformat.format(eta));

		        // --- Column 5 (ETB) ---
		        Cell cell7 = row1.createCell(8);
		        cell7.setCellStyle(style);
		        cell7.setCellValue(sformat.format(etb));

		        // --- Column 6 (ETS) ---
		        Cell cell8 = row1.createCell(9);
		        cell8.setCellStyle(style);
		        cell8.setCellValue(sformat.format(ets));

		        // --- Column 7 (Rotation) ---
		        Cell cell9 = row1.createCell(10);
		        cell9.setCellStyle(style);
		        cell9.setCellValue(objDtlList.getRotationNo());

		        // --- Column 8 (Remarks) ---
		        Cell cell10 = row1.createCell(11);
		        cell10.setCellStyle(style);
		        cell10.setCellValue(objDtlList.getRemark());
		        
//		        // --- Merge logic for Column 0 and Column 1 ---
		        
		        String currentCycle = objDtlList.getCycle();

		        if (!prevCycle.isEmpty() && !prevCycle.equals(currentCycle)) {
		            excelSheet.addMergedRegion(
		                new CellRangeAddress(prevCycleStartRow, rowCount - 1, 0, 0)
		            );
		            prevCycleStartRow = rowCount;
		        }

		        prevCycle = currentCycle;

		        
		        String currentVoyageId = objDtlList.getVesselCode() + objDtlList.getVoyageId();
		        if (!prevVoyageId.isEmpty() && !prevVoyageId.equals(currentVoyageId)) {		        	
		            excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 1, 1)); // col1
		            excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 2, 2)); // col2
		            excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 3, 3));
		            prevRowCount = rowCount;
		        }
		        prevVoyageId = currentVoyageId;

		        rowCount++;
		    }



//		    // Merge the last set for columns 0 and 1
		    
		    if (!prevCycle.isEmpty() && rowCount - 1 > prevCycleStartRow) {
		        excelSheet.addMergedRegion(new CellRangeAddress(prevCycleStartRow, rowCount - 1, 0, 0));
		    }

		    // 2. Final Merge for Service, Vessel, Voyage (Columns 1, 2, 3)
		    if (!prevVoyageId.isEmpty() && rowCount - 1 > prevRowCount) {
		        excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 1, 1));
		        excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 2, 2));
		        excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 3, 3));
		    }
		    
		    // Merge the last leg group for column 5
		    if (prevLegStartRow < rowCount - 1) {
		        excelSheet.addMergedRegion(new CellRangeAddress(prevLegStartRow, rowCount - 1, 6, 6));
		    }
		    
		    setExcelFodderNew(excelSheet, my_style3, rowCount);
		} catch (Exception e) {
		    e.printStackTrace();
		}
	}
	
	public void setExcelRowsNew1(HSSFSheet excelSheet, ScheduleVoyageResultBean scheduleVoyageResultBean, HSSFCellStyle my_style2, HSSFCellStyle my_style3
			, HSSFCellStyle apStyle, String serviceNo) {

		int rowCount = 4;
		int prevRowCount = 4;
		String voyageId = "";
	

		
		try {
		    //  Biff8EncryptionKey.setCurrentUserPassword("12fga232vhe12132dae214312421"); 
			List<VoyageScheduleDtlBean> combinedList = new ArrayList<>();

			

			if (scheduleVoyageResultBean.getActualVoyageScheduleDtlList() != null) {
			    combinedList.addAll(scheduleVoyageResultBean.getActualVoyageScheduleDtlList());
			}
			if (scheduleVoyageResultBean.getVoyageScheduleDtlList() != null) {
			    combinedList.addAll(scheduleVoyageResultBean.getVoyageScheduleDtlList());
			}
			List<VoyageScheduleDtlBean> voyageScheduleDtlList = combinedList;
			String prevSource = "";
		    String prevVoyageId = "";
		    String prevLeg = ""; // Track previous leg value
		    //int prevLegStartRow = 0;
		    int prevLegStartRow = rowCount;// Track starting row for current leg group
		    
		    for (VoyageScheduleDtlBean objDtlList : voyageScheduleDtlList) {
		    	
		    	String currentSource = objDtlList.getVoyageFlag();
		        HSSFCellStyle style;
		        if(!CommonUtil.returnEmptyForNull(objDtlList.getVoyageFlag()).isEmpty() && 
		           objDtlList.getVoyageFlag().equalsIgnoreCase("actualVoyage")) {
		            style = apStyle;
		        } else {
		            style = my_style2;
		        }
		        style.setLocked(true);
		        style.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
		        style.setBorderBottom((short)5);
		        style.setBorderTop((short)5);
		        style.setTopBorderColor(IndexedColors.BLACK.getIndex());

		        Row row1 = excelSheet.createRow(rowCount);
		        row1.setHeight((short) 350);

		        String leg = "";
//		        if ("JJS".equals(scheduleVoyageResultBean.getVesselScheduleList().getServiceCode())) {
//		            leg = (objDtlList.getLeg() != null && !objDtlList.getLeg().isEmpty()) ? 
//		                   ((objDtlList.getLeg().charAt(0) == '0') ? "" : objDtlList.getLeg().charAt(0) + "") : "";
//		        }
//
//		        String voyNoo = CharMatcher.inRange('0', '9').retainFrom(objDtlList.getVoyageId());
//		        if(objDtlList.getVesselCode().contains("BUXC") && Integer.parseInt(voyNoo) >= 2 && leg.matches("S|E")){
//		            objDtlList.setVoyageId("2" + objDtlList.getVoyageId().substring(1));
//		        }

		        // --- Column 0 ---
		        Cell cell0 = row1.createCell(0);
		        cell0.setCellStyle(style);
		      cell0.setCellValue(serviceNo);
		      
		      // --- Column 1 ---
//		        Cell cell1 = row1.createCell(1);
//		        cell1.setCellStyle(style);
//		      cell1.setCellValue(objDtlList.getVesselCode());
		        
		        String CombinedValue = objDtlList.getVesselCode()+objDtlList.getVoyageId();
		        
		        // --- Column 2 (VesselName + VesselCode + VoyageId + leg) ---
		        Cell cell1 = row1.createCell(1);
		        style.setWrapText(true);
		        cell1.setCellStyle(style);
		        cell1.setCellValue(CombinedValue);

		        // --- Other columns ---
		        SimpleDateFormat existFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
		        SimpleDateFormat sformat = new SimpleDateFormat("E dd/MM/yyyy HH:mm");
		        Date eta = existFormat.parse(objDtlList.getEta());
//		        Date etb = existFormat.parse(objDtlList.getEtb());
//		        Date ets = existFormat.parse(objDtlList.getEts());
		        
		        
		     // 2. Initialize Calendar with ETA
		        Calendar cal = Calendar.getInstance();
		        cal.setTime(eta);

		        // --- CALCULATE ETB (ETA + Berthing Time) ---
		        // Get values from your object (handle nulls by defaulting to 0)
		        int berthHour = objDtlList.getBerthingHour() != null  ? Integer.parseInt(objDtlList.getBerthingHour()) : 0;

		int berthMin = objDtlList.getBerthingMin() != null ? Integer.parseInt(objDtlList.getBerthingMin())  : 0;


		        // Add Berthing Time to ETA
		        cal.add(Calendar.HOUR_OF_DAY, berthHour);
		        cal.add(Calendar.MINUTE, berthMin);
		        
		        // Get the calculated ETB
		        Date etb = cal.getTime();


		        int portHour = objDtlList.getPortHour() != null ? Integer.parseInt(objDtlList.getPortHour()) : 0;
		        int portMin = objDtlList.getPortMin() != null ? Integer.parseInt(objDtlList.getPortMin()) : 0;

		        cal.add(Calendar.HOUR_OF_DAY, portHour);
		        cal.add(Calendar.MINUTE, portMin);

		        // Get the calculated ETS
		        Date ets = cal.getTime();


		        Cell cell2 = row1.createCell(2);
		        cell2.setCellStyle(style);
		        cell2.setCellValue(objDtlList.getStartPort());

		        // --- Column 4 (Leg) - Handle unique continuous values ---
		        Cell cell3 = row1.createCell(3);
		        cell3.setCellStyle(style);
		        
		        String currentLeg = objDtlList.getLeg();
		        
		        if (currentLeg == null || currentLeg.equals("0")) {
		            currentLeg = "";
		        }
		        
		        
		        // Check if leg value changed from previous row
		        if (!prevLeg.equals(currentLeg)) {
		            // If previous leg exists and we have multiple rows with same leg, merge them
		            if (prevLegStartRow < rowCount - 1) {
		                excelSheet.addMergedRegion(new CellRangeAddress(prevLegStartRow, rowCount - 1, 4, 4));
		            }
		            
		            // Set the new leg value and show it
		           // cell4.setCellValue(currentLeg);
		            cell3.setCellValue(currentLeg.isEmpty() ? " " : currentLeg);
		            prevLegStartRow = rowCount; // Start new group from current row
		        } else {
		            // Same leg as previous row, leave cell empty (will be merged later)
		            //cell4.setCellValue("");
		        	if (rowCount == prevLegStartRow)
		        	    cell3.setCellValue(currentLeg.isEmpty() ? " " : currentLeg);
		        	else
		        	    cell3.setCellValue("");
		        }
		        prevLeg = currentLeg;
		        //isFirstRow = false;

		        Cell cell4 = row1.createCell(4);
		        cell4.setCellStyle(style);
		        cell4.setCellValue(sformat.format(eta));

		        // --- Column 5 (ETB) ---
		        Cell cell5 = row1.createCell(5);
		        cell5.setCellStyle(style);
		        cell5.setCellValue(sformat.format(etb));

		        // --- Column 6 (ETS) ---
		        Cell cell6 = row1.createCell(6);
		        cell6.setCellStyle(style);
		        cell6.setCellValue(sformat.format(ets));

		        // --- Column 7 (Rotation) ---
		        Cell cell7 = row1.createCell(7);
		        cell7.setCellStyle(style);
		        cell7.setCellValue(objDtlList.getRotationNo());

		        // --- Column 8 (Remarks) ---
		        Cell cell8 = row1.createCell(8);
		        cell8.setCellStyle(style);
		        cell8.setCellValue(objDtlList.getRemark());
		        
		        // --- Merge logic for Column 0 and Column 1 ---
		        String currentVoyageId = objDtlList.getVoyageId() + leg;
		        if (!prevVoyageId.isEmpty() && !prevVoyageId.equals(currentVoyageId)) {
		            excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 0, 0)); // col 0
		            excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 1, 1)); // col 1
		            prevRowCount = rowCount;
		        }
		        prevVoyageId = currentVoyageId;

		        rowCount++;
		        
		        
		    }



		    // Merge the last set for columns 0 and 1
		    if (!prevVoyageId.isEmpty()) {
		        excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 0, 0));
		        excelSheet.addMergedRegion(new CellRangeAddress(prevRowCount, rowCount - 1, 1, 1));
		    }
		    
		    // Merge the last leg group for column 3
		    if (prevLegStartRow < rowCount - 1) {
		        excelSheet.addMergedRegion(new CellRangeAddress(prevLegStartRow, rowCount - 1, 3, 3));
		    }
		    
		    setExcelFodder(excelSheet, my_style3, rowCount);
		} catch (Exception e) {
		    e.printStackTrace();
		}
		
	}

	

	@Override
	public VoyageScheduleDtlBean getDistance(String fromPort, String toPort, String serviceCode) throws Exception {
		return scheduleVoyageDAO.getDistance(fromPort, toPort, serviceCode);
	}

	@Override
	public ScheduleVoyageResultBean saveScheduleVoyage(ScheduleVoyageResultBean scheduleVoyageResultBean) throws Exception {
		return scheduleVoyageDAO.saveScheduleVoyage(scheduleVoyageResultBean);
	}

	@Override
	public List<VoyageScheduleDtlBean> getVoyageScheduleDtlList(String vessel_code, String service_code, List<VoyageScheduleDtlBean> portList, String speed,
			int actualVoyageLength, String lastActualVoyageId, String lastActualEts,String flag,String actulaVoyageIds) throws Exception {
		return scheduleVoyageDAO.getVoyageScheduleDtlList(vessel_code, service_code, portList, speed,
				actualVoyageLength, lastActualVoyageId, lastActualEts,flag,actulaVoyageIds);
	}
	
	@Override
	public List<VoyageScheduleDtlBean> getVoyageScheduleDtlList1(List<String> vesselCodes,List<String> serviceCodes,  List<VoyageScheduleDtlBean> portList, String speed,
			int actualVoyageLength, String lastActualVoyageId, String lastActualEts,String flag,String actulaVoyageIds) throws Exception {
		return scheduleVoyageDAO.getVoyageScheduleDtlList1(vesselCodes, serviceCodes, portList, speed,
				actualVoyageLength, lastActualVoyageId, lastActualEts,flag,actulaVoyageIds);
	}
	
	@Override
	public List<VoyageScheduleDtlBean> getIMRbasedSchedule(List<String> vesselCodes,List<String> serviceCodes,List<String> cycleList,  List<VoyageScheduleDtlBean> portList, String speed,
			int actualVoyageLength, String lastActualVoyageId, String lastActualEts,String flag,String actulaVoyageIds) throws Exception {
		return scheduleVoyageDAO.getIMRbasedSchedule(vesselCodes, serviceCodes, cycleList, portList, speed,
				actualVoyageLength, lastActualVoyageId, lastActualEts,flag,actulaVoyageIds);
	}
	
	@Override
	public List<VoyageScheduleDtlBean> getVoyageScheduleDtlListNonImr(List<String> vesselCodes,List<String> serviceCodes,  List<VoyageScheduleDtlBean> portList, String speed,
			int actualVoyageLength, String lastActualVoyageId, String lastActualEts,String flag,String actulaVoyageIds) throws Exception {
		return scheduleVoyageDAO.getVoyageScheduleDtlListNonImr(vesselCodes, serviceCodes, portList, speed,
				actualVoyageLength, lastActualVoyageId, lastActualEts,flag,actulaVoyageIds);
	}

	@Override
	public boolean deleteVoyage(VoyageScheduleDtlBean voyageScheduleDtlBean, String userId) {
		return scheduleVoyageDAO.deleteVoyage(voyageScheduleDtlBean, userId);
	}

	@Override
	public List<VoyageScheduleDtlBean> getActualVoyageDtlList(String vessel_code, String service_code, String flag) throws Exception {
		return scheduleVoyageDAO.getActualVoyageDtlList(vessel_code, service_code,flag);
	}
	
	
	@Override
	public List<VoyageScheduleDtlBean> getActualVoyageDtlList1(List<String> vesselCodes,List<String> serviceCodes, String flag) throws Exception {
		return scheduleVoyageDAO.getActualVoyageDtlList1(vesselCodes, serviceCodes,flag);
	}

	@Override
	public boolean approve(String vesselCode, String serviceCode, String userId) throws Exception {
		return scheduleVoyageDAO.approve(vesselCode, serviceCode, userId);
	}

	@Override
	public int getVoyageLength(String vesselCode) throws Exception {
		return scheduleVoyageDAO.getVoyageLength(vesselCode);
	}

	@Override
	public List<EmployeeBean> getAgentList(List<VoyageScheduleDtlBean> portList, String vesselCode, String serviceCode) {
		return scheduleVoyageDAO.getAgentList(portList, vesselCode, serviceCode);
	}
	@Override
	public List<EmployeeBean> getAgentList2(List<VoyageScheduleDtlBean> portList, String serviceCode) {
		return scheduleVoyageDAO.getAgentList2(portList,  serviceCode);
	}
	@Override
	public List<EmployeeBean> getEmail( String serviceCode) {
		return scheduleVoyageDAO.getEmail( serviceCode);
	}

	@Override
	public List<EmployeeBean> getAgentList1(List<VoyageScheduleDtlBean> portList, List<String> vesselCodes,List<String> serviceCodes ) {
		return scheduleVoyageDAO.getAgentList1(portList, vesselCodes, serviceCodes);
	}
	@Override
	public boolean sendMail(List<EmployeeBean> employeeList,VoyageScheduleDtlBean scheduleVoyageResultBean, String path, String fromMailId) {
		boolean result = false;
		int index = 0;
		try {
			Email email = new Email();
			StringBuffer st = new StringBuffer();
			String[] toEmailId = new String[employeeList.size()];
			for (EmployeeBean employeeBean : employeeList) {
				if (employeeBean.getEmailId() != null && !employeeBean.getEmailId().isEmpty()) {
					toEmailId[index] = employeeBean.getEmailId();
					System.out.println("toMailId ->" + toEmailId[index]);
					index++;
				}
			}
			SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat dt2= new SimpleDateFormat("ddMMyyyyHHmmss");
			 String imagename="/schedular"+dt2.format(new Date());
			 
			 /*HtmlImageGenerator imageGenerator = new HtmlImageGenerator();	  
		        imageGenerator.loadHtml(" Please find the attached file <br>"
		        		+ "<br>Scheduler Generated Date & Time : "+dt1.format(new Date())
		        		+" <br><br>Scheduler Generated By :"+userDetails.getUserId()+"-"+userDetails.getUsername()+"</span>");
		        imageGenerator.saveAsImage(path+imagename+".png");*/	
		      
		       
		        System.out.println(path);
		        
		       
		     
		        
			//email.setBodyHtml("<img src=\"cid:image\">");
			 System.out.println(email.getBodyHtml());
			email.setFromEmailAddress("cs-schedule@marsaocean.com");
			email.setToEmailAddress(toEmailId);
			email.setSubject( scheduleVoyageResultBean.getVesselName()  + " - VESSEL SCHEDULE - "  + scheduleVoyageResultBean.getServiceCode() + " SERVICE");
			
			st.append("<span style='font-size: 11pt;color: red;'>DO NOT REPLY TO THIS EMAIL ID. THIS IS A NO-REPLY EMAIL ADDRESS</span><br>"+"\n ");
			st.append("This is a system-generated mail.Please Do NOT reply to this mail ID.");
			email.setBodyHtml(st.toString());
			
			result = true;
			MailUtility.sendMailimage(email, path+"/scheduleVoyage.xls",path+imagename+".png");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	
	@Override
	public boolean sendMailIMR(List<EmployeeBean> employeeList, String serviceCode, String path, String fromMailId) {
	    boolean result = false;
	    try {
	        Email email = new Email();
	        List<String> toEmails = new ArrayList<>();
	        
	        for (EmployeeBean emp : employeeList) {
	            if (emp.getEmailId() != null && !emp.getEmailId().isEmpty()) {
	                toEmails.add(emp.getEmailId().trim());
	            }
	        }
	        SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat dt2= new SimpleDateFormat("ddMMyyyyHHmmss");
	        String imagename="/schedular"+dt2.format(new Date());
	        
	        if (toEmails.isEmpty()) return false;

	        // Subject line focuses ONLY on Service and Current Date
	        String subject = "IMR Based Schedule Voyage ";
	        email.setSubject(subject);
	        email.setFromEmailAddress("cs-schedule@marsaocean.com");
	        email.setToEmailAddress(toEmails.toArray(new String[0]));

	        StringBuilder st = new StringBuilder();
	        st.append("<span style='font-size: 11pt;color: red;'>DO NOT REPLY TO THIS EMAIL ID. THIS IS A NO-REPLY EMAIL ADDRESS</span><br>"+"\n ");
			st.append("This is a system-generated mail.Please Do NOT reply to this mail ID.");

	        email.setBodyHtml(st.toString());

	    //    String attachmentPath = path + "/scheduleVoyageIMR.xls";
	        
	        result = true;
			MailUtility.sendMailimage(email, path+"/scheduleVoyageIMR.xls",path+imagename+".png");
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return result;
	}
	
	@Override
	public boolean sendMailHorizontal(List<EmployeeBean> employeeList,VoyageScheduleDtlBean scheduleVoyageResultBean, String path, String fromMailId) {
		boolean result = false;
		int index = 0;
		try {
			Email email = new Email();
			StringBuffer st = new StringBuffer();
			String[] toEmailId = new String[employeeList.size()];
			for (EmployeeBean employeeBean : employeeList) {
				if (employeeBean.getEmailId() != null && !employeeBean.getEmailId().isEmpty()) {
					toEmailId[index] = employeeBean.getEmailId();
					System.out.println("toMailId ->" + toEmailId[index]);
					index++;
				}
			}
			SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat dt2= new SimpleDateFormat("ddMMyyyyHHmmss");
			 String imagename="/schedular"+dt2.format(new Date());
			 System.out.println(path);
			 System.out.println(email.getBodyHtml());
	
			email.setToEmailAddress(toEmailId);
			email.setSubject( "LongTerm ScheduleReport");
			
			st.append("<span style='font-size: 11pt;color: red;'>DO NOT REPLY TO THIS EMAIL ID. THIS IS A NO-REPLY EMAIL ADDRESS</span><br>"+"\n ");
			st.append("This is a system-generated mail.Please Do NOT reply to this mail ID.");
			email.setBodyHtml(st.toString());
			
			result = true;
			MailUtility.sendMailimage(email, path+"/LongTermScheduleReport.xlsx",path+imagename+".png");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
//	public boolean sendMailHTML(List<EmployeeBean> employeeList, ScheduleVoyageResultBean scheduleVoyageResultBean) {
//		boolean result = false;
//		int index = 0;
//		try {
//			Email email = new Email();
//			String[] toEmailId = new String[employeeList.size()];
//			for (EmployeeBean employeeBean : employeeList) {
//				if (employeeBean.getEmailId() != null && !employeeBean.getEmailId().isEmpty()) {
//					toEmailId[index] = employeeBean.getEmailId();
//					System.out.println("toMailId ->" + toEmailId[index]);
//					index++;
//				}
//			}
//			SimpleDateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
//			SimpleDateFormat dt2= new SimpleDateFormat("ddMMyyyyHHmmss");
//			
//			 System.out.println(email.getBodyHtml());
//			email.setToEmailAddress(toEmailId);
//			//email.setSubject("Schedule Voyage");
//			result = true;
//			
//			//MailUtility.sendMailHTML(email,scheduleVoyageResultBean);
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		return result;
//	}
	
	public boolean sendMailHTML(
	        List<EmployeeBean> employeeList,
	        ScheduleVoyageResultBean scheduleVoyageResultBean) {

	    boolean result = false;

	    try {
	        Email email = new Email();

	        // 1. Collect ONLY valid emails
	        List<String> validEmails = new ArrayList<>();

	        for (EmployeeBean employeeBean : employeeList) {
	            if (employeeBean.getEmailId() != null &&
	                !employeeBean.getEmailId().trim().isEmpty()) {

	                validEmails.add(employeeBean.getEmailId().trim());
	                System.out.println("toMailId -> " + employeeBean.getEmailId());
	            }
	        }

	        // No recipients → no mail
	        if (validEmails.isEmpty()) {
	            return false;
	        }
	        email.setFromEmailAddress("cs-schedule@marsaocean.com");
	        email.setToEmailAddress(validEmails.toArray(new String[0]));

	        // 2. Build subject
	        String subject;

	        if (scheduleVoyageResultBean.getMailSubject() != null) {

	            // IMR or any future override
	            subject = scheduleVoyageResultBean.getMailSubject();

	        } else {

	            String vesselName =
	                    scheduleVoyageResultBean.getVesselScheduleList().getVesselName();
	            String serviceCode =
	                    scheduleVoyageResultBean.getVesselScheduleList().getServiceCode();

	            String scheduleDate =
	                    LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

	            subject = "VESSEL SCHEDULE // " + vesselName.toUpperCase()
	                    + " VESSEL SCHEDULE // " + serviceCode + " - " + scheduleDate;
	        }

	        email.setSubject(subject);

	        
	      // 3. Build HTML
	        StringBuilder html = new StringBuilder();

	        html.append("<html><body>");
	        html.append("<table width='100%' cellspacing='0' cellpadding='0' style='border-collapse:collapse;'>");

	        html.append(ScheduleVoyageServiceImpl.buildMailHeaderHtml(scheduleVoyageResultBean));
	        html.append(ScheduleVoyageServiceImpl.buildTableHeaderHtml(scheduleVoyageResultBean.getVesselScheduleList().getServiceCode()));
	        html.append(ScheduleVoyageServiceImpl.buildTableRowsHtml(scheduleVoyageResultBean));
	        html.append(ScheduleVoyageServiceImpl.buildMailFooterHtml(scheduleVoyageResultBean.getVesselScheduleList().getServiceCode()));

	        html.append(
	            "<tr><td colspan='100%' style='font-family:Arial,sans-serif;" +
	            "font-size:10pt;font-weight:bold;color:#262626;text-align:center;" +
	            "padding:12px 6px 6px 6px;'>" +
	            "***This is a System Generated email***" +
	            "</td></tr>"
	        );

	        html.append("</table></body></html>");
	        email.setBodyHtml(html.toString());

	        // 4. SEND (only now mark success)
	        MailUtility.sendMail(email,"");
	        result = true;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return result;
	}


	private static String fmtDate(String value,
            SimpleDateFormat inFmt,
            SimpleDateFormat outFmt) {
		try {
		if (value == null || value.trim().isEmpty()) return "&nbsp;";
		return outFmt.format(inFmt.parse(value));
		} catch (Exception e) {
		return "&nbsp;";
		}
}

	
	public static String buildTableHeaderHtml(String serviceCode) {

	    String headerStyle =
	        "border:1px solid #000000;" +
	        "background:#ccffcc;" +
	        "color:#000000;" +
	        "font-weight:bold;" +
	        "text-align:center;" +
	        "font-family:Arial;" +
	        "font-size:13px;" +
	        "padding:6px;";

	    StringBuilder sb = new StringBuilder();

	    sb.append("<tr>");
	    if ("IMR".equalsIgnoreCase(serviceCode)) {
	        sb.append(th("Cycle", headerStyle));
	    }
	    if ("IMR".equalsIgnoreCase(serviceCode)) {
	        sb.append(th("Vessel Name", headerStyle));
	    }
	    else {
		    sb.append(th("Service", headerStyle));
	    }
	    sb.append(th("Voyage", headerStyle));
	    sb.append(th("Port", headerStyle));
	    sb.append(th("ETA / Arrival", headerStyle));
	    sb.append(th("ETB / Berthing", headerStyle));
	    sb.append(th("ETD / Sailing", headerStyle));
	    sb.append(th("Rotation", headerStyle));
	    sb.append(th("Remarks", headerStyle));
	    sb.append("</tr>");

	    return sb.toString();
	}

	public static String buildMailHeaderHtml(
	        ScheduleVoyageResultBean scheduleVoyageResultBean) {

	    String leftLogoUrl  = "https://www.marsaocean.com/images/logo.png";
	    String rightLogoUrl = "https://www.marsaocean.com/images/logo.png";

	    String vesselName  = scheduleVoyageResultBean
	            .getVesselScheduleList().getVesselName();
	    String serviceCode = scheduleVoyageResultBean
	            .getVesselScheduleList().getServiceCode();

	    boolean isIMR = "IMR".equalsIgnoreCase(serviceCode);

	    String topBottomBorder = "border-top:1px solid #000;border-bottom:1px solid #000;";
	    String leftBorder  = "border-left:1px solid #000;";
	    String rightBorder = "border-right:1px solid #000;";

	    String titleText =
	            isIMR
	            ? "IMR SERVICE - VESSEL SCHEDULE"
	            : vesselName + " - VESSEL SCHEDULE - " + serviceCode + " - SERVICE";

	    // ✅ Column distribution
	    int leftColspan   = 2;
	    int centerColspan = isIMR ? 5 : 4; // ⬅ IMR gets +1
	    int rightColspan  = 2;

	    StringBuilder sb = new StringBuilder();
	    sb.append("<tr>");

	    /* LEFT LOGO */
	    sb.append("<td colspan='").append(leftColspan).append("' style='")
	      .append(topBottomBorder).append(leftBorder)
	      .append("padding:6px;text-align:left;'>")
	      .append("<img src='").append(leftLogoUrl).append("' style='width:135px;'/>")
	      .append("</td>");

	    /* CENTER TITLE */
	    sb.append("<td colspan='").append(centerColspan).append("' style='")
	      .append(topBottomBorder)
	      .append("font-family:Arial,sans-serif;")
	      .append("color:#002060;")
	      .append("font-size:16pt;")
	      .append("font-weight:bold;")
	      .append("text-align:center;")
	      .append("padding-left:30px;'>")
	      .append(titleText)
	      .append("</td>");

	    /* RIGHT LOGO */
	    sb.append("<td colspan='").append(rightColspan).append("' style='")
	      .append(topBottomBorder).append(rightBorder)
	      .append("padding:6px;text-align:right;'>")
	      .append("<img src='").append(rightLogoUrl).append("' style='width:135px;'/>")
	      .append("</td>");

	    sb.append("</tr>");
	    return sb.toString();
	}



	private static String th(String text, String style) {
	    return "<th style='" + style + "'>" + text + "</th>";
	}


	
	public static String buildTableRowsHtml(ScheduleVoyageResultBean bean) throws Exception {
		
		List<VoyageScheduleDtlBean> originalList = bean.getVoyageScheduleDtlList();
		boolean isIMR =
		        "IMR".equalsIgnoreCase(bean.getVesselScheduleList().getServiceCode());

		String prevCycle = "";
		int prevCycleStartIndex = 0;


		List<VoyageScheduleDtlBean> krTasman = new ArrayList<>();
		List<VoyageScheduleDtlBean> marsaIvy = new ArrayList<>();
		List<VoyageScheduleDtlBean> lailaProspera = new ArrayList<>();
		List<VoyageScheduleDtlBean> starBlessing = new ArrayList<>();
		List<VoyageScheduleDtlBean> guoFuMinQiang = new ArrayList<>();
		List<VoyageScheduleDtlBean> folkJeddah = new ArrayList<>();
		List<VoyageScheduleDtlBean> folkJazan = new ArrayList<>();
		List<VoyageScheduleDtlBean> others = new ArrayList<>();

		for (VoyageScheduleDtlBean d : originalList) {

		    String vessel = d.getVesselName();

		    if (vessel == null) {
		        others.add(d);
		        continue;
		    }

		    switch (vessel.toUpperCase()) {

		        case "KR TASMAN":
		            krTasman.add(d);
		            break;

		        case "MARSALINER IVY":
		            marsaIvy.add(d);
		            break;

		        case "LAILA PROSPERA":
		            lailaProspera.add(d);
		            break;

		        case "STAR BLESSING":
		            starBlessing.add(d);
		            break;

		        case "GUO FU MIN QIANG":
		            guoFuMinQiang.add(d);
		            break;

		        case "FOLK JEDDAH":
		            folkJeddah.add(d);
		            break;

		        case "FOLK JAZAN":
		            folkJazan.add(d);
		            break;

		        default:
		            others.add(d);
		            break;
		    }
		}
		
		List<VoyageScheduleDtlBean> orderedList = new ArrayList<>();
		
		orderedList.addAll(krTasman);
		orderedList.addAll(marsaIvy);
		orderedList.addAll(lailaProspera);
		orderedList.addAll(starBlessing);
		orderedList.addAll(guoFuMinQiang);
		orderedList.addAll(folkJeddah);
		orderedList.addAll(folkJazan);
		orderedList.addAll(others); // safety net



//	    List<VoyageScheduleDtlBean> list = bean.getVoyageScheduleDtlList();
		List<VoyageScheduleDtlBean> list = orderedList;
		
	    StringBuilder sb = new StringBuilder();

	    SimpleDateFormat inFmt  = new SimpleDateFormat("dd/MM/yyyy HH:mm");
	    SimpleDateFormat outFmt = new SimpleDateFormat("E dd/MM/yyyy HH:mm");
	    SimpleDateFormat onlyDateFmt = new SimpleDateFormat("dd/MM/yyyy");

	    String scheduleDate = LocalDate.now()
	            .format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

	    Date todayDate = onlyDateFmt.parse(scheduleDate);

	    String prevVoyageId = "";

	    for (int i = 0; i < list.size(); i++) {

	        VoyageScheduleDtlBean d = list.get(i);

	        boolean newVoyage = !d.getVoyageId().equals(prevVoyageId);

	        boolean pastDate = false;

	        // ---- ETA ----
	        if (d.getEta() != null && !d.getEta().trim().isEmpty()) {
	            Date etaDate = onlyDateFmt.parse(d.getEta().substring(0, 10));
	            if (etaDate.before(todayDate)) {
	                pastDate = true;
	            }
	        }

	        // ---- ETB ----
	        if (d.getEtb() != null && !d.getEtb().trim().isEmpty()) {
	            Date etbDate = onlyDateFmt.parse(d.getEtb().substring(0, 10));
	            if (etbDate.before(todayDate)) {
	                pastDate = true;
	            }
	        }

	        // ---- ETS ----
	        if (d.getEts() != null && !d.getEts().trim().isEmpty()) {
	            Date etsDate = onlyDateFmt.parse(d.getEts().substring(0, 10));
	            if (etsDate.before(todayDate)) {
	                pastDate = true;
	            }
	        }

	        String bg = pastDate ? "#A6C9EC" : "#ffffff"; // light blue or white

	        sb.append("<tr>");
	        
	        /* ---- Cycle (IMR only) ---- */
	        if (isIMR) {

	            String currentCycle = d.getCycle() != null ? d.getCycle() : "";

	            boolean newCycle = !currentCycle.equals(prevCycle);

	            if (newCycle) {

	                int rowspan = 1;

	                // calculate rowspan (same logic as voyage)
	                for (int j = i + 1; j < list.size(); j++) {
	                    VoyageScheduleDtlBean next = list.get(j);
	                    String nextCycle = next.getCycle() != null ? next.getCycle() : "";
	                    if (currentCycle.equals(nextCycle)) {
	                        rowspan++;
	                    } else {
	                        break;
	                    }
	                }

	                sb.append(td(currentCycle, rowspan, bg));
	                prevCycle = currentCycle;
	                prevCycleStartIndex = i;

	            }
	        }
	        if (isIMR) {
	        	  if (newVoyage) {
	        		  sb.append(td(d.getVesselName(), voyageRowSpan(list, i), bg));
			        }
	        	
	        }
	        else {
	        	
	        	  /* ---- Service ---- */
		        if (newVoyage) {
		            sb.append(td(bean.getVesselScheduleList().getServiceCode(),
		                         voyageRowSpan(list, i), bg));
		        }
	        	
	        }

	      

	        /* ---- Voyage ---- */
	        if (newVoyage) {
	            sb.append(td(d.getVoyageId(),
	                         voyageRowSpan(list, i), bg));
	        }

	        /* ---- Port ---- */
	        sb.append(td(d.getStartPort(), 1, bg));

	        /* ---- Dates ---- */
	        sb.append(td(fmtDate(d.getEta(), inFmt, outFmt), 1, bg));
	        sb.append(td(fmtDate(d.getEtb(), inFmt, outFmt), 1, bg));
	        sb.append(td(fmtDate(d.getEts(), inFmt, outFmt), 1, bg));

	        /* ---- Rotation ---- */
	        sb.append(td(d.getRotationNo(), 1, bg));

	        /* ---- Remarks ---- */
	        sb.append(td(d.getRemark(), 1, bg));

	        sb.append("</tr>");

	        prevVoyageId = d.getVoyageId();
	    }

	    return sb.toString();
	}

	

	
	public static String buildMailFooterHtml(String serviceCode) {

	    boolean isIMR = "IMR".equalsIgnoreCase(serviceCode);
	    int colspan = isIMR ? 9 : 8;

	    return "<tr style='height:12.75pt; background:#CCFFCC;'>" +
	           "<td colspan='" + colspan + "' " +
	           "style='border:1px solid #000080; font-family:Arial,sans-serif;" +
	           "font-weight:bold; text-align:center; padding:4px; padding-top:20px; font-size:12pt;'>" +
	           "*** VESSEL SCHEDULE SUBJECT TO CHANGE ***" +
	           "</td></tr>";
	}


	private static int voyageRowSpan(List<VoyageScheduleDtlBean> list, int idx) {

	    String baseVoyage = list.get(idx).getVoyageId();
	    int count = 1;

	    for (int i = idx + 1; i < list.size(); i++) {
	        if (!baseVoyage.equals(list.get(i).getVoyageId())) break;
	        count++;
	    }
	    return count;
	}


	
	private static int calculateVoyageRowSpan(List<VoyageScheduleDtlBean> list, int index, String key) {

	    int count = 1;
	    for (int i = index + 1; i < list.size(); i++) {
	        VoyageScheduleDtlBean d = list.get(i);
	        String k = d.getVesselCode() + "|" + d.getVoyageId();
	        if (!k.equals(key)) break;
	        count++;
	    }
	    return count;
	}
	
	private static String td(String value, int rowspan, String bgColor) {

	    String style =
	        "border:1px solid #000000;" +
	        "padding:5px;" +
	        "font-family:Arial;" +
	        "font-size:12px;" +
	        "text-align:center;" +
	        "vertical-align:middle;" +
	        "white-space:normal;" +
	        "background:" + bgColor + ";";

	    if (value == null || value.trim().isEmpty()) {
	        value = "&nbsp;";
	    }

	    String rs = rowspan > 1 ? " rowspan='" + rowspan + "'" : "";

	    return "<td" + rs + " style='" + style + "'>" + value + "</td>";
	}


	@Override
	public void insertAgentDtl(List<EmployeeBean> employeeList, String userId) {
		scheduleVoyageDAO.insertAgentDtl(employeeList, userId);
	}

	@Override
	public int getVoyageDtlLength(String vesselCode, String serviceCode) {
		return scheduleVoyageDAO.getVoyageDtlLength(vesselCode, serviceCode);
	}
	
	@Override
	public int getVoyageDtlLength1(List<String> vesselCodes,List<String> serviceCodes ) {
		return scheduleVoyageDAO.getVoyageDtlLength1(vesselCodes, serviceCodes);
	}

	@Override
	public List<VoyageScheduleDtlBean> getTerminalList() throws Exception {
		return scheduleVoyageDAO.getTerminalList();
	}

	@Override
	public String getVesselName(String vesselCode) throws Exception {
		return scheduleVoyageDAO.getVesselName(vesselCode);
	}

	@Override
	public boolean deleteWholeVoyage(VoyageScheduleDtlBean voyageScheduleDtlBean, String userId) {
		return scheduleVoyageDAO.deleteWholeVoyage(voyageScheduleDtlBean, userId);
	}

	@Override
	public boolean checkServiceExist(VesselScheduleBean scheduleBean, String companyCode) {
		return scheduleVoyageDAO.checkServiceExist(scheduleBean, companyCode);
	}

	@Override
	public String getLocationOfService(String serviceId) {
		// TODO Auto-generated method stub
		return scheduleVoyageDAO.getLocationOfService(serviceId);
	}

	@Override
	public List<VesselScheduleBean> getVesselVoyageList(String vesselCode, String serviceCode) throws Exception {
		return scheduleVoyageDAO.getVesselVoyageList(vesselCode, serviceCode);
	}

	private static void writeTextFile(String path, String content) {
		String filePath = path + "/VesselScheduleEdi.txt";
		System.out.println("filepath" + filePath);
		try {
			File file = new File(filePath);
			FileWriter fw = new FileWriter(file.getAbsoluteFile());
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write(content);
			bw.close();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void generateVesselScheduleEdiDocument(ScheduleVoyageResultBean resultBean, String path) {
		try {
			Calendar now = Calendar.getInstance();
			String cYear = now.get(Calendar.YEAR) + "";
			String cMonth = (now.get(Calendar.MONTH) + 1) + "";
			String cDate = now.get(Calendar.DATE) + "";
			String cHour = now.get(Calendar.HOUR_OF_DAY) + "";
			String cMinute = now.get(Calendar.MINUTE) + "";
			String fullYear = cYear;
			cYear = cYear.substring(2, 4);
			if (cMonth.length() == 1) {
				cMonth = "0" + cMonth;
			}
			if (cDate.length() == 1) {
				cDate = "0" + cDate;
			}
			if (cHour.length() == 1) {
				cHour = "0" + cHour;
			}
			if (cMinute.length() == 1) {
				cMinute = "0" + cMinute;
			}
			String content = "";
			for (VesselScheduleBean voyageBean : resultBean.getVesselList()) {
				content += constructISAInfo(cYear, cMonth, cDate, cHour, cMinute);
				content += constructGSInfo(fullYear, cMonth, cDate, cHour, cMinute);
				content += constructSTInfo();
				content += constructV1Info(voyageBean);
				int segmentCount = 2;
				if (voyageBean.getRemarks() != null && !voyageBean.getRemarks().isEmpty()) {
					content += constructKTInfo(voyageBean.getRemarks());
					segmentCount++;
				}
				int index = 0;
				int portLength = voyageBean.getvScheduleList().size();
				for (VoyageScheduleDtlBean portBean : voyageBean.getvScheduleList()) {
					String portFuncCode = "O";
					String[] etd = null;
					String[] eta = null;
					String etdDate = "";
					String etdTime = "";
					String etaDate = "";
					String etaTime = "";
					String v9String = "";
					if (portBean.getDepartureDate() != null && !portBean.getDepartureDate().isEmpty()) {
						String dt[] = portBean.getDepartureDate().split(" ");
						String dtDate = dt[0].replace("-", "");
						String dtTime = dt[1].replace(":", "");
						v9String += constructV9Info("SLD", dtDate, dtTime);
						segmentCount++;
					} else if (portBean.getAad() != null && !portBean.getAad().isEmpty()) {
						String aad[] = portBean.getAad().split(" ");
						String aadDate = aad[0].replace("-", "");
						String aadTime = aad[1].replace(":", "");
						String aetd[] = portBean.getEtd().split(" ");
						String aetdDate = aetd[0].replace("-", "");
						String aetdTime = aetd[1].replace(":", "");
						v9String += constructV9Info("AAD", aadDate, aadTime);
						v9String += constructV9Info("EDD", aetdDate, aetdTime);
						segmentCount = segmentCount + 2;
					} else {
						String aeta[] = portBean.getEta().split(" ");
						String aetaDate = aeta[0].replace("-", "");
						String aetaTime = aeta[1].replace(":", "");
						v9String += constructV9Info("EAD", aetaDate, aetaTime);
						segmentCount++;
					}
					if (index == 0) {
						if (portLength > index) {
							etd = voyageBean.getvScheduleList().get(index + 1).getEta().split(" ");
							etdDate = etd[0].replace("-", "");
							etdTime = etd[1].replace(":", "");
						}
						portFuncCode = "O";
						content += constructR4Info(portFuncCode, portBean);
						content += constructDTMInfo("369", etdDate, etdTime);
						content += v9String;
						portFuncCode = "L";
						content += constructR4Info(portFuncCode, portBean);
						content += constructDTMInfo("369", etdDate, etdTime);
						content += v9String;
						segmentCount = segmentCount + 4;
					} else if (index < (portLength - 1)) {
						eta = portBean.getEta().split(" ");
						etaDate = eta[0].replace("-", "");
						etaTime = eta[1].replace(":", "");
						if (portLength > index) {
							etd = voyageBean.getvScheduleList().get(index + 1).getEta().split(" ");
							etdDate = etd[0].replace("-", "");
							etdTime = etd[1].replace(":", "");
						}
						portFuncCode = "T";
						content += constructR4Info(portFuncCode, portBean);
						content += constructDTMInfo("371", etaDate, etaTime);
						content += constructDTMInfo("369", etdDate, etdTime);
						content += v9String;
						segmentCount = segmentCount + 3;
					} else {
						eta = portBean.getEta().split(" ");
						etaDate = eta[0].replace("-", "");
						etaTime = eta[1].replace(":", "");
						portFuncCode = "D";
						content += constructR4Info(portFuncCode, portBean);
						content += constructDTMInfo("371", etaDate, etaTime);
						content += v9String;
						segmentCount = segmentCount + 2;
					}
					index++;
				}
				segmentCount++;
				content += constructSEInfo(segmentCount);
				content += constructGEInfo();
				content += constructIEAInfo() + "\n\n\n";
			}
			writeTextFile(path, content);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}

	private String constructISAInfo(String cYear, String cMonth, String cDate, String cHour, String cMinute) {
		String ISA = "ISA";
		String ISA01 = "*00";
		String ISA02 = "*          ";
		String ISA03 = "*00";
		String ISA04 = "*          ";
		String ISA05 = "*  ";
		String ISA06 = "*SIMATECH       ";
		String ISA07 = "*  ";
		String ISA08 = "*MOL            ";
		String ISA09 = "*" + cYear + cMonth + cDate;
		String ISA10 = "*" + cHour + cMinute;
		String ISA11 = "*U";
		String ISA12 = "*00000";
		String ISA13 = "*000000000";
		String ISA14 = "*0";
		String ISA15 = "*P";
		String ISA16 = "*>~";
		ISA = ISA + ISA01 + ISA02 + ISA03 + ISA04 + ISA05 + ISA06 + ISA07 + ISA08 + ISA09 + ISA10 + ISA11 + ISA12 + ISA13 + ISA14 + ISA15 + ISA16 + "\n";
		return ISA;
	}

	private String constructGSInfo(String fullYear, String cMonth, String cDate, String cHour, String cMinute) {
		String GS = "GS";
		String GS01 = "*SO";
		String GS02 = "*SIMATECH";
		String GS03 = "*MOL";
		String GS04 = "*" + fullYear + cMonth + cDate;
		String GS05 = "*" + cHour + cMinute;
		String GS06 = "*0";
		String GS07 = "*0";
		String GS08 = "*0~";
		GS = GS + GS01 + GS02 + GS03 + GS04 + GS05 + GS06 + GS07 + GS08 + "\n";
		return GS;
	}

	private String constructSTInfo() {
		String ST = "ST";
		String ST01 = "*323";
		String ST02 = "*0000~";
		ST = ST + ST01 + ST02 + "\n";
		return ST;
	}

	private String constructV1Info(VesselScheduleBean vesselBean) {
		String V1 = "V1";
		String vesselCode = vesselBean.getVesselCode();
		String vesselName = vesselBean.getVesselName();
		String voyageId = vesselBean.getVoyageId();
		if (vesselCode != null && !vesselCode.isEmpty() && vesselCode.length() > 8) {
			vesselCode = vesselCode.substring(0, 8);
		}
		if (vesselName != null && !vesselName.isEmpty() && vesselName.length() > 28) {
			vesselName = vesselName.substring(0, 28);
		}
		if (voyageId != null && !voyageId.isEmpty() && voyageId.length() > 10) {
			voyageId = voyageId.substring(0, 10);
		}
		String V101 = "*" + vesselCode;
		String V102 = "*" + vesselName;
		String V103 = "*";
		String V104 = "*" + voyageId;
		String V105 = "*MOLU";
		String V106 = "";
		String V107 = "";
		String V108 = "";
		String V109 = "~";
		V1 = V1 + V101 + V102 + V103 + V104 + V105 + V106 + V107 + V108 + V109 + "\n";
		return V1;
	}

	private String constructKTInfo(String remarks) {
		String K1 = "K1";
		String K101 = "*" + remarks;
		String K102 = "~";
		K1 = K1 + K101 + K102 + "\n";
		return K1;
	}

	private String constructR4Info(String portFuncCode, VoyageScheduleDtlBean portBean) {
		String locQualifier = portBean.getLocQualifier();
		String portCode = portBean.getStartPort();
		String portName = portBean.getPortName();
		String countryCode = portBean.getCountryCode();
		String terminalName = portBean.getTerminalName();
		if (locQualifier != null && !locQualifier.isEmpty()) {
			if (locQualifier.length() > 2) {
				locQualifier = locQualifier.substring(0, 2);
			}
		} else {
			locQualifier = "";
		}
		if (portCode != null && !portCode.isEmpty()) {
			if (portCode.length() > 30) {
				portCode = portCode.substring(0, 30);
			}
		} else {
			portCode = "";
		}
		if (portName != null && !portName.isEmpty()) {
			if (portName.length() > 24) {
				portName = portName.substring(0, 24);
			}
		} else {
			portName = "";
		}
		if (countryCode != null && !countryCode.isEmpty()) {
			if (countryCode.length() > 3) {
				countryCode = countryCode.substring(0, 3);
			}
		} else {
			countryCode = "";
		}
		if (terminalName != null && !terminalName.isEmpty()) {
			if (terminalName.length() > 30) {
				terminalName = terminalName.substring(0, 30);
			}
		} else {
			terminalName = "";
		}
		String R4 = "R4";
		String R401 = "*" + portFuncCode;
		String R402 = "*" + locQualifier;
		String R403 = "*" + portCode;
		String R404 = "*" + portName;
		String R405 = "*" + countryCode;
		String R406 = "*" + terminalName;
		String R407 = "";
		String R408 = "~";
		R4 = R4 + R401 + R402 + R403 + R404 + R405 + R406 + R407 + R408 + "\n";
		return R4;
	}

	private String constructDTMInfo(String qualifier, String fullDate, String time) {
		String DTM = "DTM";
		String DTM01 = "*" + qualifier;
		String DTM02 = "*" + fullDate;
		String DTM03 = "*" + time;
		String DTM04 = "";
		String DTM05 = "";
		String DTM06 = "~";
		DTM = DTM + DTM01 + DTM02 + DTM03 + DTM04 + DTM05 + DTM06 + "\n";
		return DTM;
	}

	private String constructV9Info(String eventCode, String fullDate, String time) {
		String V9 = "V9";
		String V901 = "*" + eventCode;
		String V902 = "*";
		String V903 = "*" + fullDate;
		String V904 = "*" + time + "~";
		V9 = V9 + V901 + V902 + V903 + V904 + "\n";
		return V9;
	}

	private String constructSEInfo(int segmentCount) {
		String SE = "SE";
		String SE01 = "*" + segmentCount;
		String SE02 = "*0000~" + "\n";
		SE = SE + SE01 + SE02;
		return SE;
	}

	private String constructGEInfo() {
		String GE = "GE";
		String GE01 = "*1";
		String GE02 = "*0~";
		GE = GE + GE01 + GE02 + "\n";
		return GE;
	}

	private String constructIEAInfo() {
		String IEA = "IEA";
		String IEA01 = "*1";
		String IEA02 = "*0~";
		IEA = IEA + IEA01 + IEA02 + "\n";
		return IEA;
	}

	@SuppressWarnings("unused")
	@Override
	public ScheduleVoyageResultBean uploadFile(MultipartFile file) throws Exception {
		ScheduleVoyageResultBean resultBean = new ScheduleVoyageResultBean();
		ScheduleVoyageResultBean savedResultBean = new ScheduleVoyageResultBean();
		VesselScheduleBean vesselScheduleBean = new VesselScheduleBean();
		List<VoyageScheduleDtlBean> voyageScheduleDtlList = new ArrayList<>();
		HashMap<String, String> portMap = new HashMap<>();
		Sheet sheet = null;
		String vesselCode = "";
		String sectorCode = "";
		String br = "<br>";
		boolean isValid = true;
		String fileName = file.getOriginalFilename();
		StringBuffer stBuffer = new StringBuffer();
		if (fileName.endsWith("xls")) {
			Workbook workbook = new HSSFWorkbook(new POIFSFileSystem(file.getInputStream()));
			sheet = workbook.getSheetAt(0);
		} else if (fileName.endsWith("xlsx")) {
			Workbook workbook = new XSSFWorkbook(file.getInputStream());
			sheet = workbook.getSheetAt(0);
		}
		// Vessel Row
		HSSFRow vesselRow = (HSSFRow) sheet.getRow(3);
		Cell vesselCell = vesselRow.getCell(1);
		if (vesselCell != null) {
			vesselCode = fetchingCellValue(vesselCell,"");
		} else {
			stBuffer.append(ScheduleErrorMessage.VESSEL_EMPTY + br);
		}
		// Sector Row
		HSSFRow sectorRow = (HSSFRow) sheet.getRow(5);
		Cell sectorCell = sectorRow.getCell(1);
		if (sectorCell != null) {
			sectorCode = fetchingCellValue(sectorCell,"");
			portMap = scheduleVoyageDAO.getPortsOfSector(sectorCode);
		} else {
			stBuffer.append(ScheduleErrorMessage.SERVICE_EMPTY + br);
		}
		// Check Vessel & Sector Exist
		if (!CommonUtil.returnEmptyForNull(vesselCode).isEmpty() && !CommonUtil.returnEmptyForNull(sectorCode).isEmpty()) {
			if (scheduleVoyageDAO.chkVesselServiceCount(vesselCode, sectorCode) == 0) {
				stBuffer.append(ScheduleErrorMessage.VESSEL_SERVICE_COMB + br);
			} else {
				vesselScheduleBean.setVesselCode(vesselCode);
				vesselScheduleBean.setServiceCode(sectorCode);
			}
		}
		// Data Iteration
		for (int rowCount = 9; rowCount <= sheet.getLastRowNum(); rowCount++) {
			HSSFRow voyageDtlRow = (HSSFRow) sheet.getRow(rowCount);
			VoyageScheduleDtlBean dtlBean = new VoyageScheduleDtlBean();
			int rCount = rowCount + 1;
			if (voyageDtlRow != null) {
				Cell voyageCell = voyageDtlRow.getCell(0);
				if (voyageCell != null) {
					String voyageId = fetchingCellValue(voyageCell,"");
					if (voyageId.indexOf("-") != -1) {
						String[] voyage = voyageId.split("-");
						dtlBean.setVoyageId(voyage[1].trim());
						dtlBean.setVesselCode(voyage[0].trim().concat("-"));
						if(!vesselCode.equalsIgnoreCase(voyage[0]) ||!scheduleVoyageDAO.checkVesselCode(voyage[0])){
							stBuffer.append(rowConcat(rCount).concat(ScheduleErrorMessage.VOYAGE_INVALID + br));
						}
					} else {
						stBuffer.append(rowConcat(rCount).concat(ScheduleErrorMessage.VOYAGE_FORMAT + br));
					}
				} else {
					stBuffer.append(rowConcat(rCount).concat(ScheduleErrorMessage.VOYAGE_EMPTY + br));
				}
				Cell polCell = voyageDtlRow.getCell(1);
				if (polCell != null) {
					dtlBean.setStartPort(fetchingCellValue(polCell,"").trim());
					if (!portMap.containsKey(dtlBean.getStartPort().trim().toUpperCase())) {
						stBuffer.append(rowConcat(rCount).concat(dtlBean.getStartPort() + ScheduleErrorMessage.PORT_NOT_AVL + sectorCode + br));
					}
				} else {
					stBuffer.append(rowConcat(rCount).concat(ScheduleErrorMessage.POL_EMPTY + br));
				}
				Cell podCell = voyageDtlRow.getCell(7);
				if (podCell != null) {
					dtlBean.setEndPort(fetchingCellValue(podCell,"").trim());
					if (!portMap.containsKey(dtlBean.getEndPort().trim().toUpperCase())) {
						stBuffer.append(rowConcat(rCount).concat(dtlBean.getEndPort() + ScheduleErrorMessage.PORT_NOT_AVL + sectorCode + br));
					} else if (dtlBean.getStartPort().equalsIgnoreCase(dtlBean.getEndPort())) {
						stBuffer.append(rowConcat(rCount).concat(dtlBean.getEndPort() + ScheduleErrorMessage.PORT_SAME + sectorCode + br));
					}
				}
				Cell etaCell = voyageDtlRow.getCell(2);
				if (etaCell != null && etaCell.getCellType() == 0) {
					dtlBean.setEta(fetchingCellValue(etaCell,"").trim());
				} else {
					stBuffer.append(rowConcat(rCount).concat(ScheduleErrorMessage.ETA_EMPTY + br));
				}
				Cell bHourCell = voyageDtlRow.getCell(3);
				if (bHourCell != null && validateFormat(bHourCell,stBuffer,rCount,ScheduleErrorMessage.B_HOUR)) {
					dtlBean.setBerthingHour(fetchingCellValue(bHourCell,""));
				}
				Cell bMinCell = voyageDtlRow.getCell(4);
				if (bMinCell != null && validateFormat(bMinCell,stBuffer,rCount,ScheduleErrorMessage.B_MIN)) {
					dtlBean.setBerthingMin(fetchingCellValue(bMinCell,""));
				}
				Cell stayHourCell = voyageDtlRow.getCell(5);
				if (stayHourCell != null && validateFormat(stayHourCell,stBuffer,rCount,ScheduleErrorMessage.STAY_HOUR)) {
					dtlBean.setPortHour(fetchingCellValue(stayHourCell,""));
				}
				Cell stayMinCell = voyageDtlRow.getCell(6);
				if (stayMinCell != null && validateFormat(stayMinCell,stBuffer,rCount,ScheduleErrorMessage.STAY_MIN)) {
					dtlBean.setPortMin(fetchingCellValue(stayMinCell,""));
				}
				Cell distanceCell = voyageDtlRow.getCell(8);
				if (distanceCell != null ) {
					if(validateFormat(distanceCell,stBuffer,rCount,ScheduleErrorMessage.DISTANCE))
						dtlBean.setDistance(fetchingCellValue(distanceCell,""));
				} else {
					stBuffer.append(rowConcat(rCount).concat(ScheduleErrorMessage.DISTANCE_EMPTY + br));
				}
				Cell speedCell = voyageDtlRow.getCell(9);
				if (speedCell != null) {
					if(validateFormat(speedCell,stBuffer,rCount,ScheduleErrorMessage.SPEED))
						dtlBean.setSpeed(fetchingCellValue(speedCell,"double"));
				} else {
					stBuffer.append(rowConcat(rCount).concat(ScheduleErrorMessage.SPEED_EMPTY + br));
				}
				Cell seaHourCell = voyageDtlRow.getCell(10);
				if (seaHourCell != null && validateFormat(seaHourCell,stBuffer,rCount,ScheduleErrorMessage.SEA_HOUR)) {
					dtlBean.setSteamingHour(fetchingCellValue(seaHourCell,""));
				}
				Cell seaMinCell = voyageDtlRow.getCell(11);
				if (seaMinCell != null && validateFormat(seaMinCell,stBuffer,rCount,ScheduleErrorMessage.SEA_MIN)) {
					dtlBean.setSteamingMin(fetchingCellValue(seaMinCell,""));
				}
				Cell outCell = voyageDtlRow.getCell(12);
				if (outCell != null && validateFormat(outCell,stBuffer,rCount,ScheduleErrorMessage.OUT)) {
					dtlBean.setOutValue(fetchingCellValue(outCell,"") == "" ? 0 : Integer.parseInt(fetchingCellValue(outCell,"")));
				}
				Cell zoneCell = voyageDtlRow.getCell(13);
				if (zoneCell != null && validateFormat(zoneCell,stBuffer,rCount,ScheduleErrorMessage.ZONE)) {
					dtlBean.setZoneValue(fetchingCellValue(zoneCell,"") == "" ? 0 : Double.parseDouble(fetchingCellValue(zoneCell,"double")));
				}
				Cell legCell = voyageDtlRow.getCell(14);
				if (legCell != null) {
					dtlBean.setLeg(fetchingCellValue(legCell,""));
				}
				Cell rotationCell = voyageDtlRow.getCell(15);
				if (rotationCell != null) {
					dtlBean.setRotationNo(fetchingCellValue(rotationCell,""));
				} else if (dtlBean.getStartPort() != null && dtlBean.getStartPort().trim().matches("AEJE1|AEJE2|AEJE3|AEJE4")) {
					stBuffer.append(rowConcat(rCount).concat(ScheduleErrorMessage.ROTATION_MANDATORY + br));
				}
				Cell remarkCell = voyageDtlRow.getCell(16);
				if (remarkCell != null) {
					dtlBean.setRemark(fetchingCellValue(remarkCell,""));
				}
				voyageScheduleDtlList.add(dtlBean);
			}

		}
		if(stBuffer.length() >0){
			isValid = false;
		}
		resultBean.setVesselScheduleList(vesselScheduleBean);
		resultBean.setVoyageScheduleDtlList(voyageScheduleDtlList);
		if (isValid) {
			savedResultBean = scheduleVoyageDAO.saveScheduleVoyage(resultBean);
			resultBean.setSuccess(savedResultBean.isSuccess());
			resultBean.setMessage(!CommonUtil.returnEmptyForNull(savedResultBean.getMessage()).isEmpty() ? savedResultBean.getMessage() : stBuffer.toString());
		} else {
			resultBean.setSuccess(isValid);
			resultBean.setMessage(stBuffer.toString());
		}
		return resultBean;
	}

	private boolean validateFormat(Cell cell, StringBuffer stBuffer,int rCount,String fieldName) {
		// TODO Auto-generated method stub
		boolean result=true;
		if(cell.getCellType() ==1){
			stBuffer.append(rowConcat(rCount).concat(fieldName +" - "+ScheduleErrorMessage.NUMBER_FORMAT + "<br>"));
			result=false;
		}
		return result;
	}

	public String fetchingCellValue(Cell cell,String type) {
		int cellType = cell.getCellType();
		String value = "";
		try {
			switch (cellType) {
			case Cell.CELL_TYPE_STRING:
				value = cell.getStringCellValue();
				break;
			case Cell.CELL_TYPE_NUMERIC:
				if (DateUtil.isCellDateFormatted(cell)) {
					String dateFmt = cell.getCellStyle().getDataFormatString();
					value = new CellDateFormatter(dateFmt).format(cell.getDateCellValue());
				} else if(type.equalsIgnoreCase("double")){
					value =  cell.getNumericCellValue() + "";
				}else{
					value = (int) cell.getNumericCellValue() + "";
				}

				break;
			case Cell.CELL_TYPE_BLANK:
				value = "";
				break;
			default:
				value = "";
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return value;
	}

	public String rowConcat(int rCount) {
		return ScheduleErrorMessage.ROW.concat(rCount + " ");
	}
	
	@Override
	public synchronized String generateInvoicYMLEdiTextDocument(ScheduleVoyageResultBean resultBean, String path){
		StringBuffer vslScheduleEdi = new StringBuffer();
		String fullPath = "";String vslServiceName = resultBean.getVesselCode()+"-"+resultBean.getServiceCode();
		try{
			String pattern = "yyMMdd";
			String pattern1 = "yyyyMMdd";
			String patternTime = "HHmm";
			SimpleDateFormat format = new SimpleDateFormat(pattern);
			String date = format.format(new Date());
			format = new SimpleDateFormat(patternTime);
			String time = format.format(new Date());
			format = new SimpleDateFormat(pattern1);
			String fulldate = format.format(new Date());
			int segmentCount = 0;
			
			// UNB
			vslScheduleEdi.append("UNB");
			vslScheduleEdi.append("+UNOA:2");
			vslScheduleEdi.append("+YMS");
			vslScheduleEdi.append("+CKH");
			vslScheduleEdi.append("+"+date+":"+time);
			vslScheduleEdi.append("+2'");
			vslScheduleEdi.append("\n");
			segmentCount++;
			
			// UNH
			vslScheduleEdi.append("UNH");
			vslScheduleEdi.append("+2");
			vslScheduleEdi.append("+IFTSAI:D:00B:UN'");
			vslScheduleEdi.append("\n");
			segmentCount++;
			
			// BGM
			vslScheduleEdi.append("BGM");
			vslScheduleEdi.append("+404");
			vslScheduleEdi.append("+");
			vslScheduleEdi.append("+9'");
			vslScheduleEdi.append("\n");
			segmentCount++;
			
			//DTM - Document Issued
			vslScheduleEdi.append("DTM");
			vslScheduleEdi.append("+137:"+fulldate+time+":203'");
			vslScheduleEdi.append("\n");
			segmentCount++;
			
			for (VesselScheduleBean voyageBean : resultBean.getVesselList()) {
				
				//TDT (Details of Transport)
				vslScheduleEdi.append("TDT");
				vslScheduleEdi.append("+20");
				vslScheduleEdi.append("+"+CommonUtil.returnEmptyForNull(voyageBean.getVoyageId()));
				vslScheduleEdi.append("+1");
				vslScheduleEdi.append("+");
				vslScheduleEdi.append("+");
				vslScheduleEdi.append("+YMLU:172:182");
				vslScheduleEdi.append("+");
				vslScheduleEdi.append("+");
				vslScheduleEdi.append("+");
				String imoNo = "";
				String imoCode = "";
				if(voyageBean.getImoNumber() != null && !voyageBean.getImoNumber().isEmpty()){
					imoNo = voyageBean.getImoNumber();
					imoCode = "146";
				}
				String callSign = "";
				String callSignCode = "";
				if(voyageBean.getCallSign() != null && !voyageBean.getCallSign().isEmpty()){
					callSign = voyageBean.getCallSign();
					callSignCode = "103";
				}
				String imoCallSign = "";
				String imoCallSignCode = "";
				String callSignImo = "";
				if(imoNo != null && !imoNo.isEmpty() && callSign != null && !callSign.isEmpty()){
					imoCallSign = imoNo+"/"+callSign;
					imoCallSignCode = imoCode+"/"+callSignCode;
					callSignImo = callSign+"/"+imoNo;
				}else if(imoNo != null && !imoNo.isEmpty()){
					imoCallSign = imoNo;
					imoCallSignCode = imoCode;
					callSignImo = imoNo;
				}else if(callSign != null && !callSign.isEmpty()){
					imoCallSign = callSign;
					imoCallSignCode = callSignCode;
					callSignImo = callSign;
				}
				
				vslScheduleEdi.append(CommonUtil.returnEmptyForNull(imoCallSign)+":"+CommonUtil.returnEmptyForNull(imoCallSignCode)+"::"+CommonUtil.returnEmptyForNull(voyageBean.getVesselName())+"'");
				vslScheduleEdi.append("\n");
				segmentCount++;
				
				//RFF(Reference)
				vslScheduleEdi.append("RFF");
				vslScheduleEdi.append("+VON:"+CommonUtil.returnEmptyForNull(voyageBean.getVoyageId())+"'");
				vslScheduleEdi.append("\n");
				segmentCount++;
				
				if(callSignImo != null && !callSignImo.isEmpty()){
					//RFF(Reference)
					vslScheduleEdi.append("RFF");
					vslScheduleEdi.append("+VM:"+CommonUtil.returnEmptyForNull(callSignImo)+"'");
					vslScheduleEdi.append("\n");
					segmentCount++;
				}
				
				
				//FTX
				vslScheduleEdi.append("FTX");
				vslScheduleEdi.append("+AAI");
				vslScheduleEdi.append("+");
				vslScheduleEdi.append("+");
				vslScheduleEdi.append("+");
				vslScheduleEdi.append("+'");
				vslScheduleEdi.append("\n");
				segmentCount++;
				
				for (VoyageScheduleDtlBean portBean : voyageBean.getvScheduleList()) {
					
					//POL
					vslScheduleEdi.append("LOC");
					vslScheduleEdi.append("+153");
					vslScheduleEdi.append("+"+portBean.getStartPort()+":139:6:"+portBean.getPortName()+"'");
					vslScheduleEdi.append("\n");
					segmentCount++;
					
					//DTM - PORT ARRIVAL DATETIME ESTIMATED
					if(portBean.getEta() != null && !portBean.getEta().isEmpty()){
						String eta[] = portBean.getEta().split(" ");
						String etaDate = eta[0].replace("-", "");
						String etaTime = eta[1].replace(":", "");
						vslScheduleEdi.append("DTM");
						vslScheduleEdi.append("+132:"+etaDate+etaTime+":203'");
						vslScheduleEdi.append("\n");
						segmentCount++;
					}
					
					//DTM - PORT DEPARTURE DATETIME ESTIMATED
					if (portBean.getEtd() != null && !portBean.getEtd().isEmpty()) {
						String etd[] = portBean.getEtd().split(" ");
						String etdDate = etd[0].replace("-", "");
						String etdTime = etd[1].replace(":", "");
						vslScheduleEdi.append("DTM");
						vslScheduleEdi.append("+133:"+etdDate+etdTime+":203'");
						vslScheduleEdi.append("\n");
						segmentCount++;
					}
					
					//DTM - PORT ARRIVAL DATETIME ACTUAL
					if (portBean.getAad() != null && !portBean.getAad().isEmpty()) {
						String aad[] = portBean.getAad().split(" ");
						String aadDate = aad[0].replace("-", "");
						String aadTime = aad[1].replace(":", "");
						vslScheduleEdi.append("DTM");
						vslScheduleEdi.append("+178:"+aadDate+aadTime+":203'");
						vslScheduleEdi.append("\n");
						segmentCount++;
					}
					
					//DTM - PORT DEPARTURE DATETIME ACTUAL
					if (portBean.getDepartureDate() != null && !portBean.getDepartureDate().isEmpty()) {
						String dt[] = portBean.getDepartureDate().split(" ");
						String dtDate = dt[0].replace("-", "");
						String dtTime = dt[1].replace(":", "");
						vslScheduleEdi.append("DTM");
						vslScheduleEdi.append("+186:"+dtDate+dtTime+":203'");
						vslScheduleEdi.append("\n");
						segmentCount++;
					}
					
					//DTM - PILOT ONBOARD
					if (portBean.getPilotOnBoard() != null && !portBean.getPilotOnBoard().isEmpty()) {
						String pOn[] = portBean.getPilotOnBoard().split(" ");
						String pOnDate = pOn[0].replace("-", "");
						String pOnTime = pOn[1].replace(":", "");
						vslScheduleEdi.append("DTM");
						vslScheduleEdi.append("+POB:"+pOnDate+pOnTime+":203'");
						vslScheduleEdi.append("\n");
						segmentCount++;
					}
					
					//DTM - PILOT OFFDATE
					if (portBean.getPilotOff() != null && !portBean.getPilotOff().isEmpty()) {
						String pOff[] = portBean.getPilotOff().split(" ");
						String pOffDate = pOff[0].replace("-", "");
						String pOffTime = pOff[1].replace(":", "");
						vslScheduleEdi.append("DTM");
						vslScheduleEdi.append("+POF:"+pOffDate+pOffTime+":203'");
						vslScheduleEdi.append("\n");
						segmentCount++;
					}
					
					//DTM - ESTIMATED BERTHTIME
					if (portBean.getEtb() != null && !portBean.getEtb().isEmpty()) {
						String etb[] = portBean.getEtb().split(" ");
						String etbDate = etb[0].replace("-", "");
						String etbTime = etb[1].replace(":", "");
						vslScheduleEdi.append("DTM");
						vslScheduleEdi.append("+ETB:"+etbDate+etbTime+":203'");
						vslScheduleEdi.append("\n");
						segmentCount++;
					}
					
					//DTM - ACTUAL BERTHTIME
					if (portBean.getAtb() != null && !portBean.getAtb().isEmpty()) {
						String atb[] = portBean.getAtb().split(" ");
						String atbDate = atb[0].replace("-", "");
						String atbTime = atb[1].replace(":", "");
						vslScheduleEdi.append("DTM");
						vslScheduleEdi.append("+ATB:"+atbDate+atbTime+":203'");
						vslScheduleEdi.append("\n");
						segmentCount++;
					}
					
				}
				
				//UNT
				vslScheduleEdi.append("UNT");
				vslScheduleEdi.append("+"+segmentCount);
				vslScheduleEdi.append("+1'");
				vslScheduleEdi.append("\n");
			}
			//UNZ
			vslScheduleEdi.append("UNZ");
			vslScheduleEdi.append("+1");
			vslScheduleEdi.append("+A000001'");
			vslScheduleEdi.append("\n");
			fullPath = writeTextFile(path, vslScheduleEdi.toString(), vslServiceName,"YMLVSLSCHEDULEDI_");
		}catch(Exception ex){
			ex.printStackTrace();
		}
		return fullPath;
	}
	
	@Override
	public synchronized String generateTransmarEdiTextDocument(ScheduleVoyageResultBean resultBean, String path){
		StringBuffer vslScheduleEdi = new StringBuffer();
		String fullPath = "";String vslServiceName = resultBean.getVesselCode()+"-"+resultBean.getServiceCode();
		VesselScheduleBean datBean = resultBean.getVesselScheduleList();
		try{
			String pattern = "yyMMdd";
			String pattern1 = "yyyyMMdd";
			String patternTime = "HHmm";
			String patternTimeReference = "MMyyddHHmmss";
			SimpleDateFormat format = new SimpleDateFormat(pattern);
			String date = format.format(new Date());
			
			format = new SimpleDateFormat(patternTime);
			String time = format.format(new Date());
			
			format = new SimpleDateFormat(pattern1);
			String fulldate = format.format(new Date());
			
			format = new SimpleDateFormat(patternTimeReference);
			String yearRefUniq = format.format(new Date());
			int segmentCount = 0;
			
			// UNB
			vslScheduleEdi.append("UNB");
			vslScheduleEdi.append("+UNOB:2");
			vslScheduleEdi.append("+TRANSMETRICS:ZZZ");
			vslScheduleEdi.append("+TRANSMETRICS:ZZZ");
			vslScheduleEdi.append("+"+date+":"+time);
			vslScheduleEdi.append("+"+yearRefUniq+"'");
			vslScheduleEdi.append("\n");
			segmentCount++;
			
			// UNH
			vslScheduleEdi.append("UNH");
			vslScheduleEdi.append("+"+yearRefUniq);
			vslScheduleEdi.append("+IFTSAI:D:99B:UN:UN'");
			vslScheduleEdi.append("\n");
			segmentCount++;
			
			// BGM
			vslScheduleEdi.append("BGM");
			vslScheduleEdi.append("+TS2");
			vslScheduleEdi.append("+"+yearRefUniq);
			vslScheduleEdi.append("+2'");
			vslScheduleEdi.append("\n");
			segmentCount++;
			
			//DTM - Document Issued
			vslScheduleEdi.append("DTM");
			vslScheduleEdi.append("+137:"+fulldate+time+":203'");
			vslScheduleEdi.append("\n");
			segmentCount++;
			
			String tmpPort="";
			for (VoyageScheduleDtlBean voyageBean : datBean.getvScheduleList()) {
				if( !tmpPort.equals(voyageBean.getStartPort() ) ) {
					//TDT (Details of Transport)
					vslScheduleEdi.append("TDT");
					vslScheduleEdi.append("+20");
					vslScheduleEdi.append("+"+CommonUtil.returnEmptyForNull(datBean.getVoyageId()));
					vslScheduleEdi.append("+1");
					vslScheduleEdi.append("+8");
					vslScheduleEdi.append("+TMCU:172");
					vslScheduleEdi.append("+");
					vslScheduleEdi.append("+");
					vslScheduleEdi.append("+");
					String imoNo = "";
					String imoCode = "";
					if(datBean.getImoNumber() != null && !datBean.getImoNumber().isEmpty()){
						imoNo = datBean.getImoNumber();
						imoCode = "146";
					}
					String callSign = "";
					String callSignCode = "";
					if(datBean.getCallSign() != null && !datBean.getCallSign().isEmpty()){
						callSign = datBean.getCallSign();
						callSignCode = "103";
					}
					String imoCallSign = "";
					String imoCallSignCode = "";
					String callSignImo = "";
					if(imoNo != null && !imoNo.isEmpty() && callSign != null && !callSign.isEmpty()){
						imoCallSign = imoNo+"/"+callSign;
						imoCallSignCode = imoCode+"/"+callSignCode;
						callSignImo = callSign+"/"+imoNo;
					}else if(imoNo != null && !imoNo.isEmpty()){
						imoCallSign = imoNo;
						imoCallSignCode = imoCode;
						callSignImo = imoNo;
					}else if(callSign != null && !callSign.isEmpty()){
						imoCallSign = callSign;
						imoCallSignCode = callSignCode;
						callSignImo = callSign;
					}
					
					vslScheduleEdi.append(CommonUtil.returnEmptyForNull(imoCallSign)+":"+CommonUtil.returnEmptyForNull(imoCallSignCode)+":11:"+CommonUtil.returnEmptyForNull(datBean.getVesselName())+"'");
					vslScheduleEdi.append("\n");
					segmentCount++;
					
					//RFF(Reference)
					vslScheduleEdi.append("RFF");
					vslScheduleEdi.append("+VON:"+CommonUtil.returnEmptyForNull(datBean.getVoyageId())+"'");
					vslScheduleEdi.append("\n");
					segmentCount++;
					
					if(callSignImo != null && !callSignImo.isEmpty()){
						//RFF(Reference)
						vslScheduleEdi.append("RFF");
						vslScheduleEdi.append("+ZZZ:"+CommonUtil.returnEmptyForNull(datBean.getVoyageId())+"'");
						vslScheduleEdi.append("\n");
						segmentCount++;
					}
					
					
					//FTX
					vslScheduleEdi.append("FTX");
					vslScheduleEdi.append("+AAI");
					vslScheduleEdi.append("+");
					vslScheduleEdi.append("+");
					vslScheduleEdi.append("+"+datBean.getServiceCode()+"'");
					vslScheduleEdi.append("\n");
					segmentCount++;
					
					//POL
					vslScheduleEdi.append("LOC");
					vslScheduleEdi.append("+9");
					vslScheduleEdi.append("+"+voyageBean.getStartPort()+":139:6:"+voyageBean.getPortName()+"'");
					vslScheduleEdi.append("\n");
					segmentCount++;
					
					//DTM - PORT DEPARTURE DATETIME ESTIMATED
					if (voyageBean.getDepartureDate() != null && !voyageBean.getDepartureDate().isEmpty()) {
						String etd[] = voyageBean.getDepartureDate().split(" ");
						String etdDate = etd[0].replace("-", "");
						String etdTime = etd[1].replace(":", "");
						vslScheduleEdi.append("DTM");
						vslScheduleEdi.append("+133:"+etdDate+etdTime+":203'");
						vslScheduleEdi.append("\n");
						segmentCount++;
					}
					
					//First END PORT
					vslScheduleEdi.append("LOC");
					vslScheduleEdi.append("+11");
					vslScheduleEdi.append("+"+voyageBean.getEndPort()+":139:6:"+voyageBean.getEndPort()+"'");
					vslScheduleEdi.append("\n");
					segmentCount++;
					
					//DTM - PORT ARRIVAL DATETIME ESTIMATED
					if(voyageBean.getPodArrivalDate() != null && !voyageBean.getPodArrivalDate().isEmpty()){
						String eta[] = voyageBean.getPodArrivalDate().split(" ");
						String etaDate = eta[0].replace("-", "");
						String etaTime = eta[1].replace(":", "");
						vslScheduleEdi.append("DTM");
						vslScheduleEdi.append("+132:"+etaDate+etaTime+":203'");
						vslScheduleEdi.append("\n");
						segmentCount++;
					}
					
				}else if( tmpPort.equals(voyageBean.getStartPort() ) ) {
					//POL
					vslScheduleEdi.append("LOC");
					vslScheduleEdi.append("+11");
					vslScheduleEdi.append("+"+voyageBean.getEndPort()+":139:6:"+voyageBean.getEndPort()+"'");
					vslScheduleEdi.append("\n");
					segmentCount++;
					
					//DTM - PORT ARRIVAL DATETIME ESTIMATED
					if(voyageBean.getPodArrivalDate() != null && !voyageBean.getPodArrivalDate().isEmpty()){
						String eta[] = voyageBean.getPodArrivalDate().split(" ");
						String etaDate = eta[0].replace("-", "");
						String etaTime = eta[1].replace(":", "");
						vslScheduleEdi.append("DTM");
						vslScheduleEdi.append("+132:"+etaDate+etaTime+":203'");
						vslScheduleEdi.append("\n");
						segmentCount++;
					}
					
				}
				tmpPort=voyageBean.getStartPort();
			}
			
			//NAD
			vslScheduleEdi.append("NAD");
			vslScheduleEdi.append("+CA");
			vslScheduleEdi.append("+TMCU:160:87'");
			vslScheduleEdi.append("\n");
			segmentCount++;
			
			//UNT
			vslScheduleEdi.append("UNT");
			vslScheduleEdi.append("+"+segmentCount);
			vslScheduleEdi.append("+"+yearRefUniq+"'");
			vslScheduleEdi.append("\n");
			//UNZ
			vslScheduleEdi.append("UNZ");
			vslScheduleEdi.append("+1");
			vslScheduleEdi.append("+"+yearRefUniq+"'");
			vslScheduleEdi.append("\n");
			fullPath = writeTextFile(path, vslScheduleEdi.toString(), datBean.getVoyageId(),"TRNSMRVSLSCHEDULEDI_");
		}catch(Exception ex){
			ex.printStackTrace();
		}
		return fullPath;
	}
	
	private String writeTextFile(String path, String content,String vslServiceName, String fileNamePrm) {
		
		String dateTimePattern = "ddMMyyyyHHmmss";
		SimpleDateFormat format = null;
		format = new SimpleDateFormat(dateTimePattern);
		String datetime = format.format(new Date());
		
		String fileName = fileNamePrm+vslServiceName+"_"+datetime+".txt";
		
		String filePath = path + "/"+fileName;
		System.out.println("filepath" + filePath);
		try {
			File file = new File(filePath);
			FileWriter fw = new FileWriter(file.getAbsoluteFile());
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write(content);
			bw.close();
		} catch (IOException e) {
			e.printStackTrace();
		} 
		return fileName;
	}
	
	@Override
	public List<VesselScheduleBean> getYMLVesselVoyageList(String vesselCode, String serviceCode) throws Exception {
		return scheduleVoyageDAO.getYMLVesselVoyageList(vesselCode, serviceCode);
	}

	@Override
	public VesselScheduleBean getTRANSMAREDIList(String voyageNo) throws Exception {
		return scheduleVoyageDAO.getTRANSMAREDIList(voyageNo);
	}
	
	@Override
	public String getSectorCompany(String sector) {
		return scheduleVoyageDAO.getSectorCompany(sector);
	}
	
	@Override
	public List<VoyageScheduleDtlBean> getVoyagePortList(String vesselId, String sectorId) throws Exception {
		return scheduleVoyageDAO.getVoyagePortList(vesselId, sectorId);
	}
	@Override
	public List<VoyageScheduleDtlBean> getVoyagePortList1(List<String> vesselCodes, List<String> serviceCodes) throws Exception {
		return scheduleVoyageDAO.getVoyagePortList1(vesselCodes, serviceCodes);
	}
	
	@Override
	public boolean deleteVoyageByVoyageId(String voyageIds,String service,String userId) {
		return scheduleVoyageDAO.deleteVoyageByVoyageId(voyageIds,service,userId);
	}

	@Override
	public boolean checkglvoyage(VoyageScheduleDtlBean voyageScheduleDtlBean, String userId) {
		// TODO Auto-generated method stub
		return scheduleVoyageDAO.checkglvoyage(voyageScheduleDtlBean,userId);
	}
	
	@Override
	public List<VoyageScheduleDtlBean> viewReport(String vessel,String service) {
		// TODO Auto-generated method stub
		return scheduleVoyageDAO.viewReport(vessel,service);
	}
	
	@Override
	public List<SelectivityBean> getServiceList(String vessel) {
		// TODO Auto-generated method stub
		return scheduleVoyageDAO.getServiceList(vessel);
	}
	

	@Override
	public List<SelectivityBean> getService() {
		// TODO Auto-generated method stub
		return scheduleVoyageDAO.getService();
	}
	
	

	public int generateServiceSheetForBulk(
	        HSSFWorkbook workbook,
	        HSSFSheet excelSheet,
	        List<String> vesselCodes,
	        String serviceCode,
	        String imagePath,
	        HSSFCellStyle headerStyle,
	        HSSFCellStyle mainHeaderStyle,
	        HSSFCellStyle my_style2,
	        HSSFCellStyle my_style3,
	        HSSFCellStyle approvedStyle) throws Exception {

	    String flag = "";
	    String speed = "14";

	    int startRow = 4;

	    ScheduleVoyageResultBean scheduleVoyageResultBean = new ScheduleVoyageResultBean();

	    List<String> serviceList = Arrays.asList(serviceCode);

	    List<VoyageScheduleDtlBean> portList = getPortList1(serviceList);

	    List<VoyageScheduleDtlBean> planPortList =
	            getVoyagePortList1(vesselCodes, serviceList);

	    List<VoyageScheduleDtlBean> actualVoyageScheduleDtlList =
	            getActualVoyageDtlList1(vesselCodes, serviceList, flag);

	    List<VoyageScheduleDtlBean> voyageScheduleDtlList =
	            getVoyageScheduleDtlListNonImr(
	                    vesselCodes,
	                    serviceList,
	                    portList,
	                    speed,
	                    actualVoyageScheduleDtlList.size(),
	                    "",
	                    "",
	                    flag,
	                    ""
	            );

	    List<EmployeeBean> agentList =
	            getAgentList1(portList, vesselCodes, serviceList);

	    scheduleVoyageResultBean.setPortList(portList);
	    scheduleVoyageResultBean.setPlanPortList(planPortList);
	    scheduleVoyageResultBean.setVoyageScheduleDtlList(voyageScheduleDtlList);
	    scheduleVoyageResultBean.setActualVoyageScheduleDtlList(actualVoyageScheduleDtlList);
	    scheduleVoyageResultBean.setAgentList(agentList);
	    scheduleVoyageResultBean.setTerminalList(getTerminalList());

	    // HEADER
	    setExcelHeaderNew1(excelSheet, headerStyle);

	    // MAIN HEADER
	    setExcelMainHeaderNew1(
	            excelSheet,
	            mainHeaderStyle,
	            scheduleVoyageResultBean,
	            imagePath,
	            serviceCode
	    );

	    int lastRow = setExcelRowsNew1Bulk(
	            excelSheet,
	            scheduleVoyageResultBean,
	            my_style2,
	            my_style3,
	            approvedStyle,
	            serviceCode,
	            startRow
	    );
	    
	 // AUTO RESIZE
	    excelSheet.setColumnWidth(0, 25 * 256);
	    excelSheet.setColumnWidth(8, 25 * 256);

	    for (int i = 1; i < 8; i++) {
	        excelSheet.autoSizeColumn(i);

	        int currentWidth = excelSheet.getColumnWidth(i);
	        excelSheet.setColumnWidth(i, currentWidth + 1000);
	    }

	    return lastRow;
	}
	
	
	@Override

	public void exportExcelBulkServiceWise(String filePath, String imagePath) throws Exception {
		
		FileInputStream fileInput = new FileInputStream(filePath+"/ScheduleVoyageBulkNonIMR.xls"); 
		
	    List<String> serviceList = scheduleVoyageDAO.getAllNonIMRServices();
	    HSSFWorkbook workbook = new HSSFWorkbook();
	    HSSFCellStyle my_style = workbook.createCellStyle();
	my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	my_style.setAlignment(my_style.ALIGN_CENTER);
	my_style.setFillForegroundColor(HSSFColor.WHITE.index);
	my_style.setFillPattern(my_style.SOLID_FOREGROUND);
	my_style.setWrapText(true);
	Font font = workbook.createFont();
	font.setFontHeight((short) 350);
	font.setFontName("Arial");
	font.setColor(HSSFColor.GREEN.index);
	font.setBoldweight(Font.BOLDWEIGHT_BOLD);
	font.setFontHeightInPoints((short) 17);
	my_style.setFont(font);


	HSSFCellStyle style = workbook.createCellStyle();
	style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	style.setBottomBorderColor(IndexedColors.BLACK.getIndex());
	style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
	style.setAlignment(style.ALIGN_CENTER);
	style.setLocked(true);
	my_style.setWrapText(true);
	style.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
	style.setFillPattern(style.SOLID_FOREGROUND);
	Font font1 = workbook.createFont();
	font1.setFontHeight((short) 300);
	font1.setFontName("Arial");
	font1.setColor(HSSFColor.BLACK.index);
	font1.setBoldweight((short) 25);
	font1.setFontHeightInPoints((short) 10);
	style.setFont(font1);


	HSSFCellStyle my_style2 = workbook.createCellStyle();
	my_style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	my_style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
	my_style2.setLocked(true);
	my_style.setWrapText(true);

	Font innerFont = workbook.createFont();
	innerFont.setFontHeight((short) 200);
	innerFont.setFontName("Arial");
	innerFont.setColor(HSSFColor.BLACK.index);
	innerFont.setFontHeightInPoints((short) 10);
	my_style2.setFont(innerFont);


	HSSFCellStyle my_style3 = (HSSFCellStyle) workbook.createCellStyle();

	my_style3.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	my_style3.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_style3.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	my_style3.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);

	// --- BORDER COLOR ---

	my_style3.setTopBorderColor(HSSFColor.GREEN.index);
	my_style3.setBottomBorderColor(HSSFColor.GREEN.index);
	my_style3.setLeftBorderColor(HSSFColor.GREEN.index);
	my_style3.setRightBorderColor(HSSFColor.GREEN.index);

	// --- FILL COLOR ---
	// The object name for the light green background is HSSFColor.LIGHT_GREEN.index
	my_style3.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
	my_style3.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);

	// --- FONT STYLE ---
	// The object name for the dark blue text is HSSFColor.DARK_BLUE.index
	Font imageFont = workbook.createFont();
	imageFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
	imageFont.setColor(HSSFColor.DARK_BLUE.index);
	imageFont.setFontHeightInPoints((short) 12);
	imageFont.setFontName("Arial");
	my_style3.setFont(imageFont);

	// --- ALIGNMENT ---
	my_style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
	HSSFCellStyle approvedStyle = workbook.createCellStyle();
	approvedStyle.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
	approvedStyle.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
	approvedStyle.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
	approvedStyle.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
	my_style.setWrapText(true);
	approvedStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
	approvedStyle.setAlignment(HSSFCellStyle.ALIGN_LEFT);
	Font apFont = workbook.createFont();
	apFont.setFontHeight((short) 200);
	apFont.setFontName("Arial");
	apFont.setColor(HSSFColor.BLUE.index);
	apFont.setFontHeightInPoints((short) 10);
	approvedStyle.setFont(apFont);
	approvedStyle.setLocked(true);

	    for (String serviceCode : serviceList) {
	    	 System.out.println("Creating sheet for service: " + serviceCode);
	    	
	        String sheetName = serviceCode.replaceAll("[^a-zA-Z0-9]", "_");
	        HSSFSheet sheet = workbook.createSheet(sheetName);
	        List<String> vesselList = scheduleVoyageDAO.getVesselsByService(serviceCode);
	        generateServiceSheetForBulk(
	                workbook,
	                sheet,
	                vesselList,
	                serviceCode,
	                imagePath,
	                style,          // headerStyle
	                my_style,       // mainHeaderStyle
	                my_style2,      // inner cell
	                my_style3,      // image cell
	                approvedStyle   // approved
	        );

	    }
	    
	    System.out.println("Total sheets created: " + workbook.getNumberOfSheets());
	    System.out.println("Writing file to: " + filePath);

		writeExcel(workbook, filePath);
	}

	
	public int setExcelRowsNew1Bulk(
	        HSSFSheet excelSheet,
	        ScheduleVoyageResultBean scheduleVoyageResultBean,
	        HSSFCellStyle my_style2,
	        HSSFCellStyle my_style3,
	        HSSFCellStyle apStyle,
	        String serviceNo,
	        int startRow) {

	    int rowCount = startRow;
	    int prevRowCount = startRow;

	    try {

	        List<VoyageScheduleDtlBean> combinedList = new ArrayList<>();

	        if (scheduleVoyageResultBean.getActualVoyageScheduleDtlList() != null)
	            combinedList.addAll(scheduleVoyageResultBean.getActualVoyageScheduleDtlList());

	        if (scheduleVoyageResultBean.getVoyageScheduleDtlList() != null)
	            combinedList.addAll(scheduleVoyageResultBean.getVoyageScheduleDtlList());

	        List<VoyageScheduleDtlBean> voyageScheduleDtlList = combinedList;

	        String prevVoyageId = "";
	        String prevLeg = "";
	        int prevLegStartRow = rowCount;

	        for (VoyageScheduleDtlBean objDtlList : voyageScheduleDtlList) {

	            HSSFCellStyle style;

	            if (!CommonUtil.returnEmptyForNull(objDtlList.getVoyageFlag()).isEmpty()
	                    && objDtlList.getVoyageFlag().equalsIgnoreCase("actualVoyage")) {
	                style = apStyle;
	            } else {
	                style = my_style2;
	            }

	            Row row1 = excelSheet.createRow(rowCount);
	            row1.setHeight((short) 350);

	            // SERVICE
	            Cell cell0 = row1.createCell(0);
	            cell0.setCellStyle(style);
	            cell0.setCellValue(serviceNo);

	            // VOYAGE
	            String combined = objDtlList.getVesselCode() + objDtlList.getVoyageId();
	            Cell cell1 = row1.createCell(1);
	            cell1.setCellStyle(style);
	            cell1.setCellValue(combined);

	            // PORT
	            Cell cell2 = row1.createCell(2);
	            cell2.setCellStyle(style);
	            cell2.setCellValue(objDtlList.getStartPort());

	            // LEG
	            Cell cell3 = row1.createCell(3);
	            cell3.setCellStyle(style);

	            String currentLeg = objDtlList.getLeg();
	            if (currentLeg == null || currentLeg.equals("0"))
	                currentLeg = "";

	            if (!prevLeg.equals(currentLeg)) {

	                if (prevLegStartRow < rowCount - 1) {
	                    excelSheet.addMergedRegion(
	                            new CellRangeAddress(prevLegStartRow, rowCount - 1, 3, 3));
	                }

	                cell3.setCellValue(currentLeg);
	                prevLegStartRow = rowCount;

	            } else {
	                cell3.setCellValue("");
	            }

	            prevLeg = currentLeg;

	            // DATE FORMATS
	            SimpleDateFormat existFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
	            SimpleDateFormat sformat = new SimpleDateFormat("E dd/MM/yyyy HH:mm");

	            Date eta = existFormat.parse(objDtlList.getEta());

	            Calendar cal = Calendar.getInstance();
	            cal.setTime(eta);

	            int berthHour = objDtlList.getBerthingHour() != null ?
	                    Integer.parseInt(objDtlList.getBerthingHour()) : 0;

	            int berthMin = objDtlList.getBerthingMin() != null ?
	                    Integer.parseInt(objDtlList.getBerthingMin()) : 0;

	            cal.add(Calendar.HOUR_OF_DAY, berthHour);
	            cal.add(Calendar.MINUTE, berthMin);
	            Date etb = cal.getTime();

	            int portHour = objDtlList.getPortHour() != null ?
	                    Integer.parseInt(objDtlList.getPortHour()) : 0;

	            int portMin = objDtlList.getPortMin() != null ?
	                    Integer.parseInt(objDtlList.getPortMin()) : 0;

	            cal.add(Calendar.HOUR_OF_DAY, portHour);
	            cal.add(Calendar.MINUTE, portMin);
	            Date ets = cal.getTime();

	            // ETA
	            Cell cell4 = row1.createCell(4);
	            cell4.setCellStyle(style);
	            cell4.setCellValue(sformat.format(eta));

	            // ETB
	            Cell cell5 = row1.createCell(5);
	            cell5.setCellStyle(style);
	            cell5.setCellValue(sformat.format(etb));

	            // ETS
	            Cell cell6 = row1.createCell(6);
	            cell6.setCellStyle(style);
	            cell6.setCellValue(sformat.format(ets));

	            // ROTATION
	            Cell cell7 = row1.createCell(7);
	            cell7.setCellStyle(style);
	            cell7.setCellValue(objDtlList.getRotationNo());

	            // REMARK
	            Cell cell8 = row1.createCell(8);
	            cell8.setCellStyle(style);
	            cell8.setCellValue(objDtlList.getRemark());

	            // MERGE SERVICE & VOYAGE
	            String currentVoyageId = objDtlList.getVoyageId();

	            if (!prevVoyageId.isEmpty() && !prevVoyageId.equals(currentVoyageId)) {

	                excelSheet.addMergedRegion(
	                        new CellRangeAddress(prevRowCount, rowCount - 1, 0, 0));

	                excelSheet.addMergedRegion(
	                        new CellRangeAddress(prevRowCount, rowCount - 1, 1, 1));

	                prevRowCount = rowCount;
	            }

	            prevVoyageId = currentVoyageId;

	            rowCount++;
	        }

	        // FINAL MERGE
	        if (!prevVoyageId.isEmpty()) {

	            excelSheet.addMergedRegion(
	                    new CellRangeAddress(prevRowCount, rowCount - 1, 0, 0));

	            excelSheet.addMergedRegion(
	                    new CellRangeAddress(prevRowCount, rowCount - 1, 1, 1));
	        }

	        if (prevLegStartRow < rowCount - 1) {

	            excelSheet.addMergedRegion(
	                    new CellRangeAddress(prevLegStartRow, rowCount - 1, 3, 3));
	        }

	        setExcelFodder(excelSheet, my_style3, rowCount);

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return rowCount;
	}

	
//	public int setExcelRowsNew1Bulk(
//	        HSSFSheet excelSheet,
//	        ScheduleVoyageResultBean scheduleVoyageResultBean,
//	        HSSFCellStyle my_style2,
//	        HSSFCellStyle my_style3,
//	        HSSFCellStyle apStyle,
//	        String serviceNo,
//	        int startRow) {
//
//	    int rowCount = startRow;
//	    int prevRowCount = startRow;
//	    String voyageId = "";
//
//	    try {
//
//	        List<VoyageScheduleDtlBean> combinedList = new ArrayList<>();
//
//	        if (scheduleVoyageResultBean.getActualVoyageScheduleDtlList() != null) {
//	            combinedList.addAll(scheduleVoyageResultBean.getActualVoyageScheduleDtlList());
//	        }
//
//	        if (scheduleVoyageResultBean.getVoyageScheduleDtlList() != null) {
//	            combinedList.addAll(scheduleVoyageResultBean.getVoyageScheduleDtlList());
//	        }
//
//	        List<VoyageScheduleDtlBean> voyageScheduleDtlList = combinedList;
//
//	        String prevVoyageId = "";
//	        String prevLeg = "";
//	        int prevLegStartRow = rowCount;
//
//	        for (VoyageScheduleDtlBean objDtlList : voyageScheduleDtlList) {
//
//	            HSSFCellStyle style;
//
//	            if (!CommonUtil.returnEmptyForNull(objDtlList.getVoyageFlag()).isEmpty()
//	                    && objDtlList.getVoyageFlag().equalsIgnoreCase("actualVoyage")) {
//	                style = apStyle;
//	            } else {
//	                style = my_style2;
//	            }
//
//	            style.setLocked(true);
//	            style.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
//
//	            Row row1 = excelSheet.createRow(rowCount);
//	            row1.setHeight((short) 350);
//
//	            // 🔹 Service
//	            Cell cell0 = row1.createCell(0);
//	            cell0.setCellStyle(style);
//	            cell0.setCellValue(serviceNo);
//
//	            // 🔹 Voyage
//	            String combined = objDtlList.getVesselCode() + objDtlList.getVoyageId();
//	            Cell cell1 = row1.createCell(1);
//	            cell1.setCellStyle(style);
//	            cell1.setCellValue(combined);
//
//	            SimpleDateFormat existFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
//	            SimpleDateFormat sformat = new SimpleDateFormat("E dd/MM/yyyy HH:mm");
//
//	            Date eta = existFormat.parse(objDtlList.getEta());
//
//	            Calendar cal = Calendar.getInstance();
//	            cal.setTime(eta);
//
//	            int berthHour = objDtlList.getBerthingHour() != null
//	                    ? Integer.parseInt(objDtlList.getBerthingHour()) : 0;
//
//	            int berthMin = objDtlList.getBerthingMin() != null
//	                    ? Integer.parseInt(objDtlList.getBerthingMin()) : 0;
//
//	            cal.add(Calendar.HOUR_OF_DAY, berthHour);
//	            cal.add(Calendar.MINUTE, berthMin);
//	            Date etb = cal.getTime();
//
//	            int portHour = objDtlList.getPortHour() != null
//	                    ? Integer.parseInt(objDtlList.getPortHour()) : 0;
//
//	            int portMin = objDtlList.getPortMin() != null
//	                    ? Integer.parseInt(objDtlList.getPortMin()) : 0;
//
//	            cal.add(Calendar.HOUR_OF_DAY, portHour);
//	            cal.add(Calendar.MINUTE, portMin);
//	            Date ets = cal.getTime();
//
//	            Cell cell2 = row1.createCell(2);
//	            cell2.setCellStyle(style);
//	            cell2.setCellValue(objDtlList.getStartPort());
//
//	            Cell cell4 = row1.createCell(4);
//	            cell4.setCellStyle(style);
//	            cell4.setCellValue(sformat.format(eta));
//
//	            Cell cell5 = row1.createCell(5);
//	            cell5.setCellStyle(style);
//	            cell5.setCellValue(sformat.format(etb));
//
//	            Cell cell6 = row1.createCell(6);
//	            cell6.setCellStyle(style);
//	            cell6.setCellValue(sformat.format(ets));
//
//	            Cell cell7 = row1.createCell(7);
//	            cell7.setCellStyle(style);
//	            cell7.setCellValue(objDtlList.getRotationNo());
//
//	            Cell cell8 = row1.createCell(8);
//	            cell8.setCellStyle(style);
//	            cell8.setCellValue(objDtlList.getRemark());
//
//	            rowCount++;
//	        }
//
//	        setExcelFodder(excelSheet, my_style3, rowCount);
//
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	    }
//
//	    return rowCount;
//	}
	

	@Override
	public ScheduleVoyageResultBean updateIMRSchedule(VoyageScheduleDtlBean bean) {
	    ScheduleVoyageResultBean result = new ScheduleVoyageResultBean();
	    int rowsAffected = 0;
	    
	    try {
	        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
	        String voyageid= bean.getVesselCode() + bean.getVoyageId();
	        // 1. Calculate Durations
	        if (bean.getEta() != null && bean.getEtb() != null && bean.getEts() != null) {
	            LocalDateTime eta = LocalDateTime.parse(bean.getEta(), formatter);
	            LocalDateTime etb = LocalDateTime.parse(bean.getEtb(), formatter);
	            LocalDateTime ets = LocalDateTime.parse(bean.getEts(), formatter);

	            Duration berthDiff = Duration.between(eta, etb);
	            bean.setBerthingHour(String.valueOf(berthDiff.toHours()));
	            bean.setBerthingMin(String.valueOf(berthDiff.toMinutes() % 60));

	            Duration portStayDiff = Duration.between(etb, ets);
	            bean.setPortHour(String.valueOf(portStayDiff.toHours()));
	            bean.setPortMin(String.valueOf(portStayDiff.toMinutes() % 60));
	        }
	        
	        LocalDateTime eta = LocalDateTime.parse(bean.getEta(), formatter);
	        String etaDb = eta.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

	        // 2. Execute Update based on ID presence
	        if (bean.getVesselVoyageScheduleDtlId() != null) {
	            String sql = "UPDATE vsl_voyage_schedule_dtl SET eta = ?::timestamp, vsl_voy_sch_dtl_rmks = ?, " +
	                         " berth_hour = ?::bigint, berth_min = ?::bigint, " +
	                         " stay_hrs = ?::bigint, stay_min = ?::bigint  " +
	                         "WHERE vsl_voyage_schedule_dtl_id = ?";
	            
	            rowsAffected = jdbcTemplate.update(sql, etaDb, bean.getRemark(),
	                                bean.getBerthingHour(), bean.getBerthingMin(), 
	                                bean.getPortHour(), bean.getPortMin(),
	                                bean.getVesselVoyageScheduleDtlId());
	        } else {
	            // Corrected SQL: Use 'etd' instead of 'ets' and remove 'etb' if it doesn't exist
	            String sql = "UPDATE voyage_port SET eta = ?::timestamp, voyage_remarks = ?, " +
	                         " berth_hour = ?::bigint, berth_min = ?::bigint, " +
	                         " stay_hrs = ?::bigint, stay_min = ?::bigint  " +
	                         "WHERE voyage_id = ? AND from_port_id = ? AND port_sequence = ?";
	            
	            rowsAffected = jdbcTemplate.update(sql, etaDb, bean.getRemark(), 
	                                bean.getBerthingHour(), bean.getBerthingMin(), 
	                                bean.getPortHour(), bean.getPortMin(),
	                               voyageid, bean.getStartPort(), bean.getPortSequence());
	        }

	        // 3. Set result based on DB outcome
	        if (rowsAffected > 0) {
	            result.setSuccess(true);
	            result.setMessage("Schedule updated successfully.");
	        } else {
	            result.setSuccess(false);
	            result.setMessage("No records were updated. Check ID/Sequence.");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	        result.setSuccess(false);
	        result.setMessage("Error during update: " + e.getMessage());
	    }
	    
	    return result;
	}
	

	
}
