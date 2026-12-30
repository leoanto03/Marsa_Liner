package com.feedertech.common.VoyageSyncLog;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;




public class VoyageSyncLogResultBean extends BasicResultBean implements Serializable {
	
//	private List listLogDetailsBean;
	private List<VoyageSyncLogBean> VoyageSyncLogListBean;
	
	private List<MasterSyncLogBean> MastersynclogListBean;

	
	public List<VoyageSyncLogBean> getVoyageSyncLogListBean() {
		return VoyageSyncLogListBean;
	}
	public void setVoyageSyncLogListBean(List<VoyageSyncLogBean> voyageSyncLogListBean) {
		VoyageSyncLogListBean = voyageSyncLogListBean;
	}
	public List<MasterSyncLogBean> getMastersynclogListBean() {
		return MastersynclogListBean;
	}
	public void setMastersynclogListBean(List<MasterSyncLogBean> mastersynclogListBean) {
		MastersynclogListBean = mastersynclogListBean;
	}
	

	


}
