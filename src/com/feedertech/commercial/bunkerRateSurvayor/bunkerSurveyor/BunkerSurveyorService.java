package com.feedertech.commercial.bunkerRateSurvayor.bunkerSurveyor;

import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.feedertech.common.util.CustomException;

public interface BunkerSurveyorService {
	
	List<BunkerSurveyorBean> getTenderList() throws Exception;
	
	List<BunkerSurveyorBean> getlistfromBunkerRate() throws Exception;

	List<BunkerSurveyorBean> getTenderList1(BunkerSurveyorBean BunkerSurveyorBean) throws Exception;

	BunkerSurveyorBean addTender(BunkerSurveyorBean BunkerSurveyorBean, String userId) throws CustomException;

	BunkerSurveyorResultBean getTenderCalendar(String tenderCalendarId);

	BunkerSurveyorResultBean geteditRateReq(String tenderCalendarId);

	boolean saveremarks(BunkerSurveyorResultBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response);

	BunkerSurveyorResultBean getTender(String tenderCalendarId);

	BunkerSurveyorResultBean getPODetails(String tenderCalendarId, String surveyCode);

	BunkerSurveyorBean updateTenderCalendar(BunkerSurveyorBean BunkerSurveyorBean, String userId) throws CustomException;

	BunkerSurveyorBean updateFromRateReq(BunkerSurveyorBean BunkerSurveyorBean, String userId) throws CustomException;

	BunkerSurveyorBean deleteTenderCalendar(String tenderCalendarId);

	BunkerSurveyorBean deleteRateReq(String bunkerConfID);

	public List getSector(String voyage);

	public List getSurveyor(String port);

	public List getSurveyorFee(String port, String type);

	public List getSurveyorList();

	public void insertFiles(String surveyorNo, String filename, String path);

	public List getVoyageList(String vesselCode);

	public BunkerSurveyorResultBean sendMailToBunkerSupplier(String bunkerConfRefNo, ServletContext context) throws Exception;

}
