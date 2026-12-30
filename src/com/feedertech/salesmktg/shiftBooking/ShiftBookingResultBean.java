package com.feedertech.salesmktg.shiftBooking;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class ShiftBookingResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;
	private List vesselList;
	private List slotList;
	private List movescal;
	private List voyageList;
	private List quotationList;
	private List serviceList;
	private List voyageDirectList;
	private List listBookingRequestBean;
	private List allocationList;
	private List priorityList;
	private boolean success;

	private ShiftBookingDetail shiftBookingHeader;
	private List<ShiftBooking> shiftBooking;
	private List<ShiftBookingDetail> lBookingRequest;
	private ShiftBookingDetail objBookingRequest;

	private List<SelectivityBean> lInvoiceGenaratePol;
	private List<SelectivityBean> lInvoiceGenaratePod;
	private List<SelectivityBean> lInvoiceGenarateFPod;
	private List<SelectivityBean> lInvoiceGenarateSlot;
	private List<SelectivityBean> lInvoiceGenarateCustomer;
	private List<String> duplicateBookReqList;
	private List<SelectivityBean> voyagePortList;
	private String message1;

	private List<ShiftBookingHeader> proformaDetailList;

	
	public List<ShiftBookingHeader> getProformaDetailList() {
		return proformaDetailList;
	}

	public void setProformaDetailList(List<ShiftBookingHeader> proformaDetailList) {
		this.proformaDetailList = proformaDetailList;
	}

	public List<ShiftBookingDetail> getlBookingRequest() {
		return lBookingRequest;
	}

	public void setlBookingRequest(List<ShiftBookingDetail> lBookingRequest) {
		this.lBookingRequest = lBookingRequest;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List getVesselList() {
		return vesselList;
	}

	public List getSlotList() {
		return slotList;
	}

	public List getVoyageList() {
		return voyageList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	public void setSlotList(List slotList) {
		this.slotList = slotList;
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

	public List getVoyageDirectList() {
		return voyageDirectList;
	}

	public void setVoyageDirectList(List voyageDirectList) {
		this.voyageDirectList = voyageDirectList;
	}

	public List getListBookingRequestBean() {
		return listBookingRequestBean;
	}

	public void setListBookingRequestBean(List listBookingRequestBean) {
		this.listBookingRequestBean = listBookingRequestBean;
	}

	public List getPriorityList() {
		return priorityList;
	}

	public void setPriorityList(List priorityList) {
		this.priorityList = priorityList;
	}

	public List getAllocationList() {
		return allocationList;
	}

	public void setAllocationList(List allocationList) {
		this.allocationList = allocationList;
	}

	public ShiftBookingDetail getObjBookingRequest() {
		return objBookingRequest;
	}

	public void setObjBookingRequest(ShiftBookingDetail objBookingRequest) {
		this.objBookingRequest = objBookingRequest;
	}

	public List getQuotationList() {
		return quotationList;
	}

	public void setQuotationList(List quotationList) {
		this.quotationList = quotationList;
	}

	public List getMovescal() {
		return movescal;
	}

	public void setMovescal(List movescal) {
		this.movescal = movescal;
	}

	public List<ShiftBooking> getShiftBooking() {
		return shiftBooking;
	}

	public void setShiftBooking(List<ShiftBooking> shiftBooking) {
		this.shiftBooking = shiftBooking;
	}

	public ShiftBookingDetail getShiftBookingHeader() {
		return shiftBookingHeader;
	}

	public void setShiftBookingHeader(ShiftBookingDetail shiftBookingHeader) {
		this.shiftBookingHeader = shiftBookingHeader;
	}

	@Override
	public boolean isSuccess() {
		return success;
	}

	@Override
	public void setSuccess(boolean success) {
		this.success = success;
	}

	public List<SelectivityBean> getlInvoiceGenaratePol() {
		return lInvoiceGenaratePol;
	}

	public void setlInvoiceGenaratePol(List<SelectivityBean> lInvoiceGenaratePol) {
		this.lInvoiceGenaratePol = lInvoiceGenaratePol;
	}

	public List<SelectivityBean> getlInvoiceGenaratePod() {
		return lInvoiceGenaratePod;
	}

	public void setlInvoiceGenaratePod(List<SelectivityBean> lInvoiceGenaratePod) {
		this.lInvoiceGenaratePod = lInvoiceGenaratePod;
	}

	public List<SelectivityBean> getlInvoiceGenarateSlot() {
		return lInvoiceGenarateSlot;
	}

	public void setlInvoiceGenarateSlot(List<SelectivityBean> lInvoiceGenarateSlot) {
		this.lInvoiceGenarateSlot = lInvoiceGenarateSlot;
	}

	public List<SelectivityBean> getlInvoiceGenarateCustomer() {
		return lInvoiceGenarateCustomer;
	}

	public void setlInvoiceGenarateCustomer(List<SelectivityBean> lInvoiceGenarateCustomer) {
		this.lInvoiceGenarateCustomer = lInvoiceGenarateCustomer;
	}

	public List<String> getDuplicateBookReqList() {
		return duplicateBookReqList;
	}

	public void setDuplicateBookReqList(List<String> duplicateBookReqList) {
		this.duplicateBookReqList = duplicateBookReqList;
	}

	public List<SelectivityBean> getVoyagePortList() {
		return voyagePortList;
	}

	public void setVoyagePortList(List<SelectivityBean> voyagePortList) {
		this.voyagePortList = voyagePortList;
	}

	public List<SelectivityBean> getlInvoiceGenarateFPod() {
		return lInvoiceGenarateFPod;
	}

	public void setlInvoiceGenarateFPod(List<SelectivityBean> lInvoiceGenarateFPod) {
		this.lInvoiceGenarateFPod = lInvoiceGenarateFPod;
	}

	public String getMessage1() {
		return message1;
	}

	public void setMessage1(String message1) {
		this.message1 = message1;
	}

}
