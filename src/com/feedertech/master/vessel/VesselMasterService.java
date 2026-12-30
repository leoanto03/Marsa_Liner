package com.feedertech.master.vessel;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface VesselMasterService {

	public boolean addVesselMaster(VesselMasterBean objVesselSectorBean, String userId) throws Exception;

	public List<VesselMasterBean> getVesselMasterList(int limit, int offset, String formCode) throws Exception;

	public List<SelectivityBean> getOwner() throws Exception;

	public VesselMasterBean editVesselMaster(String vesselCode) throws Exception;

	public VesselMasterBean editVesselMasterDraft(String vesAppId) throws Exception;

	public VesselMasterResultBean updateVesselMaster(VesselMasterBean objVesselMasterBean, String userId) throws Exception;

	public VesselMasterResultBean deleteVesselMaster(String vesselCode, int vesAppId) throws Exception;

	public List getVessel() throws Exception;

	public void excellexport(VesselMasterResultBean objWholeData, String filepath, String fileNme);

	public List<VesselMasterBean> getVesselMasterExcelList(int limit, int offset, String formCode) throws CustomException;
	
	public VesselMasterResultBean checkCodeName(VesselMasterBean objVesselSectorBean) throws Exception;
	
	public VesselMasterResultBean checkTypeofOperation(VesselMasterBean objVesselSectorBean) throws Exception;

	public List<SelectivityBean> getTypeList(String vesselCode) throws Exception;
	
	public List<VesselMasterBean> getVesseldeplist() throws Exception;

	public VesselMasterResultBean getTypeHistory(String vesselCode);
	
}
