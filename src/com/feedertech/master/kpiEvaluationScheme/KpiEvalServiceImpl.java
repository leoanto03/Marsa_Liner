package com.feedertech.master.kpiEvaluationScheme;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;

@Service
public class KpiEvalServiceImpl implements KpiEvalService{
	
	@Autowired
			KpiEvalDAO kpiEvalDAO;

	@Override
	public List<KpiEvalBean> getList() throws Exception {
		// TODO Auto-generated method stub
		return kpiEvalDAO.getList();
	}

	@Override
	public KpiEvalBean save(KpiEvalBean bean) throws Exception {
		// TODO Auto-generated method stub
		return kpiEvalDAO.save(bean);
	}

	@Override
	public KpiEvalBean update(KpiEvalBean bean) throws Exception {
		// TODO Auto-generated method stub
		return kpiEvalDAO.update(bean);
	}

	@Override
	public KpiEvalBean delete(String esCode) throws Exception {
		return kpiEvalDAO.delete(esCode);
	}

	@Override
	public KpiEvalBean edit(String esCode) throws Exception {
		return kpiEvalDAO.edit(esCode);
	}

	@Override
	public List<SelectivityBean> getKpiCategoriesList() {
		// TODO Auto-generated method stub
		return kpiEvalDAO.getKpiCategoriesList();
	}

	@Override
	public KpiEvalBean getEval(String esCode) throws Exception {
		// TODO Auto-generated method stub
		return kpiEvalDAO.view(esCode);
	}

	
	


}
