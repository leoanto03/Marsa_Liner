package com.feedertech.salesmktg.porttariffDetails;

import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import javax.sql.DataSource;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFCreationHelper;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.usermodel.HSSFFormulaEvaluator;
import org.apache.poi.hssf.usermodel.HSSFRichTextString;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.ClientAnchor;
import org.apache.poi.ss.usermodel.Comment;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceBean;
import com.feedertech.finance.controlscreen.disbursementInvoice.DisbursementInvoiceDao;
import com.feedertech.finance.controlscreen.estimates.EstimatesQueryUtil;
import com.feedertech.salesmktg.porttariff.PortTariffBean;

@Transactional
@Service
public class PortTariffDetailExcelServiceImpl implements PortTariffDetailExcelService {

	@Autowired
	@Qualifier("dataSource")
	DataSource dataSource;
	@Autowired
	PortTariffDetailExcelDAO objPortTariffDetailExcelDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	DisbursementInvoiceDao objDisbursementInvoiceDao;

	public static boolean isNumeric(String str) {
		try {
			double d = Double.parseDouble(str);
		} catch (NumberFormatException nfe) {
			return false;
		}
		return true;
	}

	private String convertNullString(String value) {
		if (!value.equals("null") && value != null && !value.isEmpty() && value != "") {
			value = value.replace("null", "");
		} else {
			value = "";
		}
		return value;
	}

	@Override
	public synchronized String  portTariffExcelExport(String path, String voyage, String vessel, String manaulCalcParam ,List<PortTariffDetailsBean> objlist) throws CustomException 
	{
		String fileName = "";
		try {
		
		
	    JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);	
		String Formcode = "F0150";
		String Exporttype=".xls";
		String ExportName="PortTariffDetails";
		
		String timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());

		   System.out.println("port cost started"+timeStamp);  

		

		// Blank workbook
		HSSFWorkbook workbook = new HSSFWorkbook();
		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.MAROON.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.YELLOW.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		HSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_CENTER);
		my_style1.setFillForegroundColor(HSSFColor.AQUA.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style1.setWrapText(true);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		HSSFCellStyle my_stylehead = workbook.createCellStyle();
		my_stylehead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_stylehead.setAlignment(my_style.ALIGN_CENTER);
		my_stylehead.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_stylehead.setFillPattern(my_style.SOLID_FOREGROUND);
		my_stylehead.setWrapText(true);
		Font fonthea = workbook.createFont();
		fonthea.setFontHeight((short) 200);
		fonthea.setFontName("Arial");
		fonthea.setColor(HSSFColor.BLACK.index);
		fonthea.setBoldweight(Font.BOLDWEIGHT_BOLD);
		fonthea.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		HSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style2.setWrapText(true);

		HSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style3.setWrapText(true);

		HSSFCellStyle my_style4 = workbook.createCellStyle();
		my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style4.setAlignment(my_style.ALIGN_CENTER);
		my_style4.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style4.setWrapText(true);

		HSSFCellStyle my_style5 = workbook.createCellStyle();
		my_style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style5.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style5.setAlignment(my_style.ALIGN_CENTER);
		my_style5.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style5.setWrapText(true);
		
		// ADDED BY SUNDAR FOR EGYPT PORTS (PORT TARIFF UPDATE AT EGALI AND EGEDK) -- (PORT TARIFF NEW Request - UQR - TT2500024)
		
			int countAudit = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EGYPT_PORT_COUNT, Integer.class,
					voyage.trim());

			if (countAudit > 0) {
				refreshPortTariff(ConfigurationProps.exportFilesPath, voyage, vessel, objlist, true);
				String userId = "M001";
				jdbcTemplate.update(PortTariffDetailsQueryUtil.DELETE_TARIFF_VESSEL, new Object[] { vessel, voyage });
				int i = 0;
				for (PortTariffDetailsBean bean : objlist) {
					String tariffcode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.TARIFF_CODE,
							String.class);
					tariffcode = tariffcode + i;
					if ("RITA-0003".equalsIgnoreCase(voyage) && "AEJE1".equalsIgnoreCase(bean.getPortCode())
							&& "1".equalsIgnoreCase(bean.getPortseq().trim())) {
						bean.setTotalUsd(7176);
					}
					if ("CHAR-0003".equalsIgnoreCase(voyage) && "INCOK".equalsIgnoreCase(bean.getPortCode())
							&& "8".equalsIgnoreCase(bean.getPortseq().trim())) {
					} else if ("NVER-0002".equalsIgnoreCase(voyage) && "INCOK".equalsIgnoreCase(bean.getPortCode())
							&& "5".equalsIgnoreCase(bean.getPortseq().trim())) {
					} else {
						jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_TARIFF_HDR,
								new Object[] { tariffcode, bean.getPortCode(), bean.getVesselCode(),
										bean.getVoyageCode(), Integer.parseInt(bean.getPortseq().trim()),
										bean.getExchangeRate(), bean.getTotal(), bean.getTotalUsd(),
										bean.getArrivalDate(), bean.getDepartureDate(), bean.getBerthedDate(),
										bean.getGRT(), bean.getNRT(), bean.getLOA(), bean.getNOMOVES(),
										bean.getHATCHCOVER(), bean.getTugBerthNo(), bean.getTugUnberthNo(),
										bean.getTugHrsBerth(), bean.getTugHrsUnberth(), bean.getLOADTONS(),
										bean.getDISTONS(), bean.getGEARBOX(), bean.getNOHRS(), userId });
						i++;
					}
				}
				objlist = new ArrayList<>();
			}
		
		// END
		
		List<PortTariffDetailsBean> list = objPortTariffDetailExcelDAO.getPortDetails(vessel, voyage, manaulCalcParam);
		for (PortTariffDetailsBean bean : list) {
			int record = 3, sno = 1;
			HSSFSheet excelSheet = workbook.createSheet(bean.getPortseq() + "-" + bean.getPortCode());
			FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
			excelSheet.setColumnWidth(0, 1000);
			excelSheet.setColumnWidth(1, 7500);
			excelSheet.setColumnWidth(2, 7500);
			excelSheet.setColumnWidth(3, 5500);
			excelSheet.setColumnWidth(4, 5500);
			excelSheet.setColumnWidth(5, 5500);
			excelSheet.setColumnWidth(6, 5500);
			Row row = excelSheet.createRow((short) 0);

			excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
																// (0-based)
					1, 0, 9));
			Cell cell = row.createCell((short) 0);
			cell.setCellValue(bean.getPortCode());
			cell.setCellStyle(my_style);

			// main excel export
			
			String slabdda = objPortTariffDetailExcelDAO.getExcelHeading(bean),
			slabdda1 = "TUGINHRS,TUGOUTHRS,PILOTAGEHRS,", slabda ="",slabdda_DJJIB="NODAY,PILOTAGEHRS,TUGHRS,",JED="GEARBOX40,";
			
			if("PSA".equalsIgnoreCase(bean.getPortCode())){
				slabda = slabdda1.concat(slabdda);
			}
			else if("DJJIB".equalsIgnoreCase(bean.getPortCode())){
				slabda = slabdda_DJJIB.concat(slabdda);
			}
			else if("SARGT".equalsIgnoreCase(bean.getPortCode())||"SASCT".equalsIgnoreCase(bean.getPortCode())||"SAJED".equalsIgnoreCase(bean.getPortCode())
		    ||"NCT".equalsIgnoreCase(bean.getPortCode())){
				slabda = JED.concat(slabdda);
			}
			else
				slabda = "".concat(slabdda);
			
			String slab[] = slabda.split(",");
			
			HashSet lhm = new HashSet();
			for (int i = 0; i < slab.length; i++) {
				if (slab[i] != null && !slab[i].isEmpty()) {
					lhm.add(slab[i]);
				}

			}
			
			// NEWLY ADDED BY SUNDAR FOR TRKMX & TRDIL PORT -- [Port & Agency Tariff - TRIZM - Turkey] -- [Port Tariff update - TRMPT]
			
			if("TRKMX".equalsIgnoreCase(bean.getPortCode()) || 
					"TRDIL".equalsIgnoreCase(bean.getPortCode()) 
					|| "TRALI".equalsIgnoreCase(bean.getPortCode()) 
					|| "TRMPT".equalsIgnoreCase(bean.getPortCode())
					|| "TRSOC".equalsIgnoreCase(bean.getPortCode())
					|| "TRGEM".equalsIgnoreCase(bean.getPortCode())
					|| "TRIZT".equalsIgnoreCase(bean.getPortCode())
					|| "TRYAR".equalsIgnoreCase(bean.getPortCode())
					|| "TRIST".equalsIgnoreCase(bean.getPortCode())
					|| "TRMER".equalsIgnoreCase(bean.getPortCode())) { // TRIZM to TRALI
				lhm.add("NODAY");
				lhm.add("GRT");
				lhm.add("NRT");
				lhm.add("TUGHRS");
				lhm.add("TUGINHRS");
				lhm.add("TUGOUTHRS");
			}
			
			if("YEMKX".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("TOTAL CARGO WEIGHT");
			}
			
			// END
			
			// ADDED BY SUNDAR FOR THLCH PORT (THLCH Port tariff)

			if ("THLCH".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("DIESEL PRICE (ARRIVAL)");
				lhm.add("DIESEL PRICE (DEPARTURE)");
			}

			// END
			
			// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT (Spain - Port Tariff (ESCSP & ESBCN)) && (Port Tariff update - ESTPN) && (Port tariff - ESBST)

			if ("ESCSP".equalsIgnoreCase(bean.getPortCode()) || "ESBCN".equalsIgnoreCase(bean.getPortCode()) || "ESTPN".equalsIgnoreCase(bean.getPortCode()) || "ESBST".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("NOHRS");
				lhm.add("TUGHRS");
			}

			// END
			
			// ADDED BY SUNDAR FOR PORT ESALG (Port Tariff - ALGECIRAS)

			if ("ESALG".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("TUGINHRS");
				lhm.add("TUGOUTHRS");
				lhm.add("NOHRS");
			}

			// END
			
			// ADDED BY SUNDAR FOR PORTS PTLIS,PTLEI (Port Tariff - PTLEI & PTLIS)

			if ("PTLEI".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("NODAY");
				lhm.add("NOHRS");
			}
			
			if ("PTLIS".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("TUGINHRS");
				lhm.add("TUGOUTHRS");
				lhm.add("NODAY");
				lhm.add("NOOFTUG-IN");
				lhm.add("NOOFTUG-OUT");
				lhm.add("NOHRS");
				lhm.add("GRT");
			}

			// END
			
			// ADDED BY SUNDAR FOR PORT MAPTM (Port tariff - MAPTM) -- (MAPTM TERMINAL TARIFF UPDATE) -- (Port Mapping - Morocco)

			if ("MAPTM".equalsIgnoreCase(bean.getPortCode()) || "MAAPM".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("NOHRS");
				lhm.add("BEAM");
				lhm.add("SUMMERDRAFT");
				lhm.add("CBM");
				lhm.add("LOA");
			}

			// END
			
			// ADDED BY SUNDAR FOR PORT ESVGO (Harbour dues calculation in ESVGO) // (Port tariff - ESAPM)

			if ("ESVGO".equalsIgnoreCase(bean.getPortCode()) || "ESAPM".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("NOHRS");
			}

			// END
			
			// ADDED BY SUNDAR FOR MAROC & MASOM PORTS (Port tariff - Casablanca)

			if ("MAROC".equalsIgnoreCase(bean.getPortCode()) || "MASOM".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("GRT");
				lhm.add("NODAY");
				lhm.add("NOHRS");
			}

			// END
			
			// ADDED BY SUNDAR FOR ITVDL PORT (Port Tariff update - ITVDL)
			
			if ("ITVDL".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("GRT");
			}
			
			// END
			
			// ADDED BY SUNDAR FOR CNDCB & CNSHK PORT - (HKD 2nd PILOTAGE PACKAGE TARIFF UPDATION) - (Port Tariff update - CNSHK & CNDCB)
			
			if ("CNDCB".equalsIgnoreCase(bean.getPortCode()) || "CNSHK".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("GRT");
				lhm.add("HKGTUGINTIME");
				lhm.add("HKGTUGOUTTIME");
			}
			
			// END
			
			// ADDED BY SUNDAR FOR PICT & SAPT PORT (Attendance Fee - PICT & SAPT) && (PORT TARIFF UPDATION _YEHOD) -- (ANCHORAGE CHARGES AT JEBEL ALI PORT) -- (PORT TARIFF UPDATE AT YEADEN)
			
			if ("PICT".equalsIgnoreCase(bean.getPortCode()) || "SAPT".equalsIgnoreCase(bean.getPortCode()) || "YEHOD".equalsIgnoreCase(bean.getPortCode())
					 || "AEJE1".equalsIgnoreCase(bean.getPortCode()) || "AEJE2".equalsIgnoreCase(bean.getPortCode()) || "AEJE3".equalsIgnoreCase(bean.getPortCode())
					 || "AEJE4".equalsIgnoreCase(bean.getPortCode()) || "YEADE".equalsIgnoreCase(bean.getPortCode()) || "KGTL".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("LOA");
			}
						
			// END
			
			// ADDED BY SUNDAR FOR TRIZT PORT (NEW PORT TARIFF UPDATION _ TRIZT (YILPORT ))
			
			if ("TRIZT".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("GRT");
				lhm.add("NRT");
			}
						
			// END
			
			// ADDED BY SUNDAR FOR PORT INCCU (Port tariff - INCCU)
			
			if ("INCCU".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("NOHRS");
				lhm.add("MOORINGBOATHRS");
			}
						
			// END
			
			// ADDED BY SUNDAR FOR GRPIR PORT (PORT TARIFF NEW Request - GRPIR - TT2500025)
			
			if ("GRPIR".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("NODAY");
				lhm.add("LOA");
				lhm.add("NOHRS");
			}
			
			// END
			
			// ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023)
			
			if ("ESTTI".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("NOOFROPESUSEDIN");
				lhm.add("NOOFROPESUSEDOUT");
			}
			
			// ADDED BY JAWAHIR FOR IDSUB PORT (TT2500047)
			
			if ("IDSUB".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("GEARBOX");
				lhm.add("HATCHCOVER");
				lhm.add("TOTAL OIL CONSUMPTION");
			}
			
			// ADDED BY JAWAHIR FOR QAHMD PORT (TT2500052)
			
			if ("QAHMD".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("ANCHORAGE DAYS");
			}
			
			// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)
			
			if("EGSUZ".equalsIgnoreCase(bean.getPortCode())) {
				lhm.add("SCNT");
				lhm.add("SDR RATE");
				lhm.add("TIRES ON DECK");
			}
						
			// END

			Row rowv = excelSheet.createRow((short) record++);
			Cell cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("VESSEL");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(vessel);

			cellv = rowv.createCell((short) 3);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("VOYAGE");

			cellv = rowv.createCell((short) 4);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(voyage);

			rowv = excelSheet.createRow((short) record++);
			cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("ARRIVAL");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getArrivalDate());

			cellv = rowv.createCell((short) 3);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("BERTHED ON");

			cellv = rowv.createCell((short) 4);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getBerthedDate());

			rowv = excelSheet.createRow((short) record++);
			cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("SAILED ON");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getDepartureDate());

			if (bean.getPortCode().equalsIgnoreCase("OMSLL")) {

				cellv = rowv.createCell((short) 3);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF HRS");

				cellv = rowv.createCell((short) 4);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNOHRS());
			}
			
			
			
			Row row1 = excelSheet.createRow((short) record++);
			HashMap map = new HashMap();
			for (Object temp : lhm) {
				if (!isNumeric(String.valueOf(temp))) {

					String data = "";
					if (sno > 4) {

						sno = 1;
						row1 = excelSheet.createRow((short) record++);
					}

					if (sno == 1) {
						data = "C";
					}
					if (sno == 3) {
						data = "E";
					}

					Cell cell1 = row1.createCell((short) sno++);

					cell1.setCellStyle(my_stylehead);
					cell1.setCellValue(String.valueOf(temp));

					Cell cell2 = row1.createCell((short) sno++);

					cell2.setCellStyle(my_style2);
					cell2.setCellValue(getSlabonvalues(bean, convertNullString(String.valueOf(temp)), bean.getPortCode()));

					map.put(convertNullString(String.valueOf(temp)), data + record);

				}

			}
			
			if (bean.getPortCode().equalsIgnoreCase("CNXMN") || bean.getPortCode().equalsIgnoreCase("CNSHA") || bean.getPortCode().equalsIgnoreCase("CNNGB")) {

				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT ON BOARD");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotOnBoard());
				
				Row row111 = excelSheet.getRow((short) 5);
				cellv = row111.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("POB SAILING");

				cellv = row111.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotSailing());
				
				// ADDED BY SUNDAR FOR CHINA PORTS (Pilotage -China) -- (CNSHA _ SHORE POWER CHARGES)
				
				if(bean.getPortCode().equalsIgnoreCase("CNSHA")) {
					
					Row row112 = excelSheet.getRow((short) 6);
					cellv = row112.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NM OVER 10 MILES");

					cellv = row112.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getNmOverTenMiles());
					
					Row row113 = excelSheet.getRow((short) 7);
					cellv = row113.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("SHORE POWER USAGE");

					cellv = row113.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getShorePowerUsage());
					
				}
				
				// END
				
			}
			
			if (bean.getPortCode().equalsIgnoreCase("CNDCB")) {

				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT ON BOARD");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotOnBoard());
				
				Row row111 = excelSheet.getRow((short) 5);
				cellv = row111.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("POB SAILING");

				cellv = row111.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotSailing());
				
				Row row1111 = excelSheet.getRow((short) 6);
				cellv = row1111.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("COMPLETED LOADING");

				cellv = row1111.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getCompletedLoading());
				
				// ADDED BY SUNDAR
				
				Row row11111 = excelSheet.getRow((short) 7);
				cellv = row11111.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("No Of HKG Pilot");

				cellv = row11111.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNoOfPilotage());
				
			}
			
			// ADDED BY SUNDAR FOR HKG PILOT
			
			if (bean.getPortCode().equalsIgnoreCase("CNSHK")) {
				
				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("No Of HKG Pilot");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNoOfPilotage());
				
			}
			
			// END
			
				// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT && (Port Tariff update - ESTPN) && (Port tariff - ESBST)

//				if (bean.getPortCode().equalsIgnoreCase("ESCSP") || bean.getPortCode().equalsIgnoreCase("ESBCN") || bean.getPortCode().equalsIgnoreCase("ESTPN") || bean.getPortCode().equalsIgnoreCase("ESBST")) {
//
//					Row row11 = excelSheet.getRow((short) 4);
//					cellv = row11.createCell((short) 5);
//
//					cellv.setCellStyle(my_stylehead);
//					cellv.setCellValue("SHIFTING");
//
//					cellv = row11.createCell((short) 6);
//
//					cellv.setCellStyle(my_style2);
//					if (!bean.getShifting().trim().equalsIgnoreCase("YES")) {
//						cellv.setCellValue("NO");
//					} else {
//						cellv.setCellValue(bean.getShifting().trim());
//					}
//					
//				}

				// END
			
			
			// ADDED BY SUGAND
			
//if (bean.getPortCode().equalsIgnoreCase("KEMBA")) {
//				
//	Row row13 = excelSheet.getRow((short) 7);
//	cellv = row13.createCell((short) 5);
//
//	cellv.setCellStyle(my_stylehead);
//	cellv.setCellValue("LASHING/UNLASHING EMPTY CONTAINER");
//
//	cellv = row13.createCell((short) 6);
//
//	cellv.setCellStyle(my_style2);
//	cellv.setCellValue(bean.getLashingUnlashingEmptyCont());
//
//	Row row14 = excelSheet.getRow((short) 8);
//	cellv = row14.createCell((short) 5);
//
//	cellv.setCellStyle(my_stylehead);
//	cellv.setCellValue("LASHING/UNLASHING FULL CONTAINER");
//
//	cellv = row14.createCell((short) 6);
//
//	cellv.setCellStyle(my_style2);
//	cellv.setCellValue(bean.getLashingUnlashingFullCont());
//				
//			}
			
			// END
			
			// ADDED BY SUNDAR FOR VESSEL AGE -- (Port tariff _ INIXY)
			
			if (bean.getPortCode().trim().equalsIgnoreCase("ADANI") || bean.getPortCode().trim().equalsIgnoreCase("INHZA") || bean.getPortCode().trim().equalsIgnoreCase("IMICT")
					|| bean.getPortCode().trim().equalsIgnoreCase("INKRI") || bean.getPortCode().trim().equalsIgnoreCase("INKAT") || bean.getPortCode().trim().equalsIgnoreCase("INPAV")
					|| bean.getPortCode().trim().equalsIgnoreCase("INIXY")) {

				

				int nullOrEmptyCheck = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_YEAR_PLACE_BUILD_FOR_ADANI_INHZA_MICT_INKRI_INKAT_COUNT_CHECK,
						new Object[] { bean.getVesselCode() }, Integer.class);

				Row row11 = excelSheet.getRow((short) 4);

				if (nullOrEmptyCheck > 0) {

					String query1 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_YEAR_PLACE_BUILD_FOR_ADANI_INHZA_MICT_INKRI_INKAT,
							new Object[] { bean.getVesselCode() }, String.class);

					String currentYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.CURRENT_YEAR, new Object[] {}, String.class);

					int i = Integer.parseInt(query1);
					int j = Integer.parseInt(currentYear);
					int k = j - i;
					String vesselAge = Integer.toString(k);

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("Vessel Age");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setYearPlace(vesselAge);
					cellv.setCellValue(k);

				} else {

					String nullVesselAge = "0";

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("Vessel Age");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setYearPlace(nullVesselAge);
					cellv.setCellValue(nullVesselAge);

				}

			}
			
			// END
			
				// ADDED BY SUNDAR FOR TRKMX & TRDIL PORT -- [Port & Agency Tariff - TRIZM - Turkey] -- [Port Tariff update - TRMPT] -- [Port tariff - TRGEM]

				if (bean.getPortCode().equalsIgnoreCase("TRKMX") || 
					bean.getPortCode().equalsIgnoreCase("TRDIL") || 
					bean.getPortCode().equalsIgnoreCase("TRALI") || 
					bean.getPortCode().equalsIgnoreCase("TRMPT") ||
					bean.getPortCode().equalsIgnoreCase("TRSOC") ||
					bean.getPortCode().equalsIgnoreCase("TRGEM") ||
					bean.getPortCode().equalsIgnoreCase("TZDAR") ||
					bean.getPortCode().equalsIgnoreCase("TRIZT") ||
					bean.getPortCode().equalsIgnoreCase("TRYAR") ||
					bean.getPortCode().equalsIgnoreCase("TRIST") ||
					bean.getPortCode().equalsIgnoreCase("TRMER")) { // TRIZM to TRALI // (New MSA - Sima Marine Tanzania)

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("TOTAL CONTAINER MOVEMENT");

					

					int totalContainerCount = 0;

//					if (bean.getVoyageCode().trim().equalsIgnoreCase("SAPH-0001")) {

					totalContainerCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_CONTAINER_COUNT_FOR_SAPH,
							new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim() }, Integer.class);

//					} else {
//
//						totalContainerCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_CONTAINER_COUNT,
//								new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim() }, Integer.class);
//
//					}

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					cellv.setCellValue(totalContainerCount);
					
					if(!bean.getPortCode().equalsIgnoreCase("TZDAR")) {
						
						Row row12 = excelSheet.getRow((short) 6);
						cellv = row12.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NO OF IMO CONTAINER");

						int imoContainerCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_IMO_CONTAINERS_COUNT,
								new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

						cellv = row12.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						cellv.setCellValue(imoContainerCount);

						Row row13 = excelSheet.getRow((short) 7);
						cellv = row13.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("CUSTOMS OVERTIME HRS (Loading)");

						cellv = row13.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getCustomsOvertimeHrsLoading());

						Row row14 = excelSheet.getRow((short) 8);
						cellv = row14.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("CUSTOMS OVERTIME HRS (Discharge)");

						cellv = row14.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getCustomsOvertimeHrsDischarge());
						
					}

				}

				// END
				
				// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT && (Port Tariff update - ESTPN) && (Port tariff - ESBST) -- (JEA _ Port Shifting charge)
				
				if (bean.getPortCode().equalsIgnoreCase("ESCSP") || bean.getPortCode().equalsIgnoreCase("ESBCN") || bean.getPortCode().equalsIgnoreCase("ESTPN") 
						|| bean.getPortCode().equalsIgnoreCase("ESBST") || bean.getPortCode().equalsIgnoreCase("AEJE1") || bean.getPortCode().equalsIgnoreCase("AEJE2")
						|| bean.getPortCode().equalsIgnoreCase("AEJE3") || bean.getPortCode().equalsIgnoreCase("AEJE4") || bean.getPortCode().equalsIgnoreCase("ESAPM")) {

						Row row11 = excelSheet.getRow((short) 4);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("SHIFTING");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						if (!bean.getShifting().trim().equalsIgnoreCase("YES")) {
							cellv.setCellValue("NO");
						} else {
							cellv.setCellValue(bean.getShifting().trim());
						}
						
					// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT (Port tariff - ESBCN / ESCSP)

					if (bean.getPortCode().equalsIgnoreCase("ESCSP") || bean.getPortCode().equalsIgnoreCase("ESBCN")) {

						Row row12 = excelSheet.getRow((short) 5);

						String queryForMonth = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_month, new Object[] { bean.getDepartureDate() }, String.class);

						String queryForYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_year, new Object[] { bean.getDepartureDate() }, String.class);

						String portCode = "%" + bean.getPortCode().trim() + "%";

						int daCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DA_COUNT,
								new Object[] { Integer.parseInt(queryForMonth), Integer.parseInt(queryForYear), portCode.trim() }, Integer.class);

						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("TOTAL DA COUNT");

						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(daCount);
						bean.setDaCount(String.valueOf(daCount));

					}

					// END
						
				}
				
				// END
				
				// ADDED BY SUGAND - Discount in CITPL port

				if (bean.getPortCode().equalsIgnoreCase("CITPL")) {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date dateCITPLsailed = null;
					dateCITPLsailed = sdf.parse(bean.getDepartureDate());
					Date dateCITPL = sdf.parse("01/01/2023");
					Date dateCITPLNew = sdf.parse("31/03/2023");

					if (dateCITPLsailed.after(dateCITPLNew)) {

						Row row11 = excelSheet.getRow((short) 4);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("TOTAL TEUS");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);

						Integer totalteus = 0;

						String compCode = jdbcTemplate.queryForObject("select company_wise from voyage where voyage_id=?", new Object[] { bean.getVoyageCode() }, String.class);

						if (("C0003".equals(compCode)) || ("C0028".equals(compCode))) {
							totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_SIN,
									new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
						} else {
							totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_DXB,
									new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
						}

						cellv.setCellValue(totalteus);

						Row row12 = excelSheet.getRow((short) 6);
						cellv = row12.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("DISCOUNT PERCENTAGE");
						String portduespercent = "";

						String grt = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_GRT, new Object[] { vessel }, String.class);

						double grtconv = Double.valueOf(grt);
						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);

						if (grtconv >= 0 && grtconv <= 30000) {

							if (totalteus >= 0 & totalteus <= 1000) {
								portduespercent = "30";
							} else if (totalteus >= 1001 & totalteus <= 2000) {
								portduespercent = "30";
							} else if (totalteus >= 2001 & totalteus <= 3000) {
								portduespercent = "30";
							}
						} else if (grtconv >= 30001 && grtconv <= 60000) {

							if (totalteus >= 0 & totalteus <= 1000) {
								portduespercent = "30";
							} else if (totalteus >= 1001 & totalteus <= 2000) {
								portduespercent = "30";
							} else if (totalteus >= 2001 & totalteus <= 3000) {
								portduespercent = "30";
							}
						}

						cellv.setCellValue(portduespercent);

					} else if (dateCITPLsailed.after(dateCITPL)) {

						Row row11 = excelSheet.getRow((short) 4);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("TOTAL TEUS");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);

						Integer totalteus = 0;

						String compCode = jdbcTemplate.queryForObject("select company_wise from voyage where voyage_id=?", new Object[] { bean.getVoyageCode() }, String.class);

						if (("C0003".equals(compCode)) || ("C0028".equals(compCode))) {
							totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_SIN,
									new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
						} else {
							totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_DXB,
									new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
						}

						cellv.setCellValue(totalteus);

						Row row12 = excelSheet.getRow((short) 6);
						cellv = row12.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("DISCOUNT PERCENTAGE");
						String portduespercent = "";

						String grt = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_GRT, new Object[] { vessel }, String.class);

						double grtconv = Double.valueOf(grt);
						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);

						if (grtconv >= 0 && grtconv <= 30000) {

							if (totalteus >= 0 & totalteus <= 1000) {
								portduespercent = "20";
							} else if (totalteus >= 1001 & totalteus <= 2000) {
								portduespercent = "20";
							} else if (totalteus >= 2001 & totalteus <= 3000) {
								portduespercent = "25";
							}
						} else if (grtconv >= 30001 && grtconv <= 60000) {

							if (totalteus >= 0 & totalteus <= 1000) {
								portduespercent = "20";
							} else if (totalteus >= 1001 & totalteus <= 2000) {
								portduespercent = "25";
							} else if (totalteus >= 2001 & totalteus <= 3000) {
								portduespercent = "25";
							}
						}

						cellv.setCellValue(portduespercent);

					}
					
					// ADDED BY SUNDAR (Lashing / Unlashing - CITPL)
					
					Row row11 = excelSheet.getRow((short) 8);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("LASHING/UNLASHING");

					cellv = row11.createCell((short) 6);
                    cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getLashingUnlashing());
					
					// END

				}
				
				// END
				
				// ADDED BY SUNDAR FOR YEADE PORT (Lashing and Unlashing charges at YEADE port)
				
				if (bean.getPortCode().equalsIgnoreCase("YEADE")) {

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("LASHING/UNLASHING");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getLashingUnlashing());
				}
				
				// END
				
				// ADDED BY SUNDAR FOR DJJIB PORT (Port tariff - DJIBOUTI) -- (ANCHORAGE DUES FOR 4 DAYS AND MORE _ DJJIB PORT) -- (ANCHORAGE DUES FOR 4 DAYS AND MORE _ DJJIB PORT)

				if (bean.getPortCode().equalsIgnoreCase("DJJIB")) {
					
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date dateDJJIBsailed = null;
					dateDJJIBsailed = sdf.parse(bean.getDepartureDate());
					Date dateDJJIB = sdf.parse("01/06/2023");

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("ANCHDAYS");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);

					double chargeonvalue = 0.0;

					chargeonvalue = findDay(bean.getArrivalDate(), bean.getArrivalDateAway());
					
					// ADDED BY SUNDAR FOR DJJIB PORT (Anchorage Charge - DJJIB)

//					if (dateDJJIBsailed.after(dateDJJIB) || dateDJJIBsailed.equals(dateDJJIB)) {
//
//						if (chargeonvalue <= 1) {
//
//							chargeonvalue = 2;
//
//						} else if (chargeonvalue > 1 && chargeonvalue <= 3) {
//
//							chargeonvalue = 4;
//
//						} else {
//
//							chargeonvalue = 2;
//
//						}
//
//						cellv.setCellValue(chargeonvalue);
//						bean.setANCHDAYS(chargeonvalue);
//
//					} else {

						cellv.setCellValue(chargeonvalue);
						bean.setANCHDAYS(chargeonvalue);

//					}
						
					Row row12 = excelSheet.getRow((short) 5);
					
					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("ARRIVED HARBOUR AWAY");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getArrivalDateAway());

				}

				// END
				
				// ADDED BY SUNDAR FOR PORT SASCT (Additional Shifting Charge - SASCT port) && (PORT TARIFF UPDATION_ SARGT & SCT_SHIFTING CHARGES)

				if (bean.getPortCode().equalsIgnoreCase("SASCT") || bean.getPortCode().equalsIgnoreCase("SARGT")) {

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("ADDITIONAL SHIFTING");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					if (!bean.getAdditionalShifting().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getAdditionalShifting().trim());
					}
				}

				// END
				
				// ADDED BY SUNDAR FOR PORT THLCH (Port tariff - THLCH _ PCC)

				if (bean.getPortCode().trim().equalsIgnoreCase("THLCH")) {

					int ftCountFor20 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_PCC_20_FT_COUNT,
							new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);

					int ftCountFor40 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_PCC_40_FT_COUNT,
							new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);

					Row row11 = excelSheet.getRow((short) 4);
					Row row12 = excelSheet.getRow((short) 5);
					Row row13 = excelSheet.getRow((short) 6);
					Row row14 = excelSheet.getRow((short) 7);

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NO OF CONTAINER PCC 20 FT");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setFtCountFor20(ftCountFor20);
					cellv.setCellValue(ftCountFor20);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NO OF CONTAINER PCC 40 FT");

					cellv = row12.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setFtCountFor40(ftCountFor40);
					cellv.setCellValue(ftCountFor40);
					
					cellv = row13.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("PILOT ON BOARD");

					cellv = row13.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getPilotOnBoard());
					
					cellv = row14.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("PILOT AWAY/FWE");

					cellv = row14.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getPilotAway());

				}

				// END
				
				// ADDED BY SUNDAR FOR PORT CICT (ITT charge - Lanka)

//				if (bean.getPortCode().trim().equalsIgnoreCase("CICT")) {
//
//					Row row11 = excelSheet.getRow((short) 4);
//					Row row12 = excelSheet.getRow((short) 5);
//					Row row13 = excelSheet.getRow((short) 6);
//
//					cellv = row11.createCell((short) 5);
//					cellv.setCellStyle(my_stylehead);
//					cellv.setCellValue("NO OF ITT CONTAINER 20 FT");
//
//					cellv = row11.createCell((short) 6);
//
//					cellv.setCellStyle(my_style2);
//					cellv.setCellValue(bean.getItt20Container());
//
//					cellv = row12.createCell((short) 5);
//					cellv.setCellStyle(my_stylehead);
//					cellv.setCellValue("NO OF ITT CONTAINER 40 FT");
//
//					cellv = row12.createCell((short) 6);
//
//					cellv.setCellStyle(my_style2);
//					cellv.setCellValue(bean.getItt40Container());
//
//					cellv = row13.createCell((short) 5);
//					cellv.setCellStyle(my_stylehead);
//					cellv.setCellValue("NO OF ITT CONTAINER 45 FT");
//
//					cellv = row13.createCell((short) 6);
//
//					cellv.setCellStyle(my_style2);
//					cellv.setCellValue(bean.getItt45Container());
//
//				}

				// END
				
				// ADDED BY SUNDAR FOR SAGT PORT (MARSALINER TBL ITT)

//				if (bean.getPortCode().trim().equalsIgnoreCase("SAGT")) {
//
//					Row row11 = excelSheet.getRow((short) 4);
//					Row row12 = excelSheet.getRow((short) 5);
//
//					cellv = row11.createCell((short) 5);
//					cellv.setCellStyle(my_stylehead);
//					cellv.setCellValue("NO OF ITT CONTAINER 20 FT");
//
//					cellv = row11.createCell((short) 6);
//
//					cellv.setCellStyle(my_style2);
//					cellv.setCellValue(bean.getItt20Container());
//
//					cellv = row12.createCell((short) 5);
//					cellv.setCellStyle(my_stylehead);
//					cellv.setCellValue("NO OF ITT CONTAINER 40 FT");
//
//					cellv = row12.createCell((short) 6);
//
//					cellv.setCellStyle(my_style2);
//					cellv.setCellValue(bean.getItt40Container());
//
//				}

				// END
				
				// ADDED BY SUNDAR FOR JOAQJ PORT (M.V.Safeen 21.05.2023)

				if (bean.getPortCode().trim().equalsIgnoreCase("JOAQJ")) {

					Row row11 = excelSheet.getRow((short) 4);
					Row row12 = excelSheet.getRow((short) 5);
					
					int dayCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DAY_COUNT,
							new Object[] { bean.getVoyageCode(), bean.getPortseq() }, Integer.class);

					int nightCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_NIGHT_COUNT,
							new Object[] { bean.getVoyageCode(), bean.getPortseq() }, Integer.class);

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NUMBER OF DAYS");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setDayCount(dayCount);
					cellv.setCellValue(dayCount);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NUMBER OF NIGHTS");

					cellv = row12.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setNightCount(nightCount);
					cellv.setCellValue(nightCount);

				}

				// END
				
				// ADDED BY SUNDAR FOR TURKEY PORTS (DARDANELLES passage Use - Option in Departure Report -Turkey) && (Port tariff - TRGEM)

//				if (bean.getPortCode().equalsIgnoreCase("TRKMX") || bean.getPortCode().equalsIgnoreCase("TRDIL") || bean.getPortCode().equalsIgnoreCase("TRALI")
//						|| bean.getPortCode().equalsIgnoreCase("TRAMB") || bean.getPortCode().equalsIgnoreCase("TRSOC") || bean.getPortCode().equalsIgnoreCase("TRGEM")
//						|| bean.getPortCode().equalsIgnoreCase("TRIZT")) {
//
//					Row row11 = excelSheet.getRow((short) 3);
//					cellv = row11.createCell((short) 5);
//
//					cellv.setCellStyle(my_stylehead);
//					cellv.setCellValue("DARDANELLES PASSAGE");
//
//					cellv = row11.createCell((short) 6);
//
//					cellv.setCellStyle(my_style2);
//					if (!bean.getDardanellesPassage().trim().equalsIgnoreCase("YES")) {
//						cellv.setCellValue("NO");
//					} else {
//						cellv.setCellValue(bean.getDardanellesPassage().trim());
//					}
//				}

				// END
				
				// ADDED BY SUNDAR FOR PSA PORT (PORT TARIFF AND DEPARTURE REPORT UPDATION_PSA_BMAR-REP1)
				
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				Date datePSAsailed = null;
				datePSAsailed = sdf.parse(bean.getDepartureDate());
				Date datePSA = sdf.parse("01/05/2024");

				if (bean.getPortCode().equalsIgnoreCase("PSA") && (datePSAsailed.before(datePSA))) {

					Row row11 = excelSheet.getRow((short) 3);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("BUNKER ADJ. HOURS");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getBunkerAdjHours().trim());
				}
				
				// END
				
				// ADDED BY SUNDAR FOR ITVDL PORT (Port Tariff update - ITVDL)

				if (bean.getPortCode().equalsIgnoreCase("ITVDL")) {

					Row row11 = excelSheet.getRow((short) 4);
					Row row12 = excelSheet.getRow((short) 5);

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("TUG SERVICE WITHOUT SHIP AID");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					if (!bean.getTugServiceWithoutShipAid().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getTugServiceWithoutShipAid().trim());
					}

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("TUG PUSHING/MANOEUVRING");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					if (!bean.getTugPushing().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getTugPushing().trim());
					}

				}

				// END
				
				// ADDED BY SUNDAR FOR MAROC & MASOM PORT START [Morocco PORT Tariff] && (PORT TARIFF _ MAAGA)

				if (bean.getPortCode().equalsIgnoreCase("MAROC") || bean.getPortCode().equalsIgnoreCase("MASOM") || bean.getPortCode().equalsIgnoreCase("MAAGA")) {

					Row row11 = excelSheet.getRow((short) 4);
					Row row12 = excelSheet.getRow((short) 5);

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NO OF WATCHMAN");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getNoOfWatchman().trim());

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NO OF SHIFT");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getNoOfShift().trim());
					
					// ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA)
					
					if(bean.getPortCode().equalsIgnoreCase("MAAGA")) {
						
						Row row13 = excelSheet.getRow((short) 6);
						Row row14 = excelSheet.getRow((short) 7);
						
						cellv = row13.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("Arrival Speedboat Hrs(Qty)");

						cellv = row13.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getArrivalSpeedBoatHrs().trim());

						cellv = row14.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("Departure Speedboat Hrs(Qty)");

						cellv = row14.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getDepartureSpeedBoatHrs().trim());
						
					}
					
					// END

				}
				
				// END
				
				// ADDED BY SUNDAR FOR ESVGO PORT (Port Tariff - ESVGO)

				if (bean.getPortCode().equalsIgnoreCase("ESVGO")) {

					Row row12 = excelSheet.getRow((short) 4);

					String queryForMonth = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_month, new Object[] { bean.getDepartureDate() }, String.class);

					String queryForYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_year, new Object[] { bean.getDepartureDate() }, String.class);

					String portCode = "%" + bean.getPortCode().trim() + "%";

					int daCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DA_COUNT,
							new Object[] { Integer.parseInt(queryForMonth), Integer.parseInt(queryForYear), portCode.trim() }, Integer.class);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("TOTAL DA COUNT");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(daCount);
					bean.setDaCount(String.valueOf(daCount));
					
					// ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port) -- (PORT TARIFF NEW Request - ESVGO - TT2500027)
					
					double noOfHours = 0.0;
					double birthHrsAdd = 0.0;
					double birthHrsStable = 0.0;
					
					Date date1 = sdf.parse(bean.getDepartureDate());
					Date date2 = sdf.parse("01/01/2025");

					String birthHrs = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_FOR_ESVGO,
							new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, String.class);
					String birthHrsActual = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_ACTUAL_FOR_ESVGO,
							new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, String.class);
					if (birthHrs != null && !birthHrs.equalsIgnoreCase("")) {
						String ESVGOCOUNT = birthHrs.substring(birthHrs.lastIndexOf(".") + 1);
						int FinalCountForESVGO = Integer.parseInt(ESVGOCOUNT);
						if (FinalCountForESVGO > 0) {
							if (FinalCountForESVGO < 5) {
								birthHrsAdd = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_ADD_FOR_ESVGO,
										new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, Double.class);
								noOfHours = birthHrsAdd;
							} else {
								birthHrsStable = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_STABLE_FOR_ESVGO,
										new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, Double.class);
								noOfHours = birthHrsStable;
							}
						} else {
							noOfHours = Math.round(Double.parseDouble(birthHrsActual));
						}
					} else {
						noOfHours = Math.round(Double.parseDouble(birthHrsActual));
					}
					
					if(date1.after(date2) || date1.equals(date2)) {
						if(noOfHours > 15 & noOfHours < 24) {
							noOfHours = 15;
						}
					}
					
					Row row13 = excelSheet.getRow((short) 5);
					Row row14 = excelSheet.getRow((short) 6);
					Row row15 = excelSheet.getRow((short) 7);
					
					cellv = row13.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("FIRST LINE ASHORE");
					
					cellv = row13.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getFirstLineAshore());
					
					cellv = row14.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("LAST LINE ASHORE");
					
					cellv = row14.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getLastLineAshore());
					
					cellv = row15.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NOHRS (HARBOUR DUES TAX)");
					
					cellv = row15.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(noOfHours);
					
					// END

				}

				// END
				
				// ADDED BY SUNDAR FOR INCCU PORT (INCCU port Report - Update) -- (PORT TARIFF NEW Request - INCCU - TT2500045)

				if (bean.getPortCode().equalsIgnoreCase("INCCU")) {

					Row row11 = excelSheet.getRow((short) 3);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("DOUBLE BANGING");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					if (!bean.getDoubleBanging().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getDoubleBanging().trim());
					}
					
					Row row111 = excelSheet.getRow((short) 4);
					cellv = row111.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NEAPING PRIORITY");

					cellv = row111.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					if (!bean.getNeapingPriority().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getNeapingPriority().trim());
					}
					
					cellv = row11.createCell((short) 7);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NSD IDLE BERTH DATE");

					cellv = row11.createCell((short) 8);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getNsdIdleBerthDate().trim());

					cellv = row111.createCell((short) 7);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NSD IDLE UNBERTH DATE");

					cellv = row111.createCell((short) 8);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getNsdIdleUnberthDate().trim());
					
					Row row12 = excelSheet.getRow((short) 5);
					
					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("VESSEL READY FOR SAILING DATE");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getContactedPilotForSailDate().trim());
					
				}

				// END
				
				// ADDED BY SUNDAR FOR SAPT & PICT PORT (WATCHMEN CHARGE _ PICT & SAPT (Port tariff))

				if (bean.getPortCode().equalsIgnoreCase("PICT") || bean.getPortCode().equalsIgnoreCase("SAPT") || bean.getPortCode().equalsIgnoreCase("KGTL")) {

					Row row12 = excelSheet.getRow((short) 4);
					Row row13 = excelSheet.getRow((short) 5);
					Row row11 = excelSheet.getRow((short) 6);
					
					int getNormalDaysShiftCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_SHIFT_WISE_COUNT_NORMAL_DAYS,
							new Object[] { bean.getVoyageCode().trim(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

					int getSundayShiftCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_SHIFT_WISE_COUNT_SUNDAY,
							new Object[] { bean.getVoyageCode().trim(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("SHIFT WISE COUNT (NORMAL DAYS)");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(getNormalDaysShiftCount);

					cellv = row13.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("SHIFT WISE COUNT (SUNDAY)");

					cellv = row13.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(getSundayShiftCount);
					
					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("BERTH 1 & 2");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					if (!bean.getBerthOneAndTwo().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getBerthOneAndTwo().trim());
					}

				}

				// END
				
				// ADDED BY SUNDAR FOR OMSOH PORT (Port Tariff - OMSOH)

				if (bean.getPortCode().equalsIgnoreCase("OMSOH")) {

					Row row11 = excelSheet.getRow((short) 3);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("CRANE OT HOURS");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
				    cellv.setCellValue(bean.getCraneOtHours().trim());
				    
				}

				// END
				
				// ADDED BY SUNDAR FOR MYPKG PORT START (PORT TARIFF UPDATION _ MYPKG PORT ( ADDITIONAL TUG USAGE ))

				if (bean.getPortCode().equalsIgnoreCase("MYPKG")) {

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("ADDITIONAL TUG USED");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					if (!bean.getAdditionalTugUsed().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getAdditionalTugUsed().trim());
					}
				}

				// END
				
				// ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034)

				if (bean.getPortCode().equalsIgnoreCase("MYPKG")) {

					Row row11 = excelSheet.getRow((short) 5);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("ADDITIONAL TUG USED - TUG IN");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					if (!bean.getAdditionalTugUsedIn().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getAdditionalTugUsedIn().trim());
					}
				}

				// END
				
				// ADDED BY MOHAMED FOR PORT BHBAH (PORT TARIFF UPDATE Request -BHBAH,EGSOK,OMSLL - TT2500110)

				if (bean.getPortCode().trim().equalsIgnoreCase("BHBAH")) {

					Row row11 = excelSheet.getRow((short) 4);
					
					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("PILOT ON BOARD");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getPilotOnBoard());
					
					Row row12 = excelSheet.getRow((short) 5);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("PILOT AWAY/FWE");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getPilotAway());

				}

				// END
				
				// ADDED BY SUNDAR FOR ESALG PORT (PORT TARIFF UPDATE_MINIMUM MOVES PER GANG_ ESALG)

				if (bean.getPortCode().trim().equalsIgnoreCase("ESALG")) {

					Row row11 = excelSheet.getRow((short) 4);
					
					int totalMovesCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_MOVES,
							new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("TOTAL MOVES");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setTotalMovesCount(totalMovesCount);
					cellv.setCellValue(totalMovesCount);

				}
				
				// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)

				if (bean.getPortCode().equalsIgnoreCase("EGSUZ")) {

					Row row11 = excelSheet.getRow((short) 4);
					Row row12 = excelSheet.getRow((short) 5);
					
					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("SOUTH BOUND VESSEL");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					if (!bean.getSouthBondVessel().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getSouthBondVessel().trim());
					}
					
					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NORTH BOUND VESSEL");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					if (!bean.getNorthBondVessel().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getNorthBondVessel().trim());
					}
					
				}
				
				// ADDED BY JAWAHIR FOR EGYPT PORTS (TT2500064)
				
				if (Arrays.asList("EGALI","EGALY","EGDAM","EGEDI","EGEDK","EGPSD","EGPSE").contains(bean.getPortCode())) {
					Row row11 = excelSheet.getRow((short) 6);
					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("BERTH TO BERTH SHIFTING");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					if (!bean.getBerthToBerthShifting().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getBerthToBerthShifting().trim());
					}
				}

				// END
				
				// ADDED BY SUNDAR FOR PORT CNTAO (Port tariff - CNTAO)

//				if (bean.getPortCode().equalsIgnoreCase("CNTAO")) {
//
//					Row row11 = excelSheet.getRow((short) 4);
//					cellv = row11.createCell((short) 5);
//
//					cellv.setCellStyle(my_stylehead);
//					cellv.setCellValue("NO OF CONTAINER");
//
//					cellv = row11.createCell((short) 6);
//
//					int cntaoContainerCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_CNTAO_CONTAINERS_COUNT,
//							new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);
//
//					cellv.setCellStyle(my_style2);
//					cellv.setCellValue(cntaoContainerCount);
//				}

				// END
			
			List listDetails = new ArrayList();
			if (bean.getPortCode().trim().equals("KWSAA") || bean.getPortCode().trim().equals("KWSWK") || bean.getPortCode().trim().equals("KWKWI")) {
				
				
				listDetails = objPortTariffDetailExcelDAO.getSHBSHKPorttariff(bean, map);
			} else if (bean.getPortCode().trim().equals("OMSOH")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getSOHARPorttariff(bean, map);
			} else if (bean.getPortCode().trim().equals("UQR") || bean.getPortCode().trim().equals("IQBGT") || bean.getPortCode().trim().equals("IQUQC") || bean.getPortCode().trim().equals("IQSS")
					|| bean.getPortCode().trim().equals("IQSK") || bean.getPortCode().trim().equals("IQSJ") || bean.getPortCode().trim().equals("IQSG")
					|| bean.getPortCode().trim().equals("IQKAZ") || bean.getPortCode().trim().equals("ICT") || bean.getPortCode().trim().equals("IQSP")  || bean.getPortCode().trim().equals("BMT")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getUQRIQSKPorttariff(bean, map, false);

			} else if (bean.getPortCode().trim().equals("SAGT") || bean.getPortCode().trim().equals("JCT") || bean.getPortCode().trim().equals("CICT")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getCMBPorttariff(bean, map);
			} else {
				listDetails = objPortTariffDetailExcelDAO.getNewPorttariff(bean, map, false);
			}

			String ServiceCalculation = "0";
			String TotalCalculation = "0";
			String rebatecost = "0";
			String ServiceCalculationUSD = "0";
			String TotalCalculationUSD = "0";
			String KHFTotalCalculation = "0";
			String KHFTotalCalculationUSD = "0";
			String Servicerebate = "0";
			String Servicerebatehatch = "0";
			String hatchgearcharges = "0";

			// record = record + 2;
			record++;
//			setExcelHeader(excelSheet, my_style1, record++, bean.getRebate());

			PortTariffDetailsBean r = new PortTariffDetailsBean();
			r.setPortCode(bean.getPortCode());
			
			// ADDED BY SUNDAR FOR PORT TARIFF SEGGRAGATION
			
			List listDetailsPortExpenses = new ArrayList();
			List listDetailsTerminalExpenses = new ArrayList();
			List listDetailsOtherExpenses = new ArrayList();
			int portExpenses = 0, terminalExpenses = 0, otherExpenses = 0;

			for (int i = 0; i < listDetails.size(); i++) {

				List details = (List) listDetails.get(i);

				int lastIndex = details.size() - 1;

				if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("PORT EXPENSES")) {

					listDetailsPortExpenses.add(details);

				} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("TERMINAL/CONTAINER")) {

					listDetailsTerminalExpenses.add(details);

				} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("OTHER EXPENSES")) {

					listDetailsOtherExpenses.add(details);

				}

			}

			for (int i = 0; i < listDetailsPortExpenses.size(); i++) {

				if (portExpenses == 0) {
					setExcelHeaderPortExpenses(excelSheet, my_style1, record++, bean.getRebate());
					portExpenses = 1;
				}

				List details = (List) listDetailsPortExpenses.get(i);
				for (int j = 1; j < details.size() - 5; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					/*
					 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase ("CONSOLIDATED MARINE CHARGE"))){
					 * if(bean.getNOHRS() > 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test");
					 * System.out.println(String.valueOf (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() +
					 * ",0)"); } } }
					 */
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-BERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						/*
						 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals ("-")) {
						 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record + ",0)");
						 * cell1.setCellFormula("round(G" + record + "/F" + record + ",0)"); }
						 * 
						 * } }
						 */
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							/*
							 * if (!bean.getPortCode().equals("INKAT")) { cell1.setCellFormula("IF(H" +
							 * record + "=\"\",0,ROUND(H" + record + "*1,2)) "); } else {
							 * cell1.setCellFormula("ROUND(0,0)"); }
							 */

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}
						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}
				}

			}

			for (int i = 0; i < listDetailsTerminalExpenses.size(); i++) {

				if (terminalExpenses == 0) {
					setExcelHeaderTerminalExpenses(excelSheet, my_style1, record++, bean.getRebate());
					terminalExpenses = 1;
				}

				List details = (List) listDetailsTerminalExpenses.get(i);
				for (int j = 1; j < details.size() - 5; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					/*
					 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase ("CONSOLIDATED MARINE CHARGE"))){
					 * if(bean.getNOHRS() > 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test");
					 * System.out.println(String.valueOf (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() +
					 * ",0)"); } } }
					 */
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-BERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						/*
						 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals ("-")) {
						 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record + ",0)");
						 * cell1.setCellFormula("round(G" + record + "/F" + record + ",0)"); }
						 * 
						 * } }
						 */
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							/*
							 * if (!bean.getPortCode().equals("INKAT")) { cell1.setCellFormula("IF(H" +
							 * record + "=\"\",0,ROUND(H" + record + "*1,2)) "); } else {
							 * cell1.setCellFormula("ROUND(0,0)"); }
							 */

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}
						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}
				}

			}

			for (int i = 0; i < listDetailsOtherExpenses.size(); i++) {

				if (otherExpenses == 0) {
					setExcelHeaderOtherExpenses(excelSheet, my_style1, record++, bean.getRebate());
					otherExpenses = 1;
				}

				List details = (List) listDetailsOtherExpenses.get(i);
				for (int j = 1; j < details.size() - 5; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					/*
					 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase ("CONSOLIDATED MARINE CHARGE"))){
					 * if(bean.getNOHRS() > 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test");
					 * System.out.println(String.valueOf (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() +
					 * ",0)"); } } }
					 */
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-BERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						/*
						 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals ("-")) {
						 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record + ",0)");
						 * cell1.setCellFormula("round(G" + record + "/F" + record + ",0)"); }
						 * 
						 * } }
						 */
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							/*
							 * if (!bean.getPortCode().equals("INKAT")) { cell1.setCellFormula("IF(H" +
							 * record + "=\"\",0,ROUND(H" + record + "*1,2)) "); } else {
							 * cell1.setCellFormula("ROUND(0,0)"); }
							 */

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}
						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}
				}
			}
			
			/*for (int i = 0; i < listDetails.size(); i++) {

				//USD, [HATCH COVER CHARGES, 45.05000, , 45.05000 * (E8), 810.9, Y, null], , 1.0, flat, ]
				
				List details = (List) listDetails.get(i);

				for (int j = 1; j < details.size() - 4; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 3)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					
					 * if(bean.getPortCode().equals("OMSLL") &&
					 * (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase
					 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() >
					 * 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else {
					 * System.out.println("test");
					 * System.out.println(String.valueOf
					 * (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" +
					 * String.valueOf(lsubdetails.get(3)).trim() + ",0)"); } } }
					 
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") )
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;
						
						
						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-BERTHING"))) {


							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode()+" :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round(" + convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
								
								
								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5); 
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);
						     
							}
							
							
						}
						
						

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {


							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode()+" :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round(" + convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
								
								
								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5); 
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);
						     
							}
							
							
						}
						

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode()+" :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round(" + convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") )
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						
						 * if(bean.getPortCode().equals("OMSLL") &&
						 * (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS()
						 * > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals
						 * ("-")) { cell1.setCellFormula("round(0,0)"); } else {
						 * System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record
						 * + ",0)"); cell1.setCellFormula("round(G" + record +
						 * "/F" + record + ",0)"); }
						 * 
						 * } }
						 
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")  || bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*" + (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*" + bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record +"=\"\",0,ROUND(H" + record +"*1,2)) ");

							if (!bean.getPortCode().equals("INKAT")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");
							} else {
								cell1.setCellFormula("ROUND(0,0)");
							}

							if(String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}
						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}

				}

			}*/

			Row row2 = excelSheet.createRow((short) record++);
			sno = 1;

			Cell cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue(String.valueOf("GST"));

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			String GSTlocal = "";
			String GST = "";
			HSSFFormulaEvaluator formulaEval = workbook.getCreationHelper().createFormulaEvaluator();

			if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",0)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else {
				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			}

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {
				String setdata = "G" + record + "/" + 3.67;
				cell1.setCellFormula("round(" + setdata + ",0)");
				GST = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				String setdata = "G" + record + "/" + 3.75;
				cell1.setCellFormula("round(" + setdata + ",2)");
				GST = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				GST = formulaEval.evaluate(cell1).formatAsString();
			} else {*/
				cell1.setCellFormula("round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				GST = formulaEval.evaluate(cell1).formatAsString();

			/*}*/
			System.out.println("GST" + GST);
			System.out.println("GSTlocal" + GSTlocal);
			bean.setGST(Double.valueOf(GST));
			bean.setGSTlocal(Double.valueOf(GSTlocal));
			if (bean.getRebate() != 0) {

				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula("IF(H" + record + "=\"\",0,round((" + Servicerebate + ")*" + bean.getServiceTax() + "/" + 100 + ",2)) ");

				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula("round((" + hatchgearcharges + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				Servicerebatehatch = Servicerebatehatch + "+J" + record;

				rebatecost = rebatecost + "+I" + record;

			}
			TotalCalculation = TotalCalculation + "+G" + record;
			TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

			Row row3 = excelSheet.createRow((short) record++);
			sno = 1;

			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue(String.valueOf("TOTAL"));

			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

				cell1.setCellFormula("round(" + TotalCalculation + ",0)");

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") ) {

				 Date arrival= convertStringToDate(bean.getArrivalDate());
				 Date conditionalDate = convertStringToDate("01/01/2019");
				 
				 if( arrival.after(conditionalDate) || arrival.equals(conditionalDate)){
					 cell1.setCellFormula("round(" + TotalCalculation + ",2)");
				 }else if (arrival.before(conditionalDate)){
					 cell1.setCellFormula("round(IF((" + TotalCalculation + ")<11100," + (TotalCalculation) + "," + (11100 + "+" + KHFTotalCalculation) + "),2)");
				 }
				
				
			} else {
				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			}

			// bean.setTotal(Double.parseDouble(evaluator.evaluateInCell(cell1).toString()));
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {
				String data = "G" + record + "/" + 3.67;
				cell1.setCellFormula("round(" + data + ",0)");

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				String data = "G" + record + "/" + 3.75;
				cell1.setCellFormula("round(" + data + ",2)");

			} else if (bean.getPortCode().equals("OMSOH")) {
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",0)");

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",2)");

			} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") ) {
				double val = 11100 / 3.67;
				cell1.setCellFormula("round(G" + record + "/" + 3.67 + ",2)");
			} else {*/
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",2)");

		/*	}*/

			if (bean.getRebate() != 0) {

				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style4);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula(rebatecost);

				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style4);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula(Servicerebatehatch);

			}

			// bean.setTotalUsd(Double.parseDouble(evaluator.evaluateInCell(cell1).toString()));

			objlist.add(bean);
		}
		
		fileName = writeExcel(workbook, path, voyage);
		
	/*	PortTariffDetailExcelDAOImpl.jeacall2=false;
		PortTariffDetailExcelDAOImpl.jeacall3=false;*/
		
		
		 timeStamp = new SimpleDateFormat("dd/MM/YYYY hh:mm:ss").format(Calendar.getInstance().getTime());

		   System.out.println("port cost ended"+timeStamp); 
		 
		    ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
			auditLogDao.auditLogForInsertList(new Object(), "F0150", "", "EXPORT");
	}
			catch(Exception e){
				e.printStackTrace();
				e.getMessage();
			}
			
		return fileName;	
	}
	
	private void setExcelHeaderOtherExpenses(HSSFSheet excelSheet, HSSFCellStyle my_style1, int record, int rebate) {
		// TODO Auto-generated method stub
		try {

			Row row1 = excelSheet.createRow((short) record);
			row1.setHeight((short) 350);
			Cell cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("OTHER EXPENSES");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Range");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Charge Unit");

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Currency");

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Ex Rate");

			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Local");

			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("USD");

			System.out.println("rebate" + rebate);
			if (rebate != 0) {

				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue((100 - rebate) + " % Discount");

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Actual after Discount");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelHeaderTerminalExpenses(HSSFSheet excelSheet, HSSFCellStyle my_style1, int record, int rebate) {
		// TODO Auto-generated method stub
		try {

			Row row1 = excelSheet.createRow((short) record);
			row1.setHeight((short) 350);
			Cell cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("CONTAINER/TERMINAL CHARGES");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Range");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Charge Unit");

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Currency");

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Ex Rate");

			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Local");

			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("USD");

			System.out.println("rebate" + rebate);
			if (rebate != 0) {

				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue((100 - rebate) + " % Discount");

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Actual after Discount");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelHeaderPortExpenses(HSSFSheet excelSheet, HSSFCellStyle my_style1, int record, int rebate) {
		// TODO Auto-generated method stub
		try {

			Row row1 = excelSheet.createRow((short) record);
			row1.setHeight((short) 350);
			Cell cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("MARINE CHARGES");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Range");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Charge Unit");

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Currency");

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Ex Rate");

			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Local");

			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("USD");

			System.out.println("rebate" + rebate);
			if (rebate != 0) {

				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue((100 - rebate) + " % Discount");

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Actual after Discount");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	public boolean portTariffExcelExportapprove(String path, String voyage, String vessel, List<PortTariffDetailsBean> objlist,Integer portSeq,double amount) throws CustomException {
		  boolean check =false;
		// Blank workbook
		try{
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		List<PortTariffBean> approvelist = new ArrayList<>();	
		HSSFWorkbook workbook = new HSSFWorkbook();
		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex()); 
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.MAROON.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.YELLOW.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		HSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_CENTER);
		my_style1.setFillForegroundColor(HSSFColor.AQUA.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style1.setWrapText(true);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		HSSFCellStyle my_stylehead = workbook.createCellStyle();
		my_stylehead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_stylehead.setAlignment(my_style.ALIGN_CENTER);
		my_stylehead.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_stylehead.setFillPattern(my_style.SOLID_FOREGROUND);
		my_stylehead.setWrapText(true);
		Font fonthea = workbook.createFont();
		fonthea.setFontHeight((short) 200);
		fonthea.setFontName("Arial");
		fonthea.setColor(HSSFColor.BLACK.index);
		fonthea.setBoldweight(Font.BOLDWEIGHT_BOLD);
		fonthea.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		HSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style2.setWrapText(true);

		HSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style3.setWrapText(true);

		HSSFCellStyle my_style4 = workbook.createCellStyle();
		my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style4.setAlignment(my_style.ALIGN_CENTER);
		my_style4.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style4.setWrapText(true);

		HSSFCellStyle my_style5 = workbook.createCellStyle();
		my_style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style5.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style5.setAlignment(my_style.ALIGN_CENTER);
		my_style5.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style5.setWrapText(true);
		
		// ADDED BY SUNDAR FOR EGYPT PORTS (PORT TARIFF UPDATE AT EGALI AND EGEDK) -- (PORT TARIFF NEW Request - UQR - TT2500024)
		
			int countAudit = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EGYPT_PORT_COUNT, Integer.class,
					voyage.trim());

			if (countAudit > 0) {
				refreshPortTariff(ConfigurationProps.exportFilesPath, voyage, vessel, objlist, true);
				String userId = "M001";
				jdbcTemplate.update(PortTariffDetailsQueryUtil.DELETE_TARIFF_VESSEL, new Object[] { vessel, voyage });
				int i = 0;
				for (PortTariffDetailsBean bean : objlist) {
					String tariffcode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.TARIFF_CODE,
							String.class);
					tariffcode = tariffcode + i;
					if ("RITA-0003".equalsIgnoreCase(voyage) && "AEJE1".equalsIgnoreCase(bean.getPortCode())
							&& "1".equalsIgnoreCase(bean.getPortseq().trim())) {
						bean.setTotalUsd(7176);
					}
					if ("CHAR-0003".equalsIgnoreCase(voyage) && "INCOK".equalsIgnoreCase(bean.getPortCode())
							&& "8".equalsIgnoreCase(bean.getPortseq().trim())) {
					} else if ("NVER-0002".equalsIgnoreCase(voyage) && "INCOK".equalsIgnoreCase(bean.getPortCode())
							&& "5".equalsIgnoreCase(bean.getPortseq().trim())) {
					} else {
						jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_TARIFF_HDR,
								new Object[] { tariffcode, bean.getPortCode(), bean.getVesselCode(),
										bean.getVoyageCode(), Integer.parseInt(bean.getPortseq().trim()),
										bean.getExchangeRate(), bean.getTotal(), bean.getTotalUsd(),
										bean.getArrivalDate(), bean.getDepartureDate(), bean.getBerthedDate(),
										bean.getGRT(), bean.getNRT(), bean.getLOA(), bean.getNOMOVES(),
										bean.getHATCHCOVER(), bean.getTugBerthNo(), bean.getTugUnberthNo(),
										bean.getTugHrsBerth(), bean.getTugHrsUnberth(), bean.getLOADTONS(),
										bean.getDISTONS(), bean.getGEARBOX(), bean.getNOHRS(), userId });
						i++;
					}
				}
				objlist = new ArrayList<>();
			}
				
			// END

		//List<PortTariffDetailsBean> list = objPortTariffDetailExcelDAO.getPortDetailsApprove(vessel, voyage,portSeq);
		String manaulCalcParam="";
		List<PortTariffDetailsBean> list = objPortTariffDetailExcelDAO.getPortDetails(vessel, voyage, manaulCalcParam);
		
		for (PortTariffDetailsBean bean : list) {
			
			if(Integer.parseInt(bean.getPortseq())==portSeq){
			
			int record = 3, sno = 1;
			HSSFSheet excelSheet = workbook.createSheet(bean.getPortseq() + "-" + bean.getPortCode());
			FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
			excelSheet.setColumnWidth(0, 1000);
			excelSheet.setColumnWidth(1, 7500);
			excelSheet.setColumnWidth(2, 7500);
			excelSheet.setColumnWidth(3, 5500);
			excelSheet.setColumnWidth(4, 5500);
			excelSheet.setColumnWidth(5, 5500);
			excelSheet.setColumnWidth(6, 5500);
			Row row = excelSheet.createRow((short) 0);

			excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
																// (0-based)
					1, 0, 9));
			Cell cell = row.createCell((short) 0);
			cell.setCellValue(bean.getPortCode());
			cell.setCellStyle(my_style);

		     	String slabdda = objPortTariffDetailExcelDAO.getExcelHeading(bean),
					slabdda1 = "TUGINHRS,TUGOUTHRS,PILOTAGEHRS,", slabda ="",slabdda_DJJIB="NODAY,PILOTAGEHRS,TUGHRS,",JED="GEARBOX40,";
					
					if("PSA".equalsIgnoreCase(bean.getPortCode())){
						slabda = slabdda1.concat(slabdda);
					}
					else if("DJJIB".equalsIgnoreCase(bean.getPortCode())){
						slabda = slabdda_DJJIB.concat(slabdda);
					}
					else if("SARGT".equalsIgnoreCase(bean.getPortCode())||"SASCT".equalsIgnoreCase(bean.getPortCode())||"SAJED".equalsIgnoreCase(bean.getPortCode())
				    ||"NCT".equalsIgnoreCase(bean.getPortCode())){
						slabda = JED.concat(slabdda);
					}
					else
						slabda = "".concat(slabdda);
					
					String slab[] = slabda.split(",");
					
					HashSet lhm = new HashSet();
					for (int i = 0; i < slab.length; i++) {
						if (slab[i] != null && !slab[i].isEmpty()) {
							lhm.add(slab[i]);
						}

					}
					
					// NEWLY ADDED BY SUNDAR FOR TRKMX & TRDIL PORT -- [Port & Agency Tariff - TRIZM - Turkey] -- [Port Tariff update - TRMPT]

					if ("TRKMX".equalsIgnoreCase(bean.getPortCode()) || 
						"TRDIL".equalsIgnoreCase(bean.getPortCode()) || 
						"TRALI".equalsIgnoreCase(bean.getPortCode()) || 
						"TRMPT".equalsIgnoreCase(bean.getPortCode()) || 
						"TRSOC".equalsIgnoreCase(bean.getPortCode()) || 
						"TRGEM".equalsIgnoreCase(bean.getPortCode()) || 
						"TRIZT".equalsIgnoreCase(bean.getPortCode()) ||
						"TRYAR".equalsIgnoreCase(bean.getPortCode()) ||
						"TRIST".equalsIgnoreCase(bean.getPortCode()) ||
						"TRMER".equalsIgnoreCase(bean.getPortCode())) { // TRIZM to TRALI
						lhm.add("NODAY");
						lhm.add("GRT");
						lhm.add("NRT");
						lhm.add("TUGHRS");
						lhm.add("TUGINHRS");
						lhm.add("TUGOUTHRS");
					}
					
					if("YEMKX".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("TOTAL CARGO WEIGHT");
					}

					// END
					
					// ADDED BY SUNDAR FOR THLCH PORT (THLCH Port tariff)

					if ("THLCH".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("DIESEL PRICE (ARRIVAL)");
						lhm.add("DIESEL PRICE (DEPARTURE)");
					}

					// END
					
					// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT (Spain - Port Tariff (ESCSP & ESBCN)) && (Port Tariff update - ESTPN) && (Port tariff - ESBST)

					if ("ESCSP".equalsIgnoreCase(bean.getPortCode()) || "ESBCN".equalsIgnoreCase(bean.getPortCode()) || "ESTPN".equalsIgnoreCase(bean.getPortCode()) || "ESBST".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("NOHRS");
						lhm.add("TUGHRS");
					}

					// END
					
					// ADDED BY SUNDAR FOR PORT ESALG (Port Tariff - ALGECIRAS)

					if ("ESALG".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("TUGINHRS");
						lhm.add("TUGOUTHRS");
						lhm.add("NOHRS");
					}

					// END
					
					// ADDED BY SUNDAR FOR PORTS PTLIS,PTLEI (Port Tariff - PTLEI & PTLIS)

					if ("PTLEI".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("NODAY");
					}
					
					if ("PTLIS".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("TUGINHRS");
						lhm.add("TUGOUTHRS");
						lhm.add("NODAY");
						lhm.add("NOOFTUG-IN");
						lhm.add("NOOFTUG-OUT");
						lhm.add("NOHRS");
						lhm.add("GRT");
					}

					// END
					
					// ADDED BY SUNDAR FOR PORT MAPTM (Port tariff - MAPTM) -- (MAPTM TERMINAL TARIFF UPDATE) -- (Port Mapping - Morocco)

					if ("MAPTM".equalsIgnoreCase(bean.getPortCode()) || "MAAPM".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("NOHRS");
						lhm.add("BEAM");
						lhm.add("SUMMERDRAFT");
						lhm.add("CBM");
						lhm.add("LOA");
					}

					// END
					
					// ADDED BY SUNDAR FOR PORT ESVGO (Harbour dues calculation in ESVGO) // (Port tariff - ESAPM)

					if ("ESVGO".equalsIgnoreCase(bean.getPortCode()) || "ESAPM".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("NOHRS");
					}

					// END
					
					// ADDED BY SUNDAR FOR MAROC & MASOM PORTS (Port tariff - Casablanca)

					if ("MAROC".equalsIgnoreCase(bean.getPortCode()) || "MASOM".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("GRT");
						lhm.add("NODAY");
						lhm.add("NOHRS");
					}

					// END
					
					// ADDED BY SUNDAR FOR ITVDL PORT (Port Tariff update - ITVDL)
					
					if ("ITVDL".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("GRT");
					}
					
					// END
					
					// ADDED BY SUNDAR FOR CNDCB & CNSHK PORT - (HKD 2nd PILOTAGE PACKAGE TARIFF UPDATION) - (Port Tariff update - CNSHK & CNDCB)
					
					if ("CNDCB".equalsIgnoreCase(bean.getPortCode()) || "CNSHK".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("GRT");
						lhm.add("HKGTUGINTIME");
						lhm.add("HKGTUGOUTTIME");
					}
					
					// END
					
					// ADDED BY SUNDAR FOR PICT & SAPT PORT (Attendance Fee - PICT & SAPT) && (PORT TARIFF UPDATION _YEHOD) -- (ANCHORAGE CHARGES AT JEBEL ALI PORT) -- (PORT TARIFF UPDATE AT YEADEN)
					
					if ("PICT".equalsIgnoreCase(bean.getPortCode()) || "SAPT".equalsIgnoreCase(bean.getPortCode()) || "YEHOD".equalsIgnoreCase(bean.getPortCode())
							 || "AEJE1".equalsIgnoreCase(bean.getPortCode()) || "AEJE2".equalsIgnoreCase(bean.getPortCode()) || "AEJE3".equalsIgnoreCase(bean.getPortCode())
							 || "AEJE4".equalsIgnoreCase(bean.getPortCode()) || "YEADE".equalsIgnoreCase(bean.getPortCode()) || "KGTL".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("LOA");
					}
								
					// END
					
					// ADDED BY SUNDAR FOR TRIZT PORT (NEW PORT TARIFF UPDATION _ TRIZT (YILPORT ))
					
					if ("TRIZT".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("GRT");
						lhm.add("NRT");
					}
								
					// END
					
					// ADDED BY SUNDAR FOR PORT INCCU (Port tariff - INCCU)
					
					if ("INCCU".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("NOHRS");
						lhm.add("MOORINGBOATHRS");
					}
								
					// END
					
					// ADDED BY SUNDAR FOR GRPIR PORT (PORT TARIFF NEW Request - GRPIR - TT2500025)
					
					if ("GRPIR".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("NODAY");
						lhm.add("LOA");
						lhm.add("NOHRS");
					}
					
					// END
					
					// ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023)
					
					if ("ESTTI".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("NOOFROPESUSEDIN");
						lhm.add("NOOFROPESUSEDOUT");
					}
					
					// ADDED BY JAWAHIR FOR IDSUB PORT (TT2500047)
					
					if ("IDSUB".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("GEAR BOX");
						lhm.add("HATCH COVER");
						lhm.add("TOTAL OIL CONSUMPTION");
					}
					
					// ADDED BY JAWAHIR FOR QAHMD PORT (TT2500052)
					
					if ("QAHMD".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("ANCHORAGE DAYS");
					}
					
					// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)
					
					if("EGSUZ".equalsIgnoreCase(bean.getPortCode())) {
						lhm.add("SCNT");
						lhm.add("SDR RATE");
						lhm.add("TIRES ON DECK");
					}
					
					// END

			Row rowv = excelSheet.createRow((short) record++);
			Cell cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("VESSEL");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(vessel);

			cellv = rowv.createCell((short) 3);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("VOYAGE");

			cellv = rowv.createCell((short) 4);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(voyage);

			rowv = excelSheet.createRow((short) record++);
			cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("ARRIVAL");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getArrivalDate());

			cellv = rowv.createCell((short) 3);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("BERTHED ON");

			cellv = rowv.createCell((short) 4);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getBerthedDate());

			rowv = excelSheet.createRow((short) record++);
			cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("SAILED ON");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getDepartureDate());

			if (bean.getPortCode().equalsIgnoreCase("OMSLL")) {

				cellv = rowv.createCell((short) 3);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF HRS");

				cellv = rowv.createCell((short) 4);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNOHRS());
			}
			
			
			
			Row row1 = excelSheet.createRow((short) record++);
			HashMap map = new HashMap();
			for (Object temp : lhm) {
				if (!isNumeric(String.valueOf(temp))) {

					String data = "";
					if (sno > 4) {

						sno = 1;
						row1 = excelSheet.createRow((short) record++);
					}

					if (sno == 1) {
						data = "C";
					}
					if (sno == 3) {
						data = "E";
					}

					Cell cell1 = row1.createCell((short) sno++);

					cell1.setCellStyle(my_stylehead);
					cell1.setCellValue(String.valueOf(temp));

					Cell cell2 = row1.createCell((short) sno++);

					cell2.setCellStyle(my_style2);
					cell2.setCellValue(getSlabonvalues(bean, convertNullString(String.valueOf(temp)), bean.getPortCode()));

					map.put(convertNullString(String.valueOf(temp)), data + record);

				}

			}
			
			if (bean.getPortCode().equalsIgnoreCase("CNXMN")) {

				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT ON BOARD");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotOnBoard());
				
				Row row111 = excelSheet.getRow((short) 5);
				cellv = row111.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("POB SAILING");

				cellv = row111.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotSailing());
			}
			
					// ADDED BY SUNDAR FOR VESSEL AGE -- (Port tariff _ INIXY)

					if (bean.getPortCode().trim().equalsIgnoreCase("ADANI") || bean.getPortCode().trim().equalsIgnoreCase("INHZA")
							|| bean.getPortCode().trim().equalsIgnoreCase("IMICT") || bean.getPortCode().trim().equalsIgnoreCase("INKRI")
							|| bean.getPortCode().trim().equalsIgnoreCase("INKAT") || bean.getPortCode().trim().equalsIgnoreCase("INPAV")
							|| bean.getPortCode().trim().equalsIgnoreCase("INIXY")) {

						

						int nullOrEmptyCheck = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_YEAR_PLACE_BUILD_FOR_ADANI_INHZA_MICT_INKRI_INKAT_COUNT_CHECK,
								new Object[] { bean.getVesselCode() }, Integer.class);

						Row row11 = excelSheet.getRow((short) 4);

						if (nullOrEmptyCheck > 0) {

							String query1 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_YEAR_PLACE_BUILD_FOR_ADANI_INHZA_MICT_INKRI_INKAT,
									new Object[] { bean.getVesselCode() }, String.class);

							String currentYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.CURRENT_YEAR, new Object[] {}, String.class);

							int i = Integer.parseInt(query1);
							int j = Integer.parseInt(currentYear);
							int k = j - i;
							String vesselAge = Integer.toString(k);

							cellv = row11.createCell((short) 5);
							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("Vessel Age");

							cellv = row11.createCell((short) 6);

							cellv.setCellStyle(my_style2);
							bean.setYearPlace(vesselAge);
							cellv.setCellValue(k);

						} else {

							String nullVesselAge = "0";

							cellv = row11.createCell((short) 5);
							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("Vessel Age");

							cellv = row11.createCell((short) 6);

							cellv.setCellStyle(my_style2);
							bean.setYearPlace(nullVesselAge);
							cellv.setCellValue(nullVesselAge);

						}

					}

					// END
			
					// ADDED BY SUNDAR FOR TRKMX & TRDIL PORT -- [Port & Agency Tariff - TRIZM - Turkey] -- [Port Tariff update - TRMPT] -- [Port tariff - TRGEM]

					if (bean.getPortCode().equalsIgnoreCase("TRKMX") || 
						bean.getPortCode().equalsIgnoreCase("TRDIL") || 
						bean.getPortCode().equalsIgnoreCase("TRALI") || 
						bean.getPortCode().equalsIgnoreCase("TRMPT") || 
						bean.getPortCode().equalsIgnoreCase("TRSOC") || 
						bean.getPortCode().equalsIgnoreCase("TRGEM") ||
						bean.getPortCode().equalsIgnoreCase("TZDAR") ||
						bean.getPortCode().equalsIgnoreCase("TRIZT") ||
						bean.getPortCode().equalsIgnoreCase("TRYAR") ||
						bean.getPortCode().equalsIgnoreCase("TRIST") ||
						bean.getPortCode().equalsIgnoreCase("TRMER")) { // TRIZM to TRALI // (New MSA - Sima Marine Tanzania)

						Row row11 = excelSheet.getRow((short) 4);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("TOTAL CONTAINER MOVEMENT");

						

						int totalContainerCount = 0;

//						if (bean.getVoyageCode().trim().equalsIgnoreCase("SAPH-0001")) {

						totalContainerCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_CONTAINER_COUNT_FOR_SAPH,
								new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim() }, Integer.class);

//						} else {
//
//							totalContainerCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_CONTAINER_COUNT,
//									new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim() }, Integer.class);
//
//						}

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						cellv.setCellValue(totalContainerCount);
						
						if(!bean.getPortCode().equalsIgnoreCase("TZDAR")) {
							
							Row row12 = excelSheet.getRow((short) 6);
							cellv = row12.createCell((short) 5);

							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("NO OF IMO CONTAINER");

							int imoContainerCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_IMO_CONTAINERS_COUNT,
									new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

							cellv = row12.createCell((short) 6);

							cellv.setCellStyle(my_style2);
							cellv.setCellValue(imoContainerCount);

							Row row13 = excelSheet.getRow((short) 7);
							cellv = row13.createCell((short) 5);

							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("CUSTOMS OVERTIME HRS (Loading)");

							cellv = row13.createCell((short) 6);

							cellv.setCellStyle(my_style2);
							cellv.setCellValue(bean.getCustomsOvertimeHrsLoading());

							Row row14 = excelSheet.getRow((short) 8);
							cellv = row14.createCell((short) 5);

							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("CUSTOMS OVERTIME HRS (Discharge)");

							cellv = row14.createCell((short) 6);

							cellv.setCellStyle(my_style2);
							cellv.setCellValue(bean.getCustomsOvertimeHrsDischarge());
							
						}

					}

			// END
					
					// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT && (Port Tariff update - ESTPN) && (Port tariff - ESBST) -- (JEA _ Port Shifting charge)
					
					if (bean.getPortCode().equalsIgnoreCase("ESCSP") || bean.getPortCode().equalsIgnoreCase("ESBCN") || bean.getPortCode().equalsIgnoreCase("ESTPN")
							|| bean.getPortCode().equalsIgnoreCase("ESBST") || bean.getPortCode().equalsIgnoreCase("AEJE1") || bean.getPortCode().equalsIgnoreCase("AEJE2")
							|| bean.getPortCode().equalsIgnoreCase("AEJE3") || bean.getPortCode().equalsIgnoreCase("AEJE4") || bean.getPortCode().equalsIgnoreCase("ESAPM")) {

							Row row11 = excelSheet.getRow((short) 4);
							cellv = row11.createCell((short) 5);

							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("SHIFTING");

							cellv = row11.createCell((short) 6);

							cellv.setCellStyle(my_style2);
							if (!bean.getShifting().trim().equalsIgnoreCase("YES")) {
								cellv.setCellValue("NO");
							} else {
								cellv.setCellValue(bean.getShifting().trim());
							}
							
						// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT (Port tariff - ESBCN / ESCSP)

						if (bean.getPortCode().equalsIgnoreCase("ESCSP") || bean.getPortCode().equalsIgnoreCase("ESBCN")) {

							Row row12 = excelSheet.getRow((short) 5);

							String queryForMonth = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_month, new Object[] { bean.getDepartureDate() }, String.class);

							String queryForYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_year, new Object[] { bean.getDepartureDate() }, String.class);

							String portCode = "%" + bean.getPortCode().trim() + "%";

							int daCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DA_COUNT,
									new Object[] { Integer.parseInt(queryForMonth), Integer.parseInt(queryForYear), portCode.trim() }, Integer.class);

							cellv = row12.createCell((short) 5);
							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("TOTAL DA COUNT");

							cellv = row12.createCell((short) 6);
							cellv.setCellStyle(my_style2);
							cellv.setCellValue(daCount);
							bean.setDaCount(String.valueOf(daCount));

						}

						// END
					}
					
					// END
					
					// ADDED BY SUGAND - Discount in CITPL port

					if (bean.getPortCode().equalsIgnoreCase("CITPL")) {
						SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
						Date dateCITPLsailed = null;
						dateCITPLsailed = sdf.parse(bean.getDepartureDate());
						Date dateCITPL = sdf.parse("01/01/2023");
						Date dateCITPLNew = sdf.parse("31/03/2023");

						if (dateCITPLsailed.after(dateCITPLNew)) {

							Row row11 = excelSheet.getRow((short) 4);
							cellv = row11.createCell((short) 5);

							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("TOTAL TEUS");

							cellv = row11.createCell((short) 6);

							cellv.setCellStyle(my_style2);

							Integer totalteus = 0;

							String compCode = jdbcTemplate.queryForObject("select company_wise from voyage where voyage_id=?", new Object[] { bean.getVoyageCode() }, String.class);

							if (("C0003".equals(compCode)) || ("C0028".equals(compCode))) {
								totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_SIN,
										new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
							} else {
								totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_DXB,
										new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
							}

							cellv.setCellValue(totalteus);

							Row row12 = excelSheet.getRow((short) 6);
							cellv = row12.createCell((short) 5);

							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("DISCOUNT PERCENTAGE");
							String portduespercent = "";

							String grt = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_GRT, new Object[] { vessel }, String.class);

							double grtconv = Double.valueOf(grt);
							cellv = row12.createCell((short) 6);
							cellv.setCellStyle(my_style2);

							if (grtconv >= 0 && grtconv <= 30000) {

								if (totalteus >= 0 & totalteus <= 1000) {
									portduespercent = "30";
								} else if (totalteus >= 1001 & totalteus <= 2000) {
									portduespercent = "30";
								} else if (totalteus >= 2001 & totalteus <= 3000) {
									portduespercent = "30";
								}
							} else if (grtconv >= 30001 && grtconv <= 60000) {

								if (totalteus >= 0 & totalteus <= 1000) {
									portduespercent = "30";
								} else if (totalteus >= 1001 & totalteus <= 2000) {
									portduespercent = "30";
								} else if (totalteus >= 2001 & totalteus <= 3000) {
									portduespercent = "30";
								}
							}

							cellv.setCellValue(portduespercent);

						} else if (dateCITPLsailed.after(dateCITPL)) {

							Row row11 = excelSheet.getRow((short) 4);
							cellv = row11.createCell((short) 5);

							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("TOTAL TEUS");

							cellv = row11.createCell((short) 6);

							cellv.setCellStyle(my_style2);

							Integer totalteus = 0;

							String compCode = jdbcTemplate.queryForObject("select company_wise from voyage where voyage_id=?", new Object[] { bean.getVoyageCode() }, String.class);

							if (("C0003".equals(compCode)) || ("C0028".equals(compCode))) {
								totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_SIN,
										new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
							} else {
								totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_DXB,
										new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
							}

							cellv.setCellValue(totalteus);

							Row row12 = excelSheet.getRow((short) 6);
							cellv = row12.createCell((short) 5);

							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("DISCOUNT PERCENTAGE");
							String portduespercent = "";

							String grt = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_GRT, new Object[] { vessel }, String.class);

							double grtconv = Double.valueOf(grt);
							cellv = row12.createCell((short) 6);
							cellv.setCellStyle(my_style2);

							if (grtconv >= 0 && grtconv <= 30000) {

								if (totalteus >= 0 & totalteus <= 1000) {
									portduespercent = "20";
								} else if (totalteus >= 1001 & totalteus <= 2000) {
									portduespercent = "20";
								} else if (totalteus >= 2001 & totalteus <= 3000) {
									portduespercent = "25";
								}
							} else if (grtconv >= 30001 && grtconv <= 60000) {

								if (totalteus >= 0 & totalteus <= 1000) {
									portduespercent = "20";
								} else if (totalteus >= 1001 & totalteus <= 2000) {
									portduespercent = "25";
								} else if (totalteus >= 2001 & totalteus <= 3000) {
									portduespercent = "25";
								}
							}

							cellv.setCellValue(portduespercent);

						}
						
						// ADDED BY SUNDAR (Lashing / Unlashing - CITPL)
						
						Row row11 = excelSheet.getRow((short) 8);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("LASHING/UNLASHING");

						cellv = row11.createCell((short) 6);
	                    cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getLashingUnlashing());
						
						// END

					}

					// END
					
					// ADDED BY SUNDAR FOR YEADE PORT (Lashing and Unlashing charges at YEADE port)
					
					if (bean.getPortCode().equalsIgnoreCase("YEADE")) {

						Row row11 = excelSheet.getRow((short) 4);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("LASHING/UNLASHING");

						cellv = row11.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getLashingUnlashing());
					}
					
					// END
					
					// ADDED BY SUNDAR FOR DJJIB PORT (Port tariff - DJIBOUTI) -- (ANCHORAGE DUES FOR 4 DAYS AND MORE _ DJJIB PORT)

					if (bean.getPortCode().equalsIgnoreCase("DJJIB")) {
						
						SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
						Date dateDJJIBsailed = null;
						dateDJJIBsailed = sdf.parse(bean.getDepartureDate());
						Date dateDJJIB = sdf.parse("01/06/2023");

						Row row11 = excelSheet.getRow((short) 4);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("ANCHDAYS");

						cellv = row11.createCell((short) 6);
						cellv.setCellStyle(my_style2);

						double chargeonvalue = 0.0;

						chargeonvalue = findDay(bean.getArrivalDate(), bean.getArrivalDateAway());
						
						// ADDED BY SUNDAR FOR DJJIB PORT (Anchorage Charge - DJJIB)

//						if (dateDJJIBsailed.after(dateDJJIB) || dateDJJIBsailed.equals(dateDJJIB)) {
//
//							if (chargeonvalue <= 1) {
//
//								chargeonvalue = 2;
//
//							} else if (chargeonvalue > 1 && chargeonvalue <= 3) {
//
//								chargeonvalue = 4;
//
//							} else {
//
//								chargeonvalue = 2;
//
//							}
//
//							cellv.setCellValue(chargeonvalue);
//							bean.setANCHDAYS(chargeonvalue);
//
//						} else {

							cellv.setCellValue(chargeonvalue);
							bean.setANCHDAYS(chargeonvalue);

//						}
							
						Row row12 = excelSheet.getRow((short) 5);

						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("ARRIVED HARBOUR AWAY");

						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getArrivalDateAway());

					}

					// END
					
					// ADDED BY SUNDAR FOR PORT SASCT (Additional Shifting Charge - SASCT port) && (PORT TARIFF UPDATION_ SARGT & SCT_SHIFTING CHARGES)

					if (bean.getPortCode().equalsIgnoreCase("SASCT") || bean.getPortCode().equalsIgnoreCase("SARGT")) {

						Row row11 = excelSheet.getRow((short) 4);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("ADDITIONAL SHIFTING");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						if (!bean.getAdditionalShifting().trim().equalsIgnoreCase("YES")) {
							cellv.setCellValue("NO");
						} else {
							cellv.setCellValue(bean.getAdditionalShifting().trim());
						}
					}

					// END
					
					// ADDED BY SUNDAR FOR PORT THLCH (Port tariff - THLCH _ PCC)

					if (bean.getPortCode().trim().equalsIgnoreCase("THLCH")) {

						int ftCountFor20 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_PCC_20_FT_COUNT,
								new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);

						int ftCountFor40 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_PCC_40_FT_COUNT,
								new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);

						Row row11 = excelSheet.getRow((short) 4);
						Row row12 = excelSheet.getRow((short) 5);
						Row row13 = excelSheet.getRow((short) 6);
						Row row14 = excelSheet.getRow((short) 7);

						cellv = row11.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NO OF CONTAINER PCC 20 FT");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						bean.setFtCountFor20(ftCountFor20);
						cellv.setCellValue(ftCountFor20);

						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NO OF CONTAINER PCC 40 FT");

						cellv = row12.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						bean.setFtCountFor40(ftCountFor40);
						cellv.setCellValue(ftCountFor40);
						
						cellv = row13.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("PILOT ON BOARD");

						cellv = row13.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getPilotOnBoard());
						
						cellv = row14.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("PILOT AWAY/FWE");

						cellv = row14.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getPilotAway());

					}

					// END
					
					// ADDED BY SUNDAR FOR PORT CICT (ITT charge - Lanka)

//					if (bean.getPortCode().trim().equalsIgnoreCase("CICT")) {
//
//						Row row11 = excelSheet.getRow((short) 4);
//						Row row12 = excelSheet.getRow((short) 5);
//						Row row13 = excelSheet.getRow((short) 6);
//
//						cellv = row11.createCell((short) 5);
//						cellv.setCellStyle(my_stylehead);
//						cellv.setCellValue("NO OF ITT CONTAINER 20 FT");
//
//						cellv = row11.createCell((short) 6);
//
//						cellv.setCellStyle(my_style2);
//						cellv.setCellValue(bean.getItt20Container());
//
//						cellv = row12.createCell((short) 5);
//						cellv.setCellStyle(my_stylehead);
//						cellv.setCellValue("NO OF ITT CONTAINER 40 FT");
//
//						cellv = row12.createCell((short) 6);
//
//						cellv.setCellStyle(my_style2);
//						cellv.setCellValue(bean.getItt40Container());
//
//						cellv = row13.createCell((short) 5);
//						cellv.setCellStyle(my_stylehead);
//						cellv.setCellValue("NO OF ITT CONTAINER 45 FT");
//
//						cellv = row13.createCell((short) 6);
//
//						cellv.setCellStyle(my_style2);
//						cellv.setCellValue(bean.getItt45Container());
//
//					}

					// END
					
					// ADDED BY SUNDAR FOR SAGT PORT (MARSALINER TBL ITT)

//					if (bean.getPortCode().trim().equalsIgnoreCase("SAGT")) {
//
//						Row row11 = excelSheet.getRow((short) 4);
//						Row row12 = excelSheet.getRow((short) 5);
//
//						cellv = row11.createCell((short) 5);
//						cellv.setCellStyle(my_stylehead);
//						cellv.setCellValue("NO OF ITT CONTAINER 20 FT");
//
//						cellv = row11.createCell((short) 6);
//
//						cellv.setCellStyle(my_style2);
//						cellv.setCellValue(bean.getItt20Container());
//
//						cellv = row12.createCell((short) 5);
//						cellv.setCellStyle(my_stylehead);
//						cellv.setCellValue("NO OF ITT CONTAINER 40 FT");
//
//						cellv = row12.createCell((short) 6);
//
//						cellv.setCellStyle(my_style2);
//						cellv.setCellValue(bean.getItt40Container());
//
//					}

					// END
					
					// ADDED BY SUNDAR FOR JOAQJ PORT (M.V.Safeen 21.05.2023)

					if (bean.getPortCode().trim().equalsIgnoreCase("JOAQJ")) {

						Row row11 = excelSheet.getRow((short) 4);
						Row row12 = excelSheet.getRow((short) 5);
						
						int dayCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DAY_COUNT,
								new Object[] { bean.getVoyageCode(), bean.getPortseq() }, Integer.class);

						int nightCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_NIGHT_COUNT,
								new Object[] { bean.getVoyageCode(), bean.getPortseq() }, Integer.class);

						cellv = row11.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NUMBER OF DAYS");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						bean.setDayCount(dayCount);
						cellv.setCellValue(dayCount);

						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NUMBER OF NIGHTS");

						cellv = row12.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						bean.setNightCount(nightCount);
						cellv.setCellValue(nightCount);

					}

					// END
					
					// ADDED BY SUNDAR FOR TURKEY PORTS (DARDANELLES passage Use - Option in Departure Report -Turkey) && (Port tariff - TRGEM)

//					if (bean.getPortCode().equalsIgnoreCase("TRKMX") || 
//						bean.getPortCode().equalsIgnoreCase("TRDIL") || 
//						bean.getPortCode().equalsIgnoreCase("TRALI") || 
//						bean.getPortCode().equalsIgnoreCase("TRAMB") || 
//						bean.getPortCode().equalsIgnoreCase("TRSOC") || 
//						bean.getPortCode().equalsIgnoreCase("TRGEM") || 
//						bean.getPortCode().equalsIgnoreCase("TRIZT")) {
//
//						Row row11 = excelSheet.getRow((short) 3);
//						cellv = row11.createCell((short) 5);
//
//						cellv.setCellStyle(my_stylehead);
//						cellv.setCellValue("DARDANELLES PASSAGE");
//
//						cellv = row11.createCell((short) 6);
//
//						cellv.setCellStyle(my_style2);
//						if (!bean.getDardanellesPassage().trim().equalsIgnoreCase("YES")) {
//							cellv.setCellValue("NO");
//						} else {
//							cellv.setCellValue(bean.getDardanellesPassage().trim());
//						}
//					}

					// END
					
					// ADDED BY SUNDAR FOR PSA PORT (PORT TARIFF AND DEPARTURE REPORT UPDATION_PSA_BMAR-REP1)

					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date datePSAsailed = null;
					datePSAsailed = sdf.parse(bean.getDepartureDate());
					Date datePSA = sdf.parse("01/05/2024");

					if (bean.getPortCode().equalsIgnoreCase("PSA") && (datePSAsailed.before(datePSA))) {

						Row row11 = excelSheet.getRow((short) 3);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("BUNKER ADJ. HOURS");

						cellv = row11.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getBunkerAdjHours().trim());
					}
					
					// ADDED BY SUNDAR FOR ITVDL PORT (Port Tariff update - ITVDL)

					if (bean.getPortCode().equalsIgnoreCase("ITVDL")) {

						Row row11 = excelSheet.getRow((short) 4);
						Row row12 = excelSheet.getRow((short) 5);

						cellv = row11.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("TUG SERVICE WITHOUT SHIP AID");

						cellv = row11.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						if (!bean.getTugServiceWithoutShipAid().trim().equalsIgnoreCase("YES")) {
							cellv.setCellValue("NO");
						} else {
							cellv.setCellValue(bean.getTugServiceWithoutShipAid().trim());
						}

						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("TUG PUSHING/MANOEUVRING");

						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						if (!bean.getTugPushing().trim().equalsIgnoreCase("YES")) {
							cellv.setCellValue("NO");
						} else {
							cellv.setCellValue(bean.getTugPushing().trim());
						}

					}

					// END
					
					// ADDED BY SUNDAR FOR MAROC & MASOM PORT START [Morocco PORT Tariff] && (PORT TARIFF _ MAAGA)

					if (bean.getPortCode().equalsIgnoreCase("MAROC") || bean.getPortCode().equalsIgnoreCase("MASOM") || bean.getPortCode().equalsIgnoreCase("MAAGA")) {

						Row row11 = excelSheet.getRow((short) 4);
						Row row12 = excelSheet.getRow((short) 5);

						cellv = row11.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NO OF WATCHMAN");

						cellv = row11.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getNoOfWatchman().trim());

						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NO OF SHIFT");

						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getNoOfShift().trim());
						
						// ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA)
						
						if(bean.getPortCode().equalsIgnoreCase("MAAGA")) {
							
							Row row13 = excelSheet.getRow((short) 6);
							Row row14 = excelSheet.getRow((short) 7);
							
							cellv = row13.createCell((short) 5);
							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("Arrival Speedboat Hrs(Qty)");

							cellv = row13.createCell((short) 6);
							cellv.setCellStyle(my_style2);
							cellv.setCellValue(bean.getArrivalSpeedBoatHrs().trim());

							cellv = row14.createCell((short) 5);
							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("Departure Speedboat Hrs(Qty)");

							cellv = row14.createCell((short) 6);
							cellv.setCellStyle(my_style2);
							cellv.setCellValue(bean.getDepartureSpeedBoatHrs().trim());
							
						}
						
						// END

					}
					
					// END
					
					// ADDED BY SUNDAR FOR ESVGO PORT (Port Tariff - ESVGO)

					if (bean.getPortCode().equalsIgnoreCase("ESVGO")) {

						Row row12 = excelSheet.getRow((short) 4);

						String queryForMonth = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_month, new Object[] { bean.getDepartureDate() }, String.class);

						String queryForYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_year, new Object[] { bean.getDepartureDate() }, String.class);

						String portCode = "%" + bean.getPortCode().trim() + "%";

						int daCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DA_COUNT,
								new Object[] { Integer.parseInt(queryForMonth), Integer.parseInt(queryForYear), portCode.trim() }, Integer.class);

						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("TOTAL DA COUNT");

						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(daCount);
						bean.setDaCount(String.valueOf(daCount));
						
						// ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port) -- (PORT TARIFF NEW Request - ESVGO - TT2500027)
						
						double noOfHours = 0.0;
						double birthHrsAdd = 0.0;
						double birthHrsStable = 0.0;
						
						Date date1 = sdf.parse(bean.getDepartureDate());
						Date date2 = sdf.parse("01/01/2025");

						String birthHrs = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_FOR_ESVGO,
								new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, String.class);
						String birthHrsActual = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_ACTUAL_FOR_ESVGO,
								new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, String.class);
						if (birthHrs != null && !birthHrs.equalsIgnoreCase("")) {
							String ESVGOCOUNT = birthHrs.substring(birthHrs.lastIndexOf(".") + 1);
							int FinalCountForESVGO = Integer.parseInt(ESVGOCOUNT);
							if (FinalCountForESVGO > 0) {
								if (FinalCountForESVGO < 5) {
									birthHrsAdd = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_ADD_FOR_ESVGO,
											new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, Double.class);
									noOfHours = birthHrsAdd;
								} else {
									birthHrsStable = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_STABLE_FOR_ESVGO,
											new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, Double.class);
									noOfHours = birthHrsStable;
								}
							} else {
								noOfHours = Math.round(Double.parseDouble(birthHrsActual));
							}
						} else {
							noOfHours = Math.round(Double.parseDouble(birthHrsActual));
						}
						
						if(date1.after(date2) || date1.equals(date2)) {
							if(noOfHours > 15 & noOfHours < 24) {
								noOfHours = 15;
							}
						}
						
						Row row13 = excelSheet.getRow((short) 5);
						Row row14 = excelSheet.getRow((short) 6);
						Row row15 = excelSheet.getRow((short) 7);
						
						cellv = row13.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("FIRST LINE ASHORE");
						
						cellv = row13.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getFirstLineAshore());
						
						cellv = row14.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("LAST LINE ASHORE");
						
						cellv = row14.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getLastLineAshore());
						
						cellv = row15.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NOHRS (HARBOUR DUES TAX)");
						
						cellv = row15.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(noOfHours);
						
						// END

					}

					// END
					
					// ADDED BY SUNDAR FOR INCCU PORT (INCCU port Report - Update) -- (PORT TARIFF NEW Request - INCCU - TT2500045)

					if (bean.getPortCode().equalsIgnoreCase("INCCU")) {

						Row row11 = excelSheet.getRow((short) 3);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("DOUBLE BANGING");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						if (!bean.getDoubleBanging().trim().equalsIgnoreCase("YES")) {
							cellv.setCellValue("NO");
						} else {
							cellv.setCellValue(bean.getDoubleBanging().trim());
						}
						
						Row row111 = excelSheet.getRow((short) 4);
						cellv = row111.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NEAPING PRIORITY");

						cellv = row111.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						if (!bean.getNeapingPriority().trim().equalsIgnoreCase("YES")) {
							cellv.setCellValue("NO");
						} else {
							cellv.setCellValue(bean.getNeapingPriority().trim());
						}
						
						cellv = row11.createCell((short) 7);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NSD IDLE BERTH DATE");

						cellv = row11.createCell((short) 8);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getNsdIdleBerthDate().trim());

						cellv = row111.createCell((short) 7);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NSD IDLE UNBERTH DATE");

						cellv = row111.createCell((short) 8);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getNsdIdleUnberthDate().trim());
						
						Row row12 = excelSheet.getRow((short) 5);
						
						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("VESSEL READY FOR SAILING DATE");

						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getContactedPilotForSailDate().trim());
					}

					// END
					
					// ADDED BY SUNDAR FOR SAPT & PICT PORT (WATCHMEN CHARGE _ PICT & SAPT (Port tariff))

					if (bean.getPortCode().equalsIgnoreCase("PICT") || bean.getPortCode().equalsIgnoreCase("SAPT") || bean.getPortCode().equalsIgnoreCase("KGTL")) {

						Row row12 = excelSheet.getRow((short) 4);
						Row row13 = excelSheet.getRow((short) 5);
						Row row11 = excelSheet.getRow((short) 6);

						int getNormalDaysShiftCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_SHIFT_WISE_COUNT_NORMAL_DAYS,
								new Object[] { bean.getVoyageCode().trim(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

						int getSundayShiftCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_SHIFT_WISE_COUNT_SUNDAY,
								new Object[] { bean.getVoyageCode().trim(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("SHIFT WISE COUNT (NORMAL DAYS)");

						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(getNormalDaysShiftCount);

						cellv = row13.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("SHIFT WISE COUNT (SUNDAY)");

						cellv = row13.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(getSundayShiftCount);
						
						cellv = row11.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("BERTH 1 & 2");

						cellv = row11.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						if (!bean.getBerthOneAndTwo().trim().equalsIgnoreCase("YES")) {
							cellv.setCellValue("NO");
						} else {
							cellv.setCellValue(bean.getBerthOneAndTwo().trim());
						}

					}

					// END
					
					// ADDED BY SUNDAR FOR OMSOH PORT (Port Tariff - OMSOH)

					if (bean.getPortCode().equalsIgnoreCase("OMSOH")) {

						Row row11 = excelSheet.getRow((short) 3);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("CRANE OT HOURS");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);
					    cellv.setCellValue(bean.getCraneOtHours().trim());
					    
					}

					// END
					
					// ADDED BY SUNDAR FOR MYPKG PORT START (PORT TARIFF UPDATION _ MYPKG PORT ( ADDITIONAL TUG USAGE ))

					if (bean.getPortCode().equalsIgnoreCase("MYPKG")) {

						Row row11 = excelSheet.getRow((short) 4);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("ADDITIONAL TUG USED");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						if (!bean.getAdditionalTugUsed().trim().equalsIgnoreCase("YES")) {
							cellv.setCellValue("NO");
						} else {
							cellv.setCellValue(bean.getAdditionalTugUsed().trim());
						}
					}

					// END
					
					// ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034)

					if (bean.getPortCode().equalsIgnoreCase("MYPKG")) {

						Row row11 = excelSheet.getRow((short) 5);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("ADDITIONAL TUG USED - TUG IN");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						if (!bean.getAdditionalTugUsedIn().trim().equalsIgnoreCase("YES")) {
							cellv.setCellValue("NO");
						} else {
							cellv.setCellValue(bean.getAdditionalTugUsedIn().trim());
						}
					}

					// END
					
					// ADDED BY MOHAMED FOR PORT BHBAH (PORT TARIFF UPDATE Request -BHBAH,EGSOK,OMSLL - TT2500110)

					if (bean.getPortCode().trim().equalsIgnoreCase("BHBAH")) {

						Row row11 = excelSheet.getRow((short) 4);
						
						cellv = row11.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("PILOT ON BOARD");

						cellv = row11.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getPilotOnBoard());
						
						Row row12 = excelSheet.getRow((short) 5);

						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("PILOT AWAY/FWE");

						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getPilotAway());

					}

					// END
					
					// ADDED BY SUNDAR FOR ESALG PORT (PORT TARIFF UPDATE_MINIMUM MOVES PER GANG_ ESALG)

					if (bean.getPortCode().trim().equalsIgnoreCase("ESALG")) {

						Row row11 = excelSheet.getRow((short) 4);
						
						int totalMovesCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_MOVES,
								new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

						cellv = row11.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("TOTAL MOVES");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						bean.setTotalMovesCount(totalMovesCount);
						cellv.setCellValue(totalMovesCount);

					}
					
					// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)

					if (bean.getPortCode().equalsIgnoreCase("EGSUZ")) {

						Row row11 = excelSheet.getRow((short) 4);
						Row row12 = excelSheet.getRow((short) 5);
						
						cellv = row11.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("SOUTH BOND VESSEL");

						cellv = row11.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						if (!bean.getSouthBondVessel().trim().equalsIgnoreCase("YES")) {
							cellv.setCellValue("NO");
						} else {
							cellv.setCellValue(bean.getSouthBondVessel().trim());
						}
						
						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NORTH BOND VESSEL");

						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						if (!bean.getNorthBondVessel().trim().equalsIgnoreCase("YES")) {
							cellv.setCellValue("NO");
						} else {
							cellv.setCellValue(bean.getNorthBondVessel().trim());
						}
						
					}
					
					// ADDED BY JAWAHIR FOR EGYPT PORTS (TT2500064)
					
					if (Arrays.asList("EGALI","EGALY","EGDAM","EGEDI","EGEDK","EGPSD","EGPSE").contains(bean.getPortCode())) {
						Row row11 = excelSheet.getRow((short) 6);
						cellv = row11.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("BERTH TO BERTH SHIFTING");

						cellv = row11.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						if (!bean.getBerthToBerthShifting().trim().equalsIgnoreCase("YES")) {
							cellv.setCellValue("NO");
						} else {
							cellv.setCellValue(bean.getBerthToBerthShifting().trim());
						}
					}

					// END
					
					// ADDED BY SUNDAR FOR PORT CNTAO (Port tariff - CNTAO)

//					if (bean.getPortCode().equalsIgnoreCase("CNTAO")) {
//
//						Row row11 = excelSheet.getRow((short) 4);
//						cellv = row11.createCell((short) 5);
//
//						cellv.setCellStyle(my_stylehead);
//						cellv.setCellValue("NO OF CONTAINER");
//
//						cellv = row11.createCell((short) 6);
//
//						int cntaoContainerCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_CNTAO_CONTAINERS_COUNT,
//								new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);
//
//						cellv.setCellStyle(my_style2);
//						cellv.setCellValue(cntaoContainerCount);
//					}

					// END
			
			List listDetails = new ArrayList();
			if (bean.getPortCode().trim().equals("KWSAA") || bean.getPortCode().trim().equals("KWSWK") || bean.getPortCode().trim().equals("KWKWI")) {
				
				
				listDetails = objPortTariffDetailExcelDAO.getSHBSHKPorttariff(bean, map);
			} else if (bean.getPortCode().trim().equals("OMSOH")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getSOHARPorttariff(bean, map);
			} else if (bean.getPortCode().trim().equals("UQR") || bean.getPortCode().trim().equals("IQBGT") || bean.getPortCode().trim().equals("IQUQC") || bean.getPortCode().trim().equals("IQSS")
					|| bean.getPortCode().trim().equals("IQSK") || bean.getPortCode().trim().equals("IQSJ") || bean.getPortCode().trim().equals("IQSG")
					|| bean.getPortCode().trim().equals("IQKAZ") || bean.getPortCode().trim().equals("ICT") || bean.getPortCode().trim().equals("IQSP") || bean.getPortCode().trim().equals("BMT")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getUQRIQSKPorttariff(bean, map, false);

			} else if (bean.getPortCode().trim().equals("SAGT") || bean.getPortCode().trim().equals("JCT") || bean.getPortCode().trim().equals("CICT")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getCMBPorttariff(bean, map);
			} else {
				listDetails = objPortTariffDetailExcelDAO.getNewPorttariffNew(bean, map, false);
			}

			String ServiceCalculation = "0";
			String TotalCalculation = "0";
			String rebatecost = "0";
			String ServiceCalculationUSD = "0";
			String TotalCalculationUSD = "0";
			String KHFTotalCalculation = "0";
			String KHFTotalCalculationUSD = "0";
			String Servicerebate = "0";
			String Servicerebatehatch = "0";
			
			String hatchgearcharges = "0";

			// record = record + 2;
			record++;
//			setExcelHeader(excelSheet, my_style1, record++, bean.getRebate());
			
			
		

			
			PortTariffDetailsBean r = new PortTariffDetailsBean();
			
			r.setPortCode(bean.getPortCode());
			
			// ADDED BY SUNDAR FOR PORT TARIFF SEGGRAGATION
			
			List listDetailsPortExpenses = new ArrayList();
			List listDetailsTerminalExpenses = new ArrayList();
			List listDetailsOtherExpenses = new ArrayList();
			int portExpenses = 0, terminalExpenses = 0, otherExpenses = 0;

			for (int i = 0; i < listDetails.size(); i++) {

				List details = (List) listDetails.get(i);

				int lastIndex = details.size() - 1;

				if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("PORT EXPENSES")) {

					listDetailsPortExpenses.add(details);

				} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("TERMINAL/CONTAINER")) {

					listDetailsTerminalExpenses.add(details);

				} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("OTHER EXPENSES")) {

					listDetailsOtherExpenses.add(details);

				}

			}

			for (int i = 0; i < listDetailsPortExpenses.size(); i++) {

				if (portExpenses == 0) {
					setExcelHeaderPortExpenses(excelSheet, my_style1, record++, bean.getRebate());
					portExpenses = 1;
				}

				PortTariffBean approveSave = new PortTariffBean();

				approveSave.setPort(bean.getPortCode());
				approveSave.setPortSeq(Integer.parseInt(bean.getPortseq()));
				approveSave.setVoyage(bean.getVoyageCode());

				String tempChargetype = "";
				Double tempexchange = 0.0;
				Double chargeAmt = 0.0;
				Double chargeAmttc = 0.0;
				boolean taxflag = false;

				List details = (List) listDetailsPortExpenses.get(i);
				for (int j = 1; j < details.size() - 5; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					// chargetype
					if (String.valueOf(lsubdetails.get(0)) != null
							&& String.valueOf(lsubdetails.get(0)) != "") {
						approveSave.setChargetype1(String.valueOf(lsubdetails.get(0)));

						tempChargetype = String.valueOf(lsubdetails.get(0));

					} else {

						approveSave.setChargetype1(tempChargetype);

					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					if (String.valueOf(lsubdetails.get(3)) != null
							&& String.valueOf(lsubdetails.get(3)) != "") {
						approveSave.setExchange(
								Double.parseDouble(String.valueOf(details.get(details.size() - 4))));

						tempexchange = Double.parseDouble(String.valueOf(details.get(details.size() - 4)));

					} else {

						approveSave.setExchange(tempexchange);

					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					/*
					 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase ("CONSOLIDATED MARINE CHARGE"))){
					 * if(bean.getNOHRS() > 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test");
					 * System.out.println(String.valueOf (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() +
					 * ",0)"); } } }
					 */
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;
							taxflag = true;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("PILOTAGE-BERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(
										PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(
										PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula(
										"round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					// tc amount

					String valtc = evaluator.evaluateInCell(cell1).toString();
					System.out.println("value:----" + valtc);
					if (valtc != null && valtc != "") {
						approveSave.setPortTypeAmtTc(Double.parseDouble(valtc));
						chargeAmttc = Double.parseDouble(valtc);
					} else {
						approveSave.setPortTypeAmtTc(chargeAmttc);
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						/*
						 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals ("-")) {
						 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record + ",0)");
						 * cell1.setCellFormula("round(G" + record + "/F" + record + ",0)"); }
						 * 
						 * } }
						 */
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");

								// approveSave.setPortTypeAmt(String.valueOf(lsubdetails.get(0)));

							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					String val22 = evaluator.evaluateInCell(cell1).toString();

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim()
									.equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}

						String valtcRebat = evaluator.evaluateInCell(cell1).toString();
						System.out.println("value:----" + valtcRebat);
						if (valtcRebat != null && valtcRebat != "") {
							approveSave.setPortTypeAmtTc(Double.parseDouble(valtcRebat));
							chargeAmttc = Double.parseDouble(valtcRebat);
						} else {
							approveSave.setPortTypeAmtTc(chargeAmttc);
						}

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim()
									.equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula(
										"IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							/*
							 * if (!bean.getPortCode().equals("INKAT")) { cell1.setCellFormula("IF(H" +
							 * record + "=\"\",0,ROUND(H" + record + "*1,2)) "); } else {
							 * cell1.setCellFormula("ROUND(0,0)"); }
							 */

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}

						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}

					String val1 = evaluator.evaluateInCell(cell1).toString();
					System.out.println("value:----" + val1);
					if (val22 != null && val22 != "") {
						approveSave.setPortTypeAmt(Double.parseDouble(val1));
						chargeAmt = Double.parseDouble(val1);

						System.out.println("if:---- Port Cot" + chargeAmt);
					} else {
						approveSave.setPortTypeAmt(chargeAmt);
						System.out.println("else:---- Port Cot" + chargeAmt);
					}

				}

				if (taxflag) {
					double tax = approveSave.getPortTypeAmt() * (bean.getServiceTax() / 100);
					approveSave.setTax(tax);
				} else {

					approveSave.setTax(0);
				}

				approvelist.add(approveSave);

			}

			for (int i = 0; i < listDetailsTerminalExpenses.size(); i++) {

				if (terminalExpenses == 0) {
					setExcelHeaderTerminalExpenses(excelSheet, my_style1, record++, bean.getRebate());
					terminalExpenses = 1;
				}

				PortTariffBean approveSave = new PortTariffBean();

				approveSave.setPort(bean.getPortCode());
				approveSave.setPortSeq(Integer.parseInt(bean.getPortseq()));
				approveSave.setVoyage(bean.getVoyageCode());

				String tempChargetype = "";
				Double tempexchange = 0.0;
				Double chargeAmt = 0.0;
				Double chargeAmttc = 0.0;
				boolean taxflag = false;

				List details = (List) listDetailsTerminalExpenses.get(i);
				for (int j = 1; j < details.size() - 5; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					// chargetype
					if (String.valueOf(lsubdetails.get(0)) != null
							&& String.valueOf(lsubdetails.get(0)) != "") {
						approveSave.setChargetype1(String.valueOf(lsubdetails.get(0)));

						tempChargetype = String.valueOf(lsubdetails.get(0));

					} else {

						approveSave.setChargetype1(tempChargetype);

					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					if (String.valueOf(lsubdetails.get(3)) != null
							&& String.valueOf(lsubdetails.get(3)) != "") {
						approveSave.setExchange(
								Double.parseDouble(String.valueOf(details.get(details.size() - 4))));

						tempexchange = Double.parseDouble(String.valueOf(details.get(details.size() - 4)));

					} else {

						approveSave.setExchange(tempexchange);

					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					/*
					 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase ("CONSOLIDATED MARINE CHARGE"))){
					 * if(bean.getNOHRS() > 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test");
					 * System.out.println(String.valueOf (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() +
					 * ",0)"); } } }
					 */
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;
							taxflag = true;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("PILOTAGE-BERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(
										PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(
										PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula(
										"round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					// tc amount

					String valtc = evaluator.evaluateInCell(cell1).toString();
					System.out.println("value:----" + valtc);
					if (valtc != null && valtc != "") {
						approveSave.setPortTypeAmtTc(Double.parseDouble(valtc));
						chargeAmttc = Double.parseDouble(valtc);
					} else {
						approveSave.setPortTypeAmtTc(chargeAmttc);
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						/*
						 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals ("-")) {
						 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record + ",0)");
						 * cell1.setCellFormula("round(G" + record + "/F" + record + ",0)"); }
						 * 
						 * } }
						 */
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");

								// approveSave.setPortTypeAmt(String.valueOf(lsubdetails.get(0)));

							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					String val22 = evaluator.evaluateInCell(cell1).toString();

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim()
									.equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}

						String valtcRebat = evaluator.evaluateInCell(cell1).toString();
						System.out.println("value:----" + valtcRebat);
						if (valtcRebat != null && valtcRebat != "") {
							approveSave.setPortTypeAmtTc(Double.parseDouble(valtcRebat));
							chargeAmttc = Double.parseDouble(valtcRebat);
						} else {
							approveSave.setPortTypeAmtTc(chargeAmttc);
						}

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim()
									.equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula(
										"IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							/*
							 * if (!bean.getPortCode().equals("INKAT")) { cell1.setCellFormula("IF(H" +
							 * record + "=\"\",0,ROUND(H" + record + "*1,2)) "); } else {
							 * cell1.setCellFormula("ROUND(0,0)"); }
							 */

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}

						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}

					String val1 = evaluator.evaluateInCell(cell1).toString();
					System.out.println("value:----" + val1);
					if (val22 != null && val22 != "") {
						approveSave.setPortTypeAmt(Double.parseDouble(val1));
						chargeAmt = Double.parseDouble(val1);

						System.out.println("if:---- Port Cot" + chargeAmt);
					} else {
						approveSave.setPortTypeAmt(chargeAmt);
						System.out.println("else:---- Port Cot" + chargeAmt);
					}

				}

				if (taxflag) {
					double tax = approveSave.getPortTypeAmt() * (bean.getServiceTax() / 100);
					approveSave.setTax(tax);
				} else {

					approveSave.setTax(0);
				}

				approvelist.add(approveSave);

			}

			for (int i = 0; i < listDetailsOtherExpenses.size(); i++) {

				if (otherExpenses == 0) {
					setExcelHeaderOtherExpenses(excelSheet, my_style1, record++, bean.getRebate());
					otherExpenses = 1;
				}

				PortTariffBean approveSave = new PortTariffBean();

				approveSave.setPort(bean.getPortCode());
				approveSave.setPortSeq(Integer.parseInt(bean.getPortseq()));
				approveSave.setVoyage(bean.getVoyageCode());

				String tempChargetype = "";
				Double tempexchange = 0.0;
				Double chargeAmt = 0.0;
				Double chargeAmttc = 0.0;
				boolean taxflag = false;

				List details = (List) listDetailsOtherExpenses.get(i);
				for (int j = 1; j < details.size() - 5; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					// chargetype
					if (String.valueOf(lsubdetails.get(0)) != null
							&& String.valueOf(lsubdetails.get(0)) != "") {
						approveSave.setChargetype1(String.valueOf(lsubdetails.get(0)));

						tempChargetype = String.valueOf(lsubdetails.get(0));

					} else {

						approveSave.setChargetype1(tempChargetype);

					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					if (String.valueOf(lsubdetails.get(3)) != null
							&& String.valueOf(lsubdetails.get(3)) != "") {
						approveSave.setExchange(
								Double.parseDouble(String.valueOf(details.get(details.size() - 4))));

						tempexchange = Double.parseDouble(String.valueOf(details.get(details.size() - 4)));

					} else {

						approveSave.setExchange(tempexchange);

					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					/*
					 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase ("CONSOLIDATED MARINE CHARGE"))){
					 * if(bean.getNOHRS() > 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test");
					 * System.out.println(String.valueOf (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() +
					 * ",0)"); } } }
					 */
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;
							taxflag = true;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("PILOTAGE-BERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(
										PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(
										PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula(
										"round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					// tc amount

					String valtc = evaluator.evaluateInCell(cell1).toString();
					System.out.println("value:----" + valtc);
					if (valtc != null && valtc != "") {
						approveSave.setPortTypeAmtTc(Double.parseDouble(valtc));
						chargeAmttc = Double.parseDouble(valtc);
					} else {
						approveSave.setPortTypeAmtTc(chargeAmttc);
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						/*
						 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals ("-")) {
						 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record + ",0)");
						 * cell1.setCellFormula("round(G" + record + "/F" + record + ",0)"); }
						 * 
						 * } }
						 */
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");

								// approveSave.setPortTypeAmt(String.valueOf(lsubdetails.get(0)));

							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					String val22 = evaluator.evaluateInCell(cell1).toString();

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim()
									.equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}

						String valtcRebat = evaluator.evaluateInCell(cell1).toString();
						System.out.println("value:----" + valtcRebat);
						if (valtcRebat != null && valtcRebat != "") {
							approveSave.setPortTypeAmtTc(Double.parseDouble(valtcRebat));
							chargeAmttc = Double.parseDouble(valtcRebat);
						} else {
							approveSave.setPortTypeAmtTc(chargeAmttc);
						}

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim()
									.equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula(
										"IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							/*
							 * if (!bean.getPortCode().equals("INKAT")) { cell1.setCellFormula("IF(H" +
							 * record + "=\"\",0,ROUND(H" + record + "*1,2)) "); } else {
							 * cell1.setCellFormula("ROUND(0,0)"); }
							 */

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}

						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}

					String val1 = evaluator.evaluateInCell(cell1).toString();
					System.out.println("value:----" + val1);
					if (val22 != null && val22 != "") {
						approveSave.setPortTypeAmt(Double.parseDouble(val1));
						chargeAmt = Double.parseDouble(val1);

						System.out.println("if:---- Port Cot" + chargeAmt);
					} else {
						approveSave.setPortTypeAmt(chargeAmt);
						System.out.println("else:---- Port Cot" + chargeAmt);
					}

				}

				if (taxflag) {
					double tax = approveSave.getPortTypeAmt() * (bean.getServiceTax() / 100);
					approveSave.setTax(tax);
				} else {

					approveSave.setTax(0);
				}

				approvelist.add(approveSave);

			}
			
			/*for (int i = 0; i < listDetails.size(); i++) {
				
				
				PortTariffBean approveSave = new PortTariffBean();

				//USD, [HATCH COVER CHARGES, 45.05000, , 45.05000 * (E8), 810.9, Y, null], , 1.0, flat, ]
				
				approveSave.setPort(bean.getPortCode());
				approveSave.setPortSeq(Integer.parseInt(bean.getPortseq()));
				approveSave.setVoyage(bean.getVoyageCode());

				
			    String tempChargetype="";
			    Double tempexchange=0.0;
			    Double chargeAmt=0.0;
			    Double chargeAmttc=0.0;
			    boolean taxflag=false;
			    
				List details = (List) listDetails.get(i);

				for (int j = 1; j < details.size() - 4; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));
					
					// chargetype
					if(String.valueOf(lsubdetails.get(0))!=null && String.valueOf(lsubdetails.get(0))!="")
					{
					approveSave.setChargetype1(String.valueOf(lsubdetails.get(0)));
					
					tempChargetype=String.valueOf(lsubdetails.get(0));
			
					}else{
						
				     approveSave.setChargetype1(tempChargetype);	
						
					}
					
					

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 3)));
					}
					

					if(String.valueOf(lsubdetails.get(3))!=null && String.valueOf(lsubdetails.get(3))!="")
					{
					approveSave.setExchange(Double.parseDouble(String.valueOf(details.get(details.size() - 3))));
					
					tempexchange=Double.parseDouble(String.valueOf(details.get(details.size() - 3)));
			
					}else{
						
				     approveSave.setExchange(tempexchange);	
						
					}
                     
                     

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					
					 * if(bean.getPortCode().equals("OMSLL") &&
					 * (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase
					 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() >
					 * 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else {
					 * System.out.println("test");
					 * System.out.println(String.valueOf
					 * (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" +
					 * String.valueOf(lsubdetails.get(3)).trim() + ",0)"); } } }
					 
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;
							taxflag=true;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") )
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;
						
						
						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-BERTHING"))) {


							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode()+" :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round(" + convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
								
								
								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5); 
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);
						     
							}
							
							
						}
						
						

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {


							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode()+" :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round(" + convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
								
								
								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5); 
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);
						     
							}
							
							
						}
						

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode()+" :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round(" + convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}
					
					
					//tc amount
					
					 String valtc = evaluator.evaluateInCell(cell1).toString();
		               System.out.println("value:----"+valtc);
		               if(valtc!=null && valtc!=""){
	                   approveSave.setPortTypeAmtTc(Double.parseDouble(valtc));
	                   chargeAmttc=Double.parseDouble(valtc);
		               }
		               else{
						     approveSave.setPortTypeAmtTc(chargeAmttc);	
						 }
		               
				

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") )
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						
						 * if(bean.getPortCode().equals("OMSLL") &&
						 * (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS()
						 * > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals
						 * ("-")) { cell1.setCellFormula("round(0,0)"); } else {
						 * System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record
						 * + ",0)"); cell1.setCellFormula("round(G" + record +
						 * "/F" + record + ",0)"); }
						 * 
						 * } }
						 
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4") || bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
								
								//approveSave.setPortTypeAmt(String.valueOf(lsubdetails.get(0)));

							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}
					
					   String val22 = evaluator.evaluateInCell(cell1).toString();

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*" + (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						
						
						 String valtcRebat = evaluator.evaluateInCell(cell1).toString();
			               System.out.println("value:----"+valtcRebat);
			               if(valtcRebat!=null && valtcRebat!=""){
		                   approveSave.setPortTypeAmtTc(Double.parseDouble(valtcRebat));
		                   chargeAmttc=Double.parseDouble(valtcRebat);
			               }
			               else{
							     approveSave.setPortTypeAmtTc(chargeAmttc);	
							 }
						
						
						
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*" + bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record +"=\"\",0,ROUND(H" + record +"*1,2)) ");

							if (!bean.getPortCode().equals("INKAT")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");
							} else {
								cell1.setCellFormula("ROUND(0,0)");
							}

							if(String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}
						
						
						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}
					
	               String val1 = evaluator.evaluateInCell(cell1).toString();
	               System.out.println("value:----"+val1);
	               if(val22!=null && val22!=""){
                   approveSave.setPortTypeAmt(Double.parseDouble(val1));
                   chargeAmt=Double.parseDouble(val1);
                   
                   System.out.println("if:---- Port Cot"+chargeAmt);
	               }
	               else{
					     approveSave.setPortTypeAmt(chargeAmt);	
					     System.out.println("else:---- Port Cot"+chargeAmt);
					 }
	               
				}
				if(taxflag){
				double tax=approveSave.getPortTypeAmt()*(bean.getServiceTax()/100);
				approveSave.setTax(tax);
				}else{
					
					approveSave.setTax(0);	
				}
				
				approvelist.add(approveSave);

			}*/

			Row row2 = excelSheet.createRow((short) record++);
			sno = 1;

			Cell cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue(String.valueOf("GST"));

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			String GSTlocal = "";
			String GST = "";
			HSSFFormulaEvaluator formulaEval = workbook.getCreationHelper().createFormulaEvaluator();

			if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",0)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else {
				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			}

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {
				String setdata = "G" + record + "/" + 3.67;
				cell1.setCellFormula("round(" + setdata + ",0)");
				GST = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				String setdata = "G" + record + "/" + 3.75;
				cell1.setCellFormula("round(" + setdata + ",2)");
				GST = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				GST = formulaEval.evaluate(cell1).formatAsString();
			} else {*/
				cell1.setCellFormula("round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				GST = formulaEval.evaluate(cell1).formatAsString();

		/*	}*/
			System.out.println("GST" + GST);
			System.out.println("GSTlocal" + GSTlocal);
			bean.setGST(Double.valueOf(GST));
			bean.setGSTlocal(Double.valueOf(GSTlocal));
			if (bean.getRebate() != 0) {

				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula("IF(H" + record + "=\"\",0,round((" + Servicerebate + ")*" + bean.getServiceTax() + "/" + 100 + ",2)) ");

				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula("round((" + hatchgearcharges + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				Servicerebatehatch = Servicerebatehatch + "+J" + record;

				rebatecost = rebatecost + "+I" + record;

			}
			TotalCalculation = TotalCalculation + "+G" + record;
			TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

			Row row3 = excelSheet.createRow((short) record++);
			sno = 1;

			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue(String.valueOf("TOTAL"));

			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

				cell1.setCellFormula("round(" + TotalCalculation + ",0)");

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") ) {

				 Date arrival= convertStringToDate(bean.getArrivalDate());
				 Date conditionalDate = convertStringToDate("01/01/2019");
				 
				 if( arrival.after(conditionalDate) || arrival.equals(conditionalDate)){
					 cell1.setCellFormula("round(" + TotalCalculation + ",2)");
				 }else if (arrival.before(conditionalDate)){
					 cell1.setCellFormula("round(IF((" + TotalCalculation + ")<11100," + (TotalCalculation) + "," + (11100 + "+" + KHFTotalCalculation) + "),2)");
				 }
				
				
			} else {
				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			}

			// bean.setTotal(Double.parseDouble(evaluator.evaluateInCell(cell1).toString()));
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {
				String data = "G" + record + "/" + 3.67;
				cell1.setCellFormula("round(" + data + ",0)");

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				String data = "G" + record + "/" + 3.75;
				cell1.setCellFormula("round(" + data + ",2)");

			} else if (bean.getPortCode().equals("OMSOH")) {
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",0)");

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",2)");

			} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") ) {
				double val = 11100 / 3.67;
				cell1.setCellFormula("round(G" + record + "/" + 3.67 + ",2)");
			} else {*/
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",2)");

			/*}*/

			if (bean.getRebate() != 0) {

				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style4);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula(rebatecost);

				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style4);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula(Servicerebatehatch);

			}

			// bean.setTotalUsd(Double.parseDouble(evaluator.evaluateInCell(cell1).toString()));

			objlist.add(bean);
			
		}
		}
		
	//	writeExcel(workbook, path, voyage);
		
	/*	PortTariffDetailExcelDAOImpl.jeacall2=false;
		PortTariffDetailExcelDAOImpl.jeacall3=false;*/
		    double temp=0;
		    double minus10=0;
		    double plus10=0;
		  
		    for(PortTariffBean  obj:approvelist){
			
		    	temp=temp+obj.getPortTypeAmt()+obj.getTax();
	
				}
		    
		    minus10=amount-10;
		    plus10=amount+10;
		   if(minus10<temp && plus10>temp){
			   check=true;
		   }else{
			   
			   check=false;
			   
		   }
		
		    if(check){
		    	
		       objPortTariffDetailExcelDAO.savePortTariffDetails(approvelist);
		 
		    }
		    
		}catch(Exception e){
			e.printStackTrace();
			
		}
		

     return check;
		
	}
	
	@Override
	public List<PortTariffBean> portTariffExcelExportCorrected(String path, String voyage, String vessel, List<PortTariffDetailsBean> objlist,Integer portSeq) throws CustomException {
		List<PortTariffBean> approvelist = new ArrayList<>();	
		List<String> costtype = new ArrayList<>();
		// Blank workbook
		try
		{
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		HSSFWorkbook workbook = new HSSFWorkbook();
		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.MAROON.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.YELLOW.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		HSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_CENTER);
		my_style1.setFillForegroundColor(HSSFColor.AQUA.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style1.setWrapText(true);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		HSSFCellStyle my_stylehead = workbook.createCellStyle();
		my_stylehead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_stylehead.setAlignment(my_style.ALIGN_CENTER);
		my_stylehead.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_stylehead.setFillPattern(my_style.SOLID_FOREGROUND);
		my_stylehead.setWrapText(true);
		Font fonthea = workbook.createFont();
		fonthea.setFontHeight((short) 200);
		fonthea.setFontName("Arial");
		fonthea.setColor(HSSFColor.BLACK.index);
		fonthea.setBoldweight(Font.BOLDWEIGHT_BOLD);
		fonthea.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		HSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style2.setWrapText(true);

		HSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style3.setWrapText(true);

		HSSFCellStyle my_style4 = workbook.createCellStyle();
		my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style4.setAlignment(my_style.ALIGN_CENTER);
		my_style4.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style4.setWrapText(true);

		HSSFCellStyle my_style5 = workbook.createCellStyle();
		my_style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style5.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style5.setAlignment(my_style.ALIGN_CENTER);
		my_style5.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style5.setWrapText(true);
		
		// ADDED BY SUNDAR FOR EGYPT PORTS (PORT TARIFF UPDATE AT EGALI AND EGEDK) -- (PORT TARIFF NEW Request - UQR - TT2500024)
		
			int countAudit = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EGYPT_PORT_COUNT, Integer.class,
					voyage.trim());

			if (countAudit > 0) {
				refreshPortTariff(ConfigurationProps.exportFilesPath, voyage, vessel, objlist, true);
				String userId = "M001";
				jdbcTemplate.update(PortTariffDetailsQueryUtil.DELETE_TARIFF_VESSEL, new Object[] { vessel, voyage });
				int i = 0;
				for (PortTariffDetailsBean bean : objlist) {
					String tariffcode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.TARIFF_CODE,
							String.class);
					tariffcode = tariffcode + i;
					if ("RITA-0003".equalsIgnoreCase(voyage) && "AEJE1".equalsIgnoreCase(bean.getPortCode())
							&& "1".equalsIgnoreCase(bean.getPortseq().trim())) {
						bean.setTotalUsd(7176);
					}
					if ("CHAR-0003".equalsIgnoreCase(voyage) && "INCOK".equalsIgnoreCase(bean.getPortCode())
							&& "8".equalsIgnoreCase(bean.getPortseq().trim())) {
					} else if ("NVER-0002".equalsIgnoreCase(voyage) && "INCOK".equalsIgnoreCase(bean.getPortCode())
							&& "5".equalsIgnoreCase(bean.getPortseq().trim())) {
					} else {
						jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_TARIFF_HDR,
								new Object[] { tariffcode, bean.getPortCode(), bean.getVesselCode(),
										bean.getVoyageCode(), Integer.parseInt(bean.getPortseq().trim()),
										bean.getExchangeRate(), bean.getTotal(), bean.getTotalUsd(),
										bean.getArrivalDate(), bean.getDepartureDate(), bean.getBerthedDate(),
										bean.getGRT(), bean.getNRT(), bean.getLOA(), bean.getNOMOVES(),
										bean.getHATCHCOVER(), bean.getTugBerthNo(), bean.getTugUnberthNo(),
										bean.getTugHrsBerth(), bean.getTugHrsUnberth(), bean.getLOADTONS(),
										bean.getDISTONS(), bean.getGEARBOX(), bean.getNOHRS(), userId });
						i++;
					}
				}
				objlist = new ArrayList<>();
			}
				
		// END

		//List<PortTariffDetailsBean> list = objPortTariffDetailExcelDAO.getPortDetailsApprove(vessel, voyage,portSeq);
		String manaulCalcParam="";
		List<PortTariffDetailsBean> list = objPortTariffDetailExcelDAO.getPortDetails(vessel, voyage,  manaulCalcParam);
		
		for (PortTariffDetailsBean bean : list) {
			if(Integer.parseInt(bean.getPortseq())==portSeq){
			int record = 3, sno = 1;
			HSSFSheet excelSheet = workbook.createSheet(bean.getPortseq() + "-" + bean.getPortCode());
			FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
			excelSheet.setColumnWidth(0, 1000);
			excelSheet.setColumnWidth(1, 7500);
			excelSheet.setColumnWidth(2, 7500);
			excelSheet.setColumnWidth(3, 5500);
			excelSheet.setColumnWidth(4, 5500);
			excelSheet.setColumnWidth(5, 5500);
			excelSheet.setColumnWidth(6, 5500);
			Row row = excelSheet.createRow((short) 0);

			excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
																// (0-based)
					1, 0, 9));
			Cell cell = row.createCell((short) 0);
			cell.setCellValue(bean.getPortCode());
			cell.setCellStyle(my_style);

			String slabdda = objPortTariffDetailExcelDAO.getExcelHeading(bean),
					slabdda1 = "TUGINHRS,TUGOUTHRS,PILOTAGEHRS,", slabda ="",slabdda_DJJIB="NODAY,PILOTAGEHRS,TUGHRS,",JED="GEARBOX40,";
					
					if("PSA".equalsIgnoreCase(bean.getPortCode())){
						slabda = slabdda1.concat(slabdda);
					}
					else if("DJJIB".equalsIgnoreCase(bean.getPortCode())){
						slabda = slabdda_DJJIB.concat(slabdda);
					}
					else if("SARGT".equalsIgnoreCase(bean.getPortCode())||"SASCT".equalsIgnoreCase(bean.getPortCode())||"SAJED".equalsIgnoreCase(bean.getPortCode())
				    ||"NCT".equalsIgnoreCase(bean.getPortCode())){
						slabda = JED.concat(slabdda);
					}
					else
						slabda = "".concat(slabdda);
					
					String slab[] = slabda.split(",");
					
					HashSet lhm = new HashSet();
					for (int i = 0; i < slab.length; i++) {
						if (slab[i] != null && !slab[i].isEmpty()) {
							lhm.add(slab[i]);
						}

					}

			Row rowv = excelSheet.createRow((short) record++);
			Cell cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("VESSEL");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(vessel);

			cellv = rowv.createCell((short) 3);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("VOYAGE");

			cellv = rowv.createCell((short) 4);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(voyage);

			rowv = excelSheet.createRow((short) record++);
			cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("ARRIVAL");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getArrivalDate());

			cellv = rowv.createCell((short) 3);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("BERTHED ON");

			cellv = rowv.createCell((short) 4);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getBerthedDate());

			rowv = excelSheet.createRow((short) record++);
			cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("SAILED ON");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getDepartureDate());

			if (bean.getPortCode().equalsIgnoreCase("OMSLL")) {

				cellv = rowv.createCell((short) 3);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF HRS");

				cellv = rowv.createCell((short) 4);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNOHRS());
			}
			
			
			
			Row row1 = excelSheet.createRow((short) record++);
			HashMap map = new HashMap();
			for (Object temp : lhm) {
				if (!isNumeric(String.valueOf(temp))) {

					String data = "";
					if (sno > 4) {

						sno = 1;
						row1 = excelSheet.createRow((short) record++);
					}

					if (sno == 1) {
						data = "C";
					}
					if (sno == 3) {
						data = "E";
					}

					Cell cell1 = row1.createCell((short) sno++);

					cell1.setCellStyle(my_stylehead);
					cell1.setCellValue(String.valueOf(temp));

					Cell cell2 = row1.createCell((short) sno++);

					cell2.setCellStyle(my_style2);
					cell2.setCellValue(getSlabonvalues(bean, convertNullString(String.valueOf(temp)), bean.getPortCode()));

					map.put(convertNullString(String.valueOf(temp)), data + record);

				}

			}
			
			if (bean.getPortCode().equalsIgnoreCase("CNXMN")) {

				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT ON BOARD");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotOnBoard());
				
				Row row111 = excelSheet.getRow((short) 5);
				cellv = row111.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("POB SAILING");

				cellv = row111.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotSailing());
			}
			
					// ADDED BY SUNDAR FOR VESSEL AGE -- (Port tariff _ INIXY)

					if (bean.getPortCode().trim().equalsIgnoreCase("ADANI") || bean.getPortCode().trim().equalsIgnoreCase("INHZA")
							|| bean.getPortCode().trim().equalsIgnoreCase("IMICT") || bean.getPortCode().trim().equalsIgnoreCase("INKRI")
							|| bean.getPortCode().trim().equalsIgnoreCase("INKAT") || bean.getPortCode().trim().equalsIgnoreCase("INPAV")
							|| bean.getPortCode().trim().equalsIgnoreCase("INIXY")) {

						int nullOrEmptyCheck = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_YEAR_PLACE_BUILD_FOR_ADANI_INHZA_MICT_INKRI_INKAT_COUNT_CHECK,
								new Object[] { bean.getVesselCode() }, Integer.class);

						Row row11 = excelSheet.getRow((short) 4);

						if (nullOrEmptyCheck > 0) {

							String query1 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_YEAR_PLACE_BUILD_FOR_ADANI_INHZA_MICT_INKRI_INKAT,
									new Object[] { bean.getVesselCode() }, String.class);

							String currentYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.CURRENT_YEAR, new Object[] {}, String.class);

							int i = Integer.parseInt(query1);
							int j = Integer.parseInt(currentYear);
							int k = j - i;
							String vesselAge = Integer.toString(k);

							cellv = row11.createCell((short) 5);
							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("Vessel Age");

							cellv = row11.createCell((short) 6);

							cellv.setCellStyle(my_style2);
							bean.setYearPlace(vesselAge);
							cellv.setCellValue(k);

						} else {

							String nullVesselAge = "0";

							cellv = row11.createCell((short) 5);
							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("Vessel Age");

							cellv = row11.createCell((short) 6);

							cellv.setCellStyle(my_style2);
							bean.setYearPlace(nullVesselAge);
							cellv.setCellValue(nullVesselAge);

						}

					}

					// END
					
					// ADDED BY SUNDAR FOR DJJIB PORT (Port tariff - DJIBOUTI) -- (ANCHORAGE DUES FOR 4 DAYS AND MORE _ DJJIB PORT)

					if (bean.getPortCode().equalsIgnoreCase("DJJIB")) {
						
						SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
						Date dateDJJIBsailed = null;
						dateDJJIBsailed = sdf.parse(bean.getDepartureDate());
						Date dateDJJIB = sdf.parse("01/06/2023");

						Row row11 = excelSheet.getRow((short) 4);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("ANCHDAYS");

						cellv = row11.createCell((short) 6);
						cellv.setCellStyle(my_style2);

						double chargeonvalue = 0.0;

						chargeonvalue = findDay(bean.getArrivalDate(), bean.getArrivalDateAway());

						// ADDED BY SUNDAR FOR DJJIB PORT (Anchorage Charge - DJJIB)

//						if (dateDJJIBsailed.after(dateDJJIB) || dateDJJIBsailed.equals(dateDJJIB)) {
//
//							if (chargeonvalue <= 1) {
//
//								chargeonvalue = 2;
//
//							} else if (chargeonvalue > 1 && chargeonvalue <= 3) {
//
//								chargeonvalue = 4;
//
//							} else {
//
//								chargeonvalue = 2;
//
//							}
//
//							cellv.setCellValue(chargeonvalue);
//							bean.setANCHDAYS(chargeonvalue);
//
//						} else {

							cellv.setCellValue(chargeonvalue);
							bean.setANCHDAYS(chargeonvalue);

//						}
							
						Row row12 = excelSheet.getRow((short) 5);

						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("ARRIVED HARBOUR AWAY");

						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getArrivalDateAway());

					}

					// END
					
					// ADDED BY SUNDAR FOR PORT THLCH (Port tariff - THLCH _ PCC)

					if (bean.getPortCode().trim().equalsIgnoreCase("THLCH")) {
						
						int ftCountFor20 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_PCC_20_FT_COUNT,
								new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);

						int ftCountFor40 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_PCC_40_FT_COUNT,
								new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);

						Row row11 = excelSheet.getRow((short) 4);
						Row row12 = excelSheet.getRow((short) 5);
						Row row13 = excelSheet.getRow((short) 6);
						Row row14 = excelSheet.getRow((short) 7);

						cellv = row11.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NO OF CONTAINER PCC 20 FT");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						bean.setFtCountFor20(ftCountFor20);
						cellv.setCellValue(ftCountFor20);

						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NO OF CONTAINER PCC 40 FT");

						cellv = row12.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						bean.setFtCountFor40(ftCountFor40);
						cellv.setCellValue(ftCountFor40);
						
						cellv = row13.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("PILOT ON BOARD");

						cellv = row13.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getPilotOnBoard());
						
						cellv = row14.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("PILOT AWAY/FWE");

						cellv = row14.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getPilotAway());

					}

					// END
					
					// ADDED BY SUNDAR FOR JOAQJ PORT (M.V.Safeen 21.05.2023)

					if (bean.getPortCode().trim().equalsIgnoreCase("JOAQJ")) {
						
						Row row11 = excelSheet.getRow((short) 4);
						Row row12 = excelSheet.getRow((short) 5);
						
						int dayCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DAY_COUNT,
								new Object[] { bean.getVoyageCode(), bean.getPortseq() }, Integer.class);

						int nightCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_NIGHT_COUNT,
								new Object[] { bean.getVoyageCode(), bean.getPortseq() }, Integer.class);

						cellv = row11.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NUMBER OF DAYS");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						bean.setDayCount(dayCount);
						cellv.setCellValue(dayCount);

						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NUMBER OF NIGHTS");

						cellv = row12.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						bean.setNightCount(nightCount);
						cellv.setCellValue(nightCount);

					}

					// END
					
					// ADDED BY SUNDAR FOR TURKEY PORTS (DARDANELLES passage Use - Option in Departure Report -Turkey) && (Port tariff - TRGEM)

//					if (bean.getPortCode().equalsIgnoreCase("TRKMX") || 
//						bean.getPortCode().equalsIgnoreCase("TRDIL") || 
//						bean.getPortCode().equalsIgnoreCase("TRALI") || 
//						bean.getPortCode().equalsIgnoreCase("TRAMB") ||  
//						bean.getPortCode().equalsIgnoreCase("TRSOC") || 
//						bean.getPortCode().equalsIgnoreCase("TRGEM") || 
//						bean.getPortCode().equalsIgnoreCase("TRIZT")) {
//
//						Row row11 = excelSheet.getRow((short) 3);
//						cellv = row11.createCell((short) 5);
//
//						cellv.setCellStyle(my_stylehead);
//						cellv.setCellValue("DARDANELLES PASSAGE");
//
//						cellv = row11.createCell((short) 6);
//
//						cellv.setCellStyle(my_style2);
//						if (!bean.getDardanellesPassage().trim().equalsIgnoreCase("YES")) {
//							cellv.setCellValue("NO");
//						} else {
//							cellv.setCellValue(bean.getDardanellesPassage().trim());
//						}
//					}

					// END
					
					// ADDED BY SUNDAR FOR PSA PORT (PORT TARIFF AND DEPARTURE REPORT UPDATION_PSA_BMAR-REP1)

					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date datePSAsailed = null;
					datePSAsailed = sdf.parse(bean.getDepartureDate());
					Date datePSA = sdf.parse("01/05/2024");

					if (bean.getPortCode().equalsIgnoreCase("PSA") && (datePSAsailed.before(datePSA))) {

						Row row11 = excelSheet.getRow((short) 3);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("BUNKER ADJ. HOURS");

						cellv = row11.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getBunkerAdjHours().trim());
					}
					
					// ADDED BY SUNDAR FOR ITVDL PORT (Port Tariff update - ITVDL)

					if (bean.getPortCode().equalsIgnoreCase("ITVDL")) {

						Row row11 = excelSheet.getRow((short) 4);
						Row row12 = excelSheet.getRow((short) 5);

						cellv = row11.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("TUG SERVICE WITHOUT SHIP AID");

						cellv = row11.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						if (!bean.getTugServiceWithoutShipAid().trim().equalsIgnoreCase("YES")) {
							cellv.setCellValue("NO");
						} else {
							cellv.setCellValue(bean.getTugServiceWithoutShipAid().trim());
						}

						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("TUG PUSHING/MANOEUVRING");

						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						if (!bean.getTugPushing().trim().equalsIgnoreCase("YES")) {
							cellv.setCellValue("NO");
						} else {
							cellv.setCellValue(bean.getTugPushing().trim());
						}

					}

					// END
					
					// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT && (Port Tariff update - ESTPN) && (Port tariff - ESBST) -- (JEA _ Port Shifting charge)
					
					if (bean.getPortCode().equalsIgnoreCase("ESCSP") || bean.getPortCode().equalsIgnoreCase("ESBCN") || bean.getPortCode().equalsIgnoreCase("ESTPN") 
							|| bean.getPortCode().equalsIgnoreCase("ESBST") || bean.getPortCode().equalsIgnoreCase("AEJE1") || bean.getPortCode().equalsIgnoreCase("AEJE2")
							|| bean.getPortCode().equalsIgnoreCase("AEJE3") || bean.getPortCode().equalsIgnoreCase("AEJE4") || bean.getPortCode().equalsIgnoreCase("ESAPM")) {

							Row row11 = excelSheet.getRow((short) 4);
							cellv = row11.createCell((short) 5);

							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("SHIFTING");

							cellv = row11.createCell((short) 6);

							cellv.setCellStyle(my_style2);
							if (!bean.getShifting().trim().equalsIgnoreCase("YES")) {
								cellv.setCellValue("NO");
							} else {
								cellv.setCellValue(bean.getShifting().trim());
							}
							
						// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT (Port tariff - ESBCN / ESCSP)

						if (bean.getPortCode().equalsIgnoreCase("ESCSP") || bean.getPortCode().equalsIgnoreCase("ESBCN")) {

							Row row12 = excelSheet.getRow((short) 5);

							String queryForMonth = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_month, new Object[] { bean.getDepartureDate() }, String.class);

							String queryForYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_year, new Object[] { bean.getDepartureDate() }, String.class);

							String portCode = "%" + bean.getPortCode().trim() + "%";

							int daCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DA_COUNT,
									new Object[] { Integer.parseInt(queryForMonth), Integer.parseInt(queryForYear), portCode.trim() }, Integer.class);

							cellv = row12.createCell((short) 5);
							cellv.setCellStyle(my_stylehead);
							cellv.setCellValue("TOTAL DA COUNT");

							cellv = row12.createCell((short) 6);
							cellv.setCellStyle(my_style2);
							cellv.setCellValue(daCount);
							bean.setDaCount(String.valueOf(daCount));

						}

						// END
							
					}
					
					// END
					
					// ADDED BY SUNDAR FOR ESVGO PORT (Port Tariff - ESVGO)

					if (bean.getPortCode().equalsIgnoreCase("ESVGO")) {
						
						Row row12 = excelSheet.getRow((short) 4);

						String queryForMonth = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_month, new Object[] { bean.getDepartureDate() }, String.class);

						String queryForYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_year, new Object[] { bean.getDepartureDate() }, String.class);

						String portCode = "%" + bean.getPortCode().trim() + "%";

						int daCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DA_COUNT,
								new Object[] { Integer.parseInt(queryForMonth), Integer.parseInt(queryForYear), portCode.trim() }, Integer.class);

						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("TOTAL DA COUNT");

						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(daCount);
						bean.setDaCount(String.valueOf(daCount));
						
						// ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port) -- (PORT TARIFF NEW Request - ESVGO - TT2500027)
						
						double noOfHours = 0.0;
						double birthHrsAdd = 0.0;
						double birthHrsStable = 0.0;
						
						Date date1 = sdf.parse(bean.getDepartureDate());
						Date date2 = sdf.parse("01/01/2025");

						String birthHrs = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_FOR_ESVGO,
								new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, String.class);
						String birthHrsActual = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_ACTUAL_FOR_ESVGO,
								new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, String.class);
						if (birthHrs != null && !birthHrs.equalsIgnoreCase("")) {
							String ESVGOCOUNT = birthHrs.substring(birthHrs.lastIndexOf(".") + 1);
							int FinalCountForESVGO = Integer.parseInt(ESVGOCOUNT);
							if (FinalCountForESVGO > 0) {
								if (FinalCountForESVGO < 5) {
									birthHrsAdd = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_ADD_FOR_ESVGO,
											new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, Double.class);
									noOfHours = birthHrsAdd;
								} else {
									birthHrsStable = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_STABLE_FOR_ESVGO,
											new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, Double.class);
									noOfHours = birthHrsStable;
								}
							} else {
								noOfHours = Math.round(Double.parseDouble(birthHrsActual));
							}
						} else {
							noOfHours = Math.round(Double.parseDouble(birthHrsActual));
						}
						
						if(date1.after(date2) || date1.equals(date2)) {
							if(noOfHours > 15 & noOfHours < 24) {
								noOfHours = 15;
							}
						}
						
						Row row13 = excelSheet.getRow((short) 5);
						Row row14 = excelSheet.getRow((short) 6);
						Row row15 = excelSheet.getRow((short) 7);
						
						cellv = row13.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("FIRST LINE ASHORE");
						
						cellv = row13.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getFirstLineAshore());
						
						cellv = row14.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("LAST LINE ASHORE");
						
						cellv = row14.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getLastLineAshore());
						
						cellv = row15.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("NOHRS (HARBOUR DUES TAX)");
						
						cellv = row15.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(noOfHours);
						
						// END

					}

					// END
			
			List listDetails = new ArrayList();
			if (bean.getPortCode().trim().equals("KWSAA") || bean.getPortCode().trim().equals("KWSWK") || bean.getPortCode().trim().equals("KWKWI")) {
				
				
				listDetails = objPortTariffDetailExcelDAO.getSHBSHKPorttariff(bean, map);
			} else if (bean.getPortCode().trim().equals("OMSOH")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getSOHARPorttariff(bean, map);
			} else if (bean.getPortCode().trim().equals("UQR") || bean.getPortCode().trim().equals("IQBGT") || bean.getPortCode().trim().equals("IQUQC") || bean.getPortCode().trim().equals("IQSS")
					|| bean.getPortCode().trim().equals("IQSK") || bean.getPortCode().trim().equals("IQSJ") || bean.getPortCode().trim().equals("IQSG")
					|| bean.getPortCode().trim().equals("IQKAZ") || bean.getPortCode().trim().equals("ICT") || bean.getPortCode().trim().equals("IQSP") || bean.getPortCode().trim().equals("BMT")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getUQRIQSKPorttariff(bean, map, false);

			} else if (bean.getPortCode().trim().equals("SAGT") || bean.getPortCode().trim().equals("JCT") || bean.getPortCode().trim().equals("CICT")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getCMBPorttariff(bean, map);
			} else {
				listDetails = objPortTariffDetailExcelDAO.getNewPorttariffNew(bean, map, false);
			}

			String ServiceCalculation = "0";
			String TotalCalculation = "0";
			String rebatecost = "0";
			String ServiceCalculationUSD = "0";
			String TotalCalculationUSD = "0";
			String KHFTotalCalculation = "0";
			String KHFTotalCalculationUSD = "0";
			String Servicerebate = "0";
			String Servicerebatehatch = "0";
			String hatchgearcharges = "0";

			// record = record + 2;
			record++;
//			setExcelHeader(excelSheet, my_style1, record++, bean.getRebate());
			
			
		

			
			PortTariffDetailsBean r = new PortTariffDetailsBean();
			
			r.setPortCode(bean.getPortCode());
			
			// ADDED BY SUNDAR FOR PORT TARIFF SEGGRAGATION
			
			List listDetailsPortExpenses = new ArrayList();
			List listDetailsTerminalExpenses = new ArrayList();
			List listDetailsOtherExpenses = new ArrayList();
			int portExpenses = 0, terminalExpenses = 0, otherExpenses = 0;

			for (int i = 0; i < listDetails.size(); i++) {

				List details = (List) listDetails.get(i);

				int lastIndex = details.size() - 1;

				if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("PORT EXPENSES")) {

					listDetailsPortExpenses.add(details);

				} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("TERMINAL/CONTAINER")) {

					listDetailsTerminalExpenses.add(details);

				} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("OTHER EXPENSES")) {

					listDetailsOtherExpenses.add(details);

				}

			}

			for (int i = 0; i < listDetailsPortExpenses.size(); i++) {

				if (portExpenses == 0) {
					setExcelHeaderPortExpenses(excelSheet, my_style1, record++, bean.getRebate());
					portExpenses = 1;
				}

				PortTariffBean approveSave = new PortTariffBean();

				approveSave.setPort(bean.getPortCode());
				approveSave.setPortSeq(Integer.parseInt(bean.getPortseq()));
				approveSave.setVoyage(bean.getVoyageCode());

				String tempChargetype = "";
				Double tempexchange = 0.0;
				Double chargeAmt = 0.0;
				Double chargeAmttc = 0.0;
				boolean taxflag = false;

				List details = (List) listDetailsPortExpenses.get(i);

				for (int j = 1; j < details.size() - 5; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					// chargetype
					if (String.valueOf(lsubdetails.get(0)) != null
							&& String.valueOf(lsubdetails.get(0)) != "") {
						approveSave.setChargetype1(String.valueOf(lsubdetails.get(0)));

						tempChargetype = String.valueOf(lsubdetails.get(0));

					} else {

						approveSave.setChargetype1(tempChargetype);

					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					if (String.valueOf(lsubdetails.get(3)) != null
							&& String.valueOf(lsubdetails.get(3)) != "") {
						approveSave.setExchange(
								Double.parseDouble(String.valueOf(details.get(details.size() - 4))));

						tempexchange = Double.parseDouble(String.valueOf(details.get(details.size() - 4)));

					} else {

						approveSave.setExchange(tempexchange);

					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					/*
					 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase ("CONSOLIDATED MARINE CHARGE"))){
					 * if(bean.getNOHRS() > 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test");
					 * System.out.println(String.valueOf (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() +
					 * ",0)"); } } }
					 */
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;
							taxflag = true;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("PILOTAGE-BERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(
										PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(
										PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula(
										"round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					// tc amount

					String valtc = evaluator.evaluateInCell(cell1).toString();
					System.out.println("value:----" + valtc);
					if (valtc != null && valtc != "") {
						approveSave.setPortTypeAmtTc(Double.parseDouble(valtc));
						chargeAmttc = Double.parseDouble(valtc);
					} else {
						approveSave.setPortTypeAmtTc(chargeAmttc);
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						/*
						 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals ("-")) {
						 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record + ",0)");
						 * cell1.setCellFormula("round(G" + record + "/F" + record + ",0)"); }
						 * 
						 * } }
						 */
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");

								// approveSave.setPortTypeAmt(String.valueOf(lsubdetails.get(0)));

							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					String val22 = evaluator.evaluateInCell(cell1).toString();

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim()
									.equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}

						String valtcRebat = evaluator.evaluateInCell(cell1).toString();
						System.out.println("value:----" + valtcRebat);
						if (valtcRebat != null && valtcRebat != "") {
							approveSave.setPortTypeAmtTc(Double.parseDouble(valtcRebat));
							chargeAmttc = Double.parseDouble(valtcRebat);
						} else {
							approveSave.setPortTypeAmtTc(chargeAmttc);
						}

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim()
									.equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula(
										"IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							/*
							 * if (!bean.getPortCode().equals("INKAT")) { cell1.setCellFormula("IF(H" +
							 * record + "=\"\",0,ROUND(H" + record + "*1,2)) "); } else {
							 * cell1.setCellFormula("ROUND(0,0)"); }
							 */

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}

						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}

					String val1 = evaluator.evaluateInCell(cell1).toString();
					System.out.println("value:----" + val1);
					if (val22 != null && val22 != "") {
						approveSave.setPortTypeAmt(Double.parseDouble(val1));
						chargeAmt = Double.parseDouble(val1);
					} else {
						approveSave.setPortTypeAmt(chargeAmt);
					}

				}

				if (taxflag) {
					double tax = approveSave.getPortTypeAmt() * (bean.getServiceTax() / 100);
					approveSave.setTax(tax);
				} else {

					approveSave.setTax(0);
				}

				double bcWithtax = approveSave.getPortTypeAmt() + approveSave.getTax();
				approveSave.setPortTypeAmtBc(approveSave.getPortTypeAmt());
				approveSave.setPortTypeAmt(bcWithtax);

				costtype.add(approveSave.getChargetype1());

				approvelist.add(approveSave);

			}

			for (int i = 0; i < listDetailsTerminalExpenses.size(); i++) {

				if (terminalExpenses == 0) {
					setExcelHeaderTerminalExpenses(excelSheet, my_style1, record++, bean.getRebate());
					terminalExpenses = 1;
				}

				PortTariffBean approveSave = new PortTariffBean();

				approveSave.setPort(bean.getPortCode());
				approveSave.setPortSeq(Integer.parseInt(bean.getPortseq()));
				approveSave.setVoyage(bean.getVoyageCode());

				String tempChargetype = "";
				Double tempexchange = 0.0;
				Double chargeAmt = 0.0;
				Double chargeAmttc = 0.0;
				boolean taxflag = false;

				List details = (List) listDetailsTerminalExpenses.get(i);

				for (int j = 1; j < details.size() - 5; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					// chargetype
					if (String.valueOf(lsubdetails.get(0)) != null
							&& String.valueOf(lsubdetails.get(0)) != "") {
						approveSave.setChargetype1(String.valueOf(lsubdetails.get(0)));

						tempChargetype = String.valueOf(lsubdetails.get(0));

					} else {

						approveSave.setChargetype1(tempChargetype);

					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					if (String.valueOf(lsubdetails.get(3)) != null
							&& String.valueOf(lsubdetails.get(3)) != "") {
						approveSave.setExchange(
								Double.parseDouble(String.valueOf(details.get(details.size() - 4))));

						tempexchange = Double.parseDouble(String.valueOf(details.get(details.size() - 4)));

					} else {

						approveSave.setExchange(tempexchange);

					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					/*
					 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase ("CONSOLIDATED MARINE CHARGE"))){
					 * if(bean.getNOHRS() > 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test");
					 * System.out.println(String.valueOf (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() +
					 * ",0)"); } } }
					 */
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;
							taxflag = true;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("PILOTAGE-BERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(
										PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(
										PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula(
										"round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					// tc amount

					String valtc = evaluator.evaluateInCell(cell1).toString();
					System.out.println("value:----" + valtc);
					if (valtc != null && valtc != "") {
						approveSave.setPortTypeAmtTc(Double.parseDouble(valtc));
						chargeAmttc = Double.parseDouble(valtc);
					} else {
						approveSave.setPortTypeAmtTc(chargeAmttc);
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						/*
						 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals ("-")) {
						 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record + ",0)");
						 * cell1.setCellFormula("round(G" + record + "/F" + record + ",0)"); }
						 * 
						 * } }
						 */
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");

								// approveSave.setPortTypeAmt(String.valueOf(lsubdetails.get(0)));

							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					String val22 = evaluator.evaluateInCell(cell1).toString();

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim()
									.equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}

						String valtcRebat = evaluator.evaluateInCell(cell1).toString();
						System.out.println("value:----" + valtcRebat);
						if (valtcRebat != null && valtcRebat != "") {
							approveSave.setPortTypeAmtTc(Double.parseDouble(valtcRebat));
							chargeAmttc = Double.parseDouble(valtcRebat);
						} else {
							approveSave.setPortTypeAmtTc(chargeAmttc);
						}

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim()
									.equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula(
										"IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							/*
							 * if (!bean.getPortCode().equals("INKAT")) { cell1.setCellFormula("IF(H" +
							 * record + "=\"\",0,ROUND(H" + record + "*1,2)) "); } else {
							 * cell1.setCellFormula("ROUND(0,0)"); }
							 */

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}

						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}

					String val1 = evaluator.evaluateInCell(cell1).toString();
					System.out.println("value:----" + val1);
					if (val22 != null && val22 != "") {
						approveSave.setPortTypeAmt(Double.parseDouble(val1));
						chargeAmt = Double.parseDouble(val1);
					} else {
						approveSave.setPortTypeAmt(chargeAmt);
					}

				}

				if (taxflag) {
					double tax = approveSave.getPortTypeAmt() * (bean.getServiceTax() / 100);
					approveSave.setTax(tax);
				} else {

					approveSave.setTax(0);
				}

				double bcWithtax = approveSave.getPortTypeAmt() + approveSave.getTax();
				approveSave.setPortTypeAmtBc(approveSave.getPortTypeAmt());
				approveSave.setPortTypeAmt(bcWithtax);

				costtype.add(approveSave.getChargetype1());

				approvelist.add(approveSave);

			}

			for (int i = 0; i < listDetailsOtherExpenses.size(); i++) {

				if (otherExpenses == 0) {
					setExcelHeaderOtherExpenses(excelSheet, my_style1, record++, bean.getRebate());
					otherExpenses = 1;
				}

				PortTariffBean approveSave = new PortTariffBean();

				approveSave.setPort(bean.getPortCode());
				approveSave.setPortSeq(Integer.parseInt(bean.getPortseq()));
				approveSave.setVoyage(bean.getVoyageCode());

				String tempChargetype = "";
				Double tempexchange = 0.0;
				Double chargeAmt = 0.0;
				Double chargeAmttc = 0.0;
				boolean taxflag = false;

				List details = (List) listDetailsOtherExpenses.get(i);

				for (int j = 1; j < details.size() - 5; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					// chargetype
					if (String.valueOf(lsubdetails.get(0)) != null
							&& String.valueOf(lsubdetails.get(0)) != "") {
						approveSave.setChargetype1(String.valueOf(lsubdetails.get(0)));

						tempChargetype = String.valueOf(lsubdetails.get(0));

					} else {

						approveSave.setChargetype1(tempChargetype);

					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					if (String.valueOf(lsubdetails.get(3)) != null
							&& String.valueOf(lsubdetails.get(3)) != "") {
						approveSave.setExchange(
								Double.parseDouble(String.valueOf(details.get(details.size() - 4))));

						tempexchange = Double.parseDouble(String.valueOf(details.get(details.size() - 4)));

					} else {

						approveSave.setExchange(tempexchange);

					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					/*
					 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase ("CONSOLIDATED MARINE CHARGE"))){
					 * if(bean.getNOHRS() > 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test");
					 * System.out.println(String.valueOf (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() +
					 * ",0)"); } } }
					 */
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;
							taxflag = true;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("PILOTAGE-BERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(
										PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(
										PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula(
										"round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					// tc amount

					String valtc = evaluator.evaluateInCell(cell1).toString();
					System.out.println("value:----" + valtc);
					if (valtc != null && valtc != "") {
						approveSave.setPortTypeAmtTc(Double.parseDouble(valtc));
						chargeAmttc = Double.parseDouble(valtc);
					} else {
						approveSave.setPortTypeAmtTc(chargeAmttc);
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						/*
						 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals ("-")) {
						 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record + ",0)");
						 * cell1.setCellFormula("round(G" + record + "/F" + record + ",0)"); }
						 * 
						 * } }
						 */
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");

								// approveSave.setPortTypeAmt(String.valueOf(lsubdetails.get(0)));

							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					String val22 = evaluator.evaluateInCell(cell1).toString();

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim()
									.equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}

						String valtcRebat = evaluator.evaluateInCell(cell1).toString();
						System.out.println("value:----" + valtcRebat);
						if (valtcRebat != null && valtcRebat != "") {
							approveSave.setPortTypeAmtTc(Double.parseDouble(valtcRebat));
							chargeAmttc = Double.parseDouble(valtcRebat);
						} else {
							approveSave.setPortTypeAmtTc(chargeAmttc);
						}

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim()
									.equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula(
										"IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							/*
							 * if (!bean.getPortCode().equals("INKAT")) { cell1.setCellFormula("IF(H" +
							 * record + "=\"\",0,ROUND(H" + record + "*1,2)) "); } else {
							 * cell1.setCellFormula("ROUND(0,0)"); }
							 */

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}

						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}

					String val1 = evaluator.evaluateInCell(cell1).toString();
					System.out.println("value:----" + val1);
					if (val22 != null && val22 != "") {
						approveSave.setPortTypeAmt(Double.parseDouble(val1));
						chargeAmt = Double.parseDouble(val1);
					} else {
						approveSave.setPortTypeAmt(chargeAmt);
					}

				}

				if (taxflag) {
					double tax = approveSave.getPortTypeAmt() * (bean.getServiceTax() / 100);
					approveSave.setTax(tax);
				} else {

					approveSave.setTax(0);
				}

				double bcWithtax = approveSave.getPortTypeAmt() + approveSave.getTax();
				approveSave.setPortTypeAmtBc(approveSave.getPortTypeAmt());
				approveSave.setPortTypeAmt(bcWithtax);

				costtype.add(approveSave.getChargetype1());

				approvelist.add(approveSave);

			}
			
			/*for (int i = 0; i < listDetails.size(); i++) {
				
				
				PortTariffBean approveSave = new PortTariffBean();

				//USD, [HATCH COVER CHARGES, 45.05000, , 45.05000 * (E8), 810.9, Y, null], , 1.0, flat, ]
				
				approveSave.setPort(bean.getPortCode());
				approveSave.setPortSeq(Integer.parseInt(bean.getPortseq()));
				approveSave.setVoyage(bean.getVoyageCode());

				
			    String tempChargetype="";
			    Double tempexchange=0.0;
			    Double chargeAmt=0.0;
			    Double chargeAmttc=0.0;
			    boolean taxflag=false;
			    
				List details = (List) listDetails.get(i);

				for (int j = 1; j < details.size() - 4; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));
					
					// chargetype
					if(String.valueOf(lsubdetails.get(0))!=null && String.valueOf(lsubdetails.get(0))!="")
					{
					approveSave.setChargetype1(String.valueOf(lsubdetails.get(0)));
					
					tempChargetype=String.valueOf(lsubdetails.get(0));
			
					}else{
						
				     approveSave.setChargetype1(tempChargetype);	
						
					}
					
					
					
					

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 3)));
					}
					

					if(String.valueOf(lsubdetails.get(3))!=null && String.valueOf(lsubdetails.get(3))!="")
					{
					approveSave.setExchange(Double.parseDouble(String.valueOf(details.get(details.size() - 3))));
					
					tempexchange=Double.parseDouble(String.valueOf(details.get(details.size() - 3)));
			
					}else{
						
				     approveSave.setExchange(tempexchange);	
						
					}
                     
                     

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					
					 * if(bean.getPortCode().equals("OMSLL") &&
					 * (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase
					 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() >
					 * 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else {
					 * System.out.println("test");
					 * System.out.println(String.valueOf
					 * (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" +
					 * String.valueOf(lsubdetails.get(3)).trim() + ",0)"); } } }
					 
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;
							taxflag=true;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") )
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;
						
						
						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-BERTHING"))) {


							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode()+" :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round(" + convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
								
								
								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5); 
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);
						     
							}
							
							
						}
						
						

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {


							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode()+" :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round(" + convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
								
								
								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5); 
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);
						     
							}
							
							
						}
						

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode()+" :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round(" + convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}
					
					
					//tc amount
					
					 String valtc = evaluator.evaluateInCell(cell1).toString();
		               System.out.println("value:----"+valtc);
		               if(valtc!=null && valtc!=""){
	                   approveSave.setPortTypeAmtTc(Double.parseDouble(valtc));
	                   chargeAmttc=Double.parseDouble(valtc);
		               }
		               else{
						     approveSave.setPortTypeAmtTc(chargeAmttc);	
						 }
		               
				

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") )
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						
						 * if(bean.getPortCode().equals("OMSLL") &&
						 * (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS()
						 * > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals
						 * ("-")) { cell1.setCellFormula("round(0,0)"); } else {
						 * System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record
						 * + ",0)"); cell1.setCellFormula("round(G" + record +
						 * "/F" + record + ",0)"); }
						 * 
						 * } }
						 
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4") || bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
								
								//approveSave.setPortTypeAmt(String.valueOf(lsubdetails.get(0)));

							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}
					
					   String val22 = evaluator.evaluateInCell(cell1).toString();

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*" + (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						
						
						 String valtcRebat = evaluator.evaluateInCell(cell1).toString();
			               System.out.println("value:----"+valtcRebat);
			               if(valtcRebat!=null && valtcRebat!=""){
		                   approveSave.setPortTypeAmtTc(Double.parseDouble(valtcRebat));
		                   chargeAmttc=Double.parseDouble(valtcRebat);
			               }
			               else{
							     approveSave.setPortTypeAmtTc(chargeAmttc);	
							 }
						
						
						
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*" + bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record +"=\"\",0,ROUND(H" + record +"*1,2)) ");

							if (!bean.getPortCode().equals("INKAT")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");
							} else {
								cell1.setCellFormula("ROUND(0,0)");
							}

							if(String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}
						
						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}
					
	               String val1 = evaluator.evaluateInCell(cell1).toString();
	               System.out.println("value:----"+val1);
	               if(val22!=null && val22!=""){
                   approveSave.setPortTypeAmt(Double.parseDouble(val1));
                   chargeAmt=Double.parseDouble(val1);
	               }
	               else{
					     approveSave.setPortTypeAmt(chargeAmt);	
					 }
	               
				}
				if(taxflag){
				double tax=approveSave.getPortTypeAmt()*(bean.getServiceTax()/100);
				approveSave.setTax(tax);
				}else{
					
					approveSave.setTax(0);	
				}
				
				double bcWithtax=approveSave.getPortTypeAmt()+approveSave.getTax();
				approveSave.setPortTypeAmtBc(approveSave.getPortTypeAmt());
				approveSave.setPortTypeAmt(bcWithtax);
				
				costtype.add(approveSave.getChargetype1());
				
				approvelist.add(approveSave);

			}*/
			
			
			
			// ADDED BY SUG FOR GETTING THE OTHER COOST IN PORT TARIFF CHARGE AMOUNT
			
			Integer count = objPortTariffDetailExcelDAO.getOtherCostCheck(bean.getVoyageCode(),bean.getPortCode(),Integer.parseInt(bean.getPortseq()));
			
			if(count>1){
			
			List<String> portCostTypeList =	objPortTariffDetailExcelDAO.getPortTariffChargeAmountCostType(bean.getVoyageCode(),bean.getPortCode(),Integer.parseInt(bean.getPortseq()));

			if(portCostTypeList.size()>0){
				portCostTypeList.removeAll(costtype);
			}
			
			
			
			for(String aprv :portCostTypeList){
				
			List<Map<String,Object>> otherCostList =	objPortTariffDetailExcelDAO.getPortCost(bean.getVoyageCode(),bean.getPortCode(),Integer.parseInt(bean.getPortseq()),aprv);
			
		
			for(Map mapOC : otherCostList){
				PortTariffBean bean1 = new PortTariffBean();
				bean1.setChargetype1(mapOC.get("charge_type").toString());
				bean1.setPortTypeAmt(Double.parseDouble(mapOC.get("bc_amount").toString()));
				bean1.setPortTypeAmtTc(Double.parseDouble(mapOC.get("tc_amount").toString()));
				bean1.setPort(mapOC.get("port").toString());
				bean1.setPortSeq(Integer.parseInt(mapOC.get("port_sequence").toString()));
				bean1.setVoyage(mapOC.get("voyage").toString());
				bean1.setExchange(Double.parseDouble(mapOC.get("exchange_rate").toString()));
				approvelist.add(bean1);
			}
			
					
				
			
			}
			
			}

			Row row2 = excelSheet.createRow((short) record++);
			sno = 1;

			Cell cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue(String.valueOf("GST"));

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			String GSTlocal = "";
			String GST = "";
			HSSFFormulaEvaluator formulaEval = workbook.getCreationHelper().createFormulaEvaluator();

			if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",0)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else {
				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			}

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {
				String setdata = "G" + record + "/" + 3.67;
				cell1.setCellFormula("round(" + setdata + ",0)");
				GST = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				String setdata = "G" + record + "/" + 3.75;
				cell1.setCellFormula("round(" + setdata + ",2)");
				GST = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				GST = formulaEval.evaluate(cell1).formatAsString();
			} else {*/
				cell1.setCellFormula("round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				GST = formulaEval.evaluate(cell1).formatAsString();

			/*}*/
			System.out.println("GST" + GST);
			System.out.println("GSTlocal" + GSTlocal);
			bean.setGST(Double.valueOf(GST));
			bean.setGSTlocal(Double.valueOf(GSTlocal));
			if (bean.getRebate() != 0) {

				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula("IF(H" + record + "=\"\",0,round((" + Servicerebate + ")*" + bean.getServiceTax() + "/" + 100 + ",2)) ");

				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula("round((" + hatchgearcharges + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				Servicerebatehatch = Servicerebatehatch + "+J" + record;

				rebatecost = rebatecost + "+I" + record;

			}
			TotalCalculation = TotalCalculation + "+G" + record;
			TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

			Row row3 = excelSheet.createRow((short) record++);
			sno = 1;

			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue(String.valueOf("TOTAL"));

			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

				cell1.setCellFormula("round(" + TotalCalculation + ",0)");

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") ) {

				 Date arrival= convertStringToDate(bean.getArrivalDate());
				 Date conditionalDate = convertStringToDate("01/01/2019");
				 
				 if( arrival.after(conditionalDate) || arrival.equals(conditionalDate)){
					 cell1.setCellFormula("round(" + TotalCalculation + ",2)");
				 }else if (arrival.before(conditionalDate)){
					 cell1.setCellFormula("round(IF((" + TotalCalculation + ")<11100," + (TotalCalculation) + "," + (11100 + "+" + KHFTotalCalculation) + "),2)");
				 }
				
				
			} else {
				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			}

			// bean.setTotal(Double.parseDouble(evaluator.evaluateInCell(cell1).toString()));
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {
				String data = "G" + record + "/" + 3.67;
				cell1.setCellFormula("round(" + data + ",0)");

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				String data = "G" + record + "/" + 3.75;
				cell1.setCellFormula("round(" + data + ",2)");

			} else if (bean.getPortCode().equals("OMSOH")) {
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",0)");

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",2)");

			} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") ) {
				double val = 11100 / 3.67;
				cell1.setCellFormula("round(G" + record + "/" + 3.67 + ",2)");
			} else {*/
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",2)");

//			}

			if (bean.getRebate() != 0) {

				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style4);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula(rebatecost);

				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style4);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula(Servicerebatehatch);

			}

			// bean.setTotalUsd(Double.parseDouble(evaluator.evaluateInCell(cell1).toString()));

			objlist.add(bean);
		}
		}
		
	//	writeExcel(workbook, path, voyage);
		
	/*	PortTariffDetailExcelDAOImpl.jeacall2=false;
		PortTariffDetailExcelDAOImpl.jeacall3=false;*/
		
		
		
		

		
		// objPortTariffDetailExcelDAO.savePortTariffDetails(approvelist);
		 
			
	}
	catch(Exception e){
		e.printStackTrace();
		
	}
		return approvelist;	
	}

	@Override
	public List<PortTariffDetailsBean> refreshPortTariff(String path, String voyage, String vessel, List<PortTariffDetailsBean> objlist, boolean refreshFlag) throws CustomException {
		
		String fileName = "";
		try {
			
		
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		// Blank workbook
		HSSFWorkbook workbook = new HSSFWorkbook();
		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.MAROON.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.YELLOW.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		HSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_CENTER);
		my_style1.setFillForegroundColor(HSSFColor.AQUA.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style1.setWrapText(true);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		HSSFCellStyle my_stylehead = workbook.createCellStyle();
		my_stylehead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_stylehead.setAlignment(my_style.ALIGN_CENTER);
		my_stylehead.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_stylehead.setFillPattern(my_style.SOLID_FOREGROUND);
		my_stylehead.setWrapText(true);
		Font fonthea = workbook.createFont();
		fonthea.setFontHeight((short) 200);
		fonthea.setFontName("Arial");
		fonthea.setColor(HSSFColor.BLACK.index);
		fonthea.setBoldweight(Font.BOLDWEIGHT_BOLD);
		fonthea.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		HSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style2.setWrapText(true);

		HSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style3.setWrapText(true);

		HSSFCellStyle my_style4 = workbook.createCellStyle();
		my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style4.setAlignment(my_style.ALIGN_CENTER);
		my_style4.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style4.setWrapText(true);

		HSSFCellStyle my_style5 = workbook.createCellStyle();
		my_style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style5.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style5.setAlignment(my_style.ALIGN_CENTER);
		my_style5.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style5.setWrapText(true);
		
		// ADDED BY SUNDAR FOR EGYPT PORTS (PORT TARIFF UPDATE AT EGALI AND EGEDK)
		
			int countAudit = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EGYPT_PORT_COUNT, Integer.class,
					voyage.trim());

			if (countAudit > 0 && !refreshFlag) {
				refreshPortTariff(ConfigurationProps.exportFilesPath, voyage, vessel, objlist, true);
				String userId = "M001";
				jdbcTemplate.update(PortTariffDetailsQueryUtil.DELETE_TARIFF_VESSEL, new Object[] { vessel, voyage });
				int i = 0;
				for (PortTariffDetailsBean bean : objlist) {
					String tariffcode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.TARIFF_CODE,
							String.class);
					tariffcode = tariffcode + i;
					if ("RITA-0003".equalsIgnoreCase(voyage) && "AEJE1".equalsIgnoreCase(bean.getPortCode())
							&& "1".equalsIgnoreCase(bean.getPortseq().trim())) {
						bean.setTotalUsd(7176);
					}
					if ("CHAR-0003".equalsIgnoreCase(voyage) && "INCOK".equalsIgnoreCase(bean.getPortCode())
							&& "8".equalsIgnoreCase(bean.getPortseq().trim())) {
					} else if ("NVER-0002".equalsIgnoreCase(voyage) && "INCOK".equalsIgnoreCase(bean.getPortCode())
							&& "5".equalsIgnoreCase(bean.getPortseq().trim())) {
					} else {
						jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_TARIFF_HDR,
								new Object[] { tariffcode, bean.getPortCode(), bean.getVesselCode(),
										bean.getVoyageCode(), Integer.parseInt(bean.getPortseq().trim()),
										bean.getExchangeRate(), bean.getTotal(), bean.getTotalUsd(),
										bean.getArrivalDate(), bean.getDepartureDate(), bean.getBerthedDate(),
										bean.getGRT(), bean.getNRT(), bean.getLOA(), bean.getNOMOVES(),
										bean.getHATCHCOVER(), bean.getTugBerthNo(), bean.getTugUnberthNo(),
										bean.getTugHrsBerth(), bean.getTugHrsUnberth(), bean.getLOADTONS(),
										bean.getDISTONS(), bean.getGEARBOX(), bean.getNOHRS(), userId });
						i++;
					}
				}
				objlist = new ArrayList<>();
			}
						
				// END
		
		 String manaulCalcParam="";
		List<PortTariffDetailsBean> list = objPortTariffDetailExcelDAO.getPortDetails(vessel, voyage,    manaulCalcParam);
		for (PortTariffDetailsBean bean : list) {
			int record = 3, sno = 1;
			HSSFSheet excelSheet = workbook.createSheet(bean.getPortseq() + "-" + bean.getPortCode());
			FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
			excelSheet.setColumnWidth(0, 1000);
			excelSheet.setColumnWidth(1, 7500);
			excelSheet.setColumnWidth(2, 7500);
			excelSheet.setColumnWidth(3, 5500);
			excelSheet.setColumnWidth(4, 5500);
			excelSheet.setColumnWidth(5, 5500);
			excelSheet.setColumnWidth(6, 5500);
			Row row = excelSheet.createRow((short) 0);

			excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
																// (0-based)
					1, 0, 9));
			Cell cell = row.createCell((short) 0);
			cell.setCellValue(bean.getPortCode());
			cell.setCellStyle(my_style);

			String slabdda = objPortTariffDetailExcelDAO.getExcelHeading(bean),
					slabdda1 = "TUGINHRS,TUGOUTHRS,PILOTAGEHRS,", slabda ="",slabdda_DJJIB="NODAY,PILOTAGEHRS,TUGHRS,",JED="GEARBOX40,";
					
					if("PSA".equalsIgnoreCase(bean.getPortCode())){
						slabda = slabdda1.concat(slabdda);
					}
					else if("DJJIB".equalsIgnoreCase(bean.getPortCode())){
						slabda = slabdda_DJJIB.concat(slabdda);
					}
					else if("SARGT".equalsIgnoreCase(bean.getPortCode())||"SASCT".equalsIgnoreCase(bean.getPortCode())||"SAJED".equalsIgnoreCase(bean.getPortCode())
				    ||"NCT".equalsIgnoreCase(bean.getPortCode())){
						slabda = JED.concat(slabdda);
					}
					else
						slabda = "".concat(slabdda);
					
			
			String slab[] = slabda.split(",");

			HashSet lhm = new HashSet();
			for (int i = 0; i < slab.length; i++) {
				if (slab[i] != null && !slab[i].isEmpty()) {
					lhm.add(slab[i]);
				}

			}

			Row rowv = excelSheet.createRow((short) record++);
			Cell cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("VESSEL");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(vessel);

			cellv = rowv.createCell((short) 3);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("VOYAGE");

			cellv = rowv.createCell((short) 4);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(voyage);

			rowv = excelSheet.createRow((short) record++);
			cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("ARRIVAL");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getArrivalDate());

			cellv = rowv.createCell((short) 3);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("BERTHED ON");

			cellv = rowv.createCell((short) 4);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getBerthedDate());

			rowv = excelSheet.createRow((short) record++);
			cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("SAILED ON");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getDepartureDate());

			Row row1 = excelSheet.createRow((short) record++);
			HashMap map = new HashMap();
			for (Object temp : lhm) {
				if (!isNumeric(String.valueOf(temp))) {

					String data = "";
					if (sno > 4) {

						sno = 1;
						row1 = excelSheet.createRow((short) record++);
					}

					if (sno == 1) {
						data = "C";
					}
					if (sno == 3) {
						data = "E";
					}

					Cell cell1 = row1.createCell((short) sno++);

					cell1.setCellStyle(my_stylehead);
					cell1.setCellValue(String.valueOf(temp));

					Cell cell2 = row1.createCell((short) sno++);

					cell2.setCellStyle(my_style2);
					cell2.setCellValue(getSlabonvalues(bean, String.valueOf(temp), bean.getPortCode()));

					map.put(String.valueOf(temp), data + record);

				}

			}
			
			// ADDED BY SUNDAR FOR VESSEL AGE -- (Port tariff _ INIXY)

			if (bean.getPortCode().trim().equalsIgnoreCase("ADANI") || bean.getPortCode().trim().equalsIgnoreCase("INHZA") || bean.getPortCode().trim().equalsIgnoreCase("IMICT")
					|| bean.getPortCode().trim().equalsIgnoreCase("INKRI") || bean.getPortCode().trim().equalsIgnoreCase("INKAT") || bean.getPortCode().trim().equalsIgnoreCase("INPAV")
					|| bean.getPortCode().trim().equalsIgnoreCase("INIXY")) {

				int nullOrEmptyCheck = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_YEAR_PLACE_BUILD_FOR_ADANI_INHZA_MICT_INKRI_INKAT_COUNT_CHECK,
						new Object[] { bean.getVesselCode() }, Integer.class);

				Row row11 = excelSheet.getRow((short) 4);

				if (nullOrEmptyCheck > 0) {

					String query1 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_YEAR_PLACE_BUILD_FOR_ADANI_INHZA_MICT_INKRI_INKAT,
							new Object[] { bean.getVesselCode() }, String.class);

					String currentYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.CURRENT_YEAR, new Object[] {}, String.class);

					int i = Integer.parseInt(query1);
					int j = Integer.parseInt(currentYear);
					int k = j - i;
					String vesselAge = Integer.toString(k);

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("Vessel Age");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setYearPlace(vesselAge);
					cellv.setCellValue(k);

				} else {

					String nullVesselAge = "0";

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("Vessel Age");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setYearPlace(nullVesselAge);
					cellv.setCellValue(nullVesselAge);

				}

			}

			// END
			
			// ADDED BY SUNDAR FOR DJJIB PORT (Port tariff - DJIBOUTI) -- (ANCHORAGE DUES FOR 4 DAYS AND MORE _ DJJIB PORT)

			if (bean.getPortCode().equalsIgnoreCase("DJJIB")) {
				
				try {

					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date dateDJJIBsailed = null;
					dateDJJIBsailed = sdf.parse(bean.getDepartureDate());
					Date dateDJJIB = sdf.parse("01/06/2023");

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("ANCHDAYS");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);

					double chargeonvalue = 0.0;

					chargeonvalue = findDay(bean.getArrivalDate(), bean.getArrivalDateAway());

					// ADDED BY SUNDAR FOR DJJIB PORT (Anchorage Charge - DJJIB)

//					if (dateDJJIBsailed.after(dateDJJIB) || dateDJJIBsailed.equals(dateDJJIB)) {
//
//						if (chargeonvalue <= 1) {
//
//							chargeonvalue = 2;
//
//						} else if (chargeonvalue > 1 && chargeonvalue <= 3) {
//
//							chargeonvalue = 4;
//
//						} else {
//
//							chargeonvalue = 2;
//
//						}
//
//						cellv.setCellValue(chargeonvalue);
//						bean.setANCHDAYS(chargeonvalue);
//
//					} else {

						cellv.setCellValue(chargeonvalue);
						bean.setANCHDAYS(chargeonvalue);

//					}
						
					Row row12 = excelSheet.getRow((short) 5);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("ARRIVED HARBOUR AWAY");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getArrivalDateAway());

				} catch (Exception e) {
					e.printStackTrace();

				}

			}

			// END
			
			// ADDED BY SUNDAR FOR PORT SASCT (Additional Shifting Charge - SASCT port) && (PORT TARIFF UPDATION_ SARGT & SCT_SHIFTING CHARGES)

			if (bean.getPortCode().equalsIgnoreCase("SASCT") || bean.getPortCode().equalsIgnoreCase("SARGT")) {

				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("ADDITIONAL SHIFTING");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getAdditionalShifting().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getAdditionalShifting().trim());
				}
			}

			// END
			
			// ADDED BY SUNDAR FOR PORT THLCH (Port tariff - THLCH _ PCC)

			if (bean.getPortCode().trim().equalsIgnoreCase("THLCH")) {
				
				int ftCountFor20 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_PCC_20_FT_COUNT,
						new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);

				int ftCountFor40 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_PCC_40_FT_COUNT,
						new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);

				Row row11 = excelSheet.getRow((short) 4);
				Row row12 = excelSheet.getRow((short) 5);
				Row row13 = excelSheet.getRow((short) 6);
				Row row14 = excelSheet.getRow((short) 7);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF CONTAINER PCC 20 FT");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				bean.setFtCountFor20(ftCountFor20);
				cellv.setCellValue(ftCountFor20);

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF CONTAINER PCC 40 FT");

				cellv = row12.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				bean.setFtCountFor40(ftCountFor40);
				cellv.setCellValue(ftCountFor40);
				
				cellv = row13.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT ON BOARD");

				cellv = row13.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotOnBoard());
				
				cellv = row14.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT AWAY/FWE");

				cellv = row14.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotAway());

			}

			// END
			
			// ADDED BY SUNDAR FOR PORT CICT (ITT charge - Lanka)

//			if (bean.getPortCode().trim().equalsIgnoreCase("CICT")) {
//
//				Row row11 = excelSheet.getRow((short) 4);
//				Row row12 = excelSheet.getRow((short) 5);
//				Row row13 = excelSheet.getRow((short) 6);
//
//				cellv = row11.createCell((short) 5);
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF ITT CONTAINER 20 FT");
//
//				cellv = row11.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(bean.getItt20Container());
//
//				cellv = row12.createCell((short) 5);
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF ITT CONTAINER 40 FT");
//
//				cellv = row12.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(bean.getItt40Container());
//
//				cellv = row13.createCell((short) 5);
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF ITT CONTAINER 45 FT");
//
//				cellv = row13.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(bean.getItt45Container());
//
//			}

			// END
			
			// ADDED BY SUNDAR FOR SAGT PORT (MARSALINER TBL ITT)

//			if (bean.getPortCode().trim().equalsIgnoreCase("SAGT")) {
//
//				Row row11 = excelSheet.getRow((short) 4);
//				Row row12 = excelSheet.getRow((short) 5);
//
//				cellv = row11.createCell((short) 5);
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF ITT CONTAINER 20 FT");
//
//				cellv = row11.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(bean.getItt20Container());
//
//				cellv = row12.createCell((short) 5);
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF ITT CONTAINER 40 FT");
//
//				cellv = row12.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(bean.getItt40Container());
//
//			}

			// END
			
			// ADDED BY SUNDAR FOR JOAQJ PORT (M.V.Safeen 21.05.2023)

			if (bean.getPortCode().trim().equalsIgnoreCase("JOAQJ")) {
				
				Row row11 = excelSheet.getRow((short) 4);
				Row row12 = excelSheet.getRow((short) 5);
				
				int dayCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DAY_COUNT,
						new Object[] { bean.getVoyageCode(), bean.getPortseq() }, Integer.class);

				int nightCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_NIGHT_COUNT,
						new Object[] { bean.getVoyageCode(), bean.getPortseq() }, Integer.class);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NUMBER OF DAYS");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				bean.setDayCount(dayCount);
				cellv.setCellValue(dayCount);

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NUMBER OF NIGHTS");

				cellv = row12.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				bean.setNightCount(nightCount);
				cellv.setCellValue(nightCount);

			}

			// END
			
			// ADDED BY SUNDAR FOR TURKEY PORTS (DARDANELLES passage Use - Option in Departure Report -Turkey) && (Port tariff - TRGEM)

//			if (bean.getPortCode().equalsIgnoreCase("TRKMX") || bean.getPortCode().equalsIgnoreCase("TRDIL") || bean.getPortCode().equalsIgnoreCase("TRALI")
//					|| bean.getPortCode().equalsIgnoreCase("TRAMB") || bean.getPortCode().equalsIgnoreCase("TRSOC") || bean.getPortCode().equalsIgnoreCase("TRGEM") 
//					|| bean.getPortCode().equalsIgnoreCase("TRIZT")) {
//
//				Row row11 = excelSheet.getRow((short) 3);
//				cellv = row11.createCell((short) 5);
//
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("DARDANELLES PASSAGE");
//
//				cellv = row11.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				if (!bean.getDardanellesPassage().trim().equalsIgnoreCase("YES")) {
//					cellv.setCellValue("NO");
//				} else {
//					cellv.setCellValue(bean.getDardanellesPassage().trim());
//				}
//			}

			// END
			
			// ADDED BY SUNDAR FOR PSA PORT (PORT TARIFF AND DEPARTURE REPORT UPDATION_PSA_BMAR-REP1)

			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			Date datePSAsailed = null;
			datePSAsailed = sdf.parse(bean.getDepartureDate());
			Date datePSA = sdf.parse("01/05/2024");

			if (bean.getPortCode().equalsIgnoreCase("PSA") && (datePSAsailed.before(datePSA))) {

				Row row11 = excelSheet.getRow((short) 3);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("BUNKER ADJ. HOURS");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getBunkerAdjHours().trim());
			}
			
			// ADDED BY SUNDAR FOR ITVDL PORT (Port Tariff update - ITVDL)

			if (bean.getPortCode().equalsIgnoreCase("ITVDL")) {

				Row row11 = excelSheet.getRow((short) 4);
				Row row12 = excelSheet.getRow((short) 5);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("TUG SERVICE WITHOUT SHIP AID");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				if (!bean.getTugServiceWithoutShipAid().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getTugServiceWithoutShipAid().trim());
				}

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("TUG PUSHING/MANOEUVRING");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				if (!bean.getTugPushing().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getTugPushing().trim());
				}

			}

			// END
			
			// ADDED BY SUNDAR FOR MAROC & MASOM PORT START [Morocco PORT Tariff] && (PORT TARIFF _ MAAGA)

			if (bean.getPortCode().equalsIgnoreCase("MAROC") || bean.getPortCode().equalsIgnoreCase("MASOM") || bean.getPortCode().equalsIgnoreCase("MAAGA")) {

				Row row11 = excelSheet.getRow((short) 4);
				Row row12 = excelSheet.getRow((short) 5);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF WATCHMAN");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNoOfWatchman().trim());

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF SHIFT");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNoOfShift().trim());
				
				// ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA)
				
				if(bean.getPortCode().equalsIgnoreCase("MAAGA")) {
					
					Row row13 = excelSheet.getRow((short) 6);
					Row row14 = excelSheet.getRow((short) 7);
					
					cellv = row13.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("Arrival Speedboat Hrs(Qty)");

					cellv = row13.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getArrivalSpeedBoatHrs().trim());

					cellv = row14.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("Departure Speedboat Hrs(Qty)");

					cellv = row14.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getDepartureSpeedBoatHrs().trim());
					
				}
				
				// END

			}
			
			// END
			
			// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT && (Port Tariff update - ESTPN) && (Port tariff - ESBST) -- (JEA _ Port Shifting charge)
			
			if (bean.getPortCode().equalsIgnoreCase("ESCSP") || bean.getPortCode().equalsIgnoreCase("ESBCN") || bean.getPortCode().equalsIgnoreCase("ESTPN") 
					|| bean.getPortCode().equalsIgnoreCase("ESBST") || bean.getPortCode().equalsIgnoreCase("AEJE1") || bean.getPortCode().equalsIgnoreCase("AEJE2")
					|| bean.getPortCode().equalsIgnoreCase("AEJE3") || bean.getPortCode().equalsIgnoreCase("AEJE4") || bean.getPortCode().equalsIgnoreCase("ESAPM")) {

				    Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("SHIFTING");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					if (!bean.getShifting().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getShifting().trim());
					}
					
				// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT (Port tariff - ESBCN / ESCSP)

				if (bean.getPortCode().equalsIgnoreCase("ESCSP") || bean.getPortCode().equalsIgnoreCase("ESBCN")) {

					Row row12 = excelSheet.getRow((short) 5);

					String queryForMonth = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_month, new Object[] { bean.getDepartureDate() }, String.class);

					String queryForYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_year, new Object[] { bean.getDepartureDate() }, String.class);

					String portCode = "%" + bean.getPortCode().trim() + "%";

					int daCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DA_COUNT,
							new Object[] { Integer.parseInt(queryForMonth), Integer.parseInt(queryForYear), portCode.trim() }, Integer.class);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("TOTAL DA COUNT");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(daCount);
					bean.setDaCount(String.valueOf(daCount));

				}

				// END
					
			}
			
			// END
			
			// ADDED BY SUNDAR FOR ESVGO PORT (Port Tariff - ESVGO)

			if (bean.getPortCode().equalsIgnoreCase("ESVGO")) {
				
				Row row12 = excelSheet.getRow((short) 4);

				String queryForMonth = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_month, new Object[] { bean.getDepartureDate() }, String.class);

				String queryForYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_year, new Object[] { bean.getDepartureDate() }, String.class);

				String portCode = "%" + bean.getPortCode().trim() + "%";

				int daCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DA_COUNT,
						new Object[] { Integer.parseInt(queryForMonth), Integer.parseInt(queryForYear), portCode.trim() }, Integer.class);

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("TOTAL DA COUNT");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(daCount);
				bean.setDaCount(String.valueOf(daCount));
				
				// ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port) -- (PORT TARIFF NEW Request - ESVGO - TT2500027)
				
				double noOfHours = 0.0;
				double birthHrsAdd = 0.0;
				double birthHrsStable = 0.0;
				
				Date date1 = sdf.parse(bean.getDepartureDate());
				Date date2 = sdf.parse("01/01/2025");

				String birthHrs = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_FOR_ESVGO,
						new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, String.class);
				String birthHrsActual = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_ACTUAL_FOR_ESVGO,
						new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, String.class);
				if (birthHrs != null && !birthHrs.equalsIgnoreCase("")) {
					String ESVGOCOUNT = birthHrs.substring(birthHrs.lastIndexOf(".") + 1);
					int FinalCountForESVGO = Integer.parseInt(ESVGOCOUNT);
					if (FinalCountForESVGO > 0) {
						if (FinalCountForESVGO < 5) {
							birthHrsAdd = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_ADD_FOR_ESVGO,
									new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, Double.class);
							noOfHours = birthHrsAdd;
						} else {
							birthHrsStable = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_STABLE_FOR_ESVGO,
									new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, Double.class);
							noOfHours = birthHrsStable;
						}
					} else {
						noOfHours = Math.round(Double.parseDouble(birthHrsActual));
					}
				} else {
					noOfHours = Math.round(Double.parseDouble(birthHrsActual));
				}
				
				if(date1.after(date2) || date1.equals(date2)) {
					if(noOfHours > 15 & noOfHours < 24) {
						noOfHours = 15;
					}
				}
				
				Row row13 = excelSheet.getRow((short) 5);
				Row row14 = excelSheet.getRow((short) 6);
				Row row15 = excelSheet.getRow((short) 7);
				
				cellv = row13.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("FIRST LINE ASHORE");
				
				cellv = row13.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getFirstLineAshore());
				
				cellv = row14.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("LAST LINE ASHORE");
				
				cellv = row14.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getLastLineAshore());
				
				cellv = row15.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NOHRS (HARBOUR DUES TAX)");
				
				cellv = row15.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(noOfHours);
				
				// END

			}

			// END
			
			// ADDED BY SUNDAR FOR INCCU PORT (INCCU port Report - Update) -- (PORT TARIFF NEW Request - INCCU - TT2500045)

			if (bean.getPortCode().equalsIgnoreCase("INCCU")) {

				Row row11 = excelSheet.getRow((short) 3);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("DOUBLE BANGING");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getDoubleBanging().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getDoubleBanging().trim());
				}
				
				Row row111 = excelSheet.getRow((short) 4);
				cellv = row111.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NEAPING PRIORITY");

				cellv = row111.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getNeapingPriority().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getNeapingPriority().trim());
				}
				
				cellv = row11.createCell((short) 7);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NSD IDLE BERTH DATE");

				cellv = row11.createCell((short) 8);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNsdIdleBerthDate().trim());

				cellv = row111.createCell((short) 7);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NSD IDLE UNBERTH DATE");

				cellv = row111.createCell((short) 8);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNsdIdleUnberthDate().trim());
				
				Row row12 = excelSheet.getRow((short) 5);
				
				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("VESSEL READY FOR SAILING DATE");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getContactedPilotForSailDate().trim());
			}

			// END
			
			// ADDED BY SUNDAR FOR SAPT & PICT PORT (WATCHMEN CHARGE _ PICT & SAPT (Port tariff))

			if (bean.getPortCode().equalsIgnoreCase("PICT") || bean.getPortCode().equalsIgnoreCase("SAPT") || bean.getPortCode().equalsIgnoreCase("KGTL")) {
				
				Row row12 = excelSheet.getRow((short) 4);
				Row row13 = excelSheet.getRow((short) 5);
				Row row11 = excelSheet.getRow((short) 6);

				int getNormalDaysShiftCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_SHIFT_WISE_COUNT_NORMAL_DAYS,
						new Object[] { bean.getVoyageCode().trim(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

				int getSundayShiftCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_SHIFT_WISE_COUNT_SUNDAY,
						new Object[] { bean.getVoyageCode().trim(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("SHIFT WISE COUNT (NORMAL DAYS)");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(getNormalDaysShiftCount);

				cellv = row13.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("SHIFT WISE COUNT (SUNDAY)");

				cellv = row13.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(getSundayShiftCount);
				
				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("BERTH 1 & 2");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				if (!bean.getBerthOneAndTwo().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getBerthOneAndTwo().trim());
				}

			}

			// END
			
			// ADDED BY SUNDAR FOR OMSOH PORT (Port Tariff - OMSOH)

			if (bean.getPortCode().equalsIgnoreCase("OMSOH")) {

				Row row11 = excelSheet.getRow((short) 3);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("CRANE OT HOURS");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
			    cellv.setCellValue(bean.getCraneOtHours().trim());
			    
			}

			// END
			
			// ADDED BY SUNDAR FOR MYPKG PORT START (PORT TARIFF UPDATION _ MYPKG PORT ( ADDITIONAL TUG USAGE ))

			if (bean.getPortCode().equalsIgnoreCase("MYPKG")) {

				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("ADDITIONAL TUG USED");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getAdditionalTugUsed().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getAdditionalTugUsed().trim());
				}
			}

			// END
			
			// ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034)

			if (bean.getPortCode().equalsIgnoreCase("MYPKG")) {

				Row row11 = excelSheet.getRow((short) 5);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("ADDITIONAL TUG USED - TUG IN");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getAdditionalTugUsedIn().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getAdditionalTugUsedIn().trim());
				}
			}

			// END
			
			// ADDED BY MOHAMED FOR PORT BHBAH (PORT TARIFF UPDATE Request-BHBAH,EGSOK,OMSLL - TT2500110)

			if (bean.getPortCode().trim().equalsIgnoreCase("BHBAH")) {

				Row row11 = excelSheet.getRow((short) 4);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT ON BOARD");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotOnBoard());

				Row row12 = excelSheet.getRow((short) 5);

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT AWAY/FWE");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotAway());

			}

			// END
			
			// ADDED BY SUNDAR FOR ESALG PORT (PORT TARIFF UPDATE_MINIMUM MOVES PER GANG_ ESALG)

			if (bean.getPortCode().trim().equalsIgnoreCase("ESALG")) {
				
				Row row11 = excelSheet.getRow((short) 4);
				
				int totalMovesCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_MOVES,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("TOTAL MOVES");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				bean.setTotalMovesCount(totalMovesCount);
				cellv.setCellValue(totalMovesCount);

			}

			// END
			
			// ADDED BY SUNDAR FOR PORT CNTAO (Port tariff - CNTAO)

//			if (bean.getPortCode().equalsIgnoreCase("CNTAO")) {
//				
//				JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
//
//				Row row11 = excelSheet.getRow((short) 4);
//				cellv = row11.createCell((short) 5);
//
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF CONTAINER");
//
//				cellv = row11.createCell((short) 6);
//
//				int cntaoContainerCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_CNTAO_CONTAINERS_COUNT,
//						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(cntaoContainerCount);
//			}

			// END
			
			
			List listDetails = new ArrayList();
			if (bean.getPortCode().trim().equals("KWSAA") || bean.getPortCode().trim().equals("KWSWK") || bean.getPortCode().trim().equals("KWKWI")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getSHBSHKPorttariff(bean, map);
			} else if (bean.getPortCode().trim().equals("OMSOH")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getSOHARPorttariff(bean, map);
			} else if (bean.getPortCode().trim().equals("UQR") || bean.getPortCode().trim().equals("IQBGT") || bean.getPortCode().trim().equals("IQUQC") || bean.getPortCode().trim().equals("IQSS")
					|| bean.getPortCode().trim().equals("IQSK") || bean.getPortCode().trim().equals("IQSJ") || bean.getPortCode().trim().equals("IQKAZ")
					|| bean.getPortCode().trim().equals("IQSG") || bean.getPortCode().trim().equals("ICT") || bean.getPortCode().trim().equals("IQSP") || bean.getPortCode().trim().equals("BMT")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getUQRIQSKPorttariff(bean, map, refreshFlag);

			} else if (bean.getPortCode().trim().equals("SAGT") || bean.getPortCode().trim().equals("JCT") || bean.getPortCode().trim().equals("CICT")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getCMBPorttariff(bean, map);
			} else {
				listDetails = objPortTariffDetailExcelDAO.getNewPorttariff(bean, map, refreshFlag);
			}

			String ServiceCalculation = "0";
			String TotalCalculation = "0";
			String ServiceCalculationUSD = "0";
			String TotalCalculationUSD = "0";
			String KHFTotalCalculation = "0";
			String KHFTotalCalculationUSD = "0";
			String rebatecost = "0";
			String Servicerebate = "0";
			String Servicerebatehatch="0";
			String hatchgearcharges = "0";

			// record = record + 2;
			record++;
//			setExcelHeader(excelSheet, my_style1, record++, bean.getRebate());

			PortTariffDetailsBean r = new PortTariffDetailsBean();
			r.setPortCode(bean.getPortCode());
			List<CalcTariffBean> lcalcTariff = new ArrayList<>();
			
			// ADDED BY SUNDAR FOR PORT TARIFF SEGGRAGATION
			
			List listDetailsPortExpenses = new ArrayList();
			List listDetailsTerminalExpenses = new ArrayList();
			List listDetailsOtherExpenses = new ArrayList();
			int portExpenses = 0, terminalExpenses = 0, otherExpenses = 0;

			for (int i = 0; i < listDetails.size(); i++) {

				List details = (List) listDetails.get(i);

				int lastIndex = details.size() - 1;

				if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("PORT EXPENSES")) {

					listDetailsPortExpenses.add(details);

				} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("TERMINAL/CONTAINER")) {

					listDetailsTerminalExpenses.add(details);

				} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("OTHER EXPENSES")) {

					listDetailsOtherExpenses.add(details);

				}

			}

			for (int i = 0; i < listDetailsPortExpenses.size(); i++) {

				if (portExpenses == 0) {
					setExcelHeaderPortExpenses(excelSheet, my_style1, record++, bean.getRebate());
					portExpenses = 1;
				}

				List details = (List) listDetailsPortExpenses.get(i);
				String chargeType = "";
				for (int j = 1; j < details.size() - 5; j++) {
					CalcTariffBean calcTariff = new CalcTariffBean();
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);
					if (!CommonUtil.returnEmptyForNull(String.valueOf(lsubdetails.get(0))).isEmpty()) {
						chargeType = String.valueOf(lsubdetails.get(0));
					}

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					// currency

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					String cur1 = evaluator.evaluateInCell(cell1).toString();
					String cur11 = cur1.isEmpty() || cur1 == null ? "" : cur1;
					String currencyport = cur11;

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								System.out.println(String.valueOf("Charge Type "
										+ String.valueOf(lsubdetails.get(0)) + " Port " + bean.getPortCode()));
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
							}
						}
					}
					String locval = evaluator.evaluateInCell(cell1).toString();
					String locval1 = locval.isEmpty() || locval == null ? "0" : locval;
					double locamount = Double.parseDouble(locval1);

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}
					String val = evaluator.evaluateInCell(cell1).toString();
					String val1 = val.isEmpty() || val == null ? "0" : val;
					double amount = Double.parseDouble(val1);
					double rebateamount = 0;
					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {
							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
								// val=evaluator.evaluateInCell(cell1).toString();
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
								// val=evaluator.evaluateInCell(cell1).toString();
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						}

						Servicerebatehatch = Servicerebatehatch + "+J" + record;

						rebatecost = rebatecost + "+I" + record;

						rebateamount = Double.parseDouble(evaluator.evaluateInCell(cell1).toString());
					}
					if (val != null && !val.isEmpty()) {

						calcTariff.setChargeType(chargeType);
						calcTariff.setChargeLocal(locamount);
						calcTariff.setChargeUsd(rebateamount + amount);
						calcTariff.setCurrency(currencyport);
						if (bean.getRebate() != 0) {
							calcTariff.setChargeUsd(rebateamount);
						}
						lcalcTariff.add(calcTariff);

					}

				}

			}

			for (int i = 0; i < listDetailsTerminalExpenses.size(); i++) {

				if (terminalExpenses == 0) {
					setExcelHeaderTerminalExpenses(excelSheet, my_style1, record++, bean.getRebate());
					terminalExpenses = 1;
				}

				List details = (List) listDetailsTerminalExpenses.get(i);

				String chargeType = "";
				for (int j = 1; j < details.size() - 5; j++) {
					CalcTariffBean calcTariff = new CalcTariffBean();
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);
					if (!CommonUtil.returnEmptyForNull(String.valueOf(lsubdetails.get(0))).isEmpty()) {
						chargeType = String.valueOf(lsubdetails.get(0));
					}

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					// currency

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					String cur1 = evaluator.evaluateInCell(cell1).toString();
					String cur11 = cur1.isEmpty() || cur1 == null ? "" : cur1;
					String currencyport = cur11;

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								System.out.println(String.valueOf("Charge Type "
										+ String.valueOf(lsubdetails.get(0)) + " Port " + bean.getPortCode()));
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
							}
						}
					}
					String locval = evaluator.evaluateInCell(cell1).toString();
					String locval1 = locval.isEmpty() || locval == null ? "0" : locval;
					double locamount = Double.parseDouble(locval1);

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}
					String val = evaluator.evaluateInCell(cell1).toString();
					String val1 = val.isEmpty() || val == null ? "0" : val;
					double amount = Double.parseDouble(val1);
					double rebateamount = 0;
					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {
							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
								// val=evaluator.evaluateInCell(cell1).toString();
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
								// val=evaluator.evaluateInCell(cell1).toString();
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						}

						Servicerebatehatch = Servicerebatehatch + "+J" + record;

						rebatecost = rebatecost + "+I" + record;

						rebateamount = Double.parseDouble(evaluator.evaluateInCell(cell1).toString());
					}
					if (val != null && !val.isEmpty()) {

						calcTariff.setChargeType(chargeType);
						calcTariff.setChargeLocal(locamount);
						calcTariff.setChargeUsd(rebateamount + amount);
						calcTariff.setCurrency(currencyport);
						if (bean.getRebate() != 0) {
							calcTariff.setChargeUsd(rebateamount);
						}
						lcalcTariff.add(calcTariff);

					}

				}

			}

			for (int i = 0; i < listDetailsOtherExpenses.size(); i++) {

				if (otherExpenses == 0) {
					setExcelHeaderOtherExpenses(excelSheet, my_style1, record++, bean.getRebate());
					otherExpenses = 1;
				}

				List details = (List) listDetailsOtherExpenses.get(i);

				String chargeType = "";
				for (int j = 1; j < details.size() - 5; j++) {
					CalcTariffBean calcTariff = new CalcTariffBean();
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);
					if (!CommonUtil.returnEmptyForNull(String.valueOf(lsubdetails.get(0))).isEmpty()) {
						chargeType = String.valueOf(lsubdetails.get(0));
					}

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					// currency

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					String cur1 = evaluator.evaluateInCell(cell1).toString();
					String cur11 = cur1.isEmpty() || cur1 == null ? "" : cur1;
					String currencyport = cur11;

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								System.out.println(String.valueOf("Charge Type "
										+ String.valueOf(lsubdetails.get(0)) + " Port " + bean.getPortCode()));
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
							}
						}
					}
					String locval = evaluator.evaluateInCell(cell1).toString();
					String locval1 = locval.isEmpty() || locval == null ? "0" : locval;
					double locamount = Double.parseDouble(locval1);

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}
					String val = evaluator.evaluateInCell(cell1).toString();
					String val1 = val.isEmpty() || val == null ? "0" : val;
					double amount = Double.parseDouble(val1);
					double rebateamount = 0;
					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {
							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
								// val=evaluator.evaluateInCell(cell1).toString();
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
								// val=evaluator.evaluateInCell(cell1).toString();
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						}

						Servicerebatehatch = Servicerebatehatch + "+J" + record;

						rebatecost = rebatecost + "+I" + record;

						rebateamount = Double.parseDouble(evaluator.evaluateInCell(cell1).toString());
					}
					if (val != null && !val.isEmpty()) {

						calcTariff.setChargeType(chargeType);
						calcTariff.setChargeLocal(locamount);
						calcTariff.setChargeUsd(rebateamount + amount);
						calcTariff.setCurrency(currencyport);
						if (bean.getRebate() != 0) {
							calcTariff.setChargeUsd(rebateamount);
						}
						lcalcTariff.add(calcTariff);

					}

				}

			}

			/*for (int i = 0; i < listDetails.size(); i++) {

				List details = (List) listDetails.get(i);

				String chargeType = "";
				for (int j = 1; j < details.size() - 4; j++) {
					CalcTariffBean calcTariff = new CalcTariffBean();
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);
					if (!CommonUtil.returnEmptyForNull(String.valueOf(lsubdetails.get(0))).isEmpty()) {
						chargeType = String.valueOf(lsubdetails.get(0));
					}

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));
					
					//currency

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));
					
					
				
					
				

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}
					
					
					String cur1 = evaluator.evaluateInCell(cell1).toString();
					String cur11 = cur1.isEmpty() || cur1 == null ? "" : cur1;
					String currencyport = cur11;

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 3)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") )
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3")  || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode()+" :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								System.out.println(String.valueOf("Charge Type " +String.valueOf(lsubdetails.get(0))+" Port "+bean.getPortCode()));
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
							}
						}
					}
					String locval = evaluator.evaluateInCell(cell1).toString();
					String locval1 = locval.isEmpty() || locval == null ? "0" : locval;
					double locamount = Double.parseDouble(locval1);

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") )
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4") || bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}
					String val = evaluator.evaluateInCell(cell1).toString();
					String val1 = val.isEmpty() || val == null ? "0" : val;
					double amount = Double.parseDouble(val1);
					double rebateamount = 0;
					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {
							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
								// val=evaluator.evaluateInCell(cell1).toString();
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*" + (100-bean.getRebate()) + "%,2)) ");
								// val=evaluator.evaluateInCell(cell1).toString();
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*" + bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						}
						
						
						Servicerebatehatch = Servicerebatehatch + "+J" + record;

						rebatecost = rebatecost + "+I" + record;

						rebateamount = Double.parseDouble(evaluator.evaluateInCell(cell1).toString());
					}
					if (val != null && !val.isEmpty()) {

						calcTariff.setChargeType(chargeType);
						calcTariff.setChargeLocal(locamount);
						calcTariff.setChargeUsd(rebateamount + amount);
						calcTariff.setCurrency(currencyport);
						   if(bean.getRebate()!=0){
		            		   calcTariff.setChargeUsd(rebateamount);
		            	   }
						lcalcTariff.add(calcTariff);

					}

				}

			}*/

			Row row2 = excelSheet.createRow((short) record++);
			sno = 1;

			Cell cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue(String.valueOf("GST"));

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			String GSTlocal = "";
			String GST = "";
			HSSFFormulaEvaluator formulaEval = workbook.getCreationHelper().createFormulaEvaluator();
			if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",0)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else {
				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			}

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {
				String setdata = "G" + record + "/" + 3.67;
				cell1.setCellFormula("round(" + setdata + ",0)");
				GST = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				String setdata = "G" + record + "/" + 3.75;
				cell1.setCellFormula("round(" + setdata + ",2)");
				GST = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GST = formulaEval.evaluate(cell1).formatAsString();

			} else {*/
				cell1.setCellFormula("round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GST = formulaEval.evaluate(cell1).formatAsString();

				System.out.println("GST" + GST);
				System.out.println("GSTlocal" + GSTlocal);
				bean.setGST(Double.valueOf(GST));
				bean.setGSTlocal(Double.valueOf(GSTlocal));
//			}

			TotalCalculation = TotalCalculation + "+G" + record;
			TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

			if (bean.getRebate() != 0) {

				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula("IF(H" + record + "=\"\",0,round((" + Servicerebate + ")*" + bean.getServiceTax() + "/" + 100 + ",2)) ");

				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula("round((" + hatchgearcharges + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				Servicerebatehatch = Servicerebatehatch + "+J" + record;

				rebatecost = rebatecost + "+I" + record;

			}

			Row row3 = excelSheet.createRow((short) record++);
			sno = 1;

			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue(String.valueOf("TOTAL"));

			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

				cell1.setCellFormula("round(" + TotalCalculation + ",0)");

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") ) {

				 Date arrival= convertStringToDate(bean.getArrivalDate());
				 Date conditionalDate = convertStringToDate("01/01/2019");
				 
				 if( arrival.after(conditionalDate) || arrival.equals(conditionalDate)){
					 cell1.setCellFormula("round(" + TotalCalculation + ",2)");
				 }else if (arrival.before(conditionalDate)){
					 cell1.setCellFormula("round(IF((" + TotalCalculation + ")<11100," + (TotalCalculation) + "," + (11100 + "+" + KHFTotalCalculation) + "),2)");
				 }
				 
			} else {
				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			}

			bean.setTotal(Double.parseDouble(evaluator.evaluateInCell(cell1).toString()));
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {
				String data = "G" + record + "/" + 3.67;
				cell1.setCellFormula("round(" + data + ",0)");

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				String data = "G" + record + "/" + 3.75;
				cell1.setCellFormula("round(" + data + ",2)");

			} else if (bean.getPortCode().equals("OMSOH")) {
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",0)");

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",2)");

			} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") ) {
				double val = 11100 / 3.67;
				cell1.setCellFormula("round(G" + record + "/" + 3.67 + ",2)");
			} else {*/
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",2)");

			/*}*/
			bean.setTotalUsd(Double.parseDouble(evaluator.evaluateInCell(cell1).toString()));
			double rebate = 0.0;
			double remainingrebate = 0.0;

			if (bean.getRebate() != 0) {

				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style4);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula(rebatecost);

				rebate = Double.parseDouble(evaluator.evaluateInCell(cell1).toString());

				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style4);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula(Servicerebatehatch);
				remainingrebate = Double.parseDouble(evaluator.evaluateInCell(cell1).toString());

				bean.setTotalUsd(remainingrebate);
			}

			bean.setCalcTariff(lcalcTariff);

			objlist.add(bean);
		}
		
		fileName = writeExcel(workbook, path, voyage);
		
		}catch(Exception e) {
			e.printStackTrace();
		}

		
		/*PortTariffDetailExcelDAOImpl.jeacall2=false;
		PortTariffDetailExcelDAOImpl.jeacall3=false;*/
		
		return objlist;

	}
	@Override
	public List<List> portTariffTest1(String voyage, String vessel, String port, String portseq,String expense) throws CustomException {


		// Blank workbook
		List<Object> totallist = new ArrayList<>();
		List<List> resultlist = new ArrayList<>();
		
		
		String manaulCalcParam="";
		List<PortTariffDetailsBean> list = objPortTariffDetailExcelDAO.getPortDetails(vessel, voyage,  manaulCalcParam);
		for (PortTariffDetailsBean bean : list) {
			if (bean.getPortCode().equals(port) && bean.getPortseq().equals(portseq)) {
				int record = 3, sno = 1;

				String slabdda = objPortTariffDetailExcelDAO.getExcelHeading(bean);
				String slab[] = slabdda.split(",");

				HashSet lhm = new HashSet();
				for (int i = 0; i < slab.length; i++) {
					if (slab[i] != null && !slab[i].isEmpty()) {
						lhm.add(slab[i]);
					}

				}
				totallist.add("");
				totallist.add("VESSEL");

				totallist.add(vessel);

				totallist.add("VOYAGE");

				totallist.add(voyage);

				totallist.add("");
				totallist.add("");
				totallist.add("");

				resultlist.add(totallist);

				totallist = new ArrayList();
				totallist.add("");
				totallist.add("ARRIVAL");

				totallist.add(bean.getArrivalDate());

				totallist.add("BERTHED ON");

				totallist.add(bean.getBerthedDate());

				resultlist.add(totallist);

				totallist = new ArrayList();
				totallist.add("");
				totallist.add("SAILED ON");

				totallist.add(bean.getDepartureDate());

				totallist.add("");
				totallist.add("");
				totallist.add("");

				resultlist.add(totallist);

				totallist = new ArrayList();
				totallist.add("");
				HashMap map = new HashMap();
				record++;
				for (Object temp : lhm) {

					if (!isNumeric(String.valueOf(temp))) {

						String data = "";
						if (sno > 4) {
							totallist.add("");
							totallist.add("");
							totallist.add("");
							totallist.add("");
							resultlist.add(totallist);
							totallist = new ArrayList();
							totallist.add("");
							sno = 1;
							record++;
						}

						if (sno == 1) {
							data = "C";
						}
						if (sno == 3) {
							data = "E";
						}

						totallist.add(temp);
						sno++;

						totallist.add(getSlabonvalues(bean, String.valueOf(temp), bean.getPortCode()));

						sno++;
						map.put(String.valueOf(temp), data + record);

					}

				}

				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				resultlist.add(totallist);
				record++;
				totallist = new ArrayList();
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				resultlist.add(totallist);

				record++;
				totallist = new ArrayList();
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				resultlist.add(totallist);
				record++;
				totallist = new ArrayList();
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("Currency");
				totallist.add("Ex Rate");
				totallist.add("Local");
				totallist.add("USD");
				resultlist.add(totallist);
				List listDetails = new ArrayList();
				if (bean.getPortCode().trim().equals("KWSAA") || bean.getPortCode().trim().equals("KWSWK") || bean.getPortCode().trim().equals("KWKWI")) {
					
					

					listDetails = objPortTariffDetailExcelDAO.getSHBSHKPorttariff1(bean, map,expense);
				} else if (bean.getPortCode().trim().equals("OMSOH")) {
					
					
					

					listDetails = objPortTariffDetailExcelDAO.getSOHARPorttariff1(bean, map,expense);
				} else if (bean.getPortCode().trim().equals("UQR") || bean.getPortCode().trim().equals("IQBGT") || bean.getPortCode().trim().equals("IQUQC") || bean.getPortCode().trim().equals("IQSS")
						|| bean.getPortCode().trim().equals("IQSK") || bean.getPortCode().trim().equals("IQSG") || bean.getPortCode().trim().equals("IQKAZ")
						|| bean.getPortCode().trim().equals("ICT") || bean.getPortCode().trim().equals("IQSP") || bean.getPortCode().trim().equals("BMT")) {
					
					
					

					listDetails = objPortTariffDetailExcelDAO.getUQRIQSKPorttariff1(bean, map,expense);

				} else if (bean.getPortCode().trim().equals("SAGT") || bean.getPortCode().trim().equals("JCT") || bean.getPortCode().trim().equals("CICT")) {
					
					

					listDetails = objPortTariffDetailExcelDAO.getCMBPorttariff1(bean, map,expense);
				} else {
					listDetails = objPortTariffDetailExcelDAO.getNewPorttariff1(bean, map,expense);
				}

				String ServiceCalculation = "0";
				String TotalCalculation = "0";
				String ServiceCalculationUSD = "0";
				String TotalCalculationUSD = "0";
				String KHFTotalCalculation = "0";
				String KHFTotalCalculationUSD = "0";
				
				// ADDED BY SUNDAR FOR PORT TARIFF SEGGRAGATION
				
				List listDetailsPortExpenses = new ArrayList();
				List listDetailsTerminalExpenses = new ArrayList();
				List listDetailsOtherExpenses = new ArrayList();
				int portExpenses = 0, terminalExpenses = 0, otherExpenses = 0;

				for (int i = 0; i < listDetails.size(); i++) {

					List details = (List) listDetails.get(i);

					int lastIndex = details.size() - 1;

					if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("PORT EXPENSES")) {

						listDetailsPortExpenses.add(details);

					} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("TERMINAL/CONTAINER")) {

						listDetailsTerminalExpenses.add(details);

					} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("OTHER EXPENSES")) {

						listDetailsOtherExpenses.add(details);

					}

				}

				for (int i = 0; i < listDetailsPortExpenses.size(); i++) {

					List details = (List) listDetailsPortExpenses.get(i);

					for (int j = 1; j < details.size() - 5; j++) {
						record++;
						List lsubdetails = (List) details.get(j);

						totallist = new ArrayList();
						totallist.add("");
						totallist.add(String.valueOf(lsubdetails.get(0)));

						totallist.add(String.valueOf(lsubdetails.get(2)));

						totallist.add(String.valueOf(lsubdetails.get(1)));
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(0)));
						}
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(details.size() - 4)));
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculation = ServiceCalculation + "+G" + record;

							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
							}

							TotalCalculation = TotalCalculation + "+G" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
								}
							}
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {
							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
							}

							TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
									|| bean.getPortCode().equals("OMSOH")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",2)");
								}
							}

						}
						resultlist.add(totallist);
					}

				}

				for (int i = 0; i < listDetailsTerminalExpenses.size(); i++) {

					List details = (List) listDetailsTerminalExpenses.get(i);

					for (int j = 1; j < details.size() - 5; j++) {
						record++;
						List lsubdetails = (List) details.get(j);

						totallist = new ArrayList();
						totallist.add("");
						totallist.add(String.valueOf(lsubdetails.get(0)));

						totallist.add(String.valueOf(lsubdetails.get(2)));

						totallist.add(String.valueOf(lsubdetails.get(1)));
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(0)));
						}
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(details.size() - 4)));
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculation = ServiceCalculation + "+G" + record;

							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
							}

							TotalCalculation = TotalCalculation + "+G" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
								}
							}
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {
							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
							}

							TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
									|| bean.getPortCode().equals("OMSOH")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",2)");
								}
							}

						}
						resultlist.add(totallist);
					}

				}

				for (int i = 0; i < listDetailsOtherExpenses.size(); i++) {

					List details = (List) listDetailsOtherExpenses.get(i);

					for (int j = 1; j < details.size() - 5; j++) {
						record++;
						List lsubdetails = (List) details.get(j);

						totallist = new ArrayList();
						totallist.add("");
						totallist.add(String.valueOf(lsubdetails.get(0)));

						totallist.add(String.valueOf(lsubdetails.get(2)));

						totallist.add(String.valueOf(lsubdetails.get(1)));
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(0)));
						}
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(details.size() - 4)));
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculation = ServiceCalculation + "+G" + record;

							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
							}

							TotalCalculation = TotalCalculation + "+G" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
								}
							}
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {
							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
							}

							TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
									|| bean.getPortCode().equals("OMSOH")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",2)");
								}
							}

						}
						resultlist.add(totallist);
					}

				}

				/*for (int i = 0; i < listDetails.size(); i++) {

					List details = (List) listDetails.get(i);

					for (int j = 1; j < details.size() - 4; j++) {
						record++;
						List lsubdetails = (List) details.get(j);

						totallist = new ArrayList();
						totallist.add("");
						totallist.add(String.valueOf(lsubdetails.get(0)));

						totallist.add(String.valueOf(lsubdetails.get(2)));

						totallist.add(String.valueOf(lsubdetails.get(1)));
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(0)));
						}
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(details.size() - 3)));
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculation = ServiceCalculation + "+G" + record;

							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") )
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
											.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
							}

							TotalCalculation = TotalCalculation + "+G" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
								}
							}
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {
							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") )
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
											.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
							}

							TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3")  || bean.getPortCode().equals("AEJE4") || bean.getPortCode().equals("OMSOH")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",2)");
								}
							}

						}
						resultlist.add(totallist);
					}

				}*/
				record++;
				totallist = new ArrayList();
				totallist.add("");
				//totallist.add(String.valueOf("GST"));

			//	totallist.add("");

			//	totallist.add("");

			//	totallist.add("");

				//totallist.add("");

				/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

					totallist.add("=round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",0)");

				} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

					totallist.add("=round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");

				} else if (bean.getPortCode().equals("BHBAH")) {
					totallist.add("=round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");

				} else {
					totallist.add("=round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");

				}

				if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {
					String setdata = "G" + record + "/" + 3.67;
					totallist.add("=round(" + setdata + ",0)");

				} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

					String setdata = "G" + record + "/" + 3.75;
					totallist.add("=round(" + setdata + ",2)");

				} else if (bean.getPortCode().equals("BHBAH")) {
					totallist.add("=round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				} else {
					totallist.add("=round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				}

				resultlist.add(totallist);

				TotalCalculation = TotalCalculation + "+G" + record;
				TotalCalculationUSD = TotalCalculationUSD + "+H" + record;
				record++;
				totallist = new ArrayList();*/
				//totallist.add("");
				//totallist.add(String.valueOf("TOTAL"));

				//totallist.add("");

				//totallist.add("");

				//totallist.add("");

				//totallist.add("");

				/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

					totallist.add("=round(" + TotalCalculation + ",0)");

				} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

					totallist.add("=round(" + TotalCalculation + ",2)");

				} else if (bean.getPortCode().equals("BHBAH")) {
					totallist.add("=round(" + TotalCalculation + ",2)");

				} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") ) {

					//totallist.add("=round(IF((" + TotalCalculation + ")<11100," + (TotalCalculation) + "," + (11100 + "+" + KHFTotalCalculation) + "),2)");
					
					 Date arrival= convertStringToDate(bean.getArrivalDate());
					 Date conditionalDate = convertStringToDate("01/01/2019");
					 
					 if( arrival.after(conditionalDate) || arrival.equals(conditionalDate)){
						 totallist.add("round(" + TotalCalculation + ",2)");
					 }else if (arrival.before(conditionalDate)){
						 totallist.add("round(IF((" + TotalCalculation + ")<11100," + (TotalCalculation) + "," + (11100 + "+" + KHFTotalCalculation) + "),2)");
					 }
					 
				} else {
					totallist.add("=round(" + TotalCalculation + ",2)");

				}

				if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {
					String data = "G" + record + "/" + 3.67;
					totallist.add("=round(" + data + ",0)");

				} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

					String data = "G" + record + "/" + 3.75;
					totallist.add("=round(" + data + ",2)");

				} else if (bean.getPortCode().equals("OMSOH")) {
					totallist.add("=round(" + TotalCalculationUSD + ",0)");

				} else if (bean.getPortCode().equals("BHBAH")) {
					totallist.add("=round(" + TotalCalculationUSD + ",2)");

				} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") ) {
					double val = 11100 / 3.67;
					totallist.add("=round(G" + record + "/" + 3.67 + ",2)");
				} else {
					totallist.add("=round(" + TotalCalculationUSD + ",2)");

				}*/
				resultlist.add(totallist);
			}

		}
		
	/*	PortTariffDetailExcelDAOImpl.jeacall2=false;
		PortTariffDetailExcelDAOImpl.jeacall3=false;*/
		
		

		return resultlist;
	
	}
	@Override
	public List<List> portTariffTest(String flag,String acctHdCode,String voyage, String vessel, String port, String portseq,String manaulCalcParam) throws CustomException {

		// Blank workbook
		List<Object> totallist = new ArrayList<>();
		List<List> resultlist = new ArrayList<>();
		List<PortTariffDetailsBean> objlist = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		
		// ADDED BY SUNDAR FOR EGYPT PORTS (PORT TARIFF UPDATE AT EGALI AND EGEDK) -- (PORT TARIFF NEW Request - UQR - TT2500024)

		int countAudit = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EGYPT_PORT_COUNT, Integer.class,
				voyage.trim());

		if (countAudit > 0) {
			refreshPortTariff(ConfigurationProps.exportFilesPath, voyage, vessel, objlist, true);
			String userId = "M001";
			jdbcTemplate.update(PortTariffDetailsQueryUtil.DELETE_TARIFF_VESSEL, new Object[] { vessel, voyage });
			int i = 0;
			for (PortTariffDetailsBean bean : objlist) {
				String tariffcode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.TARIFF_CODE, String.class);
				tariffcode = tariffcode + i;
				if ("RITA-0003".equalsIgnoreCase(voyage) && "AEJE1".equalsIgnoreCase(bean.getPortCode())
						&& "1".equalsIgnoreCase(bean.getPortseq().trim())) {
					bean.setTotalUsd(7176);
				}
				if ("CHAR-0003".equalsIgnoreCase(voyage) && "INCOK".equalsIgnoreCase(bean.getPortCode())
						&& "8".equalsIgnoreCase(bean.getPortseq().trim())) {
				} else if ("NVER-0002".equalsIgnoreCase(voyage) && "INCOK".equalsIgnoreCase(bean.getPortCode())
						&& "5".equalsIgnoreCase(bean.getPortseq().trim())) {
				} else {
					jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_TARIFF_HDR,
							new Object[] { tariffcode, bean.getPortCode(), bean.getVesselCode(), bean.getVoyageCode(),
									Integer.parseInt(bean.getPortseq().trim()), bean.getExchangeRate(), bean.getTotal(),
									bean.getTotalUsd(), bean.getArrivalDate(), bean.getDepartureDate(),
									bean.getBerthedDate(), bean.getGRT(), bean.getNRT(), bean.getLOA(),
									bean.getNOMOVES(), bean.getHATCHCOVER(), bean.getTugBerthNo(),
									bean.getTugUnberthNo(), bean.getTugHrsBerth(), bean.getTugHrsUnberth(),
									bean.getLOADTONS(), bean.getDISTONS(), bean.getGEARBOX(), bean.getNOHRS(),
									userId });
					i++;
				}
			}
			objlist = new ArrayList<>();
		}

		// END
		
		List<PortTariffDetailsBean> list = objPortTariffDetailExcelDAO.getPortDetails(vessel, voyage,manaulCalcParam);
		for (PortTariffDetailsBean bean : list) {
			if (bean.getPortCode().equals(port) && bean.getPortseq().equals(portseq)) {
				int record = 3, sno = 1;

				String slabdda = objPortTariffDetailExcelDAO.getExcelHeading(bean);
				String slab[] = slabdda.split(",");

				HashSet lhm = new HashSet();
				for (int i = 0; i < slab.length; i++) {
					if (slab[i] != null && !slab[i].isEmpty()) {
						lhm.add(slab[i]);
					}

				}
				totallist.add("");
				totallist.add("VESSEL");

				totallist.add(vessel);

				totallist.add("VOYAGE");

				totallist.add(voyage);

				totallist.add("");
				totallist.add("");
				totallist.add("");

				resultlist.add(totallist);

				totallist = new ArrayList();
				totallist.add("");
				totallist.add("ARRIVAL");

				totallist.add(bean.getArrivalDate());

				totallist.add("BERTHED ON");

				totallist.add(bean.getBerthedDate());

				resultlist.add(totallist);

				totallist = new ArrayList();
				totallist.add("");
				totallist.add("SAILED ON");

				totallist.add(bean.getDepartureDate());

				totallist.add("");
				totallist.add("");
				totallist.add("");

				resultlist.add(totallist);

				totallist = new ArrayList();
				totallist.add("");
				HashMap map = new HashMap();
				record++;
				for (Object temp : lhm) {

					if (!isNumeric(String.valueOf(temp))) {

						String data = "";
						if (sno > 4) {
							totallist.add("");
							totallist.add("");
							totallist.add("");
							totallist.add("");
							resultlist.add(totallist);
							totallist = new ArrayList();
							totallist.add("");
							sno = 1;
							record++;
						}

						if (sno == 1) {
							data = "C";
						}
						if (sno == 3) {
							data = "E";
						}

						totallist.add(temp);
						sno++;

						totallist.add(getSlabonvalues(bean, String.valueOf(temp), bean.getPortCode()));

						sno++;
						map.put(String.valueOf(temp), data + record);

					}

				}

				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				resultlist.add(totallist);
				record++;
				totallist = new ArrayList();
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				resultlist.add(totallist);

				record++;
				totallist = new ArrayList();
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				resultlist.add(totallist);
				record++;
				totallist = new ArrayList();
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("Currency");
				totallist.add("Ex Rate");
				totallist.add("Local");
				totallist.add("USD");
				resultlist.add(totallist);
				List listDetails = new ArrayList();
				if (bean.getPortCode().trim().equals("KWSAA") || bean.getPortCode().trim().equals("KWSWK") || bean.getPortCode().trim().equals("KWKWI")) {
					
					

					listDetails = objPortTariffDetailExcelDAO.getSHBSHKPorttariff(bean, map);
				} else if (bean.getPortCode().trim().equals("OMSOH")) {
					
					
					

					listDetails = objPortTariffDetailExcelDAO.getSOHARPorttariff(bean, map);
				} else if (bean.getPortCode().trim().equals("UQR") || bean.getPortCode().trim().equals("IQBGT") || bean.getPortCode().trim().equals("IQUQC") || bean.getPortCode().trim().equals("IQSS")
						|| bean.getPortCode().trim().equals("IQSK") || bean.getPortCode().trim().equals("IQSG") || bean.getPortCode().trim().equals("IQKAZ")
						|| bean.getPortCode().trim().equals("ICT") || bean.getPortCode().trim().equals("IQSP") || bean.getPortCode().trim().equals("BMT")) {
					
					
					

					listDetails = objPortTariffDetailExcelDAO.getUQRIQSKPorttariff(bean, map, false);

				} else if (bean.getPortCode().trim().equals("SAGT") || bean.getPortCode().trim().equals("JCT") || bean.getPortCode().trim().equals("CICT")) {
					
					

					listDetails = objPortTariffDetailExcelDAO.getCMBPorttariff(bean, map);
				} else {
					listDetails = objPortTariffDetailExcelDAO.getNewPorttariff(bean, map, false);
				}

				String ServiceCalculation = "0";
				String TotalCalculation = "0";
				String ServiceCalculationUSD = "0";
				String TotalCalculationUSD = "0";
				String KHFTotalCalculation = "0";
				String KHFTotalCalculationUSD = "0";
				
				// ADDED BY SUNDAR FOR PORT TARIFF SEGGRAGATION
				
				List listDetailsPortExpenses = new ArrayList();
				List listDetailsTerminalExpenses = new ArrayList();
				List listDetailsOtherExpenses = new ArrayList();
				int portExpenses = 0, terminalExpenses = 0, otherExpenses = 0;

				for (int i = 0; i < listDetails.size(); i++) {

					List details = (List) listDetails.get(i);

					int lastIndex = details.size() - 1;

					if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("PORT EXPENSES")) {

						listDetailsPortExpenses.add(details);

					} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("TERMINAL/CONTAINER")) {

						listDetailsTerminalExpenses.add(details);

					} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("OTHER EXPENSES")) {

						listDetailsOtherExpenses.add(details);

					}

				}

				for (int i = 0; i < listDetailsPortExpenses.size(); i++) {

					List details = (List) listDetailsPortExpenses.get(i);

					for (int j = 1; j < details.size() - 5; j++) {
						record++;
						List lsubdetails = (List) details.get(j);

						totallist = new ArrayList();
						totallist.add("");
						totallist.add(String.valueOf(lsubdetails.get(0)));

						totallist.add(String.valueOf(lsubdetails.get(2)));

						totallist.add(String.valueOf(lsubdetails.get(1)));
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(0)));
						}
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(details.size() - 4)));
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculation = ServiceCalculation + "+G" + record;

							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
							}

							TotalCalculation = TotalCalculation + "+G" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
								}
							}
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {
							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
							}

							TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
									|| bean.getPortCode().equals("OMSOH")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",2)");
								}
							}

						}
						resultlist.add(totallist);
					}

				}

				for (int i = 0; i < listDetailsTerminalExpenses.size(); i++) {

					List details = (List) listDetailsTerminalExpenses.get(i);

					for (int j = 1; j < details.size() - 5; j++) {
						record++;
						List lsubdetails = (List) details.get(j);

						totallist = new ArrayList();
						totallist.add("");
						totallist.add(String.valueOf(lsubdetails.get(0)));

						totallist.add(String.valueOf(lsubdetails.get(2)));

						totallist.add(String.valueOf(lsubdetails.get(1)));
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(0)));
						}
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(details.size() - 4)));
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculation = ServiceCalculation + "+G" + record;

							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
							}

							TotalCalculation = TotalCalculation + "+G" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
								}
							}
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {
							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
							}

							TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
									|| bean.getPortCode().equals("OMSOH")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",2)");
								}
							}

						}
						resultlist.add(totallist);
					}

				}

				for (int i = 0; i < listDetailsOtherExpenses.size(); i++) {

					List details = (List) listDetailsOtherExpenses.get(i);

					for (int j = 1; j < details.size() - 5; j++) {
						record++;
						List lsubdetails = (List) details.get(j);

						totallist = new ArrayList();
						totallist.add("");
						totallist.add(String.valueOf(lsubdetails.get(0)));

						totallist.add(String.valueOf(lsubdetails.get(2)));

						totallist.add(String.valueOf(lsubdetails.get(1)));
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(0)));
						}
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(details.size() - 4)));
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculation = ServiceCalculation + "+G" + record;

							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
							}

							TotalCalculation = TotalCalculation + "+G" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
								}
							}
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {
							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
							}

							TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
									|| bean.getPortCode().equals("OMSOH")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",2)");
								}
							}

						}
						resultlist.add(totallist);
					}

				}

				/*for (int i = 0; i < listDetails.size(); i++) {

					List details = (List) listDetails.get(i);

					for (int j = 1; j < details.size() - 4; j++) {
						record++;
						List lsubdetails = (List) details.get(j);

						totallist = new ArrayList();
						totallist.add("");
						totallist.add(String.valueOf(lsubdetails.get(0)));

						totallist.add(String.valueOf(lsubdetails.get(2)));

						totallist.add(String.valueOf(lsubdetails.get(1)));
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(0)));
						}
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(details.size() - 3)));
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculation = ServiceCalculation + "+G" + record;

							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") )
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
											.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
							}

							TotalCalculation = TotalCalculation + "+G" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
								}
							}
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {
							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") )
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
											.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
							}

							TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3")  || bean.getPortCode().equals("AEJE4") || bean.getPortCode().equals("OMSOH")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",2)");
								}
							}

						}
						resultlist.add(totallist);
					}

				}*/
				record++;
				totallist = new ArrayList();
				totallist.add("");
				totallist.add(String.valueOf("GST"));

				totallist.add("");

				totallist.add("");

				totallist.add("");

				totallist.add("");

				if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

					totallist.add("=round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",0)");

				} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

					totallist.add("=round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");

				} else if (bean.getPortCode().equals("BHBAH")) {
					totallist.add("=round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");

				} else {
					totallist.add("=round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");

				}

				/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {
					String setdata = "G" + record + "/" + 3.67;
					totallist.add("=round(" + setdata + ",0)");

				} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

					String setdata = "G" + record + "/" + 3.75;
					totallist.add("=round(" + setdata + ",2)");

				} else if (bean.getPortCode().equals("BHBAH")) {
					totallist.add("=round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				} else {*/
					totallist.add("=round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				//}

				resultlist.add(totallist);

				TotalCalculation = TotalCalculation + "+G" + record;
				TotalCalculationUSD = TotalCalculationUSD + "+H" + record;
				record++;
				totallist = new ArrayList();
				totallist.add("");
				totallist.add(String.valueOf("TOTAL"));

				totallist.add("");

				totallist.add("");

				totallist.add("");

				totallist.add("");

				if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

					totallist.add("=round(" + TotalCalculation + ",0)");

				} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

					totallist.add("=round(" + TotalCalculation + ",2)");

				} else if (bean.getPortCode().equals("BHBAH")) {
					totallist.add("=round(" + TotalCalculation + ",2)");

				} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") ) {

					//totallist.add("=round(IF((" + TotalCalculation + ")<11100," + (TotalCalculation) + "," + (11100 + "+" + KHFTotalCalculation) + "),2)");
					
					 Date arrival= convertStringToDate(bean.getArrivalDate());
					 Date conditionalDate = convertStringToDate("01/01/2019");
					 
					 if( arrival.after(conditionalDate) || arrival.equals(conditionalDate)){
						 totallist.add("=round(" + TotalCalculation + ",2)");
					 }else if (arrival.before(conditionalDate)){
						 totallist.add("=round(IF((" + TotalCalculation + ")<11100," + (TotalCalculation) + "," + (11100 + "+" + KHFTotalCalculation) + "),2)");
					 }
					 
				} else {
					totallist.add("=round(" + TotalCalculation + ",2)");

				}
				String  gAmount = "" ; 
				String  gAmount1 = "" ; 
				/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {
					String data = "G" + record + "/" + 3.67;
					totallist.add("=round(" + data + ",0)");
					gAmount=data;

				} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

					String data = "G" + record + "/" + 3.75;
					totallist.add("=round(" + data + ",2)");
					gAmount=data;

				} else if (bean.getPortCode().equals("OMSOH")) {
					totallist.add("=round(" + TotalCalculationUSD + ",0)");
					gAmount=TotalCalculationUSD;

				} else if (bean.getPortCode().equals("BHBAH")) {
					totallist.add("=round(" + TotalCalculationUSD + ",2)");
					gAmount=TotalCalculationUSD;

				} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") ) {
					double val = 11100 / 3.67;
					totallist.add("=round(G" + record + "/" + 3.67 + ",2)");
					gAmount="G" + record + "/" + 3.67 + "";
				} else {*/
					totallist.add("=round(" + TotalCalculationUSD + ",2)");
					gAmount=TotalCalculationUSD;

				/*}*/
 				resultlist.add(totallist);
				if(flag.contains("yes")){
					record++;
								totallist = new ArrayList();
				totallist.add("");
				totallist.add("");
				totallist.add("");
                totallist.add("");
				totallist.add("");
				totallist.add("");
                totallist.add("");
				totallist.add("");
               

				resultlist.add(totallist);
				PortTariffDetailsResultBean bean2 = new PortTariffDetailsResultBean();
				bean2 = objPortTariffDetailExcelDAO.getamount(acctHdCode,voyage,port,portseq);
				totallist = new ArrayList();
				totallist.add("");
				totallist.add("");
				totallist.add("");
                totallist.add("");
				totallist.add("");
				totallist.add("");
                totallist.add("Invoice No");
				totallist.add("Amount");
               

				resultlist.add(totallist);
				for(PortTariffDetailsBean    invList :bean2.getlPortTariffBean()) {
					totallist = new ArrayList();
					totallist.add("");
					totallist.add("");
					totallist.add("");
					totallist.add("");
					totallist.add("");
					totallist.add("");
					totallist.add(invList.getInvoiceNo());
					totallist.add(invList.getBcAmount());


					resultlist.add(totallist);
				}				
				totallist = new ArrayList();

				totallist.add("");
				totallist.add("");
				totallist.add("");
                totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("Allocated Amount ");
				totallist.add(bean2.getAmount());
               resultlist.add(totallist);
				
               
               totallist = new ArrayList();
				totallist.add("");
				totallist.add("");
				totallist.add("");
                totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("Balance Amount");
		         String  str=String.valueOf(bean2.getAmount());
/*if(gAmount1.equalsIgnoreCase(null) || gAmount1.equalsIgnoreCase("")) {
	totallist.add("=round("+gAmount+" - "+bean2.getAmount()+",2)" );

}else {*/
	totallist.add("=round(" + gAmount + " - "+bean2.getAmount()+",2)");

//}
     resultlist.add(totallist); 
				}
				
			}

		}
		
	/*	PortTariffDetailExcelDAOImpl.jeacall2=false;
		PortTariffDetailExcelDAOImpl.jeacall3=false;*/
		
		

		return resultlist;
	}

	
	@Override
	public List<List> portTariffTestNew(PortTariffDetailsBean objPortTariffDetailsBean) throws CustomException {

		// Blank workbook
		List<Object> totallist = new ArrayList<>();
		List<List> resultlist = new ArrayList<>();
		List<PortTariffDetailsBean> objlist = new ArrayList<>();
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		
		// ADDED BY SUNDAR FOR EGYPT PORTS (PORT TARIFF UPDATE AT EGALI AND EGEDK) -- (PORT TARIFF NEW Request - UQR - TT2500024)

		int countAudit = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EGYPT_PORT_COUNT, Integer.class,
				objPortTariffDetailsBean.getVoyageCode().trim());

		if (countAudit > 0) {
			refreshPortTariff(ConfigurationProps.exportFilesPath, objPortTariffDetailsBean.getVoyageCode().trim(),
					objPortTariffDetailsBean.getVesselCode().trim(), objlist, true);
			String userId = "M001";
			jdbcTemplate.update(PortTariffDetailsQueryUtil.DELETE_TARIFF_VESSEL, new Object[] {
					objPortTariffDetailsBean.getVesselCode().trim(), objPortTariffDetailsBean.getVoyageCode().trim() });
			int i = 0;
			for (PortTariffDetailsBean bean : objlist) {
				String tariffcode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.TARIFF_CODE, String.class);
				tariffcode = tariffcode + i;
				if ("RITA-0003".equalsIgnoreCase(objPortTariffDetailsBean.getVoyageCode().trim())
						&& "AEJE1".equalsIgnoreCase(bean.getPortCode())
						&& "1".equalsIgnoreCase(bean.getPortseq().trim())) {
					bean.setTotalUsd(7176);
				}
				if ("CHAR-0003".equalsIgnoreCase(objPortTariffDetailsBean.getVoyageCode().trim())
						&& "INCOK".equalsIgnoreCase(bean.getPortCode())
						&& "8".equalsIgnoreCase(bean.getPortseq().trim())) {
				} else if ("NVER-0002".equalsIgnoreCase(objPortTariffDetailsBean.getVoyageCode().trim())
						&& "INCOK".equalsIgnoreCase(bean.getPortCode())
						&& "5".equalsIgnoreCase(bean.getPortseq().trim())) {
				} else {
					jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_TARIFF_HDR,
							new Object[] { tariffcode, bean.getPortCode(), bean.getVesselCode(), bean.getVoyageCode(),
									Integer.parseInt(bean.getPortseq().trim()), bean.getExchangeRate(), bean.getTotal(),
									bean.getTotalUsd(), bean.getArrivalDate(), bean.getDepartureDate(),
									bean.getBerthedDate(), bean.getGRT(), bean.getNRT(), bean.getLOA(),
									bean.getNOMOVES(), bean.getHATCHCOVER(), bean.getTugBerthNo(),
									bean.getTugUnberthNo(), bean.getTugHrsBerth(), bean.getTugHrsUnberth(),
									bean.getLOADTONS(), bean.getDISTONS(), bean.getGEARBOX(), bean.getNOHRS(),
									userId });
					i++;
				}
			}
			objlist = new ArrayList<>();
		}

		// END
		

		List<PortTariffDetailsBean> list = objPortTariffDetailExcelDAO.getPortDetailsNewCalc(  objPortTariffDetailsBean );
		for (PortTariffDetailsBean bean : list) {
			if (bean.getPortCode().equals(objPortTariffDetailsBean.getPortCode()) && bean.getPortseq().equals(objPortTariffDetailsBean.getPortseq())) {
				int record = 3, sno = 1;

				String slabdda = objPortTariffDetailExcelDAO.getExcelHeading(bean);
				String slab[] = slabdda.split(",");

				HashSet lhm = new HashSet();
				for (int i = 0; i < slab.length; i++) {
					if (slab[i] != null && !slab[i].isEmpty()) {
						lhm.add(slab[i]);
					}

				}
				totallist.add("");
				totallist.add("VESSEL");

				totallist.add(objPortTariffDetailsBean.getVesselCode());

				totallist.add("VOYAGE");

				totallist.add(objPortTariffDetailsBean.getVoyageCode());

				totallist.add("PORT");
				totallist.add(objPortTariffDetailsBean.getPortCode());
				totallist.add("");
				totallist.add("");
				totallist.add("");
				resultlist.add(totallist);

				totallist = new ArrayList();
				totallist.add("");
				totallist.add("ARRIVAL");

				totallist.add(bean.getArrivalDate());

				totallist.add("BERTHED ON");

				totallist.add(bean.getBerthedDate());
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				resultlist.add(totallist);

				totallist = new ArrayList();
				totallist.add("");
				totallist.add("SAILED ON");

				totallist.add(bean.getDepartureDate());

				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				resultlist.add(totallist);

				totallist = new ArrayList();
				totallist.add("");
				HashMap map = new HashMap();
				record++;
				for (Object temp : lhm) {

					if (!isNumeric(String.valueOf(temp))) {

						String data = "";
						if (sno > 4) {
							totallist.add("");
							totallist.add("");
							totallist.add("");
							totallist.add("");
							resultlist.add(totallist);
							totallist = new ArrayList();
							totallist.add("");
							sno = 1;
							record++;
						}

						if (sno == 1) {
							data = "C";
						}
						if (sno == 3) {
							data = "E";
						}

						totallist.add(temp);
						sno++;

						totallist.add(getSlabonvalues(bean, String.valueOf(temp), bean.getPortCode()));

						sno++;
						map.put(String.valueOf(temp), data + record);

					}

				}

				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				resultlist.add(totallist);
				record++;
				totallist = new ArrayList();
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				resultlist.add(totallist);

				record++;
				totallist = new ArrayList();
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				resultlist.add(totallist);
				record++;
				totallist = new ArrayList();
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("");
				totallist.add("Currency");
				totallist.add("Ex Rate");
				totallist.add("Local");
				totallist.add("USD");
				totallist.add(""+bean.getRebate()+" % Discount");
				totallist.add("Actual after Discount");
				resultlist.add(totallist);
				List listDetails = new ArrayList();
				if (bean.getPortCode().trim().equals("KWSAA") || bean.getPortCode().trim().equals("KWSWK") || bean.getPortCode().trim().equals("KWKWI")) {
					
					

					listDetails = objPortTariffDetailExcelDAO.getSHBSHKPorttariff(bean, map);
				} else if (bean.getPortCode().trim().equals("OMSOH")) {
					
					
					

					listDetails = objPortTariffDetailExcelDAO.getSOHARPorttariff(bean, map);
				} else if (bean.getPortCode().trim().equals("UQR") || bean.getPortCode().trim().equals("IQBGT") || bean.getPortCode().trim().equals("IQUQC") || bean.getPortCode().trim().equals("IQSS")
						|| bean.getPortCode().trim().equals("IQSK") || bean.getPortCode().trim().equals("IQSG") || bean.getPortCode().trim().equals("IQKAZ")
						|| bean.getPortCode().trim().equals("ICT") || bean.getPortCode().trim().equals("IQSP") || bean.getPortCode().trim().equals("BMT")) {
					
					
					

					listDetails = objPortTariffDetailExcelDAO.getUQRIQSKPorttariff(bean, map, false);

				} else if (bean.getPortCode().trim().equals("SAGT") || bean.getPortCode().trim().equals("JCT") || bean.getPortCode().trim().equals("CICT")) {
					
					

					listDetails = objPortTariffDetailExcelDAO.getCMBPorttariff(bean, map);
				} else {
					listDetails = objPortTariffDetailExcelDAO.getNewPorttariff(bean, map, false);
				}

				String ServiceCalculation = "0";
				String TotalCalculation = "0";
				String ServiceCalculationUSD = "0";
				String TotalCalculationUSD = "0";
				String KHFTotalCalculation = "0";
				String KHFTotalCalculationUSD = "0";
				
				// ADDED BY SUNDAR FOR PORT TARIFF SEGGRAGATION
				
				List listDetailsPortExpenses = new ArrayList();
				List listDetailsTerminalExpenses = new ArrayList();
				List listDetailsOtherExpenses = new ArrayList();
				int portExpenses = 0, terminalExpenses = 0, otherExpenses = 0;

				for (int i = 0; i < listDetails.size(); i++) {

					List details = (List) listDetails.get(i);

					int lastIndex = details.size() - 1;

					if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("PORT EXPENSES")) {

						listDetailsPortExpenses.add(details);

					} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("TERMINAL/CONTAINER")) {

						listDetailsTerminalExpenses.add(details);

					} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("OTHER EXPENSES")) {

						listDetailsOtherExpenses.add(details);

					}

				}

				for (int i = 0; i < listDetailsPortExpenses.size(); i++) {

					List details = (List) listDetailsPortExpenses.get(i);

					for (int j = 1; j < details.size() - 5; j++) {
						record++;
						List lsubdetails = (List) details.get(j);

						totallist = new ArrayList();
						totallist.add("");
						totallist.add(String.valueOf(lsubdetails.get(0)));

						totallist.add(String.valueOf(lsubdetails.get(2)));

						totallist.add(String.valueOf(lsubdetails.get(1)));
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(0)));
						}
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(details.size() - 4)));
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculation = ServiceCalculation + "+G" + record;

							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
							}

							TotalCalculation = TotalCalculation + "+G" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
								}
							}
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {
							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
							}

							TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
									|| bean.getPortCode().equals("OMSOH")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",2)");
								}
							}

						}

						// discout
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("=round(0,0)");
						} else if (bean.getRebate() > 0) {
							totallist.add("=round((H" + record + "/" + 100 + ")*" + bean.getRebate() + " ,2)");
						} else {
							totallist.add("=round(0,0)");
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("=round(0,0)");
						} else if (bean.getRebate() > 0) {
							totallist.add("=round(H" + record + "-I" + record + ",2)");
						} else {
							totallist.add("=round(H" + record + ",2)");
						}

						resultlist.add(totallist);
					}

				}

				for (int i = 0; i < listDetailsTerminalExpenses.size(); i++) {

					List details = (List) listDetailsTerminalExpenses.get(i);

					for (int j = 1; j < details.size() - 5; j++) {
						record++;
						List lsubdetails = (List) details.get(j);

						totallist = new ArrayList();
						totallist.add("");
						totallist.add(String.valueOf(lsubdetails.get(0)));

						totallist.add(String.valueOf(lsubdetails.get(2)));

						totallist.add(String.valueOf(lsubdetails.get(1)));
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(0)));
						}
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(details.size() - 4)));
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculation = ServiceCalculation + "+G" + record;

							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
							}

							TotalCalculation = TotalCalculation + "+G" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
								}
							}
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {
							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
							}

							TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
									|| bean.getPortCode().equals("OMSOH")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",2)");
								}
							}

						}

						// discout
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("=round(0,0)");
						} else if (bean.getRebate() > 0) {
							totallist.add("=round((H" + record + "/" + 100 + ")*" + bean.getRebate() + " ,2)");
						} else {
							totallist.add("=round(0,0)");
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("=round(0,0)");
						} else if (bean.getRebate() > 0) {
							totallist.add("=round(H" + record + "-I" + record + ",2)");
						} else {
							totallist.add("=round(H" + record + ",2)");
						}

						resultlist.add(totallist);
					}

				}

				for (int i = 0; i < listDetailsOtherExpenses.size(); i++) {

					List details = (List) listDetailsOtherExpenses.get(i);

					for (int j = 1; j < details.size() - 5; j++) {
						record++;
						List lsubdetails = (List) details.get(j);

						totallist = new ArrayList();
						totallist.add("");
						totallist.add(String.valueOf(lsubdetails.get(0)));

						totallist.add(String.valueOf(lsubdetails.get(2)));

						totallist.add(String.valueOf(lsubdetails.get(1)));
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(0)));
						}
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(details.size() - 4)));
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculation = ServiceCalculation + "+G" + record;

							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
							}

							TotalCalculation = TotalCalculation + "+G" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
								}
							}
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {
							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
							}

							TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
									|| bean.getPortCode().equals("OMSOH")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",2)");
								}
							}

						}

						// discout
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("=round(0,0)");
						} else if (bean.getRebate() > 0) {
							totallist.add("=round((H" + record + "/" + 100 + ")*" + bean.getRebate() + " ,2)");
						} else {
							totallist.add("=round(0,0)");
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("=round(0,0)");
						} else if (bean.getRebate() > 0) {
							totallist.add("=round(H" + record + "-I" + record + ",2)");
						} else {
							totallist.add("=round(H" + record + ",2)");
						}

						resultlist.add(totallist);
					}

				}

				/*for (int i = 0; i < listDetails.size(); i++) {

					List details = (List) listDetails.get(i);

					for (int j = 1; j < details.size() - 4; j++) {
						record++;
						List lsubdetails = (List) details.get(j);

						totallist = new ArrayList();
						totallist.add("");
						totallist.add(String.valueOf(lsubdetails.get(0)));

						totallist.add(String.valueOf(lsubdetails.get(2)));

						totallist.add(String.valueOf(lsubdetails.get(1)));
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(0)));
						}
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("");
						} else {
							totallist.add(String.valueOf(details.get(details.size() - 3)));
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculation = ServiceCalculation + "+G" + record;

							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") )
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
											.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
							}

							TotalCalculation = TotalCalculation + "+G" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
								}
							}
						}

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add(String.valueOf(lsubdetails.get(3)));
						} else {
							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") )
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
											.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
							}

							TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4") || bean.getPortCode().equals("OMSOH")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									totallist.add("=round(0,0)");
								} else {
									totallist.add("=round(G" + record + "/F" + record + ",2)");
								}
							}

						}
						
						//discout 
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("=round(0,0)");
						} else if(bean.getRebate() > 0){
							totallist.add("=round((H" + record + "/" + 100 + ")*" +bean.getRebate()+ " ,2)");
						}else {
							totallist.add("=round(0,0)");
						}
						
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							totallist.add("=round(0,0)");
						} else if(bean.getRebate() > 0){
							totallist.add("=round(H" + record + "-I" + record + ",2)");
						}else {
							totallist.add("=round(H" + record + ",2)");
						}
						
						resultlist.add(totallist);
					}

				}*/
				record++;
				totallist = new ArrayList();
				totallist.add("");
				totallist.add(String.valueOf("GST"));

				totallist.add("");

				totallist.add("");

				totallist.add("");

				totallist.add("");

				if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

					totallist.add("=round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",0)");

				} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

					totallist.add("=round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");

				} else if (bean.getPortCode().equals("BHBAH")) {
					totallist.add("=round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");

				} else {
					totallist.add("=round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");

				}

				/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {
					String setdata = "G" + record + "/" + 3.67;
					totallist.add("=round(" + setdata + ",0)");

				} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

					String setdata = "G" + record + "/" + 3.75;
					totallist.add("=round(" + setdata + ",2)");

				} else if (bean.getPortCode().equals("BHBAH")) {
					totallist.add("=round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				} else {*/
					totallist.add("=round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

			/*	}*/

			  if(bean.getRebate() > 0){
					totallist.add("=round((H" + record + "/" + 100 + ")*" +bean.getRebate()+ " ,2)");
				}else {
					totallist.add("=round(0,0)");
				}
				
				  if(bean.getRebate() > 0){
					totallist.add("=round(H" + record + "-I" + record + ",2)");
				}else {
					totallist.add("=round(H" + record + ",2)");
				}
				resultlist.add(totallist);

				TotalCalculation = TotalCalculation + "+G" + record;
				TotalCalculationUSD = TotalCalculationUSD + "+H" + record;
				record++;
				totallist = new ArrayList();
				totallist.add("");
				totallist.add(String.valueOf("TOTAL"));

				totallist.add("");

				totallist.add("");

				totallist.add("");

				totallist.add("");

				if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

					totallist.add("=round(" + TotalCalculation + ",0)");

				} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

					totallist.add("=round(" + TotalCalculation + ",2)");

				} else if (bean.getPortCode().equals("BHBAH")) {
					totallist.add("=round(" + TotalCalculation + ",2)");

				} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") ) {

					//totallist.add("=round(IF((" + TotalCalculation + ")<11100," + (TotalCalculation) + "," + (11100 + "+" + KHFTotalCalculation) + "),2)");
					
					 Date arrival= convertStringToDate(bean.getArrivalDate());
					 Date conditionalDate = convertStringToDate("01/01/2019");
					 
					 if( arrival.after(conditionalDate) || arrival.equals(conditionalDate)){
						 totallist.add("round(" + TotalCalculation + ",2)");
					 }else if (arrival.before(conditionalDate)){
						 totallist.add("round(IF((" + TotalCalculation + ")<11100," + (TotalCalculation) + "," + (11100 + "+" + KHFTotalCalculation) + "),2)");
					 }
					 
				} else {
					totallist.add("=round(" + TotalCalculation + ",2)");

				}

				/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {
					String data = "G" + record + "/" + 3.67;
					totallist.add("=round(" + data + ",0)");

				} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

					String data = "G" + record + "/" + 3.75;
					totallist.add("=round(" + data + ",2)");

				} else if (bean.getPortCode().equals("OMSOH")) {
					totallist.add("=round(" + TotalCalculationUSD + ",0)");

				} else if (bean.getPortCode().equals("BHBAH")) {
					totallist.add("=round(" + TotalCalculationUSD + ",2)");

				} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") ) {
					double val = 11100 / 3.67;
					totallist.add("=round(G" + record + "/" + 3.67 + ",2)");
				} else {*/
					totallist.add("=round(" + TotalCalculationUSD + ",2)");

				/*}*/
				
				 
				  if(bean.getRebate() > 0){
						totallist.add("=round((H" + record + "/" + 100 + ")*" +bean.getRebate()+ " ,2)");
					}else {
						totallist.add("=round(0,0)");
					}
					
					  if(bean.getRebate() > 0){
						totallist.add("=round(H" + record + "-I" + record + ",2)");
					}else {
						totallist.add("=round(H" + record + ",2)");
					}
				resultlist.add(totallist);
			}

		}
		
	/*	PortTariffDetailExcelDAOImpl.jeacall2=false;
		PortTariffDetailExcelDAOImpl.jeacall3=false;*/
		
		

		return resultlist;
	}

	private String writeExcel(HSSFWorkbook myWorkBook, String filePath, String voyage) {
		//filePath="D:/Ubir";
		String l_str_file_out = filePath + "/PortTariffDetails-"+voyage+".xls";
		String fileName = "PortTariffDetails-"+voyage+".xls";
		FileOutputStream fileOut = null;

		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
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

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1, int record, int rebate) {
		try {

			Row row1 = excelSheet.createRow((short) record);
			row1.setHeight((short) 350);
			Cell cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("Port Charge Type");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Range");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Charge Unit");

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Currency");

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Ex Rate");

			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Local");

			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("USD");

			System.out.println("rebate" + rebate);
			if (rebate != 0) {

				cell1 = row1.createCell((short) 8);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue((100 - rebate) + " % Discount");

				cell1 = row1.createCell((short) 9);
				cell1.setCellStyle(my_style1);
				cell1.setCellValue("Actual after Discount");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelHeaderActual(HSSFSheet excelSheet, HSSFCellStyle my_style1, HSSFCellStyle my_style2, int record, int rebate,List<DisbursementInvoiceBean> list) {
		try {
			
			Double localTot=0.0;
			Double usdTot=0.0;

			Row row1 = excelSheet.createRow((short) record);
			row1.setHeight((short) 350);
			Cell cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Port Charge");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Currency");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Ex Rate");

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Local");

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("USD");
			record++;
			for(DisbursementInvoiceBean  obj : list){
			
				Row row2 = excelSheet.createRow((short) record++);
				row2.setHeight((short) 350);
				Cell cell12 = row2.createCell((short) 1);
				cell12.setCellStyle(my_style2);
				cell12.setCellValue(obj.getChargeType());
			

				cell12 = row2.createCell((short) 2);
				cell12.setCellStyle(my_style2);
				cell12.setCellValue("");

				cell12 = row2.createCell((short) 3);
				cell12.setCellStyle(my_style2);
				cell12.setCellValue(obj.getExchangeRate());

				cell12 = row2.createCell((short) 4);
				cell12.setCellStyle(my_style2);
				cell12.setCellValue(obj.getBcAmount()*obj.getExchangeRate());

				cell12 = row2.createCell((short) 5);
				cell12.setCellStyle(my_style2);
				cell12.setCellValue(obj.getBcAmount());
				
				 localTot=localTot+(obj.getBcAmount()*obj.getExchangeRate());
				 usdTot=usdTot+obj.getBcAmount();
				
				
			}
			
			Row row2 = excelSheet.createRow((short) record++);
			
			
			Cell cell12 = row2.createCell((short) 3);
			cell12.setCellStyle(my_style2);
			cell12.setCellValue("Total");

			cell12 = row2.createCell((short) 4);
			cell12.setCellStyle(my_style2);
			cell12.setCellValue(localTot);

			cell12 = row2.createCell((short) 5);
			cell12.setCellStyle(my_style2);
			cell12.setCellValue(usdTot);
			
			
			
		

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public double getSlabonvalues(PortTariffDetailsBean bean, String slabon, String portcode) {
		double chargeonvalue = 0.0;
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);

	/*	List<PortTariffDetailsBean> value = new  ArrayList<>();
		List<PortTariffDetailsBean> value1 = new ArrayList<>();
		
		List<PortTariffDetailsBean> FICYvalue = new  ArrayList<>();
		List<PortTariffDetailsBean> FICYvalue1 = new ArrayList<>();*/
		
		/*value =jdbcTemplate.query(PortTariffDetailsQueryUtil.import_empty_laden,new Object[] {bean.getVoyageCode(),bean.getPortCode(),bean.getPortseq()},new BeanPropertyRowMapper<>(PortTariffDetailsBean.class));
		 value1 =jdbcTemplate.query(PortTariffDetailsQueryUtil.export_empty_laden,new Object[] {bean.getVoyageCode(),bean.getPortCode(),bean.getPortseq()},new BeanPropertyRowMapper<>(PortTariffDetailsBean.class));
		 
		 FICYvalue =jdbcTemplate.query(PortTariffDetailsQueryUtil.import_empty_laden_FICY,new Object[] {bean.getVoyageCode(),bean.getPortCode(),bean.getPortseq()},new BeanPropertyRowMapper<>(PortTariffDetailsBean.class));
		 FICYvalue1 =jdbcTemplate.query(PortTariffDetailsQueryUtil.export_empty_laden_FICY,new Object[] {bean.getVoyageCode(),bean.getPortCode(),bean.getPortseq()},new BeanPropertyRowMapper<>(PortTariffDetailsBean.class));*/

		String chargeon = slabon.trim();
		if (chargeon.equals("NA")) {
			chargeonvalue = Math.round(bean.getNA());

		} else if (chargeon.equals("GRT")) {
			// ADDED BY SUNDAR FOR TRGEM PORT (Port tariff - TRGEM) -- [Port tariff - Turkey]
			if (portcode.equalsIgnoreCase("TRGEM")) {
				int grtValueNew = (int) bean.getGRT();
				int rounded1 = roundToNearestMultiple(grtValueNew, 1000);
				chargeonvalue = rounded1;
			} else if (portcode.equalsIgnoreCase("TRALI") || portcode.equalsIgnoreCase("TRDIL") || portcode.equalsIgnoreCase("TRKMX") || portcode.equalsIgnoreCase("TRSOC") || portcode.equalsIgnoreCase("TRYAR") || portcode.equalsIgnoreCase("TRIST") || portcode.equalsIgnoreCase("TRMER")) {
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date date1 = null;
					date1 = sdf.parse(bean.getDepartureDate());
					Date dateForTurkeyCalc = sdf.parse("01/04/2023");
					if (date1.after(dateForTurkeyCalc)) {
						int grtValueNew = (int) bean.getGRT();
						int rounded1 = roundToNearestMultiple(grtValueNew, 1000);
						chargeonvalue = rounded1;
					} else {
						chargeonvalue = Math.round(bean.getGRT());
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			} else {
				chargeonvalue = Math.round(bean.getGRT());
			}
			// END
		} else if (chargeon.equals("TEU")) {
			chargeonvalue = bean.getTEU();
		} else if (chargeon.equals("NRT")) {
			chargeonvalue = Math.round(bean.getNRT());
		} else if (chargeon.equals("ASSIST")) {
			chargeonvalue = bean.getASSIST();
		} else if (chargeon.equals("NOCALL")) {
			chargeonvalue = bean.getNOCALL();
		} else if (chargeon.equals("TUGHRS")) {
			if (portcode.equals("AEKHL") || portcode.equals("AECSP") ) {
				chargeonvalue = bean.getTUGHRS();
			} else {
				chargeonvalue = Math.round(bean.getTUGHRS());
			}

		} else if (chargeon.equals("BERTHHRS")) {
			chargeonvalue = bean.getBERTHHRS();
		} 
		 else if (chargeon.equals("NOTUGDEP")) {

				chargeonvalue = bean.getNOTUGDEP();
			}
		 else if (chargeon.equals("NOTUGARR")) {

				chargeonvalue = bean.getNOTUGARR();
			}
		
		 else if (chargeon.equals("ARRTUGHRS")) {

				chargeonvalue = bean.getARRTUGHRS();
			}
		
		 else if (chargeon.equals("DEPTUGHRS")) {

				chargeonvalue = bean.getDEPTUGHRS();
			}
		
		// ADDED BY SUGAND
		
				 else if (chargeon.equals("LASHEMPTYCONT")) {

						chargeonvalue = Double.valueOf(bean.getLashingUnlashingEmptyCont());
					}
				
				 else if (chargeon.equals("LASHFULLCONT")) {

						chargeonvalue = Double.valueOf(bean.getLashingUnlashingFullCont());
					}
				
				
				// END
		
		else if (chargeon.equals("ANCHHRS")) {
			chargeonvalue = bean.getANCHHRS();
		} else if (chargeon.equals("TCALL")) {
			chargeonvalue = bean.getTCALL();
		} else if (chargeon.equals("LOA")) {
			double loa = isNumeric(bean.getLOA()) ? Double.parseDouble(bean.getLOA()) : 100;
			if (bean.getLOA().indexOf("/") != -1) {
				loa = isNumeric(bean.getLOA().substring(0, bean.getLOA().indexOf("/"))) ? Double.parseDouble(bean.getLOA().substring(0, bean.getLOA().indexOf("/"))) : 0;

			}
			chargeonvalue = loa;
		} else if (chargeon.equals("OTHRS")) {
			chargeonvalue = Math.round(Math.ceil(bean.getOTHRS()));

		} else if (chargeon.equals("GRANEHRS")) {
			chargeonvalue = bean.getGRANEHRS();
		} else if (chargeon.equals("DISTONS")) {
			chargeonvalue = bean.getDISTONS();
		} else if (chargeon.equals("LOADTONS")) {
			chargeonvalue = bean.getLOADTONS();
		} else if (chargeon.equals("PILOTAGE")) {
			chargeonvalue = bean.getPILOTAGE();
		} else if (chargeon.equals("UNBERTH")) {
			chargeonvalue = bean.getUNBERTH();
		} else if (chargeon.equals("TUGINHRS")) {
			
			if (portcode.trim().equals("PSA")) {
				
				chargeonvalue = bean.getTUGINHRS();
				
			    chargeonvalue=roundOffSAPT(chargeonvalue);
			
			}else{
				
				chargeonvalue = bean.getTUGINHRS();
				
			}
			
		} else if (chargeon.equals("TUGOUTHRS")) {
             
             if (portcode.trim().equals("PSA")) {
 				
 				chargeonvalue = bean.getTUGOUTHRS();
 				
 			    chargeonvalue=roundOffSAPT(chargeonvalue);
 			
 			}else{
 				
 				chargeonvalue = bean.getTUGOUTHRS();
 				
 			}
             
		}else if (chargeon.equals("PILOTAGEHRS-IN")) {
			
			chargeonvalue = bean.getTUGINHRS();
			    chargeonvalue=roundOffSAPT(chargeonvalue);
		
	} else if (chargeon.equals("PILOTAGEHRS-OUT")) {
				
				chargeonvalue = bean.getTUGOUTHRS();
           chargeonvalue=roundOffSAPT(chargeonvalue);
         
	} else if (chargeon.equals("HATCHCOVER")) {
			chargeonvalue = bean.getHATCHCOVER();
		} else if (chargeon.equals("GEARBOX")) {
			chargeonvalue = bean.getGEARBOX();
		}else if (chargeon.equals("GEARBOX20")) {
			chargeonvalue = bean.getGEARBOX20();
		}else if (chargeon.equals("GEARBOX40")) {
			chargeonvalue = bean.getGEARBOX40();
		} else if (chargeon.equals("UNITS")) {
			chargeonvalue = bean.getUNITS();
		}else if (chargeon.equals("BEAM")) {
			chargeonvalue = bean.getBeam();
		}else if (chargeon.equals("SUMMERDRAFT")) {
            chargeonvalue = bean.getSummerDraft();
		}else if (chargeon.equals("DWT")) {
            chargeonvalue = bean.getDwt();
		}else if (chargeon.equals("CBM")) {
			chargeonvalue =  Math.round(bean.getBeam()*bean.getSummerDraft()*Double.parseDouble(bean.getLOA()));
		} else if (chargeon.equals("REGTONNAGE")) {
			chargeonvalue = Double.parseDouble(bean.getRegtonnage());
		} else if (chargeon.equals("NOHRS")) {
			if (portcode.trim().equals("INCOK") || portcode.trim().equals("INMAA")) {
				chargeonvalue = Math.round(Math.ceil(bean.getNOHRS()));
			} else if (portcode.trim().equals("INVTZ")) {
				
				 Date departure= convertStringToDate(bean.getDepartureDate());
				 Date conditionalDate = convertStringToDate("01/04/2020");
				 Date ToconditionalDate = convertStringToDate("01/05/2020");
				 
				 if( (departure.after(conditionalDate) || departure.equals(conditionalDate)) && 
						 (departure.before(ToconditionalDate))){
				
				chargeonvalue = bean.getNOHRS();
				
				if(chargeonvalue<24){
				
					chargeonvalue = Math.round(Math.ceil(bean.getNOHRS())) + 24;
				
				}else {
				
					double per75=chargeonvalue*0.75;
					
					chargeonvalue=chargeonvalue+per75;
					
					chargeonvalue=Math.round(Math.ceil(chargeonvalue));
					
				}
		     }
				 
			 else if( (departure.after(ToconditionalDate) || departure.equals(ToconditionalDate)) ){
				
				 
				chargeonvalue = bean.getNOHRS();
				double per75=chargeonvalue*0.75;
				
				if(per75<24 || per75==24 ){
				
					chargeonvalue = Math.round(Math.ceil(bean.getNOHRS())) + 24;
				
				}else {
				
					chargeonvalue=chargeonvalue+per75;
					
					chargeonvalue=Math.round(Math.ceil(chargeonvalue));
					
				}
		     }
				 else{
					 
					 chargeonvalue = Math.round(Math.ceil(bean.getNOHRS())) + 24; 
					 
				 }
				
			} else if (portcode.trim().equals("INKAT")) {
				
				chargeonvalue = Math.round(Math.ceil(bean.getNOHRS()));
				
			}else if (portcode.trim().equals("INKRI")) {
				chargeonvalue = Math.round(Math.ceil(bean.getNOHRS()));
			} 
			else if (portcode.trim().equals("AEKHL") || portcode.trim().equals("AECSP")) {
				chargeonvalue = Math.round(bean.getNOHRS());
			} else if (portcode.trim().equals("PICT") || portcode.trim().equals("KGTL")) {
				
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date date3 = sdf.parse(bean.getDepartureDate());
					Date date4 = sdf.parse("31/07/2022");
					if (date3.before(date4) || date3.equals(date4)) {
						double noofdays = objPortTariffDetailExcelDAO.getnoofday(bean.getDepartureDate(), bean.getBerthedDate());
						chargeonvalue = roundOffSAPT(noofdays) * 24;
						if (chargeonvalue > 24) {
							chargeonvalue = chargeonvalue;
						} else {
							chargeonvalue = 24;
						}
					} else {
						chargeonvalue = Math.round(bean.getNOHRS());
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			} 
			
			// ADDED BY SUNDAR FOR SAPT PORT AS PER AMBILY ADVISE
			
//			else if (portcode.trim().equals("SAPT")) {
//				double noofdays = objPortTariffDetailExcelDAO.getnoofday(bean.getDepartureDate(), bean.getBerthedDate());
//				 
//				chargeonvalue=roundOffSAPT(noofdays)*24;
//					
//					if(chargeonvalue > 24){
//						chargeonvalue =chargeonvalue;
//					}else{
//						chargeonvalue = 12;
//					}
//
//			} 
			
			else if (portcode.trim().equals("QICT")) {
				double noofdays = objPortTariffDetailExcelDAO.getnoofday(bean.getDepartureDate(), bean.getBerthedDate());

				  chargeonvalue=roundOffSAPT(noofdays)*24;
					
					if(chargeonvalue > 24){
						chargeonvalue =chargeonvalue;
					}else{
						chargeonvalue = 24;
					}

			} else if (portcode.trim().equals("BMCT")) { // ADDED BY SUNDAR FOR ROUND UP (Round Up - number of hrs - BMCT)
				chargeonvalue = (bean.getNOHRS());
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date date3 = sdf.parse(bean.getDepartureDate());
					Date date4 = sdf.parse("01/07/2022");
					if (chargeonvalue == 12.18 && date3.before(date4)) {
						chargeonvalue = 13;
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

		    else if (portcode.trim().equals("SAGT")) {
				chargeonvalue = Math.ceil(bean.getNOHRS());

			}else if (portcode.trim().equals("INKRI")) {
				chargeonvalue = Math.ceil(bean.getNOHRS());

			}
		    else if (portcode.trim().equals("JCT") || portcode.trim().equals("CICT")) {
				chargeonvalue = Math.ceil(bean.getNOHRS());

			}else if (portcode.trim().equals("ADANI") || portcode.trim().equals("INMUN")) {
				chargeonvalue = Math.ceil(bean.getNOHRS());

			}else {

				chargeonvalue = Math.round(bean.getNOHRS());
			}

		} else if (chargeon.equals("NODAY")) {

			if (portcode.trim().equals("BHBAH")) {
				chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
			} else if (portcode.trim().equals("SADMM") || portcode.trim().equals("SAJUB")) {
				chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate()) == 0 ? 1 + findDay(bean.getBerthedDate(), bean.getDepartureDate()) : findDay(
						bean.getBerthedDate(), bean.getDepartureDate());// Math.round(Math.ceil(bean.getNODAY()
				// /
				// 24));
			} else if ( portcode.trim().equals("SADMM") || portcode.trim().equals("SAJUB")) { //portcode.trim().equals("SADMM") ||
				chargeonvalue = Math.round(Math.ceil(bean.getNODAY() / 24));
				chargeonvalue = chargeonvalue > 1 ? chargeonvalue + 1 : chargeonvalue;
				
				/*chargeonvalue = findDay(bean.getArrivedharbourEOSP(), bean.getDepartureDate()) == 0 ? 1 + findDay(bean.getArrivedharbourEOSP(), bean.getDepartureDate()) : findDay(
						bean.getArrivedharbourEOSP(), bean.getDepartureDate());*/
			} else if ((portcode.trim().equals("QICT")) || (portcode.trim().equals("PICT")) || (portcode.trim().equals("KGTL"))) {
				chargeonvalue = objPortTariffDetailExcelDAO.getnoofday(bean.getDepartureDate(), bean.getBerthedDate());
			}

			else if (portcode.trim().equals("AEJE1") || portcode.trim().equals("AEJE2") || portcode.trim().equals("AEJE3") || portcode.trim().equals("AEJE4")  || portcode.trim().equals("OMSOH")
					|| portcode.trim().equals("IQSK") || portcode.trim().equals("IQSG") || portcode.trim().equals("IQSP") || portcode.trim().equals("IQSS")
					|| portcode.trim().equals("UQR") || portcode.trim().equals("IQBGT") || portcode.trim().equals("IQUQC") || portcode.trim().equals("IQKAZ") || portcode.trim().equals("BMT")) {
				chargeonvalue = Math.round(Math.ceil(bean.getNODAY() / 24));
				chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
				if (chargeonvalue == 0) {
					chargeonvalue = 1 + findDay(bean.getBerthedDate(), bean.getDepartureDate());// Math.round(Math.ceil(bean.getNODAY()
				}
			

				// /
				// 24));

			} 
			
			else {
				chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
			}
		
			if ((portcode.trim().equals("QICT")) || (portcode.trim().equals("PICT")) || (portcode.trim().equals("SAPT")) || (portcode.trim().equals("KGTL"))) {
				chargeonvalue = objPortTariffDetailExcelDAO.getnoofday(bean.getDepartureDate(), bean.getBerthedDate());
				chargeonvalue = Math.round(Math.ceil(chargeonvalue));
			} else if (portcode.trim().equals("QAHMD")) {
				chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
			}else if (portcode.trim().equals("SADMM") || portcode.trim().equals("SAJUB")) { //portcode.trim().equals("SADMM") ||
				chargeonvalue = Math.round(Math.ceil(bean.getNODAY() / 24));
				if(chargeonvalue > 1){
					chargeonvalue =chargeonvalue;
				}else{
					chargeonvalue = 1;
				}
				//chargeonvalue = chargeonvalue > 1 ? chargeonvalue + 1 : chargeonvalue;
			} else if (portcode.trim().equals("YEADE")) {
				// ADDED BY SUNDAR FOR YEADE PORT (PORT TARIFF UPDATE AT YEADEN)
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date date3 = sdf.parse(bean.getDepartureDate());
					Date date4 = sdf.parse("01/10/2024");
					if (date3.after(date4) || date3.equals(date4)) {
						chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
					} else {
						chargeonvalue = findDay(bean.getArrivalDate(), bean.getBerthedDate()) ;
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
				// END
			} else if (portcode.trim().equals("SAJED") || portcode.trim().equals("SARGT") || portcode.trim().equals("NCT") || portcode.trim().equals("SASCT")) {
				//chargeonvalue = findDay(bean.getArrivalDate(), bean.getDepartureDate() ) ;
//				chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
				
				// ADDED BY SUNDAR FOR SARGT ROUND OFF (BERTHING DAYS CALCULATION_RSGT)
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date date3 = sdf.parse(bean.getDepartureDate());
					Date date4 = sdf.parse("01/01/2024");
					if (portcode.trim().equals("SARGT") && (date3.after(date4) || date3.equals(date4))) {
						chargeonvalue = findDay(bean.getArrivalDate(), bean.getDepartureDate());
					} else {
						chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
				// END
				
			// ADDED BY SUNDAR AS PER MATHEW'S MAIL (Port Police new tariff) && ADDED BY SUNDAR AS PER AKHIL MAIL (Port Police charges) -- (EGYPT PORT TARIFF UPDATE) -- (Marsa Shipping Services / Marsa Shipping Nov-24 MSA)
			} else if (portcode.trim().equals("EGSOK")) {
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date date3 = sdf.parse(bean.getDepartureDate());
					Date date4 = sdf.parse("01/08/2022");
					Date date5 = sdf.parse("01/09/2024");
					/*if(date3.after(date5) || date3.equals(date5)) {
						chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
					}else if ((date3.after(date4) || date3.equals(date4)) && date3.before(date5)) {
						chargeonvalue = findDay(bean.getArrivalDate(), bean.getDepartureDate());*/
					if (date3.after(date4) || date3.equals(date4)) {
						chargeonvalue = findDay(bean.getArrivalDate(), bean.getDepartureDate());
					} else {
						chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
			// END
			
			// ADDED BY SUNDAR AS PER MATHEW'S MAIL (MSA - INTERNATIONAL AGENCIES)
			
			else if (portcode.trim().equals("BHBAH")) {
				chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate()) ;
			}
			
			else if (portcode.trim().equals("TRKMX") || 
					 portcode.trim().equals("TRDIL") || 
					 portcode.trim().equals("TRALI") || 
					 portcode.trim().equals("TRMPT") || 
					 portcode.trim().equals("TRSOC") ||
					 portcode.trim().equals("TRYAR") ||
					 portcode.trim().equals("TRIST") ||
					 portcode.trim().equals("TRMER")) { // TRIZM to TRALI -- [Port Tariff update - TRMPT]
				chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate()) ;
			}
			
			// END
			
			// ADDED BY SUNDAR FOR SOBBO PORT (No of Day Calculation - SOBBO Port)

			else if (portcode.trim().equals("SOBBO")) {
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date date3 = sdf.parse(bean.getDepartureDate());
					Date date4 = sdf.parse("01/10/2022");
					Date date5 = sdf.parse("30/11/2022");
					if (date3.after(date4) && date3.before(date5)) {
						chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
					} else if (date3.after(date5)) {
						chargeonvalue = findDay(bean.getArrivalDate(), bean.getDepartureDate());
					} else {
						chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			// END
			
			// ADDED BY SUNDAR FOR THLCH PORT (THLCH Port tariff)

			else if (portcode.trim().equals("THLCH")) {
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date date3 = sdf.parse(bean.getDepartureDate());
					Date date4 = sdf.parse("30/06/2022");
					if (date3.after(date4)) {
						chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
					} else {
						chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			// END
			
			// ADDED BY SUNDAR FOR SOMGQ PORT (Port Tariff - SOMGQ)

			else if (portcode.trim().equals("SOMGQ")) {
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date date3 = sdf.parse(bean.getDepartureDate());
					Date date4 = sdf.parse("01/09/2023");
					if (date3.after(date4)) {
						chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
					} else {
						chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			// END
			
			// ADDED BY SUNDAR FOR PTLIS PORT (Port Tariff - PTLIS_ Port dues)

			else if (portcode.trim().equals("PTLIS") || portcode.trim().equals("PTLEI")) {
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date date3 = sdf.parse(bean.getDepartureDate());
					Date date4 = sdf.parse("01/03/2023");
					if (date3.after(date4)) {
						chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
					} else {
						chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			// END
			
			// ADDED BY SUNDAR FOR TZDAR PORT (PORT & TERMINAL STEVEDORE TARIFF UPDATION _ TZDAR PORT)

			else if (portcode.trim().equals("TZDAR")) {
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date date3 = sdf.parse(bean.getDepartureDate());
					Date date4 = sdf.parse("01/01/2024");
					Date date5 = sdf.parse("01/01/2025");
					if (date3.after(date4) && date3.before(date5)) {
						chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
					} else {
						chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			// END
			
			else if (portcode.trim().equals("AEJE1") || portcode.trim().equals("AEJE2") || portcode.trim().equals("AEJE3") || portcode.trim().equals("AEJE4")  || portcode.trim().equals("OMSOH")
					|| portcode.trim().equals("IQSK") || portcode.trim().equals("IQSG") || portcode.trim().equals("IQSP") || portcode.trim().equals("IQSS")
					|| portcode.trim().equals("UQR") || portcode.trim().equals("IQBGT") || portcode.trim().equals("IQUQC") || portcode.trim().equals("IQKAZ") || portcode.trim().equals("BMT")
					|| portcode.trim().equals("ICT") || portcode.trim().equals("IQSJ")) {
				
				// ADDED BY SUNDAR FOR IRAQ PORTS (IQUQR _ Berthing DUes)
				
				try {

					if (portcode.trim().equals("IQSK") || portcode.trim().equals("IQSS") || portcode.trim().equals("UQR") || portcode.trim().equals("IQBGT")
							|| portcode.trim().equals("IQUQC") || portcode.trim().equals("BMT") || portcode.trim().equals("ICT") || portcode.trim().equals("IQSJ")) {

						SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
						Date date3 = sdf.parse(bean.getDepartureDate());
						Date date4 = sdf.parse("01/07/2022");
						if (date3.after(date4)) {

							int countIraqPorts = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_IRAQ_PORT_COUNTS, new Object[] { bean.getVoyageCode() }, Integer.class);

							if (countIraqPorts > 1) {

								String berthedDate = "";
								String sailedDate = "";
								String minimumPort = "";

								List<Map<String, Object>> rows12 = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_BERTHED_SAILED_FOR_IRAQ,
										new Object[] { bean.getVoyageCode() });

								for (Map row : rows12) {
									berthedDate = String.valueOf(row.get("berthed_date"));
									sailedDate = String.valueOf(row.get("vessel_sailed"));
									minimumPort = String.valueOf(row.get("to_port"));
								}

								if (minimumPort.equalsIgnoreCase(portcode.trim())) {

									chargeonvalue = findDay(berthedDate, sailedDate);

								} else {

									chargeonvalue = Math.round(Math.ceil(bean.getNODAY() / 24));

								}

							} else {
								chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
							}

						} else {

							chargeonvalue = Math.round(Math.ceil(bean.getNODAY() / 24));
							chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
							if (chargeonvalue == 0) {
								chargeonvalue = 1 + findDay(bean.getBerthedDate(), bean.getDepartureDate());// Math.round(Math.ceil(bean.getNODAY()
							}

						}

					} else {

						chargeonvalue = Math.round(Math.ceil(bean.getNODAY() / 24));
						chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
						if (chargeonvalue == 0) {
							chargeonvalue = 1 + findDay(bean.getBerthedDate(), bean.getDepartureDate());// Math.round(Math.ceil(bean.getNODAY()
						}

					}

				} catch (Exception e) {
					e.printStackTrace();
				}

				// /
				// 24));

			}
			
			// ADDED BY SUNDAR FOR YEHOD PORT (PORT TARIFF UPDATION _YEHOD)

			else if (portcode.trim().equals("YEHOD")) {
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date date3 = sdf.parse(bean.getDepartureDate());
					Date date4 = sdf.parse("01/01/2024");
					if (date3.after(date4)) {
						chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
					} else {
						chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			// END
			
			// ADDED BY SUNDAR FOR GTI PORT (GANGWAY CHARGES - TARIFF UPDATE AT GTI TERMINAL)

			else if (portcode.trim().equals("GTI")) {
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date date3 = sdf.parse(bean.getDepartureDate());
					Date date4 = sdf.parse("01/06/2024");
					if (date3.after(date4) || date3.equals(date4)) {
						chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
					} else {
						chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

			// END
			
			// ADDED BY SUNDAR FOR EGPSE & EGPSD PORT (PORT TARIFF UPDATION _ EGPSE,EGPSD,EGALI,EGALY & EGDAM)

			else if (portcode.trim().equals("EGPSE") || portcode.trim().equals("EGPSD")) {
				chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
			}

			// END
			
			//EGYPT PORT TARIFF UPDATE Added By Mohamed
			else if ( portcode.trim().equals("EGEDI") || portcode.trim().equals("EGEDK") || portcode.trim().equals("EGALI") || portcode.trim().equals("EGALY") || portcode.trim().equals("EGDAM")) {
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date date3 = sdf.parse(bean.getDepartureDate());
					Date date4 = sdf.parse("01/09/2024");
					if (date3.after(date4) || date3.equals(date4)) {
						chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
					} else {
						chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			} 
			// ADDED BY JAWAHIR FOR LIBYA PORTS (TT2500061)
			else if (Arrays.asList("LYKHO", "LYBEN", "LYMRA").contains(portcode)) { 
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date departureDate = sdf.parse(bean.getDepartureDate());
					Date date4 = sdf.parse("01/01/2025");
					if (departureDate.after(date4) || departureDate.equals(date4)) {
						chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
					} else {
						chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			} 
			
			else {
				//chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate()); COMMENTED BY SUGAND IF NOT WORKS THEN UNCOMMENT THIS AND COMMENT BELOW
				chargeonvalue = Math.round(Math.ceil(bean.getNOHRS() / 24));
			}

			if (chargeonvalue == 0) {
				chargeonvalue = 1 + findDay(bean.getBerthedDate(), bean.getDepartureDate());// Math.round(Math.ceil(bean.getNODAY()
			}
			/* } */
			
			System.out.println("port------"+portcode+"----days----"+chargeonvalue);

		}  else if (chargeon.equals("NODAYGR")) {
			chargeonvalue = findDay(bean.getArrivalDate(), bean.getDepartureDate()) == 0 ? 1 + findDay(bean.getArrivalDate(), bean.getDepartureDate()) : findDay(
					bean.getArrivalDate(), bean.getDepartureDate());
		} else if (chargeon.equals("NIGHTHRS")) {
			if (findDay(bean.getBerthedDate(), bean.getDepartureDate()) == 0) {

				String ber[] = bean.getDepartureDate().split(" ");
				String hr[] = ber[1].split(":");
				String time = Integer.parseInt(hr[0]) + "." + Integer.parseInt(hr[1]);
				double tohr = Integer.parseInt(hr[0]) < 21 ? 0.0 : Double.parseDouble(time) - 21;
				chargeonvalue = Math.round(tohr);
			} else {
				long nodays = findDay(bean.getBerthedDate(), bean.getDepartureDate());

				String ber[] = bean.getDepartureDate().split(" ");
				String hr[] = ber[1].split(":");
				String time = Integer.parseInt(hr[0]) + "." + Integer.parseInt(hr[1]);

				double tohr = (nodays * 24) + 2 + Double.parseDouble(time);
				chargeonvalue = Math.round(tohr);

			}
			chargeonvalue = bean.getEstimateovertime();
		} else if (chargeon.equals("CONTAINEROTHRS")) {
			if (findDay(bean.getBerthedDate(), bean.getDepartureDate()) == 0) {

				String ber[] = bean.getDepartureDate().split(" ");
				String hr[] = ber[1].split(":");
				String time = Integer.parseInt(hr[0]) + "." + Integer.parseInt(hr[1]);
				double tohr = Integer.parseInt(hr[0]) < 21 ? 0.0 : Double.parseDouble(time) - 21;
				chargeonvalue = Math.round(tohr);
			} else {
				long nodays = findDay(bean.getBerthedDate(), bean.getDepartureDate());

				String ber[] = bean.getDepartureDate().split(" ");
				String hr[] = ber[1].split(":");
				String time = Integer.parseInt(hr[0]) + "." + Integer.parseInt(hr[1]);

				double tohr = (nodays * 24) + 2 + Double.parseDouble(time);
				chargeonvalue = Math.round(tohr);

			}
			chargeonvalue = bean.getEstimateovertime();
		} else if (chargeon.equals("NOMOVES")) {
			chargeonvalue = 2;// bean.getNOMOVES();
		} else if (chargeon.equals("ANCHDAYS")) {
			if (portcode.trim().equals("SASCT") || portcode.trim().equals("SAJED") || portcode.trim().equals("NCT") || portcode.trim().equals("SARGT")) {
				chargeonvalue = bean.getBerthingDelay();
			} else if (portcode.trim().equals("YEHOD")) {
				try {
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date date3 = sdf.parse(bean.getDepartureDate());
					Date date4 = sdf.parse("01/01/2024");
					if (date3.after(date4) || date3.equals(date4)) {
						chargeonvalue = findDay(bean.getArrivalDate(), bean.getAnchoredAway());
					} else {
						chargeonvalue = bean.getANCHORDAYS();
					}
				} catch (Exception e) {
					e.printStackTrace();
				}
			} else {
				chargeonvalue = bean.getANCHORDAYS();
			}
		} else if (chargeon.equals("NOOFCONTAINER")) {
			chargeonvalue = bean.getNoofcontainer();
		} else if (chargeon.equals("LADEN")) {
			chargeonvalue = bean.getLaden(); 
		} else if (chargeon.equals("EMPTY")) {
			chargeonvalue = bean.getEmpty();  
		} else if (chargeon.equals("NOOF20")) {
			chargeonvalue = bean.getNoof20(); 
		} else if (chargeon.equals("NOOF40")) {
			chargeonvalue = bean.getNoof40();  
		} else if (chargeon.equals("STEVEDORE")) {
			chargeonvalue =  bean.getSTEVEDORE(); 
		} else if (chargeon.equals("PILOTAGEHRS")) {
			if(portcode.trim().equals("AEKHL"))
				chargeonvalue =Math.ceil(bean.getPilothrs());
			else			
				chargeonvalue =bean.getPilothrs();
		} else if (chargeon.equals("NOOFTUG-IN")) {
			chargeonvalue = bean.getNoTUGIN();// bean.getNOMOVES();
		} else if (chargeon.equals("NOOFTUG-OUT")) {
			chargeonvalue = bean.getNoTUGOUT();// bean.getNOMOVES();
		} else if (chargeon.equals("MOORINGBOATHRS")) {
			chargeonvalue = bean.getMooringBoatHrs();// bean.getNOMOVES();
		} else if (chargeon.equals("ONDECK")) {
		
			if(portcode.trim().equals("SOBBO"))
				chargeonvalue = bean.getOnDeck();
			else			
				chargeonvalue = objPortTariffDetailExcelDAO.getOndecLashen("ONDECK",bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq());
			
		} else if (chargeon.equals("UNDERDECK")) {
			chargeonvalue = bean.getUnderDeck();// bean.getNOMOVES();
		} else if (chargeon.equals("NOOFBERTH")) {
			chargeonvalue = bean.getNoofBerth();// bean.getNOMOVES();
		} else if (chargeon.equals("TUGDAYHRS")) {
			if ((bean.getBerthinghrs1() >= 6 && bean.getBerthinghrs1() <= 18) && (bean.getDepatueghrs1() >= 6 && bean.getDepatueghrs1() <= 18)) {
				chargeonvalue = Double.parseDouble(bean.getTugBerthNo()) + Double.parseDouble(bean.getTugUnberthNo());
			} else if ((bean.getBerthinghrs1() >= 6 && bean.getBerthinghrs1() <= 18)) {
				chargeonvalue = Double.parseDouble(bean.getTugBerthNo());
			} else if ((bean.getDepatueghrs1() >= 6 && bean.getDepatueghrs1() <= 18)) {
				chargeonvalue = Double.parseDouble(bean.getTugUnberthNo());
			}
		} else if (chargeon.equals("TUGNIGHTHRS")) {
			if (((bean.getBerthinghrs1() >= 18.1 && bean.getBerthinghrs1() <= 24) || (bean.getBerthinghrs1() <= 5.59 && bean.getBerthinghrs1() >= 0))
					&& ((bean.getDepatueghrs1() >= 18.1 && bean.getDepatueghrs1() <= 24) || (bean.getDepatueghrs1() <= 5.59 && bean.getDepatueghrs1() >= 0))) {
				chargeonvalue = Double.parseDouble(bean.getTugBerthNo()) + Double.parseDouble(bean.getTugUnberthNo());
			} else if (((bean.getBerthinghrs1() >= 18.1 && bean.getBerthinghrs1() <= 24) || (bean.getBerthinghrs1() <= 5.59 && bean.getBerthinghrs1() >= 0))) {
				chargeonvalue = Double.parseDouble(bean.getTugUnberthNo());
			} else if (((bean.getDepatueghrs1() >= 18.1 && bean.getDepatueghrs1() <= 24) || (bean.getDepatueghrs1() <= 5.59 && bean.getDepatueghrs1() >= 0))) {
				chargeonvalue = Double.parseDouble(bean.getTugBerthNo());
			}
		}else if (chargeon.equals("NOUNITS")) {
			if (Math.round(Math.ceil(bean.getNOHRS())) <= 8) {
				chargeonvalue = 1;
			} else if (Math.round(Math.ceil(bean.getNOHRS())) > 8 && Math.round(Math.ceil(bean.getNOHRS())) <= 16) {

				chargeonvalue = 2;
			} else if (Math.round(Math.ceil(bean.getNOHRS())) > 16 && Math.round(Math.ceil(bean.getNOHRS())) <= 24) {

				chargeonvalue = 3;
			} else if (Math.round(Math.ceil(bean.getNOHRS())) > 24) {

				chargeonvalue = 4;
			}

		} else if (chargeon.equals("CNTDAYS")){
			
			// ADDED BY SUNDAR FOR CNTDAYS CALC AS PER ABDU'S ADVISE (CNNGB)

			try {

				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

				Date date3 = sdf.parse(bean.getDepartureDate());
				Date date4 = sdf.parse("01/07/2022");
				Date date5 = sdf.parse("01/01/2024"); // ADDED BY SUNDAR FOR CNNGB PORT (AMENDMENT OF BERTHING DAY CALCULATION _ CNNGB PORT)

				if (bean.getPortCode().equals("CNNGB")) {
					if (date3.after(date5) || date3.equals(date5)) {
						if (bean.getCNTDAYS() == 0) {
							chargeonvalue = 1;
						} else {
							chargeonvalue = findDay(bean.getBerthedDate(), bean.getDepartureDate());
						}
					} else if ((date3.after(date4) || date3.equals(date4)) && date3.before(date5)) {
						Integer dayDiff = jdbcTemplate.queryForObject("select to_timestamp('" + bean.getDepartureDate() + "','DD/MM/YYYY hh24:mi')::date - to_timestamp( '"
								+ bean.getArrivalDate() + "','DD/MM/YYYY hh24:mi')::date as c1 ", Integer.class);
						chargeonvalue = dayDiff;
					} else {
						if (bean.getCNTDAYS() == 0) {
							chargeonvalue = 1;
						} else {
							chargeonvalue = bean.getCNTDAYS();
						}
					}
				} else if (bean.getCNTDAYS() == 0) {
					if (bean.getPortCode().matches("CNCWN|CNSHK|CNTSN|CNDLC|CNLYG|CNNGB|CNSHA|CNTAO|CNXMN|CNYTN|CNDCB|CNYNT|CNXGA|CNHUA|CNXGG|CNNSA")) {
						chargeonvalue = 1;
					} else {
						chargeonvalue = bean.getCNTDAYS();
					}
				} else {
					chargeonvalue = bean.getCNTDAYS();
				}

			} catch (Exception e) {
				e.printStackTrace();

			}
			
		}else if (chargeon.equals("NOTRACTORS")){
			
			chargeonvalue = bean.getNoTractors();
			
		}else if (chargeon.equals("ARRTUGHP1")){
			
			chargeonvalue = bean.getArrHP1();
			
		
		}else if (chargeon.equals("ARRTUGHP2")){
			
			chargeonvalue = bean.getArrHP2();
			
		}else if (chargeon.equals("ARRTUGHP3")){
			
			chargeonvalue = bean.getArrHP3();
			
		
		}else if (chargeon.equals("ARRTUGHP4")){
			
			chargeonvalue = bean.getArrHP4();
			
		}else if (chargeon.equals("DEPTUGHP1")){
			
			chargeonvalue = bean.getDepHP1();
			
		
		}else if (chargeon.equals("DEPTUGHP2")){
			
			chargeonvalue = bean.getDepHP2();
			
		}else if (chargeon.equals("DEPTUGHP3")){
			
			chargeonvalue = bean.getDepHP3();
			
		
		}else if (chargeon.equals("DEPTUGHP4")){
			
			chargeonvalue = bean.getDepHP4();
			
		}else if (chargeon.equals("DEPTUGHP1HRS")){
			
			chargeonvalue = bean.getDepHP1Hrs();
			
		
		}else if (chargeon.equals("DEPTUGHP2HRS")){
			
			chargeonvalue = bean.getDepHP2Hrs();
			
		}else if (chargeon.equals("DEPTUGHP3HRS")){
			
			chargeonvalue = bean.getDepHP3Hrs();
			
		
		}else if (chargeon.equals("DEPTUGHP4HRS")){
			
			chargeonvalue = bean.getDepHP4Hrs();
			
		  }
		  else if (chargeon.equals("ARRTUGHP1HRS")){
				
				chargeonvalue = bean.getArrHP1Hrs();
				
			
			}else if (chargeon.equals("ARRTUGHP2HRS")){
				
				chargeonvalue = bean.getArrHP2Hrs();
				
			}else if (chargeon.equals("ARRTUGHP3HRS")){
				
				chargeonvalue = bean.getArrHP3Hrs();
				
			
			}else if (chargeon.equals("ARRTUGHP4HRS")){
				
				chargeonvalue = bean.getArrHP4Hrs();
				
			}
	  else if (chargeon.equals("ARRDRAFTAFT")){
		
		chargeonvalue = bean.getARRDRAFTAFT();
		
	}else if (chargeon.equals("DEPDRAFTAFT")){
		
		chargeonvalue = bean.getDEPDRAFTAFT();
		
	}else if (chargeon.equals("NOMINALTUES")){
		
		chargeonvalue = bean.getNominalTue();
		
	}//ficy  counts
	
	else if(chargeon.equals("IMPORTEMPTY20")) {
		chargeonvalue = bean.getImportEmpty20();

	}else if(chargeon.equals("IMPORTEMPTY40")) {
		chargeonvalue = bean.getImportEmpty40();

	}else if(chargeon.equals("IMPORTLADEN20")) {
		chargeonvalue = bean.getImportLaden20();

	}else if(chargeon.equals("IMPORTLADEN40")) {
		chargeonvalue = bean.getImportLaden40();

	}else if(chargeon.equals("EXPORTEMPTY20")) {
		chargeonvalue = bean.getExportEmpty20();

	}else if(chargeon.equals("EXPORTEMPTY40")) {
		chargeonvalue = bean.getExportEmpty40();

	}else if(chargeon.equals("EXPORTLADEN20")) {
		chargeonvalue = bean.getExportLaden20();

	}else if(chargeon.equals("EXPORTLADEN40")) {
		chargeonvalue = bean.getExportLaden40();

	}else if(chargeon.equals("IMPORTEMPTY20FICY")) {
		chargeonvalue = bean.getImportEmpty20FICY();

	}else if(chargeon.equals("IMPORTEMPTY40FICY")) {
		chargeonvalue = bean.getImportEmpty40FICY();

	}else if(chargeon.equals("IMPORTLADEN20FICY")) {
		chargeonvalue = bean.getImportLaden20FICY();

	}else if(chargeon.equals("IMPORTLADEN40FICY")) {
		chargeonvalue = bean.getImportLaden40FICY();

	}else if(chargeon.equals("EXPORTEMPTY20FICY")) {
		chargeonvalue = bean.getExportEmpty20FICY();

	}else if(chargeon.equals("EXPORTEMPTY40FICY")) {
		chargeonvalue = bean.getExportEmpty40FICY();

	}else if(chargeon.equals("EXPORTLADEN20FICY")) {
		chargeonvalue = bean.getExportLaden20FICY();

	}else if(chargeon.equals("EXPORTLADEN40FICY")) {
		chargeonvalue = bean.getExportLaden40FICY();

	}else if(chargeon.equals("No of HKG Pilot") && (portcode.trim().equals("CNDCB")||portcode.trim().equals("CNSHK"))) {
		chargeonvalue = Double.parseDouble(bean.getNoOfPilotage());

	}
	
		// ADDED BY SUNDAR (Tariff Update - YEMKX port)
		else if (chargeon.equals("TOTAL CARGO WEIGHT") && portcode.trim().equals("YEMKX")) {

			chargeonvalue = objPortTariffDetailExcelDAO.getTotalCargoWeight(bean.getVoyageCode(), bean.getPortCode());
			bean.setTotalCargoWeight(String.valueOf(chargeonvalue));

		}
		// END
		
		// ADDED BY SUNDAR FOR THLCH PORT (THLCH Port tariff)

		else if (chargeon.equals("DIESEL PRICE (ARRIVAL)") && portcode.trim().equals("THLCH")) {
			chargeonvalue = Double.parseDouble(bean.getDieselPriceArrival());
		}
		else if (chargeon.equals("DIESEL PRICE (DEPARTURE)") && portcode.trim().equals("THLCH")) {
			chargeonvalue = Double.parseDouble(bean.getDieselPriceDeparture());
		}

		// END
		
		// ADDED BY SUNDAR (GARBAGE CHARGES - THLCH)
		
		else if(chargeon.equals("GARHRS") && portcode.trim().equals("THLCH")) {
			chargeonvalue = bean.getGARHRS();
		}
		
		// END
		
		// ADDED BY SUNDAR FOR CNDCB PORT (HKD 2nd PILOTAGE PACKAGE TARIFF UPDATION) - (Port Tariff update - CNSHK & CNDCB)

		else if (chargeon.equals("HKGTUGINTIME") && (portcode.trim().equals("CNDCB") || portcode.trim().equals("CNSHK"))) {
			chargeonvalue = Double.parseDouble(bean.getHkgTugInTime());
		}

		else if (chargeon.equals("HKGTUGOUTTIME") && (portcode.trim().equals("CNDCB") || portcode.trim().equals("CNSHK"))) {
			chargeonvalue = Double.parseDouble(bean.getHkgTugOutTime());
		}

		// END
		
		// ADDED BY SUNDAR FOR YEHOD PORT (PORT TARIFF UPDATION _YEHOD) && (PORT TARIFF - UPDATION)

		else if (chargeon.equals("LASHINGUNLASHINGCONTAINERCOUNTONHOLIDAY") && portcode.trim().equals("YEHOD")) {
			chargeonvalue = Double.parseDouble(bean.getLashingUnlashingContainerCountOnHoliday());
		}

		else if (chargeon.equals("REHATCHCOVER") && portcode.trim().equals("YEHOD")) {
			chargeonvalue = Double.parseDouble(bean.getReHatchCover());
		}
		
		else if (chargeon.equals("LASHINGUNLASHINGCONTAINERCOUNTAFTERMIDNIGHT") && portcode.trim().equals("YEHOD")) {
			chargeonvalue = Double.parseDouble(bean.getLashingUnlashingContainerCountAfterMidNight());
		}

		else if (chargeon.equals("HATCHCOVERMOVESDURINGTHEHOLIDAY") && portcode.trim().equals("YEHOD")) {
			chargeonvalue = Double.parseDouble(bean.getHatchCoverMovesDuringTheHoliday());
		}
		
		else if (chargeon.equals("HATCHCOVERMOVESAFTERMIDNIGHT") && portcode.trim().equals("YEHOD")) {
			chargeonvalue = Double.parseDouble(bean.getHatchCoverMovesAfterMidNight());
		}
		
		else if (chargeon.equals("ARRIVAL ROB CONTAINER WEIGHT") && portcode.trim().equals("YEHOD")) {
			chargeonvalue = Double.parseDouble(bean.getArrivalRobContainerWeight());
		}

		// END
		
		// ADDED BY SUNDAR FOR EGPSE & EGPSD PORT (PORT TARIFF UPDATION _ EGPSE,EGPSD,EGALI,EGALY & EGDAM)
		
		else if(chargeon.equals("MOTOR BOAT USED DAYS") && (portcode.trim().equals("EGPSE") || portcode.trim().equals("EGPSD"))) {
			chargeonvalue = Double.parseDouble(bean.getMotorBoatUsedDays());
		}
		
		// END
		
		// ADDED BY SUNDAR FOR EGALI PORT (Port Tariff update _ EGALI port _ Crane Overtime Charges)
		
		else if(chargeon.equals("TOTALCRANEHOURS")) {
			chargeonvalue = Double.parseDouble(bean.getTotalCraneHours());
		}
		
		else if(chargeon.equals("NOOFCRANESUSED")) {
			chargeonvalue = Double.valueOf(bean.getUsedCranes());
		}
		
		// END
		
		// ADDED BY SUNDAR FOR YEHOD PORT (PORT TARIFF - UPDATION)

		else if (chargeon.equals("EMPTY20")) {
			chargeonvalue = bean.getEmpty20();
		}

		else if (chargeon.equals("EMPTY40")) {
			chargeonvalue = bean.getEmpty40();
		}

		else if (chargeon.equals("EMPTY45")) {
			chargeonvalue = bean.getEmpty45();
		}

		// END
		
		// ADDED BY SUNDAR FOR THLCH PORT (THLCH TARIFF UPDATION_TUG FUEL AND TUG BOAT OVERTIME RATE)
		
		else if (chargeon.equals("TUGHRS ON HOLIDAY")) {
			chargeonvalue = bean.getTugOneTimeArrival();
		}
		
		// END
		
		// ADDED BY SUNDAR FOR TZDAR PORT (GANG OVERTIME _TZDAR PORT_WITH EFFECTIVE FROM 01.04.2024)
		
		else if (chargeon.equals("GANG USED") && portcode.trim().equals("TZDAR")) {
			chargeonvalue = Double.parseDouble(bean.getNoOfGangsUsed());
		}
		
		// END
		
		// ADDED BY SUNDAR FOR INPAV PORT (TARIFF UPDATION_INPAV)
		
		else if (chargeon.equals("CONTAINER NUMBER") && portcode.trim().equals("INPAV")) {
			chargeonvalue = bean.getContainerNumber();
		}
		
		// END
		
		// ADDED BY SUNDAR FOR IDJKT PORT (IDJKT_PORT TARIFF)
		
		else if (chargeon.equals("NOOFIMCO")) {
			chargeonvalue = bean.getImco();
		}
		
		// END
		
		// ADDED BY SUNDAR FOR PORT ESTTI (MINIMUM MOVES PER GANG _ ESTTI TERMINAL)
		
		else if (chargeon.equals("TOTALMOVES") && portcode.trim().equals("ESTTI")) {
			chargeonvalue = bean.getTotalMoves();
		}
		
		// END
		
		// ADDED BY SUNDAR FOR PORT PSA (NUMBER OF MARINE EVENT ALERT MESSAGE - PORT TARIFF UPDATION AT PSA)

		else if (chargeon.equals("NOOFMARINEALERT") && portcode.trim().equals("PSA")) {
			chargeonvalue = Double.parseDouble(bean.getNumberOfMarineEventAlert());
		}

		// END
		

		// ADDED BY MOHAMED FOR PORT PSA (BUNKER ADJUSTMENT - PSA TARIFF)
		
		else if (chargeon.equals("BUNKERADJHOURS") && portcode.trim().equals("PSA")) {
			chargeonvalue = Double.valueOf(bean.getBunkerAdjHours());
		}

		// END
		
		// ADDED BY SUNDAR FOR PORT MAPTM (MAPTM TERMINAL TARIFF UPDATE) -- (Port Mapping - Morocco)
		
		else if (chargeon.equals("VOLUMETAXABLE") && (portcode.trim().equals("MAPTM") || portcode.trim().equals("MAAPM"))) {
			chargeonvalue = Double.valueOf(bean.getVesselNautical());
		}

		// END
		
		// ADDED BY SUNDAR FOR IDJKT PORT (SHIP GARBAGE COST AT IDJKT)
		
		else if(chargeon.equals("SHIP GARBAGE VOLUME") && portcode.trim().equals("IDJKT")) {
			chargeonvalue = Double.parseDouble(bean.getShipGarbageVolume());
		}
		
		// END
		
		// ADDED BY JAWAHIR FOR ESTTI PORT (TT2500023)
		
		else if (chargeon.equals("NOOFROPESUSEDIN") && bean.getPortCode().equalsIgnoreCase("ESTTI")) {
			chargeonvalue = Double.parseDouble(bean.getNumberOfRopesUsedIn());
		}
		
		else if (chargeon.equals("NOOFROPESUSEDOUT") && bean.getPortCode().equalsIgnoreCase("ESTTI")) {
			chargeonvalue = Double.parseDouble(bean.getNumberOfRopesUsedOut());
		}
		
		// END
		
		// ADDED BY JAWAHIR FOR IDSUB PORT (TT2500047)
		
		else if (chargeon.equals("TOTAL OIL CONSUMPTION") && bean.getPortCode().equalsIgnoreCase("IDSUB")) {
			chargeonvalue= Double.parseDouble(bean.getTotalOilConsumption());
		}
		
		// ADDED BY JAWAHIR FOR QAHMD PORT (TT2500052)
		
		else if (chargeon.equals("ANCHORAGE DAYS") && bean.getPortCode().equalsIgnoreCase("QAHMD")) {
			chargeonvalue= bean.getANCHORDAYS();
		}
		
		// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)
		
		else if (chargeon.equals("SCNT")) {
			chargeonvalue = bean.getScnt();
		}
		
		// ADDED BY JAWAHIR FOR TRIZT PORT (TT2500084)
		
		else if (chargeon.equals("TOTALHATCHCOVERMOVES")) {
			chargeonvalue = bean.getTotalHatchCoverMoves();
		}
		
		// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)
		
		else if (chargeon.equals("SDR RATE") && bean.getPortCode().equalsIgnoreCase("EGSUZ")) {
			chargeonvalue = bean.getSdrRate();
		}
		
		// ADDED BY JAWAHIR FOR EGSUZ PORT (TT2500044)
		
		else if (chargeon.equals("TIRES ON DECK") && bean.getPortCode().equalsIgnoreCase("EGSUZ")) {
			chargeonvalue = bean.getTiresOnDeck();
		}
		
		else if (chargeon.equals("BERTHUNBERTHHRS")) {
			chargeonvalue = bean.getBerthUnberthHours();
		}
		
		// ADDED BY JAWAHIR FOR LIBYA PORTS (TT2500077)
		
		else if (chargeon.equals("HATCHCOVERCBMM3")) {
			chargeonvalue = bean.getHatchCoverCbmM3();
		}
		
		// ADDED BY JAWAHIR FOR AECSP, AEKHL PORTS (TT2500111)
		
		else if (chargeon.equals("FUELPRICEFORMGO")) {
			chargeonvalue = bean.getFuelPriceForMgo();
		}
		
		// ADDED BY JAWAHIR FOR AECSP, AEKHL PORTS (TT2500111)
		
		else if (chargeon.equals("LASHINGUNLASHINGCTNR")) {
			chargeonvalue = bean.getLashingUnlashingCtnr();
		}
		
		// ADDED BY JAWAHIR FOR LIBYA PORTS (TT2500119)
		
		else if (chargeon.equals("TUGBERTHHRS")) {
			chargeonvalue = bean.getTugBerthHrs();
		}
		
		
		
		// END
		
		else {
			chargeonvalue = 0;
		}
		return chargeonvalue;
	}
	
	public double roundOffSAPT(double x) {

		try {
		        if((Math.ceil(x)-0.5)>=x){
		        x=Math.ceil(x)-0.5;
		        System.out.println(Math.ceil(x)-0.5);
		        }
		        else{
		        x=Math.ceil(x);
		        System.out.println(Math.ceil(x));
		        }
		} catch (Exception ex) {
			System.out.println(ex);
		}
		return x;
	}

	public long findDay(String bearthdate, String depadate) {
		long diffDays = 0;
		try {
			// Creates two calendars instances
			Calendar cal1 = Calendar.getInstance();
			Calendar cal2 = Calendar.getInstance();

			// Set the date for both of the calendar instance
			String date = bearthdate;
			String date1 = depadate;
			String spspace[] = date.split(" ");
			String spspace1[] = date1.split(" ");

			String shsspace[] = spspace[0].split("/");
			String shsspace1[] = spspace1[0].split("/");

			System.out.println(spspace[0]);
			// System.out.println(shsspace+"-"+Integer.parseInt(shsspace[2])+"-"+
			// Integer.parseInt(shsspace[1])+"-"+
			// Integer.parseInt(shsspace[0]));
			System.out.println(spspace1[0]);
			// System.out.println(spspace1+"-"+Integer.parseInt(spspace1[2])+"-"+
			// Integer.parseInt(spspace1[1])+"-"+
			// Integer.parseInt(spspace1[0]));

			cal1.set(Integer.parseInt(shsspace[2]), Integer.parseInt(shsspace[1]), Integer.parseInt(shsspace[0]));
			cal2.set(Integer.parseInt(shsspace1[2]), Integer.parseInt(shsspace1[1]), Integer.parseInt(shsspace1[0]));

			// Days.daysBetween(cal2.getTime(), cal1.getTime()).getDays();

			long milis1 = cal1.getTimeInMillis();
			long milis2 = cal2.getTimeInMillis();

			// Calculate difference in milliseconds
			long diff = milis2 - milis1;
			System.out.println(milis2 + "-" + milis1 + "- " + diff);

			// Calculate difference in seconds
			long diffSeconds = diff / 1000;

			// Calculate difference in minutes
			long diffMinutes = diff / (60 * 1000);

			// Calculate difference in hours
			long diffHours = diff / (60 * 60 * 1000);

			// Calculate difference in days
			diffDays = diff / (24 * 60 * 60 * 1000);

			diffDays = objPortTariffDetailExcelDAO.NoOfdays(Integer.parseInt(shsspace[2]) + "-" + Integer.parseInt(shsspace[1]) + "-" + Integer.parseInt(shsspace[0]),
					Integer.parseInt(shsspace1[2]) + "-" + Integer.parseInt(shsspace1[1]) + "-" + Integer.parseInt(shsspace1[0]));

			if (Integer.parseInt(shsspace[2]) == Integer.parseInt(shsspace1[2]) && Integer.parseInt(shsspace[1]) == Integer.parseInt(shsspace1[1])) {
				int dated = Integer.parseInt(shsspace1[0]) - Integer.parseInt(shsspace[0]);
				if (dated == diffDays) {
					diffDays = diffDays + 1;
				}
			}

			System.out.println(diffDays);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return diffDays;
	}

	public long findHrs(String bearthdate, String depadate) {
		long diffHours = 0;
		try {
			// Creates two calendars instances
			Calendar cal1 = Calendar.getInstance();
			Calendar cal2 = Calendar.getInstance();

			// Set the date for both of the calendar instance
			String date = bearthdate;
			String date1 = depadate;
			String spspace[] = date.split(" ");
			String spspace1[] = date1.split(" ");

			String shsspace[] = spspace[0].split("/");
			String shsspace1[] = spspace1[0].split("/");

			cal1.set(Integer.parseInt(shsspace[2]), Integer.parseInt(shsspace[1]), Integer.parseInt(shsspace[0]));
			cal2.set(Integer.parseInt(shsspace1[2]), Integer.parseInt(shsspace1[1]), Integer.parseInt(shsspace1[0]));

			String hrsspace[] = spspace[1].split(":");
			String hrsspace1[] = spspace1[1].split(":");

			int hrs = Integer.parseInt(hrsspace[0]);
			String da = "AM";
			if (hrs > 12) {
				hrs = hrs - 12;
				da = "PM";
			}
			String da1 = "AM";
			int hrs1 = Integer.parseInt(hrsspace1[0]);
			if (hrs1 > 12) {
				hrs1 = hrs1 - 12;
				da1 = "PM";
			}

			String dateStart = Integer.parseInt(shsspace[0]) + "/" + Integer.parseInt(shsspace[1]) + "/" + Integer.parseInt(shsspace[2]) + " " + hrs + ":" + hrsspace[0] + ":00"
					+ da;
			String dateStop = Integer.parseInt(shsspace1[0]) + "/" + Integer.parseInt(shsspace1[1]) + "/" + Integer.parseInt(shsspace1[2]) + " " + hrs1 + ":" + hrsspace1[0]
					+ ":00" + da1;

			SimpleDateFormat format = new SimpleDateFormat("yy/MM/dd HH:mm:ss");

			Date d1 = null;
			Date d2 = null;
			try {
				d1 = format.parse(dateStart);
				d2 = format.parse(dateStop);
			} catch (Exception e) {
				e.printStackTrace();
			}

			// Get msec from each, and subtract.
			long diff = d2.getTime() - d1.getTime();
			long diffSeconds = diff / 1000 % 60;
			long diffMinutes = diff / (60 * 1000) % 60;
			diffHours = diff / (60 * 60 * 1000);
			diffHours = diff / (60 * 60 * 1000);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return diffHours;
	}
	
	public Date convertStringToDate(String dateString) {
		Date formatteddate = null;
		SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
		try {
			System.out.println(dateString);
			formatteddate = formatter.parse(dateString);
			System.out.println(formatteddate);
		} catch (Exception ex) {
			System.out.println(ex);
		}
		return formatteddate;
	}
	
	
	@Override
	public void portTariffCalcExcelExport(String path, String tariffcode , List<PortTariffDetailsBean> objlist) throws CustomException {
		
		
		
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		// Blank workbook
		HSSFWorkbook workbook = new HSSFWorkbook();
		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.MAROON.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.YELLOW.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		HSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_CENTER);
		my_style1.setFillForegroundColor(HSSFColor.AQUA.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style1.setWrapText(true);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		HSSFCellStyle my_stylehead = workbook.createCellStyle();
		my_stylehead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_stylehead.setAlignment(my_style.ALIGN_CENTER);
		my_stylehead.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_stylehead.setFillPattern(my_style.SOLID_FOREGROUND);
		my_stylehead.setWrapText(true);
		Font fonthea = workbook.createFont();
		fonthea.setFontHeight((short) 200);
		fonthea.setFontName("Arial");
		fonthea.setColor(HSSFColor.BLACK.index);
		fonthea.setBoldweight(Font.BOLDWEIGHT_BOLD);
		fonthea.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		HSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style2.setWrapText(true);

		HSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style3.setWrapText(true);

		HSSFCellStyle my_style4 = workbook.createCellStyle();
		my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style4.setAlignment(my_style.ALIGN_CENTER);
		my_style4.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style4.setWrapText(true);

		HSSFCellStyle my_style5 = workbook.createCellStyle();
		my_style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style5.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style5.setAlignment(my_style.ALIGN_CENTER);
		my_style5.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style5.setWrapText(true);
		PortTariffDetailsBean objPortTariffDetailsBean   = new PortTariffDetailsBean();
		objPortTariffDetailsBean.setTariffCode(tariffcode);
		
		String vessel="",voyage="";
		List<PortTariffDetailsBean> list = objPortTariffDetailExcelDAO.getPortDetailsNewCalc(objPortTariffDetailsBean) ;
		String voyageCode = "", vesselCode = "", portCodeNew = "", portSeq = "";
		for (PortTariffDetailsBean bean1 : list) {
			voyageCode = bean1.getVoyageCode(); vesselCode = bean1.getVesselCode(); portCodeNew = bean1.getPortCode(); portSeq = bean1.getPortseq();
			if(!voyageCode.equalsIgnoreCase("") && !vesselCode.equalsIgnoreCase("") && !portCodeNew.equalsIgnoreCase("") && !portSeq.equalsIgnoreCase("")) {
				break;
			}
		}
		// ADDED BY SUNDAR FOR EGYPT PORTS (PORT TARIFF UPDATE AT EGALI AND EGEDK) -- (PORT TARIFF NEW Request - UQR - TT2500024)

		int countAudit = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EGYPT_PORT_COUNT, Integer.class,
				voyageCode.trim());

		if (countAudit > 0) {
			refreshPortTariff(ConfigurationProps.exportFilesPath, voyageCode.trim(), vesselCode.trim(), objlist, true);
			String userId = "M001";
			jdbcTemplate.update(PortTariffDetailsQueryUtil.DELETE_TARIFF_VESSEL,
					new Object[] { vesselCode.trim(), voyageCode.trim() });
			int i = 0;
			for (PortTariffDetailsBean bean : objlist) {
				String tariffcodeNew = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.TARIFF_CODE,
						String.class);
				tariffcodeNew = tariffcodeNew + i;
				if ("RITA-0003".equalsIgnoreCase(voyageCode.trim()) && "AEJE1".equalsIgnoreCase(bean.getPortCode().trim())
						&& "1".equalsIgnoreCase(bean.getPortseq().trim())) {
					bean.setTotalUsd(7176);
				}
				if ("CHAR-0003".equalsIgnoreCase(voyageCode.trim()) && "INCOK".equalsIgnoreCase(bean.getPortCode().trim())
						&& "8".equalsIgnoreCase(bean.getPortseq().trim())) {
				} else if ("NVER-0002".equalsIgnoreCase(voyageCode.trim()) && "INCOK".equalsIgnoreCase(bean.getPortCode().trim())
						&& "5".equalsIgnoreCase(bean.getPortseq().trim())) {
				} else {
					jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_TARIFF_HDR,
							new Object[] { tariffcodeNew, bean.getPortCode().trim(), bean.getVesselCode(), bean.getVoyageCode(),
									Integer.parseInt(bean.getPortseq().trim()), bean.getExchangeRate(), bean.getTotal(),
									bean.getTotalUsd(), bean.getArrivalDate(), bean.getDepartureDate(),
									bean.getBerthedDate(), bean.getGRT(), bean.getNRT(), bean.getLOA(),
									bean.getNOMOVES(), bean.getHATCHCOVER(), bean.getTugBerthNo(),
									bean.getTugUnberthNo(), bean.getTugHrsBerth(), bean.getTugHrsUnberth(),
									bean.getLOADTONS(), bean.getDISTONS(), bean.getGEARBOX(), bean.getNOHRS(),
									userId });
					i++;
				}
			}
			objlist = new ArrayList<>();
		}

		// END
		
		for (PortTariffDetailsBean bean : list) {
			int record = 3, sno = 1;
			HSSFSheet excelSheet = workbook.createSheet(bean.getPortseq() + "-" + bean.getPortCode());
			FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
			excelSheet.setColumnWidth(0, 1000);
			excelSheet.setColumnWidth(1, 7500);
			excelSheet.setColumnWidth(2, 7500);
			excelSheet.setColumnWidth(3, 5500);
			excelSheet.setColumnWidth(4, 5500);
			excelSheet.setColumnWidth(5, 5500);
			excelSheet.setColumnWidth(6, 5500);
			Row row = excelSheet.createRow((short) 0);

			excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
																// (0-based)
					1, 0, 9));
			Cell cell = row.createCell((short) 0);
			cell.setCellValue(bean.getPortCode());
			cell.setCellStyle(my_style);

			String slabdda = objPortTariffDetailExcelDAO.getExcelHeading(bean),
					slabdda1 = "TUGINHRS,TUGOUTHRS,PILOTAGEHRS,", slabda ="",slabdda_DJJIB="NODAY,PILOTAGEHRS,TUGHRS,",JED="GEARBOX40,";
					
					if("PSA".equalsIgnoreCase(bean.getPortCode())){
						slabda = slabdda1.concat(slabdda);
					}
					else if("DJJIB".equalsIgnoreCase(bean.getPortCode())){
						slabda = slabdda_DJJIB.concat(slabdda);
					}
					else if("SARGT".equalsIgnoreCase(bean.getPortCode())||"SASCT".equalsIgnoreCase(bean.getPortCode())||"SAJED".equalsIgnoreCase(bean.getPortCode())
				    ||"NCT".equalsIgnoreCase(bean.getPortCode())){
						slabda = JED.concat(slabdda);
					}
					else
						slabda = "".concat(slabdda);
					
					String slab[] = slabda.split(",");
					
					HashSet lhm = new HashSet();
					for (int i = 0; i < slab.length; i++) {
						if (slab[i] != null && !slab[i].isEmpty()) {
							lhm.add(slab[i]);
						}

					}

			Row rowv = excelSheet.createRow((short) record++);
			Cell cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("VESSEL");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(vessel);

			cellv = rowv.createCell((short) 3);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("VOYAGE");

			cellv = rowv.createCell((short) 4);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(voyage);

			rowv = excelSheet.createRow((short) record++);
			cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("ARRIVAL");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getArrivalDate());

			cellv = rowv.createCell((short) 3);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("BERTHED ON");

			cellv = rowv.createCell((short) 4);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getBerthedDate());

			rowv = excelSheet.createRow((short) record++);
			cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("SAILED ON");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getDepartureDate());

			if (bean.getPortCode().equalsIgnoreCase("OMSLL")) {

				cellv = rowv.createCell((short) 3);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF HRS");

				cellv = rowv.createCell((short) 4);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNOHRS());
			}
			
			
			
			Row row1 = excelSheet.createRow((short) record++);
			HashMap map = new HashMap();
			for (Object temp : lhm) {
				if (!isNumeric(String.valueOf(temp))) {

					String data = "";
					if (sno > 4) {

						sno = 1;
						row1 = excelSheet.createRow((short) record++);
					}

					if (sno == 1) {
						data = "C";
					}
					if (sno == 3) {
						data = "E";
					}

					Cell cell1 = row1.createCell((short) sno++);

					cell1.setCellStyle(my_stylehead);
					cell1.setCellValue(String.valueOf(temp));

					Cell cell2 = row1.createCell((short) sno++);

					cell2.setCellStyle(my_style2);
					cell2.setCellValue(getSlabonvalues(bean, convertNullString(String.valueOf(temp)), bean.getPortCode()));

					map.put(convertNullString(String.valueOf(temp)), data + record);

				}

			}
			
			if (bean.getPortCode().equalsIgnoreCase("CNXMN")) {

				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT ON BOARD");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotOnBoard());
				
				Row row111 = excelSheet.getRow((short) 5);
				cellv = row111.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("POB SAILING");

				cellv = row111.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotSailing());
			}
			
			// ADDED BY SUNDAR FOR VESSEL AGE -- (Port tariff _ INIXY)

			if (bean.getPortCode().trim().equalsIgnoreCase("ADANI") || bean.getPortCode().trim().equalsIgnoreCase("INHZA") || bean.getPortCode().trim().equalsIgnoreCase("IMICT")
					|| bean.getPortCode().trim().equalsIgnoreCase("INKRI") || bean.getPortCode().trim().equalsIgnoreCase("INKAT") || bean.getPortCode().trim().equalsIgnoreCase("INPAV")
					|| bean.getPortCode().trim().equalsIgnoreCase("INIXY")) {

				

				int nullOrEmptyCheck = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_YEAR_PLACE_BUILD_FOR_ADANI_INHZA_MICT_INKRI_INKAT_COUNT_CHECK,
						new Object[] { bean.getVesselCode() }, Integer.class);

				Row row11 = excelSheet.getRow((short) 4);

				if (nullOrEmptyCheck > 0) {

					String query1 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_YEAR_PLACE_BUILD_FOR_ADANI_INHZA_MICT_INKRI_INKAT,
							new Object[] { bean.getVesselCode() }, String.class);

					String currentYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.CURRENT_YEAR, new Object[] {}, String.class);

					int i = Integer.parseInt(query1);
					int j = Integer.parseInt(currentYear);
					int k = j - i;
					String vesselAge = Integer.toString(k);

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("Vessel Age");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setYearPlace(vesselAge);
					cellv.setCellValue(k);

				} else {

					String nullVesselAge = "0";

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("Vessel Age");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setYearPlace(nullVesselAge);
					cellv.setCellValue(nullVesselAge);

				}

			}

			// END
			
			// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT && (Port Tariff update - ESTPN) && (Port tariff - ESBST) -- (JEA _ Port Shifting charge)

			if (bean.getPortCode().equalsIgnoreCase("ESCSP") || bean.getPortCode().equalsIgnoreCase("ESBCN") || bean.getPortCode().equalsIgnoreCase("ESTPN") 
					|| bean.getPortCode().equalsIgnoreCase("ESBST") || bean.getPortCode().equalsIgnoreCase("AEJE1") || bean.getPortCode().equalsIgnoreCase("AEJE2")
					|| bean.getPortCode().equalsIgnoreCase("AEJE3") || bean.getPortCode().equalsIgnoreCase("AEJE4") || bean.getPortCode().equalsIgnoreCase("ESAPM")) {

				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("SHIFTING");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getShifting().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getShifting().trim());
				}
				
				// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT (Port tariff - ESBCN / ESCSP)

				if (bean.getPortCode().equalsIgnoreCase("ESCSP") || bean.getPortCode().equalsIgnoreCase("ESBCN")) {

					Row row12 = excelSheet.getRow((short) 5);

					String queryForMonth = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_month, new Object[] { bean.getDepartureDate() }, String.class);

					String queryForYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_year, new Object[] { bean.getDepartureDate() }, String.class);

					String portCode = "%" + bean.getPortCode().trim() + "%";

					int daCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DA_COUNT,
							new Object[] { Integer.parseInt(queryForMonth), Integer.parseInt(queryForYear), portCode.trim() }, Integer.class);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("TOTAL DA COUNT");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(daCount);
					bean.setDaCount(String.valueOf(daCount));

				}

				// END
				
			}

			// END
			
			// ADDED BY SUGAND - Discount in CITPL port

			if (bean.getPortCode().equalsIgnoreCase("CITPL")) {

				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				Date dateCITPLsailed = null;
				try {
					dateCITPLsailed = sdf.parse(bean.getDepartureDate());
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				Date dateCITPL = null;
				Date dateCITPLNew = null;
				try {
					dateCITPL = sdf.parse("01/01/2023");
					dateCITPLNew = sdf.parse("31/03/2023");
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

				if (dateCITPLsailed.after(dateCITPLNew)) {

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("TOTAL TEUS");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);

					Integer totalteus = 0;

					String compCode = jdbcTemplate.queryForObject("select company_wise from voyage where voyage_id=?", new Object[] { bean.getVoyageCode() }, String.class);

					if (("C0003".equals(compCode)) || ("C0028".equals(compCode))) {
						totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_SIN,
								new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
					} else {
						totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_DXB,
								new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
					}

					cellv.setCellValue(totalteus);

					Row row12 = excelSheet.getRow((short) 6);
					cellv = row12.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("DISCOUNT PERCENTAGE");
					String portduespercent = "";

					String grt = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_GRT, new Object[] { vessel }, String.class);

					double grtconv = Double.valueOf(grt);
					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);

					if (grtconv >= 0 && grtconv <= 30000) {

						if (totalteus >= 0 & totalteus <= 1000) {
							portduespercent = "30";
						} else if (totalteus >= 1001 & totalteus <= 2000) {
							portduespercent = "30";
						} else if (totalteus >= 2001 & totalteus <= 3000) {
							portduespercent = "30";
						}
					} else if (grtconv >= 30001 && grtconv <= 60000) {

						if (totalteus >= 0 & totalteus <= 1000) {
							portduespercent = "30";
						} else if (totalteus >= 1001 & totalteus <= 2000) {
							portduespercent = "30";
						} else if (totalteus >= 2001 & totalteus <= 3000) {
							portduespercent = "30";
						}
					}

					cellv.setCellValue(portduespercent);

				} else if (dateCITPLsailed.after(dateCITPL)) {

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("TOTAL TEUS");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);

					Integer totalteus = 0;

					String compCode = jdbcTemplate.queryForObject("select company_wise from voyage where voyage_id=?", new Object[] { bean.getVoyageCode() }, String.class);

					if (("C0003".equals(compCode)) || ("C0028".equals(compCode))) {
						totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_SIN,
								new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
					} else {
						totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_DXB,
								new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
					}

					cellv.setCellValue(totalteus);

					Row row12 = excelSheet.getRow((short) 6);
					cellv = row12.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("DISCOUNT PERCENTAGE");
					String portduespercent = "";

					String grt = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_GRT, new Object[] { vessel }, String.class);

					double grtconv = Double.valueOf(grt);
					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);

					if (grtconv >= 0 && grtconv <= 30000) {

						if (totalteus >= 0 & totalteus <= 1000) {
							portduespercent = "20";
						} else if (totalteus >= 1001 & totalteus <= 2000) {
							portduespercent = "20";
						} else if (totalteus >= 2001 & totalteus <= 3000) {
							portduespercent = "25";
						}
					} else if (grtconv >= 30001 && grtconv <= 60000) {

						if (totalteus >= 0 & totalteus <= 1000) {
							portduespercent = "20";
						} else if (totalteus >= 1001 & totalteus <= 2000) {
							portduespercent = "25";
						} else if (totalteus >= 2001 & totalteus <= 3000) {
							portduespercent = "25";
						}
					}

					cellv.setCellValue(portduespercent);

				}
				
				// ADDED BY SUNDAR (Lashing / Unlashing - CITPL)
				
				Row row11 = excelSheet.getRow((short) 8);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("LASHING/UNLASHING");

				cellv = row11.createCell((short) 6);
                cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getLashingUnlashing());
				
				// END

			}

			// END
			
			// ADDED BY SUNDAR FOR YEADE PORT (Lashing and Unlashing charges at YEADE port)
			
			if (bean.getPortCode().equalsIgnoreCase("YEADE")) {

				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("LASHING/UNLASHING");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getLashingUnlashing());
			}
			
			// END
			
			// ADDED BY SUNDAR FOR DJJIB PORT (Port tariff - DJIBOUTI) -- (ANCHORAGE DUES FOR 4 DAYS AND MORE _ DJJIB PORT)

			if (bean.getPortCode().equalsIgnoreCase("DJJIB")) {
				
				try {

					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date dateDJJIBsailed = null;
					dateDJJIBsailed = sdf.parse(bean.getDepartureDate());
					Date dateDJJIB = sdf.parse("01/06/2023");

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("ANCHDAYS");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);

					double chargeonvalue = 0.0;

					chargeonvalue = findDay(bean.getArrivalDate(), bean.getArrivalDateAway());

					// ADDED BY SUNDAR FOR DJJIB PORT (Anchorage Charge - DJJIB)

//					if (dateDJJIBsailed.after(dateDJJIB) || dateDJJIBsailed.equals(dateDJJIB)) {
//
//						if (chargeonvalue <= 1) {
//
//							chargeonvalue = 2;
//
//						} else if (chargeonvalue > 1 && chargeonvalue <= 3) {
//
//							chargeonvalue = 4;
//
//						} else {
//
//							chargeonvalue = 2;
//
//						}
//
//						cellv.setCellValue(chargeonvalue);
//						bean.setANCHDAYS(chargeonvalue);
//
//					} else {

						cellv.setCellValue(chargeonvalue);
						bean.setANCHDAYS(chargeonvalue);

//					}
						
					Row row12 = excelSheet.getRow((short) 5);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("ARRIVED HARBOUR AWAY");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getArrivalDateAway());

				} catch (Exception e) {
					e.printStackTrace();

				}

			}

			// END
			
			// ADDED BY SUNDAR FOR PORT SASCT (Additional Shifting Charge - SASCT port) && (PORT TARIFF UPDATION_ SARGT & SCT_SHIFTING CHARGES)

			if (bean.getPortCode().equalsIgnoreCase("SASCT") || bean.getPortCode().equalsIgnoreCase("SARGT")) {

				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("ADDITIONAL SHIFTING");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getAdditionalShifting().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getAdditionalShifting().trim());
				}
			}

			// END
			
			// ADDED BY SUNDAR FOR PORT THLCH (Port tariff - THLCH _ PCC)

			if (bean.getPortCode().trim().equalsIgnoreCase("THLCH")) {

				int ftCountFor20 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_PCC_20_FT_COUNT,
						new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);

				int ftCountFor40 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_PCC_40_FT_COUNT,
						new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);

				Row row11 = excelSheet.getRow((short) 4);
				Row row12 = excelSheet.getRow((short) 5);
				Row row13 = excelSheet.getRow((short) 6);
				Row row14 = excelSheet.getRow((short) 7);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF CONTAINER PCC 20 FT");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				bean.setFtCountFor20(ftCountFor20);
				cellv.setCellValue(ftCountFor20);

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF CONTAINER PCC 40 FT");

				cellv = row12.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				bean.setFtCountFor40(ftCountFor40);
				cellv.setCellValue(ftCountFor40);
				
				cellv = row13.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT ON BOARD");

				cellv = row13.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotOnBoard());
				
				cellv = row14.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT AWAY/FWE");

				cellv = row14.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotAway());

			}

			// END
			
			// ADDED BY SUNDAR FOR PORT CICT (ITT charge - Lanka)

//			if (bean.getPortCode().trim().equalsIgnoreCase("CICT")) {
//
//				Row row11 = excelSheet.getRow((short) 4);
//				Row row12 = excelSheet.getRow((short) 5);
//				Row row13 = excelSheet.getRow((short) 6);
//
//				cellv = row11.createCell((short) 5);
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF ITT CONTAINER 20 FT");
//
//				cellv = row11.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(bean.getItt20Container());
//
//				cellv = row12.createCell((short) 5);
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF ITT CONTAINER 40 FT");
//
//				cellv = row12.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(bean.getItt40Container());
//
//				cellv = row13.createCell((short) 5);
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF ITT CONTAINER 45 FT");
//
//				cellv = row13.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(bean.getItt45Container());
//
//			}

			// END
			
			// ADDED BY SUNDAR FOR SAGT PORT (MARSALINER TBL ITT)

//			if (bean.getPortCode().trim().equalsIgnoreCase("SAGT")) {
//
//				Row row11 = excelSheet.getRow((short) 4);
//				Row row12 = excelSheet.getRow((short) 5);
//
//				cellv = row11.createCell((short) 5);
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF ITT CONTAINER 20 FT");
//
//				cellv = row11.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(bean.getItt20Container());
//
//				cellv = row12.createCell((short) 5);
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF ITT CONTAINER 40 FT");
//
//				cellv = row12.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(bean.getItt40Container());
//
//			}

			// END
			
			// ADDED BY SUNDAR FOR JOAQJ PORT (M.V.Safeen 21.05.2023)

			if (bean.getPortCode().trim().equalsIgnoreCase("JOAQJ")) {

				Row row11 = excelSheet.getRow((short) 4);
				Row row12 = excelSheet.getRow((short) 5);
				
				int dayCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DAY_COUNT,
						new Object[] { bean.getVoyageCode(), bean.getPortseq() }, Integer.class);

				int nightCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_NIGHT_COUNT,
						new Object[] { bean.getVoyageCode(), bean.getPortseq() }, Integer.class);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NUMBER OF DAYS");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				bean.setDayCount(dayCount);
				cellv.setCellValue(dayCount);

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NUMBER OF NIGHTS");

				cellv = row12.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				bean.setNightCount(nightCount);
				cellv.setCellValue(nightCount);

			}

			// END
			
			// ADDED BY SUNDAR FOR TURKEY PORTS (DARDANELLES passage Use - Option in Departure Report -Turkey) && (Port tariff - TRGEM)

//			if (bean.getPortCode().equalsIgnoreCase("TRKMX") || 
//				bean.getPortCode().equalsIgnoreCase("TRDIL") || 
//				bean.getPortCode().equalsIgnoreCase("TRALI") || 
//				bean.getPortCode().equalsIgnoreCase("TRAMB") || 
//				bean.getPortCode().equalsIgnoreCase("TRSOC") || 
//				bean.getPortCode().equalsIgnoreCase("TRGEM") ||
//				bean.getPortCode().equalsIgnoreCase("TRIZT")) {
//
//				Row row11 = excelSheet.getRow((short) 3);
//				cellv = row11.createCell((short) 5);
//
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("DARDANELLES PASSAGE");
//
//				cellv = row11.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				if (!bean.getDardanellesPassage().trim().equalsIgnoreCase("YES")) {
//					cellv.setCellValue("NO");
//				} else {
//					cellv.setCellValue(bean.getDardanellesPassage().trim());
//				}
//			}

			// END
			
			// ADDED BY SUNDAR FOR PSA PORT (PORT TARIFF AND DEPARTURE REPORT UPDATION_PSA_BMAR-REP1)

			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			Date datePSAsailed = null;
			Date datePSA = null;
			try {
				datePSAsailed = sdf.parse(bean.getDepartureDate());
				datePSA = sdf.parse("01/05/2024");
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			if (bean.getPortCode().equalsIgnoreCase("PSA") && (datePSAsailed.before(datePSA))) {

				Row row11 = excelSheet.getRow((short) 3);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("BUNKER ADJ. HOURS");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getBunkerAdjHours().trim());
			}
			
			// ADDED BY SUNDAR FOR ITVDL PORT (Port Tariff update - ITVDL)

			if (bean.getPortCode().equalsIgnoreCase("ITVDL")) {

				Row row11 = excelSheet.getRow((short) 4);
				Row row12 = excelSheet.getRow((short) 5);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("TUG SERVICE WITHOUT SHIP AID");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				if (!bean.getTugServiceWithoutShipAid().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getTugServiceWithoutShipAid().trim());
				}

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("TUG PUSHING/MANOEUVRING");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				if (!bean.getTugPushing().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getTugPushing().trim());
				}

			}

			// END
			
			// ADDED BY SUNDAR FOR MAROC & MASOM PORT START [Morocco PORT Tariff] && (PORT TARIFF _ MAAGA)

			if (bean.getPortCode().equalsIgnoreCase("MAROC") || bean.getPortCode().equalsIgnoreCase("MASOM") || bean.getPortCode().equalsIgnoreCase("MAAGA")) {

				Row row11 = excelSheet.getRow((short) 4);
				Row row12 = excelSheet.getRow((short) 5);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF WATCHMAN");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNoOfWatchman().trim());

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF SHIFT");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNoOfShift().trim());
				
				// ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA)
				
				if(bean.getPortCode().equalsIgnoreCase("MAAGA")) {
					
					Row row13 = excelSheet.getRow((short) 6);
					Row row14 = excelSheet.getRow((short) 7);
					
					cellv = row13.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("Arrival Speedboat Hrs(Qty)");

					cellv = row13.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getArrivalSpeedBoatHrs().trim());

					cellv = row14.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("Departure Speedboat Hrs(Qty)");

					cellv = row14.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getDepartureSpeedBoatHrs().trim());
					
				}
				
				// END

			}
			
			// END
			
			// ADDED BY SUNDAR FOR ESVGO PORT (Port Tariff - ESVGO)

			if (bean.getPortCode().equalsIgnoreCase("ESVGO")) {

				Row row12 = excelSheet.getRow((short) 4);

				String queryForMonth = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_month, new Object[] { bean.getDepartureDate() }, String.class);

				String queryForYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_year, new Object[] { bean.getDepartureDate() }, String.class);

				String portCode = "%" + bean.getPortCode().trim() + "%";

				int daCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DA_COUNT,
						new Object[] { Integer.parseInt(queryForMonth), Integer.parseInt(queryForYear), portCode.trim() }, Integer.class);

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("TOTAL DA COUNT");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(daCount);
				bean.setDaCount(String.valueOf(daCount));
				
				// ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port) -- (PORT TARIFF NEW Request - ESVGO - TT2500027)
				
				double noOfHours = 0.0;
				double birthHrsAdd = 0.0;
				double birthHrsStable = 0.0;
				
				Date date1 = null, date2 = null;
				try {
					date1 = sdf.parse(bean.getDepartureDate());
					date2 = sdf.parse("01/01/2025");
				} catch (Exception e) {
					e.printStackTrace();
				}

				String birthHrs = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_FOR_ESVGO,
						new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, String.class);
				String birthHrsActual = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_ACTUAL_FOR_ESVGO,
						new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, String.class);
				if (birthHrs != null && !birthHrs.equalsIgnoreCase("")) {
					String ESVGOCOUNT = birthHrs.substring(birthHrs.lastIndexOf(".") + 1);
					int FinalCountForESVGO = Integer.parseInt(ESVGOCOUNT);
					if (FinalCountForESVGO > 0) {
						if (FinalCountForESVGO < 5) {
							birthHrsAdd = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_ADD_FOR_ESVGO,
									new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, Double.class);
							noOfHours = birthHrsAdd;
						} else {
							birthHrsStable = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_STABLE_FOR_ESVGO,
									new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, Double.class);
							noOfHours = birthHrsStable;
						}
					} else {
						noOfHours = Math.round(Double.parseDouble(birthHrsActual));
					}
				} else {
					noOfHours = Math.round(Double.parseDouble(birthHrsActual));
				}
				
				if(date1.after(date2) || date1.equals(date2)) {
					if(noOfHours > 15 & noOfHours < 24) {
						noOfHours = 15;
					}
				}
				
				Row row13 = excelSheet.getRow((short) 5);
				Row row14 = excelSheet.getRow((short) 6);
				Row row15 = excelSheet.getRow((short) 7);
				
				cellv = row13.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("FIRST LINE ASHORE");
				
				cellv = row13.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getFirstLineAshore());
				
				cellv = row14.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("LAST LINE ASHORE");
				
				cellv = row14.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getLastLineAshore());
				
				cellv = row15.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NOHRS (HARBOUR DUES TAX)");
				
				cellv = row15.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(noOfHours);
				
				// END

			}

			// END
			
			// ADDED BY SUNDAR FOR INCCU PORT (INCCU port Report - Update) -- (PORT TARIFF NEW Request - INCCU - TT2500045)

			if (bean.getPortCode().equalsIgnoreCase("INCCU")) {

				Row row11 = excelSheet.getRow((short) 3);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("DOUBLE BANGING");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getDoubleBanging().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getDoubleBanging().trim());
				}
				
				Row row111 = excelSheet.getRow((short) 4);
				cellv = row111.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NEAPING PRIORITY");

				cellv = row111.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getNeapingPriority().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getNeapingPriority().trim());
				}
				
				cellv = row11.createCell((short) 7);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NSD IDLE BERTH DATE");

				cellv = row11.createCell((short) 8);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNsdIdleBerthDate().trim());

				cellv = row111.createCell((short) 7);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NSD IDLE UNBERTH DATE");

				cellv = row111.createCell((short) 8);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNsdIdleUnberthDate().trim());
				
				Row row12 = excelSheet.getRow((short) 5);
				
				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("VESSEL READY FOR SAILING DATE");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getContactedPilotForSailDate().trim());
			}

			// END
			
			// ADDED BY SUNDAR FOR SAPT & PICT PORT (WATCHMEN CHARGE _ PICT & SAPT (Port tariff))

			if (bean.getPortCode().equalsIgnoreCase("PICT") || bean.getPortCode().equalsIgnoreCase("SAPT") || bean.getPortCode().equalsIgnoreCase("KGTL")) {

				Row row12 = excelSheet.getRow((short) 4);
				Row row13 = excelSheet.getRow((short) 5);
				Row row11 = excelSheet.getRow((short) 6);

				int getNormalDaysShiftCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_SHIFT_WISE_COUNT_NORMAL_DAYS,
						new Object[] { bean.getVoyageCode().trim(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

				int getSundayShiftCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_SHIFT_WISE_COUNT_SUNDAY,
						new Object[] { bean.getVoyageCode().trim(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("SHIFT WISE COUNT (NORMAL DAYS)");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(getNormalDaysShiftCount);

				cellv = row13.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("SHIFT WISE COUNT (SUNDAY)");

				cellv = row13.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(getSundayShiftCount);
				
				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("BERTH 1 & 2");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				if (!bean.getBerthOneAndTwo().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getBerthOneAndTwo().trim());
				}

			}

			// END
			
			// ADDED BY SUNDAR FOR OMSOH PORT (Port Tariff - OMSOH)

			if (bean.getPortCode().equalsIgnoreCase("OMSOH")) {

				Row row11 = excelSheet.getRow((short) 3);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("CRANE OT HOURS");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
			    cellv.setCellValue(bean.getCraneOtHours().trim());
			    
			}

			// END
			
			// ADDED BY SUNDAR FOR MYPKG PORT START (PORT TARIFF UPDATION _ MYPKG PORT ( ADDITIONAL TUG USAGE ))

			if (bean.getPortCode().equalsIgnoreCase("MYPKG")) {

				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("ADDITIONAL TUG USED");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getAdditionalTugUsed().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getAdditionalTugUsed().trim());
				}
			}

			// END
			
			// ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034)

			if (bean.getPortCode().equalsIgnoreCase("MYPKG")) {

				Row row11 = excelSheet.getRow((short) 5);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("ADDITIONAL TUG USED - TUG IN");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getAdditionalTugUsedIn().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getAdditionalTugUsedIn().trim());
				}
			}

			// END
			
			// ADDED BY MOHAMED FOR PORT BHBAH (PORT TARIFF UPDATE Request -BHBAH,EGSOK,OMSLL - TT2500110)

			if (bean.getPortCode().trim().equalsIgnoreCase("BHBAH")) {

				Row row11 = excelSheet.getRow((short) 4);
				
				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT ON BOARD");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotOnBoard());
				
				Row row12 = excelSheet.getRow((short) 5);

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT AWAY/FWE");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotAway());

			}

			// END
			
			// ADDED BY SUNDAR FOR ESALG PORT (PORT TARIFF UPDATE_MINIMUM MOVES PER GANG_ ESALG)

			if (bean.getPortCode().trim().equalsIgnoreCase("ESALG")) {

				Row row11 = excelSheet.getRow((short) 4);
				
				int totalMovesCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_MOVES,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("TOTAL MOVES");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				bean.setTotalMovesCount(totalMovesCount);
				cellv.setCellValue(totalMovesCount);

			}

			// END
			
			// ADDED BY SUNDAR FOR PORT CNTAO (Port tariff - CNTAO)

//			if (bean.getPortCode().equalsIgnoreCase("CNTAO")) {
//
//				Row row11 = excelSheet.getRow((short) 4);
//				cellv = row11.createCell((short) 5);
//
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF CONTAINER");
//
//				cellv = row11.createCell((short) 6);
//
//				int cntaoContainerCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_CNTAO_CONTAINERS_COUNT,
//						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(cntaoContainerCount);
//			}

			// END
			
			List listDetails = new ArrayList();
			if (bean.getPortCode().trim().equals("KWSAA") || bean.getPortCode().trim().equals("KWSWK") || bean.getPortCode().trim().equals("KWKWI")) {
				
				
				listDetails = objPortTariffDetailExcelDAO.getSHBSHKPorttariff(bean, map);
			} else if (bean.getPortCode().trim().equals("OMSOH")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getSOHARPorttariff(bean, map);
			} else if (bean.getPortCode().trim().equals("UQR") || bean.getPortCode().trim().equals("IQBGT") || bean.getPortCode().trim().equals("IQUQC") || bean.getPortCode().trim().equals("IQSS")
					|| bean.getPortCode().trim().equals("IQSK") || bean.getPortCode().trim().equals("IQSJ") || bean.getPortCode().trim().equals("IQSG")
					|| bean.getPortCode().trim().equals("IQKAZ") || bean.getPortCode().trim().equals("ICT") || bean.getPortCode().trim().equals("IQSP") || bean.getPortCode().trim().equals("BMT")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getUQRIQSKPorttariff(bean, map, false);

			} else if (bean.getPortCode().trim().equals("SAGT") || bean.getPortCode().trim().equals("JCT") || bean.getPortCode().trim().equals("CICT")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getCMBPorttariff(bean, map);
			} else {
				listDetails = objPortTariffDetailExcelDAO.getNewPorttariff(bean, map, false);
			}

			String ServiceCalculation = "0";
			String TotalCalculation = "0";
			String rebatecost = "0";
			String ServiceCalculationUSD = "0";
			String TotalCalculationUSD = "0";
			String KHFTotalCalculation = "0";
			String KHFTotalCalculationUSD = "0";
			String Servicerebate = "0";
			String Servicerebatehatch = "0";
			String hatchgearcharges = "0";

			// record = record + 2;
			record++;
//			setExcelHeader(excelSheet, my_style1, record++, bean.getRebate());

			PortTariffDetailsBean r = new PortTariffDetailsBean();
			r.setPortCode(bean.getPortCode());
			
			// ADDED BY SUNDAR FOR PORT TARIFF SEGGRAGATION
			
			List listDetailsPortExpenses = new ArrayList();
			List listDetailsTerminalExpenses = new ArrayList();
			List listDetailsOtherExpenses = new ArrayList();
			int portExpenses = 0, terminalExpenses = 0, otherExpenses = 0;

			for (int i = 0; i < listDetails.size(); i++) {

				List details = (List) listDetails.get(i);

				int lastIndex = details.size() - 1;

				if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("PORT EXPENSES")) {

					listDetailsPortExpenses.add(details);

				} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("TERMINAL/CONTAINER")) {

					listDetailsTerminalExpenses.add(details);

				} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("OTHER EXPENSES")) {

					listDetailsOtherExpenses.add(details);

				}

			}

			for (int i = 0; i < listDetailsPortExpenses.size(); i++) {

				if (portExpenses == 0) {
					setExcelHeaderPortExpenses(excelSheet, my_style1, record++, bean.getRebate());
					portExpenses = 1;
				}

				List details = (List) listDetailsPortExpenses.get(i);

				for (int j = 1; j < details.size() - 5; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					/*
					 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase ("CONSOLIDATED MARINE CHARGE"))){
					 * if(bean.getNOHRS() > 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test");
					 * System.out.println(String.valueOf (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() +
					 * ",0)"); } } }
					 */
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().trim().equals("AECSP")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
								|| String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-BERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println(
										"Port : " + bean.getPortCode() + " :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println(
										"Port : " + bean.getPortCode() + " :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println(
										"Port : " + bean.getPortCode() + " :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().trim().equals("AECSP")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
								|| String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						/*
						 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals ("-")) {
						 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record + ",0)");
						 * cell1.setCellFormula("round(G" + record + "/F" + record + ",0)"); }
						 * 
						 * } }
						 */
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							/*
							 * if (!bean.getPortCode().equals("INKAT")) { cell1.setCellFormula("IF(H" +
							 * record + "=\"\",0,ROUND(H" + record + "*1,2)) "); } else {
							 * cell1.setCellFormula("ROUND(0,0)"); }
							 */

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}

						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}

				}

			}

			for (int i = 0; i < listDetailsTerminalExpenses.size(); i++) {

				if (terminalExpenses == 0) {
					setExcelHeaderTerminalExpenses(excelSheet, my_style1, record++, bean.getRebate());
					terminalExpenses = 1;
				}

				List details = (List) listDetailsTerminalExpenses.get(i);

				for (int j = 1; j < details.size() - 5; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					/*
					 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase ("CONSOLIDATED MARINE CHARGE"))){
					 * if(bean.getNOHRS() > 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test");
					 * System.out.println(String.valueOf (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() +
					 * ",0)"); } } }
					 */
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().trim().equals("AECSP")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
								|| String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-BERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println(
										"Port : " + bean.getPortCode() + " :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println(
										"Port : " + bean.getPortCode() + " :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println(
										"Port : " + bean.getPortCode() + " :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().trim().equals("AECSP")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
								|| String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						/*
						 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals ("-")) {
						 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record + ",0)");
						 * cell1.setCellFormula("round(G" + record + "/F" + record + ",0)"); }
						 * 
						 * } }
						 */
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							/*
							 * if (!bean.getPortCode().equals("INKAT")) { cell1.setCellFormula("IF(H" +
							 * record + "=\"\",0,ROUND(H" + record + "*1,2)) "); } else {
							 * cell1.setCellFormula("ROUND(0,0)"); }
							 */

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}

						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}

				}

			}

			for (int i = 0; i < listDetailsOtherExpenses.size(); i++) {

				if (otherExpenses == 0) {
					setExcelHeaderOtherExpenses(excelSheet, my_style1, record++, bean.getRebate());
					otherExpenses = 1;
				}

				List details = (List) listDetailsOtherExpenses.get(i);

				for (int j = 1; j < details.size() - 5; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					/*
					 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase ("CONSOLIDATED MARINE CHARGE"))){
					 * if(bean.getNOHRS() > 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test");
					 * System.out.println(String.valueOf (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() +
					 * ",0)"); } } }
					 */
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().trim().equals("AECSP")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
								|| String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-BERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println(
										"Port : " + bean.getPortCode() + " :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println(
										"Port : " + bean.getPortCode() + " :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println(
										"Port : " + bean.getPortCode() + " :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().trim().equals("AECSP")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
								|| String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						/*
						 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals ("-")) {
						 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record + ",0)");
						 * cell1.setCellFormula("round(G" + record + "/F" + record + ",0)"); }
						 * 
						 * } }
						 */
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							/*
							 * if (!bean.getPortCode().equals("INKAT")) { cell1.setCellFormula("IF(H" +
							 * record + "=\"\",0,ROUND(H" + record + "*1,2)) "); } else {
							 * cell1.setCellFormula("ROUND(0,0)"); }
							 */

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}

						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}

				}

			}
			
			/*for (int i = 0; i < listDetails.size(); i++) {

				//USD, [HATCH COVER CHARGES, 45.05000, , 45.05000 * (E8), 810.9, Y, null], , 1.0, flat, ]
				
				List details = (List) listDetails.get(i);

				for (int j = 1; j < details.size() - 4; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 3)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					
					 * if(bean.getPortCode().equals("OMSLL") &&
					 * (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase
					 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() >
					 * 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else {
					 * System.out.println("test");
					 * System.out.println(String.valueOf
					 * (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" +
					 * String.valueOf(lsubdetails.get(3)).trim() + ",0)"); } } }
					 
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						if ((bean.getPortCode().equals("AEKHL")  || bean.getPortCode().trim().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;
						
						
						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-BERTHING"))) {


							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode()+" :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round(" + convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
								
								
								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5); 
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);
						     
							}
							
							
						}
						
						

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {


							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode()+" :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round(" + convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
								
								
								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5); 
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);
						     
							}
							
							
						}
						

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode()+" :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round(" + convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().trim().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						
						 * if(bean.getPortCode().equals("OMSLL") &&
						 * (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS()
						 * > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals
						 * ("-")) { cell1.setCellFormula("round(0,0)"); } else {
						 * System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record
						 * + ",0)"); cell1.setCellFormula("round(G" + record +
						 * "/F" + record + ",0)"); }
						 * 
						 * } }
						 
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3")  || bean.getPortCode().equals("AEJE4") || bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*" + (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*" + bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record +"=\"\",0,ROUND(H" + record +"*1,2)) ");

							if (!bean.getPortCode().equals("INKAT")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");
							} else {
								cell1.setCellFormula("ROUND(0,0)");
							}

							if(String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}

						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}

				}

			}*/

			Row row2 = excelSheet.createRow((short) record++);
			sno = 1;

			Cell cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue(String.valueOf("GST"));

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			String GSTlocal = "";
			String GST = "";
			HSSFFormulaEvaluator formulaEval = workbook.getCreationHelper().createFormulaEvaluator();

			if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",0)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else {
				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			}

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3")  || bean.getPortCode().equals("AEJE4")) {
				String setdata = "G" + record + "/" + 3.67;
				cell1.setCellFormula("round(" + setdata + ",0)");
				GST = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				String setdata = "G" + record + "/" + 3.75;
				cell1.setCellFormula("round(" + setdata + ",2)");
				GST = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				GST = formulaEval.evaluate(cell1).formatAsString();
			} else {*/
				cell1.setCellFormula("round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				GST = formulaEval.evaluate(cell1).formatAsString();

			/*}*/
			System.out.println("GST" + GST);
			System.out.println("GSTlocal" + GSTlocal);
			bean.setGST(Double.valueOf(GST));
			bean.setGSTlocal(Double.valueOf(GSTlocal));
			if (bean.getRebate() != 0) {

				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula("IF(H" + record + "=\"\",0,round((" + Servicerebate + ")*" + bean.getServiceTax() + "/" + 100 + ",2)) ");

				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula("round((" + hatchgearcharges + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				Servicerebatehatch = Servicerebatehatch + "+J" + record;

				rebatecost = rebatecost + "+I" + record;

			}
			TotalCalculation = TotalCalculation + "+G" + record;
			TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

			Row row3 = excelSheet.createRow((short) record++);
			sno = 1;

			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue(String.valueOf("TOTAL"));

			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

				cell1.setCellFormula("round(" + TotalCalculation + ",0)");

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().trim().equals("AECSP")) {

				 Date arrival= convertStringToDate(bean.getArrivalDate());
				 Date conditionalDate = convertStringToDate("01/01/2019");
				 
				 if( arrival.after(conditionalDate) || arrival.equals(conditionalDate)){
					 cell1.setCellFormula("round(" + TotalCalculation + ",2)");
				 }else if (arrival.before(conditionalDate)){
					 cell1.setCellFormula("round(IF((" + TotalCalculation + ")<11100," + (TotalCalculation) + "," + (11100 + "+" + KHFTotalCalculation) + "),2)");
				 }
				
				
			} else {
				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			}

			// bean.setTotal(Double.parseDouble(evaluator.evaluateInCell(cell1).toString()));
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3")  || bean.getPortCode().equals("AEJE4")) {
				String data = "G" + record + "/" + 3.67;
				cell1.setCellFormula("round(" + data + ",0)");

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				String data = "G" + record + "/" + 3.75;
				cell1.setCellFormula("round(" + data + ",2)");

			} else if (bean.getPortCode().equals("OMSOH")) {
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",0)");

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",2)");

			} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().trim().equals("AECSP")) {
				double val = 11100 / 3.67;
				cell1.setCellFormula("round(G" + record + "/" + 3.67 + ",2)");
			} else {*/
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",2)");

		/*	}*/

			if (bean.getRebate() != 0) {

				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style4);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula(rebatecost);

				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style4);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula(Servicerebatehatch);

			}

			// bean.setTotalUsd(Double.parseDouble(evaluator.evaluateInCell(cell1).toString()));

			objlist.add(bean);
		}
		String fileName = "";
		
		fileName = writeExcel(workbook, path, voyage);
		
	/*	PortTariffDetailExcelDAOImpl.jeacall2=false;
		PortTariffDetailExcelDAOImpl.jeacall3=false;*/
		
		

		
	}

	@Override
	public synchronized PortTariffDetailsBean portTariffExcelExportDA(String exportFilesPath, String voyage, String vessel, String port, List<PortTariffDetailsBean> objlist) {
		// TODO Auto-generated method stub
		String fileName = "";
		PortTariffDetailsBean PortTariffDetailsBeanObj = new PortTariffDetailsBean();
		
		try {
		
		
		JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
		// Blank workbook
		HSSFWorkbook workbook = new HSSFWorkbook();
		HSSFCellStyle my_style = workbook.createCellStyle();
		my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style.setAlignment(my_style.ALIGN_CENTER);
		my_style.setFillForegroundColor(HSSFColor.MAROON.index);
		my_style.setFillPattern(my_style.SOLID_FOREGROUND);
		Font font = workbook.createFont();
		font.setFontHeight((short) 200);
		font.setFontName("Arial");
		font.setColor(HSSFColor.YELLOW.index);
		font.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 15);
		my_style.setFont(font);
		HSSFCellStyle my_style1 = workbook.createCellStyle();
		my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style1.setAlignment(my_style.ALIGN_CENTER);
		my_style1.setFillForegroundColor(HSSFColor.AQUA.index);
		my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style1.setWrapText(true);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		HSSFCellStyle my_stylehead = workbook.createCellStyle();
		my_stylehead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		my_stylehead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_stylehead.setAlignment(my_style.ALIGN_CENTER);
		my_stylehead.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_stylehead.setFillPattern(my_style.SOLID_FOREGROUND);
		my_stylehead.setWrapText(true);
		Font fonthea = workbook.createFont();
		fonthea.setFontHeight((short) 200);
		fonthea.setFontName("Arial");
		fonthea.setColor(HSSFColor.BLACK.index);
		fonthea.setBoldweight(Font.BOLDWEIGHT_BOLD);
		fonthea.setFontHeightInPoints((short) 10);
		my_style1.setFont(font1);

		HSSFCellStyle my_style2 = workbook.createCellStyle();
		my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style2.setWrapText(true);

		HSSFCellStyle my_style3 = workbook.createCellStyle();
		my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style3.setWrapText(true);

		HSSFCellStyle my_style4 = workbook.createCellStyle();
		my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
		my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style4.setAlignment(my_style.ALIGN_CENTER);
		my_style4.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style4.setWrapText(true);

		HSSFCellStyle my_style5 = workbook.createCellStyle();
		my_style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
		my_style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
		my_style5.setAlignment(HSSFCellStyle.ALIGN_LEFT);
		my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		my_style5.setAlignment(my_style.ALIGN_CENTER);
		my_style5.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
		my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
		my_style5.setWrapText(true);
		
		// ADDED BY SUNDAR FOR EGYPT PORTS (PORT TARIFF UPDATE AT EGALI AND EGEDK) -- (PORT TARIFF NEW Request - UQR - TT2500024)
		
		int countAudit = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EGYPT_PORT_COUNT, Integer.class,
				voyage.trim());

		if (countAudit > 0) {
			refreshPortTariff(ConfigurationProps.exportFilesPath, voyage, vessel, objlist, true);
			String userId = "M001";
			jdbcTemplate.update(PortTariffDetailsQueryUtil.DELETE_TARIFF_VESSEL, new Object[] { vessel, voyage });
			int i = 0;
			for (PortTariffDetailsBean bean : objlist) {
				String tariffcode = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.TARIFF_CODE, String.class);
				tariffcode = tariffcode + i;
				if ("RITA-0003".equalsIgnoreCase(voyage) && "AEJE1".equalsIgnoreCase(bean.getPortCode())
						&& "1".equalsIgnoreCase(bean.getPortseq().trim())) {
					bean.setTotalUsd(7176);
				}
				if ("CHAR-0003".equalsIgnoreCase(voyage) && "INCOK".equalsIgnoreCase(bean.getPortCode())
						&& "8".equalsIgnoreCase(bean.getPortseq().trim())) {
				} else if ("NVER-0002".equalsIgnoreCase(voyage) && "INCOK".equalsIgnoreCase(bean.getPortCode())
						&& "5".equalsIgnoreCase(bean.getPortseq().trim())) {
				} else {
					jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_TARIFF_HDR,
							new Object[] { tariffcode, bean.getPortCode(), bean.getVesselCode(), bean.getVoyageCode(),
									Integer.parseInt(bean.getPortseq().trim()), bean.getExchangeRate(), bean.getTotal(),
									bean.getTotalUsd(), bean.getArrivalDate(), bean.getDepartureDate(),
									bean.getBerthedDate(), bean.getGRT(), bean.getNRT(), bean.getLOA(),
									bean.getNOMOVES(), bean.getHATCHCOVER(), bean.getTugBerthNo(),
									bean.getTugUnberthNo(), bean.getTugHrsBerth(), bean.getTugHrsUnberth(),
									bean.getLOADTONS(), bean.getDISTONS(), bean.getGEARBOX(), bean.getNOHRS(),
									userId });
					i++;
				}
			}
			objlist = new ArrayList<>();
		}
				
		// END
		
		String manaulCalcParam="";
		List<PortTariffDetailsBean> list = new ArrayList<>();
		List<PortTariffDetailsBean> list1 = objPortTariffDetailExcelDAO.getPortDetails(vessel, voyage,  manaulCalcParam);
		for(PortTariffDetailsBean bean : list1){
			String[] ports = port.split("-");
			
			if(bean.getPortseq().trim().equalsIgnoreCase(ports[0].trim())){
				list.add(bean);
			}
		}
		
		PortTariffDetailsBean actualObj=null;
		
		for (PortTariffDetailsBean bean : list) {
			
			actualObj = bean;
			int record = 3, sno = 1;
			HSSFSheet excelSheet = workbook.createSheet("Corrected  "+bean.getPortseq() + "-" + bean.getPortCode());
			FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
			excelSheet.setColumnWidth(0, 1000);
			excelSheet.setColumnWidth(1, 7500);
			excelSheet.setColumnWidth(2, 7500);
			excelSheet.setColumnWidth(3, 5500);
			excelSheet.setColumnWidth(4, 5500);
			excelSheet.setColumnWidth(5, 5500);
			excelSheet.setColumnWidth(6, 5500);
			Row row = excelSheet.createRow((short) 0);

			excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
																// (0-based)
					1, 0, 9));
			Cell cell = row.createCell((short) 0);
			cell.setCellValue(bean.getPortCode());
			cell.setCellStyle(my_style);

			String slabdda = objPortTariffDetailExcelDAO.getExcelHeading(bean),
					slabdda1 = "TUGINHRS,TUGOUTHRS,PILOTAGEHRS,", slabda ="",slabdda_DJJIB="NODAY,PILOTAGEHRS,TUGHRS,",JED="GEARBOX40,";
					
					if("PSA".equalsIgnoreCase(bean.getPortCode())){
						slabda = slabdda1.concat(slabdda);
					}
					else if("DJJIB".equalsIgnoreCase(bean.getPortCode())){
						slabda = slabdda_DJJIB.concat(slabdda);
					}
					else if("SARGT".equalsIgnoreCase(bean.getPortCode())||"SASCT".equalsIgnoreCase(bean.getPortCode())||"SAJED".equalsIgnoreCase(bean.getPortCode())
				    ||"NCT".equalsIgnoreCase(bean.getPortCode())){
						slabda = JED.concat(slabdda);
					}
					else
						slabda = "".concat(slabdda);
					
					String slab[] = slabda.split(",");
					
					HashSet lhm = new HashSet();
					for (int i = 0; i < slab.length; i++) {
						if (slab[i] != null && !slab[i].isEmpty()) {
							lhm.add(slab[i]);
						}

					}

			Row rowv = excelSheet.createRow((short) record++);
			Cell cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("VESSEL");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(vessel);

			cellv = rowv.createCell((short) 3);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("VOYAGE");

			cellv = rowv.createCell((short) 4);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(voyage);

			rowv = excelSheet.createRow((short) record++);
			cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("ARRIVAL");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getArrivalDate());

			cellv = rowv.createCell((short) 3);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("BERTHED ON");

			cellv = rowv.createCell((short) 4);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getBerthedDate());

			rowv = excelSheet.createRow((short) record++);
			cellv = rowv.createCell((short) 1);

			cellv.setCellStyle(my_stylehead);
			cellv.setCellValue("SAILED ON");

			cellv = rowv.createCell((short) 2);

			cellv.setCellStyle(my_style2);
			cellv.setCellValue(bean.getDepartureDate());

			if (bean.getPortCode().equalsIgnoreCase("OMSLL")) {

				cellv = rowv.createCell((short) 3);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF HRS");

				cellv = rowv.createCell((short) 4);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNOHRS());
			}
			
			
			
			Row row1 = excelSheet.createRow((short) record++);
			HashMap map = new HashMap();
			for (Object temp : lhm) {
				if (!isNumeric(String.valueOf(temp))) {

					String data = "";
					if (sno > 4) {

						sno = 1;
						row1 = excelSheet.createRow((short) record++);
					}

					if (sno == 1) {
						data = "C";
					}
					if (sno == 3) {
						data = "E";
					}

					Cell cell1 = row1.createCell((short) sno++);

					cell1.setCellStyle(my_stylehead);
					cell1.setCellValue(String.valueOf(temp));

					Cell cell2 = row1.createCell((short) sno++);

					cell2.setCellStyle(my_style2);
					cell2.setCellValue(getSlabonvalues(bean, convertNullString(String.valueOf(temp)), bean.getPortCode()));

					map.put(convertNullString(String.valueOf(temp)), data + record);

				}

			}
			
			if (bean.getPortCode().equalsIgnoreCase("CNXMN")) {

				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT ON BOARD");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotOnBoard());
				
				Row row111 = excelSheet.getRow((short) 5);
				cellv = row111.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("POB SAILING");

				cellv = row111.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotSailing());
			}
			
			// ADDED BY SUNDAR FOR VESSEL AGE -- (Port tariff _ INIXY)

			if (bean.getPortCode().trim().equalsIgnoreCase("ADANI") || bean.getPortCode().trim().equalsIgnoreCase("INHZA") || bean.getPortCode().trim().equalsIgnoreCase("IMICT")
					|| bean.getPortCode().trim().equalsIgnoreCase("INKRI") || bean.getPortCode().trim().equalsIgnoreCase("INKAT") || bean.getPortCode().trim().equalsIgnoreCase("INPAV")
					|| bean.getPortCode().trim().equalsIgnoreCase("INIXY")) {

				

				int nullOrEmptyCheck = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_YEAR_PLACE_BUILD_FOR_ADANI_INHZA_MICT_INKRI_INKAT_COUNT_CHECK,
						new Object[] { bean.getVesselCode() }, Integer.class);

				Row row11 = excelSheet.getRow((short) 4);

				if (nullOrEmptyCheck > 0) {

					String query1 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_YEAR_PLACE_BUILD_FOR_ADANI_INHZA_MICT_INKRI_INKAT,
							new Object[] { bean.getVesselCode() }, String.class);

					String currentYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.CURRENT_YEAR, new Object[] {}, String.class);

					int i = Integer.parseInt(query1);
					int j = Integer.parseInt(currentYear);
					int k = j - i;
					String vesselAge = Integer.toString(k);

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("Vessel Age");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setYearPlace(vesselAge);
					cellv.setCellValue(k);

				} else {

					String nullVesselAge = "0";

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("Vessel Age");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setYearPlace(nullVesselAge);
					cellv.setCellValue(nullVesselAge);

				}

			}

			// END
			
			// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT && (Port Tariff update - ESTPN) && (Port tariff - ESBST) -- (JEA _ Port Shifting charge)

			if (bean.getPortCode().equalsIgnoreCase("ESCSP") || bean.getPortCode().equalsIgnoreCase("ESBCN") || bean.getPortCode().equalsIgnoreCase("ESTPN") 
					|| bean.getPortCode().equalsIgnoreCase("ESBST") || bean.getPortCode().equalsIgnoreCase("AEJE1") || bean.getPortCode().equalsIgnoreCase("AEJE2")
					|| bean.getPortCode().equalsIgnoreCase("AEJE3") || bean.getPortCode().equalsIgnoreCase("AEJE4") || bean.getPortCode().equalsIgnoreCase("ESAPM")) {

				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("SHIFTING");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getShifting().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getShifting().trim());
				}
				
				// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT (Port tariff - ESBCN / ESCSP)

				if (bean.getPortCode().equalsIgnoreCase("ESCSP") || bean.getPortCode().equalsIgnoreCase("ESBCN")) {

					Row row12 = excelSheet.getRow((short) 5);

					String queryForMonth = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_month, new Object[] { bean.getDepartureDate() }, String.class);

					String queryForYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_year, new Object[] { bean.getDepartureDate() }, String.class);

					String portCode = "%" + bean.getPortCode().trim() + "%";

					int daCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DA_COUNT,
							new Object[] { Integer.parseInt(queryForMonth), Integer.parseInt(queryForYear), portCode.trim() }, Integer.class);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("TOTAL DA COUNT");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(daCount);
					bean.setDaCount(String.valueOf(daCount));

				}

				// END
				
			}

			// END
			
			// ADDED BY SUGAND - Discount in CITPL port

			if (bean.getPortCode().equalsIgnoreCase("CITPL")) {

				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				Date dateCITPLsailed = null;
				try {
					dateCITPLsailed = sdf.parse(bean.getDepartureDate());
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				Date dateCITPL = null;
				Date dateCITPLNew = null;
				try {
					dateCITPL = sdf.parse("01/01/2023");
					dateCITPLNew = sdf.parse("31/03/2023");
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

				if (dateCITPLsailed.after(dateCITPLNew)) {

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("TOTAL TEUS");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);

					Integer totalteus = 0;

					String compCode = jdbcTemplate.queryForObject("select company_wise from voyage where voyage_id=?", new Object[] { bean.getVoyageCode() }, String.class);

					if (("C0003".equals(compCode)) || ("C0028".equals(compCode))) {
						totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_SIN,
								new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
					} else {
						totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_DXB,
								new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
					}

					cellv.setCellValue(totalteus);

					Row row12 = excelSheet.getRow((short) 6);
					cellv = row12.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("DISCOUNT PERCENTAGE");
					String portduespercent = "";

					String grt = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_GRT, new Object[] { vessel }, String.class);

					double grtconv = Double.valueOf(grt);
					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);

					if (grtconv >= 0 && grtconv <= 30000) {

						if (totalteus >= 0 & totalteus <= 1000) {
							portduespercent = "30";
						} else if (totalteus >= 1001 & totalteus <= 2000) {
							portduespercent = "30";
						} else if (totalteus >= 2001 & totalteus <= 3000) {
							portduespercent = "30";
						}
					} else if (grtconv >= 30001 && grtconv <= 60000) {

						if (totalteus >= 0 & totalteus <= 1000) {
							portduespercent = "30";
						} else if (totalteus >= 1001 & totalteus <= 2000) {
							portduespercent = "30";
						} else if (totalteus >= 2001 & totalteus <= 3000) {
							portduespercent = "30";
						}
					}

					cellv.setCellValue(portduespercent);

				} else if (dateCITPLsailed.after(dateCITPL)) {

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("TOTAL TEUS");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);

					Integer totalteus = 0;

					String compCode = jdbcTemplate.queryForObject("select company_wise from voyage where voyage_id=?", new Object[] { bean.getVoyageCode() }, String.class);

					if (("C0003".equals(compCode)) || ("C0028".equals(compCode))) {
						totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_SIN,
								new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
					} else {
						totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_DXB,
								new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
					}

					cellv.setCellValue(totalteus);

					Row row12 = excelSheet.getRow((short) 6);
					cellv = row12.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("DISCOUNT PERCENTAGE");
					String portduespercent = "";

					String grt = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_GRT, new Object[] { vessel }, String.class);

					double grtconv = Double.valueOf(grt);
					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);

					if (grtconv >= 0 && grtconv <= 30000) {

						if (totalteus >= 0 & totalteus <= 1000) {
							portduespercent = "20";
						} else if (totalteus >= 1001 & totalteus <= 2000) {
							portduespercent = "20";
						} else if (totalteus >= 2001 & totalteus <= 3000) {
							portduespercent = "25";
						}
					} else if (grtconv >= 30001 && grtconv <= 60000) {

						if (totalteus >= 0 & totalteus <= 1000) {
							portduespercent = "20";
						} else if (totalteus >= 1001 & totalteus <= 2000) {
							portduespercent = "25";
						} else if (totalteus >= 2001 & totalteus <= 3000) {
							portduespercent = "25";
						}
					}

					cellv.setCellValue(portduespercent);

				}
				
				// ADDED BY SUNDAR (Lashing / Unlashing - CITPL)
				
				Row row11 = excelSheet.getRow((short) 8);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("LASHING/UNLASHING");

				cellv = row11.createCell((short) 6);
                cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getLashingUnlashing());
				
				// END

			}

			// END
			
			// ADDED BY SUNDAR FOR YEADE PORT (Lashing and Unlashing charges at YEADE port)
			
			if (bean.getPortCode().equalsIgnoreCase("YEADE")) {

				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("LASHING/UNLASHING");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getLashingUnlashing());
			}
			
			// END
			
			// ADDED BY SUNDAR FOR DJJIB PORT (Port tariff - DJIBOUTI) -- (ANCHORAGE DUES FOR 4 DAYS AND MORE _ DJJIB PORT)

			if (bean.getPortCode().equalsIgnoreCase("DJJIB")) {
				
				try {

					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date dateDJJIBsailed = null;
					dateDJJIBsailed = sdf.parse(bean.getDepartureDate());
					Date dateDJJIB = sdf.parse("01/06/2023");

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("ANCHDAYS");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);

					double chargeonvalue = 0.0;

					chargeonvalue = findDay(bean.getArrivalDate(), bean.getArrivalDateAway());

					// ADDED BY SUNDAR FOR DJJIB PORT (Anchorage Charge - DJJIB)

//					if (dateDJJIBsailed.after(dateDJJIB) || dateDJJIBsailed.equals(dateDJJIB)) {
//
//						if (chargeonvalue <= 1) {
//
//							chargeonvalue = 2;
//
//						} else if (chargeonvalue > 1 && chargeonvalue <= 3) {
//
//							chargeonvalue = 4;
//
//						} else {
//
//							chargeonvalue = 2;
//
//						}
//
//						cellv.setCellValue(chargeonvalue);
//						bean.setANCHDAYS(chargeonvalue);
//
//					} else {

						cellv.setCellValue(chargeonvalue);
						bean.setANCHDAYS(chargeonvalue);

//					}
						
					Row row12 = excelSheet.getRow((short) 5);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("ARRIVED HARBOUR AWAY");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getArrivalDateAway());

				} catch (Exception e) {
					e.printStackTrace();

				}

			}

			// END
			
			// ADDED BY SUNDAR FOR PORT SASCT (Additional Shifting Charge - SASCT port) && (PORT TARIFF UPDATION_ SARGT & SCT_SHIFTING CHARGES)

			if (bean.getPortCode().equalsIgnoreCase("SASCT") || bean.getPortCode().equalsIgnoreCase("SARGT")) {

				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("ADDITIONAL SHIFTING");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getAdditionalShifting().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getAdditionalShifting().trim());
				}
			}

			// END
			
			// ADDED BY SUNDAR FOR PORT THLCH (Port tariff - THLCH _ PCC)

			if (bean.getPortCode().trim().equalsIgnoreCase("THLCH")) {

				int ftCountFor20 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_PCC_20_FT_COUNT,
						new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);

				int ftCountFor40 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_PCC_40_FT_COUNT,
						new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);

				Row row11 = excelSheet.getRow((short) 4);
				Row row12 = excelSheet.getRow((short) 5);
				Row row13 = excelSheet.getRow((short) 6);
				Row row14 = excelSheet.getRow((short) 7);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF CONTAINER PCC 20 FT");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				bean.setFtCountFor20(ftCountFor20);
				cellv.setCellValue(ftCountFor20);

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF CONTAINER PCC 40 FT");

				cellv = row12.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				bean.setFtCountFor40(ftCountFor40);
				cellv.setCellValue(ftCountFor40);
				
				cellv = row13.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT ON BOARD");

				cellv = row13.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotOnBoard());
				
				cellv = row14.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT AWAY/FWE");

				cellv = row14.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotAway());

			}

			// END
			
			// ADDED BY SUNDAR FOR PORT CICT (ITT charge - Lanka)

//			if (bean.getPortCode().trim().equalsIgnoreCase("CICT")) {
//
//				Row row11 = excelSheet.getRow((short) 4);
//				Row row12 = excelSheet.getRow((short) 5);
//				Row row13 = excelSheet.getRow((short) 6);
//
//				cellv = row11.createCell((short) 5);
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF ITT CONTAINER 20 FT");
//
//				cellv = row11.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(bean.getItt20Container());
//
//				cellv = row12.createCell((short) 5);
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF ITT CONTAINER 40 FT");
//
//				cellv = row12.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(bean.getItt40Container());
//
//				cellv = row13.createCell((short) 5);
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF ITT CONTAINER 45 FT");
//
//				cellv = row13.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(bean.getItt45Container());
//
//			}

			// END
			
			// ADDED BY SUNDAR FOR SAGT PORT (MARSALINER TBL ITT)

//			if (bean.getPortCode().trim().equalsIgnoreCase("SAGT")) {
//
//				Row row11 = excelSheet.getRow((short) 4);
//				Row row12 = excelSheet.getRow((short) 5);
//
//				cellv = row11.createCell((short) 5);
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF ITT CONTAINER 20 FT");
//
//				cellv = row11.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(bean.getItt20Container());
//
//				cellv = row12.createCell((short) 5);
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF ITT CONTAINER 40 FT");
//
//				cellv = row12.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(bean.getItt40Container());
//
//			}

			// END
			
			// ADDED BY SUNDAR FOR JOAQJ PORT (M.V.Safeen 21.05.2023)

			if (bean.getPortCode().trim().equalsIgnoreCase("JOAQJ")) {

				Row row11 = excelSheet.getRow((short) 4);
				Row row12 = excelSheet.getRow((short) 5);
				
				int dayCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DAY_COUNT,
						new Object[] { bean.getVoyageCode(), bean.getPortseq() }, Integer.class);

				int nightCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_NIGHT_COUNT,
						new Object[] { bean.getVoyageCode(), bean.getPortseq() }, Integer.class);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NUMBER OF DAYS");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				bean.setDayCount(dayCount);
				cellv.setCellValue(dayCount);

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NUMBER OF NIGHTS");

				cellv = row12.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				bean.setNightCount(nightCount);
				cellv.setCellValue(nightCount);

			}

			// END
			
			// ADDED BY SUNDAR FOR TURKEY PORTS (DARDANELLES passage Use - Option in Departure Report -Turkey) && (Port tariff - TRGEM)

//			if (bean.getPortCode().equalsIgnoreCase("TRKMX") || 
//				bean.getPortCode().equalsIgnoreCase("TRDIL") || 
//				bean.getPortCode().equalsIgnoreCase("TRALI") || 
//				bean.getPortCode().equalsIgnoreCase("TRAMB") || 
//				bean.getPortCode().equalsIgnoreCase("TRSOC") || 
//				bean.getPortCode().equalsIgnoreCase("TRGEM") || 
//				bean.getPortCode().equalsIgnoreCase("TRIZT")) {
//
//				Row row11 = excelSheet.getRow((short) 3);
//				cellv = row11.createCell((short) 5);
//
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("DARDANELLES PASSAGE");
//
//				cellv = row11.createCell((short) 6);
//
//				cellv.setCellStyle(my_style2);
//				if (!bean.getDardanellesPassage().trim().equalsIgnoreCase("YES")) {
//					cellv.setCellValue("NO");
//				} else {
//					cellv.setCellValue(bean.getDardanellesPassage().trim());
//				}
//			}

			// END
			
			// ADDED BY SUNDAR FOR PSA PORT (PORT TARIFF AND DEPARTURE REPORT UPDATION_PSA_BMAR-REP1)

			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			Date datePSAsailed = null;
			Date datePSA = null;
			try {
				datePSAsailed = sdf.parse(bean.getDepartureDate());
				datePSA = sdf.parse("01/05/2024");
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

			if (bean.getPortCode().equalsIgnoreCase("PSA") && (datePSAsailed.before(datePSA))) {

				Row row11 = excelSheet.getRow((short) 3);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("BUNKER ADJ. HOURS");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getBunkerAdjHours().trim());
			}
			
			// ADDED BY SUNDAR FOR ITVDL PORT (Port Tariff update - ITVDL)

			if (bean.getPortCode().equalsIgnoreCase("ITVDL")) {

				Row row11 = excelSheet.getRow((short) 4);
				Row row12 = excelSheet.getRow((short) 5);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("TUG SERVICE WITHOUT SHIP AID");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				if (!bean.getTugServiceWithoutShipAid().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getTugServiceWithoutShipAid().trim());
				}

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("TUG PUSHING/MANOEUVRING");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				if (!bean.getTugPushing().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getTugPushing().trim());
				}

			}

			// END
			
			// ADDED BY SUNDAR FOR MAROC & MASOM PORT START [Morocco PORT Tariff] && (PORT TARIFF _ MAAGA)

			if (bean.getPortCode().equalsIgnoreCase("MAROC") || bean.getPortCode().equalsIgnoreCase("MASOM") || bean.getPortCode().equalsIgnoreCase("MAAGA")) {

				Row row11 = excelSheet.getRow((short) 4);
				Row row12 = excelSheet.getRow((short) 5);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF WATCHMAN");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNoOfWatchman().trim());

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NO OF SHIFT");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNoOfShift().trim());
				
				// ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA)
				
				if(bean.getPortCode().equalsIgnoreCase("MAAGA")) {
					
					Row row13 = excelSheet.getRow((short) 6);
					Row row14 = excelSheet.getRow((short) 7);
					
					cellv = row13.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("Arrival Speedboat Hrs(Qty)");

					cellv = row13.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getArrivalSpeedBoatHrs().trim());

					cellv = row14.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("Departure Speedboat Hrs(Qty)");

					cellv = row14.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getDepartureSpeedBoatHrs().trim());
					
				}
				
				// END

			}
			
			// END
			
			// ADDED BY SUNDAR FOR ESVGO PORT (Port Tariff - ESVGO)

			if (bean.getPortCode().equalsIgnoreCase("ESVGO")) {

				Row row12 = excelSheet.getRow((short) 4);

				String queryForMonth = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_month, new Object[] { bean.getDepartureDate() }, String.class);

				String queryForYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_year, new Object[] { bean.getDepartureDate() }, String.class);

				String portCode = "%" + bean.getPortCode().trim() + "%";

				int daCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DA_COUNT,
						new Object[] { Integer.parseInt(queryForMonth), Integer.parseInt(queryForYear), portCode.trim() }, Integer.class);

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("TOTAL DA COUNT");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(daCount);
				bean.setDaCount(String.valueOf(daCount));
				
				// ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port) -- (PORT TARIFF NEW Request - ESVGO - TT2500027)
				
				double noOfHours = 0.0;
				double birthHrsAdd = 0.0;
				double birthHrsStable = 0.0;
				
				Date date1 = sdf.parse(bean.getDepartureDate());
				Date date2 = sdf.parse("01/01/2025");

				String birthHrs = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_FOR_ESVGO,
						new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, String.class);
				String birthHrsActual = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_ACTUAL_FOR_ESVGO,
						new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, String.class);
				if (birthHrs != null && !birthHrs.equalsIgnoreCase("")) {
					String ESVGOCOUNT = birthHrs.substring(birthHrs.lastIndexOf(".") + 1);
					int FinalCountForESVGO = Integer.parseInt(ESVGOCOUNT);
					if (FinalCountForESVGO > 0) {
						if (FinalCountForESVGO < 5) {
							birthHrsAdd = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_ADD_FOR_ESVGO,
									new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, Double.class);
							noOfHours = birthHrsAdd;
						} else {
							birthHrsStable = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_STABLE_FOR_ESVGO,
									new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, Double.class);
							noOfHours = birthHrsStable;
						}
					} else {
						noOfHours = Math.round(Double.parseDouble(birthHrsActual));
					}
				} else {
					noOfHours = Math.round(Double.parseDouble(birthHrsActual));
				}
				
				if(date1.after(date2) || date1.equals(date2)) {
					if(noOfHours > 15 & noOfHours < 24) {
						noOfHours = 15;
					}
				}
				
				Row row13 = excelSheet.getRow((short) 5);
				Row row14 = excelSheet.getRow((short) 6);
				Row row15 = excelSheet.getRow((short) 7);
				
				cellv = row13.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("FIRST LINE ASHORE");
				
				cellv = row13.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getFirstLineAshore());
				
				cellv = row14.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("LAST LINE ASHORE");
				
				cellv = row14.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getLastLineAshore());
				
				cellv = row15.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NOHRS (HARBOUR DUES TAX)");
				
				cellv = row15.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(noOfHours);
				
				// END

			}

			// END
			
			// ADDED BY SUNDAR FOR INCCU PORT (INCCU port Report - Update) -- (PORT TARIFF NEW Request - INCCU - TT2500045)

			if (bean.getPortCode().equalsIgnoreCase("INCCU")) {

				Row row11 = excelSheet.getRow((short) 3);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("DOUBLE BANGING");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getDoubleBanging().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getDoubleBanging().trim());
				}
				
				Row row111 = excelSheet.getRow((short) 4);
				cellv = row111.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NEAPING PRIORITY");

				cellv = row111.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getNeapingPriority().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getNeapingPriority().trim());
				}
				
				cellv = row11.createCell((short) 7);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NSD IDLE BERTH DATE");

				cellv = row11.createCell((short) 8);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNsdIdleBerthDate().trim());

				cellv = row111.createCell((short) 7);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("NSD IDLE UNBERTH DATE");

				cellv = row111.createCell((short) 8);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getNsdIdleUnberthDate().trim());
				
				Row row12 = excelSheet.getRow((short) 5);
				
				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("VESSEL READY FOR SAILING DATE");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getContactedPilotForSailDate().trim());
			}

			// END
			
			// ADDED BY SUNDAR FOR SAPT & PICT PORT (WATCHMEN CHARGE _ PICT & SAPT (Port tariff))

			if (bean.getPortCode().equalsIgnoreCase("PICT") || bean.getPortCode().equalsIgnoreCase("SAPT") || bean.getPortCode().equalsIgnoreCase("KGTL")) {

				Row row12 = excelSheet.getRow((short) 4);
				Row row13 = excelSheet.getRow((short) 5);
				Row row11 = excelSheet.getRow((short) 6);

				int getNormalDaysShiftCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_SHIFT_WISE_COUNT_NORMAL_DAYS,
						new Object[] { bean.getVoyageCode().trim(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

				int getSundayShiftCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_SHIFT_WISE_COUNT_SUNDAY,
						new Object[] { bean.getVoyageCode().trim(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("SHIFT WISE COUNT (NORMAL DAYS)");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(getNormalDaysShiftCount);

				cellv = row13.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("SHIFT WISE COUNT (SUNDAY)");

				cellv = row13.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(getSundayShiftCount);
				
				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("BERTH 1 & 2");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				if (!bean.getBerthOneAndTwo().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getBerthOneAndTwo().trim());
				}

			}

			// END
			
			// ADDED BY SUNDAR FOR OMSOH PORT (Port Tariff - OMSOH)

			if (bean.getPortCode().equalsIgnoreCase("OMSOH")) {

				Row row11 = excelSheet.getRow((short) 3);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("CRANE OT HOURS");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
			    cellv.setCellValue(bean.getCraneOtHours().trim());
			    
			}

			// END
			
			// ADDED BY SUNDAR FOR MYPKG PORT START (PORT TARIFF UPDATION _ MYPKG PORT ( ADDITIONAL TUG USAGE ))

			if (bean.getPortCode().equalsIgnoreCase("MYPKG")) {

				Row row11 = excelSheet.getRow((short) 4);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("ADDITIONAL TUG USED");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getAdditionalTugUsed().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getAdditionalTugUsed().trim());
				}
			}

			// END
			
			// ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034)

			if (bean.getPortCode().equalsIgnoreCase("MYPKG")) {

				Row row11 = excelSheet.getRow((short) 5);
				cellv = row11.createCell((short) 5);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("ADDITIONAL TUG USED - TUG IN");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				if (!bean.getAdditionalTugUsedIn().trim().equalsIgnoreCase("YES")) {
					cellv.setCellValue("NO");
				} else {
					cellv.setCellValue(bean.getAdditionalTugUsedIn().trim());
				}
			}

			// END
			
			// ADDED BY MOHAMED FOR PORT BHBAH (PORT TARIFF UPDATE Request -BHBAH,EGSOK,OMSLL - TT2500110)

			if (bean.getPortCode().trim().equalsIgnoreCase("BHBAH")) {

				Row row11 = excelSheet.getRow((short) 4);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT ON BOARD");

				cellv = row11.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotOnBoard());

				Row row12 = excelSheet.getRow((short) 5);

				cellv = row12.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("PILOT AWAY/FWE");

				cellv = row12.createCell((short) 6);
				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getPilotAway());

			}

			// END
			
			// ADDED BY SUNDAR FOR ESALG PORT (PORT TARIFF UPDATE_MINIMUM MOVES PER GANG_ ESALG)

			if (bean.getPortCode().trim().equalsIgnoreCase("ESALG")) {

				Row row11 = excelSheet.getRow((short) 4);
				
				int totalMovesCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_MOVES,
						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

				cellv = row11.createCell((short) 5);
				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("TOTAL MOVES");

				cellv = row11.createCell((short) 6);

				cellv.setCellStyle(my_style2);
				bean.setTotalMovesCount(totalMovesCount);
				cellv.setCellValue(totalMovesCount);

			}

			// END
			
			// ADDED BY SUNDAR FOR PORT CNTAO (Port tariff - CNTAO)

//			if (bean.getPortCode().equalsIgnoreCase("CNTAO")) {
//
//				Row row11 = excelSheet.getRow((short) 4);
//				cellv = row11.createCell((short) 5);
//
//				cellv.setCellStyle(my_stylehead);
//				cellv.setCellValue("NO OF CONTAINER");
//
//				cellv = row11.createCell((short) 6);
//
//				int cntaoContainerCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_CNTAO_CONTAINERS_COUNT,
//						new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);
//
//				cellv.setCellStyle(my_style2);
//				cellv.setCellValue(cntaoContainerCount);
//			}

			// END
			
			List listDetails = new ArrayList();
			if (bean.getPortCode().trim().equals("KWSAA") || bean.getPortCode().trim().equals("KWSWK") || bean.getPortCode().trim().equals("KWKWI")) {
				
				
				listDetails = objPortTariffDetailExcelDAO.getSHBSHKPorttariff(bean, map);
			} else if (bean.getPortCode().trim().equals("OMSOH")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getSOHARPorttariff(bean, map);
			} else if (bean.getPortCode().trim().equals("UQR") || bean.getPortCode().trim().equals("IQBGT") || bean.getPortCode().trim().equals("IQUQC") || bean.getPortCode().trim().equals("IQSS")
					|| bean.getPortCode().trim().equals("IQSK") || bean.getPortCode().trim().equals("IQSJ") || bean.getPortCode().trim().equals("IQSG")
					|| bean.getPortCode().trim().equals("IQKAZ") || bean.getPortCode().trim().equals("ICT") || bean.getPortCode().trim().equals("IQSP") || bean.getPortCode().trim().equals("BMT")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getUQRIQSKPorttariff(bean, map, false);

			} else if (bean.getPortCode().trim().equals("SAGT") || bean.getPortCode().trim().equals("JCT") || bean.getPortCode().trim().equals("CICT")) {
				
				

				listDetails = objPortTariffDetailExcelDAO.getCMBPorttariff(bean, map);
			} else {
				listDetails = objPortTariffDetailExcelDAO.getNewPorttariffNew(bean, map, false);
			}

			String ServiceCalculation = "0";
			String TotalCalculation = "0";
			String rebatecost = "0";
			String ServiceCalculationUSD = "0";
			String TotalCalculationUSD = "0";
			String KHFTotalCalculation = "0";
			String KHFTotalCalculationUSD = "0";
			String Servicerebate = "0";
			String Servicerebatehatch = "0";
			String hatchgearcharges = "0";

			// record = record + 2;
			record++;
//			setExcelHeader(excelSheet, my_style1, record++, bean.getRebate());

			PortTariffDetailsBean r = new PortTariffDetailsBean();
			r.setPortCode(bean.getPortCode());
			
			// ADDED BY SUNDAR FOR PORT TARIFF SEGGRAGATION
			
			List listDetailsPortExpenses = new ArrayList();
			List listDetailsTerminalExpenses = new ArrayList();
			List listDetailsOtherExpenses = new ArrayList();
			int portExpenses = 0, terminalExpenses = 0, otherExpenses = 0;

			for (int i = 0; i < listDetails.size(); i++) {

				List details = (List) listDetails.get(i);

				int lastIndex = details.size() - 1;

				if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("PORT EXPENSES")) {

					listDetailsPortExpenses.add(details);

				} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("TERMINAL/CONTAINER")) {

					listDetailsTerminalExpenses.add(details);

				} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("OTHER EXPENSES")) {

					listDetailsOtherExpenses.add(details);

				}

			}

			for (int i = 0; i < listDetailsPortExpenses.size(); i++) {

				if (portExpenses == 0) {
					setExcelHeaderPortExpenses(excelSheet, my_style1, record++, bean.getRebate());
					portExpenses = 1;
				}

				List details = (List) listDetailsPortExpenses.get(i);

				for (int j = 1; j < details.size() - 5; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					/*
					 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase ("CONSOLIDATED MARINE CHARGE"))){
					 * if(bean.getNOHRS() > 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test");
					 * System.out.println(String.valueOf (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() +
					 * ",0)"); } } }
					 */
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-BERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						/*
						 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals ("-")) {
						 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record + ",0)");
						 * cell1.setCellFormula("round(G" + record + "/F" + record + ",0)"); }
						 * 
						 * } }
						 */
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							/*
							 * if (!bean.getPortCode().equals("INKAT")) { cell1.setCellFormula("IF(H" +
							 * record + "=\"\",0,ROUND(H" + record + "*1,2)) "); } else {
							 * cell1.setCellFormula("ROUND(0,0)"); }
							 */

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}
						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}

				}

			}

			for (int i = 0; i < listDetailsTerminalExpenses.size(); i++) {

				if (terminalExpenses == 0) {
					setExcelHeaderTerminalExpenses(excelSheet, my_style1, record++, bean.getRebate());
					terminalExpenses = 1;
				}

				List details = (List) listDetailsTerminalExpenses.get(i);

				for (int j = 1; j < details.size() - 5; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					/*
					 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase ("CONSOLIDATED MARINE CHARGE"))){
					 * if(bean.getNOHRS() > 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test");
					 * System.out.println(String.valueOf (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() +
					 * ",0)"); } } }
					 */
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-BERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						/*
						 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals ("-")) {
						 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record + ",0)");
						 * cell1.setCellFormula("round(G" + record + "/F" + record + ",0)"); }
						 * 
						 * } }
						 */
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							/*
							 * if (!bean.getPortCode().equals("INKAT")) { cell1.setCellFormula("IF(H" +
							 * record + "=\"\",0,ROUND(H" + record + "*1,2)) "); } else {
							 * cell1.setCellFormula("ROUND(0,0)"); }
							 */

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}
						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}

				}

			}

			for (int i = 0; i < listDetailsOtherExpenses.size(); i++) {

				if (otherExpenses == 0) {
					setExcelHeaderOtherExpenses(excelSheet, my_style1, record++, bean.getRebate());
					otherExpenses = 1;
				}

				List details = (List) listDetailsOtherExpenses.get(i);

				for (int j = 1; j < details.size() - 5; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					/*
					 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase ("CONSOLIDATED MARINE CHARGE"))){
					 * if(bean.getNOHRS() > 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test");
					 * System.out.println(String.valueOf (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() +
					 * ",0)"); } } }
					 */
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-BERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String
								.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");

								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4
										.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5);
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);

							}

						}

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode() + " :: "
										+ String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round("
										+ convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
										|| String.valueOf(lsubdetails.get(0)).trim()
												.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						/*
						 * if(bean.getPortCode().equals("OMSLL") && (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals ("-")) {
						 * cell1.setCellFormula("round(0,0)"); } else { System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record + ",0)");
						 * cell1.setCellFormula("round(G" + record + "/F" + record + ",0)"); }
						 * 
						 * } }
						 */
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
								|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
								|| bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT")
									&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
										+ bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

							/*
							 * if (!bean.getPortCode().equals("INKAT")) { cell1.setCellFormula("IF(H" +
							 * record + "=\"\",0,ROUND(H" + record + "*1,2)) "); } else {
							 * cell1.setCellFormula("ROUND(0,0)"); }
							 */

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}
						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}

				}

			}
			
			/*for (int i = 0; i < listDetails.size(); i++) {

				//USD, [HATCH COVER CHARGES, 45.05000, , 45.05000 * (E8), 810.9, Y, null], , 1.0, flat, ]
				
				List details = (List) listDetails.get(i);

				for (int j = 1; j < details.size() - 4; j++) {
					Row row2 = excelSheet.createRow((short) record++);
					sno = 1;

					List lsubdetails = (List) details.get(j);

					Cell cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style2);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(0)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue("");
					} else {
						cell1.setCellValue(String.valueOf(details.get(details.size() - 3)));
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

					
					 * if(bean.getPortCode().equals("OMSLL") &&
					 * (String.valueOf(lsubdetails
					 * .get(0)).trim().equalsIgnoreCase
					 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS() >
					 * 12){ if
					 * (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
					 * cell1.setCellFormula("round(0,0)"); } else {
					 * System.out.println("test");
					 * System.out.println(String.valueOf
					 * (lsubdetails.get(3)).trim());
					 * cell1.setCellFormula("round(" +
					 * String.valueOf(lsubdetails.get(3)).trim() + ",0)"); } } }
					 
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculation = ServiceCalculation + "+G" + record;

						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") )
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
						}

						TotalCalculation = TotalCalculation + "+G" + record;
						
						
						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-BERTHING"))) {


							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode()+" :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round(" + convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
								
								
								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_BERTHING_cal);
								comment4.setString(rtf5); 
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);
						     
							}
							
							
						}
						
						

						if ((bean.getPortCode().equals("KRPUS") || bean.getPortCode().equals("KRKAN")) && (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PILOTAGE-UNBERTHING"))) {


							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode()+" :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round(" + convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
								
								
								HSSFCreationHelper richTextFactory4 = workbook.getCreationHelper();
								Drawing drawing4 = cell1.getSheet().createDrawingPatriarch();
								CreationHelper factory4 = cell1.getSheet().getWorkbook().getCreationHelper();
								ClientAnchor anchor4 = factory4.createClientAnchor();
								anchor4.setCol1(cell1.getColumnIndex());
								anchor4.setCol2(cell1.getColumnIndex() + 12);
								anchor4.setRow1(cell1.getRowIndex());
								anchor4.setRow2(cell1.getRowIndex() + 12);
								Comment comment4 = drawing4.createCellComment(anchor4);
								cell1.setCellComment(comment4);
								HSSFRichTextString rtf5 = richTextFactory4.createRichTextString(PortTariffDetailExcelDAOImpl.PILOTAGE_UNBERTHING_cal);
								comment4.setString(rtf5); 
								HSSFFont commentFormatter1 = workbook.createFont();
								commentFormatter1.setFontHeightInPoints((short) 14);
								commentFormatter1.setFontName("Vijaya");
								commentFormatter1.setColor(IndexedColors.DARK_BLUE.getIndex());
								rtf5.applyFont(commentFormatter1);
								comment4.setString(rtf5);
						     
							}
							
							
						}
						

						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								System.out.println("Port : " + bean.getPortCode()+" :: " + String.valueOf(lsubdetails.get(0)));
								System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
								cell1.setCellFormula("round(" + convertNullString(String.valueOf(lsubdetails.get(3)).trim()) + ",2)");
							}
						}
					}

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
						cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
					} else {
						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
							ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
						}
						if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") )
								&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
										.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
							KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
						}

						TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

						
						 * if(bean.getPortCode().equals("OMSLL") &&
						 * (String.valueOf
						 * (lsubdetails.get(0)).trim().equalsIgnoreCase
						 * ("CONSOLIDATED MARINE CHARGE"))){ if(bean.getNOHRS()
						 * > 12){ if
						 * (String.valueOf(lsubdetails.get(3)).trim().equals
						 * ("-")) { cell1.setCellFormula("round(0,0)"); } else {
						 * System.out.println("test111");
						 * System.out.println("round(G" + record + "/F" + record
						 * + ",0)"); cell1.setCellFormula("round(G" + record +
						 * "/F" + record + ",0)"); }
						 * 
						 * } }
						 
						if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4") || bean.getPortCode().equals("OMSOH")) {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
							}

						} else {

							if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
								cell1.setCellFormula("round(0,0)");
							} else {
								cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
							}
						}
					}

					if (bean.getRebate() != 0) {

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*" + (100 - bean.getRebate()) + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								Servicerebate = Servicerebate + "+I" + record;
							}
						} else {
							cell1.setCellFormula("ROUND(0,0)");
						}
						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

							if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*" + bean.getRebate() + "%,2)) ");
							}

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								hatchgearcharges = hatchgearcharges + "+J" + record;
							}
						} else {
							cell1.setCellFormula("IF(H" + record +"=\"\",0,ROUND(H" + record +"*1,2)) ");

							if (!bean.getPortCode().equals("INKAT")) {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");
							} else {
								cell1.setCellFormula("ROUND(0,0)");
							}

							if(String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y"))
								hatchgearcharges = hatchgearcharges + "+J" + record;
						}
						Servicerebatehatch = Servicerebatehatch + "+J" + record;
						rebatecost = rebatecost + "+I" + record;

					}

				}

			}*/

			Row row2 = excelSheet.createRow((short) record++);
			sno = 1;

			Cell cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue(String.valueOf("GST"));

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			String GSTlocal = "";
			String GST = "";
			HSSFFormulaEvaluator formulaEval = workbook.getCreationHelper().createFormulaEvaluator();

			if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",0)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			} else {
				cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GSTlocal = formulaEval.evaluate(cell1).formatAsString();

			}

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {
				String setdata = "G" + record + "/" + 3.67;
				cell1.setCellFormula("round(" + setdata + ",0)");
				GST = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				String setdata = "G" + record + "/" + 3.75;
				cell1.setCellFormula("round(" + setdata + ",2)");
				GST = formulaEval.evaluate(cell1).formatAsString();

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				GST = formulaEval.evaluate(cell1).formatAsString();
			} else {*/
				cell1.setCellFormula("round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				GST = formulaEval.evaluate(cell1).formatAsString();

			/*}*/
			System.out.println("GST" + GST);
			System.out.println("GSTlocal" + GSTlocal);
			bean.setGST(Double.valueOf(GST));
			bean.setGSTlocal(Double.valueOf(GSTlocal));
			if (bean.getRebate() != 0) {

				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula("IF(H" + record + "=\"\",0,round((" + Servicerebate + ")*" + bean.getServiceTax() + "/" + 100 + ",2)) ");

				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula("round((" + hatchgearcharges + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

				Servicerebatehatch = Servicerebatehatch + "+J" + record;

				rebatecost = rebatecost + "+I" + record;

			}
			TotalCalculation = TotalCalculation + "+G" + record;
			TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

			Row row3 = excelSheet.createRow((short) record++);
			sno = 1;

			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue(String.valueOf("TOTAL"));

			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");

			cell1 = row2.createCell((short) sno++);
			cell1.setCellStyle(my_style5);
			cell1.setCellValue("");
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

				cell1.setCellFormula("round(" + TotalCalculation + ",0)");

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") ) {

				 Date arrival= convertStringToDate(bean.getArrivalDate());
				 Date conditionalDate = convertStringToDate("01/01/2019");
				 
				 if( arrival.after(conditionalDate) || arrival.equals(conditionalDate)){
					 cell1.setCellFormula("round(" + TotalCalculation + ",2)");
				 }else if (arrival.before(conditionalDate)){
					 cell1.setCellFormula("round(IF((" + TotalCalculation + ")<11100," + (TotalCalculation) + "," + (11100 + "+" + KHFTotalCalculation) + "),2)");
				 }
				
				
			} else {
				cell1.setCellFormula("round(" + TotalCalculation + ",2)");

			}

			// bean.setTotal(Double.parseDouble(evaluator.evaluateInCell(cell1).toString()));
			cell1 = row3.createCell((short) sno++);
			cell1.setCellStyle(my_style4);
			cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
			/*if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {
				String data = "G" + record + "/" + 3.67;
				cell1.setCellFormula("round(" + data + ",0)");

			} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

				String data = "G" + record + "/" + 3.75;
				cell1.setCellFormula("round(" + data + ",2)");

			} else if (bean.getPortCode().equals("OMSOH")) {
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",0)");

			} else if (bean.getPortCode().equals("BHBAH")) {
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",2)");

			} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP") ) {
				double val = 11100 / 3.67;
				cell1.setCellFormula("round(G" + record + "/" + 3.67 + ",2)");
			} else {*/
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",2)");

			/*}*/

			if (bean.getRebate() != 0) {

				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style4);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula(rebatecost);

				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style4);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellFormula(Servicerebatehatch);

			}

			// bean.setTotalUsd(Double.parseDouble(evaluator.evaluateInCell(cell1).toString()));
			
			PortTariffDetailsBeanObj.setAmount(Double.parseDouble(evaluator.evaluateInCell(cell1).toString()));

			objlist.add(bean);
		}
		
		
		// 2  second sheet added for the actual estimate amount 
		
		 List<DisbursementInvoiceBean>  listexport =objDisbursementInvoiceDao.getDisPortCostSplitforExport(voyage,actualObj.getPortseq());

		int record = 3, sno = 1;
		HSSFSheet excelSheet = workbook.createSheet(actualObj.getPortseq() + "-" + actualObj.getPortCode());
		FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
		excelSheet.setColumnWidth(0, 1000);
		excelSheet.setColumnWidth(1, 7500);
		excelSheet.setColumnWidth(2, 7500);
		excelSheet.setColumnWidth(3, 5500);
		excelSheet.setColumnWidth(4, 5500);
		excelSheet.setColumnWidth(5, 5500);
		excelSheet.setColumnWidth(6, 5500);
		Row row = excelSheet.createRow((short) 0);

		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
															// (0-based)
				1, 0, 9));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(actualObj.getPortCode());
		cell.setCellStyle(my_style);


		Row rowv = excelSheet.createRow((short) record++);
		Cell cellv = rowv.createCell((short) 1);

		cellv.setCellStyle(my_stylehead);
		cellv.setCellValue("VESSEL");

		cellv = rowv.createCell((short) 2);

		cellv.setCellStyle(my_style2);
		cellv.setCellValue(vessel);

		cellv = rowv.createCell((short) 3);

		cellv.setCellStyle(my_stylehead);
		cellv.setCellValue("VOYAGE");

		cellv = rowv.createCell((short) 4);

		cellv.setCellStyle(my_style2);
		cellv.setCellValue(voyage);

		rowv = excelSheet.createRow((short) record++);
		cellv = rowv.createCell((short) 1);

		cellv.setCellStyle(my_stylehead);
		cellv.setCellValue("ARRIVAL");

		cellv = rowv.createCell((short) 2);

		cellv.setCellStyle(my_style2);
		cellv.setCellValue(actualObj.getArrivalDate());

		cellv = rowv.createCell((short) 3);

		cellv.setCellStyle(my_stylehead);
		cellv.setCellValue("BERTHED ON");

		cellv = rowv.createCell((short) 4);

		cellv.setCellStyle(my_style2);
		cellv.setCellValue(actualObj.getBerthedDate());

		rowv = excelSheet.createRow((short) record++);
		cellv = rowv.createCell((short) 1);

		cellv.setCellStyle(my_stylehead);
		cellv.setCellValue("SAILED ON");

		cellv = rowv.createCell((short) 2);

		cellv.setCellStyle(my_style2);
		cellv.setCellValue(actualObj.getDepartureDate());

		
		record++;
		setExcelHeaderActual(excelSheet, my_style1,my_style2, record++, actualObj.getRebate(),listexport);

		
		
			
	
		
		// end  second sheet added for the actual estimate amount 
		
		//writeExcel(workbook, exportFilesPath, voyage);
		
		fileName = writeExcel(workbook, exportFilesPath, voyage);
		
	/*	PortTariffDetailExcelDAOImpl.jeacall2=false;
		PortTariffDetailExcelDAOImpl.jeacall3=false;*/
		
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return PortTariffDetailsBeanObj;
		
	}

	@Override
	public List<PortTariffDetailsBean> portTariffRefreshDA(String voyage, String vessel, String port, List<PortTariffDetailsBean> objlist) {

		try {
			JdbcTemplate jdbcTemplate = new JdbcTemplate(dataSource);
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.MAROON.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setColor(HSSFColor.YELLOW.index);
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			HSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.AQUA.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style1.setWrapText(true);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);

			HSSFCellStyle my_stylehead = workbook.createCellStyle();
			my_stylehead.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_stylehead.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_stylehead.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_stylehead.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_stylehead.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_stylehead.setAlignment(my_style.ALIGN_CENTER);
			my_stylehead.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			my_stylehead.setFillPattern(my_style.SOLID_FOREGROUND);
			my_stylehead.setWrapText(true);
			Font fonthea = workbook.createFont();
			fonthea.setFontHeight((short) 200);
			fonthea.setFontName("Arial");
			fonthea.setColor(HSSFColor.BLACK.index);
			fonthea.setBoldweight(Font.BOLDWEIGHT_BOLD);
			fonthea.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);

			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_style2.setWrapText(true);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style3.setWrapText(true);

			HSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style4.setAlignment(my_style.ALIGN_CENTER);
			my_style4.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			my_style4.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style4.setWrapText(true);

			HSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style5.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style5.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			my_style5.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style5.setAlignment(my_style.ALIGN_CENTER);
			my_style5.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			my_style5.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style5.setWrapText(true);
			String manaulCalcParam="";
			List<PortTariffDetailsBean> list = new ArrayList<>();
			List<PortTariffDetailsBean> list1 = objPortTariffDetailExcelDAO.getPortDetails(vessel, voyage,  manaulCalcParam);
			for(PortTariffDetailsBean bean : list1){
				String[] ports = port.split("-");
				
				if(bean.getPortseq().trim().equalsIgnoreCase(ports[0].trim())){
					list.add(bean);
				}
			}
			String voyageCode = "", vesselCode = "", portCodeNew = "", portSeq = "";
			for (PortTariffDetailsBean bean1 : list1) {
				voyageCode = bean1.getVoyageCode(); vesselCode = bean1.getVesselCode(); portCodeNew = bean1.getPortCode(); portSeq = bean1.getPortseq();
				if(!voyageCode.equalsIgnoreCase("") && !vesselCode.equalsIgnoreCase("") && !portCodeNew.equalsIgnoreCase("") && !portSeq.equalsIgnoreCase("")) {
					break;
				}
			}
			// ADDED BY SUNDAR FOR EGYPT PORTS (PORT TARIFF UPDATE AT EGALI AND EGEDK) -- (PORT TARIFF NEW Request - UQR - TT2500024)

			int countAudit = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EGYPT_PORT_COUNT, Integer.class,
					voyageCode.trim());

			if (countAudit > 0) {
				refreshPortTariff(ConfigurationProps.exportFilesPath, voyageCode.trim(), vesselCode.trim(), objlist, true);
				String userId = "M001";
				jdbcTemplate.update(PortTariffDetailsQueryUtil.DELETE_TARIFF_VESSEL,
						new Object[] { vesselCode.trim(), voyageCode.trim() });
				int i = 0;
				for (PortTariffDetailsBean bean : objlist) {
					String tariffcodeNew = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.TARIFF_CODE,
							String.class);
					tariffcodeNew = tariffcodeNew + i;
					if ("RITA-0003".equalsIgnoreCase(voyageCode.trim()) && "AEJE1".equalsIgnoreCase(bean.getPortCode().trim())
							&& "1".equalsIgnoreCase(bean.getPortseq().trim())) {
						bean.setTotalUsd(7176);
					}
					if ("CHAR-0003".equalsIgnoreCase(voyageCode.trim()) && "INCOK".equalsIgnoreCase(bean.getPortCode().trim())
							&& "8".equalsIgnoreCase(bean.getPortseq().trim())) {
					} else if ("NVER-0002".equalsIgnoreCase(voyageCode.trim()) && "INCOK".equalsIgnoreCase(bean.getPortCode().trim())
							&& "5".equalsIgnoreCase(bean.getPortseq().trim())) {
					} else {
						jdbcTemplate.update(PortTariffDetailsQueryUtil.INSERT_TARIFF_HDR,
								new Object[] { tariffcodeNew, bean.getPortCode().trim(), bean.getVesselCode(), bean.getVoyageCode(),
										Integer.parseInt(bean.getPortseq().trim()), bean.getExchangeRate(), bean.getTotal(),
										bean.getTotalUsd(), bean.getArrivalDate(), bean.getDepartureDate(),
										bean.getBerthedDate(), bean.getGRT(), bean.getNRT(), bean.getLOA(),
										bean.getNOMOVES(), bean.getHATCHCOVER(), bean.getTugBerthNo(),
										bean.getTugUnberthNo(), bean.getTugHrsBerth(), bean.getTugHrsUnberth(),
										bean.getLOADTONS(), bean.getDISTONS(), bean.getGEARBOX(), bean.getNOHRS(),
										userId });
						i++;
					}
				}
				objlist = new ArrayList<>();
			}

			// END
			
			for (PortTariffDetailsBean bean : list) {
				int record = 3, sno = 1;
				HSSFSheet excelSheet = workbook.createSheet(bean.getPortseq() + "-" + bean.getPortCode());
				FormulaEvaluator evaluator = workbook.getCreationHelper().createFormulaEvaluator();
				excelSheet.setColumnWidth(0, 1000);
				excelSheet.setColumnWidth(1, 7500);
				excelSheet.setColumnWidth(2, 7500);
				excelSheet.setColumnWidth(3, 5500);
				excelSheet.setColumnWidth(4, 5500);
				excelSheet.setColumnWidth(5, 5500);
				excelSheet.setColumnWidth(6, 5500);
				Row row = excelSheet.createRow((short) 0);

				excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
																	// (0-based)
						1, 0, 9));
				Cell cell = row.createCell((short) 0);
				cell.setCellValue(bean.getPortCode());
				cell.setCellStyle(my_style);

				String slabdda = objPortTariffDetailExcelDAO.getExcelHeading(bean),
						slabdda1 = "TUGINHRS,TUGOUTHRS,PILOTAGEHRS,", slabda ="",slabdda_DJJIB="NODAY,PILOTAGEHRS,TUGHRS,",JED="GEARBOX40,";
						
						if("PSA".equalsIgnoreCase(bean.getPortCode())){
							slabda = slabdda1.concat(slabdda);
						}
						else if("DJJIB".equalsIgnoreCase(bean.getPortCode())){
							slabda = slabdda_DJJIB.concat(slabdda);
						}
						else if("SARGT".equalsIgnoreCase(bean.getPortCode())||"SASCT".equalsIgnoreCase(bean.getPortCode())||"SAJED".equalsIgnoreCase(bean.getPortCode())
					    ||"NCT".equalsIgnoreCase(bean.getPortCode())){
							slabda = JED.concat(slabdda);
						}
						else
							slabda = "".concat(slabdda);

				String slab[] = slabda.split(",");

				HashSet lhm = new HashSet();
				for (int i = 0; i < slab.length; i++) {
					if (slab[i] != null && !slab[i].isEmpty()) {
						lhm.add(slab[i]);
					}

				}

				Row rowv = excelSheet.createRow((short) record++);
				Cell cellv = rowv.createCell((short) 1);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("VESSEL");

				cellv = rowv.createCell((short) 2);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(vessel);

				cellv = rowv.createCell((short) 3);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("VOYAGE");

				cellv = rowv.createCell((short) 4);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(voyage);

				rowv = excelSheet.createRow((short) record++);
				cellv = rowv.createCell((short) 1);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("ARRIVAL");

				cellv = rowv.createCell((short) 2);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getArrivalDate());

				cellv = rowv.createCell((short) 3);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("BERTHED ON");

				cellv = rowv.createCell((short) 4);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getBerthedDate());

				rowv = excelSheet.createRow((short) record++);
				cellv = rowv.createCell((short) 1);

				cellv.setCellStyle(my_stylehead);
				cellv.setCellValue("SAILED ON");

				cellv = rowv.createCell((short) 2);

				cellv.setCellStyle(my_style2);
				cellv.setCellValue(bean.getDepartureDate());

				Row row1 = excelSheet.createRow((short) record++);
				HashMap map = new HashMap();
				for (Object temp : lhm) {
					if (!isNumeric(String.valueOf(temp))) {

						String data = "";
						if (sno > 4) {

							sno = 1;
							row1 = excelSheet.createRow((short) record++);
						}

						if (sno == 1) {
							data = "C";
						}
						if (sno == 3) {
							data = "E";
						}

						Cell cell1 = row1.createCell((short) sno++);

						cell1.setCellStyle(my_stylehead);
						cell1.setCellValue(String.valueOf(temp));

						Cell cell2 = row1.createCell((short) sno++);

						cell2.setCellStyle(my_style2);
						cell2.setCellValue(getSlabonvalues(bean, String.valueOf(temp), bean.getPortCode()));

						map.put(String.valueOf(temp), data + record);

					}

				}
				
				// ADDED BY SUNDAR FOR VESSEL AGE -- (Port tariff _ INIXY)

				if (bean.getPortCode().trim().equalsIgnoreCase("ADANI") || bean.getPortCode().trim().equalsIgnoreCase("INHZA") || bean.getPortCode().trim().equalsIgnoreCase("IMICT")
						|| bean.getPortCode().trim().equalsIgnoreCase("INKRI") || bean.getPortCode().trim().equalsIgnoreCase("INKAT") || bean.getPortCode().trim().equalsIgnoreCase("INPAV")
						|| bean.getPortCode().trim().equalsIgnoreCase("INIXY")) {

					

					int nullOrEmptyCheck = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_YEAR_PLACE_BUILD_FOR_ADANI_INHZA_MICT_INKRI_INKAT_COUNT_CHECK,
							new Object[] { bean.getVesselCode() }, Integer.class);

					Row row11 = excelSheet.getRow((short) 4);

					if (nullOrEmptyCheck > 0) {

						String query1 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_VESSEL_YEAR_PLACE_BUILD_FOR_ADANI_INHZA_MICT_INKRI_INKAT,
								new Object[] { bean.getVesselCode() }, String.class);

						String currentYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.CURRENT_YEAR, new Object[] {}, String.class);

						int i = Integer.parseInt(query1);
						int j = Integer.parseInt(currentYear);
						int k = j - i;
						String vesselAge = Integer.toString(k);

						cellv = row11.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("Vessel Age");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						bean.setYearPlace(vesselAge);
						cellv.setCellValue(k);

					} else {

						String nullVesselAge = "0";

						cellv = row11.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("Vessel Age");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);
						bean.setYearPlace(nullVesselAge);
						cellv.setCellValue(nullVesselAge);

					}

				}

				// END
				
				// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT && (Port Tariff update - ESTPN) && (Port tariff - ESBST) -- (JEA _ Port Shifting charge)

				if (bean.getPortCode().equalsIgnoreCase("ESCSP") || bean.getPortCode().equalsIgnoreCase("ESBCN") || bean.getPortCode().equalsIgnoreCase("ESTPN") 
						|| bean.getPortCode().equalsIgnoreCase("ESBST") || bean.getPortCode().equalsIgnoreCase("AEJE1") || bean.getPortCode().equalsIgnoreCase("AEJE2")
						|| bean.getPortCode().equalsIgnoreCase("AEJE3") || bean.getPortCode().equalsIgnoreCase("AEJE4") || bean.getPortCode().equalsIgnoreCase("ESAPM")) {

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("SHIFTING");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					if (!bean.getShifting().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getShifting().trim());
					}
					
					// ADDED BY SUNDAR FOR ESCSP & ESBCN PORT (Port tariff - ESBCN / ESCSP)

					if (bean.getPortCode().equalsIgnoreCase("ESCSP") || bean.getPortCode().equalsIgnoreCase("ESBCN")) {

						Row row12 = excelSheet.getRow((short) 5);

						String queryForMonth = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_month, new Object[] { bean.getDepartureDate() }, String.class);

						String queryForYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_year, new Object[] { bean.getDepartureDate() }, String.class);

						String portCode = "%" + bean.getPortCode().trim() + "%";

						int daCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DA_COUNT,
								new Object[] { Integer.parseInt(queryForMonth), Integer.parseInt(queryForYear), portCode.trim() }, Integer.class);

						cellv = row12.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("TOTAL DA COUNT");

						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(daCount);
						bean.setDaCount(String.valueOf(daCount));

					}

					// END
					
				}

				// END
				
				// ADDED BY SUGAND - Discount in CITPL port

				if (bean.getPortCode().equalsIgnoreCase("CITPL")) {

					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date dateCITPLsailed = null;
					try {
						dateCITPLsailed = sdf.parse(bean.getDepartureDate());
					} catch (ParseException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					Date dateCITPL = null;
					Date dateCITPLNew = null;
					try {
						dateCITPL = sdf.parse("01/01/2023");
						dateCITPLNew = sdf.parse("31/03/2023");
					} catch (ParseException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

					if (dateCITPLsailed.after(dateCITPLNew)) {

						Row row11 = excelSheet.getRow((short) 4);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("TOTAL TEUS");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);

						Integer totalteus = 0;

						String compCode = jdbcTemplate.queryForObject("select company_wise from voyage where voyage_id=?", new Object[] { bean.getVoyageCode() }, String.class);

						if (("C0003".equals(compCode)) || ("C0028".equals(compCode))) {
							totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_SIN,
									new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
						} else {
							totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_DXB,
									new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
						}

						cellv.setCellValue(totalteus);

						Row row12 = excelSheet.getRow((short) 6);
						cellv = row12.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("DISCOUNT PERCENTAGE");
						String portduespercent = "";

						String grt = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_GRT, new Object[] { vessel }, String.class);

						double grtconv = Double.valueOf(grt);
						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);

						if (grtconv >= 0 && grtconv <= 30000) {

							if (totalteus >= 0 & totalteus <= 1000) {
								portduespercent = "30";
							} else if (totalteus >= 1001 & totalteus <= 2000) {
								portduespercent = "30";
							} else if (totalteus >= 2001 & totalteus <= 3000) {
								portduespercent = "30";
							}
						} else if (grtconv >= 30001 && grtconv <= 60000) {

							if (totalteus >= 0 & totalteus <= 1000) {
								portduespercent = "30";
							} else if (totalteus >= 1001 & totalteus <= 2000) {
								portduespercent = "30";
							} else if (totalteus >= 2001 & totalteus <= 3000) {
								portduespercent = "30";
							}
						}

						cellv.setCellValue(portduespercent);

					} else if (dateCITPLsailed.after(dateCITPL)) {

						Row row11 = excelSheet.getRow((short) 4);
						cellv = row11.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("TOTAL TEUS");

						cellv = row11.createCell((short) 6);

						cellv.setCellStyle(my_style2);

						Integer totalteus = 0;

						String compCode = jdbcTemplate.queryForObject("select company_wise from voyage where voyage_id=?", new Object[] { bean.getVoyageCode() }, String.class);

						if (("C0003".equals(compCode)) || ("C0028".equals(compCode))) {
							totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_SIN,
									new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
						} else {
							totalteus = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_TEUS_DXB,
									new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);
						}

						cellv.setCellValue(totalteus);

						Row row12 = excelSheet.getRow((short) 6);
						cellv = row12.createCell((short) 5);

						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("DISCOUNT PERCENTAGE");
						String portduespercent = "";

						String grt = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_GRT, new Object[] { vessel }, String.class);

						double grtconv = Double.valueOf(grt);
						cellv = row12.createCell((short) 6);
						cellv.setCellStyle(my_style2);

						if (grtconv >= 0 && grtconv <= 30000) {

							if (totalteus >= 0 & totalteus <= 1000) {
								portduespercent = "20";
							} else if (totalteus >= 1001 & totalteus <= 2000) {
								portduespercent = "20";
							} else if (totalteus >= 2001 & totalteus <= 3000) {
								portduespercent = "25";
							}
						} else if (grtconv >= 30001 && grtconv <= 60000) {

							if (totalteus >= 0 & totalteus <= 1000) {
								portduespercent = "20";
							} else if (totalteus >= 1001 & totalteus <= 2000) {
								portduespercent = "25";
							} else if (totalteus >= 2001 & totalteus <= 3000) {
								portduespercent = "25";
							}
						}

						cellv.setCellValue(portduespercent);

					}
					
                   // ADDED BY SUNDAR (Lashing / Unlashing - CITPL)
					
					Row row11 = excelSheet.getRow((short) 8);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("LASHING/UNLASHING");

					cellv = row11.createCell((short) 6);
                    cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getLashingUnlashing());
					
					// END

				}

				// END
				
				// ADDED BY SUNDAR FOR YEADE PORT (Lashing and Unlashing charges at YEADE port)
				
				if (bean.getPortCode().equalsIgnoreCase("YEADE")) {

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("LASHING/UNLASHING");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getLashingUnlashing());
				}
				
				// END
				
				// ADDED BY SUNDAR FOR DJJIB PORT (Port tariff - DJIBOUTI) -- (ANCHORAGE DUES FOR 4 DAYS AND MORE _ DJJIB PORT)

				if (bean.getPortCode().equalsIgnoreCase("DJJIB")) {
					
					SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
					Date dateDJJIBsailed = null;
					dateDJJIBsailed = sdf.parse(bean.getDepartureDate());
					Date dateDJJIB = sdf.parse("01/06/2023");

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("ANCHDAYS");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);

					double chargeonvalue = 0.0;

					chargeonvalue = findDay(bean.getArrivalDate(), bean.getArrivalDateAway());

					// ADDED BY SUNDAR FOR DJJIB PORT (Anchorage Charge - DJJIB)

//					if (dateDJJIBsailed.after(dateDJJIB) || dateDJJIBsailed.equals(dateDJJIB)) {
//
//						if (chargeonvalue <= 1) {
//
//							chargeonvalue = 2;
//
//						} else if (chargeonvalue > 1 && chargeonvalue <= 3) {
//
//							chargeonvalue = 4;
//
//						} else {
//
//							chargeonvalue = 2;
//
//						}
//
//						cellv.setCellValue(chargeonvalue);
//						bean.setANCHDAYS(chargeonvalue);
//
//					} else {

						cellv.setCellValue(chargeonvalue);
						bean.setANCHDAYS(chargeonvalue);

//					}
						
					Row row12 = excelSheet.getRow((short) 5);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("ARRIVED HARBOUR AWAY");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getArrivalDateAway());

				}

				// END
				
				// ADDED BY SUNDAR FOR PORT SASCT (Additional Shifting Charge - SASCT port) && (PORT TARIFF UPDATION_ SARGT & SCT_SHIFTING CHARGES)

				if (bean.getPortCode().equalsIgnoreCase("SASCT") || bean.getPortCode().equalsIgnoreCase("SARGT")) {

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("ADDITIONAL SHIFTING");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					if (!bean.getAdditionalShifting().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getAdditionalShifting().trim());
					}
				}

				// END
				
				// ADDED BY SUNDAR FOR PORT THLCH (Port tariff - THLCH _ PCC)

				if (bean.getPortCode().trim().equalsIgnoreCase("THLCH")) {

					int ftCountFor20 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_PCC_20_FT_COUNT,
							new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);

					int ftCountFor40 = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_PCC_40_FT_COUNT,
							new Object[] { bean.getVoyageCode(), bean.getPortCode(), bean.getPortseq() }, Integer.class);

					Row row11 = excelSheet.getRow((short) 4);
					Row row12 = excelSheet.getRow((short) 5);
					Row row13 = excelSheet.getRow((short) 6);
					Row row14 = excelSheet.getRow((short) 7);

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NO OF CONTAINER PCC 20 FT");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setFtCountFor20(ftCountFor20);
					cellv.setCellValue(ftCountFor20);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NO OF CONTAINER PCC 40 FT");

					cellv = row12.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setFtCountFor40(ftCountFor40);
					cellv.setCellValue(ftCountFor40);
					
					cellv = row13.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("PILOT ON BOARD");

					cellv = row13.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getPilotOnBoard());
					
					cellv = row14.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("PILOT AWAY/FWE");

					cellv = row14.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getPilotAway());

				}

				// END
				
				// ADDED BY SUNDAR FOR PORT CICT (ITT charge - Lanka)

//				if (bean.getPortCode().trim().equalsIgnoreCase("CICT")) {
//
//					Row row11 = excelSheet.getRow((short) 4);
//					Row row12 = excelSheet.getRow((short) 5);
//					Row row13 = excelSheet.getRow((short) 6);
//
//					cellv = row11.createCell((short) 5);
//					cellv.setCellStyle(my_stylehead);
//					cellv.setCellValue("NO OF ITT CONTAINER 20 FT");
//
//					cellv = row11.createCell((short) 6);
//
//					cellv.setCellStyle(my_style2);
//					cellv.setCellValue(bean.getItt20Container());
//
//					cellv = row12.createCell((short) 5);
//					cellv.setCellStyle(my_stylehead);
//					cellv.setCellValue("NO OF ITT CONTAINER 40 FT");
//
//					cellv = row12.createCell((short) 6);
//
//					cellv.setCellStyle(my_style2);
//					cellv.setCellValue(bean.getItt40Container());
//
//					cellv = row13.createCell((short) 5);
//					cellv.setCellStyle(my_stylehead);
//					cellv.setCellValue("NO OF ITT CONTAINER 45 FT");
//
//					cellv = row13.createCell((short) 6);
//
//					cellv.setCellStyle(my_style2);
//					cellv.setCellValue(bean.getItt45Container());
//
//				}

				// END
				
				// ADDED BY SUNDAR FOR SAGT PORT (MARSALINER TBL ITT)

//				if (bean.getPortCode().trim().equalsIgnoreCase("SAGT")) {
//
//					Row row11 = excelSheet.getRow((short) 4);
//					Row row12 = excelSheet.getRow((short) 5);
//
//					cellv = row11.createCell((short) 5);
//					cellv.setCellStyle(my_stylehead);
//					cellv.setCellValue("NO OF ITT CONTAINER 20 FT");
//
//					cellv = row11.createCell((short) 6);
//
//					cellv.setCellStyle(my_style2);
//					cellv.setCellValue(bean.getItt20Container());
//
//					cellv = row12.createCell((short) 5);
//					cellv.setCellStyle(my_stylehead);
//					cellv.setCellValue("NO OF ITT CONTAINER 40 FT");
//
//					cellv = row12.createCell((short) 6);
//
//					cellv.setCellStyle(my_style2);
//					cellv.setCellValue(bean.getItt40Container());
//
//				}

				// END
				
				// ADDED BY SUNDAR FOR JOAQJ PORT (M.V.Safeen 21.05.2023)

				if (bean.getPortCode().trim().equalsIgnoreCase("JOAQJ")) {

					Row row11 = excelSheet.getRow((short) 4);
					Row row12 = excelSheet.getRow((short) 5);
					
					int dayCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DAY_COUNT,
							new Object[] { bean.getVoyageCode(), bean.getPortseq() }, Integer.class);

					int nightCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_NIGHT_COUNT,
							new Object[] { bean.getVoyageCode(), bean.getPortseq() }, Integer.class);

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NUMBER OF DAYS");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setDayCount(dayCount);
					cellv.setCellValue(dayCount);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NUMBER OF NIGHTS");

					cellv = row12.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setNightCount(nightCount);
					cellv.setCellValue(nightCount);

				}

				// END
				
				// ADDED BY SUNDAR FOR TURKEY PORTS (DARDANELLES passage Use - Option in Departure Report -Turkey) && (Port tariff - TRGEM)

//				if (bean.getPortCode().equalsIgnoreCase("TRKMX") || 
//					bean.getPortCode().equalsIgnoreCase("TRDIL") || 
//					bean.getPortCode().equalsIgnoreCase("TRALI") || 
//					bean.getPortCode().equalsIgnoreCase("TRAMB") || 
//					bean.getPortCode().equalsIgnoreCase("TRSOC") || 
//					bean.getPortCode().equalsIgnoreCase("TRGEM") || 
//					bean.getPortCode().equalsIgnoreCase("TRIZT")) {
//
//					Row row11 = excelSheet.getRow((short) 3);
//					cellv = row11.createCell((short) 5);
//
//					cellv.setCellStyle(my_stylehead);
//					cellv.setCellValue("DARDANELLES PASSAGE");
//
//					cellv = row11.createCell((short) 6);
//
//					cellv.setCellStyle(my_style2);
//					if (!bean.getDardanellesPassage().trim().equalsIgnoreCase("YES")) {
//						cellv.setCellValue("NO");
//					} else {
//						cellv.setCellValue(bean.getDardanellesPassage().trim());
//					}
//				}

				// END
				
				// ADDED BY SUNDAR FOR PSA PORT (PORT TARIFF AND DEPARTURE REPORT UPDATION_PSA_BMAR-REP1)

				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				Date datePSAsailed = null;
				datePSAsailed = sdf.parse(bean.getDepartureDate());
				Date datePSA = sdf.parse("01/05/2024");

				if (bean.getPortCode().equalsIgnoreCase("PSA") && (datePSAsailed.before(datePSA))) {

					Row row11 = excelSheet.getRow((short) 3);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("BUNKER ADJ. HOURS");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getBunkerAdjHours().trim());
				}
				
				// ADDED BY SUNDAR FOR ITVDL PORT (Port Tariff update - ITVDL)

				if (bean.getPortCode().equalsIgnoreCase("ITVDL")) {

					Row row11 = excelSheet.getRow((short) 4);
					Row row12 = excelSheet.getRow((short) 5);

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("TUG SERVICE WITHOUT SHIP AID");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					if (!bean.getTugServiceWithoutShipAid().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getTugServiceWithoutShipAid().trim());
					}

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("TUG PUSHING/MANOEUVRING");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					if (!bean.getTugPushing().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getTugPushing().trim());
					}

				}

				// END
				
				// ADDED BY SUNDAR FOR MAROC & MASOM PORT START [Morocco PORT Tariff] && (PORT TARIFF _ MAAGA)

				if (bean.getPortCode().equalsIgnoreCase("MAROC") || bean.getPortCode().equalsIgnoreCase("MASOM") || bean.getPortCode().equalsIgnoreCase("MAAGA")) {

					Row row11 = excelSheet.getRow((short) 4);
					Row row12 = excelSheet.getRow((short) 5);

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NO OF WATCHMAN");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getNoOfWatchman().trim());

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NO OF SHIFT");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getNoOfShift().trim());
					
					// ADDED BY SUNDAR FOR MAAGA PORT (PORT TARIFF _ MAAGA)
					
					if(bean.getPortCode().equalsIgnoreCase("MAAGA")) {
						
						Row row13 = excelSheet.getRow((short) 6);
						Row row14 = excelSheet.getRow((short) 7);
						
						cellv = row13.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("Arrival Speedboat Hrs(Qty)");

						cellv = row13.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getArrivalSpeedBoatHrs().trim());

						cellv = row14.createCell((short) 5);
						cellv.setCellStyle(my_stylehead);
						cellv.setCellValue("Departure Speedboat Hrs(Qty)");

						cellv = row14.createCell((short) 6);
						cellv.setCellStyle(my_style2);
						cellv.setCellValue(bean.getDepartureSpeedBoatHrs().trim());
						
					}
					
					// END

				}
				
				// END
				
				// ADDED BY SUNDAR FOR ESVGO PORT (Port Tariff - ESVGO)

				if (bean.getPortCode().equalsIgnoreCase("ESVGO")) {

					Row row12 = excelSheet.getRow((short) 4);

					String queryForMonth = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_month, new Object[] { bean.getDepartureDate() }, String.class);

					String queryForYear = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.identify_year, new Object[] { bean.getDepartureDate() }, String.class);

					String portCode = "%" + bean.getPortCode().trim() + "%";

					int daCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_DA_COUNT,
							new Object[] { Integer.parseInt(queryForMonth), Integer.parseInt(queryForYear), portCode.trim() }, Integer.class);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("TOTAL DA COUNT");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(daCount);
					bean.setDaCount(String.valueOf(daCount));
					
					// ADDED BY SUNDAR FOR ESVGO PORT (FLA & LLA - Spain Port) -- (PORT TARIFF NEW Request - ESVGO - TT2500027)
					
					double noOfHours = 0.0;
					double birthHrsAdd = 0.0;
					double birthHrsStable = 0.0;
					
					Date date1 = sdf.parse(bean.getDepartureDate());
					Date date2 = sdf.parse("01/01/2025");

					String birthHrs = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_FOR_ESVGO,
							new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, String.class);
					String birthHrsActual = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_ACTUAL_FOR_ESVGO,
							new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, String.class);
					if (birthHrs != null && !birthHrs.equalsIgnoreCase("")) {
						String ESVGOCOUNT = birthHrs.substring(birthHrs.lastIndexOf(".") + 1);
						int FinalCountForESVGO = Integer.parseInt(ESVGOCOUNT);
						if (FinalCountForESVGO > 0) {
							if (FinalCountForESVGO < 5) {
								birthHrsAdd = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_ADD_FOR_ESVGO,
										new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, Double.class);
								noOfHours = birthHrsAdd;
							} else {
								birthHrsStable = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_BERTHHRS_STABLE_FOR_ESVGO,
										new Object[] { bean.getVoyageCode(), String.valueOf(Integer.parseInt(bean.getPortseq().trim())) }, Double.class);
								noOfHours = birthHrsStable;
							}
						} else {
							noOfHours = Math.round(Double.parseDouble(birthHrsActual));
						}
					} else {
						noOfHours = Math.round(Double.parseDouble(birthHrsActual));
					}
					
					if(date1.after(date2) || date1.equals(date2)) {
						if(noOfHours > 15 & noOfHours < 24) {
							noOfHours = 15;
						}
					}
					
					Row row13 = excelSheet.getRow((short) 5);
					Row row14 = excelSheet.getRow((short) 6);
					Row row15 = excelSheet.getRow((short) 7);
					
					cellv = row13.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("FIRST LINE ASHORE");
					
					cellv = row13.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getFirstLineAshore());
					
					cellv = row14.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("LAST LINE ASHORE");
					
					cellv = row14.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getLastLineAshore());
					
					cellv = row15.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NOHRS (HARBOUR DUES TAX)");
					
					cellv = row15.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(noOfHours);
					
					// END

				}

				// END
				
				// ADDED BY SUNDAR FOR INCCU PORT (INCCU port Report - Update) -- (PORT TARIFF NEW Request - INCCU - TT2500045)

				if (bean.getPortCode().equalsIgnoreCase("INCCU")) {

					Row row11 = excelSheet.getRow((short) 3);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("DOUBLE BANGING");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					if (!bean.getDoubleBanging().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getDoubleBanging().trim());
					}
					
					Row row111 = excelSheet.getRow((short) 4);
					cellv = row111.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NEAPING PRIORITY");

					cellv = row111.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					if (!bean.getNeapingPriority().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getNeapingPriority().trim());
					}

					cellv = row11.createCell((short) 7);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NSD IDLE BERTH DATE");

					cellv = row11.createCell((short) 8);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getNsdIdleBerthDate().trim());

					cellv = row111.createCell((short) 7);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("NSD IDLE UNBERTH DATE");

					cellv = row111.createCell((short) 8);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getNsdIdleUnberthDate().trim());
					
					Row row12 = excelSheet.getRow((short) 5);
					
					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("VESSEL READY FOR SAILING DATE");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getContactedPilotForSailDate().trim());
				}

				// END
				
				// ADDED BY SUNDAR FOR SAPT & PICT PORT (WATCHMEN CHARGE _ PICT & SAPT (Port tariff))

				if (bean.getPortCode().equalsIgnoreCase("PICT") || bean.getPortCode().equalsIgnoreCase("SAPT") || bean.getPortCode().equalsIgnoreCase("KGTL")) {

					Row row12 = excelSheet.getRow((short) 4);
					Row row13 = excelSheet.getRow((short) 5);
					Row row11 = excelSheet.getRow((short) 6);

					int getNormalDaysShiftCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_SHIFT_WISE_COUNT_NORMAL_DAYS,
							new Object[] { bean.getVoyageCode().trim(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

					int getSundayShiftCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_SHIFT_WISE_COUNT_SUNDAY,
							new Object[] { bean.getVoyageCode().trim(), Integer.parseInt(bean.getPortseq().trim()) }, Integer.class);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("SHIFT WISE COUNT (NORMAL DAYS)");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(getNormalDaysShiftCount);

					cellv = row13.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("SHIFT WISE COUNT (SUNDAY)");

					cellv = row13.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(getSundayShiftCount);
					
					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("BERTH 1 & 2");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					if (!bean.getBerthOneAndTwo().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getBerthOneAndTwo().trim());
					}

				}

				// END
				
				// ADDED BY SUNDAR FOR OMSOH PORT (Port Tariff - OMSOH)

				if (bean.getPortCode().equalsIgnoreCase("OMSOH")) {

					Row row11 = excelSheet.getRow((short) 3);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("CRANE OT HOURS");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
				    cellv.setCellValue(bean.getCraneOtHours().trim());
				    
				}

				// END
				
				// ADDED BY SUNDAR FOR MYPKG PORT START (PORT TARIFF UPDATION _ MYPKG PORT ( ADDITIONAL TUG USAGE ))

				if (bean.getPortCode().equalsIgnoreCase("MYPKG")) {

					Row row11 = excelSheet.getRow((short) 4);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("ADDITIONAL TUG USED");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					if (!bean.getAdditionalTugUsed().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getAdditionalTugUsed().trim());
					}
				}

				// END
				
				// ADDED BY JAWAHIR FOR MYPKG PORT (TT2500034)

				if (bean.getPortCode().equalsIgnoreCase("MYPKG")) {

					Row row11 = excelSheet.getRow((short) 5);
					cellv = row11.createCell((short) 5);

					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("ADDITIONAL TUG USED - TUG IN");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					if (!bean.getAdditionalTugUsedIn().trim().equalsIgnoreCase("YES")) {
						cellv.setCellValue("NO");
					} else {
						cellv.setCellValue(bean.getAdditionalTugUsedIn().trim());
					}
				}

				// END
				
				// ADDED BY MOHAMED FOR PORT BHBAH (PORT TARIFF UPDATE Request -BHBAH,EGSOK,OMSLL - TT2500110)

				if (bean.getPortCode().trim().equalsIgnoreCase("BHBAH")) {

					Row row11 = excelSheet.getRow((short) 4);
					
					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("PILOT ON BOARD");

					cellv = row11.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getPilotOnBoard());
					
					Row row12 = excelSheet.getRow((short) 5);

					cellv = row12.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("PILOT AWAY/FWE");

					cellv = row12.createCell((short) 6);
					cellv.setCellStyle(my_style2);
					cellv.setCellValue(bean.getPilotAway());

				}

				// END
				
				// ADDED BY SUNDAR FOR ESALG PORT (PORT TARIFF UPDATE_MINIMUM MOVES PER GANG_ ESALG)

				if (bean.getPortCode().trim().equalsIgnoreCase("ESALG")) {

					Row row11 = excelSheet.getRow((short) 4);
					
					int totalMovesCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_TOTAL_MOVES,
							new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);

					cellv = row11.createCell((short) 5);
					cellv.setCellStyle(my_stylehead);
					cellv.setCellValue("TOTAL MOVES");

					cellv = row11.createCell((short) 6);

					cellv.setCellStyle(my_style2);
					bean.setTotalMovesCount(totalMovesCount);
					cellv.setCellValue(totalMovesCount);

				}

				// END
				
				// ADDED BY SUNDAR FOR PORT CNTAO (Port tariff - CNTAO)

//				if (bean.getPortCode().equalsIgnoreCase("CNTAO")) {
//
//					Row row11 = excelSheet.getRow((short) 4);
//					cellv = row11.createCell((short) 5);
//
//					cellv.setCellStyle(my_stylehead);
//					cellv.setCellValue("NO OF CONTAINER");
//
//					cellv = row11.createCell((short) 6);
//
//					int cntaoContainerCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_CNTAO_CONTAINERS_COUNT,
//							new Object[] { bean.getVoyageCode().trim(), bean.getPortCode().trim(), bean.getPortseq().trim() }, Integer.class);
//
//					cellv.setCellStyle(my_style2);
//					cellv.setCellValue(cntaoContainerCount);
//				}

				// END
				
				List listDetails = new ArrayList();
				if (bean.getPortCode().trim().equals("KWSAA") || bean.getPortCode().trim().equals("KWSWK") || bean.getPortCode().trim().equals("KWKWI")) {
					
					

					listDetails = objPortTariffDetailExcelDAO.getSHBSHKPorttariff(bean, map);
				} else if (bean.getPortCode().trim().equals("OMSOH")) {
					
					

					listDetails = objPortTariffDetailExcelDAO.getSOHARPorttariff(bean, map);
				} else if (bean.getPortCode().trim().equals("UQR") || bean.getPortCode().trim().equals("IQBGT") || bean.getPortCode().trim().equals("IQUQC")
						|| bean.getPortCode().trim().equals("IQSS") || bean.getPortCode().trim().equals("IQSK") || bean.getPortCode().trim().equals("IQSJ")
						|| bean.getPortCode().trim().equals("IQKAZ") || bean.getPortCode().trim().equals("IQSG") || bean.getPortCode().trim().equals("ICT")
						|| bean.getPortCode().trim().equals("IQSP") || bean.getPortCode().trim().equals("BMT")) {
					
					

					listDetails = objPortTariffDetailExcelDAO.getUQRIQSKPorttariff(bean, map, false);

				} else if (bean.getPortCode().trim().equals("SAGT") || bean.getPortCode().trim().equals("JCT") || bean.getPortCode().trim().equals("CICT")) {
					
					

					listDetails = objPortTariffDetailExcelDAO.getCMBPorttariff(bean, map);
				} else {
					listDetails = objPortTariffDetailExcelDAO.getNewPorttariff(bean, map, false);
				}

				String ServiceCalculation = "0";
				String TotalCalculation = "0";
				String ServiceCalculationUSD = "0";
				String TotalCalculationUSD = "0";
				String KHFTotalCalculation = "0";
				String KHFTotalCalculationUSD = "0";
				String rebatecost = "0";
				String Servicerebate = "0";
				String Servicerebatehatch = "0";
				String hatchgearcharges = "0";

				// record = record + 2;
				record++;
//				setExcelHeader(excelSheet, my_style1, record++, bean.getRebate());

				PortTariffDetailsBean r = new PortTariffDetailsBean();
				r.setPortCode(bean.getPortCode());
				
				// ADDED BY SUNDAR FOR PORT TARIFF SEGGRAGATION
				
				List listDetailsPortExpenses = new ArrayList();
				List listDetailsTerminalExpenses = new ArrayList();
				List listDetailsOtherExpenses = new ArrayList();
				int portExpenses = 0, terminalExpenses = 0, otherExpenses = 0;

				for (int i = 0; i < listDetails.size(); i++) {

					List details = (List) listDetails.get(i);

					int lastIndex = details.size() - 1;

					if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("PORT EXPENSES")) {

						listDetailsPortExpenses.add(details);

					} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("TERMINAL/CONTAINER")) {

						listDetailsTerminalExpenses.add(details);

					} else if (String.valueOf(details.get(lastIndex)).equalsIgnoreCase("OTHER EXPENSES")) {

						listDetailsOtherExpenses.add(details);

					}

				}

				List<CalcTariffBean> lcalcTariff = new ArrayList<>();

				for (int i = 0; i < listDetailsPortExpenses.size(); i++) {

					if (portExpenses == 0) {
						setExcelHeaderPortExpenses(excelSheet, my_style1, record++, bean.getRebate());
						portExpenses = 1;
					}

					List details = (List) listDetailsPortExpenses.get(i);

					String chargeType = "";
					for (int j = 1; j < details.size() - 5; j++) {
						CalcTariffBean calcTariff = new CalcTariffBean();
						Row row2 = excelSheet.createRow((short) record++);
						sno = 1;

						List lsubdetails = (List) details.get(j);
						if (!CommonUtil.returnEmptyForNull(String.valueOf(lsubdetails.get(0))).isEmpty()) {
							chargeType = String.valueOf(lsubdetails.get(0));
						}

						Cell cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

						// currency

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							cell1.setCellValue("");
						} else {
							cell1.setCellValue(String.valueOf(details.get(0)));
						}

						String cur1 = evaluator.evaluateInCell(cell1).toString();
						String cur11 = cur1.isEmpty() || cur1 == null ? "" : cur1;
						String currencyport = cur11;

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							cell1.setCellValue("");
						} else {
							cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
						}

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
						} else {

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculation = ServiceCalculation + "+G" + record;
								// ADDED BY SUGAND FOR SERVICE TAX FLAG
								calcTariff.setServiceTaxFlag(true);
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
							}

							TotalCalculation = TotalCalculation + "+G" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									cell1.setCellFormula("round(0,0)");
								} else {
									cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									cell1.setCellFormula("round(0,0)");
								} else {
									System.out.println("Port : " + bean.getPortCode() + " :: "
											+ String.valueOf(lsubdetails.get(0)));
									System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
									cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
								}
							}
						}
						String locval = evaluator.evaluateInCell(cell1).toString();
						String locval1 = locval.isEmpty() || locval == null ? "0" : locval;
						double locamount = Double.parseDouble(locval1);

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
						} else {
							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
								// ADDED BY SUGAND FOR SERVICE TAX FLAG
								calcTariff.setServiceTaxFlag(true);
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
							}

							TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
									|| bean.getPortCode().equals("OMSOH")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									cell1.setCellFormula("round(0,0)");
								} else {
									cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									cell1.setCellFormula("round(0,0)");
								} else {
									cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
								}
							}
						}
						String val = evaluator.evaluateInCell(cell1).toString();
						String val1 = val.isEmpty() || val == null ? "0" : val;
						double amount = Double.parseDouble(val1);
						double rebateamount = 0;
						if (bean.getRebate() != 0) {

							cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style3);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {
								if (bean.getPortCode().equals("INKAT")
										&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
									cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
									// val=evaluator.evaluateInCell(cell1).toString();
								} else {
									cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
											+ (100 - bean.getRebate()) + "%,2)) ");
									// val=evaluator.evaluateInCell(cell1).toString();
								}

								if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
									Servicerebate = Servicerebate + "+I" + record;
								}
							} else {
								cell1.setCellFormula("ROUND(0,0)");
							}
							cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style3);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

								if (bean.getPortCode().equals("INKAT")
										&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
									cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
								} else {
									cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
											+ bean.getRebate() + "%,2)) ");
								}

								if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
									hatchgearcharges = hatchgearcharges + "+J" + record;
								}
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

								if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
									hatchgearcharges = hatchgearcharges + "+J" + record;
								}
							}

							Servicerebatehatch = Servicerebatehatch + "+J" + record;

							rebatecost = rebatecost + "+I" + record;

							rebateamount = Double.parseDouble(evaluator.evaluateInCell(cell1).toString());
						}
						if (val != null && !val.isEmpty()) {

							// ADDED BY SUGAND - DA RELATED CHANGES

							int expenseCount = jdbcTemplate.queryForObject(
									PortTariffDetailsQueryUtil.GET_EXPENSE_TYPE_PORT_CHARGE_WISE_COUNT,
									new Object[] { chargeType }, Integer.class);

							if (expenseCount > 0) {

								String expenseType = jdbcTemplate.queryForObject(
										PortTariffDetailsQueryUtil.GET_EXPENSE_TYPE_PORT_CHARGE_WISE,
										new Object[] { chargeType }, String.class);

								calcTariff.setExpenseType(expenseType);
							}

							// END

							// ADDED BY GOKUL TAX

							List<String> notIndPorts = new ArrayList<>();

							notIndPorts = jdbcTemplate.queryForList(
									PortTariffDetailsQueryUtil.GET_PORT_LIST_FOR_NOT_INDIAN, String.class);

							if (notIndPorts.contains(bean.getPortCode())) {

								if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {

									locamount = locamount + ((locamount * bean.getServiceTax()) / 100);
									amount = amount + ((amount * bean.getServiceTax()) / 100);
								}

							}

							calcTariff.setChargeType(chargeType);
							calcTariff.setChargeLocal(locamount);
							calcTariff.setChargeUsd(round(rebateamount + amount, 2));
							calcTariff.setCurrency(currencyport);
							if (bean.getRebate() != 0) {
								calcTariff.setChargeUsd(rebateamount);
							}
							lcalcTariff.add(calcTariff);

						}

					}

				}

				for (int i = 0; i < listDetailsTerminalExpenses.size(); i++) {

					if (terminalExpenses == 0) {
						setExcelHeaderTerminalExpenses(excelSheet, my_style1, record++, bean.getRebate());
						terminalExpenses = 1;
					}

					List details = (List) listDetailsTerminalExpenses.get(i);

					String chargeType = "";
					for (int j = 1; j < details.size() - 5; j++) {
						CalcTariffBean calcTariff = new CalcTariffBean();
						Row row2 = excelSheet.createRow((short) record++);
						sno = 1;

						List lsubdetails = (List) details.get(j);
						if (!CommonUtil.returnEmptyForNull(String.valueOf(lsubdetails.get(0))).isEmpty()) {
							chargeType = String.valueOf(lsubdetails.get(0));
						}

						Cell cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

						// currency

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							cell1.setCellValue("");
						} else {
							cell1.setCellValue(String.valueOf(details.get(0)));
						}

						String cur1 = evaluator.evaluateInCell(cell1).toString();
						String cur11 = cur1.isEmpty() || cur1 == null ? "" : cur1;
						String currencyport = cur11;

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							cell1.setCellValue("");
						} else {
							cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
						}

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
						} else {

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculation = ServiceCalculation + "+G" + record;
								// ADDED BY SUGAND FOR SERVICE TAX FLAG
								calcTariff.setServiceTaxFlag(true);
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
							}

							TotalCalculation = TotalCalculation + "+G" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									cell1.setCellFormula("round(0,0)");
								} else {
									cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									cell1.setCellFormula("round(0,0)");
								} else {
									System.out.println("Port : " + bean.getPortCode() + " :: "
											+ String.valueOf(lsubdetails.get(0)));
									System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
									cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
								}
							}
						}
						String locval = evaluator.evaluateInCell(cell1).toString();
						String locval1 = locval.isEmpty() || locval == null ? "0" : locval;
						double locamount = Double.parseDouble(locval1);

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
						} else {
							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
								// ADDED BY SUGAND FOR SERVICE TAX FLAG
								calcTariff.setServiceTaxFlag(true);
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
							}

							TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
									|| bean.getPortCode().equals("OMSOH")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									cell1.setCellFormula("round(0,0)");
								} else {
									cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									cell1.setCellFormula("round(0,0)");
								} else {
									cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
								}
							}
						}
						String val = evaluator.evaluateInCell(cell1).toString();
						String val1 = val.isEmpty() || val == null ? "0" : val;
						double amount = Double.parseDouble(val1);
						double rebateamount = 0;
						if (bean.getRebate() != 0) {

							cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style3);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {
								if (bean.getPortCode().equals("INKAT")
										&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
									cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
									// val=evaluator.evaluateInCell(cell1).toString();
								} else {
									cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
											+ (100 - bean.getRebate()) + "%,2)) ");
									// val=evaluator.evaluateInCell(cell1).toString();
								}

								if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
									Servicerebate = Servicerebate + "+I" + record;
								}
							} else {
								cell1.setCellFormula("ROUND(0,0)");
							}
							cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style3);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

								if (bean.getPortCode().equals("INKAT")
										&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
									cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
								} else {
									cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
											+ bean.getRebate() + "%,2)) ");
								}

								if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
									hatchgearcharges = hatchgearcharges + "+J" + record;
								}
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

								if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
									hatchgearcharges = hatchgearcharges + "+J" + record;
								}
							}

							Servicerebatehatch = Servicerebatehatch + "+J" + record;

							rebatecost = rebatecost + "+I" + record;

							rebateamount = Double.parseDouble(evaluator.evaluateInCell(cell1).toString());
						}
						if (val != null && !val.isEmpty()) {

							// ADDED BY SUGAND - DA RELATED CHANGES

							int expenseCount = jdbcTemplate.queryForObject(
									PortTariffDetailsQueryUtil.GET_EXPENSE_TYPE_PORT_CHARGE_WISE_COUNT,
									new Object[] { chargeType }, Integer.class);

							if (expenseCount > 0) {

								String expenseType = jdbcTemplate.queryForObject(
										PortTariffDetailsQueryUtil.GET_EXPENSE_TYPE_PORT_CHARGE_WISE,
										new Object[] { chargeType }, String.class);

								calcTariff.setExpenseType(expenseType);
							}

							// END

							// ADDED BY GOKUL TAX

							List<String> notIndPorts = new ArrayList<>();

							notIndPorts = jdbcTemplate.queryForList(
									PortTariffDetailsQueryUtil.GET_PORT_LIST_FOR_NOT_INDIAN, String.class);

							if (notIndPorts.contains(bean.getPortCode())) {

								if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {

									locamount = locamount + ((locamount * bean.getServiceTax()) / 100);
									amount = amount + ((amount * bean.getServiceTax()) / 100);
								}

							}

							calcTariff.setChargeType(chargeType);
							calcTariff.setChargeLocal(locamount);
							calcTariff.setChargeUsd(round(rebateamount + amount, 2));
							calcTariff.setCurrency(currencyport);
							if (bean.getRebate() != 0) {
								calcTariff.setChargeUsd(rebateamount);
							}
							lcalcTariff.add(calcTariff);

						}

					}

				}

				for (int i = 0; i < listDetailsOtherExpenses.size(); i++) {

					if (otherExpenses == 0) {
						setExcelHeaderOtherExpenses(excelSheet, my_style1, record++, bean.getRebate());
						otherExpenses = 1;
					}

					List details = (List) listDetailsOtherExpenses.get(i);

					String chargeType = "";
					for (int j = 1; j < details.size() - 5; j++) {
						CalcTariffBean calcTariff = new CalcTariffBean();
						Row row2 = excelSheet.createRow((short) record++);
						sno = 1;

						List lsubdetails = (List) details.get(j);
						if (!CommonUtil.returnEmptyForNull(String.valueOf(lsubdetails.get(0))).isEmpty()) {
							chargeType = String.valueOf(lsubdetails.get(0));
						}

						Cell cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

						// currency

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							cell1.setCellValue("");
						} else {
							cell1.setCellValue(String.valueOf(details.get(0)));
						}

						String cur1 = evaluator.evaluateInCell(cell1).toString();
						String cur11 = cur1.isEmpty() || cur1 == null ? "" : cur1;
						String currencyport = cur11;

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							cell1.setCellValue("");
						} else {
							cell1.setCellValue(String.valueOf(details.get(details.size() - 4)));
						}

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
						} else {

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculation = ServiceCalculation + "+G" + record;
								// ADDED BY SUGAND FOR SERVICE TAX FLAG
								calcTariff.setServiceTaxFlag(true);
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
							}

							TotalCalculation = TotalCalculation + "+G" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									cell1.setCellFormula("round(0,0)");
								} else {
									cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									cell1.setCellFormula("round(0,0)");
								} else {
									System.out.println("Port : " + bean.getPortCode() + " :: "
											+ String.valueOf(lsubdetails.get(0)));
									System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
									cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
								}
							}
						}
						String locval = evaluator.evaluateInCell(cell1).toString();
						String locval1 = locval.isEmpty() || locval == null ? "0" : locval;
						double locamount = Double.parseDouble(locval1);

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
						} else {
							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
								// ADDED BY SUGAND FOR SERVICE TAX FLAG
								calcTariff.setServiceTaxFlag(true);
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST")
											|| String.valueOf(lsubdetails.get(0)).trim()
													.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
							}

							TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2")
									|| bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
									|| bean.getPortCode().equals("OMSOH")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									cell1.setCellFormula("round(0,0)");
								} else {
									cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									cell1.setCellFormula("round(0,0)");
								} else {
									cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
								}
							}
						}
						String val = evaluator.evaluateInCell(cell1).toString();
						String val1 = val.isEmpty() || val == null ? "0" : val;
						double amount = Double.parseDouble(val1);
						double rebateamount = 0;
						if (bean.getRebate() != 0) {

							cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style3);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {
								if (bean.getPortCode().equals("INKAT")
										&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
									cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
									// val=evaluator.evaluateInCell(cell1).toString();
								} else {
									cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
											+ (100 - bean.getRebate()) + "%,2)) ");
									// val=evaluator.evaluateInCell(cell1).toString();
								}

								if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
									Servicerebate = Servicerebate + "+I" + record;
								}
							} else {
								cell1.setCellFormula("ROUND(0,0)");
							}
							cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style3);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

								if (bean.getPortCode().equals("INKAT")
										&& String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
									cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
								} else {
									cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*"
											+ bean.getRebate() + "%,2)) ");
								}

								if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
									hatchgearcharges = hatchgearcharges + "+J" + record;
								}
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

								if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
									hatchgearcharges = hatchgearcharges + "+J" + record;
								}
							}

							Servicerebatehatch = Servicerebatehatch + "+J" + record;

							rebatecost = rebatecost + "+I" + record;

							rebateamount = Double.parseDouble(evaluator.evaluateInCell(cell1).toString());
						}
						if (val != null && !val.isEmpty()) {

							// ADDED BY SUGAND - DA RELATED CHANGES

							int expenseCount = jdbcTemplate.queryForObject(
									PortTariffDetailsQueryUtil.GET_EXPENSE_TYPE_PORT_CHARGE_WISE_COUNT,
									new Object[] { chargeType }, Integer.class);

							if (expenseCount > 0) {

								String expenseType = jdbcTemplate.queryForObject(
										PortTariffDetailsQueryUtil.GET_EXPENSE_TYPE_PORT_CHARGE_WISE,
										new Object[] { chargeType }, String.class);

								calcTariff.setExpenseType(expenseType);
							}

							// END

							// ADDED BY GOKUL TAX

							List<String> notIndPorts = new ArrayList<>();

							notIndPorts = jdbcTemplate.queryForList(
									PortTariffDetailsQueryUtil.GET_PORT_LIST_FOR_NOT_INDIAN, String.class);

							if (notIndPorts.contains(bean.getPortCode())) {

								if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {

									locamount = locamount + ((locamount * bean.getServiceTax()) / 100);
									amount = amount + ((amount * bean.getServiceTax()) / 100);
								}

							}

							calcTariff.setChargeType(chargeType);
							calcTariff.setChargeLocal(locamount);
							calcTariff.setChargeUsd(round(rebateamount + amount, 2));
							calcTariff.setCurrency(currencyport);
							if (bean.getRebate() != 0) {
								calcTariff.setChargeUsd(rebateamount);
							}
							lcalcTariff.add(calcTariff);

						}

					}

				}	

				/*for (int i = 0; i < listDetails.size(); i++) {

					List details = (List) listDetails.get(i);

					String chargeType = "";
					for (int j = 1; j < details.size() - 4; j++) {
						CalcTariffBean calcTariff = new CalcTariffBean();
						Row row2 = excelSheet.createRow((short) record++);
						sno = 1;

						List lsubdetails = (List) details.get(j);
						if (!CommonUtil.returnEmptyForNull(String.valueOf(lsubdetails.get(0))).isEmpty()) {
							chargeType = String.valueOf(lsubdetails.get(0));
						}

						Cell cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(String.valueOf(lsubdetails.get(0)));

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						cell1.setCellValue(String.valueOf(lsubdetails.get(2)));

						// currency

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellValue(String.valueOf(lsubdetails.get(1)));

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style2);
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							cell1.setCellValue("");
						} else {
							cell1.setCellValue(String.valueOf(details.get(0)));
						}

						String cur1 = evaluator.evaluateInCell(cell1).toString();
						String cur11 = cur1.isEmpty() || cur1 == null ? "" : cur1;
						String currencyport = cur11;

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							cell1.setCellValue("");
						} else {
							cell1.setCellValue(String.valueOf(details.get(details.size() - 3)));
						}

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
						} else {

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculation = ServiceCalculation + "+G" + record;
								// ADDED BY SUGAND FOR SERVICE TAX FLAG
								calcTariff.setServiceTaxFlag(true);
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
											.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculation = KHFTotalCalculation + "+G" + record;
							}

							TotalCalculation = TotalCalculation + "+G" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									cell1.setCellFormula("round(0,0)");
								} else {
									cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									cell1.setCellFormula("round(0,0)");
								} else {
									System.out.println("Port : " + bean.getPortCode() + " :: " + String.valueOf(lsubdetails.get(0)));
									System.out.println("Value : " + String.valueOf(lsubdetails.get(3)).trim());
									cell1.setCellFormula("round(" + String.valueOf(lsubdetails.get(3)).trim() + ",2)");
								}
							}
						}
						String locval = evaluator.evaluateInCell(cell1).toString();
						String locval1 = locval.isEmpty() || locval == null ? "0" : locval;
						double locamount = Double.parseDouble(locval1);

						cell1 = row2.createCell((short) sno++);
						cell1.setCellStyle(my_style3);
						cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
						if (String.valueOf(lsubdetails.get(3)).trim().equals("")) {
							cell1.setCellValue(String.valueOf(lsubdetails.get(3)));
						} else {
							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
								ServiceCalculationUSD = ServiceCalculationUSD + "+H" + record;
								// ADDED BY SUGAND FOR SERVICE TAX FLAG 
								calcTariff.setServiceTaxFlag(true);
							}
							if ((bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP"))
									&& (String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("HATCH COVER COST") || String.valueOf(lsubdetails.get(0)).trim()
											.equalsIgnoreCase("GEAR BOX SHIFTING"))) {
								KHFTotalCalculationUSD = KHFTotalCalculationUSD + "+H" + record;
							}

							TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

							if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")
									|| bean.getPortCode().equals("OMSOH")) {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									cell1.setCellFormula("round(0,0)");
								} else {
									cell1.setCellFormula("round(G" + record + "/F" + record + ",0)");
								}

							} else {

								if (String.valueOf(lsubdetails.get(3)).trim().equals("-")) {
									cell1.setCellFormula("round(0,0)");
								} else {
									cell1.setCellFormula("round(G" + record + "/F" + record + ",2)");
								}
							}
						}
						String val = evaluator.evaluateInCell(cell1).toString();
						String val1 = val.isEmpty() || val == null ? "0" : val;
						double amount = Double.parseDouble(val1);
						double rebateamount = 0;
						if (bean.getRebate() != 0) {

							cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style3);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {
								if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
									cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*0%,2)) ");
									// val=evaluator.evaluateInCell(cell1).toString();
								} else {
									cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*" + (100 - bean.getRebate()) + "%,2)) ");
									// val=evaluator.evaluateInCell(cell1).toString();
								}

								if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
									Servicerebate = Servicerebate + "+I" + record;
								}
							} else {
								cell1.setCellFormula("ROUND(0,0)");
							}
							cell1 = row2.createCell((short) sno++);
							cell1.setCellStyle(my_style3);
							cell1.setCellType(Cell.CELL_TYPE_NUMERIC);

							if (String.valueOf(lsubdetails.get(lsubdetails.size() - 1)).equals("Y")) {

								if (bean.getPortCode().equals("INKAT") && String.valueOf(lsubdetails.get(0)).trim().equalsIgnoreCase("PORT DUES")) {
									cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*100%,2)) ");
								} else {
									cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*" + bean.getRebate() + "%,2)) ");
								}

								if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
									hatchgearcharges = hatchgearcharges + "+J" + record;
								}
							} else {
								cell1.setCellFormula("IF(H" + record + "=\"\",0,ROUND(H" + record + "*1,2)) ");

								if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
									hatchgearcharges = hatchgearcharges + "+J" + record;
								}
							}

							Servicerebatehatch = Servicerebatehatch + "+J" + record;

							rebatecost = rebatecost + "+I" + record;

							rebateamount = Double.parseDouble(evaluator.evaluateInCell(cell1).toString());
						}
						if (val != null && !val.isEmpty()) {
							
// ADDED BY SUGAND - DA RELATED CHANGES
							
							int expenseCount = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EXPENSE_TYPE_PORT_CHARGE_WISE_COUNT,
									new Object[] { chargeType }, Integer.class);
							
							if(expenseCount > 0) {
								
								String expenseType = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.GET_EXPENSE_TYPE_PORT_CHARGE_WISE,
										new Object[] { chargeType }, String.class);
								
								calcTariff.setExpenseType(expenseType);
							}
							
							// END
							
							//ADDED BY GOKUL TAX 
							
							List<String> notIndPorts = new ArrayList<>();

							notIndPorts = jdbcTemplate.queryForList(PortTariffDetailsQueryUtil.GET_PORT_LIST_FOR_NOT_INDIAN, String.class);
							
							if(notIndPorts.contains(bean.getPortCode())){
								
								if (String.valueOf(lsubdetails.get(lsubdetails.size() - 2)).equals("Y")) {
									
									locamount = locamount + ((locamount*bean.getServiceTax())/100);
									amount = amount + ((amount*bean.getServiceTax())/100);
								}
								
							}

							calcTariff.setChargeType(chargeType);
							calcTariff.setChargeLocal(locamount);
							calcTariff.setChargeUsd(round(rebateamount + amount,2));
							calcTariff.setCurrency(currencyport);
							if (bean.getRebate() != 0) {
								calcTariff.setChargeUsd(rebateamount);
							}
							lcalcTariff.add(calcTariff);

						}

					}

				}*/

				Row row2 = excelSheet.createRow((short) record++);
				sno = 1;

				Cell cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style5);
				cell1.setCellValue(String.valueOf("GST"));

				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style5);
				cell1.setCellValue("");
				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style5);
				cell1.setCellValue("");
				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style5);
				cell1.setCellValue("");
				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style5);
				cell1.setCellValue("");
				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style4);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				String GSTlocal = "";
				String GST = "";
				HSSFFormulaEvaluator formulaEval = workbook.getCreationHelper().createFormulaEvaluator();
				if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

					cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",0)");
					GSTlocal = formulaEval.evaluate(cell1).formatAsString();

				} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

					cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
					GSTlocal = formulaEval.evaluate(cell1).formatAsString();

				} else if (bean.getPortCode().equals("BHBAH")) {
					cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
					GSTlocal = formulaEval.evaluate(cell1).formatAsString();

				} else {
					cell1.setCellFormula("round((" + ServiceCalculation + ")" + "*" + bean.getServiceTax() + "/" + 100 + ",2)");
					GSTlocal = formulaEval.evaluate(cell1).formatAsString();

				}

				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style4);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*
				 * if (bean.getPortCode().equals("AEJE1") ||
				 * bean.getPortCode().equals("AEJE2") ||
				 * bean.getPortCode().equals("AEJE3") ||
				 * bean.getPortCode().equals("AEJE4")) { String setdata = "G" +
				 * record + "/" + 3.67; cell1.setCellFormula("round(" + setdata
				 * + ",0)"); GST = formulaEval.evaluate(cell1).formatAsString();
				 * 
				 * } else if (bean.getPortCode().equals("SADMM") ||
				 * bean.getPortCode().equals("SAJUB")) {
				 * 
				 * String setdata = "G" + record + "/" + 3.75;
				 * cell1.setCellFormula("round(" + setdata + ",2)"); GST =
				 * formulaEval.evaluate(cell1).formatAsString();
				 * 
				 * } else if (bean.getPortCode().equals("BHBAH")) {
				 * cell1.setCellFormula("round((" + ServiceCalculationUSD + ")*"
				 * + bean.getServiceTax() + "/" + 100 + ",2)"); GST =
				 * formulaEval.evaluate(cell1).formatAsString();
				 * 
				 * } else {
				 */
				cell1.setCellFormula("round((" + ServiceCalculationUSD + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");
				GST = formulaEval.evaluate(cell1).formatAsString();

				System.out.println("GST" + GST);
				System.out.println("GSTlocal" + GSTlocal);
				bean.setGST(Double.valueOf(GST));
				bean.setGSTlocal(Double.valueOf(GSTlocal));
				// }

				TotalCalculation = TotalCalculation + "+G" + record;
				TotalCalculationUSD = TotalCalculationUSD + "+H" + record;

				if (bean.getRebate() != 0) {

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellFormula("IF(H" + record + "=\"\",0,round((" + Servicerebate + ")*" + bean.getServiceTax() + "/" + 100 + ",2)) ");

					cell1 = row2.createCell((short) sno++);
					cell1.setCellStyle(my_style3);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellFormula("round((" + hatchgearcharges + ")*" + bean.getServiceTax() + "/" + 100 + ",2)");

					Servicerebatehatch = Servicerebatehatch + "+J" + record;

					rebatecost = rebatecost + "+I" + record;

				}

				Row row3 = excelSheet.createRow((short) record++);
				sno = 1;

				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style5);
				cell1.setCellValue(String.valueOf("TOTAL"));

				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style5);
				cell1.setCellValue("");
				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style5);
				cell1.setCellValue("");
				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style5);
				cell1.setCellValue("");

				cell1 = row2.createCell((short) sno++);
				cell1.setCellStyle(my_style5);
				cell1.setCellValue("");
				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style4);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				if (bean.getPortCode().equals("AEJE1") || bean.getPortCode().equals("AEJE2") || bean.getPortCode().equals("AEJE3") || bean.getPortCode().equals("AEJE4")) {

					cell1.setCellFormula("round(" + TotalCalculation + ",0)");

				} else if (bean.getPortCode().equals("SADMM") || bean.getPortCode().equals("SAJUB")) {

					cell1.setCellFormula("round(" + TotalCalculation + ",2)");

				} else if (bean.getPortCode().equals("BHBAH")) {
					cell1.setCellFormula("round(" + TotalCalculation + ",2)");

				} else if (bean.getPortCode().equals("AEKHL") || bean.getPortCode().equals("AECSP")) {

					Date arrival = convertStringToDate(bean.getArrivalDate());
					Date conditionalDate = convertStringToDate("01/01/2019");

					if (arrival.after(conditionalDate) || arrival.equals(conditionalDate)) {
						cell1.setCellFormula("round(" + TotalCalculation + ",2)");
					} else if (arrival.before(conditionalDate)) {
						cell1.setCellFormula("round(IF((" + TotalCalculation + ")<11100," + (TotalCalculation) + "," + (11100 + "+" + KHFTotalCalculation) + "),2)");
					}

				} else {
					cell1.setCellFormula("round(" + TotalCalculation + ",2)");

				}

				bean.setTotal(Double.parseDouble(evaluator.evaluateInCell(cell1).toString()));
				cell1 = row3.createCell((short) sno++);
				cell1.setCellStyle(my_style4);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				/*
				 * if (bean.getPortCode().equals("AEJE1") ||
				 * bean.getPortCode().equals("AEJE2") ||
				 * bean.getPortCode().equals("AEJE3") ||
				 * bean.getPortCode().equals("AEJE4")) { String data = "G" +
				 * record + "/" + 3.67; cell1.setCellFormula("round(" + data +
				 * ",0)");
				 * 
				 * } else if (bean.getPortCode().equals("SADMM") ||
				 * bean.getPortCode().equals("SAJUB")) {
				 * 
				 * String data = "G" + record + "/" + 3.75;
				 * cell1.setCellFormula("round(" + data + ",2)");
				 * 
				 * } else if (bean.getPortCode().equals("OMSOH")) {
				 * cell1.setCellFormula("round(" + TotalCalculationUSD + ",0)");
				 * 
				 * } else if (bean.getPortCode().equals("BHBAH")) {
				 * cell1.setCellFormula("round(" + TotalCalculationUSD + ",2)");
				 * 
				 * } else if (bean.getPortCode().equals("AEKHL") ||
				 * bean.getPortCode().equals("AECSP") ) { double val = 11100 /
				 * 3.67; cell1.setCellFormula("round(G" + record + "/" + 3.67 +
				 * ",2)"); } else {
				 */
				cell1.setCellFormula("round(" + TotalCalculationUSD + ",2)");

				/* } */
				bean.setTotalUsd(Double.parseDouble(evaluator.evaluateInCell(cell1).toString()));
				double rebate = 0.0;
				double remainingrebate = 0.0;

				if (bean.getRebate() != 0) {

					cell1 = row3.createCell((short) sno++);
					cell1.setCellStyle(my_style4);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellFormula(rebatecost);

					rebate = Double.parseDouble(evaluator.evaluateInCell(cell1).toString());

					cell1 = row3.createCell((short) sno++);
					cell1.setCellStyle(my_style4);
					cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
					cell1.setCellFormula(Servicerebatehatch);
					remainingrebate = Double.parseDouble(evaluator.evaluateInCell(cell1).toString());

					bean.setTotalUsd(remainingrebate);
				}

				bean.setCalcTariff(lcalcTariff);

				objlist.add(bean);
			}

			
			/*
			 * PortTariffDetailExcelDAOImpl.jeacall2=false;
			 * PortTariffDetailExcelDAOImpl.jeacall3=false;
			 */
			
			
			
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return objlist;

	}
	
	public static int roundToNearestMultiple(int number, int multiple) {
		int nearestMultiple = Math.round((float) number / multiple) * multiple;
		int lastThreeDigits = number % 1000;
		if(lastThreeDigits >= 500) {
			nearestMultiple = nearestMultiple;
		}else if(lastThreeDigits != 000) {
			nearestMultiple = nearestMultiple + 1000;
		}
		return nearestMultiple;
	}

	public static double round(double value, int places) {
	    if (places < 0) throw new IllegalArgumentException();

	    long factor = (long) Math.pow(10, places);
	    value = value * factor;
	    long tmp = Math.round(value);
	    return (double) tmp / factor;
	}
	
}
