package com.feedertech.finance.transaction.approvals.assetDepreciation;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class AssetDepreciationResultBean extends BasicResultBean {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<AssetDepreciationBean> lAssetDepreciationList ;
	
	private String approvalDate;
	
	private String filename;


	public List<AssetDepreciationBean> getlAssetDepreciationList() {
		return lAssetDepreciationList;
	}

	public void setlAssetDepreciationList(List<AssetDepreciationBean> lAssetDepreciationList) {
		this.lAssetDepreciationList = lAssetDepreciationList;
	}

	public String getApprovalDate() {
		return approvalDate;
	}

	public void setApprovalDate(String approvalDate) {
		this.approvalDate = approvalDate;
	}

	public String getFilename() {
		return filename;
	}

	public void setFilename(String filename) {
		this.filename = filename;
	}
	
	

}
