package com.feedertech.commercial.bunkerLab.bunkerManageVendor;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;

public interface bunkerManageVendorDAO {

	List<SelectivityBean> getPortNameList();

	List<SelectivityBean> getSurveyorName();

	List<bunkerManageVendorBean> getManageVendorList(int limit, int offset) throws Exception;

	public boolean deleteVendorDetail(int bmId) throws CustomException;

	public bunkerManageVendorBean editVendorDetails(int bmId) throws CustomException;

	public boolean updateVendorDetail(bunkerManageVendorBean objmanageVendorBean) throws CustomException;

	public boolean insertManageVendor(bunkerManageVendorBean objmanageVendorBean) throws CustomException;

	List<PurchaseInvoiceListBean> getSupplierList() throws CustomException;

	bunkerManageVendorBean getSurveyorDetails(String surveyorCode) throws CustomException;
	
	
	

}
