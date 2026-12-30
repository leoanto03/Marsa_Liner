package com.feedertech.controlscreen.loanMaster;

import java.util.List;

public interface LoanMasterService {

	LoanMasterResultBean saveLoanMaster(LoanMasterResultBean loanMasterResultBean);

	List<LoanMasterBean> getLoanMasterList();

	LoanMasterResultBean getEditLoanDtl(String loanCode);

}
