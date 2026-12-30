package com.feedertech.common.audit;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * 2-Nov-2026 (Error Log): body of {@code POST {tenant}/app/errorlog/page} and {@code /export}. {@code status}: "" = all, "5xx", "4xx" or an exact code;
 * {@code exceptionName}, {@code endpoint} and {@code userId} are contains-searches; empty dates mean today.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class ErrorFilter {

	private String dateFrom;
	private String dateTo;
	private String status;
	private String exceptionName;
	private String userId;
	private String endpoint;
	private String traceId;
	private String q;
	private String sort;
	private String dir;
	private int page = 1;
	private int size = 25;
	/** the KPI cards + series are part of the answer unless the caller says it only wants rows (a page / sort click: the cards do not change with the page) */
	private boolean withKpi = true;

	public boolean isWithKpi() {
		return withKpi;
	}

	public void setWithKpi(boolean withKpi) {
		this.withKpi = withKpi;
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

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getExceptionName() {
		return exceptionName;
	}

	public void setExceptionName(String exceptionName) {
		this.exceptionName = exceptionName;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getEndpoint() {
		return endpoint;
	}

	public void setEndpoint(String endpoint) {
		this.endpoint = endpoint;
	}

	public String getTraceId() {
		return traceId;
	}

	public void setTraceId(String traceId) {
		this.traceId = traceId;
	}

	public String getQ() {
		return q;
	}

	public void setQ(String q) {
		this.q = q;
	}

	public String getSort() {
		return sort;
	}

	public void setSort(String sort) {
		this.sort = sort;
	}

	public String getDir() {
		return dir;
	}

	public void setDir(String dir) {
		this.dir = dir;
	}

	public int getPage() {
		return page;
	}

	public void setPage(int page) {
		this.page = page;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}
}
