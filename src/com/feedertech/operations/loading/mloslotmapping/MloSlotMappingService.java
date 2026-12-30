package com.feedertech.operations.loading.mloslotmapping;

import java.util.List;

import com.feedertech.common.model.Mlo;

public interface MloSlotMappingService {

	public List<Mlo> getMloShortNameList();

	public List<MloSlotMapping> getMloSlotMappingList(String mloCode, String slotCode);

	public LoadingResultBean insertMloSlotMapping(LoadingResultBean resultBean);

	public List<String> getPortIsoCodeList(boolean isAgent, String userPort);

	public List<MloSlotMapping> getMloSlotMapByPortIsoCode(String PortIsoCode);

	public LoadingResultBean deleteMloSlotMapping(String PortIsoCode);

	public List<Mlo> getSlotList();
}
