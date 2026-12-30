package com.feedertech.commercial.vesselcharteringdetail;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class VesselcharteringdetailServiceImpl implements VesselcharteringdetailService {

	private static final String VesselcharteringdetailBean = null;
	@Autowired
	VesselcharteringdetailDAO vesselcharteringdah;
	@Override
	public VesselcharteringdetailBean add(VesselcharteringdetailBean detailtab) {  
		
		return vesselcharteringdah.add(detailtab);
	}   
	
	@Override
	public VesselcharteringdetailBean getTenderList() {
		// TODO Auto-generated method stub
		return vesselcharteringdah.getTenderList();
	}

	@Override
	public VesselcharteringdetailBean edit(String charterid) {
		// TODO Auto-generated method stub
		return vesselcharteringdah.edit(charterid);
	}

	@Override
	public VesselcharteringdetailBean update(VesselcharteringdetailBean detailtab) {
		// TODO Auto-generated method stub
		return vesselcharteringdah.update(detailtab);
	}

	@Override
	public boolean delete(String vesselCode) {
		// TODO Auto-generated method stub   
		
		return vesselcharteringdah.delete(vesselCode);
	}

}
