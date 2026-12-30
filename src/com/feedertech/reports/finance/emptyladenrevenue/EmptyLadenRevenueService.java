package com.feedertech.reports.finance.emptyladenrevenue;

import java.util.List;

public interface EmptyLadenRevenueService {


	public  List<EmptyLadenRevenue> getemptyLadenrevenueData(EmptyLadenRevenue objEmptyLadenRevenue) throws Exception;

	void excellexport(EmptyLadenRevenue objWholeData, String filepath, String fileNme);


}