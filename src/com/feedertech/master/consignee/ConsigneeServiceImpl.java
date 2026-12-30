package com.feedertech.master.consignee;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ConsigneeServiceImpl implements ConsigneeService {

	@Autowired
	ConsigneeDAO objConsigneeDAO;

	@Override
	public List<ConsigneeBean> getConsigneeList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return objConsigneeDAO.getConsigneeList(limit, offset);

	}

	@Override
	public boolean addconsignee(ConsigneeBean objConsigneeBean) throws Exception {
		return objConsigneeDAO.addconsignee(objConsigneeBean);
	}

	@Override
	public boolean deleteConfigee(String conId) throws Exception {
		return objConsigneeDAO.deleteConfigee(conId);
	}

	@Override
	public boolean updateConsignee(ConsigneeBean objConsigneeBean) throws Exception {
		return objConsigneeDAO.updateConsignee(objConsigneeBean);
	}

}
