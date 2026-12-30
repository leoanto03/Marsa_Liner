package com.feedertech.common.VoyageSyncLog;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.master.ITSupport.ITSupportResultBean;


@Service
public class VoyageSyncLogServiceImplementation implements VoyageSyncLogService {
	
	@Autowired
	VoyageSyncLogDAO objVoyageSyncLogDAO;
	
	@Override
	public List<VoyageSyncLogBean> getVoyageSyncLogList(int limit, int offset) {
		return objVoyageSyncLogDAO.getVoyageSyncLogList(limit, offset);
	}
	
	@Override
	public VoyageSyncLogBean getdiscription(Integer logid) {
		// TODO Auto-generated method stub
		return objVoyageSyncLogDAO.getdiscription(logid);
	}
	
	@Override
	public MasterSyncLogBean getmasterdiscription(Integer logid) {
		// TODO Auto-generated method stub
		return objVoyageSyncLogDAO.getmasterdiscription(logid);
	}
	
	@Override
	public List<MasterSyncLogBean> getMasterSyncLogList(int limit, int offset) {
		return objVoyageSyncLogDAO.getmasterSyncLogList(limit, offset);
	}

	@Override
	public List<VoyageSyncLogBean> getSafeenLogList(int limit, int offset) {
		// TODO Auto-generated method stub
		return objVoyageSyncLogDAO.getSafeenLogList(limit, offset);
	}

}
