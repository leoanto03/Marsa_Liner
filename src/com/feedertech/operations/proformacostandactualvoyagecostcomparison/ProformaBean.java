package com.feedertech.operations.proformacostandactualvoyagecostcomparison;

public class ProformaBean {

	private String fromDate;
	private String toDate;

	private String created_by;
	private String created_date;

	private String voyage;
	private String sector_id;
	private String completiondate;
	private String difference;

	public String getDifference() {
		return difference;
	}

	public void setDifference(String difference) {
		this.difference = difference;
	}

	private String proforma_days;
	private String proformachartercost;
	private String actualchartercost;
	private String proforma_fobunkercost;
	private String actual_fo_bunkercost;
	private String proformavlsfobunkercost;
	private String actual_vlsfobunkercost;
	private String proformagobunkercost;
	private String actual_go_bunkercost;
	private String proformalsmgobunkercost;
	private String actual_gols_bunkercost;
	private String proforma_port_cost;
	private String actual_portcost;
	private String proformamisccost;
	private String actual_misccsot;
	private double totalproforma;
	private double totalactual;

	
	
	public double getTotalproforma() {
		return totalproforma;
	}

	public void setTotalproforma(double totalproforma) {
		this.totalproforma = totalproforma;
	}

	public double getTotalactual() {
		return totalactual;
	}

	public void setTotalactual(double totalactual) {
		this.totalactual = totalactual;
	}

	public String getActual_misccsot() {
		return actual_misccsot;
	}

	public void setActual_misccsot(String actual_misccsot) {
		this.actual_misccsot = actual_misccsot;
	}

	public String getVoyage() {
		return voyage;
	}

	public String getSector_id() {
		return sector_id;
	}

	public String getCompletiondate() {
		return completiondate;
	}

	public String getProforma_days() {
		return proforma_days;
	}

	public String getProformachartercost() {
		return proformachartercost;
	}

	public String getActualchartercost() {
		return actualchartercost;
	}

	public String getProforma_fobunkercost() {
		return proforma_fobunkercost;
	}

	public String getActual_fo_bunkercost() {
		return actual_fo_bunkercost;
	}

	public String getProformavlsfobunkercost() {
		return proformavlsfobunkercost;
	}

	public String getActual_vlsfobunkercost() {
		return actual_vlsfobunkercost;
	}

	public String getProformagobunkercost() {
		return proformagobunkercost;
	}

	public String getActual_go_bunkercost() {
		return actual_go_bunkercost;
	}

	public String getProformalsmgobunkercost() {
		return proformalsmgobunkercost;
	}

	public String getActual_gols_bunkercost() {
		return actual_gols_bunkercost;
	}

	public String getProforma_port_cost() {
		return proforma_port_cost;
	}

	public String getActual_portcost() {
		return actual_portcost;
	}

	public String getProformamisccost() {
		return proformamisccost;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public void setSector_id(String sector_id) {
		this.sector_id = sector_id;
	}

	public void setCompletiondate(String completiondate) {
		this.completiondate = completiondate;
	}

	public void setProforma_days(String proforma_days) {
		this.proforma_days = proforma_days;
	}

	public void setProformachartercost(String proformachartercost) {
		this.proformachartercost = proformachartercost;
	}

	public void setActualchartercost(String actualchartercost) {
		this.actualchartercost = actualchartercost;
	}

	public void setProforma_fobunkercost(String proforma_fobunkercost) {
		this.proforma_fobunkercost = proforma_fobunkercost;
	}

	public void setActual_fo_bunkercost(String actual_fo_bunkercost) {
		this.actual_fo_bunkercost = actual_fo_bunkercost;
	}

	public void setProformavlsfobunkercost(String proformavlsfobunkercost) {
		this.proformavlsfobunkercost = proformavlsfobunkercost;
	}

	public void setActual_vlsfobunkercost(String actual_vlsfobunkercost) {
		this.actual_vlsfobunkercost = actual_vlsfobunkercost;
	}

	public void setProformagobunkercost(String proformagobunkercost) {
		this.proformagobunkercost = proformagobunkercost;
	}

	public void setActual_go_bunkercost(String actual_go_bunkercost) {
		this.actual_go_bunkercost = actual_go_bunkercost;
	}

	public void setProformalsmgobunkercost(String proformalsmgobunkercost) {
		this.proformalsmgobunkercost = proformalsmgobunkercost;
	}

	public void setActual_gols_bunkercost(String actual_gols_bunkercost) {
		this.actual_gols_bunkercost = actual_gols_bunkercost;
	}

	public void setProforma_port_cost(String proforma_port_cost) {
		this.proforma_port_cost = proforma_port_cost;
	}

	public void setActual_portcost(String actual_portcost) {
		this.actual_portcost = actual_portcost;
	}

	public void setProformamisccost(String proformamisccost) {
		this.proformamisccost = proformamisccost;
	}

	public String getFromDate() {
		return fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public String getCreated_by() {
		return created_by;
	}

	public String getCreated_date() {
		return created_date;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public void setCreated_by(String created_by) {
		this.created_by = created_by;
	}

	public void setCreated_date(String created_date) {
		this.created_date = created_date;
	}

}
