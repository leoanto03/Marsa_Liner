package com.feedertech.finance.invoice.stackinvoice;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.commercial.bunkerRate.BunkerRateEmployeeBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.finance.invoice.invoicegenerate.Email;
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

@Service
public class StackInvoiceServiceImpl implements StackInvoiceService {

	@Autowired
	StackInvoiceDao objStackInvoiceDao;

	@Override
	public List<StackInvoiceBean> getPendingInvoiceList(StackInvoiceBean bean) {
		return objStackInvoiceDao.getPendingInvoiceList(bean);
	}

	@Override
	public List<StackInvoiceBean> getGeneralInvoiceList(int limit, int offset, String formCode, String userId) throws Exception {

		return objStackInvoiceDao.getGeneralInvoiceList(limit, offset, formCode, userId);
	}
	
	@Override
	public List<StackInvoiceBean> getGeneralInvoiceViewList(int limit, int offset, String formCode, String userId) throws Exception {

		return objStackInvoiceDao.getGeneralInvoiceViewList(limit, offset, formCode, userId);
	}
	
	@Override
	public List<StackInvoiceBean> getinvoiceNo(String pocode) {
		return objStackInvoiceDao.getinvoiceNo(pocode);
		
		
		
	}
	
	
	@Override
	public List<StackInvoiceBean> getGeneralInvoiceSearchList(int limit, int offset, String formCode, String userId,String invoiceNo) throws Exception {

		return objStackInvoiceDao.getGeneralInvoiceSearchList(limit, offset, formCode, userId,invoiceNo);
	}

	@Override
	public List<StackInvoiceBean> getMloMaster(String sCustomerCode, String sPol) {
		return objStackInvoiceDao.getMloMaster(sCustomerCode, sPol);
	}

	@Override
	public List<StackInvoiceBean> getCustomerList() {
		return objStackInvoiceDao.getCustomerList();
	}

	@Override
	public List<StackInvoiceBean> getVesselList() {
		return objStackInvoiceDao.getVesselList();
	}

	@Override
	public List<StackInvoiceBean> getVoyageList(String vesselCode) {
		return objStackInvoiceDao.getVoyageList(vesselCode);
	}

	@Override
	public List<StackInvoiceBean> getportList(String sVoyageCode) {
		return objStackInvoiceDao.getportList(sVoyageCode);
	}

	@Override
	public List<StackInvoiceBean> getAccountHeadList() {
		return objStackInvoiceDao.getAccountHeadList();
	}

	@Override
	public StackInvoiceResultBean saveGeneralInvoice(StackInvoiceBean objGeneralInvoiceBean,String userId,String mode) throws Exception {
		return objStackInvoiceDao.saveGeneralInvoice(objGeneralInvoiceBean,userId,mode);
	}

	@Override
	public List<StackInvoiceBean> getBlList(String sVoyageCode, String sPol, String sCustomer) {
		// TODO Auto-generated method stub
		return objStackInvoiceDao.getBlList(sVoyageCode, sPol, sCustomer);
	}

	@Override
	public StackInvoiceBean edit(String generalInvoiceNo) {
		// TODO Auto-generated method stub
		return objStackInvoiceDao.edit(generalInvoiceNo);
	}

	@Override
	public StackInvoiceBean fetchDetailList(String sBlno) {
		// TODO Auto-generated method stub
		return objStackInvoiceDao.fetchDetailList(sBlno);
	}

	@Override
	public List<StackInvoiceBean> getCompanyList() {
		return objStackInvoiceDao.getCompanyList();
	}

	@Override
	public String getCompanyCurrency(String sCompanyCode) {
		return objStackInvoiceDao.getCompanyCurrency(sCompanyCode);
	}

	@Override
	public PrintStackInvoiceBean getGeneralInvoiceForView(String invoiceNo) {
		return objStackInvoiceDao.getGeneralInvoiceForView(invoiceNo);
	}

	@Override
	public BunkerRateEmployeeBean getUserMail(String userId) {
		return objStackInvoiceDao.getUserMail(userId);
	}

	@Override
	public String getPayerMail(String payerId) {
		return objStackInvoiceDao.getPayerMail(payerId);
	}

	@Override
	public String generatePDF(Email email, PrintStackInvoiceBean objGeneralInvoiceBean, String path) {
		Properties pr = System.getProperties();
		String sFinalOutputPath = "";
		ArrayList contr_slotmsg_list = new ArrayList();
		contr_slotmsg_list = objStackInvoiceDao.getSlotDetail(objGeneralInvoiceBean.getVoyage(), objGeneralInvoiceBean.getMloCode(),
				objGeneralInvoiceBean.getPol(), objGeneralInvoiceBean.getPod(), objGeneralInvoiceBean.getInvoiceNo());

		path = path + objGeneralInvoiceBean.getMloCode().trim() + "/";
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
			String path2 = "/home/ubuntu/GeneratedFiles/invoice/";
			if ("C0001".equals(objGeneralInvoiceBean.getCompanyCode())) {
				Image jpg = Image.getInstance(path2 + "img" + File.separator + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("C0007".equals(objGeneralInvoiceBean.getCompanyCode())) {
				Image jpg = Image.getInstance(path2 + "img" + File.separator + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("DUBAI".equals(objGeneralInvoiceBean.getLocation())) {
				Image jpg = Image.getInstance(path2 + "img" + File.separator + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("MUMBAI".equals(objGeneralInvoiceBean.getLocation())) {
				Image jpg = Image.getInstance(path2 + "img" + File.separator + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("SINGAPORE".equals(objGeneralInvoiceBean.getLocation())) {

				Image jpg = Image.getInstance(path2 + "img" + File.separator + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
																	// 60);
				document.add(jpg);

			} else if ("AMERICA".equals(objGeneralInvoiceBean.getLocation())) {
				Image jpg = Image.getInstance(path2 + "img" + File.separator + "America_logo.jpg");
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
			if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else {
				table.addCell("\n");
			}

			if ("C0003".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else if ("C0004".equals(objGeneralInvoiceBean.getCompanyCode())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else {
				table.addCell(new Paragraph("INVOICE \n", font8));
			}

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

			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getMloName()), tableFont));
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerAddress()), tableFont));

			nestedadd.addCell(new Paragraph("Tel No :" + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerPhoneNo()), tableFont));
			nestedadd.addCell(new Paragraph("E-mail :" + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getCustomerEmail()), tableFont));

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
			nested22.addCell(new Paragraph("Inv. No", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceNo()), tableFont));
			nested22.addCell(new Paragraph("Inv. Date", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(objGeneralInvoiceBean.getInvoiceDate()), tableFont));

			nested22.addCell(new Paragraph("Vessel", tableFont));
			nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getVesselName()), tableFont));

			nested22.addCell(new Paragraph("Voyage", tableFont));
			nested22.addCell(new Paragraph(": " + checkNullValue(objGeneralInvoiceBean.getVoyage()), tableFont));

			nested22.addCell(new Paragraph(" "));
			nested22.addCell(new Paragraph(" "));

			nested22.addCell(new Paragraph(" "));

			nested2.addCell(nested22);
			nested1.addCell(nested2);
			table.addCell(nested1);
			table.addCell("");
			float[] width2 = { 0.7f, 0.15f, 0.15f };
			PdfPTable nested3 = new PdfPTable(width2);
			nested3.addCell(new Paragraph("Description	of Charges", tableFont));
			nested3.addCell(new Paragraph("BC Amount-" + objGeneralInvoiceBean.getCompanyCurrency(), tableFont));
			nested3.addCell(new Paragraph("TC Amount-" + objGeneralInvoiceBean.getCurrencyName(), tableFont));
			PdfPCell cell2;

			List<StackInvoiceDetailBean> alDetailList = objGeneralInvoiceBean.getGiDtl();
			Iterator<StackInvoiceDetailBean> it = alDetailList.iterator();
			StringBuffer std = new StringBuffer();
			while (it.hasNext()) {
				StackInvoiceDetailBean invoice0 = it.next();
				String acchead = invoice0.getAccountHeadName();

				int slno = invoice0.getSlNo();

				if (slno == 1) {
					std.append("Subject:" + invoice0.getNarration() + " ");
					std.append("\n");

				} // serial num not empty
				if (slno == 1) {
					std.append("\n");
				}

				std.append("\n" + invoice0.getAccountHeadName() + " ");
				// acchead not empty

				std.append("\n " + invoice0.getNarration() + "\n");

			} // while close
			cell2 = new PdfPCell(new Paragraph(std.toString(), tablenormal));

			cell2.setFixedHeight(270f);

			nested3.addCell(cell2);
			StringBuffer stamt = new StringBuffer();
			Iterator<StackInvoiceDetailBean> its = alDetailList.iterator();
			while (its.hasNext()) {
				StackInvoiceDetailBean invoice1 = its.next();

				String acchead = invoice1.getAccountHeadName();
				int slno = invoice1.getSlNo();

				if (slno == 1) {
					stamt.append("\n");

				} // serial num not empty

				// acchead not empty
				stamt.append("\n\n ");
				stamt.append(invoice1.getBcAmount());
				stamt.append("\n ");

			} // while close

			StringBuffer stamtl = new StringBuffer();
			Iterator<StackInvoiceDetailBean> it2 = alDetailList.iterator();
			while (it2.hasNext()) {
				StackInvoiceDetailBean invoice2 = it2.next();

				String acchead = invoice2.getAccountHeadName();
				int slno = invoice2.getSlNo();
				// String pol = invoice2.getPol();
				if (slno == 1) {
					stamtl.append("\n");

				}

				stamtl.append("\n\n");

				stamtl.append(invoice2.getTcAmount());
				stamtl.append("\n");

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
			nested3.addCell(new Paragraph("Exchange Rate         : " + objGeneralInvoiceBean.getExchangeRate() + "                     						 Total",
					tableFont));
			cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
			cell2.setHorizontalAlignment(ks);
			nested3.addCell(cell2);
			cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
			cell2.setHorizontalAlignment(ks);

			nested3.addCell(cell2);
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
				nested3.addCell(new Paragraph("Zero Rated GST@ 6%        : " + " " + "                     						 ", tableFont));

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

			}
			table.addCell(nested3);
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(objGeneralInvoiceBean.getTotalBCAmountInWords() + " \n" + objGeneralInvoiceBean.getTotalTCAmountInWords()
					+ " \n", tablenormal));

			table.addCell("\n");
			table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
			table.addCell("\n");
			Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

			// Paragraph pk=new Paragraph("Bank Details", fontk);

			table.addCell(new Paragraph("Bank Details :", fontk));
			table.addCell("\n");
			float[] width3 = { 0.5f, 0.5f };
			PdfPTable nested4 = new PdfPTable(width3);
			nested4.getDefaultCell().setBorder(0);
			PdfPTable nested41 = new PdfPTable(1);
			// PdfPTable nested412 = new PdfPTable(2);
			PdfPTable nested42 = new PdfPTable(1);
			nested42.getDefaultCell().setBorder(0);
			StringBuffer st1 = new StringBuffer();
			// StringBuffer st11 = new StringBuffer();

			if (("C0001".equalsIgnoreCase(objGeneralInvoiceBean.getCompanyCode()))
					|| ("C0002".equalsIgnoreCase(objGeneralInvoiceBean.getCompanyCode()))) {
				st1.append(" Bene Name: Marsa Liner Shipping LLC\n");
			}

			else if ("AMERICA".equals(objGeneralInvoiceBean.getLocation())) {

			} else if ("DUBAI".equals(objGeneralInvoiceBean.getLocation())) {

				st1.append(" Bene Name: Marsa Liner Shipping LLC\n");
			}

			nested41.addCell(new Paragraph(st1.toString(), tablenormal));
			cell2 = new PdfPCell(new Paragraph("     "));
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
			// st2.append("Website:www.marsaocean.com\n");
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
		} catch (DocumentException de) {
			System.err.println(de.getMessage());
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		/*
		 * try { String BLgenerated = generalInvoice.getBlgenerated(); String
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
	public boolean reverseInvoice(String invoiceNo) {
		// TODO Auto-generated method stub
		return objStackInvoiceDao.reverseInvoice(invoiceNo);
	}

}
