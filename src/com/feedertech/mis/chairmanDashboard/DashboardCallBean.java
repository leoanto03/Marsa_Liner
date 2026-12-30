package com.feedertech.mis.chairmanDashboard;

import java.util.Date;

/**
 * One port call (voyage_port row) of a vessel's current voyage -- feeds the map
 * markers, the TEUs table and chart, and the Schedule tab.
 *
 * Times are pre-formatted for display. The package-private fields below the
 * properties are working values for the service only; they have no getters, so
 * they never reach the JSON.
 */
public class DashboardCallBean {

	private int seq;
	private String portCode;
	private String portName;
	private String country;
	private Double lat;
	private Double lon;
	private String status;
	private String eta;
	private String etd;
	private String ata;
	private String atb;
	private String atd;
	private String waiting;
	private Integer loaded;
	private Integer discharged;
	private Integer onBoard;

	Date etaDt;
	Date etdDt;
	Date ataDt;
	Date atbDt;
	Date atdDt;
	double loadTeus;
	double discTeus;
	double onBoardTeus;

	public int getSeq() {
		return seq;
	}

	public void setSeq(int seq) {
		this.seq = seq;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public String getPortName() {
		return portName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public Double getLat() {
		return lat;
	}

	public void setLat(Double lat) {
		this.lat = lat;
	}

	public Double getLon() {
		return lon;
	}

	public void setLon(Double lon) {
		this.lon = lon;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getEta() {
		return eta;
	}

	public void setEta(String eta) {
		this.eta = eta;
	}

	public String getEtd() {
		return etd;
	}

	public void setEtd(String etd) {
		this.etd = etd;
	}

	public String getAta() {
		return ata;
	}

	public void setAta(String ata) {
		this.ata = ata;
	}

	public String getAtb() {
		return atb;
	}

	public void setAtb(String atb) {
		this.atb = atb;
	}

	public String getAtd() {
		return atd;
	}

	public void setAtd(String atd) {
		this.atd = atd;
	}

	public String getWaiting() {
		return waiting;
	}

	public void setWaiting(String waiting) {
		this.waiting = waiting;
	}

	public Integer getLoaded() {
		return loaded;
	}

	public void setLoaded(Integer loaded) {
		this.loaded = loaded;
	}

	public Integer getDischarged() {
		return discharged;
	}

	public void setDischarged(Integer discharged) {
		this.discharged = discharged;
	}

	public Integer getOnBoard() {
		return onBoard;
	}

	public void setOnBoard(Integer onBoard) {
		this.onBoard = onBoard;
	}
}
