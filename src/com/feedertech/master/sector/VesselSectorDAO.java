package com.feedertech.master.sector;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface VesselSectorDAO {

	public boolean addVesselSector(VesselSectorBean objVesselSectorDTOBean) throws Exception;

	public boolean updateVesselSector(VesselSectorBean objVesselSectorDTOBean) throws Exception;

	public List<VesselSectorBean> getVesselSectorList(int limit, int offset) throws CustomException;

	public List<SelectivityBean> getSector() throws Exception;

	public List<SelectivityBean> getVessel() throws Exception;

	public VesselSectorBean editVesselSector(VesselSectorBean objVesselSectorBean) throws CustomException;

	public boolean deleteVesselSector(String serviceId) throws CustomException;

	public VesselSectorResultBean getSlotAccount() throws Exception;

	public VesselSectorResultBean getCustomer();

	public List<SelectivityBean> getPol() throws Exception;

	public List<SelectivityBean> getCapacity(String vesselCode) throws Exception;

	public VesselSectorBean getVesselValues(String serviceId) throws Exception;

}
