package com.feedertech.operation.report.voyageCostingOptimizedMax;

public class BunkerConsumptionBeanMax {
	
	private double sno;
	private String port;
	private String arrival_departure_dt;
	private double port_sequence;
	private double vslfo_bunker_re_ar_dep;
	private double lsmgo_bunker_re_ar_dep;
	private double vslfo_bunker_ar_dep;
	private double lsmgo_bunker_ar_dep;
	private boolean flag_bunker_consumption;
	
	private boolean next_voyage_flag;
	
	private String from_port_id;
	private String to_port_id;
	
	private double distance;
	
	private double pre_rob;
	
	
	private double rfrsloaded;
	
	private double rfrsdischarge;
	
	
	public String getFrom_port_id() {
		return from_port_id;
	}
	public void setFrom_port_id(String from_port_id) {
		this.from_port_id = from_port_id;
	}
	public String getTo_port_id() {
		return to_port_id;
	}
	public void setTo_port_id(String to_port_id) {
		this.to_port_id = to_port_id;
	}
	public double getDistance() {
		return distance;
	}
	public void setDistance(double distance) {
		this.distance = distance;
	}
	public double getSno() {
		return sno;
	}
	public void setSno(double sno) {
		this.sno = sno;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public String getArrival_departure_dt() {
		return arrival_departure_dt;
	}
	public void setArrival_departure_dt(String arrival_departure_dt) {
		this.arrival_departure_dt = arrival_departure_dt;
	}
	public double getPort_sequence() {
		return port_sequence;
	}
	public void setPort_sequence(double port_sequence) {
		this.port_sequence = port_sequence;
	}
	public double getVslfo_bunker_re_ar_dep() {
		return vslfo_bunker_re_ar_dep;
	}
	public void setVslfo_bunker_re_ar_dep(double vslfo_bunker_re_ar_dep) {
		this.vslfo_bunker_re_ar_dep = vslfo_bunker_re_ar_dep;
	}
	public double getLsmgo_bunker_re_ar_dep() {
		return lsmgo_bunker_re_ar_dep;
	}
	public void setLsmgo_bunker_re_ar_dep(double lsmgo_bunker_re_ar_dep) {
		this.lsmgo_bunker_re_ar_dep = lsmgo_bunker_re_ar_dep;
	}
	public double getVslfo_bunker_ar_dep() {
		return vslfo_bunker_ar_dep;
	}
	public void setVslfo_bunker_ar_dep(double vslfo_bunker_ar_dep) {
		this.vslfo_bunker_ar_dep = vslfo_bunker_ar_dep;
	}
	public double getLsmgo_bunker_ar_dep() {
		return lsmgo_bunker_ar_dep;
	}
	public void setLsmgo_bunker_ar_dep(double lsmgo_bunker_ar_dep) {
		this.lsmgo_bunker_ar_dep = lsmgo_bunker_ar_dep;
	}
	public boolean isFlag_bunker_consumption() {
		return flag_bunker_consumption;
	}
	public void setFlag_bunker_consumption(boolean flag_bunker_consumption) {
		this.flag_bunker_consumption = flag_bunker_consumption;
	}
	public boolean isNext_voyage_flag() {
		return next_voyage_flag;
	}
	public void setNext_voyage_flag(boolean next_voyage_flag) {
		this.next_voyage_flag = next_voyage_flag;
	}
	public double getRfrsloaded() {
		return rfrsloaded;
	}
	public void setRfrsloaded(double rfrsloaded) {
		this.rfrsloaded = rfrsloaded;
	}
	public double getPre_rob() {
		return pre_rob;
	}
	public void setPre_rob(double pre_rob) {
		this.pre_rob = pre_rob;
	}
	public double getRfrsdischarge() {
		return rfrsdischarge;
	}
	public void setRfrsdischarge(double rfrsdischarge) {
		this.rfrsdischarge = rfrsdischarge;
	}

}
