package com.feedertech.common.excel.importexport;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import com.feedertech.common.util.CommonUtil;


public class ReportConstants {
	
	public static final String MONTH_END_REPORT_TEMPLATE_ONE = "monthEndReportTemp1Id";
	public static final String MONTH_END_REPORT_TEMPLATE_TWO = "monthEndReportTemp2Id";
	public static final String MONTH_END_REPORT_TEMPLATE_THREE = "monthEndReportTemp3Id";
	public static final String MONTH_END_REPORT_TEMPLATE_FOUR = "monthEndReportTemp4Id";
	public static final String MONTH_END_REPORT_MONTH_FORMAT = "MMM-YY";

	public enum MonthEndReportVessel {
		SMP(MONTH_END_REPORT_TEMPLATE_ONE), SPF(MONTH_END_REPORT_TEMPLATE_ONE), SPG(MONTH_END_REPORT_TEMPLATE_ONE), GENE(MONTH_END_REPORT_TEMPLATE_TWO), SGS(MONTH_END_REPORT_TEMPLATE_TWO), 
		BVR(MONTH_END_REPORT_TEMPLATE_THREE), LIB(MONTH_END_REPORT_TEMPLATE_THREE), PMBA(MONTH_END_REPORT_TEMPLATE_FOUR), SRYU(MONTH_END_REPORT_TEMPLATE_FOUR), SSP(MONTH_END_REPORT_TEMPLATE_ONE),
		KTM(MONTH_END_REPORT_TEMPLATE_ONE), SHB(MONTH_END_REPORT_TEMPLATE_ONE), SDF(MONTH_END_REPORT_TEMPLATE_ONE);

		private String templateId;

		private MonthEndReportVessel(String templateId) {
			this.templateId = templateId;
		}

		public String getTemplateId() {
			return templateId;
		}
		public static String[] getVesselCodes(){
			String[] vesselList = new String[MonthEndReportVessel.values().length];
			for (int index=0 ; index < MonthEndReportVessel.values().length; index++) {
				vesselList[index] = MonthEndReportVessel.values()[index].name();
			}
			return vesselList;
		}
	}
	
	public static boolean isDateMatches(String date){
		boolean isValid = false;
		try{
			String regEx = "^(JAN|FEB|MAR|APR|MAY|JUN|JUL|AUG|SEP|OCT|NOV|DEC)\\-\\d{2}$";
			Pattern pattern = Pattern.compile(regEx);
			Matcher matcher = pattern.matcher(date);
			if(matcher.matches()){
				isValid = CommonUtil.isValidDate(MONTH_END_REPORT_MONTH_FORMAT, date);
			}
		}catch(Exception ex){
			
		}
		return isValid;
	}
}
