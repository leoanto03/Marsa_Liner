package com.feedertech.finance.controlscreen.Integration;

import java.util.List;


public interface GFSVoyageIntegrationDAO {

	//GFSVoyageIntegrationResultBean voyageSync(List<GFSVoyageBean> voyageBean, String voyageId) throws CustomException;

	GFSVoyageIntegrationResultBean getVoyageSyncDetails(String voyageId, String methodName);

	public int getSyncVoyageCheck();

	public GFSVoyageIntegrationResultBean activitySync(String activitycode, String methodName);

	public GFSVoyageIntegrationResultBean countrySync(String countryid, String methodName);

	public GFSVoyageIntegrationResultBean portSync(String portcode, String methodName);

	public GFSVoyageIntegrationResultBean distanceSync(String distanceNo, String methodName);

	public GFSVoyageIntegrationResultBean sectorMasterSync(String sectorcode, String methodName);

	public GFSVoyageIntegrationResultBean vesselMasterSync(String vesselcode, String methodName);

	public GFSVoyageIntegrationResultBean companyMasterSync(String companycode, String methodName);

	public GFSVoyageIntegrationResultBean vendorMasterSync(String vendorCode, String methodName);

	GFSVoyageIntegrationResultBean safeenTestService();

	//GFSVoyageIntegrationResultBean safeenTestService(String empId, String string);

	GFSVoyageIntegrationResultBean userSync(String empId, String string);

	GFSVoyageIntegrationResultBean syncScheduleVoyage(String voyageId, String string);

}
