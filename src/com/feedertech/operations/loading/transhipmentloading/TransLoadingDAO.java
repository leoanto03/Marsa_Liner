package com.feedertech.operations.loading.transhipmentloading;

import java.util.List;

public interface TransLoadingDAO {

	public TransLoadingResultBean getpopUpData();

	TransLoadingResultBean getvoyage(String vesselId, String pol, String pod);

	TransLoadingResultBean getPodSeq(String voyageId, String pod);

	TransLoadingResultBean getPolSeq(String voyageId, String pol);

	TransLoadingResultBean assignVoyage(TransLoadingResultBean objWholeData, List changedList);

	TransLoadingResultBean getvessel(String pol, String pod);

	public List<TransLoadingBean> getPopUpValues();

	public TransLoadingResultBean getSplitingData(String pol, String pod, String fpod, String exvoyage);

	public TransLoadingResultBean insertBookingEntry(TransLoadingResultBean objWholeData) throws Exception;

	public List<TransLoadingBean> getSlotMsgData(String loading);

	public boolean insertSlotMsg(List<TransLoadingBean> list);

	public String insertRequestAllocation(TransLoadingResultBean objWholeData);

	public TransLoadingResultBean getExVoyage();

	public List<TransLoadingBean> getRequestSlotMsgData(String bookingdtlId);

	public boolean insertReqSlotMsg(List<TransLoadingBean> list);

	public TransLoadingResultBean getRequestData(String pol, String pod, String exvoyage);

	public String insertRequest(TransLoadingResultBean objWholeData);

	public String reAssignRequest(TransLoadingResultBean objWholeData);

	public TransLoadingResultBean getDataExists(String pol, String pod);

	public TransLoadingResultBean getSameIsoCodePort(String Port);

	public String updateTrashipmentBooking(TransLoadingResultBean objWholeData);

	public TransLoadingResultBean getEtaEtdSeq(String voyageId, String pol, String polSequence);

	public TransLoadingResultBean getminvessel(TransLoadingResultBean objWholeData);
	
	public List<TransLoadingBean> getHoldContainerData(String bookingdtlId) ;
	public boolean holdContainer(List<TransLoadingBean> list) ;
}
