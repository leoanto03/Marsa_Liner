package com.feedertech.salesmktg.bkgrequest;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.finance.invoice.proformaInvoice.ProformaInvoiceBean;
import com.feedertech.operations.voyage.planVoyage.PlanVoyageResultBean;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingResultBean;

public interface BookingRequestService {

	public List<BookingRequestHeader> getBookingRequestList(int limit, int offset, String formCode, String userId) throws Exception;

	public BookingRequestResultBean addBookingRequest(BookingRequestDTO bookingRequestData) throws Exception;

	public BookingRequestResultBean editBookingRequest(String bookingRequestId) throws Exception;

	public BookingRequestResultBean editBookingRequestPol(String bookingRequestId, List<String> polList,List<String> podList,String Slot) throws Exception;

	public boolean deleteBookingRequest(String bookingRequesDtltId, String bookingRequestId) throws Exception;

	public BookingRequestResultBean getvessel(String formCode);

	public BookingRequestResultBean getvoyage(String vesselId);

	public BookingRequestResultBean getservice(String voyageNo);

	public List getslot();

	public List<BookingRequest> getSubSlotList();

	public List getpol(String voyageNo, boolean isAgent, String portList,String userCompany);
	
	public List getpolbasedISO(String voyageNo, boolean isAgent, String portList,String userCompany,String portiso);

	
	public List getportiso(String voyageNo, boolean isAgent, String portList,String userCompany);
	public List getPortIsoMaster();
	public List getIsoMaster(String voyage);
	public List getPortIsoMap();

	public List getpod(String voyageNo, boolean isAgent, String portList,String userCompany);

	public List getmlo();

	public String getvesselcapacity(String vessel, String sector);
	
	BookingRequestResultBean updateBookingRequest(BookingRequestDTO bookingRequestData) throws Exception;

	public List<BookingRequestHeader> getVesselVoyage(String vessel);

	public BookingRequestResultBean getVoyage(String formCode);

	public List getPriorityLoading(String vesselId,String voyageId, String sectorId, String bookingDate,String tableName) throws Exception;
	
	public BookingRequestResultBean getPayerDetails(String payerCode);


	public List getAllocationTeus(String vesselId,String voyageId, String sectorId, String bookingDate,String tableName) throws Exception;

	public String fetchvesselcapacity(String pol, String pod, String voyageId) throws Exception;

	public List getstack();

	public List fetchpayerCode(String mloShortName);

	// public void uploadFile(MultipartFile file);

	public BookingRequestResultBean getMoves(MovesBean movesObj);

	BookingRequestResultBean checkAvailVoyage(String vesselId, String voyageNo);

	public String uploadFile(MultipartFile file, String actionFlag);

	public String getweight(String vessel, String sector);

	public BookingRequestResultBean getRobList(BookingRequestHeader bookingRequestHeader) throws Exception;

	public boolean checkTranshipmentBookingExsists(String bookingReqDtlId);

	public BookingRequestResultBean deleteAllBookingRequest(BookingRequestResultBean bookingRequestResultBean);

	public BookingRequestResultBean getBookingBasedPol(BookingFilterBean bookingFilter);

	public List<BookingFilterBean> fetchMlopayerCode();

	public BookingRequestResultBean getVslVoy(String bookReqId);

	public BookingRequestResultBean deleteAllBooking(BookingRequestResultBean bookingRequestResultBean);
	
	public List<String> fetchpayer(String mloShortName);
	public List<String> getPayer();
	
	public List<String> fetchpayerCodePOD(String pol, String pod, String mloShortName, String bookDtlID);

	public BookingRequestResultBean addBookingRequestDraft(BookingRequestDTO bookingRequestData);

	public BookingRequestResultBean getBookingDraftBasedPol(BookingFilterBean bookingFilter);

	public BookingRequestResultBean editBookingReqDraftPol(String bookingRequestId, List<String> pol) throws Exception;

	public BookingRequestResultBean email(BookingRequestResultBean objBooking) throws Exception;
	
	public TranshipmentBookingResultBean getfpod(boolean isAgent, String portList,String company);
	
	public void saveBookingRequestHeader(PlanVoyageResultBean planVoyageHeader);
	
	public String getRegenProformaInvoice(String bookingDtlId);
	
	public boolean updateProformaMailSentStatus(String invoiceNo) throws Exception;

	public void insert_Proforma_Amount(BookingRequestResultBean bookingRequestResultBean, String method);

	public void call_proformaInvoice_delete(ProformaInvoiceBean proformaBean);
	
	public void call_proformarequest_cancel(String bookDtlId);
	
	public BookingRequestResultBean getQuotationList(String pol, String vessel, String voyage);

	public BookingRequestResultBean getQuotationDetails(String quotationNo, String voyageNo);
	
	public BookingRequestResultBean getCustomerSpecificBooking(String bookingRequestId,String mloCode) throws Exception;
} 
