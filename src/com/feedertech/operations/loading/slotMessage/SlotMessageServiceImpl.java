package com.feedertech.operations.loading.slotMessage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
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
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogService;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.model.SlotMessageDTO;
import com.feedertech.common.model.SlotMessageResultBean;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.bkgrequest.BookingRequestDAO;

@Service
public class SlotMessageServiceImpl implements SlotMessageService {

	@Autowired
	SlotMessageDAO objSlotMessageDAO;

	@Autowired
	CommonUtilityDAO commonUtilityDAO;

	@Autowired
	BookingRequestDAO bookingRequestDAO;

	@Autowired
	ExportLogService exportLogService;

	@Override
	public List<SlotMessageDTO> getSlotMessageList(int limit, int offset) throws Exception {
		return objSlotMessageDAO.getSlotMessageList(limit, offset);
	}

	@Override
	public List<SelectivityBean> getServiceList() throws Exception {
		return objSlotMessageDAO.getServiceList();
	}

	@Override
	public List<SelectivityBean> getmloList() throws Exception {
		return objSlotMessageDAO.getmloList();
	}

	@Override
	public List<SelectivityBean> getVesselList() throws Exception {
		return objSlotMessageDAO.getVesselList();
	}

	@Override
	public List<SelectivityBean> getVoyageList(String vesselCode) throws Exception {
		return objSlotMessageDAO.getVoyageList(vesselCode);
	}

	@Override
	public List<SelectivityBean> getPolList(String voyageId, boolean isAgent, String portList) throws Exception {
		return objSlotMessageDAO.getPolList(voyageId, isAgent, portList);
	}

	@Override
	public List<SelectivityBean> getpodList(String voyageId, boolean isAgent, String portList) throws Exception {
		return objSlotMessageDAO.getpodList(voyageId, isAgent, portList);
	}

	@Override
	public void excelExport(String path) {

		HSSFWorkbook workbook = new HSSFWorkbook();

		HSSFCellStyle style = workbook.createCellStyle();
		style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
		style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
		style.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
		style.setAlignment(style.ALIGN_CENTER);
		style.setFillForegroundColor(HSSFColor.YELLOW.index);
		style.setFillPattern(style.SOLID_FOREGROUND);
		Font font1 = workbook.createFont();
		font1.setFontHeight((short) 200);
		font1.setFontName("Arial");
		font1.setColor(HSSFColor.BLACK.index);
		font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
		font1.setFontHeightInPoints((short) 10);
		font1.setBoldweight((short) 25);
		style.setFont(font1);

		// Create a blank sheet
		HSSFSheet excelSheet = workbook.createSheet("SlotMessageList");

		// set header
		setExcelHeader(excelSheet, style);

		for (int i = 0; i < 15; i++) {
			excelSheet.autoSizeColumn(i);
		}

		writeExcel(workbook, path);
	}

	public void setExcelHeader(HSSFSheet excelSheet, HSSFCellStyle my_style1) {
		try {

			Row row1 = excelSheet.createRow((short) 0);
			row1.setHeight((short) 400);

			Cell cell1 = row1.createCell((short) 0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("SlotMsg DtlId");

			cell1 = row1.createCell((short) 1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("MLO");

			cell1 = row1.createCell((short) 2);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("MLO ISO Code");

			cell1 = row1.createCell((short) 3);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Container No");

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
			cell1.setCellValue("Size");

			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Type");

			cell1 = row1.createCell((short) 8);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Stowage");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private static void writeExcel(HSSFWorkbook myWorkBook, String path) {
		String filePath = path + "/slotMessageDtl.xls";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + filePath);
		try {
			fileOut = new FileOutputStream(filePath);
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
		try {
			FileInputStream fis = new FileInputStream(new File(filePath));
			HSSFWorkbook wb = new HSSFWorkbook(fis);
			/*
			 * HSSFSheet sheet = wb.getSheet("SlotMessageList"); String value =
			 * sheet.getRow(0).getCell((short) 0).getStringCellValue();
			 * System.out.println(value);
			 */
			HSSFSheet sheet = wb.getSheetAt(0);

			// Iterate through each rows from first sheet
			Iterator<Row> rowIterator = sheet.iterator();
			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();

				// For each row, iterate through each columns
				Iterator<Cell> cellIterator = row.cellIterator();
				while (cellIterator.hasNext()) {

					Cell cell = cellIterator.next();

					switch (cell.getCellType()) {
					case Cell.CELL_TYPE_BOOLEAN:
						System.out.print(cell.getBooleanCellValue() + "\t\t");
						System.out.print(cell.getDateCellValue() + "\t\t");
						break;
					case Cell.CELL_TYPE_NUMERIC:
						System.out.print(cell.getNumericCellValue() + "\t\t");
						break;
					case Cell.CELL_TYPE_STRING:
						System.out.print(cell.getStringCellValue() + "\t\t");
						break;
					}
				}
				// System.out.println("");
			}
			fis.close();
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public boolean deleteSlotMessageRow(String slotMessageDtlId) throws Exception {
		return objSlotMessageDAO.deleteSlotMessageRow(slotMessageDtlId);
	}

	@Override
	public List<SlotMessageDTO> getFilteredSlotMessageList(SlotMessageBean slotMessageBean) {
		return objSlotMessageDAO.getFilteredSlotMessageList(slotMessageBean);
	}

	@Override
	public List<ReportHeaderBean> getSlotHeader() throws Exception {
		List<ReportHeaderBean> reportHeaderBean = objSlotMessageDAO.getSlotHeader();
		return reportHeaderBean;
	}

	@Override
	public synchronized SlotMessageResultBean  uploadFile(MultipartFile file) throws CustomException, IOException, Exception {
		return redExcelData(file.getInputStream(), file.getOriginalFilename(), file);
	}

	public SlotMessageResultBean  redExcelData(InputStream fileobj, String fileName, MultipartFile file) throws Exception {
		
		SlotMessageResultBean slotMessageResultBean = new SlotMessageResultBean();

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
						try {
							objFileUploadBean.setSailDate(saildt.getStringCellValue().trim());
						} catch (Exception e) {
							quantityAlert = "Sailing date is empty or wrong. Excel file cannot be uploaded.";
							check = false;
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
						
						Cell podAgent = rowNext.getCell((short) 23);

						if (podAgent == null || podAgent.getCellType() == Cell.CELL_TYPE_BLANK) {
						    objFileUploadBean2.setPodAgent(null);

						} else if (podAgent.getCellType() == Cell.CELL_TYPE_STRING) {
						    objFileUploadBean2.setPodAgent(podAgent.getStringCellValue().trim());

						} else if (podAgent.getCellType() == Cell.CELL_TYPE_NUMERIC) {
						    objFileUploadBean2.setPodAgent(String.valueOf(podAgent.getNumericCellValue()));

						} else {
						    objFileUploadBean2.setPodAgent(null);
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
					// The DAO will do the variance check and DB insert, returning the fully populated bean
					slotMessageResultBean = objSlotMessageDAO.uploadFile(slotList, objFileUploadBean);
				} else {
					// Validation failed inside the loop (e.g., MLO not in system)
					slotMessageResultBean.setSuccess(false);
					slotMessageResultBean.setMessage(quantityAlert);
				}
			} else {
				// Validation failed before the loop (e.g., Vessel/Voyage empty)
				slotMessageResultBean.setSuccess(false);
				slotMessageResultBean.setMessage(quantityAlert);
			}

		} catch (Exception e) {
			e.printStackTrace();
			slotMessageResultBean.setSuccess(false);
			slotMessageResultBean.setMessage("Error processing file: " + e.getMessage());
		}

		return slotMessageResultBean;
	}

	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}

	@Override
	public List<SlotMessageDTO> getSlotMessageReport(SlotMessageBean slotMessageList) throws Exception {
		String Formcode = "F0084";
		String Exporttype = ".XLSX";
		String ExportName = "SlotMessage";

		try {
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportLogService.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objSlotMessageDAO.getSlotMessageReport(slotMessageList);
	}

	@Override
	public String bulkDeleteSlotMessage(String userId, List<SlotMessageDTO> lSlotMessageBean) throws Exception {
		return objSlotMessageDAO.bulkDeleteSlotMessage(userId, lSlotMessageBean);
	}

	@Override
	public List<SlotMessageDTO> getNotMappedCustomerSlotList(SlotMessageBean slotMessageBean) {
		return objSlotMessageDAO.getNotMappedCustomerSlotList(slotMessageBean);
	}

	@Override
	public String updateCustomerSlotMessage(String userId, List<SlotMessageDTO> lSlotMessageBean) {
		return objSlotMessageDAO.updateCustomerSlotMessage(userId, lSlotMessageBean);
	}
	
	
	@Override
	public String updateSlotMessage( List<SlotMessageFileUploadBean> SlotMessageFileUploadBean) {
		return objSlotMessageDAO.updateSlotMessage( SlotMessageFileUploadBean);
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
}
