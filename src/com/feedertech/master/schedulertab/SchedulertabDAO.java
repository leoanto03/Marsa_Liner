package com.feedertech.master.schedulertab;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface SchedulertabDAO {

	public List<SchedulertabBean> getschedulertabList(int limit, int offset) throws CustomException;

	public List<SchedulertabBean> getschedulertab2List(int limit, int offset) throws CustomException;

	public List<SchedulertabBean> getschedulertab3List(int limit, int offset) throws CustomException;

	public List<SchedulertabBean> getschedulertab4List(int limit, int offset) throws CustomException;
}
