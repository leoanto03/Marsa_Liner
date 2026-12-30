package com.feedertech.commercial.chartering.charterReport;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.master.user.UserDetail;

@Service
public class CharterHireReportServiceImpl implements CharterHireReportService {

	@Autowired
	private CharterHireReportDAO objCharterHireReportDAO;

	@Override
	public List<CommonUtilityBean> getVesselData(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// TODO Auto-generated method stub
		return objCharterHireReportDAO.getVesselData(formCode, userDetails.getUserId());
	}

	@Override
	public List<CharterHireReportBean> viewReport(CharterHireReportBean objCharterHireReportBean) {
		// TODO Auto-generated method stub
		return objCharterHireReportDAO.viewReport(objCharterHireReportBean);
	}

	@Override
	public List<CommonUtilityBean> getAllVesselData(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
		// TODO Auto-generated method stub
		return objCharterHireReportDAO.getAllVesselData(formCode, userDetails.getUserId());
	}

	@Override
	public List<CommonUtilityBean> getCharterData(String formCode) {
		UserDetail userDetails = (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

		// TODO Auto-generated method stub
		return objCharterHireReportDAO.getCharterData(formCode, userDetails.getUserId());
	}
	
	@Override
	public List<CharterHireReportBean> activeVessels(String type) {
		// TODO Auto-generated method stub
		return objCharterHireReportDAO.activeVessels(type);
	}
	
	@Override
	public List<CharterHireReportBean> redeliveredVessels(String type) {
		// TODO Auto-generated method stub
		return objCharterHireReportDAO.redeliveredVessels(type);
	}
	
}
