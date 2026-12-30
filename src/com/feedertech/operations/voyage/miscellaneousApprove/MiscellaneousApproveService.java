package com.feedertech.operations.voyage.miscellaneousApprove;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.feedertech.common.util.CustomException;

public interface MiscellaneousApproveService {
	
	List<MiscellaneousApproveBean> getMiscellaneousApproveList(int limit, int offset) throws Exception;
	
	public MiscellaneousApproveResultBean getVesselList();
	
	public List<MiscellaneousApproveBean> getVoyageList(String vessel);
	
	public List<MiscellaneousApproveBean> getPortList(String voyage);
	
	public MiscellaneousApproveResultBean saveMiscApprove(MiscellaneousApproveBean objMiscellaneousApproveBean, HttpServletRequest request) throws Exception;
	
	public MiscellaneousApproveResultBean approveFirstLevel(MiscellaneousApproveBean objMiscellaneousApproveBean, HttpServletRequest request) throws CustomException;
	
	public MiscellaneousApproveResultBean approveSecondLevel(MiscellaneousApproveBean objMiscellaneousApproveBean) throws CustomException;
	
	public void insertFiles(String quotationNumber, String  filename, String  path);
	
	public MiscellaneousApproveBean getMiscView(String miscNo);
	
	public MiscellaneousApproveBean deleteMiscEntry(String miscNo) throws Exception;
	
	public MiscellaneousApproveResultBean rejectFirstLevel(MiscellaneousApproveBean objMiscellaneousApproveBean, HttpServletRequest request) throws CustomException;
	
	public MiscellaneousApproveResultBean rejectSecondLevel(MiscellaneousApproveBean objMiscellaneousApproveBean, HttpServletRequest request) throws CustomException;

	public List<MiscellaneousApproveBean> getAllocatedInfo(MiscellaneousApproveBean miscellaneousApproveBean);

}
