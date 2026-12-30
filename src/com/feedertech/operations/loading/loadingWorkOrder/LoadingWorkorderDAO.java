package com.feedertech.operations.loading.loadingWorkOrder;

import java.util.List;

public interface LoadingWorkorderDAO {
		
	List<LoadingWorkorderBean> getInbound();

	List<LoadingWorkorderBean> search(LoadingWorkorderBean ObjPhcWorkorderBean);

	public LoadingWorkorderBean update(LoadingWorkorderBean ObjPhcWorkorderBean) throws Exception;

}
