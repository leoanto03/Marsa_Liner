package com.feedertech.commercial.vesselcharteringdetail;

public interface VesselcharteringdetailService {

	VesselcharteringdetailBean add(VesselcharteringdetailBean detailtab);

	VesselcharteringdetailBean getTenderList();

	VesselcharteringdetailBean edit(String charterid);

	VesselcharteringdetailBean update(VesselcharteringdetailBean detailtab);

	boolean delete(String vesselCode);



}
