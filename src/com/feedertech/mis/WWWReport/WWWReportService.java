package com.feedertech.mis.WWWReport;

import com.feedertech.common.util.CustomException;


public interface WWWReportService {


	public WWWReportResultBean addWWWReport(WWWReportResultBean bookingRequestData) throws CustomException;
	public WWWReportResultBean getList() throws CustomException;
	public WWWReportResultBean getMainReport(WWWReportBean wwwBean);
	public	void excellexport(WWWReportResultBean objWholeData, String filepath, String fileNme);
	public WWWReportResultBean getvoyage();
	WWWReportResultBean addWWWReport(WWWReportBean wwwReport) throws CustomException;
	WWWReportResultBean getEdit() throws CustomException;
	public WWWReportResultBean updateWWWReport(WWWReportBean reportBean) throws CustomException;





}
