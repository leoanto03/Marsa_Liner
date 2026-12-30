package com.feedertech.salesmktg.cntrtype;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface ContainerTypeDAO {

	public List<ContainerType> getContainerRequestList(int limit, int offset);

	public boolean addContainer(ContainerType objcontainerType) throws CustomException;

	public boolean updateContainer(ContainerType objcontainerType) throws CustomException;

	public boolean deleteContainer(String containerID) throws CustomException;

	public boolean checkContainer(ContainerType containerType) throws CustomException;

}
