package com.feedertech.reports.finance.staffLedger;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface StaffLedgerService {

	List<StaffLedgerBean> getStaffLedgerReport(StaffLedgerBean objStaffLedgerBean);

	List<SelectivityBean> getActiveEmployeeList(String company);
	
	public List<SelectivityBean> getCompanyList(String formCode);

	List<StaffLedgerBean> getstaffLedgerDtlReport(StaffLedgerBean objStaffLedgerBean);
	
	List<StaffLedgerBean> getstaffLedgerEmpList(String company, String employee, String status);
	
	List<StaffLedgerBean> editstaffLedgerEmpList(String status, String empCode);

	boolean exportStaffLedgerExcel(String sFilePath, StaffLedgerBean objStaffLedgerBean);

	StaffLedgerResultBean getStaffLedgerReportPrint(StaffLedgerBean objStaffLedgerBean);

}
