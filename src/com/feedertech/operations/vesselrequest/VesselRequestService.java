package com.feedertech.operations.vesselrequest;

import java.util.List;

public interface VesselRequestService {

	boolean insertVesselRequest(VesselRequestBean objVesselRequestBean) throws Exception;

	public List<VesselRequestBean> getVesselRequestList(int limit, int offset) throws Exception;

	boolean updateVesselRequestDraft(VesselRequestBean objVesselRequestBean) throws Exception;

	VesselRequestBean getVesselRequest(int requestId) throws Exception;

	boolean updateRequestApproval(VesselRequestBean objVesselRequestBean) throws Exception;

	boolean approved(VesselRequestBean objVesselRequestBean) throws Exception;

	boolean deleteVesselRequest(int requestId) throws Exception;

	List<VesselSectorBean> getSector() throws Exception;

}
