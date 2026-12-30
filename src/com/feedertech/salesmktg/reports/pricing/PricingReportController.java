package com.feedertech.salesmktg.reports.pricing;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/pricingreport")
public class PricingReportController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(PricingReportController.class);

	@Autowired
	PricingReportService objPricingReportService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/currentRateonfile")
	public @ResponseBody void currentRateOnFile(@RequestBody PricingReportBean lPricingReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objPricingReportService.currentRateOnFile(lPricingReportBean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}
	
	@RequestMapping("/getVoyage")
	public @ResponseBody PricingReportResultBean getVoyage() throws CustomException {
		PricingReportResultBean quotationResultBean = new PricingReportResultBean();
		
		try {
			quotationResultBean.setlPricingReportBean(objPricingReportService.getVoyage());
			quotationResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		
		return quotationResultBean;
	}
	
	@RequestMapping("/voyageDetails")
	public @ResponseBody void voyageDetails(@RequestBody PricingReportBean lPricingReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objPricingReportService.voyageDetails(lPricingReportBean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}

	@RequestMapping("/currentRateOnFileThroughCargo")
	public @ResponseBody void currentRateOnFileThroughCargo(@RequestBody PricingReportBean lPricingReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objPricingReportService.currentRateOnFileThroughCargo(lPricingReportBean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}

	@RequestMapping("/currentRateOnFilePrmoc")
	public @ResponseBody void currentRateOnFilePrmoc(@RequestBody PricingReportBean lPricingReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objPricingReportService.currentRateOnFilePrmoc(lPricingReportBean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}

	@RequestMapping("/currentRateOnFileCYFO")
	public @ResponseBody void currentRateOnFileCYFO(@RequestBody PricingReportBean lPricingReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objPricingReportService.currentRateOnFileCYFO(lPricingReportBean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}

	@RequestMapping("/tendershareandvolume")
	public @ResponseBody void getTendorShareVolume(@RequestBody PricingReportBean lPricingReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objPricingReportService.getTendorShareVolume(lPricingReportBean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}

	@RequestMapping("/transCostReport")
	public @ResponseBody void getTransCost(@RequestBody PricingReportBean lPricingReportBean, HttpServletRequest request, HttpServletResponse response)
			throws CustomException {

		try {
			objPricingReportService.getTransCost(lPricingReportBean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}

	@RequestMapping("/customerwise")
	public @ResponseBody void getCustomerWise(@RequestBody PricingReportBean lPricingReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objPricingReportService.getCustomerWise(lPricingReportBean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}

	@RequestMapping("/datewise")
	public @ResponseBody void getDateWise(@RequestBody PricingReportBean lPricingReportBean, HttpServletRequest request, HttpServletResponse response)
			throws CustomException {

		try {
			objPricingReportService.getDateWise(lPricingReportBean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3460", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}

	@RequestMapping("/jvtariffRateCompare")
	public @ResponseBody void rateCompareWithJvTariff(@RequestBody PricingReportBean lPricingReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objPricingReportService.rateCompareWithJvTariff(lPricingReportBean, ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}
	
	@RequestMapping("/jvvsinvoiceamt")
	public @ResponseBody void jvvsinvoiceamount(@RequestBody JvTariffReportBean lJvTariffReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objPricingReportService.jvvsinvoiceamount(lJvTariffReportBean,ConfigurationProps.exportFilesPath,lJvTariffReportBean.getFilename());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3532", "", "JVTariffExport");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

	}
	
	@RequestMapping("/currentRateVsJv")
	public @ResponseBody void jvvsinvoiceamount(@RequestBody PricingReportBean lPricingReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objPricingReportService.getCurrentRateVsJv(lPricingReportBean,ConfigurationProps.exportFilesPath);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}
	
	@RequestMapping("/jvvspendinginvoice")
	public @ResponseBody void jvvspendinginvoice(@RequestBody JvTariffReportBean lJvTariffReportBean, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {

		try {
			objPricingReportService.jvvspendinginvoice(lJvTariffReportBean,ConfigurationProps.exportFilesPath,lJvTariffReportBean.getFilename());

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}

	}
	
	//dfcount
	

	@RequestMapping(value = "/dfcount", method = RequestMethod.POST)
	public @ResponseBody int dfcount(@RequestBody PricingReportBean lPricingReportBean) throws CustomException {
		int dfcount =0;
		
		try {

			dfcount = objPricingReportService.getDfCount(lPricingReportBean.getVoyage(),lPricingReportBean.getCustomerid(),lPricingReportBean.getSlotid());
			

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3590", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return dfcount;
	}
}
