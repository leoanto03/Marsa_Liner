package com.feedertech.finance.transaction.remittancePaid;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.controlscreen.payersuppliermapping.PayerSupplierMappingBean;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@Component
public class RemittancePaidServiceImpl implements RemittancePaidService {
	@Autowired
	RemittancePaidDAO objCashBankReceiptDAO;

	@Override
	public RemittancePaidResultBean getBankDrpDwn() throws CustomException {
		return objCashBankReceiptDAO.getBankDrpDwn();
	}
	

	@Override
	public RemittancePaidResultBean getCashDrpDwn() throws CustomException {
		return objCashBankReceiptDAO.getCashDrpDwn();
	}

	
	@Override
	public RemittancePaidResultBean getCurrencyAndExchangeRate(String accountNo) throws CustomException {
		return objCashBankReceiptDAO.getCurrencyAndExchangeRate(accountNo);
	}

	@Override
	public List<RemittancePaidListBean> getCashBankReceiptHdrList(int limit, int offset, String formCode, String userId) {
		return objCashBankReceiptDAO.getCashBankReceiptHdrList(limit, offset, formCode, userId);
	}

	@Override
	public List<RemittancePaidListBean> getCashBankReceiptHdrListdraft(int limit, int offset, String formCode, String userId) {
		return objCashBankReceiptDAO.getCashBankReceiptHdrListdraft(limit, offset, formCode, userId);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public RemittancePaidResultBean addCashBankReceiptHdr(RemittancePaidListBean objCashBankReceiptListBean, String userId, String companyCode) throws CustomException {
		return objCashBankReceiptDAO.addCashBankReceiptHdr(objCashBankReceiptListBean, userId, companyCode);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public RemittancePaidResultBean addCashBankReceiptHdrDraft(RemittancePaidListBean objCashBankReceiptListBean, String userId, String companyCode) throws CustomException {
		return objCashBankReceiptDAO.addCashBankReceiptHdrDraft(objCashBankReceiptListBean, userId, companyCode);
	}

	@Override
	public boolean deleteCBReceiptData(String voucherNo) {
		return objCashBankReceiptDAO.deleteCashBankReceiptData(voucherNo);
	}

	@Override
	public RemittancePaidListBean getReceiptVoucherDetailforEdit(String voucherNo) {
		return objCashBankReceiptDAO.getReceiptVoucherDetailforEdit(voucherNo);
	}

	@Override
	public RemittancePaidListBean getReceiptHdrforEdit(String voucherNo) {
		return objCashBankReceiptDAO.getReceiptHdrforEdit(voucherNo);
	}

	@Override
	public boolean updateCashBankReceiptData(RemittancePaidListBean objCashBankReceiptListBean) {
		return objCashBankReceiptDAO.updateCashBankReceiptData(objCashBankReceiptListBean);
	}

	@Override
	public RemittancePaidResultBean getCompanyListWithUser(String userId, String companyCode) {
		return objCashBankReceiptDAO.getCompanyListWithUser(userId, companyCode);
	}
	
	@Override
	public List<RemittancePaidListBean> getVoucherno(String pocode) {
		return objCashBankReceiptDAO.getVoucherno(pocode);
	}
	
	@Override
	public List<RemittancePaidListBean> getVouchernono(String pocode) {
		return objCashBankReceiptDAO.getVouchernono(pocode);
	}

	@Override
	public List<SelectivityBean> getIACustomerList() {
		return objCashBankReceiptDAO.getIACustomerList();
	}

	@Override
	public List<SelectivityBean> getIAReceiptList(String sCustomerCode) {
		return objCashBankReceiptDAO.getIAReceiptList(sCustomerCode);
	}

	@Override
	public List<SelectivityBean> getIAReceiptListWithCompany(String sCustomerCode, String scompanyCode) {
		return objCashBankReceiptDAO.getIAReceiptListWithCompany(sCustomerCode, scompanyCode);
	}
	
	@Override
	public List<SelectivityBean> getPIAReceiptListWithCompany(String sCustomerCode, String scompanyCode) {
		return objCashBankReceiptDAO.getPIAReceiptListWithCompany(sCustomerCode, scompanyCode);
	}


	@Override
	public RPInvoiceAllocationBean getAdvanceAmount(String sReceiptCode, String scustomerCode, String sCompanyCode) {
		return objCashBankReceiptDAO.getAdvanceAmount(sReceiptCode, scustomerCode, sCompanyCode);
	}
	
	@Override
	public RPInvoiceAllocationBean getAdvanceAmountProforma(String sReceiptCode, String scustomerCode, String sCompanyCode) {
		return objCashBankReceiptDAO.getAdvanceAmountProforma(sReceiptCode, scustomerCode, sCompanyCode);
	}


	@Override
	public List<RPInvoiceAllocationBean> getPendingInvoices(String sCustomerCode) {
		return objCashBankReceiptDAO.getPendingInvoices(sCustomerCode);
	}

	@Override
	public List<RPInvoiceAllocationBean> getPendingInvoicesWithCompany(String sCustomerCode, String scompanyCode) {
		return objCashBankReceiptDAO.getPendingInvoicesWithCompany(sCustomerCode, scompanyCode);
	}
	
	@Override
	public List<RPInvoiceAllocationBean> getPendingProformaInvoicesWithCompany(String sCustomerCode, String scompanyCode) {
		return objCashBankReceiptDAO.getPendingProformaInvoicesWithCompany(sCustomerCode, scompanyCode);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public boolean allocateInvoice(RemittancePaidResultBean objCashBankReceiptResultBean) {
		return objCashBankReceiptDAO.allocateInvoice(objCashBankReceiptResultBean);
	}
	
	@Override
	@Transactional(rollbackFor = Exception.class)
	public boolean allocateProformaInvoice(RemittancePaidResultBean objCashBankReceiptResultBean) {
		return objCashBankReceiptDAO.allocateProformaInvoice(objCashBankReceiptResultBean);
	}
	

	@Override
	public String reverseReceipt(RemittancePaidListBean voucherBean) {
		return objCashBankReceiptDAO.reverseReceipt(voucherBean);
	}

	@Override
	public RemittancePaidListBean getReceiptVoucherforView(String voucherNo) {
		return objCashBankReceiptDAO.getReceiptVoucherforView(voucherNo);
	}

	@Override
	public RemittancePaidListBean getReceiptVoucherforPrint(String voucherNo, String voucherNo1, String voucherNo2, String voucherNo3) {
		return objCashBankReceiptDAO.getReceiptVoucherforPrint(voucherNo, voucherNo1, voucherNo2, voucherNo3);
	}

	@Override
	public List<RemittancePaidListBean> getCashBankReceiptAgencyList(int limit, int offset, String formCode, String userId) {
		return objCashBankReceiptDAO.getCashBankReceiptAgencyList(limit, offset, formCode, userId);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public RemittancePaidResultBean addAgencyReceiptHdr(RemittancePaidListBean objCashBankReceiptListBean, String userId, String companyCode) throws ParseException {
		return objCashBankReceiptDAO.addAgencyReceiptHdr(objCashBankReceiptListBean, userId, companyCode);
	}

	@Override
	public RemittancePaidListBean getAgencyReceiptVoucherDetailforView(String voucherNo) {
		return objCashBankReceiptDAO.getAgencyReceiptVoucherDetailforView(voucherNo);
	}

	@Override
	public RemittancePaidListBean getAgencyReceiptVoucherforPrint(String voucherNo, String voucherNo1, String voucherNo2, String voucherNo3) {
		return objCashBankReceiptDAO.getAgencyReceiptVoucherforPrint(voucherNo, voucherNo1, voucherNo2, voucherNo3);
	}

	@Override
	public List<ContraEntryBean> getContraEntryList() {
		return objCashBankReceiptDAO.getContraEntryList();
	}

	@Override
	public boolean setOff(RemittancePaidResultBean objCashBankReceiptResultBean) {
		return objCashBankReceiptDAO.setOff(objCashBankReceiptResultBean);
	}

	@Override
	public boolean setOffSupplierPayerInvoices(SetOffBean objSetOffBean) {
		return objCashBankReceiptDAO.setOffSupplierPayerInvoices(objSetOffBean);
	}

	@Override
	public List<SetOffBean> getsetOffList() {
		return objCashBankReceiptDAO.getsetOffList();
	}

	@Override
	public List<PayerSupplierMappingBean> getMappedPayerList() {
		return objCashBankReceiptDAO.getMappedPayerList();
	}

	@Override
	public List<PayerSupplierMappingBean> getMappedSupplierList(String sPayerCode) {
		return objCashBankReceiptDAO.getMappedSupplierList(sPayerCode);
	}

	@Override
	public RemittancePaidResultBean pendingInvoiceUpload(MultipartFile file, String customerCode) {
		RemittancePaidResultBean objResultBean = new RemittancePaidResultBean();
		ArrayList<RemittancePaidListBean> alPendingInvoices = new ArrayList<>();
		RemittancePaidListBean objCashBankReceiptListBean = new RemittancePaidListBean();
		String fileName = file.getOriginalFilename();
		Iterator<Row> rowIterator = null;
		int stopExec = 0;
		Workbook workbook = null;
		StringBuffer sb = new StringBuffer();
		String sMessage = "";
		try {
			if (fileName.endsWith("xls")) {
				workbook = new HSSFWorkbook(file.getInputStream());
				HSSFSheet sheet = (HSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
			} else if (fileName.endsWith("xlsx")) {
				workbook = new XSSFWorkbook(file.getInputStream());
				XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
			} else {
				sb.append("Not a valid file format");
			}
			int rowCnt = 0;
			while (rowIterator.hasNext()) {
				Row row = rowIterator.next();
				if (row != null) {

					rowCnt += 1;
					if (stopExec != 0) {
						break;
					}
					if (rowCnt > 2) {
						String customerEmptyCell = "";
						List<RPInvoiceAllocationBean> alDetailList = new ArrayList<>();
						RPInvoiceAllocationBean objInvoiceAllocBean = new RPInvoiceAllocationBean();
						Cell customerNameCell = row.getCell((short) 0);

						if (customerNameCell != null) {
							customerEmptyCell = customerNameCell.getStringCellValue().trim();
							if (customerEmptyCell.startsWith("##")) {
								break;
							} else {
								Cell invoiceNoCell = row.getCell((short) 1);
								Cell invoiceBilledAmt = row.getCell((short) 3);
								if (invoiceNoCell != null && invoiceBilledAmt != null) {
									String invoiceNo = invoiceNoCell.getStringCellValue().trim();
									double invoiceAmt = 0;
									boolean isInvoiceAvail = false;
									if (invoiceBilledAmt.getCellType() == invoiceBilledAmt.CELL_TYPE_NUMERIC) {
										invoiceAmt = invoiceBilledAmt.getNumericCellValue();
										objInvoiceAllocBean.setInvoiceAmount(invoiceAmt);
										isInvoiceAvail = checkPendingInvoices(customerNameCell, invoiceNo, objInvoiceAllocBean.getInvoiceAmount(), customerCode);
									} else if (invoiceBilledAmt.getCellType() == invoiceBilledAmt.CELL_TYPE_STRING) {
										invoiceAmt = invoiceBilledAmt.getNumericCellValue();
										if (invoiceBilledAmt.getStringCellValue().trim() != null && invoiceBilledAmt.getStringCellValue().trim() != "null"
												&& invoiceBilledAmt.getStringCellValue().trim() != "") {
											objInvoiceAllocBean.setInvoiceAmount(Double.parseDouble((invoiceBilledAmt.getStringCellValue().trim())));
											isInvoiceAvail = checkPendingInvoices(customerNameCell, invoiceNo, objInvoiceAllocBean.getInvoiceAmount(), customerCode);
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Invoice Amount is not valid");
											sb.append("\n");
										}
									} else {
										sb.append(" row- " + (rowCnt) + " : " + "Invoice Amount is not valid");
										sb.append("\n");
									}

									if (isInvoiceAvail) { // if Invoice avail
										if (customerNameCell != null) {
											customerEmptyCell = customerNameCell.getStringCellValue().trim();
											String customerAcctCode = objCashBankReceiptDAO.getCustomerCode(customerEmptyCell);
											if (customerAcctCode != null && customerAcctCode != "null" && customerAcctCode != "") {
												objInvoiceAllocBean.setCustomerCode(customerAcctCode);
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Customer is not valid");
												sb.append("\n");
											}
										}

										if (invoiceNo != null) {
											objInvoiceAllocBean.setInvoiceNo(invoiceNo);
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Invoice No should not be empty");
											sb.append("\n");
										}

										Cell invoiceDateCell = row.getCell((short) 2);

										java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd-M-yyyy");
										if (invoiceDateCell == null) {
											sb.append(" row -" + (rowCnt) + " : Inv Date is empty. ");
											sb.append("\n");
										} else if (invoiceDateCell.getCellType() == 1) {
											sb.append(" row- " + (rowCnt) + " : Inv Date Format Should be (DD/MM/YYYY). ");
											sb.append("\n");
										} else if (invoiceDateCell.getCellType() == 0) {
											objInvoiceAllocBean.setInvoiceDate(formatter.format(invoiceDateCell.getDateCellValue()));

										} else {
											sb.append(" row- " + (rowCnt) + " : Inv Date Format Should be (DD/MM/YYYY). ");
											sb.append("\n");
										}
										Cell receivedAmtUSDCell = row.getCell((short) 8);

										if (receivedAmtUSDCell.getCellType() == receivedAmtUSDCell.CELL_TYPE_NUMERIC) {
											double receivedAmtUSD = receivedAmtUSDCell.getNumericCellValue();
											objInvoiceAllocBean.setPaidBCAmount(receivedAmtUSD);
										} else if (receivedAmtUSDCell.getCellType() == receivedAmtUSDCell.CELL_TYPE_STRING) {
											if (receivedAmtUSDCell.getStringCellValue().trim() != null && receivedAmtUSDCell.getStringCellValue().trim() != "null"
													&& receivedAmtUSDCell.getStringCellValue().trim() != "") {
												objInvoiceAllocBean.setPaidBCAmount(Double.parseDouble((receivedAmtUSDCell.getStringCellValue().trim())));
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Received Amount USD is not valid");
												sb.append("\n");
											}
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Received Amount USD is not valid");
											sb.append("\n");
										}

										Cell currencyCell = row.getCell((short) 9);
										if (currencyCell != null) {
											if (currencyCell.getStringCellValue().trim() != null && currencyCell.getStringCellValue().trim() != "null"
													&& currencyCell.getStringCellValue().trim() != "") {
												objInvoiceAllocBean.setCurrencyCode(currencyCell.getStringCellValue().trim());
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Currency is not valid");
												sb.append("\n");
											}
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Currency should not be empty");
											sb.append("\n");
										}

										Cell exchangeRateCell = row.getCell((short) 10);
										if (exchangeRateCell.getCellType() == exchangeRateCell.CELL_TYPE_NUMERIC) {
											double exchangeRate = exchangeRateCell.getNumericCellValue();
											objInvoiceAllocBean.setExchangeRate(exchangeRate);
										} else if (exchangeRateCell.getCellType() == exchangeRateCell.CELL_TYPE_STRING) {
											if (exchangeRateCell.getStringCellValue().trim() != null && exchangeRateCell.getStringCellValue().trim() != "null"
													&& exchangeRateCell.getStringCellValue().trim() != "") {
												objInvoiceAllocBean.setExchangeRate(Double.parseDouble((exchangeRateCell.getStringCellValue().trim())));
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Exchange Rate is not valid");
												sb.append("\n");
											}
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Exchange Rate is not valid");
											sb.append("\n");
										}

										Cell receivedAmtLocalCell = row.getCell((short) 11);
										if (receivedAmtLocalCell.getCellType() == receivedAmtLocalCell.CELL_TYPE_NUMERIC) {
											double receivedAmtLocal = receivedAmtLocalCell.getNumericCellValue();
											objInvoiceAllocBean.setPaidTCAmount(receivedAmtLocal);
										} else if (receivedAmtLocalCell.getCellType() == receivedAmtLocalCell.CELL_TYPE_STRING) {
											if (receivedAmtLocalCell.getStringCellValue().trim() != null && receivedAmtLocalCell.getStringCellValue().trim() != "null"
													&& receivedAmtLocalCell.getStringCellValue().trim() != "") {
												objInvoiceAllocBean.setPaidTCAmount(Double.parseDouble((receivedAmtLocalCell.getStringCellValue().trim())));
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Received Amt (Local) is not valid");
												sb.append("\n");
											}
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Received Amt (Local) is not valid");
											sb.append("\n");
										}

										// alDetailList
										alDetailList.add(objInvoiceAllocBean);
										// alPendingInvoices
										objCashBankReceiptListBean.setCbInvoiceDtl(alDetailList);
									} else {
										sb.append(" row- " + (rowCnt) + " : " + "Given Invoice No and Billed Amount (USD) is not available for this Payer");
										sb.append("\n");
									}
								} else {
									sb.append(" row- " + (rowCnt) + " : " + "Invoice No and Invoice Amount should not be empty");
									sb.append("\n");
								}

							}
						} else {
							sb.append(" row- " + (rowCnt) + " : " + "Customer Name should not be empty");
							sb.append("\n");
						}
					}
				}
			}

			if (sb.toString().isEmpty()) {
				objResultBean.setCashBankReceiptListBean(objCashBankReceiptListBean);
				sMessage = sb.toString();
				objResultBean.setMessage(sMessage);
			} else {
				sMessage = sb.toString();
				objResultBean.setMessage(sMessage);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

	private boolean checkPendingInvoices(Cell customerNameCell, String invoiceNo, double invoiceAmt, String customerCode) {
		boolean isSuccess = false;
		List<RPInvoiceAllocationBean> lPendingInvoiceList = new ArrayList<>();
		try {
			lPendingInvoiceList = objCashBankReceiptDAO.getPendingInvoices(customerCode);
			if (lPendingInvoiceList.size() > 0) {
				for (RPInvoiceAllocationBean row : lPendingInvoiceList) {
					if (row.getInvoiceNo().equalsIgnoreCase(invoiceNo) && row.getInvoiceAmount() == invoiceAmt) {
						isSuccess = true;
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return isSuccess;
	}

	@Override
	public List<ContraEntryBean> getContraView(String contraNo) {
		return objCashBankReceiptDAO.getContraView(contraNo);
	}

	@Override
	public RemittancePaidResultBean getSetOffView(String setOff) {
		return objCashBankReceiptDAO.getSetOffView(setOff);
	}

	@Override
	public List<SelectivityBean> getAgentHdrList() {
		return objCashBankReceiptDAO.getAgentHdrList();
	}

	@Override
	public boolean getloggedcompany(String closingDate) {
		// TODO Auto-generated method stub
		return objCashBankReceiptDAO.getloggedcompany(closingDate);
	}

	@Override
	public boolean checkOwnerUser() {
		// TODO Auto-generated method stub
		return objCashBankReceiptDAO.checkOwnerUser();
	}

	@Override
	public List<RemittancePaidListBean> getVoucherCode(String quotation) {
		// TODO Auto-generated method stub
		return objCashBankReceiptDAO.getVoucherCode(quotation);
	}

	@Override
	public List<RemittancePaidListBean> getCashBankReceiptAllList(int limit, int offset, String formCode, String userId) {
		// TODO Auto-generated method stub
		return objCashBankReceiptDAO.getCashBankReceiptAllList(limit, offset, formCode, userId);
	}
	
	@Override
	public List<RemittancePaidListBean> getCashBankReceiptSearchList(int limit, int offset, String formCode, String userId,String voucherNo) {
		// TODO Auto-generated method stub
		return objCashBankReceiptDAO.getCashBankReceiptSearchList(limit, offset, formCode, userId,voucherNo);
	}
	
	

	@Override
	public void excellexport(RemittancePaidResultBean objWholeData, String filepath, String fileNme) {

		try {
			
			
			List<SetOffBean> finalsetoff;
			finalsetoff = objCashBankReceiptDAO.getsetOffListExportExcel(objWholeData, fileNme);
			


			// Blank workbook
						HSSFWorkbook workbook = new HSSFWorkbook();
						HSSFCellStyle my_style = workbook.createCellStyle();
						my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
						my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
						my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
						my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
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
						HSSFCellStyle my_style1 = workbook.createCellStyle();
						my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
						my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
						my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
						my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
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
						HSSFCellStyle my_style2 = workbook.createCellStyle();
						my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
						my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
						my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

						HSSFCellStyle my_style3 = workbook.createCellStyle();
						my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			// Create a blank sheet
						HSSFSheet excelSheet = workbook.createSheet("SetOff");

						// set main header
						setExcelMainHeader(excelSheet, my_style);

						// set header
						setExcelSubHeader(excelSheet, my_style1);

						// set Data
						setExcelRows(excelSheet, objWholeData, my_style1, my_style2, my_style3, finalsetoff);

						for (int i = 0; i < 12; i++) {
							excelSheet.autoSizeColumn(i);
						}

			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "SetOff";
			}
			writeExcelExcelExport(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	

	@Override
	public void generateExcelContra(RemittancePaidResultBean objWholeData, String filepath, String fileNme) {

		try {
			
			
			List<SetOffBean> finalsetoff;
			finalsetoff = objCashBankReceiptDAO.getContraListExportExcel(objWholeData, fileNme);
			


			// Blank workbook
						HSSFWorkbook workbook = new HSSFWorkbook();
						HSSFCellStyle my_style = workbook.createCellStyle();
						my_style.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
						my_style.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
						my_style.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
						my_style.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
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
						HSSFCellStyle my_style1 = workbook.createCellStyle();
						my_style1.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
						my_style1.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
						my_style1.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
						my_style1.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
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
						HSSFCellStyle my_style2 = workbook.createCellStyle();
						my_style2.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						my_style2.setBorderRight(HSSFCellStyle.BORDER_THIN);
						my_style2.setBorderTop(HSSFCellStyle.BORDER_THIN);
						my_style2.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						my_style2.setAlignment(HSSFCellStyle.ALIGN_LEFT);

						HSSFCellStyle my_style3 = workbook.createCellStyle();
						my_style3.setBorderLeft(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderRight(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderTop(HSSFCellStyle.BORDER_THIN);
						my_style3.setBorderBottom(HSSFCellStyle.BORDER_THIN);
						my_style3.setAlignment(HSSFCellStyle.ALIGN_RIGHT);

			// Create a blank sheet -CONTRA
						HSSFSheet excelSheet = workbook.createSheet("Contra");

						// set main header
						setExcelMainHeaderContra(excelSheet, my_style);

						// set header
						setExcelSubHeaderContra(excelSheet, my_style1);

						// set Data
						setExcelRowsContra(excelSheet, objWholeData, my_style1, my_style2, my_style3, finalsetoff);

						for (int i = 0; i < 12; i++) {
							excelSheet.autoSizeColumn(i);
						}

			String fileName = null;
			if (fileNme != null) {
				fileName = fileNme;
			} else {
				fileName = "Contra";
			}
			writeExcelExcelExport(workbook, filepath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private void setExcelMainHeader(HSSFSheet excelsheet, HSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 18));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("SetOff List");

	}
	
	private void setExcelMainHeaderContra(HSSFSheet excelsheet, HSSFCellStyle mainHeaderstyle) {
		Row row = excelsheet.createRow(0);
		excelsheet.addMergedRegion(new CellRangeAddress(0, 1, 0, 13));
		Cell cell = row.createCell((short) 0);
		cell.setCellStyle(mainHeaderstyle);
		cell.setCellValue("Contra List");

	}
	private void setExcelSubHeader(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 2);
//			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Set Off No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Set Off Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer Code");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer Name");
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer Invoice");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice Date");
			

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TC Amount");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BC Amount");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Service");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");
			

			
			

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sailing Date");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Supplier Code");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Supplier Name");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Supplier Invoice");
			
			

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice Date");
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TC Amount");
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BC Amount");


		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void setExcelSubHeaderContra(HSSFSheet excelsheet, HSSFCellStyle subHeaderStyle) {
		try {
			int count = 0;
			Row row = excelsheet.createRow((short) 2);
//			row.setHeight((short) 700);
			subHeaderStyle.setWrapText(true);

			Cell cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Contra No");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Contra Date");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer Code");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer Name");
			
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Payer Invoice");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Invoice Date");
			

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("TC Amount");

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("BC Amount");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Voyage");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Service");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POL");
			
			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("POD");
			

			
			

			cell = row.createCell(count++);
			cell.setCellStyle(subHeaderStyle);
			cell.setCellValue("Sailing Date");
			
			

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void setExcelRows(HSSFSheet excelsheet, RemittancePaidResultBean objWholeData,  HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, List<SetOffBean> listofvalues) {
		List<SetOffBean> lcontainerBean = objWholeData.getlSetOffList();
		

		int record = 3, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;
		double amount =0.00;

		try {
		
			for(SetOffBean listset:listofvalues){
				Row row = excelsheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 20; i++) {
					excelsheet.autoSizeColumn(i);
				}



				firstRow = record;
				int rownr = 0;
				
				int secondgroup=record;
				if (listset.getLsupplierpendingExcel().size() > 0) {
					

					 
					for (SetOffBean supplierinvoices : listset.getLsupplierpendingExcel()) {
						Row rowsgnew = excelsheet.createRow((short) record++);
						rowsgnew.setHeight((short) 350);
						firstSgRow = record;

						Cell cell41 = rowsgnew.createCell(0);
						cell41.setCellStyle(my_style2);
						cell41.setCellValue(supplierinvoices.getRecNo());
						
						Cell cell414 = rowsgnew.createCell(1);
						cell414.setCellStyle(my_style2);
						cell414.setCellValue(supplierinvoices.getRecDt());
						
						
						Cell cells3 = rowsgnew.createCell(2);
						cells3.setCellStyle(my_style2);
						cells3.setCellValue(supplierinvoices.getPayerCode());
						
						Cell cells4 = rowsgnew.createCell(3);
						cells4.setCellStyle(my_style2);
						cells4.setCellValue(supplierinvoices.getPayerName());
						
						
						Cell cellsg24 = rowsgnew.createCell(4);
						cellsg24.setCellStyle(my_style2);
						cellsg24.setCellValue(supplierinvoices.getInvoiceNo());
						

						Cell cellsg25 = rowsgnew.createCell(5);
						cellsg25.setCellStyle(my_style2);
						cellsg25.setCellValue(supplierinvoices.getDocDate());
						
						Cell cellsg245 = rowsgnew.createCell(6);
						cellsg245.setCellStyle(my_style2);
						cellsg245.setCellValue(supplierinvoices.getTcAmount());
						
						Cell cellsg246 = rowsgnew.createCell(7);
						cellsg246.setCellStyle(my_style2);
						cellsg246.setCellValue(supplierinvoices.getBcAmount());
						
						
						Cell cells9 = rowsgnew.createCell(8);
						cells9.setCellStyle(my_style2);
						cells9.setCellValue(supplierinvoices.getVoyage());
						
						
						Cell cells7 = rowsgnew.createCell(9);
						cells7.setCellStyle(my_style2);
						cells7.setCellValue(supplierinvoices.getService());
						
						
						Cell cells68 = rowsgnew.createCell(10);
						cells68.setCellStyle(my_style2);
						cells68.setCellValue(supplierinvoices.getPol());
						
						
						Cell cells6 = rowsgnew.createCell(11);
						cells6.setCellStyle(my_style2);
						cells6.setCellValue(supplierinvoices.getPod());
						
						
						Cell cells31 = rowsgnew.createCell(12);
						cells31.setCellStyle(my_style2);
						cells31.setCellValue(supplierinvoices.getSailingDate());
						
					
					
					}
				}
				if (listset.getLpayerpendingExcel().size() <= 0) {
					Row rowsg = null;
					
					for (int i = 0; i < 20; i++) {
						excelsheet.autoSizeColumn(i);
					}


					if(secondgroup>record){
						rowsg = excelsheet.createRow((short) secondgroup++);
					}else{
						rowsg=excelsheet.getRow((short) secondgroup++);
					}
					if(rowsg !=null){
					rowsg.setHeight((short) 350);
					
					Cell cellr1 = rowsg.createCell(13);
					cellr1.setCellStyle(my_style2);
					cellr1.setCellValue(listset.getSupplierCode());
					
					Cell cellr12 = rowsg.createCell(14);
					cellr12.setCellStyle(my_style2);
					cellr12.setCellValue(listset.getSupplierName());
					
					Cell cellr121 = rowsg.createCell(15);
					cellr121.setCellStyle(my_style2);
					cellr121.setCellValue(listset.getAccountCode());

					Cell cellr112 = rowsg.createCell(17);
					cellr112.setCellStyle(my_style2);
					cellr112.setCellValue(listset.getSupplierDisputedRevenue());
					
					Cell cellr132 = rowsg.createCell(18);
					cellr132.setCellStyle(my_style2);
					cellr132.setCellValue(listset.getSupplierDisputedRevenue());
					}

				}
				else{
					for (SetOffBean payerInvoices : listset.getLpayerpendingExcel()) {
						Row rowsg = null;
						
						for (int i = 0; i < 20; i++) {
							excelsheet.autoSizeColumn(i);
						}


						if(secondgroup>record){
							rowsg = excelsheet.createRow((short) secondgroup++);
						}else{
							rowsg=excelsheet.getRow((short) secondgroup++);
						}
						if(rowsg !=null){
						rowsg.setHeight((short) 350);
						
						
						Cell cellr1 = rowsg.createCell(13);
						cellr1.setCellStyle(my_style2);
						cellr1.setCellValue(payerInvoices.getSupplierCode());
						
						Cell cellr12 = rowsg.createCell(14);
						cellr12.setCellStyle(my_style2);
						cellr12.setCellValue(payerInvoices.getSupplierName());
						
						
						Cell cellsg0 = rowsg.createCell(15);
						cellsg0.setCellStyle(my_style2);
						cellsg0.setCellValue(payerInvoices.getInvoiceNo());
						
						Cell cellsg04 = rowsg.createCell(16);
						cellsg04.setCellStyle(my_style2);
						cellsg04.setCellValue(payerInvoices.getDocDate());
						
						
						
//						rowsg.createCell(1).setCellStyle(my_style2);

						Cell cellsg2 = rowsg.createCell(17);
						cellsg2.setCellStyle(my_style2);
						cellsg2.setCellValue(payerInvoices.getTcAmount());
						
						Cell cellsg22= rowsg.createCell(18);
						cellsg22.setCellStyle(my_style2);
						cellsg22.setCellValue(payerInvoices.getBcAmount());
						}
					}
				}
				

				
				lastRow = secondgroup>record?secondgroup:record;
//				excelsheet.groupRow(firstRow, lastRow);
			//	excelsheet.setRowGroupCollapsed(firstRow, true);
//				excelsheet.setRowGroupCollapsed(lastRow, true);

			
			
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	
	private void setExcelRowsContra(HSSFSheet excelsheet, RemittancePaidResultBean objWholeData,  HSSFCellStyle my_style1, HSSFCellStyle my_style2,
			HSSFCellStyle my_style3, List<SetOffBean> listofvalues) {
		List<SetOffBean> lcontainerBean = objWholeData.getlSetOffList();
		

		int record = 3, sno = 1;
		int firstRow = 0, firstSgRow = 0;
		int lastRow = 0;
		double amount =0.00;

		try {
		
			for(SetOffBean listset:listofvalues){
				Row row = excelsheet.createRow((short) record++);
				row.setHeight((short) 350);
				for (int i = 0; i < 20; i++) {
					excelsheet.autoSizeColumn(i);
				}



				firstRow = record;
				int rownr = 0;
				
				int secondgroup=record;
				if (listset.getLpayerpendingExcel().size() > 0) {
					

					 
					for (SetOffBean supplierinvoices : listset.getLpayerpendingExcel()) {
						Row rowsgnew = excelsheet.createRow((short) record++);
						rowsgnew.setHeight((short) 350);
						firstSgRow = record;

						Cell cell41 = rowsgnew.createCell(0);
						cell41.setCellStyle(my_style2);
						cell41.setCellValue(supplierinvoices.getRecNo());
						
						Cell cell414 = rowsgnew.createCell(1);
						cell414.setCellStyle(my_style2);
						cell414.setCellValue(supplierinvoices.getRecDt());
						
						
						Cell cells3 = rowsgnew.createCell(2);
						cells3.setCellStyle(my_style2);
						cells3.setCellValue(supplierinvoices.getPayerCode());
						
						Cell cells4 = rowsgnew.createCell(3);
						cells4.setCellStyle(my_style2);
						cells4.setCellValue(supplierinvoices.getPayerName());
						
						
						Cell cellsg24 = rowsgnew.createCell(4);
						cellsg24.setCellStyle(my_style2);
						cellsg24.setCellValue(supplierinvoices.getInvoiceNo());
						

						Cell cellsg25 = rowsgnew.createCell(5);
						cellsg25.setCellStyle(my_style2);
						cellsg25.setCellValue(supplierinvoices.getDocDate());
						
						Cell cellsg245 = rowsgnew.createCell(6);
						cellsg245.setCellStyle(my_style2);
						cellsg245.setCellValue(supplierinvoices.getTcAmount());
						
						Cell cellsg246 = rowsgnew.createCell(7);
						cellsg246.setCellStyle(my_style2);
						cellsg246.setCellValue(supplierinvoices.getBcAmount());
						
						
						Cell cells9 = rowsgnew.createCell(8);
						cells9.setCellStyle(my_style2);
						cells9.setCellValue(supplierinvoices.getVoyage());
						
						
						Cell cells7 = rowsgnew.createCell(9);
						cells7.setCellStyle(my_style2);
						cells7.setCellValue(supplierinvoices.getService());
						
						
						Cell cells68 = rowsgnew.createCell(10);
						cells68.setCellStyle(my_style2);
						cells68.setCellValue(supplierinvoices.getPol());
						
						
						Cell cells6 = rowsgnew.createCell(11);
						cells6.setCellStyle(my_style2);
						cells6.setCellValue(supplierinvoices.getPod());
						
						
						Cell cells31 = rowsgnew.createCell(12);
						cells31.setCellStyle(my_style2);
						cells31.setCellValue(supplierinvoices.getSailingDate());
						
					
					
					}
				}
				
			
			
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}


	private void writeExcel(XSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("PayerMaster")) {
			fileName = filePath + "/" + filePathName + ".xlsx";
		} else {
			fileName = filePath + "/PayerMaster.xlsx";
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
	public String exportToExcel(String sFilePath, String voucherNo) {
		String number = "";
		try {

			List<QuotationFileBean> quotCharges = new ArrayList<>();
			List<String> files = new ArrayList<>();

			String filepath = ConfigurationProps.quotationFilesPath + "/" + voucherNo;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {

					} else {
						QuotationFileBean bean = new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(filepath);
						bean.setInvoice(voucherNo);
						;
						quotCharges.add(bean);
						sFilePath = ConfigurationProps.quotationFilesPath+"/"+voucherNo;

						
						String fname = bean.getFilename();
						String fname2 = sFilePath+"/"+bean.getFilename();
						
						files.add(fname2);
						//mfe.zipFiles(files);

					}
				}
			}
			
			

		//	sFilePath = ConfigurationProps.quotationFilesPath+"/"+voucherNo;



			String fileName = voucherNo;
			compressFileNew(files, sFilePath , fileName);

		} catch (Exception e) {
			e.printStackTrace();

		}

		return  voucherNo;
	}
	
	private void writeExcelExcelExport(HSSFWorkbook workbook, String filePath, String filePathName) {
		String fileName = null;
		if (!filePathName.equals("PayerMaster")) {
			fileName = filePath + "/" + filePathName + ".xls";
		} else {
			fileName = filePath + "/PayerMaster.xls";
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


	public static void compressFileNew(List<String> files, String sFilePath, String fileName) {
		 FileOutputStream fos = null;
	        ZipOutputStream zipOut = null;
	        FileInputStream fis = null;
		try {
            fos = new FileOutputStream(sFilePath+".zip");
            zipOut = new ZipOutputStream(new BufferedOutputStream(fos));
            for(String filePath:files){
                File input = new File(filePath);
                fis = new FileInputStream(input);
                ZipEntry ze = new ZipEntry(input.getName());
                System.out.println("Zipping the file: "+input.getName());
                zipOut.putNextEntry(ze);
                byte[] tmp = new byte[4*1024];
                int size = 0;
                while((size = fis.read(tmp)) != -1){
                    zipOut.write(tmp, 0, size);
                }
                zipOut.flush();
                fis.close();
            }
            zipOut.close();
            System.out.println("Done... Zipped the files...");
        } catch (FileNotFoundException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
		catch (IOException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        } finally{
            try{
                if(fos != null) fos.close();
            } catch(Exception ex){
                 
            }
        }

	}

	public static void compressFile(String filename, String outfilename) {

		try {

			byte[] buf = new byte[102400]; // read buffer

			int retval; // return value

			// set up input stream
			FileInputStream is = new FileInputStream(filename);

			// set up output stream
			FileOutputStream os = new FileOutputStream(outfilename);
			// wrap output stream in ZipOutputStream
			ZipOutputStream zos = new ZipOutputStream(os);

			// set entry field in zipfile; do this once for each
			// file you're compressing
			zos.putNextEntry(new ZipEntry(filename));

			// read the input file in and write it to the zipfile
			do {
				// read file in from input stream
				retval = is.read(buf, 0, 102400);

				// -1 indicates end of file
				if (retval != -1) {
					// write buffer to output stream
					zos.write(buf, 0, retval);
				}

			} while (retval != -1);
			// close this ZipEntry
			zos.closeEntry();

			// close input stream
			is.close();
			// close output stream
			zos.close();

			File file = new File(filename);
			file.delete();

		} catch (Exception e) {
			System.out.println("Exception occurred: " + e);
		}

	}
	
	
	@Override
	@Transactional(rollbackFor = Exception.class)
	public RemittancePaidResultBean setOffSupplierPayerInvoicesNew(SetOffBean objSetOffBean) {
		return objCashBankReceiptDAO.setOffSupplierPayerInvoicesNew(objSetOffBean);
	}


	@Override
	public List<SelectivityBean> getBankDrpDwnwithcomp(String scompanyCode) {
		// TODO Auto-generated method stub
		return objCashBankReceiptDAO.getBankDrpDwnwithcomp(scompanyCode);
	}


	@Override
	public List<SelectivityBean> getCashDrpDwnwithcomp(String scompanyCode) {
		// TODO Auto-generated method stub
		return objCashBankReceiptDAO.getCashDrpDwnwithcomp(scompanyCode);
	}

	@Override
	public RemittancePaidResultBean checkReverseExistOrNot(String voucherNo) {
		return objCashBankReceiptDAO.checkReverseExistOrNot(voucherNo);
	}
	
	@Override
	public String reversePayment(RemittancePaidListBean voucherBean) {
		return objCashBankReceiptDAO.reversePayment(voucherBean);
	}
}