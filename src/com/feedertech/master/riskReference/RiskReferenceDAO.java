package com.feedertech.master.riskReference;

import java.util.List;

public interface RiskReferenceDAO {

	List<RiskReferenceBean> getList();

	RiskReferenceBean insert(RiskReferenceBean bean);

	RiskReferenceBean getEdit(String id);

	RiskReferenceBean update(RiskReferenceBean bean);

	boolean delete(String id);
}
