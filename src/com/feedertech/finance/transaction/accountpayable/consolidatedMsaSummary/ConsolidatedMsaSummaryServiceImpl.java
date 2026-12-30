package com.feedertech.finance.transaction.accountpayable.consolidatedMsaSummary;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;

@Service
public class ConsolidatedMsaSummaryServiceImpl implements ConsolidatedMsaSummaryService {

	@Autowired
	ConsolidatedMsaSummaryDAO objConsolidatedMsaSummaryDAO;

	@Override
	public List<SelectivityBean> getAgentList() {
		// TODO Auto-generated method stub
		return objConsolidatedMsaSummaryDAO.getAgentList();
	}

	@Override
	public List<SelectivityBean> getCompanyListHole() {
		// TODO Auto-generated method stub
		return objConsolidatedMsaSummaryDAO.getCompanyListHole();
	}
	
	@Override
	public boolean exportConsolidatedExcel(String agentCode, String monthYear, String monthYearNew, String exportFilesPath, String companyCode) {
		return objConsolidatedMsaSummaryDAO.exportConsolidatedExcel(agentCode, monthYear, monthYearNew, exportFilesPath, companyCode);
	}

}
