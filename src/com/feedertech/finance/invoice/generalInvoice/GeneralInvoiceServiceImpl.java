package com.feedertech.finance.invoice.generalInvoice;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.StringReader;
import java.math.RoundingMode;
import java.net.MalformedURLException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.ExpressLetterhead;
import com.feedertech.finance.invoice.InvoiceDAO;
import com.feedertech.finance.invoice.InvoiceIssuerBankDetail;
import com.feedertech.finance.invoice.InvoiceIssuerProfile;
import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.operations.documentation.BillOfLaddingBean;
import com.feedertech.operations.documentation.BillOfLaddingResultBean;
import com.lowagie.text.Anchor;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.html.simpleparser.HTMLWorker;
import com.lowagie.text.html.simpleparser.StyleSheet;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@Service
public class GeneralInvoiceServiceImpl implements GeneralInvoiceService {

	@Autowired
	GeneralInvoiceDao objGeneralInvoiceDao;
	

	@Autowired
	InvoiceDAO invoicedao;


	@Override
	public List<GeneralInvoiceBean> getGeneralInvoiceList(int limit, int offset, String formCode, String userId) throws Exception {

		return objGeneralInvoiceDao.getGeneralInvoiceList(limit, offset, formCode, userId);
	}
	
	@Override
	public List<GeneralInvoiceBean> getEInvoiceList(int limit, int offset, String formCode, String userId) {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.getEInvoiceList(limit, offset, formCode, userId);
	}
	
	@Override
	public List<GeneralInvoiceBean> getGeneralInvoiceListAll(int limit, int offset, String formCode, String userId) throws Exception {

		return objGeneralInvoiceDao.getGeneralInvoiceListAll(limit, offset, formCode, userId);
	}

	@Override
	public List<GeneralInvoiceBean> getMloMaster(String sCustomerCode,String sPol) {
		return objGeneralInvoiceDao.getMloMaster(sCustomerCode,sPol);
	}

	@Override
	public List<GeneralInvoiceBean> getCustomerList() {
		return objGeneralInvoiceDao.getCustomerList();
	}
	
	@Override
	public List<GeneralInvoiceBean> getQuotationList(String customerName,String sPol,String sPod) {
		return objGeneralInvoiceDao.getQuotationList(customerName,sPol,sPod);
	} 

	@Override
	public List<GeneralInvoiceBean> getVesselList() {
		return objGeneralInvoiceDao.getVesselList();
	}

	@Override
	public List<GeneralInvoiceBean> getVoyageList(String vesselCode) {
		return objGeneralInvoiceDao.getVoyageList(vesselCode);
	}
	
	@Override
	public List<GeneralInvoiceBean> getVesselListFilter(String companyCode){
		return objGeneralInvoiceDao.getVesselListFilter(companyCode);
	}

	@Override
	public List<GeneralInvoiceBean> getportList(String sVoyageCode) {
		return objGeneralInvoiceDao.getportList(sVoyageCode);
	}

	@Override
	public List<GeneralInvoiceBean> getAccountHeadList() {
		return objGeneralInvoiceDao.getAccountHeadList();
	}
	
	@Override
	public List<GeneralInvoiceBean> getAccountHeadListFilter() {
		return objGeneralInvoiceDao.getAccountHeadListFilter();
	}

	@Override
	@Transactional
	public GeneralInvoiceResultBean saveGeneralInvoice(GeneralInvoiceBean objGeneralInvoiceBean,String userId,String mode) throws Exception {
		return objGeneralInvoiceDao.saveGeneralInvoice(objGeneralInvoiceBean, userId,mode);
	}
	
	@Override
	public List<GeneralInvoiceBean> getAccountHeadListGL() {
		return objGeneralInvoiceDao.getAccountHeadListGL();
	}

	
	@Override
	public GeneralInvoiceResultBean saveGeneralInvoicePreview(GeneralInvoiceBean objGeneralInvoiceBean,String userId,String mode) throws Exception {
		return objGeneralInvoiceDao.saveGeneralInvoicePreview(objGeneralInvoiceBean, userId,mode);
	}
	
	@Override
	public GeneralInvoiceResultBean checkDuplicateInvoice(GeneralInvoiceBean objGeneralInvoiceBean) throws Exception {
		return objGeneralInvoiceDao.checkDuplicateInvoice(objGeneralInvoiceBean);
	}

	@Override
	public List<GeneralInvoiceBean> getBlList(String sVoyageCode,String sPol,String sCustomer) {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.getBlList(sVoyageCode,sPol,sCustomer);
	}

	@Override
	public GeneralInvoiceBean edit(String generalInvoiceNo) {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.edit(generalInvoiceNo);
	}

	@Override
	public GeneralInvoiceBean fetchDetailList(String sBlno) {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.fetchDetailList(sBlno);
	}
	
	@Transactional
	@Override
	public boolean updateGeneralInvoice(GeneralInvoiceBean objGeneralInvoiceBean,String userId) throws Exception {
		return objGeneralInvoiceDao.updateGeneralInvoice(objGeneralInvoiceBean,userId);
	}

	@Transactional
	@Override
	public boolean deleteGiData(String generalInvoiceNo) {
		return objGeneralInvoiceDao.deleteGiData(generalInvoiceNo);
	}

	@Override
	public List<GeneralInvoiceBean> getCompanyList() {
		return objGeneralInvoiceDao.getCompanyList();
	}
	

	@Override
	public List<GeneralInvoiceBean> getMLOMisc() {
		return objGeneralInvoiceDao.getMLOMisc();
	}

	@Override
	public String getCompanyCurrency(String sCompanyCode) {
		return objGeneralInvoiceDao.getCompanyCurrency(sCompanyCode);
	}

	@Override
	public PrintGeneralInvoiceBean getGeneralInvoiceForView(String invoiceNo) {
		return objGeneralInvoiceDao.getGeneralInvoiceForView(invoiceNo);
	}

	@Override
	public PrintGeneralInvoiceBean getGeneralInvoiceForViewHAP(String invoiceNo) {
		return objGeneralInvoiceDao.getGeneralInvoiceForViewHAP(invoiceNo);
	}
	
	@Override
	public PrintGeneralInvoiceBean getGeneralInvoiceForViewPreview(String invoiceNo) {
		return objGeneralInvoiceDao.getGeneralInvoiceForViewPreview(invoiceNo);
	}
	
	@Override
	public PrintGeneralInvoiceBean getGeneralInvoiceForView2(String invoiceNo) {
		return objGeneralInvoiceDao.getGeneralInvoiceForView2(invoiceNo);
	}

	@Override
	public String checkPayerForIndiaBankDetails(String invoice) {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.checkPayerForIndiaBankDetails(invoice);
	}
	
	@Override
	public String checkPayerForIndiaBankDetailsPreview(String invoice) {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.checkPayerForIndiaBankDetailsPreview(invoice);
	}
	
	@Override
	public BunkerRateEmployeeBean getUserMail(String userId) {
		return objGeneralInvoiceDao.getUserMail(userId);
	}

	@Override
	public String getPayerMail(String payerId) {
		return objGeneralInvoiceDao.getPayerMail(payerId);
	}

	@Override
	public String generatePDF(PrintGeneralInvoiceBean objGeneralInvoiceBean,String path) {
		Properties pr = System.getProperties();
//		ServletContext context = request.getServletContext();
		String sFinalOutputPath = "";
		List contr_slotmsg_list = new ArrayList();
		BillOfLaddingBean billofLading = new BillOfLaddingBean();
		BillOfLaddingResultBean objPortMasterbean = new BillOfLaddingResultBean();


		
		if(objGeneralInvoiceBean.getInvoiceNo().contains("SIGI")){
			
			if(objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("Y")){	
				contr_slotmsg_list=objGeneralInvoiceBean.getSlotMsgContainerList();
				try {
					billofLading = objGeneralInvoiceDao.printBLGI(objGeneralInvoiceBean.getInvoiceNo(), "BL");
					
				} catch (CustomException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}else if(objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("N")){	
				contr_slotmsg_list=objGeneralInvoiceBean.getStackUsageContList();
			}
		}
		else {
			if(objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("Y")){	
				contr_slotmsg_list=objGeneralInvoiceBean.getSlotMsgContainerList();
			}else if(objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("N")){	
				contr_slotmsg_list=objGeneralInvoiceBean.getStackUsageContList();
			}
			
		}
	//	contr_slotmsg_list = objGeneralInvoiceDao.getSlotDetail(objGeneralInvoiceBean.getVoyage(), objGeneralInvoiceBean.getMloCode(),
		//		objGeneralInvoiceBean.getPol(), objGeneralInvoiceBean.getPod(), objGeneralInvoiceBean.getInvoiceNo());

		path = path + objGeneralInvoiceBean.getMloCode().trim() + "/";
		//path = "/home/paragon-anandan/Downloads/Anandh/2017/Ginvoice/";
		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		Document document = new Document(PageSize.A4, 2, 2, 2, 2);
		com.lowagie.text.Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
		try {
			// step 2:
			// we create a writer that listens to the document
			// and directs a PDF-stream to a file
			PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(path + objGeneralInvoiceBean.getInvoiceNo() + ".pdf"));
			// step 3: we open the document
			System.out.println("Gi serv path2=" + path + objGeneralInvoiceBean.getInvoiceNo() + ".pdf");
			sFinalOutputPath = path + objGeneralInvoiceBean.getInvoiceNo() + ".pdf";
			document.open();
			
			String payerForIndiaBankDetails = checkPayerForIndiaBankDetails(objGeneralInvoiceBean.getInvoiceNo());
		
			String path2 = ConfigurationProps.invoiceFilesPath;

			String imgPath = "https://80.227.247.14:8041/MARSALINER";
			InvoiceIssuerProfile issuerProfile = getGeneralInvoiceIssuerProfile(objGeneralInvoiceBean.getInvoiceNo(), false);
			boolean express = ExpressLetterhead.isExpress(issuerProfile);
			if (express) {
				addExpressLetterhead(document);
			} else if ("C0001".equals(objGeneralInvoiceBean.getCompanyCode())) {
				String logoImage= imgPath+"/MARSALINER/img/marsalogo.png";
				//String logoImage ="E:/GLOBAL_FEEDER/MARSALINER/webapp/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("C0028".equals(objGeneralInvoiceBean.getCompanyCode())) {
				String logoImage= imgPath+"/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("C0007".equals(objGeneralInvoiceBean.getCompanyCode())) {
				String logoImage= imgPath+"/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("DUBAI".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage= imgPath+"/MARSALINER/img/marsalogo.png";
				//String logoImage ="E:/GLOBAL_FEEDER/MARSALINER/webapp/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "gfs_logo_new.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("MUMBAI".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage= imgPath+"/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("SINGAPORE".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage= imgPath+"/MARSALINER/img/marsalogo.png";
				//String logoImage= imgPath+"/MARSALINER/img/gfs_logo_sin_replace.jpg";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "gfs_logo_sin_replace.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
																	// 60);
				document.add(jpg);

			} else if ("AMERICA".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage= imgPath+"/MARSALINER/img/America_logo.jpg";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "America_logo.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			}

			Font font1 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 6);
			PdfPTable table = new PdfPTable(1);
			table.getDefaultCell().setBorder(0);
			table.setWidthPercentage(90f);
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			try {
				objGeneralInvoiceBean.setCcgServiceCheck(objGeneralInvoiceDao.checkCCGService(objGeneralInvoiceBean.getInvoiceNo()));
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if (express) {
				if ("Y".equals(objGeneralInvoiceBean.getCheckVATDate())) {
					table.addCell(new Paragraph("VAT Reg. No. : TRN" + issuerProfile.getTaxRegistrationNo()));
				}
			} else if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else if (objGeneralInvoiceBean.isCcgServiceCheck()) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else if ("C0001".equals(objGeneralInvoiceBean.getCompanyCode()) && objGeneralInvoiceBean.getCheckVATDate().equals("Y")) {
				table.addCell(new Paragraph("VAT Reg. No. : TRN100441908900003"));
			} else if ("C0029".equals(objGeneralInvoiceBean.getCompanyCode()) && objGeneralInvoiceBean.getCheckVATDate().equals("Y")) {
				table.addCell(new Paragraph("SST Reg. No. : B10-2403-32000600"));
			}else {
				table.addCell("\n");
			}

			if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else if ("C0001".equals(objGeneralInvoiceBean.getCompanyCode()) && objGeneralInvoiceBean.getCheckVATDate().equals("Y")) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else {
				table.addCell(new Paragraph("INVOICE \n", font8));
			}

			table.addCell("");

			float[] widths = {0.45f, 0.05f, 0.45f };
			PdfPTable nested1 = new PdfPTable(widths);
			nested1.getDefaultCell().setBorder(0);
			PdfPTable nested11 = new PdfPTable(1);
			// PdfPCell cell = new PdfPCell();
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);
			Font tableFontredbold = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.red);

			PdfPTable nestedadd = new PdfPTable(1);
			nestedadd.getDefaultCell().setBorder(0);

			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getMloName()), tableFont));
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerAddress()), tableFont));
			
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerAddress1()), tableFont));

			nestedadd.addCell(new Paragraph("Tel No :" + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerPhoneNo()), tableFont));
			nestedadd.addCell(new Paragraph("E-mail :" + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerEmail()), tableFont));
			nestedadd.addCell(new Paragraph("VAT Reg. No.:" + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getVatno()), tableFont));
			//
			// Paragraph p = new Paragraph(st.toString(), tableFont);
			// p.setExtraParagraphSpace(0.05f);
			// PdfPCell cell = new PdfPCell(p);

			nested11.addCell(nestedadd);
			nested1.addCell(nested11);
			nested1.addCell("");

			PdfPTable nested2 = new PdfPTable(1);
			PdfPTable nested22 = new PdfPTable(2);
			nested22.getDefaultCell().setBorder(0);
			if(!objGeneralInvoiceBean.getInvoicesub().equals("GSU")){
			nested22.addCell(new Paragraph("Customer", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerName()), tableFont));
			nested22.addCell(new Paragraph("Inv. No", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceNo()), tableFont));
			nested22.addCell(new Paragraph("Inv. Date", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceDate()), tableFont));

			if(objGeneralInvoiceBean.getVesselName() != null && !objGeneralInvoiceBean.getVesselName().isEmpty()){
				nested22.addCell(new Paragraph("Vessel", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getVesselName()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()){
				nested22.addCell(new Paragraph("Voyage", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getVoyage()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getExvoyage() != null && !objGeneralInvoiceBean.getExvoyage().isEmpty()){
				nested22.addCell(new Paragraph("Ex Voyage", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getExvoyage()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()){
				nested22.addCell(new Paragraph("Pol", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getPol()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()){
				nested22.addCell(new Paragraph("Pod", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getPod()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()){
				nested22.addCell(new Paragraph("Sailing Date", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getSailingDate()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()){
				nested22.addCell(new Paragraph("BL No", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getBl()), tableFont));
			}
			if(objGeneralInvoiceBean.getWo_no()  != null && !objGeneralInvoiceBean.getWo_no().isEmpty()){
				nested22.addCell(new Paragraph("WO No", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getWo_no()), tableFont));
			}


			nested22.addCell(new Paragraph(" "));
			nested22.addCell(new Paragraph(" "));

			nested22.addCell(new Paragraph(" "));
			
			}else if(objGeneralInvoiceBean.getInvoicesub().equals("GSU")){
				nested22.addCell(new Paragraph("Customer", tableFont));
				nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerName()), tableFont));
				nested22.addCell(new Paragraph("Inv. No", tableFont));
				nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceNo()), tableFont));
				nested22.addCell(new Paragraph("Inv. Date", tableFont));
				nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceDate()), tableFont));
				 
					nested22.addCell(new Paragraph("BL No", tableFont));
					nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getBl()), tableFont));
			 
				 
				 
					nested22.addCell(new Paragraph("Ex Voyage", tableFont));
					nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getExvoyage()), tableFont));
				 
				 
				
				
					nested22.addCell(new Paragraph("Loading Vessel", tableFont));
					nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getVesselName()), tableFont));				
				
				 
					nested22.addCell(new Paragraph("Loading Voyage", tableFont));
					nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getVoyage()), tableFont));
				  
				
				 
					nested22.addCell(new Paragraph("Sailing Date", tableFont));
					nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getSailingDate()), tableFont));
				  
				nested22.addCell(new Paragraph(" "));
				nested22.addCell(new Paragraph(" "));

				nested22.addCell(new Paragraph(" "));
				
				}

			nested2.addCell(nested22);
			nested1.addCell(nested2);
			table.addCell(nested1);
			table.addCell("");
			float[] width2 = { 0.7f, 0.15f, 0.15f };
			float[] width1 = { 0.5f, 0.1f, 0.1f,0.1f,0.1f,0.1f };
			PdfPTable nested3 = new PdfPTable(width2);
			if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){
				nested3 = new PdfPTable(width1);
			}
			nested3.addCell(new Paragraph("Description	of Charges", tableFont));
			if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){
				nested3.addCell(new Paragraph("VAT ( % )", tableFont));
				nested3.addCell(new Paragraph("VAT BC Amount-"+objGeneralInvoiceBean.getCompanyCurrency(), tableFont));
				nested3.addCell(new Paragraph("VAT TC Amount-" +objGeneralInvoiceBean.getCurrencyName(), tableFont));
			}
			nested3.addCell(new Paragraph("BC Amount-"+objGeneralInvoiceBean.getCompanyCurrency(), tableFont));
			nested3.addCell(new Paragraph("TC Amount-" +objGeneralInvoiceBean.getCurrencyName(), tableFont));
			PdfPCell cell2;

			List<GeneralInvoiceDetailBean> alDetailList = objGeneralInvoiceBean.getGiDtl();
			Iterator<GeneralInvoiceDetailBean> it = alDetailList.iterator();
			StringBuffer std = new StringBuffer();
			while (it.hasNext()) {
				GeneralInvoiceDetailBean invoice0 = it.next();
				String acchead = invoice0.getAccountHeadName();

				int slno = invoice0.getSlNo();

				if (slno == 1) {
					std.append("Subject:" + objGeneralInvoiceBean.getSubject() + " ");
					std.append("\n");

				} // serial num not empty
				if (slno == 1) {
					std.append("\n");
				}

				std.append("\n" + invoice0.getAccountHeadName() + " ");
				// acchead not empty

				std.append("\n " + invoice0.getNarration() + "\n");
				
				if(objGeneralInvoiceBean.getVesselName().isEmpty()){
					std.append("Vessel:" + invoice0.getVesselName() + "\t");
				}
				
				if(objGeneralInvoiceBean.getVoyage().isEmpty()){
					std.append("Voyage:" + invoice0.getVoyageCode() + "\n");
				}

			} // while close
			cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));

			cell2.setFixedHeight(270f);

			nested3.addCell(cell2);
			StringBuffer std1 = new StringBuffer();
			if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){
				it = alDetailList.iterator();		
					 
					while (it.hasNext()) {
						GeneralInvoiceDetailBean invoice1 = it.next();

						String acchead = invoice1.getAccountHeadName();
						int slno = invoice1.getSlNo();

						if (slno == 1) {
							std1.append("\n");

						} // serial num not empty

						// acchead not empty
						std1.append("\n\n ");
						if(objGeneralInvoiceBean.getVesselName().isEmpty() && objGeneralInvoiceBean.getVoyage().isEmpty()){
							std1.append("\n ");
						}

						 
						std1.append(invoice1.getVattype());
						std1.append("\n ");

					}
				System.out.println(std1.toString());
				cell2 = new PdfPCell(new Paragraph(std1.toString(), tablenormal));

				cell2.setFixedHeight(270f);

				nested3.addCell(cell2);
			}
		
			StringBuffer stamt = new StringBuffer();
			Iterator<GeneralInvoiceDetailBean> its = alDetailList.iterator();
			while (its.hasNext()) {
				GeneralInvoiceDetailBean invoice1 = its.next();

				String acchead = invoice1.getAccountHeadName();
				int slno = invoice1.getSlNo();

				if (slno == 1) {
					stamt.append("\n");

				} // serial num not empty

				// acchead not empty
				stamt.append("\n\n ");
				if(objGeneralInvoiceBean.getVesselName().isEmpty() && objGeneralInvoiceBean.getVoyage().isEmpty()){
					stamt.append("\n ");
				}

				 
				stamt.append(invoice1.getBcAmount());
				stamt.append("\n ");

			} // while close
		StringBuffer stamt2 = new StringBuffer();
		StringBuffer stamt3 = new StringBuffer();

		if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){

			  its = alDetailList.iterator();
			while (its.hasNext()) {
				GeneralInvoiceDetailBean invoice1 = its.next();

				String acchead = invoice1.getAccountHeadName();
				int slno = invoice1.getSlNo();

				if (slno == 1) {
					stamt2.append("\n");

				} // serial num not empty

				// acchead not empty
				stamt2.append("\n\n ");
				if(objGeneralInvoiceBean.getVesselName().isEmpty() && objGeneralInvoiceBean.getVoyage().isEmpty()){
					stamt2.append("\n ");
				}
				
				stamt2.append(invoice1.getVatbcamount());
				stamt2.append("\n ");

			 
			}
			 
			  its = alDetailList.iterator();
			  while (its.hasNext()) {
			GeneralInvoiceDetailBean invoice1 = its.next();

			String acchead = invoice1.getAccountHeadName();
			int slno = invoice1.getSlNo();

			if (slno == 1) {
				stamt3.append("\n");

			} // serial num not empty

			// acchead not empty
			stamt3.append("\n\n ");
			if(objGeneralInvoiceBean.getVesselName().isEmpty() && objGeneralInvoiceBean.getVoyage().isEmpty()){
				stamt3.append("\n ");
			}
			
			stamt3.append(invoice1.getVattcamount());
			stamt3.append("\n ");

			  }
		
		
		}
	
		
			StringBuffer stamtl = new StringBuffer();
			Iterator<GeneralInvoiceDetailBean> it2 = alDetailList.iterator();
			while (it2.hasNext()) {
				GeneralInvoiceDetailBean invoice2 = it2.next();

				String acchead = invoice2.getAccountHeadName();
				int slno = invoice2.getSlNo();
				// String pol = invoice2.getPol();
				if (slno == 1) {
					stamtl.append("\n");

				}

				stamtl.append("\n\n");

				if(objGeneralInvoiceBean.getVesselName().isEmpty() && objGeneralInvoiceBean.getVoyage().isEmpty()){
					stamtl.append("\n ");
				}
				 
				stamtl.append(invoice2.getTcAmount());
				stamtl.append("\n");

			} 
			// while close
			int ks = Element.ALIGN_RIGHT;
			
			
			if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){
				cell2 = new PdfPCell(new Paragraph(stamt2.toString(), tablenormal));
				cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(stamt3.toString(), tablenormal));
				cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
			}
			
			DecimalFormat df = new DecimalFormat("#.##");
			df.setRoundingMode(RoundingMode.CEILING);
			
			
			cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			nested3.addCell(new Paragraph(
					"Exchange Rate         : " + objGeneralInvoiceBean.getExchangeRate() + "                     Total",
					tableFont));
			if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){
				cell2 = new PdfPCell(new Paragraph("", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotvatbcamount()), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotvattcamount()), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
			}
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nested3.addCell(cell2);
			
			
			if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){
			
			nested3.addCell(new Paragraph(
					"Total VAT          ",
					tableFont));
			
				cell2 = new PdfPCell(new Paragraph("", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(""), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(""), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
			
			
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotvatbcamount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotvattcamount()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nested3.addCell(cell2);
			

			
			nested3.addCell(new Paragraph(
					"Total Amount          ",
					tableFont));
			
				cell2 = new PdfPCell(new Paragraph("", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(""), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(""), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
			
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotalBCamount()+objGeneralInvoiceBean.getTotvatbcamount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotalTCamount()+objGeneralInvoiceBean.getTotvattcamount()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nested3.addCell(cell2);
			
			}
			if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode())) {

				nested3.addCell(new Paragraph("Zero Rated GST@zero       : " + " " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

				nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				nested3.addCell(new Paragraph("Zero Rated GST@ 6%        : " + " " + "           ", tableFont));
				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

				nested3.addCell(new Paragraph("Total After GST       : " + "           ", tableFont));

				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

			}
			table.addCell(nested3);
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(
					objGeneralInvoiceBean.getTotalBCAmountInWords() + " \n" + objGeneralInvoiceBean.getTotalTCAmountInWords() + " \n", tablenormal));

			table.addCell("\n");
			table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
		//	table.addCell("\n");
			Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

			// Paragraph pk=new Paragraph("Bank Details", fontk);
			
			
			
			
			
	
			
			table.addCell(new Paragraph("Bank Details :", fontk));
			//table.addCell("\n");
			//float[] width3 = { 0.7f, 0.15f, 0.15f  };
		//	int haligment32 = Element.ALIGN_CENTER;
			
			
			
			//nested4.setHorizontalAlignment(haligment32);

			PdfPCell cell11;
			PdfPCell cell12;
			PdfPCell cell13;
			PdfPCell cell14;
			PdfPCell cell15;

			PdfPCell cell16;

			PdfPCell cell17;
			PdfPCell cell18;

			PdfPCell cell19;

			PdfPCell cell10;


			 float[] width4 = { 0.5f, 0.5f  };


			
			
			PdfPTable nested41 = new PdfPTable(1);
			// PdfPTable nested412 = new PdfPTable(2);
			PdfPTable nested42 = new PdfPTable(1);
			nested42.getDefaultCell().setBorder(0);
			StringBuffer st1 = new StringBuffer();
			StringBuffer st3 = new StringBuffer();
			StringBuffer st5 = new StringBuffer();

			
	
			if (express) {
				// Express bills into its own account, whatever the payer or location.
				table.addCell(expressBankTable(issuerProfile, tableFont, tablenormal));
			} else if ("C0004".equalsIgnoreCase(payerForIndiaBankDetails)){
				//MALAYSIA
				if((objGeneralInvoiceBean.getServiceName().equalsIgnoreCase("WEX"))){
					st1.append("");
					st1.append("");
					st1.append("");
					st1.append("");
				}
				else{
				/*	st1.append("");
					st1.append("");
					st1.append("");
					st1.append("");
					st1.append(" \n");
					st1.append(" For MYR Remittance\n");
					st1.append("");
					st1.append("");
					st1.append("");
					*/
					float[] widthdubai = {0.30f, 0.35f, 0.35f };
					PdfPTable nested4 = new PdfPTable(widthdubai);
					nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
					nested4.addCell(new Paragraph("", tableFont));
			        nested4.addCell(new Paragraph("", tableFont));
					
					cell11 = new PdfPCell(new Paragraph("Bank Name\n\n " , tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
							
					cell11 = new PdfPCell(new Paragraph("" , tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
									
					cell11 = new PdfPCell(new Paragraph("", tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("Bank Address\n\n " , tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("", tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("" , tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
										
				    cell13 = new PdfPCell(new Paragraph("Swift Code\n\n " , tablenormal));
				    cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
					
					cell13 = new PdfPCell(new Paragraph("", tablenormal));
					cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
					
					cell13 = new PdfPCell(new Paragraph("" , tablenormal));
					cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
													
					cell14 = new PdfPCell(new Paragraph("For MYR Remittance:\n\n " , tableFont));
					cell14.setFixedHeight(10f);
			        nested4.addCell(cell14);
			        cell14.setHorizontalAlignment(ks);

			        cell14 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
			        cell14.setFixedHeight(10f);
					nested4.addCell(cell14);
					cell14.setHorizontalAlignment(ks);
					
					cell14 = new PdfPCell(new Paragraph("  \n\n " , tablenormal));
					cell14.setFixedHeight(10f);
					nested4.addCell(cell14);
					cell14.setHorizontalAlignment(ks);

				    cell15 = new PdfPCell(new Paragraph("MYR Account Number\n\n ",  tablenormal));
				    cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);

					cell15 = new PdfPCell(new Paragraph("" , tablenormal));
					cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);
					
					cell15 = new PdfPCell(new Paragraph("" , tablenormal));
					cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);
					
					cell16 = new PdfPCell(new Paragraph("Beneficiary Address \n\n " , tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks);
																									
					cell16= new PdfPCell(new Paragraph("" , tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks);

					cell16 = new PdfPCell(new Paragraph("",  tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks); 

					cell17 = new PdfPCell(new Paragraph("" , tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
					cell17.setHorizontalAlignment(ks);
																									
					cell17= new PdfPCell(new Paragraph("" , tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
				    cell17.setHorizontalAlignment(ks);

				    cell17 = new PdfPCell(new Paragraph("",  tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
					cell17.setHorizontalAlignment(ks);
								 					
					cell18= new PdfPCell(new Paragraph("For USD Remittance\n\n " , tablenormal));
					cell18.setFixedHeight(10f);
				    nested4.addCell(cell18);
				    cell18.setHorizontalAlignment(ks);
																				
				    cell18 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
				    cell18.setFixedHeight(10f);
					nested4.addCell(cell18);
					cell18.setHorizontalAlignment(ks);
				    
					cell18 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
					cell18.setFixedHeight(10f);
					nested4.addCell(cell18);
					cell18.setHorizontalAlignment(ks);

					cell19 = new PdfPCell(new Paragraph("USD Account Number\n\n ", tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);
					
					cell19 = new PdfPCell(new Paragraph("" , tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);

					cell19 = new PdfPCell(new Paragraph("" , tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);
					table.addCell(nested4);	
				}
			}
				

				
				
				
			
				
			else if ("C0015".equalsIgnoreCase(payerForIndiaBankDetails)){
				//SERVICE HUB
//				if("HYUNDAI MERCHANT MARINE CO., LTD".equalsIgnoreCase(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getMloName())) && objGeneralInvoiceBean.getInvoiceNo().startsWith("DGI")){
//					
//					st1.append("");
//					st1.append("DUBAI, UAE \n");
//					st1.append("A/C NO : USD 1-831075-3 \n");
//					st1.append("");
//					st1.append("");
//					st1.append("");
//					st1.append("");
//					st1.append("BENEFICIARY : Marsa Liner Shipping LLC \n");
//					
//				}else 
					
					if (("C0001".equalsIgnoreCase(objGeneralInvoiceBean.getCompanyCode()))
						|| ("C0002".equalsIgnoreCase(objGeneralInvoiceBean.getCompanyCode()))) {
						float[] widthdubai = {0.30f, 0.35f,0.35f};					
						PdfPTable nested4 = new PdfPTable(widthdubai);
						nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
						nested4.addCell(new Paragraph("Marsa Liner Shipping LLC", tableFont));
				        nested4.addCell(new Paragraph("", tableFont));
						
						cell11 = new PdfPCell(new Paragraph("Bank Name\n\n " , tablenormal));
						cell11.setFixedHeight(10f);
						nested4.addCell(cell11);
						cell11.setHorizontalAlignment(ks);
								
						cell11 = new PdfPCell(new Paragraph("" , tablenormal));
						cell11.setFixedHeight(10f);
						nested4.addCell(cell11);
						cell11.setHorizontalAlignment(ks);
										
						cell11 = new PdfPCell(new Paragraph(""+ "\n\n ", tablenormal));
								
					    cell11.setFixedHeight(10f);
						nested4.addCell(cell11);
						cell11.setHorizontalAlignment(ks);
											
					    cell12 = new PdfPCell(new Paragraph("Swift Code\n\n " , tablenormal));
						cell12.setFixedHeight(10f);
						nested4.addCell(cell12);
						cell12.setHorizontalAlignment(ks);
						
						cell12 = new PdfPCell(new Paragraph("", tablenormal));
						cell12.setFixedHeight(10f);
						nested4.addCell(cell12);
						cell12.setHorizontalAlignment(ks);
						
						cell12 = new PdfPCell(new Paragraph(""+ "\n\n " , tablenormal));
								
						cell12.setFixedHeight(10f);
						nested4.addCell(cell12);
						cell12.setHorizontalAlignment(ks);
														

														
														
						cell13 = new PdfPCell(new Paragraph("For USD Remittance:\n\n " , tableFont));
						cell13.setFixedHeight(10f);
				        nested4.addCell(cell13);
					    cell13.setHorizontalAlignment(ks);
															
									

						cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
						cell13.setFixedHeight(10f);
						nested4.addCell(cell13);
						cell13.setHorizontalAlignment(ks);
						
						cell13 = new PdfPCell(new Paragraph("  \n\n " , tablenormal));
						cell13.setFixedHeight(10f);
						nested4.addCell(cell13);
						cell13.setHorizontalAlignment(ks);
						
						
																	
														

					    cell14 = new PdfPCell(new Paragraph("USD Account Number\n\n ",  tablenormal));
						cell14.setFixedHeight(10f);
						nested4.addCell(cell14);
						cell14.setHorizontalAlignment(ks);
																		
												

					    cell14 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
						cell14.setFixedHeight(10f);
						nested4.addCell(cell14);
						cell14.setHorizontalAlignment(ks);
						
						cell14 = new PdfPCell(new Paragraph("" , tablenormal));
						cell14.setFixedHeight(10f);
					    nested4.addCell(cell14);
						cell14.setHorizontalAlignment(ks);
																				
														
						cell15= new PdfPCell(new Paragraph("IBAN Number (USD A/c)\n\n " , tablenormal));
					    cell15.setFixedHeight(10f);
					    nested4.addCell(cell15);
						cell15.setHorizontalAlignment(ks);
																					
															

						cell15 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
						cell15.setFixedHeight(10f);
						nested4.addCell(cell15);
						cell15.setHorizontalAlignment(ks);
						
						cell15 = new PdfPCell(new Paragraph(""+ " \n\n " , tablenormal));
								
				        cell15.setFixedHeight(10f);
						nested4.addCell(cell15);
					    cell15.setHorizontalAlignment(ks);
																							
																							
																							
					    cell16= new PdfPCell(new Paragraph("" , tablenormal));
					    cell16.setFixedHeight(10f);
						nested4.addCell(cell16);
					    cell16.setHorizontalAlignment(ks);
																								
																		

						cell16 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
						cell16.setFixedHeight(10f);
						nested4.addCell(cell16);
						cell16.setHorizontalAlignment(ks);
						
						cell16 = new PdfPCell(new Paragraph(""+ " \n\n " , tablenormal));
								
						cell16.setFixedHeight(10f);
						nested4.addCell(cell16);
						cell16.setHorizontalAlignment(ks);
																										
						cell17= new PdfPCell(new Paragraph("" , tablenormal));
						cell17.setFixedHeight(10f);
						nested4.addCell(cell17);
					    cell17.setHorizontalAlignment(ks);
																											
																					

					    cell17 = new PdfPCell(new Paragraph("\n\n",  tablenormal));
						cell17.setFixedHeight(10f);
						nested4.addCell(cell17);
						cell17.setHorizontalAlignment(ks);
						
						cell17 = new PdfPCell(new Paragraph("" , tablenormal));
						cell17.setFixedHeight(10f);
						nested4.addCell(cell17);
						cell17.setHorizontalAlignment(ks);
																													
																	
														
						cell18= new PdfPCell(new Paragraph("For AED Remittance:\n\n ", tableFont));
						cell18.setFixedHeight(10f);
						nested4.addCell(cell18);
						cell18.setHorizontalAlignment(ks);
																														
																								

						cell18= new PdfPCell(new Paragraph("  \n\n " , tablenormal));
						cell18.setFixedHeight(10f);
						nested4.addCell(cell18);
						cell18.setHorizontalAlignment(ks);
						
						cell18 = new PdfPCell(new Paragraph("  \n\n " , tablenormal));
						cell18.setFixedHeight(10f);
					    nested4.addCell(cell18);
						cell18.setHorizontalAlignment(ks);
																																
						cell19= new PdfPCell(new Paragraph("AED Account Number\n\n " , tablenormal));
						cell19.setFixedHeight(10f);
						nested4.addCell(cell19);
						cell19.setHorizontalAlignment(ks);
																																	
																											

					   cell19= new PdfPCell(new Paragraph("", tablenormal));
					   cell19.setFixedHeight(10f);
					   nested4.addCell(cell19);
					   cell19.setHorizontalAlignment(ks);
					   
					   cell19 = new PdfPCell(new Paragraph("" , tablenormal));
					   cell19.setFixedHeight(10f);
					   nested4.addCell(cell19);
					   cell19.setHorizontalAlignment(ks);
																																			
														
														
														
						cell10= new PdfPCell(new Paragraph("IBAN Number (AED A/c)\n\n ", tablenormal));
					    cell10.setFixedHeight(10f);
						nested4.addCell(cell10);
						cell10.setHorizontalAlignment(ks);
																																				
																														

				       cell10= new PdfPCell(new Paragraph("" , tablenormal));
				       cell10.setFixedHeight(10f);
					   nested4.addCell(cell10);
					   cell10.setHorizontalAlignment(ks);
					   
					   cell10 = new PdfPCell(new Paragraph("" , tablenormal));
					   cell10.setFixedHeight(10f);
					   nested4.addCell(cell10);
					   cell10.setHorizontalAlignment(ks);
																																						
														
					   table.addCell(nested4);	

				}
				
				
			}else if("C0001".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter())){
																																																								
				//DUBAI	
				float[] widthdubai = {0.30f, 0.35f,0.35f};
				PdfPTable nested4 = new PdfPTable(widthdubai);
				nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
				nested4.addCell(new Paragraph("Marsa Liner Shipping LLC", tableFont));
		        nested4.addCell(new Paragraph("", tableFont));
				
				cell11 = new PdfPCell(new Paragraph("Bank Name\n\n " , tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
						
				cell11 = new PdfPCell(new Paragraph("" , tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
								
				cell11 = new PdfPCell(new Paragraph(""+ "\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
									
			    cell12 = new PdfPCell(new Paragraph("Swift Code\n\n " , tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell12 = new PdfPCell(new Paragraph("" , tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
												

												
												
				cell13 = new PdfPCell(new Paragraph("For USD Remittance:\n\n " , tableFont));
				cell13.setFixedHeight(10f);
		        nested4.addCell(cell13);
			    cell13.setHorizontalAlignment(ks);
													
							

				cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);
				
				cell13 = new PdfPCell(new Paragraph(" \n\n " , tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);
															
												

			    cell14 = new PdfPCell(new Paragraph("USD Account Number\n\n ",  tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);
																
										

			    cell14 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);
				
				cell14 = new PdfPCell(new Paragraph(""+ " \n\n " , tablenormal));
						
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);
																		
												
				cell15= new PdfPCell(new Paragraph("IBAN Number (USD A/c)\n\n " , tablenormal));
			    cell15.setFixedHeight(10f);
			    nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);
																			
													

				cell15 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);
				
				cell15 = new PdfPCell(new Paragraph("" , tablenormal));
		        cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
			    cell15.setHorizontalAlignment(ks);
																					
																					
																					
			    cell16= new PdfPCell(new Paragraph("" , tablenormal));
			    cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
			    cell16.setHorizontalAlignment(ks);
																						
																

				cell16 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);
				
				cell16 = new PdfPCell(new Paragraph(""+ " \n\n " , tablenormal));
						
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);
																								
				cell17= new PdfPCell(new Paragraph("" , tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
			    cell17.setHorizontalAlignment(ks);
																									
																			

			    cell17 = new PdfPCell(new Paragraph("\n\n",  tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);
				
				cell17 = new PdfPCell(new Paragraph("" , tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);
																											
															
												
				cell18= new PdfPCell(new Paragraph("For AED Remittance:\n\n ", tableFont));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);
																												
																						

				cell18= new PdfPCell(new Paragraph("  \n\n " , tablenormal));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);
				
				cell18 = new PdfPCell(new Paragraph("  \n\n " , tablenormal));
				cell18.setFixedHeight(10f);
			    nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);
																														
				cell19= new PdfPCell(new Paragraph("AED Account Number\n\n " , tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);
																															
																									

			   cell19= new PdfPCell(new Paragraph("", tablenormal));
			   cell19.setFixedHeight(10f);
			   nested4.addCell(cell19);
			   cell19.setHorizontalAlignment(ks);
			   
			   cell19 = new PdfPCell(new Paragraph("" , tablenormal));
			   cell19.setFixedHeight(10f);
			   nested4.addCell(cell19);
			   cell19.setHorizontalAlignment(ks);
																																	
												
												
												
				cell10= new PdfPCell(new Paragraph("IBAN Number (AED A/c)\n\n ", tablenormal));
			    cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);
																																		
																												

		       cell10= new PdfPCell(new Paragraph("" , tablenormal));
		       cell10.setFixedHeight(10f);
			   nested4.addCell(cell10);
			   cell10.setHorizontalAlignment(ks);
			   
			   cell10 = new PdfPCell(new Paragraph("" , tablenormal));
			   cell10.setFixedHeight(10f);
			   nested4.addCell(cell10);
			   cell10.setHorizontalAlignment(ks);
																																				
												
			   table.addCell(nested4);																				
									

			}else if("C0002".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter())){
				//INDIA
				st1.append(""); 
				st1.append(""); 
				st1.append(""); 
				st1.append(""); 
				st1.append(""); 
				st1.append(""); 
				st1.append(""); 
			}
			else if("C0003".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter())){
                 //SINGAPORE
				
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append(" \n");
				st1.append(" For USD Remittance\n");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append(" \n");
				st1.append(" For SGD Remittance\n");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
				
		/*
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append(" \n");
				st1.append(" For USD Remittance\n");
				st1.append("");
				st1.append(" For SGD Remittance\n");
				st1.append("");
				st1.append("");

				st1.append("");
				
				st1.append("");
				*/
				
				
			}
			
			else if("C0004".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter())){
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
			}
			else if("C0007".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter())){
				//SRI LANKA
				
				float[] widt1h5 = {  0.5f };
				PdfPTable nested43 = new PdfPTable(widt1h5);
				PdfPCell cell1134;
				cell1134 = new PdfPCell(new Paragraph("" , tableFontredbold));
				cell1134.setFixedHeight(20f);
				nested43.addCell(cell1134);
				cell1134.setHorizontalAlignment(ks);
				table.addCell(nested43);
				
				float[] width5 = {  0.1f };
				PdfPTable nested44 = new PdfPTable(width5);
				
				cell11 = new PdfPCell(new Paragraph("" , tablenormal));
				cell11.setFixedHeight(10f);
				nested44.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
						
				 cell12 = new PdfPCell(new Paragraph("" , tablenormal));
				cell12.setFixedHeight(10f);
				nested44.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell13 = new PdfPCell(new Paragraph("" , tablenormal));
				cell13.setFixedHeight(10f);
				nested44.addCell(cell13);
			    cell13.setHorizontalAlignment(ks);
													
				cell14 = new PdfPCell(new Paragraph("",  tablenormal));
				cell14.setFixedHeight(10f);
				nested44.addCell(cell14);
				cell14.setHorizontalAlignment(ks);
																
				cell15= new PdfPCell(new Paragraph("\n\n " , tablenormal));
			    cell15.setFixedHeight(10f);
			    nested44.addCell(cell15);
				cell15.setHorizontalAlignment(ks);
																						
				cell17= new PdfPCell(new Paragraph("\n\n " , tablenormal));
				cell17.setFixedHeight(10f);
				nested44.addCell(cell17);
			    cell17.setHorizontalAlignment(ks);
			    table.addCell(nested44);

			}
			
			
			else if ("AMERICA".equals(objGeneralInvoiceBean.getLocation())) {
				
				st1.append("  Marsa ");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");

				// nested41.addCell(new Paragraph(st1.toString(), tablenormal));

			} 
							
									
									

			nested41.addCell(new Paragraph(st1.toString(), tablenormal));
			cell2 = new PdfPCell(new Paragraph("     "));
			int valigment = Element.ALIGN_MIDDLE;
			int haligment = Element.ALIGN_CENTER;
			int haligment2 = Element.ALIGN_RIGHT;

			cell2.setVerticalAlignment(valigment);
			cell2.setHorizontalAlignment(haligment2);

//			cell2.setBorder(0);

			nested42.addCell(cell2);
//			nested4.addCell(nested41);
//			nested4.addCell(nested42);
			
			
			


			table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));
			table.addCell("\n");
			// table.addCell("\n");
			// table.addCell("\n");
			// table.addCell("\n");
			PdfPTable nested5 = new PdfPTable(1);
			StringBuffer st2 = new StringBuffer();
			/*
			 * st2.append(generalInvoice.getFooteraddr() + "\n");
			 * st2.append("Tel.:" + generalInvoice.getFooterph_no() + " FAX:" +
			 * generalInvoice.getFooterfax_no() + " e-mail :" +
			 * generalInvoice.getFootermail() + "\n");
			 */
			// st2.append("Website:www.simatech.com\n");
			Anchor anchor = new Anchor("Website:www.marsaocean.com", FontFactory.getFont(FontFactory.HELVETICA, 8, Font.UNDERLINE, new Color(0, 0, 0)));

			anchor.setReference("http://www.marsaocean.com");

			// st2.append(anchor);
			PdfPCell cell3 = new PdfPCell(new Paragraph(st2.toString(), tablenormal));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nested5.addCell(cell3);
			cell3 = new PdfPCell(new Paragraph(anchor));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nested5.addCell(cell3);
			// nested5.addCell(anchor);
			table.addCell(nested5);
			table.setTotalWidth(800);
			// table.writeSelectedRows(0, -1, 0, 600,
			// writer.getDirectContent());
			document.add(table);
			
			//////////Included FOr Singapore Only - Including BL details like Freight Invoice - Iffah////
			
			if (objGeneralInvoiceBean.getInvoiceNo().contains("SIGI") && billofLading.getBillNo() !=null) {

				document = generatebldoc2NewAddition(document, billofLading, objGeneralInvoiceBean, path2, objGeneralInvoiceBean.getPayerPaymentCenter());
                document = generatetermsStringNewAddition(document, tableFont);
                document.newPage();
			}
			else{
//                document.newPage();

				System.out.println("GI Mail- SIGI-Non BL Related");
			}
			
		} catch (DocumentException de) {
			System.err.println(de.getMessage());
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		try{
			
			if(contr_slotmsg_list !=null){
				if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0)
				 {
//				document.newPage();
				document = generatedcontainerdoc2(document,
				contr_slotmsg_list); 
				} 
			}
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
	

		/* try { String BLgenerated = generalInvoice.getBlgenerated(); String
		 * compcode = generalInvoice.getCompanyCode(); if
		 * ("Y".equals(BLgenerated)) { if ("C0006".equals(compcode)) {
		 * 
		 * if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0)
		 * { document.newPage(); document = generatedcontainerdoc2(document,
		 * contr_slotmsg_list); } } }
		 * 
		 * } catch (DocumentException de) { System.err.println(de.getMessage());
		 * }
		 */
		// step 5: we close the document
		document.close();

		return sFinalOutputPath;
	}
	
	private Document generatetermsStringNewAddition(Document document, Font tableFont) {

		StringBuffer simpleHtmlCode = new StringBuffer("<html>");
		try {
			document.newPage();

			simpleHtmlCode.append("<body marginheight='0' marginwidth='0' topmargin='0' leftmargin='0'>");
			simpleHtmlCode
					.append("<font style='font-family:arial;font-size: 5px;font-weight: regular;font-style: normal;text-align: justify;line-height: 5;	letter-spacing:normal;'><table border='0' width='100%' cellpadding='0' cellspacing='0'  align=center height='100%'><tr><TD align='left'><TABLE cellpadding='4' cellspacing='0' ><tr><td class='blterms' ><b>CONDITIONS OF CARRIAGE</b> <br><br>"
							+ " 1.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	DEFINITIONS: Carrier means the party on whose behalf the Bill of Lading has been signed.<br>"
							+ "“Goods means the cargo accepted form the Shipper and includes any Container not supplied by or on behalf of the Carrier.<br><br>"
							+ "“Merchant” includes the Shipper, Holder, Consignee, the receiver of the Goods, any person owning or entitled to the possession of the Goods or this Bill of Lading and anyone acting on behalf on any such persons.<br>"
							+ "“Holder means any person for the time being in possession of this Bill of Lading to whom the property in the Goods has passed on by reason of the consignment of the Goods or the endorsement of this Bill or otherwise.<br>"
							+ "References to the internal law of a State shall be deemed to exclude all principles of private international law applied by such state.<br><br>"
							+ "2&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; CARRIER’S TARIFF The terms of the Carrier’s applicable Tariff are incorporated herein. Copies of the relevant provisions of the applicable Tariff are obtainable from the Carrier upon request in the case of inconsistency between the Bill of Lading and the applicable Tariff the Bill of Lading shall prevail.<br><br>"
							+ "3.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	WARRANTY, the Merchant warrants that in agreeing to the terms hereof he is or has the authority of the person owing or entitled to the possession of the goods and the Bill of Lading.<br>"
							+ "4.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	SUB-CONTRACTING (i) The Carrier shall be entitled to sub-contract on any terms and the whole or part of the person owning or entitled to the possession of the Goods and the Bill of Lading<br>"
							+ "(ii) The Merchant undertakes that no claim or allegation shall be made against any servant, agent or sub-contractor, including, without limiting he generality of the foregoing terminal and depot operators, of the Carrier which imposes or attempts to impose upon any of them or any vessel owned by any of hem any liability whatsoever in connection with the Goods, and, if any such claim or allegation should nevertheless be made, to indemnity the Carrier against all consequences thereof. Without prejudice to the foregoing, every such servant, agent and sub-contractor, including without limiting the generality of the foregoing terminal and depot operators, shall have the benefit of all provisions herein benefiting the Carrier as if such provisions were expressly for their benefit; and in entering into this contract the Carrier as if such provisions were expressly for their benefit; and in entering into this contract the Carrier, to the extent of those provisions, does so not only on its own behalf, but also as agent and trustee for such servants, agents and Sub-contractors, including, without limiting the generality of the foregoing terminal and depot operators.<br>"
							+ "<br>(iii) The expression ‘sub-contractor’ in this clause shall include direct and indirect sub-contractors and their respective servants and agents.<br>"
							+ "5.	&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;CARRIER’S RESPONSIBILITY, (i) The Carrier shall be liable for loss of or damage to the Goods occurring between the time when he receives the Goods for transportation and the time of delivery.<br>"
							+ "(ii) The Carrier shall, however, be relieved of liability for any loss or damages if such   loss or damage   arose or resulted from:<br>"
							+ "(a)&nbsp;	&nbsp;&nbsp;The wrongful act or neglect of the Merchant.<br><br>(b)&nbsp;&nbsp;&nbsp;	Compliance with the instructions of the person entitled to give them:<br>"
							+ "(c)&nbsp;&nbsp;&nbsp;	The lack of or insufficient of or defective conditions of packing in the case of Goods which, by their nature, are liable to wastage or to be damaged when not packed or when not properly packed.<br>"
							+ "(d)&nbsp;&nbsp;&nbsp;	Handling loading, stowage or unloading of the Goods by or on behalf of the Merchant.<br>"
							+ "(e)&nbsp;&nbsp;&nbsp;	Inherent vice of the goods:<br><br>	(f)&nbsp;&nbsp;&nbsp;	Insufficiency or inadequacy of marks or numbers on the Goods, covering or containers;<br>"
							+ "(g)&nbsp;&nbsp;&nbsp;	Strikes or lock-outs or stoppage or restraints of labour from whatever cause whether partial or general’<br>"
							+ "(h)&nbsp;&nbsp;&nbsp;	Any cause or event which the Carrier could not avoid and the consequence whereof he could not prevent by the exercise of reasonable diligence.<br>"
							+ "(iii) Where under sub-clause (ii) the Carrier is not under any liability in respect of some of the factors causing the loss or damage he shall only be liable to the extent that those factors for which he is liable under this Clause have <br>contributed to the loss or damage.<br><br>"
							+ "(iv) The burden  of proving that the loss or damage was due to one or more  of the causes, or events specified in (a) (b) and (h) of sub-clause (ii) shall rest upon the  Carrier.<br><br>"
							+ "When the Carrier establishes that in the circumstances of the case, the loss or damage could be attributed to one or more of the causes, or events, specified in (c) to (g) of sub-clause (ii), it shall be presumed that it was so caused. The Merchant shall, however be entitled to prove that the loss or damage was not in fact, caused either wholly or partly by one or more of the causes or events.<br><br>"
							+ "6.	&nbsp;&nbsp;&nbsp;THE AMOUNT OF COMPENSATION, (i) When the carrier is liable for compensation in respect of loss or damage of the Goods such compensation shall be calculated by reference to the invoice value of the goods plus freight charges and insurance if paid.<br><br>"
							+ "(ii) If there is no invoice value of the Goods, such compensation shall be calculated by reference to the value of such Goods at the place and time they are delivered to the Merchant in accordance with the contract or should have been delivered. The value of the Goods shall be fixed according to the commodity exchange price of, if there be no such price according to the current market price or if there be no commodity exchange price or current market place, by reference to the normal value of goods of the same kind and quality.<br><br>"
							+ "(iii) Compensation shall not, however, exceed US$2 per kilo or gross weight of the goods lost or damaged.<br><br>"
							+ "(iv) Higher compensation may be claimed only when with the consent of the Carrier the value of the Goods declared by the shipper which exceeds the limits laid down in this clause has been stated in this Bill of Lading. In that case the amount of the declared value shall be substituted for that limit. Any partial loss or damage shall be adjusted pro rata on the basis of such declared value.<br><br>"
							+ "7.	&nbsp;&nbsp;&nbsp;SPECIAL PROVISIONS (1) Notwithstanding anything provided for in Clauses 5 and 6 of this Bill of Lading and subject to Clauses 18 and 19, if it can be proved where the loss of damage occurred, the Carrier and the Merchant shall, as to the liability of the Carrier, be entitled to require such liability to be determined<br>"
							+ "(a)	by the provisions contained in any international convention or national law, <br><br>"
							+ "(b) cannot be departed from by private contract to the detriment of the Merchant (claimant), and <br><br>"
							+ "	(c) would have applied if the Merchant had made a separate and direct contract with the Carrier in respect of the particular  stage of transport where the loss or damage occurred and received as evidence thereof any particular document which must be issued if such international convention or national law shall apply.<br>"
							+ "Provided that an international convention or national  law may be invoked as aforesaid only if it would have been applicable, if the contract referred to in (b) above were governed.<br><br>"
							+ "	(2)	Where the loss or damage occurred between the time that the Goods were received by the Carrier for transportation and the time that the Goods were loaded at the port of loading, by the  national law of the State of the place or receipt, or <br><br>"
							+ "	(3) where the loss or damage occurred during damage by sea, by the  national law of the final port of discharge, or <br><br>"
							+ "(4)	Where the loss or damage occurred between the time that the Goods were discharged at the final port of discharge and the time that the Goods were delivered to the Merchant by the  national law of the State of the place of delivery or<br><br>"
							+ " 	"
							+ "	(i)by the Hague Rules contained in the international Convention at Brussels for the Unification of Certain Rules Relating to Bill of Lading dated 25th August, 1924 as amended by the Brussels Protocol of 23rd February 1968, if the loss or damage is proved to have occurred at sea or on inland waterways, for the purposes of this sub-clause the limitation of liability under the Hague Rules shall be deemed to be £100 sterling, lawful money of the United Kingdom per package or until and references in the Hague Rules to carriage by sea shall be deemed to include references to carriage by inland waterways and the Hague Rules shall be construed accordingly, or<br>"
							+ "(ii) by standard Japanese Railway Transportation Clauses if the loss or damage is proved to have occurred during carriage by road in Japan, or<br><br>"
							+ "	(iii) by Japanese Railway Transportation Business  law and Ministerial Ordinance for Railway Transportation  if the loss or damage is proved to have occurred during carriage by rail in Japan.<br><br>"
							+ "	(5) If the whole of the carriage undertaken by the Carrier is limited to carriage from a Container Yard CY or Container Freight Station (CFS) in or immediately adjacent to sea terminal at the port of loading to a  Container Yard or CFS in or immediately adjacent to the sea terminal at the port of discharge, the liability of the Carrier shall be determined by the national law which shall be applicable to the carriage by sea under paragraph (a) above or ailing which by the Hague Rules referred to in (1) (b) (i) above irrespective of whether the loss or damage is proved to have occurred during the period of carriage at sea or port or subsequent thereto.<br> "
							+ "(8)&nbsp; GENERAL (i) The Carrier does not undertake that the Goods shall arrive at the port of discharge or place of delivery at any particular time or to meet any particular market or  so and save as provided in Clause 8(ii) the  Carrier shall in no circumstances be liable for any direct, indirect or consequential loss or damage caused by delay and shall in no cases exceed the freight for the transport covered by the Bill of Lading.<br>"
							+ "(ii) Save as otherwise provided herein, the Carrier shall in no circumstances be liable for direct or indirect or consequential loss or damage arising from any other cause whatsoever.<br>"
							+ "(iii) The terms of this Bill of Lading shall govern the responsibility of the Carrier in connection with or arising out of the supply of a Container to the Merchant whether before or after the Goods are received by the Carrier for transportation or delivered to the Merchant.<br><br>"
							+ "(9) &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;NOTICE OF LOSS, TIME BAR (i) Unless notice of loss or damage to the Goods and the general nature of it be given in writing to the Carrier at the place of delivery before or at the time of removal of the Goods into the custody of the person entitled to delivery thereof under this Bill of Lading, or if the loss or damage be not apparent within seven consecutive days thereafter, such removal shall be prima facie evidence of the delivery by the Carrier of the Goods as described in this Bills of Lading.<br>"
							+ "(ii) Subject to paragraph (iii) below the Carrier shall be discharged of all liability under this Bill of Lading unless suit is brought and written Notice thereof given to the Carrier within nine months after the delivery if the goods have been received for transportation or the date when the goods should have been delivered<br>"
							+ "(iii) Notwithstanding paragraph (ii) above, if the whole of the carriage undertaken by the Carrier is limited to the carriage from a CY or CFS in or immediately adjacent to the sea terminal at the port of loading to a CY or CFS in or adjacent to the sea terminal at the port of discharge, the Carrier shall be discharged from all liability whatsoever in respect of the Goods, unless suit is brought within one year  after  delivery of the goods or of the date when they should have been delivered.<br><br>"
							+ "10. &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;DEFENCES AND LIMITS FOR THE CARRIER, (i) The defences and limits of liability provided for in this  Bill of Lading shall apply in any action against the Carrier for loss of damage to the Goods whether the action can be founded in  contract or in tort.<br>(ii) The Carrier shall be entitled to the benefit of the limitation of liability provided for in Clause 6, sub-clause (iii) if it is proved that the loss or damage resulted  from an act or omission of the Carrier done with intent to cause damage or recklessly and  with knowledge that damage would probably result. "
							+ "<br> 11. SHIPPER-PACKED CONTAINERS, If a container  has not been filled, packed, stuffed, stowed or loaded by the Carrier, the Carrier shall not be liable for loss or damage to the content  and the Merchant shall indemnify the Carrier against any loss, damage, liability or expense incurred by the carrier, if such loss, damage, liability or expense has been cause by.:<br> "
							+ "a)  the manner in which the container has been filled, packed, stuffed, stowed or loaded; or<br>"
							+ "b) The unsuitability of the contents for carriage in Containers: or<br> c) The unsuitability  or defective condition of the Container arising without any want of due diligence on the part of the Carrier to make the Container reasonably fit for the purpose for which it is required; or<br>d) The unsuitability or defective condition of the container which would have been apparent upon reasonable inspection by the merchant at or prior to the time when the Container was filled, packed, stuffed, stowed or loaded.<br> "
							+ "e) The provisions contained in this Clause also apply with respect to trailers, transportable tanks, flats and pallets which have not been filled, packed, stuffed, stowed or loaded by the Carrier.<br> "
							+ "f) the Carrier does not accept liability for damage due to the unsuitability or defective condition of reefer equipment or trailers supplied by the Merchant.<br>"
							+ "</td><td class='blterms'>12. INSPECTION OF GOODS The carrier shall be entitled but under no obligation, to open any Container at any time and to inspect the contents. If it thereupon appears that the contents or any part thereof cannot safely or properly be carried or carried further at all or without incurring any additional expense or taking any measure in relation to the Container or its contents or any part thereof, the Container may abandon the transportation thereof and/or take any measures and/or incur any reasonable additional expense to carry or to continue the carriage or to store the same ashore or afloat under cover or in the open at any place, which storage shall be deemed to constitute due delivery under this Bill of Lading. The Merchant shall  indemnify the Carrier against any reasonable additional expense so incurred.<br>"
							+ "13. DESCRIPTION OF GOODS, (i) This Bill of lading shall be prima facie evidence of the receipt by the Carrier in apparent good order and condition except as otherwise noted of the total number of Containers or other packages or units enumerated overleaf. Proof to the contrary shall not be admissible when this Bill of Lading has been transferred to a third party acting in good faith.<br> "
							+ "(ii) No representation is made by the Carrier as to the weight, contents, measures, quantity, quality, description, condition, marks numbers or value of the Goods and the Carrier shall be under no responsibility whatsoever in respect of such description or particulars.<br> "
							+ "14.SHIPPER’S RESPONSIBILITY (i) The Shipper warrants to the Carrier that the particulars relating to the Goods as set overleaf have been checked by the Shippers on receipt of this Bill of Lading and that such particulars and any other particulars furnished by or on behalf of the Shippers are correct.<br>"
							+ "(ii) The Shippers shall indemnify the Carrier against all loss, damage expenses arising or resulting from inaccuracies in or inadequacy of such particulars. The right of the Carrier to such indemnity shall in no way limit his responsibility and liability under this Bill of Lading to any person other than the Shipper.<br>"
							+ "15. FREIGHT AND CHARGES, (i) Freight and charges shall be deemed fully earned receipt of the Goods by the Carrier and shall be paid and non-refundable in any event.<br>"
							+ "(ii) The Merchant’s attention is drawn to the stipulations concerning currency in which the freight and charges are to be paid rate of exchange, devaluation and other contingencies relative to freight and charges in the applicable Tariff.<br>"
							+ "(iii) The freight has been calculated on the basis of particulars furnished by or on behalf of the Shippers. The Carrier may at any time open any container or other package or unit in order to reweigh, re-measure or revalue the contents, and if the particulars furnished by or behalf of the Shippers are incorrect, it is agreed that a sum equal to either by or on behalf of the Shipper are incorrect, it is agreed that a sum equal to either five times the difference between the correct freight and the freight charged or to double the correct freight less the freight charged, whichever sum is the smaller, shall be payable as liquidated damages to the Carrier.<br>"
							+ "(iv) Full freight hereunder shall be due and payable at the place where this Bill of Lading is issued, by the Shipper in cash without deduction on receipt of the Goods or part thereof by the Carrier for Shipment even if stated in this Bill of Lading to be payable elsewhere and shall be deemed to have been fully earned upon such receipt of such goods. All charges due there under together with freight (if not paid at the port of loading as aforesaid) shall be due from and payable on demand by the Shipper, and severally liable to the Carrier therefore) at such port or place as the Carrier may require, vessel or cargo lost or not lost from any cause whatsoever.<br>"
							+ "16.LIEN, The Carrier shall have a lien on the Goods and any documents relating thereto for any amount  payable to the Carrier under this Contract and for general average contributions to whomsoever due and for the costs of recovering the same and also for all previously unsatisfied debts whatsoever due to the carrier by the Merchant, and for that purpose shall have the right to enforce such lien in any manner, including  selling the Goods by public auction or private treaty without notice to the Merchant.<br>"
							+ "17. OPTIONAL STOWAGE (i) The goods may be stowed by Carrier in Containers or similar article or transport used to consolidate goods.<br>"
							+ "(ii) Goods stowed in Containers other than flats or pallets whether by the Carrier or the Merchant may be carried on or under deck without notice to the merchant Such Goods (other than livestock) whether carried on deck or under deck shall participate in general average and shall be deemed to be within the definition of goods for the purpose of Hague Rules.<br>"
							+ "18.DECK CARGO Goods (not being Goods stowed in Containers other than flats or pallets) which are stated herein to be carried on deck are carried without responsibility on the part of the Carrier for loss or damage of whatsoever nature arising during carriage by sea whether caused by unseaworthiness  or negligence or any other cause whatsoever.<br>"
							+ "19. LIVESTOCK, Livestock are carried at the sole risk of the Merchant. The Carrier shall be under no liability whatsoever for any injury illness, delay or destruction howsoever arising even though caused or unfitness of any vessel, craft, conveyance, container or other place existing at any tine in the event of the Master, in his sole discretion, considering that any livestock is likely to be injurious to the health of any other livestock or of any person on board or to cause the vessel to be delayed or impeded in the prosecution of the voyage, such livestock may be destroyed and thrown overboard without any liability attaching to the Carrier. The Merchant shall indemnify the Carrier against the cost of vetenary services on the voyage and of providing forage for any period during which the carriage delayed for any reason whatsoever, and of complying with the regulations of any authority if any country whatsoever with regard to such livestock. "
							+ "<br>20. METHODS AND ROUTES OF TRANSPORTATION (i) The Carrier may at any time and without notice to the Merchant.<br>"
							+ "(a) use any means of transport or storage whatsoever. <br>"
							+ "(b) transfer the Goods from one conveyance to another including transshipping or carrying the same as another vessel than the vessel named overleaf or on any other means of transport whatsoever.<br>"
							+ "(c) proceed by any route to his discretion/whether or not the nearest or most direct or customary or advertised route) and proceed to or stay at any place or port whatsoever once or more often and in any order.<br>"
							+ "(d) load and unload the Goods at any place or port (whether or not any such port is named overleaf as the Port of Discharge and store the Goods at any such place or port.<br>"
							+ "(e) comply with any orders or recommendations given by any government or any person or body acting or purporting to act as or on behalf or such government or authority or having the terms of the insurance on the conveyance employed by the Carrier the right to give orders or directions.<br>"
							+ "(ii) The liberties set out in sub clause (i) may be invoked by the Carrier for any purpose whatsoever including undergoing repairs, towing or being towed, adjusting instruments, dry-docking, and assisting vessels in all situations and anything done in accordance with clause  (i) or any delay arising there from shall be deemed to be within the contractual carriage and shall not be a deviation.<br>"
							+ "21.MATTERS AFFECTING PERFORMACE if at any time the performance if the contract evidenced by this Bill of Lading is likely to be affected by any hindrance, risk, delay difficulty or disadvantage or whatsoever kind which cannot be avoided by the exercise of reasonable endeavors the Carrier (whether or not the transport is commenced) may without notice to the Merchant treat the performance of this contract as terminated and place the goods or any part to them at the Merchant’s disposal at any place or port which the Carrier may deem safe and convenient, whereupon the responsibility of the Carrier in respect to such Goods shall cease. The carrier shall nevertheless  be entitled to full freight and charges on Goods received for transportation and the /merchant shall pay any additional costs of the carriage to and delivery and the storage at such place or  port. Notwithstanding the above, the Carrier reserves the right to reship the Goods without the Merchant’s consent and without this act constituting an act of conversion and the merchant shall indemnify and  hold the Carrier harmless for all liabilities and expenses incurred.<br>"
							+ "22. DANGEROUS GOODS (i) The Merchant shall comply with all internationally recognised requirements and all rules which apply according to national law or by reason of international Convention, relating to the carriage of goods of a dangerous nature. The Merchant undertakes not to tender for transportation any Goods which are of a dangerous, inflammable, radio-active, or damaging nature without  giving prior written notice of  exact nature of the danger to the Carrier, indicating to the Carrier, if need be, the precautions to be taken and marking the Goods and the Container or other covering on the outside as required by any laws or regulations which may be applicable during the carriage.<br>"
							+ "(ii) If the requirements of sub-clause (i) are not complied with the Merchant shall indemnify the Carrier against all loss, damage or expense arising out of the Goods being tendered for transportation or handled or carried by the carrier.<br> "
							+ "(iii) goods which are or at any time become dangerous, inflammable, radio-active or damaging may, at any time or place, be unloaded, destroyed or rendered harmless without compensation and [if the Merchant has not given no liability to make any general average contribution in respect of such Goods phrase not clear].<br>"
							+ "23.REFRIGERATED CARGO, (1) The Merchant undertakes not to tender for transportation any goods which require refrigeration without  giving prior written notice of their nature and particular temperature range to be maintained and in the  case of a refrigerated  Container packed by or on behalf of the Merchant further undertakes that the Goods have been properly stowed in the container and that the thermostatic controls have been adequately set by him before receipt of the Goods by the Carrier, if the above requirements are not compiled with the Carrier shall not be liable for any loss or damage to the goods howsoever arising.<br>"
							+ "(2)The Carrier shall not be liable of any loss of or damage to the Goods arising  from talent defects derangement, breakdown, stoppage of the refrigerating machinery plant, insulation  and/or any apparatus of the Container, vessel, conveyance and any other facilities, provided that the Carrier shall before or at the beginning of the transport exercise due diligence to maintain the refrigerated Container in an efficient state.<br>"
							+ "24.REGULATIONS RELATING TO GOODS The Merchant shall comply with all regulations or requirements of Customs, port and authorities and shall bear and pay all duties, taxes, fines, imports expenses or losses incurred suffered by reason thereof or reason of any illegal, incorrect or insufficient marking, numbering or addressing of the Goods and indemnity the Carrier respect thereof.<br>"
							+ "25.NOTIFICATION AND DELIVERY (i) Any mention in this Bill of Lading of parties to be notified of the arrival of the Goods to safety for formation of the Carrier, and failure to give such notification shall not involve the Carrier in any liability nor receive the Merchant of any obligation hereunder.<br>"
							+ "(ii)The Merchant shall take delivery of the Goods within the time provided for in the Carrier’s applicable Tariff.<br>"
							+ "(iii) If the Merchant fails to take delivery of the Goods or part of them in accordance with this Bill of Lading, the Carrier may without notice unstow the Goods or that part thereof and/or store the Goods or that part thereof shore afloat, in the open or under cover. Such storage shall constitute due delivery hereunder, and thereupon all liability whatsoever of the carrier in respect of the Goods or that part thereof shall cease.<br>"
							+ "(iv) The Merchant’s attention is drawn to the stipulations concerning free storage time and demurrage contained in the Carrier’s applicable Tariff which is incorporated into this Bill of Lading.<br>"
							+ "26.BOTH-TO-BLAME, COLLISION, If the (carrying) ship comes into collision with another ship as a result of the negligence of the other ship and act, neglect or default in the navigation or the management of the carrying ship, the Merchant undertakes to pay the Carrier or where the carrier is not owners and in possession of the carrying ship, to pay to the Carrier as trustee for the owner and/or demise charterer of the carrying ship a sum sufficient to indemnify the Carrier and/or the owners and/or demise charterer of the carrying ship against all loss or liability represents loss of or damage to, or any claim whatsoever of the  merchant, paid of payable by the other or non-carrying ship or her owners to the Merchant and set off recouped or recovered by the other or non-carrying ship or her owners, operators, or those in charge of any ship or ships or objects, other than or in addition to the colliding ships or objects are at fault in respect of a collision, contact stranding or other accident.<br>"
							+ "27. GENERAL AVERAGE, (i) General average shall be adjusted at any port or place at the option of the Carrier and subject to Clause 17(ii) in accordance with the York Antwerp Rules 1974 as mended 1990, provided that where an adjustment is made in accordance with the law and practice of the United States of America or of any other country having the same or similar law or practice the following clause shall apply.<br>"
							+ "New Jason Clause<br> (a) In the event of accident, danger, damage or disaster before of after the commencement of the voyage resulting from any cause whatsoever, whether due to negligence or not, for which or for the consequence of which, the Carrier is not responsible, by statute, contract or otherwise the  Goods and the Merchant shall contribute with the Carrier in general average to the payment of any sacrifices, losses or expenses of a general average nature that may be made or incurred and shall pay salvage and special charges in respect of the Goods.<br>(b) If a saving vessel is owned or operated by the Carrier salvage shall be paid for  as fully as if the said-salving vessel belonged to stranger.<br>(ii) If the Carrier delivers the Goods without obtaining security for general average contribution , the merchant by taking delivery of the Goods, undertakes personal responsibility to pay such contribution  and provide such cash deposit or other security for the estimated amount of such contribution   as the Carrier  may deem sufficient ??.<br> (iii) The Carrier shall be under no obligation to exercise any lien for general average contribution due to the Merchant.<br>28. VARIATION OF THE CONTRACT ETC, No servant or agent of the Carrier shall have power to waive of vary any form of this Bill of Lading unless such waiver or variations is in writing and is specifically authorized or ratified in writing by the Carrier.<br>29. VESSELS ON CHARTER, In case of goods being carried by a vessel not belonging to the Carrier but chartered by him then the Carrier shall be entitled to any or all right, demurrers prescriptions exemptions from and limitations of liability available to the Owners of the Vessel, as if the Bill of lading  has been issued by the Owner of the Vessel on his behalf.<br>30. LAW AND JURISDICTIONS, The Contract evidence hereby or contained herein shall be governed by English Law. Any Claim or other dispute there under shall be solely determined by the English Courts unless the Carrier otherwise agrees in writing.<br>31. WAR RISK CLAUSE, The ship shall have liberty to comply with any orders or directions as to departure, arrival routes, ports to call, stoppages, destination delivery or otherwise howsoever given by the government of the nation under whose flag the vessel sails or any other department thereof, or by any other Government or any department thereof, of any person acting or purporting to act with the authority of such Government or any department thereof, or by any committee or person having under the terms of the War Risks insurance on the ship, the right to give such orders or directions and if by reason or and in compliance with any such orders or directions anything is done or is not done the same shall be a fulfillment of the contract voyage and freight shall be payable accordingly.<br>32. DEMISE CLAUSE, If the ship is not owned or chartered by demise to the Company or line by whom this Bill of Lading is issued as may be the case notwithstanding anything that appears to the contrary as the case may be as Principal made through the agency of the said Company or line who act as agents only and shall be under no personal liability whatsoever in respect thereof."
							+ "<br></td><tr></table></TD></tr><tr><td class='normal' style='text-align: right'>Page 2 of 2</td></tr> </TABLE>");
			simpleHtmlCode.append("</body></html>");
			// FontFactory.register("c:\\windows\\fonts\\arialuni.ttf");
			StyleSheet sty = new StyleSheet();
			sty.loadTagStyle("body", "face", "Arial");
			sty.loadTagStyle("body", "encoding", "Identity-H");
			sty.loadTagStyle("body", "leading", "10,0");

			HTMLWorker worker = new HTMLWorker(document);
			StringReader stringReader = new StringReader(simpleHtmlCode.toString());
			Font tableFont2 = FontFactory.getFont("Helvetica", 2, Font.BOLD, Color.black);

			ArrayList pk = HTMLWorker.parseToList(stringReader, sty);
			Iterator it = pk.iterator();
			Paragraph s;
			PdfPCell noteQuestionCell = new PdfPCell();
			PdfPTable nestedterms = new PdfPTable(1);
			nestedterms.getDefaultCell().setBorder(0);
			nestedterms.setWidthPercentage(100f);
			// float[] wid={0.9f};
			// nested1.setWidths(wid);
			float leading = tableFont.getSize() * 0.1f;

			while (it.hasNext()) {
				Element e = (Element) it.next();
				// s= new Paragraph(e, tableFont2);
				noteQuestionCell.addElement(e);
				int halgn = Element.ALIGN_JUSTIFIED_ALL;
				noteQuestionCell.setHorizontalAlignment(halgn);
				noteQuestionCell.setLeading(leading, 0);
				noteQuestionCell.setBorder(0);
				nestedterms.addCell(noteQuestionCell);

			}

			document.add(nestedterms);
		} catch (DocumentException de) {
			System.err.println(de.getMessage());
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		return document;

	}

	private Document generatebldoc2NewAddition(Document document, BillOfLaddingBean billofLading, PrintGeneralInvoiceBean invoice1, String path, String payer_For_India_Bank_Details)
			throws MalformedURLException, IOException {

		try {
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);
			Font tablesmall = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);
			Font tableBold = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			PdfPTable pdfPTable = new PdfPTable(2);
			pdfPTable.getDefaultCell().setBorder(0);
			pdfPTable.setWidthPercentage(90f);
			float[] width = { 0.45f };
			PdfPTable nested1 = new PdfPTable(width);
			PdfPTable nested2 = new PdfPTable(width);
			PdfPCell nes1cell = new PdfPCell(new Paragraph("  Shipper\n\n " + billofLading.getShipper1(), tableFont));
			nes1cell.setColspan(4);
			nes1cell.setFixedHeight(70f);
			nested1.addCell(nes1cell);
			nes1cell = new PdfPCell(new Paragraph(new Paragraph("  Consignee(if 'To Order' so indicate)\n\n\n " + billofLading.getConsignee() + "", tableFont)));
			nes1cell.setColspan(4);
			nes1cell.setFixedHeight(80f);
			nested1.addCell(nes1cell);
			nes1cell = new PdfPCell(new Paragraph(new Paragraph("  NotifyParty\n\n\n " + billofLading.getNotify(), tableFont)));
			nes1cell.setColspan(4);
			nes1cell.setFixedHeight(60f);
			nested1.addCell(nes1cell);

			nes1cell = new PdfPCell(new Paragraph(new Paragraph("  Sailing Date   :  " + billofLading.getSailDate(), tableFont)));
			nes1cell.setColspan(4);
			nes1cell.setFixedHeight(20f);
			nested1.addCell(nes1cell);

			PdfPTable pdfPTable11 = new PdfPTable(3);
			pdfPTable11.getDefaultCell().setBorder(0);
			PdfPCell nescell11 = new PdfPCell(new Paragraph("  Place of Receipt\n\n " + billofLading.getPol(), tableFont));
			nescell11.setPadding(0f);
			nescell11.setBorderColorLeft(Color.white);
			nescell11.setBorderColorTop(Color.white);
			nescell11.setBorderColorBottom(Color.white);
			nescell11.setFixedHeight(30f);
			pdfPTable11.addCell(nescell11);
			nescell11 = new PdfPCell(new Paragraph("  Port of Loading \n\n " + billofLading.getPol(), tableFont));
			nescell11.setPadding(0);
			nescell11.setFixedHeight(30f);
			pdfPTable11.addCell(nescell11);
			PdfPCell cells234 = new PdfPCell(pdfPTable11);
			cells234.setBorder(0);
			cells234.setBorderColorLeft(Color.white);
			cells234.setBorderColorTop(Color.white);
			cells234.setBorderColorBottom(Color.white);
			nested1.addCell(cells234);

			PdfPCell newscell = new PdfPCell(new Paragraph("  Terms of Shipment \n\n " /*
																						 * +
																						 * billofLading
																						 * .
																						 * getTermsOfShipMent
																						 * (
																						 * )
																						 */, tableFont));
			nescell11.setPadding(0);
			nescell11.setFixedHeight(30f);
			pdfPTable11.addCell(newscell);

			PdfPTable pdfPTable1s = new PdfPTable(2);
			pdfPTable1s.getDefaultCell().setBorder(0);
			PdfPCell nescell1s = new PdfPCell(new Paragraph("  Vessel\n \n" + billofLading.getVessel() + ", " + billofLading.getVoyage(), tableFont));
			// nescell1s.setPadding(0f);
			// nescell1s.setBorderColorLeft(Color.white);
			// nescell1s.setBorderColorTop(Color.white);
			// nescell1s.setBorderColorBottom(Color.white);
			nescell1s.setFixedHeight(30f);
			pdfPTable1s.addCell(nescell1s);
			nescell1s = new PdfPCell(new Paragraph("  Port of Discharge \n\n " + billofLading.getPod(), tableFont));
			nescell1s.setPadding(0);
			nescell1s.setFixedHeight(30f);
			// pdfPTable1s.addCell(nescell11);
			pdfPTable1s.addCell(nescell1s);
			cells234 = new PdfPCell(pdfPTable1s);
			cells234.setBorder(0);
			cells234.setBorderColorLeft(Color.white);
			cells234.setBorderColorTop(Color.white);
			cells234.setBorderColorBottom(Color.white);
			nested1.addCell(cells234);
			PdfPCell cells = new PdfPCell(nested1);
			cells.setPadding(0);

			pdfPTable.addCell(cells);
			PdfPCell nes2cell = new PdfPCell(new Paragraph("  SERVICE BILL OF LADING", tableBold));
			// nes2cell.setColspan(4);
			nes2cell.setFixedHeight(20f);
			nested2.addCell(nes2cell);
			PdfPTable pdfPTable2 = new PdfPTable(2);
			pdfPTable2.getDefaultCell().setBorder(0);
			nes2cell = new PdfPCell(new Paragraph("  Country of Origin", tableFont));
			nes2cell.setPadding(0);
			nes2cell.setFixedHeight(30f);
			pdfPTable2.addCell(nes2cell);
			nes2cell = new PdfPCell(new Paragraph("  Bill of lading No \n\n " + billofLading.getBillNo(), tableFont));
			nes2cell.setPadding(0);
			nes2cell.setFixedHeight(30f);
			pdfPTable2.addCell(nes2cell);
			cells234 = new PdfPCell(pdfPTable2);
			cells234.setBorder(0);
			cells234.setBorderColorLeft(Color.white);
			cells234.setBorderColorTop(Color.white);
			cells234.setBorderColorBottom(Color.white);
			nested2.addCell(cells234);
			StringBuffer strBL = new StringBuffer();
			StringBuffer strBL1 = new StringBuffer();
			/*
			 * if (billofLading.getAgentName() == null) { strBL.append(" -"); }
			 * else { strBL.append(billofLading.getAgentName()); }
			 */
			if (billofLading.getShipper1() == null) {
				strBL1.append(" -");
			} else {
				strBL1.append(billofLading.getShipper1());
			}
			PdfPTable pdfPTable3 = new PdfPTable(2);
			pdfPTable3.getDefaultCell().setBorder(0);
			nes2cell = new PdfPCell(new Paragraph("  F/Agent Name & Ref\n\n " + strBL.toString(), tableFont));
			// nes2cell.setColspan(3);
			nes2cell.setPadding(0);
			nes2cell.setFixedHeight(50f);
			pdfPTable3.addCell(nes2cell);
			nes2cell = new PdfPCell(new Paragraph("  Shipper's Ref.\n\n " + strBL1.toString(), tableFont));
			nes2cell.setPadding(0);
			nes2cell.setFixedHeight(50f);
			pdfPTable3.addCell(nes2cell);

			cells234 = new PdfPCell(pdfPTable3);
			cells234.setBorder(0);
			cells234.setBorderColorLeft(Color.white);
			cells234.setBorderColorTop(Color.white);
			cells234.setBorderColorBottom(Color.white);
			nested2.addCell(cells234);
			PdfPTable pdfPTable4 = new PdfPTable(1);
			pdfPTable4.getDefaultCell().setBorder(0);
			int halign = Element.ALIGN_CENTER;
			int valign = Element.ALIGN_MIDDLE;

			// //by harsha
			/*
			 * if ("C0001".equals(payer_For_India_Bank_Details)) { Image jpg =
			 * Image.getInstance(path + "img" + File.separator +
			 * "gfs_logo_new.jpg"); jpg.scaleAbsolute(180, 35);
			 * 
			 * jpg.setAlignment(Image.MIDDLE); nes2cell = new PdfPCell(jpg);
			 * nes2cell.setPadding(0); nes2cell.setHorizontalAlignment(halign);
			 * nes2cell.setVerticalAlignment(valign);
			 * nes2cell.setFixedHeight(60f); pdfPTable4.addCell(nes2cell);
			 * 
			 * } else if ("C0007".equals(payer_For_India_Bank_Details)) { Image
			 * jpg = Image.getInstance(path + "img" + File.separator +
			 * "marsalogo.png"); jpg.scaleAbsolute(180, 35);
			 * jpg.setAlignment(Image.MIDDLE); nes2cell = new PdfPCell(jpg);
			 * nes2cell.setPadding(0); nes2cell.setHorizontalAlignment(halign);
			 * nes2cell.setVerticalAlignment(valign);
			 * nes2cell.setFixedHeight(60f); pdfPTable4.addCell(nes2cell);
			 * 
			 * }
			 * 
			 * else
			 */
			
			String imgPath = "https://80.227.247.14:8041/MARSALINER";
		//	String imgPath ="home/vivek/Desktop/GFSJAY/MARSALINER/webapp";
			if ("DUBAI".equals(invoice1.getLocationName())) {
				String logoImage = imgPath+"/MARSALINER/img/marsalogo.png";
				//String logoImage ="E:/GLOBAL_FEEDER/MARSALINER/webapp/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path + "img" + File.separator +
				// "gfs_logo_new.jpg");
				jpg.scaleAbsolute(180, 35);

				jpg.setAlignment(Image.MIDDLE);
				nes2cell = new PdfPCell(jpg);
				nes2cell.setPadding(0);
				nes2cell.setHorizontalAlignment(halign);
				nes2cell.setVerticalAlignment(valign);
				nes2cell.setFixedHeight(60f);
				pdfPTable4.addCell(nes2cell);

			} else if ("MUMBAI".equals(invoice1.getLocationName())) {
				String logoImage = imgPath+"/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path + "img" + File.separator +
				// "marsalogo.png");
				jpg.scaleAbsolute(180, 35);

				jpg.setAlignment(Image.MIDDLE);
				nes2cell = new PdfPCell(jpg);
				nes2cell.setPadding(0);
				nes2cell.setHorizontalAlignment(halign);
				nes2cell.setVerticalAlignment(valign);
				nes2cell.setFixedHeight(60f);
				pdfPTable4.addCell(nes2cell);

			} else if ("SINGAPORE".equals(invoice1.getLocationName())) {
				String logoImage = imgPath+"/MARSALINER/img/marsalogo.png";
				//String logoImage = imgPath+"/MARSALINER/img/gfs_logo_sin_replace.jpg";
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path + "img" + File.separator +
				// "gfs_logo_sin_replace.jpg");
				jpg.scaleAbsolute(180, 35);

				jpg.setAlignment(Image.MIDDLE);
				nes2cell = new PdfPCell(jpg);
				nes2cell.setPadding(0);
				nes2cell.setHorizontalAlignment(halign);
				nes2cell.setVerticalAlignment(valign);
				nes2cell.setFixedHeight(60f);
				pdfPTable4.addCell(nes2cell);

			}

			nes2cell = new PdfPCell(new Paragraph("  " + invoice1.getCompanyAddress() + "Tel.:" + invoice1.getCompanyPhoneNo() + " FAX:" + invoice1.getCompanyFaxNo(), tableFont));
			// nes2cell.setColspan(4);
			nes2cell.setFixedHeight(30f);
			nes2cell.setPadding(0);
			nes2cell.setVerticalAlignment(valign);
			nes2cell.setBorderColorTop(Color.white);
			pdfPTable4.addCell(nes2cell);
			cells234 = new PdfPCell(pdfPTable4);
			cells234.setBorder(0);
			cells234.setBorderColorLeft(Color.white);

			cells234.setBorderColorTop(Color.white);
			cells234.setBorderColorBottom(Color.white);
			nested2.addCell(cells234);
			nes2cell = new PdfPCell(new Paragraph("", tableFont));
			nes2cell.setColspan(4);
			nes2cell.setFixedHeight(20f);
			nested2.addCell(nes2cell);
			String crr = "";
			String paid = "";
			if (billofLading.getCarriage() == null) {
				crr = "";
			} else {
				crr = billofLading.getCarriage();
			}

			if (billofLading.getRecept() == null) {
				paid = "";
			} else {

				paid = billofLading.getRecept();
			}
			PdfPTable pdfPTable2q = new PdfPTable(2);
			pdfPTable2q.getDefaultCell().setBorder(0);
			PdfPCell pdfPTable21 = new PdfPCell(new Paragraph("  Pre Carriage by:\n\n " + crr, tableFont));
			pdfPTable21.setPadding(0);
			pdfPTable21.setFixedHeight(30f);
			// pdfPTable2q.addCell(nescell11);
			pdfPTable2q.addCell(pdfPTable21);
			pdfPTable21 = new PdfPCell(new Paragraph("  Freight to be paid at:\n\n  " + paid, tableFont));
			pdfPTable21.setPadding(0);
			pdfPTable21.setFixedHeight(40f);
			pdfPTable2q.addCell(pdfPTable21);
			cells234 = new PdfPCell(pdfPTable2q);
			cells234.setBorder(0);
			cells234.setBorderColorLeft(Color.white);
			cells234.setBorderColorTop(Color.white);
			cells234.setBorderColorBottom(Color.white);
			// nested1.addCell(cells234);
			nested2.addCell(cells234);

			PdfPTable pdfPTable2k = new PdfPTable(2);
			pdfPTable2k.getDefaultCell().setBorder(0);
			PdfPCell pdfPTable21k = new PdfPCell(new Paragraph("  Place of Delivery:\n\n " + billofLading.getPod(), tableFont));
			pdfPTable21k.setPadding(0);
			pdfPTable21k.setFixedHeight(30f);
			// pdfPTable2q.addCell(nescell11);
			pdfPTable2q.addCell(pdfPTable21k);

			pdfPTable21k = new PdfPCell(new Paragraph("  No. of Bills of lading:\n\n  " + "1", tableFont));
			pdfPTable21k.setPadding(0);
			pdfPTable21k.setFixedHeight(40f);
			pdfPTable2q.addCell(pdfPTable21k);

			cells234 = new PdfPCell(pdfPTable2k);
			cells234.setBorder(0);
			cells234.setBorderColorLeft(Color.white);
			cells234.setBorderColorTop(Color.white);
			cells234.setBorderColorBottom(Color.white);
			// nested1.addCell(cells234);
			nested2.addCell(cells234);
			cells = new PdfPCell(nested2);
			cells.setPadding(0);
			pdfPTable.addCell(cells);
			document.add(pdfPTable);
			PdfPTable pdfPTableg = new PdfPTable(1);
			float[] wid = { 0.13f, 0.18f, 0.35f, 0.12f, 0.11f };
			PdfPTable nest10 = new PdfPTable(wid);
			// table.getDefaultCell().setBorder(0);
			nest10.addCell(new Paragraph("  Marks&Numbers ", tableBold));
			nest10.addCell(new Paragraph("  No.of Pkgs. or Shipping  ", tableBold));
			nest10.addCell(new Paragraph("  Description of Goods & Pkgs.  ", tableBold));
			nest10.addCell(new Paragraph("  Gross Weight  ", tableBold));
			nest10.addCell(new Paragraph("  Measurement  ", tableBold));
			PdfPCell cellnest = new PdfPCell(new Paragraph("   " + billofLading.getMarksandnumbers(), tableFont));
			cellnest.setFixedHeight(40f);
			cellnest.setBorderColorBottom(Color.WHITE);
			cellnest.setPaddingBottom(0f);
			nest10.addCell(cellnest);
			cellnest = new PdfPCell(new Paragraph("   " + billofLading.getNoofpackers(), tableFont));
			nest10.addCell(cellnest);
			cellnest = new PdfPCell(new Paragraph("    " + billofLading.getDescofgoods() + " (AS PER ATTACHED LIST)", tableFont));
			nest10.addCell(cellnest);
			cellnest = new PdfPCell(new Paragraph("    " + billofLading.getGrossweight(), tableFont));
			cellnest.setBorderColorBottom(Color.WHITE);
			cellnest.setPaddingBottom(0f);
			nest10.addCell(cellnest);

			String msg = "";
			String temp = "";
			if (billofLading.getMesurement() == null) {
				msg = "";
			} else {

				msg = billofLading.getMesurement();
			}
			nest10.addCell(new Paragraph("  " + msg, tableFont));
			nest10.addCell(new Paragraph("  "));
			if (billofLading.getTempControl() == null) {
				temp = " ";
			} else {

				temp = billofLading.getTempControl();
			}
			nest10.addCell(new Paragraph(" Total: \n    " + billofLading.getTempControl(), tableFont));
			nest10.addCell(new Paragraph(" Temperature control Instructions:\n " + temp, tableFont));
			nest10.addCell(new Paragraph("  "));
			nest10.addCell(new Paragraph("  "));
			PdfPCell cell24 = new PdfPCell(nest10);
			cell24.setPadding(0f);

			pdfPTableg.addCell(cell24);
			String conleft = "\n The term 'carriage by sea' by definition being	transport goods, merchandise or their packing inclusive of "
					+ "containers and any type between one port and another port, the	carrier is not and shall not be responsible for \n\n"
					+ "  a) Any damage occasioned to the goods arising out of or in relation	to the loading of containers on or of the vessel and/or\n\n"
					+ "  b) Any damage containers before the loading and after the unloading of the said containers from the vessel;\n\n"
					+ "  c) Any damage caused to containers on board the vessel by other containers in the course of loading or unloading of those other"
					+ "     containers on board the vessel by stevedores;and/or\n\n "
					+ "  d) Any damage caused to containers prior to the loading and	subsequent to the unloading of other containers arising out of the"
					+ "     vessels ancillary equipment(or any part there of)coming into contact with the said containers lying on the quayside should \n\n"
					+ "  e) Any mis-information on the Import General Manifest and re-export of import containers and where appropriate to fumish guarantees to the carrier's agent if these are breached.\n";

			String conleft2 = "RECEIVED on board vessel at port of receipt named herein the container  as enumerated below apparent good	order and condition	unless otherwise stated (weight,measure,brand contents,quality"
					+ " and value unknown).to be transported	as provided herein for delivery alongside at mentioned port of discharge (for as\n "
					+ " near to as the vessel may safety get)subject always to the exceptions,limitations condition and liberties mentioned on this and the reverse side here of ,which are	mutually agreed upon by	acceptance of this Bill of Lading in witness where of the stated "
					+ " number of original Bill of Lading all of this tenor and date have been signed,one of which being accomplished the other(s) to stand void.\n\n	Place and date of issue   DUBAI  \n	Signed on behalf of the Carrier: \n\n by\n  As"
					+ " Agents\n";
			float[] s = { 0.57f, 0.38f };
			PdfPTable pdflast = new PdfPTable(s);
			PdfPCell cell245 = new PdfPCell(new Paragraph(conleft, tablesmall));
			cell245.setFixedHeight(200f);
			// int h=Element.ALIGN_JUSTIFIED_ALL;
			// cell245.setHorizontalAlignment(h);
			pdflast.addCell(cell245);

			cell245 = new PdfPCell(new Paragraph("\n" + conleft2, tablesmall));
			// cell245.setHorizontalAlignment(h);
			cell245.setFixedHeight(200f);
			pdflast.addCell(cell245);
			PdfPCell cell24l = new PdfPCell(pdflast);
			cell24l.setPadding(0f);
			pdfPTableg.addCell(cell24l);

			pdfPTableg.setWidthPercentage(90f);

			document.add(pdfPTableg);
			document.add(new Paragraph(
					"\n              ***This is a Computer Generated BL and does not requires signature and seal*****                                                                               Page 1 of 2",
					tableFont));

		} catch (DocumentException de) {
			System.err.println(de.getMessage());
			de.printStackTrace();
		}
		return document;

	}
	
	
	
	private Document generatedcontainerdoc2(Document document, List contr_slotmsg_list) throws DocumentException {
		PdfPCell cell;
		int valigment = Element.ALIGN_MIDDLE;
		int haligment = Element.ALIGN_CENTER;
		Font tableFont = FontFactory.getFont("Helvetica", 7, Font.NORMAL, Color.black);
		Font heading = FontFactory.getFont("Helvetica", 9, Font.BOLD, Color.black);

		float[] widths = { 0.06f, 0.10f, 0.10f, 0.06f, 0.06f, 0.08f, 0.12f, 0.08f, 0.08f, 0.08f, 0.07f, 0.09f, 0.08f };
		document.add(new Paragraph("\n"));
		document.add(new Paragraph("\n"));
		PdfPTable container = new PdfPTable(widths);
		container.setWidthPercentage(95f);
		cell = new PdfPCell(new Paragraph("CONTAINERS DETAILS", heading));
		cell.setColspan(13);

		cell.setHorizontalAlignment(haligment);
		container.addCell(cell);
		container.addCell(new Paragraph("S.NO", heading));
		container.addCell(new Paragraph("Voyage", heading));
		container.addCell(new Paragraph("Customer", heading));
		container.addCell(new Paragraph("POL", heading));
		container.addCell(new Paragraph("POD", heading));
		container.addCell(new Paragraph("TYPE", heading));
		container.addCell(new Paragraph("Container No", heading));
		container.addCell(new Paragraph("Size", heading));
		container.addCell(new Paragraph("Weight", heading));
		container.addCell(new Paragraph("IMCO", heading));
		container.addCell(new Paragraph("REFER", heading));
		container.addCell(new Paragraph("Remarks", heading));
		container.addCell(new Paragraph("Slot Loss", heading));
		Iterator itc = contr_slotmsg_list.iterator();
		int s = 1;
		while (itc.hasNext()) {
			SlotMessageDtlBean slotMessageDtl = (SlotMessageDtlBean) itc.next();
			container.addCell(new Paragraph(String.valueOf(s), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getVoyage(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getMloname(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getPol(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getPod(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getContainerType(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getContainerNO(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getSlotsize(), tableFont));
			container.addCell(new Paragraph(String.valueOf(slotMessageDtl.getWeight()), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getImco(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getRefer(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getRemarks(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getSlotloss(), tableFont));
			s++;
		}
		document.add(container);
		return document;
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
	public List<GeneralInvoiceBean> getCustomerListByVoyage(String voyageCode) {
		return objGeneralInvoiceDao.getCustomerListByVoyage(voyageCode);
	}

	@Override
	public String getSailingDate(String sVoyageCode, String sPol, String sCustomer) {
		return objGeneralInvoiceDao.getSailingDate(sVoyageCode,sPol,sCustomer);
	}

	@Override
	public String getSailingDateByBl(String bl) {
		return objGeneralInvoiceDao.getSailingDateByBl(bl);
	}
	
	@Override
	public boolean toVerify(GeneralInvoiceBean objGeneralInvoiceBean) {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.toVerify(objGeneralInvoiceBean);
	}

	@Override
	public GeneralInvoiceBean checkblalreadyexist(String sBlno) {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.checkblalreadyexist(sBlno);
	}

	@Override
	public String getGeneralInvoiceForViewMail(String invoiceNo) {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.getGeneralInvoiceForViewMail(invoiceNo);
	}

	@Override
	public GeneralInvoiceResultBean getVatAccountGeneralInvoice(GeneralInvoiceBean objGeneralInvoiceBean) {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.getVatAccountGeneralInvoice(objGeneralInvoiceBean) ;
	}

	@Override
	public GeneralInvoiceResultBean saveMiscInvoice(GeneralInvoiceBean objGeneralInvoiceBean) throws Exception {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.saveMiscInvoice(objGeneralInvoiceBean);
	}

	@Override
	public List<GeneralInvoiceBean> MiscInvoicelist(int limit, int offset, String formCode, String userId) throws Exception {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.MiscInvoiceList(limit, offset, formCode, userId);
	}

	@Override
	public PrintGeneralInvoiceBean MiscInvoiceForView(String invoiceNo) {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.MiscInvoiceForView(invoiceNo);
	}
	
	@Override
	public GeneralInvoiceBean editMiscInvoice(String generalInvoiceNo) {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.editMiscInvoice(generalInvoiceNo);
	}

	@Override
	public boolean updateMiscInvoice(GeneralInvoiceBean objGeneralInvoiceBean) throws Exception {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.updateMiscInvoice(objGeneralInvoiceBean);
	}
	
	@Override
	public List<GeneralInvoiceBean> getAccountHeadListRevenue() {
		return objGeneralInvoiceDao.getAccountHeadListRevenue();
	}
	
	@Override
	public String checkMISCPayerForIndiaBankDetails(String invoice) {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.checkMISCPayerForIndiaBankDetails(invoice);
	}
	

	@Override
	public BillOfLaddingBean printBLGI(String invoice, String billtype) throws Exception {
		return objGeneralInvoiceDao.printBLGI(invoice, billtype);
	}
	
	@Override
	public BillOfLaddingBean printBLGIPreview(String invoice, String billtype) throws Exception {
		return objGeneralInvoiceDao.printBLGIPreview(invoice, billtype);
	}
	
	@Override
	public List<GeneralInvoiceBean> searchInvoiceDtl(GeneralInvoiceBean invoiceBean, String userId) {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.searchInvoiceDtl(invoiceBean,userId);
	}

	

	@Override
	public List<GeneralInvoiceBean> getInvoiceReport(GeneralInvoiceBean invoiceBean) {
		// TODO Auto-generated method stub
		return objGeneralInvoiceDao.getInvoiceReport(invoiceBean);
	}

	@Override
	public List<GeneralInvoiceBean> getpayerList() throws Exception {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public String generategeneralinvoicePDF(PrintGeneralInvoiceBean objGeneralInvoiceBean, String path, boolean chkvoyage) {
		
       Properties pr = System.getProperties();
//		ServletContext context = request.getServletContext();
		String sFinalOutputPath = "";
		List contr_slotmsg_list = new ArrayList();
		BillOfLaddingBean billofLading = new BillOfLaddingBean();
		BillOfLaddingResultBean objPortMasterbean = new BillOfLaddingResultBean();


		
		if(objGeneralInvoiceBean.getInvoiceNo().contains("SIGI")){
			
			if(objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("Y")){	
				contr_slotmsg_list=objGeneralInvoiceBean.getSlotMsgContainerList();
				try {
					billofLading = objGeneralInvoiceDao.printBLGI(objGeneralInvoiceBean.getInvoiceNo(), "BL");
					
				} catch (CustomException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}else if(objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("N")){	
				contr_slotmsg_list=objGeneralInvoiceBean.getStackUsageContList();
			}
		}
		else {
			if(objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("Y")){	
				contr_slotmsg_list=objGeneralInvoiceBean.getSlotMsgContainerList();
			}else if(objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("N")){	
				contr_slotmsg_list=objGeneralInvoiceBean.getStackUsageContList();
			}
			
		}
	//	contr_slotmsg_list = objGeneralInvoiceDao.getSlotDetail(objGeneralInvoiceBean.getVoyage(), objGeneralInvoiceBean.getMloCode(),
		//		objGeneralInvoiceBean.getPol(), objGeneralInvoiceBean.getPod(), objGeneralInvoiceBean.getInvoiceNo());

		path = path + objGeneralInvoiceBean.getMloCode().trim() + "/";
		//path = "/home/paragon-anandan/Downloads/Anandh/2017/Ginvoice/";
		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		Document document = new Document(PageSize.A4, 2, 2, 2, 2);
		com.lowagie.text.Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
		try {
			// step 2:
			// we create a writer that listens to the document
			// and directs a PDF-stream to a file
			PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(path + objGeneralInvoiceBean.getInvoiceNo() + ".pdf"));
			// step 3: we open the document
			System.out.println("Gi serv path2=" + path + objGeneralInvoiceBean.getInvoiceNo() + ".pdf");
			sFinalOutputPath = path + objGeneralInvoiceBean.getInvoiceNo() + ".pdf";
			document.open();
			
			String payerForIndiaBankDetails = checkPayerForIndiaBankDetails(objGeneralInvoiceBean.getInvoiceNo());
			//objGeneralInvoiceBean.setPayerPaymentCenter(payerForIndiaBankDetails);
			
			
			//String path2 ="/home/sathya/workspace/FeederTech_New_WS/3042015/feedertech_new/webapp/";
		String path2 = ConfigurationProps.invoiceFilesPath;

			//String path2="/home/sathya/raghavan/Feeder/mail/";
			/// Added -- BL details in Mail like Freight Invoice //////
			
//			BillOfLaddingBean billofLading = new BillOfLaddingBean();
//			boolean bl_realted_flag = false;
			 
//			bl_realted_flag = invoicedao.checkbLRelated_payer(objGeneralInvoiceBean.getAccountHeadCode());
//
//			if (bl_realted_flag) {
//
//			}
//			try {
//				billofLading = objGeneralInvoiceDao.printBLGI(objGeneralInvoiceBean.getInvoiceNo(), "BL");
//			
//			} catch (CustomException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}

		String imgPath = "https://80.227.247.14:8041/MARSALINER";
		InvoiceIssuerProfile issuerProfile = getGeneralInvoiceIssuerProfile(objGeneralInvoiceBean.getInvoiceNo(), false);
		boolean express = ExpressLetterhead.isExpress(issuerProfile);
			if (express) {
				addExpressLetterhead(document);
			} else if ("C0001".equals(objGeneralInvoiceBean.getCompanyCode()) || "C0029".equals(objGeneralInvoiceBean.getCompanyCode())) {
				//String logoImage ="E:/GLOBAL_FEEDER/MARSALINER/webapp/MARSALINER/img/marsalogo.png";
				String logoImage= imgPath+"/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("C0007".equals(objGeneralInvoiceBean.getCompanyCode())) {
				String logoImage= imgPath+"/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("DUBAI".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage= imgPath+"/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "gfs_logo_new.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("MUMBAI".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage= imgPath+"/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("SINGAPORE".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage= imgPath+"/MARSALINER/img/marsalogo.png";
//				String logoImage= imgPath+"/MARSALINER/img/gfs_logo_singapore.png";
				//String logoImage= imgPath+"/MARSALINER/img/gfs_logo_sin_replace.jpg";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "gfs_logo_sin_replace.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
																	// 60);
				document.add(jpg);

			} else if ("AMERICA".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage= imgPath+"/MARSALINER/img/America_logo.jpg";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "America_logo.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			}

			Font font1 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8);
			PdfPTable table = new PdfPTable(1);
			table.getDefaultCell().setBorder(0);
			table.setWidthPercentage(90f);
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			try {
				objGeneralInvoiceBean.setCcgServiceCheck(objGeneralInvoiceDao.checkCCGService(objGeneralInvoiceBean.getInvoiceNo()));
				objGeneralInvoiceBean.setSigiinvoice(objGeneralInvoiceDao.sigiService(objGeneralInvoiceBean.getInvoiceNo()));
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			if (express) {
				if ("Y".equals(objGeneralInvoiceBean.getCheckVATDate())) {
					table.addCell(new Paragraph("VAT Reg. No. : TRN" + issuerProfile.getTaxRegistrationNo()));
				}
			} else if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode()) || "C0028".equals(objGeneralInvoiceBean.getCompanyCode()) || objGeneralInvoiceBean.isCcgServiceCheck() || objGeneralInvoiceBean.getInvoiceNo().contains("SIGI")) {
				table.addCell(new Paragraph("GST Reg NO :  \n", font1));
			} else if (objGeneralInvoiceBean.isCcgServiceCheck()) {
				table.addCell(new Paragraph("GST Reg NO :  \n", font1));
			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else if ("C0001".equals(objGeneralInvoiceBean.getCompanyCode()) && objGeneralInvoiceBean.getCheckVATDate().equals("Y")) {
				table.addCell(new Paragraph("VAT Reg. No. : TRN100441908900003"));
			} else if ("C0029".equals(objGeneralInvoiceBean.getCompanyCode()) || "C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("SST Reg. No. : B10-2403-32000600")); 
				
			}
			
			else {
				table.addCell("\n");
			}

			if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else if ("C0001".equals(objGeneralInvoiceBean.getCompanyCode()) && objGeneralInvoiceBean.getCheckVATDate().equals("Y")) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else {
				table.addCell(new Paragraph("INVOICE \n", font8));
			}

			table.addCell("");

			float[] widths = {0.45f, 0.05f, 0.45f };
			PdfPTable nested1 = new PdfPTable(widths);
			nested1.getDefaultCell().setBorder(0);
			PdfPTable nested11 = new PdfPTable(1);
			// PdfPCell cell = new PdfPCell();
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);
			Font tableFontredbold = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.red);

			PdfPTable nestedadd = new PdfPTable(1);
			nestedadd.getDefaultCell().setBorder(0);

			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getMloName()), tableFont));
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerAddress()), tableFont));
			
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerAddress1()), tableFont));

			nestedadd.addCell(new Paragraph("Tel No :" + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerPhoneNo()), tableFont));
			nestedadd.addCell(new Paragraph("E-mail :" + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerEmail()), tableFont));
			nestedadd.addCell(new Paragraph("VAT Reg. No.:" + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getVatno()), tableFont));
			//
			// Paragraph p = new Paragraph(st.toString(), tableFont);
			// p.setExtraParagraphSpace(0.05f);
			// PdfPCell cell = new PdfPCell(p);

			nested11.addCell(nestedadd);
			nested1.addCell(nested11);
			nested1.addCell("");

			PdfPTable nested2 = new PdfPTable(1);
			PdfPTable nested22 = new PdfPTable(2);
			nested22.getDefaultCell().setBorder(0);
			if(!objGeneralInvoiceBean.getInvoicesub().equals("GSU")){
			nested22.addCell(new Paragraph("Customer", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerName()), tableFont));
			nested22.addCell(new Paragraph("Inv. No", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceNo()), tableFont));
			nested22.addCell(new Paragraph("Inv. Date", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceDate()), tableFont));
			if( chkvoyage==true) {
			if(objGeneralInvoiceBean.getVesselName() != null && !objGeneralInvoiceBean.getVesselName().isEmpty()){
				nested22.addCell(new Paragraph("Vessel", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getVesselName()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()){
				nested22.addCell(new Paragraph("Voyage", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getVoyage()), tableFont));
			}
			}
			
			if(objGeneralInvoiceBean.getExvoyage() != null && !objGeneralInvoiceBean.getExvoyage().isEmpty()){
				nested22.addCell(new Paragraph("Ex Voyage", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getExvoyage()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()){
				nested22.addCell(new Paragraph("Pol", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getPol()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()){
				nested22.addCell(new Paragraph("Pod", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getPod()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()){
				nested22.addCell(new Paragraph("Sailing Date", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getSailingDate()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()){
				nested22.addCell(new Paragraph("BL No", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getBl()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getWo_no()  != null && !objGeneralInvoiceBean.getWo_no().isEmpty()){
				nested22.addCell(new Paragraph("WO No", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getWo_no()), tableFont));
			}

			nested22.addCell(new Paragraph(" "));
			nested22.addCell(new Paragraph(" "));

			nested22.addCell(new Paragraph(" "));
			
			}else if(objGeneralInvoiceBean.getInvoicesub().equals("GSU")){
				nested22.addCell(new Paragraph("Customer", tableFont));
				nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerName()), tableFont));
				nested22.addCell(new Paragraph("Inv. No", tableFont));
				nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceNo()), tableFont));
				nested22.addCell(new Paragraph("Inv. Date", tableFont));
				nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceDate()), tableFont));
				 
					nested22.addCell(new Paragraph("BL No", tableFont));
					nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getBl()), tableFont));
			 
				 
				 
					nested22.addCell(new Paragraph("Ex Voyage", tableFont));
					nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getExvoyage()), tableFont));
				 
				 
				
				
					nested22.addCell(new Paragraph("Loading Vessel", tableFont));
					nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getVesselName()), tableFont));				
				
				 
					nested22.addCell(new Paragraph("Loading Voyage", tableFont));
					nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getLoadvoyage()), tableFont));
				  
				
				 
					nested22.addCell(new Paragraph("Sailing Date", tableFont));
					nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getSailingDate()), tableFont));
				  
				nested22.addCell(new Paragraph(" "));
				nested22.addCell(new Paragraph(" "));

				nested22.addCell(new Paragraph(" "));
				
				}

			nested2.addCell(nested22);
			nested1.addCell(nested2);
			table.addCell(nested1);
			table.addCell("");
			float[] width2 = { 0.7f, 0.15f, 0.15f };
			float[] width1 = { 0.5f, 0.1f, 0.1f,0.1f,0.1f,0.1f };
			PdfPTable nested3 = new PdfPTable(width2);
			if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){
				nested3 = new PdfPTable(width1);
			}
			nested3.addCell(new Paragraph("Description	of Charges", tableFont));
			if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){
				nested3.addCell(new Paragraph("VAT ( % )", tableFont));
				nested3.addCell(new Paragraph("VAT BC Amount-"+objGeneralInvoiceBean.getCompanyCurrency(), tableFont));
				nested3.addCell(new Paragraph("VAT TC Amount-" +objGeneralInvoiceBean.getCurrencyName(), tableFont));
			}
			nested3.addCell(new Paragraph("BC Amount-"+objGeneralInvoiceBean.getCompanyCurrency(), tableFont));
			nested3.addCell(new Paragraph("TC Amount-" +objGeneralInvoiceBean.getCurrencyName(), tableFont));
			PdfPCell cell2;

			List<GeneralInvoiceDetailBean> alDetailList = objGeneralInvoiceBean.getGiDtl();
			Iterator<GeneralInvoiceDetailBean> it = alDetailList.iterator();
			StringBuffer std = new StringBuffer();
			while (it.hasNext()) {
				GeneralInvoiceDetailBean invoice0 = it.next();
				String acchead = invoice0.getAccountHeadName();

				int slno = invoice0.getSlNo();

				if (slno == 1) {
					std.append(  objGeneralInvoiceBean.getSubject() + " ");
					std.append("\n");

				} // serial num not empty
				if (slno == 1) {
					std.append("\n");
				}
				

				std.append("\n" + invoice0.getAccountHeadName() + " ");
				// acchead not empty

				std.append("\n " + invoice0.getNarration() + "\n");
				
				if(chkvoyage==true) {
			
//				if(objGeneralInvoiceBean.getVesselName().isEmpty()){
					std.append("Vessel:" + invoice0.getVesselName() + "\t");
//				}
				
//				if(objGeneralInvoiceBean.getVoyage().isEmpty()){
					std.append("Voyage:" + invoice0.getVoyageCode() + "\n");
				
//			}
			
				}

			} // while close
			cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));
           //commented by Harsha
			//cell2.setFixedHeight(270f);

			nested3.addCell(cell2);
			StringBuffer std1 = new StringBuffer();
			if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){
				it = alDetailList.iterator();		
					 
					while (it.hasNext()) {
						GeneralInvoiceDetailBean invoice1 = it.next();

						String acchead = invoice1.getAccountHeadName();
						int slno = invoice1.getSlNo();

						if (slno == 1) {
							std1.append("\n");

						} // serial num not empty

						// acchead not empty
						std1.append("\n\n ");
						if(objGeneralInvoiceBean.getVesselName().isEmpty() && objGeneralInvoiceBean.getVoyage().isEmpty()){
							std1.append("\n ");
						}

						 
						std1.append(invoice1.getVattype());
						std1.append("\n ");

					}
				System.out.println(std1.toString());
				cell2 = new PdfPCell(new Paragraph(std1.toString(), tablenormal));
				//commented by Harsha
				//cell2.setFixedHeight(270f);

				nested3.addCell(cell2);
			}
		
			StringBuffer stamt = new StringBuffer();
			Iterator<GeneralInvoiceDetailBean> its = alDetailList.iterator();
			while (its.hasNext()) {
				GeneralInvoiceDetailBean invoice1 = its.next();

				String acchead = invoice1.getAccountHeadName();
				int slno = invoice1.getSlNo();

				if (slno == 1) {
					stamt.append("\n");

				} // serial num not empty

				// acchead not empty
				stamt.append("\n\n ");
				if(objGeneralInvoiceBean.getVesselName().isEmpty() && objGeneralInvoiceBean.getVoyage().isEmpty()){
					stamt.append("\n ");
				}

				 
				stamt.append(invoice1.getBcAmount());
				stamt.append("\n ");

			} // while close
		StringBuffer stamt2 = new StringBuffer();
		StringBuffer stamt3 = new StringBuffer();

		if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){

			  its = alDetailList.iterator();
			while (its.hasNext()) {
				GeneralInvoiceDetailBean invoice1 = its.next();

				String acchead = invoice1.getAccountHeadName();
				int slno = invoice1.getSlNo();

				if (slno == 1) {
					stamt2.append("\n");

				} // serial num not empty

				// acchead not empty
				stamt2.append("\n\n ");
				if(objGeneralInvoiceBean.getVesselName().isEmpty() && objGeneralInvoiceBean.getVoyage().isEmpty()){
					stamt2.append("\n ");
				}
				
				stamt2.append(invoice1.getVatbcamount());
				stamt2.append("\n ");

			 
			}
			 
			  its = alDetailList.iterator();
			  while (its.hasNext()) {
			GeneralInvoiceDetailBean invoice1 = its.next();

			String acchead = invoice1.getAccountHeadName();
			int slno = invoice1.getSlNo();

			if (slno == 1) {
				stamt3.append("\n");

			} // serial num not empty

			// acchead not empty
			stamt3.append("\n\n ");
			if(objGeneralInvoiceBean.getVesselName().isEmpty() && objGeneralInvoiceBean.getVoyage().isEmpty()){
				stamt3.append("\n ");
			}
			
			stamt3.append(invoice1.getVattcamount());
			stamt3.append("\n ");

			  }
		
		
		}
	
		
			StringBuffer stamtl = new StringBuffer();
			Iterator<GeneralInvoiceDetailBean> it2 = alDetailList.iterator();
			while (it2.hasNext()) {
				DecimalFormat df = new DecimalFormat("#.##");
				df.setRoundingMode(RoundingMode.CEILING);
				
				GeneralInvoiceDetailBean invoice2 = it2.next();

				String acchead = invoice2.getAccountHeadName();
				int slno = invoice2.getSlNo();
				// String pol = invoice2.getPol();
				if (slno == 1) {
					stamtl.append("\n");

				}

				stamtl.append("\n\n");

				if(objGeneralInvoiceBean.getVesselName().isEmpty() && objGeneralInvoiceBean.getVoyage().isEmpty()){
					stamtl.append("\n ");
				}
				
				stamtl.append(df.format(invoice2.getTcAmount()));
				stamtl.append("\n");

			} 
			// while close
			int ks = Element.ALIGN_RIGHT;
			
			
			if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){
				cell2 = new PdfPCell(new Paragraph(stamt2.toString(), tablenormal));
				//commented by Harsha
				//cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(stamt3.toString(), tablenormal));
				//commented by Harsha
				//cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
			}
			
			DecimalFormat df = new DecimalFormat("#.##");
			df.setRoundingMode(RoundingMode.CEILING);
			
			
			cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
			//commented by Harsha
			//cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
			//commented by Harsha
			//cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			 if (objGeneralInvoiceBean.getVattypeNew().contains("SST0") && objGeneralInvoiceBean.getVattypeNew()!=null) {
					nested3.addCell(new Paragraph("Zero Rated SST @ 0% : " + " " + "           ", tableFont));
					cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
				}
				 else if(objGeneralInvoiceBean.getVattypeNew().contains("SST6") && objGeneralInvoiceBean.getVattypeNew()!=null){
					 nested3.addCell(new Paragraph("Zero Rated SST @ 6% : " + " " + "           ", tableFont));
						cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
				 }
			else if (objGeneralInvoiceBean.getInvoiceNo().contains("SIGI")) {
					nested3.addCell(new Paragraph("Zero Rated GST @ 0%        : " + " " + "           ", tableFont));
					cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
					cell2.setHorizontalAlignment(ks);

					nested3.addCell(cell2);

					/*nested3.addCell(new Paragraph("Total After GST       : " + "           ", tableFont));

					cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
					cell2.setHorizontalAlignment(ks);

					nested3.addCell(cell2);*/

				}
			nested3.addCell(new Paragraph(
					"Exchange Rate         : " + objGeneralInvoiceBean.getExchangeRate() + "                     Total",
					tableFont));
			if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){
				cell2 = new PdfPCell(new Paragraph("", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotvatbcamount()), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotvattcamount()), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
			}
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nested3.addCell(cell2);
			
			
			if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){
			
			nested3.addCell(new Paragraph(
					"Total VAT          ",
					tableFont));
			
				cell2 = new PdfPCell(new Paragraph("", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(""), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(""), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
			
			
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotvatbcamount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotvattcamount()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nested3.addCell(cell2);
			

			
			nested3.addCell(new Paragraph(
					"Total Amount          ",
					tableFont));
			
				cell2 = new PdfPCell(new Paragraph("", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(""), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(""), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
			
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nested3.addCell(cell2);
			
			}
			if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode())) {

				nested3.addCell(new Paragraph("Zero Rated GST@zero       : " + " " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

				nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				nested3.addCell(new Paragraph("Zero Rated GST@ 6%  : " + " " + "           ", tableFont));
				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

				nested3.addCell(new Paragraph("Total After GST       : " + "           ", tableFont));

				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

			}
			
			
			table.addCell(nested3);
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(
					objGeneralInvoiceBean.getTotalBCAmountInWords() + " \n" + objGeneralInvoiceBean.getTotalTCAmountInWords() + " \n", tablenormal));

			table.addCell("\n");
			
			if ("C0028".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(getCell(new Paragraph("For MARSALINER SHIPPING PTE LTD ", tableFont), PdfPCell.ALIGN_RIGHT));
				table.addCell(getCell(new Paragraph(objGeneralInvoiceBean.getInvoiceCreatedUser(), tableFont), PdfPCell.ALIGN_RIGHT));
				
			}
			table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
			
			if(objGeneralInvoiceBean.isSigiinvoice()==true){
			table.addCell("\n");
			table.addCell(new Paragraph("Net receipt as per invoice amount, all bank charges to be borne by the payer.", tableFont));
			}
		//	table.addCell("\n");
			Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

			// Paragraph pk=new Paragraph("Bank Details", fontk);
			
			
			
			if (!objGeneralInvoiceBean.getLocation().equals("MALAYSIA") && !objGeneralInvoiceBean.getInvoiceNo().contains("MAGI")) {

				table.addCell(new Paragraph("Bank Details : ", fontk));
			} else {
				table.addCell(new Paragraph("Bank Details :", fontk));
			}
			
			//table.addCell("\n");
			//float[] width3 = { 0.7f, 0.15f, 0.15f  };
		//	int haligment32 = Element.ALIGN_CENTER;
			
			
			
			//nested4.setHorizontalAlignment(haligment32);

			PdfPCell cell11;
			PdfPCell cell12;
			PdfPCell cell13;
			PdfPCell cell14;
			PdfPCell cell15;

			PdfPCell cell16;

			PdfPCell cell17;
			PdfPCell cell18;

			PdfPCell cell19;

			PdfPCell cell10;


			


			
			
			PdfPTable nested41 = new PdfPTable(1);
			// PdfPTable nested412 = new PdfPTable(2);
			PdfPTable nested42 = new PdfPTable(1);
			nested42.getDefaultCell().setBorder(0);
			StringBuffer st1 = new StringBuffer();
			StringBuffer st3 = new StringBuffer();
			StringBuffer st5 = new StringBuffer();

			
		if (express) {
			// Express bills into its own account, whatever the payer or location.
			table.addCell(expressBankTable(issuerProfile, tableFont, tablenormal));
		} else if ("C0016".equalsIgnoreCase(payerForIndiaBankDetails)) {
				
				float[] widthdubai = {0.30f, 0.35f};
				
				PdfPTable nested4 = new PdfPTable(widthdubai);
				nested4.addCell(new Paragraph("Beneficiary Name:", tablenormal));
				nested4.addCell(new Paragraph("", tablenormal));
				
				cell10 = new PdfPCell(new Paragraph("Beneficiary address:\n\n ", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);

				cell10 = new PdfPCell(new Paragraph("", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);
				
				cell12 = new PdfPCell(new Paragraph("Bank Name:\n\n ", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell11 = new PdfPCell(new Paragraph("Bank Address:\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				
				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				
//				cell13 = new PdfPCell(new Paragraph("Beneficiary Name:\n\n ", tablenormal));
//				cell13.setFixedHeight(10f);
//				nested4.addCell(cell13);
//				
//				cell14 = new PdfPCell(new Paragraph("", tablenormal));
//				cell14.setFixedHeight(10f);
//				nested4.addCell(cell14);
				
				cell15 = new PdfPCell(new Paragraph("Bank Account:\n\n ", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				
				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				
				cell17 = new PdfPCell(new Paragraph("Currency:\n\n ", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				
				cell18 = new PdfPCell(new Paragraph("IDR\n\n ", tablenormal));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				
				cell19 = new PdfPCell(new Paragraph("Swift Code:\n\n ", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				
				cell10 = new PdfPCell(new Paragraph("", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				
				table.addCell(nested4);
				
			} else if("C0004".equalsIgnoreCase(payerForIndiaBankDetails)){
				//MALAYSIA
				if((objGeneralInvoiceBean.getServiceName().equalsIgnoreCase("WEX"))){
					st1.append("");
					st1.append("");
					st1.append("");
					st1.append("");
				}
				else{
				/*	st1.append("");
					st1.append("");
					st1.append("");
					st1.append("");
					st1.append(" \n");
					st1.append(" For MYR Remittance\n");
					st1.append("");
					st1.append("");
					st1.append("");
					*/
					
					float[] widthdubai = {0.30f, 0.35f, 0.35f };
					PdfPTable nested4 = new PdfPTable(widthdubai);
					nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
					nested4.addCell(new Paragraph("", tableFont));
			        nested4.addCell(new Paragraph("", tableFont));
					
					cell11 = new PdfPCell(new Paragraph("Bank Name\n\n " , tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
							
					cell11 = new PdfPCell(new Paragraph("" , tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
									
					cell11 = new PdfPCell(new Paragraph("", tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("Bank Address\n\n " , tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("", tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("" , tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
										
				    cell13 = new PdfPCell(new Paragraph("Swift Code\n\n " , tablenormal));
				    cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
					
					cell13 = new PdfPCell(new Paragraph("", tablenormal));
					cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
					
					cell13 = new PdfPCell(new Paragraph("" , tablenormal));
					cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
													
					cell14 = new PdfPCell(new Paragraph("For MYR Remittance:\n\n " , tableFont));
					cell14.setFixedHeight(10f);
			        nested4.addCell(cell14);
			        cell14.setHorizontalAlignment(ks);

			        cell14 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
			        cell14.setFixedHeight(10f);
					nested4.addCell(cell14);
					cell14.setHorizontalAlignment(ks);
					
					cell14 = new PdfPCell(new Paragraph("  \n\n " , tablenormal));
					cell14.setFixedHeight(10f);
					nested4.addCell(cell14);
					cell14.setHorizontalAlignment(ks);

				    cell15 = new PdfPCell(new Paragraph("MYR Account Number\n\n ",  tablenormal));
				    cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);

					cell15 = new PdfPCell(new Paragraph("" , tablenormal));
					cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);
					
					cell15 = new PdfPCell(new Paragraph("" , tablenormal));
					cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);
					
					cell16 = new PdfPCell(new Paragraph("Beneficiary Address \n\n " , tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks);
																									
					cell16= new PdfPCell(new Paragraph("" , tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks);

					cell16 = new PdfPCell(new Paragraph("",  tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks); 

					cell17 = new PdfPCell(new Paragraph("" , tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
					cell17.setHorizontalAlignment(ks);
																									
					cell17= new PdfPCell(new Paragraph("" , tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
				    cell17.setHorizontalAlignment(ks);

				    cell17 = new PdfPCell(new Paragraph("",  tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
					cell17.setHorizontalAlignment(ks);
								 					
					cell18= new PdfPCell(new Paragraph("For USD Remittance\n\n " , tablenormal));
					cell18.setFixedHeight(10f);
				    nested4.addCell(cell18);
				    cell18.setHorizontalAlignment(ks);
																				
				    cell18 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
				    cell18.setFixedHeight(10f);
					nested4.addCell(cell18);
					cell18.setHorizontalAlignment(ks);
				    
					cell18 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
					cell18.setFixedHeight(10f);
					nested4.addCell(cell18);
					cell18.setHorizontalAlignment(ks);

					cell19 = new PdfPCell(new Paragraph("USD Account Number\n\n ", tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);
					
					cell19 = new PdfPCell(new Paragraph("" , tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);

					cell19 = new PdfPCell(new Paragraph("" , tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);
					table.addCell(nested4);
					
					
				}
			}
				

			
			else if (objGeneralInvoiceBean.getCurrencyName().equals("EUR")) {
				
				float[] widthdubai = { 0.30f, 0.35f};
				PdfPTable nested4 = new PdfPTable(widthdubai);
				nested4.addCell(new Paragraph("", tableFont));
				nested4.addCell(new Paragraph("IBAN is mandatory while remitting in UAE" , tableFont));
				
				
				cell11 = new PdfPCell(new Paragraph("Bank Name:\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				cell11 = new PdfPCell(new Paragraph("Branch Name:\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				cell11 = new PdfPCell(new Paragraph("SWIFT CODE:\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				cell11 = new PdfPCell(new Paragraph("IBAN NUMBER EUR:\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				cell11 = new PdfPCell(new Paragraph("ACCOUNT NUMBER EUR:\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				cell11 = new PdfPCell(new Paragraph("ACCOUNT NAME:\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("MARSALINER OCEAN SHIPPING LLC\\n\\n", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				cell11 = new PdfPCell(new Paragraph("BENEFICIARY ADDRESS:\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("BUILDING NO.4, THIRD FLOOR, BAY SQUARE, BUSINESS BAY, DUBAI UAE\n\n", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				
				cell11 = new PdfPCell(new Paragraph("", tableFont));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("\n\n", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				
				cell11 = new PdfPCell(new Paragraph("COMPANY NAME\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("Marsa Liner Shipping LLC\n\n", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				
				
				cell11 = new PdfPCell(new Paragraph("CURRENCY\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("EUR\n\n", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				
				
				cell11 = new PdfPCell(new Paragraph("ACCOUNT NUMBERS\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				
				cell11 = new PdfPCell(new Paragraph("IBAN NUMBERS	\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				
				cell11 = new PdfPCell(new Paragraph("BANK\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				
				cell11 = new PdfPCell(new Paragraph("BRANCH\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				
				cell11 = new PdfPCell(new Paragraph(" SWIFT CODE\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				
				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				
				cell11 = new PdfPCell(new Paragraph("BENEFICIARY ADDRESS\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("BUILDING NO.4, THIRD FLOOR, BAY SQUARE, BUSINESS BAY, DUBAI UAE\n\n", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				
				cell11 = new PdfPCell(new Paragraph("CUSTOMER ID\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				table.addCell(nested4);
				
			}
				
				
			
				
			else if ("C0015".equalsIgnoreCase(payerForIndiaBankDetails)){
//				//SERVICE HUB

					
					if (("C0001".equalsIgnoreCase(objGeneralInvoiceBean.getCompanyCode()))
						|| ("C0002".equalsIgnoreCase(objGeneralInvoiceBean.getCompanyCode()))) {
						float[] widthdubai = {0.30f, 0.35f,0.35f};
						PdfPTable nested4 = new PdfPTable(widthdubai);
						nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
						nested4.addCell(new Paragraph("Marsa Liner Shipping LLC", tableFont));
				        nested4.addCell(new Paragraph("", tableFont));
						
						cell11 = new PdfPCell(new Paragraph("Bank Name\n\n " , tablenormal));
						cell11.setFixedHeight(10f);
						nested4.addCell(cell11);
						cell11.setHorizontalAlignment(ks);
								
						cell11 = new PdfPCell(new Paragraph("" , tablenormal));
						cell11.setFixedHeight(10f);
						nested4.addCell(cell11);
						cell11.setHorizontalAlignment(ks);
										
						cell11 = new PdfPCell(new Paragraph(""+ "\n\n ", tablenormal));
								
						cell11.setFixedHeight(10f);
						nested4.addCell(cell11);
						cell11.setHorizontalAlignment(ks);
											
					    cell12 = new PdfPCell(new Paragraph("Swift Code\n\n " , tablenormal));
						cell12.setFixedHeight(10f);
						nested4.addCell(cell12);
						cell12.setHorizontalAlignment(ks);
						
						cell12 = new PdfPCell(new Paragraph("", tablenormal));
						cell12.setFixedHeight(10f);
						nested4.addCell(cell12);
						cell12.setHorizontalAlignment(ks);
						
						cell12 = new PdfPCell(new Paragraph("" , tablenormal));
						cell12.setFixedHeight(10f);
						nested4.addCell(cell12);
						cell12.setHorizontalAlignment(ks);
														

														
														
						cell13 = new PdfPCell(new Paragraph("For USD Remittance:\n\n " , tableFont));
						cell13.setFixedHeight(10f);
				        nested4.addCell(cell13);
					    cell13.setHorizontalAlignment(ks);
															
									

						cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
						cell13.setFixedHeight(10f);
						nested4.addCell(cell13);
						cell13.setHorizontalAlignment(ks);
						
						cell13 = new PdfPCell(new Paragraph("  \n\n " , tablenormal));
						cell13.setFixedHeight(10f);
						nested4.addCell(cell13);
						cell13.setHorizontalAlignment(ks);
																	
														

					    cell14 = new PdfPCell(new Paragraph("USD Account Number\n\n ",  tablenormal));
						cell14.setFixedHeight(10f);
						nested4.addCell(cell14);
						cell14.setHorizontalAlignment(ks);
																		
												

					    cell14 = new PdfPCell(new Paragraph("" , tablenormal));
						cell14.setFixedHeight(10f);
						nested4.addCell(cell14);
						cell14.setHorizontalAlignment(ks);
						
						cell14 = new PdfPCell(new Paragraph("" , tablenormal));
						cell14.setFixedHeight(10f);
						nested4.addCell(cell14);
						cell14.setHorizontalAlignment(ks);
																				
														
						cell15= new PdfPCell(new Paragraph("IBAN Number (USD A/c)\n\n " , tablenormal));
					    cell15.setFixedHeight(10f);
					    nested4.addCell(cell15);
						cell15.setHorizontalAlignment(ks);
																					
															

						cell15 = new PdfPCell(new Paragraph("", tablenormal));
						cell15.setFixedHeight(10f);
						nested4.addCell(cell15);
						cell15.setHorizontalAlignment(ks);
						
						cell15 = new PdfPCell(new Paragraph(""+ "\n\n " , tablenormal));
								
				        cell15.setFixedHeight(10f);
						nested4.addCell(cell15);
					    cell15.setHorizontalAlignment(ks);
																							
																							
																							
					    cell16= new PdfPCell(new Paragraph("" , tablenormal));
					    cell16.setFixedHeight(10f);
						nested4.addCell(cell16);
					    cell16.setHorizontalAlignment(ks);
																								
																		

						cell16 = new PdfPCell(new Paragraph("" , tablenormal));
						cell16.setFixedHeight(10f);
						nested4.addCell(cell16);
						cell16.setHorizontalAlignment(ks);
						
						cell16 = new PdfPCell(new Paragraph(""+ " \n\n " , tablenormal));
								
						cell16.setFixedHeight(10f);
						nested4.addCell(cell16);
						cell16.setHorizontalAlignment(ks);
																										
						cell17= new PdfPCell(new Paragraph("" , tablenormal));
						cell17.setFixedHeight(10f);
						nested4.addCell(cell17);
					    cell17.setHorizontalAlignment(ks);
																											
																					

					    cell17 = new PdfPCell(new Paragraph("",  tablenormal));
						cell17.setFixedHeight(10f);
						nested4.addCell(cell17);
						cell17.setHorizontalAlignment(ks);
						
						cell17 = new PdfPCell(new Paragraph("" , tablenormal));
						cell17.setFixedHeight(10f);
						nested4.addCell(cell17);
						cell17.setHorizontalAlignment(ks);
																													
																	
														
						cell18= new PdfPCell(new Paragraph("For AED Remittance:\n\n ", tableFont));
						cell18.setFixedHeight(10f);
						nested4.addCell(cell18);
						cell18.setHorizontalAlignment(ks);
																														
																								

						cell18= new PdfPCell(new Paragraph("  \n\n " , tablenormal));
						cell18.setFixedHeight(10f);
						nested4.addCell(cell18);
						cell18.setHorizontalAlignment(ks);
						
						cell18 = new PdfPCell(new Paragraph("  \n\n " , tablenormal));
						cell18.setFixedHeight(10f);
					    nested4.addCell(cell18);
						cell18.setHorizontalAlignment(ks);
																																
						cell19= new PdfPCell(new Paragraph("AED Account Number\n\n " , tablenormal));
						cell19.setFixedHeight(10f);
						nested4.addCell(cell19);
						cell19.setHorizontalAlignment(ks);
																																	
																											

					   cell19= new PdfPCell(new Paragraph("", tablenormal));
					   cell19.setFixedHeight(10f);
					   nested4.addCell(cell19);
					   cell19.setHorizontalAlignment(ks);
					   
					   cell19 = new PdfPCell(new Paragraph("" , tablenormal));
					   cell19.setFixedHeight(10f);
					   nested4.addCell(cell19);
					   cell19.setHorizontalAlignment(ks);
																																			
														
														
														
						cell10= new PdfPCell(new Paragraph("IBAN Number (AED A/c)\n\n ", tablenormal));
					    cell10.setFixedHeight(10f);
						nested4.addCell(cell10);
						cell10.setHorizontalAlignment(ks);
																																				
																														

				       cell10= new PdfPCell(new Paragraph("" , tablenormal));
				       cell10.setFixedHeight(10f);
					   nested4.addCell(cell10);
					   cell10.setHorizontalAlignment(ks);
					   
					   cell10 = new PdfPCell(new Paragraph("" , tablenormal));
					   cell10.setFixedHeight(10f);
					   nested4.addCell(cell10);
					   cell10.setHorizontalAlignment(ks);
																																						
														
					   table.addCell(nested4);	
				}
				else if ("SINGAPORE".equals(objGeneralInvoiceBean.getLocation())) {
					st1.append(" Marsa Liner Shipping LLC \n");
					st1.append("");
					st1.append("");
					st1.append("");
					st1.append("");
					st1.append("");
					st1.append("");
				}
				
			}else if( "C0001".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter()) || (objGeneralInvoiceBean.getLocation().equals("MALAYSIA") && objGeneralInvoiceBean.getInvoiceNo().contains("MAGI")) ){
											
				if(objGeneralInvoiceBean.getLocation().equals("MALAYSIA") && objGeneralInvoiceBean.getInvoiceNo().contains("MAGI")){
					float[] widthdubai = {0.30f, 0.35f, 0.35f };
					PdfPTable nested4 = new PdfPTable(widthdubai);
					nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
					nested4.addCell(new Paragraph("", tableFont));
			        nested4.addCell(new Paragraph("", tableFont));
					
					cell11 = new PdfPCell(new Paragraph("Bank Name\n\n " , tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
							
					cell11 = new PdfPCell(new Paragraph("" , tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
									
					cell11 = new PdfPCell(new Paragraph("", tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("Bank Address\n\n " , tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("", tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("" , tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
										
				    cell13 = new PdfPCell(new Paragraph("Swift Code\n\n " , tablenormal));
				    cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
					
					cell13 = new PdfPCell(new Paragraph("", tablenormal));
					cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
					
					cell13 = new PdfPCell(new Paragraph("" , tablenormal));
					cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
													
					cell14 = new PdfPCell(new Paragraph("For MYR Remittance:\n\n " , tableFont));
					cell14.setFixedHeight(10f);
			        nested4.addCell(cell14);
			        cell14.setHorizontalAlignment(ks);

			        cell14 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
			        cell14.setFixedHeight(10f);
					nested4.addCell(cell14);
					cell14.setHorizontalAlignment(ks);
					
					cell14 = new PdfPCell(new Paragraph("  \n\n " , tablenormal));
					cell14.setFixedHeight(10f);
					nested4.addCell(cell14);
					cell14.setHorizontalAlignment(ks);

				    cell15 = new PdfPCell(new Paragraph("MYR Account Number\n\n ",  tablenormal));
				    cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);

					cell15 = new PdfPCell(new Paragraph("" , tablenormal));
					cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);
					
					cell15 = new PdfPCell(new Paragraph("" , tablenormal));
					cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);
					
					cell16 = new PdfPCell(new Paragraph("Beneficiary Address \n\n " , tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks);
																									
					cell16= new PdfPCell(new Paragraph("" , tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks);

					cell16 = new PdfPCell(new Paragraph("",  tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks); 

					cell17 = new PdfPCell(new Paragraph("" , tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
					cell17.setHorizontalAlignment(ks);
																									
					cell17= new PdfPCell(new Paragraph("" , tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
				    cell17.setHorizontalAlignment(ks);

				    cell17 = new PdfPCell(new Paragraph("",  tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
					cell17.setHorizontalAlignment(ks);
								 					
					cell18= new PdfPCell(new Paragraph("For USD Remittance\n\n " , tablenormal));
					cell18.setFixedHeight(10f);
				    nested4.addCell(cell18);
				    cell18.setHorizontalAlignment(ks);
																				
				    cell18 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
				    cell18.setFixedHeight(10f);
					nested4.addCell(cell18);
					cell18.setHorizontalAlignment(ks);
				    
					cell18 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
					cell18.setFixedHeight(10f);
					nested4.addCell(cell18);
					cell18.setHorizontalAlignment(ks);

					cell19 = new PdfPCell(new Paragraph("USD Account Number\n\n ", tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);
					
					cell19 = new PdfPCell(new Paragraph("" , tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);

					cell19 = new PdfPCell(new Paragraph("" , tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);
					table.addCell(nested4);
				}else{
					//DUBAI	
					float[] widthdubai = {0.30f, 0.35f,0.35f};			
					PdfPTable nested4 = new PdfPTable(widthdubai);
					
					nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
					nested4.addCell(new Paragraph("Marsa Liner Shipping LLC", tableFont));
			        nested4.addCell(new Paragraph("", tableFont));
					
					cell11 = new PdfPCell(new Paragraph("Bank Name\n\n " , tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
							
					cell11 = new PdfPCell(new Paragraph("" , tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
									
//					cell11 = new PdfPCell(new Paragraph(""+ "\n\n ", tablenormal));
//							
//					cell11.setFixedHeight(10f);
//					nested4.addCell(cell11);
//					cell11.setHorizontalAlignment(ks);
					
					
					cell11 = new PdfPCell(new Paragraph(""+ "\n\n ", tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
										
				    cell12 = new PdfPCell(new Paragraph("Swift Code\n\n " , tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("", tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
					
//					cell12 = new PdfPCell(new Paragraph("" , tablenormal));
//					cell12.setFixedHeight(10f);
//					nested4.addCell(cell12);
//					cell12.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("" , tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
													

													
													
					cell13 = new PdfPCell(new Paragraph("For USD Remittance:\n\n " , tableFont));
					cell13.setFixedHeight(10f);
			        nested4.addCell(cell13);
				    cell13.setHorizontalAlignment(ks);
														
								

					cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
					cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
					
					cell13 = new PdfPCell(new Paragraph(" \n\n " , tablenormal));
					cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
																
													

				    cell14 = new PdfPCell(new Paragraph("USD Account Number\n\n ",  tablenormal));
					cell14.setFixedHeight(10f);
					nested4.addCell(cell14);
					cell14.setHorizontalAlignment(ks);
																	
											

				    cell14 = new PdfPCell(new Paragraph("" , tablenormal));
					cell14.setFixedHeight(10f);
					nested4.addCell(cell14);
					cell14.setHorizontalAlignment(ks);
					
//					cell14 = new PdfPCell(new Paragraph("" , tablenormal));
//					cell14.setFixedHeight(10f);
//					nested4.addCell(cell14);
//					cell14.setHorizontalAlignment(ks);
					
					cell14 = new PdfPCell(new Paragraph("" , tablenormal));
					cell14.setFixedHeight(10f);
					nested4.addCell(cell14);
					cell14.setHorizontalAlignment(ks);
																			
													
					cell15= new PdfPCell(new Paragraph("IBAN Number (USD A/c)\n\n " , tablenormal));
				    cell15.setFixedHeight(10f);
				    nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);
																				
														

					cell15 = new PdfPCell(new Paragraph("", tablenormal));
					cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);
					
//  				cell15 = new PdfPCell(new Paragraph("" , tablenormal));
//			        cell15.setFixedHeight(10f);
//					nested4.addCell(cell15);
//				    cell15.setHorizontalAlignment(ks);
					
					cell15 = new PdfPCell(new Paragraph("" , tablenormal));
			        cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
				    cell15.setHorizontalAlignment(ks);
																						
																						
																						
				    cell16= new PdfPCell(new Paragraph("" , tablenormal));
				    cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
				    cell16.setHorizontalAlignment(ks);
																							
																	

					cell16 = new PdfPCell(new Paragraph("" , tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks);
					
//					cell16 = new PdfPCell(new Paragraph(""+ " \n\n " , tablenormal));
//							
//					cell16.setFixedHeight(10f);
//					nested4.addCell(cell16);
//					cell16.setHorizontalAlignment(ks);
					
					cell16 = new PdfPCell(new Paragraph(""+ " \n\n " , tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks);
																									
					cell17= new PdfPCell(new Paragraph("" , tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
				    cell17.setHorizontalAlignment(ks);
																										
																				

				    cell17 = new PdfPCell(new Paragraph("",  tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
					cell17.setHorizontalAlignment(ks);
					
//					cell17 = new PdfPCell(new Paragraph("" , tablenormal));
//					cell17.setFixedHeight(10f);
//					nested4.addCell(cell17);
//					cell17.setHorizontalAlignment(ks);
					
					cell17 = new PdfPCell(new Paragraph("" , tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
					cell17.setHorizontalAlignment(ks);
																												
																
													
					cell18= new PdfPCell(new Paragraph("For AED Remittance:\n\n ", tableFont));
					cell18.setFixedHeight(10f);
					nested4.addCell(cell18);
					cell18.setHorizontalAlignment(ks);
																													
																							

					cell18= new PdfPCell(new Paragraph("  \n\n " , tablenormal));
					cell18.setFixedHeight(10f);
					nested4.addCell(cell18);
					cell18.setHorizontalAlignment(ks);
					
					cell18 = new PdfPCell(new Paragraph("  \n\n " , tablenormal));
					cell18.setFixedHeight(10f);
				    nested4.addCell(cell18);
					cell18.setHorizontalAlignment(ks);
																															
					cell19= new PdfPCell(new Paragraph("AED Account Number\n\n " , tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);
																																
																										

				   cell19= new PdfPCell(new Paragraph("", tablenormal));
				   cell19.setFixedHeight(10f);
				   nested4.addCell(cell19);
				   cell19.setHorizontalAlignment(ks);
				   
//				   cell19 = new PdfPCell(new Paragraph("" , tablenormal));
//				   cell19.setFixedHeight(10f);
//				   nested4.addCell(cell19);
//				   cell19.setHorizontalAlignment(ks);
				   
				   cell19 = new PdfPCell(new Paragraph("" , tablenormal));
				   cell19.setFixedHeight(10f);
				   nested4.addCell(cell19);
				   cell19.setHorizontalAlignment(ks);
																																		
													
													
													
					cell10= new PdfPCell(new Paragraph("IBAN Number (AED A/c)\n\n ", tablenormal));
				    cell10.setFixedHeight(10f);
					nested4.addCell(cell10);
					cell10.setHorizontalAlignment(ks);
																																			
																													

			       cell10= new PdfPCell(new Paragraph("" , tablenormal));
			       cell10.setFixedHeight(10f);
				   nested4.addCell(cell10);
				   cell10.setHorizontalAlignment(ks);
				   
//				   cell10 = new PdfPCell(new Paragraph("" , tablenormal));
//			       cell10.setFixedHeight(10f);
//				   nested4.addCell(cell10);
//				   cell10.setHorizontalAlignment(ks);
				   
				   cell10 = new PdfPCell(new Paragraph("" , tablenormal));
			       cell10.setFixedHeight(10f);
				   nested4.addCell(cell10);
				   cell10.setHorizontalAlignment(ks);
																																					
													
				   table.addCell(nested4);	

				}

			}else if("C0002".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter())){
				//INDIA
				st1.append(""); 
				st1.append(""); 
				st1.append(""); 
				st1.append(""); 
				st1.append(""); 
				st1.append(""); 
				st1.append(""); 
			}
			else if( ("C0028".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter()) || "C0003".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter()) ) && !objGeneralInvoiceBean.getLocation().equals("MALAYSIA") && !objGeneralInvoiceBean.getInvoiceNo().contains("MAGI")){
                 //SINGAPORE
		
				
				
				float[] widthmalaysia = {0.30f, 0.35f};
				PdfPTable nested4 = new PdfPTable(widthmalaysia);
				nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
				nested4.addCell(new Paragraph("", tableFont));
		        //nested4.addCell(new Paragraph("", tableFont));
				
				cell12 = new PdfPCell(new Paragraph("Beneficiary Address\n\n " , tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell12 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell11 = new PdfPCell(new Paragraph("Bank Name\n\n " , tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
						
				//cell11 = new PdfPCell(new Paragraph("" , tablenormal));
				//cell11.setFixedHeight(10f);
				//nested4.addCell(cell11);
				//cell11.setHorizontalAlignment(ks);
								
//				cell11 = new PdfPCell(new Paragraph(""+ "\n\n ", tablenormal));
//				cell11.setFixedHeight(10f);
//				nested4.addCell(cell11);
//				cell11.setHorizontalAlignment(ks);
				
				cell11 = new PdfPCell(new Paragraph(""+ "\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
									
			    cell12 = new PdfPCell(new Paragraph("Bank Address\n\n " , tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				//cell12 = new PdfPCell(new Paragraph("", tablenormal));
				//cell12.setFixedHeight(10f);
				//nested4.addCell(cell12);
				//cell12.setHorizontalAlignment(ks);
				
//				cell12 = new PdfPCell(new Paragraph("BUILDING NO.4, THIRD FLOOR, BAY SQUARE, BUSINESS BAY, DUBAI UAE\n\n " , tablenormal));
//				cell12.setFixedHeight(10f);
//				nested4.addCell(cell12);
//				cell12.setHorizontalAlignment(ks);
				
				cell12 = new PdfPCell(new Paragraph("" , tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell14 = new PdfPCell(new Paragraph("USD Account Number\n\n ", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				//cell14 = new PdfPCell(new Paragraph("", tablenormal));
				//cell14.setFixedHeight(10f);
				//nested4.addCell(cell14);
				//cell14.setHorizontalAlignment(ks);
				
//				cell14 = new PdfPCell(new Paragraph("", tablenormal));
//				cell14.setFixedHeight(10f);
//				nested4.addCell(cell14);
//				cell14.setHorizontalAlignment(ks);
				
				cell14 = new PdfPCell(new Paragraph("", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);
												
				cell12 = new PdfPCell(new Paragraph("Swift Code\n\n " , tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
													
			    
				//cell12 = new PdfPCell(new Paragraph("" , tablenormal));
				//cell12.setFixedHeight(10f);
				//nested4.addCell(cell12);
				//cell12.setHorizontalAlignment(ks);
				
//				cell12 = new PdfPCell(new Paragraph("" , tablenormal));
//				cell12.setFixedHeight(10f);
//				nested4.addCell(cell12);
//				cell12.setHorizontalAlignment(ks);
				
				cell12 = new PdfPCell(new Paragraph("" , tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				
				
				
				
//				cell14 = new PdfPCell(new Paragraph("IBAN Number (USD)\n\n ", tablenormal));
//				cell14.setFixedHeight(10f);
//				nested4.addCell(cell14);
//				cell14.setHorizontalAlignment(ks);
//				
//				//cell14 = new PdfPCell(new Paragraph(" \n\n ", tablenormal));
//				//cell14.setFixedHeight(10f);
//				//nested4.addCell(cell14);
//				//cell14.setHorizontalAlignment(ks);
//				
//				cell14 = new PdfPCell(new Paragraph("", tablenormal));
//				cell14.setFixedHeight(10f);
//				nested4.addCell(cell14);
//				cell14.setHorizontalAlignment(ks);

															
				cell13 = new PdfPCell(new Paragraph("For USD Remittance:\n\n ", tableFont));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);		
				
				//cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				//cell13.setFixedHeight(10f);
				//nested4.addCell(cell13);
				//cell13.setHorizontalAlignment(ks);
				
				cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				
				
				cell12 = new PdfPCell(new Paragraph("" , tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				//cell2 = new PdfPCell(new Paragraph("", tablenormal));
				//cell2.setFixedHeight(10f);
				//nested4.addCell(cell2);
				//cell2.setHorizontalAlignment(ks);
				
				cell2 = new PdfPCell(new Paragraph("", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				cell2 = new PdfPCell(new Paragraph("", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				//cell2 = new PdfPCell(new Paragraph("", tablenormal));
				//cell2.setFixedHeight(10f);
				//nested4.addCell(cell2);
				//cell2.setHorizontalAlignment(ks);
				
				cell2 = new PdfPCell(new Paragraph("", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);
				
				cell2 = new PdfPCell(new Paragraph("", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);
				

				cell2 = new PdfPCell(new Paragraph("", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);
				
				cell13 = new PdfPCell(new Paragraph("For SGD Remittance:\n\n ", tableFont));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);
				
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);

				cell16 = new PdfPCell(new Paragraph("Bank Account (SGD):\n\n ", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);
				
				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("Bank Code\n\n ", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);
				
				cell17 = new PdfPCell(new Paragraph("Branch Code", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

//				cell17 = new PdfPCell(new Paragraph("", tablenormal));
//				cell17.setFixedHeight(10f);
//				nested4.addCell(cell17);
//				cell17.setHorizontalAlignment(ks);
//				
//				cell17 = new PdfPCell(new Paragraph("", tablenormal));
//				cell17.setFixedHeight(10f);
//				nested4.addCell(cell17);
//				cell17.setHorizontalAlignment(ks);
//
//				cell17 = new PdfPCell(new Paragraph("Beneficiary Address\n\n ", tablenormal));
//				cell17.setFixedHeight(10f);
//				nested4.addCell(cell17);
//				cell17.setHorizontalAlignment(ks);
//
//				cell17 = new PdfPCell(new Paragraph("\n\n", tablenormal));
//				cell17.setFixedHeight(10f);
//				nested4.addCell(cell17);
//				cell17.setHorizontalAlignment(ks);
//				
//				cell17 = new PdfPCell(new Paragraph("", tablenormal));
//				cell17.setFixedHeight(10f);
//				nested4.addCell(cell17);
//				cell17.setHorizontalAlignment(ks);
//				
				table.addCell(nested4);
				
				/*
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append(" \n");
				st1.append(" For USD Remittance\n");
				st1.append("");
				st1.append(" For SGD Remittance\n");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
				*/
				
			}
			
			else if("C0004".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter())){
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
			}
			else if("C0007".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter())){
				//SRI LANKA
				
				float[] widt1h5 = {  0.5f };
				PdfPTable nested43 = new PdfPTable(widt1h5);
				PdfPCell cell1134;
				cell1134 = new PdfPCell(new Paragraph("" , tableFontredbold));
				cell1134.setFixedHeight(20f);
				nested43.addCell(cell1134);
				cell1134.setHorizontalAlignment(ks);
				table.addCell(nested43);
				
				float[] width5 = {  0.1f };
				PdfPTable nested44 = new PdfPTable(width5);
				
				cell11 = new PdfPCell(new Paragraph("" , tablenormal));
				cell11.setFixedHeight(10f);
				nested44.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
						
				 cell12 = new PdfPCell(new Paragraph("" , tablenormal));
				cell12.setFixedHeight(10f);
				nested44.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell13 = new PdfPCell(new Paragraph("" , tablenormal));
				cell13.setFixedHeight(10f);
				nested44.addCell(cell13);
			    cell13.setHorizontalAlignment(ks);
													
				cell14 = new PdfPCell(new Paragraph("",  tablenormal));
				cell14.setFixedHeight(10f);
				nested44.addCell(cell14);
				cell14.setHorizontalAlignment(ks);
																
				cell15= new PdfPCell(new Paragraph("\n\n " , tablenormal));
			    cell15.setFixedHeight(10f);
			    nested44.addCell(cell15);
				cell15.setHorizontalAlignment(ks);
																						
				cell17= new PdfPCell(new Paragraph("\n\n " , tablenormal));
				cell17.setFixedHeight(10f);
				nested44.addCell(cell17);
			    cell17.setHorizontalAlignment(ks);
			    table.addCell(nested44);

			}
			
			
			else if ("AMERICA".equals(objGeneralInvoiceBean.getLocation())) {
				
				st1.append("  Marsa");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");

				// nested41.addCell(new Paragraph(st1.toString(), tablenormal));

			} 
							
									
									

			nested41.addCell(new Paragraph(st1.toString(), tablenormal));
			cell2 = new PdfPCell(new Paragraph("     "));
			int valigment = Element.ALIGN_MIDDLE;
			int haligment = Element.ALIGN_CENTER;
			int haligment2 = Element.ALIGN_RIGHT;

			cell2.setVerticalAlignment(valigment);
			cell2.setHorizontalAlignment(haligment2);

//			cell2.setBorder(0);

			nested42.addCell(cell2);
			table.addCell(nested41);
//			nested4.addCell(nested41);
//			nested4.addCell(nested42);
			
			
			


			table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));
			table.addCell("\n");
			// table.addCell("\n");
			// table.addCell("\n");
			// table.addCell("\n");
			PdfPTable nested5 = new PdfPTable(1);
			StringBuffer st2 = new StringBuffer(); 
			
			if ("C0003".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter()) || "C0028".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter())) {
				st2.append(" 600 North Bridge Road, #09-06/07/08 Parkview Square, Singapore 188778\n");
				st2.append("Tel.: +65 69043326  FAX: +65 69043325  e-mail : support@paragondynamics.in\n");
			}else {
				st2.append(objGeneralInvoiceBean.getCompanyAddress() + "\n");
				st2.append("Tel.:" + objGeneralInvoiceBean.getCompanyPhoneNo() + " FAX:" + objGeneralInvoiceBean.getCompanyFaxNo() + " e-mail :" + objGeneralInvoiceBean.getCompanyEmail().toLowerCase() + "\n");
			}
			
			Anchor anchor = new Anchor("Website:www.marsaocean.com", FontFactory.getFont(FontFactory.HELVETICA, 8, Font.UNDERLINE, new Color(0, 0, 0)));

			anchor.setReference("http://www.marsaocean.com");

			// st2.append(anchor);
			PdfPCell cell3 = new PdfPCell(new Paragraph(st2.toString(), tablenormal));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nested5.addCell(cell3);
			cell3 = new PdfPCell(new Paragraph(anchor));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nested5.addCell(cell3);
			// nested5.addCell(anchor);
			table.addCell(nested5);
			table.setTotalWidth(800);
			// table.writeSelectedRows(0, -1, 0, 600,
			// writer.getDirectContent());
			document.add(table);
			
			//////////Included FOr Singapore Only - Including BL details like Freight Invoice - Iffah////
			
			if (objGeneralInvoiceBean.getInvoiceNo().contains("SIGI") && billofLading.getBillNo() !=null) {

				document = generatebldoc2NewAddition(document, billofLading, objGeneralInvoiceBean, path2, objGeneralInvoiceBean.getPayerPaymentCenter());
                document = generatetermsStringNewAddition(document, tableFont);
                document.newPage();
			}
			else{
//                document.newPage();

				System.out.println("GI Mail- SIGI-Non BL Related");
			}
			
		} catch (DocumentException de) {
			System.err.println(de.getMessage());
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		try{
			
			if(contr_slotmsg_list !=null){
				if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0)
				 {
//				document.newPage();
				document = generatedcontainerdoc2(document,
				contr_slotmsg_list); 
				} 
			}
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
	

		/* try { String BLgenerated = generalInvoice.getBlgenerated(); String
		 * compcode = generalInvoice.getCompanyCode(); if
		 * ("Y".equals(BLgenerated)) { if ("C0006".equals(compcode)) {
		 * 
		 * if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0)
		 * { document.newPage(); document = generatedcontainerdoc2(document,
		 * contr_slotmsg_list); } } }
		 * 
		 * } catch (DocumentException de) { System.err.println(de.getMessage());
		 * }
		 */
		// step 5: we close the document
		document.close();

		return sFinalOutputPath;
	
	
		
	}
	
	

	/** Marsa Express letterhead at the top of a mail PDF; a missing image must not stop the mail. */
	private void addExpressLetterhead(Document document) {
		try {
			document.add(ExpressLetterhead.image());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/** The Express issuer's own bank account, printed in place of the Marsa Ocean one. */
	private PdfPTable expressBankTable(InvoiceIssuerProfile issuerProfile, Font boldFont, Font normalFont) {
		PdfPTable bankTable = new PdfPTable(new float[] { 0.30f, 0.70f });
		for (InvoiceIssuerBankDetail detail : issuerProfile.getBankDetails()) {
			if ("SECTION".equalsIgnoreCase(detail.getDetailType())) {
				bankTable.addCell(new Paragraph(detail.getDetailLabel(), boldFont));
				bankTable.addCell(new Paragraph("", normalFont));
			} else {
				bankTable.addCell(new Paragraph(detail.getDetailLabel(), normalFont));
				bankTable.addCell(new Paragraph(detail.getDetailValue(), normalFont));
			}
		}
		return bankTable;
	}

	public PdfPCell getCell(Paragraph paragraph, int alignment) {
		PdfPCell cell = new PdfPCell(new Phrase(paragraph));
		cell.setPadding(0);
		cell.setHorizontalAlignment(alignment);
		cell.setBorder(PdfPCell.NO_BORDER);
		return cell;
	}


	@Override
	public String generategeneralinvoiceHAPPDF(PrintGeneralInvoiceBean objGeneralInvoiceBean, String path, boolean chkvoyage) {
		
       Properties pr = System.getProperties();
//		ServletContext context = request.getServletContext();
		String sFinalOutputPath = "";
		List contr_slotmsg_list = new ArrayList();
		BillOfLaddingBean billofLading = new BillOfLaddingBean();
		BillOfLaddingResultBean objPortMasterbean = new BillOfLaddingResultBean();


		
		if(objGeneralInvoiceBean.getInvoiceNo().contains("SIGI")){
			
			if(objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("Y")){	
				contr_slotmsg_list=objGeneralInvoiceBean.getSlotMsgContainerList();
				try {
					billofLading = objGeneralInvoiceDao.printBLGI(objGeneralInvoiceBean.getInvoiceNo(), "BL");
					
				} catch (CustomException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}else if(objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("N")){	
				contr_slotmsg_list=objGeneralInvoiceBean.getStackUsageContList();
			}
		}
		else {
			if(objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("Y")){	
				contr_slotmsg_list=objGeneralInvoiceBean.getSlotMsgContainerList();
			}else if(objGeneralInvoiceBean.getBlRelated().equalsIgnoreCase("N")){	
				contr_slotmsg_list=objGeneralInvoiceBean.getStackUsageContList();
			}
			
		}
	//	contr_slotmsg_list = objGeneralInvoiceDao.getSlotDetail(objGeneralInvoiceBean.getVoyage(), objGeneralInvoiceBean.getMloCode(),
		//		objGeneralInvoiceBean.getPol(), objGeneralInvoiceBean.getPod(), objGeneralInvoiceBean.getInvoiceNo());

		path = path + objGeneralInvoiceBean.getMloCode().trim() + "/";
		//path = "/home/paragon-anandan/Downloads/Anandh/2017/Ginvoice/";
		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		Document document = new Document(PageSize.A4, 2, 2, 2, 2);
		com.lowagie.text.Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
		try {
			// step 2:
			// we create a writer that listens to the document
			// and directs a PDF-stream to a file
			PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(path + objGeneralInvoiceBean.getInvoiceNo() + ".pdf"));
			// step 3: we open the document
			System.out.println("Gi serv path2=" + path + objGeneralInvoiceBean.getInvoiceNo() + ".pdf");
			sFinalOutputPath = path + objGeneralInvoiceBean.getInvoiceNo() + ".pdf";
			document.open();
			
			String payerForIndiaBankDetails = checkPayerForIndiaBankDetails(objGeneralInvoiceBean.getInvoiceNo());
			//objGeneralInvoiceBean.setPayerPaymentCenter(payerForIndiaBankDetails);
			
			
			//String path2 ="/home/sathya/workspace/FeederTech_New_WS/3042015/feedertech_new/webapp/";
		String path2 = ConfigurationProps.invoiceFilesPath;

			//String path2="/home/sathya/raghavan/Feeder/mail/";
			/// Added -- BL details in Mail like Freight Invoice //////
			
//			BillOfLaddingBean billofLading = new BillOfLaddingBean();
//			boolean bl_realted_flag = false;
			 
//			bl_realted_flag = invoicedao.checkbLRelated_payer(objGeneralInvoiceBean.getAccountHeadCode());
//
//			if (bl_realted_flag) {
//
//			}
//			try {
//				billofLading = objGeneralInvoiceDao.printBLGI(objGeneralInvoiceBean.getInvoiceNo(), "BL");
//			
//			} catch (CustomException e) {
//				// TODO Auto-generated catch block
//				e.printStackTrace();
//			}

		String imgPath = "https://80.227.247.14:8041/MARSALINER";
		InvoiceIssuerProfile issuerProfile = getGeneralInvoiceIssuerProfile(objGeneralInvoiceBean.getInvoiceNo(), false);
		boolean express = ExpressLetterhead.isExpress(issuerProfile);
			if (express) {
				addExpressLetterhead(document);
			} else if ("C0001".equals(objGeneralInvoiceBean.getCompanyCode()) || "C0029".equals(objGeneralInvoiceBean.getCompanyCode())) {
				//String logoImage ="E:/GLOBAL_FEEDER/MARSALINER/webapp/MARSALINER/img/marsalogo.png";
				String logoImage= imgPath+"/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("C0007".equals(objGeneralInvoiceBean.getCompanyCode())) {
				String logoImage= imgPath+"/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("DUBAI".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage= imgPath+"/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "gfs_logo_new.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("MUMBAI".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage= imgPath+"/MARSALINER/img/marsalogo.png";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("SINGAPORE".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage= imgPath+"/MARSALINER/img/marsalogo.png";
				//String logoImage= imgPath+"/MARSALINER/img/gfs_logo_sin_replace.jpg";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "gfs_logo_sin_replace.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
																	// 60);
				document.add(jpg);

			} else if ("AMERICA".equals(objGeneralInvoiceBean.getLocation())) {
				String logoImage= imgPath+"/MARSALINER/img/America_logo.jpg";
				System.out.println("logoImage:::::::::::::"+logoImage);
				Image jpg = Image.getInstance(logoImage);
				//Image jpg = Image.getInstance(path2 + "img" + File.separator + "America_logo.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			}

			Font font1 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 6);
			PdfPTable table = new PdfPTable(1);
			table.getDefaultCell().setBorder(0);
			table.setWidthPercentage(90f);
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			try {
				objGeneralInvoiceBean.setCcgServiceCheck(objGeneralInvoiceDao.checkCCGService(objGeneralInvoiceBean.getInvoiceNo()));
				objGeneralInvoiceBean.setSigiinvoice(objGeneralInvoiceDao.sigiService(objGeneralInvoiceBean.getInvoiceNo()));
			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
			if (express) {
				if ("Y".equals(objGeneralInvoiceBean.getCheckVATDate())) {
					table.addCell(new Paragraph("VAT Reg. No. : TRN" + issuerProfile.getTaxRegistrationNo()));
				}
			} else if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else if (objGeneralInvoiceBean.isCcgServiceCheck()) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else if ("C0001".equals(objGeneralInvoiceBean.getCompanyCode()) && objGeneralInvoiceBean.getCheckVATDate().equals("Y")) {
				table.addCell(new Paragraph("VAT Reg. No. : TRN100441908900003"));
			} 
			else if ("C0029".equals(objGeneralInvoiceBean.getCompanyCode()) && objGeneralInvoiceBean.getCheckVATDate().equals("Y")) {
				table.addCell(new Paragraph("SST Reg. No. : B10-2403-32000600"));
			}else {
				table.addCell("\n");
			}

			if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else if ("C0001".equals(objGeneralInvoiceBean.getCompanyCode()) && objGeneralInvoiceBean.getCheckVATDate().equals("Y")) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else {
				table.addCell(new Paragraph("INVOICE \n", font8));
			}

			table.addCell("");

			float[] widths = {0.45f, 0.05f, 0.45f };
			PdfPTable nested1 = new PdfPTable(widths);
			nested1.getDefaultCell().setBorder(0);
			PdfPTable nested11 = new PdfPTable(1);
			// PdfPCell cell = new PdfPCell();
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);
			Font tableFontredbold = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.red);

			PdfPTable nestedadd = new PdfPTable(1);
			nestedadd.getDefaultCell().setBorder(0);

			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getMloName()), tableFont));
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerAddress()), tableFont));
			
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerAddress1()), tableFont));

			nestedadd.addCell(new Paragraph("Tel No :" + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerPhoneNo()), tableFont));
			nestedadd.addCell(new Paragraph("E-mail :" + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerEmail()), tableFont));
			nestedadd.addCell(new Paragraph("VAT Reg. No.:" + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getVatno()), tableFont));
			//
			// Paragraph p = new Paragraph(st.toString(), tableFont);
			// p.setExtraParagraphSpace(0.05f);
			// PdfPCell cell = new PdfPCell(p);

			nested11.addCell(nestedadd);
			nested1.addCell(nested11);
			nested1.addCell("");

			PdfPTable nested2 = new PdfPTable(1);
			PdfPTable nested22 = new PdfPTable(2);
			nested22.getDefaultCell().setBorder(0);
			if(!objGeneralInvoiceBean.getInvoicesub().equals("GSU")){
			nested22.addCell(new Paragraph("Customer", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerName()), tableFont));
			nested22.addCell(new Paragraph("Inv. No", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceNo()), tableFont));
			nested22.addCell(new Paragraph("Inv. Date", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceDate()), tableFont));
			if( chkvoyage==true) {
			if(objGeneralInvoiceBean.getVesselName() != null && !objGeneralInvoiceBean.getVesselName().isEmpty()){
				nested22.addCell(new Paragraph("Vessel", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getVesselName()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()){
				nested22.addCell(new Paragraph("Voyage", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getVoyage()), tableFont));
			}
			}
			
			if(objGeneralInvoiceBean.getExvoyage() != null && !objGeneralInvoiceBean.getExvoyage().isEmpty()){
				nested22.addCell(new Paragraph("Ex Voyage", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getExvoyage()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()){
				nested22.addCell(new Paragraph("Pol", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getPol()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()){
				nested22.addCell(new Paragraph("Pod", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getPod()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()){
				nested22.addCell(new Paragraph("Sailing Date", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getSailingDate()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getVoyage() != null && !objGeneralInvoiceBean.getVoyage().isEmpty()){
				nested22.addCell(new Paragraph("BL No", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getBl()), tableFont));
			}
			
			if(objGeneralInvoiceBean.getWo_no()  != null && !objGeneralInvoiceBean.getWo_no().isEmpty()){
				nested22.addCell(new Paragraph("WO No", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getWo_no()), tableFont));
			}

			nested22.addCell(new Paragraph(" "));
			nested22.addCell(new Paragraph(" "));

			nested22.addCell(new Paragraph(" "));
			
			}else if(objGeneralInvoiceBean.getInvoicesub().equals("GSU")){
				nested22.addCell(new Paragraph("Customer", tableFont));
				nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerName()), tableFont));
				nested22.addCell(new Paragraph("Inv. No", tableFont));
				nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceNo()), tableFont));
				nested22.addCell(new Paragraph("Inv. Date", tableFont));
				nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceDate()), tableFont));
				 
					nested22.addCell(new Paragraph("BL No", tableFont));
					nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getBl()), tableFont));
			 
				 
				 
					nested22.addCell(new Paragraph("Ex Voyage", tableFont));
					nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getExvoyage()), tableFont));
				 
				 
				
				
					nested22.addCell(new Paragraph("Loading Vessel", tableFont));
					nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getVesselName()), tableFont));				
				
				 
					nested22.addCell(new Paragraph("Loading Voyage", tableFont));
					nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getLoadvoyage()), tableFont));
				  
				
				 
					nested22.addCell(new Paragraph("Sailing Date", tableFont));
					nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getSailingDate()), tableFont));
				  
				nested22.addCell(new Paragraph(" "));
				nested22.addCell(new Paragraph(" "));

				nested22.addCell(new Paragraph(" "));
				
				}

			nested2.addCell(nested22);
			nested1.addCell(nested2);
			table.addCell(nested1);
			table.addCell("");
			float[] width2 = { 0.7f, 0.15f, 0.15f };
			float[] width1 = { 0.5f, 0.1f, 0.1f,0.1f,0.1f,0.1f };
			PdfPTable nested3 = new PdfPTable(width2);
			if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){
				nested3 = new PdfPTable(width1);
			}
			nested3.addCell(new Paragraph("Description	of Charges", tableFont));
			if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){
				nested3.addCell(new Paragraph("VAT ( % )", tableFont));
				nested3.addCell(new Paragraph("VAT BC Amount-"+objGeneralInvoiceBean.getCompanyCurrency(), tableFont));
				nested3.addCell(new Paragraph("VAT TC Amount-" +objGeneralInvoiceBean.getCurrencyName(), tableFont));
			}
			nested3.addCell(new Paragraph("BC Amount-"+objGeneralInvoiceBean.getCompanyCurrency(), tableFont));
			nested3.addCell(new Paragraph("TC Amount-" +objGeneralInvoiceBean.getCurrencyName(), tableFont));
			PdfPCell cell2;

			List<Invoice> searchList = new ArrayList();
			searchList = objGeneralInvoiceBean.getSinInvDtl();
			Iterator itHAP = searchList.iterator();

			int ks = 0;
			Iterator it = searchList.iterator();
			StringBuffer std = new StringBuffer();
			while (it.hasNext()) {
				Invoice invoice0 = (Invoice) it.next();
				String acchead = invoice0.getAccountHead();

				int slno = invoice0.getSlNo();

				String pol = invoice0.getPol();

				if (!"".equals(acchead) && acchead != null) {
					if (slno != 1) {

						std.append("\n\n");

					} // serial num not empty
					std.append(invoice0.getAccountHead() + " ");

				} // acchead not empty

				if (!"".equals(pol) && pol != null) {
					std.append(invoice0.getPol() + " - " + invoice0.getPod());

				}
				std.append("\n " + invoice0.getVoyageIdwithhdr());

			} // while close
			cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));

			// cell2.setFixedHeight(270f);

			nested3.addCell(cell2);

			StringBuffer stamtvat1 = new StringBuffer();
			Iterator itsvat1 = searchList.iterator();
			while (itsvat1.hasNext()) {
				Invoice invoice1 = (Invoice) itsvat1.next();

				String acchead = invoice1.getAccountHead();
				int slno = invoice1.getSlNo();
				String pol = invoice1.getPol();
				if (!"".equals(acchead) && acchead != null) {
					if (slno == 1) {
						stamtvat1.append("\n");

					} // serial num not empty
					if (slno != 1) {
						stamtvat1.append("\n\n");

					}
				} // acchead not empty
				stamtvat1.append(invoice1.getVatCode().trim());
				stamtvat1.append("\n");

			} // while close

			cell2 = new PdfPCell(new Paragraph(stamtvat1.toString(), tablenormal));

			// cell2.setFixedHeight(270f);

			nested3.addCell(cell2);

			StringBuffer stamtvat2 = new StringBuffer();
			Iterator itsvat2 = searchList.iterator();
			while (itsvat2.hasNext()) {
				Invoice invoice1 = (Invoice) itsvat2.next();

				String acchead = invoice1.getAccountHead();
				int slno = invoice1.getSlNo();
				String pol = invoice1.getPol();
				if (!"".equals(acchead) && acchead != null) {
					if (slno == 1) {
						stamtvat2.append("\n");

					} // serial num not empty
					if (slno != 1) {
						stamtvat2.append("\n\n");

					}
				} // acchead not empty
				stamtvat2.append(invoice1.getVatUsd());
				stamtvat2.append("\n ");

			} // while close

			StringBuffer stamtvat3 = new StringBuffer();
			Iterator itsvat3 = searchList.iterator();
			while (itsvat3.hasNext()) {
				Invoice invoice1 = (Invoice) itsvat3.next();

				String acchead = invoice1.getAccountHead();
				int slno = invoice1.getSlNo();
				String pol = invoice1.getPol();
				if (!"".equals(acchead) && acchead != null) {
					if (slno == 1) {
						stamtvat3.append("\n");

					} // serial num not empty
					if (slno != 1) {
						stamtvat3.append("\n\n");

					}
				} // acchead not empty
				stamtvat3.append(invoice1.getVatAed());
				stamtvat3.append("\n ");

			} // while close

			StringBuffer stamt = new StringBuffer();
			Iterator its = searchList.iterator();
			while (its.hasNext()) {
				Invoice invoice1 = (Invoice) its.next();

				String acchead = invoice1.getAccountHead();
				int slno = invoice1.getSlNo();
				String pol = invoice1.getPol();
				if (!"".equals(acchead) && acchead != null) {
					if (slno == 1) {
						stamt.append("\n");

					} // serial num not empty
					if (slno != 1) {
						stamt.append("\n\n");

					}
				} // acchead not empty
				stamt.append(invoice1.getAmountusd());
				stamt.append("\n ");

			} // while close

			StringBuffer stamtl = new StringBuffer();
			Iterator it2 = searchList.iterator();
			while (it2.hasNext()) {
				Invoice invoice2 = (Invoice) it2.next();

				String acchead = invoice2.getAccountHead();
				int slno = invoice2.getSlNo();
				String pol = invoice2.getPol();
				if (!"".equals(acchead) && acchead != null) {
					if (slno == 1) {
						stamtl.append("\n");

					} // serial num not empty
					if (slno != 1) {
						stamtl.append("\n\n");

					}
				} // acchead not empty
				stamtl.append(invoice2.getAmountaed());
				stamtl.append("\n");

			} // while close
			ks = Element.ALIGN_RIGHT;

			cell2 = new PdfPCell(new Paragraph(stamtvat2.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			cell2.setBorderColorBottom(Color.white);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(stamtvat3.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			cell2.setBorderColorBottom(Color.white);
			nested3.addCell(cell2);

			cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			cell2.setBorderColorBottom(Color.white);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			cell2.setBorderColorBottom(Color.white);
			nested3.addCell(cell2);
			
			DecimalFormat df = new DecimalFormat("#.##");
			df.setRoundingMode(RoundingMode.CEILING);
			
			 if (objGeneralInvoiceBean.getInvoiceNo().contains("SIGI")) {
					nested3.addCell(new Paragraph("Zero Rated GST @ 0%        : " + " " + "           ", tableFont));
					cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
					cell2.setHorizontalAlignment(ks);

					nested3.addCell(cell2);

					/*nested3.addCell(new Paragraph("Total After GST       : " + "           ", tableFont));

					cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
					cell2.setHorizontalAlignment(ks);

					nested3.addCell(cell2);*/

				}
			nested3.addCell(new Paragraph(
					"Exchange Rate         : " + objGeneralInvoiceBean.getExchangeRate() + "                     Total",
					tableFont));
			if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){
				cell2 = new PdfPCell(new Paragraph("", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotvatbcamount()), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotvattcamount()), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
			}
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nested3.addCell(cell2);
			
			
			if(objGeneralInvoiceBean.getCheckVATDate().equals("Y")){
			
			nested3.addCell(new Paragraph(
					"Total VAT          ",
					tableFont));
			
				cell2 = new PdfPCell(new Paragraph("", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(""), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(""), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
			
			
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotvatbcamount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotvattcamount()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nested3.addCell(cell2);
			

			
			nested3.addCell(new Paragraph(
					"Total Amount          ",
					tableFont));
			
				cell2 = new PdfPCell(new Paragraph("", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(""), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(""), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
			
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(df.format(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nested3.addCell(cell2);
			
			}
			if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode())) {

				nested3.addCell(new Paragraph("Zero Rated GST@zero       : " + " " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

				nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				nested3.addCell(new Paragraph("Zero Rated GST@ 6%        : " + " " + "           ", tableFont));
				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

				nested3.addCell(new Paragraph("Total After GST       : " + "           ", tableFont));

				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
				cell2.setHorizontalAlignment(ks);

				nested3.addCell(cell2);

			}
			
			
			table.addCell(nested3);
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(
					objGeneralInvoiceBean.getTotalBCAmountInWords() + " \n" + objGeneralInvoiceBean.getTotalTCAmountInWords() + " \n", tablenormal));

			table.addCell("\n");
			table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
			
			if(objGeneralInvoiceBean.isSigiinvoice()==true){
			table.addCell("\n");
			table.addCell(new Paragraph("Net receipt as per invoice amount, all bank charges to be borne by the payer.", tableFont));
			}
		//	table.addCell("\n");
			Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

			// Paragraph pk=new Paragraph("Bank Details", fontk);
			
			
			
			if (("C0028".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter()) || "C0003".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter()))
					&& !objGeneralInvoiceBean.getLocation().equals("MALAYSIA") && !objGeneralInvoiceBean.getInvoiceNo().contains("MAGI")) {

				table.addCell(new Paragraph("Bank Details : ", fontk));
			} else {
				table.addCell(new Paragraph("Bank Details :", fontk));
			}
			
			//table.addCell("\n");
			//float[] width3 = { 0.7f, 0.15f, 0.15f  };
		//	int haligment32 = Element.ALIGN_CENTER;
			
			
			
			//nested4.setHorizontalAlignment(haligment32);

			PdfPCell cell11;
			PdfPCell cell12;
			PdfPCell cell13;
			PdfPCell cell14;
			PdfPCell cell15;

			PdfPCell cell16;

			PdfPCell cell17;
			PdfPCell cell18;

			PdfPCell cell19;

			PdfPCell cell10;


			


			
			
			PdfPTable nested41 = new PdfPTable(1);
			// PdfPTable nested412 = new PdfPTable(2);
			PdfPTable nested42 = new PdfPTable(1);
			nested42.getDefaultCell().setBorder(0);
			StringBuffer st1 = new StringBuffer();
			StringBuffer st3 = new StringBuffer();
			StringBuffer st5 = new StringBuffer();

			
	
			if (express) {
				// Express bills into its own account, whatever the payer or location.
				table.addCell(expressBankTable(issuerProfile, tableFont, tablenormal));
			} else if ("C0004".equalsIgnoreCase(payerForIndiaBankDetails)){
				//MALAYSIA
				if((objGeneralInvoiceBean.getServiceName().equalsIgnoreCase("WEX"))){
					st1.append("");
					st1.append("");
					st1.append("");
					st1.append("");
				}
				else{
				/*	st1.append("");
					st1.append("");
					st1.append("");
					st1.append("");
					st1.append(" \n");
					st1.append(" For MYR Remittance\n");
					st1.append("");
					st1.append("");
					st1.append("");
					*/
					
					float[] widthdubai = {0.30f, 0.35f, 0.35f };
					PdfPTable nested4 = new PdfPTable(widthdubai);
					nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
					nested4.addCell(new Paragraph("", tableFont));
			        nested4.addCell(new Paragraph("", tableFont));
					
					cell11 = new PdfPCell(new Paragraph("Bank Name\n\n " , tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
							
					cell11 = new PdfPCell(new Paragraph("" , tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
									
					cell11 = new PdfPCell(new Paragraph("", tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("Bank Address\n\n " , tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("", tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("" , tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
										
				    cell13 = new PdfPCell(new Paragraph("Swift Code\n\n " , tablenormal));
				    cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
					
					cell13 = new PdfPCell(new Paragraph("", tablenormal));
					cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
					
					cell13 = new PdfPCell(new Paragraph("" , tablenormal));
					cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
													
					cell14 = new PdfPCell(new Paragraph("For MYR Remittance:\n\n " , tableFont));
					cell14.setFixedHeight(10f);
			        nested4.addCell(cell14);
			        cell14.setHorizontalAlignment(ks);

			        cell14 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
			        cell14.setFixedHeight(10f);
					nested4.addCell(cell14);
					cell14.setHorizontalAlignment(ks);
					
					cell14 = new PdfPCell(new Paragraph("  \n\n " , tablenormal));
					cell14.setFixedHeight(10f);
					nested4.addCell(cell14);
					cell14.setHorizontalAlignment(ks);

				    cell15 = new PdfPCell(new Paragraph("MYR Account Number\n\n ",  tablenormal));
				    cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);

					cell15 = new PdfPCell(new Paragraph("" , tablenormal));
					cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);
					
					cell15 = new PdfPCell(new Paragraph("" , tablenormal));
					cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);
					
					cell16 = new PdfPCell(new Paragraph("Beneficiary Address \n\n " , tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks);
																									
					cell16= new PdfPCell(new Paragraph("" , tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks);

					cell16 = new PdfPCell(new Paragraph("",  tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks); 

					cell17 = new PdfPCell(new Paragraph("" , tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
					cell17.setHorizontalAlignment(ks);
																									
					cell17= new PdfPCell(new Paragraph("" , tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
				    cell17.setHorizontalAlignment(ks);

				    cell17 = new PdfPCell(new Paragraph("",  tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
					cell17.setHorizontalAlignment(ks);
								 					
					cell18= new PdfPCell(new Paragraph("For USD Remittance\n\n " , tablenormal));
					cell18.setFixedHeight(10f);
				    nested4.addCell(cell18);
				    cell18.setHorizontalAlignment(ks);
																				
				    cell18 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
				    cell18.setFixedHeight(10f);
					nested4.addCell(cell18);
					cell18.setHorizontalAlignment(ks);
				    
					cell18 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
					cell18.setFixedHeight(10f);
					nested4.addCell(cell18);
					cell18.setHorizontalAlignment(ks);

					cell19 = new PdfPCell(new Paragraph("USD Account Number\n\n ", tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);
					
					cell19 = new PdfPCell(new Paragraph("" , tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);

					cell19 = new PdfPCell(new Paragraph("" , tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);
					table.addCell(nested4);
					
					
				}
			}
				

				
				
				
			
				
			else if ("C0015".equalsIgnoreCase(payerForIndiaBankDetails)){
//				//SERVICE HUB

					
					if (("C0001".equalsIgnoreCase(objGeneralInvoiceBean.getCompanyCode()))
						|| ("C0002".equalsIgnoreCase(objGeneralInvoiceBean.getCompanyCode()))) {
						float[] widthdubai = {0.30f, 0.35f,0.35f};
						PdfPTable nested4 = new PdfPTable(widthdubai);
						nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
						nested4.addCell(new Paragraph("Marsa Liner Shipping LLC", tableFont));
				        nested4.addCell(new Paragraph("", tableFont));
						
						cell11 = new PdfPCell(new Paragraph("Bank Name\n\n " , tablenormal));
						cell11.setFixedHeight(10f);
						nested4.addCell(cell11);
						cell11.setHorizontalAlignment(ks);
								
						cell11 = new PdfPCell(new Paragraph("" , tablenormal));
						cell11.setFixedHeight(10f);
						nested4.addCell(cell11);
						cell11.setHorizontalAlignment(ks);
										
						cell11 = new PdfPCell(new Paragraph(""+ "\n\n ", tablenormal));
								
						cell11.setFixedHeight(10f);
						nested4.addCell(cell11);
						cell11.setHorizontalAlignment(ks);
											
					    cell12 = new PdfPCell(new Paragraph("Swift Code\n\n " , tablenormal));
						cell12.setFixedHeight(10f);
						nested4.addCell(cell12);
						cell12.setHorizontalAlignment(ks);
						
						cell12 = new PdfPCell(new Paragraph("", tablenormal));
						cell12.setFixedHeight(10f);
						nested4.addCell(cell12);
						cell12.setHorizontalAlignment(ks);
						
						cell12 = new PdfPCell(new Paragraph("" , tablenormal));
						cell12.setFixedHeight(10f);
						nested4.addCell(cell12);
						cell12.setHorizontalAlignment(ks);
														

														
														
						cell13 = new PdfPCell(new Paragraph("For USD Remittance:\n\n " , tableFont));
						cell13.setFixedHeight(10f);
				        nested4.addCell(cell13);
					    cell13.setHorizontalAlignment(ks);
															
									

						cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
						cell13.setFixedHeight(10f);
						nested4.addCell(cell13);
						cell13.setHorizontalAlignment(ks);
						
						cell13 = new PdfPCell(new Paragraph("  \n\n " , tablenormal));
						cell13.setFixedHeight(10f);
						nested4.addCell(cell13);
						cell13.setHorizontalAlignment(ks);
																	
														

					    cell14 = new PdfPCell(new Paragraph("USD Account Number\n\n ",  tablenormal));
						cell14.setFixedHeight(10f);
						nested4.addCell(cell14);
						cell14.setHorizontalAlignment(ks);
																		
												

					    cell14 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
						cell14.setFixedHeight(10f);
						nested4.addCell(cell14);
						cell14.setHorizontalAlignment(ks);
						
						cell14 = new PdfPCell(new Paragraph("" , tablenormal));
						cell14.setFixedHeight(10f);
						nested4.addCell(cell14);
						cell14.setHorizontalAlignment(ks);
																				
														
						cell15= new PdfPCell(new Paragraph("IBAN Number (USD A/c)\n\n " , tablenormal));
					    cell15.setFixedHeight(10f);
					    nested4.addCell(cell15);
						cell15.setHorizontalAlignment(ks);
																					
															

						cell15 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
						cell15.setFixedHeight(10f);
						nested4.addCell(cell15);
						cell15.setHorizontalAlignment(ks);
						
						cell15 = new PdfPCell(new Paragraph(""+ "\n\n " , tablenormal));
								
				        cell15.setFixedHeight(10f);
						nested4.addCell(cell15);
					    cell15.setHorizontalAlignment(ks);
																							
																							
																							
					    cell16= new PdfPCell(new Paragraph("" , tablenormal));
					    cell16.setFixedHeight(10f);
						nested4.addCell(cell16);
					    cell16.setHorizontalAlignment(ks);
																								
																		

						cell16 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
						cell16.setFixedHeight(10f);
						nested4.addCell(cell16);
						cell16.setHorizontalAlignment(ks);
						
						cell16 = new PdfPCell(new Paragraph(""+ " \n\n " , tablenormal));
								
						cell16.setFixedHeight(10f);
						nested4.addCell(cell16);
						cell16.setHorizontalAlignment(ks);
																										
						cell17= new PdfPCell(new Paragraph("" , tablenormal));
						cell17.setFixedHeight(10f);
						nested4.addCell(cell17);
					    cell17.setHorizontalAlignment(ks);
																											
																					

					    cell17 = new PdfPCell(new Paragraph("\n\n",  tablenormal));
						cell17.setFixedHeight(10f);
						nested4.addCell(cell17);
						cell17.setHorizontalAlignment(ks);
						
						cell17 = new PdfPCell(new Paragraph("" , tablenormal));
						cell17.setFixedHeight(10f);
						nested4.addCell(cell17);
						cell17.setHorizontalAlignment(ks);
																													
																	
														
						cell18= new PdfPCell(new Paragraph("For AED Remittance:\n\n ", tableFont));
						cell18.setFixedHeight(10f);
						nested4.addCell(cell18);
						cell18.setHorizontalAlignment(ks);
																														
																								

						cell18= new PdfPCell(new Paragraph("  \n\n " , tablenormal));
						cell18.setFixedHeight(10f);
						nested4.addCell(cell18);
						cell18.setHorizontalAlignment(ks);
						
						cell18 = new PdfPCell(new Paragraph("  \n\n " , tablenormal));
						cell18.setFixedHeight(10f);
					    nested4.addCell(cell18);
						cell18.setHorizontalAlignment(ks);
																																
						cell19= new PdfPCell(new Paragraph("AED Account Number\n\n " , tablenormal));
						cell19.setFixedHeight(10f);
						nested4.addCell(cell19);
						cell19.setHorizontalAlignment(ks);
																																	
																											

					   cell19= new PdfPCell(new Paragraph("", tablenormal));
					   cell19.setFixedHeight(10f);
					   nested4.addCell(cell19);
					   cell19.setHorizontalAlignment(ks);
					   
					   cell19 = new PdfPCell(new Paragraph("" , tablenormal));
					   cell19.setFixedHeight(10f);
					   nested4.addCell(cell19);
					   cell19.setHorizontalAlignment(ks);
																																			
														
														
														
						cell10= new PdfPCell(new Paragraph("IBAN Number (AED A/c)\n\n ", tablenormal));
					    cell10.setFixedHeight(10f);
						nested4.addCell(cell10);
						cell10.setHorizontalAlignment(ks);
																																				
																														

				       cell10= new PdfPCell(new Paragraph("" , tablenormal));
				       cell10.setFixedHeight(10f);
					   nested4.addCell(cell10);
					   cell10.setHorizontalAlignment(ks);
					   
					   cell10 = new PdfPCell(new Paragraph("" , tablenormal));
					   cell10.setFixedHeight(10f);
					   nested4.addCell(cell10);
					   cell10.setHorizontalAlignment(ks);
																																						
														
					   table.addCell(nested4);	
				}
				else if ("SINGAPORE".equals(objGeneralInvoiceBean.getLocation())) {
					st1.append(" Marsa Liner Shipping LLC \n");
					st1.append("");
					st1.append("");
					st1.append("");
					st1.append("");
					st1.append("");
					st1.append("");
				}
				
			}else if( "C0001".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter()) || (objGeneralInvoiceBean.getLocation().equals("MALAYSIA") && objGeneralInvoiceBean.getInvoiceNo().contains("MAGI")) ){
											
				if(objGeneralInvoiceBean.getLocation().equals("MALAYSIA") && objGeneralInvoiceBean.getInvoiceNo().contains("MAGI")){
					float[] widthdubai = {0.30f, 0.35f, 0.35f };
					PdfPTable nested4 = new PdfPTable(widthdubai);
					nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
					nested4.addCell(new Paragraph("", tableFont));
			        nested4.addCell(new Paragraph("", tableFont));
					
					cell11 = new PdfPCell(new Paragraph("Bank Name\n\n " , tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
							
					cell11 = new PdfPCell(new Paragraph("" , tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
									
					cell11 = new PdfPCell(new Paragraph("", tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("Bank Address\n\n " , tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("", tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("" , tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
										
				    cell13 = new PdfPCell(new Paragraph("Swift Code\n\n " , tablenormal));
				    cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
					
					cell13 = new PdfPCell(new Paragraph("", tablenormal));
					cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
					
					cell13 = new PdfPCell(new Paragraph("" , tablenormal));
					cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
													
					cell14 = new PdfPCell(new Paragraph("For MYR Remittance:\n\n " , tableFont));
					cell14.setFixedHeight(10f);
			        nested4.addCell(cell14);
			        cell14.setHorizontalAlignment(ks);

			        cell14 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
			        cell14.setFixedHeight(10f);
					nested4.addCell(cell14);
					cell14.setHorizontalAlignment(ks);
					
					cell14 = new PdfPCell(new Paragraph("  \n\n " , tablenormal));
					cell14.setFixedHeight(10f);
					nested4.addCell(cell14);
					cell14.setHorizontalAlignment(ks);

				    cell15 = new PdfPCell(new Paragraph("MYR Account Number\n\n ",  tablenormal));
				    cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);

					cell15 = new PdfPCell(new Paragraph("" , tablenormal));
					cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);
					
					cell15 = new PdfPCell(new Paragraph("" , tablenormal));
					cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);
					
					cell16 = new PdfPCell(new Paragraph("Beneficiary Address \n\n " , tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks);
																									
					cell16= new PdfPCell(new Paragraph("" , tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks);

					cell16 = new PdfPCell(new Paragraph("",  tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks); 

					cell17 = new PdfPCell(new Paragraph("" , tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
					cell17.setHorizontalAlignment(ks);
																									
					cell17= new PdfPCell(new Paragraph("" , tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
				    cell17.setHorizontalAlignment(ks);

				    cell17 = new PdfPCell(new Paragraph("",  tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
					cell17.setHorizontalAlignment(ks);
								 					
					cell18= new PdfPCell(new Paragraph("For USD Remittance\n\n " , tablenormal));
					cell18.setFixedHeight(10f);
				    nested4.addCell(cell18);
				    cell18.setHorizontalAlignment(ks);
																				
				    cell18 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
				    cell18.setFixedHeight(10f);
					nested4.addCell(cell18);
					cell18.setHorizontalAlignment(ks);
				    
					cell18 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
					cell18.setFixedHeight(10f);
					nested4.addCell(cell18);
					cell18.setHorizontalAlignment(ks);

					cell19 = new PdfPCell(new Paragraph("USD Account Number\n\n ", tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);
					
					cell19 = new PdfPCell(new Paragraph("" , tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);

					cell19 = new PdfPCell(new Paragraph("" , tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);
					table.addCell(nested4);
				}else{
					//DUBAI	
					float[] widthdubai = {0.30f, 0.35f,0.35f};			
					PdfPTable nested4 = new PdfPTable(widthdubai);
					
					nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
					nested4.addCell(new Paragraph("Marsa Liner Shipping LLC", tableFont));
			        nested4.addCell(new Paragraph("", tableFont));
					
					cell11 = new PdfPCell(new Paragraph("Bank Name\n\n " , tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
							
					cell11 = new PdfPCell(new Paragraph("" , tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
									
//					cell11 = new PdfPCell(new Paragraph(""+ "\n\n ", tablenormal));
//							
//					cell11.setFixedHeight(10f);
//					nested4.addCell(cell11);
//					cell11.setHorizontalAlignment(ks);
					
					cell11 = new PdfPCell(new Paragraph(""+ "\n\n ", tablenormal));
					cell11.setFixedHeight(10f);
					nested4.addCell(cell11);
					cell11.setHorizontalAlignment(ks);
										
				    cell12 = new PdfPCell(new Paragraph("Swift Code\n\n " , tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("", tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
					
//					cell12 = new PdfPCell(new Paragraph("" , tablenormal));
//					cell12.setFixedHeight(10f);
//					nested4.addCell(cell12);
//					cell12.setHorizontalAlignment(ks);
					
					cell12 = new PdfPCell(new Paragraph("" , tablenormal));
					cell12.setFixedHeight(10f);
					nested4.addCell(cell12);
					cell12.setHorizontalAlignment(ks);
													

													
													
					cell13 = new PdfPCell(new Paragraph("For USD Remittance:\n\n " , tableFont));
					cell13.setFixedHeight(10f);
			        nested4.addCell(cell13);
				    cell13.setHorizontalAlignment(ks);
														
								

					cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
					cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
					
					cell13 = new PdfPCell(new Paragraph(" \n\n " , tablenormal));
					cell13.setFixedHeight(10f);
					nested4.addCell(cell13);
					cell13.setHorizontalAlignment(ks);
																
													

				    cell14 = new PdfPCell(new Paragraph("USD Account Number\n\n ",  tablenormal));
					cell14.setFixedHeight(10f);
					nested4.addCell(cell14);
					cell14.setHorizontalAlignment(ks);
																	
											

				    cell14 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
					cell14.setFixedHeight(10f);
					nested4.addCell(cell14);
					cell14.setHorizontalAlignment(ks);
					
//					cell14 = new PdfPCell(new Paragraph("" , tablenormal));
//					cell14.setFixedHeight(10f);
//					nested4.addCell(cell14);
//					cell14.setHorizontalAlignment(ks);
					
					cell14 = new PdfPCell(new Paragraph("" , tablenormal));
					cell14.setFixedHeight(10f);
					nested4.addCell(cell14);
					cell14.setHorizontalAlignment(ks);
																			
													
					cell15= new PdfPCell(new Paragraph("IBAN Number (USD A/c)\n\n " , tablenormal));
				    cell15.setFixedHeight(10f);
				    nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);
																				
														

					cell15 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
					cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
					cell15.setHorizontalAlignment(ks);
					
//  				    cell15 = new PdfPCell(new Paragraph("" , tablenormal));
//			        cell15.setFixedHeight(10f);
//					nested4.addCell(cell15);
//				    cell15.setHorizontalAlignment(ks);
					
					cell15 = new PdfPCell(new Paragraph("" , tablenormal));
			        cell15.setFixedHeight(10f);
					nested4.addCell(cell15);
				    cell15.setHorizontalAlignment(ks);
																						
																						
																						
				    cell16= new PdfPCell(new Paragraph("" , tablenormal));
				    cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
				    cell16.setHorizontalAlignment(ks);
																							
																	

					cell16 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks);
					
//					cell16 = new PdfPCell(new Paragraph(""+ " \n\n " , tablenormal));
//							
//					cell16.setFixedHeight(10f);
//					nested4.addCell(cell16);
//					cell16.setHorizontalAlignment(ks);
					
					cell16 = new PdfPCell(new Paragraph(""+ " \n\n " , tablenormal));
					cell16.setFixedHeight(10f);
					nested4.addCell(cell16);
					cell16.setHorizontalAlignment(ks);
																									
					cell17= new PdfPCell(new Paragraph("" , tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
				    cell17.setHorizontalAlignment(ks);
																										
																				

				    cell17 = new PdfPCell(new Paragraph("\n\n",  tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
					cell17.setHorizontalAlignment(ks);
					
//					cell17 = new PdfPCell(new Paragraph("" , tablenormal));
//					cell17.setFixedHeight(10f);
//					nested4.addCell(cell17);
//					cell17.setHorizontalAlignment(ks);
					
					cell17 = new PdfPCell(new Paragraph("" , tablenormal));
					cell17.setFixedHeight(10f);
					nested4.addCell(cell17);
					cell17.setHorizontalAlignment(ks);
																												
																
													
					cell18= new PdfPCell(new Paragraph("For AED Remittance:\n\n ", tableFont));
					cell18.setFixedHeight(10f);
					nested4.addCell(cell18);
					cell18.setHorizontalAlignment(ks);
																													
																							

					cell18= new PdfPCell(new Paragraph("  \n\n " , tablenormal));
					cell18.setFixedHeight(10f);
					nested4.addCell(cell18);
					cell18.setHorizontalAlignment(ks);
					
					cell18 = new PdfPCell(new Paragraph("  \n\n " , tablenormal));
					cell18.setFixedHeight(10f);
				    nested4.addCell(cell18);
					cell18.setHorizontalAlignment(ks);
																															
					cell19= new PdfPCell(new Paragraph("AED Account Number\n\n " , tablenormal));
					cell19.setFixedHeight(10f);
					nested4.addCell(cell19);
					cell19.setHorizontalAlignment(ks);
																																
																										

				   cell19= new PdfPCell(new Paragraph("", tablenormal));
				   cell19.setFixedHeight(10f);
				   nested4.addCell(cell19);
				   cell19.setHorizontalAlignment(ks);
				   
//				   cell19 = new PdfPCell(new Paragraph("" , tablenormal));
//				   cell19.setFixedHeight(10f);
//				   nested4.addCell(cell19);
//				   cell19.setHorizontalAlignment(ks);
				   
				   cell19 = new PdfPCell(new Paragraph("" , tablenormal));
				   cell19.setFixedHeight(10f);
				   nested4.addCell(cell19);
				   cell19.setHorizontalAlignment(ks);
																																		
													
													
													
					cell10= new PdfPCell(new Paragraph("IBAN Number (AED A/c)\n\n ", tablenormal));
				    cell10.setFixedHeight(10f);
					nested4.addCell(cell10);
					cell10.setHorizontalAlignment(ks);
																																			
																													

			       cell10= new PdfPCell(new Paragraph("" , tablenormal));
			       cell10.setFixedHeight(10f);
				   nested4.addCell(cell10);
				   cell10.setHorizontalAlignment(ks);
				   
//				   cell10 = new PdfPCell(new Paragraph("" , tablenormal));
//			       cell10.setFixedHeight(10f);
//				   nested4.addCell(cell10);
//				   cell10.setHorizontalAlignment(ks);
				   
				   cell10 = new PdfPCell(new Paragraph("" , tablenormal));
			       cell10.setFixedHeight(10f);
				   nested4.addCell(cell10);
				   cell10.setHorizontalAlignment(ks);
																																					
													
				   table.addCell(nested4);	

				}

			}else if("C0002".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter())){
				//INDIA
				st1.append(""); 
				st1.append(""); 
				st1.append(""); 
				st1.append(""); 
				st1.append(""); 
				st1.append(""); 
				st1.append(""); 
			}
			else if( ("C0028".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter()) || "C0003".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter()) ) && !objGeneralInvoiceBean.getLocation().equals("MALAYSIA") && !objGeneralInvoiceBean.getInvoiceNo().contains("MAGI")){
                 //SINGAPORE
		
				
				
				float[] widthmalaysia = {0.30f, 0.35f};
				PdfPTable nested4 = new PdfPTable(widthmalaysia);
				nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
				nested4.addCell(new Paragraph("", tableFont));
		        //nested4.addCell(new Paragraph("", tableFont));
				
				cell12 = new PdfPCell(new Paragraph("Beneficiary Address\n\n " , tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell12 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell11 = new PdfPCell(new Paragraph("Bank Name\n\n " , tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
				cell11 = new PdfPCell(new Paragraph(""+ "\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
						
				//cell11 = new PdfPCell(new Paragraph("" , tablenormal));
				//cell11.setFixedHeight(10f);
				//nested4.addCell(cell11);
				//cell11.setHorizontalAlignment(ks);
								
//				cell11 = new PdfPCell(new Paragraph(""+ "\n\n ", tablenormal));
//				cell11.setFixedHeight(10f);
//				nested4.addCell(cell11);
//				cell11.setHorizontalAlignment(ks);
									
			    cell12 = new PdfPCell(new Paragraph("Bank Address\n\n " , tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell12 = new PdfPCell(new Paragraph("" , tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				//cell12 = new PdfPCell(new Paragraph("", tablenormal));
				//cell12.setFixedHeight(10f);
				//nested4.addCell(cell12);
				//cell12.setHorizontalAlignment(ks);
				
//				cell12 = new PdfPCell(new Paragraph("BUILDING NO.4, THIRD FLOOR, BAY SQUARE, BUSINESS BAY, DUBAI UAE\n\n " , tablenormal));
//				cell12.setFixedHeight(10f);
//				nested4.addCell(cell12);
//				cell12.setHorizontalAlignment(ks);
				
				
				cell14 = new PdfPCell(new Paragraph("USD Account Number\n\n ", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);
				
				cell14 = new PdfPCell(new Paragraph("", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				//cell14 = new PdfPCell(new Paragraph("", tablenormal));
				//cell14.setFixedHeight(10f);
				//nested4.addCell(cell14);
				//cell14.setHorizontalAlignment(ks);
				
//				cell14 = new PdfPCell(new Paragraph("", tablenormal));
//				cell14.setFixedHeight(10f);
//				nested4.addCell(cell14);
//				cell14.setHorizontalAlignment(ks);
												
				cell12 = new PdfPCell(new Paragraph("Swift Code\n\n " , tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell12 = new PdfPCell(new Paragraph("" , tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
													
			    
				//cell12 = new PdfPCell(new Paragraph("" , tablenormal));
				//cell12.setFixedHeight(10f);
				//nested4.addCell(cell12);
				//cell12.setHorizontalAlignment(ks);
				
//				cell12 = new PdfPCell(new Paragraph("" , tablenormal));
//				cell12.setFixedHeight(10f);
//				nested4.addCell(cell12);
//				cell12.setHorizontalAlignment(ks);
				
				
//				cell14 = new PdfPCell(new Paragraph("IBAN Number (USD)\n\n ", tablenormal));
//				cell14.setFixedHeight(10f);
//				nested4.addCell(cell14);
//				cell14.setHorizontalAlignment(ks);
//				
//				//cell14 = new PdfPCell(new Paragraph(" \n\n ", tablenormal));
//				//cell14.setFixedHeight(10f);
//				//nested4.addCell(cell14);
//				//cell14.setHorizontalAlignment(ks);
//				
//				cell14 = new PdfPCell(new Paragraph("", tablenormal));
//				cell14.setFixedHeight(10f);
//				nested4.addCell(cell14);
//				cell14.setHorizontalAlignment(ks);

															
				cell13 = new PdfPCell(new Paragraph("For USD Remittance:\n\n ", tableFont));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);		
				
				//cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				//cell13.setFixedHeight(10f);
				//nested4.addCell(cell13);
				//cell13.setHorizontalAlignment(ks);
				
				cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				
				
				cell12 = new PdfPCell(new Paragraph("" , tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell2 = new PdfPCell(new Paragraph("", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);
				
				cell2 = new PdfPCell(new Paragraph("", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);
				
				cell2 = new PdfPCell(new Paragraph("", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				//cell2 = new PdfPCell(new Paragraph("", tablenormal));
				//cell2.setFixedHeight(10f);
				//nested4.addCell(cell2);
				//cell2.setHorizontalAlignment(ks);
				
//				cell2 = new PdfPCell(new Paragraph("", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);

				cell2 = new PdfPCell(new Paragraph("", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);
				
				cell2 = new PdfPCell(new Paragraph("", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				//cell2 = new PdfPCell(new Paragraph("", tablenormal));
				//cell2.setFixedHeight(10f);
				//nested4.addCell(cell2);
				//cell2.setHorizontalAlignment(ks);
				
//				cell2 = new PdfPCell(new Paragraph("", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
				
				cell13 = new PdfPCell(new Paragraph("For USD Remittance:\n\n ", tableFont));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);
				
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);

				cell16 = new PdfPCell(new Paragraph("SGD Account Number\n\n ", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);
				
				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

//				cell16 = new PdfPCell(new Paragraph("", tablenormal));
//				cell16.setFixedHeight(10f);
//				nested4.addCell(cell16);
//				cell16.setHorizontalAlignment(ks);
//				
//				cell16 = new PdfPCell(new Paragraph("", tablenormal));
//				cell16.setFixedHeight(10f);
//				nested4.addCell(cell16);
//				cell16.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("Bank Code:\n\n ", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);
				
//				cell17 = new PdfPCell(new Paragraph("", tablenormal));
//				cell17.setFixedHeight(10f);
//				nested4.addCell(cell17);
//				cell17.setHorizontalAlignment(ks);
				
                cell17 = new PdfPCell(new Paragraph("Branch Code: \n\n ", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);
				
//				cell17 = new PdfPCell(new Paragraph("", tablenormal));
//				cell17.setFixedHeight(10f);
//				nested4.addCell(cell17);
//				cell17.setHorizontalAlignment(ks);
//
//				cell17 = new PdfPCell(new Paragraph("Beneficiary Address\n\n ", tablenormal));
//				cell17.setFixedHeight(10f);
//				nested4.addCell(cell17);
//				cell17.setHorizontalAlignment(ks);
//
//				cell17 = new PdfPCell(new Paragraph("\n\n", tablenormal));
//				cell17.setFixedHeight(10f);
//				nested4.addCell(cell17);
//				cell17.setHorizontalAlignment(ks);
//				
//				cell17 = new PdfPCell(new Paragraph("", tablenormal));
//				cell17.setFixedHeight(10f);
//				nested4.addCell(cell17);
//				cell17.setHorizontalAlignment(ks);
				
				table.addCell(nested4);
				
				/*
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append(" \n");
				st1.append(" For USD Remittance\n");
				st1.append("");
				st1.append(" For SGD Remittance\n");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
				*/
				
			}
			
			else if("C0004".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter())){
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
			}
			else if("C0007".equalsIgnoreCase(objGeneralInvoiceBean.getPayerPaymentCenter())){
				//SRI LANKA
				
				float[] widt1h5 = {  0.5f };
				PdfPTable nested43 = new PdfPTable(widt1h5);
				PdfPCell cell1134;
				cell1134 = new PdfPCell(new Paragraph("" , tableFontredbold));
				cell1134.setFixedHeight(20f);
				nested43.addCell(cell1134);
				cell1134.setHorizontalAlignment(ks);
				table.addCell(nested43);
				
				float[] width5 = {  0.1f };
				PdfPTable nested44 = new PdfPTable(width5);
				
				cell11 = new PdfPCell(new Paragraph("" , tablenormal));
				cell11.setFixedHeight(10f);
				nested44.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
						
				 cell12 = new PdfPCell(new Paragraph("" , tablenormal));
				cell12.setFixedHeight(10f);
				nested44.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell13 = new PdfPCell(new Paragraph("" , tablenormal));
				cell13.setFixedHeight(10f);
				nested44.addCell(cell13);
			    cell13.setHorizontalAlignment(ks);
													
				cell14 = new PdfPCell(new Paragraph("",  tablenormal));
				cell14.setFixedHeight(10f);
				nested44.addCell(cell14);
				cell14.setHorizontalAlignment(ks);
																
				cell15= new PdfPCell(new Paragraph("\n\n " , tablenormal));
			    cell15.setFixedHeight(10f);
			    nested44.addCell(cell15);
				cell15.setHorizontalAlignment(ks);
																						
				cell17= new PdfPCell(new Paragraph("\n\n " , tablenormal));
				cell17.setFixedHeight(10f);
				nested44.addCell(cell17);
			    cell17.setHorizontalAlignment(ks);
			    table.addCell(nested44);

			}
			
			
			else if ("AMERICA".equals(objGeneralInvoiceBean.getLocation())) {
				
				st1.append("  Marsa");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");

				// nested41.addCell(new Paragraph(st1.toString(), tablenormal));

			} 
							
									
									

			nested41.addCell(new Paragraph(st1.toString(), tablenormal));
			cell2 = new PdfPCell(new Paragraph("     "));
			int valigment = Element.ALIGN_MIDDLE;
			int haligment = Element.ALIGN_CENTER;
			int haligment2 = Element.ALIGN_RIGHT;

			cell2.setVerticalAlignment(valigment);
			cell2.setHorizontalAlignment(haligment2);

//			cell2.setBorder(0);

			nested42.addCell(cell2);
			table.addCell(nested41);
//			nested4.addCell(nested41);
//			nested4.addCell(nested42);
			
			
			


			table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));
			table.addCell("\n");
			// table.addCell("\n");
			// table.addCell("\n");
			// table.addCell("\n");
			PdfPTable nested5 = new PdfPTable(1);
			StringBuffer st2 = new StringBuffer();
			/*
			 * st2.append(generalInvoice.getFooteraddr() + "\n");
			 * st2.append("Tel.:" + generalInvoice.getFooterph_no() + " FAX:" +
			 * generalInvoice.getFooterfax_no() + " e-mail :" +
			 * generalInvoice.getFootermail() + "\n");
			 */
			// st2.append("Website:www.simatech.com\n");
			Anchor anchor = new Anchor("Website:www.marsaocean.com", FontFactory.getFont(FontFactory.HELVETICA, 8, Font.UNDERLINE, new Color(0, 0, 0)));

			anchor.setReference("http://www.marsaocean.com");

			// st2.append(anchor);
			PdfPCell cell3 = new PdfPCell(new Paragraph(st2.toString(), tablenormal));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nested5.addCell(cell3);
			cell3 = new PdfPCell(new Paragraph(anchor));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nested5.addCell(cell3);
			// nested5.addCell(anchor);
			table.addCell(nested5);
			table.setTotalWidth(800);
			// table.writeSelectedRows(0, -1, 0, 600,
			// writer.getDirectContent());
			document.add(table);
			
			//////////Included FOr Singapore Only - Including BL details like Freight Invoice - Iffah////
			
			if (objGeneralInvoiceBean.getInvoiceNo().contains("SIGI") && billofLading.getBillNo() !=null) {

				document = generatebldoc2NewAddition(document, billofLading, objGeneralInvoiceBean, path2, objGeneralInvoiceBean.getPayerPaymentCenter());
                document = generatetermsStringNewAddition(document, tableFont);
                document.newPage();
			}
			else{
//                document.newPage();

				System.out.println("GI Mail- SIGI-Non BL Related");
			}
			
		} catch (DocumentException de) {
			System.err.println(de.getMessage());
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		try{
			
			if(contr_slotmsg_list !=null){
				if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0)
				 {
//				document.newPage();
				document = generatedcontainerdoc2(document,
				contr_slotmsg_list); 
				} 
			}
			
			
		}catch(Exception e){
			e.printStackTrace();
		}
	

		/* try { String BLgenerated = generalInvoice.getBlgenerated(); String
		 * compcode = generalInvoice.getCompanyCode(); if
		 * ("Y".equals(BLgenerated)) { if ("C0006".equals(compcode)) {
		 * 
		 * if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0)
		 * { document.newPage(); document = generatedcontainerdoc2(document,
		 * contr_slotmsg_list); } } }
		 * 
		 * } catch (DocumentException de) { System.err.println(de.getMessage());
		 * }
		 */
		// step 5: we close the document
		document.close();

		return sFinalOutputPath;
	
	
		
	}

	@Override
	public GeneralInvoiceResultBean saveAutoGeneralInvoice(GeneralInvoiceBean objGeneralInvoiceBean, String userId, String string) {
		
		return objGeneralInvoiceDao.saveAutoGeneralInvoice(objGeneralInvoiceBean, userId, string);
	}
	
	@Override
	public GeneralInvoiceResultBean saveAutoGIFinal(GeneralInvoiceBean objGeneralInvoiceBean, String userId, String string) {
		
		return objGeneralInvoiceDao.saveAutoGIFinal(objGeneralInvoiceBean, userId, string);
	}
	
	@Override
	public String generatedcontainerdoc1(String filepath, String fileNme, PrintGeneralInvoiceBean objGeneralInvoiceBean,List contr_slotmsg_list) {
		String filepathName ="";
		try {
			// Create HSSFWork Book
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			XSSFFont font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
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
			XSSFFont font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet(objGeneralInvoiceBean.getInvoiceNo());
			setExcelMainHeader(objGeneralInvoiceBean,excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, subHeaderStyle,objGeneralInvoiceBean,contr_slotmsg_list);
			String 	fileName = objGeneralInvoiceBean.getInvoiceNo();

			/*if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "PendingCNStackInvoice";
			}*/
			 filepathName = writeExcel(objGeneralInvoiceBean,workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return filepathName;

	}
	
	private void setExcelMainHeader(PrintGeneralInvoiceBean objGeneralInvoiceBean,XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 12));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue(objGeneralInvoiceBean.getInvoiceNo());

	}
	
	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle,PrintGeneralInvoiceBean objGeneralInvoiceBean,List contr_slotmsg_list) {
		try {
			
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			XSSFFont font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle merge_style = workbook.createCellStyle();
			XSSFFont fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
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
			XSSFFont font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			XSSFFont font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);

			font5.setFontHeightInPoints((short) 10);
			my_style4.setFont(font5);
			my_style4.setWrapText(true);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillBackgroundColor(IndexedColors.RED.getIndex());
			my_style4.setFillPattern(CellStyle.ALIGN_FILL);
			
			XSSFCellStyle totalStyle = workbook.createCellStyle();
			XSSFFont font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			XSSFFont font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			
			int rCount1 = 2 ;
			Row row1 = excelsheet.createRow((short) rCount1);
			int count1_test = 4;
			Cell cell1_test = row1.createCell(count1_test++);
			cell1_test.setCellStyle(my_style2);
			cell1_test.setCellValue("");
			Cell cell1_test1 = row1.createCell(count1_test++);
			cell1_test1.setCellStyle(my_style2);
			cell1_test1.setCellValue(objGeneralInvoiceBean.getMloName());
			
			count1_test = 7;
            Cell cell1_test11 = row1.createCell(count1_test++);
			cell1_test11.setCellStyle(my_style2);
			cell1_test11.setCellValue("Customer");
			Cell cell1_test91 = row1.createCell(count1_test++);
			cell1_test91.setCellStyle(my_style2);
			cell1_test91.setCellValue(objGeneralInvoiceBean.getCustomerName());
			
			int rCount2 =3;
			Row row2 = excelsheet.createRow((short) rCount2);
			int count1_tst= 4;
			Cell cell1_test2 = row2.createCell(count1_tst++);
			cell1_test2.setCellStyle(my_style2);
			cell1_test2.setCellValue("");
			Cell cell1_test3 = row2.createCell(count1_tst++);
			cell1_test3.setCellStyle(my_style2);
			cell1_test3.setCellValue(objGeneralInvoiceBean.getCustomerAddress());
			
			count1_test = 7;
            Cell cell1_test17 = row2.createCell(count1_test++);
			cell1_test17.setCellStyle(my_style2);
			cell1_test17.setCellValue("Invoice No");
			Cell cell1_test15 = row2.createCell(count1_test++);
			cell1_test15.setCellStyle(my_style2);
			cell1_test15.setCellValue(objGeneralInvoiceBean.getInvoiceNo());
			
			
			int rCount3 =4;
			Row row3 = excelsheet.createRow((short) rCount3);
			int count1_tst5=4;
			Cell cell1_test5 = row3.createCell(count1_tst5++);
			cell1_test5.setCellStyle(my_style2);
			cell1_test5.setCellValue("");
			Cell cell1_test6 = row3.createCell(count1_tst5++);
			cell1_test6.setCellStyle(my_style2);
			cell1_test6.setCellValue(objGeneralInvoiceBean.getCustomerAddress1());
			
			count1_test = 7;
            Cell cell1_test12 = row3.createCell(count1_test++);
            cell1_test12.setCellStyle(my_style2);
            cell1_test12.setCellValue("Invoice Date");
			Cell cell1_test115 = row3.createCell(count1_test++);
			cell1_test115.setCellStyle(my_style2);
			cell1_test115.setCellValue(objGeneralInvoiceBean.getInvoiceDate());
			 
			int rCount4 =5;
			Row row4 = excelsheet.createRow((short) rCount4);
			int count1_tst7=4;
			Cell cell1_test51 = row4.createCell(count1_tst7++);
			cell1_test51.setCellStyle(my_style2);
			cell1_test51.setCellValue("Tel No :");
			Cell cell1_test61 = row4.createCell(count1_tst7++);
			cell1_test61.setCellStyle(my_style2);
			cell1_test61.setCellValue(objGeneralInvoiceBean.getCustomerPhoneNo());
			
			count1_test = 7;
            Cell cell1_test112 = row4.createCell(count1_test++);
            cell1_test112.setCellStyle(my_style2);
            cell1_test112.setCellValue("BL No");
			Cell cell1_test151 = row4.createCell(count1_test++);
			cell1_test151.setCellStyle(my_style2);
			cell1_test151.setCellValue(objGeneralInvoiceBean.getBl());
			
			int rCount5 =6;
			Row row5 = excelsheet.createRow((short) rCount5);
			int count1_tst8=4;
			Cell cell1_test71 = row5.createCell(count1_tst8++);
			cell1_test71.setCellStyle(my_style2);
			cell1_test71.setCellValue("E-mail :");
			Cell cell1_test72 = row5.createCell(count1_tst8++);
			cell1_test72.setCellStyle(my_style2);
			cell1_test72.setCellValue(objGeneralInvoiceBean.getCustomerEmail());
			
			count1_test = 7;
            Cell cell1_test121 = row5.createCell(count1_test++);
            cell1_test121.setCellStyle(my_style2);
            cell1_test121.setCellValue("Ex Voyage");
			Cell cell1_test19 = row5.createCell(count1_test++);
			cell1_test19.setCellStyle(my_style2);
			cell1_test19.setCellValue(objGeneralInvoiceBean.getExvoyage());
			
			
			int rCount6 =7;
			Row row6 = excelsheet.createRow((short) rCount6);
			int count1_tst9=4;
			Cell cell1_test711 = row6.createCell(count1_tst9++);
			cell1_test711.setCellStyle(my_style2);
			cell1_test711.setCellValue("VAT Reg. No.:");
			Cell cell1_test721 = row6.createCell(count1_tst9++);
			cell1_test721.setCellStyle(my_style2);
			cell1_test721.setCellValue(objGeneralInvoiceBean.getVatno());
			
			count1_test = 7;
            Cell cell1_test18 = row6.createCell(count1_test++);
            cell1_test18.setCellStyle(my_style2);
            cell1_test18.setCellValue("Loading Vessel");
			Cell cell1_test911 = row6.createCell(count1_test++);
			cell1_test911.setCellStyle(my_style2);
			cell1_test911.setCellValue(objGeneralInvoiceBean.getVesselName());
			
			int rCount7 =8;
			Row row7 = excelsheet.createRow((short) rCount7);
			int count1_tst10=4;
			Cell cell1_test712 = row7.createCell(count1_tst10++);
			cell1_test712.setCellStyle(my_style2);
			cell1_test712.setCellValue("");
			Cell cell1_test012 = row7.createCell(count1_tst10++);
			cell1_test012.setCellStyle(my_style2);
			cell1_test012.setCellValue("");
			
			count1_test = 7;
            Cell cell1_test118 = row7.createCell(count1_test++);
            cell1_test118.setCellStyle(my_style2);
            cell1_test118.setCellValue("Loading Voyage");
			Cell cell1_test101 = row7.createCell(count1_test++);
			cell1_test101.setCellStyle(my_style2);
			cell1_test101.setCellValue(objGeneralInvoiceBean.getVoyage());
			
			int rCount8 =9;
			Row row8 = excelsheet.createRow((short) rCount8);
			int count1_tst11=4;
			Cell cell1_test312 = row8.createCell(count1_tst11++);
			cell1_test312.setCellStyle(my_style2);
			cell1_test312.setCellValue("");
			Cell cell1_test102 = row8.createCell(count1_tst11++);
			cell1_test102.setCellStyle(my_style2);
			cell1_test102.setCellValue("");
			
			count1_test = 7;
            Cell cell1_test108 = row8.createCell(count1_test++);
            cell1_test108.setCellStyle(my_style2);
            cell1_test108.setCellValue("Sailing Date");
			Cell cell1_test109 = row8.createCell(count1_test++);
			cell1_test109.setCellStyle(my_style2);
			cell1_test109.setCellValue(objGeneralInvoiceBean.getSailingDate());
			
			
			/*int rCount12 =12;
			Row row8 = excelsheet.createRow((short) rCount12);
			int count1_tst11=3;
			Cell cell1_test7 = row8.createCell(count1_tst11++);
			cell1_test7.setCellStyle(my_style2);
			cell1_test7.setCellValue("Voyage");
			Cell cell1_test21 = row8.createCell(count1_tst11++);
			cell1_test21.setCellStyle(my_style2);
			cell1_test21.setCellValue(objGeneralInvoiceBean.getVoyage());
			
			int rCount13 =13;
			Row row9 = excelsheet.createRow((short) rCount13);
			int count1_tst12=3;
			Cell cell1_test17 = row9.createCell(count1_tst12++);
			cell1_test17.setCellStyle(my_style2);
			cell1_test17.setCellValue("Pol");
			Cell cell1_test22 = row9.createCell(count1_tst12++);
			cell1_test22.setCellStyle(my_style2);
			cell1_test22.setCellValue(objGeneralInvoiceBean.getPol()); 	*/
			
		/*	int rCount14 =14;
			Row row10 = excelsheet.createRow((short) rCount14);
			int count1_tst14=3;
			Cell count1_tst3 = row8.createCell(count1_tst14++);
			count1_tst3.setCellStyle(my_style2);
			count1_tst3.setCellValue("Pol");
			Cell cell1_test4 = row8.createCell(count1_tst14++);
			cell1_test4.setCellStyle(my_style2);
			cell1_test4.setCellValue(objGeneralInvoiceBean.getPol());
		*/
//			Row row1 = excelsheet.createRow((short) rCount1);
//			int count = 0;
//			
//			
//			
//			Cell cell= row1.createCell(count++);
//			cell.setCellStyle(my_style2);
//			cell.setCellValue((String.valueOf(objGeneralInvoiceBean.getCompanyAddress())));
//			
//			cell = row1.createCell(count++);
//			cell.setCellStyle(my_style2);
//			cell.setCellValue(String.valueOf(objGeneralInvoiceBean.getVoyage()));
//			
//			cell = row1.createCell(count++);
//			cell.setCellStyle(my_style2);
//			cell.setCellValue(checkNullString(String.valueOf(objGeneralInvoiceBean.getInvoiceDate())));
//			
//			cell = row1.createCell(count++);
//			cell.setCellStyle(my_style2);
//			cell.setCellValue(checkNullString(String.valueOf(objGeneralInvoiceBean.getInvoiceNo())));
//			
//			cell = row1.createCell(count++);
//			cell.setCellStyle(my_style2);
//			cell.setCellValue(checkNullString(String.valueOf(objGeneralInvoiceBean.getVatno())));
//			
//			cell = row1.createCell(count++);
//			cell.setCellStyle(my_style2);
//			cell.setCellValue(checkNullString(String.valueOf(objGeneralInvoiceBean.getCompanyFaxNo())));
//			
//			cell = row1.createCell(count++);
//			cell.setCellStyle(my_style2);
//			cell.setCellValue(checkNullInteger(String.valueOf(objGeneralInvoiceBean.getCompanyPhoneNo())));
//			
//			cell = row1.createCell(count++);
//			cell.setCellStyle(my_style2);
//			cell.setCellValue(checkNullInteger(String.valueOf(objGeneralInvoiceBean.getBlRelated())));
//			
		/*	cell = row1.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(checkNullString(String.valueOf(objGeneralInvoiceBean.getImco())));
			
			cell = row1.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(checkNullString(String.valueOf(objGeneralInvoiceBean.getRefer())));	
			
			cell = row1.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(checkNullString(String.valueOf(objGeneralInvoiceBean.getRemarks())));
			
			cell = row1.createCell(count++);
			cell.setCellStyle(my_style2);
			cell.setCellValue(checkNullString(String.valueOf(objGeneralInvoiceBean.getSlotloss())));
			*/
		

			rCount1 = rCount1 + 1;
		
		
			int rCount = 12;
			
			Iterator itc = contr_slotmsg_list.iterator();
			int s = 1;
			while (itc.hasNext()) {
				SlotMessageDtlBean slotMessageDtl = (SlotMessageDtlBean) itc.next();
				Row row = excelsheet.createRow((short) rCount);
				int count1 = 0;
				Cell cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue((String.valueOf(s)));
				
				
				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue((String.valueOf(slotMessageDtl.getVoyage())));
				
				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(String.valueOf(slotMessageDtl.getMloname()));
				
				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullString(String.valueOf(slotMessageDtl.getPol())));
				
				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullString(String.valueOf(slotMessageDtl.getPod())));
				
				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullString(String.valueOf(slotMessageDtl.getContainerType())));
				
				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullString(String.valueOf(slotMessageDtl.getContainerNO())));
				
				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullInteger(String.valueOf(slotMessageDtl.getSlotsize())));
				
				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullInteger(String.valueOf(slotMessageDtl.getWeight())));
				
				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullString(String.valueOf(slotMessageDtl.getImco())));
				
				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullString(String.valueOf(slotMessageDtl.getRefer())));	
				
				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullString(String.valueOf(slotMessageDtl.getRemarks())));
				
				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullString(String.valueOf(slotMessageDtl.getSlotloss())));
				
			
				s++;

				rCount = rCount + 1;
			
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
		/*	Row row1 = excelsheet.createRow((short) 11);

			excelsheet.addMergedRegion(new CellRangeAddress(0, 5, 0, 10));
			Cell cell = row1.createCell((short) 11);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("CONTAINERS DETAILS");
		*/

			int count = 0;

			Row row = excelsheet.createRow((short) 11);
			row.setHeight((short) 1000);
			subHeaderStyle.setWrapText(true);

			Cell cell1 = row.createCell(count++);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("S.NO");

			cell1 = row.createCell(count++);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Voyage");

			cell1 = row.createCell(count++);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue( "Customer");

			cell1 = row.createCell(count++);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("POL");
			
			cell1 = row.createCell(count++);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("POD");


			cell1 = row.createCell(count++);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("TYPE");

			cell1 = row.createCell(count++);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Container No");

			cell1 = row.createCell(count++);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Size");

			cell1 = row.createCell(count++);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Weight");
			
			cell1 = row.createCell(count++);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("IMCO");
			
			cell1 = row.createCell(count++);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("REFER");
			
			cell1 = row.createCell(count++);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Remarks");
			
			cell1 = row.createCell(count++);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Slot Loss");
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	

	private String writeExcel(PrintGeneralInvoiceBean objGeneralInvoiceBean,XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals(objGeneralInvoiceBean.getInvoiceNo())) {
			fileName = filePath + filePathName + ".xlsx";
		} else {
			fileName = filePath + objGeneralInvoiceBean.getInvoiceNo()+".xlsx";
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
return fileName ;
	}
	private String checkNullInteger(String value) {

		String t = "0";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}
public String checkNullString(String value) {
	try {
		value = value == null || value.equals("null") ? "" : value;
	} catch (Exception e) {

		return value;
	}

	return value;
}

@Override
public GeneralInvoiceBean getDFBlList(String voyageCode,String customer, String subslot) {
	return objGeneralInvoiceDao.getDFBlList(  voyageCode,customer, subslot);
}

@Override
public GeneralInvoiceBean getDFBlListByInvoiceNo(String invoiceNo) {
	return objGeneralInvoiceDao.getDFBlListByInvoiceNo(  invoiceNo);
}

@Override
public GeneralInvoiceBean getSelectedDFBlListByInvoiceNo(String invoiceNo) {
	return objGeneralInvoiceDao.getSelectedDFBlListByInvoiceNo(  invoiceNo);
}

@Override
public  GeneralInvoiceResultBean allocateDfBL(GeneralInvoiceBean objGeneralInvoiceBean) {
	return objGeneralInvoiceDao.allocateDfBL(  objGeneralInvoiceBean) ;
}

@Override
public boolean checkMalaysianService(String serviceCode,String userId) throws Exception {
	return objGeneralInvoiceDao.checkMalaysianService(serviceCode,userId);
}

@Override
public boolean checkCCGService(String invoiceCode) throws Exception {
	return objGeneralInvoiceDao.checkCCGService(invoiceCode);
}

@Override
public boolean sigiService(String invoiceCode) throws Exception {
	return objGeneralInvoiceDao.sigiService(invoiceCode);
}

@Override
public InvoiceIssuerProfile getGeneralInvoiceIssuerProfile(String invoiceNo, boolean draft) {
	return objGeneralInvoiceDao.getGeneralInvoiceIssuerProfile(invoiceNo, draft);
}

@Override
public boolean checkCCGServiceDraft(String invoiceCode) throws Exception {
	return objGeneralInvoiceDao.checkCCGServiceDraft(invoiceCode);
}

@Override
public boolean checkHAPGroupInvoice(String invoiceCode) throws Exception {
	return objGeneralInvoiceDao.checkHAPGroupInvoice(invoiceCode);
}

@Override
public String getWorkOrderNo(String blNo) {
	return objGeneralInvoiceDao.getWorkOrderNo(blNo);
}


@Override
public List<GeneralInvoiceBean> getGeneralInvoiceDraftList() {
	// TODO Auto-generated method stub
	return objGeneralInvoiceDao.getGeneralInvoiceDraftList();
}


@Override
public List<GeneralInvoiceBean> getdraftfilterlist(String type) {
	// TODO Auto-generated method stub
	return objGeneralInvoiceDao.getdraftfilterlist(type);
}


@Override
public GeneralInvoiceBean getdraftView(String draftno) {
	// TODO Auto-generated method stub
	return objGeneralInvoiceDao.getdraftView(draftno);
}


@Override
public GeneralInvoiceResultBean saveDraft(GeneralInvoiceBean objBean) {
	// TODO Auto-generated method stub
	return objGeneralInvoiceDao.saveDraft(objBean);
}


@Override
public List<GeneralInvoiceBean> getMloListNew(String sCustomerCode, String sPol) {
	// TODO Auto-generated method stub
	return objGeneralInvoiceDao.getMloListNew(sCustomerCode,sPol);
}


@Override
public String getMaerskGroupInvoiceNo(String debitNoteNo) {
	// TODO Auto-generated method stub
	return objGeneralInvoiceDao.getMaerskGroupInvoiceNo(debitNoteNo);
}

@Override
public GeneralInvoiceResultBean submitEInvoice(String invoiceNo) {
	// TODO Auto-generated method stub
	return objGeneralInvoiceDao.submitEInvoice(invoiceNo);
}

@Override
public GeneralInvoiceResultBean cancelInvoice(String uuid) {
	// TODO Auto-generated method stub
	return objGeneralInvoiceDao.cancelInvoice(uuid);
}

@Override
public GeneralInvoiceResultBean submitinvoiceProd(String invoiceNo) {
	// TODO Auto-generated method stub
	return objGeneralInvoiceDao.submitinvoiceProd(invoiceNo);
}

@Override
public GeneralInvoiceResultBean cancelInvoiceProd(String uuid) {
	// TODO Auto-generated method stub
	return objGeneralInvoiceDao.cancelInvoiceProd(uuid);
}
	
}