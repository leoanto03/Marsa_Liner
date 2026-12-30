package com.feedertech.operations.voyage.preVoyageEstimation;

import java.util.Map;

public class VoyEstWorksheetBean {

	private String polCode;
	private double opsTeu;

    private double opsTon;

    /* Free text the user records against this POL row - stored inside worksheet_matrix.
       remarks = Sales remarks (the column was renamed, the key kept so saved text stays). */
    private String remarks;
    private String tradeRemarks;

    private Map<String, Map<String, Object>> cells;

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getTradeRemarks() {
		return tradeRemarks;
	}

	public void setTradeRemarks(String tradeRemarks) {
		this.tradeRemarks = tradeRemarks;
	}

	    public String getPolCode() {
		return polCode;
	}

	public void setPolCode(String polCode) {
		this.polCode = polCode;
	}

	public Map<String, Map<String, Object>> getCells() {
		return cells;
	}

	public void setCells(Map<String, Map<String, Object>> cells) {
		this.cells = cells;
	}

	public double getOpsTeu() {
		return opsTeu;
	}

	public void setOpsTeu(double opsTeu) {
		this.opsTeu = opsTeu;
	}

	public double getOpsTon() {
		return opsTon;
	}

	public void setOpsTon(double opsTon) {
		this.opsTon = opsTon;
	}


	
}
