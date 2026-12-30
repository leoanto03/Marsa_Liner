package com.feedertech.salesmktg.debitQuotation;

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

import org.apache.commons.lang3.StringUtils;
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
import org.springframework.dao.DataAccessException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.finance.controlscreen.accounthead.AccountsConstants;
import com.feedertech.finance.invoice.InvoiceBean;
import com.feedertech.finance.invoice.InvoiceDAO;
import com.feedertech.finance.invoice.InvoiceResultBean;
import com.feedertech.finance.invoice.invoicegenerate.Email;
import com.feedertech.finance.invoice.invoicegenerate.MailUtility;
import com.feedertech.finance.transaction.debitnote.DebitNoteBean;
import com.feedertech.finance.transaction.debitnote.DebitNoteDAO;
import com.feedertech.finance.transaction.debitnote.DebitNoteDetailBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operation.dpa.portnet.PortNetDAO;
import com.google.gson.Gson;

@Transactional
@Service
public class DebitQuotationServiceImpl implements DebitQuotationService {

	@Autowired
	DebitQuotationDAO quotationDAO;
	
	@Autowired
	PortNetDAO objPortNetDAO;
	
	@Autowired
	InvoiceDAO invoiceDAO;
	
	@Autowired
	DebitNoteDAO objDebitNoteDAO;
	
	protected static XSSFColor getXSSFColor(String RGB) {

		int red = Integer.parseInt(RGB.substring(0, 2), 16);
		int green = Integer.parseInt(RGB.substring(2, 4), 16);
		int blue = Integer.parseInt(RGB.substring(4, 6), 16);

		return new XSSFColor(new byte[] { (byte) red, (byte) green, (byte) blue });
	}

	
	@Override
	public List<DebitQuotationBean> getPayer() {
		return quotationDAO.getPayer();
	}

	@Override
	public List<DebitQuotationBean> getPort() {
		return quotationDAO.getPort();
	}

	@Override
	public List<DebitQuotationBean> getQuotationList(int limit, int offset) throws Exception {		 
		return quotationDAO.getQuotationList(limit, offset);
	}

	@Override
	public List getServicePort(String service) {
		return quotationDAO.getServicePort(service);
	}

	@Override
	public List<DebitQuotationBean> searchQuoation(DebitQuotationBean quotationBean) {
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
	public List<DebitQuotationBean> saveQuotationHeader(DebitQuotationBean lQuotationBean) throws Exception {
		return quotationDAO.saveQuotationHeader(lQuotationBean);

	}

	@Override
	public List<DebitQuotationBean> getQuotationSummary(String quotation) {
		return quotationDAO.getQuotationSummary(quotation);
	}

	@Override
	public List<DebitQuotationBean> editQuotationSummary(String quotation) {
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
	public List<DebitQuotationBean> updateQuotationHeader(DebitQuotationBean lQuotationBean) throws Exception {
		return quotationDAO.updateQuotationHeader(lQuotationBean);
	}

	@Override
	public List<DebitQuotationBean> getQuotation(String quotation) {
		return quotationDAO.getQuotation(quotation);
	}

	@Override
	public List<DebitQuotationBean> getMloMaster() {
		return quotationDAO.getMloMaster();
	}

	@Override
	public List<DebitQuotationBean> getMloMasterAll() {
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
			DebitQuotationBean quotHeader = new DebitQuotationBean();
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
				String mloid = quotationDAO.getcheckmloisexists(quotHeader.getMloCode());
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
				DebitQuotationBean quotHeader = new DebitQuotationBean();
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

						String mloid = quotationDAO.getcheckmloisexists(quotHeader.getMloCode());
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
						///////////////////////////////
						java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
						Cell validfromCell = row.getCell(139);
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

						Cell validToCell = row.getCell(140);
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
						
						Cell service = row.getCell((short)141);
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
						

						Cell remarks = row.getCell((short) 142);
						if (remarks == null) {
							quotHeader.setRemarks("");
						} else if (remarks.getCellType() == 1) {
							quotHeader.setRemarks(remarks.getStringCellValue());

						}
						
						Cell quottype = row.getCell((short) 143);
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

						Cell termshipment = row.getCell((short) 144);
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
						
						
						Cell vessel = row.getCell((short) 145);
						if (vessel == null) {
							quotHeader.setVessel("");							 
						} else if (vessel.getCellType() == 1) {
							quotHeader.setVessel(vessel.getStringCellValue());
							 
						}

						Cell voyage = row.getCell((short) 146);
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
						
						quotHeader.setDataOfIssue(formatter.format(new Date()));
						List detaillist = new ArrayList();
						DebitQuotationBean details = new DebitQuotationBean();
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
										List<DebitQuotationBean> quot = quotationDAO.saveQuotationHeader(quotHeader);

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
	public List<DebitQuotationBean> getPayer(String mlocode) {
		return quotationDAO.getPayer(mlocode);
	}

	@Override
	public List getPayerFromPort(DebitQuotationBean bean) {
		return quotationDAO.getPayerFromPort(bean);
	}

	@Override
	public List<DebitQuotationBean> getPayementCenter() {
		return quotationDAO.getPayementCenter();
	}

	@Override
	public List getPerviousQuotation(DebitQuotationBean bean) {
		return quotationDAO.getPerviousQuotation(bean);
	}

	@Override
	public boolean sendMail(String quotationNo, String Path) {
		boolean result = false;
		try {
			Email email = new Email();

			Path = ConfigurationProps.quotationFilesPath;
			List<DebitQuotationBean> list = quotationDAO.getQuotationSummary(quotationNo);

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
			for (DebitQuotationBean bean : list) {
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

					DebitQuotationBean chargedetails = (DebitQuotationBean) bean.getCharges().get(i);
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

						DebitQuotationBean details = (DebitQuotationBean) chargedetails.getChargesDetails().get(c);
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

			String toAdd = quotationDAO.getCustomerEmail(mlocode); 
			System.out.println("toAdd" + toAdd);
			 
			if (!checkData(toAdd).isEmpty() && checkData(toAdd).indexOf(",") != -1) {
				toAdd = toAdd ;
			}
			String[] to = toAdd.split(",");

			String from = "support@paragondynamics.in";
			email.setFromEmailAddress(from);
			email.setToEmailAddress(to);
			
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

			// email.setBodyHtml(sb.toString());

			BufferedWriter bw = new BufferedWriter(new FileWriter(Path + "//" + quotationNo + ".html"));
			bw.write(sb.toString());
			bw.close();

			if (!"".equals(from) && !"".equals(toAdd)) {
				MailUtility.sendMail(email, Path + "//" + quotationNo + ".html");
			}
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
			result = false;
		}
		return result;
	}

	@Override
	public List<DebitQuotationBean> selectQuoation(DebitQuotationBean quotationBean) {

		return quotationDAO.selectQuoation(quotationBean);
	}

	@Override
	public String saveQuotationHeader(DebitQuotationResultBean lQuotationBean) {

		return quotationDAO.saveQuotationHeader(lQuotationBean);
	}

	@Override
	public String updateExtendQuot(DebitQuotationResultBean lQuotationBean) {
		return quotationDAO.updateExtendQuot(lQuotationBean);
	}

	@Override
	public List<DebitQuotationBean> saveAsQuotationSummary(String quotation) {
		return quotationDAO.saveAsQuotationSummary(quotation);
	}

	@Override
	public List<DebitQuotationBean> getPayer(DebitQuotationBean bean) {
		return quotationDAO.getPayer(bean);
	}

	@Override
	public List<DebitQuotationBean> rateCheck(DebitQuotationBean quotationBean) {
		// TODO Auto-generated method stub
		return quotationDAO.rateCheck(quotationBean);
	}

	@Override
	public void insertFiles(String quotationNumber, String filename, String path) {
		  quotationDAO.insertFiles(quotationNumber,filename,path);
		
	}
	@Override
	public DebitQuotationResultBean checkDuplicatQuot(DebitQuotationBean lQuotationBean){
		DebitQuotationResultBean bean=new DebitQuotationResultBean();
		try{
		ArrayList tableData = lQuotationBean.getCharges();
		String alert="";
		for (int i = 0; i < tableData.size(); i++) {
			HashMap map = (HashMap) tableData.get(i);
			ArrayList chargesDetails = (ArrayList) map.get("chargesDetails");
			DebitQuotationPortPairBean portpair = new DebitQuotationPortPairBean();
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
	public void generateExcel(DebitQuotationBean bean, String filepath, String fileNme) {
	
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
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crsd20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crsd40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("crsd45"))));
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
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (Exception e) {

			e.printStackTrace();
		}

		
	}
	
	
	//exportexcelNew
	
	
	
	@Override
	public void generateExcelThc(DebitQuotationBean bean, String filepath, String fileNme) {
	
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
		} catch (DataAccessException e) {
			e.printStackTrace();
		} catch (Exception e) {

			e.printStackTrace();
		}

		
	}
	
	
	
	@Override
	public void generateExcelCRR(DebitQuotationBean bean, String filepath, String fileNme) {
		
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
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oogqty1"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oograte1"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oogqty2"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oograte2"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oogqty3"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("oograte3"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("overweightm20"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("overweightm40"))));
				cell.setCellStyle(cellStyle1);

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("overweightm45"))));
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
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ratem20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ratem40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("ratem45"))));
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
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("odom20"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("odom40"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("odom45"))));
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
				cell.setCellValue(checkData(String.valueOf(rowdb.get("remarks"))));
				cell.setCellStyle(cellStyle1);
				

				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("phcpayername"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcjeapayer"))));
				cell.setCellStyle(cellStyle1);
				
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcuqrpayer"))));
				cell.setCellStyle(cellStyle1);
				
				cell = Row.createCell((short) colIndx++);
				cell.setCellValue(checkData(String.valueOf(rowdb.get("thcqahmdpayer"))));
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
				cell.setCellValue(checkData(String.valueOf(rowdb.get("email"))));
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
		cell.setCellValue("CRS-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRS-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRS-D45");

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
		cell.setCellValue("OOG-QTY1");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-CHARGE1");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-QTY2");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-CHARGE2");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-QTY3");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OOG-CHARGE3");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWS-M20");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWS-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWS-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWS-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWS-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("OWS-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RRS-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RRS-M40");

		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RRS-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RRS-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RRS-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("RRS-D45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRS-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRS-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRS-M45");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRS-D20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRS-D40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("CRS-D45");
		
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
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODO-M20");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODO-M40");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("ODO-M45");
		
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
		cell.setCellValue("REMARKS");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("PHC PAYER");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC JEA PAYER");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC UQR PAYER");
		
		cell = row1.createCell((short) index++);
		cell.setCellStyle(style5);
		cell.setCellValue("THC QAHMD Payer");
		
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
		cell.setCellValue("EMAIL");
		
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
	public List<DebitQuotationBean> getSlot() {
		// TODO Auto-generated method stub
		return quotationDAO.getSlot();
	}

	@Override
	public InvoiceResultBean getInvoiceList(DebitQuotationBean obj) {
		// TODO Auto-generated method stub
		InvoiceBean ib = new InvoiceBean();	
		InvoiceResultBean rsBean = new InvoiceResultBean();
		try {
			if(obj.getVoyage()!=null && !obj.getVoyage().isEmpty() ){
				ib.setVoyageCode(obj.getVoyage());
			}
			if(obj.getMloCode()!=null && !obj.getMloCode().isEmpty() ){
				ib.setMloCode(obj.getMloCode() );
			}
			if(obj.getValidFrom() !=null && !obj.getValidFrom() .isEmpty() ){
				ib.setFromDate(obj.getValidFrom() );
			}
			if(obj.getValidTill()!=null && !obj.getValidTill().isEmpty() ){
				ib.setToDate(obj.getValidTill() );
			}
			rsBean.setInvoiceBean(invoiceDAO.searchInvoiceDtl(ib));
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		return rsBean;
	}
	
	@Override
	public DebitQuotationResultBean getDebitNoteInvoiceList(DebitQuotationBean obj){
		DebitQuotationResultBean rsBean = new DebitQuotationResultBean();
		List<DebitNoteBean> debitList = new ArrayList<>();
		try{
			List<DebitNoteBean> dndtl = new ArrayList<>();
			if(!CommonUtil.checkEmptyString(obj.getQuotationNo()).isEmpty() ){
				///getting quotedetails///
				List <String> qtsurchrgeList = new ArrayList<>();
				qtsurchrgeList = quotationDAO.getquoteSur(obj.getQuotationNo());
				List<Map<String, Object>> finalDnList = new ArrayList<>();
				HashMap srgMp = quotationDAO.getSurchargeList();
				for(String invNo:obj.getInvoiceNo()){
					HashMap surchargeContainerMap = new HashMap();
					HashMap surchargeContainerMapNew = new HashMap();
					///getInvhdr details///
					DebitNoteBean dnhdr = new DebitNoteBean();
					dnhdr = quotationDAO.getDnHDr(invNo);
					dnhdr.setDaAutoEntry(false);
					double exchangeRate = dnhdr.getExchangeRate() ;
					///////////////////////////////
					
					
					String SURCHARGE_CODE_OF = AccountsConstants.SURCHARGE_CODE_OF;
					String SURCHARGE_CODE_OOG = AccountsConstants.SURCHARGE_CODE_OOG;

					String SURCHARGE_CODE_IMCO = AccountsConstants.SURCHARGE_CODE_IMCO;
					String SURCHARGE_CODE_FLEXI_IMCO = AccountsConstants.SURCHARGE_CODE_FLEXI_IMCO;

					String SURCHARGE_CODE_MT_MONTR = AccountsConstants.SURCHARGE_CODE_MT_MONTR;
					String SURCHARGE_CODE_MT_MONTR_FEE = AccountsConstants.SURCHARGE_CODE_MT_MONTR_FEE;
					String SURCHARGE_CODE_IMCO_FIVE_ONE = AccountsConstants.SURCHARGE_CODE_IMCO_FIVE_ONE;

					String SURCHARGE_CODE_RF = AccountsConstants.SURCHARGE_CODE_RF;
					String SURCHARGE_CODE_RFIMCO = AccountsConstants.SURCHARGE_CODE_RFIMCO;

					String SURCHARGE_CODE_FLEXI = AccountsConstants.SURCHARGE_CODE_FLEXI;
					
					String SURCHARGE_CODE_RF_THC = AccountsConstants.SURCHARGE_CODE_RF_THC;
					String SURCHARGE_CODE_OOG_THC = AccountsConstants.SURCHARGE_CODE_OOG_THC;
					//umq thc
					String SURCHARGE_CODE_THC_UMMQASR = AccountsConstants.SURCHARGE_CODE_THC_UMMQASR;
					String SURCHARGE_CODE_SGC = AccountsConstants.SURCHARGE_CODE_SGC;
					
					String SURCHARGE_CODE_ODO = AccountsConstants.SURCHARGE_CODE_ODO;
					String SURCHARGE_CODE_OT_FR = AccountsConstants.SURCHARGE_CODE_OT_FR;
					String SURCHARGE_CODE_THC=  AccountsConstants.SURCHARGE_CODE_THC;
					String SURCHARGE_CODE_OVERWEIGHT=  AccountsConstants.SURCHARGE_CODE_OVERWEIGHT;
					
					String SURCHARGE_CODE_OT_FR_IQKAZ = AccountsConstants.SURCHARGE_CODE_OT_FR_IQKAZ;	
					
					String SURCHARGE_CODE_HALFHEIGHT = AccountsConstants.SURCHARGE_CODE_HALFHEIGHT;	
					String EMERGENCY_COST_RECOVERY_SURCHARGE = AccountsConstants.EMERGENCY_COST_RECOVERY_SURCHARGE;
					String SURCHARGE_CODE_THC_SHANGHAI = AccountsConstants.SURCHARGE_CODE_THC_SHANGHAI;	
					String SURCHARGE_CODE_THC_NINGBO = AccountsConstants.SURCHARGE_CODE_THC_NINGBO;
					String SURCHARGE_CODE_THC_CNTAO = AccountsConstants.SURCHARGE_CODE_THC_CNTAO;
					
					HashMap hm = new HashMap();
					ArrayList surchargeList = quotationDAO.surchargeList(obj.getQuotationNo(), invNo);
					ArrayList containerIdList =  (ArrayList) quotationDAO.containerList().get(0);
					ArrayList containerNameList=  (ArrayList) quotationDAO.containerList().get(1);
					Map containerMapList=  (Map) quotationDAO.containerList().get(2);
					ArrayList imcoList = quotationDAO.getDI20DI40(invNo);
					String special = imcoList.get(13).toString();
					String sectorCompany = imcoList.get(19).toString();
					int quantity = 0;
					float rate = 0;
					float lumpsumrate=0;
					float wholetotal = 0;
					Integer totBrkBULKCntQty =0;
					String sector = imcoList.get(22).toString();
					String bl_no = imcoList.get(23).toString(),sailing_date="",chkloading="",voyage="",vesselName="";
					Boolean isSectorQuot = quotationDAO.getSectorFlag( obj.getQuotationNo(), imcoList.get(20).toString(), imcoList.get(21).toString(), sector);
					String OOGSlotClassValue = quotationDAO.getOOGSlotValue(invNo);
					Boolean chdate = false;
					ArrayList imcoflexilist = quotationDAO.getIMCOFLEXI(bl_no);
					ArrayList getOOGQty = quotationDAO.getOOGQty(bl_no);
					ArrayList referQtyList = quotationDAO.getReeferQty(bl_no);
					ArrayList d20d40idlist = quotationDAO.getd20d40id();
					SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");
					Date sailDate = df.parse(imcoList.get(24).toString());
					String mlo = imcoList.get(25).toString();
					String pol = imcoList.get(20).toString();
					String pod = imcoList.get(21).toString();
					String company = "",payercode="";
					
					List<Map<String, Object>> rowsda = quotationDAO.getBlDetails(bl_no);
					for (Map<String, Object> row : rowsda) {
						sailing_date = String.valueOf(row.get("sailingDt"));
						voyage = String.valueOf(row.get("voyage"));
						chkloading = String.valueOf(row.get("loadingId"));
						vesselName = String.valueOf(row.get("vesselName"));
						company = String.valueOf(row.get("company_wise"));
					}
					
					List<Map<String, Object>> rowsd = quotationDAO.getInvDetails(invNo);
					for (Map<String, Object> row : rowsd) {
						payercode = String.valueOf(row.get("payerCode"));
					}
					
					List<Map<String, Object>> checkTHCPayer = quotationDAO.getPayerDetails(obj.getQuotationNo(), imcoList.get(20).toString(), imcoList.get(21).toString());
					String  thc_UQR_payer ="";
					String  thc_UQR_payer_curr ="";
					Double  thc_UQR_payer_ex_rate =1.0;
					String  thc_QAHMD_payer ="";
					String  thc_QAHMD_payer_curr ="";
					Double  thc_QAHMD_payer_ex_rate =1.0;
					String  mt_monitor_payer="";
					String  mt_monitor_payer_curr ="";
					Double  mt_monitor_payer_ex_rate =1.0;
					String phcGIpayer = "";
					String  phcGIpayer_curr ="";
					Double  phcGIpayer_ex_rate =1.0;
					String imcoRemarks = "";
					String chkRemarks = "imco 5.1";
					String chkRemarks1 = "imco5.1";
					
					boolean ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks);
					if (!ImcoFiveOne) {
						ImcoFiveOne = imcoRemarks.toLowerCase().contains(chkRemarks1);
					}
					
					for (Map<String, Object> row : checkTHCPayer) {
						mt_monitor_payer=  CommonUtil.returnEmptyForNull(String.valueOf(row.get("mt_monitor_payer")));
						thc_UQR_payer =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("thc_uqr_payer")));
						thc_QAHMD_payer=  CommonUtil.returnEmptyForNull(String.valueOf(row.get("thc_qahmd_payer")));
						phcGIpayer =  CommonUtil.returnEmptyForNull(String.valueOf(row.get("phc_payer")));
					}
					
					for (int i = 0; i < surchargeList.size(); i++) {
						float tot = 0;
						float total = 0;
						if (!"".equals(surchargeList.get(i).toString()) || !"null".equals(surchargeList.get(i).toString())) {
							System.out.println("Surcharge :: "+surchargeList.get(i).toString()  );
							ArrayList lodingContainerList = new ArrayList();

							for (int j = 0; j < containerIdList.size(); j++) {
								System.out.println("Container no :: "+containerNameList.get(j).toString() );
								float tmpTotal = 0;

								quantity = quotationDAO.gettingQuantityNew(invNo, containerNameList.get(j).toString());
								
								/*THC UMQASR*/
								String listString =  StringUtils.join(surchargeList);
								 
								if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_UMMQASR) || surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_THC_QAHMD) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_SHANGHAI) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_NINGBO) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_THC_CNTAO) ) && listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {

									if (containerIdList.get(j).toString().equals("1")
										&& Integer.parseInt(imcoList.get(2).toString())
											> 0) {
										quantity =
											quantity
												- Integer.parseInt(
													imcoList.get(2).toString());
									}

									if (containerIdList.get(j).toString().equals("2")
										&& Integer.parseInt(imcoList.get(3).toString())
											> 0) {
										quantity =
											quantity
												- Integer.parseInt(
													imcoList.get(3).toString());
									}

									if (containerIdList.get(j).toString().equals("11")
										&& Integer.parseInt(imcoList.get(0).toString())
											> 0) {
										quantity =
											quantity
												- Integer.parseInt(
													imcoList.get(0).toString());
									}

									if (containerIdList.get(j).toString().equals("14")
										&& Integer.parseInt(imcoList.get(1).toString())
											> 0) {
										quantity =
											quantity
												- Integer.parseInt(
													imcoList.get(1).toString());
									}
									
		                            if (containerIdList.get(j).toString().equals("43") 
		                            		|| containerIdList.get(j).toString().equals("52")
		                            		|| containerIdList.get(j).toString().equals("24")
		                            		|| containerIdList.get(j).toString().equals("26")
		                            		|| containerIdList.get(j).toString().equals("53")
		                            		|| containerIdList.get(j).toString().equals("54")) {
		                                quantity = 0;
								    }
		                         // /////////BREAKBULK///////
									if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
										lumpsumrate = quotationDAO.gettingLumpsumRate(obj.getQuotationNo(), imcoList.get(20).toString(), imcoList.get(21).toString(), sector, isSectorQuot,
												totBrkBULKCntQty);
										rate = lumpsumrate;
									}
									// ///////////BREAKBULK//////

								}
								
								/*End*/

								rate = quotationDAO.gettingRateNew(obj.getQuotationNo(), containerNameList.get(j).toString(), imcoList.get(20).toString(),
										imcoList.get(21).toString(), surchargeList.get(i).toString(),sector);
//								if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && sectorCompany.equals("C0001")) {
////									quantity = gettingQuantityNew(bl_no, containerNameList.get(j).toString());
//									lumpsumrate = gettingLumpsumRate(obj.getQuotationNo(), imcoList.get(20).toString(), imcoList.get(21).toString(), sector, isSectorQuot,
//											totBrkBULKCntQty);
//									rate = lumpsumrate;
//								}
								/*OF RATE REDUCING FOR THC JAL ADDED ON 8.9.2016*/
								
								if (obj.getQuotationNo().equals("QT1654950")) {
								
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)){
								
								float m20Rate =0; 
								float m40Rate =0;
								float m45Rate =0;

								float d20Rate =0;
								float d40Rate =0;
								float d45Rate =0;
								
								List<Map<String, Object>> rows1 = quotationDAO.getThcRate(obj.getQuotationNo(),imcoList.get(20).toString(),imcoList.get(21).toString());

									for (Map<String, Object> row2 : rows1) {
									
									m20Rate = Float.parseFloat(row2.get("M20").toString());
									m40Rate = Float.parseFloat(row2.get("M40").toString());
									m45Rate = Float.parseFloat(row2.get("M45").toString());

									d20Rate = Float.parseFloat(row2.get("D20").toString());
									d40Rate = Float.parseFloat(row2.get("D40").toString());
									d45Rate = Float.parseFloat(row2.get("D45").toString());
												

									}
									
									if(containerNameList.get(j).toString().equals("D20")){
									rate = rate - d20Rate;	
									}else if(containerNameList.get(j).toString().equals("D40")){
										rate = rate - d40Rate;		
									}else if(containerNameList.get(j).toString().equals("D45")){
										rate = rate - d45Rate;	
									}else if(containerNameList.get(j).toString().equals("M20")){
										rate = rate - m20Rate;	
									}else if(containerNameList.get(j).toString().equals("M40")){
										rate = rate - m40Rate;	
									}else if(containerNameList.get(j).toString().equals("M45")){
										rate = rate - m45Rate;	
									}
									
								}
								
								
								}
								
								
								if(surchargeList.get(i).toString().equals(SURCHARGE_CODE_OVERWEIGHT)){
									quantity = 0;
									int count=0;
									List<Map<String, Object>> rows = quotationDAO.getVoyCount(bl_no);

									for (Map<String, Object> row : rows) {
											count = Integer.parseInt(String.valueOf(row.get("countdata")));
									} 
									
									
									String companySer = imcoList.get(19).toString() ;
									Integer chkSailDate = 0;
									List<Map<String, Object>> rowsCount = quotationDAO.getLoadCkCnt(chkloading);
									for (Map<String, Object> row : rowsCount) {
										chkSailDate = Integer.parseInt(String.valueOf(row.get("rowCnt")));
									}
										SimpleDateFormat sdf = new SimpleDateFormat("DD-MM-YYYY");							
										String[] dates=sailing_date.split("-");
										String[] sdates="15-06-2017".split("-");
										Date sdate = new Date(Integer.parseInt(dates[2]), Integer.parseInt(dates[0]), Integer.parseInt(dates[1]));
										Date date = sdf.parse("15-06-2017");
										
										if(Integer.parseInt(dates[2]) >= Integer.parseInt(sdates[2]) && Integer.parseInt(dates[1]) >= Integer.parseInt(sdates[2]) && Integer.parseInt(dates[0])>Integer.parseInt(sdates[2])){
											chdate = true;
										}
										
								 if(vesselName!=null && !vesselName.equals("SIMA GENESIS") && !obj.getQuotationNo().contains("QT") && count>0){System.out.println("N INMAA POD");
										if ((imcoList.get(20).toString().equals("INMAA") || imcoList.get(20).toString().equals("INKAT") || imcoList.get(20).toString().equals("INVTZ") || imcoList.get(20).toString().equals("INKRI")) &&
												(imcoList.get(21).toString().equals("OMSOH") || imcoList.get(21).toString().equals("SAGT") || imcoList.get(21).toString().equals("JCT") || imcoList.get(21).toString().equals("CICT")
														 || imcoList.get(21).toString().equals("AEJE1") || imcoList.get(21).toString().equals("AEJE2") || imcoList.get(21).toString().equals("AEJE3"))){
										if (containerIdList.get(j).toString().equals("11")) {
											quantity =Math.round(quotationDAO.gettingSlotMessage(bl_no));
											
											rate = quotationDAO.gettingRateNew(obj.getQuotationNo(), containerNameList.get(j).toString(), imcoList.get(20).toString(),
													imcoList.get(21).toString(), surchargeList.get(i).toString(),sector);
										}
									}
								 }
								 
								 
								 if(vesselName!=null && !vesselName.equals("SIMA GENESIS") && !obj.getQuotationNo().contains("QT")){System.out.println("INMAA POD " +chkSailDate);
										if((imcoList.get(21).toString().equals("INMAA")) && companySer.equals("C0003") && containerIdList.get(j).toString().equals("11") && chkSailDate > 0){
											 //|| imcoList.get(20).toString().equals("INMAA") 
											 quantity = 0;//String.valueOf((int) Double.parseDouble(String.valueOf(9.876543210E9)));
											 quantity = Math.round(quotationDAO.gettingSlotMessageINMAA(bl_no));
											 
											 rate = quotationDAO.gettingRateNew(obj.getQuotationNo(), containerNameList.get(j).toString(), imcoList.get(20).toString(),
														imcoList.get(21).toString(), surchargeList.get(i).toString(),sector);
										 }								
								 }
								 
									
								}
								/*END*/

								
								/*Code added for OOG at 19.1.16*/
								
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG) && !special.equalsIgnoreCase("HALF HEIGHT")) {
									
									quantity = 0;
									
							   if (Integer.parseInt(OOGSlotClassValue) > 0) {
								   
										if (containerIdList.get(j).toString().equals("11")) {
											float lumpsumRate = 0;

											lumpsumRate = quotationDAO.gettingLumpsumRate(obj.getQuotationNo(), imcoList.get(20).toString(), imcoList.get(21).toString(), sector, isSectorQuot,
													Integer.parseInt(OOGSlotClassValue));

											if (lumpsumRate > 0) {
												rate = lumpsumRate;
											}

											quantity = Integer.parseInt(OOGSlotClassValue);
										}
										
							   }
									

								}
								
		if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_HALFHEIGHT) && special.equalsIgnoreCase("HALF HEIGHT")) {
									
									
									int qty=quantity;
									quantity = 0;
							   if (Integer.parseInt(OOGSlotClassValue) > 0) {
								   
										if (containerIdList.get(j).toString().equals("11")) {

											quantity = qty;

										}
							   }
									

								}

								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OF)){
									
									if (containerIdList.get(j).toString().equals("55") || containerIdList.get(j).toString().equals("56") || containerIdList.get(j).toString().equals("57") || containerIdList.get(j).toString().equals("58")) {
										quantity = 0;	
									}
									
									

									if (containerIdList.get(j).toString().equals("11")) {
										if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
											quantity = quantity + Integer.parseInt(imcoflexilist.get(0).toString());
										}
										
										if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
											quantity = quantity + Integer.parseInt(imcoflexilist.get(2).toString());
										}
									}

									if (containerIdList.get(j).toString().equals("14")) {
										
										if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
											quantity = quantity + Integer.parseInt(imcoflexilist.get(1).toString());
										}
										
										if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
											quantity = quantity + Integer.parseInt(imcoflexilist.get(3).toString());
										}  
									}
									
									if (containerIdList.get(j).toString().equals("43") || containerIdList.get(j).toString().equals("52")) {
										
										
										if(sectorCompany.equals("C0003")){
											
									     if (Integer.parseInt(OOGSlotClassValue) > 0 && quantity > 0) {
									    	 
													   float lumpsumRate = 0;
													   
													   lumpsumRate = quotationDAO.gettingLumpsumRate(obj.getQuotationNo(), imcoList.get(20).toString(),imcoList.get(21).toString(), sector, isSectorQuot, Integer.parseInt(OOGSlotClassValue));
													   if(lumpsumRate > 0){
														   //rate = lumpsumRate;
														 //  rate = (lumpsumRate/quantity);
														   tmpTotal = lumpsumRate+(quantity*rate);
														   lumpsumrate=lumpsumRate;
													   }
													   
										}
									     
									}
										
									}
									
									
								 
								}
								
								/*SGC for OOG THC*/
								
		                 if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC) && !special.equalsIgnoreCase("OT/FR IG")) {
								quantity = 0;


									if (containerIdList.get(j).toString().equals("43")) {
										if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
											quantity = Integer.parseInt(getOOGQty.get(0).toString());

										} else {
											quantity = 0;
										}
									}

									if (containerIdList.get(j).toString().equals("52")) {
										if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
											quantity = Integer.parseInt(getOOGQty.get(1).toString());
										} else {
											quantity = 0;
										}
									}
									

								}
								
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG_THC) && special.equalsIgnoreCase("OT/FR IG")) {
									quantity = 0;
								}
								
								/*End*/
								
								/*SGC for OOG*/
								
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_SGC)) {
									quantity = 0;

									if (imcoList.get(20).toString().matches("UQR|ICT") || imcoList.get(21).toString().matches("UQR|ICT")) {

									if (containerIdList.get(j).toString().equals("43")) {
										if (Integer.parseInt(getOOGQty.get(0).toString()) > 0) {
											quantity = Integer.parseInt(getOOGQty.get(0).toString());
											
										} else {
											quantity = 0;
										}
									}

									if (containerIdList.get(j).toString().equals("52")) {
										if (Integer.parseInt(getOOGQty.get(1).toString()) > 0) {
											quantity = Integer.parseInt(getOOGQty.get(1).toString());
										} else {
											quantity = 0;
										}
									}
									
									}

								}
								
								/*End*/
								

								/* New Code added on 9.11.15 */

								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) || surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF_THC)) {

									quantity = 0;

									

									if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {
										if (Integer.parseInt(referQtyList.get(0).toString()) > 0) {
											quantity = Integer.parseInt(referQtyList.get(0).toString());

										} else {
											quantity = 0;
										}
									}

									if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {
										if (Integer.parseInt(referQtyList.get(1).toString()) > 0) {
											quantity = Integer.parseInt(referQtyList.get(1).toString());
										} else {
											quantity = 0;
										}
									}
									
									
									if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {
										if (Integer.parseInt(referQtyList.get(2).toString()) > 0) {
											quantity = Integer.parseInt(referQtyList.get(2).toString());

										} else {
											quantity = 0;
										}
									}

									if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {
										if (Integer.parseInt(referQtyList.get(3).toString()) > 0) {
											quantity = Integer.parseInt(referQtyList.get(3).toString());
										} else {
											quantity = 0;
										}
									}
									
									

								}

								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RFIMCO)) {

									quantity = 0;

								
								}

								/* End */
								
								//ODO S/C 21.6.16
								
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_ODO)) {

									quantity = 0;

									ArrayList di20di40list = imcoList;

									if (containerIdList.get(j).toString().equals("11")) {
										if (Integer.parseInt(di20di40list.get(16).toString()) > 0) {
											quantity = Integer.parseInt(di20di40list.get(16).toString());
										} else {
											quantity = 0;
										}
									}

									if (containerIdList.get(j).toString().equals("14")) {
										if (Integer.parseInt(di20di40list.get(17).toString()) > 0) {
											quantity = Integer.parseInt(di20di40list.get(17).toString());
										} else {
											quantity = 0;
										}
									}
									
									
									if ((!(containerIdList.get(j).toString().equals("11"))) && (!(containerIdList.get(j).toString().equals("14")))) {
										quantity = 0;
									}
									
									
								}
								
								if(surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_RFTHC_IMCO)){
									//////For reefer IMCO alone///////
									quantity = 0;
									if (containerIdList.get(j).toString().equals("53")) {
											quantity = Integer.parseInt(imcoList.get(6).toString());
									}

									if (containerIdList.get(j).toString().equals("54")) {
										quantity = Integer.parseInt(imcoList.get(7).toString());
									}
								}

								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)
										|| surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)) {
									quantity = 0;

									ArrayList di20di40list = imcoList;
									
									//OOG IMCO 31.3.16
									
									if (containerIdList.get(j).toString().equals("43")) {
										if (Integer.parseInt(di20di40list.get(14).toString()) > 0) {
											//if(special.equals("IMOOG20")){
											quantity = Integer.parseInt(di20di40list.get(14).toString());
											//}
										} else {
											quantity = 0;
										}
									}

									if (containerIdList.get(j).toString().equals("52")) {
										if (Integer.parseInt(di20di40list.get(15).toString()) > 0) {
											//if(special.equals("IMOOG40")){
											quantity = Integer.parseInt(di20di40list.get(15).toString());
											//}
										} else {
											quantity = 0;
										}
									}
									
									//END

									if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {
										if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
											quantity = Integer.parseInt(di20di40list.get(0).toString());
										} else {
											quantity = 0;
										}
									}

									if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {
										if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
											quantity = Integer.parseInt(di20di40list.get(1).toString());
										} else {
											quantity = 0;
										}
									}

									if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
										if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
											/*
											 * Code changed for MTY IMCO Containers to
											 * Take charge from IMCO Surchrge at 6.3.14
											 */
											quantity = Integer.parseInt(di20di40list.get(2).toString());
											// quantity = 0;
											/* End */
											
										} else {
											quantity = 0;
										}
									}
									if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
										if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {
											/*
											 * Code changed for MTY IMCO Containers to
											 * Take charge from IMCO Surchrge at 6.3.14
											 */
											// quantity = 0;
											quantity = Integer.parseInt(di20di40list.get(3).toString());
											
										} else {
											quantity = 0;
										}
									}
									
									
									//DI45
									
									if (containerIdList.get(j).toString().equals("20")) {
										if (Integer.parseInt(di20di40list.get(18).toString()) > 0) {
											quantity = Integer.parseInt(di20di40list.get(18).toString());
											
										} else {
											quantity = 0;
										}
									}

									// here fetch RI20,RI40 values
									HashMap Imcomap = new HashMap();
									// Imcomap =
									// getingContQtyValueForRI20RI40(bl_no);
									Imcomap = quotationDAO.getValueRI20RI40(bl_no);

									String RI20QTY = null;
									String RI40QTY = null;
									if (Imcomap.isEmpty()) {
										RI20QTY = "0";
										RI40QTY = "0";
									} else {
										RI20QTY = String.valueOf(Imcomap.get("RI20"));
										RI40QTY = String.valueOf(Imcomap.get("RI40"));
									}
									if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("53"))) {
										if (!"null".equals(RI20QTY)) {
											quantity = Integer.parseInt(RI20QTY);
										} else {
											quantity = 0;

										}
									}

									if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("54"))) {

										if (!"null".equals(RI40QTY)) {
											quantity = Integer.parseInt(RI40QTY);

										} else {

											quantity = 0;
										}
									}
									
									if(surchargeList.get(i).toString().equals(AccountsConstants.SURCHARGE_CODE_IMCO_THC)){
										//////imco THC to be included for 5.1 containers, IMCO surcharges are not included///////
										if (containerIdList.get(j).toString().equals("57")) {
											if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
												quantity = Integer.parseInt(imcoflexilist.get(2).toString());
												System.out.println("57" + quantity);
											} else {
												quantity = 0;
											}
										}

										if (containerIdList.get(j).toString().equals("58")) {
											if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
												quantity = Integer.parseInt(imcoflexilist.get(3).toString());
												System.out.println("58" + quantity);
											} else {
												quantity = 0;
											}
										}
									}

									if (!containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())
											&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString()))
											&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString()))
											&& (!containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString()))
											&& (!(containerIdList.get(j).toString().equals("20"))) 
											&& (!(containerIdList.get(j).toString().equals("53"))) 
											&& (!(containerIdList.get(j).toString().equals("54")))
											&& (!(containerIdList.get(j).toString().equals("43")))
											&& (!(containerIdList.get(j).toString().equals("52")))
											&& (!(containerIdList.get(j).toString().equals("57")))
											&& (!(containerIdList.get(j).toString().equals("58")))) {
										quantity = 0;
									}
									// hidden at 25.08.14
									// }
									
									System.out.println( imcoList.get(20).toString() +"--"+ imcoList.get(21).toString());
		 							/* listString =  StringUtils.join(surchargeList);
									if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO) && listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC)
											&& (imcoList.get(20).toString().equals("QAHMD") || (imcoList.get(21).toString().equals("QAHMD")))){
								  
											quantity = 0;
										 
									}*/
								}
								
								
								if (surchargeList.get(i).toString().equals("SC0034")) {
								   if (Integer.parseInt(OOGSlotClassValue) > 0) {
									   if((imcoList.get(20).toString().contains("JEA") && (imcoList.get(21).toString().equalsIgnoreCase("KWKWI")||imcoList.get(21).toString().equalsIgnoreCase("KWSWK"))) || 
											   (imcoList.get(21).toString().contains("JEA") && (imcoList.get(20).toString().equalsIgnoreCase("KWKWI")||imcoList.get(20).toString().equalsIgnoreCase("KWSWK")))){
										   if (containerIdList.get(j).toString().equals("59")) {
												rate = quotationDAO.gettingRateNewSlotLoss(obj.getQuotationNo(), containerNameList.get(j).toString(), imcoList.get(20).toString(),
														imcoList.get(21).toString(), surchargeList.get(i).toString(),sector,isSectorQuot);
												
												quantity = Integer.parseInt(OOGSlotClassValue);	
											}
									   }
											
											
								   }
									

								}

								
						/////////LOW_SULPHUR_SURCHARGE////////
//								if (surchargeList.get(i).toString().equals("SC0059")) {
////									float lumpsumRate = 0;
////									rate = quotationDAO.gettingRateNewSlotLoss(obj.getQuotationNo(), containerNameList.get(j).toString(), imcoList.get(20).toString(),
////									imcoList.get(21).toString(), surchargeList.get(i).toString(),sector,isSectorQuot);
//									if (containerIdList.get(j).toString().equals("43") ) {
//										 quantity = quantity+Integer.parseInt(CommonUtil.returnZeroForNull(OOGSlotClassValue));
////										 lumpsumRate = gettingLumpsumRate(obj.getQuotationNo(), imcoList.get(20).toString(),imcoList.get(21).toString(), sector, isSectorQuot, Integer.parseInt(OOGSlotClassValue));
////										 if(lumpsumRate > 0){
////									   //rate = lumpsumRate;
////									 //  rate = (lumpsumRate/quantity);
////										   tmpTotal = lumpsumRate+(quantity*rate);
////										 lumpsumrate=lumpsumRate;
////										 }
//									 }
//									if (containerIdList.get(j).toString().equals("52")) {
//										 lumpsumrate = 0;
//									}
//								}
												
								/*
								 * Code Added for MTY IMCO Containers Separation at
								 * 1.3.14
								 */

								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR)) {

									quantity = 0;
									if (!ImcoFiveOne) {
										ArrayList di20di40list = imcoList;

										if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {

											quantity = 0;

										}

										if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {

											quantity = 0;

										}

										if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
											if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
												quantity = Integer.parseInt(di20di40list.get(2).toString());
												// /////////BREAKBULK///////
//												if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && sectorCompany.equals("C0001")) {
//													lumpsumrate = gettingLumpsumRate(obj.getQuotationNo(), imcoList.get(20).toString(), imcoList.get(21).toString(), sector, isSectorQuot,
//															totBrkBULKCntQty);
//													rate = lumpsumrate;
//												}
												// ///////////BREAKBULK//////

											} else {
												quantity = 0;
											}
										}
										if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
											if (Integer.parseInt(di20di40list.get(3).toString()) > 0) {

												quantity = Integer.parseInt(di20di40list.get(3).toString());

											} else {
												quantity = 0;
											}
										}

									}

								}

								
								///////////MT CONTAINERCHARGES//////////
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_MT_MONTR_FEE)) {

									quantity = 0;
//									if((imcoList.get(20).toString().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQSJ")  )
//											||(  (imcoList.get(21).toString().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQSJ")) )){
									ArrayList di20di40list = quotationDAO.gettingQuantity(bl_no);

									if (containerIdList.get(j).toString().matches("1")) {
										if (Integer.parseInt(di20di40list.get(0).toString()) > 0) {
											quantity = Integer.parseInt(di20di40list.get(0).toString());

										} else {
											quantity = 0;
										}
									}
									if (containerIdList.get(j).toString().matches("2")) {
										if (Integer.parseInt(di20di40list.get(1).toString()) > 0) {
											quantity = Integer.parseInt(di20di40list.get(1).toString());

										} else {
											quantity = 0;
										}
									}
									if (containerIdList.get(j).toString().matches("3")) {
										if (Integer.parseInt(di20di40list.get(2).toString()) > 0) {
											quantity = Integer.parseInt(di20di40list.get(2).toString());

										} else {
											quantity = 0;
										}
									}
//								}
								}
								
								
								
								/* Code Added for IMCO 5.1 at 23.12.15 */

								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO_FIVE_ONE)) {

									quantity = 0;



									if (containerIdList.get(j).toString().equals("57")) {
										if (Integer.parseInt(imcoflexilist.get(2).toString()) > 0) {
											quantity = Integer.parseInt(imcoflexilist.get(2).toString());
										} else {
											quantity = 0;
										}
									}

									if (containerIdList.get(j).toString().equals("58")) {
										if (Integer.parseInt(imcoflexilist.get(3).toString()) > 0) {
											quantity = Integer.parseInt(imcoflexilist.get(3).toString());
										} else {
											quantity = 0;
										}
									}

								}

								/* End */

								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_FLEXI)) {
									quantity = 0;

									if (containerIdList.get(j).toString().equals("55")) {
										if (Integer.parseInt(imcoflexilist.get(0).toString()) > 0) {
											quantity = Integer.parseInt(imcoflexilist.get(0).toString());
										} else {
											quantity = 0;
										}
									}

									if (containerIdList.get(j).toString().equals("56")) {
										if (Integer.parseInt(imcoflexilist.get(1).toString()) > 0) {
											quantity = Integer.parseInt(imcoflexilist.get(1).toString());
										} else {
											quantity = 0;
										}
									}

								}
								
								if ( (surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) ) || (surchargeList.get(i).toString().matches("SC0059|SC0011")) ) {
									////////added slot loss along with oog quantity/////////
									Date bafDate = df.parse("17/12/2019");
									if(surchargeList.get(i).toString().matches("SC0011") && !sector.matches("GALEX|CIX") && sailDate.compareTo(bafDate)>=0){
										///// to allow default oog20 qty alone, excluding slot loss/////
									} else if(surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) && sailDate.compareTo(bafDate)>=0 && 
											( (imcoList.get(20).toString().matches("ICT|IQBGT|IQIST|IQSG|IQSJ|IQSK|IQSP|IQSS|IQUQC|UQR") && imcoList.get(21).toString().matches("AEJE1|AEJE2|AEJE3")) || 
													(imcoList.get(20).toString().matches("AEJE1|AEJE2|AEJE3") && imcoList.get(21).toString().matches("ICT|IQBGT|IQIST|IQSG|IQSJ|IQSK|IQSP|IQSS|IQUQC|UQR")) ) ){
										///// to allow default oog20 qty alone, excluding slot loss/////	
									} else{
										if (containerIdList.get(j).toString().equals("43")) {
											quantity = quantity+Integer.parseInt(CommonUtil.returnZeroForNull(OOGSlotClassValue));
											rate = quotationDAO.gettingRateNewSlotLoss(obj.getQuotationNo(), containerNameList.get(j).toString(), imcoList.get(20).toString(),
													imcoList.get(21).toString(), surchargeList.get(i).toString(),sector, isSectorQuot );
										}
									}
								}
								
								 listString =  StringUtils.join(surchargeList);
								if (SURCHARGE_CODE_THC.contains(surchargeList.get(i).toString())){
									//"SC0045,SC0031,SC0030,SC0009,SC0010,SC0018,SC0019,SC0008,SC0014,SC0046";
									if (listString.contains(SURCHARGE_CODE_RF_THC)){
										

										if (containerIdList.get(j).toString().equals(d20d40idlist.get(4).toString())) {
										 
												quantity = 0;
		 
										}

										if (containerIdList.get(j).toString().equals(d20d40idlist.get(5).toString())) {
										 
												quantity = 0;
										 
										}
										
										if (containerIdList.get(j).toString().equals(d20d40idlist.get(8).toString())) {
										 
												quantity = 0;
		  
										}

										if (containerIdList.get(j).toString().equals(d20d40idlist.get(9).toString())) {
											 
												quantity = 0;
										 
										}

									
										
									}
									
									
									if (listString.contains(SURCHARGE_CODE_OOG_THC)) {

										if ((containerIdList.get(j).toString()).equalsIgnoreCase("43")) {								 
												quantity = 0;
										}

										if ((containerIdList.get(j).toString()).equalsIgnoreCase("52")) {
											quantity = 0;
										}

									}
									if(listString.contains(AccountsConstants.SURCHARGE_CODE_IMCO_THC))
											{


										ArrayList di20di40list = imcoList;
										
										
										//OOG IMCO 31.3.16
										
										/*if (containerIdList.get(j).toString().equals("43")) {
										 
												quantity = 0;
											 
										}

										if (containerIdList.get(j).toString().equals("52")) {
											 
												quantity = 0;
											 
										}*/
										
										if (containerIdList.get(j).toString().equals("57")) {
											 
											quantity = 0;
										 
										}
										
										if (containerIdList.get(j).toString().equals("58")) {
											 
											quantity = 0;
										 
										}
										
										//END

										/*if (containerIdList.get(j).toString().equals(d20d40idlist.get(0).toString())) {
										 
												quantity = 0;
											 
										}

										if (containerIdList.get(j).toString().equals(d20d40idlist.get(1).toString())) {
										 
												quantity = 0;
											 
										}

										if (containerIdList.get(j).toString().equals(d20d40idlist.get(2).toString())) {
										 
												quantity = 0;
											 
										}
										if (containerIdList.get(j).toString().equals(d20d40idlist.get(3).toString())) {
									 
												quantity = 0;
											 
										}
										
										
										//DI45
										
										if (containerIdList.get(j).toString().equals("20")) {
										  
												quantity = 0;
											 
										}*/

									 
										 
										if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("53"))) {
											 
												quantity = 0;
		 
										}

										if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_IMCO)) && (containerIdList.get(j).toString().equals("54"))) {
		 
												quantity = 0;
											 
										}

									  

									
											}
								}

								if ((surchargeList.get(i).toString().matches("SC0050|SC0049|SC0048|SC0047|SC0046|SC0045|SC0042|SC0031|SC0030|SC0029|SC0019|SC0025|SC0026|SC0014|SC0010|SC0022|SC0027|SC0009|SC0008|SC0018") ) 
										&& (imcoList.get(20).toString().matches("UQR") || (imcoList.get(21).toString().matches("UQR"))) && (mlo.equalsIgnoreCase("C01280")) ){
									//// removed all THC calculation for ONE customer for UQR ports alone/////////////
									quantity = 0;
								}
								
								
								//////////For IMCO+OOG//////
								if(special.equals("IMCO+OOG") && containerIdList.get(j).toString().matches("43|52") && 
										surchargeList.get(i).toString().matches("SC0025|SC0026|SC0061") ){
									if(surchargeList.get(i).toString().matches("SC0025|SC0026")){
										if(containerIdList.get(j).toString().matches("43")){
											quantity = quantity- Integer.parseInt(imcoList.get(14).toString());									
										}else if(containerIdList.get(j).toString().matches("52")){
											quantity = quantity- Integer.parseInt(imcoList.get(15).toString());	
										}
									}
									if(surchargeList.get(i).toString().matches("SC0061")){
										if(containerIdList.get(j).toString().matches("43")){
											quantity = Integer.parseInt(imcoList.get(14).toString());									
										}else if(containerIdList.get(j).toString().matches("52")){
											quantity = Integer.parseInt(imcoList.get(15).toString());	
										}
									}
								}
								
								if( (!special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061")) || (special.equals("IMCO+OOG") && surchargeList.get(i).toString().matches("SC0061") && !containerIdList.get(j).toString().matches("43|52")) ){
									quantity = 0;
								}
								//////////For IMCO+OOG//////
								if( (!special.matches("FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE") 
										 && surchargeList.get(i).toString().matches("SC0064|SC0065|SC0066|SC0067|SC0068") ) || 
										(special.matches("FLEXI AROMATIC WHITE SPIRIT|FLEXI BASE OIL|FLEXI BITUMEN|FLEXI FURNACE OIL|FLEXI LINEAR ALKYL BENZENE") 
												&& surchargeList.get(i).toString().matches("SC0064|SC0065|SC0066|SC0067|SC0068") && !containerIdList.get(j).toString().matches("55|56"))  ){
									quantity = 0;
								}
								
								if ((surchargeList.get(i).toString().matches("SC0014|SC0018|SC0031|SC0045|SC0055|SC0056|SC0060|SC0078|SC0079")) && special.equals("OT/FR IG") ){
									//rate=0;
									quantity = 0;
								}
								
								
								if ((surchargeList.get(i).toString().equals("SC0012") ) && ((imcoList.get(20).toString().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT") && (imcoList.get(21).toString().matches("AEJE1|AEJE2|AEJE3")))
										||(imcoList.get(20).toString().matches("AEJE1|AEJE2|AEJE3") && (imcoList.get(21).toString().matches("UQR|ICT|IQUQC|IQSS|IQSP|IQSG|IQSK|IQBGT")) )) && (containerIdList.get(j).toString().matches("1|2|3")) ){
									//rate=0;
									quantity = 0;
								}
								
								
								
								// Here if we have qty and rate,these are stored in
								// invoice container details table
								// System.out.println("Container=
								// "+containerIdList.get(j).toString()+" Qty =
								// "+String.valueOf(quantity)+" Rate =
								// "+String.valueOf(rate));
								
								
								Date parDate = df.parse("09/12/2019");
								if(sailDate.compareTo(parDate)>=0){
									if ( sector.matches("GALEX|CIX") && (surchargeList.get(i).toString().matches("SC0059")) ) {
										////////reefer to be 1.5 times of D type container rates/////////
										if (containerIdList.get(j).toString().matches("24|26")) {
											rate = rate* ((float) 1.50);
										}
									}
								}
								
								boolean isDiscount = checkRateForDiscount(rate,surchargeList.get(i).toString(),obj.getQuotationNo(), imcoList.get(20).toString(), imcoList.get(21).toString());
								
								if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
									ArrayList condtllist = new ArrayList();
									quantity = quotationDAO.gettingQuantityNew(bl_no, containerNameList.get(j).toString());
									lumpsumrate = quotationDAO.gettingLumpsumRate(obj.getQuotationNo(), imcoList.get(20).toString(), imcoList.get(21).toString(), sector, isSectorQuot,
											totBrkBULKCntQty);
									rate = lumpsumrate;
									condtllist.add(containerIdList.get(j).toString());
									condtllist.add(String.valueOf(totBrkBULKCntQty));
									condtllist.add(String.valueOf(rate));
									condtllist.add(String.valueOf(lumpsumrate));
									System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
									lodingContainerList.add(condtllist);
								}else{
									if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && !surchargeList.get(i).toString().equalsIgnoreCase("SC0001")) {
										lumpsumrate = 0;
									}
									if (quantity > 0 && isDiscount && rate != 0) {
										if((surchargeList.get(i).toString().equals(EMERGENCY_COST_RECOVERY_SURCHARGE) ) && 
												sector.matches("UAE-UMQ") && mlo.equalsIgnoreCase("C00207") && 
												containerIdList.get(j).toString().equals("43")){
											if( Integer.parseInt(OOGSlotClassValue)>0){
												ArrayList condtllist = new ArrayList();
												condtllist.add(containerIdList.get(j).toString());
												condtllist.add(String.valueOf(OOGSlotClassValue));
												condtllist.add(String.valueOf(rate/2));
												condtllist.add(String.valueOf(lumpsumrate));
												System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
												lodingContainerList.add(condtllist);
											}if(quantity-Integer.parseInt(OOGSlotClassValue)>0){
												ArrayList condtllist = new ArrayList();
												condtllist.add(containerIdList.get(j).toString());
												condtllist.add(String.valueOf(quantity-Integer.parseInt(OOGSlotClassValue)));
												condtllist.add(String.valueOf(rate));
												condtllist.add(String.valueOf(lumpsumrate));
												System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
												lodingContainerList.add(condtllist);
											}
											
										}else{
											ArrayList condtllist = new ArrayList();
											condtllist.add(containerIdList.get(j).toString());
											condtllist.add(String.valueOf(quantity));
											condtllist.add(String.valueOf(rate));
											condtllist.add(String.valueOf(lumpsumrate));
											System.out.println("Rate-"+containerIdList.get(j).toString()+"-"+totBrkBULKCntQty+"-"+rate+"-"+lumpsumrate);
											lodingContainerList.add(condtllist);
										}
									}
								}
								if( (rate < 0 || rate == -1 || rate==-999) && !isDiscount){
									rate=0;
								}
								
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_OOG) && sectorCompany.equals("C0003") ){
									//rate=0;
									quantity = 0;
								}						
								
								if (surchargeList.get(i).toString().equals(SURCHARGE_CODE_RF) && special.equals("RFDRY") ){
									quantity = 0;
								}
								
								if ((surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR) || 
										surchargeList.get(i).toString().equals(SURCHARGE_CODE_OT_FR_IQKAZ)) && !special.equals("OT/FR IG") ){
									//rate=0;
									quantity = 0;
								}
								
								// Here multipling the qty and rate for every container
								if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
									total =  rate;
								}else{
									total = quantity * rate;	
								}
								
								
								if(tmpTotal > 0){
								total	= tmpTotal;
								}
								// System.out.println("TOTAL"+total);
								tot = tot + total;
								// System.out.println("TOT"+tot);
								if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
									surchargeList.clear();
									surchargeList.add("SC0001");
									surchargeList.add("SC0018");
									break;
								} else if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && (sectorCompany.equals("C0001") || sectorCompany.equals("C0028") || sectorCompany.equals("C0029")) && !surchargeList.get(i).toString().equalsIgnoreCase("SC0001") ) {
									surchargeList.clear();
									surchargeList.add("SC0001");
									surchargeList.add("SC0018");
								}
							}

							// Here calculating the total for every surcharges
							// System.out.println(Float.parseFloat(fractionTruncating(tot)));
							wholetotal = wholetotal + Float.parseFloat(fractionTruncating(tot));
							// System.out.println("whole"+wholetotal);
							// Here maping the loading container dtls with surcharge to
							// store on invoice con dtl
							if (lodingContainerList.size() > 0) {
								surchargeContainerMap.put(surchargeList.get(i), lodingContainerList);
							}

							// Here we set surcharge total for storing this on
							// single_invoice_dtl table
							hm.put(surchargeList.get(i), String.valueOf(fractionTruncating(tot)));
						}
						if ((special.equalsIgnoreCase("BREAKBULK") || special.equalsIgnoreCase("LUMPSUM")) && sectorCompany.equals("C0001")) {
							break;
						}
					}
					
					List<Map<String, Object>> incntrDtlSub = new ArrayList<>();
					
					
					for (int k = 0; k < surchargeList.size(); k++) {

						String surNum = quotationDAO.getSurchargeNumber(surchargeList.get(k).toString());
						HashMap cntrmap = new HashMap();
						String caltotal = hm.get(surchargeList.get(k)).toString();

						if (Double.parseDouble(caltotal) != 0) {

							double totwithExrate = Double.parseDouble(caltotal) * (exchangeRate);

							double settotal = Double.parseDouble(caltotal);

							
							if ("C0001".equals(company)) {
								if(!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(pol))&& 
										!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(pod)) && 
										!"".equalsIgnoreCase(CommonUtil.returnEmptyForNull(payercode)) ){
									
//										String clientType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.CLIENT_TYPE,new Object[]{payercode},String.class);
//										
//										String serviceType = jdbcTemplate.queryForObject(InvoiceGenerateQuery.SERVICE_TYPE,new Object[]{surNum},String.class);
										
										String serviceProvided = "";
										
									/*if("Y".equalsIgnoreCase(allInRate)){
										serviceType = "Freight Service";
									}*/
									
//										if(pod.matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") && 
//												pol.matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH")){  //UAE PORTS check..
//											
//												serviceProvided = "domestic";
//												
//										}else{
//											
//											if("Freight Service".equalsIgnoreCase(serviceType.trim())){
//												serviceProvided = "Both";
//												
//											}else {
//												
//												if(pod.matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH") || 
//														pol.matches("AEJE1|AEAJM|AEJE3|AERUW|AEJE2|AEKLF|AESHJ|AEKHL|AEQIW|AEFUJ|AEMKH|KHL ANCH|JEA ANCH"))  //UAE PORTS check..
//													serviceProvided = "domestic";
//												else
//													serviceProvided = "international";
//											}
//										}
//											List<Map<String, Object>> rows = jdbcTemplate.queryForList(InvoiceGenerateQuery.GET_TAX,
//													new Object[] { serviceType,serviceProvided,clientType });
									
//									double taxtotwithExrate = totwithExrate * ( Double.parseDouble(listinvoice.getTaxPerc()) / 100 ) ;
	
//									double taxsettotal = settotal * ( Double.parseDouble(listinvoice.getTaxPerc()) / 100 );
									
//									jdbcTemplate.update(InvoiceGenerateQuery.addInvoice3, invoiceNumber, slno, listinvoice.getTaxAccount(), surNum, taxsettotal, taxtotwithExrate);
//									++slno;
									
//									totalUSDTaxAmount = totalUSDTaxAmount+taxsettotal;
									
									
									ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());
									System.out.println("Inv container start");
									for (int cnt = 0; cnt < condtllist.size(); cnt++) {
										ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
										cntrmap = new HashMap();
//										addInvoiceConDtl(invNo, condtlvallist.get(0).toString(), surchargeList.get(k).toString(),
//												Integer.parseInt(condtlvallist.get(1).toString()), Float.parseFloat(condtlvallist.get(2).toString()),
//												pol,pod, Float.parseFloat(condtlvallist.get(3).toString()),
//												"","",exchangeRate);
										cntrmap.put("sur_id", surchargeList.get(k).toString());
										cntrmap.put("qty", Integer.parseInt(condtlvallist.get(1).toString()));
										cntrmap.put("container_type", condtlvallist.get(0).toString() );
										cntrmap.put("rate", Float.parseFloat(condtlvallist.get(2).toString()));
										incntrDtlSub.add(cntrmap);
									}
								}
							}else{
								ArrayList condtllist = (ArrayList) surchargeContainerMap.get(surchargeList.get(k).toString());
								System.out.println("Inv container start");
								for (int cnt = 0; cnt < condtllist.size(); cnt++) {
									System.out.println("cont"+cnt);
									cntrmap = new HashMap();
									ArrayList condtlvallist = (ArrayList) condtllist.get(cnt);
//									addInvoiceConDtl(invNo, condtlvallist.get(0).toString(), surchargeList.get(k).toString(),
//											Integer.parseInt(condtlvallist.get(1).toString()), Float.parseFloat(condtlvallist.get(2).toString()),
//											pol,pod, Float.parseFloat(condtlvallist.get(3).toString()),
//											"","",exchangeRate);
									cntrmap.put("sur_id", surchargeList.get(k).toString());
									cntrmap.put("qty", Integer.parseInt(condtlvallist.get(1).toString()));
									cntrmap.put("container_type", condtlvallist.get(0).toString() );
									cntrmap.put("rate", Float.parseFloat(condtlvallist.get(2).toString()));
									incntrDtlSub.add(cntrmap);
								}
							}
						}
					}
					
					
					
					////////////////////////
					////get inv cntr dtls ///
//					List<Map<String, Object>> incntrDtl = quotationDAO.getinvConDtl(invNo); 
					List<Map<String, Object>> incntrDtl = incntrDtlSub;
					///iterate inv cntr dtls ///
					for (Map row : incntrDtl) {
						float rate1 = 0;
						DebitQuotationBean bean = new DebitQuotationBean();
						if( qtsurchrgeList.contains(row.get("sur_id")) && !row.get("sur_id").equals("SC0001") ){
							rate1 = quotationDAO.gettingRateNew(obj.getQuotationNo(), (String) containerMapList.get(row.get("container_type")), dnhdr.getNewPol(),
									dnhdr.getNewPod(), (String)row.get("sur_id"),dnhdr.getSectorCode());
						
							if(rate1>0){
								double bc = rate1*((Integer)row.get("qty"));
								double tc = bc*dnhdr.getExchangeRate() ;
								String narration = (String) containerMapList.get(row.get("container_type")) +"*"+row.get("qty")+" @USD "+rate1;
								if(surchargeContainerMapNew.containsKey(row.get("sur_id")) ){
									ArrayList tmp = (ArrayList) surchargeContainerMapNew.get(row.get("sur_id"));
									ArrayList tmp1 = new ArrayList<>();
									tmp1.add(tmp.get(0).toString()+"\n "+narration);
									tmp1.add( ((double) tmp.get(1)) +bc);
									tmp1.add( ((double) tmp.get(2)) +tc);
									surchargeContainerMapNew.put(row.get("sur_id"), tmp1);
								} else{
									ArrayList lodingContainerList = new ArrayList();
									lodingContainerList.add(narration);
									lodingContainerList.add(bc);
									lodingContainerList.add(tc);
									surchargeContainerMapNew.put(row.get("sur_id"), lodingContainerList);	
								}
							}
						}
					}
					List<DebitNoteDetailBean> debittables = new ArrayList<>();
					if(!surchargeContainerMapNew.isEmpty()){
						String[] keyary = (String[]) surchargeContainerMapNew.keySet().toArray(new String[0]);
						double bc_amount = 0,tc_amount=0;
						for ( String key : keyary ) {
							DebitNoteDetailBean dtl = new DebitNoteDetailBean();
							ArrayList dtlary = (ArrayList) surchargeContainerMapNew.get(key);
							dtl.setDrdtlAccountHead(quotationDAO.getSurchargeNumber(key));
							dtl.setAccountHeadName((String) srgMp.get(key));
							dtl.setDtlNarration((String)dtlary.get(0));
							dtl.setBcAmount((double)dtlary.get(1));
							dtl.setTcAmount((double)dtlary.get(2));
							dtl.setVesselCode(dnhdr.getVesselCode());
							dtl.setVoyageCode(dnhdr.getVoyage());
							dtl.setSectorCode(dnhdr.getSectorCode());
							debittables.add(dtl);
							bc_amount+=dtl.getBcAmount();
							tc_amount+=dtl.getTcAmount();
						}
						dnhdr.setBcAmount(bc_amount);
						dnhdr.setTcAmount(tc_amount);
						dnhdr.setNarration("New Debit for OF");
					}
					dnhdr.setDebittables(debittables);
					dndtl.add(dnhdr);
					rsBean.setDebitList(dndtl);
				}
				
				
				rsBean.setSuccess(true);
			}else{
				rsBean.setSuccess(false);
				rsBean.setMessage("Quote not available");
			}
		}catch(Exception e){
			rsBean.setSuccess(false);
			e.printStackTrace();
		}
		return rsBean;
	} 
	
	@Override
	public DebitQuotationResultBean saveDebit(DebitQuotationResultBean obj) {
		DebitQuotationResultBean rsBean = new DebitQuotationResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try{
			for(DebitNoteBean dbn : obj.getDebitList()){
				if(dbn.getBcAmount()>0 ){
					objDebitNoteDAO.saveDebitNoteData(dbn, userDetails.getUserId());	
				}else{
					rsBean.setMessage("Amount should be greater than 0!");
					break;
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		rsBean.setSuccess(true);
		return rsBean;
	}
	
	@Override
	public List<CommonUtilityBean> getdqlist(){
		return quotationDAO.getdqlist();
	}
	
	public static String fractionTruncating(float tot) {
		String retAmount = null;
		String temp = String.valueOf(tot);
		String full = null;
		String fraction = null;

		for (int i = 1; i < temp.length(); i++) {
			char tempchar = temp.charAt(i);
			if (".".equals(String.valueOf(tempchar))) {
				full = temp.substring(0, i);
				fraction = temp.substring(i + 1, temp.length());
				if (fraction.length() > 2) {
					fraction = fraction.substring(0, 2);
				}
				if (fraction.length() == 1) {
					fraction = fraction + "0";
				}
			}
		}
		retAmount = full + "." + fraction;
		return retAmount;
	}
	
	public static boolean checkRateForDiscount(float rate, String surId, String qtnNo, String pol, String pod){
		boolean isDiscount = false;
		////// /// qtnNo param included for future purpose/////
//		For BAF discount exactly rate is -1...BAF. for baf null is -999
//		Jebel ali to Sharjah vv
//		Jebel ali to Khalifa vv
//		Jebel ali to Ajman vv
//		Jebel ali to Umm al Quwain vv
//		Khalifa to Ajman vv
//		Khalifa to Sharjah vv
		try{
			if(rate>0){
				isDiscount = true;
			} else{
				if(rate==-999){
					/////considered as null value for invoicing///
					isDiscount = false;
				} else if(surId.equals("SC0011") && rate!=-1 && rate !=0){
					isDiscount = true;
				} else if(surId.equals("SC0011") && rate==-1 && rate !=0  ){
					isDiscount = true;
				} else{
					isDiscount = false;
				}
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return isDiscount;
	}
}
