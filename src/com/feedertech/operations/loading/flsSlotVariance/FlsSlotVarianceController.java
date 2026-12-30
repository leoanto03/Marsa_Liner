package com.feedertech.operations.loading.flsSlotVariance;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.model.CommonUtilityResultBean;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/flsSlotVariance")
public class FlsSlotVarianceController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(FlsSlotVarianceController.class);
	@Autowired
	private FlsSlotVarianceService objFlsSlotVarianceService;

	@RequestMapping("/viewLoadingSummary")
	public @ResponseBody FlsSlotVarianceResultBean getviewSlotVariance(@RequestBody FlsSlotVarianceDTOBean viewloadingSummaryData)
			throws CustomException {
		FlsSlotVarianceResultBean objFlsSlotVarianceResultBean = new FlsSlotVarianceResultBean();
		try {
			objFlsSlotVarianceResultBean = objFlsSlotVarianceService.getViewSlotVarianceDetails(viewloadingSummaryData);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objFlsSlotVarianceResultBean;
	}
	
	@RequestMapping("/viewLoadingSummaryBooking")
	public @ResponseBody FlsSlotVarianceResultBean getviewLoadingBookingVariance(@RequestBody FlsSlotVarianceDTOBean viewloadingSummaryData)
			throws CustomException {
		FlsSlotVarianceResultBean objFlsSlotVarianceResultBean = new FlsSlotVarianceResultBean();
		try {
			objFlsSlotVarianceResultBean = objFlsSlotVarianceService.getViewLsBookVarianceDetails(viewloadingSummaryData);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objFlsSlotVarianceResultBean;
	}

	@RequestMapping("/refreshVariance")
	public @ResponseBody FlsSlotVarianceResultBean refreshVariance() throws CustomException {

		boolean success = false;
		FlsSlotVarianceResultBean objFlsSlotVarianceResultBean = new FlsSlotVarianceResultBean();
		try {
			success = objFlsSlotVarianceService.flsSlotVarianceRefresh();
			objFlsSlotVarianceResultBean.setSuccess(success);
		} catch (Exception e) {
			//LOGGER.error("Error", e);

		}

		return objFlsSlotVarianceResultBean;
	}
	
	@RequestMapping("/refrshlog")
	public @ResponseBody FlsSlotVarianceResultBean getLastestRefreshLog()
			throws CustomException {
		String refreshLog="";
		FlsSlotVarianceResultBean objReBean=new FlsSlotVarianceResultBean();
		try {
			refreshLog = objFlsSlotVarianceService.getLastRefreshed();
			objReBean.setLastUserDtls(refreshLog);
			objReBean.setSuccess(true);
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objReBean;
	}
	
	@RequestMapping("/mlomaster")
	public @ResponseBody CommonUtilityResultBean getMLO() throws CustomException {
		CommonUtilityResultBean commonUtilityResultBean = new CommonUtilityResultBean();
		try {
			commonUtilityResultBean.setCommonUtilityBean(objFlsSlotVarianceService.getMLO());
			commonUtilityResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return commonUtilityResultBean;
	}


	@RequestMapping("/exportLoadingSummaryBooking")
	public @ResponseBody FlsSlotVarianceResultBean exportLoadingSummaryBooking(@RequestBody FlsSlotVarianceDTOBean viewloadingSummaryData)
			throws CustomException {
		FlsSlotVarianceResultBean objFlsSlotVarianceResultBean = new FlsSlotVarianceResultBean();
		try {
			objFlsSlotVarianceResultBean = objFlsSlotVarianceService.getViewLsBookVarianceDetails(viewloadingSummaryData);
			objFlsSlotVarianceService.excelExportPvesslAndVoyage(objFlsSlotVarianceResultBean,ConfigurationProps.exportFilesPath,"Loading_vs_Booking_variance");
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		return objFlsSlotVarianceResultBean;

	}

}
