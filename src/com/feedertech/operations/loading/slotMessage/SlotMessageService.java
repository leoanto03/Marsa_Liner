package com.feedertech.operations.loading.slotMessage;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.model.SlotMessageDTO;
import com.feedertech.common.model.SlotMessageResultBean;
import com.feedertech.common.util.CustomException;

public interface SlotMessageService {

	public List<SlotMessageDTO> getSlotMessageList(int limit, int offset) throws Exception;

	public List<SelectivityBean> getServiceList() throws Exception;

	public List<SelectivityBean> getmloList() throws Exception;

	public List<SelectivityBean> getVesselList() throws Exception;

	public List<SelectivityBean> getVoyageList(String vesselCode) throws Exception;

	public List<SelectivityBean> getPolList(String voyageId, boolean isAgent, String portList) throws Exception;

	public List<SelectivityBean> getpodList(String voyageId, boolean isAgent, String portList) throws Exception;

	public List<SlotMessageDTO> getFilteredSlotMessageList(SlotMessageBean slotMessageList);

	public void excelExport(String path);

	public boolean deleteSlotMessageRow(String slotMessageDtlId) throws Exception;

	public List<ReportHeaderBean> getSlotHeader() throws Exception;

	SlotMessageResultBean  uploadFile(MultipartFile file) throws CustomException, IOException, Exception;

	public List<SlotMessageDTO> getSlotMessageReport(SlotMessageBean slotMessageList) throws Exception;

	public String bulkDeleteSlotMessage(String userId, List<SlotMessageDTO> lSlotMessageBean) throws Exception;

	List<SlotMessageDTO> getNotMappedCustomerSlotList(SlotMessageBean slotMessageBean);

	public String updateCustomerSlotMessage(String userId, List<SlotMessageDTO> lSlotMessageBean);
	
	public String updateSlotMessage( List<SlotMessageFileUploadBean> SlotMessageFileUploadBean);
	

}
