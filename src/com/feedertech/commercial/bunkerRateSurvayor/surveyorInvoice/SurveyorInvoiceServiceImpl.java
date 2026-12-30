package com.feedertech.commercial.bunkerRateSurvayor.surveyorInvoice;

import java.text.ParseException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceResultBean;

@Transactional
@Service
public class SurveyorInvoiceServiceImpl implements SurveyorInvoiceService {

	@Autowired
	SurveyorInvoiceDAO surveyorInvoiceDAO;

	@Override
	public List<SelectivityBean> getArrangedBunkerConfirmList() {
		return surveyorInvoiceDAO.getArrangedBunkerConfirmList();
	}

	@Override
	public List<SurveyorInvoiceBean> saveSurInvoiceData(SurveyorInvoiceBean objSurveyorInvoiceBean, String userId) {
		return surveyorInvoiceDAO.saveSurInvoiceData(objSurveyorInvoiceBean, userId);
	}

	@Override
	public List<SurveyorInvoiceBean> getSurveyorInvoiceHdrList(int limit, int offset) {
		return surveyorInvoiceDAO.getSurveyorInvoiceHdrList(limit, offset);
	}

	@Override
	public SurveyorInvoiceBean getSurveyInvoiceDetailforEdit(String surveyorInvoiceNo) {
		return surveyorInvoiceDAO.getSurveyInvoiceDetailforEdit(surveyorInvoiceNo);
	}

	@Override
	public boolean updateSurInvoiceData(SurveyorInvoiceBean objSurveyorInvoiceBean, String userId) {
		return surveyorInvoiceDAO.updateSurInvoiceData(objSurveyorInvoiceBean, userId);
	}

	@Override
	public PurchaseInvoiceResultBean approveSurInvoiceData(SurveyorInvoiceBean objSurveyorInvoiceBean, String userId) throws CustomException, ParseException {
		return surveyorInvoiceDAO.approveSurInvoiceData(objSurveyorInvoiceBean, userId);
	}

	@Override
	public boolean deleteSurInvDatas(String surveyorInvoiceNo) {
		return surveyorInvoiceDAO.deleteSurInvDatas(surveyorInvoiceNo);
	}
}
