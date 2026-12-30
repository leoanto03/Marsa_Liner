package com.feedertech.master.user.recentlyChanged;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RecentlyChangedServiceImplementation implements RecentlyChangedService {
	@Autowired
	RecentlyChangedDAO objrecentlyChangedDAO;

	@Override
	public List<RecentlyChangedBean> getRecentlyChangedList(int limit, int offset) {
		return objrecentlyChangedDAO.getRecentlyChangedList(limit, offset);
	}
	
	@Override
	public List<RecentlyChangedBean> getFormNameList() {
		return objrecentlyChangedDAO.getFormNameList();
	}

	@Override
	public RecentlyChangedBean saveRecentlyChangedList(RecentlyChangedBean objRecentlyChangedBean) {
		return objrecentlyChangedDAO.saveRecentlyChangedList(objRecentlyChangedBean);
	}

	@Override
	public RecentlyChangedBean editRecentlyChangedList(String RecentlyChangedCode) {
		return objrecentlyChangedDAO.editRecentlyChangedList(RecentlyChangedCode);
	}

	@Override
	public RecentlyChangedBean updateRecentlyChangedList(RecentlyChangedBean objRecentlyChangedBean) {
		return objrecentlyChangedDAO.updateRecentlyChangedList(objRecentlyChangedBean);
	}


	@Override
	public boolean deleteRecentlyChangedList(String rCCode) {
		return objrecentlyChangedDAO.deleteRecentlyChangedList(rCCode);
	}


	@Override
	public RecentlyChangedBean marqueeList(RecentlyChangedBean objRecentlyChangedBean) {
		return objrecentlyChangedDAO.marqueeList(objRecentlyChangedBean);
	}
	
}
