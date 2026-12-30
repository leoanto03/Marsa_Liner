package com.feedertech.salesmktg.csd.tdrmlo;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.io.IOUtils;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFClientAnchor;
import org.apache.poi.xssf.usermodel.XSSFDrawing;
import org.apache.poi.xssf.usermodel.XSSFPicture;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;
import com.feedertech.operations.vesselreport.cargoArrival.CargoArrivalDao;

@Transactional
@Service
public class TdrMloServiceImpl implements TdrMloService {

	@Autowired
	TdrMloDAO tdrMloDao;

	@Autowired
	CargoArrivalDao cargoArrivalDao;

	@Override
	public TdrMloResultBean getVesselList(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		TdrMloResultBean resultBean = tdrMloDao.getVesselList(formCode, userDetails.getUserId());
		return resultBean;
	}

	@Override
	public TdrMloResultBean getVoyageList(String vesselCode) {
		TdrMloResultBean resultBean = tdrMloDao.getVoyageList(vesselCode);
		return resultBean;
	}

	@Override
	public TdrMloResultBean getMloList(String voyageId) {
		TdrMloResultBean resultBean = tdrMloDao.getMloList(voyageId);
		return resultBean;
	}

	@Override
	public TdrMloResultBean getPolList(String voyageId) {
		TdrMloResultBean resultBean = tdrMloDao.getPolList(voyageId);
		return resultBean;
	}

	@Override
	public TdrMloResultBean getPodList(String voyageId, String portSequence) {
		TdrMloResultBean resultBean = tdrMloDao.getPodList(voyageId, portSequence);
		return resultBean;
	}

	@Override
	public TdrMloResultBean saveTdrMlo(TdrMloBean tdrMlo) {
		TdrMloResultBean resultBean = tdrMloDao.saveTdrMlo(tdrMlo);
		return resultBean;
	}

	@Override
	public TdrMloResultBean viewArrivalNotice(TdrMloBean tdrmlobean) {
		// TODO Auto-generated method stub
		return tdrMloDao.viewArrivalNotice(tdrmlobean);
	}

	@Override
	public int getCount(TdrMloBean tdrmlobean) {
		// TODO Auto-generated method stub
		return tdrMloDao.getCount(tdrmlobean);
	}

	@Override
	public TdrMloResultBean getviewtdr(TdrMloBean tdrmlobean) {

		return tdrMloDao.getviewtdr(tdrmlobean);
	}

	@Override
	public TdrMloResultBean getviewcargoArrival(TdrMloBean tdrmlobean) {

		return tdrMloDao.getviewcargoArrival(tdrmlobean);
	}

	@Override
	public boolean bulkMail(TdrMloBean tdrmlobean, String imgPath, String path) {
		boolean error = false;
		try {
			List<TdrDetails> alAriivalReportBeanDtls = tdrmlobean.getiTdrDetails();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String locationid = userDetails.getCompanyCode();
			String userName = userDetails.getUsername();
			String from = userDetails.getEmail();

			boolean check = false;
			String fileName = "";
			String expString = "";
			String emailids = "";
			String mlomail = "";
			String mloEmail = "";
			StringBuffer str = new StringBuffer();

			Iterator ite = alAriivalReportBeanDtls.iterator();
			while (ite.hasNext()) {
				Email email = new Email();
				TdrDetails userArrivalNotice = (TdrDetails) ite.next();
				if (userArrivalNotice.isCheck()) {
					check = userArrivalNotice.isCheck1();
					mloEmail = "";
					mlomail = "";
					mloEmail = userArrivalNotice.getTdremail();

					fileName = userArrivalNotice.getLoadingid();

					createExcel(tdrmlobean, userArrivalNotice, check, fileName, imgPath, path);

					emailids = mloEmail;
					mlomail = mloEmail;

					if (from == null || from == "") {

						from = "support@paragondynamics.in";
					}

					if (emailids == null || emailids == "") {

						emailids = "support@paragondynamics.in";
					}

					if (emailids != null && from != null) {

						String Fpod = userArrivalNotice.getFpod();
						
						// Replace ";" with "," in the emailids string
						emailids = emailids.replace(";", ",");

						if (Fpod == null || Fpod == "") {
							emailids = emailids + "," + from;

						} else {
							if (locationid.equals("C0003")) {
								emailids = emailids + "," + from;
							} else {
								emailids = emailids + "," + from;
							}
						}

						String[] to = emailids.split(",");

						if (userId != null && userId.matches("E666|E597")) {
							email.setFromEmailAddress("support@paragondynamics.in");
						} else {
							email.setFromEmailAddress(from);
						}

						email.setToEmailAddress(to);

						
						String[] bccMail = { "support@paragondynamics.in" };
						email.setBccEmailAddress(bccMail);
						StringBuffer sb = new StringBuffer();
						sb.append("TDR FOR VSL " + checkNullString(tdrmlobean.getVoyage()));

						if (!checkNullString(tdrmlobean.getPol()).isEmpty()) {
							sb.append(", Pol : " + checkNullString(tdrmlobean.getPol()));
						}
						if (!checkNullString(tdrmlobean.getPod()).isEmpty()) {
							sb.append(", Pod : " + checkNullString(tdrmlobean.getPod()));
						}

						sb.append(", Rotation No : " + checkNullString(tdrmlobean.getRotationNo()));
						if (userArrivalNotice.isWonocheck()) {
						sb.append(", WO Pending");
						}
						email.setSubject(sb.toString());
						String nextVoyage = checkNullString(tdrmlobean.getNextVoyage());

						sb = new StringBuffer();
						sb.append("<html><body>");
						sb.append("Dear All," + "<br><br>" + "Please find the attached TDR of the following vsl/voy :  ");

						if (!checkNullString(userArrivalNotice.getMlo()).isEmpty()) {
							sb.append("<br> CUSTOMER:" + checkNullString(userArrivalNotice.getMlo()));
						}

						if (!checkNullString(tdrmlobean.getVessel()).isEmpty()) {
							sb.append("<br> VesselName:" + checkNullString(tdrmlobean.getVessel()));
						}
						if (!checkNullString(tdrmlobean.getVoyageWithDir()).isEmpty()) {
							sb.append("<br> Voyage:" + checkNullString(tdrmlobean.getVoyageWithDir()));
						}
						if (!checkNullString(tdrmlobean.getPol()).isEmpty()) {
							sb.append("<br> POL:" + checkNullString(tdrmlobean.getPol()));
						}
						if (!checkNullString(tdrmlobean.getPod()).isEmpty()) {
							sb.append("<br> POD:" + checkNullString(tdrmlobean.getPod()));
						}
						if (!checkNullString(tdrmlobean.getSaildate()).isEmpty()) {
							sb.append("<br> Sailing Date:" + checkNullString(tdrmlobean.getSaildate()));
						}
						if (!checkNullString(tdrmlobean.getEtaPort()).isEmpty()) {
							sb.append("<br> ETA Port:" + checkNullString(tdrmlobean.getEtaPort()));
						}
						if (!checkNullString(tdrmlobean.getRotationNo()).isEmpty()) {
							sb.append("<br> ROTATION NO:" + checkNullString(tdrmlobean.getRotationNo()));
						}
						if (!checkNullString(nextVoyage).isEmpty()) {
							sb.append("<br> NEXT VOYAGE:" + checkNullString(nextVoyage));
						}
						
						if (userArrivalNotice.isWonocheck()) {
							sb.append("<br><br><b><u><span style='color:red;'>WO for this loading is pending. Please process and share a.s.a.p.</span></u></b> ");
						}
						sb.append("</body></html>");
							email.setBodyHtml(sb.toString());
						
						try {
							error = true;
							String fullpath = path + File.separator + fileName + ".xlsx";
							MailUtility.sendMail(email, fullpath);
						} catch (Exception e) {
							error = false;
							e.printStackTrace();

							expString = stack2string(e);
							int temp = expString.indexOf("MessagingException");
							if (temp > 0) {
								String temp1 = expString.substring(temp, 400);

								expString = temp1;
							} else {

							}
						} finally {
							System.out.println("TDR-MLO");
						}
						//
						if (error == false) {
							email.setFromEmailAddress(from);
							String[] to2 = from.split(",");
							email.setToEmailAddress(to2);
							String[] ccExpMail = { "support@paragondynamics.in" };
							email.setCcEmailAddress(ccExpMail);
							email.setSubject("TDR NOTICE: # Mail Not sent for Mlo " + mlomail);

							str.append("Found Invalid Mail Id for Mlo(" + mlomail + "), Pls check and update the Invalid email ids for this mlo then try sending emails. \n");
							email.setBodyText(str.toString());
							String fullpath = path + File.separator + fileName + ".xlsx";
							MailUtility.sendMail(email, fullpath);
							error = false;
						}
					}

				}

			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			System.out.println("cargo arrival");
		}
		return error;
	}

	private void createExcel(TdrMloBean tdrmlobean, TdrDetails userArrivalNotice, boolean check, String fileName, String imgPath, String path) {

		List<TdrMloBean> contr_slotmsg_list = null;

		try {
			XSSFWorkbook wb = new XSSFWorkbook();

			Sheet sheet1 = wb.createSheet(fileName);
			// sheet1.setZoom(4,5);
			Row row = sheet1.createRow((short) 0);
			sheet1.setColumnWidth((short) 0, (short) ((1 * 8) / ((double) 1 / 20)));

			// sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.25);
			sheet1.setMargin((short) 1, 0.25);
			sheet1.setMargin((short) 2, 0.25);
			sheet1.setMargin((short) 3, 0.25);

			PrintSetup ps = sheet1.getPrintSetup();

			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 3);

			// ps.setHeaderMargin(0);

			CellStyle style = wb.createCellStyle();

			Font font = wb.createFont();

			font.setFontHeightInPoints((short) 12);
			font.setFontName("Verdana");
			font.setBoldweight((short) 10);
			style.setFont(font);

			CellStyle style1 = stylebold(wb, style);
			CellStyle style2 = stylebold2(wb, style);
			CellStyle style3 = stylebold3(wb, style);
			CellStyle styledisp = styledisp(wb, style);

			// call private methods
			firstrow(sheet1, row, wb, imgPath, style1, style2);
			secondrow(tdrmlobean, userArrivalNotice, sheet1, style1, style2);
			third4and5rows(tdrmlobean,userArrivalNotice, sheet1, style1, style2);
			containernamesforheading(sheet1, wb,style1,style2);
			conaiterquantitylist(tdrmlobean, userArrivalNotice, sheet1, styledisp);
			
			for (int i = 0; i < 23; i++) {
				sheet1.autoSizeColumn(i);
			}
			
			if (check) {
				if (userArrivalNotice.isOriginal() != false) {
					contr_slotmsg_list = tdrMloDao.getslotmsghdr(tdrmlobean.getVoyage(), userArrivalNotice.getMloName(), userArrivalNotice);

					conaiterquantitylist(contr_slotmsg_list, sheet1, styledisp);
				}
			}

			System.out.println(path + fileName);
			FileOutputStream fileOut = new FileOutputStream(path + File.separator + fileName + ".xlsx");
			wb.write(fileOut);
			fileOut.close();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void conaiterquantitylist(List<TdrMloBean> contr_slotmsg_list, Sheet sheet1, CellStyle styledisp) {
		try {

			Row row;
			Cell cell;

			row = sheet1.createRow((short) 11);

			cell = row.createCell((short) 1);
			cell.setCellValue("S.NO");

			cell = row.createCell((short) 2);
			cell.setCellValue("TYPE");

			cell = row.createCell((short) 3);
			cell.setCellValue("Container_No");

			cell = row.createCell((short) 4);
			cell.setCellValue("Slot_Size");

			cell = row.createCell((short) 5);
			cell.setCellValue("Weight");

			cell = row.createCell((short) 6);
			cell.setCellValue("IMCO");

			cell = row.createCell((short) 7);
			cell.setCellValue("REFER");

			cell = row.createCell((short) 8);
			cell.setCellValue("Remarks");

			int p1 = 12;
			int i = 1;

			for (TdrMloBean tdrMessageDtl : contr_slotmsg_list) {

				row = sheet1.createRow((short) p1);

				cell = row.createCell((short) 1);
				cell.setCellValue(i);

				cell = row.createCell((short) 2);
				cell.setCellValue(tdrMessageDtl.getContainerType());

				cell = row.createCell((short) 3);
				cell.setCellValue(tdrMessageDtl.getContainerNO());

				cell = row.createCell((short) 4);
				cell.setCellValue(tdrMessageDtl.getSlotsize());

				cell = row.createCell((short) 5);
				cell.setCellValue(tdrMessageDtl.getWeight());

				cell = row.createCell((short) 6);
				cell.setCellValue(tdrMessageDtl.getImco());

				cell = row.createCell((short) 7);
				cell.setCellValue(tdrMessageDtl.getRefer());

				cell = row.createCell((short) 8);
				cell.setCellValue(tdrMessageDtl.getRemarks());

				p1++;
				i++;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void conaiterquantitylist(TdrMloBean tdrmlobean, TdrDetails userArrivalNotice, Sheet sheet1, CellStyle cellStyle) {
		Row row;
		Cell cell;

		row = sheet1.createRow((short) 9);
		cell = row.createCell((short) 1);
		cell.setCellValue(userArrivalNotice.getMlo());

		cell = row.createCell((short) 2);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(" ");

		cell = row.createCell((short) 3);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getM20());

		cell = row.createCell((short) 4);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getM40());

		cell = row.createCell((short) 5);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getM45());

		cell = row.createCell((short) 6);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getD20());

		cell = row.createCell((short) 7);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getD40());

		cell = row.createCell((short) 8);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getD45());

		cell = row.createCell((short) 9);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getR20());

		cell = row.createCell((short) 10);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getR40());

		cell = row.createCell((short) 11);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getOOG20());

		cell = row.createCell((short) 12);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getOOG40());

		cell = row.createCell((short) 13);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getRI20());

		cell = row.createCell((short) 14);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getRI40());
		cell = row.createCell((short) 15);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getImco20());

		cell = row.createCell((short) 16);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getImco40());

		cell = row.createCell((short) 17);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getFlexi20());
		cell = row.createCell((short) 18);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getFlexi40());
		cell = row.createCell((short) 19);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getSlotloss());
		cell = row.createCell((short) 20);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getSUM20());

		cell = row.createCell((short) 21);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getSUM40());

		cell = row.createCell((short) 22);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(userArrivalNotice.getTeus());

//		cell = row.createCell((short) 23);
//		cell.setCellStyle(cellStyle);
//		cell.setCellValue(userArrivalNotice.getRemarks());

	}

	private void containernamesforheading(Sheet sheet1, XSSFWorkbook wb,CellStyle style1,CellStyle style2) {
		Row row;
		Cell cell;
		style1.setAlignment(CellStyle.ALIGN_LEFT);

		CellStyle cellStyle = wb.createCellStyle();
		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 11);
		font.setFontName("Bookman Old Style ");
		cellStyle = setborder(cellStyle);
		font.setColor(HSSFColor.BLACK.index);
		font.setBoldweight((short) 12);
		cellStyle.setFont(font);

		row = sheet1.createRow((short) 8);
		cell = row.createCell((short) 1);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("Customer");

		cell = row.createCell((short) 2);
		cell.setCellStyle(cellStyle);
		cell.setCellValue(" ");

		cell = row.createCell((short) 3);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("M20");

		cell = row.createCell((short) 4);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("M40");

		cell = row.createCell((short) 5);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("M45");

		cell = row.createCell((short) 6);
		cell.setCellStyle(cellStyle);
		cell.setCellValue("D20");

		cell = row.createCell((short) 7);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("D40");

		cell = row.createCell((short) 8);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("D45");

		cell = row.createCell((short) 9);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("R20");

		cell = row.createCell((short) 10);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("R40");

		cell = row.createCell((short) 11);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("OOG20");

		cell = row.createCell((short) 12);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("OOG40");

		cell = row.createCell((short) 13);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("RI20");

		cell = row.createCell((short) 14);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("RI40");
		cell = row.createCell((short) 15);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("IM51-20");

		cell = row.createCell((short) 16);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("IM51-40");
		cell = row.createCell((short) 17);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("FLEXI-20");

		cell = row.createCell((short) 18);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("FLEXI-40");
		cell = row.createCell((short) 19);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("Slot Loss");

		cell = row.createCell((short) 20);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("20's");

		cell = row.createCell((short) 21);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("40's");

		cell = row.createCell((short) 22);
		cell.setCellStyle(cellStyle);
		cell.setCellStyle(style1);
		cell.setCellValue("Total Teus");

//		cell = row.createCell((short) 23);
//		cell.setCellStyle(cellStyle);
//		cell.setCellStyle(style1);
//		cell.setCellValue("Remarks");
//		sheet1.setColumnWidth((short) 18, (short) ((25 * 8) / ((double) 1 / 20)));
	}

	private void third4and5rows(TdrMloBean tdrmlobean,TdrDetails userArrivalNotice, Sheet sheet1, CellStyle style1, CellStyle style2) {
		Row row;
		Cell cell;
		style1.setAlignment(CellStyle.ALIGN_LEFT);

		row = sheet1.createRow((short) 6);
		cell = row.createCell((short) 1);
		cell.setCellStyle(style1);
		cell.setCellValue("POL");
		cell = row.createCell((short) 2);
		cell.setCellStyle(style2);
		cell.setCellValue(userArrivalNotice.getPol());

		cell = row.createCell((short) 3);
		cell.setCellStyle(style1);
		cell.setCellValue("Sailing Date");
		cell = row.createCell((short) 4);
		cell.setCellStyle(style2);
		cell.setCellValue(tdrmlobean.getSaildatewithtime());

		row = sheet1.createRow((short) 7);
		cell = row.createCell((short) 1);
		cell.setCellStyle(style1);
		cell.setCellValue("POD");

		cell = row.createCell((short) 2);
		cell.setCellStyle(style2);
		cell.setCellValue(userArrivalNotice.getFpod());

		cell = row.createCell((short) 3);
		cell.setCellStyle(style1);
		cell.setCellValue("Next Voyage");
		cell = row.createCell((short) 4);
		cell.setCellStyle(style2);
		cell.setCellValue(tdrmlobean.getNextVoyage());

	}

	private void secondrow(TdrMloBean tdrmlobean, TdrDetails userArrivalNotice, Sheet sheet1, CellStyle style1, CellStyle style2) {
		Row row;
		Cell cell;
		style1.setAlignment(CellStyle.ALIGN_LEFT);
		row = sheet1.createRow(3);
		cell = row.createCell((short) 1);
		cell.setCellStyle(style1);
		cell.setCellValue("Loading Date");

		cell = row.createCell((short) 2);
		cell.setCellStyle(style2);
		cell.setCellValue(userArrivalNotice.getBook_req_dt());

		cell = row.createCell((short) 3);
		cell.setCellStyle(style1);
		cell.setCellValue("Rotation No");
		cell = row.createCell((short) 4);
		cell.setCellStyle(style2);
		cell.setCellValue(tdrmlobean.getRotationNo());

		row = sheet1.createRow((short) 4);
		cell = row.createCell((short) 1);
		cell.setCellStyle(style1);
		cell.setCellValue("Voyage");

		cell = row.createCell((short) 2);
		sheet1.setColumnWidth((short) 2, (short) ((30 * 8) / ((double) 1 / 20)));
		cell.setCellStyle(style2);
		cell.setCellValue(tdrmlobean.getVoyage());

		cell = row.createCell((short) 3);
		cell.setCellStyle(style1);
		cell.setCellValue("Arrival Date");
		cell = row.createCell((short) 4);
		cell.setCellStyle(style2);
		cell.setCellValue(tdrmlobean.getArrivaldate());

		row = sheet1.createRow((short) 5);
		cell = row.createCell((short) 1);
		cell.setCellStyle(style1);
		cell.setCellValue("Vessel");
		cell = row.createCell((short) 2);
		cell.setCellStyle(style2);
		cell.setCellValue(tdrmlobean.getVessel());

		cell = row.createCell((short) 3);
		cell.setCellStyle(style1);
		cell.setCellValue("Berth Date");
		cell = row.createCell((short) 4);
		cell.setCellStyle(style2);
		cell.setCellValue(tdrmlobean.getBerthdate());

	}

	private void firstrow(Sheet sheet1, Row row, XSSFWorkbook wb, String imgPath, CellStyle style1, CellStyle style2) {
		try {
			style1.setAlignment(CellStyle.ALIGN_LEFT);
			Cell cell = row.createCell((short) 6);
			cell.setCellValue("Marsa Ocean Shipping");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 6, (short) 10));

			cell = row.createCell((short) 6);
			//cell.setCellStyle(style1);
			cell.setCellValue("TDR");
			cell.setCellStyle(style2);
			sheet1.addMergedRegion(new CellRangeAddress(1, (short) 1, 6, (short) 10));

			CellStyle style = wb.createCellStyle();

			Font font = wb.createFont();

			font.setFontHeightInPoints((short) 12);
			font.setFontName("Verdana");
			font.setBoldweight((short) 10);
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_LEFT);
			cell.setCellStyle(style);

			InputStream my_banner_image = new FileInputStream(imgPath + File.separator + "voyage-logo.png");
			byte[] bytes = IOUtils.toByteArray(my_banner_image);
			int my_picture_id = wb.addPicture(bytes, Workbook.PICTURE_TYPE_JPEG);
			my_banner_image.close();
			XSSFDrawing drawing = (XSSFDrawing) sheet1.createDrawingPatriarch();
			XSSFClientAnchor my_anchor = new XSSFClientAnchor();
			my_anchor.setAnchorType(2);
			my_anchor.setRow1(0);
			my_anchor.setCol1(2);
			my_anchor.setRow2(2);
			my_anchor.setCol2(2);
			XSSFPicture my_picture = drawing.createPicture(my_anchor, my_picture_id);
			my_picture.resize();
			my_picture.setLineStyle(XSSFPicture.EMU_PER_PIXEL);

			sheet1.createFreezePane(0, 2);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public String checkNullString(String value) {
		try {
			if (value == null || value.isEmpty() || "null".equalsIgnoreCase(value)) {
				value = "";
			} else {
				value = value;
			}
		} catch (Exception e) {
			e.printStackTrace();

		}

		return value;
	}

	public String stack2string(Exception e) throws Exception {
		try {
			StringWriter sw = new StringWriter();
			PrintWriter pw = new PrintWriter(sw);
			e.printStackTrace(pw);
			return "------\r\n" + sw.toString() + "------\r\n";
		} catch (Exception e2) {
			return "Error";
		}
	}

	private CellStyle stylebold(Workbook wb, CellStyle style) {
		Font font;

		style = wb.createCellStyle();
		font = wb.createFont();
		style = setborder(style);
		// font.setColor(Color.BLUE.index);
		font.setFontHeightInPoints((short) 10);
		font.setFontName("Bookman Old Style");
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		style.setFont(font);
		return style;
	}

	private CellStyle stylebold2(Workbook wb, CellStyle style) {
		Font font = wb.createFont();

		style.setAlignment(CellStyle.ALIGN_CENTER);

		font.setFontHeightInPoints((short) 12);
		font.setFontName("Bookman Old Style");
		font.setBoldweight((short) 15);
		style.setFont(font);
		return style;
	}

	private CellStyle stylebold3(Workbook wb, CellStyle style) {
		Font font = wb.createFont();

		style.setAlignment(CellStyle.VERTICAL_CENTER);

		font.setFontHeightInPoints((short) 12);
		font.setFontName("Bookman Old Style");
		font.setBoldweight((short) 15);
		style.setFont(font);
		return style;
	}

	private CellStyle styledisp(Workbook wb, CellStyle style) {
		style.setAlignment(CellStyle.ALIGN_LEFT);
		Font font = wb.createFont();
		font.setFontHeightInPoints((short) 10);
		style = setborder(style);
		font.setFontName("verdana");
		font.setBoldweight(Font.BOLDWEIGHT_NORMAL);
		style.setFont(font);
		return style;
	}

	private CellStyle setborder(CellStyle cellStyle) {
		cellStyle.setBorderBottom(CellStyle.BORDER_THIN);
		cellStyle.setBottomBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderLeft(CellStyle.BORDER_THIN);
		cellStyle.setLeftBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderRight(CellStyle.BORDER_THIN);
		cellStyle.setRightBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderTop(CellStyle.BORDER_THIN);
		cellStyle.setTopBorderColor(HSSFColor.BLACK.index);
		return cellStyle;
	}

	@Override
	public boolean save(TdrMloBean bean) {
		// TODO Auto-generated method stub
		return tdrMloDao.save(bean);
	}

	@Override
	public boolean update(TdrMloBean bean) {
		// TODO Auto-generated method stub
		return tdrMloDao.update(bean);
	}

	@Override
	public List<TdrMloBean> getEmailBankServiceList() {
		// TODO Auto-generated method stub
		return tdrMloDao.getEmailBankServiceList();
	}

	@Override
	public List<TdrMloBean> getEmailBankServiceData(TdrMloBean emailBankServiceBean) {
		// TODO Auto-generated method stub
		return tdrMloDao.getEmailBankServiceData(emailBankServiceBean);
	}

	@Override
	public boolean checkduplication(TdrMloBean tdrmlobean) {
		// TODO Auto-generated method stub
		return tdrMloDao.checkduplication(tdrmlobean);
	}

	@Override
	public List<TdrMloBean> getServiceList() {
		// TODO Auto-generated method stub
		return tdrMloDao.getServiceList();
	}

	@Override
	public boolean sendMailJea(TdrMloBean tdrmlobean, String path) {
		boolean error = false;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String from = userDetails.getEmail();
			
			 
			boolean check = false;
			String fileName = "";
			String emailids = "";
			String mlomail = "";
			 String mloEmail = "support@paragondynamics.in";
			 
			
			String emailBcc = "marsafeeders@gmail.com";
			

			emailids = mloEmail + "," + from;
				Email email = new Email(); 

					fileName = "TdrNotice";

				 	createExcelMail(tdrmlobean,  fileName, path);

					if (from == null || from == "") {

						from = "support@paragondynamics.in";
						 
					}
 
						String[] to = emailids.split(",");
						String[] bcc = emailBcc.split(",");

						email.setFromEmailAddress(from);
						email.setToEmailAddress(to);
						email.setBccEmailAddress(bcc);
						
						email.setSubject("TDR Notice for Voyage : " + checkNullString(tdrmlobean.getVoyage())
								+ " Port : " + "AEJE1,AEJE2,AEJE3");
						 
							email.setBodyText("Dear All," + "\n\n" + "Please find the attached file for 20’ / 40’ BREAK UP for sub vsl  "
									+ checkNullString(tdrmlobean.getVessel()) + ". \n\n" +  "Voyage:"
									+ checkNullString(tdrmlobean.getVoyage()) + "\n Port(Pol):"
									+ "AEJE1,AEJE2,AEJE3"
								);
						
						try {
							error = true;
						 
							String fullpath = path + File.separator + fileName + ".xlsx";
							MailUtility.sendMail(email, fullpath);
						} catch (Exception e) {
							error = false;
							e.printStackTrace();
						} finally {
						}
			 
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			System.out.println("TDR NOTICE");
		}
		return error;
	}

	private void createExcelMail(TdrMloBean tdrmlobean, String fileName, String path) {
		try {
			XSSFWorkbook wb = new XSSFWorkbook();

			Sheet sheet1 = wb.createSheet(fileName);
			// sheet1.setZoom(4,5);
			Row row = sheet1.createRow((short) 0);
			sheet1.setColumnWidth((short) 0, (short) ((1 * 8) / ((double) 1 / 20)));

			// sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.25);
			sheet1.setMargin((short) 1, 0.25);
			sheet1.setMargin((short) 2, 0.25);
			sheet1.setMargin((short) 3, 0.25);

			PrintSetup ps = sheet1.getPrintSetup();

			ps.setLandscape(true);
			ps.setLeftToRight(true);
			ps.setScale((short) 100);
			ps.setPaperSize((short) 3);
 

			CellStyle style = wb.createCellStyle();

			Font font = wb.createFont();

			font.setFontHeightInPoints((short) 12);
			font.setFontName("Verdana");
			font.setBoldweight((short) 10);
			style.setFont(font);
 
			CellStyle styledisp = styledisp(wb, style);
 
				flsContainerquantitylist(tdrmlobean, sheet1, styledisp,wb);
		 
			System.out.println(path + fileName);
			// path = "E:\\Excel export\\Uploads";
			FileOutputStream fileOut = new FileOutputStream(path + File.separator + fileName + ".xlsx");
			wb.write(fileOut);
			fileOut.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void flsContainerquantitylist(TdrMloBean tdrmlobean, Sheet sheet1, CellStyle styledisp, XSSFWorkbook wb) {
		try {
			List<LoadingSummaryContainerBean> loadingSummaryMasterDetails = new ArrayList<>();
			loadingSummaryMasterDetails = tdrMloDao.getViewLoadingSummaryDetails(tdrmlobean.getVoyage(),tdrmlobean.getSubSlot());
			
			setExcelSubHeader(sheet1, styledisp);

			setExcelRows(sheet1, loadingSummaryMasterDetails, wb, styledisp );
			 
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	

	
	private void setExcelSubHeader(Sheet sheet1, CellStyle styledisp) {
		try {

			Row row = sheet1.createRow((short) 0);
			row.setHeight((short) 700);
			styledisp.setWrapText(true);
			for (int i = 0; i < 40; i++) {
				sheet1.autoSizeColumn(i);
			}
			int count = 0;
			
			Cell cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("VOYAGE");
			
			 cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("POL");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("POD");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("FPOD");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("MLO");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("SLOT A/C");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("SUB SLOT");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("M20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("M40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("M45");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("D20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("D40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("D45");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("R20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("R40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("OOG20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("OOG40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("RI20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("RI40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("20'S");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("40'S");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("TOTAL TEUS");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("WEIGHT");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("MH40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("DH40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("RH40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("DI20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("DI40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("MI20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("MI40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("FLEXI-20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("FLEXI-40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("IM51-20");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("IM51-40");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("OOG SL");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("REMARKS");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("EX VOYAGE");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("SPECIAL");
			
			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("BILLING TERMS");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("TOTAL EMPTY");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("TOTAL REFER");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("TOTAL OOGSLOT");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("TOTAL EMPTY MOVES");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("TOTAL LADEN MOVES");

			cell = row.createCell(count++);
			cell.setCellStyle(styledisp);
			cell.setCellValue("TOTAL MOVES");

			count = 0;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private void setExcelRows(Sheet sheet1, List<LoadingSummaryContainerBean> loadingSummaryMasterDetails, XSSFWorkbook workbook, CellStyle subHeaderStyle) {
		try {
			/**
			 * Content
			 */
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font1.setFontHeightInPoints((short) 10);

			my_style2.setFont(font1);
			my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			/**
			 * Number Aligned
			 */
			XSSFCellStyle my_style3 = workbook.createCellStyle();
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			font2.setFontHeightInPoints((short) 10);

			my_style3.setFont(font2);
			my_style3.setWrapText(true);
			my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			/**
			 * Sub Total and Grand Total
			 */

			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight((short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints((short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight((short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints((short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);

			int rCount = 1 ;
			int stm20 = 0, tm20 = 0, stm40 = 0, tm40 = 0, stm45 = 0, tm45 = 0, std20 = 0, std45 = 0, std40 = 0, td20 = 0, td45 = 0, td40 = 0, str20 = 0, str40 = 0, stoog20 = 0, stoog40 = 0, stri20 = 0, stri40 = 0, tr20 = 0, tr40 = 0, toog20 = 0, toog40 = 0, tri20 = 0, tri40 = 0;
			int stTotal20 = 0, tTotal20 = 0, sTotal40 = 0, tTotal40 = 0, stTotal = 0, tTotal = 0, stMH40 = 0, tMH40 = 0, stDH40 = 0, tDH40 = 0, stRH40 = 0, tRH40 = 0, stDI20 = 0, tDI20 = 0, stDI40 = 0, tDI40 = 0, stMI20 = 0, tMI20 = 0, stMI40 = 0, tMI40 = 0, stFLEXI = 0, stFLEXI40 = 0, tFLEXI = 0, tFLEXI40 = 0, stIm40 = 0, tIm40 = 0, stoogslotLoss = 0, toogslotLoss = 0, stIm51 = 0, tIm51 = 0;
			double stTotalempty = 0, tTotalempty = 0, stTotalRefer = 0, tTotalRefer = 0, stTotOogslot = 0, tTotOOgslot = 0, stTEM = 0, tTEM = 0, stTLM = 0, tTLM = 0, stTotMoves = 0, tTotMoves = 0;
			double stweight = 0.0, tWeight = 0.0;
			int globalGrandTotal = 0;
			subHeaderStyle.setWrapText(true);
			int count = 0;
			for (int i = 0; i < loadingSummaryMasterDetails.size(); i++) {
				/* oldPod = objBean.getPod(); */

				if (i == 0) {

					Row row = sheet1.createRow((short) rCount);
					count = 0;
					
					Cell cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getVoyage());
					
					cell  = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getPol());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getPod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getFpod());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getSubSlot());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getM20());
					stm20 += loadingSummaryMasterDetails.get(i).getM20();
					tm20 += stm20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getM40());
					stm40 += loadingSummaryMasterDetails.get(i).getM40();
					tm40 += stm40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getM45());
					stm45 += loadingSummaryMasterDetails.get(i).getM45();
					tm45 += stm45;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getD20());
					std20 += loadingSummaryMasterDetails.get(i).getD20();
					td20 += std20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getD40());
					std40 += loadingSummaryMasterDetails.get(i).getD40();
					td40 += std40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getD45());
					std45 += loadingSummaryMasterDetails.get(i).getD45();
					td45 += std45;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getR20());
					str20 += loadingSummaryMasterDetails.get(i).getR20();
					tr20 += str20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getR40());
					str40 += loadingSummaryMasterDetails.get(i).getR40();
					tr40 += str40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOOG20());
					stoog20 += loadingSummaryMasterDetails.get(i).getOOG20();
					toog20 += stoog20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOOG40());
					stoog40 += loadingSummaryMasterDetails.get(i).getOOG40();
					toog40 += stoog40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getrI20());
					stri20 += loadingSummaryMasterDetails.get(i).getrI20();
					tri20 += stri20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getrI40());
					stri40 += loadingSummaryMasterDetails.get(i).getrI40();
					tri40 += stri40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotal20());
					stTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();
					tTotal20 += stTotal20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotal40());
					sTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();
					tTotal40 += sTotal40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalTues());
					stTotal += loadingSummaryMasterDetails.get(i).getTotalTues();
					tTotal += stTotal;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getWeight());
					stweight += loadingSummaryMasterDetails.get(i).getWeight();
					tWeight += stweight;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getmH40());
					stMH40 += loadingSummaryMasterDetails.get(i).getmH40();
					tMH40 += stMH40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getDH40());
					stDH40 += loadingSummaryMasterDetails.get(i).getDH40();
					tDH40 += stDH40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getrH40());
					stRH40 += loadingSummaryMasterDetails.get(i).getrH40();
					tRH40 += stRH40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getdI20());
					stDI20 += loadingSummaryMasterDetails.get(i).getdI20();
					tDI20 += stDI20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getdI40());
					stDI40 += loadingSummaryMasterDetails.get(i).getdI40();
					tDI40 += stDI40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getmI20());
					stMI20 += loadingSummaryMasterDetails.get(i).getmI20();
					tMI20 += stMI20;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getmI40());
					stMI40 += loadingSummaryMasterDetails.get(i).getmI40();
					tMI40 += stMI40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi20());
					stFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();
					tFLEXI += stFLEXI;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi40());
					stFLEXI40 += loadingSummaryMasterDetails.get(i).getFlexi40();
					tFLEXI40 += stFLEXI40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getIm20());
					stIm51 += loadingSummaryMasterDetails.get(i).getIm20();
					tIm51 += stIm51;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getIm40());
					stIm40 += loadingSummaryMasterDetails.get(i).getIm40();
					tIm40 += stIm40;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getOogslotLoss());
					stoogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();
					toogslotLoss += stoogslotLoss;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getExvoyage());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getSpecial());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style2);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getBillingTerms());

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmpty());
					stTotalempty += loadingSummaryMasterDetails.get(i).getTotalEmpty();
					tTotalempty += stTotalempty;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalRefer());
					stTotalRefer += loadingSummaryMasterDetails.get(i).getTotalRefer();
					tTotalRefer += stTotalRefer;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotaloogSlot());
					stTotOogslot += loadingSummaryMasterDetails.get(i).getTotaloogSlot();
					tTotOOgslot += stTotOogslot;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmptyMoves());
					stTEM += loadingSummaryMasterDetails.get(i).getTotalEmptyMoves();
					tTEM += stTEM;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalLadenMoves());
					stTLM += loadingSummaryMasterDetails.get(i).getTotalLadenMoves();
					tTLM += stTLM;

					cell = row.createCell(count++);
					cell.setCellStyle(my_style3);
					cell.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell.setCellValue(loadingSummaryMasterDetails.get(i).getTotalMoves());
					stTotMoves += loadingSummaryMasterDetails.get(i).getTotalMoves();
					tTotMoves += stTotMoves;

					rCount = rCount + 1;
				} else {

					if (loadingSummaryMasterDetails.get(i).getPod().equals(loadingSummaryMasterDetails.get(i - 1).getPod())) {

						Row row1 = sheet1.createRow((short) rCount);
						count = 0;
						
						Cell cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getVoyage());
						
						cell1   = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getPol());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getPod());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getFpod());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getSubSlot());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getM20());
						stm20 += loadingSummaryMasterDetails.get(i).getM20();
						tm20 += loadingSummaryMasterDetails.get(i).getM20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getM40());
						stm40 += loadingSummaryMasterDetails.get(i).getM40();
						tm40 += loadingSummaryMasterDetails.get(i).getM40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getM45());
						stm45 += loadingSummaryMasterDetails.get(i).getM45();
						tm45 += loadingSummaryMasterDetails.get(i).getM45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getD20());
						std20 += loadingSummaryMasterDetails.get(i).getD20();
						td20 += loadingSummaryMasterDetails.get(i).getD20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getD40());
						std40 += loadingSummaryMasterDetails.get(i).getD40();
						td40 += loadingSummaryMasterDetails.get(i).getD40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getD45());
						std45 += loadingSummaryMasterDetails.get(i).getD45();
						td45 += loadingSummaryMasterDetails.get(i).getD45();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getR20());
						str20 += loadingSummaryMasterDetails.get(i).getR20();
						tr20 += loadingSummaryMasterDetails.get(i).getR20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getR40());
						str40 += loadingSummaryMasterDetails.get(i).getR40();
						tr40 += loadingSummaryMasterDetails.get(i).getR40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOOG20());
						stoog20 += loadingSummaryMasterDetails.get(i).getOOG20();
						toog20 += loadingSummaryMasterDetails.get(i).getOOG20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOOG40());
						stoog40 += loadingSummaryMasterDetails.get(i).getOOG40();
						toog40 += loadingSummaryMasterDetails.get(i).getOOG40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getrI20());
						stri20 += loadingSummaryMasterDetails.get(i).getrI20();
						tri20 += loadingSummaryMasterDetails.get(i).getrI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getrI40());
						stri40 += loadingSummaryMasterDetails.get(i).getrI40();
						tri40 += loadingSummaryMasterDetails.get(i).getrI40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotal20());
						stTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();
						tTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotal40());
						sTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();
						tTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalTues());
						stTotal += loadingSummaryMasterDetails.get(i).getTotalTues();
						tTotal += loadingSummaryMasterDetails.get(i).getTotalTues();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getWeight());
						stweight += loadingSummaryMasterDetails.get(i).getWeight();
						tWeight += loadingSummaryMasterDetails.get(i).getWeight();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getmH40());
						stMH40 += loadingSummaryMasterDetails.get(i).getmH40();
						tMH40 += loadingSummaryMasterDetails.get(i).getmH40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getDH40());
						stDH40 += loadingSummaryMasterDetails.get(i).getDH40();
						tDH40 += loadingSummaryMasterDetails.get(i).getDH40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getrH40());
						stRH40 += loadingSummaryMasterDetails.get(i).getrH40();
						tRH40 += loadingSummaryMasterDetails.get(i).getrH40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getdI20());
						stDI20 += loadingSummaryMasterDetails.get(i).getdI20();
						tDI20 += loadingSummaryMasterDetails.get(i).getdI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getdI40());
						stDI40 += loadingSummaryMasterDetails.get(i).getdI40();
						tDI40 += loadingSummaryMasterDetails.get(i).getdI40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getmI20());
						stMI20 += loadingSummaryMasterDetails.get(i).getmI20();
						tMI20 += loadingSummaryMasterDetails.get(i).getmI20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getmI40());
						stMI40 += loadingSummaryMasterDetails.get(i).getmI40();
						tMI40 += loadingSummaryMasterDetails.get(i).getmI40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi20());
						stFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();
						tFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi40());
						stFLEXI40 += loadingSummaryMasterDetails.get(i).getFlexi40();
						tFLEXI40 += loadingSummaryMasterDetails.get(i).getFlexi40();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getIm20());
						stIm51 += loadingSummaryMasterDetails.get(i).getIm20();
						tIm51 += stIm51;

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getIm40());
						stIm40 += loadingSummaryMasterDetails.get(i).getIm40();
						tIm40 += stIm40;

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getOogslotLoss());
						stoogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();
						toogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getExvoyage());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getSpecial());
						
						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getBillingTerms());

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmpty());
						stTotalempty += loadingSummaryMasterDetails.get(i).getTotalEmpty();
						tTotalempty += loadingSummaryMasterDetails.get(i).getTotalEmpty();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalRefer());
						stTotalRefer += loadingSummaryMasterDetails.get(i).getTotalRefer();
						tTotalRefer += loadingSummaryMasterDetails.get(i).getTotalRefer();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotaloogSlot());
						stTotOogslot += loadingSummaryMasterDetails.get(i).getTotaloogSlot();
						tTotOOgslot += loadingSummaryMasterDetails.get(i).getTotaloogSlot();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmptyMoves());
						stTEM += loadingSummaryMasterDetails.get(i).getTotalEmptyMoves();
						tTEM += loadingSummaryMasterDetails.get(i).getTotalEmptyMoves();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalLadenMoves());
						stTLM += loadingSummaryMasterDetails.get(i).getTotalLadenMoves();
						tTLM += loadingSummaryMasterDetails.get(i).getTotalLadenMoves();

						cell1 = row1.createCell(count++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell1.setCellValue(loadingSummaryMasterDetails.get(i).getTotalMoves());
						stTotMoves += loadingSummaryMasterDetails.get(i).getTotalMoves();
						tTotMoves += loadingSummaryMasterDetails.get(i).getTotalMoves();

						rCount = rCount + 1;
					} else {

						Row row2 =sheet1.createRow((short) rCount);
						count = 1;
						Cell cell2 = row2.createCell(count++);
						sheet1.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 5));
						cell2.setCellStyle(totalStyle);
						cell2.setCellValue("Sub Total For " + loadingSummaryMasterDetails.get(i - 1).getPod());

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm20);
						stm20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stm40);
						stm40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellValue(stm45);
						stm45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std20);
						std20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std40);
						std40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(std45);
						std45 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str20);
						str20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(str40);
						str40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog20);
						stoog20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoog40);
						stoog40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri20);
						stri20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stri40);
						stri40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal20);
						stTotal20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(sTotal40);
						sTotal40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotal);
						stTotal = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stweight);
						stweight = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMH40);
						stMH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDH40);
						stDH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stRH40);
						stRH40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI20);
						stDI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stDI40);
						stDI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI20);
						stMI20 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stMI40);
						stMI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI);
						stFLEXI = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stFLEXI40);
						stFLEXI40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stIm51);
						stIm51 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stIm40);
						stIm40 = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stoogslotLoss);
						stoogslotLoss = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						
						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotalempty);
						stTotalempty = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotalRefer);
						stTotalRefer = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotOogslot);
						stTotOogslot = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTEM);
						stTEM = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTLM);
						stTLM = 0;

						cell2 = row2.createCell(count++);
						cell2.setCellStyle(totalStyle1);
						cell2.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell2.setCellValue(stTotMoves);
						stTotMoves = 0;

						rCount = rCount + 1;

						Row row3 = sheet1.createRow((short) rCount);
						count = 0;
						
						Cell cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getVoyage());
						
						cell3  = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getPol());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getPod());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getFpod());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getMloName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getSlotName());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getSubSlot());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getM20());
						stm20 += loadingSummaryMasterDetails.get(i).getM20();
						tm20 += stm20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getM40());
						stm40 += loadingSummaryMasterDetails.get(i).getM40();
						tm40 += stm40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getM45());
						stm45 += loadingSummaryMasterDetails.get(i).getM45();
						tm45 += stm45;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getD20());
						std20 += loadingSummaryMasterDetails.get(i).getD20();
						td20 += std20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getD40());
						std40 += loadingSummaryMasterDetails.get(i).getD40();
						td40 += std40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getD45());
						std45 += loadingSummaryMasterDetails.get(i).getD45();
						td45 += std45;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getR20());
						str20 += loadingSummaryMasterDetails.get(i).getR20();
						tr20 += str20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getR40());
						str40 += loadingSummaryMasterDetails.get(i).getR40();
						tr40 += str40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOOG20());
						stoog20 += loadingSummaryMasterDetails.get(i).getOOG20();
						toog20 += stoog20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOOG40());
						stoog40 += loadingSummaryMasterDetails.get(i).getOOG40();
						toog40 += stoog40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getrI20());
						stri20 += loadingSummaryMasterDetails.get(i).getrI20();
						tri20 += stri20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getrI40());
						stri40 += loadingSummaryMasterDetails.get(i).getrI40();
						tri40 += stri40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotal20());
						stTotal20 += loadingSummaryMasterDetails.get(i).getTotal20();
						tTotal20 += stTotal20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotal40());
						sTotal40 += loadingSummaryMasterDetails.get(i).getTotal40();
						tTotal40 += sTotal40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalTues());
						stTotal += loadingSummaryMasterDetails.get(i).getTotalTues();
						tTotal += stTotal;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getWeight());
						stweight += loadingSummaryMasterDetails.get(i).getWeight();
						tWeight += stweight;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getmH40());
						stMH40 += loadingSummaryMasterDetails.get(i).getmH40();
						tMH40 += stMH40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getDH40());
						stDH40 += loadingSummaryMasterDetails.get(i).getDH40();
						tDH40 += stDH40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getrH40());
						stRH40 += loadingSummaryMasterDetails.get(i).getrH40();
						tRH40 += stRH40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getdI20());
						stDI20 += loadingSummaryMasterDetails.get(i).getdI20();
						tDI20 += stDI20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getdI40());
						stDI40 += loadingSummaryMasterDetails.get(i).getdI40();
						tDI40 += stDI40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getmI20());
						stMI20 += loadingSummaryMasterDetails.get(i).getmI20();
						tMI20 += stMI20;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getmI40());
						stMI40 += loadingSummaryMasterDetails.get(i).getmI40();
						tMI40 += stMI40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi20());
						stFLEXI += loadingSummaryMasterDetails.get(i).getFlexi20();
						tFLEXI += stFLEXI;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getFlexi40());
						stFLEXI40 += loadingSummaryMasterDetails.get(i).getFlexi40();
						tFLEXI40 += stFLEXI40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getIm20());
						stIm51 += loadingSummaryMasterDetails.get(i).getIm20();
						tIm51 += stIm51;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getIm40());
						stIm40 += loadingSummaryMasterDetails.get(i).getIm40();
						tIm40 += stIm40;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getOogslotLoss());
						stoogslotLoss += loadingSummaryMasterDetails.get(i).getOogslotLoss();
						toogslotLoss += stoogslotLoss;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getREMARKS());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getExvoyage());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getSpecial());
						
						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style2);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getBillingTerms());

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmpty());
						stTotalempty += loadingSummaryMasterDetails.get(i).getTotalEmpty();
						tTotalempty += stTotalempty;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalRefer());
						stTotalRefer += loadingSummaryMasterDetails.get(i).getTotalRefer();
						tTotalRefer += stTotalRefer;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotaloogSlot());
						stTotOogslot += loadingSummaryMasterDetails.get(i).getTotaloogSlot();
						tTotOOgslot += stTotOogslot;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalEmptyMoves());
						stTEM += loadingSummaryMasterDetails.get(i).getTotalEmptyMoves();
						tTEM += stTEM;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalLadenMoves());
						stTLM += loadingSummaryMasterDetails.get(i).getTotalLadenMoves();
						tTLM += stTLM;

						cell3 = row3.createCell(count++);
						cell3.setCellStyle(my_style3);
						cell3.setCellType(Cell.CELL_TYPE_NUMERIC);
						cell3.setCellValue(loadingSummaryMasterDetails.get(i).getTotalMoves());
						stTotMoves += loadingSummaryMasterDetails.get(i).getTotalMoves();
						tTotMoves += stTotMoves;

						rCount = rCount + 1;
					}

				}

				if (i == loadingSummaryMasterDetails.size() - 1) {

					Row row4 = sheet1.createRow((short) rCount);
					count = 1;
					Cell cell4 = row4.createCell(count++);
					sheet1.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 5));
					cell4.setCellStyle(totalStyle);
					cell4.setCellValue("Sub Total For " + loadingSummaryMasterDetails.get(i).getPod());

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm20);
					stm20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stm40);
					stm40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellValue(stm45);
					stm45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std20);
					std20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std40);
					std40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(std45);
					std45 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str20);
					str20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(str40);
					str40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog20);
					stoog20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoog40);
					stoog40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri20);
					stri20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stri40);
					stri40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal20);
					stTotal20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(sTotal40);
					sTotal40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotal);
					stTotal = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stweight);
					stweight = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMH40);
					stMH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDH40);
					stDH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stRH40);
					stRH40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI20);
					stDI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stDI40);
					stDI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI20);
					stMI20 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stMI40);
					stMI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI);
					stFLEXI = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stFLEXI40);
					stFLEXI40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stIm51);
					stIm51 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stIm40);
					stIm40 = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stoogslotLoss);
					stoogslotLoss = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					
					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotalempty);
					stTotalempty = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotalRefer);
					stTotalRefer = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotOogslot);
					stTotOogslot = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTEM);
					stTEM = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTLM);
					stTLM = 0;

					cell4 = row4.createCell(count++);
					cell4.setCellStyle(totalStyle1);
					cell4.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell4.setCellValue(stTotMoves);
					stTotMoves = 0;

					rCount = rCount + 1;

					Row row5 = sheet1.createRow((short) rCount);
					count = 1;
					Cell cell5 = row5.createCell(count++);
					sheet1.addMergedRegion(new CellRangeAddress((short) rCount, (short) rCount, 0, 5));
					cell5.setCellStyle(totalStyle);
					cell5.setCellValue("Grand  Total ");

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tm40);

					cell5 = row5.createCell(count++);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellValue(tm45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(td45);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tr40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toog40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tri40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotal);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tWeight);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tRH40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tDI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI20);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tMI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tFLEXI40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tIm51);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tIm40);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(toogslotLoss);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					
					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotalempty);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotalRefer);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotOOgslot);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTEM);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTLM);

					cell5 = row5.createCell(count++);
					cell5.setCellStyle(totalStyle1);
					cell5.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell5.setCellValue(tTotMoves);

					globalGrandTotal = rCount + 2;
				}

			}
		 
		} catch (Exception e) {
			e.printStackTrace();
		}

	}


}
