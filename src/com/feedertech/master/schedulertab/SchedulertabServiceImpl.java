package com.feedertech.master.schedulertab;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SchedulertabServiceImpl implements SchedulertabService {

	@Autowired
	SchedulertabDAO objschedulertabDAO;

	@Override
	public List<SchedulertabBean> getschedulertabList(int limit, int offset) throws Exception {
		return objschedulertabDAO.getschedulertabList(limit, offset);
	}

	@Override
	public List<SchedulertabBean> getschedulertab2List(int limit, int offset) throws Exception {
		return objschedulertabDAO.getschedulertab2List(limit, offset);
	}

	@Override
	public List<SchedulertabBean> getschedulertab3List(int limit, int offset) throws Exception {
		return objschedulertabDAO.getschedulertab3List(limit, offset);
	}

	@Override
	public List<SchedulertabBean> getschedulertab4List(int limit, int offset) throws Exception {
		return objschedulertabDAO.getschedulertab4List(limit, offset);
	}

}
