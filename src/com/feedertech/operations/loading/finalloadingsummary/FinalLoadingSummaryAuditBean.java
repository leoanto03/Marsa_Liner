package com.feedertech.operations.loading.finalloadingsummary;

/**
 * Row level audit trail shown by the info icon on the Final Loading Summary
 * grid. Carries the booking / loading milestones for a single loading id.
 */
public class FinalLoadingSummaryAuditBean {

	private String loadingId;

	private String bookDetailId;

	private String blNo;

	private String bookingCreatedDt;

	private String bookingCreatedBy;

	private String loadingCreatedDt;

	private String loadingCreatedBy;

	private String loadingApprovedDt;

	private String loadingApprovedBy;

	private String sailingDt;

	/**
	 * @return the loadingId
	 */
	public String getLoadingId() {
		return loadingId;
	}

	/**
	 * @param loadingId
	 *            the loadingId to set
	 */
	public void setLoadingId(String loadingId) {
		this.loadingId = loadingId;
	}

	/**
	 * @return the bookDetailId
	 */
	public String getBookDetailId() {
		return bookDetailId;
	}

	/**
	 * @param bookDetailId
	 *            the bookDetailId to set
	 */
	public void setBookDetailId(String bookDetailId) {
		this.bookDetailId = bookDetailId;
	}

	/**
	 * @return the blNo
	 */
	public String getBlNo() {
		return blNo;
	}

	/**
	 * @param blNo
	 *            the blNo to set
	 */
	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}

	/**
	 * @return the bookingCreatedDt
	 */
	public String getBookingCreatedDt() {
		return bookingCreatedDt;
	}

	/**
	 * @param bookingCreatedDt
	 *            the bookingCreatedDt to set
	 */
	public void setBookingCreatedDt(String bookingCreatedDt) {
		this.bookingCreatedDt = bookingCreatedDt;
	}

	/**
	 * @return the bookingCreatedBy
	 */
	public String getBookingCreatedBy() {
		return bookingCreatedBy;
	}

	/**
	 * @param bookingCreatedBy
	 *            the bookingCreatedBy to set
	 */
	public void setBookingCreatedBy(String bookingCreatedBy) {
		this.bookingCreatedBy = bookingCreatedBy;
	}

	/**
	 * @return the loadingCreatedDt
	 */
	public String getLoadingCreatedDt() {
		return loadingCreatedDt;
	}

	/**
	 * @param loadingCreatedDt
	 *            the loadingCreatedDt to set
	 */
	public void setLoadingCreatedDt(String loadingCreatedDt) {
		this.loadingCreatedDt = loadingCreatedDt;
	}

	/**
	 * @return the loadingCreatedBy
	 */
	public String getLoadingCreatedBy() {
		return loadingCreatedBy;
	}

	/**
	 * @param loadingCreatedBy
	 *            the loadingCreatedBy to set
	 */
	public void setLoadingCreatedBy(String loadingCreatedBy) {
		this.loadingCreatedBy = loadingCreatedBy;
	}

	/**
	 * @return the loadingApprovedDt
	 */
	public String getLoadingApprovedDt() {
		return loadingApprovedDt;
	}

	/**
	 * @param loadingApprovedDt
	 *            the loadingApprovedDt to set
	 */
	public void setLoadingApprovedDt(String loadingApprovedDt) {
		this.loadingApprovedDt = loadingApprovedDt;
	}

	/**
	 * @return the loadingApprovedBy
	 */
	public String getLoadingApprovedBy() {
		return loadingApprovedBy;
	}

	/**
	 * @param loadingApprovedBy
	 *            the loadingApprovedBy to set
	 */
	public void setLoadingApprovedBy(String loadingApprovedBy) {
		this.loadingApprovedBy = loadingApprovedBy;
	}

	/**
	 * @return the sailingDt
	 */
	public String getSailingDt() {
		return sailingDt;
	}

	/**
	 * @param sailingDt
	 *            the sailingDt to set
	 */
	public void setSailingDt(String sailingDt) {
		this.sailingDt = sailingDt;
	}

}
