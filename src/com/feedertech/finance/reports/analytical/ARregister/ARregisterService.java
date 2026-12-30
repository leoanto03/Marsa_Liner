package com.feedertech.finance.reports.analytical.ARregister;

import java.util.List;

import com.feedertech.common.util.CustomException;

public interface ARregisterService {

	List<ARregister> getARReport(ARregister objarRegister) throws CustomException;

	void excellexport(ARregisterResultBean objWholeData, String filepath, String fileNme);

}
