package com.feedertech.finance.reports.auditTrial.SingleInvoice;

import java.util.List;

public interface SingleInvoiceAuditTrialDAO {

	public List<SingleInvoiceAuditTrialBean> getSingleInvoiceList(SingleInvoiceAuditTrialBean invoiceAuditTrialBean);
	
	public List<SingleInvoiceAuditTrialBean> getEmployeeList();

}
