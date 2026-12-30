package com.feedertech.master.vesselConsumption;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VesselConsumptionServiceImpl implements VesselConsumptionService{
	
	@Autowired
	VesselConsumptionDAO vesselConsumptionDAO;

	@Override
	public VesselConsumptionBean add(VesselConsumptionBean databank) {
		return vesselConsumptionDAO.add(databank);
		
	}

	@Override
	public List<VesselConsumptionBean> getList(int limit, int offset) {
		return vesselConsumptionDAO.add(limit,offset);
	}

	@Override
	public VesselConsumptionBean getEdit(String vesselcode) {
		return vesselConsumptionDAO.getEdit(vesselcode);
	}

	@Override
	public VesselConsumptionBean update(VesselConsumptionBean databank) {
		return vesselConsumptionDAO.update(databank);
	}

	@Override
	public boolean delete(String vesselCode) {
		// TODO Auto-generated method stub
		return vesselConsumptionDAO.delete(vesselCode);
	}



}
