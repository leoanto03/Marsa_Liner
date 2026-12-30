package com.feedertech.commercial.bunkerRateSurvayor.manageSurveyor;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;

@Service
public class manageSurveyorServiceImpl implements manageSurveyorService {

	@Autowired
	manageSurveyorDAO objmanageSurveyorDAO;

	@Override
	public List<SelectivityBean> getPortNameList() {
		return objmanageSurveyorDAO.getPortNameList();
	}

	@Override
	public List<SelectivityBean> getSurveyorName() {
		return objmanageSurveyorDAO.getSurveyorName();
	}

	@Override
	public boolean insertManageSurveyor(manageSurveyorBean objmanageSurveyorBean) throws Exception {
		// TODO Auto-generated method stub
		return objmanageSurveyorDAO.insertManageSurveyor(objmanageSurveyorBean);
	}

	@Override
	public List<manageSurveyorBean> getManageSurveyorList(int limit, int offset) throws Exception {
		return objmanageSurveyorDAO.getManageSurveyorList(limit, offset);
	}

	@Override
	public boolean deleteSurveyorDetail(int manageId) throws Exception {
		return objmanageSurveyorDAO.deleteSurveyorDetail(manageId);
	}

	@Override
	public manageSurveyorBean editSurveyorDetails(int manageId) throws Exception {
		return objmanageSurveyorDAO.editSurveyorDetails(manageId);
	}

	@Override
	public boolean updateSurveyorDetail(manageSurveyorBean objmanageSurveyorBean) throws Exception {
		return objmanageSurveyorDAO.updateSurveyorDetail(objmanageSurveyorBean);

	}

	@Override
	public List<PurchaseInvoiceListBean> getSupplierList() throws CustomException {
		return objmanageSurveyorDAO.getSupplierList();
	}

	@Override
	public manageSurveyorBean getSurveyorDetails(String surveyorCode) throws CustomException {
		return objmanageSurveyorDAO.getSurveyorDetails(surveyorCode);
	}
}
