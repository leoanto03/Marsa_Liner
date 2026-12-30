package com.feedertech.commercial.bunkerRateSurvayor.manageSurveyor;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;

public interface manageSurveyorDAO {
	List<SelectivityBean> getPortNameList();

	List<SelectivityBean> getSurveyorName();

	List<manageSurveyorBean> getManageSurveyorList(int limit, int offset) throws Exception;

	public boolean deleteSurveyorDetail(int manageId) throws CustomException;

	public manageSurveyorBean editSurveyorDetails(int manageId) throws CustomException;

	public boolean updateSurveyorDetail(manageSurveyorBean objmanageSurveyorBean) throws CustomException;

	public boolean insertManageSurveyor(manageSurveyorBean objmanageSurveyorBean) throws CustomException;

	List<PurchaseInvoiceListBean> getSupplierList() throws CustomException;

	manageSurveyorBean getSurveyorDetails(String surveyorCode) throws CustomException;
}
