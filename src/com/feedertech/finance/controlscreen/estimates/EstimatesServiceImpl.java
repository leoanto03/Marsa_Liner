package com.feedertech.finance.controlscreen.estimates;

import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.transaction.approvals.agentCorrection.AgentCorrectionResultBean;
import com.feedertech.master.agencytariffmaster.AgencyTariffMasterBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

@Transactional
@Service
public class EstimatesServiceImpl implements EstimatesService {
	@Autowired
	EstimatesDAO estimatesDao;
	@Autowired 
	PortTariffDetailExcelService portTariffDetailExcelService;
	@Autowired
	PortTariffDetailsService portTariffDetailsService;
	
	@Override
	public EstimatesResultBean getEstimatesList() throws CustomException {
		return estimatesDao.getEstimatesList();
	}
	

	@Override
	public EstimatesResultBean getJVList() throws CustomException {
		return estimatesDao.getJVList();
	}
	@Override
	public EstimatesResultBean getEstimatesThirdPartyList() throws CustomException {
		return estimatesDao.getEstimatesThirdPartyList();
	}

	@Override
	public EstimatesResultBean getVesselList() throws CustomException {
		return estimatesDao.getVesselList();
	}

	@Override
	public EstimatesResultBean getVoyageList(String vesselCode) throws CustomException {
		return estimatesDao.getVoyageList(vesselCode);
	}

	@Override
	public EstimatesResultBean getVoyageDetails(String voyageCode) throws CustomException {
	/*	try{
			String voyageArr[]=voyageCode.split("-");
			
			List<PortTariffDetailsBean> objlist=new ArrayList<PortTariffDetailsBean>();
			portTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, voyageCode, voyageArr[0], objlist);			
			portTariffDetailsService.refreshdata(objlist,voyageArr[0], voyageCode);
		}catch(Exception e){
			e.printStackTrace();
		}*/
		
		return estimatesDao.getVoyageDetails(voyageCode);
	}
	
	@Override
	public EstimatesResultBean voyageHeaderdetails(String voyageCode) throws CustomException {
	/*	try{
			String voyageArr[]=voyageCode.split("-");
			
			List<PortTariffDetailsBean> objlist=new ArrayList<PortTariffDetailsBean>();
			portTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, voyageCode, voyageArr[0], objlist);			
			portTariffDetailsService.refreshdata(objlist,voyageArr[0], voyageCode);
		}catch(Exception e){
			e.printStackTrace();
		}*/
		
		return estimatesDao.voyageHeaderdetails(voyageCode);
	}
	
	@Override
	public EstimatesResultBean getVoyageDetailsView(String voyageCode,boolean isEdit,String estimateCode) throws CustomException {
	/*	try{
			String voyageArr[]=voyageCode.split("-");
			
			List<PortTariffDetailsBean> objlist=new ArrayList<PortTariffDetailsBean>();
			portTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, voyageCode, voyageArr[0], objlist);			
			portTariffDetailsService.refreshdata(objlist,voyageArr[0], voyageCode);
		}catch(Exception e){
			e.printStackTrace();
		}*/
		
		return estimatesDao.getVoyageDetailsView(voyageCode,isEdit,estimateCode);
	}
	

	@Override
	public List<SelectivityBean> getCurrencyList() throws CustomException {
		return estimatesDao.getCurrencyList();
	}

	@Override
	public List<SelectivityBean> getCompanyList() throws CustomException {
		return estimatesDao.getCompanyList();
	}

	@Override
	public EstimatesResultBean saveEstimates(Estimates estimatesObj) throws CustomException {
		return estimatesDao.saveEstimates(estimatesObj);
	}

	@Override
	public Estimates editEstimates(String userId, String estimateCode) {
		/*try{
			Estimates objEstimatesBean= estimatesDao.getVoyageCode(estimateCode);
			String voyageArr[]=objEstimatesBean.getVoyageId().split("-");
			
			List<PortTariffDetailsBean> objlist=new ArrayList<PortTariffDetailsBean>();
			portTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, objEstimatesBean.getVoyageId(), voyageArr[0], objlist);			
			portTariffDetailsService.refreshdata(objlist,voyageArr[0], objEstimatesBean.getVoyageId());
		}catch(Exception e){
			e.printStackTrace();
		}*/
		return estimatesDao.editEstimates(userId, estimateCode);
	}

	@Override
	public EstimatesResultBean updateEstimates(Estimates estimatesObj) {
		return estimatesDao.updateEstimates(estimatesObj);
	}

	@Override
	public boolean deleteEstimatesData(String estimateCode) {
		return estimatesDao.deleteEstimatesData(estimateCode); 
	}

	@Override
	public EstimatesResultBean approveEstimates(Estimates estimatesObj,String approveFrom) throws CustomException {
		return estimatesDao.approveEstimates(estimatesObj,approveFrom);
	}

	@Override
	public List<SelectivityBean> getVoyagePort(String voyage) throws CustomException {
		return estimatesDao.getVoyagePort(voyage);
	}

	@Override
	public EstimatesResultBean getPortPerformanceCost(String voyage) {
		
		return estimatesDao.getPortPerformanceCost(voyage);
	}

	@Override
	public EstimatesResultBean saveThirdPartyEstimates(Estimates estimatesObj) throws CustomException {
		return estimatesDao.saveThirdPartyEstimates(estimatesObj);
	}

	@Override
	public EstimatesResultBean updateThirdPartyEstimates(Estimates estimatesObj) {
		return estimatesDao.updateThirdPartyEstimates(estimatesObj);
	}

	@Override
	public EstimatesResultBean approveThirdPartyEstimates(Estimates estimatesObj,String approveFrom) throws CustomException {
		return estimatesDao.approveThirdPartyEstimates(estimatesObj,approveFrom);
	}

	@Override
	public Estimates viewEstimates(String userId, String estimateCode) {
		return estimatesDao.viewEstimates(userId, estimateCode);
	}
	
	
	
	@Override
	public AgentCorrectionResultBean insertFilescorrection(String id, List<String> filename, String path) {
		
		return estimatesDao.insertFilescorrection(id, filename, path);
		// TODO Auto-generated method stub
		
	}
	
	@Override
	public void updateFiles(String truckId, List<String> filename, String path, List<String> filepaths) {
		// TODO Auto-generated method stub
		estimatesDao.updateFiles(truckId, filename, path, filepaths);
		
	}
	
	@Override
	public Estimates viewEstimatesNew(String userId, String estimateCode) {
		return estimatesDao.viewEstimatesNew(userId, estimateCode);
	}
	

	@Override
	public List<EstimatesSlotDtl> getSlotCostDtl(Estimates estimates) throws CustomException {
		return estimatesDao.getSlotCostDtl(estimates);
	}
	
	@Override
	public List<EstimatesSlotDtl> getSlotCostDtl1(Estimates estimates) throws CustomException {
		return estimatesDao.getSlotCostDtl1(estimates);
	}
	@Override
	public  EstimatesResultBean getAmount(Estimates estimates) {
		return estimatesDao.getAmount(estimates);
	}
	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}
	public static String returnEmptyForNull(String inputString) {
		String s = "";
		if ( inputString == null || inputString.equals("") || inputString.equalsIgnoreCase("null")) {
			s = "";
		} else {
			s = inputString;
		}
		return s;
	}
	
	public static double returnEmptyForDouble(String inputString) {
		double s = 0.0;
		if ( inputString == null || inputString.equals("") || inputString.equalsIgnoreCase("null")) {
			s = 0.0;
		} else {
			s=Double.parseDouble(inputString);
		}
		return s;
	}
	@Override
	public EstimatesResultBean slotcostExcel(Estimates estimatesObj) {
		EstimatesResultBean bean=new EstimatesResultBean();
		try{
			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("SLOT COST");
			sheet1.setZoom(4, 5);

			CellStyle style = wb.createCellStyle();
			org.apache.poi.ss.usermodel.Font font = wb.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Calibri");
			style.setFont(font);
			style.setAlignment(CellStyle.ALIGN_CENTER);

			org.apache.poi.ss.usermodel.Cell cell;

			// Footer footer = sheet1.getFooter();
			sheet1.setFitToPage(true);
			sheet1.setMargin((short) 0, 0.20);
			sheet1.setMargin((short) 1, 0.20);
			sheet1.setMargin((short) 2, 0.20);
			sheet1.setMargin((short) 3, 0.20);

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

			XSSFColor color_blue = getXSSFColor("336699");

			Font font2 = wb.createFont();
			/*CellStyle style2 = wb.createCellStyle();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial Black");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font2).setColor(color_blue);
			font2.setUnderline(XSSFFont.U_SINGLE);
			style2.setFont(font2);
			style2.setAlignment(CellStyle.ALIGN_CENTER);*/
			
			CellStyle style2 = wb.createCellStyle();
			style2.setBorderBottom((short) 1);
			style2.setBorderTop((short) 1);
			style2.setBorderRight((short) 1);
			style2.setBorderLeft((short) 1);
		/*	 
			Row row = sheet1.createRow(0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("CURRENT RATE ON FILE");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 25));*/
			Heading(sheet1, wb);

			
			int rowIndx = 4;

			List<Map<String, Object>> rows = estimatesDao.getExcelSlotCost(estimatesObj);
			
			for (Map<String, Object> data : rows) {
				int count=0;
				Row row1 = sheet1.createRow(rowIndx++);
				 
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForNull(String.valueOf(data.get("quotation_no"))));

				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForNull(String.valueOf(data.get("pol"))));

				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForNull(String.valueOf(data.get("pod"))));

				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForNull(String.valueOf(data.get("mlo_short_name"))));
			 

				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForNull(String.valueOf(data.get("stack"))));

				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForNull(String.valueOf(data.get("slot"))));
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M20"))));
				
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M40"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M45"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D20"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D40"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D45"))));
			
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("R20"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("R40"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("OOG20"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("OOG40"))));
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("RI20"))));
				

				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("RI40"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("FLEXI 20"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("FLEXI 40"))));
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("IMCO5.1 20"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("IMCO5.1 40"))));
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("DI20"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("DI40"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("MI20"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("MI40"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("OOG_SLOT_LOSS"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M20_RATE"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M40_RATE"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M45_RATE"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D20_RATE"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D40_RATE"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D45_RATE"))));
			
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("R20_RATE"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("R40_RATE"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("OOG20_RATE"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("OOG40_RATE"))));
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("RI20_RATE"))));
				

				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("RI40_RATE"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("FLEXI20_RATE"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("FLEXI40_RATE"))));
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("IM20_RATE"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("IM40_RATE"))));
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("DI20_RATE"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("DI40_RATE"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("MI20_RATE"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("MI40_RATE"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("oog_loss_rate"))));
				
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M20_REV"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M40_REV"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("M45_REV"))));	
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D20_REV"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D40_REV"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("D45_REV"))));
			
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("R20_REV"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("R40_REV"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("OOG20_REV"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("OOG40_REV"))));
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("RI20_REV"))));
				

				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("RI40_REV"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("FLEXI20_REV"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("FLEXI4_REV0"))));
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("IM20_REV"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("IM40_REV"))));
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("DI20_REV"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("DI40_REV"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("MI20_REV"))));
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("MI40_REV"))));
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("oog_loss_rev"))));
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("rev"))));
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("noofteus"))));
				

				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("rebate"))));
				
				cell = row1.createCell((short) count++);
				cell.setCellStyle(style2);
				cell.setCellValue(returnEmptyForDouble(String.valueOf(data.get("total"))));
			}
			
			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(ConfigurationProps.exportFilesPath + "/" + estimatesObj.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();
		bean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return bean;
	}
	private void setHeading(Workbook wb, CellStyle cellStyle) {

		org.apache.poi.ss.usermodel.Font font = wb.createFont();
		// font.setColor(HSSFColor.BLACK.index);
		font.setFontName("Arial");
		font.setBoldweight(org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(CellStyle.ALIGN_LEFT);
		// cellStyle.setFillBackgroundColor(HSSFColor.YELLOW.index);
		// cellStyle.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		cellStyle.setBorderBottom((short) 1);
		cellStyle.setBorderTop((short) 1);
		cellStyle.setBorderRight((short) 1);
		cellStyle.setBorderLeft((short) 1);
		cellStyle.setFont(font);
		cellStyle.setFont(font);

		cellStyle.setFont(font);

		cellStyle.setFont(font);
		cellStyle.setWrapText(false);

	}

	private void Heading(Sheet sheet1, Workbook wb) {

		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);
		style5.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style5.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style5.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style5.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style5.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		
		
		XSSFCellStyle style2 = (XSSFCellStyle) wb.createCellStyle();
		 
		headerFont.setBold(true);
		style2.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
		style2.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style2.setFont(headerFont);
		style2.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style2.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style2.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style2.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style2.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		
		
		XSSFCellStyle style1 = (XSSFCellStyle) wb.createCellStyle();
		 
		headerFont.setBold(true);
		style1.setFillForegroundColor(IndexedColors.BLUE_GREY.getIndex());
		style1.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style1.setFont(headerFont);
		style1.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		
		XSSFCellStyle style3 = (XSSFCellStyle) wb.createCellStyle();
		 
		headerFont.setBold(true);
		style3.setFillForegroundColor(IndexedColors.CORAL.getIndex());
		style3.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style3.setFont(headerFont);
		style3.setAlignment(HSSFCellStyle.ALIGN_CENTER);
		style3.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style3.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style3.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style3.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		// styles.put("header", style5);
		
		CellStyle cellStyle1 = wb.createCellStyle();
		cellStyle1.setBorderBottom((short) 1);
		cellStyle1.setBorderTop((short) 1);
		cellStyle1.setBorderRight((short) 1);
		cellStyle1.setBorderLeft((short) 1);

		int count = 0;
		Row row1 = sheet1.createRow(2);

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOTATION");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CUSTOMER");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("STACK");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("SLOT");

		cell = row1.createCell((short) 6);
		cell.setCellStyle(style1);
		cell.setCellValue("LOADINGS");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 6, (short) 26));
		 
		cell = row1.createCell((short) 27);
		cell.setCellStyle(style2);
		cell.setCellValue("RATE");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 27, (short) 47));
		
		cell = row1.createCell((short) 48);
		cell.setCellStyle(style3);
		cell.setCellValue("SLOT FREGIHT");
		sheet1.addMergedRegion(new CellRangeAddress(2, (short) 2, 48, (short) 68));
		
		cell = row1.createCell((short) 69);
		cell.setCellStyle(style5);
		cell.setCellValue("TOTAL FRT");
		
		cell = row1.createCell((short) 70);
		cell.setCellStyle(style5);
		cell.setCellValue("TOTAL TEU");
		

		cell = row1.createCell((short) 71);
		cell.setCellStyle(style5);
		cell.setCellValue("TOTAL REBATE");
		
		cell = row1.createCell((short) 72);
		cell.setCellStyle(style5);
		cell.setCellValue("NET SLOT COST ");
		 

		
		row1 = sheet1.createRow(3);
 
		count=0;
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("M20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("M40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("M45");	
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("D20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("D40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("D45");
	
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("R20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("R40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("OOG20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("OOG40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("RI20");
		

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("RI40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("FLEXI 20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("FLEXI 40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("IMCO 5.1/5.2 20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("IMCO 5.1/5.2 40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("DI20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("DI40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("MI20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("MI40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style1);
		cell.setCellValue("OOG SLOT LOSS");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("M20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("M40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("M45");	
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("D20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("D40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("D45");
	
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("R20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("R40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("OOG20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("OOG40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("RI20");
		

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("RI40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("FLEXI 20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("FLEXI 40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue(" IMCO 5.1 / 5.2 20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue(" IMCO 5.1 / 5.2 40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("DI20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("DI40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("MI20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("MI40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style2);
		cell.setCellValue("OOG SLOT LOSS");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("M20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("M40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("M45");	
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("D20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("D40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("D45");
	
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("R20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("R40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("OOG20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("OOG40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("RI20");
		

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("RI40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("FLEXI 20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("FLEXI 40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue(" IMCO 5.1 / 5.2 20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue(" IMCO 5.1 / 5.2 40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("DI20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("DI40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("MI20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("MI40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style3);
		cell.setCellValue("OOG SLOT LOSS");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("");
 
	}
	@Override
	public String getVesselDetails(String voyageid) {
		// TODO Auto-generated method stub
		return estimatesDao.getVesselDetails(voyageid);
	}

	@Override
	public Estimates getVoyageCode(String estimateCode) {
		// TODO Auto-generated method stub
		return estimatesDao.getVoyageCode(estimateCode); 
	}

	@Override
	public EstimatesResultBean saveThirdPartyEstimatesAuto(Estimates estimatesObj) throws CustomException {
		// TODO Auto-generated method stub
		return estimatesDao.saveThirdPartyEstimatesAuto(estimatesObj);
	}

	@Override
	public EstimatesResultBean updateThirdPartyEstimatesAuto(Estimates estimatesObj) {
		// TODO Auto-generated method stub
		return estimatesDao.updateThirdPartyEstimatesAuto(estimatesObj);
	}

	@Override
	public EstimatesResultBean approveThirdPartyEstimatesAuto(Estimates estimatesObj, String approveFrom) throws CustomException {
		// TODO Auto-generated method stub
		return estimatesDao.approveThirdPartyEstimatesAuto(estimatesObj,approveFrom);
	}

	@Override
	public List<Estimates> getestimateapproveVoyage() throws Exception {
		// TODO Auto-generated method stub
		return estimatesDao.getestimateapproveVoyage();
	}
	
	@Override
	public List<Estimates> getlogindetails() throws Exception {
		// TODO Auto-generated method stub
		return estimatesDao.getlogindetails();
	}
	
	

	@Override
	public List<Estimates> getestimatependingVoyage() {
		// TODO Auto-generated method stub
		return estimatesDao.getestimatependingVoyage();
	}
	
	
	@Override
	public EstimatesResultBean checkShiftBooking(Estimates estimatesObj,String approveFrom) throws CustomException {
		
		return estimatesDao.checkShiftBooking(estimatesObj,approveFrom);
	}
	
	
	
	@Override
	public Estimates getCompanyCode(String voyageId) {
		
		return estimatesDao.getCompanyCode(voyageId);
	}
	
	@Override
	public Estimates viewEstimatesOptimized(String userId, String estimateCode) {
		return estimatesDao.viewEstimatesOptimized(userId, estimateCode);
	}


	@Override
	public List<Estimates> listOtherCost(int limit, int offset) {
		
			return estimatesDao.listOtherCost(limit, offset);
		
	}


	@Override
	public Estimates getEditList(String estidcode) {
		return estimatesDao.getEditList(estidcode);
	}


	@Override
	public EstimatesResultBean saveothercostestimate(Estimates estimatesObj) {
		return estimatesDao.saveothercostestimate(estimatesObj);
	}


	@Override
	public EstimatesResultBean saveAsDraftOtherCostEstimates(Estimates estimatesObj) {
		return estimatesDao.saveAsDraftOtherCostEstimates(estimatesObj);
	}


	@Override
	public EstimatesResultBean updateothercostestimate(Estimates estimatesObj) {
		return estimatesDao.updateothercostestimate(estimatesObj);
	}


	@Override
	public EstimatesResultBean approveothercostEstimates(Estimates estimatesObj) {
		return estimatesDao.approveothercostEstimates(estimatesObj);
	}


	@Override
	public EstimatesResultBean voyagedetailsNew1(String voyageId, boolean isEdit, String estimateCode) {
		return estimatesDao.voyagedetailsNew1(voyageId,isEdit,estimateCode);
	}

	@Override
	public void saveUploadFiles(List<String> fileNames, String folderPath, String estimateCode,
			Integer otherCostId) {
		estimatesDao.saveUploadFiles(fileNames, folderPath, estimateCode, otherCostId);
	}
	
	@Override
	public String checkAlreadyApproved(Estimates estimateObj) {
		return estimatesDao.checkAlreadyApproved(estimateObj);
	}
	
}