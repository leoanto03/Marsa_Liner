package com.feedertech.reports.finance.soaAdvtoSupp;

public interface SoaAdvtoSuppDao {

	SoaAdvtoSuppResultBean getsoaAdvtoSuppReport(SoaAdvtoSuppBean soaAdvtoSuppBean);

	SoaAdvtoSuppResultBean getsoaAdvtoSuppReportBreakUp(SoaAdvtoSuppBean soaAdvtoSuppBean);
}
