package com.feedertech.salesmktg.transhipmentbooking;

import java.util.List;

import com.feedertech.salesmktg.bksummary.BookingSummary;

public interface TranshipmentBookingService {

	public List<TranshipmentBookingHeader> getTranshipmentBookingList(int limit, int offset) throws Exception;

	public TranshipmentBookingDTO addTranshipmentBooking(TranshipmentBookingDTO bookingRequestData) throws Exception;

	public TranshipmentBookingDTO editTranshipmentBooking(String bookingRequestId) throws Exception;

	public String deleteTranshipmentBooking(String bookingRequestId) throws Exception;

	public TranshipmentBookingResultBean getvessel();

	public TranshipmentBookingResultBean getslot();

	public TranshipmentBookingResultBean getport(String voyageNo);

	public List getmlo();

	public TranshipmentBookingResultBean getallvoyage();

	public TranshipmentBookingResultBean getvoyage(String vesselId);

	public TranshipmentBookingResultBean getservice(String voyageNo);

	public String getvesselcapacity(String vessel, String sector);

	public List<TranshipmentBooking> editTranshipmentBookingvessel(String voyage);

	public List<BookingSummary> getBookingSummaryReport(String vessel, String voyage);

	TranshipmentBookingResultBean updateTranshipmentBooking(TranshipmentBookingDTO bookingRequestData) throws Exception;

	public TranshipmentBookingResultBean getdirectport();

	public TranshipmentBookingResultBean getAllocationTeus(String slotId, String bookReqDt) throws Exception;

	public List getPriorityLoading(String vesselId, String sectorId, String bookReqDt) throws Exception;

	public TranshipmentBookingResultBean getfpod(boolean isAgent, String portList,String company);
	
	public TranshipmentBookingResultBean forcastfpod(boolean isAgent, String portList,String company);


	public TranshipmentBookingResultBean insertTranshipmentBooking(TranshipmentBookingDTO transhipmentRequestData);

	public List<TranshipmentBookingHeader> searchList(String vessel, String voyage);

}
