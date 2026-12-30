package com.feedertech.salesmktg.transRevRpt;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.loading.slotMessage.ReportHeaderBean;

public class TransRevenueReportResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<TransRevenueReportBean> ltransRevenueReportBean;

	private List<TransAccountPostingBean> ltransAccountPostingBean;

	private List<ReportHeaderBean> headerList;

	private TransRevenueReportBean bean;
	
	private List<InvoiceApprovalBean> lInvoiceApprovalBean;
	private Double EsumOfCredit;
	public Double getEsumOfCredit() {
		return EsumOfCredit;
	}

	public void setEsumOfCredit(Double esumOfCredit) {
		EsumOfCredit = esumOfCredit;
	}

	public Double getEsumOfDebit() {
		return EsumOfDebit;
	}

	public void setEsumOfDebit(Double esumOfDebit) {
		EsumOfDebit = esumOfDebit;
	}

	public Double getEsumOfTotal() {
		return EsumOfTotal;
	}

	public void setEsumOfTotal(Double esumOfTotal) {
		EsumOfTotal = esumOfTotal;
	}

	public List<TransAccountPostingBean> getLallocateVoyage() {
		return lallocateVoyage;
	}

	public void setLallocateVoyage(List<TransAccountPostingBean> lallocateVoyage) {
		this.lallocateVoyage = lallocateVoyage;
	}

	private Double EsumOfDebit;	
	private Double EsumOfTotal;
	private List<TransAccountPostingBean> lallocateVoyage;
	private List<TransAccountPostingBean> lvoyagespecific;
	/**
	 * @return the ltransRevenueReportBean
	 */
	public List<TransRevenueReportBean> getLtransRevenueReportBean() {
		return ltransRevenueReportBean;
	}

	/**
	 * @param ltransRevenueReportBean
	 *            the ltransRevenueReportBean to set
	 */
	public void setLtransRevenueReportBean(List<TransRevenueReportBean> ltransRevenueReportBean) {
		this.ltransRevenueReportBean = ltransRevenueReportBean;
	}

	/**
	 * @return the headerList
	 */
	public List<ReportHeaderBean> getHeaderList() {
		return headerList;
	}

	/**
	 * @param headerList
	 *            the headerList to set
	 */
	public void setHeaderList(List<ReportHeaderBean> headerList) {
		this.headerList = headerList;
	}

	/**
	 * @return the bean
	 */
	public TransRevenueReportBean getBean() {
		return bean;
	}

	/**
	 * @param bean
	 *            the bean to set
	 */
	public void setBean(TransRevenueReportBean bean) {
		this.bean = bean;
	}

	public List<TransAccountPostingBean> getLtransAccountPostingBean() {
		return ltransAccountPostingBean;
	}

	public void setLtransAccountPostingBean(List<TransAccountPostingBean> ltransAccountPostingBean) {
		this.ltransAccountPostingBean = ltransAccountPostingBean;
	}

	public List<InvoiceApprovalBean> getlInvoiceApprovalBean() {
		return lInvoiceApprovalBean;
	}

	public void setlInvoiceApprovalBean(List<InvoiceApprovalBean> lInvoiceApprovalBean) {
		this.lInvoiceApprovalBean = lInvoiceApprovalBean;
	}

	public List<TransAccountPostingBean> getLvoyagespecific() {
		return lvoyagespecific;
	}

	public void setLvoyagespecific(List<TransAccountPostingBean> lvoyagespecific) {
		this.lvoyagespecific = lvoyagespecific;
	}

 
}
