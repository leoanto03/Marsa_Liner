package com.feedertech.controlscreen.loanMaster;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LoanMasterServiceImpl implements LoanMasterService{

	@Autowired 
	LoanMasterDAO loanMasterDAO;
	
	@Override
	public LoanMasterResultBean saveLoanMaster(LoanMasterResultBean loanMasterResultBean) {
		// TODO Auto-generated method stub
		return loanMasterDAO.saveLoanMaster(loanMasterResultBean);
	}

	@Override
	public List<LoanMasterBean> getLoanMasterList() {
		// TODO Auto-generated method stub
		return loanMasterDAO.getLoanMasterList();
	}

	@Override
	public LoanMasterResultBean getEditLoanDtl(String loanCode) {
		// TODO Auto-generated method stub
		return loanMasterDAO.getEditLoanDtl(loanCode);
	}
	
	

}
