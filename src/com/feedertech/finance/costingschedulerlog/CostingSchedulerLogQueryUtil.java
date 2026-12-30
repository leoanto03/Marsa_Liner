package com.feedertech.finance.costingschedulerlog;

public class CostingSchedulerLogQueryUtil {
	
	public static final String ADD_START_LOG = "insert into costing_scheduler_log (scheduler_name, start_date) values (?, now()) RETURNING scheduler_id";
	public static final String UPDATE_SCHEDULER_VOYAGES = "update costing_scheduler_log set voyages = ? where scheduler_id = ?";
	public static final String UPDATE_END_LOG = "update costing_scheduler_log set end_date = now() where scheduler_id = ?";
	public static final String ADD_ERROR_lOG = "insert into costing_scheduler_error_log (scheduler_id, voyage, port, portseq, charge, error_msg) values (?, ?, ?, ?, ?, ?)";
	public static final String ADD_SCHEDULER_ERROR_lOG = "update costing_scheduler_log set error = ? where scheduler_id = ?";

}
