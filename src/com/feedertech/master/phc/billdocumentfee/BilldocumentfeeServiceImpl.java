package com.feedertech.master.phc.billdocumentfee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BilldocumentfeeServiceImpl implements BilldocumentfeeService {

	@Autowired
	BilldocumentfeeDAO objBilldocumentfeeDAO;

	@Override
	public List<BilldocumentfeeBean> getBillList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return objBilldocumentfeeDAO.getBillList(limit, offset);

	}

	@Override
	public boolean addBilldoc(BilldocumentfeeBean objBilldocumentfeeBean) throws Exception {
		return objBilldocumentfeeDAO.addBilldoc(objBilldocumentfeeBean);
	}

	@Override
	public BilldocumentfeeResultBean getLocationName() throws Exception {
		return objBilldocumentfeeDAO.getLocationName();
	}

	@Override
	public BilldocumentfeeResultBean getMLO() {
		return objBilldocumentfeeDAO.getMLO();
	}

	@Override
	public boolean deletebill(String feeId) throws Exception {
		return objBilldocumentfeeDAO.deletebill(feeId);

	}

	@Override
	public BilldocumentfeeBean getbillValues(String feeId) throws Exception {
		return objBilldocumentfeeDAO.getbillValues(feeId);
	}

	@Override
	public boolean updatebill(BilldocumentfeeBean objBilldocumentfeeBean) throws Exception {
		return objBilldocumentfeeDAO.updatebill(objBilldocumentfeeBean);
	}

}
