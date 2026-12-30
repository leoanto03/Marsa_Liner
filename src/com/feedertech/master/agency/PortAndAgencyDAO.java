package com.feedertech.master.agency;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface PortAndAgencyDAO {

	public List<PortAndAgency> getPortAndAgencyList(int limit, int offset) throws Exception;

	public PortAndAgencyResultBean getdpvalues() throws CustomException;

	public boolean addPortAndAgency(PortAndAgency portAgency) throws CustomException;

	public long getSlNo();

	public boolean deletePortAndAgency(int slNo) throws CustomException;

	public PortAndAgency editPortAndAgency(int slNo) throws CustomException;

	boolean updatePortAndAgency(PortAndAgency portAgency) throws CustomException;

}
