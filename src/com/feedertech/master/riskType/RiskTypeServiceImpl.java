package com.feedertech.master.riskType;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RiskTypeServiceImpl implements RiskTypeService {

	@Autowired
	private RiskTypeDAO dao;

	@Override
	public List<RiskTypeBean> getList() {
		return dao.getList();
	}

	@Override
	public RiskTypeBean insert(RiskTypeBean bean) {
		return dao.insert(bean);
	}

	@Override
	public RiskTypeBean getEdit(String id) {
		return dao.getEdit(id);
	}

	@Override
	public RiskTypeBean update(RiskTypeBean bean) {
		return dao.update(bean);
	}

	@Override
	public boolean delete(String id) {
		return dao.delete(id);
	}
}
