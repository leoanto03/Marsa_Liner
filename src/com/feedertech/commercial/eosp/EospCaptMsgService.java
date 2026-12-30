package com.feedertech.commercial.eosp;


import java.util.List;

import com.feedertech.operations.vesselrequest.VesselSectorBean;

public interface EospCaptMsgService {

	boolean insertVesselRequest(EospCaptMsgBean objEospCaptMsgBean) throws Exception;
	
	public List getPortList();

	public List<EospCaptMsgBean> getEospCaptMsgList(int limit, int offset) throws Exception;

	boolean updateVesselRequestDraft(EospCaptMsgBean objEospCaptMsgBean) throws Exception;

	EospCaptMsgBean getVesselRequest(int requestId) throws Exception;

	boolean updateRequestApproval(EospCaptMsgBean objEospCaptMsgBean) throws Exception;

	boolean approved(EospCaptMsgBean objEospCaptMsgBean) throws Exception;

	boolean deleteVesselRequest(int requestId) throws Exception;

	List<VesselSectorBean> getSector() throws Exception;

}
