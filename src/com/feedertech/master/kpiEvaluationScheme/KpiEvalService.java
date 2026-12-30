package com.feedertech.master.kpiEvaluationScheme;

import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;

public interface KpiEvalService {
	
	public List<KpiEvalBean> getList() throws Exception;

	public KpiEvalBean save(KpiEvalBean bean) throws Exception;

	public KpiEvalBean update(KpiEvalBean bean) throws Exception;

	public KpiEvalBean delete(String esCode) throws Exception;

	public KpiEvalBean edit(String esCode) throws Exception;
	
	public List<SelectivityBean> getKpiCategoriesList();

	public KpiEvalBean getEval(String esCode)throws Exception;
   
	


}
