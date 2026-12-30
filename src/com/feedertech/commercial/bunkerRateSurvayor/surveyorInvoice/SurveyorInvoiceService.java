package com.feedertech.commercial.bunkerRateSurvayor.surveyorInvoice;

import java.text.ParseException;
import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceResultBean;

public interface SurveyorInvoiceService {

	List<SelectivityBean> getArrangedBunkerConfirmList();

	List<SurveyorInvoiceBean> saveSurInvoiceData(SurveyorInvoiceBean objSurveyorInvoiceBean, String userId);

	List<SurveyorInvoiceBean> getSurveyorInvoiceHdrList(int limit, int offset);

	SurveyorInvoiceBean getSurveyInvoiceDetailforEdit(String surveyorInvoiceNo);

	boolean updateSurInvoiceData(SurveyorInvoiceBean objSurveyorInvoiceBean, String userId);

	PurchaseInvoiceResultBean approveSurInvoiceData(SurveyorInvoiceBean objSurveyorInvoiceBean, String userId) throws CustomException, ParseException;

	boolean deleteSurInvDatas(String surveyorInvoiceNo);

}
