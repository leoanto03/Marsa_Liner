package com.feedertech.commercial.spca.vesselinformation;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface VesselInformationService {
	public List<VesselInformationDtlBean> getVesselInformationList();

	public List<VesselInformationDtlBean> saveVesselInformaiton(VesselInformationBean vesselInformationBean, String userId);

	public VesselInformationBean editVesselInformaiton(int vesselInfoId, String userId);

	public List<VesselInformationDtlBean> updateVesselInformaiton(VesselInformationBean vesselInformationBean, String userId) throws CustomException;
	
}
