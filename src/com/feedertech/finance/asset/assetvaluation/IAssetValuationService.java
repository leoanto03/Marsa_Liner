package com.feedertech.finance.asset.assetvaluation;

import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.Asset.AssetMasterBean;

public interface IAssetValuationService {

	public AssetValuationResultBean insertAssetValuation(AssetValuation assetValuation) throws CustomException;

	public AssetValuationResultBean updateAssetValuation(AssetValuation assetValuation) throws CustomException;

	public AssetValuationResultBean getAssetValuationList() throws CustomException;

	public List<AssetValuationDetail> getListDepreAppreList(int maintenanceId, String deAppre);

	public AssetValuationResultBean getCategoryList() throws CustomException;

	public AssetValuationResultBean getDropDownList(int maintenanceId);

	public AssetValuation getAssetValDataOnEdit(Integer assetValId);

	public AssetValuationResultBean deleteAssetValuation(Integer assetValId) throws CustomException;

	public List<AssetMasterBean> getListAssetTrackList(int itemId);
	
	public List<AssetValuationDetail> getvaluationList(int assetCategoryId) throws Exception;
	
	public AssetValuationResultBean getAssetList() throws CustomException;
	
	public List<AssetValuation> assetexport() throws CustomException;
	
	public AssetValuationResultBean saveAssetValuation(List<AssetValuation> assetValuation) throws CustomException;

}
