package com.feedertech.master.sector;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;

@Service
public class VesselSectorServiceImpl implements VesselSectorService {

	@Autowired
	VesselSectorDAO objvesselSectorDAO;

	@Override
	public boolean addVesselSector(VesselSectorBean objVesselSectorDTOBean) throws Exception {
		return objvesselSectorDAO.addVesselSector(objVesselSectorDTOBean);
	}

	@Override
	public boolean updateVesselSector(VesselSectorBean objVesselSectorDTOBean) throws Exception {
		return objvesselSectorDAO.updateVesselSector(objVesselSectorDTOBean);
	}

	@Override
	public List<VesselSectorBean> getVesselSectorList(int limit, int offset) throws Exception {
		return objvesselSectorDAO.getVesselSectorList(limit, offset);
	}

	@Override
	public List<SelectivityBean> getSector() throws Exception {
		return objvesselSectorDAO.getSector();
	}

	@Override
	public List<SelectivityBean> getVessel() throws Exception

	{
		// TODO Auto-generated method stub
		return objvesselSectorDAO.getVessel();
	}

	@Override
	public VesselSectorBean editVesselSector(VesselSectorBean objVesselSectorBean) throws Exception {

		return objvesselSectorDAO.editVesselSector(objVesselSectorBean);
	}

	@Override
	public boolean deleteVesselSector(String serviceId) throws Exception {
		// TODO Auto-generated method stub
		return objvesselSectorDAO.deleteVesselSector(serviceId);
	}

	@Override
	public VesselSectorResultBean getSlotAccount() throws Exception {
		// TODO Auto-generated method stub
		return objvesselSectorDAO.getSlotAccount();
	}

	@Override
	public VesselSectorResultBean getCustomer() {
		return objvesselSectorDAO.getCustomer();
	}

	@Override
	public List<SelectivityBean> getPol() throws Exception {
		// TODO Auto-generated method stub
		return objvesselSectorDAO.getPol();
	}

	@Override
	public List<SelectivityBean> getCapacity(String vesselCode) throws Exception {
		// TODO Auto-generated method stub
		return objvesselSectorDAO.getCapacity(vesselCode);
	}

	@Override
	public VesselSectorBean getVesselValues(String serviceId) throws Exception {
		// TODO Auto-generated method stub
		return objvesselSectorDAO.getVesselValues(serviceId);
	}
}
