package com.feedertech.finance.transaction.accountpayable.disbursementaccounting;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "disbursement_accounting_dtl", formCode = "F0170")
public class DisbursementAccountingDetailBean {

	private String chargeExpType;
	private String expenseType;
	private String expenseDesc;
	private String expense;
	private String acctType;
	private String invoiceNo;
	private String refId;
	private int siNo;
	private int dtlSeqId;
	private String accountHeadCode;
	private String shortDetail;
	private String currency;
	private String vesselName;
	private String sectorName;
	private String subGrpCode;
	private String subAccountCode;
	private String id;
	private String daCode;
	private String daCodeOpr;
	private double exchangeRate;
	private double bcAmount;
	private double tcAmount;
private boolean select;
private boolean postponed;
private String text;
	private String accountHeadName;
	private String subGroupName;
	private String subAccountName;
	private double  mty_imports_rate;
	private double  mty_exports_rate;
	private double  laden_imports_rate;
	private double  laden_exports_rate;
	private double  mty_imports_rate40;
	private double  mty_exports_rate40;
	private double  laden_imports_rate40;
	private double  mty_imports;
	private double  mty_exports;
	private double  laden_imports;
	private double  laden_exports;
	private double  total_mty_imports;
	private double  total_mty_exports;
	private double  total_laden_imports;
	private double  total_laden_exports;
	private double boxcommission;
	private double  laden_exports_rate20;
	private double  laden_exports_rate40;
	private double  laden_exports20;
	private double  laden_exports40;
	private double  total_laden_exports20;
	private double  total_laden_exports40;
	private double  mty_import20;
	private double  mty_import40;
	private double  mty_export20;
	private double  mty_export40;
	private double  laden_import20;
	private double  laden_import40;
	private double  total_mty_import20;
	private double  total_mty_import40;
	private double  total_mty_export20;
	private double  total_mty_export40;
	private double  total_laden_import20;
	private double  total_laden_import40;
	
	// ADDED BY SUG
	private double  tsmtyImports20;
	private double  tsemptyImportRates;
	private double  tsemptyImport40Rates;
	private double  tstotalmtyimp20;
	private double  tsmtyImports40;
	private double  tstotalmtyimp40;
	private double  tsmtyExports20;
	private double  tsemptyExportRates;
	private double  tsemptyExport40Rates;
	private double  tstotalmtyexp20;
	private double  tsmtyExports40;
	private double  tstotalmtyexp40;
	private double  tsladenImports20;
	private double  tsladenImportRates;
	private double  tsladenImport40Rates;
	private double  tstotalladimp20;
	private double  tsladenImports40;
	private double  tstotalladimp40;
	private double  tsexportLaden20;
	private double  tschina20Rate;
	private double  tsladenExportRates;
	private double  tsladenExport40Rates;
	private double  tstotalladexp20;
	private double  tschina40Rate;
	private double  tsexportLaden40;
	private double  tstotalladexp40;
	private double  tstotalEmptyImport;
	private double  tstotalEmptyExport;
	private double  tstotalLadenImport;
	private double  tstotalLadenExport;
	//
	
	private String import_empty_basics_payment;
	private String export_empty_basics_payment;
	private String import_laden_basics_payment;
	private String export_laden_basics_payment;
	
	//ADDED BY SUG
	private String ts_import_empty_basics_payment;
	private String ts_export_empty_basics_payment;
	private String ts_import_laden_basics_payment;
	private String ts_export_laden_basics_payment;
	private String chinaPort;
	//
	

	private Double tcTaxAsp;
	private Double bcTaxAsp;
	//tally,stevedore,lashing,agencycrc breakup

	private double m20R; 
	private double m40R; 
	private double m45R; 
	private double d20R; 
	private double d40R; 
	private double d45R; 
	private double r20R; 
	private double r40R; 
	private double oog20R; 
	private double oog40R; 
	private double imco_20R; 
	private double imco_40R; 
	private double flexi_20R; 
	private double flexi_40R;
	private double di20R; 
	private double di40R;
	
	private double m20C; 
	private double m40C; 
	private double m45C; 
	private double d20C; 
	private double d40C; 
	private double d45C; 
	private double r20C; 
	private double r40C; 
	private double oog20C; 
	private double oog40C; 
	private double imco_20C; 
	private double imco_40C; 
	private double flexi_20C; 
	private double flexi_40C;
	private double di20C; 
	private double di40C;
	
	private double m20A; 
	private double m40A; 
	private double m45A; 
	private double d20A; 
	private double d40A; 
	private double d45A; 
	private double r20A; 
	private double r40A; 
	private double oog20A; 
	private double oog40A; 
	private double imco_20A; 
	private double imco_40A; 
	private double flexi_20A; 
	private double flexi_40A;
	private double di20A; 
	private double di40A;
	
	private double m20RD; 
	private double m40RD; 
	private double m45RD; 
	private double d20RD; 
	private double d40RD; 
	private double d45RD; 
	private double r20RD; 
	private double r40RD; 
	private double oog20RD; 
	private double oog40RD; 
	private double imco_20RD; 
	private double imco_40RD; 
	private double flexi_20RD; 
	private double flexi_40RD;
	private double di20RD; 
	private double di40RD;
	
	private double m20CD; 
	private double m40CD; 
	private double m45CD; 
	private double d20CD; 
	private double d40CD; 
	private double d45CD; 
	private double r20CD; 
	private double r40CD; 
	private double oog20CD; 
	private double oog40CD; 
	private double imco_20CD; 
	private double imco_40CD; 
	private double flexi_20CD; 
	private double flexi_40CD;
	private double di20CD; 
	private double di40CD;
	
	private double m20AD;
	private double m40AD;
	private double m45AD;
	private double d20AD;
	private double d40AD;
	private double d45AD;
	private double r20AD;
	private double r40AD;
	private double oog20AD;
	private double oog40AD;
	private double imco_20AD;
	private double imco_40AD;
	private double flexi_20AD;
	private double flexi_40AD;
	private double di20AD;
	private double di40AD;
	
	// Additional Charge Breakup
	private double m20R1; 
	private double m40R1; 
	private double m45R1; 
	private double d20R1; 
	private double d40R1; 
	private double d45R1; 
	private double r20R1; 
	private double r40R1; 
	private double oog20R1; 
	private double oog40R1; 
	private double imco_20R1; 
	private double imco_40R1; 
	private double flexi_20R1; 
	private double flexi_40R1;
	private double di20R1; 
	private double di40R1;
	
	private double m20R2; 
	private double m40R2; 
	private double m45R2; 
	private double d20R2; 
	private double d40R2; 
	private double d45R2; 
	private double r20R2; 
	private double r40R2; 
	private double oog20R2; 
	private double oog40R2; 
	private double imco_20R2; 
	private double imco_40R2; 
	private double flexi_20R2; 
	private double flexi_40R2;
	private double di20R2; 
	private double di40R2;
	
	private double m20R3; 
	private double m40R3; 
	private double m45R3; 
	private double d20R3; 
	private double d40R3; 
	private double d45R3; 
	private double r20R3; 
	private double r40R3; 
	private double oog20R3; 
	private double oog40R3; 
	private double imco_20R3; 
	private double imco_40R3; 
	private double flexi_20R3; 
	private double flexi_40R3;
	private double di20R3; 
	private double di40R3;
	
	private double m20R4; 
	private double m40R4; 
	private double m45R4; 
	private double d20R4; 
	private double d40R4; 
	private double d45R4; 
	private double r20R4; 
	private double r40R4; 
	private double oog20R4; 
	private double oog40R4; 
	private double imco_20R4; 
	private double imco_40R4; 
	private double flexi_20R4; 
	private double flexi_40R4;
	private double di20R4; 
	private double di40R4;
	
	private double m20R5; 
	private double m40R5; 
	private double m45R5; 
	private double d20R5; 
	private double d40R5; 
	private double d45R5; 
	private double r20R5; 
	private double r40R5; 
	private double oog20R5; 
	private double oog40R5; 
	private double imco_20R5; 
	private double imco_40R5; 
	private double flexi_20R5; 
	private double flexi_40R5;
	private double di20R5; 
	private double di40R5;
	
	private double m20R6; 
	private double m40R6; 
	private double m45R6; 
	private double d20R6; 
	private double d40R6; 
	private double d45R6; 
	private double r20R6; 
	private double r40R6; 
	private double oog20R6; 
	private double oog40R6; 
	private double imco_20R6; 
	private double imco_40R6; 
	private double flexi_20R6; 
	private double flexi_40R6;
	private double di20R6; 
	private double di40R6;
	
	private double m20R7; 
	private double m40R7; 
	private double m45R7; 
	private double d20R7; 
	private double d40R7; 
	private double d45R7; 
	private double r20R7; 
	private double r40R7; 
	private double oog20R7; 
	private double oog40R7; 
	private double imco_20R7; 
	private double imco_40R7; 
	private double flexi_20R7; 
	private double flexi_40R7;
	private double di20R7; 
	private double di40R7;
	
	private double m20R8; 
	private double m40R8; 
	private double m45R8; 
	private double d20R8; 
	private double d40R8; 
	private double d45R8; 
	private double r20R8; 
	private double r40R8; 
	private double oog20R8; 
	private double oog40R8; 
	private double imco_20R8; 
	private double imco_40R8; 
	private double flexi_20R8; 
	private double flexi_40R8;
	private double di20R8; 
	private double di40R8;
	
	private double m20R9; 
	private double m40R9; 
	private double m45R9; 
	private double d20R9; 
	private double d40R9; 
	private double d45R9; 
	private double r20R9; 
	private double r40R9; 
	private double oog20R9; 
	private double oog40R9; 
	private double imco_20R9; 
	private double imco_40R9; 
	private double flexi_20R9; 
	private double flexi_40R9;
	private double di20R9; 
	private double di40R9;
	
	private double m20R10; 
	private double m40R10; 
	private double m45R10; 
	private double d20R10; 
	private double d40R10; 
	private double d45R10; 
	private double r20R10; 
	private double r40R10; 
	private double oog20R10; 
	private double oog40R10; 
	private double imco_20R10; 
	private double imco_40R10; 
	private double flexi_20R10; 
	private double flexi_40R10;
	private double di20R10; 
	private double di40R10;
	
	private double m20C1; 
	private double m40C1; 
	private double m45C1; 
	private double d20C1; 
	private double d40C1; 
	private double d45C1; 
	private double r20C1; 
	private double r40C1; 
	private double oog20C1; 
	private double oog40C1; 
	private double imco_20C1; 
	private double imco_40C1; 
	private double flexi_20C1; 
	private double flexi_40C1;
	private double di20C1; 
	private double di40C1;
	
	private double m20C2; 
	private double m40C2; 
	private double m45C2; 
	private double d20C2; 
	private double d40C2; 
	private double d45C2; 
	private double r20C2; 
	private double r40C2; 
	private double oog20C2; 
	private double oog40C2; 
	private double imco_20C2; 
	private double imco_40C2; 
	private double flexi_20C2; 
	private double flexi_40C2;
	private double di20C2; 
	private double di40C2;
	
	private double m20C3; 
	private double m40C3; 
	private double m45C3; 
	private double d20C3; 
	private double d40C3; 
	private double d45C3; 
	private double r20C3; 
	private double r40C3; 
	private double oog20C3; 
	private double oog40C3; 
	private double imco_20C3; 
	private double imco_40C3; 
	private double flexi_20C3; 
	private double flexi_40C3;
	private double di20C3; 
	private double di40C3;
	
	private double m20C4; 
	private double m40C4; 
	private double m45C4; 
	private double d20C4; 
	private double d40C4; 
	private double d45C4; 
	private double r20C4; 
	private double r40C4; 
	private double oog20C4; 
	private double oog40C4; 
	private double imco_20C4; 
	private double imco_40C4; 
	private double flexi_20C4; 
	private double flexi_40C4;
	private double di20C4; 
	private double di40C4;
	
	private double m20C5; 
	private double m40C5; 
	private double m45C5; 
	private double d20C5; 
	private double d40C5; 
	private double d45C5; 
	private double r20C5; 
	private double r40C5; 
	private double oog20C5; 
	private double oog40C5; 
	private double imco_20C5; 
	private double imco_40C5; 
	private double flexi_20C5; 
	private double flexi_40C5;
	private double di20C5; 
	private double di40C5;
	
	private double m20C6; 
	private double m40C6; 
	private double m45C6; 
	private double d20C6; 
	private double d40C6; 
	private double d45C6; 
	private double r20C6; 
	private double r40C6; 
	private double oog20C6; 
	private double oog40C6; 
	private double imco_20C6; 
	private double imco_40C6; 
	private double flexi_20C6; 
	private double flexi_40C6;
	private double di20C6; 
	private double di40C6;
	
	private double m20C7; 
	private double m40C7; 
	private double m45C7; 
	private double d20C7; 
	private double d40C7; 
	private double d45C7; 
	private double r20C7; 
	private double r40C7; 
	private double oog20C7; 
	private double oog40C7; 
	private double imco_20C7; 
	private double imco_40C7; 
	private double flexi_20C7; 
	private double flexi_40C7;
	private double di20C7; 
	private double di40C7;
	
	private double m20C8; 
	private double m40C8; 
	private double m45C8; 
	private double d20C8; 
	private double d40C8; 
	private double d45C8; 
	private double r20C8; 
	private double r40C8; 
	private double oog20C8; 
	private double oog40C8; 
	private double imco_20C8; 
	private double imco_40C8; 
	private double flexi_20C8; 
	private double flexi_40C8;
	private double di20C8; 
	private double di40C8;
	
	private double m20C9; 
	private double m40C9; 
	private double m45C9; 
	private double d20C9; 
	private double d40C9; 
	private double d45C9; 
	private double r20C9; 
	private double r40C9; 
	private double oog20C9; 
	private double oog40C9; 
	private double imco_20C9; 
	private double imco_40C9; 
	private double flexi_20C9; 
	private double flexi_40C9;
	private double di20C9; 
	private double di40C9;
	
	private double m20C10; 
	private double m40C10; 
	private double m45C10; 
	private double d20C10; 
	private double d40C10; 
	private double d45C10; 
	private double r20C10; 
	private double r40C10; 
	private double oog20C10; 
	private double oog40C10; 
	private double imco_20C10; 
	private double imco_40C10; 
	private double flexi_20C10; 
	private double flexi_40C10;
	private double di20C10; 
	private double di40C10;
	
	// Account Attributes implementation
	private String voyageCode;
	private String vesselCode;
	private String sectorCode;
	private String employeeCode;
	private String portCode;
	private String portSequence;
	private String departmentCode;
	private String agentCode;
	private String countryCode;
	private String customerCode;
	private String supplierCode;
	private String designationCode;
	private String costCenter;
	private String companyCode;
	private String quantityGO;
	private String quantityFO;
	private String companyName;
	
	private Double serviceTax;
	private Double swachhBharatTax;
	private Double krishiKalyanTax;
	private Double tcTax;
	private Double bcTax;
	private Double iGST;
	private Double sGST;
	private Double cGST;
	private Boolean isInterState = null;
	
	
	private Double actualbcAmount;
	private Double actualtcAmount;
	private String vendorCode;
	private String vendorCodeOpr;
	
	private double indTaxTCAmt;
	private double indTaxBCAmt;
	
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

	

	
	
	
	public boolean isPostponed() {
		return postponed;
	}

	public void setPostponed(boolean postponed) {
		this.postponed = postponed;
	}

	public double getTstotalEmptyImport() {
		return tstotalEmptyImport;
	}

	public void setTstotalEmptyImport(double tstotalEmptyImport) {
		this.tstotalEmptyImport = tstotalEmptyImport;
	}

	public double getTstotalEmptyExport() {
		return tstotalEmptyExport;
	}

	public void setTstotalEmptyExport(double tstotalEmptyExport) {
		this.tstotalEmptyExport = tstotalEmptyExport;
	}

	public double getTstotalLadenImport() {
		return tstotalLadenImport;
	}

	public void setTstotalLadenImport(double tstotalLadenImport) {
		this.tstotalLadenImport = tstotalLadenImport;
	}

	public double getTstotalLadenExport() {
		return tstotalLadenExport;
	}

	public void setTstotalLadenExport(double tstotalLadenExport) {
		this.tstotalLadenExport = tstotalLadenExport;
	}

	public double getTsmtyImports20() {
		return tsmtyImports20;
	}

	public void setTsmtyImports20(double tsmtyImports20) {
		this.tsmtyImports20 = tsmtyImports20;
	}

	public double getTsemptyImportRates() {
		return tsemptyImportRates;
	}

	public void setTsemptyImportRates(double tsemptyImportRates) {
		this.tsemptyImportRates = tsemptyImportRates;
	}

	public double getTstotalmtyimp20() {
		return tstotalmtyimp20;
	}

	public void setTstotalmtyimp20(double tstotalmtyimp20) {
		this.tstotalmtyimp20 = tstotalmtyimp20;
	}

	public double getTsmtyImports40() {
		return tsmtyImports40;
	}

	public void setTsmtyImports40(double tsmtyImports40) {
		this.tsmtyImports40 = tsmtyImports40;
	}

	public double getTstotalmtyimp40() {
		return tstotalmtyimp40;
	}

	public void setTstotalmtyimp40(double tstotalmtyimp40) {
		this.tstotalmtyimp40 = tstotalmtyimp40;
	}

	public double getTsmtyExports20() {
		return tsmtyExports20;
	}

	public void setTsmtyExports20(double tsmtyExports20) {
		this.tsmtyExports20 = tsmtyExports20;
	}

	public double getTsemptyExportRates() {
		return tsemptyExportRates;
	}

	public void setTsemptyExportRates(double tsemptyExportRates) {
		this.tsemptyExportRates = tsemptyExportRates;
	}

	public double getTstotalmtyexp20() {
		return tstotalmtyexp20;
	}

	public void setTstotalmtyexp20(double tstotalmtyexp20) {
		this.tstotalmtyexp20 = tstotalmtyexp20;
	}

	public double getTsmtyExports40() {
		return tsmtyExports40;
	}

	public void setTsmtyExports40(double tsmtyExports40) {
		this.tsmtyExports40 = tsmtyExports40;
	}

	public double getTstotalmtyexp40() {
		return tstotalmtyexp40;
	}

	public void setTstotalmtyexp40(double tstotalmtyexp40) {
		this.tstotalmtyexp40 = tstotalmtyexp40;
	}

	public double getTsladenImports20() {
		return tsladenImports20;
	}

	public void setTsladenImports20(double tsladenImports20) {
		this.tsladenImports20 = tsladenImports20;
	}

	public double getTsladenImportRates() {
		return tsladenImportRates;
	}

	public void setTsladenImportRates(double tsladenImportRates) {
		this.tsladenImportRates = tsladenImportRates;
	}

	public double getTstotalladimp20() {
		return tstotalladimp20;
	}

	public void setTstotalladimp20(double tstotalladimp20) {
		this.tstotalladimp20 = tstotalladimp20;
	}

	public double getTsladenImports40() {
		return tsladenImports40;
	}

	public void setTsladenImports40(double tsladenImports40) {
		this.tsladenImports40 = tsladenImports40;
	}

	public double getTstotalladimp40() {
		return tstotalladimp40;
	}

	public void setTstotalladimp40(double tstotalladimp40) {
		this.tstotalladimp40 = tstotalladimp40;
	}

	public double getTsexportLaden20() {
		return tsexportLaden20;
	}

	public void setTsexportLaden20(double tsexportLaden20) {
		this.tsexportLaden20 = tsexportLaden20;
	}

	public double getTschina20Rate() {
		return tschina20Rate;
	}

	public void setTschina20Rate(double tschina20Rate) {
		this.tschina20Rate = tschina20Rate;
	}

	public double getTsladenExportRates() {
		return tsladenExportRates;
	}

	public void setTsladenExportRates(double tsladenExportRates) {
		this.tsladenExportRates = tsladenExportRates;
	}

	public double getTstotalladexp20() {
		return tstotalladexp20;
	}

	public void setTstotalladexp20(double tstotalladexp20) {
		this.tstotalladexp20 = tstotalladexp20;
	}

	public double getTschina40Rate() {
		return tschina40Rate;
	}

	public void setTschina40Rate(double tschina40Rate) {
		this.tschina40Rate = tschina40Rate;
	}

	public double getTsexportLaden40() {
		return tsexportLaden40;
	}

	public void setTsexportLaden40(double tsexportLaden40) {
		this.tsexportLaden40 = tsexportLaden40;
	}

	public double getTstotalladexp40() {
		return tstotalladexp40;
	}

	public void setTstotalladexp40(double tstotalladexp40) {
		this.tstotalladexp40 = tstotalladexp40;
	}

	public String getVendorCodeOpr() {
		return vendorCodeOpr;
	}

	public void setVendorCodeOpr(String vendorCodeOpr) {
		this.vendorCodeOpr = vendorCodeOpr;
	}

	private String chkIndTax;
	private String status;
	
	private String expenseTypeOpr;
	private String expenseDescOpr;
	private String expenseOpr;
	private String acctTypeOpr;
	private String invoiceNoOpr;
	private String refIdOpr;
	private int siNoOpr;
	private int dtlSeqIdOpr;
	private String accountHeadCodeOpr;
	private String shortDetailOpr;
	private String currencyOpr;
	private String vesselNameOpr;
	private String sectorNameOpr;
	private String subGrpCodeOpr;
	private String subAccountCodeOpr;
	
	private double exchangeRateOpr;
	private double bcAmountOpr;
	private double tcAmountOpr;

	private String accountHeadNameOpr;
	private String subGroupNameOpr;
	private String subAccountNameOpr;

	// Account Attributes implementation
	private String voyageCodeOpr;
	private String vesselCodeOpr;
	private String sectorCodeOpr;
	private String employeeCodeOpr;
	private String portCodeOpr;
	private String portSequenceOpr;
	private String departmentCodeOpr;
	private String agentCodeOpr;
	private String countryCodeOpr;
	private String customerCodeOpr;
	private String supplierCodeOpr;
	private String designationCodeOpr;
	private String costCenterOpr;
	private String companyCodeOpr;
	private String quantityGOOpr;
	private String quantityFOOpr;
	private String remarks;
	private String remarksOpr;

	
	private Double serviceTaxOpr;
	private Double swachhBharatTaxOpr;
	private Double krishiKalyanTaxOpr;
	private Double tcTaxOpr;
	private Double bcTaxOpr;
	private Double iGSTOpr;
	private Double sGSTOpr;
	private Double cGSTOpr;
	private Boolean isInterStateOpr = null;
	private boolean rowDisabled;
	private boolean rowoprDisabled;

	private Double actualbcAmountOpr;
	private Double actualtcAmountOpr;
	
	
	
	
	private String chkIndTaxOpr;
	private String statusOpr;

	
	
	
	public double getTsemptyImport40Rates() {
		return tsemptyImport40Rates;
	}

	public void setTsemptyImport40Rates(double tsemptyImport40Rates) {
		this.tsemptyImport40Rates = tsemptyImport40Rates;
	}

	public double getTsemptyExport40Rates() {
		return tsemptyExport40Rates;
	}

	public void setTsemptyExport40Rates(double tsemptyExport40Rates) {
		this.tsemptyExport40Rates = tsemptyExport40Rates;
	}

	public double getTsladenImport40Rates() {
		return tsladenImport40Rates;
	}

	public void setTsladenImport40Rates(double tsladenImport40Rates) {
		this.tsladenImport40Rates = tsladenImport40Rates;
	}

	public double getTsladenExport40Rates() {
		return tsladenExport40Rates;
	}

	public void setTsladenExport40Rates(double tsladenExport40Rates) {
		this.tsladenExport40Rates = tsladenExport40Rates;
	}

	public String getChinaPort() {
		return chinaPort;
	}

	public void setChinaPort(String chinaPort) {
		this.chinaPort = chinaPort;
	}

	public String getTs_import_empty_basics_payment() {
		return ts_import_empty_basics_payment;
	}

	public void setTs_import_empty_basics_payment(String ts_import_empty_basics_payment) {
		this.ts_import_empty_basics_payment = ts_import_empty_basics_payment;
	}

	public String getTs_export_empty_basics_payment() {
		return ts_export_empty_basics_payment;
	}

	public void setTs_export_empty_basics_payment(String ts_export_empty_basics_payment) {
		this.ts_export_empty_basics_payment = ts_export_empty_basics_payment;
	}

	public String getTs_import_laden_basics_payment() {
		return ts_import_laden_basics_payment;
	}

	public void setTs_import_laden_basics_payment(String ts_import_laden_basics_payment) {
		this.ts_import_laden_basics_payment = ts_import_laden_basics_payment;
	}

	public String getTs_export_laden_basics_payment() {
		return ts_export_laden_basics_payment;
	}

	public void setTs_export_laden_basics_payment(String ts_export_laden_basics_payment) {
		this.ts_export_laden_basics_payment = ts_export_laden_basics_payment;
	}

	public boolean isRowoprDisabled() {
		return rowoprDisabled;
	}

	public void setRowoprDisabled(boolean rowoprDisabled) {
		this.rowoprDisabled = rowoprDisabled;
	}

	public String getVendorCode() {
		return vendorCode;
	}

	public void setVendorCode(String vendorCode) {
		this.vendorCode = vendorCode;
	}

	public String getChkIndTax() {
		return chkIndTax;
	}

	public void setChkIndTax(String chkIndTax) {
		this.chkIndTax = chkIndTax;
	}

	@AuditLoggable(fieldName = "type_of_expense", displayName = "Expense Type")
	public String getExpenseType() {
		return expenseType;
	}

	public void setExpenseType(String expenseType) {
		this.expenseType = expenseType;
	}

	public String getAcctType() {
		return acctType;
	}

	public void setAcctType(String acctType) {
		this.acctType = acctType;
	}

	@AuditLoggable(fieldName = "inv_no", displayName = "Invoice No")
	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	@AuditLoggable(fieldName = "ref_id", displayName = "Ref.Id")
	public String getRefId() {
		return refId;
	}

	public void setRefId(String refId) {
		this.refId = refId;
	}

	public int getSiNo() {
		return siNo;
	}

	public void setSiNo(int siNo) {
		this.siNo = siNo;
	}

	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	public String getShortDetail() {
		return shortDetail;
	}

	public void setShortDetail(String shortDetail) {
		this.shortDetail = shortDetail;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getSectorName() {
		return sectorName;
	}

	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}

	public String getSubGrpCode() {
		return subGrpCode;
	}

	public void setSubGrpCode(String subGrpCode) {
		this.subGrpCode = subGrpCode;
	}

	public String getSubAccountCode() {
		return subAccountCode;
	}

	public void setSubAccountCode(String subAccountCode) {
		this.subAccountCode = subAccountCode;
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

	@AuditLoggable(fieldName = "exchange_rate", displayName = "Exchange Rate")
	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	@AuditLoggable(fieldName = "amount_usd", displayName = "BC Amount")
	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}

	@AuditLoggable(fieldName = "amount_local", displayName = "TC Amount")
	public double getTcAmount() {
		return tcAmount;
	}

	public void setTcAmount(double tcAmount) {
		this.tcAmount = tcAmount;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public String getSubGroupName() {
		return subGroupName;
	}

	public void setSubGroupName(String subGroupName) {
		this.subGroupName = subGroupName;
	}

	public String getSubAccountName() {
		return subAccountName;
	}

	public void setSubAccountName(String subAccountName) {
		this.subAccountName = subAccountName;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getSectorCode() {
		return sectorCode;
	}

	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}

	public String getEmployeeCode() {
		return employeeCode;
	}

	public void setEmployeeCode(String employeeCode) {
		this.employeeCode = employeeCode;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}

	public String getDepartmentCode() {
		return departmentCode;
	}

	public void setDepartmentCode(String departmentCode) {
		this.departmentCode = departmentCode;
	}

	public String getAgentCode() {
		return agentCode;
	}

	public void setAgentCode(String agentCode) {
		this.agentCode = agentCode;
	}

	public String getCountryCode() {
		return countryCode;
	}

	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public String getDesignationCode() {
		return designationCode;
	}

	public void setDesignationCode(String designationCode) {
		this.designationCode = designationCode;
	}

	public String getCostCenter() {
		return costCenter;
	}

	public void setCostCenter(String costCenter) {
		this.costCenter = costCenter;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getQuantityGO() {
		return quantityGO;
	}

	public void setQuantityGO(String quantityGO) {
		this.quantityGO = quantityGO;
	}

	public String getQuantityFO() {
		return quantityFO;
	}

	public void setQuantityFO(String quantityFO) {
		this.quantityFO = quantityFO;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	@AuditLoggable(fieldName = "expense_code", displayName = "Expense")
	public String getExpense() {
		return expense;
	}

	public void setExpense(String expense) {
		this.expense = expense;
	}

	public String getExpenseDesc() {
		return expenseDesc;
	}

	public void setExpenseDesc(String expenseDesc) {
		this.expenseDesc = expenseDesc;
	}

	public int getDtlSeqId() {
		return dtlSeqId;
	}

	public void setDtlSeqId(int dtlSeqId) {
		this.dtlSeqId = dtlSeqId;
	}

	public Double getServiceTax() {
		return serviceTax;
	}

	public void setServiceTax(Double serviceTax) {
		this.serviceTax = serviceTax;
	}

	public Double getSwachhBharatTax() {
		return swachhBharatTax;
	}

	public void setSwachhBharatTax(Double swachhBharatTax) {
		this.swachhBharatTax = swachhBharatTax;
	}

	public Double getKrishiKalyanTax() {
		return krishiKalyanTax;
	}

	public void setKrishiKalyanTax(Double krishiKalyanTax) {
		this.krishiKalyanTax = krishiKalyanTax;
	}

	public Double getTcTax() {
		return tcTax;
	}

	public void setTcTax(Double tcTax) {
		this.tcTax = tcTax;
	}

	public Double getBcTax() {
		return bcTax;
	}

	public void setBcTax(Double bcTax) {
		this.bcTax = bcTax;
	}

	public Double getiGST() {
		return iGST;
	}

	public void setiGST(Double iGST) {
		this.iGST = iGST;
	}

	public Double getsGST() {
		return sGST;
	}

	public void setsGST(Double sGST) {
		this.sGST = sGST;
	}

	public Double getcGST() {
		return cGST;
	}

	public void setcGST(Double cGST) {
		this.cGST = cGST;
	}

	public Boolean getIsInterState() {
		return isInterState;
	}

	public void setIsInterState(Boolean isInterState) {
		this.isInterState = isInterState;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Double getActualbcAmount() {
		return actualbcAmount;
	}

	public void setActualbcAmount(Double actualbcAmount) {
		this.actualbcAmount = actualbcAmount;
	}

	public Double getActualtcAmount() {
		return actualtcAmount;
	}

	public void setActualtcAmount(Double actualtcAmount) {
		this.actualtcAmount = actualtcAmount;
	}

	public String getExpenseTypeOpr() {
		return expenseTypeOpr;
	}

	public void setExpenseTypeOpr(String expenseTypeOpr) {
		this.expenseTypeOpr = expenseTypeOpr;
	}

	public String getExpenseDescOpr() {
		return expenseDescOpr;
	}

	public void setExpenseDescOpr(String expenseDescOpr) {
		this.expenseDescOpr = expenseDescOpr;
	}

	public String getExpenseOpr() {
		return expenseOpr;
	}

	public void setExpenseOpr(String expenseOpr) {
		this.expenseOpr = expenseOpr;
	}

	public String getAcctTypeOpr() {
		return acctTypeOpr;
	}

	public void setAcctTypeOpr(String acctTypeOpr) {
		this.acctTypeOpr = acctTypeOpr;
	}

	public String getInvoiceNoOpr() {
		return invoiceNoOpr;
	}

	public void setInvoiceNoOpr(String invoiceNoOpr) {
		this.invoiceNoOpr = invoiceNoOpr;
	}

	public String getRefIdOpr() {
		return refIdOpr;
	}

	public void setRefIdOpr(String refIdOpr) {
		this.refIdOpr = refIdOpr;
	}

	public int getSiNoOpr() {
		return siNoOpr;
	}

	public void setSiNoOpr(int siNoOpr) {
		this.siNoOpr = siNoOpr;
	}

	public int getDtlSeqIdOpr() {
		return dtlSeqIdOpr;
	}

	public void setDtlSeqIdOpr(int dtlSeqIdOpr) {
		this.dtlSeqIdOpr = dtlSeqIdOpr;
	}

	public String getAccountHeadCodeOpr() {
		return accountHeadCodeOpr;
	}

	public void setAccountHeadCodeOpr(String accountHeadCodeOpr) {
		this.accountHeadCodeOpr = accountHeadCodeOpr;
	}

	public String getShortDetailOpr() {
		return shortDetailOpr;
	}

	public void setShortDetailOpr(String shortDetailOpr) {
		this.shortDetailOpr = shortDetailOpr;
	}

	public String getCurrencyOpr() {
		return currencyOpr;
	}

	public void setCurrencyOpr(String currencyOpr) {
		this.currencyOpr = currencyOpr;
	}

	public String getVesselNameOpr() {
		return vesselNameOpr;
	}

	public void setVesselNameOpr(String vesselNameOpr) {
		this.vesselNameOpr = vesselNameOpr;
	}

	public String getSectorNameOpr() {
		return sectorNameOpr;
	}

	public void setSectorNameOpr(String sectorNameOpr) {
		this.sectorNameOpr = sectorNameOpr;
	}

	public String getSubGrpCodeOpr() {
		return subGrpCodeOpr;
	}

	public void setSubGrpCodeOpr(String subGrpCodeOpr) {
		this.subGrpCodeOpr = subGrpCodeOpr;
	}

	public String getSubAccountCodeOpr() {
		return subAccountCodeOpr;
	}

	public void setSubAccountCodeOpr(String subAccountCodeOpr) {
		this.subAccountCodeOpr = subAccountCodeOpr;
	}

	public double getExchangeRateOpr() {
		return exchangeRateOpr;
	}

	public void setExchangeRateOpr(double exchangeRateOpr) {
		this.exchangeRateOpr = exchangeRateOpr;
	}

	public double getBcAmountOpr() {
		return bcAmountOpr;
	}

	public void setBcAmountOpr(double bcAmountOpr) {
		this.bcAmountOpr = bcAmountOpr;
	}

	public double getTcAmountOpr() {
		return tcAmountOpr;
	}

	public void setTcAmountOpr(double tcAmountOpr) {
		this.tcAmountOpr = tcAmountOpr;
	}

	public String getAccountHeadNameOpr() {
		return accountHeadNameOpr;
	}

	public void setAccountHeadNameOpr(String accountHeadNameOpr) {
		this.accountHeadNameOpr = accountHeadNameOpr;
	}

	public String getSubGroupNameOpr() {
		return subGroupNameOpr;
	}

	public void setSubGroupNameOpr(String subGroupNameOpr) {
		this.subGroupNameOpr = subGroupNameOpr;
	}

	public String getSubAccountNameOpr() {
		return subAccountNameOpr;
	}

	public void setSubAccountNameOpr(String subAccountNameOpr) {
		this.subAccountNameOpr = subAccountNameOpr;
	}

	public String getVoyageCodeOpr() {
		return voyageCodeOpr;
	}

	public void setVoyageCodeOpr(String voyageCodeOpr) {
		this.voyageCodeOpr = voyageCodeOpr;
	}

	public String getVesselCodeOpr() {
		return vesselCodeOpr;
	}

	public void setVesselCodeOpr(String vesselCodeOpr) {
		this.vesselCodeOpr = vesselCodeOpr;
	}

	public String getSectorCodeOpr() {
		return sectorCodeOpr;
	}

	public void setSectorCodeOpr(String sectorCodeOpr) {
		this.sectorCodeOpr = sectorCodeOpr;
	}

	public String getEmployeeCodeOpr() {
		return employeeCodeOpr;
	}

	public void setEmployeeCodeOpr(String employeeCodeOpr) {
		this.employeeCodeOpr = employeeCodeOpr;
	}

	public String getPortCodeOpr() {
		return portCodeOpr;
	}

	public void setPortCodeOpr(String portCodeOpr) {
		this.portCodeOpr = portCodeOpr;
	}

	public String getPortSequenceOpr() {
		return portSequenceOpr;
	}

	public void setPortSequenceOpr(String portSequenceOpr) {
		this.portSequenceOpr = portSequenceOpr;
	}

	public String getDepartmentCodeOpr() {
		return departmentCodeOpr;
	}

	public void setDepartmentCodeOpr(String departmentCodeOpr) {
		this.departmentCodeOpr = departmentCodeOpr;
	}

	public String getAgentCodeOpr() {
		return agentCodeOpr;
	}

	public void setAgentCodeOpr(String agentCodeOpr) {
		this.agentCodeOpr = agentCodeOpr;
	}

	public String getCountryCodeOpr() {
		return countryCodeOpr;
	}

	public void setCountryCodeOpr(String countryCodeOpr) {
		this.countryCodeOpr = countryCodeOpr;
	}

	public String getCustomerCodeOpr() {
		return customerCodeOpr;
	}

	public void setCustomerCodeOpr(String customerCodeOpr) {
		this.customerCodeOpr = customerCodeOpr;
	}

	public String getSupplierCodeOpr() {
		return supplierCodeOpr;
	}

	public void setSupplierCodeOpr(String supplierCodeOpr) {
		this.supplierCodeOpr = supplierCodeOpr;
	}

	public String getDesignationCodeOpr() {
		return designationCodeOpr;
	}

	public void setDesignationCodeOpr(String designationCodeOpr) {
		this.designationCodeOpr = designationCodeOpr;
	}

	public String getCostCenterOpr() {
		return costCenterOpr;
	}

	public void setCostCenterOpr(String costCenterOpr) {
		this.costCenterOpr = costCenterOpr;
	}

	public String getCompanyCodeOpr() {
		return companyCodeOpr;
	}

	public void setCompanyCodeOpr(String companyCodeOpr) {
		this.companyCodeOpr = companyCodeOpr;
	}

	public String getQuantityGOOpr() {
		return quantityGOOpr;
	}

	public void setQuantityGOOpr(String quantityGOOpr) {
		this.quantityGOOpr = quantityGOOpr;
	}

	public String getQuantityFOOpr() {
		return quantityFOOpr;
	}

	public void setQuantityFOOpr(String quantityFOOpr) {
		this.quantityFOOpr = quantityFOOpr;
	}

	public Double getServiceTaxOpr() {
		return serviceTaxOpr;
	}

	public void setServiceTaxOpr(Double serviceTaxOpr) {
		this.serviceTaxOpr = serviceTaxOpr;
	}

	public Double getSwachhBharatTaxOpr() {
		return swachhBharatTaxOpr;
	}

	public void setSwachhBharatTaxOpr(Double swachhBharatTaxOpr) {
		this.swachhBharatTaxOpr = swachhBharatTaxOpr;
	}

	public Double getKrishiKalyanTaxOpr() {
		return krishiKalyanTaxOpr;
	}

	public void setKrishiKalyanTaxOpr(Double krishiKalyanTaxOpr) {
		this.krishiKalyanTaxOpr = krishiKalyanTaxOpr;
	}

	public Double getTcTaxOpr() {
		return tcTaxOpr;
	}

	public void setTcTaxOpr(Double tcTaxOpr) {
		this.tcTaxOpr = tcTaxOpr;
	}

	public Double getBcTaxOpr() {
		return bcTaxOpr;
	}

	public void setBcTaxOpr(Double bcTaxOpr) {
		this.bcTaxOpr = bcTaxOpr;
	}

	public Double getiGSTOpr() {
		return iGSTOpr;
	}

	public void setiGSTOpr(Double iGSTOpr) {
		this.iGSTOpr = iGSTOpr;
	}

	public Double getsGSTOpr() {
		return sGSTOpr;
	}

	public void setsGSTOpr(Double sGSTOpr) {
		this.sGSTOpr = sGSTOpr;
	}

	public Double getcGSTOpr() {
		return cGSTOpr;
	}

	public void setcGSTOpr(Double cGSTOpr) {
		this.cGSTOpr = cGSTOpr;
	}

	public Boolean getIsInterStateOpr() {
		return isInterStateOpr;
	}

	public void setIsInterStateOpr(Boolean isInterStateOpr) {
		this.isInterStateOpr = isInterStateOpr;
	}

	public Double getActualbcAmountOpr() {
		return actualbcAmountOpr;
	}

	public void setActualbcAmountOpr(Double actualbcAmountOpr) {
		this.actualbcAmountOpr = actualbcAmountOpr;
	}

	public Double getActualtcAmountOpr() {
		return actualtcAmountOpr;
	}

	public void setActualtcAmountOpr(Double actualtcAmountOpr) {
		this.actualtcAmountOpr = actualtcAmountOpr;
	}

	public String getChkIndTaxOpr() {
		return chkIndTaxOpr;
	}

	public void setChkIndTaxOpr(String chkIndTaxOpr) {
		this.chkIndTaxOpr = chkIndTaxOpr;
	}

	public String getStatusOpr() {
		return statusOpr;
	}

	public void setStatusOpr(String statusOpr) {
		this.statusOpr = statusOpr;
	}

	public boolean isSelect() {
		return select;
	}

	public void setSelect(boolean select) {
		this.select = select;
	}

	public double getMty_imports_rate() {
		return mty_imports_rate;
	}

	public void setMty_imports_rate(double mty_imports_rate) {
		this.mty_imports_rate = mty_imports_rate;
	}

	public double getMty_exports_rate() {
		return mty_exports_rate;
	}

	public void setMty_exports_rate(double mty_exports_rate) {
		this.mty_exports_rate = mty_exports_rate;
	}

	public double getLaden_imports_rate() {
		return laden_imports_rate;
	}

	public void setLaden_imports_rate(double laden_imports_rate) {
		this.laden_imports_rate = laden_imports_rate;
	}

	public double getLaden_exports_rate() {
		return laden_exports_rate;
	}

	public void setLaden_exports_rate(double laden_exports_rate) {
		this.laden_exports_rate = laden_exports_rate;
	}

	public double getMty_imports() {
		return mty_imports;
	}

	public void setMty_imports(double mty_imports) {
		this.mty_imports = mty_imports;
	}

	public double getMty_exports() {
		return mty_exports;
	}

	public void setMty_exports(double mty_exports) {
		this.mty_exports = mty_exports;
	}

	public double getLaden_imports() {
		return laden_imports;
	}

	public void setLaden_imports(double laden_imports) {
		this.laden_imports = laden_imports;
	}

	public double getLaden_exports() {
		return laden_exports;
	}

	public void setLaden_exports(double laden_exports) {
		this.laden_exports = laden_exports;
	}

	public double getTotal_mty_imports() {
		return total_mty_imports;
	}

	public void setTotal_mty_imports(double total_mty_imports) {
		this.total_mty_imports = total_mty_imports;
	}

	public double getTotal_mty_exports() {
		return total_mty_exports;
	}

	public void setTotal_mty_exports(double total_mty_exports) {
		this.total_mty_exports = total_mty_exports;
	}

	public double getTotal_laden_imports() {
		return total_laden_imports;
	}

	public void setTotal_laden_imports(double total_laden_imports) {
		this.total_laden_imports = total_laden_imports;
	}

	public double getTotal_laden_exports() {
		return total_laden_exports;
	}

	public void setTotal_laden_exports(double total_laden_exports) {
		this.total_laden_exports = total_laden_exports;
	}

	public double getBoxcommission() {
		return boxcommission;
	}

	public void setBoxcommission(double boxcommission) {
		this.boxcommission = boxcommission;
	}

	public boolean isRowDisabled() {
		return rowDisabled;
	}

	public void setRowDisabled(boolean rowDisabled) {
		this.rowDisabled = rowDisabled;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getRemarksOpr() {
		return remarksOpr;
	}

	public void setRemarksOpr(String remarksOpr) {
		this.remarksOpr = remarksOpr;
	}

	public double getLaden_exports_rate20() {
		return laden_exports_rate20;
	}

	public void setLaden_exports_rate20(double laden_exports_rate20) {
		this.laden_exports_rate20 = laden_exports_rate20;
	}

	public double getLaden_exports_rate40() {
		return laden_exports_rate40;
	}

	public void setLaden_exports_rate40(double laden_exports_rate40) {
		this.laden_exports_rate40 = laden_exports_rate40;
	}

	public double getLaden_exports20() {
		return laden_exports20;
	}

	public void setLaden_exports20(double laden_exports20) {
		this.laden_exports20 = laden_exports20;
	}

	public double getLaden_exports40() {
		return laden_exports40;
	}

	public void setLaden_exports40(double laden_exports40) {
		this.laden_exports40 = laden_exports40;
	}

	public double getTotal_laden_exports20() {
		return total_laden_exports20;
	}

	public void setTotal_laden_exports20(double total_laden_exports20) {
		this.total_laden_exports20 = total_laden_exports20;
	}

	public double getTotal_laden_exports40() {
		return total_laden_exports40;
	}

	public void setTotal_laden_exports40(double total_laden_exports40) {
		this.total_laden_exports40 = total_laden_exports40;
	}

	public double getMty_import20() {
		return mty_import20;
	}

	public void setMty_import20(double mty_import20) {
		this.mty_import20 = mty_import20;
	}

	public double getMty_import40() {
		return mty_import40;
	}

	public void setMty_import40(double mty_import40) {
		this.mty_import40 = mty_import40;
	}

	public double getMty_export20() {
		return mty_export20;
	}

	public void setMty_export20(double mty_export20) {
		this.mty_export20 = mty_export20;
	}

	public double getMty_export40() {
		return mty_export40;
	}

	public void setMty_export40(double mty_export40) {
		this.mty_export40 = mty_export40;
	}

	public double getLaden_import20() {
		return laden_import20;
	}

	public void setLaden_import20(double laden_import20) {
		this.laden_import20 = laden_import20;
	}

	public double getLaden_import40() {
		return laden_import40;
	}

	public void setLaden_import40(double laden_import40) {
		this.laden_import40 = laden_import40;
	}

	public double getTotal_mty_import20() {
		return total_mty_import20;
	}

	public void setTotal_mty_import20(double total_mty_import20) {
		this.total_mty_import20 = total_mty_import20;
	}

	public double getTotal_mty_import40() {
		return total_mty_import40;
	}

	public void setTotal_mty_import40(double total_mty_import40) {
		this.total_mty_import40 = total_mty_import40;
	}

	public double getTotal_mty_export20() {
		return total_mty_export20;
	}

	public void setTotal_mty_export20(double total_mty_export20) {
		this.total_mty_export20 = total_mty_export20;
	}

	public double getTotal_mty_export40() {
		return total_mty_export40;
	}

	public void setTotal_mty_export40(double total_mty_export40) {
		this.total_mty_export40 = total_mty_export40;
	}

	public double getTotal_laden_import20() {
		return total_laden_import20;
	}

	public void setTotal_laden_import20(double total_laden_import20) {
		this.total_laden_import20 = total_laden_import20;
	}

	public double getTotal_laden_import40() {
		return total_laden_import40;
	}

	public void setTotal_laden_import40(double total_laden_import40) {
		this.total_laden_import40 = total_laden_import40;
	}

	public double getM20R() {
		return m20R;
	}

	public void setM20R(double m20r) {
		m20R = m20r;
	}

	public double getM40R() {
		return m40R;
	}

	public void setM40R(double m40r) {
		m40R = m40r;
	}

	public double getM45R() {
		return m45R;
	}

	public void setM45R(double m45r) {
		m45R = m45r;
	}

	public double getD20R() {
		return d20R;
	}

	public void setD20R(double d20r) {
		d20R = d20r;
	}

	public double getD40R() {
		return d40R;
	}

	public void setD40R(double d40r) {
		d40R = d40r;
	}

	public double getD45R() {
		return d45R;
	}

	public void setD45R(double d45r) {
		d45R = d45r;
	}

	public double getR20R() {
		return r20R;
	}

	public void setR20R(double r20r) {
		r20R = r20r;
	}

	public double getR40R() {
		return r40R;
	}

	public void setR40R(double r40r) {
		r40R = r40r;
	}

	public double getOog20R() {
		return oog20R;
	}

	public void setOog20R(double oog20r) {
		oog20R = oog20r;
	}

	public double getOog40R() {
		return oog40R;
	}

	public void setOog40R(double oog40r) {
		oog40R = oog40r;
	}

	public double getImco_20R() {
		return imco_20R;
	}

	public void setImco_20R(double imco_20r) {
		imco_20R = imco_20r;
	}

	public double getImco_40R() {
		return imco_40R;
	}

	public void setImco_40R(double imco_40r) {
		imco_40R = imco_40r;
	}

	public double getFlexi_20R() {
		return flexi_20R;
	}

	public void setFlexi_20R(double flexi_20r) {
		flexi_20R = flexi_20r;
	}

	public double getFlexi_40R() {
		return flexi_40R;
	}

	public void setFlexi_40R(double flexi_40r) {
		flexi_40R = flexi_40r;
	}

	public double getDi20R() {
		return di20R;
	}

	public void setDi20R(double di20r) {
		di20R = di20r;
	}

	public double getDi40R() {
		return di40R;
	}

	public void setDi40R(double di40r) {
		di40R = di40r;
	}

	public double getM20C() {
		return m20C;
	}

	public void setM20C(double m20c) {
		m20C = m20c;
	}

	public double getM40C() {
		return m40C;
	}

	public void setM40C(double m40c) {
		m40C = m40c;
	}

	public double getM45C() {
		return m45C;
	}

	public void setM45C(double m45c) {
		m45C = m45c;
	}

	public double getD20C() {
		return d20C;
	}

	public void setD20C(double d20c) {
		d20C = d20c;
	}

	public double getD40C() {
		return d40C;
	}

	public void setD40C(double d40c) {
		d40C = d40c;
	}

	public double getD45C() {
		return d45C;
	}

	public void setD45C(double d45c) {
		d45C = d45c;
	}

	public double getR20C() {
		return r20C;
	}

	public void setR20C(double r20c) {
		r20C = r20c;
	}

	public double getR40C() {
		return r40C;
	}

	public void setR40C(double r40c) {
		r40C = r40c;
	}

	public double getOog20C() {
		return oog20C;
	}

	public void setOog20C(double oog20c) {
		oog20C = oog20c;
	}

	public double getOog40C() {
		return oog40C;
	}

	public void setOog40C(double oog40c) {
		oog40C = oog40c;
	}

	public double getImco_20C() {
		return imco_20C;
	}

	public void setImco_20C(double imco_20c) {
		imco_20C = imco_20c;
	}

	public double getImco_40C() {
		return imco_40C;
	}

	public void setImco_40C(double imco_40c) {
		imco_40C = imco_40c;
	}

	public double getFlexi_20C() {
		return flexi_20C;
	}

	public void setFlexi_20C(double flexi_20c) {
		flexi_20C = flexi_20c;
	}

	public double getFlexi_40C() {
		return flexi_40C;
	}

	public void setFlexi_40C(double flexi_40c) {
		flexi_40C = flexi_40c;
	}

	public double getDi20C() {
		return di20C;
	}

	public void setDi20C(double di20c) {
		di20C = di20c;
	}

	public double getDi40C() {
		return di40C;
	}

	public void setDi40C(double di40c) {
		di40C = di40c;
	}

	public double getM20A() {
		return m20A;
	}

	public void setM20A(double m20a) {
		m20A = m20a;
	}

	public double getM40A() {
		return m40A;
	}

	public void setM40A(double m40a) {
		m40A = m40a;
	}

	public double getM45A() {
		return m45A;
	}

	public void setM45A(double m45a) {
		m45A = m45a;
	}

	public double getD20A() {
		return d20A;
	}

	public void setD20A(double d20a) {
		d20A = d20a;
	}

	public double getD40A() {
		return d40A;
	}

	public void setD40A(double d40a) {
		d40A = d40a;
	}

	public double getD45A() {
		return d45A;
	}

	public void setD45A(double d45a) {
		d45A = d45a;
	}

	public double getR20A() {
		return r20A;
	}

	public void setR20A(double r20a) {
		r20A = r20a;
	}

	public double getR40A() {
		return r40A;
	}

	public void setR40A(double r40a) {
		r40A = r40a;
	}

	public double getOog20A() {
		return oog20A;
	}

	public void setOog20A(double oog20a) {
		oog20A = oog20a;
	}

	public double getOog40A() {
		return oog40A;
	}

	public void setOog40A(double oog40a) {
		oog40A = oog40a;
	}

	public double getImco_20A() {
		return imco_20A;
	}

	public void setImco_20A(double imco_20a) {
		imco_20A = imco_20a;
	}

	public double getImco_40A() {
		return imco_40A;
	}

	public void setImco_40A(double imco_40a) {
		imco_40A = imco_40a;
	}

	public double getFlexi_20A() {
		return flexi_20A;
	}

	public void setFlexi_20A(double flexi_20a) {
		flexi_20A = flexi_20a;
	}

	public double getFlexi_40A() {
		return flexi_40A;
	}

	public void setFlexi_40A(double flexi_40a) {
		flexi_40A = flexi_40a;
	}

	public double getDi20A() {
		return di20A;
	}

	public void setDi20A(double di20a) {
		di20A = di20a;
	}

	public double getDi40A() {
		return di40A;
	}

	public void setDi40A(double di40a) {
		di40A = di40a;
	}

	public double getM20RD() {
		return m20RD;
	}

	public void setM20RD(double m20rd) {
		m20RD = m20rd;
	}

	public double getM40RD() {
		return m40RD;
	}

	public void setM40RD(double m40rd) {
		m40RD = m40rd;
	}

	public double getM45RD() {
		return m45RD;
	}

	public void setM45RD(double m45rd) {
		m45RD = m45rd;
	}

	public double getD20RD() {
		return d20RD;
	}

	public void setD20RD(double d20rd) {
		d20RD = d20rd;
	}

	public double getD40RD() {
		return d40RD;
	}

	public void setD40RD(double d40rd) {
		d40RD = d40rd;
	}

	public double getD45RD() {
		return d45RD;
	}

	public void setD45RD(double d45rd) {
		d45RD = d45rd;
	}

	public double getR20RD() {
		return r20RD;
	}

	public void setR20RD(double r20rd) {
		r20RD = r20rd;
	}

	public double getR40RD() {
		return r40RD;
	}

	public void setR40RD(double r40rd) {
		r40RD = r40rd;
	}

	public double getOog20RD() {
		return oog20RD;
	}

	public void setOog20RD(double oog20rd) {
		oog20RD = oog20rd;
	}

	public double getOog40RD() {
		return oog40RD;
	}

	public void setOog40RD(double oog40rd) {
		oog40RD = oog40rd;
	}

	public double getImco_20RD() {
		return imco_20RD;
	}

	public void setImco_20RD(double imco_20rd) {
		imco_20RD = imco_20rd;
	}

	public double getImco_40RD() {
		return imco_40RD;
	}

	public void setImco_40RD(double imco_40rd) {
		imco_40RD = imco_40rd;
	}

	public double getFlexi_20RD() {
		return flexi_20RD;
	}

	public void setFlexi_20RD(double flexi_20rd) {
		flexi_20RD = flexi_20rd;
	}

	public double getFlexi_40RD() {
		return flexi_40RD;
	}

	public void setFlexi_40RD(double flexi_40rd) {
		flexi_40RD = flexi_40rd;
	}

	public double getDi20RD() {
		return di20RD;
	}

	public void setDi20RD(double di20rd) {
		di20RD = di20rd;
	}

	public double getDi40RD() {
		return di40RD;
	}

	public void setDi40RD(double di40rd) {
		di40RD = di40rd;
	}

	public double getM20CD() {
		return m20CD;
	}

	public void setM20CD(double m20cd) {
		m20CD = m20cd;
	}

	public double getM40CD() {
		return m40CD;
	}

	public void setM40CD(double m40cd) {
		m40CD = m40cd;
	}

	public double getM45CD() {
		return m45CD;
	}

	public void setM45CD(double m45cd) {
		m45CD = m45cd;
	}

	public double getD20CD() {
		return d20CD;
	}

	public void setD20CD(double d20cd) {
		d20CD = d20cd;
	}

	public double getD40CD() {
		return d40CD;
	}

	public void setD40CD(double d40cd) {
		d40CD = d40cd;
	}

	public double getD45CD() {
		return d45CD;
	}

	public void setD45CD(double d45cd) {
		d45CD = d45cd;
	}

	public double getR20CD() {
		return r20CD;
	}

	public void setR20CD(double r20cd) {
		r20CD = r20cd;
	}

	public double getR40CD() {
		return r40CD;
	}

	public void setR40CD(double r40cd) {
		r40CD = r40cd;
	}

	public double getOog20CD() {
		return oog20CD;
	}

	public void setOog20CD(double oog20cd) {
		oog20CD = oog20cd;
	}

	public double getOog40CD() {
		return oog40CD;
	}

	public void setOog40CD(double oog40cd) {
		oog40CD = oog40cd;
	}

	public double getImco_20CD() {
		return imco_20CD;
	}

	public void setImco_20CD(double imco_20cd) {
		imco_20CD = imco_20cd;
	}

	public double getImco_40CD() {
		return imco_40CD;
	}

	public void setImco_40CD(double imco_40cd) {
		imco_40CD = imco_40cd;
	}

	public double getFlexi_20CD() {
		return flexi_20CD;
	}

	public void setFlexi_20CD(double flexi_20cd) {
		flexi_20CD = flexi_20cd;
	}

	public double getFlexi_40CD() {
		return flexi_40CD;
	}

	public void setFlexi_40CD(double flexi_40cd) {
		flexi_40CD = flexi_40cd;
	}

	public double getDi20CD() {
		return di20CD;
	}

	public void setDi20CD(double di20cd) {
		di20CD = di20cd;
	}

	public double getDi40CD() {
		return di40CD;
	}

	public void setDi40CD(double di40cd) {
		di40CD = di40cd;
	}

	public double getM20AD() {
		return m20AD;
	}

	public void setM20AD(double m20ad) {
		m20AD = m20ad;
	}

	public double getM40AD() {
		return m40AD;
	}

	public void setM40AD(double m40ad) {
		m40AD = m40ad;
	}

	public double getM45AD() {
		return m45AD;
	}

	public void setM45AD(double m45ad) {
		m45AD = m45ad;
	}

	public double getD20AD() {
		return d20AD;
	}

	public void setD20AD(double d20ad) {
		d20AD = d20ad;
	}

	public double getD40AD() {
		return d40AD;
	}

	public void setD40AD(double d40ad) {
		d40AD = d40ad;
	}

	public double getD45AD() {
		return d45AD;
	}

	public void setD45AD(double d45ad) {
		d45AD = d45ad;
	}

	public double getR20AD() {
		return r20AD;
	}

	public void setR20AD(double r20ad) {
		r20AD = r20ad;
	}

	public double getR40AD() {
		return r40AD;
	}

	public void setR40AD(double r40ad) {
		r40AD = r40ad;
	}

	public double getOog20AD() {
		return oog20AD;
	}

	public void setOog20AD(double oog20ad) {
		oog20AD = oog20ad;
	}

	public double getOog40AD() {
		return oog40AD;
	}

	public void setOog40AD(double oog40ad) {
		oog40AD = oog40ad;
	}

	public double getImco_20AD() {
		return imco_20AD;
	}

	public void setImco_20AD(double imco_20ad) {
		imco_20AD = imco_20ad;
	}

	public double getImco_40AD() {
		return imco_40AD;
	}

	public void setImco_40AD(double imco_40ad) {
		imco_40AD = imco_40ad;
	}

	public double getFlexi_20AD() {
		return flexi_20AD;
	}

	public void setFlexi_20AD(double flexi_20ad) {
		flexi_20AD = flexi_20ad;
	}

	public double getFlexi_40AD() {
		return flexi_40AD;
	}

	public void setFlexi_40AD(double flexi_40ad) {
		flexi_40AD = flexi_40ad;
	}

	public double getDi20AD() {
		return di20AD;
	}

	public void setDi20AD(double di20ad) {
		di20AD = di20ad;
	}

	public double getDi40AD() {
		return di40AD;
	}

	public void setDi40AD(double di40ad) {
		di40AD = di40ad;
	}

	public String getImport_empty_basics_payment() {
		return import_empty_basics_payment;
	}

	public void setImport_empty_basics_payment(String import_empty_basics_payment) {
		this.import_empty_basics_payment = import_empty_basics_payment;
	}

	public String getExport_empty_basics_payment() {
		return export_empty_basics_payment;
	}

	public void setExport_empty_basics_payment(String export_empty_basics_payment) {
		this.export_empty_basics_payment = export_empty_basics_payment;
	}

	public String getImport_laden_basics_payment() {
		return import_laden_basics_payment;
	}

	public void setImport_laden_basics_payment(String import_laden_basics_payment) {
		this.import_laden_basics_payment = import_laden_basics_payment;
	}

	public String getExport_laden_basics_payment() {
		return export_laden_basics_payment;
	}

	public void setExport_laden_basics_payment(String export_laden_basics_payment) {
		this.export_laden_basics_payment = export_laden_basics_payment;
	}

	public double getMty_imports_rate40() {
		return mty_imports_rate40;
	}

	public void setMty_imports_rate40(double mty_imports_rate40) {
		this.mty_imports_rate40 = mty_imports_rate40;
	}

	public double getMty_exports_rate40() {
		return mty_exports_rate40;
	}

	public void setMty_exports_rate40(double mty_exports_rate40) {
		this.mty_exports_rate40 = mty_exports_rate40;
	}

	public double getLaden_imports_rate40() {
		return laden_imports_rate40;
	}

	public void setLaden_imports_rate40(double laden_imports_rate40) {
		this.laden_imports_rate40 = laden_imports_rate40;
	}

	public double getM20R1() {
		return m20R1;
	}

	public void setM20R1(double m20r1) {
		m20R1 = m20r1;
	}

	public double getM40R1() {
		return m40R1;
	}

	public void setM40R1(double m40r1) {
		m40R1 = m40r1;
	}

	public double getM45R1() {
		return m45R1;
	}

	public void setM45R1(double m45r1) {
		m45R1 = m45r1;
	}

	public double getD20R1() {
		return d20R1;
	}

	public void setD20R1(double d20r1) {
		d20R1 = d20r1;
	}

	public double getD40R1() {
		return d40R1;
	}

	public void setD40R1(double d40r1) {
		d40R1 = d40r1;
	}

	public double getD45R1() {
		return d45R1;
	}

	public void setD45R1(double d45r1) {
		d45R1 = d45r1;
	}

	public double getR20R1() {
		return r20R1;
	}

	public void setR20R1(double r20r1) {
		r20R1 = r20r1;
	}

	public double getR40R1() {
		return r40R1;
	}

	public void setR40R1(double r40r1) {
		r40R1 = r40r1;
	}

	public double getOog20R1() {
		return oog20R1;
	}

	public void setOog20R1(double oog20r1) {
		oog20R1 = oog20r1;
	}

	public double getOog40R1() {
		return oog40R1;
	}

	public void setOog40R1(double oog40r1) {
		oog40R1 = oog40r1;
	}

	public double getImco_20R1() {
		return imco_20R1;
	}

	public void setImco_20R1(double imco_20r1) {
		imco_20R1 = imco_20r1;
	}

	public double getImco_40R1() {
		return imco_40R1;
	}

	public void setImco_40R1(double imco_40r1) {
		imco_40R1 = imco_40r1;
	}

	public double getFlexi_20R1() {
		return flexi_20R1;
	}

	public void setFlexi_20R1(double flexi_20r1) {
		flexi_20R1 = flexi_20r1;
	}

	public double getFlexi_40R1() {
		return flexi_40R1;
	}

	public void setFlexi_40R1(double flexi_40r1) {
		flexi_40R1 = flexi_40r1;
	}

	public double getDi20R1() {
		return di20R1;
	}

	public void setDi20R1(double di20r1) {
		di20R1 = di20r1;
	}

	public double getDi40R1() {
		return di40R1;
	}

	public void setDi40R1(double di40r1) {
		di40R1 = di40r1;
	}

	public double getM20R2() {
		return m20R2;
	}

	public void setM20R2(double m20r2) {
		m20R2 = m20r2;
	}

	public double getM40R2() {
		return m40R2;
	}

	public void setM40R2(double m40r2) {
		m40R2 = m40r2;
	}

	public double getM45R2() {
		return m45R2;
	}

	public void setM45R2(double m45r2) {
		m45R2 = m45r2;
	}

	public double getD20R2() {
		return d20R2;
	}

	public void setD20R2(double d20r2) {
		d20R2 = d20r2;
	}

	public double getD40R2() {
		return d40R2;
	}

	public void setD40R2(double d40r2) {
		d40R2 = d40r2;
	}

	public double getD45R2() {
		return d45R2;
	}

	public void setD45R2(double d45r2) {
		d45R2 = d45r2;
	}

	public double getR20R2() {
		return r20R2;
	}

	public void setR20R2(double r20r2) {
		r20R2 = r20r2;
	}

	public double getR40R2() {
		return r40R2;
	}

	public void setR40R2(double r40r2) {
		r40R2 = r40r2;
	}

	public double getOog20R2() {
		return oog20R2;
	}

	public void setOog20R2(double oog20r2) {
		oog20R2 = oog20r2;
	}

	public double getOog40R2() {
		return oog40R2;
	}

	public void setOog40R2(double oog40r2) {
		oog40R2 = oog40r2;
	}

	public double getImco_20R2() {
		return imco_20R2;
	}

	public void setImco_20R2(double imco_20r2) {
		imco_20R2 = imco_20r2;
	}

	public double getImco_40R2() {
		return imco_40R2;
	}

	public void setImco_40R2(double imco_40r2) {
		imco_40R2 = imco_40r2;
	}

	public double getFlexi_20R2() {
		return flexi_20R2;
	}

	public void setFlexi_20R2(double flexi_20r2) {
		flexi_20R2 = flexi_20r2;
	}

	public double getFlexi_40R2() {
		return flexi_40R2;
	}

	public void setFlexi_40R2(double flexi_40r2) {
		flexi_40R2 = flexi_40r2;
	}

	public double getDi20R2() {
		return di20R2;
	}

	public void setDi20R2(double di20r2) {
		di20R2 = di20r2;
	}

	public double getDi40R2() {
		return di40R2;
	}

	public void setDi40R2(double di40r2) {
		di40R2 = di40r2;
	}

	public double getM20R3() {
		return m20R3;
	}

	public void setM20R3(double m20r3) {
		m20R3 = m20r3;
	}

	public double getM40R3() {
		return m40R3;
	}

	public void setM40R3(double m40r3) {
		m40R3 = m40r3;
	}

	public double getM45R3() {
		return m45R3;
	}

	public void setM45R3(double m45r3) {
		m45R3 = m45r3;
	}

	public double getD20R3() {
		return d20R3;
	}

	public void setD20R3(double d20r3) {
		d20R3 = d20r3;
	}

	public double getD40R3() {
		return d40R3;
	}

	public void setD40R3(double d40r3) {
		d40R3 = d40r3;
	}

	public double getD45R3() {
		return d45R3;
	}

	public void setD45R3(double d45r3) {
		d45R3 = d45r3;
	}

	public double getR20R3() {
		return r20R3;
	}

	public void setR20R3(double r20r3) {
		r20R3 = r20r3;
	}

	public double getR40R3() {
		return r40R3;
	}

	public void setR40R3(double r40r3) {
		r40R3 = r40r3;
	}

	public double getOog20R3() {
		return oog20R3;
	}

	public void setOog20R3(double oog20r3) {
		oog20R3 = oog20r3;
	}

	public double getOog40R3() {
		return oog40R3;
	}

	public void setOog40R3(double oog40r3) {
		oog40R3 = oog40r3;
	}

	public double getImco_20R3() {
		return imco_20R3;
	}

	public void setImco_20R3(double imco_20r3) {
		imco_20R3 = imco_20r3;
	}

	public double getImco_40R3() {
		return imco_40R3;
	}

	public void setImco_40R3(double imco_40r3) {
		imco_40R3 = imco_40r3;
	}

	public double getFlexi_20R3() {
		return flexi_20R3;
	}

	public void setFlexi_20R3(double flexi_20r3) {
		flexi_20R3 = flexi_20r3;
	}

	public double getFlexi_40R3() {
		return flexi_40R3;
	}

	public void setFlexi_40R3(double flexi_40r3) {
		flexi_40R3 = flexi_40r3;
	}

	public double getDi20R3() {
		return di20R3;
	}

	public void setDi20R3(double di20r3) {
		di20R3 = di20r3;
	}

	public double getDi40R3() {
		return di40R3;
	}

	public void setDi40R3(double di40r3) {
		di40R3 = di40r3;
	}

	public double getM20R4() {
		return m20R4;
	}

	public void setM20R4(double m20r4) {
		m20R4 = m20r4;
	}

	public double getM40R4() {
		return m40R4;
	}

	public void setM40R4(double m40r4) {
		m40R4 = m40r4;
	}

	public double getM45R4() {
		return m45R4;
	}

	public void setM45R4(double m45r4) {
		m45R4 = m45r4;
	}

	public double getD20R4() {
		return d20R4;
	}

	public void setD20R4(double d20r4) {
		d20R4 = d20r4;
	}

	public double getD40R4() {
		return d40R4;
	}

	public void setD40R4(double d40r4) {
		d40R4 = d40r4;
	}

	public double getD45R4() {
		return d45R4;
	}

	public void setD45R4(double d45r4) {
		d45R4 = d45r4;
	}

	public double getR20R4() {
		return r20R4;
	}

	public void setR20R4(double r20r4) {
		r20R4 = r20r4;
	}

	public double getR40R4() {
		return r40R4;
	}

	public void setR40R4(double r40r4) {
		r40R4 = r40r4;
	}

	public double getOog20R4() {
		return oog20R4;
	}

	public void setOog20R4(double oog20r4) {
		oog20R4 = oog20r4;
	}

	public double getOog40R4() {
		return oog40R4;
	}

	public void setOog40R4(double oog40r4) {
		oog40R4 = oog40r4;
	}

	public double getImco_20R4() {
		return imco_20R4;
	}

	public void setImco_20R4(double imco_20r4) {
		imco_20R4 = imco_20r4;
	}

	public double getImco_40R4() {
		return imco_40R4;
	}

	public void setImco_40R4(double imco_40r4) {
		imco_40R4 = imco_40r4;
	}

	public double getFlexi_20R4() {
		return flexi_20R4;
	}

	public void setFlexi_20R4(double flexi_20r4) {
		flexi_20R4 = flexi_20r4;
	}

	public double getFlexi_40R4() {
		return flexi_40R4;
	}

	public void setFlexi_40R4(double flexi_40r4) {
		flexi_40R4 = flexi_40r4;
	}

	public double getDi20R4() {
		return di20R4;
	}

	public void setDi20R4(double di20r4) {
		di20R4 = di20r4;
	}

	public double getDi40R4() {
		return di40R4;
	}

	public void setDi40R4(double di40r4) {
		di40R4 = di40r4;
	}

	public double getM20R5() {
		return m20R5;
	}

	public void setM20R5(double m20r5) {
		m20R5 = m20r5;
	}

	public double getM40R5() {
		return m40R5;
	}

	public void setM40R5(double m40r5) {
		m40R5 = m40r5;
	}

	public double getM45R5() {
		return m45R5;
	}

	public void setM45R5(double m45r5) {
		m45R5 = m45r5;
	}

	public double getD20R5() {
		return d20R5;
	}

	public void setD20R5(double d20r5) {
		d20R5 = d20r5;
	}

	public double getD40R5() {
		return d40R5;
	}

	public void setD40R5(double d40r5) {
		d40R5 = d40r5;
	}

	public double getD45R5() {
		return d45R5;
	}

	public void setD45R5(double d45r5) {
		d45R5 = d45r5;
	}

	public double getR20R5() {
		return r20R5;
	}

	public void setR20R5(double r20r5) {
		r20R5 = r20r5;
	}

	public double getR40R5() {
		return r40R5;
	}

	public void setR40R5(double r40r5) {
		r40R5 = r40r5;
	}

	public double getOog20R5() {
		return oog20R5;
	}

	public void setOog20R5(double oog20r5) {
		oog20R5 = oog20r5;
	}

	public double getOog40R5() {
		return oog40R5;
	}

	public void setOog40R5(double oog40r5) {
		oog40R5 = oog40r5;
	}

	public double getImco_20R5() {
		return imco_20R5;
	}

	public void setImco_20R5(double imco_20r5) {
		imco_20R5 = imco_20r5;
	}

	public double getImco_40R5() {
		return imco_40R5;
	}

	public void setImco_40R5(double imco_40r5) {
		imco_40R5 = imco_40r5;
	}

	public double getFlexi_20R5() {
		return flexi_20R5;
	}

	public void setFlexi_20R5(double flexi_20r5) {
		flexi_20R5 = flexi_20r5;
	}

	public double getFlexi_40R5() {
		return flexi_40R5;
	}

	public void setFlexi_40R5(double flexi_40r5) {
		flexi_40R5 = flexi_40r5;
	}

	public double getDi20R5() {
		return di20R5;
	}

	public void setDi20R5(double di20r5) {
		di20R5 = di20r5;
	}

	public double getDi40R5() {
		return di40R5;
	}

	public void setDi40R5(double di40r5) {
		di40R5 = di40r5;
	}

	public double getM20R6() {
		return m20R6;
	}

	public void setM20R6(double m20r6) {
		m20R6 = m20r6;
	}

	public double getM40R6() {
		return m40R6;
	}

	public void setM40R6(double m40r6) {
		m40R6 = m40r6;
	}

	public double getM45R6() {
		return m45R6;
	}

	public void setM45R6(double m45r6) {
		m45R6 = m45r6;
	}

	public double getD20R6() {
		return d20R6;
	}

	public void setD20R6(double d20r6) {
		d20R6 = d20r6;
	}

	public double getD40R6() {
		return d40R6;
	}

	public void setD40R6(double d40r6) {
		d40R6 = d40r6;
	}

	public double getD45R6() {
		return d45R6;
	}

	public void setD45R6(double d45r6) {
		d45R6 = d45r6;
	}

	public double getR20R6() {
		return r20R6;
	}

	public void setR20R6(double r20r6) {
		r20R6 = r20r6;
	}

	public double getR40R6() {
		return r40R6;
	}

	public void setR40R6(double r40r6) {
		r40R6 = r40r6;
	}

	public double getOog20R6() {
		return oog20R6;
	}

	public void setOog20R6(double oog20r6) {
		oog20R6 = oog20r6;
	}

	public double getOog40R6() {
		return oog40R6;
	}

	public void setOog40R6(double oog40r6) {
		oog40R6 = oog40r6;
	}

	public double getImco_20R6() {
		return imco_20R6;
	}

	public void setImco_20R6(double imco_20r6) {
		imco_20R6 = imco_20r6;
	}

	public double getImco_40R6() {
		return imco_40R6;
	}

	public void setImco_40R6(double imco_40r6) {
		imco_40R6 = imco_40r6;
	}

	public double getFlexi_20R6() {
		return flexi_20R6;
	}

	public void setFlexi_20R6(double flexi_20r6) {
		flexi_20R6 = flexi_20r6;
	}

	public double getFlexi_40R6() {
		return flexi_40R6;
	}

	public void setFlexi_40R6(double flexi_40r6) {
		flexi_40R6 = flexi_40r6;
	}

	public double getDi20R6() {
		return di20R6;
	}

	public void setDi20R6(double di20r6) {
		di20R6 = di20r6;
	}

	public double getDi40R6() {
		return di40R6;
	}

	public void setDi40R6(double di40r6) {
		di40R6 = di40r6;
	}

	public double getM20R7() {
		return m20R7;
	}

	public void setM20R7(double m20r7) {
		m20R7 = m20r7;
	}

	public double getM40R7() {
		return m40R7;
	}

	public void setM40R7(double m40r7) {
		m40R7 = m40r7;
	}

	public double getM45R7() {
		return m45R7;
	}

	public void setM45R7(double m45r7) {
		m45R7 = m45r7;
	}

	public double getD20R7() {
		return d20R7;
	}

	public void setD20R7(double d20r7) {
		d20R7 = d20r7;
	}

	public double getD40R7() {
		return d40R7;
	}

	public void setD40R7(double d40r7) {
		d40R7 = d40r7;
	}

	public double getD45R7() {
		return d45R7;
	}

	public void setD45R7(double d45r7) {
		d45R7 = d45r7;
	}

	public double getR20R7() {
		return r20R7;
	}

	public void setR20R7(double r20r7) {
		r20R7 = r20r7;
	}

	public double getR40R7() {
		return r40R7;
	}

	public void setR40R7(double r40r7) {
		r40R7 = r40r7;
	}

	public double getOog20R7() {
		return oog20R7;
	}

	public void setOog20R7(double oog20r7) {
		oog20R7 = oog20r7;
	}

	public double getOog40R7() {
		return oog40R7;
	}

	public void setOog40R7(double oog40r7) {
		oog40R7 = oog40r7;
	}

	public double getImco_20R7() {
		return imco_20R7;
	}

	public void setImco_20R7(double imco_20r7) {
		imco_20R7 = imco_20r7;
	}

	public double getImco_40R7() {
		return imco_40R7;
	}

	public void setImco_40R7(double imco_40r7) {
		imco_40R7 = imco_40r7;
	}

	public double getFlexi_20R7() {
		return flexi_20R7;
	}

	public void setFlexi_20R7(double flexi_20r7) {
		flexi_20R7 = flexi_20r7;
	}

	public double getFlexi_40R7() {
		return flexi_40R7;
	}

	public void setFlexi_40R7(double flexi_40r7) {
		flexi_40R7 = flexi_40r7;
	}

	public double getDi20R7() {
		return di20R7;
	}

	public void setDi20R7(double di20r7) {
		di20R7 = di20r7;
	}

	public double getDi40R7() {
		return di40R7;
	}

	public void setDi40R7(double di40r7) {
		di40R7 = di40r7;
	}

	public double getM20R8() {
		return m20R8;
	}

	public void setM20R8(double m20r8) {
		m20R8 = m20r8;
	}

	public double getM40R8() {
		return m40R8;
	}

	public void setM40R8(double m40r8) {
		m40R8 = m40r8;
	}

	public double getM45R8() {
		return m45R8;
	}

	public void setM45R8(double m45r8) {
		m45R8 = m45r8;
	}

	public double getD20R8() {
		return d20R8;
	}

	public void setD20R8(double d20r8) {
		d20R8 = d20r8;
	}

	public double getD40R8() {
		return d40R8;
	}

	public void setD40R8(double d40r8) {
		d40R8 = d40r8;
	}

	public double getD45R8() {
		return d45R8;
	}

	public void setD45R8(double d45r8) {
		d45R8 = d45r8;
	}

	public double getR20R8() {
		return r20R8;
	}

	public void setR20R8(double r20r8) {
		r20R8 = r20r8;
	}

	public double getR40R8() {
		return r40R8;
	}

	public void setR40R8(double r40r8) {
		r40R8 = r40r8;
	}

	public double getOog20R8() {
		return oog20R8;
	}

	public void setOog20R8(double oog20r8) {
		oog20R8 = oog20r8;
	}

	public double getOog40R8() {
		return oog40R8;
	}

	public void setOog40R8(double oog40r8) {
		oog40R8 = oog40r8;
	}

	public double getImco_20R8() {
		return imco_20R8;
	}

	public void setImco_20R8(double imco_20r8) {
		imco_20R8 = imco_20r8;
	}

	public double getImco_40R8() {
		return imco_40R8;
	}

	public void setImco_40R8(double imco_40r8) {
		imco_40R8 = imco_40r8;
	}

	public double getFlexi_20R8() {
		return flexi_20R8;
	}

	public void setFlexi_20R8(double flexi_20r8) {
		flexi_20R8 = flexi_20r8;
	}

	public double getFlexi_40R8() {
		return flexi_40R8;
	}

	public void setFlexi_40R8(double flexi_40r8) {
		flexi_40R8 = flexi_40r8;
	}

	public double getDi20R8() {
		return di20R8;
	}

	public void setDi20R8(double di20r8) {
		di20R8 = di20r8;
	}

	public double getDi40R8() {
		return di40R8;
	}

	public void setDi40R8(double di40r8) {
		di40R8 = di40r8;
	}

	public double getM20R9() {
		return m20R9;
	}

	public void setM20R9(double m20r9) {
		m20R9 = m20r9;
	}

	public double getM40R9() {
		return m40R9;
	}

	public void setM40R9(double m40r9) {
		m40R9 = m40r9;
	}

	public double getM45R9() {
		return m45R9;
	}

	public void setM45R9(double m45r9) {
		m45R9 = m45r9;
	}

	public double getD20R9() {
		return d20R9;
	}

	public void setD20R9(double d20r9) {
		d20R9 = d20r9;
	}

	public double getD40R9() {
		return d40R9;
	}

	public void setD40R9(double d40r9) {
		d40R9 = d40r9;
	}

	public double getD45R9() {
		return d45R9;
	}

	public void setD45R9(double d45r9) {
		d45R9 = d45r9;
	}

	public double getR20R9() {
		return r20R9;
	}

	public void setR20R9(double r20r9) {
		r20R9 = r20r9;
	}

	public double getR40R9() {
		return r40R9;
	}

	public void setR40R9(double r40r9) {
		r40R9 = r40r9;
	}

	public double getOog20R9() {
		return oog20R9;
	}

	public void setOog20R9(double oog20r9) {
		oog20R9 = oog20r9;
	}

	public double getOog40R9() {
		return oog40R9;
	}

	public void setOog40R9(double oog40r9) {
		oog40R9 = oog40r9;
	}

	public double getImco_20R9() {
		return imco_20R9;
	}

	public void setImco_20R9(double imco_20r9) {
		imco_20R9 = imco_20r9;
	}

	public double getImco_40R9() {
		return imco_40R9;
	}

	public void setImco_40R9(double imco_40r9) {
		imco_40R9 = imco_40r9;
	}

	public double getFlexi_20R9() {
		return flexi_20R9;
	}

	public void setFlexi_20R9(double flexi_20r9) {
		flexi_20R9 = flexi_20r9;
	}

	public double getFlexi_40R9() {
		return flexi_40R9;
	}

	public void setFlexi_40R9(double flexi_40r9) {
		flexi_40R9 = flexi_40r9;
	}

	public double getDi20R9() {
		return di20R9;
	}

	public void setDi20R9(double di20r9) {
		di20R9 = di20r9;
	}

	public double getDi40R9() {
		return di40R9;
	}

	public void setDi40R9(double di40r9) {
		di40R9 = di40r9;
	}

	public double getM20C1() {
		return m20C1;
	}

	public void setM20C1(double m20c1) {
		m20C1 = m20c1;
	}

	public double getM40C1() {
		return m40C1;
	}

	public void setM40C1(double m40c1) {
		m40C1 = m40c1;
	}

	public double getM45C1() {
		return m45C1;
	}

	public void setM45C1(double m45c1) {
		m45C1 = m45c1;
	}

	public double getD20C1() {
		return d20C1;
	}

	public void setD20C1(double d20c1) {
		d20C1 = d20c1;
	}

	public double getD40C1() {
		return d40C1;
	}

	public void setD40C1(double d40c1) {
		d40C1 = d40c1;
	}

	public double getD45C1() {
		return d45C1;
	}

	public void setD45C1(double d45c1) {
		d45C1 = d45c1;
	}

	public double getR20C1() {
		return r20C1;
	}

	public void setR20C1(double r20c1) {
		r20C1 = r20c1;
	}

	public double getR40C1() {
		return r40C1;
	}

	public void setR40C1(double r40c1) {
		r40C1 = r40c1;
	}

	public double getOog20C1() {
		return oog20C1;
	}

	public void setOog20C1(double oog20c1) {
		oog20C1 = oog20c1;
	}

	public double getOog40C1() {
		return oog40C1;
	}

	public void setOog40C1(double oog40c1) {
		oog40C1 = oog40c1;
	}

	public double getImco_20C1() {
		return imco_20C1;
	}

	public void setImco_20C1(double imco_20c1) {
		imco_20C1 = imco_20c1;
	}

	public double getImco_40C1() {
		return imco_40C1;
	}

	public void setImco_40C1(double imco_40c1) {
		imco_40C1 = imco_40c1;
	}

	public double getFlexi_20C1() {
		return flexi_20C1;
	}

	public void setFlexi_20C1(double flexi_20c1) {
		flexi_20C1 = flexi_20c1;
	}

	public double getFlexi_40C1() {
		return flexi_40C1;
	}

	public void setFlexi_40C1(double flexi_40c1) {
		flexi_40C1 = flexi_40c1;
	}

	public double getDi20C1() {
		return di20C1;
	}

	public void setDi20C1(double di20c1) {
		di20C1 = di20c1;
	}

	public double getDi40C1() {
		return di40C1;
	}

	public void setDi40C1(double di40c1) {
		di40C1 = di40c1;
	}

	public double getM20C2() {
		return m20C2;
	}

	public void setM20C2(double m20c2) {
		m20C2 = m20c2;
	}

	public double getM40C2() {
		return m40C2;
	}

	public void setM40C2(double m40c2) {
		m40C2 = m40c2;
	}

	public double getM45C2() {
		return m45C2;
	}

	public void setM45C2(double m45c2) {
		m45C2 = m45c2;
	}

	public double getD20C2() {
		return d20C2;
	}

	public void setD20C2(double d20c2) {
		d20C2 = d20c2;
	}

	public double getD40C2() {
		return d40C2;
	}

	public void setD40C2(double d40c2) {
		d40C2 = d40c2;
	}

	public double getD45C2() {
		return d45C2;
	}

	public void setD45C2(double d45c2) {
		d45C2 = d45c2;
	}

	public double getR20C2() {
		return r20C2;
	}

	public void setR20C2(double r20c2) {
		r20C2 = r20c2;
	}

	public double getR40C2() {
		return r40C2;
	}

	public void setR40C2(double r40c2) {
		r40C2 = r40c2;
	}

	public double getOog20C2() {
		return oog20C2;
	}

	public void setOog20C2(double oog20c2) {
		oog20C2 = oog20c2;
	}

	public double getOog40C2() {
		return oog40C2;
	}

	public void setOog40C2(double oog40c2) {
		oog40C2 = oog40c2;
	}

	public double getImco_20C2() {
		return imco_20C2;
	}

	public void setImco_20C2(double imco_20c2) {
		imco_20C2 = imco_20c2;
	}

	public double getImco_40C2() {
		return imco_40C2;
	}

	public void setImco_40C2(double imco_40c2) {
		imco_40C2 = imco_40c2;
	}

	public double getFlexi_20C2() {
		return flexi_20C2;
	}

	public void setFlexi_20C2(double flexi_20c2) {
		flexi_20C2 = flexi_20c2;
	}

	public double getFlexi_40C2() {
		return flexi_40C2;
	}

	public void setFlexi_40C2(double flexi_40c2) {
		flexi_40C2 = flexi_40c2;
	}

	public double getDi20C2() {
		return di20C2;
	}

	public void setDi20C2(double di20c2) {
		di20C2 = di20c2;
	}

	public double getDi40C2() {
		return di40C2;
	}

	public void setDi40C2(double di40c2) {
		di40C2 = di40c2;
	}

	public double getM20C3() {
		return m20C3;
	}

	public void setM20C3(double m20c3) {
		m20C3 = m20c3;
	}

	public double getM40C3() {
		return m40C3;
	}

	public void setM40C3(double m40c3) {
		m40C3 = m40c3;
	}

	public double getM45C3() {
		return m45C3;
	}

	public void setM45C3(double m45c3) {
		m45C3 = m45c3;
	}

	public double getD20C3() {
		return d20C3;
	}

	public void setD20C3(double d20c3) {
		d20C3 = d20c3;
	}

	public double getD40C3() {
		return d40C3;
	}

	public void setD40C3(double d40c3) {
		d40C3 = d40c3;
	}

	public double getD45C3() {
		return d45C3;
	}

	public void setD45C3(double d45c3) {
		d45C3 = d45c3;
	}

	public double getR20C3() {
		return r20C3;
	}

	public void setR20C3(double r20c3) {
		r20C3 = r20c3;
	}

	public double getR40C3() {
		return r40C3;
	}

	public void setR40C3(double r40c3) {
		r40C3 = r40c3;
	}

	public double getOog20C3() {
		return oog20C3;
	}

	public void setOog20C3(double oog20c3) {
		oog20C3 = oog20c3;
	}

	public double getOog40C3() {
		return oog40C3;
	}

	public void setOog40C3(double oog40c3) {
		oog40C3 = oog40c3;
	}

	public double getImco_20C3() {
		return imco_20C3;
	}

	public void setImco_20C3(double imco_20c3) {
		imco_20C3 = imco_20c3;
	}

	public double getImco_40C3() {
		return imco_40C3;
	}

	public void setImco_40C3(double imco_40c3) {
		imco_40C3 = imco_40c3;
	}

	public double getFlexi_20C3() {
		return flexi_20C3;
	}

	public void setFlexi_20C3(double flexi_20c3) {
		flexi_20C3 = flexi_20c3;
	}

	public double getFlexi_40C3() {
		return flexi_40C3;
	}

	public void setFlexi_40C3(double flexi_40c3) {
		flexi_40C3 = flexi_40c3;
	}

	public double getDi20C3() {
		return di20C3;
	}

	public void setDi20C3(double di20c3) {
		di20C3 = di20c3;
	}

	public double getDi40C3() {
		return di40C3;
	}

	public void setDi40C3(double di40c3) {
		di40C3 = di40c3;
	}

	public double getM20C4() {
		return m20C4;
	}

	public void setM20C4(double m20c4) {
		m20C4 = m20c4;
	}

	public double getM40C4() {
		return m40C4;
	}

	public void setM40C4(double m40c4) {
		m40C4 = m40c4;
	}

	public double getM45C4() {
		return m45C4;
	}

	public void setM45C4(double m45c4) {
		m45C4 = m45c4;
	}

	public double getD20C4() {
		return d20C4;
	}

	public void setD20C4(double d20c4) {
		d20C4 = d20c4;
	}

	public double getD40C4() {
		return d40C4;
	}

	public void setD40C4(double d40c4) {
		d40C4 = d40c4;
	}

	public double getD45C4() {
		return d45C4;
	}

	public void setD45C4(double d45c4) {
		d45C4 = d45c4;
	}

	public double getR20C4() {
		return r20C4;
	}

	public void setR20C4(double r20c4) {
		r20C4 = r20c4;
	}

	public double getR40C4() {
		return r40C4;
	}

	public void setR40C4(double r40c4) {
		r40C4 = r40c4;
	}

	public double getOog20C4() {
		return oog20C4;
	}

	public void setOog20C4(double oog20c4) {
		oog20C4 = oog20c4;
	}

	public double getOog40C4() {
		return oog40C4;
	}

	public void setOog40C4(double oog40c4) {
		oog40C4 = oog40c4;
	}

	public double getImco_20C4() {
		return imco_20C4;
	}

	public void setImco_20C4(double imco_20c4) {
		imco_20C4 = imco_20c4;
	}

	public double getImco_40C4() {
		return imco_40C4;
	}

	public void setImco_40C4(double imco_40c4) {
		imco_40C4 = imco_40c4;
	}

	public double getFlexi_20C4() {
		return flexi_20C4;
	}

	public void setFlexi_20C4(double flexi_20c4) {
		flexi_20C4 = flexi_20c4;
	}

	public double getFlexi_40C4() {
		return flexi_40C4;
	}

	public void setFlexi_40C4(double flexi_40c4) {
		flexi_40C4 = flexi_40c4;
	}

	public double getDi20C4() {
		return di20C4;
	}

	public void setDi20C4(double di20c4) {
		di20C4 = di20c4;
	}

	public double getDi40C4() {
		return di40C4;
	}

	public void setDi40C4(double di40c4) {
		di40C4 = di40c4;
	}

	public double getM20C5() {
		return m20C5;
	}

	public void setM20C5(double m20c5) {
		m20C5 = m20c5;
	}

	public double getM40C5() {
		return m40C5;
	}

	public void setM40C5(double m40c5) {
		m40C5 = m40c5;
	}

	public double getM45C5() {
		return m45C5;
	}

	public void setM45C5(double m45c5) {
		m45C5 = m45c5;
	}

	public double getD20C5() {
		return d20C5;
	}

	public void setD20C5(double d20c5) {
		d20C5 = d20c5;
	}

	public double getD40C5() {
		return d40C5;
	}

	public void setD40C5(double d40c5) {
		d40C5 = d40c5;
	}

	public double getD45C5() {
		return d45C5;
	}

	public void setD45C5(double d45c5) {
		d45C5 = d45c5;
	}

	public double getR20C5() {
		return r20C5;
	}

	public void setR20C5(double r20c5) {
		r20C5 = r20c5;
	}

	public double getR40C5() {
		return r40C5;
	}

	public void setR40C5(double r40c5) {
		r40C5 = r40c5;
	}

	public double getOog20C5() {
		return oog20C5;
	}

	public void setOog20C5(double oog20c5) {
		oog20C5 = oog20c5;
	}

	public double getOog40C5() {
		return oog40C5;
	}

	public void setOog40C5(double oog40c5) {
		oog40C5 = oog40c5;
	}

	public double getImco_20C5() {
		return imco_20C5;
	}

	public void setImco_20C5(double imco_20c5) {
		imco_20C5 = imco_20c5;
	}

	public double getImco_40C5() {
		return imco_40C5;
	}

	public void setImco_40C5(double imco_40c5) {
		imco_40C5 = imco_40c5;
	}

	public double getFlexi_20C5() {
		return flexi_20C5;
	}

	public void setFlexi_20C5(double flexi_20c5) {
		flexi_20C5 = flexi_20c5;
	}

	public double getFlexi_40C5() {
		return flexi_40C5;
	}

	public void setFlexi_40C5(double flexi_40c5) {
		flexi_40C5 = flexi_40c5;
	}

	public double getDi20C5() {
		return di20C5;
	}

	public void setDi20C5(double di20c5) {
		di20C5 = di20c5;
	}

	public double getDi40C5() {
		return di40C5;
	}

	public void setDi40C5(double di40c5) {
		di40C5 = di40c5;
	}

	public double getM20C6() {
		return m20C6;
	}

	public void setM20C6(double m20c6) {
		m20C6 = m20c6;
	}

	public double getM40C6() {
		return m40C6;
	}

	public void setM40C6(double m40c6) {
		m40C6 = m40c6;
	}

	public double getM45C6() {
		return m45C6;
	}

	public void setM45C6(double m45c6) {
		m45C6 = m45c6;
	}

	public double getD20C6() {
		return d20C6;
	}

	public void setD20C6(double d20c6) {
		d20C6 = d20c6;
	}

	public double getD40C6() {
		return d40C6;
	}

	public void setD40C6(double d40c6) {
		d40C6 = d40c6;
	}

	public double getD45C6() {
		return d45C6;
	}

	public void setD45C6(double d45c6) {
		d45C6 = d45c6;
	}

	public double getR20C6() {
		return r20C6;
	}

	public void setR20C6(double r20c6) {
		r20C6 = r20c6;
	}

	public double getR40C6() {
		return r40C6;
	}

	public void setR40C6(double r40c6) {
		r40C6 = r40c6;
	}

	public double getOog20C6() {
		return oog20C6;
	}

	public void setOog20C6(double oog20c6) {
		oog20C6 = oog20c6;
	}

	public double getOog40C6() {
		return oog40C6;
	}

	public void setOog40C6(double oog40c6) {
		oog40C6 = oog40c6;
	}

	public double getImco_20C6() {
		return imco_20C6;
	}

	public void setImco_20C6(double imco_20c6) {
		imco_20C6 = imco_20c6;
	}

	public double getImco_40C6() {
		return imco_40C6;
	}

	public void setImco_40C6(double imco_40c6) {
		imco_40C6 = imco_40c6;
	}

	public double getFlexi_20C6() {
		return flexi_20C6;
	}

	public void setFlexi_20C6(double flexi_20c6) {
		flexi_20C6 = flexi_20c6;
	}

	public double getFlexi_40C6() {
		return flexi_40C6;
	}

	public void setFlexi_40C6(double flexi_40c6) {
		flexi_40C6 = flexi_40c6;
	}

	public double getDi20C6() {
		return di20C6;
	}

	public void setDi20C6(double di20c6) {
		di20C6 = di20c6;
	}

	public double getDi40C6() {
		return di40C6;
	}

	public void setDi40C6(double di40c6) {
		di40C6 = di40c6;
	}

	public double getM20C7() {
		return m20C7;
	}

	public void setM20C7(double m20c7) {
		m20C7 = m20c7;
	}

	public double getM40C7() {
		return m40C7;
	}

	public void setM40C7(double m40c7) {
		m40C7 = m40c7;
	}

	public double getM45C7() {
		return m45C7;
	}

	public void setM45C7(double m45c7) {
		m45C7 = m45c7;
	}

	public double getD20C7() {
		return d20C7;
	}

	public void setD20C7(double d20c7) {
		d20C7 = d20c7;
	}

	public double getD40C7() {
		return d40C7;
	}

	public void setD40C7(double d40c7) {
		d40C7 = d40c7;
	}

	public double getD45C7() {
		return d45C7;
	}

	public void setD45C7(double d45c7) {
		d45C7 = d45c7;
	}

	public double getR20C7() {
		return r20C7;
	}

	public void setR20C7(double r20c7) {
		r20C7 = r20c7;
	}

	public double getR40C7() {
		return r40C7;
	}

	public void setR40C7(double r40c7) {
		r40C7 = r40c7;
	}

	public double getOog20C7() {
		return oog20C7;
	}

	public void setOog20C7(double oog20c7) {
		oog20C7 = oog20c7;
	}

	public double getOog40C7() {
		return oog40C7;
	}

	public void setOog40C7(double oog40c7) {
		oog40C7 = oog40c7;
	}

	public double getImco_20C7() {
		return imco_20C7;
	}

	public void setImco_20C7(double imco_20c7) {
		imco_20C7 = imco_20c7;
	}

	public double getImco_40C7() {
		return imco_40C7;
	}

	public void setImco_40C7(double imco_40c7) {
		imco_40C7 = imco_40c7;
	}

	public double getFlexi_20C7() {
		return flexi_20C7;
	}

	public void setFlexi_20C7(double flexi_20c7) {
		flexi_20C7 = flexi_20c7;
	}

	public double getFlexi_40C7() {
		return flexi_40C7;
	}

	public void setFlexi_40C7(double flexi_40c7) {
		flexi_40C7 = flexi_40c7;
	}

	public double getDi20C7() {
		return di20C7;
	}

	public void setDi20C7(double di20c7) {
		di20C7 = di20c7;
	}

	public double getDi40C7() {
		return di40C7;
	}

	public void setDi40C7(double di40c7) {
		di40C7 = di40c7;
	}

	public double getM20C8() {
		return m20C8;
	}

	public void setM20C8(double m20c8) {
		m20C8 = m20c8;
	}

	public double getM40C8() {
		return m40C8;
	}

	public void setM40C8(double m40c8) {
		m40C8 = m40c8;
	}

	public double getM45C8() {
		return m45C8;
	}

	public void setM45C8(double m45c8) {
		m45C8 = m45c8;
	}

	public double getD20C8() {
		return d20C8;
	}

	public void setD20C8(double d20c8) {
		d20C8 = d20c8;
	}

	public double getD40C8() {
		return d40C8;
	}

	public void setD40C8(double d40c8) {
		d40C8 = d40c8;
	}

	public double getD45C8() {
		return d45C8;
	}

	public void setD45C8(double d45c8) {
		d45C8 = d45c8;
	}

	public double getR20C8() {
		return r20C8;
	}

	public void setR20C8(double r20c8) {
		r20C8 = r20c8;
	}

	public double getR40C8() {
		return r40C8;
	}

	public void setR40C8(double r40c8) {
		r40C8 = r40c8;
	}

	public double getOog20C8() {
		return oog20C8;
	}

	public void setOog20C8(double oog20c8) {
		oog20C8 = oog20c8;
	}

	public double getOog40C8() {
		return oog40C8;
	}

	public void setOog40C8(double oog40c8) {
		oog40C8 = oog40c8;
	}

	public double getImco_20C8() {
		return imco_20C8;
	}

	public void setImco_20C8(double imco_20c8) {
		imco_20C8 = imco_20c8;
	}

	public double getImco_40C8() {
		return imco_40C8;
	}

	public void setImco_40C8(double imco_40c8) {
		imco_40C8 = imco_40c8;
	}

	public double getFlexi_20C8() {
		return flexi_20C8;
	}

	public void setFlexi_20C8(double flexi_20c8) {
		flexi_20C8 = flexi_20c8;
	}

	public double getFlexi_40C8() {
		return flexi_40C8;
	}

	public void setFlexi_40C8(double flexi_40c8) {
		flexi_40C8 = flexi_40c8;
	}

	public double getDi20C8() {
		return di20C8;
	}

	public void setDi20C8(double di20c8) {
		di20C8 = di20c8;
	}

	public double getDi40C8() {
		return di40C8;
	}

	public void setDi40C8(double di40c8) {
		di40C8 = di40c8;
	}

	public double getM20C9() {
		return m20C9;
	}

	public void setM20C9(double m20c9) {
		m20C9 = m20c9;
	}

	public double getM40C9() {
		return m40C9;
	}

	public void setM40C9(double m40c9) {
		m40C9 = m40c9;
	}

	public double getM45C9() {
		return m45C9;
	}

	public void setM45C9(double m45c9) {
		m45C9 = m45c9;
	}

	public double getD20C9() {
		return d20C9;
	}

	public void setD20C9(double d20c9) {
		d20C9 = d20c9;
	}

	public double getD40C9() {
		return d40C9;
	}

	public void setD40C9(double d40c9) {
		d40C9 = d40c9;
	}

	public double getD45C9() {
		return d45C9;
	}

	public void setD45C9(double d45c9) {
		d45C9 = d45c9;
	}

	public double getR20C9() {
		return r20C9;
	}

	public void setR20C9(double r20c9) {
		r20C9 = r20c9;
	}

	public double getR40C9() {
		return r40C9;
	}

	public void setR40C9(double r40c9) {
		r40C9 = r40c9;
	}

	public double getOog20C9() {
		return oog20C9;
	}

	public void setOog20C9(double oog20c9) {
		oog20C9 = oog20c9;
	}

	public double getOog40C9() {
		return oog40C9;
	}

	public void setOog40C9(double oog40c9) {
		oog40C9 = oog40c9;
	}

	public double getImco_20C9() {
		return imco_20C9;
	}

	public void setImco_20C9(double imco_20c9) {
		imco_20C9 = imco_20c9;
	}

	public double getImco_40C9() {
		return imco_40C9;
	}

	public void setImco_40C9(double imco_40c9) {
		imco_40C9 = imco_40c9;
	}

	public double getFlexi_20C9() {
		return flexi_20C9;
	}

	public void setFlexi_20C9(double flexi_20c9) {
		flexi_20C9 = flexi_20c9;
	}

	public double getFlexi_40C9() {
		return flexi_40C9;
	}

	public void setFlexi_40C9(double flexi_40c9) {
		flexi_40C9 = flexi_40c9;
	}

	public double getDi20C9() {
		return di20C9;
	}

	public void setDi20C9(double di20c9) {
		di20C9 = di20c9;
	}

	public double getDi40C9() {
		return di40C9;
	}

	public void setDi40C9(double di40c9) {
		di40C9 = di40c9;
	}

	public double getM20R10() {
		return m20R10;
	}

	public void setM20R10(double m20r10) {
		m20R10 = m20r10;
	}

	public double getM40R10() {
		return m40R10;
	}

	public void setM40R10(double m40r10) {
		m40R10 = m40r10;
	}

	public double getM45R10() {
		return m45R10;
	}

	public void setM45R10(double m45r10) {
		m45R10 = m45r10;
	}

	public double getD20R10() {
		return d20R10;
	}

	public void setD20R10(double d20r10) {
		d20R10 = d20r10;
	}

	public double getD40R10() {
		return d40R10;
	}

	public void setD40R10(double d40r10) {
		d40R10 = d40r10;
	}

	public double getD45R10() {
		return d45R10;
	}

	public void setD45R10(double d45r10) {
		d45R10 = d45r10;
	}

	public double getR20R10() {
		return r20R10;
	}

	public void setR20R10(double r20r10) {
		r20R10 = r20r10;
	}

	public double getR40R10() {
		return r40R10;
	}

	public void setR40R10(double r40r10) {
		r40R10 = r40r10;
	}

	public double getOog20R10() {
		return oog20R10;
	}

	public void setOog20R10(double oog20r10) {
		oog20R10 = oog20r10;
	}

	public double getOog40R10() {
		return oog40R10;
	}

	public void setOog40R10(double oog40r10) {
		oog40R10 = oog40r10;
	}

	public double getImco_20R10() {
		return imco_20R10;
	}

	public void setImco_20R10(double imco_20r10) {
		imco_20R10 = imco_20r10;
	}

	public double getImco_40R10() {
		return imco_40R10;
	}

	public void setImco_40R10(double imco_40r10) {
		imco_40R10 = imco_40r10;
	}

	public double getFlexi_20R10() {
		return flexi_20R10;
	}

	public void setFlexi_20R10(double flexi_20r10) {
		flexi_20R10 = flexi_20r10;
	}

	public double getFlexi_40R10() {
		return flexi_40R10;
	}

	public void setFlexi_40R10(double flexi_40r10) {
		flexi_40R10 = flexi_40r10;
	}

	public double getDi20R10() {
		return di20R10;
	}

	public void setDi20R10(double di20r10) {
		di20R10 = di20r10;
	}

	public double getDi40R10() {
		return di40R10;
	}

	public void setDi40R10(double di40r10) {
		di40R10 = di40r10;
	}

	public double getM20C10() {
		return m20C10;
	}

	public void setM20C10(double m20c10) {
		m20C10 = m20c10;
	}

	public double getM40C10() {
		return m40C10;
	}

	public void setM40C10(double m40c10) {
		m40C10 = m40c10;
	}

	public double getM45C10() {
		return m45C10;
	}

	public void setM45C10(double m45c10) {
		m45C10 = m45c10;
	}

	public double getD20C10() {
		return d20C10;
	}

	public void setD20C10(double d20c10) {
		d20C10 = d20c10;
	}

	public double getD40C10() {
		return d40C10;
	}

	public void setD40C10(double d40c10) {
		d40C10 = d40c10;
	}

	public double getD45C10() {
		return d45C10;
	}

	public void setD45C10(double d45c10) {
		d45C10 = d45c10;
	}

	public double getR20C10() {
		return r20C10;
	}

	public void setR20C10(double r20c10) {
		r20C10 = r20c10;
	}

	public double getR40C10() {
		return r40C10;
	}

	public void setR40C10(double r40c10) {
		r40C10 = r40c10;
	}

	public double getOog20C10() {
		return oog20C10;
	}

	public void setOog20C10(double oog20c10) {
		oog20C10 = oog20c10;
	}

	public double getOog40C10() {
		return oog40C10;
	}

	public void setOog40C10(double oog40c10) {
		oog40C10 = oog40c10;
	}

	public double getImco_20C10() {
		return imco_20C10;
	}

	public void setImco_20C10(double imco_20c10) {
		imco_20C10 = imco_20c10;
	}

	public double getImco_40C10() {
		return imco_40C10;
	}

	public void setImco_40C10(double imco_40c10) {
		imco_40C10 = imco_40c10;
	}

	public double getFlexi_20C10() {
		return flexi_20C10;
	}

	public void setFlexi_20C10(double flexi_20c10) {
		flexi_20C10 = flexi_20c10;
	}

	public double getFlexi_40C10() {
		return flexi_40C10;
	}

	public void setFlexi_40C10(double flexi_40c10) {
		flexi_40C10 = flexi_40c10;
	}

	public double getDi20C10() {
		return di20C10;
	}

	public void setDi20C10(double di20c10) {
		di20C10 = di20c10;
	}

	public double getDi40C10() {
		return di40C10;
	}

	public void setDi40C10(double di40c10) {
		di40C10 = di40c10;
	}

	public String getDaCode() {
		return daCode;
	}

	public void setDaCode(String daCode) {
		this.daCode = daCode;
	}

	public String getDaCodeOpr() {
		return daCodeOpr;
	}

	public void setDaCodeOpr(String daCodeOpr) {
		this.daCodeOpr = daCodeOpr;
	}
	
	private Double estTcAmt;
	private Double estBcAmt;



	public Double getEstTcAmt() {
		return estTcAmt;
	}

	public void setEstTcAmt(Double estTcAmt) {
		this.estTcAmt = estTcAmt;
	}

	public Double getEstBcAmt() {
		return estBcAmt;
	}

	public void setEstBcAmt(Double estBcAmt) {
		this.estBcAmt = estBcAmt;
	}

	public Double getTcTaxAsp() {
		return tcTaxAsp;
	}

	public void setTcTaxAsp(Double tcTaxAsp) {
		this.tcTaxAsp = tcTaxAsp;
	}

	public Double getBcTaxAsp() {
		return bcTaxAsp;
	}

	public void setBcTaxAsp(Double bcTaxAsp) {
		this.bcTaxAsp = bcTaxAsp;
	}
	
	private Double estTcAmtOpr;
	private Double estBcAmtOpr;




	public Double getEstTcAmtOpr() {
		return estTcAmtOpr;
	}

	public void setEstTcAmtOpr(Double estTcAmtOpr) {
		this.estTcAmtOpr = estTcAmtOpr;
	}

	public Double getEstBcAmtOpr() {
		return estBcAmtOpr;
	}

	public void setEstBcAmtOpr(Double estBcAmtOpr) {
		this.estBcAmtOpr = estBcAmtOpr;
	}
	
	private String autoEntry;
	private String autoEntryOpr;
	
	public String getAutoEntry() {
		return autoEntry;
	}

	public void setAutoEntry(String autoEntry) {
		this.autoEntry = autoEntry;
	}

	public String getAutoEntryOpr() {
		return autoEntryOpr;
	}

	public void setAutoEntryOpr(String autoEntryOpr) {
		this.autoEntryOpr = autoEntryOpr;
	}

	private double d20itt;
	private double d40itt;
	private double d45itt;
	private double itt20Container;
	private double itt40Container;
	private double itt45Container;
	private double d20totalitt;
	private double d40totalitt;
	private double d45totalitt;
	private double itttotaltues;

	public double getD20itt() {
		return d20itt;
	}

	public void setD20itt(double d20itt) {
		this.d20itt = d20itt;
	}

	public double getD40itt() {
		return d40itt;
	}

	public void setD40itt(double d40itt) {
		this.d40itt = d40itt;
	}

	public double getD45itt() {
		return d45itt;
	}

	public void setD45itt(double d45itt) {
		this.d45itt = d45itt;
	}

	public double getItt20Container() {
		return itt20Container;
	}

	public void setItt20Container(double itt20Container) {
		this.itt20Container = itt20Container;
	}

	public double getItt40Container() {
		return itt40Container;
	}

	public void setItt40Container(double itt40Container) {
		this.itt40Container = itt40Container;
	}

	public double getItt45Container() {
		return itt45Container;
	}

	public void setItt45Container(double itt45Container) {
		this.itt45Container = itt45Container;
	}

	public double getD20totalitt() {
		return d20totalitt;
	}

	public void setD20totalitt(double d20totalitt) {
		this.d20totalitt = d20totalitt;
	}

	public double getD40totalitt() {
		return d40totalitt;
	}

	public void setD40totalitt(double d40totalitt) {
		this.d40totalitt = d40totalitt;
	}

	public double getD45totalitt() {
		return d45totalitt;
	}

	public void setD45totalitt(double d45totalitt) {
		this.d45totalitt = d45totalitt;
	}

	public double getItttotaltues() {
		return itttotaltues;
	}

	public void setItttotaltues(double itttotaltues) {
		this.itttotaltues = itttotaltues;
	}

	private double m20l;
	private double m40l;
	private double m45l;
	private double d20l;
	private double d40l;
	private double d45l;
	private double r20l;
	private double r40l;
	private double oog20l;
	private double oog40l;
	private double imco20l;
	private double imco40l;
	private double flexi20l;
	private double flexi40l;
	private double di20l;
	private double di40l;
	private double m20d;
	private double m40d;
	private double m45d;
	private double d20d;
	private double d40d;
	private double d45d;
	private double r20d;
	private double r40d;
	private double oog20d;
	private double oog40d;
	private double imco20d;
	private double imco40d;
	private double flexi20d;
	private double flexi40d;
	private double di20d;
	private double di40d;
	private double totalmoves;
	private double lashunlashrate;
	
	

	public String getChargeExpType() {
		return chargeExpType;
	}

	public void setChargeExpType(String chargeExpType) {
		this.chargeExpType = chargeExpType;
	}

	public double getM20l() {
		return m20l;
	}

	public void setM20l(double m20l) {
		this.m20l = m20l;
	}

	public double getM40l() {
		return m40l;
	}

	public void setM40l(double m40l) {
		this.m40l = m40l;
	}

	public double getM45l() {
		return m45l;
	}

	public void setM45l(double m45l) {
		this.m45l = m45l;
	}

	public double getD20l() {
		return d20l;
	}

	public void setD20l(double d20l) {
		this.d20l = d20l;
	}

	public double getD40l() {
		return d40l;
	}

	public void setD40l(double d40l) {
		this.d40l = d40l;
	}

	public double getD45l() {
		return d45l;
	}

	public void setD45l(double d45l) {
		this.d45l = d45l;
	}

	public double getR20l() {
		return r20l;
	}

	public void setR20l(double r20l) {
		this.r20l = r20l;
	}

	public double getR40l() {
		return r40l;
	}

	public void setR40l(double r40l) {
		this.r40l = r40l;
	}

	public double getOog20l() {
		return oog20l;
	}

	public void setOog20l(double oog20l) {
		this.oog20l = oog20l;
	}

	public double getOog40l() {
		return oog40l;
	}

	public void setOog40l(double oog40l) {
		this.oog40l = oog40l;
	}

	public double getImco20l() {
		return imco20l;
	}

	public void setImco20l(double imco20l) {
		this.imco20l = imco20l;
	}

	public double getImco40l() {
		return imco40l;
	}

	public void setImco40l(double imco40l) {
		this.imco40l = imco40l;
	}

	public double getFlexi20l() {
		return flexi20l;
	}

	public void setFlexi20l(double flexi20l) {
		this.flexi20l = flexi20l;
	}

	public double getFlexi40l() {
		return flexi40l;
	}

	public void setFlexi40l(double flexi40l) {
		this.flexi40l = flexi40l;
	}

	public double getDi20l() {
		return di20l;
	}

	public void setDi20l(double di20l) {
		this.di20l = di20l;
	}

	public double getDi40l() {
		return di40l;
	}

	public void setDi40l(double di40l) {
		this.di40l = di40l;
	}

	public double getM20d() {
		return m20d;
	}

	public void setM20d(double m20d) {
		this.m20d = m20d;
	}

	public double getM40d() {
		return m40d;
	}

	public void setM40d(double m40d) {
		this.m40d = m40d;
	}

	public double getM45d() {
		return m45d;
	}

	public void setM45d(double m45d) {
		this.m45d = m45d;
	}

	public double getD20d() {
		return d20d;
	}

	public void setD20d(double d20d) {
		this.d20d = d20d;
	}

	public double getD40d() {
		return d40d;
	}

	public void setD40d(double d40d) {
		this.d40d = d40d;
	}

	public double getD45d() {
		return d45d;
	}

	public void setD45d(double d45d) {
		this.d45d = d45d;
	}

	public double getR20d() {
		return r20d;
	}

	public void setR20d(double r20d) {
		this.r20d = r20d;
	}

	public double getR40d() {
		return r40d;
	}

	public void setR40d(double r40d) {
		this.r40d = r40d;
	}

	public double getOog20d() {
		return oog20d;
	}

	public void setOog20d(double oog20d) {
		this.oog20d = oog20d;
	}

	public double getOog40d() {
		return oog40d;
	}

	public void setOog40d(double oog40d) {
		this.oog40d = oog40d;
	}

	public double getImco20d() {
		return imco20d;
	}

	public void setImco20d(double imco20d) {
		this.imco20d = imco20d;
	}

	public double getImco40d() {
		return imco40d;
	}

	public void setImco40d(double imco40d) {
		this.imco40d = imco40d;
	}

	public double getFlexi20d() {
		return flexi20d;
	}

	public void setFlexi20d(double flexi20d) {
		this.flexi20d = flexi20d;
	}

	public double getFlexi40d() {
		return flexi40d;
	}

	public void setFlexi40d(double flexi40d) {
		this.flexi40d = flexi40d;
	}

	public double getDi20d() {
		return di20d;
	}

	public void setDi20d(double di20d) {
		this.di20d = di20d;
	}

	public double getDi40d() {
		return di40d;
	}

	public void setDi40d(double di40d) {
		this.di40d = di40d;
	}

	public double getTotalmoves() {
		return totalmoves;
	}

	public void setTotalmoves(double totalmoves) {
		this.totalmoves = totalmoves;
	}

	public double getLashunlashrate() {
		return lashunlashrate;
	}

	public void setLashunlashrate(double lashunlashrate) {
		this.lashunlashrate = lashunlashrate;
	}
	
	private double d20pcc;
	private double d40pcc;
	private double twentyTues;
	private double fourtyTues;
	private double totTwentyPcc;
	private double totFourtyPcc;
	private double pccTotalTues;
	
	private String sector_wise_rate;
	private String pol;
	private String pod;
	private String loading_id;
	private String twenty_s;
	private String forty_s;
	private String no_of_teus;
	private String tax_rate;
	private double totalteus;
	private double invoiceAmtDouble;
	private double freightTaxAmt;
	private double totalAmount;

	public double getD20pcc() {
		return d20pcc;
	}

	public void setD20pcc(double d20pcc) {
		this.d20pcc = d20pcc;
	}

	public double getD40pcc() {
		return d40pcc;
	}

	public void setD40pcc(double d40pcc) {
		this.d40pcc = d40pcc;
	}

	public double getTwentyTues() {
		return twentyTues;
	}

	public void setTwentyTues(double twentyTues) {
		this.twentyTues = twentyTues;
	}

	public double getFourtyTues() {
		return fourtyTues;
	}

	public void setFourtyTues(double fourtyTues) {
		this.fourtyTues = fourtyTues;
	}

	public double getTotTwentyPcc() {
		return totTwentyPcc;
	}

	public void setTotTwentyPcc(double totTwentyPcc) {
		this.totTwentyPcc = totTwentyPcc;
	}

	public double getTotFourtyPcc() {
		return totFourtyPcc;
	}

	public void setTotFourtyPcc(double totFourtyPcc) {
		this.totFourtyPcc = totFourtyPcc;
	}

	public double getPccTotalTues() {
		return pccTotalTues;
	}

	public void setPccTotalTues(double pccTotalTues) {
		this.pccTotalTues = pccTotalTues;
	}

	public String getSector_wise_rate() {
		return sector_wise_rate;
	}

	public void setSector_wise_rate(String sector_wise_rate) {
		this.sector_wise_rate = sector_wise_rate;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getLoading_id() {
		return loading_id;
	}

	public void setLoading_id(String loading_id) {
		this.loading_id = loading_id;
	}

	public String getTwenty_s() {
		return twenty_s;
	}

	public void setTwenty_s(String twenty_s) {
		this.twenty_s = twenty_s;
	}

	public String getForty_s() {
		return forty_s;
	}

	public void setForty_s(String forty_s) {
		this.forty_s = forty_s;
	}

	public String getNo_of_teus() {
		return no_of_teus;
	}

	public void setNo_of_teus(String no_of_teus) {
		this.no_of_teus = no_of_teus;
	}

	public String getTax_rate() {
		return tax_rate;
	}

	public void setTax_rate(String tax_rate) {
		this.tax_rate = tax_rate;
	}

	public double getTotalteus() {
		return totalteus;
	}

	public void setTotalteus(double totalteus) {
		this.totalteus = totalteus;
	}

	public double getInvoiceAmtDouble() {
		return invoiceAmtDouble;
	}

	public void setInvoiceAmtDouble(double invoiceAmtDouble) {
		this.invoiceAmtDouble = invoiceAmtDouble;
	}

	public double getFreightTaxAmt() {
		return freightTaxAmt;
	}

	public void setFreightTaxAmt(double freightTaxAmt) {
		this.freightTaxAmt = freightTaxAmt;
	}

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}
	
	private int totalM20Tues;
	private int totalM40Tues;
	private int totalM45Tues;
	private double rate;
	private double totEmptyTwenty;
	private double totEmptyFourty;
	private double totEmptyFourtyFive;
	private double totalUsd;

	public int getTotalM20Tues() {
		return totalM20Tues;
	}

	public void setTotalM20Tues(int totalM20Tues) {
		this.totalM20Tues = totalM20Tues;
	}

	public int getTotalM40Tues() {
		return totalM40Tues;
	}

	public void setTotalM40Tues(int totalM40Tues) {
		this.totalM40Tues = totalM40Tues;
	}

	public int getTotalM45Tues() {
		return totalM45Tues;
	}

	public void setTotalM45Tues(int totalM45Tues) {
		this.totalM45Tues = totalM45Tues;
	}

	public double getRate() {
		return rate;
	}

	public void setRate(double rate) {
		this.rate = rate;
	}

	public double getTotEmptyTwenty() {
		return totEmptyTwenty;
	}

	public void setTotEmptyTwenty(double totEmptyTwenty) {
		this.totEmptyTwenty = totEmptyTwenty;
	}

	public double getTotEmptyFourty() {
		return totEmptyFourty;
	}

	public void setTotEmptyFourty(double totEmptyFourty) {
		this.totEmptyFourty = totEmptyFourty;
	}

	public double getTotEmptyFourtyFive() {
		return totEmptyFourtyFive;
	}

	public void setTotEmptyFourtyFive(double totEmptyFourtyFive) {
		this.totEmptyFourtyFive = totEmptyFourtyFive;
	}

	public double getTotalUsd() {
		return totalUsd;
	}

	public void setTotalUsd(double totalUsd) {
		this.totalUsd = totalUsd;
	}

}
