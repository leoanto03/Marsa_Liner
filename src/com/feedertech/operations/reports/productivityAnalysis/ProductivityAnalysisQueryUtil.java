package com.feedertech.operations.reports.productivityAnalysis;

public class ProductivityAnalysisQueryUtil {

	public static final String getWeek = "select distinct week_no as id,week_no as text from week_date  order by week_no asc";

}
