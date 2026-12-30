package com.feedertech.operation.report.bunkerReportCosting;

import com.feedertech.common.util.BasicResultBean;

public class BunkerReportCosting extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private String id;
	private String text;
	private String vessel;
	private String voyageNo;
	private String port;
	private String vessel_arrived_harbour;
	private String berthed;
	private String DEPARTURE_DT;
	private String hatch_cover_moves;
	private String GEAR_BOX;
	private String no_of_tugs;
	private Double tugs_For_Sailing;
	private Double LOAD_TONS;
	private Double DISCHARGE_TONS;
	private Double AMT_USD;
	private Double EXG_RATE;
	private Double LIGHT_DUES;
	private Double LIGHT_DUES_CARGO;
	private String OHTER_INFO;
	private String REMARKS;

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

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getVessel_arrived_harbour() {
		return vessel_arrived_harbour;
	}

	public void setVessel_arrived_harbour(String vessel_arrived_harbour) {
		this.vessel_arrived_harbour = vessel_arrived_harbour;
	}

	public String getBerthed() {
		return berthed;
	}

	public void setBerthed(String berthed) {
		this.berthed = berthed;
	}

	public String getDEPARTURE_DT() {
		return DEPARTURE_DT;
	}

	public void setDEPARTURE_DT(String dEPARTURE_DT) {
		DEPARTURE_DT = dEPARTURE_DT;
	}

	public String getHatch_cover_moves() {
		return hatch_cover_moves;
	}

	public void setHatch_cover_moves(String hatch_cover_moves) {
		this.hatch_cover_moves = hatch_cover_moves;
	}

	public String getGEAR_BOX() {
		return GEAR_BOX;
	}

	public void setGEAR_BOX(String gEAR_BOX) {
		GEAR_BOX = gEAR_BOX;
	}

	public String getNo_of_tugs() {
		return no_of_tugs;
	}

	public void setNo_of_tugs(String no_of_tugs) {
		this.no_of_tugs = no_of_tugs;
	}

	public Double getTugs_For_Sailing() {
		return tugs_For_Sailing;
	}

	public void setTugs_For_Sailing(Double tugs_For_Sailing) {
		this.tugs_For_Sailing = tugs_For_Sailing;
	}

	public Double getLOAD_TONS() {
		return LOAD_TONS;
	}

	public void setLOAD_TONS(Double lOAD_TONS) {
		LOAD_TONS = lOAD_TONS;
	}

	public Double getDISCHARGE_TONS() {
		return DISCHARGE_TONS;
	}

	public void setDISCHARGE_TONS(Double dISCHARGE_TONS) {
		DISCHARGE_TONS = dISCHARGE_TONS;
	}

	public Double getAMT_USD() {
		return AMT_USD;
	}

	public void setAMT_USD(Double aMT_USD) {
		AMT_USD = aMT_USD;
	}

	public Double getEXG_RATE() {
		return EXG_RATE;
	}

	public void setEXG_RATE(Double eXG_RATE) {
		EXG_RATE = eXG_RATE;
	}

	public Double getLIGHT_DUES() {
		return LIGHT_DUES;
	}

	public void setLIGHT_DUES(Double lIGHT_DUES) {
		LIGHT_DUES = lIGHT_DUES;
	}

	public Double getLIGHT_DUES_CARGO() {
		return LIGHT_DUES_CARGO;
	}

	public void setLIGHT_DUES_CARGO(Double lIGHT_DUES_CARGO) {
		LIGHT_DUES_CARGO = lIGHT_DUES_CARGO;
	}

	public String getOHTER_INFO() {
		return OHTER_INFO;
	}

	public void setOHTER_INFO(String oHTER_INFO) {
		OHTER_INFO = oHTER_INFO;
	}

	public String getREMARKS() {
		return REMARKS;
	}

	public void setREMARKS(String rEMARKS) {
		REMARKS = rEMARKS;
	}

}