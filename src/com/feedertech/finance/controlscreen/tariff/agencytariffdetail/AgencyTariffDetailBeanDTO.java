package com.feedertech.finance.controlscreen.tariff.agencytariffdetail;

public class AgencyTariffDetailBeanDTO {
	
	private String estimatePassCheck;
	private String company;
	private String voyageCode;
	private String portCode;
	private String portseq;
	private String voyage;
	private String VesselCode;
	private Double estAmt =0.0;
	
	private Double mtyImports=0.0;
	private Double mtyExports=0.0;
	private Double glabvaMtyExports=0.0;
	private Double ladenImports=0.0;
	private Double ladenExports=0.0;
	private Double glabvaLadenExports=0.0;

	private Double totalMtyImports=0.0;
	private Double totalMtyExports=0.0;
	private Double totalLadenImports=0.0;
	private Double totalLadenExports=0.0;
	private Double totalGlabvaLadenExports=0.0;
	private Double totalGlabvaMtyExports=0.0;

	private Double  mtyImportsRate=0.0;
	private Double mtyExportsRate=0.0;
	private Double ladenImportsRate=0.0;
	private Double ladenExportsRate=0.0;

	private Double husbandaryFee=0.0;
	private Double communication=0.0;
	private Double conveyance=0.0;
	private Double others=0.0;
	private Double courier=0.0;

	private String activityCode;
	private boolean singHusbandryCheck=false ;

	private String Agent ;

	private Double total= 0.0;
	private Double lumpSum= 0.0;
	private Double vesselHandlingCharges= 0.0;
	private Double commission= 0.0;
	private Double serviceTax= 0.0;
	private String vslOPtr;
	
	private Double OOGImports;
	private Double OOGExports;
	private String sector ;
	private String customers ;
	private String slot ;
	private String subSlot ;
	
	private Double spclmtyImports= 0.0;
	private Double spclmtyExports= 0.0;
	private Double spclladenImports= 0.0;
	private Double spclladenExports= 0.0;

	private Double spcltotalMtyImports= 0.0;
	private Double spcltotalMtyExports= 0.0;
	private Double spcltotalLadenImports= 0.0;
	private Double spcltotalLadenExports= 0.0;

	private Double  spclmtyImportsRate = 0.0;
	private Double spclmtyExportsRate = 0.0;
	private Double spclladenImportsRate= 0.0;
	private Double spclladenExportsRate= 0.0;
	
	private Double mtyImports1= 0.0;
	private Double mtyExports1= 0.0;
	private Double ladenImports1= 0.0;
	private Double ladenExports1= 0.0;

	private Double totalMtyImports1= 0.0;
	private Double totalMtyExports1= 0.0;
	private Double totalLadenImports1= 0.0;
	private Double totalLadenExports1= 0.0;
	
	
	private Double mtyImports20=0.0;
	private Double mtyImports40=0.0;
	private Double mtyExports20=0.0;
	private Double mtyExports40=0.0;
	private Double glabvaMtyExports20=0.0;
	private Double glabvaMtyExports40=0.0;
	

	private Double ladenImports20=0.0;
	private Double ladenImports40=0.0;
	private Double ladenExports20=0.0;
	private Double ladenExports40=0.0;
	private Double glabvaLadenExports20=0.0;
	private Double glabvaLadenExports40=0.0;
	
	private Double splmtyImports20=0.0;
	private Double splmtyImports40=0.0;
	private Double splmtyExports20=0.0;
	private Double splmtyExports40=0.0;	
	

	private Double splladenImports20=0.0;
	private Double splladenImports40=0.0;
	private Double splladenExports20=0.0;
	private Double splladenExports40=0.0;
	
	private String currency;
	private String exgRate;
	
	
	
	
	
	
	public String getExgRate() {
		return exgRate;
	}
	public void setExgRate(String exgRate) {
		this.exgRate = exgRate;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public Double getTotalGlabvaLadenExports() {
		return totalGlabvaLadenExports;
	}
	public void setTotalGlabvaLadenExports(Double totalGlabvaLadenExports) {
		this.totalGlabvaLadenExports = totalGlabvaLadenExports;
	}
	public Double getTotalGlabvaMtyExports() {
		return totalGlabvaMtyExports;
	}
	public void setTotalGlabvaMtyExports(Double totalGlabvaMtyExports) {
		this.totalGlabvaMtyExports = totalGlabvaMtyExports;
	}
	public Double getGlabvaLadenExports() {
		return glabvaLadenExports;
	}
	public void setGlabvaLadenExports(Double glabvaLadenExports) {
		this.glabvaLadenExports = glabvaLadenExports;
	}
	public Double getGlabvaLadenExports20() {
		return glabvaLadenExports20;
	}
	public void setGlabvaLadenExports20(Double glabvaLadenExports20) {
		this.glabvaLadenExports20 = glabvaLadenExports20;
	}
	public Double getGlabvaLadenExports40() {
		return glabvaLadenExports40;
	}
	public void setGlabvaLadenExports40(Double glabvaLadenExports40) {
		this.glabvaLadenExports40 = glabvaLadenExports40;
	}
	public Double getGlabvaMtyExports() {
		return glabvaMtyExports;
	}
	public void setGlabvaMtyExports(Double glabvaMtyExports) {
		this.glabvaMtyExports = glabvaMtyExports;
	}
	public Double getGlabvaMtyExports20() {
		return glabvaMtyExports20;
	}
	public void setGlabvaMtyExports20(Double glabvaMtyExports20) {
		this.glabvaMtyExports20 = glabvaMtyExports20;
	}
	public Double getGlabvaMtyExports40() {
		return glabvaMtyExports40;
	}
	public void setGlabvaMtyExports40(Double glabvaMtyExports40) {
		this.glabvaMtyExports40 = glabvaMtyExports40;
	}
	public Double getSplmtyImports20() {
		return splmtyImports20;
	}
	public void setSplmtyImports20(Double splmtyImports20) {
		this.splmtyImports20 = splmtyImports20;
	}
	public Double getSplmtyImports40() {
		return splmtyImports40;
	}
	public void setSplmtyImports40(Double splmtyImports40) {
		this.splmtyImports40 = splmtyImports40;
	}
	public Double getSplmtyExports20() {
		return splmtyExports20;
	}
	public void setSplmtyExports20(Double splmtyExports20) {
		this.splmtyExports20 = splmtyExports20;
	}
	public Double getSplmtyExports40() {
		return splmtyExports40;
	}
	public void setSplmtyExports40(Double splmtyExports40) {
		this.splmtyExports40 = splmtyExports40;
	}
	public Double getSplladenImports20() {
		return splladenImports20;
	}
	public void setSplladenImports20(Double splladenImports20) {
		this.splladenImports20 = splladenImports20;
	}
	public Double getSplladenImports40() {
		return splladenImports40;
	}
	public void setSplladenImports40(Double splladenImports40) {
		this.splladenImports40 = splladenImports40;
	}
	public Double getSplladenExports20() {
		return splladenExports20;
	}
	public void setSplladenExports20(Double splladenExports20) {
		this.splladenExports20 = splladenExports20;
	}
	public Double getSplladenExports40() {
		return splladenExports40;
	}
	public void setSplladenExports40(Double splladenExports40) {
		this.splladenExports40 = splladenExports40;
	}


	private String ladenexportrate ;
	private String ladenimportrate ;
	private String mtyexportrate ;
	private String mtyimportrate ;


	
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
	public Double getLadenExports40() {
		return ladenExports40;
	}
	public void setLadenExports40(Double ladenExports40) {
		this.ladenExports40 = ladenExports40;
	}
	public Double getMtyImports20() {
		return mtyImports20;
	}
	public void setMtyImports20(Double mtyImports20) {
		this.mtyImports20 = mtyImports20;
	}
	public Double getMtyImports40() {
		return mtyImports40;
	}
	public void setMtyImports40(Double mtyImports40) {
		this.mtyImports40 = mtyImports40;
	}
	public Double getMtyExports20() {
		return mtyExports20;
	}
	public void setMtyExports20(Double mtyExports20) {
		this.mtyExports20 = mtyExports20;
	}
	public Double getMtyExports40() {
		return mtyExports40;
	}
	public void setMtyExports40(Double mtyExports40) {
		this.mtyExports40 = mtyExports40;
	}
	public Double getLadenImports20() {
		return ladenImports20;
	}
	public void setLadenImports20(Double ladenImports20) {
		this.ladenImports20 = ladenImports20;
	}
	public Double getLadenImports40() {
		return ladenImports40;
	}
	public void setLadenImports40(Double ladenImports40) {
		this.ladenImports40 = ladenImports40;
	}
	public Double getLadenExports20() {
		return ladenExports20;
	}
	public void setLadenExports20(Double ladenExports20) {
		this.ladenExports20 = ladenExports20;
	}
	
	public String getLadenexportrate() {
		return ladenexportrate;
	}
	public void setLadenexportrate(String ladenexportrate) {
		this.ladenexportrate = ladenexportrate;
	}
	public String getLadenimportrate() {
		return ladenimportrate;
	}
	public void setLadenimportrate(String ladenimportrate) {
		this.ladenimportrate = ladenimportrate;
	}
	public String getMtyexportrate() {
		return mtyexportrate;
	}
	public void setMtyexportrate(String mtyexportrate) {
		this.mtyexportrate = mtyexportrate;
	}
	public String getMtyimportrate() {
		return mtyimportrate;
	}
	public void setMtyimportrate(String mtyimportrate) {
		this.mtyimportrate = mtyimportrate;
	}
	public String getEstimatePassCheck() {
		return estimatePassCheck;
	}
	public void setEstimatePassCheck(String estimatePassCheck) {
		this.estimatePassCheck = estimatePassCheck;
	}
	public Double getEstAmt() {
		return estAmt;
	}
	public void setEstAmt(Double estAmt) {
		this.estAmt = estAmt;
	}
	public Double getMtyImports1() {
		return mtyImports1;
	}
	public void setMtyImports1(Double mtyImports1) {
		this.mtyImports1 = mtyImports1;
	}
	public Double getMtyExports1() {
		return mtyExports1;
	}
	public void setMtyExports1(Double mtyExports1) {
		this.mtyExports1 = mtyExports1;
	}
	public Double getLadenImports1() {
		return ladenImports1;
	}
	public void setLadenImports1(Double ladenImports1) {
		this.ladenImports1 = ladenImports1;
	}
	public Double getLadenExports1() {
		return ladenExports1;
	}
	public void setLadenExports1(Double ladenExports1) {
		this.ladenExports1 = ladenExports1;
	}
	public Double getTotalMtyImports1() {
		return totalMtyImports1;
	}
	public void setTotalMtyImports1(Double totalMtyImports1) {
		this.totalMtyImports1 = totalMtyImports1;
	}
	public Double getTotalMtyExports1() {
		return totalMtyExports1;
	}
	public void setTotalMtyExports1(Double totalMtyExports1) {
		this.totalMtyExports1 = totalMtyExports1;
	}
	public Double getTotalLadenImports1() {
		return totalLadenImports1;
	}
	public void setTotalLadenImports1(Double totalLadenImports1) {
		this.totalLadenImports1 = totalLadenImports1;
	}
	public Double getTotalLadenExports1() {
		return totalLadenExports1;
	}
	public void setTotalLadenExports1(Double totalLadenExports1) {
		this.totalLadenExports1 = totalLadenExports1;
	}
	public String getCustomers() {
		return customers;
	}
	public void setCustomers(String customers) {
		this.customers = customers;
	}
	public String getSlot() {
		return slot;
	}
	public void setSlot(String slot) {
		this.slot = slot;
	}
	public String getSubSlot() {
		return subSlot;
	}
	public void setSubSlot(String subSlot) {
		this.subSlot = subSlot;
	}
	public Double getSpclmtyImports() {
		return spclmtyImports;
	}
	public void setSpclmtyImports(Double spclmtyImports) {
		this.spclmtyImports = spclmtyImports;
	}
	public Double getSpclmtyExports() {
		return spclmtyExports;
	}
	public void setSpclmtyExports(Double spclmtyExports) {
		this.spclmtyExports = spclmtyExports;
	}
	public Double getSpclladenImports() {
		return spclladenImports;
	}
	public void setSpclladenImports(Double spclladenImports) {
		this.spclladenImports = spclladenImports;
	}
	public Double getSpclladenExports() {
		return spclladenExports;
	}
	public void setSpclladenExports(Double spclladenExports) {
		this.spclladenExports = spclladenExports;
	}
	public Double getSpcltotalMtyImports() {
		return spcltotalMtyImports;
	}
	public void setSpcltotalMtyImports(Double spcltotalMtyImports) {
		this.spcltotalMtyImports = spcltotalMtyImports;
	}
	public Double getSpcltotalMtyExports() {
		return spcltotalMtyExports;
	}
	public void setSpcltotalMtyExports(Double spcltotalMtyExports) {
		this.spcltotalMtyExports = spcltotalMtyExports;
	}
	public Double getSpcltotalLadenImports() {
		return spcltotalLadenImports;
	}
	public void setSpcltotalLadenImports(Double spcltotalLadenImports) {
		this.spcltotalLadenImports = spcltotalLadenImports;
	}
	public Double getSpcltotalLadenExports() {
		return spcltotalLadenExports;
	}
	public void setSpcltotalLadenExports(Double spcltotalLadenExports) {
		this.spcltotalLadenExports = spcltotalLadenExports;
	}
	public Double getSpclmtyImportsRate() {
		return spclmtyImportsRate;
	}
	public void setSpclmtyImportsRate(Double spclmtyImportsRate) {
		this.spclmtyImportsRate = spclmtyImportsRate;
	}
	public Double getSpclmtyExportsRate() {
		return spclmtyExportsRate;
	}
	public void setSpclmtyExportsRate(Double spclmtyExportsRate) {
		this.spclmtyExportsRate = spclmtyExportsRate;
	}
	public Double getSpclladenImportsRate() {
		return spclladenImportsRate;
	}
	public void setSpclladenImportsRate(Double spclladenImportsRate) {
		this.spclladenImportsRate = spclladenImportsRate;
	}
	public Double getSpclladenExportsRate() {
		return spclladenExportsRate;
	}
	public void setSpclladenExportsRate(Double spclladenExportsRate) {
		this.spclladenExportsRate = spclladenExportsRate;
	}
	public String getSector() {
		return sector;
	}
	public void setSector(String sector) {
		this.sector = sector;
	}
	public Double getMtyImports() {
		return mtyImports;
	}
	public void setMtyImports(Double mtyImports) {
		this.mtyImports = mtyImports;
	}
	public Double getMtyExports() {
		return mtyExports;
	}
	public void setMtyExports(Double mtyExports) {
		this.mtyExports = mtyExports;
	}
	public Double getLadenImports() {
		return ladenImports;
	}
	public void setLadenImports(Double ladenImports) {
		this.ladenImports = ladenImports;
	}
	public Double getLadenExports() {
		return ladenExports;
	}
	public void setLadenExports(Double ladenExports) {
		this.ladenExports = ladenExports;
	}
	public Double getTotalMtyImports() {
		return totalMtyImports;
	}
	public void setTotalMtyImports(Double totalMtyImports) {
		this.totalMtyImports = totalMtyImports;
	}
	public Double getTotalMtyExports() {
		return totalMtyExports;
	}
	public void setTotalMtyExports(Double totalMtyExports) {
		this.totalMtyExports = totalMtyExports;
	}
	public Double getTotalLadenImports() {
		return totalLadenImports;
	}
	public void setTotalLadenImports(Double totalLadenImports) {
		this.totalLadenImports = totalLadenImports;
	}
	public Double getTotalLadenExports() {
		return totalLadenExports;
	}
	public void setTotalLadenExports(Double totalLadenExports) {
		this.totalLadenExports = totalLadenExports;
	}
	public Double getMtyImportsRate() {
		return mtyImportsRate;
	}
	public void setMtyImportsRate(Double mtyImportsRate) {
		this.mtyImportsRate = mtyImportsRate;
	}
	public Double getMtyExportsRate() {
		return mtyExportsRate;
	}
	public void setMtyExportsRate(Double mtyExportsRate) {
		this.mtyExportsRate = mtyExportsRate;
	}
	public Double getLadenImportsRate() {
		return ladenImportsRate;
	}
	public void setLadenImportsRate(Double ladenImportsRate) {
		this.ladenImportsRate = ladenImportsRate;
	}
	public Double getLadenExportsRate() {
		return ladenExportsRate;
	}
	public void setLadenExportsRate(Double ladenExportsRate) {
		this.ladenExportsRate = ladenExportsRate;
	}
	public Double getHusbandaryFee() {
		return husbandaryFee;
	}
	public void setHusbandaryFee(Double husbandaryFee) {
		this.husbandaryFee = husbandaryFee;
	}
	public Double getCommunication() {
		return communication;
	}
	public void setCommunication(Double communication) {
		this.communication = communication;
	}
	public Double getConveyance() {
		return conveyance;
	}
	public void setConveyance(Double conveyance) {
		this.conveyance = conveyance;
	}
	public Double getOthers() {
		return others;
	}
	public void setOthers(Double others) {
		this.others = others;
	}
	public Double getCourier() {
		return courier;
	}
	public void setCourier(Double courier) {
		this.courier = courier;
	}
	public String getActivityCode() {
		return activityCode;
	}
	public void setActivityCode(String activityCode) {
		this.activityCode = activityCode;
	}
	public String getAgent() {
		return Agent;
	}
	public void setAgent(String agent) {
		Agent = agent;
	}
	public Double getTotal() {
		return total;
	}
	public void setTotal(Double total) {
		this.total = total;
	}
	public Double getLumpSum() {
		return lumpSum;
	}
	public void setLumpSum(Double lumpSum) {
		this.lumpSum = lumpSum;
	}
	public Double getVesselHandlingCharges() {
		return vesselHandlingCharges;
	}
	public void setVesselHandlingCharges(Double vesselHandlingCharges) {
		this.vesselHandlingCharges = vesselHandlingCharges;
	}
	public Double getCommission() {
		return commission;
	}
	public void setCommission(Double commission) {
		this.commission = commission;
	}
	public String getVslOPtr() {
		return vslOPtr;
	}
	public void setVslOPtr(String vslOPtr) {
		this.vslOPtr = vslOPtr;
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
	public String getPortseq() {
		return portseq;
	}
	public void setPortseq(String portseq) {
		this.portseq = portseq;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getVesselCode() {
		return VesselCode;
	}
	public void setVesselCode(String vesselCode) {
		VesselCode = vesselCode;
	}
	public Double getServiceTax() {
		return serviceTax;
	}
	public void setServiceTax(Double serviceTax) {
		this.serviceTax = serviceTax;
	}
	public String getCompany() {
		return company;
	}
	public void setCompany(String company) {
		this.company = company;
	}
	public Double getOOGImports() {
		return OOGImports;
	}
	public void setOOGImports(Double oOGImports) {
		OOGImports = oOGImports;
	}
	public Double getOOGExports() {
		return OOGExports;
	}
	public void setOOGExports(Double oOGExports) {
		OOGExports = oOGExports;
	}
	public boolean isSingHusbandryCheck() {
		return singHusbandryCheck;
	}
	public void setSingHusbandryCheck(boolean singHusbandryCheck) {
		this.singHusbandryCheck = singHusbandryCheck;
	}
	
	
	private double exportLaden20Cnt;
	private double exportLaden40Cnt;
	
	private double exportLaden20;
	private double exportLaden40;


	public double getExportLaden20Cnt() {
		return exportLaden20Cnt;
	}
	public void setExportLaden20Cnt(double exportLaden20Cnt) {
		this.exportLaden20Cnt = exportLaden20Cnt;
	}
	public double getExportLaden40Cnt() {
		return exportLaden40Cnt;
	}
	public void setExportLaden40Cnt(double exportLaden40Cnt) {
		this.exportLaden40Cnt = exportLaden40Cnt;
	}
	public double getExportLaden20() {
		return exportLaden20;
	}
	public void setExportLaden20(double exportLaden20) {
		this.exportLaden20 = exportLaden20;
	}
	public double getExportLaden40() {
		return exportLaden40;
	}
	public void setExportLaden40(double exportLaden40) {
		this.exportLaden40 = exportLaden40;
	}

	private Double supervisionFees = 0.0;
	private Double transportationSundriesFee = 0.0;

	public Double getSupervisionFees() {
		return supervisionFees;
	}
	public void setSupervisionFees(Double supervisionFees) {
		this.supervisionFees = supervisionFees;
	}
	public Double getTransportationSundriesFee() {
		return transportationSundriesFee;
	}
	public void setTransportationSundriesFee(Double transportationSundriesFee) {
		this.transportationSundriesFee = transportationSundriesFee;
	}
	
	private Double gst = 0.0;

    public Double getGst() {
		return gst;
	}
	public void setGst(Double gst) {
		this.gst = gst;
	}
	
	private Double dardanellesIn = 0.0;
	private Double dardanellesOut = 0.0;
	private Double communicationsDardanellesIn = 0.0;
	private Double communicationsDardanellesOut = 0.0;

    public Double getDardanellesIn() {
		return dardanellesIn;
	}
	public void setDardanellesIn(Double dardanellesIn) {
		this.dardanellesIn = dardanellesIn;
	}
	public Double getDardanellesOut() {
		return dardanellesOut;
	}
	public void setDardanellesOut(Double dardanellesOut) {
		this.dardanellesOut = dardanellesOut;
	}
	public Double getCommunicationsDardanellesIn() {
		return communicationsDardanellesIn;
	}
	public void setCommunicationsDardanellesIn(Double communicationsDardanellesIn) {
		this.communicationsDardanellesIn = communicationsDardanellesIn;
	}
	public Double getCommunicationsDardanellesOut() {
		return communicationsDardanellesOut;
	}
	public void setCommunicationsDardanellesOut(Double communicationsDardanellesOut) {
		this.communicationsDardanellesOut = communicationsDardanellesOut;
	}
	
	private Double informationServiceFees = 0.0;

    public Double getInformationServiceFees() {
		return informationServiceFees;
	}
	public void setInformationServiceFees(Double informationServiceFees) {
		this.informationServiceFees = informationServiceFees;
	}
	
	private String transhipmentCurrency;

    public String getTranshipmentCurrency() {
		return transhipmentCurrency;
	}
	public void setTranshipmentCurrency(String transhipmentCurrency) {
		this.transhipmentCurrency = transhipmentCurrency;
	}
	
	private String transhipmentExgRate;
	
    public String getTranshipmentExgRate() {
		return transhipmentExgRate;
	}
	public void setTranshipmentExgRate(String transhipmentExgRate) {
		this.transhipmentExgRate = transhipmentExgRate;
	}
	
	private Double ladenExportTwentyRate = 0.0;
	private Double ladenExportFourtyRate = 0.0;
	private Double mtyExportTwentyRate = 0.0;
	private Double mtyExportFourtyRate = 0.0;
	private Double ladenImportTwentyRate = 0.0;
	private Double ladenImportFourtyRate = 0.0;
	private Double mtyImportTwentyRate = 0.0;
	private Double mtyImportFourtyRate = 0.0;

    public Double getLadenExportTwentyRate() {
		return ladenExportTwentyRate;
	}
	public void setLadenExportTwentyRate(Double ladenExportTwentyRate) {
		this.ladenExportTwentyRate = ladenExportTwentyRate;
	}
	public Double getLadenExportFourtyRate() {
		return ladenExportFourtyRate;
	}
	public void setLadenExportFourtyRate(Double ladenExportFourtyRate) {
		this.ladenExportFourtyRate = ladenExportFourtyRate;
	}
	public Double getMtyExportTwentyRate() {
		return mtyExportTwentyRate;
	}
	public void setMtyExportTwentyRate(Double mtyExportTwentyRate) {
		this.mtyExportTwentyRate = mtyExportTwentyRate;
	}
	public Double getMtyExportFourtyRate() {
		return mtyExportFourtyRate;
	}
	public void setMtyExportFourtyRate(Double mtyExportFourtyRate) {
		this.mtyExportFourtyRate = mtyExportFourtyRate;
	}
	public Double getLadenImportTwentyRate() {
		return ladenImportTwentyRate;
	}
	public void setLadenImportTwentyRate(Double ladenImportTwentyRate) {
		this.ladenImportTwentyRate = ladenImportTwentyRate;
	}
	public Double getLadenImportFourtyRate() {
		return ladenImportFourtyRate;
	}
	public void setLadenImportFourtyRate(Double ladenImportFourtyRate) {
		this.ladenImportFourtyRate = ladenImportFourtyRate;
	}
	public Double getMtyImportTwentyRate() {
		return mtyImportTwentyRate;
	}
	public void setMtyImportTwentyRate(Double mtyImportTwentyRate) {
		this.mtyImportTwentyRate = mtyImportTwentyRate;
	}
	public Double getMtyImportFourtyRate() {
		return mtyImportFourtyRate;
	}
	public void setMtyImportFourtyRate(Double mtyImportFourtyRate) {
		this.mtyImportFourtyRate = mtyImportFourtyRate;
	}
	
	private Double totalMtyTwentyImports = 0.0;
	private Double totalMtyFourtyImports = 0.0;
	private Double totalMtyTwentyExports = 0.0;
	private Double totalMtyFourtyExports = 0.0;
	private Double totalLadenTwentyImports = 0.0;
	private Double totalLadenFourtyImports = 0.0;
	private Double totalLadenTwentyExports = 0.0;
	private Double totalLadenFourtyExports = 0.0;

    public Double getTotalMtyTwentyImports() {
		return totalMtyTwentyImports;
	}
	public void setTotalMtyTwentyImports(Double totalMtyTwentyImports) {
		this.totalMtyTwentyImports = totalMtyTwentyImports;
	}
	public Double getTotalMtyFourtyImports() {
		return totalMtyFourtyImports;
	}
	public void setTotalMtyFourtyImports(Double totalMtyFourtyImports) {
		this.totalMtyFourtyImports = totalMtyFourtyImports;
	}
	public Double getTotalMtyTwentyExports() {
		return totalMtyTwentyExports;
	}
	public void setTotalMtyTwentyExports(Double totalMtyTwentyExports) {
		this.totalMtyTwentyExports = totalMtyTwentyExports;
	}
	public Double getTotalMtyFourtyExports() {
		return totalMtyFourtyExports;
	}
	public void setTotalMtyFourtyExports(Double totalMtyFourtyExports) {
		this.totalMtyFourtyExports = totalMtyFourtyExports;
	}
	public Double getTotalLadenTwentyImports() {
		return totalLadenTwentyImports;
	}
	public void setTotalLadenTwentyImports(Double totalLadenTwentyImports) {
		this.totalLadenTwentyImports = totalLadenTwentyImports;
	}
	public Double getTotalLadenFourtyImports() {
		return totalLadenFourtyImports;
	}
	public void setTotalLadenFourtyImports(Double totalLadenFourtyImports) {
		this.totalLadenFourtyImports = totalLadenFourtyImports;
	}
	public Double getTotalLadenTwentyExports() {
		return totalLadenTwentyExports;
	}
	public void setTotalLadenTwentyExports(Double totalLadenTwentyExports) {
		this.totalLadenTwentyExports = totalLadenTwentyExports;
	}
	public Double getTotalLadenFourtyExports() {
		return totalLadenFourtyExports;
	}
	public void setTotalLadenFourtyExports(Double totalLadenFourtyExports) {
		this.totalLadenFourtyExports = totalLadenFourtyExports;
	}
	
	private Double transLadenExportTwentyRate = 0.0;
	private Double transLadenExportFourtyRate = 0.0;
	private Double transMtyExportTwentyRate = 0.0;
	private Double transMtyExportFourtyRate = 0.0;
	private Double transLadenImportTwentyRate = 0.0;
	private Double transLadenImportFourtyRate = 0.0;
	private Double transMtyImportTwentyRate = 0.0;
	private Double transMtyImportFourtyRate = 0.0;
	
	private Double totalTransMtyTwentyImports = 0.0;
	private Double totalTransMtyFourtyImports = 0.0;
	private Double totalTransMtyTwentyExports = 0.0;
	private Double totalTransMtyFourtyExports = 0.0;
	private Double totalTransLadenTwentyImports = 0.0;
	private Double totalTransLadenFourtyImports = 0.0;
	private Double totalTransLadenTwentyExports = 0.0;
	private Double totalTransLadenFourtyExports = 0.0;

    public Double getTransLadenExportTwentyRate() {
		return transLadenExportTwentyRate;
	}
	public void setTransLadenExportTwentyRate(Double transLadenExportTwentyRate) {
		this.transLadenExportTwentyRate = transLadenExportTwentyRate;
	}
	public Double getTransLadenExportFourtyRate() {
		return transLadenExportFourtyRate;
	}
	public void setTransLadenExportFourtyRate(Double transLadenExportFourtyRate) {
		this.transLadenExportFourtyRate = transLadenExportFourtyRate;
	}
	public Double getTransMtyExportTwentyRate() {
		return transMtyExportTwentyRate;
	}
	public void setTransMtyExportTwentyRate(Double transMtyExportTwentyRate) {
		this.transMtyExportTwentyRate = transMtyExportTwentyRate;
	}
	public Double getTransMtyExportFourtyRate() {
		return transMtyExportFourtyRate;
	}
	public void setTransMtyExportFourtyRate(Double transMtyExportFourtyRate) {
		this.transMtyExportFourtyRate = transMtyExportFourtyRate;
	}
	public Double getTransLadenImportTwentyRate() {
		return transLadenImportTwentyRate;
	}
	public void setTransLadenImportTwentyRate(Double transLadenImportTwentyRate) {
		this.transLadenImportTwentyRate = transLadenImportTwentyRate;
	}
	public Double getTransLadenImportFourtyRate() {
		return transLadenImportFourtyRate;
	}
	public void setTransLadenImportFourtyRate(Double transLadenImportFourtyRate) {
		this.transLadenImportFourtyRate = transLadenImportFourtyRate;
	}
	public Double getTransMtyImportTwentyRate() {
		return transMtyImportTwentyRate;
	}
	public void setTransMtyImportTwentyRate(Double transMtyImportTwentyRate) {
		this.transMtyImportTwentyRate = transMtyImportTwentyRate;
	}
	public Double getTransMtyImportFourtyRate() {
		return transMtyImportFourtyRate;
	}
	public void setTransMtyImportFourtyRate(Double transMtyImportFourtyRate) {
		this.transMtyImportFourtyRate = transMtyImportFourtyRate;
	}
	public Double getTotalTransMtyTwentyImports() {
		return totalTransMtyTwentyImports;
	}
	public void setTotalTransMtyTwentyImports(Double totalTransMtyTwentyImports) {
		this.totalTransMtyTwentyImports = totalTransMtyTwentyImports;
	}
	public Double getTotalTransMtyFourtyImports() {
		return totalTransMtyFourtyImports;
	}
	public void setTotalTransMtyFourtyImports(Double totalTransMtyFourtyImports) {
		this.totalTransMtyFourtyImports = totalTransMtyFourtyImports;
	}
	public Double getTotalTransMtyTwentyExports() {
		return totalTransMtyTwentyExports;
	}
	public void setTotalTransMtyTwentyExports(Double totalTransMtyTwentyExports) {
		this.totalTransMtyTwentyExports = totalTransMtyTwentyExports;
	}
	public Double getTotalTransMtyFourtyExports() {
		return totalTransMtyFourtyExports;
	}
	public void setTotalTransMtyFourtyExports(Double totalTransMtyFourtyExports) {
		this.totalTransMtyFourtyExports = totalTransMtyFourtyExports;
	}
	public Double getTotalTransLadenTwentyImports() {
		return totalTransLadenTwentyImports;
	}
	public void setTotalTransLadenTwentyImports(Double totalTransLadenTwentyImports) {
		this.totalTransLadenTwentyImports = totalTransLadenTwentyImports;
	}
	public Double getTotalTransLadenFourtyImports() {
		return totalTransLadenFourtyImports;
	}
	public void setTotalTransLadenFourtyImports(Double totalTransLadenFourtyImports) {
		this.totalTransLadenFourtyImports = totalTransLadenFourtyImports;
	}
	public Double getTotalTransLadenTwentyExports() {
		return totalTransLadenTwentyExports;
	}
	public void setTotalTransLadenTwentyExports(Double totalTransLadenTwentyExports) {
		this.totalTransLadenTwentyExports = totalTransLadenTwentyExports;
	}
	public Double getTotalTransLadenFourtyExports() {
		return totalTransLadenFourtyExports;
	}
	public void setTotalTransLadenFourtyExports(Double totalTransLadenFourtyExports) {
		this.totalTransLadenFourtyExports = totalTransLadenFourtyExports;
	}

	
	private Double informationServiceFeesRate = 0.0;
	private int cntaoContainerCount;

	public Double getInformationServiceFeesRate() {
		return informationServiceFeesRate;
	}
	public void setInformationServiceFeesRate(Double informationServiceFeesRate) {
		this.informationServiceFeesRate = informationServiceFeesRate;
	}
	public int getCntaoContainerCount() {
		return cntaoContainerCount;
	}
	public void setCntaoContainerCount(int cntaoContainerCount) {
		this.cntaoContainerCount = cntaoContainerCount;
	}
	
	private String thirdParty;

	public String getThirdParty() {
		return thirdParty;
	}
	public void setThirdParty(String thirdParty) {
		this.thirdParty = thirdParty;
	}
	
	private Double berthingFacilitateFees = 0.0;

	public Double getBerthingFacilitateFees() {
		return berthingFacilitateFees;
	}
	public void setBerthingFacilitateFees(Double berthingFacilitateFees) {
		this.berthingFacilitateFees = berthingFacilitateFees;
	}
	
	private String slotKillImportRate;
	private String slotKillExportRate;

	public String getSlotKillImportRate() {
		return slotKillImportRate;
	}
	public void setSlotKillImportRate(String slotKillImportRate) {
		this.slotKillImportRate = slotKillImportRate;
	}
	public String getSlotKillExportRate() {
		return slotKillExportRate;
	}
	public void setSlotKillExportRate(String slotKillExportRate) {
		this.slotKillExportRate = slotKillExportRate;
	}
	
	private Double slotKillImports = 0.0;
	private Double slotKillExports = 0.0;

	public Double getSlotKillImports() {
		return slotKillImports;
	}

	public void setSlotKillImports(Double slotKillImports) {
		this.slotKillImports = slotKillImports;
	}

	public Double getSlotKillExports() {
		return slotKillExports;
	}

	public void setSlotKillExports(Double slotKillExports) {
		this.slotKillExports = slotKillExports;
	}
	
	private Double slotKillImportsRate = 0.0;
	private Double slotKillExportsRate = 0.0;

	public Double getSlotKillImportsRate() {
		return slotKillImportsRate;
	}

	public void setSlotKillImportsRate(Double slotKillImportsRate) {
		this.slotKillImportsRate = slotKillImportsRate;
	}

	public Double getSlotKillExportsRate() {
		return slotKillExportsRate;
	}

	public void setSlotKillExportsRate(Double slotKillExportsRate) {
		this.slotKillExportsRate = slotKillExportsRate;
	}
	
	private Double totalSlotKillImports = 0.0;
	private Double totalSlotKillExports = 0.0;

	public Double getTotalSlotKillImports() {
		return totalSlotKillImports;
	}

	public void setTotalSlotKillImports(Double totalSlotKillImports) {
		this.totalSlotKillImports = totalSlotKillImports;
	}

	public Double getTotalSlotKillExports() {
		return totalSlotKillExports;
	}

	public void setTotalSlotKillExports(Double totalSlotKillExports) {
		this.totalSlotKillExports = totalSlotKillExports;
	}
	
	private Double administrativeFee = 0.0;

	public Double getAdministrativeFee() {
		return administrativeFee;
	}
	public void setAdministrativeFee(Double administrativeFee) {
		this.administrativeFee = administrativeFee;
	}
	
	private Double stampDutyPostStamps = 0.0;

	public Double getStampDutyPostStamps() {
		return stampDutyPostStamps;
	}
	public void setStampDutyPostStamps(Double stampDutyPostStamps) {
		this.stampDutyPostStamps = stampDutyPostStamps;
	}
	
	private Double correspondence = 0.0;
	private Double customsClearance = 0.0;
	private Double carHire = 0.0;

	public Double getCorrespondence() {
		return correspondence;
	}
	public void setCorrespondence(Double correspondence) {
		this.correspondence = correspondence;
	}
	public Double getCustomsClearance() {
		return customsClearance;
	}
	public void setCustomsClearance(Double customsClearance) {
		this.customsClearance = customsClearance;
	}
	public Double getCarHire() {
		return carHire;
	}
	public void setCarHire(Double carHire) {
		this.carHire = carHire;
	}
	
}
