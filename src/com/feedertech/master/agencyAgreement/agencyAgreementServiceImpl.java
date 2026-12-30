package com.feedertech.master.agencyAgreement;

import java.io.FileOutputStream;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;

import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.feedertech.common.auditlog.UserLog;
import com.feedertech.common.auditlog.UserLogDAO;
import com.feedertech.master.user.UserDetail;
import com.itextpdf.text.Font;
import org.springframework.jdbc.core.JdbcTemplate;


@Service
public class agencyAgreementServiceImpl implements agencyAgreementService {

	@Autowired
	private agencyAgreementDao agencyAgreementDao;
	
	@Autowired
	JdbcTemplate jdbcTemplate;
	
	@Autowired
	UserLogDAO userlogDao;
	
	@Override
	public agencyAgreementResultBean getagentCode(String agentCode) {
		// TODO Auto-generated method stub
		return agencyAgreementDao.getagentCode(agentCode);
	}
	
	@Override
		public agencyAgreementBean pdfExport(agencyAgreementBean bean, String pdfName, String pdfPath, HttpServletRequest request)throws Exception {

		List<agencyAgreementBean> mainList = new ArrayList<agencyAgreementBean>();
		List<agencyAgreementBean> bankList = new ArrayList<agencyAgreementBean>();

		mainList = jdbcTemplate.query(agencyAgreementQueryUtil.getAgentList, new Object[] { bean.getAgentNumber() },
				new BeanPropertyRowMapper<agencyAgreementBean>(agencyAgreementBean.class));
		
		if (mainList.get(0).getBank() != null 
		        && !mainList.get(0).getBank().trim().isEmpty() 
		        && !"undefined".equals(mainList.get(0).getBank())) {
		
		bankList = jdbcTemplate.query(agencyAgreementQueryUtil.getAgentBankDtlList, new Object[] { Integer.parseInt(mainList.get(0).getBank().trim()) },
				new BeanPropertyRowMapper<agencyAgreementBean>(agencyAgreementBean.class));
		}
		DecimalFormat dcformt = new DecimalFormat("0.00");

		Document document = new Document(PageSize.A4, 85, 85, 72, 72);
		PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(pdfName));
		document.open();
		addHeader(document, writer, pdfPath,request);
		Font bfBold123 = new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 0));
		Font bf12 = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, BaseColor.BLACK);
		Font bf14 = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL, BaseColor.BLACK);
		Font bfBold12 = new Font(FontFamily.HELVETICA, 12, Font.BOLD);
		Paragraph paragraph = new Paragraph();
		Paragraph paragraphmain = new Paragraph();
		Paragraph paragraphmain1 = new Paragraph();

		PdfPTable tablef = new PdfPTable(1);
		tablef.getDefaultCell().setBorder(0);

		Font bfBold12f = new Font(FontFamily.HELVETICA, 8, Font.BOLD, new BaseColor(0, 0, 0));

		float[] columnWidthsf = { 12f, 12f, 3f };
		tablef = new PdfPTable(columnWidthsf);
		tablef.setWidthPercentage(115f);

		// ---------- BODY PAGE 1 ----------
		Paragraph bodyPage1 = new Paragraph();
		Font titleFont = new Font(Font.FontFamily.HELVETICA, 16, Font.BOLD);
		Font subTitleFont = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
		Font companyFont = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD);
		Font agentFont = new Font(Font.FontFamily.HELVETICA, 14, Font.BOLD, BaseColor.BLACK);

		document.add(new Paragraph(" "));
		document.add(new Paragraph(" "));
		document.add(new Paragraph(" "));
		document.add(new Paragraph(" "));
		document.add(new Paragraph(" "));
		document.add(new Paragraph(" "));
		document.add(new Paragraph(" "));
		document.add(new Paragraph(" "));
		document.add(new Paragraph(" "));
		document.add(new Paragraph(" "));

		Paragraph title = new Paragraph("GENERAL AGENCY AGREEMENT", titleFont);
		title.setAlignment(Element.ALIGN_CENTER);
		document.add(title);

		document.add(Chunk.NEWLINE);
		Paragraph byBetween = new Paragraph("BY AND BETWEEN", titleFont);
		byBetween.setAlignment(Element.ALIGN_CENTER);
		document.add(byBetween);

		document.add(Chunk.NEWLINE);
		Paragraph company = new Paragraph("MARSALINER OCEAN SHIPPING", titleFont);
		company.setAlignment(Element.ALIGN_CENTER);
		document.add(company);

		document.add(Chunk.NEWLINE);
		Paragraph andText = new Paragraph("AND", titleFont);
		andText.setAlignment(Element.ALIGN_CENTER);
		document.add(andText);

		document.add(Chunk.NEWLINE);
		Paragraph agentText = new Paragraph(mainList.get(0).getAgent(), titleFont);
		agentText.setAlignment(Element.ALIGN_CENTER);
		document.add(agentText);

		document.add(bodyPage1);

		addFooter(document, writer, new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 139)),
				new Font(FontFamily.HELVETICA, 9, Font.NORMAL, new BaseColor(0, 0, 139)));
		document.add(new Paragraph(" "));

		document.newPage();
		// ---------- BODY PAGE 2 ----------
		addHeader(document, writer, pdfPath,request);

		document.add(new Paragraph(" "));

		Paragraph bodyPage2 = new Paragraph();
		bodyPage2.setAlignment(Element.ALIGN_JUSTIFIED);

		String dateStr = mainList.get(0).getDisDate();  
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		Date date = sdf.parse(dateStr);   
		Calendar cal = Calendar.getInstance();
		cal.setTime(date);
		SimpleDateFormat sdf1 = new SimpleDateFormat("MMMM");
		String monthName = sdf1.format(cal.getTime());
		int day = cal.get(Calendar.DAY_OF_MONTH);
		String dayWithSuffix = getDayWithSuffix(day);

		int month = cal.get(Calendar.MONTH) + 1; 
		int year = cal.get(Calendar.YEAR);

		// First part
		bodyPage2.add(new Chunk("GENERAL AGENCY AGREEMENT\r\n" + "\r\n"
				+ "This GENERAL AGENCY AGREEMENT (\"Agreement\") is made and entered into on this "+dayWithSuffix+" day of "+monthName+", "+year+",\r\n"
				+ "BY AND BETWEEN:\r\n" + "\r\n"
				+ "MARSALINER OCEAN SHIPPING LLC, a limited liability company incorporated under the laws of the United Arab Emirates, having its principal office at Office No.1810, The Citadel Tower, Marasi Drive, Business Bay, Dubai, UAE (hereinafter referred to as the \"Principal\", which expression shall, unless repugnant to the context, include its successors and permitted assigns);\r\n"
				+ "AND\r\n" + "\r\n" + " " + mainList.get(0).getAgent()
				+ ", a company incorporated under the laws of "+ mainList.get(0).getToLineNo()+", having its registered office at "+ mainList.get(0).getRegOffice()+" (hereinafter referred to as the \"Agent\", which expression shall, unless repugnant to the context, include its successors and permitted assigns).\r\n"
				+ "The Principal and the Agent may hereinafter be referred to individually as a \"Party\" and collectively as the \"Parties.\"\r\n"
				+ "WHEREAS:\r\n" + "\r\n"
				+ "The Principal is engaged in vessel operations, slot chartering and containerized cargo carriage services, and desires to appoint the Agent to represent its interests in "+ mainList.get(0).getFromLineNo()+", \r\n"
				+ "The Agent has the facilities, expertise, and resources to act as the Principal’s General Agent within the Territory, to handle commercial, operational, and husbandry activities; and\r\n"
				+ "NOW, THEREFORE, in consideration of the mutual covenants, representations, and warranties herein contained, the Parties agree as follows:\r\n"
				+ "\r\n" + "ARTICLE 1 – DEFINITIONS\r\n"
				+ "1.1. \"Services\" means the scope of activities to be rendered by the Agent as set out in Article 2 of this Agreement.\r\n"
				+ "1.2. \"Territory\" means "+ mainList.get(0).getTerritory()+", or such additional areas as may be mutually agreed upon in writing.\r\n"
				+ "1.3. \"Freight Revenues\" means all monies collected on behalf of the Principal for freight, surcharges, demurrage, detention, and other related services arising from carriage or slot agreements.\r\n"
				+ "1.4. \"Slot Agreement\" means any arrangement concluded by the Principal with third parties for the use of container space aboard vessels. ",
				bf14));

		document.add(new Paragraph(" "));
		document.add(new Paragraph(" "));

		PdfPTable footer = new PdfPTable(1);
		footer.setTotalWidth(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin());
		footer.setWidthPercentage(100);

		document.add(bodyPage2);

		addFooter(document, writer, new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 139)),
				new Font(FontFamily.HELVETICA, 9, Font.NORMAL, new BaseColor(0, 0, 139)));
		document.add(new Paragraph(" "));
		document.newPage();
		// ---------- BODY PAGE 3----------
		addHeader(document, writer, pdfPath,request);

		document.add(new Paragraph(" "));

		Paragraph bodyPage3 = new Paragraph();
		bodyPage3.setAlignment(Element.ALIGN_JUSTIFIED);

		bodyPage3.add(new Chunk(

				"1.5 “Vessel Husbandry” means services related to the care, handling, and coordination of vessels in port which includes the point of arrival until departure, including port coordination, inbound-outbound clearance, crew changes, CTM handling, supply of provisions/spares, and port formalities.\r\n"
						+ "1.6 “Port Call” means each arrival of a Principal’s vessel in a port within the Territory.\r\n"
						+ "1.7 “Protecting Agent” means an agent appointed to safeguard the Principal’s interests in a port where the Agent is not the performing port agent.\r\n"
						+ "1.8. \"Confidential Information\" shall have the meaning ascribed to it in Article 15 of this Agreement.\r\n"
						+ "\r\n" + "ARTICLE 2 – APPOINTMENT AND SCOPE OF SERVICES\r\n" + "\r\n"
						+ "2.1. The Principal hereby appoints the Agent as its General Agent in the Territory to act on its behalf in relation to marketing, sales, documentation, cargo operations, vessel husbandry services, and coordination with relevant authorities, service providers, and customers, subject always to the Principal’s instructions.\r\n"
						+ "\r\n" + "2.2 Commercial Scope:\r\n"
						+ "The Agent shall promote the Principal’s services, secure bookings, liaise with customers, request for the Principal’s Service B/L (whenever necessary), collect slot cost and surcharges, actively share the fluctuating and up-to-date market rate including the competitive market rate, vessel details, vessel schedules, and manage customer service in accordance with the Principal’s SOPs. The Agent shall not act as an NVOCC, freight forwarder, consolidator or carrier in its own name under this Agreement.\r\n"
						+ "\r\n" + "2.3 Operational Scope:\r\n"
						+ "The Agent shall coordinate vessel port operations, including but not limited to the preplan of stowage, cargo handling, operational documentation, providing all reports with regards to the productivity, competition, utilization, etc., and liaise with customs, port and terminal authorities to ensure uninterrupted operations. However, should be done with the explicit approval of the Principal. \r\n"
						+ "\r\n" + "2.4 Husbandry Scope:\r\n"
						+ "The Agent shall, for all vessels operated or controlled by the Principal calling within the Territory, with the explicit approval of the Principal:\r\n"
						+ "\r\n"
						+ "    a) Port Coordination between Agent and the Port Authorities;\r\n"
						+ "    b) Liaise with immigration, customs, and port health for vessel/crew clearance;\r\n"
						+ "    c) Arrange bunkering, supply of fresh water, lubricants, provisions, spares, and stores;\r\n"
						+ "    d) Arrange berthing/unberthing and liaise with port/terminal authorities\r\n"
						+ "    e) Coordinate crew sign-on/sign-off, medical assistance, travel, and accommodation;\r\n"

				, bf14));

		document.add(bodyPage3);
		addFooter(document, writer, new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 139)),
				new Font(FontFamily.HELVETICA, 9, Font.NORMAL, new BaseColor(0, 0, 139)));
		document.add(new Paragraph(" "));

		document.newPage();
		// ---------- BODY PAGE 4----------
		addHeader(document, writer, pdfPath,request);

		document.add(new Paragraph(" "));

		Paragraph bodyPage4 = new Paragraph();
		bodyPage4.setAlignment(Element.ALIGN_JUSTIFIED);

		bodyPage4.add(new Chunk("     f) Arrange repairs, surveys, and inspections in consultation with the Principal;\r\n"
				+ "     g) Deliver CTM strictly as instructed, with full supporting documentation;\r\n"
				+ "     h) Pass 100% of all rebates/discounts from suppliers to the Principal;\r\n"
				+ "     i) Protect the Principal’s interests in incidents, claims, or disputes, and immediately report the same. The Agent shall not admit liability, settle, or respond to any customs, port, immigration, maritime authority, or regulatory claim without the Principal’s prior written instructions.\r\n"
				+ "     j) Provide inbound-outbound clearance for each vessel.\r\n" + "\r\n"
				+ "\r\n"
				+ "						2.5 The Agent shall have no authority to conclude or sign any charter party, slot charter, settlement, litigation undertaking, or other binding agreement on behalf of the Principal without the Principal’s prior written approval. Any commitment made in breach of this Article shall be null and void and for the sole account of the Agent.\r\n"
				+ "\r\n"
				+ "						2.6 The Agent shall not appoint sub-agents or delegate any responsibilities without prior written approval.\r\n"
				+ "\r\n" + "						ARTICLE 3 – RESPONSIBILITIES OF THE AGENT\r\n" + "\r\n"
				+ "						3.1. The Agent shall: \r\n"
				+ "     a) Actively solicit container bookings primarily for the Principal within the Territory and make all reasonable efforts to maximize the container volume shipped under the Principal's control. \r\n"
				+ "     b) The Agent shall ensure the accurate and timely issuance of the Principal’s Bill of Lading upon request of the customer strictly in accordance with the Principal’s standard terms and systems and shall not issue any House Bill of Lading or equivalent document in its own name.\r\n"
				+ "     c) Collect all freight charges, surcharges, and ancillary costs in accordance with the Principal’s instructions and prevailing rate sheets, and issue appropriate official receipts and confirmations to customers. \r\n"
				+ "     d) Maintain full and proper records of all bookings, freight collections, and disbursements in formats acceptable to the Principal, and submit accurate and itemized Statements of Account to the Principal by the 5th day of each calendar month, without delay. \r\n"
				+ "     e) The Agent shall maintain a separate bank account dedicated solely to the Principal’s freight collections. Such account shall not be commingled with the Agent’s own funds and shall remain subject to inspection and verification by the Principal at any time.\r\n"
				+ "     f) Remit all collected funds to the designated bank account of the Principal within fifteen (15) calendar days from the Statement of Account date, along with a remittance report and "

				, bf14));

		document.add(bodyPage4);
		addFooter(document, writer, new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 139)),
				new Font(FontFamily.HELVETICA, 9, Font.NORMAL, new BaseColor(0, 0, 139)));
		document.add(new Paragraph(" "));

		document.newPage();
		// ---------- BODY PAGE 5----------
		addHeader(document, writer, pdfPath,request);

		document.add(new Paragraph(" "));

		Paragraph bodyPage5 = new Paragraph();
		bodyPage5.setAlignment(Element.ALIGN_JUSTIFIED);

		// First part
		bodyPage5.add(new Chunk("\r\n"
				+ "      supporting transaction details. All such monies shall be held by the Agent in trust for the Principal and shall not be used for the Agent’s own purposes.\r\n"

				+ "    g) Provide timely market intelligence reports, including competitor analysis, slot rate trends, competitors vessel trends, regulatory changes, and any event that may have commercial, operational, or reputational implications for the Principal. \r\n"

				+ "    h) Handle all customer inquiries, disputes, and complaints in a professional manner, with written updates to the Principal, and shall escalate any matter involving cargo damage, delay, customs dispute, or legal risk to the Principal within twenty-four (24) hours. \r\n"

				+ "    i) Liaise and coordinate with local service providers such as terminals, depots, hauliers, and customs authorities to ensure uninterrupted service delivery, and inform the Principal immediately of any service disruption. \r\n"

				+ "    j) Agents shall liaise with the Port for safe berthing / unberthing of the vessels and to ensure smooth operations for loading / unloading. The agent undertakes to pass on to the principal all rebates and discounts secured from the vendors, suppliers and contractors against the services covered under this agreement.\r\n"

				+ "    k) Assist, strictly upon the Principal’s prior written instructions and at the Principal’s expense, in arranging vessel or equipment surveys, repairs, fumigation, dry-docking, or other maintenance services as may be required during port calls within the Territory. The Agent shall not incur any commitments, orders, or expenses for such services without the Principal’s express authorization.\r\n"

				+ "    l) Ensure full cooperation with the Principal in audits, surveys, inspections, and compliance checks as may be initiated by the Principal or any competent authority. \r\n"

				+ "    m) The Agent shall permit duly authorized officers or auditors of the Principal reasonable access to the Agent’s premises and records for inspection and verification of all matters relating to this Agreement.\r\n"

				+ "    n) Adhere to all standard operating procedures (SOPs), commercial guidelines, and compliance protocols issued by the Principal from time to time, including timely acknowledgment and implementation of such instructions. \r\n"

				+ "    o) Refrain from making any representations, promises, or assurances to third parties, including customers and suppliers, that deviate from the terms and conditions authorized by the Principal. \r\n"
				+ "    p) Provide inbound-outbound clearance for each vessel.\r\n"
				+ "    q) Submit monthly performance reports detailing volumes booked, issues encountered, customer feedback, and collection status.\r\n"
				+ "\r\n"
				+ "3.2. The Agent shall ensure that all transactions, representations, communications, and actions made or undertaken on behalf of the Principal are in strict compliance with applicable local laws, international shipping regulations, and the ethical standards of the Principal. The Agent shall not ",
				bf14));

		document.add(bodyPage5);
		addFooter(document, writer, new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 139)),
				new Font(FontFamily.HELVETICA, 9, Font.NORMAL, new BaseColor(0, 0, 139)));
		document.add(new Paragraph(" "));
		document.newPage();
		// ---------- BODY PAGE 6----------
		addHeader(document, writer, pdfPath,request);

		Paragraph bodyPage6 = new Paragraph();
		bodyPage6.setAlignment(Element.ALIGN_JUSTIFIED);

		// First part
		bodyPage6.add(new Chunk(
				"     engage in any practice which may subject the Principal to legal or reputational liability, and shall promptly notify the Principal of any changes in port tariffs, statutory requirements, or regulations that may materially affect the Principal’s operations in the Territory.\r\n"
						+ "\r\n"
						+ "3.3. The Agent shall not use the Principal’s name, trade name, logo, trademarks, documents, or proprietary materials except solely in connection with the services expressly permitted under this Agreement and shall refrain from any representation that implies ownership of or control over the Principal’s operations. Any such use shall cease immediately upon termination or expiration of this Agreement.\r\n"
						+ "\r\n"
						+ "3.4. The Agent shall, at all times, act in good faith and shall not act in a manner that may directly or indirectly conflict with the interests of the Principal.\r\n"
						+ "\r\n"
						+ "3.5. The Agent shall notify the Principal of any material breach, potential claim, legal notices, regulatory inspection, or adverse action arising from their activities within twenty-four (24) hours of becoming aware.\r\n"
						+ "\r\n"
						+ "3.6. The Agent shall retain all shipping, collection, and customer documentation for a minimum period of five (5) years or such longer period as may be required by applicable law or the principal’s instructions.\r\n"
						+ "\r\n"
						+ "3.7. The Agent shall submit to the Principal, upon request and without delay, copies of all correspondence, communications, agreements, contracts, memoranda of understanding, leases, or purchase orders that are entered into on behalf of the Principal, whether with prior written approval or as part of authorized agency services and shall not enter into any agreements, contracts, memoranda of understanding, or purchase orders binding the Principal without prior written approval.\r\n"
						+ "\r\n"
						+ "3.8 The Agent shall immediately notify the Principal of any changes to vessel ETA/ETD, port or operational issues, authority interventions, crew matters, and any other operational disruptions. The Agent shall also provide an update during vessel calls, including the Statement of Facts (SOF) and progress/status updates through the Principal’s authorized channels of communications.\r\n"
						+ "\r\n"
						+ "3.9 The Agent shall submit Proforma Disbursement Accounts (PDAs) for the Principal’s approval prior to incurring any costs. Final Disbursement Accounts (FDAs), supported by original third-party invoices, shall be submitted within ten (10) days of vessel sailing. All disbursements shall be charged at actual cost and without any mark-up, unless the Principal has provided prior written authorisation.\r\n"
						+ "\r\n"
						+ "3.10 The Agent is authorised to withhold release until all freight, surcharges, demurrage and detention due to the Principal are settled, exercising any lien in the Principal’s name only.\r\n ",
				bf14));

		document.add(bodyPage6);
		addFooter(document, writer, new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 139)),
				new Font(FontFamily.HELVETICA, 9, Font.NORMAL, new BaseColor(0, 0, 139)));

		document.newPage();
		// ---------- BODY PAGE 7----------
		addHeader(document, writer, pdfPath,request);

		Paragraph bodyPage7 = new Paragraph();
		bodyPage7.setAlignment(Element.ALIGN_JUSTIFIED);

		// First part
		bodyPage7.add(new Chunk(" ARTICLE 4 – DUTIES OF THE PRINCIPAL\r\n" + "\r\n"
				+ "4.1. The Principal shall provide to the Agent: \r\n"
				+ "    a) Up-to-date rate sheets, sailing schedules, and specific instructions in relation to port calls, slot arrangements, space availability, and cargo booking limits. \r\n"
				+ "    b) Access to the documentation platform, EDI systems, and other operational tools and software as necessary for the Agent to discharge its duties efficiently. \r\n"
				+ "    c) Timely and commercially reasonable responses to all operational, documentation-related, and financial queries raised by the Agent, and shall provide necessary guidance where required. \r\n"
				+ "    d) Notification of any change in shipping terms, contract obligations, or business policy that may impact the Agent’s role.\r\n"
				+ "\r\n"
				+ "4.2. The Principal shall pay to the Agent the agreed renumeration and reimburse any duly approved local expenses as specified in Appendix A. All such payments shall be made to the Agent’s designated bank account as provided in Appendix B, subject to the Agent's fulfilment of its duties and submission of complete and accurate monthly Statements of Account and supporting documentation.\r\n"
				+ "\r\n"
				+ "4.3. All customer relationships, records, documents, booking data, and financial proceeds arising from the services of the Agent shall be the sole property of the Principal, and the Agent shall not assert any proprietary claim or lien over such information or revenue, whether during or after the term of this Agreement.\r\n"
				+ "\r\n"
				+ "4.4. The Principal shall be entitled to conduct periodic performance reviews, compliance assessments, and financial audits of the Agent, either directly or through appointed representatives, upon three (3) business days’ notice.\r\n"
				+ "\r\n"
				+ "4.5. The Principal shall have the right to instruct the Agent to cease acceptance of any particular customer, cargo type, or routing at its sole discretion, with immediate effect.\r\n"
				+ "\r\n"
				+ "4.6. The Principal shall be under no obligation to accept any booking or cargo proposed by the Agent and may refuse or modify such requests for commercial, legal, or operational reasons.\r\n"
				+ "\r\n"
				+ "4.7. The Principal shall have the right to unilaterally suspend or reduce the Agent’s scope of services at any time with fifteen (15) days’ notice, without compensation, should it deem such action commercially necessary.\r\n"
				+ "\r\n"
				+ "4.8. The Principal shall remain entitled to directly solicit and contract with customers within the Territory, without any obligation to notify or compensate the Agent, unless otherwise agreed in writing.\r\n",
				bf14));

		document.add(bodyPage7);
		addFooter(document, writer, new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 139)),
				new Font(FontFamily.HELVETICA, 9, Font.NORMAL, new BaseColor(0, 0, 139)));

		document.newPage();
		// ---------- BODY PAGE 8----------
		addHeader(document, writer, pdfPath,request);

		Paragraph bodyPage8 = new Paragraph();
		bodyPage8.setAlignment(Element.ALIGN_JUSTIFIED);

		// First part
		bodyPage8.add(new Chunk(
				"4.9. The Principal shall remain the sole and ultimate authority for all strategic, legal, and commercial decisions relating to the deployment of vessels, allocation of slot space, and routing of cargo within the network.\r\n"
						+ "\r\n" + "ARTICLE 5 – COMMISSION AND REMUNERATION\r\n" + "\r\n"
						+ "5.1. The Agent shall be paid a commission for services rendered as detailed in Appendix A.\r\n"
						+ "\r\n"
						+ "5.2. No commission shall be payable on empty repositioning cargo, personal effects, or any freight waived or reduced without Principal’s prior approval.\r\n"
						+ "\r\n"
						+ "5.3. Any applicable local tax on commission payments shall be borne by the Agent.\r\n"
						+ "\r\n" + "5.4. No expenses shall be reimbursed unless prior written approval is obtained.\r\n"
						+ "\r\n"
						+ "5.5. The Agent shall maintain clear, auditable accounts of all revenue collected on behalf of the Principal.\r\n"
						+ "\r\n" + "ARTICLE 6 – LIABILITY AND INDEMNITY\r\n" + "\r\n"
						+ "6.1. The Agent shall be fully liable for any damages, losses, or claims arising from negligence, misrepresentation, or willful misconduct by its staff, subcontractors, or affiliates.\r\n"
						+ "\r\n"
						+ "6.2. The Agent agrees to indemnify and hold harmless the Principal against all third-party claims, regulatory penalties, fines, damages, losses, costs, and expenses, including but not limited to those arising from any act, omission, negligence, misrepresentation, breach of duty, or willful misconduct of the Agent, its employees, sub-agents, or contractors.\r\n"
						+ "\r\n"
						+ "6.3. In the event of cargo claims or documentation errors, the Agent shall cooperate fully with the Principal and bear all resulting liabilities where fault is attributable.\r\n"
						+ "\r\n"
						+ "6.4. The aggregate liability cap shall not apply to losses arising from fraud, wilful misconduct, gross negligence, or loss/damage to containers/equipment.\r\n"
						+ "\r\n" + "ARTICLE 7 – DURATION AND TERMINATION\r\n" + "\r\n"
						+ "7.1. This Agreement shall come into effect on the Effective Date and remain valid for an initial period of one (1) year and shall be automatically renewed annually unless terminated earlier in accordance with the terms herein.\r\n"
						+ "\r\n"
						+ "7.2. Either Party may terminate this Agreement by providing not less than 30 days written notice.",
				bf14));

		document.add(bodyPage8);
		addFooter(document, writer, new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 139)),
				new Font(FontFamily.HELVETICA, 9, Font.NORMAL, new BaseColor(0, 0, 139)));

		document.newPage();
		// ---------- BODY PAGE 9----------
		addHeader(document, writer, pdfPath,request);

		document.add(new Paragraph(" "));

		Paragraph bodyPage9 = new Paragraph();
		bodyPage9.setAlignment(Element.ALIGN_JUSTIFIED);

		// First part
		bodyPage9.add(new Chunk(
				"7.3. The Principal shall have the right to terminate the Agreement immediately without compensation if: \r\n"
						+ "\r\n" + "    (a) The Agent breaches any material provision.\r\n"
						+ "    (b) The Agent engages in misconduct, misrepresentation, or dishonesty.\r\n"
						+ "    (c) The Agent fails to meet minimum performance standards for two consecutive quarters.\r\n"
						+ "    (d) The Agent becomes insolvent or subject to bankruptcy proceedings.\r\n"
						+ "    (e) The Agent does not work within the best interests of the the Principal.\r\n"
						+ "    (f) Overcharging, concealed rebates, or financial misrepresentation.\r\n" + "\r\n"
						+ "7.4. Upon termination, all pending remittances shall be settled within ten (10) days. The Agent shall cease using the Principal’s name and shall return or destroy all confidential materials.\r\n"
						+ "\r\n"
						+ "7.5. Termination shall not prejudice any accrued rights, liabilities or obligations existing prior to termination.\r\n"
						+ "\r\n" + "ARTICLE 8 – CONFIDENTIALITY\r\n" + "\r\n"
						+ "8.1. Each Party agrees to maintain confidentiality of all commercial, financial, and technical information exchanged.\r\n"
						+ "8.2. The Agent shall not disclose any of the Principal’s customer lists, pricing structures, operating procedures, or documentation to third parties.\r\n"
						+ "8.3. This obligation shall survive the termination of this Agreement for a period of two (2) years.\r\n"
						+ "\r\n" + "ARTICLE 9 – FORCE MAJEURE\r\n" + "\r\n"
						+ "9.1. Neither Party shall be liable for any delay or failure in performance resulting from events beyond reasonable control, including but not limited to war, embargo, port closures, pandemic, civil unrest, or acts of God.\r\n"
						+ "9.2. The affected Party shall notify the other within three (3) business days of the occurrence of such event.\r\n"
						+ "9.3. Performance under this Agreement shall be suspended during the period of force majeure. If the event continues for more than thirty (30) days, either Party may terminate this Agreement by written notice.\r\n"
						+ "\r\n" + "ARTICLE 10 – AUDIT RIGHTS",
				bf14));

		document.add(bodyPage9);
		addFooter(document, writer, new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 139)),
				new Font(FontFamily.HELVETICA, 9, Font.NORMAL, new BaseColor(0, 0, 139)));

		document.newPage();
		// ---------- BODY PAGE 10----------
		addHeader(document, writer, pdfPath,request);

		document.add(new Paragraph(" "));

		Paragraph bodyPage10 = new Paragraph();
		bodyPage10.setAlignment(Element.ALIGN_JUSTIFIED);

		// First part
		bodyPage10.add(new Chunk(
				"10.1. The Principal shall have the right to audit the Agent’s records pertaining to this Agreement, upon providing three (3) business days’ notice.\r\n"
						+ "10.2. The Agent shall provide full cooperation, access to relevant documentation, and permit interviews with staff if necessary.\r\n"
						+ "\r\n" + "ARTICLE 11 – NON-COMPETE AND NON-CIRCUMVENTION\r\n" + "\r\n"
						+ "11.1. The Agent shall not engage in activities with competing slot operators, vessel owners, or freight consolidators without the express written approval of the Principal.\r\n"
						+ "11.2. The Agent shall not circumvent the Principal or contact any of its clients or suppliers to offer competing services directly.\r\n"
						+ "11.3. This clause shall survive for twelve (12) months following termination of this Agreement.\r\n"
						+ "\r\n" + "ARTICLE 12 – NOTICES\r\n" + "\r\n"
						+ "12.1. All notices and communications shall be in writing and delivered via email and courier to the addresses specified below or as otherwise notified in writing:\r\n"
						+ "Principal: Marsa Liner Shipping LLC, Office No.1810, The Citadel Tower, Marasi Drive, Business Bay, Dubai, UAE. Attention: Mr. Ashok Pillay. Email: ashok@marsagrp.com\r\n"
						+ "SWIFT FLOW SHIPPING SERVICES LLC, Al Abraj St. Churchill Office Tower -18th Floor, Office,+971 52 7287534.\r\n"
						+ "\r\n" + "ARTICLE 13 – COMPLIANCE AND SANCTIONS\r\n" + "\r\n"
						+ "13.1. The Agent shall at all times comply with all applicable laws and regulations in the Territory and the United Arab Emirates, including those relating to anti-bribery, anti-corruption, anti-money laundering, data protection, export control laws, and trade sanctions.\r\n"
						+ "13.2. The Agent shall not engage in any transactions with, or provide services to, individuals or entities that are subject to sanctions imposed by the United Nations, the European Union, the United States Office of Foreign Assets Control (OFAC), or any applicable national authorities.\r\n"
						+ "13.3. The Agent shall maintain adequate policies and procedures to ensure compliance with international sanctions and trade controls and shall promptly notify the Principal of any actual or suspected violation.",
				bf14));

		document.add(bodyPage10);
		addFooter(document, writer, new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 139)),
				new Font(FontFamily.HELVETICA, 9, Font.NORMAL, new BaseColor(0, 0, 139)));
		document.add(new Paragraph(" "));

		document.newPage();
		// ---------- BODY PAGE 11----------
		addHeader(document, writer, pdfPath,request);

		document.add(new Paragraph(" "));

		Paragraph bodyPage11 = new Paragraph();
		bodyPage11.setAlignment(Element.ALIGN_JUSTIFIED);

		// First part
		bodyPage11.add(new Chunk(
				"13.4 If handling crew or customer personal data, the Agent shall comply with all applicable data protection laws, ensuring secure storage and transmission.\r\n"
						+ "13.5. The Principal shall have the right to immediately suspend or terminate this Agreement in the event of any breach of this Article without any obligation to compensate the Agent.\r\n"
						+ "\r\n" + "ARTICLE 14 – INSURANCE AND EQUIPMENT HANDLING\r\n" + "\r\n"
						+ "14.1. If the Agent is involved in handling the Principal’s equipment or is responsible for storage or inland movements, the Agent shall procure and maintain, at its sole expense, valid general liability insurance, cargo liability coverage, professional indemnity/errors & omissions insurance, and any legally required insurance policies in adequate amounts, and shall provide evidence of such cover upon request by the Principal.\r\n"
						+ "14.2. Any containers, chassis, or other equipment owned or leased by the Principal and placed under the Agent’s control shall remain the exclusive property of the Principal. The Agent shall use such equipment solely in connection with the services under this Agreement.\r\n"
						+ "14.3. The Agent shall be fully responsible for reporting, safeguarding, and tracking the Principal’s equipment. Loss, damage, or misuse of equipment due to the Agent’s negligence shall be indemnified by the Agent.\r\n"
						+ "14.4. The Agent shall notify the Principal immediately upon identification of idle containers in depots or terminals exceeding agreed thresholds. Failure to notify may result in storage cost recovery from the Agent.\r\n"
						+ "\r\n" + "ARTICLE 15 – INTELLECTUAL PROPERTY AND CONFIDENTIAL MATERIALS\r\n" + "\r\n" + "\r\n"
						+ "15.1. All intellectual property, templates, rate sheets, documentation, branding, software, and proprietary materials provided by the Principal shall remain its sole and exclusive property.\r\n"
						+ "15.2. The Agent shall not reproduce, share, modify, or use the Principal’s intellectual property or documents for any purpose other than those expressly permitted under this Agreement.\r\n"
						+ "15.3. Upon termination of the Agreement, the Agent shall return all tangible materials and destroy any electronic or soft copies of confidential or proprietary content within seven (7) days and certify the same in writing.\r\n"
						+ "\r\n" + "ARTICLE 16 – TERMINATION AND TRANSITION\r\n" + "\r\n"
						+ " 16.1. Upon termination of this Agreement, the Agent shall immediately:",
				bf14));

		document.add(bodyPage11);
		addFooter(document, writer, new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 139)),
				new Font(FontFamily.HELVETICA, 9, Font.NORMAL, new BaseColor(0, 0, 139)));

		document.newPage();
		// ---------- BODY PAGE 9----------
		addHeader(document, writer, pdfPath,request);

		document.add(new Paragraph(" "));

		Paragraph bodyPage12 = new Paragraph();
		bodyPage12.setAlignment(Element.ALIGN_JUSTIFIED);

		// First part
		bodyPage12.add(new Chunk(
				"    a) Cease all representations as the Principal’s agent and reconcile and remit any outstanding balances due to the Principal;\r\n"
						+ "    b) Hand over all customer records, operational documents, and financial data relating to the Principal’s business; and\r\n"
						+ "    c) Fully cooperate with any replacement agent appointed by the Principal to ensure a smooth transition.\r\n"
						+ "\r\n"
						+ "16.2. The Principal shall have the right to withhold any unpaid commissions or remuneration if the Agent fails to complete the transition in good faith and in accordance with this Article.\r\n"
						+ "\r\n" + "ARTICLE 17 – DISPUTE ESCALATION PROCEDURE\r\n" + "\r\n"
						+ "17.1. Before resorting to legal or arbitration under Article 18, the Parties shall seek to resolve any dispute or difference in a spirit of cooperation.\r\n"
						+ "17.2. If a dispute arises, the aggrieved Party shall escalate the matter to the senior management of the other Party by written notice. The Parties shall meet (in person or virtually) within ten (10) business days of such notice.\r\n"
						+ "17.3. If the dispute is not resolved within thirty (30) calendar days of escalation, either Party may initiate arbitration proceedings as provided under Article 18.\r\n"
						+ "\r\n" + "ARTICLE 18 – GOVERNING LAW AND DISPUTE RESOLUTION\r\n" + "\r\n"
						+ "18.1. This Agreement shall be governed by and construed in accordance with the laws of the United Arab Emirates.\r\n"
						+ "18.2. In the event of any dispute, controversy, or claim arising out of or in connection with this Agreement, the Parties shall first attempt to resolve the matter amicably in accordance with the escalation procedure set out in Article 17.\r\n"
						+ "18.3. If the dispute cannot be resolved amicably within thirty (30) calendar days, the aggrieved Party may elect to: \r\n"
						+ "    a) refer the dispute to arbitration before the Dubai International Arbitration Centre (DIAC), in accordance with its Rules\r\n"
						+ "    b) initiate legal proceedings before the competent civil courts of Dubai, United Arab Emirates.\r\n"
						+ "18.4. The seat of arbitration shall be Dubai, UAE, the language of arbitration shall be English, and any arbitral award shall be final and binding. Where court proceedings are chosen, the Dubai Courts shall have exclusive jurisdiction.",
				bf14));

		document.add(bodyPage12);
		addFooter(document, writer, new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 139)),
				new Font(FontFamily.HELVETICA, 9, Font.NORMAL, new BaseColor(0, 0, 139)));

		document.newPage();
		// ---------- BODY PAGE 9----------
		addHeader(document, writer, pdfPath,request);

		document.add(new Paragraph(" "));

		Paragraph bodyPage13 = new Paragraph();
		bodyPage13.setAlignment(Element.ALIGN_JUSTIFIED);

		// First part
		bodyPage13.add(new Chunk(
				"18.5. The foregoing options shall be available at the discretion of the Principal. The Agent expressly agrees that the Principal shall have the first right to elect the forum for resolution of any dispute.\r\n"
						+ "\r\nARTICLE 19 – SEVERABILITY\r\n"
						+ "If any provision of this Agreement is found to be invalid or unenforceable, such provision shall be severed, and the remainder of this Agreement shall remain in full force and effect.\r\n"
						+ "\r\nARTICLE 20 – ENTIRE AGREEMENT AND AMENDMENTS\r\n"
						+ "20.1. This Agreement represents the entire understanding between the Parties and supersedes all prior agreements, representations, or understandings, whether written or oral.\r\n"
						+ "20.2. Any amendments to this Agreement shall be valid only if made in writing and signed by both Parties.\r\n"
						+ "\r\nIN WITNESS WHEREOF, the Parties have caused this Agreement to be executed by their duly authorized representatives as of the date first above written.\r\n\r\n",
				bf14));
		document.add(bodyPage13);

		// === Signature Section Table ===
		PdfPTable signatureTable = new PdfPTable(2);
		signatureTable.setWidthPercentage(100);
		signatureTable.setSpacingBefore(20f);
		signatureTable.setWidths(new float[] { 1, 1 });

		Font normal = new Font(Font.FontFamily.HELVETICA, 11);

		String leftText = "FOR MARSALINER OCEAN SHIPPING LLC:\n\n" + "Name: \n" + "Title: \n" + "Signature: \n" + "Date: ";

		String rightText = "FOR [" + mainList.get(0).getAgent() + "]:\n\n" + "Name: \n" + "Title: \n" + "Signature: \n" + "Date: ";

		PdfPCell leftCell = new PdfPCell(new Phrase(leftText, normal));
		leftCell.setBorder(Rectangle.NO_BORDER);
		leftCell.setPadding(5f);

		PdfPCell rightCell = new PdfPCell(new Phrase(rightText, normal));
		rightCell.setBorder(Rectangle.NO_BORDER);
		rightCell.setPadding(5f);

		signatureTable.addCell(leftCell);
		signatureTable.addCell(rightCell);

		document.add(signatureTable);

		addFooter(document, writer, new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 139)),
				new Font(FontFamily.HELVETICA, 9, Font.NORMAL, new BaseColor(0, 0, 139)));
		document.add(new Paragraph(" "));

		document.newPage();
		// ---------- BODY PAGE 9----------
		addHeader(document, writer, pdfPath,request);

		document.add(new Paragraph(" "));

		Paragraph bodyPage14 = new Paragraph();
		bodyPage14.setAlignment(Element.ALIGN_JUSTIFIED);

		// First part
		bodyPage14
				.add(new Chunk("ANNEXURE – I \r\n" + "\r\n" + "Remuneration Schedule (Marsa Liner Shipping LLC) \r\n" +

						"Effective Date: 19 SEPTEMBER 2025 \r\n" +

						"It is mutually agreed between Marsa Liner Shipping LLC (the “Principal”) and [Agent Company Name] (the “Agent”) that agency remuneration payable under Article 5 shall be as follows: \r\n"
						+

						"A. Port-Call Remuneration (choose the higher per port call) \r\n" + "\r\n"
						+ "Higher of the following: \r\n" + "\r\n"
						+ "1. Agency Fee – USD "+ mainList.get(0).getAgencyFee()+"per port call for Marsa-operated vessels. \r\n" + "\r\n"
						+ "2. Agency Commission per Container loaded/discharged on Marsa account (including boxes carried on Marsa and third-party vessels on Marsa account): \r\n"
						+ "\r\n" + "Laden Exports: USD "+ mainList.get(0).getLadenExports()+"/ box \r\n" + "\r\n" + "Laden Imports: USD "+ mainList.get(0).getLadenImports()+"/ box" + "\r\n"
						+ "Empty Exports: USD "+ mainList.get(0).getEmptyExports()+"/ box \r\n" + "\r\n" + "Empty Imports: USD "+ mainList.get(0).getEmptyImports()+"/ box  " + "\r\n"
						+ "B. Fixed Allowances (per call/vessel, as stated) \r\n" + "\r\n"
						+ "2. Agency Communication: USD  "+ mainList.get(0).getAgencyCommunication()+" per vessel (Optional) \r\n" + "\r\n"
						+ "3. Conveyance: USD  "+ mainList.get(0).getConveyance()+" per call (Optional) \r\n" + "\r\n"
						+ "4. Other Expenses: At actuals, subject to prior written approval of the Principal (supporting proof to be provided) \r\n"
						+ "\r\n" + "C. Crew Handling (if applicable) \r\n" + "\r\n"
						+ "In addition to the above remuneration, the Agent shall be entitled to a service charge of USD  "+ mainList.get(0).getServiceCharge()+" per person along with the actual costs for the extra charges in relation to the crew sign-on / sign-off on Marsa-operated vessels. \r\n"
						+ "\r\n"
						+ "Note: No other agency expenses beyond the items listed above shall be considered in the Disbursement Account (D.A.) unless otherwise agreed in writing by the Principal.  ",
						bf14));

		document.add(bodyPage14);
		addFooter(document, writer, new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 139)),
				new Font(FontFamily.HELVETICA, 9, Font.NORMAL, new BaseColor(0, 0, 139)));
		document.add(new Paragraph(" "));

		document.newPage();
		// ---------- BODY PAGE 9----------
		addHeader(document, writer, pdfPath,request);

		document.add(new Paragraph(" "));

		Paragraph bodyPage15 = new Paragraph();
		bodyPage15.setAlignment(Element.ALIGN_JUSTIFIED);

		// First part
		String agentDetails = "";

		if (bankList != null && !bankList.isEmpty()) {
		    agentDetails =
		            "Company Name: "+mainList.get(0).getAgent()+ " \r\n"
		          + "Bank Name: " + bankList.get(0).getBankName() + " \r\n"
		          + "Account Number (USD): " + bankList.get(0).getBankNo() + " \r\n"
		          + "SWIFT Code: " + bankList.get(0).getSwiftCode() + " \r\n";
		} else {
		    agentDetails =
		            "Company Name: \r\n"
		          + "Bank Name:  \r\n"
		          + "Account Number (USD):  \r\n"
		          + "SWIFT Code:  \r\n";
		}

		String content =
		        "APPENDIX B – BANKING DETAILS FOR REMITTANCE \r\n\r\n"
		      + "1. Principal's Bank Account Details (For Freight Collections):\r\n\r\n"
		      + "Company Name: Marsa Liner Shipping LLC \r\n"
		      + "Bank Name: EMIRATES NBD \r\n"
		      + "Account Number (USD): 1025810767502 \r\n"
		      + "SWIFT Code: EBILAEAD \r\n"
		      + "Bank Address: JUMEIRA LAKE TOWER, DUBAI - UAE \r\n\r\n"
		      + "2. Agent's Bank Account Details (For Commission and Reimbursements):\r\n"
		      + agentDetails;

		bodyPage15.add(new Chunk(content, bf14));


		document.add(bodyPage15);
		addFooter(document, writer, new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 139)),
				new Font(FontFamily.HELVETICA, 9, Font.NORMAL, new BaseColor(0, 0, 139)));
		document.add(new Paragraph(" "));
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		
		bean.setMainList(mainList);
		bean.setBankList(bankList);
		
		UserLog userLog = userlogDao.agencyAgreementLogForInsert(bean, bean.getAgentNumber(), userDetails.getUserId());


		bean.setSuccess(true);
		document.close();
		writer.close();
		return bean;
	}

	private static void insertCellNEW(PdfPTable table, String text, int align, int colspan, Font font) {
		PdfPCell cell = new PdfPCell(new Phrase(text != null ? text.trim() : "", font));
		cell.setHorizontalAlignment(align);
		cell.setColspan(colspan);
		cell.setBorder(PdfPCell.NO_BORDER);
		table.addCell(cell);
	}

	private void insertCellNEW(PdfPTable table, String text, int align, int colspan, Font font, float padding) {
		PdfPCell cell = new PdfPCell(new Phrase(text, font));
		cell.setHorizontalAlignment(align);
		cell.setColspan(colspan);
		cell.setPadding(padding);
		cell.setBorder(Rectangle.NO_BORDER); // Optional: remove border if you want
		table.addCell(cell);
	}

	private PdfPCell noBorderCell(String text, Font font) {
		PdfPCell cell = new PdfPCell(new Phrase(text, font));
		cell.setBorder(Rectangle.NO_BORDER);
		return cell;
	}

	private PdfPCell noBorderCell(String text, Font font, float leftPadding) {
		PdfPCell cell = noBorderCell(text, font);
		cell.setPaddingLeft(leftPadding);
		return cell;
	}

	private void addHeader(Document document, PdfWriter writer, String filePath, HttpServletRequest request) throws Exception {
		// Create a one-column table (only the logo)
		PdfPTable headerTable = new PdfPTable(1);
		headerTable.setWidthPercentage(100);
		headerTable.getDefaultCell().setBorder(Rectangle.NO_BORDER);

		Image logo = null;
		ServletContext context1 = request.getServletContext();
		
		String logoImage = context1.getRealPath("/img/marsaLogo.png");
		
		logo = Image.getInstance(logoImage);

		logo.scaleToFit(150f, 50f);

		PdfPCell logoCell = new PdfPCell(logo);
		logoCell.setBorder(Rectangle.NO_BORDER);
		logoCell.setHorizontalAlignment(Element.ALIGN_CENTER);
		headerTable.addCell(logoCell);

		headerTable.setTotalWidth(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin());
		headerTable.writeSelectedRows(0, -1, document.leftMargin(), document.getPageSize().getTop() - 10,
				writer.getDirectContent());
	}

	private void addFooter(Document document, PdfWriter writer, Font boldBlue, Font normalBlue) throws Exception {
		PdfPTable footerTable = new PdfPTable(1);
		footerTable.setTotalWidth(document.getPageSize().getWidth() - document.leftMargin() - document.rightMargin());
		footerTable.getDefaultCell().setBorder(Rectangle.NO_BORDER);

		// === Top Row: Blue Lines + Company Name ===
		PdfPTable titleTable = new PdfPTable(3);
		titleTable.setWidths(new float[] { 2f, 3f, 2f });
		titleTable.setWidthPercentage(100);
		titleTable.getDefaultCell().setBorder(Rectangle.NO_BORDER);

		// Left blue line
		PdfPCell leftLine = new PdfPCell();
		leftLine.setBorder(Rectangle.BOTTOM);
		leftLine.setBorderColor(new BaseColor(0, 51, 153)); // dark blue
		leftLine.setBorderWidth(1f);
		leftLine.setHorizontalAlignment(Element.ALIGN_LEFT);
		titleTable.addCell(leftLine);

		// Company name (center)
		PdfPCell companyCell = new PdfPCell(new Phrase("Marsa Liner Shipping LLC", boldBlue));
		companyCell.setHorizontalAlignment(Element.ALIGN_CENTER);
		companyCell.setBorder(Rectangle.NO_BORDER);
		titleTable.addCell(companyCell);

		// Right blue line
		PdfPCell rightLine = new PdfPCell();
		rightLine.setBorder(Rectangle.BOTTOM);
		rightLine.setBorderColor(new BaseColor(0, 51, 153));
		rightLine.setBorderWidth(1f);
		rightLine.setHorizontalAlignment(Element.ALIGN_RIGHT);
		titleTable.addCell(rightLine);

		footerTable.addCell(titleTable);

		// === Company Address and Contact Info ===
		insertCellNEW(footerTable,
				"Business Bay – The Citadel Office Tower, 18th Floor Office No. 1810 P.O Box 123246, Dubai U.A.E",
				Element.ALIGN_CENTER, 1, normalBlue);
		insertCellNEW(footerTable, "Tel. +971 4 834 6896, Email: enquiry@marsaocean.com", Element.ALIGN_CENTER, 1,
				normalBlue);

		if (footerTable.size() > 0) {
			footerTable.writeSelectedRows(0, -1, document.leftMargin(), 80, writer.getDirectContent());
		}
	}
	public static String getDayWithSuffix(int day) {
	    if (day >= 11 && day <= 13) {
	        return day + "th";
	    }
	    switch (day % 10) {
	        case 1:  return day + "st";
	        case 2:  return day + "nd";
	        case 3:  return day + "rd";
	        default: return day + "th";
	    }
	}

	@Override
	public List<agencyAgreementBean> getagencyAgreementlist() {
		// TODO Auto-generated method stub
		return agencyAgreementDao.getagencyAgreementlist();	}

	@Override
	public agencyAgreementBean agencyAgreementSave(agencyAgreementBean bean, HttpServletRequest request) {
		return agencyAgreementDao.agencyAgreementSave(bean);	
		
	}

	@Override
	public boolean delete(String agentAgreementId) {
		// TODO Auto-generated method stub
		return agencyAgreementDao.delete(agentAgreementId);	
	}

	@Override
	public agencyAgreementBean getedit(String agentAgreementId) {
		// TODO Auto-generated method stub
		return agencyAgreementDao.getedit(agentAgreementId);	
	}

	@Override
	public agencyAgreementBean update(agencyAgreementBean agencyAgreementBean) {
		// TODO Auto-generated method stub
		return agencyAgreementDao.update(agencyAgreementBean);	
	}

	@Override
	public void agencyAgreementdraftPDF(agencyAgreementBean bean, String pdfName, String pdfPath,
	                                    HttpServletRequest request) {
		
		List<agencyAgreementNVOBean> mainList = new ArrayList<agencyAgreementNVOBean>();


		mainList = jdbcTemplate.query(agencyAgreementQueryUtil.getAgentNVOList, new Object[] { bean.getAgentNumber() },
				new BeanPropertyRowMapper<agencyAgreementNVOBean>(agencyAgreementNVOBean.class));
	    try {

	        ClassPathResource resource =
	                new ClassPathResource("reportHeader/Agency_Agreement_Draft.docx");

	        InputStream fis = resource.getInputStream();
	        XWPFDocument document = new XWPFDocument(fis);

	        String dateStr = mainList.get(0).getDisDate();
	        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

	        Date date = sdf.parse(dateStr);
	        Calendar cal = Calendar.getInstance();
	        cal.setTime(date);

	        SimpleDateFormat sdf1 = new SimpleDateFormat("MMMM");
	        String monthName = sdf1.format(cal.getTime());
	        int day = cal.get(Calendar.DAY_OF_MONTH);
	        String dayWithSuffix = getDayWithSuffix(day);
	        int month = cal.get(Calendar.MONTH) + 1; 
			int year = cal.get(Calendar.YEAR);
			SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd"); // change if needed
			SimpleDateFormat outputFormat = new SimpleDateFormat("dd-MM-yyyy");

			Date disDate = inputFormat.parse(mainList.get(0).getDisDate());
			String formattedDisDate = outputFormat.format(disDate);


	        Map<String, String> values = new HashMap<>();
	        values.put("${AGENT}", mainList.get(0).getAgent() +"\r\n" );
	        values.put("${MonthDate}", dayWithSuffix+" " + monthName +" " + year);
	        values.put("${agrDate}", formattedDisDate);
	        values.put("${incorp}", mainList.get(0).getIncorporatedIn());
	        values.put("${regoff}", mainList.get(0).getRegisteredOffice());
	        values.put("${agtAct}", mainList.get(0).getAgentActivities());
	        values.put("${loCur}", mainList.get(0).getLocalCurrency());
	        values.put("${princAct}", mainList.get(0).getPrincipalActivities());
	        values.put("${contDmg}", mainList.get(0).getContainerDamage());
	        values.put("${inPort}", mainList.get(0).getInlandPorts());
	      
	        values.put("${contactPerson}",mainList.get(0).getContactPerson());
	        values.put("${designation}",mainList.get(0).getDesignation());
	        values.put("${address}",mainList.get(0).getAddress());
	        values.put("${email}",mainList.get(0).getEmail());
	        values.put("${phone}",mainList.get(0).getPhone());

	        values.put("${importComm}",mainList.get(0).getImportCommission());
	        values.put("${exportComm}",mainList.get(0).getExportCommission());
	        values.put("${crossTrade}",mainList.get(0).getCrossTrade());
	        values.put("${transshipment}",mainList.get(0).getTransshipment());
	        values.put("${demurrageComm}",mainList.get(0).getDemurrageCommission());
	        values.put("${reducedDetentionComm}",mainList.get(0).getReducedDetentionCommission());
	        values.put("${agencyFee}", mainList.get(0).getAgencyFee());
	        values.put("${ladenExp}", mainList.get(0).getLadenExports());
	        values.put("${ladenImp}", mainList.get(0).getLadenImports());
	        values.put("${emptyExp}", mainList.get(0).getEmptyExports());
	        values.put("${emptyImp}", mainList.get(0).getEmptyImports());
	        values.put("${agencyComm}", mainList.get(0).getAgencyCommunication());
	        values.put("${conveyance}", mainList.get(0).getConveyance());
	        values.put("${serviceCharge}", mainList.get(0).getServiceCharge());
	        // Appendix II - Agent's Bank Account Details (from Excel import).
	        // replaceInParagraph already coalesces null values to "".
	        values.put("${bankName}",    mainList.get(0).getBankName());
	        values.put("${accountNo}",   mainList.get(0).getAccountNo());
	        values.put("${swiftCode}",   mainList.get(0).getSwiftCode());
	        values.put("${bankAddress}", mainList.get(0).getBankAddress());
	        // FIXED REPLACER
	        replacePlaceholders(document, values);

	        String outputFile = pdfName + ".docx";
	        FileOutputStream fos = new FileOutputStream(outputFile);
	        document.write(fos);

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

			UserLog userLog = userlogDao.agencyAgreementLogForInsert(mainList.get(0), bean.getAgentNumber(), userDetails.getUserId());

	        fos.close();
	        fis.close();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}


	private void replacePlaceholders(XWPFDocument document, Map<String, String> values) {

	    // paragraphs
	    for (XWPFParagraph paragraph : document.getParagraphs()) {
	        replaceInParagraph(paragraph, values);
	    }

	    // tables
	    for (XWPFTable table : document.getTables()) {
	        for (XWPFTableRow row : table.getRows()) {
	            for (XWPFTableCell cell : row.getTableCells()) {
	                for (XWPFParagraph paragraph : cell.getParagraphs()) {
	                    replaceInParagraph(paragraph, values);
	                }
	            }
	        }
	    }
	}
	private void replaceInParagraph(XWPFParagraph paragraph, Map<String, String> values) {

	    String text = paragraph.getText();

	    // 🔒 Guard: empty or null paragraph text
	    if (text == null || text.isEmpty()) {
	        return;
	    }

	    boolean changed = false;

	    for (Map.Entry<String, String> e : values.entrySet()) {

	        String key = e.getKey();
	        String value = e.getValue();

	        // 🔒 Guard: null keys
	        if (key == null) continue;

	        // 🔒 Guard: null values
	        if (value == null) value = "";

	        if (text.contains(key)) {
	            text = text.replace(key, value);
	            changed = true;
	        }
	    }

	    if (!changed) return;

	    // remove all runs
	    int numRuns = paragraph.getRuns().size();
	    for (int i = numRuns - 1; i >= 0; i--) {
	        paragraph.removeRun(i);
	    }

	    // add single clean run
	    XWPFRun run = paragraph.createRun();
	    run.setText(text);
	    run.setColor("000000"); // black text
	}


	@Override
	public List<agencyAgreementBean> getagencyAgreementlistNVO() {
		// TODO Auto-generated method stub
		return agencyAgreementDao.getagencyAgreementlistNVO();	

	}

	@Override
	public agencyAgreementBean agencyAgreementSaveNVO(agencyAgreementBean bean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return agencyAgreementDao.agencyAgreementSaveNVO(bean);	

	}


	@Override
	public boolean deleteNVO(String agentAgreementId) {
		// TODO Auto-generated method stub
		return agencyAgreementDao.deleteNVO(agentAgreementId);	
	}

	@Override
	public agencyAgreementBean geteditNVO(String agentAgreementId) {
		// TODO Auto-generated method stub
		return agencyAgreementDao.geteditNVO(agentAgreementId);	
		}

	@Override
	public agencyAgreementBean updateNVO(agencyAgreementBean agencyAgreementBean) {
		// TODO Auto-generated method stub
		return agencyAgreementDao.updateNVO(agencyAgreementBean);	
	}



	@Override
	public List<agencyAgreementResultBean> getAgentList() {
	    return agencyAgreementDao.getAgentList();
	}



}
