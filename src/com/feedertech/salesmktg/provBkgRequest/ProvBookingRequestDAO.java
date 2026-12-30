package com.feedertech.salesmktg.provBkgRequest;

import java.text.ParseException;
import java.util.HashMap;
import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.bkgrequest.BookingFilterBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequestResultBean;

public interface ProvBookingRequestDAO {

	public List<ProvBookingRequestHeader> getBookingRequestList(int limit, int offset, String formCode, String userId, boolean isAgent,
			String portList) throws Exception;

	public ProvBookingRequestResultBean addBookingRequest(ProvBookingRequestDTO bookingRequestData, boolean isAgent, String portList)
			throws CustomException;

	public ProvBookingRequestResultBean getvessel(String formCode, String userId);

	public String getweight(String vessel, String sector);

	public List getslot();

	public List getpol(String voyageNo, boolean isAgent, String portList);

	public List getpod(String voyageNo, boolean isAgent, String portList);

	public ProvBookingRequestResultBean getMoves(ProvMovesBean movesObj);

	public List getmlo();

	public ProvBookingRequestResultBean getvoyage(String vesselId);

	public boolean deleteBookingRequest(String bookingRequestDtlId, String bookingRequestId) throws CustomException, Exception;

	public boolean updateBookingRequest(ProvBookingRequestDTO bookingRequestData) throws CustomException, ParseException;

	public String fetchvesselcapacity(String pol, String pod, String voyageId) throws Exception;

	public List getstack();

	public List fetchpayerCode(String mloShortName);


	public HashMap<String, String> getCustomer();

	public List<HashMap<String, String>> getPort(String vessel, String voyage);

	public HashMap<String, String> getStack();

	public HashMap<String, String> getSlot();

	public String InsertUploadData(ProvBookingRequestHeader bean, boolean isOverWriteable);

	public String getBookingId(String vesselId, String voyageNo);
	
	public String getDraftBookingId(String vesselId, String voyageNo);
	
	public ProvBookingRequestResultBean getSplitPortDetails(ProvBookingRequestDTO objWholeData);

	public boolean isOverwriteable(ProvBookingRequestHeader bean);

	public boolean checkVslVoySer(String vessel, String voyage, String service);

	public void deleteBookingForVoyage(String voyageNo);

	public List<HashMap<String, String>> getPodPort(String vessel, String voyage);

	public BookingRequestResultBean updateBookingReqId(BookingRequestResultBean bookingRequestResultBean);

	public List<ProvBookingRequest> getSubSlotList();
	
	public ProvBookingRequestResultBean getBookingBasedPol(BookingFilterBean bookingFilter);
	
	public ProvBookingRequestResultBean editBookingRequestPol(String bookingRequestId, boolean isAgent) throws CustomException;
	
}
