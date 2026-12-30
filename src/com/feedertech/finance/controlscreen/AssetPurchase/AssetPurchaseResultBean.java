package com.feedertech.finance.controlscreen.AssetPurchase;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class AssetPurchaseResultBean extends BasicResultBean {

	private List<AssetPurchaseBean> lAssetList;

	public List<AssetPurchaseBean> getlAssetList() {
		return lAssetList;
	}

	public void setlAssetList(List<AssetPurchaseBean> lAssetList) {
		this.lAssetList = lAssetList;
	}

}
