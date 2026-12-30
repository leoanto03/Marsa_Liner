package com.feedertech.master.vesselInsuranceValues;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface VesselInsuranceValuesService {

	List<VesselInsuranceValuesBean> getList();

	VesselInsuranceValuesBean insert(VesselInsuranceValuesBean bean);

	VesselInsuranceValuesBean getEdit(String id);

	VesselInsuranceValuesBean update(VesselInsuranceValuesBean bean);

	boolean delete(String id);

	List<SelectivityBean> getVesselDropdown();

	VesselInsuranceValuesBean getByVesselCode(String vesselCode);
}
