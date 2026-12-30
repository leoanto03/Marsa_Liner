package com.feedertech.operations.opsreports.CompetitorPerformance;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.CommonExcelUtils;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Transactional
@Service
public class CompetitorPerformanceServiceImpl implements CompetitorPerformanceService {

	@Autowired
	CompetitorPerformanceDAO objCompetitorPerformanceDao;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public List<CompetitorPerformanceBean> getCompetitorPerformanceList(int limit, int offset) throws Exception {
		return objCompetitorPerformanceDao.getCompetitorPerformanceList(limit, offset);
	}

	@Override
	public CompetitorPerformanceBean getDetails(String mmrId) {

		return objCompetitorPerformanceDao.getDetails(mmrId);
	}

	@Override
	public void delete(String mmrId) {
		objCompetitorPerformanceDao.delete(mmrId);

	}

	@Override
	public void bulkDelete(CompetitorPerformanceBean objCompetitorPerformanceBean) {
		objCompetitorPerformanceDao.bulkDelete(objCompetitorPerformanceBean);

	}

	@Override
	public CompetitorPerformanceResultBean getPort() {
		return objCompetitorPerformanceDao.getPort();
	}

	@Override
	public String uploadFile(MultipartFile file, String month, String year, String pol, String pod) {

		ArrayList bookingList = new ArrayList();
		String alertMsg = null;
		String quantityAlert = null;
		CompetitorPerformanceBean objBean = new CompetitorPerformanceBean();
		boolean check = true;
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();

			org.apache.poi.ss.usermodel.Workbook wb_xssf; // Declare XSSF
			org.apache.poi.ss.usermodel.Workbook wb_hssf; // Declare HSSF
															// WorkBook
			Sheet sheet = null; // sheet can be used as common for XSSF and HSSF
								// WorkBook

			String fileName = file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			// sheet can be used as common for XSSF and HSSF WorkBook

			if (fileName.endsWith("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				// System.out.println("Number Of Sheets" +
				// wb_xssf.getNumberOfSheets());
				// System.out.println("xlsx=" + wb_xssf.getSheetName(0));
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);
				// System.out.println("xls=" + wb_hssf.getSheetName(0));
				sheet = wb_hssf.getSheetAt(0);
			}

			Row titleRow = sheet.getRow(0);
			Cell title = titleRow.getCell((short) 0);

			objBean.setPol(pol);
			objBean.setPod(pod);
			objBean.setMmrMonth(month);
			objBean.setMmrYear(year);
			if (title.getCellType() == 1) {
				objBean.setTitle(title.getStringCellValue());
			}
			int slotCount = 0;
			int slotIndex = 0;
			int j = 2;
			int c = 2;
			String ColName = "";

			while (!ColName.equalsIgnoreCase("TOTAL")) {

				Row rowHead = sheet.getRow(j);
				Cell slot = rowHead.getCell((short) c);
				ColName = slot.getStringCellValue();

				slotCount++;
				c += 3;
			}
			c = 2;
			ColName = "";
			String[] slotArray = new String[slotCount];

			while (!ColName.equalsIgnoreCase("TOTAL")) {

				Row rowHead = sheet.getRow(j);
				Cell slot = rowHead.getCell((short) c);
				ColName = slot.getStringCellValue();
				slotArray[slotIndex] = ColName;
				slotIndex++;
				c += 3;
			}
			String filePath = objBean.getTitle() + "_" + objBean.getPol()+"_" + objBean.getPod();
			if (check) {
				boolean flag = true;
				int i = 4;

				loop1: while (flag) {

					CompetitorPerformanceBean objPerform = new CompetitorPerformanceBean();
					Row rowNext = sheet.getRow(i);

					if (rowNext == null) {
						flag = false;

					} else {
						Cell mlos = rowNext.getCell((short) 1);

						if (mlos == null) {

							objPerform.setMlo("NIL");

							quantityAlert = " MLO CELL Should Not be Empty . " + "Excel file cannot be uploaded.";

							break loop1;

						} else if (mlos.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							objPerform.setMlo(mlos.getStringCellValue());

						} else if (mlos.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							System.out.println("--");
							quantityAlert = " MLO CELL Format Should be String . " + "Excel file cannot be uploaded.";
							break loop1;
						}
						ArrayList dtlList = new ArrayList();

						int cellIndex = 2;

						for (int k = 0; k < slotCount; k++) {

							// SlotMMR mmrBean = new SlotMMR();
							CompetitorPerformanceBean mmrBean = new CompetitorPerformanceBean();
							mmrBean.setSlot(slotArray[k]);

							Cell Ety = rowNext.getCell((short) cellIndex++);

							if (Ety == null) {

								mmrBean.setEtyCumulative(0);
								// break loop1;

							} else if (Ety.getCellType() == 0) { // CELL TYPES
																	// IS A NUM
								mmrBean.setEtyCumulative((int) Ety.getNumericCellValue());

							} else if (Ety.getCellType() == Cell.CELL_TYPE_FORMULA) {

								switch (Ety.getCachedFormulaResultType()) {
								case Cell.CELL_TYPE_NUMERIC:
									mmrBean.setEtyCumulative((int) Ety.getNumericCellValue());
									break;

								}
							} else if (Ety.getCellType() == 1) { // CELL TYPE IS
																	// STRING

								quantityAlert = " ETY CELL Format Should be Numeric . " + "Excel file cannot be uploaded.";
								break loop1;
							}

							Cell Ldn = rowNext.getCell((short) cellIndex++);

							if (Ldn == null) {

								mmrBean.setLdnCumulative(0);
								// break loop1;

							} else if (Ldn.getCellType() == 0) { // CELL TYPES
																	// IS A NUM

								mmrBean.setLdnCumulative((int) Ldn.getNumericCellValue());

							} else if (Ldn.getCellType() == Cell.CELL_TYPE_FORMULA) {
								System.out.println("Formula is " + Ldn.getCellFormula());
								switch (Ldn.getCachedFormulaResultType()) {
								case Cell.CELL_TYPE_NUMERIC:
									mmrBean.setLdnCumulative((int) Ldn.getNumericCellValue());
									break;

								}
							} else if (Ldn.getCellType() == 1) { // CELL TYPE IS
																	// STRING

								quantityAlert = " LDN CELL Format Should be Numeric . " + "Excel file cannot be uploaded.";
								break loop1;
							}

							Cell totalSlot = rowNext.getCell((short) cellIndex++);

							if (totalSlot == null) {

								mmrBean.setTotal(0);
								// break loop1;

							} else if (totalSlot.getCellType() == 0) {

								mmrBean.setTotal((int) totalSlot.getNumericCellValue());

							} else if (totalSlot.getCellType() == Cell.CELL_TYPE_FORMULA) {

								switch (totalSlot.getCachedFormulaResultType()) {
								case Cell.CELL_TYPE_NUMERIC:
									mmrBean.setTotal((int) totalSlot.getNumericCellValue());
									break;

								}
							} else if (totalSlot.getCellType() == 1) {
								// CELL TYPE IS STRING

								quantityAlert = " Total CELL Format Should be Numeric . " + "Excel file cannot be uploaded.";
								break loop1;
							}

							System.out.println("MLO= " + objPerform.getMlo() + " Slot= " + mmrBean.getSlot() + " Ety= " + mmrBean.getEtyCumulative()
									+ " Ldn= " + mmrBean.getLdnCumulative() + " Tot= " + mmrBean.getTotal());

							mmrBean.setMlo(objPerform.getMlo());

							dtlList.add(mmrBean);

						}
						objPerform.setSlotMMRList(dtlList);

						bookingList.add(objPerform);

					}
					i++;

				}
			}

			if (quantityAlert == null) {
				fileWrite(file, filePath, fileExtn);
				alertMsg = objCompetitorPerformanceDao.uploadFile(objBean, bookingList, userId);

				if (alertMsg.equalsIgnoreCase("Excel file uploaded successfully")) {

				} else {

					alertMsg = quantityAlert;

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alertMsg;

	}

	@Override
	public String uploadFileFormat1(MultipartFile file, String month, String year, String pol, String pod) {

		ArrayList bookingList = new ArrayList();
		String alertMsg = null;
		String quantityAlert = null;
		CompetitorPerformanceBean objBean = new CompetitorPerformanceBean();
		boolean check = true;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String fileName = file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			// sheet can be used as common for XSSF and HSSF WorkBook
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			// Declare XSSF WorkBook
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			// Declare HSSF WorkBook
			Sheet sheet = null;
			// sheet can be used as common for XSSF and HSSF WorkBook
			if (fileName.endsWith("xlsx") || fileName.endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				System.out.println("Number Of Sheets" + wb_xssf.getNumberOfSheets());
				System.out.println("xlsx=" + wb_xssf.getSheetName(0));
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls") || fileName.endsWith("XLS")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);
				System.out.println("xls=" + wb_hssf.getSheetName(0));
				sheet = wb_hssf.getSheetAt(0);
			}

			Row titleRow = sheet.getRow(0);
			Cell title = titleRow.getCell((short) 0);

			objBean.setPol(pol);
			objBean.setPod(pod);
			objBean.setMmrMonth(month);
			objBean.setMmrYear(year);
			if (title.getCellType() == 1) {
				objBean.setTitle(title.getStringCellValue());
			}
			int slotCount = 0;
			int slotIndex = 0;
			int j = 3;
			int c = 2;
			String ColName = "";

			while (!ColName.equalsIgnoreCase("TOTAL")) {

				Row rowHead = sheet.getRow(j);
				Cell slot = rowHead.getCell((short) c);
				ColName = slot.getStringCellValue();

				slotCount++;
				c++;
			}
			c = 2;
			ColName = "";
			String[] slotArray = new String[slotCount];

			while (!ColName.equalsIgnoreCase("TOTAL")) {

				Row rowHead = sheet.getRow(j);
				Cell slot = rowHead.getCell((short) c);
				ColName = slot.getStringCellValue();
				slotArray[slotIndex] = ColName;
				slotIndex++;
				c++;
			}

			String filePath = objBean.getTitle() + "_" + objBean.getPol()+"_" + objBean.getPod();
			if (check) {
				boolean flag = true;
				int i = 5;

				loop1: while (flag) {

					CompetitorPerformanceBean objPerform = new CompetitorPerformanceBean();

					Row rowNext = sheet.getRow(i);

					if (rowNext == null || rowNext.getCell((short) 1).getCellType()==3 ) {
						flag = false;

					} else {

						// MLO

						Cell mlo = rowNext.getCell((short) 1);

						if (mlo == null) {

							objPerform.setMlo("NIL");
							quantityAlert = " MLO CELL Should Not be Empty . " + "Excel file cannot be uploaded.";
							break loop1;

						} else if (mlo.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							objPerform.setMlo(mlo.getStringCellValue());

						} else if (mlo.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							System.out.println("--");
							quantityAlert = " MLO CELL Format Should be String . " + "Excel file cannot be uploaded.";
							break loop1;
						}

						ArrayList dtlList = new ArrayList();

						int cellIndex = 2;

						for (int k = 0; k < slotCount; k++) {

							CompetitorPerformanceBean mmrBean = new CompetitorPerformanceBean();
							mmrBean.setSlot(slotArray[k]);
							mmrBean.setEtyCumulative(0);
							mmrBean.setLdnCumulative(0);

							Cell totalSlot = rowNext.getCell((short) cellIndex++);

							if (totalSlot == null) {

								mmrBean.setTotal(0);
								// break loop1;

							} else if (totalSlot.getCellType() == 0) {
								// CELL TYPES IS A NUM

								mmrBean.setTotal((int) totalSlot.getNumericCellValue());

							} else if (totalSlot.getCellType() == Cell.CELL_TYPE_FORMULA) {
								switch (totalSlot.getCachedFormulaResultType()) {
								case Cell.CELL_TYPE_NUMERIC:
									mmrBean.setTotal((int) totalSlot.getNumericCellValue());
									break;
								}
							} else if (totalSlot.getCellType() == 1) {
								// CELL TYPE IS STRING
								quantityAlert = " Teus CELL Format Should be Numeric . " + "Excel file cannot be uploaded.";
								break loop1;
							}

							System.out.println("MLO= " + objPerform.getMlo() + " Slot= " + mmrBean.getSlot() + " Ety= " + mmrBean.getEtyCumulative()
									+ " Ldn= " + mmrBean.getLdnCumulative() + " Tot= " + mmrBean.getTotal());

							mmrBean.setMlo(objPerform.getMlo());

							dtlList.add(mmrBean);

						}
						objPerform.setSlotMMRList(dtlList);

						bookingList.add(objPerform);

					}
					i++;

				}
			}

			if (quantityAlert == null) {
//				fileWrite(file, filePath, fileExtn);
				alertMsg = objCompetitorPerformanceDao.uploadFileFormat1(objBean, bookingList, userId);

				if (alertMsg.equalsIgnoreCase("Excel file uploaded successfully")) {

				}
			} else {

				alertMsg = quantityAlert;

			}
		} catch (Exception e) {

			e.printStackTrace();
		}

		return alertMsg;
	}

	@Override
	public String uploadFileFormat2(MultipartFile file, String month, String year, String pol, String pod) {

		String alertMsg = null;
		CompetitorPerformanceBean objBean = new CompetitorPerformanceBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String fileName = file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			Sheet sheet = null;

			if (fileName.endsWith("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls")) {
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);
				sheet = wb_hssf.getSheetAt(0);
			}

			Row titleRow = sheet.getRow(0);
			Cell title = titleRow.getCell((short) 0);

			objBean.setPol(pol);
			objBean.setPod(pod);
			objBean.setMmrMonth(month);
			objBean.setMmrYear(year);
			if (title.getCellType() == 1) {
				objBean.setTitle(title.getStringCellValue());
			}

			String filePath = objBean.getTitle() + "_" + objBean.getPol()+"_" + objBean.getPod();
			int j = 2;
			int c = 1;
			String colName = "";
			String rowName = "";
			int value;
			ArrayList heading = new ArrayList();
			ArrayList rowNum = new ArrayList();
			ArrayList data = new ArrayList();
			ArrayList total = new ArrayList();

			while (!colName.equalsIgnoreCase("SSF SHARE")) {
				Row rowHead = sheet.getRow(j);
				Cell slot = rowHead.getCell((short) c);
				colName = slot.getStringCellValue();
				c++;
				heading.add(colName);
			}

			j = 3;
			c = 0;
			while (!rowName.equalsIgnoreCase("MKT RATIO ETY/LDN")) {
				Row rowHead2 = sheet.getRow(j);
				Cell slot2 = rowHead2.getCell((short) c);
				rowName = slot2.getStringCellValue();
				j++;
				rowNum.add(rowName);
			}

			for (int i = 3; i <= rowNum.size(); i++) {
				data = new ArrayList();
				for (int k = 1; k <= heading.size(); k++) {
					Row rowHead3 = sheet.getRow(i);
					Cell slot3 = rowHead3.getCell((short) k);
					value = (int) slot3.getNumericCellValue();
					Integer intObj = new Integer(value);
					data.add(intObj);

				}
				total.add(data);
			}
			fileWrite(file, filePath, fileExtn);
			alertMsg = objCompetitorPerformanceDao.uploadFileFormat2(total, rowNum, heading, objBean, userId);

		} catch (Exception e) {
			e.printStackTrace();
		}

		return alertMsg;
	}

	@Override
	public String uploadFileFormat3(MultipartFile file, String month, String year, String pol, String pod) {
		String alertMsg = null;
		CompetitorPerformanceBean objBean = new CompetitorPerformanceBean();
		boolean check = true;
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String fileName = file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			Sheet sheet = null;

			if (fileName.endsWith("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls")) {
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);
				sheet = wb_hssf.getSheetAt(0);
			}

			Row titleRow = sheet.getRow(0);
			Cell title = titleRow.getCell((short) 0);

			objBean.setPol(pol);
			objBean.setPod(pod);
			objBean.setMmrMonth(month);
			objBean.setMmrYear(year);
			if (title.getCellType() == 1) {
				objBean.setTitle(title.getStringCellValue());
			}

			String filePath = objBean.getTitle() + "_" + objBean.getPol()+"_" + objBean.getPod();
			int j = 2;
			int c = 3;
			String colName = "";
			String rowName = "";
			double value;
			ArrayList heading = new ArrayList();

			ArrayList dataList = new ArrayList();

			ArrayList rowNum = new ArrayList();
			ArrayList data = new ArrayList();
			ArrayList total = new ArrayList();
			int noOfColumn = 0;

			j = 3;
			// c = 0;
			loop: while (true) {
				Row rowHead2 = sheet.getRow(j);
				if (rowHead2 != null) {
					CompetitorPerformanceBean objBean1 = new CompetitorPerformanceBean();

					Cell voyage = rowHead2.getCell((short) 0);
					Cell sailDate = rowHead2.getCell((short) 1);
					Cell mlo = rowHead2.getCell((short) 2);
					Cell teus = rowHead2.getCell((short) 3);

					objBean1.setVoyage(voyage.getStringCellValue().toString());
					objBean1.setYear1(sailDate.getDateCellValue().toString());
					objBean1.setMlo(mlo.getStringCellValue().toString());
					objBean1.setTwentys((int) teus.getNumericCellValue());

					dataList.add(objBean1);

					j++;
				} else {
					break loop;
				}
			}

			objBean.setRowList(dataList);
			fileWrite(file, filePath, fileExtn);
			alertMsg = objCompetitorPerformanceDao.uploadFileFormat3(total, rowNum, heading, objBean, userId);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alertMsg;

	}

	@Override
	public String uploadFileFormat4(MultipartFile file, String month, String year, String pol, String pod) {

		String alertMsg = null;
		CompetitorPerformanceBean objBean = new CompetitorPerformanceBean();
		try {
			boolean check = true;
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String fileName = file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			Sheet sheet = null;

			if (fileName.endsWith("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls")) {
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);
				sheet = wb_hssf.getSheetAt(0);
			}

			Row titleRow = sheet.getRow(4);
			Cell title = titleRow.getCell((short) 0);

			objBean.setPol(pol);
			objBean.setPod(pod);
			objBean.setMmrMonth(month);
			objBean.setMmrYear(year);
			if (title.getCellType() == 1) {
				objBean.setTitle("COASTAL - " + title.getStringCellValue());
			}

			String filePath = objBean.getTitle() + "_" + objBean.getPol()+"_" + objBean.getPod();
			int j = 0;
			int c = 2;
			String colName = "";
			String rowName = "";
			int value;
			int slotCount = 0;
			int slotIndex = 0;
			String quantityAlert = null;
			String[] slotArray = new String[slotCount];
			ArrayList heading = new ArrayList();
			ArrayList rowNum = new ArrayList();

			while (!colName.equalsIgnoreCase("TOTAL")) {
				Row rowHead = sheet.getRow(j);
				Cell slot = rowHead.getCell((short) c);
				colName = slot.getStringCellValue();
				c++;
				if (!"".equalsIgnoreCase(checkNullString(colName).trim())) {
					heading.add(colName);
				}
			}

			j = 4;
			c = 1;
			/*
			 * while (!rowName.equalsIgnoreCase("TOTAL")) { Row rowHead2 =
			 * sheet.getRow(j); Cell slot2 = rowHead2.getCell((short) c);
			 * rowName = slot2.getStringCellValue(); j++; rowNum.add(rowName); }
			 */

			ArrayList bookingList = new ArrayList();

			int finalvalue = 3 + rowNum.size();
			// int finalvalue = 3 + rowNum.size() - 1;
			if (check) {
				boolean flag = true;
				int i = 4;

				// loop1: for (int i = 4; i <= finalvalue; i++) {
				loop1: while (flag) {

					ArrayList dtlList = new ArrayList();
					CompetitorPerformanceBean objPerform = new CompetitorPerformanceBean();

					Row rowNext = sheet.getRow(i);

					if (rowNext == null) {
						flag = false;

					} else {

						// MLO

						Cell mlo = rowNext.getCell((short) 1);

						if (mlo == null || mlo.getCellType() == 3) {

							objPerform.setMlo("NIL");
							quantityAlert = " MLO CELL Should Not be Empty . " + "Excel file cannot be uploaded.";
							break loop1;

						} else if (mlo.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							objPerform.setMlo(mlo.getStringCellValue());

						} else if (mlo.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							System.out.println("--");
							quantityAlert = " MLO CELL Format Should be String . " + "Excel file cannot be uploaded.";
							break loop1;
						}

						int cellIndex = 2;

						for (int k = 0; k < heading.size(); k++) {

							CompetitorPerformanceBean mmrBean = new CompetitorPerformanceBean();
							mmrBean.setSlot(heading.get(k).toString());

							Cell LdnCumulative = rowNext.getCell((short) cellIndex++);

							if (LdnCumulative == null || LdnCumulative.getCellType() == 3) {

								mmrBean.setLdnCumulative(0);
								// break loop1;

							} else if (LdnCumulative.getCellType() == 0) {

								mmrBean.setLdnCumulative((int) LdnCumulative.getNumericCellValue());

							} else if (LdnCumulative.getCellType() == Cell.CELL_TYPE_FORMULA) {
								switch (LdnCumulative.getCachedFormulaResultType()) {
								case Cell.CELL_TYPE_NUMERIC:
									mmrBean.setLdnCumulative((int) LdnCumulative.getNumericCellValue());
									break;
								}
							} else if (LdnCumulative.getCellType() == 1) {
								// CELL TYPE IS STRING
								quantityAlert = " Laden CELL Format Should be Numeric . " + "Excel file cannot be uploaded.";
								break loop1;
							}

							Cell EtyCumulative = rowNext.getCell((short) cellIndex++);

							if (EtyCumulative == null || EtyCumulative.getCellType() == 3) {

								mmrBean.setEtyCumulative(0);
								// break loop1;

							} else if (EtyCumulative.getCellType() == 0) {

								mmrBean.setEtyCumulative((int) EtyCumulative.getNumericCellValue());

							} else if (LdnCumulative.getCellType() == Cell.CELL_TYPE_FORMULA) {
								switch (LdnCumulative.getCachedFormulaResultType()) {
								case Cell.CELL_TYPE_NUMERIC:
									mmrBean.setEtyCumulative((int) EtyCumulative.getNumericCellValue());
									break;
								}
							} else if (EtyCumulative.getCellType() == 1) {
								// CELL TYPE IS STRING
								quantityAlert = " EMPTY CELL Format Should be Numeric . " + "Excel file cannot be uploaded.";
								break loop1;
							}

							System.out.println("MLO= " + objPerform.getMlo() + " Slot= " + mmrBean.getSlot() + " Ety= " + mmrBean.getEtyCumulative()
									+ " Ldn= " + mmrBean.getLdnCumulative() + " Tot= " + mmrBean.getTotal());

							mmrBean.setMlo(objPerform.getMlo());

							dtlList.add(mmrBean);

						}
						objPerform.setSlotMMRList(dtlList);

						bookingList.add(objPerform);
						objBean.setRowList(bookingList);
					}
					i++;

				}
			}

			if (quantityAlert == null) {
				fileWrite(file, filePath, fileExtn);
				alertMsg = objCompetitorPerformanceDao.uploadFileFormat4(objBean, bookingList, heading, userId);

				if (alertMsg.equalsIgnoreCase("Excel file uploaded successfully")) {

				}
			} else {

				alertMsg = quantityAlert;

			}
		} catch (Exception e) {

			e.printStackTrace();
		}

		return alertMsg;
	}
	
	 
	
	public String getMonthNumber(String month) {

		String monthNumber = "0";

        if (month == null) {
            return monthNumber;
        }

        switch (month.toUpperCase()) {
            case "JAN":
                monthNumber = "1";
                break;
            case "FEB":
                monthNumber = "2";
                break;
            case "MAR":
                monthNumber = "3";
                break;
            case "APR":
                monthNumber = "4";
                break;
            case "MAY":
                monthNumber = "5";
                break;
            case "JUN":
                monthNumber = "6";
                break;
            case "JUL":
                monthNumber = "7";
                break;
            case "AUG":
                monthNumber = "8";
                break;
            case "SEP":
                monthNumber = "9";
                break;
            case "OCT":
                monthNumber = "10";
                break;
            case "NOV":
                monthNumber = "11";
                break;
            case "DEC":
                monthNumber = "12";
                break;
            default: 
                monthNumber = "0";
                break;
        }

        return monthNumber;
    }
	 
	
	@Override
	public String uploadFileFormat5(MultipartFile file,   String year, String pol, String pod) {
		String alertMsg = null;
		try {

			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String fileName = file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			Sheet sheet = null;

			if (fileName.endsWith("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls")) {
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);
				sheet = wb_hssf.getSheetAt(0);
			}

			Row titleRow = sheet.getRow(0);
			Cell title = titleRow.getCell((short) 0);
			String filePath="";
			int j = 1;
			ArrayList dataList = new ArrayList();
			CompetitorPerformanceBean objBean   = new  CompetitorPerformanceBean();
			loop: while (true) {
				objBean   = new  CompetitorPerformanceBean();
				Row rowHead2 = sheet.getRow(j);
				if (rowHead2 != null) {
					

					Cell voyage = rowHead2.getCell((short) 0);
					Cell sailDate = rowHead2.getCell((short) 1);
					Cell mlo = rowHead2.getCell((short) 2);
					Cell teus = rowHead2.getCell((short) 3);
					Cell slot = rowHead2.getCell((short) 4);
					
					objBean.setSeparateReport("YES");
					objBean.setTitle("JAL - KHI & JUBAIL - JAL");
					
					objBean.setPol(pol);
					objBean.setPod(pod);
					System.out.println("::::" +getMonthNumber(sailDate.getDateCellValue().toString().substring(4,7)) +" / "+sailDate.getDateCellValue().toString().substring(4,7));

					  filePath = objBean.getTitle();
					 
					objBean.setMmrMonth( getMonthNumber(sailDate.getDateCellValue().toString().substring(4,7) ));
					objBean.setMmrYear(year);

					objBean.setVoyage(voyage.getStringCellValue().toString());
					objBean.setYear1(sailDate.getDateCellValue().toString());
					objBean.setMlo(mlo.getStringCellValue().toString());
					objBean.setTwentys((int) teus.getNumericCellValue());
					objBean.setSlot(slot.getStringCellValue().toString());

					dataList.add(objBean);

					j++;
				} else {
					break loop;
				}
			}

			objBean.setRowList(dataList);
			fileWrite(file, filePath, fileExtn);
			alertMsg = objCompetitorPerformanceDao.uploadFileFormat5(  objBean, userId);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return alertMsg;

	}
	
	@Override
	public String uploadFileFormat6(MultipartFile file, String month, String year, String pol, String pod) {

		ArrayList bookingList = new ArrayList();
		String alertMsg = null;
		String quantityAlert = null;
		CompetitorPerformanceBean objBean = new CompetitorPerformanceBean();
		boolean check = true;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String fileName = file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			// sheet can be used as common for XSSF and HSSF WorkBook
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			// Declare XSSF WorkBook
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			// Declare HSSF WorkBook
			Sheet sheet = null;
			// sheet can be used as common for XSSF and HSSF WorkBook
			if (fileName.endsWith("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				System.out.println("Number Of Sheets" + wb_xssf.getNumberOfSheets());
				System.out.println("xlsx=" + wb_xssf.getSheetName(0));
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);
				System.out.println("xls=" + wb_hssf.getSheetName(0));
				sheet = wb_hssf.getSheetAt(0);
			}

			Row titleRow = sheet.getRow(0);
			Cell title = titleRow.getCell((short) 0);

			objBean.setPol(pol);
			objBean.setPod(pod);
			objBean.setMmrMonth(month);
			objBean.setMmrYear(year);
			objBean.setSeparateReport("YES");
				objBean.setTitle("KHI - JAL & JUBAL - JAL");
			int slotCount = 0;
			int slotIndex = 0;
			int j = 0;
			int c = 3;
			String ColName = "";

			while (!ColName.equalsIgnoreCase("TOTAL")) {

				Row rowHead = sheet.getRow(j);
				Cell slot = rowHead.getCell((short) c);
				ColName = slot.getStringCellValue();

				slotCount++;
				c++;
			}
			c = 3;
			ColName = "";
			String[] slotArray = new String[slotCount];

			while (!ColName.equalsIgnoreCase("TOTAL")) {

				Row rowHead = sheet.getRow(j);
				Cell slot = rowHead.getCell((short) c);
				ColName = slot.getStringCellValue();
				slotArray[slotIndex] = ColName;
				slotIndex++;
				c++;
			}

			String filePath = objBean.getTitle() + "_" + objBean.getPol()+"_" + objBean.getPod();
			if (check) {
				boolean flag = true;
				int i = 1;

				loop1: while (flag) {

					CompetitorPerformanceBean objPerform = new CompetitorPerformanceBean();

					Row rowNext = sheet.getRow(i);

					if (rowNext == null) {
						flag = false;

					} else {
						
						Cell voyage = rowNext.getCell((short) 0);
						Cell sailDate = rowNext.getCell((short) 1);
						Cell mlo = rowNext.getCell((short) 2);
 
						objPerform.setVoyage(voyage.getStringCellValue().toString());
						objPerform.setYear1(sailDate.getDateCellValue().toString());
						objPerform.setMlo(mlo.getStringCellValue().toString());
						
						
						String dateStr = sailDate.getDateCellValue().toString();
						DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy");
						Date date = formatter.parse(dateStr);
						System.out.println(date);        

						Calendar cal = Calendar.getInstance();
						cal.setTime(date);
						String formatedDate = cal.get(Calendar.DATE) + "/" + (cal.get(Calendar.MONTH) + 1) + "/" +         cal.get(Calendar.YEAR);
						System.out.println("formatedDate : " + formatedDate);    

						ArrayList dtlList = new ArrayList();

						int cellIndex = 3;

						for (int k = 0; k < slotCount; k++) {

							CompetitorPerformanceBean mmrBean = new CompetitorPerformanceBean();
							mmrBean.setSlot(slotArray[k]);
							mmrBean.setEtyCumulative(0);
							mmrBean.setLdnCumulative(0);
							mmrBean.setYear1(formatedDate);
							mmrBean.setVoyage(voyage.getStringCellValue().toString());

							Cell totalSlot = rowNext.getCell((short) cellIndex++);

							if (totalSlot == null) {

								mmrBean.setTotal(0);
								// break loop1;

							} else if (totalSlot.getCellType() == 0) {
								// CELL TYPES IS A NUM

								mmrBean.setTotal((int) totalSlot.getNumericCellValue());

							} else if (totalSlot.getCellType() == Cell.CELL_TYPE_FORMULA) {
								switch (totalSlot.getCachedFormulaResultType()) {
								case Cell.CELL_TYPE_NUMERIC:
									mmrBean.setTotal((int) totalSlot.getNumericCellValue());
									break;
								}
							} else if (totalSlot.getCellType() == 1) {
								// CELL TYPE IS STRING
								quantityAlert = " Teus CELL Format Should be Numeric . " + "Excel file cannot be uploaded.";
								break loop1;
							}

							System.out.println("MLO= " + objPerform.getMlo() + " Slot= " + mmrBean.getSlot() + " Ety= " + mmrBean.getEtyCumulative()
									+ " Ldn= " + mmrBean.getLdnCumulative() + " Tot= " + mmrBean.getTotal());

							mmrBean.setMlo(objPerform.getMlo());

							dtlList.add(mmrBean);

						}
						objPerform.setSlotMMRList(dtlList);

						bookingList.add(objPerform);

					}
					i++;

				}
			}

			if (quantityAlert == null) {
				 fileWrite(file, filePath, fileExtn);
				alertMsg = objCompetitorPerformanceDao.uploadFileFormat6(objBean, bookingList, userId);

				if (alertMsg.equalsIgnoreCase("Excel file uploaded successfully")) {

				}
			} else {

				alertMsg = quantityAlert;

			}
		} catch (Exception e) {

			e.printStackTrace();
		}

		return alertMsg;
	}
	
	@Override
	public String cmnRptUpload(MultipartFile file, String month, String year, String pol, String pod) {

		ArrayList bookingList = new ArrayList();
		String alertMsg = null;
		String quantityAlert = null;
		CompetitorPerformanceBean objBean = new CompetitorPerformanceBean();
		boolean check = true;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String fileName = file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			// sheet can be used as common for XSSF and HSSF WorkBook
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			// Declare XSSF WorkBook
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			// Declare HSSF WorkBook
			Sheet sheet = null;
			// sheet can be used as common for XSSF and HSSF WorkBook
			if (fileName.endsWith("xlsx")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				System.out.println("Number Of Sheets" + wb_xssf.getNumberOfSheets());
				System.out.println("xlsx=" + wb_xssf.getSheetName(0));
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);
				System.out.println("xls=" + wb_hssf.getSheetName(0));
				sheet = wb_hssf.getSheetAt(0);
			}
			Row titleRow = sheet.getRow(0);
			Cell title = titleRow.getCell((short) 0);
			objBean.setPol(pol);
			objBean.setPod(pod);
			objBean.setMmrMonth(month);
			objBean.setMmrYear(year);
			objBean.setSeparateReport("YES");
				objBean.setTitle("Common New Report");
			int slotCount = 0;
			int slotIndex = 0;
			int j = 0;
			int c = 3;
			String ColName = "";
//			while (!ColName.equalsIgnoreCase("TOTAL")) {
//				Row rowHead = sheet.getRow(j);
//				Cell slot = rowHead.getCell((short) c);
//				ColName = slot.getStringCellValue();
//				slotCount++;
//				c++;
//			}
			c = 3;
			ColName = "";
			String[] slotArray = new String[slotCount];
//			while (!ColName.equalsIgnoreCase("TOTAL")) {
//				Row rowHead = sheet.getRow(j);
//				Cell slot = rowHead.getCell((short) c);
//				ColName = slot.getStringCellValue();
//				slotArray[slotIndex] = ColName;
//				slotIndex++;
//				c++;
//			}

			String filePath = objBean.getTitle() + "_" + objBean.getPol()+"_" + objBean.getPod();
			if (check) {
				boolean flag = true;
				int i = 2;
				loop1: while (flag) {
					CompetitorPerformanceBean objPerform = new CompetitorPerformanceBean();
					Row rowNext = sheet.getRow(i);
					if (rowNext == null) {
						flag = false;
					} else {
						Cell sector = rowNext.getCell((short) 0);
						if (sector == null) {
							objPerform.setMmrSector("NIL");
							quantityAlert = " Sector CELL Should Not be Empty . " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (sector.getCellType() == 1) { // CELL TYPES IS A
							objPerform.setMmrSector(sector.getStringCellValue());
						} else if (sector.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							System.out.println("--");
							quantityAlert = " Sector CELL Format Should be String . " + "Excel file cannot be uploaded.";
							break loop1;
						}
						
						Cell mlo = rowNext.getCell((short) 2);
						if (mlo == null) {
							objPerform.setMlo("NIL");
							quantityAlert = " MLO CELL Should Not be Empty . " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (mlo.getCellType() == 1) { // CELL TYPES IS A
							objPerform.setMlo(mlo.getStringCellValue());
						} else if (mlo.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							System.out.println("--");
							quantityAlert = " MLO CELL Format Should be String . " + "Excel file cannot be uploaded.";
							break loop1;
						}
						
						Cell polIso = rowNext.getCell((short) 3);
						if (polIso == null) {
							objPerform.setPol("NIL");
							quantityAlert = " POL CELL Should Not be Empty . " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (polIso.getCellType() == 1) { // CELL TYPES IS A
							objPerform.setPol(polIso.getStringCellValue());
						} else if (polIso.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							System.out.println("--");
							quantityAlert = " POL CELL Format Should be String . " + "Excel file cannot be uploaded.";
							break loop1;
						}
						
						Cell podIso = rowNext.getCell((short) 4);
						if (podIso == null) {
							objPerform.setPod("NIL");
							quantityAlert = " POD CELL Should Not be Empty . " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (podIso.getCellType() == 1) { // CELL TYPES IS A
							objPerform.setPod(podIso.getStringCellValue());
						} else if (podIso.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							System.out.println("--");
							quantityAlert = " POD CELL Format Should be String . " + "Excel file cannot be uploaded.";
							break loop1;
						}
						
						Cell fpod = rowNext.getCell((short) 5);
						if (fpod == null) {
							objPerform.setMmrFpod("NIL");
							quantityAlert = " FPOD CELL Should Not be Empty . " + "Excel file cannot be uploaded.";
							break loop1;
						} else if (fpod.getCellType() == 1) { // CELL TYPES IS A
							objPerform.setMmrFpod(fpod.getStringCellValue());
						} else if (fpod.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							System.out.println("--");
							quantityAlert = " FPOD CELL Format Should be String . " + "Excel file cannot be uploaded.";
							break loop1;
						}
						
						Cell month1 = rowNext.getCell((short) 6);
						if(!DateUtil.isCellDateFormatted(month1)){
							quantityAlert = " MONTH CELL Format Should be Date Format . " + "Excel file cannot be uploaded.";
							break loop1;
						}
							
						Cell ldnTeus = rowNext.getCell((short) 7);
						if(ldnTeus.getCellType() != 0){
							quantityAlert = " LADEN CELL Format Should be Numeric . " + "Excel file cannot be uploaded.";
							break loop1;
						}
						Cell mtyTeus = rowNext.getCell((short) 8);
						if(mtyTeus.getCellType() != 0){
							quantityAlert = " MTY CELL Format Should be Numeric . " + "Excel file cannot be uploaded.";
							break loop1;
						}
						Cell totTeus = rowNext.getCell((short) 9);
 
//						objPerform.setVoyage(voyage.getStringCellValue().toString());
//						objPerform.setYear1(sailDate.getDateCellValue().toString());
						Date dt = month1.getDateCellValue();
						Calendar cal = Calendar.getInstance();
						cal.setTime(dt);
						objPerform.setMmrMonth( (cal.get(Calendar.MONTH)+1)+"" );
						objPerform.setMmrYear(cal.get(Calendar.YEAR)+"");
//						String dateStr = sailDate.getDateCellValue().toString();
						DateFormat formatter = new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy");
//						Date date = formatter.parse(dateStr);
//						System.out.println(date);        

//						cal.setTime(date);
						String formatedDate = cal.get(Calendar.DATE) + "/" + (cal.get(Calendar.MONTH) + 1) + "/" +         cal.get(Calendar.YEAR);
						System.out.println("formatedDate : " + formatedDate);    

						ArrayList dtlList = new ArrayList();
						int cellIndex = 3;


							CompetitorPerformanceBean mmrBean = new CompetitorPerformanceBean();
							Cell slot = rowNext.getCell((short) 1);
							if (slot == null) {
								mmrBean.setSlot("NIL");
								quantityAlert = " SLOT CELL Should Not be Empty . " + "Excel file cannot be uploaded.";
								break loop1;
							} else if (slot.getCellType() == 1) { // CELL TYPES IS A
								mmrBean.setSlot(slot.getStringCellValue());
							} else if (slot.getCellType() == 0) { // CELL TYPE IS
																	// NUMERIC
								System.out.println("--");
								quantityAlert = " SLOT CELL Format Should be String . " + "Excel file cannot be uploaded.";
								break loop1;
							}
							mmrBean.setEtyCumulative( (int) (mtyTeus.getNumericCellValue()));
							mmrBean.setLdnCumulative((int) (ldnTeus.getNumericCellValue()));
							mmrBean.setYear1(formatedDate);
							mmrBean.setVoyage("");


							if (totTeus == null) {
								mmrBean.setTotal(0);
								// break loop1;
							} else if (totTeus.getCellType() == 0) {
								// CELL TYPES IS A NUM

								mmrBean.setTotal((int) (totTeus.getNumericCellValue()));

							} else if (totTeus.getCellType() == Cell.CELL_TYPE_FORMULA) {
								switch (totTeus.getCachedFormulaResultType()) {
								case Cell.CELL_TYPE_NUMERIC:
									mmrBean.setTotal((int) totTeus.getNumericCellValue());
									break;
								}
							} else if (totTeus.getCellType() != 0) {
								// CELL TYPE IS STRING
								quantityAlert = " Total CELL Format Should be Numeric . " + "Excel file cannot be uploaded.";
								break loop1;
							}

							System.out.println("MLO= " + objPerform.getMlo() + " Slot= " + mmrBean.getSlot() + " Ety= " + mmrBean.getEtyCumulative()
									+ " Ldn= " + mmrBean.getLdnCumulative() + " Tot= " + mmrBean.getTotal());

							mmrBean.setMlo(objPerform.getMlo());
							dtlList.add(mmrBean);

							objPerform.setSlotMMRList(dtlList);
						bookingList.add(objPerform);
					}
					i++;
				}
			}
			if (quantityAlert == null) {
				 fileWrite(file, filePath, fileExtn);
				alertMsg = objCompetitorPerformanceDao.cmnRptUpload(objBean, bookingList, userId);
				if (alertMsg.equalsIgnoreCase("Excel file uploaded successfully")) {

				}
			} else {
				alertMsg = quantityAlert;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return alertMsg;
	}
	
	
	@Override
	public String milahaService(MultipartFile file, String month, String year, String pol, String pod) {

		ArrayList bookingList = new ArrayList();
		String alertMsg = null;
		String quantityAlert = null;
		CompetitorPerformanceBean objBean = new CompetitorPerformanceBean();
		boolean check = true;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String fileName = file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			// sheet can be used as common for XSSF and HSSF WorkBook
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			// Declare XSSF WorkBook
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			// Declare HSSF WorkBook
			Sheet sheet = null;
			// sheet can be used as common for XSSF and HSSF WorkBook
			if (fileName.endsWith("xlsx") || fileName.endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				System.out.println("Number Of Sheets" + wb_xssf.getNumberOfSheets());
				System.out.println("xlsx=" + wb_xssf.getSheetName(0));
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls") || fileName.endsWith("XLS")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);
				System.out.println("xls=" + wb_hssf.getSheetName(0));
				sheet = wb_hssf.getSheetAt(0);
			}

			 

			objBean.setPol(pol);
			objBean.setPod(pod);
			objBean.setMmrMonth(month);
			objBean.setMmrYear(year);
			objBean.setSeparateReport("YES");
				objBean.setTitle("MILAHA SERVICE");
			int slotCount = 0;
			int slotIndex = 0;
			int j = 0;
			int c = 3;
			String ColName = "";

			while (!ColName.equalsIgnoreCase("FINAL ONBOARD")) {

				Row rowHead = sheet.getRow(j);
				Cell slot = rowHead.getCell((short) c);
				ColName = slot.getStringCellValue();

				if(!"".equalsIgnoreCase(slot.getStringCellValue()) &&  !"FINAL ONBOARD".equalsIgnoreCase(slot.getStringCellValue())){
				slotCount++;
				}
				c++;
			}
			c = 3;
			ColName = "";
			String[] slotArray = new String[slotCount];

			 HashMap<Integer, String> hmap = new HashMap<>();

			while (!ColName.equalsIgnoreCase("FINAL ONBOARD")) {

				Row rowHead = sheet.getRow(j);
				Cell slot = rowHead.getCell((short) c);
				ColName = slot.getStringCellValue();
				if(!"".equalsIgnoreCase(slot.getStringCellValue()) &&  !"FINAL ONBOARD".equalsIgnoreCase(slot.getStringCellValue())){
				slotArray[slotIndex] = ColName;
				slotIndex++;
				 hmap.put(c, ColName);
				System.out.println("position : "+ c +" / "+ColName) ;
				
				}
				c++;
			}

			String filePath = objBean.getTitle() + "_" + objBean.getPol()+"_" + objBean.getPod();
			if (check) {
				boolean flag = true;
				int i = 2;

				loop1: while (flag) {

					CompetitorPerformanceBean objPerform = new CompetitorPerformanceBean();

					Row rowNext = sheet.getRow(i);

					if (rowNext == null) {
						flag = false;

					} else {
						
						Cell voyage = rowNext.getCell((short) 0);
						Cell sailDate = rowNext.getCell((short) 1);
						Cell mlo = rowNext.getCell((short) 2);
 
						objPerform.setVoyage(voyage.getStringCellValue().toString());
						objPerform.setYear1(sailDate.getDateCellValue().toString());
						objPerform.setMlo(mlo.getStringCellValue().toString());

						ArrayList dtlList = new ArrayList();

						int cellIndex = 3;
						int twntyPos =0;
						int fortyPos =0;
						for (int k = 0; k < slotCount; k++) {
							
							
							CompetitorPerformanceBean mmrBean = new CompetitorPerformanceBean();
							mmrBean.setSlot(slotArray[k]);
							mmrBean.setEtyCumulative(0);
							mmrBean.setLdnCumulative(0);
							
							if(k==0){
								twntyPos=3;
								fortyPos=4;
							}else{
								twntyPos+=2;
								fortyPos+=2;
							}
							

							Cell twenty = rowNext.getCell(twntyPos);

							if (twenty == null) {
								mmrBean.setDtlTwenty("0");
							} else if (twenty.getCellType() == 0) {
								 mmrBean.setDtlTwenty( String.valueOf(twenty.getNumericCellValue()));
							} else if (twenty.getCellType() == Cell.CELL_TYPE_FORMULA) {
								switch (twenty.getCachedFormulaResultType()) {
								case Cell.CELL_TYPE_NUMERIC:
									 mmrBean.setDtlTwenty( String.valueOf(twenty.getNumericCellValue()));
									break;
								}
							} else if (twenty.getCellType() == 1) {
								quantityAlert = " Twenty Format Should be Numeric . " + "Excel file cannot be uploaded.";
								break loop1;
							}else{
								mmrBean.setDtlTwenty("0");
							}
							
							
							Cell forty = rowNext.getCell(fortyPos);

							if (forty == null) {
								mmrBean.setDtlForty("0");
							} else if (forty.getCellType() == 0) {
								 mmrBean.setDtlForty( String.valueOf(forty.getNumericCellValue()));
							} else if (forty.getCellType() == Cell.CELL_TYPE_FORMULA) {
								switch (forty.getCachedFormulaResultType()) {
								case Cell.CELL_TYPE_NUMERIC:
									 mmrBean.setDtlForty( String.valueOf(forty.getNumericCellValue()));
									break;
								}
							} else if (forty.getCellType() == 1) {
								quantityAlert = " Forty Format Should be Numeric . " + "Excel file cannot be uploaded.";
								break loop1;
							}else{
								mmrBean.setDtlForty("0");
							}
							
							
 
						      System.out.println("MLO= " + objPerform.getMlo() + " Slot= " + mmrBean.getSlot() + " Ety= " + mmrBean.getEtyCumulative()
									+ " Ldn= " + mmrBean.getLdnCumulative() + " Tot= " + mmrBean.getTotal());

							mmrBean.setMlo(objPerform.getMlo());

							dtlList.add(mmrBean);

						}
						
						Cell finalOnboardTot = rowNext.getCell(++fortyPos);

						if (finalOnboardTot == null) {
							objBean.setFullTotal(0); 
						} else if (finalOnboardTot.getCellType() == 0) {
							objBean.setFullTotal( (int) finalOnboardTot.getNumericCellValue())  ;
						} else if (finalOnboardTot.getCellType() == Cell.CELL_TYPE_FORMULA) {
							switch (finalOnboardTot.getCachedFormulaResultType()) {
							case Cell.CELL_TYPE_NUMERIC:
								objBean.setFullTotal( (int) finalOnboardTot.getNumericCellValue() ) ;
								break;
							}
						} else if (finalOnboardTot.getCellType() == 1) {
							quantityAlert = " FInal On Board Total Format Should be Numeric . " + "Excel file cannot be uploaded.";
							break loop1;
						}else{
							objBean.setFullTotal(0);
						}
						
						Cell finalOnboardTeus = rowNext.getCell(++fortyPos);

						if (finalOnboardTeus == null) {
							objBean.setTeus(0); 
						} else if (finalOnboardTeus.getCellType() == 0) {
							objBean.setTeus( (int) finalOnboardTeus.getNumericCellValue())  ;
						} else if (finalOnboardTeus.getCellType() == Cell.CELL_TYPE_FORMULA) {
							switch (finalOnboardTeus.getCachedFormulaResultType()) {
							case Cell.CELL_TYPE_NUMERIC:
								objBean.setTeus( (int) finalOnboardTeus.getNumericCellValue()) ;
								break;
							}
						} else if (finalOnboardTeus.getCellType() == 1) {
							quantityAlert = " FInal On Board Total Format Should be Numeric . " + "Excel file cannot be uploaded.";
							break loop1;
						}else{
							objBean.setTeus(0);
						}
						
						
						Cell finalOnboardWeight = rowNext.getCell(++fortyPos);

						if (finalOnboardWeight == null) {
							objBean.setWeight (0); 
						} else if (finalOnboardWeight.getCellType() == 0) {
							objBean.setWeight( (int) finalOnboardWeight.getNumericCellValue())  ;
						} else if (finalOnboardWeight.getCellType() == Cell.CELL_TYPE_FORMULA) {
							switch (finalOnboardWeight.getCachedFormulaResultType()) {
							case Cell.CELL_TYPE_NUMERIC:
								objBean.setWeight( (int) finalOnboardWeight.getNumericCellValue()) ;
								break;
							}
						} else if (finalOnboardWeight.getCellType() == 1) {
							quantityAlert = " FInal On Board Total Format Should be Numeric . " + "Excel file cannot be uploaded.";
							break loop1;
						}else{
							objBean.setWeight(0);
						}
						
						
						
						
						objPerform.setSlotMMRList(dtlList);

						bookingList.add(objPerform);

					}
					i++;

				}
			}

			if (quantityAlert == null) {
				fileWrite(file, filePath, fileExtn);
				alertMsg = objCompetitorPerformanceDao.milahaService(objBean, bookingList, userId);

				if (alertMsg.equalsIgnoreCase("Excel file uploaded successfully")) {

				}
			} else {

				alertMsg = quantityAlert;

			}
		} catch (Exception e) {

			e.printStackTrace();
		}

		return alertMsg;
	}
	
	
	@Override
	public String galexServiceUpload(MultipartFile file, String month, String year, String pol, String pod) {

		ArrayList bookingList = new ArrayList();
		String alertMsg = null;
		String quantityAlert = null;
		CompetitorPerformanceBean objBean = new CompetitorPerformanceBean();
		boolean check = true;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String fileName = file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			// sheet can be used as common for XSSF and HSSF WorkBook
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			// Declare XSSF WorkBook
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			// Declare HSSF WorkBook
			Sheet sheet = null;
			// sheet can be used as common for XSSF and HSSF WorkBook
			if (fileName.endsWith("xlsx") || fileName.endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				System.out.println("Number Of Sheets" + wb_xssf.getNumberOfSheets());
				System.out.println("xlsx=" + wb_xssf.getSheetName(0));
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls") || fileName.endsWith("XLS")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);
				System.out.println("xls=" + wb_hssf.getSheetName(0));
				sheet = wb_hssf.getSheetAt(0);
			}

			Row row  = sheet.getRow(0);
			Cell slot = row.getCell((short) 3);
			String slotName = slot.getStringCellValue();
			
			objBean.setPol(pol);
			objBean.setPod(pod);
			objBean.setMmrMonth(month);
			objBean.setMmrYear(year);
			objBean.setSeparateReport("YES");
				objBean.setTitle("GALEX SERVICE");
			int portCount = 0;
			int portIndex = 0;
			int j = 1;
			int c = 3;
			String ColName = "";
			while (!ColName.equalsIgnoreCase("TOTAL")) {

				Row rowHead = sheet.getRow(j);
				Cell port = rowHead.getCell((short) c);
				ColName = port.getStringCellValue();
				if(!"".equalsIgnoreCase(port.getStringCellValue()) &&  !"TOTAL".equalsIgnoreCase(port.getStringCellValue())){
					portCount++;
				}
				c++;
			}
			c = 3;
			ColName = "";
			String[] portArray = new String[portCount];


			while (!ColName.equalsIgnoreCase("TOTAL")) {

				Row rowHead = sheet.getRow(j);
				Cell port = rowHead.getCell((short) c);
				ColName = port.getStringCellValue();
				if(!"".equalsIgnoreCase(port.getStringCellValue()) &&  !"TOTAL".equalsIgnoreCase(port.getStringCellValue())){
					portArray[portIndex] = ColName;
					portIndex++;
				System.out.println("position : "+ c +" / "+ColName) ;
				
				}
				c++;
			}
			
			//Second port list after total
			
			
			Row row1  = sheet.getRow(0);
			Cell slot1 = row.getCell((short) 4+(portIndex*2));
			String slotName1 = slot1.getStringCellValue();
			
			
			int secPortCount = 0;
			int secPportIndex = 0;
			int l = 1;
			int d = 4+(portIndex*2);
			String secondColName = "";
			List<String> list = new ArrayList<>();
 			while (!secondColName.equalsIgnoreCase("TOTAL")) {

				Row rowHead = sheet.getRow(l);
				Cell Seport = rowHead.getCell((short) d);
				secondColName = Seport.getStringCellValue();
				if(!"".equalsIgnoreCase(Seport.getStringCellValue()) &&  !"TOTAL".equalsIgnoreCase(Seport.getStringCellValue())){
					secPportIndex++;
					list.add(secondColName);
 				}
				d++;
			}
			String[] secportArray = new String[list.size()];
			secportArray = list.toArray(secportArray);
			
			d=0;
			d = 4+(portIndex*2);
			
			 

			String filePath = objBean.getTitle() + "_" + objBean.getPol()+"_" + objBean.getPod();
			if (check) {
				boolean flag = true;
				int i = 3;

				loop1: while (flag) {

					CompetitorPerformanceBean objPerform = new CompetitorPerformanceBean();

					Row rowNext = sheet.getRow(i);

					if (rowNext == null) {
						flag = false;

					} else {
						
						Cell voyage = rowNext.getCell((short) 0);
						Cell sailDate = rowNext.getCell((short) 1);
						Cell mlo = rowNext.getCell((short) 2);
 
						objPerform.setVoyage(voyage.getStringCellValue().toString());
						objPerform.setYear1(sailDate.getDateCellValue().toString());
						objPerform.setMlo(mlo.getStringCellValue().toString());

						ArrayList dtlList = new ArrayList();

						int cellIndex = 3;
						int twntyPos =0;
						int fortyPos =0;
						for (int k = 0; k < portIndex; k++) {
							
							
							CompetitorPerformanceBean mmrBean = new CompetitorPerformanceBean();
							mmrBean.setDtlPol(portArray[k]);
							mmrBean.setPol(portArray[k]);
							mmrBean.setSlot(slotName);
							mmrBean.setVoyage(objPerform.getVoyage());
							mmrBean.setYear1(objPerform.getYear1());
							mmrBean.setEtyCumulative(0);
							mmrBean.setLdnCumulative(0);
							
							if(k==0){
								twntyPos=3;
								fortyPos=4;
							}else{
								twntyPos+=2;
								fortyPos+=2;
							}
							

							Cell twenty = rowNext.getCell(twntyPos);

							if (twenty == null) {
								mmrBean.setDtlTwenty("0");
							} else if (twenty.getCellType() == 0) {
								 mmrBean.setDtlTwenty( String.valueOf(twenty.getNumericCellValue()));
							} else if (twenty.getCellType() == Cell.CELL_TYPE_FORMULA) {
								switch (twenty.getCachedFormulaResultType()) {
								case Cell.CELL_TYPE_NUMERIC:
									 mmrBean.setDtlTwenty( String.valueOf(twenty.getNumericCellValue()));
									break;
								}
							} else if (twenty.getCellType() == 1) {
								quantityAlert = " Twenty Format Should be Numeric . " + "Excel file cannot be uploaded.";
								break loop1;
							}else{
								mmrBean.setDtlTwenty("0");
							}
							
							
							Cell forty = rowNext.getCell(fortyPos);

							if (forty == null) {
								mmrBean.setDtlForty("0");
							} else if (forty.getCellType() == 0) {
								 mmrBean.setDtlForty( String.valueOf(forty.getNumericCellValue()));
							} else if (forty.getCellType() == Cell.CELL_TYPE_FORMULA) {
								switch (forty.getCachedFormulaResultType()) {
								case Cell.CELL_TYPE_NUMERIC:
									 mmrBean.setDtlForty( String.valueOf(forty.getNumericCellValue()));
									break;
								}
							} else if (forty.getCellType() == 1) {
								quantityAlert = " Forty Format Should be Numeric . " + "Excel file cannot be uploaded.";
								break loop1;
							}else{
								mmrBean.setDtlForty("0");
							}
							
							
 
						      System.out.println("MLO= " + objPerform.getMlo() + " Slot= " + mmrBean.getSlot() + " Ety= " + mmrBean.getEtyCumulative()
									+ " Ldn= " + mmrBean.getLdnCumulative() + " Tot= " + mmrBean.getTotal());

							mmrBean.setMlo(objPerform.getMlo());

							dtlList.add(mmrBean);

						}
						
						
						
						//for second loop
						int seCellIndex= 4+(portIndex*2);
						int setwntyPos =0;
						int sefortyPos =0;
						for (int k = 0; k < secPportIndex; k++) {
							
							
							CompetitorPerformanceBean mmrBean = new CompetitorPerformanceBean();
							mmrBean.setSlot(slotName1);
							mmrBean.setDtlPol(secportArray[k]);
							mmrBean.setPol(secportArray[k]);
							mmrBean.setEtyCumulative(0);
							mmrBean.setLdnCumulative(0);
							
							if(k==0){
								setwntyPos=4+(portIndex*2);
								sefortyPos=5+(portIndex*2);
							}else{
								setwntyPos+=2;
								sefortyPos+=2;
							}
							

							Cell twenty = rowNext.getCell(setwntyPos);

							if (twenty == null) {
								mmrBean.setDtlTwenty("0");
							} else if (twenty.getCellType() == 0) {
								 mmrBean.setDtlTwenty( String.valueOf(twenty.getNumericCellValue()));
							} else if (twenty.getCellType() == Cell.CELL_TYPE_FORMULA) {
								switch (twenty.getCachedFormulaResultType()) {
								case Cell.CELL_TYPE_NUMERIC:
									 mmrBean.setDtlTwenty( String.valueOf(twenty.getNumericCellValue()));
									break;
								}
							} else if (twenty.getCellType() == 1) {
								quantityAlert = " Twenty Format Should be Numeric . " + "Excel file cannot be uploaded.";
								break loop1;
							}else{
								mmrBean.setDtlTwenty("0");
							}
							
							
							Cell forty = rowNext.getCell(sefortyPos);

							if (forty == null) {
								mmrBean.setDtlForty("0");
							} else if (forty.getCellType() == 0) {
								 mmrBean.setDtlForty( String.valueOf(forty.getNumericCellValue()));
							} else if (forty.getCellType() == Cell.CELL_TYPE_FORMULA) {
								switch (forty.getCachedFormulaResultType()) {
								case Cell.CELL_TYPE_NUMERIC:
									 mmrBean.setDtlForty( String.valueOf(forty.getNumericCellValue()));
									break;
								}
							} else if (forty.getCellType() == 1) {
								quantityAlert = " Forty Format Should be Numeric . " + "Excel file cannot be uploaded.";
								break loop1;
							}else{
								mmrBean.setDtlForty("0");
							}
							
							
 
						      System.out.println("MLO= " + objPerform.getMlo() + " Slot= " + mmrBean.getSlot() + " Ety= " + mmrBean.getEtyCumulative()
									+ " Ldn= " + mmrBean.getLdnCumulative() + " Tot= " + mmrBean.getTotal());

							mmrBean.setMlo(objPerform.getMlo());

							dtlList.add(mmrBean);

						}
						
						 ++sefortyPos;
						
						Cell finalOnboardTot = rowNext.getCell(++sefortyPos);

						if (finalOnboardTot == null) {
							objBean.setFullTotal(0); 
						} else if (finalOnboardTot.getCellType() == 0) {
							objBean.setFullTotal( (int) finalOnboardTot.getNumericCellValue())  ;
						} else if (finalOnboardTot.getCellType() == Cell.CELL_TYPE_FORMULA) {
							switch (finalOnboardTot.getCachedFormulaResultType()) {
							case Cell.CELL_TYPE_NUMERIC:
								objBean.setFullTotal( (int) finalOnboardTot.getNumericCellValue() ) ;
								break;
							}
						} else if (finalOnboardTot.getCellType() == 1) {
							/*quantityAlert = " FInal On Board Total Format Should be Numeric . " + "Excel file cannot be uploaded.";
							break loop1;*/
							objBean.setFullTotal(0);
						}else{
							objBean.setFullTotal(0);
						}
						
						Cell finalOnboardTeus = rowNext.getCell(++sefortyPos);

						if (finalOnboardTeus == null) {
							objBean.setTeus(0); 
						} else if (finalOnboardTeus.getCellType() == 0) {
							objBean.setTeus( (int) finalOnboardTeus.getNumericCellValue())  ;
						} else if (finalOnboardTeus.getCellType() == Cell.CELL_TYPE_FORMULA) {
							switch (finalOnboardTeus.getCachedFormulaResultType()) {
							case Cell.CELL_TYPE_NUMERIC:
								objBean.setTeus( (int) finalOnboardTeus.getNumericCellValue()) ;
								break;
							}
						} else if (finalOnboardTeus.getCellType() == 1) {
							/*quantityAlert = " FInal On Board Total Format Should be Numeric . " + "Excel file cannot be uploaded.";
							break loop1;*/
							objBean.setFullTotal(0);
						}else{
							objBean.setTeus(0);
						}
						
						
						Cell finalOnboardWeight = rowNext.getCell(++sefortyPos);

						if (finalOnboardWeight == null) {
							objBean.setWeight (0); 
						} else if (finalOnboardWeight.getCellType() == 0) {
							objBean.setWeight( (int) finalOnboardWeight.getNumericCellValue())  ;
						} else if (finalOnboardWeight.getCellType() == Cell.CELL_TYPE_FORMULA) {
							switch (finalOnboardWeight.getCachedFormulaResultType()) {
							case Cell.CELL_TYPE_NUMERIC:
								objBean.setWeight( (int) finalOnboardWeight.getNumericCellValue()) ;
								break;
							}
						} else if (finalOnboardWeight.getCellType() == 1) {
							/*quantityAlert = " FInal On Board Total Format Should be Numeric . " + "Excel file cannot be uploaded.";
							break loop1;*/
							objBean.setFullTotal(0);
						}else{
							objBean.setWeight(0);
						}
						
						System.out.println("*** :"+objBean.getFullTotal()+" / "+objBean.getWeight()+" / "+objBean.teus);
						
						
						objPerform.setSlotMMRList(dtlList);

						bookingList.add(objPerform);

					}
					i++;

				}
			}

			if (quantityAlert == null) {
				fileWrite(file, filePath, fileExtn);
			 	alertMsg = objCompetitorPerformanceDao.galexServiceUpload(objBean, bookingList, userId);

				if (alertMsg.equalsIgnoreCase("Excel file uploaded successfully")) {

				}
			} else {

				alertMsg = quantityAlert;

			}
		} catch (Exception e) {

			e.printStackTrace();
		}

		return alertMsg;
	}
	
	
	
	@Override
	public String kctUpload(MultipartFile file, String month, String year, String pol, String pod) {

		String alertMsg = null;
		String quantityAlert = null;
		CompetitorPerformanceBean objBean = new CompetitorPerformanceBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String fileName = file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			// sheet can be used as common for XSSF and HSSF WorkBook
			org.apache.poi.ss.usermodel.Workbook wb_xssf = null;
			// Declare XSSF WorkBook
			org.apache.poi.ss.usermodel.Workbook wb_hssf = null;
			// Declare HSSF WorkBook
			Sheet sheet = null;
			// sheet can be used as common for XSSF and HSSF WorkBook
			if (fileName.endsWith("xlsx") || fileName.endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				System.out.println("Number Of Sheets" + wb_xssf.getNumberOfSheets());
				System.out.println("xlsx=" + wb_xssf.getSheetName(0));
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls") || fileName.endsWith("XLS")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);
				System.out.println("xls=" + wb_hssf.getSheetName(0));
				sheet = wb_hssf.getSheetAt(0);
			}

			Row titleRow = sheet.getRow(1);
			Cell title = titleRow.getCell((short) 0);

			objBean.setPol(pol);
			objBean.setPod(pod);
			objBean.setMmrMonth(month);
			objBean.setMmrYear(year);
			objBean.setTitle(title.getStringCellValue());

			String header1 = null;
			List<String> headerList = new ArrayList<>();
			HSSFRow headerCode = (HSSFRow) sheet.getRow(2);
			HSSFRow subHeaderCode = (HSSFRow) sheet.getRow(3);
			Iterator<Cell> al = headerCode.cellIterator();
			int rowIndex = 0;
			String filePath = objBean.getTitle() + "_" + objBean.getPol()+"_" + objBean.getPod();
			while (al.hasNext()) {
				// System.out.println(al.next());
				Cell val = al.next();
				String value = val.getStringCellValue();
				if (!CommonExcelUtils.isEmpty(value)) {
					Cell sectorcodecel = subHeaderCode.getCell(rowIndex);
					String subvalue = sectorcodecel.getStringCellValue();
					if (!CommonExcelUtils.isEmpty(subvalue) && !CommonExcelUtils.checkEmptyString(value).toLowerCase().contains("share")) {
						headerList.add(value.trim() + "-" + subvalue);
					} else {
						headerList.add(value.trim());
					}
				} else if (!value.toLowerCase().equals("total") || !value.toLowerCase().equals("gtotal") || !value.toLowerCase().contains("share")) {
					String preval = headerList.get(rowIndex - 1);
					Cell sectorcodecel = subHeaderCode.getCell(rowIndex);
					if (preval.contains("-")) {
						String splitVal[] = preval.split("-");
						headerList.add(splitVal[0] + "-" + sectorcodecel.getStringCellValue());
					}

				}
				rowIndex++;
			}
			System.out.println(headerList);  
			Iterator<Cell> lsresult = subHeaderCode.cellIterator();
			
			boolean flag = true;
			int i = 4;
			 List<Map<String, String>> hmList = new ArrayList();
			loop:while (flag) {
				
					Map<String, String> hm = new HashMap<>();
				Row rowNext = sheet.getRow(i);

				if (rowNext == null) {
					flag = false;

				} else {
					for (int j = 0; j <= headerList.size(); j++) {
						String value = "";
							Cell obj = rowNext.getCell(j);
							if(obj != null){
							if (obj.getCellType() == 0) {
								value = String.valueOf(obj.getNumericCellValue());
							} else {
								value = obj.getStringCellValue();
							}

							System.out.printf("Give the name of player %d: ", j);
							hm.put(headerList.get(j), new String(value));
							System.out.println(headerList.get(j) + " / " + value);
							
						}
					}
					hmList.add(hm);
				}
				
				i++;
				continue loop;
			}
			if (quantityAlert == null) {
				fileWrite(file, filePath, fileExtn);
				  alertMsg = objCompetitorPerformanceDao.katUpload(objBean, hmList, userId);

				if (alertMsg.equalsIgnoreCase("Excel file uploaded successfully")) {

				}
			} else {

				alertMsg = quantityAlert;

			}
		} catch (Exception e) {

			e.printStackTrace();
		}

		return alertMsg;
	}
	
	
	
	@Override
	public String kpctUpload(MultipartFile file, String month, String year, String pol, String pod) {

		String alertMsg = null;
		String quantityAlert = null;
		CompetitorPerformanceBean objBean = new CompetitorPerformanceBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			String fileName = file.getOriginalFilename();
			String fileExtn = GetFileExtension(fileName);
			// sheet can be used as common for XSSF and HSSF WorkBook
			org.apache.poi.ss.usermodel.Workbook wb_xssf = null;
			// Declare XSSF WorkBook
			org.apache.poi.ss.usermodel.Workbook wb_hssf = null;
			// Declare HSSF WorkBook
			Sheet sheet = null;
			// sheet can be used as common for XSSF and HSSF WorkBook
			if (fileName.endsWith("xlsx") || fileName.endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				System.out.println("Number Of Sheets" + wb_xssf.getNumberOfSheets());
				System.out.println("xlsx=" + wb_xssf.getSheetName(0));
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls") || fileName.endsWith("XLS")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);
				System.out.println("xls=" + wb_hssf.getSheetName(0));
				sheet = wb_hssf.getSheetAt(0);
			}

			Row titleRow = sheet.getRow(1);
			Cell title = titleRow.getCell((short) 0);

			objBean.setPol(pol);
			objBean.setPod(pod);
			objBean.setMmrMonth(month);
			objBean.setMmrYear(year);
			objBean.setTitle(title.getStringCellValue());
			String filePath = objBean.getTitle() + "_" + objBean.getPol()+"_" + objBean.getPod();
			String header1 = null;
			List<String> headerList = new ArrayList<>();
			HSSFRow headerCode = (HSSFRow) sheet.getRow(2);
			HSSFRow subHeaderCode = (HSSFRow) sheet.getRow(3);
			Iterator<Cell> al = headerCode.cellIterator();
			int rowIndex = 0;
			while (al.hasNext()) {
				// System.out.println(al.next());
				Cell val = al.next();
				String value = val.getStringCellValue();
				if (!CommonExcelUtils.isEmpty(value)) {
					Cell sectorcodecel = subHeaderCode.getCell(rowIndex);
					String subvalue = sectorcodecel.getStringCellValue();
					if (!CommonExcelUtils.isEmpty(subvalue) && !CommonExcelUtils.checkEmptyString(value).toLowerCase().contains("share") && !CommonExcelUtils.checkEmptyString(value).toLowerCase().contains("total")) {
						headerList.add(value.trim() + "-" + subvalue);
					} else {
						headerList.add(value.trim());
					}
				} else if (!value.toLowerCase().equals("total") || !value.toLowerCase().equals("gtotal") || !value.toLowerCase().contains("share")) {
					String preval = headerList.get(rowIndex - 1);
					Cell sectorcodecel = subHeaderCode.getCell(rowIndex);
					if (preval.contains("-")) {
						String splitVal[] = preval.split("-");
						headerList.add(splitVal[0] + "-" + sectorcodecel.getStringCellValue());
					}

				}
				rowIndex++;
			}
			System.out.println(headerList);  
			Iterator<Cell> lsresult = subHeaderCode.cellIterator();
			
			boolean flag = true;
			int i = 4;
			 List<Map<String, String>> hmList = new ArrayList();
			loop:while (flag) {
				
					Map<String, String> hm = new HashMap<>();
				Row rowNext = sheet.getRow(i);

				if (rowNext == null) {
					flag = false;

				} else {
					for (int j = 0; j <= headerList.size(); j++) {
						String value = "";
							Cell obj = rowNext.getCell(j);
							if(obj != null){
							if (obj.getCellType() == 0) {
								value = String.valueOf(obj.getNumericCellValue());
							} else {
								value = obj.getStringCellValue();
							}

							System.out.printf("Give the name of player %d: ", j);
							hm.put(headerList.get(j), new String(value));
							System.out.println(headerList.get(j) + " / " + value);
							
						}
					}
					hmList.add(hm);
				}
				
				i++;
				continue loop;
			}
			if (quantityAlert == null) {
				fileWrite(file, filePath, fileExtn);
				  alertMsg = objCompetitorPerformanceDao.kpctUpload(objBean, hmList, userId);

				if (alertMsg.equalsIgnoreCase("Excel file uploaded successfully")) {

				}
			} else {

				alertMsg = quantityAlert;

			}
		} catch (Exception e) {

			e.printStackTrace();
		}

		return alertMsg;
	}



	public String checkNullString(String value) {
		try {
			value = value == null || value.equalsIgnoreCase("null") ? "" : value;
		} catch (Exception e) {

			return value;
		}

		return value;
	}

	@Override
	public CompetitorPerformanceBean generateCompetitorReport(CompetitorPerformanceBean objCompetitorPerformanceBean, String path)
			throws CustomException {

		return objCompetitorPerformanceDao.generateCompetitorReport(objCompetitorPerformanceBean, path);
	}

	@Override
	public CompetitorPerformanceBean generateCompReportFLS(CompetitorPerformanceBean objCompetitorPerformanceBean, String path) throws CustomException {
		String Formcode = "F0094";
		String Exporttype = ".xlsx";
		String ExportName = "CompetitorReport";
		try {
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCompetitorPerformanceDao.generateCompReportFLS(objCompetitorPerformanceBean, path);
	}
	
	@Override
	public CompetitorPerformanceBean generateCompReport(CompetitorPerformanceBean objCompetitorPerformanceBean, String path)
			throws CustomException {
		String Formcode = "F0094";
		String Exporttype = ".xlsx";
		String ExportName = "Competitor_Report";
		try {
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);

		} catch (Exception e) {
			e.printStackTrace();
		}
		

		return objCompetitorPerformanceDao.generateCompReport(objCompetitorPerformanceBean, path);
	}
	
	private String fileWrite(MultipartFile file, String filePathStr, String fileExt) {
		String fileName = "";
		FileOutputStream out = null;
		try {
			String contentType = file.getContentType();
			fileName = file.getOriginalFilename();
			int fileSize = (int) file.getSize();
			byte[] fileData = file.getBytes();

			String dateTime = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(Calendar.getInstance().getTime());

			String filePath = ConfigurationProps.slotMessageFilesPath;
			fileName = filePath + "/Competitor_preformance_" + filePathStr + "_" + dateTime + "." + fileExt;
			File f = new File(fileName);

			if (f.exists()) {
				System.out.println("File existed");
				Random rand = new Random();
				int randNo = rand.nextInt(50);
				fileName = filePath + "/Competitor_preformance_" + filePathStr + "_" + dateTime + "_" + randNo + "." + fileExt;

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
	
	protected String GetFileExtension(String fname2) {
		String fileName = fname2;
		String ext = "";
		int mid = fileName.lastIndexOf(".");
		ext = fileName.substring(mid + 1, fileName.length());
		return ext;
	}
}
