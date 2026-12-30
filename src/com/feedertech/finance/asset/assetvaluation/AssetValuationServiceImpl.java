package com.feedertech.finance.asset.assetvaluation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.Asset.AssetMasterBean;

@Service
public class AssetValuationServiceImpl implements IAssetValuationService {

	@Autowired
	IAssetValuationDAO assetValuationDAO;

	@Override
	public AssetValuationResultBean insertAssetValuation(AssetValuation assetValuation) throws CustomException {
		return assetValuationDAO.insertAssetValuation(assetValuation);
	}

	@Override
	public AssetValuationResultBean updateAssetValuation(AssetValuation assetValuation) throws CustomException {
		return assetValuationDAO.updateAssetValuation(assetValuation);
	}

	@Override
	public AssetValuationResultBean getAssetValuationList() throws CustomException {
		return assetValuationDAO.getAssetValuationList();
	}

	@Override
	public List<AssetValuationDetail> getListDepreAppreList(int maintenanceId, String deAppre) {
		// TODO Auto-generated method stub
		return assetValuationDAO.getListDepreAppreList(maintenanceId, deAppre);
	}

	@Override
	public AssetValuationResultBean getCategoryList() throws CustomException {
		return assetValuationDAO.getCategoryList();
	}

	@Override
	public AssetValuationResultBean getDropDownList(int maintenanceId) {
		// TODO Auto-generated method stub
		return assetValuationDAO.getDropDownList(maintenanceId);
	}

	@Override
	public AssetValuation getAssetValDataOnEdit(Integer assetValId) {
		return assetValuationDAO.getAssetValDataOnEdit(assetValId);
	}

	@Override
	public AssetValuationResultBean deleteAssetValuation(Integer assetValId) throws CustomException {
		return assetValuationDAO.deleteAssetValuation(assetValId);
	}

	@Override
	public List<AssetMasterBean> getListAssetTrackList(int itemId) {
		
		return assetValuationDAO.getListAssetTrackList(itemId);
	}

	@Override
	public List<AssetValuationDetail> getvaluationList(int assetCategoryId) throws Exception {
		
		return assetValuationDAO.getvaluationList(assetCategoryId);
	}

	@Override
	public AssetValuationResultBean getAssetList() throws CustomException {
		
		return assetValuationDAO.getAssetList();
	}

	@Override
	public List<AssetValuation> assetexport() throws CustomException {
		
		return assetValuationDAO.assetexport();
	}

	@Override
	public AssetValuationResultBean saveAssetValuation(List<AssetValuation> assetValuation) throws CustomException {
		// TODO Auto-generated method stub
		return assetValuationDAO.saveAssetValuation(assetValuation);
	}
	
	
	
	
	
	
	
	

}
