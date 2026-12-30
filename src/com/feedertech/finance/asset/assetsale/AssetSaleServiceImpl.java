package com.feedertech.finance.asset.assetsale;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Service
public class AssetSaleServiceImpl implements AssetSaleService {
	@Autowired
	AssetSaleDAO assetSaleDAO;

	@Override
	public List<SelectivityBean> getCompanyList() {
		return assetSaleDAO.getCompanyList();
	}

	@Override
	public List<SelectivityBean> getAssetList() {
		return assetSaleDAO.getAssetList();
	}

	@Override
	public double getAssetCurrentValue(String sAssetCode) {
		return assetSaleDAO.getAssetCurrentValue(sAssetCode);
	}

	@Transactional
	@Override
	public boolean saveAssetSale(AssetSaleBean objAssetSaleBean)throws CustomException {
		return assetSaleDAO.saveAssetSale(objAssetSaleBean);
	}

	@Override
	public List<AssetSaleBean> getAssetSaleList() {
		return assetSaleDAO.getAssetSaleList();
	}

	@Override
	public boolean saveAssetScrap(AssetSaleBean objAssetSaleBean) {
		return assetSaleDAO.saveAssetScrap(objAssetSaleBean);
	}

	@Override
	public List<AssetSaleBean> getAssetScrapList() {
		return assetSaleDAO.getAssetScrapList();
	}


}
