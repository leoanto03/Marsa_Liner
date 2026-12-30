package com.feedertech.mis.chairmanDashboard;

import java.util.ArrayList;
import java.util.List;

/** The whole Chairman's Dashboard payload -- one call loads the screen. */
public class ChairmanDashboardResultBean {

	private boolean success;
	private String message;
	private String asOn;
	private boolean portGeoReady;
	private DashboardFleetBean fleet;
	private List<DashboardVesselBean> vessels = new ArrayList<>();
	private List<DashboardAttentionBean> attention = new ArrayList<>();
	private List<DashboardUpcomingBean> upcoming = new ArrayList<>();

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getAsOn() {
		return asOn;
	}

	public void setAsOn(String asOn) {
		this.asOn = asOn;
	}

	public boolean isPortGeoReady() {
		return portGeoReady;
	}

	public void setPortGeoReady(boolean portGeoReady) {
		this.portGeoReady = portGeoReady;
	}

	public DashboardFleetBean getFleet() {
		return fleet;
	}

	public void setFleet(DashboardFleetBean fleet) {
		this.fleet = fleet;
	}

	public List<DashboardVesselBean> getVessels() {
		return vessels;
	}

	public void setVessels(List<DashboardVesselBean> vessels) {
		this.vessels = vessels;
	}

	public List<DashboardAttentionBean> getAttention() {
		return attention;
	}

	public void setAttention(List<DashboardAttentionBean> attention) {
		this.attention = attention;
	}

	public List<DashboardUpcomingBean> getUpcoming() {
		return upcoming;
	}

	public void setUpcoming(List<DashboardUpcomingBean> upcoming) {
		this.upcoming = upcoming;
	}
}
