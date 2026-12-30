package com.feedertech.finance.asset.assetcategory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/assetCategory")
public class AssetCategoryController {

	@Autowired
	private AssetCategoryService objAssetCategoryService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/list")
	public @ResponseBody AssetCategoryResultBean getAssetCategoryList() throws CustomException, InterruptedException {
		AssetCategoryResultBean objAssetCategoryResultBean = new AssetCategoryResultBean();
		try {
			objAssetCategoryResultBean.setlAssetCategoryList(objAssetCategoryService.getAssetCategoryList());
			objAssetCategoryResultBean.setSuccess(true);
		} catch (Exception e) {
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3402", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return objAssetCategoryResultBean;
	}

	@RequestMapping("/save")
	public @ResponseBody AssetCategoryResultBean saveAssetCategory(@RequestBody AssetCategoryBean objAssetCategoryBean) {
		AssetCategoryResultBean objAssetCategoryResultBean = new AssetCategoryResultBean();
		boolean isSuccess=false;
		try {
			isSuccess=objAssetCategoryService.saveAssetCategory(objAssetCategoryBean);
			objAssetCategoryResultBean.setSuccess(true);

		} catch (Exception e) {
		}
		return objAssetCategoryResultBean;
	}
	
	@RequestMapping("/getAssetCategoryEditList")
	public @ResponseBody AssetCategoryBean getAssetCategoryEditList(@RequestParam("assetCategoryId") int assetCategoryId) throws Exception {
		AssetCategoryBean objAssetCategoryBean = new AssetCategoryBean();
		objAssetCategoryBean = objAssetCategoryService.getAssetCategoryEditList(assetCategoryId);
		return objAssetCategoryBean;
	}
	
	@RequestMapping("/depreciationlist")
	public @ResponseBody AssetCategoryResultBean getDepreciationList(@RequestParam("assetCategoryId") int assetCategoryId) throws Exception {
		AssetCategoryResultBean depreciationObj = new AssetCategoryResultBean();
		try {
			depreciationObj.setDepreciationList(objAssetCategoryService.getDepreciationList(assetCategoryId));
			depreciationObj.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return depreciationObj;

	}
	
	@RequestMapping("/deleteDepreciation")
	public @ResponseBody boolean deleteDepreciation(@RequestBody int depreciationMethodsId) throws Exception {
		boolean isDeleted = false;
		isDeleted = objAssetCategoryService.deleteDepreciation(depreciationMethodsId);
		return isDeleted;
	}
	
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody boolean updateAssetCategory(@RequestBody AssetCategoryBean objAssetCategoryBean) throws CustomException {
		boolean isSuccess = false;
		AssetCategoryResultBean objAssetCategoryResultBean = new AssetCategoryResultBean();
		try {

			isSuccess = objAssetCategoryService.updateAssetCategory(objAssetCategoryBean);
			objAssetCategoryResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			

			throw new CustomException();
		}

		return isSuccess;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteAssetCategory(@RequestBody int assetCategoryId) throws Exception {
		boolean isDeleted = false;
		isDeleted = objAssetCategoryService.deleteAssetCategory(assetCategoryId);
		return isDeleted;
	}
}
