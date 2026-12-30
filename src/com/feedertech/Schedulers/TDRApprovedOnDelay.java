package com.feedertech.Schedulers;

import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;

@Component("TDRApprovedOnDelay")
public class TDRApprovedOnDelay extends MailUtility {

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Value("${file.upload.hmm.edi.absolutepath}")
	private String ediFileUploadPath;

	@Value("${export.files.path.schedulers}")
	public String path;

	public void runScheduleJob() throws Exception {
		// Connection conn = null;

		System.out.println("TDR   not approved"+ System.currentTimeMillis());
		List<LoadingSummaryBean> mainList = new ArrayList<>();
		ArrayList totList = new ArrayList();

		try {
				StringBuffer sb = new StringBuffer();

				try {
					String date = null;
					mainList = jdbcTemplate.query("select loading_id loadingId,l.voyage_id voyage,bl.bl_no blNo,simcompanyname(l.mlo) mlo,l.pol,l.pod,l.fpod,to_char(l.created_dt,'dd/mm/yyyy') bookingDate,to_char(l.sailing_dt,'dd/mm/yyyy') sailingDate,to_char(l.approved_dt,'dd/mm/yyyy') approvedDt,date_part('day', l.approved_dt::date::timestamp-sailing_dt ::date::timestamp) countDays,flag,l.remarks REMARKS,case when is_dpa='CA' then (select approved_dt from bk.loading_summary bls where bls.loading_id=(select ca.loading_no from correction_advise ca join correction_advise_detail cad on cad.fc_advise_no=ca.fc_advise_no where ref_loading_id =l.loading_id) and bls.approved_dt is not null order by tt asc limit 1)  else(select approved_dt from bk.loading_summary bls where bls.loading_id=l.loading_id and bls.approved_dt is not null order by tt asc limit 1) end as loadingDate  from loading_summary l left join bill_of_lading_hdr bl on bl.loading_no=l.loading_id  where l.approved_dt::date=now()::date-1 and l.sailing_dt is not null and  l.approved_dt is not null and DATE_PART('day', l.approved_dt::date::timestamp-l.sailing_dt ::date::timestamp)  >=5 order by  DATE_PART('day', l.approved_dt::date::timestamp-l.sailing_dt ::date::timestamp) desc ", new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
					date = jdbcTemplate.queryForObject("select to_char(now()::date-1,'dd/mm/yyyy')", new Object[] {}, String.class);

					Email email = new Email();
					email.setBodyHtml(generateEmailBody(mainList, date).toString());
					String from = "appsupport@marsaocean.com";
					String[] to = { "Kausalya@marsagrp.com" };
					email.setFromEmailAddress(from);
					email.setToEmailAddress(to);

					email.setSubject("Delayed TDR Approval On - " + date);
					sendMail(email, "");

				
					///////For duplicate loading daily check///
					mainList = jdbcTemplate.query("select count(*),voyage_id voyage,string_agg(loading_id,',') loadingId,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,flexi_20,flexi_40,imco_20, imco_40,null_or_empty(wo_no,'') wo_no, null_or_empty(invoice_to,'') invoice_to,null_or_empty(shipment,'') shipment,null_or_empty(special,'') special,simcompanyname(mlo) mloshtname, simcompanyname(slot_code) slotName, null_or_empty(stack_type,'BA1000') stack, pol,pod ,fpod,voyage_id ,null_or_empty(exvoyage,'') exvoyage,flag from loading_summary  where  no_of_teus  >0  and flag in('0','1') and sailing_dt  ::date>=to_date('05/10/2020','dd/mm/yyyy')  group by voyage_id,m20,m40,m45,d20,d40,d45,r20,r40,oog20,oog40,flexi_20,flexi_40,imco_20, imco_40,null_or_empty(wo_no,'') ,null_or_empty(invoice_to,''), null_or_empty(shipment,''),null_or_empty(special,''),mlo, slot_code, null_or_empty(stack_type,'BA1000'), pol,pod, fpod,voyage_id,null_or_empty(exvoyage,''),flag  having count(*)>1 order by voyage_id,pol", new BeanPropertyRowMapper<>(LoadingSummaryBean.class));
					date = jdbcTemplate.queryForObject("select to_char(now()::date-1,'dd/mm/yyyy')", new Object[] {}, String.class);

					email = new Email();
					email.setBodyHtml(generateEmailBodyDuplicate(mainList, date).toString());
					from = "appsupport@marsaocean.com";
					String[] alertto = { "Kausalya@marsagrp.com" };
 					email.setFromEmailAddress(from);
					email.setToEmailAddress(alertto);

					email.setSubject("Duplicated loadings - " + date);
					sendMail(email, "");

				} catch (Exception e) {
					e.printStackTrace();
				}
		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}
	}


	private String[] getMailIdSeparate(String emailids1) {
		String[] toIds = emailids1.split(",");
		return toIds;
	}


	private static void getheadings(HSSFSheet sheet1, HSSFWorkbook wb) {

		HSSFRow row1 = sheet1.createRow((short) 1);
		// Or do it on one line.
		HSSFCellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		HSSFCell cell = row1.createCell((short) 0);
		cell.setCellStyle(style);
		cell.setCellValue("Invoice No.");

		cell = row1.createCell((short) 1);
		cell.setCellStyle(style);
		cell.setCellValue("Invoice Date");

		cell = row1.createCell((short) 2);
		cell.setCellStyle(style);
		cell.setCellValue("Vessel");

		cell = row1.createCell((short) 3);
		cell.setCellStyle(style);
		cell.setCellValue("Voyage");

		cell = row1.createCell((short) 4);
		cell.setCellStyle(style);
		cell.setCellValue("BL No.");

		cell = row1.createCell((short) 5);
		cell.setCellStyle(style);
		cell.setCellValue("Quotation No.");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style);
		cell.setCellValue("Customer");

		cell = row1.createCell((short) 7);
		cell.setCellStyle(style);
		cell.setCellValue("Payer Name");

		cell = row1.createCell((short) 8);
		cell.setCellStyle(style);
		cell.setCellValue("POL");

		cell = row1.createCell((short) 9);
		cell.setCellStyle(style);
		cell.setCellValue("POD");

		cell = row1.createCell((short) 10);
		cell.setCellStyle(style);
		cell.setCellValue("FLS Count");

		cell = row1.createCell((short) 11);
		cell.setCellStyle(style);
		cell.setCellValue("Slot Count");

	}

	private static void setHeading(HSSFWorkbook wb, HSSFCellStyle cellStyle) {
		HSSFFont font = wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		cellStyle.setFont(font);
		cellStyle.setWrapText(true);

	}

	private static void setHeadingborder(HSSFWorkbook wb, HSSFCellStyle cellStyle) {
		HSSFFont font = wb.createFont();
		font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Arial");
		font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		cellStyle.setFont(font);
		cellStyle.setWrapText(true);
		cellStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		cellStyle.setBottomBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		cellStyle.setLeftBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
		cellStyle.setRightBorderColor(HSSFColor.BLACK.index);
		cellStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
		cellStyle.setTopBorderColor(HSSFColor.BLACK.index);

	}

	public StringBuffer generateEmailBody(List<LoadingSummaryBean> beanList, String date) {
		StringBuffer sbq = new StringBuffer();
		sbq.append("<html><body >");
		sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
				+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>" + "Delayed TDR Approval on -" + date + " </b></FONT></td></tr></TABLE><br> ");

		sbq.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0'	cellspacing='0' width='100%'>	" + "<TR style='background-color: rgb(66, 165, 245);'>	"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Sl No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Loading No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>BL No.</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Voyage</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Customer</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>POL</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>POD</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>FPOD</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Created Date</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Sailing Date</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Approved Date</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Delayed Days</b></font></TD>" 
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Initial Appr. Date</b></font></TD>" 
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>Remarks</b></font></TD>" 
				+ "</tr>");

		if (beanList.size() == 0) {
			// String style= true ? "style=" : "style=''";
			sbq.append("<tr>");
			sbq.append("<TD align='left'  width='10%' height='22' style='border:0;'> <FONT face=Verdana size=2 color='Red'>No Records!</font></TD>");
			sbq.append("</tr>");
		} else {
			for (int i = 0; i < beanList.size(); i++) {
				LoadingSummaryBean lsq = beanList.get(i);
				String style = true ? "style='background-color: lightgray;'" : "style='background-color: #ff9999;'";
				sbq.append("<tr " + style + ">");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + (i + 1) + "." + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getLoadingId() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getBlNo() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getVoyage() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getMlo() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getPol() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getPod() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getFpod() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getBookingDate() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getSailingDate() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getApprovedDt() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getCountDays() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getLoadingDate() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getREMARKS()  + "</font></TD>");
				sbq.append("</tr>");
			}
		}
		sbq.append("</table></body></html>");
		return sbq;
	}
	
	public StringBuffer generateEmailBodyDuplicate(List<LoadingSummaryBean> beanList, String date) {
		StringBuffer sbq = new StringBuffer();
		sbq.append("<html><body >");
		sbq.append("<TABLE align='center' border='0' bordercolor='#000000' cellpadding='0' cellspacing='0' width='100%'> "
				+ "<tr><td align='center' ><FONT face=Verdana size=2 color='Blue'><b>" + "Duplicate Loading Alert -" + date + " </b></FONT></td></tr></TABLE><br> ");

		sbq.append("<TABLE align='center' border='1' bordercolor='#000000' cellpadding='0'	cellspacing='0' width='100%'>	" + "<TR style='background-color: rgb(66, 165, 245);'>	"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Sl No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Voyage No.</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>Loading No.</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;' ><FONT face=Verdana size=2><b>MLO</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>SLOT</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>STACK</b></font></TD> "
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>POL</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>POD</b></font></TD>"
				+ "<TD align='center' width='5%' height='22' style='padding-left: 5px;padding-right: 5px;'><FONT face=Verdana size=2><b>FPOD</b></font></TD>"
				+ "</tr>");

		if (beanList.size() == 0) {
			// String style= true ? "style=" : "style=''";
			sbq.append("<tr>");
			sbq.append("<TD align='left'  width='10%' height='22' style='border:0;'> <FONT face=Verdana size=2 color='Red'>No Records!</font></TD>");
			sbq.append("</tr>");
		} else {
			for (int i = 0; i < beanList.size(); i++) {
				LoadingSummaryBean lsq = beanList.get(i);
				String style = true ? "style='background-color: lightgray;'" : "style='background-color: #ff9999;'";
				sbq.append("<tr " + style + ">");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + (i + 1) + "." + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getVoyage() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getLoadingId() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getMloshtname() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getSlotName() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getStack() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getPol() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getPod() + "</font></TD>");
				sbq.append("<TD align='center'  width='10%' height='22'> <FONT face=Verdana size=2>" + lsq.getFpod() + "</font></TD>");
				sbq.append("</tr>");
			}
		}
		sbq.append("</table></body></html>");
		return sbq;
	}

}
