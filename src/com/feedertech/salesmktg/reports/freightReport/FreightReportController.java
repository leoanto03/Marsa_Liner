package com.feedertech.salesmktg.reports.freightReport;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.pricing.customerRateRequest.CustomerRateReqService;
import com.feedertech.salesmktg.pricing.transcustomerRateRequest.TransCustomerRateReqService;
import com.feedertech.salesmktg.qtariff.TariffResultBean;
import com.itextpdf.text.Document;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.PdfWriter;

@Controller
@RequestMapping(value = "app/freightReport")
public class FreightReportController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(FreightReportController.class);
	@Autowired
	ServletContext context;
	@Autowired
	FreightReportService objFreightReportService;
	
	@Autowired
	private TransCustomerRateReqService transCustomerRateReqService;
	
	@Autowired
	private CustomerRateReqService CustomerRateReqService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/reportDesign")
	public @ResponseBody FreightReportResultBean reportDesign() throws CustomException {
		FreightReportResultBean freightReportResultBean = new FreightReportResultBean();

		try {
			freightReportResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "freightReport.xml"));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return freightReportResultBean;
	}

	@RequestMapping("/list")
	public @ResponseBody FreightReportResultBean getList(@RequestBody FreightReportBean bean) throws CustomException {
		FreightReportResultBean freightReportResultBean = new FreightReportResultBean();

		try {
			freightReportResultBean.setlFreightReportBean(objFreightReportService.getFreightReportList(bean));
			freightReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3465", "", "Search");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return freightReportResultBean;
	}

	@RequestMapping(value = "/viewExcel", method = RequestMethod.POST)
	public @ResponseBody FreightReportResultBean exportExcel(@RequestBody FreightReportBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		FreightReportResultBean freightReportResultBean = new FreightReportResultBean();
		try {
//			List<FreightReportBean> ob = new ArrayList<>();
//			ob = objFreightReportService.getFreightReportList(bean);
			String timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
			System.out.println("START"+timeStamp);
			
			objFreightReportService.excellexport(bean,ConfigurationProps.exportFilesPath);
			
			timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());
			System.out.println("END"+timeStamp);

			freightReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return freightReportResultBean;
	}
	
	@RequestMapping("/reportDesignCustTariff")
	public @ResponseBody FreightReportResultBean reportDesignCustTariff() throws CustomException {
		FreightReportResultBean freightReportResultBean = new FreightReportResultBean();

		try {
			freightReportResultBean.setHeaderList(XmlDomParser.getReportHeader(context, "custTariffReport.xml"));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return freightReportResultBean;
	}

	@RequestMapping("/listCustTariff")
	public @ResponseBody FreightReportResultBean getListCustTariff(@RequestBody FreightReportBean bean) throws CustomException {
		FreightReportResultBean freightReportResultBean = new FreightReportResultBean();

		try {
			freightReportResultBean.setlCustomerTariffReportBean(objFreightReportService.getCustTariffList(bean));
			freightReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}

		return freightReportResultBean;
	}

	@RequestMapping(value = "/viewExcelCustTariff", method = RequestMethod.POST)
	public @ResponseBody FreightReportResultBean exportExcelCustTariff(@RequestBody FreightReportBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		FreightReportResultBean freightReportResultBean = new FreightReportResultBean();
		try {
			createCustTariffAttaachment(bean);
			freightReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return freightReportResultBean;
	}
	
	@RequestMapping("/sendMailExcelCustTariff")
	public @ResponseBody TariffResultBean sendMail(@RequestBody FreightReportBean quotationBean, HttpServletRequest request) throws CustomException {
		TariffResultBean quotationResultBean = new TariffResultBean();

		try {
			createCustTariffAttaachment(quotationBean);
			quotationResultBean.setSuccess(objFreightReportService.sendCustTariffMail(quotationBean, ConfigurationProps.exportFilesPath+"/"+quotationBean.getFilename()));

		} catch (Exception e) {
			quotationResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return quotationResultBean;
	}
	
	public void createCustTariffAttaachment(FreightReportBean bean) {
		FreightReportResultBean freightReportResultBean = new FreightReportResultBean();
		try {
			String fileName = ConfigurationProps.exportFilesPath+"/"+bean.getFilename();
			String path = fileName ;
			OutputStream os = new FileOutputStream(path);
			freightReportResultBean.setlCustomerTariffReportBean(objFreightReportService.getCustTariffList(bean));
			List<String> headers = Arrays.asList("QUOTATION NO.","CUSTOMER","SECTOR", "POL", "FPOD", "TERMS OF SHIPMENT", "VALID FROM","VALID TO",  "OF-M20", "OF-M40", "OF-D20", "OF-D40", "OF-R20", "OF-R40","IMCO-D20","IMCO-D40","BAF -M20","BAF -M40","BAF -D20","BAF -D40","EWRI -M20","EWRI -M40","EWRI -D20","EWRI -D40","STATUS","REMARK");
			Context context = new Context();
			context.putVar("subLedger", freightReportResultBean.getlCustomerTariffReportBean());
			SimpleExporter exporter = new SimpleExporter();

			exporter.gridExport(headers, freightReportResultBean.getlCustomerTariffReportBean(), "quotationNo,mloshtname,sector,pol,fpod,shipment,validFrom,validTo,ofm20,ofm40,ofd20,ofd40,ofr20,ofr40,imcod20,imcod40,bafm20,bafm40,bafd20,bafd40,ewrim20,ewrim40,ewrid20,ewrid40,quotType,remarks", os);
		
			
			POIFSFileSystem fs = new POIFSFileSystem(new FileInputStream(path));
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			wb_hssf = new HSSFWorkbook(fs);
//			Sheet sheet = wb_hssf.getSheetAt(0);
			
			HSSFWorkbook workbook = new HSSFWorkbook(new FileInputStream(new File(path)));
		    HSSFSheet sheet = workbook.getSheetAt(0);
		    
//			Workbook workbook = new XSSFWorkbook(new FileInputStream(new File(fileName)));
	        HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			org.apache.poi.ss.usermodel.Font fontms = workbook.createFont();
			fontms.setFontHeight((short) 200);
			fontms.setFontName("Arial");
			fontms.setColor(HSSFColor.BLACK.index);
			fontms.setBoldweight(org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD);
			fontms.setFontHeightInPoints((short) 12);
			my_style.setFont(fontms);
			
			/*
			 * Row row1 = sheet.createRow((short)
			 * freightReportResultBean.getlCustomerTariffReportBean().size()+2);
			 * Cell cell = row1.createCell((short) 0); sheet.setColumnWidth(0,
			 * 3000); cell.setCellStyle(my_style); StringBuffer sb = new
			 * StringBuffer(); sb.append("\n \n " +
			 * "\n Direct Service Terms and Conditions:"
			 * +"\n\n ·          BAF surcharge as per MGO / VLSFO will be applicable on all direct / through / CYFO /FICY shipments basis advisory."
			 * +"\n ·          Rate approved subject to space and approval on all legs till final destination"
			 * + " \n ·          Rates quoted are in USD" +
			 * " \n ·          Shipment terms FIFO" +
			 * " \n ·          Payment Terms : As per current agreement" +
			 * " \n ·          Payment Center : Please advise" +
			 * " \n ·          Mode of payment :- Cheque / Online Transfer only"
			 * +
			 * " \n ·          Rate Validity: If loadings not effected within 10 days, please check with us for rates at the time of booking the shipment as market is volatile and rates are changing constantly."
			 * +
			 * " \n ·          Imco / Reefer / OOG loadings are subject to OPS approval on every vessel"
			 * +
			 * " \n ·          Imco 5.1 / 5.2 surcharge / mixed imco : Subject to OPS approval on cargo. Rates to be offered at the time of booking"
			 * + " \n ·          OOG surcharge : 100% on slot kills" +
			 * " \n ·          Flexi loading is Subject to OPS approval on brand and cargo. Rates to be offered at the time of booking"
			 * +
			 * " \n ·          MT containers with 5 MT or above, Laden rates will be applicable"
			 * +
			 * " \n ·          Mixed Imco will have a different surcharge on the UAE Coastal sector. Please check prior to loading."
			 * +
			 * " \n ·          Any GRI or surcharge change will apply as per our notice circulated periodically.\n\n"
			 * ); cell.setCellValue(sb.toString()); row1.setHeightInPoints(300);
			 */
			FileOutputStream fileOut = new FileOutputStream(path);
			workbook.write(fileOut);
			fileOut.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@RequestMapping(value = "/pdfCustTariff", method = RequestMethod.POST)
	public @ResponseBody FreightReportResultBean pdfCustTariff(@RequestBody FreightReportBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		FreightReportResultBean freightReportResultBean = new FreightReportResultBean();
		try {
			freightReportResultBean.setlCustomerTariffReportBean(objFreightReportService.getCustTariffList(bean));
			Document document = new Document();
			document.setPageSize(PageSize.A2);
			PdfWriter.getInstance(document, new FileOutputStream(ConfigurationProps.exportFilesPath+"/"+bean.getFilename()));
			document.open();
			document.add(objFreightReportService.createTable(freightReportResultBean));
			document.newPage();
			
			Font boldFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
			Font normalFont = new Font(Font.FontFamily.HELVETICA, 10, Font.ITALIC);
			
			/*
			 * PdfPTable table=new PdfPTable(1);
			 * 
			 * PdfPCell pdfWordCell = new PdfPCell(); Phrase firstLine = new
			 * Phrase("Direct Service Terms and Conditions:", boldFont );
			 * 
			 * 
			 * pdfWordCell.addElement(firstLine );
			 * 
			 * String para2 = " \n \n"
			 * +"\n ·          BAF surcharge as per MGO / VLSFO will be applicable on all direct / through / CYFO /FICY shipments basis advisory."
			 * +"\n ·          Rate approved subject to space and approval on all legs till final destination"
			 * + " \n ·          Rates quoted are in USD" +
			 * " \n ·          Shipment terms FIFO" +
			 * " \n ·          Payment Terms : As per current agreement" +
			 * " \n ·          Payment Center : Please advise" +
			 * " \n ·          Mode of payment :- Cheque / Online Transfer only"
			 * +
			 * " \n ·          Rate Validity: If loadings not effected within 10 days, please check with us for rates at the time of booking the shipment as market is volatile and rates are changing constantly."
			 * +
			 * " \n ·          Imco / Reefer / OOG loadings are subject to OPS approval on every vessel"
			 * +
			 * " \n ·          Imco 5.1 / 5.2 surcharge / mixed imco : Subject to OPS approval on cargo. Rates to be offered at the time of booking"
			 * + " \n ·          OOG surcharge : 100% on slot kills" +
			 * " \n ·          Flexi loading is Subject to OPS approval on brand and cargo. Rates to be offered at the time of booking"
			 * +
			 * " \n ·          MT containers with 5 MT or above, Laden rates will be applicable"
			 * +
			 * " \n ·          Mixed Imco will have a different surcharge on the UAE Coastal sector. Please check prior to loading."
			 * +
			 * " \n ·          Any GRI or surcharge change will apply as per our notice circulated periodically."
			 * ; Phrase secondLine = new Phrase(para2, normalFont );
			 * pdfWordCell.addElement(secondLine );
			 * 
			 * table.addCell( pdfWordCell );
			 * 
			 * document.add(table);
			 */
			document.close();
			freightReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return freightReportResultBean;
	}
	
	@RequestMapping("/generateQuote")
	public @ResponseBody FreightReportResultBean generate(@RequestBody FreightReportBean bean) throws CustomException {
		
		FreightReportResultBean objsummarybean = new FreightReportResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			
			for (int i = 0; i < bean.getGenQuotation().size(); i++) {

				String quotationNo = bean.getGenQuotation().get(i).getQuotationNo();

				if (quotationNo.startsWith("RRT")) {

					bean.setSelTransQuotation(transCustomerRateReqService.getSummary(quotationNo));

					bean.getSelTransQuotation().get(0).setDataOfIssues(bean.getSelTransQuotation().get(0).getDataOfIssue());
					bean.getSelTransQuotation().get(0).setMlo(bean.getMloshtname());
					bean.getSelTransQuotation().get(0).setChargesDetails(bean.getSelTransQuotation().get(0).getCharges());

					objsummarybean = objFreightReportService.generateTransQuot(bean, 0);
					
					if(objsummarybean.isSuccess()) {
						objsummarybean.setMessage("success");
					}
			
				} else if (quotationNo.startsWith("RR")) {

					bean.setSelQuotation(CustomerRateReqService.getQuotationSummary(quotationNo));
					bean.getSelQuotation().get(0).setMloCode(bean.getMloshtname());
					objsummarybean = objFreightReportService.generateQuot(bean, userId);
					if(objsummarybean.isSuccess()) {
						objsummarybean.setMessage("success");
					}
				}
			}
			
		} catch (Exception e) {
			if (e.getMessage() != null) {
				e.printStackTrace();
				objsummarybean.setMessage(e.getMessage());
				objsummarybean.setSuccess(false);
			}
		}

		return objsummarybean;
	}
	
	@RequestMapping("/voyageListMultiselect")
	public @ResponseBody FreightReportResultBean  getVoyageListMultiselect(@RequestParam("vesselCode") String vesselCode) throws CustomException {
		FreightReportResultBean voyageList = new FreightReportResultBean();

		try {
			voyageList.setChartBean(objFreightReportService.getVoyageListMultiselect(vesselCode));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return voyageList;
	}
	
	
}
