package com.feedertech.common.VoyageSyncLog;

import java.util.List;

import com.feedertech.master.ITSupport.ITSupportResultBean;



public interface VoyageSyncLogDAO {
	
	List<VoyageSyncLogBean> getVoyageSyncLogList(int limit, int offset);
	
	public VoyageSyncLogBean getdiscription(Integer supportId);

	List<MasterSyncLogBean> getmasterSyncLogList(int limit, int offset);

	MasterSyncLogBean getmasterdiscription(Integer logid);

	List<VoyageSyncLogBean> getSafeenLogList(int limit, int offset);
}
