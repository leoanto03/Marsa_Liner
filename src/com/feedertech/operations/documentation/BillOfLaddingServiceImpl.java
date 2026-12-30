package com.feedertech.operations.documentation;

import java.awt.Color;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import javax.sql.DataSource;

import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.ContainerInvoiceReportBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ContainerInvoiceReportQueryUtil;
import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.html.simpleparser.HTMLWorker;
import com.lowagie.text.html.simpleparser.StyleSheet;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

@Service
public class BillOfLaddingServiceImpl implements BillOfLaddingService {

	@Autowired
	BillOfLaddingDAO objBillOfLaddingDAO;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	DataSource dataSource;

	@Override
	public String GeneratedBLPDFformat(BillOfLaddingBean objbean, String pdfFile, String image1) {
		Properties pr = System.getProperties();
		// BillOfLaddingBean billofLading = new BillOfLaddingBean();
		String billNo = objbean.getBillNo();
		String path2 = "C://invoice//";
		ArrayList slotlist = new ArrayList();
		slotlist = getslotmsghdr(objbean.getVoyage(), objbean.getBillNo(), objbean.getPol(), objbean.getFpod(), image1);

		File fc = new File(path2);
		if (fc.exists()) {

		} else {
			fc.mkdirs();
		}
		try {
			Document document = new Document(PageSize.A4, 2, 2, 2, 2);
			Font font8 = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 13);
			/*
			 * Document document = new Document(); document.setPageSize(PageSize.A4);
			 */
			// pdfFile = "/home/paragon-anandan/Downloads/Anandh/2017/billofladding";
			PdfWriter.getInstance(document, new FileOutputStream(pdfFile + "/BillOfLadding.pdf"));
			document.open();
			String compid = getcompid(objbean.getVoyage());
			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			// String locationId = "C0003";
			String locationId = compid;
			System.out.println("Company_ID==>" + locationId);
			document.newPage();
			// document = BLPdf(document, path2, objbean, "C0003", image1);
			document = BLPdf(document, path2, objbean, locationId, image1);
			document = generatetermsString(document, tableFont);
			if (!slotlist.isEmpty() && slotlist.size() != 0) {
				document.newPage();
				document = generatedcontainerdoc2(document, slotlist);
			}
			document.close();

		} catch (DocumentException de) {
			System.err.println(de.getMessage());
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		} catch (Exception e) {
			System.err.println(e);
		}

		// step 5: we close the document
		// document.close();
		return billNo;

	}

	public LoadingSummaryContainerBean valuesToLoad(String blNo) {
		LoadingSummaryContainerBean objLoadingSummaryBean = null;

		String Query = "select bl.BL_NO,lo.LOADING_ID,lo.MLO, "
				+ " lo.POL,trim(lo.PORT_SEQUENCE) as PORT_SEQUENCE,lo.POD,lo.POD_SEQ,lo.FPOD,lo.STACK_type	,lo.SLOT_CODE, "
				+ " lo.SUBSLOT from loading_summary lo , BILL_OF_LADING_HDR bl where bl.loading_no=lo.LOADING_ID and bl.bl_no = '"
				+ blNo + "'";

		List<Map<String, Object>> rows = jdbcTemplate.queryForList(Query);
		if (rows.size() != 0) {
			for (Map<String, Object> row : rows) {
				objLoadingSummaryBean = new LoadingSummaryContainerBean();
				objLoadingSummaryBean.setDefaultcheckBoxId(false);

				objLoadingSummaryBean
						.setBlNo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("BL_NO"))));
				objLoadingSummaryBean
						.setLoadingId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("LOADING_ID"))));

				objLoadingSummaryBean.setMlo(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("MLO"))));
				objLoadingSummaryBean
						.setSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SLOT_CODE"))));
				objLoadingSummaryBean
						.setSubSlotId(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("SUBSLOT"))));

				String poldtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POL")));
				String polseq = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("PORT_SEQUENCE")));

				String poddtl = CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD")));
				objLoadingSummaryBean
						.setPodSequence(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("POD_SEQ"))));
				objLoadingSummaryBean
						.setFpod(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("FPOD"))));

				objLoadingSummaryBean
						.setStack(CommonExcelUtils.checkEmptyStringToHypen(String.valueOf(row.get("STACK_TYPE"))));

				polseq = polseq.replaceAll("\\s", "");
				objLoadingSummaryBean.setPol(poldtl);
				objLoadingSummaryBean.setPod(poddtl);
				objLoadingSummaryBean.setPortSequence(polseq);

			}

		}
		return objLoadingSummaryBean;

	}

	public ArrayList<ContainerInvoiceReportBean> getslotmsghdr(String voyageId, String blNo, String pol1, String pod1,
			String image1) {

		List<SlotMessageDtlBean> totSlotdtllist = new ArrayList<>();
		String cust = "", pol = "", pod = "", voyage = "";
		List<ContainerInvoiceReportBean> objSlotdtllist = new ArrayList<>();
		ArrayList<ContainerInvoiceReportBean> slotlist = null;
		// ArrayList<ContainerInvoiceReportBean> objSlotdtllist = new
		// ArrayList<ContainerInvoiceReportBean>();

		try {

			LoadingSummaryContainerBean loadingSummaryContainerBean = valuesToLoad(blNo);

			voyage = voyageId;
			String slotmsgquery = ContainerInvoiceReportQueryUtil.slotmessage_hdr + "  voyage_no='" + voyage
					+ "' and pol='" + loadingSummaryContainerBean.getPol() + "' and mlo_code='"
					+ loadingSummaryContainerBean.getMlo() + "'";

			if (!loadingSummaryContainerBean.getFpod().equals("-")) {
				slotmsgquery = slotmsgquery + " and POD = '" + loadingSummaryContainerBean.getFpod() + "'";
			} else {
				slotmsgquery = slotmsgquery + " and POD = '" + loadingSummaryContainerBean.getPod() + "'";
			}

			objSlotdtllist = jdbcTemplate.query(slotmsgquery + " and (BILL_NO = '" + blNo + "')",
					new BeanPropertyRowMapper<>(ContainerInvoiceReportBean.class));

			if (objSlotdtllist.size() == 0) {

				if (!loadingSummaryContainerBean.getPortSequence().equals("-")) {
					slotmsgquery = slotmsgquery + " and PORT_SEQUENCE = '"
							+ loadingSummaryContainerBean.getPortSequence() + "'";
				}

				if (!loadingSummaryContainerBean.getSlotId().equals("-")) {
					slotmsgquery = slotmsgquery + " and SLOT = '" + loadingSummaryContainerBean.getSlotId() + "'";
				}

				if (!loadingSummaryContainerBean.getSubSlotId().equals("-")) {
					slotmsgquery = slotmsgquery + " and (SUBSLOT = '" + loadingSummaryContainerBean.getSubSlotId()
							+ "' or SUBSLOT is null or SUBSLOT = '')";
				}

				String stack = loadingSummaryContainerBean.getStack();
				if (!stack.equals("-")) {
					if (CommonExcelUtils.checkEmptyString(stack).contains(",")) {
						stack = stack.trim().replaceAll(",", "','").replaceAll("\\s", "");
					}

					slotmsgquery = slotmsgquery + " and (STACK_TYPE in ('" + stack + "') or STACK_TYPE is null) ";
				}

				slotmsgquery = slotmsgquery + " and BILL_NO is null ";

				objSlotdtllist = jdbcTemplate.query(slotmsgquery,
						new BeanPropertyRowMapper<>(ContainerInvoiceReportBean.class));
			}

			slotlist = new ArrayList<>(objSlotdtllist);

			// }

		} catch (Exception e) {
			e.printStackTrace();
		}
		return slotlist;
	}

	public String getcompid(String voyageId) {
		String compid = jdbcTemplate.queryForObject(ContainerInvoiceReportQueryUtil.GET_compid,
				new Object[] { voyageId }, String.class);
		System.out.println("Company_ID+++++++++++++++++++++++++" + compid);
		return compid;

	}

	public String getShort(String mlo) {
		String mloShort = jdbcTemplate.queryForObject(ContainerInvoiceReportQueryUtil.GET_MLO_SHORT,
				new Object[] { mlo }, String.class);
		System.out.println("mloshsort+++++++++++++++++++++++++" + mloShort);
		return mloShort;
	}

	private Document BLPdf(Document document, String path2, BillOfLaddingBean billofLading, String locationId,
			String image1) throws DocumentException, IOException {
		try {

			Font tableFont = FontFactory.getFont("Helvetica", 7, Font.NORMAL, Color.black);
			Font tablesmall = FontFactory.getFont("Helvetica", 7, Font.NORMAL, Color.black);
			Font tableBold = FontFactory.getFont("Helvetica", 7, Font.BOLD, Color.black);
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			document.add(new Paragraph("\n"));
			PdfPTable pdfPTable = new PdfPTable(2);
			pdfPTable.getDefaultCell().setBorder(0);
			pdfPTable.setWidthPercentage(90f);
			float[] width = { 0.45f };
			PdfPTable nested1 = new PdfPTable(width);
			PdfPTable nested2 = new PdfPTable(width);
			PdfPCell nes1cell;
			if (billofLading.getShipper1().equalsIgnoreCase("ASIAN TIGER SHIPPING")
					|| billofLading.getShipper().equalsIgnoreCase("C00103")) {
				nes1cell = new PdfPCell(new Paragraph(
						"  Shipper\n\n " + billofLading.getShipper1() + "\n " + billofLading.getShipperAdd1() + "\n "
								+ billofLading.getShipperAdd2() + "\n Tel :" + billofLading.getShipperTeleNo(),
						tableFont));
			} else {
				nes1cell = new PdfPCell(new Paragraph("  Shipper\n\n " + billofLading.getShipper1(), tableFont));
			}

			nes1cell.setColspan(4);
			// nes1cell.setFixedHeight(70f);
			nested1.addCell(nes1cell);
			/*
			 * nes1cell = new PdfPCell(new Paragraph(new
			 * Paragraph("  Consignee(if 'To Order' so indicate)\n\n\n " +
			 * billofLading.getConsignee() +","+billofLading.getConsigneeMloAddrsDtl() + "",
			 * tableFont)));
			 */

			if (billofLading.getShipper1().equalsIgnoreCase("ASIAN TIGER SHIPPING")
					|| billofLading.getShipper().equalsIgnoreCase("C00103")) {
				nes1cell = new PdfPCell(new Paragraph(new Paragraph(
						"  Consignee(if 'To Order' so indicate)\n\n\n" + billofLading.getConsigneeMloAddrsDtl() + "",
						tableFont)));
			} else {
				nes1cell = new PdfPCell(new Paragraph(new Paragraph("  Consignee(if 'To Order' so indicate)\n\n\n"
						+ billofLading.getMloName() + "\n" + billofLading.getConsigneeMloAddrsDtl() + "", tableFont)));
			}
			nes1cell.setColspan(4);
			// nes1cell.setFixedHeight(80f);
			nested1.addCell(nes1cell);
			nes1cell = new PdfPCell(
					new Paragraph(new Paragraph("  NotifyParty\n\n\n " + billofLading.getNotify(), tableFont)));
			nes1cell.setColspan(4);
			// nes1cell.setFixedHeight(60f);
			nested1.addCell(nes1cell);

			nes1cell = new PdfPCell(
					new Paragraph(new Paragraph("  Sailing Date   :  " + billofLading.getSailDate(), tableFont)));
			nes1cell.setColspan(4);
			nes1cell.setFixedHeight(20f);
			nested1.addCell(nes1cell);

			PdfPTable pdfPTable11 = new PdfPTable(2);
			pdfPTable11.getDefaultCell().setBorder(0);
			PdfPCell nescell11 = new PdfPCell(
					new Paragraph("  Place of Receipt\n\n " + billofLading.getPol(), tableFont));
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
			PdfPTable pdfPTable1s = new PdfPTable(2);
			pdfPTable1s.getDefaultCell().setBorder(0);
			PdfPCell nescell1s = new PdfPCell(new Paragraph(
					"  Vessel: " + billofLading.getVessel() + ",\n \n Voyage: " + billofLading.getVoyage(), tableFont));
			// nescell1s.setPadding(0f);
			// nescell1s.setBorderColorLeft(Color.white);
			// nescell1s.setBorderColorTop(Color.white);
			// nescell1s.setBorderColorBottom(Color.white);
			nescell1s.setFixedHeight(30f);
			pdfPTable1s.addCell(nescell1s);
			nescell1s = new PdfPCell(new Paragraph("  Port of Discharge \n\n " + billofLading.getFpod(), tableFont));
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
			PdfPCell nes2cell = new PdfPCell(
					new Paragraph("  SERVICE BILL OF LADING  \n\n " + billofLading.getBillDate(), tableBold));
			// nes2cell.setColspan(4);
			nes2cell.setFixedHeight(20f);
			nested2.addCell(nes2cell);
			PdfPTable pdfPTable2 = new PdfPTable(2);
			pdfPTable2.getDefaultCell().setBorder(0);
			nes2cell = new PdfPCell(new Paragraph(
					"  Country of Origin  \n\n " + CommonExcelUtils.checkEmptyString(billofLading.getPlace()),
					tableFont));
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

			PdfPTable pdfPTable3 = new PdfPTable(2);
			pdfPTable3.getDefaultCell().setBorder(0);
			nes2cell = new PdfPCell(new Paragraph(
					"  F/Agent Name & Ref\n\n " + CommonExcelUtils.checkEmptyStringToHypen(billofLading.getAgent()),
					tableFont));
			// nes2cell.setColspan(3);
			nes2cell.setPadding(0);
			nes2cell.setFixedHeight(50f);
			pdfPTable3.addCell(nes2cell);
			nes2cell = new PdfPCell(new Paragraph(
					"  Shipper's Ref.\n\n " + CommonExcelUtils.checkEmptyStringToHypen(billofLading.getShipper1()),
					tableFont));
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

			if ("C0001".equals(locationId)) {

				Image jpg = Image.getInstance(image1);
				jpg.scaleAbsolute(180, 35);

				jpg.setAlignment(Image.MIDDLE);

				nes2cell = new PdfPCell(jpg);
				nes2cell.setPadding(0);
				nes2cell.setHorizontalAlignment(halign);
				nes2cell.setVerticalAlignment(valign);
				nes2cell.setFixedHeight(60f);
				pdfPTable4.addCell(nes2cell);

			} else if ("C0002".equals(locationId)) {
				Image jpg = Image.getInstance(image1);
				jpg.scaleAbsolute(180, 35);
				jpg.setAlignment(Image.MIDDLE);
				nes2cell = new PdfPCell(jpg);
				nes2cell.setPadding(0);
				nes2cell.setHorizontalAlignment(halign);
				nes2cell.setVerticalAlignment(valign);
				nes2cell.setFixedHeight(60f);
				pdfPTable4.addCell(nes2cell);

			} else if ("C0003".equals(locationId)) {

				Image jpg = Image.getInstance(image1);
				jpg.scaleAbsolute(180, 35);

				jpg.setAlignment(Image.MIDDLE);
				nes2cell = new PdfPCell(jpg);

				nes2cell.setPadding(0);
				nes2cell.setHorizontalAlignment(halign);
				nes2cell.setVerticalAlignment(valign);
				nes2cell.setFixedHeight(60f);
				pdfPTable4.addCell(nes2cell);

			}

//			if ("C0003".equals(locationId)) {
//				nes2cell = new PdfPCell(new Paragraph("  " + "79 ANSON ROAD #10-05 SINGAPORE 079906," + " Tel.: 6562233859" + " FAX: 6562233436",
//						tableFont));
//			} else {
			nes2cell = new PdfPCell(new Paragraph(
					"  " + "Building No.4, Third Floor, Bay square, Business Bay, Dubai , UAE" + " Tel.:04 2 105105	"
							+ " FAX:04 2 105106 " + " email:support@paragondynamics.in",
					tableFont));

//			}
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
			PdfPCell pdfPTable21k;
			if (billofLading.getShipper1().equalsIgnoreCase("ASIAN TIGER SHIPPING")
					|| billofLading.getShipper().equalsIgnoreCase("C00103")) {
				pdfPTable21k = new PdfPCell(new Paragraph(
						"  Place of Delivery:\n\n "
								+ CommonExcelUtils.checkEmptyStringToHypen(billofLading.getPlaceOfdelivery()),
						tableFont));
			} else {
				pdfPTable21k = new PdfPCell(
						new Paragraph("  Place of Delivery:\n\n " + billofLading.getPod(), tableFont));
			}

			pdfPTable21k.setPadding(0);
			pdfPTable21k.setFixedHeight(30f);
			// pdfPTable2q.addCell(nescell11);
			pdfPTable2q.addCell(pdfPTable21k);

			pdfPTable21k = new PdfPCell(new Paragraph("  No. of Bills of lading:\n\n  "
					+ CommonExcelUtils.checkEmptyString(billofLading.getNobillofladding()), tableFont));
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
			PdfPCell cellnest = new PdfPCell(new Paragraph(billofLading.getMarksandnumbers(), tableFont));
			// cellnest.setFixedHeight(40f);
			// cellnest.setBorderColorBottom(Color.WHITE);
			// cellnest.setPaddingBottom(0f);
			nest10.addCell(cellnest);
			cellnest = new PdfPCell(new Paragraph("   " + billofLading.getNoofpackers(), tableFont));
			nest10.addCell(cellnest);
			cellnest = new PdfPCell(new Paragraph("SHIPPER OWN CONTAINERS STC, SHIPPER LOAD COUNT AND SEALED \n\n"
					+ billofLading.getDescofgoods() + " (CONTAINER LIST AS PER ATTACHED)", tableFont));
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
				temp = "0";
			} else {

				temp = billofLading.getTempControl();
			}
			nest10.addCell(new Paragraph(
					" Total: \n    " + CommonExcelUtils.checkEmptyString(billofLading.getTempControl()), tableFont));
			nest10.addCell(new Paragraph("  ", tableFont));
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
					+ " number of original Bill of Lading all of this tenor and date have been signed,one of which being accomplished the other(s) to stand void.\n\n	Place and date of issue "
					+ billofLading.getPol() + "  \n	Signed on behalf of the Carrier: \n\n by\n  As" + " Agents\n";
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

	private Document generatetermsString(Document document, Font tableFont) throws IOException, DocumentException {
		StringBuffer simpleHtmlCode = new StringBuffer("<html>");
		try {
			document.newPage();

			simpleHtmlCode.append("<body marginheight='0' marginwidth='0' topmargin='0' leftmargin='0'>");
			simpleHtmlCode.append(
					"<font style='font-family:arial;font-size: 5px;font-weight: regular;font-style: normal;text-align: justify;line-height: 5;	letter-spacing:normal;'><table border='0' width='100%' cellpadding='0' cellspacing='0'  align=center height='100%'><tr><TD align='left'><TABLE cellpadding='4' cellspacing='0' ><tr><td class='blterms' ><b>CONDITIONS OF CARRIAGE</b> <br><br>"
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

	private Document generatedcontainerdoc2(Document document, ArrayList contr_slotmsg_list) throws DocumentException {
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
		Iterator itc = contr_slotmsg_list.iterator();
		int s = 1;

		while (itc.hasNext()) {
			ContainerInvoiceReportBean slotMessageDtl = (ContainerInvoiceReportBean) itc.next();
			container.addCell(new Paragraph(String.valueOf(s), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getVoyage(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getMlo(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getPol(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getPod(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getContr_type(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getContainer_NO(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getSize(), tableFont));
			container.addCell(new Paragraph(String.valueOf(slotMessageDtl.getWeight()), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getClas(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getSetting(), tableFont));
			container.addCell(new Paragraph(slotMessageDtl.getRemarks(), tableFont));
			s++;
		}

		document.add(container);
		return document;
	}

	@Override
	public boolean updatebillooladding(BillOfLaddingBean objBlNo) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.updatebillooladding(objBlNo);

	}

	@Override
	public BillOfLaddingResultBean editbillofladding(String blNO) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.editbillofladding(blNO);

	}

	@Override
	public List<BillOfLaddingBean> getbillOfLaddingList(BillOfLaddingBean objbill) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.getbillOfLaddingList(objbill);
	}

	@Override
	public BillOfLaddingResultBean getShipperList() {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.getShipperList();
	}

	@Override
	public BillOfLaddingResultBean getBlno(String formCode) {
		// TODO Auto-generated method stub
		return objBillOfLaddingDAO.getBlno(formCode);

	}

	@Override
	public BillOfLaddingResultBean excelExportList(BillOfLaddingBean filterBean, String filepath, String fileName) {
		BillOfLaddingResultBean result = new BillOfLaddingResultBean();
		try {
			List<BillOfLaddingBean> list = objBillOfLaddingDAO.getbillOfLaddingList(filterBean);

			if (list != null && !list.isEmpty()) {
				XSSFWorkbook workbook = new XSSFWorkbook();
				XSSFSheet sheet = workbook.createSheet("Bill Of Lading");

				// Header style
				XSSFCellStyle headerStyle = workbook.createCellStyle();
				XSSFFont headerFont = workbook.createFont();
				headerFont.setFontName("Arial");
				headerFont.setBold(true);
				headerFont.setFontHeightInPoints((short) 11);
				headerStyle.setFont(headerFont);
				headerStyle.setBorderBottom(BorderStyle.THIN);
				headerStyle.setBorderTop(BorderStyle.THIN);
				headerStyle.setBorderLeft(BorderStyle.THIN);
				headerStyle.setBorderRight(BorderStyle.THIN);
				headerStyle.setAlignment(HorizontalAlignment.CENTER);

				// Body style
				XSSFCellStyle bodyStyle = workbook.createCellStyle();
				XSSFFont bodyFont = workbook.createFont();
				bodyFont.setFontName("Arial");
				bodyFont.setFontHeightInPoints((short) 10);
				bodyStyle.setFont(bodyFont);
				bodyStyle.setBorderBottom(BorderStyle.THIN);
				bodyStyle.setBorderTop(BorderStyle.THIN);
				bodyStyle.setBorderLeft(BorderStyle.THIN);
				bodyStyle.setBorderRight(BorderStyle.THIN);

				// Header row
				Row headerRow = sheet.createRow(0);
				String[] headers = { "BL NO", "BL DATE", "VESSEL", "VOYAGE", "POL", "POD", "CUSTOMER", "LOADING",
						"CONSIGNEE", "FPOD", "SHIPPER", "NOTIFY", "SERVICE", "SAILING DATE", "SHIPMENT" };
				for (int i = 0; i < headers.length; i++) {
					Cell cell = headerRow.createCell(i);
					cell.setCellValue(headers[i]);
					cell.setCellStyle(headerStyle);
				}

				// Data rows
				int rowNum = 1;
				for (BillOfLaddingBean bean : list) {
					Row row = sheet.createRow(rowNum++);
					int col = 0;

					row.createCell(col++).setCellValue(bean.getBillNo());
					row.createCell(col++).setCellValue(bean.getBillDate());
					row.createCell(col++).setCellValue(bean.getVessel());
					row.createCell(col++).setCellValue(bean.getVoyage());
					row.createCell(col++).setCellValue(bean.getPol());
					row.createCell(col++).setCellValue(bean.getPod());
					row.createCell(col++).setCellValue(bean.getMloName());
					row.createCell(col++).setCellValue(bean.getLoading());
					row.createCell(col++).setCellValue(bean.getConsignee());
					row.createCell(col++).setCellValue(bean.getFpod());
					row.createCell(col++).setCellValue(bean.getShipper());
					row.createCell(col++).setCellValue(bean.getNotify());
					row.createCell(col++).setCellValue(bean.getService());
					row.createCell(col++).setCellValue(bean.getSailDate());
					row.createCell(col++).setCellValue(bean.getShipment());

					for (int i = 0; i < col; i++) {
						row.getCell(i).setCellStyle(bodyStyle);
					}
				}

				// Autosize columns
				for (int i = 0; i < headers.length; i++) {
					sheet.autoSizeColumn(i);
				}

				// Write to file
				writeExcel(workbook, filepath, fileName);

				result.setBillList(list);
				result.setSuccess(true);
			} else {
				result.setSuccess(false);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	public void writeExcel(XSSFWorkbook workbook, String filepath, String fileName) {
		FileOutputStream out = null;
		try {
			File dir = new File(filepath);
			if (!dir.exists()) {
				dir.mkdirs();
			}

			String fullPath = filepath + File.separator + fileName + ".xlsx";
			out = new FileOutputStream(fullPath);
			workbook.write(out);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (out != null)
					out.close();
				// Don't call workbook.close() on old POI
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

	}
	
	@Override
	public String GeneratedBLPDFformatList(BillOfLaddingBean objbean, Document document, String image1, String path2) {
		// TODO Auto-generated method stub
		Properties pr = System.getProperties();
		ArrayList slotlist = new ArrayList();
		String billNo = "";
		try {

			billNo = objbean.getBillNo();
			String compid = getcompid(objbean.getVoyage());
			slotlist = getslotmsghdr(objbean.getVoyage(), objbean.getBillNo(), objbean.getPol(), objbean.getFpod(), image1);

			Font tableFont = FontFactory.getFont("Helvetica", 8, Font.BOLD, Color.black);
			String locationId = compid;
			
			document.newPage();
			
			document = BLPdf(document, path2, objbean, locationId, image1);
			document = generatetermsString(document, tableFont);
			
			if (!slotlist.isEmpty() && slotlist.size() != 0) {
				document.newPage();
				document = generatedcontainerdoc2(document, slotlist);
			}

		} catch (DocumentException de) {
			System.err.println(de.getMessage());
		} catch (IOException ioe) {
			System.err.println(ioe.getMessage());
		} catch (Exception e) {
			System.err.println(e);
		}

		return billNo;

	
	}

	
}
