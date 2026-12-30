package com.feedertech.salesmktg.bkgrequest;

import java.text.ParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Set;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.user.UserDetail;
import com.feedertech.operations.voyage.planVoyage.PlanVoyageResultBean;
import com.feedertech.salesmktg.transhipmentbooking.TranshipmentBookingResultBean;

public interface BookingRequestDAO {

	public List<BookingRequestHeader> getBookingRequestList(int limit, int offset, String formCode, String userId, boolean isAgent, String portList,String companyCode)
			throws Exception;

	// public boolean addBookingRequest(BookingRequestDTO bookingRequestData)
	// throws CustomException;

	public BookingRequestResultBean addBookingRequest(BookingRequestDTO bookingRequestData, boolean isAgent, String portList) throws CustomException;

	public BookingRequestResultBean editBookingRequest(String bookingRequestId, boolean isAgent, String portList,int quoteCheck) throws CustomException;

	public BookingRequestResultBean getvessel(String formCode, String userId);

	public String getvesselcapacity(String vessel, String sector);
	
	public String getweight(String vessel, String sector);

	public String getVoyageType(String voyage);
	
	public List getslot();

	public List getpol(String voyageNo, boolean isAgent, String portList,String userCompany);
	public List getpolbasedISO(String voyageNo, boolean isAgent, String portList,String userCompany,String portiso);
	
	public List getportiso(String voyageNo, boolean isAgent, String portList,String userCompany);
	public List getPortIsoMaster();
	public List getPortIsoMap();
	
	public List getIsoMaster(String vesselId);

	public List getpod(String voyageNo, boolean isAgent, String portList,String userCompany);

	public BookingRequestResultBean getMoves(MovesBean movesObj);

	public List getmlo();

	public BookingRequestResultBean getservice(String voyageNo);

	public BookingRequestResultBean getvoyage(String vesselId);

	public boolean deleteBookingRequest(String bookingRequestDtlId, String bookingRequestId) throws CustomException, Exception;

	public BookingRequestResultBean updateBookingRequest(BookingRequestDTO bookingRequestData,List<BookingRequest> availablebookingRequest) throws CustomException, ParseException;

	public List<BookingRequestHeader> getVesselVoyage(String vessel);

	public BookingRequestResultBean getVoyage(String formCode, String userId);
	
	public BookingRequestResultBean getPayerDetails(String payerCode);

	public List getPriorityLoading(String vesselId,String voyageId, String sectorId, String bookingDate,String tableName) throws Exception;

	public List getAllocationTeus(String vesselId,String voyageId, String sectorId, String bookingDate,String tableName) throws Exception;

	public String fetchvesselcapacity(String pol, String pod, String voyageId) throws Exception;

	public List getstack();

	public List fetchpayerCode(String mloShortName);
	
	public List<String> fetchpayerCodePOD(String pol, String pod, String mloShortName, String bookDtlID);

	public void uploadFile(MultipartFile file);

	public BookingRequestResultBean checkAvailVoyage(String vesselId, String voyageNo, boolean isAgent, String portList);

	public HashMap<String, String> getCustomer();

	public List<HashMap<String, String>> getPort(String vessel, String voyage);

	public HashMap<String, String> getStack();

	public HashMap<String, String> getSlot();

	public HashMap<String, String> getsubSlot();

	public String InsertUploadData(BookingRequestHeader bean, boolean isOverWriteable,String polKey);

	public String getBookingId(String vesselId, String voyageNo);

	public BookingRequestResultBean getSplitPortDetails(BookingRequestDTO objWholeData);

	public BookingRequestResultBean getRobList(BookingRequestHeader bookingRequestHeader) throws Exception;

	public boolean checkTranshipmentBookingExsists(String bookingReqDtlId);

	public boolean isOverwriteable(BookingRequestHeader bean,String polKey);

	public boolean checkVslVoySer(String vessel, String voyage, String service);

	public void deleteBookingForVoyage(String voyageNo);

	public List<HashMap<String, String>> getPodPort(String vessel, String voyage);

	public List<BookingRequest> getSubSlotList();

	public BookingRequestResultBean getBookingBasedPol(BookingFilterBean bookingFilter);

	public List<BookingFilterBean> fetchMlopayerCode();

	public BookingRequestResultBean getVslVoy(String bookReqId);

	public BookingRequestResultBean editBookingRequestPol(String bookingRequestId, boolean isAgent,String portList,String podList,String slot) throws CustomException;
	
	public List<String> fetchpayer(String mloShortName);
	
	public List<String> getPayer();

	public BookingRequestResultBean addBookingRequestDraftProv(BookingRequestDTO bookingRequestData, boolean agent, String userPortStr, String bookingRequestNo);

	public BookingRequestResultBean getBookingDraftBasedPol(BookingFilterBean bookingFilter, String userid);

	public BookingRequestResultBean editBookingRequestDraftPol(String bookingRequestId, boolean agent, String pol) throws Exception;

	public String getserviceBasedLocation(String voyage);

	public BookingRequestResultBean email(BookingRequestResultBean objBooking) throws Exception;
	
	public TranshipmentBookingResultBean getfpod(boolean isAgent, String portList,String company);
	
	public void saveBookingRequestHeader(PlanVoyageResultBean planVoyageHeader);
	
//	public boolean checkPurchaseQuotaionExistOrNot(String voyage,String pol,String pod);

	public Set<String> purchaseQuoteCheck(Set<String> voyageDetailList);
	public List getIndianPort();

	public List<String> getCAnullifiedBookings(BookingRequestDTO mloShortName);
	
 	public String getRegenProformaInvoice(String bookingDtlId);
	
 	public boolean updateProformaMailSentStatus(String invoice) throws CustomException, Exception;
	
 	public Boolean checkForROBInvoice(BookingRequest bean,String voyage) ;
 	
 	public String getChkDpsitMlo();
 	
	public Integer getCorrectionApprvStatus(String correctionID);
	
	public BookingRequestResultBean editBookingRequestforOverwrite(String bookingRequestId, boolean isAgent, String portList, UserDetail userDetail) throws CustomException;

	public String getVoyageActivityOwn(String voyageID);
 	
	List getstackAll();

	HashMap<String, String> getStackAll();

	public Integer getmloType(String mlo);
	
	public String getpayerToCodeMLODtl(String mlo, String payername);

	public boolean getstack_count(String stack, String bookingDetailId);

	public void insert_Proforma_Amount(BookingRequestResultBean bookingRequestResultBean, String method); 
	
	  public BookingRequestResultBean getQuotationList(String pol, String vessel, String voyage) ;
	  
	  public BookingRequestResultBean getQuotationDetails(String quotationNo,String voyageNo);
	  
	  public BookingRequestResultBean getCustomerSpecificBooking(String bookingRequestId, boolean isAgent, String portList, int quoteCheck, String mloCode) throws CustomException ;

}
