package com.feedertech.salesmktg.transhipmentbooking;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class TranshipmentBookingDTO extends BasicResultBean {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private TranshipmentBookingHeader transhipmentRequestHeader;
	private List<TranshipmentBooking> transhipmentBooking;

	public TranshipmentBookingHeader getTranshipmentRequestHeader() {
		return transhipmentRequestHeader;
	}

	public List<TranshipmentBooking> getTranshipmentBooking() {
		return transhipmentBooking;
	}

	public void setTranshipmentRequestHeader(TranshipmentBookingHeader transhipmentRequestHeader) {
		this.transhipmentRequestHeader = transhipmentRequestHeader;
	}

	public void setTranshipmentBooking(List<TranshipmentBooking> transhipmentBooking) {
		this.transhipmentBooking = transhipmentBooking;
	}

}
