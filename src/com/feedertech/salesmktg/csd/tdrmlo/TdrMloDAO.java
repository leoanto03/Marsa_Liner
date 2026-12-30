package com.feedertech.salesmktg.csd.tdrmlo;

import java.util.List;

import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;

public interface TdrMloDAO {

	public TdrMloResultBean getVesselList(String formCode, String userId);

	public TdrMloResultBean getVoyageList(String vesselCode);

	public TdrMloResultBean getMloList(String voyageId);

	public TdrMloResultBean getPolList(String voyageId);

	public TdrMloResultBean getPodList(String voyageId, String portSequence);

	public TdrMloResultBean saveTdrMlo(TdrMloBean tdrMlo);

	public TdrMloResultBean viewArrivalNotice(TdrMloBean tdrmlobean);

	public int getCount(TdrMloBean tdrmlobean);

	public TdrMloResultBean getviewtdr(TdrMloBean tdrmlobean);

	public TdrMloResultBean getviewcargoArrival(TdrMloBean tdrmlobean);

	public List<TdrMloBean> getslotmsghdr(String voyage, String mloName, TdrDetails userArrivalNotice);

	public boolean save(TdrMloBean bean);

	public boolean update(TdrMloBean bean);

	public List<TdrMloBean> getEmailBankServiceList();

	public List<TdrMloBean> getEmailBankServiceData(TdrMloBean emailBankServiceBean);

	public boolean checkduplication(TdrMloBean tdrmlobean);

	public List<TdrMloBean> getServiceList();

	public List<LoadingSummaryContainerBean> getViewLoadingSummaryDetails(String voyage, String subSlot);

	

	
}