package com.feedertech.operations.vesselreport.departurereport;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.commercial.bunkerType.BunkerTypeBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.Integration.GFSVoyageIntegrationDAO;
import com.feedertech.finance.controlscreen.Integration.GFSVoyageIntegrationResultBean;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;

@Transactional
@Service
public class VesselDepartureReportServiceImpl implements IVesselDepartureReportService {
	int hh = 0, mm = 0;
	@Autowired
	IVesselDepartureReportDao vesselDepartureReportDao;
	
	@Autowired
	GFSVoyageIntegrationDAO gfsvoyageintegrationDAO;

	@Override
	public VesselDepartureReportResultBean getVesselList() {
		VesselDepartureReportResultBean resultBean = vesselDepartureReportDao.getVesselList();
		return resultBean;
	}

	@Override
	public VesselDepartureReportResultBean getVoyageList(String vesselCode) {
		VesselDepartureReportResultBean resultBean = vesselDepartureReportDao.getVoyageList(vesselCode);
		return resultBean;
	}

	@Override
	public VesselDepartureReportResultBean getPortList(String voyageId, boolean isAgent, String portCodes) {
		VesselDepartureReportResultBean resultBean = vesselDepartureReportDao.getPortList(voyageId, isAgent, portCodes);
		return resultBean;
	}

	@Override
	public VesselDepartureReportResultBean getDepartureReportList(VesselDepartureReportBean departureList, boolean isAgent, String userPort) {
		VesselDepartureReportResultBean resultBean = vesselDepartureReportDao.getDepartureReportList(departureList, isAgent, userPort);
		return resultBean;
	}

	@Override
	public String getNextPort(String voyageNo, int portSeq) {
		String nextPort = vesselDepartureReportDao.getNextPort(voyageNo, portSeq);
		return nextPort;
	}

	@Override
	public VesselDepartureReportBean getVesselSpeed(String vesselCode) {
		VesselDepartureReportBean departureBean = vesselDepartureReportDao.getVesselSpeed(vesselCode);
		return departureBean;
	}

	@Override
	public List<BunkerTypeBean> getbunkerquantity(VesselDepartureReportBean departureReport) {
		List<BunkerTypeBean> bunkerTypeList = vesselDepartureReportDao.getbunkerquantity(departureReport);
		return bunkerTypeList;
	}

	@Override
	public boolean getCountStatus(VesselDepartureReportBean departureReport) {
		boolean countStatus = vesselDepartureReportDao.getCountStatus(departureReport);
		return countStatus;
	}

	@Override
	public List<List<Integer>> getContainerList(VesselDepartureReportBean departureReport) {
		List<List<Integer>> containerList = vesselDepartureReportDao.getContainerList(departureReport);
		return containerList;
	}

	@Override
	public VesselDepartureReportResultBean insertVesslDepartureReport(VesselDepartureReportBean vesselDepartureReport) {
		VesselDepartureReportResultBean resultBean = vesselDepartureReportDao.insertVesslDepartureReport(vesselDepartureReport);
		return resultBean;
	}

	@Override
	public void sendDepartureDelayAlert(String departureId) {
		vesselDepartureReportDao.sendDepartureDelayAlert(departureId);
	}

	@Override
	public VesselDepartureReportResultBean insertVesslDepartureReportCrReq(VesselDepartureReportBean vesselDepartureReport) {
		VesselDepartureReportResultBean resultBean = vesselDepartureReportDao.insertVesslDepartureReportCrReq(vesselDepartureReport);
		return resultBean;
	}

	@Override
	public VesselDepartureReportBean getVesselDepartureReport(String vesselDepartureId) {
		VesselDepartureReportBean departureReport = vesselDepartureReportDao.getVesselDepartureReport(vesselDepartureId);
		return departureReport;
	}

	@Override
	public VesselDepartureReportResultBean deleteVesselDeparture(String departureId, String userId) {
		VesselDepartureReportResultBean resultBean = vesselDepartureReportDao.deleteVesselDeparture(departureId, userId);
		return resultBean;
	}

	@Override
	public VesselDepartureReportResultBean updateVesslDepartureReport(VesselDepartureReportBean vesselDepartureReport) {
		VesselDepartureReportResultBean resultBean = vesselDepartureReportDao.updateVesslDepartureReport(vesselDepartureReport);
		return resultBean;
	}

	@Override
	public String checkDepartureExist(VesselDepartureReportBean departureReport) {
		return vesselDepartureReportDao.checkDepartureExist(departureReport);
	}

	@Override
	public boolean checkArrivalExist(VesselDepartureReportBean departureReport) {
		boolean isArrivalExists = vesselDepartureReportDao.checkArrivalExist(departureReport);
		return isArrivalExists;
	}

	@Override
	public String uploadFile(MultipartFile file, String createdBy) throws CustomException, IOException, Exception {
		return redExcelData(file.getInputStream(), file.getOriginalFilename(), createdBy);
	}

	public String redExcelData(InputStream fileobj, String fileName, String createdBy) throws Exception {
		
		 boolean mgoCheck=false;
	   boolean vlsfoCheck=false;

		
		String alertMsg = null;
		String quantityAlert = null;
		VesselDepartureReportBean departureReport = new VesselDepartureReportBean();
		departureReport.setCreatedBy(createdBy);
		boolean check = true;
		VesselDepartureReportResultBean vesselDepartureReportResultBean = new VesselDepartureReportResultBean();
		String displaymsg = "";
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
			Row row = sheet.getRow(0);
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
					departureReport.setVesselCode(vessel.getStringCellValue().trim());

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
					departureReport.setVoyageId(voyage.getStringCellValue().trim());

				} else if (voyage.getCellType() == 0) { // CELL TYPE IS NUMERIC
					quantityAlert = " Voyage CELL Format Should be String . " + "Excel file cannot be uploaded.";
					check = false;
				} else {
					quantityAlert = " Voyage CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;
				}

			}

			if (check) {
				Row row1 = sheet.getRow(1);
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
						departureReport.setPortCode(port.getStringCellValue().trim());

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
						departureReport.setPortSeq(String.valueOf((int) seq.getNumericCellValue()));
					} else {
						quantityAlert = " Port Seq CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}
				}
				if (check) {
					Cell speed = row1.getCell((short) 5);
					if (speed == null) {
						departureReport.setSpeed("0");
					} else if (speed.getCellType() == 3 || speed.getCellType() == 4 || speed.getCellType() == 5) {
						// CELL TYPE IS BALNK(3),BOOLEAN (4),ERROR (5)
						departureReport.setSpeed("0");
					} else if (speed.getCellType() == 1) { // CELL TYPES IS A
															// STRING

						quantityAlert = " Speed CELL Format Should be Numeric . " + "Excel file cannot be uploaded.";
						check = false;

					} else if (speed.getCellType() == 0) { // CELL TYPE IS
															// NUMERIC
						departureReport.setSpeed(String.valueOf(speed.getNumericCellValue()));
					} else {
						departureReport.setSpeed("0");
					}

				}

			}
			// deptReport.setDepartureReportHdr(deptReportHdr);
			java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/M/yyyy HH:mm");
			java.text.SimpleDateFormat formathrs = new java.text.SimpleDateFormat("HH:mm");
			if (check) {
				Row row2 = sheet.getRow(2);
				Cell commendisc = row2.getCell((short) 2);
				if (commendisc.getCellType() == 3 || commendisc == null) {
					departureReport.setCommencedDischarge("");
					// quantityAlert =
					// " Commenced Discharge is empty. "
					// + "Excel file cannot be uploaded.";
					// check = false;
				} else if (commendisc.getCellType() == 4 || commendisc.getCellType() == 5) {
					quantityAlert = " Commenced Discharge Cell Fromat is wrong. " + "Excel file cannot be uploaded.";
					check = false;

				} else if (commendisc.getCellType() == 0) { // CELL TYPE IS
															// NUMERIC

					departureReport.setCommencedDischarge(formatter.format(commendisc.getDateCellValue()));

				} else if (commendisc.getCellType() == 1) { // CELL TYPES IS A
															// STRING

					quantityAlert = " Commenced Discharge Cell  Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
					check = false;

				} else {
					quantityAlert = " Commenced Discharge  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;

				}
			}
			/*
			 * if (commendisc == null) { quantityAlert =
			 * " Commenced Discharge is empty. " +
			 * "Excel file cannot be uploaded."; check = false; } else if (
			 * commendisc.getCellType() == 3 || commendisc.getCellType() == 4 ||
			 * commendisc.getCellType() == 5) { quantityAlert =
			 * " Commenced Discharge Cell Fromat is wrong. " +
			 * "Excel file cannot be uploaded."; check = false;
			 * 
			 * } else if ( commendisc.getCellType() == 1) { //CELL TYPES IS A
			 * STRING
			 * 
			 * quantityAlert =
			 * " Commenced Discharge Cell  Format Should be (MM:DD/YYYY HH24:MI) . "
			 * + "Excel file cannot be uploaded."; check = false;
			 * 
			 * } else if ( commendisc.getCellType() == 0) { //CELL TYPE IS
			 * NUMERIC
			 */

			/*
			 * } else { quantityAlert =
			 * " Commenced Discharge  CELL Format is Wrong. " +
			 * "Excel file cannot be uploaded."; check = false;
			 * 
			 * 
			 * }
			 */

			if (check) {
				Row row3 = sheet.getRow(3);
				Cell compdisc = row3.getCell((short) 2);
				if (compdisc.getCellType() == 3 || compdisc == null) {
					departureReport.setCompletedDischarge("");
					// quantityAlert =
					// " Completed Discharge is empty. "
					// + "Excel file cannot be uploaded.";
					// check = false;
				} else if (compdisc.getCellType() == 4 || compdisc.getCellType() == 5) {
					quantityAlert = " Completed Discharge Cell Fromat is wrong. " + "Excel file cannot be uploaded.";
					check = false;

				} else if (compdisc.getCellType() == 0) { // CELL TYPE IS
															// NUMERIC

					departureReport.setCompletedDischarge(formatter.format(compdisc.getDateCellValue()));

				} else if (compdisc.getCellType() == 1) { // CELL TYPES IS A
															// STRING

					quantityAlert = " Completed Discharge Cell  Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
					check = false;

				} else {
					quantityAlert = " Completed Discharge  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;

				}
			}
			if (check) {
				Row row4 = sheet.getRow(4);
				Cell commeload = row4.getCell((short) 2);
				if (commeload == null) {
					quantityAlert = " Commenced Loading is empty. " + "Excel file cannot be uploaded.";
					check = false;
				} else if (commeload.getCellType() == 3 || commeload.getCellType() == 4 || commeload.getCellType() == 5) {
					quantityAlert = " Commenced Loading Cell Fromat is wrong. " + "Excel file cannot be uploaded.";
					check = false;

				} else if (commeload.getCellType() == 1) { // CELL TYPES IS A
															// STRING

					quantityAlert = " Commenced LoadingCell  Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
					check = false;

				} else if (commeload.getCellType() == 0) { // CELL TYPE IS
															// NUMERIC
					departureReport.setCommencedLoading(formatter.format(commeload.getDateCellValue()));

				} else {
					quantityAlert = " Commenced Loading  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;

				}
			}
			if (check) {

				Row row5 = sheet.getRow(5);
				Cell complload = row5.getCell((short) 2);
				if (complload == null) {
					quantityAlert = " Completed Loading is empty. " + "Excel file cannot be uploaded.";
					check = false;
				} else if (complload.getCellType() == 3 || complload.getCellType() == 4 || complload.getCellType() == 5) {
					quantityAlert = " Completed Loading Cell Fromat is wrong. " + "Excel file cannot be uploaded.";
					check = false;

				} else if (complload.getCellType() == 1) { // CELL TYPES IS A
															// STRING

					quantityAlert = " Completed LoadingCell  Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
					check = false;

				} else if (complload.getCellType() == 0) { // CELL TYPE IS
															// NUMERIC
					// departureReport.setCompletedloading(formatter.format(complload.getDateCellValue()));
					departureReport.setCompletedLoading(formatter.format(complload.getDateCellValue()));
				} else {
					quantityAlert = " Completed Loading  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;

				}
			}
			if (check) {

				Row row6 = sheet.getRow(6);
				Cell readyforsail = row6.getCell((short) 2);
				if (readyforsail == null) {
					quantityAlert = " VesselReady For Sailing is empty. " + "Excel file cannot be uploaded.";
					check = false;
				} else if (readyforsail.getCellType() == 3 || readyforsail.getCellType() == 4 || readyforsail.getCellType() == 5) {
					quantityAlert = " VesselReady For Sailing Cell Fromat is wrong. " + "Excel file cannot be uploaded.";
					check = false;

				} else if (readyforsail.getCellType() == 1) { // CELL TYPES IS A
																// STRING

					quantityAlert = " VesselReady For SailingCell  Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
					check = false;

				} else if (readyforsail.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
					departureReport.setVesselReadyForSail(formatter.format(readyforsail.getDateCellValue()));
				} else {
					quantityAlert = " VesselReady For Sailing  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;

				}
			}

			if (check) {
				Row row7 = sheet.getRow(7);
				Cell pobforsail = row7.getCell((short) 2);
				if (pobforsail == null) {
					quantityAlert = " POB For Sailing is empty. " + "Excel file cannot be uploaded.";
					check = false;
				} else if (pobforsail.getCellType() == 3 || pobforsail.getCellType() == 4 || pobforsail.getCellType() == 5) {
					quantityAlert = " POB For Sailing Cell Fromat is wrong. " + "Excel file cannot be uploaded.";
					check = false;

				} else if (pobforsail.getCellType() == 1) { // CELL TYPES IS A
															// STRING

					quantityAlert = " POB For SailingCell  Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
					check = false;

				} else if (pobforsail.getCellType() == 0) { // CELL TYPE IS
															// NUMERIC
					departureReport.setPobForSailing(formatter.format(pobforsail.getDateCellValue()));
				} else {
					quantityAlert = " POB For Sailing  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;

				}
			}

			/*
			 * Row row8 = sheet.getRow(8); Cell nooftuegs = row8.getCell((short)
			 * 2); if (nooftuegs == null) {
			 * departureReport.setNoOfTugsForSailing(0); } else if
			 * (nooftuegs.getCellType() == 1) { // CELL TYPES IS A // STRING)
			 * departureReport
			 * .setNoOfTugsForSailing(Integer.parseInt(nooftuegs.
			 * getStringCellValue ()));
			 * 
			 * } else if (nooftuegs.getCellType() == 0) { // CELL TYPES IS A //
			 * NUMERIC) departureReport.setNoOfTugsForSailing((int)
			 * nooftuegs.getNumericCellValue()); } else {
			 * departureReport.setNoOfTugsForSailing(0); }
			 */

			if (check) {
				Row row8 = sheet.getRow(8);
				Cell unberthed = row8.getCell((short) 2);
				if (unberthed == null) {
					quantityAlert = " UnBerthed is empty. " + "Excel file cannot be uploaded.";
					check = false;
				} else if (unberthed.getCellType() == 3 || unberthed.getCellType() == 4 || unberthed.getCellType() == 5) {
					quantityAlert = " UnBerthed Cell Fromat is wrong. " + "Excel file cannot be uploaded.";
					check = false;

				} else if (unberthed.getCellType() == 1) { // CELL TYPES IS A
															// STRING

					quantityAlert = " UnBerthedCell  Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
					check = false;

				} else if (unberthed.getCellType() == 0) { // CELL TYPE IS
															// NUMERIC
					departureReport.setVesselUnberthed(formatter.format(unberthed.getDateCellValue()));
				} else {
					quantityAlert = " UnBerthed  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;

				}
			}

			if (check) {
				Row row9 = sheet.getRow(9);
				Cell cosp = row9.getCell((short) 2);
				if (cosp == null) {
					quantityAlert = " COSP is empty. " + "Excel file cannot be uploaded.";
					check = false;
				} else if (cosp.getCellType() == 3 || cosp.getCellType() == 4 || cosp.getCellType() == 5) {
					quantityAlert = " COSP Cell Fromat is wrong. " + "Excel file cannot be uploaded.";
					check = false;

				} else if (cosp.getCellType() == 1) { // CELL TYPES IS A STRING

					quantityAlert = " COSP Cell  Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
					check = false;

				} else if (cosp.getCellType() == 0) { // CELL TYPE IS NUMERIC
					departureReport.setCosp(formatter.format(cosp.getDateCellValue()));
				} else {
					quantityAlert = " COSP  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;

				}
			}
			if (check) {
				Row row10 = sheet.getRow(10);
				Cell eta = row10.getCell((short) 2);
				if (eta == null) {
					quantityAlert = " ETA Next Port is empty. " + "Excel file cannot be uploaded.";
					check = false;
				} else if (eta.getCellType() == 3 || eta.getCellType() == 4 || eta.getCellType() == 5) {
					quantityAlert = " ETA Next Port Cell Fromat is wrong. " + "Excel file cannot be uploaded.";
					check = false;

				} else if (eta.getCellType() == 1) { // CELL TYPES IS A STRING

					quantityAlert = " ETA Next Port Cell  Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
					check = false;

				} else if (eta.getCellType() == 0) { // CELL TYPE IS NUMERIC
					departureReport.setEtaNextPort(formatter.format(eta.getDateCellValue()));
				} else {
					quantityAlert = " ETA Next Port  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;

				}
			}

			Row row11 = sheet.getRow(11);
			Cell delayhrs = row11.getCell((short) 2);
			if (delayhrs == null) {
				// departureReport.setSailingDelayHrs("00");
			} else if (delayhrs.getCellType() == 1) { // CELL TYPES IS A STRING

				departureReport.setSailingDelay(String.valueOf(delayhrs.getStringCellValue()));
				if (departureReport.getSailingDelay() != null && departureReport.getSailingDelay().length() == 1) {
					departureReport.setSailingDelay("0" + departureReport.getSailingDelay());
				}
			} else if (delayhrs.getCellType() == 0) { // CELL TYPE IS NUMERIC
				departureReport.setSailingDelay(String.valueOf(delayhrs.getNumericCellValue()));
				if (departureReport.getSailingDelay() != null && departureReport.getSailingDelay().length() == 1) {
					departureReport.setSailingDelay("0" + departureReport.getSailingDelay());
				}
			}

			if (departureReport.getSailingDelay() != null && !departureReport.getSailingDelay().isEmpty()) {
				departureReport.setSailingDelay(departureReport.getSailingDelay() + ":00");
			}

			Row row12 = sheet.getRow(12);
			Cell opdelayhrs = row12.getCell((short) 2);
			if (opdelayhrs == null) {
				// departureReport.setOperationalDelayHrs("");
			} else if (opdelayhrs.getCellType() == 1) { // CELL TYPES IS A
														// STRING

				departureReport.setOperationalDelay(opdelayhrs.getStringCellValue());
				if (departureReport.getOperationalDelay() != null && departureReport.getOperationalDelay().length() == 1) {
					departureReport.setOperationalDelay("0" + departureReport.getSailingDelay());
				}
			} else if (opdelayhrs.getCellType() == 0) { // CELL TYPE IS NUMERIC
				departureReport.setOperationalDelayHrs(String.valueOf(opdelayhrs.getNumericCellValue()));
				if (departureReport.getOperationalDelay() != null && departureReport.getOperationalDelay().length() == 1) {
					departureReport.setOperationalDelay("0" + departureReport.getSailingDelay());
				}
			}
			if (departureReport.getOperationalDelay() != null && !departureReport.getOperationalDelay().isEmpty()) {
				departureReport.setOperationalDelay(departureReport.getSailingDelay() + ":00");
			}

			Row row13 = sheet.getRow(13);
			Cell vesrelhrs = row13.getCell((short) 2);
			if (vesrelhrs == null) {
				// departureReport.setVesselRelatedHrs("");
			} else if (vesrelhrs.getCellType() == 1) { // CELL TYPES IS A STRING

				departureReport.setVesselRelatedHrs(vesrelhrs.getStringCellValue());
				if (departureReport.getVesselRelatedHrs() != null && departureReport.getVesselRelatedHrs().length() == 1) {
					departureReport.setVesselRelatedHrs("0" + departureReport.getSailingDelay());
				}

			} else if (vesrelhrs.getCellType() == 0) { // CELL TYPE IS NUMERIC
				departureReport.setVesselRelatedHrs(String.valueOf(vesrelhrs.getNumericCellValue()));
				if (departureReport.getVesselRelatedHrs() != null && departureReport.getVesselRelatedHrs().length() == 1) {
					departureReport.setVesselRelatedHrs("0" + departureReport.getSailingDelay());
				}
			}
			if (departureReport.getVesselRelatedHrs() != null && !departureReport.getVesselRelatedHrs().isEmpty()) {
				departureReport.setVesselRelatedHrs(departureReport.getSailingDelay() + ":00");
			}

			Row row14 = sheet.getRow(14);
			Cell nextport = row14.getCell((short) 2);
			if (nextport == null) {
				departureReport.setNextport("");
			} else {
				departureReport.setNextport(nextport.getStringCellValue());
			}
			Row row15 = sheet.getRow(15);
			Cell fwd = row15.getCell((short) 2);
			if (fwd == null) {
				departureReport.setDftFwd("");
			} else if (fwd.getCellType() == 1) { // CELL TYPES IS A STRING

				departureReport.setDftFwd(fwd.getStringCellValue());

			} else if (fwd.getCellType() == 0) { // CELL TYPE IS NUMERIC
				departureReport.setDftFwd(String.valueOf(fwd.getNumericCellValue()));
			} else {
				departureReport.setDftFwd("0");
			}
			Row row16 = sheet.getRow(16);
			Cell aft = row16.getCell((short) 2);
			if (aft == null) {
				departureReport.setDftAft("");
			} else if (aft.getCellType() == 1) { // CELL TYPES IS A STRING

				departureReport.setDftAft(aft.getStringCellValue());

			} else if (aft.getCellType() == 0) { // CELL TYPE IS NUMERIC
				departureReport.setDftAft(String.valueOf(aft.getNumericCellValue()));
			} else {
				departureReport.setDftAft("0");
			}
			Row row17 = sheet.getRow(17);
			Cell hachcvrmoves = row17.getCell((short) 2);
			if (hachcvrmoves == null) {
				// departureReport.setDftAft("0");

				// } else if (hachcvrmoves.getCellType() == 1) {
				// deptReport.setHatchcovermoves(
				// hachcvrmoves.getStringCellValue());

			} else if (hachcvrmoves.getCellType() == 0) {
				departureReport.setHatchCoverMoves(String.valueOf((int)(hachcvrmoves.getNumericCellValue())));
				departureReport.setTotalHatchCoverMoves((int) (hachcvrmoves.getNumericCellValue() * 2));

			} else {
				quantityAlert = "  HachCover Moves cell Format Should be Numeric . " + "Excel file cannot be uploaded.";
				check = false;
			}

			Row gearBoxs = sheet.getRow(18);
			Cell gear = gearBoxs.getCell((short) 1);
			if (gearBoxs.getCell((short) 1) == null) {
				departureReport.setGearBox("0");
			} else {

				Cell gearBox = gearBoxs.getCell((short) 2);
				if (gearBox == null) {
					departureReport.setGearBox("");
				}/*
				 * else if (gearBox.getCellType() == 1) {
				 * deptReport.setGearBox(gearBox.getStringCellValue()); }
				 */else if (gearBox.getCellType() == 0) { // CELL TYPE IS
															// NUMERIC
					departureReport.setGearBox(String.valueOf((int)(gearBox.getNumericCellValue())));
				} else {
					departureReport.setGearBox("0");

				}
			}

			Row rowmis = sheet.getRow(19);
			Cell misccost = rowmis.getCell((short) 2);
			if (check) {

				if (misccost == null) {
					departureReport.setMiscellaneousCost("0");
				} else if (misccost.getCellType() == 1) {
					quantityAlert = " Miscellaneous cost Format Should be Numeric . " + "Excel file cannot be uploaded.";
					check = false;
				} else if (misccost.getCellType() == 0) {
					departureReport.setMiscellaneousCost(String.valueOf(misccost.getNumericCellValue()));
				} else {
					quantityAlert = "  Miscellaneous cost Format Should be Numeric . " + "Excel file cannot be uploaded.";
					check = false;

				}
			}
			Row rowslotloss = sheet.getRow(20);
			Cell slotloss = rowslotloss.getCell((short) 2);
			if (check) {

				if (slotloss == null) {
					departureReport.setSlotLoss("0");
				} else if (slotloss.getCellType() == 1) {
					quantityAlert = " Slot Loss  Format Should be Numeric . " + "Excel file cannot be uploaded.";
					check = false;
				} else if (slotloss.getCellType() == 0) {
					departureReport.setSlotLoss(String.valueOf(slotloss.getNumericCellValue()));
				} else {
					quantityAlert = "  Slot Loss  Format Should be Numeric . " + "Excel file cannot be uploaded.";
					check = false;

				}
			}
			List<BunkerTypeBean> bunkerRatelist = vesselDepartureReportDao.getbunkerquantity(departureReport);
			ArrayList<BunkerTypeBean> newbunkerList = new ArrayList<>();

			if (check) {
				Row row20 = sheet.getRow(22);
				Row row21 = sheet.getRow(23);
				Row row22 = sheet.getRow(24);
				int k = 2;
				Iterator<BunkerTypeBean> itr = bunkerRatelist.iterator();
				while (itr.hasNext()) {

					// for (int j = 0; j < bunkerRatelist.size(); j++) {
					BunkerTypeBean departureReport1 = itr.next();
					// new DepartureReport();
					Cell arrivalrob = row20.getCell((short) k);
					Cell received = row21.getCell((short) k);
					Cell departure = row22.getCell((short) k);
					if (received == null) {
						departureReport1.setBunkerId(departureReport1.getBunkerId());
						departureReport1.setRobArrival(departureReport1.getRobArrival());
						departureReport1.setBunkerReceived("0");
						departureReport1.setBunkerDeparture("0");

					} else if (received.getCellType() == 0 && departure.getCellType() == 0 && arrivalrob.getCellType() == 0) {

						departureReport1.setBunkerId(departureReport1.getBunkerId());
						departureReport1.setRobArrival(departureReport1.getRobArrival());
						departureReport1.setBunkerReceived(String.valueOf(received.getNumericCellValue()));
						departureReport1.setBunkerDeparture(String.valueOf(departure.getNumericCellValue()));

						// } else if (received.getCellType() == 1 &&
						// departure.getCellType()==1 &&
						// arrivalrob.getCellType()==1) {
						// departureReport1.setBunker_id(
						// departureReport1.getBunker_id());
						// departureReport1.setRobarrival(
						// departureReport1.getRobarrival());
						// departureReport1.setBunker_received(
						// Double.parseDouble(received.getStringCellValue()));
						// departureReport1.setBunker_departure(
						// Double.parseDouble(departure.getStringCellValue()));

					} else {

						quantityAlert = "Bunker quantity should be in numeric. " + "Excel file cannot be uploaded";
						check = false;
						break;
					}

					
					
					if(departureReport1.getBunkerId().equals("BT010")){
						double deptQuantity = 0;
						if(departureReport1.getBunkerDeparture() != null || !departureReport1.getBunkerDeparture().isEmpty()){
							deptQuantity = Double.parseDouble(departureReport1.getBunkerDeparture());
						}
						if(deptQuantity < 15){
							quantityAlert = "Bunker Fuel Quantity should not less than 15MT.";
							check = false;
						
						}else{
							
							mgoCheck=true;
							check=true;
							quantityAlert="";
							//break;
						}
					}
					
					
					
					if(departureReport1.getBunkerId().equals("BT012")){
						double deptQuantity = 0;
						if(departureReport1.getBunkerDeparture() != null || !departureReport1.getBunkerDeparture().isEmpty()){
							deptQuantity = Double.parseDouble(departureReport1.getBunkerDeparture());
						}
						if(deptQuantity < 15){
							quantityAlert = "Bunker Fuel Quantity should not less than 15MT.";
							check = false;
							
						}else{
							
							vlsfoCheck=true;
							check=true;
							quantityAlert="";
							//break;
							
						}
					}
					k++;
					newbunkerList.add(departureReport1);
				}
				departureReport.setBunkerTypeList(newbunkerList);

			}
			Row row23 = sheet.getRow(25);
			Cell cranesused = row23.getCell((short) 2);

			if (check) {

				if (cranesused == null) {
					departureReport.setUsedCranes(0);
				} else if (cranesused.getCellType() == 0) { // CELL TYPE IS
															// NUMERIC
					departureReport.setUsedCranes((int) cranesused.getNumericCellValue());
				} else {
					quantityAlert = " No. of Cranes Used  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;
				}
			}
			System.out.println("total" + check + departureReport.getUsedCranes());
			int s = 25;
			ArrayList<DepartureCraneBean> cranesList = new ArrayList<>();
			float product = 0.0f;
			int inc = 0;
			String totcranes = "0:00";

			for (int cr = 0; cr < departureReport.getUsedCranes(); cr++) {
				DepartureCraneBean cranes = new DepartureCraneBean();
				Row rownext = sheet.getRow(++s);
				Cell cranesnum = rownext.getCell((short) 2);
				System.out.println(cr);
				if (cranesnum == null) {
					cranes.setSlNo(++inc);
					cranes.setCraneHours("00");
					cranes.setCraneMins("00");
				} else if (cranesnum.getCellType() == 0) { // CELL TYPE IS
															// NUMERIC
					cranes.setSlNo(++inc);
					String time[] = String.valueOf(formathrs.format(cranesnum.getDateCellValue())).split(":");
					cranes.setCraneHours(time[0]);
					cranes.setCraneMins(time[1]);
				} else if (cranesnum.getCellType() == 1) {
					cranes.setSlNo(++inc);
					String time[] = cranesnum.getStringCellValue().split(":");
					cranes.setCraneHours(time[0]);
					cranes.setCraneMins(time[1]);
					cranes.setCraneHours(cranesnum.getStringCellValue());

				} else {
					cranes.setSlNo(++inc);
					cranes.setCraneHours("00");
					cranes.setCraneMins("00");
				}

				cranesList.add(cranes);

			}
			departureReport.setCraneList(cranesList);
			Iterator<DepartureCraneBean> itt = cranesList.iterator();
			while (itt.hasNext()) {
				DepartureCraneBean cranes = itt.next();
				//String crhrs = cranes.getCraneHours();
				//System.out.println(crhrs);
				//String hrs[] = crhrs.split(":");
				//System.out.println(hrs[0] + hrs[1]);
				totcranes = addtotcranehrs(cranes.getCraneHours(), cranes.getCraneMins());

			}
			Row rowcranehrs = sheet.getRow(++s);
			System.out.println("row created");
			Cell totalcrahrsheading = rowcranehrs.getCell((short) 0);
			System.out.println("colum created");
			if (check) {
				System.out.println("if");
				if (!"Total Crane Working Hours".equals(totalcrahrsheading.getStringCellValue().trim())) {
					quantityAlert = " Not matching No. of Cranes Used with Crane # used rows. " + "Excel file cannot be uploaded.";
					check = false;
				}
			}

			Cell totalcranehrs = rowcranehrs.getCell((short) 2);
			// if (totalcranehrs == null) {
			// deptReport.setTotal_crane_wrk_hrs("0");
			// } else if (totalcranehrs.getCellType() == 1) { //CELL TYPES IS A
			// STRING
			//
			// deptReport.setTotal_crane_wrk_hrs(
			// totalcranehrs.getStringCellValue());
			//
			// } else if (totalcranehrs.getCellType() == 0) { //CELL TYPE IS
			// NUMERIC
			// deptReport.setTotal_crane_wrk_hrs(
			// String.valueOf(formathrs.format(totalcranehrs.getDateCellValue())));
			// }else if (totalcranehrs.getCellType() == 2) { //CELL TYPES IS A
			// form
			//
			// deptReport.setTotal_crane_wrk_hrs(totalcranehrs.getCellFormula());
			//
			// } else {
			// deptReport.setTotal_crane_wrk_hrs("0");
			// }
			departureReport.setTotalCraneWrkHrs(totcranes);
			Row rowtotmoves = sheet.getRow(++s);
			Cell totalmoves = rowtotmoves.getCell((short) 2);

			if (check) {

				if (totalmoves == null) {
					departureReport.setTotalMoves(0);
				} else if (totalmoves.getCellType() == 1) { // CELL TYPES IS A
															// STRING

					departureReport.setTotalMoves(0);

				} else if (totalmoves.getCellType() == 0) { // CELL TYPE IS
															// NUMERIC
					departureReport.setTotalMoves((int) totalmoves.getNumericCellValue());
				} else {
					departureReport.setTotalMoves(0);
				}
				Row netprdt = sheet.getRow(++s);
				Cell netproduct = netprdt.getCell((short) 2);

				if (departureReport.getTotalMoves() > 0 && hh > 0) {
					float products = hh + mm / 60;
					product = departureReport.getTotalMoves() / products;
				} else {
					product = 0.0f;
				}
				// if (netproduct == null) {
				// deptReport.setNet_productvity(0);
				// } else if (totalmoves.getCellType() == 1) {
				// deptReport.setNet_productvity(0);
				// }else if (totalmoves.getCellType() == 2) {
				// deptReport.setNet_productvity(Float.parseFloat(totalmoves.getCellFormula()));
				// }else {
				// deptReport.setNet_productvity(
				// (int) netproduct.getNumericCellValue());
				// }
				departureReport.setNetProductvity(product);

				Row remarks = sheet.getRow(++s);
				Cell remark = remarks.getCell((short) 2);
				if (remark == null) {
					departureReport.setRemarks("");
				} else if (remark.getCellType() == 1) {
					departureReport.setRemarks(remark.getStringCellValue());
				} else if (remark.getCellType() == 3 || remark.getCellType() == 4 || remark.getCellType() == 5) {
					departureReport.setRemarks("");

				}

				/*
				 * Row tugunbhrs = sheet.getRow(++s);
				 * 
				 * Cell coln = tugunbhrs.getCell((short) 1); if(coln==null){
				 * deptReport.setTugUnBirthingHrs("0");
				 * deptReport.setGearBox("0"); }else{ Cell unberith =
				 * tugunbhrs.getCell((short) 2); if (unberith == null) {
				 * deptReport.setTugUnBirthingHrs("0"); } else if
				 * (unberith.getCellType() == 1) {
				 * deptReport.setTugUnBirthingHrs
				 * (unberith.getStringCellValue()); } else if (
				 * unberith.getCellType() == 0) { //CELL TYPE IS NUMERIC
				 * deptReport.setTugUnBirthingHrs(
				 * String.valueOf(unberith.getNumericCellValue())); } else {
				 * deptReport.setTugUnBirthingHrs("0");
				 * 
				 * }
				 * 
				 * Row gearBoxs = sheet.getRow(++s); Cell gear =
				 * gearBoxs.getCell((short) 1); if(gearBoxs.getCell((short)
				 * 1)==null){ deptReport.setGearBox("0"); }else{
				 * 
				 * Cell gearBox = gearBoxs.getCell((short) 2); if (gearBox ==
				 * null) { deptReport.setGearBox(""); } else if
				 * (gearBox.getCellType() == 1) {
				 * deptReport.setGearBox(gearBox.getStringCellValue()); } else
				 * if ( gearBox.getCellType() == 0) { //CELL TYPE IS NUMERIC
				 * deptReport.setGearBox(
				 * String.valueOf(gearBox.getNumericCellValue())); } else {
				 * deptReport.setGearBox("0");
				 * 
				 * } }}
				 */
				// code added on 22.4.14
				/*
				 * Row row171 = sheet.getRow(++s); Cell tugBerthingHrs =
				 * row171.getCell((short) 2); if (tugBerthingHrs == null) {
				 * departureReport.setTugUnBirthTime("0"); } else { if
				 * (tugBerthingHrs.getCellType() == 0) { if
				 * (tugBerthingHrs.getNumericCellValue() < 9) { String
				 * tugBerthingHrsStr = ""; int tugBerthingHrsInt = (int)
				 * tugBerthingHrs.getNumericCellValue(); tugBerthingHrsStr =
				 * Integer.toString(tugBerthingHrsInt);
				 * departureReport.setTugUnBirthTime(tugBerthingHrsStr);
				 * 
				 * } else { quantityAlert =
				 * "please enter values from 0 to 8 in TUG BERTHING HRS";
				 * 
				 * }
				 * 
				 * } else { quantityAlert =
				 * "please enter numeric values in TUG BERTHING HRS"; } } //
				 * validation for tug berthingMins Row row181 =
				 * sheet.getRow(++s); Cell tugBerthingMin =
				 * row181.getCell((short) 2); if (tugBerthingHrs == null) { //
				 * departureReport.setTugUnBirthingMins("0"); } else { if
				 * (tugBerthingMin.getCellType() == 0) { if
				 * (tugBerthingMin.getNumericCellValue() < 60) { String
				 * tugBerthingMinStr = "0"; int tugBerthingHrsInt = (int)
				 * tugBerthingMin.getNumericCellValue(); tugBerthingMinStr =
				 * Integer.toString(tugBerthingHrsInt); //
				 * deptReport.setTugUnBirthingMins(tugBerthingMinStr);
				 * 
				 * } else { quantityAlert =
				 * "please enter values from 0 to 59 in TUG BERTHING MINUTUES";
				 * 
				 * }
				 * 
				 * } else { quantityAlert =
				 * "please enter numeric values from 0 to 59 in TUG BERTHING MINUTUES"
				 * ; } }
				 */
				// end

				if (check) {
					Row deptDate = sheet.getRow(++s);
					Cell depDt = deptDate.getCell((short) 2);
					if (depDt.getCellType() == 3 || depDt == null) {
						quantityAlert = " Departure Date  is empty. " + "Excel file cannot be uploaded.";
						check = false;
					} else if (depDt.getCellType() == 4 || depDt.getCellType() == 5) {
						quantityAlert = " Departure Date Cell Fromat is wrong. " + "Excel file cannot be uploaded.";
						check = false;

					} else if (depDt.getCellType() == 0) { // CELL TYPE IS
															// NUMERIC

						departureReport.setDepartureDate(formatter.format(depDt.getDateCellValue()));

					} else if (depDt.getCellType() == 1) { // CELL TYPES IS A
															// STRING

						quantityAlert = " Departure Date Cell  Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						quantityAlert = " Departure Date  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;

					}
				}

				if (check) {
					Row portStayDayRows = sheet.getRow(++s);
					Cell portStayDayCell = portStayDayRows.getCell((short) 2);

					if (portStayDayCell == null) {
						departureReport.setPortStayHours(0);
					} else if (portStayDayCell.getCellType() == 1) {
						departureReport.setPortStayHours(0);

					} else if (portStayDayCell.getCellType() == 0) {
						departureReport.setPortStayHours((int) portStayDayCell.getNumericCellValue());
					} else {
						departureReport.setPortStayHours(0);
					}

					Cell portStayTimeCell = portStayDayRows.getCell((short) 4);

					if (portStayTimeCell == null) {
						departureReport.setPortStayMins(0);
					} else if (portStayTimeCell.getCellType() == 1) {
						departureReport.setPortStayMins(0);

					} else if (portStayTimeCell.getCellType() == 0) {
						departureReport.setPortStayMins((int) portStayTimeCell.getNumericCellValue());
					} else {
						departureReport.setPortStayMins((int) portStayTimeCell.getNumericCellValue());
					}

					Row ancillarieRow = sheet.getRow(++s);
					Cell ancillarieCell = ancillarieRow.getCell((short) 2);

					if (ancillarieCell.getCellType() == 3 || ancillarieCell == null) {
						departureReport.setAncillaries("0");
					} else if (ancillarieCell.getCellType() == 4 || ancillarieCell.getCellType() == 5) {
						quantityAlert = " No of Anxillaries	 Cell Fromat is wrong. " + "Excel file cannot be uploaded.";
						check = false;

					} else if (ancillarieCell.getCellType() == 0) { // CELL TYPE
																	// IS
																	// NUMERIC
						departureReport.setAncillaries(String.valueOf(ancillarieCell.getNumericCellValue()));

					} else {
						departureReport.setAncillaries("0");
					}

				}

				Row tugHour1Row = sheet.getRow(++s);
				Cell tugHour1 = tugHour1Row.getCell((short) 2);
				if (tugHour1 == null) {
					// arrivalReport.setTugBirthTime("0");
				} else {
					if (tugHour1.getCellType() == 0) {
						if (tugHour1.getNumericCellValue() < 24) {
							String tug1Hour;

							tug1Hour = String.valueOf((int) tugHour1.getNumericCellValue());
							if (tug1Hour != null && !tug1Hour.isEmpty()) {
								if (tug1Hour.length() == 1) {
									departureReport.setTug1Hour("0" + tug1Hour);
								} else {
									departureReport.setTug1Hour(tug1Hour);
								}
							}

						} // else {
							// quantityAlert =
							// "please enter values from 0 to 23 in Tug1 Hour";

						// }

					} else if (tugHour1.getCellType() != 3) {
						quantityAlert = "please enter numeric values in Tug1 Hour";
					}
				}
				// validation for tug berthingMins
				Row tug1MinRow = sheet.getRow(++s);
				Cell tug1MinCell = tug1MinRow.getCell((short) 2);
				if (tug1MinCell == null) {
					// arrivalReport.setTugBirthTime(arrivalReport.getTugBirthTime()
					// + ":00");
				} else {
					if (tug1MinCell.getCellType() == 0) {
						if (tug1MinCell.getNumericCellValue() < 60) {
							String tug1Min;

							tug1Min = String.valueOf((int) tug1MinCell.getNumericCellValue());
							if (tug1Min != null && !tug1Min.isEmpty()) {
								if (tug1Min.length() == 1) {
									departureReport.setTug1Min("0" + tug1Min);
								} else {
									departureReport.setTug1Min(tug1Min);
								}
							}

						} else {
							quantityAlert = "please enter values from 0 to 59 in Tug1 Minutes";

						}

					} else if (tug1MinCell.getCellType() != 3) {
						quantityAlert = "please enter numeric values from 0 to 59 in Tug1 Minutes";
					}
				}

				Row tugHour2Row = sheet.getRow(++s);
				Cell tugHour2 = tugHour2Row.getCell((short) 2);
				if (tugHour2 == null) {
					// arrivalReport.setTugBirthTime("0");
				} else {
					if (tugHour2.getCellType() == 0) {
						if (tugHour2.getNumericCellValue() < 24) {
							String tug2Hour;

							tug2Hour = String.valueOf((int) tugHour2.getNumericCellValue());
							if (tug2Hour != null && !tug2Hour.isEmpty()) {
								if (tug2Hour.length() == 1) {
									departureReport.setTug2Hour("0" + tug2Hour);
								} else {
									departureReport.setTug2Hour(tug2Hour);
								}
							}

						} else {
							quantityAlert = "please enter values from 0 to 23 in Tug2 Hour";

						}

					} else if (tugHour2.getCellType() != 3) {
						quantityAlert = "please enter numeric values in Tug2 Hour";
					}
				}
				// validation for tug berthingMins
				Row tug2MinRow = sheet.getRow(++s);
				Cell tug2MinCell = tug2MinRow.getCell((short) 2);
				if (tug2MinCell == null) {
					// arrivalReport.setTugBirthTime(arrivalReport.getTugBirthTime()
					// + ":00");
				} else {
					if (tug2MinCell.getCellType() == 0) {
						if (tug2MinCell.getNumericCellValue() < 60) {
							String tug2Min;

							tug2Min = String.valueOf((int) tug2MinCell.getNumericCellValue());

							if (tug2Min != null && !tug2Min.isEmpty()) {
								if (tug2Min.length() == 1) {
									departureReport.setTug2Min("0" + tug2Min);
								} else {
									departureReport.setTug2Min(tug2Min);
								}
							}
						} else if (tug2MinCell.getCellType() != 3) {
							quantityAlert = "please enter values from 0 to 59 in Tug2 Minutes";

						}

					} else if (tug2MinCell.getCellType() != 3) {
						quantityAlert = "please enter numeric values from 0 to 59 in Tug2 Minutes";
					}
				}

				Row tugHour3Row = sheet.getRow(++s);
				Cell tugHour3 = tugHour3Row.getCell((short) 2);
				if (tugHour3 == null) {
					// arrivalReport.setTugBirthTime("0");
				} else {
					if (tugHour3.getCellType() == 0) {
						if (tugHour3.getNumericCellValue() < 24) {
							String tug3Hour;
							tug3Hour = String.valueOf((int) tugHour3.getNumericCellValue());
							if (tug3Hour != null && !tug3Hour.isEmpty()) {
								if (tug3Hour.length() == 1) {
									departureReport.setTug3Hour("0" + tug3Hour);
								} else {
									departureReport.setTug3Hour(tug3Hour);
								}
							}
						} else {
							quantityAlert = "please enter values from 0 to 23 in Tug3 Hour";

						}

					} else if (tugHour3.getCellType() != 3) {
						quantityAlert = "please enter numeric values in Tug3 Hour";
					}
				}
				// validation for tug berthingMins
				Row tug3MinRow = sheet.getRow(++s);
				Cell tug3MinCell = tug3MinRow.getCell((short) 2);
				if (tug3MinCell == null) {
					// arrivalReport.setTugBirthTime(arrivalReport.getTugBirthTime()
					// + ":00");
				} else {
					if (tug3MinCell.getCellType() == 0) {
						if (tug3MinCell.getNumericCellValue() < 60) {
							String tug3Min;

							tug3Min = String.valueOf((int) tug3MinCell.getNumericCellValue());
							if (tug3Min != null && !tug3Min.isEmpty()) {
								if (tug3Min.length() == 1) {
									departureReport.setTug3Min("0" + tug3Min);
								} else {
									departureReport.setTug3Min(tug3Min);
								}
							}
						} else {
							quantityAlert = "please enter values from 0 to 59 in Tug3 Minutes";

						}

					} else if (tug3MinCell.getCellType() != 3) {
						quantityAlert = "please enter numeric values from 0 to 59 in Tug3 Minutes";
					}
				}

				Row tugHour4Row = sheet.getRow(++s);
				Cell tugHour4 = tugHour4Row.getCell((short) 2);
				if (tugHour4 == null) {
					// arrivalReport.setTugBirthTime("0");
				} else {
					if (tugHour4.getCellType() == 0) {
						if (tugHour4.getNumericCellValue() < 24) {
							String tug4Hour;

							tug4Hour = String.valueOf((int) tugHour4.getNumericCellValue());
							if (tug4Hour != null && !tug4Hour.isEmpty()) {
								if (tug4Hour.length() == 1) {
									departureReport.setTug4Hour("0" + tug4Hour);
								} else {
									departureReport.setTug4Hour(tug4Hour);
								}
							}
						} else {
							quantityAlert = "please enter values from 0 to 23 in Tug4 Hour";

						}

					} else if (tugHour4.getCellType() != 3) {
						quantityAlert = "please enter numeric values in Tug4 Hour";
					}
				}
				// validation for tug berthingMins
				Row tug4MinRow = sheet.getRow(++s);
				Cell tug4MinCell = tug4MinRow.getCell((short) 2);
				if (tug4MinCell == null) {
					// arrivalReport.setTugBirthTime(arrivalReport.getTugBirthTime()
					// + ":00");
				} else {
					if (tug4MinCell.getCellType() == 0) {
						if (tug4MinCell.getNumericCellValue() < 60) {
							String tug4Min;

							tug4Min = String.valueOf((int) tug4MinCell.getNumericCellValue());
							if (tug4Min != null && !tug4Min.isEmpty()) {
								if (tug4Min.length() == 1) {
									departureReport.setTug4Min("0" + tug4Min);
								} else {
									departureReport.setTug4Min(tug4Min);
								}
							}
						} else {
							quantityAlert = "please enter values from 0 to 59 in Tug4 Minutes";

						}

					} else if (tug4MinCell.getCellType() != 3) {
						quantityAlert = "please enter numeric values from 0 to 59 in Tug4 Minutes";
					}
				}

				if (check) {
					Row consumptionQty = sheet.getRow(++s);
					Cell foconsumptionQty = consumptionQty.getCell((short) 1);

					if (foconsumptionQty == null) {
						departureReport.setFoConsumpionQty("0");
					} else if (foconsumptionQty.getCellType() == 1) {
						departureReport.setFoConsumpionQty("0");

					} else if (foconsumptionQty.getCellType() == 0) {
						departureReport.setFoConsumpionQty(String.valueOf(foconsumptionQty.getNumericCellValue()));
					} else {
						departureReport.setFoConsumpionQty("0");
					}

					Cell goconsumptionQty = consumptionQty.getCell((short) 3);
					if (goconsumptionQty == null) {
						departureReport.setGoConsumptionQty("0");
					} else if (goconsumptionQty.getCellType() == 1) {
						departureReport.setGoConsumptionQty("0");

					} else if (goconsumptionQty.getCellType() == 0) {
						departureReport.setGoConsumptionQty(String.valueOf(goconsumptionQty.getNumericCellValue()));
					} else {
						departureReport.setFoConsumpionQty("0");
					}
				}

				if (check) {
					Row fuelSuppliedDate = sheet.getRow(++s);
					Cell fuelSuppliedDt = fuelSuppliedDate.getCell((short) 2);

					if (fuelSuppliedDt.getCellType() == 3 || fuelSuppliedDt == null) {
						departureReport.setFuelSuppliedDate("");
					} else if (fuelSuppliedDt.getCellType() == 4 || fuelSuppliedDt.getCellType() == 5) {
						departureReport.setFuelSuppliedDate("");
					} else if (fuelSuppliedDt.getCellType() == 0) {
						departureReport.setFuelSuppliedDate(formatter.format(fuelSuppliedDt.getDateCellValue()));

					} else if (fuelSuppliedDt.getCellType() == 1) {
						departureReport.setFuelSuppliedDate("");
					}
				}

				if (check) {
					Row foDet = sheet.getRow(++s);
					Cell foSuppiedQty = foDet.getCell((short) 1);

					if (foSuppiedQty == null) {
						departureReport.setFoSuppliedQty("0");
					} else if (foSuppiedQty.getCellType() == 1) {
						departureReport.setFoSuppliedQty("0");

					} else if (foSuppiedQty.getCellType() == 0) {
						departureReport.setFoSuppliedQty(String.valueOf(foSuppiedQty.getNumericCellValue()));
					} else {
						departureReport.setFoSuppliedQty("0");
					}

					Cell foSuppliedRate = foDet.getCell((short) 3);
					if (foSuppliedRate == null) {
						departureReport.setFoSuppliedRate("0");
					} else if (foSuppliedRate.getCellType() == 1) {
						departureReport.setFoSuppliedRate("0");

					} else if (foSuppliedRate.getCellType() == 0) {
						departureReport.setFoSuppliedRate(String.valueOf(foSuppliedRate.getNumericCellValue()));
					} else {
						departureReport.setFoSuppliedRate("0");
					}
				}

				
				
				if (check) {
					Row goDet = sheet.getRow(++s);
					Cell goSuppiedQty = goDet.getCell((short) 1);

					if (goSuppiedQty == null) {
						departureReport.setGoSuppliedQty("0");
					} else if (goSuppiedQty.getCellType() == 1) {
						departureReport.setGoSuppliedQty("0");

					} else if (goSuppiedQty.getCellType() == 0) {
						departureReport.setGoSuppliedQty(String.valueOf(goSuppiedQty.getNumericCellValue()));
					} else {
						departureReport.setGoSuppliedQty("0");
					}

					Cell goSuppliedRate = goDet.getCell((short) 3);
					if (goSuppliedRate == null) {
						departureReport.setGoSuppliedRate("0");
					} else if (goSuppliedRate.getCellType() == 1) {
						departureReport.setGoSuppliedRate("0");

					} else if (goSuppliedRate.getCellType() == 0) {
						departureReport.setGoSuppliedRate(String.valueOf(goSuppliedRate.getNumericCellValue()));
					} else {
						departureReport.setGoSuppliedRate("0");
					}
				}
				
				if (check) {
					Row pilotagehr = sheet.getRow(++s);
					Cell goSuppiedQty = pilotagehr.getCell((short) 1);

					if (goSuppiedQty == null) {
						departureReport.setPilotHrs(0.0);
					} else if (goSuppiedQty.getCellType() == 1) {
						departureReport.setPilotHrs(0.0);

					} else if (goSuppiedQty.getCellType() == 0) {
						departureReport.setPilotHrs(goSuppiedQty.getNumericCellValue());
					} else {
						departureReport.setPilotHrs(0.0);
					}

					Cell goSuppliedRate = pilotagehr.getCell((short) 3);
					if (goSuppliedRate == null) {
						departureReport.setMoorBoattHrs("0");
					} else if (goSuppliedRate.getCellType() == 1) {
						departureReport.setMoorBoattHrs("0");

					} else if (goSuppliedRate.getCellType() == 0) {
						departureReport.setMoorBoattHrs(String.valueOf(goSuppliedRate.getNumericCellValue()));
					} else {
						departureReport.setMoorBoattHrs("0");
					}
				}

			} 
			
			if(departureReport.getPortCode().equals("KWSWK") || departureReport.getPortCode().equals("KWKWI") || departureReport.getPortCode().equals("KWSAA")){
				
				if (check) {

					Row berthRow = sheet.getRow(++s);
					Cell numberOfBerth = berthRow.getCell((short) 2);
					if (numberOfBerth == null) {
						quantityAlert = " Number of Berth is empty. " + "Excel file cannot be uploaded.";
						check = false;
					} else if (numberOfBerth.getCellType() == 3 || numberOfBerth.getCellType() == 4 || numberOfBerth.getCellType() == 5) {
						quantityAlert = " Number of Berth Cell Fromat is wrong. " + "Excel file cannot be uploaded.";
						check = false;

					} else if (numberOfBerth.getCellType() == 1) { // CELL TYPES IS A

						quantityAlert = " Number of Berth Cell  Format Should be (MM:DD/YYYY HH24:MI) . " + "Excel file cannot be uploaded.";
						check = false;

					} else if (numberOfBerth.getCellType() == 0) { 
						
						Double nBerth = numberOfBerth.getNumericCellValue();
						departureReport.setNumOfBerth(nBerth);
					} else {
						quantityAlert = " Number of Berth  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;

					}
				}
			}
			// flag

			boolean alreadyexits = false;
			boolean arrivalisthere = false;
			
			if (quantityAlert  == null || "".equals(quantityAlert.trim())) {
				alertMsg = vesselDepartureReportDao.checkarrivaldtlisthere(departureReport);

				if (alertMsg == null || "".equals(alertMsg.trim())) {
					alreadyexits = vesselDepartureReportDao.getcheckrecordexists(departureReport);
					arrivalisthere = vesselDepartureReportDao.isthereinArrival(departureReport);

					if (alreadyexits) {
						displaymsg = "Already  Departured for corresponding Voyage" + departureReport.getVoyageId() + " Vessel:"
								+ departureReport.getVesselCode() + "";
					} else if (arrivalisthere) {/*
						displaymsg = "Does not have Arrival Report for this Voyage :" + departureReport.getVoyageId() + " vessel :"
								+ departureReport.getVesselCode() + "  Port: " + departureReport.getPortCode() + "  Sequence :"
								+ departureReport.getPortSeq() + "";
					*/}

					if ("".equals(displaymsg)) {

						vesselDepartureReportResultBean = vesselDepartureReportDao.insertVesslDepartureReport(departureReport);
						if (vesselDepartureReportResultBean.isSuccess()) {
							alertMsg = "Excel file uploaded successfully";
						} else {
							alertMsg = "Excel file not upload";
						}
						hh = 0;
						mm = 0;
//						Integer refcount = gfsvoyageintegrationDAO.getSyncVoyageCheck();
//						if (refcount != null && refcount > 0) {
//							try {
//								bean = gfsvoyageintegrationDAO.getVoyageSyncDetails(departureReport.getVoyageId(),"VesselDepartureReportServiceImpl.uploadFile");// Voyage Sync for AD ports.
//							} catch (Exception e) {
//								e.printStackTrace();
//							}
//						}
					} else {

						alertMsg = displaymsg;

					}
				} else {
					alertMsg = "" + alertMsg;

				}

			} else {
				alertMsg = quantityAlert;

			}

		} catch (Exception e) {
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

	private String addtotcranehrs(String hrs, String minues) throws Exception {

		hh = hh + Integer.parseInt(hrs);
		mm = mm + Integer.parseInt(minues);
		if (mm >= 60) {
			mm -= 60;
			hh = hh + 1;
		}

		return hh + ":" + mm;
	}
	
	@Override
	public double getArrivalRobQuantity(VesselDepartureReportBean vesselDepartureReport) {
		return vesselDepartureReportDao.getArrivalRobQuantity(vesselDepartureReport);
	}

	@Override
	public VesselDepartureReportBean getVesselDepartureReportFromSPCA(VesselDepartureReportBean departureReport) {
		return vesselDepartureReportDao.getVesselDepartureReportFromSPCA(departureReport);
	}
	
	@Override
	public String checkEstimateApproved(String arrivalId) {
		return vesselDepartureReportDao.checkEstimateApproved(arrivalId );
	}
	
	@Override
	public VesselDepartureReportResultBean checkArrival(VesselDepartureReportBean departureReport) {
		return vesselDepartureReportDao.checkArrival(departureReport );
	}

	@Override
	public VesselDepartureReportResultBean sendMail(VesselDepartureReportBean departureReport, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.sendMail(departureReport,request);
	}

	@Override
	public VesselDepartureReportResultBean approveLevel1(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.approveLevel1(crreqid,request);
	}

	@Override
	public VesselDepartureReportResultBean rejectLevel1(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.rejectLevel1(crreqid,request);
	}

	@Override
	public VesselDepartureReportResultBean approveLevel2(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.approveLevel2(crreqid,request);
	}

	@Override
	public VesselDepartureReportResultBean rejectLevel2(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.rejectLevel2(crreqid,request);
	}

	@Override
	public EstimatesResultBean approveEstimates(Estimates estimates, String string) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.approveEstimates(estimates,string);
	}

	@Override
	public EstimatesResultBean approveestimatesCharterHireCost(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.approveestimatesCharterHireCost(estimates);
	}

	@Override
	public EstimatesResultBean approveestimatesBunkerFOCost(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.approveestimatesBunkerFOCost(estimates);
	}

	@Override
	public EstimatesResultBean approveestimatesBunkerGOCost(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.approveestimatesBunkerGOCost(estimates);
	}

	@Override
	public EstimatesResultBean PortCostEstimatePass(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.PortCostEstimatePass(estimates);
	}

	@Override
	public VesselDepartureReportResultBean approve1(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.approve1(crreqid,request);
	}

	@Override
	public VesselDepartureReportResultBean approve2(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.approve2(crreqid,request);
	}

	@Override
	public VesselDepartureReportResultBean reject1(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.reject1(crreqid, request);
	}

	@Override
	public VesselDepartureReportResultBean reject2(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.reject2(crreqid, request);
	}

	@Override
	public VesselDepartureReportResultBean resendMail(Integer crreqid, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.resendMail(crreqid, request);
	}

	@Override
	public VesselDepartureReportResultBean editapprove(Integer crreqid) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.editapprove(crreqid);
	}

	@Override
	public VesselDepartureReportResultBean approveLevelManual(VesselDepartureReportBean bean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.approveLevelManual(bean,request);
	}

	@Override
	public VesselDepartureReportResultBean rejectLevelManual(VesselDepartureReportBean bean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.rejectLevelManual(bean,request);
	}

	@Override
	public VesselDepartureReportResultBean approveLevel2Manual(VesselDepartureReportBean bean, VesselDepartureReportBean bean2, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.approveLevel2Manual(bean,bean2,request);  
	}

	@Override
	public VesselDepartureReportResultBean rejectLevel2Manual(VesselDepartureReportBean bean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.rejectLevel2Manual(bean,request);
	}

	@Override
	public int logcount(String getDepartureId) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.logcount(getDepartureId);
	}

	@Override
	public VesselDepartureReportBean getVesselDepartureReportlog(String getDepartureId) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.getVesselDepartureReportlog(getDepartureId);
	}

	@Override
	public EstimatesResultBean approveestimatesCharterHireCostJVPOSTING(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.approveestimatesCharterHireCostJVPOSTING(estimates);
	}

	@Override
	public EstimatesResultBean approveestimatesBunkerFOCostJVPOSTING(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.approveestimatesBunkerFOCostJVPOSTING(estimates);
	}

	@Override
	public EstimatesResultBean approveestimatesBunkerGOCostJVPOSTING(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.approveestimatesBunkerGOCostJVPOSTING(estimates);
	}

	@Override
	public EstimatesResultBean PortCostEstimatePassJVPOSTING(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.PortCostEstimatePassJVPOSTING(estimates);
	}

	@Override
	public VesselDepartureReportResultBean finalreject(VesselDepartureReportBean bean, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.finalreject(bean,request);
	}

	@Override
	public VesselDepartureReportBean getCompany(String portCode) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.getCompany(portCode);
	}
	
	@Override
	public VesselDepartureReportResultBean approveLevel2ManualAgentMailSent(VesselDepartureReportBean bean, VesselDepartureReportBean bean2, HttpServletRequest request) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.approveLevel2ManualAgentMailSent(bean,bean2,request);
	}
	
	@Override
	public VesselDepartureReportBean approveestimatesCharterBunkerFoBunkerGoPortCost(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.approveestimatesCharterBunkerFoBunkerGoPortCost(estimates);
	}

	@Override
	public VesselDepartureReportResultBean approveestimatesCharterBunkerFoBunkerGoPortCostJVPOSTING(Estimates estimates) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.approveestimatesCharterBunkerFoBunkerGoPortCostJVPOSTING(estimates);
	}
	
	@Override
	public VesselDepartureReportResultBean getPortCurrency(VesselDepartureReportBean bean) {
		return vesselDepartureReportDao.getPortCurrency(bean);
	}
	
	@Override
	public VesselDepartureReportResultBean getExchangeRate(VesselDepartureReportBean bean) {
		return vesselDepartureReportDao.getExchangeRate(bean);
	}
	
	@Override
	public void insertMiscFiles(String departureId,String filedetailid,String description, String  filename,String  path) {
		vesselDepartureReportDao.insertMiscFiles(departureId,filedetailid,description,filename,path);
		
	}
	
	@Override
	public boolean deleteFile(MiscellaneousBean objMiscellaneousBean) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.deleteFile(objMiscellaneousBean);
	}
	
	@Override
	public boolean deleteMiscFilesPath(String departureId) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.deleteMiscFilesPath(departureId);
	}
	
	@Override
	public void insertMiscFilesCr(String departureId,String filedetailCrid,String description, String  filename,String  path) {
		vesselDepartureReportDao.insertMiscFilesCr(departureId,filedetailCrid,description,filename,path);
		
	}
	
	@Override
	public boolean deleteMiscFilesPathCr(String departureId) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.deleteMiscFilesPathCr(departureId);
	}

	@Override
	public List<List<Integer>> getContainerList1(VesselDepartureReportBean departureReport) {
		// TODO Auto-generated method stub
		List<List<Integer>> containerList = vesselDepartureReportDao.getContainerList1(departureReport);
		return containerList;
	}

	@Override
	public VesselDepartureReportResultBean editapprove1(Integer crreqid) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.editapprove1(crreqid);
	}

	@Override
	public VesselDepartureReportResultBean checkCommencedLoad(String port, String voyage, String commenDtae) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.checkCommencedLoad(port,voyage,commenDtae);
	}
	
	@Override
	public VesselDepartureReportResultBean getArrivalRobData(VesselDepartureReportBean bean) {
		// TODO Auto-generated method stub
		return vesselDepartureReportDao.getArrivalRobData( bean);
	}
}
