package com.feedertech.operations.voyage.planVoyage;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.controlscreen.Integration.GFSVoyageIntegrationResultBean;
import com.feedertech.finance.controlscreen.Integration.GFSVoyageIntegrationService;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.voyage.scheduleVoyage.ScheduleVoyageService;
import com.feedertech.operations.voyage.thirdPartyVoyage.ThirtyPartyVoyageService;
import com.feedertech.salesmktg.bkgrequest.BookingRequestService;

@RestController
@RequestMapping("/voyage/planVoyage")
public class PlanVoyageController {

	@Autowired
	public PlanVoyageService planVoyageService;

	@Autowired
	private ScheduleVoyageService scheduleVoyageService;
	
	@Autowired
	public ThirtyPartyVoyageService thirtyPartyVoyageService;
	
	@Autowired
	private BookingRequestService bookingRequestService;
	
	@Autowired
	private GFSVoyageIntegrationService gfsvoyageintegrationservice;

	@Autowired
	AuditLogDAO auditLogDao;
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(PlanVoyageController.class);

	@RequestMapping(value = "/getPlanVoyageList", method = RequestMethod.POST)
	public PlanVoyageResultBean getPlanVoyageList(@RequestBody VoyageBean voyageBean) throws Exception {
		PlanVoyageResultBean planVoyageResultBean = new PlanVoyageResultBean();
		List<VoyageBean> planVoyageList = new ArrayList<>();
		List<VoyageBean> activityTypes = new ArrayList<>();
		List<VoyageBean> vesselList = new ArrayList<>();
		String formCode = voyageBean.getFormCode();
		try {
			planVoyageList = planVoyageService.getPlanVoyageList(voyageBean);
			vesselList = planVoyageService.getVesselList(formCode);
			activityTypes = planVoyageService.getActivityTypes();
			planVoyageResultBean.setActivityTypes(activityTypes);
			planVoyageResultBean.setPlanVoyageList(planVoyageList);
			planVoyageResultBean.setVesselList(vesselList);
			planVoyageResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0107", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return planVoyageResultBean;
	}

	@RequestMapping(value = "/addPlanVoyageHeaderList", method = RequestMethod.POST)
	public PlanVoyageResultBean getPlanVoyageHeaderList(@RequestBody String formCode) throws Exception {
		PlanVoyageResultBean planVoyageResultBean = new PlanVoyageResultBean();
		List<VoyageBean> vesselList = new ArrayList<>();
		List<VoyageBean> activityTypes = new ArrayList<>();
		try {
			vesselList = planVoyageService.getVesselListWithOutThirdParty(formCode);
			activityTypes = planVoyageService.getActivityTypes();
			planVoyageResultBean.setVesselList(vesselList);
			planVoyageResultBean.setActivityTypes(activityTypes);
			planVoyageResultBean.setMloShortNameList(planVoyageService.getMloList());
			planVoyageResultBean.setSuccess(true);
		} catch (Exception e) {

		}
		return planVoyageResultBean;
	}

	@RequestMapping(value = "/getServiceList", method = RequestMethod.POST)
	public PlanVoyageResultBean getServiceList(@RequestBody VoyageBean voyageBean) throws Exception {
		PlanVoyageResultBean planVoyageResultBean = new PlanVoyageResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<VoyageBean> serviceList = new ArrayList<>();
		try {
			serviceList = planVoyageService.getServiceList(voyageBean, userDetails.getCompanyCode());
			planVoyageResultBean.setServiceList(serviceList);
			planVoyageResultBean.setSuccess(true);
		} catch (Exception e) {

		}
		return planVoyageResultBean;
	}
	
	@RequestMapping("/getsectorList")
	public @ResponseBody PlanVoyageResultBean getAccountHead() throws CustomException {
		PlanVoyageResultBean SurChargeResultBean = new PlanVoyageResultBean();
		List<SelectivityBean> sectorList = new ArrayList<>();

		try {

			sectorList = planVoyageService.getsectorList();
			SurChargeResultBean.setSectorList(sectorList);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return SurChargeResultBean;
	}

	@RequestMapping(value = "/getVoyageList", method = RequestMethod.POST)
	public PlanVoyageResultBean getVoyageList(@RequestBody VoyageBean voyageBean) throws Exception {
		PlanVoyageResultBean planVoyageResultBean = new PlanVoyageResultBean();
		try {
			planVoyageResultBean.setVoyageList(planVoyageService.getVoyageList(voyageBean));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return planVoyageResultBean;
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/getVoyageDtlList", method = RequestMethod.POST)
	public PlanVoyageResultBean getVoyageDtlList(@RequestBody VoyageBean voyageBean) throws Exception {
		PlanVoyageResultBean planVoyageResultBean = new PlanVoyageResultBean();
		List<VoyagePortBean> portList = new ArrayList<>();
		List<VoyagePortBean> voyageDtlList = new ArrayList<>();
		try {
			portList = planVoyageService.getPortList(voyageBean);
			voyageDtlList = planVoyageService.getVoyageDtlList(voyageBean);
			planVoyageResultBean.setPortList(portList);
			planVoyageResultBean.setVoyageDtlList(voyageDtlList);
			planVoyageResultBean.setTerminalList(planVoyageService.getTerminalList());
			planVoyageResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return planVoyageResultBean;
	}

	@RequestMapping(value = "/getDistance", method = RequestMethod.POST)
	public String getDistance(@RequestParam(value = "fromPort") String fromPort, @RequestParam(value = "toPort") String toPort,@RequestParam(value = "sector") String sector) throws Exception {
		String distance = "";
		try {
			distance = planVoyageService.getDistance(fromPort, toPort,sector);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return distance;
	}

	@RequestMapping(value = "/savePlanVoyage", method = RequestMethod.POST)
	public PlanVoyageResultBean savePlanVoyage(@RequestBody PlanVoyageResultBean planVoyageResultBean) throws Exception {
		PlanVoyageResultBean result = new PlanVoyageResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		Boolean isValid = true;
		boolean charterHireDtValid = false;
		boolean insuranceValid = false;
		boolean insurancePIValid = false;
		String vesselName = "";
		StringBuffer alertMessage = new StringBuffer();
		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {

			PlanVoyageDTOBean samePolPodCheck = planVoyageService.checkSamePortPair(planVoyageResultBean.getVoyageDtlList());

			PlanVoyageDTOBean prePODandCrrPOLCheck = planVoyageService.prePODandCurrPOLmatch(planVoyageResultBean.getVoyageDtlList());
			
			planVoyageResultBean.setVesselType("S");
			charterHireDtValid = planVoyageService.checkCharterHireDate(planVoyageResultBean.getPlanVoyageHeader().getSchStartDate(),
					planVoyageResultBean.getPlanVoyageHeader().getSchEndDate(), planVoyageResultBean.getPlanVoyageHeader().getVesselCode());
			insuranceValid = planVoyageService.checkInsuranceDate(planVoyageResultBean.getPlanVoyageHeader().getSchStartDate(),
					planVoyageResultBean.getPlanVoyageHeader().getSchEndDate(), planVoyageResultBean.getPlanVoyageHeader().getVesselCode());
			insurancePIValid = planVoyageService.checkInsurancePIDate(planVoyageResultBean.getPlanVoyageHeader().getSchStartDate(),
					planVoyageResultBean.getPlanVoyageHeader().getSchEndDate(), planVoyageResultBean.getPlanVoyageHeader().getVesselCode());
			vesselName = scheduleVoyageService.getVesselName(planVoyageResultBean.getPlanVoyageHeader().getVesselCode());
			if (!charterHireDtValid) {
				/*alertMessage.append(" There is no valid charter hire for this period ["
						+ planVoyageResultBean.getPlanVoyageHeader().getSchStartDate() + " to "
						+ planVoyageResultBean.getPlanVoyageHeader().getSchEndDate() + " ] mentioned as Schedule Date for Vessel '" + vesselName
						+ "' and Voyage ' " + planVoyageResultBean.getPlanVoyageHeader().getVoyageId() + "' .");*/
				
				//result.setMessage(alertMessage.toString());
				isValid = true;
				result.setSuccess(true);
			}
			/* <----------Check Point----------------> */
			if (!samePolPodCheck.isSamePolPodCheck() || planVoyageResultBean.getPlanVoyageHeader().getVoyageId().toString().equalsIgnoreCase("SRYU-0109")) {
				if (!prePODandCrrPOLCheck.isPrePODandCrrPOLCheck() || planVoyageResultBean.getPlanVoyageHeader().getVoyageId().toString().equalsIgnoreCase("SRYU-0109")) {
					
			if (!insuranceValid) {
				planVoyageService.sendMailforInsurance(planVoyageResultBean);
			}
			if (isValid && planVoyageResultBean.getVoyageFlag().equals("S")) {
				isValid = planVoyageService.checkPrevVoyageDate(planVoyageResultBean);
				if(!isValid){
					result.setMessage("Date Overlaps with prev. Voyage!");
				}
			}
			
				boolean isServiceExist = planVoyageService.checkServiceExist(planVoyageResultBean.getPlanVoyageHeader(), userDetails.getCompanyCode());

				if (planVoyageResultBean.getVoyageFlag().equals("S")) {
					if (isValid) {
//					if (isServiceExist) {
						PlanVoyageResultBean resultBean = planVoyageService.savePlanVoyage(planVoyageResultBean);
						if (!resultBean.isSuccess()) {
							result.setSuccess(false);
							result.setMessage(resultBean.getMessage());
						}else{
							result.setSuccess(resultBean.isSuccess());
						}
//					} else {
//						String serviceLocation = planVoyageService.getLocationOfService(planVoyageResultBean.getPlanVoyageHeader().getSectorId());
//						result.setSuccess(false);
//						result.setMessage(serviceLocation + " Service Can't be added.");
//					}
					}
				} else {
//					isValid = planVoyageService.checkPrevVoyageDateUpdate(planVoyageResultBean);
//					if (isValid) {
					PlanVoyageResultBean resultBean = planVoyageService.updatePlanVoyage(planVoyageResultBean);
					result.setSuccess(resultBean.isSuccess());
					result.setPortAlertMessage(resultBean.getMessage());
//					}else{
//						result.setMessage("Date Overlaps with prev. Voyage!");
//					}
				}
//			} 
					} else {
						result.setSuccess(false);
						result.setMessage(prePODandCrrPOLCheck.getMessge() + " Current From port and Previous To port is not matching. Please verify and clear to save");							
					}
				} else {
					result.setSuccess(false);
					result.setMessage(samePolPodCheck.getMessge() + " From Port & To Port are same, Please verify and clear to save");							
				}
			
			Integer refcount = gfsvoyageintegrationservice.getSyncVoyageCheck();
			if (refcount != null && refcount > 0) {
				try {
					bean = gfsvoyageintegrationservice.getVoyageSyncDetails(planVoyageResultBean.getPlanVoyageHeader().getVoyageId(),"PlanVoyageController.savePlanVoyage");// Voyage Sync for AD ports.
				} catch (Exception e) {
					e.printStackTrace();
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	@RequestMapping(value = "/savePlanVoyageCostal", method = RequestMethod.POST)
	public PlanVoyageResultBean savePlanVoyageCostal(@RequestBody PlanVoyageResultBean planVoyageResultBean) throws Exception {
		PlanVoyageResultBean result = new PlanVoyageResultBean();
		
		try {
			planVoyageResultBean.setVesselType("T");
			planVoyageResultBean.setCostalUserId("E390");
			planVoyageResultBean.setCostalCompanyCode("C0001");
			planVoyageResultBean.getPlanVoyageHeader().setActivityCode("A0003");
			if (planVoyageResultBean.getVoyageFlag().equals("S")) {
				result = planVoyageService.savePlanVoyage(planVoyageResultBean);
				if(result.isSuccess()==true){
					//bookingRequestService.saveBookingRequestHeader(planVoyageResultBean);
				}
			}else{
				PlanVoyageResultBean resultBean=planVoyageService.updatePlanVoyagecoastal(planVoyageResultBean);
				result.setSuccess(resultBean.isSuccess());
				result.setPortAlertMessage(resultBean.getMessage());
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	
	
	

	@RequestMapping(value = "/getEditPlanVoyageHeaderList", method = RequestMethod.POST)
	public PlanVoyageResultBean getEditPlanVoyageHeaderList(@RequestBody VoyageBean voyageBean) throws Exception {
		PlanVoyageResultBean planVoyageResultBean = new PlanVoyageResultBean();
		List<VoyageBean> editVoyageHeaderData = new ArrayList<>();
		boolean voyagePortRotationCheck = false;
		try {
			editVoyageHeaderData = planVoyageService.getEditVoyageHeader(voyageBean);
			voyagePortRotationCheck = planVoyageService.getVoyPortRotCheck(voyageBean.getVoyageId());
			planVoyageResultBean.setEditPlanVoyageHeaderList(editVoyageHeaderData);
			planVoyageResultBean.setSuccess(true);
			planVoyageResultBean.setVoyRotCheck(voyagePortRotationCheck);
		} catch (Exception e) {

		}
		return planVoyageResultBean;
	}

	@RequestMapping(value = "/getEditVoyageDtlList", method = RequestMethod.POST)
	public PlanVoyageResultBean getEditVoyageDtlList(@RequestBody VoyageBean voyageBean) throws Exception {
		PlanVoyageResultBean planVoyageResultBean = new PlanVoyageResultBean();
		List<VoyagePortBean> portList = new ArrayList<>();
		List<VoyagePortBean> editVoyageDtlList = new ArrayList<>();
		VoyagePortBean totalTime = new VoyagePortBean();
		List<Object> voyageList = new ArrayList<>();
		try {
			portList = planVoyageService.getPortList(voyageBean);
			editVoyageDtlList = planVoyageService.getEditVoyageDtlList(voyageBean);
			planVoyageResultBean.setPortList(portList);
			planVoyageResultBean.setVoyageDtlList(editVoyageDtlList);
			planVoyageResultBean.setTerminalList(planVoyageService.getTerminalList());
			planVoyageResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return planVoyageResultBean;
	}

	@RequestMapping(value = "/deletePlanVoyage", method = RequestMethod.POST)
	public PlanVoyageResultBean deletePlanVoyage(@RequestBody String voyageId) {
		PlanVoyageResultBean planVoyageResultBean = new PlanVoyageResultBean();
		planVoyageResultBean.setSuccess(false);
		try {
			planVoyageResultBean = planVoyageService.deletePlanVoyage(voyageId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return planVoyageResultBean;
	}
	
	@RequestMapping(value = "/checkglvoyage", method = RequestMethod.POST)
	public PlanVoyageResultBean checkglvoyage(@RequestBody String voyageId) {
		PlanVoyageResultBean planVoyageResultBean = new PlanVoyageResultBean();
		planVoyageResultBean.setSuccess(false);
		try {
			planVoyageResultBean = planVoyageService.checkglvoyage(voyageId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return planVoyageResultBean;
	}

	@RequestMapping(value = "/checkClosedVoyage", method = RequestMethod.POST)
	public PlanVoyageResultBean checkClosedVoyage(@RequestBody VoyageBean voyageBean) {
		PlanVoyageResultBean planVoyageResultBean = new PlanVoyageResultBean();
		try {
			planVoyageResultBean = planVoyageService.checkClosedVoyage(voyageBean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return planVoyageResultBean;
	}

	@RequestMapping(value = "/sendMail", method = RequestMethod.POST)
	public PlanVoyageResultBean sendMail(@RequestBody PlanVoyageResultBean planVoyageResultBean) {
		PlanVoyageResultBean resultBean = new PlanVoyageResultBean();
		boolean result = false;
		try {
			planVoyageResultBean.getPlanVoyageHeader().setVesselName(scheduleVoyageService.getVesselName(planVoyageResultBean.getPlanVoyageHeader().getVesselCode()));
			result = planVoyageService.sendMail(planVoyageResultBean);
			resultBean.setSuccess(result);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/sendMailForSeqChanges", method = RequestMethod.POST)
	public PlanVoyageResultBean sendMailForSeqChanges(@RequestBody PlanVoyageResultBean planVoyageResultBean) {
		PlanVoyageResultBean resultBean = new PlanVoyageResultBean();
		boolean result = false;
		try {
			planVoyageResultBean.getPlanVoyageHeader().setVesselName(scheduleVoyageService.getVesselName(planVoyageResultBean.getPlanVoyageHeader().getVesselCode()));
			result = planVoyageService.sendMailForSeqChanges(planVoyageResultBean);
			resultBean.setSuccess(result);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	@RequestMapping(value="/getPriorityDropdownValue" , method = RequestMethod.POST)
	public PlanVoyageResultBean getPriorityDropdownValue(){
		PlanVoyageResultBean planVoyageResultBean =new PlanVoyageResultBean();
		try{
			planVoyageResultBean.setCustomerList(planVoyageService.getCustomerList());
			planVoyageResultBean.setJvPartnerList(planVoyageService.getJvPartnerList());
			planVoyageResultBean.setPolList(planVoyageService.getPolList());
		}catch(Exception e){
			e.printStackTrace();
		}
		return planVoyageResultBean;
	}
	
	@RequestMapping(value="/saveVoyagePriority",method = RequestMethod.POST)
	public PlanVoyageResultBean saveVoyagePriority(@RequestBody PlanVoyageResultBean planVoyageResultBean){
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		PlanVoyageResultBean resultBean =new PlanVoyageResultBean();
		try{
			resultBean.setSuccess(planVoyageService.saveVoyagePriority(planVoyageResultBean,userDetails.getUserId()));
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	
	}
	
	@RequestMapping(value="/editVoyagePriority",method = RequestMethod.POST)
	public PlanVoyageResultBean editVoyagePriority(@RequestBody String voyageId){
		PlanVoyageResultBean planVoyageResultBean =new PlanVoyageResultBean();
		try{
			planVoyageResultBean.setPriorityTab(planVoyageService.editVoyagePriority(voyageId));
			planVoyageResultBean.setVesselTab(planVoyageService.editVesselAllocation(voyageId));
			if(planVoyageResultBean.getVesselTab().size() > 0){
			planVoyageResultBean.setVesFromDate(planVoyageResultBean.getVesselTab().get(0).getVesFromDate());
			planVoyageResultBean.setVesToDate(planVoyageResultBean.getVesselTab().get(0).getVesToDate());
			planVoyageResultBean.setEbAllocation(planVoyageResultBean.getVesselTab().get(0).getEbAllocation());
			planVoyageResultBean.setEbAllocationWeight(planVoyageResultBean.getVesselTab().get(0).getEbAllocationWeight());
			planVoyageResultBean.setWbAllocation(planVoyageResultBean.getVesselTab().get(0).getWbAllocation());
			planVoyageResultBean.setWbAllocationWeight(planVoyageResultBean.getVesselTab().get(0).getWbAllocationWeight());
			planVoyageResultBean.setNbAllocation(planVoyageResultBean.getVesselTab().get(0).getNbAllocation());
			planVoyageResultBean.setNbAllocationWeight(planVoyageResultBean.getVesselTab().get(0).getNbAllocationWeight());
			planVoyageResultBean.setSbAllocation(planVoyageResultBean.getVesselTab().get(0).getSbAllocation());
			planVoyageResultBean.setSbAllocationWeight(planVoyageResultBean.getVesselTab().get(0).getSbAllocationWeight());
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return planVoyageResultBean;
	}
	
	@RequestMapping(value="/getVesselAllocationList",method = RequestMethod.POST)
	public PlanVoyageResultBean getVesselAllocationList(@RequestBody VoyageBean voyageBean){
		PlanVoyageResultBean planVoyageResultBean =new PlanVoyageResultBean();
		try{
			planVoyageResultBean.setVesselTab(planVoyageService.getVesselAllocationList(voyageBean));
			planVoyageResultBean.setPriorityTab(planVoyageService.getPriorityAllocationList(voyageBean));
		}catch(Exception e){
			e.printStackTrace();
		}
		return planVoyageResultBean;
	}
	
	@RequestMapping(value = "/voyageCreationHeaderList", method = RequestMethod.POST)
	public PlanVoyageResultBean voyageCreationHeaderList(@RequestBody VoyageBean voyageBean) throws Exception {
		PlanVoyageResultBean planVoyageResultBean = new PlanVoyageResultBean();
		List<VoyageBean> planVoyageList = new ArrayList<>();
		List<SelectivityBean> activityTypes = new ArrayList<>();
		List<SelectivityBean> vesselList = new ArrayList<>();
		String formCode = voyageBean.getFormCode();
		try {
			vesselList = planVoyageService.getVesselListForAccounts(formCode,voyageBean);
			activityTypes = planVoyageService.getActivityTypesForAccounts(voyageBean);
			planVoyageResultBean.setAllActivityList(activityTypes);
			planVoyageResultBean.setPlanVoyageList(planVoyageList);
			planVoyageResultBean.setMloShortNameList(planVoyageService.getMloList());
			planVoyageResultBean.setAllServiceList(planVoyageService.getAllServiceList());
			planVoyageResultBean.setAllVesselList(vesselList);
			planVoyageResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return planVoyageResultBean;
	}

	@RequestMapping(value = "/saveVoyageCreation", method = RequestMethod.POST)
	public PlanVoyageResultBean saveVoyageCreation(@RequestBody PlanVoyageResultBean planVoyageResultBean) throws Exception {
		PlanVoyageResultBean result = new PlanVoyageResultBean();String voyageArr[] =new String[]{};String vesselCode="";
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		try {
			String voyageId=planVoyageResultBean.getPlanVoyageHeader().getVoyageId();
			//boolean isServiceExist=planVoyageService.checkServiceExist(planVoyageResultBean.getPlanVoyageHeader(),userDetails.getCompanyCode());
			boolean isVoyageExist=planVoyageService.checkVoyageExist(planVoyageResultBean.getPlanVoyageHeader());
			//boolean isVesselExist=planVoyageService.checkVesselExist(planVoyageResultBean.getPlanVoyageHeader());
			/*if(voyageId.indexOf("-") != -1){
				 voyageArr=voyageId.split("-");
				 vesselCode=voyageArr[0];
			}else{
				isVesselExist=false;
			}*/
				/*if(!isVesselExist || !planVoyageResultBean.getPlanVoyageHeader().getVesselCode().equalsIgnoreCase(vesselCode)){
					result.setMessage("Invalid Vessel Code in voyage field.");
				}else */if(isVoyageExist){
					result.setMessage("Voyage already Exist.");
				}else{
					result.setSuccess(planVoyageService.saveVoyageCreationHeader(planVoyageResultBean));
				}

		} catch (Exception e) {
			e.printStackTrace();
		}finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(beanLog,"F3487","","SAVE");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return result;
	}
	
	@RequestMapping(value="/checkVesselVoyage",method = RequestMethod.POST)
	public PlanVoyageResultBean checkVesselVoyage(@RequestBody VoyageBean voyageBean){
		PlanVoyageResultBean planVoyageResultBean=new PlanVoyageResultBean();
			planVoyageResultBean=planVoyageService.checkVesselVoyage(voyageBean);
		return planVoyageResultBean;
	}
	@RequestMapping(value = "/getVesselOperator", method = RequestMethod.POST)
	public PlanVoyageResultBean getVesselOperator() throws Exception {
		PlanVoyageResultBean planVoyageResultBean = new PlanVoyageResultBean();	 
		try {		 
			planVoyageResultBean.setMloShortNameList(planVoyageService.getMloList());
			planVoyageResultBean.setSuccess(true);
		} catch (Exception e) {

		}
		return planVoyageResultBean;
	}
	
	@RequestMapping(value = "/checkprojectDeclaration")
	public @ResponseBody VoyageBean checkprojectDeclaration(@RequestParam("vesselCode") String vesselCode,@RequestParam("sectorId") String sectorId) throws Exception {
		VoyageBean bean = new VoyageBean();
		try {
			bean = planVoyageService.checkprojectDeclaration(vesselCode,sectorId);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return bean;
	}
	
	@RequestMapping(value = "/getPreviousVoyage", method = RequestMethod.POST)
	public PlanVoyageResultBean getPreviousVoyage(@RequestBody VoyageBean voyageBean) {
		PlanVoyageResultBean result = new PlanVoyageResultBean();
		try {
			result = planVoyageService.getPreviousVoyage(voyageBean);
			if (!result.isSuccess()) {
				result.setSuccess(false);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	@RequestMapping("/getPreVoyageEstiDetails")
	public @ResponseBody PlanVoyageResultBean PreVoyageEstiDetails( @RequestParam(value = "vesselCode") String vesselCode,
	        @RequestParam(value = "voyageNo") String voyageNo) throws CustomException {
		PlanVoyageResultBean result = new PlanVoyageResultBean();
		List<PreVoyageEstimationBean> sectorList1 = new ArrayList<>();

		try {

			sectorList1 = planVoyageService.getPreVoyageEstiDetails(vesselCode, voyageNo);
			result.setSectorList1(sectorList1);
			result.setSuccess(true);

		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}

		return result;
	}
	
	
}
