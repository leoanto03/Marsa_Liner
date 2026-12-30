package com.feedertech.finance.transaction.cashbankreceipt;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFPalette;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.exportLog.ExportLogBean;
import com.feedertech.common.exportLog.ExportLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.controlscreen.payersuppliermapping.PayerSupplierMappingBean;
import com.feedertech.reports.finance.generalLedger.GeneralLedgerBean;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@Component
public class CashBankReceiptServiceImpl implements CashBankReceiptService {
	@Autowired
	CashBankReceiptDAO objCashBankReceiptDAO;
	
	@Autowired
	ExportLogDAO exportdao;

	@Override
	public CashBankReceiptResultBean getBankDrpDwn() throws CustomException {
		return objCashBankReceiptDAO.getBankDrpDwn();
	}
	

	@Override
	public CashBankReceiptResultBean getCashDrpDwn() throws CustomException {
		return objCashBankReceiptDAO.getCashDrpDwn();
	}

	
	@Override
	public CashBankReceiptResultBean getCurrencyAndExchangeRate(String accountNo) throws CustomException {
		return objCashBankReceiptDAO.getCurrencyAndExchangeRate(accountNo);
	}

	@Override
	public List<CashBankReceiptListBean> getCashBankReceiptHdrList(int limit, int offset, String formCode, String userId, String paymentType) {
		return objCashBankReceiptDAO.getCashBankReceiptHdrList(limit, offset, formCode, userId, paymentType);
	}

	@Override
	public List<CashBankReceiptListBean> getCashBankReceiptHdrListdraft(int limit, int offset, String formCode, String userId, String paymentType) {
		return objCashBankReceiptDAO.getCashBankReceiptHdrListdraft(limit, offset, formCode, userId, paymentType);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public CashBankReceiptResultBean addCashBankReceiptHdr(CashBankReceiptListBean objCashBankReceiptListBean, String userId, String companyCode) throws CustomException {
		return objCashBankReceiptDAO.addCashBankReceiptHdr(objCashBankReceiptListBean, userId, companyCode);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public CashBankReceiptResultBean addCashBankReceiptHdrDraft(CashBankReceiptListBean objCashBankReceiptListBean, String userId, String companyCode) throws CustomException {
		return objCashBankReceiptDAO.addCashBankReceiptHdrDraft(objCashBankReceiptListBean, userId, companyCode);
	}

	@Override
	public boolean deleteCBReceiptData(String voucherNo) {
		return objCashBankReceiptDAO.deleteCashBankReceiptData(voucherNo);
	}

	@Override
	public CashBankReceiptListBean getReceiptVoucherDetailforEdit(String voucherNo) {
		return objCashBankReceiptDAO.getReceiptVoucherDetailforEdit(voucherNo);
	}
	
	@Override
	public CashBankReceiptListBean getODFDetailforEdit(String voucherNo) {
		return objCashBankReceiptDAO.getODFDetailforEdit(voucherNo);
	}

	@Override
	public CashBankReceiptListBean getReceiptHdrforEdit(String voucherNo) {
		return objCashBankReceiptDAO.getReceiptHdrforEdit(voucherNo);
	}

	@Override
	public boolean updateCashBankReceiptData(CashBankReceiptListBean objCashBankReceiptListBean) {
		return objCashBankReceiptDAO.updateCashBankReceiptData(objCashBankReceiptListBean);
	}

	@Override
	public CashBankReceiptResultBean getCompanyListWithUser(String userId, String companyCode) {
		return objCashBankReceiptDAO.getCompanyListWithUser(userId, companyCode);
	}

	@Override
	public List<SelectivityBean> getIACustomerList() {
		return objCashBankReceiptDAO.getIACustomerList();
	}

	@Override
	public List<SelectivityBean> getIAReceiptList(String sCustomerCode,String scompanyCode) {
		return objCashBankReceiptDAO.getIAReceiptList(sCustomerCode,scompanyCode);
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
	public CBInvoiceAllocationBean getAdvanceAmount(String sReceiptCode, String scustomerCode, String sCompanyCode) {
		return objCashBankReceiptDAO.getAdvanceAmount(sReceiptCode, scustomerCode, sCompanyCode);
	}
	
	@Override
	public CBInvoiceAllocationBean getAdvanceAmountProforma(String sReceiptCode, String scustomerCode, String sCompanyCode) {
		return objCashBankReceiptDAO.getAdvanceAmountProforma(sReceiptCode, scustomerCode, sCompanyCode);
	}


	@Override
	public List<CBInvoiceAllocationBean> getPendingInvoices(String sCustomerCodes,String scompanyCode) {
		return objCashBankReceiptDAO.getPendingInvoices(sCustomerCodes,scompanyCode);
	}

	@Override
	public List<CBInvoiceAllocationBean> getPendingInvoicesWithCompany(String sCustomerCode, String scompanyCode,String voucherdt) {
		return objCashBankReceiptDAO.getPendingInvoicesWithCompany(sCustomerCode, scompanyCode,  voucherdt);
	}
	
	@Override
	public List<CBInvoiceAllocationBean> getPendingInvoicesWithCompany_Setoff(String sCustomerCode, String scompanyCode,String voucherdt) {
		return objCashBankReceiptDAO.getPendingInvoicesWithCompany_Setoff(sCustomerCode, scompanyCode,  voucherdt);
	}
	
	@Override
	public List<CBInvoiceAllocationBean> getPendingInvoicesWithCompanyDis(String sCustomerCode, String scompanyCode,String voucherdt) {
		return objCashBankReceiptDAO.getPendingInvoicesWithCompanyDis(sCustomerCode, scompanyCode,  voucherdt);
	}
	
	@Override
	public List<CBInvoiceAllocationBean> getPendingInvoicesWithCompanyFre(String sCustomerCode, String scompanyCode,String voucherdt) {
		return objCashBankReceiptDAO.getPendingInvoicesWithCompanyFre(sCustomerCode, scompanyCode,  voucherdt);
	}
	
	
	@Override
	public List<CBInvoiceAllocationBean> getPendingProformaInvoicesWithCompany(String sCustomerCode, String scompanyCode) {
		return objCashBankReceiptDAO.getPendingProformaInvoicesWithCompany(sCustomerCode, scompanyCode);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public CashBankReceiptResultBean allocateInvoice(CashBankReceiptResultBean objCashBankReceiptResultBean) {
		return objCashBankReceiptDAO.allocateInvoice(objCashBankReceiptResultBean);
	}
	
	@Override
	@Transactional(rollbackFor = Exception.class)
	public boolean allocateProformaInvoice(CashBankReceiptResultBean objCashBankReceiptResultBean) {
		return objCashBankReceiptDAO.allocateProformaInvoice(objCashBankReceiptResultBean);
	}
	
	@Override
	@Transactional
	public boolean checkPriorLoadSailingDate(CashBankReceiptResultBean objCashBankReceiptResultBean) {
		return objCashBankReceiptDAO.checkPriorLoadSailingDate(objCashBankReceiptResultBean);
	}
	
	@Override
	@Transactional
	public String reverseReceipt(CashBankReceiptListBean voucherBean) {
		return objCashBankReceiptDAO.reverseReceipt(voucherBean);
	}
	
	@Override
	public String reversevoucher(CashBankReceiptListBean voucherBean) {
		return objCashBankReceiptDAO.reversevoucher(voucherBean);
	}
	
	@Override
	public String reverseODF(CashBankReceiptListBean voucherBean) {
		return objCashBankReceiptDAO.reverseODF(voucherBean);
	}

	@Override
	public CashBankReceiptListBean getReceiptVoucherforView(String voucherNo) {
		return objCashBankReceiptDAO.getReceiptVoucherforView(voucherNo);
	}

	@Override
	public CashBankReceiptListBean getReceiptVoucherforPrint(String voucherNo, String voucherNo1, String voucherNo2, String voucherNo3) {
		return objCashBankReceiptDAO.getReceiptVoucherforPrint(voucherNo, voucherNo1, voucherNo2, voucherNo3);
	}

	@Override
	public List<CashBankReceiptListBean> getCashBankReceiptAgencyList(int limit, int offset, String formCode, String userId) {
		return objCashBankReceiptDAO.getCashBankReceiptAgencyList(limit, offset, formCode, userId);
	}
	
	@Override
	public List<CashBankReceiptListBean> getoverdueListList(int limit, int offset, String formCode, String userId) {
		return objCashBankReceiptDAO.getoverdueListList(limit, offset, formCode, userId);
	}
	
	
	@Override
	public List<CashBankReceiptListBean> getCashBankReceiptSearchAgencyList(int limit, int offset, String formCode, String userId,String invoiceNo) {
		return objCashBankReceiptDAO.getCashBankReceiptSearchAgencyList(limit, offset, formCode, userId,invoiceNo);
	}
	
	
	@Override
	public List<CashBankReceiptListBean> getSearchODFList(int limit, int offset, String formCode, String userId,String invoiceNo) {
		return objCashBankReceiptDAO.getSearchODFList(limit, offset, formCode, userId,invoiceNo);
	}
	
	@Override
	public List<CashBankReceiptListBean> getCashBankReceiptViewallAgencyList(int limit, int offset, String formCode, String userId) {
		return objCashBankReceiptDAO.getCashBankReceiptViewallAgencyList(limit, offset, formCode, userId);
	}

	@Override
	@Transactional(rollbackFor = Exception.class)
	public CashBankReceiptResultBean addAgencyReceiptHdr(CashBankReceiptListBean objCashBankReceiptListBean, String userId, String companyCode) throws ParseException {
		return objCashBankReceiptDAO.addAgencyReceiptHdr(objCashBankReceiptListBean, userId, companyCode);
	}
	
	@Override
	@Transactional(rollbackFor = Exception.class)
	public CashBankReceiptResultBean addoverdueHdr(CashBankReceiptListBean objCashBankReceiptListBean, String userId, String companyCode) throws ParseException {
		return objCashBankReceiptDAO.addoverdueHdr(objCashBankReceiptListBean, userId, companyCode);
	}
	

	@Override
	public CashBankReceiptListBean getAgencyReceiptVoucherDetailforView(String voucherNo) {
		return objCashBankReceiptDAO.getAgencyReceiptVoucherDetailforView(voucherNo);
	}
	
	
	@Override
	public CashBankReceiptListBean getOverdueDetailforView(String voucherNo) {
		return objCashBankReceiptDAO.getOverdueDetailforView(voucherNo);
	}

	@Override
	public CashBankReceiptListBean getAgencyReceiptVoucherforPrint(String voucherNo, String voucherNo1, String voucherNo2, String voucherNo3) {
		return objCashBankReceiptDAO.getAgencyReceiptVoucherforPrint(voucherNo, voucherNo1, voucherNo2, voucherNo3);
	}
	
	@Override
	public CashBankReceiptListBean getOverdueforPrint(String voucherNo, String voucherNo1, String voucherNo2, String voucherNo3) {
		return objCashBankReceiptDAO.getOverdueforPrint(voucherNo, voucherNo1, voucherNo2, voucherNo3);
	}

	@Override
	public List<ContraEntryBean> getContraEntryList() {
		return objCashBankReceiptDAO.getContraEntryList();
	}
	
	@Override
	public List<ContraEntryBean> getContraEntrySearchList(String contraNo) {
		return objCashBankReceiptDAO.getContraEntrySearchList(contraNo);
	}
	
	
	@Override
	public List<ContraEntryBean> getContraEntryViewList() {
		return objCashBankReceiptDAO.getContraEntryViewList();
	}
	
	@Override
	public List<ContraEntryBean> getCnCode(String cncode) {
		return objCashBankReceiptDAO.getCnCode(cncode);
		
		
		
	}
	
	
	@Override
	public List<ContraEntryBean> getSetCode(String cncode) {
		return objCashBankReceiptDAO.getSetCode(cncode);
		
		
		
	}

	@Transactional
	@Override
	public boolean setOff(CashBankReceiptResultBean objCashBankReceiptResultBean) {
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
	public List<SetOffBean> getsetOffAllList() {
		return objCashBankReceiptDAO.getsetOffAllList();
	}
	
	@Override
	public List<SetOffBean> getsetOffSearchList(String setcode) {
		return objCashBankReceiptDAO.getsetOffSearchList(setcode);
	}

	@Override
	public List<PayerSupplierMappingBean> getMappedPayerList() {
		return objCashBankReceiptDAO.getMappedPayerList();
	}
	
	@Override
	public List<PayerSupplierMappingBean> getMappedPayerListFilter(String payerCode) {
		return objCashBankReceiptDAO.getMappedPayerListFilter(payerCode);
	}

	@Override
	public List<PayerSupplierMappingBean> getMappedSupplierList(String sPayerCode) {
		return objCashBankReceiptDAO.getMappedSupplierList(sPayerCode);
	}

	@Override
	public CashBankReceiptResultBean pendingInvoiceUpload(MultipartFile file, String customerCode) {
		CashBankReceiptResultBean objResultBean = new CashBankReceiptResultBean();
		ArrayList<CashBankReceiptListBean> alPendingInvoices = new ArrayList<>();
		CashBankReceiptListBean objCashBankReceiptListBean = new CashBankReceiptListBean();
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
						List<CBInvoiceAllocationBean> alDetailList = new ArrayList<>();
						CBInvoiceAllocationBean objInvoiceAllocBean = new CBInvoiceAllocationBean();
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
		List<CBInvoiceAllocationBean> lPendingInvoiceList = new ArrayList<>();
		try {
			lPendingInvoiceList = objCashBankReceiptDAO.getPendingInvoices1(customerCode);
			if (lPendingInvoiceList.size() > 0) {
				for (CBInvoiceAllocationBean row : lPendingInvoiceList) {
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
	public CashBankReceiptResultBean getSetOffView(String setOff) {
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
	public boolean getloggedcompany2(String closingDate,String voyage) {
		// TODO Auto-generated method stub
		return objCashBankReceiptDAO.getloggedcompany2(closingDate,voyage);
	}
	
	@Override
	public boolean getloggedcompany1(String closingDate,String company) {
		// TODO Auto-generated method stub
		return objCashBankReceiptDAO.getloggedcompany1(closingDate,company);
	}

	@Override
	public boolean checkOwnerUser() {
		// TODO Auto-generated method stub
		return objCashBankReceiptDAO.checkOwnerUser();
	}

	@Override
	public List<CashBankReceiptListBean> getVoucherCode(String quotation, String paymentType) {
		// TODO Auto-generated method stub
		return objCashBankReceiptDAO.getVoucherCode(quotation, paymentType);
	}

	@Override
	public List<CashBankReceiptListBean> getVoucherCodeno(String quotation, String paymentType) {
		// TODO Auto-generated method stub
		return objCashBankReceiptDAO.getVoucherCodeno(quotation, paymentType);
	}
	
	@Override
	public List<CashBankReceiptListBean> getAgencyno(String pocode) {
		return objCashBankReceiptDAO.getAgencyno(pocode);
		
		
		
	}
	
	
	@Override
	public List<CashBankReceiptListBean> getODFNo(String pocode) {
		return objCashBankReceiptDAO.getODFNo(pocode);
		
		
		
	}
	
	@Override
	public List<CashBankReceiptListBean> getAgency(String pocode) {
		return objCashBankReceiptDAO.getAgency(pocode);
		
		
		
	}
	
	@Override
	public List<CashBankReceiptListBean> getODF(String pocode) {
		return objCashBankReceiptDAO.getODF(pocode);
		
		
		
	}
	

	@Override
	public List<CashBankReceiptListBean> getCashBankReceiptAllList(int limit, int offset, String formCode, String userId, String paymentType) {
		// TODO Auto-generated method stub
		return objCashBankReceiptDAO.getCashBankReceiptAllList(limit, offset, formCode, userId, paymentType);
	}

	@Override
	public List<CashBankReceiptListBean> getCashBankReceiptSearchList(int limit, int offset, String formCode, String userId,String receiptCode, String paymentType) {
		// TODO Auto-generated method stub
		return objCashBankReceiptDAO.getCashBankReceiptSearchList(limit, offset, formCode, userId,receiptCode, paymentType);
	}

	@Override
	public void excellexport(CashBankReceiptResultBean objWholeData, String filepath, String fileNme) {
		String Formcode = "F0398";
		String Exporttype=".xls";
		String ExportName="SetOff";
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
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	

	@Override
	public void generateExcelContra(CashBankReceiptResultBean objWholeData, String filepath, String fileNme) {

		try {
			String Formcode = "F0379";
			String Exporttype=".xls";
			String ExportName="Contra";
			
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
			
			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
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

	private void setExcelRows(HSSFSheet excelsheet, CashBankReceiptResultBean objWholeData,  HSSFCellStyle my_style1, HSSFCellStyle my_style2,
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
	
	
	private void setExcelRowsContra(HSSFSheet excelsheet, CashBankReceiptResultBean objWholeData,  HSSFCellStyle my_style1, HSSFCellStyle my_style2,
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
            System.out.println("Zip path :"+sFilePath+".zip");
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
	public CashBankReceiptResultBean setOffSupplierPayerInvoicesNew(SetOffBean objSetOffBean) {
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
	public CBInvoiceAllocationBean getVoucherDate(String sReceiptCode) {
		return objCashBankReceiptDAO.getVoucherDate(sReceiptCode);
	}


//	@Override
//	public boolean sendMail(String VoucherNo) {
//		// TODO Auto-generated method stub
//		return objCashBankReceiptDAO.sendMail(VoucherNo);
//	}
	
	@Override
	public String exportExcelForClaim(String sFilePath, String agentCorrectionId) {
		String number = "";
		try {
			List<QuotationFileBean> quotCharges = new ArrayList<>();
			List<String> files = new ArrayList<>();
			String filepath = ConfigurationProps.exportFilesPath + "/" + agentCorrectionId;
			File folder = new File(filepath);
			if (folder.listFiles() != null) {
				for (File fileEntry : folder.listFiles()) {
					if (fileEntry.isDirectory()) {
					} else {
						QuotationFileBean bean = new QuotationFileBean();
						bean.setFilename(fileEntry.getName());
						bean.setFilepath(filepath);
						bean.setInvoice(agentCorrectionId);
						quotCharges.add(bean);
						sFilePath = ConfigurationProps.exportFilesPath + "/" + agentCorrectionId;
						String fname = bean.getFilename();
						String fname2 = sFilePath + "/" + bean.getFilename();
						files.add(fname2);
					}
				}
			}
			String fileName = agentCorrectionId;
			compressFileNew(files, sFilePath, fileName);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return agentCorrectionId;
	}
	
	@Override
	public CashBankReceiptListBean getSetOffforPrint(String setOffNo) {
		return objCashBankReceiptDAO.getSetOffforPrint(setOffNo);
	}


	@Override
	public CashBankReceiptResultBean insertFiles(String quotation, String originalFilename, String filepath) {
		return objCashBankReceiptDAO.insertFiles(quotation,originalFilename,filepath);
	}


	@Override
	public CashBankReceiptListBean getVatReceipt(String voucherNo) {
		// TODO Auto-generated method stub
		return objCashBankReceiptDAO.getVatReceipt(voucherNo);

	}


	@Override
	public boolean generateCBRExcelReportAgeWise(String path, CashBankReceiptListBean objCashBankReceiptListBean) {
		String sFileUrl = "";
		String Formcode = "F3663";
		String Exporttype=".xlsx";
		String ExportName="Report";
		
		
		
		try {
			// Blank workbook
			SXSSFWorkbook workbook = new SXSSFWorkbook();
			XSSFCellStyle mainHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			mainHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			mainHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			mainHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			mainHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			mainHeaderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			mainHeaderStyle.setFillForegroundColor(HSSFColor.GREY_25_PERCENT.index);
			mainHeaderStyle.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
			
			Font mainHeaderFont = workbook.createFont();
			mainHeaderFont.setFontHeight((short) 200);
			mainHeaderFont.setFontName("Calibri");
			mainHeaderFont.setColor(HSSFColor.BLACK.index);
			mainHeaderFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			mainHeaderFont.setFontHeightInPoints((short) 12);
			mainHeaderStyle.setFont(mainHeaderFont);
			
			// Style for Column Headers (Company to Ageing Date) - Baby Pink Background, Black Text
			XSSFCellStyle columnHeaderStyle = (XSSFCellStyle) workbook.createCellStyle();
			columnHeaderStyle.setBorderLeft(HSSFCellStyle.BORDER_MEDIUM);
			columnHeaderStyle.setBorderRight(HSSFCellStyle.BORDER_MEDIUM);
			columnHeaderStyle.setBorderTop(HSSFCellStyle.BORDER_MEDIUM);
			columnHeaderStyle.setBorderBottom(HSSFCellStyle.BORDER_MEDIUM);
			columnHeaderStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			columnHeaderStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			XSSFColor babyPink = new XSSFColor(new java.awt.Color(244, 194, 194));
			((XSSFCellStyle) columnHeaderStyle).setFillForegroundColor(babyPink);
			columnHeaderStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			
			Font columnHeaderFont = workbook.createFont();
			columnHeaderFont.setFontHeight((short) 200);
			columnHeaderFont.setFontName("Calibri");
			columnHeaderFont.setColor(HSSFColor.BLACK.index);
			columnHeaderFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			columnHeaderFont.setFontHeightInPoints((short) 10);
			columnHeaderStyle.setFont(columnHeaderFont);
			
			// Style for Data Cells
			XSSFCellStyle dataStyle = (XSSFCellStyle) workbook.createCellStyle();
			dataStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			dataStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			dataStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			dataStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			dataStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			dataStyle.setVerticalAlignment(VerticalAlignment.CENTER); 
			Font dataFont = workbook.createFont();
			dataFont.setFontName("Calibri");
			dataFont.setFontHeightInPoints((short) 10);
			dataFont.setColor(HSSFColor.BLACK.index);
			dataStyle.setFont(dataFont);
			
	        DataFormat NumFormat = workbook.createDataFormat();
	        XSSFCellStyle usdFormat = (XSSFCellStyle) workbook.createCellStyle();
	        usdFormat.cloneStyleFrom(dataStyle);
	        usdFormat.setDataFormat(NumFormat.getFormat("#,##0.00"));
	        
			XSSFCellStyle rightAlignStyle = (XSSFCellStyle) workbook.createCellStyle();
			rightAlignStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			rightAlignStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			rightAlignStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			rightAlignStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			rightAlignStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			rightAlignStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			Font rightFont = workbook.createFont();
			rightFont.setFontHeight((short) 200);
			rightFont.setFontName("Calibri");
			rightFont.setColor(HSSFColor.BLACK.index);
			rightFont.setFontHeightInPoints((short) 10);
			rightAlignStyle.setFont(rightFont);
			
			XSSFCellStyle boldRightAlignStyle = (XSSFCellStyle) workbook.createCellStyle();
			boldRightAlignStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			boldRightAlignStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			boldRightAlignStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			boldRightAlignStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			boldRightAlignStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			boldRightAlignStyle.setVerticalAlignment(VerticalAlignment.CENTER); 
			Font boldRightFont = workbook.createFont();
			boldRightFont.setFontHeight((short) 200);
			boldRightFont.setFontName("Calibri");
			boldRightFont.setColor(HSSFColor.BLACK.index);
			boldRightFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			boldRightFont.setFontHeightInPoints((short) 10);
			boldRightAlignStyle.setFont(boldRightFont);
			
			XSSFCellStyle centerAlignStyle = (XSSFCellStyle) workbook.createCellStyle();
			centerAlignStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			centerAlignStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			centerAlignStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			centerAlignStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			centerAlignStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			centerAlignStyle.setVerticalAlignment(VerticalAlignment.CENTER);
			Font centerFont = workbook.createFont();
			centerFont.setFontHeight((short) 200);
			centerFont.setFontName("Calibri");
			centerFont.setColor(HSSFColor.BLACK.index);
			centerFont.setBoldweight(Font.BOLDWEIGHT_BOLD);
			centerFont.setFontHeightInPoints((short) 10);
			centerAlignStyle.setFont(centerFont);
			
			XSSFCellStyle simpleRightAlignStyle = (XSSFCellStyle) workbook.createCellStyle();
			simpleRightAlignStyle.setBorderLeft(HSSFCellStyle.BORDER_THIN);
			simpleRightAlignStyle.setBorderRight(HSSFCellStyle.BORDER_THIN);
			simpleRightAlignStyle.setBorderTop(HSSFCellStyle.BORDER_THIN);
			simpleRightAlignStyle.setBorderBottom(HSSFCellStyle.BORDER_THIN);
			simpleRightAlignStyle.setAlignment(HSSFCellStyle.ALIGN_CENTER);
			simpleRightAlignStyle.setVerticalAlignment(VerticalAlignment.CENTER); 
			simpleRightAlignStyle.setFont(dataFont);
			
			// LEFT BLOCK (Company → BC Amt)
			XSSFCellStyle leftBlockStyle = (XSSFCellStyle) workbook.createCellStyle();
			leftBlockStyle.cloneStyleFrom(dataStyle);
			leftBlockStyle.setFillForegroundColor(new XSSFColor(new java.awt.Color(221, 235, 247))); // light blue
			leftBlockStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			// RIGHT BLOCK (Invoice → Ageing)
			XSSFCellStyle rightBlockStyle = (XSSFCellStyle) workbook.createCellStyle();
			rightBlockStyle.cloneStyleFrom(dataStyle);
			rightBlockStyle.setFillForegroundColor(new XSSFColor(new java.awt.Color(226, 239, 218))); // light green
			rightBlockStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

			// amount style (bold + color)
			XSSFCellStyle rightBlockAmountStyle = (XSSFCellStyle) workbook.createCellStyle();
			rightBlockAmountStyle.cloneStyleFrom(boldRightAlignStyle);
			rightBlockAmountStyle.setFillForegroundColor(new XSSFColor(new java.awt.Color(226, 239, 218)));
			rightBlockAmountStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			
			XSSFCellStyle integerStyle = (XSSFCellStyle) workbook.createCellStyle();
			integerStyle.cloneStyleFrom(dataStyle);

			DataFormat format = workbook.createDataFormat();
			integerStyle.setDataFormat(format.getFormat("0"));
			integerStyle.setFont(dataFont);
			
			// Create a blank sheet
			SXSSFSheet excelSheet = (SXSSFSheet) workbook.createSheet("CashBankReceipt Agewise Report");
			
			excelSheet.createFreezePane(0, 3);

			// set main header
			setExcelMainHeaderCBR(excelSheet, mainHeaderStyle);

			// set header
			setExcelHeaderCBR(excelSheet, columnHeaderStyle);

			List<CashBankReceiptListBean> cashBankReceiptListBean = objCashBankReceiptDAO.CBRExcelReport(objCashBankReceiptListBean);
			// set Data
			setExcelRowsCBR(excelSheet, cashBankReceiptListBean,leftBlockStyle, rightBlockStyle, rightBlockAmountStyle, integerStyle);

			for (int i = 0; i < 15; i++) {
				excelSheet.autoSizeColumn(i);
			}

			excelSheet.setColumnWidth(0, 3000); // Company (bigger)
			excelSheet.setColumnWidth(8, 4000); // Invoice Amt (bigger)
			excelSheet.setColumnWidth(9, 4000); // Invoice Amt (bigger)
			
			// export excell
			sFileUrl = writeExcelCBR(workbook, path);

			ExportLogBean exportLogBean = new ExportLogBean();
			exportLogBean.setFormcode(Formcode);
			exportLogBean.setExporttype(Exporttype);
			exportLogBean.setExportName(ExportName);
			exportdao.InsertExportLog(exportLogBean);
			
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				GeneralLedgerBean beanLog = new GeneralLedgerBean();
//				auditLogDao.auditLogForInsertList(beanLog,"F3663","","EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return true;
	}
	
	public void setExcelMainHeaderCBR(SXSSFSheet excelSheet, XSSFCellStyle my_style) {
		Row row = excelSheet.createRow((short) 0);
		excelSheet.addMergedRegion(new CellRangeAddress(0, // first row
				1, // last row (0-based)
				0, // first column (0-based)
				14 // last column (0-based)
				));
		Cell cell = row.createCell((short) 0);
		cell.setCellValue("Cash Bank Receipt AgeWise Report");
		cell.setCellStyle(my_style);
	}

	public void setExcelHeaderCBR(SXSSFSheet excelSheet, XSSFCellStyle my_style1) {
		try {

			Row row = excelSheet.createRow((short) 2);
			row.setHeight((short) 350);

			Cell cell0 = row.createCell(0);
			cell0.setCellStyle(my_style1);
			cell0.setCellValue("Company");

			Cell cell1 = row.createCell(1);
			cell1.setCellStyle(my_style1);
			cell1.setCellValue("Receipt No");

			Cell cell2 = row.createCell(2);
			cell2.setCellStyle(my_style1);
			cell2.setCellValue("Receipt Date");

			Cell cell3 = row.createCell(3);
			cell3.setCellStyle(my_style1);
			cell3.setCellValue("Bank Acct");

			Cell cell4 = row.createCell(4);
			cell4.setCellStyle(my_style1);
			cell4.setCellValue("Payer");

			Cell cell5 = row.createCell(5);
			cell5.setCellStyle(my_style1);
			cell5.setCellValue("BC Amt");

			Cell cell6 = row.createCell(6);
			cell6.setCellStyle(my_style1);
			cell6.setCellValue("Invoice No");
			
			Cell cell7 = row.createCell(7);
			cell7.setCellStyle(my_style1);
			cell7.setCellValue("Invoice Date");
			
			Cell cell8 = row.createCell(8);
			cell8.setCellStyle(my_style1);
			cell8.setCellValue("Invoice Amt");
			
			Cell cell9 = row.createCell(9);
			cell9.setCellStyle(my_style1);
			cell9.setCellValue("Ageing Days");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	public void setExcelRowsCBR(SXSSFSheet excelSheet,List<CashBankReceiptListBean> objcashBankReceiptListBean,XSSFCellStyle leftStyle,XSSFCellStyle rightStyle,XSSFCellStyle rightAmountStyle,XSSFCellStyle integerStyle) {
		int record = 3;

		try {

			// LOOP MAIN LIST (CBR)
			for (CashBankReceiptListBean objCashBankReceiptListBean : objcashBankReceiptListBean) {

				List<CashBankReceiptListBean> invoiceList = objCashBankReceiptListBean.getFileList();

				int size = invoiceList.size();
				int startRow = record;

				for (int i = 0; i < size; i++) {

					CashBankReceiptListBean inv = invoiceList.get(i);

					Row row = excelSheet.createRow(record++);
					row.setHeight((short) 350);

					Cell cell0, cell1, cell2, cell3, cell4, cell5, cell6, cell7, cell8, cell9;

					// ONLY FIRST ROW FILLS HEADER
					if (i == 0) {

						cell0 = row.createCell(0);
						cell0.setCellValue(checkNullValue(objCashBankReceiptListBean.getCompanyCode()));
						cell0.setCellStyle(leftStyle);

						cell1 = row.createCell(1);
						cell1.setCellValue(checkNullValue(objCashBankReceiptListBean.getVoucherNo()));
						cell1.setCellStyle(leftStyle);

						cell2 = row.createCell(2);
						cell2.setCellValue(checkNullValue(objCashBankReceiptListBean.getCbReceiptDate()));
						cell2.setCellStyle(leftStyle);

						cell3 = row.createCell(3);
						cell3.setCellValue(checkNullValue(objCashBankReceiptListBean.getAccountName()));
						cell3.setCellStyle(leftStyle);

						cell4 = row.createCell(4);
						cell4.setCellValue(checkNullValue(objCashBankReceiptListBean.getSubAccountName()));
						cell4.setCellStyle(leftStyle);

						cell5 = row.createCell(5);
						cell5.setCellValue(checkDoubleValue(objCashBankReceiptListBean.getBcAmountHdr()));
						cell5.setCellStyle(leftStyle);

					} else {
						// blank cells
						for (int c = 0; c <= 5; c++) {
							Cell temp = row.createCell(c);
							temp.setCellStyle(leftStyle);
							temp.setCellValue("");
						}
					}

					// AGEING CALCULATION
					long ageingDays = 0;

					try {
						SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

						Date receiptDate = sdf.parse(objCashBankReceiptListBean.getCbReceiptDate());
						Date invoiceDate = sdf.parse(inv.getCbReceiptDate());

						long diff = Math.abs(receiptDate.getTime() - invoiceDate.getTime());
						ageingDays = diff / (1000 * 60 * 60 * 24);

					} catch (Exception e) {
						ageingDays = 0;
					}

					// INVOICE DATA
					cell6 = row.createCell(6);
					cell6.setCellStyle(rightStyle);
					cell6.setCellValue(checkNullValue(inv.getInvoiceno()));

					cell7 = row.createCell(7);
					cell7.setCellStyle(rightStyle);
					cell7.setCellValue(checkNullValue(inv.getCbReceiptDate()));

					cell8 = row.createCell(8);
					cell8.setCellStyle(rightStyle);
					cell8.setCellValue(checkDoubleValue(inv.getUsdAmount()));

					cell9 = row.createCell(9);
					cell9.setCellStyle(integerStyle);
					cell9.setCellValue((int) ageingDays);
				}

				int endRow = record - 1;

				// MERGE COLUMNS (0 to 5)
				if (size > 1) {
					for (int col = 0; col <= 5; col++) {
						excelSheet.addMergedRegion(new CellRangeAddress(startRow, endRow, col, col));
					}
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
}
	
	private String writeExcelCBR(SXSSFWorkbook myWorkBook, String path) {

		String l_str_file_out = path + "/CBRAgewiseExcelReport.xlsx";

		File dirCreatory = new File(path);
		if (!dirCreatory.exists()) {
			dirCreatory.mkdir();
		}
		
		dirCreatory.deleteOnExit();
		
		String url = "";
		FileOutputStream fileOut = null;
		System.out.println("filepath" + l_str_file_out);
		try {
			fileOut = new FileOutputStream(l_str_file_out);
			myWorkBook.write(fileOut);

			url = path + "/CBRAgewiseExcelReport.xlsx";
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
	
	private Double checkDoubleValue(Double value) {

		Double t = 0.0;
		try {
			if (value == null || value.equals("null")) {
				value = 0.0;
			}
		} catch (Exception e) {
			return t;
		}

		return value;
	}
}