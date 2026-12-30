package com.feedertech.operations.report.berthdelay;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.operations.report.portschedules.PortschedulesReportBean;
import com.feedertech.operations.report.portschedules.PortschedulesReportResultBean;


@Service
public class BerthdelayReportServiceImpl implements BerthdelayReportService {
	@Autowired
	BerthdelayReportDAO reportdao;
	
	
	@Override
	public String generateExcelReport(BerthdelayReportBean objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		return reportdao.generateExcelReport(objRequestBean , path , number);
	}
	
	@Override
	public BerthdelayReportResultBean getViewLoadingSummary(BerthdelayReportBean bean) {
		// TODO Auto-generated method stub
		BerthdelayReportResultBean objResultBean = new BerthdelayReportResultBean();
		try {
			objResultBean = reportdao.getViewLoadingSummaryDetails(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

}
