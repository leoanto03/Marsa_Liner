package com.feedertech.master.prePlanCalen;

import java.io.FileOutputStream;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;



@Service
public class PrePlanServiceImpl implements PrePlanService {

	@Autowired
	PrePlanDAO prePlanDAO;
	
	@Override
	public PrePlanResultBean insertPrePlan(PrePlanBean bean) {
		
		return prePlanDAO.insertPrePlan(bean);
	}
	
	@Override
	public PrePlanResultBean getList(PrePlanBean bean) {
		
		return prePlanDAO.getList(bean);
	}
	
	@Override
	public PrePlanResultBean edit(String  calCode, Integer prePlanId) throws Exception {
		// TODO Auto-generated method stub
		return prePlanDAO.edit(calCode,prePlanId);
	}
	
	@Override
	public List getCustomer() throws Exception {
		// TODO Auto-generated method stub
		return prePlanDAO.getCustomer();
	}
	
	@Override
	public List getCustomerTerr(String  terrCode) throws Exception {
		// TODO Auto-generated method stub
		return prePlanDAO.getCustomerTerr(terrCode); 
		
	}
	
	
	@Override
	public PrePlanResultBean pdfExport(PrePlanBean bean, String exportFilesPath) throws Exception {

		PrePlanResultBean rbean1 = new PrePlanResultBean();
		List<PrePlanResultBean> list = new ArrayList<PrePlanResultBean>();
		
		Integer d20cnt = 0;
		Integer d40cnt = 0;
		Integer r40cnt = 0;
		Integer cnttotal = 0;
		
		double d20tot = 0.0;
		double d40tot = 0.0;
		double r40tot = 0.0;
		double tot = 0.0;
		
		  final DecimalFormat dcformt = new DecimalFormat("0.00");

		try {
			Document document = new Document(PageSize.A4, 2, 2, 2, 2);
			//PdfWriter writer = null;

			

			PdfWriter	writer = PdfWriter.getInstance(document,
					new FileOutputStream(exportFilesPath + "/Pre_Plan_Calendar.pdf"));
			//document.open();

			document.addAuthor("tg");
			document.addCreationDate();
			document.addProducer();
			document.addCreator("tg");
			document.addTitle("Pre Plan Calendar");
			document.setPageSize(PageSize.A4);
			document.setMargins(60, 60, 60, 60);

			// open document
			document.open();
			
			rbean1 = prePlanDAO.getList(bean);

			String logoImage = "https://swifly.sfsline.com/img/sfslogopurple.png";
			//System.out.println("logoImage:::::::::::::" + logoImage);
			Image jpg = Image.getInstance(logoImage);
			jpg.setAbsolutePosition(30f, 780f);
			jpg.scaleAbsolute(150f, 40f);
			document.add(jpg);

			logoImage = "https://swifly.sfsline.com/img/sfslogopurple.png";
			jpg = Image.getInstance(logoImage);
			jpg.setAbsolutePosition(500f, 780f);
			jpg.scaleAbsolute(75f, 40f);
			document.add(jpg);
			//heading
			Font bfBold123 = new Font(FontFamily.HELVETICA, 12, Font.BOLD, new BaseColor(0, 0, 0));
			Paragraph paragraph = new Paragraph();			
			Paragraph paragraphmain = new Paragraph();
			Paragraph paragraphmain1 = new Paragraph();
			paragraphmain1 = new Paragraph("\n",bfBold123);
			paragraphmain = new Paragraph("PRE PLAN CALENDAR \n", bfBold123);
			paragraphmain.setAlignment(Element.ALIGN_CENTER);
			document.add(paragraphmain);
			document.add(paragraphmain1);
			
 			PdfPTable tablef = new PdfPTable(1);
			tablef.getDefaultCell().setBorder(0);
			
			Font bfBold12f = new Font(FontFamily.HELVETICA, 8, Font.BOLD, new BaseColor(0, 0, 0));
 			
			   float[] columnWidthsf = {9f,9f,9f};
			   //create PDF table with the given widths
				/*
				 * tablef = new PdfPTable(columnWidthsf); // set table width a percentage of the
				 * page width tablef.setWidthPercentage(115f);
				 * 
				 * insertCell(tablef,"PORT: "+
				 * list.get(0).getPortisocode()+"",Element.ALIGN_LEFT, 1, bfBold12f);
				 * insertCell(tablef,"LOCATION : "+list.get(0).getDepot()+"",Element.ALIGN_LEFT,
				 * 1, bfBold12f);
				 * insertCell(tablef,"CURRENCY : "+list.get(0).getCurrency()+"",Element.
				 * ALIGN_LEFT, 1, bfBold12f);
				 * 
				 * 
				 * tablef.setSpacingAfter(15f); document.add(tablef);
				 */

			   
 // starting for table			

			PdfPTable table = new PdfPTable(1);
			PdfPTable stable4 = new PdfPTable(1);
			 
			table.getDefaultCell().setBorder(1);
			Font bfBold12 = new Font(FontFamily.HELVETICA, 8, Font.BOLD, new BaseColor(0, 0, 0));
			Font bf12 = new Font(FontFamily.HELVETICA, 8);
			table.addCell("\n");
		
			 table = new PdfPTable(2);
			 table.getDefaultCell().setBorder(0);
			 table.setWidthPercentage(115);
			 
			 //specify column widths
			 float[] scolumnWidths4 = {12f};
			 
			 stable4 = new PdfPTable(scolumnWidths4);
			 stable4.setWidthPercentage(100f);
				
			 Font tableFont = FontFactory.getFont("Helvetica", 10, Font.BOLD);
			 table.addCell("\n");
				 
			 DecimalFormat df = new DecimalFormat("0.00");
			 document.add(table);
			    
				   //specify column widths
				   float[] columnWidths = {10f, 15f, 10f, 10f,8f,8f,8f,8f,10f,10f};
				   //create PDF table with the given widths
				   PdfPTable table1 = new PdfPTable(columnWidths);
				   // set table width a percentage of the page width
				   table1.setWidthPercentage(115f);
				// insert column headings
				   
			  insertCell(table1, "Date", Element.ALIGN_CENTER, 1, bfBold12);			  
			  insertCell(table1, "Current Date", Element.ALIGN_CENTER, 1, bfBold12);
			  insertCell(table1, "Territory Code", Element.ALIGN_CENTER, 1, bfBold12);
			  insertCell(table1, "Customer", Element.ALIGN_CENTER, 1, bfBold12);	
			  /*insertCell(table1, "LOCATION", Element.ALIGN_CENTER, 1, bfBold12);				  
			  insertCell(table1, "CURRENCY", Element.ALIGN_CENTER, 1, bfBold12);*/
			  insertCell(table1, "New/Existing", Element.ALIGN_CENTER, 1, bfBold12);
			  insertCell(table1, "Customer Type", Element.ALIGN_CENTER, 1, bfBold12);
			  insertCell(table1, "Area-Location", Element.ALIGN_CENTER, 1, bfBold12);
			  
			  insertCell(table1, "Mode", Element.ALIGN_CENTER, 1, bfBold12);
			  insertCell(table1, "Appointment", Element.ALIGN_CENTER, 1, bfBold12);
			  insertCell(table1, "Time Slot", Element.ALIGN_CENTER, 1, bfBold12);
			  /*insertCell(table1, "STATUS", Element.ALIGN_CENTER, 1, bfBold12);*/
			
			table.setHeaderRows(1);						
			
//							   
			double orderTotal, total = 0;

			 int count = 1; 
			
			 for(PrePlanDetailBean detail : rbean1.getList())
			 {
				 BaseColor color = BaseColor.BLACK;
					/*
					 * if (detail.getBlNo()==null) detail.setBlNo("");
					 */
				 
				 insertCell(table1, "" +detail.getMeetDate()+"" , Element.ALIGN_CENTER,color, 1, bf12); 
				 insertCell(table1, "" +detail.getCreatedDate()+"" , Element.ALIGN_CENTER,color, 1, bf12);
				 insertCell(table1, "" +detail.getTerritoryCodeDtl()+"" , Element.ALIGN_CENTER,color, 1, bf12);
				 insertCell(table1, "" +detail.getCustomerName()+"" , Element.ALIGN_CENTER,color, 1, bf12);
				/* insertCell(table1, "" +detail.getDepot()+"" , Element.ALIGN_CENTER,color, 1, bf12);
				 insertCell(table1, "" +detail.getCurrency()+"" , Element.ALIGN_CENTER,color, 1, bf12);	*/
				 insertCell(table1, "" +detail.getCustomerType()+"" , Element.ALIGN_CENTER,color, 1, bf12);
				 insertCell(table1, "" +detail.getActivity()+"" , Element.ALIGN_CENTER,color, 1, bf12);
				 insertCell(table1, "" +detail.getLocationDtl()+"" , Element.ALIGN_CENTER,color, 1, bf12);
				/* insertCell(table1, "" +detail.getStatus()+"" , Element.ALIGN_CENTER,color, 1, bf12);	*/	
				 
				 insertCell(table1, "" +detail.getMode()+"" , Element.ALIGN_CENTER,color, 1, bf12);
				 insertCell(table1, "" +detail.getAppointment()+"" , Element.ALIGN_CENTER,color, 1, bf12);
				 insertCell(table1, "" +detail.getPlanTimeSlot()+"" , Element.ALIGN_CENTER,color, 1, bf12);
			
				 cnttotal +=1;
 				 count++;  
 				 
			}


			 
			 paragraph.add(table1);
			
 			 document.add(paragraph);
 			//document.newPage();
 			
			document.close ();
			writer.close();

			bean.setIsSuccess(true);

		} catch (Exception e) {
			bean.setIsSuccess(false);
			bean.setMessage("No data !");
			e.printStackTrace();

		}
		return rbean1;

	}
	
	
	 private void insertCell(PdfPTable table, String text, int align, int colspan, Font font){
		   
		  //create a new cell with the specified Text and Font
		  PdfPCell cell = new PdfPCell(new Phrase(text.trim(), font));
		  //set the cell alignment
		  cell.setHorizontalAlignment(align);
		  //set the cell column span in case you want to merge two or more cells
		  cell.setColspan(colspan);
		  //in case there is no text and you wan to create an empty row
		  if(text.trim().equalsIgnoreCase("")){
		   cell.setMinimumHeight(30f);  //10F
		  }
		  //add the call to the table
		  table.addCell(cell);
		   
		 }
	 
	 
		private static void insertCellrow(PdfPTable table, String text, int align,  int colspan, int rowspan, com.itextpdf.text.Font font,int borderbottom ){
			   
			  //create a new cell with the specified Text and Font
			  PdfPCell cell = new PdfPCell(new Phrase(text.trim(), (com.itextpdf.text.Font) font));
			  //set the cell alignment
			  cell.setHorizontalAlignment(align);
			  //set the cell column span in case you want to merge two or more cells
			 cell.setColspan(colspan);
			  
			  cell.setRowspan(rowspan);
			 
			  
			  //in case there is no text and you wan to create an empty row
			  if(text.trim().equalsIgnoreCase("")){
			   //cell.setMinimumHeight(50f);
			  }
			  //add the call to the table
			  
				  cell.setBorder(borderbottom);
			
			  table.addCell(cell);
			   
			 }
		
		
		private void insertCell(PdfPTable table, String text, int align,BaseColor color, int colspan, Font font){
			   
			  //create a new cell with the specified Text and Font
			  PdfPCell cell = new PdfPCell(new Phrase(text.trim(), (com.itextpdf.text.Font) font));
			  //set the cell alignment
			  cell.setHorizontalAlignment(align);
			  //set the cell column span in case you want to merge two or more cells
			  cell.setColspan(colspan);
			  cell.setBorderColor(color);
			  //in case there is no text and you wan to create an empty row
			  if(text.trim().equalsIgnoreCase("")){
			   cell.setMinimumHeight(10f);  //10F
			  }
			  //add the call to the table
			  table.addCell(cell);
			   
			 }
}
