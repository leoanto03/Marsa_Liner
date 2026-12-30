package com.feedertech.salesmktg.quotationforMlo;

public interface QuotationForMLOsService {
	public String quotationReportExpotExcel(QuotationForMLOsBean quotationValue, String filepath) throws Exception;

	public String quotationReportSubmitExpotExcel(QuotationForMLOsBean quotationValue, String filepath) throws Exception;

	public String quotationReportTodayExpotExcel(QuotationForMLOsBean quotationValue, String path) throws Exception;

}
