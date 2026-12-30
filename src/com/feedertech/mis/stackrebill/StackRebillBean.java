package com.feedertech.mis.stackrebill;

public class StackRebillBean {
	private String stack_usage_id;
	private String filename;
	private String stackUsageIdNew;
	private String stackInvoiceIdNew;
	private String old_susage;
	private String pol;
	private String pod;
	private String fpod;
	private String cust;
	private String fromDate;
	private String toDate;
	private String req_for_reverse_reason;
	private String discharge_dt;
	private String creditnote_no;
	private String 	creditnote_date;
	private double cn_bc;
	private double  cn_tc;
	private String invoice_no;
	private double  inv_bc;
	private double  inv_tc;
	private String rebill_amount;
	
	public String getOld_susage() {
		return old_susage;
	}
	public void setOld_susage(String old_susage) {
		this.old_susage = old_susage;
	}
	public String getStackUsageIdNew() {
		return stackUsageIdNew;
	}
	public void setStackUsageIdNew(String stackUsageIdNew) {
		this.stackUsageIdNew = stackUsageIdNew;
	}
	public String getStackInvoiceIdNew() {
		return stackInvoiceIdNew;
	}
	public void setStackInvoiceIdNew(String stackInvoiceIdNew) {
		this.stackInvoiceIdNew = stackInvoiceIdNew;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	
	public String getReq_for_reverse_reason() {
		return req_for_reverse_reason;
	}
	public void setReq_for_reverse_reason(String req_for_reverse_reason) {
		this.req_for_reverse_reason = req_for_reverse_reason;
	}
	public String getDischarge_dt() {
		return discharge_dt;
	}
	public void setDischarge_dt(String discharge_dt) {
		this.discharge_dt = discharge_dt;
	}
	public String getFromDate() {
		return fromDate;
	}
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	public String getToDate() {
		return toDate;
	}
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	public String getStack_usage_id() {
		return stack_usage_id;
	}
	public void setStack_usage_id(String stack_usage_id) {
		this.stack_usage_id = stack_usage_id;
	}
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	public String getFpod() {
		return fpod;
	}
	public void setFpod(String fpod) {
		this.fpod = fpod;
	}
	public String getCust() {
		return cust;
	}
	public void setCust(String cust) {
		this.cust = cust;
	}
	public String getCreditnote_no() {
		return creditnote_no;
	}
	public void setCreditnote_no(String creditnote_no) {
		this.creditnote_no = creditnote_no;
	}
	public String getCreditnote_date() {
		return creditnote_date;
	}
	public void setCreditnote_date(String creditnote_date) {
		this.creditnote_date = creditnote_date;
	}
	public double getCn_bc() {
		return cn_bc;
	}
	public void setCn_bc(double cn_bc) {
		this.cn_bc = cn_bc;
	}
	public double getCn_tc() {
		return cn_tc;
	}
	public void setCn_tc(double cn_tc) {
		this.cn_tc = cn_tc;
	}
	public String getInvoice_no() {
		return invoice_no;
	}
	public void setInvoice_no(String invoice_no) {
		this.invoice_no = invoice_no;
	}
	public double getInv_bc() {
		return inv_bc;
	}
	public void setInv_bc(double inv_bc) {
		this.inv_bc = inv_bc;
	}
	public double getInv_tc() {
		return inv_tc;
	}
	public void setInv_tc(double inv_tc) {
		this.inv_tc = inv_tc;
	}
	public String getRebill_amount() {
		return rebill_amount;
	}
	public void setRebill_amount(String rebill_amount) {
		this.rebill_amount = rebill_amount;
	}
	
}
