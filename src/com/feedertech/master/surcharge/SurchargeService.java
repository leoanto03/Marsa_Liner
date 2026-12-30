package com.feedertech.master.surcharge;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface SurchargeService {

	public List<SurchargeBean> getSurchargeMasterList(int limit, int offset) throws Exception;

	public boolean addSuchargeMaster(SurchargeBean objSurchargeBean) throws Exception;

	public List<SelectivityBean> getAccountHead() throws Exception;

	public SurchargeBean editSurchargeMaster(String surchargeCode) throws Exception;

	public boolean updateSurchargeMaster(SurchargeBean objSurchargeBean) throws Exception;

	public boolean deleteSurchargeMaster(String surchargeCode) throws Exception;

}
