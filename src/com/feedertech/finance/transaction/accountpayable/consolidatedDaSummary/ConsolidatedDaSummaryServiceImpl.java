package com.feedertech.finance.transaction.accountpayable.consolidatedDaSummary;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;

@Service
public class ConsolidatedDaSummaryServiceImpl implements ConsolidatedDaSummaryService {

	@Autowired
	ConsolidatedDaSummaryDAO objConsolidatedDaSummaryDAO;

	@Override
	public List<SelectivityBean> getAgentList() {
		// TODO Auto-generated method stub
		return objConsolidatedDaSummaryDAO.getAgentList();
	}

	@Override
	public List<SelectivityBean> getCompanyListHole() {
		// TODO Auto-generated method stub
		return objConsolidatedDaSummaryDAO.getCompanyListHole();
	}

	@Override
	public boolean exportConsolidatedExcel(String agentCode, String monthYear, String monthYearNew, String exportFilesPath, String companyCode, String expenseType) {
		return objConsolidatedDaSummaryDAO.exportConsolidatedExcel(agentCode, monthYear, monthYearNew, exportFilesPath, companyCode, expenseType);
	}

}
