package com.feedertech.finance.transaction.pendingproforma;

import java.util.List;

public interface PendingProformaSummaryService {


	public PendingProformaSummaryResultBean getvessel(String formCode);


public List getVoyageList(String vesselCode);


public PendingProformaSummaryResultBean getslot();


public PendingProformaSummaryResultBean getStack();

public PendingProformaSummaryResultBean getpol(String voyageNo, boolean isAgent, String portList);


public PendingProformaSummaryResultBean getpod(String voyageNo, boolean isAgent, String portList);


public PendingProformaSummaryResultBean getBookingdtl();




public List<PendingProformaSummary>  searchInvoiceDtl(PendingProformaSummary pendingProformaSummary);


public List<PendingProformaSummary> searchFreightDtl(PendingProformaSummary pendingProformaSummary);



	
	
	
}
