package com.feedertech.commercial.bunkerRateSurvayor.manageSurveyor;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
@RequestMapping(value = "app/manageSurveyor")
public class manageSurveyorController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(manageSurveyorController.class);
	@Autowired
	manageSurveyorService objmanageSurveyorService;

	@RequestMapping("/getPortName")
	public @ResponseBody List<SelectivityBean> getPortNameList() throws CustomException {
		List<SelectivityBean> lPortNameList = new ArrayList<SelectivityBean>();
		try {
			lPortNameList = objmanageSurveyorService.getPortNameList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lPortNameList;
	}

	@RequestMapping("/getSurveyorName")
	public @ResponseBody List<SelectivityBean> getSurveyNameList() throws CustomException {
		List<SelectivityBean> lSurveyNameList = new ArrayList<SelectivityBean>();
		try {
			lSurveyNameList = objmanageSurveyorService.getSurveyorName();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return lSurveyNameList;
	}

	@RequestMapping("/list")
	public @ResponseBody manageSurveyorResultBean getManageSurveyorList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		manageSurveyorResultBean objmanageSurveyorResultBean = new manageSurveyorResultBean();

		if (offset < 5000) {
			try {
				objmanageSurveyorResultBean.setLmanageSurveyorBean(objmanageSurveyorService.getManageSurveyorList(limit, offset));
				objmanageSurveyorResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objmanageSurveyorResultBean;
	}

	// Delete
	@RequestMapping("/delete")
	public @ResponseBody boolean deleteSurveyorDetail(@RequestBody int manageId) throws Exception {
		boolean isDeleted = false;
		isDeleted = objmanageSurveyorService.deleteSurveyorDetail(manageId);
		return isDeleted;
	}

	// Edit
	@RequestMapping(value = "/edit")
	public @ResponseBody manageSurveyorBean editSurveyorDetails(@RequestBody int manageId) throws Exception {
		try {
			return objmanageSurveyorService.editSurveyorDetails(manageId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
	}

	// Update
	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateSurveyorDetail(@RequestBody manageSurveyorBean objmanageSurveyorBean) throws CustomException {
		boolean isSuccess = false;
		manageSurveyorResultBean objmanageSurveyorResultBean = new manageSurveyorResultBean();
		try {
			isSuccess = objmanageSurveyorService.updateSurveyorDetail(objmanageSurveyorBean);
			objmanageSurveyorResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isSuccess;
	}

	@RequestMapping("/getSupplierList")
	public @ResponseBody List<PurchaseInvoiceListBean> getSupplierList() throws CustomException {
		List<PurchaseInvoiceListBean> listVendormaster = new ArrayList<PurchaseInvoiceListBean>();
		try {
			listVendormaster = objmanageSurveyorService.getSupplierList();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return listVendormaster;
	}

	@RequestMapping("/getSurveyorDetails")
	public @ResponseBody manageSurveyorBean getSurveyorDetails(@RequestBody String surveyorCode) throws CustomException {
		manageSurveyorBean objBean = new manageSurveyorBean();
		try {
			objBean = objmanageSurveyorService.getSurveyorDetails(surveyorCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	// getSurveyorDetails

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addDepartment(@RequestBody manageSurveyorBean objmanageSurveyorBean) throws CustomException {
		boolean isSuccess = false;
		manageSurveyorResultBean objmanageSurveyorResultBean = new manageSurveyorResultBean();
		try {

			isSuccess = objmanageSurveyorService.insertManageSurveyor(objmanageSurveyorBean);
			System.out.println("Result" + isSuccess);
			objmanageSurveyorResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

}
