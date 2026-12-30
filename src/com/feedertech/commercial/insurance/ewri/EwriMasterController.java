package com.feedertech.commercial.insurance.ewri;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.commercial.insurance.InsuranceMasterReportBean;
import com.feedertech.common.util.CommonUtil;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/ewrimaster")
public class EwriMasterController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(EwriMasterController.class);

	@Autowired
	EwriMasterService insuranceMasterService;

	/** Insurance Owned/Charted **/
	@RequestMapping("/list")
	public @ResponseBody EwriMasterResultBean getInsuranceMasterList() throws CustomException {
		EwriMasterResultBean insuranceMasterResultBean = new EwriMasterResultBean();
		try {
			insuranceMasterResultBean.setEWApprovalList(insuranceMasterService.getInsuranceMasterList());
			insuranceMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return insuranceMasterResultBean;
	}

//	@RequestMapping("/getinsurancemaster/{vesselCode}")
//	public @ResponseBody EwriMasterResultBean getInsuranceMasterById(@PathVariable("vesselCode") String vesselCode) throws CustomException {
//		EwriMasterResultBean insuranceMasterResultBean = new EwriMasterResultBean();
//		try {
//			insuranceMasterResultBean.setEWApprovalList(insuranceMasterService.getInsuranceMaster(vesselCode));
//			insuranceMasterResultBean.setSuccess(true);
//		} catch (Exception e) {
//			//LOGGER.error("Error", e);
//			throw new CustomException();
//		}
//		return insuranceMasterResultBean;
//	}

	@RequestMapping(value = "/getFromToDate", method = RequestMethod.POST)
	public @ResponseBody EwriMasterResultBean getFromToDate(@RequestParam String voyageCode)
			throws CustomException {
		try{
			return insuranceMasterService.getFromToDate(voyageCode);
		}catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}
	
	@RequestMapping(value = "/saveinsurancemaster", method = RequestMethod.POST)
	public @ResponseBody EwriMasterResultBean saveInsuranceTypeHM(@RequestBody EwriMasterBean objInsuranceMasterBean)
			throws CustomException {
		try{
			return insuranceMasterService.saveInsuranceMaster(objInsuranceMasterBean);
		}catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}

	@RequestMapping(value = "/checkOverlap", method = RequestMethod.POST)
	public @ResponseBody EwriMasterResultBean checkOverlap(@RequestBody EwriMasterBean objInsuranceMasterBean)
			throws CustomException {
		try{
			return insuranceMasterService.checkOverlap(objInsuranceMasterBean);
		}catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}
	
	@RequestMapping(value = "/deleteinsurancemaster/{insuranceMasterId}")
	public @ResponseBody boolean deleteInsuranceMaster(@PathVariable Long insuranceMasterId) throws CustomException {
		boolean isSuccess = false;
		try {
			isSuccess = insuranceMasterService.deleteInsuranceMaster(insuranceMasterId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return true;
	}

	@RequestMapping("/getdropdownvaluesot")
	public @ResponseBody EwriMasterResultBean getDropDownValuesOt() throws CustomException {
		EwriMasterResultBean insuranceMasterResultBean = new EwriMasterResultBean();
		try {
			insuranceMasterResultBean.setlBrokerBean(insuranceMasterService.getBrokerList());
			insuranceMasterResultBean.setlInsurerBean(insuranceMasterService.getInsurerList());
			insuranceMasterResultBean.setlAllocationType(CommonUtil.getThirdPartyAllocationTypeList());

			insuranceMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return insuranceMasterResultBean;
	}

	
	
	@RequestMapping(value = "/search", method = RequestMethod.POST)
	public @ResponseBody EwriMasterResultBean search(@RequestBody InsuranceMasterReportBean insuranceMasterReportBean,
			HttpServletRequest request) throws Exception {
		EwriMasterResultBean insuranceMasterResultBean = new EwriMasterResultBean();
		try {
			insuranceMasterResultBean = insuranceMasterService.getInsuranceTypesList(insuranceMasterReportBean);
			insuranceMasterResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return insuranceMasterResultBean;
	}
	
	@RequestMapping(value = "/addInsurerOrBroker")
	public @ResponseBody EwriMasterResultBean addInsurerOrBroker(@RequestParam("code") String code,@RequestParam("type") String type) throws CustomException {
		boolean isSuccess = false;
		EwriMasterResultBean objResultBean = new EwriMasterResultBean();
		isSuccess = insuranceMasterService.addInsurerOrBroker(code,type);
		objResultBean.setlBrokerBean(insuranceMasterService.getBrokerList());
		objResultBean.setlInsurerBean(insuranceMasterService.getInsurerList());
		if (isSuccess){
			objResultBean.setSuccess(true);
		}
		else{
			objResultBean.setSuccess(false);
		}
		return objResultBean;
	}

	@RequestMapping("/edit")
	public @ResponseBody EwriMasterResultBean edit(@RequestParam("ewTypeId") String ewTypeId) throws Exception {
		EwriMasterResultBean rsBean = new EwriMasterResultBean();
		try{
			rsBean = insuranceMasterService.edit(ewTypeId);
		}catch(Exception e){
			e.printStackTrace();
		}
		return rsBean;
	}
}
