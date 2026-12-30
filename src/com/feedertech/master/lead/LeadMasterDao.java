package com.feedertech.master.lead;

import java.util.List;

import com.feedertech.common.model.CustomMasterBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface LeadMasterDao {

	public List<LeadMaster> getLeadList(int limit, int offset) throws CustomException;

	public List<SelectivityBean> getLeadShortNames() throws Exception;

	public boolean checkLeadExist(LeadMaster leadMaster) throws Exception;

	public boolean saveLead(LeadMaster leadMaster) throws Exception;

	public boolean deleteLead(int leadCode) throws Exception;

	public LeadMaster editLead(int leadCode) throws Exception;

	public boolean processLead(int leadId, int statusCode, String mloCode) throws Exception;

	public CustomMasterBean viewLead(int leadId) throws Exception;

	public boolean saveLeadCommDetail(LeadMasterCommDetail leadMasterCommDetail) throws Exception;

	public boolean updateLeadCommDetail(LeadMasterCommDetail leadMasterCommDetail) throws Exception;

	public LeadMaster getLeadCommDetail(int leadId) throws Exception;

	public boolean deleteLeadComm(int leadCommId, int leadId) throws Exception;

	public List<SelectivityBean> getEmployeeList() throws Exception;

	public int getLeadId(LeadMaster leadMaster) throws Exception;

	public List<SelectivityBean> getReferralList() throws Exception;

	public CustomMasterBean getCustomerCommDetail(String mloCode);
}
