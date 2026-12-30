package com.feedertech.operations.report.reports;



import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class averaggenratereportServiceImpl implements averaggenratereportService {
	
	@Autowired
	averaggenratereportDAO report1dao;

	@Override
	public averaggenratereportResultBean getViewLoadingSummary(averaggenratereportBean bean) {
		// TODO Auto-generated method stub
		averaggenratereportResultBean objResultBean = new averaggenratereportResultBean();
		try {
			objResultBean = report1dao.getViewLoadingSummaryDetails(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

	@Override
	public String generateExcelReport(averaggenratereportBean objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		return report1dao.generateExcelReport(objRequestBean , path , number);
	}
	
	

}

