package com.feedertech.finance.controlscreen.Integration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
//import com.sun.jersey.api.client.ClientResponse;

import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping(value = "app/gfsIntegration")
public class GFSVoyageIntegrationController {

	@Autowired
	private GFSVoyageIntegrationService gfsvoyageintegrationservice;

	@RequestMapping("/syncVoyage")
	public @ResponseBody GFSVoyageIntegrationResultBean syncCrDtls(@RequestParam("voyageId") String voyageId)
			throws CustomException {

		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			bean = gfsvoyageintegrationservice.getVoyageSyncDetails(voyageId,"Manual Sync");
		} catch (Exception e) {
			bean.setSuccess(false);
			bean.setErrormessage(e.getMessage());
			e.printStackTrace();
		}

		return bean;
	}
	
	
	@RequestMapping("/syncScheduleVoyage")
	public @ResponseBody GFSVoyageIntegrationResultBean syncScheduleVoyage(@RequestParam("voyageId") String voyageId)
			throws CustomException {

		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			bean = gfsvoyageintegrationservice.syncScheduleVoyage(voyageId,"Schedule Voyage Manual Sync");
		} catch (Exception e) {
			bean.setSuccess(false);
			bean.setErrormessage(e.getMessage());
			e.printStackTrace();
		}

		return bean;
	}
	
	
	@RequestMapping("/activitySync")
	public @ResponseBody GFSVoyageIntegrationResultBean activitySync(@RequestParam("activitycode") String activitycode)
			throws CustomException {

		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			bean = gfsvoyageintegrationservice.activitySync(activitycode,"Manual Sync");
		} catch (Exception e) {
			bean.setSuccess(false);
			bean.setErrormessage(e.getMessage());
			e.printStackTrace();
		}

		return bean;
	}
	
	@RequestMapping("/countrySync")
	public @ResponseBody GFSVoyageIntegrationResultBean countrySync(@RequestParam("countryid") String countryid)
			throws CustomException {

		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			bean = gfsvoyageintegrationservice.countrySync(countryid,"Manual Sync");
		} catch (Exception e) {
			bean.setSuccess(false);
			bean.setErrormessage(e.getMessage());
			e.printStackTrace();
		}

		return bean;
	}
	
	@RequestMapping("/portSync")
	public @ResponseBody GFSVoyageIntegrationResultBean portSync(@RequestParam("portcode") String portcode)
			throws CustomException {

		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			bean = gfsvoyageintegrationservice.portSync(portcode,"Manual Sync");
		} catch (Exception e) {
			bean.setSuccess(false);
			bean.setErrormessage(e.getMessage());
			e.printStackTrace();
		}

		return bean;
	}
	
	@RequestMapping("/distanceSync")
	public @ResponseBody GFSVoyageIntegrationResultBean distanceSync(@RequestParam("distanceNo") String distanceNo)
			throws CustomException {

		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			bean = gfsvoyageintegrationservice.distanceSync(distanceNo,"Manual Sync");
		} catch (Exception e) {
			bean.setSuccess(false);
			bean.setErrormessage(e.getMessage());
			e.printStackTrace();
		}

		return bean;
	}
	
	@RequestMapping("/sectorMasterSync")
	public @ResponseBody GFSVoyageIntegrationResultBean sectorMasterSync(@RequestParam("sectorcode") String sectorcode)
			throws CustomException {

		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			bean = gfsvoyageintegrationservice.sectorMasterSync(sectorcode,"Manual Sync");
		} catch (Exception e) {
			bean.setSuccess(false);
			bean.setErrormessage(e.getMessage());
			e.printStackTrace();
		}

		return bean;
	}
	
	@RequestMapping("/vesselMasterSync")
	public @ResponseBody GFSVoyageIntegrationResultBean vesselMasterSync(@RequestParam("vesselcode") String vesselcode)
			throws CustomException {

		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			bean = gfsvoyageintegrationservice.vesselMasterSync(vesselcode,"Manual Sync");
		} catch (Exception e) {
			bean.setSuccess(false);
			bean.setErrormessage(e.getMessage());
			e.printStackTrace();
		}

		return bean;
	}
	
	@RequestMapping("/companyMasterSync")
	public @ResponseBody GFSVoyageIntegrationResultBean companyMasterSync(@RequestParam("companycode") String companycode)
			throws CustomException {

		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			bean = gfsvoyageintegrationservice.companyMasterSync(companycode,"Manual Sync");
		} catch (Exception e) {
			bean.setSuccess(false);
			bean.setErrormessage(e.getMessage());
			e.printStackTrace();
		}

		return bean;
	}
	
	@RequestMapping("/vendorMasterSync")
	public @ResponseBody GFSVoyageIntegrationResultBean vendorMasterSync(@RequestParam("vendorCode") String vendorCode)
			throws CustomException {

		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			bean = gfsvoyageintegrationservice.vendorMasterSync(vendorCode,"Manual Sync");
		} catch (Exception e) {
			bean.setSuccess(false);
			bean.setErrormessage(e.getMessage());
			e.printStackTrace();
		}

		return bean;
	}
	
	
	
	@RequestMapping("/safeenTestService")
	public @ResponseBody GFSVoyageIntegrationResultBean syncList() throws Exception {
		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			bean = gfsvoyageintegrationservice.safeenTestService();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
	
	@RequestMapping("/userSync")
	public @ResponseBody GFSVoyageIntegrationResultBean userSync(@RequestParam("empId") String empId)
			throws CustomException {

		GFSVoyageIntegrationResultBean bean = new GFSVoyageIntegrationResultBean();
		try {
			bean = gfsvoyageintegrationservice.userSync(empId, "Manual Sync");
		} catch (Exception e) {
			bean.setSuccess(false);
			bean.setErrormessage(e.getMessage());
			e.printStackTrace();
		}

		return bean;
	}
	


}
