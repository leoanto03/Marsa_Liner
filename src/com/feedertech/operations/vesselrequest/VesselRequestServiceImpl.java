package com.feedertech.operations.vesselrequest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VesselRequestServiceImpl implements VesselRequestService {

	@Autowired
	VesselRequestDAO objVesselRequestDAO;

	@Override
	public boolean insertVesselRequest(VesselRequestBean objVesselRequestBean) throws Exception {
		return objVesselRequestDAO.insertVesselRequest(objVesselRequestBean);
	}

	@Override
	public List<VesselRequestBean> getVesselRequestList(int limit, int offset) throws Exception {
		return objVesselRequestDAO.getVesselRequestList(limit, offset);
	}

	@Override
	public boolean updateVesselRequestDraft(VesselRequestBean objVesselRequestBean) throws Exception {
		return objVesselRequestDAO.updateVesselRequestDraft(objVesselRequestBean);
	}

	@Override
	public VesselRequestBean getVesselRequest(int requestId) throws Exception {
		return objVesselRequestDAO.getVesselRequest(requestId);
	}

	@Override
	public boolean updateRequestApproval(VesselRequestBean objVesselRequestBean) throws Exception {
		return objVesselRequestDAO.updateRequestApproval(objVesselRequestBean);
	}

	@Override
	public boolean approved(VesselRequestBean objVesselRequestBean) throws Exception {
		return objVesselRequestDAO.approved(objVesselRequestBean);
	}

	@Override
	public boolean deleteVesselRequest(int requestId) throws Exception {
		return objVesselRequestDAO.deleteVesselRequest(requestId);
	}

	@Override
	public List<VesselSectorBean> getSector() throws Exception {
		return objVesselRequestDAO.getSector();
	}
}
