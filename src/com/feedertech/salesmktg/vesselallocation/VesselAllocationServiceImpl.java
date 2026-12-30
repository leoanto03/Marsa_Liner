package com.feedertech.salesmktg.vesselallocation;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.master.user.UserDetail;

@Service
public class VesselAllocationServiceImpl implements VesselAllocationService {

	@Autowired
	VesselAllocationDAO objvesselAllocationDAO;

	@Override
	public List<VesselAllocationBean> getVesselAllocationList(int limit, int offset) throws Exception {
		return objvesselAllocationDAO.getVesselAllocationList(limit, offset);
	}

	@Override
	public VesselAllocationResultBean getSlot() throws Exception {
		return objvesselAllocationDAO.getSlot();
	}

	@Override
	public VesselAllocationResultBean getPort(String charterTermsVoyage) throws Exception {
		return objvesselAllocationDAO.getPort(charterTermsVoyage);
	}

	@Override
	public boolean insertVesselAllocation(VesselAllocationDetailBean objVesselAllocationDTO) {
		return objvesselAllocationDAO.insertVesselAllocation(objVesselAllocationDTO);
	}

	@Override
	public VesselAllocationDetailBean getVesselAllocationEditList(String vesselUtilCode) {
		return objvesselAllocationDAO.getVesselAllocationEditList(vesselUtilCode);
	}

	@Override
	public boolean updateVesselAllocation(VesselAllocationDetailBean objVesselAllocationDTO) {
		return objvesselAllocationDAO.updateVesselAllocation(objVesselAllocationDTO);
	}

	@Override
	public boolean deleteVesselAllocation(String charterTermsVoyage) throws Exception {
		return objvesselAllocationDAO.deleteVesselAllocation(charterTermsVoyage);
	}

	@Override
	public VesselAllocationResultBean getvessel(String formCode) throws Exception {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		return objvesselAllocationDAO.getvessel(formCode, userDetails.getUserId());
	}

	@Override
	public VesselAllocationResultBean getvoyage(String vesselCode) throws Exception {
		return objvesselAllocationDAO.getvoyage(vesselCode);
	}

}
