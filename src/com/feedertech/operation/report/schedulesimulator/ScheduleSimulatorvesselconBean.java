package com.feedertech.operation.report.schedulesimulator;

public class ScheduleSimulatorvesselconBean {
	
	private String vessel_code;
	private double speed;
	private double main_eng_cons;
	
	public double getSpeed() {
		return speed;
	}
	public void setSpeed(double speed) {
		this.speed = speed;
	}
	public double getMain_eng_cons() {
		return main_eng_cons;
	}
	public void setMain_eng_cons(double main_eng_cons) {
		this.main_eng_cons = main_eng_cons;
	}
	public String getVessel_code() {
		return vessel_code;
	}
	public void setVessel_code(String vessel_code) {
		this.vessel_code = vessel_code;
	}

}
