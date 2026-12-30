package com.feedertech.operations.report;


import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class invoicesummaryreportServiceImpl implements invoicesummaryreportService {
	
	@Autowired
	invoicesummaryreportDAO reportdao;

	@Override
	public invoicesummaryreportResultBean getViewLoadingSummary(invoicesummaryreportBean bean) {
		// TODO Auto-generated method stub
		invoicesummaryreportResultBean objResultBean = new invoicesummaryreportResultBean();
		try {
			objResultBean = reportdao.getViewLoadingSummaryDetails(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

	@Override
	public String generateExcelReport(invoicesummaryreportBean objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		return reportdao.generateExcelReport(objRequestBean , path , number);
	}
	
	@Override
	public List<invoicesummaryreportBean> getlist(invoicesummaryreportBean invoicelist) throws Exception {
		
		return reportdao.getlist(invoicelist);
    }

}
