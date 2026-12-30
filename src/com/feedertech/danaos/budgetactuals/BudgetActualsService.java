package com.feedertech.danaos.budgetactuals;

import java.io.IOException;
import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.danaos.budgetallocation.BudgetAllocationBean;

public interface BudgetActualsService {

	List<BudgetActualsBean> getBudgetActualsList() throws CustomException;

	List<BudgetActualsBean> getVesselList();

	BudgetActualsBean getBudgetAllocationDetails(BudgetActualsBean objBudgetActualsBean) throws CustomException;

	String excelExport(BudgetActualsBean objBudgetActualsBean, String filePath) throws Exception;

	BudgetAllocationBean getBudgetActuals(BudgetAllocationBean budgetAllocationBean) throws CustomException;

	String budgetActualsExcelExport(BudgetAllocationBean budgetAllocationBean, String filePath) throws CustomException, IOException;

}
