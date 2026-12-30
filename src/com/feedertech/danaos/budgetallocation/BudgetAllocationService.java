package com.feedertech.danaos.budgetallocation;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.feedertech.common.util.CustomException;

public interface BudgetAllocationService {
	List<BudgetAllocationBean> getBudgetAllocationList() throws CustomException;

	BudgetAllocationBean getBudgetAllocationDetails(BudgetAllocationBean budgetAllocationBean) throws CustomException;

	List<BudgetAllocationBean> getVesselList();

	void uploadFile(MultipartFile file) throws CustomException, IOException, Exception;
}
