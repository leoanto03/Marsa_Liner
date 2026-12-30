package com.feedertech.mis.chairmanDashboard;

import java.util.ArrayList;
import java.util.List;

/**
 * One own-fleet vessel on its current voyage: where it is (and why we think so),
 * the key figures for the KPI strip, and its port calls.
 *
 * Package-private fields at the end are service working values (no getters, so
 * not serialised).
 */
public class DashboardVesselBean {

	private String code;
	private String name;
	private String imo;
	private Integer capacity;
	private String voyageId;

	/* map pin */
	private String source;
	private String state;
	private Double lat;
	private Double lon;
	private String positionTime;
	private Double course;
	private Double speed;
	private Double distanceToGo;
	private String masterEta;
	private String mapLabel;
	private List<double[]> track = new ArrayList<>();

	/* labels */
	private String chipText;
	private String chipTone;
	private String statusLabel;
	private String statusTone;
	private String statusNote;
	private String locationLabel;
	private String locationNote;
	private String nextPortName;
	private String nextPortEta;
	private String overviewPosition;
	private String overviewSource;
	private String overviewStatus;
	private String overviewTone;

	/* figures */
	private Integer loaded;
	private Integer discharged;
	private Integer onBoard;
	private Integer utilNowPct;
	private Double utilAvgPct;
	private int portsLoaded;
	private int portsDischarged;
	private int callsDone;
	private int callsTotal;

	private Integer currentSeq;
	private Integer nextSeq;
	private Integer selectedSeq;
	private List<DashboardCallBean> calls = new ArrayList<>();

	java.util.Date noonTime;
	java.util.Date masterEtaDt;
	java.util.Date anchorSince;
	int currentIdx = -1;
	int nextIdx = -1;
	int pinIdx = -1;

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getImo() {
		return imo;
	}

	public void setImo(String imo) {
		this.imo = imo;
	}

	public Integer getCapacity() {
		return capacity;
	}

	public void setCapacity(Integer capacity) {
		this.capacity = capacity;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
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

	public String getPositionTime() {
		return positionTime;
	}

	public void setPositionTime(String positionTime) {
		this.positionTime = positionTime;
	}

	public Double getCourse() {
		return course;
	}

	public void setCourse(Double course) {
		this.course = course;
	}

	public Double getSpeed() {
		return speed;
	}

	public void setSpeed(Double speed) {
		this.speed = speed;
	}

	public Double getDistanceToGo() {
		return distanceToGo;
	}

	public void setDistanceToGo(Double distanceToGo) {
		this.distanceToGo = distanceToGo;
	}

	public String getMasterEta() {
		return masterEta;
	}

	public void setMasterEta(String masterEta) {
		this.masterEta = masterEta;
	}

	public String getMapLabel() {
		return mapLabel;
	}

	public void setMapLabel(String mapLabel) {
		this.mapLabel = mapLabel;
	}

	public List<double[]> getTrack() {
		return track;
	}

	public void setTrack(List<double[]> track) {
		this.track = track;
	}

	public String getChipText() {
		return chipText;
	}

	public void setChipText(String chipText) {
		this.chipText = chipText;
	}

	public String getChipTone() {
		return chipTone;
	}

	public void setChipTone(String chipTone) {
		this.chipTone = chipTone;
	}

	public String getStatusLabel() {
		return statusLabel;
	}

	public void setStatusLabel(String statusLabel) {
		this.statusLabel = statusLabel;
	}

	public String getStatusTone() {
		return statusTone;
	}

	public void setStatusTone(String statusTone) {
		this.statusTone = statusTone;
	}

	public String getStatusNote() {
		return statusNote;
	}

	public void setStatusNote(String statusNote) {
		this.statusNote = statusNote;
	}

	public String getLocationLabel() {
		return locationLabel;
	}

	public void setLocationLabel(String locationLabel) {
		this.locationLabel = locationLabel;
	}

	public String getLocationNote() {
		return locationNote;
	}

	public void setLocationNote(String locationNote) {
		this.locationNote = locationNote;
	}

	public String getNextPortName() {
		return nextPortName;
	}

	public void setNextPortName(String nextPortName) {
		this.nextPortName = nextPortName;
	}

	public String getNextPortEta() {
		return nextPortEta;
	}

	public void setNextPortEta(String nextPortEta) {
		this.nextPortEta = nextPortEta;
	}

	public String getOverviewPosition() {
		return overviewPosition;
	}

	public void setOverviewPosition(String overviewPosition) {
		this.overviewPosition = overviewPosition;
	}

	public String getOverviewSource() {
		return overviewSource;
	}

	public void setOverviewSource(String overviewSource) {
		this.overviewSource = overviewSource;
	}

	public String getOverviewStatus() {
		return overviewStatus;
	}

	public void setOverviewStatus(String overviewStatus) {
		this.overviewStatus = overviewStatus;
	}

	public String getOverviewTone() {
		return overviewTone;
	}

	public void setOverviewTone(String overviewTone) {
		this.overviewTone = overviewTone;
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

	public Integer getUtilNowPct() {
		return utilNowPct;
	}

	public void setUtilNowPct(Integer utilNowPct) {
		this.utilNowPct = utilNowPct;
	}

	public Double getUtilAvgPct() {
		return utilAvgPct;
	}

	public void setUtilAvgPct(Double utilAvgPct) {
		this.utilAvgPct = utilAvgPct;
	}

	public int getPortsLoaded() {
		return portsLoaded;
	}

	public void setPortsLoaded(int portsLoaded) {
		this.portsLoaded = portsLoaded;
	}

	public int getPortsDischarged() {
		return portsDischarged;
	}

	public void setPortsDischarged(int portsDischarged) {
		this.portsDischarged = portsDischarged;
	}

	public int getCallsDone() {
		return callsDone;
	}

	public void setCallsDone(int callsDone) {
		this.callsDone = callsDone;
	}

	public int getCallsTotal() {
		return callsTotal;
	}

	public void setCallsTotal(int callsTotal) {
		this.callsTotal = callsTotal;
	}

	public Integer getCurrentSeq() {
		return currentSeq;
	}

	public void setCurrentSeq(Integer currentSeq) {
		this.currentSeq = currentSeq;
	}

	public Integer getNextSeq() {
		return nextSeq;
	}

	public void setNextSeq(Integer nextSeq) {
		this.nextSeq = nextSeq;
	}

	public Integer getSelectedSeq() {
		return selectedSeq;
	}

	public void setSelectedSeq(Integer selectedSeq) {
		this.selectedSeq = selectedSeq;
	}

	public List<DashboardCallBean> getCalls() {
		return calls;
	}

	public void setCalls(List<DashboardCallBean> calls) {
		this.calls = calls;
	}
}
