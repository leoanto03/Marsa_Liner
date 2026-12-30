package com.feedertech.operations.transhipment.chinaotherPortCost;

import java.util.ArrayList;
import java.util.List;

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

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.transhipment.portCost.TSPortCostController;
@Controller
@RequestMapping(value = "app/chinaotherPortCost")
public class ChinaOtherPortCostController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TSPortCostController.class);

	@Autowired
	private ChinaOtherPortCostService OtherPortCostService;

	// Getting List
	@RequestMapping("/list")
	public @ResponseBody ChinaOtherPortCostResultBean getRateControlList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		ChinaOtherPortCostResultBean objOtherPortCostResultBean = new ChinaOtherPortCostResultBean();

		if (offset < 5000) {
			try {
				objOtherPortCostResultBean.setlRateControlBean(OtherPortCostService.getRateControlList(limit, offset));
				objOtherPortCostResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}

		return objOtherPortCostResultBean;
	}

	@RequestMapping("/getContainerTypeList")
	public @ResponseBody ChinaOtherPortCostResultBean getContainerTypeList() throws CustomException {
		List lgetContainerTypeList = new ArrayList();
		ChinaOtherPortCostResultBean obj = new ChinaOtherPortCostResultBean();
		try {

			lgetContainerTypeList = OtherPortCostService.getContainerTypeList();
			System.out.println("Controller List Size:" + lgetContainerTypeList.size());
			obj.setListRateControlBean(lgetContainerTypeList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return obj;
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addRateControl(@RequestBody ChinaOtherPortCostBean objOtherPortCostBean) throws CustomException {
		boolean isSuccess = false;
		ChinaOtherPortCostResultBean objOtherPortCostResultBean = new ChinaOtherPortCostResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			objOtherPortCostBean.setUserId(userId);
			isSuccess = OtherPortCostService.addRateControl(objOtherPortCostBean);
			System.out.println("Result" + isSuccess);
			objOtherPortCostResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}
	

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody boolean updateRateControl(@RequestBody ChinaOtherPortCostBean objOtherPortCostBean) throws CustomException {
		boolean isSuccess = false;
		ChinaOtherPortCostResultBean objOtherPortCostResultBean = new ChinaOtherPortCostResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			objOtherPortCostBean.setUserId(userId);
			
			isSuccess = OtherPortCostService.updateRateControl(objOtherPortCostBean);
			objOtherPortCostResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getRateControlEditList")
	public @ResponseBody ChinaOtherPortCostBean getRateControlEditList(@RequestParam("rateControlCode") String rateControlCode) throws Exception {
		ChinaOtherPortCostBean objControlBean = new ChinaOtherPortCostBean();
		objControlBean = OtherPortCostService.getRateControlEditList(rateControlCode);
		return objControlBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteDistance(@RequestBody String rCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = OtherPortCostService.deleteRateControl(rCode);
		return isDeleted;
	}

	@RequestMapping("/getPort")
	public @ResponseBody ChinaOtherPortCostResultBean getSlot() throws CustomException {
		List lgetPortList = new ArrayList();
		ChinaOtherPortCostResultBean obj = new ChinaOtherPortCostResultBean();
		try {

			lgetPortList = OtherPortCostService.getPort();
			obj.setListRateControlBean(lgetPortList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return obj;
	}
	
	//   Email Bank   //
	
	//List
	@RequestMapping("/emailbanklist")
	public @ResponseBody ChinaOtherPortCostResultBean getList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		ChinaOtherPortCostResultBean objOtherPortCostResultBean = new ChinaOtherPortCostResultBean();

		if (offset < 5000) {
			try {
				objOtherPortCostResultBean.setlRateControlBean(OtherPortCostService.getList(limit, offset));
				objOtherPortCostResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}

		return objOtherPortCostResultBean;
	}
	//save
		@RequestMapping(value = "/save", method = RequestMethod.POST)
		public @ResponseBody boolean saveControl(@RequestBody ChinaOtherPortCostBean objOtherPortCostBean) throws CustomException {
			boolean isSuccess = false;
			ChinaOtherPortCostResultBean objOtherPortCostResultBean = new ChinaOtherPortCostResultBean();
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				objOtherPortCostBean.setUserId(userId);
				isSuccess = OtherPortCostService.saveControl(objOtherPortCostBean);
				System.out.println("Result" + isSuccess);
				objOtherPortCostResultBean.setSuccess(isSuccess);

			} catch (Exception e) {
				//LOGGER.error("Error", e);

				throw new CustomException();
			}

			return isSuccess;
		}
		//update
		@RequestMapping(value = "/update1", method = RequestMethod.POST)
		public @ResponseBody boolean updateControl(@RequestBody ChinaOtherPortCostBean objOtherPortCostBean) throws CustomException {
			boolean isSuccess = false;
			ChinaOtherPortCostResultBean objOtherPortCostResultBean = new ChinaOtherPortCostResultBean();
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				objOtherPortCostBean.setUserId(userId);
				isSuccess = OtherPortCostService.updateControl(objOtherPortCostBean);
				System.out.println("Result" + isSuccess);
				objOtherPortCostResultBean.setSuccess(isSuccess);

			} catch (Exception e) {
				//LOGGER.error("Error", e);

				throw new CustomException();
			}

			return isSuccess;
		}
		//Edit
		@RequestMapping("/edit")
		public @ResponseBody ChinaOtherPortCostBean getValues(@RequestBody String objallocId) throws Exception {
			ChinaOtherPortCostBean objServiceallocationRowBean = new ChinaOtherPortCostBean();
			objServiceallocationRowBean = OtherPortCostService.getValues(objallocId);
			

			return objServiceallocationRowBean;
		}
		//Delete
		
		@RequestMapping("/delete1")
		public @ResponseBody boolean deleteServiceAllocation(@RequestParam("allocId") String allocId) throws Exception {
			boolean isDeleted = false;
			isDeleted = OtherPortCostService.deleteServiceAllocation(allocId);
			return isDeleted;
		}

}
