package com.feedertech.master.surcharge;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;

@Service
public class SurchargeServiceImpl implements SurchargeService {

	@Autowired
	SurchargeDAO objSurchargeDAO;

	@Override
	public List<SurchargeBean> getSurchargeMasterList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return objSurchargeDAO.getSurchargeMasterList(limit, offset);
	}

	@Override
	public boolean addSuchargeMaster(SurchargeBean objSurchargeBean) throws Exception {
		// TODO Auto-generated method stub
		return objSurchargeDAO.addSuchargeMaster(objSurchargeBean);
	}

	@Override
	public List<SelectivityBean> getAccountHead() throws Exception {
		// TODO Auto-generated method stub
		return objSurchargeDAO.getAccountHead();
	}

	@Override
	public SurchargeBean editSurchargeMaster(String surchargeCode) throws Exception {
		// TODO Auto-generated method stub
		return objSurchargeDAO.editSurchargeMaster(surchargeCode);
	}

	@Override
	public boolean updateSurchargeMaster(SurchargeBean objSurchargeBean) throws Exception {
		// TODO Auto-generated method stub
		return objSurchargeDAO.updateSurchargeMaster(objSurchargeBean);
	}

	@Override
	public boolean deleteSurchargeMaster(String surchargeCode) throws Exception {
		// TODO Auto-generated method stub
		return objSurchargeDAO.deleteSurchargeMaster(surchargeCode);
	}

}
