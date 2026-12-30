package com.feedertech.finance.controlscreen.jvtariff;

import java.io.FileOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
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
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.finance.controlscreen.jvtariffcategory.JvTariffCategoryBean;
import com.feedertech.finance.controlscreen.jvtariffcategory.JvTariffCategoryDAO;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.dpa.portnet.PortNetDAO;

@Transactional
@Service
public class JvTariffServiceImpl implements JvTariffService {

	@Autowired
	JvTariffDAO objJvTariffDAO;

	@Autowired
	PortNetDAO objPortNetDAO;

	@Autowired
	JvTariffCategoryDAO objJvTariffCategoryDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<JvTariffBean> getJvTariffList(int limit, int offset) {
		return objJvTariffDAO.getJvTariffList(limit, offset);
	}

	@Override
	public List getServicePort(String service) {
		return objJvTariffDAO.getServicePort(service);
	}
	public double checkDoubleData(String value) {
		double t=0.0;
		try {
			t = value.trim() == null || value.trim().equals("null") ? 0.0 : Double.parseDouble(value);
		} catch (Exception e) {

			return t;
		}

		return t;
	}

	@Override
	public List getSurcharge() {
		return objJvTariffDAO.getSurcharge();
	}

	@Override
	public List<JvTariffBean> saveJVTariffHeader(JvTariffBean lJvTariffBean) throws Exception {
		return objJvTariffDAO.saveJVTariffHeader(lJvTariffBean);

	}

	@Override
	public List<JvTariffBean> getJvSummary(String jvTariffNo) {
		return objJvTariffDAO.getJvSummary(jvTariffNo);
	}

	@Override
	public List<JvTariffBean> editJvSummary(String jvTariffNo) {
		return objJvTariffDAO.editJVHeader(jvTariffNo);
	}

	@Override
	public List getSurchargeNOTDefault() {
		return objJvTariffDAO.getSurchargeNOTDefault();
	}

	@Override
	public List getSurchargeDefault() {
		return objJvTariffDAO.getSurchargeDefault();
	}

	@Override
	public void deleteJvTariff(String jvTariffNo) {
		objJvTariffDAO.deleteJvTariff(jvTariffNo);

	}

	@Override
	public List<JvTariffBean> updateJvTariffHeader(JvTariffBean lJvTariffBean) throws Exception{
		return objJvTariffDAO.updateJvTariffHeader(lJvTariffBean);
	}

	@Override
	public List<JvTariffBean> getJvPartner() {
		return objJvTariffDAO.getJvPartner();
	}

	@Override
	public List getDropDownValue() {
		return objJvTariffDAO.getDropDownValue();
	}

	public String checkData(String value) {
		try {
			value = value.trim() == null || value.trim().equals("null") ? "" : value.trim();
		} catch (Exception e) {

			return "";
		}

		return value;
	}

	@Override
	public String bulkUploadFile(MultipartFile file) {

		String alertmsg = "";
		ArrayList detailList = new ArrayList();
		String alertMsg = null;
		String quantityAlert = null;
		String userId = "";

		boolean check = true;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userId = userDetails.getUserId();

			String fileName = file.getOriginalFilename();

			org.apache.poi.ss.usermodel.Workbook wb_xssf; // Declare XSSF
															// workBook
			org.apache.poi.ss.usermodel.Workbook wb_hssf; // Declare HSSF
															// WorkBook
			Sheet sheet = null; // sheet can be used as common for XSSF and HSSF
								// WorkBook
			if (fileName.endsWith("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}
			ArrayList headerList = new ArrayList();
			StringBuffer sb = new StringBuffer();
			// reading values from xls file
			// iterate row wise
			for (int rowCount = 2; rowCount <= sheet.getLastRowNum(); rowCount++) {
				quantityAlert = "";
				JvTariffBean jvHeader = new JvTariffBean();

				JvTariffCategoryBean jvCatHeader = new JvTariffCategoryBean();
				Row row = sheet.getRow(rowCount);
				if (row == null) {

				} else {
					Cell mlo = row.getCell((short) 5);
					if (mlo != null) {
						Cell pol = row.getCell((short) 0);
						if (pol == null) {
							quantityAlert = "POL name is empty. Excel file cannot be uploaded.</li>";
							check = false;

							sb.append("row : " + (rowCount + 1) + " POL name is empty. Excel file cannot be uploaded.");
							sb.append("\r\n");

						} else if (pol.getCellType() == 1) {
							jvHeader.setPol(checkData(pol.getStringCellValue()).toUpperCase().trim());
							jvCatHeader.setPol(checkData(pol.getStringCellValue()).toUpperCase().trim());

						} else if (pol.getCellType() == 0) {
							quantityAlert = " POL CELL Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append("row -" + (rowCount + 1) + ": POL CELL Format Should be String.");
							sb.append("\r\n");
						}
						Cell service = row.getCell((short) 68);
						if (service == null) {

						} else if (service.getCellType() == 1) {
							jvHeader.setsSector(checkData(service.getStringCellValue()).toUpperCase().trim());
							jvCatHeader.setSector(checkData(service.getStringCellValue()).toUpperCase().trim());

						} else if (service.getCellType() == 0) {
							quantityAlert = " Sector CELL Format Should be String . " + "Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + ": Sector CELL Format Should be String.");
							sb.append("\r\n");
							check = false;
						}

						if (!checkData(jvHeader.getsSector()).isEmpty()) {
							String seexisr = objJvTariffDAO.getcheckServiceisexists(jvHeader.getsSector());

							jvHeader.setsSector(seexisr);
							jvCatHeader.setSector(seexisr);
							if ("".equals(seexisr)) {
								quantityAlert = jvHeader.getSector() + " Sector is not available ." + " Excel file cannot be uploaded.";

								sb.append("row -" + (rowCount + 1) + " : " + checkData(jvHeader.getsSector()) + " Sector is not available.");
								sb.append("\r\n");
								check = false;

							}
						}

						String polda = objJvTariffDAO.getcheckpolpodisexists(checkData(jvHeader.getPol()).toUpperCase());
						if ("".equals(polda)) {
							quantityAlert = "<li> row -" + (rowCount + 1) + " : " + " POL is not available " + "Excel file cannot be uploaded.";

							sb.append("row- " + (rowCount + 1) + " : " + checkData(jvHeader.getPol()).toUpperCase() + "  POL is not available  ");
							sb.append("\r\n");
							check = false;

						}

						Cell pod = row.getCell((short) 1);
						if (pod == null) {
							quantityAlert = "<li> row -" + (rowCount + 1) + " : POD name is empty. Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + " :   POD name is empty  ");
							sb.append("\r\n");

							check = false;

						} else if (pod.getCellType() == 1) {
							jvHeader.setPod(checkData(pod.getStringCellValue()).toUpperCase().trim());
							jvCatHeader.setPod(checkData(pod.getStringCellValue()).toUpperCase().trim());

						} else if (pod.getCellType() == 0) {
							quantityAlert = "<li> row " + (rowCount + 1) + " POD CELL Format Should be String . " + "Excel file cannot be uploaded.";
							sb.append("row - " + (rowCount + 1) + " : POD CELL Format Should be String ");
							sb.append("\r\n");

							check = false;
						} else {
							quantityAlert = "<li> row -" + (rowCount + 1) + " : POD name is empty. Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + " :   POD name is empty  ");
							sb.append("\r\n");

							check = false;

						}

						String podval = objJvTariffDAO.getcheckpolpodisexists(checkData(jvHeader.getPod()).toUpperCase());
						if ("".equals(podval)) {
							quantityAlert = "<li> row- " + (rowCount + 1) + " " + jvHeader.getPod() + " :  POD is not available "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " " + jvHeader.getPod() + " :  POD is not available "
									+ "Excel file cannot be uploaded.");
							sb.append("\r\n");

						}

						if (mlo == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " : Customer  is empty. Excel file cannot be uploaded.";
							sb.append(" row -" + (rowCount + 1) + " : Customer is empty. Excel file cannot be uploaded.");
							sb.append("\r\n");
							check = false;

						} else if (mlo.getCellType() == 1) {
							jvHeader.setCustomer(checkData(mlo.getStringCellValue()).toUpperCase().trim());
							jvCatHeader.setJvCategory(checkData(mlo.getStringCellValue()).toUpperCase().trim());

						} else if (mlo.getCellType() == 0) {
							quantityAlert = " Customer CELL Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;
						} else {

							quantityAlert = "<li> row " + (rowCount + 1) + " : Customer is empty. Excel file cannot be uploaded.";
							sb.append(" row -" + (rowCount + 1) + " : Customer is empty. Excel file cannot be uploaded.");
							sb.append("\r\n");
							check = false;

						}

						String mloid = objJvTariffDAO.getcheckmloisexists(jvHeader.getCustomer());
						if ("".equals(mloid) && !checkData(jvHeader.getCustomer()).isEmpty()) {
							quantityAlert = "<li> row " + (rowCount + 1) + " :  Customer is not available " + "Excel file cannot be uploaded.";

							sb.append(" row -" + (rowCount + 1) + " : Customer name is worng. ");
							sb.append("\r\n");
							check = false;

						} else {
						    jvHeader.setCustomer(mloid);
						       jvCatHeader.setJvCategory(mloid);
//							//////////Shakthi added/////////
//							
//							           String tariffNo ="";
//									  tariffNo = objJvTariffDAO.checkRateExist(jvHeader);
//										if(tariffNo!=""){
//											quantityAlert = "<li> row " + (rowCount + 1) + " :  Tariff Already Exists For the given port pair and customer"+ tariffNo;
//											check = false;
//											sb.append(" row -" + (rowCount + 1) + " : Tariff Already Exists For the given port pair and customer " + tariffNo);
//
//											sb.append("\r\n");
//										}
										

						}
						

						Cell slot = row.getCell((short) 2);
						if (slot == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " :SLOT is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : SLOT is empty. ");
							sb.append("\r\n");

						} else if (slot.getCellType() == 1) {

							jvHeader.setsSlots(checkData(slot.getStringCellValue()).toUpperCase().trim());
							jvCatHeader.setSlot(checkData(slot.getStringCellValue()).toUpperCase().trim());

						} else if (slot.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quantityAlert = "<li> row" + (rowCount + 1) + " : Slot CELL Format Should be String . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row - " + (rowCount + 1) + " : Slot CELL Format Should be String. ");
							sb.append("\r\n");
						} else {

							quantityAlert = "<li> row" + (rowCount + 1) + " :SLOT is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : SLOT is empty. ");
							sb.append("\r\n");

						}
						List<String> lslot = new ArrayList<>();

						if (checkData(jvHeader.getsSlots()).indexOf(",") == -1) {
							String slotcode = objJvTariffDAO.getcheckmloisexists(checkData(jvHeader.getsSlots()).toUpperCase());
							if ("".equals(slotcode) && !checkData(jvHeader.getsSlots()).isEmpty()) {
								quantityAlert = "<li> row" + (rowCount + 1) + " : Slot is not available " + "Excel file cannot be uploaded.";
								check = false;

								sb.append(" row -" + (rowCount + 1) + " : " + jvHeader.getsSlots() + " :Slot is not available. ");
								sb.append("\r\n");

							} else {

								jvHeader.setsSlots(slotcode);
								jvCatHeader.setSlot(slotcode);
								lslot.add(jvCatHeader.getSlot());
							}
						} else {
							String slotarr[] = jvHeader.getsSlots().split(",");
							for (int i = 0; i < slotarr.length; i++) {

								String slotcode = objJvTariffDAO.getcheckmloisexists(checkData(slotarr[i]).toUpperCase());
								if ("".equals(slotcode) && !checkData(slotarr[i]).isEmpty()) {
									quantityAlert = "<li> row" + (rowCount + 1) + " : Slot is not available " + "Excel file cannot be uploaded.";
									check = false;

									sb.append(" row -" + (rowCount + 1) + " : " + slotarr[i] + " :Slot is not available. ");
									sb.append("\r\n");

								} else {

									jvHeader.setsSlots(slotcode);
									jvCatHeader.setSlot(slotcode);

									lslot.add(jvCatHeader.getSlot());

								}

							}

						}

						Cell rateType = row.getCell((short) 3);
						if (rateType == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " :Rate Type is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : Rate Type is empty. ");
							sb.append("\r\n");

						} else if (rateType.getCellType() == 1) {

							jvHeader.setJvType(checkData(rateType.getStringCellValue()).trim());
							jvCatHeader.setJvType(checkData(rateType.getStringCellValue()).trim());

						} else if (rateType.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quantityAlert = "<li> row" + (rowCount + 1) + " : Rate Type CELL Format Should be String . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row - " + (rowCount + 1) + " : Rate Type CELL Format Should be String. ");
							sb.append("\r\n");
						} else {
							quantityAlert = "<li> row" + (rowCount + 1) + " :Rate Type is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : Rate Type is empty. ");
							sb.append("\r\n");
						}

						if (checkData(jvHeader.getJvType()).toUpperCase().equalsIgnoreCase("Tender")
								|| checkData(jvHeader.getJvType()).toUpperCase().equalsIgnoreCase("Special")
								|| checkData(jvHeader.getJvType()).toUpperCase().equalsIgnoreCase("oneOff")
								|| checkData(jvHeader.getJvType()).toUpperCase().equalsIgnoreCase("General")) {

							if (checkData(jvHeader.getJvType()).toUpperCase().equalsIgnoreCase("Tender")) {
								jvHeader.setJvType("Tender");
								jvCatHeader.setJvType("Tender");
							}
							if (checkData(jvHeader.getJvType()).toUpperCase().equalsIgnoreCase("Special")) {
								jvHeader.setJvType("Special");
								jvCatHeader.setJvType("Special");
							}
							if (checkData(jvHeader.getJvType()).toUpperCase().equalsIgnoreCase("oneOff")) {
								jvHeader.setJvType("oneOff");
								jvCatHeader.setJvType("oneOff");
							}
							if (checkData(jvHeader.getJvType()).toUpperCase().equalsIgnoreCase("General")) {
								jvHeader.setJvType("General");
								jvCatHeader.setJvType("General");
							}

						} else {

							quantityAlert = "<li> row" + (rowCount + 1) + " :Rate Type is Worng.Please add any of these Rate Type ("
									+ "Tender,Special,oneOff,General) " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : Rate Type is Worng.Please add any of these Rate Type ("
									+ "Tender,Special,oneOff,General) ");
							sb.append("\r\n");
						}
System.out.println(jvHeader.getCustomer());
						if (!jvHeader.getJvType().equalsIgnoreCase("General") && jvHeader.getCustomer().contains("_")) {
							quantityAlert = "<li> row -" + (rowCount + 1) + " : MLO Category not allow for Type "+ jvHeader.getJvType();
							check = false;
							sb.append(" row -" + (rowCount + 1) + " : MLO Category not allow for Type "+ jvHeader.getJvType());
							sb.append("\r\n");
						}else	if (jvHeader.getJvType().equalsIgnoreCase("General") && !jvHeader.getCustomer().contains("_")) {
							quantityAlert = "<li> row -" + (rowCount + 1) + " : MLO Category should be allow for Type "+ jvHeader.getJvType();
							check = false;
							sb.append(" row -" + (rowCount + 1) + " : MLO Category should be allow for Type "+ jvHeader.getJvType());
							sb.append("\r\n");
						}
						Cell jvType = row.getCell((short) 4);
						if (jvType == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " :Jv Type is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : Jv Type is empty. ");
							sb.append("\r\n");

						} else if (jvType.getCellType() == 1) {

							jvHeader.setJvpartner(checkData(jvType.getStringCellValue()).trim());
							jvCatHeader.setJvpartner(checkData(jvType.getStringCellValue()).trim());

						} else if (jvType.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quantityAlert = "<li> row" + (rowCount + 1) + " : Jv Type CELL Format Should be String . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row - " + (rowCount + 1) + " : Jv Type CELL Format Should be String. ");
							sb.append("\r\n");
						} else {
							quantityAlert = "<li> row" + (rowCount + 1) + " :Jv Type is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : Jv Type is empty. ");
							sb.append("\r\n");
						}

						/*if (checkData(jvHeader.getJvpartner()).toUpperCase().equalsIgnoreCase("BI PARTY")
								|| checkData(jvHeader.getJvpartner()).toUpperCase().equalsIgnoreCase("ISC")) {

							if (checkData(jvHeader.getJvType()).toUpperCase().equalsIgnoreCase("ISC")) {
								jvHeader.setJvpartner("ISC");
								jvCatHeader.setJvpartner("ISC");
							}
							if (checkData(jvHeader.getJvType()).toUpperCase().equalsIgnoreCase("BI PARTY")) {
								jvHeader.setJvpartner("BI PARTY");
								jvCatHeader.setJvpartner("BI PARTY");
							}

						} else {

							quantityAlert = "<li> row" + (rowCount + 1) + " :Jv Type is Worng.Please add any of these Jv Type (" + "ISC,BI PARTY) "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : Jv Type is Worng.Please add any of these Jv Type (" + "ISC,BI PARTY) ");
							sb.append("\r\n");
						}*/
						String jvcode = objJvTariffDAO.checkJvType(jvHeader.getJvpartner());
						if ("".equals(jvcode) && !checkData(jvHeader.getJvpartner()).isEmpty()) {
							quantityAlert = "<li> row" + (rowCount + 1) + " : Jv Type is not available " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : " + jvHeader.getJvpartner() + " :Jv Type is not available. ");
							sb.append("\r\n");

						} else {

							jvHeader.setJvpartner(jvcode);

							jvCatHeader.setJvpartner(jvcode);
						}
						java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd-M-yyyy");
						Cell validfromCell = row.getCell(66);
						if (validfromCell == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " :ValidFrom is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : ValidFrom is empty. ");
							sb.append("\r\n");

						} else if (validfromCell.getCellType() == 1) {
							// CELL TYPES IS A STRING
							 if (validfromCell.getStringCellValue() != "" && !checkData(validfromCell.getStringCellValue()).isEmpty() ){
							quantityAlert = "<li> row" + (rowCount + 1) + " ValidFrom CELL Format Should be (DD/MM/YYYY) . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidFrom CELL Format Should be (DD/MM/YYYY). ");
							sb.append("\r\n");
							 }

						} else if (validfromCell.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							jvHeader.setSubValidFrom(formatter.format(validfromCell.getDateCellValue()));
							jvCatHeader.setSubValidFrom(formatter.format(validfromCell.getDateCellValue()));
						}

						Cell validToCell = row.getCell(67);
						if (validToCell == null) {
//							quantityAlert = "<li> row " + (rowCount + 1) + " :ValidTo is empty. " + "Excel file cannot be uploaded.";
//							check = false;
//
//							sb.append(" row- " + (rowCount + 1) + " : ValidTo is empty. ");
//							sb.append("\r\n");

						} else if (validToCell.getCellType() == 1) {
							// CELL TYPES IS A STRING
							 if (validToCell.getStringCellValue() != "" && !checkData(validToCell.getStringCellValue()).isEmpty() ){
								 quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " : ValidTo CELL Format Should be (DD/MM/YYYY) . "
											+ "Excel file cannot be uploaded.";
									check = false;

									sb.append(" row- " + (rowCount + 1) + " : ValidTo CELL Format Should be (DD/MM/YYYY). ");
									sb.append("\r\n");
						}
							

						} else if (validToCell.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							jvHeader.setSubValidTo(formatter.format(validToCell.getDateCellValue()));
							jvCatHeader.setSubValidTo(formatter.format(validToCell.getDateCellValue()));
						}

						Cell remarks = row.getCell((short) 69);
						if (remarks == null) {
							jvHeader.setRemarks("");
							jvCatHeader.setRemarks("");
						} else if (remarks.getCellType() == 1) {
							jvHeader.setRemarks(remarks.getStringCellValue());
							jvCatHeader.setRemarks(remarks.getStringCellValue());
						}

						Cell vessel = row.getCell((short) 70);
						if (vessel == null) {
							jvHeader.setVessel("");
							jvCatHeader.setVessel("");
						} else if (vessel.getCellType() == 1) {
							jvHeader.setVessel(vessel.getStringCellValue());
							jvCatHeader.setVessel(vessel.getStringCellValue());
						}

						Cell voyage = row.getCell((short) 71);
						if (voyage == null) {
							jvHeader.setVoyage("");
							jvCatHeader.setVoyage("");
						} else if (voyage.getCellType() == 1) {
							jvHeader.setVoyage(voyage.getStringCellValue());
							jvCatHeader.setVoyage(voyage.getStringCellValue());
						}
						boolean existvessel = true;
						if (!checkData(jvHeader.getVoyage()).isEmpty() && !checkData(jvHeader.getVessel()).isEmpty()) {
							existvessel = objPortNetDAO.checkVesselVoyage(jvHeader.getVessel(), jvHeader.getVoyage());
						}

						if (!existvessel) {
							alertMsg = jvHeader.getVessel() + "Vessel  or " + jvHeader.getVoyage() + " Voyage Wrong . Excel file cannot be uploaded.";
							//return alertMsg;
							sb.append(alertMsg);
							sb.append("\r\n");
						}
						
						
						Cell subslot = row.getCell((short) 72);
						if (subslot == null) {
							/*quantityAlert = "<li> row" + (rowCount + 1) + " :SUB SLOT is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : SUB SLOT is empty. ");
							sb.append("\r\n");*/

						} else if (subslot.getCellType() == 1) {

							jvHeader.setSubslot(checkData(subslot.getStringCellValue()).toUpperCase().trim());
							 

						} else if (subslot.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quantityAlert = "<li> row" + (rowCount + 1) + " : Sub Slot CELL Format Should be String . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row - " + (rowCount + 1) + " : Sub Slot CELL Format Should be String. ");
							sb.append("\r\n");
						}  
						 

						 
							String subslotcode = objJvTariffDAO.checkSubslot(checkData(jvHeader.getSubslot()).toUpperCase());
							if ("".equals(subslotcode) && !checkData(jvHeader.getSubslot()).isEmpty()) {
								quantityAlert = "<li> row" + (rowCount + 1) + " :Sub Slot is not available " + "Excel file cannot be uploaded.";
								check = false;

								sb.append(" row -" + (rowCount + 1) + " : " + jvHeader.getSubslot() + " : Sub Slot is not available. ");
								sb.append("\r\n");

							}  else{
								jvHeader.setSubslot(subslotcode);
							}
					 
						
						List handson = new ArrayList();

						HashMap map = new HashMap();
						map.put("Type", "OF");
						Cell cell = row.getCell(6);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}

						cell = row.getCell(7);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(8);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}
						cell = row.getCell(9);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(10);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(11);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "REEFER SURCHARGE");
						cell = row.getCell(12);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(13);
						if (cell == null) {

							map.put("D40", "0.0");
							
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
							
						}
						
						cell = row.getCell(14);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");
						handson.add(map);

						map = new HashMap();
						map.put("Type", "IMCO");
						cell = row.getCell(15);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(16);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(17);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(18);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(19);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(20);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "IMCO 5.1 SURCHARGE");
						cell = row.getCell(21);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(22);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(23);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");
						handson.add(map);
						map = new HashMap();
						map.put("Type", "CRITICAL BUNKER RECOVERY SURCHARGES");

						map.put("M20", "0.0");

						map.put("M40", "0.0");

						map.put("M45", "0.0");

						cell = row.getCell(24);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(25);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(26);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);
						map = new HashMap();
						map.put("Type", "EWRI SURCHARGE");
						

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(27);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(28);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(29);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "PHC AT UMMQASR");
						cell = row.getCell(30);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(31);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(32);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(33);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(34);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(35);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "THC AT UMMQASR");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(36);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(37);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}

						cell = row.getCell(38);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "COST RECOVERY SURCHARGE");
 
						
						cell = row.getCell(39);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(40);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(41);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(42);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(43);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(44);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "FLEXI SURCHARGE-GENERAL");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(45);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(46);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(47);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);
						
						
						map = new HashMap();
						map.put("Type", "THC AT DOHA");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(48);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(49);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}

						cell = row.getCell(50);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "THC AT QAHMD");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(51);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(52);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}

						cell = row.getCell(53);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);
						
//						Shakthi added -REEFER
						
						map = new HashMap();
						map.put("Type", "REEFER THC");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(54);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(55);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}

						cell = row.getCell(56);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);
						
//						Shakthi added -	IMCO THC
					
						map = new HashMap();
						map.put("Type", "IMCO THC");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(57);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(58);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}

						cell = row.getCell(59);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);
						
						
						map = new HashMap();
						map.put("Type", "BUNKER ADJ. FACTOR");



						cell = row.getCell(60);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(61);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(62);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(63);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(64);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(65);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);
						
						String countTRF="";
						
						countTRF=objJvTariffDAO.OldTariffBeforsave(jvHeader.getSubValidFrom(), jvHeader.getRemarks(), jvHeader.getPol(), jvHeader.getPod(), jvHeader.getCustomer(),jvHeader.getJvTariffNo(), jvHeader.getsSector(),jvHeader.getJvType(), jvHeader.getJvpartner(),jvHeader.getsSlots(),jvHeader.getSubslot(),jvHeader.getSubValidFrom(), jvHeader.getSubValidTo());

						if(countTRF.isEmpty()){
							if (quantityAlert == null || quantityAlert.isEmpty()) {

								if (jvHeader.getJvType().equalsIgnoreCase("General")) {

									List<CommonUtilityBean> lSelectedCustomer = new ArrayList<>();
									CommonUtilityBean bean = new CommonUtilityBean();
									bean.setId(jvCatHeader.getJvCategory());
									lSelectedCustomer.add(bean);

									jvCatHeader.setSelectedCustomerCategory(lSelectedCustomer);
									List detaillist = new ArrayList();
									JvTariffCategoryBean details = new JvTariffCategoryBean();
									 
									
									List<String> lsector =new ArrayList<>();
									lsector.add(jvHeader.getsSector());
									HashMap map1 = new HashMap();
									map1.put("pol", jvHeader.getPol());
									map1.put("pod", jvHeader.getPod());
									map1.put("sector", lsector);
									map1.put("subValidFrom", jvHeader.getSubValidFrom());
									map1.put("subValidTo", jvHeader.getSubValidTo());
									map1.put("slot", jvHeader.getsSlots());
									map1.put("remarks", jvHeader.getRemarks());
									map1.put("handson", handson);
									map1.put("tbltariff", false);
									map1.put("subslot", jvHeader.getSubslot());
									detaillist.add(map1);
									ArrayList chargesdlist = new ArrayList();
									HashMap mapchardtl = new HashMap();
									mapchardtl.put("chargesDetails", detaillist);
									chargesdlist.add(mapchardtl);

									ArrayList chargeslist = new ArrayList();
									HashMap mapchar = new HashMap();
									mapchar.put("charges", chargesdlist);
									chargeslist.add(mapchar);

									jvCatHeader.setCharges(chargesdlist);

									headerList.add(jvHeader);
									
									//shakthi added- Bulk Upload - validation check //
									String count="";
									String location = userDetails.getCompanyCode();
									

									List<JvTariffCategoryBean> quot = objJvTariffCategoryDAO.saveJVTariffHeader(jvCatHeader);
								    
									System.out.println(" After save :- General Cat" + location);
									count=	objJvTariffDAO.OldTariff(jvHeader.getSubValidFrom(), jvHeader.getRemarks(), jvHeader.getPol(), jvHeader.getPod(), jvHeader.getCustomer(),quot.get(0).getJvTariffNo(), jvHeader.getsSector(),jvHeader.getJvType(),jvHeader.getJvpartner(),jvHeader.getsSlots(),jvHeader.getSubslot(), jvHeader.getSubValidFrom(), jvHeader.getSubValidTo());
									if(count.isEmpty()){
										sb.append(" row- " + (rowCount + 1) + " : " + quot.get(0).getJvTariffNo() + "  Jv Tariff created");
										sb.append("\r\n");
										sb.append(" ------------------------------------------- ");
	                                    sb.append("\r\n");
									}else{
										sb.append(" row- " + (rowCount + 1) + " : "+  quot.get(0).getJvTariffNo() + "  Jv Tariff created   " + count);
										sb.append("\r\n");
										sb.append(" ------------------------------------------- ");

										sb.append("\r\n");
									}
									
									
								} else {

									List<CommonUtilityBean> lSelectedCustomer = new ArrayList<>();
									CommonUtilityBean bean = new CommonUtilityBean();
									bean.setId(jvHeader.getCustomer());
									lSelectedCustomer.add(bean);

									jvHeader.setSelectedCustomer(lSelectedCustomer);
									List detaillist = new ArrayList();
									JvTariffBean details = new JvTariffBean();
									

									List<String> lsector =new ArrayList<>();
									lsector.add(jvHeader.getsSector());

									HashMap map1 = new HashMap();
									map1.put("pol", jvHeader.getPol());
									map1.put("pod", jvHeader.getPod());
									map1.put("sector", lsector);
									map1.put("subValidFrom", jvHeader.getSubValidFrom());
									map1.put("subValidTo", jvHeader.getSubValidTo());
									map1.put("slot", jvHeader.getsSlots());
									map1.put("remarks", jvHeader.getRemarks());
									map1.put("tbltariff", false);
									map1.put("handson", handson);
									map1.put("subslot", jvHeader.getSubslot());
									detaillist.add(map1);
									ArrayList chargesdlist = new ArrayList();
									HashMap mapchardtl = new HashMap();
									mapchardtl.put("chargesDetails", detaillist);
									chargesdlist.add(mapchardtl);

									ArrayList chargeslist = new ArrayList();
									HashMap mapchar = new HashMap();
									mapchar.put("charges", chargesdlist);
									chargeslist.add(mapchar);

									jvHeader.setCharges(chargesdlist);

									headerList.add(jvHeader);
									List<JvTariffBean> quot = objJvTariffDAO.saveJVTariffHeader(jvHeader);
									
									String count="";
									String location = userDetails.getCompanyCode();
									System.out.println(" After save :-Non General Cat" + location);
									count=	objJvTariffDAO.OldTariff(jvHeader.getSubValidFrom(), jvHeader.getRemarks(), jvHeader.getPol(), jvHeader.getPod(), jvHeader.getCustomer(),quot.get(0).getJvTariffNo(), jvHeader.getsSector(),jvHeader.getJvType(),jvHeader.getJvpartner(),jvHeader.getsSlots(),jvHeader.getSubslot(),jvHeader.getSubValidFrom(), jvHeader.getSubValidTo());
									if(count.isEmpty()){
										sb.append(" row- " + (rowCount + 1) + " : " + quot.get(0).getJvTariffNo() + "  Jv Tariff created");
										sb.append("\r\n");
										sb.append(" ------------------------------------------- ");
	                                    sb.append("\r\n");
									}else{
										sb.append(" row- " + (rowCount + 1) + " : "+  quot.get(0).getJvTariffNo() + "  Jv Tariff created   " + count);
										sb.append("\r\n");
										sb.append(" ------------------------------------------- ");

										sb.append("\r\n");
									}
								}

							} else {
								sb.append(" ------------------------------------------- ");
								sb.append("\r\n");
							}
						}else{
							sb.append(" row- " + (rowCount + 1) + " : Jv Tariff Not Created - "+countTRF);
							sb.append("\r\n");
							sb.append(" ------------------------------------------- ");

							sb.append("\r\n");
						}
						// System.out.println(quantityAlert);
					

					}
				}

			}

			alertMsg = sb.toString();

		} catch (Exception e) {
			e.printStackTrace();
			alertMsg = alertMsg + " Please check error: " + e.getMessage();
		}

		return alertMsg;

	}

	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}

	@Override
	public String jvTariffSubmitExpotExcel(JvTariffBean bean, String path) throws Exception {

		String Formcode = "F0342";
		String Exporttype=".xlsx";
		String ExportName="JvTariffRates";
		
		try {

			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("JV TARIFF");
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
			CellStyle style2 = wb.createCellStyle();
			font2.setFontHeight((short) 200);
			font2.setFontName("Arial Black");
			font2.setBoldweight(Font.BOLDWEIGHT_BOLD);
			((XSSFFont) font2).setColor(color_blue);
			font2.setUnderline(XSSFFont.U_SINGLE);
			style2.setFont(font2);
			style2.setAlignment(CellStyle.ALIGN_CENTER);

			Row row = sheet1.createRow((short) 0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("JV TARIFF");
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 48));
			getJvTariffHeadings(sheet1, wb);

			Row Row = null;
			int rowIndx = 2;

			List<Map<String, Object>> rows = objJvTariffDAO.generateExcelData(bean);
			CellStyle cellStyle1 = wb.createCellStyle();
			cellStyle1.setBorderBottom((short) 1);
			cellStyle1.setBorderTop((short) 1);
			cellStyle1.setBorderRight((short) 1);
			cellStyle1.setBorderLeft((short) 1);

			CellStyle cellStyle2 = wb.createCellStyle();
			cellStyle2.setBorderBottom((short) 1);
			cellStyle2.setBorderTop((short) 1);
			cellStyle2.setBorderRight((short) 1);
			cellStyle2.setBorderLeft((short) 1);
			cellStyle2.setWrapText(true);
			DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
			for (Map rowdb : rows) {
				int colIndx = 0;

				Row = sheet1.createRow((short) rowIndx);
			
				cell = Row.createCell((short)colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POL"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("POD"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SLOT"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("JV_TYPE"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("RATE_TYPE"))));

			

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("Customer"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFM45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFD45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFR20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFR40"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("OFR45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOM45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCOD45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("IMCO51D45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CBRD45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRID45"))));
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRIM20"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRIM40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("EWRIM45"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCM45"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("PHCD45"))));
				/*cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCM45"))));*/
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD40"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCD45"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSM20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSM40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSM45"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("CRSD45"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("FLEXID45"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCDOHAD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCDOHAD40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCDOHAD45"))));
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCQAHMDD20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCQAHMDD40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("THCQAHMDD45"))));
//				Shakthi added - Imco THC anD Reefer THC
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("reeferd20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("reeferd40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("reeferd45"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("imcothcd20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("imcothcd40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("imcothcd45"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("ecrsd20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("ecrsd40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("ecrsd45"))));
				
				//BAF
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("bafd20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("bafd40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("bafd45"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("bafm20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("bafm40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("bafm45"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("lssm20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("lssm40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("lssm45"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle2);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("lssd20"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("lssd40"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkDoubleData(String.valueOf(rowdb.get("lssd45"))));
				
				CellStyle cellStyle = wb.createCellStyle();
				cellStyle.setBorderBottom((short) 1);
				cellStyle.setBorderTop((short) 1);
				cellStyle.setBorderRight((short) 1);
				cellStyle.setBorderLeft((short) 1);
				CreationHelper createHelper = wb.getCreationHelper();
				cellStyle.setDataFormat(
				    createHelper.createDataFormat().getFormat("d-mmm-yyyy"));
				 System.out.println(checkData(String.valueOf(rowdb.get("VALID_FROM"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle);
				if(!checkData(String.valueOf(rowdb.get("VALID_FROM"))).isEmpty()){
					cell.setCellValue(df.parse(checkData(String.valueOf(rowdb.get("VALID_FROM")))));
				}else{
					cell.setCellValue("");
				}
			

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle);				 
				if(!checkData(String.valueOf(rowdb.get("VALID_TILL"))).isEmpty()){
					cell.setCellValue(df.parse(checkData(String.valueOf(rowdb.get("VALID_TILL")))));
				}else{
					cell.setCellValue("");
				}
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SECTOR"))));

				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("REMARKS"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("Vessel"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellStyle(cellStyle1);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("Voyage"))));
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("JV_TARIFF_NO"))));
				cell.setCellStyle(cellStyle1);
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("SUB_SLOT"))));
				cell.setCellStyle(cellStyle1);
				rowIndx++;

			}

			sheet1.setDefaultColumnWidth(20);

			FileOutputStream fileOut = new FileOutputStream(path + "/" + bean.getFilename() + ".xlsx");

			wb.write(fileOut);
			fileOut.close();

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {

			throw e;
		}

		return "";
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

	private void getJvTariffHeadings(Sheet sheet1, Workbook wb) {

		Row row1 = sheet1.createRow((short) 1);
		// Or do it on one line.
		CellStyle style = wb.createCellStyle();
		setHeading(wb, style);

		XSSFCellStyle style5 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont = (XSSFFont) wb.createFont();
		headerFont.setBold(true);
		style5.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style5.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style5.setFont(headerFont);

		XSSFCellStyle style6 = (XSSFCellStyle) wb.createCellStyle();
		XSSFFont headerFont1 = (XSSFFont) wb.createFont();
		headerFont1.setBold(true);
		style6.setFillForegroundColor(IndexedColors.DARK_YELLOW.getIndex());
		style6.setFillPattern(XSSFCellStyle.SOLID_FOREGROUND);
		style6.setFont(headerFont1);
		style6.setWrapText(true);
		// styles.put("header", style5);
int count=0;
		org.apache.poi.ss.usermodel.Cell
		
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("SLOT");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("RATE TYPE");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("JV TYPE");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CUSTOMER/CUSTOMER CAT");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFM20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFM40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFM45");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFD20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFD40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFD45");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFR20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFR40");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("OFR45");


		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOM20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOM40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOM45");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOD20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOD40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCOD45");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO51D20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO51D40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO51D45");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CBRD20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CBRD40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CBRD45");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRID20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRID40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRID45");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRIM20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRIM40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRIM45");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCM20");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCM40");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCM45");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCD20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCD40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHCD45");
//		cell = row1.createCell((short) count++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THCM20");
//		cell = row1.createCell((short) count++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THCM40");
//		cell = row1.createCell((short) count++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THCM45");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THCD20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THCD40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THCD45");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRSM20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRSM40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style6);
		cell.setCellValue("CRSM45");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRSD20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRSD40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style6);
		cell.setCellValue("CRSD45");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXID20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXID40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXID45");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DOHA D20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DOHA D40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DOHA D45");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC QAHMD D20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC QAHMD D40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC QAHMD D45");
		
//		Shakthi added
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("REEFER THC D20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("REEFER THC D40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("REEFER THC D45");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO THC D20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO THC D40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO THC D45");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS D20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS D40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS D45");
		
		// BAF
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF D20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF D40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF D45");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF M20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF M40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF M45");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS M20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS M40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS M45");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS D20");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS D40");
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS D45");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID_FROM");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID_TILL");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("SECTOR");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("REMARKS");
		
		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("VESSEL");

		cell = row1.createCell((short) count++);
		cell.setCellStyle(style5);
		cell.setCellValue("VOYAGE");
		 cell = row1.createCell((short) count++);
			cell.setCellStyle(style5);
			cell.setCellValue("JV TARIFF");
			 cell = row1.createCell((short) count++);
				cell.setCellStyle(style5);
				cell.setCellValue("SUB SLOT");
	}

	@Override
	public List<JvTariffBean> search(JvTariffBean bean) {
		return objJvTariffDAO.search(bean);
	}
	@Override
	public List<JvTariffBean> selectTariff(JvTariffBean bean) {
		return objJvTariffDAO.selectTariff(bean);
	}
	@Override
	public List<JvTariffBean> getJvTariff(String jvno) {
		return objJvTariffDAO.getJvTariff(jvno);
	}

	@Override
	public String updateExtendTariff(JvTariffResultBean lJvTariffResultBean) {
		return objJvTariffDAO.updateExtendTariff(lJvTariffResultBean);
	}

	@Override
	public void verifyFlag(String jvtariffNo, String flag) {
		  objJvTariffDAO.verifyFlag(jvtariffNo,flag);
		
	}

	@Override
	public String checkRateExist(JvTariffBean bean) {
		// TODO Auto-generated method stub
		try {
			return objJvTariffDAO.checkRateExist(bean);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}
	

	@Override
	public String checkRateExistExtendTariff(JvTariffBean bean) {
		// TODO Auto-generated method stub
		return objJvTariffDAO.checkRateExistExtendTariff(bean);
	}

	@Override
	public JvTariffResultBean checkDuplicateTariff(JvTariffBean lQuotationBean) {
		JvTariffResultBean bean=new JvTariffResultBean();
		try{
		ArrayList tableData = lQuotationBean.getCharges();
		
		List<CommonUtilityBean> lSelectedCustomer = lQuotationBean.getSelectedCustomer();
		
		String alert="";
		for (CommonUtilityBean objCommonUtilityBean : lSelectedCustomer) {
			String customer = objCommonUtilityBean.getId();
			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
				JvTariffResultBean portpair = new JvTariffResultBean();
				for (int j = 0; j < chargesDetails.size(); j++) {
					int k = j;			   
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
					
					List<String> lsector =new ArrayList<>();
					try{
						  lsector = (List<String>) objchargesDetails.get("sector");
					 }catch(Exception userex){
						 
					 }
					if(lsector!=null && lsector.size()>0){
				         for (String sSector : lsector) {
				      alert= objJvTariffDAO.OldTariff(checkData(String.valueOf(objchargesDetails.get("subValidFrom"))),
									checkData(String.valueOf(objchargesDetails.get("remarks"))),checkData(String.valueOf(objchargesDetails.get("pol"))), 
									checkData(String.valueOf(objchargesDetails.get("pod"))),customer, lQuotationBean.getJvTariffNo(), 
									sSector, lQuotationBean.getJvType(), lQuotationBean.getJvpartner(), checkData(String.valueOf(objchargesDetails.get("slot"))),
									checkData(String.valueOf(objchargesDetails.get("subslot"))),
									checkData((String) objchargesDetails.get("subValidFrom")),checkData(String.valueOf(objchargesDetails.get("subValidTo"))));
		              }
 
				}
		}
	
			}
		}
		bean.setSuccess(true);
		if(alert.equalsIgnoreCase("From Date is less than from date of overlapping old tariff")){
			bean.setSuccess(false);
			bean.setMessage(alert);
		 }
		else if(alert!=null && !alert.isEmpty()){
			bean.setSuccess(true);
			bean.setMessage(alert);
		}
		}catch(Exception e){
			bean.setSuccess(false);
			bean.setMessage(e.getMessage());
		}
		return bean;
	}

	@Override
	public JvTariffResultBean Duplicate(JvTariffBean quotationBean) {
		JvTariffResultBean bean=new JvTariffResultBean();
		try{
		ArrayList tableData = quotationBean.getCharges();
		
		List<CommonUtilityBean> lSelectedCustomer = quotationBean.getSelectedCustomer();
		
		String alert="";
		for (CommonUtilityBean objCommonUtilityBean : lSelectedCustomer) {
			String customer = objCommonUtilityBean.getId();
			for (int i = 0; i < tableData.size(); i++) {
				HashMap map = (HashMap) tableData.get(i);
				ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
				JvTariffResultBean portpair = new JvTariffResultBean();
				for (int j = 0; j < chargesDetails.size(); j++) {
					int k = j;			   
					HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
					ArrayList handsonData = (ArrayList) objchargesDetails.get("handson");
					
					List<String> lsector =new ArrayList<>();
					try{
						  lsector = (List<String>) objchargesDetails.get("sector");
					 }catch(Exception userex){
						 
					 }
					
					if(quotationBean.getJvType().equalsIgnoreCase("oneOff")){
						
//						 One Off case
					if(lsector!=null && lsector.size()>0){
				         for (String sSector : lsector) {
				      alert= objJvTariffDAO.OldTariffBeforsaveOneOff(checkData(String.valueOf(objchargesDetails.get("subValidFrom"))),
									checkData(String.valueOf(objchargesDetails.get("remarks"))),checkData(String.valueOf(objchargesDetails.get("pol"))), 
									checkData(String.valueOf(objchargesDetails.get("pod"))),customer, quotationBean.getJvTariffNo(), 
									sSector, quotationBean.getJvType(), quotationBean.getJvpartner(), checkData(String.valueOf(objchargesDetails.get("slot"))),
									checkData(String.valueOf(objchargesDetails.get("subslot"))), 
									checkData((String) objchargesDetails.get("subValidFrom")),checkData(String.valueOf(objchargesDetails.get("subValidTo"))),
									quotationBean.getVessel(),quotationBean.getVoyage());
		              }
					}
 
				}
					else {
//					------------------Non One Off----	
						if(lsector!=null && lsector.size()>0){
					         for (String sSector : lsector) {
					      alert= objJvTariffDAO.OldTariffBeforsave(checkData(String.valueOf(objchargesDetails.get("subValidFrom"))),
										checkData(String.valueOf(objchargesDetails.get("remarks"))),checkData(String.valueOf(objchargesDetails.get("pol"))), 
										checkData(String.valueOf(objchargesDetails.get("pod"))),customer, quotationBean.getJvTariffNo(), 
										sSector, quotationBean.getJvType(), quotationBean.getJvpartner(), checkData(String.valueOf(objchargesDetails.get("slot"))),
										checkData(String.valueOf(objchargesDetails.get("subslot"))),
										checkData((String) objchargesDetails.get("subValidFrom")),checkData(String.valueOf(objchargesDetails.get("subValidTo"))));
			              }
						}
	 
						
						
					}
		
				

				}
	
			}
		}
		bean.setSuccess(true);
		if(alert.equalsIgnoreCase(" From Date is less than from date of overlapping old tariff")){
			bean.setSuccess(false);
			bean.setMessage(alert);
		 }
		else if(alert!=null && !alert.isEmpty()){
			bean.setSuccess(true);
			bean.setMessage(alert);
		}
		}catch(Exception e){
			bean.setSuccess(false);
			bean.setMessage(e.getMessage());
		}
		return bean;

	}
	


}
