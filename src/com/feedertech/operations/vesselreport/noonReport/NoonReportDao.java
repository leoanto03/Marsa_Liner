package com.feedertech.operations.vesselreport.noonReport;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface NoonReportDao {

	public NoonReportResultBean getNoonReportList(NoonReportBean bean, boolean isAgent, String userPort);

	public NoonReportBean geteditNoonReport(String noonid);	

	ResultSet getNoonRptRs() throws SQLException;
	
}
