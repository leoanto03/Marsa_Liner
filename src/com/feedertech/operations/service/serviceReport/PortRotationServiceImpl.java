package com.feedertech.operations.service.serviceReport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PortRotationServiceImpl implements PortRotationService {

	@Autowired
	PortRotationDAO objDistanceDAO;

	@Override
	public List<PortRotationBean> getServiceList(int limit, int offset) throws Exception {
		return objDistanceDAO.getServiceList(limit, offset);
	}
	
	@Override
	public PortRotationResultBean addDistance(PortRotationBean objDistanceBean) throws Exception {
		return objDistanceDAO.addDistance(objDistanceBean);
	}

	@Override
	public PortRotationBean getserviceValues(String sNo) throws Exception {
		return objDistanceDAO.getserviceValues(sNo);
	}

	@Override
	public PortRotationResultBean updateService(PortRotationBean objBean) throws Exception {
		return objDistanceDAO.updateService(objBean);
	}

	@Override
	public boolean deleteRob(String dNo) throws Exception {
		return objDistanceDAO.deleteRob(dNo);
	}
	
	@Override
	public PortRotationBean getvesseldetails(String vesselcode) throws Exception {
		return objDistanceDAO.getvesseldetails(vesselcode);
	}

	@Override
	public PortRotationResultBean getport() throws Exception {
		// TODO Auto-generated method stub
		return objDistanceDAO.getport();
	}

	@Override
	public PortRotationResultBean getsector() throws Exception {
		// TODO Auto-generated method stub
		return objDistanceDAO.getsector();
	}

	@Override
	public PortRotationResultBean editView(String dNo) throws Exception {
		// TODO Auto-generated method stub
		return objDistanceDAO.editView(dNo);
	}
	
	@Override
	public PortRotationResultBean porjectView(int dNo,String port) throws Exception {
		// TODO Auto-generated method stub
		return objDistanceDAO.porjectView(dNo,port);
	}
	
	@Override
	public PortRotationResultBean porjectcost(int dNo) throws Exception {
		// TODO Auto-generated method stub
		return objDistanceDAO.porjectcost(dNo);
	}

	@Override
	public PortRotationResultBean excelExport(String path, int dNo,String port) throws Exception {
		
		PortRotationResultBean resultBean = new PortRotationResultBean();
		
		PortRotationResultBean PortRotationResultBean = porjectView(dNo,port);
		PortRotationResultBean PortRotationResultBean1 = porjectcost(dNo);
		
		List<PortRotationBean> listbean = PortRotationResultBean.getlServiceBean();
		List<PortRotationBean> listbean1 = PortRotationResultBean.getPortlist();
		List<PortRotationBean> listtlportcost = PortRotationResultBean.getListBean1();
		//List<PortRotationBean> listcost = PortRotationResultBean1.getlServiceBean();
		
		if(!listbean.isEmpty()){
			
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_LEFT);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.BLACK.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);

			

			HSSFCellStyle my_styleh1 = workbook.createCellStyle();
			my_styleh1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_styleh1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_styleh1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_styleh1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_styleh1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleh1.setAlignment(my_style.ALIGN_LEFT);			
			my_styleh1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_styleh1.setFillPattern(my_style.SOLID_FOREGROUND);
		
			Font fonth1 = workbook.createFont();
			fonth1.setFontHeight((short) 200);
			fonth1.setFontName("Arial");
			fonth1.setColor(HSSFColor.BLACK.index);
			fonth1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fonth1.setFontHeightInPoints((short) 10);
			my_styleh1.setFont(fonth1);
			
			
			
			HSSFCellStyle my_stylet1 = workbook.createCellStyle();
			my_stylet1.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_stylet1.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_stylet1.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_stylet1.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_stylet1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_stylet1.setAlignment(my_style.ALIGN_RIGHT);
			my_stylet1.setFillForegroundColor(HSSFColor.WHITE.index);
			my_stylet1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font fontt = workbook.createFont();
			fontt.setFontHeight((short) 200);
			fontt.setFontName("Arial");
			fontt.setColor(HSSFColor.BLACK.index);
			fontt.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontt.setFontHeightInPoints((short) 10);
			my_stylet1.setFont(fontt);
			
			HSSFCellStyle my_stylet2 = workbook.createCellStyle();
			my_stylet2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_stylet2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_stylet2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_stylet2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_stylet2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_stylet2.setAlignment(my_style.ALIGN_RIGHT);
			my_stylet2.setFillForegroundColor(HSSFColor.WHITE.index);
			my_stylet2.setFillPattern(my_style.SOLID_FOREGROUND);
			Font fontt2 = workbook.createFont();
			fontt2.setFontHeight((short) 200);
			fontt2.setFontName("Arial");
			fontt2.setColor(HSSFColor.BLACK.index);			
			fontt2.setFontHeightInPoints((short) 10);
			my_stylet2.setFont(fontt2);
			
			HSSFCellStyle my_style_green = workbook.createCellStyle();
			my_style_green.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style_green.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style_green.setAlignment(my_style.ALIGN_LEFT);
			
			Font font_green = workbook.createFont();
			font_green.setColor(HSSFColor.GREEN.index);
			font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_green.setFont(font_green);
			
			
			HSSFCellStyle my_style_green_right_align = workbook.createCellStyle();
			my_style_green_right_align.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style_green_right_align.setAlignment(my_style.ALIGN_CENTER);
			my_style_green_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			font_green.setColor(HSSFColor.GREEN.index);
			font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_green_right_align.setFont(font_green);
			
			HSSFCellStyle my_style_red = workbook.createCellStyle();
			my_style_red.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style_red.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style_red.setAlignment(my_style.ALIGN_LEFT);
		
			Font font_red = workbook.createFont();
			font_red.setColor(HSSFColor.RED.index);
			font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_red.setFont(font_red);
			
			
			HSSFCellStyle my_style_red_right_align = workbook.createCellStyle();
			my_style_red_right_align.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style_red_right_align.setAlignment(my_style.ALIGN_CENTER);
			my_style_red_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			font_red.setColor(HSSFColor.RED.index);
			font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
			my_style_red_right_align.setFont(font_red); 
			
			HSSFCellStyle my_styled = workbook.createCellStyle();
			CreationHelper createHelper = workbook.getCreationHelper();
			my_styled.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_styled.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_styled.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_styled.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_styled.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_styled.setDataFormat(createHelper.createDataFormat().getFormat("dd/MM/yyyy")); 
	
			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_style3.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0"));
			
			/////
			HSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			mainHeaderStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			mainHeaderStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			mainHeaderStyle.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			Font font2 = workbook.createFont();

			font2.setFontHeight((short) 100);
			font2.setFontName("Arial");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 10);

			mainHeaderStyle.setFont(font2);
			
			HSSFCellStyle my_styleh2 = workbook.createCellStyle();
			my_styleh2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_styleh2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_styleh2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_styleh2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_styleh2.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_styleh2.setAlignment(my_style.ALIGN_LEFT);
			my_styleh2.setFillForegroundColor(HSSFColor.LIGHT_ORANGE.index);			
			my_styleh2.setFillPattern(my_style.SOLID_FOREGROUND);
		
			Font fonth2 = workbook.createFont();
			fonth2.setFontHeight((short) 200);
			fonth2.setFontName("Arial");
			fonth2.setColor(HSSFColor.WHITE.index);
			fonth2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fonth2.setFontHeightInPoints((short) 10);
			my_styleh2.setFont(fonth2);
			
			HSSFCellStyle my_stylet3 = workbook.createCellStyle();
			my_stylet3.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_stylet3.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_stylet3.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_stylet3.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_stylet3.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_stylet3.setAlignment(my_style.ALIGN_LEFT);
			my_stylet3.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			my_stylet3.setFillPattern(my_style.SOLID_FOREGROUND);
			Font fontt1 = workbook.createFont();
			fontt1.setFontHeight((short) 200);
			fontt1.setFontName("Arial");
			fontt1.setColor(HSSFColor.BLACK.index);
			fontt1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fontt1.setFontHeightInPoints((short) 10);
			my_stylet3.setFont(fontt1);
			
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			
			DataFormat fmt = workbook.createDataFormat(); 
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_style2.setDataFormat( fmt.getFormat("@"));
						
	// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("Project Declaration");
			
			// set main header
			setExcelMainHeader(excelSheet, mainHeaderStyle);
			
			// set header
			setExcelHeader(excelSheet, my_styleh1,my_styleh2,my_stylet3,listbean,listbean1);
			
			// set Data
			setExcelRows(excelSheet, listbean, listbean1,listtlportcost,
					my_style1, my_style2, my_style3, my_style_green,
					my_style_red, my_style_green_right_align,
					my_style_red_right_align,my_stylet1,my_stylet2,my_styled,my_styleh2);
			
			for (int i = 0; i < 43; i++) {
				excelSheet.autoSizeColumn(i);
			}
			
			// export excell
			String sFileUrl = writeExcel(workbook, path);
			
			resultBean.setFilePath(sFileUrl);					
			
		}
		
		return resultBean;
	}

	private void setExcelMainHeader(HSSFSheet excelSheet, HSSFCellStyle mainHeaderStyle) {	
		
		
		
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 2));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Project Declaration");
		cell.setCellStyle(mainHeaderStyle);
		
	}
	
	private void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_styleh1,HSSFCellStyle my_styleh2,HSSFCellStyle my_styleh3,List<PortRotationBean> beanList, List<PortRotationBean> listbean1) {
		try {

			
			int r1 = 3;
			
			List<String> header = new ArrayList<> (Arrays.asList("SERVICE ","Port Rotation","Vessel Name","Round Voy Days","NOM CAP","CAP @ 14.0 MT","Speed","IFO at Sea","IFO at Port/Idle","MGO at Sea","MGO at Port/Idle","Distance in NM","Sea Time in Days","Port Time in Days","GRT","NRT","Reefer Points","DWT","DRAFT","LOA","BEAM","CHARTER HIRE / DAY","R/V CHARTER HIRE","IFO Bunker price - JEA","IFO at Sea","IFO Port/Idle","MGO Bunker price","MGO at Sea","MGO Port/Idle","R/V BUNKER COST","TTL PORT COST","CHARTER HIRE","FUEL COST","PORT COST","ARMED GUARD","CREW BONUS","CL COVER","AGENCY FEE","SUEZ CANAL TOLL","DARDANELLES STRAIT (N/B + S/B)","EWRI, K&R, LOH","MISC","TOTAL COST","Cost / teu rtp","AVERAGE RATE"));	
			
			String dd ="";
			int temp = 15;
			for (int i = 0; i < listbean1.size(); i++) {
				dd =  listbean1.get(i).getPortName();
				if(temp==15) {
				header.add(header.size() - temp, dd);
				}else {
					header.add((header.size()-i) - temp, dd);
				}
				--temp;
				
			}
			
			
			for (int i = 0; i < header.size(); i++) {
				String currentHeader = header.get(i);
				if(i==0){
						Row r = excelSheet.createRow(r1 + i);
					   Cell cell = r.createCell(0);
					   cell.setCellStyle(my_styleh2);
					   cell.setCellValue( header.get(i));	
				}else{
					
					if(currentHeader.equals("R/V CHARTER HIRE") || currentHeader.equals("R/V BUNKER COST") || currentHeader.equals("TTL PORT COST") || currentHeader.equals("TOTAL COST") || currentHeader.equals("Cost / teu rtp") ||currentHeader.equals("AVERAGE RATE")){
						   Row r = excelSheet.createRow(r1 + i);
						   Cell cell = r.createCell(0);
						   cell.setCellStyle(my_styleh3);
						   cell.setCellValue( header.get(i));
					}else{						
						   Row r = excelSheet.createRow(r1 + i);
						   Cell cell = r.createCell(0);
						   cell.setCellStyle(my_styleh1);
						   cell.setCellValue( header.get(i));
						
					}
				}
				   				   
				}
			
			/*for (int i = 0; i < 20; i++) {
				excelSheet.autoSizeColumn(i);
			}*/

			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String writeExcel(HSSFWorkbook myWorkBook, String path) {


        Date currentDate = new Date();
		String sOutFile = path + "/" + "Project_Declaration_Report" + currentDate.getDate() + "_" + currentDate.getHours() + "_" + currentDate.getMinutes() + "_" + currentDate.getSeconds() + ".xls";
		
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
			url =sOutFile;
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
	
	
	private void setExcelRows(HSSFSheet excelSheet, List<PortRotationBean> beanList, List<PortRotationBean> listbean1, List<PortRotationBean> listtlportcost, HSSFCellStyle my_style1, HSSFCellStyle my_style2, HSSFCellStyle my_style3, HSSFCellStyle my_style_green, HSSFCellStyle my_style_red, HSSFCellStyle my_style_green_right_align, HSSFCellStyle my_style_red_right_align,HSSFCellStyle my_stylet1,HSSFCellStyle my_stylet2,HSSFCellStyle my_styled,HSSFCellStyle my_styleh2) {

		
	
		try {
										
			List<String> header = new ArrayList<> (Arrays.asList("SERVICE ","Port Rotation","Vessel Name","Round Voy Days","NOM CAP","CAP @ 14.0 MT","Speed","IFO at Sea","IFO at Port/Idle","MGO at Sea","MGO at Port/Idle","Distance in NM","Sea Time in Days","Port Time in Days","GRT","NRT","Reefer Points","DWT","DRAFT","LOA","BEAM","CHARTER HIRE / DAY","R/V CHARTER HIRE","IFO Bunker price - JEA","IFO at Sea","IFO Port/Idle","MGO Bunker price","MGO at Sea","MGO Port/Idle","R/V BUNKER COST","TTL PORT COST","CHARTER HIRE","FUEL COST","PORT COST","ARMED GUARD","CREW BONUS","CL COVER","AGENCY FEE","SUEZ CANAL TOLL","DARDANELLES STRAIT (N/B + S/B)","EWRI, K&R, LOH","MISC","TOTAL COST","Cost / teu rtp","AVERAGE RATE"));	
			
			String dd ="";
			int temp = 15;
			for (int i = 0; i < listbean1.size(); i++) {
				dd =  listbean1.get(i).getPortName();
				if(temp==15) {
				header.add(header.size() - temp, dd);
				}else {
					header.add((header.size()-i) - temp, dd);
				}
				--temp;
				
			}
			
			
			for (int j = 0; j < beanList.size(); j++) {
				int record = 3;
				int count = 1;
				
				double total = 0.0;
				double Costteurtp = 0.0;
				
				total = beanList.get(j).getRvcharterHire()+beanList.get(j).getRvbunkercost()+listtlportcost.get(j).getTtlportCost()+beanList.get(j).getGuardCode()+beanList.get(j).getAgencyFee()+beanList.get(j).getEwriCost()+beanList.get(j).getMiscCost() +beanList.get(j).getCrewbonus()+beanList.get(j).getClcover()+beanList.get(j).getSuezcanaltool()+beanList.get(j).getDaradanellesnbsb();
				Costteurtp =total/ beanList.get(j).getEffectivecapacity();
				
				// Limiting the number of decimal places to 2
				DecimalFormat df = new DecimalFormat("#.##");
				String formattedCostteurtp = df.format(Costteurtp);
				Costteurtp = Double.parseDouble(formattedCostteurtp);
					
					Row row = excelSheet.getRow(record++);	
					Cell cell = row.createCell(1);
					cell.setCellStyle(my_styleh2);
					cell.setCellValue(beanList.get(j).getServiceName());
					
					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getPortName());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getVesselId());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getVoyageDays());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getNominalcapacity());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getEffectivecapacity());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getSpeed());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getIfosea());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getIfoport());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getMgosea());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getMgoport());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getDistanceIn());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getSeatimeDays());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getPorttimeDays());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getGrt());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getNrt());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getReefer());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getDwt());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getDraft());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(Double.parseDouble(beanList.get(j).getLoa()));

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getBeam());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getChireDays());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style1);
					cell.setCellValue(beanList.get(j).getRvcharterHire());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getIforateperton());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getIfoatSea());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getIfoportidle());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getMdrateperton());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getMgoatsea());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getMgoportidle());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style1);
					cell.setCellValue(beanList.get(j).getRvbunkercost());//

					for (int i1 = 0; i1 < listbean1.size(); i1++) {
						row = excelSheet.getRow(record++);	
						cell = row.createCell(1);
						cell.setCellStyle(my_style2);
						cell.setCellValue(listbean1.get(i1).getPortCost());
					}
					
					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style1);
					cell.setCellValue(listtlportcost.get(j).getTtlportCost());//

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getRvcharterHire());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getRvbunkercost());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(listtlportcost.get(j).getTtlportCost());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getGuardCode());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getCrewbonus());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getClcover());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getAgencyFee());
					
					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getSuezcanaltool());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getDaradanellesnbsb());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getEwriCost());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style2);
					cell.setCellValue(beanList.get(j).getMiscCost());

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style1);
					cell.setCellValue(total);//

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style1);
					cell.setCellValue(Costteurtp);//

					row = excelSheet.getRow(record++);	
					cell = row.createCell(1);
					cell.setCellStyle(my_style1);
					cell.setCellValue(Costteurtp);//

										
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public PortRotationResultBean getprojectschedularDtl() throws Exception {
		// TODO Auto-generated method stub
		return objDistanceDAO.getprojectschedularDtl();
	}
	
	@Override
	public PortRotationResultBean getPortCostDetails(String portCodes) throws Exception {
		return objDistanceDAO.getPortCostDetails(portCodes);
	}

	@Override
	public PortRotationResultBean getgetvesseldetails() throws Exception {
		// TODO Auto-generated method stub
		return objDistanceDAO.getgetvesseldetails();
	}

	@Override
	public PortRotationResultBean getproformadetails(PortRotationBean proformadetails) {
		return objDistanceDAO.getproformadetails(proformadetails);
	}

	@Override
	public PortRotationResultBean getportdetails(PortRotationBean objDistanceBean) {
		return objDistanceDAO.getportdetails(objDistanceBean);
	}

	@Override
	public PortRotationResultBean saveprofodetails(PortRotationBean objDistanceBean) {
		return objDistanceDAO.saveprofodetails(objDistanceBean);
	}

	@Override
	public PortRotationResultBean saveportcostlist(PortRotationBean objDistanceBean) {
		return objDistanceDAO.saveportcostlist(objDistanceBean);
	}
	
	
	
	
	

	

}
