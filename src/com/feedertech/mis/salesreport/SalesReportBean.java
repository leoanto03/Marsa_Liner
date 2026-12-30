package com.feedertech.mis.salesreport;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class SalesReportBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private String id;
	private String text;
	private double noofmoves;
	private List<Object> linechartdata;
	private String port;
	private Integer typeID;
	private String month;
	private String voyage;
	private Double hire_cost;
	private Double actualTeus;
	private Double projectTeus;
	private Double actualWeight;
	private Double projectWeight;
	private String label;
	private double cost;
	private String series;
	private String vessel;
	private String year;
	private double noOfDays;
	private double offDays;
	private double charterHireCost;
	private double foCost;
	private double doCost;
	private double portAgencyCost;
	private double liabltyCost;
	private double awrpCost;
	private double ewriCost;
	private double krCost;
	private double lohCost;
	private double armedGuardCost;
	private double cevCost;
	private double percentsage;
	private String supplier;
	private Double avgspeed;
	private Double minspeed;
	private Double maxspeed;
	private String sector;
	private String customer;
	private String pol;
	private String pod;
	private double rate;
	private String fromDate;
	private String toDate;
	private double amount;
	private String bocData;

	private double totalteus;
	private double teusutili;

	private double totalweight;
	private double weightutili;
	private String direction;
	private String company;

	private String approval;
	private String unlock;

	private double approvalAmount;
	private double unlockAmount;
	private List<Object> data;

	private String user;
	private String account;

	private double teusRanking;
	private double teusTotal;
	private double incomeRanking;
	private double incomeTotal;
	private double outstandRanking;
	private double outstandTotal;
	private String month1;
	private String month2;

	private double avgValue;
	private double actualutili;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public double getNoofmoves() {
		return noofmoves;
	}

	public void setNoofmoves(double noofmoves) {
		this.noofmoves = noofmoves;
	}

	public List<Object> getLinechartdata() {
		return linechartdata;
	}

	public void setLinechartdata(List<Object> linechartdata) {
		this.linechartdata = linechartdata;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public Double getHire_cost() {
		return hire_cost;
	}

	public void setHire_cost(Double hire_cost) {
		this.hire_cost = hire_cost;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public double getCost() {
		return cost;
	}

	public void setCost(double cost) {
		this.cost = cost;
	}

	public String getSeries() {
		return series;
	}

	public void setSeries(String series) {
		this.series = series;
	}

	public List<Object> getData() {
		return data;
	}

	public void setData(List<Object> data) {
		this.data = data;
	}

	public Double getActualTeus() {
		return actualTeus;
	}

	public void setActualTeus(Double actualTeus) {
		this.actualTeus = actualTeus;
	}

	public Double getProjectTeus() {
		return projectTeus;
	}

	public void setProjectTeus(Double projectTeus) {
		this.projectTeus = projectTeus;
	}

	public Double getActualWeight() {
		return actualWeight;
	}

	public void setActualWeight(Double actualWeight) {
		this.actualWeight = actualWeight;
	}

	public Double getProjectWeight() {
		return projectWeight;
	}

	public void setProjectWeight(Double projectWeight) {
		this.projectWeight = projectWeight;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public double getNoOfDays() {
		return noOfDays;
	}

	public void setNoOfDays(double noOfDays) {
		this.noOfDays = noOfDays;
	}

	public double getOffDays() {
		return offDays;
	}

	public void setOffDays(double offDays) {
		this.offDays = offDays;
	}

	public double getCharterHireCost() {
		return charterHireCost;
	}

	public void setCharterHireCost(double charterHireCost) {
		this.charterHireCost = charterHireCost;
	}

	public double getFoCost() {
		return foCost;
	}

	public void setFoCost(double foCost) {
		this.foCost = foCost;
	}

	public double getDoCost() {
		return doCost;
	}

	public void setDoCost(double doCost) {
		this.doCost = doCost;
	}

	public double getPortAgencyCost() {
		return portAgencyCost;
	}

	public void setPortAgencyCost(double portAgencyCost) {
		this.portAgencyCost = portAgencyCost;
	}

	public double getLiabltyCost() {
		return liabltyCost;
	}

	public void setLiabltyCost(double liabltyCost) {
		this.liabltyCost = liabltyCost;
	}

	public double getAwrpCost() {
		return awrpCost;
	}

	public void setAwrpCost(double awrpCost) {
		this.awrpCost = awrpCost;
	}

	public double getEwriCost() {
		return ewriCost;
	}

	public void setEwriCost(double ewriCost) {
		this.ewriCost = ewriCost;
	}

	public double getKrCost() {
		return krCost;
	}

	public void setKrCost(double krCost) {
		this.krCost = krCost;
	}

	public double getLohCost() {
		return lohCost;
	}

	public void setLohCost(double lohCost) {
		this.lohCost = lohCost;
	}

	public double getArmedGuardCost() {
		return armedGuardCost;
	}

	public void setArmedGuardCost(double armedGuardCost) {
		this.armedGuardCost = armedGuardCost;
	}

	public double getCevCost() {
		return cevCost;
	}

	public void setCevCost(double cevCost) {
		this.cevCost = cevCost;
	}

	public double getPercentsage() {
		return percentsage;
	}

	public void setPercentsage(double percentsage) {
		this.percentsage = percentsage;
	}

	public String getSupplier() {
		return supplier;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public Double getAvgspeed() {
		return avgspeed;
	}

	public void setAvgspeed(Double avgspeed) {
		this.avgspeed = avgspeed;
	}

	public Double getMinspeed() {
		return minspeed;
	}

	public void setMinspeed(Double minspeed) {
		this.minspeed = minspeed;
	}

	public Double getMaxspeed() {
		return maxspeed;
	}

	public void setMaxspeed(Double maxspeed) {
		this.maxspeed = maxspeed;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public double getRate() {
		return rate;
	}

	public void setRate(double rate) {
		this.rate = rate;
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

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public double getTotalteus() {
		return totalteus;
	}

	public void setTotalteus(double totalteus) {
		this.totalteus = totalteus;
	}

	public double getTeusutili() {
		return teusutili;
	}

	public void setTeusutili(double teusutili) {
		this.teusutili = teusutili;
	}

	public double getTotalweight() {
		return totalweight;
	}

	public void setTotalweight(double totalweight) {
		this.totalweight = totalweight;
	}

	public double getWeightutili() {
		return weightutili;
	}

	public void setWeightutili(double weightutili) {
		this.weightutili = weightutili;
	}

	public String getDirection() {
		return direction;
	}

	public void setDirection(String direction) {
		this.direction = direction;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getApproval() {
		return approval;
	}

	public void setApproval(String approval) {
		this.approval = approval;
	}

	public String getUnlock() {
		return unlock;
	}

	public void setUnlock(String unlock) {
		this.unlock = unlock;
	}

	public double getApprovalAmount() {
		return approvalAmount;
	}

	public void setApprovalAmount(double approvalAmount) {
		this.approvalAmount = approvalAmount;
	}

	public double getUnlockAmount() {
		return unlockAmount;
	}

	public void setUnlockAmount(double unlockAmount) {
		this.unlockAmount = unlockAmount;
	}

	public String getAccount() {
		return account;
	}

	public void setAccount(String account) {
		this.account = account;
	}

	public double getTeusRanking() {
		return teusRanking;
	}

	public void setTeusRanking(double teusRanking) {
		this.teusRanking = teusRanking;
	}

	public double getTeusTotal() {
		return teusTotal;
	}

	public void setTeusTotal(double teusTotal) {
		this.teusTotal = teusTotal;
	}

	public double getIncomeRanking() {
		return incomeRanking;
	}

	public void setIncomeRanking(double incomeRanking) {
		this.incomeRanking = incomeRanking;
	}

	public double getIncomeTotal() {
		return incomeTotal;
	}

	public void setIncomeTotal(double incomeTotal) {
		this.incomeTotal = incomeTotal;
	}

	public double getOutstandRanking() {
		return outstandRanking;
	}

	public void setOutstandRanking(double outstandRanking) {
		this.outstandRanking = outstandRanking;
	}

	public double getOutstandTotal() {
		return outstandTotal;
	}

	public void setOutstandTotal(double outstandTotal) {
		this.outstandTotal = outstandTotal;
	}

	public String getMonth1() {
		return month1;
	}

	public void setMonth1(String month1) {
		this.month1 = month1;
	}

	public String getMonth2() {
		return month2;
	}

	public void setMonth2(String month2) {
		this.month2 = month2;
	}

	public double getAvgValue() {
		return avgValue;
	}

	public void setAvgValue(double avgValue) {
		this.avgValue = avgValue;
	}

	public double getActualutili() {
		return actualutili;
	}

	public void setActualutili(double actualutili) {
		this.actualutili = actualutili;
	}

	public String getBocData() {
		return bocData;
	}

	public void setBocData(String bocData) {
		this.bocData = bocData;
	}

	public Integer getTypeID() {
		return typeID;
	}

	public void setTypeID(Integer typeID) {
		this.typeID = typeID;
	}
	
	

}