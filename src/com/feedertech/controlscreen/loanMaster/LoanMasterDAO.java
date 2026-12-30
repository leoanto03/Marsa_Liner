package com.feedertech.controlscreen.loanMaster;

import java.util.List;

public interface LoanMasterDAO {
	
	LoanMasterResultBean saveLoanMaster(LoanMasterResultBean loanMasterResultBean);
	
	List<LoanMasterBean> getLoanMasterList();

	LoanMasterResultBean getEditLoanDtl(String loanCode);

}
