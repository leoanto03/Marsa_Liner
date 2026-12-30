package com.feedertech.salesmktg.quotation;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.servlet.http.HttpServletRequest;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFDataFormat;
import org.apache.poi.hssf.usermodel.HSSFPalette;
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
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.dpa.portnet.PortNetDAO;
import com.google.gson.Gson;

@Transactional
@Service
public class QuotationServiceImpl implements QuotationService {

	@Autowired
	QuotationDAO quotationDAO;
	
	@Autowired
	PortNetDAO objPortNetDAO;
	
	@Autowired
	ExportLogDAO exportdao;
	
	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}

	
	@Override
	public List<QuotationBean> getPayer() {
		return quotationDAO.getPayer();
	}

	@Override
	public List<QuotationBean> getPort() {
		return quotationDAO.getPort();
	}

	@Override
	public List<QuotationBean> getQuotationList(int limit, int offset) throws Exception {		 
		return quotationDAO.getQuotationList(limit, offset);
	}

	@Override
	public List getServicePort(String service) {
		return quotationDAO.getServicePort(service);
	}

	@Override
	public List<QuotationBean> searchQuoation(QuotationBean quotationBean) {
		return quotationDAO.searchQuoation(quotationBean);

	}

	@Override
	public List getSurcharge() {
		return quotationDAO.getSurcharge();
	}
	
	@Override
	public List portListOri() {
		return quotationDAO.portListOri();
	}

	@Override
	public List getContainer() {
		return quotationDAO.getContainer();
	}

	@Override
	public List<QuotationBean> saveQuotationHeader(QuotationBean lQuotationBean) throws Exception {
		return quotationDAO.saveQuotationHeader(lQuotationBean);

	}

	@Override
	public List<QuotationBean> getQuotationSummary(String quotation) {
		return quotationDAO.getQuotationSummary(quotation);
	}

	@Override
	public List<QuotationBean> editQuotationSummary(String quotation) {
		return quotationDAO.editQuotationSummary(quotation);
	}

	@Override
	public List getSurchargeNOTDefault() {
		return quotationDAO.getSurchargeNOTDefault();
	}

	@Override
	public List getSurchargeDefault() {
		return quotationDAO.getSurchargeDefault();
	}

	@Override
	public void deleteQuotation(String quotation,String qppid) {
		quotationDAO.deleteQuotation(quotation,qppid);

	}

	@Override
	public List<QuotationBean> updateQuotationHeader(QuotationBean lQuotationBean) throws Exception {
		return quotationDAO.updateQuotationHeader(lQuotationBean);
	}

	@Override
	public List<QuotationBean> getQuotation(String quotation) {
		return quotationDAO.getQuotation(quotation);
	}

	@Override
	public List<QuotationBean> getMloMaster() {
		return quotationDAO.getMloMaster();
	}

	@Override
	public List<QuotationBean> getMloMasterAll() {
		return quotationDAO.getMloMasterAll();
	}
	
	@Override
	public List getDropDownValue() {
		return quotationDAO.getDropDownValue();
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
	public String uploadFile(MultipartFile file) {

		ArrayList detailList = new ArrayList();
		String alertMsg = null;
		String quantityAlert = null;
		String userId = "";
		Calendar calendar = Calendar.getInstance();
		int day = calendar.get(Calendar.DAY_OF_MONTH);
		int month = calendar.get(Calendar.MONTH);
		int year = calendar.get(Calendar.YEAR);

		boolean check = true;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userId = userDetails.getUserId();
			List containerList = quotationDAO.getContainer();
			String fileName = file.getOriginalFilename();
			QuotationBean quotHeader = new QuotationBean();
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

			/* Reading First row is Mlo name */
			Row row = sheet.getRow(1);
			if (row == null) {

			} else {

				Cell mlo = row.getCell((short) 1);
				if (mlo == null) {
					quantityAlert = "MLO name is empty. Excel file cannot be uploaded.";
					check = false;

				} else if (mlo.getCellType() == 3 || mlo.getCellType() == 4 || mlo.getCellType() == 5) {
					// CELL TYPE IS BALNK(3),BOOLEAN (4),ERROR (5)
					quantityAlert = " MLO  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;
				} else if (mlo.getCellType() == 1) { // CELL TYPES IS A STRING
					quotHeader.setMloCode(mlo.getStringCellValue().trim());

				} else if (mlo.getCellType() == 0) { // CELL TYPE IS NUMERIC
					quantityAlert = " MLO CELL Format Should be String . " + "Excel file cannot be uploaded.";
					check = false;
				} else {
					quantityAlert = " MLO CELL Format is Wrong. " + "Excel file cannot be uploaded.";
					check = false;
				}

			}
			if (check) {
				String mloid = quotationDAO.getchecknewmloisexists(quotHeader.getMloCode());
				if ("".equals(mloid)) {
					quantityAlert = " MLO short name is not available " + "Excel file cannot be uploaded.";
					check = false;

				} else {
					quotHeader.setMloCode(mloid);

				}
			}
			/* Close read mlo name and second row start for Payer */
			if (check) {
				row = sheet.getRow(2);
				if (row == null) {

				} else {
					Cell quottype = row.getCell((short) 1);
					if (quottype == null) {
						quantityAlert = "Quotation Type is empty. Excel file cannot be uploaded.";
						check = false;

					} else if (quottype.getCellType() == 3 || quottype.getCellType() == 4 || quottype.getCellType() == 5) {
						quantityAlert = " Quotation Type CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					} else if (quottype.getCellType() == 1) { // CELL TYPES IS A
																// STRING
						quotHeader.setQuotationType(quottype.getStringCellValue().trim());

					} else if (quottype.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
						quantityAlert = " Quotation Type CELL Format Should be String . " + "Excel file cannot be uploaded.";
						check = false;
					} else {
						quantityAlert = " Quotation Type CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}

				}

			}
			if (check) {
				boolean quottype = quotationDAO.getcheckQuotationTypeexists(quotHeader.getQuotationType());
				if (!quottype) {
					quantityAlert = "Quotation Type is not available " + "Excel file cannot be uploaded.";
					check = false;

				}
			}

			if (check) {
				row = sheet.getRow(3);
				if (row == null) {

				} else {
					Cell vessel = row.getCell((short) 1);
					if (vessel == null && (checkData(quotHeader.getQuotationType()).equals("OneOff"))) {
						quantityAlert = "Vessel is empty. Excel file cannot be uploaded.";
						check = false;

					} else if (vessel.getCellType() == 1) { // CELL TYPES IS A
															// STRING
						quotHeader.setVessel(vessel.getStringCellValue());

					}

				}

			}
			if (check) {
				row = sheet.getRow(4);
				if (row == null) {

				} else {
					Cell voyage = row.getCell((short) 1);
					if (voyage == null && (checkData(quotHeader.getQuotationType()).equals("OneOff"))) {
						quantityAlert = "Voyage is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else if (voyage.getCellType() == 1) { // CELL TYPES IS A
															// STRING
						quotHeader.setVoyage(voyage.getStringCellValue());

					}

				}

			}

			HashMap quotsdetail = new HashMap();

			java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/M/yyyy");
			quotHeader.setDataOfIssue(formatter.format(new Date()));
			for (int d = 0; d < 1; d++) {

				ArrayList chargesList = new ArrayList();
				HashMap map = new HashMap();
				String serviceVal = "";
				String termofshipmentval = "";
				String polVal = "";
				String podVal = "";
				String payerVal = "";

				if (check) {
					row = sheet.getRow(7);

					if (row == null) {

					} else {
						Cell termofshipment = row.getCell((short) 0);
						if (termofshipment == null) {
							quantityAlert = "Terms Of Shipment is empty. " + "Excel file cannot be uploaded.";
							check = false;

						} else if (termofshipment.getCellType() == 1) {
							// CELL TYPES IS A STRING
							termofshipmentval = termofshipment.getStringCellValue().trim();
							map.put("termsofshipment", termofshipmentval);
						} else if (termofshipment.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quantityAlert = " Terms Of Shipment CELL Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;
						} else {
							quantityAlert = " Terms Of Shipment CELL Format is Wrong. " + "Excel file cannot be uploaded.";
							check = false;
						}

					}

					Cell service = row.getCell((short) 1);
					if (service == null) {
						// quantityAlert = "Service is empty. " +
						// "Excel file cannot be uploaded.";
						// check = false;
						//
					} else if (service.getCellType() == 1) {
						// CELL TYPES IS A STRING
						serviceVal = service.getStringCellValue().trim();

					} else if (service.getCellType() == 0) {
						// CELL TYPE IS NUMERIC
						quantityAlert = " Service CELL Format Should be String . " + "Excel file cannot be uploaded.";
						check = false;
					} else {
						quantityAlert = " Service terms CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}
				}

				if (check) {
					String service = quotationDAO.getcheckServiceisexists(serviceVal);
					if ("".equals(service)) {
						quantityAlert = " Service name is not available " + "Excel file cannot be uploaded.";
						check = false;

					} else {

						map.put("service", serviceVal);
					}
				}
				if (check) {
					row = sheet.getRow(7);

					Cell pol = row.getCell((short) 2);
					if (pol == null) {
						quantityAlert = "POL is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else if (pol.getCellType() == 1) {
						// CELL TYPES IS A STRING
						polVal = pol.getStringCellValue().trim();

					} else if (pol.getCellType() == 0) {
						// CELL TYPE IS NUMERIC
						quantityAlert = " POL CELL Format Should be String . " + "Excel file cannot be uploaded.";
						check = false;
					} else {
						quantityAlert = " POL terms CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}

				}
				if (check) {
					String pol = quotationDAO.getcheckpolpodisexists(polVal);
					if ("".equals(pol)) {
						quantityAlert = " POL is not available " + "Excel file cannot be uploaded.";
						check = false;

					} else {
						map.put("pol", pol);
					}
				}

				if (!checkData(serviceVal).isEmpty()) {
					String seexisr = quotationDAO.getcheckportisexists(serviceVal, polVal);
					if ("".equals(seexisr)) {
						quantityAlert = polVal + " POL is not available  under sector " + serviceVal + " Excel file cannot be uploaded.";
						check = false;

					}
				}

				if (check) {
					row = sheet.getRow(7);

					Cell pod = row.getCell((short) 3);
					if (pod == null) {
						quantityAlert = "POD is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else if (pod.getCellType() == 1) {
						// CELL TYPES IS A STRING
						podVal = pod.getStringCellValue().trim();

					} else if (pod.getCellType() == 0) {
						// CELL TYPE IS NUMERIC
						quantityAlert = " POD CELL Format Should be String . " + "Excel file cannot be uploaded.";
						check = false;
					} else {
						quantityAlert = " POD terms CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}

				}

				if (!checkData(serviceVal).isEmpty()) {
					String seexisr = quotationDAO.getcheckportisexists(serviceVal, podVal);
					if ("".equals(seexisr)) {
						quantityAlert = podVal + " POD is not available  under sector " + serviceVal + " Excel file cannot be uploaded.";
						check = false;

					}
				}
				if (check) {
					String pod = quotationDAO.getcheckpolpodisexists(podVal);
					if ("".equals(pod)) {
						quantityAlert = " POD is not available " + "Excel file cannot be uploaded.";
						check = false;

					} else {

						map.put("pod", pod);

					}
				}
				if (check) {

					row = sheet.getRow(7);

					Cell payer = row.getCell((short) 4);
					if (payer == null) {
						quantityAlert = "Payer is empty. " + "Excel file cannot be uploaded.";
						check = false;

					} else if (payer.getCellType() == 1) {
						// CELL TYPES IS A STRING
						payerVal = payer.getStringCellValue().trim();

					} else if (payer.getCellType() == 0) {
						// CELL TYPE IS NUMERIC
						quantityAlert = " Payer CELL Format Should be String . " + "Excel file cannot be uploaded.";
						check = false;
					} else {
						quantityAlert = " Payer  CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}

				}

				if (check) {
					String payercode = quotationDAO.getcheckmlopayerexists(quotHeader.getMloCode(), payerVal, polVal, podVal);
					if ("".equals(payercode)) {
						quantityAlert = " Payer is not available for customer"  + "Excel file cannot be uploaded.";
						check = false;

					} else {

						map.put("payer", payercode);

					}
				}
				if (check) {
					row = sheet.getRow(7);

					Cell validfrom = row.getCell((short) 5);
					if (validfrom == null) {
						// quantityAlert = "ValidFrom is empty. " +
						// "Excel file cannot be uploaded.";
						// check = false;

					} else if (validfrom.getCellType() == 1) {
						// CELL TYPES IS A STRING
						quantityAlert = " ValidFrom CELL Format Should be (DD/MM/YYYY) . " + "Excel file cannot be uploaded.";
						check = false;

					} else if (validfrom.getCellType() == 0) {
						// CELL TYPE IS NUMERIC
						// quotsdetail.setValidFrom(formatter.format(validfrom.getDateCellValue()));
						map.put("subValidfrom", formatter.format(validfrom.getDateCellValue()));

					} else {
						map.put("subValidfrom", "");
						quantityAlert = " ValidFrom terms CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}

				}
				if (check) {
					row = sheet.getRow(7);

					Cell validto = row.getCell((short) 6);
					if (validto == null) {
						// quantityAlert = "ValidTo is empty. " +
						// "Excel file cannot be uploaded.";
						// check = false;

					} else if (validto.getCellType() == 1) {
						// CELL TYPES IS A STRING
						quantityAlert = " ValidTo CELL Format Should be (DD/MM/YYYY) . " + "Excel file cannot be uploaded.";
						check = false;

					} else if (validto.getCellType() == 0) {
						// CELL TYPE IS NUMERIC
						// quotsdetail.setValidTo(formatter.format(validto.getDateCellValue()));
						map.put("subValidTo", formatter.format(validto.getDateCellValue()));

					} else {
						map.put("subValidTo", "");
						quantityAlert = " ValidTo terms CELL Format is Wrong. " + "Excel file cannot be uploaded.";
						check = false;
					}

				}

				if (check) {
					Row row2 = sheet.getRow(7);
					if (row2 == null) {

					} else {
						Cell remarks = row2.getCell((short) 7);
						if (remarks == null) {

							map.put("remarks", "");
						} else if (remarks.getCellType() == 1) {
							map.put("remarks", remarks.getStringCellValue());

						}
					}

				}
				ArrayList handson = new ArrayList();
				if (check) {
					boolean flag = true;
					int i = 10;
					loop1: while (flag) {

						LinkedHashMap linkMap = new LinkedHashMap();

						Row rowNext = sheet.getRow(i);

						if (rowNext == null) {
							flag = false;

						} else if (rowNext.getCell((short) 0) == null) {
							break loop1;

						} else {
							Cell surcharge = rowNext.getCell((short) 0);
							if (surcharge == null) {

								quantityAlert = " Surcharge is empty. Excel file cannot be uploaded.";
								break loop1;

							} else if (surcharge.getCellType() == 1) {
								// CELL TYPES IS A STRING
								linkMap.put("Type", surcharge.getStringCellValue().trim());

							} else if (surcharge.getCellType() == 0) {
								// CELL TYPE IS NUMERIC
								quantityAlert = " Surcharge CELL Format Should be String . " + "Excel file cannot be uploaded.";
								break loop1;
							}
							if (!"".equals(surcharge.getStringCellValue())) {
								String surchrge = quotationDAO.getchecksurchargeisexists(surcharge.getStringCellValue().trim());
								if ("".equals(surchrge)) {
									quantityAlert = " Surcharge is not available " + "Excel file cannot be uploaded.";
									break loop1;

								} else {

								}
							}

							int k = 1;

							for (int j = 1; j < containerList.size(); j++) {

								Cell quantityCell = rowNext.getCell((short) k);

								if (quantityCell == null) {

									linkMap.put(containerList.get(j), new Integer(0));

								} else if (quantityCell.getCellType() == 0) {

									linkMap.put(containerList.get(j), new Integer((int) quantityCell.getNumericCellValue()));

								} else if (quantityCell.getCellType() == 3 || quantityCell.getCellType() == 4 || quantityCell.getCellType() == 5) {
									linkMap.put(containerList.get(j), new Integer(0));

								} else if (quantityCell.getCellType() == 1 && "".equals(quantityCell.getStringCellValue().trim())) {

									linkMap.put(containerList.get(j), new Integer(0));

								} else {
									quantityAlert = "Container quantity should be in numeric. " + "Excel file cannot be uploaded";
									break loop1;
								}

								k++;
							}

						}
						i++;
						handson.add(linkMap);
					} // charges loop close
					map.put("handson", handson);
					System.out.println(handson);
					System.out.println(map);
					chargesList.add(map);
				} // check close
				quotsdetail.put("chargesDetails", chargesList);

			} // for loop close
			ArrayList chargeslist = new ArrayList();
			chargeslist.add(quotsdetail);
			quotHeader.setCharges(chargeslist);
			System.out.println("----------------------File Upload------------------------------------------");
			System.out.println(quotHeader);
			Gson gson = new Gson();
			String json = gson.toJson(quotHeader);
			System.out.println(json);
			if (quantityAlert == null) {

				// quotationDAO.saveQuotationHeader(quotHeader, userId, "");
				// quotationDAO.saveQuotationPortPair(detailList,
				// quotHeader.getQuotationNo(), userId);
				quotationDAO.saveQuotationHeader(quotHeader);
				alertMsg = "Excel file uploaded successfully";

				String bodytext = "";
				// String userName = quotationDAO.getUserName(userId);
				// bodytext = "Hi," +
				// "\n This is to inform you that new quotation has been " +
				// "created by " + userName + " and Quotation No is " +
				// quotHeader.getQuotationNo() + " for your reference." +
				// "\n\n Thanks,\n Simatech.";

			} else {
				alertMsg = quantityAlert;

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return alertMsg;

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

			/*String fileName = file.getOriginalFilename();

			org.apache.poi.ss.usermodel.Workbook wb_xssf; // Declare XSSF
															// workBook
			org.apache.poi.ss.usermodel.Workbook wb_hssf; // Declare HSSF
															// WorkBook
			Sheet sheet = null; // sheet can be used as common for XSSF and HSSF
								// WorkBook
			if (fileName.toUpperCase().endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.toUpperCase().endsWith("XLS")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}*/
			
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			String fileName = file.getOriginalFilename();
			Sheet sheet = null; 
			
			if (fileName.endsWith("xlsx") || fileName.endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls") || fileName.endsWith("XLS")) {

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
				QuotationBean quotHeader = new QuotationBean();
				Row row = sheet.getRow(rowCount);
				if (row == null) {

				} else {
					Cell mlo = row.getCell((short) 2);
					if (mlo != null) {
						Cell pol = row.getCell((short) 0);
						if (pol == null) {
							quantityAlert = "POL name is empty. Excel file cannot be uploaded.</li>";
							check = false;

							sb.append("row : " + (rowCount + 1) + " POL name is empty. Excel file cannot be uploaded.");
							sb.append("\r\n");

						} else if (pol.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							quotHeader.setPol(pol.getStringCellValue().trim());

						} else if (pol.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = " POL CELL Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append("row -" + (rowCount + 1) + ": POL CELL Format Should be String.");
							sb.append("\r\n");
						 
						}
						
						String polda = quotationDAO.getcheckpolpodisexists(quotHeader.getPol());
						if ("".equals(polda)) {
							quantityAlert = "<li> row -" + (rowCount + 1) + " : " + " POL is not available " + "Excel file cannot be uploaded.";

							sb.append("row- " + (rowCount + 1) + " : " + quotHeader.getPol() + "  POL is not available  ");
							sb.append("\r\n");
							check = false;

						}

						Cell pod = row.getCell((short) 1);
						if (pod == null) {
							quantityAlert = "<li> row -" + (rowCount + 1) + " : POD name is empty. Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + " :   POD name is empty  ");
							sb.append("\r\n");

							check = false;

						} else if (pod.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							quotHeader.setPod(pod.getStringCellValue().trim());

						} else if (pod.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = "<li> row " + (rowCount + 1) + " POL CELL Format Should be String . " + "Excel file cannot be uploaded.";

							sb.append("row - " + (rowCount + 1) + " : POL CELL Format Should be String ");
							sb.append("\r\n");

							check = false;
						}

						String podval = quotationDAO.getcheckpolpodisexists(quotHeader.getPod());
						if ("".equals(podval)) {
							quantityAlert = "<li> row- " + (rowCount + 1) + " :  POD is not available " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " :  POD is not available " + "Excel file cannot be uploaded.");
							sb.append("\r\n");

						}

						if (mlo == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " : MLO name is empty. Excel file cannot be uploaded.";
							sb.append(" row -" + (rowCount + 1) + " : MLO name is empty. Excel file cannot be uploaded.");
							sb.append("\r\n");
							check = false;

						} else if (mlo.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							quotHeader.setMloCode(mlo.getStringCellValue().trim());

						} else if (mlo.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = " MLO CELL Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;
						}

						String mloid = quotationDAO.getchecknewmloisexists(quotHeader.getMloCode());
						if ("".equals(mloid)) {
							quantityAlert = "<li> row " + (rowCount + 1) + " :  MLO short name is not available " + "Excel file cannot be uploaded.";

							sb.append(" row -" + (rowCount + 1) + " : MLO short name is not available. ");
							sb.append("\r\n");
							check = false;

						} else {
							quotHeader.setMloCode(mloid);

						}

						Cell payer = row.getCell((short) 3);
						if (payer == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " :Payer is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : Payer is empty. ");
							sb.append("\r\n");

						} else if (payer.getCellType() == 1) {
							// CELL TYPES IS A STRING
							quotHeader.setPayerCode(payer.getStringCellValue().trim());

						} else if (payer.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quantityAlert = "<li> row" + (rowCount + 1) + " : Payer CELL Format Should be String . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row - " + (rowCount + 1) + " : Payer CELL Format Should be String. ");
							sb.append("\r\n");
						}

						String payercode = quotationDAO.getcheckmlopayerexists(quotHeader.getMloCode(), quotHeader.getPayerCode(),
								quotHeader.getPol(), quotHeader.getPod());
						if ("".equals(payercode)) {
							quantityAlert = "<li> row" + (rowCount + 1) + " : Payer is not available " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : " + quotHeader.getPayerCode() + " :Add payer under customer "+quotHeader.getMloCode());
							sb.append("\r\n");

						} else {

							quotHeader.setPayerCode(payercode);

						}

					
						List handson = new ArrayList();

						HashMap map = new HashMap();
						map.put("Type", "OF");
						Cell cell = row.getCell(4);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}

						cell = row.getCell(5);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(6);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}
						cell = row.getCell(7);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(8);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(9);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "REEFER SURCHARGE");
						cell = row.getCell(10);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(11);
						if (cell == null) {

							map.put("D40", "0.0");
						
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						
						}
						
						cell = row.getCell(12);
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
						cell = row.getCell(13);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(14);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(15);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(16);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(17);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(18);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "IMCO 5.1 SURCHARGE");
						cell = row.getCell(19);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(20);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(21);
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

						cell = row.getCell(22);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(23);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(24);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);
						map = new HashMap();
						map.put("Type", "EWRI SURCHARGE");
						cell = row.getCell(24);

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(25);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(26);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(27);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "PHC AT UMMQASR");
						cell = row.getCell(28);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(29);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(30);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(31);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(32);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(33);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "THC AT UMMQASR");

						cell = row.getCell(34);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(35);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}

						cell = row.getCell(36);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(37);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(38);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}

						cell = row.getCell(39);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);
						
						
						map = new HashMap();
						map.put("Type", "THC AT QAHMD");
						
						cell = row.getCell(40);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(41);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}

						cell = row.getCell(42);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(43);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(44);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}

						cell = row.getCell(45);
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

						cell = row.getCell(46);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(47);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}

						cell = row.getCell(48);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						
						map = new HashMap();
						map.put("Type", "THC AT NINGBO");
						
						cell = row.getCell(49);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(50);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}

						cell = row.getCell(51);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}


						cell = row.getCell(52);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(53);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}

						cell = row.getCell(54);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						handson.add(map);
						

						map = new HashMap();
						map.put("Type", "THC AT TAO");
						
						

						cell = row.getCell(55);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(56);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}

						cell = row.getCell(57);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						cell = row.getCell(58);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(59);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}

						cell = row.getCell(60);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}
						handson.add(map);

						map = new HashMap();
						map.put("Type", "CONGESTION RECOVERY SURCHARGE");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(61);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(62);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(63);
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

						cell = row.getCell(64);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(65);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(66);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						
						 
						
						map = new HashMap();
						map.put("Type", "OUT OF GAUGE CHARGES");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(67);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(68);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(69);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "REEFER IMCO SURCHARGE");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(70);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(71);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(72);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);

						map = new HashMap();
						map.put("Type", "OVERWEIGHT SURCHARGE");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(73);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(74);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(75);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);
						map = new HashMap();
						map.put("Type", "RATE RESTORATION SURCHARGE");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(76);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(77);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(78);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "COST RECOVERY SURCHARGE");

						cell = row.getCell(79);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(80);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(81);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(82);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(83);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(84);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "ONE DOOR OPEN SURCHARGE");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(85);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(86);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(87);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "MT CONTAINER MONITORING FEE");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(88);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(89);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(90);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "EMERGENCY COST RECOVERY SURCHARGE");
						
						cell = row.getCell(91);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(92);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(93);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(94);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(95);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(96);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "BUNKER ADJ. FACTOR");

						/*map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");*/

						cell = row.getCell(97);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(98);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(99);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						
						/// Added BAF M20,M40,M45 charges
						cell = row.getCell(100);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(101);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(102);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}
						
						
						handson.add(map);
						
						
						/////////////////////////////////
						
						map = new HashMap();
						map.put("Type", "BERBERRA THC");
						
						cell = row.getCell(103);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(104);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(105);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(106);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(107);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(108);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "AGENCY FEE INCOME");
						
						cell = row.getCell(109);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(110);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(111);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(112);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(113);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(114);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "TALLY CHARGES");
						
						cell = row.getCell(115);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(116);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(117);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(118);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(119);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(120);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "CLEANING AND INSPECTION");
						
						cell = row.getCell(121);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(122);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(123);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(124);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(125);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(126);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "LOW SULPHUR SURCHARGE");
						
						cell = row.getCell(127);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(128);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						
						cell = row.getCell(129);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}
						
						cell = row.getCell(130);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}

						cell = row.getCell(131);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						
						cell = row.getCell(132);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
					
						handson.add(map);
						
						/////////////////////////////////////
						
						
						
						map = new HashMap();
						map.put("Type", "EWRI SURCHARGE");
						
						cell = row.getCell(133);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(134);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						
						cell = row.getCell(135);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}
						
						cell = row.getCell(136);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}

						cell = row.getCell(137);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						
						cell = row.getCell(138);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						
						handson.add(map);
						
                        /////////////////////////////////////
						
						//ETS CHARGE
						
						map = new HashMap();
						map.put("Type", "ETS SURCHARGE");
						
						cell = row.getCell(139);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						
						cell = row.getCell(140);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						
						cell = row.getCell(141);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}
						
						cell = row.getCell(142);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						
						cell = row.getCell(143);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						
						cell = row.getCell(144);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
					

//                         double d20 = map.get("D20") == null?0.0:(double) map.get("D20");
                         
                        double d20 = map.get("D20") == null ? 0.0 : Double.parseDouble(map.get("D20").toString());
						double d40 = map.get("D40") == null ? 0.0 : Double.parseDouble(map.get("D40").toString());
						double d45 = map.get("D45") == null ? 0.0 : Double.parseDouble(map.get("D45").toString());
						double m20 = map.get("M20") == null ? 0.0 : Double.parseDouble(map.get("M20").toString());
						double m40 = map.get("M40") == null ? 0.0 : Double.parseDouble(map.get("M40").toString());
						double m45 = map.get("M45") == null ? 0.0 : Double.parseDouble(map.get("M45").toString());
				       
				        
				        
						handson.add(map);
						///////////////////////////////
						java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
						Cell validfromCell = row.getCell(145);
						if (validfromCell == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " :ValidFrom is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : ValidFrom is empty. ");
							sb.append("\r\n");

						} else if (validfromCell.getCellType() == 1) {
							// CELL TYPES IS A STRING
							quantityAlert = "<li> row" + (rowCount + 1) + " ValidFrom CELL Format Should be (DD/MM/YYYY) . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidFrom CELL Format Should be (DD/MM/YYYY). ");
							sb.append("\r\n");

						} else if (validfromCell.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quotHeader.setValidFrom(formatter.format(validfromCell.getDateCellValue()));
							
							System.out.println(formatter.format(validfromCell.getDateCellValue()));

						}

						Cell validToCell = row.getCell(146);
						if (validToCell == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " :ValidTo is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidTo is empty. ");
							sb.append("\r\n");

						} else if (validToCell.getCellType() == 1) {
							// CELL TYPES IS A STRING
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " : ValidTo CELL Format Should be (DD/MM/YYYY) . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidTo CELL Format Should be (DD/MM/YYYY). ");
							sb.append("\r\n");

						} else if (validToCell.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quotHeader.setValidTo(formatter.format(validToCell.getDateCellValue()));

						}
						
						Cell service = row.getCell((short)147);
						if (service == null) {

						} else if (service.getCellType() == 1) { // CELL TYPES
																	// IS A
																	// STRING
							quotHeader.setSector(service.getStringCellValue().trim());

						} else if (service.getCellType() == 0) { // CELL TYPE IS
																	// NUMERIC
							quantityAlert = " Sector CELL Format Should be String . " + "Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + ": Sector CELL Format Should be String.");
							sb.append("\r\n");
							check = false;
						}

						if (!checkData(quotHeader.getSector()).isEmpty()) {
							String seexisr = quotationDAO.getcheckServiceisexists(quotHeader.getSector());

							quotHeader.setSector(seexisr);
							if ("".equals(seexisr)) {
								quantityAlert = quotHeader.getSector() + " Sector is not available ." + " Excel file cannot be uploaded.";

								sb.append("row -" + (rowCount + 1) + " : " + checkData(quotHeader.getSector()) + " Sector is not available.");
								sb.append("\r\n");
								check = false;

							}
						}

						if (!checkData(quotHeader.getSector()).isEmpty()) {
							String seexisr = quotationDAO.getcheckportisexists(quotHeader.getSector(), quotHeader.getPol());
							if ("".equals(seexisr)) {
								quantityAlert = "<li> row " + (rowCount + 1) + " : " + quotHeader.getPol() + " POL is not available  under sector "
										+ quotHeader.getSector() + " Excel file cannot be uploaded.";
								check = false;

								sb.append("row -" + (rowCount + 1) + " : " + quotHeader.getPol() + " POL is not available  under sector "
										+ quotHeader.getSector());
								sb.append("\r\n");

							}
						}

						if(checkData(quotHeader.getSector()).isEmpty() && !userDetails.getCompanyCode().equals("C0001")){
							quantityAlert = " Sector is empty . " + "Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + ": Sector is empty .");
							sb.append("\r\n");
							check = false;
						}
						
						if (!checkData(quotHeader.getSector()).isEmpty()) {
							String seexisr = quotationDAO.getcheckportisexists(quotHeader.getSector(), quotHeader.getPod());
							if ("".equals(seexisr)) {
								quantityAlert = "<li> row " + (rowCount + 1) + " : " + quotHeader.getPod() + " POD is not available  under sector "
										+ quotHeader.getSector() + " Excel file cannot be uploaded.";
								check = false;

								sb.append("row -" + (rowCount + 1) + " : " + quotHeader.getPod() + " POD is not available  under sector "
										+ quotHeader.getSector() + " Excel file cannot be uploaded.");
								sb.append("\r\n");

							}
						}
						

						Cell remarks = row.getCell((short) 148);
						if (remarks == null) {
							quotHeader.setRemarks("");
						} else if (remarks.getCellType() == 1) {
							quotHeader.setRemarks(remarks.getStringCellValue());

						}
						
						Cell quottype = row.getCell((short) 149);
						if (quottype == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " : Quotation Type is empty. Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : Quotation Type is empty.");
							sb.append("\r\n");

						} else if (quottype.getCellType() == 1) { // CELL TYPES
																	// IS A
																	// STRING
							quotHeader.setQuotationType(checkData(quottype.getStringCellValue()).toUpperCase().trim());

						} else if (quottype.getCellType() == 0) { // CELL TYPE
																	// IS
																	// NUMERIC
							quantityAlert = "<li> row " + (rowCount + 1) + " :  Quotation Type CELL Format Should be String . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : Quotation Type CELL Format Should be String .");
							sb.append("\r\n");
						}

						Cell termshipment = row.getCell((short) 150);
						if (termshipment == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " : TERM OF SHIPMENT is empty. Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : TERM OF SHIPMENT is empty. ");
							sb.append("\r\n");
						} else if (termshipment.getCellType() == 1) { // CELL
																		// TYPES
																		// IS A
																		// STRING
							quotHeader.setTermsofshipment(termshipment.getStringCellValue().trim());

						} else if (termshipment.getCellType() == 0) { // CELL
																		// TYPE
																		// IS
																		// NUMERIC
							quantityAlert = "<li> row- " + (rowCount + 1) + " : TERM OF SHIPMENT CELL Format Should be String . "
									+ "Excel file cannot be uploaded.";

							sb.append(" row -" + (rowCount + 1) + " : TERM OF SHIPMENT CELL Format Should be String ");
							sb.append("\r\n");

							check = false;
						}
						
						if(!checkData(quotHeader.getTermsofshipment()).equals("FI/FO") && !checkData(quotHeader.getTermsofshipment()).equals("FIFO") && !checkData(quotHeader.getTermsofshipment()).equals("CY/FO") && !checkData(quotHeader.getTermsofshipment()).equals("FI/CY")
								&& !checkData(quotHeader.getTermsofshipment()).equals("FI/HK") && !checkData(quotHeader.getTermsofshipment()).equals("HK/FO")
								&& !checkData(quotHeader.getTermsofshipment()).equals("HK/CY") && !checkData(quotHeader.getTermsofshipment()).equals("CY/HK") && !checkData(quotHeader.getTermsofshipment()).equals("CY/CY")
							&& !checkData(quotHeader.getTermsofshipment()).equals("FI/TK")  && !checkData(quotHeader.getTermsofshipment()).equals("TK/FO") && !checkData(quotHeader.getTermsofshipment()).equals("TK/CY") 
								&& !checkData(quotHeader.getTermsofshipment()).equals("HK/TK") && !checkData(quotHeader.getTermsofshipment()).equals("TK/HK")
								&& !checkData(quotHeader.getTermsofshipment()).equals("CY/TK")) {

							quantityAlert = "<li> row- " + (rowCount + 1) + " : TERM OF SHIPMENT Wrong .Please upload correct Shipment Terms . " + "Excel file cannot be uploaded.";

							sb.append(" row -" + (rowCount + 1) + " : TERM OF SHIPMENT Wrong .Please upload correct Shipment Terms ");
							sb.append("\r\n");
						}
						if(checkData(quotHeader.getTermsofshipment()).equals("FI/FO")){
							quotHeader.setTermsofshipment("FIFO");
						}
						
						boolean quoboo = quotationDAO.getcheckQuotationTypeexists(quotHeader.getQuotationType());
						if (!quoboo) {
							quantityAlert = "<li> row " + (rowCount + 1) + " :Quotation Type is not available " + "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row -" + (rowCount + 1) + " : Quotation Type is not available ");
							sb.append("\r\n");

						}
						
						
						Cell vessel = row.getCell((short) 151);
						if (vessel == null) {
							quotHeader.setVessel("");							 
						} else if (vessel.getCellType() == 1) {
							quotHeader.setVessel(vessel.getStringCellValue());
							 
						}

						Cell voyage = row.getCell((short) 152);
						if (voyage == null) {
							quotHeader.setVoyage("");							 
						} else if (voyage.getCellType() == 1) {
							quotHeader.setVoyage(voyage.getStringCellValue());
							 
						}
						boolean existvessel = true;
						if (!checkData(quotHeader.getVoyage()).isEmpty() && !checkData(quotHeader.getVessel()).isEmpty()) {
							existvessel = objPortNetDAO.checkVesselVoyage(quotHeader.getVessel(), quotHeader.getVoyage());
						}

						if (!existvessel) {
							quantityAlert =  quotHeader.getVessel() + "Vessel  or " + quotHeader.getVoyage() + " Voyage Wrong . Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : "+ quotHeader.getVessel() + "Vessel  or " + quotHeader.getVoyage() + " Voyage Wrong . Excel file cannot be uploaded.");
							sb.append("\r\n");
							 
						}
						
						if(checkData(quotHeader.getQuotationType()).equalsIgnoreCase("ONEOFF")
								&&  (checkData(quotHeader.getVessel()).isEmpty() ||  checkData(quotHeader.getVoyage()).isEmpty())){
							quantityAlert =   " Add voyage and vessel for ONEOFF Quot Type . Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : "+ quotHeader.getVessel() + "Add voyage and vessel for ONEOFF Quot Type.");
							sb.append("\r\n");
						}
						
						if (quotHeader.getSector().equals("SPM") && d20 == 0.0 && d40 == 0.0 && d45 == 0.0 && m20 == 0.0 && m40 == 0.0 && m45 == 0.0) {
                                 quantityAlert = "ETS charges is Empty. ETS Surcharge Mandatory for all SPM Sectors. Excel file cannot be uploaded.";
							    sb.append(" row- ").append(rowCount + 1).append(" ETS charges is Empty. ETS Surcharge Mandatory for all SPM Sectors. Excel file cannot be uploaded.") .append("\r\n");
							}

						
						quotHeader.setDataOfIssue(formatter.format(new Date()));
						List detaillist = new ArrayList();
						QuotationBean details = new QuotationBean();
						HashMap map1 = new HashMap();
						map1.put("pol", quotHeader.getPol());
						map1.put("pod", quotHeader.getPod());
						map1.put("service", quotHeader.getSector());
						map1.put("subValidfroms", quotHeader.getValidFrom());
						map1.put("subValidTos", quotHeader.getValidTo());
						map1.put("subValidfrom", quotHeader.getValidFrom());
						map1.put("subValidTo", quotHeader.getValidTo());
						map1.put("payer", quotHeader.getPayerCode());
						map1.put("termsofshipment", quotHeader.getTermsofshipment());
						map1.put("remarks", quotHeader.getRemarks());
						map1.put("handson", handson);
						map1.put("trans", false);
						detaillist.add(map1);
						ArrayList chargesdlist = new ArrayList();
						HashMap mapchardtl = new HashMap();
						mapchardtl.put("chargesDetails", detaillist);
						chargesdlist.add(mapchardtl);

						ArrayList chargeslist = new ArrayList();
						HashMap mapchar = new HashMap();
						mapchar.put("charges", chargesdlist);
						chargeslist.add(mapchar);

						quotHeader.setCharges(chargesdlist);

						headerList.add(quotHeader);
						
							
						// System.out.println(quantityAlert);
						if (quantityAlert == null || quantityAlert.isEmpty()) {
							String count="";
							String location = userDetails.getCompanyCode();
							System.out.println(location);
						//	System.out.println(location);
							if(location.equals("C0001")){
								count=	quotationDAO.checkOldQuotation(quotHeader.getValidFrom(),quotHeader.getRemarks(),quotHeader.getTermsofshipment(),
									quotHeader.getPol(),quotHeader.getPod(),quotHeader.getPayerCode(),
									quotHeader.getMloCode(),quotHeader.getQuotationType(),quotHeader.getValidTo(),quotHeader.getVessel(),quotHeader.getVoyage(),quotHeader.getSector(),false);
							}else if (!location.equals("C0001") ) {
								if(!checkData(quotHeader.getQuotationType()).equals("ONEOFF")){
									count = quotationDAO.SINOldQuotation(quotHeader.getValidFrom(), quotHeader.getRemarks(), quotHeader.getTermsofshipment(), quotHeader.getPol(),
											quotHeader.getPod(), quotHeader.getPayerCode(), quotHeader.getMloCode(), quotHeader.getQuotationType(), null, quotHeader.getVessel(),
											quotHeader.getVoyage(), quotHeader.getSector(), quotHeader.getValidFrom(), quotHeader.getValidTo(), "N", false);
							 
								}
									 }

									if(count.isEmpty()){
										List<QuotationBean> quot = quotationDAO.saveQuotationHeader(quotHeader);

										sb.append(" row- " + (rowCount + 1) + " : " + quot.get(0).getQuotationNo() + "  Quotation created");
										sb.append("\r\n");
										sb.append(" ------------------------------------------- ");

										sb.append("\r\n");
									}else{
										sb.append(" row- " + (rowCount + 1) + " : "+count);
										sb.append("\r\n");
										sb.append(" ------------------------------------------- ");

										sb.append("\r\n");
									}
							
						} else {
							sb.append(" ------------------------------------------- ");
							sb.append("\r\n");
						}
						
						

					}
				}

			}
			alertMsg = sb.toString();
			
			DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

			String filepath = ConfigurationProps.slotMessageFilesPath+ "/Quotation";
			String path = filepath +"/" + FILE_DATE_FORMAT.format(new Date()) + "_" + file.getOriginalFilename();
			String l_str_file_out = filepath + "/" + FILE_DATE_FORMAT.format(new Date()) + "_bulkuploadresult.txt";
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			 FileOutputStream fos = new FileOutputStream(convFile);
			 fos.write(file.getBytes());
			 fos.close();
			 writeExcel(alertMsg,l_str_file_out);
			
			// /System.out.println(headerList);
			
			// System.out.println(alertMsg);
			/*
			 * if (quantityAlert == null) { for (int i = 0; i <
			 * headerList.size(); i++) { System.out.println(headerList.get(i));
			 * 
			 * QuotationBean bean = (QuotationBean) headerList.get(i);
			 * 
			 * quotationDAO.saveQuotationHeader(bean); }
			 * 
			 * alertMsg = "Excel file uploaded successfully"; }
			 */

		} catch (Exception e) {
			e.printStackTrace();
			alertMsg = alertMsg+ " Please check error:"+ e.getMessage();
		}
		
		return alertMsg;
	}
	
	
	@Override
	public String bulkUploadFileNewCRR(MultipartFile file) {
		String alertmsg = "";
		ArrayList detailList = new ArrayList();
		String alertMsg = null;
		String quantityAlert = null;
		String userId = "";

		boolean check = true;
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			userId = userDetails.getUserId();

			/*String fileName = file.getOriginalFilename();

			org.apache.poi.ss.usermodel.Workbook wb_xssf; // Declare XSSF
															// workBook
			org.apache.poi.ss.usermodel.Workbook wb_hssf; // Declare HSSF
															// WorkBook
			Sheet sheet = null; // sheet can be used as common for XSSF and HSSF
								// WorkBook
			if (fileName.toUpperCase().endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.toUpperCase().endsWith("XLS")) {
				// 97 to 2003 format use HSSF class
				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}*/
			
			org.apache.poi.ss.usermodel.Workbook wb_xssf;
			org.apache.poi.ss.usermodel.Workbook wb_hssf;
			String fileName = file.getOriginalFilename();
			Sheet sheet = null; 
			
			if (fileName.endsWith("xlsx") || fileName.endsWith("XLSX")) {
				wb_xssf = new XSSFWorkbook(file.getInputStream());
				sheet = wb_xssf.getSheetAt(0);
			}
			if (fileName.endsWith("xls") || fileName.endsWith("XLS")) {

				POIFSFileSystem fs = new POIFSFileSystem(file.getInputStream());
				wb_hssf = new HSSFWorkbook(fs);

				sheet = wb_hssf.getSheetAt(0);
			}
			
			ArrayList headerList = new ArrayList();
			ArrayList headerWOList = new ArrayList();
			ArrayList headerhapSpmStsSamePOLList = new ArrayList();
			StringBuffer sb = new StringBuffer();
			// reading values from xls file
			// iterate row wise
			for (int rowCount = 2; rowCount <= sheet.getLastRowNum(); rowCount++) {
				quantityAlert = "";
				QuotationBean quotHeader = new QuotationBean();
				Row row = sheet.getRow(rowCount);
				if (row == null) {

				} else {
					Cell mlo = row.getCell((short) 0);
					if (mlo != null) {
						if (mlo == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " : MLO name is empty. Excel file cannot be uploaded.";
							sb.append(" row -" + (rowCount + 1) + " : MLO name is empty. Excel file cannot be uploaded.");
							sb.append("\r\n");
							check = false;

						} else if (mlo.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							quotHeader.setMloCode(mlo.getStringCellValue().trim());

						} else if (mlo.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = " MLO CELL Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;
						}

						String mloid = quotationDAO.getchecknewmloisexists(quotHeader.getMloCode());
						if ("".equals(mloid)) {
							quantityAlert = "<li> row " + (rowCount + 1) + " :  MLO short name is not available " + "Excel file cannot be uploaded.";

							sb.append(" row -" + (rowCount + 1) + " : MLO short name is not available. ");
							sb.append("\r\n");
							check = false;

						} else {
							quotHeader.setMloCode(mloid);

						}

						Cell payer = row.getCell((short) 1);
						if (payer == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " :Payer is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : Payer is empty. ");
							sb.append("\r\n");

						} else if (payer.getCellType() == 1) {
							// CELL TYPES IS A STRING
							quotHeader.setPayerCode(payer.getStringCellValue().trim());

						} else if (payer.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quantityAlert = "<li> row" + (rowCount + 1) + " : Payer CELL Format Should be String . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row - " + (rowCount + 1) + " : Payer CELL Format Should be String. ");
							sb.append("\r\n");
						}

						String payercode = quotationDAO.getcheckmlopayerexists(quotHeader.getMloCode(), quotHeader.getPayerCode(),
								quotHeader.getPol(), quotHeader.getPod());
						if ("".equals(payercode)) {
							quantityAlert = "<li> row" + (rowCount + 1) + " : Payer is not available " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : " + quotHeader.getPayerCode() + " :Add payer under customer "+quotHeader.getMloCode());
							sb.append("\r\n");

						} else {

							quotHeader.setPayerCode(payercode);

						}

						Cell service = row.getCell((short) 2);
						if (service == null) {

						} else if (service.getCellType() == 1) { // CELL TYPES
																	// IS A
																	// STRING
							quotHeader.setSector(service.getStringCellValue().trim());

						} else if (service.getCellType() == 0) { // CELL TYPE IS
																	// NUMERIC
							quantityAlert = " Sector CELL Format Should be String . " + "Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + ": Sector CELL Format Should be String.");
							sb.append("\r\n");
							check = false;
						}

						if (!checkData(quotHeader.getSector()).isEmpty()) {
							String seexisr = quotationDAO.getcheckServiceisexists(quotHeader.getSector());

							quotHeader.setSector(seexisr);
							if ("".equals(seexisr)) {
								quantityAlert = quotHeader.getSector() + " Sector is not available ." + " Excel file cannot be uploaded.";

								sb.append("row -" + (rowCount + 1) + " : " + checkData(quotHeader.getSector()) + " Sector is not available.");
								sb.append("\r\n");
								check = false;

							}
						}

						Cell vessel = row.getCell((short) 3);
						if (vessel == null) {
							quotHeader.setVessel("");							 
						} else if (vessel.getCellType() == 1) {
							quotHeader.setVessel(vessel.getStringCellValue());
							 
						}

						Cell voyage = row.getCell((short) 4);
						if (voyage == null) {
							quotHeader.setVoyage("");							 
						} else if (voyage.getCellType() == 1) {
							quotHeader.setVoyage(voyage.getStringCellValue());
							 
						}
						boolean existvessel = true;
						if (!checkData(quotHeader.getVoyage()).isEmpty() && !checkData(quotHeader.getVessel()).isEmpty()) {
							existvessel = objPortNetDAO.checkVesselVoyage(quotHeader.getVessel(), quotHeader.getVoyage());
						}

						if (!existvessel) {
							quantityAlert =  quotHeader.getVessel() + "Vessel  or " + quotHeader.getVoyage() + " Voyage Wrong . Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : "+ quotHeader.getVessel() + "Vessel  or " + quotHeader.getVoyage() + " Voyage Wrong . Excel file cannot be uploaded.");
							sb.append("\r\n");
							 
						}
						
						Cell pol = row.getCell((short) 5);
						if (pol == null) {
							quantityAlert = "POL name is empty. Excel file cannot be uploaded.</li>";
							check = false;

							sb.append("row : " + (rowCount + 1) + " POL name is empty. Excel file cannot be uploaded.");
							sb.append("\r\n");

						} else if (pol.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							quotHeader.setPol(pol.getStringCellValue().trim());

						} else if (pol.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = " POL CELL Format Should be String . " + "Excel file cannot be uploaded.";
							check = false;

							sb.append("row -" + (rowCount + 1) + ": POL CELL Format Should be String.");
							sb.append("\r\n");
						 
						}
						
						String polda = quotationDAO.getcheckpolpodisexists(quotHeader.getPol());
						if ("".equals(polda)) {
							quantityAlert = "<li> row -" + (rowCount + 1) + " : " + " POL is not available " + "Excel file cannot be uploaded.";

							sb.append("row- " + (rowCount + 1) + " : " + quotHeader.getPol() + "  POL is not available  ");
							sb.append("\r\n");
							check = false;

						}

						Cell pod = row.getCell((short) 6);
						if (pod == null) {
							quantityAlert = "<li> row -" + (rowCount + 1) + " : POD name is empty. Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + " :   POD name is empty  ");
							sb.append("\r\n");

							check = false;

						} else if (pod.getCellType() == 1) { // CELL TYPES IS A
																// STRING
							quotHeader.setPod(pod.getStringCellValue().trim());

						} else if (pod.getCellType() == 0) { // CELL TYPE IS
																// NUMERIC
							quantityAlert = "<li> row " + (rowCount + 1) + " POL CELL Format Should be String . " + "Excel file cannot be uploaded.";

							sb.append("row - " + (rowCount + 1) + " : POL CELL Format Should be String ");
							sb.append("\r\n");

							check = false;
						}

						String podval = quotationDAO.getcheckpolpodisexists(quotHeader.getPod());
						if ("".equals(podval)) {
							quantityAlert = "<li> row- " + (rowCount + 1) + " :  POD is not available " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " :  POD is not available " + "Excel file cannot be uploaded.");
							sb.append("\r\n");

						}

						Cell quottype = row.getCell((short) 7);
						if (quottype == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " : Quotation Type is empty. Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : Quotation Type is empty.");
							sb.append("\r\n");

						} else if (quottype.getCellType() == 1) { // CELL TYPES
																	// IS A
																	// STRING
							quotHeader.setQuotationType(checkData(quottype.getStringCellValue()).toUpperCase().trim());

						} else if (quottype.getCellType() == 0) { // CELL TYPE
																	// IS
																	// NUMERIC
							quantityAlert = "<li> row " + (rowCount + 1) + " :  Quotation Type CELL Format Should be String . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : Quotation Type CELL Format Should be String .");
							sb.append("\r\n");
						}

						
						Cell termshipment = row.getCell((short) 8);
						if (termshipment == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " : TERM OF SHIPMENT is empty. Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : TERM OF SHIPMENT is empty. ");
							sb.append("\r\n");
						} else if (termshipment.getCellType() == 1) { // CELL
																		// TYPES
																		// IS A
																		// STRING
							quotHeader.setTermsofshipment(termshipment.getStringCellValue().trim());

						} else if (termshipment.getCellType() == 0) { // CELL
																		// TYPE
																		// IS
																		// NUMERIC
							quantityAlert = "<li> row- " + (rowCount + 1) + " : TERM OF SHIPMENT CELL Format Should be String . "
									+ "Excel file cannot be uploaded.";

							sb.append(" row -" + (rowCount + 1) + " : TERM OF SHIPMENT CELL Format Should be String ");
							sb.append("\r\n");

							check = false;
						}

						///////////////////////////////
						java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
						Cell validfromCell = row.getCell(9);
						if (validfromCell == null) {
							quantityAlert = "<li> row" + (rowCount + 1) + " :ValidFrom is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row -" + (rowCount + 1) + " : ValidFrom is empty. ");
							sb.append("\r\n");

						} else if (validfromCell.getCellType() == 1) {
							// CELL TYPES IS A STRING
							quantityAlert = "<li> row" + (rowCount + 1) + " ValidFrom CELL Format Should be (DD/MM/YYYY) . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidFrom CELL Format Should be (DD/MM/YYYY). ");
							sb.append("\r\n");

						} else if (validfromCell.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quotHeader.setValidFrom(formatter.format(validfromCell.getDateCellValue()));
							
							System.out.println(formatter.format(validfromCell.getDateCellValue()));

						}

						Cell validToCell = row.getCell(10);
						if (validToCell == null) {
							quantityAlert = "<li> row " + (rowCount + 1) + " :ValidTo is empty. " + "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidTo is empty. ");
							sb.append("\r\n");

						} else if (validToCell.getCellType() == 1) {
							// CELL TYPES IS A STRING
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " : ValidTo CELL Format Should be (DD/MM/YYYY) . "
									+ "Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : ValidTo CELL Format Should be (DD/MM/YYYY). ");
							sb.append("\r\n");

						} else if (validToCell.getCellType() == 0) {
							// CELL TYPE IS NUMERIC
							quotHeader.setValidTo(formatter.format(validToCell.getDateCellValue()));

						}
						List handson = new ArrayList();

						HashMap map = new HashMap();
						map.put("Type", "OF");
						Cell cell = row.getCell(11);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(12);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(13);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(14);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(15);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(16);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "REEFER SURCHARGE");
						cell = row.getCell(17);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-R20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-R20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(18);
						if (cell == null) {

							map.put("D40", "0.0");
						
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-R40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-R40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(19);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {						
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OF-R45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OF-R45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");
						handson.add(map);

						map = new HashMap();
						map.put("Type", "IMCO");
						cell = row.getCell(20);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(21);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(22);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(23);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(24);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(25);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "IMCO 5.1 SURCHARGE");
						cell = row.getCell(26);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO 5.1 M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO 5.1 M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(27);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO 5.1 M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO 5.1 M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(28);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO 5.1 M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO 5.1 M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(29);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO 5.1 D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO 5.1 D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(30);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO 5.1 D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO 5.1 D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(31);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IMCO 5.1 M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IMCO 5.1 M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						handson.add(map);
						map = new HashMap();
						

						map = new HashMap();
						map.put("Type", "OUT OF GAUGE CHARGES");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(32);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OOG-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OOG-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(33);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OOG-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OOG-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(34);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " OOG-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " OOG-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						handson.add(map);

						map = new HashMap();
						map.put("Type", "CONGESTION RECOVERY SURCHARGE");
						cell = row.getCell(35);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CRS-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " CRS-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(36);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CRS-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " CRS-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(37);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CRS-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " CRS-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(38);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CRS-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " CRS-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(39);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CRS-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " CRS-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(40);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CRS-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " CRS-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						handson.add(map);


						map = new HashMap();
						map.put("Type", "FLEXI SURCHARGE-GENERAL");
						cell = row.getCell(41);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FLEXICHARGES-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FLEXICHARGES-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(42);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FLEXICHARGES-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FLEXICHARGES-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(43);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FLEXICHARGES-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FLEXICHARGES-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(44);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FLEXICHARGES-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FLEXICHARGES-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(45);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FLEXICHARGES-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FLEXICHARGES-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(46);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " FLEXICHARGES-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " FLEXICHARGES-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "ONE DOOR OPEN SURCHARGE");

						cell = row.getCell(47);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ONE DOOR-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ONE DOOR-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(48);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ONE DOOR-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ONE DOOR-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(49);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ONE DOOR-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ONE DOOR-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(50);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ONE DOOR-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ONE DOOR-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(51);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ONE DOOR-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ONE DOOR-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(52);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ONE DOOR-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ONE DOOR-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						handson.add(map);						

						Cell remarks = row.getCell((short) 53);
						if (remarks == null) {
							quotHeader.setRemarks("");
						} else if (remarks.getCellType() == 1) {
							quotHeader.setRemarks(remarks.getStringCellValue());

						}
						

						
						/////////////////////////////////
						
						map = new HashMap();
						map.put("Type", "BERBERRA THC");
						
						cell = row.getCell(54);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BBOTHC-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BBOTHC-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(55);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BBOTHC-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BBOTHC-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(56);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BBOTHC-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BBOTHC-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(57);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BBOTHC-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BBOTHC-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(58);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BBOTHC-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BBOTHC-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(59);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BBOTHC-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BBOTHC-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						handson.add(map);
						

						map = new HashMap();
						map.put("Type", "AGENCY FEE INCOME");
						
						cell = row.getCell(60);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " AGENCYFEE-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " AGENCYFEE-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(61);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " AGENCYFEE-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " AGENCYFEE-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(62);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " AGENCYFEE-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " AGENCYFEE-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(63);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " AGENCYFEE-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " AGENCYFEE-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(64);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " AGENCYFEE-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " AGENCYFEE-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(65);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " AGENCYFEE-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " AGENCYFEE-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "TALLY CHARGES");
						
						cell = row.getCell(66);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TALLY CHARGES-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " TALLY CHARGES-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(67);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TALLY CHARGES-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " TALLY CHARGES-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(68);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TALLY CHARGES-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " TALLY CHARGES-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(69);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TALLY CHARGES-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " TALLY CHARGES-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(70);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TALLY CHARGES-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " TALLY CHARGES-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(71);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " TALLY CHARGES-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " TALLY CHARGES-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						handson.add(map);
						

						
						map = new HashMap();
						map.put("Type", "CLEANING AND INSPECTION");
						
						cell = row.getCell(72);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CLEAN&INS-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " CLEAN&INS-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(73);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CLEAN&INS-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " CLEAN&INS-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(74);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CLEAN&INS-M45 CLEAN&INS-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " CLEAN&INS-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(75);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CLEAN&INS-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " CLEAN&INS-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(76);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CLEAN&INS-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " CLEAN&INS-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(77);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " CLEAN&INS-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " CLEAN&INS-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						handson.add(map);
						

						map = new HashMap();
						map.put("Type", "BUNKER ADJ. FACTOR");

						/// Added BAF M20,M40,M45 charges
						cell = row.getCell(78);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BAF-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BAF-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(79);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BAF-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BAF-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(80);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BAF-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BAF-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						/*map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");*/

						cell = row.getCell(81);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BAF-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BAF-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(82);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BAF-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BAF-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(83);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " BAF-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " BAF-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
												
						handson.add(map);
						
						
						
						map = new HashMap();
						map.put("Type", "LOW SULPHUR SURCHARGE");
						
						cell = row.getCell(84);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " LSS-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " LSS-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(85);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " LSS-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " LSS-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(86);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " LSS-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " LSS-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(87);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " LSS-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " LSS-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(88);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " LSS-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " LSS-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(89);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " LSS-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " LSS-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
					
						handson.add(map);
						

						map = new HashMap();
						map.put("Type", "EWRI SURCHARGE");
						cell = row.getCell(90);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " EWRI-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EWRI-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(91);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " EWRI-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EWRI-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(92);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " EWRI-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EWRI-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(93);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " EWRI-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EWRI-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(94);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " EWRI-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EWRI-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(95);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " EWRI-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EWRI-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						handson.add(map);
						

						map = new HashMap();
						map.put("Type", "EMERGENCY COST RECOVERY SURCHARGE");
						
						cell = row.getCell(96);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECRS-M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ECRS-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(97);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECRS-M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ECRS-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(98);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECRS-M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ECRS-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(99);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECRS-D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ECRS-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(100);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECRS-D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ECRS-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(101);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ECRS-D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ECRS-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						handson.add(map);
						

						
						map = new HashMap();
						map.put("Type", "THC AT NINGBO");
						
						cell = row.getCell(102);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC NINGBO D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " THC NINGBO D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(103);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC NINGBO D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " THC NINGBO D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(104);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC NINGBO D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " THC NINGBO D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}


						cell = row.getCell(105);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC NINGBO M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " THC NINGBO M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(106);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC NINGBO M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " THC NINGBO M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(107);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC NINGBO M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " THC NINGBO M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						handson.add(map);
						


						map = new HashMap();
						map.put("Type", "THC AT TAO");
						
						cell = row.getCell(108);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC TAO D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " THC TAO D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(109);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC TAO D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " THC TAO D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(110);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC TAO D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " THC TAO D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(111);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC TAO M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " THC TAO M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(112);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC TAO M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " THC TAO M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(113);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " THC TAO M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " THC TAO M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						handson.add(map);



						map = new HashMap();
						map.put("Type", "MT CONTAINER MONITORING FEE");
						
						cell = row.getCell(114);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EMPTY MONITORING FEE D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(115);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EMPTY MONITORING FEE D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(116);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EMPTY MONITORING FEE D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(117);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EMPTY MONITORING FEE M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(118);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EMPTY MONITORING FEE M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(119);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " MTMONFEE M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " EMPTY MONITORING FEE M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						handson.add(map);


						map = new HashMap();
						map.put("Type", "PHC AT UMMQASR");
						
						cell = row.getCell(120);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " PHC AT UMMQASR D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " PHC AT UMMQASR D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(121);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " PHC AT UMMQASR D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " PHC AT UMMQASR D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(122);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " PHC AT UMMQASR D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " PHC AT UMMQASR D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(123);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " PHC AT UMMQASR M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " PHC AT UMMQASR M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(124);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " PHC AT UMMQASR M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " PHC AT UMMQASR M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(125);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " PHC AT UMMQASR M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " PHC AT UMMQASR M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						handson.add(map);

						map = new HashMap();
						map.put("Type", "IPA ADDITIONAL STEVEDORING CHARGES");
						
						cell = row.getCell(126);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IPAASC D20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IPA ADDITIONAL STEVEDORING CHARGES D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(127);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IPAASC D40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IPA ADDITIONAL STEVEDORING CHARGES D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(128);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IPAASC D45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IPA ADDITIONAL STEVEDORING CHARGES D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(129);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IPAASC M20 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IPA ADDITIONAL STEVEDORING CHARGES M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						cell = row.getCell(130);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IPAASC M40 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IPA ADDITIONAL STEVEDORING CHARGES M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						cell = row.getCell(131);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " IPAASC M45 : Cell type should be numeric. "
									+ "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " IPA ADDITIONAL STEVEDORING CHARGES M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						handson.add(map);
						
						/////////////////////////////////////
												
					    //ETS CHARGE
						map = new HashMap();
						map.put("Type", "ETS SURCHARGE");
						
						cell = row.getCell(132);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ETS-D20 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ETS-D20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						
						cell = row.getCell(133);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ETS-D40 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ETS-D40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(134);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ETS-D45 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ETS-D45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(135);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ETS-M20 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ETS-M20 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(136);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ETS-M40 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ETS-M40 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}
						
						cell = row.getCell(137);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						} else {
							// CELL TYPES IS NOT NUMERIC
							quantityAlert = quantityAlert + "<li> row" + (rowCount + 1) + " ETS-M45 : Cell type should be numeric.Excel file cannot be uploaded.";
							check = false;
							sb.append(" row- " + (rowCount + 1) + " ETS-M45 : Cell type should be numeric. ");
							sb.append("\r\n");							
						}

						//double d20 = map.get("D20") == null?0.0:(double) map.get("D20");
						
						double d20 = map.get("D20") == null ? 0.0 : Double.parseDouble(map.get("D20").toString());
						double d40 = map.get("D40") == null ? 0.0 : Double.parseDouble(map.get("D40").toString());
						double d45 = map.get("D45") == null ? 0.0 : Double.parseDouble(map.get("D45").toString());
						double m20 = map.get("M20") == null ? 0.0 : Double.parseDouble(map.get("M20").toString());
						double m40 = map.get("M40") == null ? 0.0 : Double.parseDouble(map.get("M40").toString());
						double m45 = map.get("M45") == null ? 0.0 : Double.parseDouble(map.get("M45").toString());
				       
				       
				        handson.add(map);
						
						Cell woNo = row.getCell(138);////WO non mandatory////
						if (woNo == null) {
							quotHeader.setWoNo("");
						} else if (woNo.getCellType() == 1) {
							quotHeader.setWoNo(woNo.getStringCellValue());
						} else if (woNo.getCellType() == 0) {
							quotHeader.setWoNo(woNo.getNumericCellValue()+"");
						} else {
							quotHeader.setWoNo("");
						}
						/*
						
						/////////////////////////////////////
						map.put("Type", "CRITICAL BUNKER RECOVERY SURCHARGES");

						map.put("M20", "0.0");

						map.put("M40", "0.0");

						map.put("M45", "0.0");

						cell = row.getCell(99);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(100);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(101);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "PHC AT UMMQASR");
						cell = row.getCell(102);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(103);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(104);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(105);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(106);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(107);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						map = new HashMap();
						map.put("Type", "THC AT UMMQASR");

						cell = row.getCell(108);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(109);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}

						cell = row.getCell(110);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(111);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(112);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}

						cell = row.getCell(113);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);
						
						
						map = new HashMap();
						map.put("Type", "THC AT QAHMD");
						
						cell = row.getCell(114);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(115);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}

						cell = row.getCell(116);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(117);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(118);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}

						cell = row.getCell(119);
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

						cell = row.getCell(120);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(121);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}

						cell = row.getCell(122);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}

						handson.add(map);

						
						 
						
						
						map = new HashMap();
						map.put("Type", "REEFER IMCO SURCHARGE");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(126);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(127);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(128);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);

						map = new HashMap();
						map.put("Type", "OVERWEIGHT SURCHARGE");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(129);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(130);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(131);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);
						map = new HashMap();
						map.put("Type", "RATE RESTORATION SURCHARGE");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(132);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(133);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(134);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "COST RECOVERY SURCHARGE");

						cell = row.getCell(135);
						if (cell == null) {
							map.put("M20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M20", cell.getNumericCellValue());
						}
						cell = row.getCell(136);
						if (cell == null) {
							map.put("M40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M40", cell.getNumericCellValue());
						}
						cell = row.getCell(137);
						if (cell == null) {
							map.put("M45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("M45", cell.getNumericCellValue());
						}

						cell = row.getCell(138);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(139);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(140);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);
						
						map = new HashMap();
						map.put("Type", "MT CONTAINER MONITORING FEE");

						map.put("M20", "0.0");
						map.put("M40", "0.0");
						map.put("M45", "0.0");

						cell = row.getCell(141);
						if (cell == null) {
							map.put("D20", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D20", cell.getNumericCellValue());
						}
						cell = row.getCell(142);
						if (cell == null) {
							map.put("D40", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D40", cell.getNumericCellValue());
						}
						cell = row.getCell(143);
						if (cell == null) {
							map.put("D45", "0.0");
						} else if (cell.getCellType() == 0) {
							map.put("D45", cell.getNumericCellValue());
						}
						handson.add(map);*/


						if (!checkData(quotHeader.getSector()).isEmpty()) {
							String seexisr = quotationDAO.getcheckportisexists(quotHeader.getSector(), quotHeader.getPol());
							if ("".equals(seexisr)) {
								quantityAlert = "<li> row " + (rowCount + 1) + " : " + quotHeader.getPol() + " POL is not available  under sector "
										+ quotHeader.getSector() + " Excel file cannot be uploaded.";
								check = false;

								sb.append("row -" + (rowCount + 1) + " : " + quotHeader.getPol() + " POL is not available  under sector "
										+ quotHeader.getSector());
								sb.append("\r\n");

							}
						}

						if(checkData(quotHeader.getSector()).isEmpty() && !userDetails.getCompanyCode().equals("C0001")){
							quantityAlert = " Sector is empty . " + "Excel file cannot be uploaded.";
							sb.append("row -" + (rowCount + 1) + ": Sector is empty .");
							sb.append("\r\n");
							check = false;
						}
						
						if (!checkData(quotHeader.getSector()).isEmpty()) {
							String seexisr = quotationDAO.getcheckportisexists(quotHeader.getSector(), quotHeader.getPod());
							if ("".equals(seexisr)) {
								quantityAlert = "<li> row " + (rowCount + 1) + " : " + quotHeader.getPod() + " POD is not available  under sector "
										+ quotHeader.getSector() + " Excel file cannot be uploaded.";
								check = false;

								sb.append("row -" + (rowCount + 1) + " : " + quotHeader.getPod() + " POD is not available  under sector "
										+ quotHeader.getSector() + " Excel file cannot be uploaded.");
								sb.append("\r\n");

							}
						}
						
						if(!checkData(quotHeader.getTermsofshipment()).equals("FI/FO") && !checkData(quotHeader.getTermsofshipment()).equals("FIFO") && !checkData(quotHeader.getTermsofshipment()).equals("CY/FO") && !checkData(quotHeader.getTermsofshipment()).equals("FI/CY")
								&& !checkData(quotHeader.getTermsofshipment()).equals("FI/HK") && !checkData(quotHeader.getTermsofshipment()).equals("HK/FO")
								&& !checkData(quotHeader.getTermsofshipment()).equals("HK/CY") && !checkData(quotHeader.getTermsofshipment()).equals("CY/HK") && !checkData(quotHeader.getTermsofshipment()).equals("CY/CY")
							&& !checkData(quotHeader.getTermsofshipment()).equals("FI/TK")  && !checkData(quotHeader.getTermsofshipment()).equals("TK/FO") && !checkData(quotHeader.getTermsofshipment()).equals("TK/CY") 
								&& !checkData(quotHeader.getTermsofshipment()).equals("HK/TK") && !checkData(quotHeader.getTermsofshipment()).equals("TK/HK")
								&& !checkData(quotHeader.getTermsofshipment()).equals("CY/TK")) {

							quantityAlert = "<li> row- " + (rowCount + 1) + " : TERM OF SHIPMENT Wrong .Please upload correct Shipment Terms . " + "Excel file cannot be uploaded.";

							sb.append(" row -" + (rowCount + 1) + " : TERM OF SHIPMENT Wrong .Please upload correct Shipment Terms ");
							sb.append("\r\n");
						}
						if(checkData(quotHeader.getTermsofshipment()).equals("FI/FO")){
							quotHeader.setTermsofshipment("FIFO");
						}
						
						boolean quoboo = quotationDAO.getcheckQuotationTypeexists(quotHeader.getQuotationType());
						if (!quoboo) {
							quantityAlert = "<li> row " + (rowCount + 1) + " :Quotation Type is not available " + "Excel file cannot be uploaded.";
							check = false;
							sb.append(" row -" + (rowCount + 1) + " : Quotation Type is not available ");
							sb.append("\r\n");

						}
						
						
						
						if(checkData(quotHeader.getQuotationType()).equalsIgnoreCase("ONEOFF")
								&&  (checkData(quotHeader.getVessel()).isEmpty() ||  checkData(quotHeader.getVoyage()).isEmpty())){
							quantityAlert =   " Add voyage and vessel for ONEOFF Quot Type . Excel file cannot be uploaded.";
							check = false;

							sb.append(" row- " + (rowCount + 1) + " : "+ quotHeader.getVessel() + "Add voyage and vessel for ONEOFF Quot Type.");
							sb.append("\r\n");
						}
						
						if (quotHeader.getSector().equals("SPM") && d20 == 0.0 && d40 == 0.0 && d45 == 0.0 && m20 == 0.0 && m40 == 0.0 && m45 == 0.0) {
                            quantityAlert = "ETS charges is Empty. ETS Surcharge Mandatory for all SPM Sectors. Excel file cannot be uploaded.";
						    sb.append(" row- ").append(rowCount + 1).append(" ETS charges is Empty. ETS Surcharge Mandatory for all SPM Sectors. Excel file cannot be uploaded.") .append("\r\n");
						}
						
						quotHeader.setDataOfIssue(formatter.format(new Date()));
						List detaillist = new ArrayList();
						QuotationBean details = new QuotationBean();
						HashMap map1 = new HashMap();
						map1.put("pol", quotHeader.getPol());
						map1.put("pod", quotHeader.getPod());
						map1.put("service", quotHeader.getSector());
						map1.put("subValidfroms", quotHeader.getValidFrom());
						map1.put("subValidTos", quotHeader.getValidTo());
						map1.put("subValidfrom", quotHeader.getValidFrom());
						map1.put("subValidTo", quotHeader.getValidTo());
						map1.put("payer", quotHeader.getPayerCode());
						map1.put("termsofshipment", quotHeader.getTermsofshipment());
						map1.put("remarks", quotHeader.getRemarks());
						map1.put("handson", handson);
						map1.put("trans", false);
						detaillist.add(map1);
						ArrayList chargesdlist = new ArrayList();
						HashMap mapchardtl = new HashMap();
						mapchardtl.put("chargesDetails", detaillist);
						chargesdlist.add(mapchardtl);

						ArrayList chargeslist = new ArrayList();
						HashMap mapchar = new HashMap();
						mapchar.put("charges", chargesdlist);
						chargeslist.add(mapchar);

						quotHeader.setCharges(chargesdlist);

						headerList.add(quotHeader);
						
							
						// System.out.println(quantityAlert);
						if (quantityAlert == null || quantityAlert.isEmpty()) {
							String count = "";
							String location = userDetails.getCompanyCode();
							System.out.println(location);
							// System.out.println(location);
							if (location.equals("C0001")) {
								count = quotationDAO.checkOldQuotation(quotHeader.getValidFrom(), quotHeader.getRemarks(), quotHeader.getTermsofshipment(), quotHeader.getPol(),
										quotHeader.getPod(), quotHeader.getPayerCode(), quotHeader.getMloCode(), quotHeader.getQuotationType(), quotHeader.getValidTo(),
										quotHeader.getVessel(), quotHeader.getVoyage(), quotHeader.getSector(), false);
							} else if (!location.equals("C0001")) {
								if (!checkData(quotHeader.getQuotationType()).equals("ONEOFF")) {
									count = quotationDAO.SINOldQuotation(quotHeader.getValidFrom(), quotHeader.getRemarks(), quotHeader.getTermsofshipment(), quotHeader.getPol(),
											quotHeader.getPod(), quotHeader.getPayerCode(), quotHeader.getMloCode(), quotHeader.getQuotationType(), null, quotHeader.getVessel(),
											quotHeader.getVoyage(), quotHeader.getSector(), quotHeader.getValidFrom(), quotHeader.getValidTo(), "N", false);

								}
							}

							if(quotHeader.getWoNo()!=null && !quotHeader.getWoNo().isEmpty()) {
								quotHeader.setLocation(location);
								quotHeader.setText(count+"~"+rowCount);
								headerWOList.add(quotHeader);	
							}else if( quotHeader.getSector()!=null && (quotHeader.getSector().matches("STS|SPM") && quotHeader.getMloCode().equals("C00234")) ){
								quotHeader.setLocation(location);
								quotHeader.setText(count+"~"+rowCount);
								headerhapSpmStsSamePOLList.add(quotHeader);	
							}else {
								headerList.add(quotHeader);
								crrCreate(quotHeader, sb, count, rowCount);
							}
							
						} else {
							sb.append(" ------------------------------------------- ");
							sb.append("\r\n");
						}
						
						

					}
				}

			}
			
			
		/////iterate and group the port pairs/////
		String wono = "";
		for (int j = 0; j < headerWOList.size(); j++) {
			QuotationBean quotHeader1 = (QuotationBean) headerWOList.get(j);
			for (int i = headerWOList.size() - 1; i >= 0; i--) {
				QuotationBean quotHeader2 = (QuotationBean) headerWOList.get(i);
				if (quotHeader1.getWoNo().equals(quotHeader2.getWoNo()) && quotHeader1.getMloCode().equals(quotHeader2.getMloCode())
						&& quotHeader1.getPayerCode().equals(quotHeader2.getPayerCode()) && quotHeader1.getQuotationType().equals(quotHeader2.getQuotationType())
						&& quotHeader1.getSector().equals(quotHeader2.getSector()) && quotHeader1.getTermsofshipment().equals(quotHeader2.getTermsofshipment()) && i != j) {
					HashMap map1 = (HashMap) quotHeader1.getCharges().get(0);
					HashMap map2 = (HashMap) quotHeader2.getCharges().get(0);
					ArrayList chargesDetails = (ArrayList) map1.get("chargesDetails");
					ArrayList chargesDetails2 = (ArrayList) map2.get("chargesDetails");
					for (int k = 0; k < chargesDetails2.size(); k++) {
						HashMap objchargesDetails = (HashMap) chargesDetails2.get(k);
						chargesDetails.add(objchargesDetails);
					}
					headerWOList.remove(i);
				}
			}
		}
		
		for (int j = 0; j < headerhapSpmStsSamePOLList.size(); j++) {
			QuotationBean quotHeader1 = (QuotationBean) headerhapSpmStsSamePOLList.get(j);
			for (int i = headerhapSpmStsSamePOLList.size() - 1; i >= 0; i--) {
				QuotationBean quotHeader2 = (QuotationBean) headerhapSpmStsSamePOLList.get(i);
				if (quotHeader1.getPol().equals(quotHeader2.getPol()) && quotHeader1.getMloCode().equals(quotHeader2.getMloCode())
						&& quotHeader1.getPayerCode().equals(quotHeader2.getPayerCode()) && quotHeader1.getQuotationType().equals(quotHeader2.getQuotationType())
						&& quotHeader1.getSector().equals(quotHeader2.getSector()) && quotHeader1.getTermsofshipment().equals(quotHeader2.getTermsofshipment()) && i != j) {
					HashMap map1 = (HashMap) quotHeader1.getCharges().get(0);
					HashMap map2 = (HashMap) quotHeader2.getCharges().get(0);
					ArrayList chargesDetails = (ArrayList) map1.get("chargesDetails");
					ArrayList chargesDetails2 = (ArrayList) map2.get("chargesDetails");
					for (int k = 0; k < chargesDetails2.size(); k++) {
						HashMap objchargesDetails = (HashMap) chargesDetails2.get(k);
						chargesDetails.add(objchargesDetails);
					}
					headerhapSpmStsSamePOLList.remove(i);
				}
			}
		}
		///// iterate end///

		//// same wo CRR insert/////
		for (int j = 0; j < headerWOList.size(); j++) {
			QuotationBean quotHeader1 = (QuotationBean) headerWOList.get(j);
			crrCreate(quotHeader1, sb, quotHeader1.getText().split("~")[0], Integer.parseInt(quotHeader1.getText().split("~")[1]));
		}
		
		for (int j = 0; j < headerhapSpmStsSamePOLList.size(); j++) {
			QuotationBean quotHeader1 = (QuotationBean) headerhapSpmStsSamePOLList.get(j);
			crrCreate(quotHeader1, sb, quotHeader1.getText().split("~")[0], Integer.parseInt(quotHeader1.getText().split("~")[1]));
		}
			
			alertMsg = sb.toString();
			
			DateFormat FILE_DATE_FORMAT = new SimpleDateFormat("dd_MM_yyyy_HHmmss");

			String filepath = ConfigurationProps.slotMessageFilesPath+ "/Quotation";
			String path = filepath +"/" + FILE_DATE_FORMAT.format(new Date()) + "_" + file.getOriginalFilename();
			String l_str_file_out = filepath + "/" + FILE_DATE_FORMAT.format(new Date()) + "_bulkuploadresultNew.txt";
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();

			File convFile = new File(path);

			 FileOutputStream fos = new FileOutputStream(convFile);
			 fos.write(file.getBytes());
			 fos.close();
			 writeExcel(alertMsg,l_str_file_out);
			
			// /System.out.println(headerList);
			
			// System.out.println(alertMsg);
			/*
			 * if (quantityAlert == null) { for (int i = 0; i <
			 * headerList.size(); i++) { System.out.println(headerList.get(i));
			 * 
			 * QuotationBean bean = (QuotationBean) headerList.get(i);
			 * 
			 * quotationDAO.saveQuotationHeader(bean); }
			 * 
			 * alertMsg = "Excel file uploaded successfully"; }
			 */

		} catch (Exception e) {
			e.printStackTrace();
			alertMsg = alertMsg+ " Please check error:"+ e.getMessage();
		}
		
		return alertMsg;
	}
	
	private void writeExcel(String alert, String l_str_file_out) {
		
		FileOutputStream fileOut = null;
		
		try {
			File file = new File(l_str_file_out);

			// if file doesnt exists, then create it
			if (!file.exists()) {
				file.createNewFile();
			}

			FileWriter fw = new FileWriter(file.getAbsoluteFile());
			BufferedWriter bw = new BufferedWriter(fw);
			bw.write(alert);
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
	@Override
	public List<QuotationBean> getPayer(String mlocode) {
		return quotationDAO.getPayer(mlocode);
	}

	@Override
	public List getPayerFromPort(QuotationBean bean) {
		return quotationDAO.getPayerFromPort(bean);
	}

	@Override
	public List<QuotationBean> getPayementCenter() {
		return quotationDAO.getPayementCenter();
	}

	@Override
	public List getPerviousQuotation(QuotationBean bean) {
		return quotationDAO.getPerviousQuotation(bean);
	}

	@Override
	public boolean sendMail(String quotationNo,String Emails, String Path) {
		boolean result = false;
		try {
			Email email = new Email();

			Path = ConfigurationProps.quotationFilesPath;
			List<QuotationBean> list = quotationDAO.getQuotationSummary(quotationNo);

			StringBuffer sb = new StringBuffer();

			sb.append("<html><body>" + "<table style='border-collapse: collapse;    width: 100%;' border=\"1\">");
			sb.append("<tr style='background: rgb(211, 190, 214)'>");

			sb.append("<th style=\"border: 1px solid black;\">Quotation No</th>");
			sb.append("<th style=\"border: 1px solid black;\">Issue Date</th>");
			sb.append("<th style=\"border: 1px solid black;\">Customer</th>");
			sb.append("<th style=\"border: 1px solid black;\">Currency</th>");
			sb.append("<th style=\"border: 1px solid black;\">Quotation Type</th>");
			sb.append("<th style=\"border: 1px solid black;\">Vessel</th>");
			sb.append("<th style=\"border: 1px solid black;\">Voyage</th>");
			sb.append("</tr>");
			String mlocode = "";
			for (QuotationBean bean : list) {
				mlocode = bean.getMlo();
				sb.append("<tr >");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(quotationNo) + "</td>");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getDataOfIssue()) + "</td>");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getMloCode()) + "<br>" + checkData(bean.getAddress()) + "</td>");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getCurrencyCode()) + "</td>");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getQuotationType().toUpperCase()) + "</td>");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getVessel()) + "</td>");
				sb.append("<td style=\"border: 1px solid black;\">" + checkData(bean.getVoyage()) + "</td>");
				sb.append("</tr>");

				for (int i = 0; i < bean.getCharges().size(); i++) {

					QuotationBean chargedetails = (QuotationBean) bean.getCharges().get(i);
					for (int c = 0; c < chargedetails.getChargesDetails().size(); c++) {
						sb.append("<tr style='background: rgb(184, 200, 214)'>");

						sb.append("<th style=\"border: 1px solid black;\">SECTOR</th>");
						sb.append("<th style=\"border: 1px solid black;\">FROM PORT</th>");
						sb.append("<th style=\"border: 1px solid black;\">TO PORT</th>");
						sb.append("<th style=\"border: 1px solid black;\">PAYER</th>");
						sb.append("<th style=\"border: 1px solid black;\">VALID FROM</th>");
						sb.append("<th style=\"border: 1px solid black;\">VALID TILL</th>");
						sb.append("<th style=\"border: 1px solid black;\">REMARKS</th>");
						sb.append("</tr>");

						QuotationBean details = (QuotationBean) chargedetails.getChargesDetails().get(c);
						sb.append("<tr>");
						sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getSectorName()) + "</td>");
						sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getPol()) + "</td>");
						sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getPod()) + "</td>");
						sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getPayerCode()) + "" + checkData(bean.getAddress())
								+ "</td>");
						sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getValidFrom()) + "</td>");
						sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getValidTill()) + "</td>");
						sb.append("<td style=\"border: 1px solid black;\">" + checkData(details.getRemarks()) + "</td>");
						sb.append("</tr>");

						sb.append("<tr  style='background: rgb(230, 206, 221)'>");

						sb.append("<th style=\"border: 1px solid black;\">TYPE OF CHARGES	</th>");
						sb.append("<th style=\"border: 1px solid black;\">M20</th>");
						sb.append("<th style=\"border: 1px solid black;\">M40</th>");
						sb.append("<th style=\"border: 1px solid black;\">M45</th>");
						sb.append("<th style=\"border: 1px solid black;\">D20</th>");
						sb.append("<th style=\"border: 1px solid black;\">D40</th>");
						sb.append("<th style=\"border: 1px solid black;\">D45</th>");
						sb.append("</tr>");

						System.out.println(details.getHandson());

						for (int h = 0; h < details.getHandson().size(); h++) {

							HashMap map = (HashMap) details.getHandson().get(h);
							sb.append("<tr>");
							sb.append("<td style=\"border: 1px solid black;\" >" + map.get("Type") + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("M20") + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("M40") + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("M45") + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("D20") + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("D40") + "</td>");
							sb.append("<td style=\"border: 1px solid black;\" align=\"right\">" + map.get("D45") + "</td>");

						}
					}

				}

			}

		
			
			
			
//			String toAdd = quotationDAO.getCustomerEmail(mlocode); 
//			System.out.println("toAdd" + toAdd);
//			 
//			if (!checkData(toAdd).isEmpty() && checkData(toAdd).indexOf(",") != -1) {
//				toAdd = toAdd ;
//			}
//			String[] to = toAdd.split(",");
			


			String from = "support@paragondynamics.in";
			
			if (from == null || from.trim().isEmpty()) {
			    result = false;
			    return result;
			}

			if (Emails == null || Emails.trim().isEmpty()) {
			    result = false;
			    return result;
			}

			String[] emailList = Emails.split(",");

			List<String> validEmails = new ArrayList<>();

			for (String mail : emailList) {
			    if (mail != null && !mail.trim().isEmpty()) {
			        validEmails.add(mail.trim());
			    }
			}

			if (validEmails.isEmpty()) {
			    result = false;
			    return result;
			}
			
//			email.setFromEmailAddress(from);
//			email.setToEmailAddress(to);
			email.setFromEmailAddress(from);
			email.setToEmailAddress(validEmails.toArray(new String[0]));
			
			Set<String> emailSet = new HashSet<>();

			String[] existingEmails = email.getToEmailAddress();
			if (existingEmails != null) {
			    emailSet.addAll(Arrays.asList(existingEmails));
			}

			emailSet.add("rashmi@marsaocean.com");
			emailSet.add("rensha@marsaocean.com");
			emailSet.add("makhdoom@marsaocean.com");
			emailSet.add("linton@marsaocean.com");
			emailSet.add("reshmi@marsaocean.com");

			email.setToEmailAddress(emailSet.toArray(new String[0]));
			
			String[] bccMail = { "support@paragondynamics.in" };
			email.setBccEmailAddress(bccMail);
			sb.append("</table></body></html>");

			email.setSubject("Quotation:" + quotationNo);
			email.setBodyText("Quotation Details");

//			 email.setBodyHtml(sb.toString());

			BufferedWriter bw = new BufferedWriter(new FileWriter(Path + "//" + quotationNo + ".html"));
			bw.write(sb.toString());
			bw.close();

			if (!"".equals(from) && emailList.length > 0) {
				MailUtility.sendMail(email, Path + "//" + quotationNo + ".html");
				result = true;
			}
			
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}

	@Override
	public List<QuotationBean> selectQuoation(QuotationBean quotationBean) {

		return quotationDAO.selectQuoation(quotationBean);
	}

	@Override
	public String saveQuotationHeader(QuotationResultBean lQuotationBean) {

		return quotationDAO.saveQuotationHeader(lQuotationBean);
	}

	@Override
	public String updateExtendQuot(QuotationResultBean lQuotationBean) {
		return quotationDAO.updateExtendQuot(lQuotationBean);
	}

	@Override
	public List<QuotationBean> saveAsQuotationSummary(String quotation) {
		return quotationDAO.saveAsQuotationSummary(quotation);
	}

	@Override
	public List<QuotationBean> getPayer(QuotationBean bean) {
		return quotationDAO.getPayer(bean);
	}

	@Override
	public List<QuotationBean> rateCheck(QuotationBean quotationBean) {
		// TODO Auto-generated method stub
		return quotationDAO.rateCheck(quotationBean);
	}

	@Override
	public void insertFiles(String quotationNumber, String filename, String path) {
		  quotationDAO.insertFiles(quotationNumber,filename,path);
		
	}
	@Override
	public QuotationResultBean checkDuplicatQuot(QuotationBean lQuotationBean){
		QuotationResultBean bean=new QuotationResultBean();
		try{
		ArrayList tableData = lQuotationBean.getCharges();
		String alert="";
		for (int i = 0; i < tableData.size(); i++) {
			HashMap map = (HashMap) tableData.get(i);
			ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
			QuotationPortPairBean portpair = new QuotationPortPairBean();
			for (int j = 0; j < chargesDetails.size(); j++) {
				int k = j;			   
				HashMap objchargesDetails = (HashMap) chargesDetails.get(j);
				ArrayList handsonData = (ArrayList) objchargesDetails.get("handson"); 	 
			 
					String isTrans =(Boolean) objchargesDetails.get("trans")? "Y" : "N";
					alert= quotationDAO.SINOldQuotation(checkData((String) objchargesDetails.get("subValidTo")),
				 			checkData(String.valueOf(objchargesDetails.get("remarks"))),
				 			checkData((String) objchargesDetails.get("termsofshipment")),checkData((String) objchargesDetails.get("pol")),
				 					checkData((String) objchargesDetails.get("pod")),checkData((String) objchargesDetails.get("payer"))
				 			,lQuotationBean.getMloCode(),lQuotationBean.getQuotationType(),lQuotationBean.getQuotationNo(),
				 			lQuotationBean.getVessel(),lQuotationBean.getVoyage(),(String) objchargesDetails.get("service"),checkData((String) objchargesDetails.get("subValidfrom")),
				 			checkData((String) objchargesDetails.get("subValidTo")),isTrans,lQuotationBean.isAllinrate());

			 
				
				  
			 
				}
			}
		bean.setSuccess(true);
		if(alert!=null && !alert.isEmpty()){
			bean.setSuccess(false);
			bean.setMessage(alert);
		}
		}catch(Exception e){
			bean.setSuccess(false);
			bean.setMessage(e.getMessage());
		}
		return bean;
	
	}
	
	@Override
	public void generateExcel(QuotationBean bean, String filepath, String fileNme) {
	
		
		String Formcode = "F3817";
		String Exporttype=".xlsx";
		String ExportName="Transhipment quotation";
		
		try {
			
			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Report");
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

			/*Row row = sheet1.createRow(0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("Quotation For Mlo's");*/
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 48));
			getQuotationReportHeadings(sheet1, wb);

			Row Row = null;
			int rowIndx = 2;
			
			
			List<Map<String, Object>> rows = quotationDAO.generateExcel(bean);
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
				cell.setCellValue(checkData(String.valueOf(rowdb.get("pol"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("pod"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mloName"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("payername"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("m20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("m40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("m45"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("d20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("d40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("d45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("r20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("r40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("r45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imcom20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imcom40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imcom45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imcod20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imcod40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imcod45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco51d20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco51d40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco51d45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cbrd20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cbrd40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cbrd45"))));
				cell.setCellStyle(cellStyle1);
				

				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcm20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcm40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcm45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcd20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcd40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcd45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCUMQRm20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCUMQRm40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCUMQRm45"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCUMQd20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCUMQRd20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCUMQRd45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCHMDm20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCHMDm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCHMDm45"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCHMDd20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCHMDd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCHMDd45"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCDOHd20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCDOHd40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCDOHd45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsd45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsm45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("flexid20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("flexid40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("flexid45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oog20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oog40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oog45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ri20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ri40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ri45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("overweightd20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("overweightd40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("overweightd45"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("rated20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("rated40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("rated45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crsrm20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crsrm40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crsrm45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crsrd20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crsrd40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crsrd45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("odod20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("odod40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("odod45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mtmonid20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mtmonid40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mtmonid45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsm20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsm40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsd20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsd40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsd45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafd20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafd40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafd45"))));
				cell.setCellStyle(cellStyle1);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafm20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafm40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafm45"))));
				cell.setCellStyle(cellStyle1);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bbothcm20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bbothcm40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bbothcm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bbothcd20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bbothcd40"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bbothcd45"))));
				cell.setCellStyle(cellStyle1);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("agfeem20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("agfeem40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("agfeem45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("agfeed20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("agfeed40"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("agfeed45"))));
				cell.setCellStyle(cellStyle1);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tchrgm20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tchrgm40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tchrgm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tchrgd20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tchrgd40"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tchrgd45"))));
				cell.setCellStyle(cellStyle1);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("caim20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("caim40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("caim45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("caid20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("caid40"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("caid45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssm20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssd20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssd45"))));
				cell.setCellStyle(cellStyle1);
				
				/*cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrid20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrid40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrid45"))));
				cell.setCellStyle(cellStyle1);*/
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrim20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrim40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrim45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrid20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrid40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrid45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbod20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbod40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbod45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbom20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbom40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbom45"))));
				cell.setCellStyle(cellStyle1);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaod20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaod40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaod45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaom20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaom40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaom45"))));
				cell.setCellStyle(cellStyle1);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrd45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrm45"))));
				cell.setCellStyle(cellStyle1);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpad20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpad40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpad45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpam20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpam40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpam45"))));
				cell.setCellStyle(cellStyle1);
				//----------------------------------------------
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eud20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eud40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eud45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eum20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eum40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eum45"))));
				cell.setCellStyle(cellStyle1);
				//----------------------------------------------
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("validfrom"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("validtill"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("sector"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("remarks"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("quotation_type"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("termsofshipment"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("vessel"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("voyage"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("quotationNo"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("quotation_dt"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("subslot"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mlocategory"))));
				cell.setCellStyle(cellStyle1);
				
				rowIndx++;
			}
				
			
			sheet1.setDefaultColumnWidth(20);
			
			String fName = "/"+fileNme+".xlsx";
			String fileName = filepath + fName;

			FileOutputStream fileOut = new FileOutputStream(fileName);

			wb.write(fileOut);
			fileOut.close();
			
			
			/*List<Map<String, Object>> list=quotationDAO.generateExcel(bean);
			if (list.size() == 0) {
				Map<String, Object> map=new HashMap<>();
				list.add(map);
			}
			
			 if (list.size() > 0) {
				String fName = "/"+fileNme+".xlsx";
				String fileName = filepath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
			
				
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("POL","POD","COMPANY_SHORT_NAME","PAYER","OF-M20","OF-M40","OF-M45","OF-D20","OF-D40","OF-45",	
							"OF-R20","OF-R40","OF-R45","IMCO-M20","IMCO-M40","IMCO-M45","IMCO-D20","IMCO-D40","IMCO-D45","IMCO 5.1 / 5.2 D20","IMCO 5.1 / 5.2 D40",
							"IMCO 5.1 / 5.2 D45","CBR-D20","CBR-D40","CBR-D45","EWRI-D20","EWRI-D40","EWRI-D45","PHC-M20","PHC-M40","PHC-M45",	
							"PHC-D20","PHC-D40","PHC-D45","THC UMQ D20","THC UMQ D40","THC UMQ D45","THC HMD D20","THC HMD D40","THC HMD D45","THC DOH D20","THC DOH D40","THC DOH D45","CRS-D20","CRS-D40","CRS-D45","FLEXICHARGES-D20","FLEXICHARGES-D40",
							"FLEXICHARGES-D45","OOG-D20","OOG-D40","OOG-D45","RI-D20","RI-D40","RI-D45","OVERWEIGHT-D20","OVERWEIGHT-D40","OVERWEIGHT-D45","RATE-D20","RATE-D40","RATE-D45","CRSRM-20","CRSRM-40","CRSRM-45","CRSR-D20","CRSR-D40","CRSR-D45","ODO-D20","ODO-D40",
							"ODO-D45","MT MONI D20","MT MONI D40","MT MONI D45","ECRS D20","ECRS D40","ECRS D45","BAF D20","BAF D40","BAF D45","VALID_FROM","VALID_TILL",
							"SECTOR","REMARKS","QUOTATION TYPE","TERMS OF SHIPMENT","VESSEL","VOYAGE","Quotation","Quotation DT","Sub Slot","CUSTOMER CATEGORY" );
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "pol,pod,mloName,payername,m20,m40,m45,d20,d40,d45,r20,r40,r45,imcom20,imcom40,imcom45,imcod20,imcod40,"
							+ "imcod45,imco51d20,imco51d40,imco51d45,cbrd20,cbrd40,cbrd45,ewrid20,ewrid40,ewrid45,phcm20,phcm40,phcm45,phcd20,"
							+ "phcd40,phcd45,THCUMQd20, THCUMQRd20,  THCUMQRd45,THCHMDd20,       THCHMDd40, THCHMDd45, THCDOHd20, THCDOHd40,  THCDOHd45,     crsd20,crsd40,crsd45,flexid20,flexid40,flexid45,oog20,oog40,oog45,ri20,ri40,ri45,overweightd20,overweightd40,overweightd45,rated20,rated40,rated45,"
							+ "crsrm20,crsrm40,crsrm45,crsrd20,crsrd40,crsrd45,odod20,odod40,odod45, mtmonid20,mtmonid40,mtmonid45,ecrsd20,ecrsd40,ecrsd45,bafd20,bafd40,bafd45,validfrom,validtill,sector,"
							+ "remarks,quotation_type,termsofshipment,vessel,voyage,quotationNo,quotation_dt,subslot,mlocategory", os);
				} catch (Exception e) {
				}
			}*/
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (Exception e) {

			e.printStackTrace();
		}

		
	}
	
	
	//exportexcelNew
	
	
	
	@Override
	public void generateExcelThc(QuotationBean bean, String filepath, String fileNme) {
		String Formcode = "F0147";
		String Exporttype=".xlsx";
		String ExportName="Quotation_THC";
		try {
			
			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Report");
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

			/*Row row = sheet1.createRow(0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("Quotation For Mlo's");*/
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 48));
			getQuotationReportHeadingsThc(sheet1, wb);

			Row Row = null;
			int rowIndx = 2;
			
			
			List<Map<String, Object>> rows = quotationDAO.generateExcelThc(bean);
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
				cell.setCellValue(checkData(String.valueOf(rowdb.get("pol"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("pod"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mloName"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("payername"))));
				cell.setCellStyle(cellStyle1);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("validfrom"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("validtill"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("sector"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("remarks"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("quotation_type"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("termsofshipment"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("vessel"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("voyage"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("quotationNo"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("quotation_dt"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("subslot"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mlocategory"))));
				cell.setCellStyle(cellStyle1);
				
				
				
				
					
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCUMQRm20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCUMQRm40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCUMQRm45"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCUMQd20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCUMQRd20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCUMQRd45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCHMDm20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCHMDm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCHMDm45"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCHMDd20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCHMDd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCHMDd45"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCDOHd20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCDOHd40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("THCDOHd45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbod20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbod40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbod45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbom20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbom40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbom45"))));
				cell.setCellStyle(cellStyle1);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaod20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaod40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaod45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaom20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaom40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaom45"))));
				cell.setCellStyle(cellStyle1);
				
				//////new thc surcharges////////
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimd45"))));
				cell.setCellStyle(cellStyle1);
				
				////oogthc////
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcoogd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcoogd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcoogd45"))));
				cell.setCellStyle(cellStyle1);
				
				////reefer thc////
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcrfd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcrfd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcrfd45"))));
				cell.setCellStyle(cellStyle1);
				
				////TS thc CMB////
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctscmbm20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctscmbm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctscmbm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctscmbd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctscmbd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctscmbd45"))));
				cell.setCellStyle(cellStyle1);
				
				////////OTFR IN GAUGE///
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcotinm20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcotinm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcotinm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcotind20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcotind40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcotind45"))));
				cell.setCellStyle(cellStyle1);
				
				////////THC AT IQKAZ///
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thckazm20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thckazm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thckazm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thckazd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thckazd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thckazd45"))));
				cell.setCellStyle(cellStyle1);
				
				////////IMCO THC AT IQKAZ///
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimkazm20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimkazm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimkazm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimkazd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimkazd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimkazd45"))));
				cell.setCellStyle(cellStyle1);
				
			//////REEFER THC IQKAZ////
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcrfkazd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcrfkazd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcrfkazd45"))));
				cell.setCellStyle(cellStyle1);
				
			//////OOG THC IQKAZ////
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcoogkazd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcoogkazd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcoogkazd45"))));
				cell.setCellStyle(cellStyle1);
				
			//////OT/FR THC IQKAZ////
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcotfrkazm20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcotfrkazm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcotfrkazm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcotfrkazd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcotfrkazd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcotfrkazd45"))));
				cell.setCellStyle(cellStyle1);
				
				////////THC SHANGHAI/////
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcsham20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcsham40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcsham45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcshad20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcshad40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcshad45"))));
				cell.setCellStyle(cellStyle1);
				
				////////THC DACHANBAY/////
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcdcbm20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcdcbm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcdcbm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcdcbd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcdcbd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcdcbd45"))));
				cell.setCellStyle(cellStyle1);
				
				////////THC XIAM//////////
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcxmnm20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcxmnm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcxmnm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcxmnd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcxmnd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcxmnd45"))));
				cell.setCellStyle(cellStyle1);
								
				
				////////THC IMCO+OOG/////
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimogm20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimogm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimogm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimogd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimogd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcimogd45"))));
				cell.setCellStyle(cellStyle1);
				
				
				////////THC RF IMCO/////
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcrfimm20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcrfimm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcrfimm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcrfimd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcrfimd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcrfimd45"))));
				cell.setCellStyle(cellStyle1);
				
				//ETS charges
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsm45"))));
				cell.setCellStyle(cellStyle1);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsd20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsd45"))));
				cell.setCellStyle(cellStyle1);
				
				
				/*cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("validfrom"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("validtill"))));
				cell.setCellStyle(cellStyle1);*/
				

				/*cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("sector"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("remarks"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("quotation_type"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("termsofshipment"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("vessel"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("voyage"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("quotationNo"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("quotation_dt"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("subslot"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mlocategory"))));
				cell.setCellStyle(cellStyle1);*/
				
				rowIndx++;
			}
				
			
			sheet1.setDefaultColumnWidth(20);
			
			String fName = "/"+fileNme+".xlsx";
			String fileName = filepath + fName;

			FileOutputStream fileOut = new FileOutputStream(fileName);

			wb.write(fileOut);
			fileOut.close();
			
			
			/*List<Map<String, Object>> list=quotationDAO.generateExcel(bean);
			if (list.size() == 0) {
				Map<String, Object> map=new HashMap<>();
				list.add(map);
			}
			
			 if (list.size() > 0) {
				String fName = "/"+fileNme+".xlsx";
				String fileName = filepath + fName;
				System.out.println(fileName);
				WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
				workbook.createSheet("Report", 0);
				workbook.write();
				workbook.close();
			
				
				try (OutputStream os = new FileOutputStream(fileName)) {
					List<String> headers = Arrays.asList("POL","POD","COMPANY_SHORT_NAME","PAYER","OF-M20","OF-M40","OF-M45","OF-D20","OF-D40","OF-45",	
							"OF-R20","OF-R40","OF-R45","IMCO-M20","IMCO-M40","IMCO-M45","IMCO-D20","IMCO-D40","IMCO-D45","IMCO 5.1 / 5.2 D20","IMCO 5.1 / 5.2 D40",
							"IMCO 5.1 / 5.2 D45","CBR-D20","CBR-D40","CBR-D45","EWRI-D20","EWRI-D40","EWRI-D45","PHC-M20","PHC-M40","PHC-M45",	
							"PHC-D20","PHC-D40","PHC-D45","THC UMQ D20","THC UMQ D40","THC UMQ D45","THC HMD D20","THC HMD D40","THC HMD D45","THC DOH D20","THC DOH D40","THC DOH D45","CRS-D20","CRS-D40","CRS-D45","FLEXICHARGES-D20","FLEXICHARGES-D40",
							"FLEXICHARGES-D45","OOG-D20","OOG-D40","OOG-D45","RI-D20","RI-D40","RI-D45","OVERWEIGHT-D20","OVERWEIGHT-D40","OVERWEIGHT-D45","RATE-D20","RATE-D40","RATE-D45","CRSRM-20","CRSRM-40","CRSRM-45","CRSR-D20","CRSR-D40","CRSR-D45","ODO-D20","ODO-D40",
							"ODO-D45","MT MONI D20","MT MONI D40","MT MONI D45","ECRS D20","ECRS D40","ECRS D45","BAF D20","BAF D40","BAF D45","VALID_FROM","VALID_TILL",
							"SECTOR","REMARKS","QUOTATION TYPE","TERMS OF SHIPMENT","VESSEL","VOYAGE","Quotation","Quotation DT","Sub Slot","CUSTOMER CATEGORY" );
					Context context = new Context();
					context.putVar("subLedger", list);
					SimpleExporter exporter = new SimpleExporter();
					exporter.gridExport(headers, list, "pol,pod,mloName,payername,m20,m40,m45,d20,d40,d45,r20,r40,r45,imcom20,imcom40,imcom45,imcod20,imcod40,"
							+ "imcod45,imco51d20,imco51d40,imco51d45,cbrd20,cbrd40,cbrd45,ewrid20,ewrid40,ewrid45,phcm20,phcm40,phcm45,phcd20,"
							+ "phcd40,phcd45,THCUMQd20, THCUMQRd20,  THCUMQRd45,THCHMDd20,       THCHMDd40, THCHMDd45, THCDOHd20, THCDOHd40,  THCDOHd45,     crsd20,crsd40,crsd45,flexid20,flexid40,flexid45,oog20,oog40,oog45,ri20,ri40,ri45,overweightd20,overweightd40,overweightd45,rated20,rated40,rated45,"
							+ "crsrm20,crsrm40,crsrm45,crsrd20,crsrd40,crsrd45,odod20,odod40,odod45, mtmonid20,mtmonid40,mtmonid45,ecrsd20,ecrsd40,ecrsd45,bafd20,bafd40,bafd45,validfrom,validtill,sector,"
							+ "remarks,quotation_type,termsofshipment,vessel,voyage,quotationNo,quotation_dt,subslot,mlocategory", os);
				} catch (Exception e) {
				}
			}*/
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (Exception e) {

			e.printStackTrace();
		}

		
	}
	
	
	
	@Override
	public void generateExcelCRR(QuotationBean bean, String filepath, String fileNme) {
		String Formcode = "F0147";
		String Exporttype=".xlsx";
		String ExportName="QuotationForCRRupload";
		
         try {
			
			Workbook wb = new XSSFWorkbook();
			Sheet sheet1 = wb.createSheet("Report");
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

			/*Row row = sheet1.createRow(0);
			cell = row.createCell((short) 0);
			cell.setCellStyle(style2);
			cell.setCellValue("Quotation For Mlo's");*/
			sheet1.addMergedRegion(new CellRangeAddress(0, (short) 0, 0, (short) 48));
			getQuotationReportHeadingsCRR(sheet1, wb);

			Row Row = null;
			int rowIndx = 2;
			
			
			List<Map<String, Object>> rows = quotationDAO.generateExcelCRR(bean);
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
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mloName"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("payername"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("sector"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("vessel"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("voyage"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("pol"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("pod"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("quotation_type"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("termsofshipment"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("validFrom"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("validTill"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("m20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("m40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("m45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("d20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("d40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("d45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("r20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("r40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("r45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imcom20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imcom40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imcom45"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imcod20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imcod40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imcod45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco51m20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco51m40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco51m45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco51d20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco51d40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("imco51d45"))));
				cell.setCellStyle(cellStyle1);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oog20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oog40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oog45"))));
				cell.setCellStyle(cellStyle1);
				
				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsm20"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsm40"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsm450"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsmD20"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsmD40"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsmD45"))));
//				cell.setCellStyle(cellStyle1);

//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("oogqty1"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("oograte1"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("oogqty2"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("oograte2"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("oogqty3"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("oograte3"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("overweightm20"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("overweightm40"))));
//				cell.setCellStyle(cellStyle1);
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("overweightm45"))));
//				cell.setCellStyle(cellStyle1);
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("overweightd20"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("overweightd40"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("overweightd45"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("ratem20"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("ratem40"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("ratem45"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("rated20"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("rated40"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("rated45"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("crsrm20"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("crsrm40"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("crsrm45"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("crsrd20"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("crsrd40"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("crsrd45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("flexim20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("flexim40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("flexim45"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("flexid20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("flexid40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("flexid45"))));
				cell.setCellStyle(cellStyle1);
				

//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("odom20"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("odom40"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("odom45"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("odod20"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("odod40"))));
//				cell.setCellStyle(cellStyle1);
//				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("odod45"))));
//				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("remarks"))));
				cell.setCellStyle(cellStyle1);
				

//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcpayername"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcjeapayer"))));
//				cell.setCellStyle(cellStyle1);
//				
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcuqrpayer"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcqahmdpayer"))));
				cell.setCellStyle(cellStyle1);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bbothcm20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bbothcm40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bbothcm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bbothcd20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bbothcd40"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bbothcd45"))));
				cell.setCellStyle(cellStyle1);
				
				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("agfeem20"))));
//				cell.setCellStyle(cellStyle1);
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("agfeem40"))));
//				cell.setCellStyle(cellStyle1);
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("agfeem45"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("agfeed20"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("agfeed40"))));
//				cell.setCellStyle(cellStyle1);				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("agfeed45"))));
//				cell.setCellStyle(cellStyle1);
//				
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("tchrgm20"))));
//				cell.setCellStyle(cellStyle1);
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("tchrgm40"))));
//				cell.setCellStyle(cellStyle1);
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("tchrgm45"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("tchrgd20"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("tchrgd40"))));
//				cell.setCellStyle(cellStyle1);				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("tchrgd45"))));
//				cell.setCellStyle(cellStyle1);
//				
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("caim20"))));
//				cell.setCellStyle(cellStyle1);
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("caim40"))));
//				cell.setCellStyle(cellStyle1);
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("caim45"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("caid20"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("caid40"))));
//				cell.setCellStyle(cellStyle1);				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("caid45"))));
//				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafm20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafm40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafd20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafd40"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("bafd45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssm20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssm45"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssd20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("lssd45"))));
				cell.setCellStyle(cellStyle1);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrim20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrim40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrim45"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrid20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrid40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ewrid45"))));
				cell.setCellStyle(cellStyle1);
				
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsm20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsm45"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsd20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrsd45"))));
				cell.setCellStyle(cellStyle1);
				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbod20"))));
//				cell.setCellStyle(cellStyle1);				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbod40"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbod45"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbom20"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbom40"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcningbom45"))));
//				cell.setCellStyle(cellStyle1);
//				
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaod20"))));
//				cell.setCellStyle(cellStyle1);				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaod40"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaod45"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaom20"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaom40"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("thctaom45"))));
//				cell.setCellStyle(cellStyle1);
//				
//				/////CGRS SURCHARGE///
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsd20"))));
//				cell.setCellStyle(cellStyle1);				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsd40"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsd45"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsm20"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsm40"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("cgrsm45"))));
//				cell.setCellStyle(cellStyle1);
//				
//				/////ECR SURCHARGE///
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrd20"))));
//				cell.setCellStyle(cellStyle1);				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrd40"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrd45"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrm20"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrm40"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("ecrm45"))));
//				cell.setCellStyle(cellStyle1);
//
//				/////TPA SURCHARGE///
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpad20"))));
//				cell.setCellStyle(cellStyle1);				
//
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpad40"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpad45"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpam20"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpam40"))));
//				cell.setCellStyle(cellStyle1);
//				
//				cell = Row.createCell((short) colIndx++);
//				cell.setCellValue(checkData(String.valueOf(rowdb.get("tpam45"))));
//				cell.setCellStyle(cellStyle1);

				/////EMPTY MONITORING FEE///
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mtmonid20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mtmonid40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mtmonid45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mtmonim20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mtmonim40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("mtmonim45"))));
				cell.setCellStyle(cellStyle1);

				/////PHC AT UMMQASR///
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcd45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcm45"))));
				cell.setCellStyle(cellStyle1);

				/////IPA ADDITIONAL STEVEDORING CHARGES///
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ipaascd20"))));
				cell.setCellStyle(cellStyle1);				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ipaascd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ipaascd45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ipaascm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ipaascm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ipaascm45"))));
				cell.setCellStyle(cellStyle1);
				
				//ETS charges
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsm45"))));
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsd20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("etsd45"))));
				cell.setCellStyle(cellStyle1);
				
				//fuel
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eum20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eum40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eum45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eud20"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eud40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("fuel_eud45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("email"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("woNo"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("containertype"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tank_surm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tank_surm40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tank_surm45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tank_surd20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tank_surd40"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("tank_surd45"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("quotationNo"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("subshortName"))));
				cell.setCellStyle(cellStyle1);
				
				rowIndx++;
			}
				
			
			sheet1.setDefaultColumnWidth(20);
			
			String fName = "/"+fileNme+".xlsx";
			String fileName = filepath + fName;

			FileOutputStream fileOut = new FileOutputStream(fileName);

			wb.write(fileOut);
			fileOut.close();
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (Exception e) {

			e.printStackTrace();
		}

		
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
		
		int index=0;

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("COMPANY_SHORT_NAME");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PAYER");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-D20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-D40");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-d45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-R20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-R40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-R45");

		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-M20");

		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-M40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-M45");
		
	
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-D20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-D45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue(" IMCO 5.1 / 5.2 D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue(" IMCO 5.1 / 5.2 D40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue(" IMCO 5.1 / 5.2 D45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CBR-D20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CBR-D40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CBR-D45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC-M20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC-M40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC-M45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC-D20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC-D40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC UMQ M20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC UMQ M40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC UMQ M45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC UMQ D20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC UMQ D40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC UMQ D45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC HMD M20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC HMD M40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC HMD M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC HMD D20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC HMD D40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC HMD D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DOH D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DOH D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DOH D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CGRS-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CGRS-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CGRS-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CGRS-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CGRS-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CGRS-D45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXICHARGES-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXICHARGES-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXICHARGES-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RI-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RI-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RI-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OVERWEIGHT-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OVERWEIGHT-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OVERWEIGHT-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RATE-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RATE-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RATE-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRSRM-20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRSRM-40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRSRM-45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRSR-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRSR-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRSR-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODO-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODO-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODO-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("MT MONI D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("MT MONI D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("MT MONI D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BBOTHC M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BBOTHC M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BBOTHC M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BBOTHC D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BBOTHC D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BBOTHC D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("AGFEE M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("AGFEE M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("AGFEE M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("AGFEE D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("AGFEE D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("AGFEE D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TLYCHRGS M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TLYCHRGS M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TLYCHRGS M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TLYCHRGS D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TLYCHRGS D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TLYCHRGS D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CLEAN&INS M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CLEAN&INS M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CLEAN&INS M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CLEAN&INS D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CLEAN&INS D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CLEAN&INS D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS-D45");

		/*cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI-D20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI-D40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI-D45");*/

		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI-D45");
		
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT NINGBO-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT NINGBO-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT NINGBO-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT NINGBO-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT NINGBO-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT NINGBO-M45");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT TAO-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT TAO-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT TAO-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT TAO-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT TAO-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT TAO-M45");
		

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECR-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECR-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECR-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECR-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECR-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECR-M45");
		

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TPA-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TPA-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TPA-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TPA-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TPA-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TPA-M45");
		
		/*cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF D45");
		*/
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID_FROM");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID_TILL");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("SECTOR");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("REMARKS");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOTATION TYPE");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TERMS OF SHIPMENT");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VESSEL");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VOYAGE");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Quotation");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Quotation DT");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Sub Slot");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CUSTOMER CATEGORY");
	}
	
	
	//excelexport Thc heading
	
	
	private void getQuotationReportHeadingsThc(Sheet sheet1, Workbook wb) {
		Row row1 = sheet1.createRow(1);
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String location=userDetails.getCompanyCode();
		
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
		
		int index=0;

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("COMPANY_SHORT_NAME");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PAYER");
		
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID_FROM");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID_TILL");
		
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("SECTOR");
		
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("REMARKS");
		
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOTATION TYPE");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TERMS OF SHIPMENT");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VESSEL");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VOYAGE");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Quotation");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Quotation DT");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("Sub Slot");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CUSTOMER CATEGORY");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC UMQ M20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC UMQ M40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC UMQ M45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC UMQ D20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC UMQ D40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC UMQ D45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC HMD M20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC HMD M40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC HMD M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC HMD D20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC HMD D40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC HMD D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DOH D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DOH D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DOH D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT NINGBO-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT NINGBO-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT NINGBO-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT NINGBO-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT NINGBO-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT NINGBO-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT TAO-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT TAO-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT TAO-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT TAO-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT TAO-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC AT TAO-M45");
		
		///////new THC ADDED////
		/////IMCO THC///
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO THC-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO THC-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO THC-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO THC-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO THC-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO THC-D45");
		
		////OOG THC
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG THC-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG THC-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG THC-D45");
		
		///////REEFER THC////
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RFR THC-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RFR THC-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RFR THC-D45");
		
		
		////T/s CMB THC////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CMB THC-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CMB THC-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CMB THC-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CMB THC-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CMB THC-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CMB THC-D45");
		
		////////OTFR IN GAUGE///
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC OTFRIN-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC OTFRIN-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC OTFRIN-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC OTFRIN-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC OTFRIN-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC OTFRIN-D45");
	
		
		////////THC at IQkAZ///
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC KAZ-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC KAZ-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC KAZ-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC KAZ-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC KAZ-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC KAZ-D45");
		
		////////IMCO THC IQKAZ
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IM THCKAZ-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IM THCKAZ-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IM THCKAZ-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IM THCKAZ-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IM THCKAZ-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IM THCKAZ-D45");
		
		//////REEFER THC IQKAZ////
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RF THCKAZ-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RF THCKAZ-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RF THCKAZ-D45");
		
		
		//////OOG THC IQKAZ////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG THCKAZ-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG THCKAZ-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG THCKAZ-D45");
		
		//////OT/FR THC IQKAZ////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC OTFR KAZ-M20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC OTFR KAZ-M40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC OTFR KAZ-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC OTFR KAZ-D20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC OTFR KAZ-D40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC OTFR KAZ-D45");
			
		////////THC SHANGHAI/////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC SHA-M20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC SHA-M40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC SHA-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC SHA-D20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC SHA-D40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC SHA-D45");
			
		////////THC DACHANBAY/////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DCB-M20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DCB-M40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DCB-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DCB-D20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DCB-D40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC DCB-D45");
			
		////////THC XIAM/////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC XMN-M20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC XMN-M40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC XMN-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC XMN-D20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC XMN-D40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC XMN-D45");
			
		////////THC IMCO+OOG/////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC IMCOOG-M20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC IMCOOG-M40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC IMCOOG-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC IMCOOG-D20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC IMCOOG-D40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC IMCOOG-D45");
			
		////////THC RF IMCO/////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC RFIMCO-M20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC RFIMCO-M40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC RFIMCO-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC RFIMCO-D20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC RFIMCO-D40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC RFIMCO-D45");
		
		
		//ETS charges
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-M20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-M40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-D20");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-D40");
			
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-D45");
		
	}
	
	
	
	private void getQuotationReportHeadingsCRR(Sheet sheet1, Workbook wb) {
		Row row1 = sheet1.createRow(1);
		
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		String location=userDetails.getCompanyCode();
		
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
		
		int index=0;

		org.apache.poi.ss.usermodel.Cell cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CUSTOMER");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PAYER");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("SECTOR");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VESSEL");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VOYAGE");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("POL");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("POD");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOTATION TYPE");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TERMS OF SHIPMENT");
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID FROM");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("VALID TILL");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-M20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-M40");

		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-M45");

		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-D20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-D40");
		
	
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-D45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-R20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-R40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OF-R45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-M20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-M40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-M45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-D20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-D40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IMCO-D45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue(" IMCO 5.1 / 5.2 M20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue(" IMCO 5.1 / 5.2 M40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue(" IMCO 5.1 / 5.2 M45");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue(" IMCO 5.1 / 5.2 D20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue(" IMCO 5.1 / 5.2 D40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue(" IMCO 5.1 / 5.2 D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-D45");
		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CRS-M20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CRS-M40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CRS-M45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CRS-D20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CRS-D40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CRS-D45");


//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("OOG-QTY1");
//
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("OOG-CHARGE1");
//
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("OOG-QTY2");
//
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("OOG-CHARGE2");
//
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("OOG-QTY3");
//
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("OOG-CHARGE3");
//
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("OWS-M20");
//
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("OWS-M40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("OWS-M45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("OWS-D20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("OWS-D40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("OWS-D45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("RRS-M20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("RRS-M40");
//
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("RRS-M45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("RRS-D20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("RRS-D40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("RRS-D45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CRS-M20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CRS-M40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CRS-M45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CRS-D20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CRS-D40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CRS-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXI-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXI-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXI-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXI-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXI-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FLEXI-D45");
		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("ODO-M20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("ODO-M40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("ODO-M45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("ODO-D20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("ODO-D40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("ODO-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("REMARKS");
		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("PHC PAYER");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THC JEA PAYER");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THC UQR PAYER");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THC QAHMD Payer");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BBOTHC M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BBOTHC M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BBOTHC M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BBOTHC D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BBOTHC D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BBOTHC D45");
		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("AGFEE M20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("AGFEE M40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("AGFEE M45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("AGFEE D20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("AGFEE D40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("AGFEE D45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("TLYCHRGS M20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("TLYCHRGS M40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("TLYCHRGS M45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("TLYCHRGS D20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("TLYCHRGS D40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("TLYCHRGS D45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CLEAN&INS M20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CLEAN&INS M40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CLEAN&INS M45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CLEAN&INS D20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CLEAN&INS D40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CLEAN&INS D45");
		
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("BAF D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("LSS D45");
		
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EWRI D45");
				
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ECRS D45");
		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THC AT NINGBO-D20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THC AT NINGBO-D40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THC AT NINGBO-D45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THC AT NINGBO-M20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THC AT NINGBO-M40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THC AT NINGBO-M45");
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THC AT TAO-D20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THC AT TAO-D40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THC AT TAO-D45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THC AT TAO-M20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THC AT TAO-M40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("THC AT TAO-M45");
//		
//		////CGRS SURCHARGE/////
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CGRS D20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CGRS D40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CGRS D45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CGRS M20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CGRS M40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("CGRS M45");
//
//		////ECR SURCHARGE/////
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("ECR D20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("ECR D40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("ECR D45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("ECR M20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("ECR M40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("ECR M45");
//
//		////TPA SURCHARGE/////
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("TPA D20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("TPA D40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("TPA D45");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("TPA M20");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("TPA M40");
//		
//		cell = row1.createCell((short) index++);
//		cell.setCellStyle(style5);
//		cell.setCellValue("TPA M45");

		////MT CONTAINER MONITORING FEE	(or) MT-HANDLING/////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("MT-HANDLING D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("MT-HANDLING D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("MT-HANDLING D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("MT-HANDLING M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("MT-HANDLING M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("MT-HANDLING M45");

		////PHC AT UMMQASR (or) UMQ PHC/////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC AT UMMQASR D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC AT UMMQASR D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC AT UMMQASR D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC AT UMMQASR M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC AT UMMQASR M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC AT UMMQASR M45");

		////IPA ADDITIONAL STEVEDORING CHARGES (or) IPAASC/////
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IPAASC D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IPAASC D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IPAASC D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IPAASC M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IPAASC M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("IPAASC M45");
		
		//ETS charges
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-M20");
					
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-M40");
					
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-D20");
					
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-D40");
					
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ETS SURCHARGE-D45");
		
		//fuel charges
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU SURCHARGE-M20");
					
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU SURCHARGE-M40");
					
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU SURCHARGE-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU SURCHARGE-D20");
					
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU SURCHARGE-D40");
					
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("FUEL_EU SURCHARGE-D45");
				
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("EMAIL");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("WO NO");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("SPECIAL CONDITIONS");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TANK SURCHARGE-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TANK SURCHARGE-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TANK SURCHARGE-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TANK SURCHARGE-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TANK SURCHARGE-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("TANK SURCHARGE-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("QUOTATION NO");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("SUB SLOT");
		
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
	public void verifyFlag(String quotationNumber, String flag) {
		quotationDAO.verifyFlag(quotationNumber, flag);
	}

	@Override
	public List<QuotationBean> getSlot() {
		// TODO Auto-generated method stub
		return quotationDAO.getSlot();
	}

	@Override
	public QuotationResultBean tradeNotice(TradeNotice tradeNotice, HttpServletRequest request) {
		QuotationResultBean result =new QuotationResultBean();
		try{
			StringBuffer sb=new StringBuffer();
			StringBuffer sb1=new StringBuffer();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();	
			Email email = new Email();
			email.setFromEmailAddress("appsupport@marsaocean.com");		
			String arr[]=tradeNotice.getCustomer().split(",");
			for (int i = 0; i < arr.length; i++) {
				TradeNotice newtradeNotice = quotationDAO.getEmailList(arr[i]);
				if (!checkData(newtradeNotice.getEmailId()).isEmpty()) {
					email.setSubject(tradeNotice.getSubject().toUpperCase() + " - " + newtradeNotice.getCustomer());
					String[] mailid = (newtradeNotice.getEmailId() + ",appsupport@marsaocean.com").split(",");
					email.setToEmailAddress(mailid);
					email.setBodyHtml(tradeNotice.getMailcontent());
					newtradeNotice.setMailcontent(tradeNotice.getMailcontent());
					if (userId.equals("M001")) {
						email.setToEmailAddress(new String[] { "support@paragondynamics.in" });
					}
					try {
						newtradeNotice.setCustomer(tradeNotice.getCustomer());
						newtradeNotice.setSubject(tradeNotice.getSubject());
						quotationDAO.insertTradeNotice(newtradeNotice);
					} catch (Exception e) {
						result.setSuccess(false);
						return result;
					}
					try{
						MailUtility.sendMail(email, "");
					}catch(Exception e){
						e.printStackTrace();
						sb1.append(arr[i]+"-"+Arrays.toString(email.getToEmailAddress()) );
					}
					
					System.out.println("trade notice mail-" + Arrays.toString(email.getToEmailAddress()));
				} else {
					sb.append(newtradeNotice.getCustomer() + ",");
					sb.append("\n");
				}
			}
		result.setSuccess(true);
		if(!checkData(sb.toString()).isEmpty()){
			result.setMessage(" Email Id not updated for below customers."+sb.toString());
			result.setSuccess(false);	
		}
		if(!checkData(sb1.toString()).isEmpty()){
			System.out.println("Mailing Issue Found For-"+sb1.toString());
			result.setMessage("Mailing Issue Found For-"+sb1.toString());
			result.setSuccess(false);	
		}
		
		}catch(Exception e){
			result.setSuccess(false);	
		}
		return result;
	}
	
	
	@Override
	public QuotationResultBean tradeNoticeDraft(TradeNotice tradeNotice, HttpServletRequest request) {
		QuotationResultBean result =new QuotationResultBean();
		try{
			StringBuffer sb=new StringBuffer(); 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();	
		Email email = new Email();
 	 
		email.setFromEmailAddress("appsupport@marsaocean.com"); 		 
		String arr[]=tradeNotice.getCustomer().split(",");
		for(int i=0;i<arr.length;i++){			
		TradeNotice  newtradeNotice=  quotationDAO.getEmailList(arr[i]);
		if(!checkData(newtradeNotice.getEmailId()).isEmpty()){
 		email.setSubject("DRAFT"+" - "+newtradeNotice.getCustomer());		
		String[] mailid=("appsupport@marsaocean.com").split(","); 
		email.setToEmailAddress(mailid);		
		email.setBodyHtml(tradeNotice.getMailcontent());
		newtradeNotice.setMailcontent(tradeNotice.getMailcontent());
		if(userId.equals("M001")){
 			email.setToEmailAddress(new String[]{"support@paragondynamics.in"});
		}
 		try{
 			newtradeNotice.setCustomer(tradeNotice.getCustomer());
 			newtradeNotice.setSubject(tradeNotice.getSubject());
 			quotationDAO.insertTradeNoticedraft(newtradeNotice );
		}catch(Exception e){
			result.setSuccess(false);	
			return result;
		}
		MailUtility.sendMail(email, "");	
			
		}else{
			sb.append(newtradeNotice.getCustomer() +",");
			sb.append("\n");
		}
		}
		result.setSuccess(true);
		if(!checkData(sb.toString()).isEmpty()){
			result.setMessage(" Email Id not updated for below customers."+sb.toString());
			result.setSuccess(false);	
		}
		
		}catch(Exception e){
			result.setSuccess(false);	
		}
		return result;
	}
	
	
	@Override
	public QuotationResultBean tradeNotice1(TradeNotice tradeNotice, HttpServletRequest request) {
		QuotationResultBean result =new QuotationResultBean();
		try{
			StringBuffer sb=new StringBuffer(); 
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();	
		Email email = new Email();
 	 
		email.setFromEmailAddress("appsupport@marsaocean.com"); 		 
		String arr[]=tradeNotice.getCusCode().split(",");
		for(int i=0;i<arr.length;i++){			
		TradeNotice  newtradeNotice=  quotationDAO.getEmailList(arr[i]);
		if(!checkData(newtradeNotice.getEmailId()).isEmpty()){		
		email.setSubject(tradeNotice.getSubject().toUpperCase()+" - "+newtradeNotice.getCustomer());		
		String[] mailid=(newtradeNotice.getEmailId()+",appsupport@marsaocean.com").split(","); 
		email.setToEmailAddress(mailid);		
		if(userId.equals("M001")){
 			email.setToEmailAddress(new String[]{"support@paragondynamics.in"});
		}
 		try{
 	    newtradeNotice.setId(tradeNotice.getId());
 	   TradeNotice  tradeNoticeMailContent =   quotationDAO.getMailContent(newtradeNotice);
 	    email.setBodyHtml(tradeNoticeMailContent.getMailcontent());
		quotationDAO.insertTradeNotice1(newtradeNotice );
		}catch(Exception e){
			result.setSuccess(false);	
			return result;
		}
		MailUtility.sendMail(email, "");	
			
		}else{
			sb.append(newtradeNotice.getCustomer() +",");
			sb.append("\n");
		}
		}
		result.setSuccess(true);
		if(!checkData(sb.toString()).isEmpty()){
			result.setMessage(" Email Id not updated for below customers."+sb.toString());
			result.setSuccess(false);	
		}
		
		}catch(Exception e){
			result.setSuccess(false);	
		}
		return result;
	}

	@Override
	public List<TradeNotice> getTradeNotice() {
		// TODO Auto-generated method stub
		return quotationDAO.getTradeNotice();
	}

	@Override
	public List<TradeNotice> getTradeNoticeDraft() {
		// TODO Auto-generated method stub
		return quotationDAO.getTradeNoticeDraft();
	}

	@Override
	public boolean checkPayerLinkStatus(String mloCode, String payerCode, String pol, String fpod) {
		return quotationDAO.checkPayerLinkStatus(mloCode,payerCode, pol, fpod);
	}

	@Override
	public void excelExportAll(QuotationBean bean, String filepath, String fileNme) {

		XSSFWorkbook workbook = new XSSFWorkbook();
		System.out.println(new Date());
		try{
			List<Map<String, Object>> row = quotationDAO.generateExcelwoZerovaluedCols(bean);
			List<String> zerocols = quotationDAO.generateExcelAllChargesZerovaluedCols(bean);	
	        Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.WHITE.index);
			font1.setFontHeightInPoints((short) 10);
			
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Comic Sans MS");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 10);
			
	        XSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style13 = workbook.createCellStyle();
			my_style13.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style13.setAlignment(my_style13.ALIGN_CENTER);		
			HSSFWorkbook hwb = new HSSFWorkbook();
			HSSFPalette palette = hwb.getCustomPalette();

			HSSFColor myColor = palette.findSimilarColor(0, 153, 153);

			short palIndex = myColor.getIndex();

			my_style13.setFillForegroundColor(palIndex);		
			my_style13.setFillPattern(my_style13.SOLID_FOREGROUND);
			
			XSSFCellStyle styAlgnLft = workbook.createCellStyle();
			styAlgnLft.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setAlignment(styAlgnLft.ALIGN_LEFT);
			
			XSSFCellStyle styAlgnRht = workbook.createCellStyle();
			styAlgnRht.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setAlignment(styAlgnRht.ALIGN_RIGHT);
			styAlgnRht.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			
			/////////
			
			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight( (short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints( (short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight( (short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints( (short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			
			/////////
			

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style1.setFont(font1);
			
			XSSFCellStyle my_style11 = workbook.createCellStyle();
			my_style11.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style11.setAlignment(my_style.ALIGN_CENTER);
			my_style11.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			my_style11.setFillPattern(my_style.SOLID_FOREGROUND);
		
			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
			subHeaderStyle.setFont(font3);
			
			XSSFCellStyle my_style12 = workbook.createCellStyle();
			my_style12.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style12.setAlignment(my_style.ALIGN_CENTER);
			my_style12.setFillForegroundColor(HSSFColor.TAN.index);
			my_style12.setFillPattern(my_style.SOLID_FOREGROUND);
		
			XSSFCellStyle my_style_sub = workbook.createCellStyle();
			my_style_sub.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style_sub.setAlignment(my_style.ALIGN_LEFT);
			my_style_sub.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			my_style_sub.setFillPattern(my_style.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style10.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style10.setFillForegroundColor(HSSFColor.CORAL.index);
			my_style10.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style10.setFillPattern(my_style.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			

			XSSFCellStyle my_style22 = workbook.createCellStyle();
			my_style22.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style22.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_style22.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style22.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style22.setFillForegroundColor(HSSFColor.GREEN.index);
			
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style5.setFont(font2);
			
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			int record1=0;
			
			XSSFSheet excelSheet1 = workbook.createSheet("Report");
		int gstHeaderSize=10;
			
			
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			 
			Row rowSGST = excelSheet1.createRow(record1++);
			rowSGST.setHeight((short) 350);
			setExcelMainHeader1(excelSheet1, my_style,gstHeaderSize,"All Charges");
			
			setExcelHeader2(excelSheet1, my_style13, row,zerocols);
			setListValues(excelSheet1, styAlgnLft,my_style1,my_style11,my_style12,styAlgnRht, row,my_style_sub,subHeaderStyle, my_style2, my_style3, totalStyle, totalStyle1,zerocols);
			
			
			
//			for (int i = 0; i < 20; i++) {
//				excelSheet1.autoSizeColumn(i);
//			}
			
			String sFileUrl = writeExcel1(workbook, filepath,fileNme);
//			res.setSuccess(true);
		
			}catch(Exception e){
				e.printStackTrace();
			}
//			return res;
		}
	
	private void setExcelMainHeader1(XSSFSheet excelSheet, XSSFCellStyle my_style,Integer size,String header) {
		
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short)100);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 2, 0, 24));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(header);
		cell.setCellStyle(my_style);
		 
	}
	
	private void setExcelHeader2(XSSFSheet excelSheet, XSSFCellStyle my_style1,
			List<Map<String, Object>>  reportHeader, List<String> zerocols) {
		try {
			Row row = excelSheet.createRow((short) 5);
			row.setHeight((short) 350);
//			for (int i = 0; i < 20; i++) {
//				excelSheet.autoSizeColumn(i);
//			}
			int j=0;
			for (Map<String, Object> map : reportHeader) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                	if(!zerocols.contains(entry.getKey())) {
                		////excluding zeroed columns///
                		Cell cell = row.createCell(j);
    					cell.setCellStyle(my_style1);
    					cell.setCellValue(entry.getKey().toUpperCase());
    					excelSheet.autoSizeColumn(j);
                        j++;
                	}else {
                		Cell cell = row.createCell(j);
    					cell.setCellStyle(my_style1);
    					cell.setCellValue(entry.getKey().toUpperCase());
    					excelSheet.autoSizeColumn(j);
                        j++;
                	}
                }
                break;
            }
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String writeExcel1(XSSFWorkbook myWorkBook, String path,String fileName) {

        Date currentDate = new Date();
    	String sOutFile = path +"/"+ fileName;
		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url =sOutFile;
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
				System.out.println(new Date());
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return url;
	}
	
	private void setListValues(XSSFSheet excelSheet, XSSFCellStyle alignLeft,XSSFCellStyle my_style1, XSSFCellStyle my_style11, XSSFCellStyle my_style12,XSSFCellStyle alignRight,
			 List<Map<String, Object>> reportHeader,XSSFCellStyle my_style_sub,XSSFCellStyle subHeaderStyle,XSSFCellStyle my_style2,XSSFCellStyle my_style3,XSSFCellStyle totalStyle,XSSFCellStyle totalStyle1, List<String> zerocols) {
						
					try {
						int record = 6;
						String pod = "";
						int j = 0;
						HashMap<String,String> tmpMap = new HashMap();
						HashMap<String,String> finalMap = new HashMap();
						Map<String, Object> mapfin = new HashMap<>(); 
						for (Map<String, Object> map : reportHeader) {
							mapfin = map;
							Row row = excelSheet.createRow((short) record);
							j = 0;
							boolean color1 = false;
							boolean color2 = false;
							int k = 0;
							int m = 0;
							for (Map.Entry<String, Object> entry : map.entrySet()) {
								if(!zerocols.contains(entry.getKey())) {
									if (entry.getValue() != null) {
										Cell cell = row.createCell(j);

										if (color1) {
											cell.setCellStyle(my_style11);
										} else if (color2) {
											cell.setCellStyle(my_style12);
										} else {
											cell.setCellStyle(alignLeft);
										}
										cell.setCellValue(entry.getValue().toString());
//										excelSheet.autoSizeColumn(j);
										j++;

									} else {
										Cell cell = row.createCell(j);

										if (color1) {
											cell.setCellStyle(my_style11);
										} else if (color2) {
											cell.setCellStyle(my_style12);
										} else {
											cell.setCellStyle(alignLeft);
										}
										cell.setCellValue("-");
//										excelSheet.autoSizeColumn(j);
										j++;
									}
								}else {
									if (entry.getValue() != null) {
										Cell cell = row.createCell(j);

										if (color1) {
											cell.setCellStyle(my_style11);
										} else if (color2) {
											cell.setCellStyle(my_style12);
										} else {
											cell.setCellStyle(alignLeft);
										}
										cell.setCellValue(entry.getValue().toString());
//										excelSheet.autoSizeColumn(j);
										j++;

									} else {
										Cell cell = row.createCell(j);

										if (color1) {
											cell.setCellStyle(my_style11);
										} else if (color2) {
											cell.setCellStyle(my_style12);
										} else {
											cell.setCellStyle(alignLeft);
										}
										cell.setCellValue("-");
//										excelSheet.autoSizeColumn(j);
										j++;
									}
								}

							}
							record = record + 1;
						}
						
						
					} catch (Exception e) {
						e.printStackTrace();
					}
				}


	@Override
	public List<QuotationBean> validSearchQuoation(QuotationBean quotationBean) {
		// TODO Auto-generated method stub
		return quotationDAO.validSearchQuoation(quotationBean);
	}


	@Override
	public void saveExcel(QuotationBean bean, String filepath, String fileNme) {
		// TODO Auto-generated method stub
		XSSFWorkbook workbook = new XSSFWorkbook();
		System.out.println(new Date());
		try{
			List<Map<String, Object>> row = quotationDAO.generateExcel1(bean);
			List<String> zerocols = quotationDAO.generateExcel2(bean);	
	        Font font1 = workbook.createFont();
			font1.setFontHeight((short) 200);
			font1.setFontName("Arial");
			font1.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font1.setColor(HSSFColor.WHITE.index);
			font1.setFontHeightInPoints((short) 10);
			
			Font font2 = workbook.createFont();
			font2.setFontHeight((short) 200);
			font2.setFontName("Comic Sans MS");
			font2.setColor(HSSFColor.BLACK.index);
			font2.setFontHeightInPoints((short) 10);
			
	        XSSFCellStyle my_style = workbook.createCellStyle();
			my_style.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style.setAlignment(my_style.ALIGN_CENTER);
			my_style.setFillForegroundColor(HSSFColor.WHITE.index);
			my_style.setFillPattern(my_style.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style13 = workbook.createCellStyle();
			my_style13.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style13.setAlignment(my_style13.ALIGN_CENTER);		
			HSSFWorkbook hwb = new HSSFWorkbook();
			HSSFPalette palette = hwb.getCustomPalette();

			HSSFColor myColor = palette.findSimilarColor(0, 153, 153);

			short palIndex = myColor.getIndex();

			my_style13.setFillForegroundColor(palIndex);		
			my_style13.setFillPattern(my_style13.SOLID_FOREGROUND);
			
			XSSFCellStyle styAlgnLft = workbook.createCellStyle();
			styAlgnLft.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnLft.setAlignment(styAlgnLft.ALIGN_LEFT);
			
			XSSFCellStyle styAlgnRht = workbook.createCellStyle();
			styAlgnRht.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderRight(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderTop(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			styAlgnRht.setAlignment(styAlgnRht.ALIGN_RIGHT);
			styAlgnRht.setDataFormat(HSSFDataFormat.getBuiltinFormat("#,##0.00"));
			
			
			/////////
			
			XSSFCellStyle totalStyle = workbook.createCellStyle();
			Font font3 = workbook.createFont();
			font3.setFontHeight( (short) 200);
			font3.setFontName("Arial");
			font3.setColor(HSSFColor.BLACK.index);
			font3.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font3.setFontHeightInPoints( (short) 10);

			totalStyle.setFont(font3);
			totalStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle.setAlignment(XSSFCellStyle.ALIGN_LEFT);

			XSSFCellStyle totalStyle1 = workbook.createCellStyle();
			Font font4 = workbook.createFont();
			font4.setFontHeight( (short) 200);
			font4.setFontName("Arial");
			font4.setColor(HSSFColor.BLACK.index);
			font4.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font4.setFontHeightInPoints( (short) 10);

			totalStyle1.setFont(font4);
			totalStyle1.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderRight(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setBorderTop(XSSFCellStyle.BORDER_THIN);
			totalStyle1.setAlignment(XSSFCellStyle.ALIGN_RIGHT);
			
			/////////
			

			XSSFCellStyle my_style1 = workbook.createCellStyle();
			my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style1.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style1.setAlignment(my_style.ALIGN_CENTER);
			my_style1.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
			my_style1.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style1.setFont(font1);
			
			XSSFCellStyle my_style11 = workbook.createCellStyle();
			my_style11.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style11.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style11.setAlignment(my_style.ALIGN_CENTER);
			my_style11.setFillForegroundColor(HSSFColor.LIGHT_YELLOW.index);
			my_style11.setFillPattern(my_style.SOLID_FOREGROUND);
		
			XSSFCellStyle subHeaderStyle = workbook.createCellStyle();
			subHeaderStyle.setBorderLeft(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderRight(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderTop(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setBorderBottom(XSSFCellStyle.BORDER_THIN);
			subHeaderStyle.setAlignment(XSSFCellStyle.ALIGN_CENTER);
			subHeaderStyle.setFillForegroundColor(HSSFColor.YELLOW.index);
			subHeaderStyle.setFillPattern(subHeaderStyle.SOLID_FOREGROUND);
			subHeaderStyle.setFont(font3);
			
			XSSFCellStyle my_style12 = workbook.createCellStyle();
			my_style12.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style12.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style12.setAlignment(my_style.ALIGN_CENTER);
			my_style12.setFillForegroundColor(HSSFColor.TAN.index);
			my_style12.setFillPattern(my_style.SOLID_FOREGROUND);
		
			XSSFCellStyle my_style_sub = workbook.createCellStyle();
			my_style_sub.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			my_style_sub.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style_sub.setAlignment(my_style.ALIGN_LEFT);
			my_style_sub.setFillForegroundColor(HSSFColor.GREY_40_PERCENT.index);
			my_style_sub.setFillPattern(my_style.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style10 = workbook.createCellStyle();
			my_style10.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style10.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style10.setFillBackgroundColor(IndexedColors.BLACK.getIndex());
			my_style10.setFillForegroundColor(HSSFColor.CORAL.index);
			my_style10.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style10.setFillPattern(my_style.SOLID_FOREGROUND);
			
			XSSFCellStyle my_style2 = workbook.createCellStyle();
			my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);
			

			XSSFCellStyle my_style22 = workbook.createCellStyle();
			my_style22.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style22.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style22.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			my_style22.setFillPattern(my_style.SOLID_FOREGROUND);
			my_style22.setFillBackgroundColor(IndexedColors.WHITE.getIndex());
			my_style22.setFillForegroundColor(HSSFColor.GREEN.index);
			
			XSSFCellStyle my_style5 = workbook.createCellStyle();
			my_style5.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			my_style5.setFont(font2);
			
			XSSFCellStyle my_style4 = workbook.createCellStyle();
			my_style4.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style4.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style4.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			XSSFCellStyle my_style3 = workbook.createCellStyle();
			my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
			my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);
			int record1=0;
			
			XSSFSheet excelSheet1 = workbook.createSheet("Quotations");
		int gstHeaderSize=10;
			
			
			Font font = workbook.createFont();
			font.setFontHeight((short) 200);
			font.setFontName("Arial");
			font.setBoldweight(Font.BOLDWEIGHT_BOLD);
			font.setColor(HSSFColor.BLACK.index);
			font.setFontHeightInPoints((short) 15);
			my_style.setFont(font);
			 
			Row rowSGST = excelSheet1.createRow(record1++);
			rowSGST.setHeight((short) 350);
			
			if (bean.isItsexport())
			{
				setExcelMainHeader3(excelSheet1, my_style,gstHeaderSize,"Selected Quotations");

			}
			else
			{
				setExcelMainHeader3(excelSheet1, my_style,gstHeaderSize,"Valid Quotations");
			}
			
			setExcelHeader4(excelSheet1, my_style13, row,zerocols);
			setListValues1(excelSheet1, styAlgnLft,my_style1,my_style11,my_style12,styAlgnRht, row,my_style_sub,subHeaderStyle, my_style2, my_style3, totalStyle, totalStyle1,zerocols);
			
			
			
//			for (int i = 0; i < 20; i++) {
//				excelSheet1.autoSizeColumn(i);
//			}
			
			String sFileUrl = writeExcel2(workbook, filepath,fileNme);
//			res.setSuccess(true);
		
			}catch(Exception e){
				e.printStackTrace();
			}
//			return res;
		}
   
	private void setExcelMainHeader3(XSSFSheet excelSheet, XSSFCellStyle my_style,Integer size,String header) {
		
		Row row = excelSheet.createRow((short) 0);
		row.setHeight((short)100);
		excelSheet.addMergedRegion(new CellRangeAddress(0, 2, 0, 18));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue(header);
		cell.setCellStyle(my_style);
		 
	}
	
	private void setExcelHeader4(XSSFSheet excelSheet, XSSFCellStyle my_style1,
			List<Map<String, Object>>  reportHeader, List<String> zerocols) {
		try {
			Row row = excelSheet.createRow((short) 5);
			row.setHeight((short) 350);
//			for (int i = 0; i < 20; i++) {
//				excelSheet.autoSizeColumn(i);
//			}
			int j=0;
			for (Map<String, Object> map : reportHeader) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                	if(!zerocols.contains(entry.getKey())) {
                		////excluding zeroed columns///
                		Cell cell = row.createCell(j);
    					cell.setCellStyle(my_style1);
    					cell.setCellValue(entry.getKey().toUpperCase());
    					excelSheet.autoSizeColumn(j);
                        j++;
                	}
                }
                break;
            }
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private String writeExcel2(XSSFWorkbook myWorkBook, String path,String fileName) {

        Date currentDate = new Date();
    	String sOutFile = path +"/"+ fileName;
		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		String url = "";
		FileOutputStream fileOut = null;
		try {
			fileOut = new FileOutputStream(sOutFile);
			myWorkBook.write(fileOut);
			url =sOutFile;
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				fileOut.close();
				System.out.println(new Date());
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return url;
	}
	
	private void setListValues1(XSSFSheet excelSheet, XSSFCellStyle alignLeft,XSSFCellStyle my_style1, XSSFCellStyle my_style11, XSSFCellStyle my_style12,XSSFCellStyle alignRight,
			 List<Map<String, Object>> reportHeader,XSSFCellStyle my_style_sub,XSSFCellStyle subHeaderStyle,XSSFCellStyle my_style2,XSSFCellStyle my_style3,XSSFCellStyle totalStyle,XSSFCellStyle totalStyle1, List<String> zerocols) {
						
					try {
						int record = 6;
						String pod = "";
						int j = 0;
						HashMap<String,String> tmpMap = new HashMap();
						HashMap<String,String> finalMap = new HashMap();
						Map<String, Object> mapfin = new HashMap<>(); 
						for (Map<String, Object> map : reportHeader) {
							mapfin = map;
							Row row = excelSheet.createRow((short) record);
							j = 0;
							boolean color1 = false;
							boolean color2 = false;
							int k = 0;
							int m = 0;
							for (Map.Entry<String, Object> entry : map.entrySet()) {
								if(!zerocols.contains(entry.getKey())) {
									if (entry.getValue() != null) {
										Cell cell = row.createCell(j);

										if (color1) {
											cell.setCellStyle(my_style11);
										} else if (color2) {
											cell.setCellStyle(my_style12);
										} else {
											cell.setCellStyle(alignLeft);
										}
										cell.setCellValue(entry.getValue().toString());
//										excelSheet.autoSizeColumn(j);
										j++;

									} else {
										Cell cell = row.createCell(j);

										if (color1) {
											cell.setCellStyle(my_style11);
										} else if (color2) {
											cell.setCellStyle(my_style12);
										} else {
											cell.setCellStyle(alignLeft);
										}
										cell.setCellValue("-");
//										excelSheet.autoSizeColumn(j);
										j++;
									}
								}

							}
							record = record + 1;
						}
						
						
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
	
	@Override
	public String claimIdCheck(String quotation) {
		return quotationDAO.claimIdCheck(quotation);
	}


	@Override
	public QuotationResultBean popupcontrolctrl(QuotationBean quotationBean) throws CustomException {
		
		return quotationDAO.popupcontrolctrl(quotationBean);
	}


	@Override
	public List<QuotationBean> getCustomerMaster() throws CustomException {
		// TODO Auto-generated method stub
		return quotationDAO.getCustomerMaster();
	}
	
	public synchronized void crrCreate(QuotationBean quotHeader, StringBuffer sb, String count, int rowCount) {
		try {
			if (count.isEmpty()) {
				List<QuotationBean> quot = quotationDAO.saveQuotationHeader(quotHeader);

				sb.append(" row- " + (rowCount + 1) + " : " + quot.get(0).getQuotationNo() + "  Quotation created");
				sb.append("\r\n");
				sb.append(" ------------------------------------------- ");

				sb.append("\r\n");
			} else {
				sb.append(" row- " + (rowCount + 1) + " : " + count);
				sb.append("\r\n");
				sb.append(" ------------------------------------------- ");

				sb.append("\r\n");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
    public List<Map<String, Object>> getRateRequestsDropdownList() {
        List<QuotationBean> rawData = quotationDAO.fetchRateRequestsForDropdown();
        List<Map<String, Object>> selectivityDropdownList = new ArrayList<>();

        for (QuotationBean bean : rawData) {
            Map<String, Object> selectItem = new HashMap<>();
            
            selectItem.put("id", bean.getRateRequestNo());
            selectItem.put("text", bean.getRateRequestNo()); 
            
            selectivityDropdownList.add(selectItem);
        }

        return selectivityDropdownList;
    }
	
	@Override
	public List<Map<String, Object>> getQuotationHistory(String quotationNo) {
		return quotationDAO.getQuotationHistory(quotationNo);
	}
}
