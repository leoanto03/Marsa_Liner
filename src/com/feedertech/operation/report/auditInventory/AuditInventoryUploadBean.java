package com.feedertech.operation.report.auditInventory;

import java.io.Serializable;

public class AuditInventoryUploadBean implements Serializable {
	private String id;
	private String text;
	
	private String discharge_load;  
	private String uaeport;
	private String originport;
	private String finalport;
	private String dischargeVessel;
	private String discharmonth;
	private String discharDate;
	private String customer;
	private String shipmentTerms;
	private String breakdown;
	private int laden20;
	private int laden40;
	private int empty20;
	private int empty40;
	private int totalmoves;
	private int totalteus;
	private String disinvoiceNo;
	private String disinvoiceAmt;
	private String connrotation;
	private String connvoyage;
	private String connmonth;
	private String connDate;
	private String conninvoiceno;
	private String conninvoiceAmt;
	private String time;
	private String sailingport;
	private String etapod;
	private String dwelling_time;
	private String ageing_days;
	private String final_day_storage;
	private String remarks;
	private String load_submit;
	private String remarks1;
	private String dischargerotation;
	private String filename;
	private boolean select;
	private String uploaded_by;
	private String type;
	private String currvoyage;
	private String loaddate;
	private String feedays;
	/**
	 * @return the id
	 */
	public String getId() {
		return id;
	}

	/**
	 * @return the text
	 */
	public String getText() {
		return text;
	}

	/**
	 * @param id
	 *            the id to set
	 */
	public void setId(String id) {
		this.id = id;
	}

	/**
	 * @param text
	 *            the text to set
	 */
	public void setText(String text) {
		this.text = text;
	}

	public String getDischarge_load() {
		return discharge_load;
	}

	public void setDischarge_load(String discharge_load) {
		this.discharge_load = discharge_load;
	}

	public String getUaeport() {
		return uaeport;
	}

	public void setUaeport(String uaeport) {
		this.uaeport = uaeport;
	}

	public String getOriginport() {
		return originport;
	}

	public void setOriginport(String originport) {
		this.originport = originport;
	}

	public String getFinalport() {
		return finalport;
	}

	public void setFinalport(String finalport) {
		this.finalport = finalport;
	}

	public String getDischargeVessel() {
		return dischargeVessel;
	}

	public void setDischargeVessel(String dischargeVessel) {
		this.dischargeVessel = dischargeVessel;
	}

	public String getDischarmonth() {
		return discharmonth;
	}

	public void setDischarmonth(String discharmonth) {
		this.discharmonth = discharmonth;
	}

	public String getDischarDate() {
		return discharDate;
	}

	public void setDischarDate(String discharDate) {
		this.discharDate = discharDate;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getShipmentTerms() {
		return shipmentTerms;
	}

	public void setShipmentTerms(String shipmentTerms) {
		this.shipmentTerms = shipmentTerms;
	}

	public String getBreakdown() {
		return breakdown;
	}

	public void setBreakdown(String breakdown) {
		this.breakdown = breakdown;
	}

	public int getLaden20() {
		return laden20;
	}

	public void setLaden20(int laden20) {
		this.laden20 = laden20;
	}

	public int getLaden40() {
		return laden40;
	}

	public void setLaden40(int laden40) {
		this.laden40 = laden40;
	}

	public int getEmpty20() {
		return empty20;
	}

	public void setEmpty20(int empty20) {
		this.empty20 = empty20;
	}

	public int getEmpty40() {
		return empty40;
	}

	public void setEmpty40(int empty40) {
		this.empty40 = empty40;
	}

	public int getTotalmoves() {
		return totalmoves;
	}

	public void setTotalmoves(int totalmoves) {
		this.totalmoves = totalmoves;
	}

	public int getTotalteus() {
		return totalteus;
	}

	public void setTotalteus(int totalteus) {
		this.totalteus = totalteus;
	}

	public String getDisinvoiceNo() {
		return disinvoiceNo;
	}

	public void setDisinvoiceNo(String disinvoiceNo) {
		this.disinvoiceNo = disinvoiceNo;
	}

	public String getDisinvoiceAmt() {
		return disinvoiceAmt;
	}

	public void setDisinvoiceAmt(String disinvoiceAmt) {
		this.disinvoiceAmt = disinvoiceAmt;
	}

	public String getConnrotation() {
		return connrotation;
	}

	public void setConnrotation(String connrotation) {
		this.connrotation = connrotation;
	}

	public String getConnvoyage() {
		return connvoyage;
	}

	public void setConnvoyage(String connvoyage) {
		this.connvoyage = connvoyage;
	}

	public String getConnmonth() {
		return connmonth;
	}

	public void setConnmonth(String connmonth) {
		this.connmonth = connmonth;
	}

	public String getConnDate() {
		return connDate;
	}

	public void setConnDate(String connDate) {
		this.connDate = connDate;
	}

	public String getConninvoiceno() {
		return conninvoiceno;
	}

	public void setConninvoiceno(String conninvoiceno) {
		this.conninvoiceno = conninvoiceno;
	}

	public String getConninvoiceAmt() {
		return conninvoiceAmt;
	}

	public void setConninvoiceAmt(String conninvoiceAmt) {
		this.conninvoiceAmt = conninvoiceAmt;
	}

	public String getTime() {
		return time;
	}

	public void setTime(String time) {
		this.time = time;
	}

	public String getSailingport() {
		return sailingport;
	}

	public void setSailingport(String sailingport) {
		this.sailingport = sailingport;
	}

	public String getEtapod() {
		return etapod;
	}

	public void setEtapod(String etapod) {
		this.etapod = etapod;
	}

	public String getDwelling_time() {
		return dwelling_time;
	}

	public void setDwelling_time(String dwelling_time) {
		this.dwelling_time = dwelling_time;
	}

	public String getAgeing_days() {
		return ageing_days;
	}

	public void setAgeing_days(String ageing_days) {
		this.ageing_days = ageing_days;
	}

	public String getFinal_day_storage() {
		return final_day_storage;
	}

	public void setFinal_day_storage(String final_day_storage) {
		this.final_day_storage = final_day_storage;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getLoad_submit() {
		return load_submit;
	}

	public void setLoad_submit(String load_submit) {
		this.load_submit = load_submit;
	}

	public String getRemarks1() {
		return remarks1;
	}

	public void setRemarks1(String remarks1) {
		this.remarks1 = remarks1;
	}

	public String getDischargerotation() {
		return dischargerotation;
	}

	public void setDischargerotation(String dischargerotation) {
		this.dischargerotation = dischargerotation;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}

	public boolean isSelect() {
		return select;
	}

	public void setSelect(boolean select) {
		this.select = select;
	}

	public String getUploaded_by() {
		return uploaded_by;
	}

	public void setUploaded_by(String uploaded_by) {
		this.uploaded_by = uploaded_by;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getCurrvoyage() {
		return currvoyage;
	}

	public void setCurrvoyage(String currvoyage) {
		this.currvoyage = currvoyage;
	}

	public String getLoaddate() {
		return loaddate;
	}

	public void setLoaddate(String loaddate) {
		this.loaddate = loaddate;
	}

	public String getFeedays() {
		return feedays;
	}

	public void setFeedays(String feedays) {
		this.feedays = feedays;
	}
	

}
