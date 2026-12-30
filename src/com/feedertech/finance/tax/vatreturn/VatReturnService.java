package com.feedertech.finance.tax.vatreturn;

import java.util.List;
import java.util.Map;

import com.feedertech.common.model.SelectivityBean;


public interface VatReturnService {

	VatReturnResultBean vatReturnPDFExport(String fromDate,String toDate);
	
	VatReturnResultBean vatReturnExcelExport(String exportFilesPath, VatReturnBean dailyVehicleReport);
	
	VatReturnResultBean sstReportExcelExport(String exportFilesPath, VatReturnBean dailyVehicleReport);

	VatReturnBean getVATAmountDetails(VatReturnBean vatReturnBean);

	List<VatReturnBean> getVatBreakupDetails(VatReturnBean vatReturnBean);

	List<SelectivityBean> getYearList();

	String finalizeVatReturn(VatReturnBean bean);

	List<VatReturnBean> getVatReturnList();

	int deleteVatReturn(String docNo);

	Map<String, Object> getVatReturnByDocNo(String docNo);

}
