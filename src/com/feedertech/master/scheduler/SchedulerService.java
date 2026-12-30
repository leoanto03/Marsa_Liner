package com.feedertech.master.scheduler;

import java.util.List;

public interface SchedulerService {

	public List<SchedulerBean> getschedulerList() throws Exception;

	public Boolean execute(SchedulerBean obj);
	
	public SchedulerBean getSchedulerBeanById(String schedulerId);

	public boolean updateScheduler(SchedulerBean schedulerBean);

}
