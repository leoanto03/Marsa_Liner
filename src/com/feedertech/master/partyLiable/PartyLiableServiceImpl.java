package com.feedertech.master.partyLiable;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;

@Service
public class PartyLiableServiceImpl implements PartyLiableService {

	@Autowired
	private PartyLiableDAO dao;

	@Override
	public List<PartyLiableBean> getList() {
		return dao.getList();
	}

	@Override
	public PartyLiableBean insert(PartyLiableBean bean) {
		return dao.insert(bean);
	}

	@Override
	public PartyLiableBean getEdit(String id) {
		return dao.getEdit(id);
	}

	@Override
	public PartyLiableBean update(PartyLiableBean bean) {
		return dao.update(bean);
	}

	@Override
	public boolean delete(String id) {
		return dao.delete(id);
	}

	@Override
	public List<SelectivityBean> getDropdown() {
		return dao.getDropdown();
	}
}
