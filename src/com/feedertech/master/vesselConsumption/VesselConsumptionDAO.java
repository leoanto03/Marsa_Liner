package com.feedertech.master.vesselConsumption;

import java.util.List;

public interface VesselConsumptionDAO {

	VesselConsumptionBean add(VesselConsumptionBean databank);

	List<VesselConsumptionBean> add(int limit, int offset);

	VesselConsumptionBean getEdit(String vesselcode);

	VesselConsumptionBean update(VesselConsumptionBean databank);

	boolean delete(String vesselCode);




}
