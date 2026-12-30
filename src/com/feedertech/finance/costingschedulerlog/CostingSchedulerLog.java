package com.feedertech.finance.costingschedulerlog;

import java.util.List;

public interface CostingSchedulerLog {
	
	public int addSchedulerStartLog(String schedulerName);
	public void addVoyagesLog(int schedulerId, List<String> voyages);
	public void addSchedulerEndLog(int schedulerId);
	public void insertErrorLog(int schedulerId, String voyage, String port, String portSequence, String chargeType, Exception exception);
	public void addSchedulerErrorLog(int schedulerId, Exception exception);

}
