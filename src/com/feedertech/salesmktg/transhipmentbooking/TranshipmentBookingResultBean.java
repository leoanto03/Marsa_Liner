package com.feedertech.salesmktg.transhipmentbooking;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;
import com.feedertech.salesmktg.bksummary.BookingSummary;

public class TranshipmentBookingResultBean extends BasicResultBean {
	private static final long serialVersionUID = 1L;

	private List<TranshipmentBookingHeader> lTranshipmentBooking;

	private TranshipmentBookingHeader objTranshipmentBooking;

	private List listTranshipmentBookingBean;

	private List slotList;

	private List fpodList;

	private List vesselList;

	private List voyageList;

	private List serviceList;

	private List polList;

	private List directport;

	private List priorityList;
	private List<BookingSummary> lBookingSummary;
	private List<ReportHeaderBean> bookingSummaryHeaderList;

	public List<TranshipmentBookingHeader> getlTranshipmentBooking() {
		return lTranshipmentBooking;
	}

	public void setlTranshipmentBooking(List<TranshipmentBookingHeader> lTranshipmentBooking) {
		this.lTranshipmentBooking = lTranshipmentBooking;
	}

	public TranshipmentBookingHeader getTranshipmentBooking() {
		return objTranshipmentBooking;
	}

	public void setTranshipmentBooking(TranshipmentBookingHeader objTranshipmentBooking) {
		this.objTranshipmentBooking = objTranshipmentBooking;
	}

	public List getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

	public List getServiceList() {
		return serviceList;
	}

	public void setServiceList(List serviceList) {
		this.serviceList = serviceList;
	}

	public List getPolList() {
		return polList;
	}

	public void setPolList(List polList) {
		this.polList = polList;
	}

	public List getVesselList() {
		return vesselList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	public List getDirectport() {
		return directport;
	}

	public void setDirectport(List directport) {
		this.directport = directport;
	}

	public List getSlotList() {
		return slotList;
	}

	public void setSlotList(List slotList) {
		this.slotList = slotList;
	}

	public List getPriorityList() {
		return priorityList;
	}

	public void setPriorityList(List priorityList) {
		this.priorityList = priorityList;
	}

	public List getListTranshipmentBookingBean() {
		return listTranshipmentBookingBean;
	}

	public void setListTranshipmentBookingBean(List listTranshipmentBookingBean) {
		this.listTranshipmentBookingBean = listTranshipmentBookingBean;
	}

	public List getFpodList() {
		return fpodList;
	}

	public void setFpodList(List fpodList) {
		this.fpodList = fpodList;
	}

	public List<BookingSummary> getlBookingSummary() {
		return lBookingSummary;
	}

	public void setlBookingSummary(List<BookingSummary> lBookingSummary) {
		this.lBookingSummary = lBookingSummary;
	}

	public List<ReportHeaderBean> getBookingSummaryHeaderList() {
		return bookingSummaryHeaderList;
	}

	public void setBookingSummaryHeaderList(List<ReportHeaderBean> bookingSummaryHeaderList) {
		this.bookingSummaryHeaderList = bookingSummaryHeaderList;
	}

}
