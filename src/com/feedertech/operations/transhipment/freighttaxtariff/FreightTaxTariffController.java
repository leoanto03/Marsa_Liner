package com.feedertech.operations.transhipment.freighttaxtariff;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;



@Controller
@RequestMapping(value = "app/freightTaxTariff")
public class FreightTaxTariffController {
	
	@Autowired
	private FreightTaxTariffService FreightTaxTariffService;
	
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addRateControl(@RequestBody FreightTaxTariffBean objFreightTaxTariffBean) throws CustomException {
		boolean isSuccess = false;
		FreightTaxTariffResultBean objFreightTaxTariffResultBean = new FreightTaxTariffResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			objFreightTaxTariffBean.setUserId(userId);
			isSuccess = FreightTaxTariffService.addFreightTax(objFreightTaxTariffBean);
			System.out.println("Result" + isSuccess);
			objFreightTaxTariffResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}
	
	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public @ResponseBody FreightTaxTariffResultBean getlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {

		FreightTaxTariffResultBean objFreightTaxTariffResultBean = new FreightTaxTariffResultBean();
		try {
			objFreightTaxTariffResultBean.setlRateControlBean(FreightTaxTariffService.getList(limit, offset));
			objFreightTaxTariffResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objFreightTaxTariffResultBean;
	}
	
	@RequestMapping("/getEditList")
	public @ResponseBody FreightTaxTariffBean getRateControlEditList(@RequestParam("rateControlCode") String rateControlCode) throws Exception {
		FreightTaxTariffBean objControlBean = new FreightTaxTariffBean();
		objControlBean = FreightTaxTariffService.getRateControlEditList(rateControlCode);
		return objControlBean;
	}
	
	
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody boolean updateRateControl(@RequestBody FreightTaxTariffBean objFreightTaxTariffBean) throws CustomException {
		boolean isSuccess = false;
		FreightTaxTariffResultBean objFreightTaxTariffResultBean = new FreightTaxTariffResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			objFreightTaxTariffBean.setUserId(userId);
			
			isSuccess = FreightTaxTariffService.updateRateControl(objFreightTaxTariffBean);
			objFreightTaxTariffResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean delete(@RequestBody String rCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = FreightTaxTariffService.deleteTax(rCode);
		return isDeleted;
	}
	
	@RequestMapping(value = "/CheckAgfDateRange", method = RequestMethod.POST)
	public @ResponseBody boolean CheckAgfDateRange(@RequestBody FreightTaxTariffBean objFreightTaxTariffBean) throws CustomException {
		boolean isSuccess = false;
		FreightTaxTariffResultBean objFreightTaxTariffResultBean = new FreightTaxTariffResultBean();
		try {

			isSuccess = FreightTaxTariffService.CheckAgfDateRange(objFreightTaxTariffBean);
			objFreightTaxTariffResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			throw new CustomException();
		}

		return isSuccess;
	}
	

}
