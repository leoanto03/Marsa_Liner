package com.feedertech.master.lead;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.SelectivityBean;

@Service
public class LeadMasterServiceImpl implements LeadMasterService {
	@Autowired
	LeadMasterDao objLeadMasterDao;

	@Override
	public List<LeadMaster> getLeadList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return objLeadMasterDao.getLeadList(limit, offset);

	}

	@Override
	public boolean checkLeadExist(LeadMaster leadMaster) throws Exception {
		// TODO Auto-generated method stub
		return objLeadMasterDao.checkLeadExist(leadMaster);
	}

	@Override
	public boolean saveLead(LeadMaster leadMaster) throws Exception {
		// TODO Auto-generated method stub
		return objLeadMasterDao.saveLead(leadMaster);
	}

	@Override
	public boolean deleteLead(int leadCode) throws Exception {

		return objLeadMasterDao.deleteLead(leadCode);
	}

	@Override
	public LeadMaster editLead(int leadCode) throws Exception {

		return objLeadMasterDao.editLead(leadCode);
	}

	@Override
	public List<SelectivityBean> getLeadShortNames() throws Exception {
		// TODO Auto-generated method stub
		return objLeadMasterDao.getLeadShortNames();
	}

	@Override
	public boolean processLead(int leadId, int statusCode, String mloCode) throws Exception {
		// TODO Auto-generated method stub
		return objLeadMasterDao.processLead(leadId, statusCode, mloCode);
	}

	@Override
	public CustomMasterBean viewLead(int leadId) throws Exception {
		// TODO Auto-generated method stub
		return objLeadMasterDao.viewLead(leadId);
	}

	@Override
	public boolean saveLeadCommDetail(LeadMasterCommDetail leadMasterCommDetail) throws Exception {
		boolean isSucess = objLeadMasterDao.saveLeadCommDetail(leadMasterCommDetail);
		// TODO Auto-generated method stub
		return isSucess;
	}

	@Override
	public LeadMaster getLeadCommDetail(int leadId) throws Exception {
		// TODO Auto-generated method stub
		return objLeadMasterDao.getLeadCommDetail(leadId);
	}

	@Override
	public boolean updateLeadCommDetail(LeadMasterCommDetail leadMasterCommDetail) throws Exception {
		// TODO Auto-generated method stub
		return objLeadMasterDao.updateLeadCommDetail(leadMasterCommDetail);
	}

	@Override
	public boolean deleteLeadComm(int leadCommId, int leadId) throws Exception {
		// TODO Auto-generated method stub
		return objLeadMasterDao.deleteLeadComm(leadCommId, leadId);
	}

	@Override
	public List<SelectivityBean> getEmployeeList() throws Exception {
		return objLeadMasterDao.getEmployeeList();
	}

	@Override
	public int getLeadId(LeadMaster leadMaster) throws Exception {
		// TODO Auto-generated method stub
		return objLeadMasterDao.getLeadId(leadMaster);
	}

	@Override
	public List<SelectivityBean> getReferralList() throws Exception {
		return objLeadMasterDao.getReferralList();
	}

	@Override
	public CustomMasterBean getCustomerCommDetail(String mloCode) {
		return objLeadMasterDao.getCustomerCommDetail(mloCode);
	}
}
