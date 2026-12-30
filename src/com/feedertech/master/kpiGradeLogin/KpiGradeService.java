package com.feedertech.master.kpiGradeLogin;

import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;

public interface KpiGradeService {
	public List<KpiGradeBean> getList();

	public KpiGradeBean getEdit(String id);

	public KpiGradeBean insert(KpiGradeBean bean);

	public KpiGradeBean update(KpiGradeBean bean);


	public boolean delete(String id);
	
	//dropdown
	public List<SelectivityBean> getAction();


	public boolean allow(String gradeId);

	public boolean firstEntry(int cycle);

	public boolean checkInactive(String gradeId);

	


}
