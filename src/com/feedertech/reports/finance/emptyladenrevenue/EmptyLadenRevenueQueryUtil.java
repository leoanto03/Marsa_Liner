package com.feedertech.reports.finance.emptyladenrevenue;

public class EmptyLadenRevenueQueryUtil {

	public static String getemptyLadenrevenueData(EmptyLadenRevenue emptyLadenRevenue) {

		String query = "select * from vw_get_mty_ldn_rev_brkup('" + emptyLadenRevenue.getFromDate() + "', '" + emptyLadenRevenue.getToDate() + "', '"
				+ emptyLadenRevenue.getVesselCode() + "','" + emptyLadenRevenue.getVoyageCode() + "', '" + emptyLadenRevenue.getService() + "', '" + emptyLadenRevenue.getPol()
				+ "', '" + emptyLadenRevenue.getPod() + "', '" + emptyLadenRevenue.getCustwise() + "', '" + emptyLadenRevenue.getPortwise() + "'); ";

		System.out.println("query :" + query);
		return query;
	}

}
