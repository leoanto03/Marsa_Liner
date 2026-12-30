package com.feedertech.finance.jvoucher;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CommonUtilityQueryUtil;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceDAO;
import com.feedertech.finance.transaction.cashbankreceipt.CashBankReceiptDAO;
import com.feedertech.master.user.UserDetail;

@Transactional
@Service
public class JournalVoucherServiceImpl implements JournalVoucherService {

	@Autowired
	JournalVoucherDAO journalVoucherDAO;
	@Autowired
	PurchaseInvoiceDAO objPurchaseInvoiceDAO;

	@Autowired
	CashBankReceiptDAO objCashBankReceiptDAO;

	@Autowired
	JdbcTemplate jdbcTemplate;

	@Autowired
	CommonUtilityService commonUtilityService;

	@Override
	public List<JournalVoucherDTO> getJournalVoucherList(String formCode, String userId) throws Exception {
		return journalVoucherDAO.getJournalVoucherList(formCode, userId);
	}
	
	@Override
	public List<JournalVoucherDTO> getJournalVoucherList1(String formCode, String userId,String code) throws Exception {
		return journalVoucherDAO.getJournalVoucherList1(formCode, userId,code);
	}

	@Override
	public List<JournalVoucherDTO> getJournalVoucherListAll(String formCode, String userId) throws Exception {
		return journalVoucherDAO.getJournalVoucherListAll(formCode, userId);
	}

	@Override
	public List<JournalVoucherDTO> getJournalVoucherDraftList(String formCode, String userId) throws Exception {
		return journalVoucherDAO.getJournalVoucherDraftList(formCode, userId);
	}

	@Override
	public JournalVoucherResultBean saveJournalVoucherData(JournalVoucherDTO objJournalVoucherData, String userId) throws CustomException, ParseException {
		return journalVoucherDAO.saveJournalVoucherData(objJournalVoucherData, userId);
	}

	@Transactional
	@Override
	public JournalVoucherResultBean saveJournalVoucherDataDraft(JournalVoucherDTO objJournalVoucherData, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return journalVoucherDAO.saveJournalVoucherDataDraft(objJournalVoucherData, userId);
	}

	@Override
	public boolean updateJournalVoucherData(JournalVoucherDTO objJournalVoucherData, String userId, String companyCode) throws CustomException {
		return journalVoucherDAO.updateJournalVoucherData(objJournalVoucherData, userId, companyCode);
	}

	@Override
	public boolean deleteJournalVoucherInfo(String objJournalVoucherId) throws Exception {

		return journalVoucherDAO.deleteJournalVoucherInfo(objJournalVoucherId);
	}
	
	@Override
	public boolean delete(String objJournalVoucherId) throws Exception {

		return journalVoucherDAO.delete(objJournalVoucherId);
	}


	@Override
	public JournalVoucherDTO getJournalVoucherInfo(String objJournalVoucherId) throws Exception {

		return journalVoucherDAO.getJournalVoucherInfoOnEdit(objJournalVoucherId);
	}

	@Override
	public JournalVoucherDTO getJournalVoucherEditDataDraft(String objJournalVoucherId) throws Exception {

		return journalVoucherDAO.getJournalVoucherEditDataDraft(objJournalVoucherId);
	}

	@Override
	public List<JournalVoucherDTO> getAccountHeadList() {
		return journalVoucherDAO.getAccountHeadList();
	}

	@Override
	public List<JournalVoucherDTO> getCurrencyList() {
		return journalVoucherDAO.getCurrencyList();
	}

	@Override
	public List<JournalVoucherDTO> getCompanyList() {
		return journalVoucherDAO.getCompanyList();
	}

	@Override
	public JournalVoucherDTO getJournalVoucherforPrint(String journalNo) {
		return journalVoucherDAO.getJournalVoucherforPrint(journalNo);
	}

	@Override
	public String reverseJV(JournalVoucherDTO journalBean) {
		return journalVoucherDAO.reverseJV(journalBean);
	}
	
	@Override
	public String reverseJVDraft(JournalVoucherDTO journalBean) {
		return journalVoucherDAO.reverseJVDraft(journalBean);
	}
	
	@Override
	public String reversevoucher(JournalVoucherDTO journalBean) {
		return journalVoucherDAO.reversevoucher(journalBean);
	}
	
	public JournalVoucherDTO revsersefiles(JournalVoucherDTO journalBean) {
		return journalVoucherDAO.revsersefiles(journalBean);
	}
	
	

	@Override
	public JournalVoucherResultBean journalVoucherBulkPrint(String frmJournalNo, String toJournalNo) {
		return journalVoucherDAO.journalVoucherBulkPrint(frmJournalNo, toJournalNo);
	}

	@Override
	public String uploadFile(MultipartFile file) {

		ArrayList<JournalVoucherDTO> journalVoucherDTO = new ArrayList<>();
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
			} 
			else if (fileName.endsWith("XLS")) {
				workbook = new XSSFWorkbook(file.getInputStream());
				XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
			} 
			else if (fileName.endsWith("XLSX")) {
				workbook = new XSSFWorkbook(file.getInputStream());
				XSSFSheet sheet = (XSSFSheet) workbook.getSheetAt(0);
				rowIterator = sheet.rowIterator();
			} 
			else {
				sb.append("Not a valid file format");
			}

			int rowCnt = 0, iCount = 1;
			double bcDtlAmount = 0.0, tcDtlAmount = 0.0;
			ArrayList<JournalVoucherDTO> journalVoucherDTOHdrList = new ArrayList<>();
			List<JournalVoucherBean> journalVoucherDtlBeanList = new ArrayList<>();
			JournalVoucherDTO journalVoucherDTOHdr = new JournalVoucherDTO();
			// JournalVoucherBean journalVoucherBeanDtl = null;
			
			DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date date = new Date(); 
			System.out.println(" Outside Excel-Start ===> "+dateFormat.format(date));


			 HashMap<String,String> map=journalVoucherDAO.getMandatoryFields();
			 List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
			while (rowIterator.hasNext()) {
				Date date78 = new Date(); 


				Row row = rowIterator.next();
				if (row != null) {

					rowCnt += 1;
					if (stopExec != 0) {
						break;
					}

					if (rowCnt > 1) {
						String companyShortName = "";
						String firstColCrDr = "";
						System.out.println( "Row Number:-  "+row.getRowNum());
						System.out.println(" Row Starts-"+row.getRowNum() +" Time => "+dateFormat.format(date78));


						// Cell crdrFirstColumn = row.getCell((short) 0);
						Cell company = row.getCell((short) 0);

						if (company != null) {
							firstColCrDr = company.getStringCellValue().trim();

							if (firstColCrDr.contains("##")) { // Stop
								break;
							} else if (!firstColCrDr.equalsIgnoreCase("END")) { // Detail
								JournalVoucherBean journalVoucherBean = new JournalVoucherBean();

								companyShortName = company.getStringCellValue().trim();
								String companyCode = journalVoucherDAO.getCompanyCode(companyShortName);
								if (companyCode != null && !companyCode.trim().equalsIgnoreCase("null") && !companyCode.trim().isEmpty()) {
									journalVoucherBean.setCompanyCode(companyCode);
								} else {
									sb.append(" row- " + (rowCnt) + " : " + "Company is not valid");
									sb.append("<br>");
								}
								if (iCount == 1) {
									journalVoucherDTOHdr.setCompanyCode(companyCode);
									Cell entryDate = row.getCell((short) 1);

									java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
									boolean result = objCashBankReceiptDAO.getloggedcompany(formatter.format(entryDate.getDateCellValue()));
									if (entryDate == null) {
										sb.append(" row -" + (rowCnt) + " : Journal Date is empty. ");
										sb.append("<br>");
									}

									else if (result) {
										sb.append(" row- " + (rowCnt) + " : Account Closed for this period");

									} else if (entryDate.getCellType() == 1) {
										sb.append(" row- " + (rowCnt) + " : Journal Date Format Should be (DD/MM/YYYY). ");
										sb.append("<br>");
									} else if (entryDate.getCellType() == 0) {
										journalVoucherDTOHdr.setDataOfIssue(formatter.format(entryDate.getDateCellValue()));

									} else {
										sb.append(" row- " + (rowCnt) + " : Journal Date Format Should be (DD/MM/YYYY). ");
										sb.append("<br>");
									}
								}
								Cell AccountHead = row.getCell((short) 2);
								boolean acctHeadValid = false;
								if (AccountHead != null) {
									String acctHeadCode = "";
									if (AccountHead.getCellType() == 0) {
										long myNumber = (long) AccountHead.getNumericCellValue();
										acctHeadCode = String.valueOf(myNumber);

									} else if (AccountHead.getCellType() == 1) {

										acctHeadCode = AccountHead.getStringCellValue().trim();

									}
									Date date1 = new Date();

									System.out.println(" AH Check BeforeRow"+row.getRowNum() +" Time => "+dateFormat.format(date1));

									String sAcctHeadCode = journalVoucherDAO.getAccountHeadCode(acctHeadCode.trim());
									if (sAcctHeadCode != null && !sAcctHeadCode.trim().equalsIgnoreCase("null") && !sAcctHeadCode.trim().isEmpty()) {
										journalVoucherBean.setAccountCode(sAcctHeadCode);
										acctHeadValid = true;
									} else {
										sb.append(" row- " + (rowCnt) + " : " + "Account head is not valid");
										sb.append("<br>");
									}
								} else {
									sb.append(" row- " + (rowCnt) + " : " + "Account head should not be empty");
									sb.append("<br>");
								}
								Date date2 = new Date();

								System.out.println(" AH Check After: "+row.getRowNum() +" Time => "+dateFormat.format(date2));

								String subAcctCode = "";
								Cell subAccountHead = row.getCell((short) 3);
								if (subAccountHead != null) {

									String subAcctHeadCodeCell = "";
									if (subAccountHead.getCellType() == 0) {
										subAcctHeadCodeCell = String.valueOf(subAccountHead.getNumericCellValue());

									} else if (subAccountHead.getCellType() == 1) {

										subAcctHeadCodeCell = subAccountHead.getStringCellValue().trim();

									}

									if (subAcctHeadCodeCell != null && !subAcctHeadCodeCell.equalsIgnoreCase("null") && !subAcctHeadCodeCell.trim().isEmpty()) {
										subAcctCode = subAccountHead.getStringCellValue().trim();
									}
								}
								if (acctHeadValid) {
									
									if (journalVoucherBean.getAccountCode().equals("10080001") || journalVoucherBean.getAccountCode().equals("10090004")) {
										if(lSubAccountList==null || lSubAccountList.size()==0){
											lSubAccountList = commonUtilityService.getSubAccountCodeListTradeDebtors();
										}
										if (!subAcctCode.equals("")) {
											if (checkValidSubAcct(lSubAccountList, subAcctCode)) {
												journalVoucherBean.setSubAccountCode(subAcctCode);
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Sub Account head is not valid");
												sb.append("<br>");
											}
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Sub Account head should not be empty");
											sb.append("<br>");
										}
									} else if (journalVoucherBean.getAccountCode().equals("20010001") || journalVoucherBean.getAccountCode().equals("10070002")
											|| journalVoucherBean.getAccountCode().equals("10120001") || journalVoucherBean.getAccountCode().equals("10040004") || journalVoucherBean.getAccountCode().equals("20050015"))

									{
										lSubAccountList = commonUtilityService.getSubAccountCodeListTradeCreditors();
										if (!subAcctCode.equals("")) {
											if (checkValidSubAcct(lSubAccountList, subAcctCode)) {
												journalVoucherBean.setSubAccountCode(subAcctCode);
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Sub Account head is not valid");
												sb.append("<br>");
											}
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Sub Account head should not be empty");
											sb.append("<br>");
										}
									} else if (journalVoucherBean.getAccountCode().equals("20010004")) {
										lSubAccountList = commonUtilityService.getJvPartnerAccount();
										if (!subAcctCode.equals("")) {
											if (checkValidSubAcct(lSubAccountList, subAcctCode)) {
												journalVoucherBean.setSubAccountCode(subAcctCode);
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Sub Account head is not valid");
												sb.append("<br>");
											}
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Sub Account head should not be empty");
											sb.append("<br>");
										}
									} else if (journalVoucherBean.getAccountCode().equals("10090017")) {
										lSubAccountList = commonUtilityService.getonlySupplier();
										if (!subAcctCode.equals("")) {
											if (checkValidSubAcct(lSubAccountList, subAcctCode)) {
												journalVoucherBean.setSubAccountCode(subAcctCode);
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Sub Account head is not valid");
												sb.append("<br>");
											}
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Sub Account head should not be empty");
											sb.append("<br>");
										}
									} else if (journalVoucherBean.getAccountCode().equals("20010002")) {
										lSubAccountList = commonUtilityService.getAgentList();
										if (!subAcctCode.equals("")) {
											if (checkValidSubAcct(lSubAccountList, subAcctCode)) {
												journalVoucherBean.setSubAccountCode(subAcctCode);
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Sub Account head is not valid");
												sb.append("<br>");
											}
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Sub Account head should not be empty");
											sb.append("<br>");
										}
									} else if (journalVoucherBean.getAccountCode().equals("10050001") || journalVoucherBean.getAccountCode().equals("10050002") 
											|| journalVoucherBean.getAccountCode().equals("10050006") || journalVoucherBean.getAccountCode().equals("10050007")) {
										lSubAccountList = commonUtilityService.getVessel();
										if (!subAcctCode.equals("")) {
											if (checkValidSubAcct(lSubAccountList, subAcctCode)) {
												journalVoucherBean.setSubAccountCode(subAcctCode);
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Sub Account head is not valid");
												sb.append("<br>");
											}
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Sub Account head should not be empty");
											sb.append("<br>");
										}
									}else if (journalVoucherBean.getAccountCode().equals("10070004")) {
										lSubAccountList = commonUtilityService.tradecreditorslist();
										if (!subAcctCode.equals("")) {
											if (checkValidSubAcct(lSubAccountList, subAcctCode)) {
												journalVoucherBean.setSubAccountCode(subAcctCode);
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Sub Account head is not valid");
												sb.append("<br>");
											}
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Sub Account head should not be empty");
											sb.append("<br>");
										}
									}else if (journalVoucherBean.getAccountCode().equals("20020006")) {
										lSubAccountList = commonUtilityService.getSubAccountCodeListTradeDebtorsCR1();
										if (!subAcctCode.equals("")) {
											if (checkValidSubAcct(lSubAccountList, subAcctCode)) {
												journalVoucherBean.setSubAccountCode(subAcctCode);
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Sub Account head is not valid");
												sb.append("<br>");
											}
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Sub Account head should not be empty");
											sb.append("<br>");
										}
									}else if (journalVoucherBean.getAccountCode().equals("10070001")) {
										lSubAccountList = commonUtilityService.getStaffListForAdvances(companyCode);
										if (!subAcctCode.equals("")) {
											if (checkValidSubAcct(lSubAccountList, subAcctCode)) {
												journalVoucherBean.setSubAccountCode(subAcctCode);
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Sub Account head is not valid");
												sb.append("<br>");
											}
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Sub Account head should not be empty");
											sb.append("<br>");
										}
									}

									else {
										if (subAccountHead != null && journalVoucherBean.getSubAccountCode() != null && !journalVoucherBean.getSubAccountCode().isEmpty()) {
											sb.append(" row- " + (rowCnt) + " : " + "For " + journalVoucherBean.getAccountCode() + " sub account code" + " not allowed.");
											/*
											 * sb.append(" row- " + (rowCnt) +
											 * " : " +
											 * "For "+journalVoucherBean.
											 * getAccountCode
											 * ()+" sub account code" +
											 * " not allowed. Sub account code allowed only for 10080001,20010001,10070002, 10070001"
											 * );
											 */
											sb.append("<br>");
										}

									}
								}
								Date date3 = new Date();

								System.out.println(" SAH Check After Validation : Row No : "+row.getRowNum() +"Time"+dateFormat.format(date3));

								Cell Description = row.getCell((short) 4);
								if (Description != null) {
									if (Description.getStringCellValue().trim() != null && !Description.getStringCellValue().trim().equalsIgnoreCase("null")
											&& !Description.getStringCellValue().trim().isEmpty()) {
										journalVoucherBean.setNarration(Description.getStringCellValue().trim());
									} else {
										sb.append(" row- " + (rowCnt) + " : " + "Narration is not valid");
										sb.append("<br>");
									}
								} else {
									sb.append(" row- " + (rowCnt) + " : " + "Narration should not be empty");
									sb.append("<br>");
								}

								Cell currency = row.getCell((short) 5);
								if (currency != null) {
									if (currency.getStringCellValue() != null && !currency.getStringCellValue().trim().equalsIgnoreCase("null")
											&& !currency.getStringCellValue().trim().isEmpty()) {
										journalVoucherBean.setCurrency(currency.getStringCellValue().trim());
										int currencyChkCount = journalVoucherDAO.getcurrency(currency.getStringCellValue().trim());
										if(currencyChkCount >=1) {
											journalVoucherBean.setCurrency(currency.getStringCellValue().trim());
										}
										else {
											sb.append(" row- " + (rowCnt) + " : " + "Currency code is wrong.");
											sb.append("<br>");
										}

									} else {
										sb.append(" row- " + (rowCnt) + " : " + "Currency is not valid");
										sb.append("<br>");
									}
								} else {
									sb.append(" row- " + (rowCnt) + " : " + "Currency should not be empty");
									sb.append("<br>");
								}

								Cell ExchangeRate = row.getCell((short) 6);
								if (ExchangeRate == null) {
									sb.append(" row -" + (rowCnt) + " : ExchangeRate is empty. ");
									sb.append("<br>");

								} else if (ExchangeRate.getCellType() == 1) {
									sb.append(" row- " + (rowCnt) + " : ExchangeRate should be in number format ");
									sb.append("<br>");

								} else if (ExchangeRate.getCellType() == 0) {
									journalVoucherBean.setExchangeRate(ExchangeRate.getNumericCellValue());
								}

								Cell TCDebitAmount = row.getCell((short) 7);
								if (TCDebitAmount == null) {
									sb.append(" row -" + (rowCnt) + " : TC Debit Amount is empty. ");
									sb.append("<br>");

								} else if (TCDebitAmount.getCellType() == 1) {
									sb.append(" row- " + (rowCnt) + " : TC Debit Amount should be in number format ");
									sb.append("<br>");

								} else {
									double TCDebitAmountrounded = CommonUtil.roundOffValue(TCDebitAmount.getNumericCellValue(), 3).doubleValue();
									System.out.println("-------------------- TCDebitAmount "+TCDebitAmountrounded);
									journalVoucherBean.setTcDebitAmount(TCDebitAmountrounded);
								}

								Cell BCDebitAmount = row.getCell((short) 8);
								if (BCDebitAmount == null) {
									sb.append(" row -" + (rowCnt) + " : BC Credit Amount is empty. ");
									sb.append("<br>");

								} else if (BCDebitAmount.getCellType() == 1) {
									sb.append(" row- " + (rowCnt) + " : BC Credit Amount should be in number format ");
									sb.append("<br>");

								} else {
									double BCDebitAmountrounded = CommonUtil.roundOffValue(BCDebitAmount.getNumericCellValue(), 3).doubleValue();
									System.out.println("----------------- BC Debit "+BCDebitAmountrounded);
									journalVoucherBean.setBcDebitAmount(BCDebitAmountrounded);
								}

								Cell TCCreditAmount = row.getCell((short) 9);
								if (TCCreditAmount == null) {
									sb.append(" row -" + (rowCnt) + " : TC Credit Amount is empty. ");
									sb.append("<br>");

								} else if (TCCreditAmount.getCellType() == 1) {
									sb.append(" row- " + (rowCnt) + " : TC Credit Amount should be in number format ");
									sb.append("<br>");

								} else {
									double TCCreditAmountrounded = CommonUtil.roundOffValue(TCCreditAmount.getNumericCellValue(), 3).doubleValue();
									System.out.println("----------------TCCreditAmount "+TCCreditAmountrounded);
									journalVoucherBean.setTcCreditAmount(TCCreditAmountrounded);
								}

								Cell BCCreditAmount = row.getCell((short) 10);
								if (BCCreditAmount == null) {
									sb.append(" row -" + (rowCnt) + " : BC Debit Amount is empty. ");
									sb.append("<br>");

								} else if (BCCreditAmount.getCellType() == 1) {
									sb.append(" row- " + (rowCnt) + " : BC Debit Amount should be in number format ");
									sb.append("<br>");

								} else {
									double bcDtlAmountrounded = CommonUtil.roundOffValue(BCCreditAmount.getNumericCellValue(), 3).doubleValue();
									System.out.println("-----------------bcDtlAmount "+bcDtlAmountrounded);
									journalVoucherBean.setBcCreditAmount(bcDtlAmountrounded);
								}
								
								
								DecimalFormat df = new DecimalFormat("#,##0.000");

								// ===================== DEBIT CHECK =====================
								if (journalVoucherBean.getTcDebitAmount() != 0.0) {
								    // Round exchange rate and TC amount to 3 decimals before multiplying
								    double exchangeRate = Math.round(journalVoucherBean.getExchangeRate() * 1000.0) / 1000.0;
								    double tcDebitAmount = Math.round(journalVoucherBean.getTcDebitAmount() * 1000.0) / 1000.0;

								    double bcDebitUsd =tcDebitAmount / exchangeRate ;

								    // Round calculated and actual BC Debit to 3 decimals
								    double bcDebitUsdRounded = Math.round(bcDebitUsd * 1000.0) / 1000.0;
								    double bcDebitAmountRounded = Math.round(journalVoucherBean.getBcDebitAmount() * 1000.0) / 1000.0;

								    // Calculate difference
								    double difference = bcDebitAmountRounded - bcDebitUsdRounded;
                                     System.out.println("bc diff " + difference);
								    // Allow tolerance of ±1
//                                     if (Math.abs(difference) > 0) {
//                                    	    sb.append("Row ")
//                                    	      .append(rowCnt)
//                                    	      .append(": BC Debit mismatch (Expected: ")
//                                    	      .append(df.format(bcDebitUsdRounded))
//                                    	      .append(" | Actual: ")
//                                    	      .append(df.format(bcDebitAmountRounded))
//                                    	      .append(" | Diff: ")
//                                    	      .append(df.format(Math.abs(difference)))
//                                    	      .append(")")
//                                    	      .append("<br>");
//                                    	}
								}

								// ===================== CREDIT CHECK =====================
								if (journalVoucherBean.getTcCreditAmount() != 0.0) {
								    // Round exchange rate and TC amount to 3 decimals before multiplying
								    double exchangeRate = Math.round(journalVoucherBean.getExchangeRate() * 1000.0) / 1000.0;
								    double tcCreditAmount = Math.round(journalVoucherBean.getTcCreditAmount() * 1000.0) / 1000.0;

								    double tcCreditUsd = tcCreditAmount / exchangeRate;

								    // Round calculated and actual BC Credit to 3 decimals
								    double tcCreditUsdRounded = Math.round(tcCreditUsd * 1000.0) / 1000.0;
								    double bcCreditAmountRounded = Math.round(journalVoucherBean.getBcCreditAmount() * 1000.0) / 1000.0;

								    // Calculate difference
								    double difference = bcCreditAmountRounded - tcCreditUsdRounded;
								    System.out.println("tc diff " + difference);
								    // Allow tolerance of ±1
//								    if (Math.abs(difference) > 0) {
//								        sb.append("Row ")
//								          .append(rowCnt)
//								          .append(": BC Credit mismatch (Expected: ")
//								          .append(df.format(tcCreditUsdRounded))
//								          .append(" | Actual: ")
//								          .append(df.format(bcCreditAmountRounded))
//								          .append(" | Diff: ")
//								          .append(df.format(Math.abs(difference)))
//								          .append(")")
//								          .append("<br>");
//								    }
								}


								
								Date date4 = new Date();
								Date date10 = new Date();
								
								Date date120 = new Date();



								System.out.println(" Voyage Starts --->"+row.getRowNum() +" Time <=> "+dateFormat.format(date4));

								Cell voyageref = row.getCell((short) 12);

								int isReq = 0;
								System.out.println(" Voyage Count "+row.getRowNum() +"Time <=>"+dateFormat.format(date10));

								int count =0;
								JournalVoucherBean jvBean = new JournalVoucherBean();
								 	
								if(voyageref !=null){
								jvBean = journalVoucherDAO.checkVoyage(voyageref.getStringCellValue().trim());	
								}
								if(!CommonUtil.returnEmptyForNull(jvBean.getVoyageCode()).isEmpty()){
									Integer voyageChkCount = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.getVoyageListByVesselCheckCount,
											new Object[] { jvBean.getVoyageCode() }, Integer.class);
									
									Integer voyageChkCountGL = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.getVoyageListByVesselCheckCountGL,
											new Object[] { jvBean.getVoyageCode() }, Integer.class);
																		
									int voyageCount =0;
									int voyageCountGL =0;
									if(voyageChkCount >=1 || voyageChkCountGL > 0) {
										if(journalVoucherBean.getCompanyCode().equalsIgnoreCase("C0028") && journalVoucherBean.getCompanyCode() !=null)
										{
											voyageCount = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.getVoyageListByVesselCheckCount,
											new Object[] { jvBean.getVoyageCode() }, Integer.class);
										}else {
											voyageCount = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.getVoyageListByVesselAndCompanyCount,
											new Object[] { jvBean.getVoyageCode(),journalVoucherBean.getCompanyCode() }, Integer.class);
											
											voyageCountGL = jdbcTemplate.queryForObject(CommonUtilityQueryUtil.getVoyageListByVesselAndCompanyCountGL,
													new Object[] { jvBean.getVoyageCode(),journalVoucherBean.getCompanyCode() }, Integer.class);
										}
										
									if(voyageCount== 0 && voyageCountGL == 0) {
										count=0;
										sb.append(" row- " + (rowCnt) +":"+jvBean.getVoyageCode().trim()+ " : Voyage Company is not present under "+ journalVoucherBean.getCompanyCode() );
										return sb.toString();
									}else {
										count=1;
									}
									}
									else {
										sb.append(" row- " + (rowCnt) +":"+jvBean.getVoyageCode().trim()+ " : Voyage is not present in the system." );
										return sb.toString();
									}
									
								}
								 
								
//								System.out.println(voyageref.getStringCellValue().trim()+"voyage count"+count);
								if (acctHeadValid) {						
									 
									 String mandata=  map.get(journalVoucherBean.getAccountCode().trim()+"-Vessel");
									 if(mandata!=null){
										 isReq=1;
									 }									
									//isReq = journalVoucherDAO.checkAttibuteMandatory(journalVoucherBean.getAccountCode().trim(), "Vessel");
								}
								boolean isVessel = false;
								Cell Vessel = row.getCell((short) 11);

								if (Vessel != null) {
									// else{
									if (!Vessel.toString().equals("") && CommonUtil.returnEmptyForNull(jvBean.getVesselCode()).isEmpty()) {
										String vesselCode = journalVoucherDAO.checkVessel(Vessel.getStringCellValue().trim());
										if (vesselCode != null && !vesselCode.trim().equalsIgnoreCase("null") && !vesselCode.trim().isEmpty()) {
											journalVoucherBean.setVesselCode(vesselCode);
											isVessel = true;
										} else {
											
											Cell Voyage = row.getCell((short) 12);
											
											
											if (count > 0) {
												String vesselCodes="";	
											 vesselCodes = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.vessel_code,
													new Object[] { Voyage.getStringCellValue().trim() }, String.class);
											journalVoucherBean.setVesselCode(vesselCodes);
											System.out.println(" Vessel from Voy Query After "+row.getRowNum() +"Time <=>"+dateFormat.format(date120));

											isVessel = true;
											} else { 
												System.out.println(Voyage.getStringCellValue().trim() +"473"+count);

												sb.append(" row- " + (rowCnt) +":"+voyageref.getStringCellValue().trim()+ " : Voyage is not valid.");
												return sb.toString();
											}
											/*
											 * isVessel=false; if(isReq>0){
											 * sb.append(" row- " + (rowCnt) +
											 * " : " + "Vessel is not valid");
											 * sb.append("<br>"); }
											 */
										}
									} else if(CommonUtil.returnEmptyForNull(jvBean.getVesselCode()).isEmpty()) {
										
										Cell Voyage = row.getCell((short) 12);
									
										if (count > 0) {
										String vesselCode = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.vessel_code, new Object[] { Voyage.getStringCellValue().trim() },
												String.class);
										journalVoucherBean.setVesselCode(vesselCode);
										isVessel = true;
										} else {
											System.out.println(Voyage.getStringCellValue().trim() +"494"+count);

											sb.append(" row- " + (rowCnt) +":"+voyageref.getStringCellValue().trim()+ " : Voyage is not valid.");
											return sb.toString();
										}
										
									}
								
								}
							
								else {
									System.out.println("Last Condition");
								}

								int isSecReq = 0;
								boolean isSec = false;
								if (acctHeadValid) {
									String mandata=  map.get(journalVoucherBean.getAccountCode().trim()+"-Service");
									 if(mandata!=null){
										 isSecReq=1;
									 }		
								
								}
								Cell Service = row.getCell((short) 13);
								if (Service != null && CommonUtil.returnEmptyForNull(jvBean.getSectorCode()).isEmpty()) {
									String serviceCode = journalVoucherDAO.getSectorCode(Service.getStringCellValue().trim());
									if (serviceCode != null && serviceCode != "null" && serviceCode != "") {
										journalVoucherBean.setSectorCode(serviceCode);
										isSec = true;
									} else {
										
											Cell Voyage = row.getCell((short) 12);
											System.out.println(rowCnt);
//											System.out.println(Voyage.getStringCellValue().trim() +""+count);
										if (count > 0) {
//											String sectorCode = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.sector_code,
//													new Object[] { Voyage.getStringCellValue().trim() }, String.class);
											journalVoucherBean.setVesselCode("");
										}else if(isSecReq>0) {
//											System.out.println(Voyage.getStringCellValue().trim() +"536"+count);
											sb.append(" row- " + (rowCnt) +" : Sector should not be empty");
											return sb.toString();
										}
										else {

										}
										isVessel = true;
										/*
										 * isSec=false; if(isSecReq>0){
										 * sb.append(" row -" + (rowCnt) +
										 * " : Service is not valid. ");
										 * sb.append("<br>");
										 * 
										 * }
										 */
									}
								} else if (CommonUtil.returnEmptyForNull(jvBean.getSectorCode()).isEmpty()){

									Cell Voyage = row.getCell((short) 12);
									if (Voyage != null) {
									System.out.println(rowCnt);
									System.out.println(Voyage.getStringCellValue().trim());
									
									if (count > 0) {
										String sectorCode = "";
										 sectorCode = jdbcTemplate.queryForObject(JournalVoucherQueryUtil.sector_code, new Object[] { Voyage.getStringCellValue().trim() },
												String.class);
										journalVoucherBean.setVesselCode(sectorCode);
										isVessel = true;
									} else {

										sb.append(" row- " + (rowCnt) +":"+voyageref.getStringCellValue().trim()+ " : Voyage is not valid.");
										return sb.toString();
									}
									/*
									 * isSec=false; if(isSecReq>0){
									 * sb.append(" row- " + (rowCnt) + " : " +
									 * "Service should not be empty");
									 * sb.append("<br>"); }
									 */
									
									}	else {
										System.out.println("Last Condition");
									}

								}

								int isVoyReq = 0;
								if (acctHeadValid) {
								
									String mandata=  map.get(journalVoucherBean.getAccountCode().trim()+"-Voyage");
									 if(mandata!=null){
										 isVoyReq=1;
									 }		
								
								}
								isVoyReq = journalVoucherDAO.checkAttibuteMandatory(journalVoucherBean.getAccountCode().trim(), "Voyage");
								Cell Voyage = row.getCell((short) 12);
								if (Voyage != null) {
									

									if (jvBean.getVoyageCode() != null && !jvBean.getVoyageCode().trim().equalsIgnoreCase("null") && !jvBean.getVoyageCode().trim().isEmpty()) {
										journalVoucherBean.setVoyageCode(jvBean.getVoyageCode().trim());
										journalVoucherBean.setSectorCode(jvBean.getSectorCode());
										journalVoucherBean.setVesselCode(jvBean.getVesselCode());
									} else {
										if(count == 0){
											sb.append("<br>");
										}
										else {
										// if(isVoyReq>0){

										sb.append(" row- " + (rowCnt) +":"+voyageref.getStringCellValue().trim()+ " : Voyage is not valid.");
										sb.append("<br>");
									 
										return sb.toString();
										// }
										}
										System.out.println("Vessel Cond:  " + isReq + " " + isVessel);
										
									}
								} else {
									if (isVoyReq > 0) {
										sb.append(" row- " + (rowCnt) + " : " + "Voyage should not be empty");
										sb.append("<br>");
									}
								}
								
								int isjvType = 0;
								boolean isJv = false;

								if (acctHeadValid) {
									isjvType = journalVoucherDAO.checkAttibuteMandatory(journalVoucherBean.getAccountCode().trim(), "JV Type");
									String mandata=  map.get(journalVoucherBean.getAccountCode().trim()+"-JV Type");
									 if(mandata!=null){
										 isjvType=1;
									 }		
								
								}
								
								Cell jvType = row.getCell((short) 14);
								if (jvType != null && CommonUtil.returnEmptyForNull(jvBean.getJvType()).isEmpty() && isjvType==1) {
									String GetJvType = journalVoucherDAO.getJvType(jvType.getStringCellValue().trim());
									if (GetJvType != null && GetJvType != "null" && GetJvType != "") {
										journalVoucherBean.setJvType(GetJvType);
										isJv = true;
									}
								else {

										sb.append(" row- " + (rowCnt) +":"+jvType.getStringCellValue().trim()+ " : Jv type is not valid.");
										return sb.toString();
									}
								}
								else {
									if (isjvType > 0) {
										sb.append(" row- " + (rowCnt) + " : " + "Jv Type should not be empty");
										sb.append("<br>");
									}
								}
								
								
//								POL Mandatory check - shakthi added - By making 40&50 series group head - POL Mandatory
								
								
								int ispolcheck = 0;
								boolean isPOL = false;

								if (acctHeadValid) {
									ispolcheck = journalVoucherDAO.checkAttibuteMandatory(journalVoucherBean.getAccountCode().trim(), "Port");
									String mandata=  map.get(journalVoucherBean.getAccountCode().trim()+"-Port");
									 if(mandata!=null){
										 ispolcheck=1;
									 }		
								
								}
								
								Cell POLchk = row.getCell((short) 15);
								if (POLchk != null && CommonUtil.returnEmptyForNull(jvBean.getPortCode()).isEmpty()) {
									String getPortvalue = journalVoucherDAO.getPOL(POLchk.getStringCellValue().trim());
									if (getPortvalue != null && getPortvalue != "null" && getPortvalue != "") {
										journalVoucherBean.setPortCode(getPortvalue);
										isPOL = true;
									}
								else {
										System.out.println(POLchk.getStringCellValue().trim() +"POL"+count);

										sb.append(" row- " + (rowCnt) +":"+POLchk.getStringCellValue().trim()+ " : POL is not valid.");
										return sb.toString();
									}
								}
								else {
									if (ispolcheck > 0) {
										sb.append(" row- " + (rowCnt) + " : " + "POL should not be empty");
										sb.append("<br>");
									}
								}
								
								
								
								
								
								
								
								Date date5 = new Date();

								System.out.println(" After Vsl/Voy/Sector Check *** Row No : "+row.getRowNum() +" Time <=>"+dateFormat.format(date5));

								if (iCount == 1) {
									journalVoucherDTOHdr.setNarration(journalVoucherBean.getNarration());
								}
								journalVoucherBean.setSlNo(iCount);
//								System.out.println("After BCAmt:::::::::" + bcDtlAmount + ":::::After tcamt:::::::;" + tcDtlAmount);

								bcDtlAmount = bcDtlAmount + journalVoucherBean.getBcCreditAmount();
								tcDtlAmount = tcDtlAmount + journalVoucherBean.getBcDebitAmount(); //410842.65 + 1403.688 = 412,245.688
								System.out.println("Before Rounding BCAmt:::::::::" + bcDtlAmount + ":::::Before Rounding tcamt:::::::;" + tcDtlAmount);
								bcDtlAmount = CommonUtil.roundOffValue(bcDtlAmount, 2).doubleValue();
								tcDtlAmount = CommonUtil.roundOffValue(tcDtlAmount, 2).doubleValue();
								System.out.println("After BCAmt:::::::::" + bcDtlAmount + ":::::After tcamt:::::::;" + tcDtlAmount);
								journalVoucherDtlBeanList.add(journalVoucherBean);

								iCount++;
							} else if (firstColCrDr.equalsIgnoreCase("END")) { // END
																				// -
																				// Next
																				// Pin
								bcDtlAmount = CommonUtil.roundOffValue(bcDtlAmount, 2).doubleValue();
								tcDtlAmount = CommonUtil.roundOffValue(tcDtlAmount, 2).doubleValue();
								System.out.println("BCAmt:::::::::" + bcDtlAmount + ":::::tcamt:::::::;" + tcDtlAmount);
								Date date6 = new Date();

								System.out.println(" Before Final Validation *** "+row.getRowNum() +"Time  ***"+dateFormat.format(date6));

								if (bcDtlAmount == tcDtlAmount) {
									System.out.println("Set table : 11");
									journalVoucherDTOHdr.setTables(journalVoucherDtlBeanList);
									iCount = 1;
									journalVoucherDTOHdrList.add(journalVoucherDTOHdr);
									journalVoucherDtlBeanList = new ArrayList<>();
									journalVoucherDTOHdr = new JournalVoucherDTO();
									bcDtlAmount = 0.0;
									tcDtlAmount = 0.0;
								} else {
									sb.append(" row- " + (rowCnt) + " : Amount Should Be Same ");
									sb.append("<br>");
									iCount = 0;
								}

							}

						}
					}

				}
			}
//			Amount MisMatch : Total TC - 90 Total BC 99 Dif(9)  getTcCreditAmount
			
			Double total = journalVoucherDtlBeanList.stream()
			        .mapToDouble(bc -> bc.getBcCreditAmount()).sum();
			
			Double total2 = journalVoucherDtlBeanList.stream()
			        .mapToDouble(bc -> bc.getBcDebitAmount()).sum();

			
			total = CommonUtil.roundOffValue(total, 2).doubleValue();
			total2 = CommonUtil.roundOffValue(total2, 2).doubleValue();

			System.out.println(total);
			System.out.println(total2);
			
//			total = CommonUtil.roundOffValue(bcDtlAmount, 2).doubleValue();
//			tcDtlAmount = CommonUtil.roundOffValue(tcDtlAmount, 2).doubleValue();
			
			DecimalFormat df = new DecimalFormat("#,##0.000");

			double diff = Math.floor((total - total2) * 1000) / 1000.0;

			System.out.println(
				    "BCCredit Total ::::::::: " + total +
				    " ::::: BCDebit Total ::::::: " + total2 +
				    " ::::: Difference ::::::: " + df.format(diff)
				);
			
			
			if (!df.format(total).equals(df.format(total2))) {
			    sb.append("Total Mismatch: BCCredit ")
			      .append(df.format(total))
			      .append(" ≠ BCDebit ")
			      .append(df.format(total2))
			      .append(" | Diff: ")
			      .append(df.format(diff))
			      .append("<br>");
			}
			System.out.println("Set table : 22" + journalVoucherDtlBeanList.size());
			// if(journalVoucherDtlBeanList.size()>0){
			journalVoucherDTOHdr.setTables(journalVoucherDtlBeanList);
			// }
			// if(journalVoucherDTOHdr.getCompany()!=null){
			journalVoucherDTOHdrList.add(journalVoucherDTOHdr);
			// }
			System.out.println("JV Header List" + journalVoucherDTOHdrList.size());
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			if (sb.toString().isEmpty()) {
				for (JournalVoucherDTO jvHdr : journalVoucherDTOHdrList) {
					System.out.println(jvHdr.getTables());
					if (jvHdr.getTables().size() > 0) {
						Date date7 = new Date();
						Date date8 = new Date();
						
						int countSaveRightsAccess = journalVoucherDAO.checkRightforSave(userId);
						int countSaveDraftRightsAccess = journalVoucherDAO.checkRightforSaveDraft(userId);
						System.out.println(" Before Save: Time <===> "+dateFormat.format(date7));
					///	if (countSaveDraftRightsAccess>0 && countSaveRightsAccess==0) {
							String formCode = "F0015";
							jvHdr.setFormCode(formCode);
							journalVoucherDAO.saveJournalVoucherDataDraft(jvHdr, userId);							
					///	} else {
					///		String formCode = "F0015";
					///		jvHdr.setFormCode(formCode);
					//		journalVoucherDAO.saveJournalVoucherData(jvHdr, userId);
					//	}
						System.out.println(" After Save : Time <===> "+dateFormat.format(date8));

					}
				}
				sMessage = sb.toString();
				return sMessage;
			} else {
				sMessage = sb.toString();
				return sMessage;
			}

		} catch (Exception e) {
			sMessage = "Error";
			e.printStackTrace();
		}

		return sMessage;
	}

	public boolean checkValidSubAcct(List<CommonUtilityBean> lSubAccountList, String subAcctCode) {
		boolean isValid = false;
		for (CommonUtilityBean obj : lSubAccountList) {
			if (obj.getId() != null && obj.getId().contains(subAcctCode)) {
				return isValid = true;
			}
		}
		return isValid;
	}

	@Override
	public List<JournalVoucherBean> getjournalNo(String jvcode) {
		// TODO Auto-generated method stub
		return journalVoucherDAO.getjournalNo(jvcode);
	}
	
	@Override
	public List<JournalVoucherBean> getjournalNumber(String jvcode) {
		// TODO Auto-generated method stub
		return journalVoucherDAO.getjournalNumber(jvcode);
	}

	@Override
	public List<JournalVoucherDTO> getJournalVoucherDraftListNew(String formCode, String userId, String compCode) throws Exception {
		return journalVoucherDAO.getJournalVoucherDraftListNew(formCode, userId,compCode);
	}

	@Override
	public JournalVoucherResultBean approveJV(String jvNumber, String userId, String approveDate) {
		// TODO Auto-generated method stub
		return journalVoucherDAO.approveJV(jvNumber, userId,approveDate);
	}
	
	@Override
	public JournalVoucherResultBean fileUploadCheck(String jvNumber) throws Exception {
		// TODO Auto-generated method stub
		return journalVoucherDAO.fileUploadCheck(jvNumber);
	}

	@Override
	public List<JournalVoucherDTO> getPendingClosureList(String formCode) {
		// TODO Auto-generated method stub
		return journalVoucherDAO.getPendingClosureList(formCode);
	}

	@Override
	public List<JournalVoucherDTO> getPendingClosureListwithCompany(String formCode, String company) {
		// TODO Auto-generated method stub
		return journalVoucherDAO.getPendingClosureListwithCompany(formCode, company);
	}

	@Override
	public JournalVoucherDTO getClosureJVEditDataDraft(String objJournalVoucherId)  throws Exception {
		// TODO Auto-generated method stub
		return journalVoucherDAO.getClosureJVEditDataDraft(objJournalVoucherId);
	}

	@Override
	public JournalVoucherResultBean updateConsolidatedClosureDraft(String consolidatedDrafts, String draftJV) {
		// TODO Auto-generated method stub
		return journalVoucherDAO.updateConsolidatedClosureDraft(consolidatedDrafts,draftJV);
	}
	
	@Override
	public JournalVoucherResultBean addRecurringJV(JournalVoucherDTO objJournalVoucherData, String userId){
		// TODO Auto-generated method stub
		return journalVoucherDAO.addRecurringJV(objJournalVoucherData, userId);
	}
}