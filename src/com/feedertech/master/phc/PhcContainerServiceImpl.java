package com.feedertech.master.phc;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PhcContainerServiceImpl implements PhcContainerService {

	@Autowired
	ContainerDAO containerdao;

	@Override
	public List<ContainerBean> getContainerList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub

		return containerdao.getContainerList(limit, offset);
	}

	@Override
	public boolean addContainer(ContainerBean objContainerBean) throws Exception {
		// TODO Auto-generated method stub
		return containerdao.addContainer(objContainerBean);
	}

	@Override
	public boolean deleteContainer(String contId) throws Exception {
		// TODO Auto-generated method stub
		return containerdao.deleteContainer(contId);
	}

	@Override
	public boolean updateContainer(ContainerBean objContainerBean) throws Exception {
		// TODO Auto-generated method stub
		return containerdao.updateContainer(objContainerBean);
	}

}
