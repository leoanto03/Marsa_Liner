package com.feedertech.common.audit;

/**
 * 2-Nov-2026 (Audit Log): one row of public.audit_log, built on the request thread so it can be written later without touching the request
 * or the security context. The setters cut every text to its column width and drop control characters, so no creation path can overflow
 * a VARCHAR (an overflow would fail the whole batch insert).
 */
public class AuditEvent {

	public static final String WRITE = "WRITE";
	public static final String VIEW = "VIEW";
	public static final String CLICK = "CLICK";
	public static final String SELECT = "SELECT";
	public static final String LOGIN = "LOGIN";
	public static final String LOGOUT = "LOGOUT";

	public static final String SUCCESS = "SUCCESS";
	public static final String FAILED = "FAILED";

	private long occurredAt = System.currentTimeMillis();
	private String userId;
	private String userName;
	private String tenantId;
	private String ipAddress;
	private String forwardedFor;
	private String userAgent;
	private String sessionRef;
	private String eventType;
	private String action;
	private String formCode;
	private String formName;
	private String screenRoute;
	private String screenState;
	private String recordKey;
	private String endpoint;
	private String httpMethod;
	private String status;
	private Integer durationMs;
	private String remarks;

	public long getOccurredAt() {
		return occurredAt;
	}

	public void setOccurredAt(long occurredAt) {
		this.occurredAt = occurredAt;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = AuditText.clean(userId, 100);
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = AuditText.clean(userName, 100);
	}

	public String getTenantId() {
		return tenantId;
	}

	public void setTenantId(String tenantId) {
		this.tenantId = AuditText.clean(tenantId, 50);
	}

	public String getIpAddress() {
		return ipAddress;
	}

	public void setIpAddress(String ipAddress) {
		this.ipAddress = AuditText.clean(ipAddress, 64);
	}

	public String getForwardedFor() {
		return forwardedFor;
	}

	public void setForwardedFor(String forwardedFor) {
		this.forwardedFor = AuditText.clean(forwardedFor, 255);
	}

	public String getUserAgent() {
		return userAgent;
	}

	public void setUserAgent(String userAgent) {
		this.userAgent = AuditText.clean(userAgent, 500);
	}

	public String getSessionRef() {
		return sessionRef;
	}

	public void setSessionRef(String sessionRef) {
		this.sessionRef = AuditText.clean(sessionRef, 24);
	}

	public String getEventType() {
		return eventType;
	}

	public void setEventType(String eventType) {
		this.eventType = AuditText.clean(eventType, 20);
	}

	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = AuditText.clean(action, 50);
	}

	public String getFormCode() {
		return formCode;
	}

	public void setFormCode(String formCode) {
		this.formCode = AuditText.clean(formCode, 30);
	}

	public String getFormName() {
		return formName;
	}

	public void setFormName(String formName) {
		this.formName = AuditText.clean(formName, 255);
	}

	public String getScreenRoute() {
		return screenRoute;
	}

	public void setScreenRoute(String screenRoute) {
		this.screenRoute = AuditText.clean(screenRoute, 500);
	}

	public String getScreenState() {
		return screenState;
	}

	public void setScreenState(String screenState) {
		this.screenState = AuditText.clean(screenState, 200);
	}

	public String getRecordKey() {
		return recordKey;
	}

	public void setRecordKey(String recordKey) {
		this.recordKey = AuditText.clean(recordKey, 255);
	}

	public String getEndpoint() {
		return endpoint;
	}

	public void setEndpoint(String endpoint) {
		this.endpoint = AuditText.clean(endpoint, 500);
	}

	public String getHttpMethod() {
		return httpMethod;
	}

	public void setHttpMethod(String httpMethod) {
		this.httpMethod = AuditText.clean(httpMethod, 10);
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = AuditText.clean(status, 10);
	}

	public Integer getDurationMs() {
		return durationMs;
	}

	public void setDurationMs(Integer durationMs) {
		this.durationMs = durationMs;
	}

	public String getRemarks() {
		return remarks;
	}

	/** free text: control characters other than tab / line break become a space, 2,000 characters at most */
	public void setRemarks(String remarks) {
		this.remarks = AuditText.text(remarks, 2000);
	}
}
