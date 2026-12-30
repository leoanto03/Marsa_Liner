package com.feedertech.finance.invoice.deadfreight;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class DeadFreightServiceImpl implements DeadFreightService {

	@Autowired
	DeadFreightDAO objDeadFreightDAO;

	@Override
	public List<DeadFreightBean> getCustomerList() throws CustomException {
		// TODO Auto-generated method stub
		return objDeadFreightDAO.getCustomerList();
	}

	@Override
	public List<DeadFreightBean> getVesselList() throws CustomException {
		// TODO Auto-generated method stub
		return objDeadFreightDAO.getVesselList();
	}

	@Override
	public List<DeadFreightBean> getVoyageList(String vesselName) throws CustomException {
		// TODO Auto-generated method stub
		return objDeadFreightDAO.getVoyageList(vesselName);
	}

	@Override
	public List<DeadFreightBean> getSlotList() throws CustomException {
		// TODO Auto-generated method stub
		return objDeadFreightDAO.getSlotList();
	}

}
