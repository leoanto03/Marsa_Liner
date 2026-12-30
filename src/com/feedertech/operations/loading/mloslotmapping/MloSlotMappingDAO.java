package com.feedertech.operations.loading.mloslotmapping;

import java.util.List;

import com.feedertech.common.model.Mlo;

public interface MloSlotMappingDAO {

	public List<Mlo> getMloShortNameList();

	public List<MloSlotMapping> getMloSlotMappingList(String mloCode, String slotCode);

	public LoadingResultBean insertMloSlotMapping(LoadingResultBean resultBean);

	public List<String> getPortIsoCodeList(boolean isAgent, String userPort);

	public List<MloSlotMapping> getMloSlotMapByPortIsoCode(String portIsoCode);

	public LoadingResultBean deleteMloSlotMapping(String portIsoCode);

	public List<Mlo> getSlotList();
}
