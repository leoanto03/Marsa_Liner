package com.feedertech.reports.sailings;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.CustomException;

public interface SailingsReportDAO {
	List<SelectivityBean> getCompanyList();

	List<SailingsReportBean> getSailingsReportOld(SailingsReportBean sailingsReportBean);

	List<SailingsReportBean> getSailingsReport(SailingsReportBean sailingsReportBean);

	List<SailingsReportBean> getVoyageCompletionListOld(SailingsReportBean sailingsReportBean);

	List<SailingsReportBean> getVoyageCompletionList(SailingsReportBean sailingsReportBean);

	SailingsReportBean getWeek(String week,String year) throws CustomException;

	List<SailingsReportBean> getVoyageCompletionList_sing(SailingsReportBean sailingsReportBean);
}
