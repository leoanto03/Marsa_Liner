package com.feedertech.master.kpiGradeLogin;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;

@Service
public class KpiGradeServiceImpl implements KpiGradeService{
	@Autowired
	private KpiGradeDAO kpiGrade;
	
	@Override
	public List<KpiGradeBean> getList(){
		return kpiGrade.getList();
		
	}

	

	@Override
	public KpiGradeBean getEdit(String id) {
		// TODO Auto-generated method stub
		return kpiGrade.getEdit(id);
	}



	@Override
	public KpiGradeBean insert(KpiGradeBean bean) {
		// TODO Auto-generated method stub
		return kpiGrade.insert(bean);
	}



	@Override
	public KpiGradeBean update(KpiGradeBean bean) {
		// TODO Auto-generated method stub
		return kpiGrade.update(bean);
	}



	@Override
	public boolean delete(String id) {
		// TODO Auto-generated method stub
		return kpiGrade.delete(id);
	}
	
	@Override
	public List<SelectivityBean> getAction() {
		// TODO Auto-generated method stub
		return kpiGrade.getAction();
	}



	

	
	@Override
	public boolean allow(String gradeId) {
		// TODO Auto-generated method stub
		return  kpiGrade.allow(gradeId);
	}



	@Override
	public boolean firstEntry(int cycle) {
		// TODO Auto-generated method stub
		return kpiGrade.firstEntry(cycle);
	}



	@Override
	public boolean checkInactive(String gradeId) {
		// TODO Auto-generated method stub
		return  kpiGrade.checkInactive(gradeId);
	}




}
