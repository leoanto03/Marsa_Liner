package com.feedertech.master.legalStage;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service

public class LegalStageServiceImpl implements LegalStageService{

	
	@Autowired
	private LegalStageDAO legaldao;

	@Override
	public List<LegalStageBean> getList() {
		// TODO Auto-generated method stub
		return legaldao.getList();
	}

	@Override
	public LegalStageBean insert(LegalStageBean bean) {
		// TODO Auto-generated method stub
		return legaldao.insert(bean);
	}

	@Override
	public LegalStageBean getEdit(String id) {
		// TODO Auto-generated method stub
		return legaldao.getEdit(id);
	}

	@Override
	public LegalStageBean update(LegalStageBean bean) {
		// TODO Auto-generated method stub
		return legaldao.update(bean);
	}

	@Override
	public boolean delete(String id) {
		// TODO Auto-generated method stub
		return legaldao.delete(id);
	}

	


}
