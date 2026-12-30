package com.feedertech.operations.vesselreport.cargoArrival;

/**
 * One row of the POL summary shown in the footer of the Cargo Arrival Notice
 * screen when the send mode is "One mail per POL". The screen seeds emailIds
 * from the booking rows of that POL and the user may edit it in one place
 * before sending.
 */
public class CargoArrivalPolGroupBean {

	private String pol;
	private String emailIds;
	private String mloNames;
	private int bookingCount;
	private int teus;

	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public String getEmailIds() {
		return emailIds;
	}

	public void setEmailIds(String emailIds) {
		this.emailIds = emailIds;
	}

	public String getMloNames() {
		return mloNames;
	}

	public void setMloNames(String mloNames) {
		this.mloNames = mloNames;
	}

	public int getBookingCount() {
		return bookingCount;
	}

	public void setBookingCount(int bookingCount) {
		this.bookingCount = bookingCount;
	}

	public int getTeus() {
		return teus;
	}

	public void setTeus(int teus) {
		this.teus = teus;
	}

}
