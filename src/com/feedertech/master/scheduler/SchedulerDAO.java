package com.feedertech.master.scheduler;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface SchedulerDAO {

	List<SchedulerBean> getschedulerList() throws CustomException;
	
	public Boolean UpdateTime(SchedulerBean obj);
	
	public Boolean UpdateLog(SchedulerBean obj,String comments, String code, String ip);

	SchedulerBean getSchedulerBeanById(String schedulerId);

	boolean updateScheduler(SchedulerBean schedulerBean);
}
