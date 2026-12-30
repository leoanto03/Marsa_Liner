package com.feedertech.salesmktg.csd.tdrmlo;

import java.util.List;

public interface TdrMloService {

	public TdrMloResultBean getVesselList(String formCode);

	public TdrMloResultBean getVoyageList(String vesselCode);

	public TdrMloResultBean getMloList(String voyageId);

	public TdrMloResultBean getPolList(String voyageId);

	public TdrMloResultBean getPodList(String voyageId, String portSequence);

	public TdrMloResultBean saveTdrMlo(TdrMloBean tdrMlo);

	public TdrMloResultBean viewArrivalNotice(TdrMloBean tdrmlobean);

	public int getCount(TdrMloBean tdrmlobean);

	public TdrMloResultBean getviewtdr(TdrMloBean tdrmlobean);

	public TdrMloResultBean getviewcargoArrival(TdrMloBean tdrmlobean);

	public boolean bulkMail(TdrMloBean tdrmlobean, String imgPath, String path);

	public boolean save(TdrMloBean bean);

	public boolean update(TdrMloBean bean);

	public List<TdrMloBean> getEmailBankServiceList();

	public List<TdrMloBean> getEmailBankServiceData(TdrMloBean emailBankServiceBean);

	public boolean checkduplication(TdrMloBean tdrmlobean);

	public List<TdrMloBean> getServiceList();

	public boolean sendMailJea(TdrMloBean tdrmlobean, String path);
}
