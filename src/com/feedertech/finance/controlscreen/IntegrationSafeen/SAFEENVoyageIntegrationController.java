package com.feedertech.finance.controlscreen.IntegrationSafeen;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.feedertech.common.util.CustomException;

@RestController
@RequestMapping(value = "app/safeenIntegration")
public class SAFEENVoyageIntegrationController {

	@Autowired
	private SAFEENVoyageIntegrationService safeenintegrationservice;

	// SAFEEN SYNC Services//
	@RequestMapping("/safeenVoyageSync")
	public @ResponseBody String safeenVoyageSync(@RequestBody String input) throws CustomException {
		String bean = "";
		try {
			bean = safeenintegrationservice.safeenVoyageSync(input);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}

	@RequestMapping("/safeenActivityMasterSync")
	public @ResponseBody String safeenActivityMasterSync(@RequestBody String input) throws CustomException {
		String bean = "";
		try {
			bean = safeenintegrationservice.safeenActivityMasterSync(input);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}

	@RequestMapping("/safeenCountryMasterSync")
	public @ResponseBody String safeenCountryMasterSync(@RequestBody String input) throws CustomException {
		String bean = "";
		try {
			bean = safeenintegrationservice.safeenCountryMasterSync(input);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}

	@RequestMapping("/safeenPortMasterSync")
	public @ResponseBody String safeenPortMasterSync(@RequestBody String input) throws CustomException {
		String bean = "";
		try {
			bean = safeenintegrationservice.safeenPortMasterSync(input);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}

	@RequestMapping("/safeenDistanceMasterSync")
	public @ResponseBody String safeenDistanceMasterSync(@RequestBody String input) throws CustomException {
		String bean = "";
		try {
			bean = safeenintegrationservice.safeenDistanceMasterSync(input);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}

	@RequestMapping("/safeenSectorMasterSync")
	public @ResponseBody String safeenSectorMasterSync(@RequestBody String input) throws CustomException {
		String bean = "";
		try {
			bean = safeenintegrationservice.safeenSectorMasterSync(input);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}

	@RequestMapping("/safeenSectorPortMasterSync")
	public @ResponseBody String safeenSectorPortMasterSync(@RequestBody String input) throws CustomException {
		String bean = "";
		try {
			bean = safeenintegrationservice.safeenSectorPortMasterSync(input);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}

	@RequestMapping("/safeenVesselMasterSync")
	public @ResponseBody String safeenVesselMasterSync(@RequestBody String input) throws CustomException {
		String bean = "";
		try {
			bean = safeenintegrationservice.safeenVesselMasterSync(input);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}

	@RequestMapping("/safeenCompanyMasterSync")
	public @ResponseBody String safeenCompanyMasterSync(@RequestBody String input) throws CustomException {
		String bean = "";
		try {
			bean = safeenintegrationservice.safeenCompanyMasterSync(input);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}

	@RequestMapping("/safeenVendorMasterSync")
	public @ResponseBody String safeenVendorMasterSync(@RequestBody String input) throws CustomException {
		String bean = "";
		try {
			bean = safeenintegrationservice.safeenVendorMasterSync(input);
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}

	@RequestMapping("/safeenVoyageSyncService")
	public @ResponseBody SAFEENVoyageIntegrationResultBean safeenVoyageSyncService() throws Exception {
		SAFEENVoyageIntegrationResultBean bean = new SAFEENVoyageIntegrationResultBean();
		try {
			bean = safeenintegrationservice.safeenVoyageSyncService();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}
	
	
	@RequestMapping("/safeenVesselSyncService")
	public @ResponseBody SAFEENVoyageIntegrationResultBean safeenVesselSyncService() throws Exception {
		SAFEENVoyageIntegrationResultBean bean = new SAFEENVoyageIntegrationResultBean();
		try {
			bean = safeenintegrationservice.safeenVesselSyncService();
		} catch (Exception e) {
			e.printStackTrace();
		}

		return bean;
	}

}
