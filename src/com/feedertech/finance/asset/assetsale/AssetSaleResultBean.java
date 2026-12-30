package com.feedertech.finance.asset.assetsale;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class AssetSaleResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private List<SelectivityBean> lCompanyList;
	private List<SelectivityBean> lAssetList;
	private List<AssetSaleBean> lAssetSaleList;
	private List<AssetSaleBean> lAssetScrapList;
	
	public List<SelectivityBean> getlCompanyList() {
		return lCompanyList;
	}

	public void setlCompanyList(List<SelectivityBean> lCompanyList) {
		this.lCompanyList = lCompanyList;
	}

	public List<SelectivityBean> getlAssetList() {
		return lAssetList;
	}

	public void setlAssetList(List<SelectivityBean> lAssetList) {
		this.lAssetList = lAssetList;
	}

	public List<AssetSaleBean> getlAssetSaleList() {
		return lAssetSaleList;
	}

	public void setlAssetSaleList(List<AssetSaleBean> lAssetSaleList) {
		this.lAssetSaleList = lAssetSaleList;
	}

	public List<AssetSaleBean> getlAssetScrapList() {
		return lAssetScrapList;
	}

	public void setlAssetScrapList(List<AssetSaleBean> lAssetScrapList) {
		this.lAssetScrapList = lAssetScrapList;
	}

	
	

	
}
