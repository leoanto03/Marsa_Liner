package com.feedertech.operations.transhipment.otherPortCost;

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
@RequestMapping(value = "app/otherPortCost")
public class OtherPortCostController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TSPortCostController.class);

	@Autowired
	private OtherPortCostService OtherPortCostService;

	// Getting List
	@RequestMapping("/list")
	public @ResponseBody OtherPortCostResultBean getRateControlList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		OtherPortCostResultBean objOtherPortCostResultBean = new OtherPortCostResultBean();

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
	public @ResponseBody OtherPortCostResultBean getContainerTypeList() throws CustomException {
		List lgetContainerTypeList = new ArrayList();
		OtherPortCostResultBean obj = new OtherPortCostResultBean();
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
	public @ResponseBody boolean addRateControl(@RequestBody OtherPortCostBean objOtherPortCostBean) throws CustomException {
		boolean isSuccess = false;
		OtherPortCostResultBean objOtherPortCostResultBean = new OtherPortCostResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			objOtherPortCostBean.setUserId(userId);
			isSuccess = OtherPortCostService.addRateControl(objOtherPortCostBean);
			System.out.println("Result" + isSuccess);
			objOtherPortCostResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();

			throw new CustomException();
		}

		return isSuccess;
	}
	

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody boolean updateRateControl(@RequestBody OtherPortCostBean objOtherPortCostBean) throws CustomException {
		boolean isSuccess = false;
		OtherPortCostResultBean objOtherPortCostResultBean = new OtherPortCostResultBean();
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
	public @ResponseBody OtherPortCostBean getRateControlEditList(@RequestParam("rateControlCode") String rateControlCode) throws Exception {
		OtherPortCostBean objControlBean = new OtherPortCostBean();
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
	public @ResponseBody OtherPortCostResultBean getSlot() throws CustomException {
		List lgetPortList = new ArrayList();
		OtherPortCostResultBean obj = new OtherPortCostResultBean();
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
	public @ResponseBody OtherPortCostResultBean getList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		OtherPortCostResultBean objOtherPortCostResultBean = new OtherPortCostResultBean();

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
		public @ResponseBody boolean saveControl(@RequestBody OtherPortCostBean objOtherPortCostBean) throws CustomException {
			boolean isSuccess = false;
			OtherPortCostResultBean objOtherPortCostResultBean = new OtherPortCostResultBean();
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
		public @ResponseBody boolean updateControl(@RequestBody OtherPortCostBean objOtherPortCostBean) throws CustomException {
			boolean isSuccess = false;
			OtherPortCostResultBean objOtherPortCostResultBean = new OtherPortCostResultBean();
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
		public @ResponseBody OtherPortCostBean getValues(@RequestBody String objallocId) throws Exception {
			OtherPortCostBean objServiceallocationRowBean = new OtherPortCostBean();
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
