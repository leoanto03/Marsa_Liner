package com.feedertech.finance.asset.assetvaluation;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import jxl.write.WritableWorkbook;

import org.jxls.common.Context;
import org.jxls.template.SimpleExporter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.Asset.AssetMasterBean;
import com.feedertech.master.user.UserDetail;

@RestController
@RequestMapping(value = "asset/valuation")
public class AssetValuationController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(AssetValuationController.class);

	@Autowired
	private IAssetValuationService assetValuationService;

	@Autowired
	private CommonUtilityService commonUtilityService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	
	@Value("${export.files.absolutePath}")
	private String localPath;

	@Value("${file.upload.serverPath}")
	private String server;

	@RequestMapping(value = "/save")
	public @ResponseBody AssetValuationResultBean saveValuation(@RequestBody AssetValuation assetValuation) throws Exception {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		UserDetail user = (UserDetail) auth.getPrincipal();
		assetValuation.setCreatedBy(user.getUserId());
		assetValuation.setModifiedBy(user.getUserId());
		AssetValuationResultBean valuationResultBean = new AssetValuationResultBean();
		try {
			valuationResultBean = assetValuationService.insertAssetValuation(assetValuation);
			valuationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return valuationResultBean;
	}

	@RequestMapping(value = "/update")
	public @ResponseBody AssetValuationResultBean updateValuation(@RequestBody AssetValuation assetValuation) throws Exception {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		UserDetail user = (UserDetail) auth.getPrincipal();
		assetValuation.setCreatedBy(user.getUserId());
		assetValuation.setModifiedBy(user.getUserId());
		AssetValuationResultBean valuationResultBean = new AssetValuationResultBean();
		try {
			valuationResultBean = assetValuationService.updateAssetValuation(assetValuation);
			valuationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return valuationResultBean;
	}

	@RequestMapping(value = "/getValuationList")
	public @ResponseBody AssetValuationResultBean getValuationList() throws Exception {
		AssetValuationResultBean assetValuationResultBean = new AssetValuationResultBean();
		try {
			assetValuationResultBean = assetValuationService.getAssetValuationList();
			assetValuationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3417", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		
		return assetValuationResultBean;
	}

	@RequestMapping("/depreappreDetails")
	public @ResponseBody AssetValuationResultBean getAssetTrackListDetails(@RequestParam("itemCategoryId") int maintenanceId, @RequestParam("depAppre") String depAppre) throws CustomException {
		AssetValuationResultBean objAssetValuationResultBean = new AssetValuationResultBean();

		try {

			List<AssetValuationDetail> allist = assetValuationService.getListDepreAppreList(maintenanceId, depAppre);

			if (allist.size() > 0) {
				objAssetValuationResultBean.setValuationDetail(allist);
				objAssetValuationResultBean.setSuccess(true);
			} else {
				objAssetValuationResultBean.setSuccess(false);
				objAssetValuationResultBean.setErrors("No Records To found");
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objAssetValuationResultBean;
	}

	@RequestMapping(value = "/getcategoryList")
	public AssetValuationResultBean getcategoryList() {
		AssetValuationResultBean assetValuationResultBean = new AssetValuationResultBean();
		try {
			assetValuationResultBean = assetValuationService.getCategoryList();
			assetValuationResultBean.setSuccess(true);
		} catch (CustomException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return assetValuationResultBean;
	}

	@RequestMapping("/assetTrackDetails")
	public @ResponseBody AssetValuationResultBean getAssetTrackListDetail(@RequestParam("itemId") int itemId) throws CustomException {
		AssetValuationResultBean objAssetValuationResultBean = new AssetValuationResultBean();

		try {

			List<AssetMasterBean> allist = assetValuationService.getListAssetTrackList(itemId);
			if (allist.size() > 0) {
				objAssetValuationResultBean.setSuccess(true);
				objAssetValuationResultBean.setlAssetTrack(allist);
			} else {
				objAssetValuationResultBean.setSuccess(false);
				objAssetValuationResultBean.setErrors("No Track Records found for this Item");
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objAssetValuationResultBean;
	}

	@RequestMapping("/getDropDownList")
	public @ResponseBody AssetValuationResultBean getItemListWithCategoryForAsset(@RequestParam("itemCategoryId") int maintenanceId) throws CustomException {
		AssetValuationResultBean assetValuationResultBean = new AssetValuationResultBean();

		try {

			assetValuationResultBean = assetValuationService.getDropDownList(maintenanceId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return assetValuationResultBean;
	}

	@RequestMapping(value = "/getAssetValuationDataOnEdit")
	public @ResponseBody AssetValuation getAssetValDataOnEdit(@RequestParam("assetValId") String assetValId) throws Exception {
		AssetValuation objAssetValuation = new AssetValuation();
		try {
			objAssetValuation = assetValuationService.getAssetValDataOnEdit(Integer.parseInt(assetValId));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objAssetValuation;
	}

	@RequestMapping(value = "/delete")
	public @ResponseBody AssetValuationResultBean deleteValuation(@RequestBody Integer assetValId) throws Exception {
		AssetValuationResultBean objAssetValuationResultBean = new AssetValuationResultBean();
		try {
			objAssetValuationResultBean = assetValuationService.deleteAssetValuation(assetValId);
			objAssetValuationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objAssetValuationResultBean;
	}

	@RequestMapping("/getvaluationList")
	public @ResponseBody AssetValuationResultBean getvaluationList(@RequestParam("assetCategoryId") int assetCategoryId) throws Exception {
		AssetValuationResultBean depreciationObj = new AssetValuationResultBean();
		try {
			depreciationObj.setGetvaluationList(assetValuationService.getvaluationList(assetCategoryId));
			depreciationObj.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return depreciationObj;

	}
	
	@RequestMapping(value = "/getAssetList")
	public @ResponseBody AssetValuationResultBean getAssetList() throws Exception {
		AssetValuationResultBean assetValuationResultBean = new AssetValuationResultBean();
		try {
			assetValuationResultBean = assetValuationService.getAssetList();
			assetValuationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return assetValuationResultBean;
	}
	
	@RequestMapping("/getexportexcel")
	public @ResponseBody AssetValuationResultBean exportExcel() throws Exception {
		AssetValuationResultBean resultBean = new AssetValuationResultBean();
		List<AssetValuation> listbean = new ArrayList<AssetValuation>();
		resultBean.setValuationList(assetValuationService.assetexport());
		
		Date date = new Date();
		listbean = resultBean.getValuationList();
		if (listbean.size() > 0) {
			String fName = "/assetvaluation_report.xls";
			String fileName = localPath + fName;

			WritableWorkbook workbook = jxl.Workbook.createWorkbook(new File(fileName));
			workbook.createSheet("Sheet1", 0);
			workbook.write();
			workbook.close();

			try (OutputStream os = new FileOutputStream(fileName)) {
				List<String> headers = Arrays.asList("Asset", "Valuation Type","Current Valuation","After Valuation","Start Date","End Date");

				Context context = new Context();
				context.putVar("showreport", listbean);
				SimpleExporter exporter = new SimpleExporter();
				exporter.gridExport(headers, listbean, "assetName,valType,currValue,afterValuation,startDate,endDate", os);
				resultBean.setFilePath(server + fName);
				resultBean.setSuccess(true);

			} catch (Exception e) {
				resultBean.setSuccess(false);
			}

		}
		return resultBean;
	}
	
	@RequestMapping(value = "/saveasset")
	public @ResponseBody AssetValuationResultBean saveValuation(@RequestBody List<AssetValuation> assetValuation) throws Exception {		
		
		AssetValuationResultBean valuationResultBean = new AssetValuationResultBean();
		try {
			valuationResultBean = assetValuationService.saveAssetValuation(assetValuation);
			valuationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return valuationResultBean;
	}
}
