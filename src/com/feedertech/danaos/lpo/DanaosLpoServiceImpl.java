package com.feedertech.danaos.lpo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class DanaosLpoServiceImpl implements DanaosLpoService {
	@Autowired
	DanaosLpoDAO lpoDao;

	@Override
	public List<DanaosLpoBean> getLpoList() throws CustomException {
		// TODO Auto-generated method stub
		return lpoDao.getLpoList();
	}

	@Override
	public DanaosLpoBean viewData(String lpoNo) throws CustomException {
		// TODO Auto-generated method stub
		return lpoDao.viewData(lpoNo);
	}

}
