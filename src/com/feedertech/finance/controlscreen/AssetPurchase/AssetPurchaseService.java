package com.feedertech.finance.controlscreen.AssetPurchase;

import java.util.List;

import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceResultBean;

public interface AssetPurchaseService {

	List<AssetPurchaseBean> getAssetList();

	AssetPurchaseBean getAssetInfo(String sAssetNo);

	PurchaseInvoiceResultBean saveAssetPurchase(AssetPurchaseBean objAssetPurchaseBean);

	List<AssetPurchaseBean> getAssetPurchaseList();

}
