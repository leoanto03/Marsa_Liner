package com.feedertech.finance.asset.assetcategory;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

@SuppressWarnings("serial")
public class AssetCategoryResultBean extends BasicResultBean {

	private List<AssetCategoryBean> lAssetCategoryList;
	
	private List<AssetCatDepreciationApprBean> depreciationList;
	
	

	public List<AssetCatDepreciationApprBean> getDepreciationList() {
		return depreciationList;
	}

	public void setDepreciationList(List<AssetCatDepreciationApprBean> depreciationList) {
		this.depreciationList = depreciationList;
	}

	public List<AssetCategoryBean> getlAssetCategoryList() {
		return lAssetCategoryList;
	}

	public void setlAssetCategoryList(List<AssetCategoryBean> lAssetCategoryList) {
		this.lAssetCategoryList = lAssetCategoryList;
	}

}
