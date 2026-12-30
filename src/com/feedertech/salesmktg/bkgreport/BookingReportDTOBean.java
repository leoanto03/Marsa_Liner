package com.feedertech.salesmktg.bkgreport;

import java.util.List;

public class BookingReportDTOBean {

	private String typeName;
	private List<BookingReportBean> lsPolWiseBookingRpt;
	private List<BookingReportBean> finalTotlPodWiseBooking;
	private List<BookingReportBean> finalRobBookingRpt;
	private List<BookingReportBean> lsPolContainerWiseDtls;
	
	public String getTypeName() {
		return typeName;
	}
	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}
	
	
	public List<BookingReportBean> getLsPolWiseBookingRpt() {
		return lsPolWiseBookingRpt;
	}
	public void setLsPolWiseBookingRpt(List<BookingReportBean> lsPolWiseBookingRpt) {
		this.lsPolWiseBookingRpt = lsPolWiseBookingRpt;
	}
	public List<BookingReportBean> getFinalTotlPodWiseBooking() {
		return finalTotlPodWiseBooking;
	}
	public void setFinalTotlPodWiseBooking(List<BookingReportBean> finalTotlPodWiseBooking) {
		this.finalTotlPodWiseBooking = finalTotlPodWiseBooking;
	}
	
	public List<BookingReportBean> getFinalRobBookingRpt() {
		return finalRobBookingRpt;
	}
	public void setFinalRobBookingRpt(List<BookingReportBean> finalRobBookingRpt) {
		this.finalRobBookingRpt = finalRobBookingRpt;
	}
	public List<BookingReportBean> getLsPolContainerWiseDtls() {
		return lsPolContainerWiseDtls;
	}
	public void setLsPolContainerWiseDtls(List<BookingReportBean> lsPolContainerWiseDtls) {
		this.lsPolContainerWiseDtls = lsPolContainerWiseDtls;
	}
	
	
	
	
}
