package com.feedertech.finance.controlscreen.Asset;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/assetmaster")
public class AssetMasterController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(AssetMasterController.class);

	@Autowired
	private AssetMasterService assetMasterService;

	@Autowired
	AuditLogDAO auditLogDao;

	@RequestMapping("/getAssetCategory")
	public @ResponseBody AssetMasterResultBean getAssetCategory() throws CustomException {
		AssetMasterResultBean objAssetMasterResultBean = new AssetMasterResultBean();
		List<AssetMasterBean> lCategoryList = new ArrayList<AssetMasterBean>();

		try {
			lCategoryList = assetMasterService.getAssetCategory();
			objAssetMasterResultBean.setlAssetMasterBean(lCategoryList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objAssetMasterResultBean;
	}

	@RequestMapping("/getAssetList")
	public @ResponseBody AssetMasterResultBean getAssetList() throws CustomException {
		AssetMasterResultBean objAssetMasterResultBean = new AssetMasterResultBean();
		List<AssetMasterBean> lAssetList = new ArrayList<AssetMasterBean>();

		try {
			lAssetList = assetMasterService.getAssetMasterList();
			objAssetMasterResultBean.setlAssetMasterBean(lAssetList);
			objAssetMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objAssetMasterResultBean;
	}

	@RequestMapping("/getAssetNo")
	public @ResponseBody AssetMasterResultBean getAssetNo() throws CustomException {
		AssetMasterResultBean objAssetMasterResultBean = new AssetMasterResultBean();
		String sAssetNo = "";
		try {
			sAssetNo = assetMasterService.getAssetNo();
			objAssetMasterResultBean.setAssetNo(sAssetNo);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objAssetMasterResultBean;
	}

	@RequestMapping("/saveAssetMaster")
	public @ResponseBody boolean saveAsset(@RequestBody AssetMasterBean objAssetMasterBean) throws Exception {
		boolean isAdded = false;
		try {
			isAdded = assetMasterService.saveAsset(objAssetMasterBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return isAdded;
	}
	
	@RequestMapping("/UpdateAssetMaster")
	public @ResponseBody boolean UpdateAsset(@RequestBody AssetMasterBean objAssetMasterBean) throws Exception {
		boolean isAdded = false;
		try {
			isAdded = assetMasterService.UpdateAsset(objAssetMasterBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return isAdded;
	}
	
	@RequestMapping("/editAssetMaster")
	public @ResponseBody AssetMasterBean editAsset(@RequestBody String assetno) throws Exception {
		AssetMasterBean bean = new AssetMasterBean();
		try {
			bean = assetMasterService.editAsset( assetno);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bean;
	}
	
	
	
	@RequestMapping("/list")
	public @ResponseBody AssetMasterResultBean getInvoiceList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {

		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();

		AssetMasterResultBean invoiceResultBean = new AssetMasterResultBean();
		invoiceResultBean.setAssetNoList(assetMasterService.getAssetNoList());
		invoiceResultBean.setAssetNameList(assetMasterService.getAssetNameList());
		invoiceResultBean.setSupplierList(assetMasterService.getSupplierList());
		invoiceResultBean.setPurchaseFromList(assetMasterService.getPurchaseFromList());
		invoiceResultBean.setPurchaseToList(assetMasterService.getPurchaseToList());
		invoiceResultBean.setCompanyList(assetMasterService.getCompanyList());
		invoiceResultBean.setSuccess(true);
		
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3403", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		
		
		
		return invoiceResultBean;
	}
	
	@RequestMapping(value = "/searchAssetDtl", method = RequestMethod.POST)
	public @ResponseBody AssetMasterResultBean searchInvoiceDtl(@RequestBody AssetMasterBean assetMasterBean) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		assetMasterBean.setUserId(userId);
		AssetMasterResultBean assetMasterResultBean = new AssetMasterResultBean();
		assetMasterResultBean.setlAssetMasterBean(assetMasterService.searchAssetDtl(assetMasterBean));
		assetMasterResultBean.setSuccess(true);
		
		try {
			Object beanLog = new Object();
			auditLogDao.auditLogForInsertList(new Object(), "F3403", "", "Search");
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		
		return assetMasterResultBean;
	}
	
	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public @ResponseBody boolean exportTBExcel(@RequestBody AssetMasterBean trialBalanceBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {
			isSuccess = assetMasterService.exportExcel(ConfigurationProps.exportFilesPath, trialBalanceBean);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3403", "", "EXPORT EXCEL");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return isSuccess;
	}
}
