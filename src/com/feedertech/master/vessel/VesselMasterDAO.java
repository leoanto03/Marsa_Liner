package com.feedertech.master.vessel;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface VesselMasterDAO {

	public boolean addVesselMaster(VesselMasterBean objVesselMasterBean, String userId) throws CustomException;

	public List<VesselMasterBean> getVesselMasterList(int limit, int offset, String formCode, String userId) throws CustomException;

	public List<SelectivityBean> getOwner() throws Exception;

	public VesselMasterBean editVesselMaster(String vesselCode) throws CustomException;

	public VesselMasterBean editVesselMasterDraft(String vesAppId) throws CustomException;

	public VesselMasterResultBean updateVesselMaster(VesselMasterBean objVesselMasterBean, String userId) throws CustomException;

	public VesselMasterResultBean deleteVesselMaster(String vesselCode, int vesAppId) throws CustomException;

	public List getVessel() throws CustomException;

	List<VesselMasterBean> getVesselMasterListExcel(int limit, int offset, String formCode, String userId);
	
	public VesselMasterResultBean checkCodeName(VesselMasterBean objVesselMasterBean) throws CustomException;
	
	public VesselMasterResultBean checkTypeofOperation(VesselMasterBean objVesselMasterBean) throws CustomException;
	
	public List<SelectivityBean> getTypeList(String vesselCode) throws Exception;
	
	public List<VesselMasterBean> getVesseldeplist() throws Exception;

	public VesselMasterResultBean getTypeHistory(String vesselCode);
}
