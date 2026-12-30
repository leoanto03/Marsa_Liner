package com.feedertech.operations.report.storageInvoiceReport;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StorageInvoiceReportServiceImpl implements StorageInvoiceReportService {
	
	@Autowired
	StorageInvoiceReportDAO reportdao;

	@Override
	public StorageInvoiceReportResultBean getViewLoadingSummary(StorageInvoiceReportBean bean) {
		// TODO Auto-generated method stub
		StorageInvoiceReportResultBean objResultBean = new StorageInvoiceReportResultBean();
		try {
			objResultBean = reportdao.getViewLoadingSummaryDetails(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

	@Override
	public String generateExcelReport(StorageInvoiceReportBean objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		return reportdao.generateExcelReport(objRequestBean , path , number);
	}
	
	

}
