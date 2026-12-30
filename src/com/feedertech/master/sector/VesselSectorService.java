package com.feedertech.master.sector;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface VesselSectorService {

	List<VesselSectorBean> getVesselSectorList(int limit, int offset) throws Exception;

	public List<SelectivityBean> getSector() throws Exception;

	public List<SelectivityBean> getVessel() throws Exception;

	public boolean addVesselSector(VesselSectorBean objVesselSectorDTOBean) throws Exception;

	public boolean updateVesselSector(VesselSectorBean objVesselSectorDTOBean) throws Exception;

	VesselSectorBean editVesselSector(VesselSectorBean objVesselSectorBean) throws Exception;

	boolean deleteVesselSector(String serviceId) throws Exception;

	public VesselSectorResultBean getSlotAccount() throws Exception;

	public VesselSectorResultBean getCustomer();

	List<SelectivityBean> getPol() throws Exception;

	List<SelectivityBean> getCapacity(String vesselCode) throws Exception;

	public VesselSectorBean getVesselValues(String serviceId) throws Exception;

}
