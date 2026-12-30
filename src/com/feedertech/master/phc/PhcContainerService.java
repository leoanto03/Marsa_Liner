package com.feedertech.master.phc;

import java.util.List;

public interface PhcContainerService {
	public List<ContainerBean> getContainerList(int limit, int offset) throws Exception;

	public boolean addContainer(ContainerBean objContainerBean) throws Exception;

	public boolean deleteContainer(String contId) throws Exception;

	public boolean updateContainer(ContainerBean objContainerBean) throws Exception;

}
