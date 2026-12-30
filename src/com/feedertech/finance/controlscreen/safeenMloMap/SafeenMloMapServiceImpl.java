package com.feedertech.finance.controlscreen.safeenMloMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SafeenMloMapServiceImpl implements SafeenMloMapService{

	@Autowired
	SafeenMloMapDAO safdao;
	
	
	@Override
	public SafeenMloMapResultBean getMloList() {
		// TODO Auto-generated method stub
		return safdao.getMloList();
	}


	@Override
	public SafeenMloMapResultBean saveMloMap(SafeenMloMapBean objBean) {
		// TODO Auto-generated method stub
		return safdao.saveMloMap(objBean);
	}


	@Override
	public SafeenMloMapResultBean getList() {
		// TODO Auto-generated method stub
		return safdao.getList();
	}

}
