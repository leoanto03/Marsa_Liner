package com.feedertech.salesmktg.reports.loadingUnitReport;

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
import com.feedertech.operations.opsreports.GFSVesselCargoIncidentSummary.GFSVesselCargoIncidentSummaryResultBean;

@Controller
@RequestMapping(value = "app/loadingUnitReport")
public class LoadingUnitReportController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(BunkerReportCostingController.class);

	@Autowired
	private LoadingUnitReportService loadingUnitReportService;	
	
	@RequestMapping(value = "/exportConsumptionExcel")
	public @ResponseBody LoadingUnitReportResultBean exportConsumptionExcel(@RequestParam("vessel") String vessel, @RequestParam("voyage") String voyage,
			@RequestParam("fromDate") String fromDate,@RequestParam("toDate") String toDate,HttpServletRequest request, HttpServletResponse response) throws Exception {
		LoadingUnitReportResultBean objVoyageCostingResultBean = new LoadingUnitReportResultBean();
		try {
			String imgPath = request.getServletContext().getRealPath("/img");
			objVoyageCostingResultBean = loadingUnitReportService.exportConsumptionExcel(ConfigurationProps.exportFilesPath, imgPath, vessel, voyage,fromDate,toDate);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}
	
	@RequestMapping(value = "/getSearchList" , method = RequestMethod.POST)
	public @ResponseBody LoadingUnitReportResultBean getSearchList(@RequestBody LoadingUnitReportBean objBean) throws Exception {
		
		LoadingUnitReportResultBean objVoyageCostingResultBean = new LoadingUnitReportResultBean();
		try {
			objVoyageCostingResultBean = loadingUnitReportService.getSearchList(objBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objVoyageCostingResultBean;
	}
	
	@RequestMapping(value = "/exportBookingvsRateRequest", method = RequestMethod.POST)
	public @ResponseBody LoadingUnitReportResultBean exportBookingvsRateRequest(@RequestBody LoadingUnitReportBean objBean,HttpServletRequest request, HttpServletResponse response) throws Exception {
		LoadingUnitReportResultBean objVoyageCostingResultBean = new LoadingUnitReportResultBean();
		try {
			objVoyageCostingResultBean = loadingUnitReportService.exportBookingvsRateRequest(ConfigurationProps.exportFilesPath, objBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objVoyageCostingResultBean;
	}
	
	@RequestMapping(value = "/approveRR" , method = RequestMethod.POST)
	public @ResponseBody LoadingUnitReportResultBean approveRR(@RequestBody String rrno) throws Exception {
		
		LoadingUnitReportResultBean objVoyageCostingResultBean = new LoadingUnitReportResultBean();
		try {
			objVoyageCostingResultBean = loadingUnitReportService.approveRR(rrno);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objVoyageCostingResultBean;
	}
	
	@RequestMapping(value = "/rejectRR" , method = RequestMethod.POST)
	public @ResponseBody LoadingUnitReportResultBean rejectRR(@RequestBody String rrno) throws Exception {
		
		LoadingUnitReportResultBean objVoyageCostingResultBean = new LoadingUnitReportResultBean();
		try {
			objVoyageCostingResultBean = loadingUnitReportService.rejectRR(rrno);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objVoyageCostingResultBean;
	}
	
	   @RequestMapping("/uploadfile")
		public @ResponseBody LoadingUnitReportResultBean uploadFile(MultipartFile file) throws CustomException {
		   LoadingUnitReportResultBean rBean = new LoadingUnitReportResultBean();
			String message = "";
			try {
				if (!file.isEmpty()) {
					String fileName = file.getOriginalFilename();
					if (fileName.toLowerCase().endsWith("xls") || fileName.toLowerCase().endsWith("xlsx")) {
						message = loadingUnitReportService.uploadFile(file);

						if (message.contains("uploaded successfully!")) {
							rBean.setSuccess(true);
						} else {
							rBean.setSuccess(false);
						}

						rBean.setMessage(message);
					} else {
						rBean.setSuccess(false);
						message = "Not a valid file format";
						rBean.setMessage(message);
					}

				} else {
					rBean.setMessage("Not a valid file Content");
					rBean.setSuccess(false);
				}
			} catch (Exception e) {
				e.printStackTrace();
				rBean.setMessage(e.getMessage() + ": Excel file cannot be uploaded");
			}
			return rBean;
		}
	
}
