package com.feedertech.master.rca;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

public interface RCASupportService {

	public RCASupportResultBean getissueId() throws Exception;

	public RCASupportResultBean getAutoGenissueId() throws Exception;

	public RCASupportResultBean getTicketsDeatils(String ticketId);

	public RCASupportResultBean saveWithFile(RCASupportBean rcaSupportBeanobj, MultipartFile[] files);

	public List<RCASupportBean> getrcaSupportTabSummary(int limit, int offset) throws Exception;

	public RCASupportResultBean geteditrcaSupportTabSummary(String dNo) throws Exception;

	public RCASupportResultBean updateWithdata(RCASupportBean rcaSupportBeanobj, MultipartFile[] files);

	public List<RunningVoyageBean> getRunningVoyageList() throws Exception;

	

}
