package com.feedertech.commercial.bunkerRateSurvayor.bunkerSurveyor;

import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.CustomException;

public interface BunkerSurveyorDAO {
	
	List<BunkerSurveyorBean> getTenderList();
	
	List<BunkerSurveyorBean> getlistfromBunkerRate() throws Exception;

	BunkerSurveyorBean addTender(BunkerSurveyorBean BunkerSurveyorBean, String userId) throws CustomException;

	List<BunkerSurveyorBean> getTenderList1(BunkerSurveyorBean BunkerSurveyorBean);

	BunkerSurveyorResultBean getTenderCalendar(String tenderCalendarId);

	BunkerSurveyorResultBean geteditRateReq(String tenderCalendarId);

	BunkerSurveyorResultBean getTender(String tenderCalendarId);

	BunkerSurveyorResultBean getPODetails(String tenderCalendarId, String surveyCode);

	boolean saveremarks(BunkerSurveyorResultBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);

	BunkerSurveyorBean updateTenderCalendar(BunkerSurveyorBean BunkerSurveyorBean, String userId) throws CustomException;

	BunkerSurveyorBean updateFromRateReq(BunkerSurveyorBean BunkerSurveyorBean, String userId) throws CustomException;

	BunkerSurveyorBean deleteTenderCalendar(String tenderCalendarId);

	BunkerSurveyorBean deleteRateReq(String bunkerConfID);

	public List getSector(String voyage);

	public List getSurveyor(String port);

	public List getSurveyorFee(String port, String type);

	public List getSurveyorList();

	public void insertFiles(String surveyorNo, String filename, String path);

	public List<CommonUtilityBean> getVoyageList(String vesselCode);

	public BunkerSurveyorResultBean sendMailToBunkerSupplier(String bunkerConfRefNo, ServletContext context) throws Exception;

}
