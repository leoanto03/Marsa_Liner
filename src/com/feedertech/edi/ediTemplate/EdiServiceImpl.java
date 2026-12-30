package com.feedertech.edi.ediTemplate;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.operations.loading.slotMessage.SlotMessageBean;
import com.feedertech.operations.loading.slotMessage.SlotMessageDAO;
import com.feedertech.operations.loading.slotMessage.SlotMessageFileUploadBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequestDAO;

@Service
public class EdiServiceImpl implements EdiService {
	//private final static Logger LOGGER = LoggerFactory.getLogger(EdiServiceImpl.class);
	@Autowired
	EdiDAO objEdiDAO;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@Autowired
	SlotMessageDAO objSlotMessageDAO;
	
	@Autowired
	CommonUtilityDAO commonUtilityDAO;

	@Autowired
	BookingRequestDAO bookingRequestDAO;

	@Override
	public boolean addEdiTemplateDetails(EdiBean objEDIBean) {
		return objEdiDAO.addEdiTemplateDetails(objEDIBean);
	}

	@Override
	public List<EdiBean> getTemplateColumn() {
		return objEdiDAO.getTemplateColumn();
	}

	@Override
	public List<EdiBean> getEdiTemplateData() {
		return objEdiDAO.getEdiTemplateData();
	}

	@Override
	public boolean delete(String id) {
		return objEdiDAO.delete(id);
	}

	@Override
	public List<EdiBean> getEditEdiTemplateData(int id) {
		return objEdiDAO.getEditEdiTemplateData(id);
	}

	@Override
	public boolean updateEdiTemplateDetails(EdiBean objEDIBean) {
		return objEdiDAO.updateEdiTemplateDetails(objEDIBean);
	}

	@Override
	public List<EdiBean> generateEdiTemplate(int id) {
		return objEdiDAO.generateEdiTemplate(id);
	}

	@Override
	public String generateEDI(HashMap map) {
		return objEdiDAO.generateEDI(map);
	}

	@Override
	public String generateInvoiceEDI(String InvoiceNumber, String filepath) {
		StringBuffer sbedi = new StringBuffer();
		try {
			EdiBean bean = objEdiDAO.getEdiData(InvoiceNumber);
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
			sbedi.append(checkNullValue(bean.getInvoiceDate()));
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
			sbedi.append(checkNullValue(bean.getPolIso()));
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
			sbedi.append(checkNullValue(bean.getPodIso()));
			sbedi.append(":");
			sbedi.append("139");
			sbedi.append(":");
			sbedi.append("6");
			sbedi.append("'");
			sbedi.append("\n");
			int i = 1;
			int seg = 6;
			if (bean.getInvDetailData() != null && bean.getInvDetailData().size() > 0) {
				for (EdiBean list : bean.getInvDetailData()) {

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
					for (EdiBean contlist : list.getContainerDetails()) {

						sbedi.append("EQD");
						sbedi.append("+");
						sbedi.append("CN");
						sbedi.append("+");
						sbedi.append(checkNullValue(contlist.getContainerId()));

						sbedi.append("+");
						sbedi.append(checkNullValue(contlist.getIsocode()));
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
					sbedi.append(checkNullValue(bean.getCurrency()));
					sbedi.append(":");
					sbedi.append("4");
					sbedi.append("'");
					sbedi.append("\n");
					seg++;
					i++;
				}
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

			writeExcel(sbedi.toString(), filepath, InvoiceNumber);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return sbedi.toString();
	}

	private static void writeExcel(String ediFormat, String path, String InvoiceNumber) {
		String l_str_file_out = path + "/" + InvoiceNumber + ".txt";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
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
				// fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}

	public void excellexport(List<HashMap<String, String>> list, String path) {
		FileInputStream fileInputStream = null;

		try {
			// Blank workbook
			HSSFWorkbook workbook = new HSSFWorkbook();
			HSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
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
			my_style1.setFillForegroundColor(HSSFColor.YELLOW.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setColor(HSSFColor.BLACK.index);
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setFontHeightInPoints((short) 10);
			my_style1.setFont(font1);
			HSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

			HSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			// Create a blank sheet
			HSSFSheet excelSheet = workbook.createSheet("BAPLIE");

			// set header
			setExcelHeader(excelSheet, my_style1);

			// set Data
			setExcelRows(excelSheet, list, my_style2, my_style3);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			// export excell
			writeExcel(workbook, path);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

		}
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 5);
			row1.setHeight((short) 350);
			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);

			cell1.setCellValue("Bay");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Slot");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Container Id");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Size");

			cell1 = row1.createCell((short) 4);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POL");

			cell1 = row1.createCell((short) 5);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("POD");

			cell1 = row1.createCell((short) 6);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Weight");

			cell1 = row1.createCell((short) 7);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Carrier");

			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Type");

			cell1 = row1.createCell((short) 9);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Class");

			cell1 = row1.createCell((short) 10);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Setting");

			cell1 = row1.createCell((short) 11);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Height");

			cell1 = row1.createCell((short) 12);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Full");

			cell1 = row1.createCell((short) 13);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Delivery");

			cell1 = row1.createCell((short) 14);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Opt Port");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void setExcelRows(HSSFSheet excelSheet, List<HashMap<String, String>> list, HSSFCellStyle my_style2, HSSFCellStyle my_style3) {

		int record = 6, sno = 1;
		try {

			for (int i = 0; i < list.size(); i++) {
				HashMap<String, String> map = list.get(i);

				Row row1 = excelSheet.createRow((short) record++);
				row1.setHeight((short) 350);

				for (int j = 0; j < 16; j++) {
					excelSheet.autoSizeColumn(i);
				}

				Cell cell1 = row1.createCell((short) 0);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(map.get("bay"));

				cell1 = row1.createCell((short) 1);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(map.get("slot"));

				cell1 = row1.createCell((short) 2);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(map.get("container"));

				cell1 = row1.createCell((short) 3);

				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(map.get("size"));

				cell1 = row1.createCell((short) 4);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(map.get("pol"));

				cell1 = row1.createCell((short) 5);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(map.get("pod"));

				cell1 = row1.createCell((short) 6);
				cell1.setCellStyle(my_style3);
				cell1.setCellType(Cell.CELL_TYPE_NUMERIC);
				cell1.setCellValue(map.get("weight"));

				cell1 = row1.createCell((short) 7);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(map.get("carrier"));
				cell1 = row1.createCell((short) 8);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(map.get("type"));
				cell1 = row1.createCell((short) 9);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(map.get("classs"));

				cell1 = row1.createCell((short) 10);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(map.get("setting"));
				cell1 = row1.createCell((short) 11);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(map.get("height"));
				cell1 = row1.createCell((short) 12);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(map.get("full"));
				cell1 = row1.createCell((short) 13);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(map.get("delivery"));
				cell1 = row1.createCell((short) 14);

				cell1.setCellStyle(my_style2);
				cell1.setCellValue(map.get("port"));

			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(HSSFWorkbook myWorkBook, String path) {
		String l_str_file_out = path + "/Bapliefile.xls";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				if (fileOut != null)
					fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}

	@Override
	public boolean getUploadFile(MultipartFile file,EdiBean bean, String filepath) {
		boolean result = false;
		try {
			String fileName = file.getOriginalFilename();
			BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()));
			try {
				String line;
				StringBuffer sb = new StringBuffer();
				while ((line = br.readLine()) != null) {
					System.out.println(line);
					sb.append(line);
				}

				String eachline = sb.toString().replaceAll("'", "'\n");
				String eachlinee = eachline.replace("LOC+147", "\nLOC+147");
				System.out.println(eachlinee);

				System.out.println("--------");
				String location[] = eachlinee.split("\n\n");
				List<HashMap<String, String>> list = new ArrayList<>();
				String bay = "";
				String slot = "";
				String container = "";
				String size = "";
				String pol = "";
				String pod = "";
				String weight = "";
				String carrier = "";
				String type = "";
				String classs = "";
				String setting = "";
				String height = "";
				String full = "Full";
				String delivery = "";
				String port = "";

				for (int i = 1; i < location.length; i++) {
					System.out.println("--------" + i);
					System.out.println(location[0]);

					String data[] = location[i].split("'");
					for (int j = 0; j < data.length; j++) {
						data[j] = data[j].replace("\n", "");
						if (data[j].startsWith("LOC")) {
							String d = data[j].replace("+", "\n");
							System.out.println(data[j]);
							String loc[] = d.split("\n");
							if (loc.length >= 2) {

								if (loc[1].equals("147")) {
									String[] drData = loc[2].split(":");
									slot = drData[0].replaceAll("^0*", "");
									bay = drData[0].substring(0, 3).replaceAll("^0*", "");
								}
								if (loc[1].equals("6")) {
									pol = loc[2];
								}
								if (loc[1].equals("12")) {
									pod = loc[2];
								}
								if (loc[1].equals("83")) {
									delivery = loc[2];
								}
							}
						}

						if (data[j].startsWith("MEA")) {
							String d = data[j].replace("+", "\n");
							System.out.println(data[j]);
							String mea[] = d.split("\n");

							if (mea.length >= 3) {
								String finddata[] = mea[3].split(":");
								weight = finddata.length >= 1 ? finddata[1] : "";
							}
						}
						if (data[j].startsWith("EQD")) {
							String d = data[j].replace("+", "\n");
							System.out.println(data[j]);
							String eqb[] = d.split("\n");

							if (eqb.length >= 6) {
								container = eqb[2];
								type = eqb[3];
								if (type.startsWith("4")) {
									size = "40";
								} else if (type.startsWith("2")) {
									size = "20";
								} else if (type.startsWith("9")) {
									size = "45";
								}
							}
						}
						if (data[j].startsWith("NAD")) {
							String d = data[j].replace("+", "\n");
							System.out.println(data[j]);
							String nad[] = d.split("\n");

							if (nad.length >= 2) {
								String c[] = nad[2].split(":");
								carrier = c[0];

							}
						}

						if (data[j].startsWith("DGS")) {
							String d = data[j].replace("+", "\n");
							System.out.println(data[j]);
							String dgs[] = d.split("\n");

							if (dgs.length >= 3) {
								classs = dgs[2];

							}
						}

					}
					HashMap<String, String> map = new HashMap<>();
					map.put("bay", bay);
					map.put("slot", slot);
					map.put("container", container);
					map.put("size", size);
					map.put("pol", pol);
					map.put("pod", pod);
					map.put("weight", weight);
					map.put("carrier", carrier);
					map.put("type", type);
					map.put("classs", classs);
					map.put("setting", setting);
					map.put("height", height);
					map.put("full", full);
					map.put("delivery", delivery);
					map.put("port", port);

					list.add(map);

				}

				System.out.println(list);
				boolean value = false;
				if (list.size() > 0 ) {
					value = objEdiDAO.insertintoTable(fileName, bean, list);
				}
				excellexport(list, filepath);

				result = true;
			} finally {
				br.close();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

		return result;

	}

	@Override
	public EdiResultBean uploadCompFile(MultipartFile bailefile, MultipartFile dpafile, String portCode, String filepath) {
		EdiResultBean bean=new EdiResultBean();
		List<EdiBean> bapileList=new ArrayList();

		boolean result = false;
		String vessel ="";
		String polSeqnce ="";
		String voyage ="";
		String portISO = "";
		String portISOBapile = "";
		try {
			
			// ADDED BY SUG
			if(portCode!=null && !portCode.equalsIgnoreCase("")){
				portISO = objEdiDAO.getPortISO(portCode);
			}
			
			// END
			
			
			
			org.apache.poi.ss.usermodel.Workbook wb_xssfbap;
			org.apache.poi.ss.usermodel.Workbook wb_hssfbap;
			String bailefilename = bailefile.getOriginalFilename();
			Sheet bapsheet = null;

			if (bailefilename.endsWith("xlsx")) {
				wb_xssfbap = new XSSFWorkbook(bailefile.getInputStream());
				bapsheet = wb_xssfbap.getSheetAt(0);
			}
			if (bailefilename.endsWith("xls")) {

				POIFSFileSystem fs = new POIFSFileSystem(bailefile.getInputStream());
				wb_hssfbap = new HSSFWorkbook(fs);
				bapsheet = wb_hssfbap.getSheetAt(0);
			}

			org.apache.poi.ss.usermodel.Workbook wb_xssfdpa;
			org.apache.poi.ss.usermodel.Workbook wb_hssfdpa;
			String dpafilename = dpafile.getOriginalFilename();
			Sheet dpasheet = null;
			List bapliefileList = new ArrayList();
			List dpafileList = new ArrayList();
			
			List<EdiBean> bapliefileListfiltered = new ArrayList();
			List<EdiBean> dpafileListfiltered = new ArrayList();
			String bapvessel = "";
			String bapvoyage = "";		

			if (dpafilename.endsWith("xlsx")) {
				wb_xssfdpa = new XSSFWorkbook(dpafile.getInputStream());
				dpasheet = wb_xssfdpa.getSheetAt(0);
			}
			if (dpafilename.endsWith("xls")) {

				POIFSFileSystem fs = new POIFSFileSystem(dpafile.getInputStream());
				wb_hssfdpa = new HSSFWorkbook(fs);
				dpasheet = wb_hssfdpa.getSheetAt(0);
			}
			BufferedReader br = new BufferedReader(new InputStreamReader(bailefile.getInputStream()));
			try {
				String line;
				StringBuffer sb = new StringBuffer();
				while ((line = br.readLine()) != null) {
					System.out.println(line);
					sb.append(line);
				}

				String eachline = sb.toString().replaceAll("'", "'\n");
				String eachlinee = eachline.replace("LOC+147", "\nLOC+147");
				System.out.println(eachlinee);

				System.out.println("--------");
				String location[] = eachlinee.split("\n\n");
				List<HashMap<String, String>> list = new ArrayList<>();
				String bay = "";
				String slot = "";
				String container = "";
				String size = "";
				String pol = "";
				String pod = "";
				String weight = "";
				String carrier = "";
				String type = "";
				String classs = "";
				String setting = "";
				String height = "";
				String full = "Full";
				String delivery = "";
				//String port = "";
				String podedi ="";
				String sizeedi = "";
				String weightedi ="";
				String classedi ="";
				String tempedi="";
				String defaultLOC = "";

				

				String headerData[] = location[0].split("'");

				for (String h : headerData) {

				    h = h.trim();

				    if (h.startsWith("TDT")) {

				        String[] tdtParts = h.split("\\+");

				        if (tdtParts.length > 0) {
				            String lastPart = tdtParts[tdtParts.length - 1];

				            if (lastPart.contains(":")) {
				                String[] vesselParts = lastPart.split(":");
				                bapvessel = vesselParts[vesselParts.length - 1]; 
				            }
				        }
				    }

				    if (h.startsWith("RFF+VON")) {

				        String[] rffParts = h.split(":");

				        if (rffParts.length > 1) {
				        	bapvoyage = rffParts[1]; 
				        }
				    }
				}



				System.out.println("Vessel=" + bapvessel + ", Voyage=" + bapvoyage);

				for (int i = 1; i < location.length; i++) {
					System.out.println("--------" + i);
					System.out.println(location[0]);
					classs = "";
					pol = "";
					pod = "";
					size = "";
					weight = "";
					tempedi="";
					String data[] = location[i].split("'");
					for (int j = 0; j < data.length; j++) {
						data[j] = data[j].replace("\n", "");
						if (data[j].startsWith("LOC")) {
							String d = data[j].replace("+", "\n");
							System.out.println(data[j]);
							String loc[] = d.split("\n");
							if (loc.length >= 2) {
								// ADDED BY SUG
//								if(Integer.parseInt(loc[1])==6){
//									port = loc[2];
//								}
//
								if (loc[1].equals("147")) {
									String[] drData = loc[2].split(":");
									slot = drData[0].replaceAll("^0*", "");
									bay = drData[0].substring(0, 3).replaceAll("^0*", "");
								}
								
								// ADDED BY SUG LOGIC FOR CHECKING VERSION
								
								
								
								String loccheck  = data[2].replace("\n", "");
								
								if (loccheck.startsWith("LOC")) {
									String locintoonestring = loccheck.replace("+", "\n");
									System.out.println(loccheck);
									String loCheck[] = locintoonestring.split("\n");
									if (loCheck.length >= 2) {
										if(defaultLOC.equalsIgnoreCase("")){
										defaultLOC = loCheck[1];
										}
									}
									}
								
								if(defaultLOC!=null && !defaultLOC.equalsIgnoreCase("")){
									if(defaultLOC!=null){
										if (loc[1].equals("9")) {
											
											if(loc[2].contains(":")){
												pol = loc[2].split(":")[0];
											}else{
												pol = loc[2];
											}
											
											
										}
										if (loc[1].equals("11")) {
											
											if(loc[2].contains(":")){
												pod = loc[2].split(":")[0];
											}else{
												pod = loc[2];
											}
											
										}
										if (loc[1].equals("83")) {
											
											if(loc[2].contains(":")){
												delivery = loc[2].split(":")[0];
											}else{
												delivery = loc[2];
											}
											
										}
									}else{
										if (loc[1].equals("6")) {
											pol = loc[2];
										}
										if (loc[1].equals("12")) {
											pod = loc[2];
										}
										if (loc[1].equals("83")) {
											delivery = loc[2];
										}
									}
									
								}else{
									if (loc[1].equals("6")) {
										pol = loc[2];
									}
									if (loc[1].equals("12")) {
										pod = loc[2];
									}
									if (loc[1].equals("83")) {
										delivery = loc[2];
									}
								}
								
								
								
								
							}
						}

						if (data[j].startsWith("MEA")) {
							String d = data[j].replace("+", "\n");
							System.out.println(data[j]);
							String mea[] = d.split("\n");

							if (mea.length >= 3) {
								String finddata[] = mea[3].split(":");
								weight = finddata.length >= 1 ? finddata[1] : "";
							}
						}
						if (data[j].startsWith("EQD")) {
							String d = data[j].replace("+", "\n");
							System.out.println(data[j]);
							String eqb[] = d.split("\n");

							if (eqb.length >= 6) {
								container = eqb[2];
								type = eqb[3];
								if (type.startsWith("4")) {
									size = "40";
								} else if (type.startsWith("2")) {
									size = "20";
								} else if (type.startsWith("9")) {
									size = "45";
								}
							}
						}
						if (data[j].startsWith("NAD")) {
							String d = data[j].replace("+", "\n");
							System.out.println(data[j]);
							String nad[] = d.split("\n");

							if (nad.length >= 2) {
								String c[] = nad[2].split(":");
								carrier = c[0];

							}
						}

						if (data[j].startsWith("DGS")) {
							String d = data[j].replace("+", "\n");
							System.out.println(data[j]);
							String dgs[] = d.split("\n");

							if (dgs.length >= 3) {
								classs = dgs[2];

							}else{
								classs = "";
							}
						}
						
						if (data[j].startsWith("TMP")) {
							String d = data[j].replace("+", "\n");
							System.out.println(data[j]);
							String dgs[] = d.split("\n");

							if (dgs.length >= 2) {
								tempedi = dgs[2];
								
							String temp[] =	tempedi.split(":");
							
							tempedi = temp[0];

							}
						}

					}
				 //ADDED BY SUG
					if(pol.equalsIgnoreCase(portCode)){
					EdiBean edibean = new EdiBean();
					edibean.setContainerId(container.replaceAll("\\s", ""));
					edibean.setPod(pod);
					edibean.setSlotsize(size);
					edibean.setWeight(weight);
					edibean.setClassNo(classs);
					edibean.setTemp(tempedi);
					bapliefileList.add(container.replaceAll("\\s", ""));
					bapliefileListfiltered.add(edibean);
					}
// END
				}
			} catch (Exception e) {
				e.printStackTrace();
				result = false;
			}
			 
			
			System.out.println(bapliefileList);
			
			 vessel = objEdiDAO.getVesselCodeByName(bapvessel);
			 voyage= vessel + "-" + bapvoyage;
			
			
			/*for (int rowCount = 6; rowCount <= bapsheet.getLastRowNum(); rowCount++) {

				String containerNo = "";
				if (bailefilename.endsWith("xlsx")) {
					XSSFRow row = (XSSFRow) bapsheet.getRow(rowCount);
					if (row != null) {

						Cell cont = row.getCell(2);
						if (cont == null) {
							containerNo = "";
						} else if (cont.getCellType() == 1) {
							containerNo = checkNullValue(cont.getStringCellValue()).trim();
						} else if (cont.getCellType() == 0) {
							containerNo = "";
						}

						if (!containerNo.isEmpty() && containerNo != "") {
							bapliefileList.add(containerNo.trim().replaceAll("\\s", ""));
						}
					}
				} else {
					HSSFRow row = (HSSFRow) bapsheet.getRow(rowCount);
					if (row != null) {

						Cell cont = row.getCell(2);
						if (cont == null) {
							containerNo = "";
						} else if (cont.getCellType() == 1) {
							containerNo = checkNullValue(cont.getStringCellValue()).trim();
						} else if (cont.getCellType() == 0) {
							containerNo = "";
						}

						if (!containerNo.isEmpty() && containerNo != "") {
							bapliefileList.add(containerNo.trim().replaceAll("\\s", ""));
						}
					}
				}

			}*/
			int stowageNo = 0; 
			int cellno=1;
			int polNo=3;
			int podNo=4;
			int size=2;
			int weight=5;
			int mlo=6;
			int type=7;
			int classNo=8;
			int temp=9;
			int sloss=10;
			int fpod=11;
			int remarks=12;
			int polSeqNo=13;
			int SlotAc=14;
			int subSlot=15;
			int stack=16;
			int vgm=17;
			int sgnParty =18;
			int wt_Method=19;
			int ref_no=20;
			int ShpmntTerm=21;
			int un_No=22;
			
			String TYPE = "";
			String MLO = "";
			String STOWAGE = "";
			String POL="";
			String POD="";
			String WEIGHT="";
			String SIZE="";
			String CLASS="";
			String TEMP="";
			String SailingDate="";
			String SLOSS="";
			String FPOD="";
			String Remarks="";
			String POLSeqNo="";
			String SLOTAc="";
			String SUBSlot="";
			String STACK="";
			String VGM="";
			String SGNParty="";
			String WT_Method="";
			String REF_No="";
			String ShIpmentTerm="";
			String UN_No="";
			
			
			String dpavessel = "";
			String dpavoyage = "";

		
			Row vesselRow = dpasheet.getRow(0); 
			if (vesselRow != null) {
			    Cell vesselCell = vesselRow.getCell(1); 
			    if (vesselCell != null) {
			        dpavessel = checkNullValue(vesselCell.toString());
			    }
			}

			Row voyageRow = dpasheet.getRow(1);
			if (voyageRow != null) {
			    Cell voyageCell = voyageRow.getCell(1); 
			    if (voyageCell != null) {
			        dpavoyage = checkNullValue(voyageCell.toString());
			    }
			}

			Row sDateRow = dpasheet.getRow(2);
			if (sDateRow != null) {
			    Cell sDAteCell = sDateRow.getCell(6); 
			    if (sDAteCell != null) {
			    	SailingDate = checkNullValue(sDAteCell.toString());
			    }
			}
			
			for (int rowCount = 5; rowCount <= dpasheet.getLastRowNum(); rowCount++) {
				String containerNo = "";
				if (dpafilename.endsWith("xlsx")) {
					XSSFRow row = (XSSFRow) dpasheet.getRow(rowCount);
					XSSFRow headrow =null; 
				
					if(rowCount == 5){
						headrow =(XSSFRow) dpasheet.getRow(4);
						Cell cont = headrow.getCell(1);
						if (cont == null) {
							containerNo = "";
						} else if (cont.getCellType() == 1) {
							String name =checkNullValue(cont.getStringCellValue());
							if(name.equalsIgnoreCase("Container No") || name.toLowerCase().contains("container")){
								cellno=1;
							}
						}
						 
						
					}
System.out.println(cellno);
					if (row != null) {
						
						Cell contStowage = row.getCell(stowageNo);

						if (contStowage == null) {
						    STOWAGE = "";
						} else if (contStowage.getCellType() == Cell.CELL_TYPE_STRING) {
						    STOWAGE = checkNullValue(contStowage.getStringCellValue()).trim();
						} else if (contStowage.getCellType() == Cell.CELL_TYPE_NUMERIC) {
						    STOWAGE = String.valueOf(contStowage.getNumericCellValue());
						}


						Cell cont = row.getCell(cellno);
						if (cont == null) {
							containerNo = "";
						} else if (cont.getCellType() == 1) {
							containerNo = checkNullValue(cont.getStringCellValue()).trim();
						} else if (cont.getCellType() == 0) {
							containerNo = "";
						}

//						if (!containerNo.isEmpty() && containerNo != "") {
//							dpafileList.add(containerNo.trim().replaceAll("\\s", ""));
//						}
						if (row != null) {
							
							 cont = row.getCell(cellno);
							
							// ADDED BY SUG FOR POL
							Cell contPOL = row.getCell(polNo);
							
							if (contPOL == null) {
								POL = "";
							} else if (contPOL.getCellType() == 1) {
								POL = checkNullValue(contPOL.getStringCellValue()).trim();
								
								// ADDED BY SUG
								if(POL!=null && !POL.equalsIgnoreCase("")){
									portISOBapile = objEdiDAO.getPortISO(POL);
								}
								
								// END
								
							} else if (contPOL.getCellType() == 0) {
								POL = "";
							}
							
							// END
							
							// ADDED BY SUG FOR POD
							Cell contPOD = row.getCell(podNo);
							
							if (contPOD == null) {
								POD = "";
							} else if (contPOD.getCellType() == 1) {
								POD = checkNullValue(contPOD.getStringCellValue()).trim();
							} else if (contPOD.getCellType() == 0) {
								POD = "";
							}
							
							// END
							
							// ADDED BY SUG FOR POD
							Cell contSize = row.getCell(size);
							
							if (contSize == null) {
								SIZE = "";
							} else if (contSize.getCellType() == 0) {
								
								
									SIZE = String.valueOf(contSize.getNumericCellValue());
								
								
							} 
//							else if (contSize.getCellType() == 0) {
//								SIZE = "";
//							}
							
							// END
							
							// ADDED BY SUG FOR POD
							Cell contWeight = row.getCell(weight);
							
							if (contWeight == null) {
								WEIGHT = "";
							} else if (contWeight.getCellType() == 0) {
								WEIGHT =  String.valueOf(contWeight.getNumericCellValue());
							}
//							else if (contWeight.getCellType() == 0) {
//								WEIGHT = "";
//							}
							
							// END
							
							
							Cell contmlo = row.getCell(mlo);
							
							if (contmlo == null) {
								MLO = "";
							} else if (contmlo.getCellType() == 1) {
								MLO = checkNullValue(contmlo.getStringCellValue()).trim();
							} else if (contmlo.getCellType() == 0) {
								MLO = "";
							}
							
							Cell contType = row.getCell(type);
							
							if (contType == null) {
								TYPE = "";
							} else if (contType.getCellType() == 1) {
								TYPE = checkNullValue(contType.getStringCellValue()).trim();
							} else if (contType.getCellType() == 0) {
								TYPE = "";
							}
							
							// ADDED BY SUG FOR POD
							Cell countClass = row.getCell(classNo);
							
							if (countClass == null) {
								CLASS = "";
							} else if (countClass.getCellType() == 1) {
								CLASS = String.valueOf(countClass.getStringCellValue());
							}
//							else if (countClass.getCellType() == 0) {
//								CLASS = "";
//							}
							
							// END
							
							// ADDED BY SUG FOR POD
							Cell contTemp = row.getCell(temp);
							
							if (contTemp == null) {
								TEMP = "";
							} else if (contTemp.getCellType() == 1) {
								TEMP = checkNullValue(contTemp.getStringCellValue()).trim();
							} else if (contTemp.getCellType() == 0) {
								TEMP = "";
							}
							
							// END
							
							Cell contsLoss = row.getCell(sloss);
							
							if (contsLoss == null) {
								SLOSS = "";
							} else if (contsLoss.getCellType() == 1) {
								SLOSS = checkNullValue(contsLoss.getStringCellValue()).trim();
							} else if (contsLoss.getCellType() == 0) {
								SLOSS = "";
							}
							
							Cell contfpod = row.getCell(fpod);
							
							if (contfpod == null) {
								FPOD = "";
							} else if (contfpod.getCellType() == 1) {
								FPOD = checkNullValue(contfpod.getStringCellValue()).trim();
							} else if (contfpod.getCellType() == 0) {
								FPOD = "";
							}
							
							Cell contrmk = row.getCell(remarks);
							
							if (contrmk == null) {
								Remarks = "";
							} else if (contrmk.getCellType() == 1) {
								Remarks = checkNullValue(contrmk.getStringCellValue()).trim();
							} else if (contrmk.getCellType() == 0) {
								Remarks = "";
							}
							
							Cell contpseqNo = row.getCell(polSeqNo);
							
							if (contpseqNo == null) {
								POLSeqNo = "";
							} else if (contpseqNo.getCellType() == 0) {
								POLSeqNo = String.valueOf((int)contpseqNo.getNumericCellValue());
								polSeqnce = String.valueOf((int) contpseqNo.getNumericCellValue());
								
								
							} else if (contpseqNo.getCellType() == 1) {
								POLSeqNo = "";
							}
							
							Cell contsltAcc = row.getCell(SlotAc);
							
							if (contsltAcc == null) {
								SLOTAc = "";
							} else if (contsltAcc.getCellType() == 1) {
								SLOTAc = checkNullValue(contsltAcc.getStringCellValue()).trim();
							} else if (contsltAcc.getCellType() == 0) {
								SLOTAc = "";
							}
							
							Cell contsubslot = row.getCell(subSlot);
							
							if (contsubslot == null) {
								SUBSlot = "";
							} else if (contsubslot.getCellType() == 1) {
								SUBSlot = checkNullValue(contsubslot.getStringCellValue()).trim();
							} else if (contsubslot.getCellType() == 0) {
								SUBSlot = "";
							}
							
							Cell contStck = row.getCell(stack);
							
							if (contStck == null) {
								STACK = "";
							} else if (contStck.getCellType() == 1) {
								STACK = checkNullValue(contStck.getStringCellValue()).trim();
							} else if (contStck.getCellType() == 0) {
								STACK = "";
							}
							
							Cell contvgm = row.getCell(vgm);
							
							if (contvgm == null) {
								VGM = "";
							} else if (contvgm.getCellType() == 0) {
								VGM = String.valueOf(contvgm.getNumericCellValue());
							} else if (contvgm.getCellType() == 1) {
								VGM = "";
							}
							
							Cell contSgnPty = row.getCell(sgnParty);
							
							if (contSgnPty == null) {
								SGNParty = "";
							} else if (contSgnPty.getCellType() == 1) {
								SGNParty = checkNullValue(contSgnPty.getStringCellValue()).trim();
							} else if (contSgnPty.getCellType() == 0) {
								SGNParty = "";
							}
							
						
							
							Cell contwt_mthd = row.getCell(wt_Method);
							
							if (contwt_mthd == null) {
								WT_Method = "";
							} else if (contwt_mthd.getCellType() == 1) {
								WT_Method = checkNullValue(contwt_mthd.getStringCellValue()).trim();
							} else if (contwt_mthd.getCellType() == 0) {
								WT_Method = "";
							}
							
							Cell contRfNo = row.getCell(ref_no);
							
							if (contRfNo == null) {
								REF_No = "";
							} else if (contRfNo.getCellType() == 1) {
								REF_No = checkNullValue(contRfNo.getStringCellValue()).trim();
							} else if (contRfNo.getCellType() == 0) {
								REF_No = "";
							}
							
							Cell contSterm = row.getCell(ShpmntTerm);
							
							if (contSterm == null) {
								ShIpmentTerm = "";
							} else if (contSterm.getCellType() == 1) {
								ShIpmentTerm = checkNullValue(contSterm.getStringCellValue()).trim();
							} else if (contSterm.getCellType() == 0) {
								ShIpmentTerm = "";
							}
							
							Cell contunNo = row.getCell(un_No);
							
							if (contunNo == null) {
								UN_No = "";
							} else if (contunNo.getCellType() == 1) {
								UN_No = checkNullValue(contunNo.getStringCellValue()).trim();
							} else if (contunNo.getCellType() == 0) {
								UN_No = "";
							}
							
							if (cont == null) {
								containerNo = "";
							} else if (cont.getCellType() == 1) {
								containerNo = checkNullValue(cont.getStringCellValue()).trim();
							} else if (cont.getCellType() == 0) {
								containerNo = "";
							}

							if (!containerNo.isEmpty() && containerNo != ""  && portISOBapile.equalsIgnoreCase(portISO)) {
								EdiBean edi = new EdiBean();
								
								edi.setStowage(STOWAGE);
								edi.setContainerId(containerNo.trim().replaceAll("\\s", ""));
								edi.setPol(POL);
								edi.setPod(POD);
								edi.setSlotsize(SIZE);
								edi.setClassNo(CLASS);
								edi.setWeight(WEIGHT);
								edi.setTemp(TEMP);
								edi.setMlo(MLO);
								edi.setSlotAc(SLOTAc);
								edi.setSubSlot(SUBSlot);
								edi.setStack(STACK);
								edi.setSlotLoss(SLOSS);
								edi.setRemarks(Remarks);
								edi.setSigningParty(SGNParty);
								edi.setRefNo(REF_No);
								edi.setShipmentTerm(ShIpmentTerm);
								edi.setFpod(FPOD);
								edi.setPolSeqNo(POLSeqNo);
								edi.setType(TYPE);
								edi.setUnNo(UN_No);
								edi.setVgm(VGM);
								edi.setWeightMethod(WT_Method);
								edi.setVoyage(dpavoyage);
								edi.setVessel(dpavessel);
								edi.setPort(portCode);
								edi.setSailingDate(SailingDate);
								
								dpafileList.add(containerNo.trim().replaceAll("\\s", ""));
								dpafileListfiltered.add(edi);
							}
						}
					}
				} else {
					HSSFRow row = (HSSFRow) dpasheet.getRow(rowCount);
					HSSFRow headrow =null; 
					if(rowCount == 5){
						headrow =(HSSFRow) dpasheet.getRow(4);
						Cell cont = headrow.getCell(1);
						if (cont == null) {
							containerNo = "";
						} else if (cont.getCellType() == 1) {
							String name =checkNullValue(cont.getStringCellValue());
							if(name.equalsIgnoreCase("Container No") || name.toLowerCase().contains("container")){
								cellno=1;
							}
						}
						 
						
					}
					System.out.println(cellno);
					if (row != null) {
						
						Cell contStowage = row.getCell(stowageNo);

						if (contStowage == null) {
						    STOWAGE = "";
						} else if (contStowage.getCellType() == Cell.CELL_TYPE_STRING) {
						    STOWAGE = checkNullValue(contStowage.getStringCellValue()).trim();
						} else if (contStowage.getCellType() == Cell.CELL_TYPE_NUMERIC) {
						    STOWAGE = String.valueOf(contStowage.getNumericCellValue());
						}

						
						Cell cont = row.getCell(cellno);
						
						// ADDED BY SUG FOR POL
						Cell contPOL = row.getCell(polNo);
						
						if (contPOL == null) {
							POL = "";
						} else if (contPOL.getCellType() == 1) {
							POL = checkNullValue(contPOL.getStringCellValue()).trim();
							
							// ADDED BY SUG
							if(POL!=null && !POL.equalsIgnoreCase("")){
								portISOBapile = objEdiDAO.getPortISO(POL);
							}
							
							// END
							
						} else if (contPOL.getCellType() == 0) {
							POL = "";
						}
						
						// END
						
						// ADDED BY SUG FOR POD
						Cell contPOD = row.getCell(podNo);
						
						if (contPOD == null) {
							POD = "";
						} else if (contPOD.getCellType() == 1) {
							POD = checkNullValue(contPOD.getStringCellValue()).trim();
						} else if (contPOD.getCellType() == 0) {
							POD = "";
						}
						
						// END
						
						// ADDED BY SUG FOR POD
						Cell contSize = row.getCell(size);
						
						if (contSize == null) {
							SIZE = "";
						} else if (contSize.getCellType() == 0) {
							
							
								SIZE = String.valueOf(contSize.getNumericCellValue());
							
							
						} 
//						else if (contSize.getCellType() == 0) {
//							SIZE = "";
//						}
						
						// END
						
						// ADDED BY SUG FOR POD
						Cell contWeight = row.getCell(weight);
						
						if (contWeight == null) {
							WEIGHT = "";
						} else if (contWeight.getCellType() == 0) {
							WEIGHT =  String.valueOf(contWeight.getNumericCellValue());
						}
//						else if (contWeight.getCellType() == 0) {
//							WEIGHT = "";
//						}
						
						// END
						
						Cell contmlo = row.getCell(mlo);
						
						if (contmlo == null) {
							MLO = "";
						} else if (contmlo.getCellType() == 1) {
							MLO = checkNullValue(contmlo.getStringCellValue()).trim();
						} else if (contmlo.getCellType() == 0) {
							MLO = "";
						}
						
						Cell contType = row.getCell(type);
						
						if (contType == null) {
							TYPE = "";
						} else if (contType.getCellType() == 1) {
							TYPE = checkNullValue(contType.getStringCellValue()).trim();
						} else if (contType.getCellType() == 0) {
							TYPE = "";
						}
						
						// ADDED BY SUG FOR POD
						Cell countClass = row.getCell(classNo);
						
						if (countClass == null) {
							CLASS = "";
						} else if (countClass.getCellType() == 1) {
							CLASS = String.valueOf(countClass.getStringCellValue());
						}
//						else if (countClass.getCellType() == 0) {
//							CLASS = "";
//						}
						
						// END
						
						// ADDED BY SUG FOR POD
						Cell contTemp = row.getCell(temp);
						
						if (contTemp == null) {
							TEMP = "";
						} else if (contTemp.getCellType() == 1) {
							TEMP = checkNullValue(contTemp.getStringCellValue()).trim();
						} else if (contTemp.getCellType() == 0) {
							TEMP = "";
						}
						
						// END
						

						Cell contsLoss = row.getCell(sloss);
						
						if (contsLoss == null) {
							SLOSS = "";
						} else if (contsLoss.getCellType() == 1) {
							SLOSS = checkNullValue(contsLoss.getStringCellValue()).trim();
						} else if (contsLoss.getCellType() == 0) {
							SLOSS = "";
						}
						
						Cell contfpod = row.getCell(fpod);
						
						if (contfpod == null) {
							FPOD = "";
						} else if (contfpod.getCellType() == 1) {
							FPOD = checkNullValue(contfpod.getStringCellValue()).trim();
						} else if (contfpod.getCellType() == 0) {
							FPOD = "";
						}
						
						Cell contrmk = row.getCell(remarks);
						
						if (contrmk == null) {
							Remarks = "";
						} else if (contrmk.getCellType() == 1) {
							Remarks = checkNullValue(contrmk.getStringCellValue()).trim();
						} else if (contrmk.getCellType() == 0) {
							Remarks = "";
						}
						
						Cell contpseqNo = row.getCell(polSeqNo);
						
						if (contpseqNo == null) {
							POLSeqNo = "";
						} else if (contpseqNo.getCellType() == 0) {
							POLSeqNo = String.valueOf((int)contpseqNo.getNumericCellValue());
							polSeqnce = String.valueOf((int) contpseqNo.getNumericCellValue());
						} else if (contpseqNo.getCellType() == 1) {
							POLSeqNo = "";
						}
						
						Cell contsltAcc = row.getCell(SlotAc);
						
						if (contsltAcc == null) {
							SLOTAc = "";
						} else if (contsltAcc.getCellType() == 1) {
							SLOTAc = checkNullValue(contsltAcc.getStringCellValue()).trim();
						} else if (contsltAcc.getCellType() == 0) {
							SLOTAc = "";
						}
						
						Cell contsubslot = row.getCell(subSlot);
						
						if (contsubslot == null) {
							SUBSlot = "";
						} else if (contsubslot.getCellType() == 1) {
							SUBSlot = checkNullValue(contsubslot.getStringCellValue()).trim();
						} else if (contsubslot.getCellType() == 0) {
							SUBSlot = "";
						}
						
						Cell contStck = row.getCell(stack);
						
						if (contStck == null) {
							STACK = "";
						} else if (contStck.getCellType() == 1) {
							STACK = checkNullValue(contStck.getStringCellValue()).trim();
						} else if (contStck.getCellType() == 0) {
							STACK = "";
						}
						
						Cell contvgm = row.getCell(vgm);
						
						if (contvgm == null) {
							VGM = "";
						} else if (contvgm.getCellType() == 0) {
							VGM = String.valueOf(contvgm.getNumericCellValue());
						} else if (contvgm.getCellType() == 1) {
							VGM = "";
						}
						
						Cell contSgnPty = row.getCell(sgnParty);
						
						if (contSgnPty == null) {
							SGNParty = "";
						} else if (contSgnPty.getCellType() == 1) {
							SGNParty = checkNullValue(contSgnPty.getStringCellValue()).trim();
						} else if (contSgnPty.getCellType() == 0) {
							SGNParty = "";
						}
						
					
						
						Cell contwt_mthd = row.getCell(wt_Method);
						
						if (contwt_mthd == null) {
							WT_Method = "";
						} else if (contwt_mthd.getCellType() == 1) {
							WT_Method = checkNullValue(contwt_mthd.getStringCellValue()).trim();
						} else if (contwt_mthd.getCellType() == 0) {
							WT_Method = "";
						}
						
						Cell contRfNo = row.getCell(ref_no);
						
						if (contRfNo == null) {
							REF_No = "";
						} else if (contRfNo.getCellType() == 1) {
							REF_No = checkNullValue(contRfNo.getStringCellValue()).trim();
						} else if (contRfNo.getCellType() == 0) {
							REF_No = "";
						}
						
						Cell contSterm = row.getCell(ShpmntTerm);
						
						if (contSterm == null) {
							ShIpmentTerm = "";
						} else if (contSterm.getCellType() == 1) {
							ShIpmentTerm = checkNullValue(contSterm.getStringCellValue()).trim();
						} else if (contSterm.getCellType() == 0) {
							ShIpmentTerm = "";
						}
						
						Cell contunNo = row.getCell(un_No);
						
						if (contunNo == null) {
							UN_No = "";
						} else if (contunNo.getCellType() == 1) {
							UN_No = checkNullValue(contunNo.getStringCellValue()).trim();
						} else if (contunNo.getCellType() == 0) {
							UN_No = "";
						}
						
						if (cont == null) {
							containerNo = "";
						} else if (cont.getCellType() == 1) {
							containerNo = checkNullValue(cont.getStringCellValue()).trim();
						} else if (cont.getCellType() == 0) {
							containerNo = "";
						}

						if (!containerNo.isEmpty() && containerNo != ""  && portISOBapile.equalsIgnoreCase(portISO)) {
							EdiBean edi = new EdiBean();
							
							edi.setStowage(STOWAGE);
							edi.setContainerId(containerNo.trim().replaceAll("\\s", ""));
							edi.setPol(POL);
							edi.setPod(POD);
							edi.setSlotsize(SIZE);
							edi.setClassNo(CLASS);
							edi.setWeight(WEIGHT);
							edi.setTemp(TEMP);
							edi.setMlo(MLO);
							edi.setSlotAc(SLOTAc);
							edi.setSubSlot(SUBSlot);
							edi.setStack(STACK);
							edi.setSlotLoss(SLOSS);
							edi.setRemarks(Remarks);
							edi.setSigningParty(SGNParty);
							edi.setRefNo(REF_No);
							edi.setShipmentTerm(ShIpmentTerm);
							edi.setFpod(FPOD);
							edi.setPolSeqNo(POLSeqNo);
							edi.setType(TYPE);
							edi.setUnNo(UN_No);
							edi.setVgm(VGM);
							edi.setWeightMethod(WT_Method);
							edi.setVoyage(dpavoyage);
							edi.setVessel(dpavessel);
							edi.setPort(portCode);
							edi.setSailingDate(SailingDate);
							
							dpafileList.add(containerNo.trim().replaceAll("\\s", ""));
							dpafileListfiltered.add(edi);
						}
					}
				}

			}
			
	if (vessel.equalsIgnoreCase(dpavessel) && voyage.equalsIgnoreCase(dpavoyage)) {
			
			bean.setVessel(vessel);
			bean.setVoyage(voyage);
			bean.setPort(portCode);
			bean.setSailingDate(SailingDate);
			bean.setPolSeq(polSeqnce );
			
				 List<String> result1 = new ArrayList<>(dpafileList);
				    List<String> result2 = new ArrayList<>(bapliefileList);
				    
				    List<EdiBean> result1filtered = new ArrayList<>(dpafileListfiltered);
				    List<EdiBean> result2filtered = new ArrayList<>(bapliefileListfiltered);
				    
				    Set<String> baplieContainerSet = new HashSet<>();

				    for (EdiBean b : result2filtered) {
				        if (b.getContainerId() != null) {
				            baplieContainerSet.add(b.getContainerId().toUpperCase());
				        }
				    }

				 
				    Set<String> seenContainers = new HashSet<>();

				    for (EdiBean dpa : result1filtered) {

				        String containerId = dpa.getContainerId();
				        if (containerId == null) continue;

				        containerId = containerId.toUpperCase();
				        if (!seenContainers.add(containerId)) {
				            dpa.setDuplicate(true);
				        } else {
				            dpa.setDuplicate(false);
				        }

				        if (!baplieContainerSet.contains(containerId)) {
				            dpa.setMissing(true);
				        } else {
				            dpa.setMissing(false);
				        }
				    }
			
				System.out.println("dpafileList" + result1);
				System.out.println("dpafileListFiltered" + result1filtered);

				
				bean.setDpaList(result1filtered);
	 
				 List<String> result3 = new ArrayList<>(dpafileList);
				    List<String> result4 = new ArrayList<>(bapliefileList);
				    
				    List<EdiBean> result3filtered = new ArrayList<>(dpafileListfiltered);
				    List<EdiBean> result4filtered = new ArrayList<>(bapliefileListfiltered);
				    
				    
				    Set<String> dpaContainerSet = new HashSet<>();

				    for (EdiBean dpa : result3filtered) {
				        if (dpa.getContainerId() != null) {
				            dpaContainerSet.add(dpa.getContainerId().toUpperCase());
				        }
				    }

				    for (EdiBean bap : result4filtered) {

				        if (bap.getContainerId() == null) continue;

				        String containerId = bap.getContainerId().toUpperCase();
				        bap.setDuplicate(false);

				        if (!dpaContainerSet.contains(containerId)) {
				            bap.setMissing(true);   
				        } else {
				            bap.setMissing(false);
				        }
				    }
				    result4filtered.removeIf(
				    		bap -> !bap.isDuplicate() && !bap.isMissing()
				    	);

				    System.out.println("bapliefileList" + result4);
					System.out.println("bapliefileListfiltered" + result4filtered);

					bean.setBapileList(result4filtered);
				
				//// COMPARISION LOGIC BETWEEN TWO FILES
				
//				List<EdiBean> dpaListComp = new ArrayList<>();
//			    List<EdiBean> baplieListComp = new ArrayList<>();
//			    
//			    for(int i=0;i<dpafileListfiltered.size();i++){
//			    	for(int j=0;j<bapliefileListfiltered.size();j++){
//			    		if(dpafileListfiltered.get(i).getContainerId().equalsIgnoreCase(bapliefileListfiltered.get(j).getContainerId())){
//			    			dpaListComp.add(dpafileListfiltered.get(i));
//			    		}
//			    	}
//			    }
//			    
//			   for(int i=0;i<bapliefileListfiltered.size();i++){
//				   for(int j=0;j<dpafileListfiltered.size();j++){
//					   if(bapliefileListfiltered.get(i).getContainerId().equalsIgnoreCase(dpafileListfiltered.get(j).getContainerId())){
//						   baplieListComp.add(bapliefileListfiltered.get(i));
//					   }
//				   }
//			   }
//			   
//			   Collections.sort(dpaListComp, new Comparator<EdiBean >() {
//			        @Override public int compare(EdiBean b1, EdiBean b2) {
//			            return b1.getContainerId().compareTo(b2.getContainerId());
//			        }
//
//			    });
//			   
//			   Collections.sort(baplieListComp, new Comparator<EdiBean >() {
//			        @Override public int compare(EdiBean b1, EdiBean b2) {
//			            return b1.getContainerId().compareTo(b2.getContainerId());
//			        }
//
//			    });
//			   
//			   for(int i=0;i<baplieListComp.size();i++){
//				   for(int j=0;j<dpaListComp.size();j++){
//					   if(baplieListComp.get(i).getContainerId().equalsIgnoreCase(dpaListComp.get(j).getContainerId())){
//						   if(!baplieListComp.get(i).getPod().equalsIgnoreCase(dpaListComp.get(j).getPod())){
//							   dpaListComp.get(i).setDiffpod(true);
//						   } if(!baplieListComp.get(i).getSlotsize().equalsIgnoreCase(dpaListComp.get(j).getSlotsize().split("\\.")[0])){
//							   dpaListComp.get(i).setDiffslotsize(true);
//						   }if(baplieListComp.get(i).getWeight()!=null && !baplieListComp.get(i).getWeight().equalsIgnoreCase("")) {
//							   
//							   double d=Double.parseDouble(baplieListComp.get(i).getWeight());
//							   
//							   d= d/100;
//							   
//							   d = d/10;
//							   
//							   if(!String.valueOf(d).equalsIgnoreCase(dpaListComp.get(j).getWeight())){
//								   dpaListComp.get(i).setDiffweight(true);
//							   } 
//						   }
//						  
//							   if(!baplieListComp.get(i).getClassNo().equalsIgnoreCase(dpaListComp.get(j).getClassNo())){
//								   dpaListComp.get(i).setDiffclassNo(true);
//							   }
//						   
//						   
//						    if(!baplieListComp.get(i).getTemp().contains(dpaListComp.get(j).getTemp())){
//							   dpaListComp.get(i).setDifftemp(true);
//						   }
//					   }
//				   }
//			   }
			    
				result = true;
			    ///////////////////////////////////////////////////////////////////////////////////////
	
			}  else {
				
				 bean.setMessage("Vessel or Voyage do not match between DPA and BAPLIE. Upload failed.");
				 result = false;
			}


		
			
			try {
				auditLogDao.auditLogForInsertList("", "F3705", "", "LIST");
			} catch (Exception e) {
				e.printStackTrace();
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		bean.setSuccess(result);
		return bean;
	}

	private static void writecomExcel(HSSFWorkbook myWorkBook, String path) {
		String l_str_file_out = path + "/DPABaplieCompfile.xls";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				if (fileOut != null)
					fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}

	private String checkNullValue(String value) {
		try {

			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			value = "";
			return value;

		}
		return value;
	}
	
	
	@Override
	public synchronized String uploadFile(MultipartFile file) throws CustomException, IOException, Exception {
		return redExcelData(file.getInputStream(), file.getOriginalFilename(), file);
	}

	public String redExcelData(InputStream fileobj, String fileName, MultipartFile file) throws Exception {

		ArrayList<SlotMessageFileUploadBean> slotList = new ArrayList<>();
		String alertMsg = "";
		String quantityAlert = "";
		SlotMessageFileUploadBean objFileUploadBean = new SlotMessageFileUploadBean();
		boolean check = true;
		String sContainersCount = null;
		String serviceCompany = null;

		try {
			String filePath = "";
			InputStream myxls = fileobj;
			String fileExtn = GetFileExtension(fileName);
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			Sheet sheet = null;

			if (fileExtn.equalsIgnoreCase("xlsx")) {
				wb_xssf = new XSSFWorkbook(myxls);
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileExtn.equalsIgnoreCase("xls")) {
				POIFSFileSystem fs = new POIFSFileSystem(myxls);
				wb_hssf = new HSSFWorkbook(fs);
				sheet = wb_hssf.getSheetAt(0);
			}

			Row row = sheet.getRow(0);

			if (row == null) {
				quantityAlert = "Vessel name is empty. Excel file cannot be uploaded.";
				check = false;

			} else {

				Cell vessel = row.getCell((short) 1);
				if (vessel == null) {
					quantityAlert = "Vessel name is empty. Excel file cannot be uploaded.";
					check = false;
				} else {
					if (objSlotMessageDAO.checkVessel(vessel.getStringCellValue().trim()) == 0) {
						quantityAlert += vessel.getStringCellValue() + " : Vessel is not available or wrong";
						check = false;
					} else {
						objFileUploadBean.setVessel(vessel.getStringCellValue().trim());
					}

				}
				if (objFileUploadBean.getVessel() == "") {
					quantityAlert = "Vessel name is empty. Excel file cannot be uploaded.";
					check = false;
				}
			}

			if (check) {
				Row row1 = sheet.getRow(1);
				if (row1 == null) {
					quantityAlert = "Voyage is empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell vessel = row.getCell((short) 1);
					Cell voyage = row1.getCell((short) 1);
					if (voyage == null) {
						quantityAlert = "Voyage is empty. Excel file cannot be uploaded.";
						check = false;

					} else {
						if (objSlotMessageDAO.checkVoyageVessel(vessel.getStringCellValue().trim(), voyage.getStringCellValue().trim()) == 0) {
							// quantityAlert += voyage.getStringCellValue() + "
							// : Voyage is not available or wrong ";
							quantityAlert += "Combination of vessel and voyage is not available ";
							check = false;
						} else {
							objFileUploadBean.setVoyage(voyage.getStringCellValue().trim());
							serviceCompany = commonUtilityDAO.getserviceBasedLocation(objFileUploadBean.getVoyage());
						}

					}
					if (objFileUploadBean.getVoyage() == "") {
						quantityAlert = "Voyage is empty. Excel file cannot be uploaded.";
						check = false;
					}
				}
			}
			if (check) {
				Row row1 = sheet.getRow(2);
				if (row1 == null) {
					quantityAlert = "Sailing date is empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell saildt = row1.getCell((short) 6);
					if (saildt == null) {
						quantityAlert = "Sailing date is empty. Excel file cannot be uploaded.";
						check = false;

					} else if (saildt.getCellType() == 0) {
						Date javaDate = DateUtil.getJavaDate(saildt.getNumericCellValue());
						// System.out.println(new
						// SimpleDateFormat("MM/dd/yyyy").format(javaDate));
						objFileUploadBean.setSailDate(new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(javaDate));

					} else if (saildt.getCellType() == 3 || saildt.getCellType() == 4 || saildt.getCellType() == 5) {
						quantityAlert = "Sailing date is empty. Excel file cannot be uploaded.";
						check = false;

					} else if (saildt.getCellType() == 1) {
						String sailDateStr = saildt.getStringCellValue();

					    if (sailDateStr == null || sailDateStr.trim().isEmpty()) {
					        quantityAlert = "Sailing date is empty. Excel file cannot be uploaded.";
					        check = false;
					    } else {
					        objFileUploadBean.setSailDate(sailDateStr.trim());
					    }

					}

				}
			}
			List<SlotMessageBean> mloPortSlotList = new ArrayList<>();
			mloPortSlotList = objSlotMessageDAO.getMloPortSlotList();
			List polList = objSlotMessageDAO.getPort(objFileUploadBean.getVoyage());

			if (check) {
				Row row2 = sheet.getRow(2);
				if (row2 == null) {
					quantityAlert = "Port name is empty. Excel file cannot be uploaded.";
					check = false;

				} else {
					Cell port = row2.getCell((short) 1);
					if (port == null) {
						quantityAlert = "Port name is empty. " + "Excel file cannot be uploaded.";
						check = false;
					} else {

						if (objSlotMessageDAO.checkPort(port.getStringCellValue().trim()) == 0) {
							quantityAlert += port.getStringCellValue() + " : Port code are not available or wrong ";
							check = false;
						} else {
							objFileUploadBean.setPort(port.getStringCellValue().trim());

							if (!polList.contains(port.getStringCellValue().trim())) {
								quantityAlert += port.getStringCellValue() + " : Port Not present in voyage or system . " + "Excel file cannot be uploaded.";
								check = false;
							}
						}
					}
					if (objFileUploadBean.getPort() == "") {
						quantityAlert = "Port name is empty. " + "Excel file cannot be uploaded.";
						check = false;
					}
				}
			}
			filePath = objFileUploadBean.getVoyage() + "_" + objFileUploadBean.getPort();
			List<String> containerNoList = new ArrayList<>();
			List<String> containerNoCheck = new ArrayList<>();
			if (check) {
				boolean flag = true;
				int i = 5;
				loop1: while (flag) {

					Row rowNext = sheet.getRow(i);

					if (rowNext == null) {
						flag = false;
						// System.out.println("containerNo111=");
					} else if ((rowNext.getCell((short) 1) == null || rowNext.getCell((short) 1).getCellType() == 3)
							&& (rowNext.getCell((short) 3) == null || rowNext.getCell((short) 3).getCellType() == 3)
							&& (rowNext.getCell((short) 4) == null || rowNext.getCell((short) 4).getCellType() == 3)
							&& (rowNext.getCell((short) 6) == null || rowNext.getCell((short) 6).getCellType() == 3)
							&& (rowNext.getCell((short) 14) == null || rowNext.getCell((short) 14).getCellType() == 3)) {

						break loop1;

					} else {
						SlotMessageFileUploadBean objFileUploadBean2 = new SlotMessageFileUploadBean();

						Cell stowage = rowNext.getCell((short) 0); // 2cell
						// System.out.println("stowage.getCellType()=" +
						// stowage.getCellType());
						if (stowage == null || stowage.getCellType() == 3) {
							objFileUploadBean2.setStowage(0);
						} else if (stowage.getCellType() == 0) {
							objFileUploadBean2.setStowage((long) stowage.getNumericCellValue());

						} else if (stowage.getCellType() == 1) {

							try {
								objFileUploadBean2.setStowage(Double.parseDouble(stowage.getStringCellValue()));
							} catch (Exception e) {
								quantityAlert = "Stowage should be in numeric. " + "Excel file cannot be uploaded";
								break loop1;
							}

						} else if (stowage.getCellType() == 4 || stowage.getCellType() == 5) {
							objFileUploadBean2.setStowage(0);

						} else {
							quantityAlert = "Stowage should be in numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell containerNo = rowNext.getCell((short) 1);

						if (containerNo == null) {
							objFileUploadBean2.setContainerNo("");
							quantityAlert = "Container No should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (containerNo.getCellType() == 0) {
							objFileUploadBean2.setContainerNo(String.valueOf(containerNo.getNumericCellValue()));

						} else if (containerNo.getCellType() == 3 || containerNo.getCellType() == 4 || containerNo.getCellType() == 5) {
							objFileUploadBean2.setContainerNo("0");
							quantityAlert = "Container No should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;

							// New One-Duplicate Container Number Not Allowed.

						} else if (containerNo.getCellType() == 1) {

							boolean ans = containerNoCheck.contains(containerNo.getStringCellValue().trim());

							if (!ans) {
								containerNoCheck.add(containerNo.getStringCellValue().trim());
								objFileUploadBean2.setContainerNo(containerNo.getStringCellValue().trim());
							} else {
								quantityAlert = "Container No should Not be Duplicate. " + "Excel file cannot be uploaded";
								break loop1;
							}

							// New One-Duplicate Container Number Not Allowed.

						} else if (objFileUploadBean2.getContainerNo().equalsIgnoreCase("")) {
							quantityAlert = "Container No should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Container No should be in Alpha numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell size = rowNext.getCell((short) 2);
						if (size == null) {
							objFileUploadBean2.setSize("0");
							quantityAlert = "Size should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (size.getCellType() == 0) {
							objFileUploadBean2.setSize(String.valueOf((int) (size.getNumericCellValue())));

							if (!("20".equals(objFileUploadBean2.getSize())) && !("40".equals(objFileUploadBean2.getSize())) && !("45".equals(objFileUploadBean2.getSize()))) {
								quantityAlert = "Size should be in  20/40/45. " + "Excel file cannot be uploaded";
								break loop1;
							}

						} else if (size.getCellType() == 1) {
							objFileUploadBean2.setSize((size.getStringCellValue().trim()));
							if (!("20".equals(objFileUploadBean2.getSize())) && !("40".equals(objFileUploadBean2.getSize())) && !("45".equals(objFileUploadBean2.getSize()))) {
								quantityAlert = "Size should be in  20/40/45. " + "Excel file cannot be uploaded";
								break loop1;
							}

						} else if (size.getCellType() == 3 || size.getCellType() == 4 || size.getCellType() == 5) {
							objFileUploadBean2.setSize("0");
							quantityAlert = "Size should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;

						} else if (objFileUploadBean2.getSize().equalsIgnoreCase("")) {
							quantityAlert = "Size should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Size should be in  numeric." + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell pol = rowNext.getCell((short) 3);
						if (pol == null) {
							objFileUploadBean2.setPol("");
							quantityAlert = "POL should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (pol.getCellType() == 1) {
							if (objSlotMessageDAO.checkPort(pol.getStringCellValue().trim()) == 0) {
								quantityAlert = pol.getStringCellValue() + " : POL Port code are not available or wrong ";
								break loop1;
							} else {
								objFileUploadBean2.setPol(pol.getStringCellValue().trim());

								if (!polList.contains(pol.getStringCellValue().trim())) {
									quantityAlert += pol.getStringCellValue() + " : POL Not present in voyage or system . " + "Excel file cannot be uploaded.";
									break loop1;
								}
							}
						} else if (pol.getCellType() == 3 || pol.getCellType() == 4 || pol.getCellType() == 5) {
							objFileUploadBean2.setPod("");
							quantityAlert = "POL should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (objFileUploadBean2.getPol().equalsIgnoreCase("")) {
							quantityAlert = "POL should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "POL should be in  Alpha code. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell pod = rowNext.getCell((short) 4);
						if (pod == null) {
							objFileUploadBean2.setPod("");
							quantityAlert = "POD should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (pod.getCellType() == 1) {

							if (objSlotMessageDAO.checkPort(pod.getStringCellValue().trim()) == 0) {
								quantityAlert = pod.getStringCellValue() + " : POD Port code are not available or wrong ";
								break loop1;
							} else {
								objFileUploadBean2.setPod(pod.getStringCellValue().trim());

								if (!polList.contains(pod.getStringCellValue().trim())) {
									quantityAlert += pod.getStringCellValue() + " : POD Not present in voyage or system . " + "Excel file cannot be uploaded.";
									break loop1;
								}
							}
						} else if (pod.getCellType() == 3 || pod.getCellType() == 4 || pod.getCellType() == 5) {
							objFileUploadBean2.setPod("");
							quantityAlert = "POD should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (objFileUploadBean2.getPod().equalsIgnoreCase("")) {
							quantityAlert = "POD should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "POD should be in  Alpha code. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell weight = rowNext.getCell((short) 5);
						if (weight == null) {
							objFileUploadBean2.setWeight(0);

						} else if (weight.getCellType() == 0) {

							objFileUploadBean2.setWeight(weight.getNumericCellValue());

						} else if (weight.getCellType() == 3 || weight.getCellType() == 4 || weight.getCellType() == 5) {
							objFileUploadBean2.setWeight(0);

						} else if (weight.getCellType() == 1) {
							try {
								objFileUploadBean2.setWeight(Double.parseDouble(weight.getStringCellValue()));
							} catch (Exception e) {
								quantityAlert = "Weight should be in numeric. " + "Excel file cannot be uploaded";
								break loop1;
							}

						} else {
							quantityAlert = "Weight should be in numeric. " + "Excel file cannot be uploaded";
							break loop1;

						}

						if (CommonExcelUtils.checkEmptyString(serviceCompany).equals("C0003")) {
							String weightResul = Double.toString(objFileUploadBean2.getWeight());
							int beforedecimal = weightResul.indexOf(".");
							if (beforedecimal > 2) {
								quantityAlert = "Weight should be in metric Tons(MT). " + "Excel file cannot be uploaded";
								break loop1;
							}
						}

						HashMap<String, String> mloMap = new HashMap<>();
						mloMap = bookingRequestDAO.getCustomer();

						Cell mlo = rowNext.getCell((short) 6);
						if (mlo == null) {
							objFileUploadBean2.setMlo("");
							quantityAlert = "MLO should Not be in Empty. " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (mlo.getCellType() == 1) {
							// objFileUploadBean2.setMlo(mlo.getStringCellValue().trim());
							String mloshrt = mlo.getStringCellValue().trim();
							System.out.println("mlo+++++++++++++++" + mlo);
							if (checkNullValue(mloMap.get(mloshrt)).isEmpty()) {
								quantityAlert = "MLO - " + mloshrt + " not in system";
								break loop1;
							} else {
								objFileUploadBean2.setMlo(mloshrt);
							}
						} else if (mlo.getCellType() == 3 || mlo.getCellType() == 4 || mlo.getCellType() == 5) {
							quantityAlert = "MLO should Not be in Empty. " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (objFileUploadBean2.getMlo().equalsIgnoreCase("")) {
							quantityAlert = "MLO should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "MLO should be in Alpha code. " + "Excel file cannot be uploaded";
							break loop1;

						}

						Cell contr_type = rowNext.getCell((short) 7);
						// System.out.println("Container type=" +
						// contr_type.getCellType() + "=" +
						// contr_type.getStringCellValue());
						if (contr_type == null) {
							objFileUploadBean2.setContainerType("");
							quantityAlert = "Container Type should Not be in empty. " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (contr_type.getCellType() == 0) {
							objFileUploadBean2.setContainerType(String.valueOf(contr_type.getNumericCellValue()));

						} else if (contr_type.getCellType() == 1) {
							if (contr_type.getStringCellValue() != null && !contr_type.getStringCellValue().trim().isEmpty()) {
								if (contr_type.getStringCellValue().trim().equalsIgnoreCase("FULL") || contr_type.getStringCellValue().trim().equalsIgnoreCase("MT")) {
									objFileUploadBean2.setContainerType(contr_type.getStringCellValue().trim().toUpperCase());
								} else {
									quantityAlert = contr_type.getStringCellValue() + ": Container Type should be in (FULL,MT). " + "Excel file cannot be uploaded.";
									break loop1;
								}
							} else {
								quantityAlert = "Container Type should Not be in empty. " + "Excel file cannot be uploaded.";
								break loop1;
							}
						} else if (contr_type.getCellType() == 3 || contr_type.getCellType() == 4 || contr_type.getCellType() == 5) {
							objFileUploadBean2.setContainerType("");
							quantityAlert = "Container Type should Not be in Empty" + "Excel file cannot be uploaded.";
							break loop1;
						} else if (objFileUploadBean2.getContainerType().equalsIgnoreCase("")) {
							quantityAlert = "Container Type should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "ContainerType should be in Alpha code. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell clas = rowNext.getCell((short) 8);
						if (clas == null)
							objFileUploadBean2.setClas("");
						else if (clas.getCellType() == 0) {
							objFileUploadBean2.setClas(String.valueOf(clas.getNumericCellValue()));

						} else if (clas.getCellType() == 1) {
							objFileUploadBean2.setClas(clas.getStringCellValue().trim());
						} else if (clas.getCellType() == 3 || clas.getCellType() == 4 || clas.getCellType() == 5) {
							objFileUploadBean2.setClas("");

						} else {
							quantityAlert = "Class should be in Numeric. " + "Excel file cannot be uploaded";
							break loop1;

						}

						Cell setting = rowNext.getCell((short) 9);
						if (setting == null)
							objFileUploadBean2.setSetting("");
						else if (setting.getCellType() == 0) {
							objFileUploadBean2.setSetting(String.valueOf(setting.getNumericCellValue()));

						} else if (setting.getCellType() == 1) {
							objFileUploadBean2.setSetting(setting.getStringCellValue().trim());
						} else if (setting.getCellType() == 3 || setting.getCellType() == 4 || setting.getCellType() == 5) {
							objFileUploadBean2.setSetting("");

						} else {
							quantityAlert = "Set Temp should be in Alpha Numeric. " + "Excel file cannot be uploaded";
							break loop1;

						}

						Cell slotloss = rowNext.getCell((short) 10);
						if (slotloss == null)
							objFileUploadBean2.setSlotloss("");
						else if (slotloss.getCellType() == 0) {
							if (slotloss.getNumericCellValue() == 0 || slotloss.getNumericCellValue() == 0.0) {
								objFileUploadBean2.setSlotloss("");
							} else {
								objFileUploadBean2.setSlotloss(String.valueOf(slotloss.getNumericCellValue()));
							}
						} else if (slotloss.getCellType() == 1) {
//							if (String.valueOf(slotloss.getNumericCellValue()).equals("0") || String.valueOf(slotloss.getStringCellValue().trim()).contains("0.0")) {
							if (String.valueOf(slotloss.getStringCellValue().trim()).contains("0.0")) {
								objFileUploadBean2.setSlotloss("");
							} else {
								objFileUploadBean2.setSlotloss(slotloss.getStringCellValue().trim());
							}
						} else if (slotloss.getCellType() == 3 || slotloss.getCellType() == 4 || slotloss.getCellType() == 5) {
							objFileUploadBean2.setSlotloss("");

						} else {
							quantityAlert = "SlotLoss should be in Numeric. " + "Excel file cannot be uploaded";
							break loop1;

						}

						Cell fpod = rowNext.getCell((short) 11);
						if (fpod == null) {
							objFileUploadBean2.setFpod("");
							quantityAlert = "FPOD should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (fpod.getCellType() == 1) {

							if (objSlotMessageDAO.checkPort(fpod.getStringCellValue().trim()) == 0) {
								quantityAlert = fpod.getStringCellValue() + " : FPOD Port code are not available or wrong ";
								break loop1;
							} else {
								objFileUploadBean2.setFpod(fpod.getStringCellValue().trim());
							}
						} else if (fpod.getCellType() == 3 || fpod.getCellType() == 4 || fpod.getCellType() == 5) {
							objFileUploadBean2.setFpod("");
							quantityAlert = "FPOD should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (objFileUploadBean2.getFpod().trim().equalsIgnoreCase("")) {
							quantityAlert = "FPOD should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "FPOD should be in  Alpha code. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell remarks = rowNext.getCell((short) 12);

						if (remarks == null || remarks.getCellType() == 3)
							objFileUploadBean2.setRemarks("-");
						else if (remarks.getCellType() == 0) {
							objFileUploadBean2.setRemarks(String.valueOf(remarks.getNumericCellValue()));

						} else if (remarks.getCellType() == 1) {
							objFileUploadBean2.setRemarks(remarks.getStringCellValue().trim());
						} else {
							quantityAlert = "Remarks should be in Alpha Numeric. " + "Excel file cannot be uploaded";
							break loop1;

						}

						Cell Polseq = rowNext.getCell((short) 13);
						if (Polseq == null || Polseq.getCellType() == 3) {
							quantityAlert = "Pol seq should not be empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (Polseq.getCellType() == 0) {
							if (Polseq.getNumericCellValue() > 0) {
								objFileUploadBean2.setPolSeqNo(String.valueOf((int) Polseq.getNumericCellValue()));
								if ((objSlotMessageDAO.checkPortSeq(objFileUploadBean2.getPol(), (int) Polseq.getNumericCellValue(), objFileUploadBean.getVoyage())) == 0) {
									quantityAlert = "Invalid Pol seq  " + "Excel file cannot be uploaded";
									break loop1;
								}
							} else {
								quantityAlert = "Pol Seq should Not be in Empty or Zero. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} else if (Polseq.getCellType() == 1) {
							int polSeq = 0;
							try {
								polSeq = Integer.parseInt(Polseq.getStringCellValue());
							} catch (Exception e) {
								quantityAlert = "Pol seq should be Numeric. " + "Excel file cannot be uploaded";
								break loop1;
							}
							if (polSeq > 0) {
								objFileUploadBean2.setPolSeqNo(String.valueOf(polSeq));
								if ((objSlotMessageDAO.checkPortSeq(objFileUploadBean2.getPol(), polSeq, objFileUploadBean.getVoyage())) == 0) {
									quantityAlert = "Invalid Pol seq  " + "Excel file cannot be uploaded";
									break loop1;
								}
							} else {
								quantityAlert = "Pol Seq should Not be in Empty or Zero. " + "Excel file cannot be uploaded";
								break loop1;
							}
						} else if (objFileUploadBean2.getPolSeqNo().equalsIgnoreCase("")) {
							quantityAlert = "Pol Seq should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Pol seq should be Numeric. " + "Excel file cannot be uploaded";
							break loop1;
						}

						/*
						 * Container no. validation
						 */

						if (i == 5) {
							containerNoList = objSlotMessageDAO.getContainerNoList(objFileUploadBean.getVoyage(), objFileUploadBean2.getPol(),
									Integer.parseInt(objFileUploadBean2.getPolSeqNo()));

							System.out.println("Container no list size: " + containerNoList.size());
						}

						if (containerNoList.contains(objFileUploadBean2.getContainerNo().trim())) {
							quantityAlert = "Row:" + (rowNext.getRowNum() + 1) + " Container No.: " + objFileUploadBean2.getContainerNo() + " already uploaded for Voyage: "
									+ objFileUploadBean.getVoyage() + ", POL : " + objFileUploadBean2.getPol() + " and POL Seq : " + objFileUploadBean2.getPolSeqNo()
									+ ". Excel file cannot be uploaded.";
							break loop1;
						}

						Cell slot = rowNext.getCell((short) 14);
						if (slot == null || slot.getCellType() == 3) {
							// objFileUploadBean2.setSlot("");
							quantityAlert = "Slot should Not be in Empty. " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (slot.getCellType() == 1) {

							if (objSlotMessageDAO.checkSlot(slot.getStringCellValue().trim()) == 0) {
								quantityAlert = slot.getStringCellValue() + " : Slot is not available or wrong ";
								break loop1;
							} else {
								objFileUploadBean2.setSlot(slot.getStringCellValue().trim());
							}

						} else if (slot.getCellType() == 4 || slot.getCellType() == 5) {
							quantityAlert = "Slot should Not be in Empty. " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (objFileUploadBean2.getSlot().trim().equalsIgnoreCase("")) {
							quantityAlert = "Slot should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Slot should be Alpha code. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell subSlot = rowNext.getCell((short) 15);
						if (subSlot == null || subSlot.getCellType() == 3) {
							quantityAlert = "Sub Slot should Not be in Empty. " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (subSlot.getCellType() == 1) {
							if (objSlotMessageDAO.checkSubSlot(subSlot.getStringCellValue().trim()) == 0) {
								quantityAlert = subSlot.getStringCellValue() + " : Sub Slot is not available or wrong ";
								break loop1;
							} else {
								objFileUploadBean2.setSubSlot(subSlot.getStringCellValue().trim());
							}

						} else if (slot.getCellType() == 4 || slot.getCellType() == 5) {
							quantityAlert = "Sub Slot should Not be in Empty. " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (objFileUploadBean2.getSlot().trim().equalsIgnoreCase("")) {
							quantityAlert = "Sub Slot should Not be in Empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "Sub Slot should be Alpha code. " + "Excel file cannot be uploaded";
							break loop1;
						}
						Cell stack = rowNext.getCell((short) 16);
						if (stack == null || stack.getCellType() == 3) {

							if (pol.getStringCellValue().trim().contains("JEA")) {
								quantityAlert = "Stack Name should not be empty. " + "Excel file cannot be uploaded";
								break loop1;
							} else {
								objFileUploadBean2.setStack(null);
							}
						} else if (stack.getCellType() == 1) {
							if (stack.getStringCellValue().trim().equals("")) {
								objFileUploadBean2.setStack(null);
							} else {
								objFileUploadBean2.setStack((stack.getStringCellValue()).trim().toUpperCase());
							}
						} else {
							quantityAlert = "Stack should be Alpha code. " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell vgm = rowNext.getCell((short) 17);
						if (vgm == null) {
							quantityAlert = "VGM should not be empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else if (vgm.getCellType() == 0) {
							objFileUploadBean2.setVgm(String.valueOf(vgm.getNumericCellValue()));

						} else if (vgm.getCellType() == 1) {
							objFileUploadBean2.setVgm(vgm.getStringCellValue().trim());
						} else if (vgm.getCellType() == 3 || vgm.getCellType() == 4 || vgm.getCellType() == 5) {
							quantityAlert = "VGM should not be empty. " + "Excel file cannot be uploaded";
							break loop1;
						} else {
							quantityAlert = "VGM value is wrong.  " + "Excel file cannot be uploaded";
							break loop1;

						}

						Cell signingParty = rowNext.getCell((short) 18);
						if (signingParty == null) {
							objFileUploadBean2.setSigningParty(null);
						} else if (signingParty.getCellType() == 0) {
							objFileUploadBean2.setSigningParty(String.valueOf(signingParty.getNumericCellValue()));

						} else if (signingParty.getCellType() == 1) {
							objFileUploadBean2.setSigningParty(signingParty.getStringCellValue().trim());
						} else if (signingParty.getCellType() == 3 || signingParty.getCellType() == 4 || signingParty.getCellType() == 5) {
							objFileUploadBean2.setSigningParty(null);
						} else {
							quantityAlert = "Signing party value is wrong.  " + "Excel file cannot be uploaded";
							break loop1;
						}

						Cell weightMethod = rowNext.getCell((short) 19);
						if (weightMethod == null) {
							objFileUploadBean2.setWeightMethod(null);
						} else if (weightMethod.getCellType() == 0) {
							objFileUploadBean2.setWeightMethod(String.valueOf(weightMethod.getNumericCellValue()));

						} else if (weightMethod.getCellType() == 1) {
							objFileUploadBean2.setWeightMethod(weightMethod.getStringCellValue().trim());
						} else if (weightMethod.getCellType() == 3 || weightMethod.getCellType() == 4 || weightMethod.getCellType() == 5) {
							objFileUploadBean2.setWeightMethod(null);
						} else {
							quantityAlert = "Weight Method value is wrong.  " + "Excel file cannot be uploaded";
							break loop1;

						}

						Cell refNo = rowNext.getCell((short) 20);
						if (refNo == null) {
							objFileUploadBean2.setRefNumber(null);
						} else if (refNo.getCellType() == 0) {
							objFileUploadBean2.setRefNumber(String.valueOf(refNo.getNumericCellValue()));

						} else if (refNo.getCellType() == 1) {
							objFileUploadBean2.setRefNumber(refNo.getStringCellValue().trim());
						} else if (refNo.getCellType() == 3 || refNo.getCellType() == 4 || refNo.getCellType() == 5) {
							objFileUploadBean2.setRefNumber(null);
						} else {
							quantityAlert = "Ref. Number value is wrong.  " + "Excel file cannot be uploaded";
							break loop1;

						}

						Cell shipmentterms = rowNext.getCell((short) 21);
						if (shipmentterms == null) {
							objFileUploadBean2.setRefNumber(null);
						} else if (shipmentterms.getCellType() == 0) {
							objFileUploadBean2.setShipmentterm(String.valueOf(shipmentterms.getNumericCellValue()));

						} else if (shipmentterms.getCellType() == 1) {
							objFileUploadBean2.setShipmentterm(shipmentterms.getStringCellValue().trim());
						} else if (shipmentterms.getCellType() == 3 || shipmentterms.getCellType() == 4 || shipmentterms.getCellType() == 5) {
							objFileUploadBean2.setShipmentterm(null);
						}

						if (CommonUtil.returnEmptyForNull(objFileUploadBean2.getStack()).equalsIgnoreCase("VERESK")
								&& CommonUtil.returnEmptyForNull(objFileUploadBean2.getShipmentterm()).isEmpty()
								&& CommonUtil.returnEmptyForNull(objFileUploadBean2.getSlot()).equals("MARSALINER")) {
							quantityAlert = "Row:" + (rowNext.getRowNum() + 1) + " Please add shipment terms Ex:TBL,CYFO etc.";

							break loop1;
						}


						Cell unNo = rowNext.getCell((short) 22);
						if (unNo == null) {
							objFileUploadBean2.setUnNo(null);
						} else if (unNo.getCellType() == 0) {
							objFileUploadBean2.setUnNo(String.valueOf(unNo.getNumericCellValue()));

						} else if (unNo.getCellType() == 1) {
							objFileUploadBean2.setUnNo(unNo.getStringCellValue().trim());
						} else if (unNo.getCellType() == 3 || unNo.getCellType() == 4 || unNo.getCellType() == 5) {
							objFileUploadBean2.setUnNo(null);
						} else {
							quantityAlert = "UN No value is wrong.  " + "Excel file cannot be uploaded";
							break loop1;
						}
						
						if (objFileUploadBean2.getStack() != null && !objFileUploadBean2.getStack().isEmpty() && objFileUploadBean2.getStack().equalsIgnoreCase("VERESK")
								&& (CommonUtil.returnEmptyForNull(objFileUploadBean2.getShipmentterm()).toUpperCase().equals("CYFO")
										|| CommonUtil.returnEmptyForNull(objFileUploadBean2.getShipmentterm()).toUpperCase().equals("TBL"))) {
							List<String> transContNoList = new ArrayList<>();
							transContNoList = objSlotMessageDAO.getTransContainerNoList(objFileUploadBean.getVoyage(), objFileUploadBean2.getPol(), objFileUploadBean2.getFpod(),
									objFileUploadBean2.getMlo());
							if (transContNoList != null && transContNoList.size() > 0) {
								if (!transContNoList.contains(objFileUploadBean2.getContainerNo().trim())) {
									quantityAlert = "Row:" + (rowNext.getRowNum() + 1) + " Container No.: " + objFileUploadBean2.getContainerNo()
											+ "  Not available in T/s Discharge Load. Excel file cannot be uploaded.";
									break loop1;
								}

							}
						}
						/*
						 * boolean isCustomerSlotExist = false; for
						 * (SlotMessageBean objSlotMessageBean :
						 * mloPortSlotList) { if (!isCustomerSlotExist) { if
						 * (objSlotMessageBean
						 * .getMloIsoCode().equals(objFileUploadBean2.getMlo()))
						 * { if (objSlotMessageBean.getPortIsoCode().equals(
						 * objFileUploadBean2.getPol())) { if
						 * (objSlotMessageBean
						 * .getSlot().equals(objFileUploadBean2.getSlot())) {
						 * isCustomerSlotExist = true;
						 * 
						 * } } } }
						 * 
						 * } if (isCustomerSlotExist) {
						 * slotList.add(objFileUploadBean2); } else {
						 * quantityAlert =
						 * "Customer Slot mapping not present in system for " +
						 * objFileUploadBean2.getMlo() + " - " +
						 * objFileUploadBean2.getPol() + " - " +
						 * objFileUploadBean2.getSlot() +
						 * " .Excel cannot be Uploaded"; break loop1; }
						 */

						slotList.add(objFileUploadBean2);
					}
					i++;
					sContainersCount = Integer.toString(i - 5);
				}
				if (quantityAlert == null || "".equals(quantityAlert)) {
					fileWrite(file, filePath, fileExtn);
					alertMsg = "SUCCESS"; 
				} else {
					alertMsg = quantityAlert;
				}
			} else {
				alertMsg = quantityAlert;
			}

		} catch (Exception e) {
			e.printStackTrace();
			throw e;
		}

		return alertMsg;
	}

	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}
	
	
	private String fileWrite(MultipartFile file, String filePathStr, String fileExt) {
		String fileName = "";
		FileOutputStream out = null;
		try {
			String contentType = file.getContentType();
			fileName = file.getOriginalFilename();
			int fileSize = (int) file.getSize();
			byte[] fileData = file.getBytes();

			String dateTime = new SimpleDateFormat("dd-MM-yyyy HHmmss").format(Calendar.getInstance().getTime());

			String filePath = ConfigurationProps.slotMessageFilesPath;
			fileName = filePath + "/SlotMessage_" + filePathStr + "_" + dateTime + "." + fileExt;
			File f = new File(fileName);

			if (f.exists()) {
				System.out.println("File existed");
				Random rand = new Random();
				int randNo = rand.nextInt(50);
				fileName = filePath + "/SlotMessage_" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;

			} else {
				System.out.println("File not found!");
			}
			out = new FileOutputStream(fileName, false);
			out.write(fileData);

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (out != null) {
				try {
					out.close();
				} catch (IOException ioe) {
					ioe.printStackTrace();
				}
			}
		}

		return fileName;
	}


}
