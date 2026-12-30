package com.feedertech.finance.controlscreen.AssetPurchase;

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
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.Asset.AssetMasterController;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceResultBean;

@Controller
@RequestMapping(value = "app/purchaseAsset")
public class AssetPurchaseController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(AssetMasterController.class);

	@Autowired
	private AssetPurchaseService objAssetPurchaseService;
	
	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/list")
	public @ResponseBody AssetPurchaseResultBean getAssetPurchaseList() throws CustomException {
		AssetPurchaseResultBean objAssetPurchaseResultBean = new AssetPurchaseResultBean();
		List<AssetPurchaseBean> lAssetPurchaseList = new ArrayList<AssetPurchaseBean>();

		try {
			lAssetPurchaseList = objAssetPurchaseService.getAssetPurchaseList();
			objAssetPurchaseResultBean.setlAssetList(lAssetPurchaseList);
			objAssetPurchaseResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0362", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return objAssetPurchaseResultBean;
	}

	@RequestMapping("/getUnInvoicedAssetList")
	public @ResponseBody AssetPurchaseResultBean getAssetList() throws CustomException {
		AssetPurchaseResultBean objAssetPurchaseResultBean = new AssetPurchaseResultBean();
		List<AssetPurchaseBean> lAssetList = new ArrayList<AssetPurchaseBean>();

		try {
			lAssetList = objAssetPurchaseService.getAssetList();
			objAssetPurchaseResultBean.setlAssetList(lAssetList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objAssetPurchaseResultBean;
	}

	@RequestMapping("/getAssetInfo")
	public @ResponseBody AssetPurchaseBean getAssetInfo(@RequestBody String sAssetNo) throws CustomException {
		AssetPurchaseBean objAssetPurchaseBean = new AssetPurchaseBean();

		try {
			objAssetPurchaseBean = objAssetPurchaseService.getAssetInfo(sAssetNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objAssetPurchaseBean;
	}

	@RequestMapping("/saveAssetPurchase")
	public @ResponseBody PurchaseInvoiceResultBean saveAssetPurchase(@RequestBody AssetPurchaseBean objAssetPurchaseBean) throws Exception {
		boolean isAdded = false;
		PurchaseInvoiceResultBean objResultBean = new PurchaseInvoiceResultBean();
		try {
			objResultBean = objAssetPurchaseService.saveAssetPurchase(objAssetPurchaseBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return objResultBean;
	}

}
