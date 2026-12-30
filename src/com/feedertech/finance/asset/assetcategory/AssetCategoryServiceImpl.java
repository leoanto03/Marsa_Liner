package com.feedertech.finance.asset.assetcategory;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AssetCategoryServiceImpl implements AssetCategoryService {
	@Autowired
	AssetCategoryDao objAssetCategoryDao;

	@Override
	public List<AssetCategoryBean> getAssetCategoryList() {
		return objAssetCategoryDao.getAssetCategoryList();
	}

	@Override
	public boolean saveAssetCategory(AssetCategoryBean objAssetCategoryBean)throws Exception {
		return objAssetCategoryDao.saveAssetCategory(objAssetCategoryBean);
	}

	@Override
	public AssetCategoryBean getAssetCategoryEditList(int assetCategoryId) throws Exception {
		// TODO Auto-generated method stub
		return objAssetCategoryDao.getAssetCategoryEditList(assetCategoryId);
	}

	@Override
	public List<AssetCatDepreciationApprBean> getDepreciationList(int assetCategoryId) throws Exception {
		// TODO Auto-generated method stub
		return objAssetCategoryDao.getDepreciationList(assetCategoryId);
	}

	@Override
	public boolean deleteDepreciation(int depreciationMethodsId) throws Exception {
	
		return objAssetCategoryDao.deleteDepreciation(depreciationMethodsId);
	}

	@Override
	public boolean updateAssetCategory(AssetCategoryBean objAssetCategoryBean) throws Exception {
		// TODO Auto-generated method stub
		return objAssetCategoryDao.updateAssetCategory(objAssetCategoryBean);
	}

	@Override
	public boolean deleteAssetCategory(int assetCategoryId) throws Exception {
		// TODO Auto-generated method stub
		return objAssetCategoryDao.deleteAssetCategory(assetCategoryId);
	}
	
	
	
	
	
}
