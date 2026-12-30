package com.feedertech.commercial.bunkerLab.bunkerManageVendor;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;

public interface bunkerManageVendorService {

	List<SelectivityBean> getPortNameList();

	List<bunkerManageVendorBean> getManageVendorList(int limit, int offset) throws Exception;

	boolean deleteVendorDetail(int bmId) throws Exception;

	public bunkerManageVendorBean editVendorDetails(int bmId) throws Exception;

	public boolean updateVendorDetail(bunkerManageVendorBean objmanageVendorBean) throws Exception;

	List<PurchaseInvoiceListBean> getSupplierList() throws CustomException;

	bunkerManageVendorBean getSurveyorDetails(String surveyorCode) throws CustomException;

	boolean insertManageVendor(bunkerManageVendorBean objmanageVendorBean) throws Exception;

	List<SelectivityBean> getSurveyorName();

	
	
	

}
