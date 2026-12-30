package com.feedertech.master.legalStage;

import java.util.List;

public interface LegalStageDAO {
	public List<LegalStageBean> getList();

	public LegalStageBean insert(LegalStageBean bean);

	public LegalStageBean getEdit(String id);

	public LegalStageBean update(LegalStageBean bean);

	public boolean delete(String id);



}
