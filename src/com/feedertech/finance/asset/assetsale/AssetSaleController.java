package com.feedertech.finance.asset.assetsale;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/finance/assetsale")
public class AssetSaleController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(AssetSaleController.class);

	@Autowired
	private AssetSaleService assetSaleService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	
	@RequestMapping("/getCompany")
	public @ResponseBody AssetSaleResultBean getCompany() throws CustomException {
		AssetSaleResultBean assetSaleResultBean = new AssetSaleResultBean();
		List<SelectivityBean> lCompanyList = new ArrayList<SelectivityBean>();

		try {

			lCompanyList = assetSaleService.getCompanyList();
			assetSaleResultBean.setlCompanyList(lCompanyList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return assetSaleResultBean;
	}
	
	
	@RequestMapping("/getAssetSaleList")
	public @ResponseBody AssetSaleResultBean getAssetSaleList() throws CustomException {
		AssetSaleResultBean assetSaleResultBean = new AssetSaleResultBean();
		List<AssetSaleBean> lAssetSaleList = new ArrayList<AssetSaleBean>();

		try {
			lAssetSaleList = assetSaleService.getAssetSaleList();
			assetSaleResultBean.setlAssetSaleList(lAssetSaleList);
			assetSaleResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3425", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return assetSaleResultBean;
	}
	
	@RequestMapping("/getAssetScrapList")
	public @ResponseBody AssetSaleResultBean getAssetScrapList() throws CustomException {
		AssetSaleResultBean assetSaleResultBean = new AssetSaleResultBean();
		List<AssetSaleBean> lAssetScrapList = new ArrayList<AssetSaleBean>();

		try {
			lAssetScrapList = assetSaleService.getAssetScrapList();
			assetSaleResultBean.setlAssetScrapList(lAssetScrapList);
			assetSaleResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0363", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return assetSaleResultBean;
	}
	
	@RequestMapping("/getAssetList")
	public @ResponseBody AssetSaleResultBean getAssetList() throws CustomException {
		AssetSaleResultBean assetSaleResultBean = new AssetSaleResultBean();
		List<SelectivityBean> lAssetList = new ArrayList<SelectivityBean>();

		try {
			lAssetList = assetSaleService.getAssetList();
			assetSaleResultBean.setlAssetList(lAssetList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return assetSaleResultBean;
	}
	
	
	@RequestMapping("/getAssetCurrentValue")
	public @ResponseBody AssetSaleBean getAssetCurrentValue(@RequestBody String sAssetCode) throws CustomException {
		AssetSaleBean objAssetSaleBean = new AssetSaleBean();
		double dCurrentAssetValue=0.0;

		try {
			dCurrentAssetValue = assetSaleService.getAssetCurrentValue(sAssetCode);
			objAssetSaleBean.setCurrentValue(dCurrentAssetValue);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objAssetSaleBean;
	}
	
	@RequestMapping("/saveAssetSale")
	public @ResponseBody AssetSaleResultBean saveAssetSale(@RequestBody AssetSaleBean objAssetSaleBean) throws CustomException {
		AssetSaleResultBean objAssetSaleResultBean = new AssetSaleResultBean();
		boolean isSuccess=false;
		
		try {
			isSuccess = assetSaleService.saveAssetSale(objAssetSaleBean);
			objAssetSaleResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objAssetSaleResultBean;
	}
	
	@RequestMapping("/saveAssetScrap")
	public @ResponseBody AssetSaleResultBean saveAssetScrap(@RequestBody AssetSaleBean objAssetSaleBean) throws CustomException {
		AssetSaleResultBean objAssetSaleResultBean = new AssetSaleResultBean();
		boolean isSuccess=false;
		
		try {
			isSuccess = assetSaleService.saveAssetScrap(objAssetSaleBean);
			objAssetSaleResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objAssetSaleResultBean;
	}
	
}
