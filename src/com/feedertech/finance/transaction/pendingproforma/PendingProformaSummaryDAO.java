package com.feedertech.finance.transaction.pendingproforma;

import java.util.List;

public interface PendingProformaSummaryDAO {

	//PendingProformaSummaryResultBean getVesselList();

	PendingProformaSummaryResultBean getVessel(String formCode, String userId);

	
	List getVoyageList(String vesselCode);


	PendingProformaSummaryResultBean getslot();


	PendingProformaSummaryResultBean getStack();


	public PendingProformaSummaryResultBean getpol(String voyageNo, boolean isAgent, String portList);
	
	public PendingProformaSummaryResultBean getpod(String voyageNo, boolean isAgent, String portList);


	PendingProformaSummaryResultBean getBookingdtl();


	List<PendingProformaSummary> searchInvoiceDtl(PendingProformaSummary pendingProformaSummary);


	List<PendingProformaSummary> searchFreightDtl(PendingProformaSummary pendingProformaSummary);


	
}
