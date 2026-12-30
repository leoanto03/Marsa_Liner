package com.feedertech.danaos.budgetactuals;

import java.util.List;

import com.feedertech.common.util.CustomException;
import com.feedertech.danaos.budgetallocation.BudgetAllocationBean;

public interface BudgetActualsDAO {

	List<BudgetActualsBean> getBudgetActualsList() throws CustomException;

	BudgetActualsBean getBudgetAllocationDetails(BudgetActualsBean objBudgetActualsBean) throws CustomException;

	List<BudgetActualsBean> getVesselName(BudgetActualsBean budgetActualsBean) throws CustomException;

	List<BudgetActualsBean> getVesselList();

	List<BudgetActualsDtlBean> getAllocatedAmount(BudgetActualsBean budgetActualsBean) throws CustomException;

	int getAllocatedCount(BudgetActualsBean budgetActualsBean);
	BudgetAllocationBean getBudgetActuals(BudgetAllocationBean budgetAllocationBean) throws CustomException;

	BudgetAllocationBean getBudgetActualsExcelData(BudgetAllocationBean budgetAllocationBean) throws CustomException;
}
