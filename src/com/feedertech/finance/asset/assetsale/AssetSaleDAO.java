package com.feedertech.finance.asset.assetsale;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface AssetSaleDAO {

	public List<SelectivityBean> getCompanyList();

	public List<SelectivityBean> getAssetList();

	public double getAssetCurrentValue(String sAssetCode);

	public boolean saveAssetSale(AssetSaleBean objAssetSaleBean) throws CustomException;

	public List<AssetSaleBean> getAssetSaleList();

	public boolean saveAssetScrap(AssetSaleBean objAssetSaleBean);

	public List<AssetSaleBean> getAssetScrapList();
	
}
