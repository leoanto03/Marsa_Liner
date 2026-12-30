package com.feedertech.reports.sailings;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface SailingsReportService {

	List<SelectivityBean> getCompanyList();

	List<SailingsReportBean> getSailingsReportOld(SailingsReportBean sailingsReportBean);

	List<SailingsReportBean> getSailingsReport(SailingsReportBean sailingsReportBean);

	List<SailingsReportBean> getVoyageCompletionList(SailingsReportBean sailingsReportBean);

	List<SailingsReportBean> getVoyageCompletionListOld(SailingsReportBean sailingsReportBean);

	SailingsReportBean getWeek(String week,String year) throws CustomException;
}
