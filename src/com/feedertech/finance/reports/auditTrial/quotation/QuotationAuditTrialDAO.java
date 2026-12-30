package com.feedertech.finance.reports.auditTrial.quotation;

import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;

public interface QuotationAuditTrialDAO {

	public List<SelectivityBean> getEmployeeList();

	public List<QuotationAuditTrialBean> getQuotationList(QuotationAuditTrialBean quotationBean) throws Exception;

	public List<QuotationAuditTrialBean> getCrrList(QuotationAuditTrialBean quotationBean) throws Exception;
	
	public List<QuotationAuditTrialBean> jvTariffList(QuotationAuditTrialBean bean);

	public List<QuotationAuditTrialBean> getPurQuotList(QuotationAuditTrialBean bean);
}
