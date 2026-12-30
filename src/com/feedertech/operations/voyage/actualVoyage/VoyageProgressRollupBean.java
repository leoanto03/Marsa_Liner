package com.feedertech.operations.voyage.actualVoyage;

/**
 * Voyage-level roll-up of the port progress, feeding the Ops. / Fin. Status columns
 * and the colour of the info icon on the Actual Voyage list.
 *
 * opsStatus / finStatus: P = pending, A = partial, C = completed (rules in
 * ActualVoyageQueryUtil.GET_VOYAGE_PROGRESS_ROLLUP).
 * overallStatus colours the icon from opsStatus: R = pending, A = partial, G = completed.
 */
public class VoyageProgressRollupBean {

	private String voyageId;
	private int portCount;
	private int pendingPorts;
	private int partialPorts;
	private String overallStatus;

	private int bookedTotal;
	private int loadedTotal;
	private int blExpectedTotal;
	private int blCreatedTotal;
	private int invExpectedTotal;
	private int invDoneTotal;
	/** N = no estimate, P = nothing posted, A = part posted, C = all posted. */
	private String estimateStatus;
	/** Estimate lines with an amount (port-wise + voyage-level insurance) and how many are posted. */
	private int estLinesTotal;
	private int estPostedTotal;
	/** The voyage-level insurance part of the above. */
	private int estVoyLines;
	private int estVoyPosted;
	private String opsStatus;
	private String finStatus;

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public int getPortCount() {
		return portCount;
	}

	public void setPortCount(int portCount) {
		this.portCount = portCount;
	}

	public int getPendingPorts() {
		return pendingPorts;
	}

	public void setPendingPorts(int pendingPorts) {
		this.pendingPorts = pendingPorts;
	}

	public int getPartialPorts() {
		return partialPorts;
	}

	public void setPartialPorts(int partialPorts) {
		this.partialPorts = partialPorts;
	}

	public String getOverallStatus() {
		return overallStatus;
	}

	public void setOverallStatus(String overallStatus) {
		this.overallStatus = overallStatus;
	}

	public int getBookedTotal() {
		return bookedTotal;
	}

	public void setBookedTotal(int bookedTotal) {
		this.bookedTotal = bookedTotal;
	}

	public int getLoadedTotal() {
		return loadedTotal;
	}

	public void setLoadedTotal(int loadedTotal) {
		this.loadedTotal = loadedTotal;
	}

	public int getBlExpectedTotal() {
		return blExpectedTotal;
	}

	public void setBlExpectedTotal(int blExpectedTotal) {
		this.blExpectedTotal = blExpectedTotal;
	}

	public int getBlCreatedTotal() {
		return blCreatedTotal;
	}

	public void setBlCreatedTotal(int blCreatedTotal) {
		this.blCreatedTotal = blCreatedTotal;
	}

	public int getInvExpectedTotal() {
		return invExpectedTotal;
	}

	public void setInvExpectedTotal(int invExpectedTotal) {
		this.invExpectedTotal = invExpectedTotal;
	}

	public int getInvDoneTotal() {
		return invDoneTotal;
	}

	public void setInvDoneTotal(int invDoneTotal) {
		this.invDoneTotal = invDoneTotal;
	}

	public String getEstimateStatus() {
		return estimateStatus;
	}

	public void setEstimateStatus(String estimateStatus) {
		this.estimateStatus = estimateStatus;
	}

	public int getEstLinesTotal() {
		return estLinesTotal;
	}

	public void setEstLinesTotal(int estLinesTotal) {
		this.estLinesTotal = estLinesTotal;
	}

	public int getEstPostedTotal() {
		return estPostedTotal;
	}

	public void setEstPostedTotal(int estPostedTotal) {
		this.estPostedTotal = estPostedTotal;
	}

	public int getEstVoyLines() {
		return estVoyLines;
	}

	public void setEstVoyLines(int estVoyLines) {
		this.estVoyLines = estVoyLines;
	}

	public int getEstVoyPosted() {
		return estVoyPosted;
	}

	public void setEstVoyPosted(int estVoyPosted) {
		this.estVoyPosted = estVoyPosted;
	}

	public String getOpsStatus() {
		return opsStatus;
	}

	public void setOpsStatus(String opsStatus) {
		this.opsStatus = opsStatus;
	}

	public String getFinStatus() {
		return finStatus;
	}

	public void setFinStatus(String finStatus) {
		this.finStatus = finStatus;
	}
}
