package com.feedertech.operations.voyage.actualVoyageSlotSwap;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.ConfigurationProps;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.estimates.Estimates;
import com.feedertech.finance.controlscreen.estimates.EstimatesResultBean;
import com.feedertech.finance.controlscreen.estimates.EstimatesService;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageResultBean;
import com.feedertech.operations.voyage.actualVoyage.ActualVoyageService;
import com.feedertech.operations.voyage.thirdPartyVoyage.ThirtyPartyVoyageService;
import com.feedertech.salesmktg.bksummary.BookingSummary;
import com.feedertech.salesmktg.bksummary.BookingSummaryService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

@RestController
@RequestMapping(value = "/voyage/actualVoyageslot")
public class ActualVoyageSlotSwapController {

	// private final static Logger LOGGER =
	// LoggerFactory.getLogger(ActualVoyageSlotSwapController.class);

	@Autowired
	private ActualVoyageSlotSwapService actualVoyageService;
	@Autowired
	private EstimatesService estimatesService;

	@Autowired
	PortTariffDetailsService PortTariffDetailsService;
	@Autowired
	PortTariffDetailExcelService PortTariffDetailExcelService;

	@Autowired
	AgencyTariffDetailService agencyTariffDetailsService;

	@Autowired
	public ThirtyPartyVoyageService thirtyPartyVoyageService;
	
	@Autowired
	BookingSummaryService bookingSummaryService;

	@Autowired
	private ActualVoyageService aVService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	@RequestMapping(value = "/getActualVoyageList", method = RequestMethod.POST)
	public ActualVoyageSlotSwapResultBean getActualVoyageList(@RequestBody ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		ActualVoyageSlotSwapResultBean actualVoyageResultBean = new ActualVoyageSlotSwapResultBean();
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
		List<ActualVoyageSlotSwapHdrBean> voyageList = new ArrayList<>();
		try {
			actualVoyageList = actualVoyageService.getActualVoyageList(actualVoyageHdrBean.getVoyageId());
			voyageList = actualVoyageService.getVoyageList();
			actualVoyageResultBean.setVoyageList(voyageList);
			actualVoyageResultBean.setActualVoyageList(actualVoyageList);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3579", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return actualVoyageResultBean;

	}

	@RequestMapping(value = "/getActualVoyageListDF", method = RequestMethod.POST)
	public ActualVoyageSlotSwapResultBean getActualVoyageListDF(@RequestBody ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		ActualVoyageSlotSwapResultBean actualVoyageResultBean = new ActualVoyageSlotSwapResultBean();
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
		List<ActualVoyageSlotSwapHdrBean> voyageList = new ArrayList<>();
		try {
			actualVoyageList = actualVoyageService.getActualVoyageListDF(actualVoyageHdrBean.getVoyageId());
			voyageList = actualVoyageService.getVoyageListDF();
			actualVoyageResultBean.setVoyageList(voyageList);
			actualVoyageResultBean.setActualVoyageList(actualVoyageList);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3584", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return actualVoyageResultBean;

	}

	@RequestMapping(value = "/getQuantity")
	public @ResponseBody ActualVoyageSlotSwapHdrBean getQuantity(@RequestParam("voyageId") String voyageId) {
		ActualVoyageSlotSwapHdrBean actualvoyagebean = new ActualVoyageSlotSwapHdrBean();
		try {

			actualvoyagebean = actualVoyageService.getQuantity(voyageId);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
		}

		return actualvoyagebean;

	}

	@RequestMapping(value = "/getActualVoyageListJV", method = RequestMethod.POST)
	public ActualVoyageSlotSwapResultBean getActualVoyageListJV(@RequestBody ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		ActualVoyageSlotSwapResultBean actualVoyageResultBean = new ActualVoyageSlotSwapResultBean();
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
		List<ActualVoyageSlotSwapHdrBean> voyageList = new ArrayList<>();
		try {
			actualVoyageList = actualVoyageService.getActualVoyageListJV(actualVoyageHdrBean.getVoyageId());
			voyageList = actualVoyageService.getVoyageListJV();
			actualVoyageResultBean.setVoyageList(voyageList);
			actualVoyageResultBean.setActualVoyageList(actualVoyageList);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3637", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return actualVoyageResultBean;

	}

	@RequestMapping(value = "/getActualVoyagefilterList", method = RequestMethod.POST)
	public ActualVoyageSlotSwapResultBean getActualVoyagefilterList(@RequestBody ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		ActualVoyageSlotSwapResultBean actualVoyageResultBean = new ActualVoyageSlotSwapResultBean();
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
		List<ActualVoyageSlotSwapHdrBean> voyageList = new ArrayList<>();
		try {
			actualVoyageList = actualVoyageService.getActualVoyageList(actualVoyageHdrBean);
			voyageList = actualVoyageService.getVoyageList();
			// actualVoyageResultBean.setPrevStartComplDate(actualVoyageService.getStartCompDate(actualVoyageHdrBean.getVoyageId()));
			actualVoyageResultBean.setVoyageList(voyageList);
			actualVoyageResultBean.setActualVoyageList(actualVoyageList);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;

	}

	@RequestMapping(value = "/getActualVoyagefilterListDF", method = RequestMethod.POST)
	public ActualVoyageSlotSwapResultBean getActualVoyagefilterListDF(@RequestBody ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		ActualVoyageSlotSwapResultBean actualVoyageResultBean = new ActualVoyageSlotSwapResultBean();
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
		List<ActualVoyageSlotSwapHdrBean> voyageList = new ArrayList<>();
		try {
			actualVoyageList = actualVoyageService.getActualVoyageListDF(actualVoyageHdrBean);
			voyageList = actualVoyageService.getVoyageListDF();
			actualVoyageResultBean.setVoyageList(voyageList);
			actualVoyageResultBean.setActualVoyageList(actualVoyageList);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;

	}

	@RequestMapping(value = "/getActualVoyagefilterListJV", method = RequestMethod.POST)
	public ActualVoyageSlotSwapResultBean getActualVoyagefilterListJV(@RequestBody ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		ActualVoyageSlotSwapResultBean actualVoyageResultBean = new ActualVoyageSlotSwapResultBean();
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
		List<ActualVoyageSlotSwapHdrBean> voyageList = new ArrayList<>();
		try {
			actualVoyageList = actualVoyageService.getActualVoyageListJV(actualVoyageHdrBean);
			voyageList = actualVoyageService.getVoyageListJV();
			actualVoyageResultBean.setVoyageList(voyageList);
			actualVoyageResultBean.setActualVoyageList(actualVoyageList);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;

	}

	@RequestMapping(value = "/getActualVoyageViewList", method = RequestMethod.POST)
	public ActualVoyageSlotSwapResultBean getActualVoyageViewList(@RequestBody ActualVoyageSlotSwapHdrBean voyageBean) throws Exception {
		ActualVoyageSlotSwapResultBean actualVoyageResultBean = new ActualVoyageSlotSwapResultBean();
		List<ActualVoyageSlotSwapHdrBean> actualVoyageHdrList = new ArrayList<>();
		List<ActualVoyageSlotSwapDtlBean> actualVoyageDtlList = new ArrayList<>();

		ActualVoyageSlotSwapHdrBean completionDateBean = new ActualVoyageSlotSwapHdrBean();
		try {
			actualVoyageHdrList = actualVoyageService.getActualVoyageHdrList(voyageBean.getVoyageId());
			actualVoyageDtlList = actualVoyageService.getActualVoyageDtlList(voyageBean);
			completionDateBean = actualVoyageService.getCompletionDate(voyageBean.getVoyageId());
			voyageBean.setActualStartDate(actualVoyageHdrList.get(0).getScheduleStartDate());
			// actualVoyageResultBean.setAverageSpeed(actualVoyageService.getAverageSpeed(voyageBean));
			// actualVoyageResultBean.setPrevStartComplDate(actualVoyageService.getStartCompDate(voyageBean.getVoyageId()));
			actualVoyageResultBean.setActualVoyageHdrList(actualVoyageHdrList);
			actualVoyageResultBean.setActualVoyageDtlList(actualVoyageDtlList);
			actualVoyageResultBean.setCompletionDateBean(completionDateBean);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;

	}

	@RequestMapping(value = "/getActualVoyageViewListDF", method = RequestMethod.POST)
	public ActualVoyageSlotSwapResultBean getActualVoyageViewListDF(@RequestBody ActualVoyageSlotSwapHdrBean voyageBean) throws Exception {
		ActualVoyageSlotSwapResultBean actualVoyageResultBean = new ActualVoyageSlotSwapResultBean();
		List<ActualVoyageSlotSwapHdrBean> actualVoyageHdrList = new ArrayList<>();
		List<ActualVoyageSlotSwapDtlBean> actualVoyageDtlList = new ArrayList<>();

		ActualVoyageSlotSwapHdrBean completionDateBean = new ActualVoyageSlotSwapHdrBean();
		try {
			actualVoyageHdrList = actualVoyageService.getActualVoyageHdrList(voyageBean.getVoyageId());
			actualVoyageDtlList = actualVoyageService.getActualVoyageDtlList(voyageBean);
			completionDateBean = actualVoyageService.getCompletionDateDF(voyageBean.getVoyageId());
			voyageBean.setActualStartDate(actualVoyageHdrList.get(0).getScheduleStartDate());
			// actualVoyageResultBean.setAverageSpeed(actualVoyageService.getAverageSpeed(voyageBean));
			actualVoyageResultBean.setActualVoyageHdrList(actualVoyageHdrList);
			// actualVoyageResultBean.setPrevStartComplDate(actualVoyageService.getStartCompDate(voyageBean.getVoyageId()));
			actualVoyageResultBean.setActualVoyageDtlList(actualVoyageDtlList);
			actualVoyageResultBean.setCompletionDateBean(completionDateBean);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;

	}

	@RequestMapping(value = "/getActualVoyageViewListJV", method = RequestMethod.POST)
	public ActualVoyageSlotSwapResultBean getActualVoyageViewListJV(@RequestBody ActualVoyageSlotSwapHdrBean voyageBean) throws Exception {
		ActualVoyageSlotSwapResultBean actualVoyageResultBean = new ActualVoyageSlotSwapResultBean();
		List<ActualVoyageSlotSwapHdrBean> actualVoyageHdrList = new ArrayList<>();
		List<ActualVoyageSlotSwapDtlBean> actualVoyageDtlList = new ArrayList<>();

		ActualVoyageSlotSwapHdrBean completionDateBean = new ActualVoyageSlotSwapHdrBean();
		try {
			actualVoyageHdrList = actualVoyageService.getActualVoyageHdrList(voyageBean.getVoyageId());
			actualVoyageDtlList = actualVoyageService.getActualVoyageDtlList(voyageBean);
			completionDateBean = actualVoyageService.getCompletionDateJV(voyageBean.getVoyageId());
			voyageBean.setActualStartDate(actualVoyageHdrList.get(0).getScheduleStartDate());
			// actualVoyageResultBean.setAverageSpeed(actualVoyageService.getAverageSpeed(voyageBean));
			// actualVoyageResultBean.setPrevStartComplDate(actualVoyageService.getStartCompDate(voyageBean.getVoyageId()));
			actualVoyageResultBean.setActualVoyageHdrList(actualVoyageHdrList);
			actualVoyageResultBean.setActualVoyageDtlList(actualVoyageDtlList);
			actualVoyageResultBean.setCompletionDateBean(completionDateBean);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;

	}

	@RequestMapping(value = "/generateExcel", method = RequestMethod.POST)
	public @ResponseBody ActualVoyageSlotSwapResultBean exportExcel(@RequestBody ActualVoyageSlotSwapResultBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ActualVoyageSlotSwapResultBean reportBuilderResultBean = new ActualVoyageSlotSwapResultBean();
		try {
			actualVoyageService.excellexport(objWholeData, ConfigurationProps.exportFilesPath);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}

	@RequestMapping(value = "/checkVoyageNextPrtSelected")
	public @ResponseBody ActualVoyageSlotSwapResultBean checkVoyageNextPrtSelected(@RequestBody ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws CustomException {
		ActualVoyageSlotSwapResultBean reportBuilderResultBean = new ActualVoyageSlotSwapResultBean(); 
		try {
			reportBuilderResultBean = actualVoyageService.checkVoyageNextPrtSelected(actualVoyageHdrBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}

	@RequestMapping(value = "/closeVoyage")
	public ActualVoyageSlotSwapResultBean closeVoyage(@RequestBody ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		boolean status = false;
		ActualVoyageSlotSwapResultBean rBean = new ActualVoyageSlotSwapResultBean();
		ActualVoyageResultBean checkBean = new ActualVoyageResultBean();
		EstimatesResultBean resultBean = null;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Estimates estimate = new Estimates();
		boolean isSuccess = true;
		BookingSummary bookingSummary = new BookingSummary();
		try {
			ActualVoyageSlotSwapHdrBean objBean = new ActualVoyageSlotSwapHdrBean();
			
			bookingSummary.setVoyageNo(actualVoyageHdrBean.getVoyageId());
			isSuccess = bookingSummaryService.getvoyagecheck(bookingSummary);
			
			if(isSuccess) {

			checkBean = aVService.checkLoadingsAvailable(actualVoyageHdrBean.getVoyageId(),"T");

			if (checkBean.isSuccess()) {

				/*
				 * List<PortTariffDetailsBean> objlist = new
				 * ArrayList<PortTariffDetailsBean>();
				 * PortTariffDetailExcelService.refreshPortTariff(
				 * ConfigurationProps.exportFilesPath,
				 * actualVoyageHdrBean.getVoyageId(),
				 * actualVoyageHdrBean.getVesselCode(), objlist);
				 * PortTariffDetailsService.refreshdata(objlist,
				 * actualVoyageHdrBean.getVoyageId(),
				 * actualVoyageHdrBean.getVesselCode());
				 * agencyTariffDetailsService.refreshData(actualVoyageHdrBean.
				 * getVoyageId());
				 */
				status = actualVoyageService.closeVoyage(actualVoyageHdrBean);
				rBean.setSuccess(status);
				/*
				 * objBean =
				 * actualVoyageService.checkVoyage(actualVoyageHdrBean.
				 * getVoyageId()); String vessel =
				 * actualVoyageService.getvesselFromVoyage(actualVoyageHdrBean.
				 * getVoyageId()); if(objBean.getSaveflag().equals(true)){
				 * resultBean =
				 * estimatesService.getVoyageDetails(actualVoyageHdrBean.
				 * getVoyageId());
				 * resultBean.getEstimates().setCompanyCode("C0001");
				 * resultBean.getEstimates().setVesselOwner(objBean.
				 * getVesselOwner());
				 * resultBean.getEstimates().setVesselOperator(objBean.
				 * getVesselOpr());
				 * resultBean.getEstimates().setVoyageId(actualVoyageHdrBean.
				 * getVoyageId());
				 * resultBean.getEstimates().setVesselCode(vessel);
				 * resultBean.getEstimates().setPortCostList(resultBean.
				 * getPortCostList());
				 * resultBean.getEstimates().setAgencyCostList(resultBean.
				 * getAgencyCostList());
				 * resultBean.getEstimates().setThcCostList(resultBean.
				 * getThcCostList());
				 * resultBean.getEstimates().setSlotCostList(resultBean.
				 * getSlotCostList());
				 * resultBean.getEstimates().setInsuranceCostList(resultBean.
				 * getInsuranceCostList());
				 * resultBean.getEstimates().setChartercostcheck(true);
				 * resultBean.getEstimates().setChartercostcheckap(true);
				 * resultBean.getEstimates().setMisccalcostcheck(true);
				 * resultBean.getEstimates().setMisccalcostcheckap(true);
				 * resultBean.getEstimates().setFuelOilCostcheckap(true);
				 * resultBean.getEstimates().setBunkercostcheck(true);
				 * resultBean.getEstimates().setGasOilCostcheckap(true);
				 * resultBean.getEstimates().setAgentcostcheck(false);
				 * resultBean.getEstimates().setAgentcostcheckap(true);
				 * resultBean.getEstimates().setPortcostcheck(true);
				 * resultBean.getEstimates().setPortcostcheckap(true);
				 * estimatesResultBean =
				 * estimatesService.saveEstimates(resultBean.getEstimates());
				 * objBean =
				 * actualVoyageService.checkVoyage(actualVoyageHdrBean.
				 * getVoyageId());
				 * 
				 * if (isSuccess) {
				 * 
				 * estimate =
				 * estimatesService.editEstimates(userDetails.getUserId(),
				 * objBean.getEstimatecode());
				 * estimate.setVesselOperator(objBean.getVesselOpr());
				 * 
				 * estimate.setChartercostcheck(true);
				 * estimate.setChartercostcheckap(true);
				 * estimate.setMisccalcostcheck(true);
				 * estimate.setMisccalcostcheckap(true);
				 * estimate.setFuelOilCostcheckap(true);
				 * estimate.setBunkercostcheck(true);
				 * estimate.setGasOilCostcheckap(true);
				 * estimate.setAgentcostcheck(false);
				 * estimate.setAgentcostcheckap(true);
				 * estimate.setPortcostcheck(true);
				 * estimate.setPortcostcheckap(true); estimatesResultBean =
				 * estimatesService.approveEstimates(estimate,"Actual Voyage");
				 * 
				 * } }
				 * 
				 * else if (objBean.getApproveflag().equals(true)) { resultBean
				 * = estimatesService.getVoyageDetails(actualVoyageHdrBean.
				 * getVoyageId());
				 * resultBean.getEstimates().setVesselOwner(objBean.
				 * getVesselOwner());
				 * resultBean.getEstimates().setVesselOperator(objBean.
				 * getVesselOpr());
				 * resultBean.getEstimates().setVoyageId(actualVoyageHdrBean.
				 * getVoyageId());
				 * resultBean.getEstimates().setEstimateCode(objBean.
				 * getEstimatecode());
				 * resultBean.getEstimates().setPortCostList(resultBean.
				 * getPortCostList());
				 * resultBean.getEstimates().setAgencyCostList(resultBean.
				 * getAgencyCostList());
				 * resultBean.getEstimates().setThcCostList(resultBean.
				 * getThcCostList());
				 * resultBean.getEstimates().setSlotCostList(resultBean.
				 * getSlotCostList());
				 * resultBean.getEstimates().setInsuranceCostList(resultBean.
				 * getInsuranceCostList());
				 * resultBean.getEstimates().setCompanyCode("C0001");
				 * resultBean.getEstimates().setChartercostcheck(true);
				 * resultBean.getEstimates().setChartercostcheckap(true);
				 * resultBean.getEstimates().setMisccalcostcheck(true);
				 * resultBean.getEstimates().setMisccalcostcheckap(true);
				 * resultBean.getEstimates().setFuelOilCostcheckap(true);
				 * resultBean.getEstimates().setBunkercostcheck(true);
				 * resultBean.getEstimates().setGasOilCostcheckap(true);
				 * resultBean.getEstimates().setAgentcostcheck(false);
				 * resultBean.getEstimates().setAgentcostcheckap(true);
				 * resultBean.getEstimates().setPortcostcheck(true);
				 * resultBean.getEstimates().setPortcostcheckap(true); //
				 * resultBean.getEstimates().setoth estimatesResultBean =
				 * estimatesService.updateEstimates(resultBean.getEstimates());
				 * estimate =
				 * estimatesService.editEstimates(userDetails.getUserId(),
				 * objBean.getEstimatecode());
				 * estimate.setVesselOperator(objBean.getVesselOpr());
				 * 
				 * estimate.setChartercostcheck(true);
				 * estimate.setChartercostcheckap(true);
				 * estimate.setMisccalcostcheck(true);
				 * estimate.setMisccalcostcheckap(true);
				 * estimate.setFuelOilCostcheckap(true);
				 * estimate.setBunkercostcheck(true);
				 * estimate.setGasOilCostcheckap(true);
				 * estimate.setAgentcostcheck(false);
				 * estimate.setAgentcostcheckap(true);
				 * estimate.setPortcostcheck(true);
				 * estimate.setPortcostcheckap(true); estimatesResultBean =
				 * estimatesService.approveEstimates(estimate,"Actual Voyage");
				 * 
				 * } else if(objBean.getApprovethirdpartyflag().equals(true)){
				 * resultBean =
				 * estimatesService.getVoyageDetails(actualVoyageHdrBean.
				 * getVoyageId());
				 * 
				 * resultBean.getEstimates().setVesselOwner(objBean.
				 * getVesselOwner());
				 * resultBean.getEstimates().setVesselOperator(objBean.
				 * getVesselOpr());
				 * resultBean.getEstimates().setVoyageId(actualVoyageHdrBean.
				 * getVoyageId());
				 * 
				 * estimatesResultBean =
				 * estimatesService.approveThirdPartyEstimates(resultBean.
				 * getEstimates(),"");
				 * 
				 * }
				 * 
				 * else if(objBean.getSavethirdpartyflag().equals(true)){
				 * resultBean =
				 * estimatesService.getVoyageDetails(actualVoyageHdrBean.
				 * getVoyageId());
				 * 
				 * estimatesResultBean =
				 * estimatesService.saveThirdPartyEstimates(resultBean.
				 * getEstimates()); if (isSuccess) { estimatesResultBean =
				 * estimatesService.approveThirdPartyEstimates(resultBean.
				 * getEstimates(),""); } }
				 */
			} else {
				rBean.setSuccess(checkBean.isSuccess());
				rBean.setMessage(checkBean.getErrorMessage());
			}
			
			} else {
				rBean.setSuccess(isSuccess);
				rBean.setMessage("Port Sequences are not matching with the Booking and Loadings! Voyage cannot be closed");
			}
		} catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	@RequestMapping(value = "/closeVoyageDF")
	public ActualVoyageSlotSwapResultBean closeVoyageDF(@RequestBody ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		boolean status = false;
		ActualVoyageSlotSwapResultBean rBean = new ActualVoyageSlotSwapResultBean();
		ActualVoyageResultBean checkBean = new ActualVoyageResultBean();
		EstimatesResultBean resultBean = null;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Estimates estimate = new Estimates();
		boolean isSuccess = true;
		BookingSummary bookingSummary = new BookingSummary();
		try {
			ActualVoyageSlotSwapHdrBean objBean = new ActualVoyageSlotSwapHdrBean();

			bookingSummary.setVoyageNo(actualVoyageHdrBean.getVoyageId());
			isSuccess = bookingSummaryService.getvoyagecheck(bookingSummary);
			
			if(isSuccess) {
			checkBean = aVService.checkLoadingsAvailable(actualVoyageHdrBean.getVoyageId(),"T");

			if (checkBean.isSuccess()) {

				status = actualVoyageService.closeVoyageDF(actualVoyageHdrBean);
				rBean.setSuccess(status);

			} else {
				rBean.setSuccess(checkBean.isSuccess());
				rBean.setMessage(checkBean.getErrorMessage());
			}
			
			} else {
				rBean.setSuccess(isSuccess);
				rBean.setMessage("Port Sequences are not matching with the Booking and Loadings! Voyage cannot be closed");
			}

		} catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	@RequestMapping(value = "/closeVoyageJV")
	public ActualVoyageSlotSwapResultBean closeVoyageJV(@RequestBody ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		boolean status = false;
		ActualVoyageSlotSwapResultBean rBean = new ActualVoyageSlotSwapResultBean();
		ActualVoyageResultBean checkBean = new ActualVoyageResultBean();
		EstimatesResultBean resultBean = null;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Estimates estimate = new Estimates();
		boolean isSuccess = true;
		BookingSummary bookingSummary = new BookingSummary();
		try {
			ActualVoyageSlotSwapHdrBean objBean = new ActualVoyageSlotSwapHdrBean();

			bookingSummary.setVoyageNo(actualVoyageHdrBean.getVoyageId());
			isSuccess = bookingSummaryService.getvoyagecheck(bookingSummary);
			
			if(isSuccess) {
			checkBean = aVService.checkLoadingsAvailable(actualVoyageHdrBean.getVoyageId(),"T");

			if (checkBean.isSuccess()) {
				
				status = actualVoyageService.closeVoyageJV(actualVoyageHdrBean);
				rBean.setSuccess(status);

			} else {
				rBean.setSuccess(checkBean.isSuccess());
				rBean.setMessage(checkBean.getErrorMessage());
			}
			
			} else {
				rBean.setSuccess(isSuccess);
				rBean.setMessage("Port Sequences are not matching with the Booking and Loadings! Voyage cannot be closed");
			}
		} catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	@RequestMapping(value = "/getActualVoyageListfordash", method = RequestMethod.POST)
	public ActualVoyageSlotSwapResultBean getActualVoyageListfordash() throws Exception {
		ActualVoyageSlotSwapResultBean actualVoyageResultBean = new ActualVoyageSlotSwapResultBean();
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
		try {
			String vayageId = "";
			actualVoyageList = actualVoyageService.getActualVoyageListfordash(vayageId);
			actualVoyageResultBean.setGetActualVoyageListfordash(actualVoyageList);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;

	}

	// @RequestMapping(value = "/getActualVoyagecopyList", method =
	// RequestMethod.POST)
	// public ActualVoyageSlotSwapResultBean getActualVoyagecopyList() throws
	// Exception {
	// ActualVoyageSlotSwapResultBean actualVoyageResultBean = new
	// ActualVoyageSlotSwapResultBean();
	// List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
	// try {
	// String vayageId ="";
	// actualVoyageList = actualVoyageService.getActualVoyagecopyList();
	// actualVoyageResultBean.setGetActualVoyagecopyList(actualVoyageList);
	// } catch (Exception e) {
	// //LOGGER.error("Error", e);
	// throw new CustomException();
	// }
	// return actualVoyageResultBean;
	//
	// }

	@RequestMapping("/saveassignVoyage")
	public @ResponseBody ActualVoyageSlotSwapResultBean save(@RequestBody ActualVoyageSlotSwapHdrBean bean) throws CustomException {

		ActualVoyageSlotSwapResultBean ResultBean;

		try {

			ResultBean = new ActualVoyageSlotSwapResultBean();

			ResultBean = actualVoyageService.save(bean);

		} catch (Exception e) {

			throw new CustomException();
		}

		return ResultBean;

	}

	@RequestMapping(value = "/getActualVoyageDashBoard", method = RequestMethod.POST)
	public ActualVoyageSlotSwapResultBean getActualVoyageDashBoard() throws Exception {
		ActualVoyageSlotSwapResultBean actualVoyageResultBean = new ActualVoyageSlotSwapResultBean();
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
		try {
			String vayageId = "";
			actualVoyageList = actualVoyageService.getActualVoyageDashBoard();
			actualVoyageResultBean.setGetActualVoyagecopyList(actualVoyageList);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;

	}

	@RequestMapping(value = "/getActualVoyageListDFP", method = RequestMethod.POST)
	public ActualVoyageSlotSwapResultBean getActualVoyageListDFP(@RequestBody ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		ActualVoyageSlotSwapResultBean actualVoyageResultBean = new ActualVoyageSlotSwapResultBean();
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
		List<ActualVoyageSlotSwapHdrBean> voyageList = new ArrayList<>();
		try {
			actualVoyageList = actualVoyageService.getActualVoyageListDFP(actualVoyageHdrBean.getVoyageId());
			voyageList = actualVoyageService.getVoyageListDFP();
			actualVoyageResultBean.setVoyageList(voyageList);
			actualVoyageResultBean.setActualVoyageList(actualVoyageList);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F3791", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return actualVoyageResultBean;

	}

	@RequestMapping(value = "/getActualVoyagefilterListDFP", method = RequestMethod.POST)
	public ActualVoyageSlotSwapResultBean getActualVoyagefilterListDFP(@RequestBody ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		ActualVoyageSlotSwapResultBean actualVoyageResultBean = new ActualVoyageSlotSwapResultBean();
		List<ActualVoyageSlotSwapHdrBean> actualVoyageList = new ArrayList<>();
		List<ActualVoyageSlotSwapHdrBean> voyageList = new ArrayList<>();
		try {
			actualVoyageList = actualVoyageService.getActualVoyageListDFP(actualVoyageHdrBean);
			voyageList = actualVoyageService.getVoyageListDFP();
			actualVoyageResultBean.setVoyageList(voyageList);
			actualVoyageResultBean.setActualVoyageList(actualVoyageList);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;

	}

	@RequestMapping(value = "/getActualVoyageViewListDFP", method = RequestMethod.POST)
	public ActualVoyageSlotSwapResultBean getActualVoyageViewListDFP(@RequestBody ActualVoyageSlotSwapHdrBean voyageBean) throws Exception {
		ActualVoyageSlotSwapResultBean actualVoyageResultBean = new ActualVoyageSlotSwapResultBean();
		List<ActualVoyageSlotSwapHdrBean> actualVoyageHdrList = new ArrayList<>();
		List<ActualVoyageSlotSwapDtlBean> actualVoyageDtlList = new ArrayList<>();

		ActualVoyageSlotSwapHdrBean completionDateBean = new ActualVoyageSlotSwapHdrBean();
		try {
			actualVoyageHdrList = actualVoyageService.getActualVoyageHdrList(voyageBean.getVoyageId());
			actualVoyageDtlList = actualVoyageService.getActualVoyageDtlList(voyageBean);
			completionDateBean = actualVoyageService.getCompletionDateDFP(voyageBean.getVoyageId());
			voyageBean.setActualStartDate(actualVoyageHdrList.get(0).getScheduleStartDate());
			// actualVoyageResultBean.setAverageSpeed(actualVoyageService.getAverageSpeed(voyageBean));
			actualVoyageResultBean.setActualVoyageHdrList(actualVoyageHdrList);
			// actualVoyageResultBean.setPrevStartComplDate(actualVoyageService.getStartCompDate(voyageBean.getVoyageId()));
			actualVoyageResultBean.setActualVoyageDtlList(actualVoyageDtlList);
			actualVoyageResultBean.setCompletionDateBean(completionDateBean);
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			throw new CustomException();
		}
		return actualVoyageResultBean;

	}

	@RequestMapping(value = "/closeVoyageDFP")
	public ActualVoyageSlotSwapResultBean closeVoyageDFP(@RequestBody ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception {
		boolean status = false;
		ActualVoyageSlotSwapResultBean rBean = new ActualVoyageSlotSwapResultBean();
		ActualVoyageResultBean checkBean = new ActualVoyageResultBean();
		EstimatesResultBean resultBean = null;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Estimates estimate = new Estimates();
		boolean isSuccess = true;
		BookingSummary bookingSummary = new BookingSummary();
		try {
			ActualVoyageSlotSwapHdrBean objBean = new ActualVoyageSlotSwapHdrBean();

			bookingSummary.setVoyageNo(actualVoyageHdrBean.getVoyageId());
			isSuccess = bookingSummaryService.getvoyagecheck(bookingSummary);
			
			if(isSuccess) {
			checkBean = aVService.checkLoadingsAvailable(actualVoyageHdrBean.getVoyageId(),"T");

			if (checkBean.isSuccess()) {

				status = actualVoyageService.closeVoyageDFP(actualVoyageHdrBean);
				rBean.setSuccess(status);

			} else {
				rBean.setSuccess(checkBean.isSuccess());
				rBean.setMessage(checkBean.getErrorMessage());
			}
			
			} else {
				rBean.setSuccess(isSuccess);
				rBean.setMessage("Port Sequences are not matching with the Booking and Loadings! Voyage cannot be closed");
			}
		} catch (Exception e) {
			e.printStackTrace();
			rBean.setSuccess(false);
		}
		return rBean;
	}

	@RequestMapping(value = "/generateExcelDFP", method = RequestMethod.POST)
	public @ResponseBody ActualVoyageSlotSwapResultBean exportExcelDFP(@RequestBody ActualVoyageSlotSwapResultBean objWholeData, HttpServletRequest request,
			HttpServletResponse response) throws CustomException {
		ActualVoyageSlotSwapResultBean reportBuilderResultBean = new ActualVoyageSlotSwapResultBean();
		try {
			actualVoyageService.excellexportDFP(objWholeData, ConfigurationProps.exportFilesPath);
			reportBuilderResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return reportBuilderResultBean;
	}

}