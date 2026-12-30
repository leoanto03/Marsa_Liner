package com.feedertech.finance.controlscreen.AssetPurchase;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceResultBean;

@Service
public class AssetPurchaseServiceImpl implements AssetPurchaseService {

	@Autowired
	AssetPurchaseDao objAssetPurchaseDao;

	@Override
	public List<AssetPurchaseBean> getAssetList() {
		return objAssetPurchaseDao.getAssetList();
	}

	@Override
	public AssetPurchaseBean getAssetInfo(String sAssetNo) {
		return objAssetPurchaseDao.getAssetInfo(sAssetNo);
	}

	@Override
	public PurchaseInvoiceResultBean saveAssetPurchase(AssetPurchaseBean objAssetPurchaseBean) {
		return objAssetPurchaseDao.saveAssetPurchase(objAssetPurchaseBean);
	}

	@Override
	public List<AssetPurchaseBean> getAssetPurchaseList() {
		return objAssetPurchaseDao.getAssetPurchaseList();
	}

}
