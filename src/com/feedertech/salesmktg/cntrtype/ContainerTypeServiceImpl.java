package com.feedertech.salesmktg.cntrtype;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class ContainerTypeServiceImpl implements ContainerTypeService {

	@Autowired
	ContainerTypeDAO containerTypedao;

	@Override
	public List<ContainerType> getContainerRequestList(int limit, int offset) {

		return containerTypedao.getContainerRequestList(limit, offset);
	}

	@Override
	public boolean addContainer(ContainerType objcontainerType) throws CustomException {

		return containerTypedao.addContainer(objcontainerType);
	}

	@Override
	public boolean updateContainer(ContainerType objcontainerType) throws CustomException {
		return containerTypedao.updateContainer(objcontainerType);
	}

	@Override
	public boolean deleteContainer(String containerID) throws CustomException {
		return containerTypedao.deleteContainer(containerID);
	}

	@Override
	public boolean checkContainer(ContainerType containerType) throws CustomException {

		return containerTypedao.checkContainer(containerType);
	}

}
