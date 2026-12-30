package com.feedertech.commercial.bunkerLab.labInvoiceConfirmation;

import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CustomException;

public interface LabInvoiceConfDAO {

	List<LabInvoiceConfBean> getTenderList();

	boolean saveremarks(LabInvoiceConfResultBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);

	List<LabInvoiceConfBean> getTenderList1(LabInvoiceConfBean labInvoiceConfBean);

	LabInvoiceConfBean addTender(LabInvoiceConfBean LabInvoiceConfBean, String userId) throws CustomException;

	LabInvoiceConfResultBean getTenderCalendar(String bunkerCode);

	LabInvoiceConfResultBean getTender(String tenderCalendarId);

	LabInvoiceConfBean updateTenderCalendar(LabInvoiceConfBean labInvoiceConfBean, String userId) throws CustomException;

	LabInvoiceConfBean deleteTenderCalendar(String tenderCalendarId);

	public List<CommonUtilityBean> getSurveyor(String port);

	public List<CommonUtilityBean> getVendorFee(String vendor, String type);

	public List<CommonUtilityBean> getSector(String vessel);

	public void insertFiles(String vendorNo, String filename, String path);

	public LabInvoiceConfResultBean getSupplierList() throws CustomException;

	//public String excellexport(LabInvoiceConfBean objWholeData, String filepath) throws IOException;
	
	
	
	
	
	
	
	

	
}
