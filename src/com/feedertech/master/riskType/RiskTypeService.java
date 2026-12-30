package com.feedertech.master.riskType;

import java.util.List;

public interface RiskTypeService {

	List<RiskTypeBean> getList();

	RiskTypeBean insert(RiskTypeBean bean);

	RiskTypeBean getEdit(String id);

	RiskTypeBean update(RiskTypeBean bean);

	boolean delete(String id);
}
