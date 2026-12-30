package com.feedertech.operations.voyage.actualVoyage;

import java.util.List;

public interface ActualVoyageService {

	public List<ActualVoyageHdrBean> getActualVoyageList(String voyageId) throws Exception;

	public List<ActualVoyageHdrBean> getActualVoyageList(ActualVoyageHdrBean actualVoyageHdrBean) throws Exception;

	public List<ActualVoyageHdrBean> getVoyageList() throws Exception;

	public List<ActualVoyageHdrBean> getActualVoyageHdrList(String voyageId) throws Exception;

	public List<ActualVoyageDtlBean> getActualVoyageDtlList(String voyageId) throws Exception;

	public ActualVoyageHdrBean getCompletionDate(String voyageId) throws Exception;

	public boolean closeVoyage(ActualVoyageHdrBean actualVoyageHdrBean) throws Exception;

	public ActualVoyageResultBean checkTdrClose(ActualVoyageHdrBean actualVoyageHdrBean);
	
	public void excellexport(ActualVoyageResultBean objWholeData, String filepath);
	
	public String getAverageSpeed(ActualVoyageHdrBean voyageBean);

	public ActualVoyageHdrBean checkVoyage(String voyageId);

public List<ActualVoyageHdrBean> getActualVoyageListfordash(String voyageId) throws Exception;
	
	public List<ActualVoyageHdrBean> getActualVoyagecopyList() throws Exception;
	
	public ActualVoyageResultBean save(ActualVoyageHdrBean save) throws Exception;
	public List<ActualVoyageHdrBean> getActualVoyageDashBoard() throws Exception;
	public String getvesselFromVoyage(String voyageId);

	public String getvesselstatusVoyage(String voyageId);
	
	public List<ActualVoyageHdrBean> getActualVoyageDashBoardparamWpr(String year,String week,String type,String voyage) throws Exception;
	
	public List<ActualVoyageHdrBean> getActualVoyageDashBoardparam(String year,String week,String type) throws Exception;

	public ActualVoyageResultBean saveFeedback(FeedbackActualVoyageBean feedbackData);

	public ActualVoyageHdrBean getbookingList(String voyageId);

	public ActualVoyageResultBean getPlanninglist();
	
	public ActualVoyageHdrBean getQuantity(String voyageId);

	public FeedbackActualVoyageBean getEditList(String voyageId);

	public FeedbackActualVoyageBean getvoyagecount(String voyageId);
	
	public ActualVoyageResultBean saveDtl(ActualVoyageDtlBean feedbackData) throws Exception;
	
	public List<ActualVoyageDtlBean> getActualVoyageDtlList1(String voyageId) throws Exception;

	public List<ActualVoyageDtlBean> getopsremarks(ActualVoyageHdrBean actualVoyageHdrBean , String voyageId );
	
	public List<ActualVoyageHdrBean> getactualWindow(ActualVoyageHdrBean actualVoyageHdrBean , String voyageId );

	ActualVoyageResultBean saveMultiple(List<ActualVoyageHdrBean> saveList) throws Exception;

	public ActualVoyageResultBean checkLoadingsAvailable(String voyage, String voyFlag);

	public ActualVoyageResultBean saveUnlockRemPendingWPR(ActualVoyageHdrBean objBean);

	public ActualVoyageResultBean getWPRApprovedVoyage();

	public List<VoyagePortStatusBean> getVoyagePortProgress(String voyageId);

	public List<VoyageProgressRollupBean> getVoyageProgressRollup(List<String> voyageIds);

}
