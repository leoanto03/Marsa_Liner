package com.feedertech.commercial.bunkerReport;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class BunkerReportBean {

	private String validTo;
	private String validFrom;
	private String arrival_rpt_id; 
	private String voyage_id; 
	private String vessel_arrived_harbour;
	private String  to_port; 
	private String  port_sequence; 
	private String  bunker_type_id;  
	private String   departure_id; 
	private String   port_id; 
	private String    foconsumpionqty;
	private String    quantity;
	private String    fosuppliedqty;
	private String       fo_cons;
	private String      dateDiff;
	private String       avg;
	private String       distance;
	private String        avg_spd;
	
	private String  minavg; private String   maxavg; private String  minavg_spd; private String   maxavg_spd;
	         
	private String vesselId;
	private String supplierName;
	private String supplierCode;
	private String vesselName;
	private String port;
	private String portIso;
	private String total;
	private String jan;
	private String feb;
	private String mar;
	private String apr;
	private String may;
	private String jun;
	private String jul;
	private String aug;
	private String sep;
	private String oct;
	private String nov;
	private String dec;
	private String requestId;
	private String requestDate;
	private String voyageId;
	private String requiredDate;
	private String placeOfSupply;
	private String vesselPosition;
	private String vesselCode;
	private String berthingDelayHour;
	private String berthingDelayMin;
	private String sailingDelay;
	private String operationDelay;
	private String vesselRelatedDelay;
	private String vesselOwnedName;
	private String bunkerType;
	
	
	private String company;
	private String month;
	private Double rate;
	private Double quant;
	private String market_Rate;
	private String diff;
	
	private String yearId;
	private String vesselType;
	private String region;
	
	private List<BunkerReportBean> lMonthRateList;
	private List<BunkerReportBean> vesselList;
	private String id;
	private String text;
	
	

	public String getBunkerType() {
		return bunkerType;
	}

	public void setBunkerType(String bunkerType) {
		this.bunkerType = bunkerType;
	}

	public Double getQuant() {
		return quant;
	}

	public void setQuant(Double quant) {
		this.quant = quant;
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

	public List<BunkerReportBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<BunkerReportBean> vesselList) {
		this.vesselList = vesselList;
	}

	public String getYearId() {
		return yearId;
	}

	public void setYearId(String yearId) {
		this.yearId = yearId;
	}

	public String getVesselType() {
		return vesselType;
	}

	public void setVesselType(String vesselType) {
		this.vesselType = vesselType;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public String getDiff() {
		return diff;
	}

	public void setDiff(String diff) {
		this.diff = diff;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getTotal() {
		return total;
	}

	public void setTotal(String total) {
		this.total = total;
	}

	public String getJan() {
		return jan;
	}

	public void setJan(String jan) {
		this.jan = jan;
	}

	public String getFeb() {
		return feb;
	}

	public void setFeb(String feb) {
		this.feb = feb;
	}

	public String getMar() {
		return mar;
	}

	public void setMar(String mar) {
		this.mar = mar;
	}

	public String getApr() {
		return apr;
	}

	public void setApr(String apr) {
		this.apr = apr;
	}

	public String getMay() {
		return may;
	}

	public void setMay(String may) {
		this.may = may;
	}

	public String getJun() {
		return jun;
	}

	public void setJun(String jun) {
		this.jun = jun;
	}

	public String getJul() {
		return jul;
	}

	public void setJul(String jul) {
		this.jul = jul;
	}

	public String getAug() {
		return aug;
	}

	public void setAug(String aug) {
		this.aug = aug;
	}

	public String getSep() {
		return sep;
	}

	public void setSep(String sep) {
		this.sep = sep;
	}

	public String getOct() {
		return oct;
	}

	public void setOct(String oct) {
		this.oct = oct;
	}

	public String getNov() {
		return nov;
	}

	public void setNov(String nov) {
		this.nov = nov;
	}

	public String getDec() {
		return dec;
	}

	public void setDec(String dec) {
		this.dec = dec;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	private String convertCommaSeparated(BigDecimal value) {
		String number = null;
		if (value != null) {
			NumberFormat currencyFormatter = NumberFormat.getNumberInstance(Locale.US);

			number = currencyFormatter.format(value.longValue());
		}
		return number;
	}

	public String getRequestId() {
		return requestId;
	}

	public void setRequestId(String requestId) {
		this.requestId = requestId;
	}

	public String getRequestDate() {
		return requestDate;
	}

	public void setRequestDate(String requestDate) {
		this.requestDate = requestDate;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getRequiredDate() {
		return requiredDate;
	}

	public void setRequiredDate(String requiredDate) {
		this.requiredDate = requiredDate;
	}

	public String getPlaceOfSupply() {
		return placeOfSupply;
	}

	public void setPlaceOfSupply(String placeOfSupply) {
		this.placeOfSupply = placeOfSupply;
	}

	public String getVesselPosition() {
		return vesselPosition;
	}

	public void setVesselPosition(String vesselPosition) {
		this.vesselPosition = vesselPosition;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getBerthingDelayHour() {
		return berthingDelayHour;
	}

	public void setBerthingDelayHour(String berthingDelayHour) {
		this.berthingDelayHour = berthingDelayHour;
	}

	public String getBerthingDelayMin() {
		return berthingDelayMin;
	}

	public void setBerthingDelayMin(String berthingDelayMin) {
		this.berthingDelayMin = berthingDelayMin;
	}

	public String getSailingDelay() {
		return sailingDelay;
	}

	public void setSailingDelay(String sailingDelay) {
		this.sailingDelay = sailingDelay;
	}

	public String getOperationDelay() {
		return operationDelay;
	}

	public void setOperationDelay(String operationDelay) {
		this.operationDelay = operationDelay;
	}

	public String getVesselRelatedDelay() {
		return vesselRelatedDelay;
	}

	public void setVesselRelatedDelay(String vesselRelatedDelay) {
		this.vesselRelatedDelay = vesselRelatedDelay;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public Double getRate() {
		return rate;
	}

	public void setRate(Double rate) {
		this.rate = rate;
	}

	public String getMarket_Rate() {
		return market_Rate;
	}

	public void setMarket_Rate(String market_Rate) {
		this.market_Rate = market_Rate;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public List<BunkerReportBean> getlMonthRateList() {
		return lMonthRateList;
	}

	public void setlMonthRateList(List<BunkerReportBean> lMonthRateList) {
		this.lMonthRateList = lMonthRateList;
	}

	public String getVesselOwnedName() {
		return vesselOwnedName;
	}

	public void setVesselOwnedName(String vesselOwnedName) {
		this.vesselOwnedName = vesselOwnedName;
	}

	public String getPortIso() {
		return portIso;
	}

	public void setPortIso(String portIso) {
		this.portIso = portIso;
	}

	public String getValidTo() {
		return validTo;
	}

	public void setValidTo(String validTo) {
		this.validTo = validTo;
	}

	public String getValidFrom() {
		return validFrom;
	}

	public void setValidFrom(String validFrom) {
		this.validFrom = validFrom;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getArrival_rpt_id() {
		return arrival_rpt_id;
	}

	public void setArrival_rpt_id(String arrival_rpt_id) {
		this.arrival_rpt_id = arrival_rpt_id;
	}

	public String getVoyage_id() {
		return voyage_id;
	}

	public void setVoyage_id(String voyage_id) {
		this.voyage_id = voyage_id;
	}

	public String getVessel_arrived_harbour() {
		return vessel_arrived_harbour;
	}

	public void setVessel_arrived_harbour(String vessel_arrived_harbour) {
		this.vessel_arrived_harbour = vessel_arrived_harbour;
	}

	public String getTo_port() {
		return to_port;
	}

	public void setTo_port(String to_port) {
		this.to_port = to_port;
	}

	public String getPort_sequence() {
		return port_sequence;
	}

	public void setPort_sequence(String port_sequence) {
		this.port_sequence = port_sequence;
	}

	public String getBunker_type_id() {
		return bunker_type_id;
	}

	public void setBunker_type_id(String bunker_type_id) {
		this.bunker_type_id = bunker_type_id;
	}

	public String getDeparture_id() {
		return departure_id;
	}

	public void setDeparture_id(String departure_id) {
		this.departure_id = departure_id;
	}

	public String getPort_id() {
		return port_id;
	}

	public void setPort_id(String port_id) {
		this.port_id = port_id;
	}

	public String getFoconsumpionqty() {
		return foconsumpionqty;
	}

	public void setFoconsumpionqty(String foconsumpionqty) {
		this.foconsumpionqty = foconsumpionqty;
	}

	public String getQuantity() {
		return quantity;
	}

	public void setQuantity(String quantity) {
		this.quantity = quantity;
	}

	public String getFosuppliedqty() {
		return fosuppliedqty;
	}

	public void setFosuppliedqty(String fosuppliedqty) {
		this.fosuppliedqty = fosuppliedqty;
	}

	public String getFo_cons() {
		return fo_cons;
	}

	public void setFo_cons(String fo_cons) {
		this.fo_cons = fo_cons;
	}

	public String getDateDiff() {
		return dateDiff;
	}

	public void setDateDiff(String dateDiff) {
		this.dateDiff = dateDiff;
	}

	public String getAvg() {
		return avg;
	}

	public void setAvg(String avg) {
		this.avg = avg;
	}

	public String getDistance() {
		return distance;
	}

	public void setDistance(String distance) {
		this.distance = distance;
	}

	public String getAvg_spd() {
		return avg_spd;
	}

	public void setAvg_spd(String avg_spd) {
		this.avg_spd = avg_spd;
	}

	public String getMinavg() {
		return minavg;
	}

	public void setMinavg(String minavg) {
		this.minavg = minavg;
	}

	public String getMaxavg() {
		return maxavg;
	}

	public void setMaxavg(String maxavg) {
		this.maxavg = maxavg;
	}

	public String getMinavg_spd() {
		return minavg_spd;
	}

	public void setMinavg_spd(String minavg_spd) {
		this.minavg_spd = minavg_spd;
	}

	public String getMaxavg_spd() {
		return maxavg_spd;
	}

	public void setMaxavg_spd(String maxavg_spd) {
		this.maxavg_spd = maxavg_spd;
	}
	
	
}
