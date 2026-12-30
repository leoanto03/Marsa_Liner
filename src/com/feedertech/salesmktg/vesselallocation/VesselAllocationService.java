package com.feedertech.salesmktg.vesselallocation;

import java.util.List;

public interface VesselAllocationService {

	List<VesselAllocationBean> getVesselAllocationList(int limit, int offset) throws Exception;

	public VesselAllocationResultBean getSlot() throws Exception;

	public VesselAllocationResultBean getPort(String charterTermsVoyage) throws Exception;

	public boolean insertVesselAllocation(VesselAllocationDetailBean objVesselAllocationDTO);

	public VesselAllocationDetailBean getVesselAllocationEditList(String vesselUtilCode);

	boolean updateVesselAllocation(VesselAllocationDetailBean objVesselAllocationDTO);

	boolean deleteVesselAllocation(String charterTermsVoyage) throws Exception;

	public VesselAllocationResultBean getvessel(String formCode) throws Exception;

	public VesselAllocationResultBean getvoyage(String vesselCode) throws Exception;

}
