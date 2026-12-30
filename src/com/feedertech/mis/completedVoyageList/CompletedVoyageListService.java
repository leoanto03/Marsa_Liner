package com.feedertech.mis.completedVoyageList;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface CompletedVoyageListService {
	
	List<SelectivityBean> getCompanyList();
	
	public CompletedVoyageListResultBean getViewDetails(CompletedVoyageListBean bean);
	
	boolean exportCompletedVoyageListExcel(String fromDt, String toDt, String companyCode, String exportFilesPath);

}
