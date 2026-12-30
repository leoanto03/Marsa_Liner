package com.feedertech.finance.controlscreen.tariff.agencytariffdetail;

public class AgencyTariffDetailViewBean {
	private String vessel;
	private String voyage;
	private String emptyImport;
	private String emptyImportRates;
	private String totalEmptyImport;
	private String emptyExport;
	private String emptyExportRates;
	private String totalEmptyExport;
	private String ladenImport;
	private String ladenImportRates;
	private String totalLadenImport;
	private String ladenExport;
	private String ladenExportRates;
	private String totalLadenExport;
	private Integer total;
	private String courier;
	private String other;
	private String husbandaryFee;
	private String communication;
	private String conveyance;
	private String port;
	private String nextVoyage;
	
	private String next_voy;
	private String next_port;
	private String next_seq;
	private Double serviceTax;
	
	public String 	spcl_mty_imports_rate ;
	public String spcl_mty_exports_rate ;
	  public String spcl_laden_imports_rate ;
	  public String spcl_laden_exports_rate ;
	  public String  spcl_mty_imports ;
	  public String spcl_mty_exports ;
	  public String spcl_laden_imports ;
	  public String spcl_laden_exports ;
	  public String  spcl_total_mty_imports ;
	  public String spcl_total_mty_exports ;
	  public String  spcl_total_laden_imports ;
	  public String  spcl_total_laden_exports ;
	  public String exclude_customers ;
	public String sector ;
	public String slot  ;
	public String subslot ;

	
	private String totalmtyimp20;
	private String totalmtyimp40;
	private String totalmtyexp20;
	private String totalmtyexp40;
	private String totalladimp20;
	private String totalladimp40;
	private String totalladexp20;
	private String totalladexp40;
	

	
	
	private String import_empty_basics_payment;
	private String export_empty_basics_payment;
	private String import_laden_basics_payment;
	private String export_laden_basics_payment;
	
	
	
	
	
	
	
	
	
	
	
	

	public String getTotalmtyimp20() {
		return totalmtyimp20;
	}

	public void setTotalmtyimp20(String totalmtyimp20) {
		this.totalmtyimp20 = totalmtyimp20;
	}

	public String getTotalmtyimp40() {
		return totalmtyimp40;
	}

	public void setTotalmtyimp40(String totalmtyimp40) {
		this.totalmtyimp40 = totalmtyimp40;
	}

	public String getTotalmtyexp20() {
		return totalmtyexp20;
	}

	public void setTotalmtyexp20(String totalmtyexp20) {
		this.totalmtyexp20 = totalmtyexp20;
	}

	public String getTotalmtyexp40() {
		return totalmtyexp40;
	}

	public void setTotalmtyexp40(String totalmtyexp40) {
		this.totalmtyexp40 = totalmtyexp40;
	}

	public String getTotalladimp20() {
		return totalladimp20;
	}

	public void setTotalladimp20(String totalladimp20) {
		this.totalladimp20 = totalladimp20;
	}

	public String getTotalladimp40() {
		return totalladimp40;
	}

	public void setTotalladimp40(String totalladimp40) {
		this.totalladimp40 = totalladimp40;
	}

	public String getTotalladexp20() {
		return totalladexp20;
	}

	public void setTotalladexp20(String totalladexp20) {
		this.totalladexp20 = totalladexp20;
	}

	public String getTotalladexp40() {
		return totalladexp40;
	}

	public void setTotalladexp40(String totalladexp40) {
		this.totalladexp40 = totalladexp40;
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

	public String getSpcl_mty_imports_rate() {
		return spcl_mty_imports_rate;
	}

	public void setSpcl_mty_imports_rate(String spcl_mty_imports_rate) {
		this.spcl_mty_imports_rate = spcl_mty_imports_rate;
	}

	public String getSpcl_mty_exports_rate() {
		return spcl_mty_exports_rate;
	}

	public void setSpcl_mty_exports_rate(String spcl_mty_exports_rate) {
		this.spcl_mty_exports_rate = spcl_mty_exports_rate;
	}

	public String getSpcl_laden_imports_rate() {
		return spcl_laden_imports_rate;
	}

	public void setSpcl_laden_imports_rate(String spcl_laden_imports_rate) {
		this.spcl_laden_imports_rate = spcl_laden_imports_rate;
	}

	public String getSpcl_laden_exports_rate() {
		return spcl_laden_exports_rate;
	}

	public void setSpcl_laden_exports_rate(String spcl_laden_exports_rate) {
		this.spcl_laden_exports_rate = spcl_laden_exports_rate;
	}

	public String getSpcl_mty_imports() {
		return spcl_mty_imports;
	}

	public void setSpcl_mty_imports(String spcl_mty_imports) {
		this.spcl_mty_imports = spcl_mty_imports;
	}

	public String getSpcl_mty_exports() {
		return spcl_mty_exports;
	}

	public void setSpcl_mty_exports(String spcl_mty_exports) {
		this.spcl_mty_exports = spcl_mty_exports;
	}

	public String getSpcl_laden_imports() {
		return spcl_laden_imports;
	}

	public void setSpcl_laden_imports(String spcl_laden_imports) {
		this.spcl_laden_imports = spcl_laden_imports;
	}

	public String getSpcl_laden_exports() {
		return spcl_laden_exports;
	}

	public void setSpcl_laden_exports(String spcl_laden_exports) {
		this.spcl_laden_exports = spcl_laden_exports;
	}

	public String getSpcl_total_mty_imports() {
		return spcl_total_mty_imports;
	}

	public void setSpcl_total_mty_imports(String spcl_total_mty_imports) {
		this.spcl_total_mty_imports = spcl_total_mty_imports;
	}

	public String getSpcl_total_mty_exports() {
		return spcl_total_mty_exports;
	}

	public void setSpcl_total_mty_exports(String spcl_total_mty_exports) {
		this.spcl_total_mty_exports = spcl_total_mty_exports;
	}

	public String getSpcl_total_laden_imports() {
		return spcl_total_laden_imports;
	}

	public void setSpcl_total_laden_imports(String spcl_total_laden_imports) {
		this.spcl_total_laden_imports = spcl_total_laden_imports;
	}

	public String getSpcl_total_laden_exports() {
		return spcl_total_laden_exports;
	}

	public void setSpcl_total_laden_exports(String spcl_total_laden_exports) {
		this.spcl_total_laden_exports = spcl_total_laden_exports;
	}

	public String getExclude_customers() {
		return exclude_customers;
	}

	public void setExclude_customers(String exclude_customers) {
		this.exclude_customers = exclude_customers;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public String getSubslot() {
		return subslot;
	}

	public void setSubslot(String subslot) {
		this.subslot = subslot;
	}

	public String getCourier() {
		return courier;
	}

	public void setCourier(String courier) {
		this.courier = courier;
	}

	public String getOther() {
		return other;
	}

	public void setOther(String other) {
		this.other = other;
	}

	public String getHusbandaryFee() {
		return husbandaryFee;
	}

	public void setHusbandaryFee(String husbandaryFee) {
		this.husbandaryFee = husbandaryFee;
	}

	public String getCommunication() {
		return communication;
	}

	public void setCommunication(String communication) {
		this.communication = communication;
	}

	public String getConveyance() {
		return conveyance;
	}

	public void setConveyance(String conveyance) {
		this.conveyance = conveyance;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getEmptyImport() {
		return emptyImport;
	}

	public void setEmptyImport(String emptyImport) {
		this.emptyImport = emptyImport;
	}

	public String getEmptyImportRates() {
		return emptyImportRates;
	}

	public void setEmptyImportRates(String emptyImportRates) {
		this.emptyImportRates = emptyImportRates;
	}

	public String getTotalEmptyImport() {
		return totalEmptyImport;
	}

	public void setTotalEmptyImport(String totalEmptyImport) {
		this.totalEmptyImport = totalEmptyImport;
	}

	public String getEmptyExport() {
		return emptyExport;
	}

	public void setEmptyExport(String emptyExport) {
		this.emptyExport = emptyExport;
	}

	public String getEmptyExportRates() {
		return emptyExportRates;
	}

	public void setEmptyExportRates(String emptyExportRates) {
		this.emptyExportRates = emptyExportRates;
	}

	public String getTotalEmptyExport() {
		return totalEmptyExport;
	}

	public void setTotalEmptyExport(String totalEmptyExport) {
		this.totalEmptyExport = totalEmptyExport;
	}

	public String getLadenImport() {
		return ladenImport;
	}

	public void setLadenImport(String ladenImport) {
		this.ladenImport = ladenImport;
	}

	public String getLadenImportRates() {
		return ladenImportRates;
	}

	public void setLadenImportRates(String ladenImportRates) {
		this.ladenImportRates = ladenImportRates;
	}

	public String getTotalLadenImport() {
		return totalLadenImport;
	}

	public void setTotalLadenImport(String totalLadenImport) {
		this.totalLadenImport = totalLadenImport;
	}

	public String getLadenExport() {
		return ladenExport;
	}

	public void setLadenExport(String ladenExport) {
		this.ladenExport = ladenExport;
	}

	public String getLadenExportRates() {
		return ladenExportRates;
	}

	public void setLadenExportRates(String ladenExportRates) {
		this.ladenExportRates = ladenExportRates;
	}

	public String getTotalLadenExport() {
		return totalLadenExport;
	}

	public void setTotalLadenExport(String totalLadenExport) {
		this.totalLadenExport = totalLadenExport;
	}

	public Integer getTotal() {
		return total;
	}

	public void setTotal(Integer total) {
		this.total = total;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getNextVoyage() {
		return nextVoyage;
	}

	public void setNextVoyage(String nextVoyage) {
		this.nextVoyage = nextVoyage;
	}

	public String getNext_voy() {
		return next_voy;
	}

	public void setNext_voy(String next_voy) {
		this.next_voy = next_voy;
	}

	public String getNext_port() {
		return next_port;
	}

	public void setNext_port(String next_port) {
		this.next_port = next_port;
	}

	public String getNext_seq() {
		return next_seq;
	}

	public void setNext_seq(String next_seq) {
		this.next_seq = next_seq;
	}

	public Double getServiceTax() {
		return serviceTax;
	}

	public void setServiceTax(Double serviceTax) {
		this.serviceTax = serviceTax;
	}

	
	private double ladenExport20Rate;
	private double ladenExport40Rate;
	private double ladenExport20;
	private double ladenExport40;
	private double ladenExport20Total;
	private double ladenExport40Total;


	public double getLadenExport20Rate() {
		return ladenExport20Rate;
	}

	public void setLadenExport20Rate(double ladenExport20Rate) {
		this.ladenExport20Rate = ladenExport20Rate;
	}

	public double getLadenExport40Rate() {
		return ladenExport40Rate;
	}

	public void setLadenExport40Rate(double ladenExport40Rate) {
		this.ladenExport40Rate = ladenExport40Rate;
	}

	public double getLadenExport20() {
		return ladenExport20;
	}

	public void setLadenExport20(double ladenExport20) {
		this.ladenExport20 = ladenExport20;
	}

	public double getLadenExport40() {
		return ladenExport40;
	}

	public void setLadenExport40(double ladenExport40) {
		this.ladenExport40 = ladenExport40;
	}

	public double getLadenExport20Total() {
		return ladenExport20Total;
	}

	public void setLadenExport20Total(double ladenExport20Total) {
		this.ladenExport20Total = ladenExport20Total;
	}

	public double getLadenExport40Total() {
		return ladenExport40Total;
	}

	public void setLadenExport40Total(double ladenExport40Total) {
		this.ladenExport40Total = ladenExport40Total;
	}
	
	
	private String portOnly;


	public String getPortOnly() {
		return portOnly;
	}

	public void setPortOnly(String portOnly) {
		this.portOnly = portOnly;
	}
	
	
	
}
