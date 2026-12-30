package com.feedertech.salesmktg.shiftBooking;

import java.util.List;

public class ShiftBookingDTO {

	private ShiftBookingDetail shiftBookingHeader;
	private List<ShiftBooking> shiftBooking;

	public ShiftBookingDetail getShiftBookingHeader() {
		return shiftBookingHeader;
	}

	public void setShiftBookingHeader(ShiftBookingDetail shiftBookingHeader) {
		this.shiftBookingHeader = shiftBookingHeader;
	}

	public List<ShiftBooking> getShiftBooking() {
		return shiftBooking;
	}

	public void setShiftBooking(List<ShiftBooking> shiftBooking) {
		this.shiftBooking = shiftBooking;
	}

}
