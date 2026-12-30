package com.feedertech.operations.voyage.thirdPartyVoyage;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.auditlog.AuditLogDAO;
import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.voyage.planVoyage.PlanVoyageResultBean;
import com.feedertech.operations.voyage.planVoyage.VoyageBean;
import com.feedertech.operations.voyage.scheduleVoyage.ScheduleVoyageService;

@RestController
@RequestMapping("/voyage/thirdPartyVoyage")
public class ThirdPartyVoyageController {

	@Autowired
	public ThirtyPartyVoyageService thirtyPartyVoyageService;

	@Autowired
	public ScheduleVoyageService scheduleVoyageService;

	@Autowired
	AuditLogDAO auditLogDao;
	
	//private final static Logger LOGGER = LoggerFactory.getLogger(ThirdPartyVoyageController.class);

	@RequestMapping(value = "/getThirdPartyVoyageList", method = RequestMethod.POST)
	public ThirdPartyVoyageResultBean getThirdPartyVoyageList(@RequestBody ThirdPartyVoyageBean thirdPartyVoyageBean) throws Exception {
		ThirdPartyVoyageResultBean thirdPartyVoyageResultBean = new ThirdPartyVoyageResultBean();
		List<ThirdPartyVoyageBean> thirdPartyVoyageList = new ArrayList<>();
		List<ThirdPartyVoyageBean> vesselList = new ArrayList<>();
		String formCode = thirdPartyVoyageBean.getFormCode();
		System.out.println(formCode);
		try {
			thirdPartyVoyageList = thirtyPartyVoyageService.getThirdPartyVoyageList(thirdPartyVoyageBean, thirdPartyVoyageBean.getFormCode());
			vesselList = thirtyPartyVoyageService.getVesselList(formCode);
			thirdPartyVoyageResultBean.setThirdPartyVoyageList(thirdPartyVoyageList);
			thirdPartyVoyageResultBean.setVesselList(vesselList);
			thirdPartyVoyageResultBean.setActivityTypes(thirtyPartyVoyageService.getActivityTypes());
			thirdPartyVoyageResultBean.setSuccess(true);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		} finally {
			try {
				Object beanLog = new Object();
				auditLogDao.auditLogForInsertList(new Object(), "F0110", "", "List");
			} catch (Exception e) {
				// TODO: handle exception
				e.printStackTrace();
			}
		}
		return thirdPartyVoyageResultBean;
	}

	@RequestMapping(value = "/addThirdPartyHeaderList", method = RequestMethod.POST)
	public ThirdPartyVoyageResultBean getPlanVoyageHeaderList(@RequestParam("formCode") String formCode,@RequestParam("voyageId") String voyageId) throws Exception {
		ThirdPartyVoyageResultBean thirdPartyVoyageResultBean = new ThirdPartyVoyageResultBean();
		List<ThirdPartyVoyageBean> vesselList = new ArrayList<>();
		List<ThirdPartyVoyageBean> vesselList1 = new ArrayList<>();
		List<ThirdPartyVoyageBean> activityTypes = new ArrayList<>();
		try {
			vesselList = thirtyPartyVoyageService.getVesselListWithOutOwnParty(formCode);
			vesselList1 = thirtyPartyVoyageService.getVesselListWithOutOwnParty1(formCode);
			activityTypes = thirtyPartyVoyageService.getActivityTypes();
			thirdPartyVoyageResultBean.setVesselList(vesselList);
			thirdPartyVoyageResultBean.setVesselList1(vesselList1);
			thirdPartyVoyageResultBean.setActivityTypes(activityTypes);
			thirdPartyVoyageResultBean.setMloShortNameList(thirtyPartyVoyageService.getMloList(voyageId));
			thirdPartyVoyageResultBean.setSuccess(true);
		} catch (Exception e) {

		}
		return thirdPartyVoyageResultBean;
	}

	@RequestMapping(value = "/getServiceList", method = RequestMethod.POST)
	public ThirdPartyVoyageResultBean getServiceList(@RequestBody ThirdPartyVoyageBean voyageBean) throws Exception {
		ThirdPartyVoyageResultBean thirdPartyVoyageResultBean = new ThirdPartyVoyageResultBean();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		List<ThirdPartyVoyageBean> serviceList = new ArrayList<>();
		try {
			serviceList = thirtyPartyVoyageService.getServiceList(voyageBean, userDetails.getCompanyCode());
			thirdPartyVoyageResultBean.setServiceList(serviceList);
			thirdPartyVoyageResultBean.setSuccess(true);
		} catch (Exception e) {

		}
		return thirdPartyVoyageResultBean;
	}

	@SuppressWarnings("unchecked")
	@RequestMapping(value = "/getVoyageDtlList", method = RequestMethod.POST)
	public ThirdPartyVoyageResultBean getVoyageDtlList(@RequestBody ThirdPartyVoyageBean voyageBean) throws Exception {
		ThirdPartyVoyageResultBean thirdPartyVoyageResultBean = new ThirdPartyVoyageResultBean();
		List<ThirdPartyVoyagePortBean> portList = new ArrayList<>();
		List<ThirdPartyVoyagePortBean> voyageDtlList = new ArrayList<>();
		try {
			portList = thirtyPartyVoyageService.getPortList(voyageBean);
			//if (!voyageBean.getSectorId().equalsIgnoreCase("ADHOC-SIN")) {
			if (!voyageBean.getSectorId().matches("ADHOC-SIN|ADHOC AGI|ADHOCFME|ADHOCCISC")) {
				voyageDtlList = thirtyPartyVoyageService.getVoyageDtlList(voyageBean, portList);
			} else {
				ThirdPartyVoyagePortBean portBean = new ThirdPartyVoyagePortBean();
				portBean.setVesselCode(voyageBean.getVesselCode());
				portBean.setBerthingHour("2");
				portBean.setBerthingMin("0");
				portBean.setPortStayHour("2");
				portBean.setPortStayMin("0");
				portBean.setPortStayContHour("2");
				portBean.setSteamingContHour("0");
				portBean.setSpeed(14);
				voyageDtlList.add(portBean);
			}
			thirdPartyVoyageResultBean.setPortList(portList);
			thirdPartyVoyageResultBean.setVoyageDtlList(voyageDtlList);
			thirdPartyVoyageResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return thirdPartyVoyageResultBean;
	}

	@RequestMapping(value = "/getDistance", method = RequestMethod.POST)
	public String getDistance(@RequestParam(value = "fromPort") String fromPort, @RequestParam(value = "toPort") String toPort) throws Exception {
		String distance = "";
		try {
			distance = thirtyPartyVoyageService.getDistance(fromPort, toPort);
		} catch (Exception e) {
			//LOGGER.error("Error", e);
			throw new CustomException();
		}
		return distance;
	}

	@RequestMapping(value = "/saveThirdPartyVoyage", method = RequestMethod.POST)
	public String saveThirdPartyVoyage(@RequestBody ThirdPartyVoyageResultBean thirdPartyVoyageResultBean) throws Exception {
		String Status = "false";
		String purchaseQutMsg = "";
		JSONObject result = new JSONObject();
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		ThirdPartyVoyageResultBean resultBean = new ThirdPartyVoyageResultBean();
		try {
			ThirdPartyVoyageBean portCheckInServiceMaster = thirtyPartyVoyageService.checkPortAvailInSectorMaster(thirdPartyVoyageResultBean.getThirtyPartyVoyageHeader().getSectorId(), thirdPartyVoyageResultBean.getVoyageDtlList());

			ThirdPartyVoyageBean samePolPodCheck = thirtyPartyVoyageService.checkSamePortPair(thirdPartyVoyageResultBean.getVoyageDtlList());

			ThirdPartyVoyageBean prePODandCrrPOLCheck = thirtyPartyVoyageService.prePODandCurrPOLmatch(thirdPartyVoyageResultBean.getVoyageDtlList());

			/* <----------Check Point----------------> */
			if (!portCheckInServiceMaster.isPortCheckInServiceMaster()) {
			if (!samePolPodCheck.isSamePolPodCheck()) {
				if (!prePODandCrrPOLCheck.isPrePODandCrrPOLCheck()) {
					
			boolean isServiceExist = thirtyPartyVoyageService.checkServiceExist(thirdPartyVoyageResultBean.getThirtyPartyVoyageHeader(), userDetails.getCompanyCode());
			//String companyOfService=thirtyPartyVoyageService.getCompanyOfService(thirdPartyVoyageResultBean.getThirtyPartyVoyageHeader());
			if (thirdPartyVoyageResultBean.getVoyageFlag().equals("S")) {
//				if (isServiceExist) {
					Status = thirtyPartyVoyageService.saveThirdPartyVoyage(thirdPartyVoyageResultBean);
					/*if (!companyOfService.equalsIgnoreCase("C0001")) {
						Status = thirtyPartyVoyageService.saveThirdPartyVoyage(thirdPartyVoyageResultBean);
					}else{
						thirdPartyVoyageResultBean = thirtyPartyVoyageService.checkPurchaseQuotValid(thirdPartyVoyageResultBean);
						purchaseQutMsg = thirdPartyVoyageResultBean.getMessage();
						if (thirdPartyVoyageResultBean.isSuccess()) {
							Status = thirtyPartyVoyageService.saveThirdPartyVoyage(thirdPartyVoyageResultBean);
						}
					}*/
//				} else {
//					String serviceLocation = thirtyPartyVoyageService.getLocationOfService(thirdPartyVoyageResultBean.getThirtyPartyVoyageHeader().getSectorId());
//					Status = serviceLocation;
//				}
			} else {
				resultBean = thirtyPartyVoyageService.updateThirdPartyVoyage(thirdPartyVoyageResultBean);
				/*boolean isValidDate = thirtyPartyVoyageService.checkValidationDate(thirdPartyVoyageResultBean.getThirtyPartyVoyageHeader().getOldVoyageId());
					if (!companyOfService.equalsIgnoreCase("C0001") || !isValidDate) {
						resultBean = thirtyPartyVoyageService.updateThirdPartyVoyage(thirdPartyVoyageResultBean);
					}else{
						thirdPartyVoyageResultBean = thirtyPartyVoyageService.checkPurchaseQuotValid(thirdPartyVoyageResultBean);
						purchaseQutMsg = thirdPartyVoyageResultBean.getMessage();
						if (thirdPartyVoyageResultBean.isSuccess()) {
							resultBean = thirtyPartyVoyageService.updateThirdPartyVoyage(thirdPartyVoyageResultBean);
						}
					}*/
				
				Status=resultBean.isSuccess()?"true":"false";
			}

			if(Status.equalsIgnoreCase("PreviousVoyage")) {
				result.put("status", Status);
				result.put("message", "Next Voyage Available flag was marked as 'No' for the provided Previous voyage "+thirdPartyVoyageResultBean.getThirtyPartyVoyageHeader().getVoyageNo());
			}else if(Status.equalsIgnoreCase("PreviousVoyageField")) {
				result.put("status", Status);
				result.put("message", "Please provide Previous voyage or else if this is first voyage, please select the Is First Voyage checkbox and then try to save the voyage..!");
			}else {
			result.put("status", Status);
			result.put("message", resultBean.getMessage());
			}
			/*result.put("purchaseQutMsg", purchaseQutMsg);
			result.put("removedIndex", thirdPartyVoyageResultBean.getRemovedIndex());
			result.put("purchaseQuotMailMsg", thirdPartyVoyageResultBean.getPurchaseQuotMailMsg());*/
		} else {
			result.put("status", Status);
			result.put("message",prePODandCrrPOLCheck.getMessge().toString() + " Current From port and Previous To port is not matching. Please verify and clear to save");							
		}
	} else {
		result.put("status", Status);
		result.put("message",samePolPodCheck.getMessge().toString() + " From Port & To Port are same, Please verify and clear to save");					
	}
		} else {
			result.put("status", Status);
			result.put("message",portCheckInServiceMaster.getMessge().toString());					
		}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result.toString();
	}

	@RequestMapping(value = "/getEditThirdPartyHeaderList", method = RequestMethod.POST)
	public ThirdPartyVoyageResultBean getEditThirdPartyHeaderList(@RequestBody ThirdPartyVoyageBean voyageBean) throws Exception {
		ThirdPartyVoyageResultBean thirdPartyVoyageResultBean = new ThirdPartyVoyageResultBean();
		List<ThirdPartyVoyageBean> editVoyageHeaderData = new ArrayList<>();
		boolean voyagePortRotationCheck = false;

		try {
			editVoyageHeaderData = thirtyPartyVoyageService.getEditVoyageHeader(voyageBean);
			voyagePortRotationCheck = thirtyPartyVoyageService.getVoyPortRotCheck(voyageBean.getVoyageId());
            thirdPartyVoyageResultBean.setEditThirdPartyVoyageHeaderList(editVoyageHeaderData);
			thirdPartyVoyageResultBean.setSuccess(true);
			thirdPartyVoyageResultBean.setVoyRotCheck(voyagePortRotationCheck);

		} catch (Exception e) {

		}
		return thirdPartyVoyageResultBean;
	}

	@RequestMapping(value = "/getEditVoyageDtlList", method = RequestMethod.POST)
	public ThirdPartyVoyageResultBean getEditVoyageDtlList(@RequestBody ThirdPartyVoyageBean voyageBean) throws Exception {
		ThirdPartyVoyageResultBean thirdPartyVoyageResultBean = new ThirdPartyVoyageResultBean();
		List<ThirdPartyVoyagePortBean> portList = new ArrayList<>();
		List<ThirdPartyVoyagePortBean> editVoyageDtlList = new ArrayList<>();
		ThirdPartyVoyagePortBean totalTime = new ThirdPartyVoyagePortBean();
		List<Object> voyageList = new ArrayList<>();
		try {
			portList = thirtyPartyVoyageService.getPortList(voyageBean);
			editVoyageDtlList = thirtyPartyVoyageService.getEditVoyageDtlList(voyageBean);
			thirdPartyVoyageResultBean.setPortList(portList);
			thirdPartyVoyageResultBean.setVoyageDtlList(editVoyageDtlList);
			thirdPartyVoyageResultBean.setSuccess(true);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return thirdPartyVoyageResultBean;
	}

	@RequestMapping(value = "/deleteThirdPartyVoyage", method = RequestMethod.POST)
	public boolean deletePlanVoyage(@RequestBody String voyageId) {
		boolean result = false;
		try {
			result = thirtyPartyVoyageService.deleteThirdPartyVoyage(voyageId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}
	
	@RequestMapping(value = "/checkglvoyage", method = RequestMethod.POST)
	public boolean checkglvoyage(@RequestBody String voyageId) {
		boolean result = false;
		try {
			result = thirtyPartyVoyageService.checkglvoyage(voyageId);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return result;
	}

	@RequestMapping(value = "/getVoyageList")
	public ThirdPartyVoyageResultBean getVoyageList(@RequestBody ThirdPartyVoyageBean thirdPartyVoyageBean) {
		ThirdPartyVoyageResultBean thirdPartyVoyageResultBean = new ThirdPartyVoyageResultBean();
		try {
			thirdPartyVoyageResultBean.setVoyageList(thirtyPartyVoyageService.getVoyageList(thirdPartyVoyageBean));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return thirdPartyVoyageResultBean;
	}

	@RequestMapping(value = "/sendMail", method = RequestMethod.POST)
	public ThirdPartyVoyageResultBean sendMail(@RequestBody ThirdPartyVoyageResultBean thirdPartyVoyageResultBean) {
		ThirdPartyVoyageResultBean resultBean = new ThirdPartyVoyageResultBean();
		boolean result = false;
		try {
			thirdPartyVoyageResultBean.getThirtyPartyVoyageHeader().setVesselName(
					scheduleVoyageService.getVesselName(thirdPartyVoyageResultBean.getThirtyPartyVoyageHeader().getVesselCode()));
			result = thirtyPartyVoyageService.sendMail(thirdPartyVoyageResultBean);
			resultBean.setSuccess(result);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	
	@RequestMapping(value = "/sendMailForPurchaseQuote", method = RequestMethod.POST)
	public ThirdPartyVoyageResultBean sendMailForPurchaseQuote(@RequestBody ThirdPartyVoyageResultBean thirdPartyVoyageResultBean) {
		ThirdPartyVoyageResultBean resultBean = new ThirdPartyVoyageResultBean();
		boolean result = false;
		try {
			thirdPartyVoyageResultBean.getThirtyPartyVoyageHeader().setVesselName(
					scheduleVoyageService.getVesselName(thirdPartyVoyageResultBean.getThirtyPartyVoyageHeader().getVesselCode()));
			result = thirtyPartyVoyageService.sendMailForPurchaseQuote(thirdPartyVoyageResultBean);
			resultBean.setSuccess(result);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return resultBean;
	}
	@RequestMapping(value="/saveVoyagePriority",method = RequestMethod.POST)
	public PlanVoyageResultBean saveVoyagePriority(@RequestBody ThirdPartyVoyageResultBean thirdPartyVoyageResultBean){
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		PlanVoyageResultBean resultBean =new PlanVoyageResultBean();
		try{
			resultBean.setSuccess(thirtyPartyVoyageService.saveVoyagePriority(thirdPartyVoyageResultBean,userDetails.getUserId()));
		}catch(Exception e){
			e.printStackTrace();
		}
		return resultBean;
	
	}
	
	 @RequestMapping(value="/editVoyagePriority",method = RequestMethod.POST)
	public ThirdPartyVoyageResultBean editVoyagePriority(@RequestBody String voyageId){
		 ThirdPartyVoyageResultBean thirdPartyVoyageResultBean =new ThirdPartyVoyageResultBean();
		try{
			thirdPartyVoyageResultBean.setPriorityTab(thirtyPartyVoyageService.editVoyagePriority(voyageId));
			thirdPartyVoyageResultBean.setVesselTab(thirtyPartyVoyageService.editVesselAllocation(voyageId));
			if(thirdPartyVoyageResultBean.getVesselTab().size() > 0){
				thirdPartyVoyageResultBean.setVesFromDate(thirdPartyVoyageResultBean.getVesselTab().get(0).getVesFromDate());
				thirdPartyVoyageResultBean.setVesToDate(thirdPartyVoyageResultBean.getVesselTab().get(0).getVesToDate());
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		return thirdPartyVoyageResultBean;
	}
	
	@RequestMapping(value="/getVesselAllocationList",method = RequestMethod.POST)
	public ThirdPartyVoyageResultBean getVesselAllocationList(@RequestBody VoyageBean voyageBean){
		ThirdPartyVoyageResultBean thirdPartyVoyageResultBean =new ThirdPartyVoyageResultBean();
		try{
			thirdPartyVoyageResultBean.setVesselTab(thirtyPartyVoyageService.getVesselAllocationList(voyageBean));
			thirdPartyVoyageResultBean.setPriorityTab(thirtyPartyVoyageService.getPriorityAllocationList(voyageBean));
		}catch(Exception e){
			e.printStackTrace();
		}
		return thirdPartyVoyageResultBean;
	}
	
	@RequestMapping(value = "/exportExcel", method = RequestMethod.POST)
	public ThirdPartyVoyageResultBean exportExcel(@RequestBody ThirdPartyVoyageBean bean, HttpServletRequest request) {
		ThirdPartyVoyageResultBean resBean = new ThirdPartyVoyageResultBean();
		resBean.setSuccess(true);
		try {
			String filePath = request.getServletContext().getRealPath("/assets/excelDocument");
			thirtyPartyVoyageService.exportExcel(bean, filePath);
		} catch(Exception e) {
			resBean.setSuccess(false);
			resBean.setMessage("Error while exporting Excel");
			e.printStackTrace();
		}
		
		return resBean;
	}
}
