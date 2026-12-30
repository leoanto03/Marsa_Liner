package com.feedertech.finance.invoice.exRate;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

@Component
public class ExRateServiceImpl implements ExRateService {

	@Autowired
	ExRateDAO objexrateDAO;

	@Override
	public List<SelectivityBean> getVoyageListNew() {
		return objexrateDAO.getVoyageListNew();
	}

	@Override
	public List<SelectivityBean> getPayerList() {
		return objexrateDAO.getPayerList();
	}

	@Override
	public List<ExRateListBean> getQuotation() {
		return objexrateDAO.getQuotation();
	}

	@Override
	public ExRateResultBean add(ExRateListBean excbean) throws CustomException {
		return objexrateDAO.add(excbean);
	}

	@Override
	public ExRateListBean edit(String dfID) throws CustomException {
		// TODO Auto-generated method stub
		return objexrateDAO.getEdit(dfID);
	}

	@Override
	public List<ExRateListBean> getList(int limit, int offset) {
		// TODO Auto-generated method stub
		return objexrateDAO.getlist(limit, offset);
	}

	@Override
	public ExRateResultBean update(ExRateListBean excbean) {
		return objexrateDAO.update(excbean);
	}

	@Override
	public boolean delete(String dfID) {
		// TODO Auto-generated method stub
		return objexrateDAO.delete(dfID);
	}

	@Override
	public List<ExRateListBean> getDeadCode(String quotation) throws CustomException {
		// TODO Auto-generated method stub
		return objexrateDAO.getDeadCode(quotation);
	}

	@Override
	public ExRateResultBean approve(ExRateListBean excbean) {

		return objexrateDAO.approve(excbean);
	}

	@Override
	public ExRateResultBean reject(ExRateListBean excbean) {
		// TODO Auto-generated method stub
		return objexrateDAO.reject(excbean);
	}
	
	@Override
	public void insertFiles(String code, String filename, String path) {
		objexrateDAO.insertFiles(code,filename,path);
		
	}
	
	@Override
	public boolean deletefile(ExRateListBean objcustomer) {
		// TODO Auto-generated method stub
		return objexrateDAO.deletefile(objcustomer);
	}
	
	@Override
	public ExRateListBean getViewDetails(String dfID) {
		// TODO Auto-generated method stub
		return objexrateDAO.getViewDetails(dfID);
	}


}
