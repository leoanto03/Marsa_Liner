package com.feedertech.master.agency;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class PortAndAgencyServiceImpl implements PortAndAgencyService {

	@Autowired
	PortAndAgencyDAO portAgencyDAO;

	@Override
	public List<PortAndAgency> getPortAndAgencyList(int limit, int offset) throws Exception {
		return portAgencyDAO.getPortAndAgencyList(limit, offset);
	}

	@Override
	public PortAndAgencyResultBean getdpvalues() throws CustomException {
		// TODO Auto-generated method stub
		return portAgencyDAO.getdpvalues();
	}

	@Override
	public boolean addPortAndAgency(PortAndAgency portAgency) throws Exception {
		return portAgencyDAO.addPortAndAgency(portAgency);
	}

	@Override
	public boolean deletePortAndAgency(int slNo) throws Exception {
		return portAgencyDAO.deletePortAndAgency(slNo);
	}

	@Override
	public PortAndAgency editPortAndAgency(int slNo) throws Exception {

		return portAgencyDAO.editPortAndAgency(slNo);
	}

	@Override
	public boolean updatePortAndAgency(PortAndAgency portAgency) throws Exception {
		// TODO Auto-generated method stub
		return portAgencyDAO.updatePortAndAgency(portAgency);
	}

}
