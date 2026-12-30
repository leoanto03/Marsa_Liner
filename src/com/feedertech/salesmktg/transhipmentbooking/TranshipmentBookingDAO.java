package com.feedertech.salesmktg.transhipmentbooking;

import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.bksummary.BookingSummary;

public interface TranshipmentBookingDAO {

	public List<TranshipmentBookingHeader> getTranshipmentBookingList(int limit, int offset) throws Exception;

	public TranshipmentBookingDTO addTranshipmentBooking(TranshipmentBookingDTO transhipmentbookingData) throws CustomException;

	public TranshipmentBookingDTO editTranshipmentBooking(String transhipmentbookingId) throws CustomException;;

	public TranshipmentBookingResultBean getvessel();

	public String getvesselcapacity(String vessel, String sector);

	public TranshipmentBookingResultBean getslot();

	public TranshipmentBookingResultBean getallvoyage();

	public TranshipmentBookingResultBean getport(String voyageNo);

	public List getmlo();

	public TranshipmentBookingResultBean getservice(String voyageNo);

	public TranshipmentBookingResultBean getvoyage(String vesselId);

	public String deleteTranshipmentBooking(String transhipmentbookingId) throws CustomException, Exception;

	public TranshipmentBookingResultBean getdirectport();

	public TranshipmentBookingResultBean getAllocationTeus(String slotId, String bookReqDt) throws Exception;

	public List getPriorityLoading(String vesselId, String sectorId, String bookReqDt) throws Exception;

	public TranshipmentBookingResultBean getfpod(boolean isAgent, String portList,String company);
	
	public TranshipmentBookingResultBean forcastfpod(boolean isAgent, String portList,String company);

	public List<TranshipmentBooking> editTranshipmentBookingvessel(String voyage);

	public TranshipmentBookingResultBean updateTranshipmentBooking(TranshipmentBookingDTO transhipmentRequestData);

	public TranshipmentBookingResultBean insertTranshipmentBooking(TranshipmentBookingDTO transhipmentRequestData);

	public List<TranshipmentBookingHeader> searchList(String vessel, String voyage);

	public List<BookingSummary> getBookingSummaryReport(String vessel, String voyage);
}
