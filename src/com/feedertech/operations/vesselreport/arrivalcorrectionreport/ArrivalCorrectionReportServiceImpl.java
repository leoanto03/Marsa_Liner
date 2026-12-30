package com.feedertech.operations.vesselreport.arrivalcorrectionreport;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CreationHelper;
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
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.Integration.GFSVoyageIntegrationDAO;
import com.feedertech.finance.controlscreen.Integration.GFSVoyageIntegrationResultBean;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;

@Transactional
@Service
public class ArrivalCorrectionReportServiceImpl implements IArrivalCorrectionReportService {

	@Autowired
	IArrivalCorrectionReportDao vesselArrivalReportDao;

	@Autowired
	CommonUtilityDAO commonDao;
	
	@Autowired
	GFSVoyageIntegrationDAO gfsvoyageintegrationDAO;
	
	@Override
	public ArrivalCorrectionReportResultBean getVesselList(boolean isAgent, String userPort) {
		ArrivalCorrectionReportResultBean resultBean = vesselArrivalReportDao.getVesselList(isAgent, userPort);
		return resultBean;
	}

	@Override
	public ArrivalCorrectionReportResultBean getVoyageList(String vesselCode, boolean isAgent, String userPort) {
		ArrivalCorrectionReportResultBean resultBean = vesselArrivalReportDao.getVoyageList(vesselCode, isAgent, userPort);
		return resultBean;
	}

	@Override
	public ArrivalCorrectionReportResultBean getPortList(String voyageId, boolean isAgent, String portList) {
		ArrivalCorrectionReportResultBean resultBean = vesselArrivalReportDao.getPortList(voyageId, isAgent, portList);
		return resultBean;
	}

	@Override
	public ArrivalCorrectionReportResultBean getArrivalReportList(ArrivalCorrectionReportBean arrivalReport, boolean isAgent, String userPort) {
		ArrivalCorrectionReportResultBean resultBean = vesselArrivalReportDao.getArrivalReportList(arrivalReport, isAgent, userPort);
		return resultBean;
	}

	@Override
	public List<Integer> getContainerList(ArrivalCorrectionReportBean arrivalReport) {
		List<Integer> containerList = vesselArrivalReportDao.getContainerList(arrivalReport);
		return containerList;
	}

	@Override
	public List<BunkerTypeBean> getBunkerTypeList() {
		List<BunkerTypeBean> bunkerTypeList = vesselArrivalReportDao.getBunkerTypeList();
		return bunkerTypeList;
	}

	@Override
	public ArrivalCorrectionReportResultBean insertVesslArrivalReport(ArrivalCorrectionReportBean vesselArrivalReport) {
		ArrivalCorrectionReportResultBean resultBean = vesselArrivalReportDao.insertVesslArrivalReport(vesselArrivalReport);
		return resultBean;
	}
	
	@Override
	public ArrivalCorrectionReportResultBean insertVesslArrivalReportCr(ArrivalCorrectionReportBean vesselArrivalReport) {
		ArrivalCorrectionReportResultBean resultBean = vesselArrivalReportDao.insertVesslArrivalReportCr(vesselArrivalReport);
		return resultBean;
	}

	@Override
	public ArrivalCorrectionReportBean getVesselArrivalReport(String vesselArrivalid) {
		ArrivalCorrectionReportBean vesselArrivalReport = vesselArrivalReportDao.getVesselArrivalReport(vesselArrivalid);
		vesselArrivalReport.setCompany(commonDao.getCompanyByVoyage(vesselArrivalReport.getVoyageId()));
		return vesselArrivalReport;
	}

	@Override
	public ArrivalCorrectionReportResultBean updateVesselArrivalReport(ArrivalCorrectionReportBean vesselArrivalReport) {
		ArrivalCorrectionReportResultBean resultBean = vesselArrivalReportDao.updateVesselArrivalReport(vesselArrivalReport);
		return resultBean;
	}

	@Override
	public ArrivalCorrectionReportResultBean deleteVesselarrival(String arrivalId, String userId) {
		ArrivalCorrectionReportResultBean resultBean = vesselArrivalReportDao.deleteVesselarrival(arrivalId, userId);
		return resultBean;
	}

	@Override
	public ArrivalCorrectionReportBean getAddDetails(ArrivalCorrectionReportBean arrivalReport) {
		ArrivalCorrectionReportBean reportBean = vesselArrivalReportDao.getAddDetails(arrivalReport);
		if(arrivalReport.getVoyageId()!=null && !arrivalReport.getVesselCode().trim().isEmpty()){
//			String voyageArr[]=arrivalReport.getVoyageId().split("-");
			reportBean.setCompany(commonDao.getCompanyByVoyage(arrivalReport.getVoyageId()));;
		}
		return reportBean;
	}

	@Override
	public String checkVesselArrivalExists(ArrivalCorrectionReportBean vesselArrivalReport) {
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
		ArrivalCorrectionReportBean arrivalReport = new ArrivalCorrectionReportBean();
		arrivalReport.setCreatedBy(createdBy);
		List<ArrivalBunkerTypeBean> bunkerList = new ArrayList<ArrivalBunkerTypeBean>();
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
				List<String> bunkerIdList = new ArrayList<String>();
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
//									bean = gfsvoyageintegrationDAO.getVoyageSyncDetails(arrivalReport.getVoyageId(),"ArrivalCorrectionReportServiceImpl.redExcelData");// Voyage Sync for AD ports.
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
	public double getBunkerDeptFuelQuantity(ArrivalCorrectionReportBean arrivalReport){
		return vesselArrivalReportDao.getBunkerDeptFuelQuantity(arrivalReport);
	}
	
	@Override
	public ArrivalCorrectionReportResultBean search(ArrivalCorrectionReportBean vesselPerf) {
		ArrivalCorrectionReportResultBean resultBean = vesselArrivalReportDao.search(vesselPerf);
		return resultBean;
	}
	
	@Override
	public boolean exportExcel(String exportFilesPath, ArrivalCorrectionReportBean vesselPerf) {

		ArrivalCorrectionReportResultBean resultBean = vesselArrivalReportDao.search(vesselPerf);
			try {
				
				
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

					for (int i = 0; i < 14; i++) {
						excelSheet.autoSizeColumn(i);
					}
					
					// set Data
					setExcelRows(workbook,excelSheet, resultBean.getSearchList(), my_style1, my_style2, my_style3);

					

					// export excell
					String sFileUrl = writeExcel(workbook, exportFilesPath);
					//objGeneralLedger.setSuccess(true);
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
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 43));
		Cell cell = row.createCell( 0);
		cell.setCellValue("Port Productivity");
		cell.setCellStyle(my_style);
	}

	public void setExceSublHeader(SXSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow( 2);
			row.setHeight( (short)  350);

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Vessel");
			
			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Voyage");

			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Port");

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Port Sequence");

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("Vessel Flag");

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("EOSP On");

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Vessel Arrived Pilot Station ON");

			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Anchored ON");
			
			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Anchor Away");
			
			Cell cell10 = row.createCell(9);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("Pilot On Board ON");

			Cell cell11 = row.createCell(10);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("Pilot Away");

			Cell cell12 = row.createCell(11);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("Berthed ON");

			Cell cell13 = row.createCell(12);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("Berth Number");
			
			Cell cell14 = row.createCell(13);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("No of Tugs");
			
			Cell cell15 = row.createCell(14);
			cell15.setCellStyle(my_style1);
			cell15.setCellValue("Arrival Draft FWD");
			
			Cell cell16 = row.createCell(15);
			cell16.setCellStyle(my_style1);
			cell16.setCellValue("Arrival Draft AFT");
			
			Cell cell17 = row.createCell(16);
			cell17.setCellStyle(my_style1);
			cell17.setCellValue("ETD");
			
			Cell cell18 = row.createCell(17);
			cell18.setCellStyle(my_style1);
			cell18.setCellValue("Berthing Delay");
			
			Cell cell19 = row.createCell(18);
			cell19.setCellStyle(my_style1);
			cell19.setCellValue("Departure Date");
			
			Cell cell20 = row.createCell(19);
			cell20.setCellStyle(my_style1);
			cell20.setCellValue("Commenced Loading");
			
			Cell cell21 = row.createCell(20);
			cell21.setCellStyle(my_style1);
			cell21.setCellValue("Completed Loading");
			
			Cell cell22 = row.createCell(21);
			cell22.setCellStyle(my_style1);
			cell22.setCellValue("Commenced Discharge");
			
			Cell cell23 = row.createCell(22);
			cell23.setCellStyle(my_style1);
			cell23.setCellValue("P.O.B for Sailing");
			
			Cell cell24 = row.createCell(23);
			cell24.setCellStyle(my_style1);
			cell24.setCellValue("Vessel Ready For Sailing");

			Cell cell25 = row.createCell(24);
			cell25.setCellStyle(my_style1);
			cell25.setCellValue("Completed Discharge");

			Cell cell26 = row.createCell(25);
			cell26.setCellStyle(my_style1);
			cell26.setCellValue("COSP");

			Cell cell27 = row.createCell(26);
			cell27.setCellStyle(my_style1);
			cell27.setCellValue("Vessel Unberthed");

			Cell cell28 = row.createCell(27);
			cell28.setCellStyle(my_style1);
			cell28.setCellValue("Next Port");

			Cell cell29 = row.createCell(28);
			cell29.setCellStyle(my_style1);
			cell29.setCellValue("Draft Aft");

			Cell cell30 = row.createCell(29);
			cell30.setCellStyle(my_style1);
			cell30.setCellValue("Draft Fwd");

			Cell cell31 = row.createCell(30);
			cell31.setCellStyle(my_style1);
			cell31.setCellValue("ETA Next Port");

			Cell cell32 = row.createCell(31);
			cell32.setCellStyle(my_style1);
			cell32.setCellValue("Speed");

			Cell cell33 = row.createCell(32);
			cell33.setCellStyle(my_style1);
			cell33.setCellValue("Miscellaneous Cost");

			Cell cell34 = row.createCell(33);
			cell34.setCellStyle(my_style1);
			cell34.setCellValue("No of Hatches");

			Cell cell35 = row.createCell(34);
			cell35.setCellStyle(my_style1);
			cell35.setCellValue("Total Hatch Cover Moves");

			Cell cell36 = row.createCell(35);
			cell36.setCellStyle(my_style1);
			cell36.setCellValue("Gearbox");

			Cell cell37 = row.createCell(36);
			cell37.setCellStyle(my_style1);
			cell37.setCellValue("Port Stay");

			Cell cell38 = row.createCell(37);
			cell38.setCellStyle(my_style1);
			cell38.setCellValue("No. Of Auxillaries");

			Cell cell39 = row.createCell(38);
			cell39.setCellStyle(my_style1);
			cell39.setCellValue("Fo Consumption Qty");

			Cell cell40 = row.createCell(39);
			cell40.setCellStyle(my_style1);
			cell40.setCellValue("Go Consumption Qty");

			Cell cell41 = row.createCell(40);
			cell41.setCellStyle(my_style1);
			cell41.setCellValue("Fo Supplied Qty");
			
			Cell cell42 = row.createCell(41);
			cell42.setCellStyle(my_style1);
			cell42.setCellValue("Fo Supplied Rate");
			
			Cell cell43 = row.createCell(42);
			cell43.setCellStyle(my_style1);
			cell43.setCellValue("Go Supplied Qty");
			
			Cell cell44 = row.createCell(43);
			cell44.setCellStyle(my_style1);
			cell44.setCellValue("Go Supplied Rate");


		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelRows(SXSSFWorkbook workbook,SXSSFSheet excelSheet, List<ArrivalCorrectionReportBean> searchList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3) {
		int record = 3, sno = 1;

		try {
			DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
			
			CreationHelper createHelper = workbook.getCreationHelper();
			CellStyle dateCellStyle2 = workbook.createCellStyle();
			dateCellStyle2.setDataFormat(
			createHelper.createDataFormat().getFormat("dd-MM-yyyy"));
			dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			for (ArrivalCorrectionReportBean bean : searchList) {
				Row row = excelSheet.createRow( record++);
				row.setHeight( (short)  350);
				for (int i = 0; i < 44; i++) {
					excelSheet.autoSizeColumn(i);
				}

				/*Cell cell1 = row.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(bunkerReportBean.getCompany()));*/
				
				Cell cell1 = row.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(checkNullValue(bean.getVesselCode()));
				
				Cell cell2 = row.createCell(1);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(bean.getVoyageCode()));
	
				Cell cell3 = row.createCell(2);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(checkNullValue(bean.getPort()));
	
				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(checkNullValue(bean.getPortSeq()));
	
				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(checkNullValue(bean.getVesselFlag()));
				
				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style2);
				if(bean.getEosp() != null && bean.getEosp() != ""){
					//Date eosp = format.parse(bean.getEosp());
					cell6.setCellValue(bean.getEosp());
				}else
					cell6.setCellValue(checkNullValue(bean.getEosp()));
				
				
				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style2);
				if(bean.getPilotStation() != null && bean.getPilotStation() != ""){
					//Date pilot = format.parse(bean.getPilotStation());
					cell7.setCellValue(bean.getPilotStation());
				}else
					cell7.setCellValue(checkNullValue(bean.getPilotStation()));
	
				
				Cell cell8 = row.createCell(7);
				cell8.setCellStyle(my_style2);
				if(bean.getAnchored() != null && bean.getAnchored() != ""){
					//Date anchored = format.parse(bean.getAnchored());
					cell8.setCellValue(bean.getAnchored());
				}else
					cell8.setCellValue(checkNullValue(bean.getAnchored()));
				
				
				Cell cell9 = row.createCell(8);
				cell9.setCellStyle(my_style2);
				if(bean.getAnchoredAway() != null && bean.getAnchoredAway() != ""){
					//Date anchoredAw = format.parse(bean.getAnchoredAway());
					cell9.setCellValue(bean.getAnchoredAway());
				}else
					cell9.setCellValue(checkNullValue(bean.getAnchoredAway()));
				
				
				
				Cell cell10 = row.createCell(9);
				cell10.setCellStyle(my_style2);
				if(bean.getPilotOnBoard() != null && bean.getPilotOnBoard() != ""){
					//Date piloton = format.parse(bean.getPilotOnBoard());
					cell10.setCellValue(bean.getPilotOnBoard());
				}else
					cell10.setCellValue(checkNullValue(bean.getPilotOnBoard()));
	
				Cell cell11 = row.createCell(10);
				cell11.setCellStyle(my_style2);
				if(bean.getPilotAway() != "" && bean.getPilotAway() != null){
					//Date pilotonAw = format.parse(bean.getPilotAway());
					cell11.setCellValue(bean.getPilotAway());
				}else
					cell11.setCellValue(checkNullValue(bean.getPilotAway()));
				
				
				Cell cell12 = row.createCell(11);
				cell12.setCellStyle(my_style2);
				if(bean.getBerthed() != null && bean.getBerthed() != ""){
					//Date bethed = format.parse(bean.getBerthed());
					cell12.setCellValue(bean.getBerthed());
				}else
					cell12.setCellValue(checkNullValue(bean.getBerthed()));
	
				Cell cell13 = row.createCell(12);
				cell13.setCellStyle(my_style2);
				cell13.setCellValue(checkNullValue(bean.getBerthNo()));
				
				Cell cell14 = row.createCell(13);
				cell14.setCellStyle(my_style2);
				cell14.setCellValue(checkNullValue(bean.getNoOfTugs()));
				
				Cell cell15 = row.createCell(14);
				cell15.setCellStyle(my_style2);
				cell15.setCellValue(checkNullValue(bean.getDraftFwd()));
				
				Cell cell16 = row.createCell(15);
				cell16.setCellStyle(my_style2);
				cell16.setCellValue(checkNullValue(bean.getDraftAwt()));
				
				
				Cell cell17 = row.createCell(16);
				cell17.setCellStyle(my_style2);
				if(bean.getEtd() != null && bean.getEtd() != ""){
					//Date etd = format.parse(bean.getEtd());
					cell17.setCellValue(bean.getEtd());
				}else
					cell17.setCellValue(checkNullValue(bean.getEtd()));
				
				Cell cell18 = row.createCell(17);
				cell18.setCellStyle(my_style2);
				cell18.setCellValue(checkNullValue(bean.getBerthingDelay()));
				
				Cell cell19 = row.createCell(18);
				cell19.setCellStyle(my_style2);
				if(bean.getDepartureDate() != null && bean.getDepartureDate() != ""){
					//Date dep = format.parse(bean.getDepartureDate());
					cell19.setCellValue(bean.getDepartureDate());
				}else
					cell19.setCellValue(checkNullValue(bean.getDepartureDate()));
				
				
				Cell cell20 = row.createCell(19);
				cell20.setCellStyle(my_style2);
				if(bean.getComLoading() != null && bean.getComLoading() != ""){
					//Date coml = format.parse(bean.getComLoading());
					cell20.setCellValue(bean.getComLoading());
				}else
					cell20.setCellValue(checkNullValue(bean.getComLoading()));
				
				
				Cell cell21 = row.createCell(20);
				cell21.setCellStyle(my_style2);
				if(bean.getCompLoading() != null && bean.getCompLoading() != ""){
					//Date comp = format.parse(bean.getCompLoading());
					cell21.setCellValue(bean.getCompLoading());
				}else
					cell21.setCellValue(checkNullValue(bean.getCompLoading()));
				
				
				Cell cell22 = row.createCell(21);
				cell22.setCellStyle(my_style2);
				if(bean.getCmDischarged() != null && bean.getCmDischarged() != ""){
					//Date comd = format.parse(bean.getCmDischarged());
					cell22.setCellValue(bean.getCmDischarged());
				}else
					cell22.setCellValue(checkNullValue(bean.getCmDischarged()));
				
				
				Cell cell23 = row.createCell(22);
				cell23.setCellStyle(my_style2);
				if(bean.getPobForSail() != null && bean.getPobForSail() != ""){
					//Date pob = format.parse(bean.getPobForSail());
					cell23.setCellValue(bean.getPobForSail());
				}else
					cell23.setCellValue(checkNullValue(bean.getPobForSail()));
				
				
				Cell cell24 = row.createCell(23);
				cell24.setCellStyle(my_style2);
				if(bean.getVesselSail() != null && bean.getVesselSail() != ""){
					//Date vessel = format.parse(bean.getVesselSail());
					cell24.setCellValue(bean.getVesselSail());
				}else
					cell24.setCellValue(checkNullValue(bean.getVesselSail()));
	
				
				Cell cell25 = row.createCell(24);
				cell25.setCellStyle(my_style2);
				if(bean.getCompDischarge() != null && bean.getCompDischarge() != ""){
					//Date compd = format.parse(bean.getCompDischarge());
					cell25.setCellValue(bean.getCompDischarge());
				}else
					cell25.setCellValue(checkNullValue(bean.getCompDischarge()));
	
				
				Cell cell26 = row.createCell(25);
				cell26.setCellStyle(my_style2);
				if(bean.getCosp() != null && bean.getCosp() != ""){
					//Date cosp = format.parse(bean.getCosp());
					cell26.setCellValue(bean.getCosp());
				}else
					cell26.setCellValue(checkNullValue(bean.getCosp()));
	
				
				Cell cell27 = row.createCell(26);
				cell27.setCellStyle(my_style2);
				if(bean.getVesselUnBerth() != null && bean.getVesselUnBerth() != ""){
					//Date unberth = format.parse(bean.getVesselUnBerth());
					cell27.setCellValue(bean.getVesselUnBerth());
				}else
					cell27.setCellValue(checkNullValue(bean.getVesselUnBerth()));
	
				Cell cell28 = row.createCell(27);
				cell28.setCellStyle(my_style2);
				cell28.setCellValue(checkNullValue(bean.getNxtPort()));
	
				Cell cell29 = row.createCell(28);
				cell29.setCellStyle(my_style2);
				cell29.setCellValue(checkNullValue(bean.getDraftAf()));
	
				Cell cell30 = row.createCell(29);
				cell30.setCellStyle(my_style2);
				cell30.setCellValue(checkNullValue(bean.getDraftFw()));
	
				
				Cell cell31 = row.createCell(30);
				cell31.setCellStyle(my_style2);
				if(bean.getEtaNxtPort() != null && bean.getEtaNxtPort() != ""){
					//Date eta = format.parse(bean.getEtaNxtPort());
					cell31.setCellValue(bean.getEtaNxtPort());
				}else
					cell31.setCellValue(checkNullValue(bean.getEtaNxtPort()));
	
				Cell cell32 = row.createCell(31);
				cell32.setCellStyle(my_style2);
				cell32.setCellValue(checkNullValue(bean.getSpeed()));
	
				Cell cell33 = row.createCell(32);
				cell33.setCellStyle(my_style2);
				cell33.setCellValue(checkNullValue(bean.getMiscCost()));
	
				Cell cell34 = row.createCell(33);
				cell34.setCellStyle(my_style2);
				cell34.setCellValue(checkNullValue(bean.getNoOfHatches()));
	
				Cell cell35 = row.createCell(34);
				cell35.setCellStyle(my_style2);
				cell35.setCellValue(checkNullValue(bean.getTotalHatches()));
	
				Cell cell36 = row.createCell(35);
				cell36.setCellStyle(my_style2);
				cell36.setCellValue(checkNullValue(bean.getGearBox()));
	
				Cell cell37 = row.createCell(36);
				cell37.setCellStyle(my_style2);
				cell37.setCellValue(bean.getPortStay());
	
				Cell cell38 = row.createCell(37);
				cell38.setCellStyle(my_style2);
				cell38.setCellValue(checkNullValue(bean.getAncillaries()));
	
				Cell cell39 = row.createCell(38);
				cell39.setCellStyle(my_style2);
				cell39.setCellValue(checkNullValue(bean.getFoConsumpionQty()));
	
				Cell cell40 = row.createCell(39);
				cell40.setCellStyle(my_style2);
				cell40.setCellValue(checkNullValue(bean.getGoConsumptionQty()));
	
				Cell cell41 = row.createCell(40);
				cell41.setCellStyle(my_style2);
				cell41.setCellValue(checkNullValue(bean.getFoSuppliedQty()));
				
				Cell cell42 = row.createCell(41);
				cell42.setCellStyle(my_style2);
				cell42.setCellValue(checkNullValue(bean.getFoSuppliedRate()));
				
				Cell cell43 = row.createCell(42);
				cell43.setCellStyle(my_style2);
				cell43.setCellValue(checkNullValue(bean.getGoSuppliedQty()));
				
				Cell cell44 = row.createCell(43);
				cell44.setCellStyle(my_style2);
				cell44.setCellValue(checkNullValue(bean.getGoSuppliedRate()));

			}


		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public boolean exportExcelForRef(String exportFilesPath, ArrivalCorrectionReportBean vesselPerf) {

		ArrivalCorrectionReportResultBean resultBean = vesselArrivalReportDao.searchForRef(vesselPerf);
			try {
				
				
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

					SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("Port Productivity With Calls");
					excelSheet.setRandomAccessWindowSize(100);// keep 100 rows in memory,
					

					// set main header
					setExcelMainHeaderForRef(excelSheet, my_style);

					// set header
					setExceSublHeaderForRef(excelSheet, my_style1);

					for (int i = 0; i < 14; i++) {
						excelSheet.autoSizeColumn(i);
					}
					
					// set Data
					setExcelRowsForRef(workbook,excelSheet, resultBean.getSearchList(), my_style1, my_style2, my_style3);

					// export excell
					String sFileUrl = writeExcelWithCalls(workbook, exportFilesPath);
					//objGeneralLedger.setSuccess(true);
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
		excelSheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 21));
		Cell cell = row.createCell( 0);
		cell.setCellValue("MARSALINER VESSELS BERTHING DETAILS");
		cell.setCellStyle(my_style);
	}
	
	public void setExceSublHeaderForRef(SXSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow( 2);
			row.setHeight( (short)  350);

			Cell cell1 = row.createCell(0);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("NO OF CALLS");
			
			Cell cell2 = row.createCell(1);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("VESSEL NAME");

			Cell cell3 = row.createCell(2);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("VOYAGE");

			Cell cell4 = row.createCell(3);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("PORT");

			Cell cell5 = row.createCell(4);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("BERTH NO");

			Cell cell6 = row.createCell(5);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("SERVICE");

			Cell cell7 = row.createCell(6);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("ROT#");

			Cell cell8 = row.createCell(7);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("ARRIVED");
			
			Cell cell9 = row.createCell(8);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("BERTHED");
			
			Cell cell10 = row.createCell(9);
			cell10.setCellStyle(my_style1);
			cell10.setCellValue("DELAY TO BERTH");

			Cell cell11 = row.createCell(10);
			cell11.setCellStyle(my_style1);
			cell11.setCellValue("WEEK NUMBER");

			Cell cell12 = row.createCell(11);
			cell12.setCellStyle(my_style1);
			cell12.setCellValue("MONTH");

			Cell cell13 = row.createCell(12);
			cell13.setCellStyle(my_style1);
			cell13.setCellValue("COMM OPS");
			
			Cell cell14 = row.createCell(13);
			cell14.setCellStyle(my_style1);
			cell14.setCellValue("COMP OPS");
			
			Cell cell15 = row.createCell(14);
			cell15.setCellStyle(my_style1);
			cell15.setCellValue("SAILED");
			
			Cell cell16 = row.createCell(15);
			cell16.setCellStyle(my_style1);
			cell16.setCellValue("BERTH STAY");
			
			Cell cell17 = row.createCell(16);
			cell17.setCellStyle(my_style1);
			cell17.setCellValue("PORT STAY");
			
			Cell cell18 = row.createCell(17);
			cell18.setCellStyle(my_style1);
			cell18.setCellValue("DISHG");
			
			Cell cell19 = row.createCell(18);
			cell19.setCellStyle(my_style1);
			cell19.setCellValue("LOADING");
			
			Cell cell20 = row.createCell(19);
			cell20.setCellStyle(my_style1);
			cell20.setCellValue("MOVES");
			
			Cell cell21 = row.createCell(20);
			cell21.setCellStyle(my_style1);
			cell21.setCellValue("CRNS");
			
			Cell cell22 = row.createCell(21);
			cell22.setCellStyle(my_style1);
			cell22.setCellValue("PRODUCTIVITY PER CRANE PER HOUR");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void setExcelRowsForRef(SXSSFWorkbook workbook,SXSSFSheet excelSheet, List<ArrivalCorrectionReportBean> searchList, XSSFCellStyle my_style1, XSSFCellStyle my_style2,
			XSSFCellStyle my_style3) {
		int record = 3, sno = 1;

		try {
			DateFormat format = new SimpleDateFormat("dd-MM-yyyy");
			
			CreationHelper createHelper = workbook.getCreationHelper();
			CellStyle dateCellStyle2 = workbook.createCellStyle();
			dateCellStyle2.setDataFormat(
			createHelper.createDataFormat().getFormat("dd-MM-yyyy"));
			dateCellStyle2.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderRight(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderTop(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			dateCellStyle2.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			for (ArrivalCorrectionReportBean bean : searchList) {
				Row row = excelSheet.createRow( record++);
				row.setHeight( (short)  350);
				for (int i = 0; i < 44; i++) {
					excelSheet.autoSizeColumn(i);
				}

				
				Cell cell1 = row.createCell(0);
				cell1.setCellStyle(my_style2);
				cell1.setCellValue(bean.getSlNo());
				
				Cell cell2 = row.createCell(1);
				cell2.setCellStyle(my_style2);
				cell2.setCellValue(checkNullValue(bean.getVesselName()));
				
				Cell cell3 = row.createCell(2);
				cell3.setCellStyle(my_style2);
				cell3.setCellValue(checkNullValue(bean.getVoyageCode()));
				
				Cell cell4 = row.createCell(3);
				cell4.setCellStyle(my_style2);
				cell4.setCellValue(checkNullValue(bean.getPortCode()));
				
				Cell cell5 = row.createCell(4);
				cell5.setCellStyle(my_style2);
				cell5.setCellValue(checkNullValue(bean.getBerthNo()));
				
				Cell cell6 = row.createCell(5);
				cell6.setCellStyle(my_style2);
				cell6.setCellValue(checkNullValue(bean.getService()));
				
				Cell cell7 = row.createCell(6);
				cell7.setCellStyle(my_style2);
				if(bean.getRotationNo() != null && bean.getRotationNo() != "")
					cell7.setCellValue(bean.getRotationNo());
				else
					cell7.setCellValue(0);
				
				Cell cell8 = row.createCell(7);
				cell8.setCellStyle(my_style2);
				if(bean.getArrived() != null && bean.getArrived() != ""){
					cell8.setCellValue(bean.getArrived());
				}else
					cell8.setCellValue(checkNullValue(bean.getArrived()));
				
				Cell cell9 = row.createCell(8);
				cell9.setCellStyle(my_style2);
				if(bean.getBerthed() != null && bean.getBerthed() != ""){
					cell9.setCellValue(bean.getBerthed());
				}else
					cell9.setCellValue(checkNullValue(bean.getBerthed()));
				
				Cell cell0 = row.createCell(9);
				cell0.setCellStyle(my_style2);
				cell0.setCellValue(bean.getBerthingDelay1());
				
				Cell cell11 = row.createCell(10);
				cell11.setCellStyle(my_style2);
				if(bean.getWeekNo() != null)
					cell11.setCellValue(bean.getWeekNo());
				else
					cell11.setCellValue(0);
				
				Cell cell12 = row.createCell(11);
				cell12.setCellStyle(my_style2);
				if(bean.getArrivedMonth() != "" && bean.getArrivedMonth() != null)
					cell12.setCellValue(bean.getArrivedMonth());
				else
					cell12.setCellValue(checkNullValue(bean.getArrivedMonth().toString()));
				
				Cell cell13 = row.createCell(12);
				cell13.setCellStyle(my_style2);
				if(bean.getCmDischarged() != null && bean.getCmDischarged() != ""){
					cell13.setCellValue(checkNullValue(bean.getCmDischarged()));
				}else
					cell13.setCellValue(checkNullValue(bean.getCmDischarged()));
				
				Cell cell14 = row.createCell(13);
				cell14.setCellStyle(my_style2);
				if(bean.getCompDischarge() != null && bean.getCompDischarge() != ""){
					cell14.setCellValue(bean.getCompDischarge());
				}else
					cell14.setCellValue(checkNullValue(bean.getCompDischarge()));
				
				Cell cell15 = row.createCell(14);
				cell15.setCellStyle(my_style2);
				if(bean.getVesselUnBerth() != null && bean.getVesselUnBerth() != ""){
					cell15.setCellValue(bean.getVesselUnBerth());
				}else
					cell15.setCellValue(checkNullValue(bean.getVesselUnBerth()));
				
				Cell cell16 = row.createCell(15);
				cell16.setCellStyle(my_style2);
				cell16.setCellValue(bean.getBerthStay());
				
				Cell cell17 = row.createCell(16);
				cell17.setCellStyle(my_style2);
				cell17.setCellValue(bean.getPortStay());
				
				Cell cell18 = row.createCell(17);
				cell18.setCellStyle(my_style2);
				cell18.setCellValue(bean.getDish());
				
				Cell cell19 = row.createCell(18);
				cell19.setCellStyle(my_style2);
				cell19.setCellValue(bean.getLoading());
				
				Cell cell20 = row.createCell(19);
				cell20.setCellStyle(my_style2);
				cell20.setCellValue(bean.getTotalMoves());
				
				Cell cell21 = row.createCell(20);
				cell21.setCellStyle(my_style2);
				cell21.setCellValue(checkNullValue(bean.getCrans().toString()));
				
				Cell cell22 = row.createCell(21);
				cell22.setCellStyle(my_style2);
				cell22.setCellValue(bean.getProductivity());
	
			}


		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String checkNullValue(String value) {
		String t = "";
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}
	
	private String writeExcel(SXSSFWorkbook myWorkBook, String path) {

		String sOutFile = path + "/PortProd.xls";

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
			url = path + "/PortProd.xls";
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

		String sOutFile = path + "/PortProdWithCalls.xls";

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
			url = path + "/PortProdWithCalls.xls";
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
	public ArrivalCorrectionReportResultBean checkDeparture(ArrivalCorrectionReportBean bean) {
		return vesselArrivalReportDao.checkDeparture(bean);
	}
	
	
	@Override
	public ArrivalCorrectionReportResultBean sendMail(ArrivalCorrectionReportResultBean departureReport, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.sendMail(departureReport,request);
	}

	@Override
	public ArrivalCorrectionReportResultBean approveLevel1(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.approveLevel1(crreqid,request);
	}

	@Override
	public ArrivalCorrectionReportResultBean rejectLevel1(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.rejectLevel1(crreqid,request);
	}

	@Override
	public ArrivalCorrectionReportResultBean approveLevel2(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.approveLevel2(crreqid,request);
	}

	@Override
	public ArrivalCorrectionReportResultBean rejectLevel2(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.rejectLevel2(crreqid,request);
	}
	@Override
	public EstimatesResultBean approveEstimates(Estimates estimates, String string) {
		// TODO Auto-generated method stub
		return vesselArrivalReportDao.approveEstimates(estimates,string);
	}

	@Override
	public boolean approveestimatesCharterHireCost(Estimates estimates) {
		// TODO Auto-generated method stub
		boolean ischarterhire = vesselArrivalReportDao.approveestimatesCharterHireCost(estimates);
		return ischarterhire;
	}

	@Override
	public boolean approveestimatesBunkerFOCost(Estimates estimates) {
		// TODO Auto-generated method stub
		boolean isBunkerFOCost = vesselArrivalReportDao.approveestimatesBunkerFOCost(estimates);
		return isBunkerFOCost;
	}

	@Override
	public boolean approveestimatesBunkerGOCost(Estimates estimates) {
		// TODO Auto-generated method stub
		boolean isBunkerGOCost = vesselArrivalReportDao.approveestimatesBunkerGOCost(estimates);
		return isBunkerGOCost;
	}

	@Override
	public boolean PortCostEstimatePass(Estimates estimates) {
		// TODO Auto-generated method stub
		boolean isPortCost = vesselArrivalReportDao.PortCostEstimatePass(estimates);
		return isPortCost;
	}
	

	@Override
	public boolean CheckCorrectionRequest(String arrivalReportId) {
		// TODO Auto-generated method stub
		boolean crreq = vesselArrivalReportDao.CheckCorrectionRequest(arrivalReportId);
		return crreq;
	}
}
