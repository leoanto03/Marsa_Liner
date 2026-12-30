package com.feedertech.common.audit;

/**
 * 2-Nov-2026 (Error Log): one row of public.error_log. Texts are cut to their column width by the setters (see {@link AuditEvent});
 * {@code stackTrace} / {@code errorMessage} are TEXT columns and are cut by the builder ({@link ErrorLogCapture}), {@code payloadJson} is the
 * already serialised jsonb document.
 */
public class ErrorEvent {

	private String traceId;
	private long occurredAt = System.currentTimeMillis();
	private Integer httpStatus;
	private String httpMethod;
	private String endpoint;
	private String exceptionClass;
	private String errorMessage;
	private String rootCause;
	private String stackTrace;
	private String userId;
	private String userName;
	private String tenantId;
	private String ipAddress;
	private String userAgent;
	private String formCode;
	private String formName;
	private String screenRoute;
	private String screenState;
	private Integer durationMs;
	private String fingerprint;
	private int repeatCount = 1;
	private String payloadJson;

	public String getTraceId() {
		return traceId;
	}

	public void setTraceId(String traceId) {
		this.traceId = traceId;
	}

	public long getOccurredAt() {
		return occurredAt;
	}

	public void setOccurredAt(long occurredAt) {
		this.occurredAt = occurredAt;
	}

	public Integer getHttpStatus() {
		return httpStatus;
	}

	public void setHttpStatus(Integer httpStatus) {
		this.httpStatus = httpStatus;
	}

	public String getHttpMethod() {
		return httpMethod;
	}

	public void setHttpMethod(String httpMethod) {
		this.httpMethod = AuditText.clean(httpMethod, 10);
	}

	public String getEndpoint() {
		return endpoint;
	}

	public void setEndpoint(String endpoint) {
		this.endpoint = AuditText.clean(endpoint, 500);
	}

	public String getExceptionClass() {
		return exceptionClass;
	}

	public void setExceptionClass(String exceptionClass) {
		this.exceptionClass = AuditText.clean(exceptionClass, 300);
	}

	public String getErrorMessage() {
		return errorMessage;
	}

	public void setErrorMessage(String errorMessage) {
		this.errorMessage = AuditText.text(errorMessage, 4000);
	}

	public String getRootCause() {
		return rootCause;
	}

	public void setRootCause(String rootCause) {
		this.rootCause = AuditText.clean(rootCause, 600);
	}

	public String getStackTrace() {
		return stackTrace;
	}

	/** the trace as text (60,000 characters at most; the builder marks a cut one) */
	public void setStackTrace(String stackTrace) {
		this.stackTrace = AuditText.text(stackTrace, 60000);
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

	public String getUserAgent() {
		return userAgent;
	}

	public void setUserAgent(String userAgent) {
		this.userAgent = AuditText.clean(userAgent, 500);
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

	public Integer getDurationMs() {
		return durationMs;
	}

	public void setDurationMs(Integer durationMs) {
		this.durationMs = durationMs;
	}

	public String getFingerprint() {
		return fingerprint;
	}

	public void setFingerprint(String fingerprint) {
		this.fingerprint = AuditText.clean(fingerprint, 40);
	}

	public int getRepeatCount() {
		return repeatCount;
	}

	public void setRepeatCount(int repeatCount) {
		this.repeatCount = Math.max(1, repeatCount);
	}

	public String getPayloadJson() {
		return payloadJson;
	}

	public void setPayloadJson(String payloadJson) {
		this.payloadJson = AuditText.jsonSafe(payloadJson);
	}
}
