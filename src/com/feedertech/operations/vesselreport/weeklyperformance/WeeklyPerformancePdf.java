package com.feedertech.operations.vesselreport.weeklyperformance;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.ArrayUtils;

import com.feedertech.common.model.SelectivityBean;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;

public class WeeklyPerformancePdf {
	
	// create table
	public PdfPTable createTable(List<WeeklyPerformanceBean> ob,List<WeeklyPerformanceBean> tp, WeeklyPerformanceBean objWeeklyPerformances,List<SelectivityBean> subList) throws DocumentException {

		
		List<Float> floatwidth = new ArrayList<Float>();
		floatwidth.addAll(Arrays.asList(new Float[] {0.8f, 1.2f, 1f, 3.5f} ));
		for(SelectivityBean tmp: subList){
			floatwidth.add( 0.6f);
		}
		floatwidth.addAll(Arrays.asList(new Float[] {0.6f, 0.8f, 0.8f, 1f, 1f, 1.2f } ));
		Float[] floatwid = floatwidth.toArray(new Float[floatwidth.size()]);
	    float[] primitives = ArrayUtils.toPrimitive(floatwid);
	 // create 9 column table
	 		PdfPTable table = new PdfPTable(floatwidth.size());

	 		// set the width of the table to 100% of page
	 		table.setWidthPercentage(100);
//	 		table.setWidthPercentage(550 / 5.23f);
	 		// set relative columns width
		table.setWidths(primitives);

		// ----------------Table Header "Title"----------------
		// font
		Font font = new Font(FontFamily.HELVETICA, 10, Font.BOLD, new BaseColor(0, 32, 96));
		// create header cell
		PdfPCell cell = new PdfPCell(new Phrase("WEEKLY PERFORMANCE REPORT WEEK#" + objWeeklyPerformances.getWeek(), font));
		// set Column span "1 cell = 9 cells width"
		cell.setColspan(10);
		// set style
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
		// add to table
		table.addCell(cell);
		Font fontHdr = new Font(FontFamily.HELVETICA, 9, Font.BOLD, new BaseColor(0, 32, 96));
		PdfPCell cell1 = new PdfPCell(new Phrase("Voyages completed between " + objWeeklyPerformances.getFromDate() + " to " + objWeeklyPerformances.getToDate(), fontHdr));
		// set Column span "1 cell = 9 cells width"
		cell1.setColspan(10);
		// set style
		cell1.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell1.setVerticalAlignment(Element.ALIGN_MIDDLE);
		// add to table
		table.addCell(cell1);

		Font font1 = new Font(FontFamily.HELVETICA, 8, Font.BOLD, new BaseColor(0, 32, 96));
		Font font2 = new Font(FontFamily.HELVETICA, 6, Font.BOLD, new BaseColor(0, 32, 96));
		Font font3 = new Font(FontFamily.HELVETICA, 10, Font.BOLD, BaseColor.RED);
		table.addCell(createValueCell("SECTOR"));
		table.addCell(createValueCell("VESSEL"));
		table.addCell(createValueCell("VOYAGE"));
		table.addCell(createValueCell("PORT ROTATION"));
		for(SelectivityBean tmp: subList){
			table.addCell(createValueCell(tmp.getText()));
		}
		table.addCell(createValueCell("TEU"));
		cell = new PdfPCell(new Phrase("R/V Days", font1));
		cell.setColspan(2);
		valueCellStyle(cell);
		table.addCell(cell);
		table.addCell(createValueCell("REVENUE"));
		table.addCell(createValueCell("COST"));
		table.addCell(createValueCell("P&L"));
		cell = new PdfPCell(new Phrase("PROFORMA", font2));
		valueCellStyle(cell);
		table.addCell(cell);
		cell = new PdfPCell(new Phrase("PERFORMED", font2));
		valueCellStyle(cell);
		table.addCell(cell);
		String companyCodePdf = "",thirdParty="";
		double performa = 0;
		double performed = 0;
		double teus = 0;
		double revenue = 0;
		double cost = 0;
		double pl = 0;
		double performaTotal = 0;
		double performedTotal = 0;
		double teusTotal = 0;
		double revenueTotal = 0;
		double costTotal = 0;
		double plTotal = 0;
		DecimalFormat df = new DecimalFormat("##.00");
		DecimalFormat df1 = new DecimalFormat("$###,##0");
		DecimalFormat df2 = new DecimalFormat("#,#0");

		try {
			cell = new PdfPCell(new Phrase("Marsa Ocean-OWN", font3));
			cell.setColspan(10);
			valueCellStyle(cell);
			table.addCell(cell);
			performa = 0;
			performed = 0;
			teus = 0;
			revenue = 0;
			cost = 0;
			pl = 0;
			for (int i = 0; i < ob.size(); i++) {
				WeeklyPerformanceBean wpobj = ob.get(i);
				table.addCell(createValueCell2(wpobj.getSECTOR_ID()));
				table.addCell(createValueCell2(wpobj.getVesselName()));
				table.addCell(createValueCell2(wpobj.getVOYAGE_ID()));
				table.addCell(createValueCell2(wpobj.getPORT_ROTATION()));
				for(SelectivityBean tmp : subList){
//					table.addCell(createValueCell1(""+weeklyPerformanceService.getSubslotTeus(objWeeklyPerformances.getVOYAGE_ID(), tmp.getId()) ));
				}
				table.addCell(createValueCell1(wpobj.getTEUS()));
				teus = teus + Double.parseDouble(wpobj.getTEUS());
				table.addCell(createValueCell1(wpobj.getPROFORMA()));
				performa = performa + Double.parseDouble(wpobj.getPROFORMA());
				table.addCell(createValueCell1(wpobj.getPERFORMED()));
				performed = performed + Double.parseDouble(wpobj.getPERFORMED());
				
				table.addCell(createValueCell1(df1.format(Double.parseDouble(wpobj.getRevenue()))));
				revenue = revenue + Double.parseDouble(wpobj.getRevenue());
				table.addCell(createValueCell1(df1.format(Double.parseDouble(wpobj.getCost()))));
				cost = cost + Double.parseDouble(wpobj.getCost());
				table.addCell(createValueCell1(df1.format(Double.parseDouble(wpobj.getProfitLoss()))));
				pl = pl + Double.parseDouble(wpobj.getProfitLoss());
				performaTotal += Double.parseDouble(wpobj.getPROFORMA());
				performedTotal += Double.parseDouble(wpobj.getPERFORMED());
				teusTotal += Double.parseDouble(wpobj.getTEUS());
				revenueTotal += Double.parseDouble(wpobj.getRevenue());
				costTotal += Double.parseDouble(wpobj.getCost());
				plTotal += Double.parseDouble(wpobj.getProfitLoss());
			}
			cell = new PdfPCell(new Phrase("TOTAL", font1));
			cell.setColspan(4);
			valueCellStyle(cell);
			table.addCell(cell);
			table.addCell(createValueCell3(df.format(performa)));
			table.addCell(createValueCell3(df.format(performed)));
			table.addCell(createValueCell3(String.valueOf(teus)));
			table.addCell(createValueCell3(df1.format(revenue)));
			table.addCell(createValueCell3(df1.format(cost)));
			table.addCell(createValueCell3(df1.format(pl)));
			
			cell = new PdfPCell(new Phrase("Marsa Ocean-Third Party", font3));
			cell.setColspan(10);
			valueCellStyle(cell);
			table.addCell(cell);
			performa = 0;
			performed = 0;
			teus = 0;
			revenue = 0;
			cost = 0;
			pl = 0;
			for (int i = 0; i < tp.size(); i++) {
				WeeklyPerformanceBean wpobj = tp.get(i);
				table.addCell(createValueCell2(wpobj.getSECTOR_ID()));
				table.addCell(createValueCell2(wpobj.getVesselName()));
				table.addCell(createValueCell2(wpobj.getVOYAGE_ID()));
				table.addCell(createValueCell2(wpobj.getPORT_ROTATION()));
				for(SelectivityBean tmp : subList){
//					table.addCell(createValueCell1(""+weeklyPerformanceService.getSubslotTeus(objWeeklyPerformances.getVOYAGE_ID(), tmp.getId()) ));
				}
				table.addCell(createValueCell1(wpobj.getTEUS()));
				teus = teus + Double.parseDouble(wpobj.getTEUS());
				table.addCell(createValueCell1(wpobj.getPROFORMA()));
				performa = performa + Double.parseDouble(wpobj.getPROFORMA());
				table.addCell(createValueCell1(wpobj.getPERFORMED()));
				performed = performed + Double.parseDouble(wpobj.getPERFORMED());
				table.addCell(createValueCell1(df1.format(Double.parseDouble(wpobj.getRevenue()))));
				revenue = revenue + Double.parseDouble(wpobj.getRevenue());
				table.addCell(createValueCell1(df1.format(Double.parseDouble(wpobj.getCost()))));
				cost = cost + Double.parseDouble(wpobj.getCost());
				table.addCell(createValueCell1(df1.format(Double.parseDouble(wpobj.getProfitLoss()))));
				pl = pl + Double.parseDouble(wpobj.getProfitLoss());
				performaTotal += Double.parseDouble(wpobj.getPROFORMA());
				performedTotal += Double.parseDouble(wpobj.getPERFORMED());
				teusTotal += Double.parseDouble(wpobj.getTEUS());
				revenueTotal += Double.parseDouble(wpobj.getRevenue());
				costTotal += Double.parseDouble(wpobj.getCost());
				plTotal += Double.parseDouble(wpobj.getProfitLoss());
			}
			
//			for (int i = 0; i < ob.size(); i++) {
//				WeeklyPerformanceBean wpobj = ob.get(i);
//				if (!companyCodePdf.equals(wpobj.getCompanyCode()) || !thirdParty.equals(wpobj.getTHIRD_PARTY())) {
//					if (i != 0) {
//						cell = new PdfPCell(new Phrase("TOTAL", font1));
//						cell.setColspan(4);
//						valueCellStyle(cell);
//						table.addCell(cell);
//						table.addCell(createValueCell3(df.format(performa)));
//						table.addCell(createValueCell3(df.format(performed)));
//						table.addCell(createValueCell3(String.valueOf(teus)));
//						table.addCell(createValueCell3(df1.format(revenue)));
//						table.addCell(createValueCell3(df1.format(cost)));
//						table.addCell(createValueCell3(df1.format(pl)));
//
//					}
//					if(wpobj.getTHIRD_PARTY().equalsIgnoreCase("S")){
//						cell = new PdfPCell(new Phrase(wpobj.getCompanyName(), font3));
//					}else{
//						cell = new PdfPCell(new Phrase(wpobj.getCompanyName()+" - Third Party", font3));
//					}
//					cell.setColspan(10);
//					valueCellStyle(cell);
//					table.addCell(cell);
//					performa = 0;
//					performed = 0;
//					teus = 0;
//					revenue = 0;
//					cost = 0;
//					pl = 0;
//					table.addCell(createValueCell2(wpobj.getSECTOR_ID()));
//					table.addCell(createValueCell2(wpobj.getVesselName()));
//					table.addCell(createValueCell2(wpobj.getVOYAGE_ID()));
//					table.addCell(createValueCell2(wpobj.getPORT_ROTATION()));
//					table.addCell(createValueCell1(wpobj.getPROFORMA()));
//					performa = performa + Double.parseDouble(wpobj.getPROFORMA());
//					table.addCell(createValueCell1(wpobj.getPERFORMED()));
//					performed = performed + Double.parseDouble(wpobj.getPERFORMED());
//					table.addCell(createValueCell1(wpobj.getTEUS()));
//					teus = teus + Double.parseDouble(wpobj.getTEUS());
//					table.addCell(createValueCell1(df1.format(Double.parseDouble(wpobj.getRevenue()))));
//					revenue = revenue + Double.parseDouble(wpobj.getRevenue());
//					table.addCell(createValueCell1(df1.format(Double.parseDouble(wpobj.getCost()))));
//					cost = cost + Double.parseDouble(wpobj.getCost());
//					table.addCell(createValueCell1(df1.format(Double.parseDouble(wpobj.getProfitLoss()))));
//					pl = pl + Double.parseDouble(wpobj.getProfitLoss());
//					performaTotal += Double.parseDouble(wpobj.getPROFORMA());
//					performedTotal += Double.parseDouble(wpobj.getPERFORMED());
//					teusTotal += Double.parseDouble(wpobj.getTEUS());
//					revenueTotal += Double.parseDouble(wpobj.getRevenue());
//					costTotal += Double.parseDouble(wpobj.getCost());
//					plTotal += Double.parseDouble(wpobj.getProfitLoss());
//				} else {
//					table.addCell(createValueCell2(wpobj.getSECTOR_ID()));
//					table.addCell(createValueCell2(wpobj.getVesselName()));
//					table.addCell(createValueCell2(wpobj.getVOYAGE_ID()));
//					table.addCell(createValueCell2(wpobj.getPORT_ROTATION()));
//					table.addCell(createValueCell1(wpobj.getPROFORMA()));
//					performa = performa + Double.parseDouble(wpobj.getPROFORMA());
//					table.addCell(createValueCell1(wpobj.getPERFORMED()));
//					performed = performed + Double.parseDouble(wpobj.getPERFORMED());
//					table.addCell(createValueCell1(wpobj.getTEUS()));
//					teus = teus + Double.parseDouble(wpobj.getTEUS());
//					table.addCell(createValueCell1(df1.format(Double.parseDouble(wpobj.getRevenue()))));
//					revenue = revenue + Double.parseDouble(wpobj.getRevenue());
//					table.addCell(createValueCell1(df1.format(Double.parseDouble(wpobj.getCost()))));
//					cost = cost + Double.parseDouble(wpobj.getCost());
//					table.addCell(createValueCell1(df1.format(Double.parseDouble(wpobj.getProfitLoss()))));
//					pl = pl + Double.parseDouble(wpobj.getProfitLoss());
//
//					performaTotal += Double.parseDouble(wpobj.getPROFORMA());
//					performedTotal += Double.parseDouble(wpobj.getPERFORMED());
//					teusTotal += Double.parseDouble(wpobj.getTEUS());
//					revenueTotal += Double.parseDouble(wpobj.getRevenue());
//					costTotal += Double.parseDouble(wpobj.getCost());
//					plTotal += Double.parseDouble(wpobj.getProfitLoss());
//				}
//				companyCodePdf = wpobj.getCompanyCode();
//				thirdParty=wpobj.getTHIRD_PARTY();
//			}
			cell = new PdfPCell(new Phrase("TOTAL", font1));
			cell.setColspan(4);
			valueCellStyle(cell);
			table.addCell(cell);
			table.addCell(createValueCell3(df.format(performa)));
			table.addCell(createValueCell3(df.format(performed)));
			table.addCell(createValueCell3(String.valueOf(teus)));
			table.addCell(createValueCell3(df1.format(revenue)));
			table.addCell(createValueCell3(df1.format(cost)));
			table.addCell(createValueCell3(df1.format(pl)));

			cell = new PdfPCell(new Phrase("GRAND TOTAL", font1));
			cell.setColspan(4);
			valueCellStyle(cell);
			table.addCell(cell);
			table.addCell(createValueCell3(df.format(performaTotal)));
			table.addCell(createValueCell3(df.format(performedTotal)));
			table.addCell(createValueCell3(String.valueOf(teusTotal)));
			table.addCell(createValueCell3(df1.format(revenueTotal)));
			table.addCell(createValueCell3(df1.format(costTotal)));
			table.addCell(createValueCell3(df1.format(plTotal)));

		} catch (Exception e) {
			e.printStackTrace();
		}

		return table;
	}

	// create cells
	private static PdfPCell createValueCell(String text) {
		// font
		Font font = new Font(FontFamily.HELVETICA, 8, Font.BOLD, new BaseColor(0, 32, 96));

		// create cell
		PdfPCell cell = new PdfPCell(new Phrase(text, font));
		cell.setRowspan(2);
		// set style
		valueCellStyle(cell);
		return cell;
	}

	private static PdfPCell createValueCell1(String text) {
		// font
		Font font = new Font(FontFamily.HELVETICA, 8, Font.NORMAL, new BaseColor(0, 32, 96));

		// create cell
		PdfPCell cell = new PdfPCell(new Phrase(text, font));
		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		cell.setVerticalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	private static PdfPCell createValueCell2(String text) {
		// font
		Font font = new Font(FontFamily.HELVETICA, 8, Font.NORMAL, new BaseColor(0, 32, 96));

		// create cell
		PdfPCell cell = new PdfPCell(new Phrase(text, font));

		cell.setHorizontalAlignment(Element.ALIGN_LEFT);
		cell.setVerticalAlignment(Element.ALIGN_LEFT);
		return cell;
	}

	private static PdfPCell createValueCell3(String text) {
		// font
		Font font = new Font(FontFamily.HELVETICA, 8, Font.BOLD, new BaseColor(0, 32, 96));

		// create cell
		PdfPCell cell = new PdfPCell(new Phrase(text, font));

		cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
		cell.setVerticalAlignment(Element.ALIGN_RIGHT);
		return cell;
	}

	public static void valueCellStyle(PdfPCell cell) {
		// alignment
		cell.setHorizontalAlignment(Element.ALIGN_CENTER);
		cell.setVerticalAlignment(Element.ALIGN_MIDDLE);

		// padding
		// cell.setPaddingTop(0f);
		// cell.setPaddingBottom(5f);

		// border
		// cell.setBorder(0);
		// cell.setBorderWidthBottom(0.5f);

		// height
		cell.setMinimumHeight(18f);
	}
}