package com.feedertech.master.financialYear;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;

@Service
public class FinancialyearServiceImpl implements FinancialyearService {

	@Autowired
	FinancialyearDAO objfinancialyearDAO;

	@Override
	public List<FinancialyearBean> getFinancialYearList(int limit, int offset) throws Exception {

		return objfinancialyearDAO.getFinancialYearList(limit, offset);
	}

	@Override
	public boolean saveFinancialYear(FinancialyearBean financialyearBean) {
		// TODO Auto-generated method stub
		return objfinancialyearDAO.saveFinancialYear(financialyearBean);
	}

	@Override
	public FinancialyearBean getFinancialYearData(String finId) {
		// TODO Auto-generated method stub
		return objfinancialyearDAO.getFinancialYearData(finId);
	}

	@Override
	public boolean updateFinancialYear(FinancialyearBean financialyearBean) throws CustomException {
		// TODO Auto-generated method stub
		return objfinancialyearDAO.updateFinancialYear(financialyearBean);
	}

	@Override
	public boolean deleteFinancialYear(String finId) throws CustomException {
		// TODO Auto-generated method stub
		return objfinancialyearDAO.deleteFinancialYear(finId);
	}

}
