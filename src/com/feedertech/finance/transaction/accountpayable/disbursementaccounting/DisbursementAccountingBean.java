package com.feedertech.finance.transaction.accountpayable.disbursementaccounting;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.operations.loading.loadingsummary.LoadingSummaryBean;


@AuditLoggableType(tableName = "disbursement_accounting_hdr", formCode = "F0170")

public class DisbursementAccountingBean {
	private String disbursemnetCode;
	private String disdisbursemnetDate;
	private String disdisbursemnetDate1;
	private String supplierName;
	private String supplierCode;
	private String id;
	private String text;
	private String vesselName;
	private String vesselCode;
	private String voyageNo;
	private String portName;
	private String portCode;
	private int portSequence;
	private String agentName;
	private String slotAccName;
	private String slotAccCode;
	private String partyInvoiceNo;
	private String partyInvoiceDate;
	private String purchaseNo;
	private String dueDate;
	private String currencyCode;
	private String currencyName;
	private double exchangeRate;
	private double amountLocal;
	private double amountUsd;
	private double gst;
	private double gstlocal;
	private double gstActual;
	private double gstlocalActual;
	private String description;
	private String arrivalDate;
	private String sailedDate;
	private double grt;
	private double nrt;
	private String status;
	private String createdBy;
	private String submittedBy;
	private String disbursementMode;
	// private ArrayList credittables;
	private ArrayList credittables1;
	private ArrayList credittables2;
	private ArrayList credittables3;
	private ArrayList credittables4;
	private ArrayList credittables5;
	private List<LoadingSummaryBean> containerList;
	private double totalLocalAmount;
	private double totalUsdAmount;
	private double totalLocalAmount1;
	private double totalUsdAmount1;
	private double totalLocalAmount2;
	private double totalUsdAmount2;
	private double totalLocalAmount3;
	private double totalUsdAmount3;
	private double totalLocalAmount4;
	private double totalUsdAmount4;
	private double totalLocalAmount5;
	private double totalUsdAmount5;
	private List<DisbursementAccountingDetailBean> credittables;
	private List<DisbursementAccountingDetailBean> operationtables;
	
	private List<DisbursementAccountingDetailBean> postponedcredittables;
	private List<DisbursementAccountingDetailBean> postponedoperationtables;
	
 
	private List<Integer> delDtlIds;
	private String companyCode;
	private String sector;
	private String companyName;
	private String monthOfYear;
	private int month;
	private int year;
	private int outBoundLaden;
	private int outBoundEmpty;
	private int inBoundLaden;
	private int inBoundEmpty;
	private String accountHeadCode;
	private String message;
	private int outBoundLaden40;
	private int outBoundEmpty40;
	private int inBoundLaden40 ;
	private int inBoundEmpty40;
	private double estimateAmt;
	private List<SelectivityBean> invoiceList;
	private boolean indiaPort;
	private List<DisbursementAccountingFileBean> files;
	private List<String> files1;

	private String filename;
	private String filepath;

	public MultipartFile file;
	
	private String submit;
	
	private String  dtlstatus;
	
	private boolean disDupKey;
	private String invNo;
	
	private double totalActualTCAmount;
	private double totalActualBCAmount;

	private double totalTCAmount;
	private double totalBCAmount;
	private boolean editFlag;	

	private String  debitNoteNumber;
	private String submitDate;
	
	private String mon;
	private String yr;
	private String shortName;
	private boolean postponed;
	
	private double indTaxTCAmt;
	private double indTaxBCAmt;
	
	private boolean postpone;
	
	
	
	
	
	
	
	
	
	

	public boolean isPostpone() {
		return postpone;
	}

	public void setPostpone(boolean postpone) {
		this.postpone = postpone;
	}

	public double getIndTaxTCAmt() {
		return indTaxTCAmt;
	}

	public void setIndTaxTCAmt(double indTaxTCAmt) {
		this.indTaxTCAmt = indTaxTCAmt;
	}

	public double getIndTaxBCAmt() {
		return indTaxBCAmt;
	}

	public void setIndTaxBCAmt(double indTaxBCAmt) {
		this.indTaxBCAmt = indTaxBCAmt;
	}

	public List<DisbursementAccountingDetailBean> getPostponedcredittables() {
		return postponedcredittables;
	}

	public void setPostponedcredittables(List<DisbursementAccountingDetailBean> postponedcredittables) {
		this.postponedcredittables = postponedcredittables;
	}

	public List<DisbursementAccountingDetailBean> getPostponedoperationtables() {
		return postponedoperationtables;
	}

	public void setPostponedoperationtables(List<DisbursementAccountingDetailBean> postponedoperationtables) {
		this.postponedoperationtables = postponedoperationtables;
	}

	public boolean isPostponed() {
		return postponed;
	}

	public void setPostponed(boolean postponed) {
		this.postponed = postponed;
	}

	public String getShortName() {
		return shortName;
	}

	public void setShortName(String shortName) {
		this.shortName = shortName;
	}

	public String getMon() {
		return mon;
	}

	public void setMon(String mon) {
		this.mon = mon;
	}

	public String getYr() {
		return yr;
	}

	public void setYr(String yr) {
		this.yr = yr;
	}

	public String getSubmitDate() {
		return submitDate;
	}

	public void setSubmitDate(String submitDate) {
		this.submitDate = submitDate;
	}

	public String getDebitNoteNumber() {
		return debitNoteNumber;
	}

	public void setDebitNoteNumber(String debitNoteNumber) {
		this.debitNoteNumber = debitNoteNumber;
	}

	public boolean isEditFlag() {
		return editFlag;
	}

	public void setEditFlag(boolean editFlag) {
		this.editFlag = editFlag;
	}

	public double getTotalTCAmount() {
		return totalTCAmount;
	}

	public void setTotalTCAmount(double totalTCAmount) {
		this.totalTCAmount = totalTCAmount;
	}

	public double getTotalBCAmount() {
		return totalBCAmount;
	}

	public void setTotalBCAmount(double totalBCAmount) {
		this.totalBCAmount = totalBCAmount;
	}

	public double getTotalActualBCAmount() {
		return totalActualBCAmount;
	}

	public void setTotalActualBCAmount(double totalActualBCAmount) {
		this.totalActualBCAmount = totalActualBCAmount;
	}

	public double getTotalActualTCAmount() {
		return totalActualTCAmount;
	}

	public void setTotalActualTCAmount(double totalActualTCAmount) {
		this.totalActualTCAmount = totalActualTCAmount;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getInvNo() {
		return invNo;
	}

	public void setInvNo(String invNo) {
		this.invNo = invNo;
	}

	public String getDtlstatus() {
		return dtlstatus;
	}

	public void setDtlstatus(String dtlstatus) {
		this.dtlstatus = dtlstatus;
	}

	public boolean isDisDupKey() {
		return disDupKey;
	}

	public void setDisDupKey(boolean disDupKey) {
		this.disDupKey = disDupKey;
	}

	private List<SelectivityBean> invoicedftList;
	
	
	public List<SelectivityBean> getInvoicedftList() {
		return invoicedftList;
	}

	public void setInvoicedftList(List<SelectivityBean> invoicedftList) {
		this.invoicedftList = invoicedftList;
	}
	
	

	public String getDisbursemnetCode() {
		return disbursemnetCode;
	}

	public void setDisbursemnetCode(String disbursemnetCode) {
		this.disbursemnetCode = disbursemnetCode;
	}

	@AuditLoggable(fieldName = "disbursement_date", displayName = "Disbursement Date")
	public String getDisdisbursemnetDate() {
		return disdisbursemnetDate;
	}

	public void setDisdisbursemnetDate(String disdisbursemnetDate) {
		this.disdisbursemnetDate = disdisbursemnetDate;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	@AuditLoggable(fieldName = "vessel_code", displayName = "Vessel")
	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	@AuditLoggable(fieldName = "voyage_id", displayName = "Voyage")
	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public String getPortName() {
		return portName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}

	@AuditLoggable(fieldName = "port_id", displayName = "Port")
	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getSlotAccName() {
		return slotAccName;
	}

	public void setSlotAccName(String slotAccName) {
		this.slotAccName = slotAccName;
	}

	@AuditLoggable(fieldName = "agent_code", displayName = "Slot A/C")
	public String getSlotAccCode() {
		return slotAccCode;
	}

	public void setSlotAccCode(String slotAccCode) {
		this.slotAccCode = slotAccCode;
	}

	public String getPartyInvoiceNo() {
		return partyInvoiceNo;
	}

	public void setPartyInvoiceNo(String partyInvoiceNo) {
		this.partyInvoiceNo = partyInvoiceNo;
	}

	public String getPartyInvoiceDate() {
		return partyInvoiceDate;
	}

	public void setPartyInvoiceDate(String partyInvoiceDate) {
		this.partyInvoiceDate = partyInvoiceDate;
	}

	public String getPurchaseNo() {
		return purchaseNo;
	}

	public void setPurchaseNo(String purchaseNo) {
		this.purchaseNo = purchaseNo;
	}

	public String getDueDate() {
		return dueDate;
	}

	public void setDueDate(String dueDate) {
		this.dueDate = dueDate;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public String getCurrencyName() {
		return currencyName;
	}

	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}

	@AuditLoggable(fieldName = "exchange_rate", displayName = "Exchange Rate")
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public double getAmountLocal() {
		return amountLocal;
	}

	public void setAmountLocal(double amountLocal) {
		this.amountLocal = amountLocal;
	}

	public double getAmountUsd() {
		return amountUsd;
	}

	public void setAmountUsd(double amountUsd) {
		this.amountUsd = amountUsd;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@AuditLoggable(fieldName = "vessel_arrival_date", displayName = "Arrival Date")
	public String getArrivalDate() {
		return arrivalDate;
	}

	public void setArrivalDate(String arrivalDate) {
		this.arrivalDate = arrivalDate;
	}

	@AuditLoggable(fieldName = "vessel_departure_date", displayName = "Soiled Date")
	public String getSailedDate() {
		return sailedDate;
	}

	public void setSailedDate(String sailedDate) {
		this.sailedDate = sailedDate;
	}

	@AuditLoggable(fieldName = "grt", displayName = "GRT")
	public double getGrt() {
		return grt;
	}

	public void setGrt(double grt) {
		this.grt = grt;
	}

	@AuditLoggable(fieldName = "nrt", displayName = "NRT")
	public double getNrt() {
		return nrt;
	}

	public void setNrt(double nrt) {
		this.nrt = nrt;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@AuditLoggable(fieldName = "supplier_code", displayName = "Agent")
	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getDisbursementMode() {
		return disbursementMode;
	}

	public void setDisbursementMode(String disbursementMode) {
		this.disbursementMode = disbursementMode;
	}

	public ArrayList getCredittables1() {
		return credittables1;
	}

	public void setCredittables1(ArrayList credittables1) {
		this.credittables1 = credittables1;
	}

	public ArrayList getCredittables2() {
		return credittables2;
	}

	public void setCredittables2(ArrayList credittables2) {
		this.credittables2 = credittables2;
	}

	public ArrayList getCredittables3() {
		return credittables3;
	}

	public void setCredittables3(ArrayList credittables3) {
		this.credittables3 = credittables3;
	}

	public ArrayList getCredittables4() {
		return credittables4;
	}

	public void setCredittables4(ArrayList credittables4) {
		this.credittables4 = credittables4;
	}

	public ArrayList getCredittables5() {
		return credittables5;
	}

	public void setCredittables5(ArrayList credittables5) {
		this.credittables5 = credittables5;
	}

	
	
	public List<LoadingSummaryBean> getContainerList() {
		return containerList;
	}

	public void setContainerList(List<LoadingSummaryBean> containerList) {
		this.containerList = containerList;
	}

	public double getTotalLocalAmount() {
		return totalLocalAmount;
	}

	public void setTotalLocalAmount(double totalLocalAmount) {
		this.totalLocalAmount = totalLocalAmount;
	}

	public double getTotalUsdAmount() {
		return totalUsdAmount;
	}

	public void setTotalUsdAmount(double totalUsdAmount) {
		this.totalUsdAmount = totalUsdAmount;
	}

	public double getTotalLocalAmount1() {
		return totalLocalAmount1;
	}

	public void setTotalLocalAmount1(double totalLocalAmount1) {
		this.totalLocalAmount1 = totalLocalAmount1;
	}

	public double getTotalUsdAmount1() {
		return totalUsdAmount1;
	}

	public void setTotalUsdAmount1(double totalUsdAmount1) {
		this.totalUsdAmount1 = totalUsdAmount1;
	}

	public double getTotalLocalAmount2() {
		return totalLocalAmount2;
	}

	public void setTotalLocalAmount2(double totalLocalAmount2) {
		this.totalLocalAmount2 = totalLocalAmount2;
	}

	public double getTotalUsdAmount2() {
		return totalUsdAmount2;
	}

	public void setTotalUsdAmount2(double totalUsdAmount2) {
		this.totalUsdAmount2 = totalUsdAmount2;
	}

	public double getTotalLocalAmount3() {
		return totalLocalAmount3;
	}

	public void setTotalLocalAmount3(double totalLocalAmount3) {
		this.totalLocalAmount3 = totalLocalAmount3;
	}

	public double getTotalUsdAmount3() {
		return totalUsdAmount3;
	}

	public void setTotalUsdAmount3(double totalUsdAmount3) {
		this.totalUsdAmount3 = totalUsdAmount3;
	}

	public double getTotalLocalAmount4() {
		return totalLocalAmount4;
	}

	public void setTotalLocalAmount4(double totalLocalAmount4) {
		this.totalLocalAmount4 = totalLocalAmount4;
	}

	public double getTotalUsdAmount4() {
		return totalUsdAmount4;
	}

	public void setTotalUsdAmount4(double totalUsdAmount4) {
		this.totalUsdAmount4 = totalUsdAmount4;
	}

	public double getTotalLocalAmount5() {
		return totalLocalAmount5;
	}

	public void setTotalLocalAmount5(double totalLocalAmount5) {
		this.totalLocalAmount5 = totalLocalAmount5;
	}

	public double getTotalUsdAmount5() {
		return totalUsdAmount5;
	}

	public void setTotalUsdAmount5(double totalUsdAmount5) {
		this.totalUsdAmount5 = totalUsdAmount5;
	}

	public int getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(int portSequence) {
		this.portSequence = portSequence;
	}

	public List<DisbursementAccountingDetailBean> getCredittables() {
		return credittables;
	}

	public void setCredittables(List<DisbursementAccountingDetailBean> credittables) {
		this.credittables = credittables;
	}

	public List<Integer> getDelDtlIds() {
		return delDtlIds;
	}

	public void setDelDtlIds(List<Integer> delDtlIds) {
		this.delDtlIds = delDtlIds;
	}

	@AuditLoggable(fieldName = "company_code", displayName = "Company")
	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	
	public String getMonthOfYear() {
		return monthOfYear;
	}

	public void setMonthOfYear(String monthOfYear) {
		this.monthOfYear = monthOfYear;
	}

	public int getMonth() {
		return month;
	}

	public void setMonth(int month) {
		this.month = month;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}

	public int getOutBoundLaden() {
		return outBoundLaden;
	}

	public void setOutBoundLaden(int outBoundLaden) {
		this.outBoundLaden = outBoundLaden;
	}

	public int getOutBoundEmpty() {
		return outBoundEmpty;
	}

	public void setOutBoundEmpty(int outBoundEmpty) {
		this.outBoundEmpty = outBoundEmpty;
	}

	public int getInBoundLaden() {
		return inBoundLaden;
	}

	public void setInBoundLaden(int inBoundLaden) {
		this.inBoundLaden = inBoundLaden;
	}

	public int getInBoundEmpty() {
		return inBoundEmpty;
	}

	public void setInBoundEmpty(int inBoundEmpty) {
		this.inBoundEmpty = inBoundEmpty;
	}

	public int getOutBoundLaden40() {
		return outBoundLaden40;
	}

	public void setOutBoundLaden40(int outBoundLaden40) {
		this.outBoundLaden40 = outBoundLaden40;
	}

	public int getOutBoundEmpty40() {
		return outBoundEmpty40;
	}

	public void setOutBoundEmpty40(int outBoundEmpty40) {
		this.outBoundEmpty40 = outBoundEmpty40;
	}

	public int getInBoundLaden40() {
		return inBoundLaden40;
	}

	public void setInBoundLaden40(int inBoundLaden40) {
		this.inBoundLaden40 = inBoundLaden40;
	}

	public int getInBoundEmpty40() {
		return inBoundEmpty40;
	}

	public void setInBoundEmpty40(int inBoundEmpty40) {
		this.inBoundEmpty40 = inBoundEmpty40;
	}

	public double getEstimateAmt() {
		return estimateAmt;
	}

	public void setEstimateAmt(double estimateAmt) {
		this.estimateAmt = estimateAmt;
	}

	public List<SelectivityBean> getInvoiceList() {
		return invoiceList;
	}

	public void setInvoiceList(List<SelectivityBean> invoiceList) {
		this.invoiceList = invoiceList;
	}

	public boolean isIndiaPort() {
		return indiaPort;
	}

	public void setIndiaPort(boolean indiaPort) {
		this.indiaPort = indiaPort;
	}

	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	public List getFiles() {
		return files;
	}

	public void setFiles(List files) {
		this.files = files;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getSubmittedBy() {
		return submittedBy;
	}

	public void setSubmittedBy(String submittedBy) {
		this.submittedBy = submittedBy;
	}

	public String getSubmit() {
		return submit;
	}

	public void setSubmit(String submit) {
		this.submit = submit;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getFilepath() {
		return filepath;
	}

	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}

	public List<String> getFiles1() {
		return files1;
	}

	public void setFiles1(List<String> files1) {
		this.files1 = files1;
	}

	public List<DisbursementAccountingDetailBean> getOperationtables() {
		return operationtables;
	}

	public void setOperationtables(List<DisbursementAccountingDetailBean> operationtables) {
		this.operationtables = operationtables;
	}

	public double getGst() {
		return gst;
	}

	public void setGst(double gst) {
		this.gst = gst;
	}

	public double getGstlocal() {
		return gstlocal;
	}

	public void setGstlocal(double gstlocal) {
		this.gstlocal = gstlocal;
	}

	public double getGstActual() {
		return gstActual;
	}

	public void setGstActual(double gstActual) {
		this.gstActual = gstActual;
	}

	public double getGstlocalActual() {
		return gstlocalActual;
	}

	public void setGstlocalActual(double gstlocalActual) {
		this.gstlocalActual = gstlocalActual;
	}

	public MultipartFile getFile() {
		return file;
	}

	public void setFile(MultipartFile file) {
		this.file = file;
	}

	public String getDisdisbursemnetDate1() {
		return disdisbursemnetDate1;
	}

	public void setDisdisbursemnetDate1(String disdisbursemnetDate1) {
		this.disdisbursemnetDate1 = disdisbursemnetDate1;
	}

	

	private String rotationNo;
	private String fromPort;
	private String toPort;
	private String ETA;
	private String ETB;
	private String ETD;





	public String getRotationNo() {
		return rotationNo;
	}

	public void setRotationNo(String rotationNo) {
		this.rotationNo = rotationNo;
	}

	public String getFromPort() {
		return fromPort;
	}

	public void setFromPort(String fromPort) {
		this.fromPort = fromPort;
	}

	public String getToPort() {
		return toPort;
	}

	public void setToPort(String toPort) {
		this.toPort = toPort;
	}

	public String getETA() {
		return ETA;
	}

	public void setETA(String eTA) {
		ETA = eTA;
	}

	public String getETB() {
		return ETB;
	}

	public void setETB(String eTB) {
		ETB = eTB;
	}

	public String getETD() {
		return ETD;
	}

	public void setETD(String eTD) {
		ETD = eTD;
	}
	
	private String jobType;





	public String getJobType() {
		return jobType;
	}

	public void setJobType(String jobType) {
		this.jobType = jobType;
	}
	
	private String userId;

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	private String etaDate;
 
	public String getEtaDate() {
		return etaDate;
	}

	public void setEtaDate(String etaDate) {
		this.etaDate = etaDate;
	}
	
	private String daCharges;
	
	public String getDaCharges() {
		return daCharges;
	}

	public void setDaCharges(String daCharges) {
		this.daCharges = daCharges;
	}
	
	private String multipostpone_flag;

	public String getMultipostpone_flag() {
		return multipostpone_flag;
	}

	public void setMultipostpone_flag(String multipostpone_flag) {
		this.multipostpone_flag = multipostpone_flag;
	}
	
	private String invoiceNo;
	
	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	

}