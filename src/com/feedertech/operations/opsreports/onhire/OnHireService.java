package com.feedertech.operations.opsreports.onhire;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface OnHireService {

	public List<SelectivityBean> getVesselList() throws Exception;

	public List<SelectivityBean> getVoyageList(String vesslCode) throws Exception;

	public List<SelectivityBean> getVoyageSectorList(String vesslCode) throws Exception;

	public List<SelectivityBean> getportOfCallList(String voyageId) throws Exception;

	public boolean deleteOnHire(String hireId) throws Exception;

	public boolean saveOnHire(String locationId, String userId, OnHireBean onHireBean) throws Exception;

	public boolean updateOnHire(String locationId, String userId, OnHireBean onHireBean) throws Exception;

	public List<OnHireBean> onHireList(String locationId, String userId) throws Exception;

	public OnHireBean viewDetailOnHireBean(String offHireId) throws Exception;
	
	public OnHireResultBean checkVoyage(OnHireBean onHireBean) throws Exception;

	public List<SelectivityBean> getOtherPlanVoyagePort();

}
