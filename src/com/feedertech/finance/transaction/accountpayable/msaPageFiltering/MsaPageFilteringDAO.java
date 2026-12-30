package com.feedertech.finance.transaction.accountpayable.msaPageFiltering;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface MsaPageFilteringDAO {
	
	List<SelectivityBean> getCompanyListHole();
	
	public List getAgentList(String companyCode);

}
