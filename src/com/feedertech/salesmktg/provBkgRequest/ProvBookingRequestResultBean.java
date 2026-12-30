package com.feedertech.salesmktg.provBkgRequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequestResultBean;
import com.feedertech.salesmktg.bksummary.BookingSummaryDto;

@SuppressWarnings("rawtypes")
public class ProvBookingRequestResultBean extends BasicResultBean {
	private static final long serialVersionUID = 1L;
	private List vesselList;
	private List slotList;
	private List subSlotList;
	private List movescal;
	private List voyageList;
	private List quotationList;
	private List serviceList;
	private List voyageDirectList;
	private List listBookingRequestBean;
	private List allocationList;
	private List priorityList;
	private List mloList;
	private List fpod;
	private List stackList;
	private List portList;
	private List podList;
	private ProvBookingRequestResultBean portsSplitList;
	private ProvBookingRequestResultBean portsSplitInitialList;
	private BookingRequestResultBean robListView;
	private List<String> errorList;
	private String bookingDetailId;
	private String bookingReqId;
	private String weight;
	private String vesselCapacity;
	private ArrayList<String> slotSet = new ArrayList<String>();
	private List<Map<String, Object>> resultList = new ArrayList<Map<String, Object>>();
	Map<String, ArrayList<BookingSummaryDto>> bookSumMap = new HashMap<String, ArrayList<BookingSummaryDto>>();

	private ProvBookingRequestHeader bookingRequestHeader;
	private List<ProvBookingRequest> bookingRequest = new ArrayList<ProvBookingRequest>();
	private List<String> transMloList = new ArrayList<String>();

	public List<String> getTransMloList() {
		return transMloList;
	}

	public void setTransMloList(List<String> transMloList) {
		this.transMloList = transMloList;
	}

	public void addTransMlo(String mlo) {
		this.transMloList.add(mlo);
	}

	public ArrayList<String> getSlotSet() {
		return slotSet;
	}

	public void setSlotSet(ArrayList<String> slotSet) {
		this.slotSet = slotSet;
	}

	public List<Map<String, Object>> getResultList() {
		return resultList;
	}

	public void setResultList(List<Map<String, Object>> resultList) {
		this.resultList = resultList;
	}

	public Map<String, ArrayList<BookingSummaryDto>> getBookSumMap() {
		return bookSumMap;
	}

	public void setBookSumMap(Map<String, ArrayList<BookingSummaryDto>> bookSumMap) {
		this.bookSumMap = bookSumMap;
	}

	public ProvBookingRequestHeader getBookingRequestHeader() {
		return bookingRequestHeader;
	}

	public void setBookingRequestHeader(ProvBookingRequestHeader bookingRequestHeader) {
		this.bookingRequestHeader = bookingRequestHeader;
	}

	private List<ProvBookingRequestHeader> lBookingRequest;

	private ProvBookingRequestHeader objBookingRequest;

	public List<ProvBookingRequestHeader> getlBookingRequest() {
		return lBookingRequest;
	}

	public void setlBookingRequest(List<ProvBookingRequestHeader> lBookingRequest) {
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

	public ProvBookingRequestHeader getObjBookingRequest() {
		return objBookingRequest;
	}

	public void setObjBookingRequest(ProvBookingRequestHeader objBookingRequest) {
		this.objBookingRequest = objBookingRequest;
	}

	public List<ProvBookingRequest> getBookingRequest() {
		return bookingRequest;
	}

	public void setBookingRequest(List<ProvBookingRequest> bookingRequest) {
		this.bookingRequest = bookingRequest;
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

	public ProvBookingRequestResultBean getPortsSplitList() {
		return portsSplitList;
	}

	public void setPortsSplitList(ProvBookingRequestResultBean portsSplitList) {
		this.portsSplitList = portsSplitList;
	}

	public ProvBookingRequestResultBean getPortsSplitInitialList() {
		return portsSplitInitialList;
	}

	public void setPortsSplitInitialList(ProvBookingRequestResultBean portsSplitInitialList) {
		this.portsSplitInitialList = portsSplitInitialList;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}

	public String getBookingDetailId() {
		return bookingDetailId;
	}

	public void setBookingDetailId(String bookingDetailId) {
		this.bookingDetailId = bookingDetailId;
	}

	public String getBookingReqId() {
		return bookingReqId;
	}

	public void setBookingReqId(String bookingReqId) {
		this.bookingReqId = bookingReqId;
	}

	public List<String> getErrorList() {
		return errorList;
	}

	public void setErrorList(List<String> errorList) {
		this.errorList = errorList;
	}

	public void addBookingRequest(ProvBookingRequest bookingRequest) {
		this.bookingRequest.add(bookingRequest);
	}

	public List getMloList() {
		return mloList;
	}

	public void setMloList(List mloList) {
		this.mloList = mloList;
	}

	public List getFpod() {
		return fpod;
	}

	public void setFpod(List fpod) {
		this.fpod = fpod;
	}

	public List getStackList() {
		return stackList;
	}

	public void setStackList(List stackList) {
		this.stackList = stackList;
	}

	public List getPortList() {
		return portList;
	}

	public void setPortList(List portList) {
		this.portList = portList;
	}

	public List getPodList() {
		return podList;
	}

	public void setPodList(List podList) {
		this.podList = podList;
	}

	public String getVesselCapacity() {
		return vesselCapacity;
	}

	public void setVesselCapacity(String vesselCapacity) {
		this.vesselCapacity = vesselCapacity;
	}

	public BookingRequestResultBean getRobListView() {
		return robListView;
	}

	public void setRobListView(BookingRequestResultBean robListView) {
		this.robListView = robListView;
	}

	public List getSubSlotList() {
		return subSlotList;
	}

	public void setSubSlotList(List subSlotList) {
		this.subSlotList = subSlotList;
	}

}
