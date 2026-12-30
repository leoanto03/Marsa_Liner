package com.feedertech.mis.WWWReport;

import com.feedertech.common.util.CustomException;


public interface WWWReportDAO {


	public WWWReportResultBean getMainReport(WWWReportBean summaryBean);


	WWWReportResultBean getList() throws CustomException;

	public WWWReportResultBean addWWWReport(WWWReportResultBean bookingRequestData);


	public WWWReportResultBean getVoyage();


	WWWReportResultBean addWWWReport(WWWReportBean wwwReport) throws CustomException;

	WWWReportResultBean editWWWReport() throws CustomException;


	WWWReportResultBean update(WWWReportBean wwwReport) throws CustomException;
	
	
}
