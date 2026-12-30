package com.feedertech.finance.transaction.approvals.assetDepreciation;

import java.util.List;
import java.util.Map;


public interface AssetDepreciationDao {

	AssetDepreciationResultBean getListValue();

	AssetDepreciationResultBean createJvForAssetDepreciation(AssetDepreciationResultBean assetDepreciationResultBean);

	void assetDepreciation();

	List<Map<String, Object>> generateExcelExport();

}
