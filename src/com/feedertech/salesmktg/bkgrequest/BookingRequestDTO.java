package com.feedertech.salesmktg.bkgrequest;

import java.util.List;

public class BookingRequestDTO {

	private BookingRequestHeader bookingRequestHeader;
	private List<BookingRequest> bookingRequest;
	private String userId;

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public BookingRequestHeader getBookingRequestHeader() {
		return bookingRequestHeader;
	}

	public void setBookingRequestHeader(BookingRequestHeader bookingRequestHeader) {
		this.bookingRequestHeader = bookingRequestHeader;
	}

	public List<BookingRequest> getBookingRequest() {
		return bookingRequest;
	}

	public void setBookingRequest(List<BookingRequest> bookingRequest) {
		this.bookingRequest = bookingRequest;
	}

}
