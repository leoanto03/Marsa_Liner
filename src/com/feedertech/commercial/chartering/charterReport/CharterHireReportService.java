package com.feedertech.commercial.chartering.charterReport;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;

public interface CharterHireReportService {

	public List<CommonUtilityBean> getVesselData(String formCode);

	public List<CharterHireReportBean> viewReport(CharterHireReportBean objCharterHireReportBean);

	public List<CommonUtilityBean> getAllVesselData(String formCode);

	public List<CommonUtilityBean> getCharterData(String formCode);
	
	public List<CharterHireReportBean> activeVessels(String type);
	
	public List<CharterHireReportBean> redeliveredVessels(String type);
	
}
