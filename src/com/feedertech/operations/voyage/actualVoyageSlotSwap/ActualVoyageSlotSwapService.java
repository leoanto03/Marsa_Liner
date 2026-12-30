package com.feedertech.operations.voyage.actualVoyageSlotSwap;

import java.util.List;

public interface ActualVoyageSlotSwapService {

	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageList(String voyageId) throws Exception;
	
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListDF(String voyageId) throws Exception;
	
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListDFP(String voyageId) throws Exception;
	
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListJV(String voyageId) throws Exception;


	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageList(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception;
	
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListDF(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception;
	
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListDFP(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception;
	
	
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListJV(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception;

	public List<ActualVoyageSlotSwapHdrBean> getVoyageList() throws Exception;
	
	public List<ActualVoyageSlotSwapHdrBean> getVoyageListDF() throws Exception;
	
	public List<ActualVoyageSlotSwapHdrBean> getVoyageListDFP() throws Exception;
	
	public List<ActualVoyageSlotSwapHdrBean> getVoyageListJV() throws Exception;
	
	public ActualVoyageSlotSwapHdrBean getQuantity(String voyageId);


	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageHdrList(String voyageId) throws Exception;

	public List<ActualVoyageSlotSwapDtlBean> getActualVoyageDtlList(ActualVoyageSlotSwapHdrBean voyageBean) throws Exception;

	public ActualVoyageSlotSwapHdrBean getCompletionDate(String voyageId) throws Exception;
	
	public ActualVoyageSlotSwapHdrBean getCompletionDateDF(String voyageId) throws Exception;
	
	public ActualVoyageSlotSwapHdrBean getCompletionDateDFP(String voyageId) throws Exception;
	
	public ActualVoyageSlotSwapHdrBean getCompletionDateJV(String voyageId) throws Exception;


	public boolean closeVoyage(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception;
	
	public boolean closeVoyageDF(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception;
	
	public boolean closeVoyageDFP(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception;
	
	public boolean closeVoyageJV(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception;


	public void excellexport(ActualVoyageSlotSwapResultBean objWholeData, String filepath);
	
	public void excellexportDFP(ActualVoyageSlotSwapResultBean objWholeData, String filepath);
	
	public String getAverageSpeed(ActualVoyageSlotSwapHdrBean voyageBean);

	public ActualVoyageSlotSwapHdrBean checkVoyage(String voyageId);

public List<ActualVoyageSlotSwapHdrBean> getActualVoyageListfordash(String voyageId) throws Exception;
	
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyagecopyList() throws Exception;
	
	public ActualVoyageSlotSwapResultBean save(ActualVoyageSlotSwapHdrBean save) throws Exception;
	public List<ActualVoyageSlotSwapHdrBean> getActualVoyageDashBoard() throws Exception;
	public String getvesselFromVoyage(String voyageId);

	public String getvesselstatusVoyage(String voyageId);
	
	public List<ActualVoyageSlotSwapHdrBean> getPortList(ActualVoyageSlotSwapHdrBean VoyageBean) throws Exception;
	
	public String getStartCompDate(String voyageId);

	public ActualVoyageSlotSwapResultBean checkVoyageNextPrtSelected(ActualVoyageSlotSwapHdrBean actualVoyageHdrBean) throws Exception;
	
}
