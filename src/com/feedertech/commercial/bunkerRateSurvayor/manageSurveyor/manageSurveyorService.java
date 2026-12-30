package com.feedertech.commercial.bunkerRateSurvayor.manageSurveyor;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;

public interface manageSurveyorService {
	List<SelectivityBean> getPortNameList();

	List<SelectivityBean> getSurveyorName();

	List<manageSurveyorBean> getManageSurveyorList(int limit, int offset) throws Exception;

	boolean deleteSurveyorDetail(int manageId) throws Exception;

	public manageSurveyorBean editSurveyorDetails(int manageId) throws Exception;

	public boolean updateSurveyorDetail(manageSurveyorBean objmanageSurveyorBean) throws Exception;

	boolean insertManageSurveyor(manageSurveyorBean objmanageSurveyorBean) throws Exception;

	List<PurchaseInvoiceListBean> getSupplierList() throws CustomException;

	manageSurveyorBean getSurveyorDetails(String surveyorCode) throws CustomException;
}
