package com.feedertech.salesmktg.bkgreport;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingReportServiceImpl implements BookingReportService {

	@Autowired
	private BookingReportDAO objBookingReportDAO;

	@Override
	public BookingReportResultBean getBookingReportService(String voyage,int findex,int idType) {
		// TODO Auto-generated method stub
		return objBookingReportDAO.getBookingReportService(voyage,findex,idType);
	}
}
