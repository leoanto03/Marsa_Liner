package com.feedertech.finance.offinvoice;

import java.awt.Color;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.StringReader;
import java.net.MalformedURLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.BillOfLadingBean;
import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.InvoiceBean;
import com.feedertech.finance.invoice.InvoiceResultBean;
import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.InvoiceServiceTAX;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.lowagie.text.Anchor;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.html.simpleparser.HTMLWorker;
import com.lowagie.text.html.simpleparser.StyleSheet;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

@Service
public class OffInvoiceServiceImpl implements OffInvoiceService {

	@Autowired
	OffInvoiceDAO offInvoicedao;

	@Override
	public List<InvoiceBean> getInvoiceList(int limit, int offset) throws Exception {
		return offInvoicedao.getInvoiceList(limit, offset);
	}

	@Override
	public Invoice printInvoice(String invoiceNo, String compLoc) throws Exception {
		// TODO Auto-generated method stub
		return offInvoicedao.printInvoice(invoiceNo, compLoc);
	}

	@Override
	public Invoice printInvoiceNew(String invoiceNo, String compLoc) throws Exception {
		// TODO Auto-generated method stub
		return offInvoicedao.printInvoiceNew(invoiceNo, compLoc);
	}

	@Override
	public List<Invoice> printInvoiceList(String invoiceNo) throws Exception {
		// TODO Auto-generated method stub
		return offInvoicedao.printInvoiceList(invoiceNo);
	}

	@Override
	public List<Invoice> printInvoiceListNew(String invoiceNo) throws Exception {
		// TODO Auto-generated method stub
		return offInvoicedao.printInvoiceListNew(invoiceNo);
	}

	@Override
	public BillOfLadingBean viewBL(Invoice invoice, String billtype) throws Exception {
		return offInvoicedao.viewBL(invoice, billtype);
	}

	@Override
	public List<SlotMessageDtlBean> slotmessageList(Invoice invoice, List<Invoice> searchList) throws Exception {
		// TODO Auto-generated method stub
		return offInvoicedao.slotmessagedtlList(invoice, searchList);
	}

	@Override
	public InvoiceBean getVessel() {
		return offInvoicedao.getVessel();
	}

	@Override
	public InvoiceBean getVoyage(String vesselid) {
		return offInvoicedao.getVoyage(vesselid);
	}

	@Override
	public InvoiceBean getVoyageService(String voyageNo) {
		return offInvoicedao.getVoyageService(voyageNo);
	}

	@Override
	public InvoiceBean getPort(String voyageNo) {
		return offInvoicedao.getPort(voyageNo);
	}

	@Override
	public InvoiceBean getMlo(String voyageNo, String port, String slot) {
		return offInvoicedao.getMlo(voyageNo, port, slot);
	}

	@Override
	public InvoiceBean getSlot(String voyageNo, String port) {
		return offInvoicedao.getSlot(voyageNo, port);
	}

	@Override
	public InvoiceBean getBlno(String voyageNo, String port, String slot, String mlo) {
		return offInvoicedao.getBlno(voyageNo, port, slot, mlo);
	}

	@Override
	public List changeBlgetPort(String blNo) {
		return offInvoicedao.changeBlgetPort(blNo);
	}

	@Override
	public InvoiceBean changeBlNogetPort(String blNo) {
		return offInvoicedao.changeBlNogetPort(blNo);
	}

	@Override
	public List changeQuoNo(String quotationNo, String blNo, String slot) {
		return offInvoicedao.changeQuoNo(quotationNo, blNo, slot);
	}

	@Override
	public InvoiceBean getCompany() {
		return offInvoicedao.getCompany();
	}

	@Override
	public InvoiceResultBean getTableHeading() {
		return offInvoicedao.getTableHeading();
	}

	@Override
	public List getTableValue(String quotationNo, String blno, String pol, String pod) {
		return offInvoicedao.getTableValue(quotationNo, blno, pol, pod);
	}

	@Override
	public void saveInvoice(InvoiceBean objInvoiceBean, double grandTotal, String userId) {
		offInvoicedao.saveInvoice(objInvoiceBean, grandTotal, userId);
	}

	@Override
	public boolean checkBL(String blno) {
		return offInvoicedao.checkBL(blno);
	}

	@Override
	public void saveInvoice1(InvoiceBean invoiceList, InvoiceBean objInvoiceBean) {
		offInvoicedao.saveInvoice1(invoiceList, objInvoiceBean);
	}

	@Override
	public String invoiceNo(String companyName, String year) {
		return offInvoicedao.invoiceNo(companyName, year);
	}

	@Override
	public void insertSlotMsg(InvoiceBean objInvoiceBean) {
		offInvoicedao.insertSlotMsg(objInvoiceBean);

	}

	@Override
	public List<InvoiceBean> getVesselList() throws Exception {
		return offInvoicedao.getVesselList();
	}

	@Override
	public List<InvoiceBean> searchInvoiceDtl(InvoiceBean invoiceBean) throws Exception {
		return offInvoicedao.searchInvoiceDtl(invoiceBean);
	}

	@Override
	public List<InvoiceBean> getCustomerList() throws Exception {
		return offInvoicedao.getCustomerList();
	}

	@Override
	public String getattachedformat(String invoice) throws Exception {
		// TODO Auto-generated method stub
		return offInvoicedao.getattachedformat(invoice);
	}

	@Override
	public String getUserMailId(String userId, String selection) throws Exception {
		// TODO Auto-generated method stub
		return offInvoicedao.getUserMailId(userId, selection);
	}

	@Override
	public void mailSend(Email email, String path) throws Exception {

		//TempMailUtility.sendMail(email, path);
		MailUtility.sendMail(email, path);

	}

	private StringBuffer generatedcontainerdoc(StringBuffer strcont, ArrayList contr_slotmsg_list) {
		strcont.append("<br><br><br><br><br><br><br><br><br><br><br><br><br><table border='1' width='90%' cellpadding='0' cellspacing='0'  bordercolor='#cccccc' align=center>");
		strcont.append("<tr><td class='gridheadercell' colspan='12' align='center'>CONTAINERS DETAILS</td></tr><tr><td class='bold'>S.No</td><td class='bold'>Voyage</td><td class='bold'>MLO</td><td class='bold'>POL</td>");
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
			strcont.append(/* slotMessageDtl.getClas() + */"</span></td><td class='tablespace'><span class=normal>");
			strcont.append(/* slotMessageDtl.getSetting() + */"</span></td><td class='tablespace'><span class=normal>");
			strcont.append(slotMessageDtl.getRemarks() + "</span></td></tr>");
			s++;
		}
		strcont.append("</table>");
		return strcont;
	}

	private StringBuffer generatebldoc(StringBuffer strBL, BillOfLadingBean billofLading, Invoice invoice, String payer_For_India_Bank_Details) {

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
		if ("C0001".equals(payer_For_India_Bank_Details)) {
			strBL.append("<img src='https://80.227.247.14:8041/MARSALINER/img/marsalogo.pngg'>");
		} else if ("DUBAI".equals(invoice.getLocationName())) {
			strBL.append("<img src='https://80.227.247.14:8041/MARSALINER/img/marsalogo.png'>");
		} else if ("MUMBAI".equals(invoice.getLocationName())) {
			strBL.append("<img src='https://80.227.247.14:8041/MARSALINER/img/marsalogo.png'>");
		} else if ("SINGAPORE".equals(invoice.getLocationName())) {
			strBL.append("<img src='https://80.227.247.14:8041/MARSALINER/img/marsalogo.png'>");
		}
		strBL.append("<br>&nbsp;<span class='normal'>" + invoice.getFooteraddr() + "<br>Tel.:" + invoice.getFooterphno() + "&nbsp;FAX:"
				+ invoice.getFooterfaxno() + "&nbsp;</span></td></tr>");
		strBL.append("<tr><td rowspan=2 colspan=4 class='tablespace'><span class='blprint'>NotifyParty</span><br><br>&nbsp;<span class='normal'>");
		strBL.append(billofLading.getNotifyParty() + "</span></td></tr><tr><td colspan=4>&nbsp;</td></tr>");
		strBL.append("<tr><td colspan=2 class='tablespace'><span class='blprint'>Place of Receipt</span><br>&nbsp;<span class='normal'>");
		strBL.append(billofLading.getPod()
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
		strBL.append("<tr><td colspan=3 class='tablespace'><span class='blprint'>Vessel</span><br><span class='normal'>" + billofLading.getVessel()
				+ " ,&nbsp;&nbsp;&nbsp;" + billofLading.getVoyage()
				+ "</span></td><td colspan=1 class='tablespace' width='211'><span class='blprint'>Port of Discharge</span><br>");
		strBL.append("&nbsp;<span class='normal'>"
				+ billofLading.getPod()
				+ "</span></td><td colspan=2 class='tablespace' width='157'><span class='blprint'>Place of Delivery</span><br>&nbsp;<span class='normal'>");

		strBL.append("&nbsp;<span class='normal'>"
				+ /*
				 * billofLading.getDelivery() +
				 */"</span></td><td colspan=1 class='tablespace' width='157'><span class='blprint'>Sailing Date</span><br>&nbsp;<span class='normal'>");

		strBL.append(billofLading.getSailingDate()
				+ "</span></td><td colspan=1 class='tablespace'><span class='blprint'>No. of Bills of lading</span><br>&nbsp;<span class='normal'>"
				+ billofLading.getNoOfBill() + "</span></td></tr>");

		strBL.append("<tr style='height: 3%'><td colspan=2 class='tablespace' align='center'><span class='blprint'>Marks&amp;Numbers</span>&nbsp;</td><td colspan=1 class='tablespace' align='center'><span class='blprint'>No.of Pkgs. or Shipping</span>&nbsp;</td><td colspan=3 class='tablespace' align='center'><span class='blprint'>Description of Goods &amp; Pkgs.</span>");
		strBL.append("&nbsp;</td><td colspan=1 class='tablespace' align='center'><span class='blprint'>Gross Weight</span>&nbsp;</td><td colspan=1 class='tablespace' align='center'><span class='blprint'>Measurement</span>&nbsp;</td></tr>");
		strBL.append("<tr><td colspan=2 rowspan=2 align='center' height='170'><span class='normal'>");
		strBL.append(billofLading.getMarks() + "</span></td><td colspan=1 align='center'  height='145'><span class='normal'>"
				+ billofLading.getPackages() + "</span></td><td colspan=3 align='center'><span class='normal'>" + billofLading.getGoods()
				+ " (AS PER ATTACHED LIST)</span><br>&nbsp;</td><td colspan=1 rowspan=2 align='center'><span class='normal'>"
				+ /*
				 * billofLading . getWeight ( ) +
				 */"</span><br>&nbsp;</td>");
		strBL.append("<td colspan=1 rowspan=2 align='center'><span class='normal'>");
		if (billofLading.getMeasurement() == null) {
			strBL.append("&nbsp;");
		} else {

			strBL.append(billofLading.getMeasurement());
		}

		strBL.append("</span><br>&nbsp;</td></tr>	<tr><td colspan=1 class='tablespace'><span class='normal'>Total: &nbsp;<br>	&nbsp;&nbsp;&nbsp;"
				+ billofLading.getTotal() + "</span></td><td colspan=3 class='tablespace'><span class='normal'>Temperature control Instructions:");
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

		strBL.append("<body marginheight='0' marginwidth='0' topmargin='0' leftmargin='0'>");
		strBL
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
		strBL.append("</body></html>");
		return strBL;

	}

	private ArrayList getslotmsghdr(String voyage, String agent, String mloid, ArrayList searchList) {
		// TODO Auto-generated method stub
		return offInvoicedao.getslotmsghdr(voyage, agent, mloid, searchList);
	}

	private String check_payer_For_India_Bank_Details(String invoiceNo) {
		// TODO Auto-generated method stub
		return offInvoicedao.check_payer_For_India_Bank_Details(invoiceNo);
	}

	@Override
	public void GeneratedEDIformat(String invoice, String path) {

		StringBuffer sbedi = new StringBuffer();
		try {
			Invoice bean = offInvoicedao.getEdiData(invoice);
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
			sbedi.append(bean.getInvoiceNo());
			sbedi.append("+");
			sbedi.append("9");
			sbedi.append("'");
			sbedi.append("\n");

			// DTM

			sbedi.append("DTM");
			sbedi.append("+");
			sbedi.append("3");
			sbedi.append(":");
			sbedi.append(bean.getInvoiceDate());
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
			sbedi.append(bean.getPolIso());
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
			sbedi.append(bean.getPodIso());
			sbedi.append(":");
			sbedi.append("139");
			sbedi.append(":");
			sbedi.append("6");
			sbedi.append("'");
			sbedi.append("\n");
			int i = 1;
			int seg = 6;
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
				for (Invoice contlist : list.getContainerDetails()) {

					sbedi.append("EQD");
					sbedi.append("+");
					sbedi.append("CN");
					sbedi.append("+");
					sbedi.append(contlist.getContainerId());

					sbedi.append("+");
					sbedi.append(contlist.getIsocode());
					sbedi.append("+");
					sbedi.append("+");
					sbedi.append("2");
					sbedi.append("+");
					sbedi.append("4");
					sbedi.append("'");
					sbedi.append("\n");
					seg++;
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
				sbedi.append(bean.getCurrency());
				sbedi.append(":");
				sbedi.append("4");
				sbedi.append("'");
				sbedi.append("\n");
				seg++;
				i++;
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
			sbedi.append(bean.getCurrency());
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

	private Document generatebldoc2(Document document, BillOfLadingBean billofLading, Invoice invoice1, String path2,
			String payer_For_India_Bank_Details) throws MalformedURLException, IOException {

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
			PdfPCell nes1cell = new PdfPCell(new Paragraph("  Shipper\n\n "/*
																			 * +
																			 * billofLading
																			 * .
																			 * getShipper
																			 * (
																			 * )
																			 */, tableFont));
			nes1cell.setColspan(4);
			nes1cell.setFixedHeight(70f);
			nested1.addCell(nes1cell);
			nes1cell = new PdfPCell(new Paragraph(new Paragraph("  Consignee(if 'To Order' so indicate)\n\n\n " + billofLading.getConsignee() + "",
					tableFont)));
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
			PdfPCell nescell11 = new PdfPCell(new Paragraph("  Place of Receipt\n\n " + billofLading.getPod(), tableFont));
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
			 * Image.getInstance(path + "images\\gfs_logo_new.jpg");
			 * jpg.scaleAbsolute(180, 35);
			 * 
			 * jpg.setAlignment(Image.MIDDLE); nes2cell = new PdfPCell(jpg);
			 * nes2cell.setPadding(0); nes2cell.setHorizontalAlignment(halign);
			 * nes2cell.setVerticalAlignment(valign);
			 * nes2cell.setFixedHeight(60f); pdfPTable4.addCell(nes2cell);
			 * 
			 * } // //end else if ("DUBAI".equals(invoice1.getLocationName())) {
			 * Image jpg = Image.getInstance(path +
			 * "images\\gfs_logo_new.jpg"); jpg.scaleAbsolute(180, 35);
			 * 
			 * jpg.setAlignment(Image.MIDDLE); nes2cell = new PdfPCell(jpg);
			 * nes2cell.setPadding(0); nes2cell.setHorizontalAlignment(halign);
			 * nes2cell.setVerticalAlignment(valign);
			 * nes2cell.setFixedHeight(60f); pdfPTable4.addCell(nes2cell);
			 * 
			 * } else if ("MUMBAI".equals(invoice1.getLocationName())) { Image
			 * jpg = Image.getInstance(path + "images\\marsalogo.png");
			 * jpg.scaleAbsolute(180, 35);
			 * 
			 * jpg.setAlignment(Image.MIDDLE); nes2cell = new PdfPCell(jpg);
			 * nes2cell.setPadding(0); nes2cell.setHorizontalAlignment(halign);
			 * nes2cell.setVerticalAlignment(valign);
			 * nes2cell.setFixedHeight(60f); pdfPTable4.addCell(nes2cell);
			 * 
			 * } else if ("SINGAPORE".equals(invoice1.getLocationName())) {
			 * Image jpg = Image.getInstance(path +
			 * "images\\gfs_logo_sin_replace.jpg"); jpg.scaleAbsolute(180, 35);
			 * 
			 * jpg.setAlignment(Image.MIDDLE); nes2cell = new PdfPCell(jpg);
			 * nes2cell.setPadding(0); nes2cell.setHorizontalAlignment(halign);
			 * nes2cell.setVerticalAlignment(valign);
			 * nes2cell.setFixedHeight(60f); pdfPTable4.addCell(nes2cell);
			 * 
			 * }
			 */
			nes2cell = new PdfPCell(new Paragraph("  " + invoice1.getFooteraddr() + "Tel.:" + invoice1.getFooterphno() + " FAX:"
					+ invoice1.getFooterfaxno(), tableFont));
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
			PdfPCell pdfPTable21k = new PdfPCell(new Paragraph("  Place of Delivery:\n\n " /*
																							 * +
																							 * billofLading
																							 * .
																							 * getDelivery
																							 * (
																							 * )
																							 */, tableFont));
			pdfPTable21k.setPadding(0);
			pdfPTable21k.setFixedHeight(30f);
			// pdfPTable2q.addCell(nescell11);
			pdfPTable2q.addCell(pdfPTable21k);

			pdfPTable21k = new PdfPCell(new Paragraph("  No. of Bills of lading:\n\n  " + billofLading.getNoOfBill(), tableFont));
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
			PdfPCell cellnest = new PdfPCell(new Paragraph("   " + billofLading.getMarks(), tableFont));
			cellnest.setFixedHeight(40f);
			cellnest.setBorderColorBottom(Color.WHITE);
			cellnest.setPaddingBottom(0f);
			nest10.addCell(cellnest);
			cellnest = new PdfPCell(new Paragraph("   " + billofLading.getPackages(), tableFont));
			nest10.addCell(cellnest);
			cellnest = new PdfPCell(new Paragraph("    " + billofLading.getGoods() + " (AS PER ATTACHED LIST)", tableFont));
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

	private List<InvoiceServiceTAX> printInvoicetaxList(String invoice) {

		return offInvoicedao.printInvoicetaxList(invoice);

	}

	@Override
	public void sendMailPDF(String invoiceValue, String compLoc, String selectedDropDown) throws Exception {

		BillOfLadingBean billofLading = new BillOfLadingBean();
		boolean bl_realted_flag = false;

		String path = "C://invoice//";
		List<Invoice> searchList = new ArrayList();
		List<SlotMessageDtlBean> contr_slotmsg_list = new ArrayList();
		Invoice invoice = printInvoice(invoiceValue, compLoc);
		searchList = printInvoiceList(invoiceValue);
		List<InvoiceServiceTAX> invtaxList = printInvoicetaxList(invoiceValue);

		bl_realted_flag = checkbLRelated_payer(invoice.getAgent().trim());

		if (bl_realted_flag) {

			billofLading = offInvoicedao.viewBL(invoice, "BL");
		}

		String payer_For_India_Bank_Details = check_payer_For_India_Bank_Details(invoiceValue);
		System.out.println("payer_For_India_Bank_Detailspdf=" + payer_For_India_Bank_Details);
		invoice.setPaymentCenter(payer_For_India_Bank_Details);

		contr_slotmsg_list = getslotmsghdr(invoice.getVoyage(), invoice.getCustomer(), searchList);

		path = path + invoice.getVoyage() + "/" + invoice.getCustomer().trim() + "/";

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

			PdfWriter writer = null;
			if (selectedDropDown.equals("both")) {
				writer = PdfWriter.getInstance(document, new FileOutputStream(path + invoiceValue + "BOTH.pdf"));

			} else if (selectedDropDown.equals("usd")) {
				writer = PdfWriter.getInstance(document, new FileOutputStream(path + invoiceValue + "USD.pdf"));
			} else if (selectedDropDown.equals("local")) {
				writer = PdfWriter.getInstance(document, new FileOutputStream(path + invoiceValue + "LOCAL.pdf"));
			}

			document.open();
			String path2 = "C://invoice//";

			/*
			 * if ("C0001".equals(payer_For_India_Bank_Details)) { Image jpg =
			 * Image.getInstance(path2 + "images\\gfs_logo_new.jpg");
			 * jpg.setAbsolutePosition(20, 780); jpg.scaleAbsolute(180, 40);
			 * jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
			 * jpg.scalePercent(100, 60); document.add(jpg);
			 * 
			 * } // //end else if ("DUBAI".equals(invoice.getLocationName())) {
			 * Image jpg = Image.getInstance(path2 +
			 * "images\\gfs_logo_new.jpg"); jpg.setAbsolutePosition(20, 780);
			 * jpg.scaleAbsolute(180, 40); jpg.setAlignment(Image.LEFT |
			 * Image.UNDERLYING); // jpg.scalePercent(100, 60);
			 * document.add(jpg);
			 * 
			 * } else if ("MUMBAI".equals(invoice.getLocationName())) { Image
			 * jpg = Image.getInstance(path2 + "images\\marsalogo.png");
			 * jpg.setAbsolutePosition(20, 780); jpg.scaleAbsolute(180, 40);
			 * jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
			 * jpg.scalePercent(100, 60); document.add(jpg);
			 * 
			 * } else if ("SINGAPORE".equals(invoice.getLocationName())) {
			 * 
			 * Image jpg = Image.getInstance(path2 +
			 * "images\\gfs_logo_sin_replace.jpg"); jpg.setAbsolutePosition(20, 780);
			 * jpg.scaleAbsolute(180, 40); jpg.setAlignment(Image.LEFT |
			 * Image.UNDERLYING); // jpg.scalePercent(100, 60);
			 * document.add(jpg);
			 * 
			 * } else if ("AMERICA".equals(invoice.getLocationName())) { Image
			 * jpg = Image.getInstance(path2 + "images\\America_logo.jpg");
			 * jpg.setAbsolutePosition(20, 780); jpg.scaleAbsolute(180, 40);
			 * jpg.setAlignment(Image.LEFT | Image.UNDERLYING); //
			 * jpg.scalePercent(100, 60); document.add(jpg);
			 * 
			 * }
			 */

			PdfPTable table = new PdfPTable(1);
			table.getDefaultCell().setBorder(0);
			table.setWidthPercentage(90f);

			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			table.addCell("\n");
			if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && !"C0004".equals(compLoc)) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && "C0004".equals(compLoc)) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getInvoiceId())) {
				table.addCell(new Paragraph("GST regn NO :  \n", font1));
			} else {
				table.addCell("\n");
			}

			if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getInvoiceId())) {
				table.addCell(new Paragraph("TAX INVOICE \n", font8));
			} else {
				table.addCell(new Paragraph("INVOICE \n", font8));
			}

			table.addCell("");

			float[] widths = { 0.45f, 0.05f, 0.45f };
			PdfPTable nested1 = new PdfPTable(widths);
			nested1.getDefaultCell().setBorder(0);
			PdfPTable nested11 = new PdfPTable(1);
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			Font tablenormal = FontFactory.getFont("Helvetica", 8, Font.NORMAL, Color.black);

			PdfPTable nestedadd = new PdfPTable(1);
			nestedadd.getDefaultCell().setBorder(0);
			if ("Y".equalsIgnoreCase(invoice.getCoBeanFlag())) {
				nestedadd.addCell(new Paragraph(invoice.getCoBean(), tableFont));
			}
			nestedadd.addCell(new Paragraph(invoice.getAgent(), tableFont));
			nestedadd.addCell(new Paragraph(invoice.getAddress1(), tableFont));
			nestedadd.addCell(new Paragraph(invoice.getAddress2(), tableFont));
			/*
			 * if (!"".equals(invoice.getAddress3()) && invoice.getAddress3() !=
			 * null) { nestedadd.addCell(new Paragraph(invoice.getAddress3(),
			 * tableFont)); }
			 */
			nestedadd.addCell(new Paragraph("Fax No :" + invoice.getFaxno(), tableFont));
			nestedadd.addCell(new Paragraph("Tel No :" + invoice.getPhoneNo(), tableFont));

			nested11.addCell(nestedadd);
			nested1.addCell(nested11);
			nested1.addCell("");

			PdfPTable nested2 = new PdfPTable(1);
			PdfPTable nested22 = new PdfPTable(2);
			nested22.getDefaultCell().setBorder(0);

			/* Code added for LPO on 26.6.15 */
			/*
			 * if (invoice.getLpoFlag().equalsIgnoreCase("Y") &&
			 * !invoice.getLpoFlag().isEmpty()) { nested22.addCell(new
			 * Paragraph("LPO No", tableFont)); nested22.addCell(new Paragraph(
			 * ": " + invoice.getLpo(), tableFont)); }
			 */
			/* End */

			/*
			 * if (payerid.equals("BA0140") || mloid.equals("ML3329") ||
			 * mloid.equals("BA0140") || payerid.equals("ML3329")) {
			 * 
			 * nested22.addCell(new Paragraph("Wo. No", tableFont));
			 * nested22.addCell(new Paragraph(": " + invoice.getWonum(),
			 * tableFont));
			 * 
			 * }
			 */

			nested22.addCell(new Paragraph("Inv. No", tableFont));
			nested22.addCell(new Paragraph(": " + invoice.getInvoiceno(), tableFont));
			nested22.addCell(new Paragraph("Inv. Date", tableFont));
			nested22.addCell(new Paragraph(": " + invoice.getInvoiceDate(), tableFont));

			nested22.addCell(new Paragraph("Vessel", tableFont));
			nested22.addCell(new Paragraph(": " + invoice.getVessel(), tableFont));

			nested22.addCell(new Paragraph("Voyage", tableFont));
			nested22.addCell(new Paragraph(": " + invoice.getVoyage(), tableFont));

			nested22.addCell(new Paragraph("Sailing Date", tableFont));
			nested22.addCell(new Paragraph(": " + invoice.getSailingdate(), tableFont));

			nested22.addCell(new Paragraph("B/L No", tableFont));
			nested22.addCell(new Paragraph(": " + invoice.getBlno(), tableFont));
			nested2.addCell(nested22);
			nested1.addCell(nested2);
			table.addCell(nested1);
			table.addCell("");

			PdfPTable nested3 = null;
			PdfPCell cell2;
			int ks = 0;

			if (selectedDropDown.equals("both")) {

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

				cell2.setFixedHeight(270f);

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
					stamtl.append(invoice2.getAmountaed());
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
				nested3.addCell(new Paragraph("Exchange Rate         : " + invoice.getExchangeRate() + "                     						 Total", tableFont));

				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);
				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalAED(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

			} else if (selectedDropDown.equals("usd")) {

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

				cell2.setFixedHeight(270f);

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

					}
					int ks2 = Element.ALIGN_RIGHT;
					cell32 = new PdfPCell(new Paragraph(stamt3.toString(), tablenormal));
					cell32.setFixedHeight(30f);
					cell32.setHorizontalAlignment(ks2);
					cell32.setBorderColorTop(Color.white);
					cell32.setBorderWidthTop(0);
					nested3.addCell(cell32);

				}
				nested3.addCell(new Paragraph("Exchange Rate         : " + invoice.getExchangeRate() + "                     						 Total", tableFont));
				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

			} else if (selectedDropDown.equals("local")) {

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

				cell2.setFixedHeight(270f);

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
					stamt.append(invoice1.getAmountaed());
					stamt.append("\n ");

				}
				ks = Element.ALIGN_RIGHT;
				cell2 = new PdfPCell(new Paragraph(stamt.toString(), tablenormal));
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
				nested3.addCell(new Paragraph("Exchange Rate         : " + invoice.getExchangeRate() + "                     						 Total", tableFont));
				cell2 = new PdfPCell(new Paragraph(invoice.getStrTotalUSD(), tableFont));
				cell2.setHorizontalAlignment(ks);
				nested3.addCell(cell2);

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
			table.addCell(new Paragraph("E&O.E. \n", tableFont));

			table.addCell(new Paragraph(invoice.getUsdwords() + " \n",

			tablenormal));

			table.addCell("\n");
			table.addCell(new Paragraph("Note: IN CASE OF ANY DISCREPANCIES ,\n        PLEASE	NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT", tableFont));
			table.addCell("\n");
			Font fontk = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, com.lowagie.text.Font.UNDERLINE);

			table.addCell(new Paragraph("Bank Details :", fontk));
			table.addCell("\n");
			float[] width3 = { 0.5f, 0.5f };
			PdfPTable nested4 = new PdfPTable(width3);
			nested4.getDefaultCell().setBorder(0);
			PdfPTable nested41 = new PdfPTable(1);
			PdfPTable nested42 = new PdfPTable(1);
			nested42.getDefaultCell().setBorder(0);
			StringBuffer st1 = new StringBuffer();

			if ("C0002".equalsIgnoreCase(payer_For_India_Bank_Details)) {
			} else if ("C0001".equalsIgnoreCase(payer_For_India_Bank_Details)) {
			}

			if ("SINGAPORE".equals(invoice.getLocationName())) {
			}

			else if ("MUMBAI".equals(invoice.getLocationName())) {

			} else if ("AMERICA".equals(invoice.getLocationName())) {

			} else {
			}

			nested41.addCell(new Paragraph(st1.toString(), tablenormal));
			cell2 = new PdfPCell(new Paragraph("     FOR	" + invoice.getOfficeName(), tableFont));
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
			PdfPTable nested5 = new PdfPTable(1);
			StringBuffer st2 = new StringBuffer();
			st2.append(invoice.getFooteraddr() + "\n");
			st2.append("Tel.:" + invoice.getFooterphno() + " FAX:" + invoice.getFooterfaxno() + " e-mail :" + invoice.getFootermail() + "\n");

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
			table.addCell(nested5);
			table.setTotalWidth(800);

			document.add(table);

			document.newPage();

			if (bl_realted_flag) {

				document = generatebldoc2(document, billofLading, invoice, path2, payer_For_India_Bank_Details);

				document = generatetermsString(document, tableFont);
			}
			/*
			 * if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() !=
			 * 0) { document.newPage(); document =
			 * generatedcontainerdoc2(document, contr_slotmsg_list); }
			 */

		} catch (DocumentException de) {
			System.err.println(de.getMessage());
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		}

		document.close();

	}

	private List<SlotMessageDtlBean> getslotmsghdr(String voyage, String customer, List<Invoice> searchList) {

		return offInvoicedao.getslotmsghdr(voyage, customer, searchList);

	}

	private Document generatedcontainerdoc2(Document document, ArrayList contr_slotmsg_list) {
		// TODO Auto-generated method stub
		return null;
	}

	private Document generatetermsString(Document document, Font tableFont) {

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

	private boolean checkbLRelated_payer(String payerid) {

		boolean bl_realted_flag = false;
		try {
			;
			bl_realted_flag = offInvoicedao.checkbLRelated_payer(payerid);

		} catch (Exception e) {
			throw e;

		}

		return bl_realted_flag;

	}

	@Override
	public void GeneratedHTMLFormat(String invoiceNo, String compLoc) {

		try {

			// Properties pr = System.getProperties();
			BillOfLadingBean billofLading = new BillOfLadingBean();
			boolean bl_realted_flag = false;
			String path = "C://invoice//";

			ArrayList searchList = new ArrayList();
			ArrayList contr_slotmsg_list = new ArrayList();
			Invoice invoice = printInvoice(invoiceNo, compLoc);

			searchList = (ArrayList) printInvoiceList(invoiceNo);

			List<InvoiceServiceTAX> invtaxList = offInvoicedao.printInvoicetaxList(invoiceNo);

			String payer_For_India_Bank_Details = check_payer_For_India_Bank_Details(invoiceNo);
			String mloId = null;
			invoice.setPaymentCenter(payer_For_India_Bank_Details);

			bl_realted_flag = checkbLRelated_payer(invoice.getCustomer().trim());

			if (bl_realted_flag) {

				offInvoicedao.viewBL(invoice, "BL");
				billofLading = offInvoicedao.viewBL(invoice, "BL");
			}
			contr_slotmsg_list = getslotmsghdr(invoice.getVoyage(), invoice.getAgent(), mloId, searchList);

			try {

				path = path + invoice.getVoyageIdwithhdr() + "/" + invoice.getCustomer().trim() + "/";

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
				if ("C0001".equals(payer_For_India_Bank_Details)) {
					str.append("<img src='https://80.227.247.14:8041/MARSALINER/img/marsalogo.png'>");
				}
				// //end
				else if ("DUBAI".equals(invoice.getLocationName())) {
					str.append("<img src='https://80.227.247.14:8041/MARSALINER/img/marsalogo.png'>");
				} else if ("MUMBAI".equals(invoice.getLocationName())) {
					str.append("<img src='https://80.227.247.14:8041/MARSALINER/img/marsalogo.png'>");
				} else if ("SINGAPORE".equals(invoice.getLocationName())) {
					str.append("<img src='https://80.227.247.14:8041/MARSALINER/img/marsalogo.png'>");
				} else if ("AMERICA".equals(invoice.getLocationName())) {
					str.append("<img src='https://80.227.247.14:8041/MARSALINER/img/America_logo.jpg'>");
				}
				str.append("</td></tr>");

				if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && !"C0004".equals(compLoc)) {
					str.append("<tr><td>");
					str.append("GST regn NO : ");
					str.append("</td></tr>");
				} else if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && "C0004".equals(compLoc)) {
					str.append("<tr><td>");
					str.append(" GST regn NO : ");
					str.append("</td></tr>");
				} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getInvoiceId())) {
					str.append("<tr><td>");
					str.append(" GST regn NO : ");
					str.append("</td></tr>");
				} else {
					str.append("");
				}

				str.append("</table><br>");
				str.append("<TABLE align='center' border='0' cellPadding='0' cellSpacing='0' width='100%'>");

				str.append("<tr style='border: 0px'>");
				str.append("<td style='border: 0px'>");

				if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId())) {
					str.append("<font face= 'arial' size='4'><b>TAX INVOICE</b></font>");
				} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getInvoiceId())) {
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
				str.append(invoice.getCustomer());
				str.append("<br>");

				str.append(invoice.getAddress1());
				str.append("<br>");

				str.append(invoice.getAddress2());
				str.append("<br>");
				if (!"".equals(invoice.getAddress2()) && invoice.getAddress2() != null) {

					str.append(invoice.getAddress2());
				}
				str.append("<br>");
				str.append("Fax No :");
				str.append(invoice.getFaxno());
				str.append("<br>");
				str.append("Tel No:");
				str.append(invoice.getPhoneNo());
				str.append("<br>");
				str.append("</b></span></td>");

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
				str.append(invoice.getVoyageIdwithhdr());
				str.append("</span></td>");
				str.append("</tr>");

				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>Sailing Date</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(invoice.getSailingdate());

				str.append("</span></td>");
				str.append("</tr>");
				str.append("<tr>");
				str.append("<td width=25% align=left><span class=bold>B/L No</span></td>");
				str.append("<td><span class=bold>:&nbsp;&nbsp;");
				str.append(invoice.getBlno());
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
				str.append("<TD width='70%' height='10' valign='top'><span class='normal'><b>Description of Charges</b></span></td>");

				str.append("<TD align='center' width='15%' height='10' valign='top'><span class='normal'><b>Amount-US$</b></span></td>");
				strUSD.append(str.toString());

				str.append("<TD align=center width=15% height=10 valign=top><span class=normal><b>Amount-");
				str.append(invoice.getCurrency());
				str.append("</b></span></td>");
				// strUSD.append("</b></span></td>");
				str.append("</tr>");
				strUSD.append("</tr>");
				str.append("<tr>");
				strUSD.append("<tr>");
				if (invtaxList.size() > 0) {
					str.append("<TD align=left width=70% valign=top style='border-bottom: 0'>");
					strUSD.append("<TD align=left width=70% valign=top style='border-bottom: 0'>");
				} else {
					str.append("<TD align=left width=70% valign=top >");
					strUSD.append("<TD align=left width=70% valign=top>");
				}

				Iterator it = searchList.iterator();
				int SINo = 1;
				while (it.hasNext()) {

					Invoice invoice0 = (Invoice) it.next();
					invoice0.setSlNo(SINo);
					str.append("<span class=normal>");
					strUSD.append("<span class=normal>");
					String acchead = invoice0.getAccountHead();
					int slno = Integer.valueOf(invoice0.getSlNo());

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
					str.append("<br> " + invoice0.getTitle());
					str.append("</span>");
					strUSD.append("<br> " + invoice0.getTitle());
					strUSD.append("</span>");

					SINo++;
				} // while close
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
					int slno = Integer.valueOf(invoice1.getSlNo());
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
				strUSD.append("</td>");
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
					int slno = Integer.valueOf(invoice2.getSlNo());
					String pol = invoice2.getPol();
					if (!"".equals(acchead) && acchead != null) {
						if (slno == 1) {
							str.append("<br>");

						} // serial num not empty
						if (slno != 1) {
							str.append("<br><br>");

						}
					} // acchead not empty
					str.append(invoice2.getAmountaed());
					str.append("<br> ");
					str.append("</span>");

				} // while close
				str.append("</td>");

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
				str.append("</tr>");

				if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && !"C0004".equals(compLoc)) {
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

				} else if ("C0003".equals(invoice.getLocationId()) && "SISI".equals(invoice.getInvoiceId()) && "C0004".equals(compLoc)) {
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
				} else if ("C0004".equals(invoice.getLocationId()) && "SIMA".equals(invoice.getInvoiceId())) {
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
				str.append(invoice.getAedwords());
				str.append("</span></td>");
				strUSD.append("</span></td>");
				str.append("</tr>");

				str.append("<tr>");

				str.append("<TD align=left><br>");
				str.append("<font style='font-style: italic; font-weight: bold;' size='2' face='arial'>");
				str.append("Note: IN CASE OF ANY DISCREPANCIES , <BR>");
				str.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;PLEASE NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT</font></td>");
				str.append("</tr>");
				str.append("<BR><tr><td><BR><span class=normal><b><u>Bank Details :<br></u></b></span></td>	</tr><tr><td><br>");
				if ("C0002".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				} else if ("C0001".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				}

else if ("SINGAPORE".equals(invoice.getLocationName())) {

				}
				else if ("MUMBAI".equals(invoice.getLocationName())) {

				} else if ("AMERICA".equals(invoice.getLocationName())) {

				} else {
				}
				str.append("<TABLE align=right border=0 cellPadding=0 cellSpacing=5 width=100%><TR>	<TD class='bold' align='right'>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;FOR ");
				str.append(invoice.getOfficeName()
						+ "&nbsp;&nbsp;</TD></tr></table></td></TR><tr><td valign='bottom'><BR><span class=normal>This is a computer generated invoice and does not require signature.<br>");
				str.append("</span></td></tr><tr><td colspan='2' align='center'><br><span class='normal'>");
				str.append(invoice.getFooteraddr() + "<br>Tel.:" + invoice.getFooterphno() + "&nbsp;FAX:" + invoice.getFooterfaxno());
				str.append("&nbsp; e-mail : <u style='text-transform: lowercase'>" + invoice.getFootermail()
						+ "</u><br>&nbsp;Website:www.marsaocean.com&nbsp;</span></td></tr></table>");

				str.append("</td>");
				str.append("</tr>");
				str.append("</table>");
				strBL = generatebldoc(strBL, billofLading, invoice, payer_For_India_Bank_Details);
				// strcont = generatedcontainerdoc(strcont, contr_slotmsg_list);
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
				strUSD.append("Note: IN CASE OF ANY DISCREPANCIES , <BR>");
				strUSD.append("&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;PLEASE NOTIFY WITHIN 10 DAYS FROM DATE OF RECEIPT</font></td>");
				strUSD.append("</tr>");
				strUSD.append("<BR><tr><td><BR><span class=normal><b><u>Bank Details :<br></u></b></span></td>	</tr><tr><td><br>");
				// by harsha
				if ("C0002".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				} else if ("C0001".equalsIgnoreCase(payer_For_India_Bank_Details)) {
				}
				// end

				else if ("MUMBAI".equals(invoice.getLocationName())) {

				} else {
				}

				strUSD.append("<TABLE align=right border=0 cellPadding=0 cellSpacing=5 width=100%><TR>	<TD class='bold' align='right'>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;FOR");
				strUSD.append(invoice.getOfficeName()
						+ "&nbsp;&nbsp;</TD></tr></table></td></TR><tr><td valign='bottom'colspan='2'><BR><span class=normal>This is a computer generated invoice and does not require signature.<br>");
				strUSD.append("</span></td></tr><tr><td colspan='2' align='center'><br><span class='normal'>");
				strUSD.append(invoice.getFooteraddr() + "<br>Tel.:" + invoice.getFooterphno() + "&nbsp;FAX:" + invoice.getFooterfaxno());
				strUSD.append("&nbsp; e-mail : <u style='text-transform: lowercase'>" + invoice.getFootermail()
						+ "</u><br>&nbsp;Website:www.marsaocean.com&nbsp;</span></td></tr></table>");

				strUSD.append("</td>");
				strUSD.append("</tr>");
				strUSD.append("</table>");
				if (bl_realted_flag) {

					strUSD.append("<BR>" + strBL.toString());
				}
				if (!contr_slotmsg_list.isEmpty() && contr_slotmsg_list.size() != 0) {
					strUSD.append("<br>" + strcont.toString());
				}
				strUSD.append("</body></html>");
				BufferedWriter fileOut = new BufferedWriter(new FileWriter(path + invoiceNo + "Both.html", false));
				BufferedWriter fileOut2 = new BufferedWriter(new FileWriter(path + invoiceNo + "USD.html", false));

				fileOut.write(str.toString());
				fileOut2.write(strUSD.toString());
				// Write to the file, using the text from our textfield
				fileOut.close();
				fileOut2.close();

			} catch (IOException ioe) {

				ioe.printStackTrace();
				// TODO: handle exception
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	@Override
	public Invoice delete(String invoiceNo) throws Exception {
		return offInvoicedao.delete(invoiceNo);
	}

	@Override
	public String checkPayerForIndiaBankDetails(String invoice) {
		return offInvoicedao.checkPayerForIndiaBankDetails(invoice);
	}

	@Override
	public List<Invoice> getMissingContainerList(String invoiceNo) throws CustomException {
		return offInvoicedao.getMissingContainerList(invoiceNo);
	}

}
