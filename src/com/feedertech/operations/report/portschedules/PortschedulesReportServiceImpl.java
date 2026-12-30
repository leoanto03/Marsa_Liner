package com.feedertech.operations.report.portschedules;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.feedertech.operations.report.storageInvoiceReport.StorageInvoiceReportBean;
import com.feedertech.operations.report.storageInvoiceReport.StorageInvoiceReportResultBean;



@Service
public class PortschedulesReportServiceImpl implements PortschedulesReportService {
	
	@Autowired
	PortschedulesReportDAO reportdao;
	
	
	@Override
	public String generateExcelReport(PortschedulesReportBean objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		return reportdao.generateExcelReport(objRequestBean , path , number);
	}
	
	@Override
	public PortschedulesReportResultBean getViewLoadingSummary(PortschedulesReportBean bean) {
		// TODO Auto-generated method stub
		PortschedulesReportResultBean objResultBean = new PortschedulesReportResultBean();
		try {
			objResultBean = reportdao.getViewLoadingSummaryDetails(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}


}
