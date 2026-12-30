package com.feedertech.finance.asset.assetcategory;

import java.util.List;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "ASSET_CATEGORY", formCode = "F3402")
public class AssetCategoryBean {

	private String assetCategoryCode;
	private String assetCategoryName;
	private List<AssetCatDepreciationApprBean> depreciationDetailList;
	private int categoryTypeId;
	private int assetCategoryId;	
	private int itemCategoryId;
	private List<AssetCategoryBean> isDeletedIds;
	private List<AssetCategoryBean> isDeletedDepreciationIds;
	private int depreciationMethodsId;
	
	
	
	
	
	
	
	
	public int getDepreciationMethodsId() {
		return depreciationMethodsId;
	}

	public void setDepreciationMethodsId(int depreciationMethodsId) {
		this.depreciationMethodsId = depreciationMethodsId;
	}

	public List<AssetCategoryBean> getIsDeletedIds() {
		return isDeletedIds;
	}

	public void setIsDeletedIds(List<AssetCategoryBean> isDeletedIds) {
		this.isDeletedIds = isDeletedIds;
	}

	public List<AssetCategoryBean> getIsDeletedDepreciationIds() {
		return isDeletedDepreciationIds;
	}

	public void setIsDeletedDepreciationIds(List<AssetCategoryBean> isDeletedDepreciationIds) {
		this.isDeletedDepreciationIds = isDeletedDepreciationIds;
	}

	public int getItemCategoryId() {
		return itemCategoryId;
	}

	public void setItemCategoryId(int itemCategoryId) {
		this.itemCategoryId = itemCategoryId;
	}

	public int getAssetCategoryId() {
		return assetCategoryId;
	}

	public void setAssetCategoryId(int assetCategoryId) {
		this.assetCategoryId = assetCategoryId;
	}

	public int getCategoryTypeId() {
		return categoryTypeId;
	}

	public void setCategoryTypeId(int categoryTypeId) {
		this.categoryTypeId = categoryTypeId;
	}

	public List<AssetCatDepreciationApprBean> getDepreciationDetailList() {
		return depreciationDetailList;
	}

	public void setDepreciationDetailList(List<AssetCatDepreciationApprBean> depreciationDetailList) {
		this.depreciationDetailList = depreciationDetailList;
	}

	@AuditLoggable(fieldName = "CATEGORY_CODE", displayName = "assetCategoryCode")
	public String getAssetCategoryCode() {
		return assetCategoryCode;
	}

	public void setAssetCategoryCode(String assetCategoryCode) {
		this.assetCategoryCode = assetCategoryCode;
	}
	@AuditLoggable(fieldName = "CATEGORY_NAME", displayName = "assetCategoryName")
	public String getAssetCategoryName() {
		return assetCategoryName;
	}

	public void setAssetCategoryName(String assetCategoryName) {
		this.assetCategoryName = assetCategoryName;
	}

}
