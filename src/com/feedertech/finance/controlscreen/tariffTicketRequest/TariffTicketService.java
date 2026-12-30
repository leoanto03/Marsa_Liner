package com.feedertech.finance.controlscreen.tariffTicketRequest;

import java.util.List;

import javax.servlet.http.HttpServletRequest;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.master.ITSupport.ITSupportResultBean;

public interface TariffTicketService {
	public List<TariffRequestBean> getTariffTicketList(String tariffType, String port, String status, int limit, int offset);
	public List<TariffRequestBean> getRequestList(String ticketNo);
	public List<TariffResponseBean> getResponseList(String ticketNo);
	public String generateNewTicket();
	public void saveRequest(TariffRequestBean tariffRequest);
	public void updateRequest(TariffRequestBean tariffRequest);
	public void submitRequest(TariffRequestBean tariffRequest);
	public boolean approveRequest(String ticketNo, String approverRemarks);
	public void saveResponse(TariffResponseBean tariffResponse);
	public void updateResponse(TariffResponseBean tariffResponse);
	public void submitResponse(TariffResponseBean tariffResponse);
	public TariffRequestBean getRequest(String ticketNo);
	public TariffResponseBean getResponse(String ticketNo);
	public TariffTicketBean getTariffTicket(String ticketNo);
	public boolean isResponseSaved(String ticketNo);
	public void saveUploadFiles(List<String> fileNames, String folderPath, String tariffTicketNo, String uploadType);
	public void sendSubmitAlert(String tariffTicketNo);
	public void sendApproveAlert(String ticketNo);
	public void sendAmendmentAlert(TariffResponseBean tariffResponse);
	public void sendDeleteAlert(TariffRequestBean tariffRequest);
	public List<CommonUtilityBean> getApproveUserList();
	public void saveDiscussion(TariffTicketDiscussionBean discussionBean);
	public ITSupportResultBean getSupportTeamUsersList() throws Exception;
	public void deleteTariffRequest(String tariffTicketNo);
}
