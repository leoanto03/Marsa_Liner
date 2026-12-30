package com.feedertech.finance.invoice.proformaInvoice;

public class ProformaInvoiceDtlEDI {

	private String invoice_no = null;
	private String invoice_dt = null;
	private String agent = null;
	private String customer = null;
	private String simatechcode = null;
	private String simatechname = null;
	private String agent_code = null;
	private String customer_code = null;
	private String VoyageIdwithdir = null;
	private String currency = null;
	private String exchange_rate = null;
	private String quotation_no = null;
	private String acct_head_code = null;
	private String acct_head_name = null;
	private int qty;
	private double unitprice;
	private double local_amt;
	private double usd_amt;
	private String bl_no = null;
	private String voyage = null;
	private String pol = null;
	private String pod = null;
	private String sailing_dt = null;
	private String container_type = null;
	private String container_no = null;
	private int slot_size;
	private String emtyfull = null;
	private String pol_iso = null;
	private String pod_iso = null;
	private String type_dcorhc = null;
	private String slot_con_type = null;
	private String dg;
	/*
	 * (non-Javadoc)
	 * 
	 * @see com.simatech.feeder.bom.CoreBusinessObject#toString()
	 */
	@Override
	public String toString() {
		// TODO Auto-generated method stub
		return null;
	}

	/**
	 * @return
	 */
	public String getAcct_head_code() {
		return acct_head_code;
	}

	/**
	 * @return
	 */
	public String getAcct_head_name() {
		return acct_head_name;
	}

	/**
	 * @return
	 */
	public String getAgent() {
		return agent;
	}

	/**
	 * @return
	 */
	public String getBl_no() {
		return bl_no;
	}

	/**
	 * @return
	 */
	public String getContainer_type() {
		return container_type;
	}

	/**
	 * @return
	 */
	public String getCurrency() {
		return currency;
	}

	/**
	 * @return
	 */
	public String getCustomer() {
		return customer;
	}

	/**
	 * @return
	 */
	public String getExchange_rate() {
		return exchange_rate;
	}

	/**
	 * @return
	 */
	public String getInvoice_dt() {
		return invoice_dt;
	}

	/**
	 * @return
	 */
	public String getInvoice_no() {
		return invoice_no;
	}

	/**
	 * @return
	 */
	public double getLocal_amt() {
		return local_amt;
	}

	/**
	 * @return
	 */
	public String getPod() {
		return pod;
	}

	/**
	 * @return
	 */
	public String getPol() {
		return pol;
	}

	/**
	 * @return
	 */
	public int getQty() {
		return qty;
	}

	/**
	 * @return
	 */
	public String getQuotation_no() {
		return quotation_no;
	}

	/**
	 * @return
	 */
	public String getSailing_dt() {
		return sailing_dt;
	}

	/**
	 * @return
	 */
	public double getUnitprice() {
		return unitprice;
	}

	/**
	 * @return
	 */
	public double getUsd_amt() {
		return usd_amt;
	}

	/**
	 * @return
	 */
	public String getVoyage() {
		return voyage;
	}

	/**
	 * @param string
	 */
	public void setAcct_head_code(String string) {
		acct_head_code = string;
	}

	/**
	 * @param string
	 */
	public void setAcct_head_name(String string) {
		acct_head_name = string;
	}

	/**
	 * @param string
	 */
	public void setAgent(String string) {
		agent = string;
	}

	/**
	 * @param string
	 */
	public void setBl_no(String string) {
		bl_no = string;
	}

	/**
	 * @param string
	 */
	public void setContainer_type(String string) {
		container_type = string;
	}

	/**
	 * @param string
	 */
	public void setCurrency(String string) {
		currency = string;
	}

	/**
	 * @param string
	 */
	public void setCustomer(String string) {
		customer = string;
	}

	/**
	 * @param string
	 */
	public void setExchange_rate(String string) {
		exchange_rate = string;
	}

	/**
	 * @param string
	 */
	public void setInvoice_dt(String invoice_dt) {
		this.invoice_dt = invoice_dt;
	}

	/**
	 * @param string
	 */
	public void setInvoice_no(String invoice_no) {
		this.invoice_no = invoice_no;
	}

	/**
	 * @param d
	 */
	public void setLocal_amt(double d) {
		local_amt = d;
	}

	/**
	 * @param string
	 */
	public void setPod(String string) {
		pod = string;
	}

	/**
	 * @param string
	 */
	public void setPol(String string) {
		pol = string;
	}

	/**
	 * @param i
	 */
	public void setQty(int i) {
		qty = i;
	}

	/**
	 * @param string
	 */
	public void setQuotation_no(String string) {
		quotation_no = string;
	}

	/**
	 * @param string
	 */
	public void setSailing_dt(String string) {
		sailing_dt = string;
	}

	/**
	 * @param d
	 */
	public void setUnitprice(double d) {
		unitprice = d;
	}

	/**
	 * @param d
	 */
	public void setUsd_amt(double d) {
		usd_amt = d;
	}

	/**
	 * @param string
	 */
	public void setVoyage(String string) {
		voyage = string;
	}

	/**
	 * @return
	 */
	public String getAgent_code() {
		return agent_code;
	}

	/**
	 * @return
	 */
	public String getCustomer_code() {
		return customer_code;
	}

	/**
	 * @param string
	 */
	public void setAgent_code(String string) {
		agent_code = string;
	}

	/**
	 * @param string
	 */
	public void setCustomer_code(String string) {
		customer_code = string;
	}

	/**
	 * @return
	 */
	public String getType_dcorhc() {
		return type_dcorhc;
	}

	/**
	 * @param string
	 */
	public void setType_dcorhc(String string) {
		type_dcorhc = string;
	}

	/**
	 * @return
	 */
	public String getContainer_no() {
		return container_no;
	}

	/**
	 * @return
	 */
	public String getEmtyfull() {
		return emtyfull;
	}

	/**
	 * @return
	 */
	public String getPod_iso() {
		return pod_iso;
	}

	/**
	 * @return
	 */
	public String getPol_iso() {
		return pol_iso;
	}

	/**
	 * @return
	 */
	public String getSlot_con_type() {
		return slot_con_type;
	}

	/**
	 * @return
	 */
	public int getSlot_size() {
		return slot_size;
	}

	/**
	 * @param string
	 */
	public void setContainer_no(String string) {
		container_no = string;
	}

	/**
	 * @param string
	 */
	public void setEmtyfull(String string) {
		emtyfull = string;
	}

	/**
	 * @param string
	 */
	public void setPod_iso(String string) {
		pod_iso = string;
	}

	/**
	 * @param string
	 */
	public void setPol_iso(String string) {
		pol_iso = string;
	}

	/**
	 * @param string
	 */
	public void setSlot_con_type(String string) {
		slot_con_type = string;
	}

	/**
	 * @param i
	 */
	public void setSlot_size(int i) {
		slot_size = i;
	}

	/**
	 * @return
	 */
	public String getSimatechcode() {
		return simatechcode;
	}

	/**
	 * @return
	 */
	public String getSimatechname() {
		return simatechname;
	}

	/**
	 * @param string
	 */
	public void setSimatechcode(String string) {
		simatechcode = string;
	}

	/**
	 * @param string
	 */
	public void setSimatechname(String string) {
		simatechname = string;
	}

	/**
	 * @return
	 */
	public String getVoyageIdwithdir() {
		return VoyageIdwithdir;
	}

	/**
	 * @param string
	 */
	public void setVoyageIdwithdir(String VoyageIdwithdir) {
		this.VoyageIdwithdir = VoyageIdwithdir;
	}

	public String getDg() {
		return dg;
	}

	public void setDg(String dg) {
		this.dg = dg;
	}

}
