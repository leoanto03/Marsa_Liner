package com.feedertech.salesmktg.shiftBooking;

import java.text.ParseException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface ShiftBookingDAO {

	public ShiftBookingResultBean doShift(ShiftBookingHeader shiftBookingObj, String userId) throws Exception;
	
	public ShiftBookingResultBean doShiftwoArrDpt(ShiftBookingHeader shiftBookingObj, String userId) throws Exception;

	public ShiftBookingResultBean checkArrDptExist(ShiftBookingHeader shiftBookingObj, String userId) throws Exception;

	public List<ShiftBookingDetail> getBookingRequestList(int limit, int offset) throws Exception;

	public List<ShiftBookingDetail> getBookingRequestSearchList(ShiftBooking objShiftBooking) throws Exception;

	public ShiftBookingResultBean addBookingRequest(ShiftBookingDTO bookingRequestData) throws CustomException;

	public ShiftBookingResultBean editBookingRequest(String bookingRequestId) throws CustomException;

	public ShiftBookingResultBean getvessel();

	public String getvesselcapacity(String vessel, String sector);

	public List getslot();

	public List getport(String voyageNo);

	public ShiftBookingResultBean getMoves(ShiftBookingMovesBean movesObj);

	public List getmlo();

	public ShiftBookingResultBean getservice(String voyageNo);

	public ShiftBookingResultBean getvoyage(String vesselId);

	public boolean deleteBookingRequest(String bookingRequestId) throws CustomException, Exception;

	public boolean updateBookingRequest(ShiftBookingDTO bookingRequestData) throws CustomException, ParseException;

	public List<ShiftBookingDetail> getVesselVoyage(String vessel);

	public ShiftBookingResultBean getVoyage();

	public List getPriorityLoading(String vesselId, String sectorId, String bookingDate) throws Exception;

	public List getAllocationTeus(String vesselId, String sectorId, String bookingDate) throws Exception;

	public String fetchvesselcapacity(String pol, String pod, String voyageId) throws Exception;

	public List getstack();

	public List fetchpayerCode(String mloShortName);

	public void uploadFile(MultipartFile file);

	List<SelectivityBean> getInvoicePolList(String voyageId) throws CustomException;

	List<SelectivityBean> getInvoicePodList(String voyageId) throws CustomException;

	List<SelectivityBean> getInvoiceSlotList(String voyageId) throws CustomException;

	List<SelectivityBean> getInvoiceCustomerList(String voyageId) throws CustomException;

	public List<SelectivityBean> getInvoicefPodList(String voyageId) throws CustomException;

	List<SelectivityBean> getVoyagePortPol(ShiftBookingHeader shiftBooking) throws CustomException;

	List<SelectivityBean> getVoyagePortPod(ShiftBookingHeader shiftBooking) throws CustomException;

	public ShiftBookingResultBean checkProformaExist(ShiftBookingHeader shiftBookingObj, String userId) throws Exception;

}
