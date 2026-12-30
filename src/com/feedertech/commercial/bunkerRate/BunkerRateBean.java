package com.feedertech.commercial.bunkerRate;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

@AuditLoggableType(tableName = "bunker_quotation", formCode = "F0127")
public class BunkerRateBean {
 
	private String fuelQty;
	private String gasQty;
	private String fuelRate;
	private String gasRate;
	private String miscellaneousQty;
	public String quotationId;

	public String supplierName;

	public String bunkerRequestNo;

	public String fueloil;

	public String gasoil;

	public String miscellaneous;

	public String remarks;

	public String qdate;
	
	public String quotationDate;

	private String bargingFee;

	private String fobarging;

	private String gobarging;

	private String totalbarging;

	private String fo_radio;

	private String go_radio;

	private String vendorCode;

	private String vendorCurrCode;

	private String vendorExgRate;

	private String attachment;

	private boolean fuelType;

	private boolean gasType;
	
	private boolean success;

	private String pol;

	private String surveyor;

	private String supplyDate;

	private String supplyToDate;

	private String combineNo;

	private String approvedBy;

	private String approveStatus;
	private String confirmApproveStatus;

	private String companyLocation;
	private String companyCode;

	private String portName;
	private String vesselCode;
	private String vesselName;
	private String voyage;
	private String surveyorName;
	private String vendorName;
	private String bunkerConfirmRefNo;
	private String bunkerTypeName;
	private Double bunkerTypeRate;
	private double foBtRate;
	private double goBtRate;

	private String grade;
	private double quantity;
	private String bunkerTypeId;
	private double total;
	private double totalbunkeramount;

	private String bunkerApprovedDate;
	private String vendorEmail;
	private String vendorContPerson;
	private String totalRate;
	private String grandTotal;
	private String companyaddr;
	private String companyfaxno;
	private String companyphno;
	private String companymail;
	

	private String id;
	private String text;
	private List<BunkerRateBean> bunkerConfirmList;
	private List<BunkerRateBean> bunkerRateList;
	private List<BunkerRateBean> subList;
	private boolean subListStatus;
	private int rowNo;
	

	private boolean multiQuote;
	public String supplierNameQ1;
	public String supplierNameQ2;
	public String supplierNameQ3;
	public String supplierNameQ4;
	public String fueloilQ1;
	public String fueloilQ2;
	public String fueloilQ3; 
	public String fueloilQ4; 
	public String gasoilQ1; 
	public String gasoilQ2; 
	public String gasoilQ3; 
	public String gasoilQ4;
	public String fuelOilVlsQ1; 
	public String fuelOilVlsQ2; 
	public String fuelOilVlsQ3; 
	public String fuelOilVlsQ4; 
	public String lsMgoQ1;
	public String lsMgoQ2;
	public String lsMgoQ3;
	public String lsMgoQ4;
	public String fuelOilUlsQ1; 
	public String fuelOilUlsQ2; 
	public String fuelOilUlsQ3; 
	public String fuelOilUlsQ4; 
	public String miscellaneousQ1;
	public String miscellaneousQ2;
	public String miscellaneousQ3;
	public String miscellaneousQ4;
	public String bargingFeeQ1;
	public String bargingFeeQ2;
	public String bargingFeeQ3;
	public String bargingFeeQ4;
	public String fobargingQ1;
	public String fobargingQ2;
	public String fobargingQ3;
	public String fobargingQ4;
	public String fo_radioQ1;
	public String fo_radioQ2;
	public String fo_radioQ3;
	public String fo_radioQ4;
	public String gobargingQ1;
	public String gobargingQ2;
	public String gobargingQ3;
	public String gobargingQ4;
	public String go_radioQ1;
	public String go_radioQ2;
	public String go_radioQ3;
	public String go_radioQ4;
	public String remarksQ1;
	public String remarksQ2;
	public String remarksQ3;
	public String remarksQ4;
	public String fuelOilHsQ1;
	public String fuelOilHsQ2;
	public String fuelOilHsQ3;
	public String fuelOilHsQ4;
	private String vendorExgRateQ1;
	private String vendorExgRateQ2;
	private String vendorExgRateQ3;
	private String vendorExgRateQ4;
	private String discount;
	private String discountamount;
	private String taxamount;
	private String totalamount;
	private String grandtotalamount;
	private String attachment1;
	private List<BunkerRateBean> files;
	
	private List<BunkerRateBean> quotesfiles;



	public List<BunkerRateBean> getQuotesfiles() {
		return quotesfiles;
	}
	public void setQuotesfiles(List<BunkerRateBean> quotesfiles) {
		this.quotesfiles = quotesfiles;
	}

	private String filename;
	private String filepath;
	private String quotation;

	public String getQuotation() {
		return quotation;
	}
	public void setQuotation(String quotation) {
		this.quotation = quotation;
	}
	public String getFilepath() {
		return filepath;
	}
	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public List<BunkerRateBean> getFiles() {
		return files;
	}

	public void setFiles(List<BunkerRateBean> files) {
		this.files = files;
	}

	public String getDiscount() {
		return discount;
	}

	public void setDiscount(String discount) {
		this.discount = discount;
	}

	public String getDiscountamount() {
		return discountamount;
	}

	public void setDiscountamount(String discountamount) {
		this.discountamount = discountamount;
	}

	public String getTaxamount() {
		return taxamount;
	}

	public void setTaxamount(String taxamount) {
		this.taxamount = taxamount;
	}

	public String getTotalamount() {
		return totalamount;
	}

	public void setTotalamount(String totalamount) {
		this.totalamount = totalamount;
	}

	public String getAttachment1() {
		return attachment1;
	}

	public void setAttachment1(String attachment1) {
		this.attachment1 = attachment1;
	}

	private double fueloilReq;
	private double gasoilReq;
	private double lsMgoReq;
	private double fuelOilVlsReq;
	private double fuelOilUlsReq;
	
	private String bunkerSurveyCode;
	
	private List<BunkerRateBean> quotes;

	public List<BunkerRateBean> getQuotes() {
	    return quotes;
	}

	public void setQuotes(List<BunkerRateBean> quotes) {
	    this.quotes = quotes;
	}
	
	public String getFuelOilUlsQ1() {
		return fuelOilUlsQ1;
	}

	public void setFuelOilUlsQ1(String fuelOilUlsQ1) {
		this.fuelOilUlsQ1 = fuelOilUlsQ1;
	}

	public String getFuelOilUlsQ2() {
		return fuelOilUlsQ2;
	}

	public void setFuelOilUlsQ2(String fuelOilUlsQ2) {
		this.fuelOilUlsQ2 = fuelOilUlsQ2;
	}

	public String getFuelOilUlsQ3() {
		return fuelOilUlsQ3;
	}

	public void setFuelOilUlsQ3(String fuelOilUlsQ3) {
		this.fuelOilUlsQ3 = fuelOilUlsQ3;
	}

	public String getFuelOilUlsQ4() {
		return fuelOilUlsQ4;
	}

	public void setFuelOilUlsQ4(String fuelOilUlsQ4) {
		this.fuelOilUlsQ4 = fuelOilUlsQ4;
	}

	public String getFuelOilUls() {
		return fuelOilUls;
	}

	public void setFuelOilUls(String fuelOilUls) {
		this.fuelOilUls = fuelOilUls;
	}

	public double getFuelOilUlsReq() {
		return fuelOilUlsReq;
	}

	public void setFuelOilUlsReq(double fuelOilUlsReq) {
		this.fuelOilUlsReq = fuelOilUlsReq;
	}

	public String getBunkerSurveyCode() {
		return bunkerSurveyCode;
	}

	public void setBunkerSurveyCode(String bunkerSurveyCode) {
		this.bunkerSurveyCode = bunkerSurveyCode;
	}

	public String getBargingFee() {
		return bargingFee;
	}

	public void setBargingFee(String bargingFee) {
		this.bargingFee = bargingFee;
	}

	public String getBargingFeeQ1() {
		return bargingFeeQ1;
	}

	public void setBargingFeeQ1(String bargingFeeQ1) {
		this.bargingFeeQ1 = bargingFeeQ1;
	}

	public String getBargingFeeQ2() {
		return bargingFeeQ2;
	}

	public void setBargingFeeQ2(String bargingFeeQ2) {
		this.bargingFeeQ2 = bargingFeeQ2;
	}

	public String getBargingFeeQ3() {
		return bargingFeeQ3;
	}

	public void setBargingFeeQ3(String bargingFeeQ3) {
		this.bargingFeeQ3 = bargingFeeQ3;
	}

	public String getBargingFeeQ4() {
		return bargingFeeQ4;
	}

	public void setBargingFeeQ4(String bargingFeeQ4) {
		this.bargingFeeQ4 = bargingFeeQ4;
	}

	public double getFueloilReq() {
		return fueloilReq;
	}

	public void setFueloilReq(double fueloilReq) {
		this.fueloilReq = fueloilReq;
	}

	public double getGasoilReq() {
		return gasoilReq;
	}

	public void setGasoilReq(double gasoilReq) {
		this.gasoilReq = gasoilReq;
	}

	public double getLsMgoReq() {
		return lsMgoReq;
	}

	public void setLsMgoReq(double lsMgoReq) {
		this.lsMgoReq = lsMgoReq;
	}

	public double getFuelOilVlsReq() {
		return fuelOilVlsReq;
	}

	public void setFuelOilVlsReq(double fuelOilVlsReq) {
		this.fuelOilVlsReq = fuelOilVlsReq;
	}

	public String getSupplierNameQ4() {
		return supplierNameQ4;
	}

	public void setSupplierNameQ4(String supplierNameQ4) {
		this.supplierNameQ4 = supplierNameQ4;
	}

	public String getFueloilQ4() {
		return fueloilQ4;
	}

	public void setFueloilQ4(String fueloilQ4) {
		this.fueloilQ4 = fueloilQ4;
	}

	public String getGasoilQ4() {
		return gasoilQ4;
	}

	public void setGasoilQ4(String gasoilQ4) {
		this.gasoilQ4 = gasoilQ4;
	}

	public String getFuelOilVlsQ4() {
		return fuelOilVlsQ4;
	}

	public void setFuelOilVlsQ4(String fuelOilVlsQ4) {
		this.fuelOilVlsQ4 = fuelOilVlsQ4;
	}

	public String getLsMgoQ4() {
		return lsMgoQ4;
	}

	public void setLsMgoQ4(String lsMgoQ4) {
		this.lsMgoQ4 = lsMgoQ4;
	}

	public String getMiscellaneousQ4() {
		return miscellaneousQ4;
	}

	public void setMiscellaneousQ4(String miscellaneousQ4) {
		this.miscellaneousQ4 = miscellaneousQ4;
	}

	public String getFobargingQ4() {
		return fobargingQ4;
	}

	public void setFobargingQ4(String fobargingQ4) {
		this.fobargingQ4 = fobargingQ4;
	}

	public String getFo_radioQ4() {
		return fo_radioQ4;
	}

	public void setFo_radioQ4(String fo_radioQ4) {
		this.fo_radioQ4 = fo_radioQ4;
	}

	public String getGobargingQ4() {
		return gobargingQ4;
	}

	public void setGobargingQ4(String gobargingQ4) {
		this.gobargingQ4 = gobargingQ4;
	}

	public String getGo_radioQ4() {
		return go_radioQ4;
	}

	public void setGo_radioQ4(String go_radioQ4) {
		this.go_radioQ4 = go_radioQ4;
	}

	public String getRemarksQ4() {
		return remarksQ4;
	}

	public void setRemarksQ4(String remarksQ4) {
		this.remarksQ4 = remarksQ4;
	}

	public String getFuelOilHsQ4() {
		return fuelOilHsQ4;
	}

	public void setFuelOilHsQ4(String fuelOilHsQ4) {
		this.fuelOilHsQ4 = fuelOilHsQ4;
	}

	public String getVendorExgRateQ4() {
		return vendorExgRateQ4;
	}

	public void setVendorExgRateQ4(String vendorExgRateQ4) {
		this.vendorExgRateQ4 = vendorExgRateQ4;
	}

	public String getVendorExgRateQ1() {
		return vendorExgRateQ1;
	}

	public void setVendorExgRateQ1(String vendorExgRateQ1) {
		this.vendorExgRateQ1 = vendorExgRateQ1;
	}

	public String getVendorExgRateQ2() {
		return vendorExgRateQ2;
	}

	public void setVendorExgRateQ2(String vendorExgRateQ2) {
		this.vendorExgRateQ2 = vendorExgRateQ2;
	}

	public String getVendorExgRateQ3() {
		return vendorExgRateQ3;
	}

	public void setVendorExgRateQ3(String vendorExgRateQ3) {
		this.vendorExgRateQ3 = vendorExgRateQ3;
	}

	public String getFuelOilHsQ1() {
		return fuelOilHsQ1;
	}

	public void setFuelOilHsQ1(String fuelOilHsQ1) {
		this.fuelOilHsQ1 = fuelOilHsQ1;
	}

	public String getFuelOilHsQ2() {
		return fuelOilHsQ2;
	}

	public void setFuelOilHsQ2(String fuelOilHsQ2) {
		this.fuelOilHsQ2 = fuelOilHsQ2;
	}

	public String getFuelOilHsQ3() {
		return fuelOilHsQ3;
	}

	public void setFuelOilHsQ3(String fuelOilHsQ3) {
		this.fuelOilHsQ3 = fuelOilHsQ3;
	}

	public boolean isMultiQuote() {
		return multiQuote;
	}

	public void setMultiQuote(boolean multiQuote) {
		this.multiQuote = multiQuote;
	}

	public String getSupplierNameQ1() {
		return supplierNameQ1;
	}

	public void setSupplierNameQ1(String supplierNameQ1) {
		this.supplierNameQ1 = supplierNameQ1;
	}

	public String getSupplierNameQ2() {
		return supplierNameQ2;
	}

	public void setSupplierNameQ2(String supplierNameQ2) {
		this.supplierNameQ2 = supplierNameQ2;
	}

	public String getSupplierNameQ3() {
		return supplierNameQ3;
	}

	public void setSupplierNameQ3(String supplierNameQ3) {
		this.supplierNameQ3 = supplierNameQ3;
	}

	public String getFueloilQ1() {
		return fueloilQ1;
	}

	public void setFueloilQ1(String fueloilQ1) {
		this.fueloilQ1 = fueloilQ1;
	}

	public String getFueloilQ2() {
		return fueloilQ2;
	}

	public void setFueloilQ2(String fueloilQ2) {
		this.fueloilQ2 = fueloilQ2;
	}

	public String getFueloilQ3() {
		return fueloilQ3;
	}

	public void setFueloilQ3(String fueloilQ3) {
		this.fueloilQ3 = fueloilQ3;
	}

	public String getGasoilQ1() {
		return gasoilQ1;
	}

	public void setGasoilQ1(String gasoilQ1) {
		this.gasoilQ1 = gasoilQ1;
	}

	public String getGasoilQ2() {
		return gasoilQ2;
	}

	public void setGasoilQ2(String gasoilQ2) {
		this.gasoilQ2 = gasoilQ2;
	}

	public String getGasoilQ3() {
		return gasoilQ3;
	}

	public void setGasoilQ3(String gasoilQ3) {
		this.gasoilQ3 = gasoilQ3;
	}

	public String getFuelOilVlsQ1() {
		return fuelOilVlsQ1;
	}

	public void setFuelOilVlsQ1(String fuelOilVlsQ1) {
		this.fuelOilVlsQ1 = fuelOilVlsQ1;
	}

	public String getFuelOilVlsQ2() {
		return fuelOilVlsQ2;
	}

	public void setFuelOilVlsQ2(String fuelOilVlsQ2) {
		this.fuelOilVlsQ2 = fuelOilVlsQ2;
	}

	public String getFuelOilVlsQ3() {
		return fuelOilVlsQ3;
	}

	public void setFuelOilVlsQ3(String fuelOilVlsQ3) {
		this.fuelOilVlsQ3 = fuelOilVlsQ3;
	}

	public String getLsMgoQ1() {
		return lsMgoQ1;
	}

	public void setLsMgoQ1(String lsMgoQ1) {
		this.lsMgoQ1 = lsMgoQ1;
	}

	public String getLsMgoQ2() {
		return lsMgoQ2;
	}

	public void setLsMgoQ2(String lsMgoQ2) {
		this.lsMgoQ2 = lsMgoQ2;
	}

	public String getLsMgoQ3() {
		return lsMgoQ3;
	}

	public void setLsMgoQ3(String lsMgoQ3) {
		this.lsMgoQ3 = lsMgoQ3;
	}

	public String getMiscellaneousQ1() {
		return miscellaneousQ1;
	}

	public void setMiscellaneousQ1(String miscellaneousQ1) {
		this.miscellaneousQ1 = miscellaneousQ1;
	}

	public String getMiscellaneousQ2() {
		return miscellaneousQ2;
	}

	public void setMiscellaneousQ2(String miscellaneousQ2) {
		this.miscellaneousQ2 = miscellaneousQ2;
	}

	public String getMiscellaneousQ3() {
		return miscellaneousQ3;
	}

	public void setMiscellaneousQ3(String miscellaneousQ3) {
		this.miscellaneousQ3 = miscellaneousQ3;
	}

	public String getFobargingQ1() {
		return fobargingQ1;
	}

	public void setFobargingQ1(String fobargingQ1) {
		this.fobargingQ1 = fobargingQ1;
	}

	public String getFobargingQ2() {
		return fobargingQ2;
	}

	public void setFobargingQ2(String fobargingQ2) {
		this.fobargingQ2 = fobargingQ2;
	}

	public String getFobargingQ3() {
		return fobargingQ3;
	}

	public void setFobargingQ3(String fobargingQ3) {
		this.fobargingQ3 = fobargingQ3;
	}

	public String getFo_radioQ1() {
		return fo_radioQ1;
	}

	public void setFo_radioQ1(String fo_radioQ1) {
		this.fo_radioQ1 = fo_radioQ1;
	}

	public String getFo_radioQ2() {
		return fo_radioQ2;
	}

	public void setFo_radioQ2(String fo_radioQ2) {
		this.fo_radioQ2 = fo_radioQ2;
	}

	public String getFo_radioQ3() {
		return fo_radioQ3;
	}

	public void setFo_radioQ3(String fo_radioQ3) {
		this.fo_radioQ3 = fo_radioQ3;
	}

	public String getGobargingQ1() {
		return gobargingQ1;
	}

	public void setGobargingQ1(String gobargingQ1) {
		this.gobargingQ1 = gobargingQ1;
	}

	public String getGobargingQ2() {
		return gobargingQ2;
	}

	public void setGobargingQ2(String gobargingQ2) {
		this.gobargingQ2 = gobargingQ2;
	}

	public String getGobargingQ3() {
		return gobargingQ3;
	}

	public void setGobargingQ3(String gobargingQ3) {
		this.gobargingQ3 = gobargingQ3;
	}

	public String getGo_radioQ1() {
		return go_radioQ1;
	}

	public void setGo_radioQ1(String go_radioQ1) {
		this.go_radioQ1 = go_radioQ1;
	}

	public String getGo_radioQ2() {
		return go_radioQ2;
	}

	public void setGo_radioQ2(String go_radioQ2) {
		this.go_radioQ2 = go_radioQ2;
	}

	public String getGo_radioQ3() {
		return go_radioQ3;
	}

	public void setGo_radioQ3(String go_radioQ3) {
		this.go_radioQ3 = go_radioQ3;
	}

	public String getRemarksQ1() {
		return remarksQ1;
	}

	public void setRemarksQ1(String remarksQ1) {
		this.remarksQ1 = remarksQ1;
	}

	public String getRemarksQ2() {
		return remarksQ2;
	}

	public void setRemarksQ2(String remarksQ2) {
		this.remarksQ2 = remarksQ2;
	}

	public String getRemarksQ3() {
		return remarksQ3;
	}

	public void setRemarksQ3(String remarksQ3) {
		this.remarksQ3 = remarksQ3;
	}

	public String getTotalbarging() {
		return totalbarging;
	}

	public void setTotalbarging(String totalbarging) {
		this.totalbarging = totalbarging;
	}

	public int getRowNo() {
		return rowNo;
	}

	public void setRowNo(int rowNo) {
		this.rowNo = rowNo;
	}

	public boolean isSubListStatus() {
		return subListStatus;
	}

	public void setSubListStatus(boolean subListStatus) {
		this.subListStatus = subListStatus;
	}

	public List<BunkerRateBean> getSubList() {
		return subList;
	}

	public void setSubList(List<BunkerRateBean> subList) {
		this.subList = subList;
	}

	public String getFuelOilLs() {
		return fuelOilLs;
	}

	public void setFuelOilLs(String fuelOilLs) {
		this.fuelOilLs = fuelOilLs;
	}

	public String getFuelOilLsRate() {
		return fuelOilLsRate;
	}

	public void setFuelOilLsRate(String fuelOilLsRate) {
		this.fuelOilLsRate = fuelOilLsRate;
	}

	public String lsMgo;
	public String fuelOilHs;
	public String fuelOilVls;
	public String lsMgoRate;
	public String fuelOilHsRate;
	public String fuelOilVlsRate;
	public String fuelOilLs;
	public String fuelOilLsRate;
	public String fuelOilUls;
	public String fuelOilUlsRate;
	
	
	public String getFuelOilUlsRate() {
		return fuelOilUlsRate;
	}

	public void setFuelOilUlsRate(String fuelOilUlsRate) {
		this.fuelOilUlsRate = fuelOilUlsRate;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getQuotationDate() {
		return quotationDate;
	}

	public void setQuotationDate(String quotationDate) {
		this.quotationDate = quotationDate;
	}

	public boolean isFuelType() {
		return fuelType;
	}

	public void setFuelType(boolean fuelType) {
		this.fuelType = fuelType;
	}

	public boolean isGasType() {
		return gasType;
	}

	public void setGasType(boolean gasType) {
		this.gasType = gasType;
	}

	@AuditLoggable(fieldName = "attachment", displayName = "Attachment")
	public String getAttachment() {
		return attachment;
	}

	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}

	public String getQuotationId() {
		return quotationId;
	}

	public void setQuotationId(String quotationId) {
		this.quotationId = quotationId;
	}

	@AuditLoggable(fieldName = "supplier_id", displayName = "Supplier Name")
	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	@AuditLoggable(fieldName = "request_no", displayName = "Bunker Request No")
	public String getBunkerRequestNo() {
		return bunkerRequestNo;
	}

	public void setBunkerRequestNo(String bunkerRequestNo) {
		this.bunkerRequestNo = bunkerRequestNo;
	}

	public String getFueloil() {
		return fueloil;
	}

	public void setFueloil(String fueloil) {
		this.fueloil = fueloil;
	}

	public String getGasoil() {
		return gasoil;
	}

	public void setGasoil(String gasoil) {
		this.gasoil = gasoil;
	}

	public String getMiscellaneous() {
		return miscellaneous;
	}

	public void setMiscellaneous(String miscellaneous) {
		this.miscellaneous = miscellaneous;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	@AuditLoggable(fieldName = "bunker_quot_dt", displayName = "Nomination Date")
	public String getQdate() {
		return qdate;
	}

	public void setQdate(String qdate) {
		this.qdate = qdate;
	}

	public String getFobarging() {
		return fobarging;
	}

	public void setFobarging(String fobarging) {
		this.fobarging = fobarging;
	}

	public String getGobarging() {
		return gobarging;
	}

	public void setGobarging(String gobarging) {
		this.gobarging = gobarging;
	}

	public String getFo_radio() {
		return fo_radio;
	}

	public void setFo_radio(String fo_radio) {
		this.fo_radio = fo_radio;
	}

	public String getGo_radio() {
		return go_radio;
	}

	public void setGo_radio(String go_radio) {
		this.go_radio = go_radio;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getVendorCurrCode() {
		return vendorCurrCode;
	}

	public void setVendorCurrCode(String vendorCurrCode) {
		this.vendorCurrCode = vendorCurrCode;
	}

	public String getVendorExgRate() {
		return vendorExgRate;
	}

	public void setVendorExgRate(String vendorExgRate) {
		this.vendorExgRate = vendorExgRate;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getSurveyor() {
		return surveyor;
	}

	public void setSurveyor(String surveyor) {
		this.surveyor = surveyor;
	}

	public String getSupplyDate() {
		return supplyDate;
	}

	public void setSupplyDate(String supplyDate) {
		this.supplyDate = supplyDate;
	}

	public String getSupplyToDate() {
		return supplyToDate;
	}

	public void setSupplyToDate(String supplyToDate) {
		this.supplyToDate = supplyToDate;
	}

	public String getCombineNo() {
		return combineNo;
	}

	public void setCombineNo(String combineNo) {
		this.combineNo = combineNo;
	}

	public String getApprovedBy() {
		return approvedBy;
	}

	public void setApprovedBy(String approvedBy) {
		this.approvedBy = approvedBy;
	}

	@AuditLoggable(fieldName = "status", displayName = "Approve Status")
	public String getApproveStatus() {
		return approveStatus;
	}

	public void setApproveStatus(String approveStatus) {
		this.approveStatus = approveStatus;
	}

	public String getPortName() {
		return portName;
	}

	public String getVesselName() {
		return vesselName;
	}

	public String getSurveyorName() {
		return surveyorName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public void setSurveyorName(String surveyorName) {
		this.surveyorName = surveyorName;
	}

	public String getVendorName() {
		return vendorName;
	}

	public void setVendorName(String vendorName) {
		this.vendorName = vendorName;
	}

	public String getBunkerConfirmRefNo() {
		return bunkerConfirmRefNo;
	}

	public void setBunkerConfirmRefNo(String bunkerConfirmRefNo) {
		this.bunkerConfirmRefNo = bunkerConfirmRefNo;
	}

	public String getBunkerTypeName() {
		return bunkerTypeName;
	}

	public void setBunkerTypeName(String bunkerTypeName) {
		this.bunkerTypeName = bunkerTypeName;
	}

	public List<BunkerRateBean> getBunkerRateList() {
		return bunkerRateList;
	}

	public void setBunkerRateList(List<BunkerRateBean> bunkerRateList) {
		this.bunkerRateList = bunkerRateList;
	}

	public Double getBunkerTypeRate() {
		return bunkerTypeRate;
	}

	public void setBunkerTypeRate(Double bunkerTypeRate) {
		this.bunkerTypeRate = bunkerTypeRate;
	}

	public double getFoBtRate() {
		return foBtRate;
	}

	public double getGoBtRate() {
		return goBtRate;
	}

	public void setFoBtRate(double foBtRate) {
		this.foBtRate = foBtRate;
	}

	public void setGoBtRate(double goBtRate) {
		this.goBtRate = goBtRate;
	}

	public List<BunkerRateBean> getBunkerConfirmList() {
		return bunkerConfirmList;
	}

	public void setBunkerConfirmList(List<BunkerRateBean> bunkerConfirmList) {
		this.bunkerConfirmList = bunkerConfirmList;
	}

	public String getCompanyLocation() {
		return companyLocation;
	}

	public void setCompanyLocation(String companyLocation) {
		this.companyLocation = companyLocation;
	}

	public String getGrade() {
		return grade;
	}

	@AuditLoggable(fieldName = "BUNKER_TYPE_ID", displayName = "Bunker Type ID")
	public String getBunkerTypeId() {
		return bunkerTypeId;
	}

	public double getTotal() {
		return total;
	}

	public void setGrade(String grade) {
		this.grade = grade;
	}

	 

	public void setBunkerTypeId(String bunkerTypeId) {
		this.bunkerTypeId = bunkerTypeId;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	/**
	 * @return the bunkerApprovedDate
	 */
	public String getBunkerApprovedDate() {
		return bunkerApprovedDate;
	}
	
	

	public double getQuantity() {
		return quantity;
	}

	public void setQuantity(double quantity) {
		this.quantity = quantity;
	}

	/**
	 * @param bunkerApprovedDate
	 *            the bunkerApprovedDate to set
	 */
	public void setBunkerApprovedDate(String bunkerApprovedDate) {
		this.bunkerApprovedDate = bunkerApprovedDate;
	}

	/**
	 * @return the vendorEmail
	 */
	public String getVendorEmail() {
		return vendorEmail;
	}

	/**
	 * @param vendorEmail
	 *            the vendorEmail to set
	 */
	public void setVendorEmail(String vendorEmail) {
		this.vendorEmail = vendorEmail;
	}

	/**
	 * @return the vendorContPerson
	 */
	public String getVendorContPerson() {
		return vendorContPerson;
	}

	/**
	 * @param vendorContPerson
	 *            the vendorContPerson to set
	 */
	public void setVendorContPerson(String vendorContPerson) {
		this.vendorContPerson = vendorContPerson;
	}

	/**
	 * @return the totalRate
	 */
	public String getTotalRate() {
		return totalRate;
	}

	/**
	 * @param totalRate
	 *            the totalRate to set
	 */
	public void setTotalRate(String totalRate) {
		this.totalRate = totalRate;
	}

	/**
	 * @return the grandTotal
	 */
	public String getGrandTotal() {
		return grandTotal;
	}

	/**
	 * @param grandTotal
	 *            the grandTotal to set
	 */
	public void setGrandTotal(String grandTotal) {
		this.grandTotal = grandTotal;
	}

	/**
	 * @return the companyaddr
	 */
	public String getCompanyaddr() {
		return companyaddr;
	}

	/**
	 * @param companyaddr
	 *            the companyaddr to set
	 */
	public void setCompanyaddr(String companyaddr) {
		this.companyaddr = companyaddr;
	}

	/**
	 * @return the companyfaxno
	 */
	public String getCompanyfaxno() {
		return companyfaxno;
	}

	/**
	 * @param companyfaxno
	 *            the companyfaxno to set
	 */
	public void setCompanyfaxno(String companyfaxno) {
		this.companyfaxno = companyfaxno;
	}

	/**
	 * @return the companyphno
	 */
	public String getCompanyphno() {
		return companyphno;
	}

	/**
	 * @param companyphno
	 *            the companyphno to set
	 */
	public void setCompanyphno(String companyphno) {
		this.companyphno = companyphno;
	}

	/**
	 * @return the companymail
	 */
	public String getCompanymail() {
		return companymail;
	}

	/**
	 * @param companymail
	 *            the companymail to set
	 */
	public void setCompanymail(String companymail) {
		this.companymail = companymail;
	}

	/**
	 * @return the confirmApproveStatus
	 */
	public String getConfirmApproveStatus() {
		return confirmApproveStatus;
	}

	/**
	 * @param confirmApproveStatus
	 *            the confirmApproveStatus to set
	 */
	public void setConfirmApproveStatus(String confirmApproveStatus) {
		this.confirmApproveStatus = confirmApproveStatus;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getId() {
		return id;
	}

	public String getText() {
		return text;
	}

	public void setId(String id) {
		this.id = id;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getFuelQty() {
		return fuelQty;
	}

	public void setFuelQty(String fuelQty) {
		this.fuelQty = fuelQty;
	}

	public String getGasQty() {
		return gasQty;
	}

	public void setGasQty(String gasQty) {
		this.gasQty = gasQty;
	}

	public String getMiscellaneousQty() {
		return miscellaneousQty;
	}

	public void setMiscellaneousQty(String miscellaneousQty) {
		this.miscellaneousQty = miscellaneousQty;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getFuelRate() {
		return fuelRate;
	}

	public void setFuelRate(String fuelRate) {
		this.fuelRate = fuelRate;
	}

	public String getGasRate() {
		return gasRate;
	}

	public void setGasRate(String gasRate) {
		this.gasRate = gasRate;
	}
	
	public String getLsMgo() {
		return lsMgo;
	}

	public void setLsMgo(String lsMgo) {
		this.lsMgo = lsMgo;
	}
	
	public String getFuelOilHs() {
		return fuelOilHs;
	}

	public void setFuelOilHs(String fuelOilHs) {
		this.fuelOilHs = fuelOilHs;
	}
	
	public String getFuelOilVls() {
		return fuelOilVls;
	}

	public void setFuelOilVls(String fuelOilVls) {
		this.fuelOilVls = fuelOilVls;
	}
	
	public String getLsMgoRate() {
		return lsMgoRate;
	}

	public void setLsMgoRate(String lsMgoRate) {
		this.lsMgoRate = lsMgoRate;
	}
	
	public String getFuelOilHsRate() {
		return fuelOilHsRate;
	}

	public void setFuelOilHsRate(String fuelOilHsRate) {
		this.fuelOilHsRate = fuelOilHsRate;
	}
	
	public String getFuelOilVlsRate() {
		return fuelOilVlsRate;
	}

	public void setFuelOilVlsRate(String fuelOilVlsRate) {
		this.fuelOilVlsRate = fuelOilVlsRate;
	}

	public double getTotalbunkeramount() {
		return totalbunkeramount;
	}

	public void setTotalbunkeramount(double totalbunkeramount) {
		this.totalbunkeramount = totalbunkeramount;
	}
	public String getGrandtotalamount() {
		return grandtotalamount;
	}
	public void setGrandtotalamount(String grandtotalamount) {
		this.grandtotalamount = grandtotalamount;
	}

}
