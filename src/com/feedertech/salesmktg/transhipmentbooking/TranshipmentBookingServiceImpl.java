package com.feedertech.salesmktg.transhipmentbooking;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.salesmktg.bksummary.BookingSummary;

@Service
public class TranshipmentBookingServiceImpl implements TranshipmentBookingService {

	@Autowired
	TranshipmentBookingDAO transhipmentDAO;

	@Override
	public List<TranshipmentBookingHeader> getTranshipmentBookingList(int limit, int offset) throws Exception {
		return transhipmentDAO.getTranshipmentBookingList(limit, offset);
	}

	@Override
	public TranshipmentBookingDTO addTranshipmentBooking(TranshipmentBookingDTO transhipmentData) throws Exception {
		return transhipmentDAO.addTranshipmentBooking(transhipmentData);
	}

	@Override
	public TranshipmentBookingResultBean updateTranshipmentBooking(TranshipmentBookingDTO transhipmentData) throws Exception {
		return transhipmentDAO.updateTranshipmentBooking(transhipmentData);
	}

	@Override
	public TranshipmentBookingDTO editTranshipmentBooking(String transhipmentId) throws Exception {
		return transhipmentDAO.editTranshipmentBooking(transhipmentId);
	}

	@Override
	public String deleteTranshipmentBooking(String bookingDetailId) throws Exception {
		return transhipmentDAO.deleteTranshipmentBooking(bookingDetailId);
	}

	@Override
	public TranshipmentBookingResultBean getvessel() {
		// TODO Auto-generated method stub
		return transhipmentDAO.getvessel();
	}

	@Override
	public String getvesselcapacity(String vessel, String sector) {
		// TODO Auto-generated method stub
		return transhipmentDAO.getvesselcapacity(vessel, sector);
	}

	@Override
	public TranshipmentBookingResultBean getslot() {
		// TODO Auto-generated method stub
		return transhipmentDAO.getslot();
	}

	@Override
	public TranshipmentBookingResultBean getvoyage(String vesselId) {
		// TODO Auto-generated method stub
		return transhipmentDAO.getvoyage(vesselId);
	}

	@Override
	public TranshipmentBookingResultBean getport(String voyageNo) {
		// TODO Auto-generated method stub
		return transhipmentDAO.getport(voyageNo);
	}

	@Override
	public TranshipmentBookingResultBean getservice(String voyageNo) {
		// TODO Auto-generated method stub
		return transhipmentDAO.getservice(voyageNo);
	}

	@Override
	public List getmlo() {
		return transhipmentDAO.getmlo();
	}

	@Override
	public TranshipmentBookingResultBean getdirectport() {
		return transhipmentDAO.getdirectport();
	}

	@Override
	public TranshipmentBookingResultBean getAllocationTeus(String slotId, String bookReqDt) throws Exception {
		return transhipmentDAO.getAllocationTeus(slotId, bookReqDt);
	}

	@Override
	public List getPriorityLoading(String vesselId, String sectorId, String bookReqDt) throws Exception {
		return transhipmentDAO.getPriorityLoading(vesselId, sectorId, bookReqDt);
	}

	@Override
	public TranshipmentBookingResultBean getfpod(boolean isAgent, String portList,String company) {
		// TODO Auto-generated method stub
		return transhipmentDAO.getfpod(isAgent, portList,company);
	}
	
	@Override
	public TranshipmentBookingResultBean forcastfpod(boolean isAgent, String portList,String company) {
		// TODO Auto-generated method stub
		return transhipmentDAO.forcastfpod(isAgent, portList,company);
	}

	@Override
	public TranshipmentBookingResultBean insertTranshipmentBooking(TranshipmentBookingDTO transhipmentRequestData) {
		// TODO Auto-generated method stub
		return transhipmentDAO.insertTranshipmentBooking(transhipmentRequestData);
	}

	@Override
	public TranshipmentBookingResultBean getallvoyage() {
		// TODO Auto-generated method stub
		return transhipmentDAO.getallvoyage();
	}

	@Override
	public List<TranshipmentBooking> editTranshipmentBookingvessel(String voyage) {
		return transhipmentDAO.editTranshipmentBookingvessel(voyage);
	}

	@Override
	public List<BookingSummary> getBookingSummaryReport(String vessel, String voyage) {
		// TODO Auto-generated method stub
		return transhipmentDAO.getBookingSummaryReport(vessel, voyage);
	}

	@Override
	public List<TranshipmentBookingHeader> searchList(String vessel, String voyage) {
		// TODO Auto-generated method stub
		return transhipmentDAO.searchList(vessel, voyage);
	}

}
