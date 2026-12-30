package com.feedertech.salesmktg.reports.vesselWiseAuditorsReport;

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

import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;

@Controller
@RequestMapping(value = "app/vesselWiseAuditorsReport")
public class VesselWiseAuditorsReportController {
	//private final static Logger LOGGER = LoggerFactory.getLogger(VesselWiseAuditorsReportController.class);

	@Autowired
	VesselWiseAuditorsReportService objVesselWiseAuditorsReportService;

	@RequestMapping("/slotac")
	public @ResponseBody VesselWiseAuditorsReportResultBean getVessel() throws CustomException {
		VesselWiseAuditorsReportResultBean bVesselWiseAuditorsReportResultBean = new VesselWiseAuditorsReportResultBean();
		try {
			bVesselWiseAuditorsReportResultBean.setLvesselWiseAuditorsReportBean(objVesselWiseAuditorsReportService.getSlotAc());
			bVesselWiseAuditorsReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bVesselWiseAuditorsReportResultBean;
	}

	@RequestMapping("/port")
	public @ResponseBody VesselWiseAuditorsReportResultBean getPort(@RequestBody String voyage) throws CustomException {
		VesselWiseAuditorsReportResultBean bVesselWiseAuditorsReportResultBean = new VesselWiseAuditorsReportResultBean();
		try {
			bVesselWiseAuditorsReportResultBean.setLvesselWiseAuditorsReportBean(objVesselWiseAuditorsReportService.getPort(voyage));
			bVesselWiseAuditorsReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bVesselWiseAuditorsReportResultBean;
	}

	@RequestMapping("/generateDynamicContainer")
	public @ResponseBody VesselWiseAuditorsReportResultBean generateDynamicContainer(@RequestBody VesselWiseAuditorsReportBean bean)
			throws CustomException {
		VesselWiseAuditorsReportResultBean bVesselWiseAuditorsReportResultBean = new VesselWiseAuditorsReportResultBean();
		try {
			bVesselWiseAuditorsReportResultBean.setLvesselWiseAuditorsReportBean(objVesselWiseAuditorsReportService.generateDynamicContainer(bean));
			bVesselWiseAuditorsReportResultBean.setLgeneralinvoicedtls(objVesselWiseAuditorsReportService.getgeneralinvoiceDtls(bean));
			bVesselWiseAuditorsReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bVesselWiseAuditorsReportResultBean;
	}

	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody VesselWiseAuditorsReportResultBean exportExcel(@RequestBody VesselWiseAuditorsReportResultBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		VesselWiseAuditorsReportResultBean reportBuilderResultBean = new VesselWiseAuditorsReportResultBean();
		try {
            objVesselWiseAuditorsReportService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	@RequestMapping(value = "/excelexport", method = RequestMethod.POST)
	public @ResponseBody VesselWiseAuditorsReportResultBean excellexport(@RequestBody VesselWiseAuditorsReportBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		VesselWiseAuditorsReportResultBean reportBuilderResultBean = new VesselWiseAuditorsReportResultBean();
		try {
			objVesselWiseAuditorsReportService.excellexport(objWholeData, ConfigurationProps.exportFilesPath, objWholeData.getFilename());
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	@RequestMapping(value = "/invoiceexcelexport", method = RequestMethod.POST)
	public @ResponseBody VesselWiseAuditorsReportResultBean invoiceexcellexport(@RequestBody VesselWiseAuditorsReportBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		VesselWiseAuditorsReportResultBean reportBuilderResultBean = new VesselWiseAuditorsReportResultBean();
		try {
			objVesselWiseAuditorsReportService.invoiceexcellexport(objWholeData, ConfigurationProps.exportFilesPath, objWholeData.getFilename());
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	@RequestMapping(value = "/generateExcelInvoice", method = RequestMethod.POST)
	public @ResponseBody VesselWiseAuditorsReportResultBean exportExcelInvoice(@RequestBody VesselWiseAuditorsReportResultBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		VesselWiseAuditorsReportResultBean reportBuilderResultBean = new VesselWiseAuditorsReportResultBean();
		try {
			objVesselWiseAuditorsReportService.excellexportInvoice(objWholeData, ConfigurationProps.exportFilesPath, null);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}

	@RequestMapping("/generateDynamicInvoiceContainer")
	public @ResponseBody VesselWiseAuditorsReportResultBean generateDynamicInvoiceContainer(@RequestBody VesselWiseAuditorsReportBean bean)
			throws CustomException {
		VesselWiseAuditorsReportResultBean bVesselWiseAuditorsReportResultBean = new VesselWiseAuditorsReportResultBean();
		try {
			bVesselWiseAuditorsReportResultBean
					.setLvesselWiseAuditorsReportBean(objVesselWiseAuditorsReportService.generateDynamicInvoiceContainer(bean));
			bVesselWiseAuditorsReportResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();

		}
		return bVesselWiseAuditorsReportResultBean;
	}
	
	@RequestMapping(value = "/invoiceDateWiseexcelexport", method = RequestMethod.POST)
	public @ResponseBody VesselWiseAuditorsReportResultBean invoiceDateWiseexcelexport(@RequestBody VesselWiseAuditorsReportBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		VesselWiseAuditorsReportResultBean reportBuilderResultBean = new VesselWiseAuditorsReportResultBean();
		try {
			objVesselWiseAuditorsReportService.invoiceDateWiseexcelexport(objWholeData, ConfigurationProps.exportFilesPath, objWholeData.getFilename());
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
	
	
	@RequestMapping(value = "/exportVslWiseAuditReport", method = RequestMethod.POST)
	public @ResponseBody VesselWiseAuditorsReportResultBean exportVslWiseAuditReport(@RequestBody VesselWiseAuditorsReportBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		VesselWiseAuditorsReportResultBean reportBuilderResultBean = new VesselWiseAuditorsReportResultBean();
		try {
			objVesselWiseAuditorsReportService.exportVslWiseAuditReport(objWholeData, ConfigurationProps.exportFilesPath, objWholeData.getFilename());
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}
}
