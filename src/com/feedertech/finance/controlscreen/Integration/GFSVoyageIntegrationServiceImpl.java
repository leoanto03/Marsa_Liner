package com.feedertech.finance.controlscreen.Integration;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GFSVoyageIntegrationServiceImpl implements GFSVoyageIntegrationService {

	@Autowired
	GFSVoyageIntegrationDAO gfsvoyageintegrationDAO;

	@Override
	public GFSVoyageIntegrationResultBean getVoyageSyncDetails(String voyageId, String methodName) {
		// TODO Auto-generated method stub
		return gfsvoyageintegrationDAO.getVoyageSyncDetails(voyageId,methodName);
	}

	@Override
	public int getSyncVoyageCheck() {
		// TODO Auto-generated method stub
		return gfsvoyageintegrationDAO.getSyncVoyageCheck();
	}

	@Override
	public GFSVoyageIntegrationResultBean activitySync(String activitycode, String methodName) {
		// TODO Auto-generated method stub
		return gfsvoyageintegrationDAO.activitySync(activitycode,methodName);
	}

	@Override
	public GFSVoyageIntegrationResultBean countrySync(String countryid, String methodName) {
		// TODO Auto-generated method stub
		return gfsvoyageintegrationDAO.countrySync(countryid,methodName);
	}

	@Override
	public GFSVoyageIntegrationResultBean portSync(String portcode, String methodName) {
		// TODO Auto-generated method stub
		return gfsvoyageintegrationDAO.portSync(portcode,methodName);
	}

	@Override
	public GFSVoyageIntegrationResultBean distanceSync(String distanceNo, String methodName) {
		// TODO Auto-generated method stub
		return gfsvoyageintegrationDAO.distanceSync(distanceNo,methodName);
	}

	@Override
	public GFSVoyageIntegrationResultBean sectorMasterSync(String sectorcode, String methodName) {
		// TODO Auto-generated method stub
		return gfsvoyageintegrationDAO.sectorMasterSync(sectorcode,methodName);
	}

	@Override
	public GFSVoyageIntegrationResultBean vesselMasterSync(String vesselcode, String methodName) {
		// TODO Auto-generated method stub
		return gfsvoyageintegrationDAO.vesselMasterSync(vesselcode,methodName);
	}

	@Override
	public GFSVoyageIntegrationResultBean companyMasterSync(String companycode, String methodName) {
		// TODO Auto-generated method stub
		return gfsvoyageintegrationDAO.companyMasterSync(companycode,methodName);
	}

	@Override
	public GFSVoyageIntegrationResultBean vendorMasterSync(String vendorCode, String methodName) {
		// TODO Auto-generated method stub
		return gfsvoyageintegrationDAO.vendorMasterSync(vendorCode,methodName);
	}

	@Override
	public GFSVoyageIntegrationResultBean safeenTestService() {
		// TODO Auto-generated method stub
		return gfsvoyageintegrationDAO.safeenTestService();
	}

	@Override
	public GFSVoyageIntegrationResultBean userSync(String empId, String string) {
		// TODO Auto-generated method stub
		return gfsvoyageintegrationDAO.userSync(empId,string);
	}

	@Override
	public GFSVoyageIntegrationResultBean syncScheduleVoyage(String voyageId, String string) {
		// TODO Auto-generated method stub
		return gfsvoyageintegrationDAO.syncScheduleVoyage(voyageId,string);
	}

}
