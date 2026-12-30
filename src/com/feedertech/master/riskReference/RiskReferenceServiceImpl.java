package com.feedertech.master.riskReference;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RiskReferenceServiceImpl implements RiskReferenceService {

	@Autowired
	private RiskReferenceDAO dao;

	@Override
	public List<RiskReferenceBean> getList() {
		return dao.getList();
	}

	@Override
	public RiskReferenceBean insert(RiskReferenceBean bean) {
		return dao.insert(bean);
	}

	@Override
	public RiskReferenceBean getEdit(String id) {
		return dao.getEdit(id);
	}

	@Override
	public RiskReferenceBean update(RiskReferenceBean bean) {
		return dao.update(bean);
	}

	@Override
	public boolean delete(String id) {
		return dao.delete(id);
	}
}
