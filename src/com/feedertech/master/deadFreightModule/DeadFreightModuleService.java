package com.feedertech.master.deadFreightModule;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface DeadFreightModuleService {

	public DeadFreightModuleBean save(DeadFreightModuleBean bean);

	public List<SelectivityBean> getTermlist(String serviceCode);

	public void insertFiles(String freightID, String fileName, String filepath);

	public DeadFreightModuleBean getEdit(String id);

	public DeadFreightModuleBean update(DeadFreightModuleBean updateBean);

	public boolean delete(String id);

	public List<DeadFreightModuleBean> getList();

	public List<SelectivityBean> getPortList(String polterminal);

	public List<SelectivityBean> getPartyList();

	public List<SelectivityBean> getServiceList();

	public List<SelectivityBean> getVesselList();

	public List<SelectivityBean> getRotation(String serviceCode);

	public void uploadSigned(String code, String fileName, String filePath);

	public List<DeadFreightSignedBean> getSignedList(String code);

	public boolean deleteSigned(String signedId);

	public String generateDoc(String code, String outPath) throws Exception;



}
