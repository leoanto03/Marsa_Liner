package com.feedertech.master.financialYear;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface FinancialyearDAO {

	public List<FinancialyearBean> getFinancialYearList(int limit, int offset) throws CustomException;

	public boolean saveFinancialYear(FinancialyearBean financialyearBean);

	public FinancialyearBean getFinancialYearData(String finId);

	public boolean updateFinancialYear(FinancialyearBean financialyearBean) throws CustomException;

	public boolean deleteFinancialYear(String finId) throws CustomException;

}
