package com.feedertech.salesmktg.reports.salesReport;

import java.sql.ResultSet;
import java.sql.SQLException;

public interface SalesRptDAO {

	ResultSet getSalesRptRs(SalesRptBean salesRptBean) throws SQLException;

	public SalesRptResultBean getDefaultPortList();
	
	public SalesRptResultBean getDefaultSectorList();

	public SalesRptResultBean getVoyagePortList(String voyageCode, boolean agent, String userPortStr);
	
}
