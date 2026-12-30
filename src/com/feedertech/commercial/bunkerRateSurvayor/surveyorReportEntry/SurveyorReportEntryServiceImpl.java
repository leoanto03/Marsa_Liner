package com.feedertech.commercial.bunkerRateSurvayor.surveyorReportEntry;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.feedertech.common.model.SelectivityBean;

@Transactional
@Service
public class SurveyorReportEntryServiceImpl implements SurveyorReportEntryService {

	@Autowired
	SurveyorReportEntryDAO objSurveyorReportEntryDAO;

	@Override
	public List<SurveyorReportEntryBean> saveSurveyEntryData(SurveyorReportEntryBean objSurveyorEntryBean, String userId) {
		return objSurveyorReportEntryDAO.saveSurveyEntryData(objSurveyorEntryBean, userId);
	}

	@Override
	public List<SurveyorReportEntryBean> getSurveyorReportEntryHdrList(int limit, int offset) {
		return objSurveyorReportEntryDAO.getSurveyorReportEntryHdrList(limit, offset);
	}

	@Override
	public SurveyorReportEntryBean getSurveyReportEntryDetailforEdit(String surveyorEntryNo) {
		return objSurveyorReportEntryDAO.getSurveyReportEntryDetailforEdit(surveyorEntryNo);
	}

	@Override
	public List<SurveyorReportEntryBean> updateSurveyEntryData(SurveyorReportEntryBean objSurveyorEntryBean, String userId) {
		return objSurveyorReportEntryDAO.updateSurveyEntryData(objSurveyorEntryBean, userId);
	}

	@Override
	public boolean deleteSRDatas(String surveyorEntryNo) {
		return objSurveyorReportEntryDAO.deleteSRDatas(surveyorEntryNo);
	}

	@Override
	public List<SelectivityBean> getArrangedBunkerConfirmList() {
		return objSurveyorReportEntryDAO.getArrangedBunkerConfirmList();
	}

	@Override
	public SurveyorReportEntryBean getBunkerConfirmDetails(String bunkerConfNo) {
		return objSurveyorReportEntryDAO.getBunkerConfirmDetails(bunkerConfNo);
	}
}
