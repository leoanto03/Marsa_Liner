package com.feedertech.reports.schedule.loansandadvances;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface LoansAndAdvancesService {
	List<SelectivityBean> getDepartmentList();

	List<SelectivityBean> getCustomerList();

	List<SelectivityBean> getSupplierList();

	LoansAndAdvancesResultBean getEmployeeList(String department) throws CustomException;

	List<LoansAndAdvancesBean> generateLAReport(LoansAndAdvancesBean objLoansAndAdvancesBean);
}
