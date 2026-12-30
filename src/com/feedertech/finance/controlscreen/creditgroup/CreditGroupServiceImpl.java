package com.feedertech.finance.controlscreen.creditgroup;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;
import com.feedertech.master.sector.VesselSectorResultBean;

@Service
public class CreditGroupServiceImpl implements CreditGroupService {

	@Autowired
	CreditGroupDAO creditGroupDAO;

	@Override
	public VesselSectorResultBean getCustomer() throws CustomException {
		return creditGroupDAO.getCustomer();
	}

	@Override
	public boolean saveCredit(CreditGroupBean saveBean) throws CustomException {
		// TODO Auto-generated method stub
		return creditGroupDAO.saveCredit(saveBean);
	}

	@Override
	public CreditGroupResultBean getList() {
		// TODO Auto-generated method stub
		return creditGroupDAO.getList();
	}

	@Override
	public CreditGroupBean getEditList(String id) throws Exception {
		// TODO Auto-generated method stub
		return creditGroupDAO.getEditList(id);
	}

	@Override
	public boolean updateData(CreditGroupBean updateBean) throws Exception {
		// TODO Auto-generated method stub
		return creditGroupDAO.updateData(updateBean);
	}

	@Override
	public boolean deleteData(String groupId) throws Exception {
		// TODO Auto-generated method stub
		return creditGroupDAO.deleteData(groupId);
	}

	@Override
	public boolean nameCheck(String name) throws Exception {
		// TODO Auto-generated method stub
		return creditGroupDAO.nameCheck(name);
	}

}
