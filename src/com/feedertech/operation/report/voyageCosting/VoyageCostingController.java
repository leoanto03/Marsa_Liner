package com.feedertech.operation.report.voyageCosting;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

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
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesService;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailResultBean;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;

@Controller
@RequestMapping(value = "voyageCosting")
public class VoyageCostingController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(VoyageCostingController.class);

	@Autowired
	private VoyageCostingService VoyageCostingService;
	
	@Autowired
	AgencyTariffDetailService agencyTariffDetailsService;
	
	@Autowired
	private EstimatesService estimatesService;
 
	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping("/vessel")
	public @ResponseBody VoyageCostingResultBean getVessel(@RequestParam("formCode") String formCode) throws CustomException {
		VoyageCostingResultBean objBean = new VoyageCostingResultBean();

		try {
			objBean = VoyageCostingService.getvessel(formCode);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody VoyageCostingResultBean getvoyage(@RequestBody String vesselId) throws CustomException {
		VoyageCostingResultBean objBean = new VoyageCostingResultBean();

		try {
			objBean = VoyageCostingService.getvoyage(vesselId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	
	@RequestMapping("/getRvcRemarks")
	public @ResponseBody VoyageCostingResultBean getRvcRemarks(@RequestBody String voyage) throws CustomException {
		VoyageCostingResultBean objBean = new VoyageCostingResultBean();

		try {
			objBean = VoyageCostingService.getRvcRemarks(voyage);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				auditLogDao.auditLogForInsertList("","F0199","","RVC REMARKS");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}

		return objBean;
	}
	
	
	@RequestMapping("/updateRemarks")
	public @ResponseBody VoyageCostingResultBean updateRemarks(@RequestBody VoyageCosting objDisbursementInvoiceBean) throws CustomException {
		VoyageCostingResultBean obj = new VoyageCostingResultBean();
		try {
			
			obj=VoyageCostingService.updateRemarks(objDisbursementInvoiceBean);
			
		} catch (Exception e) {
			e.printStackTrace();
			throw new CustomException();
		}
		return obj;
	}
	
	
	@RequestMapping("/voyageListNew")
	public @ResponseBody VoyageCostingResultBean getvoyageListNew(@RequestBody String vesselId) throws CustomException {
		VoyageCostingResultBean objBean = new VoyageCostingResultBean();

		try {
			objBean = VoyageCostingService.getvoyageListNew(vesselId);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	@RequestMapping("/checkNextVoyageArrivalReport")
	public @ResponseBody VoyageCostingResultBean checkNextVoyageArrivalReport(@RequestParam("voyage") String voyage) throws CustomException {
		VoyageCostingResultBean objBean = new VoyageCostingResultBean();

		try {
			objBean = VoyageCostingService.checkNextVoyageArrivalReport(voyage);
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException(); 
		}

		return objBean;
	}
	
	@RequestMapping("/checkRVCReviewVoyageApproval")
	public @ResponseBody VoyageCostingResultBean checkRVCReviewVoyageApproval(@RequestParam("voyage") String voyage) throws CustomException {
		VoyageCostingResultBean objBean = new VoyageCostingResultBean();

		try {
			objBean = VoyageCostingService.checkRVCReviewVoyageApproval(voyage);
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	// get WPR voyage costing value 
	
	@RequestMapping("/getPendingWPRVoyageCosting")
	public @ResponseBody VoyageCostingResultBean getPendingWPRVoyageCosting(@RequestParam("voyage") String voyage) throws CustomException {
		VoyageCostingResultBean objBean = new VoyageCostingResultBean();

		try {
			objBean = VoyageCostingService.getPendingWPRVoyageCosting(voyage);
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	
	@RequestMapping("/checkTdrApproved")
	public @ResponseBody VoyageCostingResultBean checkTdrApproved(@RequestParam("voyage") String voyage) throws CustomException {
		VoyageCostingResultBean objBean = new VoyageCostingResultBean();

		try {
			objBean = VoyageCostingService.checkTdrApproved(voyage);
			objBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}

	@RequestMapping(value = "/exportExcel")
	public @ResponseBody VoyageCostingResultBean exportExcel(@RequestParam("voyage") String voyage, @RequestParam("revenueParam") String revenueParam,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		VoyageCostingResultBean objVoyageCostingResultBean = new VoyageCostingResultBean();
		try {
			String imgPath = request.getServletContext().getRealPath("/MARSALINER/img");
			String fileName = VoyageCostingService.excelExport(ConfigurationProps.exportFilesPath, imgPath, voyage, revenueParam);
			objVoyageCostingResultBean.setFileName(fileName);
			objVoyageCostingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				auditLogDao.auditLogForInsertList("","F0199","","EXPORT TO EXCEL OLD");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objVoyageCostingResultBean;
	}
	
	
	@RequestMapping(value = "/exportExcelVoyageWise")
	public @ResponseBody VoyageCostingResultBean exportExcelVoyageWise(@RequestParam("fromDate") String fromDate,
			@RequestParam("toDate") String toDate,	@RequestParam("service") String service,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		VoyageCostingResultBean objVoyageCostingResultBean = new VoyageCostingResultBean();
		try {
			String imgPath = request.getServletContext().getRealPath("/MARSALINER/img");
			String fileName = VoyageCostingService.exportExcelVoyageWise(ConfigurationProps.exportFilesPath, imgPath,  fromDate, toDate,service);
			objVoyageCostingResultBean.setFileName(fileName);
			objVoyageCostingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}
	
	
	@RequestMapping(value = "/exportPortRotation")
	public @ResponseBody VoyageCostingResultBean exportPortRotation(@RequestParam("fromDate") String fromDate,
			@RequestParam("toDate") String toDate,	@RequestParam("service") String service,
			HttpServletRequest request, HttpServletResponse response,	@RequestParam("vessel") String vessel,	@RequestParam("voyage") String voyage) throws Exception {
		VoyageCostingResultBean objVoyageCostingResultBean = new VoyageCostingResultBean();
		try {
			String imgPath = request.getServletContext().getRealPath("/MARSALINER/img");
			String fileName = VoyageCostingService.exportPortRotation(ConfigurationProps.exportFilesPath, imgPath,  fromDate, toDate,service,vessel,voyage);
			objVoyageCostingResultBean.setFileName(fileName);
			objVoyageCostingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}
	
	@RequestMapping(value = "/getChartValues")
	public @ResponseBody VoyageCostingResultBean getChartValues(@RequestParam("fromDate") String fromDate,
			@RequestParam("toDate") String toDate,	@RequestParam("service") String service
			,	@RequestParam("vessel") String vessel,	@RequestParam("voyage") String voyage) throws Exception {
		VoyageCostingResultBean objVoyageCostingResultBean = new VoyageCostingResultBean();
		try {
			objVoyageCostingResultBean = VoyageCostingService.getChartValues(fromDate, toDate,service,vessel,voyage);
 			objVoyageCostingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}
	
	
	@RequestMapping(value = "/getSearchValues")
	public @ResponseBody VoyageCostingResultBean getSearchValues(@RequestParam("fromDate") String fromDate,
			@RequestParam("toDate") String toDate,	@RequestParam("service") String service,	@RequestParam("vessel") String vessel,	@RequestParam("voyage") String voyage ) throws Exception {
		VoyageCostingResultBean objVoyageCostingResultBean = new VoyageCostingResultBean();
		try {
			objVoyageCostingResultBean = VoyageCostingService.getSearchValues(fromDate, toDate,service,vessel,voyage);
 			objVoyageCostingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			e.printStackTrace();
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}

	@RequestMapping(value = "/portTariffExcelExport")
	public @ResponseBody VoyageCostingResultBean portTariffExcelExport(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		VoyageCostingResultBean objVoyageCostingResultBean = new VoyageCostingResultBean();
		try {

			VoyageCostingService.portTariffExcelExport(ConfigurationProps.exportFilesPath, voyage, vessel);

			objVoyageCostingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}
	
	/*@RequestMapping(value = "/terminalStevedore")
	public @ResponseBody VoyageCostingResultBean terminalStevedore(@RequestParam("voyage") String voyage, @RequestParam("vessel") String vessel,
			HttpServletRequest request, HttpServletResponse response) throws Exception {
		VoyageCostingResultBean objVoyageCostingResultBean = new VoyageCostingResultBean();
		try {

			VoyageCostingService.terminalStevedore(ConfigurationProps.exportFilesPath, voyage, vessel);

			objVoyageCostingResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}*/
	
	
	@RequestMapping(value = "/terminalStevedore", method = RequestMethod.POST)
	public @ResponseBody VoyageCostingResultBean getExcelReportExportList(
			@RequestBody VoyageCosting objVoyageCosting, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		VoyageCostingResultBean objVoyageCostingResultBean = new VoyageCostingResultBean();
		List<VoyageCosting> bean = new ArrayList<>();
		try {
	//		System.out.println("List Of  fee excel");
			VoyageCostingService.excellExport(objVoyageCostingResultBean, objVoyageCosting,ConfigurationProps.exportFilesPath) ;

			objVoyageCostingResultBean.setSuccess(true);
		} catch (Exception e) {
			System.out.println(e);

		} finally {
			try {
				auditLogDao.auditLogForInsertList("","F0199","","STEVEDORE, TALLY AND AGENCY CRC");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return objVoyageCostingResultBean;
	}

	@RequestMapping(value = "/getVoyagePortRotation")
	public @ResponseBody VoyageCostingResultBean getVoyagePortRotation(@RequestParam("voyage") String voyage) throws Exception {
		VoyageCostingResultBean objVoyageCostingResultBean = new VoyageCostingResultBean();
		String portRotation = "";
		try {

			portRotation= VoyageCostingService.getVoyagePortRotation(voyage);
			if (portRotation != null && !portRotation.isEmpty()) {
				objVoyageCostingResultBean.setPortRotation(portRotation);
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objVoyageCostingResultBean;
	}
	
	@RequestMapping("/updateRVCReviewHOD")
	public @ResponseBody VoyageCostingResultBean updateRVCReviewHOD(@RequestBody VoyageCosting bean) throws CustomException {
		VoyageCostingResultBean objBean = new VoyageCostingResultBean();

		try {
			objBean = VoyageCostingService.updateRVCReviewHOD(bean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	@RequestMapping("/updateRVCReviewCapt")
	public @ResponseBody VoyageCostingResultBean updateRVCReviewCapt(@RequestBody VoyageCosting bean) throws CustomException {
		VoyageCostingResultBean objBean = new VoyageCostingResultBean();

		try {
			objBean = VoyageCostingService.updateRVCReviewCapt(bean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	@RequestMapping("/approveVoyage")
	public @ResponseBody VoyageCostingResultBean approveVoyage(@RequestBody VoyageCosting bean) throws CustomException {
		VoyageCostingResultBean objBean = new VoyageCostingResultBean();

		try {
			objBean = VoyageCostingService.approveVoyage(bean);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return objBean;
	}
	
	//Controller Change
			@RequestMapping("/refresh")
			public @ResponseBody AgencyTariffDetailResultBean refresh(@RequestParam("voyage") String voyage) throws  Exception {
				AgencyTariffDetailResultBean bAgencyTariffDetailResultBean = new AgencyTariffDetailResultBean();
				try {
					 agencyTariffDetailsService.refreshData(voyage);
					bAgencyTariffDetailResultBean.setSuccess(true);
				} catch (Exception e) {
					//LOGGER.error("Error", e);
					throw new CustomException();

				}
				return bAgencyTariffDetailResultBean;
			}
			
			@RequestMapping("/delete")
			public @ResponseBody EstimatesResultBean deleteSubGroupAcct(@RequestBody String estimateCode) throws Exception {
				boolean isDeleted = false;
				EstimatesResultBean objResultBean = new EstimatesResultBean();
				isDeleted = estimatesService.deleteEstimatesData(estimateCode);
				if (isDeleted)
					objResultBean.setSuccess(isDeleted);
				else
					objResultBean.setSuccess(isDeleted);

				return objResultBean;
			}
			
	@RequestMapping("/getCostDetails")
	public @ResponseBody VoyageCostingResultBean getCostDetails(@RequestParam("voyage") String voyageId) throws Exception {
		VoyageCostingResultBean voyageCostingResultBean = null;
		try {
			voyageCostingResultBean = VoyageCostingService.getCostDetails(voyageId);
		} catch (Exception e) {
			throw new CustomException();
		}
		return voyageCostingResultBean;
	}
	
	
	@RequestMapping("/getButtonsUserRights")
	public @ResponseBody VoyageCostingResultBean getButtonUserRights() throws CustomException {
		VoyageCostingResultBean voyageCostingResultBean = null;
		try {
			voyageCostingResultBean = VoyageCostingService.getButtonUserRights();
		} catch (Exception e) {
			throw new CustomException();
		}
		return voyageCostingResultBean;
	}
	
	@RequestMapping("/getRvcVoyageCloseList")
	public @ResponseBody VoyageCostingResultBean getRvcVoyageCloseList() throws CustomException {
		VoyageCostingResultBean voyageCostingResultBean = new VoyageCostingResultBean();
		try {
			voyageCostingResultBean.setSummaryList(VoyageCostingService.getRvcVoyageCloseList());
		} catch (Exception e) {
			throw new CustomException();
		} finally {
			try {
				auditLogDao.auditLogForInsertList("","F0199","","VOYAGE RVC CLOSE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return voyageCostingResultBean;
	}

}
