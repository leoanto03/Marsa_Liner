package com.feedertech.commercial.bunkerLab.bunkerManageVendor;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;

@Service
public class bunkerManageVendorServiceImpl implements bunkerManageVendorService{
	
	@Autowired
	bunkerManageVendorDAO objmanageVendorDAO;

	@Override
	public List<SelectivityBean> getPortNameList() {
		// TODO Auto-generated method stub
		return objmanageVendorDAO.getPortNameList();
	}

	@Override
	public List<bunkerManageVendorBean> getManageVendorList(int limit, int offset) throws Exception {
		// TODO Auto-generated method stub
		return objmanageVendorDAO.getManageVendorList(limit, offset);
	}

	@Override
	public boolean deleteVendorDetail(int bmId) throws Exception {
		// TODO Auto-generated method stub
		return objmanageVendorDAO.deleteVendorDetail(bmId);
	}

	@Override
	public bunkerManageVendorBean editVendorDetails(int bmId) throws Exception {
		// TODO Auto-generated method stub
		return objmanageVendorDAO.editVendorDetails(bmId);
	}

	@Override
	public boolean updateVendorDetail(bunkerManageVendorBean objmanageVendorBean) throws Exception {
		// TODO Auto-generated method stub
		return objmanageVendorDAO.updateVendorDetail(objmanageVendorBean);
	}

	@Override
	public List<PurchaseInvoiceListBean> getSupplierList() throws CustomException {
		// TODO Auto-generated method stub
		return objmanageVendorDAO.getSupplierList();
	}

	@Override
	public bunkerManageVendorBean getSurveyorDetails(String surveyorCode) throws CustomException {
		// TODO Auto-generated method stub
		return objmanageVendorDAO.getSurveyorDetails(surveyorCode);
	}

	@Override
	public boolean insertManageVendor(bunkerManageVendorBean objmanageVendorBean) throws Exception {
		// TODO Auto-generated method stub
		return objmanageVendorDAO.insertManageVendor(objmanageVendorBean);
	}

	@Override
	public List<SelectivityBean> getSurveyorName() {
		// TODO Auto-generated method stub
		return objmanageVendorDAO.getSurveyorName();
	}

}
