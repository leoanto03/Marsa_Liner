package com.feedertech.operations.loading.loadingWorkOrder;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

	
	
	

@Service
public class LoadingWorkorderServiceImpl implements LoadingWorkorderService {
	@Autowired
	LoadingWorkorderDAO ObjLoadingWorkorderDAO;
	
	@Override
	public List<LoadingWorkorderBean> getInbound() {
		// TODO Auto-generated method stub
		return ObjLoadingWorkorderDAO.getInbound();

	}
	
	@Override
	public List<LoadingWorkorderBean> search(LoadingWorkorderBean ObjPhcWorkorderBean) {
		// TODO Auto-generated method stub
		return ObjLoadingWorkorderDAO.search(ObjPhcWorkorderBean);

	}
	
	@Override
	public LoadingWorkorderBean update(LoadingWorkorderBean ObjPhcWorkorderBean) throws Exception {
		// TODO Auto-generated method stub
		return ObjLoadingWorkorderDAO.update(ObjPhcWorkorderBean);
	}

	
}
