package com.feedertech.salesmktg.transhipmentsummary;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;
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

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.common.util.XmlDomParser;

@Controller
@RequestMapping(value = "transhipment/summary")
public class TranshipmentSummaryController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(TranshipmentSummaryController.class);

	@Autowired
	private TranshipmentSummaryService transhipmentSummaryService;

	@Autowired
	ServletContext context;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/getReport")
	public @ResponseBody TranshipmentSummaryResultBean getTranshipmentSummaryReport(@RequestBody TranshipmentSummary transhipmnetSummary)
			throws CustomException {

		TranshipmentSummaryResultBean objtranshipmnetSummary = new TranshipmentSummaryResultBean();
		try {

			objtranshipmnetSummary.setGrandReportList(transhipmentSummaryService.grandReportList(transhipmnetSummary));
			objtranshipmnetSummary.setlTranshipmentSummary(transhipmentSummaryService.getTranshipmentSummaryReport(transhipmnetSummary));
			objtranshipmnetSummary.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0185", "", "Search");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objtranshipmnetSummary;

	}
	
	@RequestMapping("/getCycleReport")
	public @ResponseBody TranshipmentSummaryResultBean getTranshipmentSummaryCycleReport(@RequestBody TranshipmentSummary transhipmnetSummary)
			throws CustomException {

		TranshipmentSummaryResultBean objtranshipmnetSummary = new TranshipmentSummaryResultBean();
		try {

			objtranshipmnetSummary.setGrandReportList(transhipmentSummaryService.grandCycleReportList(transhipmnetSummary));
			objtranshipmnetSummary.setlTranshipmentSummary(transhipmentSummaryService.getTranshipmentCycleSummaryReport(transhipmnetSummary));
			objtranshipmnetSummary.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objtranshipmnetSummary;

	}

	@RequestMapping("/slot")
	public @ResponseBody TranshipmentSummaryResultBean getslot(@RequestBody String voyageNo) throws CustomException {
		TranshipmentSummaryResultBean objsummarybean = null;

		try {
			objsummarybean = transhipmentSummaryService.getslot();

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/vessel")
	public @ResponseBody TranshipmentSummaryResultBean getVessel(@RequestParam("formCode") String formCode) throws CustomException {
		TranshipmentSummaryResultBean objsummarybean = null;

		try {
			objsummarybean = transhipmentSummaryService.getvessel(formCode);
			objsummarybean.setPolPodSummaryHeaderList(XmlDomParser.getReportHeader(context, "transhipmentSummary.xml"));

			objsummarybean.setBookingSummaryHeaderList(XmlDomParser.getReportHeader(context, "TransBooksummary.xml"));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}
	
	@RequestMapping("/vesselCycle")
	public @ResponseBody TranshipmentSummaryResultBean getVesselCycle(@RequestParam("formCode") String formCode) throws CustomException {
		TranshipmentSummaryResultBean objsummarybean = null;

		try {
			objsummarybean = transhipmentSummaryService.getvessel(formCode);
			objsummarybean.setPolPodSummaryHeaderList(XmlDomParser.getReportHeader(context, "transhipmentSummary.xml"));

			objsummarybean.setBookingSummaryHeaderList(XmlDomParser.getReportHeader(context, "TransBooksummaryCycle.xml"));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/bookingsummary")
	public @ResponseBody TranshipmentSummaryResultBean getBookingSummaryReport(@RequestParam("transId") String transId,
			@RequestParam("bookdtlid") String bookdtlid) throws CustomException {
		TranshipmentSummaryResultBean objsummarybean = new TranshipmentSummaryResultBean();

		try {
			objsummarybean.setlBookingSummary(transhipmentSummaryService.getBookingSummaryReport(transId, bookdtlid));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}
	
	@RequestMapping("/bookingsummaryCycle")
	public @ResponseBody TranshipmentSummaryResultBean getBookingSummaryCycleReport(@RequestParam("transId") String transId,
			@RequestParam("bookdtlid") String bookdtlid) throws CustomException {
		TranshipmentSummaryResultBean objsummarybean = new TranshipmentSummaryResultBean();

		try {
			objsummarybean.setlBookingSummary(transhipmentSummaryService.getBookingSummaryCycleReport(transId, bookdtlid));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}
	
	@RequestMapping("/bookingsummaryFLS")
	public @ResponseBody TranshipmentSummaryResultBean bookingsummaryFLS(@RequestParam("BkNo") String BkNo) throws CustomException {
		TranshipmentSummaryResultBean objsummarybean = new TranshipmentSummaryResultBean();
		try {
			objsummarybean.setlBookingSummary(transhipmentSummaryService.bookingsummaryFLS( BkNo));

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody TranshipmentSummaryResultBean getvoyage(@RequestBody String vesselId) throws CustomException {
		TranshipmentSummaryResultBean objsummarybean = null;

		try {
			objsummarybean = transhipmentSummaryService.getvoyage(vesselId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objsummarybean;
	}

	@RequestMapping("/port")
	public @ResponseBody TranshipmentSummaryResultBean getpol(@RequestBody String voyageNo) throws CustomException {
		TranshipmentSummaryResultBean objsummarybean = null;
		try {
			objsummarybean = transhipmentSummaryService.getport(voyageNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objsummarybean;
	}

	@RequestMapping("/getPot")
	public @ResponseBody TranshipmentSummaryResultBean getPot() throws CustomException {
		TranshipmentSummaryResultBean objBean = null;
		try {
			objBean = transhipmentSummaryService.getPot();
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objBean;
	}

	@RequestMapping("/service")
	public @ResponseBody List getservice(@RequestBody String voyageNo) throws CustomException {
		List portList = new ArrayList();

		try {
			portList = transhipmentSummaryService.getservice(voyageNo);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return portList;
	}

	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody TranshipmentSummaryResultBean exportExcel(@RequestBody TranshipmentSummaryResultBean objWholeData,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		TranshipmentSummaryResultBean reportBuilderResultBean = new TranshipmentSummaryResultBean();
		try {
			transhipmentSummaryService.excellexport(objWholeData, ConfigurationProps.exportFilesPath);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}

	@RequestMapping(value = "/generateExcelCycle", method = RequestMethod.POST)
	public @ResponseBody TranshipmentSummaryResultBean generateExcelCycle(@RequestBody TranshipmentSummary transhipmnetSummary,
			HttpServletRequest request, HttpServletResponse response) throws CustomException {
		TranshipmentSummaryResultBean reportBuilderResultBean = new TranshipmentSummaryResultBean();
		try {
			reportBuilderResultBean.setPolPodSummaryHeaderList(XmlDomParser.getReportHeader(context, "transhipmentSummary.xml"));
			reportBuilderResultBean.setBookingSummaryHeaderList(XmlDomParser.getReportHeader(context, "TransBooksummaryCycle.xml"));
			reportBuilderResultBean.setlTranshipmentSummary(transhipmentSummaryService.getTranshipmentCycleSummaryReport(transhipmnetSummary));
			reportBuilderResultBean.setHeaderDetails(transhipmnetSummary);
			transhipmentSummaryService.generateExcelCycle(reportBuilderResultBean, ConfigurationProps.exportFilesPath);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3654", "", "Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return reportBuilderResultBean;
	}
	
	
	@RequestMapping(value = "/exportDfReport", method = RequestMethod.POST)
	public @ResponseBody boolean exportDfReport(@RequestBody TranshipmentSummary objGeneralLedgerBean, HttpServletRequest request,
			HttpServletResponse response) {

		boolean isSuccess = false;
		try {

			isSuccess = transhipmentSummaryService.exportDfReport(ConfigurationProps.exportFilesPath, objGeneralLedgerBean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3661","","Export");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return isSuccess;
	}
	
	
	@RequestMapping(value = "/getDFReport", method = RequestMethod.POST)
	public @ResponseBody TranshipmentSummaryResultBean getDFReport(@RequestBody TranshipmentSummary sailingsReportBean) {
		List<TranshipmentSummary> sailingsReportBeanList = new ArrayList<>();
		TranshipmentSummaryResultBean objSailingsReportResultBean = new TranshipmentSummaryResultBean();
		try {
			try {
				sailingsReportBeanList = transhipmentSummaryService.getDFReport(sailingsReportBean);
				objSailingsReportResultBean.setDfReportList(sailingsReportBeanList);
				objSailingsReportResultBean.setSuccess(true);
			} catch (Exception e) {
				objSailingsReportResultBean.setSuccess(false);
				//LOGGER.error("Error", e);
				throw new CustomException();
			}finally {
				try {
					Object beanLog = new Object();
					auditLogDao.auditLogForInsertList(beanLog,"F3661","","View");
				} catch (Exception e) {
					// TODO: handle exception
					e.printStackTrace();
				}
			}

		} catch (Exception e) {
			//LOGGER.error("Error", e);
		}

		return objSailingsReportResultBean;
	}
}
