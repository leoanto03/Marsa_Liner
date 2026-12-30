package com.feedertech.master.user.recentlyChanged;

import java.util.List;

public interface RecentlyChangedDAO {

	List<RecentlyChangedBean> getRecentlyChangedList(int limit, int offset);
	
	List<RecentlyChangedBean> getFormNameList();
	
	RecentlyChangedBean saveRecentlyChangedList(RecentlyChangedBean objRecentlyChangedBean);
	
	RecentlyChangedBean editRecentlyChangedList(String RecentlyChangedCode);

	RecentlyChangedBean updateRecentlyChangedList(RecentlyChangedBean objRecentlyChangedBean);

	boolean deleteRecentlyChangedList(String rCCode);
	
	RecentlyChangedBean marqueeList(RecentlyChangedBean objRecentlyChangedBean);


	
}
