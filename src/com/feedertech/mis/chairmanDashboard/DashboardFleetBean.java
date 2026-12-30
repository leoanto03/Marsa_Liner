package com.feedertech.mis.chairmanDashboard;

/** Fleet-wide figures for the KPI strip when "Fleet" is selected. */
public class DashboardFleetBean {

	private int vessels;
	private int capacity;
	private int noonCount;
	private int otherCount;
	private int atSea;
	private int atAnchor;
	private int inPort;
	private int overdueCount;
	private String overdueNames;
	private String nextArrivalPort;
	private String nextArrivalVessel;
	private String nextArrivalEta;
	private int loaded;
	private int discharged;
	private int onBoard;
	private Integer utilNowPct;

	public int getVessels() {
		return vessels;
	}

	public void setVessels(int vessels) {
		this.vessels = vessels;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public int getNoonCount() {
		return noonCount;
	}

	public void setNoonCount(int noonCount) {
		this.noonCount = noonCount;
	}

	public int getOtherCount() {
		return otherCount;
	}

	public void setOtherCount(int otherCount) {
		this.otherCount = otherCount;
	}

	public int getAtSea() {
		return atSea;
	}

	public void setAtSea(int atSea) {
		this.atSea = atSea;
	}

	public int getAtAnchor() {
		return atAnchor;
	}

	public void setAtAnchor(int atAnchor) {
		this.atAnchor = atAnchor;
	}

	public int getInPort() {
		return inPort;
	}

	public void setInPort(int inPort) {
		this.inPort = inPort;
	}

	public int getOverdueCount() {
		return overdueCount;
	}

	public void setOverdueCount(int overdueCount) {
		this.overdueCount = overdueCount;
	}

	public String getOverdueNames() {
		return overdueNames;
	}

	public void setOverdueNames(String overdueNames) {
		this.overdueNames = overdueNames;
	}

	public String getNextArrivalPort() {
		return nextArrivalPort;
	}

	public void setNextArrivalPort(String nextArrivalPort) {
		this.nextArrivalPort = nextArrivalPort;
	}

	public String getNextArrivalVessel() {
		return nextArrivalVessel;
	}

	public void setNextArrivalVessel(String nextArrivalVessel) {
		this.nextArrivalVessel = nextArrivalVessel;
	}

	public String getNextArrivalEta() {
		return nextArrivalEta;
	}

	public void setNextArrivalEta(String nextArrivalEta) {
		this.nextArrivalEta = nextArrivalEta;
	}

	public int getLoaded() {
		return loaded;
	}

	public void setLoaded(int loaded) {
		this.loaded = loaded;
	}

	public int getDischarged() {
		return discharged;
	}

	public void setDischarged(int discharged) {
		this.discharged = discharged;
	}

	public int getOnBoard() {
		return onBoard;
	}

	public void setOnBoard(int onBoard) {
		this.onBoard = onBoard;
	}

	public Integer getUtilNowPct() {
		return utilNowPct;
	}

	public void setUtilNowPct(Integer utilNowPct) {
		this.utilNowPct = utilNowPct;
	}
}
