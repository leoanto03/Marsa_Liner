package com.feedertech.master.kpiGradeLogin;

import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;

public interface KpiGradeDAO {
	public List<KpiGradeBean> getList();

	public KpiGradeBean getEdit(String id);

	public KpiGradeBean insert(KpiGradeBean bean);

	public KpiGradeBean update(KpiGradeBean obean);

	public boolean delete(String id);
	public List<SelectivityBean> getAction();

	

	public boolean allow(String gradeId);

	public boolean firstEntry(int cycle);

	boolean checkInactive(String gradeId);



}
