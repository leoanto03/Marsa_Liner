package com.feedertech.master.claimType;

import java.util.List;

public interface ClaimTypeService {

	public List<ClaimTypeBean> getList();

	public ClaimTypeBean insert(ClaimTypeBean bean);

	public ClaimTypeBean getEdit(String id);

	public ClaimTypeBean update(ClaimTypeBean bean);

	public boolean delete(String id);
}
