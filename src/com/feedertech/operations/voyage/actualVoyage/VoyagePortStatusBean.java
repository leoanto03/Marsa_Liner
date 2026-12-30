package com.feedertech.operations.voyage.actualVoyage;

/**
 * One port call of a voyage with its booking / loading / BL / freight invoice progress.
 * Populated by ActualVoyageQueryUtil.GET_VOYAGE_PORT_PROGRESS and shown in the
 * info-icon popup on the Actual Voyage list.
 *
 * Counts are booking lines, not containers. Status codes are
 * C = completed, A = partial, P = pending, NA = not applicable.
 */
public class VoyagePortStatusBean {

	private String voyageId;
	private int portSequence;
	private String portCode;

	private int bookedCount;
	private int loadedCount;
	private int blExpectedCount;
	private int blCreatedCount;

	/** Loadings on flag 2 and above — later legs, no BL raised. */
	private int laterLegCount;
	private int laterLegApprovedCount;

	/** First-leg loadings Marsa bills (slot BA1000, not DF / Not to be Invoiced / SWAP) and how many are invoiced. */
	private int invExpectedCount;
	private int invDoneCount;

	/** Port-wise estimate lines with an amount (bunker LSMGO / VLSFO, charter hire) and how many are posted. */
	private int estLinesCount;
	private int estPostedCount;
	private String estimateStatus;

	private String bookingStatus;
	private String loadingStatus;
	private String blStatus;
	private String invoiceStatus;

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public int getPortSequence() {
		return portSequence;
	}

	public void setPortSequence(int portSequence) {
		this.portSequence = portSequence;
	}

	public String getPortCode() {
		return portCode;
	}

	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}

	public int getBookedCount() {
		return bookedCount;
	}

	public void setBookedCount(int bookedCount) {
		this.bookedCount = bookedCount;
	}

	public int getLoadedCount() {
		return loadedCount;
	}

	public void setLoadedCount(int loadedCount) {
		this.loadedCount = loadedCount;
	}

	public int getBlExpectedCount() {
		return blExpectedCount;
	}

	public void setBlExpectedCount(int blExpectedCount) {
		this.blExpectedCount = blExpectedCount;
	}

	public int getBlCreatedCount() {
		return blCreatedCount;
	}

	public void setBlCreatedCount(int blCreatedCount) {
		this.blCreatedCount = blCreatedCount;
	}

	public int getLaterLegCount() {
		return laterLegCount;
	}

	public void setLaterLegCount(int laterLegCount) {
		this.laterLegCount = laterLegCount;
	}

	public int getLaterLegApprovedCount() {
		return laterLegApprovedCount;
	}

	public void setLaterLegApprovedCount(int laterLegApprovedCount) {
		this.laterLegApprovedCount = laterLegApprovedCount;
	}

	public String getBookingStatus() {
		return bookingStatus;
	}

	public void setBookingStatus(String bookingStatus) {
		this.bookingStatus = bookingStatus;
	}

	public String getLoadingStatus() {
		return loadingStatus;
	}

	public void setLoadingStatus(String loadingStatus) {
		this.loadingStatus = loadingStatus;
	}

	public String getBlStatus() {
		return blStatus;
	}

	public void setBlStatus(String blStatus) {
		this.blStatus = blStatus;
	}

	public int getInvExpectedCount() {
		return invExpectedCount;
	}

	public void setInvExpectedCount(int invExpectedCount) {
		this.invExpectedCount = invExpectedCount;
	}

	public int getInvDoneCount() {
		return invDoneCount;
	}

	public void setInvDoneCount(int invDoneCount) {
		this.invDoneCount = invDoneCount;
	}

	public String getInvoiceStatus() {
		return invoiceStatus;
	}

	public void setInvoiceStatus(String invoiceStatus) {
		this.invoiceStatus = invoiceStatus;
	}

	public int getEstLinesCount() {
		return estLinesCount;
	}

	public void setEstLinesCount(int estLinesCount) {
		this.estLinesCount = estLinesCount;
	}

	public int getEstPostedCount() {
		return estPostedCount;
	}

	public void setEstPostedCount(int estPostedCount) {
		this.estPostedCount = estPostedCount;
	}

	public String getEstimateStatus() {
		return estimateStatus;
	}

	public void setEstimateStatus(String estimateStatus) {
		this.estimateStatus = estimateStatus;
	}
}
