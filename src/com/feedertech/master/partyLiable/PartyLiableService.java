package com.feedertech.master.partyLiable;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface PartyLiableService {

	public List<PartyLiableBean> getList();

	public PartyLiableBean insert(PartyLiableBean bean);

	public PartyLiableBean getEdit(String id);

	public PartyLiableBean update(PartyLiableBean bean);

	public boolean delete(String id);

	public List<SelectivityBean> getDropdown();
}
