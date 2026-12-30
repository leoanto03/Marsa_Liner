package com.feedertech.commercial.bunkerRateEnquiry;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "bunkerEnquiry")
public class BunkerEnquiryController {

	private static Logger LOGGER = LoggerFactory.getLogger(BunkerEnquiryController.class);

	@Autowired
	BunkerEnquiryService objBunkerEnquiryService;

	@RequestMapping(value = "/list")
	public @ResponseBody BunkerEnquiryResultBean getBunkerEnquiryList() throws CustomException {

		BunkerEnquiryResultBean objBunkerEnquiryResultBean = null;

		try {
			objBunkerEnquiryResultBean = new BunkerEnquiryResultBean();
			objBunkerEnquiryResultBean.setlBunkerEnquiry(objBunkerEnquiryService.getBunkerEnquiryList());
			objBunkerEnquiryResultBean.setSuccess(true);
		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return objBunkerEnquiryResultBean;

	}

	@RequestMapping(value = "/getSupplierName")
	public @ResponseBody BunkerEnquiryResultBean getSupplierName() throws CustomException {
		BunkerEnquiryResultBean objBunkerEnquiryResultBean = null;
		try {
			objBunkerEnquiryResultBean = new BunkerEnquiryResultBean();
			objBunkerEnquiryResultBean.setSupplierName(objBunkerEnquiryService.getSupplierName());
			objBunkerEnquiryResultBean.setSuccess(true);

		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return objBunkerEnquiryResultBean;

	}

	@RequestMapping(value = "/getBunkerList")
	public @ResponseBody BunkerEnquiryResultBean getBunkerRequest() throws CustomException {
		BunkerEnquiryResultBean objBunkerEnquiryResultBean = null;
		try {
			objBunkerEnquiryResultBean = new BunkerEnquiryResultBean();
			objBunkerEnquiryResultBean.setBunkerRequest(objBunkerEnquiryService.getBunkerRequest());
			objBunkerEnquiryResultBean.setSuccess(true);
		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return objBunkerEnquiryResultBean;

	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody BunkerEnquiryResultBean addBunkerEnquiry(@RequestBody BunkerEnquiry objBunkerEnquiry) throws CustomException {
		BunkerEnquiryResultBean objBunkerEnquiryResultBean = null;

		boolean isSuccess = false;
		try {
			objBunkerEnquiryResultBean = new BunkerEnquiryResultBean();
			isSuccess = objBunkerEnquiryService.addBunkerEnquiry(objBunkerEnquiry);
			objBunkerEnquiryResultBean.setSuccess(isSuccess);
		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return objBunkerEnquiryResultBean;

	}

	@RequestMapping(value = "/onChangeSuppName", method = RequestMethod.GET)
	public @ResponseBody BunkerEnquiry onChangeSupplier(@RequestParam("supplierName") String supplierName) throws CustomException {
		BunkerEnquiry onChangeSupplier = null;
		try {
			onChangeSupplier = new BunkerEnquiry();
			onChangeSupplier = objBunkerEnquiryService.onChangeSupplier(supplierName);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return onChangeSupplier;
	}

	@RequestMapping(value = "/getBunkerReqDetails", method = RequestMethod.GET)
	public @ResponseBody BunkerEnquiryResultBean getBunkerReqDetails(@RequestParam("bunkerRequestNo") String bunkerRequestNo) throws CustomException {
		BunkerEnquiryResultBean objBunkerEnquiry = null;
		try {
			objBunkerEnquiry = new BunkerEnquiryResultBean();
			objBunkerEnquiry.setlBunkerEnquiry(objBunkerEnquiryService.getBunkerReqDetails(bunkerRequestNo));
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBunkerEnquiry;
	}

	@RequestMapping(value = "/delete")
	public @ResponseBody BunkerEnquiryResultBean deleteQuotation(@RequestParam String QuotationId) throws CustomException {
		BunkerEnquiryResultBean objBunkerEnquiryResultBean = null;
		BunkerEnquiry objBunkerEnquiry = null;

		try {
			objBunkerEnquiryResultBean = new BunkerEnquiryResultBean();
			objBunkerEnquiry = new BunkerEnquiry();
			objBunkerEnquiry = objBunkerEnquiryService.delete(QuotationId);
			objBunkerEnquiryResultBean.setSuccess(true);
		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return objBunkerEnquiryResultBean;

	}

	@RequestMapping("/edit")
	public @ResponseBody BunkerEnquiry editQuotation(@RequestParam("quotationId") String quotationId) throws CustomException {
		BunkerEnquiry objBunkerEnquiry = new BunkerEnquiry();

		objBunkerEnquiry = objBunkerEnquiryService.edit(quotationId);

		return objBunkerEnquiry;
	}

	@RequestMapping("/email")
	public BunkerEnquiryResultBean email(@RequestBody BunkerEnquiry objBunkerEnquiry) throws Exception {
		BunkerEnquiryResultBean obj = new BunkerEnquiryResultBean();
		obj = objBunkerEnquiryService.email(objBunkerEnquiry);
		return obj;

	}

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody BunkerEnquiryResultBean updateBunkerEnquiry(@RequestBody BunkerEnquiry objBunkerEnquiry) throws CustomException {
		BunkerEnquiryResultBean objBunkerEnquiryResultBean = null;

		boolean isSuccess = false;
		try {
			objBunkerEnquiryResultBean = new BunkerEnquiryResultBean();
			isSuccess = objBunkerEnquiryService.updateBunkerEnquiry(objBunkerEnquiry);
			objBunkerEnquiryResultBean.setSuccess(isSuccess);
		} catch (Exception e) {

			//LOGGER.error("Error", e);
			throw new CustomException();

		}

		return objBunkerEnquiryResultBean;

	}

	@RequestMapping(value = "/uploadfile")
	public @ResponseBody BunkerEnquiryResultBean uploadFile(HttpServletRequest request, HttpServletResponse response, MultipartFile file)
			throws CustomException {
		BunkerEnquiryResultBean bunkerRateResultfile = new BunkerEnquiryResultBean();
		try {
			if (!file.isEmpty()) {
				bunkerRateResultfile = objBunkerEnquiryService.uploadBunkerFile(file, ConfigurationProps.exportFilesPath);
			}
			bunkerRateResultfile.setSuccess(true);
			// patientResultBean.setSuccess(true);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return bunkerRateResultfile;
	}

	@RequestMapping(value = "/getBunkerRequestDetails")
	public @ResponseBody BunkerEnquiryResultBean getBunkerRequestDetails() throws CustomException {
		BunkerEnquiryResultBean objBunkerEnquiry = null;
		try {
			objBunkerEnquiry = new BunkerEnquiryResultBean();
			objBunkerEnquiry.setBunkerRequest(objBunkerEnquiryService.getBunkerRequestDetails());
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBunkerEnquiry;
	}

	@RequestMapping("/mail")
	public @ResponseBody BunkerEnquiryResultBean mail(@RequestBody String QuotationId) throws Exception {
		BunkerEnquiryResultBean obj = new BunkerEnquiryResultBean();
		System.out.println("********** harsha" + QuotationId);
		obj = objBunkerEnquiryService.mail(QuotationId);
		return obj;

	}

}
