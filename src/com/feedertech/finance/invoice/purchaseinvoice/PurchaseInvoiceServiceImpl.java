package com.feedertech.finance.invoice.purchaseinvoice;

import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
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
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;

@Component
public class PurchaseInvoiceServiceImpl implements PurchaseInvoiceService {

	@Autowired
	PurchaseInvoiceDAO objPurchaseInvoiceDAO;
	

	@Autowired
	CommonUtilityService commonUtilityService;

	@Override
	public List<PurchaseInvoiceListBean> getSupplierList() throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getSupplierList();
	}

	@Override
	public List<PurchaseInvoiceListBean> getPurchaseNo() throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getPurchaseNo();
	}

	@Override
	public String checkPartyInv(String partyInvNo) {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.checkPartyInv(partyInvNo);
	}
	
	@Override
	public List<PurchaseInvoiceListBean> getSupplierCur(String supplierCode) throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getSupplierCur(supplierCode);
	}

	@Override
	public List<PurchaseInvoiceListBean> getPurchaseCur(String purchaseNo) throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getPurchaseCur(purchaseNo);
	}

	@Override
	public List<PurchaseInvoiceDetailBean> getAccountList() throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getAccountList();
	}

	@Transactional
	@Override
	public PurchaseInvoiceResultBean addPurchaseInvoice(PurchaseInvoiceListBean objPurchaseInvoiceBean) throws CustomException, ParseException {
		return objPurchaseInvoiceDAO.addPurchaseInvoice(objPurchaseInvoiceBean);
	}

	@Transactional
	@Override
	public PurchaseInvoiceResultBean addPurchaseInvoiceDraft(PurchaseInvoiceListBean objPurchaseInvoiceBean) throws CustomException {
		return objPurchaseInvoiceDAO.addPurchaseInvoiceDraft(objPurchaseInvoiceBean);
	}
	
	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvoiceAccountListDrpDwn() throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getPurchaseInvoiceAccountListDrpDwn();
	}
	
	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvoiceAccountListDrpDwnNew(String sCompanyCode) throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getPurchaseInvoiceAccountListDrpDwnNew(sCompanyCode);
	}
	
	@Override
	public PurchaseInvoiceListBean getVoyagecheck(String voyageCode,String accountcode) {
		return objPurchaseInvoiceDAO.getVoyagecheck(voyageCode,accountcode);
	}
	
	
	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvoiceAccountList() throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getPurchaseInvoiceAccountList();
	}

	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvHdrList(String formCode, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getPurchaseInvHdrList(formCode, userId);
	}
	
	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvHdrDraftList(String formCode, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getPurchaseInvHdrDraftList(formCode, userId);
	}
	

	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvHdrDraftListInsurancePIN(String formCode, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getPurchaseInvHdrDraftListInsurancePIN(formCode, userId);
	}
	

	@Override
	public boolean deletePurchaseInvoice(String invoiceNo) throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.deletePurchaseInvoice(invoiceNo);
	}

	@Override
	public List<PurchaseInvoiceListBean> getCompanyList() throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getCompanyList();
	}

	@Override
	public List<PurchaseInvoiceListBean> getSubGroupListDrpDwn() throws CustomException {
		return objPurchaseInvoiceDAO.getSubGroupListDrpDwn();
	}

	@Override
	public List<PurchaseInvoiceListBean> getSubGrpAccountList(String subGrp) throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getSubGrpAccountList(subGrp);
	}

	@Override
	public List<PurchaseInvoiceListBean> getSubAccountList() throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getSubAccountList();
	}

	@Override
	public PurchaseInvoiceListBean getPurchaseInvoiceDetail(String sPurchaseInvoiceNo) {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getPurchaseInvoiceDetail(sPurchaseInvoiceNo);
	}

	
	
	@Override
	public boolean updatePurchaseInvoice(PurchaseInvoiceListBean objPurchaseInvoiceBean) {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.updatePurchaseInvoice(objPurchaseInvoiceBean);
	}
	
	@Override
	public boolean toVerify(PurchaseInvoiceListBean objPurchaseInvoiceBean) {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.toVerify(objPurchaseInvoiceBean);
	}

	@Override
	public List<PurchaseInvoiceDetailBean> getCurrencyList() {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getCurrencyList();
	}

	@Override
	public PrintPurchaseInvoiceBean getPurchaseInvoiceForView(String purchaseInvoiceNo) {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getPurchaseInvoiceForView(purchaseInvoiceNo);
	}
	@Override
	public PrintPurchaseInvoiceBean getPurchaseInvoiceForPendingView(String purInvoiceNo) {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getPurchaseInvoiceForPendingView(purInvoiceNo);
	}

	@Override
	public String uploadFile(MultipartFile file) {

		ArrayList<PurchaseInvoiceListBean> alFinalPurchaseInvoice = new ArrayList<>();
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

			int rowCnt = 0,  iCount=1;
			double bcDtlAmount=0.0, tcDtlAmount=0.0;
			ArrayList<PurchaseInvoiceListBean> alPurchaseInvoice = new ArrayList<>();
			List<PurchaseInvoiceDetailBean> alDetailList = new ArrayList<>();
			PurchaseInvoiceListBean objPurchaseInvoiceListBean = null;			
			PurchaseInvoiceDetailBean objPurchaseInvoiceDetailBean = null;
			while (rowIterator.hasNext()) {
				
				
				Row row = rowIterator.next();
				if( row != null ){
					 
					 rowCnt += 1;
					if (stopExec != 0) {
						break;
					}
					
					if (rowCnt > 1) {
						System.out.println("rowCnt+++++" + rowCnt);
						String companyShortName = "";
						String firstColCrDr = ""; 
						
						Cell crdrFirstColumn = row.getCell((short) 0);
						Cell company = row.getCell((short) 1);
						
							if(crdrFirstColumn!=null){
								firstColCrDr = crdrFirstColumn.getStringCellValue().trim();
								
								if(firstColCrDr.equalsIgnoreCase("##")){ //Stop
									break;
								}
								else if(firstColCrDr.equalsIgnoreCase("CR")){ //Header
									 objPurchaseInvoiceListBean = new PurchaseInvoiceListBean();
									if (company != null) {
										companyShortName = company.getStringCellValue().trim();
										String companyCode = objPurchaseInvoiceDAO.getCompanyCode(companyShortName);
										if (companyCode != null && companyCode != "null" && companyCode != "") {
											objPurchaseInvoiceListBean.setCompany(companyCode);										
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Company is not valid");
											sb.append("\n");
										}
										
										Cell entryDate = row.getCell((short) 2);
										java.text.SimpleDateFormat formatter = new java.text.SimpleDateFormat("dd/MM/yyyy");
										if (entryDate == null) {
											sb.append(" row -" + (rowCnt) + " : Entry Date is empty. ");
											sb.append("\n");		
										} else if (entryDate.getCellType() == 1) {
											sb.append(" row- " + (rowCnt) + " : Entry Date Format Should be (DD/MM/YYYY). ");
											sb.append("\n");		
										} else if (entryDate.getCellType() == 0) {
											objPurchaseInvoiceListBean.setPuchaseInvoiceDate(formatter.format(entryDate.getDateCellValue()));
			
										} else{
											sb.append(" row- " + (rowCnt) + " : Entry Date Format Should be (DD/MM/YYYY). ");
											sb.append("\n");
										}
										
										Cell supplier = row.getCell((short) 3);
										if (supplier != null) {
											String supplierAccountCode = objPurchaseInvoiceDAO.getSupplierAccountCode(supplier.getStringCellValue().trim());
											if (supplierAccountCode != null && supplierAccountCode != "null" && supplierAccountCode != "") {
												objPurchaseInvoiceListBean.setSupplier(supplierAccountCode);
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Supplier is not valid");
												sb.append("\n");
											}
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Supplier should not be empty");
											sb.append("\n");
										}
										
										Cell PartyInvoiceNo = row.getCell((short) 4);
										
										if (PartyInvoiceNo != null) {
											if(PartyInvoiceNo.getCellType() == PartyInvoiceNo.CELL_TYPE_NUMERIC){
												if (PartyInvoiceNo.getNumericCellValue() > 0) {
													BigDecimal bd = new BigDecimal(PartyInvoiceNo.getNumericCellValue());
													objPurchaseInvoiceListBean.setPartyInvoiceNo(String.valueOf(bd));
												} else {
													sb.append(" row- " + (rowCnt) + " : " + "Party Invoice No is not valid");
													sb.append("\n");
												}
											}else if(PartyInvoiceNo.getCellType() == PartyInvoiceNo.CELL_TYPE_STRING){
												if (PartyInvoiceNo.getStringCellValue().trim() != null && PartyInvoiceNo.getStringCellValue().trim() != "null"
														&& PartyInvoiceNo.getStringCellValue().trim() != "") {
													objPurchaseInvoiceListBean.setPartyInvoiceNo((PartyInvoiceNo.getStringCellValue().trim()));
												} else {
													sb.append(" row- " + (rowCnt) + " : " + "Party Invoice No is not valid");
													sb.append("\n");
												}
											}else{
												sb.append(" row- " + (rowCnt) + " : " + "Party Invoice No is not valid");
												sb.append("\n");
											}
											
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Party Invoice No should not be empty");
											sb.append("\n");
										}
										
										
										Cell partyInvDate = row.getCell((short) 5);
										if (partyInvDate == null) {
											sb.append(" row -" + (rowCnt) + " : Party Inv Date is empty. ");
											sb.append("\n");
			
										} else if (partyInvDate.getCellType() == 1) {
											sb.append(" row- " + (rowCnt) + " : Party Inv Date Format Should be (DD/MM/YYYY). ");
											sb.append("\n");
			
										} else if (partyInvDate.getCellType() == 0) {
											objPurchaseInvoiceListBean.setPartyInvoiceDate(formatter.format(partyInvDate.getDateCellValue()));
			
										}else{
											sb.append(" row- " + (rowCnt) + " : Party Inv Date Format Should be (DD/MM/YYYY). ");
											sb.append("\n");
										}
			
										Cell currency = row.getCell((short) 6);
										if (currency != null) {
											if (currency.getStringCellValue().trim() != null && currency.getStringCellValue().trim() != "null"
													&& currency.getStringCellValue().trim() != "") {
												objPurchaseInvoiceListBean.setCurrency(currency.getStringCellValue().trim());
												
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Currency is not valid");
												sb.append("\n");
											}
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Currency should not be empty");
											sb.append("\n");
										}
			
										Cell ExchangeRate = row.getCell((short) 7);
										if (ExchangeRate == null) {
											sb.append(" row -" + (rowCnt) + " : ExchangeRate is empty. ");
											sb.append("\n");
			
										} else if (ExchangeRate.getCellType() == 1) {
											sb.append(" row- " + (rowCnt) + " : ExchangeRate should be in number format ");
											sb.append("\n");
			
										} else if (ExchangeRate.getCellType() == 0) {
											objPurchaseInvoiceListBean.setExchangeRate(ExchangeRate.getNumericCellValue());										
										}
										
										
										Cell Duedate = row.getCell((short) 8);
										if (Duedate == null) {
											sb.append(" row -" + (rowCnt) + " : Due Date is empty. ");
											sb.append("\n");
			
										} else if (Duedate.getCellType() == 1) {
											sb.append(" row- " + (rowCnt) + " : Due Date Format Should be (DD/MM/YYYY). ");
											sb.append("\n");
			
										} else if (Duedate.getCellType() == 0) {
											objPurchaseInvoiceListBean.setDueDate(formatter.format(Duedate.getDateCellValue()));
			
										}else{
											sb.append(" row- " + (rowCnt) + " : Due Date Format Should be (DD/MM/YYYY). ");
											sb.append("\n");
										}
			
										Cell TCAmount = row.getCell((short) 9);
										if (TCAmount == null) {
											sb.append(" row -" + (rowCnt) + " : TCAmount is empty. ");
											sb.append("\n");
			
										} else if (TCAmount.getCellType() == 1) {
											sb.append(" row- " + (rowCnt) + " : TCAmount should be in number format ");
											sb.append("\n");
			
										} else if (TCAmount.getCellType() == 0) {
											objPurchaseInvoiceListBean.setTcAmount(TCAmount.getNumericCellValue());										
										}
			
										Cell BCAmount = row.getCell((short) 10);
										if (BCAmount == null) {
											sb.append(" row -" + (rowCnt) + " : BCAmount is empty. ");
											sb.append("\n");
			
										} else if (BCAmount.getCellType() == 1) {
											sb.append(" row- " + (rowCnt) + " : BCAmount should be in number format ");
											sb.append("\n");
			
										} else {
											objPurchaseInvoiceListBean.setBcAmount(BCAmount.getNumericCellValue());
										}
			
										Cell Description = row.getCell((short) 11);
										if (Description != null) {
											if (Description.getStringCellValue().trim() != null && Description.getStringCellValue().trim() != "null"
													&& Description.getStringCellValue().trim() != "") {
												objPurchaseInvoiceListBean.setDescription(Description.getStringCellValue().trim());											
											} else {
												sb.append(" row- " + (rowCnt) + " : " + "Description is not valid");
												sb.append("\n");
											}
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Description should not be empty");
											sb.append("\n");
										}
										
									}else{
										sb.append(" row- " + (rowCnt) + " : " + "Company should not be empty");
										sb.append("\n");
									}
								}else if(firstColCrDr.equalsIgnoreCase("DR")){ //Detail
									objPurchaseInvoiceDetailBean = new PurchaseInvoiceDetailBean();
									List<PurchaseInvoiceDetailBean> alDtlList = new ArrayList<>();
									
									companyShortName = company.getStringCellValue().trim();
									String companyCode = objPurchaseInvoiceDAO.getCompanyCode(companyShortName);
									if (companyCode != null && companyCode != "null" && companyCode != "") {
										objPurchaseInvoiceDetailBean.setCompanyCode(companyCode);								
									} else {
										sb.append(" row- " + (rowCnt) + " : " + "Company is not valid");
										sb.append("\n");
			
		     }

									Cell AccountHead = row.getCell((short) 3);
									boolean acctHeadValid=false;
									if (AccountHead != null) {
										String sAcctHeadCode = objPurchaseInvoiceDAO.getAccountHeadCode(AccountHead.getStringCellValue().trim());
										if (sAcctHeadCode != null && sAcctHeadCode != "null" && sAcctHeadCode != "") {
											objPurchaseInvoiceDetailBean.setAccountHeadCode(sAcctHeadCode);
											acctHeadValid=true;
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Account head is not valid");
											sb.append("\n");
										}
									} else {
										sb.append(" row- " + (rowCnt) + " : " + "Account head should not be empty");
										sb.append("\n");	
									}
									
									String subAcctCode="";
									Cell subAccountHead = row.getCell((short) 16);
									
	                                 if (subAccountHead != null) {
										
										String subAcctHeadCodeCell="";
										if (subAccountHead.getCellType() == 0) {
											subAcctHeadCodeCell= String.valueOf(subAccountHead.getNumericCellValue());

										} else if (subAccountHead.getCellType() == 1) {

											subAcctHeadCodeCell=subAccountHead.getStringCellValue().trim();

										}
										
										if (subAcctHeadCodeCell != null && !subAcctHeadCodeCell.equalsIgnoreCase("null") && !subAcctHeadCodeCell.trim().isEmpty()) {
											subAcctCode=subAccountHead.getStringCellValue().trim();
										}
									}
	             					if(acctHeadValid){
										  List<CommonUtilityBean> lSubAccountList = new ArrayList<>();
										  
											System.out.println("getAccountHeadCode inside consitio");
											System.out.println(objPurchaseInvoiceDetailBean.getAccountHeadCode());						
																	
									 if(objPurchaseInvoiceDetailBean.getAccountHeadCode().equals("10080001")){					                
							                lSubAccountList = commonUtilityService.getSubAccountCodeListTradeDebtors();
							                if(!subAcctCode.equals("")){
							                	String subAccountCodevaue =  getSubaccountvalue(subAcctCode);							            						          
								                if(checkValidSubAcct(lSubAccountList,subAccountCodevaue)){
								                	objPurchaseInvoiceDetailBean.setSubAccountCode(subAccountCodevaue);
								                }else {
													sb.append(" row- " + (rowCnt) + " : " + "Sub Account head is not valid");
													sb.append("<br>");
												}
							                }else {
												sb.append(" row- " + (rowCnt) + " : " + "Sub Account head should not be empty");
												sb.append("<br>");
											}
							            }else if(objPurchaseInvoiceDetailBean.getAccountHeadCode().equals("20010001")
							            		|| objPurchaseInvoiceDetailBean.getAccountHeadCode().equals("10070002")
							            		|| objPurchaseInvoiceDetailBean.getAccountHeadCode().equals("10120001")
							            		|| objPurchaseInvoiceDetailBean.getAccountHeadCode().equals("10070004")
							            		|| objPurchaseInvoiceDetailBean.getAccountHeadCode().equals("10040004")
							            		)
							                 
							            {
							            	lSubAccountList = commonUtilityService.getSubAccountCodeListTradeCreditors();
							            	 if(!subAcctCode.equals("")){
							            		 String subAccountCodevaue =  getSubaccountvalue(subAcctCode);	
									                if(checkValidSubAcct(lSubAccountList,subAccountCodevaue)){
									                	objPurchaseInvoiceDetailBean.setSubAccountCode(subAccountCodevaue);
									                }else {
														sb.append(" row- " + (rowCnt) + " : " + "Sub Account head is not valid");
														sb.append("<br>");
													}
								                }else {
													sb.append(" row- " + (rowCnt) + " : " + "Sub Account head should not be empty");
													sb.append("<br>");
												}
							            }else if(objPurchaseInvoiceDetailBean.getAccountHeadCode().equals("20010004")){
							            	lSubAccountList = commonUtilityService.getJvPartnerAccount();
							            	 if(!subAcctCode.equals("")){
							            		 String subAccountCodevaue =  getSubaccountvalue(subAcctCode);	
									                if(checkValidSubAcct(lSubAccountList,subAccountCodevaue)){
									                	System.out.println("subAcctCode" + subAccountCodevaue);
									                	objPurchaseInvoiceDetailBean.setSubAccountCode(subAccountCodevaue);
									                }else {
														sb.append(" row- " + (rowCnt) + " : " + "Sub Account head is not valid");
														sb.append("<br>");
													}
								                }else {
													sb.append(" row- " + (rowCnt) + " : " + "Sub Account head should not be empty");
													sb.append("<br>");
												}
							            }
							            else if(objPurchaseInvoiceDetailBean.getAccountHeadCode().equals("20010002")){
							            	lSubAccountList = commonUtilityService.getAgentList();
							            	 if(!subAcctCode.equals("")){
							            		 String subAccountCodevaue =  getSubaccountvalue(subAcctCode);	
									                if(checkValidSubAcct(lSubAccountList,subAccountCodevaue)){
									                	objPurchaseInvoiceDetailBean.setSubAccountCode(subAccountCodevaue);
									                }else {
														sb.append(" row- " + (rowCnt) + " : " + "Sub Account head is not valid");
														sb.append("<br>");
													}
								                }else {
													sb.append(" row- " + (rowCnt) + " : " + "Sub Account head should not be empty");
													sb.append("<br>");
												}
							            }
									   
							            
							            else{
							            	System.out.println("subAccountHead+++++++++++++" +subAccountHead);
							            	/*if (subAccountHead != null  && !objPurchaseInvoiceDetailBean.getSubAccountCode().isEmpty())
							            	{
							            		sb.append(" row- " + (rowCnt) + " : " + "For "+objPurchaseInvoiceDetailBean.getAccountHeadCode()+" sub account code"
							            			+ " not allowed." );
							            	sb.append(" row- " + (rowCnt) + " : " + "For "+objPurchaseInvoiceDetailBean.getAccountHeadCode()+" sub account code"
							            			+ " not allowed. Sub account code allowed only for 10080001,20010001,10070002, 10070001" );
											sb.append("<br>");
							            	}*/
							              
							            }
									}
							/*		if (subAccountHead != null) {
										
										String SubAccountHead = subAccountHead.getStringCellValue().trim();
										if (SubAccountHead != null && SubAccountHead != "null" && SubAccountHead != "") {
											objPurchaseInvoiceDetailBean.setSubAccountCode(SubAccountHead);
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Sub Account Head  is not valid");
											sb.append("\n");
										}
									} else {
										objPurchaseInvoiceDetailBean.setSubAccountCode(null);
										sb.append(" row- " + (rowCnt) + " : " + "Sub head should not be empty");
										sb.append("\n");
									}
									*/
									
									Cell currency = row.getCell((short) 6);
									if (currency != null) {
										if (currency.getStringCellValue().trim() != null && currency.getStringCellValue().trim() != "null"
												&& currency.getStringCellValue().trim() != "") {
											objPurchaseInvoiceDetailBean.setCurrency(currency.getStringCellValue().trim());
											
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Currency is not valid");
											sb.append("\n");
										}
									} else {
										sb.append(" row- " + (rowCnt) + " : " + "Currency should not be empty");
										sb.append("\n");
									}
		
									Cell ExchangeRate = row.getCell((short) 7);
									if (ExchangeRate == null) {
										sb.append(" row -" + (rowCnt) + " : ExchangeRate is empty. ");
										sb.append("\n");
		
									} else if (ExchangeRate.getCellType() == 1) {
										sb.append(" row- " + (rowCnt) + " : ExchangeRate should be in number format ");
										sb.append("\n");
		
									} else if (ExchangeRate.getCellType() == 0) {
										objPurchaseInvoiceDetailBean.setExchangeRate(ExchangeRate.getNumericCellValue());										
									}
									
									Cell TCAmount = row.getCell((short) 9);
									if (TCAmount == null) {
										sb.append(" row -" + (rowCnt) + " : TCAmount is empty. ");
										sb.append("\n");
		
									} else if (TCAmount.getCellType() == 1) {
										sb.append(" row- " + (rowCnt) + " : TCAmount should be in number format ");
										sb.append("\n");
		
									} else if (TCAmount.getCellType() == 0) {
										objPurchaseInvoiceDetailBean.setTcAmount(TCAmount.getNumericCellValue());										
									}
		
									Cell BCAmount = row.getCell((short) 10);
									if (BCAmount == null) {
										sb.append(" row -" + (rowCnt) + " : BCAmount is empty. ");
										sb.append("\n");
		
									} else if (BCAmount.getCellType() == 1) {
										sb.append(" row- " + (rowCnt) + " : BCAmount should be in number format ");
										sb.append("\n");
		
									} else {
										objPurchaseInvoiceDetailBean.setBcAmount(BCAmount.getNumericCellValue());
									}
									
									Cell Description = row.getCell((short) 11);
									if (Description != null) {
										if (Description.getStringCellValue().trim() != null && Description.getStringCellValue().trim() != "null"
												&& Description.getStringCellValue().trim() != "") {
											objPurchaseInvoiceDetailBean.setShortDetail(Description.getStringCellValue().trim());
										} else {
											sb.append(" row- " + (rowCnt) + " : " + "Description is not valid");
											sb.append("\n");
										}
									} else {
										sb.append(" row- " + (rowCnt) + " : " + "Description should not be empty");
										sb.append("\n");
									}
									
									Cell Vessel = row.getCell((short) 12);
									if (Vessel != null) {
										
										if(objPurchaseInvoiceDetailBean.getAccountHeadCode()!= null){
						if(objPurchaseInvoiceDetailBean.getAccountHeadCode().startsWith("400") || objPurchaseInvoiceDetailBean.getAccountHeadCode().startsWith("600")){
											String vesselCode = objPurchaseInvoiceDAO.getVesselCode(Vessel.getStringCellValue().trim());
											if (vesselCode == null && vesselCode == "null" && vesselCode == "") {
												sb.append(" row- " + (rowCnt) + " : " + "Vessel should be empty");
												sb.append("\n");
											}else{
												objPurchaseInvoiceDetailBean.setVesselCode(vesselCode);
											}
										}else{
											if(!Vessel.toString().equals("")){
												String vesselCode = objPurchaseInvoiceDAO.getVesselCode(Vessel.getStringCellValue().trim());
												if (vesselCode != null && vesselCode != "null" && vesselCode != "") {
													objPurchaseInvoiceDetailBean.setVesselCode(vesselCode);
												}	
											}
										}
									}
								}
		
									Cell Voyage = row.getCell((short) 13);
									if (Voyage != null) {
										if(objPurchaseInvoiceDetailBean.getAccountHeadCode()!= null){
				
										if(objPurchaseInvoiceDetailBean.getAccountHeadCode().startsWith("400") || objPurchaseInvoiceDetailBean.getAccountHeadCode().startsWith("600")){
											if(Voyage.getStringCellValue().trim() == null && Voyage.getStringCellValue().trim() == "null" && Voyage.getStringCellValue().trim() == ""){
												sb.append(" row- " + (rowCnt) + " : " + "Voayge should be empty");
												sb.append("\n");
											}else
												objPurchaseInvoiceDetailBean.setVoyageCode(Voyage.getStringCellValue().trim());
										}else{
										if (Voyage.getStringCellValue().trim() != null && Voyage.getStringCellValue().trim() != "null"
												&& Voyage.getStringCellValue().trim() != "") {
											objPurchaseInvoiceDetailBean.setVoyageCode(Voyage.getStringCellValue().trim());
										}
										}
									}
									}
									Cell Service = row.getCell((short) 14);
									if (Service != null) {
										if(objPurchaseInvoiceDetailBean.getAccountHeadCode()!= null){

										if(objPurchaseInvoiceDetailBean.getAccountHeadCode().startsWith("400") || objPurchaseInvoiceDetailBean.getAccountHeadCode().startsWith("600")){
											String serviceCode = objPurchaseInvoiceDAO.getSectorCode(Service.getStringCellValue().trim());
											if(serviceCode == null && serviceCode == "null" && serviceCode == ""){
												sb.append(" row- " + (rowCnt) + " : " + "Service should be empty");
												sb.append("\n");
											}else
												objPurchaseInvoiceDetailBean.setSectorCode(serviceCode);
										}else{
											if(!Service.toString().equals("")){
												String serviceCode = objPurchaseInvoiceDAO.getSectorCode(Service.getStringCellValue().trim());
												if (serviceCode != null && serviceCode != "null" && serviceCode != "") {
													objPurchaseInvoiceDetailBean.setSectorCode(serviceCode);
												}
											}
										}
									}
									}
		
									Cell port = row.getCell((short) 15);
									if (port != null) {
										if(!port.toString().equals("")){
											if (port.getStringCellValue().trim() != null && port.getStringCellValue().trim() != "null"
													&& port.getStringCellValue().trim() != "") {
												objPurchaseInvoiceDetailBean.setPortCode(port.getStringCellValue().trim());
											}
										}
									}
									objPurchaseInvoiceDetailBean.setSiNo(iCount);
									bcDtlAmount=bcDtlAmount+objPurchaseInvoiceDetailBean.getBcAmount();
									tcDtlAmount=tcDtlAmount+objPurchaseInvoiceDetailBean.getTcAmount();
									alDetailList.add(objPurchaseInvoiceDetailBean);
									
									iCount++;
								}else if(firstColCrDr.equalsIgnoreCase("END")){ //END - Next Pin
									bcDtlAmount=CommonUtil.roundOffValue(bcDtlAmount, 2).doubleValue();
									tcDtlAmount=CommonUtil.roundOffValue(tcDtlAmount, 2).doubleValue();
									System.out.println("BCAmt:::::::::"+bcDtlAmount+":::::tcamt:::::::;"+tcDtlAmount);
									if(bcDtlAmount==objPurchaseInvoiceListBean.getBcAmount()){
											objPurchaseInvoiceListBean.setPurchaseInvoiceDetail(alDetailList);
											ArrayList<PurchaseInvDueDateBean> purInvDueDateDtls = new ArrayList<>();
											objPurchaseInvoiceListBean.setPurInvDueDateDtls(purInvDueDateDtls);
											alPurchaseInvoice.add(objPurchaseInvoiceListBean);
											iCount=1;
											alDetailList = new ArrayList<>();
											bcDtlAmount=0.0;
											tcDtlAmount=0.0;
									}else{
										sb.append(" row- " + (rowCnt) + " : Amount Should Be Same ");
										sb.append("\n");
										iCount=0;
									}
								}
								
							}												
						}
					
				}
			}
			if (sb.toString().isEmpty()) {
				for (PurchaseInvoiceListBean objPurchaseInvoiceListBeanTemp : alPurchaseInvoice) {
					System.out.println(objPurchaseInvoiceListBeanTemp.getPartyInvoiceDate());
					objPurchaseInvoiceDAO.addPurchaseInvoice(objPurchaseInvoiceListBeanTemp);
				}
				sMessage = sb.toString();
				return sMessage;
			} else {
				sMessage = sb.toString();
				return sMessage;
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return sMessage;
	}

	
	private String getSubaccountvalue(String subAcctCode) {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getvalue(subAcctCode);
	}

	@Override
	public PurchaseInvoiceResultBean getBulkPurchaseInvoiceForView(String fromPurInvoiceNo, String toPurInvoiceNo) {
		return objPurchaseInvoiceDAO.getBulkPurchaseInvoiceForView(fromPurInvoiceNo,toPurInvoiceNo);
	}

	@Override
	public String reversePIN(PurchaseInvoiceListBean invoiceBean) throws ParseException {
		return objPurchaseInvoiceDAO.reversePIN(invoiceBean);
	}

	@Override
	public PurchaseInvoiceListBean getPurchaseInvoiceDetailDraft(String sPurchaseInvoiceNo) {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getPurchaseInvoiceDetailDraft(sPurchaseInvoiceNo);
	}
	public boolean checkValidSubAcct( List<CommonUtilityBean> lSubAccountList,String subAcctCode ){
		boolean isValid=false;
		 for(CommonUtilityBean obj : lSubAccountList){
		        if(obj.getId() != null && obj.getId().contains(subAcctCode)){
		        	return isValid=true;
		        }
		    }
		 return isValid;
	}
	
	@Override
	public List<PurchaseInvoiceListBean> getListByDate(PurchaseInvoiceListBean invoiceBean) throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getListByDate(invoiceBean);
	}

	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvHdrListAll(String formCode, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getPurchaseInvHdrListAll(formCode, userId);
	}

	@Override
	public List<PurchaseInvoiceListBean> getVoucherCode(String quotation) {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getVoucherCode(quotation);
	}
	
	@Override
	public String checkPINExist(PurchaseInvoiceListBean bean) {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.checkPINExist(bean);
	}
//	@Override
//	public String checkPINExist(String purchaseinvoiceNo) {
//		// TODO Auto-generated method stub
//		return objPurchaseInvoiceDAO.checkPINExist(purchaseinvoiceNo);
//	}
//	@Override
//	public String checkPendPINExist(PurchaseInvoiceListBean bean) {
//		// TODO Auto-generated method stub
//		return objPurchaseInvoiceDAO.checkPendPINExist(bean);
//	}
	@Override
	public PurchaseInvoiceResultBean getVatTax(String accountCode, String supplierCode, String company) throws CustomException {
		return objPurchaseInvoiceDAO.getVatTax(accountCode,supplierCode,company);
	}
	
	
	@Override
	public PurchaseInvoiceResultBean getaccounttype(String accountType) throws CustomException {
		return objPurchaseInvoiceDAO.getaccounttype(accountType);
	}
	
	
	@Override
	public List<PurchaseInvoiceListBean> DashBoardListCh() throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.DashBoardListCh();
	}
	
	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvoiceAccountListDrpDwnBR() throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getPurchaseInvoiceAccountListDrpDwnBR();
	}
	
	@Override
	public PurchaseInvoiceListBean deleteLastPurchaseInvoice(String invoiceNo) throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.deleteLastPurchaseInvoice(invoiceNo);
	}

	@Override
	public List<PurchaseInvoiceListBean> getPurchaseInvoiceHeaderPendingList(int limit, int offset, String formCode, String userId, String companyCode) {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getPurchaseInoviceHeaderPendingList(limit, offset, formCode, userId, companyCode);
	}
	@Override
	public boolean approveCreditNoteData(String creditnoteCode, String userId) {
		return objPurchaseInvoiceDAO.approveCreditNoteData(creditnoteCode, userId);
	}

	@Transactional
	@Override
	public PurchaseInvoiceResultBean addPurchaseInvoiceMain(String purchaseInvoiceNo, String userId,String approveDate) throws CustomException, ParseException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.addPurchaseInvoiceMain(purchaseInvoiceNo,userId, approveDate);
	}

	@Override
	public String checkPendPINExist(PurchaseInvoiceListBean bean) {
		// TODO Auto-generated method stub
		return null;
	}
	
	@Transactional
	@Override
	public PurchaseInvoiceResultBean fileUploadCheck(String purchaseDraftNo) throws Exception {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.fileUploadCheck(purchaseDraftNo);
	}

	@Override
	public boolean deleteFile(PurchaseInvoiceListBean objPurchaseInvoiceBean) {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.deleteFile(objPurchaseInvoiceBean);
	}

	@Override
	public List<PurchaseInvoiceListBean> getAccountListMda() throws CustomException {
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.getAccountListMda();
	}

	@Override
	public PurchaseInvoiceResultBean addRecurringPIN(PurchaseInvoiceListBean objPurchaseInvoiceBean, String userId){
		// TODO Auto-generated method stub
		return objPurchaseInvoiceDAO.addRecurringPIN(objPurchaseInvoiceBean, userId);
	}

	@Override
	public List<java.util.Map<String, Object>> getPurchaseInvoiceExportData(String fromDate, String toDate) {
		return objPurchaseInvoiceDAO.getPurchaseInvoiceExportData(fromDate, toDate);
	}
}
