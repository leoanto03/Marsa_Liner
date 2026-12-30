package com.feedertech.finance.transaction.approvals.assetDepreciation;

import java.util.List;




public interface AssetDepreciationService {

	AssetDepreciationResultBean getListValue();

	AssetDepreciationResultBean createJvForAssetDepreciation(AssetDepreciationResultBean assetDepreciationResultBean);

	void assetDepreciation();
	
	void excellexport(List<AssetDepreciationBean> list,String filepath, String fileNme);

}
