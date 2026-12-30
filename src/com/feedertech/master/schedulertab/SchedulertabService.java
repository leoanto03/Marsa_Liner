package com.feedertech.master.schedulertab;

import java.util.List;

public interface SchedulertabService {

	public List<SchedulertabBean> getschedulertabList(int limit, int offset) throws Exception;

	public List<SchedulertabBean> getschedulertab2List(int limit, int offset) throws Exception;

	public List<SchedulertabBean> getschedulertab3List(int limit, int offset) throws Exception;

	public List<SchedulertabBean> getschedulertab4List(int limit, int offset) throws Exception;

}
