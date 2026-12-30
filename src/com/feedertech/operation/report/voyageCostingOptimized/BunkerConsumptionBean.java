package com.feedertech.operation.report.voyageCostingOptimized;

public class BunkerConsumptionBean {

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
	
	private String stage; 

	 private boolean dataRow;
	
	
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
	
	private String portcode;
	private double consumption;
	private double fovlsRate;
	private double golsRate;
	private double bunkerCost;
	private String arrival_date; 
	private String departure_date;
	private double days;
	private double ch_rate;
	private double ch_cost;


	public String getPortcode() {
		return portcode;
	}
	public void setPortcode(String portcode) {
		this.portcode = portcode;
	}
	public double getConsumption() {
		return consumption;
	}
	public void setConsumption(double consumption) {
		this.consumption = consumption;
	}
	public double getFovlsRate() {
		return fovlsRate;
	}
	public void setFovlsRate(double fovlsRate) {
		this.fovlsRate = fovlsRate;
	}
	public double getBunkerCost() {
		return bunkerCost;
	}
	public void setBunkerCost(double bunkerCost) {
		this.bunkerCost = bunkerCost;
	}
	public double getGolsRate() {
		return golsRate;
	}
	public void setGolsRate(double golsRate) {
		this.golsRate = golsRate;
	}
	public String getArrival_date() {
		return arrival_date;
	}
	public void setArrival_date(String arrival_date) {
		this.arrival_date = arrival_date;
	}
	public String getDeparture_date() {
		return departure_date;
	}
	public void setDeparture_date(String departure_date) {
		this.departure_date = departure_date;
	}
	public double getDays() {
		return days;
	}
	public void setDays(double days) {
		this.days = days;
	}
	public double getCh_rate() {
		return ch_rate;
	}
	public void setCh_rate(double ch_rate) {
		this.ch_rate = ch_rate;
	}
	public double getCh_cost() {
		return ch_cost;
	}
	public void setCh_cost(double ch_cost) {
		this.ch_cost = ch_cost;
	}

	// Port Wise Charter Hire Cost sheet only - off-hire breakdown.
	// days = RV days (existing), actualDays = days - offHireDays, actualCost = actualDays * ch_rate
	private double offHireDays;
	private double actualDays;
	private double actualCost;
	private String offHireNote;
	private boolean offHireExceedsRvDays;

	public double getOffHireDays() {
		return offHireDays;
	}
	public void setOffHireDays(double offHireDays) {
		this.offHireDays = offHireDays;
	}
	public double getActualDays() {
		return actualDays;
	}
	public void setActualDays(double actualDays) {
		this.actualDays = actualDays;
	}
	public double getActualCost() {
		return actualCost;
	}
	public void setActualCost(double actualCost) {
		this.actualCost = actualCost;
	}
	public String getOffHireNote() {
		return offHireNote;
	}
	public void setOffHireNote(String offHireNote) {
		this.offHireNote = offHireNote;
	}
	// Port wise bunker cost (VSLFO / LSMGO) tables only - off-hire deduction.
	// bunkerCost = gross (existing), netBunkerCost = bunkerCost - offHireDeduction
	private double bunkerOffHireQty;
	private double bunkerOffHireDeduction;
	private double netBunkerCost;
	private String bunkerOffHireNote;
	private boolean bunkerDeductionExceedsCost;

	public double getBunkerOffHireQty() {
		return bunkerOffHireQty;
	}
	public void setBunkerOffHireQty(double bunkerOffHireQty) {
		this.bunkerOffHireQty = bunkerOffHireQty;
	}
	public double getBunkerOffHireDeduction() {
		return bunkerOffHireDeduction;
	}
	public void setBunkerOffHireDeduction(double bunkerOffHireDeduction) {
		this.bunkerOffHireDeduction = bunkerOffHireDeduction;
	}
	public double getNetBunkerCost() {
		return netBunkerCost;
	}
	public void setNetBunkerCost(double netBunkerCost) {
		this.netBunkerCost = netBunkerCost;
	}
	public String getBunkerOffHireNote() {
		return bunkerOffHireNote;
	}
	public void setBunkerOffHireNote(String bunkerOffHireNote) {
		this.bunkerOffHireNote = bunkerOffHireNote;
	}
	public boolean isBunkerDeductionExceedsCost() {
		return bunkerDeductionExceedsCost;
	}
	public void setBunkerDeductionExceedsCost(boolean bunkerDeductionExceedsCost) {
		this.bunkerDeductionExceedsCost = bunkerDeductionExceedsCost;
	}

	public boolean isOffHireExceedsRvDays() {
		return offHireExceedsRvDays;
	}
	public void setOffHireExceedsRvDays(boolean offHireExceedsRvDays) {
		this.offHireExceedsRvDays = offHireExceedsRvDays;
	}

	
	
	private String vessel_arrived_harbour_eosp;
	private String vessel_pilot_station;
	private String anchored;
	private String anchored_away;
	private String pilot_on_board;
	private String berthed;
	private String pilot_away;
	private String contacted_pilot_for_sail;
	private String pilot_on_board_sail;
	private String unberthed;
	private String bosp;
	
	
	public String getVessel_arrived_harbour_eosp() {
		return vessel_arrived_harbour_eosp;
	}
	public void setVessel_arrived_harbour_eosp(String vessel_arrived_harbour_eosp) {
		this.vessel_arrived_harbour_eosp = vessel_arrived_harbour_eosp;
	}
	public String getVessel_pilot_station() {
		return vessel_pilot_station;
	}
	public void setVessel_pilot_station(String vessel_pilot_station) {
		this.vessel_pilot_station = vessel_pilot_station;
	}
	public String getAnchored() {
		return anchored;
	}
	public void setAnchored(String anchored) {
		this.anchored = anchored;
	}
	public String getAnchored_away() {
		return anchored_away;
	}
	public void setAnchored_away(String anchored_away) {
		this.anchored_away = anchored_away;
	}
	public String getPilot_on_board() {
		return pilot_on_board;
	}
	public void setPilot_on_board(String pilot_on_board) {
		this.pilot_on_board = pilot_on_board;
	}
	public String getBerthed() {
		return berthed;
	}
	public void setBerthed(String berthed) {
		this.berthed = berthed;
	}
	public String getPilot_away() {
		return pilot_away;
	}
	public void setPilot_away(String pilot_away) {
		this.pilot_away = pilot_away;
	}
	public String getContacted_pilot_for_sail() {
		return contacted_pilot_for_sail;
	}
	public void setContacted_pilot_for_sail(String contacted_pilot_for_sail) {
		this.contacted_pilot_for_sail = contacted_pilot_for_sail;
	}
	public String getPilot_on_board_sail() {
		return pilot_on_board_sail;
	}
	public void setPilot_on_board_sail(String pilot_on_board_sail) {
		this.pilot_on_board_sail = pilot_on_board_sail;
	}
	public String getUnberthed() {
		return unberthed;
	}
	public void setUnberthed(String unberthed) {
		this.unberthed = unberthed;
	}
	public String getBosp() {
		return bosp;
	}
	public void setBosp(String bosp) {
		this.bosp = bosp;
	}
	public String getStage() {
		return stage;
	}
	public void setStage(String stage) {
		this.stage = stage;
	}
	public boolean isDataRow() {
		return dataRow;
	}
	public void setDataRow(boolean dataRow) {
		this.dataRow = dataRow;
	}



}
