package com.feedertech.mis.completedVoyageList;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;

@Service
public class CompletedVoyageListServiceImpl implements CompletedVoyageListService {
	
	@Autowired
	CompletedVoyageListDAO objCompletedVoyageListDAO;

	@Override
	public List<SelectivityBean> getCompanyList() {
		return objCompletedVoyageListDAO.getCompanyList();
	}
	
	@Override
	public CompletedVoyageListResultBean getViewDetails(CompletedVoyageListBean bean) {
		CompletedVoyageListResultBean objCompletedVoyageListResultBean = new CompletedVoyageListResultBean();
		try {
			objCompletedVoyageListResultBean = objCompletedVoyageListDAO.getViewDetails(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objCompletedVoyageListResultBean;
	}
	
	@Override
	public boolean exportCompletedVoyageListExcel(String fromDt, String toDt, String companyCode, String exportFilesPath) {
		return objCompletedVoyageListDAO.exportCompletedVoyageListExcel(fromDt, toDt, companyCode, exportFilesPath);
	}

}
