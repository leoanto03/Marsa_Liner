package com.feedertech.master.utilizationReport;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.service.CommonUtilityService;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

@Controller
@RequestMapping(value = "app/utilizationReport")
public class UtilizationReportController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselArrivalReportController.class);

	@Autowired
	UtilizationReportService vesselArrivalReportService;
	   
	@Autowired
	CommonUtilityService commService;
	
	@Autowired
	PortTariffDetailsService PortTariffDetailsService;
	
	@Autowired
	PortTariffDetailExcelService PortTariffDetailExcelService;
	
	@Autowired
	AgencyTariffDetailService agencyTariffDetailsService;
	 
	@Autowired
	AuditLogDAO auditLogDao;
	 
 
	
	@RequestMapping("/chartSearch")
	public @ResponseBody UtilizationReportResultBean getchartSearch(@RequestBody UtilizationReportBean vesselPerf) throws CustomException {
		UtilizationReportResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = vesselArrivalReportService.getchartSearch(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3720","","LINE CHART");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return arrivalReportResultBean;
	}
	 
	
	@RequestMapping(value = "/exportExcelForRef", method = RequestMethod.POST)
	public @ResponseBody boolean exportExcelForRef(@RequestBody UtilizationReportBean bean, HttpServletRequest request,HttpServletResponse response) {
		boolean isSuccess = false;
		try {
			
			if(bean.getService().matches("STS|KWF")  ){
			isSuccess = vesselArrivalReportService.exportExcelForPortwise(ConfigurationProps.exportFilesPath, bean);
			}
			else if ( bean.getService().matches("JJS") ){
				isSuccess = vesselArrivalReportService.exportExcelForPortwiseJJS(ConfigurationProps.exportFilesPath, bean);
			}
			else if ( bean.getService().matches("IMS") ){
				isSuccess = vesselArrivalReportService.exportExcelForPortwiseIMS(ConfigurationProps.exportFilesPath, bean);
			}
			else if(bean.getService().matches("MPG|KDS|SPM") ){
			isSuccess = vesselArrivalReportService.exportExcelForPortwise1(ConfigurationProps.exportFilesPath, bean);
			}
			else if(bean.getService().matches("GALEX|CSC|SGS")){
			isSuccess = vesselArrivalReportService.exportExcelForPortwise2(ConfigurationProps.exportFilesPath, bean);
			}
			else{
			isSuccess = vesselArrivalReportService.exportExcelForRef(ConfigurationProps.exportFilesPath, bean);
			}

		}catch(Exception e){
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3720","","EXPORT EXCEL");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return isSuccess;
	}
	 
	 
	@RequestMapping("/proformaVsActualSearch")
	public @ResponseBody UtilizationReportResultBean proformaVsActualSearch(@RequestBody UtilizationReportBean vesselPerf) throws CustomException {
		UtilizationReportResultBean arrivalReportResultBean = null;
		try {
			arrivalReportResultBean = vesselArrivalReportService.proformaVsActualSearch(vesselPerf);
		} catch (Exception e) {
			e.printStackTrace();
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return arrivalReportResultBean;
	}
	
}
