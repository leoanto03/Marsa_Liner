package com.feedertech.finance.controlscreen.Asset;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class AssetMasterResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<AssetMasterBean> assetNoList;

	private List<AssetMasterBean> assetNameList;

	private List<AssetMasterBean> supplierList;
	
	private List<AssetMasterBean> companyList;

	private List<AssetMasterBean> purchaseFromList;
	
	private List<AssetMasterBean> purchaseToList;

	private List<AssetMasterBean> listassetBean;

	
	
	
	

	public List<AssetMasterBean> getListassetBean() {
		return listassetBean;
	}

	public void setListassetBean(List<AssetMasterBean> listassetBean) {
		this.listassetBean = listassetBean;
	}

	public List<AssetMasterBean> getAssetNoList() {
		return assetNoList;
	}

	public void setAssetNoList(List<AssetMasterBean> assetNoList) {
		this.assetNoList = assetNoList;
	}

	public List<AssetMasterBean> getAssetNameList() {
		return assetNameList;
	}

	public void setAssetNameList(List<AssetMasterBean> assetNameList) {
		this.assetNameList = assetNameList;
	}

	public List<AssetMasterBean> getSupplierList() {
		return supplierList;
	}

	public void setSupplierList(List<AssetMasterBean> supplierList) {
		this.supplierList = supplierList;
	}

	public List<AssetMasterBean> getCompanyList() {
		return companyList;
	}

	public void setCompanyList(List<AssetMasterBean> companyList) {
		this.companyList = companyList;
	}

	public List<AssetMasterBean> getPurchaseFromList() {
		return purchaseFromList;
	}

	public void setPurchaseFromList(List<AssetMasterBean> purchaseFromList) {
		this.purchaseFromList = purchaseFromList;
	}

	public List<AssetMasterBean> getPurchaseToList() {
		return purchaseToList;
	}

	public void setPurchaseToList(List<AssetMasterBean> purchaseToList) {
		this.purchaseToList = purchaseToList;
	}

	private List<AssetMasterBean> lAssetMasterBean;
	private String assetNo;

	public List<AssetMasterBean> getlAssetMasterBean() {
		return lAssetMasterBean;
	}

	public void setlAssetMasterBean(List<AssetMasterBean> lAssetMasterBean) {
		this.lAssetMasterBean = lAssetMasterBean;
	}

	public String getAssetNo() {
		return assetNo;
	}

	public void setAssetNo(String assetNo) {
		this.assetNo = assetNo;
	}

}
