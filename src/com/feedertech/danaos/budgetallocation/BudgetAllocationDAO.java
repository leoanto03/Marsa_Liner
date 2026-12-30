package com.feedertech.danaos.budgetallocation;

import java.util.ArrayList;
import java.util.List;

import com.feedertech.common.util.CustomException;

public interface BudgetAllocationDAO {
	List<BudgetAllocationBean> getBudgetAllocationList() throws CustomException;

	BudgetAllocationBean getBudgetAllocationDetails(BudgetAllocationBean budgetAllocationBean) throws CustomException;

	List<BudgetAllocationBean> getVesselList();

	void uploadFile(ArrayList<BudgetAllocationDtlBean> excelDataList);

	ArrayList getDanaosVesselIds(ArrayList vesselNameList);
}
