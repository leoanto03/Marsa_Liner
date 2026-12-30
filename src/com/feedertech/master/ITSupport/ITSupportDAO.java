package com.feedertech.master.ITSupport;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface ITSupportDAO {
	
	public ITSupportResultBean getEmployeeMasterList() throws Exception;
	
	public ITSupportResultBean getSupportTeamUsersList() throws Exception;

	public ITSupportResultBean save(ITSupportBean ITSupportBean) throws Exception;

	public ITSupportResultBean getSupportTeamListNMUSer() throws Exception;

	public ITSupportResultBean getSupportTeamList() throws Exception;

	public ITSupportResultBean getRegionHeadList() throws Exception;

	public ITSupportResultBean getSupportList() throws Exception;

	public ITSupportResultBean getSupportListBasedUser() throws Exception;

	public ITSupportTicketSummaryBean getMyTicketSummary(String userId, boolean allTickets, int limit) throws Exception;

	public boolean deleteSupport(Integer supportId);

	public ITSupportResultBean getEdit(Integer supportId);

	public ITSupportResultBean update(ITSupportBean ITSupportBean) throws Exception;

	public ITSupportResultBean getRaisedByList() throws Exception;

	public ITSupportResultBean WaitUserConfirmCountList() throws Exception;

	public ITSupportResultBean getModulesList(boolean editflag) throws Exception;

	public ITSupportResultBean getModuleHeads(String moduleHead) throws Exception;

	public ITSupportResultBean getSearchList(ITSupportBean ITSupportBean) throws Exception;

	public ITSupportResultBean getSearchListBasedUser(ITSupportBean ITSupportBean) throws Exception;

	public ITSupportResultBean getCompletedList() throws Exception;

	public ITSupportResultBean getPendingList() throws Exception;

	public ITSupportResultBean getAssginedList() throws Exception;

	public ITSupportResultBean getAgendaList() throws Exception;

	public ITSupportResultBean getClosedList() throws Exception;

	public ITSupportResultBean getitSupportToday() throws Exception;

	public ITSupportResultBean getitSupportWaiting() throws Exception;

	public ITSupportResultBean getglobalInventory() throws Exception;

	public ITSupportResultBean getitSupportTwoDayBack() throws Exception;

	public ITSupportResultBean getitSupportYesterday() throws Exception;

	public List<ITSupportBean> getsuperUserList(String userId);

	public ITSupportResultBean getsuperUserListount(String userId);

	public ITSupportResultBean getsuperUserId(ITSupportBean iTSupportBean);

	public ITSupportResultBean uploadfileItSupport(MultipartFile file);
	public ITSupportResultBean getAssignedToList() throws Exception;

	public ITSupportResultBean getdiscription(Integer supportId);

	public ITSupportResultBean getAdditionalCCMailList() throws Exception;
	
	public ITSupportResultBean getissueTypeDetails() throws Exception;


}
