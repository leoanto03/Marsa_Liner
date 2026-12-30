package com.feedertech.master.agency;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface PortAndAgencyService {

	public List<PortAndAgency> getPortAndAgencyList(int limit, int offset) throws Exception;

	public PortAndAgencyResultBean getdpvalues() throws CustomException;

	public boolean addPortAndAgency(PortAndAgency portAgency) throws Exception;

	public boolean updatePortAndAgency(PortAndAgency portAgency) throws Exception;

	public boolean deletePortAndAgency(int slNo) throws Exception;

	PortAndAgency editPortAndAgency(int slNo) throws Exception;

}
