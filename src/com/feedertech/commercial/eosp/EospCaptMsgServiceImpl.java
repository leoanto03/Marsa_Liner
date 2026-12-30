package com.feedertech.commercial.eosp;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.operations.vesselrequest.VesselSectorBean;

@Service
public class EospCaptMsgServiceImpl implements EospCaptMsgService {

	@Autowired
	EospCaptMsgDAO objEospCaptMsgDAO;

	@Override
	public boolean insertVesselRequest(EospCaptMsgBean objEospCaptMsgBean) throws Exception {
		return objEospCaptMsgDAO.insertVesselRequest(objEospCaptMsgBean);
	}
	
	@Override
	public List getPortList() {
		// TODO Auto-generated method stub
		return objEospCaptMsgDAO.getPortList();
	}

	@Override
	public List<EospCaptMsgBean> getEospCaptMsgList(int limit, int offset) throws Exception {
		return objEospCaptMsgDAO.getEospCaptMsgList(limit, offset);
	}

	@Override
	public boolean updateVesselRequestDraft(EospCaptMsgBean objEospCaptMsgBean) throws Exception {
		return objEospCaptMsgDAO.updateVesselRequestDraft(objEospCaptMsgBean);
	}

	@Override
	public EospCaptMsgBean getVesselRequest(int requestId) throws Exception {
		return objEospCaptMsgDAO.getVesselRequest(requestId);
	}

	@Override
	public boolean updateRequestApproval(EospCaptMsgBean objEospCaptMsgBean) throws Exception {
		return objEospCaptMsgDAO.updateRequestApproval(objEospCaptMsgBean);
	}

	@Override
	public boolean approved(EospCaptMsgBean objEospCaptMsgBean) throws Exception {
		return objEospCaptMsgDAO.approved(objEospCaptMsgBean);
	}

	@Override
	public boolean deleteVesselRequest(int requestId) throws Exception {
		return objEospCaptMsgDAO.deleteVesselRequest(requestId);
	}

	@Override
	public List<VesselSectorBean> getSector() throws Exception {
		return objEospCaptMsgDAO.getSector();
	}
}
