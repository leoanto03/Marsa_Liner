package com.feedertech.master.vesselConsumption;

import java.util.List;

public interface VesselConsumptionService {

	VesselConsumptionBean add(VesselConsumptionBean databank);

	List<VesselConsumptionBean> getList(int limit, int offset);

	VesselConsumptionBean getEdit(String vesselcode);

	VesselConsumptionBean update(VesselConsumptionBean databank);

	boolean delete(String vesselCode);





}
