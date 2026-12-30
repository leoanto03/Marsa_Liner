package com.feedertech.common.model;

import java.io.Serializable;

/**
 * @author User
 *
 */
public class CommonUtilityBean implements Serializable {

	private String mloName;
	private String mloShortName;
	private String sectorCode;
	private String sectorName;
	private String portCode;
	private String accountHeadCode;
	private String accountHeadName;
	private String currencyCode;
	private double fromCurrency;
	private double toCurrency;
	private double exchangeRate;
	private String id;
	private String text;
	private String baseCompany;
	private String paymentTerm;
	private String portseq;
	private String vesselCode;
	private String rotationNo;
	private boolean success;

	private String companywise;
	private String activitycode;
	private String thirdparty;

	private String isAgent;
	private String surchareId;
	private String subject;
	private double charterhirecost;
	private double bunkercost;
	private double portcharges;
	private String subslot;
	private String payer;
	private String companycode;
	private String subslotname;
	private String payername;
	private String sectorId;
	private String emailid;
	private String vesselName;
	private String voyageName;
	private String closedDate;
	private double revenue;
	private double cost;
	private String jvShare;
	private String jvType;

	private double agencyCost;
	private double thcCost;
	private double agencyCostPod;
	private double thcCostPod;
	private double agencyCrcCost;
	private double tally;
	private double stevedore;
	private double lashing;
	private int portCost;
	private int portCostPod;


	private String rotation;
	private String Reason;
	private String vessel;
	private String voyage;

	private String shipmentterm;

	private String dischargedt;
	private String rotation_number;
	private String curr_rotation;
	private String discharge_dt;
	private String provision;
	private String loading_id;
	private String voyage_id;
	private String shipment_term;
	private String vessel_name;
	private String dischargePIA;
	private String currentPIA;
	private String dischargeTCAmount;
	private String currentTCAmount;
	private String dischargeInvoiceDt;
	private String currInvoiceDt;
	private String cvslOptr;
	private String exvoyage;
	private String exvsl;
	private String currvye;
	private String currvsl;
	private String roNum;
	private String line_code;

	private String voucherno;
	private String voucherdt;
	private String message;

	private String vouchertype;
	private String userCode;
	private String fromDate;
	private String toDate;
	private String createdby;
	private Integer vouchercount;
	private String department;

	private Integer jv1;
	private Integer pin;
	private Integer pia;
	private Integer pcn;
	private Integer phc;
	private Integer si;
	private Integer gi;
	private Integer cn;
	private Integer dn;
	private Integer br;
	private Integer ar;
	private Integer bp;
	private Integer sett;
	private Integer con;
	private Integer abr;
	private Integer abp;
	private Integer dpi;
	private Integer dpa;
	private Integer total;
	
	private String port;
	private String port_seq;
	private String loading;
	private String pol;
	private String fpod;
	private Double rev;
	private Double cost1;
	private String invoice;
	private String customer;
	private String quotation;
	private String month;
	private String year;
	private Double diff;

	private String cnNo;
	private Double cnAmt;
	private String voyageCode;
	private String vesselname;
	private String sector_wise_rate;
	private String statusColor;
	
	private String tariffTicketNo;
	private String journalNo;
	
	
	
	
	
	
	
	public String getStatusColor() {
		return statusColor;
	}

	public void setStatusColor(String statusColor) {
		this.statusColor = statusColor;
	}

	public String getVesselname() {
		return vesselname;
	}

	public void setVesselname(String vesselname) {
		this.vesselname = vesselname;
	}

	public double getPortCost() {
		return portCost;
	}

	public void setPortCost(int portCost) {
		this.portCost = portCost;
	}

	public double getPortCostPod() {
		return portCostPod;
	}

	public void setPortCostPod(int portCostPod) {
		this.portCostPod = portCostPod;
	}

	public String getCnNo() {
		return cnNo;
	}

	public void setCnNo(String cnNo) {
		this.cnNo = cnNo;
	}

	public Double getCnAmt() {
		return cnAmt;
	}

	public void setCnAmt(Double cnAmt) {
		this.cnAmt = cnAmt;
	}

	public Integer getDpi() {
		return dpi;
	}

	public void setDpi(Integer dpi) {
		this.dpi = dpi;
	}

	public Integer getDpa() {
		return dpa;
	}

	public void setDpa(Integer dpa) {
		this.dpa = dpa;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}


	public Integer getJv1() {
		return jv1;
	}

	public void setJv1(Integer jv1) {
		this.jv1 = jv1;
	}

	public Integer getPin() {
		return pin;
	}

	public void setPin(Integer pin) {
		this.pin = pin;
	}

	public Integer getPia() {
		return pia;
	}

	public void setPia(Integer pia) {
		this.pia = pia;
	}

	public Integer getPcn() {
		return pcn;
	}

	public void setPcn(Integer pcn) {
		this.pcn = pcn;
	}

	public Integer getPhc() {
		return phc;
	}

	public void setPhc(Integer phc) {
		this.phc = phc;
	}

	public Integer getSi() {
		return si;
	}

	public void setSi(Integer si) {
		this.si = si;
	}

	public Integer getGi() {
		return gi;
	}

	public void setGi(Integer gi) {
		this.gi = gi;
	}

	public Integer getCn() {
		return cn;
	}

	public void setCn(Integer cn) {
		this.cn = cn;
	}

	public Integer getDn() {
		return dn;
	}

	public void setDn(Integer dn) {
		this.dn = dn;
	}

	public Integer getBr() {
		return br;
	}

	public void setBr(Integer br) {
		this.br = br;
	}

	public Integer getAr() {
		return ar;
	}

	public void setAr(Integer ar) {
		this.ar = ar;
	}

	public Integer getBp() {
		return bp;
	}

	public void setBp(Integer bp) {
		this.bp = bp;
	}

	public Integer getSett() {
		return sett;
	}

	public void setSett(Integer sett) {
		this.sett = sett;
	}

	public Integer getCon() {
		return con;
	}

	public void setCon(Integer con) {
		this.con = con;
	}

	public Integer getAbr() {
		return abr;
	}

	public void setAbr(Integer abr) {
		this.abr = abr;
	}

	public Integer getAbp() {
		return abp;
	}

	public void setAbp(Integer abp) {
		this.abp = abp;
	}

	public Integer getTotal() {
		return total;
	}

	public void setTotal(Integer total) {
		this.total = total;
	}

	public String getCreatedby() {
		return createdby;
	}

	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}

	public Integer getVouchercount() {
		return vouchercount;
	}

	public void setVouchercount(Integer vouchercount) {
		this.vouchercount = vouchercount;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public String getUserCode() {
		return userCode;
	}

	public void setUserCode(String userCode) {
		this.userCode = userCode;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getVoucherno() {
		return voucherno;
	}

	public void setVoucherno(String voucherno) {
		this.voucherno = voucherno;
	}

	public String getVoucherdt() {
		return voucherdt;
	}

	public void setVoucherdt(String voucherdt) {
		this.voucherdt = voucherdt;
	}

	public String getVouchertype() {
		return vouchertype;
	}

	public void setVouchertype(String vouchertype) {
		this.vouchertype = vouchertype;
	}

	public String getShipmentterm() {
		return shipmentterm;
	}

	public void setShipmentterm(String shipmentterm) {
		this.shipmentterm = shipmentterm;
	}

	public String getDischargedt() {
		return dischargedt;
	}

	public void setDischargedt(String dischargedt) {
		this.dischargedt = dischargedt;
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

	public double getAgencyCost() {
		return agencyCost;
	}

	public void setAgencyCost(double agencyCost) {
		this.agencyCost = agencyCost;
	}

	public String getRotation() {
		return rotation;
	}

	public void setRotation(String rotation) {
		this.rotation = rotation;
	}

	public String getReason() {
		return Reason;
	}

	public void setReason(String reason) {
		Reason = reason;
	}

	public String getPaymentTerm() {
		return paymentTerm;
	}

	public void setPaymentTerm(String paymentTerm) {
		this.paymentTerm = paymentTerm;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public String getMloShortName() {
		return mloShortName;
	}

	public void setMloShortName(String mloShortName) {
		this.mloShortName = mloShortName;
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

	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public double getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(double exchangeRate) {
		this.exchangeRate = exchangeRate;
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

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getBaseCompany() {
		return baseCompany;
	}

	public void setBaseCompany(String baseCompany) {
		this.baseCompany = baseCompany;
	}

	public String getPortseq() {
		return portseq;
	}

	public void setPortseq(String portseq) {
		this.portseq = portseq;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getRotationNo() {
		return rotationNo;
	}

	public void setRotationNo(String rotationNo) {
		this.rotationNo = rotationNo;
	}

	public double getFromCurrency() {
		return fromCurrency;
	}

	public void setFromCurrency(double fromCurrency) {
		this.fromCurrency = fromCurrency;
	}

	public double getToCurrency() {
		return toCurrency;
	}

	public void setToCurrency(double toCurrency) {
		this.toCurrency = toCurrency;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getIsAgent() {
		return isAgent;
	}

	public void setIsAgent(String isAgent) {
		this.isAgent = isAgent;
	}

	public String getSurchareId() {
		return surchareId;
	}

	public void setSurchareId(String surchareId) {
		this.surchareId = surchareId;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public double getCharterhirecost() {
		return charterhirecost;
	}

	public void setCharterhirecost(double charterhirecost) {
		this.charterhirecost = charterhirecost;
	}

	public double getBunkercost() {
		return bunkercost;
	}

	public void setBunkercost(double bunkercost) {
		this.bunkercost = bunkercost;
	}

	public double getPortcharges() {
		return portcharges;
	}

	public void setPortcharges(double portcharges) {
		this.portcharges = portcharges;
	}

	public String getSubslot() {
		return subslot;
	}

	public void setSubslot(String subslot) {
		this.subslot = subslot;
	}

	public String getPayer() {
		return payer;
	}

	public void setPayer(String payer) {
		this.payer = payer;
	}

	public String getCompanycode() {
		return companycode;
	}

	public void setCompanycode(String companycode) {
		this.companycode = companycode;
	}

	public String getSubslotname() {
		return subslotname;
	}

	public void setSubslotname(String subslotname) {
		this.subslotname = subslotname;
	}

	public String getPayername() {
		return payername;
	}

	public void setPayername(String payername) {
		this.payername = payername;
	}

	public String getSectorId() {
		return sectorId;
	}

	public void setSectorId(String sectorId) {
		this.sectorId = sectorId;
	}

	public String getEmailid() {
		return emailid;
	}

	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getVoyageName() {
		return voyageName;
	}

	public void setVoyageName(String voyageName) {
		this.voyageName = voyageName;
	}

	public String getClosedDate() {
		return closedDate;
	}

	public void setClosedDate(String closedDate) {
		this.closedDate = closedDate;
	}

	public double getRevenue() {
		return revenue;
	}

	public void setRevenue(double revenue) {
		this.revenue = revenue;
	}

	public double getCost() {
		return cost;
	}

	public void setCost(double cost) {
		this.cost = cost;
	}

	public String getJvShare() {
		return jvShare;
	}

	public void setJvShare(String jvShare) {
		this.jvShare = jvShare;
	}

	public String getJvType() {
		return jvType;
	}

	public void setJvType(String jvType) {
		this.jvType = jvType;
	}

	public double getThcCost() {
		return thcCost;
	}

	public void setThcCost(double thcCost) {
		this.thcCost = thcCost;
	}

	public double getAgencyCrcCost() {
		return agencyCrcCost;
	}

	public void setAgencyCrcCost(double agencyCrcCost) {
		this.agencyCrcCost = agencyCrcCost;
	}

	public double getTally() {
		return tally;
	}

	public void setTally(double tally) {
		this.tally = tally;
	}

	public double getStevedore() {
		return stevedore;
	}

	public void setStevedore(double stevedore) {
		this.stevedore = stevedore;
	}

	public double getLashing() {
		return lashing;
	}

	public void setLashing(double lashing) {
		this.lashing = lashing;
	}

	public String getRotation_number() {
		return rotation_number;
	}

	public void setRotation_number(String rotation_number) {
		this.rotation_number = rotation_number;
	}

	public String getCurr_rotation() {
		return curr_rotation;
	}

	public void setCurr_rotation(String curr_rotation) {
		this.curr_rotation = curr_rotation;
	}

	public String getDischarge_dt() {
		return discharge_dt;
	}

	public void setDischarge_dt(String discharge_dt) {
		this.discharge_dt = discharge_dt;
	}

	public String getProvision() {
		return provision;
	}

	public void setProvision(String provision) {
		this.provision = provision;
	}

	public String getLoading_id() {
		return loading_id;
	}

	public void setLoading_id(String loading_id) {
		this.loading_id = loading_id;
	}

	public String getVoyage_id() {
		return voyage_id;
	}

	public void setVoyage_id(String voyage_id) {
		this.voyage_id = voyage_id;
	}

	public String getShipment_term() {
		return shipment_term;
	}

	public void setShipment_term(String shipment_term) {
		this.shipment_term = shipment_term;
	}

	public String getVessel_name() {
		return vessel_name;
	}

	public void setVessel_name(String vessel_name) {
		this.vessel_name = vessel_name;
	}

	public double getAgencyCostPod() {
		return agencyCostPod;
	}

	public void setAgencyCostPod(double agencyCostPod) {
		this.agencyCostPod = agencyCostPod;
	}

	public double getThcCostPod() {
		return thcCostPod;
	}

	public void setThcCostPod(double thcCostPod) {
		this.thcCostPod = thcCostPod;
	}

	private String pod;
	private String podSeq;

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public String getPodSeq() {
		return podSeq;
	}

	public void setPodSeq(String podSeq) {
		this.podSeq = podSeq;
	}

	public String getDischargePIA() {
		return dischargePIA;
	}

	public void setDischargePIA(String dischargePIA) {
		this.dischargePIA = dischargePIA;
	}

	public String getCurrentPIA() {
		return currentPIA;
	}

	public void setCurrentPIA(String currentPIA) {
		this.currentPIA = currentPIA;
	}

	public String getDischargeTCAmount() {
		return dischargeTCAmount;
	}

	public void setDischargeTCAmount(String dischargeTCAmount) {
		this.dischargeTCAmount = dischargeTCAmount;
	}

	public String getCurrentTCAmount() {
		return currentTCAmount;
	}

	public void setCurrentTCAmount(String currentTCAmount) {
		this.currentTCAmount = currentTCAmount;
	}

	public String getDischargeInvoiceDt() {
		return dischargeInvoiceDt;
	}

	public void setDischargeInvoiceDt(String dischargeInvoiceDt) {
		this.dischargeInvoiceDt = dischargeInvoiceDt;
	}

	public String getCurrInvoiceDt() {
		return currInvoiceDt;
	}

	public void setCurrInvoiceDt(String currInvoiceDt) {
		this.currInvoiceDt = currInvoiceDt;
	}

	public String getCvslOptr() {
		return cvslOptr;
	}

	public void setCvslOptr(String cvslOptr) {
		this.cvslOptr = cvslOptr;
	}

	public String getExvoyage() {
		return exvoyage;
	}

	public void setExvoyage(String exvoyage) {
		this.exvoyage = exvoyage;
	}

	public String getExvsl() {
		return exvsl;
	}

	public void setExvsl(String exvsl) {
		this.exvsl = exvsl;
	}

	public String getCurrvye() {
		return currvye;
	}

	public void setCurrvye(String currvye) {
		this.currvye = currvye;
	}

	public String getCurrvsl() {
		return currvsl;
	}

	public void setCurrvsl(String currvsl) {
		this.currvsl = currvsl;
	}

	public String getRoNum() {
		return roNum;
	}

	public void setRoNum(String roNum) {
		this.roNum = roNum;
	}

	public String getLine_code() {
		return line_code;
	}

	public void setLine_code(String line_code) {
		this.line_code = line_code;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getPort_seq() {
		return port_seq;
	}

	public void setPort_seq(String port_seq) {
		this.port_seq = port_seq;
	}

	public String getLoading() {
		return loading;
	}

	public void setLoading(String loading) {
		this.loading = loading;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getInvoice() {
		return invoice;
	}

	public void setInvoice(String invoice) {
		this.invoice = invoice;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getQuotation() {
		return quotation;
	}

	public void setQuotation(String quotation) {
		this.quotation = quotation;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public Double getRev() {
		return rev;
	}

	public void setRev(Double rev) {
		this.rev = rev;
	}

	public Double getCost1() {
		return cost1;
	}

	public void setCost1(Double cost1) {
		this.cost1 = cost1;
	}

	public Double getDiff() {
		return diff;
	}

	public void setDiff(Double diff) {
		this.diff = diff;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	private double charterHireCost;
	private double fuelOilCost;
	private double gasOilCost;
	private double vlsfoCost;
	private double lsmgoCost;
	private double tallyCost;
	private double agencyCrc;
	private double lashingCost;
	private double terminalCost;
	private double awrpCost;
	private double ewriCost;
	private double miscCost;
	private double Offhiredeductions;
	private double OffhireLowSulphurGasOil;
	private double LowSulphurFuelOil;
	private double AQABAPortAmt;
	private double FreightTaxAmt;
	
	private double CharterersLiabilityCover;
	private double KR;
	private double AWRP;
	private double EWRI;
	
	private double LOH;
	private double CREWBONUS;
	private double ARMEDGUARDS;

    public double getCharterHireCost() {
		return charterHireCost;
	}

	public void setCharterHireCost(double charterHireCost) {
		this.charterHireCost = charterHireCost;
	}

	public double getFuelOilCost() {
		return fuelOilCost;
	}

	public void setFuelOilCost(double fuelOilCost) {
		this.fuelOilCost = fuelOilCost;
	}

	public double getGasOilCost() {
		return gasOilCost;
	}

	public void setGasOilCost(double gasOilCost) {
		this.gasOilCost = gasOilCost;
	}

	public double getVlsfoCost() {
		return vlsfoCost;
	}

	public void setVlsfoCost(double vlsfoCost) {
		this.vlsfoCost = vlsfoCost;
	}

	public double getLsmgoCost() {
		return lsmgoCost;
	}

	public void setLsmgoCost(double lsmgoCost) {
		this.lsmgoCost = lsmgoCost;
	}

	public double getTallyCost() {
		return tallyCost;
	}

	public void setTallyCost(double tallyCost) {
		this.tallyCost = tallyCost;
	}

	public double getAgencyCrc() {
		return agencyCrc;
	}

	public void setAgencyCrc(double agencyCrc) {
		this.agencyCrc = agencyCrc;
	}

	public double getLashingCost() {
		return lashingCost;
	}

	public void setLashingCost(double lashingCost) {
		this.lashingCost = lashingCost;
	}

	public double getTerminalCost() {
		return terminalCost;
	}

	public void setTerminalCost(double terminalCost) {
		this.terminalCost = terminalCost;
	}

	public double getAwrpCost() {
		return awrpCost;
	}

	public void setAwrpCost(double awrpCost) {
		this.awrpCost = awrpCost;
	}

	public double getEwriCost() {
		return ewriCost;
	}

	public void setEwriCost(double ewriCost) {
		this.ewriCost = ewriCost;
	}

	public double getMiscCost() {
		return miscCost;
	}

	public void setMiscCost(double miscCost) {
		this.miscCost = miscCost;
	}

	public double getOffhiredeductions() {
		return Offhiredeductions;
	}

	public void setOffhiredeductions(double offhiredeductions) {
		Offhiredeductions = offhiredeductions;
	}

	public double getOffhireLowSulphurGasOil() {
		return OffhireLowSulphurGasOil;
	}

	public void setOffhireLowSulphurGasOil(double offhireLowSulphurGasOil) {
		OffhireLowSulphurGasOil = offhireLowSulphurGasOil;
	}

	public double getLowSulphurFuelOil() {
		return LowSulphurFuelOil;
	}

	public void setLowSulphurFuelOil(double lowSulphurFuelOil) {
		LowSulphurFuelOil = lowSulphurFuelOil;
	}

	public String getSector_wise_rate() {
		return sector_wise_rate;
	}

	public void setSector_wise_rate(String sector_wise_rate) {
		this.sector_wise_rate = sector_wise_rate;
	}

	public double getAQABAPortAmt() {
		return AQABAPortAmt;
	}

	public void setAQABAPortAmt(double aQABAPortAmt) {
		AQABAPortAmt = aQABAPortAmt;
	}

	public double getFreightTaxAmt() {
		return FreightTaxAmt;
	}

	public void setFreightTaxAmt(double freightTaxAmt) {
		FreightTaxAmt = freightTaxAmt;
	}
	
	private double rebate;

	public double getRebate() {
		return rebate;
	}

	public void setRebate(double rebate) {
		this.rebate = rebate;
	}

	public double getCharterersLiabilityCover() {
		return CharterersLiabilityCover;
	}

	public void setCharterersLiabilityCover(double charterersLiabilityCover) {
		CharterersLiabilityCover = charterersLiabilityCover;
	}

	public double getKR() {
		return KR;
	}

	public void setKR(double kR) {
		KR = kR;
	}

	public double getAWRP() {
		return AWRP;
	}

	public void setAWRP(double aWRP) {
		AWRP = aWRP;
	}

	public double getEWRI() {
		return EWRI;
	}

	public void setEWRI(double eWRI) {
		EWRI = eWRI;
	}

	public double getLOH() {
		return LOH;
	}

	public void setLOH(double lOH) {
		LOH = lOH;
	}

	public double getCREWBONUS() {
		return CREWBONUS;
	}

	public void setCREWBONUS(double cREWBONUS) {
		CREWBONUS = cREWBONUS;
	}

	public double getARMEDGUARDS() {
		return ARMEDGUARDS;
	}

	public void setARMEDGUARDS(double aRMEDGUARDS) {
		ARMEDGUARDS = aRMEDGUARDS;
	}
	
	private double ittCharges;
	private double lashingUnlashingCharges;
	private double dardanellesCharges;
	private double portChangeCharges;
	private double AgencyMonitoringFee;
	private double suezCanalTransitCharges;

	public double getIttCharges() {
		return ittCharges;
	}

	public void setIttCharges(double ittCharges) {
		this.ittCharges = ittCharges;
	}

	public double getLashingUnlashingCharges() {
		return lashingUnlashingCharges;
	}

	public void setLashingUnlashingCharges(double lashingUnlashingCharges) {
		this.lashingUnlashingCharges = lashingUnlashingCharges;
	}

	public double getDardanellesCharges() {
		return dardanellesCharges;
	}

	public void setDardanellesCharges(double dardanellesCharges) {
		this.dardanellesCharges = dardanellesCharges;
	}

	public double getPortChangeCharges() {
		return portChangeCharges;
	}

	public void setPortChangeCharges(double portChangeCharges) {
		this.portChangeCharges = portChangeCharges;
	}

	public double getSuezCanalTransitCharges() {
		return suezCanalTransitCharges;
	}

	public void setSuezCanalTransitCharges(double suezCanalTransitCharges) {
		this.suezCanalTransitCharges = suezCanalTransitCharges;
	}
	
	public String getCompanywise() {
		return companywise;
	}

	public void setCompanywise(String companywise) {
		this.companywise = companywise;
	}

	public String getActivitycode() {
		return activitycode;
	}

	public void setActivitycode(String activitycode) {
		this.activitycode = activitycode;
	}

	public String getThirdparty() {
		return thirdparty;
	}

	public void setThirdparty(String thirdparty) {
		this.thirdparty = thirdparty;
	}
	
	private String activityCode;
	private String thirdParty;
	private String vesselOperator;

	public String getActivityCode() {
		return activityCode;
	}

	public void setActivityCode(String activityCode) {
		this.activityCode = activityCode;
	}

	public String getThirdParty() {
		return thirdParty;
	}

	public void setThirdParty(String thirdParty) {
		this.thirdParty = thirdParty;
	}

	public String getVesselOperator() {
		return vesselOperator;
	}

	public void setVesselOperator(String vesselOperator) {
		this.vesselOperator = vesselOperator;
	}
	
	private double ipaStevedoreCost;

	public double getIpaStevedoreCost() {
		return ipaStevedoreCost;
	}

	public void setIpaStevedoreCost(double ipaStevedoreCost) {
		this.ipaStevedoreCost = ipaStevedoreCost;
	}
	
	private double auditCost;

	public double getAuditCost() {
		return auditCost;
	}

	public void setAuditCost(double auditCost) {
		this.auditCost = auditCost;
	}
	
	private double overTimeCost;
	
	public double getOverTimeCost() {
		return overTimeCost;
	}

	public void setOverTimeCost(double overTimeCost) {
		this.overTimeCost = overTimeCost;
	}
	
	public double getAgencyMonitoringFee() {
		return AgencyMonitoringFee;
	}

	public void setAgencyMonitoringFee(double agencyMonitoringFee) {
		AgencyMonitoringFee = agencyMonitoringFee;
	}

	public String getTariffTicketNo() {
		return tariffTicketNo;
	}

	public void setTariffTicketNo(String tariffTicketNo) {
		this.tariffTicketNo = tariffTicketNo;
	}
	
	private double stateAgentEmptyMonitoring;

	public double getStateAgentEmptyMonitoring() {
		return stateAgentEmptyMonitoring;
	}

	public void setStateAgentEmptyMonitoring(double stateAgentEmptyMonitoring) {
		this.stateAgentEmptyMonitoring = stateAgentEmptyMonitoring;
	}
	
	private double OffhireGasOil;

	public double getOffhireGasOil() {
		return OffhireGasOil;
	}

	public void setOffhireGasOil(double offhireGasOil) {
		OffhireGasOil = offhireGasOil;
	}

	public String getJournalNo() {
		return journalNo;
	}

	public void setJournalNo(String journalNo) {
		this.journalNo = journalNo;
	}
	
}
