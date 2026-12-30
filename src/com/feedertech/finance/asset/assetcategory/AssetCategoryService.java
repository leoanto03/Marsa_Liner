package com.feedertech.finance.asset.assetcategory;

import java.util.List;

public interface AssetCategoryService {

	List<AssetCategoryBean> getAssetCategoryList();

	boolean saveAssetCategory(AssetCategoryBean objAssetCategoryBean)throws Exception;

	public AssetCategoryBean getAssetCategoryEditList(int assetCategoryId) throws Exception;
	
	public List<AssetCatDepreciationApprBean> getDepreciationList(int assetCategoryId) throws Exception;
	
	public boolean deleteDepreciation(int depreciationMethodsId) throws Exception;
	
	public boolean updateAssetCategory(AssetCategoryBean objAssetCategoryBean) throws Exception;
	
	public boolean deleteAssetCategory(int assetCategoryId) throws Exception;
}
