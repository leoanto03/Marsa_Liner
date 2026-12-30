package com.feedertech.finance.transaction.accountpayable.msaPageFiltering;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;

@Service
public class MsaPageFilteringServiceImpl implements MsaPageFilteringService {
	
	@Autowired
	MsaPageFilteringDAO objMsaPageFiltering;

	@Override
	public List<SelectivityBean> getCompanyListHole() {
		// TODO Auto-generated method stub
		return objMsaPageFiltering.getCompanyListHole();
	}
	
	@Override
	public List getAgentList(String companyCode) {
		return objMsaPageFiltering.getAgentList(companyCode);
	}

}
