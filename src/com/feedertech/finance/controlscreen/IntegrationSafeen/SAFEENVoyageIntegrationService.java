package com.feedertech.finance.controlscreen.IntegrationSafeen;

public interface SAFEENVoyageIntegrationService {

	public String safeenCountryMasterSync(String input);

	public String safeenVoyageSync(String input);

	public String safeenActivityMasterSync(String input);

	public String safeenPortMasterSync(String input);

	public String safeenDistanceMasterSync(String input);

	public String safeenSectorMasterSync(String input);

	public String safeenVesselMasterSync(String input);

	public String safeenCompanyMasterSync(String input);

	public String safeenSectorPortMasterSync(String input);

	public String safeenVendorMasterSync(String input);

	public SAFEENVoyageIntegrationResultBean safeenVoyageSyncService();

	public SAFEENVoyageIntegrationResultBean safeenVesselSyncService();

}
