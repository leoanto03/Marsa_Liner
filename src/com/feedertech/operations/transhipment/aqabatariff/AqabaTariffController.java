package com.feedertech.operations.transhipment.aqabatariff;

import java.util.ArrayList;
import java.util.List;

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
@RequestMapping(value = "app/aqabaTariff")
public class AqabaTariffController {
	
	@Autowired
	private AqabaTariffService AqabaTariffService;
	
	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean add(@RequestBody AqabaTariffBean objAqabaTariffBean) throws CustomException {
		boolean isSuccess = false;
		AqabaTariffResultBean objAqabaTariffResultBean = new AqabaTariffResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			objAqabaTariffBean.setUserId(userId);
			isSuccess = AqabaTariffService.add(objAqabaTariffBean);
			System.out.println("Result" + isSuccess);
			objAqabaTariffResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}
	
	@RequestMapping("/getEditList")
	public @ResponseBody AqabaTariffBean getTaxEditList(@RequestParam("rateControlCode") String rateControlCode) throws Exception {
		AqabaTariffBean objControlBean = new AqabaTariffBean();
		objControlBean = AqabaTariffService.getTaxEditList(rateControlCode);
		return objControlBean;
	}
	
	@RequestMapping("/list")
	public @ResponseBody AqabaTariffResultBean getRateControlList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		AqabaTariffResultBean objAqabaTariffResultBean = new AqabaTariffResultBean();

		if (offset < 5000) {
			try {
				objAqabaTariffResultBean.setlRateControlBean(AqabaTariffService.getList(limit, offset));
				objAqabaTariffResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}

		return objAqabaTariffResultBean;
	}
	
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody boolean update(@RequestBody AqabaTariffBean objAqabaTariffBean) throws CustomException {
		boolean isSuccess = false;
		AqabaTariffResultBean objAqabaTariffResultBean = new AqabaTariffResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			objAqabaTariffBean.setUserId(userId);
			
			isSuccess = AqabaTariffService.update(objAqabaTariffBean);
			objAqabaTariffResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}
	
	@RequestMapping("/delete")
	public @ResponseBody boolean delete(@RequestBody String rCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = AqabaTariffService.delete(rCode);
		return isDeleted;
	}
	
	@RequestMapping("/getContainerTypeList")
	public @ResponseBody AqabaTariffResultBean getContainerTypeList() throws CustomException {
		List lgetContainerTypeList = new ArrayList();
		AqabaTariffResultBean obj = new AqabaTariffResultBean();
		try {

			lgetContainerTypeList = AqabaTariffService.getContainerTypeList();
			System.out.println("Controller List Size:" + lgetContainerTypeList.size());
			obj.setListRateControlBean(lgetContainerTypeList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return obj;
	} 

}
