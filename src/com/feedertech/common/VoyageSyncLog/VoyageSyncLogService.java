package com.feedertech.common.VoyageSyncLog;

import java.util.List;

import com.feedertech.master.ITSupport.ITSupportResultBean;

public interface VoyageSyncLogService {

	//Object getLogDetailsList(int limit, int offset);
	List<VoyageSyncLogBean> getVoyageSyncLogList(int limit, int offset);
	
	List<MasterSyncLogBean> getMasterSyncLogList(int limit, int offset);
	
	public VoyageSyncLogBean getdiscription(Integer logid);
	
	public MasterSyncLogBean getmasterdiscription(Integer logid);

	List<VoyageSyncLogBean> getSafeenLogList(int limit, int offset);
	

}
