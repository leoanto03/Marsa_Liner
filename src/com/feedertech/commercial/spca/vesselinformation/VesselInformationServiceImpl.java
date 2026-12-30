package com.feedertech.commercial.spca.vesselinformation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class VesselInformationServiceImpl implements VesselInformationService {

	@Autowired
	VesselInformationDAO vesselInformationDAO;

	@Override
	public List<VesselInformationDtlBean> getVesselInformationList() {
		return vesselInformationDAO.getVesselInformationList();
	}

	@Override
	public List<VesselInformationDtlBean> saveVesselInformaiton(VesselInformationBean vesselInformationBean, String userId) {
		return vesselInformationDAO.saveVesselInformaiton(vesselInformationBean, userId);
	}

	@Override
	public VesselInformationBean editVesselInformaiton(int vesselInfoId, String userId) {
		return vesselInformationDAO.editVesselInformaiton(vesselInfoId, userId);
	}

	@Override
	public List<VesselInformationDtlBean> updateVesselInformaiton(VesselInformationBean vesselInformationBean, String userId) throws CustomException {
		return vesselInformationDAO.updateVesselInformaiton(vesselInformationBean, userId);
	}
	

}
