package com.feedertech.master.user.recentlyChanged;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class RecentlyChangedResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List listRecentlyChangedBean;

	private List<RecentlyChangedBean> lRecentlyChangedBean;

	
	public List getListDAvalidationBean() {
		return listRecentlyChangedBean;
	}


	private List<RecentlyChangedBean> RecentlyChangedBean;

	public List<RecentlyChangedBean> getRecentlyChangedBean() {
		return RecentlyChangedBean;
	}

	public void setDAvalidationBean(List<RecentlyChangedBean> RecentlyChangedBean) {
		this.RecentlyChangedBean = RecentlyChangedBean;
	}

	public List<RecentlyChangedBean> getlRecentlyChangedBean() {
		return lRecentlyChangedBean;
	}

	public void setlRecentlyChangedBean(List<RecentlyChangedBean> lRecentlyChangedBean) {
		this.lRecentlyChangedBean = lRecentlyChangedBean;
	}

	

	

}
