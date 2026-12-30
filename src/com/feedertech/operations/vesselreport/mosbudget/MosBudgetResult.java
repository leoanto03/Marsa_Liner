package com.feedertech.operations.vesselreport.mosbudget;

import java.util.ArrayList;
import java.util.List;

public class MosBudgetResult {

	private boolean success;
	private String message;
	private List<MosBudgetStatus> statuses = new ArrayList<MosBudgetStatus>();
	private MosBudgetChartData chartData;

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public List<MosBudgetStatus> getStatuses() {
		return statuses;
	}

	public void setStatuses(List<MosBudgetStatus> statuses) {
		this.statuses = statuses;
	}

	public MosBudgetChartData getChartData() {
		return chartData;
	}

	public void setChartData(MosBudgetChartData chartData) {
		this.chartData = chartData;
	}
}
