package com.feedertech.finance.creditnote;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.expresssync.ExpressAutoSync;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.approvals.disputeCorrection.DisputeCorrectionBean;
import com.feedertech.master.user.UserDetail;
import com.lowagie.text.Document;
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
public class CreditNoteServiceImpl implements CreditNoteService {

	@Autowired
	CreditNoteDAO objCreditNoteDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@Autowired
	ExpressAutoSync expressAutoSync;

	@Override
	public List<CreditNoteBean> getAcctHeadComboList(String Compcode) {
		return objCreditNoteDAO.getAcctHeadComboList(Compcode);
	}

	@Override
	public List<CreditNoteBean> getInvoiceNoList(String sAcctHeadCode) {
		return objCreditNoteDAO.getInvoiceNoList(sAcctHeadCode);
	}
	
	
	@Override
	public Invoice printInvoice(String invoiceNo, String compLoc) throws Exception {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.printInvoice(invoiceNo, compLoc);
	}

	@Override
	public Invoice printInvoice2(String invoiceNo, String compLoc) throws Exception {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.printInvoice2(invoiceNo, compLoc);
	}

	@Override
	public List<CreditNoteBean> getCreditNoteList(int limit, int offset, String formCode, String userId) {
		return objCreditNoteDAO.getCreditNoteList(limit, offset, formCode, userId);
	}

	@Override
	public List<CreditNoteBean> getCnlistEinvoice() {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.getCnlistEinvoice();
	}
	
	@Override
	public List<CreditNoteBean> getCreditNoteListNew(String vessel, String voyage, String code,String formCode, String userId) throws Exception {
		return objCreditNoteDAO.getCreditNoteListNew(vessel, voyage, code, formCode, userId);
	}
	
	@Override
	public List<CreditNoteBean> getCreditNoteListNewCN(String code,String formCode, String userId) throws Exception {
		return objCreditNoteDAO.getCreditNoteListNewCN(code, formCode, userId);
	}
	
	@Override
	public List<CreditNoteBean> getViewallCN() {
		return objCreditNoteDAO.getViewallCN();
	}
	
	

	@Override
	public List<CreditNoteBean> saveCRData(CreditNoteBean objCreditNoteBean, String userId) throws ParseException {
		return objCreditNoteDAO.saveCreditNoteData(objCreditNoteBean, userId);
	}

	@Override
	public boolean approveCreditNoteData(String creditnoteCode, String userId) {
		boolean approved = objCreditNoteDAO.approveCreditNoteData(creditnoteCode, userId);
		if (approved) {
			// Marsa Express: the approved credit note is sent by itself once this approval is committed (ExpressAutoSync)
			expressAutoSync.creditNotesApproved(creditnoteCode, userId);
		}
		return approved;
	}

	@Override
	public boolean approveCreditNoteSign(CreditNoteBean creditNoteBeans, String userId) {
		boolean done = objCreditNoteDAO.approveCreditNoteSign(creditNoteBeans, userId);
		if (done && !"R".equalsIgnoreCase(creditNoteBeans.getApproveStatus())) { // "R" = rejected on this screen
			expressAutoSync.creditNotesApproved(creditNoteBeans.getCreditNoteCode(), userId);
		}
		return done;
	}

	@Override
	public CreditNoteBean getCreditNoteForEdit(String creditCode) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.getCreditNoteForEdit(creditCode);
	}

	@Override
	public CreditNoteBean getCreditNoteForView(String creditCode) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.getCreditNoteForView(creditCode);
	}

	@Override
	public CreditNoteResultBean getVatAccountCreditNote(CreditNoteBean objCreditNoteBean) {
		return objCreditNoteDAO.getVatAccountCreditNote(objCreditNoteBean);
	}


	@Override
	public CreditNoteBean getVesselVoyageDetail(String invoiceNumber) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.getVesselVoyageDetail(invoiceNumber);
	}


	public CreditNoteBean getVesselVoyageDetailSUG(String invoiceNumber) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.getVesselVoyageDetailSUG(invoiceNumber);
	}
	@Override
	public CreditNoteBean getCreditNoteDigitalSign(String creditCode) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.getCreditNoteDigitalSign(creditCode);
	}

	@Override
	public boolean updateCRData(CreditNoteBean objCreditNoteBean, String userId) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.updateCRData(objCreditNoteBean, userId);
	}

	@Override
	public boolean deleteCreditNote(String creditCode) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.deleteCreditNote(creditCode);
	}

	@Override
	public String createPDFFormat(String creditNo, HttpServletRequest request, HttpServletResponse response, String path) {
		try {
			ServletContext context = request.getServletContext();
			CreditNoteBean creditNoteBean = new CreditNoteBean();
			CreditNoteBean signatureBean = new CreditNoteBean();
			CreditNoteBean voyageVesselBean = new CreditNoteBean();

			signatureBean = getCreditNoteDigitalSign(creditNo);

			System.out.println("DigitalSignature" + signatureBean.getApprovedSign());
			if (signatureBean.getStatus() == "false") {
				signatureBean.setDisplaySignName("REMARKS");
				signatureBean.setApprovedSign(signatureBean.getRejectedRemarks());
			}
			if (signatureBean.getStatus() == "true") {
				signatureBean.setDisplaySignName("SIGNATURE");
			}

			creditNoteBean = getCreditNoteForView(creditNo);
			Invoice invoiceResultBean = new Invoice();
			invoiceResultBean = printInvoice(creditNoteBean.getInvoiceNo(), creditNoteBean.getCompanyCode());
			if (!creditNoteBean.getInvoiceNo().contains("SUGI")) {
				voyageVesselBean = getVesselVoyageDetail(creditNoteBean.getInvoiceNo());
			} else {
				voyageVesselBean = getVesselVoyageDetailSUG(creditNo);
			}

			System.out.println("location" + invoiceResultBean.getLocationName());
			System.out.println("DigitalSignatureStatus" + signatureBean.getStatus());
			// path2="/home/sathya/raghavan/Feeder/mail";
			// String path2 =
			// "C:/Paragon/Kannan/WorkspaceParagonJAN26/feederworkingold/webapp/";
			Document document = new Document(PageSize.A4, 2, 2, 2, 2);
			Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
			path = path + "/" + creditNo + ".pdf";
			PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(path));
			document.open();
			if ("C0001".equals(invoiceResultBean.getSlInvLocation())) {

				// Image jpg = Image.getInstance(path2 + "/img" + File.separator
				// + "marsalogo.png");
				String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("C0007".equals(invoiceResultBean.getSlInvLocation())) {
				String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
				Image jpg = Image.getInstance(logoImage);
				System.out.println("logoImage:::::::::::::" + logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("MUMBAI".equals(invoiceResultBean.getLocationName())) {
				String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
				Image jpg = Image.getInstance(logoImage);
				System.out.println("logoImage:::::::::::::" + logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("SINGAPORE".equals(invoiceResultBean.getLocationName())) {
				String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
				Image jpg = Image.getInstance(logoImage);
				System.out.println("logoImage:::::::::::::" + logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "gfs_logo_sin_replace.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
																	// 60);
				document.add(jpg);

			} else if ("AMERICA".equals(invoiceResultBean.getLocationName())) {
				String logoImage = context.getRealPath("/MARSALINER/img/America_logo.jpg");
				Image jpg = Image.getInstance(logoImage);
				System.out.println("logoImage:::::::::::::" + logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "America_logo.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			}

			PdfPTable table = new PdfPTable(1);
			table.getDefaultCell().setBorder(0);
			table.setWidthPercentage(90f);
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			Font font1 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 6);

			table.addCell("\n");

			table.addCell(new Paragraph("CREDIT NOTE \n", font8));

			table.addCell("");

			float[] widths = { 0.45f, 0.05f, 0.45f };
			PdfPTable nested1 = new PdfPTable(widths);
			nested1.getDefaultCell().setBorder(0);
			PdfPTable nested11 = new PdfPTable(1);
			// PdfPCell cell = new PdfPCell();
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

			PdfPTable nestedadd = new PdfPTable(1);
			nestedadd.getDefaultCell().setBorder(0);

			nestedadd.addCell(new Paragraph(invoiceResultBean.getPayerName(), tableFont));
			nestedadd.addCell(new Paragraph(invoiceResultBean.getAddress1(), tableFont));
			nestedadd.addCell(new Paragraph(invoiceResultBean.getAddress1(), tableFont));
			nestedadd.addCell(
					new Paragraph("Fax No :" + checkNullValue(invoiceResultBean.getFaxno()) + " Tel No :" + checkNullValue(invoiceResultBean.getOfficeTelephone()), tableFont));

			nested11.addCell(nestedadd);
			nested1.addCell(nested11);
			nested1.addCell("");
			float[] width31 = { 0.13f, 0.32f };
			PdfPTable nested2 = new PdfPTable(1);
			PdfPTable nested22 = new PdfPTable(width31);
			nested22.getDefaultCell().setBorder(0);
			/*
			 * <b>Credit Note Number :${object1.creditNoteCode}<br> Date :
			 * ${object1.creditNoteDate}<br> Reference. No :
			 * ${object1.invoiceNo}<br> Voyage : ${object3.voyage}<br> Vessel :
			 * ${object3.vesselName}<br>
			 */

			nested22.addCell(new Paragraph("Credit Note No", tableFont));
			nested22.addCell(new Paragraph(": " + creditNoteBean.getCreditNoteCode() + "  Date " + creditNoteBean.getCreditNoteDate(), tableFont));

			nested22.addCell(new Paragraph("Reference. No", tableFont));
			nested22.addCell(new Paragraph(": " + creditNoteBean.getSinseqinvoiceNo(), tableFont));

			nested22.addCell(new Paragraph("Voyage", tableFont));
			nested22.addCell(new Paragraph(": " + checkNullValue(voyageVesselBean.getVoyage()) + " Vessel :" + checkNullValue(voyageVesselBean.getVesselName()), tableFont));

			// nested22.addCell(new Paragraph(" BL No.", tableFont));
			// nested22.addCell(new Paragraph(": "+creditNote.getBlno()+
			// " Sailing Date : " +creditNote.getSlDate(), tableFont));

			// nested22.addCell(new Paragraph("Exchange Rate ", tableFont));
			// nested22.addCell(
			// new Paragraph(": " + creditNote.getExchangeRate(), tableFont));
			nested2.addCell(nested22);
			nested1.addCell(nested2);
			table.addCell(nested1);
			table.addCell("");
			float[] width2 = { 0.7f, 0.15f, 0.15f };
			PdfPTable nested3 = new PdfPTable(width2);
			nested3.addCell(new Paragraph("  Description	of Charges", tableFont));
			nested3.addCell(new Paragraph(" Amount-" + creditNoteBean.getCurrencyCode(), tableFont));
			nested3.addCell(new Paragraph(" Amount-USD", tableFont));

			PdfPCell cell2;

			Iterator it = creditNoteBean.getCredittables().iterator();
			StringBuffer std = new StringBuffer();
			std.append("Subject:" + creditNoteBean.getNarration() + "\n ");
			while (it.hasNext()) {
				CreditNoteDetailBean invoice0 = (CreditNoteDetailBean) it.next();
				String acchead = invoice0.getAccountHeadName();

				if (!"".equals(acchead) && acchead != null) {

					std.append("\n");
					std.append(invoice0.getAccountHeadName());
					// std.append("\n " + invoice0.getAccountHeadName() + "");
				} // serial num not empty
				if (invoice0.getNarration() != null) {
					std.append("\n " + invoice0.getNarration() + "\n");
				} else {
					std.append("\n ");
				}

			} // while close
			cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));

			cell2.setFixedHeight(270f);

			nested3.addCell(cell2);
			StringBuffer stamt = new StringBuffer();
			Iterator its = creditNoteBean.getCredittables().iterator();
			while (its.hasNext()) {
				CreditNoteDetailBean invoice1 = (CreditNoteDetailBean) its.next();
				stamt.append("\n\n	");
				String acchead = invoice1.getAccountHeadName();

				// acchead not empty
				stamt.append(invoice1.getTcamount());
				stamt.append("\n\n ");

			} // while close

			StringBuffer stamtl = new StringBuffer();
			Iterator it2 = creditNoteBean.getCredittables().iterator();
			while (it2.hasNext()) {
				CreditNoteDetailBean invoice2 = (CreditNoteDetailBean) it2.next();
				stamtl.append("\n\n	");
				// String acchead = invoice2.getAccountHeadName();

				stamtl.append(invoice2.getBcamount());
				stamtl.append("\n\n");

			} // while close
			int ks = Element.ALIGN_RIGHT;
			cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
			cell2.setFixedHeight(270f);
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			nested3.addCell(new Paragraph(" "));

			double total_TC = creditNoteBean.getTotaltc();
			DecimalFormat df = new DecimalFormat("#.##");
			total_TC = Double.valueOf(df.format(total_TC));
			stamt.append(total_TC);
			double total_BC = creditNoteBean.getTotalbc();
			total_BC = Double.valueOf(df.format(total_BC));
			stamt.append(total_BC);

			cell2 = new PdfPCell(new Paragraph(String.valueOf(total_BC), tableFont));
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);

			cell2 = new PdfPCell(new Paragraph(String.valueOf(total_TC), tableFont));
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);

			table.addCell(nested3);
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(creditNoteBean.getBcamountWords() + " \n" + creditNoteBean.getTcamountWords() + " \n", tablenormal));

			table.addCell("\n");
			table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,\n        PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
			table.addCell("\n");
			Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

			// Paragraph pk=new Paragraph("Bank Details", fontk);

			table.addCell(new Paragraph("Bank Details :", fontk));
			table.addCell("\n");
			float[] width3 = { 0.5f, 0.5f };
			PdfPTable nested4 = new PdfPTable(width3);
			nested4.getDefaultCell().setBorder(0);
			PdfPTable nested41 = new PdfPTable(1);
			PdfPTable nested42 = new PdfPTable(1);
			nested42.getDefaultCell().setBorder(0);
			StringBuffer st1 = new StringBuffer();

			if (("C0001".equalsIgnoreCase(invoiceResultBean.getSlInvLocation())) || ("C0002".equalsIgnoreCase(invoiceResultBean.getSlInvLocation()))) {

				// DUBAI

				float[] widthdubai = { 0.30f, 0.35f,0.35f};
				nested4 = new PdfPTable(widthdubai);
				nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
				nested4.addCell(new Paragraph("Marsa Liner Shipping LLC", tableFont));
				nested4.addCell(new Paragraph("", tableFont));

				PdfPCell cell11 = new PdfPCell(new Paragraph("Bank Name\n\n ", tablenormal));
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

				PdfPCell cell12 = new PdfPCell(new Paragraph("Swift Code\n\n ", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				PdfPCell cell13 = new PdfPCell(new Paragraph("For USD Remittance:\n\n ", tableFont));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);
				
				cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				PdfPCell cell14 = new PdfPCell(new Paragraph("USD Account Number\n\n ", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				cell14 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);
				
				cell14 = new PdfPCell(new Paragraph("", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				PdfPCell cell15 = new PdfPCell(new Paragraph("IBAN Number (USD A/c)\n\n ", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);

				cell15 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);
				
				cell15 = new PdfPCell(new Paragraph("", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);

				PdfPCell cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

				cell16 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);
				
				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

				PdfPCell cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("\n\n", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);
				
				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				PdfPCell cell18 = new PdfPCell(new Paragraph("For AED Remittance:\n\n ", tableFont));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("  \n\n ", tablenormal));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("  \n\n ", tablenormal));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				PdfPCell cell19 = new PdfPCell(new Paragraph("AED Account Number\n\n ", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);

				cell19 = new PdfPCell(new Paragraph("", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);
				
				cell19 = new PdfPCell(new Paragraph("", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);

				PdfPCell cell10 = new PdfPCell(new Paragraph("IBAN Number (AED A/c)\n\n ", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);

				cell10 = new PdfPCell(new Paragraph("", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);
				
				cell10 = new PdfPCell(new Paragraph("", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);

				table.addCell(nested4);

			}

			else if ("SINGAPORE".equals(invoiceResultBean.getLocationName())) {

			} else if ("AMERICA".equals(invoiceResultBean.getLocationName())) {

				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");
				st1.append("");

				// nested41.addCell(new Paragraph(st1.toString(), tablenormal));

			} else if ("DUBAI".equals(invoiceResultBean.getLocationName())) {
				float[] widthdubai = { 0.30f, 0.35f,0.35f  };
				nested4 = new PdfPTable(widthdubai);
				nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
				nested4.addCell(new Paragraph("Marsa Liner Shipping LLC", tableFont));
				nested4.addCell(new Paragraph("", tableFont));

				PdfPCell cell11 = new PdfPCell(new Paragraph("Bank Name\n\n ", tablenormal));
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
				

				PdfPCell cell12 = new PdfPCell(new Paragraph("Swift Code\n\n ", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				

				PdfPCell cell13 = new PdfPCell(new Paragraph("For USD Remittance:\n\n ", tableFont));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				

				PdfPCell cell14 = new PdfPCell(new Paragraph("USD Account Number\n\n ", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				cell14 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);
				
				cell14 = new PdfPCell(new Paragraph("", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				PdfPCell cell15 = new PdfPCell(new Paragraph("IBAN Number (USD A/c)\n\n ", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);

				cell15 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);
				
				cell15 = new PdfPCell(new Paragraph("", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);

				PdfPCell cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

				cell16 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);
				
				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

				PdfPCell cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("\n\n", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);
				
				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				PdfPCell cell18 = new PdfPCell(new Paragraph("For AED Remittance:\n\n ", tableFont));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("  \n\n ", tablenormal));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("  \n\n ", tablenormal));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				PdfPCell cell19 = new PdfPCell(new Paragraph("AED Account Number\n\n ", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);

				cell19 = new PdfPCell(new Paragraph("", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);
				
				cell19 = new PdfPCell(new Paragraph("", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);

				PdfPCell cell10 = new PdfPCell(new Paragraph("IBAN Number (AED A/c)\n\n ", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);

				cell10 = new PdfPCell(new Paragraph("", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);
				
				cell10 = new PdfPCell(new Paragraph("", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);

				table.addCell(nested4);

			}

			nested41.addCell(new Paragraph(st1.toString(), tablenormal));
			cell2 = new PdfPCell(new Paragraph("    ", tableFont));
			int valigment = Element.ALIGN_MIDDLE;
			int haligment = Element.ALIGN_CENTER;
			int haligment2 = Element.ALIGN_RIGHT;
			cell2.setVerticalAlignment(valigment);
			cell2.setHorizontalAlignment(haligment2);
			cell2.setBorder(0);

			nested42.addCell(cell2);
			nested4.addCell(nested41);
			nested4.addCell(nested42);

			table.addCell(nested4);

			table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			//
			table.setTotalWidth(800);
			// table.writeSelectedRows(0, -1, 0, 600,
			// writer.getDirectContent());
			document.add(table);

			document.close();

		} catch (Exception e) {
			e.printStackTrace();
			path = "";
		}
		return path;
	}

	@Override
	public String createPDFFormat2(String creditNo, HttpServletRequest request, HttpServletResponse response, String path) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			ServletContext context = request.getServletContext();
			CreditNoteBean creditNoteBean = new CreditNoteBean();
			CreditNoteBean signatureBean = new CreditNoteBean();
			CreditNoteBean voyageVesselBean = new CreditNoteBean();

			signatureBean = getCreditNoteDigitalSign(creditNo);

			System.out.println("DigitalSignature" + signatureBean.getApprovedSign());
			if (signatureBean.getStatus() == "false") {
				signatureBean.setDisplaySignName("REMARKS");
				signatureBean.setApprovedSign(signatureBean.getRejectedRemarks());
			}
			if (signatureBean.getStatus() == "true") {
				signatureBean.setDisplaySignName("SIGNATURE");
			}

			creditNoteBean = getCreditNoteForView1(creditNo);
			if (creditNoteBean.getVatTax().equalsIgnoreCase("Y") && (creditNoteBean.getCompanyCode().equalsIgnoreCase("C0001"))) {
				Invoice invoiceResultBean = new Invoice();
				invoiceResultBean = printInvoice2(creditNoteBean.getInvoiceNo(), creditNoteBean.getCompanyCode());

				if (!creditNoteBean.getInvoiceNo().contains("SUGI")) {
					voyageVesselBean = getVesselVoyageDetail(creditNoteBean.getInvoiceNo());
				} else {
					voyageVesselBean = getVesselVoyageDetailSUG(creditNo);
				}
				// voyageVesselBean =
				// getVesselVoyageDetail(creditNoteBean.getInvoiceNo());
				System.out.println("location" + invoiceResultBean.getLocationName());
				System.out.println("DigitalSignatureStatus" + signatureBean.getStatus());
				// String path2 = "F:/MARSALINER/";

				// String path2 =
				// "C:/Paragon/Kannan/WorkspaceParagonJAN26/feederworkingold/webapp/";
				Document document = new Document(PageSize.A4, 2, 2, 2, 2);
				Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
				path = path + "/" + creditNo + ".pdf";
				PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(path));
				document.open();
//				System.out.println("path2::::::::::::::" + path2);
				if ("C0001".equals(invoiceResultBean.getSlInvLocation())) {

					// Image jpg = Image.getInstance(path2 + "/img" +
					// File.separator + "marsalogo.png");

					String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
					System.out.println("logoImage3331:::::::::::::" + logoImage);
					Image jpg = Image.getInstance(logoImage);
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				} else if ("C0007".equals(invoiceResultBean.getSlInvLocation())) {
					String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
					Image jpg = Image.getInstance(logoImage);
					System.out.println("logoImage:::::::::::::" + logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "marsalogo.png");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				} else if ("MUMBAI".equals(invoiceResultBean.getLocationName())) {
					String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
					Image jpg = Image.getInstance(logoImage);
					System.out.println("logoImage:::::::::::::" + logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "marsalogo.png");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				} else if ("SINGAPORE".equals(invoiceResultBean.getLocationName())) {
					String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
					Image jpg = Image.getInstance(logoImage);
					System.out.println("logoImage:::::::::::::" + logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "gfs_logo_sin_replace.jpg");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
																		// 60);
					document.add(jpg);

				} else if ("AMERICA".equals(invoiceResultBean.getLocationName())) {
					String logoImage = context.getRealPath("/MARSALINER/img/America_logo.jpg");
					Image jpg = Image.getInstance(logoImage);
					System.out.println("logoImage:::::::::::::" + logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "America_logo.jpg");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				}

				PdfPTable table = new PdfPTable(1);
				table.getDefaultCell().setBorder(0);
				table.setWidthPercentage(90f);
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				Font font1 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 6);

				table.addCell("\n");
				table.addCell(new Paragraph("VAT Reg. No : TRN100441908900003", font8));
				table.addCell("\n");
				table.addCell(new Paragraph("CREDIT NOTE \n", font8));

				table.addCell("");

				float[] widths = { 0.45f, 0.05f, 0.45f };
				PdfPTable nested1 = new PdfPTable(widths);
				nested1.getDefaultCell().setBorder(0);
				PdfPTable nested11 = new PdfPTable(1);
				// PdfPCell cell = new PdfPCell();
				Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
				Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

				PdfPTable nestedadd = new PdfPTable(1);
				nestedadd.getDefaultCell().setBorder(0);

				nestedadd.addCell(new Paragraph(invoiceResultBean.getPayerName(), tableFont));
				nestedadd.addCell(new Paragraph(invoiceResultBean.getAddress1(), tableFont));
				//nestedadd.addCell(new Paragraph(invoiceResultBean.getAddress1(), tableFont));
				nestedadd.addCell(
						new Paragraph("Fax No :" + checkNullValue(invoiceResultBean.getFaxno()) + " Tel No :" + checkNullValue(invoiceResultBean.getOfficeTelephone()), tableFont));
				nestedadd.addCell(new Paragraph("VAT No :" + checkNullValue(invoiceResultBean.getVatno()), tableFont));

				nested11.addCell(nestedadd);
				nested1.addCell(nested11);
				nested1.addCell("");
				float[] width31 = { 0.13f, 0.32f };
				PdfPTable nested2 = new PdfPTable(1);
				PdfPTable nested22 = new PdfPTable(width31);
				nested22.getDefaultCell().setBorder(0);
				/*
				 * <b>Credit Note Number :${object1.creditNoteCode}<br> Date :
				 * ${object1.creditNoteDate}<br> Reference. No :
				 * ${object1.invoiceNo}<br> Voyage : ${object3.voyage}<br>
				 * Vessel : ${object3.vesselName}<br>
				 */

				nested22.addCell(new Paragraph("Credit Note No", tableFont));
				nested22.addCell(new Paragraph(": " + creditNoteBean.getCreditNoteCode() + "  Date " + creditNoteBean.getCreditNoteDate(), tableFont));

				nested22.addCell(new Paragraph("Reference. No", tableFont));
				nested22.addCell(new Paragraph(": " + creditNoteBean.getSinseqinvoiceNo(), tableFont));

				nested22.addCell(new Paragraph("Voyage", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(voyageVesselBean.getVoyage()) + " Vessel :" + checkNullValue(voyageVesselBean.getVesselName()), tableFont));

				// nested22.addCell(new Paragraph(" BL No.", tableFont));
				// nested22.addCell(new Paragraph(": "+creditNote.getBlno()+
				// " Sailing Date : " +creditNote.getSlDate(), tableFont));

				// nested22.addCell(new Paragraph("Exchange Rate ", tableFont));
				// nested22.addCell(
				// new Paragraph(": " + creditNote.getExchangeRate(),
				// tableFont));
				nested2.addCell(nested22);
				nested1.addCell(nested2);
				table.addCell(nested1);
				table.addCell("");

				float[] width2 = { 0.4f, 0.09f, 0.09f, 0.09f, 0.09f, 0.09f };
				PdfPTable nested3 = new PdfPTable(width2);
				nested3.addCell(new Paragraph("  Description	of Charges", tableFont));

				nested3.addCell(new Paragraph(" VAT (%)", tableFont));

				nested3.addCell(new Paragraph(" VAT Amt(USD)", tableFont));

				nested3.addCell(new Paragraph(" VAT Amt(USD)", tableFont));

				nested3.addCell(new Paragraph(" Amount-" + creditNoteBean.getCurrencyCode(), tableFont));

				nested3.addCell(new Paragraph(" Amount-USD", tableFont));

				PdfPCell cell2;
				PdfPCell cell3;

				Iterator it = creditNoteBean.getCredittables().iterator();
				StringBuffer std = new StringBuffer();
				std.append("Subject:" + creditNoteBean.getNarration() + "\n ");
				while (it.hasNext()) {
					CreditNoteDetailBean invoice0 = (CreditNoteDetailBean) it.next();
					String acchead = invoice0.getAccountHeadName();

					if (!"".equals(acchead) && acchead != null) {

						std.append("\n");
						std.append(invoice0.getAccountHeadName());
						// std.append("\n " + invoice0.getAccountHeadName() +
						// "");
					} // serial num not empty
					if (invoice0.getNarration() != null) {
						std.append("\n " + invoice0.getNarration() + "\n");
						std.append("\n");
					} else {
						std.append("\n ");
					}

				} // while close
				cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));

				//cell2.setFixedHeight(270f);

				nested3.addCell(cell2);
				StringBuffer sta = new StringBuffer();
				Iterator it1 = creditNoteBean.getCredittables().iterator();
				while (it1.hasNext()) {
					CreditNoteDetailBean invoice = (CreditNoteDetailBean) it1.next();
					sta.append("\n\n	");
					String acchead = invoice.getAccountHeadName();

					// acchead not empty
					sta.append(invoice.getVatCode());
					sta.append("\n\n ");

				} // while close

				StringBuffer stamte = new StringBuffer();
				Iterator its2 = creditNoteBean.getCredittables().iterator();
				while (its2.hasNext()) {
					CreditNoteDetailBean invoice2 = (CreditNoteDetailBean) its2.next();
					stamte.append("\n\n	");
					Double vatUSD = invoice2.getVatUsd();

					// acchead not empty
					stamte.append(invoice2.getVatUsd());
					stamte.append("\n\n ");

				} // while close

				StringBuffer stamta = new StringBuffer();
				Iterator its1 = creditNoteBean.getCredittables().iterator();
				while (its1.hasNext()) {
					CreditNoteDetailBean invoice3 = (CreditNoteDetailBean) its1.next();
					stamta.append("\n\n	");
					Double vaAed = invoice3.getVatAed();

					// acchead not empty
					stamta.append(invoice3.getVatAed());
					stamta.append("\n\n ");

				} // while close

				StringBuffer stamt = new StringBuffer();
				Iterator its = creditNoteBean.getCredittables().iterator();
				while (its.hasNext()) {
					CreditNoteDetailBean invoice1 = (CreditNoteDetailBean) its.next();
					stamt.append("\n\n	");
					String acchead = invoice1.getAccountHeadName();

					// acchead not empty
					stamt.append(invoice1.getTcamount());
					stamt.append("\n\n ");

				} // while close

				StringBuffer stamtl = new StringBuffer();
				Iterator it2 = creditNoteBean.getCredittables().iterator();
				while (it2.hasNext()) {
					CreditNoteDetailBean invoice4 = (CreditNoteDetailBean) it2.next();
					stamtl.append("\n\n	");
					// String acchead = invoice2.getAccountHeadName();

					stamtl.append(invoice4.getBcamount());
					stamtl.append("\n\n");

				} // while close

				int ks = Element.ALIGN_RIGHT;

				cell2 = new PdfPCell(new Paragraph(sta.toString(), tablenormal));
				//cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(stamte.toString(), tablenormal));
				//cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(stamta.toString(), tablenormal));
				//cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
				//cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
				//cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				nested3.addCell(new Paragraph(" "));

				double total_TC = creditNoteBean.getTotaltc();
				DecimalFormat df = new DecimalFormat("#.##");
				total_TC = Double.valueOf(df.format(total_TC));
				stamt.append(total_TC);
				double total_BC = creditNoteBean.getTotalbc();
				total_BC = Double.valueOf(df.format(total_BC));
				stamt.append(total_BC);

				double vat_usd = Double.valueOf(creditNoteBean.getTotalvatUsd());
				vat_usd = Double.valueOf(df.format(vat_usd));
				stamt.append(vat_usd);

				double vat_aed = Double.valueOf(creditNoteBean.getTotalvatAed());
				vat_aed = Double.valueOf(df.format(vat_aed));
				stamt.append(vat_aed);

				// /////

				cell2 = new PdfPCell(new Paragraph(String.valueOf(""), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell2 = new PdfPCell(new Paragraph(String.valueOf(vat_usd), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell2 = new PdfPCell(new Paragraph(String.valueOf(vat_aed), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell2 = new PdfPCell(new Paragraph(String.valueOf(total_BC), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell2 = new PdfPCell(new Paragraph(String.valueOf(total_TC), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell3 = new PdfPCell(new Paragraph(String.valueOf(""), tableFont));
				cell3.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell3 = new PdfPCell(new Paragraph(String.valueOf(vat_usd), tableFont));
				cell3.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell3 = new PdfPCell(new Paragraph(String.valueOf(vat_aed), tableFont));
				cell3.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell3 = new PdfPCell(new Paragraph(String.valueOf(total_BC), tableFont));
				cell3.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell3 = new PdfPCell(new Paragraph(String.valueOf(total_TC), tableFont));
				cell3.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				table.addCell(nested3);
				table.addCell(new Paragraph("E&O.E. \n", tableFont));

				table.addCell(new Paragraph(creditNoteBean.getBcamountWords() + " \n" + creditNoteBean.getTcamountWords() + " \n", tablenormal));

				table.addCell("\n");
				table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,\n        PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
				table.addCell("\n");
				Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

				table.addCell(new Paragraph("Bank Details :", fontk));

				float[] width4 = { 0.5f, 0.5f };

				// PdfPTable nesteddubai = new PdfPTable(1);
				//
				// PdfPCell cell17= new PdfPCell(new Paragraph(" "));
				// cell17.setBorderWidth(0);
				// cell17.setFixedHeight(150f);
				// nesteddubai.addCell(cell17);
				// table.addCell(nesteddubai);

				PdfPCell cell11;
				PdfPCell cell12;
				PdfPCell cell13;
				PdfPCell cell14;
				PdfPCell cell15;

				PdfPCell cell16;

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
				
				 if (creditNoteBean.getCurrencyCode().equals("EUR"))  {
					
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
					
				}else {
					
				

				float[] widthdubai = { 0.30f, 0.35f,0.35f };
				PdfPTable nested4 = new PdfPTable(widthdubai);
				nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
				nested4.addCell(new Paragraph("Marsa Liner Shipping LLC", tableFont));
				nested4.addCell(new Paragraph("", tableFont));

				cell11 = new PdfPCell(new Paragraph("Bank Name\n\n ", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);
				
//				cell11 = new PdfPCell(new Paragraph("", tablenormal));
//				cell11.setFixedHeight(10f);
//				nested4.addCell(cell11);
//				cell11.setHorizontalAlignment(ks);
				
				cell11 = new PdfPCell(new Paragraph("", tablenormal));
				cell11.setFixedHeight(10f);
				nested4.addCell(cell11);
				cell11.setHorizontalAlignment(ks);

				cell12 = new PdfPCell(new Paragraph("Swift Code\n\n ", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
//				cell12 = new PdfPCell(new Paragraph("", tablenormal));
//				cell12.setFixedHeight(10f);
//				nested4.addCell(cell12);
//				cell12.setHorizontalAlignment(ks);
				
				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				cell13 = new PdfPCell(new Paragraph("For USD Remittance:\n\n ", tableFont));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);
				
				cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				cell14 = new PdfPCell(new Paragraph("USD Account Number\n\n ", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				cell14 = new PdfPCell(new Paragraph("", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);
				
//				cell14 = new PdfPCell(new Paragraph("", tablenormal));
//				cell14.setFixedHeight(10f);
//				nested4.addCell(cell14);
//				cell14.setHorizontalAlignment(ks);
				
				cell14 = new PdfPCell(new Paragraph("", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				cell15 = new PdfPCell(new Paragraph("IBAN Number (USD A/c)\n\n ", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);

				cell15 = new PdfPCell(new Paragraph("", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);
				
//				cell15 = new PdfPCell(new Paragraph("", tablenormal));
//				cell15.setFixedHeight(10f);
//				nested4.addCell(cell15);
//				cell15.setHorizontalAlignment(ks);
				
				cell15 = new PdfPCell(new Paragraph("", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);

				cell16 = new PdfPCell(new Paragraph("", tablenormal));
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
				
				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

				PdfPCell cell17 = new PdfPCell(new Paragraph("", tablenormal));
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
				
				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("For AED Remittance:\n\n ", tableFont));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("  \n\n ", tablenormal));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("  \n\n ", tablenormal));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell19 = new PdfPCell(new Paragraph("AED Account Number\n\n ", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);

				cell19 = new PdfPCell(new Paragraph("", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);
				
				
//				cell19 = new PdfPCell(new Paragraph("", tablenormal));
//				cell19.setFixedHeight(10f);
//				nested4.addCell(cell19);
//				cell19.setHorizontalAlignment(ks);
				
				cell19 = new PdfPCell(new Paragraph("", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);

				cell10 = new PdfPCell(new Paragraph("IBAN Number (AED A/c)\n\n ", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);

				cell10 = new PdfPCell(new Paragraph("", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);
				
//				cell10 = new PdfPCell(new Paragraph("", tablenormal));
//				cell10.setFixedHeight(10f);
//				nested4.addCell(cell10);
//				cell10.setHorizontalAlignment(ks);

				cell10 = new PdfPCell(new Paragraph("", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);

				table.addCell(nested4);
				}
				

				// nested41.addCell(new Paragraph(st1.toString(), tablenormal));
				cell2 = new PdfPCell(new Paragraph("    ", tableFont));
				int valigment = Element.ALIGN_MIDDLE;
				int haligment = Element.ALIGN_CENTER;
				int haligment2 = Element.ALIGN_RIGHT;
				cell2.setVerticalAlignment(valigment);
				cell2.setHorizontalAlignment(haligment2);
				cell2.setBorder(0);

				nested42.addCell(cell2);

				table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				//
				table.setTotalWidth(800);
				// table.writeSelectedRows(0, -1, 0, 600,
				// writer.getDirectContent());
				document.add(table);

				document.close();
			}

			else {
				Invoice invoiceResultBean = new Invoice();
				invoiceResultBean = printInvoice(creditNoteBean.getInvoiceNo(), creditNoteBean.getCompanyCode());
				// voyageVesselBean =
				// getVesselVoyageDetail(creditNoteBean.getInvoiceNo());
				if (!creditNoteBean.getInvoiceNo().contains("SUGI")) {
					voyageVesselBean = getVesselVoyageDetail(creditNoteBean.getInvoiceNo());
				} else {
					voyageVesselBean = getVesselVoyageDetailSUG(creditNo);
				}
				System.out.println("location" + invoiceResultBean.getLocationName());
				System.out.println("DigitalSignatureStatus" + signatureBean.getStatus());
				// String path2 = "F:/MARSALINER/";
				// path2="/home/sathya/raghavan/Feeder/mail";
				// String path2 =
				// "C:/Paragon/Kannan/WorkspaceParagonJAN26/feederworkingold/webapp/";
				Document document = new Document(PageSize.A4, 2, 2, 2, 2);
				Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
				path = path + "/" + creditNo + ".pdf";
				PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(path));
				document.open();
//				System.out.println("path2::::::::::::::" + path2);
				if ("C0001".equals(invoiceResultBean.getSlInvLocation())) {

					// Image jpg = Image.getInstance(path2 + "/img" +
					// File.separator + "marsalogo.png");
					String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
					System.out.println("logoImage:::::::::::::" + logoImage);
					Image jpg = Image.getInstance(logoImage);
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				} else if ("C0007".equals(invoiceResultBean.getSlInvLocation())) {
					String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
					Image jpg = Image.getInstance(logoImage);
					System.out.println("logoImage:::::::::::::" + logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "marsalogo.png");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				} else if ("MUMBAI".equals(invoiceResultBean.getLocationName())) {
					String logoImage = context.getRealPath("/img/marsalogo.png");
					Image jpg = Image.getInstance(logoImage);
					System.out.println("logoImage:::::::::::::" + logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "marsalogo.png");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				} else if ("SINGAPORE".equals(invoiceResultBean.getLocationName())) {
					String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
					Image jpg = Image.getInstance(logoImage);
					System.out.println("logoImage:::::::::::::" + logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "gfs_logo_sin_replace.jpg");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
																		// 60);
					document.add(jpg);

				} else if ("AMERICA".equals(invoiceResultBean.getLocationName())) {
					String logoImage = context.getRealPath("/MARSALINER/img/America_logo.jpg");
					Image jpg = Image.getInstance(logoImage);
					System.out.println("logoImage:::::::::::::" + logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "America_logo.jpg");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				}

				PdfPTable table = new PdfPTable(1);
				table.getDefaultCell().setBorder(0);
				table.setWidthPercentage(90f);
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				Font font1 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 6);

				table.addCell("\n");

				table.addCell(new Paragraph("CREDIT NOTE \n", font8));

				table.addCell("");

				float[] widths = { 0.45f, 0.05f, 0.45f };
				PdfPTable nested1 = new PdfPTable(widths);
				nested1.getDefaultCell().setBorder(0);
				PdfPTable nested11 = new PdfPTable(1);
				// PdfPCell cell = new PdfPCell();
				Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
				Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

				PdfPTable nestedadd = new PdfPTable(1);
				nestedadd.getDefaultCell().setBorder(0);

				nestedadd.addCell(new Paragraph(invoiceResultBean.getPayerName(), tableFont));
				nestedadd.addCell(new Paragraph(invoiceResultBean.getAddress1(), tableFont));
				nestedadd.addCell(new Paragraph(invoiceResultBean.getAddress1(), tableFont));
				nestedadd.addCell(
						new Paragraph("Fax No :" + checkNullValue(invoiceResultBean.getFaxno()) + " Tel No :" + checkNullValue(invoiceResultBean.getOfficeTelephone()), tableFont));

				nested11.addCell(nestedadd);
				nested1.addCell(nested11);
				nested1.addCell("");
				float[] width31 = { 0.13f, 0.32f };
				PdfPTable nested2 = new PdfPTable(1);
				PdfPTable nested22 = new PdfPTable(width31);
				nested22.getDefaultCell().setBorder(0);
				/*
				 * <b>Credit Note Number :${object1.creditNoteCode}<br> Date :
				 * ${object1.creditNoteDate}<br> Reference. No :
				 * ${object1.invoiceNo}<br> Voyage : ${object3.voyage}<br>
				 * Vessel : ${object3.vesselName}<br>
				 */

				nested22.addCell(new Paragraph("Credit Note No", tableFont));
				nested22.addCell(new Paragraph(": " + creditNoteBean.getCreditNoteCode() + "  Date " + creditNoteBean.getCreditNoteDate(), tableFont));

				nested22.addCell(new Paragraph("Reference. No", tableFont));
				nested22.addCell(new Paragraph(": " + creditNoteBean.getSinseqinvoiceNo(), tableFont));

				nested22.addCell(new Paragraph("Voyage", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(voyageVesselBean.getVoyage()) + " Vessel :" + checkNullValue(voyageVesselBean.getVesselName()), tableFont));

				nested2.addCell(nested22);
				nested1.addCell(nested2);
				table.addCell(nested1);
				table.addCell("");
				float[] width2 = { 0.7f, 0.15f, 0.15f };
				PdfPTable nested3 = new PdfPTable(width2);
				nested3.addCell(new Paragraph("  Description	of Charges", tableFont));
				nested3.addCell(new Paragraph(" Amount-" + creditNoteBean.getCurrencyCode(), tableFont));
				nested3.addCell(new Paragraph(" Amount-USD", tableFont));

				PdfPCell cell2;

				Iterator it = creditNoteBean.getCredittables().iterator();
				StringBuffer std = new StringBuffer();
				std.append("Subject:" + creditNoteBean.getNarration() + "\n ");
				while (it.hasNext()) {
					CreditNoteDetailBean invoice0 = (CreditNoteDetailBean) it.next();
					String acchead = invoice0.getAccountHeadName();

					if (!"".equals(acchead) && acchead != null) {

						std.append("\n");
						std.append(invoice0.getAccountHeadName());
						// std.append("\n " + invoice0.getAccountHeadName() +
						// "");
					} // serial num not empty
					if (invoice0.getNarration() != null) {
						std.append("\n " + invoice0.getNarration() + "\n");
					} else {
						std.append("\n ");
					}

				} // while close
				cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));

				//cell2.setFixedHeight(270f);

				nested3.addCell(cell2);
				StringBuffer stamt = new StringBuffer();
				Iterator its = creditNoteBean.getCredittables().iterator();
				while (its.hasNext()) {
					CreditNoteDetailBean invoice1 = (CreditNoteDetailBean) its.next();
					stamt.append("\n\n	");
					String acchead = invoice1.getAccountHeadName();

					// acchead not empty
					stamt.append(invoice1.getTcamount());
					stamt.append("\n\n ");

				} // while close

				StringBuffer stamtl = new StringBuffer();
				Iterator it2 = creditNoteBean.getCredittables().iterator();
				while (it2.hasNext()) {
					CreditNoteDetailBean invoice2 = (CreditNoteDetailBean) it2.next();
					stamtl.append("\n\n	");
					// String acchead = invoice2.getAccountHeadName();

					stamtl.append(invoice2.getBcamount());
					stamtl.append("\n\n");

				} // while close
				int ks = Element.ALIGN_RIGHT;
				cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
				//cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
				//cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				nested3.addCell(new Paragraph(" "));

				double total_TC = creditNoteBean.getTotaltc();
				DecimalFormat df = new DecimalFormat("#.##");
				total_TC = Double.valueOf(df.format(total_TC));
				stamt.append(total_TC);
				double total_BC = creditNoteBean.getTotalbc();
				total_BC = Double.valueOf(df.format(total_BC));
				stamt.append(total_BC);

				cell2 = new PdfPCell(new Paragraph(String.valueOf(total_BC), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell2 = new PdfPCell(new Paragraph(String.valueOf(total_TC), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				table.addCell(nested3);
				table.addCell(new Paragraph("E&O.E. \n", tableFont));

				table.addCell(new Paragraph(creditNoteBean.getBcamountWords() + " \n" + creditNoteBean.getTcamountWords() + " \n", tablenormal));

				table.addCell("\n");
				table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,\n        PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
				table.addCell("\n");
				Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

				table.addCell(new Paragraph("Bank Details :", fontk));
				// table.addCell("\n");
				// float[] width3 = { 0.7f, 0.15f, 0.15f };
				// int haligment32 = Element.ALIGN_CENTER;

				float[] width4 = { 0.5f, 0.5f };
				// PdfPTable nested4 = new PdfPTable(width4);
				// //nested4.getDefaultCell().setBorder(0);
				// nested4.addCell(new Paragraph("Beneficiary Name",
				// tableFont));
				// nested4.addCell(new Paragraph("", tableFont));

				// nested4.setHorizontalAlignment(haligment32);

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

				//
				// PdfPTable nesteddubai = new PdfPTable(1);
				//
				// cell17= new PdfPCell(new Paragraph(" "));
				// cell17.setBorderWidth(0);
				// cell17.setFixedHeight(150f);
				// nesteddubai.addCell(cell17);
				// table.addCell(nesteddubai);\\\

				PdfPTable nested411 = new PdfPTable(width4);
				
				
if (creditNoteBean.getCurrencyCode().equals("EUR"))  {
					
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
					
				}else {
					
					
				

				float[] widthdubai = { 0.30f, 0.35f,0.35f };
				PdfPTable nested4 = new PdfPTable(widthdubai);
				nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
				nested4.addCell(new Paragraph("Marsa Liner Shipping LLC", tableFont));
				nested4.addCell(new Paragraph("", tableFont));

				cell11 = new PdfPCell(new Paragraph("Bank Name\n\n ", tablenormal));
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

				cell12 = new PdfPCell(new Paragraph("Swift Code\n\n ", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				cell13 = new PdfPCell(new Paragraph("For USD Remittance:\n\n ", tableFont));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);
				
				cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				cell14 = new PdfPCell(new Paragraph("USD Account Number\n\n ", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				cell14 = new PdfPCell(new Paragraph("", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);
				
				cell14 = new PdfPCell(new Paragraph("", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				cell15 = new PdfPCell(new Paragraph("IBAN Number (USD A/c)\n\n ", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);

				cell15 = new PdfPCell(new Paragraph("", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);
				
				cell15 = new PdfPCell(new Paragraph("", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);

				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);
				
				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);
				
				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("For AED Remittance:\n\n ", tableFont));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("  \n\n ", tablenormal));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("  \n\n ", tablenormal));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell19 = new PdfPCell(new Paragraph("AED Account Number\n\n ", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);

				cell19 = new PdfPCell(new Paragraph("", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);
				
				cell19 = new PdfPCell(new Paragraph("", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);

				cell10 = new PdfPCell(new Paragraph("IBAN Number (AED A/c)\n\n ", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);

				cell10 = new PdfPCell(new Paragraph("", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);
				
				cell10 = new PdfPCell(new Paragraph("", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);

				table.addCell(nested4);
				}
				// nested411.addCell(new Paragraph(st1.toString(),
				// tablenormal));
				cell2 = new PdfPCell(new Paragraph("    ", tableFont));
				int valigment = Element.ALIGN_MIDDLE;
				int haligment = Element.ALIGN_CENTER;
				int haligment2 = Element.ALIGN_RIGHT;
				cell2.setVerticalAlignment(valigment);
				cell2.setHorizontalAlignment(haligment2);
				cell2.setBorder(0);

				nested42.addCell(cell2);
				// nested411.addCell(nested411);
				nested411.addCell(nested42);

				// table.addCell(nested411);

				table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				//
				table.setTotalWidth(800);
				// table.writeSelectedRows(0, -1, 0, 600,
				// writer.getDirectContent());
				document.add(table);

				document.close();
			}

		} catch (Exception e) {
			e.printStackTrace();
			path = "";
		}
		return path;
	}

	@Override
	public CreditNoteBean getCreditNoteForView1(String creditCode) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.getCreditNoteForView1(creditCode);
	}

	@Override
	public void sendmail(Email email, String path) {
		final Email emailData = email;
		final String emailAttachment = path;

		new Thread(new Runnable() {
			@Override
			public void run() {

				try {
					MailUtility.sendMail(emailData, emailAttachment);

				} catch (Exception e) {

					e.printStackTrace();
				}

			}
		}).start();
	}

	@Override
	public BunkerRateEmployeeBean getUserMail(String userId) {
		return objCreditNoteDAO.getUserMail(userId);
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
	public String getPayerMail(String creditCode) {
		return objCreditNoteDAO.getPayerMail(creditCode);
	}

	@Override
	public String checkMalaysiaPort(String creditCode) {
		return objCreditNoteDAO.checkMalaysiaPort(creditCode);
	}

	@Override
	public List<CreditNoteBean> getCreditNoteHeaderPendingList(int limit, int offset, String formCode, String userId, String companyCode) {
		return objCreditNoteDAO.getCreditNoteHeaderPendingList(limit, offset, formCode, userId, companyCode);
	}

	@Override
	public List<CreditNoteBean> getExistCreditNoteDtlsWithInvoice(String invoiceNo) {
		return objCreditNoteDAO.getExistCreditNoteDtlsWithInvoice(invoiceNo);
	}

	@Override
	public List<CreditNoteDetailBean> getCreditDtlFromInv(String invoiceNo) {
		return objCreditNoteDAO.getCreditDtlFromInv(invoiceNo);
	}

	@Override
	public List<CreditNoteDetailBean> getCreditDtlFromInvForCreditNote(String invoiceNo) {
		return objCreditNoteDAO.getCreditDtlFromInvForCreditNote(invoiceNo);
	}

	@Override
	public List<CreditNoteBean> getjournalNo(String quotation) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.getjournalNo(quotation);
	}

	@Override
	public List<CreditNoteBean> BulkPrint(String frmNo, String toNo) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.BulkPrint(frmNo, toNo);
	}

	@Override
	public DisputeCorrectionBean getAccountHeadValues(String disputeId) throws Exception {
		return objCreditNoteDAO.getAccountHeadValues(disputeId);
	}

	@Override
	public boolean exportExcel(String filePath, CreditNoteBean objCreditNoteBean, String formCode) {

		List<CreditNoteBean> lTrialBalanceList = objCreditNoteDAO.creditNoteList(objCreditNoteBean, formCode);
		
		String Formcode = "F0166";
		String Exporttype=".xls";
		String ExportName="CreditNoteReport";
		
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
			HSSFFont font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			// font.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
			HSSFFont font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			// font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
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
			
			HSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_style4.setDataFormat(workbook.createDataFormat().getFormat("#,##0.00;(#,##0.00)"));
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Credit Note");

			// set main header
			setExcelMainHeader(excelSheet, my_style);

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, lTrialBalanceList, my_style1, my_style2, my_style3,my_style4);

			for (int i = 0; i < 12; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, filePath);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			try {
				CreditNoteBean beanLog = new CreditNoteBean();
				auditLogDao.auditLogForInsertList(beanLog,"","","EXPORT");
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

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 10));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Credit Note Report");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);
			
			Cell cell = row.createCell(0);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Invoice Date");
			
			cell = row.createCell(1);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Invoice No.");
			
			cell = row.createCell(2);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Actual invoice amount");

			
			cell = row.createCell(3);
			cell.setCellStyle(my_style1);
			cell.setCellValue("CreditNote Date");
			
			cell = row.createCell(4);
			cell.setCellStyle(my_style1);
			cell.setCellValue("CreditNote No.");


			/*cell = row.createCell(2);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Invoice # Against Credit Note Issued");*/

			/*cell = row.createCell(3);
			cell.setCellStyle(my_style1);
			cell.setCellValue("CreditNote Account Head");*/

			cell = row.createCell(5);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Current Payer");

			/*cell = row.createCell(5);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Currency");

			cell = row.createCell(6);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Exchange Rate");*/

			cell = row.createCell(6);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Creditnote Amount");

			/*cell = row.createCell(8);
			cell.setCellStyle(my_style1);
			cell.setCellValue("Tc Amount");*/
			
			cell = row.createCell(7);
			cell.setCellStyle(my_style1);
			cell.setCellValue("New Payer");
			
			
			cell = row.createCell(8);
			cell.setCellStyle(my_style1);
			cell.setCellValue("REBILL INVOICE NO");

			cell = row.createCell(9);
			cell.setCellStyle(my_style1);
			cell.setCellValue("REBILLED AMOUNT");

			cell = row.createCell(10);
			cell.setCellStyle(my_style1);
			cell.setCellValue("REMARKS");

			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, List<CreditNoteBean> lTrialBalanceList, HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3,HSSFCellStyle my_style4) {
		int record = 3, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;
		double dTotalDebitAmt = 0.0, dTotalCreditAmt = 0.0,actualamt=0.0;
		
		try {
			String precn="";
			for (CreditNoteBean objTrialBalanceBean : lTrialBalanceList) {
				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 7; i++) {
					excelSheet.autoSizeColumn(i);
				}

				if(!"".equalsIgnoreCase(precn) && objTrialBalanceBean.getCreditNoteCode().equalsIgnoreCase(precn)) {
					Cell cell8 = row.createCell(10);
					cell8.setCellStyle(my_style2);
					cell8.setCellValue(checkNullValue(objTrialBalanceBean.getRebillinvoice()));

					cell8 = row.createCell(11);
					cell8.setCellStyle(my_style2);
					cell8.setCellValue(CommonExcelUtils.convertStringToDouble(objTrialBalanceBean.getRebillamt()));
				}
				else {
					Cell cell0 = row.createCell(0);
					cell0.setCellStyle(my_style2);
					cell0.setCellValue(checkNullValue(objTrialBalanceBean.getOld_inv_dt()));
					
					Cell cell111 = row.createCell(1);
					cell111.setCellStyle(my_style2);
					cell111.setCellValue(checkNullValue(objTrialBalanceBean.getInvoiceNo()));
					
					if(objTrialBalanceBean.getActual_inv_amt()!=null){
					Cell cell1 = row.createCell(2);
					cell1.setCellStyle(my_style4);
					cell1.setCellValue(objTrialBalanceBean.getActual_inv_amt());
					}else{
						Cell cell1 = row.createCell(2);
						cell1.setCellStyle(my_style4);
						cell1.setCellValue(actualamt);
					}
				
				Cell cell11 = row.createCell(3);
				cell11.setCellStyle(my_style2);
				cell11.setCellValue(checkNullValue(objTrialBalanceBean.getCreditNoteDate()));
				
				Cell cell01 = row.createCell(4);
				cell01.setCellStyle(my_style2);
				cell01.setCellValue(checkNullValue(objTrialBalanceBean.getCreditNoteCode()));

				

				/*Cell cell2 = row.createCell(3);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(objTrialBalanceBean.getAcctHeadCode()));*/

				Cell cell3 = row.createCell(5);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(checkNullValue(objTrialBalanceBean.getRebilled_payer()));

				/*Cell cell4 = row.createCell(5);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(checkNullValue(objTrialBalanceBean.getCurrencyCode()));

				Cell cell5 = row.createCell(6);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue((objTrialBalanceBean.getExchangeRate()));*/

				Cell cell6 = row.createCell(6);
				cell6.setCellStyle(my_style4);
				cell6.setCellValue((objTrialBalanceBean.getCreditAmountUSD()));
				
				Cell cell31 = row.createCell(7);
				cell31.setCellStyle(my_style2);
				cell31.setCellValue(checkNullValue(objTrialBalanceBean.getRebilled_payer_name()));

				/*Cell cell7 = row.createCell(8);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue((objTrialBalanceBean.getCreditAmount()));*/
				
				Cell cell8 = row.createCell(8);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(checkNullValue(objTrialBalanceBean.getRebillinvoice()));

				cell8 = row.createCell(9);
				cell8.setCellStyle(my_style4);
				cell8.setCellValue(CommonExcelUtils.convertStringToDouble(objTrialBalanceBean.getRebillamt()));


				 cell8 = row.createCell(10);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(checkNullValue(objTrialBalanceBean.getNarration()));

				
				}
				precn= objTrialBalanceBean.getCreditNoteCode();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {
		//path="F:\\uploads";
		String sOutFile = path + "/CreditNoteReport.xls";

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
			url = path + "/CreditNoteReport.xls";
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

	@Override
	public String createPDFFormat3(String creditNo, String path) {

		try {

			CreditNoteBean creditNoteBean = new CreditNoteBean();
			CreditNoteBean signatureBean = new CreditNoteBean();
			CreditNoteBean voyageVesselBean = new CreditNoteBean();

			signatureBean = getCreditNoteDigitalSign(creditNo);

			System.out.println("DigitalSignature" + signatureBean.getApprovedSign());
			if (signatureBean.getStatus() == "false") {
				signatureBean.setDisplaySignName("REMARKS");
				signatureBean.setApprovedSign(signatureBean.getRejectedRemarks());
			}
			if (signatureBean.getStatus() == "true") {
				signatureBean.setDisplaySignName("SIGNATURE");
			}

			creditNoteBean = getCreditNoteForView1(creditNo);
			if (creditNoteBean.getVatTax().equalsIgnoreCase("Y") && (creditNoteBean.getCompanyCode().equalsIgnoreCase("C0001"))) {
				Invoice invoiceResultBean = new Invoice();
				invoiceResultBean = printInvoice2(creditNoteBean.getInvoiceNo(), creditNoteBean.getCompanyCode());
				voyageVesselBean = getVesselVoyageDetail(creditNoteBean.getInvoiceNo());
				System.out.println("location" + invoiceResultBean.getLocationName());
				System.out.println("DigitalSignatureStatus" + signatureBean.getStatus());
				// path2="/home/sathya/raghavan/Feeder/mail";
				// String path2 =
				// "C:/Paragon/Kannan/WorkspaceParagonJAN26/feederworkingold/webapp/";
				Document document = new Document(PageSize.A4, 2, 2, 2, 2);
				Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
				path = path + "/" + creditNo + ".pdf";
				PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(path));
				document.open();
//				System.out.println("path2::::::::::::::" + path2);
				if ("C0001".equals(invoiceResultBean.getSlInvLocation())) {

					// Image jpg = Image.getInstance(path2 + "/img" +
					// File.separator + "marsalogo.png");
					String logoImage = "https://80.227.247.14:8041/MARSALINER/img/marsalogo.png";
					System.out.println("logoImage:::::::::::::" + logoImage);
					Image jpg = Image.getInstance(logoImage);
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				} else if ("C0007".equals(invoiceResultBean.getSlInvLocation())) {
					String logoImage = "https://80.227.247.14:8041/MARSALINER/img/marsalogo.png";
					Image jpg = Image.getInstance(logoImage);
					System.out.println("logoImage:::::::::::::" + logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "marsalogo.png");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				} else if ("MUMBAI".equals(invoiceResultBean.getLocationName())) {
					String logoImage = "https://80.227.247.14:8041/MARSALINER/img/marsalogo.png";
					Image jpg = Image.getInstance(logoImage);
					System.out.println("logoImage:::::::::::::" + logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "marsalogo.png");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				} else if ("SINGAPORE".equals(invoiceResultBean.getLocationName())) {
					String logoImage = "https://80.227.247.14:8041/MARSALINER/img/marsalogo.png";
					Image jpg = Image.getInstance(logoImage);
					System.out.println("logoImage:::::::::::::" + logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "gfs_logo_sin_replace.jpg");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
																		// 60);
					document.add(jpg);

				} else if ("AMERICA".equals(invoiceResultBean.getLocationName())) {
					String logoImage = "https://80.227.247.14:8041/MARSALINER/img/America_logo.jpg";
					Image jpg = Image.getInstance(logoImage);
					System.out.println("logoImage:::::::::::::" + logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "America_logo.jpg");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				}

				PdfPTable table = new PdfPTable(1);
				table.getDefaultCell().setBorder(0);
				table.setWidthPercentage(90f);
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				Font font1 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 6);

				table.addCell("\n");
				table.addCell(new Paragraph("VAT Reg. No : TRN100441908900003", font8));
				table.addCell("\n");
				table.addCell(new Paragraph("CREDIT NOTE \n", font8));

				table.addCell("");

				float[] widths = { 0.45f, 0.05f, 0.45f };
				PdfPTable nested1 = new PdfPTable(widths);
				nested1.getDefaultCell().setBorder(0);
				PdfPTable nested11 = new PdfPTable(1);
				// PdfPCell cell = new PdfPCell();
				Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
				Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

				PdfPTable nestedadd = new PdfPTable(1);
				nestedadd.getDefaultCell().setBorder(0);

				nestedadd.addCell(new Paragraph(invoiceResultBean.getPayerName(), tableFont));
				nestedadd.addCell(new Paragraph(invoiceResultBean.getAddress1(), tableFont));
				nestedadd.addCell(new Paragraph(invoiceResultBean.getAddress1(), tableFont));
				nestedadd.addCell(
						new Paragraph("Fax No :" + checkNullValue(invoiceResultBean.getFaxno()) + " Tel No :" + checkNullValue(invoiceResultBean.getOfficeTelephone()), tableFont));
				nestedadd.addCell(new Paragraph("VAT No :" + checkNullValue(invoiceResultBean.getVatno()), tableFont));

				nested11.addCell(nestedadd);
				nested1.addCell(nested11);
				nested1.addCell("");
				float[] width31 = { 0.13f, 0.32f };
				PdfPTable nested2 = new PdfPTable(1);
				PdfPTable nested22 = new PdfPTable(width31);
				nested22.getDefaultCell().setBorder(0);
				/*
				 * <b>Credit Note Number :${object1.creditNoteCode}<br> Date :
				 * ${object1.creditNoteDate}<br> Reference. No :
				 * ${object1.invoiceNo}<br> Voyage : ${object3.voyage}<br>
				 * Vessel : ${object3.vesselName}<br>
				 */

				nested22.addCell(new Paragraph("Credit Note No", tableFont));
				nested22.addCell(new Paragraph(": " + creditNoteBean.getCreditNoteCode() + "  Date " + creditNoteBean.getCreditNoteDate(), tableFont));

				nested22.addCell(new Paragraph("Reference. No", tableFont));
				nested22.addCell(new Paragraph(": " + creditNoteBean.getSinseqinvoiceNo(), tableFont));

				nested22.addCell(new Paragraph("Voyage", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(voyageVesselBean.getVoyage()) + " Vessel :" + checkNullValue(voyageVesselBean.getVesselName()), tableFont));

				// nested22.addCell(new Paragraph(" BL No.", tableFont));
				// nested22.addCell(new Paragraph(": "+creditNote.getBlno()+
				// " Sailing Date : " +creditNote.getSlDate(), tableFont));

				// nested22.addCell(new Paragraph("Exchange Rate ", tableFont));
				// nested22.addCell(
				// new Paragraph(": " + creditNote.getExchangeRate(),
				// tableFont));
				nested2.addCell(nested22);
				nested1.addCell(nested2);
				table.addCell(nested1);
				table.addCell("");

				float[] width2 = { 0.4f, 0.09f, 0.09f, 0.09f, 0.09f, 0.09f };
				PdfPTable nested3 = new PdfPTable(width2);
				nested3.addCell(new Paragraph("  Description	of Charges", tableFont));

				nested3.addCell(new Paragraph(" VAT (%)", tableFont));

				nested3.addCell(new Paragraph(" VAT Amt(USD)", tableFont));

				nested3.addCell(new Paragraph(" VAT Amt(USD)", tableFont));

				nested3.addCell(new Paragraph(" Amount-" + creditNoteBean.getCurrencyCode(), tableFont));

				nested3.addCell(new Paragraph(" Amount-USD", tableFont));

				PdfPCell cell2;
				PdfPCell cell3;

				Iterator it = creditNoteBean.getCredittables().iterator();
				StringBuffer std = new StringBuffer();
				std.append("Subject:" + creditNoteBean.getNarration() + "\n ");
				while (it.hasNext()) {
					CreditNoteDetailBean invoice0 = (CreditNoteDetailBean) it.next();
					String acchead = invoice0.getAccountHeadName();

					if (!"".equals(acchead) && acchead != null) {

						std.append("\n");
						std.append(invoice0.getAccountHeadName());
						// std.append("\n " + invoice0.getAccountHeadName() +
						// "");
					} // serial num not empty
					if (invoice0.getNarration() != null) {
						std.append("\n " + invoice0.getNarration() + "\n");
					} else {
						std.append("\n ");
					}

				} // while close
				cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));

				cell2.setFixedHeight(270f);

				nested3.addCell(cell2);
				StringBuffer sta = new StringBuffer();
				Iterator it1 = creditNoteBean.getCredittables().iterator();
				while (it1.hasNext()) {
					CreditNoteDetailBean invoice = (CreditNoteDetailBean) it1.next();
					sta.append("\n\n	");
					String acchead = invoice.getAccountHeadName();

					// acchead not empty
					sta.append(invoice.getVatCode());
					sta.append("\n\n ");

				} // while close

				StringBuffer stamte = new StringBuffer();
				Iterator its2 = creditNoteBean.getCredittables().iterator();
				while (its2.hasNext()) {
					CreditNoteDetailBean invoice2 = (CreditNoteDetailBean) its2.next();
					stamte.append("\n\n	");
					Double vatUSD = invoice2.getVatUsd();

					// acchead not empty
					stamte.append(invoice2.getVatUsd());
					stamte.append("\n\n ");

				} // while close

				StringBuffer stamta = new StringBuffer();
				Iterator its1 = creditNoteBean.getCredittables().iterator();
				while (its1.hasNext()) {
					CreditNoteDetailBean invoice3 = (CreditNoteDetailBean) its1.next();
					stamta.append("\n\n	");
					Double vaAed = invoice3.getVatAed();

					// acchead not empty
					stamta.append(invoice3.getVatAed());
					stamta.append("\n\n ");

				} // while close

				StringBuffer stamt = new StringBuffer();
				Iterator its = creditNoteBean.getCredittables().iterator();
				while (its.hasNext()) {
					CreditNoteDetailBean invoice1 = (CreditNoteDetailBean) its.next();
					stamt.append("\n\n	");
					String acchead = invoice1.getAccountHeadName();

					// acchead not empty
					stamt.append(invoice1.getTcamount());
					stamt.append("\n\n ");

				} // while close

				StringBuffer stamtl = new StringBuffer();
				Iterator it2 = creditNoteBean.getCredittables().iterator();
				while (it2.hasNext()) {
					CreditNoteDetailBean invoice4 = (CreditNoteDetailBean) it2.next();
					stamtl.append("\n\n	");
					// String acchead = invoice2.getAccountHeadName();

					stamtl.append(invoice4.getBcamount());
					stamtl.append("\n\n");

				} // while close

				/*
				 * Iterator it7 = creditNoteBean.getCredittables().iterator();
				 * 
				 * while (it7.hasNext()) { CreditNoteDetailBean invoice7 =
				 * (CreditNoteDetailBean) it7.next(); Double VATUSD = 0.0;
				 * Double vtusd = invoice7.getVatUsd(); VATUSD = VATUSD + vtusd;
				 * creditNoteBean.setTotalvatUsd(String.valueOf(VATUSD)); }
				 * 
				 * Iterator it9 = creditNoteBean.getCredittables().iterator();
				 * 
				 * while (it9.hasNext()) { CreditNoteDetailBean invoice9 =
				 * (CreditNoteDetailBean) it9.next(); Double VATAED = 0.0;
				 * Double vtaed = invoice9.getVatAed(); VATAED = VATAED + vtaed;
				 * creditNoteBean.setTotalvatAed(String.valueOf(VATAED)); }
				 */

				int ks = Element.ALIGN_RIGHT;

				cell2 = new PdfPCell(new Paragraph(sta.toString(), tablenormal));
				cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(stamte.toString(), tablenormal));
				cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(stamta.toString(), tablenormal));
				cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
				cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
				cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				nested3.addCell(new Paragraph(" "));

				double total_TC = creditNoteBean.getTotaltc();
				DecimalFormat df = new DecimalFormat("#.##");
				total_TC = Double.valueOf(df.format(total_TC));
				stamt.append(total_TC);
				double total_BC = creditNoteBean.getTotalbc();
				total_BC = Double.valueOf(df.format(total_BC));
				stamt.append(total_BC);

				double vat_usd = Double.valueOf(creditNoteBean.getTotalvatUsd());
				vat_usd = Double.valueOf(df.format(vat_usd));
				stamt.append(vat_usd);

				double vat_aed = Double.valueOf(creditNoteBean.getTotalvatAed());
				vat_aed = Double.valueOf(df.format(vat_aed));
				stamt.append(vat_aed);

				// /////

				cell2 = new PdfPCell(new Paragraph(String.valueOf(""), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell2 = new PdfPCell(new Paragraph(String.valueOf(vat_usd), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell2 = new PdfPCell(new Paragraph(String.valueOf(vat_aed), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell2 = new PdfPCell(new Paragraph(String.valueOf(total_BC), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell2 = new PdfPCell(new Paragraph(String.valueOf(total_TC), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell3 = new PdfPCell(new Paragraph(String.valueOf(""), tableFont));
				cell3.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell3 = new PdfPCell(new Paragraph(String.valueOf(vat_usd), tableFont));
				cell3.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell3 = new PdfPCell(new Paragraph(String.valueOf(vat_aed), tableFont));
				cell3.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell3 = new PdfPCell(new Paragraph(String.valueOf(total_BC), tableFont));
				cell3.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell3 = new PdfPCell(new Paragraph(String.valueOf(total_TC), tableFont));
				cell3.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				table.addCell(nested3);
				table.addCell(new Paragraph("E&O.E. \n", tableFont));

				table.addCell(new Paragraph(creditNoteBean.getBcamountWords() + " \n" + creditNoteBean.getTcamountWords() + " \n", tablenormal));

				table.addCell("\n");
				table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,\n        PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
				table.addCell("\n");
				Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

				// Paragraph pk=new Paragraph("Bank Details", fontk);

				/*
				 * table.addCell(new Paragraph("Bank Details :", fontk));
				 * table.addCell("\n"); float[] width3 = { 0.5f, 0.5f };
				 * PdfPTable nested4 = new PdfPTable(width3);
				 * nested4.getDefaultCell().setBorder(0); PdfPTable nested41 =
				 * new PdfPTable(1); PdfPTable nested42 = new PdfPTable(1);
				 * nested42.getDefaultCell().setBorder(0); StringBuffer st1 =
				 * new StringBuffer();
				 */

				table.addCell(new Paragraph("Bank Details :", fontk));
				// table.addCell("\n");
				// float[] width3 = { 0.7f, 0.15f, 0.15f };
				// int haligment32 = Element.ALIGN_CENTER;

				float[] width4 = { 0.5f, 0.5f };
				PdfPTable nested4 = new PdfPTable(width4);
				// nested4.getDefaultCell().setBorder(0);
				nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
				nested4.addCell(new Paragraph("", tableFont));

				// nested4.setHorizontalAlignment(haligment32);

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

				// float[] width4 = { 0.5f, 0.5f };
				float[] widthdubai = { 0.30f, 0.35f, 0.35f };
				nested4 = new PdfPTable(widthdubai);
				nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
				nested4.addCell(new Paragraph("Marsa Liner Shipping LLC", tableFont));
				 nested4.addCell(new Paragraph("", tableFont));

				cell11 = new PdfPCell(new Paragraph("Bank Name\n\n ", tablenormal));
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

				cell12 = new PdfPCell(new Paragraph("Swift Code\n\n ", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				cell13 = new PdfPCell(new Paragraph("For USD Remittance:\n\n ", tableFont));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);
				
				cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				cell14 = new PdfPCell(new Paragraph("USD Account Number\n\n ", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				cell14 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);
				
				cell14 = new PdfPCell(new Paragraph("", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				cell15 = new PdfPCell(new Paragraph("IBAN Number (USD A/c)\n\n ", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);

				cell15 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);
				
				cell15 = new PdfPCell(new Paragraph("", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);

				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

				cell16 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);
				
				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("\n\n", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);
				
				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("For AED Remittance:\n\n ", tableFont));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("  \n\n ", tablenormal));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("  \n\n ", tablenormal));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell19 = new PdfPCell(new Paragraph("AED Account Number\n\n ", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);

				cell19 = new PdfPCell(new Paragraph("", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);
				
				cell19 = new PdfPCell(new Paragraph("", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);

				cell10 = new PdfPCell(new Paragraph("IBAN Number (AED A/c)\n\n ", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);

				cell10 = new PdfPCell(new Paragraph("", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);
				
				cell10 = new PdfPCell(new Paragraph("", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);

				table.addCell(nested4);

				nested41.addCell(new Paragraph(st1.toString(), tablenormal));
				cell2 = new PdfPCell(new Paragraph("    ", tableFont));
				int valigment = Element.ALIGN_MIDDLE;
				int haligment = Element.ALIGN_CENTER;
				int haligment2 = Element.ALIGN_RIGHT;
				cell2.setVerticalAlignment(valigment);
				cell2.setHorizontalAlignment(haligment2);
				cell2.setBorder(0);

				nested42.addCell(cell2);
				nested4.addCell(nested41);
				nested4.addCell(nested42);

				table.addCell(nested4);

				table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				//
				table.setTotalWidth(800);
				// table.writeSelectedRows(0, -1, 0, 600,
				// writer.getDirectContent());
				document.add(table);

				document.close();
			}

			else {
				Invoice invoiceResultBean = new Invoice();
				invoiceResultBean = printInvoice(creditNoteBean.getInvoiceNo(), creditNoteBean.getCompanyCode());
				voyageVesselBean = getVesselVoyageDetail(creditNoteBean.getInvoiceNo());
				System.out.println("location" + invoiceResultBean.getLocationName());
				System.out.println("DigitalSignatureStatus" + signatureBean.getStatus());
				// path2="/home/sathya/raghavan/Feeder/mail";
				// String path2 =
				// "C:/Paragon/Kannan/WorkspaceParagonJAN26/feederworkingold/webapp/";
				Document document = new Document(PageSize.A4, 2, 2, 2, 2);
				Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
				path = path + "/" + creditNo + ".pdf";
				PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(path));
				document.open();
//				System.out.println("path2::::::::::::::" + path2);
				if ("C0001".equals(invoiceResultBean.getSlInvLocation())) {

					// Image jpg = Image.getInstance(path2 + "/img" +
					// File.separator + "marsalogo.png");
					String logoImage = "https://80.227.247.14:8041/MARSALINER/img/marsalogo.png";
					System.out.println("logoImage:::::::::::::" + logoImage);
					Image jpg = Image.getInstance(logoImage);
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				} else if ("C0007".equals(invoiceResultBean.getSlInvLocation())) {
					String logoImage = "https://80.227.247.14:8041/MARSALINER/img/marsalogo.png";
					Image jpg = Image.getInstance(logoImage);
					System.out.println("logoImage:::::::::::::" + logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "marsalogo.png");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				} else if ("MUMBAI".equals(invoiceResultBean.getLocationName())) {
					String logoImage = "https://80.227.247.14:8041/MARSALINER/img/marsalogo.png";
					Image jpg = Image.getInstance(logoImage);
					System.out.println("logoImage:::::::::::::" + logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "marsalogo.png");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				} else if ("SINGAPORE".equals(invoiceResultBean.getLocationName())) {
					String logoImage = "https://80.227.247.14:8041/MARSALINER/img/marsalogo.png";
					Image jpg = Image.getInstance(logoImage);
					System.out.println("logoImage:::::::::::::" + logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "gfs_logo_sin_replace.jpg");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
																		// 60);
					document.add(jpg);

				} else if ("AMERICA".equals(invoiceResultBean.getLocationName())) {
					String logoImage = "https://80.227.247.14:8041/MARSALINER/img/America_logo.jpg";
					Image jpg = Image.getInstance(logoImage);
					System.out.println("logoImage:::::::::::::" + logoImage);
					// Image jpg = Image.getInstance(path2 + "img" +
					// File.separator + "America_logo.jpg");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
					jpg.scalePercent(100, 60);
					document.add(jpg);

				}

				PdfPTable table = new PdfPTable(1);
				table.getDefaultCell().setBorder(0);
				table.setWidthPercentage(90f);
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				Font font1 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 6);

				table.addCell("\n");

				table.addCell(new Paragraph("CREDIT NOTE \n", font8));

				table.addCell("");

				float[] widths = { 0.45f, 0.05f, 0.45f };
				PdfPTable nested1 = new PdfPTable(widths);
				nested1.getDefaultCell().setBorder(0);
				PdfPTable nested11 = new PdfPTable(1);
				// PdfPCell cell = new PdfPCell();
				Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
				Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

				PdfPTable nestedadd = new PdfPTable(1);
				nestedadd.getDefaultCell().setBorder(0);

				nestedadd.addCell(new Paragraph(invoiceResultBean.getPayerName(), tableFont));
				nestedadd.addCell(new Paragraph(invoiceResultBean.getAddress1(), tableFont));
				nestedadd.addCell(new Paragraph(invoiceResultBean.getAddress1(), tableFont));
				nestedadd.addCell(
						new Paragraph("Fax No :" + checkNullValue(invoiceResultBean.getFaxno()) + " Tel No :" + checkNullValue(invoiceResultBean.getOfficeTelephone()), tableFont));

				nested11.addCell(nestedadd);
				nested1.addCell(nested11);
				nested1.addCell("");
				float[] width31 = { 0.13f, 0.32f };
				PdfPTable nested2 = new PdfPTable(1);
				PdfPTable nested22 = new PdfPTable(width31);
				nested22.getDefaultCell().setBorder(0);
				/*
				 * <b>Credit Note Number :${object1.creditNoteCode}<br> Date :
				 * ${object1.creditNoteDate}<br> Reference. No :
				 * ${object1.invoiceNo}<br> Voyage : ${object3.voyage}<br>
				 * Vessel : ${object3.vesselName}<br>
				 */

				nested22.addCell(new Paragraph("Credit Note No", tableFont));
				nested22.addCell(new Paragraph(": " + creditNoteBean.getCreditNoteCode() + "  Date " + creditNoteBean.getCreditNoteDate(), tableFont));

				nested22.addCell(new Paragraph("Reference. No", tableFont));
				nested22.addCell(new Paragraph(": " + creditNoteBean.getSinseqinvoiceNo(), tableFont));

				nested22.addCell(new Paragraph("Voyage", tableFont));
				nested22.addCell(new Paragraph(": " + checkNullValue(voyageVesselBean.getVoyage()) + " Vessel :" + checkNullValue(voyageVesselBean.getVesselName()), tableFont));

				nested2.addCell(nested22);
				nested1.addCell(nested2);
				table.addCell(nested1);
				table.addCell("");
				float[] width2 = { 0.7f, 0.15f, 0.15f };
				PdfPTable nested3 = new PdfPTable(width2);
				nested3.addCell(new Paragraph("  Description	of Charges", tableFont));
				nested3.addCell(new Paragraph(" Amount-" + creditNoteBean.getCurrencyCode(), tableFont));
				nested3.addCell(new Paragraph(" Amount-USD", tableFont));

				PdfPCell cell2;

				Iterator it = creditNoteBean.getCredittables().iterator();
				StringBuffer std = new StringBuffer();
				std.append("Subject:" + creditNoteBean.getNarration() + "\n ");
				while (it.hasNext()) {
					CreditNoteDetailBean invoice0 = (CreditNoteDetailBean) it.next();
					String acchead = invoice0.getAccountHeadName();

					if (!"".equals(acchead) && acchead != null) {

						std.append("\n");
						std.append(invoice0.getAccountHeadName());
						// std.append("\n " + invoice0.getAccountHeadName() +
						// "");
					} // serial num not empty
					if (invoice0.getNarration() != null) {
						std.append("\n " + invoice0.getNarration() + "\n");
					} else {
						std.append("\n ");
					}

				} // while close
				cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));

				cell2.setFixedHeight(270f);

				nested3.addCell(cell2);
				StringBuffer stamt = new StringBuffer();
				Iterator its = creditNoteBean.getCredittables().iterator();
				while (its.hasNext()) {
					CreditNoteDetailBean invoice1 = (CreditNoteDetailBean) its.next();
					stamt.append("\n\n	");
					String acchead = invoice1.getAccountHeadName();

					// acchead not empty
					stamt.append(invoice1.getTcamount());
					stamt.append("\n\n ");

				} // while close

				StringBuffer stamtl = new StringBuffer();
				Iterator it2 = creditNoteBean.getCredittables().iterator();
				while (it2.hasNext()) {
					CreditNoteDetailBean invoice2 = (CreditNoteDetailBean) it2.next();
					stamtl.append("\n\n	");
					// String acchead = invoice2.getAccountHeadName();

					stamtl.append(invoice2.getBcamount());
					stamtl.append("\n\n");

				} // while close
				int ks = Element.ALIGN_RIGHT;
				cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
				cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
				cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				nested3.addCell(new Paragraph(" "));

				double total_TC = creditNoteBean.getTotaltc();
				DecimalFormat df = new DecimalFormat("#.##");
				total_TC = Double.valueOf(df.format(total_TC));
				stamt.append(total_TC);
				double total_BC = creditNoteBean.getTotalbc();
				total_BC = Double.valueOf(df.format(total_BC));
				stamt.append(total_BC);

				cell2 = new PdfPCell(new Paragraph(String.valueOf(total_BC), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				cell2 = new PdfPCell(new Paragraph(String.valueOf(total_TC), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				table.addCell(nested3);
				table.addCell(new Paragraph("E&O.E. \n", tableFont));

				table.addCell(new Paragraph(creditNoteBean.getBcamountWords() + " \n" + creditNoteBean.getTcamountWords() + " \n", tablenormal));

				table.addCell("\n");
				table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,\n        PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
				table.addCell("\n");
				Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

				// Paragraph pk=new Paragraph("Bank Details", fontk);

				/*
				 * table.addCell(new Paragraph("Bank Details :", fontk));
				 * table.addCell("\n"); float[] width3 = { 0.5f, 0.5f };
				 * PdfPTable nested4 = new PdfPTable(width3);
				 * nested4.getDefaultCell().setBorder(0); PdfPTable nested41 =
				 * new PdfPTable(1); PdfPTable nested42 = new PdfPTable(1);
				 * nested42.getDefaultCell().setBorder(0); StringBuffer st1 =
				 * new StringBuffer();
				 */

				table.addCell(new Paragraph("Bank Details :", fontk));
				// table.addCell("\n");
				// float[] width3 = { 0.7f, 0.15f, 0.15f };
				// int haligment32 = Element.ALIGN_CENTER;

				float[] width4 = { 0.5f, 0.5f };
				PdfPTable nested4 = new PdfPTable(width4);
				// //nested4.getDefaultCell().setBorder(0);
				// nested4.addCell(new Paragraph("Beneficiary Name",
				// tableFont));
				// nested4.addCell(new Paragraph("", tableFont));

				// nested4.setHorizontalAlignment(haligment32);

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

				float[] widthdubai = { 0.30f, 0.35f,0.35f };
				nested4 = new PdfPTable(widthdubai);
				nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
				nested4.addCell(new Paragraph("Marsa Liner Shipping LLC", tableFont));
				 nested4.addCell(new Paragraph("", tableFont));

				cell11 = new PdfPCell(new Paragraph("Bank Name\n\n ", tablenormal));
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

				cell12 = new PdfPCell(new Paragraph("Swift Code\n\n ", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				

				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);
				
				cell12 = new PdfPCell(new Paragraph("", tablenormal));
				cell12.setFixedHeight(10f);
				nested4.addCell(cell12);
				cell12.setHorizontalAlignment(ks);

				cell13 = new PdfPCell(new Paragraph("For USD Remittance:\n\n ", tableFont));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);
				
				cell13 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell13.setFixedHeight(10f);
				nested4.addCell(cell13);
				cell13.setHorizontalAlignment(ks);

				cell14 = new PdfPCell(new Paragraph("USD Account Number\n\n ", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				cell14 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);
				
				cell14 = new PdfPCell(new Paragraph("", tablenormal));
				cell14.setFixedHeight(10f);
				nested4.addCell(cell14);
				cell14.setHorizontalAlignment(ks);

				cell15 = new PdfPCell(new Paragraph("IBAN Number (USD A/c)\n\n ", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);

				cell15 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);
				
				cell15 = new PdfPCell(new Paragraph("", tablenormal));
				cell15.setFixedHeight(10f);
				nested4.addCell(cell15);
				cell15.setHorizontalAlignment(ks);

				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

				cell16 = new PdfPCell(new Paragraph("\n\n ", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);
				
				cell16 = new PdfPCell(new Paragraph("", tablenormal));
				cell16.setFixedHeight(10f);
				nested4.addCell(cell16);
				cell16.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				cell17 = new PdfPCell(new Paragraph("\n\n", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);
				
				cell17 = new PdfPCell(new Paragraph("", tablenormal));
				cell17.setFixedHeight(10f);
				nested4.addCell(cell17);
				cell17.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("For AED Remittance:\n\n ", tableFont));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("  \n\n ", tablenormal));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell18 = new PdfPCell(new Paragraph("  \n\n ", tablenormal));
				cell18.setFixedHeight(10f);
				nested4.addCell(cell18);
				cell18.setHorizontalAlignment(ks);

				cell19 = new PdfPCell(new Paragraph("AED Account Number\n\n ", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);

				cell19 = new PdfPCell(new Paragraph("", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);
				
				cell19 = new PdfPCell(new Paragraph("", tablenormal));
				cell19.setFixedHeight(10f);
				nested4.addCell(cell19);
				cell19.setHorizontalAlignment(ks);

				cell10 = new PdfPCell(new Paragraph("IBAN Number (AED A/c)\n\n ", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);

				cell10 = new PdfPCell(new Paragraph("", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);
				
				cell10 = new PdfPCell(new Paragraph("", tablenormal));
				cell10.setFixedHeight(10f);
				nested4.addCell(cell10);
				cell10.setHorizontalAlignment(ks);

				table.addCell(nested4);

				nested41.addCell(new Paragraph(st1.toString(), tablenormal));
				cell2 = new PdfPCell(new Paragraph("    ", tableFont));
				int valigment = Element.ALIGN_MIDDLE;
				int haligment = Element.ALIGN_CENTER;
				int haligment2 = Element.ALIGN_RIGHT;
				cell2.setVerticalAlignment(valigment);
				cell2.setHorizontalAlignment(haligment2);
				cell2.setBorder(0);

				nested42.addCell(cell2);
				nested4.addCell(nested41);
				nested4.addCell(nested42);

				table.addCell(nested4);

				table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				table.addCell("\n");
				//
				table.setTotalWidth(800);
				// table.writeSelectedRows(0, -1, 0, 600,
				// writer.getDirectContent());
				document.add(table);

				document.close();
			}

		} catch (Exception e) {
			e.printStackTrace();
			path = "";
		}
		return path;
	}

	@Override
	public CreditNoteResultBean submitCNPreProd(String creditNoteCode) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.submitCNPreProd(creditNoteCode);
	}

	@Override
	public CreditNoteResultBean cancelCNPreProd(String uuid) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.cancelCNPreProd(uuid);
	}

	@Override
	public CreditNoteResultBean submitCNProd(String creditNoteCode) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.submitCNProd(creditNoteCode);
	}

	@Override
	public CreditNoteResultBean cancelCNProd(String uuid) {
		// TODO Auto-generated method stub
		return objCreditNoteDAO.cancelCNProd(uuid);
	}

}