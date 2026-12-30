package com.feedertech.operation.report.bunkerReportCosting;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "bunkerReport")
public class BunkerReportCostingController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BunkerReportCostingController.class);

	@Autowired
	private BunkerReportCostingService VoyageCostingService;
 
	@RequestMapping("/vessel")
	public @ResponseBody BunkerReportCostingResultBean getVessel(@RequestParam("formCode") String formCode) throws CustomException {
		BunkerReportCostingResultBean objBean = new BunkerReportCostingResultBean();

		try {
			objBean = VoyageCostingService.getvessel(formCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody BunkerReportCostingResultBean getvoyage(@RequestBody String vesselId) throws CustomException {
		BunkerReportCostingResultBean objBean = new BunkerReportCostingResultBean();

		try {
			objBean = VoyageCostingService.getvoyage(vesselId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	
	@RequestMapping("/voyageListNew")
	public @ResponseBody BunkerReportCostingResultBean getvoyageListNew(@RequestBody String vesselId) throws CustomException {
		BunkerReportCostingResultBean objBean = new BunkerReportCostingResultBean();

		try {
			objBean = VoyageCostingService.getvoyageListNew(vesselId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	

	@RequestMapping(value = "/exportExcel")
	public @ResponseBody BunkerReportCostingResultBean exportExcel(@RequestParam("vessel") String vessel, @RequestParam("revenueParam") String revenueParam,
			@RequestParam("vesselName") String vesselName,HttpServletRequest request, HttpServletResponse response) throws Exception {
		BunkerReportCostingResultBean objVoyageCostingResultBean = new BunkerReportCostingResultBean();
		try {
			String imgPath = request.getServletContext().getRealPath("/img");
			String fileName = VoyageCostingService.excelExport(ConfigurationProps.exportFilesPath, imgPath, vessel, revenueParam,vesselName);
			objVoyageCostingResultBean.setFileName(fileName);
			objVoyageCostingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}

	
/*	------------------------------Bunker Consumption-----------------------------------*/
	
	@RequestMapping("/serviceList")
	public @ResponseBody BunkerReportCostingResultBean getServiceList() throws CustomException {
		BunkerReportCostingResultBean objBean = new BunkerReportCostingResultBean();

		try {
			objBean = VoyageCostingService.getServiceList();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	

	@RequestMapping(value = "/exportConsumptionExcel")
	public @ResponseBody BunkerReportCostingResultBean exportConsumptionExcel(@RequestParam("vessel") String vessel, @RequestParam("sector") String sector,
			@RequestParam("fromDate") String fromDate,@RequestParam("toDate") String toDate,HttpServletRequest request, HttpServletResponse response) throws Exception {
		BunkerReportCostingResultBean objVoyageCostingResultBean = new BunkerReportCostingResultBean();
		try {
			String imgPath = request.getServletContext().getRealPath("/img");
			objVoyageCostingResultBean = VoyageCostingService.exportConsumptionExcel(ConfigurationProps.exportFilesPath, imgPath, vessel, sector,fromDate,toDate);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}
}
