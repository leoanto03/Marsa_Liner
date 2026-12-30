package com.feedertech.salesmktg.shiftBooking;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Service
public class ShiftBookingServiceImpl implements ShiftBookingService {

	@Autowired
	ShiftBookingDAO shiftBookingDAO;

	@Override
	public ShiftBookingResultBean doShift(ShiftBookingHeader shiftBookingObj, String userId) throws Exception {
		return shiftBookingDAO.doShift(shiftBookingObj, userId);
	}

	@Override
	public ShiftBookingResultBean doShiftwoArrDpt(ShiftBookingHeader shiftBookingObj, String userId) throws Exception {
		return shiftBookingDAO.doShiftwoArrDpt(shiftBookingObj, userId);
	}

	@Override
	public ShiftBookingResultBean checkArrDptExist(ShiftBookingHeader shiftBookingObj, String userId) throws Exception {
		return shiftBookingDAO.checkArrDptExist(shiftBookingObj, userId);
	}
	
	@Override
	public List<ShiftBookingDetail> getBookingRequestList(int limit, int offset) throws Exception {
		return shiftBookingDAO.getBookingRequestList(limit, offset);
	}

	@Override
	public List<ShiftBookingDetail> getBookingRequestSearchList(ShiftBooking objShiftBooking) throws Exception {
		return shiftBookingDAO.getBookingRequestSearchList(objShiftBooking);
	}

	@Override
	public ShiftBookingResultBean addBookingRequest(ShiftBookingDTO bookingRequestData) throws Exception {
		return shiftBookingDAO.addBookingRequest(bookingRequestData);
	}

	@Override
	public boolean updateBookingRequest(ShiftBookingDTO bookingRequestData) throws Exception {
		return shiftBookingDAO.updateBookingRequest(bookingRequestData);
	}

	@Override
	public ShiftBookingResultBean editBookingRequest(String bookingRequestId) throws Exception {
		return shiftBookingDAO.editBookingRequest(bookingRequestId);
	}

	@Override
	public boolean deleteBookingRequest(String bookingDetailId) throws Exception {
		return shiftBookingDAO.deleteBookingRequest(bookingDetailId);
	}

	@Override
	public ShiftBookingResultBean getvessel() {
		return shiftBookingDAO.getvessel();
	}

	@Override
	public String getvesselcapacity(String vessel, String sector) {
		return shiftBookingDAO.getvesselcapacity(vessel, sector);
	}

	@Override
	public List getslot() {
		return shiftBookingDAO.getslot();
	}

	@Override
	public ShiftBookingResultBean getvoyage(String vesselId) {
		return shiftBookingDAO.getvoyage(vesselId);
	}

	@Override
	public List getport(String voyageNo) {
		return shiftBookingDAO.getport(voyageNo);
	}

	@Override
	public ShiftBookingResultBean getservice(String voyageNo) {
		return shiftBookingDAO.getservice(voyageNo);
	}

	@Override
	public List getmlo() {
		return shiftBookingDAO.getmlo();
	}

	@Override
	public List<ShiftBookingDetail> getVesselVoyage(String vessel) {
		return shiftBookingDAO.getVesselVoyage(vessel);
	}

	@Override
	public ShiftBookingResultBean getVoyage() {
		return shiftBookingDAO.getVoyage();
	}

	@Override
	public List getPriorityLoading(String vesselId, String sectorId, String bookingDate) throws Exception {
		return shiftBookingDAO.getPriorityLoading(vesselId, sectorId, bookingDate);
	}

	@Override
	public List getAllocationTeus(String vesselId, String sectorId, String bookingDate) throws Exception {
		return shiftBookingDAO.getAllocationTeus(vesselId, sectorId, bookingDate);
	}

	@Override
	public String fetchvesselcapacity(String pol, String pod, String voyageId) throws Exception {
		return shiftBookingDAO.fetchvesselcapacity(pol, pod, voyageId);
	}

	@Override
	public List getstack() {
		return shiftBookingDAO.getstack();
	}

	@Override
	public List fetchpayerCode(String mloShortName) {
		return shiftBookingDAO.fetchpayerCode(mloShortName);
	}

	@Override
	public void uploadFile(MultipartFile file) {
		shiftBookingDAO.uploadFile(file);

	}

	@Override
	public ShiftBookingResultBean getMoves(ShiftBookingMovesBean movesObj) {
		return shiftBookingDAO.getMoves(movesObj);

	}

	@Override
	public List<SelectivityBean> getInvoicePolList(String voyageId) throws CustomException {

		return shiftBookingDAO.getInvoicePolList(voyageId);
	}

	@Override
	public List<SelectivityBean> getInvoicePodList(String voyageId) throws CustomException {

		return shiftBookingDAO.getInvoicePodList(voyageId);
	}

	@Override
	public List<SelectivityBean> getInvoiceSlotList(String voyageId) throws CustomException {

		return shiftBookingDAO.getInvoiceSlotList(voyageId);
	}

	@Override
	public List<SelectivityBean> getInvoiceCustomerList(String voyageId) throws CustomException {
		return shiftBookingDAO.getInvoiceCustomerList(voyageId);
	}

	@Override
	public List<SelectivityBean> getInvoicefPodList(String voyageId) throws CustomException {
		return shiftBookingDAO.getInvoicefPodList(voyageId);
	}

	@Override
	public List<SelectivityBean> getVoyagePortPol(ShiftBookingHeader shiftBooking) throws CustomException {
		return shiftBookingDAO.getVoyagePortPol(shiftBooking);
	}

	@Override
	public List<SelectivityBean> getVoyagePortPod(ShiftBookingHeader shiftBooking) throws CustomException {
		return shiftBookingDAO.getVoyagePortPod(shiftBooking);
	}
	
	@Override
	public ShiftBookingResultBean checkProformaExist(ShiftBookingHeader shiftBookingObj, String userId) throws Exception {
		return shiftBookingDAO.checkProformaExist(shiftBookingObj, userId);
	}

}
