package com.feedertech.finance.asset.assetvaluation;

public class AssetValuationDetail {

	private int assetValDetId;
	private int assetValId;
	private int currValue;
	private double deggressiveFactor;
	private double aggressiveFactor;
	private int noa;
	private String valType;
	private int comMethod;

	private String endDate;
	private int depreId;
	private int method;
	private int perLength;

	private String depAppre;

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

	public int getDepreId() {
		return depreId;
	}

	public void setDepreId(int depreId) {
		this.depreId = depreId;
	}

	public int getMethod() {
		return method;
	}

	public void setMethod(int method) {
		this.method = method;
	}

	public int getPerLength() {
		return perLength;
	}

	public void setPerLength(int perLength) {
		this.perLength = perLength;
	}

	public int getNoa() {
		return noa;
	}

	public void setNoa(int noa) {
		this.noa = noa;
	}

	public String getValType() {
		return valType;
	}

	public void setValType(String valType) {
		this.valType = valType;
	}

	public int getComMethod() {
		return comMethod;
	}

	public void setComMethod(int comMethod) {
		this.comMethod = comMethod;
	}

	private int amtaggr;
	private int amtdep;
	private int afterValuation;

	public int getAssetValDetId() {
		return assetValDetId;
	}

	public void setAssetValDetId(int assetValDetId) {
		this.assetValDetId = assetValDetId;
	}

	public int getAssetValId() {
		return assetValId;
	}

	public void setAssetValId(int assetValId) {
		this.assetValId = assetValId;
	}

	public int getCurrValue() {
		return currValue;
	}

	public void setCurrValue(int currValue) {
		this.currValue = currValue;
	}

	public int getAmtaggr() {
		return amtaggr;
	}

	public void setAmtaggr(int amtaggr) {
		this.amtaggr = amtaggr;
	}

	public int getAmtdep() {
		return amtdep;
	}

	public void setAmtdep(int amtdep) {
		this.amtdep = amtdep;
	}

	public int getAfterValuation() {
		return afterValuation;
	}

	public void setAfterValuation(int afterValuation) {
		this.afterValuation = afterValuation;
	}

	public double getDeggressiveFactor() {
		return deggressiveFactor;
	}

	public void setDeggressiveFactor(double deggressiveFactor) {
		this.deggressiveFactor = deggressiveFactor;
	}

	public double getAggressiveFactor() {
		return aggressiveFactor;
	}

	public void setAggressiveFactor(double aggressiveFactor) {
		this.aggressiveFactor = aggressiveFactor;
	}

	public String getDepAppre() {
		return depAppre;
	}

	public void setDepAppre(String depAppre) {
		this.depAppre = depAppre;
	}

}
