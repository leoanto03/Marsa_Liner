package com.feedertech.operations.transhipment.portCost;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;

@Controller
@RequestMapping(value = "app/tsPortCost")
public class TSPortCostController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TSPortCostController.class);

	@Autowired
	private TSPortCostService tsPortCostService;

	// Getting List
	@RequestMapping("/list")
	public @ResponseBody TSPortCostResultBean getRateControlList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		TSPortCostResultBean objTSPortCostResultBean = new TSPortCostResultBean();

		if (offset < 5000) {
			try {
				objTSPortCostResultBean.setlRateControlBean(tsPortCostService.getRateControlList(limit, offset));
				objTSPortCostResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				e.printStackTrace();
				throw new CustomException();
			}
		}

		return objTSPortCostResultBean;
	}

	@RequestMapping("/getContainerTypeList")
	public @ResponseBody TSPortCostResultBean getContainerTypeList() throws CustomException {
		List lgetContainerTypeList = new ArrayList();
		TSPortCostResultBean obj = new TSPortCostResultBean();
		try {

			lgetContainerTypeList = tsPortCostService.getContainerTypeList();
			System.out.println("Controller List Size:" + lgetContainerTypeList.size());
			obj.setListRateControlBean(lgetContainerTypeList);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return obj;
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public @ResponseBody boolean addRateControl(@RequestBody TSPortCostBean objTSPortCostBean) throws CustomException {
		boolean isSuccess = false;
		TSPortCostResultBean objTSPortCostResultBean = new TSPortCostResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			objTSPortCostBean.setUserId(userId);
			isSuccess = tsPortCostService.addRateControl(objTSPortCostBean);
			System.out.println("Result" + isSuccess);
			objTSPortCostResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}
	

	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody boolean updateRateControl(@RequestBody TSPortCostBean objTSPortCostBean) throws CustomException {
		boolean isSuccess = false;
		TSPortCostResultBean objTSPortCostResultBean = new TSPortCostResultBean();
		try {
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			String userId = userDetails.getUserId();
			objTSPortCostBean.setUserId(userId);
			
			isSuccess = tsPortCostService.updateRateControl(objTSPortCostBean);
			objTSPortCostResultBean.setSuccess(isSuccess);

		} catch (Exception e) {
			//LOGGER.error("Error", e);

			throw new CustomException();
		}

		return isSuccess;
	}

	@RequestMapping("/getRateControlEditList")
	public @ResponseBody TSPortCostBean getRateControlEditList(@RequestParam("rateControlCode") String rateControlCode) throws Exception {
		TSPortCostBean objControlBean = new TSPortCostBean();
		objControlBean = tsPortCostService.getRateControlEditList(rateControlCode);
		return objControlBean;
	}

	@RequestMapping("/delete")
	public @ResponseBody boolean deleteDistance(@RequestBody String rCode) throws Exception {
		boolean isDeleted = false;
		isDeleted = tsPortCostService.deleteRateControl(rCode);
		return isDeleted;
	}

	@RequestMapping("/getPort")
	public @ResponseBody TSPortCostResultBean getSlot() throws CustomException {
		List lgetPortList = new ArrayList();
		TSPortCostResultBean obj = new TSPortCostResultBean();
		try {

			lgetPortList = tsPortCostService.getPort();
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
	public @ResponseBody TSPortCostResultBean getList(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws CustomException, InterruptedException {
		TSPortCostResultBean objTSPortCostResultBean = new TSPortCostResultBean();

		if (offset < 5000) {
			try {
				objTSPortCostResultBean.setlRateControlBean(tsPortCostService.getList(limit, offset));
				objTSPortCostResultBean.setObjEmailBankExcel(tsPortCostService.getEmailBankMasterListExcel());
				objTSPortCostResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}

		return objTSPortCostResultBean;
	}
	//save
		@RequestMapping(value = "/save", method = RequestMethod.POST)
		public @ResponseBody boolean saveControl(@RequestBody TSPortCostBean objTSPortCostBean) throws CustomException {
			boolean isSuccess = false;
			TSPortCostResultBean objTSPortCostResultBean = new TSPortCostResultBean();
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				objTSPortCostBean.setUserId(userId);
				isSuccess = tsPortCostService.saveControl(objTSPortCostBean);
				System.out.println("Result" + isSuccess);
				objTSPortCostResultBean.setSuccess(isSuccess);

			} catch (Exception e) {
				//LOGGER.error("Error", e);

				throw new CustomException();
			}

			return isSuccess;
		}
		//update
		@RequestMapping(value = "/update1", method = RequestMethod.POST)
		public @ResponseBody boolean updateControl(@RequestBody TSPortCostBean objTSPortCostBean) throws CustomException {
			boolean isSuccess = false;
			TSPortCostResultBean objTSPortCostResultBean = new TSPortCostResultBean();
			try {
				UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
				String userId = userDetails.getUserId();
				objTSPortCostBean.setUserId(userId);
				isSuccess = tsPortCostService.updateControl(objTSPortCostBean);
				System.out.println("Result" + isSuccess);
				objTSPortCostResultBean.setSuccess(isSuccess);

			} catch (Exception e) {
				//LOGGER.error("Error", e);

				throw new CustomException();
			}

			return isSuccess;
		}
		//Edit
		@RequestMapping("/edit")
		public @ResponseBody TSPortCostBean getValues(@RequestBody String objallocId) throws Exception {
			TSPortCostBean objServiceallocationRowBean = new TSPortCostBean();
			objServiceallocationRowBean = tsPortCostService.getValues(objallocId);
			

			return objServiceallocationRowBean;
		}
		//Delete
		
		@RequestMapping("/delete1")
		public @ResponseBody boolean deleteServiceAllocation(@RequestParam("allocId") String allocId) throws Exception {
			boolean isDeleted = false;
			isDeleted = tsPortCostService.deleteServiceAllocation(allocId);
			return isDeleted;
		}

		@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
		public @ResponseBody TSPortCostResultBean exportExcel( HttpServletRequest request,
				HttpServletResponse response) throws CustomException {
			TSPortCostResultBean reportBuilderResultBean = new TSPortCostResultBean();
			UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
			try {
				String userId = userDetails.getUserId();
				tsPortCostService.excellexport(ConfigurationProps.exportFilesPath, null);
				reportBuilderResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return reportBuilderResultBean;
		}
		
		@RequestMapping(value = "/generateExcelEmailBank", method = RequestMethod.POST)
		public @ResponseBody TSPortCostResultBean exportExcelEmailBank(@RequestBody TSPortCostResultBean objWholeData, HttpServletRequest request,
				HttpServletResponse response) throws CustomException {
			TSPortCostResultBean reportBuilderResultBean = new TSPortCostResultBean();
			try {
				tsPortCostService.exportExcelEmailBank(objWholeData, ConfigurationProps.exportFilesPath, null);
				reportBuilderResultBean.setSuccess(true);
			} catch (Exception e) {
				e.printStackTrace();
			}
			return reportBuilderResultBean;
		}
}
