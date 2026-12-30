package com.feedertech.salesmktg.provBkgRequest;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.salesmktg.bkgrequest.BookingFilterBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequestDTO;
import com.feedertech.salesmktg.bkgrequest.BookingRequestResultBean;

public interface ProvBookingRequestService {

	public List<ProvBookingRequestHeader> getBookingRequestList(int limit, int offset, String formCode, String userId) throws Exception;

	public ProvBookingRequestResultBean addBookingRequest(ProvBookingRequestDTO bookingRequestData) throws Exception;

	public boolean deleteBookingRequest(String bookingRequesDtltId, String bookingRequestId) throws Exception;

	public ProvBookingRequestResultBean getvessel(String formCode);

	public ProvBookingRequestResultBean getvoyage(String vesselId);

	public List getslot();

	public List getpol(String voyageNo, boolean isAgent, String portList);

	public List getpod(String voyageNo, boolean isAgent, String portList);

	public List getmlo();

	public String fetchvesselcapacity(String pol, String pod, String voyageId) throws Exception;

	public List getstack();

	public List fetchpayerCode(String mloShortName);

	public ProvBookingRequestResultBean getMoves(ProvMovesBean movesObj);

	public String uploadFile(MultipartFile file, String actionFlag);

	public String getweight(String vessel, String sector);

	public ProvBookingRequestResultBean deleteAllBookingRequest(ProvBookingRequestResultBean bookingRequestResultBean);

	public BookingRequestResultBean updateBookingReqId(BookingRequestResultBean bookingRequestResultBean);
	
	public ProvBookingRequestResultBean getBookingBasedPol(BookingFilterBean bookingFilter);
	
	public ProvBookingRequestResultBean editBookingRequestPol(String bookingRequestId, boolean isAgent) throws CustomException;
	
	public BookingRequestDTO getBookingForConform(BookingRequestDTO bRDTRequestDTO);

	public String getBookingId(String vesselId, String voyageNo);

}
