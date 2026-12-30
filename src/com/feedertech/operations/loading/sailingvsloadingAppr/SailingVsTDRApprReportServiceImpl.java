package com.feedertech.operations.loading.sailingvsloadingAppr;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SailingVsTDRApprReportServiceImpl implements SailingVsTDRApprReportService {

	@Autowired
	SailingVsTDRApprReportDAO daoImpl;

	/**
	 * Getting Details
	 */
	@Override
	public SailingVsTDRApprReportResultBean getViewLoadingSummary(SailingVsTDRApprReportBean bean) {
		SailingVsTDRApprReportResultBean objResultBean = new SailingVsTDRApprReportResultBean();
		try {
			objResultBean = daoImpl.getViewLoadingSummaryDetails(bean);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return objResultBean;
	}

	@Override
	public String generateExcelReport(SailingVsTDRApprReportBean objRequestBean, String path, String number) throws IOException {
		// TODO Auto-generated method stub
		return daoImpl.generateExcelReport(objRequestBean, path, number);
	}

}