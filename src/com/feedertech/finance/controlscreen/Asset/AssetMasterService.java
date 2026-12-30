package com.feedertech.finance.controlscreen.Asset;

import java.util.List;

public interface AssetMasterService {

	public List<AssetMasterBean> getAssetCategory();

	public String getAssetNo();

	public boolean saveAsset(AssetMasterBean objAssetMasterBean);
	
	public boolean UpdateAsset(AssetMasterBean objAssetMasterBean);
	
	//public boolean editAsset(String assetno);
	
	public List<AssetMasterBean> getAssetMasterList();

	public AssetMasterBean editAsset(String assetno);
	

//	public List<AssetMasterBean> getAssetNoList() throws Exception;

	public List<AssetMasterBean> getAssetNameList() throws Exception;

	
	public List<AssetMasterBean> getSupplierList() throws Exception;

	public List<AssetMasterBean> getPurchaseFromList() throws Exception;

	public List<AssetMasterBean> getPurchaseToList() throws Exception;

	public List<AssetMasterBean> getCompanyList() throws Exception;

	public List<AssetMasterBean> getAssetNoList();
	
	public List<AssetMasterBean> searchAssetDtl(AssetMasterBean assetMasterBean) throws Exception;

	public boolean exportExcel(String sFilePath, AssetMasterBean trialBalanceBean) throws Exception;

	
}
