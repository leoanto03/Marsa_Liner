package com.feedertech.finance.controlscreen.IntegrationSafeen;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SAFEENVoyageIntegrationServiceImpl implements SAFEENVoyageIntegrationService {

	@Autowired
	SAFEENVoyageIntegrationDAO safeenvoyageintegrationDAO;

	@Override
	public String safeenCountryMasterSync(String country) {
		// TODO Auto-generated method stub
		return safeenvoyageintegrationDAO.safeenCountryMasterSync(country);
	}

	@Override
	public String safeenVoyageSync(String input) {
		// TODO Auto-generated method stub
		return safeenvoyageintegrationDAO.safeenVoyageSync(input);
	}

	@Override
	public String safeenActivityMasterSync(String input) {
		// TODO Auto-generated method stub
		return safeenvoyageintegrationDAO.safeenActivityMasterSync(input);
	}

	@Override
	public String safeenPortMasterSync(String input) {
		// TODO Auto-generated method stub
		return safeenvoyageintegrationDAO.safeenPortMasterSync(input);
	}

	@Override
	public String safeenDistanceMasterSync(String input) {
		// TODO Auto-generated method stub
		return safeenvoyageintegrationDAO.safeenDistanceMasterSync(input);
	}

	@Override
	public String safeenSectorMasterSync(String input) {
		// TODO Auto-generated method stub
		return safeenvoyageintegrationDAO.safeenSectorMasterSync(input);
	}

	@Override
	public String safeenVesselMasterSync(String input) {
		// TODO Auto-generated method stub
		return safeenvoyageintegrationDAO.safeenVesselMasterSync(input);
	}

	@Override
	public String safeenCompanyMasterSync(String input) {
		// TODO Auto-generated method stub
		return safeenvoyageintegrationDAO.safeenCompanyMasterSync(input);
	}

	@Override
	public String safeenSectorPortMasterSync(String input) {
		// TODO Auto-generated method stub
		return safeenvoyageintegrationDAO.safeenSectorPortMasterSync(input);
	}

	@Override
	public String safeenVendorMasterSync(String input) {
		// TODO Auto-generated method stub
		return safeenvoyageintegrationDAO.safeenVendorMasterSync(input);
	}

	@Override
	public SAFEENVoyageIntegrationResultBean safeenVoyageSyncService() {
		// TODO Auto-generated method stub
		return safeenvoyageintegrationDAO.safeenVoyageSyncService();
	}
	
	@Override
	public SAFEENVoyageIntegrationResultBean safeenVesselSyncService() {
		// TODO Auto-generated method stub
		return safeenvoyageintegrationDAO.safeenVesselSyncService();
	}

}
