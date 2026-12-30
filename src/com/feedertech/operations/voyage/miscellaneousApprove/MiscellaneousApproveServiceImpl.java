package com.feedertech.operations.voyage.miscellaneousApprove;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class MiscellaneousApproveServiceImpl implements MiscellaneousApproveService {
	
	@Autowired
	MiscellaneousApproveDAO objMiscellaneousApproveDAO;
	
	@Override
	public List<MiscellaneousApproveBean> getMiscellaneousApproveList(int limit, int offset) throws Exception {
		return objMiscellaneousApproveDAO.getMiscellaneousApproveList(limit, offset);

	}
	
	@Override
	public MiscellaneousApproveResultBean getVesselList() {
		return objMiscellaneousApproveDAO.getVesselList();
	}
	
	@Override
	public List<MiscellaneousApproveBean> getVoyageList(String vessel) {
		return objMiscellaneousApproveDAO.getVoyageList(vessel);
	}
	
	@Override
	public List<MiscellaneousApproveBean> getPortList(String voyage) {
		return objMiscellaneousApproveDAO.getPortList(voyage);
	}
	
	@Override
	public MiscellaneousApproveResultBean saveMiscApprove(MiscellaneousApproveBean objMiscellaneousApproveBean, HttpServletRequest request) throws Exception {
		return objMiscellaneousApproveDAO.saveMiscApprove(objMiscellaneousApproveBean, request);
	}
	
	@Override
	public MiscellaneousApproveResultBean approveFirstLevel(MiscellaneousApproveBean bean, HttpServletRequest request) throws CustomException {
		return objMiscellaneousApproveDAO.approveFirstLevel(bean, request);
	}
	
	@Override
	public MiscellaneousApproveResultBean approveSecondLevel(MiscellaneousApproveBean bean) throws CustomException {
		return objMiscellaneousApproveDAO.approveSecondLevel(bean);
	}
	
	@Override
	public void insertFiles(String quotationNumber, String filename, String path) {
		objMiscellaneousApproveDAO.insertFiles(quotationNumber,filename,path);
		
	}
	
	@Override
	public MiscellaneousApproveBean getMiscView(String miscNo) {
		return objMiscellaneousApproveDAO.getMiscView(miscNo);
	}
	
	@Override
	public MiscellaneousApproveBean deleteMiscEntry(String miscNo) throws Exception {
		return objMiscellaneousApproveDAO.deleteMiscEntry(miscNo);
	}
	
	@Override
	public MiscellaneousApproveResultBean rejectFirstLevel(MiscellaneousApproveBean bean, HttpServletRequest request) throws CustomException {
		return objMiscellaneousApproveDAO.rejectFirstLevel(bean, request);
	}
	
	@Override
	public MiscellaneousApproveResultBean rejectSecondLevel(MiscellaneousApproveBean bean, HttpServletRequest request) throws CustomException {
		return objMiscellaneousApproveDAO.rejectSecondLevel(bean, request);
	}

	@Override
	public List<MiscellaneousApproveBean> getAllocatedInfo(MiscellaneousApproveBean miscellaneousApproveBean) {
		return objMiscellaneousApproveDAO.getAllocatedInfo(miscellaneousApproveBean);
	}

}
