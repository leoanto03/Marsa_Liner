package com.feedertech.salesmktg.bkgrequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.salesmktg.bksummary.BookingSummaryDto;
import com.feedertech.salesmktg.quotation.QuotationBean;

@SuppressWarnings("rawtypes")
public class BookingRequestResultBean extends BasicResultBean {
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
	private List mloList;
	private List fpod;
	private List stackList;
	private List portList;
	private List portisoList;
	private List podList;
	private BookingRequestResultBean portsSplitList;
	private BookingRequestResultBean portsSplitInitialList;
	private BookingRequestResultBean robListView;
	private List<String> errorList;
	private List<String> errorListCreditCustomer;
	private String bookingDetailId;
	private String bookingReqId;
	private String weight;
	private String vesselCapacity;
	private boolean isAgent;
	private ArrayList<String> slotSet = new ArrayList<>();
	private List<Map<String, Object>> resultList = new ArrayList<>();
	Map<String, ArrayList<BookingSummaryDto>> bookSumMap = new HashMap<>();
	private Set<String> purchaseQuoteExist;
	private boolean bookingContainerSpecialCondition;

	private BookingRequestHeader bookingRequestHeader;

	private List<BookingRequest> bookingRequest = new ArrayList<>();
	private List<BookingRequestHeader> deleteList  = new ArrayList<>();
	private List<String> transMloList = new ArrayList<>();
	private List<BookingRequest> subSlotList = new ArrayList<>();
	private String bookingContainerSpecial;
	private String remarks;
	private List<String> detailIdList;
	
	public String getPayer_location() {
		return payer_location;
	}

	public void setPayer_location(String payer_location) {
		this.payer_location = payer_location;
	}

	public String getPayer_email() {
		return payer_email;
	}

	public void setPayer_email(String payer_email) {
		this.payer_email = payer_email;
	}

	public String getPayer_type() {
		return payer_type;
	}

	public void setPayer_type(String payer_type) {
		this.payer_type = payer_type;
	}

	private String payer_location;
	private String payer_email;
	private String payer_type;
	
	private List<QuotationBean> lQuotationBean;

	private boolean quotationStatus;
	private String quotationNo;
	
	
	public boolean isQuotationStatus() {
		return quotationStatus;
	}

	public void setQuotationStatus(boolean quotationStatus) {
		this.quotationStatus = quotationStatus;
	}

	public String getQuotationNo() {
		return quotationNo;
	}

	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}

	public List<String> getDetailIdList() {
		return detailIdList;
	}

	public void setDetailIdList(List<String> detailIdList) {
		this.detailIdList = detailIdList;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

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

	public BookingRequestHeader getBookingRequestHeader() {
		return bookingRequestHeader;
	}

	public void setBookingRequestHeader(BookingRequestHeader bookingRequestHeader) {
		this.bookingRequestHeader = bookingRequestHeader;
	}

	private List<BookingRequestHeader> lBookingRequest;

	private BookingRequestHeader objBookingRequest;

	public List<BookingRequestHeader> getlBookingRequest() {
		return lBookingRequest;
	}

	public void setlBookingRequest(List<BookingRequestHeader> lBookingRequest) {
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

	public BookingRequestHeader getObjBookingRequest() {
		return objBookingRequest;
	}

	public void setObjBookingRequest(BookingRequestHeader objBookingRequest) {
		this.objBookingRequest = objBookingRequest;
	}

	public List<BookingRequest> getBookingRequest() {
		return bookingRequest;
	}

	public void setBookingRequest(List<BookingRequest> bookingRequest) {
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

	public BookingRequestResultBean getPortsSplitList() {
		return portsSplitList;
	}

	public void setPortsSplitList(BookingRequestResultBean portsSplitList) {
		this.portsSplitList = portsSplitList;
	}

	public BookingRequestResultBean getPortsSplitInitialList() {
		return portsSplitInitialList;
	}

	public void setPortsSplitInitialList(BookingRequestResultBean portsSplitInitialList) {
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
	
	public List<String> getErrorListCreditCustomer() {
		return errorListCreditCustomer;
	}

	public void setErrorListCreditCustomer(List<String> errorListCreditCustomer) {
		this.errorListCreditCustomer = errorListCreditCustomer;
	}

	public List<String> getErrorList() {
		return errorList;
	}

	public void setErrorList(List<String> errorList) {
		this.errorList = errorList;
	}

	public void addBookingRequest(BookingRequest bookingRequest) {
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

	public BookingRequestResultBean getRobListView() {
		return robListView;
	}

	public void setRobListView(BookingRequestResultBean robListView) {
		this.robListView = robListView;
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

	public boolean isAgent() {
		return isAgent;
	}

	public void setAgent(boolean isAgent) {
		this.isAgent = isAgent;
	}

	public List<BookingRequest> getSubSlotList() {
		return subSlotList;
	}

	public void setSubSlotList(List<BookingRequest> subSlotList) {
		this.subSlotList = subSlotList;
	}

	public List<BookingRequestHeader> getDeleteList() {
		return deleteList;
	}

	public void setDeleteList(List<BookingRequestHeader> deleteList) {
		this.deleteList = deleteList;
	}

	public Set<String> getPurchaseQuoteExist() {
		return purchaseQuoteExist;
	}

	public void setPurchaseQuoteExist(Set<String> purchaseQuoteExist) {
		this.purchaseQuoteExist = purchaseQuoteExist;
	}

	public String getBookingContainerSpecial() {
		return bookingContainerSpecial;
	}

	public void setBookingContainerSpecial(String bookingContainerSpecial) {
		this.bookingContainerSpecial = bookingContainerSpecial;
	}

	public boolean isBookingContainerSpecialCondition() {
		return bookingContainerSpecialCondition;
	}

	public void setBookingContainerSpecialCondition(boolean bookingContainerSpecialCondition) {
		this.bookingContainerSpecialCondition = bookingContainerSpecialCondition;
	}

	public List<QuotationBean> getlQuotationBean() {
		return lQuotationBean;
	}

	public void setlQuotationBean(List<QuotationBean> lQuotationBean) {
		this.lQuotationBean = lQuotationBean;
	}

	public List getPortisoList() {
		return portisoList;
	}

	public void setPortisoList(List portisoList) {
		this.portisoList = portisoList;
	}
	

}
