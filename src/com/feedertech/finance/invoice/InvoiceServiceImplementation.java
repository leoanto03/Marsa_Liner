package com.feedertech.finance.invoice;

import java.awt.Color;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.StringReader;
import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceServiceTAX;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.invoice.stackinvoice.StackInvoiceBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.documentation.BillOfLaddingBean;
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
public class InvoiceServiceImplementation implements InvoiceService {

	@Autowired
	InvoiceDAO invoicedao;

	@Autowired
	ExportLogDAO exportdao;

	@Override
	public void updateMailSentDetails(int seq) throws Exception {
		invoicedao.updateMailSentDetails(seq);
	}

	@Override
	public void updateMailSentErrorDetails(int seq, String msg) throws Exception {
		invoicedao.updateMailSentErrorDetails(seq, msg);
	}

	@Override
	public int insertMailSentDetails(String invoiceValue, String userId, String attachment, String fromEmail, String toEmail) throws Exception {
		return invoicedao.insertMailSentDetails(invoiceValue, userId, attachment, fromEmail, toEmail);
	}

	@Override
	public List<InvoiceBean> getInvoiceList(int limit, int offset, String userId) throws Exception {
		return invoicedao.getInvoiceList(limit, offset, userId);
	}

	@Override
	public boolean ssiinvoice(String invoice) throws Exception {
		return invoicedao.ssiinvoice(invoice);
	}

	@Override
	public Invoice printInvoice(String invoiceNo, String compLoc, String selectedDropDown) throws Exception {
		// TODO Auto-generated method stub
		return invoicedao.printInvoice(invoiceNo, compLoc, selectedDropDown);
	}

	@Override
	public InvoiceIssuerProfile getInvoiceIssuerProfile(String invoiceNo) throws Exception {
		return invoicedao.getInvoiceIssuerProfile(invoiceNo);
	}

	@Override
	public InvoiceIssuerProfile getDraftInvoiceIssuerProfile(String invoiceNo) throws Exception {
		return invoicedao.getDraftInvoiceIssuerProfile(invoiceNo);
	}

	@Override
	public String getInvoiceCreatorEmail(String invoiceNo) throws Exception {
		return invoicedao.getInvoiceCreatorEmail(invoiceNo);
	}

	@Override
	public boolean isInvoiceCreatorSpecialBankUser(String invoiceNo) throws Exception {
		return invoicedao.isInvoiceCreatorSpecialBankUser(invoiceNo);
	}

	@Override
	public Invoice printInvoicePreview(String invoiceNo, String compLoc, String selectedDropDown) throws Exception {
		// TODO Auto-generated method stub
		return invoicedao.printInvoicePreview(invoiceNo, compLoc, selectedDropDown);
	}

	@Override
	public Invoice printInvoice2(String invoiceNo, String compLoc) throws Exception {
		// TODO Auto-generated method stub
		return invoicedao.printInvoice2(invoiceNo, compLoc);
	}

	@Override
	public Invoice printInvoiceNew(String invoiceNo, String compLoc) throws Exception {
		// TODO Auto-generated method stub
		return invoicedao.printInvoiceNew(invoiceNo, compLoc);
	}

	@Override
	public List<Invoice> printInvoiceList(String invoiceNo, String selectedDropDown) throws Exception {
		// TODO Auto-generated method stub
		return invoicedao.printInvoiceList(invoiceNo, selectedDropDown);
	}

	@Override
	public List<Invoice> printInvoiceListPreview(String invoiceNo, String selectedDropDown) throws Exception {
		// TODO Auto-generated method stub
		return invoicedao.printInvoiceListPreview(invoiceNo, selectedDropDown);
	}

	@Override
	public List<Invoice> printInvoiceListNew(String invoiceNo) throws Exception {
		// TODO Auto-generated method stub
		return invoicedao.printInvoiceListNew(invoiceNo);
	}

	@Override
	public BillOfLadingBean viewBL(Invoice invoice, String billtype) throws Exception {
		return invoicedao.viewBL(invoice, billtype);
	}

	@Override
	public List<BillOfLaddingBean> printBL(Invoice invoice, String billtype) throws Exception {
		return invoicedao.printBL(invoice, billtype);
	}

	@Override
	public BillOfLadingBean viewBLPreview(Invoice invoice, String billtype) throws Exception {
		return invoicedao.viewBLPreview(invoice, billtype);
	}

	// @Override
//	public BillOfLaddingBean printBLPreview(Invoice invoice, String billtype) throws Exception {
	// return invoicedao.printBLPreview(invoice, billtype);
	// }

	@Override
	public BillOfLaddingBean printBLPreview(Invoice invoice, String billtype) throws Exception {
		return invoicedao.printBLPreview(invoice, billtype);
	}

	@Override
	public List<SlotMessageDtlBean> slotmessageList(Invoice invoice, List<Invoice> searchList) throws Exception {
		// TODO Auto-generated method stub
		return invoicedao.slotmessagedtlList(invoice, searchList);
	}

	@Override
	public List<SlotMessageDtlBean> slotmessageListPreview(Invoice invoice, List<Invoice> searchList) throws Exception {
		// TODO Auto-generated method stub
		return invoicedao.slotmessagedtlListPreview(invoice, searchList);
	}

	@Override
	public InvoiceBean getVessel() {
		return invoicedao.getVessel();
	}

	@Override
	public InvoiceBean getVoyage(String vesselid) {
		return invoicedao.getVoyage(vesselid);
	}

	@Override
	public InvoiceBean getVoyageService(String voyageNo) {
		return invoicedao.getVoyageService(voyageNo);
	}

	@Override
	public InvoiceBean getPort(String voyageNo) {
		return invoicedao.getPort(voyageNo);
	}

	@Override
	public InvoiceBean getMlo(String voyageNo, String port, String slot) {
		return invoicedao.getMlo(voyageNo, port, slot);
	}

	@Override
	public InvoiceBean getSlot(String voyageNo, String port) {
		return invoicedao.getSlot(voyageNo, port);
	}

	@Override
	public InvoiceBean getBlno(String voyageNo, String port, String slot, String mlo) {
		return invoicedao.getBlno(voyageNo, port, slot, mlo);
	}

	@Override
	public List changeBlgetPort(String blNo) {
		return invoicedao.changeBlgetPort(blNo);
	}

	@Override
	public InvoiceBean changeBlNogetPort(String blNo) {
		return invoicedao.changeBlNogetPort(blNo);
	}

	@Override
	public List changeQuoNo(String quotationNo, String blNo, String slot) {
		return invoicedao.changeQuoNo(quotationNo, blNo, slot);
	}

	@Override
	public InvoiceBean getCompany() {
		return invoicedao.getCompany();
	}

	@Override
	public InvoiceResultBean getTableHeading() {
		return invoicedao.getTableHeading();
	}

	@Override
	public List getTableValue(String quotationNo, String blno, String pol, String pod) {
		return invoicedao.getTableValue(quotationNo, blno, pol, pod);
	}

	@Override
	public void saveInvoice(InvoiceBean objInvoiceBean, double grandTotal, String userId) {
		invoicedao.saveInvoice(objInvoiceBean, grandTotal, userId);
	}

	@Override
	public boolean checkBL(String blno) {
		return invoicedao.checkBL(blno);
	}

	@Override
	public void saveInvoice1(InvoiceBean invoiceList, InvoiceBean objInvoiceBean) {
		invoicedao.saveInvoice1(invoiceList, objInvoiceBean);
	}

	@Override
	public String invoiceNo(String companyName, String year) {
		return invoicedao.invoiceNo(companyName, year);
	}

	@Override
	public void insertSlotMsg(InvoiceBean objInvoiceBean) {
		invoicedao.insertSlotMsg(objInvoiceBean);

	}

	@Override
	public List<InvoiceBean> getVesselList() throws Exception {
		return invoicedao.getVesselList();
	}

	@Override
	public List<InvoiceBean> searchInvoiceDtl(InvoiceBean invoiceBean) throws Exception {
		return invoicedao.searchInvoiceDtl(invoiceBean);
	}

	@Override
	public List<InvoiceBean> getCustomerList() throws Exception {
		return invoicedao.getCustomerList();
	}

	@Override
	public String getattachedformat(String invoice) throws Exception {
		// TODO Auto-generated method stub
		return invoicedao.getattachedformat(invoice);
	}

	@Override
	public String getUserMailId(String userId, String selection) throws Exception {
		// TODO Auto-generated method stub
		return invoicedao.getUserMailId(userId, selection);
	}

	@Override
	public void mailSend(Email email, String path) throws Exception {

		//TempMailUtility.sendMail(email, path);
		MailUtility.sendMail(email, path);

	}

	private StringBuffer generatedcontainerdoc(StringBuffer strcont, ArrayList contr_slotmsg_list) {
		strcont.append("<br><br><br><br><br><br><br><br><br><br><br><br><br><table border='1' width='90%' cellpadding='0' cellspacing='0'  bordercolor='#cccccc' align=center>");
		strcont.append("<tr><td class='gridheadercell' colspan='12' align='center'>CONTAINERS DETAILS</td></tr><tr><td class='bold'>S.No</td><td class='bold'>Voyage</td><td class='bold'>Customer</td><td class='bold'>POL</td>");
		strcont.append("<td class='bold'>POD</td><td class='bold'>TYPE</td><td class='bold'>Container_No</td><td class='bold'>Slot_Size</td><td class='bold'>Weight</td><td class='bold'>IMCO</td><td class='bold'>REFER</td><td class='bold'>Remarks</td></tr>");
		Iterator itc = contr_slotmsg_list.iterator();
		int s = 1;
		while (itc.hasNext()) {
			SlotMessageDtlBean slotMessageDtl = (SlotMessageDtlBean) itc.next();
			strcont.append("<tr><td class='tablespace'><span class=normal>");
			strcont.append(s + "</span></td><td class='tablespace'><span class=normal>");
			// strcont.append(
			// slotMessageDtl.getVessel()
			// + "</span></td><td class='tablespace'><span class=normal>");
			strcont.append(slotMessageDtl.getVoyage() + "</span></td><td class='tablespace'><span class=normal>");
			strcont.append(slotMessageDtl.getMloname() + "</span></td><td class='tablespace'><span class=normal>");
			strcont.append(slotMessageDtl.getPol() + "</span></td><td class='tablespace'><span class=normal>");
			strcont.append(slotMessageDtl.getPod() + "</span></td><td class='tablespace'><span class=normal>");
			strcont.append(slotMessageDtl.getContainerType() + "</span></td><td class='tablespace'><span class=normal>");
			strcont.append(slotMessageDtl.getContainerNO() + "</span></td><td class='tablespace'><span class=normal>");
			strcont.append(slotMessageDtl.getSlotsize() + "</span></td><td class='tablespace'><span class=normal>");

			strcont.append(slotMessageDtl.getWeight() + "</span></td><td class='tablespace'><span class=normal>");
			strcont.append(slotMessageDtl.getImco() + "</span></td><td class='tablespace'><span class=normal>");
			strcont.append(slotMessageDtl.getRefer() + "</span></td><td class='tablespace'><span class=normal>");
			strcont.append(slotMessageDtl.getRemarks() + "</span></td></tr>");
			s++;
		}
		strcont.append("</table>");
		return strcont;
	}

	private StringBuffer generatebldoc(StringBuffer strBL, BillOfLadingBean billofLading, Invoice invoice, String payer_For_India_Bank_Details) {

		String imagePath = "https://80.227.247.14:8041/MARSALINER";

		strBL.append("<br><br><br><br><br><br>");
		strBL.append("<table border='1' width='100%' cellpadding='0' cellspacing='0'	 align=center height='95%'>");
		strBL.append("<tr><td rowspan=3 colspan=4><span class='blprint'>Shipper</span><br><br><span class='normal'>");
		strBL.append(billofLading.getAshipper());
		strBL.append("</span></td><td colspan=4 class='tablespace'><span style='font-size: 12px; font-weight: bold'>SERVICE BILL OF LADING</span></td></tr><tr>");
		strBL.append("<td colspan='2' class='tablespace' width='13%'><span class='blprint'>Country of Origin</span><br>&nbsp;</td><td colspan='2' class='tablespace'><span class='blprint'>Bill of lading No</span><br><span class='normal'>");
		strBL.append(billofLading.getBillNo() + "</span></td></tr>");
		strBL.append("<tr><td colspan=3 rowspan=2 class='tablespace'><span class='blprint'>F/Agent Name &amp; Ref</span><br>");
		/*
		 * if (billofLading.getAgentName() == null) { strBL.append("&nbsp;-"); }
		 * else {
		 * 
		 * strBL.append(billofLading.getAgentName()); }
		 */
		strBL.append("&nbsp;</td><td colspan=1 rowspan=2 class='tablespace'><span class='blprint'>Shipper's Ref.</span><br>");
		strBL.append("&nbsp;<span class='normal'>");
		if (billofLading.getShipperReference() == null) {
			strBL.append("&nbsp;-");
		} else {

			strBL.append(billofLading.getShipperReference());
		}
		strBL.append("</span></td></tr>");
		strBL.append("<tr><td rowspan=2 colspan=4 class='tablespace'><span class='blprint'>Consignee(if 'To Order' so indicate)</span><br>&nbsp;<span class='normal'>");
		strBL.append(billofLading.getConsignee() + "</span></td></tr>");
		strBL.append("<tr><td rowspan=2 colspan=4 align='center'>");
		/*
		 * if ("C0001".equals(payer_For_India_Bank_Details)) {
		 * strBL.append("<img src='" + imagePath + "/img/gfs_logo_new.jpg'>");
		 * } else if ("C0007".equals(payer_For_India_Bank_Details)) {
		 * strBL.append("<img src='" + imagePath +
		 * "/img/marsalogo.png'>"); } else
		 */if ("DUBAI".equals(invoice.getLocationName())) {
			strBL.append("<img src='" + imagePath + "/MARSALINER/img/marsalogo.png'>");
			//strBL.append("<img src='E:/GLOBAL_FEEDER/MARSALINER/webapp/MARSALINER/img/ParagonLogo.png'>");

		} else if ("MUMBAI".equals(invoice.getLocationName())) {
			strBL.append("<img src='" + imagePath + "/MARSALINER/img/marsalogo.png'>");
		} else if ("SINGAPORE".equals(invoice.getLocationName())) {
			strBL.append("<img src='" + imagePath + "/MARSALINER/img/marsalogo.png'>");
		}
		strBL.append("<br>&nbsp;<span class='normal'>" + invoice.getFooteraddr() + "<br>Tel.:" + invoice.getFooterphno() + "&nbsp;FAX:" + invoice.getFooterfaxno()
				+ "&nbsp;</span></td></tr>");
		strBL.append("<tr><td rowspan=2 colspan=4 class='tablespace'><span class='blprint'>NotifyParty</span><br><br>&nbsp;<span class='normal'>");
		strBL.append(billofLading.getNotifyParty() + "</span></td></tr><tr><td colspan=4>&nbsp;</td></tr>");
		strBL.append("<tr><td colspan=2 class='tablespace'><span class='blprint'>Place of Receipt</span><br>&nbsp;<span class='normal'>");
		strBL.append(billofLading.getPol()
				+ "</span></td><td colspan=1 class='tablespace' width='211'><span class='blprint'>Port of Loading </span><br>&nbsp;<span class='normal'>");
		strBL.append(billofLading.getPol()
				+ "</span></td><td colspan=1 class='tablespace' width='211'><span class='blprint'>Terms of Shipment </span><br>&nbsp;<span class='normal'>");
		strBL.append(billofLading.getTempControl()
				+ "</span></td><td colspan=2 class='tablespace' width='157'><span class='blprint'>Pre Carriage by:</span><br>&nbsp;<span class='normal'>");
		if (billofLading.getCarraige() == null) {
			strBL.append("&nbsp;");
		} else {

			strBL.append(billofLading.getCarraige());
		}
		strBL.append("</span></td><td colspan=2 class='tablespace'><span class='blprint'>Freight to be paid at:</span><br>&nbsp;<span class='normal'>");
		if (billofLading.getPaidAt() == null) {
			strBL.append("&nbsp;");
		} else {

			strBL.append(billofLading.getPaidAt());
		}
		strBL.append("</span></td></tr>");
		strBL.append("<tr><td colspan=3 class='tablespace'><span class='blprint'>Vessel</span><br><span class='normal'>" + billofLading.getVessel() + " ,&nbsp;&nbsp;&nbsp;"
				+ billofLading.getVoyage() + invoice.getSchLeg() + "</span></td><td colspan=1 class='tablespace' width='211'><span class='blprint'>Port of Discharge</span><br>");
		strBL.append("&nbsp;<span class='normal'>" + billofLading.getPod()
				+ "</span></td><td colspan=2 class='tablespace' width='157'><span class='blprint'>Place of Delivery</span><br>&nbsp;<span class='normal'>");

		strBL.append("&nbsp;<span class='normal'>"
				+ /*
					 * billofLading.getDelivery() +
					 */"</span></td><td colspan=1 class='tablespace' width='157'><span class='blprint'>Sailing Date</span><br>&nbsp;<span class='normal'>");

		strBL.append(billofLading.getSailingDate()
				+ "</span></td><td colspan=1 class='tablespace'><span class='blprint'>No. of Bills of lading</span><br>&nbsp;<span class='normal'>" + billofLading.getNoOfBill()
				+ "</span></td></tr>");

		strBL.append("<tr style='height: 3%'><td colspan=2 class='tablespace' align='center'><span class='blprint'>Marks&amp;Numbers</span>&nbsp;</td><td colspan=1 class='tablespace' align='center'><span class='blprint'>No.of Pkgs. or Shipping</span>&nbsp;</td><td colspan=3 class='tablespace' align='center'><span class='blprint'>Description of Goods &amp; Pkgs.</span>");
		strBL.append("&nbsp;</td><td colspan=1 class='tablespace' align='center'><span class='blprint'>Gross Weight</span>&nbsp;</td><td colspan=1 class='tablespace' align='center'><span class='blprint'>Measurement</span>&nbsp;</td></tr>");
		strBL.append("<tr><td colspan=2 rowspan=2 align='center' height='170'><span class='normal'>");
		strBL.append(billofLading.getMarks() + "</span></td><td colspan=1 align='center'  height='145'><span class='normal'>" + billofLading.getPackages()
				+ "</span></td><td colspan=3 align='center'><span class='normal'>" + billofLading.getGoods()
				+ " (AS PER ATTACHED LIST)</span><br>&nbsp;</td><td colspan=1 rowspan=2 align='center'><span class='normal'>" + /*
																																 * billofLading
																																 * .
																																 * getWeight
																																 * (
																																 * )
																																 * +
					 */"</span><br>&nbsp;</td>");
		strBL.append("<td colspan=1 rowspan=2 align='center'><span class='normal'>");
		if (billofLading.getMeasurement() == null) {
			strBL.append("&nbsp;");
		} else {

			strBL.append(billofLading.getMeasurement());
		}

		strBL.append("</span><br>&nbsp;</td></tr>	<tr><td colspan=1 class='tablespace'><span class='normal'>Total: &nbsp;<br>	&nbsp;&nbsp;&nbsp;" + billofLading.getTotal()
				+ "</span></td><td colspan=3 class='tablespace'><span class='normal'>Temperature control Instructions:");
		if (billofLading.getTempControl() == null) {
			strBL.append("&nbsp;");
		} else {

			strBL.append(billofLading.getTempControl());
		}

		strBL.append("</span></td></tr>");

		strBL.append("<tr><td colspan=4 width='60%'><table border=0 cellspacing='5'><tr><td><span class='blprint1'>"
				+ "The term 'carriage by sea' by definition being	transport goods, merchandise or their packing inclusive of "
				+ "containers and any type between one port and another port, the	carrier is not and shall not be responsible for <br><br>"
				+ "  a) Any damage occasioned to the goods arising out of or in relation	to the loading of containers on or of the vessel and/or<br><br>"
				+ "  b) Any damage containers before the loading and after the unloading of the said containers from the vessel;<br><br>"
				+ "  c) Any damage caused to containers on board the vessel by other containers in the course of loading or unloading of those other"
				+ "     containers on board the vessel by stevedores;and/or<br><br> "
				+ "  d) Any damage caused to containers prior to the loading and	subsequent to the unloading of other containers arising out of the"
				+ "     vessels ancillary equipment(or any part there of)coming into contact with the said containers lying on the quayside should <br><br>"
				+ "  e) Any mis-information on the Import General Manifest and re-export of import containers and where appropriate to fumish guarantees to the carrier's agent if these are breached.</span></td></tr></table></td>"
				+ "<td colspan=4 style='text-align: justify'><table border=0 cellspacing='10'><tr>");

		strBL.append("<td><span class='blprint1' style='text-align: justify'>RECEIVED on board vessel at port of receipt named herein the container  as enumerated below apparent good	order and condition	unless otherwise stated (weight,measure,brand contents,quality"
						+ " and value unknown).to be transported	as provided herein for delivery alongside at mentioned port of discharge (for as<br> "
						+ " near to as the vessel may safety get)subject always to the exceptions,limitations condition and liberties mentioned on this and the reverse side here of ,which are	mutually agreed upon by	acceptance of this Bill of Lading in witness where of the stated "
						+ " number of original Bill of Lading all of this tenor and date have been signed,one of which being accomplished the other(s) to stand void.<br><br>	Place and date of issue<u>&nbsp;&nbsp;&nbsp;&nbsp;DUBAI&nbsp;&nbsp;&nbsp;&nbsp;</U><br>	Signed on behalf of the Carrier: <br><br>by<br>&nbsp;&nbsp;As"
						+ "Agents</span></td>	</tr></table></td></tr></table><table width='100%'><tr><td class='normal'>    ***This is a Computer Generated BL and does not requires signature and seal*****  </td><TD class='normal' style='text-align: right'>Page 1 of 2</TD> </tr></table>");

//		strBL.append("<table border='0' width='100%' cellpadding='0' cellspacing='0'  align=center height='99%'><tr><TD><TABLE cellpadding='7' cellspacing='0' ><tr><td class='blterms' ><b>CONDITIONS OF CARRIAGE</b> <br><br>"
//				+ " 1.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	DEFINITIONS: Carrier means the party on whose behalf the Bill of Lading has been signed.<br>"
//				+ "“Goods means the cargo accepted form the Shipper and includes any Container not supplied by or on behalf of the Carrier.<br><br>"
//				+ "“Merchant” includes the Shipper, Holder, Consignee, the receiver of the Goods, any person owning or entitled to the possession of the Goods or this Bill of Lading and anyone acting on behalf on any such persons.<br><br>"
//				+ "“Holder means any person for the time being in possession of this Bill of Lading to whom the property in the Goods has passed on by reason of the consignment of the Goods or the endorsement of this Bill or otherwise.<br><br>"
//				+ "References to the internal law of a State shall be deemed to exclude all principles of private international law applied by such state.<br><br>"
//				+ "2&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; CARRIER’S TARIFF The terms of the Carrier’s applicable Tariff are incorporated herein. Copies of the relevant provisions of the applicable Tariff are obtainable from the Carrier upon request in the case of inconsistency between the Bill of Lading and the applicable Tariff the Bill of Lading shall prevail.<br><br>"
//				+ "3.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	WARRANTY, the Merchant warrants that in agreeing to the terms hereof he is or has the authority of the person owing or entitled to the possession of the goods and the Bill of Lading.<br><br>"
//				+ "4.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;	SUB-CONTRACTING (i) The Carrier shall be entitled to sub-contract on any terms and the whole or part of the person owning or entitled to the possession of the Goods and the Bill of Lading<br><br>"
//				+ "(ii) The Merchant undertakes that no claim or allegation shall be made against any servant, agent or sub-contractor, including, without limiting he generality of the foregoing terminal and depot operators, of the Carrier which imposes or attempts to impose upon any of them or any vessel owned by any of hem any liability whatsoever in connection with the Goods, and, if any such claim or allegation should nevertheless be made, to indemnity the Carrier against all consequences thereof. Without prejudice to the foregoing, every such servant, agent and sub-contractor, including without limiting the generality of the foregoing terminal and depot operators, shall have the benefit of all provisions herein benefiting the Carrier as if such provisions were expressly for their benefit; and in entering into this contract the Carrier as if such provisions were expressly for their benefit; and in entering into this contract the Carrier, to the extent of those provisions, does so not only on its own behalf, but also as agent and trustee for such servants, agents and Sub-contractors, including, without limiting the generality of the foregoing terminal and depot operators.<br>"
//				+ "<br>(iii) The expression ‘sub-contractor’ in this clause shall include direct and indirect sub-contractors and their respective servants and agents.<br>"
//				+ "5.	&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;CARRIER’S RESPONSIBILITY, (i) The Carrier shall be liable for loss of or damage to the Goods occurring between the time when he receives the Goods for transportation and the time of delivery.<br>"
//				+ "(ii) The Carrier shall, however, be relieved of liability for any loss or damages if such   loss or damage   arose or resulted from:<br><br>"
//				+ "(a)&nbsp;	&nbsp;&nbsp;The wrongful act or neglect of the Merchant.<br><br>(b)&nbsp;&nbsp;&nbsp;	Compliance with the instructions of the person entitled to give them:<br><br>"
//				+ "(c)&nbsp;&nbsp;&nbsp;	The lack of or insufficient of or defective conditions of packing in the case of Goods which, by their nature, are liable to wastage or to be damaged when not packed or when not properly packed.<br><br>"
//				+ "(d)&nbsp;&nbsp;&nbsp;	Handling loading, stowage or unloading of the Goods by or on behalf of the Merchant.<br><br>"
//				+ "(e)&nbsp;&nbsp;&nbsp;	Inherent vice of the goods:<br><br>	(f)&nbsp;&nbsp;&nbsp;	Insufficiency or inadequacy of marks or numbers on the Goods, covering or containers;<br><br>"
//				+ "(g)&nbsp;&nbsp;&nbsp;	Strikes or lock-outs or stoppage or restraints of labour from whatever cause whether partial or general’<br><br>"
//				+ "(h)&nbsp;&nbsp;&nbsp;	Any cause or event which the Carrier could not avoid and the consequence whereof he could not prevent by the exercise of reasonable diligence.<br><br>"
//				+ "(iii) Where under sub-clause (ii) the Carrier is not under any liability in respect of some of the factors causing the loss or damage he shall only be liable to the extent that those factors for which he is liable under this Clause have <br>contributed to the loss or damage.<br><br>"
//				+ "(iv) The burden  of proving that the loss or damage was due to one or more  of the causes, or events specified in (n) (b) and (h) of sub-clause (ii) shall rest upon the  Carrier.<br><br>"
//				+ "When the Carrier establishes that in the circumstances of the case, the loss or damage could be attributed to one or more of the causes, or events, specified in (c) to (g) of sub-clause (ii), it shall be presumed that it was so caused. The Merchant shall, however be entitled to prove that the loss or damage was not in fact, caused either wholly or partly by one or more of the causes or events.<br><br>"
//				+ "6.	&nbsp;&nbsp;&nbsp;THE AMOUNT OF COMPENSATION, (i) When the carrier is liable for compensation in respect of loss or damage of the Goods such compensation shall be calculated by reference to the invoice value of the goods plus freight charges and insurance if paid.<br><br>"
//				+ "(ii) If there is no invoice value of the Goods, such compensation shall be calculated by reference to the value of such Goods at the place and time they are delivered to the Merchant in accordance with the contract or should have been delivered. The value of the Goods shall be fixed according to the commodity exchange price of, if there be no such price according to the current market price or if there be no commodity exchange price or current market place, by reference to the normal value of goods of the same kind and quality.<br><br>"
//				+ "(iii) Compensation shall not, however, exceed US$2 per kilo or gross weight of the goods lost or damaged.<br><br>"
//				+ "(iv) Higher compensation may be claimed only when with the consent of the Carrier the value of the Goods declared by the shipper which exceeds the limits laid down in this clause has been stated in this Bill of Lading. In that case the amount of the declared value shall be substituted for that limit. Any partial loss or damage shall be adjusted pro rata on the basis of such declared value.<br><br>"
//				+ "7.	&nbsp;&nbsp;&nbsp;SPECIAL PROVISIONS (1) Notwithstanding anything provided for in Clauses 5 and 6 of this Bill of Lading and subject to Clauses 18 and 19, if it can be proved where the loss of damage occurred, the Carrier and the Merchant shall, as to the liability of the Carrier, be entitled to require such liability to be determined<br><br>"
//				+ "(a)	by the provisions contained in any international convention or national law, which provisions:<br><br>"
//				+ "(i)	cannot be departed from by private contract to the detriment of the Merchant (claimant??), and <br><br>"
//				+ "	(ii) would have applied if the Merchant had made a separate and direct contract with the Carrier in respect of the particular  stage of transport where the loss or damage occurred and received as evidence thereof any particular document which must be issued if such international convention or national law shall apply.<br><br>"
//				+ "Provided that an international convention or national  law may be invoked as aforesaid only if it would have been applicable, if the contract referred to in (ii) above were governed.<br><br>"
//				+ "	(1)	Where the loss or damage occurred between the time that the Goods were received by the Carrier for transportation and the time that the Goods were loaded at the port of loading, by the  national law of the State of the place or receipt, or [not clear]<br><br>"
//				+ "	(2) where the loss or damage occurred during damage by sea, by the  national law of the final port of discharge, or  [not clear]<br><br>"
//				+ "(3)	Where the loss or damage occurred between the time that the Goods were discharged at the final port of discharge and the time that the Goods were delivered to the Merchant by the  national law of the State of the place of delivery or<br><br>"
//				+ "(b) subject to (a) [the latter, plus 1, 2 and 3 need proper links between the sentences and may be redrafting]<br>"
//				+ "	(i)by the Hague Rules contained in the international Convention at Brussels for the Unification of Certain Rules Relating to Bill of Lading dated 25th August, 1924 as amended by the Brussels Protocol of 23rd February 1968, if the loss or damage is proved to have occurred at sea or on inland waterways, for the purposes of this sub-clause the limitation of liability under the Hague Rules shall be deemed to be £100 sterling, lawful money of the United Kingdom per package or until and references in the Hague Rules to carriage by sea shall be deemed to include references to carriage by inland waterways and the Hague Rules shall be construed accordingly, or<br><br>"
//				+ "(ii) by standard Japanese Railway Transportation Clauses if the loss or damage is proved to have occurred during carriage by road in Japan, or<br><br>"
//				+ "	(iii) by Japanese Railway Transportation Business  law and Ministerial Ordinance for Railway Transportation  if the loss or damage is proved to have occurred during carriage by rail in Japan.<br><br>"
//				+ "	(2) If the whole of the carriage undertaken by the Carrier is limited to carriage from a Container Yard CY or Container Freight Station (CFS) in or immediately adjacent to sea terminal at the port of loading to a  Container Yard or CFS in or immediately adjacent to the sea terminal at the port of discharge, the liability of the Carrier shall be determined by the national law which shall be applicable to the carriage by sea under paragraph (a) above or ailing which by the Hague Rules referred to in (1) (b) (i) above irrespective of whether the loss or damage is proved to have occurred during the period of carriage at sea or port or subsequent thereto.<br><br></td>"
//				+ "<td class='blterms'>(8)&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;GENERAL (I) The Carrier does not undertake that the Goods shall arrive at the port of discharge or place of delivery at any particular time or to meet any particular market or  so and save as provided in Clause ??? the  Carrier shall in no circumstances be liable for any direct, indirect or consequential loss or damage caused by delay and shall in no cases exceed the freight for the transport covered by the Bill of Lading.<br><br>"
//				+ "(ii) Save as otherwise provided herein, the Carrier shall in no circumstances be liable for direct or indirect or consequential loss or damage arising from any other cause whatsoever.<br><br>"
//				+ "(iii) The terms of this Bill of Lading shall govern the responsibility of the Carrier in connection with or arising out of the supply of a Container to the Merchant whether before or after the Goods are received by the Carrier for transportation or delivered to the Merchant.<br><br>"
//				+ "(9) &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;NOTICE OF LOSS, TIME BAR (i) Unless notice of loss or damage to the Goods and the general nature of it be given in writing to the Carrier at the place of delivery before or at the time of removal of the Goods into the custody of the person entitled to delivery thereof under this Bill of Lading, or if the loss or damage be not apparent within seven consecutive days thereafter, such removal shall be prima facie evidence of the delivery by the Carrier of the Goods as described in this Bills of Lading.<br>"
//				+ "(ii) Subject to paragraph (iii) below the Carrier shall be discharged of all liability under this Bill of Lading unless suit is brought and written Notice thereof given to the Carrier within nine months after the delivery if the goods have been received for transportation or the date when the goods should have been delivered<br><br>"
//				+ "(iii) Notwithstanding paragraph (ii) above, if the whole of the carriage undertaken by the Carrier is limited to the carriage from a CY or CFS in or immediately adjacent to the sea terminal at the port of loading to a CY or CFS in or adjacent to the sea terminal at the port of discharge, the Carrier shall be discharged from all liability whatsoever in respect of the Goods, unless suit is brought within one year  after  delivery of the goods or of the date when they should have been delivered.<br><br>10. &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;DEFENCES AND LIMITS FOR THE CARRIER, (i) The defences and limits of liability provided for in this  Bill of Lading shall apply in any action against the Carrier for loss of damage to the Goods whether the action can be founded in  contract or in tort.<br><br>(ii) The Carrier shall be entitled to the benefit of the limitation of liability provided for in Clause 6, sub-clause (iii) if it is proved that the loss or damage resulted  from an act or omission of the Carrier done with intent to cause damage or recklessly and with knowledge that damage would probably result.<br><br>11. &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;SHIPPER-PACKED CONTAINERS, If a container  has not been filled, packed, stuffed, stowed or loaded by the Carrier, the Carrier shall not be liable for loss or damage to the content  and the Merchant shall indemnify the Carrier against any loss, damage, liability or expense incurred by the carrier, if such loss, damage, liability or expense has been cause by.:<br><br>"
//				+ " a)  the manner in which the container has been filled, packed, stuffed, stowed or loaded; or<br><br>"
//				+ "b) The unsuitability of the contents for carriage in Containers: or<br><br>c) The unsuitability  or defective condition of the Container arising without any want of due diligence on the part of the Carrier to make the Container reasonably fit for the purpose for which it is required; or<br><br>"
//				+ "d) The unsuitability or defective condition of the container which would have been apparent upon reasonable inspection by the merchant at or prior to the time when the Container was filled, packed, stuffed, stowed or loaded.<br><br>e) The provisions contained in this Clause also apply with respect to trailers, transportable tanks, flats and pallets which have not been filled, packed, stuffed, stowed or loaded by the Carrier.<br>f) the Carrier does not accept liability for damage due to the unsuitability or defective condition of reefer equipment or trailers supplied by the Merchant.<br><br>	12. &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;INSPECTION OF GOODS The carrier shall be entitled but under no obligation, to open any Container at any time and to inspect the contents. If it thereupon appears that the contents or any part thereof cannot safely or properly be carried or carried further at all or without incurring any additional expense or taking any measure in relation to the Container or its contents or any part thereof, the Container may abandon the transportation thereof and/or take any measures and/or incur any reasonable additional expense to carry or to continue the carriage or to store the same ashore or afloat under cover or in the open at any place, which storage shall be deemed to constitute due delivery under this Bill of Lading. The Merchant shall  indemnify the Carrier against any reasonable additional expense so incurred.<br><br>13. &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;DESCRIPTION OF GOODS, (i) This Bill of lading shall be prima facie evidence of the receipt by the Carrier in apparent good order and condition except as otherwise noted of the total number of Containers or other packages or units enumerated overleaf. Proof to the contrary shall not be admissible when this Bill of Lading has been transferred to a third party acting in good faith.<br>"
//				+ "<br>(ii) No representation is made by the Carrier as to the weight, contents, measures, quantity, quality, description, condition, marks numbers or value of the Goods and the Carrier shall be under no responsibility whatsoever in respect of such description or particulars.<br><br>14.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;SHIPPER’S RESPONSIBILITY (i) The Shipper warrants to the Carrier that the particulars relating to the Goods as set overleaf have been checked by the Shippers on receipt of this Bill of Lading and that such particulars and any other particulars furnished by or on behalf of the Shippers are correct.<br><br>(ii) The Shippers shall indemnify the Carrier against all loss, damage expenses arising or resulting from inaccuracies in or inadequacy of such particulars. The right of the Carrier to such indemnity shall in no way limit his responsibility and liability under this Bill of Lading to any person other than the Shipper.<br><br>15. &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;FREIGHT AND CHARGES, (i) Freight and charges shall be deemed fully earned receipt of the Goods by the Carrier and shall be paid and non-refundable in any event.<br><br>(ii) The Merchant’s attention is drawn to the stipulations concerning currency in which the freight and charges are to be paid rate of exchange, devaluation and other contingencies relative to freight and charges in the applicable Tariff.<br><br>	(iii) The freight has been calculated on the basis of particulars furnished by or on behalf of the Shippers. The Carrier may at any time open any container or other package or unit in order to reweigh, re-measure or revalue the contents, and if the particulars furnished by or behalf of the Shippers are incorrect, it is agreed that a sum equal to either by or on behalf of the Shipper are incorrect, it is agreed that a sum equal to either five times the difference between the correct freight and the freight charged or to double the correct freight less the freight charged, whichever sum is the smaller, shall be payable as liquidated damages to the Carrier.<br><br>"
//				+ "	(iv) Full freight hereunder shall be due and payable at the place where this Bill of Lading is issued, by the Shipper in cash without deduction on receipt of the Goods or part thereof by the Carrier for Shipment even if stated in this Bill of Lading to be payable elsewhere and shall be deemed to have been fully earned upon such receipt of such goods. All charges due there under together with freight (if not paid at the port of loading as aforesaid) shall be due from and payable on demand by the Shipper, and severally liable to the Carrier therefore) at such port or place as the Carrier may require, vessel or cargo lost or not lost from any cause whatsoever.<br><br>16.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;LIEN, The Carrier shall have a lien on the Goods and any documents relating thereto for [for any amount ???] payable to the Carrier under this Contract and for general average contributions to whomsoever due and for the costs of recovering the same and also for all previously unsatisfied debts whatsoever due to the carrier by the Merchant, and for that purpose shall have the right to enforce such lien in any manner, including  selling the Goods by public auction or private treaty without notice to the Merchant.<br><br>17.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; OPTIONAL STOWAGE (i) The goods may be stowed by Carrier in Containers or similar article or transport used to consolidate goods.<br><br>(ii) Goods stowed in Containers other than flats or pallets whether by the Carrier or the Merchant may be carried on or under deck without notice to the merchant Such Goods (other than livestock) whether carried on deck or under deck shall participate in general average and shall be deemed to be within the definition of goods for the purpose of Hague Rules.<br><br>	18.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;DECK CARGO(not being Goods stowed in Containers other than flats or pallets) which are stated herein to be carried on deck are carried without responsibility on the part of the Carrier for loss or damage of whatsoever nature arising during carriage by sea whether caused by unseaworthiness  or negligence or any other cause whatsoever.<br><br>"
//				+ "19. &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;LIVESTOCK, Livestock are carried at the sole risk of the Merchant. The Carrier shall be under no liability whatsoever for any injury illness, delay or destruction howsoever arising even though caused or unfitness of any vessel, craft, conveyance, container or other place existing at any tine in the event of the Master, in his sole discretion, considering that any livestock is likely to be injurious to the health of any other livestock or of any person on board or to cause the vessel to be delayed or impeded in the prosecution of the voyage, such livestock may be destroyed and thrown overboard without any liability attaching to the Carrier. The Merchant shall indemnify the Carrier against the cost of vetenary services on the voyage and of providing forage for any period during which the carriage delayed for any reason whatsoever, and of complying with the regulations of any authority if any country whatsoever with regard to such livestock.<br><br>20. &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;METHODS AND ROUTES OF TRANSPORTATION (i) The Carrier may at any time and without notice to the Merchant.<br><br>(a) use any means of transport or storage whatsoever. <br><br>(b) transfer the Goods from one conveyance to another including transshipping or carrying the same as another vessel than the vessel named overleaf or on any other means of transport whatsoever.<br><br></td><td class='blterms'>(c) proceed by any route to his discretion/whether or not the nearest or most direct or customary or advertised route) and proceed to or stay at any place or port whatsoever once or more often and in any order.<br><br>(d) load and unload the Goods at any place or port (whether or not any such port is named overleaf as the Port of Discharge and store the Goods at any such place or port.<br><br>(e) comply with any orders or recommendations given by any government or any person or body acting or purporting to act as or on behalf or such government or authority or having the terms of the insurance on the conveyance employed by the Carrier the right to give orders or directions.<br><br>"
//				+ "(i) The liberties set out in sub clause (i) may be invoked by the Carrier for any purpose whatsoever including undergoing repairs, towing or being towed, adjusting instruments, dry-docking, and assisting vessels in all situations and anything done in accordance with sub clause  (i) ?? or any delay arising there from shall be deemed to be within the contractual carriage and shall not be a deviation.<br><br>	21.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;MATTERS AFFECTING PERFORMACE if at any time the performance if the contract evidenced by this Bill of Lading is likely to be affected by any hindrance, risk, delay difficulty or disadvantage or whatsoever kind which cannot be avoided by the exercise of reasonable endeavors the Carrier (whether or not the transport is commenced) may without notice to the Merchant treat the performance of this contract as terminated and place the goods or any part to them at the Merchant’s disposal at any place or port which the Carrier may deem safe and convenient, whereupon the responsibility of the Carrier in respect to such Goods shall cease. The carrier shall nevertheless  be entitled to full freight and charges on Goods received for transportation and the /merchant shall pay any additional costs of the carriage to and delivery and the storage at such place or  port. Notwithstanding the above, the Carrier reserves the right to reship the Goods without the Merchant’s consent and without this act constituting an act of conversion and the merchant shall indemnify and  hold the Carrier harmless for all liabilities and expenses incurred.<br>	<br>	22.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; DANGEROUS GOODS (i) The Merchant shall comply with all internationally recognised requirements and all rules which apply according to national law or by reason of international Convention, relating to the carriage of goods of a dangerous nature. The Merchant undertakes not to tender for transportation any Goods which are of a dangerous, inflammable, radio-active, or damaging nature without  giving prior written notice of  exact nature of the danger to the Carrier, indicating to the Carrier, if need be, the precautions to be taken and marking the Goods and the Container or other covering on the outside as required by any laws or regulations which may be applicable during the carriage.<br><br>"
//				+ "(ii) If the requirements of sub-clause (i) are not complied with the Merchant shall indemnify the Carrier against all loss, damage or expense arising out of the Goods being tendered for transportation or handled or carried by the carrier.<br><br>	(iii) goods which are or at any time become dangerous, inflammable, radio-active or damaging may, at any time or place, be unloaded, destroyed or rendered harmless without compensation and [if the Merchant has not given no liability to make any general average contribution in respect of such Goods phrase not clear].<br><br>23.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;REFRIGERATED CARGO, (i) The Merchant undertakes not to tender for transportation any goods which require refrigeration without  giving prior written notice of their nature and particular temperature range to be maintained and in the  case of a refrigerated  Container packed by or on behalf of the Merchant further undertakes that the Goods have been properly stowed in the container and that the thermostatic controls have been adequately set by him before receipt of the Goods by the Carrier, if the above requirements are not compiled with the Carrier shall not be liable for any loss or damage to the goods howsoever arising.<br><br>(2)The Carrier shall not be liable of any loss of or damage to the Goods arising  from talent defects derangement, breakdown, stoppage of the refrigerating machinery plant, insulation  and/or any apparatus of the Container, vessel, conveyance and any other facilities, provided that the Carrier shall before or at the beginning of the transport exercise due diligence to maintain the refrigerated Container in an efficient state.<br><br>	24.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;REGULATIONS RELATING TO GOODS The Merchant shall comply with all regulations or requirements of Customs, port and authorities and shall bear and pay all duties, taxes, fines, imports expenses or losses incurred suffered by reason thereof or reason of any illegal, incorrect or insufficient marking, numbering or addressing of the Goods and indemnity the Carrier respect thereof.<br><br>25.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;NOTIFICATION AND DELIVERY (i) Any mention in this Bill of Lading of parties to be notified of the arrival of the Goods to safety for formation of the Carrier, and failure to give such notification shall not involve the Carrier in any liability nor receive the Merchant of any obligation hereunder.<br><br>"
//				+ "(ii)The Merchant shall take delivery of the Goods within the time provided for in the Carrier’s applicable Tariff.<br><br>	(iii) If the Merchant fails to take delivery of the Goods or part of them in accordance with this Bill of Lading, the Carrier may without notice unstow the Goods or that part thereof and/or store the Goods or that part thereof shore afloat, in the open or under cover. Such storage shall constitute due delivery hereunder, and thereupon all liability whatsoever of the carrier in respect of the Goods or that part thereof shall cease.<br><br>(iv) The Merchant’s attention is drawn to the stipulations concerning free storage time and demurrage contained in the Carrier’s applicable Tariff which is incorporated into this Bill of Lading.<br><br>26.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;BOTH-TO-BLAME, COLLISION, If the (carrying) ship comes into collision with another ship as a result of the negligence of the other ship and act, neglect or default in the navigation or the management of the carrying ship, the Merchant undertakes to pay the Carrier or where the carrier is not owners and in possession of the carrying ship, to pay to the Carrier as trustee for the owner and/or demise charterer of the carrying ship a sum sufficient to indemnify the Carrier and/or the owners and/or demise charterer of the carrying ship against all loss or liability represents loss of or damage to, or any claim whatsoever of the  merchant, paid of payable by the other or non-carrying ship or her owners to the Merchant and set off recouped or recovered by the other or non-carrying ship or her owners, operators, or those in charge of any ship or ships or objects, other than or in addition to the colliding ships or objects are at fault in respect of a collision, contact stranding or other accident.<br><br>27. &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;GENERAL AVERAGE, (i) General average shall be adjusted at any port or place at the option of the Carrier and subject to Clause 17(ii) in accordance with the York Antwerp Rules 1974 as mended 1990, provided that where an adjustment is made in accordance with the law and practice of the United States of America or of any other country having the same or similar law or practice the following clause shall apply.<br><br>New Jason Clause<br><br>"
//				+ "(a) In the event of accident, danger, damage or disaster before of after the commencement of the voyage resulting from any cause whatsoever, whether due to negligence or not, for which or for the consequence of which, the Carrier is not responsible, by statute, contract or otherwise the  Goods and the Merchant shall contribute with the Carrier in general average to the payment of any sacrifices, losses or expenses of a general average nature that may be made or incurred and shall pay salvage and special charges in respect of the Goods.<br><br>(b) If a saving vessel is owned or operated by the Carrier salvage shall be paid for  as fully as if the said-salving vessel belonged to stranger.<br><br>(ii) If the Carrier delivers the Goods without obtaining security for general average contribution , the merchant by taking delivery of the Goods, undertakes personal responsibility to pay such contribution  and provide such cash deposit or other security for the estimated amount of such contribution   as the Carrier  may deem sufficient ??.<br><br>(iii) The Carrier shall be under no obligation to exercise any lien for general average contribution due to the Merchant.<br><br>"
//				+ "28.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; VARIATION OF THE CONTRACT ETC, No servant or agent of the Carrier shall have power to waive of vary any form of this Bill of Lading unless such waiver or variations is in writing and is specifically authorized or ratified in writing by the Carrier.<br><br>29. &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;VESSELS ON CHARTER, In case of goods being carried by a vessel not belonging to the Carrier but chartered by him then the Carrier shall be entitled to any or all right, demurrers prescriptions exemptions from and limitations of liability available to the Owners of the Vessel, as if the Bill of lading  has been issued by the Owner of the Vessel on his behalf.<br><br>30. &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;LAW AND JURISDICTIONS, The Contract evidence hereby or contained herein shall be governed by English Law. Any Claim or other dispute there under shall be solely determined by the English Courts unless the Carrier otherwise agrees in writing.<br><br>"
//				+ "31.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; WAR RISK CLAUSE, The ship shall have liberty to comply with any orders or directions as to departure, arrival routes, ports to call, stoppages, destination delivery or otherwise howsoever given by the government of the nation under whose flag the vessel sails or any other department thereof, or by any other Government or any department thereof, of any person acting or purporting to act with the authority of such Government or any department thereof, or by any committee or person having under the terms of the War Risks insurance on the ship, the right to give such orders or directions and if by reason or and in compliance with any such orders or directions anything is done or is not done the same shall be a fulfillment of the contract voyage and freight shall be payable accordingly.<br><br>"
//				+ "32. &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;DEMISE CLAUSE, If the ship is not owned or chartered by demise to the Company or line by whom this Bill of Lading is issued as may be the case notwithstanding anything that appears to the contrary as the case may be as Principal made through the agency of the said Company or line who act as agents only and shall be under no personal liability whatsoever in respect thereof.<br><br></td><tr></table></TD></tr><tr><td class='normal' style='text-align: right'>Page 2 of 2</td></tr> </TABLE>");

		strBL.append("<body marginheight='0' marginwidth='0' topmargin='0' leftmargin='0'>");
		strBL
				.append("<font style='font-family:arial;font-size: 5px;font-weight: regular;font-style: normal;text-align: justify;line-height: normal;	letter-spacing:normal;'><table border='0' width='100%' cellpadding='0' cellspacing='0'  align=center><tr><TD align='left'><TABLE cellpadding='4' cellspacing='0' width='100%'><tr><td class='blterms' width='50%' ><b>CONDITIONS OF CARRIAGE</b> <br><br>"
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
						+ "</td><td class='blterms' width='50%'>12. INSPECTION OF GOODS The carrier shall be entitled but under no obligation, to open any Container at any time and to inspect the contents. If it thereupon appears that the contents or any part thereof cannot safely or properly be carried or carried further at all or without incurring any additional expense or taking any measure in relation to the Container or its contents or any part thereof, the Container may abandon the transportation thereof and/or take any measures and/or incur any reasonable additional expense to carry or to continue the carriage or to store the same ashore or afloat under cover or in the open at any place, which storage shall be deemed to constitute due delivery under this Bill of Lading. The Merchant shall  indemnify the Carrier against any reasonable additional expense so incurred.<br>"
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
		strBL.append("</body></html>");

		return strBL;

	}

	private ArrayList getslotmsghdr(String voyage, String agent, String mloid, ArrayList searchList) {
		// TODO Auto-generated method stub
		return invoicedao.getslotmsghdr(voyage, agent, mloid, searchList);
	}

	private String checkNullValue(String value) {
		try {

			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			value = "";
			return value;

		}
		return value;
	}

	@Override
	public void GeneratedEDIformat(String invoice, String path) {

		StringBuffer sbedi = new StringBuffer();
		try {
			Invoice bean = invoicedao.getEdiData(invoice);
			String pattern = "yymmdd";
			String patternTime = "HHMM";
			SimpleDateFormat format = new SimpleDateFormat(pattern);
			// UNA
			sbedi.append("UNA");
			sbedi.append(":");
			sbedi.append("+");
			sbedi.append(".");
			sbedi.append("?'");
			// UNB
			sbedi.append("UNB");
			sbedi.append("+");
			sbedi.append("UNOA");
			sbedi.append("+");
			sbedi.append("1");
			sbedi.append("+");
			sbedi.append("DPA");
			sbedi.append("+");
			sbedi.append("WHL");
			sbedi.append("+");
			String date = format.format(new Date());
			sbedi.append(date);
			sbedi.append("+");
			format = new SimpleDateFormat(patternTime);
			String time = format.format(new Date());
			sbedi.append(time);
			sbedi.append("+");
			sbedi.append("105612");
			sbedi.append("+");
			sbedi.append("+");
			sbedi.append("+");
			sbedi.append("+");
			sbedi.append("+");
			sbedi.append("WHD");
			sbedi.append("'");
			sbedi.append("\n");
			// UNH

			sbedi.append("UNH");
			sbedi.append("+");
			sbedi.append("1");
			sbedi.append("+");
			sbedi.append("INVOIC");
			sbedi.append(":");
			sbedi.append("D");
			sbedi.append(":");
			sbedi.append("02A");
			sbedi.append(":");
			sbedi.append("UN");
			sbedi.append("'");
			sbedi.append("\n");

			// BGM

			sbedi.append("BGM");
			sbedi.append("+");
			sbedi.append("380");
			sbedi.append("+");
			sbedi.append(checkNullValue(bean.getInvoiceNo()));
			sbedi.append("+");
			sbedi.append("9");
			sbedi.append("'");
			sbedi.append("\n");

			// DTM

			sbedi.append("DTM");
			sbedi.append("+");
			sbedi.append("3");
			sbedi.append(":");
			sbedi.append(checkNullValue(bean.getInvoiceDate()));
			sbedi.append(":");
			sbedi.append("102");
			sbedi.append("'");
			sbedi.append("\n");

			// NAD

			sbedi.append("NAD");
			sbedi.append("+");
			sbedi.append("PE");
			sbedi.append("+");
			sbedi.append("SIMA TECH");
			sbedi.append("'");
			sbedi.append("\n");

			sbedi.append("LOC");
			sbedi.append("+");
			sbedi.append("9");
			sbedi.append("+");
			sbedi.append(checkNullValue(bean.getPolIso()));
			sbedi.append(":");
			sbedi.append("139");
			sbedi.append(":");
			sbedi.append("6");
			sbedi.append("'");
			sbedi.append("\n");

			sbedi.append("LOC");
			sbedi.append("+");
			sbedi.append("12");
			sbedi.append("+");
			sbedi.append(checkNullValue(bean.getPodIso()));
			sbedi.append(":");
			sbedi.append("139");
			sbedi.append(":");
			sbedi.append("6");
			sbedi.append("'");
			sbedi.append("\n");
			int i = 1;
			int seg = 6;
			if (bean.getInvDetailData() != null && bean.getInvDetailData().size() > 0) {
				for (Invoice list : bean.getInvDetailData()) {

					// LIN

					sbedi.append("LIN");
					sbedi.append("+");
					sbedi.append(i);
					sbedi.append("'");
					sbedi.append("\n");
					seg++;
					// IMD
					sbedi.append("IMD");
					sbedi.append("+");
					sbedi.append("F");
					sbedi.append("'");
					sbedi.append("\n");
					seg++;
					// QTY
					sbedi.append("QTY");
					sbedi.append("+");
					sbedi.append("104");
					sbedi.append("+");
					sbedi.append(list.getQty());
					sbedi.append("'");
					sbedi.append("\n");
					seg++;
					// RFF
					sbedi.append("RFF");
					sbedi.append("+");
					sbedi.append("VN");
					sbedi.append(":");
					sbedi.append("'");
					sbedi.append("\n");
					seg++;
					if (list.getContainerDetails() != null && list.getContainerDetails().size() > 0) {
						for (Invoice contlist : list.getContainerDetails()) {

							sbedi.append("EQD");
							sbedi.append("+");
							sbedi.append("CN");
							sbedi.append("+");
							sbedi.append(checkNullValue(contlist.getContainerId()));

							sbedi.append("+");
							sbedi.append(checkNullValue(contlist.getIsocode()));
							sbedi.append("+");
							sbedi.append("+");
							sbedi.append("2");
							sbedi.append("+");
							sbedi.append("4");
							sbedi.append("'");
							sbedi.append("\n");
							seg++;
						}
					}
					// PRI

					sbedi.append("PRI");
					sbedi.append("+");
					sbedi.append("INV");
					sbedi.append(":");
					sbedi.append(list.getRate());
					sbedi.append("'");
					sbedi.append("\n");
					seg++;
					// CUX

					sbedi.append("CUX");
					sbedi.append("+");
					sbedi.append("1");
					sbedi.append(":");
					sbedi.append(checkNullValue(bean.getCurrency()));
					sbedi.append(":");
					sbedi.append("4");
					sbedi.append("'");
					sbedi.append("\n");
					seg++;
					i++;
				}
			}

			// UNS

			sbedi.append("UNS");
			sbedi.append("+");
			sbedi.append("S");
			sbedi.append("'");
			sbedi.append("\n");
			seg++;
			// MOA

			sbedi.append("MOA");
			sbedi.append("+");
			sbedi.append("39");
			sbedi.append("+");
			sbedi.append(bean.getTotalamount());
			sbedi.append("+");
			sbedi.append(checkNullValue(bean.getCurrency()));
			sbedi.append("+");
			sbedi.append("17");
			sbedi.append("'");
			sbedi.append("\n");
			seg++;

			sbedi.append("UNT");
			sbedi.append("+");
			sbedi.append(seg++);
			sbedi.append("+");
			sbedi.append("1");
			sbedi.append("'");
			sbedi.append("\n");

			// UNZ
			sbedi.append("UNZ");
			sbedi.append("+");
			sbedi.append("1");
			sbedi.append("+");
			sbedi.append("105612");
			sbedi.append("'");
			sbedi.append("\n");
			writeExcel(sbedi.toString(), path, invoice);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private static void writeExcel(String ediFormat, String path, String InvoiceNumber) {
		String l_str_file_out = path + "/" + InvoiceNumber + ".edi";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {

			File pfile = new File(path);
			if (!pfile.exists()) {
				pfile.mkdir();
			}

			File file = new File(l_str_file_out);

			// if file doesnt exists, then create it
			if (!file.exists()) {
				file.createNewFile();
			}

			FileWriter fw = new FileWriter(file.getAbsoluteFile());
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write(ediFormat);
			bw.close();

		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {

			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}

	private ArrayList fetchInvoicedetails(String invoice) {
		// TODO Auto-generated method stub
		return null;
	}

	private void getheadings(Sheet sheet1, Workbook wb) {

		Row row1 = sheet1.createRow((short) 0);
		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);
		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("Vendor Code");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style);
		cell.setCellValue("Vendor Name");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style);
		cell.setCellValue("Invoice ID");
		sheet1.setColumnWidth((short) 3, (short) ((20 * 8) / ((double) 1 / 20)));
		cell = row1.createCell((short) 3);
		cell.setCellStyle(style);
		cell.setCellValue("Invoice Date");
		cell = row1.createCell((short) 4);
		cell.setCellStyle(style);
		cell.setCellValue("Due Date");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style);
		cell.setCellValue("Invoice Currency");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style);
		cell.setCellValue("Invoice Total Amount");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style);
		cell.setCellValue("Cost Code");
		sheet1.setColumnWidth((short) 8, (short) ((30 * 8) / ((double) 1 / 20)));
		cell = row1.createCell((short) 8);
		cell.setCellStyle(style);
		cell.setCellValue("Cost Description");

		cell = row1.createCell((short) 9);
		cell.setCellStyle(style);
		cell.setCellValue("Port/Terminal/Depot");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style);
		cell.setCellValue("Place To");
		sheet1.setColumnWidth((short) 11, (short) ((20 * 8) / ((double) 1 / 20)));
		cell = row1.createCell((short) 11);
		cell.setCellStyle(style);
		cell.setCellValue("Working Date / Gate In");

		cell = row1.createCell((short) 12);
		cell.setCellStyle(style);
		cell.setCellValue("Quantity");

		cell = row1.createCell((short) 13);
		cell.setCellStyle(style);
		cell.setCellValue("Unit Price");

		cell = row1.createCell((short) 14);
		sheet1.setColumnWidth((short) 14, (short) ((30 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style);
		cell.setCellValue("Container No/ Chassis No");

		cell = row1.createCell((short) 15);
		cell.setCellStyle(style);
		cell.setCellValue("Size");

		cell = row1.createCell((short) 16);
		cell.setCellStyle(style);
		cell.setCellValue("Type");

		cell = row1.createCell((short) 17);
		cell.setCellStyle(style);
		cell.setCellValue("Full/Empty");
		cell = row1.createCell((short) 18);
		cell.setCellStyle(style);
		cell.setCellValue("OW");

		cell = row1.createCell((short) 19);
		cell.setCellStyle(style);
		cell.setCellValue("DG");
		cell = row1.createCell((short) 20);
		cell.setCellStyle(style);
		cell.setCellValue("Invoice Voyage");

	}

	private void setHeading(Workbook wb, CellStyle style) {
		// TODO Auto-generated method stub

	}

	private Document generatebldoc2(Document document, List<BillOfLadingBean> billofLadingList, Invoice invoice1, String path, String payer_For_India_Bank_Details)
			throws MalformedURLException, IOException {

		try {
			int index = 0;
			for( BillOfLadingBean billofLading: billofLadingList) {
				document.newPage();
				String imagePath = "http://80.227.247.14:8041";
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
				PdfPCell nes1cell = new PdfPCell(new Paragraph("  Shipper\n\n " + billofLading.getConsignee(), tableFont));
				nes1cell.setColspan(4);
				nes1cell.setFixedHeight(70f);
				nested1.addCell(nes1cell);
				nes1cell = new PdfPCell(new Paragraph(new Paragraph("  Consignee(if 'To Order' so indicate)\n\n\n " + billofLading.getAshipper() + "", tableFont)));
				nes1cell.setColspan(4);
				nes1cell.setFixedHeight(80f);
				nested1.addCell(nes1cell);
				nes1cell = new PdfPCell(new Paragraph(new Paragraph("  NotifyParty\n\n\n " + billofLading.getNotifyParty(), tableFont)));
				nes1cell.setColspan(4);
				nes1cell.setFixedHeight(60f);
				nested1.addCell(nes1cell);

				nes1cell = new PdfPCell(new Paragraph(new Paragraph("  Sailing Date   :  " + billofLading.getSailingDate(), tableFont)));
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

				PdfPCell newscell = new PdfPCell(new Paragraph());
				nescell11.setPadding(0);
				nescell11.setFixedHeight(30f);
				pdfPTable11.addCell(newscell);

				PdfPTable pdfPTable1s = new PdfPTable(2);
				pdfPTable1s.getDefaultCell().setBorder(0);
				PdfPCell nescell1s = new PdfPCell(new Paragraph("  Vessel\n \n" + billofLading.getVessel() + ", " + invoice1.getVoyage() + invoice1.getSchLeg(), tableFont));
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
				nes2cell = new PdfPCell(new Paragraph("  Country of Origin" + billofLading.getPol(), tableFont));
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

				if (billofLading.getShipperReference() == null) {
					strBL1.append(" -");
				} else {
					strBL1.append(billofLading.getShipperReference());
				}
				PdfPTable pdfPTable3 = new PdfPTable(2);
				pdfPTable3.getDefaultCell().setBorder(0);
				nes2cell = new PdfPCell(new Paragraph("  F/Agent Name & Ref\n\n " + strBL.toString(), tableFont));
				// nes2cell.setColspan(3);
				nes2cell.setPadding(0);
				nes2cell.setFixedHeight(50f);
				pdfPTable3.addCell(nes2cell);
				nes2cell = new PdfPCell(new Paragraph("  Shipper's Ref.\n\n " + billofLading.getConsignee(), tableFont));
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

				if ("DUBAI".equals(invoice1.getLocationName())) {
//					String logoImage = context.getRealPath("/MARSALINER/img/ParagonLogo.png");
					String logoImage = imagePath + "/MARSALINER/img/marsalogo.png";
					//String logoImage ="E:/GLOBAL_FEEDER/MARSALINER/webapp/MARSALINER/img/ParagonLogo.png";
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
//					String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
					String logoImage = imagePath + "/MARSALINER/img/marsalogo.png";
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
//					String logoImage = context.getRealPath("/MARSALINER/img/gfs_logo_sin_replace.jpg");
					String logoImage = imagePath + "/MARSALINER/img/marsalogo.png";
					//String logoImage ="E:/GLOBAL_FEEDER/MARSALINER/webapp/MARSALINER/img/ParagonLogo.png";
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
				if (payer_For_India_Bank_Details.equalsIgnoreCase("C0003")) {
				} else if (payer_For_India_Bank_Details.equalsIgnoreCase("C0003")) {
					}
				else{
					nes2cell.setFixedHeight(30f);
					nes2cell.setPadding(0);
					nes2cell.setVerticalAlignment(valign);
					nes2cell.setBorderColorTop(Color.white);
					pdfPTable4.addCell(nes2cell);
					nes2cell = new PdfPCell(new Paragraph("  " + invoice1.getFooteraddr() + "Tel.:" + invoice1.getFooterphno() + " FAX:" + invoice1.getFooterfaxno(), tableFont));
				}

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
				if (billofLading.getCarraige() == null) {
					crr = "";
				} else {
					crr = billofLading.getCarraige();
				}

				if (billofLading.getPaidAt() == null) {
					paid = "";
				} else {

					paid = billofLading.getPaidAt();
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

				pdfPTable21k = new PdfPCell(new Paragraph("  No. of Bills of lading:\n\n  " + "", tableFont));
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
				PdfPCell cellnest = new PdfPCell(new Paragraph("   " + billofLading.getPackages(), tableFont)); new PdfPCell(new Paragraph("   " + billofLading.getMarks(), tableFont));
				cellnest.setFixedHeight(40f);
				cellnest.setBorderColorBottom(Color.WHITE);
				cellnest.setPaddingBottom(0f);
				nest10.addCell(cellnest);
				if (payer_For_India_Bank_Details.equalsIgnoreCase("C0003")) {
					cellnest = new PdfPCell(new Paragraph("   ", tableFont));
				}
				else if(payer_For_India_Bank_Details.equalsIgnoreCase("C0004") ){
					cellnest = new PdfPCell(new Paragraph("   ", tableFont));
					}
				else{
					cellnest = new PdfPCell(new Paragraph("   " + billofLading.getPackages(), tableFont));
				}
				nest10.addCell(cellnest);
				cellnest = new PdfPCell(new Paragraph("SHIPPER OWN CONTAINERS STC, SHIPPER LOAD COUNT AND SEALED \n " + billofLading.getGoods() + " (AS PER ATTACHED LIST)", tableFont));
				nest10.addCell(cellnest);
				cellnest = new PdfPCell(new Paragraph("    " + billofLading.getGrossWeight(), tableFont));
				cellnest.setBorderColorBottom(Color.WHITE);
				cellnest.setPaddingBottom(0f);
				nest10.addCell(cellnest);

				String msg = "";
				String temp = "";
				if (billofLading.getMeasurement() == null) {
					msg = "";
				} else {

					msg = billofLading.getMeasurement();
				}
				nest10.addCell(new Paragraph("  " + msg, tableFont));
				nest10.addCell(new Paragraph("  "));
				if (billofLading.getTempControl() == null) {
					temp = " ";
				} else {

					temp = billofLading.getTempControl();
				}
				nest10.addCell(new Paragraph(" Total: \n    " + billofLading.getTotal(), tableFont));
				nest10.addCell(new Paragraph("  " + temp, tableFont));
				nest10.addCell(new Paragraph("  "));
				nest10.addCell(new Paragraph("  "));
				PdfPCell cell24 = new PdfPCell(nest10);
				cell24.setPadding(0f);
				String location = "";
				if (payer_For_India_Bank_Details.equalsIgnoreCase("C0003")) {
					location = "SINGAPORE";
				} else if (payer_For_India_Bank_Details.equalsIgnoreCase("C0003")) {
					location = "MALAYSIA";
				} else {
					location = "DUBAI";
				}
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
						+ " number of original Bill of Lading all of this tenor and date have been signed,one of which being accomplished the other(s) to stand void.\n\n	Place and date of issue   "+ location +"  \n	Signed on behalf of the Carrier: \n\n by\n  As"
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
						"\n              ***This is a Computer Generated BL and does not requires signature and seal*****                                                                               Page "+(index+1)+" of "+(billofLadingList.size()+1),
						tableFont));
				index++;
			}

		} catch (DocumentException de) {
			System.err.println(de.getMessage());
			de.printStackTrace();
		}
		return document;

	}

	private List<InvoiceServiceTAX> printInvoicetaxList(String invoice) {

		return invoicedao.printInvoicetaxList(invoice);

	}

	@Override
	public String GeneratedinvoiceEDIformat(String invnumber) throws Exception {
		// String path = "/root/MARSA1/MARSA1/MARSALINER/GeneratedFiles/invoice/";
		// String path = "/home/paragon/invoice/";
		// String path = "/MARSA1/Projectfiles/MARSALINER/Work/www/tempfiles/";
		String path = ConfigurationProps.invoiceFilesPath;
		try {
			Invoice invoiceprint = printInvoice(invnumber, "", "");
			ArrayList invoiceList = invoicedao.fetchInvoicedetails(invnumber);

			path = path + invoiceprint.getVoyage() + "/" + invoiceprint.getAgentShortName().trim() + "/";
			File fc = new File(path);
			if (fc.exists()) {

			} else {
				fc.mkdirs();
			}
			path = path + invnumber + ".xlsx";
			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Sheet1");
			sheet1.setZoom(4, 5);
			// Row header = sheet1.createRow((short) 0);
			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial Black");
			// font.setBoldweight(Font.);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);
			// Cell cell = header.createCell((short) 5);
			// cell.setCellStyle(style);
			// cell.setCellValue("Simatech Invoice");
			org.apache.poi.ss.usermodel.Cell cell;
			// sheet1.addMergedRegion(new Region(0, (short) 5, 0, (short) 15));

			// Footer footer = sheet1.getFooter();
			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);
			// iSheet.setMargin(Sheet.LeftMargin, 0);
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
			getheadings(sheet1, wb);
			Row Row = null;
			String voyage = "";
			String payer = "";
			int p1 = 1;
			Iterator itu = invoiceList.iterator();

			while (itu.hasNext()) {

				InvoiceDtlEDI invoice = (InvoiceDtlEDI) itu.next();
				Row = sheet1.createRow((short) p1);

				cell = Row.createCell((short) 0);
				if (invoice.getSimatechcode() == null) {

					cell.setCellValue(invoice.getCustomer());
				} else {
					cell.setCellValue(invoice.getSimatechcode());
				}
				cell = Row.createCell((short) 1);

				if (invoice.getSimatechcode() == null) {

					cell.setCellValue(invoice.getAgent());
				} else {
					cell.setCellValue(invoice.getSimatechname());
				}
				payer = invoice.getAgent();
				System.out.println("payer" + payer);

				cell = Row.createCell((short) 2);
				cell.setCellValue(invoice.getInvoice_no());

				cell = Row.createCell((short) 3);
				cell.setCellValue(invoice.getInvoice_dt());
				cell = Row.createCell((short) 4);
				cell.setCellValue("");
				cell = Row.createCell((short) 5);
				cell.setCellValue(invoice.getCurrency());
				cell = Row.createCell((short) 6);
				cell.setCellValue(invoice.getUsd_amt());

				cell = Row.createCell((short) 7);
				cell.setCellValue(invoice.getAcct_head_code());
				cell = Row.createCell((short) 8);
				cell.setCellValue(invoice.getAcct_head_name());
				cell = Row.createCell((short) 9);
				cell.setCellValue(invoice.getPol_iso());
				cell = Row.createCell((short) 10);
				cell.setCellValue(invoice.getPod_iso());
				cell = Row.createCell((short) 11);
				cell.setCellValue(invoice.getSailing_dt());

				cell = Row.createCell((short) 12);
				// Comment by saravanan on jun 5
				// cell.setCellValue(Integer.parseInt("1"));

				// recomment by anbu on 29-10-2009
				// cell.setCellValue(invoice.getQty());

				cell.setCellValue(Integer.parseInt("1"));

				cell = Row.createCell((short) 13);
				cell.setCellValue(invoice.getUnitprice());

				cell = Row.createCell((short) 14);
				cell.setCellValue(invoice.getContainer_no());
				cell = Row.createCell((short) 15);
				cell.setCellValue(invoice.getSlot_size());
				cell = Row.createCell((short) 16);
				cell.setCellValue(invoice.getType_dcorhc());

				cell = Row.createCell((short) 17);
				cell.setCellValue(invoice.getEmtyfull());
				cell = Row.createCell((short) 18);
				cell.setCellValue("");
				cell = Row.createCell((short) 19);
				cell.setCellValue(invoice.getDg());
				cell = Row.createCell((short) 20);
				cell.setCellValue(invoice.getVoyageIdwithdir());

				voyage = invoice.getVoyage();
				System.out.println("voyage" + voyage);
				cell = Row.createCell((short) 18);
				cell.setCellValue(invoice.getContainer_type());
				p1++;
			}

			FileOutputStream fileOut = new FileOutputStream(path);
			// BufferedWriter fileOut =
			// new BufferedWriter(
			// new FileWriter(path + invnumber + ".xls",
			// false));
			wb.write(fileOut);
			fileOut.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return path;
	}

//	@Override
	/**
	 * Build the emailed PDF FROM the print template (the HTML the controller captured from the
	 * print JSP) via openhtmltopdf, and write it to the same attachment path sendMailPDF uses.
	 * Does NOT send the mail. Returns the written PDF file path, or null on any failure.
	 */
	@Override
	public String writePrintInvoicePdf(String invoiceValue, String compLoc, String selectedDropDown, String html) {
		// Reverted 2026-06-27 with the invoice mail-PDF feature (openhtmltopdf). Now unused
		// (mail branch restored to sendMailPDF). Body commented; returns null so the InvoiceService
		// interface stays satisfied. See memory: invoice-mail-pdf-revert-notes.
		return null;
		/*
		if (html == null || html.length() == 0) {
			return null;
		}
		try {
			byte[] pdf = InvoicePrintPdfRenderer.htmlToPdf(html);
			Invoice invoice = printInvoice(invoiceValue, compLoc, "");
			String payerCenter = checkPayerForIndiaBankDetails(invoiceValue);
			String dir = ConfigurationProps.invoiceFilesPath + invoice.getVoyage() + "/" + invoice.getAgentShortName().trim() + "/";
			File folder = new File(dir);
			if (!folder.exists()) {
				folder.mkdirs();
			}
			String base;
			if (payerCenter.equalsIgnoreCase("C0003") || payerCenter.equalsIgnoreCase("C0028")
				|| payerCenter.equalsIgnoreCase("C0004") || payerCenter.equalsIgnoreCase("C0029")) {
				base = invoice.getReferenceNo();
			} else {
				base = invoiceValue;
			}
			String attachPath = dir + base + selectedDropDown.trim().toUpperCase() + ".pdf";
			FileOutputStream fos = null;
			try {
				fos = new FileOutputStream(attachPath);
				fos.write(pdf);
			} finally {
				if (fos != null) {
					fos.close();
				}
			}
			System.out.println("Print-based invoice PDF written: " + attachPath);
			return attachPath;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
		*/
	}

	public void sendMailPDF(String invoiceValue, String compLoc, String selectedDropDown, Email email, int seq )
			throws Exception {
		// ServletContext context = request.getServletContext();
		List<BillOfLadingBean> billofLading = new ArrayList<>();
		boolean bl_realted_flag = false;

		 String path = ConfigurationProps.invoiceFilesPath;
//		String path = "/home/paragon/Downloads/";
		// String path = "/root/MARSA1/MARSA1/MARSALINER/GeneratedFiles/invoice/";
		// String path = "/home/simaadmin/MARSALINER/GeneratedFiles/invoice/";
		// path = "/home/paragon-anandan/Downloads/Anandh/2017/invoice/";
		List<Invoice> searchList = new ArrayList();
		List<SlotMessageDtlBean> contr_slotmsg_list = new ArrayList();
		Invoice invoice = printInvoice(invoiceValue, compLoc, "");
		InvoiceIssuerProfile issuerProfile = getInvoiceIssuerProfile(invoiceValue);
		searchList = printInvoiceList(invoiceValue, "");
		List<InvoiceServiceTAX> invtaxList = printInvoicetaxList(invoiceValue);

		bl_realted_flag = checkBLRelatedWithPayerCode(invoice.getPayerId());

		if (bl_realted_flag) {
		}

		invoice.setSsinvoice(invoicedao.ssiinvoice(invoiceValue));
		billofLading = invoicedao.viewBLMultipleBL(invoice, "BL");

		String payer_For_India_Bank_Details = checkPayerForIndiaBankDetails(invoiceValue);

		invoice.setPaymentCenter(payer_For_India_Bank_Details);
		List<Invoice> list = new ArrayList<>();

		contr_slotmsg_list = invoicedao.slotmessagedtlList(invoice, list);

		path = path + invoice.getVoyage() + "/" + invoice.getAgentShortName().trim() + "/";

		System.out.println("Usd PDF" + path);

		String mloid = invoice.getCustomer();
		String payerid = invoice.getAgent();

		File fc = new File(path);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}

		Document document = new Document(PageSize.A4, 2, 2, 2, 2);
		Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
		Font font1 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 6);
		try {
			String imagePath = "https://www.marsaocean.com/images/logo.png";
			PdfWriter writer = null;
			if(payer_For_India_Bank_Details.equalsIgnoreCase("C0003") || payer_For_India_Bank_Details.equalsIgnoreCase("C0004") || payer_For_India_Bank_Details.equalsIgnoreCase("C0028") || payer_For_India_Bank_Details.equalsIgnoreCase("C0029")){
				if (selectedDropDown.trim().equalsIgnoreCase("BOTH")) {
					writer = PdfWriter.getInstance(document, new FileOutputStream(path + invoice.getReferenceNo() + "BOTH.pdf"));

				} else if (selectedDropDown.trim().equalsIgnoreCase("USD")) {
					writer = PdfWriter.getInstance(document, new FileOutputStream(path + invoice.getReferenceNo() + "USD.pdf"));
				} else if (selectedDropDown.trim().equalsIgnoreCase("LOCAL")) {
					writer = PdfWriter.getInstance(document, new FileOutputStream(path + invoice.getReferenceNo() + "LOCAL.pdf"));
			}
			else if (selectedDropDown.trim().equalsIgnoreCase("bothAED")) {
					writer = PdfWriter.getInstance(document, new FileOutputStream(path + invoice.getReferenceNo() + "BOTHAED.pdf"));
				}
			}
			else{
				if (selectedDropDown.trim().equalsIgnoreCase("BOTH")) {
					writer = PdfWriter.getInstance(document, new FileOutputStream(path + invoiceValue + "BOTH.pdf"));

				} else if (selectedDropDown.trim().equalsIgnoreCase("USD")) {
					writer = PdfWriter.getInstance(document, new FileOutputStream(path + invoiceValue + "USD.pdf"));
				} else if (selectedDropDown.trim().equalsIgnoreCase("LOCAL")) {
					writer = PdfWriter.getInstance(document, new FileOutputStream(path + invoiceValue + "LOCAL.pdf"));
				} else if (selectedDropDown.trim().equalsIgnoreCase("bothAED")) {
					writer = PdfWriter.getInstance(document, new FileOutputStream(path + invoiceValue + "BOTHAED.pdf"));
				}

			}
			document.open();
			// String path2 = "/root/MARSA1/MARSA1/MARSALINER/GeneratedFiles/invoice/";
			String path2 = ConfigurationProps.invoiceFilesPath;
			// String path2 = "/home/paragon/";
			if (ExpressLetterhead.isExpress(issuerProfile)) {
				document.add(ExpressLetterhead.image());
			} else if ("DUBAI".equals(invoice.getLocationName())) {
				String logoImage = imagePath;
				//String logoImage ="E:/GLOBAL_FEEDER/MARSALINER/webapp/MARSALINER/img/ParagonLogo.png";
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "gfs_logo_new.jpg");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("MUMBAI".equals(invoice.getLocationName())) {
//				String logoImage = context.getRealPath("/MARSALINER/img/marsalogo.png");
				String logoImage = imagePath;
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
				// Image jpg = Image.getInstance(path2 + "img" + File.separator
				// + "marsalogo.png");
				jpg.setAbsolutePosition(20, 780);
				jpg.scaleAbsolute(180, 40);
				jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
				jpg.scalePercent(100, 60);
				document.add(jpg);

			} else if ("SINGAPORE".equals(invoice.getLocationName())) { 
				
				if (invoice.getInvoiceno().contains("SSI") && (invoice.getReferenceNo() == null||invoice.getReferenceNo().equals("") )) {
//					String logoImage = context.getRealPath("/MARSALINER/img/gfs_logo_sin_replace.jpg");
					String logoImage = imagePath;
					System.out.println("logoImage:::::::::::::" + logoImage);
					Image jpg = Image.getInstance(logoImage);
					// Image jpg = Image.getInstance(path2 + "img" + File.separator
					// + "gfs_logo_sin_replace.jpg");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
																		// 60);
					document.add(jpg);
				}else {
//					String logoImage = context.getRealPath("/MARSALINER/img/gfs_logo_sin_replace.jpg");
					String logoImage = imagePath;
					System.out.println("logoImage:::::::::::::" + logoImage);
					Image jpg = Image.getInstance(logoImage);
					// Image jpg = Image.getInstance(path2 + "img" + File.separator
					// + "gfs_logo_sin_replace.jpg");
					jpg.setAbsolutePosition(20, 780);
					jpg.scaleAbsolute(180, 40);
					jpg.setAlignment(Image.LEFT | Image.UNDERLYING); // jpg.scalePercent(100,
																		// 60);
					document.add(jpg);
				}


			} else if ("AMERICA".equals(invoice.getLocationName())) {
//				String logoImage = context.getRealPath("/MARSALINER/img/America_logo.jpg");
				String logoImage = imagePath;
				System.out.println("logoImage:::::::::::::" + logoImage);
				Image jpg = Image.getInstance(logoImage);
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
			table.setWidthPercentage(95f);

			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			if ("C0001".equals(invoice.getLocationId()) && (invoice.getReferenceNo() == null || invoice.getReferenceNo().isEmpty())) {
				table.addCell(new Paragraph(" VAT Reg. No. : " + issuerProfile.getTaxRegistrationNo()));
			} else {
				table.addCell("\n");
			}
			if ("C0001".equals(invoice.getLocationId())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else {
				table.addCell(new Paragraph("INVOICE \n", font8));
			}
			if (invoice.getInvoiceno() != "" && invoice.getInvoiceno() != null && ((invoice.getInvoiceno().contains("SSI") ||  invoice.getReferenceNo().contains("GSIN")) && !invoice.getReferenceNo().contains("GMIN"))) {
				table.addCell(new Paragraph("GST Reg. No:  \n", font8));
				
			}else if (invoice.getInvoiceno() != "" && invoice.getInvoiceno() != null && invoice.getReferenceNo().contains("GMIN")) {
				table.addCell(new Paragraph("SST Reg. No: B10-2403-32000600 \n", font8));
			}

			table.addCell("");

			float[] widths = { 0.45f, 0.05f, 0.45f };
			PdfPTable nested1 = new PdfPTable(widths);
			nested1.getDefaultCell().setBorder(0);
			PdfPTable nested11 = new PdfPTable(1);
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);
			Font tablenormalboldred = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.red);

			PdfPTable nestedadd = new PdfPTable(1);
			nestedadd.getDefaultCell().setBorder(0);
			if ("Y".equalsIgnoreCase(invoice.getCoBeanFlag())) {
				nestedadd.addCell(new Paragraph(invoice.getCoBean(), tableFont));
			}
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(invoice.getAgent()), tableFont));
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(invoice.getAddress1()).replace("<br>", "\n"), tableFont));
			nestedadd.addCell(new Paragraph(CommonUtil.returnEmptyForNull(invoice.getAddress2()), tableFont));
			/*
			 * if (!"".equals(invoice.getAddress3()) && invoice.getAddress3() !=
			 * null) { nestedadd.addCell(new Paragraph(invoice.getAddress3(),
			 * tableFont)); }
			 */
			nestedadd.addCell(new Paragraph("Tel No :" + CommonUtil.returnEmptyForNull(invoice.getOfficeTelephone()), tableFont));
			if (!CommonUtil.returnEmptyForNull(billofLading.get(0).getShipment()).isEmpty()) {
				nestedadd.addCell(new Paragraph("Shipment Terms :" + billofLading.get(0).getShipment(), tableFont));
			} else {
				nestedadd.addCell(new Paragraph("Shipment Terms :FI/FO", tableFont));
			}

			if (!CommonUtil.returnEmptyForNull(billofLading.get(0).getCreditDays()).isEmpty()) {
				if ("SINGAPORE".equals(invoice.getLocationName())) {
					nestedadd.addCell(new Paragraph("Business Terms : ", tableFont));
				} else {
					nestedadd.addCell(new Paragraph("Business Terms : " + billofLading.get(0).getCreditDays() + " days", tableFont));
				}
			}

			if ("Y".equalsIgnoreCase(invoice.getVatTax()) && (invoice.getReferenceNo() == null || invoice.getReferenceNo().isEmpty())) {

				if (invoice.getTaxNo() != null && !"null".equalsIgnoreCase(invoice.getTaxNo()))
					nestedadd.addCell(new Paragraph("VAT Reg. No.      : " + invoice.getTaxNo(), tableFont));
				else
					nestedadd.addCell(new Paragraph("VAT Reg. No.      : - ", tableFont));
			}
			nestedadd.addCell(new Paragraph("", tableFont));

			nested11.addCell(nestedadd);
			nested1.addCell(nested11);
			nested1.addCell("");

			PdfPTable nested2 = new PdfPTable(1);
			PdfPTable nested22 = new PdfPTable(2);
			nested22.getDefaultCell().setBorder(0);

			// 23-12-2016
			nested22.addCell(new Paragraph("Customer", tableFont));
			nested22.addCell(new Paragraph(": " + invoice.getCustomer(), tableFont));
			if (invoice.getReferenceNo() != "" && invoice.getReferenceNo() != null && (invoice.getReferenceNo().contains("GSIN") || invoice.getReferenceNo().contains("GMIN"))) {
				nested22.addCell(new Paragraph("Inv. No", tableFont));
				nested22.addCell(new Paragraph(": " + invoice.getReferenceNo(), tableFont));
			}
			else{
				nested22.addCell(new Paragraph("Inv. No", tableFont));
				nested22.addCell(new Paragraph(": " + invoice.getInvoiceno(), tableFont));
			}

			nested22.addCell(new Paragraph("Inv. Date", tableFont));
			nested22.addCell(new Paragraph(": " + invoice.getInvoiceDate(), tableFont));

			nested22.addCell(new Paragraph("Vessel", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getVessel()), tableFont));

			nested22.addCell(new Paragraph("Voyage", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getVoyage() + invoice.getSchLeg()), tableFont));

			nested22.addCell(new Paragraph("POL", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getPol()), tableFont));

			nested22.addCell(new Paragraph("POD", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getPod()), tableFont));
			
			if (invoice.getFpod() != null && !invoice.getFpod().isEmpty() && !invoice.getFpod().equals(invoice.getPod())) {
				nested22.addCell(new Paragraph("FPOD", tableFont));
				nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getFpod()), tableFont));
			}

			nested22.addCell(new Paragraph("Sector", tableFont));
			nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getSectorCode()+ " - " + invoice.getSectorName()), tableFont));

			nested22.addCell(new Paragraph("Sailing Date", tableFont));
			nested22.addCell(new Paragraph(": " + invoice.getSailingdate(), tableFont));

			nested22.addCell(new Paragraph("B/L No", tableFont));
			if(invoice.getOtherbl() !=null && !invoice.getOtherbl().isEmpty()) {
				nested22.addCell(new Paragraph(": " + invoice.getBlno() +","+invoice.getOtherbl(), tableFont));
			}else {
				nested22.addCell(new Paragraph(": " + invoice.getBlno(), tableFont));
			}
			

			if (invoice.getWoNo() != null && !invoice.getWoNo().isEmpty()) {
				if (!"CCOS0001".equals(invoice.getCustomerId())) {
				nested22.addCell(new Paragraph("WO No", tableFont));
				} else {
					nested22.addCell(new Paragraph("Ex Voyage", tableFont));
				}
				nested22.addCell(new Paragraph(": " + CommonUtil.returnEmptyForNull(invoice.getWoNo()), tableFont));
			}
			nested2.addCell(nested22);
			nested1.addCell(nested2);
			table.addCell(nested1);
			table.addCell("");

			PdfPTable nested3 = null;
			PdfPCell cell2;
			int ks = 0;

			if (selectedDropDown.trim().equalsIgnoreCase("BOTH") || selectedDropDown.trim().equalsIgnoreCase("bothAED")) {

				if ("Y".equalsIgnoreCase(invoice.getVatTax())) {

					// Match print's showTc: the invoice-currency (TC) column only appears for non-USD/AED currencies.
					// For the "bothAED" view, never show TC (it shows USD + AED only, like printInvoiceVAT.jsp).
					boolean showTc = selectedDropDown.trim().equalsIgnoreCase("BOTH")
							&& !"USD".equalsIgnoreCase(invoice.getCurrency()) && !"AED".equalsIgnoreCase(invoice.getCurrency());

					float[] width2 = showTc
							? new float[] { 0.36f, 0.10f, 0.08f, 0.08f, 0.11f, 0.11f, 0.11f }
							: new float[] { 0.42f, 0.10f, 0.09f, 0.09f, 0.15f, 0.15f };
					nested3 = new PdfPTable(width2);
					nested3.addCell(new Paragraph("Description	of Charges", tableFont));
					nested3.addCell(new Paragraph("VAT ( % )", tableFont));
					nested3.addCell(new Paragraph("VAT Amt-US$", tableFont));
					nested3.addCell(new Paragraph("VAT Amt-" + invoice.getCurrency(), tableFont));

					nested3.addCell(new Paragraph("Amount-US$", tableFont));
					nested3.addCell(new Paragraph("Amount-AED", tableFont));
					if (showTc) {
						nested3.addCell(new Paragraph("Amount-" + invoice.getCurrency(), tableFont));
					}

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
						stamtvat1.append(invoice1.getVatPercent() + "%");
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
						stamtl.append(truncateDecimal(invoice2.getStrTotalLocal(),2));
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

					// Amount-AED column (col 6), per-row AED amount — parity with print
					StringBuffer stamtaed = new StringBuffer();
					Iterator itaed = searchList.iterator();
					while (itaed.hasNext()) {
						Invoice invoiceA = (Invoice) itaed.next();
						String accheadA = invoiceA.getAccountHead();
						int slnoA = invoiceA.getSlNo();
						if (!"".equals(accheadA) && accheadA != null) {
							if (slnoA == 1) {
								stamtaed.append("\n");
							}
							if (slnoA != 1) {
								stamtaed.append("\n\n");
							}
						}
						stamtaed.append(truncateDecimal(invoiceA.getAmountaed(), 2));
						stamtaed.append("\n");
					}
					cell2 = new PdfPCell(new Paragraph(stamtaed.toString(), tablenormal));
					cell2.setFixedHeight(270f);
					cell2.setHorizontalAlignment(ks);
					cell2.setBorderColorBottom(Color.white);
					nested3.addCell(cell2);
					if (showTc) {
						cell2 = new PdfPCell(new Paragraph(stamtl.toString(), tablenormal));
						cell2.setFixedHeight(270f);
						cell2.setHorizontalAlignment(ks);
						cell2.setBorderColorBottom(Color.white);
						nested3.addCell(cell2);
					}

					if (invtaxList.size() > 0) {
						PdfPCell cell32;
						Iterator itt = invtaxList.iterator();
						StringBuffer std2 = new StringBuffer();
						while (itt.hasNext()) {
							InvoiceServiceTAX invoice0 = (InvoiceServiceTAX) itt.next();
							String acchead = invoice0.getInvTaxAC();
							std2.append("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t");
							if ("SERVICE TAX PAYABLE".equals(acchead)) {
								std2.append("" + acchead + " @12%\n");

							}
							if ("EDUCATION CESS".equals(acchead)) {
								std2.append("" + acchead + " (On Service Tax) @2%\n");

							}
							if ("HIGHER EDUCATION CESS".equals(acchead)) {
								std2.append("" + acchead + " (On Service Tax) @1%\n");

							}

						} // while close
						cell32 = new PdfPCell(new Paragraph(std2.toString(), tablenormal));
						cell32.setBorderWidthTop(0);
						cell32.setFixedHeight(30f);
						cell32.setBorderColorTop(Color.WHITE);

						nested3.addCell(cell32);
						StringBuffer stamt3 = new StringBuffer();
						Iterator it3s = invtaxList.iterator();
						while (it3s.hasNext()) {
							InvoiceServiceTAX invoice1 = (InvoiceServiceTAX) it3s.next();

							stamt3.append(invoice1.getStrinvTaxUSD());
							stamt3.append("\n ");

						} // while close

						StringBuffer stamt2 = new StringBuffer();
						Iterator it23 = invtaxList.iterator();
						while (it23.hasNext()) {
							InvoiceServiceTAX invoice2 = (InvoiceServiceTAX) it23.next();

							stamt2.append(invoice2.getStrinvTaxLocal());
							stamt2.append("\n");

						} // while close
						int ks2 = Element.ALIGN_RIGHT;
						cell32 = new PdfPCell(new Paragraph(stamt3.toString(), tablenormal));
						// cell32.setFixedHeight(25f);
						cell32.setHorizontalAlignment(ks2);
						cell32.setBorderColorTop(Color.white);
						cell32.setBorderWidthTop(0);
						nested3.addCell(cell32);
						cell32 = new PdfPCell(new Paragraph(stamt2.toString(), tablenormal));
						// cell32.setFixedHeight(25f);
						cell32.setHorizontalAlignment(ks2);
						cell32.setBorderColorTop(Color.white);
						cell32.setBorderWidthTop(0);
						nested3.addCell(cell32);

					}

					/*if (objGeneralInvoiceBean.getInvoiceNo().contains("SIGI")) {
						nested3.addCell(new Paragraph("Zero Rated GST @ 0%        : " + " " + "           ", tableFont));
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

					}*/
					
					if (invoice.isSsinvoice() == true) {
						nested3.addCell(new Paragraph("Zero Rated GST @ 0%        : " + " " + "           ", tableFont));
						nested3.addCell(new Paragraph(" ", tableFont));
						cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						if (showTc) {
							cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
							cell2.setHorizontalAlignment(ks);
							nested3.addCell(cell2);
						}

							/*nested3.addCell(new Paragraph("Total After GST       : " + "           ", tableFont));

							cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalBCamount()), tableFont));
							cell2.setHorizontalAlignment(ks);
							nested3.addCell(cell2);
							cell2 = new PdfPCell(new Paragraph(String.valueOf(objGeneralInvoiceBean.getTotalTCamount()), tableFont));
							cell2.setHorizontalAlignment(ks);

							nested3.addCell(cell2);*/

					}
					nested3.addCell(new Paragraph("Exchange Rate         : " + invoice.getExchangeRate() + "                         Amount Before VAT", tableFont));
					nested3.addCell(new Paragraph(" ", tableFont));
					cell2 = new PdfPCell(new Paragraph("", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph("", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(String.format("%.2f", Double.parseDouble(invoice.getStrTotalUSD()) - Double.parseDouble(invoice.getStrVatTotalUSD())), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(String.format("%.2f", Double.parseDouble(invoice.getStrTotalAED()) - Double.parseDouble(invoice.getStrVatTotalAED())), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					if (showTc) {
						cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalLocalAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
					}

					nested3.addCell(new Paragraph("VAT Amount", tableFont));
					nested3.addCell(new Paragraph(" ", tableFont));
					cell2 = new PdfPCell(new Paragraph("", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph("", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(invoice.getStrVatTotalUSD(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(invoice.getStrVatTotalAED(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					if (showTc) {
						cell2 = new PdfPCell(new Paragraph(String.format("%.2f", invoice.getStrTotalLocal()), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
					}

					nested3.addCell(new Paragraph("Net Amount (Total Amount Payable)", tableFont));
					nested3.addCell(new Paragraph(" ", tableFont));
					cell2 = new PdfPCell(new Paragraph("", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph("", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSDwithVat(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalAEDwithVat(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					if (showTc) {
						cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalLocalAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
					}

					/* Tax End */

				} else {
					float[] width2 = { 0.7f, 0.15f, 0.15f };
					nested3 = new PdfPTable(width2);
					nested3.addCell(new Paragraph("  Description	of Charges", tableFont));
					nested3.addCell(new Paragraph(" Amount-US$", tableFont));
					nested3.addCell(new Paragraph(" Amount-" + invoice.getCurrency(), tableFont));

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
						boolean isExponential1 = isExponential(Double.toString(invoice2.getAmountaed()));
						if (isExponential1) {
					        BigDecimal actualValue = new BigDecimal(Double.toString(invoice2.getAmountaed()));
							stamtl.append(actualValue.toPlainString());
						} else { 
							stamtl.append(invoice2.getAmountaed());
						}
						stamtl.append("\n");

					} // while close
					ks = Element.ALIGN_RIGHT;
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

					if (invtaxList.size() > 0) {
						PdfPCell cell32;
						Iterator itt = invtaxList.iterator();
						StringBuffer std2 = new StringBuffer();
						while (itt.hasNext()) {
							InvoiceServiceTAX invoice0 = (InvoiceServiceTAX) itt.next();
							String acchead = invoice0.getInvTaxAC();
							std2.append("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t");
							if ("SERVICE TAX PAYABLE".equals(acchead)) {
								std2.append("" + acchead + " @12%\n");

							}
							if ("EDUCATION CESS".equals(acchead)) {
								std2.append("" + acchead + " (On Service Tax) @2%\n");

							}
							if ("HIGHER EDUCATION CESS".equals(acchead)) {
								std2.append("" + acchead + " (On Service Tax) @1%\n");

							}

						} // while close
						cell32 = new PdfPCell(new Paragraph(std2.toString(), tablenormal));
						cell32.setBorderWidthTop(0);
						cell32.setFixedHeight(30f);
						cell32.setBorderColorTop(Color.WHITE);

						nested3.addCell(cell32);
						StringBuffer stamt3 = new StringBuffer();
						Iterator it3s = invtaxList.iterator();
						while (it3s.hasNext()) {
							InvoiceServiceTAX invoice1 = (InvoiceServiceTAX) it3s.next();

							stamt3.append(invoice1.getStrinvTaxUSD());
							stamt3.append("\n ");

						} // while close

						StringBuffer stamt2 = new StringBuffer();
						Iterator it23 = invtaxList.iterator();
						while (it23.hasNext()) {
							InvoiceServiceTAX invoice2 = (InvoiceServiceTAX) it23.next();

							stamt2.append(invoice2.getStrinvTaxLocal());
							stamt2.append("\n");

						} // while close
						int ks2 = Element.ALIGN_RIGHT;
						cell32 = new PdfPCell(new Paragraph(stamt3.toString(), tablenormal));
						cell32.setFixedHeight(30f);
						cell32.setHorizontalAlignment(ks2);
						cell32.setBorderColorTop(Color.white);
						cell32.setBorderWidthTop(0);
						nested3.addCell(cell32);
						cell32 = new PdfPCell(new Paragraph(stamt2.toString(), tablenormal));
						cell32.setFixedHeight(30f);
						cell32.setHorizontalAlignment(ks2);
						cell32.setBorderColorTop(Color.white);
						cell32.setBorderWidthTop(0);
						nested3.addCell(cell32);

					}
					
					if(invoice.getReferenceNo().contains("GMIN")) {

						nested3.addCell(new Paragraph("Zero Rated SST @ 0%        : " + " " + "           ", tableFont));
						cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

					}else if (invoice.isSsinvoice() == true) {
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
					nested3.addCell(new Paragraph("Exchange Rate         : " + invoice.getExchangeRate() + "                         Total", tableFont));

					cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalAED(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					if (invoice.getSector().equals("Y")) {

						nested3.addCell(new Paragraph("*GST Payable@ 6%                             						   ", tableFont));

						cell2 = new PdfPCell(new Paragraph(((Double.parseDouble(invoice.getStrTotalUSD()) * 6) / 100) + "", tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph(((Double.parseDouble(invoice.getStrTotalAED()) * 6) / 100) + "", tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

						nested3.addCell(new Paragraph("Total Amount Payable                               						    ", tableFont));

						cell2 = new PdfPCell(new Paragraph((Double.parseDouble(invoice.getStrTotalUSD()) + ((Double.parseDouble(invoice.getStrTotalUSD()) * 6) / 100)) + "",
								tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph((Double.parseDouble(invoice.getStrTotalAED()) + ((Double.parseDouble(invoice.getStrTotalAED()) * 6) / 100)) + "",
								tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

					}

					/* Tax */

					if (invoice.getsTax() != null && invoice.getsTax().equals("Y")) {

						nested3.addCell(new Paragraph("*Service Tax Payable@ 4.20%                             						   ", tableFont));

						cell2 = new PdfPCell(new Paragraph(invoice.getsTaxAmountUsd(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph(invoice.getsTaxAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

						nested3.addCell(new Paragraph("*SBC Tax Payable@ 0.15%                             						   ", tableFont));

						cell2 = new PdfPCell(new Paragraph(invoice.getSbcTaxAmountUsd(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph(invoice.getSbcTaxAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

						nested3.addCell(new Paragraph("*KKC Tax Payable@ 0.15%                             						   ", tableFont));

						cell2 = new PdfPCell(new Paragraph(invoice.getKkcTaxAmountUsd(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph(invoice.getKkcTaxAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

						nested3.addCell(new Paragraph("Total Amount Payable                               						    ", tableFont));

						cell2 = new PdfPCell(new Paragraph(invoice.getPayTotalAmountUsd(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);
						cell2 = new PdfPCell(new Paragraph(invoice.getPayTotalAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

					}

					/* Tax End */

				}
			} else if (selectedDropDown.trim().equalsIgnoreCase("USD")) {

				if ("Y".equalsIgnoreCase(invoice.getVatTax())) {
					// USD view WITH VAT — 4 cols (Desc, VAT%, VAT Amt-US$, Amount-US$), matches printInvoiceUsd.jsp
					float[] width2v = { 0.55f, 0.15f, 0.15f, 0.15f };
					nested3 = new PdfPTable(width2v);
					nested3.addCell(new Paragraph("  Description	of Charges", tableFont));
					nested3.addCell(new Paragraph("VAT ( % )", tableFont));
					nested3.addCell(new Paragraph("VAT Amt-US$", tableFont));
					nested3.addCell(new Paragraph(" Amount-US$", tableFont));

					StringBuffer stdv = new StringBuffer();
					Iterator itv = searchList.iterator();
					while (itv.hasNext()) {
						Invoice invoice0 = (Invoice) itv.next();
						String accheadv = invoice0.getAccountHead();
						int slnov = invoice0.getSlNo();
						String polv = invoice0.getPol();
						if (!"".equals(accheadv) && accheadv != null) {
							if (slnov != 1) {
								stdv.append("\n\n");
							}
							stdv.append(invoice0.getAccountHead() + " ");
						}
						if (!"".equals(polv) && polv != null) {
							stdv.append(invoice0.getPol() + " - " + invoice0.getPod());
						}
						stdv.append("\n " + invoice0.getVoyageIdwithhdr());
					}
					nested3.addCell(new PdfPCell(new Paragraph(stdv.toString(), tablenormal)));

					StringBuffer svatcode = new StringBuffer();
					Iterator itvc = searchList.iterator();
					while (itvc.hasNext()) {
						Invoice invoice1 = (Invoice) itvc.next();
						String accheadc = invoice1.getAccountHead();
						int slnoc = invoice1.getSlNo();
						if (!"".equals(accheadc) && accheadc != null) {
							if (slnoc == 1) {
								svatcode.append("\n");
							}
							if (slnoc != 1) {
								svatcode.append("\n\n");
							}
						}
						svatcode.append(invoice1.getVatPercent() + "%");
						svatcode.append("\n");
					}
					nested3.addCell(new PdfPCell(new Paragraph(svatcode.toString(), tablenormal)));

					int ksv = Element.ALIGN_RIGHT;
					StringBuffer svatusd = new StringBuffer();
					Iterator itvu = searchList.iterator();
					while (itvu.hasNext()) {
						Invoice invoice1 = (Invoice) itvu.next();
						String accheadu = invoice1.getAccountHead();
						int slnou = invoice1.getSlNo();
						if (!"".equals(accheadu) && accheadu != null) {
							if (slnou == 1) {
								svatusd.append("\n");
							}
							if (slnou != 1) {
								svatusd.append("\n\n");
							}
						}
						svatusd.append(invoice1.getVatUsd());
						svatusd.append("\n ");
					}
					PdfPCell cellv = new PdfPCell(new Paragraph(svatusd.toString(), tablenormal));
					cellv.setHorizontalAlignment(ksv);
					nested3.addCell(cellv);

					StringBuffer samtv = new StringBuffer();
					Iterator itav = searchList.iterator();
					while (itav.hasNext()) {
						Invoice invoice1 = (Invoice) itav.next();
						String accheada = invoice1.getAccountHead();
						int slnoa = invoice1.getSlNo();
						if (!"".equals(accheada) && accheada != null) {
							if (slnoa == 1) {
								samtv.append("\n");
							}
							if (slnoa != 1) {
								samtv.append("\n\n");
							}
						}
						samtv.append(invoice1.getAmountusd());
						samtv.append("\n ");
					}
					cellv = new PdfPCell(new Paragraph(samtv.toString(), tablenormal));
					cellv.setHorizontalAlignment(ksv);
					nested3.addCell(cellv);

					nested3.addCell(new Paragraph("Exchange Rate         : " + invoice.getExchangeRate() + "                         Amount Before VAT", tableFont));
					PdfPCell blankv = new PdfPCell(new Paragraph(" ", tableFont));
					blankv.setColspan(2);
					nested3.addCell(blankv);
					cellv = new PdfPCell(new Paragraph(String.format("%.2f", Double.parseDouble(invoice.getStrTotalUSD()) - Double.parseDouble(invoice.getStrVatTotalUSD())), tableFont));
					cellv.setHorizontalAlignment(ksv);
					nested3.addCell(cellv);

					nested3.addCell(new Paragraph("VAT Amount", tableFont));
					blankv = new PdfPCell(new Paragraph(" ", tableFont));
					blankv.setColspan(2);
					nested3.addCell(blankv);
					cellv = new PdfPCell(new Paragraph(invoice.getStrVatTotalUSD(), tableFont));
					cellv.setHorizontalAlignment(ksv);
					nested3.addCell(cellv);

					nested3.addCell(new Paragraph("Net Amount (Total Amount Payable)", tableFont));
					blankv = new PdfPCell(new Paragraph(" ", tableFont));
					blankv.setColspan(2);
					nested3.addCell(blankv);
					cellv = new PdfPCell(new Paragraph(invoice.getStrTotalUSDwithVat(), tableFont));
					cellv.setHorizontalAlignment(ksv);
					nested3.addCell(cellv);

				} else {

				float[] width2 = { 0.7f, 0.15f };
				nested3 = new PdfPTable(width2);
				nested3.addCell(new Paragraph("  Description	of Charges", tableFont));
				nested3.addCell(new Paragraph(" Amount-US$", tableFont));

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

				}
				ks = Element.ALIGN_RIGHT;
				cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
				// cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				cell2.setBorderColorBottom(Color.white);
				nested3.addCell(cell2);

				if (invtaxList.size() > 0) {
					PdfPCell cell32;
					Iterator itt = invtaxList.iterator();
					StringBuffer std2 = new StringBuffer();
					while (itt.hasNext()) {
						InvoiceServiceTAX invoice0 = (InvoiceServiceTAX) itt.next();
						String acchead = invoice0.getInvTaxAC();
						std2.append("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t");
						if ("SERVICE TAX PAYABLE".equals(acchead)) {
							std2.append("" + acchead + " @12%\n");

						}
						if ("EDUCATION CESS".equals(acchead)) {
							std2.append("" + acchead + " (On Service Tax) @2%\n");

						}
						if ("HIGHER EDUCATION CESS".equals(acchead)) {
							std2.append("" + acchead + " (On Service Tax) @1%\n");

						}

					} // while close
					cell32 = new PdfPCell(new Paragraph(std2.toString(), tablenormal));
					cell32.setBorderWidthTop(0);
					cell32.setFixedHeight(30f);
					cell32.setBorderColorTop(Color.WHITE);

					nested3.addCell(cell32);
					StringBuffer stamt3 = new StringBuffer();
					Iterator it3s = invtaxList.iterator();

					while (it3s.hasNext()) {
						InvoiceServiceTAX invoice1 = (InvoiceServiceTAX) it3s.next();

						stamt3.append(invoice1.getStrinvTaxUSD());
						stamt3.append("\n ");

					}
					int ks2 = Element.ALIGN_RIGHT;
					cell32 = new PdfPCell(new Paragraph(stamt3.toString(), tablenormal));
					cell32.setFixedHeight(30f);
					cell32.setHorizontalAlignment(ks2);
					cell32.setBorderColorTop(Color.white);
					cell32.setBorderWidthTop(0);
					nested3.addCell(cell32);

				}
				if(invoice.getReferenceNo().contains("GMIN")) {

					nested3.addCell(new Paragraph("Zero Rated SST @ 0%        : " + " " + "           ", tableFont));
					cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					

				}else if (invoice.isSsinvoice() == true) {
					nested3.addCell(new Paragraph("Zero Rated GST @ 0%        : " + " " + "           ", tableFont));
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
				nested3.addCell(new Paragraph("Exchange Rate         : " + invoice.getExchangeRate() + "                         Total", tableFont));
				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				if (invoice.getSector().equals("Y")) {

					nested3.addCell(new Paragraph("*GST Payable@ 6%                             						   ", tableFont));

					cell2 = new PdfPCell(new Paragraph(((Double.parseDouble(invoice.getStrTotalUSD()) * 6) / 100) + "", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("Total Amount Payable                               						    ", tableFont));

					cell2 = new PdfPCell(new Paragraph((Double.parseDouble(invoice.getStrTotalUSD()) + ((Double.parseDouble(invoice.getStrTotalUSD()) * 6) / 100)) + "", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

				}

				/* Tax Usd */

				if (invoice.getsTax() != null && invoice.getsTax().equals("Y")) {

					nested3.addCell(new Paragraph("*Service Tax Payable@ 4.20%                             						   ", tableFont));

					cell2 = new PdfPCell(new Paragraph(invoice.getsTaxAmountUsd(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("*SBC Payable@ 0.15%                             						   ", tableFont));

					cell2 = new PdfPCell(new Paragraph(invoice.getSbcTaxAmountUsd(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("*KKC Payable@ 0.15%                             						   ", tableFont));

					cell2 = new PdfPCell(new Paragraph(invoice.getKkcTaxAmountUsd(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("Total Amount Payable                               						    ", tableFont));

					cell2 = new PdfPCell(new Paragraph(invoice.getPayTotalAmountUsd(), tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

				}

				}
			} else if (selectedDropDown.trim().equalsIgnoreCase("LOCAL")) {

				if ("Y".equalsIgnoreCase(invoice.getVatTax())) {
					// LOCAL view WITH VAT — 5 cols (Desc, VAT%, VAT Amt-cur, Amount-cur, Amount-AED), matches printInvoiceLocal.jsp
					float[] width2L = { 0.40f, 0.10f, 0.15f, 0.15f, 0.20f };
					nested3 = new PdfPTable(width2L);
					nested3.addCell(new Paragraph("  Description	of Charges", tableFont));
					nested3.addCell(new Paragraph("VAT ( % )", tableFont));
					nested3.addCell(new Paragraph("VAT Amt-" + invoice.getCurrency(), tableFont));
					nested3.addCell(new Paragraph("Amount-" + invoice.getCurrency(), tableFont));
					nested3.addCell(new Paragraph(" Amount-AED", tableFont));

					StringBuffer stdL = new StringBuffer();
					Iterator itL = searchList.iterator();
					while (itL.hasNext()) {
						Invoice invoiceL0 = (Invoice) itL.next();
						String accheadL = invoiceL0.getAccountHead();
						int slnoL = invoiceL0.getSlNo();
						String polL = invoiceL0.getPol();
						if (!"".equals(accheadL) && accheadL != null) {
							if (slnoL != 1) {
								stdL.append("\n\n");
							}
							stdL.append(invoiceL0.getAccountHead() + " ");
						}
						if (!"".equals(polL) && polL != null) {
							stdL.append(invoiceL0.getPol() + " - " + invoiceL0.getPod());
						}
						stdL.append("\n " + invoiceL0.getVoyageIdwithhdr());
					}
					nested3.addCell(new PdfPCell(new Paragraph(stdL.toString(), tablenormal)));

					StringBuffer svatcodeL = new StringBuffer();
					Iterator itcL = searchList.iterator();
					while (itcL.hasNext()) {
						Invoice invoiceL1 = (Invoice) itcL.next();
						String accheadcL = invoiceL1.getAccountHead();
						int slnocL = invoiceL1.getSlNo();
						if (!"".equals(accheadcL) && accheadcL != null) {
							if (slnocL == 1) {
								svatcodeL.append("\n");
							}
							if (slnocL != 1) {
								svatcodeL.append("\n\n");
							}
						}
						svatcodeL.append(invoiceL1.getVatPercent() + "%");
						svatcodeL.append("\n");
					}
					nested3.addCell(new PdfPCell(new Paragraph(svatcodeL.toString(), tablenormal)));

					int ksL = Element.ALIGN_RIGHT;
					StringBuffer svataedL = new StringBuffer();
					Iterator itvL = searchList.iterator();
					while (itvL.hasNext()) {
						Invoice invoiceL1 = (Invoice) itvL.next();
						String accheadvL = invoiceL1.getAccountHead();
						int slnovL = invoiceL1.getSlNo();
						if (!"".equals(accheadvL) && accheadvL != null) {
							if (slnovL == 1) {
								svataedL.append("\n");
							}
							if (slnovL != 1) {
								svataedL.append("\n\n");
							}
						}
						svataedL.append(invoiceL1.getVatAed());
						svataedL.append("\n ");
					}
					PdfPCell cellL = new PdfPCell(new Paragraph(svataedL.toString(), tablenormal));
					cellL.setHorizontalAlignment(ksL);
					nested3.addCell(cellL);

					StringBuffer samtlocL = new StringBuffer();
					Iterator itmL = searchList.iterator();
					while (itmL.hasNext()) {
						Invoice invoiceL1 = (Invoice) itmL.next();
						String accheadmL = invoiceL1.getAccountHead();
						int slnomL = invoiceL1.getSlNo();
						if (!"".equals(accheadmL) && accheadmL != null) {
							if (slnomL == 1) {
								samtlocL.append("\n");
							}
							if (slnomL != 1) {
								samtlocL.append("\n\n");
							}
						}
						samtlocL.append(truncateDecimal(invoiceL1.getStrTotalLocal(), 2));
						samtlocL.append("\n");
					}
					cellL = new PdfPCell(new Paragraph(samtlocL.toString(), tablenormal));
					cellL.setHorizontalAlignment(ksL);
					nested3.addCell(cellL);

					StringBuffer samtaedL = new StringBuffer();
					Iterator itaL = searchList.iterator();
					while (itaL.hasNext()) {
						Invoice invoiceL1 = (Invoice) itaL.next();
						String accheadaL = invoiceL1.getAccountHead();
						int slnoaL = invoiceL1.getSlNo();
						if (!"".equals(accheadaL) && accheadaL != null) {
							if (slnoaL == 1) {
								samtaedL.append("\n");
							}
							if (slnoaL != 1) {
								samtaedL.append("\n\n");
							}
						}
						samtaedL.append(truncateDecimal(invoiceL1.getAmountaed(), 2));
						samtaedL.append("\n");
					}
					cellL = new PdfPCell(new Paragraph(samtaedL.toString(), tablenormal));
					cellL.setHorizontalAlignment(ksL);
					nested3.addCell(cellL);

					nested3.addCell(new Paragraph("Exchange Rate         : " + invoice.getExchangeRate() + "                         Amount Before VAT", tableFont));
					PdfPCell blankL = new PdfPCell(new Paragraph(" ", tableFont));
					blankL.setColspan(2);
					nested3.addCell(blankL);
					cellL = new PdfPCell(new Paragraph(String.format("%.2f", (Double.parseDouble(invoice.getStrTotalUSD()) - Double.parseDouble(invoice.getStrVatTotalUSD())) * invoice.getExchangeRate()), tableFont));
					cellL.setHorizontalAlignment(ksL);
					nested3.addCell(cellL);
					cellL = new PdfPCell(new Paragraph(String.format("%.2f", Double.parseDouble(invoice.getStrTotalAED()) - Double.parseDouble(invoice.getStrVatTotalAED())), tableFont));
					cellL.setHorizontalAlignment(ksL);
					nested3.addCell(cellL);

					nested3.addCell(new Paragraph("VAT Amount", tableFont));
					blankL = new PdfPCell(new Paragraph(" ", tableFont));
					blankL.setColspan(2);
					nested3.addCell(blankL);
					cellL = new PdfPCell(new Paragraph(String.format("%.2f", Double.parseDouble(invoice.getStrVatTotalUSD()) * invoice.getExchangeRate()), tableFont));
					cellL.setHorizontalAlignment(ksL);
					nested3.addCell(cellL);
					cellL = new PdfPCell(new Paragraph(invoice.getStrVatTotalAED(), tableFont));
					cellL.setHorizontalAlignment(ksL);
					nested3.addCell(cellL);

					nested3.addCell(new Paragraph("Net Amount (Total Amount Payable)", tableFont));
					blankL = new PdfPCell(new Paragraph(" ", tableFont));
					blankL.setColspan(2);
					nested3.addCell(blankL);
					cellL = new PdfPCell(new Paragraph(invoice.getStrTotalLocalAmount(), tableFont));
					cellL.setHorizontalAlignment(ksL);
					nested3.addCell(cellL);
					cellL = new PdfPCell(new Paragraph(invoice.getStrTotalAED(), tableFont));
					cellL.setHorizontalAlignment(ksL);
					nested3.addCell(cellL);

				} else {

				float[] width2 = { 0.7f, 0.15f };
				nested3 = new PdfPTable(width2);
				nested3.addCell(new Paragraph("  Description	of Charges", tableFont));
				nested3.addCell(new Paragraph(" Amount-" + invoice.getCurrency(), tableFont));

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
					stamt.append(truncateDecimal(invoice1.getAmountaed(),2));
					stamt.append("\n ");

				}
				ks = Element.ALIGN_RIGHT;
				cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
				// cell2.setFixedHeight(270f);
				cell2.setHorizontalAlignment(ks);
				cell2.setBorderColorBottom(Color.white);
				nested3.addCell(cell2);

				if (invtaxList.size() > 0) {
					PdfPCell cell32;
					Iterator itt = invtaxList.iterator();
					StringBuffer std2 = new StringBuffer();
					while (itt.hasNext()) {
						InvoiceServiceTAX invoice0 = (InvoiceServiceTAX) itt.next();
						String acchead = invoice0.getInvTaxAC();
						std2.append("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t");
						if ("SERVICE TAX PAYABLE".equals(acchead)) {
							std2.append("" + acchead + " @12%\n");

						}
						if ("EDUCATION CESS".equals(acchead)) {
							std2.append("" + acchead + " (On Service Tax) @2%\n");

						}
						if ("HIGHER EDUCATION CESS".equals(acchead)) {
							std2.append("" + acchead + " (On Service Tax) @1%\n");

						}

					} // while close
					cell32 = new PdfPCell(new Paragraph(std2.toString(), tablenormal));
					cell32.setBorderWidthTop(0);
					cell32.setFixedHeight(30f);
					cell32.setBorderColorTop(Color.WHITE);

					nested3.addCell(cell32);
					StringBuffer stamt3 = new StringBuffer();
					Iterator it3s = invtaxList.iterator();

					while (it3s.hasNext()) {
						InvoiceServiceTAX invoice1 = (InvoiceServiceTAX) it3s.next();

						stamt3.append(invoice1.getStrinvTaxUSD());
						stamt3.append("\n ");

					} // while close

					// StringBuffer stamt2 = new StringBuffer();
					// Iterator it23 = invtaxList.iterator();
					// while (it23.hasNext()) {
					// InvoiceServiceTAX invoice2 = (InvoiceServiceTAX)
					// it23.next();
					//
					//
					// stamt2.append(invoice2.getStrinvTaxLocal());
					// stamt2.append("\n");
					//
					// } //while close
					int ks2 = Element.ALIGN_RIGHT;
					cell32 = new PdfPCell(new Paragraph(stamt3.toString(), tablenormal));
					cell32.setFixedHeight(30f);
					cell32.setHorizontalAlignment(ks2);
					cell32.setBorderColorTop(Color.white);
					cell32.setBorderWidthTop(0);
					nested3.addCell(cell32);
					// cell32 = new PdfPCell(new Paragraph(stamt2.toString(),
					// tablenormal));
					// cell32.setFixedHeight(30f);
					// cell32.setHorizontalAlignment(ks2);
					// cell32.setBorderColorTop(Color.white);cell32.setBorderWidthTop(0);
					// nested3.addCell(cell32);

				}
				if(invoice.getReferenceNo().contains("GMIN")) {

					nested3.addCell(new Paragraph("Zero Rated SST @ 0%        : " + " " + "           ", tableFont));
					cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);
					

				}else if (invoice.isSsinvoice() == true) {
					nested3.addCell(new Paragraph("Zero Rated GST @ 0%        : " + " " + "           ", tableFont));
					cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

				}
				nested3.addCell(new Paragraph("Exchange Rate         : " + invoice.getExchangeRate() + "                         Total", tableFont));
				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalAED(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				if (invoice.getSector().equals("Y")) {

					nested3.addCell(new Paragraph("*GST Payable@ 6%                             						   ", tableFont));

					cell2 = new PdfPCell(new Paragraph(((Double.parseDouble(invoice.getStrTotalAED()) * 6) / 100) + "", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

					nested3.addCell(new Paragraph("Total Amount Payable                               						    ", tableFont));

					cell2 = new PdfPCell(new Paragraph((Double.parseDouble(invoice.getStrTotalAED()) + ((Double.parseDouble(invoice.getStrTotalAED()) * 6) / 100)) + "", tableFont));
					cell2.setHorizontalAlignment(ks);
					nested3.addCell(cell2);

				}

				if (invoice.getsTax() != null) {
					if (invoice.getsTax().equals("Y")) {

						nested3.addCell(new Paragraph("*Service Tax Payable@ 4.20%                             						   ", tableFont));

						cell2 = new PdfPCell(new Paragraph(invoice.getsTaxAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

						nested3.addCell(new Paragraph("*SBC Payable@ 0.15%                             						   ", tableFont));

						cell2 = new PdfPCell(new Paragraph(invoice.getSbcTaxAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

						nested3.addCell(new Paragraph("*KKC Payable@ 0.15%                             						   ", tableFont));

						cell2 = new PdfPCell(new Paragraph(invoice.getKkcTaxAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

						nested3.addCell(new Paragraph("Total Amount Payable                               						    ", tableFont));

						cell2 = new PdfPCell(new Paragraph(invoice.getPayTotalAmount(), tableFont));
						cell2.setHorizontalAlignment(ks);
						nested3.addCell(cell2);

					}
				}

				}
			}

			if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && !"C0004".equals(compLoc)) {

				nested3.addCell(new Paragraph("Zero Rated GST@zero       : " + " " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

			} else if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && "C0004".equals(compLoc)) {
				nested3.addCell(new Paragraph("Zero Rated GST@ 6%        : " + " " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

			} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getInvoiceId())) {
				nested3.addCell(new Paragraph("Zero Rated GST@ 6%        : " + " " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph("0.00", tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

				nested3.addCell(new Paragraph("Total After GST       : " + "                     						 ", tableFont));

				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

			}
			table.addCell(nested3);
			table.addCell(new Paragraph("E&O.E. ", tableFont));

			table.addCell(new Paragraph(invoice.getUsdwords() + " \n",
			tablenormal));
			table.addCell(new Paragraph(invoice.getAedwords() + " \n",
			tablenormal));
			if (!invoice.getUsdwords().equals(invoice.getInrwords())) {
			table.addCell(new Paragraph(invoice.getInrwords() + " \n",
					tablenormal));
			}
			// table.addCell("\n");
			String note11 = "Note:- ";
			String note12 = " 1. ";
			String note13 = "In case of any discrepancies, please notify within 10 days from date of receipt";
			String note = "";
			if (!invoice.getCheckGSTDate().equalsIgnoreCase("Y")) {
				note = note11 + note12 + note13;
			} else {
				note = note11 + note13;
			}
			table.addCell(new Paragraph(note, tableFont));
			if (invoice.getSlInvLocation().equalsIgnoreCase("C0001")) {
				table.addCell(getCell(new Paragraph(issuerProfile.getIssuerDeclaration(), tableFont), PdfPCell.ALIGN_RIGHT));
				table.addCell(getCell(new Paragraph(invoice.getInvCreatedUser(), tableFont), PdfPCell.ALIGN_RIGHT));
				// table.addCell("\n");
			} else if (invoice.getSlInvLocation().equalsIgnoreCase("C0028")) {
				table.addCell(getCell(new Paragraph("For MARSALINER SHIPPING PTE LTD ", tableFont), PdfPCell.ALIGN_RIGHT));
				table.addCell(getCell(new Paragraph(invoice.getInvCreatedUser(), tableFont), PdfPCell.ALIGN_RIGHT));
				// table.addCell("\n");
			}
			else if(invoice.getReferenceNo() !=null && invoice.getReferenceNo().contains("GMIN")){
				table.addCell(getCell(new Paragraph("For MARSALINER SHIPPING (M) SDN BHD ", tableFont), PdfPCell.ALIGN_RIGHT));
				table.addCell(getCell(new Paragraph(invoice.getInvCreatedUser(), tableFont), PdfPCell.ALIGN_RIGHT));
				// table.addCell("\n");
			}

			if (!invoice.getCheckGSTDate().equalsIgnoreCase("Y")) {
				if (CommonUtil.returnEmptyForNull(invoice.getPodChk()).matches(
						"INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA")
						&& (invoice.getsTaxAmountUsd() == null || invoice.getsTaxAmountUsd() == "" || invoice.getsTaxAmount() == null || invoice.getsTaxAmount() == "")) {
					// table.addCell("\n");
					table.addCell(new Paragraph(
							"Note:- 2. \"With reference to Service tax notification  1/2/3-2017-Service tax,  dated 12  January  2017. Non Payment of Service tax liability @4.5% applicable on Import  freights including interest, penalty, if any will be solely borne by the customer  or by their authorized Agents in India under their registered Indian service tax\".",
							tableFont));
					table.addCell("\n");
					table.addCell("\n");
				}
			}

			
			if ("C0003".equalsIgnoreCase(payer_For_India_Bank_Details) || "C0028".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);
				table.addCell(new Paragraph("Bank Details :", fontk));
			}else {
				Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);
				table.addCell(new Paragraph("Bank Details :", fontk));
			}
			
			
				
			PdfPCell cell11;
			PdfPCell cell12;
			PdfPCell cell13;
			PdfPCell cell14;
			PdfPCell cell15;
			PdfPCell cell18;
			PdfPCell cell19;
			PdfPCell cell10;

			// Standard Bank Details for ALL locations
			float[] widthdubai = { 0.30f, 0.70f };
			PdfPTable nested4 = new PdfPTable(widthdubai);
			
			boolean isAgentBankPdf = issuerProfile.isAgentProfile();
			if ("EXPRESS".equalsIgnoreCase(issuerProfile.getProfileCode())) {
				for (InvoiceIssuerBankDetail bankDetail : issuerProfile.getBankDetails()) {
					if ("SECTION".equalsIgnoreCase(bankDetail.getDetailType())) {
						nested4.addCell(new Paragraph(bankDetail.getDetailLabel(), tableFont));
						nested4.addCell(new Paragraph("", tablenormal));
					} else {
						nested4.addCell(new Paragraph(bankDetail.getDetailLabel(), tablenormal));
						nested4.addCell(new Paragraph(bankDetail.getDetailValue(), tablenormal));
					}
				}
			} else if (isAgentBankPdf) {
			nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
			nested4.addCell(new Paragraph("Eminent Shipping Services LLP", tableFont));
			nested4.addCell(new Paragraph("Bank Name", tableFont));
			nested4.addCell(new Paragraph("INDIAN OVERSEAS BANK", tableFont));
			nested4.addCell(new Paragraph("IFSC Code", tableFont));
			nested4.addCell(new Paragraph("IOBA0000102", tableFont));
			nested4.addCell(new Paragraph("INR Account Number", tableFont));
			nested4.addCell(new Paragraph("010202000030188", tableFont));
			} else {
			nested4.addCell(new Paragraph("Beneficiary Name", tableFont));
			nested4.addCell(new Paragraph("Marsa Liner Shipping LLC", tableFont));

			// Bank Name
			cell11 = new PdfPCell(new Paragraph("Bank Name", tablenormal));
			cell11.setMinimumHeight(10f);
			nested4.addCell(cell11);
			cell11.setHorizontalAlignment(ks);

			cell11 = new PdfPCell(new Paragraph("EMIRATES NBD", tablenormal));
			cell11.setMinimumHeight(10f);
			nested4.addCell(cell11);
			cell11.setHorizontalAlignment(ks);

			// Swift Code
			cell12 = new PdfPCell(new Paragraph("Swift Code", tablenormal));
			cell12.setMinimumHeight(10f);
			nested4.addCell(cell12);
			cell12.setHorizontalAlignment(ks);

			cell12 = new PdfPCell(new Paragraph("EBILAEAD", tablenormal));
			cell12.setMinimumHeight(10f);
			nested4.addCell(cell12);
			cell12.setHorizontalAlignment(ks);

			// For AED Remittance
			cell18 = new PdfPCell(new Paragraph("For AED Remittance:", tableFont));
			cell18.setMinimumHeight(10f);
			nested4.addCell(cell18);
			cell18.setHorizontalAlignment(ks);

			cell18 = new PdfPCell(new Paragraph("  ", tablenormal));
			cell18.setMinimumHeight(10f);
			nested4.addCell(cell18);
			cell18.setHorizontalAlignment(ks);

			// AED Account Number
			cell19 = new PdfPCell(new Paragraph("AED Account Number", tablenormal));
			cell19.setMinimumHeight(10f);
			nested4.addCell(cell19);
			cell19.setHorizontalAlignment(ks);

			cell19 = new PdfPCell(new Paragraph("1015810767501", tablenormal));
			cell19.setMinimumHeight(10f);
			nested4.addCell(cell19);
			cell19.setHorizontalAlignment(ks);

			// AED IBAN
			cell10 = new PdfPCell(new Paragraph("IBAN Number (AED A/c)", tablenormal));
			cell10.setMinimumHeight(10f);
			nested4.addCell(cell10);
			cell10.setHorizontalAlignment(ks);

			cell10 = new PdfPCell(new Paragraph("AE240260001015810767501", tablenormal));
			cell10.setMinimumHeight(10f);
			nested4.addCell(cell10);
			cell10.setHorizontalAlignment(ks);

			// For USD Remittance
			cell13 = new PdfPCell(new Paragraph("For USD Remittance:", tableFont));
			cell13.setMinimumHeight(10f);
			nested4.addCell(cell13);
			cell13.setHorizontalAlignment(ks);

			cell13 = new PdfPCell(new Paragraph("", tablenormal));
			cell13.setMinimumHeight(10f);
			nested4.addCell(cell13);
			cell13.setHorizontalAlignment(ks);

			// USD Account Number
			cell14 = new PdfPCell(new Paragraph("USD Account Number", tablenormal));
			cell14.setMinimumHeight(10f);
			nested4.addCell(cell14);
			cell14.setHorizontalAlignment(ks);

			cell14 = new PdfPCell(new Paragraph("1025810767502", tablenormal));
			cell14.setMinimumHeight(10f);
			nested4.addCell(cell14);
			cell14.setHorizontalAlignment(ks);

			// USD IBAN
			cell15 = new PdfPCell(new Paragraph("IBAN Number (USD A/c)", tablenormal));
			cell15.setMinimumHeight(10f);
			nested4.addCell(cell15);
			cell15.setHorizontalAlignment(ks);

			cell15 = new PdfPCell(new Paragraph("AE320260001025810767502", tablenormal));
			cell15.setMinimumHeight(10f);
			nested4.addCell(cell15);
			cell15.setHorizontalAlignment(ks);

			// Add the nested table to the main document table
			}
			table.addCell(nested4);

			int valigment = Element.ALIGN_MIDDLE;
			int haligment = Element.ALIGN_CENTER;
			int haligment2 = Element.ALIGN_RIGHT;
			table.addCell(new Paragraph("This is a computer generated invoice and does not require signature.", tableFont));

			PdfPTable nested5 = new PdfPTable(1);
			StringBuffer st2 = new StringBuffer();

			if ("EXPRESS".equalsIgnoreCase(issuerProfile.getProfileCode())) {
				st2.append(issuerProfile.getFooterAddress() + "\n");
				if (CommonUtil.returnEmptyForNull(issuerProfile.getFooterTelephone()).length() > 0) {
					st2.append("Tel.:" + issuerProfile.getFooterTelephone() + " ");
				}
				st2.append("e-mail :" + issuerProfile.getFooterEmail() + "\n");
			} else if ("C0003".equalsIgnoreCase(payer_For_India_Bank_Details) || "C0028".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				st2.append(" 600 North Bridge Road, #09-06/07/08 Parkview Square, Singapore 188778\n");
				st2.append("Tel.: +65 69043326  FAX: +65 69043325  e-mail : support@paragondynamics.in\n");
			} else if ("C0004".equalsIgnoreCase(payer_For_India_Bank_Details) || "C0029".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				st2.append(" Unit I-07-08 & I-07-09, Block I,Level 7, Mercu Maybank, No.3, Persiaran Multimedia, I-City,Seksyen 7, 40000 Shah Alam, Selangor\n");
				st2.append("Tel.: +03-5870 6262 e-mail : support@paragondynamics.in\n");
			} else if ("C0001".equalsIgnoreCase(invoice.getLocationId())) {
				st2.append("Office 1810 Citadel Tower, Business Bay, Dubai, UAE\n");
				st2.append("Tel.:+971 48346896  e-mail :" + invoice.getFootermail().toLowerCase() + "\n");
			} else {
				st2.append(invoice.getFooteraddr() + "\n");
				st2.append("Tel.:" + invoice.getFooterphno() + " FAX:" + invoice.getFooterfaxno() + " e-mail :" + invoice.getFootermail().toLowerCase() + "\n");
			}

			Anchor anchor = new Anchor("Website:" + issuerProfile.getWebsite(), FontFactory.getFont(FontFactory.HELVETICA, 8, Font.UNDERLINE, new Color(0, 0, 0)));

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
			table.addCell(nested5);
			table.setTotalWidth(800);

			document.add(table);


			if (bl_realted_flag) {

				document = generatebldoc2(document, billofLading, invoice, path2, payer_For_India_Bank_Details);

				document = generatetermsString(document, tableFont,billofLading.size());
			}
			if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0) {
				document.newPage();
				document = generatedcontainerdoc2(document, contr_slotmsg_list, invoice);
			}

		} catch (DocumentException de) {
			System.err.println(de.getMessage());
			de.printStackTrace();
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}

		document.close();

		String excelPath = "";
		String excelPayerId = invoice.getPayerId();
		if (excelPayerId.equals("P03669") || excelPayerId.equals("P03752")) {
	    excelPath = sendMailExcel(invoiceValue, contr_slotmsg_list, invoice, selectedDropDown, payer_For_India_Bank_Details, billofLading.get(0)); //for excel write
		}

		final Email emailData = email;
		String attachPath = "";
		if(payer_For_India_Bank_Details.equalsIgnoreCase("C0003") || payer_For_India_Bank_Details.equalsIgnoreCase("C0028") || payer_For_India_Bank_Details.equalsIgnoreCase("C0004") || payer_For_India_Bank_Details.equalsIgnoreCase("C0029")){
			attachPath = path + invoice.getReferenceNo() + selectedDropDown.trim().toUpperCase() + ".pdf";
		} else {
			attachPath = path + invoiceValue + selectedDropDown.trim().toUpperCase() + ".pdf";
		}
//		final String emailAttachment = path + invoiceValue + selectedDropDown.trim().toUpperCase() + ".pdf";
		final String emailAttachment = attachPath;
		final int emailSeq = seq;

//		if (excelPath != "" && emailAttachment != "") {
//
//			final List<String> files = new ArrayList<>();
//			files.add(emailAttachment);
//			files.add(excelPath);
//
//			new Thread(new Runnable() {
//				@Override
//				public void run() {
//
//					try {
//						Thread.sleep(1000);
//						MailUtility.sendMailMultipleAttachments(emailData, files);
//						if (emailSeq != 0) {
//							invoicedao.updateMailSentDetails(emailSeq);
//						}
//					} catch (Exception e) {
//
//						String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
//
//						try {
//							invoicedao.updateMailSentErrorDetails(emailSeq, error[0] + "-" + error[1]);
//						} catch (Exception e1) {
//							e1.printStackTrace();
//						}
//
//						e.printStackTrace();
//					}
//
//				}
//			}).start();
//
//		} else {
//
//			new Thread(new Runnable() {
//				@Override
//				public void run() {
//
//					try {
//						Thread.sleep(1000);
//						MailUtility.sendMail(emailData, emailAttachment);
//						if (emailSeq != 0) {
//							invoicedao.updateMailSentDetails(emailSeq);
//						}
//					} catch (Exception e) {
//
//						String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
//
//						try {
//							invoicedao.updateMailSentErrorDetails(emailSeq, error[0] + "-" + error[1]);
//						} catch (Exception e1) {
//							e1.printStackTrace();
//						}
//
//						e.printStackTrace();
//					}
//
//				}
//			}).start();
//
//		}

	}

	public String sendMailExcel(String invoiceValue, List<SlotMessageDtlBean> contr_slotmsg_list, Invoice invoice, String selectedDropDown, String payer_For_India_Bank_Details,
			BillOfLadingBean billofLading) throws Exception {

		String path = ConfigurationProps.invoiceFilesPath + invoice.getVoyage() + "/" + invoice.getAgentShortName().trim() + "/";

		String excelPath = "";
			if(payer_For_India_Bank_Details.equalsIgnoreCase("C0003") || payer_For_India_Bank_Details.equalsIgnoreCase("C0028") || payer_For_India_Bank_Details.equalsIgnoreCase("C0004") || payer_For_India_Bank_Details.equalsIgnoreCase("C0029")){
			excelPath = path + invoice.getReferenceNo() + selectedDropDown.trim().toUpperCase() + ".xlsx";
		} else {
			excelPath = path + invoiceValue + selectedDropDown.trim().toUpperCase() + ".xlsx";
		}
		System.out.println("Usd Excel " + path);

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
			XSSFSheet excelsheet = workbook.createSheet(invoice.getInvoiceno());
			setExcelMainHeader(invoice, excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, subHeaderStyle, invoice, contr_slotmsg_list, billofLading);
			String fileName = invoice.getInvoiceno();

				/*if (fileNme != null) {
					fileName = fileNme;
				} else {
					fileName = "PendingCNStackInvoice";
				}*/
			excelPath = writeExcel(invoice, workbook, excelPath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return excelPath;

		
			
			/*WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(excelPath));
			// workbook.createSheet("Report", 0);
			WritableSheet excelSheet = workbook.createSheet("Report", 0);
			workbook.write();
			workbook.close();
			try (OutputStream os = new FileOutputStream(excelPath)) {
				List<String> headers = Arrays.asList("Voyage","Customer","POL","POD","TYPE","Container No","Slot Size","Weight","IMCO","REFER","Remarks","Slot Loss");
				Context context = new Context();
				context.putVar("CONTAINERS DETAILS", contr_slotmsg_list);
				SimpleExporter exporter = new SimpleExporter();
				
				exporter.gridExport(headers, contr_slotmsg_list, "voyage,mloname,pol,pod,containerType,containerNO,slotsize,weight,imco,refer,remarks,slotloss", os);
				
			}catch (Exception e) {
				e.printStackTrace();
	}

			return excelPath;*/
		}



	private void setExcelMainHeader(Invoice invoice, XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 12));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue(invoice.getInvoiceno());
		mainHeaderstyle.setFillBackgroundColor(IndexedColors.BLUE.getIndex());

	}

	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle, Invoice invoice, List contr_slotmsg_list, BillOfLadingBean billofLading) {
		StackInvoiceBean objBean = new StackInvoiceBean();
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

			int rCount1 = 2;
			Row row1 = excelsheet.createRow((short) rCount1);
			int count1_test = 4;
			Cell cell1_test = row1.createCell(count1_test++);
			cell1_test.setCellStyle(my_style2);
			cell1_test.setCellValue("");
			Cell cell1_test1 = row1.createCell(count1_test++);
			cell1_test1.setCellStyle(my_style2);
			cell1_test1.setCellValue(invoice.getAgent());

			count1_test = 7;
			Cell cell1_test11 = row1.createCell(count1_test++);
			cell1_test11.setCellStyle(my_style2);
			cell1_test11.setCellValue("Customer");
			Cell cell1_test91 = row1.createCell(count1_test++);
			cell1_test91.setCellStyle(my_style2);
			cell1_test91.setCellValue(invoice.getCustomer());

			int rCount2 = 3;
			Row row2 = excelsheet.createRow((short) rCount2);
			int count1_tst = 4;
			Cell cell1_test2 = row2.createCell(count1_tst++);
			cell1_test2.setCellStyle(my_style2);
			cell1_test2.setCellValue("");
			Cell cell1_test3 = row2.createCell(count1_tst++);
			cell1_test3.setCellStyle(my_style2);
			cell1_test3.setCellValue(invoice.getAddress1());

			count1_test = 7;
			Cell cell1_test17 = row2.createCell(count1_test++);
			cell1_test17.setCellStyle(my_style2);
			cell1_test17.setCellValue("Invoice No");
			Cell cell1_test15 = row2.createCell(count1_test++);
			cell1_test15.setCellStyle(my_style2);
			cell1_test15.setCellValue(invoice.getInvoiceno());

			int rCount3 = 4;
			Row row3 = excelsheet.createRow((short) rCount3);
			int count1_tst5 = 4;
			Cell cell1_test5 = row3.createCell(count1_tst5++);
			cell1_test5.setCellStyle(my_style2);
			cell1_test5.setCellValue("");
			Cell cell1_test6 = row3.createCell(count1_tst5++);
			cell1_test6.setCellStyle(my_style2);
			cell1_test6.setCellValue(invoice.getAddress2());

			count1_test = 7;
			Cell cell1_test12 = row3.createCell(count1_test++);
			cell1_test12.setCellStyle(my_style2);
			cell1_test12.setCellValue("Invoice Date");
			Cell cell1_test115 = row3.createCell(count1_test++);
			cell1_test115.setCellStyle(my_style2);
			cell1_test115.setCellValue(invoice.getInvoiceDate());

			int rCount4 = 5;
			Row row4 = excelsheet.createRow((short) rCount4);
			int count1_tst7 = 4;
			Cell cell1_test51 = row4.createCell(count1_tst7++);
			cell1_test51.setCellStyle(my_style2);
			cell1_test51.setCellValue("Tel No");
			Cell cell1_test61 = row4.createCell(count1_tst7++);
			cell1_test61.setCellStyle(my_style2);
			cell1_test61.setCellValue(invoice.getOfficeTelephone());

			count1_test = 7;
			Cell cell1_test112 = row4.createCell(count1_test++);
			cell1_test112.setCellStyle(my_style2);
			cell1_test112.setCellValue("Vessel");
			Cell cell1_test151 = row4.createCell(count1_test++);
			cell1_test151.setCellStyle(my_style2);
			cell1_test151.setCellValue(invoice.getVessel());

			int rCount5 = 6;
			Row row5 = excelsheet.createRow((short) rCount5);
			int count1_tst8 = 4;
			Cell cell1_test71 = row5.createCell(count1_tst8++);
			cell1_test71.setCellStyle(my_style2);
			cell1_test71.setCellValue("Shipment Terms");
			Cell cell1_test72 = row5.createCell(count1_tst8++);
			cell1_test72.setCellStyle(my_style2);
			if (!CommonUtil.returnEmptyForNull(billofLading.getShipment()).isEmpty()) {
				cell1_test72.setCellValue(billofLading.getShipment());
			} else {
				cell1_test72.setCellValue("FI/FO");
			}

			count1_test = 7;
			Cell cell1_test121 = row5.createCell(count1_test++);
			cell1_test121.setCellStyle(my_style2);
			cell1_test121.setCellValue("Voyage");
			Cell cell1_test19 = row5.createCell(count1_test++);
			cell1_test19.setCellStyle(my_style2);
			cell1_test19.setCellValue(invoice.getVoyage() + invoice.getSchLeg());

			int rCount6 = 7;
			Row row6 = excelsheet.createRow((short) rCount6);
			int count1_tst9 = 4;
			Cell cell1_test711 = row6.createCell(count1_tst9++);
			cell1_test711.setCellStyle(my_style2);
			cell1_test711.setCellValue("VAT Reg. No.");
			Cell cell1_test721 = row6.createCell(count1_tst9++);
			cell1_test721.setCellStyle(my_style2);
			cell1_test721.setCellValue(invoice.getVatno());

			count1_test = 7;
			Cell cell1_test18 = row6.createCell(count1_test++);
			cell1_test18.setCellStyle(my_style2);
			cell1_test18.setCellValue("Sailing Date");
			Cell cell1_test911 = row6.createCell(count1_test++);
			cell1_test911.setCellStyle(my_style2);
			cell1_test911.setCellValue(invoice.getSailingdate());

			int rCount7 = 8;
			Row row7 = excelsheet.createRow((short) rCount7);
			int count1_tst10 = 4;
			Cell cell1_test712 = row7.createCell(count1_tst10++);
			cell1_test712.setCellStyle(my_style2);
			cell1_test712.setCellValue("");
			Cell cell1_test012 = row7.createCell(count1_tst10++);
			cell1_test012.setCellStyle(my_style2);
			cell1_test012.setCellValue("");

			count1_test = 7;
			Cell cell1_test118 = row7.createCell(count1_test++);
			cell1_test118.setCellStyle(my_style2);
			cell1_test118.setCellValue("BL No");
			Cell cell1_test101 = row7.createCell(count1_test++);
			cell1_test101.setCellStyle(my_style2);
			cell1_test101.setCellValue(invoice.getBlno());

			int rCount8 = 9;
			Row row8 = excelsheet.createRow((short) rCount8);
			int count1_tst11 = 4;
			Cell cell1_test713 = row8.createCell(count1_tst11++);
			cell1_test713.setCellStyle(my_style2);
			cell1_test713.setCellValue("");
			Cell cell1_test013 = row8.createCell(count1_tst11++);
			cell1_test013.setCellStyle(my_style2);
			cell1_test013.setCellValue("");

			SlotMessageDtlBean slotMessgDtl = (SlotMessageDtlBean) contr_slotmsg_list.get(0);

			count1_test = 7;
			Cell cell1_test119 = row8.createCell(count1_test++);
			cell1_test119.setCellStyle(my_style2);
			cell1_test119.setCellValue("Load Rotation No");
			Cell cell1_test102 = row8.createCell(count1_test++);
			cell1_test102.setCellStyle(my_style2);
			cell1_test102.setCellValue(slotMessgDtl.getLoadrt());

			int rCount9 = 10;
			Row row9 = excelsheet.createRow((short) rCount9);
			int count1_tst12 = 4;
			Cell cell1_test714 = row9.createCell(count1_tst12++);
			cell1_test714.setCellStyle(my_style2);
			cell1_test714.setCellValue("");
			Cell cell1_test014 = row9.createCell(count1_tst12++);
			cell1_test014.setCellStyle(my_style2);
			cell1_test014.setCellValue("");

			count1_test = 7;
			Cell cell1_test120 = row9.createCell(count1_test++);
			cell1_test120.setCellStyle(my_style2);
			cell1_test120.setCellValue("Discharge Rotation No");
			Cell cell1_test103 = row9.createCell(count1_test++);
			cell1_test103.setCellStyle(my_style2);
			cell1_test103.setCellValue(slotMessgDtl.getDischargert());

			rCount1 = rCount1 + 1;

			int rCount = 13;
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
				cell1.setCellValue((String.valueOf(slotMessageDtl.getVoyage() + invoice.getSchLeg())));

				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(String.valueOf(slotMessageDtl.getMloname()));

				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(String.valueOf(slotMessageDtl.getPol()));

				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(String.valueOf(slotMessageDtl.getPod()));

				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(String.valueOf(slotMessageDtl.getContainerType()));

				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(String.valueOf(slotMessageDtl.getContainerNO()));

				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullInteger(String.valueOf(slotMessageDtl.getSlotsize())));

				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullInteger(String.valueOf(slotMessageDtl.getWeight())));

				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(String.valueOf(slotMessageDtl.getImco()));

				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(String.valueOf(slotMessageDtl.getRefer()));

				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(String.valueOf(slotMessageDtl.getRemarks()));

				cell1 = row.createCell(count1++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(String.valueOf(slotMessageDtl.getSlotloss()));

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
			cell1.setCellValue("Customer");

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
			cell1.setCellValue("Slot Size");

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

	private String writeExcel(Invoice invoice, XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals(invoice.getInvoiceno())) {
			fileName = filePath;
		} else {
			fileName = filePath;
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
		return fileName;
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

	private boolean checkBLRelatedWithPayerCode(String payerId) {

		boolean bl_realted_flag = false;
		try {
			bl_realted_flag = invoicedao.checkBLRelatedWithPayerCode(payerId);
		} catch (Exception e) {
			throw e;
		}
		return bl_realted_flag;
	}

	@Override
	public void sendmail(Email email, int seq, String path) {
		final Email emailData = email;
		final String emailAttachment = path;
		final int emailSeq = seq;

		new Thread(new Runnable() {
			@Override
			public void run() {

				try {
					Thread.sleep(1000);
					MailUtility.sendMail(emailData, emailAttachment);
					if (emailSeq != 0) {
						invoicedao.updateMailSentDetails(emailSeq);
					}
				} catch (Exception e) {

					String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");

					try {
						invoicedao.updateMailSentErrorDetails(emailSeq, error[0] + "-" + error[1]);
					} catch (Exception e1) {
						e1.printStackTrace();
					}

					e.printStackTrace();
				}

			}
		}).start();
	}

	private List<SlotMessageDtlBean> getslotmsghdr(String voyage, String customer, List<Invoice> searchList) {

		return invoicedao.getslotmsghdr(voyage, customer, searchList);

	}

	private Document generatedcontainerdoc2(Document document, List contr_slotmsg_list, Invoice invoice) throws DocumentException {
		PdfPCell cell;
		int valigment = Element.ALIGN_MIDDLE;
		int haligment = Element.ALIGN_CENTER;
		Font tableFont = FontFactory.getFont("Helvetica", 7, Font.NORMAL, Color.black);
		Font heading = FontFactory.getFont("Helvetica", 9, Font.BOLD, Color.black);

		float[] widths = { 0.06f, 0.10f, 0.10f, 0.06f, 0.06f, 0.08f, 0.12f, 0.08f, 0.08f, 0.08f, 0.07f, 0.09f, 0.08f };
		document.add(new Paragraph("\n"));

		// === Marsa container-page header (parity with printInvoice.jsp container page) ===
		Color marsaBlue = new Color(20, 56, 96);
		Color marsaGold = new Color(255, 230, 162);
		Color marsaGrey = new Color(249, 249, 249);
		Font titleFont = FontFactory.getFont("Helvetica", 14, Font.BOLD, marsaBlue);
		Font metaLabelFont = FontFactory.getFont("Helvetica", 10, Font.BOLD, marsaBlue);
		Font metaValueFont = FontFactory.getFont("Helvetica", 10, Font.NORMAL, marsaBlue);
		Font sumHeadFont = FontFactory.getFont("Helvetica", 9, Font.BOLD, marsaBlue);
		Font sumCellFont = FontFactory.getFont("Helvetica", 9, Font.NORMAL, marsaBlue);

		Paragraph ctTitle = new Paragraph("Containers Details", titleFont);
		ctTitle.setAlignment(Element.ALIGN_CENTER);
		ctTitle.setSpacingAfter(4f);
		document.add(ctTitle);

		PdfPTable ctRule = new PdfPTable(1);
		ctRule.setWidthPercentage(94f);
		PdfPCell ctRuleCell = new PdfPCell(new Paragraph(" "));
		ctRuleCell.setFixedHeight(1.5f);
		ctRuleCell.setBackgroundColor(marsaBlue);
		ctRuleCell.setBorder(0);
		ctRule.addCell(ctRuleCell);
		document.add(ctRule);
		document.add(new Paragraph("\n"));

		// Metadata: Vessel/Voyage, POL, POD, FPOD, A/C CODE
		PdfPTable meta = new PdfPTable(new float[] { 0.18f, 0.82f });
		meta.setWidthPercentage(60f);
		meta.setHorizontalAlignment(Element.ALIGN_LEFT);
		addContainerMetaRow(meta, "Vessel/ Voyage", checkNullValue(invoice.getVessel()) + " - " + checkNullValue(invoice.getVoyage()), metaLabelFont, metaValueFont);
		addContainerMetaRow(meta, "POL", checkNullValue(invoice.getPol()), metaLabelFont, metaValueFont);
		addContainerMetaRow(meta, "POD", checkNullValue(invoice.getPod()), metaLabelFont, metaValueFont);
		addContainerMetaRow(meta, "FPOD", checkNullValue(invoice.getFpod()), metaLabelFont, metaValueFont);
		addContainerMetaRow(meta, "A/C CODE", checkNullValue(invoice.getLineCode()), metaLabelFont, metaValueFont);
		document.add(meta);
		document.add(new Paragraph("\n"));

		// Summary: Laden / FLEXI / IMCO / OOG / Empty / Total by 20/40/45
		PdfPTable summary = new PdfPTable(new float[] { 0.2f, 0.2f, 0.2f, 0.2f, 0.2f });
		summary.setWidthPercentage(90f);
		summary.setHorizontalAlignment(Element.ALIGN_CENTER);
		summary.addCell(containerSumCell("", sumHeadFont, marsaGold, marsaBlue));
		summary.addCell(containerSumCell("20", sumHeadFont, marsaGold, marsaBlue));
		summary.addCell(containerSumCell("40", sumHeadFont, marsaGold, marsaBlue));
		summary.addCell(containerSumCell("45", sumHeadFont, marsaGold, marsaBlue));
		summary.addCell(containerSumCell("Total", sumHeadFont, marsaGold, marsaBlue));
		addContainerSummaryRow(summary, "Laden", invoice.getLaden20(), invoice.getLaden40(), invoice.getLaden45(), invoice.getTotLaden(), sumHeadFont, sumCellFont, marsaGold, marsaBlue, null);
		addContainerSummaryRow(summary, "FLEXI", invoice.getFlexi20(), invoice.getFlexi40(), 0, invoice.getTotFlexi(), sumHeadFont, sumCellFont, marsaGold, marsaBlue, null);
		addContainerSummaryRow(summary, "IMCO", invoice.getImco20(), invoice.getImco40(), 0, invoice.getTotImco(), sumHeadFont, sumCellFont, marsaGold, marsaBlue, null);
		addContainerSummaryRow(summary, "OOG", invoice.getOog20(), invoice.getOog40(), 0, invoice.getTotOog(), sumHeadFont, sumCellFont, marsaGold, marsaBlue, null);
		addContainerSummaryRow(summary, "Empty", invoice.getEmpty20(), invoice.getEmpty40(), invoice.getEmpty45(), invoice.getTotEmpty(), sumHeadFont, sumCellFont, marsaGold, marsaBlue, null);
		addContainerSummaryRow(summary, "Total", invoice.getTot20(), invoice.getTot40(), invoice.getTot45(), invoice.getTotalcount(), sumHeadFont, sumHeadFont, marsaGold, marsaBlue, marsaGrey);
		document.add(summary);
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
		container.addCell(new Paragraph("Slot Size", heading));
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
			container.addCell(new Paragraph(invoice.getVoyage() + invoice.getSchLeg(), tableFont));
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

	private void addContainerMetaRow(PdfPTable t, String label, String value, Font labelFont, Font valueFont) {
		PdfPCell l = new PdfPCell(new Paragraph(label, labelFont));
		l.setBorder(0);
		l.setPaddingTop(1f);
		l.setPaddingBottom(1f);
		t.addCell(l);
		PdfPCell v = new PdfPCell(new Paragraph(": " + value, valueFont));
		v.setBorder(0);
		v.setPaddingTop(1f);
		v.setPaddingBottom(1f);
		t.addCell(v);
	}

	private PdfPCell containerSumCell(String text, Font font, Color bg, Color border) {
		PdfPCell c = new PdfPCell(new Paragraph(text, font));
		c.setHorizontalAlignment(Element.ALIGN_CENTER);
		c.setVerticalAlignment(Element.ALIGN_MIDDLE);
		c.setPadding(4f);
		c.setBorderColor(border);
		c.setBorderWidth(1f);
		if (bg != null) {
			c.setBackgroundColor(bg);
		}
		return c;
	}

	private void addContainerSummaryRow(PdfPTable t, String label, int c20, int c40, int c45, int tot, Font headFont, Font cellFont, Color gold, Color border, Color rowBg) {
		t.addCell(containerSumCell(label, headFont, gold, border));
		t.addCell(containerSumCell(String.valueOf(c20), cellFont, rowBg, border));
		t.addCell(containerSumCell(String.valueOf(c40), cellFont, rowBg, border));
		t.addCell(containerSumCell(String.valueOf(c45), cellFont, rowBg, border));
		t.addCell(containerSumCell(String.valueOf(tot), cellFont, rowBg, border));
	}

	private Document generatetermsString(Document document, Font tableFont, int blCount) {

		StringBuffer simpleHtmlCode = new StringBuffer("<html>");
		try {
			document.newPage();

			simpleHtmlCode.append("<body marginheight='0' marginwidth='0' topmargin='0' leftmargin='0'>");
			simpleHtmlCode
					.append("<font style='font-family:arial;font-size: 5px;font-weight: regular;font-style: normal;text-align: justify;line-height: normal;	letter-spacing:normal;'><table border='0' width='100%' cellpadding='0' cellspacing='0'  align=center><tr><TD align='left'><TABLE cellpadding='4' cellspacing='0' width='100%'><tr><td class='blterms' width='50%' ><b>CONDITIONS OF CARRIAGE</b> <br><br>"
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
							+ "</td><td class='blterms' width='50%'>12. INSPECTION OF GOODS The carrier shall be entitled but under no obligation, to open any Container at any time and to inspect the contents. If it thereupon appears that the contents or any part thereof cannot safely or properly be carried or carried further at all or without incurring any additional expense or taking any measure in relation to the Container or its contents or any part thereof, the Container may abandon the transportation thereof and/or take any measures and/or incur any reasonable additional expense to carry or to continue the carriage or to store the same ashore or afloat under cover or in the open at any place, which storage shall be deemed to constitute due delivery under this Bill of Lading. The Merchant shall  indemnify the Carrier against any reasonable additional expense so incurred.<br>"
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
							+ "<br></td><tr></table></TD></tr><tr><td class='normal' style='text-align: right'>Page "+(blCount+1)+" of "+(blCount+1)+"</td></tr> </TABLE>");
			simpleHtmlCode.append("</body></html>");
			// FontFactory.register("c:\\windows\\fonts\\arialuni.ttf");
			StyleSheet sty = new StyleSheet();
			sty.loadTagStyle("body", "face", "Arial");

			// HTMLWorker won't render below ~8pt through its CSS/size path, so it can't reach the 5px
			// (~3.75pt) print size and the 32 clauses ran to many pages. Split the two clause columns out
			// of the built HTML, then FORCE a tiny font (~3.75pt = print's 5px) onto every parsed chunk
			// with tight leading, in a native 2-column table -> the Conditions of Carriage fit one page.
			String full = simpleHtmlCode.toString();
			String dividerTag = "</td><td class='blterms' width='50%'>";
			String endTag = "</td><tr></table>";
			int col1Start = full.indexOf("<b>CONDITIONS OF CARRIAGE</b>");
			int divIdx = full.indexOf(dividerTag);
			int endIdx = full.indexOf(endTag);
			String col1Html = "<html><body>" + ((col1Start >= 0 && divIdx > col1Start) ? full.substring(col1Start, divIdx) : "") + "</body></html>";
			String col2Html = "<html><body>" + ((divIdx >= 0 && endIdx > divIdx) ? full.substring(divIdx + dividerTag.length(), endIdx) : "") + "</body></html>";

			Font termsFont = FontFactory.getFont("Helvetica", 3.75f, Font.NORMAL, Color.black);

			PdfPTable nestedterms = new PdfPTable(2);
			nestedterms.setWidthPercentage(100f);
			nestedterms.getDefaultCell().setBorder(0);
			nestedterms.addCell(buildTermsColumnCell(col1Html, sty, termsFont));
			nestedterms.addCell(buildTermsColumnCell(col2Html, sty, termsFont));
			document.add(nestedterms);

			// Page counter footer (right-aligned) as it was before the rewrite: "Page X of X".
			Paragraph termsPageNo = new Paragraph("Page " + (blCount + 1) + " of " + (blCount + 1),
					FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black));
			termsPageNo.setAlignment(Element.ALIGN_RIGHT);
			termsPageNo.setSpacingBefore(4f);
			document.add(termsPageNo);
		} catch (DocumentException de) {
			System.err.println(de.getMessage());
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}
		return document;

	}

	// Parse one clause column's HTML and FORCE the small font (~3.75pt = print's 5px) onto every chunk,
	// with tight leading, so HTMLWorker's default ~12pt can't blow the Conditions of Carriage onto
	// multiple pages. Returns a borderless cell for the native 2-column terms table.
	private PdfPCell buildTermsColumnCell(String html, StyleSheet sty, Font font) throws IOException {
		PdfPCell cell = new PdfPCell();
		cell.setBorder(0);
		cell.setPadding(4f);
		cell.setHorizontalAlignment(Element.ALIGN_JUSTIFIED);
		ArrayList list = HTMLWorker.parseToList(new StringReader(html), sty);
		for (Object o : list) {
			Element el = (Element) o;
			for (Object ch : el.getChunks()) {
				((com.lowagie.text.Chunk) ch).setFont(font);
			}
			if (el instanceof Paragraph) {
				((Paragraph) el).setLeading(font.getSize() * 1.25f);
				((Paragraph) el).setAlignment(Element.ALIGN_JUSTIFIED);
			}
			cell.addElement(el);
		}
		return cell;
	}

	private boolean checkbLRelated_payer(String payerid) {

		boolean bl_realted_flag = false;
		try {

			bl_realted_flag = invoicedao.checkbLRelated_payer(payerid);

		} catch (Exception e) {
			throw e;

		}

		return bl_realted_flag;

	}

	@Override
	public InvoiceResultBean delete(String invoiceNo) throws Exception {
		// TODO Auto-generated method stub
		return invoicedao.delete(invoiceNo);
	}

	@Override
	public boolean reverse(String invoiceNo) throws Exception {
		// TODO Auto-generated method stub
		return invoicedao.reverse(invoiceNo);
	}

	@Override
	public String checkPayerForIndiaBankDetails(String invoice) {
		// TODO Auto-generated method stub
		return invoicedao.checkPayerForIndiaBankDetails(invoice);
	}

	@Override
	public String getPaymentCountry(String invoice) {
		// TODO Auto-generated method stub
		return invoicedao.getPaymentCountry(invoice);
	}

	@Override
	public String checkPayerForIndiaBankDetailsPreview(String invoice) {
		// TODO Auto-generated method stub
		return invoicedao.checkPayerForIndiaBankDetailsPreview(invoice);
	}

	@Override
	public String getUserPayerId(String userId, String selection) throws CustomException {
		return invoicedao.getUserPayerId(userId, selection);
	}

	@Override
	public List<InvoiceBean> getInvoiceSendList(InvoiceBean bean) {
		return invoicedao.getInvoiceSendList(bean);
	}

	@Override
	public List<InvoiceBean> getpayerList() throws Exception {
		// TODO Auto-generated method stub
		return invoicedao.getpayerList();
	}

	@Override
	public Invoice viewReverseInvoice(String invoiceNo, String compLoc) throws Exception {
		return invoicedao.viewReverseInvoice(invoiceNo, compLoc);
	}

	@Override
	public List<Invoice> printInvoiceReverse(String invoiceNo) throws Exception {
		return invoicedao.printInvoiceReverse(invoiceNo);
	}

	@Override
	public synchronized String generateInvoicEdiTextDocument(InvoiceResultBean resultBean, String path) {
		StringBuffer invoiceEdiContent = new StringBuffer();
		String fullPath = "";
		try {
			String pattern = "yyMMdd";
			String pattern1 = "yyyyMMdd";
			String patternTime = "HHmm";
			SimpleDateFormat format = new SimpleDateFormat(pattern);
			String date = format.format(new Date());
			format = new SimpleDateFormat(patternTime);
			String time = format.format(new Date());
			format = new SimpleDateFormat(pattern1);
			String fulldate = format.format(new Date());
			String invoiceNo = "";

			// UNB
			invoiceEdiContent.append("UNB");
			invoiceEdiContent.append("+UNOA:1");
			invoiceEdiContent.append("+SGSSFF01");
			invoiceEdiContent.append("+HLC");
			invoiceEdiContent.append("+" + date + ":" + time);
			invoiceEdiContent.append("+A000001'");
			invoiceEdiContent.append("\n");

			for (Invoice invoice : resultBean.getInvoiceList()) {
				invoiceNo = invoice.getInvoiceNo();
				int segmentCount = 0;
				String firstBound = "";
				String secondBound = "";
				String seq = "";
				String[] voyageSeq = (invoice.getVoyage() + invoice.getSchLeg()).split("-");
				if (voyageSeq.length > 0) {
					firstBound = voyageSeq[0] + "-";
					if (firstBound.length() == 0) {
						firstBound = "   ";
					} else if (firstBound.length() == 1) {
						firstBound = firstBound + "  ";
					} else if (firstBound.length() == 2) {
						firstBound = firstBound + " ";
					} else if (firstBound.length() > 3) {
						firstBound = firstBound.substring(0, 3);
					}
				}
				if (firstBound.length() == 0) {
					firstBound = "   ";
				}
				if (voyageSeq.length > 1) {
					seq = voyageSeq[1];
					if (seq.length() == 0) {
						seq = "        ";
					} else if (seq.length() == 1) {
						seq = seq + "       ";
					} else if (seq.length() == 2) {
						seq = seq + "      ";
					} else if (seq.length() == 3) {
						seq = seq + "     ";
					} else if (seq.length() == 4) {
						seq = seq + "    ";
					} else if (seq.length() == 5) {
						seq = seq + "   ";
					} else if (seq.length() == 6) {
						seq = seq + "  ";
					} else if (seq.length() == 7) {
						seq = seq + " ";
					} else if (seq.length() > 8) {
						seq = seq.substring(0, 8);
					}
				}
				if (seq.length() == 0) {
					seq = "        ";
				}
				if (voyageSeq.length > 2) {
					secondBound = "-" + voyageSeq[2];
					if (secondBound.length() == 0) {
						secondBound = "   ";
					} else if (secondBound.length() == 1) {
						secondBound = secondBound + "  ";
					} else if (secondBound.length() == 2) {
						secondBound = secondBound + " ";
					} else if (secondBound.length() > 3) {
						secondBound = secondBound.substring(0, 3);
					}
				}
				if (secondBound.length() == 0) {
					secondBound = "   ";
				}
				// UNH
				invoiceEdiContent.append("UNH");
				invoiceEdiContent.append("+0001");
				invoiceEdiContent.append("+INVOIC:D:00A:UN:SG'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// BGM
				invoiceEdiContent.append("BGM");
				invoiceEdiContent.append("+380");
				invoiceEdiContent.append("+" + checkNullValue(invoice.getInvoiceNo()));
				invoiceEdiContent.append("+9");
				invoiceEdiContent.append("+AB'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - Document Issued
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+182:" + fulldate + time + ":203'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - Invoice Date/Time
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+3:" + checkNullValue(invoice.getInvoiceDate()) + ":102'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - Invoice Due Date/Time
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+265:" + checkNullValue(invoice.getInvoiceDate()) + ":102'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				if (invoice.getWoNo() == null) {
					invoice.setWoNo("");
				}
				// RFF(Reference)
				invoiceEdiContent.append("RFF");
				// invoiceEdiContent.append("+JB:" + invoice.getWoNo() + "'");
				invoiceEdiContent.append("+JB:'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - Document Received
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+310:" + fulldate + ":102'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// NAD - Name and Address
				invoiceEdiContent.append("NAD");
				invoiceEdiContent.append("+CA");
				invoiceEdiContent.append("+AEDBKG02");
				invoiceEdiContent.append("+SSF SHIPPING'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				if (invoice.getCustomerName() != null && invoice.getCustomerName().length() > 17) {
					invoice.setCustomerName(invoice.getCustomerName().substring(0, 17));
				}

				if (invoice.getDeptName() != null && invoice.getDeptName().length() > 35) {
					invoice.setDeptName(invoice.getDeptName().substring(0, 35));
				}

				// CTA
				invoiceEdiContent.append("CTA");
				invoiceEdiContent.append("+AC");
				invoiceEdiContent.append("+" + invoice.getCustomerName());
				invoiceEdiContent.append("+" + invoice.getDeptName() + "'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// COM
				invoiceEdiContent.append("COM");
				invoiceEdiContent.append("+" + invoice.getEmail() + ":EM'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				if (invoice.getVessel() != null && invoice.getVessel().length() > 35) {
					invoice.setVessel(invoice.getVessel().substring(0, 35));
				}
				// TDT (Details of Transport)
				invoiceEdiContent.append("TDT");
				invoiceEdiContent.append("+20");
				invoiceEdiContent.append("+" + firstBound + seq + secondBound);
				invoiceEdiContent.append("+F");
				invoiceEdiContent.append("+");
				invoiceEdiContent.append("+AEDBKG02");
				invoiceEdiContent.append("+");
				invoiceEdiContent.append("+");
				invoiceEdiContent.append("+CSG010:ZZZ::" + invoice.getVessel() + "'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// POL
				invoiceEdiContent.append("LOC");
				invoiceEdiContent.append("+9");
				invoiceEdiContent.append("+" + invoice.getPol() + ":139::" + invoice.getPol() + "'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - POL LOADING DATE
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+186:" + invoice.getSailingdate() + ":102'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// POD
				invoiceEdiContent.append("LOC");
				invoiceEdiContent.append("+12");
				invoiceEdiContent.append("+" + invoice.getPod() + ":139::" + invoice.getPod() + "'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				if (invoice.getDischargeDate() != null && !invoice.getDischargeDate().isEmpty()) {
					// DTM - DISCHARGE DATE
					invoiceEdiContent.append("DTM");
					invoiceEdiContent.append("+178:" + invoice.getDischargeDate() + ":102'");
					invoiceEdiContent.append("\n");
					segmentCount++;
				}
				int lineIndex = 0;
				double rate = 0;
				if (invoice.getContainerDetails() != null) {
					for (Invoice container : invoice.getContainerDetails()) {
						String contType = "";
						if (container.getDcimco() != null && !container.getDcimco().isEmpty()) {
							contType = "DG";
						} else if (container.getDc() != null && !container.getDc().isEmpty()) {
							contType = "DC";
						} else if (container.getOog() != null && !container.getOog().isEmpty()) {
							contType = "DC";
						} else if (container.getMt() != null && !container.getMt().isEmpty()) {
							contType = "DC";
						} else if (container.getImco() != null && !container.getImco().isEmpty()) {
							contType = "DG";
						} else if (container.getRf() != null && !container.getRf().isEmpty()) {
							contType = "RF";
						}
						// LIN
						invoiceEdiContent.append("LIN");
						invoiceEdiContent.append("+" + (lineIndex + 1) + "'");
						invoiceEdiContent.append("\n");
						segmentCount++;

						if (invoice.getContainerNo() != null && invoice.getContainerNo().length() > 17) {
							invoice.setContainerNo(invoice.getContainerNo().substring(0, 17));
						}
						// EQD
						container.setContainerNo(container.getContainerNo().replace(" ", ""));
						invoiceEdiContent.append("EQD");
						invoiceEdiContent.append("+CN");
						invoiceEdiContent.append("+" + container.getContainerNo());
						invoiceEdiContent.append("+" + contType + container.getConSize());
						invoiceEdiContent.append("+");
						invoiceEdiContent.append("+");
						invoiceEdiContent.append("+" + container.getConType1() + "'");
						invoiceEdiContent.append("\n");

						if (container.getConChargesList() != null) {
							for (Invoice charges : container.getConChargesList()) {
								// PRI
								invoiceEdiContent.append("PRI");
								invoiceEdiContent.append("+" + charges.getCurType() + ":" + charges.getRate() + "::CON" + "::" + "USD'");
								invoiceEdiContent.append("\n");
								segmentCount++;
								rate += charges.getRate();
							}

							invoiceEdiContent.append("CUX");
							invoiceEdiContent.append("+" + 2 + ":" + "USD");
							invoiceEdiContent.append("+" + 5 + ":" + invoice.getCurrency());
							invoiceEdiContent.append("+" + invoice.getExchangeRate() + "'");
							invoiceEdiContent.append("\n");
						}

						segmentCount++;
						lineIndex++;
					}
				}
				System.out.println(rate);

				// UNS
				invoiceEdiContent.append("UNS");
				invoiceEdiContent.append("+S'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// CNT
				invoiceEdiContent.append("CNT");
				invoiceEdiContent.append("+2:" + lineIndex + "'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// MOA
				invoiceEdiContent.append("MOA");
				invoiceEdiContent.append("+39:" + invoice.getTotal() + ":USD'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				if (!invoice.getCurrency().equals("USD")) {
					// MOA
					invoiceEdiContent.append("MOA");
					invoiceEdiContent.append("+14:" + truncateDecimal(Math.round((invoice.getAmttotal()) * 100.0) / 100.0, 2) + ":" + invoice.getCurrency() + "'");
					invoiceEdiContent.append("\n");
					segmentCount++;
				}

				// RFF
				invoiceEdiContent.append("RFF");
				invoiceEdiContent.append("+FO:" + invoice.getExchangeRate() + "'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - EXCHANGE RATE
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+134:" + invoice.getSailingdate() + ":102'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				segmentCount++;
				// UNT
				invoiceEdiContent.append("UNT");
				invoiceEdiContent.append("+" + segmentCount);
				invoiceEdiContent.append("+1'");
				invoiceEdiContent.append("\n");
			}
			// UNZ
			invoiceEdiContent.append("UNZ");
			invoiceEdiContent.append("+1");
			invoiceEdiContent.append("+A000001'");
			invoiceEdiContent.append("\n");
			fullPath = writeTextFile(path, invoiceEdiContent.toString(), invoiceNo);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return fullPath;
	}

	@Override
	public synchronized String generateInvoicDINEdiTextDocument(InvoiceResultBean resultBean, String path) {
		StringBuffer invoiceEdiContent = new StringBuffer();
		String fullPath = "";
		try {
			String pattern = "yyMMdd";
			String pattern1 = "yyyyMMdd";
			String patternTime = "HHmm";
			SimpleDateFormat format = new SimpleDateFormat(pattern);
			String date = format.format(new Date());
			format = new SimpleDateFormat(patternTime);
			String time = format.format(new Date());
			format = new SimpleDateFormat(pattern1);
			String fulldate = format.format(new Date());
			String invoiceNo = "";

			// UNB
			invoiceEdiContent.append("UNB");
			invoiceEdiContent.append("+UNOA:1");
			invoiceEdiContent.append("+AEDBKG02");
			invoiceEdiContent.append("+HMM");
			invoiceEdiContent.append("+" + date + ":" + time);
			invoiceEdiContent.append("+A000001'");
			invoiceEdiContent.append("\n");

			for (Invoice invoice : resultBean.getInvoiceList()) {
				invoiceNo = invoice.getInvoiceNo();
				if (invoice.getPol() != null && invoice.getPol().equals("SADMM")) {
					invoice.setPol("SADMN");
				}
				if (invoice.getPod() != null && invoice.getPod().equals("SADMM")) {
					invoice.setPod("SADMN");
				}
				int segmentCount = 0;
				String firstBound = "";
				String secondBound = "";
				String seq = "";
				String[] voyageSeq = (invoice.getVoyage() + invoice.getSchLeg()).split("-");
				if (voyageSeq.length > 0) {
					firstBound = voyageSeq[0] + "-";
					if (firstBound.length() == 0) {
						firstBound = "   ";
					} else if (firstBound.length() == 1) {
						firstBound = firstBound + "  ";
					} else if (firstBound.length() == 2) {
						firstBound = firstBound + " ";
					} else if (firstBound.length() > 3) {
						firstBound = firstBound.substring(0, 3);
					}
				}
				if (firstBound.length() == 0) {
					firstBound = "   ";
				}
				if (voyageSeq.length > 1) {
					seq = voyageSeq[1];
					if (seq.length() == 0) {
						seq = "        ";
					} else if (seq.length() == 1) {
						seq = seq + "       ";
					} else if (seq.length() == 2) {
						seq = seq + "      ";
					} else if (seq.length() == 3) {
						seq = seq + "     ";
					} else if (seq.length() == 4) {
						seq = seq + "    ";
					} else if (seq.length() == 5) {
						seq = seq + "   ";
					} else if (seq.length() == 6) {
						seq = seq + "  ";
					} else if (seq.length() == 7) {
						seq = seq + " ";
					} else if (seq.length() > 8) {
						seq = seq.substring(0, 8);
					}
				}
				if (seq.length() == 0) {
					seq = "        ";
				}
				if (voyageSeq.length > 2) {
					secondBound = "-" + voyageSeq[2];
					if (secondBound.length() == 0) {
						secondBound = "   ";
					} else if (secondBound.length() == 1) {
						secondBound = secondBound + "  ";
					} else if (secondBound.length() == 2) {
						secondBound = secondBound + " ";
					} else if (secondBound.length() > 3) {
						secondBound = secondBound.substring(0, 3);
					}
				}
				if (secondBound.length() == 0) {
					secondBound = "   ";
				}
				// UNH
				invoiceEdiContent.append("UNH");
				invoiceEdiContent.append("+0001");
				invoiceEdiContent.append("+INVOIC:D:00A:UN:SG'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// BGM
				invoiceEdiContent.append("BGM");
				invoiceEdiContent.append("+380");
				invoiceEdiContent.append("+" + checkNullValue(invoice.getInvoiceNo()));
				invoiceEdiContent.append("+9");
				invoiceEdiContent.append("+AB'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - Document Issued
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+182:" + fulldate + time + ":203'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - Invoice Date/Time
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+3:" + checkNullValue(invoice.getInvoiceDate()) + ":102'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - Invoice Due Date/Time
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+265:" + checkNullValue(invoice.getInvoiceDate()) + ":102'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				if (invoice.getWoNo() == null) {
					invoice.setWoNo("");
				}
				// RFF(Reference)
				invoiceEdiContent.append("RFF");
				// invoiceEdiContent.append("+JB:" + invoice.getWoNo() + "'");
				invoiceEdiContent.append("+JB:'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - Document Received
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+310:" + fulldate + ":102'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// NAD - Name and Address
				invoiceEdiContent.append("NAD");
				invoiceEdiContent.append("+CA");
				invoiceEdiContent.append("+AEDBKG02");
				invoiceEdiContent.append("+SSF SHIPPING'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				if (invoice.getCustomerName() != null && invoice.getCustomerName().length() > 17) {
					invoice.setCustomerName(invoice.getCustomerName().substring(0, 17));
				}

				if (invoice.getDeptName() != null && invoice.getDeptName().length() > 35) {
					invoice.setDeptName(invoice.getDeptName().substring(0, 35));
				}

				// CTA
				invoiceEdiContent.append("CTA");
				invoiceEdiContent.append("+AC");
				invoiceEdiContent.append("+" + invoice.getCustomerName());
				invoiceEdiContent.append("+" + invoice.getDeptName() + "'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// COM
				invoiceEdiContent.append("COM");
				invoiceEdiContent.append("+" + invoice.getEmail() + ":EM'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				if (invoice.getVessel() != null && invoice.getVessel().length() > 35) {
					invoice.setVessel(invoice.getVessel().substring(0, 35));
				}
				// TDT (Details of Transport)
				invoiceEdiContent.append("TDT");
				invoiceEdiContent.append("+20");
				invoiceEdiContent.append("+" + firstBound + seq + secondBound);
				invoiceEdiContent.append("+F");
				invoiceEdiContent.append("+");
				invoiceEdiContent.append("+AEDBKG02");
				invoiceEdiContent.append("+");
				invoiceEdiContent.append("+");
				invoiceEdiContent.append("+CSG010:ZZZ::" + invoice.getVessel() + "'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// POL
				invoiceEdiContent.append("LOC");
				invoiceEdiContent.append("+9");
				invoiceEdiContent.append("+" + invoice.getPol() + ":139::" + invoice.getPol() + "'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - POL LOADING DATE
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+186:" + invoice.getSailingdate() + ":102'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// POD
				invoiceEdiContent.append("LOC");
				invoiceEdiContent.append("+12");
				invoiceEdiContent.append("+" + invoice.getPod() + ":139::" + invoice.getPod() + "'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				if (invoice.getDischargeDate() != null && !invoice.getDischargeDate().isEmpty()) {
					// DTM - DISCHARGE DATE
					invoiceEdiContent.append("DTM");
					invoiceEdiContent.append("+178:" + invoice.getDischargeDate() + ":102'");
					invoiceEdiContent.append("\n");
					segmentCount++;
				}
				int lineIndex = 0;
				double rate = 0;
				if (invoice.getContainerDetails() != null) {
					for (Invoice container : invoice.getContainerDetails()) {
						String contType = "";
						if (container.getDcimco() != null && !container.getDcimco().isEmpty()) {
							contType = "DG";
						} else if (container.getDc() != null && !container.getDc().isEmpty()) {
							contType = "DC";
						} else if (container.getOog() != null && !container.getOog().isEmpty()) {
							contType = "DC";
						} else if (container.getMt() != null && !container.getMt().isEmpty()) {
							contType = "DC";
						} else if (container.getImco() != null && !container.getImco().isEmpty()) {
							contType = "DG";
						} else if (container.getRf() != null && !container.getRf().isEmpty()) {
							contType = "RF";
						}
						// LIN
						invoiceEdiContent.append("LIN");
						invoiceEdiContent.append("+" + (lineIndex + 1) + "'");
						invoiceEdiContent.append("\n");
						segmentCount++;

						if (invoice.getContainerNo() != null && invoice.getContainerNo().length() > 17) {
							invoice.setContainerNo(invoice.getContainerNo().substring(0, 17));
						}
						// EQD
						container.setContainerNo(container.getContainerNo().replace(" ", ""));
						invoiceEdiContent.append("EQD");
						invoiceEdiContent.append("+CN");
						invoiceEdiContent.append("+" + container.getContainerNo());
						invoiceEdiContent.append("+" + contType + container.getConSize());
						invoiceEdiContent.append("+");
						invoiceEdiContent.append("+");
						invoiceEdiContent.append("+" + container.getConType1() + "'");
						invoiceEdiContent.append("\n");

						if (container.getConChargesList() != null) {
							for (Invoice charges : container.getConChargesList()) {
								// PRI
								invoiceEdiContent.append("PRI");
								invoiceEdiContent.append("+" + charges.getCurType() + ":" + charges.getRate() + "::CON" + "::" + "USD'");
								invoiceEdiContent.append("\n");
								segmentCount++;
								rate += charges.getRate();
							}

							invoiceEdiContent.append("CUX");
							invoiceEdiContent.append("+" + 2 + ":" + "USD");
							invoiceEdiContent.append("+" + 5 + ":" + invoice.getCurrency());
							invoiceEdiContent.append("+" + invoice.getExchangeRate() + "'");
							invoiceEdiContent.append("\n");
						}

						segmentCount++;
						lineIndex++;
					}
				}
				System.out.println(rate);

				// UNS
				invoiceEdiContent.append("UNS");
				invoiceEdiContent.append("+S'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// CNT
				invoiceEdiContent.append("CNT");
				invoiceEdiContent.append("+2:" + lineIndex + "'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// MOA
				invoiceEdiContent.append("MOA");
				invoiceEdiContent.append("+39:" + invoice.getTotal() + ":USD'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				if (!invoice.getCurrency().equals("USD")) {
					// MOA
					invoiceEdiContent.append("MOA");
					invoiceEdiContent.append("+14:" + truncateDecimal(Math.round((invoice.getAmttotal()) * 100.0) / 100.0, 2) + ":" + invoice.getCurrency() + "'");
					invoiceEdiContent.append("\n");
					segmentCount++;
				}

				// RFF
				invoiceEdiContent.append("RFF");
				invoiceEdiContent.append("+FO:" + invoice.getExchangeRate() + "'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - EXCHANGE RATE
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+134:" + invoice.getSailingdate() + ":102'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				segmentCount++;
				// UNT
				invoiceEdiContent.append("UNT");
				invoiceEdiContent.append("+" + segmentCount);
				invoiceEdiContent.append("+1'");
				invoiceEdiContent.append("\n");
			}
			// UNZ
			invoiceEdiContent.append("UNZ");
			invoiceEdiContent.append("+1");
			invoiceEdiContent.append("+A000001'");
			invoiceEdiContent.append("\n");
			fullPath = writeTextFile(path, invoiceEdiContent.toString(), invoiceNo);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return fullPath;
	}

	@Override
	public synchronized String generateInvoicEdiTextDocumentDyn(InvoiceResultBean resultBean, String path, String pType) {
		StringBuffer invoiceEdiContent = new StringBuffer();
		String fullPath = "";
		try {
			String pattern = "yyMMdd";
			String pattern1 = "yyyyMMdd";
			String patternTime = "HHmm";
			Calendar c = Calendar.getInstance();
			c.add(Calendar.DATE, 10);
			SimpleDateFormat format = new SimpleDateFormat(pattern);
			String date = format.format(new Date());
			format = new SimpleDateFormat(patternTime);
			String time = format.format(new Date());
			format = new SimpleDateFormat(pattern1);
			String fulldate = format.format(new Date());
			String dueDate = format.format(c.getTime());
			String invoiceNo = "";

			// UNB
			invoiceEdiContent.append("UNB");
			invoiceEdiContent.append("+UNOA:1");
			invoiceEdiContent.append("+SGSSFF01");
			if (pType.equals("LOTTE-SIN")) {
				invoiceEdiContent.append("+LOTTE");
			}
			invoiceEdiContent.append("+" + date + ":" + time);
			invoiceEdiContent.append("+A000001'");
			invoiceEdiContent.append("\n");

			for (Invoice invoice : resultBean.getInvoiceList()) {
				invoiceNo = invoice.getInvoiceNo();
				int segmentCount = 0;
				String firstBound = "";
				String secondBound = "";
				String seq = "";
				String[] voyageSeq = (invoice.getVoyage() + checkNullValue(invoice.getSchLeg())).split("-");
				if (voyageSeq.length > 0) {
					firstBound = voyageSeq[0] + "-";
					if (firstBound.length() == 0) {
						firstBound = "   ";
					} else if (firstBound.length() == 1) {
						firstBound = firstBound + "  ";
					} else if (firstBound.length() == 2) {
						firstBound = firstBound + " ";
					} else if (firstBound.length() > 3) {
						firstBound = firstBound.substring(0, 3);
					}
				}
				if (firstBound.length() == 0) {
					firstBound = "   ";
				}
				if (voyageSeq.length > 1) {
					seq = voyageSeq[1];
					if (seq.length() == 0) {
						seq = "        ";
					} else if (seq.length() == 1) {
						seq = seq + "       ";
					} else if (seq.length() == 2) {
						seq = seq + "      ";
					} else if (seq.length() == 3) {
						seq = seq + "     ";
					} else if (seq.length() == 4) {
						seq = seq + "    ";
					} else if (seq.length() == 5) {
						seq = seq + "   ";
					} else if (seq.length() == 6) {
						seq = seq + "  ";
					} else if (seq.length() == 7) {
						seq = seq + " ";
					} else if (seq.length() > 8) {
						seq = seq.substring(0, 8);
					}
				}
				if (seq.length() == 0) {
					seq = "        ";
				}
				if (voyageSeq.length > 2) {
					secondBound = "-" + voyageSeq[2];
					if (secondBound.length() == 0) {
						secondBound = "   ";
					} else if (secondBound.length() == 1) {
						secondBound = secondBound + "  ";
					} else if (secondBound.length() == 2) {
						secondBound = secondBound + " ";
					} else if (secondBound.length() > 3) {
						secondBound = secondBound.substring(0, 3);
					}
				}
				if (secondBound.length() == 0) {
					secondBound = "   ";
				}
				// UNH
				invoiceEdiContent.append("UNH");
				invoiceEdiContent.append("+00001");
				invoiceEdiContent.append("+INVOIC:D:00A:UN:SG'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// BGM
				invoiceEdiContent.append("BGM");
				invoiceEdiContent.append("+380");
				invoiceEdiContent.append("+" + checkNullValue(invoice.getInvoiceNo()));
				invoiceEdiContent.append("+9");
				invoiceEdiContent.append("+AB'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - Document Issued
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+182:" + fulldate + time + ":203'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - Invoice Date/Time
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+3:" + checkNullValue(invoice.getInvoiceDate()) + ":102'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - Invoice Due Date/Time
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+265:" + checkNullValue(dueDate) + ":102'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				if (invoice.getWoNo() == null) {
					invoice.setWoNo("");
				}
				// RFF(Reference)
				// invoiceEdiContent.append("RFF");
				//// invoiceEdiContent.append("+JB:" + invoice.getWoNo() + "'");
				// invoiceEdiContent.append("+JB:'");
				// invoiceEdiContent.append("\n");
				// segmentCount++;

				// DTM - Document Received
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+310:" + fulldate + ":102'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// NAD - Name and Address
				invoiceEdiContent.append("NAD");
				invoiceEdiContent.append("+CA");
				invoiceEdiContent.append("+AEDBKG02");
				invoiceEdiContent.append("+SSF SHIPPING'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				if (invoice.getCustomerName() != null && invoice.getCustomerName().length() > 17) {
					invoice.setCustomerName(invoice.getCustomerName().substring(0, 17));
				}

				if (invoice.getDeptName() != null && invoice.getDeptName().length() > 35) {
					invoice.setDeptName(invoice.getDeptName().substring(0, 35));
				}

				// CTA
				// invoiceEdiContent.append("CTA");
				// invoiceEdiContent.append("+AC");
				// invoiceEdiContent.append("+" + invoice.getCustomerName());
				// invoiceEdiContent.append("+" + invoice.getDeptName() + "'");
				// invoiceEdiContent.append("\n");
				// segmentCount++;

				// COM
				// invoiceEdiContent.append("COM");
				// invoiceEdiContent.append("+" + invoice.getEmail() + ":EM'");
				// invoiceEdiContent.append("\n");
				// segmentCount++;

				if (invoice.getVessel() != null && invoice.getVessel().length() > 35) {
					invoice.setVessel(invoice.getVessel().substring(0, 35));
				}
				// TDT (Details of Transport)
				invoiceEdiContent.append("TDT");
				invoiceEdiContent.append("+20");
				invoiceEdiContent.append("+" + firstBound + seq + secondBound);
				invoiceEdiContent.append("+F");
				invoiceEdiContent.append("+");
				invoiceEdiContent.append("+AEDBKG02");
				invoiceEdiContent.append("+");
				invoiceEdiContent.append("+");
				invoiceEdiContent.append("+CSG010:ZZZ::" + invoice.getVessel() + "'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// POL
				invoiceEdiContent.append("LOC");
				invoiceEdiContent.append("+9");
				invoiceEdiContent.append("+" + invoice.getPol() + ":139::" + invoice.getPolName() + "+" + invoice.getPolId() + "+72'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - POL LOADING DATE
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+186:" + invoice.getSailingdate() + ":102'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// POD
				invoiceEdiContent.append("LOC");
				invoiceEdiContent.append("+12");
				invoiceEdiContent.append("+" + invoice.getPod() + ":139::" + invoice.getPodName() + "+" + invoice.getPodId() + "+72'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				if (invoice.getDischargeDate() != null && !invoice.getDischargeDate().isEmpty()) {
					// DTM - DISCHARGE DATE
					invoiceEdiContent.append("DTM");
					invoiceEdiContent.append("+178:" + invoice.getDischargeDate() + ":102'");
					invoiceEdiContent.append("\n");
					segmentCount++;
				}
				int lineIndex = 0;
				double rate = 0;
				if (invoice.getContainerDetails() != null) {
					for (Invoice container : invoice.getContainerDetails()) {
						String contType = "";
						if (container.getDcimco() != null && !container.getDcimco().isEmpty()) {
							contType = "DG";
						} else if (container.getDc() != null && !container.getDc().isEmpty()) {
							contType = "DC";
						} else if (container.getOog() != null && !container.getOog().isEmpty()) {
							contType = "DC";
						} else if (container.getMt() != null && !container.getMt().isEmpty()) {
							contType = "DC";
						} else if (container.getImco() != null && !container.getImco().isEmpty()) {
							contType = "DG";
						} else if (container.getRf() != null && !container.getRf().isEmpty()) {
							contType = "RF";
						}
						// LIN
						invoiceEdiContent.append("LIN");
						invoiceEdiContent.append("+" + (lineIndex + 1) + "'");
						invoiceEdiContent.append("\n");
						segmentCount++;

						if (invoice.getContainerNo() != null && invoice.getContainerNo().length() > 17) {
							invoice.setContainerNo(invoice.getContainerNo().substring(0, 17));
						}
						// EQD
						container.setContainerNo(container.getContainerNo().replace(" ", ""));
						invoiceEdiContent.append("EQD");
						invoiceEdiContent.append("+CN");
						invoiceEdiContent.append("+" + container.getContainerNo());
						invoiceEdiContent.append("+" + contType + container.getConSize());
						invoiceEdiContent.append("+");
						invoiceEdiContent.append("+");
						invoiceEdiContent.append("+" + container.getConType1() + "'");
						invoiceEdiContent.append("\n");

						if (container.getConChargesList() != null) {
							for (Invoice charges : container.getConChargesList()) {
								// PRI
								invoiceEdiContent.append("PRI");
								invoiceEdiContent.append("+" + charges.getCurType() + ":" + charges.getRate() + "::CON" + "::" + "USD'");
								invoiceEdiContent.append("\n");
								segmentCount++;
								rate += charges.getRate();
							}

							invoiceEdiContent.append("CUX");
							invoiceEdiContent.append("+" + 2 + ":" + invoice.getCurrency());
							invoiceEdiContent.append("+" + 5 + ":" + "USD");
							invoiceEdiContent.append("+" + invoice.getExchangeRate() + "'");
							invoiceEdiContent.append("\n");
						}

						segmentCount++;
						lineIndex++;
					}
				}
				System.out.println(rate);

				// UNS
				invoiceEdiContent.append("UNS");
				invoiceEdiContent.append("+S'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// CNT
				invoiceEdiContent.append("CNT");
				invoiceEdiContent.append("+2:" + lineIndex + "'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// MOA
				invoiceEdiContent.append("MOA");
				invoiceEdiContent.append("+39:" + invoice.getTotal() + ":USD'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				if (!invoice.getCurrency().equals("USD")) {
					// MOA
					invoiceEdiContent.append("MOA");
					invoiceEdiContent.append("+14:" + truncateDecimal(Math.round((invoice.getAmttotal()) * 100.0) / 100.0, 2) + ":" + invoice.getCurrency() + "'");
					invoiceEdiContent.append("\n");
					segmentCount++;
				}

				// RFF
				invoiceEdiContent.append("RFF");
				invoiceEdiContent.append("+FO:" + invoice.getExchangeRate() + "'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				// DTM - EXCHANGE RATE
				invoiceEdiContent.append("DTM");
				invoiceEdiContent.append("+134:" + invoice.getSailingdate() + ":102'");
				invoiceEdiContent.append("\n");
				segmentCount++;

				segmentCount++;
				// UNT
				invoiceEdiContent.append("UNT");
				invoiceEdiContent.append("+" + segmentCount);
				invoiceEdiContent.append("+00001'");
				invoiceEdiContent.append("\n");
			}
			// UNZ
			invoiceEdiContent.append("UNZ");
			invoiceEdiContent.append("+1");
			invoiceEdiContent.append("+A000001'");
			invoiceEdiContent.append("\n");
			fullPath = writeTextFile(path, invoiceEdiContent.toString(), invoiceNo);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return fullPath;
	}

	@Override
	public List<Invoice> getCustomerInvoiceList(String cusAccCode, String invoiceNo) throws CustomException {
		List<Invoice> invoiceList = null;
		try {
			invoiceList = invoicedao.getCustomerInvoiceList(cusAccCode, invoiceNo);
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return invoiceList;
	}

	private static String writeTextFile(String path, String content, String invoiceNo) {

		String dateTimePattern = "ddMMyyyyHHmmss";
		SimpleDateFormat format = null;
		format = new SimpleDateFormat(dateTimePattern);
		String datetime = format.format(new Date());

		String fileName = "HMMInvoiceEdi_" + invoiceNo + "_" + datetime + ".txt";

		String filePath = path + "/" + fileName;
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
	public boolean exportExcel(String sFilePath, InvoiceBean trialBalanceBean) throws Exception {
		String Formcode = "F0011";
		String Exporttype=".xls";
		String ExportName="InvoiceReport";
		List<InvoiceBean> lTrialBalanceList = invoicedao.searchInvoiceDtl(trialBalanceBean);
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

			HSSFCellStyle my_style11 = workbook.createCellStyle();
			my_style11.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style11.setAlignment(my_style.ALIGN_LEFT);
			my_style11.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style11.setFillPattern(my_style.SOLID_FOREGROUND);

			HSSFFont font11 = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight((short) Font.BOLD);
			font.setFontHeightInPoints((short) 15);

			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Invoice Report");

			// set main header
			setExcelMainHeader(excelSheet, my_style, 0);

			// set header
			setExcelHeader(excelSheet, my_style1, 0);

			// set Data
			setExcelRows(excelSheet, lTrialBalanceList, my_style1, my_style2, my_style3, my_style11, 0);

			for (int i = 0; i < 18; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	@Override
	public boolean exportExcel685(String sFilePath, InvoiceBean trialBalanceBean) throws Exception {

		List<InvoiceBean> lTrialBalanceList = invoicedao.searchInvoiceDtl685(trialBalanceBean);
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
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));

			HSSFCellStyle my_style11 = workbook.createCellStyle();
			my_style11.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style11.setAlignment(my_style.ALIGN_LEFT);
			my_style11.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style11.setFillPattern(my_style.SOLID_FOREGROUND);

			HSSFFont font11 = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight((short) Font.BOLD);
			font.setFontHeightInPoints((short) 15);

			System.out.println("invoice report excel start" + new Date());
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Invoice Report");

			// set main header
			setExcelMainHeader(excelSheet, my_style, 1);

			// set header
			setExcelHeader(excelSheet, my_style1, 1);

			// set Data
			setExcelRows(excelSheet, lTrialBalanceList, my_style1, my_style2, my_style3, my_style11, 1);

			for (int i = 0; i < 16; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			String sFileUrl = writeExcel(workbook, sFilePath);
			System.out.println("invoice report excel end" + new Date());
		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}

		return true;
	}

	public void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle my_style, int flag) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		if (flag == 1) {
			if (userDetails.getCompanyCode().equalsIgnoreCase("C0029")) {
				Row row = excelSheet.createRow((short) 0);
				excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 19));
				Cell cell = row.createCell((short) 0);
				cell.setCellValue("Invoice Report");
				cell.setCellStyle(my_style);
			}
			else{
				Row row = excelSheet.createRow((short) 0);
				excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 34));
				Cell cell = row.createCell((short) 0);
				cell.setCellValue("Invoice Report");
				cell.setCellStyle(my_style);
			}
		} else {
			if (userDetails.getCompanyCode().equalsIgnoreCase("C0029")) {
				Row row = excelSheet.createRow((short) 0);
				excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 19));
				Cell cell = row.createCell((short) 0);
				cell.setCellValue("Invoice Report");
				cell.setCellStyle(my_style);
			}
			else{
				Row row = excelSheet.createRow((short) 0);
				excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 17));
				Cell cell = row.createCell((short) 0);
				cell.setCellValue("Invoice Report");
				cell.setCellStyle(my_style);
			}
		}

	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1, int flag) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		try {
			int i = 0;
			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(i++);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Invoice No.");

			Cell cell1 = row.createCell(i++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("BL No.");

			Cell cell2 = row.createCell(i++);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Quotation");

			Cell cell3 = row.createCell(i++);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Invoice Date");

			Cell cell4 = row.createCell(i++);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Vessel");

			Cell cell5 = row.createCell(i++);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Voyage");

			Cell cell6 = row.createCell(i++);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Pol");

			Cell cell7 = row.createCell(i++);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Pod");

			Cell cell8 = row.createCell(i++);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Customer");

			Cell cell9 = row.createCell(i++);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Payer");

			Cell cell10 = row.createCell(i++);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Inv");

			Cell cell11 = row.createCell(i++);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Slt");

			Cell cell12 = row.createCell(i++);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Wo No");

			Cell cell13 = row.createCell(i++);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("Shipment");

			Cell cell20 = row.createCell(i++);
			cell20.setCellStyle(my_style1);
			cell20.setCellValue("Currency");

			Cell cell21 = row.createCell(i++);
			cell21.setCellStyle(my_style1);
			cell21.setCellValue("Exchange Rate");

			Cell cell22 = row.createCell(i++);
			cell22.setCellStyle(my_style1);
			cell22.setCellValue("TC Amount");

			if (flag == 1) {
				Cell cell14 = row.createCell(i++);
				cell14.setCellStyle(my_style1);
				cell14.setCellValue("M20");

				Cell cell15 = row.createCell(i++);
				cell15.setCellStyle(my_style1);
				cell15.setCellValue("M40");

				Cell cell16 = row.createCell(i++);
				cell16.setCellStyle(my_style1);
				cell16.setCellValue("M45");

				Cell cell17 = row.createCell(i++);
				cell17.setCellStyle(my_style1);
				cell17.setCellValue("D20");

				Cell cell18 = row.createCell(i++);
				cell18.setCellStyle(my_style1);
				cell18.setCellValue("D40");

				Cell cell19 = row.createCell(i++);
				cell19.setCellStyle(my_style1);
				cell19.setCellValue("D45");

				cell13 = row.createCell(i++);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("R20");

				cell13 = row.createCell(i++);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("R40");

				cell13 = row.createCell(i++);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("OOG20");

				cell13 = row.createCell(i++);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("OOG40");

				cell13 = row.createCell(i++);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("Container Status");
			}

			if (userDetails.getCompanyCode().equalsIgnoreCase("C0029")) {

				Cell cell121 = row.createCell(i++);
				cell121.setCellStyle(my_style1);
				cell121.setCellValue("Amount USD");

				Cell cell1211 = row.createCell(i++);
				cell1211.setCellStyle(my_style1);
				cell1211.setCellValue("Amount MYR");

				Cell cell12112 = row.createCell(i++);
				cell12112.setCellStyle(my_style1);
				cell12112.setCellValue("GMIN INV No");

			} else {
				if (flag == 1) {
					cell13 = row.createCell(i++);
					cell13.setCellStyle(my_style1);
					cell13.setCellValue("Rate");

					cell13 = row.createCell(i++);
					cell13.setCellStyle(my_style1);
					cell13.setCellValue("OF");

					cell13 = row.createCell(i++);
					cell13.setCellStyle(my_style1);
					cell13.setCellValue("Reefer Surcharge");

					cell13 = row.createCell(i++);
					cell13.setCellStyle(my_style1);
					cell13.setCellValue("Imco Surcharge");

					cell13 = row.createCell(i++);
					cell13.setCellStyle(my_style1);
					cell13.setCellValue("EWRI");

					cell13 = row.createCell(i++);
					cell13.setCellStyle(my_style1);
					cell13.setCellValue("LSS");
				}

				cell13 = row.createCell(i++);
				cell13.setCellStyle(my_style1);
				cell13.setCellValue("Amount USD");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, List<InvoiceBean> lTrialBalanceList, HSSFCellStyle my_style1, 
			HSSFCellStyle my_style2, HSSFCellStyle my_style3,HSSFCellStyle my_style11,int flag) {
		int record = 3, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;
		double dTotalDebitAmt = 0.0, dTotalCreditAmt = 0.0;
		double totalusd = 0.00, totalmyr = 0.00;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			System.out.println(new Date() + "invoice report list size " + lTrialBalanceList.size());
			for (InvoiceBean objTrialBalanceBean : lTrialBalanceList) {

				System.out.println(new Date() + "Invoice report Row data generation " + record);
				int colcnt = 0;

				DecimalFormat df = new DecimalFormat("#,#####0.00");

				Row row = excelSheet.createRow((short) record++);
				row.setHeight((short) 350);

				Cell cell0 = row.createCell(colcnt++);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(checkNullValue(objTrialBalanceBean.getInvoiceNo()));

				if(objTrialBalanceBean.getOtherbl() != null && objTrialBalanceBean.getOtherbl() != "") {
					Cell cell1 = row.createCell(colcnt++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(checkNullValue(objTrialBalanceBean.getBlno()+","+objTrialBalanceBean.getOtherbl()));
					
				}else {
				Cell cell1 = row.createCell(colcnt++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(objTrialBalanceBean.getBlno()));
				}

				Cell cell2 = row.createCell(colcnt++);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(objTrialBalanceBean.getQuotationNo()));

				Cell cell3 = row.createCell(colcnt++);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(checkNullValue(objTrialBalanceBean.getInvoiceDate()));

				Cell cell4 = row.createCell(colcnt++);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(checkNullValue(objTrialBalanceBean.getVessel()));

				Cell cell5 = row.createCell(colcnt++);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(checkNullValue(objTrialBalanceBean.getVoyage()));

				Cell cell6 = row.createCell(colcnt++);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(checkNullValue(objTrialBalanceBean.getPol()));

				Cell cell7 = row.createCell(colcnt++);
				cell7.setCellStyle(my_style2);
				cell7.setCellValue(checkNullValue(objTrialBalanceBean.getPod()));

				Cell cell8 = row.createCell(colcnt++);
				cell8.setCellStyle(my_style2);
				cell8.setCellValue(checkNullValue(objTrialBalanceBean.getCustomer()));

				Cell cell9 = row.createCell(colcnt++);
				cell9.setCellStyle(my_style2);
				cell9.setCellValue(checkNullValue(objTrialBalanceBean.getPayerName()));

				Cell cell10 = row.createCell(colcnt++);
				cell10.setCellStyle(my_style2);
				cell10.setCellValue(checkNullValue(objTrialBalanceBean.getFlsCont()));

				Cell cell11 = row.createCell(colcnt++);
				cell11.setCellStyle(my_style2);
				cell11.setCellValue(checkNullValue(objTrialBalanceBean.getSlotCont()));

				Cell cell12 = row.createCell(colcnt++);
				cell12.setCellStyle(my_style2);
				cell12.setCellValue(checkNullValue(objTrialBalanceBean.getWoNo()));

				Cell cell13 = row.createCell(colcnt++);
				cell13.setCellStyle(my_style2);
				cell13.setCellValue(checkNullValue(objTrialBalanceBean.getLdShipment()));

				Cell cell20 = row.createCell(colcnt++);
				cell20.setCellStyle(my_style2);
				cell20.setCellValue(checkNullValue(objTrialBalanceBean.getCurrency()));

				Cell cell21 = row.createCell(colcnt++);
				cell21.setCellStyle(my_style3);
				cell21.setCellValue(df.format(objTrialBalanceBean.getExchangeRate()));

				Cell cell22 = row.createCell(colcnt++);
				cell22.setCellStyle(my_style3);
				cell22.setCellValue(df.format(objTrialBalanceBean.getTotal()));

				if (flag == 1) {

					cell13 = row.createCell(colcnt++);
					cell13.setCellStyle(my_style2);
					cell13.setCellValue(objTrialBalanceBean.getJlm20());

					cell13 = row.createCell(colcnt++);
					cell13.setCellStyle(my_style2);
					cell13.setCellValue(objTrialBalanceBean.getJlm40());

					cell13 = row.createCell(colcnt++);
					cell13.setCellStyle(my_style2);
					cell13.setCellValue(objTrialBalanceBean.getJlm45());

					cell13 = row.createCell(colcnt++);
					cell13.setCellStyle(my_style2);
					cell13.setCellValue(objTrialBalanceBean.getJld20());

					cell13 = row.createCell(colcnt++);
					cell13.setCellStyle(my_style2);
					cell13.setCellValue(objTrialBalanceBean.getJld40());

					cell13 = row.createCell(colcnt++);
					cell13.setCellStyle(my_style2);
					cell13.setCellValue(objTrialBalanceBean.getJld45());

					cell13 = row.createCell(colcnt++);
					cell13.setCellStyle(my_style2);
					cell13.setCellValue(objTrialBalanceBean.getJlr20());

					cell13 = row.createCell(colcnt++);
					cell13.setCellStyle(my_style2);
					cell13.setCellValue(objTrialBalanceBean.getJlr40());

					cell13 = row.createCell(colcnt++);
					cell13.setCellStyle(my_style2);
					cell13.setCellValue(objTrialBalanceBean.getJloog20());

					cell13 = row.createCell(colcnt++);
					cell13.setCellStyle(my_style2);
					cell13.setCellValue(objTrialBalanceBean.getJloog40());

					cell13 = row.createCell(colcnt++);
					cell13.setCellStyle(my_style2);
					cell13.setCellValue(objTrialBalanceBean.getContainerStatus());
				}

				if (userDetails.getCompanyCode().equalsIgnoreCase("C0029")) {
					if (objTrialBalanceBean.getCurrency().equals("MYR")) {
						Cell cell121 = row.createCell(colcnt++);
						cell121.setCellStyle(my_style2);
						cell121.setCellValue(objTrialBalanceBean.getUsdamount());
						totalusd = totalusd + objTrialBalanceBean.getUsdamount();
					} else {
						Cell cell121 = row.createCell(colcnt++);
						cell121.setCellStyle(my_style2);
						cell121.setCellValue(0);
						totalusd = totalusd + 0;
					}
					Cell cell1211 = row.createCell(colcnt++);
					cell1211.setCellStyle(my_style2);
					cell1211.setCellValue(objTrialBalanceBean.getMyramount());
					totalmyr = totalmyr + objTrialBalanceBean.getMyramount();

					Cell cell12112 = row.createCell(colcnt++);
					cell12112.setCellStyle(my_style2);
					cell12112.setCellValue(checkNullValue(objTrialBalanceBean.getRef_no()));
				} else {
					if (flag == 1) {

						cell13 = row.createCell(colcnt++);
						cell13.setCellStyle(my_style1);
						cell13.setCellValue(objTrialBalanceBean.getOfrate());

						cell13 = row.createCell(colcnt++);
						cell13.setCellStyle(my_style1);
						cell13.setCellValue(objTrialBalanceBean.getOfamt());

						Cell cell14 = row.createCell(colcnt++);
						cell14.setCellStyle(my_style1);
						cell14.setCellValue(objTrialBalanceBean.getReefer() + "");

						Cell cell15 = row.createCell(colcnt++);
						cell15.setCellStyle(my_style1);
						cell15.setCellValue(objTrialBalanceBean.getImco());

						Cell cell16 = row.createCell(colcnt++);
						cell16.setCellStyle(my_style1);
						cell16.setCellValue(objTrialBalanceBean.getEwri());

						Cell cell17 = row.createCell(colcnt++);
						cell17.setCellStyle(my_style1);
						cell17.setCellValue(objTrialBalanceBean.getLss());
					}
					Cell cell121 = row.createCell(colcnt++);
					cell121.setCellStyle(my_style2);
					cell121.setCellValue(objTrialBalanceBean.getUsdamount());
					totalusd = totalusd + objTrialBalanceBean.getUsdamount();
				}

			}
			// Create total row
			if (userDetails.getCompanyCode().equalsIgnoreCase("C0029")) {
				Row rowTotal = excelSheet.createRow(record++);
				rowTotal.setHeight((short) 350);
				Cell cell00 = rowTotal.createCell(0);
				cell00.setCellStyle(my_style1);

				Cell cell001 = rowTotal.createCell(1);
				cell001.setCellStyle(my_style1);

				Cell cell002 = rowTotal.createCell(2);
				cell002.setCellStyle(my_style1);

				Cell cell003 = rowTotal.createCell(3);
				cell003.setCellStyle(my_style1);

				Cell cell004 = rowTotal.createCell(4);
				cell004.setCellStyle(my_style1);

				Cell cell005 = rowTotal.createCell(5);
				cell005.setCellStyle(my_style1);

				Cell cell006 = rowTotal.createCell(6);
				cell006.setCellStyle(my_style1);

				Cell cell007 = rowTotal.createCell(7);
				cell007.setCellStyle(my_style1);

				Cell cell008 = rowTotal.createCell(8);
				cell008.setCellStyle(my_style1);

				Cell cell009 = rowTotal.createCell(9);
				cell009.setCellStyle(my_style1);

				Cell cell010 = rowTotal.createCell(10);
				cell010.setCellStyle(my_style1);

				Cell cell011 = rowTotal.createCell(11);
				cell011.setCellStyle(my_style1);

				Cell cell12 = rowTotal.createCell(12);
				cell12.setCellStyle(my_style11);

				Cell cell0 = rowTotal.createCell(13);
				cell0.setCellStyle(my_style11);
				cell0.setCellValue("Total");

				Cell cellusd = rowTotal.createCell(14);
				cellusd.setCellStyle(my_style11);
				cellusd.setCellValue(totalusd);

				Cell cellmyr = rowTotal.createCell(15);
				cellmyr.setCellStyle(my_style11);
				cellmyr.setCellValue(totalmyr);

				Cell cell0111 = rowTotal.createCell(16);
				cell0111.setCellStyle(my_style1);

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/InvoiceReport.xls";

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
			url = path + "/InvoiceReport.xls";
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
	public void GeneratedHTMLFormat(String invoiceNo, String comploc, String selectedDropDown, Email email, int seq) {
		try {

			BillOfLadingBean billofLading = new BillOfLadingBean();
			boolean bl_realted_flag = false;
			// String path = "C:/Users/Reegan Durai/Desktop/Invoices/";
			// String path = "/root/MARSA1/MARSA1/MARSALINER/GeneratedFiles/invoice/";
			String path = ConfigurationProps.invoiceFilesPath;

			ArrayList searchList = new ArrayList();
			ArrayList contr_slotmsg_list = new ArrayList();
			Invoice invoice = printInvoice(invoiceNo, comploc, selectedDropDown);
			InvoiceIssuerProfile issuerProfile = getInvoiceIssuerProfile(invoiceNo);

			searchList = (ArrayList) printInvoiceList(invoiceNo, "");
			List<InvoiceServiceTAX> invtaxList = invoicedao.printInvoicetaxList(invoiceNo);

			// by harha
			String payer_For_India_Bank_Details = checkPayerForIndiaBankDetails(invoiceNo);
			invoice.setPaymentCenter(payer_For_India_Bank_Details);
			System.out.println("payer_For_India_Bank_Detailshtml=" + payer_For_India_Bank_Details);
			// end

			bl_realted_flag = checkbLRelated_payer(invoice.getCustomer().trim());
			if (bl_realted_flag) {
			}

			billofLading = invoicedao.viewBL(invoice, "BL");
			List<Invoice> list = new ArrayList<>();
			// List<Invoice>
			contr_slotmsg_list = (ArrayList) invoicedao.slotmessagedtlList(invoice, list);

			try {

				String imagePath = "https://www.marsaocean.com/images/logo.png";
			//	String imagePath ="E:/GLOBAL_FEEDER/MARSALINER/webapp/MARSALINER/img/ParagonLogo.png";
				path = path + invoice.getVoyage() + "/" + invoice.getAgentShortName().trim() + "/";

				File fc = new File(path);
				if (fc.exists()) {

				} else {
					fc.mkdirs();
				}

				// Create the Buffered Writer object to write to a file called
				// filename.txt
				StringBuffer str = new StringBuffer();
				StringBuffer strBL = new StringBuffer();
				StringBuffer strcont = new StringBuffer();
				StringBuffer strUSD = new StringBuffer();
				str.append("<html>");
				str.append("<head>");
				str.append("<meta http-equiv='Content-Type' content='text/html; charset=iso-8859-1'>");

				str.append("<style> .normal {  font-family: Arial, Helvetica, sans-serif; font-size: 8pt; font-style: normal; font-weight: normal; color: #000000; text-decoration: none} ");
				str.append(".bold {  font-family: Arial, Helvetica, sans-serif; font-size: 8pt; font-style: normal; font-weight: bold ; color: #000000; text-decoration: none;padding-left:6px; }");
				str.append(".blterms {font-family:Bookman OLD style;font-size: 5px;font-weight: bold;font: normal;font-style: normal;text-align: justify;width: 30%;}.blprint {vertical-align: top;font-family: verdana;font-size: 11px;font-weight: bold;}");
				str.append(".blprint1 {font-family: verdana;font-size: 10px;line-height: 1.5;text-align: justify;}");
				str.append("</style>");

				str.append("</head>");
				str.append("<body marginheight='0' marginwidth='0' topmargin='0' leftmargin='0'>");
				str.append("<TABLE align='center' border='0' cellPadding='0' cellSpacing='0' width='95%'>");
				str.append("<TR>");
				str.append("<td><br>");
				str.append("<br>");
				str.append("<table border='0' width='100%' cellpadding='0' cellspacing='0'  align=center><tr><td>");
				// //by harsha
				/*
				 * if ("C0001".equals(payer_For_India_Bank_Details)) {
				 * str.append("<img src='" + imagePath +
				 * "/img/gfs_logo_new.jpg'>"); } // //end else
				 */if ("DUBAI".equals(invoice.getLocationName())) {
					str.append("<img src='" + imagePath + "'>");
					 //str.append("<img src='E:/GLOBAL_FEEDER/MARSALINER/webapp/MARSALINER/img/marsalogo.png'>"); 
				} else if ("MUMBAI".equals(invoice.getLocationName())) {
					str.append("<img src='" + imagePath + "'>");
				} else if ("SINGAPORE".equals(invoice.getLocationName())) {
					str.append("<img src='" + imagePath + "'>");
				} else if ("AMERICA".equals(invoice.getLocationName())) {
					str.append("<img src='" + imagePath + "'>");
				}
				str.append("</td></tr>");
				if ("C0003".equals(invoice.getLocationId()) && !"C0004".equals(invoice.getLocationName())) {
					str.append("<tr><td>");
					str.append("GST regn NO : ");
					str.append("</td></tr>");
				} else if ("C0003".equals(invoice.getLocationId()) && "C0004".equals(invoice.getLocationName())) {
					str.append("<tr><td>");
					str.append(" GST regn NO : ");
					str.append("</td></tr>");
				} else if ("C0004".equals(invoice.getLocationId())) {
					str.append("<tr><td>");
					str.append(" GST regn NO : ");
					str.append("</td></tr>");
				} else if ("C0001".equals(invoice.getLocationId())) {
					str.append("<tr><td>");
					str.append(" VAT Reg. No. : " + issuerProfile.getTaxRegistrationNo());
					str.append("</td></tr>");
				} else {
					str.append("");
				}
				if (invoice.getInvoiceno() != "" && invoice.getInvoiceno() != null && (invoice.getInvoiceno().contains("SSI"))) {
					str.append("<tr><td>");
					str.append(" GST Reg. No.: ");
					str.append("</td></tr>");
				}

				str.append("</table><br>");
				str.append("<TABLE align='center' border='0' cellPadding='0' cellSpacing='0' width='100%'>");

				str.append("<tr style='border: 0px'>");
				str.append("<td style='border: 0px'>");

				if ("C0003".equals(invoice.getLocationId())) {
					str.append("<font face= 'arial' size='4'><b>TAX INVOICE</b></font>");
				} else if ("C0004".equals(invoice.getLocationId())) {
					str.append("<font face= 'arial' size='4'><b>TAX INVOICE</b></font>");
				} else if ("C0001".equals(invoice.getLocationId())) {
					str.append("<font face= 'arial' size='4'><b>TAX INVOICE</b></font>");
				} else {
					str.append("<font face= 'arial' size='4'><b>INVOICE</b></font>");
				}

				str.append("</td>");
				str.append("</tr>");

				str.append("<tr>");
				str.append("<td style='border: 0px'>");
				str.append("&nbsp;");
				str.append("</td>");
				str.append("</tr>");

				str.append("<TR style='border: 0px'>");
				str.append("<TD width='24%'>");
				str.append("<TABLE align='left' border='1' cellPadding='2' cellSpacing='0' width=100%>");
				str.append("<TR>");

				str.append("<TD align=left><span class='normal'><b>");
				if ("Y".equalsIgnoreCase(invoice.getCoBeanFlag())) {
					str.append(invoice.getCoBean());
					str.append("<br>");
				}
				str.append(invoice.getAgent());
				str.append("<br>");

				str.append(invoice.getAddress1());
				str.append("<br>");

				str.append(invoice.getAddress2());
				str.append("<br>");
				/*
				 * if (!"".equals(invoice.getAddress3()) &&
				 * invoice.getAddress3() != null) {
				 * 
				 * str.append(invoice.getAddress3()); }
				 */
				str.append("<br>");
				str.append("Tel No :");
				str.append(invoice.getOfficeTelephone());
				str.append("<br>");
				str.append("");
				str.append("");
				str.append("<br>");
				str.append("</b></span>");
				str.append("<span class='normal'><b>Shipment Terms : </b></span>");
				if (!CommonUtil.returnEmptyForNull(billofLading.getShipment()).isEmpty()) {
					str.append("<span class=normal><b>" + billofLading.getShipment() + "</b></span>");
				} else {
					str.append("<span class=normal ><b>FI/FO</b></span>");
				}

				if ("Y".equalsIgnoreCase(invoice.getVatTax())) {
					str.append("<br><span class=normal><b> &nbsp;VAT Reg. No.&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; </b></span>");
					str.append("<span class=normal><b>   :  </b></span>");
					str.append(invoice.getTaxNo());
					str.append("</span>");
				}

				if (!CommonUtil.returnEmptyForNull(billofLading.getCreditDays()).isEmpty()) {
					str.append("<br>");
					str.append("<span class=normal ><b>Bussiness Terms : </b></span>");
					if ("SINGAPORE".equals(invoice.getLocationName())) {
						str.append("<span class=normal><b> </b></span>");
					} else {
						str.append("<span class=normal><b>" + billofLading.getCreditDays() + "</b></span>");
					}

				}
				str.append("</td>");

				str.append("</tr>");
				str.append("</table>");
				str.append("</td>");

				str.append("<TD width='2%' style='border: 0px'>&nbsp;</td>");

				str.append("<TD width='24%' height='100%'>");
				str.append("<TABLE align='left' border='1' cellPadding='2' cellSpacing='0' width='100%' height='100%'>");
				str.append("<TR>");
				str.append("<TD align='left' height='100%'>");
				str.append("<Table width='100%' border='0' cellspacing='0' cellpadding='0' height='100%'>");

				// Code added for LPO on 26.6.15
				if ("Y".equalsIgnoreCase(invoice.getLpoFlag())) {
					str.append("<tr>");
					str.append("<td width=25% align=left><span class=bold>LPO No</span></td>");
					str.append("<td><span class=bold>:&nbsp;&nbsp;");
					str.append(invoice.getLpo());

					str.append("</span></td>");
					str.append("</tr>");
				}
				// End

				// 23-12-2016
				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>Customer</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(invoice.getCustomer());
				str.append("</span></td>");
				str.append("</tr>");

				/*
				 * if("Y".equalsIgnoreCase(invoice.getVatTax())){
				 * str.append("<tr>"); str.append(
				 * "<td width=25% align=left><span class=bold>VAT Reg No.</span></td>"
				 * ); str.append("<td><span class=bold>:&nbsp;&nbsp;");
				 * str.append(invoice.getTaxNo()); str.append("</span></td>");
				 * str.append("</tr>"); }
				 */

				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>Inv. No</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(invoice.getInvoiceno());
				str.append("</span></td>");
				str.append("</tr>");
				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>Inv. Date</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(invoice.getInvoiceDate());
				str.append("</span></td>");
				str.append("</tr>");
				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>Vessel</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(invoice.getVessel());
				str.append("</span></td>");
				str.append("</tr>");
				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>Voyage</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(invoice.getVoyage());
				str.append("</span></td>");
				str.append("</tr>");

				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>POL</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(CommonUtil.returnEmptyForNull(invoice.getPol()));
				str.append("</span></td>");
				str.append("</tr>");
				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>POD</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(CommonUtil.returnEmptyForNull(invoice.getPod()));
				str.append("</span></td>");
				str.append("</tr>");
				if (invoice.getFpod() != null && !invoice.getFpod().isEmpty() && !invoice.getFpod().equals(invoice.getPod())) {
					str.append("<tr>");
					str.append("<td width=25% align=left><span class=bold>FPOD</span></td>");
					str.append("<td><span class=bold>:&nbsp;&nbsp;");
					str.append(CommonUtil.returnEmptyForNull(invoice.getFpod()));
					str.append("</span></td>");
					str.append("</tr>");
				}

				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>Sailing Date</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(invoice.getSailingdate());

				str.append("</span></td>");
				str.append("</tr>");
				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>B/L No</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				if (invoice.getOtherbl() !=null && !invoice.getOtherbl().isEmpty()) {
					str.append(invoice.getBlno()+","+invoice.getOtherbl());
				}else {
					str.append(invoice.getBlno());
				}
				str.append("</span></td>");
				str.append("</tr>");
				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>WO No</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(invoice.getWoNo());
				str.append("</span></td>");
				str.append("</tr>");
				str.append("</table>");
				str.append("</td>");
				str.append("</tr>");
				str.append("</table>");
				str.append("</td>");
				str.append("</tr>");

				str.append("<tr>");
				str.append("<td colspan=3>&nbsp;</td>");
				str.append("</tr>");
				str.append("<tr>");
				str.append("<td colspan=3>");

				str.append("<TABLE align='left' border='1' cellPadding='2' cellSpacing='0' width='100%' height='350'>");
				str.append("<TR>");

				if ("Y".equalsIgnoreCase(invoice.getVatTax())) {
					str.append("<TD width='48%' height='10' valign='top'><span class='normal'><b>Description of Charges</b></span></td>");

					str.append("<TD width='12%' height='10' valign='top'><span class='normal'><b>VAT ( % )</b></span></td>");

					str.append("<TD align='center' width='8%' height='10' valign='top'><span class='normal'><b>VAT Amt - US$</b></span></td>");
					strUSD.append(str.toString());

					str.append("<TD align=center width=8% height=10 valign=top><span class=normal><b>VAT Amt-");
					str.append(invoice.getCurrency());
					str.append("</b></span></td>");

					str.append("<TD align='center' width='12%' height='10' valign='top'><span class='normal'><b>Amount-US$</b></span></td>");
					strUSD.append("<TD align='center' width='12%' height='10' valign='top'><span class='normal'><b>Amount-US$</b></span></td>");

					str.append("<TD align=center width=12% height=10 valign=top><span class=normal><b>Amount-");
					str.append(invoice.getCurrency());
					str.append("</b></span></td>");
				} else {
					str.append("<TD width='70%' height='10' valign='top'><span class='normal'><b>Description of Charges</b></span></td>");

					str.append("<TD align='center' width='15%' height='10' valign='top'><span class='normal'><b>Amount-US$</b></span></td>");
					strUSD.append(str.toString());

					str.append("<TD align=center width=15% height=10 valign=top><span class=normal><b>Amount-");
					str.append(invoice.getCurrency());
					str.append("</b></span></td>");
				}

				str.append("</tr>");
				strUSD.append("</tr>");
				str.append("<tr>");
				strUSD.append("<tr>");

				if ("Y".equalsIgnoreCase(invoice.getVatTax())) {
					if (invtaxList.size() > 0) {
						str.append("<TD align=left width=48% valign=top style='border-bottom: 0'>");
						strUSD.append("<TD align=left width=48% valign=top style='border-bottom: 0'>");
					} else {
						str.append("<TD align=left width=48% valign=top >");
						strUSD.append("<TD align=left width=48% valign=top>");
					}
				} else {
					if (invtaxList.size() > 0) {
						str.append("<TD align=left width=70% valign=top style='border-bottom: 0'>");
						strUSD.append("<TD align=left width=70% valign=top style='border-bottom: 0'>");
					} else {
						str.append("<TD align=left width=70% valign=top >");
						strUSD.append("<TD align=left width=70% valign=top>");
					}
				}

				Iterator it = searchList.iterator();
				while (it.hasNext()) {
					Invoice invoice0 = (Invoice) it.next();

					str.append("<span class=normal>");
					strUSD.append("<span class=normal>");
					String acchead = invoice0.getAccountHead();

					int slno = invoice0.getSlNo();

					String pol = invoice0.getPol();

					if (!"".equals(acchead) && acchead != null) {
						if (slno != 1) {

							str.append("<br><br>");
							strUSD.append("<br><br>");
						} // serial num not empty
						str.append("<B>" + invoice0.getAccountHead() + "</B>");
						strUSD.append("<B>" + invoice0.getAccountHead() + "</B>");

					} // acchead not empty

					if (!"".equals(pol) && pol != null) {
						str.append("&nbsp;<b>" + invoice0.getPol() + " - " + invoice0.getPod() + "</b>");
						strUSD.append("&nbsp;<b>" + invoice0.getPol() + " - " + invoice0.getPod() + "</b>");
					}
					str.append("<br> " + invoice0.getVoyageIdwithhdr());
					str.append("</span>");
					strUSD.append("<br> " + invoice0.getVoyageIdwithhdr());
					strUSD.append("</span>");
				} // while close

				if ("Y".equalsIgnoreCase(invoice.getVatTax())) {

					// //VAT Code ......................
					if (invtaxList.size() > 0) {
						str.append("</td><TD width=12% align=right valign=top style='border-bottom: 0'>");

						strUSD.append("</td><TD width=12% align=right valign=top style='border-bottom: 0'>");

					} else {
						str.append("</td><TD width=12% align=right valign=top>");

						strUSD.append("</td><TD width=12% align=right valign=top>");
					}
					Iterator itvat1 = searchList.iterator();
					while (itvat1.hasNext()) {
						Invoice invoice1 = (Invoice) itvat1.next();
						str.append("<span class=normal>");
						strUSD.append("<span class=normal>");
						String acchead = invoice1.getAccountHead();
						int slno = invoice1.getSlNo();
						String pol = invoice1.getPol();
						if (!"".equals(acchead) && acchead != null) {
							if (slno == 1) {
								str.append("<br>");
								strUSD.append("<br>");
							} // serial num not empty
							if (slno != 1) {
								str.append("<br><br>");
								strUSD.append("<br><br>");
							}
						} // acchead not empty
						str.append(invoice1.getVatPercent() + "%");
						str.append("<br> ");
						str.append("</span>");
						strUSD.append(invoice1.getVatPercent() + "%");
						strUSD.append("<br> ");
						strUSD.append("</span>");
					} // while close

					// VAT USD ...........................

					if (invtaxList.size() > 0) {
						str.append("</td><TD width=8% align=right valign=top style='border-bottom: 0'>");

						strUSD.append("</td><TD width=8% align=right valign=top style='border-bottom: 0'>");

					} else {
						str.append("</td><TD width=8% align=right valign=top>");

						strUSD.append("</td><TD width=8% align=right valign=top>");
					}
					Iterator itvat2 = searchList.iterator();
					while (itvat2.hasNext()) {
						Invoice invoice1 = (Invoice) itvat2.next();
						str.append("<span class=normal>");
						strUSD.append("<span class=normal>");
						String acchead = invoice1.getAccountHead();
						int slno = invoice1.getSlNo();
						String pol = invoice1.getPol();
						if (!"".equals(acchead) && acchead != null) {
							if (slno == 1) {
								str.append("<br>");
								strUSD.append("<br>");
							} // serial num not empty
							if (slno != 1) {
								str.append("<br><br>");
								strUSD.append("<br><br>");
							}
						} // acchead not empty
						str.append(invoice1.getVatUsd());
						str.append("<br> ");
						str.append("</span>");
						strUSD.append(invoice1.getVatUsd());
						strUSD.append("<br> ");
						strUSD.append("</span>");
					} // while close

					// VAT AED ...........................

					if (invtaxList.size() > 0) {
						str.append("</td><TD width=8% align=right valign=top style='border-bottom: 0'>");

					} else {
						str.append("</td><TD width=8% align=right valign=top>");

					}
					Iterator itvat3 = searchList.iterator();
					while (itvat3.hasNext()) {
						Invoice invoice1 = (Invoice) itvat3.next();
						str.append("<span class=normal>");
						String acchead = invoice1.getAccountHead();
						int slno = invoice1.getSlNo();
						String pol = invoice1.getPol();
						if (!"".equals(acchead) && acchead != null) {
							if (slno == 1) {
								str.append("<br>");
							} // serial num not empty
							if (slno != 1) {
								str.append("<br><br>");
							}
						} // acchead not empty
						str.append(invoice1.getVatAed());
						str.append("<br> ");
						str.append("</span>");
					} // while close

					// /Amount USD .............

					if (invtaxList.size() > 0) {
						str.append("</td><TD width=12% align=right valign=top style='border-bottom: 0'>");

						strUSD.append("</td><TD width=12% align=right valign=top style='border-bottom: 0'>");

					} else {
						str.append("</td><TD width=12% align=right valign=top>");

						strUSD.append("</td><TD width=12% align=right valign=top>");
					}
					Iterator its = searchList.iterator();
					while (its.hasNext()) {
						Invoice invoice1 = (Invoice) its.next();
						str.append("<span class=normal>");
						strUSD.append("<span class=normal>");
						String acchead = invoice1.getAccountHead();
						int slno = invoice1.getSlNo();
						String pol = invoice1.getPol();
						if (!"".equals(acchead) && acchead != null) {
							if (slno == 1) {
								str.append("<br>");
								strUSD.append("<br>");
							} // serial num not empty
							if (slno != 1) {
								str.append("<br><br>");
								strUSD.append("<br><br>");
							}
						} // acchead not empty
						str.append(invoice1.getAmountusd());
						str.append("<br> ");
						str.append("</span>");
						strUSD.append(invoice1.getAmountusd());
						strUSD.append("<br> ");
						strUSD.append("</span>");
					} // while close

					// /Amount AED .............

					if (invtaxList.size() > 0) {
						str.append("</td><TD width=12% align=right valign=top style='border-bottom: 0'>");
					} else {
						str.append("</td><TD width=12% align=right valign=top>");
					}

					Iterator it2 = searchList.iterator();
					while (it2.hasNext()) {
						Invoice invoice2 = (Invoice) it2.next();
						str.append("<span class=normal>");

						String acchead = invoice2.getAccountHead();
						int slno = invoice2.getSlNo();
						String pol = invoice2.getPol();
						if (!"".equals(acchead) && acchead != null) {
							if (slno == 1) {
								str.append("<br>");

							} // serial num not empty
							if (slno != 1) {
								str.append("<br><br>");

							}
						} // acchead not empty
						str.append(invoice2.getStrTotalLocal());
						str.append("<br> ");
						str.append("</span>");

					} // while close
					str.append("</td>");
				} else {

					if (invtaxList.size() > 0) {
						str.append("</td><TD width=15% align=right valign=top style='border-bottom: 0'>");

						strUSD.append("</td><TD width=15% align=right valign=top style='border-bottom: 0'>");

					} else {
						str.append("</td><TD width=15% align=right valign=top>");

						strUSD.append("</td><TD width=15% align=right valign=top>");
					}
					Iterator its = searchList.iterator();
					while (its.hasNext()) {
						Invoice invoice1 = (Invoice) its.next();
						str.append("<span class=normal>");
						strUSD.append("<span class=normal>");
						String acchead = invoice1.getAccountHead();
						int slno = invoice1.getSlNo();
						String pol = invoice1.getPol();
						if (!"".equals(acchead) && acchead != null) {
							if (slno == 1) {
								str.append("<br>");
								strUSD.append("<br>");
							} // serial num not empty
							if (slno != 1) {
								str.append("<br><br>");
								strUSD.append("<br><br>");
							}
						} // acchead not empty
						str.append(invoice1.getAmountusd());
						str.append("<br> ");
						str.append("</span>");
						strUSD.append(invoice1.getAmountusd());
						strUSD.append("<br> ");
						strUSD.append("</span>");
					} // while close
					strUSD.append("</td></tr>");
					if (invtaxList.size() > 0) {
						str.append("</td><TD width=15% align=right valign=top style='border-bottom: 0'>");
					} else {
						str.append("</td><TD width=15% align=right valign=top>");
					}

					Iterator it2 = searchList.iterator();
					while (it2.hasNext()) {
						Invoice invoice2 = (Invoice) it2.next();
						str.append("<span class=normal>");

						String acchead = invoice2.getAccountHead();
						int slno = invoice2.getSlNo();
						String pol = invoice2.getPol();
						if (!"".equals(acchead) && acchead != null) {
							if (slno == 1) {
								str.append("<br>");

							} // serial num not empty
							if (slno != 1) {
								str.append("<br><br>");

							}
						} // acchead not empty
						str.append(invoice2.getStrTotalLocal());
						str.append("<br> ");
						str.append("</span>");

					} // while close
					str.append("</td>");
				}

				str.append("</tr>");
				if (invtaxList.size() > 0) {
					str.append("<tr>");
					str.append("<TD align=left width=70% valign=bottom height=30% style='border-top: 0'>");

					strUSD.append("<tr>");
					strUSD.append("<TD align=left width=70% valign=bottom height=30% style='border-top: 0'>");

					Iterator it5 = invtaxList.iterator();
					while (it5.hasNext()) {
						InvoiceServiceTAX invoice0 = (InvoiceServiceTAX) it5.next();

						str.append("<span class=normal> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;");
						strUSD.append("<span class=normal>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;"
										+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;");
						String acchead = invoice0.getInvTaxAC();
						if ("SERVICE TAX PAYABLE".equals(acchead)) {
							str.append("<B>" + acchead + " @12%<br></B>");
							strUSD.append("<B>" + acchead + " @12%<br></B>");
						}
						if ("EDUCATION CESS".equals(acchead)) {
							str.append("<B>" + acchead + " (On Service Tax) @2%<br></B>");
							strUSD.append("<B>" + acchead + " (On Service Tax) @2%<br></B>");
						}

						if ("HIGHER EDUCATION CESS".equals(acchead)) {
							str.append("<B>" + acchead + " (On Service Tax) @1%<br></B>");
							strUSD.append("<B>" + acchead + " (On Service Tax) @1%<br></B>");
						}

					} // acchead not empty

					str.append("</span>");

					strUSD.append("</span>");

					str.append("</td><TD width=15% align=right valign=bottom  height=30% style='border-top: 0'>");

					strUSD.append("</td><TD width=15% align=right valign=bottom  height=30% style='border-top: 0'>");
					Iterator its6 = invtaxList.iterator();
					while (its6.hasNext()) {
						InvoiceServiceTAX invoice1 = (InvoiceServiceTAX) its6.next();
						str.append("<span class=normal>");
						strUSD.append("<span class=normal>");

						str.append(invoice1.getStrinvTaxUSD());
						str.append("<br> ");
						str.append("</span>");
						strUSD.append(invoice1.getStrinvTaxUSD());
						strUSD.append("<br> ");
						strUSD.append("</span>");
					} // while close
					strUSD.append("</td>");

					str.append("</td><TD width=15% align=right valign=bottom  height=30% style='border-top: 0'>");

					Iterator it26 = invtaxList.iterator();
					while (it26.hasNext()) {
						InvoiceServiceTAX invoice2 = (InvoiceServiceTAX) it26.next();
						str.append("<span class=normal>");

						str.append(invoice2.getStrinvTaxLocal());
						str.append("<br> ");
						str.append("</span>");

					} // while close
					str.append("</td>");

					str.append("</tr>");
				}
				str.append("<tr>");
				strUSD.append("<tr>");
				if ("Y".equalsIgnoreCase(invoice.getVatTax())) {
					str.append("<TD align=left width=48% height=10 valign=top><span class=normal><b>Exchange Rate&nbsp;&nbsp;:&nbsp;&nbsp;");
						str.append(invoice.getExchangeRate());
						str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Amount Before VAT</b></span></td>");

						strUSD.append("<TD align=left width=48% height=10 valign=top><span class=normal><b>Exchange Rate&nbsp;&nbsp;:&nbsp;&nbsp;");
						strUSD.append(invoice.getExchangeRate());
						strUSD.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Amount Before VAT</b></span></td>");

						str.append("<TD align=left width=12% height=10 valign=top><span class=normal></td>");
						strUSD.append("<TD align=left width=12% height=10 valign=top><span class=normal><b></td>");

						str.append("<TD width=8% height=10 align=right valign=top><span class=normal><b> </b></span></td>");
						strUSD.append("<TD width=8% height=10 align=right valign=top><span class=normal><b> </b></span></td>");

						str.append("<TD width=8% align=right valign=top><span class=normal><b> </b></span></td>");

						str.append("<TD width=12% height=10 align=right valign=top><span class=normal><b>");
						str.append(String.format("%.2f", Double.parseDouble(invoice.getStrTotalUSD()) - Double.parseDouble(invoice.getStrVatTotalUSD())) + "</b></span></td>");

						strUSD.append("<TD width=12% height=10 align=right valign=top><span class=normal><b>");
						strUSD.append(String.format("%.2f", Double.parseDouble(invoice.getStrTotalUSD()) - Double.parseDouble(invoice.getStrVatTotalUSD())) + "</b></span></td>");

						str.append("<TD width=12% align=right valign=top><span class=normal><b>");
						str.append(String.format("%.2f", (Double.parseDouble(invoice.getStrTotalUSD()) - Double.parseDouble(invoice.getStrVatTotalUSD())) * invoice.getExchangeRate()) + "</b></span></td>");
				} else {
					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>Exchange Rate&nbsp;&nbsp;:&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append(invoice.getExchangeRate());

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Total</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append(invoice.getStrTotalUSD() + "</b></span></td>");

					strUSD.append("Total</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append(invoice.getStrTotalUSD() + "</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append(invoice.getStrTotalAED() + "</b></span></td>");
				}
				str.append("</tr>");
				strUSD.append("</tr>");

				// /For VAT ROW.............

				if ("Y".equalsIgnoreCase(invoice.getVatTax())) {
					str.append("<tr>");
					strUSD.append("<tr>");

					str.append("<TD align=left width=48% height=10 valign=top><span class=normal><b>VAT Amount &nbsp;&nbsp;&nbsp;&nbsp;");

						strUSD.append("<TD align=left width=48% height=10 valign=top><span class=normal><b>VAT Amount &nbsp;&nbsp;&nbsp;&nbsp;");

						str.append("<TD align=left width=12% height=10 valign=top><span class=normal></td>");
						strUSD.append("<TD align=left width=12% height=10 valign=top><span class=normal><b></td>");

						str.append("<TD width=8% height=10 align=right valign=top><span class=normal><b> </b></span></td>");
						strUSD.append("<TD width=8% height=10 align=right valign=top><span class=normal><b> </b></span></td>");

						str.append("<TD width=8% align=right valign=top><span class=normal><b> </b></span></td>");

						str.append("<TD width=12% height=10 align=right valign=top><span class=normal><b>");
						str.append(invoice.getStrVatTotalUSD() + " </b></span></td>");

						strUSD.append("<TD width=12% height=10 align=right valign=top><span class=normal><b>");
						strUSD.append(invoice.getStrVatTotalUSD() + " </b></span></td>");

						str.append("<TD width=12% align=right valign=top><span class=normal><b>");
						str.append(String.format("%.2f", Double.parseDouble(invoice.getStrVatTotalUSD()) * invoice.getExchangeRate()) + " </b></span></td>");

						str.append("</tr>");
						strUSD.append("</tr>");

						str.append("<tr>");
						strUSD.append("<tr>");

						str.append("<TD align=left width=48% height=10 valign=top><span class=normal><b>Net Amount (Total Amount Payable) &nbsp;&nbsp;&nbsp;&nbsp;");

						strUSD.append("<TD align=left width=48% height=10 valign=top><span class=normal><b>Net Amount (Total Amount Payable) &nbsp;&nbsp;&nbsp;&nbsp;");

						str.append("<TD align=left width=12% height=10 valign=top><span class=normal></td>");
						strUSD.append("<TD align=left width=12% height=10 valign=top><span class=normal><b></td>");

						str.append("<TD width=8% height=10 align=right valign=top><span class=normal><b></b></span></td>");
						strUSD.append("<TD width=8% height=10 align=right valign=top><span class=normal><b></b></span></td>");

						str.append("<TD width=8% align=right valign=top><span class=normal><b></b></span></td>");

						str.append("<TD width=12% height=10 align=right valign=top><span class=normal><b>");
						str.append(invoice.getStrTotalUSD() + "</b></span></td>");

						strUSD.append("<TD width=12% height=10 align=right valign=top><span class=normal><b>");
						strUSD.append(invoice.getStrTotalUSD() + "</b></span></td>");

						str.append("<TD width=12% align=right valign=top><span class=normal><b>");
						str.append(invoice.getStrTotalLocalAmount() + "</b></span></td>");

					str.append("</tr>");
				}

				// Sector
				if (invoice.getSector().equals("Y")) {
					// GST
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>*GST Payable@ 6%&nbsp;&nbsp;&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append(((Double.parseDouble(invoice.getStrTotalUSD()) * 6) / 100) + "" + "</b></span></td>");

					strUSD.append("*GST Payable@ 6%</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append(((Double.parseDouble(invoice.getStrTotalUSD()) * 6) / 100) + "" + "</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append(((Double.parseDouble(invoice.getStrTotalAED()) * 6) / 100) + "" + "</b></span></td>");
					str.append("</tr>");

					// Total Amount Payable
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>Total Amount Payable&nbsp;&nbsp;&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append((Double.parseDouble(invoice.getStrTotalUSD()) + ((Double.parseDouble(invoice.getStrTotalUSD()) * 6) / 100)) + "</b></span></td>");

					strUSD.append("Total Amount Payable</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append((Double.parseDouble(invoice.getStrTotalUSD()) + ((Double.parseDouble(invoice.getStrTotalUSD()) * 6) / 100)) + "</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append((Double.parseDouble(invoice.getStrTotalAED()) + ((Double.parseDouble(invoice.getStrTotalAED()) * 6) / 100)) + "</b></span></td>");
					str.append("</tr>");
				}

				/* Tax */
				if (invoice.getsTax() != null && invoice.getsTax().equals("Y")) {
					// *Service Tax Payable@ 4.20%
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>*Service Tax Payable@ 4.20%&nbsp;&nbsp;&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append(invoice.getsTaxAmountUsd() + "</b></span></td>");

					strUSD.append("*Service Tax Payable@ 4.20%</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append(invoice.getsTaxAmountUsd() + "</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append(invoice.getsTaxAmount() + "</b></span></td>");
					str.append("</tr>");

					// *SBC Tax Payable@ 0.15%
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>*SBC Tax Payable@ 0.15%&nbsp;&nbsp;&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append(invoice.getSbcTaxAmountUsd() + "</b></span></td>");

					strUSD.append("*SBC Tax Payable@ 0.15%</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append(invoice.getSbcTaxAmountUsd() + "</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append(invoice.getSbcTaxAmount() + "</b></span></td>");
					str.append("</tr>");

					// *KKC Tax Payable@ 0.15%
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>*KKC Tax Payable@ 0.15%&nbsp;&nbsp;&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append(invoice.getKkcTaxAmountUsd() + "</b></span></td>");

					strUSD.append("*KKC Tax Payable@ 0.15%</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append(invoice.getKkcTaxAmountUsd() + "</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append(invoice.getKkcTaxAmount() + "</b></span></td>");
					str.append("</tr>");

					// Total Amount Payable
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>Total Amount Payable@ 0.15%&nbsp;&nbsp;&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append(invoice.getPayTotalAmountUsd() + "</b></span></td>");

					strUSD.append("Total Amount Payable@ 0.15%</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append(invoice.getPayTotalAmountUsd() + "</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append(invoice.getPayTotalAmount() + "</b></span></td>");
					str.append("</tr>");
				}

				/* Tax End */

				if ("C0003".equals(invoice.getLocationId()) && !"C0004".equals(invoice.getLocationId())) {
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>Zero Rated GST@zero&nbsp;&nbsp;:&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append("0.00</b></span></td>");

					strUSD.append("Zero Rated GST@zero</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append("0.00</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append("0.00</b></span></td>");
					str.append("</tr>");
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>Total After GST&nbsp;&nbsp;:&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append(invoice.getStrTotalUSD() + "</b></span></td>");

					strUSD.append("Total After GST</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append(invoice.getStrTotalUSD() + "</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append(invoice.getStrTotalAED() + "</b></span></td>");
					str.append("</tr>");

				} else if ("C0003".equals(invoice.getLocationId()) && "C0004".equals(invoice.getLocationName())) {
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>Zero Rated GST@ 6%&nbsp;&nbsp;:&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append("0.00</b></span></td>");

					strUSD.append("Zero Rated GST@ 6%</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append("0.00</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append("0.00</b></span></td>");
					str.append("</tr>");
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>Total After GST&nbsp;&nbsp;:&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append(invoice.getStrTotalUSD() + "</b></span></td>");

					strUSD.append("Total After GST</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append(invoice.getStrTotalUSD() + "</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append(invoice.getStrTotalAED() + "</b></span></td>");
					str.append("</tr>");
				} else if ("C0004".equals(invoice.getLocationId())) {
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>Zero Rated GST@ 6%&nbsp;&nbsp;:&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append("0.00</b></span></td>");

					strUSD.append("Zero Rated GST@ 6%</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append("0.00</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append("0.00</b></span></td>");
					str.append("</tr>");
					str.append("<tr>");

					str.append("<TD align=left width=70% height=10 valign=top><span class=normal><b>Total After GST&nbsp;&nbsp;:&nbsp;&nbsp;");

					strUSD.append("</TR><TR><TD align=left width=70% height=10 valign=top><span class=normal><b>");
					str.append("");

					str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</b></span></td>");
					str.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					str.append(invoice.getStrTotalUSD() + "</b></span></td>");

					strUSD.append("Total After GST</b></span></td>");
					strUSD.append("<TD width=15% height=10 align=right valign=top><span class=normal><b>");
					strUSD.append(invoice.getStrTotalUSD() + "</b></span></td>");

					str.append("<TD width=10% align=right valign=top><span class=normal><b>");
					str.append(invoice.getStrTotalAED() + "</b></span></td>");
					str.append("</tr>");
				}
				str.append("</table></td>	</tr></table>");

				strUSD.append("</tr></table></td>	</tr></table>");

				str.append("</td>");
				str.append("</tr>");

				str.append("<tr>");
				str.append("<TD align=left><span class=normal><b>E &amp;O.E.</b> <br>");
				str.append(invoice.getUsdwords());

				strUSD.append("</td>");
				strUSD.append("</tr>");

				strUSD.append("<tr>");
				strUSD.append("<TD align=left><span class=normal><b>E &amp;O.E.</b> <br>");
				strUSD.append(invoice.getUsdwords());

				str.append("<br>");
				str.append(invoice.getInrwords());
				str.append("</span></td>");
				strUSD.append("</span></td>");
				str.append("</tr>");

				str.append("<tr>");

				str.append("<TD align=left><br>");
				str.append("<font style='font-style: italic; font-weight: bold;' size='2' face='arial'>");
				str.append("Note:- ");
				if (!invoice.getCheckGSTDate().equalsIgnoreCase("Y")) {
					str.append(" 1. ");
				}
				str.append(" In case of any discrepancies, <BR>");
				str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;please notify within 10 days from date of receipt</font></td>");
				str.append("</tr>");

				if (!invoice.getCheckGSTDate().equalsIgnoreCase("Y")) {
					if (CommonUtil.returnEmptyForNull(invoice.getPodChk())
							.matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA")
							&& (invoice.getsTaxAmountUsd() == null || invoice.getsTaxAmountUsd() == "" || invoice.getsTaxAmount() == null || invoice.getsTaxAmount() == "")) {
						str.append("<tr>");
						str.append("<td align='left'><br>");
						str.append("<font style='font-style: italic; font-weight: bold;' size='2' face='arial'>");
						str.append("Note:- 2. <BR>");
						str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;\"With reference to Service tax notification  1/2/3-2017-Service tax,  dated 12  January  2017. Non Payment of Service tax liability @4.5% applicable on Import  freights including interest, penalty, if any will be solely borne by the customer  or by their authorized Agents in India under their registered Indian service tax\".</font></td>");
						str.append("</tr>");
					}
				}

				str.append("<BR><BR><BR><tr><td><BR><span class=normal><b><u>Bank Details :<br></u></b></span></td>	</tr><tr><td><br>");
				
					
					boolean isAgentBank = issuerProfile.isAgentProfile();
					if ("EXPRESS".equalsIgnoreCase(issuerProfile.getProfileCode())) {
						str.append("<table align=left border=1 cellPadding=0 cellSpacing=0 width=100%>");
						for (InvoiceIssuerBankDetail bankDetail : issuerProfile.getBankDetails()) {
							if ("SECTION".equalsIgnoreCase(bankDetail.getDetailType())) {
								str.append("<tr><td class=normal bgcolor=grey colspan=2><b>" + bankDetail.getDetailLabel() + "</b></td></tr>");
							} else {
								str.append("<tr><td class=normal>" + bankDetail.getDetailLabel() + "</td><td class=normal>" + bankDetail.getDetailValue() + "</td></tr>");
							}
						}
					} else if (isAgentBank) {
				str.append("<table align=left border=1 cellPadding=0 cellSpacing=0 width=100%>");
				str.append("<tr><th class=normal width=30%><b>Beneficiary Name</b></th>"
						+ "<th class=normal width=70%><b>Eminent Shipping Services LLP</b></th></tr>");
				str.append("<tr><td class=normal>&nbsp;&nbsp;Bank Name</td>"
						+ "<td class=normal height=10>&nbsp;&nbsp;INDIAN OVERSEAS BANK</td></tr>");
				str.append("<tr><td class=normal>&nbsp;&nbsp;IFSC Code</td>"
						+ "<td class=normal height=10>&nbsp;&nbsp;IOBA0000102</td></tr>");
				str.append("<tr><td class=normal>&nbsp;&nbsp;INR Account Number</td>"
						+ "<td class=normal height=10>&nbsp;&nbsp;010202000030188</td></tr>");
				} else {
				str.append("<table align=left border=1 cellPadding=0 cellSpacing=0 width=100%>");

				    str.append("<tr><th class=normal width=30%><b>Beneficiary Name</b></th>"
				            + "<th class=normal width=70%><b>Marsa Liner Shipping LLC</b></th></tr>");

				    str.append("<tr><td class=normal>&nbsp;&nbsp;Bank Name</td>"
				            + "<td class=normal height=10>&nbsp;&nbsp;EMIRATES NBD</td></tr>");

				    str.append("<tr><td class=normal>&nbsp;&nbsp;Swift Code</td>"
				            + "<td class=normal height=10>&nbsp;&nbsp;EBILAEAD</td></tr>");

				    str.append("<tr><td class=normal bgcolor=grey>&nbsp;&nbsp;<b>For AED Remittance:</b></td>"
				            + "<td></td></tr>");

				    str.append("<tr><td class=normal>&nbsp;&nbsp;AED Account Number</td>"
				            + "<td class=normal height=10>&nbsp;&nbsp;1015810767501</td></tr>");

				    str.append("<tr><td class=normal>&nbsp;&nbsp;IBAN Number (AED A/c)</td>"
				            + "<td class=normal height=10>&nbsp;&nbsp;AE240260001015810767501</td></tr>");

				    str.append("<tr><td class=normal bgcolor=grey>&nbsp;&nbsp;<b>For USD Remittance:</b></td>"
				            + "<td></td></tr>");

				    str.append("<tr><td class=normal>&nbsp;&nbsp;USD Account Number</td>"
				            + "<td class=normal height=10>&nbsp;&nbsp;1025810767502</td></tr>");

				    str.append("<tr><td class=normal>&nbsp;&nbsp;IBAN Number (USD A/c)</td>"
				            + "<td class=normal height=10>&nbsp;&nbsp;AE320260001025810767502</td></tr>");
				}

				    str.append("</table>");
			
				str.append(
						"<TABLE align=right border=0 cellPadding=0 cellSpacing=5 width=100%><TR>	<TD class='bold' align='right'>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;FOR ");
				str.append(issuerProfile.getIssuerDeclaration() + "&nbsp;&nbsp;</TD></tr></table></td></TR>");

				str.append("<tr><td valign='bottom'><BR><span class=normal>This is a computer generated invoice and does not require signature.<br>");
				str.append("</span></td></tr><tr><td colspan='2' align='center'><br><span class='normal'>");
				str.append(issuerProfile.getFooterAddress() + "<br>Tel.:" + issuerProfile.getFooterTelephone() + "&nbsp;FAX:" + issuerProfile.getFooterFax());
				str.append("&nbsp; e-mail : <u style='text-transform: lowercase'>" + issuerProfile.getFooterEmail()
						+ "</u><br>&nbsp;Website:" + issuerProfile.getWebsite() + "&nbsp;</span></td></tr></table>");

				str.append("</td>");
				str.append("</tr>");

				str.append("</table>");
				strBL = generatebldoc(strBL, billofLading, invoice, payer_For_India_Bank_Details);
				strcont = generatedcontainerdoc(strcont, contr_slotmsg_list);
				if (bl_realted_flag) {
					str.append(strBL.toString());
				}
				if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0) {
					str.append(strcont.toString());
				}
				// str.append("</td> </tr></table>");
				str.append("</body></html>");

				strUSD.append("</tr>");

				strUSD.append("<tr>");

				strUSD.append("<TD align=left><br>");
				strUSD.append("<font style='font-style: italic; font-weight: bold;' size='2' face='arial'>");
				strUSD.append("Note:-  ");
				if (!invoice.getCheckGSTDate().equalsIgnoreCase("Y")) {
					strUSD.append(" 1. ");
				}
				strUSD.append(" In case of any discrepancies, <BR>");
				strUSD.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;please notify within 10 days from date of receipt</font></td>");
				strUSD.append("</tr>");

				if (!invoice.getCheckGSTDate().equalsIgnoreCase("Y")) {
					if (CommonUtil.returnEmptyForNull(invoice.getPodChk())
							.matches("INMRM|INKAT|INIXE|INKRI|INCCU|INHZA|INPAV|INMAA|INTUT|INVTZ|INCOK|INAMD|INBLR|IJNPT|ADANI|IMICT|GTI|KPCT|INGOA")
							&& (invoice.getsTaxAmountUsd() == null || invoice.getsTaxAmountUsd() == "" || invoice.getsTaxAmount() == null || invoice.getsTaxAmount() == "")) {
						strUSD.append("<tr>");
						strUSD.append("<td align='left'><br>");
						strUSD.append("<font style='font-style: italic; font-weight: bold;' size='2' face='arial'>");
						strUSD.append("Note:- 2. <BR>");
						strUSD.append(
								"&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;\"With reference to Service tax notification  1/2/3-2017-Service tax,  dated 12  January  2017. Non Payment of Service tax liability @4.5% applicable on Import  freights including interest, penalty, if any will be solely borne by the customer  or by their authorized Agents in India under their registered Indian service tax\".</font></td>");
						strUSD.append("</tr>");
					}
				}

				// by harsha
				strUSD.append("<BR><tr><td><BR><span class=normal><b><u>Bank Details :<br></u></b></span></td>	</tr><tr><td><br>");
				if ("C0002".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				} else if ("C0007".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				}

				else if ("C0001".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				}

				else if ("SINGAPORE".equals(invoice.getLocationName())) {
				}

				else if ("MUMBAI".equals(invoice.getLocationName())) {
				} else {
				}

				strUSD.append(
						"<TABLE align=right border=0 cellPadding=0 cellSpacing=5 width=100%><TR>	<TD class='bold' align='right'>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;FOR");
				strUSD.append(issuerProfile.getIssuerDeclaration() + "&nbsp;&nbsp;</TD></tr></table></td></TR>");

				strUSD.append("<tr><td valign='bottom'colspan='2'><BR><span class=normal>This is a computer generated invoice and does not require signature.<br>");
				strUSD.append("</span></td></tr><tr><td colspan='2' align='center'><br><span class='normal'>");
				strUSD.append(issuerProfile.getFooterAddress() + "<br>Tel.:" + issuerProfile.getFooterTelephone() + "&nbsp;FAX:" + issuerProfile.getFooterFax());
				strUSD.append("&nbsp; e-mail : <u style='text-transform: lowercase'>" + issuerProfile.getFooterEmail()
						+ "</u><br>&nbsp;Website:" + issuerProfile.getWebsite() + "&nbsp;</span></td></tr></table>");

				strUSD.append("</td>");
				strUSD.append("</tr>");
				strUSD.append("</table>");
				if (bl_realted_flag) {

					strUSD.append("<br><br>" + strBL.toString());
				}
				if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0) {
					strUSD.append("<br>" + strcont.toString());
				}
				// strUSD.append("</td> </tr></table>");
				strUSD.append("</body></html>");
				BufferedWriter fileOut = new BufferedWriter(new FileWriter(path + invoiceNo + "BOTH.html", false));
				BufferedWriter fileOut2 = new BufferedWriter(new FileWriter(path + invoiceNo + "USD.html", false));

				fileOut.write(str.toString());
				fileOut2.write(strUSD.toString());
				// Write to the file, using the text from our textfield
				fileOut.close();
				fileOut2.close();

				final Email emailData = email;
				final String emailAttachment = path + invoiceNo + selectedDropDown.toUpperCase() + ".html";
				final int emailSeq = seq;

				new Thread(new Runnable() {
					@Override
					public void run() {

						try {
							Thread.sleep(1000);
							MailUtility.sendMail(emailData, emailAttachment);
							if (emailSeq != 0) {
								invoicedao.updateMailSentDetails(emailSeq);
							}
						} catch (Exception e) {

							String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");

							try {
								invoicedao.updateMailSentErrorDetails(emailSeq, error[0] + "-" + error[1]);
							} catch (Exception e1) {
								e1.printStackTrace();
							}

							e.printStackTrace();
						}

					}
				}).start();

			} catch (IOException ioe) {

				ioe.printStackTrace();
				// TODO: handle exception
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public PdfPCell getCell(Paragraph paragraph, int alignment) {
		PdfPCell cell = new PdfPCell(new Phrase(paragraph));
		cell.setPadding(0);
		cell.setHorizontalAlignment(alignment);
		cell.setBorder(PdfPCell.NO_BORDER);
		return cell;
	}

	// public PdfPCell getCellBorder(Paragraph paragraph, int alignment) {
	// PdfPCell cell = new PdfPCell(new Phrase(paragraph));
	//// cell.setPadding(1);
	//// cell.setHorizontalAlignment(alignment);
	// cell.setBorder(1);
	// cell.setFixedHeight(70f);
	// return cell;
	// }

	private static BigDecimal truncateDecimal(double x, int numberofDecimals) {
		if (x > 0) {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_FLOOR);
		} else {
			return new BigDecimal(String.valueOf(x)).setScale(numberofDecimals, BigDecimal.ROUND_CEILING);
		}
	}
	
	public static boolean isExponential(String value) {
        // Regular expression to match exponential notation
        String exponentialPattern = "[+-]?\\d+(\\.\\d*)?[eE][+-]?\\d+";

        // Check if the value matches the pattern
        return value.matches(exponentialPattern);
    }
	
	@Override
	public CostalInvoicelBean costalwebservice() {
		// TODO Auto-generated method stub
		return invoicedao.costalwebservice();
	}
	
	@Override
	public List<CostalInvoicelBean> getCostalLinkCustomer() {
		// TODO Auto-generated method stub
		return invoicedao.getCostalLinkCustomer();
	}
}
