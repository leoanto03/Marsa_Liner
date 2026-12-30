package com.feedertech.finance.controlscreen.disbursementInvoice;

import java.util.List;

public class ProvisionalAllocationBean {
	private String filename;
	private String piaNo;
	private String filePath;
	private String shipment;
	private double serviceTax;
	private double  flexi20C;
	private double  flexi40C;
	private double  flexi20E;
	private double  flexi40E;
	private double  flexi20I;
	private double  flexi40I;
	private double  flexi20T;
	private double  flexi40T;
	private double  flexi20A;
	private double  flexi40A;
	private double  flexi20Cts;
	private double  flexi40Cts;
	private double  flexi20Ets;
	private double  flexi40Ets;
	private double  flexi20Its;
	private double  flexi40Its;
	private double  flexi20Tts;
	private double  flexi40Tts;
	private double  flexi20Ats;
	private double  flexi40Ats;
	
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

	public double getFlexi20C() {
		return flexi20C;
	}

	public void setFlexi20C(double flexi20c) {
		flexi20C = flexi20c;
	}

	public double getFlexi40C() {
		return flexi40C;
	}

	public void setFlexi40C(double flexi40c) {
		flexi40C = flexi40c;
	}

	public double getFlexi20E() {
		return flexi20E;
	}

	public void setFlexi20E(double flexi20e) {
		flexi20E = flexi20e;
	}

	public double getFlexi40E() {
		return flexi40E;
	}

	public void setFlexi40E(double flexi40e) {
		flexi40E = flexi40e;
	}

	public double getFlexi20I() {
		return flexi20I;
	}

	public void setFlexi20I(double flexi20i) {
		flexi20I = flexi20i;
	}

	public double getFlexi40I() {
		return flexi40I;
	}

	public void setFlexi40I(double flexi40i) {
		flexi40I = flexi40i;
	}

	public double getFlexi20T() {
		return flexi20T;
	}

	public void setFlexi20T(double flexi20t) {
		flexi20T = flexi20t;
	}

	public double getFlexi40T() {
		return flexi40T;
	}

	public void setFlexi40T(double flexi40t) {
		flexi40T = flexi40t;
	}

	public double getFlexi20A() {
		return flexi20A;
	}

	public void setFlexi20A(double flexi20a) {
		flexi20A = flexi20a;
	}

	public double getFlexi40A() {
		return flexi40A;
	}

	public void setFlexi40A(double flexi40a) {
		flexi40A = flexi40a;
	}

	public double getFlexi20Cts() {
		return flexi20Cts;
	}

	public void setFlexi20Cts(double flexi20Cts) {
		this.flexi20Cts = flexi20Cts;
	}

	public double getFlexi40Cts() {
		return flexi40Cts;
	}

	public void setFlexi40Cts(double flexi40Cts) {
		this.flexi40Cts = flexi40Cts;
	}

	public double getFlexi20Ets() {
		return flexi20Ets;
	}

	public void setFlexi20Ets(double flexi20Ets) {
		this.flexi20Ets = flexi20Ets;
	}

	public double getFlexi40Ets() {
		return flexi40Ets;
	}

	public void setFlexi40Ets(double flexi40Ets) {
		this.flexi40Ets = flexi40Ets;
	}

	public double getFlexi20Its() {
		return flexi20Its;
	}

	public void setFlexi20Its(double flexi20Its) {
		this.flexi20Its = flexi20Its;
	}

	public double getFlexi40Its() {
		return flexi40Its;
	}

	public void setFlexi40Its(double flexi40Its) {
		this.flexi40Its = flexi40Its;
	}

	public double getFlexi20Tts() {
		return flexi20Tts;
	}

	public void setFlexi20Tts(double flexi20Tts) {
		this.flexi20Tts = flexi20Tts;
	}

	public double getFlexi40Tts() {
		return flexi40Tts;
	}

	public void setFlexi40Tts(double flexi40Tts) {
		this.flexi40Tts = flexi40Tts;
	}

	public double getFlexi20Ats() {
		return flexi20Ats;
	}

	public void setFlexi20Ats(double flexi20Ats) {
		this.flexi20Ats = flexi20Ats;
	}

	public double getFlexi40Ats() {
		return flexi40Ats;
	}

	public void setFlexi40Ats(double flexi40Ats) {
		this.flexi40Ats = flexi40Ats;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public double getServiceTax() {
		return serviceTax;
	}

	public void setServiceTax(double serviceTax) {
		this.serviceTax = serviceTax;
	}
	public double getBcAmount() {
		return bcAmount;
	}

	public void setBcAmount(double bcAmount) {
		this.bcAmount = bcAmount;
	}
	private double bcAmount;
public String getShipment() {
		return shipment;
	}
	public void setShipment(String shipment) {
		this.shipment = shipment;
	}
	private double totalAmount;

	public double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(double totalAmount) {
		this.totalAmount = totalAmount;
	}

	private String loadType;
	public String getLoadType() {
		return loadType;
	}

	public void setLoadType(String loadType) {
		this.loadType = loadType;
	}

	
	
	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public String getPiaNo() {
		return piaNo;
	}

	public void setPiaNo(String piaNo) {
		this.piaNo = piaNo;
	}
	private String remarks;
	
	private String agentCode;
	private String agentName;
	private String vessleCode;
	private String vesselName;
	private String disDate;
	private String voyageCode;
	private String portCode;
	private String sectorCode;
	private String sectorName;
	private String companyCode;
	private String companyName;
	private String approveType;
	private boolean allocType;
	private String monthOfYear;
	private String currency;
	private String acctHeadCode;
	private double exchangeRate;
	private double disTcAmountTotal;
	private double disBcAmountTotal;
	private double approvedTcAmtTotal;
	private double approvedBcAmtTotal;
	private double estBcAmountTotal;
	private boolean shortProvision; 
	private boolean excessProvision;
	private String cc;
	
	// Agency Fees - 20050001
	
	private double  mty_imports_rate;
	private double  mty_exports_rate;
	private double  laden_imports_rate;
	private double  laden_exports_rate;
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
	private double  husbandryFee;
	private double  total;

	// T/S THC - 20050017
	
	private String containerNo;
	private String containerType;
	private String load_Discharge;
	
	// THC Cost - 20050004
	
	private double  m20C;
	private double  m40C;
	private double  m45C;
	private double  d20C;
	private double  d40C;
	private double  d45C;
	private double  r20C;
	private double  r40C;
	private double  oog20C;
	private double  oog40C;
	private double  ri20C;
	private double  ri40C;
	private double  mh40C;
	private double  dh40C;
	private double  rh40C;
	private double  di20C;
	private double  di40C;
	private double  imco20C;
	private double  imco40C;
	private double  mi20C;
	private double  mi40C;
	private double  oogi20C;
	private double  oogi40C;
	private double  generalMerticC;
	private double  stevedoreC;
	private double  muntajatCargoC;
	
	private double  m20E;
	private double  m40E;
	private double  m45E;
	private double  d20E;
	private double  d40E;
	private double  d45E;
	private double  r20E;
	private double  r40E;
	private double  oog20E;
	private double  oog40E;
	private double  ri20E;
	private double  ri40E;
	private double  mh40E;
	private double  dh40E;
	private double  rh40E;
	private double  di20E;
	private double  di40E;
	private double  imco20E;
	private double  imco40E;
	private double  mi20E;
	private double  mi40E;
	private double  oogi20E;
	private double  oogi40E;
	private double  generalMerticE;
	private double  stevedoreE;
	private double  muntajatCargoE;
	
	private double  m20I;
	private double  m40I;
	private double  m45I;
	private double  d20I;
	private double  d40I;
	private double  d45I;
	private double  r20I;
	private double  r40I;
	private double  oog20I;
	private double  oog40I;
	private double  ri20I;
	private double  ri40I;
	private double  mh40I;
	private double  dh40I;
	private double  rh40I;
	private double  di20I;
	private double  di40I;
	private double  imco20I;
	private double  imco40I;
	private double  mi20I;
	private double  mi40I;
	private double  oogi20I;
	private double  oogi40I;
	private double  generalMerticI;
	private double  stevedoreI;
	private double  muntajatCargoI;
	
	private double  m20T;
	private double  m40T;
	private double  m45T;
	private double  d20T;
	private double  d40T;
	private double  d45T;
	private double  r20T;
	private double  r40T;
	private double  oog20T;
	private double  oog40T;
	private double  ri20T;
	private double  ri40T;
	private double  mh40T;
	private double  dh40T;
	private double  rh40T;
	private double  di20T;
	private double  di40T;
	private double  imco20T;
	private double  imco40T;
	private double  mi20T;
	private double  mi40T;
	private double  oogi20T;
	private double  oogi40T;
	private double  generalMerticT;
	private double  stevedoreT;
	private double  muntajatCargoT;
	
	private double  m20A;
	private double  m40A;
	private double  m45A;
	private double  d20A;
	private double  d40A;
	private double  d45A;
	private double  r20A;
	private double  r40A;
	private double  oog20A;
	private double  oog40A;
	private double  ri20A;
	private double  ri40A;
	private double  mh40A;
	private double  dh40A;
	private double  rh40A;
	private double  di20A;
	private double  di40A;
	private double  imco20A;
	private double  imco40A;
	private double  mi20A;
	private double  mi40A;
	private double  oogi20A;
	private double  oogi40A;
	private double  generalMerticA;
	private double  stevedoreA;
	private double  muntajatCargoA;
	
	private double  m20Cts;
	private double  m40Cts;
	private double  m45Cts;
	private double  d20Cts;
	private double  d40Cts;
	private double  d45Cts;
	private double  r20Cts;
	private double  r40Cts;
	private double  oog20Cts;
	private double  oog40Cts;
	private double  ri20Cts;
	private double  ri40Cts;
	private double  mh40Cts;
	private double  dh40Cts;
	private double  rh40Cts;
	private double  di20Cts;
	private double  di40Cts;
	private double  imco20Cts;
	private double  imco40Cts;
	private double  mi20Cts;
	private double  mi40Cts;
	private double  oogi20Cts;
	private double  oogi40Cts;
	private double  generalMerticCts;
	private double  stevedoreCts;
	private double  muntajatCargoCts;
	
	private double  m20Ets;
	private double  m40Ets;
	private double  m45Ets;
	private double  d20Ets;
	private double  d40Ets;
	private double  d45Ets;
	private double  r20Ets;
	private double  r40Ets;
	private double  oog20Ets;
	private double  oog40Ets;
	private double  ri20Ets;
	private double  ri40Ets;
	private double  mh40Ets;
	private double  dh40Ets;
	private double  rh40Ets;
	private double  di20Ets;
	private double  di40Ets;
	private double  imco20Ets;
	private double  imco40Ets;
	private double  mi20Ets;
	private double  mi40Ets;
	private double  oogi20Ets;
	private double  oogi40Ets;
	private double  generalMerticEts;
	private double  stevedoreEts;
	private double  muntajatCargoEts;
	
	private double  m20Its;
	private double  m40Its;
	private double  m45Its;
	private double  d20Its;
	private double  d40Its;
	private double  d45Its;
	private double  r20Its;
	private double  r40Its;
	private double  oog20Its;
	private double  oog40Its;
	private double  ri20Its;
	private double  ri40Its;
	private double  mh40Its;
	private double  dh40Its;
	private double  rh40Its;
	private double  di20Its;
	private double  di40Its;
	private double  imco20Its;
	private double  imco40Its;
	private double  mi20Its;
	private double  mi40Its;
	private double  oogi20Its;
	private double  oogi40Its;
	private double  generalMerticIts;
	private double  stevedoreIts;
	private double  muntajatCargoIts;
	
	private double  m20Tts;
	private double  m40Tts;
	private double  m45Tts;
	private double  d20Tts;
	private double  d40Tts;
	private double  d45Tts;
	private double  r20Tts;
	private double  r40Tts;
	private double  oog20Tts;
	private double  oog40Tts;
	private double  ri20Tts;
	private double  ri40Tts;
	private double  mh40Tts;
	private double  dh40Tts;
	private double  rh40Tts;
	private double  di20Tts;
	private double  di40Tts;
	private double  imco20Tts;
	private double  imco40Tts;
	private double  mi20Tts;
	private double  mi40Tts;
	private double  oogi20Tts;
	private double  oogi40Tts;
	private double  generalMerticTts;
	private double  stevedoreTts;
	private double  muntajatCargoTts;
	
	private double  m20Ats;
	private double  m40Ats;
	private double  m45Ats;
	private double  d20Ats;
	private double  d40Ats;
	private double  d45Ats;
	private double  r20Ats;
	private double  r40Ats;
	private double  oog20Ats;
	private double  oog40Ats;
	private double  ri20Ats;
	private double  ri40Ats;
	private double  mh40Ats;
	private double  dh40Ats;
	private double  rh40Ats;
	private double  di20Ats;
	private double  di40Ats;
	private double  imco20Ats;
	private double  imco40Ats;
	private double  mi20Ats;
	private double  mi40Ats;
	private double  oogi20Ats;
	private double  oogi40Ats;
	private double  generalMerticAts;
	private double  stevedoreAts;
	private double  muntajatCargoAts;
	
	private double  generalMertic;
	private double  stevedore;
	private double  muntajatCargo;
	private String import_empty_basics_payment;
	private String export_empty_basics_payment;
	private double mty_imports_rate40;
	private double mty_exports_rate40;
	private String import_laden_basics_payment;
	private String export_laden_basics_payment;

	private double laden_imports_rate40; 
	public String getExport_empty_basics_payment() {
		return export_empty_basics_payment;
	}

	public void setExport_empty_basics_payment(String export_empty_basics_payment) {
		this.export_empty_basics_payment = export_empty_basics_payment;
	}public String getExport_laden_basics_payment() {
		return export_laden_basics_payment;
	}

	public void setExport_laden_basics_payment(String export_laden_basics_payment) {
		this.export_laden_basics_payment = export_laden_basics_payment;
	}

	public double getLaden_imports_rate40() {
		return laden_imports_rate40;
	}

	public void setLaden_imports_rate40(double laden_imports_rate40) {
		this.laden_imports_rate40 = laden_imports_rate40;
	}
	public String getImport_empty_basics_payment() {
		return import_empty_basics_payment;
	}

	public String getImport_laden_basics_payment() {
		return import_laden_basics_payment;
	}
	public double getMty_imports_rate40() {
		return mty_imports_rate40;
	}

	public double getMty_exports_rate40() {
		return mty_exports_rate40;
	}

	public void setMty_exports_rate40(double mty_exports_rate40) {
		this.mty_exports_rate40 = mty_exports_rate40;
	}

	public void setMty_imports_rate40(double mty_imports_rate40) {
		this.mty_imports_rate40 = mty_imports_rate40;
	}

	public void setImport_laden_basics_payment(String import_laden_basics_payment) {
		this.import_laden_basics_payment = import_laden_basics_payment;
	}
	public void setImport_empty_basics_payment(String import_empty_basics_payment) {
		this.import_empty_basics_payment = import_empty_basics_payment;
	}
	
	List<ProvisionalAllocationDtlBean> otherProvisionalList;
	List<ProvisionalAllocationDtlBean> provisionalList;
	private String invoiceNo;
	       
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getAgentCode() {
		return agentCode;
	}
	public void setAgentCode(String agentCode) {
		this.agentCode = agentCode;
	}
	public String getVessleCode() {
		return vessleCode;
	}
	public void setVessleCode(String vessleCode) {
		this.vessleCode = vessleCode;
	}
	public String getVoyageCode() {
		return voyageCode;
	}
	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}
	public String getPortCode() {
		return portCode;
	}
	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}
	public String getSectorCode() {
		return sectorCode;
	}
	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}
	public String getSectorName() {
		return sectorName;
	}
	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}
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
	
	public String getAgentName() {
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	public String getApproveType() {
		return approveType;
	}
	public void setApproveType(String approveType) {
		this.approveType = approveType;
	}
	public boolean isAllocType() {
		return allocType;
	}
	public void setAllocType(boolean allocType) {
		this.allocType = allocType;
	}
	public String getMonthOfYear() {
		return monthOfYear;
	}
	public void setMonthOfYear(String monthOfYear) {
		this.monthOfYear = monthOfYear;
	}
	public List<ProvisionalAllocationDtlBean> getOtherProvisionalList() {
		return otherProvisionalList;
	}
	public void setOtherProvisionalList(List<ProvisionalAllocationDtlBean> otherProvisionalList) {
		this.otherProvisionalList = otherProvisionalList;
	}
	public List<ProvisionalAllocationDtlBean> getProvisionalList() {
		return provisionalList;
	}
	public void setProvisionalList(List<ProvisionalAllocationDtlBean> provisionalList) {
		this.provisionalList = provisionalList;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public double getExchangeRate() {
		return exchangeRate;
	}
	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
	}
	public double getDisTcAmountTotal() {
		return disTcAmountTotal;
	}
	public void setDisTcAmountTotal(double disTcAmountTotal) {
		this.disTcAmountTotal = disTcAmountTotal;
	}
	public double getDisBcAmountTotal() {
		return disBcAmountTotal;
	}
	public void setDisBcAmountTotal(double disBcAmountTotal) {
		this.disBcAmountTotal = disBcAmountTotal;
	}
	public double getApprovedTcAmtTotal() {
		return approvedTcAmtTotal;
	}
	public void setApprovedTcAmtTotal(double approvedTcAmtTotal) {
		this.approvedTcAmtTotal = approvedTcAmtTotal;
	}
	public double getApprovedBcAmtTotal() {
		return approvedBcAmtTotal;
	}
	public void setApprovedBcAmtTotal(double approvedBcAmtTotal) {
		this.approvedBcAmtTotal = approvedBcAmtTotal;
	}
	public double getEstBcAmountTotal() {
		return estBcAmountTotal;
	}
	public void setEstBcAmountTotal(double estBcAmountTotal) {
		this.estBcAmountTotal = estBcAmountTotal;
	}
	public String getAcctHeadCode() {
		return acctHeadCode;
	}
	public void setAcctHeadCode(String acctHeadCode) {
		this.acctHeadCode = acctHeadCode;
	}
	public String getDisDate() {
		return disDate;
	}
	public void setDisDate(String disDate) {
		this.disDate = disDate;
	}
	public boolean isShortProvision() {
		return shortProvision;
	}
	public void setShortProvision(boolean shortProvision) {
		this.shortProvision = shortProvision;
	}
	public boolean isExcessProvision() {
		return excessProvision;
	}
	public void setExcessProvision(boolean excessProvision) {
		this.excessProvision = excessProvision;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getCc() {
		return cc;
	}
	public void setCc(String cc) {
		this.cc = cc;
	}

	private double qty;
	private double rate;

	public double getQty() {
		return qty;
	}
	public void setQty(double qty) {
		this.qty = qty;
	}
	public double getRate() {
		return rate;
	}
	public void setRate(double rate) {
		this.rate = rate;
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
	public double getHusbandryFee() {
		return husbandryFee;
	}
	public void setHusbandryFee(double husbandryFee) {
		this.husbandryFee = husbandryFee;
	}
	public double getTotal() {
		return total;
	}
	public void setTotal(double total) {
		this.total = total;
	}
	public String getContainerNo() {
		return containerNo;
	}
	public void setContainerNo(String containerNo) {
		this.containerNo = containerNo;
	}
	public String getContainerType() {
		return containerType;
	}
	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}
	public String getLoad_Discharge() {
		return load_Discharge;
	}
	public void setLoad_Discharge(String load_Discharge) {
		this.load_Discharge = load_Discharge;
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
	public double getRi20C() {
		return ri20C;
	}
	public void setRi20C(double ri20c) {
		ri20C = ri20c;
	}
	public double getRi40C() {
		return ri40C;
	}
	public void setRi40C(double ri40c) {
		ri40C = ri40c;
	}
	public double getMh40C() {
		return mh40C;
	}
	public void setMh40C(double mh40c) {
		mh40C = mh40c;
	}
	public double getDh40C() {
		return dh40C;
	}
	public void setDh40C(double dh40c) {
		dh40C = dh40c;
	}
	public double getRh40C() {
		return rh40C;
	}
	public void setRh40C(double rh40c) {
		rh40C = rh40c;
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
	public double getImco20C() {
		return imco20C;
	}
	public void setImco20C(double imco20c) {
		imco20C = imco20c;
	}
	public double getImco40C() {
		return imco40C;
	}
	public void setImco40C(double imco40c) {
		imco40C = imco40c;
	}
	public double getMi20C() {
		return mi20C;
	}
	public void setMi20C(double mi20c) {
		mi20C = mi20c;
	}
	public double getMi40C() {
		return mi40C;
	}
	public void setMi40C(double mi40c) {
		mi40C = mi40c;
	}
	public double getOogi20C() {
		return oogi20C;
	}
	public void setOogi20C(double oogi20c) {
		oogi20C = oogi20c;
	}
	public double getOogi40C() {
		return oogi40C;
	}
	public void setOogi40C(double oogi40c) {
		oogi40C = oogi40c;
	}
	public double getGeneralMerticC() {
		return generalMerticC;
	}
	public void setGeneralMerticC(double generalMerticC) {
		this.generalMerticC = generalMerticC;
	}
	public double getStevedoreC() {
		return stevedoreC;
	}
	public void setStevedoreC(double stevedoreC) {
		this.stevedoreC = stevedoreC;
	}
	public double getMuntajatCargoC() {
		return muntajatCargoC;
	}
	public void setMuntajatCargoC(double muntajatCargoC) {
		this.muntajatCargoC = muntajatCargoC;
	}
	public double getM20E() {
		return m20E;
	}
	public void setM20E(double m20e) {
		m20E = m20e;
	}
	public double getM40E() {
		return m40E;
	}
	public void setM40E(double m40e) {
		m40E = m40e;
	}
	public double getM45E() {
		return m45E;
	}
	public void setM45E(double m45e) {
		m45E = m45e;
	}
	public double getD20E() {
		return d20E;
	}
	public void setD20E(double d20e) {
		d20E = d20e;
	}
	public double getD40E() {
		return d40E;
	}
	public void setD40E(double d40e) {
		d40E = d40e;
	}
	public double getD45E() {
		return d45E;
	}
	public void setD45E(double d45e) {
		d45E = d45e;
	}
	public double getR20E() {
		return r20E;
	}
	public void setR20E(double r20e) {
		r20E = r20e;
	}
	public double getR40E() {
		return r40E;
	}
	public void setR40E(double r40e) {
		r40E = r40e;
	}
	public double getOog20E() {
		return oog20E;
	}
	public void setOog20E(double oog20e) {
		oog20E = oog20e;
	}
	public double getOog40E() {
		return oog40E;
	}
	public void setOog40E(double oog40e) {
		oog40E = oog40e;
	}
	public double getRi20E() {
		return ri20E;
	}
	public void setRi20E(double ri20e) {
		ri20E = ri20e;
	}
	public double getRi40E() {
		return ri40E;
	}
	public void setRi40E(double ri40e) {
		ri40E = ri40e;
	}
	public double getMh40E() {
		return mh40E;
	}
	public void setMh40E(double mh40e) {
		mh40E = mh40e;
	}
	public double getDh40E() {
		return dh40E;
	}
	public void setDh40E(double dh40e) {
		dh40E = dh40e;
	}
	public double getRh40E() {
		return rh40E;
	}
	public void setRh40E(double rh40e) {
		rh40E = rh40e;
	}
	public double getDi20E() {
		return di20E;
	}
	public void setDi20E(double di20e) {
		di20E = di20e;
	}
	public double getDi40E() {
		return di40E;
	}
	public void setDi40E(double di40e) {
		di40E = di40e;
	}
	public double getImco20E() {
		return imco20E;
	}
	public void setImco20E(double imco20e) {
		imco20E = imco20e;
	}
	public double getImco40E() {
		return imco40E;
	}
	public void setImco40E(double imco40e) {
		imco40E = imco40e;
	}
	public double getMi20E() {
		return mi20E;
	}
	public void setMi20E(double mi20e) {
		mi20E = mi20e;
	}
	public double getMi40E() {
		return mi40E;
	}
	public void setMi40E(double mi40e) {
		mi40E = mi40e;
	}
	public double getOogi20E() {
		return oogi20E;
	}
	public void setOogi20E(double oogi20e) {
		oogi20E = oogi20e;
	}
	public double getOogi40E() {
		return oogi40E;
	}
	public void setOogi40E(double oogi40e) {
		oogi40E = oogi40e;
	}
	public double getGeneralMerticE() {
		return generalMerticE;
	}
	public void setGeneralMerticE(double generalMerticE) {
		this.generalMerticE = generalMerticE;
	}
	public double getStevedoreE() {
		return stevedoreE;
	}
	public void setStevedoreE(double stevedoreE) {
		this.stevedoreE = stevedoreE;
	}
	public double getMuntajatCargoE() {
		return muntajatCargoE;
	}
	public void setMuntajatCargoE(double muntajatCargoE) {
		this.muntajatCargoE = muntajatCargoE;
	}
	public double getM20I() {
		return m20I;
	}
	public void setM20I(double m20i) {
		m20I = m20i;
	}
	public double getM40I() {
		return m40I;
	}
	public void setM40I(double m40i) {
		m40I = m40i;
	}
	public double getM45I() {
		return m45I;
	}
	public void setM45I(double m45i) {
		m45I = m45i;
	}
	public double getD20I() {
		return d20I;
	}
	public void setD20I(double d20i) {
		d20I = d20i;
	}
	public double getD40I() {
		return d40I;
	}
	public void setD40I(double d40i) {
		d40I = d40i;
	}
	public double getD45I() {
		return d45I;
	}
	public void setD45I(double d45i) {
		d45I = d45i;
	}
	public double getR20I() {
		return r20I;
	}
	public void setR20I(double r20i) {
		r20I = r20i;
	}
	public double getR40I() {
		return r40I;
	}
	public void setR40I(double r40i) {
		r40I = r40i;
	}
	public double getOog20I() {
		return oog20I;
	}
	public void setOog20I(double oog20i) {
		oog20I = oog20i;
	}
	public double getOog40I() {
		return oog40I;
	}
	public void setOog40I(double oog40i) {
		oog40I = oog40i;
	}
	public double getRi20I() {
		return ri20I;
	}
	public void setRi20I(double ri20i) {
		ri20I = ri20i;
	}
	public double getRi40I() {
		return ri40I;
	}
	public void setRi40I(double ri40i) {
		ri40I = ri40i;
	}
	public double getMh40I() {
		return mh40I;
	}
	public void setMh40I(double mh40i) {
		mh40I = mh40i;
	}
	public double getDh40I() {
		return dh40I;
	}
	public void setDh40I(double dh40i) {
		dh40I = dh40i;
	}
	public double getRh40I() {
		return rh40I;
	}
	public void setRh40I(double rh40i) {
		rh40I = rh40i;
	}
	public double getDi20I() {
		return di20I;
	}
	public void setDi20I(double di20i) {
		di20I = di20i;
	}
	public double getDi40I() {
		return di40I;
	}
	public void setDi40I(double di40i) {
		di40I = di40i;
	}
	public double getImco20I() {
		return imco20I;
	}
	public void setImco20I(double imco20i) {
		imco20I = imco20i;
	}
	public double getImco40I() {
		return imco40I;
	}
	public void setImco40I(double imco40i) {
		imco40I = imco40i;
	}
	public double getMi20I() {
		return mi20I;
	}
	public void setMi20I(double mi20i) {
		mi20I = mi20i;
	}
	public double getMi40I() {
		return mi40I;
	}
	public void setMi40I(double mi40i) {
		mi40I = mi40i;
	}
	public double getOogi20I() {
		return oogi20I;
	}
	public void setOogi20I(double oogi20i) {
		oogi20I = oogi20i;
	}
	public double getOogi40I() {
		return oogi40I;
	}
	public void setOogi40I(double oogi40i) {
		oogi40I = oogi40i;
	}
	public double getGeneralMerticI() {
		return generalMerticI;
	}
	public void setGeneralMerticI(double generalMerticI) {
		this.generalMerticI = generalMerticI;
	}
	public double getStevedoreI() {
		return stevedoreI;
	}
	public void setStevedoreI(double stevedoreI) {
		this.stevedoreI = stevedoreI;
	}
	public double getMuntajatCargoI() {
		return muntajatCargoI;
	}
	public void setMuntajatCargoI(double muntajatCargoI) {
		this.muntajatCargoI = muntajatCargoI;
	}
	public double getStevedore() {
		return stevedore;
	}
	public void setStevedore(double stevedore) {
		this.stevedore = stevedore;
	}
	public double getMuntajatCargo() {
		return muntajatCargo;
	}
	public void setMuntajatCargo(double muntajatCargo) {
		this.muntajatCargo = muntajatCargo;
	}
	public double getM20T() {
		return m20T;
	}
	public void setM20T(double m20t) {
		m20T = m20t;
	}
	public double getM40T() {
		return m40T;
	}
	public void setM40T(double m40t) {
		m40T = m40t;
	}
	public double getM45T() {
		return m45T;
	}
	public void setM45T(double m45t) {
		m45T = m45t;
	}
	public double getD20T() {
		return d20T;
	}
	public void setD20T(double d20t) {
		d20T = d20t;
	}
	public double getD40T() {
		return d40T;
	}
	public void setD40T(double d40t) {
		d40T = d40t;
	}
	public double getD45T() {
		return d45T;
	}
	public void setD45T(double d45t) {
		d45T = d45t;
	}
	public double getR20T() {
		return r20T;
	}
	public void setR20T(double r20t) {
		r20T = r20t;
	}
	public double getR40T() {
		return r40T;
	}
	public void setR40T(double r40t) {
		r40T = r40t;
	}
	public double getOog20T() {
		return oog20T;
	}
	public void setOog20T(double oog20t) {
		oog20T = oog20t;
	}
	public double getOog40T() {
		return oog40T;
	}
	public void setOog40T(double oog40t) {
		oog40T = oog40t;
	}
	public double getRi20T() {
		return ri20T;
	}
	public void setRi20T(double ri20t) {
		ri20T = ri20t;
	}
	public double getRi40T() {
		return ri40T;
	}
	public void setRi40T(double ri40t) {
		ri40T = ri40t;
	}
	public double getMh40T() {
		return mh40T;
	}
	public void setMh40T(double mh40t) {
		mh40T = mh40t;
	}
	public double getDh40T() {
		return dh40T;
	}
	public void setDh40T(double dh40t) {
		dh40T = dh40t;
	}
	public double getRh40T() {
		return rh40T;
	}
	public void setRh40T(double rh40t) {
		rh40T = rh40t;
	}
	public double getDi20T() {
		return di20T;
	}
	public void setDi20T(double di20t) {
		di20T = di20t;
	}
	public double getDi40T() {
		return di40T;
	}
	public void setDi40T(double di40t) {
		di40T = di40t;
	}
	public double getImco20T() {
		return imco20T;
	}
	public void setImco20T(double imco20t) {
		imco20T = imco20t;
	}
	public double getImco40T() {
		return imco40T;
	}
	public void setImco40T(double imco40t) {
		imco40T = imco40t;
	}
	public double getMi20T() {
		return mi20T;
	}
	public void setMi20T(double mi20t) {
		mi20T = mi20t;
	}
	public double getMi40T() {
		return mi40T;
	}
	public void setMi40T(double mi40t) {
		mi40T = mi40t;
	}
	public double getOogi20T() {
		return oogi20T;
	}
	public void setOogi20T(double oogi20t) {
		oogi20T = oogi20t;
	}
	public double getOogi40T() {
		return oogi40T;
	}
	public void setOogi40T(double oogi40t) {
		oogi40T = oogi40t;
	}
	public double getGeneralMerticT() {
		return generalMerticT;
	}
	public void setGeneralMerticT(double generalMerticT) {
		this.generalMerticT = generalMerticT;
	}
	public double getStevedoreT() {
		return stevedoreT;
	}
	public void setStevedoreT(double stevedoreT) {
		this.stevedoreT = stevedoreT;
	}
	public double getMuntajatCargoT() {
		return muntajatCargoT;
	}
	public void setMuntajatCargoT(double muntajatCargoT) {
		this.muntajatCargoT = muntajatCargoT;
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
	public double getRi20A() {
		return ri20A;
	}
	public void setRi20A(double ri20a) {
		ri20A = ri20a;
	}
	public double getRi40A() {
		return ri40A;
	}
	public void setRi40A(double ri40a) {
		ri40A = ri40a;
	}
	public double getMh40A() {
		return mh40A;
	}
	public void setMh40A(double mh40a) {
		mh40A = mh40a;
	}
	public double getDh40A() {
		return dh40A;
	}
	public void setDh40A(double dh40a) {
		dh40A = dh40a;
	}
	public double getRh40A() {
		return rh40A;
	}
	public void setRh40A(double rh40a) {
		rh40A = rh40a;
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
	public double getImco20A() {
		return imco20A;
	}
	public void setImco20A(double imco20a) {
		imco20A = imco20a;
	}
	public double getImco40A() {
		return imco40A;
	}
	public void setImco40A(double imco40a) {
		imco40A = imco40a;
	}
	public double getMi20A() {
		return mi20A;
	}
	public void setMi20A(double mi20a) {
		mi20A = mi20a;
	}
	public double getMi40A() {
		return mi40A;
	}
	public void setMi40A(double mi40a) {
		mi40A = mi40a;
	}
	public double getOogi20A() {
		return oogi20A;
	}
	public void setOogi20A(double oogi20a) {
		oogi20A = oogi20a;
	}
	public double getOogi40A() {
		return oogi40A;
	}
	public void setOogi40A(double oogi40a) {
		oogi40A = oogi40a;
	}
	public double getGeneralMerticA() {
		return generalMerticA;
	}
	public void setGeneralMerticA(double generalMerticA) {
		this.generalMerticA = generalMerticA;
	}
	public double getStevedoreA() {
		return stevedoreA;
	}
	public void setStevedoreA(double stevedoreA) {
		this.stevedoreA = stevedoreA;
	}
	public double getMuntajatCargoA() {
		return muntajatCargoA;
	}
	public void setMuntajatCargoA(double muntajatCargoA) {
		this.muntajatCargoA = muntajatCargoA;
	}
	public double getGeneralMertic() {
		return generalMertic;
	}
	public void setGeneralMertic(double generalMertic) {
		this.generalMertic = generalMertic;
	}
	public double getM20Cts() {
		return m20Cts;
	}
	public void setM20Cts(double m20Cts) {
		this.m20Cts = m20Cts;
	}
	public double getM40Cts() {
		return m40Cts;
	}
	public void setM40Cts(double m40Cts) {
		this.m40Cts = m40Cts;
	}
	public double getM45Cts() {
		return m45Cts;
	}
	public void setM45Cts(double m45Cts) {
		this.m45Cts = m45Cts;
	}
	public double getD20Cts() {
		return d20Cts;
	}
	public void setD20Cts(double d20Cts) {
		this.d20Cts = d20Cts;
	}
	public double getD40Cts() {
		return d40Cts;
	}
	public void setD40Cts(double d40Cts) {
		this.d40Cts = d40Cts;
	}
	public double getD45Cts() {
		return d45Cts;
	}
	public void setD45Cts(double d45Cts) {
		this.d45Cts = d45Cts;
	}
	public double getR20Cts() {
		return r20Cts;
	}
	public void setR20Cts(double r20Cts) {
		this.r20Cts = r20Cts;
	}
	public double getR40Cts() {
		return r40Cts;
	}
	public void setR40Cts(double r40Cts) {
		this.r40Cts = r40Cts;
	}
	public double getOog20Cts() {
		return oog20Cts;
	}
	public void setOog20Cts(double oog20Cts) {
		this.oog20Cts = oog20Cts;
	}
	public double getOog40Cts() {
		return oog40Cts;
	}
	public void setOog40Cts(double oog40Cts) {
		this.oog40Cts = oog40Cts;
	}
	public double getRi20Cts() {
		return ri20Cts;
	}
	public void setRi20Cts(double ri20Cts) {
		this.ri20Cts = ri20Cts;
	}
	public double getRi40Cts() {
		return ri40Cts;
	}
	public void setRi40Cts(double ri40Cts) {
		this.ri40Cts = ri40Cts;
	}
	public double getMh40Cts() {
		return mh40Cts;
	}
	public void setMh40Cts(double mh40Cts) {
		this.mh40Cts = mh40Cts;
	}
	public double getDh40Cts() {
		return dh40Cts;
	}
	public void setDh40Cts(double dh40Cts) {
		this.dh40Cts = dh40Cts;
	}
	public double getRh40Cts() {
		return rh40Cts;
	}
	public void setRh40Cts(double rh40Cts) {
		this.rh40Cts = rh40Cts;
	}
	public double getDi20Cts() {
		return di20Cts;
	}
	public void setDi20Cts(double di20Cts) {
		this.di20Cts = di20Cts;
	}
	public double getDi40Cts() {
		return di40Cts;
	}
	public void setDi40Cts(double di40Cts) {
		this.di40Cts = di40Cts;
	}
	public double getImco20Cts() {
		return imco20Cts;
	}
	public void setImco20Cts(double imco20Cts) {
		this.imco20Cts = imco20Cts;
	}
	public double getImco40Cts() {
		return imco40Cts;
	}
	public void setImco40Cts(double imco40Cts) {
		this.imco40Cts = imco40Cts;
	}
	public double getMi20Cts() {
		return mi20Cts;
	}
	public void setMi20Cts(double mi20Cts) {
		this.mi20Cts = mi20Cts;
	}
	public double getMi40Cts() {
		return mi40Cts;
	}
	public void setMi40Cts(double mi40Cts) {
		this.mi40Cts = mi40Cts;
	}
	public double getOogi20Cts() {
		return oogi20Cts;
	}
	public void setOogi20Cts(double oogi20Cts) {
		this.oogi20Cts = oogi20Cts;
	}
	public double getOogi40Cts() {
		return oogi40Cts;
	}
	public void setOogi40Cts(double oogi40Cts) {
		this.oogi40Cts = oogi40Cts;
	}
	public double getGeneralMerticCts() {
		return generalMerticCts;
	}
	public void setGeneralMerticCts(double generalMerticCts) {
		this.generalMerticCts = generalMerticCts;
	}
	public double getStevedoreCts() {
		return stevedoreCts;
	}
	public void setStevedoreCts(double stevedoreCts) {
		this.stevedoreCts = stevedoreCts;
	}
	public double getMuntajatCargoCts() {
		return muntajatCargoCts;
	}
	public void setMuntajatCargoCts(double muntajatCargoCts) {
		this.muntajatCargoCts = muntajatCargoCts;
	}
	public double getM20Ets() {
		return m20Ets;
	}
	public void setM20Ets(double m20Ets) {
		this.m20Ets = m20Ets;
	}
	public double getM40Ets() {
		return m40Ets;
	}
	public void setM40Ets(double m40Ets) {
		this.m40Ets = m40Ets;
	}
	public double getM45Ets() {
		return m45Ets;
	}
	public void setM45Ets(double m45Ets) {
		this.m45Ets = m45Ets;
	}
	public double getD20Ets() {
		return d20Ets;
	}
	public void setD20Ets(double d20Ets) {
		this.d20Ets = d20Ets;
	}
	public double getD40Ets() {
		return d40Ets;
	}
	public void setD40Ets(double d40Ets) {
		this.d40Ets = d40Ets;
	}
	public double getD45Ets() {
		return d45Ets;
	}
	public void setD45Ets(double d45Ets) {
		this.d45Ets = d45Ets;
	}
	public double getR20Ets() {
		return r20Ets;
	}
	public void setR20Ets(double r20Ets) {
		this.r20Ets = r20Ets;
	}
	public double getR40Ets() {
		return r40Ets;
	}
	public void setR40Ets(double r40Ets) {
		this.r40Ets = r40Ets;
	}
	public double getOog20Ets() {
		return oog20Ets;
	}
	public void setOog20Ets(double oog20Ets) {
		this.oog20Ets = oog20Ets;
	}
	public double getOog40Ets() {
		return oog40Ets;
	}
	public void setOog40Ets(double oog40Ets) {
		this.oog40Ets = oog40Ets;
	}
	public double getRi20Ets() {
		return ri20Ets;
	}
	public void setRi20Ets(double ri20Ets) {
		this.ri20Ets = ri20Ets;
	}
	public double getRi40Ets() {
		return ri40Ets;
	}
	public void setRi40Ets(double ri40Ets) {
		this.ri40Ets = ri40Ets;
	}
	public double getMh40Ets() {
		return mh40Ets;
	}
	public void setMh40Ets(double mh40Ets) {
		this.mh40Ets = mh40Ets;
	}
	public double getDh40Ets() {
		return dh40Ets;
	}
	public void setDh40Ets(double dh40Ets) {
		this.dh40Ets = dh40Ets;
	}
	public double getRh40Ets() {
		return rh40Ets;
	}
	public void setRh40Ets(double rh40Ets) {
		this.rh40Ets = rh40Ets;
	}
	public double getDi20Ets() {
		return di20Ets;
	}
	public void setDi20Ets(double di20Ets) {
		this.di20Ets = di20Ets;
	}
	public double getDi40Ets() {
		return di40Ets;
	}
	public void setDi40Ets(double di40Ets) {
		this.di40Ets = di40Ets;
	}
	public double getImco20Ets() {
		return imco20Ets;
	}
	public void setImco20Ets(double imco20Ets) {
		this.imco20Ets = imco20Ets;
	}
	public double getImco40Ets() {
		return imco40Ets;
	}
	public void setImco40Ets(double imco40Ets) {
		this.imco40Ets = imco40Ets;
	}
	public double getMi20Ets() {
		return mi20Ets;
	}
	public void setMi20Ets(double mi20Ets) {
		this.mi20Ets = mi20Ets;
	}
	public double getMi40Ets() {
		return mi40Ets;
	}
	public void setMi40Ets(double mi40Ets) {
		this.mi40Ets = mi40Ets;
	}
	public double getOogi20Ets() {
		return oogi20Ets;
	}
	public void setOogi20Ets(double oogi20Ets) {
		this.oogi20Ets = oogi20Ets;
	}
	public double getOogi40Ets() {
		return oogi40Ets;
	}
	public void setOogi40Ets(double oogi40Ets) {
		this.oogi40Ets = oogi40Ets;
	}
	public double getGeneralMerticEts() {
		return generalMerticEts;
	}
	public void setGeneralMerticEts(double generalMerticEts) {
		this.generalMerticEts = generalMerticEts;
	}
	public double getStevedoreEts() {
		return stevedoreEts;
	}
	public void setStevedoreEts(double stevedoreEts) {
		this.stevedoreEts = stevedoreEts;
	}
	public double getMuntajatCargoEts() {
		return muntajatCargoEts;
	}
	public void setMuntajatCargoEts(double muntajatCargoEts) {
		this.muntajatCargoEts = muntajatCargoEts;
	}
	public double getM20Its() {
		return m20Its;
	}
	public void setM20Its(double m20Its) {
		this.m20Its = m20Its;
	}
	public double getM40Its() {
		return m40Its;
	}
	public void setM40Its(double m40Its) {
		this.m40Its = m40Its;
	}
	public double getM45Its() {
		return m45Its;
	}
	public void setM45Its(double m45Its) {
		this.m45Its = m45Its;
	}
	public double getD20Its() {
		return d20Its;
	}
	public void setD20Its(double d20Its) {
		this.d20Its = d20Its;
	}
	public double getD40Its() {
		return d40Its;
	}
	public void setD40Its(double d40Its) {
		this.d40Its = d40Its;
	}
	public double getD45Its() {
		return d45Its;
	}
	public void setD45Its(double d45Its) {
		this.d45Its = d45Its;
	}
	public double getR20Its() {
		return r20Its;
	}
	public void setR20Its(double r20Its) {
		this.r20Its = r20Its;
	}
	public double getR40Its() {
		return r40Its;
	}
	public void setR40Its(double r40Its) {
		this.r40Its = r40Its;
	}
	public double getOog20Its() {
		return oog20Its;
	}
	public void setOog20Its(double oog20Its) {
		this.oog20Its = oog20Its;
	}
	public double getOog40Its() {
		return oog40Its;
	}
	public void setOog40Its(double oog40Its) {
		this.oog40Its = oog40Its;
	}
	public double getRi20Its() {
		return ri20Its;
	}
	public void setRi20Its(double ri20Its) {
		this.ri20Its = ri20Its;
	}
	public double getRi40Its() {
		return ri40Its;
	}
	public void setRi40Its(double ri40Its) {
		this.ri40Its = ri40Its;
	}
	public double getMh40Its() {
		return mh40Its;
	}
	public void setMh40Its(double mh40Its) {
		this.mh40Its = mh40Its;
	}
	public double getDh40Its() {
		return dh40Its;
	}
	public void setDh40Its(double dh40Its) {
		this.dh40Its = dh40Its;
	}
	public double getRh40Its() {
		return rh40Its;
	}
	public void setRh40Its(double rh40Its) {
		this.rh40Its = rh40Its;
	}
	public double getDi20Its() {
		return di20Its;
	}
	public void setDi20Its(double di20Its) {
		this.di20Its = di20Its;
	}
	public double getDi40Its() {
		return di40Its;
	}
	public void setDi40Its(double di40Its) {
		this.di40Its = di40Its;
	}
	public double getImco20Its() {
		return imco20Its;
	}
	public void setImco20Its(double imco20Its) {
		this.imco20Its = imco20Its;
	}
	public double getImco40Its() {
		return imco40Its;
	}
	public void setImco40Its(double imco40Its) {
		this.imco40Its = imco40Its;
	}
	public double getMi20Its() {
		return mi20Its;
	}
	public void setMi20Its(double mi20Its) {
		this.mi20Its = mi20Its;
	}
	public double getMi40Its() {
		return mi40Its;
	}
	public void setMi40Its(double mi40Its) {
		this.mi40Its = mi40Its;
	}
	public double getOogi20Its() {
		return oogi20Its;
	}
	public void setOogi20Its(double oogi20Its) {
		this.oogi20Its = oogi20Its;
	}
	public double getOogi40Its() {
		return oogi40Its;
	}
	public void setOogi40Its(double oogi40Its) {
		this.oogi40Its = oogi40Its;
	}
	public double getGeneralMerticIts() {
		return generalMerticIts;
	}
	public void setGeneralMerticIts(double generalMerticIts) {
		this.generalMerticIts = generalMerticIts;
	}
	public double getStevedoreIts() {
		return stevedoreIts;
	}
	public void setStevedoreIts(double stevedoreIts) {
		this.stevedoreIts = stevedoreIts;
	}
	public double getMuntajatCargoIts() {
		return muntajatCargoIts;
	}
	public void setMuntajatCargoIts(double muntajatCargoIts) {
		this.muntajatCargoIts = muntajatCargoIts;
	}
	public double getM20Tts() {
		return m20Tts;
	}
	public void setM20Tts(double m20Tts) {
		this.m20Tts = m20Tts;
	}
	public double getM40Tts() {
		return m40Tts;
	}
	public void setM40Tts(double m40Tts) {
		this.m40Tts = m40Tts;
	}
	public double getM45Tts() {
		return m45Tts;
	}
	public void setM45Tts(double m45Tts) {
		this.m45Tts = m45Tts;
	}
	public double getD20Tts() {
		return d20Tts;
	}
	public void setD20Tts(double d20Tts) {
		this.d20Tts = d20Tts;
	}
	public double getD40Tts() {
		return d40Tts;
	}
	public void setD40Tts(double d40Tts) {
		this.d40Tts = d40Tts;
	}
	public double getD45Tts() {
		return d45Tts;
	}
	public void setD45Tts(double d45Tts) {
		this.d45Tts = d45Tts;
	}
	public double getR20Tts() {
		return r20Tts;
	}
	public void setR20Tts(double r20Tts) {
		this.r20Tts = r20Tts;
	}
	public double getR40Tts() {
		return r40Tts;
	}
	public void setR40Tts(double r40Tts) {
		this.r40Tts = r40Tts;
	}
	public double getOog20Tts() {
		return oog20Tts;
	}
	public void setOog20Tts(double oog20Tts) {
		this.oog20Tts = oog20Tts;
	}
	public double getOog40Tts() {
		return oog40Tts;
	}
	public void setOog40Tts(double oog40Tts) {
		this.oog40Tts = oog40Tts;
	}
	public double getRi20Tts() {
		return ri20Tts;
	}
	public void setRi20Tts(double ri20Tts) {
		this.ri20Tts = ri20Tts;
	}
	public double getRi40Tts() {
		return ri40Tts;
	}
	public void setRi40Tts(double ri40Tts) {
		this.ri40Tts = ri40Tts;
	}
	public double getMh40Tts() {
		return mh40Tts;
	}
	public void setMh40Tts(double mh40Tts) {
		this.mh40Tts = mh40Tts;
	}
	public double getDh40Tts() {
		return dh40Tts;
	}
	public void setDh40Tts(double dh40Tts) {
		this.dh40Tts = dh40Tts;
	}
	public double getRh40Tts() {
		return rh40Tts;
	}
	public void setRh40Tts(double rh40Tts) {
		this.rh40Tts = rh40Tts;
	}
	public double getDi20Tts() {
		return di20Tts;
	}
	public void setDi20Tts(double di20Tts) {
		this.di20Tts = di20Tts;
	}
	public double getDi40Tts() {
		return di40Tts;
	}
	public void setDi40Tts(double di40Tts) {
		this.di40Tts = di40Tts;
	}
	public double getImco20Tts() {
		return imco20Tts;
	}
	public void setImco20Tts(double imco20Tts) {
		this.imco20Tts = imco20Tts;
	}
	public double getImco40Tts() {
		return imco40Tts;
	}
	public void setImco40Tts(double imco40Tts) {
		this.imco40Tts = imco40Tts;
	}
	public double getMi20Tts() {
		return mi20Tts;
	}
	public void setMi20Tts(double mi20Tts) {
		this.mi20Tts = mi20Tts;
	}
	public double getMi40Tts() {
		return mi40Tts;
	}
	public void setMi40Tts(double mi40Tts) {
		this.mi40Tts = mi40Tts;
	}
	public double getOogi20Tts() {
		return oogi20Tts;
	}
	public void setOogi20Tts(double oogi20Tts) {
		this.oogi20Tts = oogi20Tts;
	}
	public double getOogi40Tts() {
		return oogi40Tts;
	}
	public void setOogi40Tts(double oogi40Tts) {
		this.oogi40Tts = oogi40Tts;
	}
	public double getGeneralMerticTts() {
		return generalMerticTts;
	}
	public void setGeneralMerticTts(double generalMerticTts) {
		this.generalMerticTts = generalMerticTts;
	}
	public double getStevedoreTts() {
		return stevedoreTts;
	}
	public void setStevedoreTts(double stevedoreTts) {
		this.stevedoreTts = stevedoreTts;
	}
	public double getMuntajatCargoTts() {
		return muntajatCargoTts;
	}
	public void setMuntajatCargoTts(double muntajatCargoTts) {
		this.muntajatCargoTts = muntajatCargoTts;
	}
	public double getM20Ats() {
		return m20Ats;
	}
	public void setM20Ats(double m20Ats) {
		this.m20Ats = m20Ats;
	}
	public double getM40Ats() {
		return m40Ats;
	}
	public void setM40Ats(double m40Ats) {
		this.m40Ats = m40Ats;
	}
	public double getM45Ats() {
		return m45Ats;
	}
	public void setM45Ats(double m45Ats) {
		this.m45Ats = m45Ats;
	}
	public double getD20Ats() {
		return d20Ats;
	}
	public void setD20Ats(double d20Ats) {
		this.d20Ats = d20Ats;
	}
	public double getD40Ats() {
		return d40Ats;
	}
	public void setD40Ats(double d40Ats) {
		this.d40Ats = d40Ats;
	}
	public double getD45Ats() {
		return d45Ats;
	}
	public void setD45Ats(double d45Ats) {
		this.d45Ats = d45Ats;
	}
	public double getR20Ats() {
		return r20Ats;
	}
	public void setR20Ats(double r20Ats) {
		this.r20Ats = r20Ats;
	}
	public double getR40Ats() {
		return r40Ats;
	}
	public void setR40Ats(double r40Ats) {
		this.r40Ats = r40Ats;
	}
	public double getOog20Ats() {
		return oog20Ats;
	}
	public void setOog20Ats(double oog20Ats) {
		this.oog20Ats = oog20Ats;
	}
	public double getOog40Ats() {
		return oog40Ats;
	}
	public void setOog40Ats(double oog40Ats) {
		this.oog40Ats = oog40Ats;
	}
	public double getRi20Ats() {
		return ri20Ats;
	}
	public void setRi20Ats(double ri20Ats) {
		this.ri20Ats = ri20Ats;
	}
	public double getRi40Ats() {
		return ri40Ats;
	}
	public void setRi40Ats(double ri40Ats) {
		this.ri40Ats = ri40Ats;
	}
	public double getMh40Ats() {
		return mh40Ats;
	}
	public void setMh40Ats(double mh40Ats) {
		this.mh40Ats = mh40Ats;
	}
	public double getDh40Ats() {
		return dh40Ats;
	}
	public void setDh40Ats(double dh40Ats) {
		this.dh40Ats = dh40Ats;
	}
	public double getRh40Ats() {
		return rh40Ats;
	}
	public void setRh40Ats(double rh40Ats) {
		this.rh40Ats = rh40Ats;
	}
	public double getDi20Ats() {
		return di20Ats;
	}
	public void setDi20Ats(double di20Ats) {
		this.di20Ats = di20Ats;
	}
	public double getDi40Ats() {
		return di40Ats;
	}
	public void setDi40Ats(double di40Ats) {
		this.di40Ats = di40Ats;
	}
	public double getImco20Ats() {
		return imco20Ats;
	}
	public void setImco20Ats(double imco20Ats) {
		this.imco20Ats = imco20Ats;
	}
	public double getImco40Ats() {
		return imco40Ats;
	}
	public void setImco40Ats(double imco40Ats) {
		this.imco40Ats = imco40Ats;
	}
	public double getMi20Ats() {
		return mi20Ats;
	}
	public void setMi20Ats(double mi20Ats) {
		this.mi20Ats = mi20Ats;
	}
	public double getMi40Ats() {
		return mi40Ats;
	}
	public void setMi40Ats(double mi40Ats) {
		this.mi40Ats = mi40Ats;
	}
	public double getOogi20Ats() {
		return oogi20Ats;
	}
	public void setOogi20Ats(double oogi20Ats) {
		this.oogi20Ats = oogi20Ats;
	}
	public double getOogi40Ats() {
		return oogi40Ats;
	}
	public void setOogi40Ats(double oogi40Ats) {
		this.oogi40Ats = oogi40Ats;
	}
	public double getGeneralMerticAts() {
		return generalMerticAts;
	}
	public void setGeneralMerticAts(double generalMerticAts) {
		this.generalMerticAts = generalMerticAts;
	}
	public double getStevedoreAts() {
		return stevedoreAts;
	}
	public void setStevedoreAts(double stevedoreAts) {
		this.stevedoreAts = stevedoreAts;
	}
	public double getMuntajatCargoAts() {
		return muntajatCargoAts;
	}
	public void setMuntajatCargoAts(double muntajatCargoAts) {
		this.muntajatCargoAts = muntajatCargoAts;
	}
	
	
	private double amount;
	private double gst;
	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public double getGst() {
		return gst;
	}

	public void setGst(double gst) {
		this.gst = gst;
	}
	
	private double d20itt;
	private double d40itt;
	private double d45itt;
	private double m20itt;
	private double m40itt;
	private double itt20Container;
	private double itt40Container;
	private double itt45Container;
	private double ittempty20container;
	private double ittempty40container;
	private double d20totalitt;
	private double d40totalitt;
	private double d45totalitt;
	private double ittempty20totalitt;
	private double ittempty40totalitt;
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

	public String getTax_rate() {
		return tax_rate;
	}

	public void setTax_rate(String tax_rate) {
		this.tax_rate = tax_rate;
	}
	
	private double administrationAndStampDuty;

	public double getAdministrationAndStampDuty() {
		return administrationAndStampDuty;
	}

	public void setAdministrationAndStampDuty(double administrationAndStampDuty) {
		this.administrationAndStampDuty = administrationAndStampDuty;
	}

	public double getM20itt() {
		return m20itt;
	}

	public void setM20itt(double m20itt) {
		this.m20itt = m20itt;
	}

	public double getM40itt() {
		return m40itt;
	}

	public void setM40itt(double m40itt) {
		this.m40itt = m40itt;
	}

	public double getIttempty20container() {
		return ittempty20container;
	}

	public void setIttempty20container(double ittempty20container) {
		this.ittempty20container = ittempty20container;
	}

	public double getIttempty40container() {
		return ittempty40container;
	}

	public void setIttempty40container(double ittempty40container) {
		this.ittempty40container = ittempty40container;
	}

	public double getIttempty20totalitt() {
		return ittempty20totalitt;
	}

	public void setIttempty20totalitt(double ittempty20totalitt) {
		this.ittempty20totalitt = ittempty20totalitt;
	}

	public double getIttempty40totalitt() {
		return ittempty40totalitt;
	}

	public void setIttempty40totalitt(double ittempty40totalitt) {
		this.ittempty40totalitt = ittempty40totalitt;
	}
	
}
