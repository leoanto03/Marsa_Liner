package com.feedertech.finance.asset.assetscrapping;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class AssetScrappingResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<AssetScrappingBean> lAssetScrappingBean;

	public List<AssetScrappingBean> getlAssetScrappingBean() {
		return lAssetScrappingBean;
	}

	public void setlAssetScrappingBean(List<AssetScrappingBean> lAssetScrappingBean) {
		this.lAssetScrappingBean = lAssetScrappingBean;
	}

}
