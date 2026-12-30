package com.feedertech.commercial.bunkerLab.bunkerManageVendor;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;

@Controller
@RequestMapping(value = "app/bunkerManageVendor")
public class bunkerManageVendorController {

	
	@Autowired
	bunkerManageVendorService manageVendorService;
	
	@RequestMapping("/getPortName")
	public @ResponseBody List<SelectivityBean> getPortNameList() throws CustomException {
		List<SelectivityBean> lPortNameList = new ArrayList<>();
		try {
			lPortNameList = manageVendorService.getPortNameList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPortNameList;
	}
	
	@RequestMapping("/getSurveyorName")
	public @ResponseBody List<SelectivityBean> getSurveyNameList() throws CustomException {
		List<SelectivityBean> lSurveyNameList = new ArrayList<>();
		try {
			lSurveyNameList = manageVendorService.getSurveyorName();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurveyNameList;
	}
	
	@RequestMapping("/list")
	public @ResponseBody bunkerManageVendorResultBean getManageVendorList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		bunkerManageVendorResultBean objmanageVendorResultBean = new bunkerManageVendorResultBean();

		if (offset < 5000) {
			try {
				objmanageVendorResultBean.setLbunkerManageVendorBean(manageVendorService.getManageVendorList(limit, offset));
				objmanageVendorResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objmanageVendorResultBean;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody  boolean deleteVendorDetail(@RequestBody int bmId) throws Exception {
		boolean isDeleted = false;
		isDeleted = manageVendorService.deleteVendorDetail(bmId);
		return isDeleted;
	}
	
	@RequestMapping(value = "/edit")
	public @ResponseBody bunkerManageVendorBean editVendorDetails(@RequestBody int bmId) throws Exception {
		try {
			return manageVendorService.editVendorDetails(bmId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}
	
	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateVendorDetail(@RequestBody bunkerManageVendorBean objmanageVendorBean) throws CustomException {
		boolean isSuccess = false;
		bunkerManageVendorResultBean objmanageVendorResultBean = new bunkerManageVendorResultBean();
		try {
			isSuccess = manageVendorService.updateVendorDetail(objmanageVendorBean);
			objmanageVendorResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isSuccess;
	}
	
	@RequestMapping("/getSupplierList")
	public @ResponseBody List<PurchaseInvoiceListBean> getSupplierList() throws CustomException {
		List<PurchaseInvoiceListBean> listVendormaster = new ArrayList<>();
		try {
			listVendormaster = manageVendorService.getSupplierList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return listVendormaster;
	}
	
	@RequestMapping("/getSurveyorDetails")
	public @ResponseBody  bunkerManageVendorBean getSurveyorDetails(@RequestBody String surveyorCode) throws CustomException {
		bunkerManageVendorBean objBean = new bunkerManageVendorBean();
		try {
			objBean = manageVendorService.getSurveyorDetails(surveyorCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addDepartment(@RequestBody bunkerManageVendorBean objmanageVendorBean) throws CustomException {
		boolean isSuccess = false;
		bunkerManageVendorResultBean objmanageVendorResultBean = new bunkerManageVendorResultBean();
		try {

			isSuccess = manageVendorService.insertManageVendor(objmanageVendorBean);
			System.out.println("Result" + isSuccess);
			objmanageVendorResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}
	
}
