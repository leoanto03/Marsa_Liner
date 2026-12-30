package com.feedertech.commercial.chartering.charterReport;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;

public interface CharterHireReportDAO {

	public List<CommonUtilityBean> getVesselData(String formCode, String userId);

	public List<CommonUtilityBean> getAllVesselData(String formCode, String userId);

	public List<CharterHireReportBean> viewReport(CharterHireReportBean objCharterHireReportBean);

	public List<CommonUtilityBean> getCharterData(String formCode, String userId);

	public List<CharterHireReportBean> activeVessels(String type);
	
	public List<CharterHireReportBean> redeliveredVessels(String type);
}
