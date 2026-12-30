package com.feedertech.operations.voyage.preVoyageEstimation;

public class PortDetailBean {

	private String portName;
    private double distance;
    private double eca;
    private double weather;
    private double speed;
    private double seadays;
    private double portdays;
    private double portCharge;
    private String arrival;
    private String departure;

    // Actuals - keyed by the user, except arrival / departure which are pulled
    // from the arrival & departure reports when the voyage has sailed.
    private double actDistance;
    private double actEca;
    private double actWeather;
    private double actSpeed;
    private double actSeadays;
    private double actPortdays;
    private double actPortCharge;
    private String actArrival;
    private String actDeparture;
    /* free text against the call, shown after Arrival / Departure */
    private String remarks;

    public String getRemarks() {
        return remarks;
    }
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

	public double getActDistance() {
		return actDistance;
	}
	public void setActDistance(double actDistance) {
		this.actDistance = actDistance;
	}
	public double getActEca() {
		return actEca;
	}
	public void setActEca(double actEca) {
		this.actEca = actEca;
	}
	public double getActWeather() {
		return actWeather;
	}
	public void setActWeather(double actWeather) {
		this.actWeather = actWeather;
	}
	public double getActSpeed() {
		return actSpeed;
	}
	public void setActSpeed(double actSpeed) {
		this.actSpeed = actSpeed;
	}
	public double getActSeadays() {
		return actSeadays;
	}
	public void setActSeadays(double actSeadays) {
		this.actSeadays = actSeadays;
	}
	public double getActPortdays() {
		return actPortdays;
	}
	public void setActPortdays(double actPortdays) {
		this.actPortdays = actPortdays;
	}
	public double getActPortCharge() {
		return actPortCharge;
	}
	public void setActPortCharge(double actPortCharge) {
		this.actPortCharge = actPortCharge;
	}
	public String getActArrival() {
		return actArrival;
	}
	public void setActArrival(String actArrival) {
		this.actArrival = actArrival;
	}
	public String getActDeparture() {
		return actDeparture;
	}
	public void setActDeparture(String actDeparture) {
		this.actDeparture = actDeparture;
	}

	public String getPortName() {
		return portName;
	}
	public void setPortName(String portName) {
		this.portName = portName;
	}
	public double getDistance() {
		return distance;
	}
	public void setDistance(double distance) {
		this.distance = distance;
	}
	public double getEca() {
		return eca;
	}
	public void setEca(double eca) {
		this.eca = eca;
	}
	public double getWeather() {
		return weather;
	}
	public void setWeather(double weather) {
		this.weather = weather;
	}
	public double getSpeed() {
		return speed;
	}
	public void setSpeed(double speed) {
		this.speed = speed;
	}
	public double getSeadays() {
		return seadays;
	}
	public void setSeadays(double seadays) {
		this.seadays = seadays;
	}
	public double getPortdays() {
		return portdays;
	}
	public void setPortdays(double portdays) {
		this.portdays = portdays;
	}
	public double getPortCharge() {
		return portCharge;
	}
	public void setPortCharge(double portCharge) {
		this.portCharge = portCharge;
	}
	public String getArrival() {
		return arrival;
	}
	public void setArrival(String arrival) {
		this.arrival = arrival;
	}
	public String getDeparture() {
		return departure;
	}
	public void setDeparture(String departure) {
		this.departure = departure;
	}
	
}
