package com.feedertech.finance.asset.assetvaluation;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.finance.controlscreen.Asset.AssetMasterBean;

public class AssetValuation {

	private int assetValId;
	private int itemId;
	private String valType;
	private String comMethod;
	private int currPurValue;
	private String startDate;
	private String nextDate;
	private String createdBy;
	private String modifiedBy;
	private String depAppre;
	private String computationMethod;
	private String id;
	private String text;
	private int itemCategoryId;
	private int currValue;
	private int afterValuation;
	private int aggFactor;
	private String itemCategoryName;
	private int noa;
	private int assetTrackConfirm;
	private String endDate;
	private String assetName;
	private boolean select;
	
	
	
	

	public boolean getSelect() {
		return select;
	}

	public void setSelect(boolean select) {
		this.select = select;
	}

	public String getAssetName() {
		return assetName;
	}

	public void setAssetName(String assetName) {
		this.assetName = assetName;
	}

	public int getCurrValue() {
		return currValue;
	}

	public void setCurrValue(int currValue) {
		this.currValue = currValue;
	}

	public int getAfterValuation() {
		return afterValuation;
	}

	public void setAfterValuation(int afterValuation) {
		this.afterValuation = afterValuation;
	}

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

	private List<AssetValuationDetail> assetValuation = new ArrayList<AssetValuationDetail>();
	private List<AssetMasterBean> assetTrackDetails = new ArrayList<AssetMasterBean>();

	public List<AssetValuationDetail> getAssetValuation() {
		return assetValuation;
	}

	public void setAssetValuation(List<AssetValuationDetail> assetValuation) {
		this.assetValuation = assetValuation;
	}

	public List<AssetMasterBean> getAssetTrackDetails() {
		return assetTrackDetails;
	}

	public void setAssetTrackDetails(List<AssetMasterBean> assetTrackDetails) {
		this.assetTrackDetails = assetTrackDetails;
	}

	public int getAssetValId() {
		return assetValId;
	}

	public void setAssetValId(int assetValId) {
		this.assetValId = assetValId;
	}

	public int getItemId() {
		return itemId;
	}

	public void setItemId(int itemId) {
		this.itemId = itemId;
	}

	public String getValType() {
		return valType;
	}

	public void setValType(String valType) {
		this.valType = valType;
	}

	public String getStartDate() {
		return startDate;
	}

	public void setStartDate(String startDate) {
		this.startDate = startDate;
	}

	public String getNextDate() {
		return nextDate;
	}

	public void setNextDate(String nextDate) {
		this.nextDate = nextDate;
	}

	public String getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}

	public String getModifiedBy() {
		return modifiedBy;
	}

	public void setModifiedBy(String modifiedBy) {
		this.modifiedBy = modifiedBy;
	}

	public String getDepAppre() {
		return depAppre;
	}

	public void setDepAppre(String depAppre) {
		this.depAppre = depAppre;
	}

	public String getComputationMethod() {
		return computationMethod;
	}

	public void setComputationMethod(String computationMethod) {
		this.computationMethod = computationMethod;
	}

	public int getCurrPurValue() {
		return currPurValue;
	}

	public void setCurrPurValue(int currPurValue) {
		this.currPurValue = currPurValue;
	}

	public String getComMethod() {
		return comMethod;
	}

	public void setComMethod(String comMethod) {
		this.comMethod = comMethod;
	}

	public int getItemCategoryId() {
		return itemCategoryId;
	}

	public void setItemCategoryId(int itemCategoryId) {
		this.itemCategoryId = itemCategoryId;
	}

	public int getAggFactor() {
		return aggFactor;
	}

	public void setAggFactor(int aggFactor) {
		this.aggFactor = aggFactor;
	}

	public String getItemCategoryName() {
		return itemCategoryName;
	}

	public void setItemCategoryName(String itemCategoryName) {
		this.itemCategoryName = itemCategoryName;
	}

	public int getNoa() {
		return noa;
	}

	public void setNoa(int noa) {
		this.noa = noa;
	}

	public int getAssetTrackConfirm() {
		return assetTrackConfirm;
	}

	public void setAssetTrackConfirm(int assetTrackConfirm) {
		this.assetTrackConfirm = assetTrackConfirm;
	}

	public String getEndDate() {
		return endDate;
	}

	public void setEndDate(String endDate) {
		this.endDate = endDate;
	}

}
