package com.feedertech.finance.controlscreen.Asset;

import java.util.List;

public interface AssetMasterDAO {

	public List<AssetMasterBean> getAssetCategory();

	public String getAssetNo();

	public boolean saveAsset(AssetMasterBean objAssetMasterBean);
	public boolean UpdateAsset(AssetMasterBean objAssetMasterBean);

	public List<AssetMasterBean> getAssetMasterList();

	AssetMasterBean editAsset(String assetno);
	
	
	public List<AssetMasterBean> getAssetNoList() ;

	public List<AssetMasterBean> getAssetNameList() throws Exception;

	
	public List<AssetMasterBean> getSupplierList() throws Exception;

	public List<AssetMasterBean> getPurchaseFromList() throws Exception;

	public List<AssetMasterBean> getPurchaseToList() throws Exception;

	public List<AssetMasterBean> getCompanyList() throws Exception;
	
	public List<AssetMasterBean> searchAssetDtl(AssetMasterBean assetMasterBean) throws Exception;

}
