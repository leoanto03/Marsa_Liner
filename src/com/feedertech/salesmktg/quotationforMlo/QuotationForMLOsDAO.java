package com.feedertech.salesmktg.quotationforMlo;

import java.util.List;
import java.util.Map;

public interface QuotationForMLOsDAO {
	public List<Map<String, Object>> getQuotationFroMloLatestReport(QuotationForMLOsBean bean);

	public List<Map<String, Object>> getQuotationFroMloLatestSubmit(QuotationForMLOsBean bean);

	public List<Map<String, Object>> getQuotationFroMloTodayReport(QuotationForMLOsBean bean);
}
