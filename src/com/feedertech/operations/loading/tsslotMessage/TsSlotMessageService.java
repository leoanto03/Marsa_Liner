package com.feedertech.operations.loading.tsslotMessage;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.model.SelectivityBean;

public interface TsSlotMessageService {

	String uploadFile(MultipartFile file);

	public List<SelectivityBean> getmloList() throws Exception;

	public List<SelectivityBean> getVesselList() throws Exception;

	public List<SelectivityBean> getVoyageList(String vesselCode) throws Exception;

	public List<SelectivityBean> getPolList(String voyageId, boolean isAgent, String portList) throws Exception;

	public List<SelectivityBean> getpodList(String voyageId, boolean isAgent, String portList) throws Exception;

	List<TsSlotMessageDtl> getFilteredSlotMessageList(TsSlotMessageDtlBean slotMessageBean);

	String bulkDeleteSlotMessage(String userId, List<TsSlotMessageDtl> lSlotMessageBean);

	List<TsSlotMessageDtl> getExportExcelList(TsSlotMessageDtlBean slotMessageBean);

	String uploadNewFormatFile(MultipartFile file);

}
