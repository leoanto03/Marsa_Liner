package com.feedertech.operations.vesselreport.arrivalreport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.commercial.bunkerType.ArrivalBunkerTypeBean;
import com.feedertech.commercial.bunkerType.BunkerTypeBean;
import com.feedertech.common.dao.CommonUtilityDAO;
import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.Integration.GFSVoyageIntegrationDAO;
import com.feedertech.finance.controlscreen.Integration.GFSVoyageIntegrationResultBean;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;

@Transactional
@Service
public class VesselArrivalReportServiceImpl implements IVesselArrivalReportService {

	@Autowired
	IVesselArrivalReportDao vesselArrivalReportDao;

	@Autowired
	CommonUtilityDAO commonDao;
	
	@Autowired
	ExportLogDAO exportdao;
	
	@Autowired
	GFSVoyageIntegrationDAO gfsvoyageintegrationDAO;
	
	@Override
	public VesselArrivalReportResultBean getVesselList(boolean isAgent, String userPort) {
		VesselArrivalReportResultBean resultBean = vesselArrivalReportDao.getVesselList(isAgent, userPort);
		return resultBean;
	}

	@Override
	public VesselArrivalReportResultBean getVoyageList(String vesselCode, boolean isAgent, String userPort) {
		VesselArrivalReportResultBean resultBean = vesselArrivalReportDao.getVoyageList(vesselCode, isAgent, userPort);
		return resultBean;
	}

	@Override
	public VesselArrivalReportResultBean getPortList(String voyageId, boolean isAgent, String portList) {
		VesselArrivalReportResultBean resultBean = vesselArrivalReportDao.getPortList(voyageId, isAgent, portList);
		return resultBean;
	}

	@Override
	public VesselArrivalReportResultBean getArrivalReportList(VesselArrivalReportBean arrivalReport, boolean isAgent, String userPort) {
		VesselArrivalReportResultBean resultBean = vesselArrivalReportDao.getArrivalReportList(arrivalReport, isAgent, userPort);
		return resultBean;
	}

	@Override
	public List<Integer> getContainerList(VesselArrivalReportBean arrivalReport) {
		List<Integer> containerList = vesselArrivalReportDao.getContainerList(arrivalReport);
		return containerList;
	}

	@Override
	public List<BunkerTypeBean> getBunkerTypeList() {
		List<BunkerTypeBean> bunkerTypeList = vesselArrivalReportDao.getBunkerTypeList();
		return bunkerTypeList;
	}

	@Override
	public VesselArrivalReportResultBean insertVesslArrivalReport(VesselArrivalReportBean vesselArrivalReport) {
		VesselArrivalReportResultBean resultBean = vesselArrivalReportDao.insertVesslArrivalReport(vesselArrivalReport);
		return resultBean;
	}
	
	@Override
	public VesselArrivalReportResultBean insertVesslArrivalReportCr(VesselArrivalReportBean vesselArrivalReport) {
		VesselArrivalReportResultBean resultBean = vesselArrivalReportDao.insertVesslArrivalReportCr(vesselArrivalReport);
		return resultBean;
	}

	@Override
	public VesselArrivalReportBean getVesselArrivalReport(String vesselArrivalid) {
		VesselArrivalReportBean vesselArrivalReport = vesselArrivalReportDao.getVesselArrivalReport(vesselArrivalid);
		vesselArrivalReport.setCompany(commonDao.getCompanyByVoyage(vesselArrivalReport.getVoyageId()));
		return vesselArrivalReport;
	}

	@Override
	public VesselArrivalReportResultBean updateVesselArrivalReport(VesselArrivalReportBean vesselArrivalReport) {
		VesselArrivalReportResultBean resultBean = vesselArrivalReportDao.updateVesselArrivalReport(vesselArrivalReport);
		return resultBean;
	}

	@Override
	public VesselArrivalReportResultBean deleteVesselarrival(String arrivalId, String userId) {
		VesselArrivalReportResultBean resultBean = vesselArrivalReportDao.deleteVesselarrival(arrivalId, userId);
		return resultBean;
	}

	@Override
	public VesselArrivalReportBean getAddDetails(VesselArrivalReportBean arrivalReport) {
		VesselArrivalReportBean reportBean = vesselArrivalReportDao.getAddDetails(arrivalReport);
		if(arrivalReport.getVoyageId()!=null && !arrivalReport.getVesselCode().trim().isEmpty()){
//			String voyageArr[]=arrivalReport.getVoyageId().split("-");
			reportBean.setCompany(commonDao.getCompanyByVoyage(arrivalReport.getVoyageId()));;
		}
		return reportBean;
	}

	@Override
	public String checkVesselArrivalExists(VesselArrivalReportBean vesselArrivalReport) {
		String message = vesselArrivalReportDao.checkVesselArrivalExists(vesselArrivalReport);
		return message;
	}

	@Override
	public String portCode(String voyageId, int seqId) {
		String portCode = vesselArrivalReportDao.portCode(voyageId, seqId);
		return portCode;
	}

	@Override
	public String vesselCode(String vesselName) {
		String vesselCode = vesselArrivalReportDao.vesselCode(vesselName);
		return vesselCode;
	}

	@Override
	public String uploadFile(MultipartFile file, String createdBy) throws CustomException, IOException, Exception {
		return redExcelData(file.getInputStream(), file.getOriginalFilename(), createdBy);
	}

	public String redExcelData(InputStream fileobj, String fileName, String createdBy) throws Exception {

		String alertMsg = null;
		String quantityAlert = null;
		VesselArrivalReportBean arrivalReport = new VesselArrivalReportBean();
		arrivalReport.setCreatedBy(createdBy);
		List<ArrivalBunkerTypeBean> bunkerList = new ArrayList<>();
		boolean check = true;
		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {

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
			int rowIndex = 1;
			Row row = sheet.getRow(rowIndex++);
			if (row == null) {
				quantityAlert = "Vessel & Voyage is empty. Excel file cannot be uploaded.";
				check = false;

			} else {
				Cell vessel = row.getCell((short) 1);
				if (vessel == null) {
					quantityAlert = "Vessel is empty. Excel file cannot be uploaded.";
					check = false;

				} else if (vessel.getCellType() == 3 || vessel.getCellType() == 4 || vessel.getCellType() == 5) {
					// CELL TYPE IS BALNK(3),BOOLEAN (4),ERROR (5)
					quantityAlert = " vessel CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;
				} else if (vessel.getCellType() == 1) { // CELL TYPES IS A
														// STRING
					arrivalReport.setVesselName(vessel.getStringCellValue().trim());

				} else if (vessel.getCellType() == 0) { // CELL TYPE IS NUMERIC
					quantityAlert = " vessel CELL Format Should be String . " + "Excel file cannot be uploaded.";
					check = false;
				} else {
					quantityAlert = " vessel CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;
				}
			}
			if (check) {
				Cell voyage = row.getCell((short) 3);
				if (voyage == null) {
					quantityAlert = "Voyage name is empty. Excel file cannot be uploaded.";
					check = false;

				} else if (voyage.getCellType() == 3 || voyage.getCellType() == 4 || voyage.getCellType() == 5) {
					// CELL TYPE IS BALNK(3),BOOLEAN (4),ERROR (5)
					quantityAlert = " Voyage CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;
				} else if (voyage.getCellType() == 1) { // CELL TYPES IS A
														// STRING
					arrivalReport.setVoyageId(voyage.getStringCellValue().trim());

				} else if (voyage.getCellType() == 0) { // CELL TYPE IS NUMERIC
					quantityAlert = " Voyage CELL Format Should be String . " + "Excel file cannot be uploaded.";
					check = false;
				} else {
					quantityAlert = " Voyage CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;
				}

			}

			if (check) {
				Row row1 = sheet.getRow(rowIndex++);
				if (row1 == null) {
					quantityAlert = "port is empty. Excel file cannot be uploaded.";
					check = false;

				} else {

					Cell port = row1.getCell((short) 1);
					if (port == null) {
						quantityAlert = "Port name is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else if (port.getCellType() == 3 || port.getCellType() == 4 || port.getCellType() == 5) {
						// CELL TYPE IS BALNK(3),BOOLEAN (4),ERROR (5)
						quantityAlert = " Port name CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					} else if (port.getCellType() == 1) { // CELL TYPES IS A
															// STRING
						arrivalReport.setPortCode(port.getStringCellValue().trim());

					} else if (port.getCellType() == 0) { // CELL TYPE IS
															// NUMERIC
						quantityAlert = " Port name CELL Format Should be String . " + "Excel file cannot be uploaded.";
						check = false;
					} else {
						quantityAlert = " Port name CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}
				}
				if (check) {
					Cell seq = row1.getCell((short) 3);
					if (seq == null) {
						quantityAlert = " Port Sequence is empty. " + "Excel file cannot be uploaded.";
						check = false;
					} else if (seq.getCellType() == 3 || seq.getCellType() == 4 || seq.getCellType() == 5) {
						// CELL TYPE IS BALNK(3),BOOLEAN (4),ERROR (5)
						quantityAlert = " Port Seq CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					} else if (seq.getCellType() == 1) { // CELL TYPES IS A
															// STRING

						quantityAlert = " Port Seq CELL Format Should be Numeric . " + "Excel file cannot be uploaded.";
						check = false;

					} else if (seq.getCellType() == 0) { // CELL TYPE IS NUMERIC
						arrivalReport.setPortSeq(((int) seq.getNumericCellValue()) + "");
					} else {
						quantityAlert = " Port Seq CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}
				}

			}

			Row row2 = sheet.getRow(rowIndex++);
			Cell callsign = row2.getCell((short) 1);
			if (check) {

				if (callsign == null) {
					arrivalReport.setCallSign("");
				} else if (callsign.getCellType() == 1) { // CELL TYPES IS A
															// STRING
					arrivalReport.setCallSign((callsign.getStringCellValue()).trim());

				} else if (callsign.getCellType() == 0) { // CELL TYPE IS
															// NUMERIC
					quantityAlert = " Call Sign CELL Format Should be String . " + "Excel file cannot be uploaded.";
					check = false;
				} else {
					arrivalReport.setCallSign("");

				}
			}
			Cell vesselflag = row2.getCell((short) 3);
			if (check) {

				if (vesselflag == null) {
					arrivalReport.setVesselFlag("");

				} else if (vesselflag.getCellType() == 1) { // CELL TYPES IS A
															// STRING
					arrivalReport.setVesselFlag((vesselflag.getStringCellValue()).trim());

				} else if (vesselflag.getCellType() == 0) { // CELL TYPE IS
															// NUMERIC
					quantityAlert = " Vessel Flag CELL Format Should be String . " + "Excel file cannot be uploaded.";
					check = false;
				} else {
					arrivalReport.setVesselFlag("");

				}
			}
			java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/M/yyyy HH:mm");
			// http://javatechniques.com/blog/dateformat-and-simpledateformat-examples/
			if (check) {

				Row row4 = sheet.getRow(rowIndex++);
				Cell eosp = row4.getCell((short) 2);

				if (eosp == null) {
					quantityAlert = " EOSP is empty. " + "Excel file cannot be uploaded.";
					check = false;
				} else if (eosp.getCellType() == 3 || eosp.getCellType() == 4 || eosp.getCellType() == 5) {
					// CELL TYPE IS BALNK(3),BOOLEAN (4),ERROR (5)
					quantityAlert = " EOSP CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;
				} else if (eosp.getCellType() == 1) { // CELL TYPES IS A STRING

					quantityAlert = " EOSP CELL Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
					check = false;
					// arrivalReport.setHarbourDate(eosp.getStringCellValue());

				} else if (eosp.getCellType() == 0) { // CELL TYPE IS NUMERIC
					arrivalReport.setHarbourDate(formatter.format(eosp.getDateCellValue()));
				} else if (DateUtil.isCellDateFormatted(eosp)) {

				} else {
					quantityAlert = " EOSP CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;

				}

			}
			if (check) {
				Row row5 = sheet.getRow(rowIndex++);
				Cell pilotstation = row5.getCell((short) 2);
				if (pilotstation == null) {
					quantityAlert = " Arrived Pilot Station is empty. Excel file cannot be uploaded.";
					check = false;
				} else if (pilotstation.getCellType() == 3 || pilotstation.getCellType() == 4 || pilotstation.getCellType() == 5) {
					quantityAlert = " Arrived Pilot Station CELL Format is Wrong Excel file cannot be uploaded.";
					check = false;

				} else if (pilotstation.getCellType() == 1) {
					quantityAlert = " Arrived Pilot Station CELL Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
					check = false;
					// arrivalReport.setPilotstationDate(
					// (pilotstation.getStringCellValue()));

				} else if (pilotstation.getCellType() == 0) {
					arrivalReport.setPilotStationDate(formatter.format(pilotstation.getDateCellValue()));
				} else {
					quantityAlert = " Pilot Station CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;
				}
			}
			if (check) {
				Row row6 = sheet.getRow(rowIndex++);
				Cell anchored = row6.getCell((short) 2);
				if (anchored == null) {
					quantityAlert = " Anchored is empty. Excel file cannot be uploaded.";
					check = false;
				} else if (anchored.getCellType() == 3 || anchored.getCellType() == 4 || anchored.getCellType() == 5) {
					quantityAlert = " Anchored CELL Format is Wrong Excel file cannot be uploaded.";
					check = false;

				} else if (anchored.getCellType() == 1) {
					quantityAlert = " Anchored  CELL Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
					check = false;
					// arrivalReport.setAnchoredDate(
					// (anchored.getStringCellValue()));

				} else if (anchored.getCellType() == 0) {
					arrivalReport.setAnchoredDate(formatter.format(anchored.getDateCellValue()));
				} else {
					quantityAlert = " Anchored CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;
				}
			}
			if (check) {
				Row row7 = sheet.getRow(rowIndex++);
				Cell anchoredAway = row7.getCell((short) 2);
				if (anchoredAway == null) {
					quantityAlert = " Anchored Aweigh is empty. Excel file cannot be uploaded.";
					check = false;
				} else if (anchoredAway.getCellType() == 3 || anchoredAway.getCellType() == 4 || anchoredAway.getCellType() == 5) {
					quantityAlert = " Anchored Aweigh CELL Format is Wrong Excel file cannot be uploaded.";
					check = false;

				} else if (anchoredAway.getCellType() == 1) {
					quantityAlert = " Anchored Aweigh  CELL Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
					check = false;
					// arrivalReport.setAnchoredDate(
					// (anchored.getStringCellValue()));

				} else if (anchoredAway.getCellType() == 0) {
					arrivalReport.setAnchoredAwayDate(formatter.format(anchoredAway.getDateCellValue()));
				} else {
					quantityAlert = " Anchored Aweigh CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;
				}
			}
			if (check) {
				Row row8 = sheet.getRow(rowIndex++);
				Cell pilotonboard = row8.getCell((short) 2);
				if (pilotonboard == null) {
					quantityAlert = " Pilot On board is empty. Excel file cannot be uploaded.";
					check = false;
				} else if (pilotonboard.getCellType() == 3 || pilotonboard.getCellType() == 4 || pilotonboard.getCellType() == 5) {
					quantityAlert = " Pilot On board CELL Format is Wrong Excel file cannot be uploaded.";
					check = false;

				} else if (pilotonboard.getCellType() == 1) {
					// arrivalReport.setPilotboardDate(
					// (pilotonboard.getStringCellValue()));
					quantityAlert = " Pilot On board  CELL Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
					check = false;

				} else if (pilotonboard.getCellType() == 0) {
					arrivalReport.setPilotOnBoardDate(formatter.format(pilotonboard.getDateCellValue()));

				} else {
					quantityAlert = " Pilot On board CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;
				}
			}
			if (check) {
				Row pilotAway = sheet.getRow(rowIndex++);
				Cell pilotAwayCell = pilotAway.getCell((short) 2);
				if (pilotAwayCell == null || pilotAwayCell.getCellType() == 3) {
					check = true;
				} else if (pilotAwayCell.getCellType() == 4 || pilotAwayCell.getCellType() == 5) {
					quantityAlert = " Pilot Away/FEW Format is Wrong Excel file cannot be uploaded.";
					check = false;

				} else if (pilotAwayCell.getCellType() == 1) {
					// arrivalReport.setPilotboardDate(
					// (pilotonboard.getStringCellValue()));
					// quantityAlert =
					// " Pilot Away/FEW  CELL Format Should be (MM:DD/YYYY HH24:MI) . "
					// + "Excel file cannot be uploaded.";
					// check = false;
					if (pilotAwayCell.getStringCellValue() == null || pilotAwayCell.getStringCellValue().trim().isEmpty()) {

					} else {
						quantityAlert = " Pilot Away/FEW Format is Wrong Excel file cannot be uploaded.";
						check = false;
					}

				} else if (pilotAwayCell.getCellType() == 0) {
					arrivalReport.setPilotAway(formatter.format(pilotAwayCell.getDateCellValue()));

				} else {
					quantityAlert = " Pilot Away/FEW CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;
				}
			}
			if (check) {
				Row row9 = sheet.getRow(rowIndex++);
				Cell berthedon = row9.getCell((short) 2);
				if (berthedon == null) {
					quantityAlert = " Berthed On is empty. Excel file cannot be uploaded.";
					check = false;
				} else if (berthedon.getCellType() == 3 || berthedon.getCellType() == 4 || berthedon.getCellType() == 5) {
					quantityAlert = " Berthed On CELL Format is Wrong. Excel file cannot be uploaded.";
					check = false;

				} else if (berthedon.getCellType() == 1) {
					// arrivalReport.setBerthedDate(
					// (berthedon.getStringCellValue()));
					quantityAlert = " Berthed On  CELL Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
					check = false;

				} else if (berthedon.getCellType() == 0) {
					arrivalReport.setBirthedOnDate(formatter.format(berthedon.getDateCellValue()));
				} else {
					quantityAlert = " Berthed On CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;
				}
			}

			Row row10 = sheet.getRow(rowIndex++);
			Cell berthnum = row10.getCell((short) 2);
			if (berthnum == null) {
				arrivalReport.setBirthNo("0");
			} else if (berthnum.getCellType() == 1) { // CELL TYPES IS A STRING)
				arrivalReport.setBirthNo(berthnum.getStringCellValue());
			} else if (berthnum.getCellType() == 0) { // CELL TYPES IS A
														// NUMERIC)
				arrivalReport.setBirthNo(String.valueOf(berthnum.getNumericCellValue()));
			} else {
				arrivalReport.setBirthNo("0");
			}

			/*
			 * Row row10 = sheet.getRow(10); Cell nooftuegs =
			 * row10.getCell((short) 2); if (nooftuegs == null) {
			 * arrivalReport.setNoOfTugs(0 + ""); } else if
			 * (nooftuegs.getCellType() == 1) { // CELL TYPES IS A // STRING)
			 * arrivalReport.setNoOfTugs(nooftuegs.getStringCellValue());
			 * 
			 * } else if (nooftuegs.getCellType() == 0) { // CELL TYPES IS A //
			 * NUMERIC)
			 * arrivalReport.setNoOfTugs(nooftuegs.getNumericCellValue() + "");
			 * } else { arrivalReport.setNoOfTugs(0 + ""); }
			 */
			Row row11 = sheet.getRow(rowIndex++);
			Cell fwd = row11.getCell((short) 2);
			if (fwd == null) {
				arrivalReport.setForward("");
			} else if (fwd.getCellType() == 1) { // CELL TYPES IS A STRING)
				arrivalReport.setForward(fwd.getStringCellValue());
			} else if (fwd.getCellType() == 0) { // CELL TYPES IS A NUMERIC)
				arrivalReport.setForward(String.valueOf(fwd.getNumericCellValue()));
			} else {
				arrivalReport.setForward("0");
			}
			Cell backword = row11.getCell((short) 4);
			if (backword == null) {
				arrivalReport.setAfter("");
			} else if (backword.getCellType() == 1) { // CELL TYPES IS A STRING)
				arrivalReport.setAfter(backword.getStringCellValue());
			} else if (backword.getCellType() == 0) { // CELL TYPES IS A
														// NUMERIC)
				arrivalReport.setAfter(String.valueOf(backword.getNumericCellValue()));
			} else {
				arrivalReport.setAfter("0");
			}
			if (check) {
				Row row12 = sheet.getRow(rowIndex++);
				Cell expttime = row12.getCell((short) 2);
				if (expttime == null) {
					quantityAlert = " ExpdepartureDate is empty. Excel file cannot be uploaded.";
					check = false;
				} else if (expttime.getCellType() == 3 || expttime.getCellType() == 4 || expttime.getCellType() == 5) {
					quantityAlert = " ExpdepartureDate CELL Format is Wrong Excel file cannot be uploaded.";
					check = false;

				} else if (expttime.getCellType() == 1) {
					// arrivalReport.setExpdepartureDate(
					// (expttime.getStringCellValue()));
					quantityAlert = " ExpdepartureDate CELL Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
					check = false;
				} else if (expttime.getCellType() == 0) {
					arrivalReport.setExpectDepartDate(formatter.format(expttime.getDateCellValue()));

				} else {
					quantityAlert = " ExpdepartureDate CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;
				}
			}

			Row row13 = sheet.getRow(rowIndex++);
			Cell delayhrs = row13.getCell((short) 2);
			if (delayhrs == null) {
				arrivalReport.setBerthingDelay("");
			} else if (delayhrs.getCellType() == 1) { // CELL TYPES IS A STRING)
				arrivalReport.setBerthingDelay(delayhrs.getStringCellValue());
			} else if (delayhrs.getCellType() == 0) { // CELL TYPES IS A
														// NUMERIC)
				arrivalReport.setBerthingDelay(String.valueOf(delayhrs.getNumericCellValue()));
			} else {
				arrivalReport.setBerthingDelay("");
			}
			rowIndex++;
			if (check) {
				Row row15 = sheet.getRow(rowIndex++);
				int k = 1;
				List<String> bunkerIdList = new ArrayList<>();
				bunkerIdList.add("BT003");
				bunkerIdList.add("BT002");
				bunkerIdList.add("BT001");
				bunkerIdList.add("BT004");

				for (int j = 0; j < bunkerIdList.size(); j++) {
					ArrivalBunkerTypeBean bunkerTypeBean = new ArrivalBunkerTypeBean();
					Cell quantityCell = row15.getCell((short) k);
					if (quantityCell == null) {
						bunkerTypeBean.setBunkerId(bunkerIdList.get(j).toString());
						bunkerTypeBean.setQuantityRate(0 + "");

					} else if (quantityCell.getCellType() == 0) {
						bunkerTypeBean.setBunkerId(bunkerIdList.get(j).toString());
						bunkerTypeBean.setQuantityRate(quantityCell.getNumericCellValue() + "");

					} else {
						quantityAlert = "ROB quantity should be in numeric. " + "Excel file cannot be uploaded";
						check = false;

					}

					k++;
					bunkerList.add(bunkerTypeBean);
				}

			}
			if (check) {
				Row row16 = sheet.getRow(rowIndex++);
				Cell comment = row16.getCell((short) 1);
				if (comment == null) {
					arrivalReport.setComments("");

				} else if (comment.getCellType() == 1) { // CELL TYPES IS A
															// STRING)
					arrivalReport.setComments(comment.getStringCellValue());

				} else if (comment.getCellType() == 0) { // CELL TYPES IS A
															// NUMERIC)
					arrivalReport.setComments(String.valueOf(comment.getNumericCellValue()));

				} else if (comment.getCellType() == 3) { // Cell type is a Blank
					arrivalReport.setComments(comment.getStringCellValue());

				} else if (comment.getCellType() == 4) { // Cell type is a
															// Boolean
					arrivalReport.setComments(comment.getStringCellValue());

				} else if (comment.getCellType() == 5) { // Cell type is a Error

					arrivalReport.setComments(comment.getStringCellValue());

				} else {
					arrivalReport.setComments(comment.getStringCellValue());
				}
			}

			// code added on 22.4.15
			// validation for tug berthinghrs
			if (check) {
				Row row17 = sheet.getRow(rowIndex++);
				Cell tugHour1 = row17.getCell((short) 1);
				if (tugHour1 == null || tugHour1.getCellType() == 3) {
					// arrivalReport.setTugBirthTime("0");
				} else {
					if (tugHour1.getCellType() == 0) {
						if (tugHour1.getNumericCellValue() < 24) {
							String tug1Hour;

							tug1Hour = String.valueOf((int) tugHour1.getNumericCellValue());
							if (tug1Hour != null && !tug1Hour.isEmpty()) {
								if (tug1Hour.length() == 1) {
									arrivalReport.setTug1Hour("0" + tug1Hour);
								} else {
									arrivalReport.setTug1Hour(tug1Hour);
								}
							}

						} else {
							quantityAlert = "please enter values from 0 to 23 in Tug1 Hour";
							check = false;
						}

					} else {
						quantityAlert = "please enter numeric values in Tug1 Hour";
						check = false;
					}
				}
			}
			if (check) {
				// validation for tug berthingMins
				Row row18 = sheet.getRow(rowIndex++);
				Cell tug1MinCell = row18.getCell((short) 1);
				if (tug1MinCell == null || tug1MinCell.getCellType() == 3) {
					// arrivalReport.setTugBirthTime(arrivalReport.getTugBirthTime()
					// + ":00");
				} else {
					if (tug1MinCell.getCellType() == 0) {
						if (tug1MinCell.getNumericCellValue() < 60) {
							String tug1Min;

							tug1Min = String.valueOf((int) tug1MinCell.getNumericCellValue());
							if (tug1Min != null && !tug1Min.isEmpty()) {
								if (tug1Min.length() == 1) {
									arrivalReport.setTug1Min("0" + tug1Min);
								} else {
									arrivalReport.setTug1Min(tug1Min);
								}
							}

						} else {
							quantityAlert = "please enter values from 0 to 59 in Tug1 Minutes";
							check = false;
						}

					} else {
						quantityAlert = "please enter numeric values from 0 to 59 in Tug1 Minutes";
						check = false;
					}
				}
			}
			if (check) {
				Row row19 = sheet.getRow(rowIndex++);
				Cell tugHour2 = row19.getCell((short) 1);
				if (tugHour2 == null || tugHour2.getCellType() == 3) {
					// arrivalReport.setTugBirthTime("0");
				} else {
					if (tugHour2.getCellType() == 0) {
						if (tugHour2.getNumericCellValue() < 24) {
							String tug2Hour;

							tug2Hour = String.valueOf((int) tugHour2.getNumericCellValue());
							if (tug2Hour != null && !tug2Hour.isEmpty()) {
								if (tug2Hour.length() == 1) {
									arrivalReport.setTug2Hour("0" + tug2Hour);
								} else {
									arrivalReport.setTug2Hour(tug2Hour);
								}
							}

						} else {
							quantityAlert = "please enter values from 0 to 23 in Tug2 Hour";
							check = false;
						}

					} else {
						quantityAlert = "please enter numeric values in Tug2 Hour";
						check = false;
					}
				}
			}
			// validation for tug berthingMins
			if (check) {
				Row row20 = sheet.getRow(rowIndex++);
				Cell tug2MinCell = row20.getCell((short) 1);
				if (tug2MinCell == null || tug2MinCell.getCellType() == 3) {
					// arrivalReport.setTugBirthTime(arrivalReport.getTugBirthTime()
					// + ":00");
				} else {
					if (tug2MinCell.getCellType() == 0) {
						if (tug2MinCell.getNumericCellValue() < 60) {
							String tug2Min;

							tug2Min = String.valueOf((int) tug2MinCell.getNumericCellValue());

							if (tug2Min != null && !tug2Min.isEmpty()) {
								if (tug2Min.length() == 1) {
									arrivalReport.setTug2Min("0" + tug2Min);
								} else {
									arrivalReport.setTug2Min(tug2Min);
								}
							}
						} else {
							quantityAlert = "please enter values from 0 to 59 in Tug2 Minutes";
							check = false;
						}

					} else {
						quantityAlert = "please enter numeric values from 0 to 59 in Tug2 Minutes";
						check = false;
					}
				}
			}
			if (check) {
				Row row21 = sheet.getRow(rowIndex++);
				Cell tugHour3 = row21.getCell((short) 1);
				if (tugHour3 == null || tugHour3.getCellType() == 3) {
					// arrivalReport.setTugBirthTime("0");
				} else {
					if (tugHour3.getCellType() == 0) {
						if (tugHour3.getNumericCellValue() < 24) {
							String tug3Hour;
							tug3Hour = String.valueOf((int) tugHour3.getNumericCellValue());
							if (tug3Hour != null && !tug3Hour.isEmpty()) {
								if (tug3Hour.length() == 1) {
									arrivalReport.setTug3Hour("0" + tug3Hour);
								} else {
									arrivalReport.setTug3Hour(tug3Hour);
								}
							}
						} else {
							quantityAlert = "please enter values from 0 to 23 in Tug3 Hour";
							check = false;
						}

					} else {
						quantityAlert = "please enter numeric values in Tug3 Hour";
						check = false;
					}
				}
			}
			// validation for tug berthingMins
			if (check) {
				Row row22 = sheet.getRow(rowIndex++);
				Cell tug3MinCell = row22.getCell((short) 1);
				if (tug3MinCell == null || tug3MinCell.getCellType() == 3) {
					// arrivalReport.setTugBirthTime(arrivalReport.getTugBirthTime()
					// + ":00");
				} else {
					if (tug3MinCell.getCellType() == 0) {
						if (tug3MinCell.getNumericCellValue() < 60) {
							String tug3Min;

							tug3Min = String.valueOf((int) tug3MinCell.getNumericCellValue());
							if (tug3Min != null && !tug3Min.isEmpty()) {
								if (tug3Min.length() == 1) {
									arrivalReport.setTug3Min("0" + tug3Min);
								} else {
									arrivalReport.setTug3Min(tug3Min);
								}
							}
						} else {
							quantityAlert = "please enter values from 0 to 59 in Tug3 Minutes";
							check = false;
						}

					} else {
						quantityAlert = "please enter numeric values from 0 to 59 in Tug3 Minutes";
						check = false;
					}
				}
			}

			if (check) {
				Row row23 = sheet.getRow(rowIndex++);
				Cell tugHour4 = row23.getCell((short) 1);
				if (tugHour4 == null || tugHour4.getCellType() == 3) {
					// arrivalReport.setTugBirthTime("0");
				} else {
					if (tugHour4.getCellType() == 0) {
						if (tugHour4.getNumericCellValue() < 24) {
							String tug4Hour;

							tug4Hour = String.valueOf((int) tugHour4.getNumericCellValue());
							if (tug4Hour != null && !tug4Hour.isEmpty()) {
								if (tug4Hour.length() == 1) {
									arrivalReport.setTug4Hour("0" + tug4Hour);
								} else {
									arrivalReport.setTug4Hour(tug4Hour);
								}
							}
						} else {
							quantityAlert = "please enter values from 0 to 23 in Tug4 Hour";
							check = false;
						}

					} else {
						quantityAlert = "please enter numeric values in Tug4 Hour";
						check = false;
					}
				}
			}
			// validation for tug berthingMins
			if (check) {
				Row row24 = sheet.getRow(rowIndex++);
				Cell tug4MinCell = row24.getCell((short) 1);
				if (tug4MinCell == null || tug4MinCell.getCellType() == 3) {
					// arrivalReport.setTugBirthTime(arrivalReport.getTugBirthTime()
					// + ":00");
				} else {
					if (tug4MinCell.getCellType() == 0) {
						if (tug4MinCell.getNumericCellValue() < 60) {
							String tug4Min;

							tug4Min = String.valueOf((int) tug4MinCell.getNumericCellValue());
							if (tug4Min != null && !tug4Min.isEmpty()) {
								if (tug4Min.length() == 1) {
									arrivalReport.setTug4Min("0" + tug4Min);
								} else {
									arrivalReport.setTug4Min(tug4Min);
								}
							}
						} else {
							quantityAlert = "please enter values from 0 to 59 in Tug4 Minutes";
							check = false;
						}

					} else {
						quantityAlert = "please enter numeric values from 0 to 59 in Tug4 Minutes";
						check = false;
					}
				}
			}
			if (quantityAlert == null) {

				alertMsg = vesselArrivalReportDao.checkArrivalDtlIsThere(arrivalReport);
				String displaymsg = "";
				String message = "";
				if (alertMsg == null) {
					String vesselCode = vesselArrivalReportDao.vesselCode(arrivalReport.getVesselName());
					arrivalReport.setVesselCode(vesselCode);
					displaymsg = checkVesselArrivalExists(arrivalReport);
					int tempseq = Integer.parseInt(arrivalReport.getPortSeq()) - 1;

					String tempportid = portCode(arrivalReport.getVoyageId(), tempseq);

					// this condition check for The vessel Arrival previous port
					// already entered or not
					if ("arrivalmsg".equals(displaymsg)) {
						message = "Arrival Report for the previous Port : " + tempportid + ",  Sequence : " + tempseq + ", Voyage : "
								+ arrivalReport.getVoyageId() + " has not been entered.";
						// this condition the vessel previous port is departure
						// or not
					} else if ("departuremsg".equals(displaymsg)) {
						message = "The Departure Report for the previous Port : " + tempportid + ", Voyage : " + arrivalReport.getVoyageId()
								+ ",  Sequence : " + tempseq + " has not been entered.";
						// the vessel report already exsits
					} else if (displaymsg == "arrivalexists") {
						message = "Arrival Details Already Exists";
					}

					if ("".equals(message)) {

						try {
							arrivalReport.setBunkerTypeList(bunkerList);
							vesselArrivalReportDao.insertVesslArrivalReport(arrivalReport);
							alertMsg = "Excel file uploaded successfully";
							
//							Integer refcount = gfsvoyageintegrationDAO.getSyncVoyageCheck();
//							if (refcount != null && refcount > 0) {
//								try {
//									bean = gfsvoyageintegrationDAO.getVoyageSyncDetails(arrivalReport.getVoyageId(),"VesselArrivalReportServiceImpl.redExcelData");// Voyage Sync for AD ports.
//								} catch (Exception e) {
//									e.printStackTrace();
//								}
//							}
						} catch (Exception e) {

						}
					} else {
						alertMsg = message;
					}
				} else {
					alertMsg = "" + alertMsg;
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

	@Override
	public double getBunkerDeptFuelQuantity(VesselArrivalReportBean arrivalReport){
		return vesselArrivalReportDao.getBunkerDeptFuelQuantity(arrivalReport);
	}

	@Override
	public double getBunkerROBDeptFuelQuantity(VesselArrivalReportBean arrivalReport, String bunkerTypeID){
		return vesselArrivalReportDao.getBunkerROBDeptFuelQuantity(arrivalReport, bunkerTypeID);
	}
	
	@Override
	public VesselArrivalReportResultBean search(VesselArrivalReportBean vesselPerf) {
		VesselArrivalReportResultBean resultBean = vesselArrivalReportDao.search(vesselPerf);
		return resultBean;
	}
	
	@Override
	public boolean exportExcel(String exportFilesPath, VesselArrivalReportBean vesselPerf) {

		VesselArrivalReportResultBean resultBean = vesselArrivalReportDao.search(vesselPerf);
		
		
			try {
				String Formcode = "F3521";
				String Exporttype=".xlsx";
				String ExportName="PortProd";
				try {
					// Blank workbook
					//HSSFWorkbook workbook = new HSSFWorkbook();
					SXSSFWorkbook workbook = new SXSSFWorkbook();
					workbook.setCompressTempFiles(true);
					
					XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
					my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
					XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
					my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
					XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
					my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

					XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
					my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
					
					XSSFCellStyle my_style_green = (XSSFCellStyle) workbook.createCellStyle();
					my_style_green.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style_green.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style_green.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style_green.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style_green.setAlignment(my_style.ALIGN_LEFT);

					Font font_green = workbook.createFont();
					font_green.setColor(HSSFColor.GREEN.index);
					font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
					my_style_green.setFont(font_green);
					
					
					XSSFCellStyle my_style_green_right_align = (XSSFCellStyle) workbook.createCellStyle();
					my_style_green_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style_green_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style_green_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style_green_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style_green_right_align.setAlignment(my_style.ALIGN_RIGHT);
					my_style_green_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					font_green.setColor(HSSFColor.GREEN.index);
					font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
					my_style_green_right_align.setFont(font_green);
					
					XSSFCellStyle my_style_red = (XSSFCellStyle) workbook.createCellStyle();
					my_style_red.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style_red.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style_red.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style_red.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style_red.setAlignment(my_style.ALIGN_LEFT);
				
					Font font_red = workbook.createFont();
					font_red.setColor(HSSFColor.RED.index);
					font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
					my_style_red.setFont(font_red);
					
					
					XSSFCellStyle my_style_red_right_align = (XSSFCellStyle) workbook.createCellStyle();
					my_style_red_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style_red_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style_red_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style_red_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style_red_right_align.setAlignment(my_style.ALIGN_RIGHT);
					my_style_red_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					font_red.setColor(HSSFColor.RED.index);
					font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
					my_style_red_right_align.setFont(font_red);
					
					// Create a blank sheet
					//HSSFSheet excelSheet = workbook.createSheet("General Ledger");

					SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("Port Productivity");
					excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
					

					// set main header
					setExcelMainHeader(excelSheet, my_style);

					// set header
					setExceSublHeader(excelSheet, my_style1);
 
					// set Data
					setExcelRows(workbook,excelSheet, resultBean.getSearchList(), my_style1, my_style2, my_style3);


					for (int i = 0; i < 54; i++) {
						excelSheet.autoSizeColumn(i);
					}
					// export excell
					String sFileUrl = writeExcel(workbook, exportFilesPath);
					//objGeneralLedger.setSuccess(true);
					
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);
				} catch (Exception e) {
					//objGeneralLedger.setSuccess(false);
					e.printStackTrace();
				}
				
				
			} catch (DataAccessException e) {
				e.printStackTrace();
			}

		return true;
	}
	
	public void setExcelMainHeader(SXSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow( 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 53));
		Cell cell = row.createCell( 0);
		cell.setCellValue("Port Productivity");
		cell.setCellStyle(my_style);
	}

	public void setExceSublHeader(SXSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow( 2);
			row.setHeight( (short)  350);
			
			int colcount = 0;

			Cell cell1 = row.createCell(colcount++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Vessel");
			
			Cell cell2 = row.createCell(colcount++);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Voyage");

			Cell cell3 = row.createCell(colcount++);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Port");

			Cell cell4 = row.createCell(colcount++);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Port Sequence");

			Cell cell5 = row.createCell(colcount++);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Vessel Flag");

			Cell cell6 = row.createCell(colcount++);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("EOSP On");

			Cell cell7 = row.createCell(colcount++);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Vessel Arrived Pilot Station ON");

			Cell cell8 = row.createCell(colcount++);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Anchored ON");
			
			Cell cell9 = row.createCell(colcount++);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Anchor Away");
			
			Cell cell10 = row.createCell(colcount++);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Pilot On Board ON");

			Cell cell11 = row.createCell(colcount++);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Pilot Away");

			Cell cell12 = row.createCell(colcount++);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Berthed ON");

			Cell cell13 = row.createCell(colcount++);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("Berth Number");
			
			Cell cell14 = row.createCell(colcount++);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("No of Tugs");
			
			Cell cell141 = row.createCell(colcount++);
			cell141.setCellStyle(my_style1);
			cell141.setCellValue("No of Mandatory Tugs on Arrival");
			
			Cell cell142 = row.createCell(colcount++);
			cell142.setCellStyle(my_style1);
			cell142.setCellValue("No of Bow Thrusters on Arrival");
			
			Cell cell15 = row.createCell(colcount++);
			cell15.setCellStyle(my_style1);
			cell15.setCellValue("Arrival Draft FWD");
			
			Cell cell16 = row.createCell(colcount++);
			cell16.setCellStyle(my_style1);
			cell16.setCellValue("Arrival Draft AFT");
			
			Cell cell17 = row.createCell(colcount++);
			cell17.setCellStyle(my_style1);
			cell17.setCellValue("ETD");
			
			Cell cell18 = row.createCell(colcount++);
			cell18.setCellStyle(my_style1);
			cell18.setCellValue("Berthing Delay");
			
			Cell cell19 = row.createCell(colcount++);
			cell19.setCellStyle(my_style1);
			cell19.setCellValue("Departure Date");
			
			Cell cell20 = row.createCell(colcount++);
			cell20.setCellStyle(my_style1);
			cell20.setCellValue("Commenced Loading");
			
			Cell cell21 = row.createCell(colcount++);
			cell21.setCellStyle(my_style1);
			cell21.setCellValue("Completed Loading");
			
			Cell cell22 = row.createCell(colcount++);
			cell22.setCellStyle(my_style1);
			cell22.setCellValue("Commenced Discharge");
			
			Cell cell23 = row.createCell(colcount++);
			cell23.setCellStyle(my_style1);
			cell23.setCellValue("P.O.B for Sailing");
			
			Cell cell24 = row.createCell(colcount++);
			cell24.setCellStyle(my_style1);
			cell24.setCellValue("Vessel Ready For Sailing");

			Cell cell25 = row.createCell(colcount++);
			cell25.setCellStyle(my_style1);
			cell25.setCellValue("Completed Discharge");

			Cell cell26 = row.createCell(colcount++);
			cell26.setCellStyle(my_style1);
			cell26.setCellValue("COSP");

			Cell cell27 = row.createCell(colcount++);
			cell27.setCellStyle(my_style1);
			cell27.setCellValue("Vessel Unberthed");

			Cell cell28 = row.createCell(colcount++);
			cell28.setCellStyle(my_style1);
			cell28.setCellValue("Next Port");

			Cell cell29 = row.createCell(colcount++);
			cell29.setCellStyle(my_style1);
			cell29.setCellValue("Draft Aft");

			Cell cell30 = row.createCell(colcount++);
			cell30.setCellStyle(my_style1);
			cell30.setCellValue("Draft Fwd");

			Cell cell31 = row.createCell(colcount++);
			cell31.setCellStyle(my_style1);
			cell31.setCellValue("ETA Next Port");

			Cell cell32 = row.createCell(colcount++);
			cell32.setCellStyle(my_style1);
			cell32.setCellValue("Speed");

			Cell cell33 = row.createCell(colcount++);
			cell33.setCellStyle(my_style1);
			cell33.setCellValue("Miscellaneous Cost");

			Cell cell34 = row.createCell(colcount++);
			cell34.setCellStyle(my_style1);
			cell34.setCellValue("No of Hatches");

			Cell cell35 = row.createCell(colcount++);
			cell35.setCellStyle(my_style1);
			cell35.setCellValue("Total Hatch Cover Moves");

			Cell cell36 = row.createCell(colcount++);
			cell36.setCellStyle(my_style1);
			cell36.setCellValue("Gearbox");

			Cell cell37 = row.createCell(colcount++);
			cell37.setCellStyle(my_style1);
			cell37.setCellValue("Port Stay");

			Cell cell38 = row.createCell(colcount++);
			cell38.setCellStyle(my_style1);
			cell38.setCellValue("No. Of Auxillaries");

			Cell cell39 = row.createCell(colcount++);
			cell39.setCellStyle(my_style1);
			cell39.setCellValue("Fo Consumption Qty");

			Cell cell40 = row.createCell(colcount++);
			cell40.setCellStyle(my_style1);
			cell40.setCellValue("Go Consumption Qty");

			Cell cell41 = row.createCell(colcount++);
			cell41.setCellStyle(my_style1);
			cell41.setCellValue("Fo Supplied Qty");
			
			Cell cell42 = row.createCell(colcount++);
			cell42.setCellStyle(my_style1);
			cell42.setCellValue("Fo Supplied Rate");
			
			Cell cell43 = row.createCell(colcount++);
			cell43.setCellStyle(my_style1);
			cell43.setCellValue("Go Supplied Qty");
			
			Cell cell44 = row.createCell(colcount++);
			cell44.setCellStyle(my_style1);
			cell44.setCellValue("Go Supplied Rate");
			
			Cell cell4412 = row.createCell(colcount++);
			cell4412.setCellStyle(my_style1);
			cell4412.setCellValue("Week No");
			
			Cell cell441 = row.createCell(colcount++);
			cell441.setCellStyle(my_style1);
			cell441.setCellValue("Idling Time-Post Berthing");
			
			Cell cell4411 = row.createCell(colcount++);
			cell4411.setCellStyle(my_style1);
			cell4411.setCellValue("Sailing  Delay");
			 
			
			Cell cell443 = row.createCell(colcount++);
			cell443.setCellStyle(my_style1);
			//Change the Berth Productivity name to BMPH based on antony request
 			cell443.setCellValue("BMPH");
			
			Cell cell39T1 = row.createCell(colcount++);
			cell39T1.setCellStyle(my_style1);
			cell39T1.setCellValue("Total Laden");
			
			Cell cell3T11 = row.createCell(colcount++);
			cell3T11.setCellStyle(my_style1);
			cell3T11.setCellValue("Total Empty");

			Cell cell45C = row.createCell(colcount++);
			cell45C.setCellStyle(my_style1);
			cell45C.setCellValue("NO. OF CRANES");

			Cell cell46C = row.createCell(colcount++);
			cell46C.setCellStyle(my_style1);
			cell46C.setCellValue("CMPH");

			/*Cell cell3T111 = row.createCell(50);
			cell3T111.setCellStyle(my_style1);
			cell3T111.setCellValue("TOTAL TEUS");*/


		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelRows(SXSSFWorkbook workbook,SXSSFSheet excelSheet, List<VesselArrivalReportBean> searchList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3) {
		int record = 3, sno = 1;

		try {
			
			CellStyle dateCellStyle2 = workbook.createCellStyle();
			DataFormat dataFormat = workbook.createDataFormat();
			short formatN = dataFormat.getFormat("dd/MM/yyyy HH:mm");
			dateCellStyle2.setDataFormat(formatN);
			dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		
			
			SimpleDateFormat dtN = new SimpleDateFormat("dd/MM/yyyy HH:mm");

			for (VesselArrivalReportBean bean : searchList) {
				
				
				Row row = excelSheet.createRow( record++);
				row.setHeight( (short)  350);
				int colcount = 0;
//				for (int i = 0; i < 47; i++) {
//					excelSheet.autoSizeColumn(i);
//				}

				/*Cell cell1 = row.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(bunkerReportBean.getCompany()));*/
				
				Cell cell1 = row.createCell(colcount++);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(bean.getVesselCode()));
				
				Cell cell2 = row.createCell(colcount++);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(bean.getVoyageCode()));
	
				Cell cell3 = row.createCell(colcount++);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(checkNullValue(bean.getPort()));
	
				Cell cell4 = row.createCell(colcount++);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(Integer.parseInt(checkNullValue(bean.getPortSeq())));
	
				Cell cell5 = row.createCell(colcount++);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(checkNullValue(bean.getVesselFlag()));

					 
				Cell cell6 = row.createCell(colcount++);
				cell6.setCellStyle(dateCellStyle2);
				if(bean.getEosp() != null && bean.getEosp() != ""){
					cell6.setCellValue(dtN.parse(String.valueOf(bean.getEosp())));
				}else
					cell6.setCellValue(checkNullValue(bean.getEosp()));
				
				
				Cell cell7 = row.createCell(colcount++);
				cell7.setCellStyle(dateCellStyle2);
				if(bean.getPilotStation() != null && bean.getPilotStation() != ""){
					//Date pilot = format.parse(bean.getPilotStation());
					cell7.setCellValue(dtN.parse(String.valueOf(bean.getPilotStation())));
				}else
					cell7.setCellValue(checkNullValue(bean.getPilotStation()));
	
				
				Cell cell8 = row.createCell(colcount++);
				cell8.setCellStyle(dateCellStyle2);
				if(bean.getAnchored() != null && bean.getAnchored() != ""){
					//Date anchored = format.parse(bean.getAnchored());
					cell8.setCellValue(dtN.parse(String.valueOf(bean.getAnchored())));
				}else
					cell8.setCellValue(checkNullValue(bean.getAnchored()));
				
				
				Cell cell9 = row.createCell(colcount++);
				cell9.setCellStyle(dateCellStyle2);
				if(bean.getAnchoredAway() != null && bean.getAnchoredAway() != ""){
					//Date anchoredAw = format.parse(bean.getAnchoredAway());
					cell9.setCellValue(dtN.parse(String.valueOf(bean.getAnchoredAway())));
				}else
					cell9.setCellValue(checkNullValue(bean.getAnchoredAway()));
				
				
				
				Cell cell10 = row.createCell(colcount++);
				cell10.setCellStyle(dateCellStyle2);
				if(bean.getPilotOnBoard() != null && bean.getPilotOnBoard() != ""){
					//Date piloton = format.parse(bean.getPilotOnBoard());
					cell10.setCellValue(dtN.parse(String.valueOf(bean.getPilotOnBoard())));
				}else
					cell10.setCellValue(checkNullValue(bean.getPilotOnBoard()));
	
				Cell cell11 = row.createCell(colcount++);
				cell11.setCellStyle(dateCellStyle2);
				if(bean.getPilotAway() != null && bean.getPilotAway() != "" && !bean.getPilotAway().equals("") ){
					//Date pilotonAw = format.parse(bean.getPilotAway());
					cell11.setCellValue(dtN.parse(String.valueOf(bean.getPilotAway())));
				}else
					cell11.setCellValue(checkNullValue(bean.getPilotAway()));
				
				
				Cell cell12 = row.createCell(colcount++);
				cell12.setCellStyle(dateCellStyle2);
				if(bean.getBerthed() != null && bean.getBerthed() != ""){
					//Date bethed = format.parse(bean.getBerthed());
					cell12.setCellValue(dtN.parse(String.valueOf(bean.getBerthed())));
				}else
					cell12.setCellValue(checkNullValue(bean.getBerthed()));
	
				Cell cell13 = row.createCell(colcount++);
				cell13.setCellStyle(my_style2);
				cell13.setCellValue(checkNullValue(bean.getBerthNo()));
				
				Cell cell14 = row.createCell(colcount++);
				cell14.setCellStyle(my_style2);
				cell14.setCellValue(Integer.parseInt(checkNullValue(bean.getNoOfTugs())));
				
				cell14 = row.createCell(colcount++);
				cell14.setCellStyle(my_style2);
				cell14.setCellValue(bean.getArrmandtugused());
				
				cell14 = row.createCell(colcount++);
				cell14.setCellStyle(my_style2);
				cell14.setCellValue(bean.getArrbowthrusters());
				
				Cell cell15 = row.createCell(colcount++);
				cell15.setCellStyle(my_style2);
				cell15.setCellValue(Double.parseDouble(checkNullValue(bean.getDraftFwd())));
				
				Cell cell16 = row.createCell(colcount++);
				cell16.setCellStyle(my_style2);
				cell16.setCellValue(Double.parseDouble(checkNullValue(bean.getDraftAwt())));
				
				
				Cell cell17 = row.createCell(colcount++);
				cell17.setCellStyle(dateCellStyle2);
				if(bean.getEtd() != null && bean.getEtd() != ""){
					//Date etd = format.parse(bean.getEtd());
					cell17.setCellValue(dtN.parse(String.valueOf(bean.getEtd())));
				}else
					cell17.setCellValue(checkNullValue(bean.getEtd()));
				
				Cell cell18 = row.createCell(colcount++);
				cell18.setCellStyle(my_style2);
				cell18.setCellValue(Double.parseDouble(checkNullValue(bean.getBerthingDelay())));
				
				Cell cell19 = row.createCell(colcount++);
				cell19.setCellStyle(dateCellStyle2);
				if(bean.getDepartureDate() != null && bean.getDepartureDate() != ""){
					//Date dep = format.parse(bean.getDepartureDate());
					cell19.setCellValue(dtN.parse(String.valueOf(bean.getDepartureDate())));
				}else
					cell19.setCellValue(checkNullValue(bean.getDepartureDate()));
				
				
				Cell cell20 = row.createCell(colcount++);
				cell20.setCellStyle(dateCellStyle2);
				if(bean.getComLoading() != null && bean.getComLoading() != ""){
					//Date coml = format.parse(bean.getComLoading());
					cell20.setCellValue(dtN.parse(String.valueOf(bean.getComLoading())));
				}else
					cell20.setCellValue(checkNullValue(bean.getComLoading()));
				
				
				Cell cell21 = row.createCell(colcount++);
				cell21.setCellStyle(dateCellStyle2);
				if(bean.getCompLoading() != null && bean.getCompLoading() != ""){
					//Date comp = format.parse(bean.getCompLoading());
					cell21.setCellValue(dtN.parse(String.valueOf(bean.getCompLoading())));
				}else
					cell21.setCellValue(checkNullValue(bean.getCompLoading()));
				
				
				Cell cell22 = row.createCell(colcount++);
				cell22.setCellStyle(dateCellStyle2);
				if(bean.getCmDischarged() != null && bean.getCmDischarged() != ""){
					//Date comd = format.parse(bean.getCmDischarged());
					cell22.setCellValue(dtN.parse(String.valueOf(bean.getCmDischarged())));
				}else
					cell22.setCellValue(checkNullValue(bean.getCmDischarged()));
				
				
				Cell cell23 = row.createCell(colcount++);
				cell23.setCellStyle(dateCellStyle2);
				if(bean.getPobForSail() != null && bean.getPobForSail() != ""){
					//Date pob = format.parse(bean.getPobForSail());
					cell23.setCellValue(dtN.parse(String.valueOf(bean.getPobForSail())));
				}else
					cell23.setCellValue(checkNullValue(bean.getPobForSail()));
				
				
				Cell cell24 = row.createCell(colcount++);
				cell24.setCellStyle(dateCellStyle2);
				if(bean.getVesselSail() != null && bean.getVesselSail() != ""){
					//Date vessel = format.parse(bean.getVesselSail());
					cell24.setCellValue(dtN.parse(String.valueOf(bean.getVesselSail())));
				}else
					cell24.setCellValue(checkNullValue(bean.getVesselSail()));
	
				
				Cell cell25 = row.createCell(colcount++);
				cell25.setCellStyle(dateCellStyle2);
				if(bean.getCompDischarge() != null && bean.getCompDischarge() != ""){
					//Date compd = format.parse(bean.getCompDischarge());
					cell25.setCellValue(dtN.parse(String.valueOf(bean.getCompDischarge())));
				}else
					cell25.setCellValue(checkNullValue(bean.getCompDischarge()));
	
				
				Cell cell26 = row.createCell(colcount++);
				cell26.setCellStyle(dateCellStyle2);
				if(bean.getCosp() != null && bean.getCosp() != ""){
					//Date cosp = format.parse(bean.getCosp());
					cell26.setCellValue(dtN.parse(String.valueOf(bean.getCosp())));
				}else
					cell26.setCellValue(checkNullValue(bean.getCosp()));
	
				
				Cell cell27 = row.createCell(colcount++);
				cell27.setCellStyle(dateCellStyle2);
				if(bean.getVesselUnBerth() != null && bean.getVesselUnBerth() != ""){
					//Date unberth = format.parse(bean.getVesselUnBerth());
					cell27.setCellValue(dtN.parse(String.valueOf(bean.getVesselUnBerth())));
				}else
					cell27.setCellValue(checkNullValue(bean.getVesselUnBerth()));
	
				Cell cell28 = row.createCell(colcount++);
				cell28.setCellStyle(my_style2);
				cell28.setCellValue(checkNullValue(bean.getNxtPort()));
	
				Cell cell29 = row.createCell(colcount++);
				cell29.setCellStyle(my_style2);
				cell29.setCellValue(Double.parseDouble(checkNullValue(bean.getDraftAf())));
	
				Cell cell30 = row.createCell(colcount++);
				cell30.setCellStyle(my_style2);
				cell30.setCellValue(Double.parseDouble(checkNullValue(bean.getDraftFw())));
	
				
				Cell cell31 = row.createCell(colcount++);
				cell31.setCellStyle(dateCellStyle2);
				if(bean.getEtaNxtPort() != null && bean.getEtaNxtPort() != ""){
					//Date eta = format.parse(bean.getEtaNxtPort());
					cell31.setCellValue(dtN.parse(String.valueOf(bean.getEtaNxtPort())));
				}else
					cell31.setCellValue(checkNullValue(bean.getEtaNxtPort()));
	
				Cell cell32 = row.createCell(colcount++);
				cell32.setCellStyle(my_style2);
				cell32.setCellValue(Integer.parseInt(checkNullValue(bean.getSpeed())));
	
				Cell cell33 = row.createCell(colcount++);
				cell33.setCellStyle(my_style2);
				cell33.setCellValue(Double.parseDouble(checkNullValue(bean.getMiscCost())));
	
				Cell cell34 = row.createCell(colcount++);
				cell34.setCellStyle(my_style2);
				cell34.setCellValue(Integer.parseInt(checkNullValue(bean.getNoOfHatches())));
	
				Cell cell35 = row.createCell(colcount++);
				cell35.setCellStyle(my_style2);
				if(bean.getTotalHatches() !="" && bean.getTotalHatches() != null){
					cell35.setCellValue(Integer.parseInt(checkNullValue(bean.getTotalHatches()))); 
				}else{
					cell35.setCellValue(checkNullValue(bean.getTotalHatches()));

				}
	
				Cell cell36 = row.createCell(colcount++);
				cell36.setCellStyle(my_style2);
				if(bean.getGearBox() !="" && bean.getGearBox() != null){
					cell36.setCellValue(Integer.parseInt(checkNullValue(bean.getGearBox()))); 
				}else{
					cell36.setCellValue(checkNullValue(bean.getGearBox()));

				}
				cell36.setCellValue(Integer.parseInt(checkNullValue(bean.getGearBox())));
	
				Cell cell37 = row.createCell(colcount++);
				cell37.setCellStyle(my_style2);
				cell37.setCellValue(bean.getPortStay());
	
				Cell cell38 = row.createCell(colcount++);
				cell38.setCellStyle(my_style2);
				cell38.setCellValue(Integer.parseInt(checkNullValue(bean.getAncillaries())));
	
				Cell cell39 = row.createCell(colcount++);
				cell39.setCellStyle(my_style2);
				cell39.setCellValue(Double.parseDouble(checkNullValue(bean.getFoConsumpionQty())));
	
				Cell cell40 = row.createCell(colcount++);
				cell40.setCellStyle(my_style2);
				cell40.setCellValue(Double.parseDouble(checkNullValue(bean.getGoConsumptionQty())));
	
				Cell cell41 = row.createCell(colcount++);
				cell41.setCellStyle(my_style2);
				cell41.setCellValue(Double.parseDouble(checkNullValue(bean.getFoSuppliedQty())));
				
				Cell cell42 = row.createCell(colcount++);
				cell42.setCellStyle(my_style2);
				cell42.setCellValue(Double.parseDouble(checkNullValue(bean.getFoSuppliedRate())));
				
				Cell cell43 = row.createCell(colcount++);
				cell43.setCellStyle(my_style2);
				cell43.setCellValue(Double.parseDouble(checkNullValue(bean.getGoSuppliedQty())));
				
				Cell cell44 = row.createCell(colcount++);
				cell44.setCellStyle(my_style2);
				cell44.setCellValue(Double.parseDouble(checkNullValue(bean.getGoSuppliedRate())));
				
				Cell cell4415 = row.createCell(colcount++);
				cell4415.setCellStyle(my_style2);
				cell4415.setCellValue(bean.getWeekNo());
				
				
				Cell cell441 = row.createCell(colcount++);
				cell441.setCellStyle(my_style2);
				cell441.setCellValue(bean.getIdlePostTime());
				
				Cell cell45 = row.createCell(colcount++);
				cell45.setCellStyle(my_style2);
				cell45.setCellValue(bean.getIdleBerth());
				 
				
				Cell cell46 = row.createCell(colcount++);
				cell46.setCellStyle(my_style2);
				cell46.setCellValue(bean.getBerthProd());
				
				 Cell ce511 = row.createCell(colcount++);
				 ce511.setCellStyle(my_style2);
				ce511.setCellValue(bean.getTotalladen());
					
				Cell  ell511 = row.createCell(colcount++);
				ell511.setCellStyle(my_style2);
				ell511.setCellValue(bean.getTotalmty());

				Cell cell45C = row.createCell(colcount++);
				cell45C.setCellStyle(my_style2);
				cell45C.setCellValue(bean.getCrans() == null ? 0 : bean.getCrans());

				Cell cell46C = row.createCell(colcount++);
				cell46C.setCellStyle(my_style2);
				cell46C.setCellValue(bean.getCmph() == null ? 0 : bean.getCmph());

				/*
				 * Cell ell5111 = row.createCell(50);
				 * ell5111.setCellValue(bean.getTotalTeus());
				 */
			}


		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	 	
	@Override
	public boolean exportExcelForRef(String exportFilesPath, VesselArrivalReportBean vesselPerf) {

		VesselArrivalReportResultBean resultBean = vesselArrivalReportDao.searchForRef(vesselPerf);
		VesselArrivalReportResultBean resultBean1 = vesselArrivalReportDao.searchForRef1(vesselPerf);

			try {
				String Formcode = "F3521";
				String Exporttype=".xlsx";
				String ExportName="PortProdWithCalls";
				
				try {
					// Blank workbook
					//HSSFWorkbook workbook = new HSSFWorkbook();
					SXSSFWorkbook workbook = new SXSSFWorkbook();
					workbook.setCompressTempFiles(true);
					
					XSSFCellStyle my_style = (XSSFCellStyle) workbook.createCellStyle();
					my_style.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
					my_style.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
					XSSFCellStyle my_style1 = (XSSFCellStyle) workbook.createCellStyle();
					my_style1.setBorderLeft(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setBorderRight(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setBorderTop(XSSFCellStyle.BORDER_MEDIUM);
					my_style1.setBorderBottom(XSSFCellStyle.BORDER_MEDIUM);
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
					XSSFCellStyle my_style2 = (XSSFCellStyle) workbook.createCellStyle();
					my_style2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

					XSSFCellStyle my_style3 = (XSSFCellStyle) workbook.createCellStyle();
					my_style3.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style3.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style3.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
					
					XSSFCellStyle my_style_green = (XSSFCellStyle) workbook.createCellStyle();
					my_style_green.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style_green.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style_green.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style_green.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style_green.setAlignment(my_style.ALIGN_LEFT);
					my_style_green.setFillForegroundColor(IndexedColors.GREEN.index);
					my_style_green.setFillPattern(my_style.SOLID_FOREGROUND);
					
					Font font_green = workbook.createFont();
					font_green.setColor(HSSFColor.GREEN.index);
					font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
//					my_style_green.setFont(font_green);
					
					XSSFCellStyle my_style_pink = (XSSFCellStyle) workbook.createCellStyle();
					my_style_pink.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style_pink.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style_pink.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style_pink.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style_pink.setAlignment(my_style.ALIGN_LEFT);
					my_style_pink.setFillForegroundColor(IndexedColors.PINK.index);
					my_style_pink.setFillPattern(my_style.SOLID_FOREGROUND);
					
					Font font_pink = workbook.createFont();
					font_pink.setColor(HSSFColor.PINK.index);
					font_pink.setBoldweight(Font.BOLDWEIGHT_BOLD);
//					my_style_pink.setFont(font_pink);
					
					XSSFCellStyle my_style_green_right_align = (XSSFCellStyle) workbook.createCellStyle();
					my_style_green_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style_green_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style_green_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style_green_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style_green_right_align.setAlignment(my_style.ALIGN_RIGHT);
					my_style_green_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					font_green.setColor(HSSFColor.GREEN.index);
					font_green.setBoldweight(Font.BOLDWEIGHT_BOLD);
					my_style_green_right_align.setFont(font_green);
					
					XSSFCellStyle my_style_red = (XSSFCellStyle) workbook.createCellStyle();
					my_style_red.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style_red.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style_red.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style_red.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style_red.setAlignment(my_style.ALIGN_LEFT);
					my_style_red.setFillForegroundColor(IndexedColors.RED.index);
					my_style_red.setFillPattern(my_style.SOLID_FOREGROUND);
				
					Font font_red = workbook.createFont();
					font_red.setColor(HSSFColor.RED.index);
					font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
//					my_style_red.setFont(font_red);
					
					
					XSSFCellStyle my_style_red_right_align = (XSSFCellStyle) workbook.createCellStyle();
					my_style_red_right_align.setBorderLeft(XSSFCellStyle.BORDER_THIN);
					my_style_red_right_align.setBorderRight(XSSFCellStyle.BORDER_THIN);
					my_style_red_right_align.setBorderTop(XSSFCellStyle.BORDER_THIN);
					my_style_red_right_align.setBorderBottom(XSSFCellStyle.BORDER_THIN);
					my_style_red_right_align.setAlignment(my_style.ALIGN_RIGHT);
					my_style_red_right_align.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
					font_red.setColor(HSSFColor.RED.index);
					font_red.setBoldweight(Font.BOLDWEIGHT_BOLD);
					my_style_red_right_align.setFont(font_red);
					
					// Create a blank sheet
					//HSSFSheet excelSheet = workbook.createSheet("General Ledger");

					SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("Terminal wise Port Productivity Report");
					excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
					
					SXSSFSheet excelSheet1 = (SXSSFSheet) workbook.createSheet("Compiled Productivity Report");
					excelSheet1.setRandomAccessWindowSize(100);// keep 100 rows in memory,
					

				
					// set main header
					setExcelMainHeaderForRef(excelSheet, my_style);

					// set header
					setExceSublHeaderForRef(excelSheet, my_style1);

					for (int i = 0; i < 56; i++) {
						excelSheet.autoSizeColumn(i);
					}
					
					// set Data
					setExcelRowsForRef(workbook,excelSheet, resultBean.getSearchList(), my_style1, my_style2, my_style3,my_style_green,my_style_pink,my_style_red);

				 setExcelMainHeaderForRef1(excelSheet1, my_style);

					// set header
					setExceSublHeaderForRef1(excelSheet1, my_style1);
					
					for (int i = 0; i < 57; i++) {
						excelSheet1.autoSizeColumn(i);
					}
					
					setExcelRowsForRef1(workbook,excelSheet1, resultBean1.getSearchListdata(), my_style1, my_style2, my_style3,my_style_green,my_style_pink,my_style_red);

					// export excell
					String sFileUrl = writeExcelWithCalls(workbook, exportFilesPath);
					//objGeneralLedger.setSuccess(true);
					ExportLogBean exportLogBean = new ExportLogBean();
					exportLogBean.setFormcode(Formcode);
					exportLogBean.setExporttype(Exporttype);
					exportLogBean.setExportName(ExportName);
					exportdao.InsertExportLog(exportLogBean);
					
				} catch (Exception e) {
					//objGeneralLedger.setSuccess(false);
					e.printStackTrace();
				}
				
				
			} catch (DataAccessException e) {
				e.printStackTrace();
			}

		return true;
	}
	
	public void setExcelMainHeaderForRef(SXSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow( 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 55));
		Cell cell = row.createCell( 0);
		cell.setCellValue("MARSALINER VESSELS BERTHING DETAILS TERMINAL WISE");
		cell.setCellStyle(my_style);
	}
	
	public void setExcelMainHeaderForRef1(SXSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow( 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 56));
		Cell cell = row.createCell( 0);
		cell.setCellValue("COMPILED PRODUCTIVITY REPORT FOR MARSALINER VESSELS");
		cell.setCellStyle(my_style);
	}
	
	public void setExceSublHeaderForRef(SXSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow( 2);
			row.setHeight( (short)  350);
			int cellIndex =0;

			Cell cell1 = row.createCell(cellIndex++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NO OF CALLS");
			
			Cell cell2 = row.createCell(cellIndex++);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("VESSEL NAME");

			Cell cell3 = row.createCell(cellIndex++);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("VOYAGE");

			Cell cell4 = row.createCell(cellIndex++);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("PORT");

			Cell cell23 = row.createCell(cellIndex++);
			cell23.setCellStyle(my_style1);
			cell23.setCellValue("NEXT PORT");

			Cell cell5 = row.createCell(cellIndex++);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("BERTH NO");

			Cell cell6 = row.createCell(cellIndex++);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("SERVICE");
			
			Cell cell67 = row.createCell(cellIndex++);
			cell67.setCellStyle(my_style1);
			cell67.setCellValue("WINDOW/NONWIN");
			
			Cell cell66 = row.createCell(cellIndex++);
			cell66.setCellStyle(my_style1);
			cell66.setCellValue("VESSEL OPTR");

			Cell cell7 = row.createCell(cellIndex++);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("ROT#");

			Cell cell8 = row.createCell(cellIndex++);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("ARRIVED(EOSP)");
			
			Cell cell88 = row.createCell(cellIndex++);
			cell88.setCellStyle(my_style1);
			cell88.setCellValue("BERTHING / SHIFTING DELAYS REASON");
			
			Cell cell9 = row.createCell(cellIndex++);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("POB");
			
			Cell cell10 = row.createCell(cellIndex++);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("BERTHED");
			
			Cell cell100 = row.createCell(cellIndex++);
			cell100.setCellStyle(my_style1);
			cell100.setCellValue("WINDOWPORT STAY");
			
			Cell cell101 = row.createCell(cellIndex++);
			cell101.setCellStyle(my_style1);
			cell101.setCellValue("WINDOW MOVES"); 
			
			
			Cell cell13 = row.createCell(cellIndex++);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("MONTH");
			
			Cell cellr13 = row.createCell(cellIndex++);
			cellr13.setCellStyle(my_style1);
			cellr13.setCellValue("COMMENCED LOADING");
			
			Cell cellt13 = row.createCell(cellIndex++);
			cellt13.setCellStyle(my_style1);
			cellt13.setCellValue("COMMENCED DISCHARGE");
			
			
			Cell cellh13 = row.createCell(cellIndex++);
			cellh13.setCellStyle(my_style1);
			cellh13.setCellValue("COMPLETED LOADING");
			
			
			Cell celly13 = row.createCell(cellIndex++);
			celly13.setCellStyle(my_style1);
			celly13.setCellValue("COMPLETED DISCHARGE");

			Cell cell14 = row.createCell(cellIndex++);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("OPS COMMENCED");
			
			Cell cell144 = row.createCell(cellIndex++);
			cell144.setCellStyle(my_style1);
			cell144.setCellValue("OPERATIONAL DELAY REASON");
			
			Cell cell15 = row.createCell(cellIndex++);
			cell15.setCellStyle(my_style1);
			cell15.setCellValue("OPS COMPLETED");
			
			Cell cell17 = row.createCell(cellIndex++);
			cell17.setCellStyle(my_style1);
			cell17.setCellValue("UNBERTHING");
			
			
			Cell cell16 = row.createCell(cellIndex++);
			cell16.setCellStyle(my_style1);
			cell16.setCellValue("COSP / SAILED");
			
			Cell cell166 = row.createCell(cellIndex++);
			cell166.setCellStyle(my_style1);
			cell166.setCellValue("SAILING  DELAY REASON");
			
			Cell cell20 = row.createCell(cellIndex++);
			cell20.setCellStyle(my_style1);
			cell20.setCellValue("DISCHARGE MOVES");
			
			Cell cell21 = row.createCell(cellIndex++);
			cell21.setCellStyle(my_style1);
			cell21.setCellValue("LOAD MOVES");
			
			Cell cell25 = row.createCell(cellIndex++);
			cell25.setCellStyle(my_style1);
			cell25.setCellValue("CRNS");
			
			Cell cell39 = row.createCell(cellIndex++);
			cell39.setCellStyle(my_style1);
			cell39.setCellValue("OTHER REMARKS");
			
			
		
			Cell cell27 = row.createCell(cellIndex++);
			cell27.setCellStyle(my_style1);
			cell27.setCellValue("OUT OF WINDOW");
			
			Cell cell11 = row.createCell(cellIndex++);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("BERTHING DELAY");
			
			
			
			Cell cell22 = row.createCell(cellIndex++);
			cell22.setCellStyle(my_style1);
			cell22.setCellValue("TOTAL MOVES");
			
			Cell cell29 = row.createCell(cellIndex++);
			cell29.setCellStyle(my_style1);
			cell29.setCellValue("EXCESS MOVES");
			
			
			Cell cell30 = row.createCell(cellIndex++);
			cell30.setCellStyle(my_style1);
			cell30.setCellValue("OPS HRS");
			
			
			Cell cell31 = row.createCell(cellIndex++);
			cell31.setCellStyle(my_style1);
			cell31.setCellValue("BERTH STAY");
			
			Cell cell32 = row.createCell(cellIndex++);
			cell32.setCellStyle(my_style1);
			cell32.setCellValue("PORT STAY");
			
			Cell cell35 = row.createCell(cellIndex++);
			cell35.setCellStyle(my_style1);
			//Change the BMPH name to Terminal productivity based on antony request
			cell35.setCellValue("TERMINAL PRODUCTIVITY");
			
			Cell cell36 = row.createCell(cellIndex++);
			cell36.setCellStyle(my_style1);
			cell36.setCellValue("CMPH");
			
			Cell cell336 = row.createCell(cellIndex++);
			cell336.setCellStyle(my_style1);
			cell336.setCellValue("WEEK NO");
			
			Cell cell37 = row.createCell(cellIndex++);
			cell37.setCellStyle(my_style1);
			cell37.setCellValue("IDLING TIME-POST BERTHING");
			
			Cell cell38 = row.createCell(cellIndex++);
			cell38.setCellStyle(my_style1);
			cell38.setCellValue("FINAL SAILING  DELAY");
			
//			Cell cell328 = row.createCell(cellIndex++);
//			cell328.setCellStyle(my_style1);
//			cell328.setCellValue("IDLE TIME AT UNBERTH");
			
			Cell cell391 = row.createCell(cellIndex++);
			cell391.setCellStyle(my_style1);
			//Change the Berth Productivity name to BMPH based on antony request
 			cell391.setCellValue("BMPH");
			
//			Cell cell40 = row.createCell(cellIndex++);
//			cell40.setCellStyle(my_style1);
//			cell40.setCellValue("TERMINAL PRODUCTIVITY");
			
			/*Cell cell3911 = row.createCell(cellIndex++);
			cell3911.setCellStyle(my_style1);
			cell3911.setCellValue("TOTAL LOAD");
			
			Cell cellR11 = row.createCell(cellIndex++);
			cellR11.setCellStyle(my_style1);
			cellR11.setCellValue("TOATL DISCHARGE");*/
			
			Cell cell39T1 = row.createCell(cellIndex++);
			cell39T1.setCellStyle(my_style1);
			cell39T1.setCellValue("LOAD TUES");
			
			Cell cell3T11 = row.createCell(cellIndex++);
			cell3T11.setCellStyle(my_style1);
			cell3T11.setCellValue("DISCHARGE TEUS");
			
			Cell cell3T111 = row.createCell(cellIndex++);
			cell3T111.setCellStyle(my_style1);
			cell3T111.setCellValue("TOTAL TEUS");
			
			Cell cell40d = row.createCell(cellIndex++);
			cell40d.setCellStyle(my_style1);
			cell40d.setCellValue("LOAD LADEN");
			
			 Cell cell3911 = row.createCell(cellIndex++);
			cell3911.setCellStyle(my_style1);
			cell3911.setCellValue("DISCHARGE LADEN");
			
			Cell cellR11 = row.createCell(cellIndex++);
			cellR11.setCellStyle(my_style1);
			cellR11.setCellValue("TOTAL LADEN"); 
			
			Cell cell403 = row.createCell(cellIndex++);
			cell403.setCellStyle(my_style1);
			cell403.setCellValue("LOAD EMPTY");
			
			 Cell cell39r1 = row.createCell(cellIndex++);
			 cell39r1.setCellStyle(my_style1);
			 cell39r1.setCellValue("DISCHARGE EMPTY");
			
			Cell cellRg1 = row.createCell(cellIndex++);
			cellRg1.setCellStyle(my_style1);
			cellRg1.setCellValue("TOTAL EMPTY");
			
			Cell cellRg11 = row.createCell(cellIndex++);
			cellRg11.setCellStyle(my_style1);
			cellRg11.setCellValue("NO OF HATCHES");
			
			Cell cellRg12 = row.createCell(cellIndex++);
			cellRg12.setCellStyle(my_style1);
			cellRg12.setCellValue("TOTAL HATCH COVER MOVES");
			
			Cell cellRg13 = row.createCell(cellIndex++);
			cellRg13.setCellStyle(my_style1);
			cellRg13.setCellValue("GEARBOX");
			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	public void setExceSublHeaderForRef1(SXSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow( 2);
			row.setHeight( (short)  350);
			int cellIndex =0;

			Cell cell1 = row.createCell(cellIndex++);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NO OF CALLS");
			
			Cell cell2 = row.createCell(cellIndex++);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("VESSEL NAME");

			
			Cell cell16 = row.createCell(cellIndex++);
			cell16.setCellStyle(my_style1);
			cell16.setCellValue("VOYAGE NAME");
			
			Cell cell4 = row.createCell(cellIndex++);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("PORT");
			
			Cell cell23 = row.createCell(cellIndex++);
			cell23.setCellStyle(my_style1);
			cell23.setCellValue("NEXT PORT");

			Cell cell5 = row.createCell(cellIndex++);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("BERTH NO");

			Cell cell3 = row.createCell(cellIndex++);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("SERVICE");
			
			Cell cell67 = row.createCell(cellIndex++);
			cell67.setCellStyle(my_style1);
			cell67.setCellValue("WINDOW/NONWIN");
			
			Cell cell66 = row.createCell(cellIndex++);
			cell66.setCellStyle(my_style1);
			cell66.setCellValue("VESSEL OPTR");
			
			Cell cell7 = row.createCell(cellIndex++);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("ROT#");

			Cell cell17 = row.createCell(cellIndex++);
			cell17.setCellStyle(my_style1);
			cell17.setCellValue("ARRIVED(EOSP)");
			
			Cell cell88 = row.createCell(cellIndex++);
			cell88.setCellStyle(my_style1);
			cell88.setCellValue("BERTHING / SHIFTING DELAYS REASON");

			Cell cell231 = row.createCell(cellIndex++);
			cell231.setCellStyle(my_style1);
			cell231.setCellValue("POB");

			Cell cell51 = row.createCell(cellIndex++);
			cell51.setCellStyle(my_style1);
			cell51.setCellValue("BERTHED");
			
			Cell cell100 = row.createCell(cellIndex++);
			cell100.setCellStyle(my_style1);
			cell100.setCellValue("WINDOWPORT STAY");
			
			Cell cell101 = row.createCell(cellIndex++);
			cell101.setCellStyle(my_style1);
			cell101.setCellValue("WINDOW MOVES");
			
			Cell cell13 = row.createCell(cellIndex++);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("MONTH");
			
			Cell cellr13 = row.createCell(cellIndex++);
			cellr13.setCellStyle(my_style1);
			cellr13.setCellValue("COMMENCED LOADING");
			
			Cell cellt13 = row.createCell(cellIndex++);
			cellt13.setCellStyle(my_style1);
			cellt13.setCellValue("COMMENCED DISCHARGE");
			
			
			Cell cellh13 = row.createCell(cellIndex++);
			cellh13.setCellStyle(my_style1);
			cellh13.setCellValue("COMPLETED LOADING");
			
			
			Cell celly13 = row.createCell(cellIndex++);
			celly13.setCellStyle(my_style1);
			celly13.setCellValue("COMPLETED DISCHARGE");
			 

			Cell cell6 = row.createCell(cellIndex++);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("OPS COMMENCED");
			
			Cell cell144 = row.createCell(cellIndex++);
			cell144.setCellStyle(my_style1);
			cell144.setCellValue("OPERATIONAL DELAY REASON");
			
			Cell cell661 = row.createCell(cellIndex++);
			cell661.setCellStyle(my_style1);
			cell661.setCellValue("OPS COMPLETED");

			Cell cell24 = row.createCell(cellIndex++);
			cell24.setCellStyle(my_style1);
			cell24.setCellValue("UNBERTHED");
			
			Cell cell8 = row.createCell(cellIndex++);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("COSP / SAILED");
			
			Cell cell166 = row.createCell(cellIndex++);
			cell166.setCellStyle(my_style1);
			cell166.setCellValue("SAILING  DELAY REASON");
			
			
			Cell cell12 = row.createCell(cellIndex++);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("DISCHARGE MOVES");

			Cell cell131 = row.createCell(cellIndex++);
			cell131.setCellStyle(my_style1);
			cell131.setCellValue("LOAD MOVES");
			
			Cell cell25 = row.createCell(cellIndex++);
			cell25.setCellStyle(my_style1);
			cell25.setCellValue("CRNS");
			
			Cell cell39 = row.createCell(cellIndex++);
			cell39.setCellStyle(my_style1);
			cell39.setCellValue("OTHER REMARKS");
			
			Cell cell27 = row.createCell(cellIndex++);
			cell27.setCellStyle(my_style1);
			cell27.setCellValue("OUT OF WINDOW");
			
			Cell cell9 = row.createCell(cellIndex++);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("BERTHING DELAY");
			
			Cell cell14 = row.createCell(cellIndex++);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("TOTAL MOVES");
			
			Cell cell29 = row.createCell(cellIndex++);
			cell29.setCellStyle(my_style1);
			cell29.setCellValue("EXCESS MOVES");
			
			Cell cell30 = row.createCell(cellIndex++);
			cell30.setCellStyle(my_style1);
			cell30.setCellValue("OPS HRS");
			
			Cell cell10 = row.createCell(cellIndex++);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("BERTH STAY");
			
			Cell cell11 = row.createCell(cellIndex++);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("PORT STAY");
    
			
			Cell cell35 = row.createCell(cellIndex++);
			cell35.setCellStyle(my_style1);
			//Change the BMPH name to Terminal productivity based on antony request
			cell35.setCellValue("TERMINAL PRODUCTIVITY");
			
			Cell cell36 = row.createCell(cellIndex++);
			cell36.setCellStyle(my_style1);
			cell36.setCellValue("CMPH");
			
			Cell cell336 = row.createCell(cellIndex++);
			cell336.setCellStyle(my_style1);
			cell336.setCellValue("WEEK No");
			
			Cell cell37 = row.createCell(cellIndex++);
			cell37.setCellStyle(my_style1);
			cell37.setCellValue("IDLING TIME-POST BERTHING");
			
			Cell cell38 = row.createCell(cellIndex++);
			cell38.setCellStyle(my_style1);
			cell38.setCellValue("FINAL SAILING DELAY");
			
			Cell cell40 = row.createCell(cellIndex++);
 			cell40.setCellStyle(my_style1);
 			cell40.setCellValue("SHIFTING DELAY");
			
//			Cell cell381 = row.createCell(cellIndex++);
//			cell381.setCellStyle(my_style1);
//			cell381.setCellValue("IDLE TIME AT UNBERTH");
			
			Cell cell391 = row.createCell(cellIndex++);
			cell391.setCellStyle(my_style1);
			//Change the Berth Productivity name to BMPH based on antony request
			cell391.setCellValue("BMPH");
			
 			 
			/*Cell cell3911 = row.createCell(cellIndex++);
			cell3911.setCellStyle(my_style1);
			cell3911.setCellValue("TOTAL LOAD");
			
			Cell cellR11 = row.createCell(cellIndex++);
			cellR11.setCellStyle(my_style1);
			cellR11.setCellValue("TOATL DISCHARGE");*/
			
			Cell cell39T1 = row.createCell(cellIndex++);
			cell39T1.setCellStyle(my_style1);
			cell39T1.setCellValue("LOAD TUES");
			
			Cell cell3T11 = row.createCell(cellIndex++);
			cell3T11.setCellStyle(my_style1);
			cell3T11.setCellValue("DISCHARGE TEUS");
			
			Cell cell3T111 = row.createCell(cellIndex++);
			cell3T111.setCellStyle(my_style1);
			cell3T111.setCellValue("TOTAL TEUS");
			
			Cell cell40d = row.createCell(cellIndex++);
			cell40d.setCellStyle(my_style1);
			cell40d.setCellValue("LOAD LADEN");
			
			 Cell cell3911 = row.createCell(cellIndex++);
			cell3911.setCellStyle(my_style1);
			cell3911.setCellValue("DISCHARGE LADEN");
			
			Cell cellR11 = row.createCell(cellIndex++);
			cellR11.setCellStyle(my_style1);
			cellR11.setCellValue("TOTAL LADEN"); 
			
			Cell cell403 = row.createCell(cellIndex++);
			cell403.setCellStyle(my_style1);
			cell403.setCellValue("LOAD EMPTY");
			
			 Cell cell39r1 = row.createCell(cellIndex++);
			 cell39r1.setCellStyle(my_style1);
			 cell39r1.setCellValue("DISCHARGE EMPTY");
			
			Cell cellRg1 = row.createCell(cellIndex++);
			cellRg1.setCellStyle(my_style1);
			cellRg1.setCellValue("TOTAL EMPTY");
			
			Cell cellRg11 = row.createCell(cellIndex++);
			cellRg11.setCellStyle(my_style1);
			cellRg11.setCellValue("NO OF HATCHES");
			
			Cell cellRg12 = row.createCell(cellIndex++);
			cellRg12.setCellStyle(my_style1);
			cellRg12.setCellValue("TOTAL HATCH COVER MOVES");
			
			Cell cellRg13 = row.createCell(cellIndex++);
			cellRg13.setCellStyle(my_style1);
			cellRg13.setCellValue("GEARBOX");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelRowsForRef(SXSSFWorkbook workbook,SXSSFSheet excelSheet, List<VesselArrivalReportBean> searchList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3,XSSFCellStyle my_style_green,XSSFCellStyle my_style_pink, XSSFCellStyle my_style_red) {
		int record = 3, sno = 1;

		try {
			CellStyle dateCellStyle2 = workbook.createCellStyle();
			DataFormat dataFormat = workbook.createDataFormat();
			short formatN = dataFormat.getFormat("dd/MM/yyyy HH:mm");
			dateCellStyle2.setDataFormat(formatN);
			dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		
            SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
            SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
			
			if(searchList != null && !searchList.isEmpty()){
			for (VesselArrivalReportBean bean : searchList) {
				//Row row = excelSheet.createRow((short) record++);
				
				Row row = excelSheet.createRow(record++);

				int colIndex = 0;
				/*for (int i = 0; i < 44; i++) {
					excelSheet.autoSizeColumn(i);
				}*/

				int win = bean.getWinmoves();
				int tot = bean.getTotalMoves();
				int exce = tot - win;
				double ops = bean.getOpshrs();
				double bmph = 0.0;
				if (ops != 0) {
				    bmph = tot / ops; // Division of ops by tot
				}
				// Format the result to have two decimal points
				DecimalFormat df = new DecimalFormat("#.##");
				bmph = Double.parseDouble(df.format(bmph));
				
				Cell cell1 = row.createCell(colIndex++);
				cell1.setCellValue(bean.getSlNo());
				
				Cell cell2 = row.createCell(colIndex++);
				cell2.setCellValue(checkNullValue(bean.getVesselName()));
				
				Cell cell3 = row.createCell(colIndex++);
				cell3.setCellValue(checkNullValue(bean.getVoyageCode()));
				
				Cell cell4 = row.createCell(colIndex++);
				cell4.setCellValue(checkNullValue(bean.getPortCode()));
				
				Cell cell23 = row.createCell(colIndex++);
				cell23.setCellValue(checkNullValue(bean.getNxtPort()));
				
				Cell cell5 = row.createCell(colIndex++);
				cell5.setCellValue(checkNullValue(bean.getBerthNo()));
				
				Cell cell6 = row.createCell(colIndex++);
				cell6.setCellValue(checkNullValue(bean.getService()));
				
				Cell cell67 = row.createCell(colIndex++);
				cell67.setCellValue(checkNullValue(bean.getWfmdt()));
				
				Cell cell66 = row.createCell(colIndex++);
				cell66.setCellValue(checkNullValue(bean.getVesselOptr() ));
				
				Cell cell7 = row.createCell(colIndex++);
				if(bean.getRotationNo() != null && bean.getRotationNo() != "")
					cell7.setCellValue(bean.getRotationNo());
				else
					cell7.setCellValue(0);
				
				Cell cell8 = row.createCell(colIndex++);
				Date inputDate = inputFormat.parse(bean.getArrived());
				String formattedDate = outputFormat.format(inputDate);
				
				if(formattedDate != null && formattedDate != ""){
					cell8.setCellValue(formattedDate);
				}else
					cell8.setCellValue(checkNullValue(formattedDate));
				
				Cell cell69 = row.createCell(colIndex++);
				cell69.setCellValue(checkNullValue(bean.getBerthreson()));
				
				Cell cell9 = row.createCell(colIndex++);
				Date inputDate1 = inputFormat.parse(bean.getPilotboard());
				String formattedDate1 = outputFormat.format(inputDate1);
				if(formattedDate1 != null && formattedDate1 != ""){
					cell9.setCellValue(formattedDate1);
				}else
					cell9.setCellValue(checkNullValue(formattedDate1));
				
				Cell cell10 = row.createCell(colIndex++);
				Date inputDate11 = inputFormat.parse(bean.getBerthed());
				String formattedDate11 = outputFormat.format(inputDate11);
				if(formattedDate11 != null && formattedDate11 != ""){
					cell10.setCellValue(formattedDate11);
				}else
					cell10.setCellValue(checkNullValue(formattedDate11));
				
				Cell cell80 = row.createCell(colIndex++);
				cell80.setCellValue(checkNullValue(bean.getWinportstay()));
				
				Cell cell81 = row.createCell(colIndex++);
				cell81.setCellValue(bean.getWinmoves()); 

				
				Cell cell13 = row.createCell(colIndex++);
				if(bean.getArrivedMonth() != "" && bean.getArrivedMonth() != null)
					cell13.setCellValue(bean.getArrivedMonth());
				else
					cell13.setCellValue(checkNullValue(bean.getArrivedMonth().toString()));  
				
				Cell cell8r1 = row.createCell(colIndex++);
				Date inputDate1111 = inputFormat.parse(bean.getComLoading());
				String formattedDate1111 = outputFormat.format(inputDate1111);
				cell8r1.setCellValue(formattedDate1111);
				
				Cell cellf81 = row.createCell(colIndex++);
				Date inputDate14 = inputFormat.parse(bean.getCmDischarged());
				String formattedDatee = outputFormat.format(inputDate14);
				cellf81.setCellValue(formattedDatee);
 				
				Cell cells81 = row.createCell(colIndex++);
				Date inputDate142 = inputFormat.parse(bean.getCompLoading());
				String formattedDate3e = outputFormat.format(inputDate142);
				cells81.setCellValue(formattedDate3e);
				
				Cell cellh81 = row.createCell(colIndex++);
				Date inputDate1421 = inputFormat.parse(bean.getCompDischarge());
				String formattedDate45 = outputFormat.format(inputDate1421);
				cellh81.setCellValue(formattedDate45);
				
				
				Cell cell14 = row.createCell(colIndex++);
				Date inputDate121 = inputFormat.parse(bean.getOpsCommenced());
				String formattedDate121 = outputFormat.format(inputDate121);
				if(formattedDate121 != null && formattedDate121 != ""){
					cell14.setCellValue(formattedDate121);
				}else
					cell14.setCellValue(checkNullValue(formattedDate121));
				
				Cell cell70 = row.createCell(colIndex++);
				cell70.setCellValue(checkNullValue(bean.getOdremarks()));
				
				Cell cell15 = row.createCell(colIndex++);
				Date inputDate131 = inputFormat.parse(bean.getOpsCompleted());
				String formattedDate131 = outputFormat.format(inputDate131);
				if(formattedDate131 != null && formattedDate131 != ""){
					cell15.setCellValue(formattedDate131);
				}else
					cell15.setCellValue(checkNullValue(formattedDate131));
				
			
				
				Cell cell16 = row.createCell(colIndex++);
				Date inputDate1311 = inputFormat.parse(bean.getVesselUnBerth());
				String formattedDate1311 = outputFormat.format(inputDate1311);
							if(formattedDate1311 != null && formattedDate1311 != ""){
								cell16.setCellValue(formattedDate1311);
							}else
								cell16.setCellValue(checkNullValue(formattedDate1311));
							
							Cell cell17 = row.createCell(colIndex++);
							Date inputDate141 = inputFormat.parse(bean.getUnberth());
							String formattedDate141 = outputFormat.format(inputDate141);
							if(formattedDate141 != null && formattedDate141 != ""){
								cell17.setCellValue(formattedDate141);
							}else
								cell17.setCellValue(checkNullValue(formattedDate141));
							
							Cell cell71 = row.createCell(colIndex++);
							cell71.setCellValue(checkNullValue(bean.getShiftremarks()));
				
				
				Cell cell20 = row.createCell(colIndex++);
				cell20.setCellValue(bean.getDish());
				
				Cell cell21 = row.createCell(colIndex++);
				cell21.setCellValue(bean.getLoading());
				

				Cell cell25 = row.createCell(colIndex++);
				cell25.setCellValue(checkNullValue(bean.getCrans().toString()));
				
				Cell cell27 = row.createCell(colIndex++);
				cell27.setCellValue(bean.getRemarks());
				
				Cell cell36 = row.createCell(colIndex++);
				cell36.setCellValue(bean.getOutofwin());
						
				Cell cell11 = row.createCell(colIndex++);
				if(bean.getBerthingDelay1()>=0 && bean.getBerthingDelay1()<=2){
					cell11.setCellStyle(my_style_green);
				}else if(bean.getBerthingDelay1()>2 && bean.getBerthingDelay1()<=5){
					cell11.setCellStyle(my_style_pink);
				}else if(bean.getBerthingDelay1()>5 ){
					cell11.setCellStyle(my_style_red);
				}else{
					cell11.setCellStyle(my_style2);					
				}
				cell11.setCellValue(bean.getBerthingDelay1());
						
						Cell cell22 = row.createCell(colIndex++);
								cell22.setCellValue(bean.getTotalMoves());
						
								if(exce>0){
									Cell cell29 = row.createCell(colIndex++);
									cell29.setCellValue(tot-win);
								}else{
									Cell cell29 = row.createCell(colIndex++);
									cell29.setCellValue(0);
								}
								
						
						
						
					
							Cell cell31 = row.createCell(colIndex++);
							cell31.setCellValue(bean.getOpshrs());
						
						
						Cell cell18 = row.createCell(colIndex++);
								cell18.setCellValue(bean.getBerthStay());
								
								Cell cell19 = row.createCell(colIndex++);
								cell19.setCellValue(bean.getPortStay());
						
								if(ops==0){
						Cell cell32 = row.createCell(colIndex++);
						cell32.setCellValue(0);
								}else{
							Cell cell32 = row.createCell(colIndex++);
							cell32.setCellValue(bmph);
							
						}
					
						if(bean.getCrans()==0||bmph==0){
							Cell cell35 = row.createCell(colIndex++);
							cell35.setCellValue(0);
						}else{
						Cell cell35 = row.createCell(colIndex++);
						cell35.setCellValue((bmph/bean.getCrans()));
						}
						
						Cell cell3141 = row.createCell(colIndex++);
 						cell3141.setCellValue(bean.getProductWeekNo());
						
						Cell cell311 = row.createCell(colIndex++);
 						cell311.setCellValue(bean.getIdlePostTime());
 						
 						Cell cell411 = row.createCell(colIndex++);
 						cell411.setCellValue(bean.getIdleBerth());
 						
 						Cell cell511 = row.createCell(colIndex++);
 						cell511.setCellValue(bean.getBerthProd());
 						
 						Cell ce511 = row.createCell(colIndex++);
 						ce511.setCellValue(bean.getLoadTeus());
 						
 						Cell  ell511 = row.createCell(colIndex++);
 						ell511.setCellValue(bean.getDischargeTeus());
 						
 						Cell  ell5111 = row.createCell(colIndex++);
 						ell5111.setCellValue(bean.getTotalTeus());
 						
 						Cell  ell511r = row.createCell(colIndex++);
 						ell511r.setCellValue(bean.getLoadladen());
 						
 						Cell  ell51f = row.createCell(colIndex++);
 						ell51f.setCellValue(bean.getDisladen());
 						
 						Cell  ell51g = row.createCell(colIndex++);
 						ell51g.setCellValue(bean.getTotalladen());
 						
 						Cell  ell51v = row.createCell(colIndex++);
 						ell51v.setCellValue(bean.getLoadmty());
 						
 						Cell  ell51d = row.createCell(colIndex++);
 						ell51d.setCellValue(bean.getDismty());
 						
 						Cell  ell51h = row.createCell(colIndex++);
 						ell51h.setCellValue(bean.getTotalmty());
 						
 						Cell cell34 = row.createCell(colIndex++);
 						cell34.setCellValue(Integer.parseInt(checkNullValue(bean.getNoOfHatches())));
 			
 						Cell cell35 = row.createCell(colIndex++);
 						if(bean.getTotalHatches() !="" && bean.getTotalHatches() != null){
 							cell35.setCellValue(Integer.parseInt(checkNullValue(bean.getTotalHatches()))); 
 						}else{
 							cell35.setCellValue(checkNullValue(bean.getTotalHatches()));

 						}
 			
 						Cell cell361 = row.createCell(colIndex++);
 						if(bean.getGearBox() !="" && bean.getGearBox() != null){
 							cell361.setCellValue(Integer.parseInt(checkNullValue(bean.getGearBox()))); 
 						}else{
 							cell361.setCellValue(checkNullValue(bean.getGearBox()));

 						}
 						cell361.setCellValue(Integer.parseInt(checkNullValue(bean.getGearBox())));
 					
				
	
			}
			}


		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	
	
	
	
	
	
	public void setExcelRowsForRef1(SXSSFWorkbook workbook,SXSSFSheet excelSheet, List<VesselArrivalReportBean> searchList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3,XSSFCellStyle my_style_green,XSSFCellStyle my_style_pink, XSSFCellStyle my_style_red) {
		int record = 3, sno = 1;

		try {
			CellStyle dateCellStyle2 = workbook.createCellStyle();
			DataFormat dataFormat = workbook.createDataFormat();
			short formatN = dataFormat.getFormat("dd/MM/yyyy HH:mm");
			dateCellStyle2.setDataFormat(formatN);
			dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);
		
			
			 SimpleDateFormat inputFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"); 
	         SimpleDateFormat outputFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm");
            int slno=1;
            if(searchList != null && !searchList.isEmpty()){
			for (VesselArrivalReportBean bean : searchList) {
				//Row row = excelSheet.createRow((short) record++);
				
				Row row = excelSheet.createRow(record++);

				int colIndex = 0;
			/*	for (int i = 0; i < 44; i++) {
					excelSheet.autoSizeColumn(i);
				}*/

				
				Cell cell1 = row.createCell(colIndex++);
 				cell1.setCellValue(bean.getSlNo());
				
				Cell cell2 = row.createCell(colIndex++);
 				cell2.setCellValue(checkNullValue(bean.getVesselName()));
				
				Cell cell3 = row.createCell(colIndex++);
 				cell3.setCellValue(checkNullValue(bean.getVoyageCode()));
				
				
				Cell cell6 = row.createCell(colIndex++);
 				cell6.setCellValue(checkNullValue(bean.getPortisocode()));
				
				Cell cell23 = row.createCell(colIndex++);
				cell23.setCellValue(checkNullValue(bean.getNxtPort()));
						
				Cell cell5 = row.createCell(colIndex++);
				cell5.setCellValue(checkNullValue(bean.getBerthNo()));
				
				Cell cell27 = row.createCell(colIndex++);
 				cell27.setCellValue(checkNullValue(bean.getService()));
				
				Cell cell67 = row.createCell(colIndex++);
 				cell67.setCellValue(checkNullValue(bean.getWfmdt()));
				
				Cell cell66 = row.createCell(colIndex++);
 			    cell66.setCellValue(checkNullValue(bean.getVesselOptr() ));
				
				
				Cell cell7 = row.createCell(colIndex++);
 						if(bean.getRotationNo() != null && bean.getRotationNo() != "")
							cell7.setCellValue(bean.getRotationNo());
						else
							cell7.setCellValue(0);
				
 						Cell cell8 = row.createCell(colIndex++);
 						Date inputDate = inputFormat.parse(bean.getArrived());
 						String formattedDate = outputFormat.format(inputDate);
 						
 						if(formattedDate != null && formattedDate != ""){
 							cell8.setCellValue(formattedDate);
 						}else
 							cell8.setCellValue(checkNullValue(formattedDate));
				
				Cell cell69 = row.createCell(colIndex++);
 				cell69.setCellValue(checkNullValue(bean.getBerthreson()));
				
 				Cell cell9 = row.createCell(colIndex++);
				Date inputDate1 = inputFormat.parse(bean.getPilotboard());
				String formattedDate1 = outputFormat.format(inputDate1);
				if(formattedDate1 != null && formattedDate1 != ""){
					cell9.setCellValue(formattedDate1);
				}else
					cell9.setCellValue(checkNullValue(formattedDate1));
				
				Cell cell10 = row.createCell(colIndex++);
				Date inputDate11 = inputFormat.parse(bean.getBerthed());
				String formattedDate11 = outputFormat.format(inputDate11);
				if(formattedDate11 != null && formattedDate11 != ""){
					cell10.setCellValue(formattedDate11);
				}else
					cell10.setCellValue(checkNullValue(formattedDate11));
 				
 				
 				Cell cell80 = row.createCell(colIndex++);
 				cell80.setCellValue(checkNullValue(bean.getWinportstay()));
				
				Cell cell81 = row.createCell(colIndex++);
 				cell81.setCellValue(bean.getWinmoves());
				
				
 				Cell cell13 = row.createCell(colIndex++);
					if(bean.getArrivedMonth() != "" && bean.getArrivedMonth() != null)
							cell13.setCellValue(bean.getArrivedMonth());
				else
					cell13.setCellValue(checkNullValue(bean.getArrivedMonth().toString()));
 						
				Cell cell8r1 = row.createCell(colIndex++);
				Date inputDate1111 = inputFormat.parse(bean.getComLoading());
				String formattedDate1111 = outputFormat.format(inputDate1111);
				cell8r1.setCellValue(formattedDate1111);
				
				Cell cellf81 = row.createCell(colIndex++);
				Date inputDate14 = inputFormat.parse(bean.getCmDischarged());
				String formattedDatee = outputFormat.format(inputDate14);
				cellf81.setCellValue(formattedDatee);
 				
				Cell cells81 = row.createCell(colIndex++);
				Date inputDate142 = inputFormat.parse(bean.getCompLoading());
				String formattedDate3e = outputFormat.format(inputDate142);
				cells81.setCellValue(formattedDate3e);
				
				Cell cellh81 = row.createCell(colIndex++);
				Date inputDate1421 = inputFormat.parse(bean.getCompDischarge());
				String formattedDate45 = outputFormat.format(inputDate1421);
				cellh81.setCellValue(formattedDate45);
				
				 
			
				
 						Cell cell14 = row.createCell(colIndex++);
 						Date inputDate121 = inputFormat.parse(bean.getOpsCommenced());
 						String formattedDate121 = outputFormat.format(inputDate121);
 						if(formattedDate121 != null && formattedDate121 != ""){
 							cell14.setCellValue(formattedDate121);
 						}else
 							cell14.setCellValue(checkNullValue(formattedDate121));
				
				Cell cell70 = row.createCell(colIndex++);
 				cell70.setCellValue(checkNullValue(bean.getOdremarks()));
				
 				Cell cell15 = row.createCell(colIndex++);
				Date inputDate131 = inputFormat.parse(bean.getOpsCompleted());
				String formattedDate131 = outputFormat.format(inputDate131);
				if(formattedDate131 != null && formattedDate131 != ""){
					cell15.setCellValue(formattedDate131);
				}else
					cell15.setCellValue(checkNullValue(formattedDate131));
				
				
				Cell cell16 = row.createCell(colIndex++);
				Date inputDate1311 = inputFormat.parse(bean.getVesselUnBerth());
				String formattedDate1311 = outputFormat.format(inputDate1311);
							if(formattedDate1311 != null && formattedDate1311 != ""){
								cell16.setCellValue(formattedDate1311);
							}else
								cell16.setCellValue(checkNullValue(formattedDate1311));
				
							Cell cell17 = row.createCell(colIndex++);
							Date inputDate141 = inputFormat.parse(bean.getUnberth());
							String formattedDate141 = outputFormat.format(inputDate141);
							if(formattedDate141 != null && formattedDate141 != ""){
								cell17.setCellValue(formattedDate141);
							}else
								cell17.setCellValue(checkNullValue(formattedDate141));
				
				Cell cell71 = row.createCell(colIndex++);
 				cell71.setCellValue(checkNullValue(bean.getShiftremarks()));
				
 				
 				Cell cell20 = row.createCell(colIndex++);
 				cell20.setCellValue(bean.getDismoves());
				
				Cell cell21 = row.createCell(colIndex++);
 				cell21.setCellValue(bean.getLoadmoves());
				
				Cell cell25 = row.createCell(colIndex++);
 				 cell25.setCellValue(bean.getScrans());
						
				Cell cell271 = row.createCell(colIndex++);
 				cell271.setCellValue(bean.getRemarks());
				
				Cell cell277 = row.createCell(colIndex++);
 				cell277.setCellValue(bean.getOutofwin());
				
				Cell cell11 = row.createCell(colIndex++);
				if(bean.getBerthingDelay1()>=0 && bean.getBerthingDelay1()<=2){
					cell11.setCellStyle(my_style_green);
				}else if(bean.getBerthingDelay1()>2 && bean.getBerthingDelay1()<=5){
					cell11.setCellStyle(my_style_pink);
				}else if(bean.getBerthingDelay1()>5 ){
					cell11.setCellStyle(my_style_red);
				}else{
					cell11.setCellStyle(my_style2);					
				}
				cell11.setCellValue(bean.getBerthingDelay1());
				
				
				Cell cell22 = row.createCell(colIndex++);
 				cell22.setCellValue(bean.getTotalMoves());
				
			
				Cell cell29 = row.createCell(colIndex++);
 				cell29.setCellValue(bean.getExcessmoves());
 				
 				Cell cell31 = row.createCell(colIndex++);
 				cell31.setCellValue(bean.getOpshrs());
				
				Cell cell18 = row.createCell(colIndex++);
 				cell18.setCellValue(bean.getBerthStay());
				
				Cell cell19 = row.createCell(colIndex++);
 				cell19.setCellValue(bean.getPortStay());
				  
				
				Cell cell32 = row.createCell(colIndex++);
 				cell32.setCellValue(bean.getBmph());
				
				Cell cell33 = row.createCell(colIndex++);
 				cell33.setCellValue(bean.getCmph());
				
				Cell cell3141 = row.createCell(colIndex++);
			    cell3141.setCellValue(bean.getProductWeekNo());
				
				
				Cell cell311 = row.createCell(colIndex++);
				cell311.setCellValue(bean.getIdlePostTime());
					
				Cell cell411 = row.createCell(colIndex++);
				cell411.setCellValue(bean.getIdleBerth()); 
				
				Cell cell5w11 = row.createCell(colIndex++);
				cell5w11.setCellValue(bean.getShiftingDelay());
					
				Cell cell511 = row.createCell(colIndex++);
				cell511.setCellValue(bean.getBerthProd());
				 
				Cell ce511 = row.createCell(colIndex++);
				ce511.setCellValue(bean.getLoadTeus());
				
				Cell  ell511 = row.createCell(colIndex++);
				ell511.setCellValue(bean.getDischargeTeus());
				
				Cell  ell5111 = row.createCell(colIndex++);
				ell5111.setCellValue(bean.getTotalTeus());
				
				
				Cell  ell511r = row.createCell(colIndex++);
					ell511r.setCellValue(bean.getLoadladen());
					
					Cell  ell51f = row.createCell(colIndex++);
					ell51f.setCellValue(bean.getDisladen());
					
					Cell  ell51g = row.createCell(colIndex++);
					ell51g.setCellValue(bean.getTotalladen());
					
					Cell  ell51v = row.createCell(colIndex++);
					ell51v.setCellValue(bean.getLoadmty());
					
					Cell  ell51d = row.createCell(colIndex++);
					ell51d.setCellValue(bean.getDismty());
					
					Cell  ell51h = row.createCell(colIndex++);
					ell51h.setCellValue(bean.getTotalmty());
					
					Cell cell34 = row.createCell(colIndex++);
					cell34.setCellValue(Integer.parseInt(checkNullValue(bean.getNoOfHatches())));
		
					Cell cell35 = row.createCell(colIndex++);
					if(bean.getTotalHatches() !="" && bean.getTotalHatches() != null){
						cell35.setCellValue(Integer.parseInt(checkNullValue(bean.getTotalHatches()))); 
					}else{
						cell35.setCellValue(checkNullValue(bean.getTotalHatches()));

					}
		
					Cell cell361 = row.createCell(colIndex++);
					if(bean.getGearBox() !="" && bean.getGearBox() != null){
						cell361.setCellValue(Integer.parseInt(checkNullValue(bean.getGearBox()))); 
					}else{
						cell361.setCellValue(checkNullValue(bean.getGearBox()));

					}
					cell361.setCellValue(Integer.parseInt(checkNullValue(bean.getGearBox())));
					

				   
			}
            }

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String checkNullValue(String value) {
		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null") || value.trim() == "") {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value.trim();
	}
	
	private String writeExcel(SXSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/PortProd.xlsx";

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
			url = path + "/PortProd.xlsx";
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
	
	private String writeExcelWithCalls(SXSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/PortProdWithCalls.xlsx";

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
			url = path + "/PortProdWithCalls.xlsx";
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
	
	@Override
	public String checkEstimateApproved(String arrivalId) {
		return vesselArrivalReportDao.checkEstimateApproved(arrivalId );
		 
	}
	
	@Override
	public VesselArrivalReportResultBean checkDeparture(VesselArrivalReportBean bean) {
		return vesselArrivalReportDao.checkDeparture(bean);
	}
	
	
	@Override
	public VesselArrivalReportResultBean sendMail(VesselArrivalReportResultBean departureReport, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.sendMail(departureReport,request);
	}

	@Override
	public VesselArrivalReportResultBean approveLevel1(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.approveLevel1(crreqid,request);
	}

	@Override
	public VesselArrivalReportResultBean rejectLevel1(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.rejectLevel1(crreqid,request);
	}

	@Override
	public VesselArrivalReportResultBean approveLevel2(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.approveLevel2(crreqid,request);
	}

	@Override
	public VesselArrivalReportResultBean rejectLevel2(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.rejectLevel2(crreqid,request);
	}
	@Override
	public EstimatesResultBean approveEstimates(Estimates estimates, String string) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.approveEstimates(estimates,string);
	}

	@Override
	public EstimatesResultBean approveestimatesCharterHireCost(Estimates estimates) {
		// TODO Auto-generated method stub
		return   vesselArrivalReportDao.approveestimatesCharterHireCost(estimates);
	}

	@Override
	public EstimatesResultBean approveestimatesBunkerFOCost(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.approveestimatesBunkerFOCost(estimates);
	}

	@Override
	public EstimatesResultBean approveestimatesBunkerGOCost(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.approveestimatesBunkerGOCost(estimates);
	}

	@Override
	public EstimatesResultBean PortCostEstimatePass(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.PortCostEstimatePass(estimates);
	}

	@Override
	public List<VesselArrivalReportBean> getVesselarrlist() throws Exception {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.getVesselarrlist();
	}

	@Override
	public VesselArrivalReportResultBean approve1(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.approve1(crreqid, request);
	}

	@Override
	public VesselArrivalReportResultBean approve2(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.approve2(crreqid, request);
	}

	@Override
	public VesselArrivalReportResultBean resendMail(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.resendMail(crreqid,request);
	}

	@Override
	public VesselArrivalReportResultBean editArrival(Integer crreqid) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.editArrival(crreqid);
	}

	@Override
	public VesselArrivalReportResultBean approveLevelManual(VesselArrivalReportBean bean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.approveLevelManual(bean,request);
	}

	@Override
	public VesselArrivalReportResultBean rejectLevelManual(VesselArrivalReportBean bean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.rejectLevelManual(bean,request);
	}

	@Override
	public VesselArrivalReportResultBean approveLevel2Manual(VesselArrivalReportBean bean, VesselArrivalReportBean bean2, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.approveLevel2Manual(bean,bean2,request);
	}

	@Override
	public VesselArrivalReportResultBean rejectLevel2Manual(VesselArrivalReportBean bean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.rejectLevel2Manual(bean,request);
	}

	@Override
	public VesselArrivalReportResultBean viewArrival(Integer crreqid) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.viewArrival(crreqid);
	}

	@Override
	public VesselArrivalReportBean getVesselArrivalReportlog(String arrival_id) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.getVesselArrivalReportlog(arrival_id);
	}

	@Override
	public int logcount(String arrival_id) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.logcount(arrival_id);
	}

	@Override
	public EstimatesResultBean approveestimatesCharterHireCostJVPOSTING(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.approveestimatesCharterHireCostJVPOSTING(estimates);
	}

	@Override
	public EstimatesResultBean approveestimatesBunkerFOCostJVPOSTING(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.approveestimatesBunkerFOCostJVPOSTING(estimates);
	}

	@Override
	public EstimatesResultBean approveestimatesBunkerGOCostJVPOSTING(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.approveestimatesBunkerGOCostJVPOSTING(estimates);
	}

	@Override
	public EstimatesResultBean PortCostEstimatePassJVPOSTING(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.PortCostEstimatePassJVPOSTING(estimates);
	}

	@Override
	public VesselArrivalReportResultBean finalreject(VesselArrivalReportBean bean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.finalreject(bean,request);
	}
	
	@Override
	public VesselArrivalReportResultBean approveLevel2ManualAgentMailSent(VesselArrivalReportBean bean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.approveLevel2ManualAgentMailSent(bean,request);
	}

	@Override
	public VesselArrivalReportResultBean approveestimatesCharterBunkerFoBunkerGoPortCost(Estimates estimates) {
		// TODO Auto-generated method stub
		return   vesselArrivalReportDao.approveestimatesCharterBunkerFoBunkerGoPortCost(estimates);
	}

	@Override
	public VesselArrivalReportResultBean getchartSearch(VesselArrivalReportBean vesselPerf) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.getchartSearch(vesselPerf);
	}

	@Override
	public VesselArrivalReportResultBean vesselListByPort(String port) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.vesselListByPort(port);
	}

	@Override
	public VesselArrivalReportResultBean getCompiledChartSearch(VesselArrivalReportBean vesselPerf) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.getCompiledChartSearch(vesselPerf);
	}

	@Override
	public VesselArrivalReportResultBean getWorstPerformerChart(VesselArrivalReportBean vesselPerf) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.getWorstPerformerChart(vesselPerf);
	}

	@Override
	public VesselArrivalReportResultBean voyageListbyTimeframe(String vesselCode, String fromDate, String toDate) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.voyageListbyTimeframe(vesselCode,fromDate,toDate);
	}

	@Override
	public String checkOnHire(String voyageId) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.checkOnHire(voyageId);
	}
	
	@Override
	public boolean isPreviousVoyageCompleted(String currentVoyageId) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.isPreviousVoyageCompleted(currentVoyageId);
	}
	
	@Override
	public String getPreviousVoyage(String currentVoyageId) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.getPreviousVoyage(currentVoyageId);
	}
	
	
}
