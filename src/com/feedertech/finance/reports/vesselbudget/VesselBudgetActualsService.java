package com.feedertech.finance.reports.vesselbudget;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;
import com.feedertech.danaos.budgetallocation.BudgetAllocationBean;

public interface VesselBudgetActualsService {

	List<BudgetAllocationBean> getBudgetActualsList() throws CustomException;

	List<VesselBudgetActualsBean> getVesselList();

	VesselBudgetActualsBean getBudgetAllocationDetails(VesselBudgetActualsBean objBudgetActualsBean) throws CustomException;

	String excelExport(VesselBudgetActualsBean objBudgetActualsBean, String filePath) throws Exception;

	BudgetAllocationBean getBudgetActuals(BudgetAllocationBean budgetAllocationBean) throws CustomException;

	String budgetActualsExcelExport(BudgetAllocationBean budgetAllocationBean, String filePath) throws CustomException, IOException;

	String uploadFile(MultipartFile file);

}
