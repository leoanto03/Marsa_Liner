package com.feedertech.operations.service.serviceReport;

import java.util.List;


public interface PortRotationService {

	List<PortRotationBean> getServiceList(int limit, int offset) throws Exception;

	/*public RobResultBean getPort();*/

	public PortRotationResultBean addDistance(PortRotationBean objDistanceBean) throws Exception;

	public PortRotationBean getserviceValues(String robNo) throws Exception;

	public PortRotationResultBean updateService(PortRotationBean objBean) throws Exception;

	public boolean deleteRob(String dNo) throws Exception;
	
	public PortRotationBean getvesseldetails(String vesselcode) throws Exception; 

	public PortRotationResultBean getport() throws Exception;
	
	public PortRotationResultBean getsector() throws Exception;
	
	public PortRotationResultBean editView(String dNo) throws Exception;
	
	public PortRotationResultBean excelExport(String path, int dNo, String port) throws Exception;
	
	
	public PortRotationResultBean getprojectschedularDtl() throws Exception;
	
	public PortRotationResultBean getPortCostDetails(String portCodes) throws Exception;

	PortRotationResultBean porjectView(int dNo, String port) throws Exception;

	PortRotationResultBean porjectcost(int dNo) throws Exception;

	PortRotationResultBean getgetvesseldetails() throws Exception;

	PortRotationResultBean getproformadetails(PortRotationBean proformadetails);

	PortRotationResultBean getportdetails(PortRotationBean objDistanceBean);

	PortRotationResultBean saveprofodetails(PortRotationBean objDistanceBean);

	PortRotationResultBean saveportcostlist(PortRotationBean objDistanceBean);

	

}
