package com.feedertech.salesmktg.vesselCharter;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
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
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;


@Service
public class VesselCharterServiceImpl implements VesselCharterService{

	
	@Autowired
	VesselCharterDAO vesselcharterdao;

	@Override
	public VesselCharterResultBean chartersave(VesselCharterBean charterbean) throws CustomException {
		
		return vesselcharterdao.chartersave(charterbean);
	}

	@Override
	public List<VesselCharterBean> getList(int limit, int offset)throws CustomException {
		
		return vesselcharterdao.getList(limit,offset);
	}

	@Override
	public VesselCharterBean edit(String charterid) throws CustomException{
		
		return vesselcharterdao.edit(charterid);
	}

	@Override
	public VesselCharterResultBean update(VesselCharterBean charterbean)throws CustomException {
		
		return vesselcharterdao.update(charterbean);
	}

	@Override
	public boolean delete(String charterid)throws CustomException {
		
		return vesselcharterdao.delete(charterid);
	}

	@Override
	public synchronized String uploadFile(MultipartFile file) throws CustomException, IOException, Exception {
		return redExcelData(file.getInputStream(), file.getOriginalFilename(), file);
	}

	@SuppressWarnings("unused")
	private String redExcelData(InputStream fileobj, String fileName, MultipartFile file) {
		ArrayList<VesselCharterBean> chartbean = new ArrayList<>();

		String alertMsg = "";
		String quantityAlert = "";

		boolean check = true;
		String sContainersCount = null;
		String serviceCompany = null;
		int countcheck = 0;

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
			boolean flag = true;
			int i = 2;

			loop1: while (flag) {
				VesselCharterBean objFileUploadBean = new VesselCharterBean();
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
				}

				else {

					if (rowNext == null) {
						quantityAlert = "Vessel name is empty. Excel file cannot be uploaded.";
						check = false;
						break loop1;

					} else {

						Cell vessel = rowNext.getCell((short) 0);
						if (vessel == null) {
							quantityAlert = "Vessel name is empty. Excel file cannot be uploaded.";
							check = false;
							break loop1;
						} else {
							if (vesselcharterdao.checkVessel(vessel.getStringCellValue().trim().toUpperCase()) == 0) {
								quantityAlert += vessel.getStringCellValue() + " : Vessel is not available or wrong";
								check = false;

							} else {
								objFileUploadBean.setVesselCode(vessel.getStringCellValue().trim().toUpperCase());
							}

						}

					}

					if (check) {

						if (rowNext == null) {
							quantityAlert = "Valid From Date is empty. Excel file cannot be uploaded.";
							check = false;

						} else {

							Cell validfrom = rowNext.getCell((short) 1);
							if (validfrom == null) {
								quantityAlert = "Valid From Date is empty. Excel file cannot be uploaded.";
								check = false;
								break loop1;
							} else if (validfrom.getCellType() == 0) {

								Date javaDate = (validfrom.getDateCellValue());
								objFileUploadBean.setCharterfromdate(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));

							} else if (validfrom.getCellType() == 1) {
								try {
									objFileUploadBean.setCharterfromdate(validfrom.getStringCellValue().trim());
								} catch (Exception e) {
									quantityAlert = "Valid From date is empty or wrong. Excel file cannot be uploaded.";
									check = false;
									break loop1;
								}

							}

						}
					}
					if (check) {

						if (rowNext == null) {
							quantityAlert = "Valid till Date is empty. Excel file cannot be uploaded.";
							check = false;

						} else {

							Cell tilldt = rowNext.getCell((short) 2);
							if (tilldt == null) {
								quantityAlert = "Valid till Date  is empty. Excel file cannot be uploaded.";
								check = false;
								break loop1;
							} else if (tilldt.getCellType() == 0) {
								Date javaDate = (tilldt.getDateCellValue());

								objFileUploadBean.setChartertodate(new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(javaDate));

							} else if (tilldt.getCellType() == 1) {
								try {
									objFileUploadBean.setChartertodate(tilldt.getStringCellValue().trim());
								} catch (Exception e) {
									quantityAlert = "Valid till is empty or wrong. Excel file cannot be uploaded.";
									check = false;
									break loop1;
								}

							}

						}
					}

					if (check) {

						if (rowNext == null) {
							quantityAlert = "AVG Charter Amount is empty. Excel file cannot be uploaded.";
							check = false;

						} else {

							Cell charteramt = rowNext.getCell((short) 3);
							if (charteramt == null) {
								quantityAlert = "Vessel name is empty. Excel file cannot be uploaded.";
								check = false;
								break loop1;
							} else if (charteramt.getCellType() == 0) {

								objFileUploadBean.setCharteramount(charteramt.getNumericCellValue());

							}

						}
					}

					chartbean.add(objFileUploadBean);
				}
				i++;
				sContainersCount = Integer.toString(i - 1);
				countcheck = vesselcharterdao.uploadFile(objFileUploadBean.getVesselCode(), objFileUploadBean.getCharterfromdate(), objFileUploadBean.getChartertodate());

				if (countcheck == 1) {
					break loop1;
				}

			}

			if (countcheck == 0) {
				if (quantityAlert == null || "".equals(quantityAlert)) {
					fileWrite(file, filePath, fileExtn);
					alertMsg = vesselcharterdao.savefile(chartbean, null);
					if (alertMsg.contains("uploaded successfully!")) {
					} else {
						alertMsg = alertMsg + quantityAlert;
					}
				} else {
					alertMsg = quantityAlert;
				}
			} else {
				for (int index = 0; index < chartbean.size(); index++) {
					alertMsg = chartbean.get(index).getVesselCode() + " - Vessel Code Alredy Mapped For this Charter From Date & To Date.Excel file cannot be uploaded";

				}

			}

		} catch (Exception e)

		{
			e.printStackTrace();
		}
		return alertMsg;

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

			String filePath = ConfigurationProps.uploadPath;
			fileName = filePath + "/Avg_Charter_Hire_Matrix_" + filePathStr + "_" + dateTime + "." + fileExt;
			File f = new File(fileName);

			if (f.exists()) {
				System.out.println("File existed");
				Random rand = new Random();
				int randNo = rand.nextInt(50);
				fileName = filePath + "/Avg_Charter_Hire_Matrix_" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;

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

	private String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}

	@Override
	public List<VesselCharterBean> getExceldetail(VesselCharterBean reffbean) {
		// TODO Auto-generated method stub
		return vesselcharterdao.getExceldetail(reffbean);
	}

	@Override
	public List<VesselCharterBean> viewReport(VesselCharterBean bean) {
		// TODO Auto-generated method stub
		return vesselcharterdao.viewReport(bean);
	}

	@Override
	public String portMemoUploadfile(MultipartFile file) {
		
		return vesselcharterdao.portMemoUploadfile(file);
		
	}
	
	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value;
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public boolean exportExcel(String exportFilesPath, VesselCharterBean vesselPerf) throws Exception {
	
		try {
			
			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Report");
 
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
			CellStyle style2 = wb.createCellStyle();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial Black");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
 			font2.setColor(HSSFColor.WHITE.index);
			font2.setUnderline(XSSFFont.U_SINGLE);
			font2.setFontHeight((short) 200);
			style2.setFont(font2);
			style2.setFillForegroundColor(HSSFColor.BLUE_GREY.index);
			style2.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			/*Row row = sheet1.createRow(0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("Quotation For Mlo's");*/
			setExcelMainHeader(sheet1, wb,style2);
			 
			getQuotationReportHeadings(sheet1, wb);

			Row Row = null;
			int rowIndx = 2;
			
			
			List<Map<String, Object>> rows = vesselcharterdao.generateExcel(vesselPerf);
			CellStyle cellStyle1 = wb.createCellStyle();
			cellStyle1.setBorderBottom((short) 1);
			cellStyle1.setBorderTop((short) 1);
			cellStyle1.setBorderRight((short) 1);
			cellStyle1.setBorderLeft((short) 1);
 
			CreationHelper createHelper = wb.getCreationHelper();
			short dateFormat = createHelper.createDataFormat().getFormat("dd/mm/yyyy");
			
			CellStyle cellStyle2 = wb.createCellStyle();
			cellStyle2.setBorderBottom((short) 1);
			cellStyle2.setBorderTop((short) 1);
			cellStyle2.setBorderRight((short) 1);
			cellStyle2.setBorderLeft((short) 1);
			cellStyle2.setWrapText(true);
			cellStyle2.setDataFormat(dateFormat);
			
			for (Map rowdb : rows) {
				int colIndx = 0;
				
				Row = sheet1.createRow(rowIndx);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("user_name"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("created_dt"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("port_iso"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("port_name"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("port_authority"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("terminal_mame"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("port_operator"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("stevedoring_comp"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mlw_meters"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("gravity_of_water"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("restrictions"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tidal_range"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bridge_name"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tugs_available"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("min_tugs_req"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bollard_tugs"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("avgBerth_delay"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("avgPilotage_time"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("restriction_to_pilot"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("berthing_side"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("no_of_berth"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("restrictions_on_nbr"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("between_each_bollards"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("certified_bollard"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("yard_area"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("reefer_plugs"))));
				cell.setCellStyle(cellStyle1);
				

				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("RTG"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("empty_container"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("reach_tacker"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fork_lifts"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("trailers"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("gate_cut_off"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("restrictions_on_LDT"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("discharge_directly"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("BB_or_OOG"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("current_window_charts"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("berth1"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("berth2"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("berth3"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("berthln1"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("berthln2"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("berthln3"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("depth1"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("depth2"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("depth3"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("pdwot1"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("pdwot2"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("pdwot3"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("pdwt1"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("pdwt2"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("pdwt3"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mbp1"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mbp2"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mbp3"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crane1"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crane2"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crane3"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cranetype1"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cranetype2"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cranetype3"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("orcrane1"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("orcrane2"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("orcrane3"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("airdlimit1"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("airdlimit2"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("airdlimit3"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("swlhook1"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("swlhook2"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("swlhook3"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("swl1"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("swl2"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("swl3"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("twin1"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("twin2"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("twin3"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tandem1"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tandem2"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tandem3"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lclg1"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lclg2"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lclg3"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cargo1"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cargo2"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cargo3"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("prod1"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("prod2"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("prod3"))));
				cell.setCellStyle(cellStyle1);
				 
				
				rowIndx++;
			}
				
			
			sheet1.setDefaultColumnWidth(20);
			String fileNme = "Port_memo";
			String fName = "/"+fileNme+".xlsx";
			String fileName = exportFilesPath + fName;

			FileOutputStream fileOut = new FileOutputStream(fileName);

			wb.write(fileOut);
			fileOut.close();
			
 			 
		} catch (DataAccessException e) {
			e.printStackTrace();
 		}  
		return true;

		
	}
	
	
	private void setExcelMainHeader(Sheet sheet1, Workbook wb, CellStyle style2) {
		Row row = sheet1.createRow( 0);
		sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 86));
		Cell cell = row.createCell( 0);
		cell.setCellValue("Container Terminal Information");
		cell.setCellStyle(style2);
		
	}

	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}

	private void getQuotationReportHeadings(Sheet sheet1, Workbook wb) {
		Row row1 = sheet1.createRow(1);
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String location=userDetails.getCompanyCode();
		
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(HSSFColor.YELLOW.index);
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		
		int index=0;

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("User Name");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Created Date");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Port Code");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Port Name");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Port Authority");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Terminal Name with facility code");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Port Operator");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Stevedoring companies if separate");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("River/Channel Water Depth(MLW- Meters)");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Specific Gravity of water at Berth");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Restrictions if any - LOA / Draft , Night navigation etc..");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Tidal range");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Bridge(s) Name and Air Draft Limitation(Meters)");

		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("No. of tugs available & Bollard pull");

		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Min. tugs required for pilotage");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Bollard pull of tugs");
		
	
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Average Berthing delays");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Average Pilotage time");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Any restriction to pilot embarking / disembarking time");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Berthing side ( Port /Stbd)");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("No. of Berths");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Any restrictions on nbr of tiers");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Distance Between Each Bollards");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Certified bollard capacity");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Yard Area (Acreage)");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Reefer plugs available at the terminal");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RTG");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Empty Container Handler");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Reach Stacker");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Fork Lifts");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Trailers");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Gate cut off time");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Restrictions on load/discharge/tranhshipment");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Specify which class can discharge directly at CT and direct delivery");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BB/OOG restrictions");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Current Window charts");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Berth No1");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Berth No2");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Berth No3");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Berth Length1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Berth Length2");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Berth Length3");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Depth1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Depth2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Depth3");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Permitted draft without tide1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Permitted draft without tide2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Permitted draft without tide3");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Permitted draft with tide1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Permitted draft with tide2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Permitted draft with tide3");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Max. beam permitted1");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Max. beam permitted2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Max. beam permitted3");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("No. of cranes available1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("No. of cranes available2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("No. of cranes available3");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Type of cranes1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Type of cranes2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Type of cranes3");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Outreach of cranes in mtrs & rows1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Outreach of cranes in mtrs & rows2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Outreach of cranes in mtrs & rows3");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Air draft limitation1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Air draft limitation2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Air draft limitation3");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("SWL under hook1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("SWL under hook2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("SWL under hook3");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("SWL under spreader1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("SWL under spreader2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("SWL under spreader3");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Twinlift available1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Twinlift available2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Twinlift available3");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Tandem lift available1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Tandem lift available2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Tandem lift available3");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Longitudinal clearance1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Longitudinal clearance2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Longitudinal clearance3");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Maximum cargo width1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Maximum cargo width2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Maximum cargo width3");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Productivity / Moves per hour per gantry1");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Productivity / Moves per hour per gantry2");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Productivity / Moves per hour per gantry3");
		 
	}
	 
	private void setHeading(Workbook wb, CellStyle cellStyle) {

		org.apache.poi.ss.usermodel.Font font = wb.createFont();
		
		font.setFontName("Arial");
		font.setBoldweight(org.apache.poi.ss.usermodel.Font.BOLDWEIGHT_BOLD);
		font.setFontHeightInPoints((short) 9);
		cellStyle.setAlignment(CellStyle.ALIGN_LEFT);
		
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

	@Override
	public List<VesselCharterBean> getPortMemolist(int limit, int offset) {
		return vesselcharterdao.getPortMemolist(limit,offset);
	}

	@Override
	public void excellexport(String filepath, String fileNme,VesselCharterBean reffbean) {

		try {
			// Create HSSFWork Book
			XSSFColor color_red = getXSSFColor("FF0000");
			XSSFColor color_blue = getXSSFColor("336699");
			XSSFWorkbook workbook = new XSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			mainHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);

			Font font = workbook.createFont();

			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);
			((XSSFFont) font).setColor(color_red);
			mainHeaderStyle.setFont(font);

			/**
			 * Style For Focus on SubHeader
			 */

			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.BLACK.index);
			font1.setFontHeightInPoints((short) 10);
			((XSSFFont) font1).setColor(color_blue);
			subHeaderStyle.setFont(font1);

			// Create a blank sheet
			XSSFSheet excelsheet = workbook.createSheet("CHARTER HIRE DETAILS");
			setExcelMainHeader(excelsheet, mainHeaderStyle);
			setExcelSubHeader(excelsheet, subHeaderStyle);
			setExcelRows(excelsheet, workbook, subHeaderStyle,reffbean);
			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "CHARTER_HIRE_DETAILS";
			}
			writeExcel(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	
	private void setExcelMainHeader(XSSFSheet excelsheet, XSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 15));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("CHARTER HIRE DETAILS");

	}
	
	private void setExcelSubHeader(XSSFSheet excelsheet, XSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 4);
			row.setHeight((short) 1000);
			subHeaderStyle.setWrapText(true);
			
			Cell cell0 = row.createCell(count++);
			cell0.setCellStyle(subHeaderStyle);
			cell0.setCellValue("Service");

			Cell cell11 = row.createCell(count++);
			cell11.setCellStyle(subHeaderStyle);
			cell11.setCellValue("Vessel");
			
			Cell cell1 = row.createCell(count++);
			cell1.setCellStyle(subHeaderStyle);
			cell1.setCellValue("Operator");
			
			Cell cell2 = row.createCell(count++);
			cell2.setCellStyle(subHeaderStyle);
			cell2.setCellValue("Nominal Capacity");
			
			Cell cell3 = row.createCell(count++);
			cell3.setCellStyle(subHeaderStyle);
			cell3.setCellValue("Effective Capacity @ 14 mt");
			
			Cell cell4 = row.createCell(count++);
			cell4.setCellStyle(subHeaderStyle);
			cell4.setCellValue("Daily C/Hire");
			
			Cell cell5 = row.createCell(count++);
			cell5.setCellStyle(subHeaderStyle);
			cell5.setCellValue("Revised Ch Hire");
			
			Cell cell6 = row.createCell(count++);
			cell6.setCellStyle(subHeaderStyle);
			cell6.setCellValue("On Hire DATE");
			
			Cell cell7 = row.createCell(count++);
			cell7.setCellStyle(subHeaderStyle);
			cell7.setCellValue("Bunker Consumption (Steaming / Idling)");
			
			Cell cell8 = row.createCell(count++);
			cell8.setCellStyle(subHeaderStyle);
			cell8.setCellValue("On Hire PORT");
			
			
			Cell cell9 = row.createCell(count++);
			cell9.setCellStyle(subHeaderStyle);
			cell9.setCellValue("Period in Months");
			
			
			Cell cell10 = row.createCell(count++);
			cell10.setCellStyle(subHeaderStyle);
			cell10.setCellValue("OFF Hire Date");
			
			
			Cell cell111 = row.createCell(count++);
			cell111.setCellStyle(subHeaderStyle);
			cell111.setCellValue("Notice to be issued (days)");
			
			Cell cell12 = row.createCell(count++);
			cell12.setCellStyle(subHeaderStyle);
			cell12.setCellValue("Off Hire PORT");
			
			Cell cell13 = row.createCell(count++);
			cell13.setCellStyle(subHeaderStyle);
			cell13.setCellValue("EWRI");

			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelRows(XSSFSheet excelsheet, XSSFWorkbook workbook, XSSFCellStyle subHeaderStyle, VesselCharterBean reffbean) {
		CustomMasterBean objBean = new CustomMasterBean();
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

			XSSFCellStyle merge_style = workbook.createCellStyle();
			Font fontmerge = workbook.createFont();
			fontmerge.setFontHeight((short) 200);
			fontmerge.setFontName("Arial");
			fontmerge.setColor(HSSFColor.BLACK.index);
			fontmerge.setBoldweight(Font.BOLDWEIGHT_NORMAL);
			fontmerge.setFontHeightInPoints((short) 10);
			my_style2.setVerticalAlignment(XSSFCellStyle.VERTICAL_TOP);
			merge_style.setFont(fontmerge);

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

			XSSFCellStyle my_style4 = workbook.createCellStyle();
			Font font5 = workbook.createFont();
			font5.setFontHeight((short) 200);
			font5.setFontName("Arial");
			font5.setColor(HSSFColor.BLACK.index);
			font5.setBoldweight(Font.BOLDWEIGHT_NORMAL);

			font5.setFontHeightInPoints((short) 10);
			my_style4.setFont(font5);
			my_style4.setWrapText(true);
			my_style4.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(XSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(XSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			my_style4.setFillBackgroundColor(IndexedColors.RED.getIndex());
			my_style4.setFillPattern(CellStyle.ALIGN_FILL);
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

			int rCount = 5;

			List<Map<String, Object>> objrow = vesselcharterdao.generateExcelExport(reffbean);
			for (Map rows : objrow) {

				Row row = excelsheet.createRow((short) rCount);
				int count = 0;
				Cell cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("sectorid"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("vesselCode"))));
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("vesseloptr"))));
				
				
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("nominalteus"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("vesselcapacity"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("charterAmount"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("revisehire"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("onhiredate"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("consumhideling"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("onhireportid"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("permonth"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("offhiredate"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("noticedays"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("offhiretoportid"))));
				
				cell = row.createCell(count++);
				cell.setCellStyle(my_style2);
				cell.setCellValue((String.valueOf(rows.get("ewriamount"))));
				
				
				rCount = rCount + 1;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("CHARTER_HIRE_DETAILS")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/CHARTER_HIRE_DETAILS.xlsx";
		}

		System.out.println("file name");
		System.out.println(fileName);
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(fileName);
			System.out.println(fileName);
			workbook.write(fileOut);
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
			} catch (Exception e) {
				e.printStackTrace();
			}

		}

	}

	@Override
	public boolean deletePortMemo(Integer portMemoId) {
		// TODO Auto-generated method stub
		return vesselcharterdao.deletePortMemo(portMemoId);
	}

	@Override
	public VesselCharterResultBean loadList(VesselCharterBean vesselcharterbean) throws Exception {
		// TODO Auto-generated method stub
		return vesselcharterdao.loadList(vesselcharterbean);
	}

	@Override
	public VesselCharterResultBean charterhiresave(VesselCharterBean charterbean) throws Exception {
		// TODO Auto-generated method stub
		return vesselcharterdao.charterhiresave(charterbean);
	}

	@Override
	public List<VesselCharterBean> getCharterDetaillist(int limit, int offset) {
		// TODO Auto-generated method stub
		return vesselcharterdao.getCharterDetaillist(limit, offset);
	}

	@Override
	public VesselCharterBean getEditCharterDetaillist(String charterid) throws Exception {
		// TODO Auto-generated method stub
		return vesselcharterdao.getEditCharterDetaillist(charterid);
	}

	@Override
	public VesselCharterResultBean UpdateCharterDetaillist(VesselCharterBean charterbean) throws Exception {
		// TODO Auto-generated method stub
		return vesselcharterdao.UpdateCharterDetaillist(charterbean);
	}

	@Override
	public boolean deleteCharterDetaillist(String charterid) throws Exception {
		// TODO Auto-generated method stub
		return vesselcharterdao.deleteCharterDetaillist(charterid);
	}

}
