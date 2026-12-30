package com.feedertech.mis.vesselFinDetail;

import java.io.File;
import java.io.FileOutputStream;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Service
public class VslFinServiceImpl implements VslFinService {

	@Autowired
	VslFinDAO UploadReportDAO;

	@Override
	public List<VslFinBean> getList(VslFinBean list) throws CustomException {
		// TODO Auto-generated method stub
		return UploadReportDAO.getList(list);
	}

	@Override
	public VslFinResultBean uploadFile(MultipartFile file) throws Exception {

		String alertMsg = "";
		boolean isOverWriteable = false;
		@SuppressWarnings("unused")
		boolean isDeleted = false;
		VslFinResultBean rsBean = new VslFinResultBean();
		try {

			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			String fileName = file.getOriginalFilename();
			Sheet sheet = null;
			StringBuffer sb = new StringBuffer();
			if (fileName.endsWith("xlsx") || fileName.endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls") || fileName.endsWith("XLS")) {

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}

			VslFinBean hdr = new VslFinBean();
			List<VslFinDtlBean> qtrlyDtl = new ArrayList<VslFinDtlBean>();
			List<VslFinDtlBean> annualDtl = new ArrayList<VslFinDtlBean>();
			List<VslFinDtlBean> projectDtl = new ArrayList<VslFinDtlBean>();

			Row rowtaken = sheet.getRow(3);
			Cell vesselcodecel = rowtaken.getCell(1);
			if (vesselcodecel == null) {
				alertMsg =  alertMsg+"\n Vessel is empty. Excel file cannot be uploaded.";
				// return alertMsg;
			} else if (vesselcodecel.getCellType() == 1) {
				hdr.setVesselName(checkNullValue(vesselcodecel.getStringCellValue()).trim());
			} else if (vesselcodecel.getCellType() == 0) {
				alertMsg =  alertMsg+"\n Vessel Should be Text. Excel file cannot be uploaded.";
				// return alertMsg;
			} else {
				alertMsg =  alertMsg+"\n Vessel  Format is Wrong. Excel file cannot be uploaded.";
				// return alertMsg;
			}

			// ///country buiild
			Cell cuntryBuildd = rowtaken.getCell(6);
			if (cuntryBuildd == null) {
				alertMsg =  alertMsg+"\n Country Build is empty. Excel file cannot be uploaded.";
				// return alertMsg;
			} else if (cuntryBuildd.getCellType() == 1) {
				hdr.setCountryBuild(checkNullValue(cuntryBuildd.getStringCellValue()).trim());
			} else if (cuntryBuildd.getCellType() == 0) {
				alertMsg =  alertMsg+"\n Country Build Should be Text. Excel file cannot be uploaded.";
				// return alertMsg;
			} else {
				alertMsg =  alertMsg+"\n Country Build Format is Wrong. Excel file cannot be uploaded.";
				// return alertMsg;
			}

			// ///intake 14T
			Cell intake14T = rowtaken.getCell(11);
			if (intake14T == null) {
				alertMsg =  alertMsg+"\n Intake 14T is empty. Excel file cannot be uploaded.";
			} else if (intake14T.getCellType() == 1) {
				hdr.setHomogeneoudIntake14t(checkNullInteger(intake14T.getStringCellValue().trim()));
			} else if (intake14T.getCellType() == 0) {
				hdr.setHomogeneoudIntake14t(Integer.parseInt(getDoubleValue(String.valueOf(intake14T.getNumericCellValue()))));
			} else {
				alertMsg =  alertMsg+"\n Intake 14T  Format is Wrong. Excel file cannot be uploaded.";
			}

			rowtaken = sheet.getRow(4);
			// ///sector
			Cell sector = rowtaken.getCell(1);
			if (sector == null) {
				alertMsg =  alertMsg+"\n Sector is empty. Excel file cannot be uploaded.";
			} else if (sector.getCellType() == 1) {
				hdr.setSector(checkNullValue(sector.getStringCellValue()).trim());
			} else if (sector.getCellType() == 0) {
				alertMsg =  alertMsg+"\n Sector Should be Text. Excel file cannot be uploaded.";
			} else {
				alertMsg =  alertMsg+"\n Sector  Format is Wrong. Excel file cannot be uploaded.";
			}

			// ///yard Tier
			Cell yardTier = rowtaken.getCell(6);
			if (yardTier == null) {
				alertMsg =  alertMsg+"\n Yard Tier is empty. Excel file cannot be uploaded.";
			} else if (yardTier.getCellType() == 1) {
				hdr.setYardTier(checkNullValue(yardTier.getStringCellValue()).trim());
			} else if (yardTier.getCellType() == 0) {
				alertMsg =  alertMsg+"\n Yard Tier Should be Text. Excel file cannot be uploaded.";
			} else {
				alertMsg =  alertMsg+"\n Yard Tier  Format is Wrong. Excel file cannot be uploaded.";
			}

			// ///ECO
			Cell eco = rowtaken.getCell(11);
			if (eco == null) {
				alertMsg =  alertMsg+"\n Eco is empty. Excel file cannot be uploaded.";
			} else if (eco.getCellType() == 1) {
				hdr.setEco(checkNullValue(eco.getStringCellValue().trim()));
			} else if (eco.getCellType() == 0) {
				alertMsg =  alertMsg+"\n Eco Format is Wrong. Excel file cannot be uploaded.";
				// hdr.setHomogeneoudIntake14t(Integer.parseInt(getDoubleValue(String.valueOf(eco.getNumericCellValue()))));
			} else {
				alertMsg =  alertMsg+"\n Eco Format is Wrong. Excel file cannot be uploaded.";
			}

			rowtaken = sheet.getRow(5);
			// ///size
			Cell size = rowtaken.getCell(1);
			if (size == null) {
				alertMsg =  alertMsg+"\n size is empty. Excel file cannot be uploaded.";
			} else if (size.getCellType() == 1) {
				hdr.setSize(checkNullInteger(size.getStringCellValue().trim()));
			} else if (size.getCellType() == 0) {
				hdr.setSize(Integer.parseInt(getDoubleValue(String.valueOf(size.getNumericCellValue()))));
			} else {
				alertMsg =  alertMsg+"\n size  Format is Wrong. Excel file cannot be uploaded.";
			}

			// ///Gear
			Cell gear = rowtaken.getCell(6);
			if (gear == null) {
				alertMsg =  alertMsg+"\n Gear is empty. Excel file cannot be uploaded.";
			} else if (gear.getCellType() == 1) {
				hdr.setGear(checkNullValue(gear.getStringCellValue().trim()));
			} else if (gear.getCellType() == 0) {
				alertMsg =  alertMsg+"\n Gear  Format is Wrong. Excel file cannot be uploaded.";
			} else {
				alertMsg =  alertMsg+"\n Gear  Format is Wrong. Excel file cannot be uploaded.";
			}

			// ///Efficiency
			Cell efficiency = rowtaken.getCell(11);
			if (efficiency == null) {
				alertMsg =  alertMsg+"\n Efficiency is empty. Excel file cannot be uploaded.";
			} else if (efficiency.getCellType() == 1) {
				hdr.setEfficiency(checkNullInteger(efficiency.getStringCellValue().trim()));
			} else if (efficiency.getCellType() == 0) {
				hdr.setEfficiency(Integer.parseInt(getDoubleValue(String.valueOf(efficiency.getNumericCellValue()))));
			} else {
				alertMsg =  alertMsg+"\n Efficiency Format is Wrong. Excel file cannot be uploaded.";
			}

			rowtaken = sheet.getRow(6);
			// ///Year Build
			Cell yrbld = rowtaken.getCell(1);
			if (yrbld == null) {
				alertMsg =  alertMsg+"\n Year Build is empty. Excel file cannot be uploaded.";
			} else if (yrbld.getCellType() == 1) {
				hdr.setYearOfBuild(checkNullInteger(yrbld.getStringCellValue().trim()));
			} else if (yrbld.getCellType() == 0) {
				hdr.setYearOfBuild(Integer.parseInt(getDoubleValue(String.valueOf(yrbld.getNumericCellValue()))));
			} else {
				alertMsg =  alertMsg+"\n Year Build Format is Wrong. Excel file cannot be uploaded.";
			}

			// ///DWT Capacity
			Cell dwt = rowtaken.getCell(6);
			if (dwt == null) {
				alertMsg =  alertMsg+"\n DWT Capacity is empty. Excel file cannot be uploaded.";
			} else if (dwt.getCellType() == 1) {
				hdr.setDwtCapacity(checkNullInteger(dwt.getStringCellValue().trim()));
			} else if (dwt.getCellType() == 0) {
				hdr.setDwtCapacity(Double.parseDouble((String.valueOf(dwt.getNumericCellValue()))));
			} else {
				alertMsg =  alertMsg+"\n DWT Capacity Format is Wrong. Excel file cannot be uploaded.";
			}

			// ///scrubber fitted
			Cell scrbft = rowtaken.getCell(11);
			if (scrbft == null) {
				alertMsg =  alertMsg+"\n Scrubber Fitted is empty. Excel file cannot be uploaded.";
			} else if (efficiency.getCellType() == 1) {
				hdr.setScrubberFitted(checkNullValue(efficiency.getStringCellValue().trim()));
			} else if (efficiency.getCellType() == 0) {
				alertMsg =  alertMsg+"\n Scrubber Fitted  Format is Wrong. Excel file cannot be uploaded.";
			} else {
				alertMsg =  alertMsg+"\n Scrubber Fitted  Format is Wrong. Excel file cannot be uploaded.";
			}

			rowtaken = sheet.getRow(7);
			// ///Ice Class
			Cell iceclass = rowtaken.getCell(1);
			if (iceclass == null) {
				alertMsg =  alertMsg+"\n Ice Class is empty. Excel file cannot be uploaded.";
			} else if (iceclass.getCellType() == 1) {
				hdr.setIceClass(checkNullValue(iceclass.getStringCellValue().trim()));
			} else if (iceclass.getCellType() == 0) {
				alertMsg =  alertMsg+"\n Ice Class Format is Wrong. Excel file cannot be uploaded.";
			} else {
				alertMsg =  alertMsg+"\n Ice Class Format is Wrong. Excel file cannot be uploaded.";
			}

			// ///Reefer Capacity
			Cell rfrcpcty = rowtaken.getCell(6);
			if (rfrcpcty == null) {
				alertMsg =  alertMsg+"\n Reefer Capacity is empty. Excel file cannot be uploaded.";
			} else if (rfrcpcty.getCellType() == 1) {
				hdr.setRfCapacity(checkNullInteger(getDoubleValue(rfrcpcty.getStringCellValue().trim())));
			} else if (rfrcpcty.getCellType() == 0) {
				hdr.setRfCapacity(Integer.parseInt(getDoubleValue(String.valueOf(rfrcpcty.getNumericCellValue()))));
			} else {
				alertMsg =  alertMsg+"\n Reefer Capacity Format is Wrong. Excel file cannot be uploaded.";
			}

			rowtaken = sheet.getRow(10);
			// ///Download Date
			// Cell iceclass = rowtaken.getCell(2);
			// if (iceclass == null) {
			// alertMsg =  alertMsg+"\n Ice Class is empty. Excel file cannot be uploaded.";
			// } else if (iceclass.getCellType() == 1) {
			// hdr.setIceClass(checkNullValue(iceclass.getStringCellValue().trim()));
			// } else if (iceclass.getCellType() == 0) {
			// alertMsg =
			// "Ice Class Format is Wrong. Excel file cannot be uploaded.";
			// } else {
			// alertMsg =
			// "Ice Class Format is Wrong. Excel file cannot be uploaded.";
			// }

			rowtaken = sheet.getRow(11);
			// ///Download by
			Cell dwnldBy = rowtaken.getCell(1);
			if (dwnldBy == null) {
				alertMsg =  alertMsg+"\n Download By is empty. Excel file cannot be uploaded.";
			} else if (dwnldBy.getCellType() == 1) {
				hdr.setDownloadedBy(checkNullValue(getDoubleValue(dwnldBy.getStringCellValue().trim())));
			} else if (dwnldBy.getCellType() == 0) {
				alertMsg =  alertMsg+"\n Download By is empty. Excel file cannot be uploaded.";
			} else {
				alertMsg =  alertMsg+"\n Download By Format is Wrong. Excel file cannot be uploaded.";
			}

			rowtaken = sheet.getRow(12);
			// ///Download For
			Cell dwnldFor = rowtaken.getCell(1);
			if (dwnldFor == null) {
				alertMsg =  alertMsg+"\n Download For is empty. Excel file cannot be uploaded.";
			} else if (dwnldFor.getCellType() == 1) {
				hdr.setDownloadedFor(checkNullValue(getDoubleValue(dwnldFor.getStringCellValue().trim())));
			} else if (dwnldFor.getCellType() == 0) {
				alertMsg =  alertMsg+"\n Download For is empty. Excel file cannot be uploaded.";
			} else {
				alertMsg =  alertMsg+"\n Download For Format is Wrong. Excel file cannot be uploaded.";
			}

			rowtaken = sheet.getRow(13);
			// ///MSI BAse case For
			Cell baseCase = rowtaken.getCell(1);
			if (baseCase == null) {
				alertMsg =  alertMsg+"\n MSI base case is empty. Excel file cannot be uploaded.";
			} else if (baseCase.getCellType() == 1) {
				hdr.setMsiBaseCase(checkNullValue(getDoubleValue(baseCase.getStringCellValue().trim())));
			} else if (baseCase.getCellType() == 0) {
				alertMsg =  alertMsg+"\n MSI base case is empty. Excel file cannot be uploaded.";
			} else {
				alertMsg =  alertMsg+"\n MSI base case Format is Wrong. Excel file cannot be uploaded.";
			}

			rowtaken = sheet.getRow(15);
			for (Cell cell : rowtaken) {
				VslFinDtlBean dtlTmp = new VslFinDtlBean();
				if (cell != null && cell.getColumnIndex() != 0 && !cell.getStringCellValue().trim().isEmpty()) {
					dtlTmp.setQtrly(checkNullValue(getDoubleValue(cell.getStringCellValue().trim())));
					Row rowtakenCol =  sheet.getRow(16);
					// ///Fair Market Value
					Cell tmp1 = rowtakenCol.getCell(cell.getColumnIndex());
					if (tmp1 == null) {
						alertMsg =  alertMsg+"\n Fair Market Value is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 1) {
						alertMsg =  alertMsg+"\n Fair Market Value is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 0) {
						dtlTmp.setFairMrktValue((Double.parseDouble((String.valueOf(tmp1.getNumericCellValue())))));
					} else {
						alertMsg =  alertMsg+"\n Fair Market Value Format is Wrong. Excel file cannot be uploaded.";
					}

					rowtakenCol =  sheet.getRow(17);
					// ///Fair Market Value
					tmp1 = rowtakenCol.getCell(cell.getColumnIndex());
					if (tmp1 == null) {
						alertMsg =  alertMsg+"\n 1 Yr TC Rate is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 1) {
						alertMsg =  alertMsg+"\n 1 Yr TC Rate is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 0) {
						dtlTmp.setYr1TcRate((Double.parseDouble((String.valueOf(tmp1.getNumericCellValue())))));
					} else {
						alertMsg =  alertMsg+"\n 1 Yr TC Rate Format is Wrong. Excel file cannot be uploaded.";
					}
					qtrlyDtl.add(dtlTmp);

				}
			}

			rowtaken = sheet.getRow(19);
			for (Cell cell : rowtaken) {
				VslFinDtlBean dtlTmp = new VslFinDtlBean();
				if (cell != null && cell.getColumnIndex() != 0 && cell.getNumericCellValue()>0 ) {
					dtlTmp.setAnnYear( getDoubleValue(cell.getNumericCellValue()+"" ) );
					Row rowtakenCol = sheet.getRow(20);
					// // ///Fair Market Value
					Cell tmp1 = rowtakenCol.getCell(cell.getColumnIndex());
					// if (tmp1 == null) {
					// alertMsg =
					// "BenchMark is empty. Excel file cannot be uploaded.";
					// } else if (tmp1.getCellType() == 1) {
					// alertMsg =
					// "BenchMark Value is empty. Excel file cannot be uploaded.";
					// } else if (tmp1.getCellType() == 0) {
					// dtlTmp.set
					// FairMrktValue((Double.parseDouble((String.valueOf(tmp1.getNumericCellValue())))));
					// } else {
					// alertMsg =
					// "BenchMark Value Format is Wrong. Excel file cannot be uploaded.";
					// }

					rowtakenCol =  sheet.getRow(21);
					tmp1 = rowtakenCol.getCell(cell.getColumnIndex());
					if (tmp1 == null) {
						alertMsg =  alertMsg+"\n New Build Contract is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 1) {
						alertMsg =  alertMsg+"\n New Build Contract is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 0) {
						dtlTmp.setNewBildCntrctPrice((Double.parseDouble((String.valueOf(tmp1.getNumericCellValue())))));
					} else {
						alertMsg =  alertMsg+"\n New Build Contract is Wrong. Excel file cannot be uploaded.";
					}

					rowtakenCol =  sheet.getRow(22);
					tmp1 = rowtakenCol.getCell(cell.getColumnIndex());
					if (tmp1 == null) {
						alertMsg =  alertMsg+"\n 0 Yr Old Rate is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 1) {
						alertMsg =  alertMsg+"\n 0 Yr Old Rate is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 0) {
						dtlTmp.setYr0OldPrice((Double.parseDouble((String.valueOf(tmp1.getNumericCellValue())))));
					} else {
						alertMsg =  alertMsg+"\n 0 Yr Old Rate Format is Wrong. Excel file cannot be uploaded.";
					}

					rowtakenCol =  sheet.getRow(23);
					tmp1 = rowtakenCol.getCell(cell.getColumnIndex());
					if (tmp1 == null) {
						alertMsg =  alertMsg+"\n 5 Yr Old Rate is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 1) {
						alertMsg =  alertMsg+"\n 5 Yr Old Rate is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 0) {
						dtlTmp.setYr5OldPrice((Double.parseDouble((String.valueOf(tmp1.getNumericCellValue())))));
					} else {
						alertMsg =  alertMsg+"\n 5 Yr Old Rate Format is Wrong. Excel file cannot be uploaded.";
					}

					rowtakenCol =  sheet.getRow(24);
					tmp1 = rowtakenCol.getCell(cell.getColumnIndex());
					if (tmp1 == null) {
						alertMsg =  alertMsg+"\n 10 Yr Old Rate is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 1) {
						alertMsg =  alertMsg+"\n 10 Yr Old Rate is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 0) {
						dtlTmp.setYr10OldPrice((Double.parseDouble((String.valueOf(tmp1.getNumericCellValue())))));
					} else {
						alertMsg =  alertMsg+"\n 10 Yr Old Rate Format is Wrong. Excel file cannot be uploaded.";
					}

					rowtakenCol =  sheet.getRow(25);
					tmp1 = rowtakenCol.getCell(cell.getColumnIndex());
					if (tmp1 == null) {
						alertMsg =  alertMsg+"\n 15 Yr Old Rate is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 1) {
						alertMsg =  alertMsg+"\n 15 Yr Old Rate is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 0) {
						dtlTmp.setYr15OldPrice((Double.parseDouble((String.valueOf(tmp1.getNumericCellValue())))));
					} else {
						alertMsg =  alertMsg+"\n 15 Yr Old Rate Format is Wrong. Excel file cannot be uploaded.";
					}

					rowtakenCol =  sheet.getRow(26);
					tmp1 = rowtakenCol.getCell(cell.getColumnIndex());
					if (tmp1 == null) {
						alertMsg =  alertMsg+"\n 20 Yr Old Rate is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 1) {
						alertMsg =  alertMsg+"\n 20 Yr Old Rate is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 0) {
						dtlTmp.setYr20OldPrice((Double.parseDouble((String.valueOf(tmp1.getNumericCellValue())))));
					} else {
						alertMsg =  alertMsg+"\n 20 Yr Old Rate Format is Wrong. Excel file cannot be uploaded.";
					}

					rowtakenCol =  sheet.getRow(27);
					// ///Scrap Price
					tmp1 = rowtakenCol.getCell(cell.getColumnIndex());
					if (tmp1 == null) {
						alertMsg =  alertMsg+"\n Scrap Price is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 1) {
						alertMsg = "Scrap Price is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 0) {
						dtlTmp.setScrapPrice((Double.parseDouble((String.valueOf(tmp1.getNumericCellValue())))));
					} else {
						alertMsg = "Scrap Price Format is Wrong. Excel file cannot be uploaded.";
					}

					rowtakenCol =  sheet.getRow(28);
					// ///F1 Yr TC Rate
					tmp1 = rowtakenCol.getCell(cell.getColumnIndex());
					if (tmp1 == null) {
						alertMsg = alertMsg+"\n 1 Yr TC Rate is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 1) {
						alertMsg = alertMsg+"\n 1 Yr TC Rate is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 0) {
						dtlTmp.setYr1TcRate((Double.parseDouble((String.valueOf(tmp1.getNumericCellValue())))));
					} else {
						alertMsg = alertMsg+"\n 1 Yr TC Rate Format is Wrong. Excel file cannot be uploaded.";
					}

					rowtakenCol =  sheet.getRow(29);
					// //Operating Cost
					tmp1 = rowtakenCol.getCell(cell.getColumnIndex());
					if (tmp1 == null) {
						alertMsg = alertMsg+"\n Operating Cost is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 1) {
						alertMsg = alertMsg+"\n Operating Cost is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 0) {
						dtlTmp.setOperatingCosts((Double.parseDouble((String.valueOf(tmp1.getNumericCellValue())))));
					} else {
						alertMsg = alertMsg+"\n Operating Cost Format is Wrong. Excel file cannot be uploaded.";
					}

					annualDtl.add(dtlTmp);

					dtlTmp = new VslFinDtlBean();
					rowtakenCol =  sheet.getRow(32);
					// ///Age
					dtlTmp.setAnnYear( getDoubleValue(cell.getNumericCellValue()+"" ) );
					tmp1 = rowtakenCol.getCell(cell.getColumnIndex());
					if (tmp1 == null) {
						alertMsg = alertMsg+"\n Age is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 1) {
						if(getDoubleValue(tmp1.getStringCellValue().trim()).equals("-")){
							dtlTmp.setAge(0);
						}else{
							dtlTmp.setAge(Integer.parseInt(getDoubleValue(tmp1.getStringCellValue().trim())));	
						}
					} else if (tmp1.getCellType() == 0) {
						dtlTmp.setAge((Integer.parseInt(getDoubleValue(String.valueOf(tmp1.getNumericCellValue())))));
					} else {
						alertMsg = alertMsg+"\n Age Format is Wrong. Excel file cannot be uploaded.";
					}

					rowtakenCol =  sheet.getRow(33);
					tmp1 = rowtakenCol.getCell(cell.getColumnIndex());
					if (tmp1 == null) {
						alertMsg = alertMsg+"\n Fair Market Value is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 1) {
						if(getDoubleValue(tmp1.getStringCellValue().trim()).equals("-")){
							dtlTmp.setFairMrktValue(0);
						}else{
							dtlTmp.setFairMrktValue(Integer.parseInt(getDoubleValue(tmp1.getStringCellValue().trim())));	
						}
					} else if (tmp1.getCellType() == 0) {
						dtlTmp.setFairMrktValue((Double.parseDouble((String.valueOf(tmp1.getNumericCellValue())))));
					} else {
						alertMsg = alertMsg+"\n Fair Market Value Format is Wrong. Excel file cannot be uploaded.";
					}

					rowtakenCol =  sheet.getRow(34);
					// ///Fair Market Value
					tmp1 = rowtakenCol.getCell(cell.getColumnIndex());
					if (tmp1 == null) {
						alertMsg = alertMsg+"\n 1 Yr TC Rate is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 1) {
						if(getDoubleValue(tmp1.getStringCellValue().trim()).equals("-")){
							dtlTmp.setYr1TcRate(0);
						}else{
							dtlTmp.setYr1TcRate(Integer.parseInt(getDoubleValue(tmp1.getStringCellValue().trim())));	
						}
					} else if (tmp1.getCellType() == 0) {
						dtlTmp.setYr1TcRate((Double.parseDouble((String.valueOf(tmp1.getNumericCellValue())))));
					} else {
						alertMsg = alertMsg+"\n 1 Yr TC Rate Format is Wrong. Excel file cannot be uploaded.";
					}

					rowtakenCol =  sheet.getRow(35);
					// ///Operating Costs
					tmp1 = rowtakenCol.getCell(cell.getColumnIndex());
					if (tmp1 == null) {
						alertMsg = alertMsg+"\n Operating Cost is empty. Excel file cannot be uploaded.";
					} else if (tmp1.getCellType() == 1) {
						if(getDoubleValue(tmp1.getStringCellValue().trim()).equals("-")){
							dtlTmp.setOperatingCosts(0);
						}else{
							dtlTmp.setOperatingCosts(Integer.parseInt(getDoubleValue(tmp1.getStringCellValue().trim())));	
						}
					} else if (tmp1.getCellType() == 0) {
						dtlTmp.setOperatingCosts((Double.parseDouble((String.valueOf(tmp1.getNumericCellValue())))));
					} else {
						alertMsg = alertMsg+"\n Operating Cost Format is Wrong. Excel file cannot be uploaded.";
					}
					projectDtl.add(dtlTmp);
				}
			}

			if (alertMsg != null && alertMsg.isEmpty()) {
				rsBean.setQtrlyDtl(qtrlyDtl);
				rsBean.setAnnualDtl(annualDtl);
				rsBean.setPrjctDtl(projectDtl);
				rsBean.setHdrBean(hdr);
				rsBean = UploadReportDAO.insertData(rsBean);
				
				DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String filepath = ConfigurationProps.uploadPath+ "vslFin";
				String path = filepath +"/" + FILE_DATE_FORMAT.format(new Date())+"_"+userDetails.getUserId()+ "_" + file.getOriginalFilename();

				File checkfile = new File(filepath);
				if (!checkfile.exists()){
					checkfile.mkdir();					
				}

				File convFile = new File(path);
				FileOutputStream fos = new FileOutputStream(convFile);
				fos.write(file.getBytes());
				fos.close();
			} else {
				rsBean.setMessage(alertMsg);
				rsBean.setSuccess(false);
			}

		} catch (Exception e) {
			rsBean.setSuccess(false);
			e.printStackTrace();
			String error[] = String.valueOf(ExceptionUtils.getRootCauseMessage(e)).split(":");
			alertMsg = error[0] + "-" + error[1];
		}
		return rsBean;

	}

	public String checkNullValue(String value) {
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

	public int checkNullInteger(String value) {

		int t = 0;
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			} else {
				t = Integer.parseInt(value);
			}
		} catch (Exception e) {
			return t;
		}

		return t;
	}

	public double checkNullDouble(String value) {
		double t = 0;
		try {
			if (value.trim() == null || value.trim().equalsIgnoreCase("null")) {
				value = "";
			} else {
				t = Double.parseDouble(value);
			}
		} catch (Exception e) {
			return t;
		}
		return t;
	}

	public String getDoubleValue(String text) {
		String decimalPlaces = "";
		try {
			int integerPlaces = text.indexOf('.');
			if (integerPlaces != -1) {
				decimalPlaces = text.substring(0, integerPlaces);
			} else {
				decimalPlaces = text;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return decimalPlaces;
	}

	@Override
	public VslFinResultBean delete(String uId) {
		return UploadReportDAO.delete(uId);
	}

	@Override
	public VslFinResultBean edit(String uId) {
		return UploadReportDAO.edit(uId);
	}

}
