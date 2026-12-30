package com.feedertech.finance.asset.assetvaluation;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.controlscreen.Asset.AssetMasterBean;

public class AssetValuationResultBean extends BasicResultBean {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<AssetValuation> valuationList;
	private List<AssetValuationDetail> valuationDetail;
	private List<AssetValuation> itemList;
	private List<AssetMasterBean> lAssetTrack;
	private List<AssetValuationDetail> getvaluationList;
	private String filePath;
	
	
	
	

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	public List<AssetValuationDetail> getGetvaluationList() {
		return getvaluationList;
	}

	public void setGetvaluationList(List<AssetValuationDetail> getvaluationList) {
		this.getvaluationList = getvaluationList;
	}

	public List<AssetValuation> getValuationList() {
		return valuationList;
	}

	public void setValuationList(List<AssetValuation> valuationList) {
		this.valuationList = valuationList;
	}

	public List<AssetValuationDetail> getValuationDetail() {
		return valuationDetail;
	}

	public void setValuationDetail(List<AssetValuationDetail> valuationDetail) {
		this.valuationDetail = valuationDetail;
	}

	public List<AssetValuation> getItemList() {
		return itemList;
	}

	public void setItemList(List<AssetValuation> itemList) {
		this.itemList = itemList;
	}

	public List<AssetMasterBean> getlAssetTrack() {
		return lAssetTrack;
	}

	public void setlAssetTrack(List<AssetMasterBean> lAssetTrack) {
		this.lAssetTrack = lAssetTrack;
	}

}
