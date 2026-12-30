package com.feedertech.finance.controlscreen.estimates;

import com.feedertech.common.util.FileNameUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
/*import com.feedertech.core.util.CustomException;*/
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailResultBean;
import com.feedertech.finance.controlscreen.tariff.agencytariffdetail.AgencyTariffDetailService;
import com.feedertech.finance.transaction.approvals.agentCorrection.AgentCorrectionResultBean;
import com.feedertech.master.agencytariffmaster.AgencyTariffMasterBean;
import com.feedertech.master.agencytariffmaster.AgencyTariffMasterResultBean;
import com.feedertech.master.user.UserDetail;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailExcelService;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsBean;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsQueryUtil;
import com.feedertech.salesmktg.porttariffDetails.PortTariffDetailsService;

@RestController
@RequestMapping(value = "app/estimates")
public class EstimatesController {

	//private final static Logger LOGGER = LoggerFactory.getLogger(EstimatesController.class);
	
	@Value("${export.files.absolutePath}")
	private String local;

	@Autowired
	private EstimatesService estimatesService;
	
	@Autowired
	private PortTariffDetailExcelService portTariffDetailExcelService;
	
	@Autowired
	AgencyTariffDetailService agencyTariffDetailsService;
	
	@Autowired
	PortTariffDetailsService portTariffDetailsService;
	
	@Autowired
	JdbcTemplate jdbcTemplate;

	@RequestMapping(value = "/list", method = RequestMethod.POST)
	public EstimatesResultBean estimatesList() throws CustomException {
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			estimatesResultBean = estimatesService.getEstimatesList();
			estimatesResultBean.setSuccess(true);
		} catch (CustomException e) {
			estimatesResultBean.setMessage(e.getMessage());
		}
		return estimatesResultBean;
	}
	
	@RequestMapping(value = "/JVlist", method = RequestMethod.POST)
	public EstimatesResultBean getJVList() throws CustomException {
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			estimatesResultBean = estimatesService.getJVList();
			estimatesResultBean.setSuccess(true);
		} catch (CustomException e) {
			estimatesResultBean.setMessage(e.getMessage());
		}
		return estimatesResultBean;
	}
	
	@RequestMapping(value = "/thirdPartyList", method = RequestMethod.POST)
	public EstimatesResultBean estimatesThirdPartyList() throws CustomException {
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			estimatesResultBean = estimatesService.getEstimatesThirdPartyList();
			estimatesResultBean.setSuccess(true);
		} catch (CustomException e) {
			estimatesResultBean.setMessage(e.getMessage());
		}
		return estimatesResultBean;
	}

	@RequestMapping(value = "/add", method = RequestMethod.POST)
	public EstimatesResultBean addEstimate() throws CustomException {
		EstimatesResultBean resultBean = new EstimatesResultBean();
		try {
			List<SelectivityBean> currencyList = estimatesService.getCurrencyList();
			List<SelectivityBean> companyList = estimatesService.getCompanyList();
			resultBean = estimatesService.getVesselList();
			resultBean.setCurrencyList(currencyList);
			resultBean.setCompanyList(companyList);
			resultBean.setSuccess(true);
		} catch (CustomException e) {
			resultBean.setMessage(e.getMessage());
		}
		return resultBean;
	}

	@RequestMapping("/voyage")
	public @ResponseBody EstimatesResultBean getVoyageList(@RequestBody String vesselCode) {
		EstimatesResultBean resultBean = null;
		try {
			resultBean = estimatesService.getVoyageList(vesselCode);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			resultBean.setMessage(e.getMessage());
		}
		return resultBean;
	}

	@RequestMapping("/port")
	public @ResponseBody List<SelectivityBean> getVoyagePort(@RequestBody String voyage) {
		List<SelectivityBean> portList = null;
		try {
			portList = estimatesService.getVoyagePort(voyage);
		} catch (Exception e) {
			System.out.println(e);
		}
		return portList;
	}

	@RequestMapping("/voyagedetailsNew1")
	public @ResponseBody EstimatesResultBean voyagedetailsNew1( @RequestParam("voyageId") String voyageId, 
			@RequestParam("isEdit") boolean isEdit, @RequestParam("estimateCode") String estimateCode) {
		EstimatesResultBean resultBean = null;
		try {
			String vesselCode=estimatesService.getVesselDetails(voyageId);
 			try{
 				List<PortTariffDetailsBean> objlist=new ArrayList<>();
				//portTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, voyageId, vesselCode, objlist);
				//portTariffDetailsService.refreshdata(objlist,vesselCode, voyageId);
				}catch(Exception e){
					
				}
			resultBean = estimatesService.voyagedetailsNew1(voyageId,isEdit,estimateCode);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			resultBean.setMessage(e.getMessage());
		}
		return resultBean;
	}
	
	@RequestMapping("/voyagedetails")
	public @ResponseBody EstimatesResultBean getVoyageDetails(@RequestBody String voyageId) {
		EstimatesResultBean resultBean = null;
		try {
			String vesselCode=estimatesService.getVesselDetails(voyageId);
 			try{
 				List<PortTariffDetailsBean> objlist=new ArrayList<>();
				//portTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, voyageId, vesselCode, objlist);
				//portTariffDetailsService.refreshdata(objlist,vesselCode, voyageId);
				}catch(Exception e){
					
				}
			resultBean = estimatesService.getVoyageDetails(voyageId);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			resultBean.setMessage(e.getMessage());
		}
		return resultBean;
	}
	
	
	@RequestMapping("/voyageHeaderdetails")
	public @ResponseBody EstimatesResultBean voyageHeaderdetails(@RequestBody String voyageId) {
		EstimatesResultBean resultBean = null;
		try {
			String vesselCode=estimatesService.getVesselDetails(voyageId);
 			try{
 				List<PortTariffDetailsBean> objlist=new ArrayList<>();
				
				}catch(Exception e){
					
				}
			resultBean = estimatesService.voyageHeaderdetails(voyageId);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			resultBean.setMessage(e.getMessage());
		}
		return resultBean;
	}
	
	
	@RequestMapping("/voyagedetailsView")
	public @ResponseBody EstimatesResultBean getVoyageDetailsView( @RequestParam("voyageId") String voyageId, 
			@RequestParam("isEdit") boolean isEdit, @RequestParam("estimateCode") String estimateCode) {
		EstimatesResultBean resultBean = null;
		try {
			String vesselCode=estimatesService.getVesselDetails(voyageId);
 			try{
 				List<PortTariffDetailsBean> objlist=new ArrayList<>();
				//portTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, voyageId, vesselCode, objlist);
				//portTariffDetailsService.refreshdata(objlist,vesselCode, voyageId);
				}catch(Exception e){
					
				}
			resultBean = estimatesService.getVoyageDetailsView(voyageId,isEdit,estimateCode);
			resultBean.setSuccess(true);
		} catch (Exception e) {
			resultBean.setMessage(e.getMessage());
		}
		return resultBean;
	}

	@RequestMapping(value = "/getVoyagePortCost", method = RequestMethod.POST)
	public @ResponseBody EstimatesResultBean getVoyagePortCost(@RequestBody String voyage) throws CustomException {
		boolean isSuccess = false;
		EstimatesResultBean estimatesResultBean = null;
		try {
			estimatesResultBean = estimatesService.getPortPerformanceCost(voyage);
			estimatesResultBean.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;
	}
	
	@RequestMapping(value = "/getSlotCostDtl", method = RequestMethod.POST)
	public @ResponseBody EstimatesResultBean getSlotCostDtl(@RequestBody Estimates estimatesObj) throws CustomException {
		boolean isSuccess = false;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			List<EstimatesSlotDtl> slotCostDtlList = estimatesService.getSlotCostDtl(estimatesObj);
			EstimatesSlotDtl estimatesSlotDtl=new EstimatesSlotDtl();		
			for(EstimatesSlotDtl slotDtl:slotCostDtlList){
				estimatesSlotDtl.setM20(estimatesSlotDtl.getM20()+slotDtl.getM20());
				estimatesSlotDtl.setM40(estimatesSlotDtl.getM40()+slotDtl.getM40());
				estimatesSlotDtl.setM45(estimatesSlotDtl.getM45()+slotDtl.getM45());
				estimatesSlotDtl.setD20(estimatesSlotDtl.getD20()+slotDtl.getD20());
				estimatesSlotDtl.setD40(estimatesSlotDtl.getD40()+slotDtl.getD40());
				estimatesSlotDtl.setD45(estimatesSlotDtl.getD45()+slotDtl.getD45());
				estimatesSlotDtl.setR20(estimatesSlotDtl.getR20()+slotDtl.getR20());
				estimatesSlotDtl.setR40(estimatesSlotDtl.getR40()+slotDtl.getR40());
				estimatesSlotDtl.setOOG20(estimatesSlotDtl.getOOG20()+slotDtl.getOOG20());
				estimatesSlotDtl.setOOG40(estimatesSlotDtl.getOOG40()+slotDtl.getOOG40());
				estimatesSlotDtl.setrI20(estimatesSlotDtl.getrI20()+slotDtl.getrI20());
				estimatesSlotDtl.setrI40(estimatesSlotDtl.getrI40()+slotDtl.getrI40());
				estimatesSlotDtl.setFlexi20(estimatesSlotDtl.getFlexi20()+slotDtl.getFlexi20());
				estimatesSlotDtl.setFlexi40(estimatesSlotDtl.getFlexi40()+slotDtl.getFlexi40());
				estimatesSlotDtl.setIm20(estimatesSlotDtl.getIm20()+slotDtl.getIm20());
				estimatesSlotDtl.setIm40(estimatesSlotDtl.getIm40()+slotDtl.getIm40());
				
				estimatesSlotDtl.setM20Rate(estimatesSlotDtl.getM20Rate()+slotDtl.getM20Rate());
				estimatesSlotDtl.setM40Rate(estimatesSlotDtl.getM40Rate()+slotDtl.getM40Rate());
				estimatesSlotDtl.setM45Rate(estimatesSlotDtl.getM45Rate()+slotDtl.getM45Rate());
				estimatesSlotDtl.setD20Rate(estimatesSlotDtl.getD20Rate()+slotDtl.getD20Rate());
				estimatesSlotDtl.setD40Rate(estimatesSlotDtl.getD40Rate()+slotDtl.getD40Rate());
				estimatesSlotDtl.setD45Rate(estimatesSlotDtl.getD45Rate()+slotDtl.getD45Rate());
				estimatesSlotDtl.setR20Rate(estimatesSlotDtl.getR20Rate()+slotDtl.getR20Rate());
				estimatesSlotDtl.setR40Rate(estimatesSlotDtl.getR40Rate()+slotDtl.getR40Rate());
				estimatesSlotDtl.setOOG20Rate(estimatesSlotDtl.getOOG20Rate()+slotDtl.getOOG20Rate());
				estimatesSlotDtl.setOOG40Rate(estimatesSlotDtl.getOOG40Rate()+slotDtl.getOOG40Rate());
				estimatesSlotDtl.setrI20Rate(estimatesSlotDtl.getrI20Rate()+slotDtl.getrI20Rate());
				estimatesSlotDtl.setrI40Rate(estimatesSlotDtl.getrI40Rate()+slotDtl.getrI40Rate());
				estimatesSlotDtl.setTotalCost(estimatesSlotDtl.getTotalCost()+slotDtl.getTotalCost());
				estimatesSlotDtl.setRev(estimatesSlotDtl.getRev()+slotDtl.getRev());
				estimatesSlotDtl.setRebate(estimatesSlotDtl.getRebate()+slotDtl.getRebate());
				
			}
			estimatesResultBean.setSlotCostDtl(estimatesSlotDtl);
			estimatesResultBean.setSlotCostDtlList(slotCostDtlList);
			estimatesResultBean.setSuccess(true);
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;
	}
	
	@RequestMapping(value = "/getAmount", method = RequestMethod.POST)
	public @ResponseBody EstimatesResultBean getAmount(@RequestBody Estimates estimatesObj) throws CustomException {
		boolean isSuccess = false;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			
			estimatesResultBean  = estimatesService.getAmount(estimatesObj);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;
	}
		
	@RequestMapping(value = "/getSlotCostDtl1", method = RequestMethod.POST)
	public @ResponseBody EstimatesResultBean getSlotCostDtl1(@RequestBody Estimates estimatesObj) throws CustomException {
		boolean isSuccess = false;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			List<EstimatesSlotDtl> slotCostDtlList = estimatesService.getSlotCostDtl1(estimatesObj);
			EstimatesSlotDtl estimatesSlotDtl=new EstimatesSlotDtl();		
			for(EstimatesSlotDtl slotDtl:slotCostDtlList){
				estimatesSlotDtl.setM20(estimatesSlotDtl.getM20()+slotDtl.getM20());
				estimatesSlotDtl.setM40(estimatesSlotDtl.getM40()+slotDtl.getM40());
				estimatesSlotDtl.setM45(estimatesSlotDtl.getM45()+slotDtl.getM45());
				estimatesSlotDtl.setD20(estimatesSlotDtl.getD20()+slotDtl.getD20());
				estimatesSlotDtl.setD40(estimatesSlotDtl.getD40()+slotDtl.getD40());
				estimatesSlotDtl.setD45(estimatesSlotDtl.getD45()+slotDtl.getD45());
				estimatesSlotDtl.setR20(estimatesSlotDtl.getR20()+slotDtl.getR20());
				estimatesSlotDtl.setR40(estimatesSlotDtl.getR40()+slotDtl.getR40());
				estimatesSlotDtl.setOOG20(estimatesSlotDtl.getOOG20()+slotDtl.getOOG20());
				estimatesSlotDtl.setOOG40(estimatesSlotDtl.getOOG40()+slotDtl.getOOG40());
				estimatesSlotDtl.setrI20(estimatesSlotDtl.getrI20()+slotDtl.getrI20());
				estimatesSlotDtl.setrI40(estimatesSlotDtl.getrI40()+slotDtl.getrI40());
				estimatesSlotDtl.setFlexi20(estimatesSlotDtl.getFlexi20()+slotDtl.getFlexi20());
				estimatesSlotDtl.setFlexi40(estimatesSlotDtl.getFlexi40()+slotDtl.getFlexi40());
				estimatesSlotDtl.setIm20(estimatesSlotDtl.getIm20()+slotDtl.getIm20());
				estimatesSlotDtl.setIm40(estimatesSlotDtl.getIm40()+slotDtl.getIm40());
				
				estimatesSlotDtl.setM20Rate(estimatesSlotDtl.getM20Rate()+slotDtl.getM20Rate());
				estimatesSlotDtl.setM40Rate(estimatesSlotDtl.getM40Rate()+slotDtl.getM40Rate());
				estimatesSlotDtl.setM45Rate(estimatesSlotDtl.getM45Rate()+slotDtl.getM45Rate());
				estimatesSlotDtl.setD20Rate(estimatesSlotDtl.getD20Rate()+slotDtl.getD20Rate());
				estimatesSlotDtl.setD40Rate(estimatesSlotDtl.getD40Rate()+slotDtl.getD40Rate());
				estimatesSlotDtl.setD45Rate(estimatesSlotDtl.getD45Rate()+slotDtl.getD45Rate());
				estimatesSlotDtl.setR20Rate(estimatesSlotDtl.getR20Rate()+slotDtl.getR20Rate());
				estimatesSlotDtl.setR40Rate(estimatesSlotDtl.getR40Rate()+slotDtl.getR40Rate());
				estimatesSlotDtl.setOOG20Rate(estimatesSlotDtl.getOOG20Rate()+slotDtl.getOOG20Rate());
				estimatesSlotDtl.setOOG40Rate(estimatesSlotDtl.getOOG40Rate()+slotDtl.getOOG40Rate());
				estimatesSlotDtl.setrI20Rate(estimatesSlotDtl.getrI20Rate()+slotDtl.getrI20Rate());
				estimatesSlotDtl.setrI40Rate(estimatesSlotDtl.getrI40Rate()+slotDtl.getrI40Rate());
				estimatesSlotDtl.setTotalCost(estimatesSlotDtl.getTotalCost()+slotDtl.getTotalCost());
				estimatesSlotDtl.setRev(estimatesSlotDtl.getRev()+slotDtl.getRev());
				estimatesSlotDtl.setRebate(estimatesSlotDtl.getRebate()+slotDtl.getRebate());
				
			}
			estimatesResultBean.setSlotCostDtl(estimatesSlotDtl);
			estimatesResultBean.setSlotCostDtlList(slotCostDtlList);
			estimatesResultBean.setSuccess(true);
			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;
	}
	
	@RequestMapping(value = "/slotcostExcel", method = RequestMethod.POST)
	public @ResponseBody EstimatesResultBean slotcostExcel(@RequestBody Estimates estimatesObj) throws CustomException {
		boolean isSuccess = false;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			estimatesResultBean = estimatesService.slotcostExcel(estimatesObj);
			if (isSuccess) {
				estimatesResultBean.setMessage("Export Successfully!");
			} else {
				estimatesResultBean.setMessage("");
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;
	}

	@RequestMapping("/save")
	public @ResponseBody EstimatesResultBean saveEstimates(@RequestBody Estimates estimatesObj) throws CustomException {
		boolean isSuccess = false;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			estimatesResultBean = estimatesService.saveEstimates(estimatesObj);
			if (estimatesResultBean.isSuccess()) {
				if(!estimatesResultBean.getMessage().equalsIgnoreCase(""))
				estimatesResultBean.setMessage("Estimates saved successfully! "+estimatesResultBean.getMessage() + " - " + estimatesResultBean.getCode());
				else
				estimatesResultBean.setMessage("Estimates saved successfully! - " + estimatesResultBean.getCode());	
			} else {
				if(!estimatesResultBean.getMessage().equalsIgnoreCase(""))
				estimatesResultBean.setMessage("Estimates not saved ! "+estimatesResultBean.getMessage());
					else
				estimatesResultBean.setMessage("Estimates not saved !");
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;
	}
	
	@RequestMapping(value = "/saveThirdParty", method = RequestMethod.POST)
	public @ResponseBody EstimatesResultBean saveThirdPartyEstimates(@RequestBody Estimates estimatesObj) throws CustomException {
		boolean isSuccess = false;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			estimatesResultBean = estimatesService.saveThirdPartyEstimates(estimatesObj);
			if (isSuccess) {
				estimatesResultBean.setMessage("Estimates saved successfully! - " + estimatesResultBean.getCode());
			} else {
				estimatesResultBean.setMessage("Estimates not saved !");
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;
	}

	@RequestMapping(value = "/approve", method = RequestMethod.POST)
	public @ResponseBody EstimatesResultBean approveEstimates(@RequestBody Estimates estimatesObj) throws CustomException {
		boolean isSuccess = false;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			estimatesResultBean = estimatesService.approveEstimates(estimatesObj,"");
			if (estimatesResultBean.isSuccess()) {
				if(!estimatesResultBean.getMessage().equalsIgnoreCase(""))
					estimatesResultBean.setMessage("Estimates Approved successfully! "+estimatesResultBean.getMessage() + " - " + estimatesResultBean.getCode());
					else
				estimatesResultBean.setMessage("Estimates Approved successfully! - " + estimatesResultBean.getCode());
			} else {
				if(!estimatesResultBean.getMessage().equalsIgnoreCase(""))
					estimatesResultBean.setMessage("Estimates not Approved! "+estimatesResultBean.getMessage());
					else
				  estimatesResultBean.setMessage("Estimates not Approved !");
			}
		} catch (Exception e) {
			e.printStackTrace();
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;
	}


	@RequestMapping(value = "/approveThirdParty", method = RequestMethod.POST)
	public @ResponseBody EstimatesResultBean approveThirdPartyEstimates(@RequestBody Estimates estimatesObj) throws CustomException {
		boolean isSuccess = false;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			estimatesResultBean = estimatesService.approveThirdPartyEstimates(estimatesObj,"");
			if (isSuccess) {
				estimatesResultBean.setMessage("Estimates Approved successfully! - " + estimatesResultBean.getCode());
			} else {
				estimatesResultBean.setMessage("Estimates not Approved !");
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;
	}

	
	@RequestMapping(value = "/updateThirdParty", method = RequestMethod.POST)
	public @ResponseBody EstimatesResultBean updateThirdPartyEstimates(@RequestBody Estimates estimatesObj) throws CustomException {
		boolean isSuccess = false;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			estimatesResultBean = estimatesService.updateThirdPartyEstimates(estimatesObj);
			if (isSuccess) {
				estimatesResultBean.setMessage("Estimates Update successfully! - " + estimatesResultBean.getCode());
			} else {
				estimatesResultBean.setMessage("Estimates not Updated !");
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;
	}
	@RequestMapping(value = "/update", method = RequestMethod.POST)
	public @ResponseBody EstimatesResultBean updateEstimates(@RequestBody Estimates estimatesObj) throws CustomException {
		boolean isSuccess = false; 
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			estimatesResultBean = estimatesService.updateEstimates(estimatesObj);
			if (estimatesResultBean.isSuccess()) {
				if(!estimatesResultBean.getMessage().equalsIgnoreCase(""))
			    estimatesResultBean.setMessage("Estimates Updated successfully! "+estimatesResultBean.getMessage() + " - " + estimatesResultBean.getCode());
					else
				estimatesResultBean.setMessage("Estimates Updated successfully! - " + estimatesResultBean.getCode());
			} else {
				
				if(!estimatesResultBean.getMessage().equalsIgnoreCase(""))
				    estimatesResultBean.setMessage("Estimates not Updated ! "+estimatesResultBean.getMessage());
						else
				    estimatesResultBean.setMessage("Estimates not Updated !");
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;
	}
	@RequestMapping("/edit")
	public @ResponseBody EstimatesResultBean editEstimates(@RequestParam("estimateCode") String estimateCode) throws CustomException {
		EstimatesResultBean objEstimatesResultBean = new EstimatesResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			
			try{
				//Estimates estimate1 = 	estimatesService.getVoyageCode(estimateCode);
			List<PortTariffDetailsBean> objlist=new ArrayList<>();
 		//	portTariffDetailExcelService.refreshPortTariff(ConfigurationProps.exportFilesPath, estimate1.getVoyageId(), estimate1.getVesselCode(), objlist);
 		//	portTariffDetailsService.refreshdata(objlist,estimate1.getVesselCode(), estimate1.getVoyageId());
			}catch(Exception e){
				
			}
			System.out.println("estimate code=" + estimateCode);
			Estimates estimate = estimatesService.editEstimates(userId, estimateCode);
			System.out.println("estimate controller edit=");
			System.out.println(estimate.getCharterHireCost());
			System.out.println(estimate.getFuelOilCost());
			System.out.println(estimate.getGasOilCost());
			System.out.println(estimate.getVlsfoCost());
			System.out.println(estimate.getLsmgoCost());
			System.out.println(estimate.getPortCost());
			System.out.println(estimate.getAgencyCost());
			if (estimate.getVoyageId().equalsIgnoreCase("MAJD-2304") || estimate.getVoyageId().equalsIgnoreCase("VBHUM-02252")
					|| estimate.getVoyageId().equalsIgnoreCase("APOD-02250") || estimate.getVoyageId().equalsIgnoreCase("HBHU-02249")
					|| estimate.getVoyageId().equalsIgnoreCase("NDED-2307")) {
				estimate.setAudiCalCost(12.00);
				estimate.setAudiCalCostRemarks("AUDIT COST FOR - " + estimate.getVoyageId());
			}
			System.out.println(estimate.getAudiCalCost());


			objEstimatesResultBean.setEstimates(estimate);
			objEstimatesResultBean.setSuccess(true);
		} catch (Exception e) {
			objEstimatesResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return objEstimatesResultBean;
	}
	
	@RequestMapping("/view")
	public @ResponseBody EstimatesResultBean viewEstimates(@RequestParam("estimateCode") String estimateCode) throws CustomException {
		EstimatesResultBean objEstimatesResultBean = new EstimatesResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			System.out.println("estimate code=" + estimateCode);
			Estimates estimate = estimatesService.viewEstimates(userId, estimateCode);
			System.out.println("estimate controller edit=");
			System.out.println(estimate.getCharterHireCost());
			System.out.println(estimate.getFuelOilCost());
			System.out.println(estimate.getGasOilCost());
			System.out.println(estimate.getVlsfoCost());
			System.out.println(estimate.getLsmgoCost());
			System.out.println(estimate.getPortCost());
			System.out.println(estimate.getAgencyCost());

			objEstimatesResultBean.setEstimates(estimate);
			objEstimatesResultBean.setSuccess(true);
		} catch (Exception e) {
			objEstimatesResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			e.printStackTrace();
		}
		return objEstimatesResultBean;
	}
	
	
	@RequestMapping("/viewNew")
	public @ResponseBody EstimatesResultBean viewEstimatesNew(@RequestParam("estimateCode") String estimateCode) throws CustomException {
		EstimatesResultBean objEstimatesResultBean = new EstimatesResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			System.out.println("estimate code=" + estimateCode);
			Estimates estimate = estimatesService.viewEstimatesNew(userId, estimateCode);
			System.out.println("estimate controller edit=");
			System.out.println(estimate.getCharterHireCost());
			System.out.println(estimate.getFuelOilCost());
			System.out.println(estimate.getGasOilCost());
			System.out.println(estimate.getVlsfoCost());
			System.out.println(estimate.getLsmgoCost());
			System.out.println(estimate.getPortCost());
			System.out.println(estimate.getAgencyCost());

			objEstimatesResultBean.setEstimates(estimate);
			objEstimatesResultBean.setSuccess(true);
		} catch (Exception e) {
			objEstimatesResultBean.setSuccess(false);
			//LOGGER.error("Error", e);
			//throw new CustomException();
			e.printStackTrace();
		}
		return objEstimatesResultBean;
	}

	@RequestMapping(value = "/update")
	public @ResponseBody boolean updateAcctHead(@RequestBody Estimates objAccountHeadMasterBean) throws CustomException {
		boolean isSuccess = false;
		EstimatesResultBean objAccountHeadMasterResultBean = new EstimatesResultBean();
		try {
			// isSuccess =
			// accountHeadMasterService.updateAcctHeadMaster(objAccountHeadMasterBean);
			objAccountHeadMasterResultBean.setSuccess(isSuccess);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return isSuccess;
	}

	@RequestMapping("/list")
	public @ResponseBody EstimatesResultBean getAcctHeadList(@RequestParam("limit") int limit, @RequestParam("offset") int offset)
			throws CustomException, InterruptedException {
		EstimatesResultBean objAccountHeadMasterResultBean = new EstimatesResultBean();

		if (offset < 5000) {
			try {
				// objAccountHeadMasterResultBean.setlAccountHeadMasterBeanBean(accountHeadMasterService.getAcctHeadMasterList(limit,
				// offset));
				objAccountHeadMasterResultBean.setSuccess(true);
			} catch (Exception e) {
				//LOGGER.error("Error", e);
				throw new CustomException();
			}
		}
		return objAccountHeadMasterResultBean;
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
	
	@RequestMapping(value = "/getestimateapproveVoyage", method = RequestMethod.POST)
	public EstimatesResultBean getestimateapproveVoyage() throws Exception {
		EstimatesResultBean resultBean = new EstimatesResultBean();
		List<Estimates> actualVoyageList = new ArrayList<>();		
		try {
		
			actualVoyageList = estimatesService.getestimateapproveVoyage();		
					
			
			resultBean.setGetestimateapproveVoyage(actualVoyageList);			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;

	}

	@RequestMapping(value = "/getloginScheduler", method = RequestMethod.POST)
	public EstimatesResultBean getloginScheduler() throws Exception {
		EstimatesResultBean resultBean = new EstimatesResultBean();
				
		List<Estimates> logindetails = new ArrayList<>();
		
		try {
			logindetails = estimatesService.getlogindetails();		
			
			resultBean.setGetloginscheduler(logindetails);			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;

	}

	
	
	@RequestMapping(value = "/getestimatependingVoyage", method = RequestMethod.POST)
	public EstimatesResultBean getestimatependingVoyage() throws Exception {
		EstimatesResultBean resultBean = new EstimatesResultBean();
		List<Estimates> actualVoyageList = new ArrayList<>();		
		try {
		
			actualVoyageList = estimatesService.getestimatependingVoyage();			
			resultBean.setGetestimateapproveVoyage(actualVoyageList);			
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return resultBean;

	}
	
	@RequestMapping("/saveuploadfile")
	public @ResponseBody AgentCorrectionResultBean saveuploadfile(@RequestParam("file") MultipartFile[] file,@RequestParam("agentCorrectionId") String agentCorrectionId, HttpServletRequest request) throws CustomException {
		AgentCorrectionResultBean objQuotationResultBean= new AgentCorrectionResultBean();
		AgentCorrectionResultBean forfile= new AgentCorrectionResultBean();
		try {
			String quote = null;
	
			
			quote = agentCorrectionId;
			
			if (quote != null && !quote.trim().isEmpty()) {
				String portArr[] = quote.trim().split(",");
				quote = portArr[0].trim();
			
			}
			 
			 List<String> check = new ArrayList<>();
			
			Date currentDate = new Date();
			String date = currentDate.getDate() + "_" + currentDate.getHours() + "_" + currentDate.getMinutes() + "_" + currentDate.getSeconds();
			
			
			String filepath = local + "/" + quote;
			
			for(MultipartFile jam : file){
			
		      String fileName = local + "/" + quote +"/"+FileNameUtil.sanitize(jam.getOriginalFilename());
			
			File checkfile = new File(filepath);
			if (!checkfile.exists())
				checkfile.mkdir();
		
			File convFile = new File(fileName);

			FileOutputStream fos = new FileOutputStream(convFile);
			
			check.add(FileNameUtil.sanitize(jam.getOriginalFilename()));
			
			fos.write(jam.getBytes());
			fos.close();
			
			}
			
			forfile = estimatesService.insertFilescorrection(quote,check,filepath);
			objQuotationResultBean.setFilePath(filepath);
			objQuotationResultBean.setSuccess(forfile.isSuccess());

		} catch (Exception e) {
			e.printStackTrace();
		}
		return objQuotationResultBean;
	}
	
	@RequestMapping("/updateuploadfile" )
	public @ResponseBody AgentCorrectionResultBean updateuploadfile(@RequestParam("file") MultipartFile[] file,@RequestParam("agentCorrectionId") String agentCorrectionId,@RequestParam("titlePath") List<String> filepaths, HttpServletRequest request) throws CustomException {
		AgentCorrectionResultBean resultBean= new AgentCorrectionResultBean();
		try {
			
			String quote = null;
			if(agentCorrectionId.contains(",")){
				String[] quotearray = agentCorrectionId.split(",");
				quote = quotearray[0];
			}else{
				 quote = agentCorrectionId;
			}
			
			
			List<String> check = new ArrayList<>();
			
			Date currentDate = new Date();
			String date = currentDate.getDate() + "_" + currentDate.getHours() + "_" + currentDate.getMinutes() + "_" + currentDate.getSeconds();
			
			String filepath = local + "/" + quote;
			
			for(MultipartFile jam : file){
				String fileName = local + "/" + quote +"/"+jam.getOriginalFilename();
				
				File checkfile = new File(filepath);
				if (!checkfile.exists())
					checkfile.mkdir();
			
				File convFile = new File(fileName);

				FileOutputStream fos = new FileOutputStream(convFile);
				
				check.add(jam.getOriginalFilename());
				
				fos.write(jam.getBytes());
				fos.close();
				
				
			}
			
			estimatesService.updateFiles(agentCorrectionId, check, filepath, filepaths);
			resultBean.setSuccess(true);

		
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	
	
	@RequestMapping(value = "/checkShiftBooking", method = RequestMethod.POST)
	public @ResponseBody EstimatesResultBean checkShiftBooking(@RequestBody Estimates estimatesObj) throws CustomException {
		boolean isSuccess = false;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			estimatesResultBean = estimatesService.checkShiftBooking(estimatesObj,"");
			/*if (estimatesResultBean.isSuccess()) {
				if(!estimatesResultBean.getMessage().equalsIgnoreCase(""))
					estimatesResultBean.setMessage("Estimates Approved successfully!"+estimatesResultBean.getMessage());
					else
				estimatesResultBean.setMessage("Estimates Approved successfully!");
			} else {
				if(!estimatesResultBean.getMessage().equalsIgnoreCase(""))
					estimatesResultBean.setMessage("Estimates not Approved!"+estimatesResultBean.getMessage());
					else
				  estimatesResultBean.setMessage("Estimates not Approved !");
			}*/
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;
	}
	
	
	
	@RequestMapping("/getCompanyCode")
	public @ResponseBody EstimatesResultBean getCompanyCode(@RequestParam("voyageId") String voyageId) throws CustomException {
		EstimatesResultBean objEstimatesResultBean = new EstimatesResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			
			Estimates estimate = estimatesService.getCompanyCode(voyageId);

			objEstimatesResultBean.setEstimates(estimate);
			objEstimatesResultBean.setSuccess(true);
		} catch (Exception e) {
			objEstimatesResultBean.setSuccess(false);
			e.printStackTrace();
			e.getStackTrace();
			//throw new CustomException();
		}
		return objEstimatesResultBean;
	}
	
	//Controller to change
	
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
	
	@RequestMapping("/viewEstimatesOptimazed")
	public @ResponseBody EstimatesResultBean viewEstimatesOptimized(@RequestParam("estimateCode") String estimateCode) throws CustomException {
		EstimatesResultBean objEstimatesResultBean = new EstimatesResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		String userId = userDetails.getUserId();
		try {
			System.out.println("viewEstimatesOptimized=" + estimateCode);
			Estimates estimate = estimatesService.viewEstimatesOptimized(userId, estimateCode);
			System.out.println("viewEstimatesOptimized controller=");
			System.out.println(estimate.getCharterHireCost());
			System.out.println(estimate.getFuelOilCost());
			System.out.println(estimate.getGasOilCost());
			System.out.println(estimate.getVlsfoCost());
			System.out.println(estimate.getLsmgoCost());
			System.out.println(estimate.getPortCost());
			System.out.println(estimate.getAgencyCost());

			objEstimatesResultBean.setEstimates(estimate);
			objEstimatesResultBean.setSuccess(true);
		} catch (Exception e) {
			objEstimatesResultBean.setSuccess(false);
			e.printStackTrace();
		}
		return objEstimatesResultBean;
	}
	
	
	@RequestMapping(value = "/listOtherCost", method = RequestMethod.POST)
	public @ResponseBody EstimatesResultBean getlist(@RequestParam("limit") int limit, @RequestParam("offset") int offset) throws Exception {

		EstimatesResultBean objEstimatesResultBean = new EstimatesResultBean();
		try {
			objEstimatesResultBean.setEstimatesList(estimatesService.listOtherCost(limit, offset));
			objEstimatesResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return objEstimatesResultBean;
	}
	
	@RequestMapping("/getEditList")
	public @ResponseBody Estimates getEditList(@RequestParam("estidcode") String estidcode) throws Exception {
		Estimates objControlBean = new Estimates();
		objControlBean = estimatesService.getEditList(estidcode);
		return objControlBean;
	}
	
	
	
	
	@RequestMapping("/saveothercostestimate")
	public @ResponseBody EstimatesResultBean saveothercostestimate(@RequestBody Estimates estimatesObj) throws CustomException {
		boolean isSuccess = false;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			
			String checkAlreadyApproved = estimatesService.checkAlreadyApproved(estimatesObj);
			if(!checkAlreadyApproved.equals("")) {
				estimatesResultBean.setSuccess(false);
				estimatesResultBean.setMessage(checkAlreadyApproved);
				return estimatesResultBean;
			}
			
			estimatesResultBean = estimatesService.saveothercostestimate(estimatesObj);
			if (estimatesResultBean.isSuccess()) {
				if(!estimatesResultBean.getMessage().equalsIgnoreCase(""))
				estimatesResultBean.setMessage("Other Cost Estimates saved successfully!"+estimatesResultBean.getMessage());
				else
				estimatesResultBean.setMessage("Other Cost Estimates saved successfully!");	
			} else {
				if(!estimatesResultBean.getMessage().equalsIgnoreCase(""))
				estimatesResultBean.setMessage("Other Cost Estimates not saved !"+estimatesResultBean.getMessage());
					else
				estimatesResultBean.setMessage("Other Cost Estimates not saved !");
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;
	}
	
	@RequestMapping("/saveUploadFiles")
	public CommonUtilityBean saveUploadFiles(@RequestParam(value = "files", required = false) MultipartFile[] files, @RequestParam String estimateCode, @RequestParam Integer otherCostId) {
		CommonUtilityBean resultBean = new CommonUtilityBean();
		resultBean.setSuccess(true);

		try {
			List<String> fileNames = new ArrayList<>();
			
			String folderPath = local + "/OTHER_COST_ESTIMATE/" + estimateCode + "/" + otherCostId;
			File folderPathFile = new File(folderPath);
			if (!folderPathFile.exists()) {
				folderPathFile.mkdirs();
			}

			for (MultipartFile file : files) {
				String fileName = FileNameUtil.sanitize(file.getOriginalFilename()).trim().replaceAll("[#@&;$:'\\\"\\\\(\\\\)]", "_");
				fileNames.add(fileName);
				
				String filePath = folderPath + "/" + fileName;

				File outputFile = new File(filePath);
				FileOutputStream fos = new FileOutputStream(outputFile);
				fos.write(file.getBytes());
				fos.close();
			}
			
			int count = jdbcTemplate.queryForObject(PortTariffDetailsQueryUtil.other_cost_estimate_files_count,
					new Object[] { otherCostId }, Integer.class);

//			if (count > 0) {
//				// Execute the DELETE query
//				String deleteQuery = "DELETE FROM other_cost_estimate_files WHERE other_cost_estimate_files_id = ?";
//				jdbcTemplate.update(deleteQuery, otherCostId);
//			}

			// Call the service method only once (no need for else condition)
			estimatesService.saveUploadFiles(fileNames, folderPath, estimateCode, otherCostId);
		} catch (Exception e) {
			resultBean.setSuccess(false);
			e.printStackTrace();
		}

		return resultBean;
	}

//	@RequestMapping(value = "/saveothercostestimate1", method = RequestMethod.POST, consumes = { MediaType.MULTIPART_FORM_DATA_VALUE })
//	public @ResponseBody EstimatesResultBean saveothercostestimate(
//	        @RequestPart(value = "files", required = false) List<MultipartFile> files, // Use @RequestPart for files
//	        @RequestPart("estimatesObj") String estimatesObjJson // Receive JSON as String
//	) {
//	    EstimatesResultBean resultBean = new EstimatesResultBean();
//
//	    try {
//	        // Convert JSON String to Java Object
//	        ObjectMapper objectMapper = new ObjectMapper();
//	        Estimates estimatesObj = objectMapper.readValue(estimatesObjJson, Estimates.class);
//
//	        // Map each costItem with the correct files
//	        int fileIndex = 0;
//	        if (files != null && !files.isEmpty()) {
//	            for (EstimatesDtlBean costItem : estimatesObj.getOtherCostList()) {
//	                List<MultipartFile> costItemFiles = new ArrayList<>();
//
//	                // Get expected files count
//	                int numFiles = costItem.getFiles_Dlt() != null ? costItem.getFiles_Dlt().size() : 0;
//
//	                for (int j = 0; j < numFiles && fileIndex < files.size(); j++) {
//	                    costItemFiles.add(files.get(fileIndex));
//	                    fileIndex++;
//	                }
//
//	                costItem.setFiles(costItemFiles); // Assign files to this costItem
//	            }
//	        }
//
//	        // Process further...
//	        resultBean.setSuccess(true);
//	        resultBean.setMessage("Data saved successfully");
//	    } catch (Exception e) {
//	        resultBean.setSuccess(false);
//	        resultBean.setMessage("Error processing request: " + e.getMessage());
//	        e.printStackTrace();
//	    }
//
//	    return resultBean;
//	}

	@RequestMapping("/updateothercostestimate")
	public @ResponseBody EstimatesResultBean updateothercostestimate(@RequestBody Estimates estimatesObj) throws CustomException {
		boolean isSuccess = false;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			
			String checkAlreadyApproved = estimatesService.checkAlreadyApproved(estimatesObj);
			if(!checkAlreadyApproved.equals("")) {
				estimatesResultBean.setSuccess(false);
				estimatesResultBean.setMessage(checkAlreadyApproved);
				return estimatesResultBean;
			}
			
			estimatesResultBean = estimatesService.updateothercostestimate(estimatesObj);
			if (estimatesResultBean.isSuccess()) {
				if(!estimatesResultBean.getMessage().equalsIgnoreCase(""))
				estimatesResultBean.setMessage("Other Cost Estimates Update successfully!"+estimatesResultBean.getMessage());
				else
				estimatesResultBean.setMessage("Other Cost Estimates Update successfully!");	
			} else {
				if(!estimatesResultBean.getMessage().equalsIgnoreCase(""))
				estimatesResultBean.setMessage("Other Cost Estimates not Updated !"+estimatesResultBean.getMessage());
					else
				estimatesResultBean.setMessage("Other Cost Estimates not Updated !");
			}
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;
	}
	
	
	@RequestMapping("/approveothercostestimate")
	public @ResponseBody EstimatesResultBean approveothercostEstimates(@RequestBody Estimates estimatesObj)
			throws CustomException {

		boolean isSuccess = false;
		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			
			String checkAlreadyApproved = estimatesService.checkAlreadyApproved(estimatesObj);
			if(!checkAlreadyApproved.equals("")) {
				estimatesResultBean.setSuccess(false);
				estimatesResultBean.setMessage(checkAlreadyApproved);
				return estimatesResultBean;
			}
			
			estimatesResultBean = estimatesService.approveothercostEstimates(estimatesObj);
			if (estimatesResultBean.isSuccess()) {
				if (!estimatesResultBean.getMessage().equalsIgnoreCase(""))
					estimatesResultBean.setMessage(
							"Other Cost Estimates Approved successfully!" + estimatesResultBean.getMessage());
				else
					estimatesResultBean.setMessage("Other Cost Estimates Approved successfully!");
			} else {
				if (!estimatesResultBean.getMessage().equalsIgnoreCase(""))
					estimatesResultBean
							.setMessage("Other Cost Estimates not Approved!" + estimatesResultBean.getMessage());
				else
					estimatesResultBean.setMessage("Other Cost Estimates not Approved !");
			}
		} catch (Exception e) {
			// LOGGER.error("Error", e);
			estimatesResultBean.setSuccess(false);
			throw new CustomException();
		}
		return estimatesResultBean;

	}
	
	@RequestMapping("/saveAsDraftOtherCostEstimates")
	public @ResponseBody EstimatesResultBean saveAsDraftOtherCostEstimates(@RequestBody Estimates estimatesObj)
			throws CustomException {

		EstimatesResultBean estimatesResultBean = new EstimatesResultBean();
		try {
			
			String checkAlreadyApproved = estimatesService.checkAlreadyApproved(estimatesObj);
			if(!checkAlreadyApproved.equals("")) {
				estimatesResultBean.setSuccess(false);
				estimatesResultBean.setMessage(checkAlreadyApproved);
				return estimatesResultBean;
			}
			
			estimatesResultBean = estimatesService.saveAsDraftOtherCostEstimates(estimatesObj);
		} catch (Exception e) {
			estimatesResultBean.setSuccess(false);
		}
		return estimatesResultBean;

	}
	
}