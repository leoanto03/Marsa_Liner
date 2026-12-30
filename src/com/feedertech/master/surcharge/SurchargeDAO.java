package com.feedertech.master.surcharge;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface SurchargeDAO {

	public List<SurchargeBean> getSurchargeMasterList(int limit, int offset) throws CustomException;

	public boolean addSuchargeMaster(SurchargeBean objSurchargeBean) throws CustomException;

	public List<SelectivityBean> getAccountHead() throws CustomException;

	public SurchargeBean editSurchargeMaster(String surchargeCode) throws CustomException;

	public boolean updateSurchargeMaster(SurchargeBean objSurchargeBean) throws CustomException;

	public boolean deleteSurchargeMaster(String surchargeCode) throws CustomException;

}
