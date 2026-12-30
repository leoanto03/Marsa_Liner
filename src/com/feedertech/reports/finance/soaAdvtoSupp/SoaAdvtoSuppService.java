package com.feedertech.reports.finance.soaAdvtoSupp;


public interface SoaAdvtoSuppService {
	SoaAdvtoSuppResultBean getsoaAdvtoSuppReport(SoaAdvtoSuppBean soaAdvtoSuppBean);
	public String exportExcel(String sFilePath, SoaAdvtoSuppBean soaAdvtoSuppBean);
	SoaAdvtoSuppResultBean getsoaAdvtoSuppReportBreakUp(SoaAdvtoSuppBean soaAdvtoSuppBean);
}
