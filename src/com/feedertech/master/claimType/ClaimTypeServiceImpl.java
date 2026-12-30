package com.feedertech.master.claimType;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClaimTypeServiceImpl implements ClaimTypeService {

	@Autowired
	private ClaimTypeDAO dao;

	@Override
	public List<ClaimTypeBean> getList() {
		return dao.getList();
	}

	@Override
	public ClaimTypeBean insert(ClaimTypeBean bean) {
		return dao.insert(bean);
	}

	@Override
	public ClaimTypeBean getEdit(String id) {
		return dao.getEdit(id);
	}

	@Override
	public ClaimTypeBean update(ClaimTypeBean bean) {
		return dao.update(bean);
	}

	@Override
	public boolean delete(String id) {
		return dao.delete(id);
	}
}
