package com.feedertech.finance.transaction.approvals.assetDepreciation;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value="app/assetDepreciation")

public class AssetDepreciationController {
	@Autowired
	private AssetDepreciationService objAssetDepreciationService;
	
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value="/list")
	public @ ResponseBody AssetDepreciationResultBean getListValue(){
		AssetDepreciationResultBean objAssetDepreciationResultBean =new AssetDepreciationResultBean();
		try{
			objAssetDepreciationResultBean= objAssetDepreciationService.getListValue();
		}catch(Exception e){
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0408", "", "LIST");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objAssetDepreciationResultBean;
		
	}
	
	@RequestMapping(value="/createJvForAssetDepreciation")
	public @ ResponseBody AssetDepreciationResultBean createJvForAssetDepreciation(@RequestBody AssetDepreciationResultBean assetDepreciationResultBean){
		AssetDepreciationResultBean objAssetDepreciationResultBean =new AssetDepreciationResultBean();
		try{
			objAssetDepreciationResultBean= objAssetDepreciationService.createJvForAssetDepreciation(assetDepreciationResultBean);
		}catch(Exception e){
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0408", "", "APPROVE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objAssetDepreciationResultBean;
		
	}
	
	@Scheduled(cron="${CORN_EXP_ASSET_DEPRECIATION}")
	public void assetDepreciation() throws Exception {
		System.out.println("Asset Schedular Running...");
		objAssetDepreciationService.assetDepreciation();
	
	}

	@RequestMapping(value = "/generateExcel")
	public @ResponseBody AssetDepreciationResultBean exportExcel(@RequestBody AssetDepreciationResultBean bean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		AssetDepreciationResultBean objAssetDepreciationResultBean =new AssetDepreciationResultBean();
		try {
			objAssetDepreciationService.excellexport(bean.getlAssetDepreciationList(),ConfigurationProps.exportFilesPath, bean.getFilename());
			objAssetDepreciationResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0408", "", "EXPORT");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objAssetDepreciationResultBean;
	}
	
	


}

