package com.feedertech.operations.loading.slotMessage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.model.SlotMessageDTO;
import com.feedertech.common.model.SlotMessageResultBean;

public interface SlotMessageDAO {

	public List<SlotMessageDTO> getSlotMessageList(int limit, int offset) throws Exception;

	public List<SelectivityBean> getServiceList() throws Exception;

	public List<SelectivityBean> getmloList() throws Exception;

	public List<SelectivityBean> getVesselList() throws Exception;

	public List<SelectivityBean> getVoyageList(String vesselCode) throws Exception;

	public List<SelectivityBean> getPolList(String voyageId, boolean isAgent, String portList) throws Exception;

	public List<SelectivityBean> getpodList(String voyageId, boolean isAgent, String portList) throws Exception;

	public List<SlotMessageDTO> getFilteredSlotMessageList(SlotMessageBean slotMessageBean);

	public boolean deleteSlotMessageRow(String slotMessageDtlId) throws Exception;

	public List<ReportHeaderBean> getSlotHeader() throws Exception;

	public SlotMessageResultBean  uploadFile(ArrayList<SlotMessageFileUploadBean> slotList, SlotMessageFileUploadBean objFileUploadBean) throws Exception;

	public List<SlotMessageDTO> getSlotMessageReport(SlotMessageBean slotMessageList) throws Exception;

	public String bulkDeleteSlotMessage(String userId, List<SlotMessageDTO> lSlotMessageBean) throws Exception;

	public List<SlotMessageBean> getMloPortSlotList() throws Exception;

	int checkPort(String portCode) throws Exception;

	int checkVessel(String vesselCode) throws Exception;

	int checkVoyage(String voyageCode) throws Exception;
	
	int checkVoyageVessel(String vessel,String voyageCode) throws Exception;

	int checkSlot(String slotCode) throws Exception;

	List<SlotMessageDTO> getNotMappedCustomerSlotList(SlotMessageBean slotMessageBean);

	public String updateCustomerSlotMessage(String userId, List<SlotMessageDTO> lSlotMessageBean);
	
	public String updateSlotMessage( List<SlotMessageFileUploadBean> SlotMessageFileUploadBean);

	public int checkSubSlot(String slotCode) throws Exception;

	int checkPortSeq(String portCode, int portSeq, String voyage) throws Exception;

	List<String> getContainerNoList(String voyage, String pol, int polSeq) throws Exception;

	public List getPort(String voyage) throws Exception;
	public List<String> getTransContainerNoList(String voyage,String pol,String pod,String mlo) throws Exception ;

}
