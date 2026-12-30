package com.feedertech.finance.transaction.pendingproforma;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.master.user.UserDetail;

@Service
public class PendingProformaSummaryServiceImpl implements PendingProformaSummaryService {

	@Autowired
	PendingProformaSummaryDAO proformaSummaryDAO;

	@Override
	public PendingProformaSummaryResultBean getvessel(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		// TODO Auto-generated method stub
		return proformaSummaryDAO.getVessel(formCode, userDetails.getUserId());
	}

	@Override
	public List getVoyageList(String vesselCode) {
		// TODO Auto-generated method stub
		return proformaSummaryDAO.getVoyageList(vesselCode);
	}

	@Override
	public PendingProformaSummaryResultBean getslot() {
		// TODO Auto-generated method stub
		return proformaSummaryDAO.getslot();
	}

	@Override
	public PendingProformaSummaryResultBean getStack() {
		// TODO Auto-generated method stub
		return proformaSummaryDAO.getStack();
	}


	

	@Override
	public PendingProformaSummaryResultBean getpol(String voyageNo, boolean isAgent, String portList) {
		// TODO Auto-generated method stub
		return proformaSummaryDAO.getpol(voyageNo, isAgent, portList);
	}
	
	
	
	@Override
	public PendingProformaSummaryResultBean getpod(String voyageNo, boolean isAgent, String portList) {
		// TODO Auto-generated method stub
		return proformaSummaryDAO.getpod(voyageNo, isAgent, portList);
	}

	@Override
	public PendingProformaSummaryResultBean getBookingdtl() {
		// TODO Auto-generated method stub
		return proformaSummaryDAO.getBookingdtl();
	}

	@Override
	public List<PendingProformaSummary> searchInvoiceDtl(PendingProformaSummary pendingProformaSummary) {
		// TODO Auto-generated method stub
		return proformaSummaryDAO.searchInvoiceDtl(pendingProformaSummary);
	}

	@Override
	public List<PendingProformaSummary> searchFreightDtl(PendingProformaSummary pendingProformaSummary) {
		// TODO Auto-generated method stub
		return proformaSummaryDAO.searchFreightDtl(pendingProformaSummary);
	}
	
	
	
}



