package com.feedertech.common.audit;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/** 2-Nov-2026 (Audit Log): body of {@code POST {tenant}/app/activitylog/timeline} - one user's events in a date range (dd/MM/yyyy, empty = today). */
@JsonIgnoreProperties(ignoreUnknown = true)
public class TimelineRequest {

	private String userId;
	private String dateFrom;
	private String dateTo;

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(String dateFrom) {
		this.dateFrom = dateFrom;
	}

	public String getDateTo() {
		return dateTo;
	}

	public void setDateTo(String dateTo) {
		this.dateTo = dateTo;
	}
}
