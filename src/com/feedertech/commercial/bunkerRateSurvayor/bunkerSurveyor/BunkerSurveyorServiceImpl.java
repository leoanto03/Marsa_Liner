package com.feedertech.commercial.bunkerRateSurvayor.bunkerSurveyor;

import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.common.util.CustomException;
@Service
public class BunkerSurveyorServiceImpl implements BunkerSurveyorService{
	@Autowired
	BunkerSurveyorDAO BunkerSurveyorDAO;

	@Override
	public List<BunkerSurveyorBean> getTenderList()  throws CustomException{
		// TODO Auto-generated method stub
		return BunkerSurveyorDAO.getTenderList();
	}

	@Override
	public List<BunkerSurveyorBean> getlistfromBunkerRate()  throws Exception{
		// TODO Auto-generated method stub
		return BunkerSurveyorDAO.getlistfromBunkerRate();
	}
	
	@Override
	public List<BunkerSurveyorBean> getTenderList1(BunkerSurveyorBean BunkerSurveyorBean)  throws CustomException{
		// TODO Auto-generated method stub
		return BunkerSurveyorDAO.getTenderList1(BunkerSurveyorBean);
	}
	
	@Override
	public boolean saveremarks(BunkerSurveyorResultBean objSOACustomerBean, HttpServletRequest request, HttpServletResponse response) {
		// TODO Auto-generated method stub
		return BunkerSurveyorDAO.saveremarks(objSOACustomerBean, request, response);
	}
	@Override
	public List getSector(String voyage) {
		return BunkerSurveyorDAO.getSector(voyage);
	}
	
	@Override
	public List getSurveyor(String port) {
		return BunkerSurveyorDAO.getSurveyor(port);
	}

	@Override
	public List getSurveyorFee(String surveyor , String type) {
		return BunkerSurveyorDAO.getSurveyorFee(surveyor , type);
	}
	@Override
	public List getSurveyorList() {
		return BunkerSurveyorDAO.getSurveyorList();
	}
	

	@Override
	public BunkerSurveyorBean addTender(BunkerSurveyorBean BunkerSurveyorBean, String userId)  throws CustomException  {
		// TODO Auto-generated method stub
		return BunkerSurveyorDAO.addTender(BunkerSurveyorBean,userId);
	}
	@Override
	public BunkerSurveyorResultBean getTenderCalendar(String tenderCalendarId) {
		// TODO Auto-generated method stub
		return BunkerSurveyorDAO.getTenderCalendar(tenderCalendarId);
	}

	@Override
	public BunkerSurveyorResultBean geteditRateReq(String tenderCalendarId) {
		// TODO Auto-generated method stub
		return BunkerSurveyorDAO.geteditRateReq(tenderCalendarId);
	}
	
	@Override
	public BunkerSurveyorResultBean getTender(String tenderCalendarId) {
		// TODO Auto-generated method stub
		return BunkerSurveyorDAO.getTender(tenderCalendarId);
	}
	
	@Override
	public BunkerSurveyorResultBean getPODetails(String tenderCalendarId, String surveyCode) {
		// TODO Auto-generated method stub
		return BunkerSurveyorDAO.getPODetails(tenderCalendarId, surveyCode);
	}

	@Override
	public BunkerSurveyorBean updateTenderCalendar(BunkerSurveyorBean BunkerPlatts, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return BunkerSurveyorDAO.updateTenderCalendar(BunkerPlatts,userId);
	}

	@Override
	public BunkerSurveyorBean updateFromRateReq(BunkerSurveyorBean BunkerPlatts, String userId) throws CustomException {
		// TODO Auto-generated method stub
		return BunkerSurveyorDAO.updateFromRateReq(BunkerPlatts,userId);
	}

	@Override
	public BunkerSurveyorBean deleteTenderCalendar(String tenderCalendarId) {
		// TODO Auto-generated method stub
		return BunkerSurveyorDAO.deleteTenderCalendar(tenderCalendarId);
	}

	@Override
	public BunkerSurveyorBean deleteRateReq(String bunkerConfID) {
		// TODO Auto-generated method stub
		return BunkerSurveyorDAO.deleteRateReq(bunkerConfID);
	}

	@Override
	public void insertFiles(String surveyorNo, String filename, String path) {
		BunkerSurveyorDAO.insertFiles(surveyorNo,filename,path);
		
	}

	@Override
	public List getVoyageList(String vesselCode) {
		return BunkerSurveyorDAO.getVoyageList(vesselCode);
	}

	@Override
	public BunkerSurveyorResultBean sendMailToBunkerSupplier(String bunkerConfRefNo, ServletContext context) throws Exception {
		return BunkerSurveyorDAO.sendMailToBunkerSupplier(bunkerConfRefNo, context);
	}
}
