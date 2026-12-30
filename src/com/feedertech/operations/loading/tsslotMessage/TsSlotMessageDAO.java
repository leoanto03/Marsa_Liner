package com.feedertech.operations.loading.tsslotMessage;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface TsSlotMessageDAO {
	public String TSuploadFile(TsSlotMessageBean slotList, ArrayList detailList, String userId);

	public List<SelectivityBean> getmloList() throws Exception;

	public List<SelectivityBean> getVesselList() throws Exception;

	public List<SelectivityBean> getVoyageList(String vesselCode) throws Exception;

	public List<SelectivityBean> getPolList(String voyageId, boolean isAgent, String portList) throws Exception;

	public List<SelectivityBean> getpodList(String voyageId, boolean isAgent, String portList) throws Exception;

	List<TsSlotMessageDtl> getFilteredSlotMessageList(TsSlotMessageDtlBean slotMessageBean);

	public String bulkDeleteSlotMessage(String userId, List<TsSlotMessageDtl> lSlotMessageBean);

	List<TsSlotMessageDtl> getExportExcelList(TsSlotMessageDtlBean slotMessageBean);

	int checkVoyage(String voyageCode) throws Exception;

	int checkPort(String portCode) throws Exception;

	int checkVessel(String vesselCode) throws Exception;

	String getVesselCode(String vessel) throws Exception;
	
	public String checkPortIsoCode(String portCode) throws Exception;

	public int checkCustomer(String customerCode) throws Exception;
	
	public int checkPortIso(String portCode,String portIsoCode) throws Exception;
}
