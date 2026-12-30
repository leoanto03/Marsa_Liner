package com.feedertech.salesmktg.provBkgRequest;

import java.util.List;

public class ProvBookingRequestDTO {

	private ProvBookingRequestHeader bookingRequestHeader;
	private List<ProvBookingRequest> bookingRequest;
	private String userId;

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public ProvBookingRequestHeader getBookingRequestHeader() {
		return bookingRequestHeader;
	}

	public void setBookingRequestHeader(ProvBookingRequestHeader bookingRequestHeader) {
		this.bookingRequestHeader = bookingRequestHeader;
	}

	public List<ProvBookingRequest> getBookingRequest() {
		return bookingRequest;
	}

	public void setBookingRequest(List<ProvBookingRequest> bookingRequest) {
		this.bookingRequest = bookingRequest;
	}

}
