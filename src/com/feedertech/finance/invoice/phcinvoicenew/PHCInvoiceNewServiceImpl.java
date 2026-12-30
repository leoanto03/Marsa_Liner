package com.feedertech.finance.invoice.phcinvoicenew;

import java.awt.Color;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.JasperConstants;
import com.feedertech.finance.invoice.BillOfLadingBean;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.phcinvoice.PHCInvoiceBeanNew;
import com.feedertech.finance.phcinvoice.PHCInvoiceDAONew;
import com.lowagie.text.Anchor;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

/**
 * This class Dispatches the user's service according to the service, it
 * redirects to DAOImpl class via DAO Interface
 * 
 * example the action may be get,add,update,delete and so on.
 * 
 * @author raghavan
 * @version 1.0
 * @revision 12-June-2015; Created
 */
@Transactional
@Service
public class PHCInvoiceNewServiceImpl implements PHCInvoiceNewService {

	@Autowired
	PHCInvoiceNewDAO objPHCInvoiceDAO;

	@Autowired
	PHCInvoiceDAONew phcInvoiceDAONew;
	
	@Autowired
	PHCInvoiceNewDAO objPHCInvoiceNewDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Override
	public List<PHCInvoiceNewBean> getAcctHeadComboList() {
		return objPHCInvoiceDAO.getAcctHeadComboList();
	}

	@Override
	public List<PHCInvoiceNewBean> getInvoiceNoList(String sAcctHeadCode) {
		return objPHCInvoiceDAO.getInvoiceNoList(sAcctHeadCode);
	}

	@Override
	public List<PHCInvoiceNewBean> getVoyageList(String sVesslCode,String basedon) {
		return objPHCInvoiceDAO.getVoyageList(sVesslCode,basedon);
	}

	@Override
	public List<PHCInvoiceNewBean> getPortList(String sVesslCode) {
		return objPHCInvoiceDAO.getPortList(sVesslCode);
	}

	@Override
	public List<PHCInvoiceNewBean> getVesselphcList() {
		return objPHCInvoiceDAO.getVesselphcList();
	}
	
	
	

	@Override
	public List<PHCInvoiceNewBean> getPortphcList() {
		return objPHCInvoiceDAO.getPortphcList();
	}
	@Override
	public String getPHCRate(PHCInvoiceNewDetailBean objPHCInvoiceDetailBean) {
		return objPHCInvoiceDAO.getPHCRate(objPHCInvoiceDetailBean);
	}

	@Override
	public PHCInvoiceNewBean getFeeRate(PHCInvoiceNewBean objPHCInvoiceBean) {
		return objPHCInvoiceDAO.getFeeRate(objPHCInvoiceBean);
	}

	@Override
	public List<PHCInvoiceNewBean> getPHCInvoiceList(int limit, int offset, String formCode, String userId,String basedon) {
		return objPHCInvoiceDAO.getPHCInvoiceList(limit, offset, formCode, userId,basedon);
	}

	@Override
	public List<PHCInvoiceNewBean> saveCRData(PHCInvoiceNewBean objPHCInvoiceBean, String userId) {
		return objPHCInvoiceDAO.savePHCInvoiceData(objPHCInvoiceBean, userId);
	}

	@Override
	public PHCInvoiceNewBean getPHCInvoiceForView(String phcinvoiceNo) {
		return objPHCInvoiceDAO.getPHCInvoiceForView(phcinvoiceNo);
	}

	@Override
	public PHCInvoiceNewBean getVesselVoyageDetail(String invoiceNumber) {
		// TODO Auto-generated method stub
		return objPHCInvoiceDAO.getVesselVoyageDetail(invoiceNumber);
	}

	
	@Override
	public List<PHCInvoiceNewBean> getBlList(PHCFilterBean objPHCInvoiceBean) {
		return objPHCInvoiceDAO.getBlList(objPHCInvoiceBean);
	}

	@Override
	public List<PHCInvoiceNewBean> getPayerList(PHCFilterBean objPHCInvoiceBean) {
		return objPHCInvoiceDAO.getPayerList(objPHCInvoiceBean);
	}

	@Override
	public List<PHCInvoiceNewBean> getMloList(PHCFilterBean objPHCInvoiceBean) {
		return objPHCInvoiceDAO.getMloList(objPHCInvoiceBean);
	}

	@Override
	public String checkPayerForIndiaBankDetails(String phcInvoiceNo) {
		return objPHCInvoiceDAO.checkPayerForIndiaBankDetails(phcInvoiceNo);
	}

	@Override
	public PHCInvoiceNewResultBean sendMailForPHCInvoice(String phcInvoiceNo, String compCode,String mailId,String UserId, String selectedInvDropDown) {
//		ServletContext context = request.getServletContext();
		String[] emailIds = null;
		String payerAttachFileFormat;
		Boolean paymentCheck =false;

		String compLoc = compCode;

		PHCInvoiceNewResultBean iResultBean = new PHCInvoiceNewResultBean();
		iResultBean.setSuccess(false);
		iResultBean.setPhcInvoice(objPHCInvoiceDAO.getPHCInvoiceForView(phcInvoiceNo));
		String payerShortName = objPHCInvoiceDAO.getUserPayerId(iResultBean.getPhcInvoice().getPayerAcctCode(), "payer");
		paymentCheck = objPHCInvoiceDAO.checkPayment(phcInvoiceNo);
		if(paymentCheck==false){
		try{
		File fc = null;
		String path = ConfigurationProps.exportFilesPath;

		Email email = null;
		payerAttachFileFormat = objPHCInvoiceDAO.getFileAttachedformat(phcInvoiceNo);
		BufferedWriter fileOut = null;
		String userMailId = "";
 		userMailId = "appsupport@marsaocean.com";
		String payerMailId = objPHCInvoiceDAO.getUserMailId(iResultBean.getPhcInvoice().getPayerAcctCode(), "payer");

		String currentdate = CommonUtil.getCurrentDate();

  			payerMailId = "appsupport@marsaocean.com,"+mailId+","+userMailId+","+payerMailId;
			String id = new String(userMailId);
			int index = id.indexOf('@');
			String ext = id.substring(index + 1);
			System.out.println(ext); 
			emailIds = payerMailId.split(",");
 			email = new Email();
			email.setFromEmailAddress(userMailId);
			email.setToEmailAddress(emailIds);
			
 		if ("EDI".equals(payerAttachFileFormat)) {
			email.setSubject("AESIM-" + currentdate + " Voyage :" + iResultBean.getPhcInvoice().getVoyage());
			email.setBodyText("Invoice No: " + phcInvoiceNo + "\nInvoice details :");
		} else {
			email.setSubject("Invoice No: " + phcInvoiceNo + " Voyage :" + iResultBean.getPhcInvoice().getVoyage());
			email.setBodyText("Invoice details :");
		}
		if (!"".equals(userMailId) && !"".equals(emailIds)) {

		}

		if ("HTML".equals(payerAttachFileFormat)) {
			int seq = objPHCInvoiceDAO.insertMailSentDetails(phcInvoiceNo,UserId, payerAttachFileFormat + selectedInvDropDown,
					userMailId, payerMailId);
			GeneratedHTMLFormat(phcInvoiceNo, compCode, selectedInvDropDown, email, seq);
			iResultBean.setSuccess(true);

		} else if ("PDF".equals(payerAttachFileFormat)) {
			int seq = objPHCInvoiceDAO.insertMailSentDetails(phcInvoiceNo, UserId, payerAttachFileFormat + selectedInvDropDown,
					userMailId, payerMailId);
			GeneratedPHCInvoicePDFformat(phcInvoiceNo, compLoc, payerShortName, selectedInvDropDown, email, seq);
			// objPHCInvoiceDAO.sendMailPDF(phcInvoiceNo, compLoc,
			// selectedInvDropDown, email, seq);
			System.out.println("PHC INVOICE MAIL SENT-"+phcInvoiceNo);
			iResultBean.setSuccess(true);

		}
		}catch(Exception e){
			e.printStackTrace();
		}
		}
		return iResultBean;
	}

	/**
	 * generated PDF Format
	 * 
	 * @param phcInvoiceNo
	 * @param compLoc
	 * @param selectedInvDropDown
	 * @param selectedInvDropDown
	 * @param email
	 * @param seq
	 * @param context
	 */
	private void GeneratedPHCInvoicePDFformat(String phcInvoiceNo, String compLoc, String payerShortName, String selectedDropDown, Email email,
			int seq) {

		BillOfLadingBean billofLading = new BillOfLadingBean();
		boolean bl_realted_flag = false;

	//	String path = "F:\\uploads\\";
	String path = ConfigurationProps.phcInvoiceFilesPath;

		List<Invoice> searchList = new ArrayList();
		List<PHCInvoiceNewDetailBean> containerSlotMsgList = new ArrayList();
		PHCInvoiceNewBean invoice = objPHCInvoiceDAO.getPHCInvoiceForView(phcInvoiceNo);

		String payer_For_India_Bank_Details = checkPayerForIndiaBankDetails(phcInvoiceNo);
		System.out.println("payer_For_India_Bank_Details pdf=" + payer_For_India_Bank_Details);
		invoice.setPaymentCenter(payer_For_India_Bank_Details);
		List<Invoice> list = new ArrayList<>();

		containerSlotMsgList = invoice.getSlotMsgList();
		// containerSlotMsgList = invoicedao.slotmessagedtlList(invoice, list);

		path = path + invoice.getVoyage() + "/" + payerShortName.trim() + "/" + phcInvoiceNo + "/";
		System.out.println("Usd PDF" + path);

		String mloId = invoice.getCustomerCode();
		String payerId = invoice.getPayerAcctCode();

		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}

		Document document = new Document(PageSize.A4, 2, 2, 2, 2);
		Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
		Font font1 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 6);
		try {

			PdfWriter writer = null;
			if (selectedDropDown.equals("both")) {
				writer = PdfWriter.getInstance(document, new FileOutputStream(path + phcInvoiceNo + "BOTH.pdf"));
			} else if (selectedDropDown.equals("usd")) {
				writer = PdfWriter.getInstance(document, new FileOutputStream(path + phcInvoiceNo + "USD.pdf"));
			} else if (selectedDropDown.equals("local")) {
				writer = PdfWriter.getInstance(document, new FileOutputStream(path + phcInvoiceNo + "LOCAL.pdf"));
			}
			document.open();
			String path2 = ConfigurationProps.phcInvoiceFilesPath;
//			String path2 = "/home/paragon/";
			// String path2 = "D//";
			if ("DUBAI".equals(invoice.getLocationName())) {
//				String logoImageDubai = context.getRealPath(JasperConstants.LOGO_IMAGE_DUBAI_PATH);
				Image img = Image.getInstance("https://80.227.247.14:8041/MARSALINER"+JasperConstants.LOGO_IMAGE_DUBAI_PATH);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			} else if ("MUMBAI".equals(invoice.getLocationName())) {
//				String logoImageMumbai = context.getRealPath(JasperConstants.LOGO_IMAGE_MUMBAI_PATH);
				Image img = Image.getInstance("https://80.227.247.14:8041/MARSALINER"+JasperConstants.LOGO_IMAGE_MUMBAI_PATH);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			} else if ("SINGAPORE".equals(invoice.getLocationName())) {
//				String logoImageSingapore = context.getRealPath(JasperConstants.LOGO_IMAGE_SINGAPORE_PATH);
				Image img = Image.getInstance("https://80.227.247.14:8041/MARSALINER"+JasperConstants.LOGO_IMAGE_DUBAI_PATH);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); // img.scalePercent(100,
				document.add(img);
			} else if ("AMERICA".equals(invoice.getLocationName())) {
//				String logoImageAmerica = context.getRealPath(JasperConstants.LOGO_IMAGE_AMERICA_PATH);
				Image img = Image.getInstance("https://80.227.247.14:8041/MARSALINER"+JasperConstants.LOGO_IMAGE_AMERICA_PATH);
				img.setAbsolutePosition(20, 780);
				img.scaleAbsolute(180, 40);
				img.setAlignment(Image.LEFT | Image.UNDERLYING); //
				img.scalePercent(100, 60);
				document.add(img);
			}

			/** Start */
			PdfPTable table = new PdfPTable(1);
			table.getDefaultCell().setBorder(0);
			table.setWidthPercentage(90f);
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
//			table.addCell(new Paragraph("GST Reg. NO :  \n", font1));
			table.addCell(new Paragraph("TAX INVOICE \n", font8));

			table.addCell("");

			float[] widthHeader = { 0.45f, 0.05f, 0.45f };
			PdfPTable nestedCommon = new PdfPTable(widthHeader);
			nestedCommon.getDefaultCell().setBorder(0);
			PdfPTable nestedLeft1 = new PdfPTable(1);
			// PdfPCell cell = new PdfPCell();
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

			PdfPTable nestedaddLeft = new PdfPTable(1);
			nestedaddLeft.getDefaultCell().setBorder(0);
			String CO = "";
			if(invoice.getCfPayer()!=null && invoice.getCfPayer().equals("Y")){
				nestedaddLeft.addCell(new Paragraph(invoice.getCustomerName(), tableFont));
				CO = "C/O ";
			}
			nestedaddLeft.addCell(new Paragraph(invoice.getAccountName(), tableFont));
			nestedaddLeft.addCell(new Paragraph(invoice.getPayerAddress(), tableFont));
			nestedaddLeft.addCell(new Paragraph(invoice.getPayerAddress1(), tableFont));

			nestedaddLeft.addCell(new Paragraph("Fax No :" + CommonUtil.returnEmptyForNull(invoice.getPayerFaxNo()), tableFont));
			nestedaddLeft.addCell(new Paragraph("Tel No :" + CommonUtil.returnEmptyForNull(invoice.getPayerTelNo()), tableFont));
			nestedLeft1.addCell(nestedaddLeft);
			nestedCommon.addCell(nestedLeft1);
			nestedCommon.addCell("");

			PdfPTable nestedRight2 = new PdfPTable(1);
			PdfPTable nestedAddRight = new PdfPTable(2);
			nestedAddRight.getDefaultCell().setBorder(0);
			nestedAddRight.addCell(new Paragraph("Customer", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getCustomerName()), tableFont));
			nestedAddRight.addCell(new Paragraph("Inv. No", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getPHCInvoiceCode()), tableFont));
			nestedAddRight.addCell(new Paragraph("Inv. Date", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getPHCInvoiceDate()), tableFont));

			nestedAddRight.addCell(new Paragraph("Vessel", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getVesselName()), tableFont));

			nestedAddRight.addCell(new Paragraph("Voyage", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getVoyage()), tableFont));

			nestedAddRight.addCell(new Paragraph("Sector", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getSectorCode() + " - " + invoice.getSectorName()), tableFont));

			nestedAddRight.addCell(new Paragraph("Invoice No", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getInvoiceNo()), tableFont));

			nestedAddRight.addCell(new Paragraph("B/L No", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getBlNo()), tableFont));
			
			nestedAddRight.addCell(new Paragraph("Sailing Date", tableFont));
			nestedAddRight.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getSailingDate()), tableFont));
			
			nestedRight2.addCell(nestedAddRight);
			nestedCommon.addCell(nestedRight2);

			table.addCell(nestedCommon);
			table.addCell("");
			PdfPCell cell2;
			if(selectedDropDown.equalsIgnoreCase("USD")){
			float[] widthDtl = { 0.8f, 0.20f };
			PdfPTable nestedTblHeader = new PdfPTable(widthDtl);
			nestedTblHeader.addCell(new Paragraph("Description of Charges", tableFont));
			nestedTblHeader.addCell(new Paragraph("BC Amount-" + "(" + invoice.getCompanyCurrency() + ")", tableFont));
//			nestedTblHeader.addCell(new Paragraph("TC Amount-" + invoice.getCurrencyCode(), tableFont));

			Iterator<PHCInvoiceNewDetailBean> it = invoice.getPhcInvQtyDescList().iterator();
			StringBuffer std = new StringBuffer();
			int countDtl = 1;
			while (it.hasNext()) {
				PHCInvoiceNewDetailBean invoiceDtl = it.next();
				String acchead = invoiceDtl.getAccountHeadName();
				int slno = countDtl;
				String pol = invoiceDtl.getPol();
				if (!"".equals(acchead) && acchead != null) {
					if (slno != 1) {
						std.append("\n\n");
					} // serial num not empty
					if (!"".equals(pol) && pol != null) {
						std.append("Subject :" + invoiceDtl.getPolISOCode() + " - " + invoiceDtl.getPodISOCode() + "\n");
					}
				} // acc head not empty
				std.append(invoiceDtl.getAccountHeadName() + " ");
				std.append("\n " + invoiceDtl.getDescription());
				countDtl++;
			} // while close

			cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			nestedTblHeader.addCell(cell2);
			StringBuffer stamt = new StringBuffer();
			Iterator<PHCInvoiceNewDetailBean> its = invoice.getPhcInvQtyDescList().iterator();
			int countDtls = 1;
			while (its.hasNext()) {
				PHCInvoiceNewDetailBean invoiceDtl1 = its.next();
				if (invoiceDtl1.getBcamount() > 0) {
					String acchead = invoiceDtl1.getAccountHeadName();
					int slno = countDtls;
					String pol = invoiceDtl1.getPol();
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamt.append("\n\n");
						} // serial num not empty
						if (slno != 1) {
							stamt.append("\n\n");
						}
					} // acchead not empty
					stamt.append(invoiceDtl1.getBcamount());
					stamt.append("\n ");
				}

			} // while close

//			int countDtl2 = 1;
//			StringBuffer stamtl = new StringBuffer();
//			Iterator<PHCInvoiceNewDetailBean> it2 = invoice.getPhcInvQtyDescList().iterator();
//			while (it2.hasNext()) {
//				PHCInvoiceNewDetailBean invoiceDtl2 = it2.next();
//				if (invoiceDtl2.getTcamount() > 0) {
//					String acchead = invoiceDtl2.getAccountHeadName();
//					int slno = countDtl2;
//					String pol = invoiceDtl2.getPol();
//					if (!"".equals(acchead) && acchead != null) {
//						if (slno == 1) {
//							stamtl.append("\n\n");
//						} // serial num not empty
//						if (slno != 1) {
//							stamtl.append("\n\n");
//						}
//					} // acchead not empty
//					stamtl.append(invoiceDtl2.getTcamount());
//					stamtl.append("\n");
//					countDtl2++;
//				}
//
//			} // while close

			int ks = Element.ALIGN_RIGHT;
			cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
//			cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
//			cell2.setFixedHeight(270f);
//			cell2.setHorizontalAlignment(ks);
//			nestedTblHeader.addCell(cell2);
			nestedTblHeader.addCell(new Paragraph("Total", tableFont));
			cell2 = new PdfPCell(new Paragraph(String.valueOf(invoice.getTotalbc()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
//			cell2 = new PdfPCell(new Paragraph(String.valueOf(invoice.getTotaltc()), tableFont));
//			cell2.setHorizontalAlignment(ks);
//
//			nestedTblHeader.addCell(cell2);

			nestedTblHeader.addCell(new Paragraph("GST @ 0%       : " + " " + "                     						 ", tableFont));

			cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			
//			cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
//			cell2.setHorizontalAlignment(ks);
//			nestedTblHeader.addCell(cell2);

			nestedTblHeader.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

			cell2 = new PdfPCell(new Paragraph(String.valueOf(invoice.getTotalbc()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			
//			cell2 = new PdfPCell(new Paragraph(String.valueOf(invoice.getTotaltc()), tableFont));
//			cell2.setHorizontalAlignment(ks);
//			nestedTblHeader.addCell(cell2);
			
			table.addCell(nestedTblHeader);
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(invoice.getBcamountWords() + " \n", tablenormal));
		}else if(selectedDropDown.equalsIgnoreCase("Local")){

			float[] widthDtl = { 0.8f,0.2f };
			PdfPTable nestedTblHeader = new PdfPTable(widthDtl);
			nestedTblHeader.addCell(new Paragraph("Description of Charges", tableFont));
//			nestedTblHeader.addCell(new Paragraph("BC Amount-" + "(" + invoice.getCompanyCurrency() + ")", tableFont));
			nestedTblHeader.addCell(new Paragraph("TC Amount-" + invoice.getCurrencyCode(), tableFont));

			Iterator<PHCInvoiceNewDetailBean> it = invoice.getPhcInvQtyDescList().iterator();
			StringBuffer std = new StringBuffer();
			int countDtl = 1;
			while (it.hasNext()) {
				PHCInvoiceNewDetailBean invoiceDtl = it.next();
				String acchead = invoiceDtl.getAccountHeadName();
				int slno = countDtl;
				String pol = invoiceDtl.getPol();
				if (!"".equals(acchead) && acchead != null) {
					if (slno != 1) {
						std.append("\n\n");
					} // serial num not empty
					if (!"".equals(pol) && pol != null) {
						std.append("Subject :" + invoiceDtl.getPolISOCode() + " - " + invoiceDtl.getPodISOCode() + "\n");
					}
				} // acc head not empty
				std.append(invoiceDtl.getAccountHeadName() + " ");
				std.append("\n " + invoiceDtl.getDescription());
				countDtl++;
			} // while close

			cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			nestedTblHeader.addCell(cell2);
//			StringBuffer stamt = new StringBuffer();
//			Iterator<PHCInvoiceNewDetailBean> its = invoice.getPhcInvQtyDescList().iterator();
//			int countDtls = 1;
//			while (its.hasNext()) {
//				PHCInvoiceNewDetailBean invoiceDtl1 = its.next();
//				if (invoiceDtl1.getBcamount() > 0) {
//					String acchead = invoiceDtl1.getAccountHeadName();
//					int slno = countDtls;
//					String pol = invoiceDtl1.getPol();
//					if (!"".equals(acchead) && acchead != null) {
//						if (slno == 1) {
//							stamt.append("\n\n");
//						} // serial num not empty
//						if (slno != 1) {
//							stamt.append("\n\n");
//						}
//					} // acchead not empty
//					stamt.append(invoiceDtl1.getBcamount());
//					stamt.append("\n ");
//				}
//
//			} // while close

			int countDtl2 = 1;
			StringBuffer stamtl = new StringBuffer();
			Iterator<PHCInvoiceNewDetailBean> it2 = invoice.getPhcInvQtyDescList().iterator();
			while (it2.hasNext()) {
				PHCInvoiceNewDetailBean invoiceDtl2 = it2.next();
				if (invoiceDtl2.getTcamount() > 0) {
					String acchead = invoiceDtl2.getAccountHeadName();
					int slno = countDtl2;
					String pol = invoiceDtl2.getPol();
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamtl.append("\n\n");
						} // serial num not empty
						if (slno != 1) {
							stamtl.append("\n\n");
						}
					} // acchead not empty
					stamtl.append(invoiceDtl2.getTcamount());
					stamtl.append("\n");
					countDtl2++;
				}

			} // while close

			int ks = Element.ALIGN_RIGHT;
//			cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
//			cell2.setFixedHeight(270f);
//			cell2.setHorizontalAlignment(ks);
//			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			nestedTblHeader.addCell(new Paragraph("Total", tableFont));
//			cell2 = new PdfPCell(new Paragraph(String.valueOf(invoice.getTotalbc()), tableFont));
//			cell2.setHorizontalAlignment(ks);
//			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(String.valueOf(invoice.getTotaltc()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nestedTblHeader.addCell(cell2);

			nestedTblHeader.addCell(new Paragraph("GST @ 0%       : " + " " + "                     						 ", tableFont));

//			cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
//			cell2.setHorizontalAlignment(ks);
//			nestedTblHeader.addCell(cell2);
			
			cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);

			nestedTblHeader.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

//			cell2 = new PdfPCell(new Paragraph(String.valueOf(invoice.getTotalbc()), tableFont));
//			cell2.setHorizontalAlignment(ks);
//			nestedTblHeader.addCell(cell2);
			
			cell2 = new PdfPCell(new Paragraph(String.valueOf(invoice.getTotaltc()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			
			table.addCell(nestedTblHeader);
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(invoice.getTcamountWords() + " \n", tablenormal));

		
		}else {
			float[] widthDtl = { 0.7f, 0.15f, 0.15f };
			PdfPTable nestedTblHeader = new PdfPTable(widthDtl);
			nestedTblHeader.addCell(new Paragraph("Description of Charges", tableFont));
			nestedTblHeader.addCell(new Paragraph("BC Amount-" + "(" + invoice.getCompanyCurrency() + ")", tableFont));
			nestedTblHeader.addCell(new Paragraph("TC Amount-" + invoice.getCurrencyCode(), tableFont));

			
			Iterator<PHCInvoiceNewDetailBean> it = invoice.getPhcInvQtyDescList().iterator();
			StringBuffer std = new StringBuffer();
			int countDtl = 1;
			while (it.hasNext()) {
				PHCInvoiceNewDetailBean invoiceDtl = it.next();
				String acchead = invoiceDtl.getAccountHeadName();
				int slno = countDtl;
				String pol = invoiceDtl.getPol();
				if (!"".equals(acchead) && acchead != null) {
					if (slno != 1) {
						std.append("\n\n");
					} // serial num not empty
					if (!"".equals(pol) && pol != null) {
						std.append("Subject :" + invoiceDtl.getPolISOCode() + " - " + invoiceDtl.getPodISOCode() + "\n");
					}
				} // acc head not empty
				std.append(invoiceDtl.getAccountHeadName() + " ");
				std.append("\n " + invoiceDtl.getDescription());
				countDtl++;
			} // while close

			cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			nestedTblHeader.addCell(cell2);
			StringBuffer stamt = new StringBuffer();
			Iterator<PHCInvoiceNewDetailBean> its = invoice.getPhcInvQtyDescList().iterator();
			int countDtls = 1;
			while (its.hasNext()) {
				PHCInvoiceNewDetailBean invoiceDtl1 = its.next();
				if (invoiceDtl1.getBcamount() > 0) {
					String acchead = invoiceDtl1.getAccountHeadName();
					int slno = countDtls;
					String pol = invoiceDtl1.getPol();
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamt.append("\n\n");
						} // serial num not empty
						if (slno != 1) {
							stamt.append("\n\n");
						}
					} // acchead not empty
					stamt.append(invoiceDtl1.getBcamount());
					stamt.append("\n ");
				}

			} // while close

			int countDtl2 = 1;
			StringBuffer stamtl = new StringBuffer();
			Iterator<PHCInvoiceNewDetailBean> it2 = invoice.getPhcInvQtyDescList().iterator();
			while (it2.hasNext()) {
				PHCInvoiceNewDetailBean invoiceDtl2 = it2.next();
				if (invoiceDtl2.getTcamount() > 0) {
					String acchead = invoiceDtl2.getAccountHeadName();
					int slno = countDtl2;
					String pol = invoiceDtl2.getPol();
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							stamtl.append("\n\n");
						} // serial num not empty
						if (slno != 1) {
							stamtl.append("\n\n");
						}
					} // acchead not empty
					stamtl.append(invoiceDtl2.getTcamount());
					stamtl.append("\n");
					countDtl2++;
				}

			} // while close

			int ks = Element.ALIGN_RIGHT;
			cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			nestedTblHeader.addCell(new Paragraph("Exchange Rate : " + invoice.getExchangeRate() + "                     						 Total", tableFont));
			cell2 = new PdfPCell(new Paragraph(String.valueOf(invoice.getTotalbc()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(String.valueOf(invoice.getTotaltc()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nestedTblHeader.addCell(cell2);

			nestedTblHeader.addCell(new Paragraph("GST @ 0%       : " + " " + "                     						 ", tableFont));

			cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			
			cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);

			nestedTblHeader.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

			cell2 = new PdfPCell(new Paragraph(String.valueOf(invoice.getTotalbc()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			
			cell2 = new PdfPCell(new Paragraph(String.valueOf(invoice.getTotaltc()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nestedTblHeader.addCell(cell2);
			
			table.addCell(nestedTblHeader);
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(invoice.getBcamountWords() + " \n" + invoice.getTcamountWords() + " \n", tablenormal));

		}
			table.addCell("\n");
			table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
			table.addCell("\n");
			Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

			table.addCell(new Paragraph("Bank Details :IBAN is mandatory while remitting in UAE", fontk));
			table.addCell("\n");
			float[] width3 = { 0.6f, 0.4f };
			PdfPTable nestedBankDtls = new PdfPTable(width3);
			nestedBankDtls.getDefaultCell().setBorder(0);
			PdfPTable nestedBankDtlsNonDubai = new PdfPTable(1);
			PdfPTable nestedBankDtlsDubai = new PdfPTable(2);
			PdfPTable nestedForSignature = new PdfPTable(1);
			nestedForSignature.getDefaultCell().setBorder(0);
			StringBuffer st1 = new StringBuffer();
			StringBuffer st11 = new StringBuffer();
			
			int ks = Element.ALIGN_RIGHT;
			if("C0003".equals(payer_For_India_Bank_Details)){
				
				float[] widthmalaysia = {0.30f, 0.35f};
				PdfPTable nested4 = new PdfPTable(widthmalaysia);
				nested4.addCell(new Paragraph("", tableFont));
				nested4.addCell(new Paragraph("", tableFont));


				cell2 = new PdfPCell(new Paragraph("" , tablenormal));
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

				cell2 = new PdfPCell(new Paragraph("", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				cell2 = new PdfPCell(new Paragraph("", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				cell2 = new PdfPCell(new Paragraph("", tableFont));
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

				cell2 = new PdfPCell(new Paragraph("", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				cell2 = new PdfPCell(new Paragraph("", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				cell2 = new PdfPCell(new Paragraph("", tableFont));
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

				cell2 = new PdfPCell(new Paragraph("", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				cell2 = new PdfPCell(new Paragraph("", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				table.addCell(nested4);
				
//				float[] widthmalaysia = {0.30f, 0.35f};
//				PdfPTable nested4 = new PdfPTable(widthmalaysia);
//				nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
//				nested4.addCell(new Paragraph("", tableFont));
//		        //nested4.addCell(new Paragraph("", tableFont));
//				
//				cell2 = new PdfPCell(new Paragraph("Bank Name\n\n " , tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//						
//
//
//
//
//
//				cell2 = new PdfPCell(new Paragraph("\n"+ "\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//			    cell2 = new PdfPCell(new Paragraph("Bank Address\n\n " , tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//
//				//cell2.setFixedHeight(10f);
//				//nested4.addCell(cell2);
//				//cell2.setHorizontalAlignment(ks);
//				
//				cell2 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//												
//				cell2 = new PdfPCell(new Paragraph("Swift Code\n\n " , tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//													
//			    
//
//
//
//
//
//				cell2 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//				
//				cell2 = new PdfPCell(new Paragraph("USD Account Number\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				//cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				//cell2.setFixedHeight(10f);
//				//nested4.addCell(cell2);
//				//cell2.setHorizontalAlignment(ks);
//				
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//				
//				
//				
//				cell2 = new PdfPCell(new Paragraph("IBAN Number (USD)\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//				
//				//cell2 = new PdfPCell(new Paragraph(" \n\n ", tablenormal));
//				//cell2.setFixedHeight(10f);
//				//nested4.addCell(cell2);
//				//cell2.setHorizontalAlignment(ks);
//				
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//															
//				cell2 = new PdfPCell(new Paragraph("For USD Remittance:\n\n ", tableFont));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);		
//				
//				//cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				//cell2.setFixedHeight(10f);
//				//nested4.addCell(cell2);
//				//cell2.setHorizontalAlignment(ks);
//				
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				
//				
//
//				cell2 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//
//
//
//
//
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//
//				//cell2.setFixedHeight(10f);
//				//nested4.addCell(cell2);
//				//cell2.setHorizontalAlignment(ks);
//				
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
				
//				cell2 = new PdfPCell(new Paragraph("For SGD Remittance:\n\n ", tableFont));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//				
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("SGD Account Number\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//				
//				cell2 = new PdfPCell(new Paragraph("", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("\n\n", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//				
//				cell2 = new PdfPCell(new Paragraph("", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("\n\n", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//				
//				cell2 = new PdfPCell(new Paragraph("", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("Beneficiary Address\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("\n\n", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//				
//				cell2 = new PdfPCell(new Paragraph("", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
				
				
				
				/*
				*/

				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));

			}
			else{
				float[] widthmalaysia = {0.30f, 0.35f};
				PdfPTable nested4 = new PdfPTable(widthmalaysia);
				nested4.addCell(new Paragraph("", tableFont));
				nested4.addCell(new Paragraph("", tableFont));
		        //nested4.addCell(new Paragraph("", tableFont));

				cell2 = new PdfPCell(new Paragraph("" , tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				//
				//
				//
				//

				cell2 = new PdfPCell(new Paragraph("\n"+ "\n\n ", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

			    cell2 = new PdfPCell(new Paragraph("Bank Address\n\n " , tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				//
				//
				//
				//

				cell2 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				cell2 = new PdfPCell(new Paragraph("Swift Code\n\n " , tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);



				//
				//
				//
				//

				cell2 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				cell2 = new PdfPCell(new Paragraph("USD Account Number\n\n ", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				//
				//
				//
				//

				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);



				cell2 = new PdfPCell(new Paragraph("IBAN Number (USD)\n\n ", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				//
				//
				//
				//

				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				cell2 = new PdfPCell(new Paragraph("For USD Remittance:\n\n ", tableFont));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				//
				//
				//
				//

				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);




				cell2 = new PdfPCell(new Paragraph("\n\n " , tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				//
				//
				//
				//

				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);

				//
				//
				//
				//

				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell2.setFixedHeight(10f);
				nested4.addCell(cell2);
				cell2.setHorizontalAlignment(ks);
				
//				cell2 = new PdfPCell(new Paragraph("For SGD Remittance:\n\n ", tableFont));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//				
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("SGD Account Number\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//				
//				cell2 = new PdfPCell(new Paragraph("", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("\n\n", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//				
//				cell2 = new PdfPCell(new Paragraph("", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("\n\n", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//				
//				cell2 = new PdfPCell(new Paragraph("", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("Beneficiary Address\n\n ", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//
//				cell2 = new PdfPCell(new Paragraph("\n\n", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
//				
//				cell2 = new PdfPCell(new Paragraph("", tablenormal));
//				cell2.setFixedHeight(10f);
//				nested4.addCell(cell2);
//				cell2.setHorizontalAlignment(ks);
				
				table.addCell(nested4);
				
				/*
				*/
				nestedBankDtlsNonDubai.addCell(new Paragraph(st1.toString(), tablenormal));
				
			}

			cell2 = new PdfPCell(new Paragraph("FOR " + invoice.getCompany()+"\n\n"+invoice.getInvCreatedUser(), tableFont));
			int valigment = Element.ALIGN_MIDDLE;
			int haligment = Element.ALIGN_CENTER;
			int haligment2 = Element.ALIGN_RIGHT;
			cell2.setVerticalAlignment(valigment);
			cell2.setHorizontalAlignment(haligment2);
			cell2.setBorder(0);

			nestedForSignature.addCell(cell2);
			/*if ("DUBAI".equals(invoice.getLocationName())) {
				nestedBankDtls.addCell(nestedBankDtlsDubai);
			} else {*/
				nestedBankDtls.addCell(nestedBankDtlsNonDubai);
		//	}
			nestedBankDtls.addCell(nestedForSignature);

			table.addCell(nestedBankDtls);

			table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));
			table.addCell("\n");

			PdfPTable nestedFooterTbl = new PdfPTable(1);
			StringBuffer st2 = new StringBuffer();
			st2.append(invoice.getCompanyAddress() + "\n");
			st2.append("Tel.: " + invoice.getCompanyPhoneNo() + "FAX: " + invoice.getCompanyFaxNo() + " e-mail: " + invoice.getCompanyEmail() + "\n");

			Anchor anchor = new Anchor("Website: www.marsaocean.com", FontFactory.getFont(FontFactory.HELVETICA, 8, Font.UNDERLINE, new Color(0, 0, 0)));
			anchor.setReference("http://www.marsaocean.com");

			PdfPCell cell3 = new PdfPCell(new Paragraph(st2.toString(), tablenormal));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nestedFooterTbl.addCell(cell3);
			cell3 = new PdfPCell(new Paragraph(anchor));
			cell3.setHorizontalAlignment(haligment);
			cell3.setBorder(0);
			nestedFooterTbl.addCell(cell3);
			table.addCell(nestedFooterTbl);
			table.setTotalWidth(800);

			document.add(table);

			if (!containerSlotMsgList.isEmpty() && containerSlotMsgList.size() != 0) {
				document.newPage();
				document = generatedPHCInvoiceContainerDocument(document, containerSlotMsgList);
			}

		} catch (DocumentException de) {
			System.err.println(de.getMessage());
			de.printStackTrace();
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		// step 5: we close the document
		document.close();

		if (invoice.getInvoiceNo() != null && !"".equals(invoice.getInvoiceNo())) {
			// do nothing here..
		}
		/** End */

		final Email emailData = email;
		final String emailAttachment = path + phcInvoiceNo + selectedDropDown.toUpperCase() + ".pdf";
		final int emailSeq = seq;

		new Thread(new Runnable() {
			@Override
			public void run() {

				try {
					MailUtility.sendMail(emailData, emailAttachment);
					if (emailSeq != 0) {
						objPHCInvoiceDAO.updateMailSentDetails(emailSeq);
					}
				} catch (Exception e) {
					
					String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
					
					try {
						objPHCInvoiceDAO.updateMailSentErrorDetails(emailSeq,error[0] + "-" + error[1]);
					} catch (Exception e1) {
						e1.printStackTrace();
					}
					
					e.printStackTrace();
				}

			}
		}).start();
		
		

	}

	/**
	 * PHC Invoice container Details - Document
	 * 
	 * @param document
	 * @param containerSlotMsgList
	 * @return
	 * @throws DocumentException
	 */
	private Document generatedPHCInvoiceContainerDocument(Document document, List<PHCInvoiceNewDetailBean> containerSlotMsgList)
			throws DocumentException {
		try {
			PdfPCell cell;
			int valigment = Element.ALIGN_MIDDLE;
			int haligment = Element.ALIGN_CENTER;
			Font tableFont = FontFactory.getFont("Helvetica", 7, Font.NORMAL, Color.black);
			Font heading = FontFactory.getFont("Helvetica", 9, Font.BOLD, Color.black);

			float[] widths = { 0.06f, 0.10f, 0.10f, 0.06f, 0.06f, 0.05f, 0.17f, 0.08f, 0.08f, 0.05f, 0.07f, 0.08f };
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			PdfPTable container = new PdfPTable(widths);
			container.setWidthPercentage(95f);
			cell = new PdfPCell(new Paragraph("CONTAINERS DETAILS", heading));
			cell.setColspan(12);

			cell.setHorizontalAlignment(haligment);
			container.addCell(cell);
			container.addCell(new Paragraph("S.NO", heading));
			container.addCell(new Paragraph("Voyage", heading));
			container.addCell(new Paragraph("MLO", heading));
			container.addCell(new Paragraph("POL", heading));
			container.addCell(new Paragraph("POD", heading));
			container.addCell(new Paragraph("TYPE", heading));
			container.addCell(new Paragraph("Container_No", heading));
			container.addCell(new Paragraph("Slot_Size", heading));
			container.addCell(new Paragraph("Weight", heading));
			container.addCell(new Paragraph("IMCO", heading));
			container.addCell(new Paragraph("REFER", heading));
			container.addCell(new Paragraph("Remarks", heading));
			Iterator itc = containerSlotMsgList.iterator();
			int s = 1;
			while (itc.hasNext()) {
				PHCInvoiceNewDetailBean slotMessageDtl = (PHCInvoiceNewDetailBean) itc.next();
				container.addCell(new Paragraph(String.valueOf(s), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getVoyageCode(), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getMloName(), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getPolISOCode(), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getPodISOCode(), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getContainerType(), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getContainerNumber(), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getSlotSize(), tableFont));
				container.addCell(new Paragraph(String.valueOf(slotMessageDtl.getWeight()), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getImcoCode(), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getRefer(), tableFont));
				container.addCell(new Paragraph(slotMessageDtl.getRemarks(), tableFont));
				s++;
			}
			document.add(container);
		} catch (DataAccessException ae) {
			ae.printStackTrace();
		}

		return document;
	}

	/**
	 * generated HTML Format
	 * 
	 * @param phcInvoiceNo
	 * @param compLoc
	 * @param userDetails
	 * @param email
	 * @param seq
	 */
	private void GeneratedHTMLFormat(String phcInvoiceNo, String compLoc, String selectedDropDown, Email email, int seq) {
		// Do Noting here -- will add code later...
	}

	@Override
	public List<CommonUtilityBean> getVoyageAllList() {
		// TODO Auto-generated method stub
		return objPHCInvoiceDAO.getVoyageList();
	}
	
	@Override
	public boolean deleteInvoice(String phcInvoiceNo) {
		boolean flag = false;
		flag = objPHCInvoiceDAO.deleteInvoice(phcInvoiceNo);
		
		return flag;
	}

	@Override
	public PHCInvoiceNewBean getPHCExchangeRate(PHCInvoiceNewBean objPHCInvoiceBean) {
		return objPHCInvoiceDAO.getPHCExchangeRate(objPHCInvoiceBean);
	}

	@Override
	public List<PendingPhcBean> viewPhcPendingList(PHCFilterBean objPHCInvoiceBean) {
		// TODO Auto-generated method stub
		return objPHCInvoiceDAO.viewPhcPendingList(objPHCInvoiceBean);
	}

	@Override
	public PHCInvoiceNewResultBean viewPhcPendingList(String blNo,Integer flag, String bookdtlid) {
		// TODO Auto-generated method stub
		return objPHCInvoiceDAO.viewPhcPendingList(blNo,flag,bookdtlid);
	}

	@Override
	public String getSlotstatus(String blNo) {
		// TODO Auto-generated method stub
		return objPHCInvoiceDAO.getSlotstatus(blNo);
	}

	@Override
	public List<PHCInvoiceNewBean> getPayerDetails(PHCFilterBean objPHCInvoiceBean) {
		// TODO Auto-generated method stub
		return objPHCInvoiceDAO.getPayerDetails(objPHCInvoiceBean);
	}

	@Override
	public List<PHCInvoiceNewBean> saveTempData(PHCInvoiceNewBean objPHCInvoiceBean, String userId,String mode) {
		// TODO Auto-generated method stub
		List<PHCInvoiceNewBean> tmpList = new ArrayList<>();
		try{
			tmpList = objPHCInvoiceDAO.saveTempData(objPHCInvoiceBean, userId,mode);
			PHCFilterBean filterBean = new PHCFilterBean();
			List<PHCInvoiceBeanNew> pendingInvoiceList =  phcInvoiceDAONew.getLoadingDetailsByBL(objPHCInvoiceBean.getBlNo());
			filterBean.setCustomerCode(objPHCInvoiceBean.getMlo());
			filterBean.setVoyage(objPHCInvoiceBean.getVoyage());
			filterBean.setPol(objPHCInvoiceBean.getPol());
			filterBean.setPod(objPHCInvoiceBean.getPod());
			filterBean.setBlNo(objPHCInvoiceBean.getBlNo());
			filterBean.setBillTerms("");
			pendingInvoiceList.get(0).setQuoteList(objPHCInvoiceNewDAO.getPayerDetails(filterBean));
			List<PHCInvoiceBeanNew> deleteList = phcInvoiceDAONew.getPendingBill(filterBean,pendingInvoiceList);
			if(deleteList!=null && deleteList.size()==0){
				phcInvoiceDAONew.getDeletePendingBill(pendingInvoiceList);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return tmpList;
	}

	@Override
	public List<PHCInvoiceNewBean> getPHCInvoiceListtemp(PHCFilterBean objPHCInvoiceBean) {
		// TODO Auto-generated method stub
		return objPHCInvoiceDAO.getPHCInvoiceListtemp(objPHCInvoiceBean);
	}

	@Override
	public List<SelectivityBean> getPayerListDtls() {
		// TODO Auto-generated method stub
		return objPHCInvoiceDAO.getPayerListDtls();
	}

	@Override
	public List<PHCInvoiceNewBean> getVoyageFilerList(String vesselCode) {
		// TODO Auto-generated method stub
		return objPHCInvoiceDAO.getVoyageFilerList(vesselCode);
	}
	

	
	@Override
	public List<PHCInvoiceNewBean> searchportDtl(PHCInvoiceNewBean objPHCInvoiceNewBean) throws Exception {
		
		return objPHCInvoiceDAO.searchportDtl(objPHCInvoiceNewBean);
	}
	


	
	@Override
	public void excellExport(PHCInvoiceNewResultBean objPHCInvoiceNewResultBean , PHCInvoiceNewBean objPHCInvoiceNewBean,
			String pdfFile) {
		String Formcode = "F0259";
		String Exporttype=".xls";
		String ExportName="";		
		
		try {
			// Blank workbook
			// HSSFWorkbook workbook = new HSSFWorkbook();

			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle my_style = workbook.createCellStyle();
			
						/*
			 * HSSFPalette palette = workbook.getCustomPalette();
			 * palette.setColorAtIndex(HSSFColor.BLUE.index, (byte) 0, // RGB
			 * red (byte) 32, // RGB green (byte) 96 // RGB blue );
			 */
			my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			XSSFFont font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLUE.index);
			font.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			// my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			XSSFFont font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLUE.index);
			font1.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			// my_style2.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style2.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			// my_style3.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style3.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			XSSFFont fonts = workbook.createFont();

			fonts.setFontName("Arial");
			fonts.setFontHeight((short) 200);
			fonts.setColor(HSSFColor.RED.index);
			fonts.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			// font3.setfonts
			fonts.setFontHeightInPoints((short) 12);
			my_style3.setFont(fonts);

			XSSFCellStyle my_style6 = workbook.createCellStyle();
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style6.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			XSSFFont font6 = workbook.createFont();

			font6.setFontName("Arial");
			font6.setFontHeight((short) 200);
			font6.setColor(HSSFColor.BLUE.index);
			font6.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font6.setFontHeightInPoints((short) 12);
			my_style6.setFont(font6);

			XSSFCellStyle my_style7 = workbook.createCellStyle();
			// my_style6.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style6.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style7.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			XSSFFont font7 = workbook.createFont();

			font7.setFontName("Arial");
			font7.setFontHeight((short) 200);
			font7.setColor(HSSFColor.BLUE.index);
			font7.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			// font3.setfonts
			font7.setFontHeightInPoints((short) 10);
			my_style7.setFont(font7);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			// my_style4.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style4.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			XSSFFont font2 = workbook.createFont();

			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style4.setFont(font2);

			/**
			 * Style For Focus on differentiate Income or Expenses
			 */
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			// my_style5.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
			// my_style5.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
			my_style5.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			XSSFFont font3 = workbook.createFont();

			font3.setFontName("Arial");
			font3.setFontHeight((short) 200);
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(XSSFFont.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);
			my_style5.setFont(font3);

			XSSFCellStyle my_style8 = workbook.createCellStyle();
			my_style8.setAlignment(XSSFCellStyle.ALIGN_LEFT);
			XSSFFont font8 = workbook.createFont();
			font2.setFontName("Arial");
			font2.setFontHeight((short) 200);
			font8.setColor(HSSFColor.RED.index);
			font2.setBoldweight(XSSFFont.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);
			my_style8.setFont(font8);
			

			// Create a blank sheet
			XSSFSheet excelSheet = null;
			
			if(objPHCInvoiceNewBean.getBasedOn().equalsIgnoreCase("PHC")) {
				ExportName="PHCInvoiceReport";
				excelSheet = workbook.createSheet("PHC  REPORT");
			}else {
				ExportName="THCInvoiceReport";
				excelSheet = workbook.createSheet("THC  REPORT");
			}
			
			// set main header
			setExcelMainHeader(excelSheet, my_style, objPHCInvoiceNewBean, my_style4);
			// set header
			setExcelHeader(excelSheet, my_style5,objPHCInvoiceNewBean);

			// set Data
			setExcelRows(workbook, excelSheet, objPHCInvoiceNewResultBean, my_style2, my_style3, my_style4, my_style5, my_style6,
					my_style7, my_style8);

			// export excell
			writeExcel(workbook, pdfFile,ExportName);

			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	private void setExcelRows(XSSFWorkbook workbook, XSSFSheet excelSheet, PHCInvoiceNewResultBean objPHCInvoiceNewResultBean,
			XSSFCellStyle my_style2, XSSFCellStyle my_style3, XSSFCellStyle my_style4, XSSFCellStyle my_style5,
			XSSFCellStyle my_style6, XSSFCellStyle my_style7, XSSFCellStyle my_style8) {
		int record = 2, sno = 1;
		try {

			for (PHCInvoiceNewBean objPHCInvoiceNewBean : objPHCInvoiceNewResultBean.getSearchList()) {

				

				CreationHelper createHelper = workbook.getCreationHelper();
				CellStyle dateCellStyle2 = workbook.createCellStyle();
				dateCellStyle2.setDataFormat(
				createHelper.createDataFormat().getFormat("dd/MM/yyyy"));
				
				DateFormat dt1 = new SimpleDateFormat("dd/MM/yyyy");

				
				
				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objPHCInvoiceNewBean.getPHCInvoiceCode());


				cell1 = row1.createCell((short) 1);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objPHCInvoiceNewBean.getPHCInvoiceDate());


				cell1 = row1.createCell((short) 2);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objPHCInvoiceNewBean.getVesselName());
				
		
				cell1 = row1.createCell((short) 3);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objPHCInvoiceNewBean.getMloName());
		
				cell1 = row1.createCell((short) 4);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objPHCInvoiceNewBean.getAccountName());
				
				

				cell1 = row1.createCell((short) 5);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objPHCInvoiceNewBean.getPol());
				
				

				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objPHCInvoiceNewBean.getPod());
				
				

				cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objPHCInvoiceNewBean.getVoyage());
				
			
		/*		cell1 = row1.createCell((short) 7);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objPHCInvoiceNewBean.getCompanyCode());
				*/
				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objPHCInvoiceNewBean.getBlNo());
				
		
				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objPHCInvoiceNewBean.getfInvoiceNo());
				
		

				cell1 = row1.createCell((short) 10);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objPHCInvoiceNewBean.getTotalBCAmount());
				
				cell1 = row1.createCell((short) 11);
				cell1.setCellStyle(my_style4);
				cell1.setCellValue(objPHCInvoiceNewBean.getTotalTCAmount());
			
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(XSSFWorkbook myWorkBook, String filePath, String exportName) {
		String l_str_file_out = filePath + "/"+exportName+".xlsx";
		FileOutputStream fileOut = null;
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

	public void setMergingStyle(Row row, XSSFCellStyle cellStyle, int start, int end) {
		for (int i = start; i <= end; i++) {
			Cell cell = row.createCell(i);
			cell.setCellStyle(cellStyle);
		}

	}

	private void setExcelHeader(XSSFSheet excelSheet, XSSFCellStyle my_style1, PHCInvoiceNewBean objPHCInvoiceNewBean) {
		try {

			Row row1 = excelSheet.createRow((short) 1);
			excelSheet.createFreezePane(0, 2);
			row1.setHeight((short) 350);

			Cell cell1 = row1.createCell((short) 0);


			cell1.setCellStyle(my_style1);
			if (objPHCInvoiceNewBean.getBasedOn().equalsIgnoreCase("PHC")) {
				cell1.setCellValue("PHC INVOICE NO");
			} else {
				cell1.setCellValue("THC INVOICE NO");
			}
			excelSheet.setColumnWidth(0, (short) ((30 * 7) / ((double) 1 / 20)));

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("INVOICE DATE");
			excelSheet.setColumnWidth(2, (short) ((30 * 7) / ((double) 1 / 20)));
			
	
			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VESSEL NAME");
			excelSheet.setColumnWidth(3, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("MLO NAME");
			excelSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PAYER NAME");
			excelSheet.setColumnWidth(4, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL");
			excelSheet.setColumnWidth(5, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POD");
			excelSheet.setColumnWidth(6, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			
			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("VOYAGE");
			excelSheet.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
			
		/*	cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("PHC COMPANY CODE");
			excelSheet.setColumnWidth(7, (short) ((30 * 7) / ((double) 1 / 20)));
			*/
			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BL NO");
			excelSheet.setColumnWidth(8, (short) ((30 * 7) / ((double) 1 / 20)));
			
			
			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("FREIGHT INVOICE NO");
			excelSheet.setColumnWidth(9, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TOTAL");
			excelSheet.setColumnWidth(10, (short) ((30 * 7) / ((double) 1 / 20)));
			
			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("TC TOTAL");
			excelSheet.setColumnWidth(11, (short) ((30 * 7) / ((double) 1 / 20)));
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelMainHeader(XSSFSheet excelSheet, XSSFCellStyle my_style,
			PHCInvoiceNewBean objPHCInvoiceNewBean, XSSFCellStyle my_style4) {
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short) 600);
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row (0-based)
															
				0, // last row (0-based)
				0, // first column (0-based)
				11 // last column (0-based)
		));

		Cell cell = row.createCell((short) 0);
		if (objPHCInvoiceNewBean.getBasedOn().equalsIgnoreCase("PHC")) {
			cell.setCellValue("PHC REPORT");
		} else {
			cell.setCellValue("THC REPORT");
		}
		cell.setCellStyle(my_style);
		setMergingStyle(row, my_style, 1, 11);
	}


	
}
