package com.feedertech.commercial.spca.vesselinformation;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class VesselInformationResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;
	private List<VesselInformationDtlBean> vesselInformationDtlBean;

	public List<VesselInformationDtlBean> getVesselInformationDtlBean() {
		return vesselInformationDtlBean;
	}

	public void setVesselInformationDtlBean(List<VesselInformationDtlBean> vesselInformationDtlBean) {
		this.vesselInformationDtlBean = vesselInformationDtlBean;
	}

	
}
