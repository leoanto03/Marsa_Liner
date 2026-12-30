package com.feedertech.master.rca;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.master.ITSupport.ITSupportResultBean;
import com.feedertech.operations.service.serviceReport.PortRotationResultBean;


@Service
public class RCASupportServiceImpl implements RCASupportService {

	@Autowired
	RCASupportDAO objRCASupportDAO;
	
	
	@Override
	public RCASupportResultBean getissueId() throws Exception {
		// TODO Auto-generated method stub
		return objRCASupportDAO.getissueId();
	}
	
	@Override
	public RCASupportResultBean getAutoGenissueId() throws Exception {
		// TODO Auto-generated method stub
		return objRCASupportDAO.getAutoGenissueId();
	}
	
	@Override
	public RCASupportResultBean getTicketsDeatils(String ticketId) {
		// TODO Auto-generated method stub
		return objRCASupportDAO.getTicketsDeatils(ticketId);
	}

	@Override
	public RCASupportResultBean saveWithFile(RCASupportBean rcaSupportBeanobj, MultipartFile[] files) {
		// TODO Auto-generated method stub
		return objRCASupportDAO.saveWithFile(rcaSupportBeanobj,files);
	}

	@Override
	public List<RCASupportBean> getrcaSupportTabSummary(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return objRCASupportDAO.getrcaSupportTabSummary(limit,offset);
	}

	@Override
	public RCASupportResultBean geteditrcaSupportTabSummary(String dNo) throws Exception {
		// TODO Auto-generated method stub
		return objRCASupportDAO.geteditrcaSupportTabSummary(dNo);
	}

	@Override
	public RCASupportResultBean updateWithdata(RCASupportBean rcaSupportBeanobj, MultipartFile[] files) {
		// TODO Auto-generated method stub
		return objRCASupportDAO.updateWithdata(rcaSupportBeanobj,files);
	}
	
	@Override
	public List<RunningVoyageBean> getRunningVoyageList() throws Exception {
		return objRCASupportDAO.getRunningVoyageList();
	}
}
