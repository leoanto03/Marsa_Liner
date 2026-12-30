package com.feedertech.finance.controlscreen.disbursementInvoice;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.transaction.accountpayable.disbursementaccounting.DisbursementAccountingBean;

@SuppressWarnings("serial")
public class DisbursementInvoiceResultBean extends BasicResultBean {

	
	private boolean shortProvision; 
	private boolean excessProvision;
	
	private List<DisbursementInvoiceBean> lBean;

	public boolean isShortProvision() {
		return shortProvision;
	}

	public void setShortProvision(boolean shortProvision) {
		this.shortProvision = shortProvision;
	}

	public boolean isExcessProvision() {
		return excessProvision;
	}

	public void setExcessProvision(boolean excessProvision) {
		this.excessProvision = excessProvision;
	}
	
	

	public List<DisbursementInvoiceBean> getlBean() {
		return lBean;
	}

	public void setlBean(List<DisbursementInvoiceBean> lBean) {
		this.lBean = lBean;
	}



	private List<DisbursementInvoiceBean> lDisbursementInvoiceList;
	private List<ProvisionalAllocationBean> lProvisionalAllocationList;
	private List<DisbursementAccountingBean> lDisbursementAccountingBeanList;
	
	public double total;
	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public List<DisbursementInvoiceBean> getlDisbursementInvoiceList() {
		return lDisbursementInvoiceList;
	}

	public void setlDisbursementInvoiceList(List<DisbursementInvoiceBean> lDisbursementInvoiceList) {
		this.lDisbursementInvoiceList = lDisbursementInvoiceList;
	}

	public List<ProvisionalAllocationBean> getlProvisionalAllocationList() {
		return lProvisionalAllocationList;
	}

	public void setlProvisionalAllocationList(List<ProvisionalAllocationBean> lProvisionalAllocationList) {
		this.lProvisionalAllocationList = lProvisionalAllocationList;
	}

	public List<DisbursementAccountingBean> getlDisbursementAccountingBeanList() {
		return lDisbursementAccountingBeanList;
	}

	public void setlDisbursementAccountingBeanList(List<DisbursementAccountingBean> lDisbursementAccountingBeanList) {
		this.lDisbursementAccountingBeanList = lDisbursementAccountingBeanList;
	}
	
	private String disbursementCode;

	public String getDisbursementCode() {
		return disbursementCode;
	}

	public void setDisbursementCode(String disbursementCode) {
		this.disbursementCode = disbursementCode;
	}

	public String puchaseInvoiceNo;

	public String getPuchaseInvoiceNo() {
		return puchaseInvoiceNo;
	}

	public void setPuchaseInvoiceNo(String puchaseInvoiceNo) {
		this.puchaseInvoiceNo = puchaseInvoiceNo;
	}
	
	boolean hasError;

	public boolean isHasError() {
		return hasError;
	}

	public void setHasError(boolean hasError) {
		this.hasError = hasError;
	}
	
	
} 
