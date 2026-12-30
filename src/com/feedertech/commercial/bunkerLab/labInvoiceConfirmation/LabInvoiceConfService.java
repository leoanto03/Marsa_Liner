package com.feedertech.commercial.bunkerLab.labInvoiceConfirmation;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CustomException;

public interface LabInvoiceConfService {

	List<LabInvoiceConfBean> getTenderList() throws Exception;

	boolean saveremarks(LabInvoiceConfResultBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);

	List<LabInvoiceConfBean> getTenderList1(LabInvoiceConfBean LabInvoiceConfBean) throws Exception;

	LabInvoiceConfBean addTender(LabInvoiceConfBean labInvoiceConfBean, String userId) throws CustomException;

	LabInvoiceConfResultBean getTenderCalendar(String bunkerCode);

	LabInvoiceConfResultBean getTender(String tenderCalendarId);

	LabInvoiceConfBean updateTenderCalendar(LabInvoiceConfBean labInvoiceConfBean, String userId) throws CustomException;

	LabInvoiceConfBean deleteTenderCalendar(String tenderCalendarId);

	List<CommonUtilityBean> getSurveyor(String port);

	List<CommonUtilityBean> getVendorFee(String vendor, String type);

	List<CommonUtilityBean> getSector(String vessel);

	public void insertFiles(String vendorNo, String filename, String path);

	public LabInvoiceConfResultBean getSupplierList() throws CustomException;

	public void excellexport(LabInvoiceConfResultBean objWholeData, String exportFilesPath, String fileNme);

//	public void excellexport(LabInvoiceConfBean objWholeData, String exportFilesPath, String fileNme);

	

	
	

}
