package com.feedertech.operations.loading.mloslotmapping;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.Mlo;

@Service
public class MloSlotMappingServiceImpl implements MloSlotMappingService {

	@Autowired
	MloSlotMappingDAO mloSlotMappingDao;

	@Override
	public List<Mlo> getMloShortNameList() {
		List<Mlo> mloShortNameList = mloSlotMappingDao.getMloShortNameList();
		return mloShortNameList;
	}

	@Override
	public List<MloSlotMapping> getMloSlotMappingList(String mloCode, String slotCode) {
		List<MloSlotMapping> mloSlotMappingList = mloSlotMappingDao.getMloSlotMappingList(mloCode, slotCode);
		return mloSlotMappingList;
	}

	@Override
	public LoadingResultBean insertMloSlotMapping(LoadingResultBean resultBean) {
		LoadingResultBean loadingresultBean = mloSlotMappingDao.insertMloSlotMapping(resultBean);
		return loadingresultBean;
	}

	@Override
	public List<String> getPortIsoCodeList(boolean isAgent, String userPort) {
		List<String> portIsoCodeList = mloSlotMappingDao.getPortIsoCodeList(isAgent, userPort);
		return portIsoCodeList;
	}

	@Override
	public List<MloSlotMapping> getMloSlotMapByPortIsoCode(String portIsoCode) {
		List<MloSlotMapping> mloSlotMappingList = mloSlotMappingDao.getMloSlotMapByPortIsoCode(portIsoCode);
		return mloSlotMappingList;
	}

	@Override
	public LoadingResultBean deleteMloSlotMapping(String portIsoCode) {
		LoadingResultBean resultBean = mloSlotMappingDao.deleteMloSlotMapping(portIsoCode);
		return resultBean;
	}

	@Override
	public List<Mlo> getSlotList() {
		List<Mlo> slotList = mloSlotMappingDao.getSlotList();
		return slotList;
	}
}
