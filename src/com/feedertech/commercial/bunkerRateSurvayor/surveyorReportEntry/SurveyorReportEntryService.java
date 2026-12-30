package com.feedertech.commercial.bunkerRateSurvayor.surveyorReportEntry;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;

public interface SurveyorReportEntryService {

	List<SurveyorReportEntryBean> saveSurveyEntryData(SurveyorReportEntryBean objSurveyorEntryBean, String userId);

	List<SurveyorReportEntryBean> getSurveyorReportEntryHdrList(int limit, int offset);

	SurveyorReportEntryBean getSurveyReportEntryDetailforEdit(String surveyorEntryNo);

	List<SurveyorReportEntryBean> updateSurveyEntryData(SurveyorReportEntryBean objSurveyorEntryBean, String userId);

	boolean deleteSRDatas(String surveyorEntryNo);

	List<SelectivityBean> getArrangedBunkerConfirmList();

	SurveyorReportEntryBean getBunkerConfirmDetails(String bunkerConfNo);

}
