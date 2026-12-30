package com.feedertech.operations.service.serviceReport;

import java.util.List;


public interface PortRotationDAO {

	List<PortRotationBean> getServiceList(int limit, int offset) throws Exception;

	public PortRotationResultBean addDistance(PortRotationBean objDistanceBean) throws Exception;

	public PortRotationResultBean updateService(PortRotationBean objBean) throws Exception;

	public PortRotationBean getserviceValues(String dNo) throws Exception;
	
	public PortRotationResultBean editView(String dNo) throws Exception;
	
	public PortRotationResultBean getport() throws Exception;
	
	public PortRotationResultBean getsector() throws Exception;

	public boolean deleteRob(String dNo) throws Exception;
	
	public PortRotationBean getvesseldetails(String vesselcode) throws Exception;
	
	public PortRotationResultBean excelExport(String path,String dNo) throws Exception;
	
	public PortRotationResultBean getprojectschedularDtl() throws Exception;
	
	public PortRotationResultBean getPortCostDetails(String portCodes) throws Exception;

	PortRotationResultBean porjectView(int dNo,String port);

	PortRotationResultBean porjectcost(int dNo);

	PortRotationResultBean getgetvesseldetails() throws Exception;

	PortRotationResultBean getproformadetails(PortRotationBean proformadetails);

	PortRotationResultBean getportdetails(PortRotationBean objDistanceBean);

	PortRotationResultBean saveprofodetails(PortRotationBean objDistanceBean);

	PortRotationResultBean saveportcostlist(PortRotationBean objDistanceBean);
}
