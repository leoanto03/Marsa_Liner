package com.feedertech.operations.voyage.planVoyage;

public class PreVoyageEstimationBean {
	
private String vesselName;
	
	private String voyageNo;

	private String RVDays;
	
	private String Poc;
	
	private String Charter_hire;

	
	private String  eff_teu;
	
	private String eff_teu_weight;

	private String portName;  // Port Name or Coordinates
    private Double distance;               // Distance
    private Double eca;                    // ECA
    private Double weather;                // Weather(%)
    private Double speed;                  // Speed
    private Double seadays;                 // Sea day
	private Double portdays;                // Port day
    private Double portCharge;             // Port charge
    private String arrival;                // Arrival
    private String departure;              // Departure

// Bunker consumption and price (Leg & Port)
	private String VlsoSea;
    private String VlsoPort;
    private String VlsoPrice;
    private String MgoSea;
    private String MgoPort;
    private String MgoPrice;
    
 // GP & Slot cost
    private String gp1;
	private String gp2;
    private String gp3;
    
    // Cost
    private String ewri;
    private String round_off_cost;
    
// Sectorial Percentage & Slot cost

	private String leg;
    private String direction;

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public String getRVDays() {
		return RVDays;
	}

	public void setRVDays(String rVDays) {
		RVDays = rVDays;
	}

	public String getPoc() {
		return Poc;
	}

	public void setPoc(String poc) {
		Poc = poc;
	}

	public String getCharter_hire() {
		return Charter_hire;
	}

	public void setCharter_hire(String charter_hire) {
		Charter_hire = charter_hire;
	}


	
	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}
	
	


	public Double getDistance() {
		return distance;
	}

	public void setDistance(Double distance) {
		this.distance = distance;
	}

	public Double getEca() {
		return eca;
	}

	public void setEca(Double eca) {
		this.eca = eca;
	}

	public Double getWeather() {
		return weather;
	}

	public void setWeather(Double weather) {
		this.weather = weather;
	}

	public Double getSpeed() {
		return speed;
	}

	public void setSpeed(Double speed) {
		this.speed = speed;
	}



	public Double getPortCharge() {
		return portCharge;
	}

	public void setPortCharge(Double portCharge) {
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

	public String getPortName() {
		return portName;
	}

	public void setPortName(String portName) {
		this.portName = portName;
	}

	public String getEff_teu_weight() {
		return eff_teu_weight;
	}

	public void setEff_teu_weight(String eff_teu_weight) {
		this.eff_teu_weight = eff_teu_weight;
	}

	public String getEff_teu() {
		return eff_teu;
	}

	public void setEff_teu(String eff_teu) {
		this.eff_teu = eff_teu;
	}

    public Double getSeadays() {
		return seadays;
	}

	public void setSeadays(Double seadays) {
		this.seadays = seadays;
	}

	public Double getPortdays() {
		return portdays;
	}

	public void setPortdays(Double portdays) {
		this.portdays = portdays;
	}


	
    public String getVlsoSea() {
		return VlsoSea;
	}

	public void setVlsoSea(String vlsoSea) {
		VlsoSea = vlsoSea;
	}

	public String getVlsoPort() {
		return VlsoPort;
	}

	public void setVlsoPort(String vlsoPort) {
		VlsoPort = vlsoPort;
	}

	public String getVlsoPrice() {
		return VlsoPrice;
	}

	public void setVlsoPrice(String vlsoPrice) {
		VlsoPrice = vlsoPrice;
	}

	public String getMgoSea() {
		return MgoSea;
	}

	public void setMgoSea(String mgoSea) {
		MgoSea = mgoSea;
	}

	public String getMgoPort() {
		return MgoPort;
	}

	public void setMgoPort(String mgoPort) {
		MgoPort = mgoPort;
	}

	public String getMgoPrice() {
		return MgoPrice;
	}

	public void setMgoPrice(String mgoPrice) {
		MgoPrice = mgoPrice;
	}

	public String getRound_off_cost() {
		return round_off_cost;
	}

	public void setRound_off_cost(String round_off_cost) {
		this.round_off_cost = round_off_cost;
	}

	public String getEwri() {
		return ewri;
	}

	public void setEwri(String ewri) {
		this.ewri = ewri;
	}
    public String getGp1() {
		return gp1;
	}

	public void setGp1(String gp1) {
		this.gp1 = gp1;
	}

	public String getGp2() {
		return gp2;
	}

	public void setGp2(String gp2) {
		this.gp2 = gp2;
	}

	public String getGp3() {
		return gp3;
	}

	public void setGp3(String gp3) {
		this.gp3 = gp3;
	}
	
    
    public String getLeg() {
		return leg;
	}

	public void setLeg(String leg) {
		this.leg = leg;
	}

	public String getDirection() {
		return direction;
	}

	public void setDirection(String direction) {
		this.direction = direction;
	}

}
