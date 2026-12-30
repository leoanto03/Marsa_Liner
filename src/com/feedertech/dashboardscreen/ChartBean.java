package com.feedertech.dashboardscreen;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.commercial.bunkerReport.BunkerReportBean;

public class ChartBean {

	private List<String> chartLabel = new ArrayList<>();
	private List<String> secChartLabel = new ArrayList<>();
	private List<String> malChartLabel = new ArrayList<>();
	private List<String> singChartLabel = new ArrayList<>();
	private List<String> frsChartLabel = new ArrayList<>();
	private List<String> uniChartLabel = new ArrayList<>();

	private List<Double> chartMeasures = new ArrayList<>();
	/** Second series for the utilization charts: the same voyage measured on cargo weight. */
	private List<Double> tonChartMeasures = new ArrayList<>();
	private List<Double> secChartMeasures = new ArrayList<>();
	private List<Double> malChartMeasures = new ArrayList<>();
	private List<Double> singChartMeasures = new ArrayList<>();
	private List<Double> frsChartMeasures = new ArrayList<>();
	private List<Double> uniChartMeasures = new ArrayList<>();

	private List<String> locChartLabel = new ArrayList<>();
	private List<Double> locChartMeasures = new ArrayList<>();
	private List<Double> thirdChartMeasures = new ArrayList<>();
	private List<BunkerReportBean> lFinalList = new ArrayList<>();
	private List<AdministratorBean> voyageList = new ArrayList<>();
	private Double initVesselCapacity;
	private Double initVesselWeight;
	private int count1;
	private int count2;
	private int count3;
	
	private List<String> chartLabelDaily = new ArrayList<>();
	private List<Double> chartMeasuresDaily = new ArrayList<>();
	private List<Double> secChartMeasuresDaily = new ArrayList<>();
	private List<Double> threeChartMeasuresDaily = new ArrayList<>();
	private List<Double> fourChartMeasuresDaily = new ArrayList<>();
	private List<Double> fiveChartMeasuresDaily = new ArrayList<>();
	private List<Double> sixChartMeasuresDaily = new ArrayList<>();
	
	public List<Double> getFourChartMeasuresDaily() {
		return fourChartMeasuresDaily;
	}

	public void setFourChartMeasuresDaily(List<Double> fourChartMeasuresDaily) {
		this.fourChartMeasuresDaily = fourChartMeasuresDaily;
	}

	public List<Double> getFiveChartMeasuresDaily() {
		return fiveChartMeasuresDaily;
	}

	public void setFiveChartMeasuresDaily(List<Double> fiveChartMeasuresDaily) {
		this.fiveChartMeasuresDaily = fiveChartMeasuresDaily;
	}

	public List<Double> getSixChartMeasuresDaily() {
		return sixChartMeasuresDaily;
	}

	public void setSixChartMeasuresDaily(List<Double> sixChartMeasuresDaily) {
		this.sixChartMeasuresDaily = sixChartMeasuresDaily;
	}

	private List<String> chartLabelWeekly = new ArrayList<>();
	private List<Double> chartMeasuresWeekly = new ArrayList<>();
	private List<Double> secChartMeasuresWeekly = new ArrayList<>();
	
 
	private String port;
	private String sector;
	private String option;
	private String fromDate;
	private String toDate;
	private Object speed;
	
	
	
	public Object getSpeed() {
		return speed;
	}

	public void setSpeed(Object speed2) {
		this.speed = speed2;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getOption() {
		return option;
	}

	public void setOption(String option) {
		this.option = option;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public List<Double> getChartMeasuresDaily() {
		return chartMeasuresDaily;
	}

	public void setChartMeasuresDaily(List<Double> chartMeasuresDaily) {
		this.chartMeasuresDaily = chartMeasuresDaily;
	}

	public List<Double> getSecChartMeasuresDaily() {
		return secChartMeasuresDaily;
	}

	public void setSecChartMeasuresDaily(List<Double> secChartMeasuresDaily) {
		this.secChartMeasuresDaily = secChartMeasuresDaily;
	}

	public List<Double> getThreeChartMeasuresDaily() {
		return threeChartMeasuresDaily;
	}

	public void setThreeChartMeasuresDaily(List<Double> threeChartMeasuresDaily) {
		this.threeChartMeasuresDaily = threeChartMeasuresDaily;
	}

	public List<Double> getChartMeasuresWeekly() {
		return chartMeasuresWeekly;
	}

	public void setChartMeasuresWeekly(List<Double> chartMeasuresWeekly) {
		this.chartMeasuresWeekly = chartMeasuresWeekly;
	}

	public List<Double> getSecChartMeasuresWeekly() {
		return secChartMeasuresWeekly;
	}

	public void setSecChartMeasuresWeekly(List<Double> secChartMeasuresWeekly) {
		this.secChartMeasuresWeekly = secChartMeasuresWeekly;
	}

	public List<String> getChartLabelDaily() {
		return chartLabelDaily;
	}

	public void setChartLabelDaily(List<String> chartLabelDaily) {
		this.chartLabelDaily = chartLabelDaily;
	}


	public List<String> getChartLabelWeekly() {
		return chartLabelWeekly;
	}

	public void setChartLabelWeekly(List<String> chartLabelWeekly) {
		this.chartLabelWeekly = chartLabelWeekly;
	}

	

	public List<String> getSingChartLabel() {
		return singChartLabel;
	}

	public void setSingChartLabel(List<String> singChartLabel) {
		this.singChartLabel = singChartLabel;
	}

	public List<String> getFrsChartLabel() {
		return frsChartLabel;
	}

	public void setFrsChartLabel(List<String> frsChartLabel) {
		this.frsChartLabel = frsChartLabel;
	}

	public List<String> getUniChartLabel() {
		return uniChartLabel;
	}

	public void setUniChartLabel(List<String> uniChartLabel) {
		this.uniChartLabel = uniChartLabel;
	}

	public List<Double> getSingChartMeasures() {
		return singChartMeasures;
	}

	public void setSingChartMeasures(List<Double> singChartMeasures) {
		this.singChartMeasures = singChartMeasures;
	}

	public List<Double> getFrsChartMeasures() {
		return frsChartMeasures;
	}

	public void setFrsChartMeasures(List<Double> frsChartMeasures) {
		this.frsChartMeasures = frsChartMeasures;
	}

	public List<Double> getUniChartMeasures() {
		return uniChartMeasures;
	}

	public void setUniChartMeasures(List<Double> uniChartMeasures) {
		this.uniChartMeasures = uniChartMeasures;
	}
	
	public void addSingChartMeasures(Double measures) {
		singChartMeasures.add(measures);
	}
	public void addSingChartLabel(String label) {
		singChartLabel.add(label);
	}
	
	public void addFrsChartMeasures(Double measures) {
		frsChartMeasures.add(measures);
	}
	public void addFrsChartLabel(String label) {
		frsChartLabel.add(label);
	}
	
	public void addUniChartMeasures(Double measures) {
		uniChartMeasures.add(measures);
	}
	public void addUniChartLabel(String label) {
		uniChartLabel.add(label);
	}

	public List<String> getLocChartLabel() {
		return locChartLabel;
	}

	public void setLocChartLabel(List<String> locChartLabel) {
		this.locChartLabel = locChartLabel;
	}

	public void addLocChartLabel(String label) {
		locChartLabel.add(label);
	}
	
	public void addLocChartMeasures(Double measures) {
		locChartMeasures.add(measures);
	}

	public List<Double> getLocChartMeasures() {
		return locChartMeasures;
	}

	public void setLocChartMeasures(List<Double> locChartMeasures) {
		this.locChartMeasures = locChartMeasures;
	}

	public int getCount1() {
		return count1;
	}

	public void setCount1(int count1) {
		this.count1 = count1;
	}

	public int getCount2() {
		return count2;
	}

	public void setCount2(int count2) {
		this.count2 = count2;
	}

	public int getCount3() {
		return count3;
	}

	public void setCount3(int count3) {
		this.count3 = count3;
	}

	public void setMar(List<Double> chartMeasures) {
		this.chartMeasures = chartMeasures;
	}

	public List<String> getChartLabel() {
		return chartLabel;
	}

	public void setChartLabel(List<String> chartLabel) {
		this.chartLabel = chartLabel;
	}

	public List<Double> getChartMeasures() {
		return chartMeasures;
	}

	public void setChartMeasures(List<Double> chartMeasures) {
		this.chartMeasures = chartMeasures;
	}

	public List<Double> getSecChartMeasures() {
		return secChartMeasures;
	}

	public void setSecChartMeasures(List<Double> secChartMeasures) {
		this.secChartMeasures = secChartMeasures;
	}

	public List<String> getSecChartLabel() {
		return secChartLabel;
	}

	public void setSecChartLabel(List<String> secChartLabel) {
		this.secChartLabel = secChartLabel;
	}

	public void addChartLabel(String label) {
		chartLabel.add(label);
	}

	public void addSecChartLabel(String label) {
		secChartLabel.add(label);
	}
	
	public void addMalChartLabel(String label) {
		malChartLabel.add(label);
	}

	public void addchartMesures(Double measures) {
		chartMeasures.add(measures);
	}

	public List<Double> getTonChartMeasures() {
		return tonChartMeasures;
	}

	public void setTonChartMeasures(List<Double> tonChartMeasures) {
		this.tonChartMeasures = tonChartMeasures;
	}

	public void addTonChartMeasure(Double measures) {
		tonChartMeasures.add(measures);
	}

	public void addSecChartMeasures(Double measures) {
		secChartMeasures.add(measures);
	}
	
	public void addMalChartMeasures(Double measures) {
		malChartMeasures.add(measures);
	}
	
	
	public List<Double> getThirdChartMeasures() {
		return thirdChartMeasures;
	}

	public void setThirdChartMeasures(List<Double> chartMeasures) {
		this.thirdChartMeasures = chartMeasures;
	}
	
	public void setThirdChartMeasures(Double measures) {
		thirdChartMeasures.add(measures);
	}
	
	public void ThirdChartMeasures(Double measures) {
		thirdChartMeasures.add(measures);
	}
	
	public void addThirdChartMeasures(Double measures) {
		thirdChartMeasures.add(measures);
	}

	public List<BunkerReportBean> getlFinalList() {
		return lFinalList;
	}

	public void setlFinalList(List<BunkerReportBean> lFinalList) {
		this.lFinalList = lFinalList;
	}

	public List<AdministratorBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<AdministratorBean> voyageList) {
		this.voyageList = voyageList;
	}

	public Double getInitVesselCapacity() {
		return initVesselCapacity;
	}

	public void setInitVesselCapacity(Double initVesselCapacity) {
		this.initVesselCapacity = initVesselCapacity;
	}

	public Double getInitVesselWeight() {
		return initVesselWeight;
	}

	public void setInitVesselWeight(Double initVesselWeight) {
		this.initVesselWeight = initVesselWeight;
	}

	public List<String> getMalChartLabel() {
		return malChartLabel;
	}

	public void setMalChartLabel(List<String> malChartLabel) {
		this.malChartLabel = malChartLabel;
	}

	public List<Double> getMalChartMeasures() {
		return malChartMeasures;
	}

	public void setMalChartMeasures(List<Double> malChartMeasures) {
		this.malChartMeasures = malChartMeasures;
	}
	
	public void addChartLabelDaily(String label) {
		chartLabelDaily.add(label);
	}

	
	public void addChartLabelWeekly(String label) {
		chartLabelWeekly.add(label);
	}

	
	public void addchartMeasuresDaily(Double measures) {
		chartMeasuresDaily.add(measures);
	}
	
	public void addsecChartMeasuresDaily(Double measures) {
		secChartMeasuresDaily.add(measures);
	}
	
	public void addthreeChartMeasuresDaily(Double measures) {
		threeChartMeasuresDaily.add(measures);
	}
	
	public void addfourChartMeasuresDaily(Double measures) {
		fourChartMeasuresDaily.add(measures);
	}
	
	public void addfiveChartMeasuresDaily(Double measures) {
		fiveChartMeasuresDaily.add(measures);
	}
	
	public void addsixChartMeasuresDaily(Double measures) {
		sixChartMeasuresDaily.add(measures);
	}
	
	public void addchartMeasuresWeekly(Double measures) {
		chartMeasuresWeekly.add(measures);
	}
	
	public void addsecChartMeasuresWeekly(Double measures) {
		secChartMeasuresWeekly.add(measures);
	}

	public String name;
	public double y;
	public String color;
	public double value;
 	private String custType;
 	private String extraValue;
 	private String drilldown;
 	



	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getY() {
		return y;
	}

	public void setY(double y) {
		this.y = y;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public double getValue() {
		return value;
	}

	public void setValue(double value) {
		this.value = value;
	}

	public String getCustType() {
		return custType;
	}

	public void setCustType(String custType) {
		this.custType = custType;
	}

	public String getExtraValue() {
		return extraValue;
	}

	public void setExtraValue(String extraValue) {
		this.extraValue = extraValue;
	}

	public String getDrilldown() {
		return drilldown;
	}

	public void setDrilldown(String drilldown) {
		this.drilldown = drilldown;
	}
 	
 	
	
}
